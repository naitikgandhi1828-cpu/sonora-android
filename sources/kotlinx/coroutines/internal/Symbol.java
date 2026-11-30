package kotlinx.coroutines.internal;

import androidx.media3.common.util.Log;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.util.concurrent.FutureCallback;

/* loaded from: classes.dex */
public final class Symbol implements FutureCallback {
    public final /* synthetic */ int $r8$classId;
    public final String symbol;

    public /* synthetic */ Symbol(String str, int i) {
        this.$r8$classId = i;
        this.symbol = str;
    }

    @Override // com.google.common.util.concurrent.FutureCallback
    public void onFailure(Throwable th) {
        Log.w("MediaNtfMng", "custom command " + this.symbol + " produced an error: " + th.getMessage(), th);
    }

    @Override // com.google.common.util.concurrent.FutureCallback
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
    }

    public String toString() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return "<" + this.symbol + '>';
            default:
                return super.toString();
        }
    }
}
