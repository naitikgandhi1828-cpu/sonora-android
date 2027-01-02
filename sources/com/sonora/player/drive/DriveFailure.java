package com.sonora.player.drive;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import coil.util.Lifecycles;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DriveFailure {
    public final String id;
    public final String message;
    public final String name;

    public DriveFailure(String name, String message) {
        String newId = Lifecycles.newId();
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(message, "message");
        this.name = name;
        this.message = message;
        this.id = newId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DriveFailure)) {
            return false;
        }
        DriveFailure driveFailure = (DriveFailure) obj;
        return Intrinsics.areEqual(this.name, driveFailure.name) && Intrinsics.areEqual(this.message, driveFailure.message) && Intrinsics.areEqual(this.id, driveFailure.id);
    }

    public final int hashCode() {
        return this.id.hashCode() + Scale$$ExternalSyntheticOutline0.m(this.name.hashCode() * 31, 31, this.message);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DriveFailure(name=");
        sb.append(this.name);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", id=");
        return Scale$$ExternalSyntheticOutline0.m(sb, this.id, ")");
    }
}
