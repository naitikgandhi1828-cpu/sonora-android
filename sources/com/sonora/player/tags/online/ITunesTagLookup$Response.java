package com.sonora.player.tags.online;

import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.EnumsKt;

/* loaded from: classes.dex */
public final class ITunesTagLookup$Response {
    public final List results;
    public static final Companion Companion = new Companion();
    public static final KSerializer[] $childSerializers = {new ArrayListSerializer(ITunesTagLookup$Response$Item$$serializer.INSTANCE)};

    public final class Companion {
        public final KSerializer serializer() {
            return ITunesTagLookup$Response$$serializer.INSTANCE;
        }
    }

    public final class Item {
        public static final Companion Companion = new Companion();
        public final String artistName;
        public final String artworkUrl100;
        public final String collectionArtistName;
        public final String collectionName;
        public final Integer discNumber;
        public final String primaryGenreName;
        public final String releaseDate;
        public final Integer trackCount;
        public final String trackName;
        public final Integer trackNumber;

        public final class Companion {
            public final KSerializer serializer() {
                return ITunesTagLookup$Response$Item$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Item(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, Integer num2, Integer num3) {
            if ((i & 1) == 0) {
                this.trackName = null;
            } else {
                this.trackName = str;
            }
            if ((i & 2) == 0) {
                this.artistName = null;
            } else {
                this.artistName = str2;
            }
            if ((i & 4) == 0) {
                this.collectionName = null;
            } else {
                this.collectionName = str3;
            }
            if ((i & 8) == 0) {
                this.collectionArtistName = null;
            } else {
                this.collectionArtistName = str4;
            }
            if ((i & 16) == 0) {
                this.artworkUrl100 = null;
            } else {
                this.artworkUrl100 = str5;
            }
            if ((i & 32) == 0) {
                this.releaseDate = null;
            } else {
                this.releaseDate = str6;
            }
            if ((i & 64) == 0) {
                this.primaryGenreName = null;
            } else {
                this.primaryGenreName = str7;
            }
            if ((i & 128) == 0) {
                this.trackNumber = null;
            } else {
                this.trackNumber = num;
            }
            if ((i & 256) == 0) {
                this.trackCount = null;
            } else {
                this.trackCount = num2;
            }
            if ((i & 512) == 0) {
                this.discNumber = null;
            } else {
                this.discNumber = num3;
            }
        }
    }

    public /* synthetic */ ITunesTagLookup$Response(int i, List list) {
        if (1 == (i & 1)) {
            this.results = list;
        } else {
            EnumsKt.throwMissingFieldException(i, 1, ITunesTagLookup$Response$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
    }
}
