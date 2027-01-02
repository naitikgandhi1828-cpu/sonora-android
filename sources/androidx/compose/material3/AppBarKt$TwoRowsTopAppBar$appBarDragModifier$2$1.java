package androidx.compose.material3;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpecImpl;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okhttp3.Request;

/* loaded from: classes.dex */
public final class AppBarKt$TwoRowsTopAppBar$appBarDragModifier$2$1 extends SuspendLambda implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Request.Builder $scrollBehavior;
    public /* synthetic */ float F$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AppBarKt$TwoRowsTopAppBar$appBarDragModifier$2$1(Request.Builder builder, Continuation continuation, int i) {
        super(3, continuation);
        this.$r8$classId = i;
        this.$scrollBehavior = builder;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.$r8$classId;
        float floatValue = ((Number) obj2).floatValue();
        Continuation continuation = (Continuation) obj3;
        switch (i) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                AppBarKt$TwoRowsTopAppBar$appBarDragModifier$2$1 appBarKt$TwoRowsTopAppBar$appBarDragModifier$2$1 = new AppBarKt$TwoRowsTopAppBar$appBarDragModifier$2$1(this.$scrollBehavior, continuation, 0);
                appBarKt$TwoRowsTopAppBar$appBarDragModifier$2$1.F$0 = floatValue;
                return appBarKt$TwoRowsTopAppBar$appBarDragModifier$2$1.invokeSuspend(Unit.INSTANCE);
            default:
                AppBarKt$TwoRowsTopAppBar$appBarDragModifier$2$1 appBarKt$TwoRowsTopAppBar$appBarDragModifier$2$12 = new AppBarKt$TwoRowsTopAppBar$appBarDragModifier$2$1(this.$scrollBehavior, continuation, 1);
                appBarKt$TwoRowsTopAppBar$appBarDragModifier$2$12.F$0 = floatValue;
                return appBarKt$TwoRowsTopAppBar$appBarDragModifier$2$12.invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    float f = this.F$0;
                    Request.Builder builder = this.$scrollBehavior;
                    TopAppBarState topAppBarState = (TopAppBarState) builder.url;
                    this.label = 1;
                    if (AppBarKt.access$settleAppBar(topAppBarState, f, (DecayAnimationSpecImpl) builder.headers, (AnimationSpec) builder.method, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            default:
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.label;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    float f2 = this.F$0;
                    Request.Builder builder2 = this.$scrollBehavior;
                    TopAppBarState topAppBarState2 = (TopAppBarState) builder2.url;
                    this.label = 1;
                    if (AppBarKt.access$settleAppBar(topAppBarState2, f2, (DecayAnimationSpecImpl) builder2.headers, (AnimationSpec) builder2.method, this) == coroutineSingletons2) {
                        return coroutineSingletons2;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
        }
    }
}
