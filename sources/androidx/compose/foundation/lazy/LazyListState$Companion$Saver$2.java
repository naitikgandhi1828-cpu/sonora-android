package androidx.compose.foundation.lazy;

import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class LazyListState$Companion$Saver$2 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public static final LazyListState$Companion$Saver$2 INSTANCE$1 = new LazyListState$Companion$Saver$2(1, 1);
    public static final LazyListState$Companion$Saver$2 INSTANCE = new LazyListState$Companion$Saver$2(1, 0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LazyListState$Companion$Saver$2(int i, int i2) {
        super(i);
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                List list = (List) obj;
                return new LazyListState(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
            default:
                return Unit.INSTANCE;
        }
    }
}
