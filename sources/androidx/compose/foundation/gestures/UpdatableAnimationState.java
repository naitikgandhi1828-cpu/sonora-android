package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.animation.core.VectorizedAnimationSpec;
import androidx.compose.material3.AppBarKt$settleAppBar$2;
import androidx.compose.material3.ScaffoldKt$Scaffold$1$1;
import androidx.compose.material3.ThumbNode$measure$3;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.MotionDurationScale;
import androidx.compose.ui.node.NodeCoordinator$drawBlock$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class UpdatableAnimationState {
    public static final AnimationVector1D ZeroVector = new AnimationVector1D(0.0f);
    public boolean isRunning;
    public long lastFrameTime = Long.MIN_VALUE;
    public AnimationVector1D lastVelocity = ZeroVector;
    public float value;
    public final VectorizedAnimationSpec vectorizedSpec;

    public UpdatableAnimationState(AnimationSpec animationSpec) {
        this.vectorizedSpec = animationSpec.vectorize(VectorConvertersKt.FloatToVector);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ae, code lost:
    
        if (r15 != 0.0f) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /* JADX WARN: Type inference failed for: r13v0, types: [androidx.compose.material3.AppBarKt$settleAppBar$2] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v2, types: [androidx.compose.foundation.gestures.UpdatableAnimationState] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00a6 -> B:24:0x00a9). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object animateToZero(AppBarKt$settleAppBar$2 appBarKt$settleAppBar$2, NodeCoordinator$drawBlock$1.AnonymousClass1 anonymousClass1, ContinuationImpl continuationImpl) {
        UpdatableAnimationState$animateToZero$1 updatableAnimationState$animateToZero$1;
        int i;
        float scaleFactor;
        Function1 function1;
        Function0 function0;
        Function1 function12;
        Function1 function13;
        UpdatableAnimationState updatableAnimationState;
        try {
            if (continuationImpl instanceof UpdatableAnimationState$animateToZero$1) {
                updatableAnimationState$animateToZero$1 = (UpdatableAnimationState$animateToZero$1) continuationImpl;
                int i2 = updatableAnimationState$animateToZero$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    updatableAnimationState$animateToZero$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = updatableAnimationState$animateToZero$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    i = updatableAnimationState$animateToZero$1.label;
                    AnimationVector1D animationVector1D = ZeroVector;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        if (this.isRunning) {
                            throw new IllegalStateException("animateToZero called while previous animation is running");
                        }
                        CoroutineContext coroutineContext = updatableAnimationState$animateToZero$1._context;
                        Intrinsics.checkNotNull(coroutineContext);
                        MotionDurationScale motionDurationScale = (MotionDurationScale) coroutineContext.get(Alignment.Companion.$$INSTANCE);
                        scaleFactor = motionDurationScale != null ? motionDurationScale.getScaleFactor() : 1.0f;
                        this.isRunning = true;
                        function12 = appBarKt$settleAppBar$2;
                        function1 = function12;
                        if (Math.abs(this.value) >= 0.01f) {
                            ThumbNode$measure$3 thumbNode$measure$3 = new ThumbNode$measure$3(this, scaleFactor, function12);
                            updatableAnimationState$animateToZero$1.L$0 = this;
                            updatableAnimationState$animateToZero$1.L$1 = function12;
                            updatableAnimationState$animateToZero$1.L$2 = anonymousClass1;
                            updatableAnimationState$animateToZero$1.F$0 = scaleFactor;
                            updatableAnimationState$animateToZero$1.label = 1;
                            CoroutineContext coroutineContext2 = updatableAnimationState$animateToZero$1._context;
                            Intrinsics.checkNotNull(coroutineContext2);
                            function13 = function12;
                            if (AnchoredGroupPath.getMonotonicFrameClock(coroutineContext2).withFrameNanos(thumbNode$measure$3, updatableAnimationState$animateToZero$1) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            anonymousClass1.invoke();
                            function12 = function13;
                            function1 = function13;
                        }
                        Function1 function14 = function1;
                        UpdatableAnimationState updatableAnimationState2 = this;
                        function0 = anonymousClass1;
                        if (Math.abs(updatableAnimationState2.value) == 0.0f) {
                            updatableAnimationState = updatableAnimationState2;
                            updatableAnimationState.lastFrameTime = Long.MIN_VALUE;
                            updatableAnimationState.lastVelocity = animationVector1D;
                            updatableAnimationState.isRunning = false;
                            return Unit.INSTANCE;
                        }
                        ScaffoldKt$Scaffold$1$1 scaffoldKt$Scaffold$1$1 = new ScaffoldKt$Scaffold$1$1(updatableAnimationState2, 15, function14);
                        updatableAnimationState$animateToZero$1.L$0 = updatableAnimationState2;
                        updatableAnimationState$animateToZero$1.L$1 = function0;
                        updatableAnimationState$animateToZero$1.L$2 = null;
                        updatableAnimationState$animateToZero$1.label = 2;
                        CoroutineContext coroutineContext3 = updatableAnimationState$animateToZero$1._context;
                        Intrinsics.checkNotNull(coroutineContext3);
                        appBarKt$settleAppBar$2 = updatableAnimationState2;
                        if (AnchoredGroupPath.getMonotonicFrameClock(coroutineContext3).withFrameNanos(scaffoldKt$Scaffold$1$1, updatableAnimationState$animateToZero$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        function0.invoke();
                        updatableAnimationState = appBarKt$settleAppBar$2;
                        updatableAnimationState.lastFrameTime = Long.MIN_VALUE;
                        updatableAnimationState.lastVelocity = animationVector1D;
                        updatableAnimationState.isRunning = false;
                        return Unit.INSTANCE;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        function0 = (Function0) updatableAnimationState$animateToZero$1.L$1;
                        UpdatableAnimationState updatableAnimationState3 = updatableAnimationState$animateToZero$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        appBarKt$settleAppBar$2 = updatableAnimationState3;
                        function0.invoke();
                        updatableAnimationState = appBarKt$settleAppBar$2;
                        updatableAnimationState.lastFrameTime = Long.MIN_VALUE;
                        updatableAnimationState.lastVelocity = animationVector1D;
                        updatableAnimationState.isRunning = false;
                        return Unit.INSTANCE;
                    }
                    float f = updatableAnimationState$animateToZero$1.F$0;
                    ?? r13 = updatableAnimationState$animateToZero$1.L$2;
                    Function1 function15 = (Function1) updatableAnimationState$animateToZero$1.L$1;
                    UpdatableAnimationState updatableAnimationState4 = updatableAnimationState$animateToZero$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        scaleFactor = f;
                        this = updatableAnimationState4;
                        anonymousClass1 = r13;
                        function13 = function15;
                    } catch (Throwable th) {
                        th = th;
                        appBarKt$settleAppBar$2 = updatableAnimationState4;
                        appBarKt$settleAppBar$2.lastFrameTime = Long.MIN_VALUE;
                        appBarKt$settleAppBar$2.lastVelocity = animationVector1D;
                        appBarKt$settleAppBar$2.isRunning = false;
                        throw th;
                    }
                    try {
                        anonymousClass1.invoke();
                        function12 = function13;
                        function1 = function13;
                    } catch (Throwable th2) {
                        appBarKt$settleAppBar$2 = this;
                        th = th2;
                        appBarKt$settleAppBar$2.lastFrameTime = Long.MIN_VALUE;
                        appBarKt$settleAppBar$2.lastVelocity = animationVector1D;
                        appBarKt$settleAppBar$2.isRunning = false;
                        throw th;
                    }
                }
            }
            if (i != 0) {
            }
        } catch (Throwable th3) {
            th = th3;
        }
        updatableAnimationState$animateToZero$1 = new UpdatableAnimationState$animateToZero$1(this, continuationImpl);
        Object obj2 = updatableAnimationState$animateToZero$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = updatableAnimationState$animateToZero$1.label;
        AnimationVector1D animationVector1D2 = ZeroVector;
    }
}
