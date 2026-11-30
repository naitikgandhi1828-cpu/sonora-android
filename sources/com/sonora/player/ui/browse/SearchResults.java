package com.sonora.player.ui.browse;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SearchResults {
    public final List albums;
    public final List artists;
    public final String query;
    public final List tracks;

    public SearchResults(String query, List list, List list2, List list3) {
        Intrinsics.checkNotNullParameter(query, "query");
        this.query = query;
        this.tracks = list;
        this.albums = list2;
        this.artists = list3;
    }
}
