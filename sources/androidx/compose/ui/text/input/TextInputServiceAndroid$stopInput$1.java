package androidx.compose.ui.text.input;

import androidx.compose.ui.graphics.Matrix;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class TextInputServiceAndroid$stopInput$1 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public static final TextInputServiceAndroid$stopInput$1 INSTANCE$1 = new TextInputServiceAndroid$stopInput$1(1, 1);
    public static final TextInputServiceAndroid$stopInput$1 INSTANCE$2 = new TextInputServiceAndroid$stopInput$1(1, 2);
    public static final TextInputServiceAndroid$stopInput$1 INSTANCE$3 = new TextInputServiceAndroid$stopInput$1(1, 3);
    public static final TextInputServiceAndroid$stopInput$1 INSTANCE$4 = new TextInputServiceAndroid$stopInput$1(1, 4);
    public static final TextInputServiceAndroid$stopInput$1 INSTANCE = new TextInputServiceAndroid$stopInput$1(1, 0);
    public static final TextInputServiceAndroid$stopInput$1 INSTANCE$5 = new TextInputServiceAndroid$stopInput$1(1, 5);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TextInputServiceAndroid$stopInput$1(int i, int i2) {
        super(i);
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                break;
            case 1:
                float[] fArr = ((Matrix) obj).values;
                break;
            case 2:
                float[] fArr2 = ((Matrix) obj).values;
                break;
            case 3:
                break;
            case 4:
                int i = ((ImeAction) obj).value;
                break;
            default:
                int i2 = ((ImeAction) obj).value;
                break;
        }
        return Unit.INSTANCE;
    }
}
