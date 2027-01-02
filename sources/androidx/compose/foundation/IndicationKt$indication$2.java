package androidx.compose.foundation;

import android.graphics.Typeface;
import android.text.Spannable;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.SuspendAnimationKt$animate$7;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuColors;
import androidx.compose.foundation.contextmenu.ContextMenuScope;
import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.foundation.gestures.DragGestureNode;
import androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1;
import androidx.compose.foundation.text.selection.SelectionMagnifierKt;
import androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1;
import androidx.compose.foundation.text.selection.SelectionManager;
import androidx.compose.material3.ScaffoldKt$Scaffold$1$1;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.PainterNode$measure$1;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.android.style.TypefaceSpan;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyResolverImpl;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.TypefaceResult$Immutable;
import androidx.compose.ui.text.platform.AndroidParagraphIntrinsics;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntSizeKt;
import coil.ImageLoader$Builder;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class IndicationKt$indication$2 extends Lambda implements Function3 {
    public final /* synthetic */ Object $indication;
    public final /* synthetic */ Object $interactionSource;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ IndicationKt$indication$2(Object obj, int i, Object obj2) {
        super(3);
        this.$r8$classId = i;
        this.$indication = obj;
        this.$interactionSource = obj2;
    }

    /* JADX WARN: Type inference failed for: r10v19, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r2v2, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r7v10, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long IntSize;
        Typeface typeface;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                ((Number) obj3).intValue();
                composerImpl.startReplaceGroup(-353972293);
                IndicationInstance rememberUpdatedInstance = ((Indication) this.$indication).rememberUpdatedInstance((InteractionSource) this.$interactionSource, composerImpl);
                boolean changed = composerImpl.changed(rememberUpdatedInstance);
                Object rememberedValue = composerImpl.rememberedValue();
                if (changed || rememberedValue == Composer$Companion.Empty) {
                    rememberedValue = new IndicationModifier(rememberUpdatedInstance);
                    composerImpl.updateRememberedValue(rememberedValue);
                }
                IndicationModifier indicationModifier = (IndicationModifier) rememberedValue;
                composerImpl.end(false);
                return indicationModifier;
            case 1:
                MeasureScope measureScope = (MeasureScope) obj;
                Placeable mo415measureBRTryo0 = ((Measurable) obj2).mo415measureBRTryo0(((Constraints) obj3).value);
                if (measureScope.isLookingAhead()) {
                    if (!((Boolean) ((Lambda) this.$indication).invoke(((Transition) this.$interactionSource).targetState$delegate.getValue())).booleanValue()) {
                        IntSize = 0;
                        return measureScope.layout$1((int) (IntSize >> 32), (int) (IntSize & 4294967295L), EmptyMap.INSTANCE, new PainterNode$measure$1(mo415measureBRTryo0, 1));
                    }
                }
                IntSize = IntSizeKt.IntSize(mo415measureBRTryo0.width, mo415measureBRTryo0.height);
                return measureScope.layout$1((int) (IntSize >> 32), (int) (IntSize & 4294967295L), EmptyMap.INSTANCE, new PainterNode$measure$1(mo415measureBRTryo0, 1));
            case 2:
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                if ((((Number) obj3).intValue() & 17) == 16 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    Object rememberedValue2 = composerImpl2.rememberedValue();
                    if (rememberedValue2 == Composer$Companion.Empty) {
                        rememberedValue2 = new ContextMenuScope();
                        composerImpl2.updateRememberedValue(rememberedValue2);
                    }
                    ContextMenuScope contextMenuScope = (ContextMenuScope) rememberedValue2;
                    contextMenuScope.composables.clear();
                    ((Lambda) this.$indication).invoke(contextMenuScope);
                    contextMenuScope.Content$foundation_release((ContextMenuColors) this.$interactionSource, composerImpl2, 0);
                }
                return Unit.INSTANCE;
            case 3:
                PointerInputChange pointerInputChange = (PointerInputChange) obj;
                PointerInputChange pointerInputChange2 = (PointerInputChange) obj2;
                long j = ((Offset) obj3).packedValue;
                DragGestureNode dragGestureNode = (DragGestureNode) this.$indication;
                if (((Boolean) dragGestureNode.canDrag.invoke(pointerInputChange)).booleanValue()) {
                    if (!dragGestureNode.isListeningForEvents) {
                        if (dragGestureNode.channel == null) {
                            dragGestureNode.channel = ChannelKt.Channel$default(Integer.MAX_VALUE, 6, null);
                        }
                        dragGestureNode.isListeningForEvents = true;
                        JobKt.launch$default(dragGestureNode.getCoroutineScope(), null, null, new DragGestureNode$startListeningForEvents$1(dragGestureNode, null), 3);
                    }
                    TextRangeKt.addPointerInputChange((VelocityTracker) this.$interactionSource, pointerInputChange);
                    long m284minusMKHz9U = Offset.m284minusMKHz9U(pointerInputChange2.position, j);
                    BufferedChannel bufferedChannel = dragGestureNode.channel;
                    if (bufferedChannel != null) {
                        bufferedChannel.mo743trySendJP2dKIU(new DragEvent.DragStarted(m284minusMKHz9U));
                    }
                }
                return Unit.INSTANCE;
            case 4:
                ComposerImpl composerImpl3 = (ComposerImpl) obj2;
                ((Number) obj3).intValue();
                composerImpl3.startReplaceGroup(-102778667);
                Object rememberedValue3 = composerImpl3.rememberedValue();
                Object obj4 = Composer$Companion.Empty;
                if (rememberedValue3 == obj4) {
                    rememberedValue3 = Transition$$ExternalSyntheticOutline0.m(AnchoredGroupPath.createCompositionCoroutineScope(composerImpl3), composerImpl3);
                }
                ContextScope contextScope = ((CompositionScopedCoroutineScopeCanceller) rememberedValue3).coroutineScope;
                Object rememberedValue4 = composerImpl3.rememberedValue();
                if (rememberedValue4 == obj4) {
                    rememberedValue4 = AnchoredGroupPath.mutableStateOf(null, NeverEqualPolicy.INSTANCE$3);
                    composerImpl3.updateRememberedValue(rememberedValue4);
                }
                MutableState mutableState = (MutableState) rememberedValue4;
                MutableState rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState((Function1) this.$indication, composerImpl3);
                Object obj5 = (MutableInteractionSourceImpl) this.$interactionSource;
                boolean changed2 = composerImpl3.changed(obj5);
                Object rememberedValue5 = composerImpl3.rememberedValue();
                if (changed2 || rememberedValue5 == obj4) {
                    rememberedValue5 = new ScaffoldKt$Scaffold$1$1(mutableState, 22, obj5);
                    composerImpl3.updateRememberedValue(rememberedValue5);
                }
                AnchoredGroupPath.DisposableEffect(obj5, (Function1) rememberedValue5, composerImpl3);
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                boolean changedInstance = composerImpl3.changedInstance(contextScope) | composerImpl3.changed(obj5) | composerImpl3.changed(rememberUpdatedState);
                Object rememberedValue6 = composerImpl3.rememberedValue();
                if (changedInstance || rememberedValue6 == obj4) {
                    Object textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1 = new TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1(contextScope, mutableState, (MutableInteractionSourceImpl) this.$interactionSource, rememberUpdatedState, null);
                    composerImpl3.updateRememberedValue(textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1);
                    rememberedValue6 = textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1;
                }
                Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(companion, obj5, (Function2) rememberedValue6);
                composerImpl3.end(false);
                return pointerInput;
            case OffsetKt.Right /* 5 */:
                ComposerImpl composerImpl4 = (ComposerImpl) obj2;
                ((Number) obj3).intValue();
                composerImpl4.startReplaceGroup(759876635);
                Object rememberedValue7 = composerImpl4.rememberedValue();
                NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
                if (rememberedValue7 == neverEqualPolicy) {
                    rememberedValue7 = AnchoredGroupPath.derivedStateOf((Function0) this.$indication);
                    composerImpl4.updateRememberedValue(rememberedValue7);
                }
                State state = (State) rememberedValue7;
                Object rememberedValue8 = composerImpl4.rememberedValue();
                if (rememberedValue8 == neverEqualPolicy) {
                    rememberedValue8 = new Animatable(new Offset(((Offset) state.getValue()).packedValue), SelectionMagnifierKt.UnspecifiedSafeOffsetVectorConverter, new Offset(SelectionMagnifierKt.OffsetDisplacementThreshold), 8);
                    composerImpl4.updateRememberedValue(rememberedValue8);
                }
                Animatable animatable = (Animatable) rememberedValue8;
                Unit unit = Unit.INSTANCE;
                boolean changedInstance2 = composerImpl4.changedInstance(animatable);
                Object rememberedValue9 = composerImpl4.rememberedValue();
                if (changedInstance2 || rememberedValue9 == neverEqualPolicy) {
                    rememberedValue9 = new SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1(state, animatable, null);
                    composerImpl4.updateRememberedValue(rememberedValue9);
                }
                AnchoredGroupPath.LaunchedEffect(composerImpl4, unit, (Function2) rememberedValue9);
                AnimationState animationState = animatable.internalState;
                boolean changed3 = composerImpl4.changed(animationState);
                Object rememberedValue10 = composerImpl4.rememberedValue();
                if (changed3 || rememberedValue10 == neverEqualPolicy) {
                    rememberedValue10 = new SuspendAnimationKt$animate$7(2, animationState);
                    composerImpl4.updateRememberedValue(rememberedValue10);
                }
                Modifier modifier = (Modifier) ((Function1) this.$interactionSource).invoke((Function0) rememberedValue10);
                composerImpl4.end(false);
                return modifier;
            default:
                SpanStyle spanStyle = (SpanStyle) obj;
                int intValue = ((Number) obj2).intValue();
                int intValue2 = ((Number) obj3).intValue();
                FontFamily fontFamily = spanStyle.fontFamily;
                FontWeight fontWeight = spanStyle.fontWeight;
                if (fontWeight == null) {
                    fontWeight = FontWeight.Normal;
                }
                FontStyle fontStyle = spanStyle.fontStyle;
                int i = fontStyle != null ? fontStyle.value : 0;
                FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                int i2 = fontSynthesis != null ? fontSynthesis.value : 1;
                AndroidParagraphIntrinsics androidParagraphIntrinsics = (AndroidParagraphIntrinsics) ((SelectionManager.AnonymousClass2) this.$interactionSource).this$0;
                TypefaceResult$Immutable m537resolveDPcqOEQ = ((FontFamilyResolverImpl) androidParagraphIntrinsics.fontFamilyResolver).m537resolveDPcqOEQ(fontFamily, fontWeight, i, i2);
                if (m537resolveDPcqOEQ instanceof TypefaceResult$Immutable) {
                    Object obj6 = m537resolveDPcqOEQ.value;
                    Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type android.graphics.Typeface");
                    typeface = (Typeface) obj6;
                } else {
                    ImageLoader$Builder imageLoader$Builder = new ImageLoader$Builder(m537resolveDPcqOEQ, androidParagraphIntrinsics.resolvedTypefaces);
                    androidParagraphIntrinsics.resolvedTypefaces = imageLoader$Builder;
                    Object obj7 = imageLoader$Builder.options;
                    Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type android.graphics.Typeface");
                    typeface = (Typeface) obj7;
                }
                ((Spannable) this.$indication).setSpan(new TypefaceSpan(0, typeface), intValue, intValue2, 33);
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public IndicationKt$indication$2(Function1 function1, Transition transition) {
        super(3);
        this.$r8$classId = 1;
        this.$indication = (Lambda) function1;
        this.$interactionSource = transition;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public IndicationKt$indication$2(Function1 function1, ContextMenuColors contextMenuColors) {
        super(3);
        this.$r8$classId = 2;
        this.$indication = (Lambda) function1;
        this.$interactionSource = contextMenuColors;
    }
}
