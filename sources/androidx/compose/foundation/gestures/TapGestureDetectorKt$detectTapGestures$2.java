package androidx.compose.foundation.gestures;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class TapGestureDetectorKt$detectTapGestures$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Function1 $onDoubleTap;
    public final /* synthetic */ Function1 $onLongPress;
    public final /* synthetic */ Function3 $onPress;
    public final /* synthetic */ Function1 $onTap;
    public final /* synthetic */ SuspendingPointerInputModifierNodeImpl $this_detectTapGestures;
    public /* synthetic */ Object L$0;
    public int label;

    /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
        public final /* synthetic */ CoroutineScope $$this$coroutineScope;
        public final /* synthetic */ Function1 $onDoubleTap;
        public final /* synthetic */ Function1 $onLongPress;
        public final /* synthetic */ Function3 $onPress;
        public final /* synthetic */ Function1 $onTap;
        public final /* synthetic */ PressGestureScopeImpl $pressScope;
        public long J$0;
        public /* synthetic */ Object L$0;
        public Object L$1;
        public Object L$2;
        public Ref$ObjectRef L$3;
        public int label;

        /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$1, reason: invalid class name and collision with other inner class name */
        public final class C00011 extends SuspendLambda implements Function2 {
            public final /* synthetic */ PressGestureScopeImpl $pressScope;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00011(PressGestureScopeImpl pressGestureScopeImpl, Continuation continuation) {
                super(2, continuation);
                this.$pressScope = pressGestureScopeImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C00011(this.$pressScope, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00011) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (this.$pressScope.reset(this) == coroutineSingletons) {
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

        /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$10, reason: invalid class name */
        public final class AnonymousClass10 extends SuspendLambda implements Function2 {
            public final /* synthetic */ PressGestureScopeImpl $pressScope;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass10(PressGestureScopeImpl pressGestureScopeImpl, Continuation continuation) {
                super(2, continuation);
                this.$pressScope = pressGestureScopeImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass10(this.$pressScope, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnonymousClass10 anonymousClass10 = (AnonymousClass10) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                anonymousClass10.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ResultKt.throwOnFailure(obj);
                PressGestureScopeImpl pressGestureScopeImpl = this.$pressScope;
                pressGestureScopeImpl.isReleased = true;
                pressGestureScopeImpl.mutex.unlock(null);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$2, reason: invalid class name */
        public final class AnonymousClass2 extends SuspendLambda implements Function2 {
            public final /* synthetic */ PointerInputChange $down;
            public final /* synthetic */ Function3 $onPress;
            public final /* synthetic */ PressGestureScopeImpl $pressScope;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(Function3 function3, PressGestureScopeImpl pressGestureScopeImpl, PointerInputChange pointerInputChange, Continuation continuation) {
                super(2, continuation);
                this.$onPress = function3;
                this.$pressScope = pressGestureScopeImpl;
                this.$down = pointerInputChange;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.$onPress, this.$pressScope, this.$down, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Offset offset = new Offset(this.$down.position);
                    this.label = 1;
                    if (this.$onPress.invoke(this.$pressScope, offset, this) == coroutineSingletons) {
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

        /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$3, reason: invalid class name */
        public final class AnonymousClass3 extends RestrictedSuspendLambda implements Function2 {
            public /* synthetic */ Object L$0;
            public int label;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(2, continuation);
                anonymousClass3.L$0 = obj;
                return anonymousClass3;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass3) create((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                    this.label = 1;
                    obj = TapGestureDetectorKt.waitForUpOrCancellation(pointerEventHandlerCoroutine, PointerEventPass.Main, this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return obj;
            }
        }

        /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$4, reason: invalid class name */
        public final class AnonymousClass4 extends SuspendLambda implements Function2 {
            public final /* synthetic */ PressGestureScopeImpl $pressScope;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(PressGestureScopeImpl pressGestureScopeImpl, Continuation continuation) {
                super(2, continuation);
                this.$pressScope = pressGestureScopeImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass4(this.$pressScope, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnonymousClass4 anonymousClass4 = (AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                anonymousClass4.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ResultKt.throwOnFailure(obj);
                PressGestureScopeImpl pressGestureScopeImpl = this.$pressScope;
                pressGestureScopeImpl.isCanceled = true;
                pressGestureScopeImpl.mutex.unlock(null);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$5, reason: invalid class name */
        public final class AnonymousClass5 extends SuspendLambda implements Function2 {
            public final /* synthetic */ PressGestureScopeImpl $pressScope;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(PressGestureScopeImpl pressGestureScopeImpl, Continuation continuation) {
                super(2, continuation);
                this.$pressScope = pressGestureScopeImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass5(this.$pressScope, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnonymousClass5 anonymousClass5 = (AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                anonymousClass5.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ResultKt.throwOnFailure(obj);
                PressGestureScopeImpl pressGestureScopeImpl = this.$pressScope;
                pressGestureScopeImpl.isReleased = true;
                pressGestureScopeImpl.mutex.unlock(null);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$6, reason: invalid class name */
        public final class AnonymousClass6 extends SuspendLambda implements Function2 {
            public final /* synthetic */ PressGestureScopeImpl $pressScope;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass6(PressGestureScopeImpl pressGestureScopeImpl, Continuation continuation) {
                super(2, continuation);
                this.$pressScope = pressGestureScopeImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass6(this.$pressScope, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnonymousClass6 anonymousClass6 = (AnonymousClass6) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                anonymousClass6.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ResultKt.throwOnFailure(obj);
                PressGestureScopeImpl pressGestureScopeImpl = this.$pressScope;
                pressGestureScopeImpl.isReleased = true;
                pressGestureScopeImpl.mutex.unlock(null);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$7, reason: invalid class name */
        public final class AnonymousClass7 extends SuspendLambda implements Function2 {
            public final /* synthetic */ PressGestureScopeImpl $pressScope;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass7(PressGestureScopeImpl pressGestureScopeImpl, Continuation continuation) {
                super(2, continuation);
                this.$pressScope = pressGestureScopeImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass7(this.$pressScope, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass7) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (this.$pressScope.reset(this) == coroutineSingletons) {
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

        /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$8, reason: invalid class name */
        public final class AnonymousClass8 extends SuspendLambda implements Function2 {
            public final /* synthetic */ Function3 $onPress;
            public final /* synthetic */ PressGestureScopeImpl $pressScope;
            public final /* synthetic */ PointerInputChange $secondDown;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass8(Function3 function3, PressGestureScopeImpl pressGestureScopeImpl, PointerInputChange pointerInputChange, Continuation continuation) {
                super(2, continuation);
                this.$onPress = function3;
                this.$pressScope = pressGestureScopeImpl;
                this.$secondDown = pointerInputChange;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass8(this.$onPress, this.$pressScope, this.$secondDown, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass8) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Offset offset = new Offset(this.$secondDown.position);
                    this.label = 1;
                    if (this.$onPress.invoke(this.$pressScope, offset, this) == coroutineSingletons) {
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

        /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9, reason: invalid class name */
        public final class AnonymousClass9 extends RestrictedSuspendLambda implements Function2 {
            public final /* synthetic */ CoroutineScope $$this$coroutineScope;
            public final /* synthetic */ Function1 $onDoubleTap;
            public final /* synthetic */ Function1 $onTap;
            public final /* synthetic */ PressGestureScopeImpl $pressScope;
            public final /* synthetic */ Ref$ObjectRef $upOrCancel;
            public /* synthetic */ Object L$0;
            public int label;

            /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9$1, reason: invalid class name and collision with other inner class name */
            public final class C00021 extends SuspendLambda implements Function2 {
                public final /* synthetic */ PressGestureScopeImpl $pressScope;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00021(PressGestureScopeImpl pressGestureScopeImpl, Continuation continuation) {
                    super(2, continuation);
                    this.$pressScope = pressGestureScopeImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C00021(this.$pressScope, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    C00021 c00021 = (C00021) create((CoroutineScope) obj, (Continuation) obj2);
                    Unit unit = Unit.INSTANCE;
                    c00021.invokeSuspend(unit);
                    return unit;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    ResultKt.throwOnFailure(obj);
                    PressGestureScopeImpl pressGestureScopeImpl = this.$pressScope;
                    pressGestureScopeImpl.isReleased = true;
                    pressGestureScopeImpl.mutex.unlock(null);
                    return Unit.INSTANCE;
                }
            }

            /* renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9$2, reason: invalid class name */
            public final class AnonymousClass2 extends SuspendLambda implements Function2 {
                public final /* synthetic */ PressGestureScopeImpl $pressScope;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(PressGestureScopeImpl pressGestureScopeImpl, Continuation continuation) {
                    super(2, continuation);
                    this.$pressScope = pressGestureScopeImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.$pressScope, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2);
                    Unit unit = Unit.INSTANCE;
                    anonymousClass2.invokeSuspend(unit);
                    return unit;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    ResultKt.throwOnFailure(obj);
                    PressGestureScopeImpl pressGestureScopeImpl = this.$pressScope;
                    pressGestureScopeImpl.isCanceled = true;
                    pressGestureScopeImpl.mutex.unlock(null);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass9(CoroutineScope coroutineScope, Function1 function1, Function1 function12, Ref$ObjectRef ref$ObjectRef, PressGestureScopeImpl pressGestureScopeImpl, Continuation continuation) {
                super(2, continuation);
                this.$$this$coroutineScope = coroutineScope;
                this.$onDoubleTap = function1;
                this.$onTap = function12;
                this.$upOrCancel = ref$ObjectRef;
                this.$pressScope = pressGestureScopeImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass9 anonymousClass9 = new AnonymousClass9(this.$$this$coroutineScope, this.$onDoubleTap, this.$onTap, this.$upOrCancel, this.$pressScope, continuation);
                anonymousClass9.L$0 = obj;
                return anonymousClass9;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass9) create((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                    this.label = 1;
                    obj = TapGestureDetectorKt.waitForUpOrCancellation(pointerEventHandlerCoroutine, PointerEventPass.Main, this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                PointerInputChange pointerInputChange = (PointerInputChange) obj;
                Unit unit = Unit.INSTANCE;
                PressGestureScopeImpl pressGestureScopeImpl = this.$pressScope;
                CoroutineScope coroutineScope = this.$$this$coroutineScope;
                if (pointerInputChange != null) {
                    pointerInputChange.consume();
                    JobKt.launch$default(coroutineScope, null, null, new C00021(pressGestureScopeImpl, null), 3);
                    this.$onDoubleTap.invoke(new Offset(pointerInputChange.position));
                    return unit;
                }
                JobKt.launch$default(coroutineScope, null, null, new AnonymousClass2(pressGestureScopeImpl, null), 3);
                Function1 function1 = this.$onTap;
                if (function1 == null) {
                    return null;
                }
                function1.invoke(new Offset(((PointerInputChange) this.$upOrCancel.element).position));
                return unit;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CoroutineScope coroutineScope, Function3 function3, Function1 function1, Function1 function12, Function1 function13, PressGestureScopeImpl pressGestureScopeImpl, Continuation continuation) {
            super(2, continuation);
            this.$$this$coroutineScope = coroutineScope;
            this.$onPress = function3;
            this.$onLongPress = function1;
            this.$onDoubleTap = function12;
            this.$onTap = function13;
            this.$pressScope = pressGestureScopeImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$coroutineScope, this.$onPress, this.$onLongPress, this.$onDoubleTap, this.$onTap, this.$pressScope, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x01de  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x01f0  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x020c A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0179  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x018b  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x0136  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x00ee A[Catch: PointerEventTimeoutCancellationException -> 0x00f7, TryCatch #1 {PointerEventTimeoutCancellationException -> 0x00f7, blocks: (B:59:0x00e8, B:61:0x00ee, B:64:0x00fb), top: B:58:0x00e8 }] */
        /* JADX WARN: Removed duplicated region for block: B:64:0x00fb A[Catch: PointerEventTimeoutCancellationException -> 0x00f7, TRY_LEAVE, TryCatch #1 {PointerEventTimeoutCancellationException -> 0x00f7, blocks: (B:59:0x00e8, B:61:0x00ee, B:64:0x00fb), top: B:58:0x00e8 }] */
        /* JADX WARN: Removed duplicated region for block: B:67:0x010b  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x0127 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:78:0x00af  */
        /* JADX WARN: Removed duplicated region for block: B:80:0x00b9  */
        /* JADX WARN: Removed duplicated region for block: B:85:0x00e4 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:86:0x00e5  */
        /* JADX WARN: Removed duplicated region for block: B:89:0x00c2  */
        /* JADX WARN: Type inference failed for: r2v35 */
        /* JADX WARN: Type inference failed for: r2v40, types: [kotlin.coroutines.AbstractCoroutineContextElement, kotlin.coroutines.Continuation, kotlinx.coroutines.CoroutineStart] */
        /* JADX WARN: Type inference failed for: r2v41 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine;
            Object awaitFirstDown;
            SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine2;
            PointerInputChange pointerInputChange;
            long longPressTimeoutMillis;
            Ref$ObjectRef ref$ObjectRef;
            Object withTimeout;
            SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine3;
            PointerInputChange pointerInputChange2;
            Ref$ObjectRef ref$ObjectRef2;
            SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine4;
            Object obj2;
            Object obj3;
            Object withTimeoutOrNull;
            SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine5;
            Ref$ObjectRef ref$ObjectRef3;
            long j;
            PointerInputChange pointerInputChange3;
            SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine6;
            CoroutineScope coroutineScope;
            Function1 function1;
            Function1 function12;
            Ref$ObjectRef ref$ObjectRef4;
            Ref$ObjectRef ref$ObjectRef5;
            SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine7;
            long j2;
            ?? r2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            PressGestureScopeImpl pressGestureScopeImpl = this.$pressScope;
            CoroutineScope coroutineScope2 = this.$$this$coroutineScope;
            Function3 function3 = this.$onPress;
            Function1 function13 = this.$onTap;
            Function1 function14 = this.$onLongPress;
            switch (i) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    ResultKt.throwOnFailure(obj);
                    pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                    this.L$0 = pointerEventHandlerCoroutine;
                    this.label = 1;
                    awaitFirstDown = TapGestureDetectorKt.awaitFirstDown(pointerEventHandlerCoroutine, (r3 & 1) != 0, PointerEventPass.Main, this);
                    if (awaitFirstDown == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine;
                    pointerInputChange = (PointerInputChange) awaitFirstDown;
                    pointerInputChange.consume();
                    JobKt.launch$default(coroutineScope2, null, null, new C00011(pressGestureScopeImpl, null), 3);
                    if (function3 != TapGestureDetectorKt.NoPressGesture) {
                        JobKt.launch$default(coroutineScope2, null, null, new AnonymousClass2(function3, pressGestureScopeImpl, pointerInputChange, null), 3);
                    }
                    longPressTimeoutMillis = function14 == null ? pointerEventHandlerCoroutine2.getViewConfiguration().getLongPressTimeoutMillis() : 4611686018427387903L;
                    ref$ObjectRef = new Ref$ObjectRef();
                    try {
                        AnonymousClass3 anonymousClass3 = new AnonymousClass3(2, null);
                        this.L$0 = pointerEventHandlerCoroutine2;
                        this.L$1 = pointerInputChange;
                        this.L$2 = ref$ObjectRef;
                        this.L$3 = ref$ObjectRef;
                        this.J$0 = longPressTimeoutMillis;
                        this.label = 2;
                        withTimeout = pointerEventHandlerCoroutine2.withTimeout(longPressTimeoutMillis, anonymousClass3, this);
                    } catch (PointerEventTimeoutCancellationException unused) {
                        pointerEventHandlerCoroutine4 = pointerEventHandlerCoroutine2;
                        if (function14 != null) {
                        }
                        this.L$0 = pointerEventHandlerCoroutine4;
                        this.L$1 = ref$ObjectRef;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.J$0 = longPressTimeoutMillis;
                        this.label = 3;
                        if (TapGestureDetectorKt.access$consumeUntilUp(pointerEventHandlerCoroutine4, this) == coroutineSingletons) {
                        }
                        JobKt.launch$default(coroutineScope2, null, null, new AnonymousClass6(pressGestureScopeImpl, null), 3);
                        ref$ObjectRef2 = ref$ObjectRef;
                        pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine4;
                        obj3 = ref$ObjectRef2.element;
                        if (obj3 != null) {
                        }
                        return Unit.INSTANCE;
                    }
                    if (withTimeout != coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine2;
                    pointerInputChange2 = pointerInputChange;
                    ref$ObjectRef2 = ref$ObjectRef;
                    try {
                        ref$ObjectRef.element = withTimeout;
                        obj2 = ref$ObjectRef2.element;
                        if (obj2 != null) {
                            JobKt.launch$default(coroutineScope2, null, null, new AnonymousClass4(pressGestureScopeImpl, null), 3);
                        } else {
                            ((PointerInputChange) obj2).consume();
                            JobKt.launch$default(coroutineScope2, null, null, new AnonymousClass5(pressGestureScopeImpl, null), 3);
                        }
                    } catch (PointerEventTimeoutCancellationException unused2) {
                        ref$ObjectRef = ref$ObjectRef2;
                        pointerInputChange = pointerInputChange2;
                        pointerEventHandlerCoroutine4 = pointerEventHandlerCoroutine3;
                        if (function14 != null) {
                        }
                        this.L$0 = pointerEventHandlerCoroutine4;
                        this.L$1 = ref$ObjectRef;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.J$0 = longPressTimeoutMillis;
                        this.label = 3;
                        if (TapGestureDetectorKt.access$consumeUntilUp(pointerEventHandlerCoroutine4, this) == coroutineSingletons) {
                        }
                        JobKt.launch$default(coroutineScope2, null, null, new AnonymousClass6(pressGestureScopeImpl, null), 3);
                        ref$ObjectRef2 = ref$ObjectRef;
                        pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine4;
                        obj3 = ref$ObjectRef2.element;
                        if (obj3 != null) {
                        }
                        return Unit.INSTANCE;
                    }
                    obj3 = ref$ObjectRef2.element;
                    if (obj3 != null) {
                        if (this.$onDoubleTap != null) {
                            this.L$0 = pointerEventHandlerCoroutine3;
                            this.L$1 = ref$ObjectRef2;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.J$0 = longPressTimeoutMillis;
                            this.label = 4;
                            DraggableKt$NoOpOnDragStarted$1 draggableKt$NoOpOnDragStarted$1 = TapGestureDetectorKt.NoPressGesture;
                            long j3 = longPressTimeoutMillis;
                            withTimeoutOrNull = pointerEventHandlerCoroutine3.withTimeoutOrNull(pointerEventHandlerCoroutine3.getViewConfiguration().getDoubleTapTimeoutMillis(), new TapGestureDetectorKt$awaitSecondDown$2((PointerInputChange) obj3, null), this);
                            if (withTimeoutOrNull == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            pointerEventHandlerCoroutine5 = pointerEventHandlerCoroutine3;
                            ref$ObjectRef3 = ref$ObjectRef2;
                            j = j3;
                            pointerInputChange3 = (PointerInputChange) withTimeoutOrNull;
                            if (pointerInputChange3 == null) {
                                JobKt.launch$default(coroutineScope2, null, null, new AnonymousClass7(pressGestureScopeImpl, null), 3);
                                if (function3 != TapGestureDetectorKt.NoPressGesture) {
                                    JobKt.launch$default(coroutineScope2, null, null, new AnonymousClass8(function3, pressGestureScopeImpl, pointerInputChange3, null), 3);
                                }
                                try {
                                    function1 = function13;
                                    function12 = function14;
                                    j2 = j;
                                    pointerEventHandlerCoroutine6 = pointerEventHandlerCoroutine5;
                                    coroutineScope = coroutineScope2;
                                    ref$ObjectRef4 = ref$ObjectRef3;
                                } catch (PointerEventTimeoutCancellationException unused3) {
                                    pointerEventHandlerCoroutine6 = pointerEventHandlerCoroutine5;
                                    coroutineScope = coroutineScope2;
                                    function1 = function13;
                                    function12 = function14;
                                    ref$ObjectRef4 = ref$ObjectRef3;
                                }
                                try {
                                    AnonymousClass9 anonymousClass9 = new AnonymousClass9(this.$$this$coroutineScope, this.$onDoubleTap, this.$onTap, ref$ObjectRef3, pressGestureScopeImpl, null);
                                    this.L$0 = pointerEventHandlerCoroutine6;
                                    this.L$1 = ref$ObjectRef4;
                                    this.L$2 = pointerInputChange3;
                                    this.label = 5;
                                    if (pointerEventHandlerCoroutine6.withTimeout(j2, anonymousClass9, this) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                } catch (PointerEventTimeoutCancellationException unused4) {
                                    ref$ObjectRef5 = ref$ObjectRef4;
                                    pointerEventHandlerCoroutine7 = pointerEventHandlerCoroutine6;
                                    if (function1 != null) {
                                    }
                                    if (function12 != null) {
                                    }
                                    r2 = 0;
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.label = 6;
                                    if (TapGestureDetectorKt.access$consumeUntilUp(pointerEventHandlerCoroutine7, this) == coroutineSingletons) {
                                    }
                                    JobKt.launch$default(coroutineScope, r2, r2, new AnonymousClass10(pressGestureScopeImpl, r2), 3);
                                    return Unit.INSTANCE;
                                }
                            } else if (function13 != null) {
                                function13.invoke(new Offset(((PointerInputChange) ref$ObjectRef3.element).position));
                            }
                        } else if (function13 != null) {
                            function13.invoke(new Offset(((PointerInputChange) obj3).position));
                        }
                    }
                    return Unit.INSTANCE;
                case 1:
                    pointerEventHandlerCoroutine = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    awaitFirstDown = obj;
                    pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine;
                    pointerInputChange = (PointerInputChange) awaitFirstDown;
                    pointerInputChange.consume();
                    JobKt.launch$default(coroutineScope2, null, null, new C00011(pressGestureScopeImpl, null), 3);
                    if (function3 != TapGestureDetectorKt.NoPressGesture) {
                    }
                    if (function14 == null) {
                    }
                    ref$ObjectRef = new Ref$ObjectRef();
                    AnonymousClass3 anonymousClass32 = new AnonymousClass3(2, null);
                    this.L$0 = pointerEventHandlerCoroutine2;
                    this.L$1 = pointerInputChange;
                    this.L$2 = ref$ObjectRef;
                    this.L$3 = ref$ObjectRef;
                    this.J$0 = longPressTimeoutMillis;
                    this.label = 2;
                    withTimeout = pointerEventHandlerCoroutine2.withTimeout(longPressTimeoutMillis, anonymousClass32, this);
                    if (withTimeout != coroutineSingletons) {
                    }
                    break;
                case 2:
                    longPressTimeoutMillis = this.J$0;
                    ref$ObjectRef = this.L$3;
                    Ref$ObjectRef ref$ObjectRef6 = (Ref$ObjectRef) this.L$2;
                    pointerInputChange = (PointerInputChange) this.L$1;
                    pointerEventHandlerCoroutine2 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine2;
                        pointerInputChange2 = pointerInputChange;
                        ref$ObjectRef2 = ref$ObjectRef6;
                        withTimeout = obj;
                        ref$ObjectRef.element = withTimeout;
                        obj2 = ref$ObjectRef2.element;
                        if (obj2 != null) {
                        }
                    } catch (PointerEventTimeoutCancellationException unused5) {
                        ref$ObjectRef = ref$ObjectRef6;
                        pointerEventHandlerCoroutine4 = pointerEventHandlerCoroutine2;
                        if (function14 != null) {
                            function14.invoke(new Offset(pointerInputChange.position));
                        }
                        this.L$0 = pointerEventHandlerCoroutine4;
                        this.L$1 = ref$ObjectRef;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.J$0 = longPressTimeoutMillis;
                        this.label = 3;
                        if (TapGestureDetectorKt.access$consumeUntilUp(pointerEventHandlerCoroutine4, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        JobKt.launch$default(coroutineScope2, null, null, new AnonymousClass6(pressGestureScopeImpl, null), 3);
                        ref$ObjectRef2 = ref$ObjectRef;
                        pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine4;
                        obj3 = ref$ObjectRef2.element;
                        if (obj3 != null) {
                        }
                        return Unit.INSTANCE;
                    }
                    obj3 = ref$ObjectRef2.element;
                    if (obj3 != null) {
                    }
                    return Unit.INSTANCE;
                case 3:
                    longPressTimeoutMillis = this.J$0;
                    ref$ObjectRef = (Ref$ObjectRef) this.L$1;
                    pointerEventHandlerCoroutine4 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    JobKt.launch$default(coroutineScope2, null, null, new AnonymousClass6(pressGestureScopeImpl, null), 3);
                    ref$ObjectRef2 = ref$ObjectRef;
                    pointerEventHandlerCoroutine3 = pointerEventHandlerCoroutine4;
                    obj3 = ref$ObjectRef2.element;
                    if (obj3 != null) {
                    }
                    return Unit.INSTANCE;
                case 4:
                    long j4 = this.J$0;
                    Ref$ObjectRef ref$ObjectRef7 = (Ref$ObjectRef) this.L$1;
                    SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine8 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    ref$ObjectRef3 = ref$ObjectRef7;
                    pointerEventHandlerCoroutine5 = pointerEventHandlerCoroutine8;
                    withTimeoutOrNull = obj;
                    j = j4;
                    pointerInputChange3 = (PointerInputChange) withTimeoutOrNull;
                    if (pointerInputChange3 == null) {
                    }
                    return Unit.INSTANCE;
                case OffsetKt.Right /* 5 */:
                    pointerInputChange3 = (PointerInputChange) this.L$2;
                    ref$ObjectRef5 = (Ref$ObjectRef) this.L$1;
                    pointerEventHandlerCoroutine7 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (PointerEventTimeoutCancellationException unused6) {
                        coroutineScope = coroutineScope2;
                        function1 = function13;
                        function12 = function14;
                        if (function1 != null) {
                            function1.invoke(new Offset(((PointerInputChange) ref$ObjectRef5.element).position));
                        }
                        if (function12 != null) {
                            function12.invoke(new Offset(pointerInputChange3.position));
                        }
                        r2 = 0;
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 6;
                        if (TapGestureDetectorKt.access$consumeUntilUp(pointerEventHandlerCoroutine7, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        JobKt.launch$default(coroutineScope, r2, r2, new AnonymousClass10(pressGestureScopeImpl, r2), 3);
                        return Unit.INSTANCE;
                    }
                    return Unit.INSTANCE;
                case OffsetKt.End /* 6 */:
                    ResultKt.throwOnFailure(obj);
                    coroutineScope = coroutineScope2;
                    r2 = 0;
                    JobKt.launch$default(coroutineScope, r2, r2, new AnonymousClass10(pressGestureScopeImpl, r2), 3);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TapGestureDetectorKt$detectTapGestures$2(SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl, Function3 function3, Function1 function1, Function1 function12, Function1 function13, Continuation continuation) {
        super(2, continuation);
        this.$this_detectTapGestures = suspendingPointerInputModifierNodeImpl;
        this.$onPress = function3;
        this.$onLongPress = function1;
        this.$onDoubleTap = function12;
        this.$onTap = function13;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TapGestureDetectorKt$detectTapGestures$2 tapGestureDetectorKt$detectTapGestures$2 = new TapGestureDetectorKt$detectTapGestures$2(this.$this_detectTapGestures, this.$onPress, this.$onLongPress, this.$onDoubleTap, this.$onTap, continuation);
        tapGestureDetectorKt$detectTapGestures$2.L$0 = obj;
        return tapGestureDetectorKt$detectTapGestures$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TapGestureDetectorKt$detectTapGestures$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = this.$this_detectTapGestures;
            PressGestureScopeImpl pressGestureScopeImpl = new PressGestureScopeImpl(suspendingPointerInputModifierNodeImpl);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(coroutineScope, this.$onPress, this.$onLongPress, this.$onDoubleTap, this.$onTap, pressGestureScopeImpl, null);
            this.label = 1;
            if (ScrollableKt.awaitEachGesture(suspendingPointerInputModifierNodeImpl, anonymousClass1, this) == coroutineSingletons) {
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
