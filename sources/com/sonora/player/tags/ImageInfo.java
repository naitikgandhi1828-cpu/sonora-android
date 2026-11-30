package com.sonora.player.tags;

import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ImageInfo {
    public final boolean hasAlpha;
    public final int height;
    public final String mime;
    public final int width;

    public ImageInfo(String str, int i, int i2, boolean z) {
        this.mime = str;
        this.width = i;
        this.height = i2;
        this.hasAlpha = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageInfo)) {
            return false;
        }
        ImageInfo imageInfo = (ImageInfo) obj;
        return Intrinsics.areEqual(this.mime, imageInfo.mime) && this.width == imageInfo.width && this.height == imageInfo.height && this.hasAlpha == imageInfo.hasAlpha;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.hasAlpha) + Transition$$ExternalSyntheticOutline0.m(this.height, Transition$$ExternalSyntheticOutline0.m(this.width, this.mime.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "ImageInfo(mime=" + this.mime + ", width=" + this.width + ", height=" + this.height + ", hasAlpha=" + this.hasAlpha + ")";
    }
}
