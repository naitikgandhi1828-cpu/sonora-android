package androidx.compose.ui.draw;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.snapshots.ReadonlySnapshot;
import androidx.compose.runtime.snapshots.SnapshotIdSet;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.media3.extractor.ts.TsUtil;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class CacheDrawScope$onDrawBehind$1 extends Lambda implements Function1 {
    public final /* synthetic */ Function1 $block;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CacheDrawScope$onDrawBehind$1(int i, Function1 function1) {
        super(1);
        this.$r8$classId = i;
        this.$block = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) obj;
                this.$block.invoke(layoutNodeDrawScope);
                layoutNodeDrawScope.drawContent();
                return Unit.INSTANCE;
            case 1:
                long j = ((IntSize) obj).packedValue;
                return new IntSize(IntSizeKt.IntSize((int) (j >> 32), ((Number) this.$block.invoke(Integer.valueOf((int) (j & 4294967295L)))).intValue()));
            case 2:
                long j2 = ((IntSize) obj).packedValue;
                return new IntSize(IntSizeKt.IntSize((int) (j2 >> 32), ((Number) this.$block.invoke(Integer.valueOf((int) (j2 & 4294967295L)))).intValue()));
            case 3:
                return new IntOffset(TsUtil.IntOffset(((Number) this.$block.invoke(Integer.valueOf((int) (((IntSize) obj).packedValue >> 32)))).intValue(), 0));
            case 4:
                return new IntOffset(TsUtil.IntOffset(0, ((Number) this.$block.invoke(Integer.valueOf((int) (((IntSize) obj).packedValue & 4294967295L)))).intValue()));
            case OffsetKt.Right /* 5 */:
                return new IntOffset(TsUtil.IntOffset(((Number) this.$block.invoke(Integer.valueOf((int) (((IntSize) obj).packedValue >> 32)))).intValue(), 0));
            case OffsetKt.End /* 6 */:
                return new IntOffset(TsUtil.IntOffset(0, ((Number) this.$block.invoke(Integer.valueOf((int) (((IntSize) obj).packedValue & 4294967295L)))).intValue()));
            default:
                SnapshotIdSet snapshotIdSet = (SnapshotIdSet) obj;
                synchronized (SnapshotKt.lock) {
                    i = SnapshotKt.nextSnapshotId;
                    SnapshotKt.nextSnapshotId = i + 1;
                }
                return new ReadonlySnapshot(i, snapshotIdSet, this.$block);
        }
    }
}
