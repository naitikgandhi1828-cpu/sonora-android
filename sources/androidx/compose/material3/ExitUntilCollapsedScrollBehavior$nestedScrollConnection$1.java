package androidx.compose.material3;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpecImpl;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.unit.Velocity;
import androidx.media3.extractor.ts.TsUtil;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import okhttp3.Request;

/* loaded from: classes.dex */
public final class ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1 implements NestedScrollConnection {
    public final /* synthetic */ Request.Builder this$0;

    public ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1(Request.Builder builder) {
        this.this$0 = builder;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0077 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostFling-RZ2iAVY */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo64onPostFlingRZ2iAVY(long j, long j2, Continuation continuation) {
        ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1 exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1;
        Object obj;
        CoroutineSingletons coroutineSingletons;
        int i;
        long j3;
        if (continuation instanceof ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1) {
            exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1 = (ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1) continuation;
            int i2 = exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1.label = i2 - Integer.MIN_VALUE;
                obj = exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1.result;
                coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1.L$0 = this;
                    exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1.J$0 = j2;
                    exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1.label = 1;
                    obj = super.mo64onPostFlingRZ2iAVY(j, j2, exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j3 = exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1.J$0;
                        ResultKt.throwOnFailure(obj);
                        return new Velocity(Velocity.m599plusAH228Gc(j3, ((Velocity) obj).packedValue));
                    }
                    j2 = exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1.J$0;
                    this = exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                long j4 = ((Velocity) obj).packedValue;
                TopAppBarState topAppBarState = (TopAppBarState) this.this$0.url;
                float m597getYimpl = Velocity.m597getYimpl(j2);
                Request.Builder builder = this.this$0;
                DecayAnimationSpecImpl decayAnimationSpecImpl = (DecayAnimationSpecImpl) builder.headers;
                exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1.L$0 = null;
                exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1.J$0 = j4;
                exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1.label = 2;
                obj = AppBarKt.access$settleAppBar(topAppBarState, m597getYimpl, decayAnimationSpecImpl, (AnimationSpec) builder.method, exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1);
                if (obj != coroutineSingletons) {
                    return coroutineSingletons;
                }
                j3 = j4;
                return new Velocity(Velocity.m599plusAH228Gc(j3, ((Velocity) obj).packedValue));
            }
        }
        exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1 = new ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1(this, (ContinuationImpl) continuation);
        obj = exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1.result;
        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1.label;
        if (i != 0) {
        }
        long j42 = ((Velocity) obj).packedValue;
        TopAppBarState topAppBarState2 = (TopAppBarState) this.this$0.url;
        float m597getYimpl2 = Velocity.m597getYimpl(j2);
        Request.Builder builder2 = this.this$0;
        DecayAnimationSpecImpl decayAnimationSpecImpl2 = (DecayAnimationSpecImpl) builder2.headers;
        exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1.L$0 = null;
        exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1.J$0 = j42;
        exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1.label = 2;
        obj = AppBarKt.access$settleAppBar(topAppBarState2, m597getYimpl2, decayAnimationSpecImpl2, (AnimationSpec) builder2.method, exitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1);
        if (obj != coroutineSingletons) {
        }
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostScroll-DzOQY0M */
    public final long mo65onPostScrollDzOQY0M(int i, long j, long j2) {
        Request.Builder builder = this.this$0;
        if (!((Boolean) ((Function0) builder.body).invoke()).booleanValue()) {
            return 0L;
        }
        TopAppBarState topAppBarState = (TopAppBarState) builder.url;
        topAppBarState.contentOffset$delegate.setFloatValue(Offset.m282getYimpl(j) + topAppBarState.contentOffset$delegate.getFloatValue());
        if (Offset.m282getYimpl(j2) < 0.0f || Offset.m282getYimpl(j) < 0.0f) {
            float floatValue = topAppBarState._heightOffset.getFloatValue();
            topAppBarState.setHeightOffset(Offset.m282getYimpl(j) + topAppBarState._heightOffset.getFloatValue());
            return TsUtil.Offset(0.0f, topAppBarState._heightOffset.getFloatValue() - floatValue);
        }
        if (Offset.m282getYimpl(j) == 0.0f && Offset.m282getYimpl(j2) > 0.0f) {
            topAppBarState.contentOffset$delegate.setFloatValue(0.0f);
        }
        if (Offset.m282getYimpl(j2) <= 0.0f) {
            return 0L;
        }
        float floatValue2 = topAppBarState._heightOffset.getFloatValue();
        topAppBarState.setHeightOffset(Offset.m282getYimpl(j2) + topAppBarState._heightOffset.getFloatValue());
        return TsUtil.Offset(0.0f, topAppBarState._heightOffset.getFloatValue() - floatValue2);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreScroll-OzD1aCk, reason: not valid java name */
    public final long mo208onPreScrollOzD1aCk(long j, int i) {
        Request.Builder builder = this.this$0;
        if (!((Boolean) ((Function0) builder.body).invoke()).booleanValue() || Offset.m282getYimpl(j) > 0.0f) {
            return 0L;
        }
        TopAppBarState topAppBarState = (TopAppBarState) builder.url;
        float floatValue = topAppBarState._heightOffset.getFloatValue();
        topAppBarState.setHeightOffset(Offset.m282getYimpl(j) + topAppBarState._heightOffset.getFloatValue());
        if (floatValue == topAppBarState._heightOffset.getFloatValue()) {
            return 0L;
        }
        return Offset.m278copydBAh8RU$default(j, 0.0f, 2);
    }
}
