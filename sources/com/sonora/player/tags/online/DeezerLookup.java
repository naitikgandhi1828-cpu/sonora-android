package com.sonora.player.tags.online;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import coil.network.HttpException;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.tags.BytesKt;
import com.sonora.player.tags.online.ArtworkFinder$Companion$SearchResponse;
import com.sonora.player.tags.online.DeezerLookup;
import com.sonora.player.tags.online.ITunesTagLookup$Response;
import com.sonora.player.tags.online.MusicBrainzLookup;
import com.sonora.player.tags.online.TagLookupError;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.UIntArray;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.json.internal.StreamingJsonEncoder;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class DeezerLookup {
    public static final DeezerLookup INSTANCE = new DeezerLookup(0);
    public static final DeezerLookup INSTANCE$1 = new DeezerLookup(1);
    public final /* synthetic */ int $r8$classId;

    public final class AlbumDetail {
        public static final Companion Companion = new Companion();
        public final ArtistRef artist;
        public final String cover_xl;
        public final Genres genres;
        public final String label;
        public final Integer nb_tracks;
        public final String release_date;
        public final String title;

        public final class Companion {
            public final KSerializer serializer() {
                return DeezerLookup$AlbumDetail$$serializer.INSTANCE;
            }
        }

        public final class Genres {
            public final List data;
            public static final Companion Companion = new Companion();
            public static final KSerializer[] $childSerializers = {new ArrayListSerializer(DeezerLookup$AlbumDetail$Genres$Genre$$serializer.INSTANCE)};

            public final class Companion {
                public final KSerializer serializer() {
                    return DeezerLookup$AlbumDetail$Genres$$serializer.INSTANCE;
                }
            }

            public final class Genre {
                public static final Companion Companion = new Companion();
                public final String name;

                public final class Companion {
                    public final KSerializer serializer() {
                        return DeezerLookup$AlbumDetail$Genres$Genre$$serializer.INSTANCE;
                    }
                }
            }

            public /* synthetic */ Genres(int i, List list) {
                if ((i & 1) == 0) {
                    this.data = null;
                } else {
                    this.data = list;
                }
            }
        }

        public /* synthetic */ AlbumDetail(int i, String str, Genres genres, String str2, Integer num, String str3, String str4, ArtistRef artistRef) {
            if ((i & 1) == 0) {
                this.title = null;
            } else {
                this.title = str;
            }
            if ((i & 2) == 0) {
                this.genres = null;
            } else {
                this.genres = genres;
            }
            if ((i & 4) == 0) {
                this.release_date = null;
            } else {
                this.release_date = str2;
            }
            if ((i & 8) == 0) {
                this.nb_tracks = null;
            } else {
                this.nb_tracks = num;
            }
            if ((i & 16) == 0) {
                this.label = null;
            } else {
                this.label = str3;
            }
            if ((i & 32) == 0) {
                this.cover_xl = null;
            } else {
                this.cover_xl = str4;
            }
            if ((i & 64) == 0) {
                this.artist = null;
            } else {
                this.artist = artistRef;
            }
        }
    }

    public final class AlbumHit {
        public static final Companion Companion = new Companion();
        public final ArtistRef artist;
        public final String cover_medium;
        public final String cover_xl;
        public final Long id;
        public final Integer nb_tracks;
        public final String title;

        public final class Companion {
            public final KSerializer serializer() {
                return DeezerLookup$AlbumHit$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ AlbumHit(int i, Long l, String str, String str2, String str3, Integer num, ArtistRef artistRef) {
            if ((i & 1) == 0) {
                this.id = null;
            } else {
                this.id = l;
            }
            if ((i & 2) == 0) {
                this.title = null;
            } else {
                this.title = str;
            }
            if ((i & 4) == 0) {
                this.cover_medium = null;
            } else {
                this.cover_medium = str2;
            }
            if ((i & 8) == 0) {
                this.cover_xl = null;
            } else {
                this.cover_xl = str3;
            }
            if ((i & 16) == 0) {
                this.nb_tracks = null;
            } else {
                this.nb_tracks = num;
            }
            if ((i & 32) == 0) {
                this.artist = null;
            } else {
                this.artist = artistRef;
            }
        }
    }

    public final class AlbumMatch {
        public final String album;
        public final String artist;
        public final String coverURL;
        public final String thumbnailURL;
        public final Integer trackCount;

        public AlbumMatch(String album, String artist, Integer num, String str, String coverURL) {
            Intrinsics.checkNotNullParameter(album, "album");
            Intrinsics.checkNotNullParameter(artist, "artist");
            Intrinsics.checkNotNullParameter(coverURL, "coverURL");
            this.album = album;
            this.artist = artist;
            this.trackCount = num;
            this.thumbnailURL = str;
            this.coverURL = coverURL;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AlbumMatch)) {
                return false;
            }
            AlbumMatch albumMatch = (AlbumMatch) obj;
            return Intrinsics.areEqual(this.album, albumMatch.album) && Intrinsics.areEqual(this.artist, albumMatch.artist) && Intrinsics.areEqual(this.trackCount, albumMatch.trackCount) && Intrinsics.areEqual(this.thumbnailURL, albumMatch.thumbnailURL) && Intrinsics.areEqual(this.coverURL, albumMatch.coverURL);
        }

        public final int hashCode() {
            int m = Scale$$ExternalSyntheticOutline0.m(this.album.hashCode() * 31, 31, this.artist);
            Integer num = this.trackCount;
            int hashCode = (m + (num == null ? 0 : num.hashCode())) * 31;
            String str = this.thumbnailURL;
            return this.coverURL.hashCode() + ((hashCode + (str != null ? str.hashCode() : 0)) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("AlbumMatch(album=");
            sb.append(this.album);
            sb.append(", artist=");
            sb.append(this.artist);
            sb.append(", trackCount=");
            sb.append(this.trackCount);
            sb.append(", thumbnailURL=");
            sb.append(this.thumbnailURL);
            sb.append(", coverURL=");
            return Scale$$ExternalSyntheticOutline0.m(sb, this.coverURL, ")");
        }
    }

    public final class AlbumRef {
        public static final Companion Companion = new Companion();
        public final String cover_big;
        public final String cover_medium;
        public final String cover_xl;
        public final Long id;
        public final String release_date;
        public final String title;

        public final class Companion {
            public final KSerializer serializer() {
                return DeezerLookup$AlbumRef$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ AlbumRef(int i, Long l, String str, String str2, String str3, String str4, String str5) {
            if ((i & 1) == 0) {
                this.id = null;
            } else {
                this.id = l;
            }
            if ((i & 2) == 0) {
                this.title = null;
            } else {
                this.title = str;
            }
            if ((i & 4) == 0) {
                this.cover_medium = null;
            } else {
                this.cover_medium = str2;
            }
            if ((i & 8) == 0) {
                this.cover_big = null;
            } else {
                this.cover_big = str3;
            }
            if ((i & 16) == 0) {
                this.cover_xl = null;
            } else {
                this.cover_xl = str4;
            }
            if ((i & 32) == 0) {
                this.release_date = null;
            } else {
                this.release_date = str5;
            }
        }
    }

    public final class ArtistRef {
        public static final Companion Companion = new Companion();
        public final String name;

        public final class Companion {
            public final KSerializer serializer() {
                return DeezerLookup$ArtistRef$$serializer.INSTANCE;
            }
        }
    }

    public final class ErrorBody {
        public static final Companion Companion = new Companion();
        public final Info error;

        public final class Companion {
            public final KSerializer serializer() {
                return DeezerLookup$ErrorBody$$serializer.INSTANCE;
            }
        }

        public final class Info {
            public static final Companion Companion = new Companion();
            public final Integer code;
            public final String message;
            public final String type;

            public final class Companion {
                public final KSerializer serializer() {
                    return DeezerLookup$ErrorBody$Info$$serializer.INSTANCE;
                }
            }

            public /* synthetic */ Info(int i, String str, String str2, Integer num) {
                if ((i & 1) == 0) {
                    this.type = null;
                } else {
                    this.type = str;
                }
                if ((i & 2) == 0) {
                    this.message = null;
                } else {
                    this.message = str2;
                }
                if ((i & 4) == 0) {
                    this.code = null;
                } else {
                    this.code = num;
                }
            }
        }

        public /* synthetic */ ErrorBody(int i, Info info) {
            if ((i & 1) == 0) {
                this.error = null;
            } else {
                this.error = info;
            }
        }
    }

    public final class Page<T> {
        public static final Companion Companion = new Companion();
        public final List data;

        public final class Companion {
            public final <T> KSerializer serializer(final KSerializer typeSerial0) {
                Intrinsics.checkNotNullParameter(typeSerial0, "typeSerial0");
                return new GeneratedSerializer(typeSerial0) { // from class: com.sonora.player.tags.online.DeezerLookup$Page$$serializer
                    private final SerialDescriptor descriptor;
                    public final /* synthetic */ KSerializer typeSerial0;

                    {
                        Intrinsics.checkNotNullParameter(typeSerial0, "typeSerial0");
                        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sonora.player.tags.online.DeezerLookup.Page", this, 1);
                        pluginGeneratedSerialDescriptor.addElement("data", true);
                        this.descriptor = pluginGeneratedSerialDescriptor;
                        this.typeSerial0 = typeSerial0;
                    }

                    @Override // kotlinx.serialization.internal.GeneratedSerializer
                    public final KSerializer[] childSerializers() {
                        return new KSerializer[]{Collections.getNullable(new ArrayListSerializer(this.typeSerial0))};
                    }

                    @Override // kotlinx.serialization.KSerializer
                    public final Object deserialize(Decoder decoder) {
                        SerialDescriptor serialDescriptor = this.descriptor;
                        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
                        List list = null;
                        boolean z = true;
                        int i = 0;
                        while (z) {
                            int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
                            if (decodeElementIndex == -1) {
                                z = false;
                            } else {
                                if (decodeElementIndex != 0) {
                                    throw new UnknownFieldException(decodeElementIndex);
                                }
                                list = (List) beginStructure.decodeNullableSerializableElement(serialDescriptor, 0, new ArrayListSerializer(this.typeSerial0), list);
                                i = 1;
                            }
                        }
                        beginStructure.endStructure(serialDescriptor);
                        return new DeezerLookup.Page(i, list);
                    }

                    @Override // kotlinx.serialization.KSerializer
                    public final SerialDescriptor getDescriptor() {
                        return this.descriptor;
                    }

                    @Override // kotlinx.serialization.KSerializer
                    public final void serialize(StreamingJsonEncoder streamingJsonEncoder, Object obj) {
                        DeezerLookup.Page value = (DeezerLookup.Page) obj;
                        Intrinsics.checkNotNullParameter(value, "value");
                        SerialDescriptor serialDescriptor = this.descriptor;
                        StreamingJsonEncoder beginStructure = streamingJsonEncoder.beginStructure(serialDescriptor);
                        DeezerLookup.Page.Companion companion = DeezerLookup.Page.Companion;
                        boolean shouldEncodeElementDefault = beginStructure.shouldEncodeElementDefault(serialDescriptor);
                        List list = value.data;
                        if (shouldEncodeElementDefault || list != null) {
                            beginStructure.encodeNullableSerializableElement(serialDescriptor, 0, new ArrayListSerializer(this.typeSerial0), list);
                        }
                        beginStructure.endStructure(serialDescriptor);
                    }

                    @Override // kotlinx.serialization.internal.GeneratedSerializer
                    public final KSerializer[] typeParametersSerializers() {
                        return new KSerializer[]{this.typeSerial0};
                    }
                };
            }
        }

        static {
            new PluginGeneratedSerialDescriptor("com.sonora.player.tags.online.DeezerLookup.Page", null, 1).addElement("data", true);
        }

        public /* synthetic */ Page(int i, List list) {
            if ((i & 1) == 0) {
                this.data = null;
            } else {
                this.data = list;
            }
        }
    }

    public final class TrackDetail {
        public static final Companion Companion = new Companion();
        public final AlbumRef album;
        public final Double bpm;
        public final Integer disk_number;
        public final String release_date;
        public final Integer track_position;

        public final class Companion {
            public final KSerializer serializer() {
                return DeezerLookup$TrackDetail$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ TrackDetail(int i, Integer num, Integer num2, String str, Double d, AlbumRef albumRef) {
            if ((i & 1) == 0) {
                this.track_position = null;
            } else {
                this.track_position = num;
            }
            if ((i & 2) == 0) {
                this.disk_number = null;
            } else {
                this.disk_number = num2;
            }
            if ((i & 4) == 0) {
                this.release_date = null;
            } else {
                this.release_date = str;
            }
            if ((i & 8) == 0) {
                this.bpm = null;
            } else {
                this.bpm = d;
            }
            if ((i & 16) == 0) {
                this.album = null;
            } else {
                this.album = albumRef;
            }
        }
    }

    public final class TrackHit {
        public static final Companion Companion = new Companion();
        public final AlbumRef album;
        public final ArtistRef artist;
        public final Integer duration;
        public final Long id;
        public final String title;

        public final class Companion {
            public final KSerializer serializer() {
                return DeezerLookup$TrackHit$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ TrackHit(int i, Long l, String str, Integer num, ArtistRef artistRef, AlbumRef albumRef) {
            if ((i & 1) == 0) {
                this.id = null;
            } else {
                this.id = l;
            }
            if ((i & 2) == 0) {
                this.title = null;
            } else {
                this.title = str;
            }
            if ((i & 4) == 0) {
                this.duration = null;
            } else {
                this.duration = num;
            }
            if ((i & 8) == 0) {
                this.artist = null;
            } else {
                this.artist = artistRef;
            }
            if ((i & 16) == 0) {
                this.album = null;
            } else {
                this.album = albumRef;
            }
        }
    }

    public /* synthetic */ DeezerLookup(int i) {
        this.$r8$classId = i;
    }

    public static Integer bestMatchIndex$app_release(ArrayList arrayList, ArrayList arrayList2, String artist, String album, boolean z) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(artist, "artist");
        Intrinsics.checkNotNullParameter(album, "album");
        String normalise = LookupText.normalise(album);
        String normalise2 = LookupText.normalise(artist);
        Integer num = null;
        if (normalise.length() == 0) {
            return null;
        }
        if (z && normalise2.length() == 0) {
            return null;
        }
        Iterator it = arrayList.iterator();
        int i3 = 0;
        int i4 = 0;
        while (it.hasNext()) {
            int i5 = i3 + 1;
            String s = (String) it.next();
            Intrinsics.checkNotNullParameter(s, "s");
            String s2 = LookupText.strippingEditionSuffixes(s);
            Intrinsics.checkNotNullParameter(s2, "s");
            String normalise3 = LookupText.normalise(s2);
            if (normalise3.length() != 0) {
                if (!normalise3.equals(normalise)) {
                    i = (!z && (StringsKt__StringsJVMKt.startsWith(normalise3, normalise, false) || StringsKt__StringsJVMKt.startsWith(normalise, normalise3, false))) ? 2 : 4;
                }
                String s3 = i3 < arrayList2.size() ? (String) arrayList2.get(i3) : "";
                Intrinsics.checkNotNullParameter(s3, "s");
                String normalise4 = LookupText.normalise(s3);
                int i6 = (normalise2.length() <= 0 || !normalise4.equals(normalise2)) ? (normalise2.length() <= 0 || normalise4.length() <= 0 || !(StringsKt.contains(normalise4, normalise2, false) || StringsKt.contains(normalise2, normalise4, false))) ? 0 : 1 : 3;
                if ((!z || i6 != 0) && (i2 = i + i6) > i4) {
                    num = Integer.valueOf(i3);
                    i3 = i5;
                    i4 = i2;
                }
            }
            i3 = i5;
        }
        return num;
    }

    public static ArrayList getEnabledSources() {
        EnumEntriesList enumEntriesList = LookupSource.$ENTRIES;
        ArrayList arrayList = new ArrayList();
        enumEntriesList.getClass();
        UIntArray.Iterator iterator = new UIntArray.Iterator(4, enumEntriesList);
        while (iterator.hasNext()) {
            Object next = iterator.next();
            if (((LookupSource) next).isEnabled()) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public static Throwable mapped(Throwable th) {
        if ((th instanceof CancellationException) || (th instanceof TagLookupError)) {
            return th;
        }
        LookupNetworkError lookupNetworkError = th instanceof LookupNetworkError ? (LookupNetworkError) th : null;
        if (lookupNetworkError == null) {
            int i = TagLookupError.$r8$clinit;
            return LookupImages.getBadResponse();
        }
        int ordinal = lookupNetworkError.reason.ordinal();
        if (ordinal == 0 || ordinal == 1) {
            return new TagLookupError(TagLookupError.Kind.offline);
        }
        if (ordinal != 2) {
            throw new HttpException();
        }
        int i2 = TagLookupError.$r8$clinit;
        return LookupImages.getBadResponse();
    }

    public static Object normalizedJPEG$default(DeezerLookup deezerLookup, byte[] bArr, ContinuationImpl continuationImpl) {
        deezerLookup.getClass();
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        return JobKt.withContext(Dispatchers.Default, new ITunesTagLookup$normalizedJPEG$2(bArr, 1200, null), continuationImpl);
    }

    public static String url(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (StringsKt__StringsJVMKt.startsWith(str, "https://", false) || StringsKt__StringsJVMKt.startsWith(str, "http://", false)) {
            return StringsKt__StringsJVMKt.startsWith(str, "http://", false) ? "https://".concat(StringsKt.drop(str, 7)) : str;
        }
        return null;
    }

    public static String url$1(String str) {
        if (str == null || StringsKt.isBlank(str) || StringsKt.contains$default(str, ' ')) {
            return null;
        }
        return str;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|7|(1:(1:(2:11|12)(2:14|15))(2:16|17))(3:21|22|(1:24))|18|19))|35|6|7|(0)(0)|18|19|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003e, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006d, code lost:
    
        throw r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003c, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0053, code lost:
    
        if (r7 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005b, code lost:
    
        r0.L$0 = null;
        r0.L$1 = null;
        r0.L$2 = null;
        r0.label = 2;
        r8 = r5.downloadArtwork(r7, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0068, code lost:
    
        if (r8 == r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006a, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006c, code lost:
    
        throw r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object downloadArtwork(String str, String str2, ContinuationImpl continuationImpl) {
        ITunesTagLookup$downloadArtwork$1 iTunesTagLookup$downloadArtwork$1;
        int i;
        if (continuationImpl instanceof ITunesTagLookup$downloadArtwork$1) {
            iTunesTagLookup$downloadArtwork$1 = (ITunesTagLookup$downloadArtwork$1) continuationImpl;
            int i2 = iTunesTagLookup$downloadArtwork$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iTunesTagLookup$downloadArtwork$1.label = i2 - Integer.MIN_VALUE;
                Object obj = iTunesTagLookup$downloadArtwork$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = iTunesTagLookup$downloadArtwork$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    iTunesTagLookup$downloadArtwork$1.L$0 = this;
                    iTunesTagLookup$downloadArtwork$1.L$1 = str;
                    iTunesTagLookup$downloadArtwork$1.L$2 = str2;
                    iTunesTagLookup$downloadArtwork$1.label = 1;
                    obj = downloadArtwork(str, iTunesTagLookup$downloadArtwork$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    str2 = iTunesTagLookup$downloadArtwork$1.L$2;
                    str = iTunesTagLookup$downloadArtwork$1.L$1;
                    this = iTunesTagLookup$downloadArtwork$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                return obj;
            }
        }
        iTunesTagLookup$downloadArtwork$1 = new ITunesTagLookup$downloadArtwork$1(this, continuationImpl);
        Object obj2 = iTunesTagLookup$downloadArtwork$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = iTunesTagLookup$downloadArtwork$1.label;
        if (i != 0) {
        }
        return obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r10v11, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r10v7, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r10v9, types: [byte[], java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Serializable downloadCover(LookupSource lookupSource, String str, String str2, ContinuationImpl continuationImpl) {
        ArtworkFinder$Companion$downloadCover$1 artworkFinder$Companion$downloadCover$1;
        int i;
        try {
            if (continuationImpl instanceof ArtworkFinder$Companion$downloadCover$1) {
                artworkFinder$Companion$downloadCover$1 = (ArtworkFinder$Companion$downloadCover$1) continuationImpl;
                int i2 = artworkFinder$Companion$downloadCover$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    artworkFinder$Companion$downloadCover$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = artworkFinder$Companion$downloadCover$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    i = artworkFinder$Companion$downloadCover$1.label;
                    if (i == 0) {
                        if (i == 1) {
                            ResultKt.throwOnFailure(obj);
                            return (byte[]) obj;
                        }
                        if (i == 2) {
                            ResultKt.throwOnFailure(obj);
                            return (byte[]) obj;
                        }
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return (byte[]) obj;
                    }
                    ResultKt.throwOnFailure(obj);
                    int ordinal = lookupSource.ordinal();
                    if (ordinal == 0) {
                        artworkFinder$Companion$downloadCover$1.label = 1;
                        obj = downloadITunesCover(str, str2, artworkFinder$Companion$downloadCover$1);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        return (byte[]) obj;
                    }
                    if (ordinal == 1) {
                        artworkFinder$Companion$downloadCover$1.label = 2;
                        obj = downloadDeezerCover(str, str2, artworkFinder$Companion$downloadCover$1);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        return (byte[]) obj;
                    }
                    if (ordinal != 2) {
                        throw new HttpException();
                    }
                    artworkFinder$Companion$downloadCover$1.label = 3;
                    obj = downloadMusicBrainzCover(str, str2, artworkFinder$Companion$downloadCover$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    return (byte[]) obj;
                }
            }
            if (i == 0) {
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return null;
        }
        artworkFinder$Companion$downloadCover$1 = new ArtworkFinder$Companion$downloadCover$1(this, continuationImpl);
        Object obj2 = artworkFinder$Companion$downloadCover$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = artworkFinder$Companion$downloadCover$1.label;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008d A[LOOP:0: B:17:0x0087->B:19:0x008d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ac A[LOOP:1: B:22:0x00a6->B:24:0x00ac, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object downloadDeezerCover(String str, String s, ContinuationImpl continuationImpl) {
        ArtworkFinder$Companion$downloadDeezerCover$1 artworkFinder$Companion$downloadDeezerCover$1;
        int i;
        String obj;
        String strippingEditionSuffixes;
        Iterator it;
        Iterator it2;
        Integer bestMatchIndex$app_release;
        if (continuationImpl instanceof ArtworkFinder$Companion$downloadDeezerCover$1) {
            artworkFinder$Companion$downloadDeezerCover$1 = (ArtworkFinder$Companion$downloadDeezerCover$1) continuationImpl;
            int i2 = artworkFinder$Companion$downloadDeezerCover$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                artworkFinder$Companion$downloadDeezerCover$1.label = i2 - Integer.MIN_VALUE;
                Object obj2 = artworkFinder$Companion$downloadDeezerCover$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = artworkFinder$Companion$downloadDeezerCover$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    obj = StringsKt.trim(str).toString();
                    Intrinsics.checkNotNullParameter(s, "s");
                    strippingEditionSuffixes = LookupText.strippingEditionSuffixes(s);
                    if (!LookupText.isPlaceholder(obj) && !LookupText.isPlaceholder(strippingEditionSuffixes)) {
                        DeezerLookup deezerLookup = INSTANCE;
                        artworkFinder$Companion$downloadDeezerCover$1.L$0 = this;
                        artworkFinder$Companion$downloadDeezerCover$1.L$1 = obj;
                        artworkFinder$Companion$downloadDeezerCover$1.L$2 = strippingEditionSuffixes;
                        artworkFinder$Companion$downloadDeezerCover$1.label = 1;
                        obj2 = deezerLookup.searchAlbums(obj, strippingEditionSuffixes, 8, artworkFinder$Companion$downloadDeezerCover$1);
                        if (obj2 == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    return null;
                }
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj2);
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str2 = artworkFinder$Companion$downloadDeezerCover$1.L$2;
                obj = artworkFinder$Companion$downloadDeezerCover$1.L$1;
                DeezerLookup deezerLookup2 = artworkFinder$Companion$downloadDeezerCover$1.L$0;
                ResultKt.throwOnFailure(obj2);
                strippingEditionSuffixes = str2;
                this = deezerLookup2;
                List list = (List) obj2;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AlbumMatch) it.next()).album);
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((AlbumMatch) it2.next()).artist);
                }
                this.getClass();
                bestMatchIndex$app_release = bestMatchIndex$app_release(arrayList, arrayList2, obj, strippingEditionSuffixes, true);
                if (bestMatchIndex$app_release != null) {
                    String str3 = ((AlbumMatch) list.get(bestMatchIndex$app_release.intValue())).coverURL;
                    artworkFinder$Companion$downloadDeezerCover$1.L$0 = null;
                    artworkFinder$Companion$downloadDeezerCover$1.L$1 = null;
                    artworkFinder$Companion$downloadDeezerCover$1.L$2 = null;
                    artworkFinder$Companion$downloadDeezerCover$1.label = 2;
                    obj2 = this.downloadImage(str3, 12.0d, artworkFinder$Companion$downloadDeezerCover$1);
                    return obj2 == coroutineSingletons ? coroutineSingletons : obj2;
                }
                return null;
            }
        }
        artworkFinder$Companion$downloadDeezerCover$1 = new ArtworkFinder$Companion$downloadDeezerCover$1(this, continuationImpl);
        Object obj22 = artworkFinder$Companion$downloadDeezerCover$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = artworkFinder$Companion$downloadDeezerCover$1.label;
        if (i != 0) {
        }
        List list2 = (List) obj22;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        it = list2.iterator();
        while (it.hasNext()) {
        }
        ArrayList arrayList22 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        it2 = list2.iterator();
        while (it2.hasNext()) {
        }
        this.getClass();
        bestMatchIndex$app_release = bestMatchIndex$app_release(arrayList3, arrayList22, obj, strippingEditionSuffixes, true);
        if (bestMatchIndex$app_release != null) {
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x011d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object downloadITunesCover(String str, String s, ContinuationImpl continuationImpl) {
        ArtworkFinder$Companion$downloadITunesCover$1 artworkFinder$Companion$downloadITunesCover$1;
        int i;
        String strippingEditionSuffixes;
        String str2;
        LookupResponse lookupResponse;
        String str3;
        DeezerLookup deezerLookup;
        String str4;
        ArtworkFinder$Companion$SearchResponse artworkFinder$Companion$SearchResponse;
        String str5;
        DeezerLookup deezerLookup2 = this;
        if (continuationImpl instanceof ArtworkFinder$Companion$downloadITunesCover$1) {
            artworkFinder$Companion$downloadITunesCover$1 = (ArtworkFinder$Companion$downloadITunesCover$1) continuationImpl;
            int i2 = artworkFinder$Companion$downloadITunesCover$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                artworkFinder$Companion$downloadITunesCover$1.label = i2 - Integer.MIN_VALUE;
                Object obj = artworkFinder$Companion$downloadITunesCover$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = artworkFinder$Companion$downloadITunesCover$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    String obj2 = StringsKt.trim(str).toString();
                    Intrinsics.checkNotNullParameter(s, "s");
                    strippingEditionSuffixes = LookupText.strippingEditionSuffixes(s);
                    if (strippingEditionSuffixes.length() != 0) {
                        Locale ROOT = Locale.ROOT;
                        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                        String lowerCase = strippingEditionSuffixes.toLowerCase(ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        if (!lowerCase.equals("unknown album")) {
                            LookupHTTP lookupHTTP = LookupHTTP.INSTANCE;
                            String url = LookupHTTP.url("https://itunes.apple.com/search", CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{new Pair("term", StringsKt.trim(ErrorCode$EnumUnboxingLocalUtility.m(obj2, " ", strippingEditionSuffixes), ' ', '\t')), new Pair("entity", "album"), new Pair("limit", "8")}));
                            if (url == null) {
                                return null;
                            }
                            OkHttpLookupFetcher okHttpLookupFetcher = (OkHttpLookupFetcher) LookupHTTP.okHttp$delegate.getValue();
                            LookupRequest lookupRequest = new LookupRequest(url, 12.0d, null, true, 4);
                            artworkFinder$Companion$downloadITunesCover$1.L$0 = deezerLookup2;
                            artworkFinder$Companion$downloadITunesCover$1.L$1 = obj2;
                            artworkFinder$Companion$downloadITunesCover$1.L$2 = strippingEditionSuffixes;
                            artworkFinder$Companion$downloadITunesCover$1.label = 1;
                            Object fetch = okHttpLookupFetcher.fetch(lookupRequest, artworkFinder$Companion$downloadITunesCover$1);
                            if (fetch == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            str2 = obj2;
                            obj = fetch;
                        }
                    }
                    return null;
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            ResultKt.throwOnFailure(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str4 = artworkFinder$Companion$downloadITunesCover$1.L$2;
                    str3 = artworkFinder$Companion$downloadITunesCover$1.L$1;
                    deezerLookup = artworkFinder$Companion$downloadITunesCover$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    artworkFinder$Companion$SearchResponse = (ArtworkFinder$Companion$SearchResponse) obj;
                    if (artworkFinder$Companion$SearchResponse != null) {
                        return null;
                    }
                    deezerLookup.getClass();
                    List list = artworkFinder$Companion$SearchResponse.results;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator it = list.iterator();
                    while (true) {
                        String str6 = "";
                        if (!it.hasNext()) {
                            break;
                        }
                        String str7 = ((ArtworkFinder$Companion$SearchResponse.Result) it.next()).collectionName;
                        if (str7 != null) {
                            str6 = str7;
                        }
                        arrayList.add(str6);
                    }
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        String str8 = ((ArtworkFinder$Companion$SearchResponse.Result) it2.next()).artistName;
                        if (str8 == null) {
                            str8 = "";
                        }
                        arrayList2.add(str8);
                    }
                    Integer bestMatchIndex$app_release = bestMatchIndex$app_release(arrayList, arrayList2, str3, str4, false);
                    ArtworkFinder$Companion$SearchResponse.Result result = bestMatchIndex$app_release != null ? (ArtworkFinder$Companion$SearchResponse.Result) list.get(bestMatchIndex$app_release.intValue()) : null;
                    if (result == null || (str5 = result.artworkUrl100) == null) {
                        return null;
                    }
                    String replace = StringsKt__StringsJVMKt.replace(str5, "100x100bb", "600x600bb", false);
                    artworkFinder$Companion$downloadITunesCover$1.L$0 = null;
                    artworkFinder$Companion$downloadITunesCover$1.L$1 = null;
                    artworkFinder$Companion$downloadITunesCover$1.L$2 = null;
                    artworkFinder$Companion$downloadITunesCover$1.label = 3;
                    obj = deezerLookup.downloadImage(replace, 60.0d, artworkFinder$Companion$downloadITunesCover$1);
                    return obj == coroutineSingletons ? coroutineSingletons : obj;
                }
                String str9 = artworkFinder$Companion$downloadITunesCover$1.L$2;
                String str10 = artworkFinder$Companion$downloadITunesCover$1.L$1;
                DeezerLookup deezerLookup3 = artworkFinder$Companion$downloadITunesCover$1.L$0;
                ResultKt.throwOnFailure(obj);
                strippingEditionSuffixes = str9;
                deezerLookup2 = deezerLookup3;
                str2 = str10;
                lookupResponse = (LookupResponse) obj;
                if (lookupResponse.status == 200) {
                    return null;
                }
                LookupHTTP lookupHTTP2 = LookupHTTP.INSTANCE;
                KSerializer serializer = ArtworkFinder$Companion$SearchResponse.Companion.serializer();
                artworkFinder$Companion$downloadITunesCover$1.L$0 = deezerLookup2;
                artworkFinder$Companion$downloadITunesCover$1.L$1 = str2;
                artworkFinder$Companion$downloadITunesCover$1.L$2 = strippingEditionSuffixes;
                artworkFinder$Companion$downloadITunesCover$1.label = 2;
                obj = LookupHTTP.decodeOffMain(serializer, lookupResponse.body, artworkFinder$Companion$downloadITunesCover$1);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
                str3 = str2;
                String str11 = strippingEditionSuffixes;
                deezerLookup = deezerLookup2;
                str4 = str11;
                artworkFinder$Companion$SearchResponse = (ArtworkFinder$Companion$SearchResponse) obj;
                if (artworkFinder$Companion$SearchResponse != null) {
                }
            }
        }
        artworkFinder$Companion$downloadITunesCover$1 = new ArtworkFinder$Companion$downloadITunesCover$1(deezerLookup2, continuationImpl);
        Object obj3 = artworkFinder$Companion$downloadITunesCover$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = artworkFinder$Companion$downloadITunesCover$1.label;
        if (i != 0) {
        }
        lookupResponse = (LookupResponse) obj3;
        if (lookupResponse.status == 200) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0062 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Type inference failed for: r10v10, types: [byte[], java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Serializable downloadImage(String str, double d, ContinuationImpl continuationImpl) {
        ArtworkFinder$Companion$downloadImage$1 artworkFinder$Companion$downloadImage$1;
        int i;
        LookupResponse lookupResponse;
        if (continuationImpl instanceof ArtworkFinder$Companion$downloadImage$1) {
            artworkFinder$Companion$downloadImage$1 = (ArtworkFinder$Companion$downloadImage$1) continuationImpl;
            int i2 = artworkFinder$Companion$downloadImage$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                artworkFinder$Companion$downloadImage$1.label = i2 - Integer.MIN_VALUE;
                Object obj = artworkFinder$Companion$downloadImage$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = artworkFinder$Companion$downloadImage$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    LookupHTTP lookupHTTP = LookupHTTP.INSTANCE;
                    OkHttpLookupFetcher okHttpLookupFetcher = (OkHttpLookupFetcher) LookupHTTP.okHttp$delegate.getValue();
                    LookupRequest lookupRequest = new LookupRequest(str, d, null, true, 4);
                    artworkFinder$Companion$downloadImage$1.label = 1;
                    obj = okHttpLookupFetcher.fetch(lookupRequest, artworkFinder$Companion$downloadImage$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                lookupResponse = (LookupResponse) obj;
                if (lookupResponse.status == 200) {
                    return null;
                }
                ?? r10 = lookupResponse.body;
                if (BytesKt.of(r10) == null) {
                    return null;
                }
                return r10;
            }
        }
        artworkFinder$Companion$downloadImage$1 = new ArtworkFinder$Companion$downloadImage$1(this, continuationImpl);
        Object obj2 = artworkFinder$Companion$downloadImage$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = artworkFinder$Companion$downloadImage$1.label;
        if (i != 0) {
        }
        lookupResponse = (LookupResponse) obj2;
        if (lookupResponse.status == 200) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008d A[LOOP:0: B:17:0x0087->B:19:0x008d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ac A[LOOP:1: B:22:0x00a6->B:24:0x00ac, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object downloadMusicBrainzCover(String str, String s, ContinuationImpl continuationImpl) {
        ArtworkFinder$Companion$downloadMusicBrainzCover$1 artworkFinder$Companion$downloadMusicBrainzCover$1;
        int i;
        String obj;
        String strippingEditionSuffixes;
        Iterator it;
        Iterator it2;
        Integer bestMatchIndex$app_release;
        if (continuationImpl instanceof ArtworkFinder$Companion$downloadMusicBrainzCover$1) {
            artworkFinder$Companion$downloadMusicBrainzCover$1 = (ArtworkFinder$Companion$downloadMusicBrainzCover$1) continuationImpl;
            int i2 = artworkFinder$Companion$downloadMusicBrainzCover$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                artworkFinder$Companion$downloadMusicBrainzCover$1.label = i2 - Integer.MIN_VALUE;
                Object obj2 = artworkFinder$Companion$downloadMusicBrainzCover$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = artworkFinder$Companion$downloadMusicBrainzCover$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    obj = StringsKt.trim(str).toString();
                    Intrinsics.checkNotNullParameter(s, "s");
                    strippingEditionSuffixes = LookupText.strippingEditionSuffixes(s);
                    if (!LookupText.isPlaceholder(obj) && !LookupText.isPlaceholder(strippingEditionSuffixes)) {
                        MusicBrainzLookup musicBrainzLookup = MusicBrainzLookup.INSTANCE;
                        artworkFinder$Companion$downloadMusicBrainzCover$1.L$0 = this;
                        artworkFinder$Companion$downloadMusicBrainzCover$1.L$1 = obj;
                        artworkFinder$Companion$downloadMusicBrainzCover$1.L$2 = strippingEditionSuffixes;
                        artworkFinder$Companion$downloadMusicBrainzCover$1.label = 1;
                        obj2 = musicBrainzLookup.searchReleases(obj, strippingEditionSuffixes, 8, artworkFinder$Companion$downloadMusicBrainzCover$1);
                        if (obj2 == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    return null;
                }
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj2);
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str2 = artworkFinder$Companion$downloadMusicBrainzCover$1.L$2;
                obj = artworkFinder$Companion$downloadMusicBrainzCover$1.L$1;
                DeezerLookup deezerLookup = artworkFinder$Companion$downloadMusicBrainzCover$1.L$0;
                ResultKt.throwOnFailure(obj2);
                strippingEditionSuffixes = str2;
                this = deezerLookup;
                List list = (List) obj2;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((MusicBrainzLookup.ReleaseMatch) it.next()).album);
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((MusicBrainzLookup.ReleaseMatch) it2.next()).artist);
                }
                this.getClass();
                bestMatchIndex$app_release = bestMatchIndex$app_release(arrayList, arrayList2, obj, strippingEditionSuffixes, true);
                if (bestMatchIndex$app_release != null) {
                    MusicBrainzLookup.ReleaseMatch releaseMatch = (MusicBrainzLookup.ReleaseMatch) list.get(bestMatchIndex$app_release.intValue());
                    MusicBrainzLookup musicBrainzLookup2 = MusicBrainzLookup.INSTANCE;
                    String str3 = releaseMatch.releaseID;
                    artworkFinder$Companion$downloadMusicBrainzCover$1.L$0 = null;
                    artworkFinder$Companion$downloadMusicBrainzCover$1.L$1 = null;
                    artworkFinder$Companion$downloadMusicBrainzCover$1.L$2 = null;
                    artworkFinder$Companion$downloadMusicBrainzCover$1.label = 2;
                    obj2 = musicBrainzLookup2.downloadCover(str3, releaseMatch.releaseGroupID, artworkFinder$Companion$downloadMusicBrainzCover$1);
                    return obj2 == coroutineSingletons ? coroutineSingletons : obj2;
                }
                return null;
            }
        }
        artworkFinder$Companion$downloadMusicBrainzCover$1 = new ArtworkFinder$Companion$downloadMusicBrainzCover$1(this, continuationImpl);
        Object obj22 = artworkFinder$Companion$downloadMusicBrainzCover$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = artworkFinder$Companion$downloadMusicBrainzCover$1.label;
        if (i != 0) {
        }
        List list2 = (List) obj22;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        it = list2.iterator();
        while (it.hasNext()) {
        }
        ArrayList arrayList22 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        it2 = list2.iterator();
        while (it2.hasNext()) {
        }
        this.getClass();
        bestMatchIndex$app_release = bestMatchIndex$app_release(arrayList3, arrayList22, obj, strippingEditionSuffixes, true);
        if (bestMatchIndex$app_release != null) {
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object enrich(TagLookupCandidate tagLookupCandidate, ContinuationImpl continuationImpl) {
        DeezerLookup$enrich$1 deezerLookup$enrich$1;
        int i;
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        Ref$ObjectRef ref$ObjectRef3;
        Ref$ObjectRef ref$ObjectRef4;
        TrackDetail trackDetail;
        Ref$ObjectRef ref$ObjectRef5;
        Long l;
        Ref$ObjectRef ref$ObjectRef6;
        Ref$ObjectRef ref$ObjectRef7;
        AlbumDetail albumDetail;
        List<AlbumDetail.Genres.Genre> list;
        Object obj;
        if (continuationImpl instanceof DeezerLookup$enrich$1) {
            deezerLookup$enrich$1 = (DeezerLookup$enrich$1) continuationImpl;
            int i2 = deezerLookup$enrich$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                deezerLookup$enrich$1.label = i2 - Integer.MIN_VALUE;
                Object obj2 = deezerLookup$enrich$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = deezerLookup$enrich$1.label;
                DeezerLookup deezerLookup = INSTANCE;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    ref$ObjectRef = new Ref$ObjectRef();
                    ref$ObjectRef.element = tagLookupCandidate;
                    ref$ObjectRef2 = new Ref$ObjectRef();
                    ref$ObjectRef2.element = tagLookupCandidate.deezerAlbumID;
                    ref$ObjectRef3 = new Ref$ObjectRef();
                    Long l2 = ((TagLookupCandidate) ref$ObjectRef.element).deezerTrackID;
                    if (l2 != null) {
                        DeezerLookup$enrich$2$1 deezerLookup$enrich$2$1 = new DeezerLookup$enrich$2$1(l2.longValue(), null, 0);
                        deezerLookup$enrich$1.L$0 = ref$ObjectRef;
                        deezerLookup$enrich$1.L$1 = ref$ObjectRef2;
                        deezerLookup$enrich$1.L$2 = ref$ObjectRef3;
                        deezerLookup$enrich$1.L$3 = ref$ObjectRef3;
                        deezerLookup$enrich$1.label = 1;
                        obj2 = deezerLookup.quietly(deezerLookup$enrich$2$1, deezerLookup$enrich$1);
                        if (obj2 == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        ref$ObjectRef4 = ref$ObjectRef3;
                    }
                    trackDetail = (TrackDetail) ref$ObjectRef3.element;
                    if (trackDetail != null) {
                        TagLookupCandidate tagLookupCandidate2 = (TagLookupCandidate) ref$ObjectRef.element;
                        List list2 = LookupText.trailingBrackets;
                        Integer positive = LookupText.positive(trackDetail.track_position);
                        if (positive == null) {
                            positive = ((TagLookupCandidate) ref$ObjectRef.element).trackNumber;
                        }
                        Integer num = positive;
                        Integer positive2 = LookupText.positive(trackDetail.disk_number);
                        if (positive2 == null) {
                            positive2 = ((TagLookupCandidate) ref$ObjectRef.element).discNumber;
                        }
                        Integer num2 = positive2;
                        Integer year = LookupText.year(trackDetail.release_date);
                        AlbumRef albumRef = trackDetail.album;
                        if (year == null) {
                            year = LookupText.year(albumRef != null ? albumRef.release_date : null);
                            if (year == null) {
                                year = ((TagLookupCandidate) ref$ObjectRef.element).year;
                            }
                        }
                        ref$ObjectRef.element = TagLookupCandidate.copy$default(tagLookupCandidate2, null, null, year, num, null, num2, null, null, null, null, null, null, null, 0.0d, 2096799);
                        if (ref$ObjectRef2.element == null) {
                            ref$ObjectRef2.element = albumRef != null ? albumRef.id : null;
                        }
                    }
                    ref$ObjectRef5 = new Ref$ObjectRef();
                    l = (Long) ref$ObjectRef2.element;
                    if (l != null) {
                        DeezerLookup$enrich$2$1 deezerLookup$enrich$2$12 = new DeezerLookup$enrich$2$1(l.longValue(), null, 1);
                        deezerLookup$enrich$1.L$0 = ref$ObjectRef;
                        deezerLookup$enrich$1.L$1 = ref$ObjectRef5;
                        deezerLookup$enrich$1.L$2 = ref$ObjectRef5;
                        deezerLookup$enrich$1.L$3 = null;
                        deezerLookup$enrich$1.label = 2;
                        obj2 = deezerLookup.quietly(deezerLookup$enrich$2$12, deezerLookup$enrich$1);
                        if (obj2 == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        ref$ObjectRef6 = ref$ObjectRef5;
                        ref$ObjectRef7 = ref$ObjectRef;
                        ref$ObjectRef5.element = obj2;
                        ref$ObjectRef5 = ref$ObjectRef6;
                        ref$ObjectRef = ref$ObjectRef7;
                    }
                    albumDetail = (AlbumDetail) ref$ObjectRef5.element;
                    if (albumDetail != null) {
                    }
                    return ref$ObjectRef.element;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ref$ObjectRef5 = deezerLookup$enrich$1.L$2;
                    ref$ObjectRef6 = deezerLookup$enrich$1.L$1;
                    ref$ObjectRef7 = deezerLookup$enrich$1.L$0;
                    ResultKt.throwOnFailure(obj2);
                    ref$ObjectRef5.element = obj2;
                    ref$ObjectRef5 = ref$ObjectRef6;
                    ref$ObjectRef = ref$ObjectRef7;
                    albumDetail = (AlbumDetail) ref$ObjectRef5.element;
                    if (albumDetail != null) {
                        AlbumDetail.Genres genres = albumDetail.genres;
                        if (genres != null && (list = genres.data) != null) {
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                            for (AlbumDetail.Genres.Genre genre : list) {
                                List list3 = LookupText.trailingBrackets;
                                arrayList.add(LookupText.clean(genre.name));
                            }
                            Iterator it = arrayList.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    obj = null;
                                    break;
                                }
                                obj = it.next();
                                if (((String) obj).length() > 0) {
                                    break;
                                }
                            }
                            String str = (String) obj;
                            if (str != null) {
                                ref$ObjectRef.element = TagLookupCandidate.copy$default((TagLookupCandidate) ref$ObjectRef.element, null, str, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 2097135);
                            }
                        }
                        TagLookupCandidate tagLookupCandidate3 = (TagLookupCandidate) ref$ObjectRef.element;
                        List list4 = LookupText.trailingBrackets;
                        Integer positive3 = LookupText.positive(albumDetail.nb_tracks);
                        if (positive3 == null) {
                            positive3 = ((TagLookupCandidate) ref$ObjectRef.element).trackCount;
                        }
                        TagLookupCandidate copy$default = TagLookupCandidate.copy$default(tagLookupCandidate3, null, null, null, null, positive3, null, null, null, null, null, null, null, null, 0.0d, 2097023);
                        ref$ObjectRef.element = copy$default;
                        if (copy$default.year == null) {
                            ref$ObjectRef.element = TagLookupCandidate.copy$default(copy$default, null, null, LookupText.year(albumDetail.release_date), null, null, null, null, null, null, null, null, null, null, 0.0d, 2097119);
                        }
                        ArtistRef artistRef = albumDetail.artist;
                        String clean = LookupText.clean(artistRef != null ? artistRef.name : null);
                        if (clean.length() > 0) {
                            ref$ObjectRef.element = TagLookupCandidate.copy$default((TagLookupCandidate) ref$ObjectRef.element, clean, null, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 2097143);
                        }
                        String clean2 = LookupText.clean(albumDetail.label);
                        if (clean2.length() > 0) {
                            ref$ObjectRef.element = TagLookupCandidate.copy$default((TagLookupCandidate) ref$ObjectRef.element, null, null, null, null, null, null, null, null, null, null, null, null, clean2, 0.0d, 1835007);
                        }
                        String url = url(albumDetail.cover_xl);
                        if (url != null) {
                            ref$ObjectRef.element = TagLookupCandidate.copy$default((TagLookupCandidate) ref$ObjectRef.element, null, null, null, null, null, null, null, url, null, null, null, null, null, 0.0d, 2096127);
                        }
                    }
                    return ref$ObjectRef.element;
                }
                ref$ObjectRef3 = deezerLookup$enrich$1.L$3;
                ref$ObjectRef4 = deezerLookup$enrich$1.L$2;
                ref$ObjectRef2 = deezerLookup$enrich$1.L$1;
                ref$ObjectRef = deezerLookup$enrich$1.L$0;
                ResultKt.throwOnFailure(obj2);
                ref$ObjectRef3.element = obj2;
                ref$ObjectRef3 = ref$ObjectRef4;
                trackDetail = (TrackDetail) ref$ObjectRef3.element;
                if (trackDetail != null) {
                }
                ref$ObjectRef5 = new Ref$ObjectRef();
                l = (Long) ref$ObjectRef2.element;
                if (l != null) {
                }
                albumDetail = (AlbumDetail) ref$ObjectRef5.element;
                if (albumDetail != null) {
                }
                return ref$ObjectRef.element;
            }
        }
        deezerLookup$enrich$1 = new DeezerLookup$enrich$1(this, continuationImpl);
        Object obj22 = deezerLookup$enrich$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = deezerLookup$enrich$1.label;
        DeezerLookup deezerLookup2 = INSTANCE;
        if (i != 0) {
        }
        ref$ObjectRef3.element = obj22;
        ref$ObjectRef3 = ref$ObjectRef4;
        trackDetail = (TrackDetail) ref$ObjectRef3.element;
        if (trackDetail != null) {
        }
        ref$ObjectRef5 = new Ref$ObjectRef();
        l = (Long) ref$ObjectRef2.element;
        if (l != null) {
        }
        albumDetail = (AlbumDetail) ref$ObjectRef5.element;
        if (albumDetail != null) {
        }
        return ref$ObjectRef.element;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00bd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ba A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object fetch(KSerializer kSerializer, String str, List list, ContinuationImpl continuationImpl) {
        DeezerLookup$fetch$1 deezerLookup$fetch$1;
        int i;
        Pair pair;
        KSerializer kSerializer2;
        byte[] bArr;
        ErrorBody errorBody;
        ErrorBody.Info info;
        if (continuationImpl instanceof DeezerLookup$fetch$1) {
            deezerLookup$fetch$1 = (DeezerLookup$fetch$1) continuationImpl;
            int i2 = deezerLookup$fetch$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                deezerLookup$fetch$1.label = i2 - Integer.MIN_VALUE;
                Object obj = deezerLookup$fetch$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = deezerLookup$fetch$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    LookupHTTP lookupHTTP = LookupHTTP.INSTANCE;
                    String url = LookupHTTP.url(str, list);
                    if (url == null) {
                        int i3 = TagLookupError.$r8$clinit;
                        throw LookupImages.getBadResponse();
                    }
                    deezerLookup$fetch$1.L$0 = kSerializer;
                    deezerLookup$fetch$1.label = 1;
                    obj = LookupHTTP.get$default(lookupHTTP, url, 0.0d, deezerLookup$fetch$1, 6);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else if (i == 1) {
                    kSerializer = deezerLookup$fetch$1.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        if (obj != null) {
                            return obj;
                        }
                        int i4 = TagLookupError.$r8$clinit;
                        throw LookupImages.getBadResponse();
                    }
                    bArr = deezerLookup$fetch$1.L$1;
                    kSerializer2 = deezerLookup$fetch$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    errorBody = (ErrorBody) obj;
                    if (errorBody == null && (info = errorBody.error) != null) {
                        Integer num = info.code;
                        if (num == null || num.intValue() != 800) {
                            int i5 = TagLookupError.$r8$clinit;
                            throw LookupImages.getBadResponse();
                        }
                        int i6 = TagLookupError.$r8$clinit;
                        throw LookupImages.getNoResults();
                    }
                    LookupHTTP lookupHTTP2 = LookupHTTP.INSTANCE;
                    deezerLookup$fetch$1.L$0 = null;
                    deezerLookup$fetch$1.L$1 = null;
                    deezerLookup$fetch$1.label = 3;
                    obj = LookupHTTP.decodeOffMain(kSerializer2, bArr, deezerLookup$fetch$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    if (obj != null) {
                    }
                }
                pair = (Pair) obj;
                byte[] bArr2 = (byte[]) pair.first;
                if (((Number) pair.second).intValue() == 200) {
                    int i7 = TagLookupError.$r8$clinit;
                    throw LookupImages.getBadResponse();
                }
                LookupHTTP lookupHTTP3 = LookupHTTP.INSTANCE;
                KSerializer serializer = ErrorBody.Companion.serializer();
                deezerLookup$fetch$1.L$0 = kSerializer;
                deezerLookup$fetch$1.L$1 = bArr2;
                deezerLookup$fetch$1.label = 2;
                obj = LookupHTTP.decodeOffMain(serializer, bArr2, deezerLookup$fetch$1);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
                kSerializer2 = kSerializer;
                bArr = bArr2;
                errorBody = (ErrorBody) obj;
                if (errorBody == null) {
                }
                LookupHTTP lookupHTTP22 = LookupHTTP.INSTANCE;
                deezerLookup$fetch$1.L$0 = null;
                deezerLookup$fetch$1.L$1 = null;
                deezerLookup$fetch$1.label = 3;
                obj = LookupHTTP.decodeOffMain(kSerializer2, bArr, deezerLookup$fetch$1);
                if (obj == coroutineSingletons) {
                }
                if (obj != null) {
                }
            }
        }
        deezerLookup$fetch$1 = new DeezerLookup$fetch$1(this, continuationImpl);
        Object obj2 = deezerLookup$fetch$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = deezerLookup$fetch$1.label;
        if (i != 0) {
        }
        pair = (Pair) obj2;
        byte[] bArr22 = (byte[]) pair.first;
        if (((Number) pair.second).intValue() == 200) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object quietly(Function1 function1, ContinuationImpl continuationImpl) {
        DeezerLookup$quietly$1 deezerLookup$quietly$1;
        int i;
        try {
            if (continuationImpl instanceof DeezerLookup$quietly$1) {
                deezerLookup$quietly$1 = (DeezerLookup$quietly$1) continuationImpl;
                int i2 = deezerLookup$quietly$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    deezerLookup$quietly$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = deezerLookup$quietly$1.result;
                    Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    i = deezerLookup$quietly$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        deezerLookup$quietly$1.label = 1;
                        obj = function1.invoke(deezerLookup$quietly$1);
                        if (obj == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return obj;
                }
            }
            if (i != 0) {
            }
            return obj;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return null;
        }
        deezerLookup$quietly$1 = new DeezerLookup$quietly$1(this, continuationImpl);
        Object obj3 = deezerLookup$quietly$1.result;
        Object obj22 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = deezerLookup$quietly$1.label;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object search(String str, String str2, int i, ContinuationImpl continuationImpl) {
        ITunesTagLookup$search$1 iTunesTagLookup$search$1;
        int i2;
        LookupResponse lookupResponse;
        ITunesTagLookup$Response iTunesTagLookup$Response;
        DeezerLookup deezerLookup = this;
        try {
            if (continuationImpl instanceof ITunesTagLookup$search$1) {
                iTunesTagLookup$search$1 = (ITunesTagLookup$search$1) continuationImpl;
                int i3 = iTunesTagLookup$search$1.label;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    iTunesTagLookup$search$1.label = i3 - Integer.MIN_VALUE;
                    Object obj = iTunesTagLookup$search$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    i2 = iTunesTagLookup$search$1.label;
                    if (i2 != 0) {
                        ResultKt.throwOnFailure(obj);
                        String obj2 = StringsKt.trim(str).toString();
                        if (obj2.length() == 0) {
                            int i4 = TagLookupError.$r8$clinit;
                            throw LookupImages.getEmptyQuery();
                        }
                        LookupHTTP lookupHTTP = LookupHTTP.INSTANCE;
                        String url = LookupHTTP.url("https://itunes.apple.com/search", CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{new Pair("term", obj2), new Pair("entity", str2), new Pair("limit", String.valueOf(Collections.coerceIn(i, 1, 50)))}));
                        if (url == null) {
                            int i5 = TagLookupError.$r8$clinit;
                            throw LookupImages.getBadResponse();
                        }
                        OkHttpLookupFetcher okHttpLookupFetcher = (OkHttpLookupFetcher) LookupHTTP.okHttp$delegate.getValue();
                        LookupRequest lookupRequest = new LookupRequest(url, 12.0d, null, true, 4);
                        iTunesTagLookup$search$1.L$0 = deezerLookup;
                        iTunesTagLookup$search$1.label = 1;
                        obj = okHttpLookupFetcher.fetch(lookupRequest, iTunesTagLookup$search$1);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            iTunesTagLookup$Response = (ITunesTagLookup$Response) obj;
                            if (iTunesTagLookup$Response == null) {
                                return iTunesTagLookup$Response.results;
                            }
                            int i6 = TagLookupError.$r8$clinit;
                            throw LookupImages.getBadResponse();
                        }
                        deezerLookup = iTunesTagLookup$search$1.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    lookupResponse = (LookupResponse) obj;
                    if (lookupResponse.status == 200) {
                        int i7 = TagLookupError.$r8$clinit;
                        throw LookupImages.getBadResponse();
                    }
                    LookupHTTP lookupHTTP2 = LookupHTTP.INSTANCE;
                    KSerializer serializer = ITunesTagLookup$Response.Companion.serializer();
                    iTunesTagLookup$search$1.L$0 = null;
                    iTunesTagLookup$search$1.label = 2;
                    obj = LookupHTTP.decodeOffMain(serializer, lookupResponse.body, iTunesTagLookup$search$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    iTunesTagLookup$Response = (ITunesTagLookup$Response) obj;
                    if (iTunesTagLookup$Response == null) {
                    }
                }
            }
            if (i2 != 0) {
            }
            lookupResponse = (LookupResponse) obj;
            if (lookupResponse.status == 200) {
            }
        } catch (Throwable th) {
            deezerLookup.getClass();
            throw mapped(th);
        }
        iTunesTagLookup$search$1 = new ITunesTagLookup$search$1(this, continuationImpl);
        Object obj3 = iTunesTagLookup$search$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i2 = iTunesTagLookup$search$1.label;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Serializable searchAlbums(String str, String str2, int i, ContinuationImpl continuationImpl) {
        DeezerLookup$searchAlbums$1 deezerLookup$searchAlbums$1;
        int i2;
        String clean;
        int i3;
        DeezerLookup deezerLookup;
        int i4;
        String str3;
        List<AlbumHit> list;
        AlbumMatch albumMatch;
        ?? r0;
        if (continuationImpl instanceof DeezerLookup$searchAlbums$1) {
            deezerLookup$searchAlbums$1 = (DeezerLookup$searchAlbums$1) continuationImpl;
            int i5 = deezerLookup$searchAlbums$1.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                deezerLookup$searchAlbums$1.label = i5 - Integer.MIN_VALUE;
                Object obj = deezerLookup$searchAlbums$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i2 = deezerLookup$searchAlbums$1.label;
                EmptyList emptyList = EmptyList.INSTANCE;
                if (i2 != 0) {
                    ResultKt.throwOnFailure(obj);
                    clean = LookupText.clean(str2);
                    if (LookupText.isPlaceholder(clean)) {
                        return emptyList;
                    }
                    boolean isPlaceholder = LookupText.isPlaceholder(str);
                    int i6 = !isPlaceholder ? 1 : 0;
                    ArrayList mutableListOf = CollectionsKt__CollectionsKt.mutableListOf(ErrorCode$EnumUnboxingLocalUtility.m("album:", LookupText.quoted(clean)));
                    if (!isPlaceholder) {
                        mutableListOf.add(0, "artist:" + LookupText.quoted(str));
                    }
                    KSerializer serializer = Page.Companion.serializer(AlbumHit.Companion.serializer());
                    List listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{new Pair("q", CollectionsKt.joinToString$default(mutableListOf, " ", null, null, null, 62)), new Pair("limit", String.valueOf(i))});
                    deezerLookup$searchAlbums$1.L$0 = this;
                    deezerLookup$searchAlbums$1.L$1 = str;
                    deezerLookup$searchAlbums$1.L$2 = clean;
                    i3 = i;
                    deezerLookup$searchAlbums$1.I$0 = i3;
                    deezerLookup$searchAlbums$1.I$1 = i6;
                    deezerLookup$searchAlbums$1.label = 1;
                    obj = fetch(serializer, "https://api.deezer.com/search/album", listOf, deezerLookup$searchAlbums$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    deezerLookup = this;
                    i4 = i6;
                    str3 = str;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        r0 = ((Page) obj).data;
                        if (r0 != 0) {
                            emptyList = r0;
                        }
                        list = emptyList;
                        ArrayList arrayList = new ArrayList();
                        for (AlbumHit albumHit : list) {
                            String url = url(albumHit.cover_xl);
                            if (url == null) {
                                albumMatch = null;
                            } else {
                                List list2 = LookupText.trailingBrackets;
                                String clean2 = LookupText.clean(albumHit.title);
                                ArtistRef artistRef = albumHit.artist;
                                albumMatch = new AlbumMatch(clean2, LookupText.clean(artistRef != null ? artistRef.name : null), LookupText.positive(albumHit.nb_tracks), url(albumHit.cover_medium), url);
                            }
                            if (albumMatch != null) {
                                arrayList.add(albumMatch);
                            }
                        }
                        return arrayList;
                    }
                    i4 = deezerLookup$searchAlbums$1.I$1;
                    int i7 = deezerLookup$searchAlbums$1.I$0;
                    clean = deezerLookup$searchAlbums$1.L$2;
                    str3 = deezerLookup$searchAlbums$1.L$1;
                    deezerLookup = deezerLookup$searchAlbums$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    i3 = i7;
                }
                list = ((Page) obj).data;
                if (list == null) {
                    list = emptyList;
                }
                if (list.isEmpty()) {
                    List listOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{i4 != 0 ? LookupText.clean(str3) : "", clean});
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : listOf2) {
                        if (((String) obj2).length() > 0) {
                            arrayList2.add(obj2);
                        }
                    }
                    String joinToString$default = CollectionsKt.joinToString$default(arrayList2, " ", null, null, null, 62);
                    KSerializer serializer2 = Page.Companion.serializer(AlbumHit.Companion.serializer());
                    List listOf3 = CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{new Pair("q", joinToString$default), new Pair("limit", String.valueOf(i3))});
                    deezerLookup$searchAlbums$1.L$0 = null;
                    deezerLookup$searchAlbums$1.L$1 = null;
                    deezerLookup$searchAlbums$1.L$2 = null;
                    deezerLookup$searchAlbums$1.label = 2;
                    obj = deezerLookup.fetch(serializer2, "https://api.deezer.com/search/album", listOf3, deezerLookup$searchAlbums$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    r0 = ((Page) obj).data;
                    if (r0 != 0) {
                    }
                    list = emptyList;
                }
                ArrayList arrayList3 = new ArrayList();
                while (r1.hasNext()) {
                }
                return arrayList3;
            }
        }
        deezerLookup$searchAlbums$1 = new DeezerLookup$searchAlbums$1(this, continuationImpl);
        Object obj3 = deezerLookup$searchAlbums$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i2 = deezerLookup$searchAlbums$1.label;
        EmptyList emptyList2 = EmptyList.INSTANCE;
        if (i2 != 0) {
        }
        list = ((Page) obj3).data;
        if (list == null) {
        }
        if (list.isEmpty()) {
        }
        ArrayList arrayList32 = new ArrayList();
        while (r1.hasNext()) {
        }
        return arrayList32;
    }

    /* JADX WARN: Code restructure failed: missing block: B:133:0x01c7, code lost:
    
        if (r2 != r8) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x01a7, code lost:
    
        if (r2 == r8) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00d9, code lost:
    
        if (r2 != r8) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00b2, code lost:
    
        if (r2 == r8) goto L74;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x017b  */
    /* JADX WARN: Type inference failed for: r8v0, types: [kotlin.coroutines.intrinsics.CoroutineSingletons] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Serializable searchCovers(String str, String str2, String str3, ContinuationImpl continuationImpl) {
        DeezerLookup$searchCovers$1 deezerLookup$searchCovers$1;
        Object obj;
        int i;
        List<AlbumMatch> list;
        CoverCandidate coverCandidate;
        ITunesTagLookup$searchCovers$1 iTunesTagLookup$searchCovers$1;
        int i2;
        List<ITunesTagLookup$Response.Item> list2;
        CoverCandidate coverCandidate2;
        DeezerLookup deezerLookup = this;
        String str4 = str3;
        ?? r8 = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (deezerLookup.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                if (continuationImpl instanceof DeezerLookup$searchCovers$1) {
                    deezerLookup$searchCovers$1 = (DeezerLookup$searchCovers$1) continuationImpl;
                    int i3 = deezerLookup$searchCovers$1.label;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        deezerLookup$searchCovers$1.label = i3 - Integer.MIN_VALUE;
                        obj = deezerLookup$searchCovers$1.result;
                        i = deezerLookup$searchCovers$1.label;
                        if (i != 0) {
                            ResultKt.throwOnFailure(obj);
                            deezerLookup$searchCovers$1.L$0 = deezerLookup;
                            deezerLookup$searchCovers$1.L$1 = str4;
                            deezerLookup$searchCovers$1.label = 1;
                            obj = deezerLookup.searchAlbums(str, str2, 10, deezerLookup$searchCovers$1);
                            break;
                        } else {
                            if (i != 1) {
                                if (i != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj);
                                ArrayList arrayList = new ArrayList();
                                for (TagLookupCandidate tagLookupCandidate : (List) obj) {
                                    String str5 = tagLookupCandidate.artworkURL600;
                                    AlbumMatch albumMatch = str5 == null ? null : new AlbumMatch(tagLookupCandidate.album, tagLookupCandidate.artist, null, tagLookupCandidate.artworkURL100, str5);
                                    if (albumMatch != null) {
                                        arrayList.add(albumMatch);
                                    }
                                }
                                list = arrayList;
                                HashSet hashSet = new HashSet();
                                r8 = new ArrayList();
                                for (AlbumMatch albumMatch2 : list) {
                                    if (hashSet.add(albumMatch2.coverURL)) {
                                        LookupSource lookupSource = LookupSource.deezer;
                                        String str6 = albumMatch2.thumbnailURL;
                                        if (str6 == null) {
                                            str6 = albumMatch2.coverURL;
                                        }
                                        coverCandidate = new CoverCandidate(lookupSource, albumMatch2.album, albumMatch2.artist, null, str6, albumMatch2.coverURL, null, "1000 px");
                                    } else {
                                        coverCandidate = null;
                                    }
                                    if (coverCandidate != null) {
                                        r8.add(coverCandidate);
                                    }
                                }
                                return r8;
                            }
                            String str7 = deezerLookup$searchCovers$1.L$1;
                            DeezerLookup deezerLookup2 = deezerLookup$searchCovers$1.L$0;
                            ResultKt.throwOnFailure(obj);
                            str4 = str7;
                            deezerLookup = deezerLookup2;
                        }
                        list = (List) obj;
                        if (list.isEmpty() && LookupText.clean(str4).length() > 0) {
                            deezerLookup$searchCovers$1.L$0 = null;
                            deezerLookup$searchCovers$1.L$1 = null;
                            deezerLookup$searchCovers$1.label = 2;
                            obj = deezerLookup.searchSongs(str4, null, 10, deezerLookup$searchCovers$1);
                            break;
                        }
                        HashSet hashSet2 = new HashSet();
                        r8 = new ArrayList();
                        while (r1.hasNext()) {
                        }
                        return r8;
                    }
                }
                deezerLookup$searchCovers$1 = new DeezerLookup$searchCovers$1(deezerLookup, continuationImpl);
                obj = deezerLookup$searchCovers$1.result;
                i = deezerLookup$searchCovers$1.label;
                if (i != 0) {
                }
                list = (List) obj;
                if (list.isEmpty()) {
                    deezerLookup$searchCovers$1.L$0 = null;
                    deezerLookup$searchCovers$1.L$1 = null;
                    deezerLookup$searchCovers$1.label = 2;
                    obj = deezerLookup.searchSongs(str4, null, 10, deezerLookup$searchCovers$1);
                }
                HashSet hashSet22 = new HashSet();
                r8 = new ArrayList();
                while (r1.hasNext()) {
                }
                return r8;
            default:
                if (continuationImpl instanceof ITunesTagLookup$searchCovers$1) {
                    iTunesTagLookup$searchCovers$1 = (ITunesTagLookup$searchCovers$1) continuationImpl;
                    int i4 = iTunesTagLookup$searchCovers$1.label;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        iTunesTagLookup$searchCovers$1.label = i4 - Integer.MIN_VALUE;
                        Object obj2 = iTunesTagLookup$searchCovers$1.result;
                        i2 = iTunesTagLookup$searchCovers$1.label;
                        if (i2 != 0) {
                            ResultKt.throwOnFailure(obj2);
                            String obj3 = StringsKt.trim(str2).toString();
                            String obj4 = StringsKt.trim(str).toString();
                            list2 = EmptyList.INSTANCE;
                            if (!LookupText.isPlaceholder(obj3)) {
                                if (LookupText.isPlaceholder(obj4)) {
                                    obj4 = "";
                                }
                                List listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{obj4, obj3});
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj5 : listOf) {
                                    if (((String) obj5).length() > 0) {
                                        arrayList2.add(obj5);
                                    }
                                }
                                String joinToString$default = CollectionsKt.joinToString$default(arrayList2, " ", null, null, null, 62);
                                iTunesTagLookup$searchCovers$1.L$0 = deezerLookup;
                                iTunesTagLookup$searchCovers$1.L$1 = str4;
                                iTunesTagLookup$searchCovers$1.label = 1;
                                obj2 = deezerLookup.search(joinToString$default, "album", 10, iTunesTagLookup$searchCovers$1);
                                break;
                            }
                            if (list2.isEmpty() && StringsKt.trim(str4).toString().length() > 0) {
                                iTunesTagLookup$searchCovers$1.L$0 = null;
                                iTunesTagLookup$searchCovers$1.L$1 = null;
                                iTunesTagLookup$searchCovers$1.label = 2;
                                obj2 = deezerLookup.search(str4, "song", 10, iTunesTagLookup$searchCovers$1);
                                break;
                            }
                            HashSet hashSet3 = new HashSet();
                            r8 = new ArrayList();
                            while (r1.hasNext()) {
                            }
                            return r8;
                        }
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj2);
                            list2 = (List) obj2;
                            HashSet hashSet32 = new HashSet();
                            r8 = new ArrayList();
                            for (ITunesTagLookup$Response.Item item : list2) {
                                String str8 = item.artworkUrl100;
                                String url$1 = url$1(str8);
                                if (str8 == null || url$1 == null || !hashSet32.add(str8)) {
                                    coverCandidate2 = null;
                                } else {
                                    String url$12 = !StringsKt.contains(str8, "100x100bb", false) ? null : url$1(StringsKt__StringsJVMKt.replace(str8, "100x100bb", "600x600bb", false));
                                    if (url$12 == null) {
                                        url$12 = url$1;
                                    }
                                    String str9 = item.collectionArtistName;
                                    String str10 = (str9 == null && (str9 = item.artistName) == null) ? "" : str9;
                                    LookupSource lookupSource2 = LookupSource.itunes;
                                    String str11 = item.collectionName;
                                    String str12 = str11 == null ? "" : str11;
                                    List list3 = LookupText.trailingBrackets;
                                    coverCandidate2 = new CoverCandidate(lookupSource2, str12, str10, LookupText.year(item.releaseDate), url$1, url$12, url$12.equals(url$1) ? null : url$1, "600 px");
                                }
                                if (coverCandidate2 != null) {
                                    r8.add(coverCandidate2);
                                }
                            }
                            return r8;
                        }
                        String str13 = iTunesTagLookup$searchCovers$1.L$1;
                        DeezerLookup deezerLookup3 = iTunesTagLookup$searchCovers$1.L$0;
                        ResultKt.throwOnFailure(obj2);
                        str4 = str13;
                        deezerLookup = deezerLookup3;
                        list2 = (List) obj2;
                        if (list2.isEmpty()) {
                            iTunesTagLookup$searchCovers$1.L$0 = null;
                            iTunesTagLookup$searchCovers$1.L$1 = null;
                            iTunesTagLookup$searchCovers$1.label = 2;
                            obj2 = deezerLookup.search(str4, "song", 10, iTunesTagLookup$searchCovers$1);
                        }
                        HashSet hashSet322 = new HashSet();
                        r8 = new ArrayList();
                        while (r1.hasNext()) {
                        }
                        return r8;
                    }
                }
                iTunesTagLookup$searchCovers$1 = new ITunesTagLookup$searchCovers$1(deezerLookup, continuationImpl);
                Object obj22 = iTunesTagLookup$searchCovers$1.result;
                i2 = iTunesTagLookup$searchCovers$1.label;
                if (i2 != 0) {
                }
                list2 = (List) obj22;
                if (list2.isEmpty()) {
                }
                HashSet hashSet3222 = new HashSet();
                r8 = new ArrayList();
                while (r1.hasNext()) {
                }
                return r8;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x00e0, code lost:
    
        if (r2 != null) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Serializable searchSongs(String str, LookupHint lookupHint, int i, ContinuationImpl continuationImpl) {
        DeezerLookup$searchSongs$1 deezerLookup$searchSongs$1;
        int i2;
        int i3;
        String str2;
        List<TrackHit> list;
        Double d;
        TagLookupCandidate tagLookupCandidate;
        ?? r0;
        DeezerLookup deezerLookup = this;
        if (continuationImpl instanceof DeezerLookup$searchSongs$1) {
            deezerLookup$searchSongs$1 = (DeezerLookup$searchSongs$1) continuationImpl;
            int i4 = deezerLookup$searchSongs$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                deezerLookup$searchSongs$1.label = i4 - Integer.MIN_VALUE;
                Object obj = deezerLookup$searchSongs$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i2 = deezerLookup$searchSongs$1.label;
                EmptyList emptyList = EmptyList.INSTANCE;
                if (i2 != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (lookupHint != null) {
                        List list2 = LookupText.trailingBrackets;
                        String str3 = lookupHint.title;
                        if (LookupText.clean(str3).length() > 0) {
                            ArrayList arrayList = new ArrayList();
                            String str4 = lookupHint.artist;
                            if (!LookupText.isPlaceholder(str4)) {
                                arrayList.add("artist:" + LookupText.quoted(str4));
                            }
                            arrayList.add("track:" + LookupText.quoted(str3));
                            KSerializer serializer = Page.Companion.serializer(TrackHit.Companion.serializer());
                            List listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{new Pair("q", CollectionsKt.joinToString$default(arrayList, " ", null, null, null, 62)), new Pair("limit", String.valueOf(i))});
                            deezerLookup$searchSongs$1.L$0 = deezerLookup;
                            deezerLookup$searchSongs$1.L$1 = str;
                            i3 = i;
                            deezerLookup$searchSongs$1.I$0 = i3;
                            deezerLookup$searchSongs$1.label = 1;
                            obj = deezerLookup.fetch(serializer, "https://api.deezer.com/search", listOf, deezerLookup$searchSongs$1);
                            if (obj == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            str2 = str;
                        }
                    }
                    i3 = i;
                    str2 = str;
                    list = emptyList;
                    String clean = LookupText.clean(str2);
                    if (list.isEmpty() && clean.length() > 0) {
                        KSerializer serializer2 = Page.Companion.serializer(TrackHit.Companion.serializer());
                        List listOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{new Pair("q", clean), new Pair("limit", String.valueOf(i3))});
                        deezerLookup$searchSongs$1.L$0 = null;
                        deezerLookup$searchSongs$1.L$1 = null;
                        deezerLookup$searchSongs$1.label = 2;
                        obj = deezerLookup.fetch(serializer2, "https://api.deezer.com/search", listOf2, deezerLookup$searchSongs$1);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        r0 = ((Page) obj).data;
                        if (r0 != 0) {
                        }
                        list = emptyList;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    while (r1.hasNext()) {
                    }
                    return arrayList2;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    r0 = ((Page) obj).data;
                    if (r0 != 0) {
                        emptyList = r0;
                    }
                    list = emptyList;
                    ArrayList arrayList22 = new ArrayList();
                    for (TrackHit trackHit : list) {
                        List list3 = LookupText.trailingBrackets;
                        String clean2 = LookupText.clean(trackHit.title);
                        if (clean2.length() == 0) {
                            tagLookupCandidate = null;
                        } else {
                            ArtistRef artistRef = trackHit.artist;
                            String clean3 = LookupText.clean(artistRef != null ? artistRef.name : null);
                            AlbumRef albumRef = trackHit.album;
                            String clean4 = LookupText.clean(albumRef != null ? albumRef.title : null);
                            Integer year = LookupText.year(albumRef != null ? albumRef.release_date : null);
                            String url = url(albumRef != null ? albumRef.cover_medium : null);
                            String url2 = url(albumRef != null ? albumRef.cover_xl : null);
                            if (url2 == null) {
                                url2 = url(albumRef != null ? albumRef.cover_big : null);
                            }
                            String str5 = url2;
                            LookupSource lookupSource = LookupSource.deezer;
                            Integer num = trackHit.duration;
                            if (num != null) {
                                if (num.intValue() <= 0) {
                                    num = null;
                                }
                                if (num != null) {
                                    d = new Double(num.intValue());
                                    tagLookupCandidate = new TagLookupCandidate(clean2, clean3, clean4, clean3, "", year, null, null, null, url, str5, lookupSource, d, null, trackHit.id, albumRef == null ? albumRef.id : null, null, 1986560);
                                }
                            }
                            d = null;
                            if (albumRef == null) {
                            }
                            tagLookupCandidate = new TagLookupCandidate(clean2, clean3, clean4, clean3, "", year, null, null, null, url, str5, lookupSource, d, null, trackHit.id, albumRef == null ? albumRef.id : null, null, 1986560);
                        }
                        if (tagLookupCandidate != null) {
                            arrayList22.add(tagLookupCandidate);
                        }
                    }
                    return arrayList22;
                }
                int i5 = deezerLookup$searchSongs$1.I$0;
                str2 = deezerLookup$searchSongs$1.L$1;
                DeezerLookup deezerLookup2 = deezerLookup$searchSongs$1.L$0;
                ResultKt.throwOnFailure(obj);
                i3 = i5;
                deezerLookup = deezerLookup2;
                list = ((Page) obj).data;
            }
        }
        deezerLookup$searchSongs$1 = new DeezerLookup$searchSongs$1(deezerLookup, continuationImpl);
        Object obj2 = deezerLookup$searchSongs$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i2 = deezerLookup$searchSongs$1.label;
        EmptyList emptyList2 = EmptyList.INSTANCE;
        if (i2 != 0) {
        }
        list = ((Page) obj2).data;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r14v8, types: [byte[], java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Serializable downloadArtwork(String str, ContinuationImpl continuationImpl) {
        ITunesTagLookup$downloadArtwork$2 iTunesTagLookup$downloadArtwork$2;
        int i;
        LookupResponse lookupResponse;
        ?? r14;
        try {
            if (continuationImpl instanceof ITunesTagLookup$downloadArtwork$2) {
                iTunesTagLookup$downloadArtwork$2 = (ITunesTagLookup$downloadArtwork$2) continuationImpl;
                int i2 = iTunesTagLookup$downloadArtwork$2.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    iTunesTagLookup$downloadArtwork$2.label = i2 - Integer.MIN_VALUE;
                    Object obj = iTunesTagLookup$downloadArtwork$2.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    i = iTunesTagLookup$downloadArtwork$2.label;
                    TagLookupError.Kind kind = TagLookupError.Kind.badImage;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        LookupHTTP lookupHTTP = LookupHTTP.INSTANCE;
                        LookupRequest lookupRequest = new LookupRequest(str, 15.0d, MapsKt__MapsKt.mapOf(new Pair("User-Agent", LookupHTTP.userAgent)), true);
                        OkHttpLookupFetcher okHttpLookupFetcher = (OkHttpLookupFetcher) LookupHTTP.okHttp$delegate.getValue();
                        iTunesTagLookup$downloadArtwork$2.L$0 = this;
                        iTunesTagLookup$downloadArtwork$2.label = 1;
                        obj = okHttpLookupFetcher.fetch(lookupRequest, iTunesTagLookup$downloadArtwork$2);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            r14 = (byte[]) obj;
                            if (r14 == 0) {
                                return r14;
                            }
                            throw new TagLookupError(kind);
                        }
                        this = iTunesTagLookup$downloadArtwork$2.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    lookupResponse = (LookupResponse) obj;
                    if (lookupResponse.status != 200) {
                        iTunesTagLookup$downloadArtwork$2.L$0 = null;
                        iTunesTagLookup$downloadArtwork$2.label = 2;
                        obj = normalizedJPEG$default(this, lookupResponse.body, iTunesTagLookup$downloadArtwork$2);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        r14 = (byte[]) obj;
                        if (r14 == 0) {
                        }
                    } else {
                        throw new TagLookupError(kind);
                    }
                }
            }
            if (i != 0) {
            }
            lookupResponse = (LookupResponse) obj;
            if (lookupResponse.status != 200) {
            }
        } catch (Throwable th) {
            this.getClass();
            throw mapped(th);
        }
        iTunesTagLookup$downloadArtwork$2 = new ITunesTagLookup$downloadArtwork$2(this, continuationImpl);
        Object obj2 = iTunesTagLookup$downloadArtwork$2.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = iTunesTagLookup$downloadArtwork$2.label;
        TagLookupError.Kind kind2 = TagLookupError.Kind.badImage;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Serializable searchSongs(String str, int i, ContinuationImpl continuationImpl) {
        ITunesTagLookup$searchSongs$1 iTunesTagLookup$searchSongs$1;
        int i2;
        if (continuationImpl instanceof ITunesTagLookup$searchSongs$1) {
            iTunesTagLookup$searchSongs$1 = (ITunesTagLookup$searchSongs$1) continuationImpl;
            int i3 = iTunesTagLookup$searchSongs$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                iTunesTagLookup$searchSongs$1.label = i3 - Integer.MIN_VALUE;
                Object obj = iTunesTagLookup$searchSongs$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i2 = iTunesTagLookup$searchSongs$1.label;
                if (i2 != 0) {
                    ResultKt.throwOnFailure(obj);
                    iTunesTagLookup$searchSongs$1.label = 1;
                    obj = search(str, "song", i, iTunesTagLookup$searchSongs$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                ArrayList arrayList = new ArrayList();
                for (ITunesTagLookup$Response.Item item : (List) obj) {
                    String str2 = item.trackName;
                    if (str2 == null) {
                        str2 = "";
                    }
                    String obj2 = StringsKt.trim(str2).toString();
                    TagLookupCandidate tagLookupCandidate = null;
                    r5 = null;
                    String str3 = null;
                    if (obj2.length() != 0) {
                        String str4 = item.artistName;
                        if (str4 == null) {
                            str4 = "";
                        }
                        String obj3 = StringsKt.trim(str4).toString();
                        String str5 = item.collectionArtistName;
                        if (str5 == null) {
                            str5 = "";
                        }
                        String obj4 = StringsKt.trim(str5).toString();
                        String str6 = item.collectionName;
                        if (str6 == null) {
                            str6 = "";
                        }
                        String str7 = obj4.length() == 0 ? obj3 : obj4;
                        String str8 = item.primaryGenreName;
                        String str9 = str8 == null ? "" : str8;
                        List list = LookupText.trailingBrackets;
                        Integer year = LookupText.year(item.releaseDate);
                        Integer positive = LookupText.positive(item.trackNumber);
                        Integer positive2 = LookupText.positive(item.trackCount);
                        Integer positive3 = LookupText.positive(item.discNumber);
                        String str10 = item.artworkUrl100;
                        String url$1 = url$1(str10);
                        if (str10 != null && StringsKt.contains(str10, "100x100bb", false)) {
                            str3 = url$1(StringsKt__StringsJVMKt.replace(str10, "100x100bb", "600x600bb", false));
                        }
                        tagLookupCandidate = new TagLookupCandidate(obj2, obj3, str6, str7, str9, year, positive, positive2, positive3, url$1, str3, null, null, null, null, null, null, 2095104);
                    }
                    if (tagLookupCandidate != null) {
                        arrayList.add(tagLookupCandidate);
                    }
                }
                return arrayList;
            }
        }
        iTunesTagLookup$searchSongs$1 = new ITunesTagLookup$searchSongs$1(this, continuationImpl);
        Object obj5 = iTunesTagLookup$searchSongs$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i2 = iTunesTagLookup$searchSongs$1.label;
        if (i2 != 0) {
        }
        ArrayList arrayList2 = new ArrayList();
        while (r1.hasNext()) {
        }
        return arrayList2;
    }
}
