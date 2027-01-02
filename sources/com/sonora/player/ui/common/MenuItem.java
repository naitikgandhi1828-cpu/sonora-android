package com.sonora.player.ui.common;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import com.sonora.player.App$$ExternalSyntheticLambda3;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MenuItem implements MenuEntry {
    public final boolean checked;
    public final boolean destructive;
    public final boolean enabled;
    public final String icon;
    public final String label;
    public final Function0 onClick;

    public MenuItem(String label, String str, boolean z, boolean z2, boolean z3, Function0 onClick) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.label = label;
        this.icon = str;
        this.destructive = z;
        this.enabled = z2;
        this.checked = z3;
        this.onClick = onClick;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MenuItem)) {
            return false;
        }
        MenuItem menuItem = (MenuItem) obj;
        return Intrinsics.areEqual(this.label, menuItem.label) && Intrinsics.areEqual(this.icon, menuItem.icon) && this.destructive == menuItem.destructive && this.enabled == menuItem.enabled && this.checked == menuItem.checked && Intrinsics.areEqual(this.onClick, menuItem.onClick);
    }

    public final int hashCode() {
        int hashCode = this.label.hashCode() * 31;
        String str = this.icon;
        return this.onClick.hashCode() + Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m((hashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.destructive), 31, this.enabled), 31, this.checked);
    }

    public final String toString() {
        return "MenuItem(label=" + this.label + ", icon=" + this.icon + ", destructive=" + this.destructive + ", enabled=" + this.enabled + ", checked=" + this.checked + ", onClick=" + this.onClick + ")";
    }

    public /* synthetic */ MenuItem(String str, String str2, boolean z, Function0 function0, int i) {
        this(str, (i & 2) != 0 ? null : str2, false, (i & 8) != 0, (i & 16) != 0 ? false : z, (i & 32) != 0 ? new App$$ExternalSyntheticLambda3(24) : function0);
    }
}
