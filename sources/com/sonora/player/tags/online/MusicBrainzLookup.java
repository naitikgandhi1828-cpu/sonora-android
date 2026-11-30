package com.sonora.player.tags.online;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import coil.util.Collections;
import com.sonora.player.tags.ID3TagWriter$$ExternalSyntheticLambda3;
import com.sonora.player.tags.TagParsingKt;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.StringSerializer;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import okio.Okio;

/* loaded from: classes.dex */
public final class MusicBrainzLookup {
    public static final MusicBrainzLookup INSTANCE = new MusicBrainzLookup();
    public static volatile MusicBrainzGate gate;

    public final class ArtistCredit {
        public static final Companion Companion = new Companion();
        public final String joinphrase;
        public final String name;

        public final class Companion {
            public final KSerializer serializer() {
                return MusicBrainzLookup$ArtistCredit$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ ArtistCredit(int i, String str, String str2) {
            if ((i & 1) == 0) {
                this.name = null;
            } else {
                this.name = str;
            }
            if ((i & 2) == 0) {
                this.joinphrase = null;
            } else {
                this.joinphrase = str2;
            }
        }
    }

    public final class CoverURLs {
        public final String fallback;
        public final String large;
        public final String thumbnail;

        public CoverURLs(String str, String large, String str2) {
            Intrinsics.checkNotNullParameter(large, "large");
            this.thumbnail = str;
            this.large = large;
            this.fallback = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CoverURLs)) {
                return false;
            }
            CoverURLs coverURLs = (CoverURLs) obj;
            return Intrinsics.areEqual(this.thumbnail, coverURLs.thumbnail) && Intrinsics.areEqual(this.large, coverURLs.large) && Intrinsics.areEqual(this.fallback, coverURLs.fallback);
        }

        public final int hashCode() {
            String str = this.thumbnail;
            int m = Scale$$ExternalSyntheticOutline0.m((str == null ? 0 : str.hashCode()) * 31, 31, this.large);
            String str2 = this.fallback;
            return m + (str2 != null ? str2.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("CoverURLs(thumbnail=");
            sb.append(this.thumbnail);
            sb.append(", large=");
            sb.append(this.large);
            sb.append(", fallback=");
            return Scale$$ExternalSyntheticOutline0.m(sb, this.fallback, ")");
        }
    }

    public final class Medium {
        public final String format;
        public final Integer position;
        public final List track;
        public final Integer trackCount;
        public final Integer trackOffset;
        public static final Companion Companion = new Companion();
        public static final KSerializer[] $childSerializers = {null, null, new ArrayListSerializer(MusicBrainzLookup$Medium$TrackRef$$serializer.INSTANCE), null, null};

        public final class Companion {
            public final KSerializer serializer() {
                return MusicBrainzLookup$Medium$$serializer.INSTANCE;
            }
        }

        public final class TrackRef {
            public static final Companion Companion = new Companion();
            public final String number;
            public final Integer position;

            public final class Companion {
                public final KSerializer serializer() {
                    return MusicBrainzLookup$Medium$TrackRef$$serializer.INSTANCE;
                }
            }

            public /* synthetic */ TrackRef(int i, String str, Integer num) {
                if ((i & 1) == 0) {
                    this.number = null;
                } else {
                    this.number = str;
                }
                if ((i & 2) == 0) {
                    this.position = null;
                } else {
                    this.position = num;
                }
            }
        }

        public /* synthetic */ Medium(int i, Integer num, String str, List list, Integer num2, Integer num3) {
            if ((i & 1) == 0) {
                this.position = null;
            } else {
                this.position = num;
            }
            if ((i & 2) == 0) {
                this.format = null;
            } else {
                this.format = str;
            }
            if ((i & 4) == 0) {
                this.track = null;
            } else {
                this.track = list;
            }
            if ((i & 8) == 0) {
                this.trackCount = null;
            } else {
                this.trackCount = num2;
            }
            if ((i & 16) == 0) {
                this.trackOffset = null;
            } else {
                this.trackOffset = num3;
            }
        }
    }

    public final class Recording {
        public final List artistCredit;
        public final String firstReleaseDate;
        public final String id;
        public final Integer length;
        public final List releases;
        public final Integer score;
        public final List tags;
        public final String title;
        public static final Companion Companion = new Companion();
        public static final KSerializer[] $childSerializers = {null, null, null, null, new ArrayListSerializer(MusicBrainzLookup$ArtistCredit$$serializer.INSTANCE), null, new ArrayListSerializer(MusicBrainzLookup$Release$$serializer.INSTANCE), new ArrayListSerializer(MusicBrainzLookup$Tag$$serializer.INSTANCE)};

        public final class Companion {
            public final KSerializer serializer() {
                return MusicBrainzLookup$Recording$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Recording(int i, String str, String str2, Integer num, Integer num2, List list, String str3, List list2, List list3) {
            if (1 != (i & 1)) {
                EnumsKt.throwMissingFieldException(i, 1, MusicBrainzLookup$Recording$$serializer.INSTANCE.getDescriptor());
                throw null;
            }
            this.id = str;
            if ((i & 2) == 0) {
                this.title = null;
            } else {
                this.title = str2;
            }
            if ((i & 4) == 0) {
                this.length = null;
            } else {
                this.length = num;
            }
            if ((i & 8) == 0) {
                this.score = null;
            } else {
                this.score = num2;
            }
            if ((i & 16) == 0) {
                this.artistCredit = null;
            } else {
                this.artistCredit = list;
            }
            if ((i & 32) == 0) {
                this.firstReleaseDate = null;
            } else {
                this.firstReleaseDate = str3;
            }
            if ((i & 64) == 0) {
                this.releases = null;
            } else {
                this.releases = list2;
            }
            if ((i & 128) == 0) {
                this.tags = null;
            } else {
                this.tags = list3;
            }
        }
    }

    public final class RecordingPage {
        public final List recordings;
        public static final Companion Companion = new Companion();
        public static final KSerializer[] $childSerializers = {new ArrayListSerializer(MusicBrainzLookup$Recording$$serializer.INSTANCE)};

        public final class Companion {
            public final KSerializer serializer() {
                return MusicBrainzLookup$RecordingPage$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ RecordingPage(int i, List list) {
            if ((i & 1) == 0) {
                this.recordings = null;
            } else {
                this.recordings = list;
            }
        }
    }

    public final class Release {
        public final List artistCredit;
        public final String country;
        public final String date;
        public final String id;
        public final List media;
        public final ReleaseGroup releaseGroup;
        public final Integer score;
        public final String status;
        public final String title;
        public final Integer trackCount;
        public static final Companion Companion = new Companion();
        public static final KSerializer[] $childSerializers = {null, null, null, null, null, new ArrayListSerializer(MusicBrainzLookup$ArtistCredit$$serializer.INSTANCE), null, null, new ArrayListSerializer(MusicBrainzLookup$Medium$$serializer.INSTANCE), null};

        public final class Companion {
            public final KSerializer serializer() {
                return MusicBrainzLookup$Release$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Release(int i, String str, String str2, String str3, String str4, String str5, List list, ReleaseGroup releaseGroup, Integer num, List list2, Integer num2) {
            if (1 != (i & 1)) {
                EnumsKt.throwMissingFieldException(i, 1, MusicBrainzLookup$Release$$serializer.INSTANCE.getDescriptor());
                throw null;
            }
            this.id = str;
            if ((i & 2) == 0) {
                this.title = null;
            } else {
                this.title = str2;
            }
            if ((i & 4) == 0) {
                this.status = null;
            } else {
                this.status = str3;
            }
            if ((i & 8) == 0) {
                this.date = null;
            } else {
                this.date = str4;
            }
            if ((i & 16) == 0) {
                this.country = null;
            } else {
                this.country = str5;
            }
            if ((i & 32) == 0) {
                this.artistCredit = null;
            } else {
                this.artistCredit = list;
            }
            if ((i & 64) == 0) {
                this.releaseGroup = null;
            } else {
                this.releaseGroup = releaseGroup;
            }
            if ((i & 128) == 0) {
                this.trackCount = null;
            } else {
                this.trackCount = num;
            }
            if ((i & 256) == 0) {
                this.media = null;
            } else {
                this.media = list2;
            }
            if ((i & 512) == 0) {
                this.score = null;
            } else {
                this.score = num2;
            }
        }
    }

    public final class ReleaseGroup {
        public final String id;
        public final String primaryType;
        public final List secondaryTypes;
        public static final Companion Companion = new Companion();
        public static final KSerializer[] $childSerializers = {null, null, new ArrayListSerializer(StringSerializer.INSTANCE)};

        public final class Companion {
            public final KSerializer serializer() {
                return MusicBrainzLookup$ReleaseGroup$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ ReleaseGroup(int i, String str, String str2, List list) {
            if ((i & 1) == 0) {
                this.id = null;
            } else {
                this.id = str;
            }
            if ((i & 2) == 0) {
                this.primaryType = null;
            } else {
                this.primaryType = str2;
            }
            if ((i & 4) == 0) {
                this.secondaryTypes = null;
            } else {
                this.secondaryTypes = list;
            }
        }
    }

    public final class ReleaseMatch {
        public final String album;
        public final String artist;
        public final int mbScore;
        public final String releaseGroupID;
        public final String releaseID;
        public final Integer trackCount;
        public final Integer year;

        public ReleaseMatch(String releaseID, String str, String album, String artist, Integer num, Integer num2, int i) {
            Intrinsics.checkNotNullParameter(releaseID, "releaseID");
            Intrinsics.checkNotNullParameter(album, "album");
            Intrinsics.checkNotNullParameter(artist, "artist");
            this.releaseID = releaseID;
            this.releaseGroupID = str;
            this.album = album;
            this.artist = artist;
            this.year = num;
            this.trackCount = num2;
            this.mbScore = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ReleaseMatch)) {
                return false;
            }
            ReleaseMatch releaseMatch = (ReleaseMatch) obj;
            return Intrinsics.areEqual(this.releaseID, releaseMatch.releaseID) && Intrinsics.areEqual(this.releaseGroupID, releaseMatch.releaseGroupID) && Intrinsics.areEqual(this.album, releaseMatch.album) && Intrinsics.areEqual(this.artist, releaseMatch.artist) && Intrinsics.areEqual(this.year, releaseMatch.year) && Intrinsics.areEqual(this.trackCount, releaseMatch.trackCount) && this.mbScore == releaseMatch.mbScore;
        }

        public final int hashCode() {
            int hashCode = this.releaseID.hashCode() * 31;
            String str = this.releaseGroupID;
            int m = Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m((hashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.album), 31, this.artist);
            Integer num = this.year;
            int hashCode2 = (m + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.trackCount;
            return Integer.hashCode(this.mbScore) + ((hashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31);
        }

        public final String toString() {
            return "ReleaseMatch(releaseID=" + this.releaseID + ", releaseGroupID=" + this.releaseGroupID + ", album=" + this.album + ", artist=" + this.artist + ", year=" + this.year + ", trackCount=" + this.trackCount + ", mbScore=" + this.mbScore + ")";
        }
    }

    public final class ReleasePage {
        public final List releases;
        public static final Companion Companion = new Companion();
        public static final KSerializer[] $childSerializers = {new ArrayListSerializer(MusicBrainzLookup$Release$$serializer.INSTANCE)};

        public final class Companion {
            public final KSerializer serializer() {
                return MusicBrainzLookup$ReleasePage$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ ReleasePage(int i, List list) {
            if ((i & 1) == 0) {
                this.releases = null;
            } else {
                this.releases = list;
            }
        }
    }

    public final class Tag {
        public static final Companion Companion = new Companion();
        public final Integer count;
        public final String name;

        public final class Companion {
            public final KSerializer serializer() {
                return MusicBrainzLookup$Tag$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Tag(int i, String str, Integer num) {
            if ((i & 1) == 0) {
                this.name = null;
            } else {
                this.name = str;
            }
            if ((i & 2) == 0) {
                this.count = null;
            } else {
                this.count = num;
            }
        }
    }

    static {
        MusicBrainzGate musicBrainzGate = MusicBrainzGate.shared;
        gate = MusicBrainzGate.shared;
    }

    public static final String access$bestRelease$date(Release release) {
        String str = release.date;
        if (str == null || str.length() == 0) {
            str = null;
        }
        return str == null ? "9999" : str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0058, code lost:
    
        if (r1.equals("ep") == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0064, code lost:
    
        r0 = r0 + 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0061, code lost:
    
        if (r1.equals("single") == false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int access$bestRelease$rank(Release release) {
        String str;
        String str2 = release.status;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = str2.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        int i = lowerCase.equals("official") ? 4 : 0;
        ReleaseGroup releaseGroup = release.releaseGroup;
        if (releaseGroup != null && (str = releaseGroup.primaryType) != null) {
            str3 = str;
        }
        String lowerCase2 = str3.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        int hashCode = lowerCase2.hashCode();
        if (hashCode != -902265784) {
            if (hashCode != 3243) {
                if (hashCode == 92896879 && lowerCase2.equals("album")) {
                    i += 3;
                }
            }
        }
        List list = releaseGroup != null ? releaseGroup.secondaryTypes : null;
        return (list == null || list.isEmpty()) ? i : i - 3;
    }

    public static CoverURLs coverURLs(String releaseID, String str) {
        String concat;
        Intrinsics.checkNotNullParameter(releaseID, "releaseID");
        if (str == null || (concat = "https://coverartarchive.org/release-group/".concat(str)) == null) {
            concat = "https://coverartarchive.org/release/".concat(releaseID);
        }
        return new CoverURLs(ErrorCode$EnumUnboxingLocalUtility.m$1(concat, "/front-250"), ErrorCode$EnumUnboxingLocalUtility.m$1(concat, "/front-1200"), ErrorCode$EnumUnboxingLocalUtility.m$1(concat, "/front-500"));
    }

    public static String credit(List list) {
        return (list == null || list.isEmpty()) ? "" : StringsKt.trim(CollectionsKt.joinToString$default(list, "", null, null, new ID3TagWriter$$ExternalSyntheticLambda3(10), 30)).toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* JADX WARN: Type inference failed for: r4v8, types: [byte[], java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable downloadCover(String str, String str2, ContinuationImpl continuationImpl) {
        MusicBrainzLookup$downloadCover$1 musicBrainzLookup$downloadCover$1;
        int i;
        try {
            if (continuationImpl instanceof MusicBrainzLookup$downloadCover$1) {
                musicBrainzLookup$downloadCover$1 = (MusicBrainzLookup$downloadCover$1) continuationImpl;
                int i2 = musicBrainzLookup$downloadCover$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    musicBrainzLookup$downloadCover$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = musicBrainzLookup$downloadCover$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    i = musicBrainzLookup$downloadCover$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        CoverURLs coverURLs = coverURLs(str, str2);
                        DeezerLookup deezerLookup = DeezerLookup.INSTANCE$1;
                        String str3 = coverURLs.large;
                        String str4 = coverURLs.fallback;
                        musicBrainzLookup$downloadCover$1.label = 1;
                        obj = deezerLookup.downloadArtwork(str3, str4, musicBrainzLookup$downloadCover$1);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return (byte[]) obj;
                }
            }
            if (i != 0) {
            }
            return (byte[]) obj;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return null;
        }
        musicBrainzLookup$downloadCover$1 = new MusicBrainzLookup$downloadCover$1(this, continuationImpl);
        Object obj2 = musicBrainzLookup$downloadCover$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = musicBrainzLookup$downloadCover$1.label;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0095 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0073 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(KSerializer kSerializer, String str, List list, ContinuationImpl continuationImpl) {
        MusicBrainzLookup$get$1 musicBrainzLookup$get$1;
        Object obj;
        CoroutineSingletons coroutineSingletons;
        int i;
        String url;
        Pair pair;
        if (continuationImpl instanceof MusicBrainzLookup$get$1) {
            musicBrainzLookup$get$1 = (MusicBrainzLookup$get$1) continuationImpl;
            int i2 = musicBrainzLookup$get$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                musicBrainzLookup$get$1.label = i2 - Integer.MIN_VALUE;
                obj = musicBrainzLookup$get$1.result;
                coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = musicBrainzLookup$get$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    LookupHTTP lookupHTTP = LookupHTTP.INSTANCE;
                    url = LookupHTTP.url(str, list);
                    if (url == null) {
                        int i3 = TagLookupError.$r8$clinit;
                        throw LookupImages.getBadResponse();
                    }
                    MusicBrainzGate musicBrainzGate = gate;
                    musicBrainzLookup$get$1.L$0 = kSerializer;
                    musicBrainzLookup$get$1.L$1 = url;
                    musicBrainzLookup$get$1.label = 1;
                    if (musicBrainzGate.waitTurn(musicBrainzLookup$get$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else if (i == 1) {
                    String str2 = musicBrainzLookup$get$1.L$1;
                    KSerializer kSerializer2 = musicBrainzLookup$get$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    url = str2;
                    kSerializer = kSerializer2;
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        if (obj == null) {
                            return obj;
                        }
                        int i4 = TagLookupError.$r8$clinit;
                        throw LookupImages.getBadResponse();
                    }
                    kSerializer = musicBrainzLookup$get$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    pair = (Pair) obj;
                    byte[] bArr = (byte[]) pair.first;
                    if (((Number) pair.second).intValue() != 200) {
                        int i5 = TagLookupError.$r8$clinit;
                        throw LookupImages.getBadResponse();
                    }
                    LookupHTTP lookupHTTP2 = LookupHTTP.INSTANCE;
                    musicBrainzLookup$get$1.L$0 = null;
                    musicBrainzLookup$get$1.label = 3;
                    obj = LookupHTTP.decodeOffMain(kSerializer, bArr, musicBrainzLookup$get$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    if (obj == null) {
                    }
                }
                LookupHTTP lookupHTTP3 = LookupHTTP.INSTANCE;
                musicBrainzLookup$get$1.L$0 = kSerializer;
                musicBrainzLookup$get$1.L$1 = null;
                musicBrainzLookup$get$1.label = 2;
                obj = LookupHTTP.get$default(lookupHTTP3, url, 10.0d, musicBrainzLookup$get$1, 4);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
                pair = (Pair) obj;
                byte[] bArr2 = (byte[]) pair.first;
                if (((Number) pair.second).intValue() != 200) {
                }
            }
        }
        musicBrainzLookup$get$1 = new MusicBrainzLookup$get$1(this, continuationImpl);
        obj = musicBrainzLookup$get$1.result;
        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = musicBrainzLookup$get$1.label;
        if (i != 0) {
        }
        LookupHTTP lookupHTTP32 = LookupHTTP.INSTANCE;
        musicBrainzLookup$get$1.L$0 = kSerializer;
        musicBrainzLookup$get$1.L$1 = null;
        musicBrainzLookup$get$1.label = 2;
        obj = LookupHTTP.get$default(lookupHTTP32, url, 10.0d, musicBrainzLookup$get$1, 4);
        if (obj == coroutineSingletons) {
        }
        pair = (Pair) obj;
        byte[] bArr22 = (byte[]) pair.first;
        if (((Number) pair.second).intValue() != 200) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable searchCovers(String str, String str2, ContinuationImpl continuationImpl) {
        MusicBrainzLookup$searchCovers$1 musicBrainzLookup$searchCovers$1;
        int i;
        CoverCandidate coverCandidate;
        if (continuationImpl instanceof MusicBrainzLookup$searchCovers$1) {
            musicBrainzLookup$searchCovers$1 = (MusicBrainzLookup$searchCovers$1) continuationImpl;
            int i2 = musicBrainzLookup$searchCovers$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                musicBrainzLookup$searchCovers$1.label = i2 - Integer.MIN_VALUE;
                Object obj = musicBrainzLookup$searchCovers$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = musicBrainzLookup$searchCovers$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    musicBrainzLookup$searchCovers$1.label = 1;
                    obj = searchReleases(str, str2, 10, musicBrainzLookup$searchCovers$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                for (ReleaseMatch releaseMatch : (List) obj) {
                    String str3 = releaseMatch.releaseGroupID;
                    String str4 = releaseMatch.releaseID;
                    if (str3 == null) {
                        str3 = str4;
                    }
                    if (hashSet.add(str3)) {
                        CoverURLs coverURLs = coverURLs(str4, releaseMatch.releaseGroupID);
                        coverCandidate = new CoverCandidate(LookupSource.musicbrainz, releaseMatch.album, releaseMatch.artist, releaseMatch.year, coverURLs.thumbnail, coverURLs.large, coverURLs.fallback, "up to 1200 px");
                    } else {
                        coverCandidate = null;
                    }
                    if (coverCandidate != null) {
                        arrayList.add(coverCandidate);
                    }
                }
                return arrayList;
            }
        }
        musicBrainzLookup$searchCovers$1 = new MusicBrainzLookup$searchCovers$1(this, continuationImpl);
        Object obj2 = musicBrainzLookup$searchCovers$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = musicBrainzLookup$searchCovers$1.label;
        if (i != 0) {
        }
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        while (r13.hasNext()) {
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.sonora.player.tags.online.MusicBrainzLookup] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable searchReleases(String str, String str2, int i, ContinuationImpl continuationImpl) {
        MusicBrainzLookup$searchReleases$1 musicBrainzLookup$searchReleases$1;
        int i2;
        ?? r8;
        if (continuationImpl instanceof MusicBrainzLookup$searchReleases$1) {
            musicBrainzLookup$searchReleases$1 = (MusicBrainzLookup$searchReleases$1) continuationImpl;
            int i3 = musicBrainzLookup$searchReleases$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                musicBrainzLookup$searchReleases$1.label = i3 - Integer.MIN_VALUE;
                Object obj = musicBrainzLookup$searchReleases$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i2 = musicBrainzLookup$searchReleases$1.label;
                EmptyList<Release> emptyList = EmptyList.INSTANCE;
                if (i2 != 0) {
                    ResultKt.throwOnFailure(obj);
                    String clean = LookupText.clean(str2);
                    if (LookupText.isPlaceholder(clean)) {
                        return emptyList;
                    }
                    String m = ErrorCode$EnumUnboxingLocalUtility.m("release:", LookupText.quoted(clean));
                    if (!LookupText.isPlaceholder(str)) {
                        m = ErrorCode$EnumUnboxingLocalUtility.m(m, " AND artist:", LookupText.quoted(str));
                    }
                    KSerializer serializer = ReleasePage.Companion.serializer();
                    List listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{new Pair("query", m), new Pair("fmt", "json"), new Pair("limit", String.valueOf(i))});
                    musicBrainzLookup$searchReleases$1.label = 1;
                    obj = get(serializer, "https://musicbrainz.org/ws/2/release", listOf, musicBrainzLookup$searchReleases$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                r8 = ((ReleasePage) obj).releases;
                if (r8 != 0) {
                    emptyList = r8;
                }
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(emptyList, 10));
                for (Release release : emptyList) {
                    String str3 = release.id;
                    ReleaseGroup releaseGroup = release.releaseGroup;
                    String str4 = releaseGroup != null ? releaseGroup.id : null;
                    List list = LookupText.trailingBrackets;
                    String clean2 = LookupText.clean(release.title);
                    String credit = credit(release.artistCredit);
                    Integer year = LookupText.year(release.date);
                    Integer positive = LookupText.positive(release.trackCount);
                    Integer num = release.score;
                    arrayList.add(new ReleaseMatch(str3, str4, clean2, credit, year, positive, num != null ? num.intValue() : 0));
                }
                return arrayList;
            }
        }
        musicBrainzLookup$searchReleases$1 = new MusicBrainzLookup$searchReleases$1(this, continuationImpl);
        Object obj2 = musicBrainzLookup$searchReleases$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i2 = musicBrainzLookup$searchReleases$1.label;
        EmptyList<Release> emptyList2 = EmptyList.INSTANCE;
        if (i2 != 0) {
        }
        r8 = ((ReleasePage) obj2).releases;
        if (r8 != 0) {
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(emptyList2, 10));
        while (r9.hasNext()) {
        }
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable searchSongs(String term, LookupHint lookupHint, int i, ContinuationImpl continuationImpl) {
        MusicBrainzLookup$searchSongs$1 musicBrainzLookup$searchSongs$1;
        int i2;
        String joinToString$default;
        List<Recording> list;
        Object next;
        Integer num;
        Integer num2;
        Integer num3;
        Object obj;
        String str;
        CoverURLs coverURLs;
        Double d;
        TagLookupCandidate tagLookupCandidate;
        List list2;
        Medium medium;
        Integer positive;
        Integer positive2;
        Medium.TrackRef trackRef;
        String str2;
        int i3 = 1;
        if (continuationImpl instanceof MusicBrainzLookup$searchSongs$1) {
            musicBrainzLookup$searchSongs$1 = (MusicBrainzLookup$searchSongs$1) continuationImpl;
            int i4 = musicBrainzLookup$searchSongs$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                musicBrainzLookup$searchSongs$1.label = i4 - Integer.MIN_VALUE;
                Object obj2 = musicBrainzLookup$searchSongs$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i2 = musicBrainzLookup$searchSongs$1.label;
                int i5 = 0;
                if (i2 != 0) {
                    ResultKt.throwOnFailure(obj2);
                    Intrinsics.checkNotNullParameter(term, "term");
                    if (lookupHint != null) {
                        List list3 = LookupText.trailingBrackets;
                        String str3 = lookupHint.title;
                        if (LookupText.clean(str3).length() > 0) {
                            ArrayList mutableListOf = CollectionsKt__CollectionsKt.mutableListOf(ErrorCode$EnumUnboxingLocalUtility.m("recording:", LookupText.quoted(str3)));
                            String str4 = lookupHint.artist;
                            if (!LookupText.isPlaceholder(str4)) {
                                mutableListOf.add("artist:" + LookupText.quoted(str4));
                            }
                            joinToString$default = CollectionsKt.joinToString$default(mutableListOf, " AND ", null, null, null, 62);
                            if (joinToString$default != null) {
                                int i6 = TagLookupError.$r8$clinit;
                                throw LookupImages.getEmptyQuery();
                            }
                            KSerializer serializer = RecordingPage.Companion.serializer();
                            List listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{new Pair("query", joinToString$default), new Pair("fmt", "json"), new Pair("limit", String.valueOf(Collections.coerceIn(i, 1, 25)))});
                            musicBrainzLookup$searchSongs$1.label = 1;
                            obj2 = get(serializer, "https://musicbrainz.org/ws/2/recording", listOf, musicBrainzLookup$searchSongs$1);
                            if (obj2 == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        }
                    }
                    String clean = LookupText.clean(term);
                    if (clean.length() == 0) {
                        joinToString$default = null;
                    } else {
                        int indexOf$default = StringsKt.indexOf$default((CharSequence) clean, " - ", 0, false, 6);
                        if (indexOf$default >= 0) {
                            String substring = clean.substring(0, indexOf$default);
                            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                            String substring2 = clean.substring(indexOf$default + 3);
                            Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                            if (LookupText.clean(substring).length() > 0 && LookupText.clean(substring2).length() > 0) {
                                joinToString$default = "recording:" + LookupText.quoted(substring2) + " AND artist:" + LookupText.quoted(substring);
                            }
                        }
                        ArrayList arrayList = new ArrayList(clean.length());
                        for (int i7 = 0; i7 < clean.length(); i7++) {
                            char charAt = clean.charAt(i7);
                            if (StringsKt.indexOf$default((CharSequence) "+-&|!(){}[]^\"~*?:\\/", charAt, 0, false, 6) >= 0) {
                                charAt = ' ';
                            }
                            arrayList.add(Character.valueOf(charAt));
                        }
                        joinToString$default = CollectionsKt.joinToString$default(arrayList, "", null, null, null, 62);
                    }
                    if (joinToString$default != null) {
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                list = ((RecordingPage) obj2).recordings;
                EmptyList emptyList = EmptyList.INSTANCE;
                if (list == null) {
                    list = emptyList;
                }
                ArrayList arrayList2 = new ArrayList();
                for (Recording recording : list) {
                    List list4 = LookupText.trailingBrackets;
                    String clean2 = LookupText.clean(recording.title);
                    if (clean2.length() == 0) {
                        tagLookupCandidate = null;
                    } else {
                        String credit = credit(recording.artistCredit);
                        List list5 = recording.releases;
                        if (list5 == null) {
                            list5 = emptyList;
                        }
                        Iterator it = list5.iterator();
                        if (it.hasNext()) {
                            next = it.next();
                            while (it.hasNext()) {
                                Object next2 = it.next();
                                Release release = (Release) next2;
                                Release release2 = (Release) next;
                                int compareValues = Okio.compareValues(Integer.valueOf(access$bestRelease$rank(release)), Integer.valueOf(access$bestRelease$rank(release2)));
                                if (compareValues == 0) {
                                    compareValues = Okio.compareValues(access$bestRelease$date(release2), access$bestRelease$date(release));
                                }
                                if (compareValues > 0) {
                                    next = next2;
                                }
                            }
                        } else {
                            next = null;
                        }
                        Release release3 = (Release) next;
                        List list6 = LookupText.trailingBrackets;
                        Integer positive3 = LookupText.positive(release3 != null ? release3.trackCount : null);
                        if (release3 == null || (list2 = release3.media) == null || (medium = (Medium) CollectionsKt.firstOrNull(list2)) == null) {
                            num = positive3;
                            num2 = null;
                            num3 = null;
                        } else {
                            List list7 = medium.track;
                            Integer swiftInt = (list7 == null || (trackRef = (Medium.TrackRef) CollectionsKt.firstOrNull(list7)) == null || (str2 = trackRef.number) == null) ? null : TagParsingKt.toSwiftInt(str2);
                            if (swiftInt != null) {
                                positive = LookupText.positive(swiftInt);
                            } else {
                                Integer num4 = medium.trackOffset;
                                positive = num4 != null ? LookupText.positive(Integer.valueOf(num4.intValue() + 1)) : null;
                            }
                            int size = list2.size();
                            Integer num5 = medium.position;
                            if (size <= 1) {
                                if ((num5 != null ? num5.intValue() : 1) <= 1) {
                                    positive2 = null;
                                    num = positive3;
                                    num3 = positive2;
                                    num2 = positive;
                                }
                            }
                            positive2 = LookupText.positive(num5);
                            Integer positive4 = LookupText.positive(medium.trackCount);
                            if (positive4 != null) {
                                positive3 = positive4;
                            }
                            num = positive3;
                            num3 = positive2;
                            num2 = positive;
                        }
                        String credit2 = credit(release3 != null ? release3.artistCredit : null);
                        List list8 = recording.tags;
                        if (list8 == null) {
                            list8 = emptyList;
                        }
                        List<Tag> sortedWith = CollectionsKt.sortedWith(list8, new OnlineTagLookup$searchSongs$$inlined$sortByDescending$1(i3));
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sortedWith, 10));
                        for (Tag tag : sortedWith) {
                            List list9 = LookupText.trailingBrackets;
                            arrayList3.add(LookupText.clean(tag.name));
                        }
                        Iterator it2 = arrayList3.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                obj = null;
                                break;
                            }
                            obj = it2.next();
                            if ((((String) obj).length() > 0 ? 1 : i5) != 0) {
                                break;
                            }
                        }
                        String str5 = (String) obj;
                        if (str5 != null) {
                            List list10 = LookupText.trailingBrackets;
                            StringBuilder sb = new StringBuilder(str5.length());
                            int length = str5.length();
                            int i8 = i5;
                            int i9 = i8;
                            while (i8 < length) {
                                char charAt2 = str5.charAt(i8);
                                if (Character.isLetter(charAt2)) {
                                    sb.append(i9 != 0 ? Character.toLowerCase(charAt2) : Character.toUpperCase(charAt2));
                                    i9 = 1;
                                } else {
                                    sb.append(charAt2);
                                    if (charAt2 != '\'' && charAt2 != 8217) {
                                        i9 = 0;
                                    }
                                }
                                i8++;
                            }
                            str = sb.toString();
                            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
                        } else {
                            str = "";
                        }
                        String str6 = str;
                        if (release3 != null) {
                            ReleaseGroup releaseGroup = release3.releaseGroup;
                            coverURLs = coverURLs(release3.id, releaseGroup != null ? releaseGroup.id : null);
                        } else {
                            coverURLs = null;
                        }
                        List list11 = LookupText.trailingBrackets;
                        String clean3 = LookupText.clean(release3 != null ? release3.title : null);
                        String str7 = credit2.length() == 0 ? credit : credit2;
                        Integer year = LookupText.year(release3 != null ? release3.date : null);
                        if (year == null) {
                            year = LookupText.year(recording.firstReleaseDate);
                        }
                        Integer num6 = year;
                        String str8 = coverURLs != null ? coverURLs.thumbnail : null;
                        String str9 = coverURLs != null ? coverURLs.large : null;
                        LookupSource lookupSource = LookupSource.musicbrainz;
                        Integer num7 = recording.length;
                        if (num7 != null) {
                            if (!(num7.intValue() > 0)) {
                                num7 = null;
                            }
                            if (num7 != null) {
                                d = Double.valueOf(num7.intValue() / 1000.0d);
                                tagLookupCandidate = new TagLookupCandidate(clean2, credit, clean3, str7, str6, num6, num2, num, num3, str8, str9, lookupSource, d, coverURLs == null ? coverURLs.fallback : null, null, null, release3 == null ? release3.id : null, 1937408);
                            }
                        }
                        d = null;
                        tagLookupCandidate = new TagLookupCandidate(clean2, credit, clean3, str7, str6, num6, num2, num, num3, str8, str9, lookupSource, d, coverURLs == null ? coverURLs.fallback : null, null, null, release3 == null ? release3.id : null, 1937408);
                    }
                    if (tagLookupCandidate != null) {
                        arrayList2.add(tagLookupCandidate);
                    }
                    i5 = 0;
                }
                return arrayList2;
            }
        }
        musicBrainzLookup$searchSongs$1 = new MusicBrainzLookup$searchSongs$1(this, continuationImpl);
        Object obj22 = musicBrainzLookup$searchSongs$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i2 = musicBrainzLookup$searchSongs$1.label;
        int i52 = 0;
        if (i2 != 0) {
        }
        list = ((RecordingPage) obj22).recordings;
        EmptyList emptyList2 = EmptyList.INSTANCE;
        if (list == null) {
        }
        ArrayList arrayList22 = new ArrayList();
        while (r0.hasNext()) {
        }
        return arrayList22;
    }
}
