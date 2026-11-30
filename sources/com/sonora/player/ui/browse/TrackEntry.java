package com.sonora.player.ui.browse;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import com.sonora.player.library.Track;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TrackEntry {
    public final long key;
    public final int slot;
    public final Track track;

    public TrackEntry(int i, long j, Track track) {
        this.slot = i;
        this.key = j;
        this.track = track;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof TrackEntry) {
            TrackEntry trackEntry = (TrackEntry) obj;
            if (trackEntry.slot == this.slot && trackEntry.key == this.key && Intrinsics.areEqual(trackEntry.track, this.track)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.track.id.hashCode() + Scale$$ExternalSyntheticOutline0.m(this.slot * 31, 31, this.key);
    }
}
