package com.sonora.player.library;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.tags.FileTags;
import com.sonora.player.tags.TagFields;
import com.sonora.player.tags.TagReader;
import com.sonora.player.tags.TagSet;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes.dex */
public final class MetadataReader {
    public static final MetadataReader INSTANCE = new MetadataReader();
    public static final Set losslessMimes = SetsKt.setOf((Object[]) new String[]{"audio/flac", "audio/x-flac", "audio/raw", "audio/alac", "audio/x-wav", "audio/wav", "audio/x-aiff", "audio/aiff"});
    public static final Set losslessExtensions = SetsKt.setOf((Object[]) new String[]{"flac", "wav", "wave", "aif", "aiff", "aifc"});
    public static final Regex fourDigits = new Regex("\\d{4}");
    public static final Regex leadingTrackNumber = new Regex("^\\s*(\\d{1,3})\\s*[-.)]?\\s+");

    public final class FileInfo {
        public final byte[] artwork;
        public final Track track;

        public FileInfo(Track track, byte[] bArr) {
            this.track = track;
            this.artwork = bArr;
        }
    }

    public final class ParsedFilename {
        public final String artist;
        public final Integer number;
        public final String title;

        public ParsedFilename(Integer num, String str, String str2) {
            this.number = num;
            this.artist = str;
            this.title = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ParsedFilename)) {
                return false;
            }
            ParsedFilename parsedFilename = (ParsedFilename) obj;
            return Intrinsics.areEqual(this.number, parsedFilename.number) && Intrinsics.areEqual(this.artist, parsedFilename.artist) && Intrinsics.areEqual(this.title, parsedFilename.title);
        }

        public final int hashCode() {
            Integer num = this.number;
            int hashCode = (num == null ? 0 : num.hashCode()) * 31;
            String str = this.artist;
            return this.title.hashCode() + ((hashCode + (str != null ? str.hashCode() : 0)) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ParsedFilename(number=");
            sb.append(this.number);
            sb.append(", artist=");
            sb.append(this.artist);
            sb.append(", title=");
            return Scale$$ExternalSyntheticOutline0.m(sb, this.title, ")");
        }
    }

    public final class PlatformTags {
        public final String album;
        public final String albumArtist;
        public final String artist;
        public final String composer;
        public final String date;
        public final String discNumber;
        public final String genre;
        public final String title;
        public final String trackNumber;
        public final String year;

        public /* synthetic */ PlatformTags() {
            this(null, null, null, null, null, null, null, null, null, null);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PlatformTags)) {
                return false;
            }
            PlatformTags platformTags = (PlatformTags) obj;
            return Intrinsics.areEqual(this.title, platformTags.title) && Intrinsics.areEqual(this.artist, platformTags.artist) && Intrinsics.areEqual(this.album, platformTags.album) && Intrinsics.areEqual(this.albumArtist, platformTags.albumArtist) && Intrinsics.areEqual(this.genre, platformTags.genre) && Intrinsics.areEqual(this.composer, platformTags.composer) && Intrinsics.areEqual(this.year, platformTags.year) && Intrinsics.areEqual(this.date, platformTags.date) && Intrinsics.areEqual(this.trackNumber, platformTags.trackNumber) && Intrinsics.areEqual(this.discNumber, platformTags.discNumber);
        }

        public final int hashCode() {
            String str = this.title;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.artist;
            int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.album;
            int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.albumArtist;
            int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.genre;
            int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.composer;
            int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.year;
            int hashCode7 = (hashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.date;
            int hashCode8 = (hashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.trackNumber;
            int hashCode9 = (hashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.discNumber;
            return hashCode9 + (str10 != null ? str10.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("PlatformTags(title=");
            sb.append(this.title);
            sb.append(", artist=");
            sb.append(this.artist);
            sb.append(", album=");
            sb.append(this.album);
            sb.append(", albumArtist=");
            sb.append(this.albumArtist);
            sb.append(", genre=");
            sb.append(this.genre);
            sb.append(", composer=");
            sb.append(this.composer);
            sb.append(", year=");
            sb.append(this.year);
            sb.append(", date=");
            sb.append(this.date);
            sb.append(", trackNumber=");
            sb.append(this.trackNumber);
            sb.append(", discNumber=");
            return Scale$$ExternalSyntheticOutline0.m(sb, this.discNumber, ")");
        }

        public PlatformTags(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
            this.title = str;
            this.artist = str2;
            this.album = str3;
            this.albumArtist = str4;
            this.genre = str5;
            this.composer = str6;
            this.year = str7;
            this.date = str8;
            this.trackNumber = str9;
            this.discNumber = str10;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x008d, code lost:
    
        if (r1 == null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00fe, code lost:
    
        if (r5 == null) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x012d, code lost:
    
        if (r1 != null) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x014b, code lost:
    
        if (r1 != null) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0169, code lost:
    
        if (r1 != null) goto L134;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Track applyTags$app_release(Track track, PlatformTags platformTags, FileTags fileTags) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Integer parseYear$app_release;
        Integer parseYear$app_release2;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        FileTags fileTags2;
        Integer num5;
        Integer num6;
        Float f;
        Float f2;
        Float f3;
        Track copy$default;
        Track track2;
        String str9;
        Double d;
        double doubleValue;
        Double d2;
        double doubleValue2;
        Double d3;
        double doubleValue3;
        Double d4 = null;
        TagSet tagSet = fileTags != null ? fileTags.tags : null;
        if ((tagSet == null || (str = tagSet.title) == null) && (str = platformTags.title) == null) {
            str = track.title;
        }
        String str10 = str;
        if ((tagSet == null || (str2 = tagSet.artist) == null) && (str2 = platformTags.artist) == null) {
            str2 = track.artist;
        }
        String str11 = str2;
        if ((tagSet == null || (str3 = tagSet.album) == null) && (str3 = platformTags.album) == null) {
            str3 = track.album;
        }
        String str12 = str3;
        if ((tagSet == null || (str4 = tagSet.albumArtist) == null) && (str4 = platformTags.albumArtist) == null) {
            str4 = track.albumArtist;
        }
        String str13 = str4;
        if ((tagSet == null || (str5 = tagSet.genre) == null) && (str5 = platformTags.genre) == null) {
            str5 = track.genre;
        }
        String str14 = str5;
        if ((tagSet == null || (str6 = tagSet.composer) == null) && (str6 = platformTags.composer) == null) {
            str6 = track.composer;
        }
        String str15 = str6;
        if (tagSet == null || (str7 = tagSet.comment) == null) {
            str7 = track.comment;
        }
        String str16 = str7;
        if (tagSet != null && (str8 = tagSet.lyrics) != null) {
            if (StringsKt.isBlank(str8)) {
                str8 = null;
            }
        }
        str8 = track.lyrics;
        TagSet tagSet2 = tagSet;
        Track copy$default2 = Track.copy$default(track, null, null, null, str10, str11, str13, str12, str14, str15, null, null, null, null, str16, str8, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, 0, null, false, -50161, 15);
        String str17 = platformTags.trackNumber;
        Pair parsePair$app_release = str17 != null ? parsePair$app_release(str17) : null;
        String str18 = platformTags.discNumber;
        Pair parsePair$app_release2 = str18 != null ? parsePair$app_release(str18) : null;
        if (tagSet2 != null && (parseYear$app_release = tagSet2.year) != null) {
            if (parseYear$app_release.intValue() <= 0) {
                parseYear$app_release = null;
            }
        }
        String str19 = platformTags.year;
        parseYear$app_release = str19 != null ? parseYear$app_release(str19) : null;
        if (parseYear$app_release == null) {
            String str20 = platformTags.date;
            parseYear$app_release2 = str20 != null ? parseYear$app_release(str20) : null;
            if (tagSet2 != null && (num2 = tagSet2.trackNumber) != null) {
                if (num2.intValue() <= 0) {
                    num2 = null;
                }
            }
            if (parsePair$app_release == null) {
                num2 = (Integer) parsePair$app_release.first;
                num = num2;
                if (tagSet2 != null && (num4 = tagSet2.trackTotal) != null) {
                    if (num4.intValue() <= 0) {
                        num4 = null;
                    }
                }
                if (parsePair$app_release == null) {
                    num4 = (Integer) parsePair$app_release.second;
                    num3 = num4;
                    if (tagSet2 != null && (num6 = tagSet2.discNumber) != null) {
                        if (num6.intValue() <= 0) {
                            num6 = null;
                        }
                    }
                    if (parsePair$app_release2 == null) {
                        num6 = (Integer) parsePair$app_release2.first;
                        num5 = num6;
                        fileTags2 = fileTags;
                        if (fileTags2 != null && (d3 = fileTags2.replayGainTrack) != null) {
                            doubleValue3 = d3.doubleValue();
                            if (!Double.isInfinite(doubleValue3) || Double.isNaN(doubleValue3)) {
                                d3 = null;
                            }
                            if (d3 != null) {
                                f = Float.valueOf((float) d3.doubleValue());
                                Float f4 = f;
                                if (fileTags2 != null && (d2 = fileTags2.replayGainAlbum) != null) {
                                    doubleValue2 = d2.doubleValue();
                                    if (!Double.isInfinite(doubleValue2) || Double.isNaN(doubleValue2)) {
                                        d2 = null;
                                    }
                                    if (d2 != null) {
                                        f2 = Float.valueOf((float) d2.doubleValue());
                                        Float f5 = f2;
                                        if (fileTags2 != null && (d = fileTags2.peakTrack) != null) {
                                            doubleValue = d.doubleValue();
                                            if (!Double.isInfinite(doubleValue) && !Double.isNaN(doubleValue)) {
                                                d4 = d;
                                            }
                                            if (d4 != null) {
                                                f3 = Float.valueOf((float) d4.doubleValue());
                                                copy$default = Track.copy$default(copy$default2, null, null, null, null, null, null, null, null, null, parseYear$app_release2, num, num3, num5, null, null, 0.0d, 0.0d, 0, null, null, null, f4, f5, f3, null, null, 0L, 0L, 0, null, 0, null, false, -117455873, 15);
                                                if (copy$default.title.length() == 0) {
                                                    ParsedFilename parseFilename = parseFilename(PathTextKt.deletingPathExtension(PathTextKt.lastPathComponent(copy$default.relativePath)));
                                                    String str21 = copy$default.artist;
                                                    String str22 = (str21.length() != 0 || (str9 = parseFilename.artist) == null) ? str21 : str9;
                                                    Integer num7 = copy$default.trackNumber;
                                                    if (num7 == null) {
                                                        num7 = parseFilename.number;
                                                    }
                                                    copy$default = Track.copy$default(copy$default, null, null, null, parseFilename.title, str22, null, null, null, null, null, num7, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, 0, null, false, -2097, 15);
                                                }
                                                track2 = copy$default;
                                                if (track2.album.length() != 0) {
                                                    return track2;
                                                }
                                                String deletingLastPathComponent = PathTextKt.deletingLastPathComponent(track2.relativePath);
                                                return (deletingLastPathComponent.length() <= 0 || deletingLastPathComponent.equals("/")) ? track2 : Track.copy$default(track2, null, null, null, null, null, null, PathTextKt.lastPathComponent(deletingLastPathComponent), null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, 0, null, false, -129, 15);
                                            }
                                        }
                                        f3 = copy$default2.peakTrack;
                                        copy$default = Track.copy$default(copy$default2, null, null, null, null, null, null, null, null, null, parseYear$app_release2, num, num3, num5, null, null, 0.0d, 0.0d, 0, null, null, null, f4, f5, f3, null, null, 0L, 0L, 0, null, 0, null, false, -117455873, 15);
                                        if (copy$default.title.length() == 0) {
                                        }
                                        track2 = copy$default;
                                        if (track2.album.length() != 0) {
                                        }
                                    }
                                }
                                f2 = copy$default2.replayGainAlbum;
                                Float f52 = f2;
                                if (fileTags2 != null) {
                                    doubleValue = d.doubleValue();
                                    if (!Double.isInfinite(doubleValue)) {
                                        d4 = d;
                                    }
                                    if (d4 != null) {
                                    }
                                }
                                f3 = copy$default2.peakTrack;
                                copy$default = Track.copy$default(copy$default2, null, null, null, null, null, null, null, null, null, parseYear$app_release2, num, num3, num5, null, null, 0.0d, 0.0d, 0, null, null, null, f4, f52, f3, null, null, 0L, 0L, 0, null, 0, null, false, -117455873, 15);
                                if (copy$default.title.length() == 0) {
                                }
                                track2 = copy$default;
                                if (track2.album.length() != 0) {
                                }
                            }
                        }
                        f = copy$default2.replayGainTrack;
                        Float f42 = f;
                        if (fileTags2 != null) {
                            doubleValue2 = d2.doubleValue();
                            if (!Double.isInfinite(doubleValue2)) {
                            }
                            d2 = null;
                            if (d2 != null) {
                            }
                        }
                        f2 = copy$default2.replayGainAlbum;
                        Float f522 = f2;
                        if (fileTags2 != null) {
                        }
                        f3 = copy$default2.peakTrack;
                        copy$default = Track.copy$default(copy$default2, null, null, null, null, null, null, null, null, null, parseYear$app_release2, num, num3, num5, null, null, 0.0d, 0.0d, 0, null, null, null, f42, f522, f3, null, null, 0L, 0L, 0, null, 0, null, false, -117455873, 15);
                        if (copy$default.title.length() == 0) {
                        }
                        track2 = copy$default;
                        if (track2.album.length() != 0) {
                        }
                    } else {
                        fileTags2 = fileTags;
                        num5 = null;
                        if (fileTags2 != null) {
                            doubleValue3 = d3.doubleValue();
                            if (!Double.isInfinite(doubleValue3)) {
                            }
                            d3 = null;
                            if (d3 != null) {
                            }
                        }
                        f = copy$default2.replayGainTrack;
                        Float f422 = f;
                        if (fileTags2 != null) {
                        }
                        f2 = copy$default2.replayGainAlbum;
                        Float f5222 = f2;
                        if (fileTags2 != null) {
                        }
                        f3 = copy$default2.peakTrack;
                        copy$default = Track.copy$default(copy$default2, null, null, null, null, null, null, null, null, null, parseYear$app_release2, num, num3, num5, null, null, 0.0d, 0.0d, 0, null, null, null, f422, f5222, f3, null, null, 0L, 0L, 0, null, 0, null, false, -117455873, 15);
                        if (copy$default.title.length() == 0) {
                        }
                        track2 = copy$default;
                        if (track2.album.length() != 0) {
                        }
                    }
                } else {
                    num3 = null;
                    if (tagSet2 != null) {
                        if (num6.intValue() <= 0) {
                        }
                    }
                    if (parsePair$app_release2 == null) {
                    }
                }
            } else {
                num = null;
                if (tagSet2 != null) {
                    if (num4.intValue() <= 0) {
                    }
                }
                if (parsePair$app_release == null) {
                }
            }
        }
        parseYear$app_release2 = parseYear$app_release;
        if (tagSet2 != null) {
            if (num2.intValue() <= 0) {
            }
        }
        if (parsePair$app_release == null) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x01cc, code lost:
    
        if (r4.equals("audio/aac-adts") == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01d9, code lost:
    
        if (r4.equals("audio/x-wav") == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01ef, code lost:
    
        if (r4.equals("audio/x-flac") == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01fc, code lost:
    
        if (r4.equals("audio/x-aiff") == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0135, code lost:
    
        if (r4.equals("audio/mpeg") == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01c2, code lost:
    
        r1 = ".mp3";
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x013f, code lost:
    
        if (r4.equals("audio/flac") == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01f2, code lost:
    
        r1 = "flac";
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0163, code lost:
    
        if (r4.equals("audio/aiff") == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01ff, code lost:
    
        r1 = "lpcm";
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x017a, code lost:
    
        if (r4.equals("audio/wav") == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0184, code lost:
    
        if (r4.equals("audio/raw") == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x019b, code lost:
    
        if (r4.equals("audio/aac") == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01cf, code lost:
    
        r1 = "aac";
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01a3, code lost:
    
        if (r4.equals("") == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01ad, code lost:
    
        if (r4.equals("audio/mp4a-latm") == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01b6, code lost:
    
        if (r4.equals("audio/mpeg-l2") == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01bf, code lost:
    
        if (r4.equals("audio/mpeg-l1") == false) goto L158;
     */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Track applyTechnical$app_release(Track track, Technical tech) {
        double d;
        String str;
        String str2;
        Integer num;
        Integer num2;
        Double d2;
        Integer num3;
        Integer valueOf;
        Integer num4;
        int i;
        double doubleValue;
        Intrinsics.checkNotNullParameter(tech, "tech");
        Double d3 = tech.duration;
        double doubleValue2 = d3 != null ? d3.doubleValue() : 0.0d;
        double d4 = (Double.isInfinite(doubleValue2) || Double.isNaN(doubleValue2) || doubleValue2 < 0.0d) ? 0.0d : doubleValue2;
        String str3 = null;
        Double d5 = tech.sampleRate;
        if (d5 != null) {
            double doubleValue3 = d5.doubleValue();
            if (Double.isInfinite(doubleValue3) || Double.isNaN(doubleValue3) || doubleValue3 <= 0.0d) {
                d5 = null;
            }
            if (d5 != null) {
                d = d5.doubleValue();
                str = tech.mime;
                if (str == null) {
                    str2 = str.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(str2, "toLowerCase(...)");
                } else {
                    str2 = null;
                }
                boolean contains = str2 == null ? losslessMimes.contains(str2) : losslessExtensions.contains(track.fileExtension);
                num = tech.bitsPerSample;
                if (num != null) {
                    int intValue = num.intValue();
                    if (contains && intValue > 0 && intValue <= 64) {
                        num2 = num;
                        d2 = tech.bitrate;
                        if (d2 != null && d2.doubleValue() > 0.0d) {
                            doubleValue = d2.doubleValue();
                            if (!Double.isInfinite(doubleValue) && !Double.isNaN(doubleValue) && d2.doubleValue() < 1.0E9d) {
                                valueOf = Integer.valueOf((int) (d2.doubleValue() / 1000));
                                num3 = valueOf;
                                num4 = tech.channelCount;
                                if (num4 != null) {
                                    if (num4.intValue() <= 0) {
                                        num4 = null;
                                    }
                                    if (num4 != null) {
                                        i = num4.intValue();
                                        int i2 = i;
                                        if (str != null) {
                                            str3 = str.toLowerCase(Locale.ROOT);
                                            Intrinsics.checkNotNullExpressionValue(str3, "toLowerCase(...)");
                                        }
                                        String str4 = "";
                                        if (str3 != null) {
                                            switch (str3.hashCode()) {
                                                case -1606874997:
                                                    if (str3.equals("audio/amr-wb")) {
                                                        str4 = "sawb";
                                                        break;
                                                    }
                                                    str4 = StringsKt.substringAfter(str, '/', str);
                                                    break;
                                                case -1007959178:
                                                    break;
                                                case -1007807498:
                                                    break;
                                                case -1003765268:
                                                    if (str3.equals("audio/vorbis")) {
                                                        str4 = "vorbis";
                                                        break;
                                                    }
                                                    str4 = StringsKt.substringAfter(str, '/', str);
                                                    break;
                                                case -586683234:
                                                    break;
                                                case -508842171:
                                                    break;
                                                case -432836268:
                                                    break;
                                                case -432836267:
                                                    break;
                                                case -53558318:
                                                    break;
                                                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                    break;
                                                case 187078282:
                                                    break;
                                                case 187078296:
                                                    if (str3.equals("audio/ac3")) {
                                                        str4 = "ac-3";
                                                        break;
                                                    }
                                                    str4 = StringsKt.substringAfter(str, '/', str);
                                                    break;
                                                case 187094639:
                                                    break;
                                                case 187099443:
                                                    break;
                                                case 1503095341:
                                                    if (str3.equals("audio/3gpp")) {
                                                        str4 = "samr";
                                                        break;
                                                    }
                                                    str4 = StringsKt.substringAfter(str, '/', str);
                                                    break;
                                                case 1504467329:
                                                    break;
                                                case 1504470054:
                                                    if (str3.equals("audio/alac")) {
                                                        str4 = "alac";
                                                        break;
                                                    }
                                                    str4 = StringsKt.substringAfter(str, '/', str);
                                                    break;
                                                case 1504578661:
                                                    if (str3.equals("audio/eac3")) {
                                                        str4 = "ec-3";
                                                        break;
                                                    }
                                                    str4 = StringsKt.substringAfter(str, '/', str);
                                                    break;
                                                case 1504619009:
                                                    break;
                                                case 1504831518:
                                                    break;
                                                case 1504891608:
                                                    if (str3.equals("audio/opus")) {
                                                        str4 = "opus";
                                                        break;
                                                    }
                                                    str4 = StringsKt.substringAfter(str, '/', str);
                                                    break;
                                                default:
                                                    str4 = StringsKt.substringAfter(str, '/', str);
                                                    break;
                                            }
                                        }
                                        return Track.copy$default(track, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, d4, d, i2, num2, num3, str4, null, null, null, null, null, 0L, 0L, 0, null, 0, null, false, -10420225, 15);
                                    }
                                }
                                i = track.channelCount;
                                int i22 = i;
                                if (str != null) {
                                }
                                String str42 = "";
                                if (str3 != null) {
                                }
                                return Track.copy$default(track, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, d4, d, i22, num2, num3, str42, null, null, null, null, null, 0L, 0L, 0, null, 0, null, false, -10420225, 15);
                            }
                        }
                        if (d4 > 1.0d) {
                            long j = track.fileSize;
                            if (j > 0) {
                                double d6 = (j * 8.0d) / d4;
                                if (!Double.isInfinite(d6) && !Double.isNaN(d6) && d6 < 1.0E9d) {
                                    valueOf = Integer.valueOf((int) (d6 / 1000));
                                    num3 = valueOf;
                                    num4 = tech.channelCount;
                                    if (num4 != null) {
                                    }
                                    i = track.channelCount;
                                    int i222 = i;
                                    if (str != null) {
                                    }
                                    String str422 = "";
                                    if (str3 != null) {
                                    }
                                    return Track.copy$default(track, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, d4, d, i222, num2, num3, str422, null, null, null, null, null, 0L, 0L, 0, null, 0, null, false, -10420225, 15);
                                }
                            }
                        }
                        num3 = null;
                        num4 = tech.channelCount;
                        if (num4 != null) {
                        }
                        i = track.channelCount;
                        int i2222 = i;
                        if (str != null) {
                        }
                        String str4222 = "";
                        if (str3 != null) {
                        }
                        return Track.copy$default(track, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, d4, d, i2222, num2, num3, str4222, null, null, null, null, null, 0L, 0L, 0, null, 0, null, false, -10420225, 15);
                    }
                }
                num2 = null;
                d2 = tech.bitrate;
                if (d2 != null) {
                    doubleValue = d2.doubleValue();
                    if (!Double.isInfinite(doubleValue)) {
                        valueOf = Integer.valueOf((int) (d2.doubleValue() / 1000));
                        num3 = valueOf;
                        num4 = tech.channelCount;
                        if (num4 != null) {
                        }
                        i = track.channelCount;
                        int i22222 = i;
                        if (str != null) {
                        }
                        String str42222 = "";
                        if (str3 != null) {
                        }
                        return Track.copy$default(track, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, d4, d, i22222, num2, num3, str42222, null, null, null, null, null, 0L, 0L, 0, null, 0, null, false, -10420225, 15);
                    }
                }
                if (d4 > 1.0d) {
                }
                num3 = null;
                num4 = tech.channelCount;
                if (num4 != null) {
                }
                i = track.channelCount;
                int i222222 = i;
                if (str != null) {
                }
                String str422222 = "";
                if (str3 != null) {
                }
                return Track.copy$default(track, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, d4, d, i222222, num2, num3, str422222, null, null, null, null, null, 0L, 0L, 0, null, 0, null, false, -10420225, 15);
            }
        }
        d = 0.0d;
        str = tech.mime;
        if (str == null) {
        }
        if (str2 == null) {
        }
        num = tech.bitsPerSample;
        if (num != null) {
        }
        num2 = null;
        d2 = tech.bitrate;
        if (d2 != null) {
        }
        if (d4 > 1.0d) {
        }
        num3 = null;
        num4 = tech.channelCount;
        if (num4 != null) {
        }
        i = track.channelCount;
        int i2222222 = i;
        if (str != null) {
        }
        String str4222222 = "";
        if (str3 != null) {
        }
        return Track.copy$default(track, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, d4, d, i2222222, num2, num3, str4222222, null, null, null, null, null, 0L, 0L, 0, null, 0, null, false, -10420225, 15);
    }

    public static Track basicTrack(File file, String str, String relativePath) {
        Object createFailure;
        Object createFailure2;
        Object createFailure3;
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        try {
            createFailure = Long.valueOf(file.length());
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        if (createFailure instanceof Result.Failure) {
            createFailure = 0L;
        }
        long longValue = ((Number) createFailure).longValue();
        try {
            createFailure2 = Long.valueOf(file.lastModified());
        } catch (Throwable th2) {
            createFailure2 = ResultKt.createFailure(th2);
        }
        if (createFailure2 instanceof Result.Failure) {
            createFailure2 = 0L;
        }
        long longValue2 = ((Number) createFailure2).longValue();
        long currentTimeMillis = System.currentTimeMillis();
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        Set set = AudioFormats.supported;
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String extensionOf = AudioFormats.extensionOf(name);
        long j = longValue2 > 0 ? longValue2 : currentTimeMillis;
        try {
            createFailure3 = CloseableKt.added(file, currentTimeMillis);
        } catch (Throwable th3) {
            createFailure3 = ResultKt.createFailure(th3);
        }
        if (createFailure3 instanceof Result.Failure) {
            createFailure3 = null;
        }
        Long l = (Long) createFailure3;
        return applyTags$app_release(new Track(str, relativePath, absolutePath, longValue, extensionOf, l != null ? l.longValue() : currentTimeMillis, j, -1616904207), new PlatformTags(), null);
    }

    public static Integer intOrNull(MediaFormat mediaFormat, String str) {
        Object createFailure;
        try {
            createFailure = mediaFormat.containsKey(str) ? Integer.valueOf(mediaFormat.getInteger(str)) : null;
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        return (Integer) (createFailure instanceof Result.Failure ? null : createFailure);
    }

    public static ParsedFilename parseFilename(String str) {
        Integer num;
        String replace = StringsKt__StringsJVMKt.replace(str, "_", " ", false);
        MatcherMatchResult find$default = Regex.find$default(leadingTrackNumber, replace);
        if (find$default != null) {
            String group = ((Matcher) find$default.matcher).group();
            Intrinsics.checkNotNullExpressionValue(group, "group(...)");
            num = StringsKt__StringsJVMKt.toIntOrNull(StringsKt.trim(group, ' ', '-', '.', ')'));
            replace = StringsKt.removeRange(replace, find$default.getRange()).toString();
        } else {
            num = null;
        }
        for (String str2 : CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{" - ", " – ", " — "})) {
            int indexOf$default = StringsKt.indexOf$default((CharSequence) replace, str2, 0, false, 6);
            if (indexOf$default >= 0) {
                String substring = replace.substring(0, indexOf$default);
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                String trimSpaces = PathTextKt.trimSpaces(substring);
                String substring2 = replace.substring(str2.length() + indexOf$default);
                Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                String trimSpaces2 = PathTextKt.trimSpaces(substring2);
                if (trimSpaces.length() > 0 && trimSpaces2.length() > 0) {
                    return new ParsedFilename(num, trimSpaces, trimSpaces2);
                }
            }
        }
        return new ParsedFilename(num, null, PathTextKt.trimSpaces(replace));
    }

    public static Pair parsePair$app_release(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        List split$default = StringsKt.split$default(s, new char[]{'/'});
        ArrayList arrayList = new ArrayList();
        for (Object obj : split$default) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        String str = (String) CollectionsKt.firstOrNull(arrayList);
        return new Pair(str != null ? PathTextKt.swiftInt(PathTextKt.trimSpaces(str)) : null, arrayList.size() > 1 ? PathTextKt.swiftInt(PathTextKt.trimSpaces((String) arrayList.get(1))) : null);
    }

    public static Integer parseYear$app_release(String s) {
        String str;
        Intrinsics.checkNotNullParameter(s, "s");
        int length = s.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                str = s;
                break;
            }
            if (!Character.isDigit(s.charAt(i))) {
                str = s.substring(0, i);
                Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
                break;
            }
            i++;
        }
        if (str.length() >= 4) {
            return StringsKt__StringsJVMKt.toIntOrNull(StringsKt.take(str, 4));
        }
        MatcherMatchResult find$default = Regex.find$default(fourDigits, s);
        if (find$default == null) {
            return null;
        }
        String group = ((Matcher) find$default.matcher).group();
        Intrinsics.checkNotNullExpressionValue(group, "group(...)");
        return StringsKt__StringsJVMKt.toIntOrNull(group);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00cd A[Catch: all -> 0x010b, TryCatch #6 {all -> 0x010b, blocks: (B:16:0x00c7, B:18:0x00cd, B:19:0x010f, B:58:0x013b, B:61:0x0140, B:63:0x0144, B:69:0x0157, B:72:0x015c, B:74:0x0160, B:80:0x0153, B:41:0x0178, B:44:0x017d, B:46:0x0181, B:53:0x0174, B:86:0x0137, B:89:0x00c3, B:68:0x014c, B:40:0x016d, B:15:0x00b8, B:55:0x0129, B:57:0x0131), top: B:14:0x00b8, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0192 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0129 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v37, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Double, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r54v0, types: [kotlin.jvm.functions.Function1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static FileInfo readNow(File file, String str, String str2, Function1 function1) {
        Object obj;
        Object obj2;
        boolean z;
        Track applyTags$app_release;
        Result.Failure failure;
        byte[] bArr;
        Object obj3;
        Object obj4;
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        Set set = AudioFormats.supported;
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        Track track = new Track(str, str2, absolutePath, file.length(), AudioFormats.extensionOf(name), 0L, 0L, -6291471);
        long lastModified = file.lastModified();
        long currentTimeMillis = System.currentTimeMillis();
        long j = lastModified > 0 ? lastModified : currentTimeMillis;
        Long added = CloseableKt.added(file, currentTimeMillis);
        Track copy$default = Track.copy$default(track, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, added != null ? added.longValue() : currentTimeMillis, j, 0, null, 0, null, false, -1610612737, 15);
        try {
            obj = TagReader.read(file);
        } catch (Throwable th) {
        }
        boolean z2 = obj instanceof Result.Failure;
        ?? r4 = 0;
        r4 = null;
        r4 = null;
        r4 = null;
        byte[] bArr2 = null;
        Object obj5 = obj;
        if (z2) {
            obj5 = null;
        }
        FileTags fileTags = (FileTags) obj5;
        PlatformTags platformTags = new PlatformTags();
        Technical technical = new Technical(r4, r4, r4, 63);
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(file.getPath());
                obj2 = Unit.INSTANCE;
            } finally {
                obj2 = ResultKt.createFailure(th);
                z = obj2 instanceof Result.Failure;
                if (!z) {
                }
                applyTags$app_release = applyTags$app_release(applyTechnical$app_release(copy$default, withExtractor(file, technical)), platformTags, fileTags);
                if (((Boolean) function1.invoke(applyTags$app_release)).booleanValue()) {
                }
            }
            z = obj2 instanceof Result.Failure;
            if (!z) {
                platformTags = new PlatformTags(text(mediaMetadataRetriever, 7), text(mediaMetadataRetriever, 2), text(mediaMetadataRetriever, 1), text(mediaMetadataRetriever, 13), text(mediaMetadataRetriever, 6), text(mediaMetadataRetriever, 4), text(mediaMetadataRetriever, 8), text(mediaMetadataRetriever, 5), text(mediaMetadataRetriever, 0), text(mediaMetadataRetriever, 14));
                technical = technical(mediaMetadataRetriever);
            }
            applyTags$app_release = applyTags$app_release(applyTechnical$app_release(copy$default, withExtractor(file, technical)), platformTags, fileTags);
            if (((Boolean) function1.invoke(applyTags$app_release)).booleanValue()) {
                if (fileTags == null && !z) {
                    try {
                        obj4 = mediaMetadataRetriever.getEmbeddedPicture();
                    } catch (Throwable th2) {
                        obj4 = ResultKt.createFailure(th2);
                    }
                    boolean z3 = obj4 instanceof Result.Failure;
                    Object obj6 = obj4;
                    if (z3) {
                        obj6 = null;
                    }
                    byte[] bArr3 = (byte[]) obj6;
                    if (bArr3 == null || bArr3.length == 0) {
                        bArr3 = null;
                    }
                    bArr = null;
                    r4 = bArr3;
                    mediaMetadataRetriever.release();
                    return new FileInfo(Track.copy$default(applyTags$app_release, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, 0, null, bArr == null || r4 != 0 || (fileTags != null && fileTags.hasArtwork), -1, 7), bArr);
                }
                bArr = bArr2;
                r4 = bArr2;
                mediaMetadataRetriever.release();
                return new FileInfo(Track.copy$default(applyTags$app_release, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, 0, null, bArr == null || r4 != 0 || (fileTags != null && fileTags.hasArtwork), -1, 7), bArr);
            }
            try {
                Set set2 = TagReader.mp4FirstAtoms;
                TagFields parse = TagReader.parse(file, true);
                failure = parse != null ? parse.artwork : null;
            } catch (Throwable th3) {
                failure = ResultKt.createFailure(th3);
            }
            boolean z4 = failure instanceof Result.Failure;
            Object obj7 = failure;
            if (z4) {
                obj7 = null;
            }
            byte[] bArr4 = (byte[]) obj7;
            if (bArr4 == null || bArr4.length == 0) {
                bArr4 = null;
            }
            if (bArr4 != null || z) {
                bArr = bArr4;
                try {
                    mediaMetadataRetriever.release();
                } catch (Throwable th4) {
                }
                return new FileInfo(Track.copy$default(applyTags$app_release, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, 0, null, bArr == null || r4 != 0 || (fileTags != null && fileTags.hasArtwork), -1, 7), bArr);
            }
            try {
                obj3 = mediaMetadataRetriever.getEmbeddedPicture();
            } catch (Throwable th5) {
                obj3 = ResultKt.createFailure(th5);
            }
            boolean z5 = obj3 instanceof Result.Failure;
            Object obj8 = obj3;
            if (z5) {
                obj8 = null;
            }
            byte[] bArr5 = (byte[]) obj8;
            if (bArr5 != null && bArr5.length != 0) {
                bArr2 = bArr5;
            }
            bArr = bArr2;
            r4 = bArr2;
            mediaMetadataRetriever.release();
            return new FileInfo(Track.copy$default(applyTags$app_release, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, 0, null, bArr == null || r4 != 0 || (fileTags != null && fileTags.hasArtwork), -1, 7), bArr);
        } catch (Throwable th6) {
            try {
                mediaMetadataRetriever.release();
                throw th6;
            } catch (Throwable th7) {
                ResultKt.createFailure(th7);
            }
        }
    }

    public static Technical technical(MediaMetadataRetriever mediaMetadataRetriever) {
        Double doubleOrNull;
        String text = text(mediaMetadataRetriever, 9);
        Double valueOf = (text == null || (doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(text)) == null) ? null : Double.valueOf(doubleOrNull.doubleValue() / 1000.0d);
        String text2 = text(mediaMetadataRetriever, 20);
        Technical technical = new Technical(valueOf, text2 != null ? StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(text2) : null, text(mediaMetadataRetriever, 12), 14);
        if (Build.VERSION.SDK_INT < 31) {
            return technical;
        }
        String text3 = text(mediaMetadataRetriever, 38);
        Double doubleOrNull2 = text3 != null ? StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(text3) : null;
        String text4 = text(mediaMetadataRetriever, 39);
        return new Technical(technical.duration, doubleOrNull2, null, text4 != null ? StringsKt__StringsJVMKt.toIntOrNull(text4) : null, technical.bitrate, technical.mime);
    }

    public static String text(MediaMetadataRetriever mediaMetadataRetriever, int i) {
        Object createFailure;
        String trimEnd;
        try {
            createFailure = mediaMetadataRetriever.extractMetadata(i);
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        if (createFailure instanceof Result.Failure) {
            createFailure = null;
        }
        String str = (String) createFailure;
        if (str == null || (trimEnd = StringsKt.trimEnd(str, 0)) == null || trimEnd.length() <= 0) {
            return null;
        }
        return trimEnd;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:18|19|(6:21|(1:47)|42|(1:44)|(1:41)|37)|48|(3:49|50|(1:52)(1:94))|53|(1:55)|56|(3:58|(1:60)(1:91)|(15:62|63|64|(1:66)(1:90)|67|68|(1:70)|71|(1:73)|74|(3:76|(1:78)|79)(1:89)|80|81|82|83))|92|63|64|(0)(0)|67|68|(0)|71|(0)|74|(0)(0)|80|81|82|83) */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008b, code lost:
    
        if (r14 != null) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0096, code lost:
    
        r14 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0093, code lost:
    
        if (r14.intValue() != 4) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0098, code lost:
    
        r14 = 32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0089, code lost:
    
        if (r14.intValue() != 22) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x012a, code lost:
    
        r15 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x012b, code lost:
    
        kotlin.ResultKt.createFailure(r15);
     */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ea A[Catch: all -> 0x013c, TryCatch #3 {all -> 0x013c, blocks: (B:3:0x0005, B:5:0x0014, B:8:0x0029, B:11:0x002f, B:16:0x0036, B:19:0x003e, B:21:0x0046, B:33:0x008e, B:36:0x0098, B:37:0x0083, B:39:0x0071, B:41:0x0079, B:42:0x0060, B:44:0x0067, B:45:0x004f, B:47:0x0056, B:53:0x00b7, B:56:0x00bc, B:58:0x00c0, B:62:0x00ce, B:64:0x00e2, B:66:0x00ea, B:68:0x00f8, B:70:0x0100, B:73:0x0105, B:74:0x0107, B:76:0x010c, B:78:0x0114, B:80:0x0120, B:90:0x00f5, B:92:0x00df, B:96:0x00b3, B:100:0x0025, B:7:0x001d, B:50:0x00a0, B:52:0x00a6), top: B:2:0x0005, outer: #1, inners: #0, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0100 A[Catch: all -> 0x013c, TryCatch #3 {all -> 0x013c, blocks: (B:3:0x0005, B:5:0x0014, B:8:0x0029, B:11:0x002f, B:16:0x0036, B:19:0x003e, B:21:0x0046, B:33:0x008e, B:36:0x0098, B:37:0x0083, B:39:0x0071, B:41:0x0079, B:42:0x0060, B:44:0x0067, B:45:0x004f, B:47:0x0056, B:53:0x00b7, B:56:0x00bc, B:58:0x00c0, B:62:0x00ce, B:64:0x00e2, B:66:0x00ea, B:68:0x00f8, B:70:0x0100, B:73:0x0105, B:74:0x0107, B:76:0x010c, B:78:0x0114, B:80:0x0120, B:90:0x00f5, B:92:0x00df, B:96:0x00b3, B:100:0x0025, B:7:0x001d, B:50:0x00a0, B:52:0x00a6), top: B:2:0x0005, outer: #1, inners: #0, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0105 A[Catch: all -> 0x013c, TryCatch #3 {all -> 0x013c, blocks: (B:3:0x0005, B:5:0x0014, B:8:0x0029, B:11:0x002f, B:16:0x0036, B:19:0x003e, B:21:0x0046, B:33:0x008e, B:36:0x0098, B:37:0x0083, B:39:0x0071, B:41:0x0079, B:42:0x0060, B:44:0x0067, B:45:0x004f, B:47:0x0056, B:53:0x00b7, B:56:0x00bc, B:58:0x00c0, B:62:0x00ce, B:64:0x00e2, B:66:0x00ea, B:68:0x00f8, B:70:0x0100, B:73:0x0105, B:74:0x0107, B:76:0x010c, B:78:0x0114, B:80:0x0120, B:90:0x00f5, B:92:0x00df, B:96:0x00b3, B:100:0x0025, B:7:0x001d, B:50:0x00a0, B:52:0x00a6), top: B:2:0x0005, outer: #1, inners: #0, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x010c A[Catch: all -> 0x013c, TryCatch #3 {all -> 0x013c, blocks: (B:3:0x0005, B:5:0x0014, B:8:0x0029, B:11:0x002f, B:16:0x0036, B:19:0x003e, B:21:0x0046, B:33:0x008e, B:36:0x0098, B:37:0x0083, B:39:0x0071, B:41:0x0079, B:42:0x0060, B:44:0x0067, B:45:0x004f, B:47:0x0056, B:53:0x00b7, B:56:0x00bc, B:58:0x00c0, B:62:0x00ce, B:64:0x00e2, B:66:0x00ea, B:68:0x00f8, B:70:0x0100, B:73:0x0105, B:74:0x0107, B:76:0x010c, B:78:0x0114, B:80:0x0120, B:90:0x00f5, B:92:0x00df, B:96:0x00b3, B:100:0x0025, B:7:0x001d, B:50:0x00a0, B:52:0x00a6), top: B:2:0x0005, outer: #1, inners: #0, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f5 A[Catch: all -> 0x013c, TryCatch #3 {all -> 0x013c, blocks: (B:3:0x0005, B:5:0x0014, B:8:0x0029, B:11:0x002f, B:16:0x0036, B:19:0x003e, B:21:0x0046, B:33:0x008e, B:36:0x0098, B:37:0x0083, B:39:0x0071, B:41:0x0079, B:42:0x0060, B:44:0x0067, B:45:0x004f, B:47:0x0056, B:53:0x00b7, B:56:0x00bc, B:58:0x00c0, B:62:0x00ce, B:64:0x00e2, B:66:0x00ea, B:68:0x00f8, B:70:0x0100, B:73:0x0105, B:74:0x0107, B:76:0x010c, B:78:0x0114, B:80:0x0120, B:90:0x00f5, B:92:0x00df, B:96:0x00b3, B:100:0x0025, B:7:0x001d, B:50:0x00a0, B:52:0x00a6), top: B:2:0x0005, outer: #1, inners: #0, #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Technical withExtractor(File file, Technical technical) {
        Object createFailure;
        Object createFailure2;
        Double d;
        Integer intOrNull;
        Double d2;
        Double d3;
        MediaExtractor mediaExtractor = new MediaExtractor();
        try {
            try {
                mediaExtractor.setDataSource(file.getPath());
                int trackCount = mediaExtractor.getTrackCount();
                for (int i = 0; i < trackCount; i++) {
                    MediaFormat trackFormat = mediaExtractor.getTrackFormat(i);
                    Intrinsics.checkNotNullExpressionValue(trackFormat, "getTrackFormat(...)");
                    try {
                        createFailure = trackFormat.getString("mime");
                    } catch (Throwable th) {
                        createFailure = ResultKt.createFailure(th);
                    }
                    if (createFailure instanceof Result.Failure) {
                        createFailure = null;
                    }
                    String str = (String) createFailure;
                    if (str != null && StringsKt__StringsJVMKt.startsWith(str, "audio/", false)) {
                        Integer intOrNull2 = intOrNull(trackFormat, "bits-per-sample");
                        if (intOrNull2 == null) {
                            Integer intOrNull3 = intOrNull(trackFormat, "pcm-encoding");
                            if (intOrNull3 != null && intOrNull3.intValue() == 3) {
                                intOrNull2 = 8;
                            }
                            if (intOrNull3.intValue() == 2) {
                                intOrNull2 = 16;
                            }
                            if (intOrNull3 != null && intOrNull3.intValue() == 21) {
                                intOrNull2 = 24;
                            }
                        }
                        try {
                            createFailure2 = trackFormat.containsKey("durationUs") ? Long.valueOf(trackFormat.getLong("durationUs")) : null;
                        } catch (Throwable th2) {
                            createFailure2 = ResultKt.createFailure(th2);
                        }
                        if (createFailure2 instanceof Result.Failure) {
                            createFailure2 = null;
                        }
                        Long l = (Long) createFailure2;
                        if (l != null) {
                            if (l.longValue() <= 0) {
                                l = null;
                            }
                            if (l != null) {
                                d = Double.valueOf(l.longValue() / 1000000.0d);
                                Double d4 = d;
                                Double valueOf = intOrNull(trackFormat, "sample-rate") == null ? Double.valueOf(r1.intValue()) : technical.sampleRate;
                                intOrNull = intOrNull(trackFormat, "channel-count");
                                if (intOrNull == null) {
                                    intOrNull = technical.channelCount;
                                }
                                Integer num = intOrNull;
                                if (intOrNull2 == null) {
                                    intOrNull2 = technical.bitsPerSample;
                                }
                                Integer num2 = intOrNull2;
                                d2 = technical.bitrate;
                                if (d2 != null) {
                                    d3 = intOrNull(trackFormat, "bitrate") != null ? Double.valueOf(r14.intValue()) : null;
                                } else {
                                    d3 = d2;
                                }
                                Technical technical2 = new Technical(d4, valueOf, num, num2, d3, str);
                                mediaExtractor.release();
                                return technical2;
                            }
                        }
                        d = technical.duration;
                        Double d42 = d;
                        Double valueOf2 = intOrNull(trackFormat, "sample-rate") == null ? Double.valueOf(r1.intValue()) : technical.sampleRate;
                        intOrNull = intOrNull(trackFormat, "channel-count");
                        if (intOrNull == null) {
                        }
                        Integer num3 = intOrNull;
                        if (intOrNull2 == null) {
                        }
                        Integer num22 = intOrNull2;
                        d2 = technical.bitrate;
                        if (d2 != null) {
                        }
                        Technical technical22 = new Technical(d42, valueOf2, num3, num22, d3, str);
                        mediaExtractor.release();
                        return technical22;
                    }
                }
                mediaExtractor.release();
            } catch (Throwable th3) {
                ResultKt.createFailure(th3);
            }
        } catch (Throwable unused) {
            mediaExtractor.release();
        }
        return technical;
    }

    public final class Technical {
        public final Double bitrate;
        public final Integer bitsPerSample;
        public final Integer channelCount;
        public final Double duration;
        public final String mime;
        public final Double sampleRate;

        public Technical(Double d, Double d2, Integer num, Integer num2, Double d3, String str) {
            this.duration = d;
            this.sampleRate = d2;
            this.channelCount = num;
            this.bitsPerSample = num2;
            this.bitrate = d3;
            this.mime = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Technical)) {
                return false;
            }
            Technical technical = (Technical) obj;
            return Intrinsics.areEqual(this.duration, technical.duration) && Intrinsics.areEqual(this.sampleRate, technical.sampleRate) && Intrinsics.areEqual(this.channelCount, technical.channelCount) && Intrinsics.areEqual(this.bitsPerSample, technical.bitsPerSample) && Intrinsics.areEqual(this.bitrate, technical.bitrate) && Intrinsics.areEqual(this.mime, technical.mime);
        }

        public final int hashCode() {
            Double d = this.duration;
            int hashCode = (d == null ? 0 : d.hashCode()) * 31;
            Double d2 = this.sampleRate;
            int hashCode2 = (hashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
            Integer num = this.channelCount;
            int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.bitsPerSample;
            int hashCode4 = (hashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Double d3 = this.bitrate;
            int hashCode5 = (hashCode4 + (d3 == null ? 0 : d3.hashCode())) * 31;
            String str = this.mime;
            return hashCode5 + (str != null ? str.hashCode() : 0);
        }

        public final String toString() {
            return "Technical(duration=" + this.duration + ", sampleRate=" + this.sampleRate + ", channelCount=" + this.channelCount + ", bitsPerSample=" + this.bitsPerSample + ", bitrate=" + this.bitrate + ", mime=" + this.mime + ")";
        }

        public /* synthetic */ Technical(Double d, Double d2, String str, int i) {
            this((i & 1) != 0 ? null : d, null, null, null, (i & 16) != 0 ? null : d2, (i & 32) != 0 ? null : str);
        }
    }
}
