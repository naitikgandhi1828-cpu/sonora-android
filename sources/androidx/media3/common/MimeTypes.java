package androidx.media3.common;

import android.text.TextUtils;
import androidx.compose.material3.FabPlacement;
import androidx.media3.common.util.Util;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.io.CloseableKt;

/* loaded from: classes.dex */
public abstract class MimeTypes {
    public static final ArrayList customMimeTypes = new ArrayList();
    public static final Pattern MP4A_RFC_6381_CODEC_PATTERN = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    /* JADX WARN: Removed duplicated region for block: B:13:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x01fb A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean containsCodecsCorrespondingToMimeType(String str, String str2) {
        String str3;
        FabPlacement objectTypeFromMp4aRFC6381CodecString;
        String str4 = null;
        if (str != null) {
            int i = Util.SDK_INT;
            String[] split = TextUtils.isEmpty(str) ? new String[0] : str.trim().split("(\\s*,\\s*)", -1);
            StringBuilder sb = new StringBuilder();
            for (String str5 : split) {
                if (str5 != null) {
                    String lowerCase = CloseableKt.toLowerCase(str5.trim());
                    if (lowerCase.startsWith("avc1") || lowerCase.startsWith("avc3")) {
                        str3 = "video/avc";
                    } else if (lowerCase.startsWith("hev1") || lowerCase.startsWith("hvc1")) {
                        str3 = "video/hevc";
                    } else if (lowerCase.startsWith("dvav") || lowerCase.startsWith("dva1") || lowerCase.startsWith("dvhe") || lowerCase.startsWith("dvh1")) {
                        str3 = "video/dolby-vision";
                    } else if (lowerCase.startsWith("av01")) {
                        str3 = "video/av01";
                    } else if (lowerCase.startsWith("vp9") || lowerCase.startsWith("vp09")) {
                        str3 = "video/x-vnd.on2.vp9";
                    } else if (lowerCase.startsWith("vp8") || lowerCase.startsWith("vp08")) {
                        str3 = "video/x-vnd.on2.vp8";
                    } else if (lowerCase.startsWith("mp4a")) {
                        str3 = (!lowerCase.startsWith("mp4a.") || (objectTypeFromMp4aRFC6381CodecString = getObjectTypeFromMp4aRFC6381CodecString(lowerCase)) == null) ? null : getMimeTypeFromMp4ObjectType(objectTypeFromMp4aRFC6381CodecString.left);
                        if (str3 == null) {
                            str3 = "audio/mp4a-latm";
                        }
                    } else if (lowerCase.startsWith("mha1")) {
                        str3 = "audio/mha1";
                    } else if (lowerCase.startsWith("mhm1")) {
                        str3 = "audio/mhm1";
                    } else if (lowerCase.startsWith("ac-3") || lowerCase.startsWith("dac3")) {
                        str3 = "audio/ac3";
                    } else if (lowerCase.startsWith("ec-3") || lowerCase.startsWith("dec3")) {
                        str3 = "audio/eac3";
                    } else if (lowerCase.startsWith("ec+3")) {
                        str3 = "audio/eac3-joc";
                    } else if (lowerCase.startsWith("ac-4") || lowerCase.startsWith("dac4")) {
                        str3 = "audio/ac4";
                    } else if (lowerCase.startsWith("dtsc")) {
                        str3 = "audio/vnd.dts";
                    } else if (lowerCase.startsWith("dtse")) {
                        str3 = "audio/vnd.dts.hd;profile=lbr";
                    } else if (lowerCase.startsWith("dtsh") || lowerCase.startsWith("dtsl")) {
                        str3 = "audio/vnd.dts.hd";
                    } else if (lowerCase.startsWith("dtsx")) {
                        str3 = "audio/vnd.dts.uhd;profile=p2";
                    } else if (lowerCase.startsWith("opus")) {
                        str3 = "audio/opus";
                    } else if (lowerCase.startsWith("vorbis")) {
                        str3 = "audio/vorbis";
                    } else if (lowerCase.startsWith("flac")) {
                        str3 = "audio/flac";
                    } else if (lowerCase.startsWith("stpp")) {
                        str3 = "application/ttml+xml";
                    } else if (lowerCase.startsWith("wvtt")) {
                        str3 = "text/vtt";
                    } else if (lowerCase.contains("cea708")) {
                        str3 = "application/cea-708";
                    } else if (lowerCase.contains("eia608") || lowerCase.contains("cea608")) {
                        str3 = "application/cea-608";
                    } else {
                        ArrayList arrayList = customMimeTypes;
                        if (arrayList.size() > 0) {
                            arrayList.get(0).getClass();
                            throw new ClassCastException();
                        }
                    }
                    if (str2.equals(str3)) {
                        if (sb.length() > 0) {
                            sb.append(",");
                        }
                        sb.append(str5);
                    }
                }
                str3 = null;
                if (str2.equals(str3)) {
                }
            }
            if (sb.length() > 0) {
                str4 = sb.toString();
            }
        }
        return str4 != null;
    }

    public static int getEncoding(String str, String str2) {
        FabPlacement objectTypeFromMp4aRFC6381CodecString;
        str.getClass();
        switch (str) {
            case "audio/eac3-joc":
                return 18;
            case "audio/vnd.dts.hd;profile=lbr":
                return 8;
            case "audio/vnd.dts":
                return 7;
            case "audio/mp4a-latm":
                if (str2 == null || (objectTypeFromMp4aRFC6381CodecString = getObjectTypeFromMp4aRFC6381CodecString(str2)) == null) {
                    return 0;
                }
                return objectTypeFromMp4aRFC6381CodecString.getEncoding();
            case "audio/ac3":
                return 5;
            case "audio/ac4":
                return 17;
            case "audio/vnd.dts.uhd;profile=p2":
                return 30;
            case "audio/eac3":
                return 6;
            case "audio/mpeg":
                return 9;
            case "audio/opus":
                return 20;
            case "audio/vnd.dts.hd":
                return 8;
            case "audio/true-hd":
                return 14;
            default:
                return 0;
        }
    }

    public static String getMimeTypeFromMp4ObjectType(int i) {
        if (i == 32) {
            return "video/mp4v-es";
        }
        if (i == 33) {
            return "video/avc";
        }
        if (i == 35) {
            return "video/hevc";
        }
        if (i == 64) {
            return "audio/mp4a-latm";
        }
        if (i == 163) {
            return "video/wvc1";
        }
        if (i == 177) {
            return "video/x-vnd.on2.vp9";
        }
        if (i == 221) {
            return "audio/vorbis";
        }
        if (i == 165) {
            return "audio/ac3";
        }
        if (i == 166) {
            return "audio/eac3";
        }
        switch (i) {
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
                return "video/mpeg2";
            case 102:
            case 103:
            case 104:
                return "audio/mp4a-latm";
            case 105:
            case 107:
                return "audio/mpeg";
            case 106:
                return "video/mpeg";
            case 108:
                return "image/jpeg";
            default:
                switch (i) {
                    case 169:
                    case 172:
                        return "audio/vnd.dts";
                    case 170:
                    case 171:
                        return "audio/vnd.dts.hd";
                    case 173:
                        return "audio/opus";
                    case 174:
                        return "audio/ac4";
                    default:
                        return null;
                }
        }
    }

    public static FabPlacement getObjectTypeFromMp4aRFC6381CodecString(String str) {
        Matcher matcher = MP4A_RFC_6381_CODEC_PATTERN.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String group = matcher.group(1);
        group.getClass();
        String group2 = matcher.group(2);
        try {
            return new FabPlacement(Integer.parseInt(group, 16), group2 != null ? Integer.parseInt(group2) : 0);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static String getTopLevelType(String str) {
        int indexOf;
        if (str == null || (indexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, indexOf);
    }

    public static int getTrackType(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if ("audio".equals(getTopLevelType(str))) {
            return 1;
        }
        if (isVideo(str)) {
            return 2;
        }
        if (isText(str)) {
            return 3;
        }
        if (isImage(str)) {
            return 4;
        }
        if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str)) {
            return 5;
        }
        if ("application/x-camera-motion".equals(str)) {
            return 6;
        }
        ArrayList arrayList = customMimeTypes;
        if (arrayList.size() <= 0) {
            return -1;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    public static boolean isImage(String str) {
        return "image".equals(getTopLevelType(str)) || "application/x-image-uri".equals(str);
    }

    public static boolean isText(String str) {
        return "text".equals(getTopLevelType(str)) || "application/x-media3-cues".equals(str) || "application/cea-608".equals(str) || "application/cea-708".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/x-subrip".equals(str) || "application/ttml+xml".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-rawcc".equals(str) || "application/vobsub".equals(str) || "application/pgs".equals(str) || "application/dvbsubs".equals(str);
    }

    public static boolean isVideo(String str) {
        return "video".equals(getTopLevelType(str));
    }

    public static String normalizeMimeType(String str) {
        String lowerCase;
        if (str == null) {
            return null;
        }
        lowerCase = CloseableKt.toLowerCase(str);
        lowerCase.getClass();
        switch (lowerCase) {
            case "video/x-mvhevc":
                return "video/mv-hevc";
            case "audio/x-flac":
                return "audio/flac";
            case "application/x-mpegurl":
                return "application/x-mpegURL";
            case "audio/x-wav":
                return "audio/wav";
            case "audio/mpeg-l1":
                return "audio/mpeg-L1";
            case "audio/mpeg-l2":
                return "audio/mpeg-L2";
            case "audio/mp3":
                return "audio/mpeg";
            default:
                return lowerCase;
        }
    }
}
