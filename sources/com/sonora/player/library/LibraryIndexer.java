package com.sonora.player.library;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import java.util.HashSet;
import java.util.Set;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class LibraryIndexer {
    public final ArtworkStore artwork;
    public volatile boolean cancelled;
    public final LibraryEnvironment$Companion$android$6 reader;

    public final class IndexSettings {
        public final boolean importM3U;
        public final double minimumSeconds;
        public final boolean parseCueSheets;
        public final HashSet skipFolders;
        public final Set skipTopFolders;

        public IndexSettings(boolean z, boolean z2, double d, Set set, HashSet hashSet) {
            this.parseCueSheets = z;
            this.importM3U = z2;
            this.minimumSeconds = d;
            this.skipTopFolders = set;
            this.skipFolders = hashSet;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof IndexSettings)) {
                return false;
            }
            IndexSettings indexSettings = (IndexSettings) obj;
            return this.parseCueSheets == indexSettings.parseCueSheets && this.importM3U == indexSettings.importM3U && Double.compare(this.minimumSeconds, indexSettings.minimumSeconds) == 0 && this.skipTopFolders.equals(indexSettings.skipTopFolders) && this.skipFolders.equals(indexSettings.skipFolders);
        }

        public final int hashCode() {
            return this.skipFolders.hashCode() + ((this.skipTopFolders.hashCode() + ErrorCode$EnumUnboxingLocalUtility.m(this.minimumSeconds, Scale$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.parseCueSheets) * 31, 31, this.importM3U), 31)) * 31);
        }

        public final String toString() {
            return "IndexSettings(parseCueSheets=" + this.parseCueSheets + ", importM3U=" + this.importM3U + ", minimumSeconds=" + this.minimumSeconds + ", skipTopFolders=" + this.skipTopFolders + ", skipFolders=" + this.skipFolders + ")";
        }
    }

    public LibraryIndexer(LibraryEnvironment$Companion$android$6 libraryEnvironment$Companion$android$6, ArtworkStore artworkStore) {
        this.reader = libraryEnvironment$Companion$android$6;
        this.artwork = artworkStore;
    }
}
