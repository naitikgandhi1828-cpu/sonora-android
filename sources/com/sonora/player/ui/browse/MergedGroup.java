package com.sonora.player.ui.browse;

import com.sonora.player.library.Track;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class MergedGroup {
    public final ArrayList copyIds;
    public final Track keeper;

    public MergedGroup(Track track, ArrayList arrayList) {
        this.keeper = track;
        this.copyIds = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof MergedGroup) {
            MergedGroup mergedGroup = (MergedGroup) obj;
            if (mergedGroup.keeper.equals(this.keeper) && mergedGroup.copyIds.equals(this.copyIds)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.keeper.id.hashCode();
    }
}
