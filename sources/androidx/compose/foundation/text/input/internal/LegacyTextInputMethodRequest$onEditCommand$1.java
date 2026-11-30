package androidx.compose.foundation.text.input.internal;

import androidx.compose.ui.text.input.ImeAction;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class LegacyTextInputMethodRequest$onEditCommand$1 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public static final LegacyTextInputMethodRequest$onEditCommand$1 INSTANCE$1 = new LegacyTextInputMethodRequest$onEditCommand$1(1, 1);
    public static final LegacyTextInputMethodRequest$onEditCommand$1 INSTANCE = new LegacyTextInputMethodRequest$onEditCommand$1(1, 0);
    public static final LegacyTextInputMethodRequest$onEditCommand$1 INSTANCE$2 = new LegacyTextInputMethodRequest$onEditCommand$1(1, 2);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LegacyTextInputMethodRequest$onEditCommand$1(int i, int i2) {
        super(i);
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                break;
            case 1:
                ((Number) obj).longValue();
                break;
            default:
                int i = ((ImeAction) obj).value;
                break;
        }
        return Unit.INSTANCE;
    }
}
