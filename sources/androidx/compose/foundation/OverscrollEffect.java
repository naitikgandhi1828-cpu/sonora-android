package androidx.compose.foundation;

import androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1;
import androidx.compose.runtime.Recomposer$effectJob$1$1;
import androidx.compose.ui.Modifier;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public interface OverscrollEffect {
    /* renamed from: applyToFling-BMRW4eQ */
    Object mo24applyToFlingBMRW4eQ(long j, ScrollingLogic$onDragStopped$performFling$1 scrollingLogic$onDragStopped$performFling$1, Continuation continuation);

    /* renamed from: applyToScroll-Rhakbz0 */
    long mo25applyToScrollRhakbz0(long j, int i, Recomposer$effectJob$1$1 recomposer$effectJob$1$1);

    Modifier getEffectModifier();

    boolean isInProgress();
}
