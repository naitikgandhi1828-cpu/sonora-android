package androidx.compose.runtime.snapshots;

import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class SnapshotKt$emptyLambda$1 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public static final SnapshotKt$emptyLambda$1 INSTANCE$1 = new SnapshotKt$emptyLambda$1(1, 1);
    public static final SnapshotKt$emptyLambda$1 INSTANCE = new SnapshotKt$emptyLambda$1(1, 0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SnapshotKt$emptyLambda$1(int i, int i2) {
        super(i);
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                break;
            default:
                break;
        }
        return Unit.INSTANCE;
    }
}
