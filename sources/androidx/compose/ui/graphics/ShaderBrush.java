package androidx.compose.ui.graphics;

import android.graphics.Paint;
import android.graphics.Shader;
import androidx.compose.ui.geometry.Size;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Dispatcher;

/* loaded from: classes.dex */
public abstract class ShaderBrush extends Brush {
    public long createdSize = 9205357640488583168L;
    public Shader internalShader;

    @Override // androidx.compose.ui.graphics.Brush
    /* renamed from: applyTo-Pq9zytI */
    public final void mo309applyToPq9zytI(float f, long j, Dispatcher dispatcher) {
        Shader shader = this.internalShader;
        if (shader == null || !Size.m291equalsimpl0(this.createdSize, j)) {
            if (Size.m295isEmptyimpl(j)) {
                shader = null;
                this.internalShader = null;
                this.createdSize = 9205357640488583168L;
            } else {
                shader = mo310createShaderuvyYCjk(j);
                this.internalShader = shader;
                this.createdSize = j;
            }
        }
        long Color = ColorKt.Color(((Paint) dispatcher.executorServiceOrNull).getColor());
        long j2 = Color.Black;
        if (!Color.m314equalsimpl0(Color, j2)) {
            dispatcher.m751setColor8_81llA(j2);
        }
        if (!Intrinsics.areEqual((Shader) dispatcher.readyAsyncCalls, shader)) {
            dispatcher.setShader(shader);
        }
        if (((Paint) dispatcher.executorServiceOrNull).getAlpha() / 255.0f == f) {
            return;
        }
        dispatcher.setAlpha(f);
    }

    /* renamed from: createShader-uvyYCjk */
    public abstract Shader mo310createShaderuvyYCjk(long j);
}
