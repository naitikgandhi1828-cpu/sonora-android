package androidx.media3.common.util;

import android.app.UiModeManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.media.AudioFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.media3.common.Player;
import androidx.media3.exoplayer.video.MediaCodecVideoRenderer;
import coil.ImageLoaders;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.math.DoubleMath;
import com.google.common.util.concurrent.AsyncFunction;
import com.google.common.util.concurrent.DirectExecutor;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.regex.Pattern;
import kotlin.io.CloseableKt;
import okio.Okio;

/* loaded from: classes.dex */
public abstract class Util {
    public static final int[] CRC16_BYTES_MSBF;
    public static final int[] CRC32_BYTES_MSBF;
    public static final int[] CRC8_BYTES_MSBF;
    public static final String DEVICE;
    public static final String DEVICE_DEBUG_INFO;
    public static final byte[] EMPTY_BYTE_ARRAY;
    public static final long[] EMPTY_LONG_ARRAY;
    public static final Pattern ISM_PATH_PATTERN;
    public static final String MANUFACTURER;
    public static final String MODEL;
    public static final int SDK_INT;
    public static final String[] additionalIsoLanguageReplacements;
    public static final String[] isoLegacyTagReplacements;
    public static HashMap languageTagReplacementMap;

    static {
        int i = Build.VERSION.SDK_INT;
        SDK_INT = i;
        String str = Build.DEVICE;
        DEVICE = str;
        String str2 = Build.MANUFACTURER;
        MANUFACTURER = str2;
        String str3 = Build.MODEL;
        MODEL = str3;
        DEVICE_DEBUG_INFO = str + ", " + str3 + ", " + str2 + ", " + i;
        EMPTY_BYTE_ARRAY = new byte[0];
        EMPTY_LONG_ARRAY = new long[0];
        Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        Pattern.compile("%([A-Fa-f0-9]{2})");
        ISM_PATH_PATTERN = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
        additionalIsoLanguageReplacements = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        isoLegacyTagReplacements = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        CRC32_BYTES_MSBF = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        CRC16_BYTES_MSBF = new int[]{0, 4129, 8258, 12387, 16516, 20645, 24774, 28903, 33032, 37161, 41290, 45419, 49548, 53677, 57806, 61935};
        CRC8_BYTES_MSBF = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, 126, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, 242, 245, 216, 223, 214, 209, 196, 195, 202, 205, 144, 151, 158, 153, 140, 139, 130, 133, 168, 175, 166, 161, 180, 179, 186, 189, 199, 192, 201, 206, 219, 220, 213, 210, 255, 248, 241, 246, 227, 228, 237, 234, 183, 176, 185, 190, 171, 172, 165, 162, 143, 136, 129, 134, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, 115, 116, 125, 122, 137, 142, 135, 128, 149, 146, 155, 156, 177, 182, 191, 184, 173, 170, 163, 164, 249, 254, 247, 240, 229, 226, 235, 236, 193, 198, 207, 200, 221, 218, 211, 212, 105, 110, 103, 96, 117, 114, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, 120, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, 167, 178, 181, 188, 187, 150, 145, 152, 159, 138, 141, 132, 131, 222, 217, 208, 215, 194, 197, 204, 203, 230, 225, 232, 239, 250, 253, 244, 243};
    }

    public static int binarySearchCeil(long[] jArr, long j, boolean z) {
        int i;
        int binarySearch = Arrays.binarySearch(jArr, j);
        if (binarySearch < 0) {
            return ~binarySearch;
        }
        while (true) {
            i = binarySearch + 1;
            if (i >= jArr.length || jArr[i] != j) {
                break;
            }
            binarySearch = i;
        }
        return z ? binarySearch : i;
    }

    public static int binarySearchFloor(LongArray longArray, long j) {
        int i = longArray.size - 1;
        int i2 = 0;
        while (i2 <= i) {
            int i3 = (i2 + i) >>> 1;
            if (longArray.get(i3) < j) {
                i2 = i3 + 1;
            } else {
                i = i3 - 1;
            }
        }
        int i4 = i + 1;
        if (i4 < longArray.size && longArray.get(i4) == j) {
            return i4;
        }
        if (i == -1) {
            return 0;
        }
        return i;
    }

    public static int ceilDivide(int i, int i2) {
        return ((i + i2) - 1) / i2;
    }

    public static int constrainValue(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i, i3));
    }

    public static int crc32(int i, int i2, int i3, byte[] bArr) {
        while (i < i2) {
            i3 = CRC32_BYTES_MSBF[((i3 >>> 24) ^ (bArr[i] & 255)) & 255] ^ (i3 << 8);
            i++;
        }
        return i3;
    }

    public static Handler createHandlerForCurrentLooper(MediaCodecVideoRenderer.OnFrameRenderedListenerV23 onFrameRenderedListenerV23) {
        Looper myLooper = Looper.myLooper();
        Log.checkStateNotNull(myLooper);
        return new Handler(myLooper, onFrameRenderedListenerV23);
    }

    public static String fromUtf8Bytes(byte[] bArr) {
        return new String(bArr, StandardCharsets.UTF_8);
    }

    public static int getApiLevelThatAudioFormatIntroducedAudioEncoding(int i) {
        if (i == 20) {
            return 30;
        }
        if (i == 22) {
            return 31;
        }
        if (i == 30) {
            return 34;
        }
        switch (i) {
            case 2:
            case 3:
                return 3;
            case 4:
            case OffsetKt.Right /* 5 */:
            case OffsetKt.End /* 6 */:
                return 21;
            case 7:
            case 8:
                return 23;
            case OffsetKt.Start /* 9 */:
            case OffsetKt.Left /* 10 */:
            case 11:
            case 12:
                return 28;
            default:
                switch (i) {
                    case 14:
                        return 25;
                    case OffsetKt.Horizontal /* 15 */:
                    case 16:
                    case 17:
                    case 18:
                        return 28;
                    default:
                        return Integer.MAX_VALUE;
                }
        }
    }

    public static AudioFormat getAudioFormat(int i, int i2, int i3) {
        return new AudioFormat.Builder().setSampleRate(i).setChannelMask(i2).setEncoding(i3).build();
    }

    public static int getAudioTrackChannelConfig(int i) {
        int i2 = SDK_INT;
        if (i == 10) {
            return i2 >= 32 ? 737532 : 6396;
        }
        if (i == 12) {
            return 743676;
        }
        if (i == 24) {
            return i2 >= 32 ? 67108860 : 0;
        }
        switch (i) {
            case 1:
                return 4;
            case 2:
                return 12;
            case 3:
                return 28;
            case 4:
                return 204;
            case OffsetKt.Right /* 5 */:
                return 220;
            case OffsetKt.End /* 6 */:
                return 252;
            case 7:
                return 1276;
            case 8:
                return 6396;
            default:
                return 0;
        }
    }

    public static int getErrorCodeForMediaDrmErrorCode(int i) {
        if (i == 2 || i == 4) {
            return 6005;
        }
        if (i == 10) {
            return 6004;
        }
        if (i == 7) {
            return 6005;
        }
        if (i == 8) {
            return 6003;
        }
        switch (i) {
            case OffsetKt.Horizontal /* 15 */:
                return 6003;
            case 16:
            case 18:
                return 6005;
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                return 6004;
            default:
                switch (i) {
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                        return 6002;
                    default:
                        return 6006;
                }
        }
    }

    public static int getErrorCodeFromPlatformDiagnosticsInfo(String str) {
        String[] split;
        int length;
        if (str == null || (length = (split = str.split("_", -1)).length) < 2) {
            return 0;
        }
        String str2 = split[length - 1];
        boolean z = length >= 3 && "neg".equals(split[length - 2]);
        try {
            str2.getClass();
            int parseInt = Integer.parseInt(str2);
            return z ? -parseInt : parseInt;
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    public static long getMediaDurationForPlayoutDuration(float f, long j) {
        return f == 1.0f ? j : Math.round(j * f);
    }

    public static int getPcmEncoding(int i) {
        if (i == 8) {
            return 3;
        }
        if (i == 16) {
            return 2;
        }
        if (i != 24) {
            return i != 32 ? 0 : 22;
        }
        return 21;
    }

    public static int getPcmFrameSize(int i, int i2) {
        int i3 = 2;
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 21) {
                        if (i != 22) {
                            if (i != 268435456) {
                                if (i != 1342177280) {
                                    if (i != 1610612736) {
                                        throw new IllegalArgumentException();
                                    }
                                }
                            }
                        }
                    }
                    i3 = 3;
                }
                i3 = 4;
            } else {
                i3 = 1;
            }
        }
        return i3 * i2;
    }

    public static String[] getSystemLanguageCodes() {
        Configuration configuration = Resources.getSystem().getConfiguration();
        String[] split = SDK_INT >= 24 ? configuration.getLocales().toLanguageTags().split(",", -1) : new String[]{configuration.locale.toLanguageTag()};
        for (int i = 0; i < split.length; i++) {
            split[i] = normalizeLanguageCode(split[i]);
        }
        return split;
    }

    public static String getSystemProperty(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e) {
            Log.e("Util", "Failed to read system property ".concat(str), e);
            return null;
        }
    }

    public static String getTrackTypeString(int i) {
        switch (i) {
            case -2:
                return "none";
            case -1:
                return "unknown";
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return "default";
            case 1:
                return "audio";
            case 2:
                return "video";
            case 3:
                return "text";
            case 4:
                return "image";
            case OffsetKt.Right /* 5 */:
                return "metadata";
            case OffsetKt.End /* 6 */:
                return "camera motion";
            default:
                return i >= 10000 ? Scale$$ExternalSyntheticOutline0.m(i, "custom (", ")") : "?";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean handlePlayButtonAction(Player player) {
        boolean z = false;
        if (player == null) {
            return false;
        }
        int playbackState = player.getPlaybackState();
        if (playbackState != 1 || !player.isCommandAvailable(2)) {
            if (playbackState == 4 && player.isCommandAvailable(4)) {
                player.seekToDefaultPosition();
            }
            if (player.isCommandAvailable(1)) {
                return z;
            }
            player.play();
            return true;
        }
        player.prepare();
        z = true;
        if (player.isCommandAvailable(1)) {
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static int inferContentTypeForUriAndMimeType(Uri uri, String str) {
        int i;
        if (str != null) {
            switch (str) {
                case "application/x-mpegURL":
                    return 2;
                case "application/vnd.ms-sstr+xml":
                    return 1;
                case "application/dash+xml":
                    return 0;
                case "application/x-rtsp":
                    return 3;
                default:
                    return 4;
            }
        }
        String scheme = uri.getScheme();
        if (scheme != null && CloseableKt.equalsIgnoreCase("rtsp", scheme)) {
            return 3;
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment != null) {
            int lastIndexOf = lastPathSegment.lastIndexOf(46);
            if (lastIndexOf >= 0) {
                String lowerCase = CloseableKt.toLowerCase(lastPathSegment.substring(lastIndexOf + 1));
                lowerCase.getClass();
                switch (lowerCase.hashCode()) {
                    case 104579:
                        if (lowerCase.equals("ism")) {
                            break;
                        }
                        break;
                    case 108321:
                        if (lowerCase.equals("mpd")) {
                            break;
                        }
                        break;
                    case 3242057:
                        if (lowerCase.equals("isml")) {
                            break;
                        }
                        break;
                    case 3299913:
                        if (lowerCase.equals("m3u8")) {
                            break;
                        }
                        break;
                }
                /*  JADX ERROR: Method code generation error
                    java.lang.NullPointerException: Switch insn not found in header
                    	at java.base/java.util.Objects.requireNonNull(Objects.java:259)
                    	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                    	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:84)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:297)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:276)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:406)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                    */
                /*
                    Method dump skipped, instructions count: 284
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.media3.common.util.Util.inferContentTypeForUriAndMimeType(android.net.Uri, java.lang.String):int");
            }

            public static boolean isEncodingLinearPcm(int i) {
                return i == 3 || i == 2 || i == 268435456 || i == 21 || i == 1342177280 || i == 22 || i == 1610612736 || i == 4;
            }

            public static boolean isFrameDropAllowedOnSurfaceInput(Context context) {
                int i = SDK_INT;
                if (i >= 29 && context.getApplicationInfo().targetSdkVersion >= 29) {
                    String str = MODEL;
                    if ((i != 30 || (!CloseableKt.equalsIgnoreCase(str, "moto g(20)") && !CloseableKt.equalsIgnoreCase(str, "rmx3231"))) && (i != 34 || !CloseableKt.equalsIgnoreCase(str, "sm-x200"))) {
                        return false;
                    }
                }
                return true;
            }

            public static boolean isTv(Context context) {
                UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
                return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
            }

            public static void moveItems(ArrayList arrayList, int i, int i2, int i3) {
                ArrayDeque arrayDeque = new ArrayDeque();
                for (int i4 = (i2 - i) - 1; i4 >= 0; i4--) {
                    arrayDeque.addFirst(arrayList.remove(i + i4));
                }
                arrayList.addAll(Math.min(i3, arrayList.size()), arrayDeque);
            }

            public static long msToUs(long j) {
                return (j == -9223372036854775807L || j == Long.MIN_VALUE) ? j : j * 1000;
            }

            public static String normalizeLanguageCode(String str) {
                if (str == null) {
                    return null;
                }
                String replace = str.replace('_', '-');
                if (!replace.isEmpty() && !replace.equals("und")) {
                    str = replace;
                }
                String lowerCase = CloseableKt.toLowerCase(str);
                int i = 0;
                String str2 = lowerCase.split("-", 2)[0];
                if (languageTagReplacementMap == null) {
                    String[] iSOLanguages = Locale.getISOLanguages();
                    int length = iSOLanguages.length;
                    String[] strArr = additionalIsoLanguageReplacements;
                    HashMap hashMap = new HashMap(length + strArr.length);
                    for (String str3 : iSOLanguages) {
                        try {
                            String iSO3Language = new Locale(str3).getISO3Language();
                            if (!TextUtils.isEmpty(iSO3Language)) {
                                hashMap.put(iSO3Language, str3);
                            }
                        } catch (MissingResourceException unused) {
                        }
                    }
                    for (int i2 = 0; i2 < strArr.length; i2 += 2) {
                        hashMap.put(strArr[i2], strArr[i2 + 1]);
                    }
                    languageTagReplacementMap = hashMap;
                }
                String str4 = (String) languageTagReplacementMap.get(str2);
                if (str4 != null) {
                    lowerCase = str4 + lowerCase.substring(str2.length());
                    str2 = str4;
                }
                if (!"no".equals(str2) && !"i".equals(str2) && !"zh".equals(str2)) {
                    return lowerCase;
                }
                while (true) {
                    String[] strArr2 = isoLegacyTagReplacements;
                    if (i >= strArr2.length) {
                        return lowerCase;
                    }
                    if (lowerCase.startsWith(strArr2[i])) {
                        return strArr2[i + 1] + lowerCase.substring(strArr2[i].length());
                    }
                    i += 2;
                }
            }

            public static Object[] nullSafeArrayCopy(int i, Object[] objArr) {
                Log.checkArgument(i <= objArr.length);
                return Arrays.copyOf(objArr, i);
            }

            public static void postOrRun(Handler handler, Runnable runnable) {
                if (handler.getLooper().getThread().isAlive()) {
                    if (handler.getLooper() == Looper.myLooper()) {
                        runnable.run();
                    } else {
                        handler.post(runnable);
                    }
                }
            }

            public static long sampleCountToDurationUs(long j, int i) {
                return scaleLargeValue(j, 1000000L, i, RoundingMode.DOWN);
            }

            public static void scaleLargeTimestampsInPlace(long[] jArr, long j) {
                RoundingMode roundingMode = RoundingMode.DOWN;
                int i = 0;
                if (j >= 1000000 && j % 1000000 == 0) {
                    long divide = ImageLoaders.divide(j, 1000000L, RoundingMode.UNNECESSARY);
                    while (i < jArr.length) {
                        jArr[i] = ImageLoaders.divide(jArr[i], divide, roundingMode);
                        i++;
                    }
                    return;
                }
                if (j < 1000000 && 1000000 % j == 0) {
                    long divide2 = ImageLoaders.divide(1000000L, j, RoundingMode.UNNECESSARY);
                    while (i < jArr.length) {
                        jArr[i] = ImageLoaders.saturatedMultiply(jArr[i], divide2);
                        i++;
                    }
                    return;
                }
                for (int i2 = 0; i2 < jArr.length; i2++) {
                    long j2 = jArr[i2];
                    if (j2 != 0) {
                        if (j >= j2 && j % j2 == 0) {
                            jArr[i2] = ImageLoaders.divide(1000000L, ImageLoaders.divide(j, j2, RoundingMode.UNNECESSARY), roundingMode);
                        } else if (j >= j2 || j2 % j != 0) {
                            jArr[i2] = scaleLargeValueFallback(j2, 1000000L, j, roundingMode);
                        } else {
                            jArr[i2] = ImageLoaders.saturatedMultiply(1000000L, ImageLoaders.divide(j2, j, RoundingMode.UNNECESSARY));
                        }
                    }
                }
            }

            public static long scaleLargeValue(long j, long j2, long j3, RoundingMode roundingMode) {
                if (j == 0 || j2 == 0) {
                    return 0L;
                }
                return (j3 < j2 || j3 % j2 != 0) ? (j3 >= j2 || j2 % j3 != 0) ? (j3 < j || j3 % j != 0) ? (j3 >= j || j % j3 != 0) ? scaleLargeValueFallback(j, j2, j3, roundingMode) : ImageLoaders.saturatedMultiply(j2, ImageLoaders.divide(j, j3, RoundingMode.UNNECESSARY)) : ImageLoaders.divide(j2, ImageLoaders.divide(j3, j, RoundingMode.UNNECESSARY), roundingMode) : ImageLoaders.saturatedMultiply(j, ImageLoaders.divide(j2, j3, RoundingMode.UNNECESSARY)) : ImageLoaders.divide(j, ImageLoaders.divide(j3, j2, RoundingMode.UNNECESSARY), roundingMode);
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Code restructure failed: missing block: B:27:0x0092, code lost:
            
                if (java.lang.Math.abs(r9 - r2) == 0.5d) goto L28;
             */
            /* JADX WARN: Removed duplicated region for block: B:30:0x00ee  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x00f6  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x00fb  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x00fd  */
            /* JADX WARN: Removed duplicated region for block: B:40:0x00f0  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public static long scaleLargeValueFallback(long j, long j2, long j3, RoundingMode roundingMode) {
                long j4;
                double d;
                long saturatedMultiply = ImageLoaders.saturatedMultiply(j, j2);
                if (saturatedMultiply != Long.MAX_VALUE && saturatedMultiply != Long.MIN_VALUE) {
                    return ImageLoaders.divide(saturatedMultiply, j3, roundingMode);
                }
                long gcd = ImageLoaders.gcd(Math.abs(j2), Math.abs(j3));
                RoundingMode roundingMode2 = RoundingMode.UNNECESSARY;
                long divide = ImageLoaders.divide(j2, gcd, roundingMode2);
                long divide2 = ImageLoaders.divide(j3, gcd, roundingMode2);
                long gcd2 = ImageLoaders.gcd(Math.abs(j), Math.abs(divide2));
                long divide3 = ImageLoaders.divide(j, gcd2, roundingMode2);
                long divide4 = ImageLoaders.divide(divide2, gcd2, roundingMode2);
                long saturatedMultiply2 = ImageLoaders.saturatedMultiply(divide3, divide);
                if (saturatedMultiply2 != Long.MAX_VALUE && saturatedMultiply2 != Long.MIN_VALUE) {
                    return ImageLoaders.divide(saturatedMultiply2, divide4, roundingMode);
                }
                double d2 = divide3 * (divide / divide4);
                if (d2 > 9.223372036854776E18d) {
                    return Long.MAX_VALUE;
                }
                if (d2 < -9.223372036854776E18d) {
                    return Long.MIN_VALUE;
                }
                int i = DoubleMath.$r8$clinit;
                if (!Okio.isFinite(d2)) {
                    throw new ArithmeticException("input is infinite or NaN");
                }
                switch (DoubleMath.AnonymousClass1.$SwitchMap$java$math$RoundingMode[roundingMode.ordinal()]) {
                    case 1:
                        if (!DoubleMath.isMathematicalInteger(d2)) {
                            throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                        }
                        d = d2;
                        if (!((-9.223372036854776E18d) - d >= 1.0d) || !(d < 9.223372036854776E18d)) {
                            return (long) d;
                        }
                        throw new ArithmeticException("rounded value is out of range for input " + d2 + " and rounding mode " + roundingMode);
                    case 2:
                        if (d2 < 0.0d && !DoubleMath.isMathematicalInteger(d2)) {
                            j4 = ((long) d2) - 1;
                            d = j4;
                            if (!(((-9.223372036854776E18d) - d >= 1.0d) & (d < 9.223372036854776E18d))) {
                            }
                        }
                        d = d2;
                        if (!(((-9.223372036854776E18d) - d >= 1.0d) & (d < 9.223372036854776E18d))) {
                        }
                        break;
                    case 3:
                        if (d2 > 0.0d && !DoubleMath.isMathematicalInteger(d2)) {
                            j4 = ((long) d2) + 1;
                            d = j4;
                            if (!(((-9.223372036854776E18d) - d >= 1.0d) & (d < 9.223372036854776E18d))) {
                            }
                        }
                        d = d2;
                        if (!(((-9.223372036854776E18d) - d >= 1.0d) & (d < 9.223372036854776E18d))) {
                        }
                        break;
                    case 4:
                        d = d2;
                        if (!(((-9.223372036854776E18d) - d >= 1.0d) & (d < 9.223372036854776E18d))) {
                        }
                        break;
                    case OffsetKt.Right /* 5 */:
                        if (!DoubleMath.isMathematicalInteger(d2)) {
                            d = ((long) d2) + (d2 > 0.0d ? 1 : -1);
                            if (!(((-9.223372036854776E18d) - d >= 1.0d) & (d < 9.223372036854776E18d))) {
                            }
                        }
                        d = d2;
                        if (!(((-9.223372036854776E18d) - d >= 1.0d) & (d < 9.223372036854776E18d))) {
                        }
                        break;
                    case OffsetKt.End /* 6 */:
                        d = Math.rint(d2);
                        if (!(((-9.223372036854776E18d) - d >= 1.0d) & (d < 9.223372036854776E18d))) {
                        }
                        break;
                    case 7:
                        d = Math.rint(d2);
                        if (Math.abs(d2 - d) == 0.5d) {
                            d = Math.copySign(0.5d, d2) + d2;
                        }
                        if (!(((-9.223372036854776E18d) - d >= 1.0d) & (d < 9.223372036854776E18d))) {
                        }
                        break;
                    case 8:
                        d = Math.rint(d2);
                        break;
                    default:
                        throw new AssertionError();
                }
            }

            public static boolean shouldShowPlayButton(Player player, boolean z) {
                if (player == null || !player.getPlayWhenReady() || player.getPlaybackState() == 1 || player.getPlaybackState() == 4) {
                    return true;
                }
                return z && player.getPlaybackSuppressionReason() != 0;
            }

            public static String[] split(String str) {
                return str.split("/", -1);
            }

            public static SettableFuture transformFutureAsync(ListenableFuture listenableFuture, AsyncFunction asyncFunction) {
                SettableFuture settableFuture = new SettableFuture();
                Util$$ExternalSyntheticLambda2 util$$ExternalSyntheticLambda2 = new Util$$ExternalSyntheticLambda2(settableFuture, listenableFuture, 0);
                DirectExecutor directExecutor = DirectExecutor.INSTANCE;
                settableFuture.addListener(util$$ExternalSyntheticLambda2, directExecutor);
                listenableFuture.addListener(new Util$$ExternalSyntheticLambda3(listenableFuture, settableFuture, asyncFunction, 0), directExecutor);
                return settableFuture;
            }

            public static long usToMs(long j) {
                return (j == -9223372036854775807L || j == Long.MIN_VALUE) ? j : j / 1000;
            }

            public static long constrainValue(long j, long j2, long j3) {
                return Math.max(j2, Math.min(j, j3));
            }

            public static float constrainValue(float f, float f2, float f3) {
                return Math.max(f2, Math.min(f, f3));
            }

            public static int binarySearchFloor(int[] iArr, int i, boolean z, boolean z2) {
                int i2;
                int i3;
                int binarySearch = Arrays.binarySearch(iArr, i);
                if (binarySearch < 0) {
                    i3 = -(binarySearch + 2);
                } else {
                    while (true) {
                        i2 = binarySearch - 1;
                        if (i2 < 0 || iArr[i2] != i) {
                            break;
                        }
                        binarySearch = i2;
                    }
                    i3 = z ? binarySearch : i2;
                }
                return z2 ? Math.max(0, i3) : i3;
            }

            public static int binarySearchFloor(long[] jArr, long j, boolean z) {
                int i;
                int binarySearch = Arrays.binarySearch(jArr, j);
                if (binarySearch < 0) {
                    i = -(binarySearch + 2);
                } else {
                    while (true) {
                        int i2 = binarySearch - 1;
                        if (i2 < 0 || jArr[i2] != j) {
                            break;
                        }
                        binarySearch = i2;
                    }
                    i = binarySearch;
                }
                return z ? Math.max(0, i) : i;
            }
        }
