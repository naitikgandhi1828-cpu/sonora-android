package androidx.compose.foundation.text.selection;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.PopupPositionProvider;
import androidx.media3.extractor.ts.TsUtil;

/* loaded from: classes.dex */
public final class HandlePositionProvider implements PopupPositionProvider {
    public final Alignment handleReferencePoint;
    public final OffsetProvider positionProvider;
    public long prevPosition = 0;

    public HandlePositionProvider(Alignment alignment, OffsetProvider offsetProvider) {
        this.handleReferencePoint = alignment;
        this.positionProvider = offsetProvider;
    }

    @Override // androidx.compose.ui.window.PopupPositionProvider
    /* renamed from: calculatePosition-llwVHH4 */
    public final long mo43calculatePositionllwVHH4(IntRect intRect, long j, LayoutDirection layoutDirection, long j2) {
        long mo134provideF1C5BW0 = this.positionProvider.mo134provideF1C5BW0();
        if (!TsUtil.m632isSpecifiedk4lQ0M(mo134provideF1C5BW0)) {
            mo134provideF1C5BW0 = this.prevPosition;
        }
        this.prevPosition = mo134provideF1C5BW0;
        return IntOffset.m580plusqkQi6aY(IntOffset.m580plusqkQi6aY(TsUtil.IntOffset(intRect.left, intRect.top), TsUtil.m634roundk4lQ0M(mo134provideF1C5BW0)), this.handleReferencePoint.mo243alignKFBX0sM(j2, 0L, layoutDirection));
    }
}
