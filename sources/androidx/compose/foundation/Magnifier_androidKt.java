package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public abstract class Magnifier_androidKt {
    public static final SemanticsPropertyKey MagnifierPositionInRoot = new SemanticsPropertyKey("MagnifierPositionInRoot");

    /* renamed from: magnifier-jPUL71Q$default, reason: not valid java name */
    public static Modifier m42magnifierjPUL71Q$default(Function1 function1, Function1 function12) {
        return new MagnifierElement(function1, null, function12, Float.NaN, true, 9205357640488583168L, Float.NaN, Float.NaN, true, NoIndicationInstance.INSTANCE$2);
    }
}
