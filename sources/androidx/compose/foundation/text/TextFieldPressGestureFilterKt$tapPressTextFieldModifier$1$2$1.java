package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.DraggableKt$NoOpOnDragStarted$1;
import androidx.compose.foundation.gestures.DraggableKt$rememberDraggableState$1$1;
import androidx.compose.foundation.gestures.PressGestureScopeImpl;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ MutableInteractionSourceImpl $interactionSource;
    public final /* synthetic */ MutableState $onTapState;
    public final /* synthetic */ MutableState $pressedInteraction;
    public final /* synthetic */ ContextScope $scope;
    public /* synthetic */ Object L$0;
    public int label;

    /* renamed from: androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function3 {
        public final /* synthetic */ MutableInteractionSourceImpl $interactionSource;
        public final /* synthetic */ MutableState $pressedInteraction;
        public final /* synthetic */ ContextScope $scope;
        public /* synthetic */ long J$0;
        public /* synthetic */ PressGestureScopeImpl L$0;
        public int label;

        /* renamed from: androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$1, reason: invalid class name and collision with other inner class name */
        public final class C00061 extends SuspendLambda implements Function2 {
            public final /* synthetic */ MutableInteractionSourceImpl $interactionSource;
            public final /* synthetic */ long $it;
            public final /* synthetic */ MutableState $pressedInteraction;
            public Object L$0;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00061(MutableState mutableState, long j, MutableInteractionSourceImpl mutableInteractionSourceImpl, Continuation continuation) {
                super(2, continuation);
                this.$pressedInteraction = mutableState;
                this.$it = j;
                this.$interactionSource = mutableInteractionSourceImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C00061(this.$pressedInteraction, this.$it, this.$interactionSource, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00061) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                MutableState mutableState;
                PressInteraction.Press press;
                PressInteraction.Press press2;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                MutableInteractionSourceImpl mutableInteractionSourceImpl = this.$interactionSource;
                MutableState mutableState2 = this.$pressedInteraction;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    PressInteraction.Press press3 = (PressInteraction.Press) mutableState2.getValue();
                    if (press3 != null) {
                        PressInteraction.Cancel cancel = new PressInteraction.Cancel(press3);
                        if (mutableInteractionSourceImpl != null) {
                            this.L$0 = mutableState2;
                            this.label = 1;
                            if (mutableInteractionSourceImpl.emit(cancel, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        }
                        mutableState = mutableState2;
                    }
                    press = new PressInteraction.Press(this.$it);
                    if (mutableInteractionSourceImpl != null) {
                        this.L$0 = press;
                        this.label = 2;
                        if (mutableInteractionSourceImpl.emit(press, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        press2 = press;
                        press = press2;
                    }
                    mutableState2.setValue(press);
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    press2 = (PressInteraction.Press) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    press = press2;
                    mutableState2.setValue(press);
                    return Unit.INSTANCE;
                }
                mutableState = (MutableState) this.L$0;
                ResultKt.throwOnFailure(obj);
                mutableState.setValue(null);
                press = new PressInteraction.Press(this.$it);
                if (mutableInteractionSourceImpl != null) {
                }
                mutableState2.setValue(press);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$2, reason: invalid class name */
        public final class AnonymousClass2 extends SuspendLambda implements Function2 {
            public final /* synthetic */ MutableInteractionSourceImpl $interactionSource;
            public final /* synthetic */ MutableState $pressedInteraction;
            public final /* synthetic */ boolean $success;
            public MutableState L$0;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(MutableState mutableState, boolean z, MutableInteractionSourceImpl mutableInteractionSourceImpl, Continuation continuation) {
                super(2, continuation);
                this.$pressedInteraction = mutableState;
                this.$success = z;
                this.$interactionSource = mutableInteractionSourceImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.$pressedInteraction, this.$success, this.$interactionSource, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                MutableState mutableState;
                MutableState mutableState2;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    mutableState = this.$pressedInteraction;
                    PressInteraction.Press press = (PressInteraction.Press) mutableState.getValue();
                    if (press != null) {
                        Interaction release = this.$success ? new PressInteraction.Release(press) : new PressInteraction.Cancel(press);
                        MutableInteractionSourceImpl mutableInteractionSourceImpl = this.$interactionSource;
                        if (mutableInteractionSourceImpl != null) {
                            this.L$0 = mutableState;
                            this.label = 1;
                            if (mutableInteractionSourceImpl.emit(release, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            mutableState2 = mutableState;
                        }
                        mutableState.setValue(null);
                    }
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutableState2 = this.L$0;
                ResultKt.throwOnFailure(obj);
                mutableState = mutableState2;
                mutableState.setValue(null);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ContextScope contextScope, MutableState mutableState, MutableInteractionSourceImpl mutableInteractionSourceImpl, Continuation continuation) {
            super(3, continuation);
            this.$scope = contextScope;
            this.$pressedInteraction = mutableState;
            this.$interactionSource = mutableInteractionSourceImpl;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            long j = ((Offset) obj2).packedValue;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$scope, this.$pressedInteraction, this.$interactionSource, (Continuation) obj3);
            anonymousClass1.L$0 = (PressGestureScopeImpl) obj;
            anonymousClass1.J$0 = j;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            ContextScope contextScope = this.$scope;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PressGestureScopeImpl pressGestureScopeImpl = this.L$0;
                JobKt.launch$default(contextScope, null, null, new C00061(this.$pressedInteraction, this.J$0, this.$interactionSource, null), 3);
                this.label = 1;
                obj = pressGestureScopeImpl.tryAwaitRelease(this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            JobKt.launch$default(contextScope, null, null, new AnonymousClass2(this.$pressedInteraction, ((Boolean) obj).booleanValue(), this.$interactionSource, null), 3);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1(ContextScope contextScope, MutableState mutableState, MutableInteractionSourceImpl mutableInteractionSourceImpl, MutableState mutableState2, Continuation continuation) {
        super(2, continuation);
        this.$scope = contextScope;
        this.$pressedInteraction = mutableState;
        this.$interactionSource = mutableInteractionSourceImpl;
        this.$onTapState = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1 textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1 = new TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1(this.$scope, this.$pressedInteraction, this.$interactionSource, this.$onTapState, continuation);
        textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1.L$0 = obj;
        return textFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1) create((SuspendingPointerInputModifierNodeImpl) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = (SuspendingPointerInputModifierNodeImpl) this.L$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$scope, this.$pressedInteraction, this.$interactionSource, null);
            DraggableKt$rememberDraggableState$1$1 draggableKt$rememberDraggableState$1$1 = new DraggableKt$rememberDraggableState$1$1(this.$onTapState, 2);
            this.label = 1;
            DraggableKt$NoOpOnDragStarted$1 draggableKt$NoOpOnDragStarted$1 = TapGestureDetectorKt.NoPressGesture;
            Object coroutineScope = JobKt.coroutineScope(new TapGestureDetectorKt$detectTapAndPress$2(suspendingPointerInputModifierNodeImpl, anonymousClass1, draggableKt$rememberDraggableState$1$1, new PressGestureScopeImpl(suspendingPointerInputModifierNodeImpl), null), this);
            if (coroutineScope != coroutineSingletons) {
                coroutineScope = unit;
            }
            if (coroutineScope == coroutineSingletons) {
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
