package androidx.compose.animation;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.foundation.BorderKt$drawRectBorder$1;
import androidx.compose.material3.AppBarKt$settleAppBar$2;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.PainterNode$measure$1;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LookaheadCapablePlaceable;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import coil.network.HttpException;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public final class EnterExitTransitionModifierNode extends Modifier.Node implements LayoutModifierNode {
    public Alignment currentAlignment;
    public EnterTransitionImpl enter;
    public ExitTransitionImpl exit;
    public EnterExitTransitionKt$$ExternalSyntheticLambda0 graphicsLayerBlock;
    public Function0 isEnabled;
    public long lookaheadSize = AnimationModifierKt.InvalidSize;
    public Transition.DeferredAnimation offsetAnimation;
    public Transition.DeferredAnimation sizeAnimation;
    public final EnterExitTransitionModifierNode$slideSpec$1 sizeTransitionSpec;
    public Transition.DeferredAnimation slideAnimation;
    public final EnterExitTransitionModifierNode$slideSpec$1 slideSpec;
    public Transition transition;

    /* JADX WARN: Type inference failed for: r1v3, types: [androidx.compose.animation.EnterExitTransitionModifierNode$slideSpec$1] */
    /* JADX WARN: Type inference failed for: r1v4, types: [androidx.compose.animation.EnterExitTransitionModifierNode$slideSpec$1] */
    public EnterExitTransitionModifierNode(Transition transition, Transition.DeferredAnimation deferredAnimation, Transition.DeferredAnimation deferredAnimation2, Transition.DeferredAnimation deferredAnimation3, EnterTransitionImpl enterTransitionImpl, ExitTransitionImpl exitTransitionImpl, Function0 function0, EnterExitTransitionKt$$ExternalSyntheticLambda0 enterExitTransitionKt$$ExternalSyntheticLambda0) {
        this.transition = transition;
        this.sizeAnimation = deferredAnimation;
        this.offsetAnimation = deferredAnimation2;
        this.slideAnimation = deferredAnimation3;
        this.enter = enterTransitionImpl;
        this.exit = exitTransitionImpl;
        this.isEnabled = function0;
        this.graphicsLayerBlock = enterExitTransitionKt$$ExternalSyntheticLambda0;
        MathKt.Constraints$default(0, 0, 15);
        final int i = 1;
        this.sizeTransitionSpec = new Function1(this) { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$slideSpec$1
            public final /* synthetic */ EnterExitTransitionModifierNode this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                FiniteAnimationSpec finiteAnimationSpec;
                FiniteAnimationSpec finiteAnimationSpec2;
                switch (i) {
                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                        Transition.Segment segment = (Transition.Segment) obj;
                        EnterExitState enterExitState = EnterExitState.PreEnter;
                        EnterExitState enterExitState2 = EnterExitState.Visible;
                        boolean isTransitioningTo = segment.isTransitioningTo(enterExitState, enterExitState2);
                        EnterExitTransitionModifierNode enterExitTransitionModifierNode = this.this$0;
                        if (isTransitioningTo) {
                            Slide slide = enterExitTransitionModifierNode.enter.data.slide;
                            return (slide == null || (finiteAnimationSpec2 = slide.animationSpec) == null) ? EnterExitTransitionKt.DefaultOffsetAnimationSpec : finiteAnimationSpec2;
                        }
                        if (!segment.isTransitioningTo(enterExitState2, EnterExitState.PostExit)) {
                            return EnterExitTransitionKt.DefaultOffsetAnimationSpec;
                        }
                        Slide slide2 = enterExitTransitionModifierNode.exit.data.slide;
                        return (slide2 == null || (finiteAnimationSpec = slide2.animationSpec) == null) ? EnterExitTransitionKt.DefaultOffsetAnimationSpec : finiteAnimationSpec;
                    default:
                        Transition.Segment segment2 = (Transition.Segment) obj;
                        EnterExitState enterExitState3 = EnterExitState.PreEnter;
                        EnterExitState enterExitState4 = EnterExitState.Visible;
                        boolean isTransitioningTo2 = segment2.isTransitioningTo(enterExitState3, enterExitState4);
                        Object obj2 = null;
                        EnterExitTransitionModifierNode enterExitTransitionModifierNode2 = this.this$0;
                        if (isTransitioningTo2) {
                            ChangeSize changeSize = enterExitTransitionModifierNode2.enter.data.changeSize;
                            if (changeSize != null) {
                                obj2 = changeSize.animationSpec;
                            }
                        } else if (segment2.isTransitioningTo(enterExitState4, EnterExitState.PostExit)) {
                            ChangeSize changeSize2 = enterExitTransitionModifierNode2.exit.data.changeSize;
                            if (changeSize2 != null) {
                                obj2 = changeSize2.animationSpec;
                            }
                        } else {
                            obj2 = EnterExitTransitionKt.DefaultSizeAnimationSpec;
                        }
                        return obj2 == null ? EnterExitTransitionKt.DefaultSizeAnimationSpec : obj2;
                }
            }
        };
        final int i2 = 0;
        this.slideSpec = new Function1(this) { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$slideSpec$1
            public final /* synthetic */ EnterExitTransitionModifierNode this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                FiniteAnimationSpec finiteAnimationSpec;
                FiniteAnimationSpec finiteAnimationSpec2;
                switch (i2) {
                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                        Transition.Segment segment = (Transition.Segment) obj;
                        EnterExitState enterExitState = EnterExitState.PreEnter;
                        EnterExitState enterExitState2 = EnterExitState.Visible;
                        boolean isTransitioningTo = segment.isTransitioningTo(enterExitState, enterExitState2);
                        EnterExitTransitionModifierNode enterExitTransitionModifierNode = this.this$0;
                        if (isTransitioningTo) {
                            Slide slide = enterExitTransitionModifierNode.enter.data.slide;
                            return (slide == null || (finiteAnimationSpec2 = slide.animationSpec) == null) ? EnterExitTransitionKt.DefaultOffsetAnimationSpec : finiteAnimationSpec2;
                        }
                        if (!segment.isTransitioningTo(enterExitState2, EnterExitState.PostExit)) {
                            return EnterExitTransitionKt.DefaultOffsetAnimationSpec;
                        }
                        Slide slide2 = enterExitTransitionModifierNode.exit.data.slide;
                        return (slide2 == null || (finiteAnimationSpec = slide2.animationSpec) == null) ? EnterExitTransitionKt.DefaultOffsetAnimationSpec : finiteAnimationSpec;
                    default:
                        Transition.Segment segment2 = (Transition.Segment) obj;
                        EnterExitState enterExitState3 = EnterExitState.PreEnter;
                        EnterExitState enterExitState4 = EnterExitState.Visible;
                        boolean isTransitioningTo2 = segment2.isTransitioningTo(enterExitState3, enterExitState4);
                        Object obj2 = null;
                        EnterExitTransitionModifierNode enterExitTransitionModifierNode2 = this.this$0;
                        if (isTransitioningTo2) {
                            ChangeSize changeSize = enterExitTransitionModifierNode2.enter.data.changeSize;
                            if (changeSize != null) {
                                obj2 = changeSize.animationSpec;
                            }
                        } else if (segment2.isTransitioningTo(enterExitState4, EnterExitState.PostExit)) {
                            ChangeSize changeSize2 = enterExitTransitionModifierNode2.exit.data.changeSize;
                            if (changeSize2 != null) {
                                obj2 = changeSize2.animationSpec;
                            }
                        } else {
                            obj2 = EnterExitTransitionKt.DefaultSizeAnimationSpec;
                        }
                        return obj2 == null ? EnterExitTransitionKt.DefaultSizeAnimationSpec : obj2;
                }
            }
        };
    }

    public final Alignment getAlignment() {
        Alignment alignment;
        if (this.transition.getSegment().isTransitioningTo(EnterExitState.PreEnter, EnterExitState.Visible)) {
            ChangeSize changeSize = this.enter.data.changeSize;
            if (changeSize == null || (alignment = changeSize.alignment) == null) {
                ChangeSize changeSize2 = this.exit.data.changeSize;
                if (changeSize2 != null) {
                    return changeSize2.alignment;
                }
                return null;
            }
        } else {
            ChangeSize changeSize3 = this.exit.data.changeSize;
            if (changeSize3 == null || (alignment = changeSize3.alignment) == null) {
                ChangeSize changeSize4 = this.enter.data.changeSize;
                if (changeSize4 != null) {
                    return changeSize4.alignment;
                }
                return null;
            }
        }
        return alignment;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int maxIntrinsicHeight(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        return measurable.maxIntrinsicHeight(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int maxIntrinsicWidth(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        return measurable.maxIntrinsicWidth(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s, reason: not valid java name */
    public final MeasureResult mo14measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        Transition.DeferredAnimation.DeferredAnimationData deferredAnimationData;
        Transition.DeferredAnimation.DeferredAnimationData deferredAnimationData2;
        Transition.DeferredAnimation.DeferredAnimationData deferredAnimationData3;
        long j2;
        long j3;
        Object obj = null;
        if (this.transition.getCurrentState() == this.transition.targetState$delegate.getValue()) {
            this.currentAlignment = null;
        } else if (this.currentAlignment == null) {
            Alignment alignment = getAlignment();
            if (alignment == null) {
                alignment = Alignment.Companion.TopStart;
            }
            this.currentAlignment = alignment;
        }
        boolean isLookingAhead = measureScope.isLookingAhead();
        EmptyMap emptyMap = EmptyMap.INSTANCE;
        if (isLookingAhead) {
            Placeable mo415measureBRTryo0 = measurable.mo415measureBRTryo0(j);
            long IntSize = IntSizeKt.IntSize(mo415measureBRTryo0.width, mo415measureBRTryo0.height);
            this.lookaheadSize = IntSize;
            return measureScope.layout$1((int) (IntSize >> 32), (int) (IntSize & 4294967295L), emptyMap, new PainterNode$measure$1(mo415measureBRTryo0, 2));
        }
        if (!((Boolean) this.isEnabled.invoke()).booleanValue()) {
            Placeable mo415measureBRTryo02 = measurable.mo415measureBRTryo0(j);
            return measureScope.layout$1(mo415measureBRTryo02.width, mo415measureBRTryo02.height, emptyMap, new PainterNode$measure$1(mo415measureBRTryo02, 3));
        }
        EnterExitTransitionKt$$ExternalSyntheticLambda0 enterExitTransitionKt$$ExternalSyntheticLambda0 = this.graphicsLayerBlock;
        Transition.DeferredAnimation deferredAnimation = enterExitTransitionKt$$ExternalSyntheticLambda0.f$0;
        final EnterTransitionImpl enterTransitionImpl = enterExitTransitionKt$$ExternalSyntheticLambda0.f$3;
        final ExitTransitionImpl exitTransitionImpl = enterExitTransitionKt$$ExternalSyntheticLambda0.f$4;
        if (deferredAnimation != null) {
            final int i = 0;
            final int i2 = 1;
            deferredAnimationData = deferredAnimation.animate(new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$alpha$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    FiniteAnimationSpec finiteAnimationSpec;
                    FiniteAnimationSpec finiteAnimationSpec2;
                    switch (i) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            Transition.Segment segment = (Transition.Segment) obj2;
                            EnterExitState enterExitState = EnterExitState.PreEnter;
                            EnterExitState enterExitState2 = EnterExitState.Visible;
                            if (segment.isTransitioningTo(enterExitState, enterExitState2)) {
                                Fade fade = enterTransitionImpl.data.fade;
                                return (fade == null || (finiteAnimationSpec2 = fade.animationSpec) == null) ? EnterExitTransitionKt.DefaultAlphaAndScaleSpring : finiteAnimationSpec2;
                            }
                            if (!segment.isTransitioningTo(enterExitState2, EnterExitState.PostExit)) {
                                return EnterExitTransitionKt.DefaultAlphaAndScaleSpring;
                            }
                            Fade fade2 = exitTransitionImpl.data.fade;
                            return (fade2 == null || (finiteAnimationSpec = fade2.animationSpec) == null) ? EnterExitTransitionKt.DefaultAlphaAndScaleSpring : finiteAnimationSpec;
                        case 1:
                            int ordinal = ((EnterExitState) obj2).ordinal();
                            float f = 1.0f;
                            if (ordinal == 0) {
                                Fade fade3 = enterTransitionImpl.data.fade;
                                if (fade3 != null) {
                                    f = fade3.alpha;
                                }
                            } else if (ordinal != 1) {
                                if (ordinal != 2) {
                                    throw new HttpException();
                                }
                                Fade fade4 = exitTransitionImpl.data.fade;
                                if (fade4 != null) {
                                    f = fade4.alpha;
                                }
                            }
                            return Float.valueOf(f);
                        case 2:
                            Transition.Segment segment2 = (Transition.Segment) obj2;
                            EnterExitState enterExitState3 = EnterExitState.PreEnter;
                            EnterExitState enterExitState4 = EnterExitState.Visible;
                            if (!segment2.isTransitioningTo(enterExitState3, enterExitState4) && segment2.isTransitioningTo(enterExitState4, EnterExitState.PostExit)) {
                                TransitionData transitionData = exitTransitionImpl.data;
                                return EnterExitTransitionKt.DefaultAlphaAndScaleSpring;
                            }
                            return EnterExitTransitionKt.DefaultAlphaAndScaleSpring;
                        default:
                            int ordinal2 = ((EnterExitState) obj2).ordinal();
                            if (ordinal2 != 0 && ordinal2 != 1) {
                                if (ordinal2 != 2) {
                                    throw new HttpException();
                                }
                                TransitionData transitionData2 = exitTransitionImpl.data;
                            }
                            return Float.valueOf(1.0f);
                    }
                }
            }, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$alpha$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    FiniteAnimationSpec finiteAnimationSpec;
                    FiniteAnimationSpec finiteAnimationSpec2;
                    switch (i2) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            Transition.Segment segment = (Transition.Segment) obj2;
                            EnterExitState enterExitState = EnterExitState.PreEnter;
                            EnterExitState enterExitState2 = EnterExitState.Visible;
                            if (segment.isTransitioningTo(enterExitState, enterExitState2)) {
                                Fade fade = enterTransitionImpl.data.fade;
                                return (fade == null || (finiteAnimationSpec2 = fade.animationSpec) == null) ? EnterExitTransitionKt.DefaultAlphaAndScaleSpring : finiteAnimationSpec2;
                            }
                            if (!segment.isTransitioningTo(enterExitState2, EnterExitState.PostExit)) {
                                return EnterExitTransitionKt.DefaultAlphaAndScaleSpring;
                            }
                            Fade fade2 = exitTransitionImpl.data.fade;
                            return (fade2 == null || (finiteAnimationSpec = fade2.animationSpec) == null) ? EnterExitTransitionKt.DefaultAlphaAndScaleSpring : finiteAnimationSpec;
                        case 1:
                            int ordinal = ((EnterExitState) obj2).ordinal();
                            float f = 1.0f;
                            if (ordinal == 0) {
                                Fade fade3 = enterTransitionImpl.data.fade;
                                if (fade3 != null) {
                                    f = fade3.alpha;
                                }
                            } else if (ordinal != 1) {
                                if (ordinal != 2) {
                                    throw new HttpException();
                                }
                                Fade fade4 = exitTransitionImpl.data.fade;
                                if (fade4 != null) {
                                    f = fade4.alpha;
                                }
                            }
                            return Float.valueOf(f);
                        case 2:
                            Transition.Segment segment2 = (Transition.Segment) obj2;
                            EnterExitState enterExitState3 = EnterExitState.PreEnter;
                            EnterExitState enterExitState4 = EnterExitState.Visible;
                            if (!segment2.isTransitioningTo(enterExitState3, enterExitState4) && segment2.isTransitioningTo(enterExitState4, EnterExitState.PostExit)) {
                                TransitionData transitionData = exitTransitionImpl.data;
                                return EnterExitTransitionKt.DefaultAlphaAndScaleSpring;
                            }
                            return EnterExitTransitionKt.DefaultAlphaAndScaleSpring;
                        default:
                            int ordinal2 = ((EnterExitState) obj2).ordinal();
                            if (ordinal2 != 0 && ordinal2 != 1) {
                                if (ordinal2 != 2) {
                                    throw new HttpException();
                                }
                                TransitionData transitionData2 = exitTransitionImpl.data;
                            }
                            return Float.valueOf(1.0f);
                    }
                }
            });
        } else {
            deferredAnimationData = null;
        }
        Transition.DeferredAnimation deferredAnimation2 = enterExitTransitionKt$$ExternalSyntheticLambda0.f$1;
        if (deferredAnimation2 != null) {
            final int i3 = 2;
            final int i4 = 3;
            deferredAnimationData2 = deferredAnimation2.animate(new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$alpha$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    FiniteAnimationSpec finiteAnimationSpec;
                    FiniteAnimationSpec finiteAnimationSpec2;
                    switch (i3) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            Transition.Segment segment = (Transition.Segment) obj2;
                            EnterExitState enterExitState = EnterExitState.PreEnter;
                            EnterExitState enterExitState2 = EnterExitState.Visible;
                            if (segment.isTransitioningTo(enterExitState, enterExitState2)) {
                                Fade fade = enterTransitionImpl.data.fade;
                                return (fade == null || (finiteAnimationSpec2 = fade.animationSpec) == null) ? EnterExitTransitionKt.DefaultAlphaAndScaleSpring : finiteAnimationSpec2;
                            }
                            if (!segment.isTransitioningTo(enterExitState2, EnterExitState.PostExit)) {
                                return EnterExitTransitionKt.DefaultAlphaAndScaleSpring;
                            }
                            Fade fade2 = exitTransitionImpl.data.fade;
                            return (fade2 == null || (finiteAnimationSpec = fade2.animationSpec) == null) ? EnterExitTransitionKt.DefaultAlphaAndScaleSpring : finiteAnimationSpec;
                        case 1:
                            int ordinal = ((EnterExitState) obj2).ordinal();
                            float f = 1.0f;
                            if (ordinal == 0) {
                                Fade fade3 = enterTransitionImpl.data.fade;
                                if (fade3 != null) {
                                    f = fade3.alpha;
                                }
                            } else if (ordinal != 1) {
                                if (ordinal != 2) {
                                    throw new HttpException();
                                }
                                Fade fade4 = exitTransitionImpl.data.fade;
                                if (fade4 != null) {
                                    f = fade4.alpha;
                                }
                            }
                            return Float.valueOf(f);
                        case 2:
                            Transition.Segment segment2 = (Transition.Segment) obj2;
                            EnterExitState enterExitState3 = EnterExitState.PreEnter;
                            EnterExitState enterExitState4 = EnterExitState.Visible;
                            if (!segment2.isTransitioningTo(enterExitState3, enterExitState4) && segment2.isTransitioningTo(enterExitState4, EnterExitState.PostExit)) {
                                TransitionData transitionData = exitTransitionImpl.data;
                                return EnterExitTransitionKt.DefaultAlphaAndScaleSpring;
                            }
                            return EnterExitTransitionKt.DefaultAlphaAndScaleSpring;
                        default:
                            int ordinal2 = ((EnterExitState) obj2).ordinal();
                            if (ordinal2 != 0 && ordinal2 != 1) {
                                if (ordinal2 != 2) {
                                    throw new HttpException();
                                }
                                TransitionData transitionData2 = exitTransitionImpl.data;
                            }
                            return Float.valueOf(1.0f);
                    }
                }
            }, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$createGraphicsLayerBlock$1$1$alpha$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    FiniteAnimationSpec finiteAnimationSpec;
                    FiniteAnimationSpec finiteAnimationSpec2;
                    switch (i4) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            Transition.Segment segment = (Transition.Segment) obj2;
                            EnterExitState enterExitState = EnterExitState.PreEnter;
                            EnterExitState enterExitState2 = EnterExitState.Visible;
                            if (segment.isTransitioningTo(enterExitState, enterExitState2)) {
                                Fade fade = enterTransitionImpl.data.fade;
                                return (fade == null || (finiteAnimationSpec2 = fade.animationSpec) == null) ? EnterExitTransitionKt.DefaultAlphaAndScaleSpring : finiteAnimationSpec2;
                            }
                            if (!segment.isTransitioningTo(enterExitState2, EnterExitState.PostExit)) {
                                return EnterExitTransitionKt.DefaultAlphaAndScaleSpring;
                            }
                            Fade fade2 = exitTransitionImpl.data.fade;
                            return (fade2 == null || (finiteAnimationSpec = fade2.animationSpec) == null) ? EnterExitTransitionKt.DefaultAlphaAndScaleSpring : finiteAnimationSpec;
                        case 1:
                            int ordinal = ((EnterExitState) obj2).ordinal();
                            float f = 1.0f;
                            if (ordinal == 0) {
                                Fade fade3 = enterTransitionImpl.data.fade;
                                if (fade3 != null) {
                                    f = fade3.alpha;
                                }
                            } else if (ordinal != 1) {
                                if (ordinal != 2) {
                                    throw new HttpException();
                                }
                                Fade fade4 = exitTransitionImpl.data.fade;
                                if (fade4 != null) {
                                    f = fade4.alpha;
                                }
                            }
                            return Float.valueOf(f);
                        case 2:
                            Transition.Segment segment2 = (Transition.Segment) obj2;
                            EnterExitState enterExitState3 = EnterExitState.PreEnter;
                            EnterExitState enterExitState4 = EnterExitState.Visible;
                            if (!segment2.isTransitioningTo(enterExitState3, enterExitState4) && segment2.isTransitioningTo(enterExitState4, EnterExitState.PostExit)) {
                                TransitionData transitionData = exitTransitionImpl.data;
                                return EnterExitTransitionKt.DefaultAlphaAndScaleSpring;
                            }
                            return EnterExitTransitionKt.DefaultAlphaAndScaleSpring;
                        default:
                            int ordinal2 = ((EnterExitState) obj2).ordinal();
                            if (ordinal2 != 0 && ordinal2 != 1) {
                                if (ordinal2 != 2) {
                                    throw new HttpException();
                                }
                                TransitionData transitionData2 = exitTransitionImpl.data;
                            }
                            return Float.valueOf(1.0f);
                    }
                }
            });
        } else {
            deferredAnimationData2 = null;
        }
        if (enterExitTransitionKt$$ExternalSyntheticLambda0.f$2.getCurrentState() == EnterExitState.PreEnter) {
            TransitionData transitionData = exitTransitionImpl.data;
        } else {
            TransitionData transitionData2 = exitTransitionImpl.data;
        }
        Transition.DeferredAnimation deferredAnimation3 = enterExitTransitionKt$$ExternalSyntheticLambda0.f$5;
        AppBarKt$settleAppBar$2 appBarKt$settleAppBar$2 = new AppBarKt$settleAppBar$2(deferredAnimationData, deferredAnimationData2, deferredAnimation3 != null ? deferredAnimation3.animate(CrossfadeKt$Crossfade$3.INSTANCE$7, new AppBarKt$settleAppBar$2(obj, enterTransitionImpl, exitTransitionImpl, 4)) : null, 3);
        Placeable mo415measureBRTryo03 = measurable.mo415measureBRTryo0(j);
        long IntSize2 = IntSizeKt.IntSize(mo415measureBRTryo03.width, mo415measureBRTryo03.height);
        final long j4 = !IntSize.m582equalsimpl0(this.lookaheadSize, AnimationModifierKt.InvalidSize) ? this.lookaheadSize : IntSize2;
        Transition.DeferredAnimation deferredAnimation4 = this.sizeAnimation;
        if (deferredAnimation4 != null) {
            final int i5 = 0;
            deferredAnimationData3 = deferredAnimation4.animate(this.sizeTransitionSpec, new Function1(this) { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$animSize$1
                public final /* synthetic */ EnterExitTransitionModifierNode this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                    this.this$0 = this;
                }

                /* JADX WARN: Type inference failed for: r12v30, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
                /* JADX WARN: Type inference failed for: r12v33, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    Function1 function1;
                    Function1 function12;
                    int ordinal;
                    switch (i5) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            EnterExitTransitionModifierNode enterExitTransitionModifierNode = this.this$0;
                            enterExitTransitionModifierNode.getClass();
                            int ordinal2 = ((EnterExitState) obj2).ordinal();
                            long j5 = j4;
                            if (ordinal2 == 0) {
                                ChangeSize changeSize = enterExitTransitionModifierNode.enter.data.changeSize;
                                if (changeSize != null && (function1 = changeSize.size) != null) {
                                    j5 = ((IntSize) function1.invoke(new IntSize(j5))).packedValue;
                                }
                            } else if (ordinal2 != 1) {
                                if (ordinal2 != 2) {
                                    throw new HttpException();
                                }
                                ChangeSize changeSize2 = enterExitTransitionModifierNode.exit.data.changeSize;
                                if (changeSize2 != null && (function12 = changeSize2.size) != null) {
                                    j5 = ((IntSize) function12.invoke(new IntSize(j5))).packedValue;
                                }
                            }
                            return new IntSize(j5);
                        case 1:
                            EnterExitState enterExitState = (EnterExitState) obj2;
                            EnterExitTransitionModifierNode enterExitTransitionModifierNode2 = this.this$0;
                            long j6 = 0;
                            if (enterExitTransitionModifierNode2.currentAlignment != null && enterExitTransitionModifierNode2.getAlignment() != null && !Intrinsics.areEqual(enterExitTransitionModifierNode2.currentAlignment, enterExitTransitionModifierNode2.getAlignment()) && (ordinal = enterExitState.ordinal()) != 0 && ordinal != 1) {
                                if (ordinal != 2) {
                                    throw new HttpException();
                                }
                                ChangeSize changeSize3 = enterExitTransitionModifierNode2.exit.data.changeSize;
                                if (changeSize3 != null) {
                                    long j7 = j4;
                                    long j8 = ((IntSize) changeSize3.size.invoke(new IntSize(j7))).packedValue;
                                    Alignment alignment2 = enterExitTransitionModifierNode2.getAlignment();
                                    Intrinsics.checkNotNull(alignment2);
                                    LayoutDirection layoutDirection = LayoutDirection.Ltr;
                                    long mo243alignKFBX0sM = alignment2.mo243alignKFBX0sM(j7, j8, layoutDirection);
                                    Alignment alignment3 = enterExitTransitionModifierNode2.currentAlignment;
                                    Intrinsics.checkNotNull(alignment3);
                                    j6 = IntOffset.m579minusqkQi6aY(mo243alignKFBX0sM, alignment3.mo243alignKFBX0sM(j7, j8, layoutDirection));
                                }
                            }
                            return new IntOffset(j6);
                        default:
                            EnterExitState enterExitState2 = (EnterExitState) obj2;
                            EnterExitTransitionModifierNode enterExitTransitionModifierNode3 = this.this$0;
                            Slide slide = enterExitTransitionModifierNode3.enter.data.slide;
                            long j9 = j4;
                            long j10 = 0;
                            long j11 = slide != null ? ((IntOffset) slide.slideOffset.invoke(new IntSize(j9))).packedValue : 0L;
                            Slide slide2 = enterExitTransitionModifierNode3.exit.data.slide;
                            long j12 = slide2 != null ? ((IntOffset) slide2.slideOffset.invoke(new IntSize(j9))).packedValue : 0L;
                            int ordinal3 = enterExitState2.ordinal();
                            if (ordinal3 == 0) {
                                j10 = j11;
                            } else if (ordinal3 != 1) {
                                if (ordinal3 != 2) {
                                    throw new HttpException();
                                }
                                j10 = j12;
                            }
                            return new IntOffset(j10);
                    }
                }
            });
        } else {
            deferredAnimationData3 = null;
        }
        if (deferredAnimationData3 != null) {
            IntSize2 = ((IntSize) deferredAnimationData3.getValue()).packedValue;
        }
        long m715constrain4WqzIAM = MathKt.m715constrain4WqzIAM(j, IntSize2);
        Transition.DeferredAnimation deferredAnimation5 = this.offsetAnimation;
        if (deferredAnimation5 != null) {
            final int i6 = 1;
            j2 = ((IntOffset) deferredAnimation5.animate(CrossfadeKt$Crossfade$3.INSTANCE$10, new Function1(this) { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$animSize$1
                public final /* synthetic */ EnterExitTransitionModifierNode this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                    this.this$0 = this;
                }

                /* JADX WARN: Type inference failed for: r12v30, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
                /* JADX WARN: Type inference failed for: r12v33, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    Function1 function1;
                    Function1 function12;
                    int ordinal;
                    switch (i6) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            EnterExitTransitionModifierNode enterExitTransitionModifierNode = this.this$0;
                            enterExitTransitionModifierNode.getClass();
                            int ordinal2 = ((EnterExitState) obj2).ordinal();
                            long j5 = j4;
                            if (ordinal2 == 0) {
                                ChangeSize changeSize = enterExitTransitionModifierNode.enter.data.changeSize;
                                if (changeSize != null && (function1 = changeSize.size) != null) {
                                    j5 = ((IntSize) function1.invoke(new IntSize(j5))).packedValue;
                                }
                            } else if (ordinal2 != 1) {
                                if (ordinal2 != 2) {
                                    throw new HttpException();
                                }
                                ChangeSize changeSize2 = enterExitTransitionModifierNode.exit.data.changeSize;
                                if (changeSize2 != null && (function12 = changeSize2.size) != null) {
                                    j5 = ((IntSize) function12.invoke(new IntSize(j5))).packedValue;
                                }
                            }
                            return new IntSize(j5);
                        case 1:
                            EnterExitState enterExitState = (EnterExitState) obj2;
                            EnterExitTransitionModifierNode enterExitTransitionModifierNode2 = this.this$0;
                            long j6 = 0;
                            if (enterExitTransitionModifierNode2.currentAlignment != null && enterExitTransitionModifierNode2.getAlignment() != null && !Intrinsics.areEqual(enterExitTransitionModifierNode2.currentAlignment, enterExitTransitionModifierNode2.getAlignment()) && (ordinal = enterExitState.ordinal()) != 0 && ordinal != 1) {
                                if (ordinal != 2) {
                                    throw new HttpException();
                                }
                                ChangeSize changeSize3 = enterExitTransitionModifierNode2.exit.data.changeSize;
                                if (changeSize3 != null) {
                                    long j7 = j4;
                                    long j8 = ((IntSize) changeSize3.size.invoke(new IntSize(j7))).packedValue;
                                    Alignment alignment2 = enterExitTransitionModifierNode2.getAlignment();
                                    Intrinsics.checkNotNull(alignment2);
                                    LayoutDirection layoutDirection = LayoutDirection.Ltr;
                                    long mo243alignKFBX0sM = alignment2.mo243alignKFBX0sM(j7, j8, layoutDirection);
                                    Alignment alignment3 = enterExitTransitionModifierNode2.currentAlignment;
                                    Intrinsics.checkNotNull(alignment3);
                                    j6 = IntOffset.m579minusqkQi6aY(mo243alignKFBX0sM, alignment3.mo243alignKFBX0sM(j7, j8, layoutDirection));
                                }
                            }
                            return new IntOffset(j6);
                        default:
                            EnterExitState enterExitState2 = (EnterExitState) obj2;
                            EnterExitTransitionModifierNode enterExitTransitionModifierNode3 = this.this$0;
                            Slide slide = enterExitTransitionModifierNode3.enter.data.slide;
                            long j9 = j4;
                            long j10 = 0;
                            long j11 = slide != null ? ((IntOffset) slide.slideOffset.invoke(new IntSize(j9))).packedValue : 0L;
                            Slide slide2 = enterExitTransitionModifierNode3.exit.data.slide;
                            long j12 = slide2 != null ? ((IntOffset) slide2.slideOffset.invoke(new IntSize(j9))).packedValue : 0L;
                            int ordinal3 = enterExitState2.ordinal();
                            if (ordinal3 == 0) {
                                j10 = j11;
                            } else if (ordinal3 != 1) {
                                if (ordinal3 != 2) {
                                    throw new HttpException();
                                }
                                j10 = j12;
                            }
                            return new IntOffset(j10);
                    }
                }
            }).getValue()).packedValue;
        } else {
            j2 = 0;
        }
        Transition.DeferredAnimation deferredAnimation6 = this.slideAnimation;
        if (deferredAnimation6 != null) {
            final int i7 = 2;
            j3 = ((IntOffset) deferredAnimation6.animate(this.slideSpec, new Function1(this) { // from class: androidx.compose.animation.EnterExitTransitionModifierNode$measure$animSize$1
                public final /* synthetic */ EnterExitTransitionModifierNode this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                    this.this$0 = this;
                }

                /* JADX WARN: Type inference failed for: r12v30, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
                /* JADX WARN: Type inference failed for: r12v33, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    Function1 function1;
                    Function1 function12;
                    int ordinal;
                    switch (i7) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            EnterExitTransitionModifierNode enterExitTransitionModifierNode = this.this$0;
                            enterExitTransitionModifierNode.getClass();
                            int ordinal2 = ((EnterExitState) obj2).ordinal();
                            long j5 = j4;
                            if (ordinal2 == 0) {
                                ChangeSize changeSize = enterExitTransitionModifierNode.enter.data.changeSize;
                                if (changeSize != null && (function1 = changeSize.size) != null) {
                                    j5 = ((IntSize) function1.invoke(new IntSize(j5))).packedValue;
                                }
                            } else if (ordinal2 != 1) {
                                if (ordinal2 != 2) {
                                    throw new HttpException();
                                }
                                ChangeSize changeSize2 = enterExitTransitionModifierNode.exit.data.changeSize;
                                if (changeSize2 != null && (function12 = changeSize2.size) != null) {
                                    j5 = ((IntSize) function12.invoke(new IntSize(j5))).packedValue;
                                }
                            }
                            return new IntSize(j5);
                        case 1:
                            EnterExitState enterExitState = (EnterExitState) obj2;
                            EnterExitTransitionModifierNode enterExitTransitionModifierNode2 = this.this$0;
                            long j6 = 0;
                            if (enterExitTransitionModifierNode2.currentAlignment != null && enterExitTransitionModifierNode2.getAlignment() != null && !Intrinsics.areEqual(enterExitTransitionModifierNode2.currentAlignment, enterExitTransitionModifierNode2.getAlignment()) && (ordinal = enterExitState.ordinal()) != 0 && ordinal != 1) {
                                if (ordinal != 2) {
                                    throw new HttpException();
                                }
                                ChangeSize changeSize3 = enterExitTransitionModifierNode2.exit.data.changeSize;
                                if (changeSize3 != null) {
                                    long j7 = j4;
                                    long j8 = ((IntSize) changeSize3.size.invoke(new IntSize(j7))).packedValue;
                                    Alignment alignment2 = enterExitTransitionModifierNode2.getAlignment();
                                    Intrinsics.checkNotNull(alignment2);
                                    LayoutDirection layoutDirection = LayoutDirection.Ltr;
                                    long mo243alignKFBX0sM = alignment2.mo243alignKFBX0sM(j7, j8, layoutDirection);
                                    Alignment alignment3 = enterExitTransitionModifierNode2.currentAlignment;
                                    Intrinsics.checkNotNull(alignment3);
                                    j6 = IntOffset.m579minusqkQi6aY(mo243alignKFBX0sM, alignment3.mo243alignKFBX0sM(j7, j8, layoutDirection));
                                }
                            }
                            return new IntOffset(j6);
                        default:
                            EnterExitState enterExitState2 = (EnterExitState) obj2;
                            EnterExitTransitionModifierNode enterExitTransitionModifierNode3 = this.this$0;
                            Slide slide = enterExitTransitionModifierNode3.enter.data.slide;
                            long j9 = j4;
                            long j10 = 0;
                            long j11 = slide != null ? ((IntOffset) slide.slideOffset.invoke(new IntSize(j9))).packedValue : 0L;
                            Slide slide2 = enterExitTransitionModifierNode3.exit.data.slide;
                            long j12 = slide2 != null ? ((IntOffset) slide2.slideOffset.invoke(new IntSize(j9))).packedValue : 0L;
                            int ordinal3 = enterExitState2.ordinal();
                            if (ordinal3 == 0) {
                                j10 = j11;
                            } else if (ordinal3 != 1) {
                                if (ordinal3 != 2) {
                                    throw new HttpException();
                                }
                                j10 = j12;
                            }
                            return new IntOffset(j10);
                    }
                }
            }).getValue()).packedValue;
        } else {
            j3 = 0;
        }
        Alignment alignment2 = this.currentAlignment;
        return measureScope.layout$1((int) (m715constrain4WqzIAM >> 32), (int) (4294967295L & m715constrain4WqzIAM), emptyMap, new BorderKt$drawRectBorder$1(mo415measureBRTryo03, IntOffset.m580plusqkQi6aY(alignment2 != null ? alignment2.mo243alignKFBX0sM(j4, m715constrain4WqzIAM, LayoutDirection.Ltr) : 0L, j3), j2, appBarKt$settleAppBar$2, 1));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int minIntrinsicHeight(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        return measurable.minIntrinsicHeight(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int minIntrinsicWidth(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        return measurable.minIntrinsicWidth(i);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        this.lookaheadSize = AnimationModifierKt.InvalidSize;
    }
}
