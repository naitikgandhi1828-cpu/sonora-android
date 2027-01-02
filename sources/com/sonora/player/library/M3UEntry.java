package com.sonora.player.library;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class M3UEntry {
    public final Double duration;
    public final String path;
    public final String title;

    public M3UEntry(String str, String str2, Double d) {
        this.path = str;
        this.title = str2;
        this.duration = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M3UEntry)) {
            return false;
        }
        M3UEntry m3UEntry = (M3UEntry) obj;
        return Intrinsics.areEqual(this.path, m3UEntry.path) && Intrinsics.areEqual(this.title, m3UEntry.title) && Intrinsics.areEqual(this.duration, m3UEntry.duration);
    }

    public final int hashCode() {
        int hashCode = this.path.hashCode() * 31;
        String str = this.title;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Double d = this.duration;
        return hashCode2 + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        return "M3UEntry(path=" + this.path + ", title=" + this.title + ", duration=" + this.duration + ")";
    }
}
