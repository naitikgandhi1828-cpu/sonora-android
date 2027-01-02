package androidx.compose.ui.graphics;

import androidx.compose.ui.geometry.Rect;
import okhttp3.Dispatcher;

/* loaded from: classes.dex */
public interface Canvas {
    /* renamed from: clipRect-mtrdD-E$default, reason: not valid java name */
    static void m311clipRectmtrdDE$default(Canvas canvas, Rect rect) {
        canvas.getClass();
        canvas.mo298clipRectN_I0leg(rect.left, rect.top, rect.right, rect.bottom, 1);
    }

    /* renamed from: clipPath-mtrdD-E */
    void mo297clipPathmtrdDE(Path path, int i);

    /* renamed from: clipRect-N_I0leg */
    void mo298clipRectN_I0leg(float f, float f2, float f3, float f4, int i);

    /* renamed from: concat-58bKbWc */
    void mo299concat58bKbWc(float[] fArr);

    void disableZ();

    void drawArc(float f, float f2, float f3, float f4, float f5, float f6, Dispatcher dispatcher);

    /* renamed from: drawCircle-9KIMszo */
    void mo300drawCircle9KIMszo(float f, long j, Dispatcher dispatcher);

    /* renamed from: drawImage-d-4ec7I */
    void mo301drawImaged4ec7I(AndroidImageBitmap androidImageBitmap, long j, Dispatcher dispatcher);

    /* renamed from: drawImageRect-HPBpro0 */
    void mo302drawImageRectHPBpro0(AndroidImageBitmap androidImageBitmap, long j, long j2, long j3, long j4, Dispatcher dispatcher);

    /* renamed from: drawLine-Wko1d7g */
    void mo303drawLineWko1d7g(long j, long j2, Dispatcher dispatcher);

    void drawPath(Path path, Dispatcher dispatcher);

    void drawRect(float f, float f2, float f3, float f4, Dispatcher dispatcher);

    void drawRoundRect(float f, float f2, float f3, float f4, float f5, float f6, Dispatcher dispatcher);

    void enableZ();

    void restore();

    void rotate(float f);

    void save();

    void saveLayer(Rect rect, Dispatcher dispatcher);

    void scale(float f, float f2);

    void translate(float f, float f2);
}
