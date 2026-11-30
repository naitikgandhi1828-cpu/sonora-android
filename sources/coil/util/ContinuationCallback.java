package coil.util;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.graphics.Color;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.common.Haptics;
import com.sonora.player.ui.common.ThemeManager;
import com.sonora.player.ui.settings.ThemePickerViewKt;
import java.io.IOException;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CancellableContinuationImpl;
import okhttp3.Callback;
import okhttp3.Response;
import okhttp3.internal.connection.RealCall;

/* loaded from: classes.dex */
public final class ContinuationCallback implements Function1, Callback {
    public final /* synthetic */ int $r8$classId;
    public final Object call;
    public final Object continuation;

    public /* synthetic */ ContinuationCallback(Object obj, int i, Object obj2) {
        this.$r8$classId = i;
        this.call = obj;
        this.continuation = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object obj2 = this.continuation;
        Unit unit = Unit.INSTANCE;
        Object obj3 = this.call;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                try {
                    ((RealCall) obj3).cancel();
                    break;
                } catch (Throwable unused) {
                    break;
                }
            case 1:
                long j = ((Color) obj).value;
                List list = ThemePickerViewKt.accentPicks;
                ((MutableState) obj2).setValue(new Color(j));
                ((ThemeManager) obj3).m700setCustomAccentY2TPw74(new Color(j));
                Haptics.perform(4);
                break;
            default:
                long j2 = ((Color) obj).value;
                ((MutableState) obj2).setValue(new Color(j2));
                ((ThemeManager) obj3).m700setCustomAccentY2TPw74(new Color(j2));
                break;
        }
        return unit;
        return unit;
    }

    @Override // okhttp3.Callback
    public void onFailure(RealCall realCall, IOException iOException) {
        if (realCall.canceled) {
            return;
        }
        ((CancellableContinuationImpl) this.continuation).resumeWith(ResultKt.createFailure(iOException));
    }

    @Override // okhttp3.Callback
    public void onResponse(RealCall realCall, Response response) {
        ((CancellableContinuationImpl) this.continuation).resumeWith(response);
    }
}
