package androidx.compose.runtime.snapshots;

import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class SnapshotKt$mergedReadObserver$1 extends Lambda implements Function1 {
    public final /* synthetic */ Function1 $parentObserver;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Function1 $readObserver;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SnapshotKt$mergedReadObserver$1(Function1 function1, Function1 function12, int i) {
        super(1);
        this.$r8$classId = i;
        this.$readObserver = function1;
        this.$parentObserver = function12;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.$readObserver.invoke(obj);
                this.$parentObserver.invoke(obj);
                return Unit.INSTANCE;
            case 1:
                SnapshotIdSet snapshotIdSet = (SnapshotIdSet) obj;
                synchronized (SnapshotKt.lock) {
                    i = SnapshotKt.nextSnapshotId;
                    SnapshotKt.nextSnapshotId = i + 1;
                }
                return new MutableSnapshot(i, snapshotIdSet, this.$readObserver, this.$parentObserver);
            default:
                this.$readObserver.invoke(obj);
                this.$parentObserver.invoke(obj);
                return Unit.INSTANCE;
        }
    }
}
