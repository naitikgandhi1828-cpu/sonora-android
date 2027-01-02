package androidx.compose.material3;

import androidx.compose.material3.SurfaceKt$Surface$1;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.core.view.WindowCompat;
import androidx.loader.app.LoaderManagerImpl;
import coil.util.Collections;

/* loaded from: classes.dex */
public final class TopAppBarState {
    public static final LoaderManagerImpl Saver = WindowCompat.listSaver(SheetState$Companion$Saver$1.INSTANCE$12, SurfaceKt$Surface$1.AnonymousClass2.INSTANCE$7);
    public final ParcelableSnapshotMutableFloatState _heightOffset;
    public final ParcelableSnapshotMutableFloatState contentOffset$delegate;
    public final ParcelableSnapshotMutableFloatState heightOffsetLimit$delegate;

    public TopAppBarState(float f, float f2, float f3) {
        this.heightOffsetLimit$delegate = AnchoredGroupPath.mutableFloatStateOf(f);
        this.contentOffset$delegate = AnchoredGroupPath.mutableFloatStateOf(f3);
        this._heightOffset = AnchoredGroupPath.mutableFloatStateOf(f2);
    }

    public final float getCollapsedFraction() {
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = this.heightOffsetLimit$delegate;
        if (parcelableSnapshotMutableFloatState.getFloatValue() == 0.0f) {
            return 0.0f;
        }
        return this._heightOffset.getFloatValue() / parcelableSnapshotMutableFloatState.getFloatValue();
    }

    public final void setHeightOffset(float f) {
        this._heightOffset.setFloatValue(Collections.coerceIn(f, this.heightOffsetLimit$delegate.getFloatValue(), 0.0f));
    }
}
