package com.sonora.player.library;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GenreGroup {
    public final String artworkKey;
    public final String id;
    public final String name;
    public final ArrayList trackIds;

    public GenreGroup(String str, String str2, String str3, ArrayList trackIds) {
        Intrinsics.checkNotNullParameter(trackIds, "trackIds");
        this.id = str;
        this.name = str2;
        this.trackIds = trackIds;
        this.artworkKey = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GenreGroup)) {
            return false;
        }
        GenreGroup genreGroup = (GenreGroup) obj;
        return this.id.equals(genreGroup.id) && this.name.equals(genreGroup.name) && Intrinsics.areEqual(this.trackIds, genreGroup.trackIds) && Intrinsics.areEqual(this.artworkKey, genreGroup.artworkKey);
    }

    public final int hashCode() {
        int hashCode = (this.trackIds.hashCode() + Scale$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.name)) * 31;
        String str = this.artworkKey;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GenreGroup(id=");
        sb.append(this.id);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", trackIds=");
        sb.append(this.trackIds);
        sb.append(", artworkKey=");
        return Scale$$ExternalSyntheticOutline0.m(sb, this.artworkKey, ")");
    }
}
