package com.sonora.player.auto;

import android.net.Uri;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import coil.ImageLoaders;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import com.sonora.player.audio.MediaItemFactory;
import com.sonora.player.library.AlbumGroup;
import com.sonora.player.library.ArtworkStore;
import com.sonora.player.library.FolderNode;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.Playlist;
import com.sonora.player.library.Track;
import com.sonora.player.library.TrackSort;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class AutoLibrary {
    public static final List tabIds = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"sonora.recent", "sonora.albums", "sonora.playlists", "sonora.folders"});
    public final ArtworkStore artwork;
    public final MediaItemFactory items;
    public final MediaLibrary library;
    public final HashMap shownIn;

    public final class Shown {
        public final String parentId;
        public final String sourceName;

        public Shown(String parentId, String sourceName) {
            Intrinsics.checkNotNullParameter(parentId, "parentId");
            Intrinsics.checkNotNullParameter(sourceName, "sourceName");
            this.parentId = parentId;
            this.sourceName = sourceName;
        }
    }

    public AutoLibrary(MediaLibrary mediaLibrary, ArtworkStore artworkStore, MediaItemFactory items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.library = mediaLibrary;
        this.artwork = artworkStore;
        this.items = items;
        this.shownIn = new HashMap();
    }

    public static MediaItem folder(String str, String str2, String str3, Uri uri, int i) {
        MediaMetadata.Builder builder = new MediaMetadata.Builder();
        builder.title = str2;
        builder.isBrowsable = Boolean.TRUE;
        builder.isPlayable = Boolean.FALSE;
        builder.mediaType = Integer.valueOf(i);
        if (str3 != null) {
            builder.subtitle = str3;
            builder.artist = str3;
        }
        if (uri != null) {
            builder.artworkUri = uri;
        }
        MediaItem.ClippingConfiguration.Builder builder2 = new MediaItem.ClippingConfiguration.Builder();
        ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
        RegularImmutableList regularImmutableList = RegularImmutableList.EMPTY;
        Collections.emptyList();
        RegularImmutableList regularImmutableList2 = RegularImmutableList.EMPTY;
        MediaItem.LiveConfiguration.Builder builder3 = new MediaItem.LiveConfiguration.Builder();
        MediaItem.RequestMetadata requestMetadata = MediaItem.RequestMetadata.EMPTY;
        str.getClass();
        return new MediaItem(str, new MediaItem.ClippingProperties(builder2), null, new MediaItem.LiveConfiguration(builder3), new MediaMetadata(builder), requestMetadata);
    }

    public static Uri icon(String str) {
        Uri parse = Uri.parse("android.resource://com.sonora.player/drawable/".concat(str));
        Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
        return parse;
    }

    public static String songs(int i) {
        return i + " song" + (i == 1 ? "" : "s");
    }

    public final List albumTracks(AlbumGroup albumGroup) {
        return CollectionsKt.sortedWith(this.library.tracks(albumGroup.trackIds), TrackSort.trackNumber.comparator(true));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final List children(String parentId) {
        Intrinsics.checkNotNullParameter(parentId, "parentId");
        int hashCode = parentId.hashCode();
        MediaLibrary mediaLibrary = this.library;
        switch (hashCode) {
            case -982994556:
                if (parentId.equals("sonora.root")) {
                    return CollectionsKt__CollectionsKt.listOf((Object[]) new MediaItem[]{folder("sonora.recent", "Recent", null, icon("playback_ic_auto_recent"), 20), folder("sonora.albums", "Albums", null, icon("playback_ic_auto_albums"), 21), folder("sonora.playlists", "Playlists", null, icon("playback_ic_auto_playlists"), 24), folder("sonora.folders", "Folders", null, icon("playback_ic_auto_folders"), 20)});
                }
                break;
            case -254812154:
                if (parentId.equals("sonora.albums")) {
                    SnapshotStateList snapshotStateList = mediaLibrary.albums;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(snapshotStateList, 10));
                    ListIterator listIterator = snapshotStateList.listIterator();
                    while (true) {
                        ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
                        if (!itr.hasNext()) {
                            return arrayList;
                        }
                        AlbumGroup albumGroup = (AlbumGroup) itr.next();
                        int size = albumGroup.trackIds.size();
                        String str = "sonora.album/" + albumGroup.id;
                        String str2 = albumGroup.artist + " · " + songs(size);
                        HashMap hashMap = ArtworkProvider.known;
                        arrayList.add(folder(str, albumGroup.title, str2, ImageLoaders.uri(this.artwork, albumGroup.artworkKey), 10));
                    }
                }
                break;
            case 277192063:
                if (parentId.equals("sonora.playlists")) {
                    SnapshotStateList snapshotStateList2 = mediaLibrary.playlists;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(snapshotStateList2, 10));
                    ListIterator listIterator2 = snapshotStateList2.listIterator();
                    while (true) {
                        ListBuilder.Itr itr2 = (ListBuilder.Itr) listIterator2;
                        if (!itr2.hasNext()) {
                            return arrayList2;
                        }
                        Playlist playlist = (Playlist) itr2.next();
                        arrayList2.add(folder(ErrorCode$EnumUnboxingLocalUtility.m("sonora.playlist/", playlist.id), playlist.name, songs(playlist.trackIds.size()), icon("playback_ic_auto_playlists"), 13));
                    }
                }
                break;
            case 927917539:
                if (parentId.equals("sonora.folders")) {
                    ArrayList arrayList3 = mediaLibrary.folderTree().children;
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        FolderNode folderNode = (FolderNode) it.next();
                        arrayList4.add(folder(ErrorCode$EnumUnboxingLocalUtility.m("sonora.folder/", folderNode.id), folderNode.name, songs(folderNode.getTotalTrackCount()), icon("playback_ic_auto_folders"), 20));
                    }
                    return arrayList4;
                }
                break;
        }
        Pair tracksOf = tracksOf(parentId);
        if (tracksOf == null) {
            return null;
        }
        List<Track> list = (List) tracksOf.first;
        String str3 = (String) tracksOf.second;
        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (Track track : list) {
            this.shownIn.put(track.id, new Shown(parentId, str3));
            arrayList5.add(this.items.item(track.id));
        }
        return arrayList5;
    }

    public final Pair tracksOf(String str) {
        Object obj;
        Object obj2;
        Object obj3;
        boolean areEqual = Intrinsics.areEqual(str, "sonora.recent");
        MediaLibrary mediaLibrary = this.library;
        if (areEqual) {
            return new Pair(mediaLibrary.tracks(mediaLibrary.getRecentlyPlayedIds()), "Recently Played");
        }
        if (StringsKt__StringsJVMKt.startsWith(str, "sonora.album/", false)) {
            ListIterator listIterator = mediaLibrary.albums.listIterator();
            while (true) {
                ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
                if (!itr.hasNext()) {
                    obj3 = null;
                    break;
                }
                obj3 = itr.next();
                if (Intrinsics.areEqual(((AlbumGroup) obj3).id, StringsKt.removePrefix(str, "sonora.album/"))) {
                    break;
                }
            }
            AlbumGroup albumGroup = (AlbumGroup) obj3;
            if (albumGroup != null) {
                return new Pair(albumTracks(albumGroup), albumGroup.title);
            }
        } else if (StringsKt__StringsJVMKt.startsWith(str, "sonora.playlist/", false)) {
            ListIterator listIterator2 = mediaLibrary.playlists.listIterator();
            while (true) {
                ListBuilder.Itr itr2 = (ListBuilder.Itr) listIterator2;
                if (!itr2.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = itr2.next();
                if (Intrinsics.areEqual(((Playlist) obj2).id, StringsKt.removePrefix(str, "sonora.playlist/"))) {
                    break;
                }
            }
            Playlist playlist = (Playlist) obj2;
            if (playlist != null) {
                return new Pair(mediaLibrary.tracks(playlist.trackIds), playlist.name);
            }
        } else if (StringsKt__StringsJVMKt.startsWith(str, "sonora.folder/", false)) {
            Iterator it = mediaLibrary.folderTree().children.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((FolderNode) obj).id, StringsKt.removePrefix(str, "sonora.folder/"))) {
                    break;
                }
            }
            FolderNode folderNode = (FolderNode) obj;
            if (folderNode != null) {
                return new Pair(mediaLibrary.tracks(folderNode.allTrackIds()), folderNode.name);
            }
        }
        return null;
    }
}
