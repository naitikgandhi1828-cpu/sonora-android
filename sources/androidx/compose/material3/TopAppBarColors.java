package androidx.compose.material3;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.graphics.colorspace.Oklab;
import androidx.compose.ui.util.MathHelpersKt;

/* loaded from: classes.dex */
public final class TopAppBarColors {
    public final long actionIconContentColor;
    public final long containerColor;
    public final long navigationIconContentColor;
    public final long scrolledContainerColor;
    public final long titleContentColor;

    public TopAppBarColors(long j, long j2, long j3, long j4, long j5) {
        this.containerColor = j;
        this.scrolledContainerColor = j2;
        this.navigationIconContentColor = j3;
        this.titleContentColor = j4;
        this.actionIconContentColor = j5;
    }

    /* renamed from: containerColor-vNxB06k$material3_release, reason: not valid java name */
    public final long m228containerColorvNxB06k$material3_release(float f) {
        float transform = EasingKt.FastOutLinearInEasing.transform(f);
        Oklab oklab = ColorSpaces.Oklab;
        long m312convertvNxB06k = Color.m312convertvNxB06k(this.containerColor, oklab);
        long j = this.scrolledContainerColor;
        long m312convertvNxB06k2 = Color.m312convertvNxB06k(j, oklab);
        float m315getAlphaimpl = Color.m315getAlphaimpl(m312convertvNxB06k);
        float m319getRedimpl = Color.m319getRedimpl(m312convertvNxB06k);
        float m318getGreenimpl = Color.m318getGreenimpl(m312convertvNxB06k);
        float m316getBlueimpl = Color.m316getBlueimpl(m312convertvNxB06k);
        float m315getAlphaimpl2 = Color.m315getAlphaimpl(m312convertvNxB06k2);
        float m319getRedimpl2 = Color.m319getRedimpl(m312convertvNxB06k2);
        float m318getGreenimpl2 = Color.m318getGreenimpl(m312convertvNxB06k2);
        float m316getBlueimpl2 = Color.m316getBlueimpl(m312convertvNxB06k2);
        if (transform < 0.0f) {
            transform = 0.0f;
        }
        if (transform > 1.0f) {
            transform = 1.0f;
        }
        return Color.m312convertvNxB06k(ColorKt.UncheckedColor(MathHelpersKt.lerp(m319getRedimpl, m319getRedimpl2, transform), MathHelpersKt.lerp(m318getGreenimpl, m318getGreenimpl2, transform), MathHelpersKt.lerp(m316getBlueimpl, m316getBlueimpl2, transform), MathHelpersKt.lerp(m315getAlphaimpl, m315getAlphaimpl2, transform), oklab), Color.m317getColorSpaceimpl(j));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof TopAppBarColors)) {
            return false;
        }
        TopAppBarColors topAppBarColors = (TopAppBarColors) obj;
        return Color.m314equalsimpl0(this.containerColor, topAppBarColors.containerColor) && Color.m314equalsimpl0(this.scrolledContainerColor, topAppBarColors.scrolledContainerColor) && Color.m314equalsimpl0(this.navigationIconContentColor, topAppBarColors.navigationIconContentColor) && Color.m314equalsimpl0(this.titleContentColor, topAppBarColors.titleContentColor) && Color.m314equalsimpl0(this.actionIconContentColor, topAppBarColors.actionIconContentColor);
    }

    public final int hashCode() {
        int i = Color.$r8$clinit;
        return Long.hashCode(this.actionIconContentColor) + Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Long.hashCode(this.containerColor) * 31, 31, this.scrolledContainerColor), 31, this.navigationIconContentColor), 31, this.titleContentColor);
    }
}
