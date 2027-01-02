package com.sonora.player.library;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ArtistGroup {
    public final int albumCount;
    public final String artworkKey;
    public final String id;
    public final String name;
    public final ArrayList trackIds;

    public ArtistGroup(String str, String str2, int i, ArrayList trackIds, String str3) {
        Intrinsics.checkNotNullParameter(trackIds, "trackIds");
        this.id = str;
        this.name = str2;
        this.albumCount = i;
        this.trackIds = trackIds;
        this.artworkKey = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ArtistGroup)) {
            return false;
        }
        ArtistGroup artistGroup = (ArtistGroup) obj;
        return this.id.equals(artistGroup.id) && this.name.equals(artistGroup.name) && this.albumCount == artistGroup.albumCount && Intrinsics.areEqual(this.trackIds, artistGroup.trackIds) && Intrinsics.areEqual(this.artworkKey, artistGroup.artworkKey);
    }

    public final int hashCode() {
        int hashCode = (this.trackIds.hashCode() + Transition$$ExternalSyntheticOutline0.m(this.albumCount, Scale$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.name), 31)) * 31;
        String str = this.artworkKey;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ArtistGroup(id=");
        sb.append(this.id);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", albumCount=");
        sb.append(this.albumCount);
        sb.append(", trackIds=");
        sb.append(this.trackIds);
        sb.append(", artworkKey=");
        return Scale$$ExternalSyntheticOutline0.m(sb, this.artworkKey, ")");
    }
}
