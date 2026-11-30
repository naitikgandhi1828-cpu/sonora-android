package androidx.compose.ui.graphics;

import android.graphics.Shader;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import okhttp3.Dispatcher;

/* loaded from: classes.dex */
public final class SolidColor extends Brush {
    public final long value;

    public SolidColor(long j) {
        this.value = j;
    }

    @Override // androidx.compose.ui.graphics.Brush
    /* renamed from: applyTo-Pq9zytI */
    public final void mo309applyToPq9zytI(float f, long j, Dispatcher dispatcher) {
        dispatcher.setAlpha(1.0f);
        long j2 = this.value;
        if (f != 1.0f) {
            j2 = Scale$$ExternalSyntheticOutline0.m(f, j2, j2);
        }
        dispatcher.m751setColor8_81llA(j2);
        if (((Shader) dispatcher.readyAsyncCalls) != null) {
            dispatcher.setShader(null);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SolidColor) {
            return Color.m314equalsimpl0(this.value, ((SolidColor) obj).value);
        }
        return false;
    }

    public final int hashCode() {
        int i = Color.$r8$clinit;
        return Long.hashCode(this.value);
    }

    public final String toString() {
        return "SolidColor(value=" + ((Object) Color.m320toStringimpl(this.value)) + ')';
    }
}
