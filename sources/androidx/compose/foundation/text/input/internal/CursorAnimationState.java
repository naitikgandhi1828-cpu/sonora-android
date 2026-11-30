package androidx.compose.foundation.text.input.internal;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class CursorAnimationState {
    public final AtomicReference animationJob = new AtomicReference(null);
    public final ParcelableSnapshotMutableFloatState cursorAlpha$delegate = AnchoredGroupPath.mutableFloatStateOf(0.0f);
}
