package androidx.compose.ui.input.nestedscroll;

import coil.ImageLoader$Builder;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes.dex */
public final class NestedScrollDispatcher$dispatchPostFling$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ImageLoader$Builder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedScrollDispatcher$dispatchPostFling$1(ImageLoader$Builder imageLoader$Builder, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = imageLoader$Builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m647dispatchPostFlingRZ2iAVY(0L, 0L, this);
    }
}
