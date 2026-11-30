package androidx.compose.material.ripple;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.unit.Density;
import androidx.media3.extractor.ts.TsUtil;

/* loaded from: classes.dex */
public abstract class RippleAnimationKt {
    public static final float BoundedRippleExtraRadius = 10;

    /* renamed from: getRippleEndRadius-cSwnlzA, reason: not valid java name */
    public static final float m191getRippleEndRadiuscSwnlzA(Density density, boolean z, long j) {
        float m280getDistanceimpl = Offset.m280getDistanceimpl(TsUtil.Offset(Size.m294getWidthimpl(j), Size.m292getHeightimpl(j))) / 2.0f;
        return z ? m280getDistanceimpl + density.mo59toPx0680j_4(BoundedRippleExtraRadius) : m280getDistanceimpl;
    }
}
