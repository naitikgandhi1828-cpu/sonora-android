package androidx.compose.foundation.relocation;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.geometry.Rect;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes.dex */
public final class BringIntoViewRequesterImpl {
    public final MutableVector modifiers = new MutableVector(new BringIntoViewRequesterNode[16]);

    /* JADX WARN: Code restructure failed: missing block: B:11:0x005e, code lost:
    
        if (r6 < r8) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x005a -> B:10:0x005d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object bringIntoView(Rect rect, ContinuationImpl continuationImpl) {
        BringIntoViewRequesterImpl$bringIntoView$1 bringIntoViewRequesterImpl$bringIntoView$1;
        int i;
        int i2;
        Object[] objArr;
        int i3;
        if (continuationImpl instanceof BringIntoViewRequesterImpl$bringIntoView$1) {
            bringIntoViewRequesterImpl$bringIntoView$1 = (BringIntoViewRequesterImpl$bringIntoView$1) continuationImpl;
            int i4 = bringIntoViewRequesterImpl$bringIntoView$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                bringIntoViewRequesterImpl$bringIntoView$1.label = i4 - Integer.MIN_VALUE;
                Object obj = bringIntoViewRequesterImpl$bringIntoView$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = bringIntoViewRequesterImpl$bringIntoView$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    MutableVector mutableVector = this.modifiers;
                    i2 = mutableVector.size;
                    if (i2 > 0) {
                        objArr = mutableVector.content;
                        i3 = 0;
                        BringIntoViewRequesterNode bringIntoViewRequesterNode = (BringIntoViewRequesterNode) objArr[i3];
                        bringIntoViewRequesterImpl$bringIntoView$1.L$0 = rect;
                        bringIntoViewRequesterImpl$bringIntoView$1.L$1 = objArr;
                        bringIntoViewRequesterImpl$bringIntoView$1.I$0 = i2;
                        bringIntoViewRequesterImpl$bringIntoView$1.I$1 = i3;
                        bringIntoViewRequesterImpl$bringIntoView$1.label = 1;
                        if (ScrollIntoView.scrollIntoView(bringIntoViewRequesterNode, rect, bringIntoViewRequesterImpl$bringIntoView$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        i3++;
                    }
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3 = bringIntoViewRequesterImpl$bringIntoView$1.I$1;
                int i5 = bringIntoViewRequesterImpl$bringIntoView$1.I$0;
                objArr = bringIntoViewRequesterImpl$bringIntoView$1.L$1;
                Rect rect2 = bringIntoViewRequesterImpl$bringIntoView$1.L$0;
                ResultKt.throwOnFailure(obj);
                i2 = i5;
                rect = rect2;
                i3++;
            }
        }
        bringIntoViewRequesterImpl$bringIntoView$1 = new BringIntoViewRequesterImpl$bringIntoView$1(this, continuationImpl);
        Object obj2 = bringIntoViewRequesterImpl$bringIntoView$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = bringIntoViewRequesterImpl$bringIntoView$1.label;
        if (i != 0) {
        }
    }
}
