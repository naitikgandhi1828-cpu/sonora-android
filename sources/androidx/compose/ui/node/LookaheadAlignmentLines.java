package androidx.compose.ui.node;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.HorizontalAlignmentLine;
import androidx.compose.ui.layout.Placeable;
import androidx.media3.extractor.ts.TsUtil;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.AbstractMap$toString$1;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LookaheadAlignmentLines {
    public final /* synthetic */ int $r8$classId;
    public final Placeable alignmentLinesOwner;
    public boolean previousUsedDuringParentLayout;
    public AlignmentLinesOwner queryOwner;
    public boolean usedByModifierLayout;
    public boolean usedByModifierMeasurement;
    public boolean usedDuringParentLayout;
    public boolean usedDuringParentMeasurement;
    public boolean dirty = true;
    public final HashMap alignmentLineMap = new HashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public LookaheadAlignmentLines(AlignmentLinesOwner alignmentLinesOwner, int i) {
        this.$r8$classId = i;
        this.alignmentLinesOwner = (Placeable) alignmentLinesOwner;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.FunctionReferenceImpl] */
    /* JADX WARN: Type inference failed for: r8v7, types: [androidx.compose.ui.layout.Placeable, androidx.compose.ui.node.AlignmentLinesOwner] */
    public static final void access$addAlignmentLine(LookaheadAlignmentLines lookaheadAlignmentLines, HorizontalAlignmentLine horizontalAlignmentLine, int i, NodeCoordinator nodeCoordinator) {
        lookaheadAlignmentLines.getClass();
        float f = i;
        long Offset = TsUtil.Offset(f, f);
        while (true) {
            switch (lookaheadAlignmentLines.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    LookaheadDelegate lookaheadDelegate = nodeCoordinator.getLookaheadDelegate();
                    Intrinsics.checkNotNull(lookaheadDelegate);
                    long j = lookaheadDelegate.position;
                    Offset = Offset.m285plusMKHz9U(TsUtil.Offset((int) (j >> 32), (int) (j & 4294967295L)), Offset);
                    break;
                default:
                    ReusableGraphicsLayerScope reusableGraphicsLayerScope = NodeCoordinator.graphicsLayerScope;
                    Offset = nodeCoordinator.m469toParentPosition8S9VItk(Offset, true);
                    break;
            }
            nodeCoordinator = nodeCoordinator.wrappedBy;
            Intrinsics.checkNotNull(nodeCoordinator);
            if (nodeCoordinator.equals(lookaheadAlignmentLines.alignmentLinesOwner.getInnerCoordinator())) {
                int round = Math.round(horizontalAlignmentLine instanceof HorizontalAlignmentLine ? Offset.m282getYimpl(Offset) : Offset.m281getXimpl(Offset));
                HashMap hashMap = lookaheadAlignmentLines.alignmentLineMap;
                if (hashMap.containsKey(horizontalAlignmentLine)) {
                    int intValue = ((Number) MapsKt__MapsKt.getValue(horizontalAlignmentLine, hashMap)).intValue();
                    HorizontalAlignmentLine horizontalAlignmentLine2 = AlignmentLineKt.FirstBaseline;
                    round = ((Number) horizontalAlignmentLine.merger.invoke(Integer.valueOf(intValue), Integer.valueOf(round))).intValue();
                }
                hashMap.put(horizontalAlignmentLine, Integer.valueOf(round));
                return;
            }
            if (lookaheadAlignmentLines.getAlignmentLinesMap(nodeCoordinator).containsKey(horizontalAlignmentLine)) {
                float positionFor = lookaheadAlignmentLines.getPositionFor(nodeCoordinator, horizontalAlignmentLine);
                Offset = TsUtil.Offset(positionFor, positionFor);
            }
        }
    }

    public final Map getAlignmentLinesMap(NodeCoordinator nodeCoordinator) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                LookaheadDelegate lookaheadDelegate = nodeCoordinator.getLookaheadDelegate();
                Intrinsics.checkNotNull(lookaheadDelegate);
                return lookaheadDelegate.getMeasureResult$ui_release().getAlignmentLines();
            default:
                return nodeCoordinator.getMeasureResult$ui_release().getAlignmentLines();
        }
    }

    public final int getPositionFor(NodeCoordinator nodeCoordinator, HorizontalAlignmentLine horizontalAlignmentLine) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                LookaheadDelegate lookaheadDelegate = nodeCoordinator.getLookaheadDelegate();
                Intrinsics.checkNotNull(lookaheadDelegate);
                return lookaheadDelegate.get(horizontalAlignmentLine);
            default:
                return nodeCoordinator.get(horizontalAlignmentLine);
        }
    }

    public final boolean getQueried$ui_release() {
        return this.usedDuringParentMeasurement || this.previousUsedDuringParentLayout || this.usedByModifierMeasurement || this.usedByModifierLayout;
    }

    public final boolean getRequired$ui_release() {
        recalculateQueryOwner();
        return this.queryOwner != null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.layout.Placeable, androidx.compose.ui.node.AlignmentLinesOwner] */
    public final void onAlignmentsChanged() {
        this.dirty = true;
        ?? r0 = this.alignmentLinesOwner;
        AlignmentLinesOwner parentAlignmentLinesOwner = r0.getParentAlignmentLinesOwner();
        if (parentAlignmentLinesOwner == null) {
            return;
        }
        if (this.usedDuringParentMeasurement) {
            parentAlignmentLinesOwner.requestMeasure();
        } else if (this.previousUsedDuringParentLayout || this.usedDuringParentLayout) {
            parentAlignmentLinesOwner.requestLayout();
        }
        if (this.usedByModifierMeasurement) {
            r0.requestMeasure();
        }
        if (this.usedByModifierLayout) {
            r0.requestLayout();
        }
        parentAlignmentLinesOwner.getAlignmentLines().onAlignmentsChanged();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.compose.ui.layout.Placeable, androidx.compose.ui.node.AlignmentLinesOwner] */
    public final void recalculate() {
        HashMap hashMap = this.alignmentLineMap;
        hashMap.clear();
        AbstractMap$toString$1 abstractMap$toString$1 = new AbstractMap$toString$1(5, this);
        ?? r2 = this.alignmentLinesOwner;
        r2.forEachChildAlignmentLinesOwner(abstractMap$toString$1);
        hashMap.putAll(getAlignmentLinesMap(r2.getInnerCoordinator()));
        this.dirty = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0020, code lost:
    
        if (r0 != false) goto L29;
     */
    /* JADX WARN: Type inference failed for: r1v0, types: [androidx.compose.ui.layout.Placeable, androidx.compose.ui.node.AlignmentLinesOwner] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void recalculateQueryOwner() {
        LookaheadAlignmentLines alignmentLines;
        LookaheadAlignmentLines alignmentLines2;
        boolean queried$ui_release = getQueried$ui_release();
        ?? r1 = this.alignmentLinesOwner;
        AlignmentLinesOwner alignmentLinesOwner = r1;
        if (!queried$ui_release) {
            AlignmentLinesOwner parentAlignmentLinesOwner = r1.getParentAlignmentLinesOwner();
            if (parentAlignmentLinesOwner == null) {
                return;
            }
            AlignmentLinesOwner alignmentLinesOwner2 = parentAlignmentLinesOwner.getAlignmentLines().queryOwner;
            if (alignmentLinesOwner2 != null) {
                boolean queried$ui_release2 = alignmentLinesOwner2.getAlignmentLines().getQueried$ui_release();
                alignmentLinesOwner = alignmentLinesOwner2;
            }
            AlignmentLinesOwner alignmentLinesOwner3 = this.queryOwner;
            if (alignmentLinesOwner3 == null || alignmentLinesOwner3.getAlignmentLines().getQueried$ui_release()) {
                return;
            }
            AlignmentLinesOwner parentAlignmentLinesOwner2 = alignmentLinesOwner3.getParentAlignmentLinesOwner();
            if (parentAlignmentLinesOwner2 != null && (alignmentLines2 = parentAlignmentLinesOwner2.getAlignmentLines()) != null) {
                alignmentLines2.recalculateQueryOwner();
            }
            AlignmentLinesOwner parentAlignmentLinesOwner3 = alignmentLinesOwner3.getParentAlignmentLinesOwner();
            alignmentLinesOwner = (parentAlignmentLinesOwner3 == null || (alignmentLines = parentAlignmentLinesOwner3.getAlignmentLines()) == null) ? null : alignmentLines.queryOwner;
        }
        this.queryOwner = alignmentLinesOwner;
    }
}
