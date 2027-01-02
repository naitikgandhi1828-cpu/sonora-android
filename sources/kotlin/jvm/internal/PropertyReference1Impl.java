package kotlin.jvm.internal;

import androidx.compose.ui.input.key.KeyEvent;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KCallable;

/* loaded from: classes.dex */
public abstract class PropertyReference1Impl extends PropertyReference implements Function1 {
    @Override // kotlin.jvm.internal.CallableReference
    public final KCallable computeReflected() {
        Reflection.factory.getClass();
        return this;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf(((KeyEvent) obj).nativeKeyEvent.isCtrlPressed());
    }
}
