package com.sonora.player.audio;

import android.net.Uri;
import androidx.compose.ui.platform.LayerMatrixCache;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.StarRating;
import androidx.media3.common.util.Log;
import coil.ImageLoaders;
import com.google.common.collect.RegularImmutableList;
import com.sonora.player.auto.ArtworkProvider;
import com.sonora.player.library.ArtworkStore;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.Track;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MediaItemFactory {
    public static final Uri missingUri;
    public final ArtworkStore artwork;
    public final MediaLibrary library;
    public final HashMap cache = new HashMap();
    public int cachedArtworkRevision = -1;
    public final HashMap rescueOffsets = new HashMap();

    public final class Entry {
        public final MediaItem item;
        public final Track track;

        public Entry(Track track, MediaItem mediaItem) {
            this.track = track;
            this.item = mediaItem;
        }
    }

    static {
        Uri parse = Uri.parse("file:///sonora-missing-track");
        Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
        missingUri = parse;
    }

    public MediaItemFactory(MediaLibrary mediaLibrary, ArtworkStore artworkStore) {
        this.library = mediaLibrary;
        this.artwork = artworkStore;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0246  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final MediaItem item(String id) {
        Uri uri;
        MediaItem.LocalConfiguration localConfiguration;
        MediaItem mediaItem;
        Uri fromFile;
        MediaItem.LocalConfiguration localConfiguration2;
        Intrinsics.checkNotNullParameter(id, "id");
        ArtworkStore artworkStore = this.artwork;
        int intValue = artworkStore.revision$delegate.getIntValue();
        int i = this.cachedArtworkRevision;
        HashMap hashMap = this.cache;
        if (intValue != i || hashMap.size() > 30000) {
            hashMap.clear();
            this.cachedArtworkRevision = intValue;
        }
        MediaLibrary mediaLibrary = this.library;
        Track track = mediaLibrary.track(id);
        Entry entry = (Entry) hashMap.get(id);
        if (entry != null && entry.track == track) {
            return entry.item;
        }
        boolean z = true;
        Uri uri2 = missingUri;
        if (track == null) {
            MediaItem.ClippingConfiguration.Builder builder = new MediaItem.ClippingConfiguration.Builder();
            LayerMatrixCache layerMatrixCache = new LayerMatrixCache();
            List emptyList = Collections.emptyList();
            RegularImmutableList regularImmutableList = RegularImmutableList.EMPTY;
            MediaItem.LiveConfiguration.Builder builder2 = new MediaItem.LiveConfiguration.Builder();
            MediaItem.RequestMetadata requestMetadata = MediaItem.RequestMetadata.EMPTY;
            if (((Uri) layerMatrixCache.androidMatrixCache) != null && ((UUID) layerMatrixCache.getMatrix) == null) {
                z = false;
            }
            Log.checkState(z);
            if (uri2 != null) {
                localConfiguration2 = new MediaItem.LocalConfiguration(uri2, null, ((UUID) layerMatrixCache.getMatrix) != null ? new MediaItem.DrmConfiguration(layerMatrixCache) : null, null, emptyList, null, regularImmutableList, -9223372036854775807L);
            } else {
                localConfiguration2 = null;
            }
            mediaItem = new MediaItem(id, new MediaItem.ClippingProperties(builder), localConfiguration2, new MediaItem.LiveConfiguration(builder2), MediaMetadata.EMPTY, requestMetadata);
        } else {
            File location = mediaLibrary.location(track);
            if (location == null) {
                String str = track.path;
                if (str.length() <= 0) {
                    str = null;
                }
                location = str != null ? new File(str) : null;
            }
            if (location != null && (fromFile = Uri.fromFile(location)) != null) {
                uri2 = fromFile;
            }
            Long l = (Long) this.rescueOffsets.get(id);
            if (l != null) {
                long longValue = l.longValue();
                uri2 = uri2.buildUpon().fragment("sonora-skip=" + longValue).build();
            }
            Uri uri3 = uri2;
            MediaMetadata.Builder builder3 = new MediaMetadata.Builder();
            builder3.title = track.getDisplayTitle();
            builder3.artist = track.getDisplayArtist();
            builder3.albumTitle = track.getDisplayAlbum();
            builder3.albumArtist = track.getEffectiveAlbumArtist();
            builder3.isPlayable = Boolean.TRUE;
            builder3.isBrowsable = Boolean.FALSE;
            builder3.mediaType = 1;
            builder3.userRating = track.rating > 0 ? new StarRating(coil.util.Collections.coerceIn(r6, 1, 5), 5) : new StarRating(5);
            String str2 = track.genre;
            if (str2.length() > 0) {
                builder3.genre = str2;
            }
            Integer num = track.trackNumber;
            if (num != null) {
                builder3.trackNumber = Integer.valueOf(num.intValue());
            }
            Integer num2 = track.trackTotal;
            if (num2 != null) {
                builder3.totalTrackCount = Integer.valueOf(num2.intValue());
            }
            Integer num3 = track.discNumber;
            if (num3 != null) {
                builder3.discNumber = Integer.valueOf(num3.intValue());
            }
            double d = track.duration;
            if (!Double.isInfinite(d) && !Double.isNaN(d) && d > 0.0d) {
                builder3.setDurationMs(Long.valueOf((long) (d * 1000)));
            }
            HashMap hashMap2 = ArtworkProvider.known;
            Uri uri4 = ImageLoaders.uri(artworkStore, track.artworkKey);
            if (uri4 != null) {
                builder3.artworkUri = uri4;
            }
            MediaItem.ClippingConfiguration.Builder builder4 = new MediaItem.ClippingConfiguration.Builder();
            LayerMatrixCache layerMatrixCache2 = new LayerMatrixCache();
            List emptyList2 = Collections.emptyList();
            RegularImmutableList regularImmutableList2 = RegularImmutableList.EMPTY;
            MediaItem.LiveConfiguration.Builder builder5 = new MediaItem.LiveConfiguration.Builder();
            MediaItem.RequestMetadata requestMetadata2 = MediaItem.RequestMetadata.EMPTY;
            MediaMetadata mediaMetadata = new MediaMetadata(builder3);
            Double d2 = track.cueStart;
            if (d2 != null) {
                double doubleValue = d2.doubleValue();
                if (!Double.isInfinite(doubleValue) && !Double.isNaN(doubleValue)) {
                    MediaItem.ClippingConfiguration.Builder builder6 = new MediaItem.ClippingConfiguration.Builder();
                    double doubleValue2 = d2.doubleValue();
                    if (doubleValue2 < 0.0d) {
                        doubleValue2 = 0.0d;
                    }
                    double d3 = 1000000;
                    uri = uri3;
                    long j = (long) (doubleValue2 * d3);
                    Log.checkArgument(j >= 0);
                    builder6.startPositionUs = j;
                    Double d4 = track.cueEnd;
                    if (d4 != null) {
                        double doubleValue3 = d4.doubleValue();
                        if (!Double.isInfinite(doubleValue3) && !Double.isNaN(doubleValue3) && d4.doubleValue() > 0.0d) {
                            builder6.setEndPositionUs((long) (d4.doubleValue() * d3));
                            MediaItem.ClippingConfiguration clippingConfiguration = new MediaItem.ClippingConfiguration(builder6);
                            builder4 = new MediaItem.ClippingConfiguration.Builder();
                            builder4.startPositionUs = clippingConfiguration.startPositionUs;
                            builder4.endPositionUs = clippingConfiguration.endPositionUs;
                            builder4.relativeToLiveWindow = clippingConfiguration.relativeToLiveWindow;
                            builder4.relativeToDefaultPosition = clippingConfiguration.relativeToDefaultPosition;
                            builder4.startsAtKeyFrame = clippingConfiguration.startsAtKeyFrame;
                            Log.checkState((((Uri) layerMatrixCache2.androidMatrixCache) == null && ((UUID) layerMatrixCache2.getMatrix) == null) ? false : true);
                            if (uri != null) {
                                localConfiguration = new MediaItem.LocalConfiguration(uri, null, ((UUID) layerMatrixCache2.getMatrix) != null ? new MediaItem.DrmConfiguration(layerMatrixCache2) : null, null, emptyList2, null, regularImmutableList2, -9223372036854775807L);
                            } else {
                                localConfiguration = null;
                            }
                            mediaItem = new MediaItem(id, new MediaItem.ClippingProperties(builder4), localConfiguration, new MediaItem.LiveConfiguration(builder5), mediaMetadata, requestMetadata2);
                        }
                    }
                    builder6.setEndPositionUs(Long.MIN_VALUE);
                    MediaItem.ClippingConfiguration clippingConfiguration2 = new MediaItem.ClippingConfiguration(builder6);
                    builder4 = new MediaItem.ClippingConfiguration.Builder();
                    builder4.startPositionUs = clippingConfiguration2.startPositionUs;
                    builder4.endPositionUs = clippingConfiguration2.endPositionUs;
                    builder4.relativeToLiveWindow = clippingConfiguration2.relativeToLiveWindow;
                    builder4.relativeToDefaultPosition = clippingConfiguration2.relativeToDefaultPosition;
                    builder4.startsAtKeyFrame = clippingConfiguration2.startsAtKeyFrame;
                    Log.checkState((((Uri) layerMatrixCache2.androidMatrixCache) == null && ((UUID) layerMatrixCache2.getMatrix) == null) ? false : true);
                    if (uri != null) {
                    }
                    mediaItem = new MediaItem(id, new MediaItem.ClippingProperties(builder4), localConfiguration, new MediaItem.LiveConfiguration(builder5), mediaMetadata, requestMetadata2);
                }
            }
            uri = uri3;
            Log.checkState((((Uri) layerMatrixCache2.androidMatrixCache) == null && ((UUID) layerMatrixCache2.getMatrix) == null) ? false : true);
            if (uri != null) {
            }
            mediaItem = new MediaItem(id, new MediaItem.ClippingProperties(builder4), localConfiguration, new MediaItem.LiveConfiguration(builder5), mediaMetadata, requestMetadata2);
        }
        hashMap.put(id, new Entry(track, mediaItem));
        return mediaItem;
    }

    public final ArrayList items(List ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(ids, 10));
        Iterator it = ids.iterator();
        while (it.hasNext()) {
            arrayList.add(item((String) it.next()));
        }
        return arrayList;
    }
}
