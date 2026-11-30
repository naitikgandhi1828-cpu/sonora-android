package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.text.TextRange;
import androidx.core.view.WindowCompat;
import androidx.loader.app.LoaderManagerImpl;
import coil.util.Collections;

/* loaded from: classes.dex */
public final class TextFieldScrollerPosition {
    public static final LoaderManagerImpl Saver = WindowCompat.listSaver(TextFieldScrollerPosition$Companion$Saver$1.INSTANCE, TextFieldKeyInput$process$2$3.INSTANCE$12);
    public final ParcelableSnapshotMutableFloatState offset$delegate;
    public final ParcelableSnapshotMutableState orientation$delegate;
    public final ParcelableSnapshotMutableFloatState maximum$delegate = AnchoredGroupPath.mutableFloatStateOf(0.0f);
    public Rect previousCursorRect = Rect.Zero;
    public long previousSelection = TextRange.Zero;

    public TextFieldScrollerPosition(Orientation orientation, float f) {
        this.offset$delegate = AnchoredGroupPath.mutableFloatStateOf(f);
        this.orientation$delegate = AnchoredGroupPath.mutableStateOf(orientation, NeverEqualPolicy.INSTANCE$3);
    }

    public final void update(Orientation orientation, Rect rect, int i, int i2) {
        float f = i2 - i;
        this.maximum$delegate.setFloatValue(f);
        Rect rect2 = this.previousCursorRect;
        float f2 = rect2.left;
        float f3 = rect.left;
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = this.offset$delegate;
        float f4 = rect.top;
        if (f3 != f2 || f4 != rect2.top) {
            boolean z = orientation == Orientation.Vertical;
            if (z) {
                f3 = f4;
            }
            float f5 = z ? rect.bottom : rect.right;
            float floatValue = parcelableSnapshotMutableFloatState.getFloatValue();
            float f6 = i;
            float f7 = floatValue + f6;
            parcelableSnapshotMutableFloatState.setFloatValue(parcelableSnapshotMutableFloatState.getFloatValue() + ((f5 <= f7 && (f3 >= floatValue || f5 - f3 <= f6)) ? (f3 >= floatValue || f5 - f3 > f6) ? 0.0f : f3 - floatValue : f5 - f7));
            this.previousCursorRect = rect;
        }
        parcelableSnapshotMutableFloatState.setFloatValue(Collections.coerceIn(parcelableSnapshotMutableFloatState.getFloatValue(), 0.0f, f));
    }
}
