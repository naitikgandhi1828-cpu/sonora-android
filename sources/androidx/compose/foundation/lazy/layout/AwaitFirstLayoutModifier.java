package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.Modifier;
import coil.ImageLoaders;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes.dex */
public final class AwaitFirstLayoutModifier implements Modifier.Element {
    public SafeContinuation continuation;
    public boolean wasPositioned;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object waitForFirstLayout(ContinuationImpl continuationImpl) {
        AwaitFirstLayoutModifier$waitForFirstLayout$1 awaitFirstLayoutModifier$waitForFirstLayout$1;
        int i;
        SafeContinuation safeContinuation;
        if (continuationImpl instanceof AwaitFirstLayoutModifier$waitForFirstLayout$1) {
            awaitFirstLayoutModifier$waitForFirstLayout$1 = (AwaitFirstLayoutModifier$waitForFirstLayout$1) continuationImpl;
            int i2 = awaitFirstLayoutModifier$waitForFirstLayout$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                awaitFirstLayoutModifier$waitForFirstLayout$1.label = i2 - Integer.MIN_VALUE;
                Object obj = awaitFirstLayoutModifier$waitForFirstLayout$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = awaitFirstLayoutModifier$waitForFirstLayout$1.label;
                Unit unit = Unit.INSTANCE;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!this.wasPositioned) {
                        SafeContinuation safeContinuation2 = this.continuation;
                        awaitFirstLayoutModifier$waitForFirstLayout$1.L$1 = safeContinuation2;
                        awaitFirstLayoutModifier$waitForFirstLayout$1.label = 1;
                        SafeContinuation safeContinuation3 = new SafeContinuation(ImageLoaders.intercepted(awaitFirstLayoutModifier$waitForFirstLayout$1), CoroutineSingletons.UNDECIDED);
                        this.continuation = safeContinuation3;
                        if (safeContinuation3.getOrThrow() == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        safeContinuation = safeContinuation2;
                    }
                    return unit;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                safeContinuation = awaitFirstLayoutModifier$waitForFirstLayout$1.L$1;
                ResultKt.throwOnFailure(obj);
                if (safeContinuation != null) {
                    safeContinuation.resumeWith(unit);
                }
                return unit;
            }
        }
        awaitFirstLayoutModifier$waitForFirstLayout$1 = new AwaitFirstLayoutModifier$waitForFirstLayout$1(this, continuationImpl);
        Object obj2 = awaitFirstLayoutModifier$waitForFirstLayout$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = awaitFirstLayoutModifier$waitForFirstLayout$1.label;
        Unit unit2 = Unit.INSTANCE;
        if (i != 0) {
        }
        if (safeContinuation != null) {
        }
        return unit2;
    }
}
