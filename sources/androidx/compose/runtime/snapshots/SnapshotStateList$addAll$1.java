package androidx.compose.runtime.snapshots;

import androidx.compose.foundation.lazy.DefaultLazyListPrefetchStrategy;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchStateKt;
import androidx.compose.foundation.lazy.layout.PrefetchHandleProvider$HandleAndRequestImpl;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.focus.FocusTraversalKt;
import coil.ImageLoader$Builder;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;

/* loaded from: classes.dex */
public final class SnapshotStateList$addAll$1 extends Lambda implements Function1 {
    public final /* synthetic */ Object $elements;
    public final /* synthetic */ int $index;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SnapshotStateList$addAll$1(int i, int i2, Object obj) {
        super(1);
        this.$r8$classId = i2;
        this.$elements = obj;
        this.$index = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return Boolean.valueOf(((List) obj).addAll(this.$index, (Collection) this.$elements));
            case 1:
                LazyLayoutPrefetchState.NestedPrefetchScopeImpl nestedPrefetchScopeImpl = (LazyLayoutPrefetchState.NestedPrefetchScopeImpl) obj;
                DefaultLazyListPrefetchStrategy defaultLazyListPrefetchStrategy = ((LazyListState) this.$elements).prefetchStrategy;
                Snapshot currentThreadSnapshot = SnapshotIdSetKt.getCurrentThreadSnapshot();
                SnapshotIdSetKt.restoreNonObservable(currentThreadSnapshot, SnapshotIdSetKt.makeCurrentNonObservable(currentThreadSnapshot), currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null);
                for (int i = 0; i < defaultLazyListPrefetchStrategy.nestedPrefetchItemCount; i++) {
                    int i2 = this.$index + i;
                    nestedPrefetchScopeImpl.getClass();
                    long j = LazyLayoutPrefetchStateKt.ZeroConstraints;
                    LazyLayoutPrefetchState lazyLayoutPrefetchState = LazyLayoutPrefetchState.this;
                    ImageLoader$Builder imageLoader$Builder = lazyLayoutPrefetchState.prefetchHandleProvider;
                    if (imageLoader$Builder != null) {
                        nestedPrefetchScopeImpl._requests.add(new PrefetchHandleProvider$HandleAndRequestImpl(imageLoader$Builder, i2, j, lazyLayoutPrefetchState.prefetchMetrics));
                    }
                }
                return Unit.INSTANCE;
            case 2:
                LazyLayoutPrefetchState.NestedPrefetchScopeImpl nestedPrefetchScopeImpl2 = (LazyLayoutPrefetchState.NestedPrefetchScopeImpl) obj;
                DefaultLazyListPrefetchStrategy defaultLazyListPrefetchStrategy2 = ((LazyGridState) this.$elements).prefetchStrategy;
                Snapshot currentThreadSnapshot2 = SnapshotIdSetKt.getCurrentThreadSnapshot();
                SnapshotIdSetKt.restoreNonObservable(currentThreadSnapshot2, SnapshotIdSetKt.makeCurrentNonObservable(currentThreadSnapshot2), currentThreadSnapshot2 != null ? currentThreadSnapshot2.getReadObserver() : null);
                for (int i3 = 0; i3 < defaultLazyListPrefetchStrategy2.nestedPrefetchItemCount; i3++) {
                    int i4 = this.$index + i3;
                    nestedPrefetchScopeImpl2.getClass();
                    long j2 = LazyLayoutPrefetchStateKt.ZeroConstraints;
                    LazyLayoutPrefetchState lazyLayoutPrefetchState2 = LazyLayoutPrefetchState.this;
                    ImageLoader$Builder imageLoader$Builder2 = lazyLayoutPrefetchState2.prefetchHandleProvider;
                    if (imageLoader$Builder2 != null) {
                        nestedPrefetchScopeImpl2._requests.add(new PrefetchHandleProvider$HandleAndRequestImpl(imageLoader$Builder2, i4, j2, lazyLayoutPrefetchState2.prefetchMetrics));
                    }
                }
                return Unit.INSTANCE;
            default:
                Boolean m268requestFocusMxy_nc0 = FocusTraversalKt.m268requestFocusMxy_nc0((FocusTargetNode) obj, this.$index);
                ((Ref$ObjectRef) this.$elements).element = m268requestFocusMxy_nc0;
                return Boolean.valueOf(m268requestFocusMxy_nc0 != null ? m268requestFocusMxy_nc0.booleanValue() : false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnapshotStateList$addAll$1(int i, Collection collection) {
        super(1);
        this.$r8$classId = 0;
        this.$index = i;
        this.$elements = collection;
    }
}
