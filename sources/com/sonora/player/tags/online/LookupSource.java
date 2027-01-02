package com.sonora.player.tags.online;

import coil.network.HttpException;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineContextKt$$ExternalSyntheticLambda0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class LookupSource {
    public static final /* synthetic */ EnumEntriesList $ENTRIES;
    public static final /* synthetic */ LookupSource[] $VALUES;
    public static final DeezerLookup Companion;
    public static final LookupSource deezer;
    public static final LookupSource itunes;
    public static final LookupSource musicbrainz;

    static {
        LookupSource lookupSource = new LookupSource("itunes", 0);
        itunes = lookupSource;
        LookupSource lookupSource2 = new LookupSource("deezer", 1);
        deezer = lookupSource2;
        LookupSource lookupSource3 = new LookupSource("musicbrainz", 2);
        musicbrainz = lookupSource3;
        LookupSource[] lookupSourceArr = {lookupSource, lookupSource2, lookupSource3};
        $VALUES = lookupSourceArr;
        $ENTRIES = new EnumEntriesList(lookupSourceArr);
        Companion = new DeezerLookup(3);
    }

    public static LookupSource valueOf(String str) {
        return (LookupSource) Enum.valueOf(LookupSource.class, str);
    }

    public static LookupSource[] values() {
        return (LookupSource[]) $VALUES.clone();
    }

    public final String getDisplayName() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "iTunes";
        }
        if (ordinal == 1) {
            return "Deezer";
        }
        if (ordinal == 2) {
            return "MusicBrainz";
        }
        throw new HttpException();
    }

    public final String getShortName() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "iTunes";
        }
        if (ordinal == 1) {
            return "Deezer";
        }
        if (ordinal == 2) {
            return "MB";
        }
        throw new HttpException();
    }

    public final boolean isEnabled() {
        CoroutineContextKt$$ExternalSyntheticLambda0 coroutineContextKt$$ExternalSyntheticLambda0 = LookupPrefs.read;
        String key = "lookup.source." + name();
        Intrinsics.checkNotNullParameter(key, "key");
        LookupPrefs.changes.getIntValue();
        return ((Boolean) LookupPrefs.read.invoke(key, Boolean.TRUE)).booleanValue();
    }
}
