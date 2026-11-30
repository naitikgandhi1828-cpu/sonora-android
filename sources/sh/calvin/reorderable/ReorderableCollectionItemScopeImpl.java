package sh.calvin.reorderable;

import com.sonora.player.ui.player.TrackInfoViewKt$$ExternalSyntheticLambda2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ReorderableCollectionItemScopeImpl {
    public final TrackInfoViewKt$$ExternalSyntheticLambda2 itemPositionProvider;
    public final Long key;
    public final ReorderableLazyListState reorderableLazyCollectionState;

    public ReorderableCollectionItemScopeImpl(ReorderableLazyListState reorderableLazyCollectionState, Long l, TrackInfoViewKt$$ExternalSyntheticLambda2 trackInfoViewKt$$ExternalSyntheticLambda2) {
        Intrinsics.checkNotNullParameter(reorderableLazyCollectionState, "reorderableLazyCollectionState");
        this.reorderableLazyCollectionState = reorderableLazyCollectionState;
        this.key = l;
        this.itemPositionProvider = trackInfoViewKt$$ExternalSyntheticLambda2;
    }
}
