package com.sonora.player.audio;

import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1$2$1;
import androidx.compose.material.ripple.AndroidRippleIndicationInstance;
import androidx.compose.material.ripple.RippleAlpha;
import androidx.compose.material.ripple.RippleContainer;
import androidx.compose.material.ripple.RippleHostView;
import androidx.compose.material.ripple.RippleNode;
import androidx.compose.material.ripple.Ripple_androidKt;
import androidx.compose.material3.ThumbNode;
import androidx.compose.material3.internal.MappedInteractionSource;
import androidx.compose.material3.internal.MappedInteractionSource$special$$inlined$map$1$2$1;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.node.Snake;
import androidx.media3.extractor.ts.TsUtil;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.tasks.zzw;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.ui.dsp.DSPHomeViewKt$$ExternalSyntheticLambda21;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__LimitKt$drop$2$1$emit$1;
import kotlinx.coroutines.flow.FlowKt__ReduceKt$first$$inlined$collectWhile$2$1;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import okhttp3.ConnectionPool;

/* loaded from: classes.dex */
public final class EQRouteMemory$start$4 extends SuspendLambda implements Function2 {
    public final /* synthetic */ EQRouteBook $book;
    public final /* synthetic */ AppSettings $settings;
    public int label;

    /* renamed from: com.sonora.player.audio.EQRouteMemory$start$4$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public final /* synthetic */ Object $book;
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object $settings;

        public /* synthetic */ AnonymousClass2(Object obj, int i, Object obj2) {
            this.$r8$classId = i;
            this.$book = obj;
            this.$settings = obj2;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0057  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0038  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0086  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0094  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x00ea  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x00f9  */
        /* JADX WARN: Type inference failed for: r13v36, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function2] */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(Object obj, Continuation continuation) {
            MappedInteractionSource$special$$inlined$map$1$2$1 mappedInteractionSource$special$$inlined$map$1$2$1;
            int i;
            Interaction interaction;
            FlowKt__LimitKt$drop$2$1$emit$1 flowKt__LimitKt$drop$2$1$emit$1;
            int i2;
            FlowKt__ReduceKt$first$$inlined$collectWhile$2$1 flowKt__ReduceKt$first$$inlined$collectWhile$2$1;
            Object obj2;
            int i3;
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    ((Boolean) obj).getClass();
                    AppSettings appSettings = (AppSettings) this.$settings;
                    boolean eqPerDevice = appSettings.getEqPerDevice();
                    EQRouteSnapshot snapshotOf = EQRouteMemory.snapshotOf(appSettings);
                    EQRouteBook eQRouteBook = (EQRouteBook) this.$book;
                    if (eqPerDevice && eQRouteBook.currentKey.length() != 0) {
                        eQRouteBook.store(snapshotOf, eQRouteBook.currentKey);
                    }
                    return Unit.INSTANCE;
                case 1:
                    long j = ((Offset) obj).packedValue;
                    Animatable animatable = (Animatable) this.$book;
                    boolean m632isSpecifiedk4lQ0M = TsUtil.m632isSpecifiedk4lQ0M(((Offset) animatable.getValue()).packedValue);
                    Unit unit = Unit.INSTANCE;
                    if (m632isSpecifiedk4lQ0M && TsUtil.m632isSpecifiedk4lQ0M(j) && Offset.m282getYimpl(((Offset) animatable.getValue()).packedValue) != Offset.m282getYimpl(j)) {
                        JobKt.launch$default((CoroutineScope) this.$settings, null, null, new SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1$2$1(animatable, j, null), 3);
                        return unit;
                    }
                    Object snapTo = animatable.snapTo(new Offset(j), continuation);
                    return snapTo == CoroutineSingletons.COROUTINE_SUSPENDED ? snapTo : unit;
                case 2:
                    Interaction interaction2 = (Interaction) obj;
                    boolean z = interaction2 instanceof PressInteraction.Press;
                    AndroidRippleIndicationInstance androidRippleIndicationInstance = (AndroidRippleIndicationInstance) this.$book;
                    if (z) {
                        PressInteraction.Press press = (PressInteraction.Press) interaction2;
                        RippleContainer rippleContainer = androidRippleIndicationInstance.rippleContainer;
                        if (rippleContainer == null) {
                            rippleContainer = Ripple_androidKt.access$createAndAttachRippleContainerIfNeeded(androidRippleIndicationInstance.view);
                            androidRippleIndicationInstance.rippleContainer = rippleContainer;
                            Intrinsics.checkNotNull(rippleContainer);
                        }
                        RippleHostView rippleHostView = rippleContainer.getRippleHostView(androidRippleIndicationInstance);
                        rippleHostView.m193addRippleKOepWvA(press, androidRippleIndicationInstance.bounded, androidRippleIndicationInstance.rippleSize, androidRippleIndicationInstance.rippleRadius, ((Color) androidRippleIndicationInstance.color.getValue()).value, ((RippleAlpha) androidRippleIndicationInstance.rippleAlpha.getValue()).pressedAlpha, androidRippleIndicationInstance.onInvalidateRipple);
                        androidRippleIndicationInstance.rippleHostView$delegate.setValue(rippleHostView);
                    } else if (interaction2 instanceof PressInteraction.Release) {
                        PressInteraction.Press press2 = ((PressInteraction.Release) interaction2).press;
                        RippleHostView rippleHostView2 = (RippleHostView) androidRippleIndicationInstance.rippleHostView$delegate.getValue();
                        if (rippleHostView2 != null) {
                            rippleHostView2.removeRipple();
                        }
                    } else if (interaction2 instanceof PressInteraction.Cancel) {
                        PressInteraction.Press press3 = ((PressInteraction.Cancel) interaction2).press;
                        RippleHostView rippleHostView3 = (RippleHostView) androidRippleIndicationInstance.rippleHostView$delegate.getValue();
                        if (rippleHostView3 != null) {
                            rippleHostView3.removeRipple();
                        }
                    } else {
                        androidRippleIndicationInstance.stateLayer.handleInteraction$material_ripple_release(interaction2, (CoroutineScope) this.$settings);
                    }
                    return Unit.INSTANCE;
                case 3:
                    Interaction interaction3 = (Interaction) obj;
                    boolean z2 = interaction3 instanceof PressInteraction;
                    RippleNode rippleNode = (RippleNode) this.$book;
                    if (!z2) {
                        zzw zzwVar = rippleNode.stateLayer;
                        if (zzwVar == null) {
                            zzwVar = new zzw(rippleNode.rippleAlpha, rippleNode.bounded);
                            Snake.invalidateDraw(rippleNode);
                            rippleNode.stateLayer = zzwVar;
                        }
                        zzwVar.handleInteraction$material_ripple_release(interaction3, (CoroutineScope) this.$settings);
                    } else if (rippleNode.hasValidSize) {
                        rippleNode.handlePressInteraction((PressInteraction) interaction3);
                    } else {
                        rippleNode.pendingInteractions.add(interaction3);
                    }
                    return Unit.INSTANCE;
                case 4:
                    Interaction interaction4 = (Interaction) obj;
                    boolean z3 = interaction4 instanceof PressInteraction.Press;
                    Ref$IntRef ref$IntRef = (Ref$IntRef) this.$book;
                    if (z3) {
                        ref$IntRef.element++;
                    } else if (interaction4 instanceof PressInteraction.Release) {
                        ref$IntRef.element--;
                    } else if (interaction4 instanceof PressInteraction.Cancel) {
                        ref$IntRef.element--;
                    }
                    boolean z4 = ref$IntRef.element > 0;
                    ThumbNode thumbNode = (ThumbNode) this.$settings;
                    if (thumbNode.isPressed != z4) {
                        thumbNode.isPressed = z4;
                        Snake.invalidateMeasurement(thumbNode);
                    }
                    return Unit.INSTANCE;
                case OffsetKt.Right /* 5 */:
                    if (continuation instanceof MappedInteractionSource$special$$inlined$map$1$2$1) {
                        mappedInteractionSource$special$$inlined$map$1$2$1 = (MappedInteractionSource$special$$inlined$map$1$2$1) continuation;
                        int i4 = mappedInteractionSource$special$$inlined$map$1$2$1.label;
                        if ((i4 & Integer.MIN_VALUE) != 0) {
                            mappedInteractionSource$special$$inlined$map$1$2$1.label = i4 - Integer.MIN_VALUE;
                            Object obj3 = mappedInteractionSource$special$$inlined$map$1$2$1.result;
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            i = mappedInteractionSource$special$$inlined$map$1$2$1.label;
                            if (i != 0) {
                                ResultKt.throwOnFailure(obj3);
                                Interaction interaction5 = (Interaction) obj;
                                boolean z5 = interaction5 instanceof PressInteraction.Press;
                                MappedInteractionSource mappedInteractionSource = (MappedInteractionSource) this.$settings;
                                if (z5) {
                                    mappedInteractionSource.getClass();
                                    PressInteraction.Press press4 = new PressInteraction.Press(Offset.m284minusMKHz9U(((PressInteraction.Press) interaction5).pressPosition, mappedInteractionSource.delta));
                                    mappedInteractionSource.mappedPresses.put(interaction5, press4);
                                    interaction = press4;
                                } else if (interaction5 instanceof PressInteraction.Cancel) {
                                    PressInteraction.Cancel cancel = (PressInteraction.Cancel) interaction5;
                                    PressInteraction.Press press5 = (PressInteraction.Press) mappedInteractionSource.mappedPresses.remove(cancel.press);
                                    interaction = cancel;
                                    if (press5 != null) {
                                        interaction = new PressInteraction.Cancel(press5);
                                    }
                                } else {
                                    boolean z6 = interaction5 instanceof PressInteraction.Release;
                                    interaction = interaction5;
                                    if (z6) {
                                        PressInteraction.Release release = (PressInteraction.Release) interaction5;
                                        PressInteraction.Press press6 = (PressInteraction.Press) mappedInteractionSource.mappedPresses.remove(release.press);
                                        interaction = release;
                                        if (press6 != null) {
                                            interaction = new PressInteraction.Release(press6);
                                        }
                                    }
                                }
                                mappedInteractionSource$special$$inlined$map$1$2$1.label = 1;
                                if (((FlowCollector) this.$book).emit(interaction, mappedInteractionSource$special$$inlined$map$1$2$1) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else {
                                if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj3);
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    mappedInteractionSource$special$$inlined$map$1$2$1 = new MappedInteractionSource$special$$inlined$map$1$2$1(this, continuation);
                    Object obj32 = mappedInteractionSource$special$$inlined$map$1$2$1.result;
                    CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    i = mappedInteractionSource$special$$inlined$map$1$2$1.label;
                    if (i != 0) {
                    }
                    return Unit.INSTANCE;
                case OffsetKt.End /* 6 */:
                    Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) this.$book;
                    if (ref$BooleanRef.element) {
                        ref$BooleanRef.element = false;
                    } else {
                        ((Function1) this.$settings).invoke(obj);
                    }
                    return Unit.INSTANCE;
                case 7:
                    if (continuation instanceof FlowKt__LimitKt$drop$2$1$emit$1) {
                        flowKt__LimitKt$drop$2$1$emit$1 = (FlowKt__LimitKt$drop$2$1$emit$1) continuation;
                        int i5 = flowKt__LimitKt$drop$2$1$emit$1.label;
                        if ((i5 & Integer.MIN_VALUE) != 0) {
                            flowKt__LimitKt$drop$2$1$emit$1.label = i5 - Integer.MIN_VALUE;
                            Object obj4 = flowKt__LimitKt$drop$2$1$emit$1.result;
                            CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                            i2 = flowKt__LimitKt$drop$2$1$emit$1.label;
                            Unit unit2 = Unit.INSTANCE;
                            if (i2 != 0) {
                                ResultKt.throwOnFailure(obj4);
                                Ref$IntRef ref$IntRef2 = (Ref$IntRef) this.$book;
                                int i6 = ref$IntRef2.element;
                                if (i6 >= 1) {
                                    flowKt__LimitKt$drop$2$1$emit$1.label = 1;
                                    if (((FlowCollector) this.$settings).emit(obj, flowKt__LimitKt$drop$2$1$emit$1) == coroutineSingletons3) {
                                        return coroutineSingletons3;
                                    }
                                } else {
                                    ref$IntRef2.element = i6 + 1;
                                }
                            } else {
                                if (i2 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj4);
                            }
                            return unit2;
                        }
                    }
                    flowKt__LimitKt$drop$2$1$emit$1 = new FlowKt__LimitKt$drop$2$1$emit$1(this, continuation);
                    Object obj42 = flowKt__LimitKt$drop$2$1$emit$1.result;
                    CoroutineSingletons coroutineSingletons32 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    i2 = flowKt__LimitKt$drop$2$1$emit$1.label;
                    Unit unit22 = Unit.INSTANCE;
                    if (i2 != 0) {
                    }
                    return unit22;
                default:
                    if (continuation instanceof FlowKt__ReduceKt$first$$inlined$collectWhile$2$1) {
                        flowKt__ReduceKt$first$$inlined$collectWhile$2$1 = (FlowKt__ReduceKt$first$$inlined$collectWhile$2$1) continuation;
                        int i7 = flowKt__ReduceKt$first$$inlined$collectWhile$2$1.label;
                        if ((i7 & Integer.MIN_VALUE) != 0) {
                            flowKt__ReduceKt$first$$inlined$collectWhile$2$1.label = i7 - Integer.MIN_VALUE;
                            obj2 = flowKt__ReduceKt$first$$inlined$collectWhile$2$1.result;
                            CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                            i3 = flowKt__ReduceKt$first$$inlined$collectWhile$2$1.label;
                            if (i3 != 0) {
                                ResultKt.throwOnFailure(obj2);
                                flowKt__ReduceKt$first$$inlined$collectWhile$2$1.L$0 = this;
                                flowKt__ReduceKt$first$$inlined$collectWhile$2$1.L$1 = obj;
                                flowKt__ReduceKt$first$$inlined$collectWhile$2$1.label = 1;
                                obj2 = ((SuspendLambda) this.$book).invoke(obj, flowKt__ReduceKt$first$$inlined$collectWhile$2$1);
                                if (obj2 == coroutineSingletons4) {
                                    return coroutineSingletons4;
                                }
                            } else {
                                if (i3 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                obj = flowKt__ReduceKt$first$$inlined$collectWhile$2$1.L$1;
                                this = flowKt__ReduceKt$first$$inlined$collectWhile$2$1.L$0;
                                ResultKt.throwOnFailure(obj2);
                            }
                            if (((Boolean) obj2).booleanValue()) {
                                return Unit.INSTANCE;
                            }
                            ((Ref$ObjectRef) this.$settings).element = obj;
                            throw new AbortFlowException(this);
                        }
                    }
                    flowKt__ReduceKt$first$$inlined$collectWhile$2$1 = new FlowKt__ReduceKt$first$$inlined$collectWhile$2$1(this, continuation);
                    obj2 = flowKt__ReduceKt$first$$inlined$collectWhile$2$1.result;
                    CoroutineSingletons coroutineSingletons42 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    i3 = flowKt__ReduceKt$first$$inlined$collectWhile$2$1.label;
                    if (i3 != 0) {
                    }
                    if (((Boolean) obj2).booleanValue()) {
                    }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Function2 function2, Ref$ObjectRef ref$ObjectRef) {
            this.$r8$classId = 8;
            this.$book = (SuspendLambda) function2;
            this.$settings = ref$ObjectRef;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EQRouteMemory$start$4(EQRouteBook eQRouteBook, AppSettings appSettings, Continuation continuation) {
        super(2, continuation);
        this.$settings = appSettings;
        this.$book = eQRouteBook;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EQRouteMemory$start$4(this.$book, this.$settings, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EQRouteMemory$start$4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AppSettings appSettings = this.$settings;
            ConnectionPool snapshotFlow = AnchoredGroupPath.snapshotFlow(new DSPHomeViewKt$$ExternalSyntheticLambda21(appSettings, 2));
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$book, 0, appSettings);
            this.label = 1;
            Object collect = snapshotFlow.collect(new AnonymousClass2(new Ref$IntRef(), 7, anonymousClass2), this);
            if (collect != coroutineSingletons) {
                collect = unit;
            }
            if (collect == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return unit;
    }
}
