package androidx.compose.foundation.gestures;

import androidx.compose.ui.unit.Velocity;
import coil.ImageLoader$Builder;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class ScrollingLogic$onDragStopped$performFling$1 extends SuspendLambda implements Function2 {
    public /* synthetic */ long J$0;
    public long J$1;
    public int label;
    public final /* synthetic */ ScrollingLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollingLogic$onDragStopped$performFling$1(ScrollingLogic scrollingLogic, Continuation continuation) {
        super(2, continuation);
        this.this$0 = scrollingLogic;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ScrollingLogic$onDragStopped$performFling$1 scrollingLogic$onDragStopped$performFling$1 = new ScrollingLogic$onDragStopped$performFling$1(this.this$0, continuation);
        scrollingLogic$onDragStopped$performFling$1.J$0 = ((Velocity) obj).packedValue;
        return scrollingLogic$onDragStopped$performFling$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long j = ((Velocity) obj).packedValue;
        ScrollingLogic$onDragStopped$performFling$1 scrollingLogic$onDragStopped$performFling$1 = new ScrollingLogic$onDragStopped$performFling$1(this.this$0, (Continuation) obj2);
        scrollingLogic$onDragStopped$performFling$1.J$0 = j;
        return scrollingLogic$onDragStopped$performFling$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0074 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0075  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        long j;
        Object m648dispatchPreFlingQWom1Mo;
        Object m67doFlingAnimationQWom1Mo;
        long j2;
        long j3;
        Object m647dispatchPostFlingRZ2iAVY;
        long j4;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        ScrollingLogic scrollingLogic = this.this$0;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            j = this.J$0;
            ImageLoader$Builder imageLoader$Builder = scrollingLogic.nestedScrollDispatcher;
            this.J$0 = j;
            this.label = 1;
            m648dispatchPreFlingQWom1Mo = imageLoader$Builder.m648dispatchPreFlingQWom1Mo(j, this);
            if (m648dispatchPreFlingQWom1Mo == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    long j5 = this.J$1;
                    j4 = this.J$0;
                    ResultKt.throwOnFailure(obj);
                    j3 = j5;
                    m647dispatchPostFlingRZ2iAVY = obj;
                    return new Velocity(Velocity.m598minusAH228Gc(j4, Velocity.m598minusAH228Gc(j3, ((Velocity) m647dispatchPostFlingRZ2iAVY).packedValue)));
                }
                j2 = this.J$1;
                j = this.J$0;
                ResultKt.throwOnFailure(obj);
                m67doFlingAnimationQWom1Mo = obj;
                j3 = ((Velocity) m67doFlingAnimationQWom1Mo).packedValue;
                ImageLoader$Builder imageLoader$Builder2 = scrollingLogic.nestedScrollDispatcher;
                long m598minusAH228Gc = Velocity.m598minusAH228Gc(j2, j3);
                this.J$0 = j;
                this.J$1 = j3;
                this.label = 3;
                m647dispatchPostFlingRZ2iAVY = imageLoader$Builder2.m647dispatchPostFlingRZ2iAVY(m598minusAH228Gc, j3, this);
                if (m647dispatchPostFlingRZ2iAVY != coroutineSingletons) {
                    return coroutineSingletons;
                }
                j4 = j;
                return new Velocity(Velocity.m598minusAH228Gc(j4, Velocity.m598minusAH228Gc(j3, ((Velocity) m647dispatchPostFlingRZ2iAVY).packedValue)));
            }
            j = this.J$0;
            ResultKt.throwOnFailure(obj);
            m648dispatchPreFlingQWom1Mo = obj;
        }
        long m598minusAH228Gc2 = Velocity.m598minusAH228Gc(j, ((Velocity) m648dispatchPreFlingQWom1Mo).packedValue);
        this.J$0 = j;
        this.J$1 = m598minusAH228Gc2;
        this.label = 2;
        m67doFlingAnimationQWom1Mo = scrollingLogic.m67doFlingAnimationQWom1Mo(m598minusAH228Gc2, this);
        if (m67doFlingAnimationQWom1Mo == coroutineSingletons) {
            return coroutineSingletons;
        }
        j2 = m598minusAH228Gc2;
        j3 = ((Velocity) m67doFlingAnimationQWom1Mo).packedValue;
        ImageLoader$Builder imageLoader$Builder22 = scrollingLogic.nestedScrollDispatcher;
        long m598minusAH228Gc3 = Velocity.m598minusAH228Gc(j2, j3);
        this.J$0 = j;
        this.J$1 = j3;
        this.label = 3;
        m647dispatchPostFlingRZ2iAVY = imageLoader$Builder22.m647dispatchPostFlingRZ2iAVY(m598minusAH228Gc3, j3, this);
        if (m647dispatchPostFlingRZ2iAVY != coroutineSingletons) {
        }
    }
}
