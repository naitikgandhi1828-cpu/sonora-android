package coil.compose;

import coil.RealImageLoader$executeMain$1;
import coil.size.SizeResolver;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes.dex */
public final class AsyncImagePainter$updateRequest$2$1 implements SizeResolver {
    public final /* synthetic */ AsyncImagePainter this$0;

    public /* synthetic */ AsyncImagePainter$updateRequest$2$1(AsyncImagePainter asyncImagePainter) {
        this.this$0 = asyncImagePainter;
    }

    @Override // coil.size.SizeResolver
    public Object size(RealImageLoader$executeMain$1 realImageLoader$executeMain$1) {
        return FlowKt.first(new ConstraintsSizeResolver$size$$inlined$mapNotNull$1(this.this$0.drawSize, 1), realImageLoader$executeMain$1);
    }
}
