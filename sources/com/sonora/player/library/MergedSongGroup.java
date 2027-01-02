package com.sonora.player.library;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MergedSongGroup {
    public final ArrayList copies;
    public final String keeper;

    public MergedSongGroup(String keeper, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(keeper, "keeper");
        this.keeper = keeper;
        this.copies = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MergedSongGroup)) {
            return false;
        }
        MergedSongGroup mergedSongGroup = (MergedSongGroup) obj;
        return Intrinsics.areEqual(this.keeper, mergedSongGroup.keeper) && this.copies.equals(mergedSongGroup.copies);
    }

    public final int hashCode() {
        return this.copies.hashCode() + (this.keeper.hashCode() * 31);
    }

    public final String toString() {
        return "MergedSongGroup(keeper=" + this.keeper + ", copies=" + this.copies + ")";
    }
}
