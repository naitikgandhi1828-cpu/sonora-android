package androidx.compose.foundation.lazy.grid;

import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class LazyGridState$Companion$Saver$2 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public static final LazyGridState$Companion$Saver$2 INSTANCE$1 = new LazyGridState$Companion$Saver$2(1, 1);
    public static final LazyGridState$Companion$Saver$2 INSTANCE = new LazyGridState$Companion$Saver$2(1, 0);
    public static final LazyGridState$Companion$Saver$2 INSTANCE$2 = new LazyGridState$Companion$Saver$2(1, 2);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LazyGridState$Companion$Saver$2(int i, int i2) {
        super(i);
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                List list = (List) obj;
                return new LazyGridState(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
            case 1:
                return Unit.INSTANCE;
            default:
                ((Number) obj).intValue();
                return EmptyList.INSTANCE;
        }
    }
}
