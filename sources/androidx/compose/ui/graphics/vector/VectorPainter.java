package androidx.compose.ui.graphics.vector;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.Pending$keyMap$2;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.unit.LayoutDirection;
import coil.ImageLoader$Builder;

/* loaded from: classes.dex */
public final class VectorPainter extends Painter {
    public final ParcelableSnapshotMutableState autoMirror$delegate;
    public float currentAlpha;
    public BlendModeColorFilter currentColorFilter;
    public int drawCount;
    public final ParcelableSnapshotMutableIntState invalidateCount$delegate;
    public final ParcelableSnapshotMutableState size$delegate;
    public final VectorComponent vector;

    public VectorPainter(GroupComponent groupComponent) {
        Size size = new Size(0L);
        NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
        this.size$delegate = AnchoredGroupPath.mutableStateOf(size, neverEqualPolicy);
        this.autoMirror$delegate = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, neverEqualPolicy);
        VectorComponent vectorComponent = new VectorComponent(groupComponent);
        vectorComponent.invalidateCallback = new Pending$keyMap$2(26, this);
        this.vector = vectorComponent;
        this.invalidateCount$delegate = AnchoredGroupPath.mutableIntStateOf(0);
        this.currentAlpha = 1.0f;
        this.drawCount = -1;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final boolean applyAlpha(float f) {
        this.currentAlpha = f;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final boolean applyColorFilter(BlendModeColorFilter blendModeColorFilter) {
        this.currentColorFilter = blendModeColorFilter;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    /* renamed from: getIntrinsicSize-NH-jbRc */
    public final long mo394getIntrinsicSizeNHjbRc() {
        return ((Size) this.size$delegate.getValue()).packedValue;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final void onDraw(LayoutNodeDrawScope layoutNodeDrawScope) {
        BlendModeColorFilter blendModeColorFilter = this.currentColorFilter;
        VectorComponent vectorComponent = this.vector;
        if (blendModeColorFilter == null) {
            blendModeColorFilter = (BlendModeColorFilter) vectorComponent.intrinsicColorFilter$delegate.getValue();
        }
        if (((Boolean) this.autoMirror$delegate.getValue()).booleanValue() && layoutNodeDrawScope.getLayoutDirection() == LayoutDirection.Rtl) {
            CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
            long mo390getCenterF1C5BW0 = canvasDrawScope.mo390getCenterF1C5BW0();
            ImageLoader$Builder imageLoader$Builder = canvasDrawScope.drawContext;
            long m649getSizeNHjbRc = imageLoader$Builder.m649getSizeNHjbRc();
            imageLoader$Builder.getCanvas().save();
            try {
                ((DrawResult) imageLoader$Builder.applicationContext).m250scale0AR0LA0(-1.0f, 1.0f, mo390getCenterF1C5BW0);
                vectorComponent.draw(layoutNodeDrawScope, this.currentAlpha, blendModeColorFilter);
            } finally {
                Scale$$ExternalSyntheticOutline0.m(imageLoader$Builder, m649getSizeNHjbRc);
            }
        } else {
            vectorComponent.draw(layoutNodeDrawScope, this.currentAlpha, blendModeColorFilter);
        }
        this.drawCount = this.invalidateCount$delegate.getIntValue();
    }
}
