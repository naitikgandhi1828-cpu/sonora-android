package androidx.compose.runtime.snapshots;

import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class GlobalSnapshot$1$1$1 extends Lambda implements Function1 {
    public final /* synthetic */ Object $it;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ GlobalSnapshot$1$1$1(int i, Object obj) {
        super(1);
        this.$r8$classId = i;
        this.$it = obj;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.List] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ?? r3 = this.$it;
                int size = r3.size();
                for (int i = 0; i < size; i++) {
                    ((Function1) r3.get(i)).invoke(obj);
                }
                break;
            case 1:
                break;
            case 2:
                ((Number) obj).intValue();
                break;
            case 3:
                ((Number) obj).intValue();
                break;
            case 4:
                ((Number) obj).intValue();
                break;
            default:
                ((Number) obj).intValue();
                break;
        }
        return this.$it;
    }
}
