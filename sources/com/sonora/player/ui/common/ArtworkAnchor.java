package com.sonora.player.ui.common;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.media3.extractor.ts.TsUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ArtworkAnchor {
    public LayoutCoordinates coordinates;
    public float cornerFraction;
    public final ParcelableSnapshotMutableState hidden$delegate = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, NeverEqualPolicy.INSTANCE$3);
    public float insetFraction = 1.0f;
    public float rotation;
    public float scrim;

    public ArtworkAnchor(ArtworkAnchorKind artworkAnchorKind) {
    }

    public final boolean readBounds(LayoutCoordinates reference, float[] out) {
        Intrinsics.checkNotNullParameter(reference, "reference");
        Intrinsics.checkNotNullParameter(out, "out");
        LayoutCoordinates layoutCoordinates = this.coordinates;
        if (layoutCoordinates == null || !layoutCoordinates.isAttached() || !reference.isAttached() || !LayoutIdKt.findRootCoordinates(layoutCoordinates).equals(LayoutIdKt.findRootCoordinates(reference))) {
            return false;
        }
        float mo420getSizeYbymL2g = (int) (layoutCoordinates.mo420getSizeYbymL2g() >> 32);
        float mo420getSizeYbymL2g2 = (int) (layoutCoordinates.mo420getSizeYbymL2g() & 4294967295L);
        if (mo420getSizeYbymL2g > 0.0f && mo420getSizeYbymL2g2 > 0.0f) {
            long mo421localPositionOfR5De75A = reference.mo421localPositionOfR5De75A(layoutCoordinates, 0L);
            long mo421localPositionOfR5De75A2 = reference.mo421localPositionOfR5De75A(layoutCoordinates, TsUtil.Offset(mo420getSizeYbymL2g, mo420getSizeYbymL2g2));
            float min = Math.min(Offset.m281getXimpl(mo421localPositionOfR5De75A), Offset.m281getXimpl(mo421localPositionOfR5De75A2));
            float min2 = Math.min(Offset.m282getYimpl(mo421localPositionOfR5De75A), Offset.m282getYimpl(mo421localPositionOfR5De75A2));
            float max = Math.max(Offset.m281getXimpl(mo421localPositionOfR5De75A), Offset.m281getXimpl(mo421localPositionOfR5De75A2));
            float max2 = Math.max(Offset.m282getYimpl(mo421localPositionOfR5De75A), Offset.m282getYimpl(mo421localPositionOfR5De75A2));
            float f = this.insetFraction;
            if (f < 1.0f) {
                float f2 = 2;
                float f3 = (min + max) / f2;
                float f4 = (min2 + max2) / f2;
                float f5 = ((max - min) * f) / f2;
                float f6 = ((max2 - min2) * f) / f2;
                min = f3 - f5;
                max = f5 + f3;
                min2 = f4 - f6;
                max2 = f6 + f4;
            }
            out[0] = min;
            out[1] = min2;
            out[2] = max;
            out[3] = max2;
            return true;
        }
        return false;
    }

    public final void setHidden(boolean z) {
        this.hidden$delegate.setValue(Boolean.valueOf(z));
    }
}
