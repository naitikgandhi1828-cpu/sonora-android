package androidx.media3.session;

import androidx.media3.common.util.Util;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.io.CloseableKt;

/* loaded from: classes.dex */
public final class MediaSession$MediaItemsWithStartPosition {
    public final ImmutableList mediaItems;
    public final int startIndex;
    public final long startPositionMs;

    public MediaSession$MediaItemsWithStartPosition(ArrayList arrayList, int i, long j) {
        this.mediaItems = ImmutableList.copyOf((Collection) arrayList);
        this.startIndex = i;
        this.startPositionMs = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaSession$MediaItemsWithStartPosition)) {
            return false;
        }
        MediaSession$MediaItemsWithStartPosition mediaSession$MediaItemsWithStartPosition = (MediaSession$MediaItemsWithStartPosition) obj;
        if (this.mediaItems.equals(mediaSession$MediaItemsWithStartPosition.mediaItems)) {
            Integer valueOf = Integer.valueOf(this.startIndex);
            Integer valueOf2 = Integer.valueOf(mediaSession$MediaItemsWithStartPosition.startIndex);
            int i = Util.SDK_INT;
            if (valueOf.equals(valueOf2) && Long.valueOf(this.startPositionMs).equals(Long.valueOf(mediaSession$MediaItemsWithStartPosition.startPositionMs))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return CloseableKt.hashCode(this.startPositionMs) + (((this.mediaItems.hashCode() * 31) + this.startIndex) * 31);
    }
}
