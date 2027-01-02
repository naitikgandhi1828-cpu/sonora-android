package androidx.compose.ui.unit;

import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.unit.fontscaling.FontScaleConverter;
import androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.tracing.Trace;

/* loaded from: classes.dex */
public interface Density {
    float getDensity();

    float getFontScale();

    /* renamed from: roundToPx-0680j_4 */
    default int mo53roundToPx0680j_4(float f) {
        float mo59toPx0680j_4 = mo59toPx0680j_4(f);
        if (Float.isInfinite(mo59toPx0680j_4)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(mo59toPx0680j_4);
    }

    /* renamed from: toDp-GaN1DYA */
    default float mo54toDpGaN1DYA(long j) {
        if (!TextUnitType.m594equalsimpl0(TextUnit.m589getTypeUIouoOA(j), 4294967296L)) {
            throw new IllegalStateException("Only Sp can convert to Px");
        }
        float[] fArr = FontScaleConverterFactory.CommonFontSizes;
        if (getFontScale() < 1.03f) {
            return getFontScale() * TextUnit.m590getValueimpl(j);
        }
        FontScaleConverter forScale = FontScaleConverterFactory.forScale(getFontScale());
        if (forScale != null) {
            return forScale.convertSpToDp(TextUnit.m590getValueimpl(j));
        }
        return getFontScale() * TextUnit.m590getValueimpl(j);
    }

    /* renamed from: toDp-u2uoSUM */
    default float mo56toDpu2uoSUM(int i) {
        return i / getDensity();
    }

    /* renamed from: toDpSize-k-rfVVM */
    default long mo57toDpSizekrfVVM(long j) {
        if (j != 9205357640488583168L) {
            return Trace.m640DpSizeYgX7TsA(mo55toDpu2uoSUM(Size.m294getWidthimpl(j)), mo55toDpu2uoSUM(Size.m292getHeightimpl(j)));
        }
        return 9205357640488583168L;
    }

    /* renamed from: toPx--R2X_6o */
    default float mo58toPxR2X_6o(long j) {
        if (TextUnitType.m594equalsimpl0(TextUnit.m589getTypeUIouoOA(j), 4294967296L)) {
            return mo59toPx0680j_4(mo54toDpGaN1DYA(j));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    /* renamed from: toPx-0680j_4 */
    default float mo59toPx0680j_4(float f) {
        return getDensity() * f;
    }

    /* renamed from: toSize-XkaWNTQ */
    default long mo60toSizeXkaWNTQ(long j) {
        if (j != 9205357640488583168L) {
            return FragmentManager$FragmentIntentSenderContract.Size(mo59toPx0680j_4(DpSize.m576getWidthD9Ej5fM(j)), mo59toPx0680j_4(DpSize.m575getHeightD9Ej5fM(j)));
        }
        return 9205357640488583168L;
    }

    /* renamed from: toSp-0xMU5do */
    default long mo61toSp0xMU5do(float f) {
        float[] fArr = FontScaleConverterFactory.CommonFontSizes;
        if (!(getFontScale() >= 1.03f)) {
            return TextUnitKt.pack(f / getFontScale(), 4294967296L);
        }
        FontScaleConverter forScale = FontScaleConverterFactory.forScale(getFontScale());
        return TextUnitKt.pack(forScale != null ? forScale.convertDpToSp(f) : f / getFontScale(), 4294967296L);
    }

    /* renamed from: toSp-kPz2Gy4 */
    default long mo62toSpkPz2Gy4(float f) {
        return mo61toSp0xMU5do(mo55toDpu2uoSUM(f));
    }

    /* renamed from: toDp-u2uoSUM */
    default float mo55toDpu2uoSUM(float f) {
        return f / getDensity();
    }
}
