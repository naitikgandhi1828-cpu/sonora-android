package com.sonora.player.ui.common;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import com.sonora.player.App$$ExternalSyntheticLambda3;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AlertButton {
    public final boolean enabled;
    public final String label;
    public final Function0 onClick;
    public final ButtonRole role;

    public AlertButton(String label, ButtonRole role, Function0 onClick, int i) {
        role = (i & 2) != 0 ? ButtonRole.normal : role;
        onClick = (i & 8) != 0 ? new App$$ExternalSyntheticLambda3(24) : onClick;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.label = label;
        this.role = role;
        this.enabled = true;
        this.onClick = onClick;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AlertButton)) {
            return false;
        }
        AlertButton alertButton = (AlertButton) obj;
        return Intrinsics.areEqual(this.label, alertButton.label) && this.role == alertButton.role && this.enabled == alertButton.enabled && Intrinsics.areEqual(this.onClick, alertButton.onClick);
    }

    public final int hashCode() {
        return this.onClick.hashCode() + Scale$$ExternalSyntheticOutline0.m((this.role.hashCode() + (this.label.hashCode() * 31)) * 31, 31, this.enabled);
    }

    public final String toString() {
        return "AlertButton(label=" + this.label + ", role=" + this.role + ", enabled=" + this.enabled + ", onClick=" + this.onClick + ")";
    }
}
