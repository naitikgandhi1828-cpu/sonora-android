package com.sonora.player.drive;

import coil.util.Contexts;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DriveItemState$Downloading extends Contexts {
    public final Double fraction;

    public DriveItemState$Downloading(Double d) {
        this.fraction = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DriveItemState$Downloading) && Intrinsics.areEqual(this.fraction, ((DriveItemState$Downloading) obj).fraction);
    }

    public final int hashCode() {
        Double d = this.fraction;
        if (d == null) {
            return 0;
        }
        return d.hashCode();
    }

    public final String toString() {
        return "Downloading(fraction=" + this.fraction + ")";
    }
}
