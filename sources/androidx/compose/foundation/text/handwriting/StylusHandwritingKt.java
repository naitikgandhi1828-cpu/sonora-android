package androidx.compose.foundation.text.handwriting;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public abstract class StylusHandwritingKt {
    public static final float HandwritingBoundsVerticalOffset = 40;
    public static final float HandwritingBoundsHorizontalOffset = 10;

    public static final Modifier stylusHandwriting(Function0 function0, boolean z) {
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        return (z && StylusHandwriting_androidKt.isStylusHandwritingSupported) ? OffsetKt.m91paddingVpY3zN4(new StylusHandwritingElementWithNegativePadding(function0), HandwritingBoundsHorizontalOffset, HandwritingBoundsVerticalOffset) : companion;
    }
}
