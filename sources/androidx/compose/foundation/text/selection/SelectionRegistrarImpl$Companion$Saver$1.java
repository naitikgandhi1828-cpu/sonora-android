package androidx.compose.foundation.text.selection;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class SelectionRegistrarImpl$Companion$Saver$1 extends Lambda implements Function2 {
    public static final SelectionRegistrarImpl$Companion$Saver$1 INSTANCE = new SelectionRegistrarImpl$Companion$Saver$1(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return Long.valueOf(((SelectionRegistrarImpl) obj2).incrementId.get());
    }
}
