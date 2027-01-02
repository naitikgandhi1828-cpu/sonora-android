package androidx.compose.ui.text.android.style;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final class SkewXSpan extends MetricAffectingSpan {
    public final /* synthetic */ int $r8$classId;
    public final float skewX;

    public /* synthetic */ SkewXSpan(float f, int i) {
        this.$r8$classId = i;
        this.skewX = f;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                textPaint.setTextSkewX(textPaint.getTextSkewX() + this.skewX);
                break;
            default:
                textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.skewX);
                break;
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                textPaint.setTextSkewX(textPaint.getTextSkewX() + this.skewX);
                break;
            default:
                textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.skewX);
                break;
        }
    }
}
