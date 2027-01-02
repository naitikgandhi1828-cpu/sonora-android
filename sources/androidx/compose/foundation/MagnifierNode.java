package androidx.compose.foundation;

import android.view.View;
import android.widget.Magnifier;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.GlobalPositionAwareModifierNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.node.Snake;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.media3.extractor.ts.TsUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelKt;

/* loaded from: classes.dex */
public final class MagnifierNode extends Modifier.Node implements GlobalPositionAwareModifierNode, DrawModifierNode, SemanticsModifierNode, ObserverModifierNode {
    public DerivedSnapshotState anchorPositionInRootState;
    public boolean clippingEnabled;
    public float cornerRadius;
    public Density density;
    public BufferedChannel drawSignalChannel;
    public float elevation;
    public DrawResult magnifier;
    public Function1 magnifierCenter;
    public Function1 onSizeChanged;
    public NoIndicationInstance platformMagnifierFactory;
    public IntSize previousSize;
    public long size;
    public Lambda sourceCenter;
    public boolean useTextDefault;
    public View view;
    public float zoom;
    public final ParcelableSnapshotMutableState layoutCoordinates$delegate = AnchoredGroupPath.mutableStateOf(null, NeverEqualPolicy.INSTANCE);
    public long sourceCenterInRoot = 9205357640488583168L;

    /* JADX WARN: Multi-variable type inference failed */
    public MagnifierNode(Function1 function1, Function1 function12, Function1 function13, float f, boolean z, long j, float f2, float f3, boolean z2, NoIndicationInstance noIndicationInstance) {
        this.sourceCenter = (Lambda) function1;
        this.magnifierCenter = function12;
        this.onSizeChanged = function13;
        this.zoom = f;
        this.useTextDefault = z;
        this.size = j;
        this.cornerRadius = f2;
        this.elevation = f3;
        this.clippingEnabled = z2;
        this.platformMagnifierFactory = noIndicationInstance;
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final void applySemantics(SemanticsConfiguration semanticsConfiguration) {
        semanticsConfiguration.set(Magnifier_androidKt.MagnifierPositionInRoot, new MagnifierNode$applySemantics$1(this, 0));
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void draw(LayoutNodeDrawScope layoutNodeDrawScope) {
        layoutNodeDrawScope.drawContent();
        BufferedChannel bufferedChannel = this.drawSignalChannel;
        if (bufferedChannel != null) {
            bufferedChannel.mo743trySendJP2dKIU(Unit.INSTANCE);
        }
    }

    /* renamed from: getAnchorPositionInRoot-F1C5BW0, reason: not valid java name */
    public final long m41getAnchorPositionInRootF1C5BW0() {
        if (this.anchorPositionInRootState == null) {
            this.anchorPositionInRootState = AnchoredGroupPath.derivedStateOf(new MagnifierNode$applySemantics$1(this, 1));
        }
        DerivedSnapshotState derivedSnapshotState = this.anchorPositionInRootState;
        if (derivedSnapshotState != null) {
            return ((Offset) derivedSnapshotState.getValue()).packedValue;
        }
        return 9205357640488583168L;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        onObservedReadsChanged();
        this.drawSignalChannel = ChannelKt.Channel$default(0, 7, null);
        JobKt.launch$default(getCoroutineScope(), null, null, new MagnifierNode$onAttach$1(this, null), 3);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        DrawResult drawResult = this.magnifier;
        if (drawResult != null) {
            ((Magnifier) drawResult.block).dismiss();
        }
        this.magnifier = null;
    }

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public final void onGloballyPositioned(NodeCoordinator nodeCoordinator) {
        this.layoutCoordinates$delegate.setValue(nodeCoordinator);
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void onObservedReadsChanged() {
        Snake.observeReads(this, new MagnifierNode$applySemantics$1(this, 2));
    }

    public final void recreateMagnifier() {
        DrawResult drawResult;
        DrawResult drawResult2 = this.magnifier;
        if (drawResult2 != null) {
            ((Magnifier) drawResult2.block).dismiss();
        }
        View view = this.view;
        if (view == null) {
            view = Snake.requireView(this);
        }
        this.view = view;
        Density density = this.density;
        if (density == null) {
            density = Snake.requireLayoutNode(this).density;
        }
        this.density = density;
        NoIndicationInstance noIndicationInstance = this.platformMagnifierFactory;
        boolean z = this.useTextDefault;
        long j = this.size;
        float f = this.cornerRadius;
        float f2 = this.elevation;
        boolean z2 = this.clippingEnabled;
        float f3 = this.zoom;
        noIndicationInstance.getClass();
        if (z) {
            drawResult = new DrawResult(new Magnifier(view));
        } else {
            long mo60toSizeXkaWNTQ = density.mo60toSizeXkaWNTQ(j);
            float mo59toPx0680j_4 = density.mo59toPx0680j_4(f);
            float mo59toPx0680j_42 = density.mo59toPx0680j_4(f2);
            Magnifier.Builder builder = new Magnifier.Builder(view);
            if (mo60toSizeXkaWNTQ != 9205357640488583168L) {
                builder.setSize(MathKt.roundToInt(Size.m294getWidthimpl(mo60toSizeXkaWNTQ)), MathKt.roundToInt(Size.m292getHeightimpl(mo60toSizeXkaWNTQ)));
            }
            if (!Float.isNaN(mo59toPx0680j_4)) {
                builder.setCornerRadius(mo59toPx0680j_4);
            }
            if (!Float.isNaN(mo59toPx0680j_42)) {
                builder.setElevation(mo59toPx0680j_42);
            }
            if (!Float.isNaN(f3)) {
                builder.setInitialZoom(f3);
            }
            builder.setClippingEnabled(z2);
            drawResult = new DrawResult(builder.build());
        }
        this.magnifier = drawResult;
        updateSizeIfNecessary();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public final void updateMagnifier() {
        Density density = this.density;
        if (density == null) {
            density = Snake.requireLayoutNode(this).density;
            this.density = density;
        }
        long j = ((Offset) this.sourceCenter.invoke(density)).packedValue;
        long j2 = 9205357640488583168L;
        if (!TsUtil.m632isSpecifiedk4lQ0M(j) || !TsUtil.m632isSpecifiedk4lQ0M(m41getAnchorPositionInRootF1C5BW0())) {
            this.sourceCenterInRoot = 9205357640488583168L;
            DrawResult drawResult = this.magnifier;
            if (drawResult != null) {
                ((Magnifier) drawResult.block).dismiss();
                return;
            }
            return;
        }
        this.sourceCenterInRoot = Offset.m285plusMKHz9U(m41getAnchorPositionInRootF1C5BW0(), j);
        Function1 function1 = this.magnifierCenter;
        if (function1 != null) {
            long j3 = ((Offset) function1.invoke(density)).packedValue;
            Offset offset = new Offset(j3);
            if (!TsUtil.m632isSpecifiedk4lQ0M(j3)) {
                offset = null;
            }
            if (offset != null) {
                j2 = Offset.m285plusMKHz9U(m41getAnchorPositionInRootF1C5BW0(), offset.packedValue);
            }
        }
        if (this.magnifier == null) {
            recreateMagnifier();
        }
        DrawResult drawResult2 = this.magnifier;
        if (drawResult2 != null) {
            long j4 = this.sourceCenterInRoot;
            float f = this.zoom;
            drawResult2.getClass();
            boolean isNaN = Float.isNaN(f);
            Magnifier magnifier = (Magnifier) drawResult2.block;
            if (!isNaN) {
                magnifier.setZoom(f);
            }
            if (TsUtil.m632isSpecifiedk4lQ0M(j2)) {
                magnifier.show(Offset.m281getXimpl(j4), Offset.m282getYimpl(j4), Offset.m281getXimpl(j2), Offset.m282getYimpl(j2));
            } else {
                magnifier.show(Offset.m281getXimpl(j4), Offset.m282getYimpl(j4));
            }
        }
        updateSizeIfNecessary();
    }

    public final void updateSizeIfNecessary() {
        Density density;
        DrawResult drawResult = this.magnifier;
        if (drawResult == null || (density = this.density) == null) {
            return;
        }
        Magnifier magnifier = (Magnifier) drawResult.block;
        long IntSize = IntSizeKt.IntSize(magnifier.getWidth(), magnifier.getHeight());
        IntSize intSize = this.previousSize;
        if (intSize != null && IntSize == intSize.packedValue) {
            return;
        }
        Function1 function1 = this.onSizeChanged;
        if (function1 != null) {
            function1.invoke(new DpSize(density.mo57toDpSizekrfVVM(IntSizeKt.m587toSizeozmzZPI(IntSizeKt.IntSize(magnifier.getWidth(), magnifier.getHeight())))));
        }
        this.previousSize = new IntSize(IntSizeKt.IntSize(magnifier.getWidth(), magnifier.getHeight()));
    }
}
