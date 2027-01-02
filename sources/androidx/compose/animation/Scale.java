package androidx.compose.animation;

import androidx.collection.MutableScatterMap;
import androidx.collection.ScatterMapKt;
import androidx.compose.animation.AnimatedContentTransitionScopeImpl;
import androidx.compose.animation.AnimatedContentTransitionScopeImpl.SizeModifier;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.TwoWayConverterImpl;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.animation.core.VisibilityThresholdsKt;
import androidx.compose.foundation.IndicationKt$indication$2;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.text.TextFieldCursorKt$cursor$1;
import androidx.compose.foundation.text.TextFieldSizeKt$textFieldMinSize$1;
import androidx.compose.material3.ScaffoldKt$Scaffold$1$1;
import androidx.compose.material3.ScaffoldKt$Scaffold$2;
import androidx.compose.material3.SliderKt$SliderImpl$3;
import androidx.compose.material3.SliderKt$sliderSemantics$1;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$1$1;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.runtime.snapshots.GlobalSnapshot$1$1$1;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.CacheDrawScope$onDrawBehind$1;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.NodeCoordinator$drawBlock$1;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import java.io.Serializable;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class Scale {
    /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AnimatedContent(final Serializable serializable, final Modifier modifier, final Function1 function1, Alignment alignment, final String str, Function1 function12, final ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, final int i, final int i2) {
        int i3;
        Alignment alignment2;
        int i4;
        final Function1 function13;
        RecomposeScopeImpl endRestartGroup;
        composerImpl.startRestartGroup(2132720749);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? composerImpl.changed(serializable) : composerImpl.changedInstance(serializable) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerImpl.changedInstance(function1) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            alignment2 = alignment;
            i3 |= composerImpl.changed(alignment2) ? 2048 : 1024;
            if ((i & 24576) == 0) {
                i3 |= composerImpl.changed(str) ? 16384 : 8192;
            }
            i4 = i3 | 196608;
            if ((1572864 & i) == 0) {
                i4 |= composerImpl.changedInstance(composableLambdaImpl) ? 1048576 : 524288;
            }
            if ((599187 & i4) == 599186 || !composerImpl.getSkipping()) {
                Alignment alignment3 = i5 == 0 ? Alignment.Companion.TopStart : alignment2;
                CrossfadeKt$Crossfade$3 crossfadeKt$Crossfade$3 = CrossfadeKt$Crossfade$3.INSTANCE$1;
                Transition updateTransition = TransitionKt.updateTransition(serializable, str, composerImpl, (i4 & 14) | ((i4 >> 9) & 112), 0);
                int i6 = i4 & 8176;
                int i7 = i4 >> 3;
                AnimatedContent(updateTransition, modifier, function1, alignment3, crossfadeKt$Crossfade$3, composableLambdaImpl, composerImpl, i6 | (57344 & i7) | (i7 & 458752));
                alignment2 = alignment3;
                function13 = crossfadeKt$Crossfade$3;
            } else {
                composerImpl.skipToGroupEnd();
                function13 = function12;
            }
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
                final Alignment alignment4 = alignment2;
                endRestartGroup.block = new Function2() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                        ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImpl;
                        String str2 = str;
                        Scale.AnimatedContent(serializable, modifier, function1, alignment4, str2, function13, composableLambdaImpl2, (ComposerImpl) obj, updateChangedFlags, i2);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        alignment2 = alignment;
        if ((i & 24576) == 0) {
        }
        i4 = i3 | 196608;
        if ((1572864 & i) == 0) {
        }
        if ((599187 & i4) == 599186) {
        }
        if (i5 == 0) {
        }
        CrossfadeKt$Crossfade$3 crossfadeKt$Crossfade$32 = CrossfadeKt$Crossfade$3.INSTANCE$1;
        Transition updateTransition2 = TransitionKt.updateTransition(serializable, str, composerImpl, (i4 & 14) | ((i4 >> 9) & 112), 0);
        int i62 = i4 & 8176;
        int i72 = i4 >> 3;
        AnimatedContent(updateTransition2, modifier, function1, alignment3, crossfadeKt$Crossfade$32, composableLambdaImpl, composerImpl, i62 | (57344 & i72) | (i72 & 458752));
        alignment2 = alignment3;
        function13 = crossfadeKt$Crossfade$32;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AnimatedEnterExitImpl(final Transition transition, final Function1 function1, final Modifier modifier, final EnterTransitionImpl enterTransitionImpl, final ExitTransitionImpl exitTransitionImpl, final Function2 function2, final ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, final int i) {
        int i2;
        Object obj;
        EnterTransitionImpl enterTransitionImpl2;
        boolean z;
        Transition.DeferredAnimation deferredAnimation;
        Transition.DeferredAnimation deferredAnimation2;
        EnterTransitionImpl enterTransitionImpl3;
        Transition.DeferredAnimation deferredAnimation3;
        ChangeSize changeSize;
        boolean z2;
        EnterTransitionImpl enterTransitionImpl4;
        Transition.DeferredAnimation deferredAnimation4;
        RecomposeScopeImpl endRestartGroup;
        composerImpl.startRestartGroup(-891967166);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(transition) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changed(enterTransitionImpl) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImpl.changed(exitTransitionImpl) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImpl.changedInstance(function2) ? 131072 : 65536;
        }
        int i3 = i2 | 1572864;
        if ((12582912 & i) == 0) {
            i3 |= composerImpl.changedInstance(composableLambdaImpl) ? 8388608 : 4194304;
        }
        int i4 = i3;
        if ((i4 & 4793491) == 4793490 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = transition.targetState$delegate;
            if (((Boolean) function1.invoke(parcelableSnapshotMutableState.getValue())).booleanValue() || ((Boolean) function1.invoke(transition.getCurrentState())).booleanValue() || transition.isSeeking() || transition.getHasInitialValueAnimations()) {
                composerImpl.startReplaceGroup(1787977937);
                int i5 = i4 & 14;
                int i6 = i5 | 48;
                int i7 = i6 & 14;
                boolean z3 = ((i7 ^ 6) > 4 && composerImpl.changed(transition)) || (i6 & 6) == 4;
                Object rememberedValue = composerImpl.rememberedValue();
                Object obj2 = Composer$Companion.Empty;
                if (z3 || rememberedValue == obj2) {
                    rememberedValue = transition.getCurrentState();
                    composerImpl.updateRememberedValue(rememberedValue);
                }
                if (transition.isSeeking()) {
                    rememberedValue = transition.getCurrentState();
                }
                composerImpl.startReplaceGroup(-466616829);
                EnterExitState targetEnterExit = targetEnterExit(transition, function1, rememberedValue, composerImpl);
                composerImpl.end(false);
                Object value = parcelableSnapshotMutableState.getValue();
                composerImpl.startReplaceGroup(-466616829);
                EnterExitState targetEnterExit2 = targetEnterExit(transition, function1, value, composerImpl);
                composerImpl.end(false);
                int i8 = i7 | 3072;
                int i9 = TransitionKt.$r8$clinit;
                int i10 = (i8 & 14) ^ 6;
                boolean z4 = (i10 > 4 && composerImpl.changed(transition)) || (i8 & 6) == 4;
                Object rememberedValue2 = composerImpl.rememberedValue();
                if (z4 || rememberedValue2 == obj2) {
                    rememberedValue2 = new Transition(new MutableTransitionState(targetEnterExit), transition, Scale$$ExternalSyntheticOutline0.m(new StringBuilder(), transition.label, " > EnterExitTransition"));
                    composerImpl.updateRememberedValue(rememberedValue2);
                }
                Transition transition2 = (Transition) rememberedValue2;
                boolean changed = ((i10 > 4 && composerImpl.changed(transition)) || (i8 & 6) == 4) | composerImpl.changed(transition2);
                Object rememberedValue3 = composerImpl.rememberedValue();
                if (changed || rememberedValue3 == obj2) {
                    rememberedValue3 = new ScaffoldKt$Scaffold$1$1(transition, 5, transition2);
                    composerImpl.updateRememberedValue(rememberedValue3);
                }
                AnchoredGroupPath.DisposableEffect(transition2, (Function1) rememberedValue3, composerImpl);
                if (transition.isSeeking()) {
                    transition2.seek(targetEnterExit, targetEnterExit2);
                } else {
                    transition2.updateTarget$animation_core_release(targetEnterExit2);
                    transition2.isSeeking$delegate.setValue(Boolean.FALSE);
                }
                MutableState rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(function2, composerImpl);
                Object currentState = transition2.getCurrentState();
                ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = transition2.targetState$delegate;
                Object invoke = function2.invoke(currentState, parcelableSnapshotMutableState2.getValue());
                boolean changed2 = composerImpl.changed(transition2) | composerImpl.changed(rememberUpdatedState);
                Object rememberedValue4 = composerImpl.rememberedValue();
                if (changed2 || rememberedValue4 == obj2) {
                    rememberedValue4 = new AnimatedVisibilityKt$AnimatedEnterExitImpl$shouldDisposeAfterExit$2$1(transition2, rememberUpdatedState, null);
                    composerImpl.updateRememberedValue(rememberedValue4);
                }
                Function2 function22 = (Function2) rememberedValue4;
                Object rememberedValue5 = composerImpl.rememberedValue();
                NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
                if (rememberedValue5 == obj2) {
                    rememberedValue5 = AnchoredGroupPath.mutableStateOf(invoke, neverEqualPolicy);
                    composerImpl.updateRememberedValue(rememberedValue5);
                }
                MutableState mutableState = (MutableState) rememberedValue5;
                Unit unit = Unit.INSTANCE;
                boolean changedInstance = composerImpl.changedInstance(function22);
                Object rememberedValue6 = composerImpl.rememberedValue();
                if (changedInstance || rememberedValue6 == obj2) {
                    rememberedValue6 = new SnapshotStateKt__ProduceStateKt$produceState$1$1(function22, mutableState, null);
                    composerImpl.updateRememberedValue(rememberedValue6);
                }
                AnchoredGroupPath.LaunchedEffect(composerImpl, unit, (Function2) rememberedValue6);
                Object currentState2 = transition2.getCurrentState();
                EnterExitState enterExitState = EnterExitState.PostExit;
                if (currentState2 == enterExitState && parcelableSnapshotMutableState2.getValue() == enterExitState && ((Boolean) mutableState.getValue()).booleanValue()) {
                    composerImpl.startReplaceGroup(1790256282);
                    composerImpl.end(false);
                    z = false;
                } else {
                    composerImpl.startReplaceGroup(1788869559);
                    boolean z5 = i5 == 4;
                    Object rememberedValue7 = composerImpl.rememberedValue();
                    if (z5 || rememberedValue7 == obj2) {
                        rememberedValue7 = new AnimatedVisibilityScopeImpl();
                        composerImpl.updateRememberedValue(rememberedValue7);
                    }
                    AnimatedVisibilityScopeImpl animatedVisibilityScopeImpl = (AnimatedVisibilityScopeImpl) rememberedValue7;
                    TwoWayConverterImpl twoWayConverterImpl = EnterExitTransitionKt.TransformOriginVectorConverter;
                    EnterExitTransitionKt$createModifier$1 enterExitTransitionKt$createModifier$1 = EnterExitTransitionKt$createModifier$1.INSTANCE;
                    boolean changed3 = composerImpl.changed(transition2);
                    Object rememberedValue8 = composerImpl.rememberedValue();
                    if (changed3 || rememberedValue8 == obj2) {
                        rememberedValue8 = AnchoredGroupPath.mutableStateOf(enterTransitionImpl, neverEqualPolicy);
                        composerImpl.updateRememberedValue(rememberedValue8);
                    }
                    MutableState mutableState2 = (MutableState) rememberedValue8;
                    Object currentState3 = transition2.getCurrentState();
                    Object value2 = parcelableSnapshotMutableState2.getValue();
                    EnterExitState enterExitState2 = EnterExitState.Visible;
                    if (currentState3 == value2 && transition2.getCurrentState() == enterExitState2) {
                        if (transition2.isSeeking()) {
                            mutableState2.setValue(enterTransitionImpl);
                        } else {
                            mutableState2.setValue(EnterTransitionImpl.None);
                        }
                    } else if (parcelableSnapshotMutableState2.getValue() == enterExitState2) {
                        mutableState2.setValue(((EnterTransitionImpl) mutableState2.getValue()).plus(enterTransitionImpl));
                    }
                    EnterTransitionImpl enterTransitionImpl5 = (EnterTransitionImpl) mutableState2.getValue();
                    boolean changed4 = composerImpl.changed(transition2);
                    Object rememberedValue9 = composerImpl.rememberedValue();
                    if (changed4 || rememberedValue9 == obj2) {
                        rememberedValue9 = AnchoredGroupPath.mutableStateOf(exitTransitionImpl, neverEqualPolicy);
                        composerImpl.updateRememberedValue(rememberedValue9);
                    }
                    MutableState mutableState3 = (MutableState) rememberedValue9;
                    if (transition2.getCurrentState() == parcelableSnapshotMutableState2.getValue() && transition2.getCurrentState() == enterExitState2) {
                        if (transition2.isSeeking()) {
                            mutableState3.setValue(exitTransitionImpl);
                        } else {
                            mutableState3.setValue(ExitTransitionImpl.None);
                        }
                    } else if (parcelableSnapshotMutableState2.getValue() != enterExitState2) {
                        mutableState3.setValue(((ExitTransitionImpl) mutableState3.getValue()).plus(exitTransitionImpl));
                    }
                    ExitTransitionImpl exitTransitionImpl2 = (ExitTransitionImpl) mutableState3.getValue();
                    TransitionData transitionData = enterTransitionImpl5.data;
                    boolean z6 = (transitionData.slide == null && exitTransitionImpl2.data.slide == null) ? false : true;
                    boolean z7 = (transitionData.changeSize == null && exitTransitionImpl2.data.changeSize == null) ? false : true;
                    if (z6) {
                        composerImpl.startReplaceGroup(-821375963);
                        TwoWayConverterImpl twoWayConverterImpl2 = VectorConvertersKt.IntOffsetToVector;
                        Object rememberedValue10 = composerImpl.rememberedValue();
                        if (rememberedValue10 == obj2) {
                            rememberedValue10 = "Built-in slide";
                            composerImpl.updateRememberedValue("Built-in slide");
                        }
                        obj = obj2;
                        enterTransitionImpl2 = enterTransitionImpl5;
                        z = false;
                        Transition.DeferredAnimation createDeferredAnimation = TransitionKt.createDeferredAnimation(transition2, twoWayConverterImpl2, (String) rememberedValue10, composerImpl, 384, 0);
                        composerImpl.end(false);
                        deferredAnimation = createDeferredAnimation;
                    } else {
                        obj = obj2;
                        enterTransitionImpl2 = enterTransitionImpl5;
                        z = false;
                        composerImpl.startReplaceGroup(-821278096);
                        composerImpl.end(false);
                        deferredAnimation = null;
                    }
                    if (z7) {
                        composerImpl.startReplaceGroup(-821202177);
                        TwoWayConverterImpl twoWayConverterImpl3 = VectorConvertersKt.IntSizeToVector;
                        Object rememberedValue11 = composerImpl.rememberedValue();
                        if (rememberedValue11 == obj) {
                            rememberedValue11 = "Built-in shrink/expand";
                            composerImpl.updateRememberedValue("Built-in shrink/expand");
                        }
                        Transition.DeferredAnimation createDeferredAnimation2 = TransitionKt.createDeferredAnimation(transition2, twoWayConverterImpl3, (String) rememberedValue11, composerImpl, 384, 0);
                        composerImpl.end(z);
                        deferredAnimation2 = createDeferredAnimation2;
                    } else {
                        composerImpl.startReplaceGroup(-821099041);
                        composerImpl.end(z);
                        deferredAnimation2 = null;
                    }
                    if (z7) {
                        composerImpl.startReplaceGroup(-821034002);
                        TwoWayConverterImpl twoWayConverterImpl4 = VectorConvertersKt.IntOffsetToVector;
                        Object rememberedValue12 = composerImpl.rememberedValue();
                        if (rememberedValue12 == obj) {
                            rememberedValue12 = "Built-in InterruptionHandlingOffset";
                            composerImpl.updateRememberedValue("Built-in InterruptionHandlingOffset");
                        }
                        Transition.DeferredAnimation createDeferredAnimation3 = TransitionKt.createDeferredAnimation(transition2, twoWayConverterImpl4, (String) rememberedValue12, composerImpl, 384, 0);
                        composerImpl.end(z);
                        deferredAnimation3 = createDeferredAnimation3;
                        enterTransitionImpl3 = enterTransitionImpl2;
                    } else {
                        composerImpl.startReplaceGroup(-820883777);
                        composerImpl.end(z);
                        enterTransitionImpl3 = enterTransitionImpl2;
                        deferredAnimation3 = null;
                    }
                    TransitionData transitionData2 = enterTransitionImpl3.data;
                    ChangeSize changeSize2 = transitionData2.changeSize;
                    boolean z8 = ((changeSize2 == null || changeSize2.clip) && ((changeSize = exitTransitionImpl2.data.changeSize) == null || changeSize.clip) && z7) ? z : true;
                    boolean z9 = (transitionData2.fade == null && exitTransitionImpl2.data.fade == null) ? z : true;
                    TransitionData transitionData3 = exitTransitionImpl2.data;
                    if (z9) {
                        composerImpl.startReplaceGroup(-675389204);
                        TwoWayConverterImpl twoWayConverterImpl5 = VectorConvertersKt.FloatToVector;
                        Object rememberedValue13 = composerImpl.rememberedValue();
                        if (rememberedValue13 == obj) {
                            rememberedValue13 = "Built-in alpha";
                            composerImpl.updateRememberedValue("Built-in alpha");
                        }
                        z2 = z8;
                        enterTransitionImpl4 = enterTransitionImpl3;
                        deferredAnimation4 = TransitionKt.createDeferredAnimation(transition2, twoWayConverterImpl5, (String) rememberedValue13, composerImpl, 384, 0);
                        composerImpl.end(z);
                    } else {
                        z2 = z8;
                        enterTransitionImpl4 = enterTransitionImpl3;
                        composerImpl.startReplaceGroup(-675252433);
                        composerImpl.end(z);
                        deferredAnimation4 = null;
                    }
                    composerImpl.startReplaceGroup(-675057009);
                    composerImpl.end(z);
                    composerImpl.startReplaceGroup(-674835793);
                    composerImpl.end(z);
                    EnterTransitionImpl enterTransitionImpl6 = enterTransitionImpl4;
                    Transition.DeferredAnimation deferredAnimation5 = null;
                    boolean changedInstance2 = composerImpl.changedInstance(deferredAnimation4) | composerImpl.changed(enterTransitionImpl6) | composerImpl.changed(exitTransitionImpl2) | composerImpl.changedInstance(null) | composerImpl.changed(transition2) | composerImpl.changedInstance(null);
                    Object rememberedValue14 = composerImpl.rememberedValue();
                    if (changedInstance2 || rememberedValue14 == obj) {
                        rememberedValue14 = new EnterExitTransitionKt$$ExternalSyntheticLambda0(deferredAnimation4, deferredAnimation5, transition2, enterTransitionImpl6, exitTransitionImpl2, deferredAnimation5);
                        composerImpl.updateRememberedValue(rememberedValue14);
                    }
                    EnterExitTransitionKt$$ExternalSyntheticLambda0 enterExitTransitionKt$$ExternalSyntheticLambda0 = (EnterExitTransitionKt$$ExternalSyntheticLambda0) rememberedValue14;
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    boolean z10 = z2;
                    boolean changed5 = composerImpl.changed(z10) | composerImpl.changed(enterExitTransitionKt$createModifier$1);
                    Object rememberedValue15 = composerImpl.rememberedValue();
                    if (changed5 || rememberedValue15 == obj) {
                        rememberedValue15 = new SliderKt$sliderSemantics$1(1, enterExitTransitionKt$createModifier$1, z10);
                        composerImpl.updateRememberedValue(rememberedValue15);
                    }
                    Modifier then = ColorKt.graphicsLayer(companion, (Function1) rememberedValue15).then(new EnterExitTransitionElement(transition2, deferredAnimation2, deferredAnimation3, deferredAnimation, enterTransitionImpl6, exitTransitionImpl2, enterExitTransitionKt$createModifier$1, enterExitTransitionKt$$ExternalSyntheticLambda0));
                    composerImpl.startReplaceGroup(1581766416);
                    composerImpl.end(z);
                    Modifier then2 = modifier.then(then.then(companion));
                    Object rememberedValue16 = composerImpl.rememberedValue();
                    if (rememberedValue16 == obj) {
                        rememberedValue16 = new AnimatedEnterExitMeasurePolicy(animatedVisibilityScopeImpl);
                        composerImpl.updateRememberedValue(rememberedValue16);
                    }
                    AnimatedEnterExitMeasurePolicy animatedEnterExitMeasurePolicy = (AnimatedEnterExitMeasurePolicy) rememberedValue16;
                    int i11 = composerImpl.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, then2);
                    ComposeUiNode.Companion.getClass();
                    Function0 function0 = ComposeUiNode.Companion.Constructor;
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(function0);
                    } else {
                        composerImpl.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, animatedEnterExitMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i11))) {
                        Scale$$ExternalSyntheticOutline0.m(i11, composerImpl, i11, composeUiNode$Companion$SetModifier$1);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
                    composableLambdaImpl.invoke(animatedVisibilityScopeImpl, composerImpl, Integer.valueOf((i4 >> 18) & 112));
                    composerImpl.end(true);
                    composerImpl.end(z);
                }
                composerImpl.end(z);
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup == null) {
                    endRestartGroup.block = new Function2() { // from class: androidx.compose.animation.AnimatedVisibilityKt$AnimatedEnterExitImpl$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj3, Object obj4) {
                            ((Number) obj4).intValue();
                            int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                            ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImpl;
                            Transition transition3 = Transition.this;
                            ExitTransitionImpl exitTransitionImpl3 = exitTransitionImpl;
                            Function2 function23 = function2;
                            Scale.AnimatedEnterExitImpl(transition3, function1, modifier, enterTransitionImpl, exitTransitionImpl3, function23, composableLambdaImpl2, (ComposerImpl) obj3, updateChangedFlags);
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            composerImpl.startReplaceGroup(1790262234);
            composerImpl.end(false);
        }
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AnimatedVisibility(boolean z, Modifier modifier, EnterTransitionImpl enterTransitionImpl, ExitTransitionImpl exitTransitionImpl, String str, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i, int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        String str2;
        RecomposeScopeImpl endRestartGroup;
        composerImpl.startRestartGroup(2088733774);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= composerImpl.changed(modifier2) ? 32 : 16;
            if ((i & 384) == 0) {
                i3 |= composerImpl.changed(enterTransitionImpl) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i3 |= composerImpl.changed(exitTransitionImpl) ? 2048 : 1024;
            }
            i4 = i3 | 24576;
            if ((196608 & i) == 0) {
                i4 |= composerImpl.changedInstance(composableLambdaImpl) ? 131072 : 65536;
            }
            if ((74899 & i4) == 74898 || !composerImpl.getSkipping()) {
                Modifier modifier3 = i5 == 0 ? Modifier.Companion.$$INSTANCE : modifier2;
                int i6 = i4 << 3;
                AnimatedVisibilityImpl(TransitionKt.updateTransition(Boolean.valueOf(z), "AnimatedVisibility", composerImpl, (i4 & 14) | ((i4 >> 9) & 112), 0), CrossfadeKt$Crossfade$3.INSTANCE$2, modifier3, enterTransitionImpl, exitTransitionImpl, composableLambdaImpl, composerImpl, (i6 & 57344) | (i6 & 896) | 48 | (i6 & 7168) | (i4 & 458752));
                modifier2 = modifier3;
                str2 = "AnimatedVisibility";
            } else {
                composerImpl.skipToGroupEnd();
                str2 = str;
            }
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.block = new AnimatedVisibilityKt$AnimatedVisibility$2(z, modifier2, enterTransitionImpl, exitTransitionImpl, str2, composableLambdaImpl, i, i2);
                return;
            }
            return;
        }
        modifier2 = modifier;
        if ((i & 384) == 0) {
        }
        if ((i & 3072) == 0) {
        }
        i4 = i3 | 24576;
        if ((196608 & i) == 0) {
        }
        if ((74899 & i4) == 74898) {
        }
        if (i5 == 0) {
        }
        int i62 = i4 << 3;
        AnimatedVisibilityImpl(TransitionKt.updateTransition(Boolean.valueOf(z), "AnimatedVisibility", composerImpl, (i4 & 14) | ((i4 >> 9) & 112), 0), CrossfadeKt$Crossfade$3.INSTANCE$2, modifier3, enterTransitionImpl, exitTransitionImpl, composableLambdaImpl, composerImpl, (i62 & 57344) | (i62 & 896) | 48 | (i62 & 7168) | (i4 & 458752));
        modifier2 = modifier3;
        str2 = "AnimatedVisibility";
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void AnimatedVisibilityImpl(Transition transition, Function1 function1, Modifier modifier, EnterTransitionImpl enterTransitionImpl, ExitTransitionImpl exitTransitionImpl, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(429978603);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(transition) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changed(enterTransitionImpl) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImpl.changed(exitTransitionImpl) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i2 |= composerImpl.changedInstance(composableLambdaImpl) ? 131072 : 65536;
        }
        if ((74899 & i2) == 74898 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            int i3 = i2 & 112;
            int i4 = i2 & 14;
            boolean z = (i3 == 32) | (i4 == 4);
            Object rememberedValue = composerImpl.rememberedValue();
            if (z || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new IndicationKt$indication$2(function1, transition);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            AnimatedEnterExitImpl(transition, function1, LayoutIdKt.layout(modifier, (Function3) rememberedValue), enterTransitionImpl, exitTransitionImpl, AnimatedContentKt$SizeTransform$1.INSTANCE$1, composableLambdaImpl, composerImpl, i4 | 196608 | i3 | (i2 & 7168) | (57344 & i2) | ((i2 << 6) & 29360128));
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new ScaffoldKt$Scaffold$2(transition, function1, modifier, enterTransitionImpl, exitTransitionImpl, composableLambdaImpl, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Crossfade(final Object obj, Modifier modifier, final FiniteAnimationSpec finiteAnimationSpec, String str, final ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        String str2;
        final Modifier modifier3;
        final String str3;
        RecomposeScopeImpl endRestartGroup;
        composerImpl.startRestartGroup(-310686752);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? composerImpl.changed(obj) : composerImpl.changedInstance(obj) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= composerImpl.changed(modifier) ? 32 : 16;
            if ((i & 384) == 0) {
                i3 |= composerImpl.changedInstance(finiteAnimationSpec) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                str2 = str;
                i3 |= composerImpl.changed(str2) ? 2048 : 1024;
                if ((i & 24576) == 0) {
                    i3 |= composerImpl.changedInstance(composableLambdaImpl) ? 16384 : 8192;
                }
                if ((i3 & 9363) == 9362 || !composerImpl.getSkipping()) {
                    Modifier modifier4 = i5 != 0 ? Modifier.Companion.$$INSTANCE : modifier2;
                    String str4 = i4 != 0 ? "Crossfade" : str2;
                    Crossfade(TransitionKt.updateTransition(obj, str4, composerImpl, (i3 & 14) | ((i3 >> 6) & 112), 0), modifier4, finiteAnimationSpec, null, composableLambdaImpl, composerImpl, i3 & 58352);
                    modifier3 = modifier4;
                    str3 = str4;
                } else {
                    composerImpl.skipToGroupEnd();
                    modifier3 = modifier2;
                    str3 = str2;
                }
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.block = new Function2() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            ((Number) obj3).intValue();
                            int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                            ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImpl;
                            FiniteAnimationSpec finiteAnimationSpec2 = finiteAnimationSpec;
                            Scale.Crossfade(obj, modifier3, finiteAnimationSpec2, str3, composableLambdaImpl2, (ComposerImpl) obj2, updateChangedFlags, i2);
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            str2 = str;
            if ((i & 24576) == 0) {
            }
            if ((i3 & 9363) == 9362) {
            }
            if (i5 != 0) {
            }
            if (i4 != 0) {
            }
            Crossfade(TransitionKt.updateTransition(obj, str4, composerImpl, (i3 & 14) | ((i3 >> 6) & 112), 0), modifier4, finiteAnimationSpec, null, composableLambdaImpl, composerImpl, i3 & 58352);
            modifier3 = modifier4;
            str3 = str4;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        if ((i & 384) == 0) {
        }
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        str2 = str;
        if ((i & 24576) == 0) {
        }
        if ((i3 & 9363) == 9362) {
        }
        if (i5 != 0) {
        }
        if (i4 != 0) {
        }
        Crossfade(TransitionKt.updateTransition(obj, str4, composerImpl, (i3 & 14) | ((i3 >> 6) & 112), 0), modifier4, finiteAnimationSpec, null, composableLambdaImpl, composerImpl, i3 & 58352);
        modifier3 = modifier4;
        str3 = str4;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    public static final EnterExitState targetEnterExit(Transition transition, Function1 function1, Object obj, ComposerImpl composerImpl) {
        composerImpl.startMovableGroup(-902048200, transition);
        boolean isSeeking = transition.isSeeking();
        EnterExitState enterExitState = EnterExitState.PreEnter;
        EnterExitState enterExitState2 = EnterExitState.PostExit;
        EnterExitState enterExitState3 = EnterExitState.Visible;
        if (isSeeking) {
            composerImpl.startReplaceGroup(2101296683);
            composerImpl.end(false);
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                enterExitState = enterExitState3;
            } else if (((Boolean) function1.invoke(transition.getCurrentState())).booleanValue()) {
                enterExitState = enterExitState2;
            }
        } else {
            composerImpl.startReplaceGroup(2101530516);
            Object rememberedValue = composerImpl.rememberedValue();
            if (rememberedValue == Composer$Companion.Empty) {
                rememberedValue = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, NeverEqualPolicy.INSTANCE$3);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            MutableState mutableState = (MutableState) rememberedValue;
            if (((Boolean) function1.invoke(transition.getCurrentState())).booleanValue()) {
                mutableState.setValue(Boolean.TRUE);
            }
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                enterExitState = enterExitState3;
            } else if (((Boolean) mutableState.getValue()).booleanValue()) {
                enterExitState = enterExitState2;
            }
            composerImpl.end(false);
        }
        composerImpl.end(false);
        return enterExitState;
    }

    public static final void AnimatedVisibility(boolean z, Modifier modifier, EnterTransitionImpl enterTransitionImpl, ExitTransitionImpl exitTransitionImpl, String str, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i) {
        int i2;
        BiasAlignment biasAlignment;
        BiasAlignment biasAlignment2;
        Modifier modifier2;
        EnterTransitionImpl enterTransitionImpl2;
        ExitTransitionImpl exitTransitionImpl2;
        String str2;
        int i3 = 1;
        composerImpl.startRestartGroup(1766503102);
        if ((i & 48) == 0) {
            i2 = i | (composerImpl.changed(z) ? 32 : 16);
        } else {
            i2 = i;
        }
        int i4 = i2 | 224640;
        if ((i & 1572864) == 0) {
            i4 |= composerImpl.changedInstance(composableLambdaImpl) ? 1048576 : 524288;
        }
        if ((599185 & i4) == 599184 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            modifier2 = modifier;
            enterTransitionImpl2 = enterTransitionImpl;
            exitTransitionImpl2 = exitTransitionImpl;
            str2 = str;
        } else {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            BiasAlignment.Vertical vertical = Alignment.Companion.Bottom;
            EnterTransitionImpl fadeIn$default = EnterExitTransitionKt.fadeIn$default(null, 3);
            Object obj = VisibilityThresholdsKt.visibilityThresholdMap;
            SpringSpec spring$default = AnimatableKt.spring$default(0.0f, 400.0f, new IntSize(IntSizeKt.IntSize(1, 1)), 1);
            CrossfadeKt$Crossfade$3 crossfadeKt$Crossfade$3 = CrossfadeKt$Crossfade$3.INSTANCE$8;
            BiasAlignment.Vertical vertical2 = Alignment.Companion.Top;
            boolean areEqual = Intrinsics.areEqual(vertical, vertical2);
            BiasAlignment biasAlignment3 = Alignment.Companion.Center;
            BiasAlignment biasAlignment4 = Alignment.Companion.BottomCenter;
            BiasAlignment biasAlignment5 = Alignment.Companion.TopCenter;
            if (areEqual) {
                biasAlignment = biasAlignment5;
            } else {
                biasAlignment = Intrinsics.areEqual(vertical, vertical) ? biasAlignment4 : biasAlignment3;
            }
            EnterTransitionImpl plus = fadeIn$default.plus(new EnterTransitionImpl(new TransitionData(null, null, new ChangeSize(biasAlignment, new CacheDrawScope$onDrawBehind$1(i3, crossfadeKt$Crossfade$3), spring$default, true), null, false, null, 59)));
            ExitTransitionImpl fadeOut$default = EnterExitTransitionKt.fadeOut$default(null, 3);
            SpringSpec spring$default2 = AnimatableKt.spring$default(0.0f, 400.0f, new IntSize(IntSizeKt.IntSize(1, 1)), 1);
            CrossfadeKt$Crossfade$3 crossfadeKt$Crossfade$32 = CrossfadeKt$Crossfade$3.INSTANCE$9;
            if (Intrinsics.areEqual(vertical, vertical2)) {
                biasAlignment2 = biasAlignment5;
            } else {
                biasAlignment2 = Intrinsics.areEqual(vertical, vertical) ? biasAlignment4 : biasAlignment3;
            }
            ExitTransitionImpl plus2 = fadeOut$default.plus(new ExitTransitionImpl(new TransitionData(null, null, new ChangeSize(biasAlignment2, new CacheDrawScope$onDrawBehind$1(2, crossfadeKt$Crossfade$32), spring$default2, true), null, false, null, 59)));
            int i5 = i4 >> 3;
            AnimatedVisibilityImpl(TransitionKt.updateTransition(Boolean.valueOf(z), "AnimatedVisibility", composerImpl, (i5 & 14) | ((i4 >> 12) & 112), 0), CrossfadeKt$Crossfade$3.INSTANCE$3, companion, plus, plus2, composableLambdaImpl, composerImpl, (i4 & 57344) | (i4 & 896) | 48 | (i4 & 7168) | (i5 & 458752));
            modifier2 = companion;
            enterTransitionImpl2 = plus;
            exitTransitionImpl2 = plus2;
            str2 = "AnimatedVisibility";
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new SliderKt$SliderImpl$3(z, modifier2, enterTransitionImpl2, exitTransitionImpl2, str2, composableLambdaImpl, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v7 */
    public static final void AnimatedContent(final Transition transition, Modifier modifier, final Function1 function1, Alignment alignment, Function1 function12, final ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i) {
        MutableScatterMap mutableScatterMap;
        SnapshotStateList snapshotStateList;
        AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl;
        Object obj;
        ?? r14;
        int i2;
        composerImpl.startRestartGroup(-114689412);
        int i3 = (i & 6) == 0 ? (composerImpl.changed(transition) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= composerImpl.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerImpl.changedInstance(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerImpl.changed(alignment) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerImpl.changedInstance(function12) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= composerImpl.changedInstance(composableLambdaImpl) ? 131072 : 65536;
        }
        if ((74899 & i3) == 74898 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj2 = Composer$Companion.Empty;
            if (z || rememberedValue == obj2) {
                rememberedValue = new AnimatedContentTransitionScopeImpl(transition, alignment);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            final AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl2 = (AnimatedContentTransitionScopeImpl) rememberedValue;
            boolean z2 = i4 == 4;
            Object rememberedValue2 = composerImpl.rememberedValue();
            Object obj3 = rememberedValue2;
            if (z2 || rememberedValue2 == obj2) {
                Object[] objArr = {transition.getCurrentState()};
                SnapshotStateList snapshotStateList2 = new SnapshotStateList();
                snapshotStateList2.addAll(ArraysKt.toList(objArr));
                composerImpl.updateRememberedValue(snapshotStateList2);
                obj3 = snapshotStateList2;
            }
            SnapshotStateList snapshotStateList3 = (SnapshotStateList) obj3;
            boolean z3 = i4 == 4;
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (z3 || rememberedValue3 == obj2) {
                long[] jArr = ScatterMapKt.EmptyGroup;
                rememberedValue3 = new MutableScatterMap();
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            MutableScatterMap mutableScatterMap2 = (MutableScatterMap) rememberedValue3;
            if (!snapshotStateList3.contains(transition.getCurrentState())) {
                snapshotStateList3.clear();
                snapshotStateList3.add(transition.getCurrentState());
            }
            Object currentState = transition.getCurrentState();
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = transition.targetState$delegate;
            if (Intrinsics.areEqual(currentState, parcelableSnapshotMutableState.getValue())) {
                if (snapshotStateList3.size() != 1 || !Intrinsics.areEqual(snapshotStateList3.get(0), transition.getCurrentState())) {
                    snapshotStateList3.clear();
                    snapshotStateList3.add(transition.getCurrentState());
                }
                if (mutableScatterMap2._size != 1 || mutableScatterMap2.containsKey(transition.getCurrentState())) {
                    mutableScatterMap2.clear();
                }
                animatedContentTransitionScopeImpl2.contentAlignment = alignment;
            }
            if (!Intrinsics.areEqual(transition.getCurrentState(), parcelableSnapshotMutableState.getValue()) && !snapshotStateList3.contains(parcelableSnapshotMutableState.getValue())) {
                ListIterator listIterator = snapshotStateList3.listIterator();
                int i5 = 0;
                while (true) {
                    ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
                    if (!itr.hasNext()) {
                        i2 = -1;
                        i5 = -1;
                        break;
                    }
                    Object invoke = function12.invoke(itr.next());
                    ListIterator listIterator2 = listIterator;
                    if (Intrinsics.areEqual(invoke, function12.invoke(parcelableSnapshotMutableState.getValue()))) {
                        i2 = -1;
                        break;
                    } else {
                        i5++;
                        listIterator = listIterator2;
                    }
                }
                if (i5 == i2) {
                    snapshotStateList3.add(parcelableSnapshotMutableState.getValue());
                } else {
                    snapshotStateList3.set(i5, parcelableSnapshotMutableState.getValue());
                }
            }
            if (mutableScatterMap2.containsKey(parcelableSnapshotMutableState.getValue()) && mutableScatterMap2.containsKey(transition.getCurrentState())) {
                composerImpl.startReplaceGroup(915535767);
                composerImpl.end(false);
                mutableScatterMap = mutableScatterMap2;
                snapshotStateList = snapshotStateList3;
                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl2;
                obj = obj2;
                r14 = 0;
            } else {
                boolean z4 = false;
                composerImpl.startReplaceGroup(912931457);
                mutableScatterMap2.clear();
                int i6 = 0;
                for (int size = snapshotStateList3.size(); i6 < size; size = size) {
                    final Object obj4 = snapshotStateList3.get(i6);
                    MutableScatterMap mutableScatterMap3 = mutableScatterMap2;
                    final SnapshotStateList snapshotStateList4 = snapshotStateList3;
                    mutableScatterMap3.set(obj4, ThreadMap_jvmKt.rememberComposableLambda(885640742, new Function2() { // from class: androidx.compose.animation.AnimatedContentKt$AnimatedContent$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj5, Object obj6) {
                            ComposerImpl composerImpl2 = (ComposerImpl) obj5;
                            if ((((Number) obj6).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                                composerImpl2.skipToGroupEnd();
                            } else {
                                Object rememberedValue4 = composerImpl2.rememberedValue();
                                Object obj7 = Composer$Companion.Empty;
                                Function1 function13 = function1;
                                AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl3 = animatedContentTransitionScopeImpl2;
                                if (rememberedValue4 == obj7) {
                                    rememberedValue4 = (ContentTransform) function13.invoke(animatedContentTransitionScopeImpl3);
                                    composerImpl2.updateRememberedValue(rememberedValue4);
                                }
                                ContentTransform contentTransform = (ContentTransform) rememberedValue4;
                                Transition transition2 = Transition.this;
                                Object targetState = transition2.getSegment().getTargetState();
                                Object obj8 = obj4;
                                boolean changed = composerImpl2.changed(Intrinsics.areEqual(targetState, obj8));
                                Object rememberedValue5 = composerImpl2.rememberedValue();
                                if (changed || rememberedValue5 == obj7) {
                                    rememberedValue5 = Intrinsics.areEqual(transition2.getSegment().getTargetState(), obj8) ? ExitTransitionImpl.None : ((ContentTransform) function13.invoke(animatedContentTransitionScopeImpl3)).initialContentExit;
                                    composerImpl2.updateRememberedValue(rememberedValue5);
                                }
                                ExitTransitionImpl exitTransitionImpl = (ExitTransitionImpl) rememberedValue5;
                                Object rememberedValue6 = composerImpl2.rememberedValue();
                                ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = transition2.targetState$delegate;
                                if (rememberedValue6 == obj7) {
                                    rememberedValue6 = new AnimatedContentTransitionScopeImpl.ChildData(Intrinsics.areEqual(obj8, parcelableSnapshotMutableState2.getValue()));
                                    composerImpl2.updateRememberedValue(rememberedValue6);
                                }
                                AnimatedContentTransitionScopeImpl.ChildData childData = (AnimatedContentTransitionScopeImpl.ChildData) rememberedValue6;
                                EnterTransitionImpl enterTransitionImpl = contentTransform.targetContentEnter;
                                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                boolean changedInstance = composerImpl2.changedInstance(contentTransform);
                                Object rememberedValue7 = composerImpl2.rememberedValue();
                                if (changedInstance || rememberedValue7 == obj7) {
                                    rememberedValue7 = new TextFieldSizeKt$textFieldMinSize$1(1, contentTransform);
                                    composerImpl2.updateRememberedValue(rememberedValue7);
                                }
                                Modifier layout = LayoutIdKt.layout(companion, (Function3) rememberedValue7);
                                childData.isTarget$delegate.setValue(Boolean.valueOf(Intrinsics.areEqual(obj8, parcelableSnapshotMutableState2.getValue())));
                                Modifier then = layout.then(childData);
                                boolean changedInstance2 = composerImpl2.changedInstance(obj8);
                                Object rememberedValue8 = composerImpl2.rememberedValue();
                                if (changedInstance2 || rememberedValue8 == obj7) {
                                    rememberedValue8 = new GlobalSnapshot$1$1$1(1, obj8);
                                    composerImpl2.updateRememberedValue(rememberedValue8);
                                }
                                Function1 function14 = (Function1) rememberedValue8;
                                boolean changed2 = composerImpl2.changed(exitTransitionImpl);
                                Object rememberedValue9 = composerImpl2.rememberedValue();
                                if (changed2 || rememberedValue9 == obj7) {
                                    rememberedValue9 = new NodeCoordinator$drawBlock$1(1, exitTransitionImpl);
                                    composerImpl2.updateRememberedValue(rememberedValue9);
                                }
                                Scale.AnimatedEnterExitImpl(transition2, function14, then, enterTransitionImpl, exitTransitionImpl, (Function2) rememberedValue9, ThreadMap_jvmKt.rememberComposableLambda(-616195562, new TextFieldCursorKt$cursor$1(snapshotStateList4, obj8, animatedContentTransitionScopeImpl3, composableLambdaImpl, 1), composerImpl2), composerImpl2, 12582912);
                            }
                            return Unit.INSTANCE;
                        }
                    }, composerImpl));
                    i6++;
                    mutableScatterMap2 = mutableScatterMap3;
                    obj2 = obj2;
                    z4 = z4;
                    snapshotStateList3 = snapshotStateList4;
                }
                mutableScatterMap = mutableScatterMap2;
                snapshotStateList = snapshotStateList3;
                animatedContentTransitionScopeImpl = animatedContentTransitionScopeImpl2;
                obj = obj2;
                boolean z5 = z4;
                composerImpl.end(z5);
                r14 = z5;
            }
            AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl3 = animatedContentTransitionScopeImpl;
            boolean changed = composerImpl.changed(transition.getSegment()) | composerImpl.changed(animatedContentTransitionScopeImpl3);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (changed || rememberedValue4 == obj) {
                rememberedValue4 = (ContentTransform) function1.invoke(animatedContentTransitionScopeImpl3);
                composerImpl.updateRememberedValue(rememberedValue4);
            }
            ContentTransform contentTransform = (ContentTransform) rememberedValue4;
            animatedContentTransitionScopeImpl3.getClass();
            boolean changed2 = composerImpl.changed(animatedContentTransitionScopeImpl3);
            Object rememberedValue5 = composerImpl.rememberedValue();
            if (changed2 || rememberedValue5 == obj) {
                rememberedValue5 = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, NeverEqualPolicy.INSTANCE$3);
                composerImpl.updateRememberedValue(rememberedValue5);
            }
            MutableState mutableState = (MutableState) rememberedValue5;
            MutableState rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(contentTransform.sizeTransform, composerImpl);
            Transition transition2 = animatedContentTransitionScopeImpl3.transition;
            if (Intrinsics.areEqual(transition2.getCurrentState(), transition2.targetState$delegate.getValue())) {
                mutableState.setValue(Boolean.FALSE);
            } else if (rememberUpdatedState.getValue() != null) {
                mutableState.setValue(Boolean.TRUE);
            }
            boolean booleanValue = ((Boolean) mutableState.getValue()).booleanValue();
            Modifier modifier2 = Modifier.Companion.$$INSTANCE;
            if (booleanValue) {
                composerImpl.startReplaceGroup(249037309);
                Transition.DeferredAnimation createDeferredAnimation = TransitionKt.createDeferredAnimation(transition2, VectorConvertersKt.IntSizeToVector, null, composerImpl, 0, 2);
                boolean changed3 = composerImpl.changed(createDeferredAnimation);
                Object rememberedValue6 = composerImpl.rememberedValue();
                if (changed3 || rememberedValue6 == obj) {
                    SizeTransformImpl sizeTransformImpl = (SizeTransformImpl) rememberUpdatedState.getValue();
                    if (sizeTransformImpl == null || sizeTransformImpl.clip) {
                        modifier2 = ClipKt.clipToBounds(modifier2);
                    }
                    rememberedValue6 = modifier2.then(animatedContentTransitionScopeImpl3.new SizeModifier(createDeferredAnimation, rememberUpdatedState));
                    composerImpl.updateRememberedValue(rememberedValue6);
                }
                modifier2 = (Modifier) rememberedValue6;
                composerImpl.end(r14);
            } else {
                composerImpl.startReplaceGroup(249353726);
                composerImpl.end(r14);
            }
            Modifier then = modifier.then(modifier2);
            Object rememberedValue7 = composerImpl.rememberedValue();
            if (rememberedValue7 == obj) {
                rememberedValue7 = new AnimatedContentMeasurePolicy(animatedContentTransitionScopeImpl3);
                composerImpl.updateRememberedValue(rememberedValue7);
            }
            AnimatedContentMeasurePolicy animatedContentMeasurePolicy = (AnimatedContentMeasurePolicy) rememberedValue7;
            int i7 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, then);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, animatedContentMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i7))) {
                Scale$$ExternalSyntheticOutline0.m(i7, composerImpl, i7, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            composerImpl.startReplaceGroup(-1491001814);
            int size2 = snapshotStateList.size();
            int i8 = r14;
            while (i8 < size2) {
                SnapshotStateList snapshotStateList5 = snapshotStateList;
                Object obj5 = snapshotStateList5.get(i8);
                composerImpl.startMovableGroup(1908315325, function12.invoke(obj5));
                Function2 function2 = (Function2) mutableScatterMap.get(obj5);
                if (function2 == null) {
                    composerImpl.startReplaceGroup(-971711888);
                } else {
                    composerImpl.startReplaceGroup(1908317105);
                    function2.invoke(composerImpl, Integer.valueOf((int) r14));
                }
                composerImpl.end(r14);
                composerImpl.end(r14);
                i8++;
                snapshotStateList = snapshotStateList5;
            }
            composerImpl.end(r14);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new ScaffoldKt$Scaffold$2(transition, modifier, function1, alignment, function12, composableLambdaImpl, i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x0188, code lost:
    
        if (((r10 & ((~r10) << 6)) & (-9187201950435737472L)) == 0) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x018a, code lost:
    
        r19 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Crossfade(Transition transition, Modifier modifier, FiniteAnimationSpec finiteAnimationSpec, Function1 function1, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i) {
        int i2;
        int i3;
        int i4;
        MutableScatterMap mutableScatterMap;
        boolean z;
        Function1 function12;
        boolean z2;
        int i5;
        int i6 = 0;
        composerImpl.startRestartGroup(679005231);
        int i7 = (i & 6) == 0 ? (composerImpl.changed(transition) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i7 |= composerImpl.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i7 |= composerImpl.changedInstance(finiteAnimationSpec) ? 256 : 128;
        }
        int i8 = i7 | 3072;
        if ((i & 24576) == 0) {
            i8 |= composerImpl.changedInstance(composableLambdaImpl) ? 16384 : 8192;
        }
        if ((i8 & 9363) == 9362 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            function12 = function1;
        } else {
            CrossfadeKt$Crossfade$3 crossfadeKt$Crossfade$3 = CrossfadeKt$Crossfade$3.INSTANCE;
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            Object obj2 = rememberedValue;
            if (rememberedValue == obj) {
                SnapshotStateList snapshotStateList = new SnapshotStateList();
                snapshotStateList.add(transition.getCurrentState());
                composerImpl.updateRememberedValue(snapshotStateList);
                obj2 = snapshotStateList;
            }
            SnapshotStateList snapshotStateList2 = (SnapshotStateList) obj2;
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (rememberedValue2 == obj) {
                long[] jArr = ScatterMapKt.EmptyGroup;
                rememberedValue2 = new MutableScatterMap();
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            MutableScatterMap mutableScatterMap2 = (MutableScatterMap) rememberedValue2;
            Object currentState = transition.getCurrentState();
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = transition.targetState$delegate;
            if (Intrinsics.areEqual(currentState, parcelableSnapshotMutableState.getValue())) {
                composerImpl.startReplaceGroup(860660313);
                if (snapshotStateList2.size() == 1 && Intrinsics.areEqual(snapshotStateList2.get(0), parcelableSnapshotMutableState.getValue())) {
                    composerImpl.startReplaceGroup(860984945);
                    composerImpl.end(false);
                } else {
                    composerImpl.startReplaceGroup(860794667);
                    boolean z3 = (i8 & 14) == 4;
                    Object rememberedValue3 = composerImpl.rememberedValue();
                    if (z3 || rememberedValue3 == obj) {
                        rememberedValue3 = new CrossfadeKt$Crossfade$4$1(transition, i6);
                        composerImpl.updateRememberedValue(rememberedValue3);
                    }
                    CollectionsKt__MutableCollectionsKt.removeAll(snapshotStateList2, (Function1) rememberedValue3);
                    mutableScatterMap2.clear();
                    composerImpl.end(false);
                }
                composerImpl.end(false);
            } else {
                composerImpl.startReplaceGroup(860990897);
                composerImpl.end(false);
            }
            Object value = parcelableSnapshotMutableState.getValue();
            if (value != null) {
                mutableScatterMap2.getClass();
                i2 = value.hashCode();
            } else {
                i2 = 0;
            }
            int i9 = i2 * (-862048943);
            int i10 = i9 ^ (i9 << 16);
            int i11 = i10 & 127;
            int i12 = mutableScatterMap2._capacity;
            int i13 = (i10 >>> 7) & i12;
            int i14 = 0;
            loop0: while (true) {
                long[] jArr2 = mutableScatterMap2.metadata;
                int i15 = i13 >> 3;
                int i16 = (i13 & 7) << 3;
                long j = (jArr2[i15] >>> i16) | ((jArr2[i15 + 1] << (64 - i16)) & ((-i16) >> 63));
                long j2 = (i11 * 72340172838076673L) ^ j;
                long j3 = (j2 - 72340172838076673L) & (~j2) & (-9187201950435737472L);
                while (true) {
                    i3 = i11;
                    if (j3 == 0) {
                        break;
                    }
                    i4 = (i13 + (Long.numberOfTrailingZeros(j3) >> 3)) & i12;
                    if (Intrinsics.areEqual(mutableScatterMap2.keys[i4], value)) {
                        break loop0;
                    }
                    j3 &= j3 - 1;
                    i11 = i3;
                }
                i14 += 8;
                i13 = (i13 + i14) & i12;
                i11 = i3;
                mutableScatterMap2 = mutableScatterMap2;
            }
            if (!(i4 >= 0)) {
                composerImpl.startReplaceGroup(861052122);
                ListIterator listIterator = snapshotStateList2.listIterator();
                int i17 = 0;
                while (true) {
                    ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
                    if (!itr.hasNext()) {
                        i5 = -1;
                        i17 = -1;
                        break;
                    } else {
                        if (Intrinsics.areEqual(itr.next(), parcelableSnapshotMutableState.getValue())) {
                            i5 = -1;
                            break;
                        }
                        i17++;
                    }
                }
                if (i17 == i5) {
                    snapshotStateList2.add(parcelableSnapshotMutableState.getValue());
                } else {
                    snapshotStateList2.set(i17, parcelableSnapshotMutableState.getValue());
                }
                mutableScatterMap2.clear();
                int size = snapshotStateList2.size();
                int i18 = 0;
                while (i18 < size) {
                    Object obj3 = snapshotStateList2.get(i18);
                    MutableScatterMap mutableScatterMap3 = mutableScatterMap2;
                    mutableScatterMap3.set(obj3, ThreadMap_jvmKt.rememberComposableLambda(-1426421288, new CrossfadeKt$Crossfade$5$1(transition, finiteAnimationSpec, obj3, composableLambdaImpl, 0), composerImpl));
                    i18++;
                    mutableScatterMap2 = mutableScatterMap3;
                }
                mutableScatterMap = mutableScatterMap2;
                z = false;
                composerImpl.end(false);
            } else {
                mutableScatterMap = mutableScatterMap2;
                z = false;
                composerImpl.startReplaceGroup(861812273);
                composerImpl.end(false);
            }
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, z);
            int i19 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, modifier);
            ComposeUiNode.Companion.getClass();
            Function0 function0 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(function0);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i19))) {
                Scale$$ExternalSyntheticOutline0.m(i19, composerImpl, i19, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            composerImpl.startReplaceGroup(-187482432);
            int size2 = snapshotStateList2.size();
            for (int i20 = 0; i20 < size2; i20++) {
                Object obj4 = snapshotStateList2.get(i20);
                composerImpl.startMovableGroup(-1081873445, obj4);
                Function2 function2 = (Function2) mutableScatterMap.get(obj4);
                if (function2 == null) {
                    composerImpl.startReplaceGroup(821713034);
                    z2 = false;
                } else {
                    z2 = false;
                    composerImpl.startReplaceGroup(-1081871785);
                    function2.invoke(composerImpl, 0);
                }
                composerImpl.end(z2);
                composerImpl.end(z2);
            }
            composerImpl.end(false);
            composerImpl.end(true);
            function12 = crossfadeKt$Crossfade$3;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new CrossfadeKt$Crossfade$7(transition, modifier, finiteAnimationSpec, function12, composableLambdaImpl, i);
        }
    }
}
