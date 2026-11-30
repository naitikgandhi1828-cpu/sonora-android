package com.sonora.player.ui.common;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MenuSection implements MenuEntry {
    public final List items;
    public final String title;

    public MenuSection(String str, List list) {
        this.title = str;
        this.items = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MenuSection)) {
            return false;
        }
        MenuSection menuSection = (MenuSection) obj;
        return Intrinsics.areEqual(this.title, menuSection.title) && Intrinsics.areEqual(this.items, menuSection.items);
    }

    public final int hashCode() {
        String str = this.title;
        return this.items.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "MenuSection(title=" + this.title + ", items=" + this.items + ")";
    }
}
