package com.sonora.player.library;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class IndexResult {
    public final boolean cancelled;
    public final List playlists;
    public final boolean reachable;
    public final int scannedFileCount;
    public final List skipped;
    public final List tracks;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.collections.EmptyList] */
    public IndexResult(ArrayList tracks, ArrayList playlists, ArrayList skipped, int i, boolean z, int i2) {
        int i3 = i2 & 1;
        ?? r1 = EmptyList.INSTANCE;
        tracks = i3 != 0 ? r1 : tracks;
        playlists = (i2 & 2) != 0 ? r1 : playlists;
        skipped = (i2 & 4) != 0 ? r1 : skipped;
        i = (i2 & 8) != 0 ? 0 : i;
        z = (i2 & 16) != 0 ? false : z;
        boolean z2 = (i2 & 32) != 0;
        Intrinsics.checkNotNullParameter(tracks, "tracks");
        Intrinsics.checkNotNullParameter(playlists, "playlists");
        Intrinsics.checkNotNullParameter(skipped, "skipped");
        this.tracks = tracks;
        this.playlists = playlists;
        this.skipped = skipped;
        this.scannedFileCount = i;
        this.cancelled = z;
        this.reachable = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IndexResult)) {
            return false;
        }
        IndexResult indexResult = (IndexResult) obj;
        return Intrinsics.areEqual(this.tracks, indexResult.tracks) && Intrinsics.areEqual(this.playlists, indexResult.playlists) && Intrinsics.areEqual(this.skipped, indexResult.skipped) && this.scannedFileCount == indexResult.scannedFileCount && this.cancelled == indexResult.cancelled && this.reachable == indexResult.reachable;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.reachable) + Scale$$ExternalSyntheticOutline0.m(Transition$$ExternalSyntheticOutline0.m(this.scannedFileCount, (this.skipped.hashCode() + ((this.playlists.hashCode() + (this.tracks.hashCode() * 31)) * 31)) * 31, 31), 31, this.cancelled);
    }

    public final String toString() {
        return "IndexResult(tracks=" + this.tracks + ", playlists=" + this.playlists + ", skipped=" + this.skipped + ", scannedFileCount=" + this.scannedFileCount + ", cancelled=" + this.cancelled + ", reachable=" + this.reachable + ")";
    }
}
