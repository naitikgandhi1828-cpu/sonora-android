package com.sonora.player.ui.common;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MenuSubmenu implements MenuEntry {
    public final String icon;
    public final List items;
    public final String label;

    public MenuSubmenu(String str, String str2, List list) {
        this.label = str;
        this.icon = str2;
        this.items = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MenuSubmenu)) {
            return false;
        }
        MenuSubmenu menuSubmenu = (MenuSubmenu) obj;
        return Intrinsics.areEqual(this.label, menuSubmenu.label) && Intrinsics.areEqual(this.icon, menuSubmenu.icon) && Intrinsics.areEqual(this.items, menuSubmenu.items);
    }

    public final int hashCode() {
        int hashCode = this.label.hashCode() * 31;
        String str = this.icon;
        return this.items.hashCode() + ((hashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "MenuSubmenu(label=" + this.label + ", icon=" + this.icon + ", items=" + this.items + ")";
    }
}
