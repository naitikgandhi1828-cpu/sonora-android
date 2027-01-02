package androidx.compose.foundation.relocation;

import androidx.compose.foundation.gestures.ContentInViewNode;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo;
import androidx.compose.material3.ScaffoldKt$Scaffold$1$1;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.NodeCoordinator$drawBlock$1;
import androidx.compose.ui.node.Snake;
import coil.ImageLoaders;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class BringIntoViewResponderNode$bringChildIntoView$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Lambda $boundsProvider;
    public final /* synthetic */ NodeCoordinator $childCoordinates;
    public final /* synthetic */ NodeCoordinator$drawBlock$1.AnonymousClass1 $parentRect;
    public /* synthetic */ Object L$0;
    public final /* synthetic */ BringIntoViewResponderNode this$0;

    /* renamed from: androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ Lambda $boundsProvider;
        public final /* synthetic */ NodeCoordinator $childCoordinates;
        public int label;
        public final /* synthetic */ BringIntoViewResponderNode this$0;

        /* renamed from: androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2$1$1, reason: invalid class name and collision with other inner class name */
        public final /* synthetic */ class C00031 extends FunctionReferenceImpl implements Function0 {
            public final /* synthetic */ Lambda $boundsProvider;
            public final /* synthetic */ NodeCoordinator $childCoordinates;
            public final /* synthetic */ BringIntoViewResponderNode this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C00031(BringIntoViewResponderNode bringIntoViewResponderNode, NodeCoordinator nodeCoordinator, Function0 function0) {
                super(0, Intrinsics.Kotlin.class, "localRect", "bringChildIntoView$localRect(Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/geometry/Rect;", 0);
                this.this$0 = bringIntoViewResponderNode;
                this.$childCoordinates = nodeCoordinator;
                this.$boundsProvider = (Lambda) function0;
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ?? r0 = this.$boundsProvider;
                return BringIntoViewResponderNode.access$bringChildIntoView$localRect(this.this$0, this.$childCoordinates, r0);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(BringIntoViewResponderNode bringIntoViewResponderNode, NodeCoordinator nodeCoordinator, Function0 function0, Continuation continuation) {
            super(2, continuation);
            this.this$0 = bringIntoViewResponderNode;
            this.$childCoordinates = nodeCoordinator;
            this.$boundsProvider = (Lambda) function0;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$childCoordinates, this.$boundsProvider, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x00cd, code lost:
        
            if (r11 == r0) goto L40;
         */
        /* JADX WARN: Type inference failed for: r6v0, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BringIntoViewResponderNode bringIntoViewResponderNode = this.this$0;
                ContentInViewNode contentInViewNode = bringIntoViewResponderNode.responder;
                C00031 c00031 = new C00031(bringIntoViewResponderNode, this.$childCoordinates, this.$boundsProvider);
                this.label = 1;
                contentInViewNode.getClass();
                Rect rect = (Rect) c00031.invoke();
                if (rect != null && !contentInViewNode.m44isMaxVisibleO0kMr_c(rect, contentInViewNode.viewportSize)) {
                    CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, ImageLoaders.intercepted(this));
                    cancellableContinuationImpl.initCancellability();
                    ContentInViewNode.Request request = new ContentInViewNode.Request(c00031, cancellableContinuationImpl);
                    LazyLayoutBeyondBoundsInfo lazyLayoutBeyondBoundsInfo = contentInViewNode.bringIntoViewRequests;
                    lazyLayoutBeyondBoundsInfo.getClass();
                    Rect rect2 = (Rect) c00031.invoke();
                    if (rect2 == null) {
                        cancellableContinuationImpl.resumeWith(unit);
                    } else {
                        cancellableContinuationImpl.invokeOnCancellation(new ScaffoldKt$Scaffold$1$1(lazyLayoutBeyondBoundsInfo, 11, request));
                        MutableVector mutableVector = lazyLayoutBeyondBoundsInfo.beyondBoundsItems;
                        int i2 = new IntRange(0, mutableVector.size - 1, 1).last;
                        if (i2 >= 0) {
                            while (true) {
                                Rect rect3 = (Rect) ((ContentInViewNode.Request) mutableVector.content[i2]).currentBounds.invoke();
                                if (rect3 != null) {
                                    Rect intersect = rect2.intersect(rect3);
                                    if (intersect.equals(rect2)) {
                                        mutableVector.add(i2 + 1, request);
                                        break;
                                    }
                                    if (!intersect.equals(rect3)) {
                                        CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                                        int i3 = mutableVector.size - 1;
                                        if (i3 <= i2) {
                                            while (true) {
                                                ((ContentInViewNode.Request) mutableVector.content[i2]).continuation.cancel(cancellationException);
                                                if (i3 == i2) {
                                                    break;
                                                }
                                                i3++;
                                            }
                                        }
                                    }
                                }
                                if (i2 == 0) {
                                    break;
                                }
                                i2--;
                            }
                        }
                        mutableVector.add(0, request);
                        if (!contentInViewNode.isAnimationRunning) {
                            contentInViewNode.launchAnimation();
                        }
                    }
                    obj2 = cancellableContinuationImpl.getResult();
                }
                obj2 = unit;
                if (obj2 == coroutineSingletons) {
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

    /* renamed from: androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$2$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        public final /* synthetic */ NodeCoordinator$drawBlock$1.AnonymousClass1 $parentRect;
        public int label;
        public final /* synthetic */ BringIntoViewResponderNode this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(BringIntoViewResponderNode bringIntoViewResponderNode, NodeCoordinator$drawBlock$1.AnonymousClass1 anonymousClass1, Continuation continuation) {
            super(2, continuation);
            this.this$0 = bringIntoViewResponderNode;
            this.$parentRect = anonymousClass1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.this$0, this.$parentRect, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BringIntoViewParent bringIntoViewParent;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BringIntoViewResponderNode bringIntoViewResponderNode = this.this$0;
                if (bringIntoViewResponderNode.isAttached) {
                    if (bringIntoViewResponderNode.node.isAttached) {
                        bringIntoViewParent = (BringIntoViewParent) Snake.findNearestAncestor(bringIntoViewResponderNode, BringIntoViewResponderNode.TraverseKey);
                        if (bringIntoViewParent == null) {
                            bringIntoViewParent = new BringIntoViewResponder_androidKt$defaultBringIntoViewParent$1(bringIntoViewResponderNode);
                        }
                    } else {
                        bringIntoViewParent = null;
                    }
                    if (bringIntoViewParent != null) {
                        NodeCoordinator requireLayoutCoordinates = Snake.requireLayoutCoordinates(bringIntoViewResponderNode);
                        this.label = 1;
                        if (bringIntoViewParent.bringChildIntoView(requireLayoutCoordinates, this.$parentRect, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BringIntoViewResponderNode$bringChildIntoView$2(BringIntoViewResponderNode bringIntoViewResponderNode, NodeCoordinator nodeCoordinator, Function0 function0, NodeCoordinator$drawBlock$1.AnonymousClass1 anonymousClass1, Continuation continuation) {
        super(2, continuation);
        this.this$0 = bringIntoViewResponderNode;
        this.$childCoordinates = nodeCoordinator;
        this.$boundsProvider = (Lambda) function0;
        this.$parentRect = anonymousClass1;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ?? r3 = this.$boundsProvider;
        NodeCoordinator$drawBlock$1.AnonymousClass1 anonymousClass1 = this.$parentRect;
        BringIntoViewResponderNode$bringChildIntoView$2 bringIntoViewResponderNode$bringChildIntoView$2 = new BringIntoViewResponderNode$bringChildIntoView$2(this.this$0, this.$childCoordinates, r3, anonymousClass1, continuation);
        bringIntoViewResponderNode$bringChildIntoView$2.L$0 = obj;
        return bringIntoViewResponderNode$bringChildIntoView$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BringIntoViewResponderNode$bringChildIntoView$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        NodeCoordinator nodeCoordinator = this.$childCoordinates;
        ?? r2 = this.$boundsProvider;
        BringIntoViewResponderNode bringIntoViewResponderNode = this.this$0;
        JobKt.launch$default(coroutineScope, null, null, new AnonymousClass1(bringIntoViewResponderNode, nodeCoordinator, r2, null), 3);
        return JobKt.launch$default(coroutineScope, null, null, new AnonymousClass2(bringIntoViewResponderNode, this.$parentRect, null), 3);
    }
}
