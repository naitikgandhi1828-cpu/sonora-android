package kotlin.collections;

import android.os.CancellationSignal;
import androidx.activity.compose.BackHandlerKt$BackHandler$2$1$invoke$$inlined$onDispose$1;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode$applySemantics$2;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.SimpleGraphicsLayerModifier;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.vector.GroupComponent;
import androidx.compose.ui.graphics.vector.VNode;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.layout.HorizontalAlignmentLine;
import androidx.compose.ui.node.AlignmentLinesOwner;
import androidx.compose.ui.node.LookaheadAlignmentLines;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.NodeCoordinator$drawBlock$1;
import androidx.compose.ui.platform.DisposableSaveableStateRegistry;
import androidx.compose.ui.platform.GlobalSnapshotManager;
import androidx.compose.ui.platform.GraphicsLayerOwnerLayer;
import androidx.compose.ui.platform.InputMethodSession;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.text.font.FontFamilyResolverImpl;
import androidx.compose.ui.text.font.TypefaceRequest;
import androidx.compose.ui.text.input.NullableInputConnectionWrapperApi25;
import coil.ImageLoader$Builder;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.channels.BufferedChannel;

/* loaded from: classes.dex */
public final class AbstractMap$toString$1 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AbstractMap$toString$1(int i, Object obj) {
        super(1);
        this.$r8$classId = i;
        this.this$0 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0096  */
    /* JADX WARN: Type inference failed for: r7v10, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r7v12, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r7v16, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r8v9, types: [androidx.compose.ui.layout.Placeable, androidx.compose.ui.node.AlignmentLinesOwner] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        int i;
        MutableVector mutableVector;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Map.Entry it = (Map.Entry) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                AbstractMap abstractMap = (AbstractMap) this.this$0;
                abstractMap.getClass();
                StringBuilder sb = new StringBuilder();
                Object key = it.getKey();
                sb.append(key == abstractMap ? "(this Map)" : String.valueOf(key));
                sb.append('=');
                Object value = it.getValue();
                sb.append(value != abstractMap ? String.valueOf(value) : "(this Map)");
                return sb.toString();
            case 1:
                ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) obj;
                SimpleGraphicsLayerModifier simpleGraphicsLayerModifier = (SimpleGraphicsLayerModifier) this.this$0;
                reusableGraphicsLayerScope.setScaleX(simpleGraphicsLayerModifier.scaleX);
                reusableGraphicsLayerScope.setScaleY(simpleGraphicsLayerModifier.scaleY);
                reusableGraphicsLayerScope.setAlpha(simpleGraphicsLayerModifier.alpha);
                reusableGraphicsLayerScope.setTranslationX(simpleGraphicsLayerModifier.translationX);
                reusableGraphicsLayerScope.setTranslationY(simpleGraphicsLayerModifier.translationY);
                reusableGraphicsLayerScope.setShadowElevation(simpleGraphicsLayerModifier.shadowElevation);
                float f = simpleGraphicsLayerModifier.rotationX;
                if (reusableGraphicsLayerScope.rotationX != f) {
                    reusableGraphicsLayerScope.mutatedFields |= 256;
                    reusableGraphicsLayerScope.rotationX = f;
                }
                float f2 = simpleGraphicsLayerModifier.rotationY;
                if (reusableGraphicsLayerScope.rotationY != f2) {
                    reusableGraphicsLayerScope.mutatedFields |= 512;
                    reusableGraphicsLayerScope.rotationY = f2;
                }
                reusableGraphicsLayerScope.setRotationZ(simpleGraphicsLayerModifier.rotationZ);
                float f3 = simpleGraphicsLayerModifier.cameraDistance;
                if (reusableGraphicsLayerScope.cameraDistance != f3) {
                    reusableGraphicsLayerScope.mutatedFields |= 2048;
                    reusableGraphicsLayerScope.cameraDistance = f3;
                }
                reusableGraphicsLayerScope.m352setTransformOrigin__ExYCQ(simpleGraphicsLayerModifier.transformOrigin);
                reusableGraphicsLayerScope.setShape(simpleGraphicsLayerModifier.shape);
                reusableGraphicsLayerScope.setClip(simpleGraphicsLayerModifier.clip);
                if (!Intrinsics.areEqual((Object) null, (Object) null)) {
                    reusableGraphicsLayerScope.mutatedFields |= 131072;
                }
                reusableGraphicsLayerScope.m349setAmbientShadowColor8_81llA(simpleGraphicsLayerModifier.ambientShadowColor);
                reusableGraphicsLayerScope.m351setSpotShadowColor8_81llA(simpleGraphicsLayerModifier.spotShadowColor);
                reusableGraphicsLayerScope.m350setCompositingStrategyaDBOjCE(simpleGraphicsLayerModifier.compositingStrategy);
                return Unit.INSTANCE;
            case 2:
                DrawScope drawScope = (DrawScope) obj;
                GraphicsLayer graphicsLayer = (GraphicsLayer) this.this$0;
                AndroidPath androidPath = graphicsLayer.outlinePath;
                if (graphicsLayer.usePathForClip && graphicsLayer.clip && androidPath != null) {
                    ?? r7 = graphicsLayer.drawBlock;
                    ImageLoader$Builder drawContext = drawScope.getDrawContext();
                    long m649getSizeNHjbRc = drawContext.m649getSizeNHjbRc();
                    drawContext.getCanvas().save();
                    try {
                        ((ImageLoader$Builder) ((DrawResult) drawContext.applicationContext).block).getCanvas().mo297clipPathmtrdDE(androidPath, 1);
                        r7.invoke(drawScope);
                    } finally {
                        Scale$$ExternalSyntheticOutline0.m(drawContext, m649getSizeNHjbRc);
                    }
                } else {
                    graphicsLayer.drawBlock.invoke(drawScope);
                }
                return Unit.INSTANCE;
            case 3:
                VNode vNode = (VNode) obj;
                GroupComponent groupComponent = (GroupComponent) this.this$0;
                groupComponent.markTintForVNode(vNode);
                ?? r72 = groupComponent.invalidateListener;
                if (r72 != 0) {
                    r72.invoke(vNode);
                }
                return Unit.INSTANCE;
            case 4:
                Throwable th = (Throwable) obj;
                SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.this$0;
                CancellableContinuationImpl cancellableContinuationImpl = pointerEventHandlerCoroutine.pointerAwaiter;
                if (cancellableContinuationImpl != null) {
                    cancellableContinuationImpl.cancel(th);
                }
                pointerEventHandlerCoroutine.pointerAwaiter = null;
                return Unit.INSTANCE;
            case OffsetKt.Right /* 5 */:
                AlignmentLinesOwner alignmentLinesOwner = (AlignmentLinesOwner) obj;
                if (alignmentLinesOwner.isPlaced()) {
                    if (alignmentLinesOwner.getAlignmentLines().dirty) {
                        alignmentLinesOwner.layoutChildren();
                    }
                    Iterator it2 = alignmentLinesOwner.getAlignmentLines().alignmentLineMap.entrySet().iterator();
                    while (true) {
                        boolean hasNext = it2.hasNext();
                        LookaheadAlignmentLines lookaheadAlignmentLines = (LookaheadAlignmentLines) this.this$0;
                        if (hasNext) {
                            Map.Entry entry = (Map.Entry) it2.next();
                            LookaheadAlignmentLines.access$addAlignmentLine(lookaheadAlignmentLines, (HorizontalAlignmentLine) entry.getKey(), ((Number) entry.getValue()).intValue(), alignmentLinesOwner.getInnerCoordinator());
                        } else {
                            NodeCoordinator nodeCoordinator = alignmentLinesOwner.getInnerCoordinator().wrappedBy;
                            Intrinsics.checkNotNull(nodeCoordinator);
                            while (!nodeCoordinator.equals(lookaheadAlignmentLines.alignmentLinesOwner.getInnerCoordinator())) {
                                for (HorizontalAlignmentLine horizontalAlignmentLine : lookaheadAlignmentLines.getAlignmentLinesMap(nodeCoordinator).keySet()) {
                                    LookaheadAlignmentLines.access$addAlignmentLine(lookaheadAlignmentLines, horizontalAlignmentLine, lookaheadAlignmentLines.getPositionFor(nodeCoordinator, horizontalAlignmentLine), nodeCoordinator);
                                }
                                nodeCoordinator = nodeCoordinator.wrappedBy;
                                Intrinsics.checkNotNull(nodeCoordinator);
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            case OffsetKt.End /* 6 */:
                return new BackHandlerKt$BackHandler$2$1$invoke$$inlined$onDispose$1(8, (DisposableSaveableStateRegistry) this.this$0);
            case 7:
                boolean compareAndSet = GlobalSnapshotManager.sent.compareAndSet(false, true);
                Unit unit = Unit.INSTANCE;
                if (compareAndSet) {
                    ((BufferedChannel) this.this$0).mo743trySendJP2dKIU(unit);
                }
                return unit;
            case 8:
                DrawScope drawScope2 = (DrawScope) obj;
                Canvas canvas = drawScope2.getDrawContext().getCanvas();
                NodeCoordinator$drawBlock$1 nodeCoordinator$drawBlock$1 = ((GraphicsLayerOwnerLayer) this.this$0).drawBlock;
                if (nodeCoordinator$drawBlock$1 != null) {
                    nodeCoordinator$drawBlock$1.invoke(canvas, (GraphicsLayer) drawScope2.getDrawContext().defaults);
                }
                return Unit.INSTANCE;
            case OffsetKt.Start /* 9 */:
                NullableInputConnectionWrapperApi25 nullableInputConnectionWrapperApi25 = (NullableInputConnectionWrapperApi25) obj;
                RecordingInputConnection recordingInputConnection = nullableInputConnectionWrapperApi25.delegate;
                if (recordingInputConnection != null) {
                    nullableInputConnectionWrapperApi25.closeDelegate(recordingInputConnection);
                    nullableInputConnectionWrapperApi25.delegate = null;
                }
                InputMethodSession inputMethodSession = (InputMethodSession) this.this$0;
                MutableVector mutableVector2 = inputMethodSession.connections;
                int i2 = mutableVector2.size;
                if (i2 > 0) {
                    Object[] objArr = mutableVector2.content;
                    i = 0;
                    while (!Intrinsics.areEqual((WeakReference) objArr[i], nullableInputConnectionWrapperApi25)) {
                        i++;
                        if (i >= i2) {
                        }
                    }
                    mutableVector = inputMethodSession.connections;
                    if (i >= 0) {
                        mutableVector.removeAt(i);
                    }
                    if (mutableVector.isEmpty()) {
                        inputMethodSession.onAllConnectionsClosed.invoke();
                    }
                    return Unit.INSTANCE;
                }
                i = -1;
                mutableVector = inputMethodSession.connections;
                if (i >= 0) {
                }
                if (mutableVector.isEmpty()) {
                }
                return Unit.INSTANCE;
            case OffsetKt.Left /* 10 */:
                if (((Throwable) obj) != null) {
                    ((CancellationSignal) this.this$0).cancel();
                }
                return Unit.INSTANCE;
            case 11:
                SemanticsPropertiesKt.m506setRolekuIjeqM((SemanticsConfiguration) obj, ((Role) this.this$0).value);
                return Unit.INSTANCE;
            case 12:
                ((List) obj).add((Float) ((LazyLayoutSemanticsModifierNode$applySemantics$2) this.this$0).invoke());
                return true;
            case 13:
                TypefaceRequest typefaceRequest = (TypefaceRequest) obj;
                return ((FontFamilyResolverImpl) this.this$0).resolve(new TypefaceRequest(null, typefaceRequest.fontWeight, typefaceRequest.fontStyle, typefaceRequest.fontSynthesis, typefaceRequest.resourceLoaderCacheKey)).value;
            default:
                return obj == ((AbstractCollection) this.this$0) ? "(this Collection)" : String.valueOf(obj);
        }
    }
}
