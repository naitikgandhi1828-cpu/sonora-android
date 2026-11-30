package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final class LazyListScrollPosition {
    public final /* synthetic */ int $r8$classId;
    public boolean hadFirstNotEmptyLayout;
    public final ParcelableSnapshotMutableIntState index$delegate;
    public Object lastKnownFirstItemKey;
    public final LazyLayoutNearestRangeState nearestRangeState;
    public final ParcelableSnapshotMutableIntState scrollOffset$delegate;

    public LazyListScrollPosition(int i, int i2, int i3) {
        this.$r8$classId = i3;
        switch (i3) {
            case 1:
                this.index$delegate = AnchoredGroupPath.mutableIntStateOf(i);
                this.scrollOffset$delegate = AnchoredGroupPath.mutableIntStateOf(i2);
                this.nearestRangeState = new LazyLayoutNearestRangeState(i, 90, 200);
                break;
            default:
                this.index$delegate = AnchoredGroupPath.mutableIntStateOf(i);
                this.scrollOffset$delegate = AnchoredGroupPath.mutableIntStateOf(i2);
                this.nearestRangeState = new LazyLayoutNearestRangeState(i, 30, 100);
                break;
        }
    }

    public final void update(int i, int i2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                if (i >= 0.0f) {
                    this.index$delegate.setIntValue(i);
                    this.nearestRangeState.update(i);
                    this.scrollOffset$delegate.setIntValue(i2);
                    return;
                } else {
                    throw new IllegalArgumentException(("Index should be non-negative (" + i + ')').toString());
                }
            default:
                if (i >= 0.0f) {
                    this.index$delegate.setIntValue(i);
                    this.nearestRangeState.update(i);
                    this.scrollOffset$delegate.setIntValue(i2);
                    return;
                } else {
                    throw new IllegalArgumentException(("Index should be non-negative (" + i + ')').toString());
                }
        }
    }
}
