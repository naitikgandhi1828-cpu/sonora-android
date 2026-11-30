package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class Arrangement$spacedBy$1 extends Lambda implements Function2 {
    public static final Arrangement$spacedBy$1 INSTANCE = new Arrangement$spacedBy$1(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return Integer.valueOf(Math.round((1 + (((LayoutDirection) obj2) != LayoutDirection.Ltr ? (-1.0f) * (-1) : -1.0f)) * (((Number) obj).intValue() / 2.0f)));
    }
}
