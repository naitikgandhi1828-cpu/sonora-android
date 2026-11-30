package com.sonora.player.tags;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FileTags {
    public final boolean hasArtwork;
    public final Double peakTrack;
    public final Double replayGainAlbum;
    public final Double replayGainTrack;
    public final TagSet tags;

    public FileTags(TagSet tagSet, Double d, Double d2, boolean z, Double d3) {
        this.tags = tagSet;
        this.replayGainTrack = d;
        this.replayGainAlbum = d2;
        this.hasArtwork = z;
        this.peakTrack = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FileTags)) {
            return false;
        }
        FileTags fileTags = (FileTags) obj;
        return Intrinsics.areEqual(this.tags, fileTags.tags) && Intrinsics.areEqual(this.replayGainTrack, fileTags.replayGainTrack) && Intrinsics.areEqual(this.replayGainAlbum, fileTags.replayGainAlbum) && this.hasArtwork == fileTags.hasArtwork && Intrinsics.areEqual(this.peakTrack, fileTags.peakTrack);
    }

    public final int hashCode() {
        int hashCode = this.tags.hashCode() * 31;
        Double d = this.replayGainTrack;
        int hashCode2 = (hashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.replayGainAlbum;
        int m = Scale$$ExternalSyntheticOutline0.m((hashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31, 31, this.hasArtwork);
        Double d3 = this.peakTrack;
        return m + (d3 != null ? d3.hashCode() : 0);
    }

    public final String toString() {
        return "FileTags(tags=" + this.tags + ", replayGainTrack=" + this.replayGainTrack + ", replayGainAlbum=" + this.replayGainAlbum + ", hasArtwork=" + this.hasArtwork + ", peakTrack=" + this.peakTrack + ")";
    }
}
