package androidx.compose.ui.scrollcapture;

import androidx.compose.ui.text.android.StaticLayoutFactory;
import androidx.compose.ui.text.android.TextLayout;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes.dex */
public final class RelativeScroller {
    public float scrollAmount;
    public final Object scrollBy;
    public int viewportSize;

    public RelativeScroller(int i, ComposeScrollCaptureCallback$scrollTracker$1 composeScrollCaptureCallback$scrollTracker$1) {
        this.viewportSize = i;
        this.scrollBy = composeScrollCaptureCallback$scrollTracker$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public float get(int i, boolean z, boolean z2, boolean z3) {
        boolean z4;
        int i2;
        int i3 = 1;
        TextLayout textLayout = (TextLayout) this.scrollBy;
        if (z) {
            int lineForOffset = StaticLayoutFactory.getLineForOffset(textLayout.layout, i, z);
            int lineStart = textLayout.layout.getLineStart(lineForOffset);
            int lineEnd = textLayout.getLineEnd(lineForOffset);
            if (i == lineStart || i == lineEnd) {
                z4 = true;
                int i4 = i * 4;
                if (z3) {
                    i3 = z4 ? 2 : 3;
                } else if (z4) {
                    i3 = 0;
                }
                i2 = i4 + i3;
                if (this.viewportSize != i2) {
                    return this.scrollAmount;
                }
                float primaryHorizontal = z3 ? textLayout.getPrimaryHorizontal(i, z) : textLayout.getSecondaryHorizontal(i, z);
                if (z2) {
                    this.viewportSize = i2;
                    this.scrollAmount = primaryHorizontal;
                }
                return primaryHorizontal;
            }
        }
        z4 = false;
        int i42 = i * 4;
        if (z3) {
        }
        i2 = i42 + i3;
        if (this.viewportSize != i2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object scrollBy(float f, ContinuationImpl continuationImpl) {
        RelativeScroller$scrollBy$1 relativeScroller$scrollBy$1;
        int i;
        if (continuationImpl instanceof RelativeScroller$scrollBy$1) {
            relativeScroller$scrollBy$1 = (RelativeScroller$scrollBy$1) continuationImpl;
            int i2 = relativeScroller$scrollBy$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                relativeScroller$scrollBy$1.label = i2 - Integer.MIN_VALUE;
                Object obj = relativeScroller$scrollBy$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = relativeScroller$scrollBy$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Float f2 = new Float(f);
                    relativeScroller$scrollBy$1.L$0 = this;
                    relativeScroller$scrollBy$1.label = 1;
                    obj = ((ComposeScrollCaptureCallback$scrollTracker$1) this.scrollBy).invoke(f2, relativeScroller$scrollBy$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    this = relativeScroller$scrollBy$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                this.scrollAmount += ((Number) obj).floatValue();
                return Unit.INSTANCE;
            }
        }
        relativeScroller$scrollBy$1 = new RelativeScroller$scrollBy$1(this, continuationImpl);
        Object obj2 = relativeScroller$scrollBy$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = relativeScroller$scrollBy$1.label;
        if (i != 0) {
        }
        this.scrollAmount += ((Number) obj2).floatValue();
        return Unit.INSTANCE;
    }

    public RelativeScroller(TextLayout textLayout) {
        this.scrollBy = textLayout;
        this.viewportSize = -1;
    }
}
