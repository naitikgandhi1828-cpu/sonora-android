package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public class Connector {
    public final ColorSpace destination;
    public final float[] transform;
    public final ColorSpace transformDestination;
    public final ColorSpace transformSource;

    public final class RgbConnector extends Connector {
        public final Rgb mDestination;
        public final Rgb mSource;
        public final float[] mTransform;

        public RgbConnector(Rgb rgb, Rgb rgb2, int i) {
            super(rgb2, rgb, rgb2, null);
            float[] mul3x3;
            this.mSource = rgb;
            this.mDestination = rgb2;
            WhitePoint whitePoint = rgb2.whitePoint;
            WhitePoint whitePoint2 = rgb.whitePoint;
            boolean compare = Illuminant.compare(whitePoint2, whitePoint);
            float[] fArr = rgb.transform;
            float[] fArr2 = rgb2.inverseTransform;
            if (compare) {
                mul3x3 = Illuminant.mul3x3(fArr2, fArr);
            } else {
                float[] xyz$ui_graphics_release = whitePoint2.toXyz$ui_graphics_release();
                WhitePoint whitePoint3 = rgb2.whitePoint;
                float[] xyz$ui_graphics_release2 = whitePoint3.toXyz$ui_graphics_release();
                WhitePoint whitePoint4 = Illuminant.D50;
                boolean compare2 = Illuminant.compare(whitePoint2, whitePoint4);
                float[] fArr3 = Illuminant.D50Xyz;
                float[] fArr4 = Adaptation$Companion$Bradford$1.Bradford.transform;
                if (!compare2) {
                    float[] copyOf = Arrays.copyOf(fArr3, 3);
                    Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(this, size)");
                    fArr = Illuminant.mul3x3(Illuminant.chromaticAdaptation(fArr4, xyz$ui_graphics_release, copyOf), fArr);
                }
                if (!Illuminant.compare(whitePoint3, whitePoint4)) {
                    float[] copyOf2 = Arrays.copyOf(fArr3, 3);
                    Intrinsics.checkNotNullExpressionValue(copyOf2, "copyOf(this, size)");
                    fArr2 = Illuminant.inverse3x3(Illuminant.mul3x3(Illuminant.chromaticAdaptation(fArr4, xyz$ui_graphics_release2, copyOf2), rgb2.transform));
                }
                mul3x3 = Illuminant.mul3x3(fArr2, i == 3 ? Illuminant.mul3x3Diag(new float[]{xyz$ui_graphics_release[0] / xyz$ui_graphics_release2[0], xyz$ui_graphics_release[1] / xyz$ui_graphics_release2[1], xyz$ui_graphics_release[2] / xyz$ui_graphics_release2[2]}, fArr) : fArr);
            }
            this.mTransform = mul3x3;
        }

        @Override // androidx.compose.ui.graphics.colorspace.Connector
        /* renamed from: transformToColor-l2rxGTc$ui_graphics_release */
        public final long mo362transformToColorl2rxGTc$ui_graphics_release(long j) {
            float m319getRedimpl = Color.m319getRedimpl(j);
            float m318getGreenimpl = Color.m318getGreenimpl(j);
            float m316getBlueimpl = Color.m316getBlueimpl(j);
            float m315getAlphaimpl = Color.m315getAlphaimpl(j);
            Rgb$$ExternalSyntheticLambda0 rgb$$ExternalSyntheticLambda0 = this.mSource.eotfFunc;
            float invoke = (float) rgb$$ExternalSyntheticLambda0.invoke(m319getRedimpl);
            float invoke2 = (float) rgb$$ExternalSyntheticLambda0.invoke(m318getGreenimpl);
            float invoke3 = (float) rgb$$ExternalSyntheticLambda0.invoke(m316getBlueimpl);
            float[] fArr = this.mTransform;
            float f = (fArr[6] * invoke3) + (fArr[3] * invoke2) + (fArr[0] * invoke);
            float f2 = (fArr[7] * invoke3) + (fArr[4] * invoke2) + (fArr[1] * invoke);
            float f3 = (fArr[8] * invoke3) + (fArr[5] * invoke2) + (fArr[2] * invoke);
            Rgb rgb = this.mDestination;
            float invoke4 = (float) rgb.oetfFunc.invoke(f);
            Rgb$$ExternalSyntheticLambda0 rgb$$ExternalSyntheticLambda02 = rgb.oetfFunc;
            return ColorKt.Color(invoke4, (float) rgb$$ExternalSyntheticLambda02.invoke(f2), (float) rgb$$ExternalSyntheticLambda02.invoke(f3), m315getAlphaimpl, rgb);
        }
    }

    public Connector(ColorSpace colorSpace, ColorSpace colorSpace2, ColorSpace colorSpace3, float[] fArr) {
        this.destination = colorSpace;
        this.transformSource = colorSpace2;
        this.transformDestination = colorSpace3;
        this.transform = fArr;
    }

    /* renamed from: transformToColor-l2rxGTc$ui_graphics_release, reason: not valid java name */
    public long mo362transformToColorl2rxGTc$ui_graphics_release(long j) {
        float m319getRedimpl = Color.m319getRedimpl(j);
        float m318getGreenimpl = Color.m318getGreenimpl(j);
        float m316getBlueimpl = Color.m316getBlueimpl(j);
        float m315getAlphaimpl = Color.m315getAlphaimpl(j);
        ColorSpace colorSpace = this.transformSource;
        long xy$ui_graphics_release = colorSpace.toXy$ui_graphics_release(m319getRedimpl, m318getGreenimpl, m316getBlueimpl);
        float intBitsToFloat = Float.intBitsToFloat((int) (xy$ui_graphics_release >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (xy$ui_graphics_release & 4294967295L));
        float z$ui_graphics_release = colorSpace.toZ$ui_graphics_release(m319getRedimpl, m318getGreenimpl, m316getBlueimpl);
        float[] fArr = this.transform;
        if (fArr != null) {
            intBitsToFloat *= fArr[0];
            intBitsToFloat2 *= fArr[1];
            z$ui_graphics_release *= fArr[2];
        }
        float f = intBitsToFloat;
        float f2 = intBitsToFloat2;
        return this.transformDestination.mo361xyzaToColorJlNiLsg$ui_graphics_release(f, f2, z$ui_graphics_release, m315getAlphaimpl, this.destination);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Connector(ColorSpace colorSpace, ColorSpace colorSpace2, int i) {
        this(colorSpace2, r4, r5, r8);
        long j = colorSpace.model;
        long j2 = ColorModel.Rgb;
        ColorSpace adapt$default = ColorModel.m359equalsimpl0(j, j2) ? Illuminant.adapt$default(colorSpace) : colorSpace;
        ColorSpace adapt$default2 = ColorModel.m359equalsimpl0(colorSpace2.model, j2) ? Illuminant.adapt$default(colorSpace2) : colorSpace2;
        float[] fArr = null;
        if (i == 3) {
            boolean m359equalsimpl0 = ColorModel.m359equalsimpl0(colorSpace.model, j2);
            boolean m359equalsimpl02 = ColorModel.m359equalsimpl0(colorSpace2.model, j2);
            if ((!m359equalsimpl0 || !m359equalsimpl02) && (m359equalsimpl0 || m359equalsimpl02)) {
                colorSpace = m359equalsimpl0 ? colorSpace : colorSpace2;
                float[] fArr2 = Illuminant.D50Xyz;
                WhitePoint whitePoint = ((Rgb) colorSpace).whitePoint;
                float[] xyz$ui_graphics_release = m359equalsimpl0 ? whitePoint.toXyz$ui_graphics_release() : fArr2;
                fArr2 = m359equalsimpl02 ? whitePoint.toXyz$ui_graphics_release() : fArr2;
                fArr = new float[]{xyz$ui_graphics_release[0] / fArr2[0], xyz$ui_graphics_release[1] / fArr2[1], xyz$ui_graphics_release[2] / fArr2[2]};
            }
        }
    }
}
