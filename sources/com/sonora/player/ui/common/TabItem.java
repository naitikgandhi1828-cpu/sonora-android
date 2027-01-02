package com.sonora.player.ui.common;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TabItem {
    public final String icon;
    public final String title;

    public TabItem(String str, String str2) {
        this.title = str;
        this.icon = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TabItem)) {
            return false;
        }
        TabItem tabItem = (TabItem) obj;
        return Intrinsics.areEqual(this.title, tabItem.title) && Intrinsics.areEqual(this.icon, tabItem.icon);
    }

    public final int hashCode() {
        return this.icon.hashCode() + (this.title.hashCode() * 31);
    }

    public final String toString() {
        return "TabItem(title=" + this.title + ", icon=" + this.icon + ")";
    }
}
