package com.sonora.player.ui.browse;

import androidx.compose.foundation.DefaultDebugIndication;
import androidx.compose.foundation.MutationInterruptedException;
import androidx.compose.foundation.interaction.FocusInteraction$Focus;
import androidx.compose.foundation.interaction.FocusInteraction$Unfocus;
import androidx.compose.foundation.interaction.HoverInteraction$Enter;
import androidx.compose.foundation.interaction.HoverInteraction$Exit;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.node.Snake;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.TextInputService;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda0;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1$2;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1$emit$1;
import okhttp3.ConnectionPool;

/* loaded from: classes.dex */
public final class RootViewKt$RootView$4$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ MutableState $askedAboutDuplicates$delegate;
    public final /* synthetic */ MediaLibrary $library;
    public final /* synthetic */ MutableState $showDuplicateReview$delegate;
    public final /* synthetic */ PlayerTransition $transition;
    public int label;

    /* renamed from: com.sonora.player.ui.browse.RootViewKt$RootView$4$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public final /* synthetic */ Object $askedAboutDuplicates$delegate;
        public final /* synthetic */ Object $library;
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object $showDuplicateReview$delegate;
        public final /* synthetic */ Object $transition;

        public /* synthetic */ AnonymousClass2(Object obj, Object obj2, Object obj3, Object obj4, int i) {
            this.$r8$classId = i;
            this.$library = obj;
            this.$transition = obj2;
            this.$askedAboutDuplicates$delegate = obj3;
            this.$showDuplicateReview$delegate = obj4;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0030  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(Object obj, Continuation continuation) {
            ChannelFlowTransformLatest$flowCollect$3$1$emit$1 channelFlowTransformLatest$flowCollect$3$1$emit$1;
            int i;
            boolean z = true;
            Object obj2 = this.$showDuplicateReview$delegate;
            Object obj3 = this.$transition;
            Object obj4 = this.$askedAboutDuplicates$delegate;
            Unit unit = Unit.INSTANCE;
            Object obj5 = this.$library;
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    List list = RootViewKt.tabs;
                    MutableState mutableState = (MutableState) obj4;
                    if (!((Boolean) mutableState.getValue()).booleanValue()) {
                        MutableState mutableState2 = (MutableState) obj2;
                        if (!((Boolean) mutableState2.getValue()).booleanValue()) {
                            MediaLibrary mediaLibrary = (MediaLibrary) obj5;
                            if (!mediaLibrary.getDuplicateQuestions().isEmpty() && !((PlayerTransition) obj3).isShown() && !mediaLibrary.isScanning()) {
                                Boolean bool = Boolean.TRUE;
                                mutableState.setValue(bool);
                                mutableState2.setValue(bool);
                            }
                        }
                    }
                    return unit;
                case 1:
                    Interaction interaction = (Interaction) obj;
                    Ref$IntRef ref$IntRef = (Ref$IntRef) obj4;
                    Ref$IntRef ref$IntRef2 = (Ref$IntRef) obj3;
                    Ref$IntRef ref$IntRef3 = (Ref$IntRef) obj5;
                    if (interaction instanceof PressInteraction.Press) {
                        ref$IntRef3.element++;
                    } else if (interaction instanceof PressInteraction.Release) {
                        ref$IntRef3.element--;
                    } else if (interaction instanceof PressInteraction.Cancel) {
                        ref$IntRef3.element--;
                    } else if (interaction instanceof HoverInteraction$Enter) {
                        ref$IntRef2.element++;
                    } else if (interaction instanceof HoverInteraction$Exit) {
                        ref$IntRef2.element--;
                    } else if (interaction instanceof FocusInteraction$Focus) {
                        ref$IntRef.element++;
                    } else if (interaction instanceof FocusInteraction$Unfocus) {
                        ref$IntRef.element--;
                    }
                    boolean z2 = false;
                    boolean z3 = ref$IntRef3.element > 0;
                    boolean z4 = ref$IntRef2.element > 0;
                    boolean z5 = ref$IntRef.element > 0;
                    DefaultDebugIndication.DefaultDebugIndicationInstance defaultDebugIndicationInstance = (DefaultDebugIndication.DefaultDebugIndicationInstance) obj2;
                    if (defaultDebugIndicationInstance.isPressed != z3) {
                        defaultDebugIndicationInstance.isPressed = z3;
                        z2 = true;
                    }
                    if (defaultDebugIndicationInstance.isHovered != z4) {
                        defaultDebugIndicationInstance.isHovered = z4;
                        z2 = true;
                    }
                    if (defaultDebugIndicationInstance.isFocused != z5) {
                        defaultDebugIndicationInstance.isFocused = z5;
                    } else {
                        z = z2;
                    }
                    if (z) {
                        Snake.invalidateDraw(defaultDebugIndicationInstance);
                    }
                    return unit;
                case 2:
                    LegacyTextFieldState legacyTextFieldState = (LegacyTextFieldState) obj5;
                    if (((Boolean) obj).booleanValue() && legacyTextFieldState.getHasFocus()) {
                        TextFieldSelectionManager textFieldSelectionManager = (TextFieldSelectionManager) obj4;
                        BasicTextKt.access$startInputSession((TextInputService) obj3, legacyTextFieldState, textFieldSelectionManager.getValue$foundation_release(), (ImeOptions) obj2, textFieldSelectionManager.offsetMapping);
                    } else {
                        BasicTextKt.access$endInputSession(legacyTextFieldState);
                    }
                    return unit;
                default:
                    if (continuation instanceof ChannelFlowTransformLatest$flowCollect$3$1$emit$1) {
                        channelFlowTransformLatest$flowCollect$3$1$emit$1 = (ChannelFlowTransformLatest$flowCollect$3$1$emit$1) continuation;
                        int i2 = channelFlowTransformLatest$flowCollect$3$1$emit$1.label;
                        if ((i2 & Integer.MIN_VALUE) != 0) {
                            channelFlowTransformLatest$flowCollect$3$1$emit$1.label = i2 - Integer.MIN_VALUE;
                            Object obj6 = channelFlowTransformLatest$flowCollect$3$1$emit$1.result;
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            i = channelFlowTransformLatest$flowCollect$3$1$emit$1.label;
                            if (i != 0) {
                                ResultKt.throwOnFailure(obj6);
                                Job job = (Job) ((Ref$ObjectRef) obj5).element;
                                if (job != null) {
                                    job.cancel(new MutationInterruptedException("Child of the scoped flow was cancelled", 5));
                                    channelFlowTransformLatest$flowCollect$3$1$emit$1.L$0 = this;
                                    channelFlowTransformLatest$flowCollect$3$1$emit$1.L$1 = obj;
                                    channelFlowTransformLatest$flowCollect$3$1$emit$1.label = 1;
                                    if (job.join(channelFlowTransformLatest$flowCollect$3$1$emit$1) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                }
                            } else {
                                if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                obj = channelFlowTransformLatest$flowCollect$3$1$emit$1.L$1;
                                this = channelFlowTransformLatest$flowCollect$3$1$emit$1.L$0;
                                ResultKt.throwOnFailure(obj6);
                            }
                            ((Ref$ObjectRef) this.$library).element = JobKt.launch$default((CoroutineScope) this.$transition, null, CoroutineStart.UNDISPATCHED, new ChannelFlowTransformLatest$flowCollect$3$1$2((ChannelFlowTransformLatest) this.$askedAboutDuplicates$delegate, (FlowCollector) this.$showDuplicateReview$delegate, obj, null), 1);
                            return unit;
                        }
                    }
                    channelFlowTransformLatest$flowCollect$3$1$emit$1 = new ChannelFlowTransformLatest$flowCollect$3$1$emit$1(this, continuation);
                    Object obj62 = channelFlowTransformLatest$flowCollect$3$1$emit$1.result;
                    CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    i = channelFlowTransformLatest$flowCollect$3$1$emit$1.label;
                    if (i != 0) {
                    }
                    ((Ref$ObjectRef) this.$library).element = JobKt.launch$default((CoroutineScope) this.$transition, null, CoroutineStart.UNDISPATCHED, new ChannelFlowTransformLatest$flowCollect$3$1$2((ChannelFlowTransformLatest) this.$askedAboutDuplicates$delegate, (FlowCollector) this.$showDuplicateReview$delegate, obj, null), 1);
                    return unit;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RootViewKt$RootView$4$1(MediaLibrary mediaLibrary, PlayerTransition playerTransition, MutableState mutableState, MutableState mutableState2, Continuation continuation) {
        super(2, continuation);
        this.$library = mediaLibrary;
        this.$transition = playerTransition;
        this.$askedAboutDuplicates$delegate = mutableState;
        this.$showDuplicateReview$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new RootViewKt$RootView$4$1(this.$library, this.$transition, this.$askedAboutDuplicates$delegate, this.$showDuplicateReview$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RootViewKt$RootView$4$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MediaLibrary mediaLibrary = this.$library;
            PlayerTransition playerTransition = this.$transition;
            ConnectionPool snapshotFlow = AnchoredGroupPath.snapshotFlow(new MenusKt$$ExternalSyntheticLambda0(mediaLibrary, 14, playerTransition));
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(mediaLibrary, playerTransition, this.$askedAboutDuplicates$delegate, this.$showDuplicateReview$delegate, 0);
            this.label = 1;
            if (snapshotFlow.collect(anonymousClass2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
