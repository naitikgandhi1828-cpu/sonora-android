package androidx.compose.animation.core;

import androidx.compose.animation.core.Animatable$runAnimation$2;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Pending$keyMap$2;
import androidx.compose.ui.platform.AndroidFontResourceLoader;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import okhttp3.ConnectionPool;

/* loaded from: classes.dex */
public final class InfiniteTransition$run$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ MutableState $toolingOverride;
    public /* synthetic */ Object L$0;
    public Ref$FloatRef L$1;
    public int label;
    public final /* synthetic */ InfiniteTransition this$0;

    /* renamed from: androidx.compose.animation.core.InfiniteTransition$run$1$1$3, reason: invalid class name */
    public final class AnonymousClass3 extends SuspendLambda implements Function2 {
        public /* synthetic */ float F$0;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(2, continuation);
            anonymousClass3.F$0 = ((Number) obj).floatValue();
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create(Float.valueOf(((Number) obj).floatValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ResultKt.throwOnFailure(obj);
            return Boolean.valueOf(this.F$0 > 0.0f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniteTransition$run$1$1(MutableState mutableState, InfiniteTransition infiniteTransition, Continuation continuation) {
        super(2, continuation);
        this.$toolingOverride = mutableState;
        this.this$0 = infiniteTransition;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        InfiniteTransition$run$1$1 infiniteTransition$run$1$1 = new InfiniteTransition$run$1$1(this.$toolingOverride, this.this$0, continuation);
        infiniteTransition$run$1$1.L$0 = obj;
        return infiniteTransition$run$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((InfiniteTransition$run$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0059  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x006d -> B:6:0x003a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0089 -> B:6:0x003a). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Ref$FloatRef ref$FloatRef;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            ref$FloatRef = new Ref$FloatRef();
            ref$FloatRef.element = 1.0f;
        } else if (i == 1) {
            ref$FloatRef = this.L$1;
            CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            coroutineScope = coroutineScope2;
            if (ref$FloatRef.element == 0.0f) {
                ConnectionPool snapshotFlow = AnchoredGroupPath.snapshotFlow(new Pending$keyMap$2(1, coroutineScope));
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(2, null);
                this.L$0 = coroutineScope;
                this.L$1 = ref$FloatRef;
                this.label = 2;
                if (FlowKt.first(snapshotFlow, anonymousClass3, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ref$FloatRef = this.L$1;
            CoroutineScope coroutineScope3 = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            coroutineScope = coroutineScope3;
        }
        Animatable$runAnimation$2.AnonymousClass1 anonymousClass1 = new Animatable$runAnimation$2.AnonymousClass1(this.$toolingOverride, this.this$0, ref$FloatRef, coroutineScope, 1);
        this.L$0 = coroutineScope;
        this.L$1 = ref$FloatRef;
        this.label = 1;
        if (getContext().get(AndroidFontResourceLoader.$$INSTANCE) != null) {
            throw new ClassCastException();
        }
        if (AnchoredGroupPath.getMonotonicFrameClock(getContext()).withFrameNanos(anonymousClass1, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        if (ref$FloatRef.element == 0.0f) {
        }
        Animatable$runAnimation$2.AnonymousClass1 anonymousClass12 = new Animatable$runAnimation$2.AnonymousClass1(this.$toolingOverride, this.this$0, ref$FloatRef, coroutineScope, 1);
        this.L$0 = coroutineScope;
        this.L$1 = ref$FloatRef;
        this.label = 1;
        if (getContext().get(AndroidFontResourceLoader.$$INSTANCE) != null) {
        }
    }
}
