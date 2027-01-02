package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo;
import androidx.compose.ui.layout.BeyondBoundsLayoutKt;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.modifier.ModifierLocalProvider;
import androidx.compose.ui.modifier.ProvidableModifierLocal;
import androidx.compose.ui.unit.LayoutDirection;
import coil.network.HttpException;

/* loaded from: classes.dex */
public final class LazyLayoutBeyondBoundsModifierLocal implements ModifierLocalProvider {
    public static final LazyLayoutBeyondBoundsModifierLocal$Companion$emptyBeyondBoundsScope$1 emptyBeyondBoundsScope = new LazyLayoutBeyondBoundsModifierLocal$Companion$emptyBeyondBoundsScope$1();
    public final LazyLayoutBeyondBoundsInfo beyondBoundsInfo;
    public final LayoutDirection layoutDirection;
    public final Orientation orientation;
    public final boolean reverseLayout;
    public final LazyLayoutBeyondBoundsState state;

    public LazyLayoutBeyondBoundsModifierLocal(LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsState, LazyLayoutBeyondBoundsInfo lazyLayoutBeyondBoundsInfo, boolean z, LayoutDirection layoutDirection, Orientation orientation) {
        this.state = lazyLayoutBeyondBoundsState;
        this.beyondBoundsInfo = lazyLayoutBeyondBoundsInfo;
        this.reverseLayout = z;
        this.layoutDirection = layoutDirection;
        this.orientation = orientation;
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalProvider
    public final ProvidableModifierLocal getKey() {
        return BeyondBoundsLayoutKt.ModifierLocalBeyondBoundsLayout;
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalProvider
    public final Object getValue() {
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x002e, code lost:
    
        if (r2 == androidx.compose.foundation.gestures.Orientation.Vertical) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r2 == androidx.compose.foundation.gestures.Orientation.Horizontal) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r0 = true;
     */
    /* renamed from: hasMoreContent-FR3nfPY, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m117hasMoreContentFR3nfPY(LazyLayoutBeyondBoundsInfo.Interval interval, int i) {
        boolean z;
        boolean m428equalsimpl0 = LayoutIdKt.m428equalsimpl0(i, 5) ? true : LayoutIdKt.m428equalsimpl0(i, 6);
        Orientation orientation = this.orientation;
        if (!m428equalsimpl0) {
            if (!(LayoutIdKt.m428equalsimpl0(i, 3) ? true : LayoutIdKt.m428equalsimpl0(i, 4))) {
                if (!(LayoutIdKt.m428equalsimpl0(i, 1) ? true : LayoutIdKt.m428equalsimpl0(i, 2))) {
                    throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
                }
            }
            z = false;
        }
        if (z) {
            return false;
        }
        if (m118isForward4vf7U8o(i)) {
            if (interval.end < this.state.getItemCount() - 1) {
                return true;
            }
        } else if (interval.start > 0) {
            return true;
        }
        return false;
    }

    /* renamed from: isForward-4vf7U8o, reason: not valid java name */
    public final boolean m118isForward4vf7U8o(int i) {
        if (!LayoutIdKt.m428equalsimpl0(i, 1)) {
            if (LayoutIdKt.m428equalsimpl0(i, 2)) {
                return true;
            }
            boolean m428equalsimpl0 = LayoutIdKt.m428equalsimpl0(i, 5);
            boolean z = this.reverseLayout;
            if (!m428equalsimpl0) {
                if (!LayoutIdKt.m428equalsimpl0(i, 6)) {
                    boolean m428equalsimpl02 = LayoutIdKt.m428equalsimpl0(i, 3);
                    LayoutDirection layoutDirection = this.layoutDirection;
                    if (m428equalsimpl02) {
                        int ordinal = layoutDirection.ordinal();
                        if (ordinal != 0) {
                            if (ordinal != 1) {
                                throw new HttpException();
                            }
                            if (!z) {
                                return true;
                            }
                        }
                    } else {
                        if (!LayoutIdKt.m428equalsimpl0(i, 4)) {
                            throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
                        }
                        int ordinal2 = layoutDirection.ordinal();
                        if (ordinal2 != 0) {
                            if (ordinal2 != 1) {
                                throw new HttpException();
                            }
                        } else if (!z) {
                            return true;
                        }
                    }
                } else if (!z) {
                    return true;
                }
            }
            return z;
        }
        return false;
    }
}
