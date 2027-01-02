package com.sonora.player.library;

import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class LibraryGrouping$ArtistBucket {
    public String art;
    public final String name;
    public final ArrayList ids = new ArrayList();
    public final HashSet albums = new HashSet();

    public LibraryGrouping$ArtistBucket(String str) {
        this.name = str;
    }
}
