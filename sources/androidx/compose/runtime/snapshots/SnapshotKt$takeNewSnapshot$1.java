package androidx.compose.runtime.snapshots;

import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class SnapshotKt$takeNewSnapshot$1 extends Lambda implements Function1 {
    public final /* synthetic */ Lambda $block;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SnapshotKt$takeNewSnapshot$1(int i, Function1 function1) {
        super(1);
        this.$r8$classId = i;
        switch (i) {
            case 1:
                this.$block = (Lambda) function1;
                super(1);
                break;
            case 2:
                this.$block = (Lambda) function1;
                super(1);
                break;
            default:
                this.$block = (Lambda) function1;
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r4v5, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r4v7, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Snapshot snapshot = (Snapshot) this.$block.invoke((SnapshotIdSet) obj);
                synchronized (SnapshotKt.lock) {
                    SnapshotKt.openSnapshots = SnapshotKt.openSnapshots.set(snapshot.getId());
                }
                return snapshot;
            case 1:
                return this.$block.invoke(Long.valueOf(((Number) obj).longValue()));
            default:
                return this.$block.invoke(Long.valueOf(((Number) obj).longValue() / 1000000));
        }
    }
}
