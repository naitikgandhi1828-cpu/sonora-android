package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodecInfo;
import android.text.TextUtils;
import android.util.Pair;
import androidx.collection.internal.Lock;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import coil.memory.RealWeakMemoryCache;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import com.sonora.player.drive.DriveAPI$$ExternalSyntheticLambda5;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import kotlin.io.CloseableKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public abstract class MediaCodecUtil {
    public static final HashMap decoderInfosCache = new HashMap();

    public final class CodecKey {
        public final String mimeType;
        public final boolean secure;
        public final boolean tunneling;

        public CodecKey(String str, boolean z, boolean z2) {
            this.mimeType = str;
            this.secure = z;
            this.tunneling = z2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != CodecKey.class) {
                return false;
            }
            CodecKey codecKey = (CodecKey) obj;
            return TextUtils.equals(this.mimeType, codecKey.mimeType) && this.secure == codecKey.secure && this.tunneling == codecKey.tunneling;
        }

        public final int hashCode() {
            return ((Scale$$ExternalSyntheticOutline0.m(31, 31, this.mimeType) + (this.secure ? 1231 : 1237)) * 31) + (this.tunneling ? 1231 : 1237);
        }
    }

    public final class DecoderQueryException extends Exception {
    }

    public interface MediaCodecListCompat {
        int getCodecCount();

        android.media.MediaCodecInfo getCodecInfoAt(int i);

        boolean isFeatureRequired(String str, MediaCodecInfo.CodecCapabilities codecCapabilities);

        boolean isFeatureSupported(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        boolean secureDecodersExplicit();
    }

    public interface ScoreProvider {
        int getScore(Object obj);
    }

    public static void applyWorkarounds(String str, ArrayList arrayList) {
        if ("audio/raw".equals(str)) {
            if (Util.SDK_INT < 26 && Util.DEVICE.equals("R9") && arrayList.size() == 1 && ((MediaCodecInfo) arrayList.get(0)).name.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                arrayList.add(MediaCodecInfo.newInstance("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false));
            }
            Collections.sort(arrayList, new DriveAPI$$ExternalSyntheticLambda5(2, new LoudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0()));
        }
        if (Util.SDK_INT >= 32 || arrayList.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(((MediaCodecInfo) arrayList.get(0)).name)) {
            return;
        }
        arrayList.add((MediaCodecInfo) arrayList.remove(0));
    }

    public static String getAlternativeCodecMimeType(Format format) {
        Pair codecProfileAndLevel;
        if ("audio/eac3-joc".equals(format.sampleMimeType)) {
            return "audio/eac3";
        }
        String str = format.sampleMimeType;
        if ("video/dolby-vision".equals(str) && (codecProfileAndLevel = getCodecProfileAndLevel(format)) != null) {
            int intValue = ((Integer) codecProfileAndLevel.first).intValue();
            if (intValue == 16 || intValue == 256) {
                return "video/hevc";
            }
            if (intValue == 512) {
                return "video/avc";
            }
            if (intValue == 1024) {
                return "video/av01";
            }
        }
        if ("video/mv-hevc".equals(str)) {
            return "video/hevc";
        }
        return null;
    }

    public static String getCodecMimeType(android.media.MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("video/mv-hevc")) {
            if ("c2.qti.mvhevc.decoder".equals(str)) {
                return "video/x-mvhevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        if (str2.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(str)) {
            return "audio/lg-ac3";
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x040b A[Catch: NumberFormatException -> 0x041b, TRY_LEAVE, TryCatch #4 {NumberFormatException -> 0x041b, blocks: (B:220:0x03bb, B:222:0x03cf, B:233:0x03ec, B:236:0x040b), top: B:219:0x03bb }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0248  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair getCodecProfileAndLevel(Format format) {
        char c;
        int i;
        int i2;
        int i3;
        Pair pair;
        int i4;
        int parseInt;
        int parseInt2;
        int i5;
        int i6;
        Pair pair2;
        int i7;
        int i8;
        int i9;
        int i10;
        Object obj;
        char c2;
        char c3;
        Integer num;
        char c4;
        Integer num2;
        byte[] bArr = CodecSpecificDataUtil.NAL_START_CODE;
        String str = format.codecs;
        if (str == null) {
            return null;
        }
        String[] split = str.split("\\.");
        boolean equals = "video/dolby-vision".equals(format.sampleMimeType);
        String str2 = format.codecs;
        if (!equals) {
            String str3 = split[0];
            str3.getClass();
            ColorInfo colorInfo = format.colorInfo;
            switch (str3.hashCode()) {
                case 3004662:
                    if (str3.equals("av01")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 3006243:
                    if (str3.equals("avc1")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 3006244:
                    if (str3.equals("avc2")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 3199032:
                    if (str3.equals("hev1")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 3214780:
                    if (str3.equals("hvc1")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 3356560:
                    if (str3.equals("mp4a")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 3475740:
                    if (str3.equals("s263")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 3624515:
                    if (str3.equals("vp09")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    if (split.length < 4) {
                        ErrorCode$EnumUnboxingLocalUtility.m757m("Ignoring malformed AV1 codec string: ", str2, "CodecSpecificDataUtil");
                        break;
                    } else {
                        try {
                            int parseInt3 = Integer.parseInt(split[1]);
                            int parseInt4 = Integer.parseInt(split[2].substring(0, 2));
                            int parseInt5 = Integer.parseInt(split[3]);
                            if (parseInt3 == 0) {
                                if (parseInt5 != 8 && parseInt5 != 10) {
                                    ErrorCode$EnumUnboxingLocalUtility.m(parseInt5, "Unknown AV1 bit depth: ", "CodecSpecificDataUtil");
                                    break;
                                } else {
                                    int i11 = parseInt5 == 8 ? 1 : (colorInfo == null || !(colorInfo.hdrStaticInfo != null || (i = colorInfo.colorTransfer) == 7 || i == 6)) ? 2 : 4096;
                                    switch (parseInt4) {
                                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                            i2 = 1;
                                            i3 = -1;
                                            break;
                                        case 1:
                                            i2 = 2;
                                            i3 = -1;
                                            break;
                                        case 2:
                                            i2 = 4;
                                            i3 = -1;
                                            break;
                                        case 3:
                                            i2 = 8;
                                            i3 = -1;
                                            break;
                                        case 4:
                                            i2 = 16;
                                            i3 = -1;
                                            break;
                                        case OffsetKt.Right /* 5 */:
                                            i2 = 32;
                                            i3 = -1;
                                            break;
                                        case OffsetKt.End /* 6 */:
                                            i2 = 64;
                                            i3 = -1;
                                            break;
                                        case 7:
                                            i2 = 128;
                                            i3 = -1;
                                            break;
                                        case 8:
                                            i2 = 256;
                                            i3 = -1;
                                            break;
                                        case OffsetKt.Start /* 9 */:
                                            i2 = 512;
                                            i3 = -1;
                                            break;
                                        case OffsetKt.Left /* 10 */:
                                            i3 = -1;
                                            i2 = 1024;
                                            break;
                                        case 11:
                                            i2 = 2048;
                                            i3 = -1;
                                            break;
                                        case 12:
                                            i2 = 4096;
                                            i3 = -1;
                                            break;
                                        case 13:
                                            i2 = 8192;
                                            i3 = -1;
                                            break;
                                        case 14:
                                            i2 = 16384;
                                            i3 = -1;
                                            break;
                                        case OffsetKt.Horizontal /* 15 */:
                                            i2 = 32768;
                                            i3 = -1;
                                            break;
                                        case 16:
                                            i2 = 65536;
                                            i3 = -1;
                                            break;
                                        case 17:
                                            i2 = 131072;
                                            i3 = -1;
                                            break;
                                        case 18:
                                            i2 = 262144;
                                            i3 = -1;
                                            break;
                                        case 19:
                                            i2 = 524288;
                                            i3 = -1;
                                            break;
                                        case 20:
                                            i2 = 1048576;
                                            i3 = -1;
                                            break;
                                        case 21:
                                            i2 = 2097152;
                                            i3 = -1;
                                            break;
                                        case 22:
                                            i2 = 4194304;
                                            i3 = -1;
                                            break;
                                        case 23:
                                            i2 = 8388608;
                                            i3 = -1;
                                            break;
                                        default:
                                            i3 = -1;
                                            i2 = -1;
                                            break;
                                    }
                                    if (i2 != i3) {
                                        pair = new Pair(Integer.valueOf(i11), Integer.valueOf(i2));
                                        break;
                                    } else {
                                        ErrorCode$EnumUnboxingLocalUtility.m(parseInt4, "Unknown AV1 level: ", "CodecSpecificDataUtil");
                                        break;
                                    }
                                }
                            } else {
                                ErrorCode$EnumUnboxingLocalUtility.m(parseInt3, "Unknown AV1 profile: ", "CodecSpecificDataUtil");
                                break;
                            }
                        } catch (NumberFormatException unused) {
                            ErrorCode$EnumUnboxingLocalUtility.m757m("Ignoring malformed AV1 codec string: ", str2, "CodecSpecificDataUtil");
                            return null;
                        }
                    }
                    break;
                case 1:
                case 2:
                    if (split.length < 2) {
                        ErrorCode$EnumUnboxingLocalUtility.m757m("Ignoring malformed AVC codec string: ", str2, "CodecSpecificDataUtil");
                        break;
                    } else {
                        try {
                            if (split[1].length() != 6) {
                                i4 = 16;
                                if (split.length < 3) {
                                    Log.w("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: " + str2);
                                    break;
                                } else {
                                    parseInt = Integer.parseInt(split[1]);
                                    parseInt2 = Integer.parseInt(split[2]);
                                }
                            } else {
                                i4 = 16;
                                parseInt = Integer.parseInt(split[1].substring(0, 2), 16);
                                parseInt2 = Integer.parseInt(split[1].substring(4), 16);
                            }
                            int i12 = parseInt != 66 ? parseInt != 77 ? parseInt != 88 ? parseInt != 100 ? parseInt != 110 ? parseInt != 122 ? parseInt != 244 ? -1 : 64 : 32 : i4 : 8 : 4 : 2 : 1;
                            if (i12 != -1) {
                                switch (parseInt2) {
                                    case OffsetKt.Left /* 10 */:
                                        i5 = -1;
                                        i6 = 1;
                                        break;
                                    case 11:
                                        i5 = -1;
                                        i6 = 4;
                                        break;
                                    case 12:
                                        i5 = -1;
                                        i6 = 8;
                                        break;
                                    case 13:
                                        i6 = i4;
                                        i5 = -1;
                                        break;
                                    default:
                                        switch (parseInt2) {
                                            case 20:
                                                i6 = 32;
                                                i5 = -1;
                                                break;
                                            case 21:
                                                i6 = 64;
                                                i5 = -1;
                                                break;
                                            case 22:
                                                i6 = 128;
                                                i5 = -1;
                                                break;
                                            default:
                                                switch (parseInt2) {
                                                    case 30:
                                                        i6 = 256;
                                                        i5 = -1;
                                                        break;
                                                    case 31:
                                                        i6 = 512;
                                                        i5 = -1;
                                                        break;
                                                    case 32:
                                                        i6 = 1024;
                                                        i5 = -1;
                                                        break;
                                                    default:
                                                        switch (parseInt2) {
                                                            case 40:
                                                                i6 = 2048;
                                                                i5 = -1;
                                                                break;
                                                            case 41:
                                                                i6 = 4096;
                                                                i5 = -1;
                                                                break;
                                                            case 42:
                                                                i6 = 8192;
                                                                i5 = -1;
                                                                break;
                                                            default:
                                                                switch (parseInt2) {
                                                                    case 50:
                                                                        i6 = 16384;
                                                                        i5 = -1;
                                                                        break;
                                                                    case 51:
                                                                        i6 = 32768;
                                                                        i5 = -1;
                                                                        break;
                                                                    case 52:
                                                                        i6 = 65536;
                                                                        i5 = -1;
                                                                        break;
                                                                    default:
                                                                        i5 = -1;
                                                                        i6 = -1;
                                                                        break;
                                                                }
                                                        }
                                                }
                                        }
                                }
                                if (i6 != i5) {
                                    pair2 = new Pair(Integer.valueOf(i12), Integer.valueOf(i6));
                                    break;
                                } else {
                                    ErrorCode$EnumUnboxingLocalUtility.m(parseInt2, "Unknown AVC level: ", "CodecSpecificDataUtil");
                                    break;
                                }
                            } else {
                                ErrorCode$EnumUnboxingLocalUtility.m(parseInt, "Unknown AVC profile: ", "CodecSpecificDataUtil");
                                break;
                            }
                        } catch (NumberFormatException unused2) {
                            ErrorCode$EnumUnboxingLocalUtility.m757m("Ignoring malformed AVC codec string: ", str2, "CodecSpecificDataUtil");
                            return null;
                        }
                    }
                case OffsetKt.Right /* 5 */:
                    if (split.length != 3) {
                        ErrorCode$EnumUnboxingLocalUtility.m757m("Ignoring malformed MP4A codec string: ", str2, "CodecSpecificDataUtil");
                        break;
                    } else {
                        try {
                            if ("audio/mp4a-latm".equals(MimeTypes.getMimeTypeFromMp4ObjectType(Integer.parseInt(split[1], 16)))) {
                                int parseInt6 = Integer.parseInt(split[2]);
                                int i13 = 17;
                                if (parseInt6 != 17) {
                                    if (parseInt6 != 20) {
                                        i13 = 23;
                                        if (parseInt6 != 23) {
                                            i13 = 29;
                                            if (parseInt6 != 29) {
                                                i13 = 39;
                                                if (parseInt6 != 39) {
                                                    i13 = 42;
                                                    if (parseInt6 != 42) {
                                                        switch (parseInt6) {
                                                            case 1:
                                                                i8 = -1;
                                                                i7 = 1;
                                                                break;
                                                            case 2:
                                                                i8 = -1;
                                                                i7 = 2;
                                                                break;
                                                            case 3:
                                                                i8 = -1;
                                                                i7 = 3;
                                                                break;
                                                            case 4:
                                                                i8 = -1;
                                                                i7 = 4;
                                                                break;
                                                            case OffsetKt.Right /* 5 */:
                                                                i7 = 5;
                                                                break;
                                                            case OffsetKt.End /* 6 */:
                                                                i8 = -1;
                                                                i7 = 6;
                                                                break;
                                                            default:
                                                                i8 = -1;
                                                                i7 = -1;
                                                                break;
                                                        }
                                                        if (i7 != i8) {
                                                            pair2 = new Pair(Integer.valueOf(i7), 0);
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        i7 = 20;
                                    }
                                    i8 = -1;
                                    if (i7 != i8) {
                                    }
                                }
                                i7 = i13;
                                i8 = -1;
                                if (i7 != i8) {
                                }
                            }
                        } catch (NumberFormatException unused3) {
                            ErrorCode$EnumUnboxingLocalUtility.m757m("Ignoring malformed MP4A codec string: ", str2, "CodecSpecificDataUtil");
                            return null;
                        }
                    }
                    break;
                case OffsetKt.End /* 6 */:
                    pair2 = new Pair(1, 1);
                    if (split.length >= 3) {
                        try {
                            break;
                        } catch (NumberFormatException unused4) {
                            ErrorCode$EnumUnboxingLocalUtility.m757m("Ignoring malformed H263 codec string: ", str2, "CodecSpecificDataUtil");
                            break;
                        }
                    } else {
                        ErrorCode$EnumUnboxingLocalUtility.m757m("Ignoring malformed H263 codec string: ", str2, "CodecSpecificDataUtil");
                        break;
                    }
                case 7:
                    if (split.length < 3) {
                        ErrorCode$EnumUnboxingLocalUtility.m757m("Ignoring malformed VP9 codec string: ", str2, "CodecSpecificDataUtil");
                        break;
                    } else {
                        try {
                            int parseInt7 = Integer.parseInt(split[1]);
                            int parseInt8 = Integer.parseInt(split[2]);
                            int i14 = parseInt7 != 0 ? parseInt7 != 1 ? parseInt7 != 2 ? parseInt7 != 3 ? -1 : 8 : 4 : 2 : 1;
                            if (i14 != -1) {
                                if (parseInt8 == 10) {
                                    i9 = -1;
                                    i10 = 1;
                                } else if (parseInt8 == 11) {
                                    i9 = -1;
                                    i10 = 2;
                                } else if (parseInt8 == 20) {
                                    i9 = -1;
                                    i10 = 4;
                                } else if (parseInt8 == 21) {
                                    i9 = -1;
                                    i10 = 8;
                                } else if (parseInt8 != 30) {
                                    if (parseInt8 == 31) {
                                        i10 = 32;
                                    } else if (parseInt8 == 40) {
                                        i10 = 64;
                                    } else if (parseInt8 == 41) {
                                        i10 = 128;
                                    } else if (parseInt8 == 50) {
                                        i10 = 256;
                                    } else if (parseInt8 != 51) {
                                        switch (parseInt8) {
                                            case 60:
                                                i10 = 2048;
                                                break;
                                            case 61:
                                                i10 = 4096;
                                                break;
                                            case 62:
                                                i10 = 8192;
                                                break;
                                            default:
                                                i9 = -1;
                                                i10 = -1;
                                                break;
                                        }
                                    } else {
                                        i10 = 512;
                                    }
                                    i9 = -1;
                                } else {
                                    i9 = -1;
                                    i10 = 16;
                                }
                                if (i10 != i9) {
                                    pair = new Pair(Integer.valueOf(i14), Integer.valueOf(i10));
                                    break;
                                } else {
                                    ErrorCode$EnumUnboxingLocalUtility.m(parseInt8, "Unknown VP9 level: ", "CodecSpecificDataUtil");
                                    break;
                                }
                            } else {
                                ErrorCode$EnumUnboxingLocalUtility.m(parseInt7, "Unknown VP9 profile: ", "CodecSpecificDataUtil");
                                break;
                            }
                        } catch (NumberFormatException unused5) {
                            ErrorCode$EnumUnboxingLocalUtility.m757m("Ignoring malformed VP9 codec string: ", str2, "CodecSpecificDataUtil");
                            return null;
                        }
                    }
            }
            return null;
        }
        if (split.length < 3) {
            ErrorCode$EnumUnboxingLocalUtility.m757m("Ignoring malformed Dolby Vision codec string: ", str2, "CodecSpecificDataUtil");
            return null;
        }
        Matcher matcher = CodecSpecificDataUtil.PROFILE_PATTERN.matcher(split[1]);
        if (!matcher.matches()) {
            ErrorCode$EnumUnboxingLocalUtility.m757m("Ignoring malformed Dolby Vision codec string: ", str2, "CodecSpecificDataUtil");
            return null;
        }
        String group = matcher.group(1);
        if (group == null) {
            num = null;
            obj = "01";
        } else {
            switch (group.hashCode()) {
                case 1536:
                    obj = "01";
                    if (group.equals("00")) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1537:
                    obj = "01";
                    if (group.equals(obj)) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1538:
                    if (group.equals("02")) {
                        obj = "01";
                        c2 = 2;
                        break;
                    }
                    obj = "01";
                    c2 = 65535;
                    break;
                case 1539:
                    if (group.equals("03")) {
                        obj = "01";
                        c2 = 3;
                        break;
                    }
                    obj = "01";
                    c2 = 65535;
                    break;
                case 1540:
                    if (group.equals("04")) {
                        obj = "01";
                        c2 = 4;
                        break;
                    }
                    obj = "01";
                    c2 = 65535;
                    break;
                case 1541:
                    if (group.equals("05")) {
                        c2 = 5;
                        obj = "01";
                        break;
                    }
                    obj = "01";
                    c2 = 65535;
                    break;
                case 1542:
                    if (group.equals("06")) {
                        obj = "01";
                        c2 = 6;
                        break;
                    }
                    obj = "01";
                    c2 = 65535;
                    break;
                case 1543:
                    if (group.equals("07")) {
                        obj = "01";
                        c2 = 7;
                        break;
                    }
                    obj = "01";
                    c2 = 65535;
                    break;
                case 1544:
                    if (group.equals("08")) {
                        obj = "01";
                        c2 = '\b';
                        break;
                    }
                    obj = "01";
                    c2 = 65535;
                    break;
                case 1545:
                    if (group.equals("09")) {
                        obj = "01";
                        c2 = '\t';
                        break;
                    }
                    obj = "01";
                    c2 = 65535;
                    break;
                case 1567:
                    if (group.equals("10")) {
                        obj = "01";
                        c2 = '\n';
                        break;
                    }
                    obj = "01";
                    c2 = 65535;
                    break;
                default:
                    obj = "01";
                    c2 = 65535;
                    break;
            }
            switch (c2) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    c3 = 2;
                    num = 1;
                    break;
                case 1:
                    c3 = 2;
                    num = 2;
                    break;
                case 2:
                    num = 4;
                    break;
                case 3:
                    num = 8;
                    break;
                case 4:
                    num = 16;
                    break;
                case OffsetKt.Right /* 5 */:
                    num = 32;
                    break;
                case OffsetKt.End /* 6 */:
                    num = 64;
                    break;
                case 7:
                    num = 128;
                    break;
                case '\b':
                    num = 256;
                    break;
                case OffsetKt.Start /* 9 */:
                    num = 512;
                    break;
                case OffsetKt.Left /* 10 */:
                    num = 1024;
                    break;
                default:
                    num = null;
                    break;
            }
            if (num != null) {
                ErrorCode$EnumUnboxingLocalUtility.m757m("Unknown Dolby Vision profile string: ", group, "CodecSpecificDataUtil");
                return null;
            }
            String str4 = split[c3];
            if (str4 != null) {
                switch (str4.hashCode()) {
                    case 1537:
                        if (str4.equals(obj)) {
                            c4 = 0;
                            break;
                        }
                        c4 = 65535;
                        break;
                    case 1538:
                        if (str4.equals("02")) {
                            c4 = 1;
                            break;
                        }
                        c4 = 65535;
                        break;
                    case 1539:
                        if (str4.equals("03")) {
                            c4 = 2;
                            break;
                        }
                        c4 = 65535;
                        break;
                    case 1540:
                        if (str4.equals("04")) {
                            c4 = 3;
                            break;
                        }
                        c4 = 65535;
                        break;
                    case 1541:
                        if (str4.equals("05")) {
                            c4 = 4;
                            break;
                        }
                        c4 = 65535;
                        break;
                    case 1542:
                        if (str4.equals("06")) {
                            c4 = 5;
                            break;
                        }
                        c4 = 65535;
                        break;
                    case 1543:
                        if (str4.equals("07")) {
                            c4 = 6;
                            break;
                        }
                        c4 = 65535;
                        break;
                    case 1544:
                        if (str4.equals("08")) {
                            c4 = 7;
                            break;
                        }
                        c4 = 65535;
                        break;
                    case 1545:
                        if (str4.equals("09")) {
                            c4 = '\b';
                            break;
                        }
                        c4 = 65535;
                        break;
                    case 1567:
                        if (str4.equals("10")) {
                            c4 = '\t';
                            break;
                        }
                        c4 = 65535;
                        break;
                    case 1568:
                        if (str4.equals("11")) {
                            c4 = '\n';
                            break;
                        }
                        c4 = 65535;
                        break;
                    case 1569:
                        if (str4.equals("12")) {
                            c4 = 11;
                            break;
                        }
                        c4 = 65535;
                        break;
                    case 1570:
                        if (str4.equals("13")) {
                            c4 = '\f';
                            break;
                        }
                        c4 = 65535;
                        break;
                    default:
                        c4 = 65535;
                        break;
                }
                switch (c4) {
                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                        num2 = 1;
                        break;
                    case 1:
                        num2 = 2;
                        break;
                    case 2:
                        num2 = 4;
                        break;
                    case 3:
                        num2 = 8;
                        break;
                    case 4:
                        num2 = 16;
                        break;
                    case OffsetKt.Right /* 5 */:
                        num2 = 32;
                        break;
                    case OffsetKt.End /* 6 */:
                        num2 = 64;
                        break;
                    case 7:
                        num2 = 128;
                        break;
                    case '\b':
                        num2 = 256;
                        break;
                    case OffsetKt.Start /* 9 */:
                        num2 = 512;
                        break;
                    case OffsetKt.Left /* 10 */:
                        num2 = 1024;
                        break;
                    case 11:
                        num2 = 2048;
                        break;
                    case '\f':
                        num2 = 4096;
                        break;
                }
                if (num2 != null) {
                    ErrorCode$EnumUnboxingLocalUtility.m757m("Unknown Dolby Vision level string: ", str4, "CodecSpecificDataUtil");
                    return null;
                }
                pair2 = new Pair(num, num2);
            }
            num2 = null;
            if (num2 != null) {
            }
        }
        c3 = 2;
        if (num != null) {
        }
        return pair2;
    }

    public static synchronized List getDecoderInfos(String str, boolean z, boolean z2) {
        synchronized (MediaCodecUtil.class) {
            try {
                CodecKey codecKey = new CodecKey(str, z, z2);
                HashMap hashMap = decoderInfosCache;
                List list = (List) hashMap.get(codecKey);
                if (list != null) {
                    return list;
                }
                ArrayList decoderInfosInternal = getDecoderInfosInternal(codecKey, new RealWeakMemoryCache(z, z2));
                if (z && decoderInfosInternal.isEmpty() && Util.SDK_INT <= 23) {
                    decoderInfosInternal = getDecoderInfosInternal(codecKey, new Lock(26, false));
                    if (!decoderInfosInternal.isEmpty()) {
                        Log.w("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + ((MediaCodecInfo) decoderInfosInternal.get(0)).name);
                    }
                }
                applyWorkarounds(str, decoderInfosInternal);
                ImmutableList copyOf = ImmutableList.copyOf((Collection) decoderInfosInternal);
                hashMap.put(codecKey, copyOf);
                return copyOf;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static ArrayList getDecoderInfosInternal(CodecKey codecKey, MediaCodecListCompat mediaCodecListCompat) {
        String codecMimeType;
        String str;
        String str2;
        int i;
        boolean z;
        MediaCodecInfo.CodecCapabilities capabilitiesForType;
        boolean isFeatureSupported;
        boolean isFeatureRequired;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        String str3;
        CodecKey codecKey2 = codecKey;
        MediaCodecListCompat mediaCodecListCompat2 = mediaCodecListCompat;
        try {
            ArrayList arrayList = new ArrayList();
            String str4 = codecKey2.mimeType;
            int codecCount = mediaCodecListCompat.getCodecCount();
            boolean secureDecodersExplicit = mediaCodecListCompat.secureDecodersExplicit();
            int i2 = 0;
            while (i2 < codecCount) {
                android.media.MediaCodecInfo codecInfoAt = mediaCodecListCompat2.getCodecInfoAt(i2);
                int i3 = Util.SDK_INT;
                if (i3 < 29 || !codecInfoAt.isAlias()) {
                    String name = codecInfoAt.getName();
                    if (isCodecUsableDecoder(codecInfoAt, name, secureDecodersExplicit, str4) && (codecMimeType = getCodecMimeType(codecInfoAt, name, str4)) != null) {
                        try {
                            capabilitiesForType = codecInfoAt.getCapabilitiesForType(codecMimeType);
                            isFeatureSupported = mediaCodecListCompat2.isFeatureSupported("tunneled-playback", codecMimeType, capabilitiesForType);
                            isFeatureRequired = mediaCodecListCompat2.isFeatureRequired("tunneled-playback", capabilitiesForType);
                            z2 = codecKey2.tunneling;
                        } catch (Exception e) {
                            e = e;
                            str = codecMimeType;
                            str2 = name;
                            i = i2;
                            z = secureDecodersExplicit;
                        }
                        if ((z2 || !isFeatureRequired) && (!z2 || isFeatureSupported)) {
                            boolean isFeatureSupported2 = mediaCodecListCompat2.isFeatureSupported("secure-playback", codecMimeType, capabilitiesForType);
                            boolean isFeatureRequired2 = mediaCodecListCompat2.isFeatureRequired("secure-playback", capabilitiesForType);
                            boolean z6 = codecKey2.secure;
                            if ((z6 || !isFeatureRequired2) && (!z6 || isFeatureSupported2)) {
                                if (i3 >= 29) {
                                    z4 = codecInfoAt.isHardwareAccelerated();
                                    z3 = true;
                                } else {
                                    z3 = true;
                                    z4 = !isSoftwareOnly(codecInfoAt, str4);
                                }
                                boolean isSoftwareOnly = isSoftwareOnly(codecInfoAt, str4);
                                if (i3 >= 29) {
                                    z5 = codecInfoAt.isVendor();
                                } else {
                                    String lowerCase = CloseableKt.toLowerCase(codecInfoAt.getName());
                                    z5 = (lowerCase.startsWith("omx.google.") || lowerCase.startsWith("c2.android.") || lowerCase.startsWith("c2.google.")) ? false : z3;
                                }
                                if (!(secureDecodersExplicit && z6 == isFeatureSupported2) && (secureDecodersExplicit || z6)) {
                                    str = codecMimeType;
                                    str3 = name;
                                    i = i2;
                                    z = secureDecodersExplicit;
                                    if (!z && isFeatureSupported2) {
                                        StringBuilder sb = new StringBuilder();
                                        try {
                                            sb.append(str3);
                                            sb.append(".secure");
                                            str2 = str3;
                                        } catch (Exception e2) {
                                            e = e2;
                                            str2 = str3;
                                        }
                                        try {
                                            arrayList.add(MediaCodecInfo.newInstance(sb.toString(), str4, str, capabilitiesForType, z4, isSoftwareOnly, z5, true));
                                            return arrayList;
                                        } catch (Exception e3) {
                                            e = e3;
                                            if (Util.SDK_INT <= 23) {
                                            }
                                            Log.e("MediaCodecUtil", "Failed to query codec " + str2 + " (" + str + ")");
                                            throw e;
                                        }
                                    }
                                    i2 = i + 1;
                                    codecKey2 = codecKey;
                                    mediaCodecListCompat2 = mediaCodecListCompat;
                                    secureDecodersExplicit = z;
                                } else {
                                    str = codecMimeType;
                                    str3 = name;
                                    i = i2;
                                    z = secureDecodersExplicit;
                                    try {
                                        arrayList.add(MediaCodecInfo.newInstance(name, str4, codecMimeType, capabilitiesForType, z4, isSoftwareOnly, z5, false));
                                    } catch (Exception e4) {
                                        e = e4;
                                        str2 = str3;
                                        if (Util.SDK_INT <= 23 || arrayList.isEmpty()) {
                                            Log.e("MediaCodecUtil", "Failed to query codec " + str2 + " (" + str + ")");
                                            throw e;
                                        }
                                        Log.e("MediaCodecUtil", "Skipping codec " + str2 + " (failed to query capabilities)");
                                        i2 = i + 1;
                                        codecKey2 = codecKey;
                                        mediaCodecListCompat2 = mediaCodecListCompat;
                                        secureDecodersExplicit = z;
                                    }
                                    i2 = i + 1;
                                    codecKey2 = codecKey;
                                    mediaCodecListCompat2 = mediaCodecListCompat;
                                    secureDecodersExplicit = z;
                                }
                            }
                        }
                    }
                }
                i = i2;
                z = secureDecodersExplicit;
                i2 = i + 1;
                codecKey2 = codecKey;
                mediaCodecListCompat2 = mediaCodecListCompat;
                secureDecodersExplicit = z;
            }
            return arrayList;
        } catch (Exception e5) {
            throw new DecoderQueryException("Failed to query underlying media codecs", e5);
        }
    }

    public static RegularImmutableList getDecoderInfosSoftMatch(LoudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0 loudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0, Format format, boolean z, boolean z2) {
        List decoderInfos;
        String str = format.sampleMimeType;
        loudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0.getClass();
        List decoderInfos2 = getDecoderInfos(str, z, z2);
        String alternativeCodecMimeType = getAlternativeCodecMimeType(format);
        if (alternativeCodecMimeType == null) {
            decoderInfos = RegularImmutableList.EMPTY;
        } else {
            loudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0.getClass();
            decoderInfos = getDecoderInfos(alternativeCodecMimeType, z, z2);
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.addAll(decoderInfos2);
        builder.addAll(decoderInfos);
        return builder.build();
    }

    public static boolean isCodecUsableDecoder(android.media.MediaCodecInfo mediaCodecInfo, String str, boolean z, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z && str.endsWith(".secure"))) {
            return false;
        }
        int i = Util.SDK_INT;
        if (i < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(Util.MANUFACTURER))) {
            String str3 = Util.DEVICE;
            if (str3.startsWith("zeroflte") || str3.startsWith("zerolte") || str3.startsWith("zenlte") || "SC-05G".equals(str3) || "marinelteatt".equals(str3) || "404SC".equals(str3) || "SC-04G".equals(str3) || "SCV31".equals(str3)) {
                return false;
            }
        }
        return (i <= 23 && "audio/eac3-joc".equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) ? false : true;
    }

    public static boolean isSoftwareOnly(android.media.MediaCodecInfo mediaCodecInfo, String str) {
        if (Util.SDK_INT >= 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        if ("audio".equals(MimeTypes.getTopLevelType(str))) {
            return true;
        }
        String lowerCase = CloseableKt.toLowerCase(mediaCodecInfo.getName());
        if (lowerCase.startsWith("arc.")) {
            return false;
        }
        if (lowerCase.startsWith("omx.google.") || lowerCase.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((lowerCase.startsWith("omx.sec.") && lowerCase.contains(".sw.")) || lowerCase.equals("omx.qcom.video.decoder.hevcswvdec") || lowerCase.startsWith("c2.android.") || lowerCase.startsWith("c2.google.")) {
            return true;
        }
        return (lowerCase.startsWith("omx.") || lowerCase.startsWith("c2.")) ? false : true;
    }
}
