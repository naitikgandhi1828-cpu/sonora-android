package com.sonora.player.tags.online;

import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.EnumsKt;

/* loaded from: classes.dex */
public final class ArtworkFinder$Companion$SearchResponse {
    public final List results;
    public static final Companion Companion = new Companion();
    public static final KSerializer[] $childSerializers = {new ArrayListSerializer(ArtworkFinder$Companion$SearchResponse$Result$$serializer.INSTANCE)};

    public final class Companion {
        public final KSerializer serializer() {
            return ArtworkFinder$Companion$SearchResponse$$serializer.INSTANCE;
        }
    }

    public final class Result {
        public static final Companion Companion = new Companion();
        public final String artistName;
        public final String artworkUrl100;
        public final String collectionName;

        public final class Companion {
            public final KSerializer serializer() {
                return ArtworkFinder$Companion$SearchResponse$Result$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Result(int i, String str, String str2, String str3) {
            if ((i & 1) == 0) {
                this.artistName = null;
            } else {
                this.artistName = str;
            }
            if ((i & 2) == 0) {
                this.collectionName = null;
            } else {
                this.collectionName = str2;
            }
            if ((i & 4) == 0) {
                this.artworkUrl100 = null;
            } else {
                this.artworkUrl100 = str3;
            }
        }
    }

    public /* synthetic */ ArtworkFinder$Companion$SearchResponse(int i, List list) {
        if (1 == (i & 1)) {
            this.results = list;
        } else {
            EnumsKt.throwMissingFieldException(i, 1, ArtworkFinder$Companion$SearchResponse$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
    }
}
