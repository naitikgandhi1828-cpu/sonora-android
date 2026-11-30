package com.sonora.player.ui.common;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ToastMessage {
    public final long durationMillis;
    public final String icon;
    public final long id;
    public final String text;

    public ToastMessage(long j, String text, String str, long j2) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.id = j;
        this.text = text;
        this.icon = str;
        this.durationMillis = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ToastMessage)) {
            return false;
        }
        ToastMessage toastMessage = (ToastMessage) obj;
        return this.id == toastMessage.id && Intrinsics.areEqual(this.text, toastMessage.text) && Intrinsics.areEqual(this.icon, toastMessage.icon) && this.durationMillis == toastMessage.durationMillis;
    }

    public final int hashCode() {
        int m = Scale$$ExternalSyntheticOutline0.m(Long.hashCode(this.id) * 31, 31, this.text);
        String str = this.icon;
        return Long.hashCode(this.durationMillis) + ((m + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "ToastMessage(id=" + this.id + ", text=" + this.text + ", icon=" + this.icon + ", durationMillis=" + this.durationMillis + ")";
    }
}
