package com.sonora.player.core;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;

/* loaded from: classes.dex */
public final class AppIcon {
    public final int darkRes;
    public final String id;
    public final int lightRes;
    public final String name;

    public AppIcon(int i, int i2, String str, String str2) {
        this.id = str;
        this.name = str2;
        this.lightRes = i;
        this.darkRes = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppIcon)) {
            return false;
        }
        AppIcon appIcon = (AppIcon) obj;
        return this.id.equals(appIcon.id) && this.name.equals(appIcon.name) && this.lightRes == appIcon.lightRes && this.darkRes == appIcon.darkRes;
    }

    public final int hashCode() {
        return Integer.hashCode(this.darkRes) + Transition$$ExternalSyntheticOutline0.m(this.lightRes, Scale$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.name), 31);
    }

    public final String toString() {
        return "AppIcon(id=" + this.id + ", name=" + this.name + ", lightRes=" + this.lightRes + ", darkRes=" + this.darkRes + ")";
    }
}
