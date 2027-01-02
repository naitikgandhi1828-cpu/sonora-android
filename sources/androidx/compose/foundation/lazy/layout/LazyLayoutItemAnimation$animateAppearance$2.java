package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class LazyLayoutItemAnimation$animateAppearance$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ GraphicsLayer $layer;
    public final /* synthetic */ boolean $shouldResetValue;
    public final /* synthetic */ FiniteAnimationSpec $spec;
    public int label;
    public final /* synthetic */ LazyLayoutItemAnimation this$0;

    /* renamed from: androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function1 {
        public final /* synthetic */ GraphicsLayer $layer;
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ LazyLayoutItemAnimation this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(GraphicsLayer graphicsLayer, LazyLayoutItemAnimation lazyLayoutItemAnimation, int i) {
            super(1);
            this.$r8$classId = i;
            this.$layer = graphicsLayer;
            this.this$0 = lazyLayoutItemAnimation;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    this.$layer.setAlpha(((Number) ((Animatable) obj).getValue()).floatValue());
                    this.this$0.onLayerPropertyChanged.invoke();
                    break;
                default:
                    this.$layer.setAlpha(((Number) ((Animatable) obj).getValue()).floatValue());
                    this.this$0.onLayerPropertyChanged.invoke();
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyLayoutItemAnimation$animateAppearance$2(boolean z, LazyLayoutItemAnimation lazyLayoutItemAnimation, FiniteAnimationSpec finiteAnimationSpec, GraphicsLayer graphicsLayer, Continuation continuation) {
        super(2, continuation);
        this.$shouldResetValue = z;
        this.this$0 = lazyLayoutItemAnimation;
        this.$spec = finiteAnimationSpec;
        this.$layer = graphicsLayer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LazyLayoutItemAnimation$animateAppearance$2(this.$shouldResetValue, this.this$0, this.$spec, this.$layer, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LazyLayoutItemAnimation$animateAppearance$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        LazyLayoutItemAnimation lazyLayoutItemAnimation = this.this$0;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$shouldResetValue) {
                    Animatable animatable = lazyLayoutItemAnimation.visibilityAnimation;
                    Float f = new Float(0.0f);
                    this.label = 1;
                    if (animatable.snapTo(f, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    int i3 = LazyLayoutItemAnimation.$r8$clinit;
                    lazyLayoutItemAnimation.setAppearanceAnimationInProgress(false);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            Animatable animatable2 = lazyLayoutItemAnimation.visibilityAnimation;
            Float f2 = new Float(1.0f);
            FiniteAnimationSpec finiteAnimationSpec = this.$spec;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$layer, lazyLayoutItemAnimation, i);
            this.label = 2;
            if (Animatable.animateTo$default(animatable2, f2, finiteAnimationSpec, anonymousClass1, this, 4) == coroutineSingletons) {
                return coroutineSingletons;
            }
            int i32 = LazyLayoutItemAnimation.$r8$clinit;
            lazyLayoutItemAnimation.setAppearanceAnimationInProgress(false);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            int i4 = LazyLayoutItemAnimation.$r8$clinit;
            lazyLayoutItemAnimation.setAppearanceAnimationInProgress(false);
            throw th;
        }
    }
}
