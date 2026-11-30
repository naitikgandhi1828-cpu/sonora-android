package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.foundation.layout.OffsetKt;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.BufferedChannel;

/* loaded from: classes.dex */
public final class DragGestureNode$startListeningForEvents$1 extends SuspendLambda implements Function2 {
    public /* synthetic */ Object L$0;
    public Ref$ObjectRef L$1;
    public Ref$ObjectRef L$2;
    public int label;
    public final /* synthetic */ DragGestureNode this$0;

    /* renamed from: androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ Ref$ObjectRef $event;
        public /* synthetic */ Object L$0;
        public Ref$ObjectRef L$1;
        public int label;
        public final /* synthetic */ DragGestureNode this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref$ObjectRef ref$ObjectRef, DragGestureNode dragGestureNode, Continuation continuation) {
            super(2, continuation);
            this.$event = ref$ObjectRef;
            this.this$0 = dragGestureNode;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$event, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((Function1) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0041 -> B:6:0x0053). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x004d -> B:5:0x0050). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Function1 function1;
            Object obj2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                function1 = (Function1) this.L$0;
                r1 = this.$event;
                obj2 = r1.element;
                if (obj2 instanceof DragEvent.DragStopped) {
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ref$ObjectRef ref$ObjectRef = this.L$1;
            function1 = (Function1) this.L$0;
            ResultKt.throwOnFailure(obj);
            DragEvent dragEvent = (DragEvent) obj;
            ref$ObjectRef.element = dragEvent;
            ref$ObjectRef = this.$event;
            obj2 = ref$ObjectRef.element;
            if (!(obj2 instanceof DragEvent.DragStopped) || (obj2 instanceof DragEvent.DragCancelled)) {
                return Unit.INSTANCE;
            }
            dragEvent = null;
            DragEvent.DragDelta dragDelta = obj2 instanceof DragEvent.DragDelta ? (DragEvent.DragDelta) obj2 : null;
            if (dragDelta != null) {
                function1.invoke(dragDelta);
            }
            BufferedChannel bufferedChannel = this.this$0.channel;
            if (bufferedChannel != null) {
                this.L$0 = function1;
                this.L$1 = ref$ObjectRef;
                this.label = 1;
                obj = bufferedChannel.receive(this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
                DragEvent dragEvent2 = (DragEvent) obj;
            }
            ref$ObjectRef.element = dragEvent2;
            ref$ObjectRef = this.$event;
            obj2 = ref$ObjectRef.element;
            if (obj2 instanceof DragEvent.DragStopped) {
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragGestureNode$startListeningForEvents$1(DragGestureNode dragGestureNode, Continuation continuation) {
        super(2, continuation);
        this.this$0 = dragGestureNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DragGestureNode$startListeningForEvents$1 dragGestureNode$startListeningForEvents$1 = new DragGestureNode$startListeningForEvents$1(this.this$0, continuation);
        dragGestureNode$startListeningForEvents$1.L$0 = obj;
        return dragGestureNode$startListeningForEvents$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DragGestureNode$startListeningForEvents$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:22|23|(1:42)|25|26|27|(2:32|(2:34|(1:36)))(2:29|(1:31))) */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c5, code lost:
    
        r1 = r5;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b0 A[Catch: CancellationException -> 0x00c5, TryCatch #1 {CancellationException -> 0x00c5, blocks: (B:27:0x00aa, B:29:0x00b0, B:32:0x00c7, B:34:0x00cb), top: B:26:0x00aa }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c7 A[Catch: CancellationException -> 0x00c5, TryCatch #1 {CancellationException -> 0x00c5, blocks: (B:27:0x00aa, B:29:0x00b0, B:32:0x00c7, B:34:0x00cb), top: B:26:0x00aa }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e7  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0081 -> B:8:0x0056). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00c2 -> B:8:0x0056). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00c9 -> B:8:0x0056). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00d6 -> B:8:0x0056). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00e4 -> B:7:0x0027). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        Ref$ObjectRef ref$ObjectRef3;
        CoroutineScope coroutineScope2;
        CoroutineScope coroutineScope3;
        Object obj2;
        AnonymousClass1 anonymousClass1;
        DragEvent dragEvent;
        Object obj3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        DragGestureNode dragGestureNode = this.this$0;
        switch (i) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                if (!JobKt.isActive(coroutineScope)) {
                    ref$ObjectRef = new Ref$ObjectRef();
                    BufferedChannel bufferedChannel = dragGestureNode.channel;
                    if (bufferedChannel != null) {
                        this.L$0 = coroutineScope;
                        this.L$1 = ref$ObjectRef;
                        this.L$2 = ref$ObjectRef;
                        this.label = 1;
                        obj = bufferedChannel.receive(this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        ref$ObjectRef2 = ref$ObjectRef;
                        dragEvent = (DragEvent) obj;
                        ref$ObjectRef.element = dragEvent;
                        obj3 = ref$ObjectRef2.element;
                        if (obj3 instanceof DragEvent.DragStarted) {
                            this.L$0 = coroutineScope;
                            this.L$1 = ref$ObjectRef2;
                            this.L$2 = null;
                            this.label = 2;
                            if (DragGestureNode.access$processDragStart(dragGestureNode, (DragEvent.DragStarted) obj3, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            ref$ObjectRef3 = ref$ObjectRef2;
                            coroutineScope2 = coroutineScope;
                            anonymousClass1 = new AnonymousClass1(ref$ObjectRef3, dragGestureNode, null);
                            this.L$0 = coroutineScope2;
                            this.L$1 = ref$ObjectRef3;
                            this.label = 3;
                            if (dragGestureNode.drag(anonymousClass1, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            coroutineScope = coroutineScope2;
                            obj2 = ref$ObjectRef3.element;
                            if (obj2 instanceof DragEvent.DragStopped) {
                                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type androidx.compose.foundation.gestures.DragEvent.DragStopped");
                                this.L$0 = coroutineScope;
                                this.L$1 = null;
                                this.label = 4;
                                if (DragGestureNode.access$processDragStop(dragGestureNode, (DragEvent.DragStopped) obj2, this) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            } else if (obj2 instanceof DragEvent.DragCancelled) {
                                this.L$0 = coroutineScope;
                                this.L$1 = null;
                                this.label = 5;
                                if (DragGestureNode.access$processDragCancel(dragGestureNode, this) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            }
                        }
                        if (!JobKt.isActive(coroutineScope)) {
                            return Unit.INSTANCE;
                        }
                    } else {
                        ref$ObjectRef2 = ref$ObjectRef;
                        dragEvent = null;
                        ref$ObjectRef.element = dragEvent;
                        obj3 = ref$ObjectRef2.element;
                        if (obj3 instanceof DragEvent.DragStarted) {
                        }
                        if (!JobKt.isActive(coroutineScope)) {
                        }
                    }
                }
            case 1:
                ref$ObjectRef = this.L$2;
                ref$ObjectRef2 = this.L$1;
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                dragEvent = (DragEvent) obj;
                ref$ObjectRef.element = dragEvent;
                obj3 = ref$ObjectRef2.element;
                if (obj3 instanceof DragEvent.DragStarted) {
                }
                if (!JobKt.isActive(coroutineScope)) {
                }
                break;
            case 2:
                ref$ObjectRef3 = this.L$1;
                coroutineScope2 = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                anonymousClass1 = new AnonymousClass1(ref$ObjectRef3, dragGestureNode, null);
                this.L$0 = coroutineScope2;
                this.L$1 = ref$ObjectRef3;
                this.label = 3;
                if (dragGestureNode.drag(anonymousClass1, this) == coroutineSingletons) {
                }
                coroutineScope = coroutineScope2;
                obj2 = ref$ObjectRef3.element;
                if (obj2 instanceof DragEvent.DragStopped) {
                }
                if (!JobKt.isActive(coroutineScope)) {
                }
                break;
            case 3:
                ref$ObjectRef3 = this.L$1;
                coroutineScope2 = (CoroutineScope) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (CancellationException unused) {
                    coroutineScope3 = coroutineScope2;
                    this.L$0 = coroutineScope3;
                    this.L$1 = null;
                    this.label = 6;
                    if (DragGestureNode.access$processDragCancel(dragGestureNode, this) == coroutineSingletons) {
                    }
                    coroutineScope = coroutineScope3;
                    if (!JobKt.isActive(coroutineScope)) {
                    }
                }
                coroutineScope = coroutineScope2;
                obj2 = ref$ObjectRef3.element;
                if (obj2 instanceof DragEvent.DragStopped) {
                }
                if (!JobKt.isActive(coroutineScope)) {
                }
                break;
            case 4:
                coroutineScope3 = (CoroutineScope) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (CancellationException unused2) {
                    this.L$0 = coroutineScope3;
                    this.L$1 = null;
                    this.label = 6;
                    if (DragGestureNode.access$processDragCancel(dragGestureNode, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    coroutineScope = coroutineScope3;
                    if (!JobKt.isActive(coroutineScope)) {
                    }
                }
                coroutineScope = coroutineScope3;
                if (!JobKt.isActive(coroutineScope)) {
                }
                break;
            case OffsetKt.Right /* 5 */:
                coroutineScope3 = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                coroutineScope = coroutineScope3;
                if (!JobKt.isActive(coroutineScope)) {
                }
                break;
            case OffsetKt.End /* 6 */:
                coroutineScope3 = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                coroutineScope = coroutineScope3;
                if (!JobKt.isActive(coroutineScope)) {
                }
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
