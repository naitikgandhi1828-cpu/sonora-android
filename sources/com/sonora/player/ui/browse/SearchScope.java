package com.sonora.player.ui.browse;

import kotlin.enums.EnumEntriesList;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class SearchScope {
    public static final /* synthetic */ EnumEntriesList $ENTRIES;
    public static final /* synthetic */ SearchScope[] $VALUES;
    public static final SearchScope albums;
    public static final SearchScope all;
    public static final SearchScope artists;
    public static final SearchScope tracks;
    public final String rawValue;

    static {
        SearchScope searchScope = new SearchScope(0, "all", "All");
        all = searchScope;
        SearchScope searchScope2 = new SearchScope(1, "tracks", "Tracks");
        tracks = searchScope2;
        SearchScope searchScope3 = new SearchScope(2, "albums", "Albums");
        albums = searchScope3;
        SearchScope searchScope4 = new SearchScope(3, "artists", "Artists");
        artists = searchScope4;
        SearchScope[] searchScopeArr = {searchScope, searchScope2, searchScope3, searchScope4};
        $VALUES = searchScopeArr;
        $ENTRIES = new EnumEntriesList(searchScopeArr);
    }

    public SearchScope(int i, String str, String str2) {
        this.rawValue = str2;
    }

    public static SearchScope valueOf(String str) {
        return (SearchScope) Enum.valueOf(SearchScope.class, str);
    }

    public static SearchScope[] values() {
        return (SearchScope[]) $VALUES.clone();
    }
}
