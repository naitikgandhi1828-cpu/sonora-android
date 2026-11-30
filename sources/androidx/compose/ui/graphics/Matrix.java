package androidx.compose.ui.graphics;

import androidx.compose.ui.geometry.MutableRect;
import androidx.compose.ui.geometry.Offset;
import androidx.media3.extractor.ts.TsUtil;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* loaded from: classes.dex */
public final class Matrix {
    public final float[] values;

    /* renamed from: constructor-impl$default, reason: not valid java name */
    public static float[] m340constructorimpl$default() {
        return new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    /* renamed from: map-MK-Hz9U, reason: not valid java name */
    public static final long m341mapMKHz9U(long j, float[] fArr) {
        float m281getXimpl = Offset.m281getXimpl(j);
        float m282getYimpl = Offset.m282getYimpl(j);
        float f = 1 / (((fArr[7] * m282getYimpl) + (fArr[3] * m281getXimpl)) + fArr[15]);
        if (Float.isInfinite(f) || Float.isNaN(f)) {
            f = 0.0f;
        }
        return TsUtil.Offset(((fArr[4] * m282getYimpl) + (fArr[0] * m281getXimpl) + fArr[12]) * f, ((fArr[5] * m282getYimpl) + (fArr[1] * m281getXimpl) + fArr[13]) * f);
    }

    /* renamed from: map-impl, reason: not valid java name */
    public static final void m342mapimpl(float[] fArr, MutableRect mutableRect) {
        long m341mapMKHz9U = m341mapMKHz9U(TsUtil.Offset(mutableRect.left, mutableRect.top), fArr);
        long m341mapMKHz9U2 = m341mapMKHz9U(TsUtil.Offset(mutableRect.left, mutableRect.bottom), fArr);
        long m341mapMKHz9U3 = m341mapMKHz9U(TsUtil.Offset(mutableRect.right, mutableRect.top), fArr);
        long m341mapMKHz9U4 = m341mapMKHz9U(TsUtil.Offset(mutableRect.right, mutableRect.bottom), fArr);
        mutableRect.left = Math.min(Math.min(Offset.m281getXimpl(m341mapMKHz9U), Offset.m281getXimpl(m341mapMKHz9U2)), Math.min(Offset.m281getXimpl(m341mapMKHz9U3), Offset.m281getXimpl(m341mapMKHz9U4)));
        mutableRect.top = Math.min(Math.min(Offset.m282getYimpl(m341mapMKHz9U), Offset.m282getYimpl(m341mapMKHz9U2)), Math.min(Offset.m282getYimpl(m341mapMKHz9U3), Offset.m282getYimpl(m341mapMKHz9U4)));
        mutableRect.right = Math.max(Math.max(Offset.m281getXimpl(m341mapMKHz9U), Offset.m281getXimpl(m341mapMKHz9U2)), Math.max(Offset.m281getXimpl(m341mapMKHz9U3), Offset.m281getXimpl(m341mapMKHz9U4)));
        mutableRect.bottom = Math.max(Math.max(Offset.m282getYimpl(m341mapMKHz9U), Offset.m282getYimpl(m341mapMKHz9U2)), Math.max(Offset.m282getYimpl(m341mapMKHz9U3), Offset.m282getYimpl(m341mapMKHz9U4)));
    }

    /* renamed from: reset-impl, reason: not valid java name */
    public static final void m343resetimpl(float[] fArr) {
        int i = 0;
        while (i < 4) {
            int i2 = 0;
            while (i2 < 4) {
                fArr[(i2 * 4) + i] = i == i2 ? 1.0f : 0.0f;
                i2++;
            }
            i++;
        }
    }

    /* renamed from: rotateZ-impl, reason: not valid java name */
    public static final void m344rotateZimpl(float[] fArr, float f) {
        double d = (f * 3.141592653589793d) / 180.0d;
        float cos = (float) Math.cos(d);
        float sin = (float) Math.sin(d);
        float f2 = fArr[0];
        float f3 = fArr[4];
        float f4 = (sin * f3) + (cos * f2);
        float f5 = -sin;
        float f6 = fArr[1];
        float f7 = fArr[5];
        float f8 = (sin * f7) + (cos * f6);
        float f9 = fArr[2];
        float f10 = fArr[6];
        float f11 = (sin * f10) + (cos * f9);
        float f12 = fArr[3];
        float f13 = fArr[7];
        fArr[0] = f4;
        fArr[1] = f8;
        fArr[2] = f11;
        fArr[3] = (sin * f13) + (cos * f12);
        fArr[4] = (f3 * cos) + (f2 * f5);
        fArr[5] = (f7 * cos) + (f6 * f5);
        fArr[6] = (f10 * cos) + (f9 * f5);
        fArr[7] = (cos * f13) + (f5 * f12);
    }

    /* renamed from: scale-impl, reason: not valid java name */
    public static final void m345scaleimpl(float f, float f2, float f3, float[] fArr) {
        fArr[0] = fArr[0] * f;
        fArr[1] = fArr[1] * f;
        fArr[2] = fArr[2] * f;
        fArr[3] = fArr[3] * f;
        fArr[4] = fArr[4] * f2;
        fArr[5] = fArr[5] * f2;
        fArr[6] = fArr[6] * f2;
        fArr[7] = fArr[7] * f2;
        fArr[8] = fArr[8] * f3;
        fArr[9] = fArr[9] * f3;
        fArr[10] = fArr[10] * f3;
        fArr[11] = fArr[11] * f3;
    }

    /* renamed from: timesAssign-58bKbWc, reason: not valid java name */
    public static final void m346timesAssign58bKbWc(float[] fArr, float[] fArr2) {
        float m322access$dotp89u6pk = ColorKt.m322access$dotp89u6pk(0, 0, fArr, fArr2);
        float m322access$dotp89u6pk2 = ColorKt.m322access$dotp89u6pk(0, 1, fArr, fArr2);
        float m322access$dotp89u6pk3 = ColorKt.m322access$dotp89u6pk(0, 2, fArr, fArr2);
        float m322access$dotp89u6pk4 = ColorKt.m322access$dotp89u6pk(0, 3, fArr, fArr2);
        float m322access$dotp89u6pk5 = ColorKt.m322access$dotp89u6pk(1, 0, fArr, fArr2);
        float m322access$dotp89u6pk6 = ColorKt.m322access$dotp89u6pk(1, 1, fArr, fArr2);
        float m322access$dotp89u6pk7 = ColorKt.m322access$dotp89u6pk(1, 2, fArr, fArr2);
        float m322access$dotp89u6pk8 = ColorKt.m322access$dotp89u6pk(1, 3, fArr, fArr2);
        float m322access$dotp89u6pk9 = ColorKt.m322access$dotp89u6pk(2, 0, fArr, fArr2);
        float m322access$dotp89u6pk10 = ColorKt.m322access$dotp89u6pk(2, 1, fArr, fArr2);
        float m322access$dotp89u6pk11 = ColorKt.m322access$dotp89u6pk(2, 2, fArr, fArr2);
        float m322access$dotp89u6pk12 = ColorKt.m322access$dotp89u6pk(2, 3, fArr, fArr2);
        float m322access$dotp89u6pk13 = ColorKt.m322access$dotp89u6pk(3, 0, fArr, fArr2);
        float m322access$dotp89u6pk14 = ColorKt.m322access$dotp89u6pk(3, 1, fArr, fArr2);
        float m322access$dotp89u6pk15 = ColorKt.m322access$dotp89u6pk(3, 2, fArr, fArr2);
        float m322access$dotp89u6pk16 = ColorKt.m322access$dotp89u6pk(3, 3, fArr, fArr2);
        fArr[0] = m322access$dotp89u6pk;
        fArr[1] = m322access$dotp89u6pk2;
        fArr[2] = m322access$dotp89u6pk3;
        fArr[3] = m322access$dotp89u6pk4;
        fArr[4] = m322access$dotp89u6pk5;
        fArr[5] = m322access$dotp89u6pk6;
        fArr[6] = m322access$dotp89u6pk7;
        fArr[7] = m322access$dotp89u6pk8;
        fArr[8] = m322access$dotp89u6pk9;
        fArr[9] = m322access$dotp89u6pk10;
        fArr[10] = m322access$dotp89u6pk11;
        fArr[11] = m322access$dotp89u6pk12;
        fArr[12] = m322access$dotp89u6pk13;
        fArr[13] = m322access$dotp89u6pk14;
        fArr[14] = m322access$dotp89u6pk15;
        fArr[15] = m322access$dotp89u6pk16;
    }

    /* renamed from: translate-impl, reason: not valid java name */
    public static final void m347translateimpl(float f, float f2, float f3, float[] fArr) {
        float f4 = (fArr[8] * f3) + (fArr[4] * f2) + (fArr[0] * f) + fArr[12];
        float f5 = (fArr[9] * f3) + (fArr[5] * f2) + (fArr[1] * f) + fArr[13];
        float f6 = (fArr[10] * f3) + (fArr[6] * f2) + (fArr[2] * f) + fArr[14];
        float f7 = (fArr[11] * f3) + (fArr[7] * f2) + (fArr[3] * f) + fArr[15];
        fArr[12] = f4;
        fArr[13] = f5;
        fArr[14] = f6;
        fArr[15] = f7;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Matrix) {
            return Intrinsics.areEqual(this.values, ((Matrix) obj).values);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.values);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |");
        float[] fArr = this.values;
        sb.append(fArr[0]);
        sb.append(' ');
        sb.append(fArr[1]);
        sb.append(' ');
        sb.append(fArr[2]);
        sb.append(' ');
        sb.append(fArr[3]);
        sb.append("|\n            |");
        sb.append(fArr[4]);
        sb.append(' ');
        sb.append(fArr[5]);
        sb.append(' ');
        sb.append(fArr[6]);
        sb.append(' ');
        sb.append(fArr[7]);
        sb.append("|\n            |");
        sb.append(fArr[8]);
        sb.append(' ');
        sb.append(fArr[9]);
        sb.append(' ');
        sb.append(fArr[10]);
        sb.append(' ');
        sb.append(fArr[11]);
        sb.append("|\n            |");
        sb.append(fArr[12]);
        sb.append(' ');
        sb.append(fArr[13]);
        sb.append(' ');
        sb.append(fArr[14]);
        sb.append(' ');
        sb.append(fArr[15]);
        sb.append("|\n        ");
        return StringsKt__IndentKt.trimIndent(sb.toString());
    }
}
