package com.sonora.player.library;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import coil.util.Lifecycles;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.StringSerializer;

/* loaded from: classes.dex */
public final class Playlist {
    public final long dateCreated;
    public final long dateModified;
    public final String id;
    public final String importedFrom;
    public final String name;
    public final List trackIds;
    public static final Companion Companion = new Companion();
    public static final KSerializer[] $childSerializers = {null, null, new ArrayListSerializer(StringSerializer.INSTANCE), null, null, null};

    public final class Companion {
        public final KSerializer serializer() {
            return Playlist$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Playlist(int i, String str, String str2, List list, long j, long j2, String str3) {
        if (2 != (i & 2)) {
            EnumsKt.throwMissingFieldException(i, 2, Playlist$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.id = (i & 1) == 0 ? Lifecycles.newId() : str;
        this.name = str2;
        if ((i & 4) == 0) {
            this.trackIds = EmptyList.INSTANCE;
        } else {
            this.trackIds = list;
        }
        if ((i & 8) == 0) {
            this.dateCreated = System.currentTimeMillis();
        } else {
            this.dateCreated = j;
        }
        if ((i & 16) == 0) {
            this.dateModified = System.currentTimeMillis();
        } else {
            this.dateModified = j2;
        }
        if ((i & 32) == 0) {
            this.importedFrom = null;
        } else {
            this.importedFrom = str3;
        }
    }

    public static Playlist copy$default(Playlist playlist, String str, List list, long j, int i) {
        String id = playlist.id;
        if ((i & 2) != 0) {
            str = playlist.name;
        }
        String name = str;
        if ((i & 4) != 0) {
            list = playlist.trackIds;
        }
        List trackIds = list;
        long j2 = playlist.dateCreated;
        if ((i & 16) != 0) {
            j = playlist.dateModified;
        }
        String str2 = playlist.importedFrom;
        playlist.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(trackIds, "trackIds");
        return new Playlist(id, name, trackIds, j2, j, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Playlist)) {
            return false;
        }
        Playlist playlist = (Playlist) obj;
        return Intrinsics.areEqual(this.id, playlist.id) && Intrinsics.areEqual(this.name, playlist.name) && Intrinsics.areEqual(this.trackIds, playlist.trackIds) && this.dateCreated == playlist.dateCreated && this.dateModified == playlist.dateModified && Intrinsics.areEqual(this.importedFrom, playlist.importedFrom);
    }

    public final int hashCode() {
        int m = Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m((this.trackIds.hashCode() + Scale$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.name)) * 31, 31, this.dateCreated), 31, this.dateModified);
        String str = this.importedFrom;
        return m + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Playlist(id=");
        sb.append(this.id);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", trackIds=");
        sb.append(this.trackIds);
        sb.append(", dateCreated=");
        sb.append(this.dateCreated);
        sb.append(", dateModified=");
        sb.append(this.dateModified);
        sb.append(", importedFrom=");
        return Scale$$ExternalSyntheticOutline0.m(sb, this.importedFrom, ")");
    }

    public Playlist(String id, String name, List trackIds, long j, long j2, String str) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(trackIds, "trackIds");
        this.id = id;
        this.name = name;
        this.trackIds = trackIds;
        this.dateCreated = j;
        this.dateModified = j2;
        this.importedFrom = str;
    }

    public /* synthetic */ Playlist(int i, String str, String str2, List list) {
        this(Lifecycles.newId(), str, list, System.currentTimeMillis(), System.currentTimeMillis(), (i & 32) != 0 ? null : str2);
    }
}
