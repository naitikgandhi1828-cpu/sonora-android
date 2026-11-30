package androidx.compose.ui.layout;

import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.node.MotionReferencePlacementDelegate;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.media3.extractor.ts.TsUtil;
import coil.util.Collections;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public abstract class Placeable {
    public int height;
    public int width;
    public long measuredSize = IntSizeKt.IntSize(0, 0);
    public long measurementConstraints = PlaceableKt.DefaultConstraints;
    public long apparentToRealOffset = 0;

    public abstract class PlacementScope {
        public boolean motionFrameOfReferencePlacement;

        /* JADX WARN: Multi-variable type inference failed */
        public static final void access$handleMotionFrameOfReferencePlacement(PlacementScope placementScope, Placeable placeable) {
            placementScope.getClass();
            if (placeable instanceof MotionReferencePlacementDelegate) {
                ((MotionReferencePlacementDelegate) placeable).setPlacedUnderMotionFrameOfReference(placementScope.motionFrameOfReferencePlacement);
            }
        }

        public static void place$default(PlacementScope placementScope, Placeable placeable, int i, int i2) {
            placementScope.getClass();
            long IntOffset = TsUtil.IntOffset(i, i2);
            access$handleMotionFrameOfReferencePlacement(placementScope, placeable);
            placeable.mo419placeAtf8xVGno(IntOffset.m580plusqkQi6aY(IntOffset, placeable.apparentToRealOffset), 0.0f, (Function1) null);
        }

        /* renamed from: place-70tqf50$default, reason: not valid java name */
        public static void m436place70tqf50$default(PlacementScope placementScope, Placeable placeable, long j) {
            placementScope.getClass();
            access$handleMotionFrameOfReferencePlacement(placementScope, placeable);
            placeable.mo419placeAtf8xVGno(IntOffset.m580plusqkQi6aY(j, placeable.apparentToRealOffset), 0.0f, (Function1) null);
        }

        public static void placeRelative$default(PlacementScope placementScope, Placeable placeable, int i, int i2) {
            long IntOffset = TsUtil.IntOffset(i, i2);
            if (placementScope.getParentLayoutDirection() == LayoutDirection.Ltr || placementScope.getParentWidth() == 0) {
                access$handleMotionFrameOfReferencePlacement(placementScope, placeable);
                placeable.mo419placeAtf8xVGno(IntOffset.m580plusqkQi6aY(IntOffset, placeable.apparentToRealOffset), 0.0f, (Function1) null);
            } else {
                long IntOffset2 = TsUtil.IntOffset((placementScope.getParentWidth() - placeable.width) - ((int) (IntOffset >> 32)), (int) (IntOffset & 4294967295L));
                access$handleMotionFrameOfReferencePlacement(placementScope, placeable);
                placeable.mo419placeAtf8xVGno(IntOffset.m580plusqkQi6aY(IntOffset2, placeable.apparentToRealOffset), 0.0f, (Function1) null);
            }
        }

        public static void placeRelativeWithLayer$default(PlacementScope placementScope, Placeable placeable, int i, int i2) {
            int i3 = PlaceableKt.$r8$clinit;
            RootMeasurePolicy$measure$1 rootMeasurePolicy$measure$1 = RootMeasurePolicy$measure$1.INSTANCE$1;
            long IntOffset = TsUtil.IntOffset(i, i2);
            if (placementScope.getParentLayoutDirection() == LayoutDirection.Ltr || placementScope.getParentWidth() == 0) {
                access$handleMotionFrameOfReferencePlacement(placementScope, placeable);
                placeable.mo419placeAtf8xVGno(IntOffset.m580plusqkQi6aY(IntOffset, placeable.apparentToRealOffset), 0.0f, rootMeasurePolicy$measure$1);
            } else {
                long IntOffset2 = TsUtil.IntOffset((placementScope.getParentWidth() - placeable.width) - ((int) (IntOffset >> 32)), (int) (IntOffset & 4294967295L));
                access$handleMotionFrameOfReferencePlacement(placementScope, placeable);
                placeable.mo419placeAtf8xVGno(IntOffset.m580plusqkQi6aY(IntOffset2, placeable.apparentToRealOffset), 0.0f, rootMeasurePolicy$measure$1);
            }
        }

        public static void placeWithLayer$default(PlacementScope placementScope, Placeable placeable, int i, int i2, Function1 function1, int i3) {
            if ((i3 & 8) != 0) {
                int i4 = PlaceableKt.$r8$clinit;
                function1 = RootMeasurePolicy$measure$1.INSTANCE$1;
            }
            placementScope.getClass();
            long IntOffset = TsUtil.IntOffset(i, i2);
            access$handleMotionFrameOfReferencePlacement(placementScope, placeable);
            placeable.mo419placeAtf8xVGno(IntOffset.m580plusqkQi6aY(IntOffset, placeable.apparentToRealOffset), 0.0f, function1);
        }

        /* renamed from: placeWithLayer-aW-9-wM$default, reason: not valid java name */
        public static void m437placeWithLayeraW9wM$default(PlacementScope placementScope, Placeable placeable, long j) {
            int i = PlaceableKt.$r8$clinit;
            RootMeasurePolicy$measure$1 rootMeasurePolicy$measure$1 = RootMeasurePolicy$measure$1.INSTANCE$1;
            placementScope.getClass();
            access$handleMotionFrameOfReferencePlacement(placementScope, placeable);
            placeable.mo419placeAtf8xVGno(IntOffset.m580plusqkQi6aY(j, placeable.apparentToRealOffset), 0.0f, rootMeasurePolicy$measure$1);
        }

        public abstract LayoutDirection getParentLayoutDirection();

        public abstract int getParentWidth();
    }

    public abstract int get(HorizontalAlignmentLine horizontalAlignmentLine);

    public int getMeasuredHeight() {
        return (int) (this.measuredSize & 4294967295L);
    }

    public int getMeasuredWidth() {
        return (int) (this.measuredSize >> 32);
    }

    public Object getParentData() {
        return null;
    }

    public final void onMeasuredSizeChanged() {
        this.width = Collections.coerceIn((int) (this.measuredSize >> 32), Constraints.m567getMinWidthimpl(this.measurementConstraints), Constraints.m565getMaxWidthimpl(this.measurementConstraints));
        int coerceIn = Collections.coerceIn((int) (this.measuredSize & 4294967295L), Constraints.m566getMinHeightimpl(this.measurementConstraints), Constraints.m564getMaxHeightimpl(this.measurementConstraints));
        this.height = coerceIn;
        int i = this.width;
        long j = this.measuredSize;
        this.apparentToRealOffset = TsUtil.IntOffset((i - ((int) (j >> 32))) / 2, (coerceIn - ((int) (j & 4294967295L))) / 2);
    }

    /* renamed from: placeAt-f8xVGno, reason: not valid java name */
    public void mo433placeAtf8xVGno(long j, float f, GraphicsLayer graphicsLayer) {
        mo419placeAtf8xVGno(j, f, (Function1) null);
    }

    /* renamed from: placeAt-f8xVGno */
    public abstract void mo419placeAtf8xVGno(long j, float f, Function1 function1);

    /* renamed from: setMeasuredSize-ozmzZPI, reason: not valid java name */
    public final void m434setMeasuredSizeozmzZPI(long j) {
        if (IntSize.m582equalsimpl0(this.measuredSize, j)) {
            return;
        }
        this.measuredSize = j;
        onMeasuredSizeChanged();
    }

    /* renamed from: setMeasurementConstraints-BRTryo0, reason: not valid java name */
    public final void m435setMeasurementConstraintsBRTryo0(long j) {
        if (Constraints.m559equalsimpl0(this.measurementConstraints, j)) {
            return;
        }
        this.measurementConstraints = j;
        onMeasuredSizeChanged();
    }
}
