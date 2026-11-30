package com.sonora.player.ui.browse;

import coil.util.Collections;
import coil.util.Lifecycles;
import com.sonora.player.library.AlbumGroup;
import com.sonora.player.library.ArtistGroup;
import com.sonora.player.library.DuplicateCopiesSummary;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.Track;
import com.sonora.player.library.TrackSort;
import com.sonora.player.tags.ID3TagWriter$$ExternalSyntheticLambda3;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class BrowseLogic {
    public static final BrowseLogic INSTANCE = new BrowseLogic();

    public static String driveSentence(int i, boolean z, boolean z2) {
        boolean z3 = i == 1;
        String m = z2 ? "This file was" : z3 ? "1 file was" : ErrorCode$EnumUnboxingLocalUtility.m(" files were", i);
        String str = z3 ? "It stays" : "They stay";
        String str2 = z3 ? "it" : "them";
        if (!z) {
            return m + " downloaded from Google Drive. " + str + " in Drive, and sync will not download " + str2 + " again. To delete " + str2 + " from Google Drive too, first switch on “Allow deleting from Drive” in Settings › Google Drive.";
        }
        return m + " downloaded from Google Drive. " + str + " in Drive, and sync will not download " + str2 + " again, unless you also move " + str2 + " to the Bin in Google Drive (Google keeps " + str2 + " there for 30 days).";
    }

    public static String importFilesSummary(MediaLibrary.ImportFilesResult result) {
        String str;
        Intrinsics.checkNotNullParameter(result, "result");
        int i = result.added;
        if (i > 0) {
            str = "Added " + i + " file" + (i == 1 ? "" : "s");
        } else {
            str = "Nothing new to add";
        }
        int i2 = result.failed;
        if (i2 <= 0) {
            return str;
        }
        return str + ". " + i2 + " file" + (i2 == 1 ? "" : "s") + " could not be read.";
    }

    public static SearchResults search(String query, List tracks, List albums, List artists) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(tracks, "tracks");
        Intrinsics.checkNotNullParameter(albums, "albums");
        Intrinsics.checkNotNullParameter(artists, "artists");
        if (query.length() == 0) {
            List sorted = sorted(tracks, TrackSort.dateAdded, false, new ID3TagWriter$$ExternalSyntheticLambda3(11));
            EmptyList emptyList = EmptyList.INSTANCE;
            return new SearchResults(query, sorted, emptyList, emptyList);
        }
        List search = Collections.search(200, query, tracks);
        if (query.length() != 0) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : albums) {
                AlbumGroup albumGroup = (AlbumGroup) obj;
                if (StringsKt.contains(albumGroup.title, query, true) || StringsKt.contains(albumGroup.artist, query, true)) {
                    arrayList.add(obj);
                }
            }
            albums = arrayList;
        }
        if (query.length() != 0) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : artists) {
                if (StringsKt.contains(((ArtistGroup) obj2).name, query, true)) {
                    arrayList2.add(obj2);
                }
            }
            artists = arrayList2;
        }
        return new SearchResults(query, search, albums, artists);
    }

    public static List sorted(List items, TrackSort trackSort, boolean z, Function1 function1) {
        String str;
        double d;
        int i;
        String lowerCase;
        Intrinsics.checkNotNullParameter(items, "items");
        if (items.size() < 2) {
            return items;
        }
        int ordinal = trackSort.ordinal();
        final int i2 = 1;
        final boolean z2 = ordinal == 0 || ordinal == 1 || ordinal == 2 || ordinal == 6;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
        for (Object obj : items) {
            Track track = (Track) function1.invoke(obj);
            String displayTitle = track.getDisplayTitle();
            Locale locale = Locale.ROOT;
            String lowerCase2 = displayTitle.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            int ordinal2 = trackSort.ordinal();
            if (ordinal2 != 0) {
                if (ordinal2 == 1) {
                    lowerCase = track.getDisplayArtist().toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                } else if (ordinal2 == 2) {
                    lowerCase = track.getDisplayAlbum().toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                } else if (ordinal2 != 6) {
                    str = "";
                } else {
                    lowerCase = track.getFileName().toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                }
                str = lowerCase;
            } else {
                str = lowerCase2;
            }
            int ordinal3 = trackSort.ordinal();
            if (ordinal3 == 3) {
                d = track.dateAdded;
            } else if (ordinal3 == 4) {
                d = track.duration;
            } else if (ordinal3 != 5) {
                if (ordinal3 == 7) {
                    i = track.playCount;
                } else if (ordinal3 != 8) {
                    d = 0.0d;
                } else {
                    i = track.rating;
                }
                d = i;
            } else {
                Integer num = track.discNumber;
                int intValue = (num != null ? num.intValue() : 1) * 1000;
                Integer num2 = track.trackNumber;
                d = intValue + (num2 != null ? num2.intValue() : 0);
            }
            arrayList.add(new BrowseLogic$sorted$Keyed(obj, str, d, lowerCase2));
        }
        final int i3 = z ? 1 : -1;
        if (trackSort == TrackSort.trackNumber && !z) {
            i2 = -1;
        }
        List sortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.sonora.player.ui.browse.BrowseLogic$$ExternalSyntheticLambda1
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                BrowseLogic$sorted$Keyed browseLogic$sorted$Keyed = (BrowseLogic$sorted$Keyed) obj2;
                BrowseLogic$sorted$Keyed browseLogic$sorted$Keyed2 = (BrowseLogic$sorted$Keyed) obj3;
                int compareTo = z2 ? browseLogic$sorted$Keyed.text.compareTo(browseLogic$sorted$Keyed2.text) : Double.compare(browseLogic$sorted$Keyed.number, browseLogic$sorted$Keyed2.number);
                if (compareTo != 0) {
                    return i3 * compareTo;
                }
                return i2 * browseLogic$sorted$Keyed.title.compareTo(browseLogic$sorted$Keyed2.title);
            }
        });
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sortedWith, 10));
        Iterator it = sortedWith.iterator();
        while (it.hasNext()) {
            arrayList2.add(((BrowseLogic$sorted$Keyed) it.next()).item);
        }
        return arrayList2;
    }

    public final String deleteCopiesMessage(DuplicateCopiesSummary duplicateCopiesSummary, boolean z, boolean z2) {
        String str;
        ArrayList arrayList = new ArrayList();
        int i = duplicateCopiesSummary.count;
        String m = i == 1 ? "the hidden copy" : ErrorCode$EnumUnboxingLocalUtility.m(" hidden copies", i);
        long j = duplicateCopiesSummary.bytes;
        if (z2) {
            str = "This deletes " + m + " of your merged songs from your phone for good (" + Lifecycles.getByteSize(j) + "). The copy shown in your library is kept for every song. This can't be undone.";
        } else {
            str = "This deletes " + m + " of this song from your phone for good (" + Lifecycles.getByteSize(j) + "). The copy shown in your library is kept. This can't be undone.";
        }
        arrayList.add(str);
        int i2 = duplicateCopiesSummary.driveCount;
        if (i2 > 0) {
            arrayList.add(driveSentence(i2, z, false));
        }
        return CollectionsKt.joinToString$default(arrayList, "\n\n", null, null, null, 62);
    }
}
