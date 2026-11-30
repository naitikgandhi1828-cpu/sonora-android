package com.sonora.player.library;

import coil.network.HttpException;
import com.sonora.player.App$$ExternalSyntheticLambda3;
import kotlin.LazyThreadSafetyMode;
import kotlin.ResultKt;
import kotlin.enums.EnumEntriesList;
import kotlinx.serialization.KSerializer;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class DuplicateDoubt {
    public static final /* synthetic */ EnumEntriesList $ENTRIES;
    public static final /* synthetic */ DuplicateDoubt[] $VALUES;
    public static final Object $cachedSerializer$delegate;
    public static final Companion Companion;
    public static final DuplicateDoubt artistSpelling;
    public static final DuplicateDoubt differentAlbum;
    public static final DuplicateDoubt differentLength;
    public static final DuplicateDoubt missingArtist;
    public static final DuplicateDoubt sameAlbumTwice;
    public static final DuplicateDoubt versionLabel;

    public final class Companion {
        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
        public final KSerializer serializer() {
            return (KSerializer) DuplicateDoubt.$cachedSerializer$delegate.getValue();
        }
    }

    static {
        DuplicateDoubt duplicateDoubt = new DuplicateDoubt("differentAlbum", 0);
        differentAlbum = duplicateDoubt;
        DuplicateDoubt duplicateDoubt2 = new DuplicateDoubt("differentLength", 1);
        differentLength = duplicateDoubt2;
        DuplicateDoubt duplicateDoubt3 = new DuplicateDoubt("versionLabel", 2);
        versionLabel = duplicateDoubt3;
        DuplicateDoubt duplicateDoubt4 = new DuplicateDoubt("artistSpelling", 3);
        artistSpelling = duplicateDoubt4;
        DuplicateDoubt duplicateDoubt5 = new DuplicateDoubt("missingArtist", 4);
        missingArtist = duplicateDoubt5;
        DuplicateDoubt duplicateDoubt6 = new DuplicateDoubt("sameAlbumTwice", 5);
        sameAlbumTwice = duplicateDoubt6;
        DuplicateDoubt[] duplicateDoubtArr = {duplicateDoubt, duplicateDoubt2, duplicateDoubt3, duplicateDoubt4, duplicateDoubt5, duplicateDoubt6};
        $VALUES = duplicateDoubtArr;
        $ENTRIES = new EnumEntriesList(duplicateDoubtArr);
        Companion = new Companion();
        $cachedSerializer$delegate = ResultKt.lazy(LazyThreadSafetyMode.PUBLICATION, new App$$ExternalSyntheticLambda3(12));
    }

    public static DuplicateDoubt valueOf(String str) {
        return (DuplicateDoubt) Enum.valueOf(DuplicateDoubt.class, str);
    }

    public static DuplicateDoubt[] values() {
        return (DuplicateDoubt[]) $VALUES.clone();
    }

    public final String getSimilarCases() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "songs that differ only by album";
        }
        if (ordinal == 1) {
            return "songs that differ only by a few seconds";
        }
        if (ordinal == 2) {
            return "songs that differ only by a label in the title";
        }
        if (ordinal == 3) {
            return "songs where only the artist line is written differently";
        }
        if (ordinal == 4) {
            return "songs where the artist is missing";
        }
        if (ordinal == 5) {
            return "songs that appear twice on one album";
        }
        throw new HttpException();
    }
}
