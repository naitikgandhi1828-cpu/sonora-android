package androidx.compose.material3;

import androidx.compose.animation.core.AnimationSpec;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$FloatRef;

/* loaded from: classes.dex */
public final class AppBarKt$settleAppBar$1 extends ContinuationImpl {
    public Object L$0;
    public AnimationSpec L$1;
    public Ref$FloatRef L$2;
    public int label;
    public /* synthetic */ Object result;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AppBarKt.access$settleAppBar(null, 0.0f, null, null, this);
    }
}
