package com.sonora.player.ui.common;

/* loaded from: classes.dex */
public final class MenuDivider implements MenuEntry {
    public static final MenuDivider INSTANCE = new MenuDivider();

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof MenuDivider);
    }

    public final int hashCode() {
        return 1287734297;
    }

    public final String toString() {
        return "MenuDivider";
    }
}
