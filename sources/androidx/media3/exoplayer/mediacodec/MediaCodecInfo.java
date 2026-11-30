package androidx.media3.exoplayer.mediacodec;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import androidx.compose.material3.FabPlacement;
import androidx.core.view.WindowCompat;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.extractor.VorbisBitArray;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class MediaCodecInfo {
    public final boolean adaptive;
    public final MediaCodecInfo.CodecCapabilities capabilities;
    public final String codecMimeType;
    public final boolean detachedSurfaceSupported;
    public final boolean hardwareAccelerated;
    public final boolean isVideo;
    public final String mimeType;
    public final String name;
    public final boolean secure;

    public MediaCodecInfo(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4) {
        str.getClass();
        this.name = str;
        this.mimeType = str2;
        this.codecMimeType = str3;
        this.capabilities = codecCapabilities;
        this.hardwareAccelerated = z;
        this.adaptive = z2;
        this.secure = z3;
        this.detachedSurfaceSupported = z4;
        this.isVideo = MimeTypes.isVideo(str2);
    }

    public static boolean areSizeAndRateSupported(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        Point point = new Point(Util.ceilDivide(i, widthAlignment) * widthAlignment, Util.ceilDivide(i2, heightAlignment) * heightAlignment);
        int i3 = point.x;
        int i4 = point.y;
        return (d == -1.0d || d < 1.0d) ? videoCapabilities.isSizeSupported(i3, i4) : videoCapabilities.areSizeAndRateSupported(i3, i4, Math.floor(d));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0026, code lost:
    
        if ("Nexus 10".equals(r3) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if ("OMX.Exynos.AVC.Decoder.secure".equals(r10) == false) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static MediaCodecInfo newInstance(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        if (codecCapabilities != null && codecCapabilities.isFeatureSupported("adaptive-playback")) {
            if (Util.SDK_INT <= 22) {
                String str4 = Util.MODEL;
                if (!"ODROID-XU3".equals(str4)) {
                }
                if (!"OMX.Exynos.AVC.Decoder".equals(str)) {
                }
            }
            z5 = true;
            if (codecCapabilities != null) {
                codecCapabilities.isFeatureSupported("tunneled-playback");
            }
            return new MediaCodecInfo(str, str2, str3, codecCapabilities, z, z5, !z4 || (codecCapabilities != null && codecCapabilities.isFeatureSupported("secure-playback")), Util.SDK_INT < 35 && codecCapabilities != null && codecCapabilities.isFeatureSupported("detached-surface"));
        }
        z5 = false;
        if (codecCapabilities != null) {
        }
        return new MediaCodecInfo(str, str2, str3, codecCapabilities, z, z5, !z4 || (codecCapabilities != null && codecCapabilities.isFeatureSupported("secure-playback")), Util.SDK_INT < 35 && codecCapabilities != null && codecCapabilities.isFeatureSupported("detached-surface"));
    }

    public final DecoderReuseEvaluation canReuseCodec(Format format, Format format2) {
        String str = format.sampleMimeType;
        String str2 = format2.sampleMimeType;
        int i = Util.SDK_INT;
        int i2 = !Objects.equals(str, str2) ? 8 : 0;
        if (this.isVideo) {
            if (format.rotationDegrees != format2.rotationDegrees) {
                i2 |= 1024;
            }
            if (!this.adaptive && (format.width != format2.width || format.height != format2.height)) {
                i2 |= 512;
            }
            ColorInfo colorInfo = format.colorInfo;
            boolean isEquivalentToAssumedSdrDefault = ColorInfo.isEquivalentToAssumedSdrDefault(colorInfo);
            ColorInfo colorInfo2 = format2.colorInfo;
            if ((!isEquivalentToAssumedSdrDefault || !ColorInfo.isEquivalentToAssumedSdrDefault(colorInfo2)) && !Objects.equals(colorInfo, colorInfo2)) {
                i2 |= 2048;
            }
            if (Util.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.name) && !format.initializationDataEquals(format2)) {
                i2 |= 2;
            }
            if (i2 == 0) {
                return new DecoderReuseEvaluation(this.name, format, format2, format.initializationDataEquals(format2) ? 3 : 2, 0);
            }
        } else {
            if (format.channelCount != format2.channelCount) {
                i2 |= 4096;
            }
            if (format.sampleRate != format2.sampleRate) {
                i2 |= 8192;
            }
            if (format.pcmEncoding != format2.pcmEncoding) {
                i2 |= 16384;
            }
            String str3 = this.mimeType;
            if (i2 == 0 && "audio/mp4a-latm".equals(str3)) {
                Pair codecProfileAndLevel = MediaCodecUtil.getCodecProfileAndLevel(format);
                Pair codecProfileAndLevel2 = MediaCodecUtil.getCodecProfileAndLevel(format2);
                if (codecProfileAndLevel != null && codecProfileAndLevel2 != null) {
                    int intValue = ((Integer) codecProfileAndLevel.first).intValue();
                    int intValue2 = ((Integer) codecProfileAndLevel2.first).intValue();
                    if (intValue == 42 && intValue2 == 42) {
                        return new DecoderReuseEvaluation(this.name, format, format2, 3, 0);
                    }
                }
            }
            if (!format.initializationDataEquals(format2)) {
                i2 |= 32;
            }
            if ("audio/opus".equals(str3)) {
                i2 |= 2;
            }
            if (i2 == 0) {
                return new DecoderReuseEvaluation(this.name, format, format2, 1, 0);
            }
        }
        return new DecoderReuseEvaluation(this.name, format, format2, 0, i2);
    }

    public final boolean isCodecProfileAndLevelSupported(Format format, boolean z) {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        Pair pair;
        String str;
        Pair hevcProfileAndLevel;
        int i = 4;
        int i2 = 3;
        Pair codecProfileAndLevel = MediaCodecUtil.getCodecProfileAndLevel(format);
        String str2 = this.codecMimeType;
        int i3 = 1;
        String str3 = format.sampleMimeType;
        if (str3 != null && str3.equals("video/mv-hevc")) {
            String normalizeMimeType = MimeTypes.normalizeMimeType(str2);
            if (normalizeMimeType.equals("video/mv-hevc")) {
                return true;
            }
            if (normalizeMimeType.equals("video/hevc")) {
                List list = format.initializationData;
                int i4 = 0;
                loop0: while (true) {
                    if (i4 >= list.size()) {
                        pair = null;
                        str = null;
                        break;
                    }
                    byte[] bArr = (byte[]) list.get(i4);
                    int length = bArr.length;
                    if (length > i2) {
                        boolean[] zArr = new boolean[i2];
                        ImmutableList.Builder builder = ImmutableList.builder();
                        int i5 = 0;
                        while (i5 < bArr.length) {
                            int findNalUnit = NalUnitUtil.findNalUnit(bArr, i5, bArr.length, zArr);
                            if (findNalUnit != bArr.length) {
                                builder.add(Integer.valueOf(findNalUnit));
                            }
                            i5 = findNalUnit + 3;
                        }
                        RegularImmutableList build = builder.build();
                        int i6 = 0;
                        while (i6 < build.size()) {
                            if (((Integer) build.get(i6)).intValue() + i2 < length) {
                                VorbisBitArray vorbisBitArray = new VorbisBitArray(bArr, ((Integer) build.get(i6)).intValue() + i2, length);
                                FabPlacement parseH265NalHeader = NalUnitUtil.parseH265NalHeader(vorbisBitArray);
                                if (parseH265NalHeader.left == 33 && parseH265NalHeader.height == 0) {
                                    vorbisBitArray.skipBits(4);
                                    int readBits = vorbisBitArray.readBits(3);
                                    vorbisBitArray.skipBit();
                                    pair = null;
                                    NalUnitUtil.H265ProfileTierLevel parseH265ProfileTierLevel = NalUnitUtil.parseH265ProfileTierLevel(vorbisBitArray, true, readBits, null);
                                    str = CodecSpecificDataUtil.buildHevcCodecString(parseH265ProfileTierLevel.generalProfileSpace, parseH265ProfileTierLevel.generalTierFlag, parseH265ProfileTierLevel.generalProfileIdc, parseH265ProfileTierLevel.generalProfileCompatibilityFlags, parseH265ProfileTierLevel.constraintBytes, parseH265ProfileTierLevel.generalLevelIdc);
                                    break loop0;
                                }
                                i2 = 3;
                            }
                            i6++;
                            i3 = 1;
                        }
                    }
                    int i7 = i3;
                    i4 += i7;
                    i3 = i7;
                }
                if (str == null) {
                    hevcProfileAndLevel = pair;
                } else {
                    String trim = str.trim();
                    int i8 = Util.SDK_INT;
                    hevcProfileAndLevel = CodecSpecificDataUtil.getHevcProfileAndLevel(str, trim.split("\\.", -1), format.colorInfo);
                }
                codecProfileAndLevel = hevcProfileAndLevel;
            }
        }
        if (codecProfileAndLevel == null) {
            return true;
        }
        int intValue = ((Integer) codecProfileAndLevel.first).intValue();
        int intValue2 = ((Integer) codecProfileAndLevel.second).intValue();
        boolean equals = "video/dolby-vision".equals(str3);
        String str4 = this.mimeType;
        if (equals) {
            if ("video/avc".equals(str4)) {
                intValue = 8;
            } else if ("video/hevc".equals(str4)) {
                intValue = 2;
            }
            intValue2 = 0;
        }
        if (!this.isVideo && intValue != 42) {
            return true;
        }
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.capabilities;
        if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
        }
        if (Util.SDK_INT <= 23 && "video/x-vnd.on2.vp9".equals(str4) && codecProfileLevelArr.length == 0) {
            int intValue3 = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : videoCapabilities.getBitrateRange().getUpper().intValue();
            if (intValue3 >= 180000000) {
                i = 1024;
            } else if (intValue3 >= 120000000) {
                i = 512;
            } else if (intValue3 >= 60000000) {
                i = 256;
            } else if (intValue3 >= 30000000) {
                i = 128;
            } else if (intValue3 >= 18000000) {
                i = 64;
            } else if (intValue3 >= 12000000) {
                i = 32;
            } else if (intValue3 >= 7200000) {
                i = 16;
            } else if (intValue3 >= 3600000) {
                i = 8;
            } else if (intValue3 < 1800000) {
                i = intValue3 >= 800000 ? 2 : 1;
            }
            MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
            codecProfileLevel.profile = 1;
            codecProfileLevel.level = i;
            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel2 : codecProfileLevelArr) {
            if (codecProfileLevel2.profile == intValue && (codecProfileLevel2.level >= intValue2 || !z)) {
                if (!"video/hevc".equals(str4) || 2 != intValue) {
                    return true;
                }
                String str5 = Util.DEVICE;
                if (!"sailfish".equals(str5) && !"marlin".equals(str5)) {
                    return true;
                }
            }
        }
        logNoSupport("codec.profileLevel, " + format.codecs + ", " + str2);
        return false;
    }

    public final boolean isFormatSupported(Format format) {
        int i;
        String str = format.sampleMimeType;
        String str2 = this.mimeType;
        if (!(str2.equals(str) || str2.equals(MediaCodecUtil.getAlternativeCodecMimeType(format))) || !isCodecProfileAndLevelSupported(format, true)) {
            return false;
        }
        if (this.isVideo) {
            int i2 = format.width;
            if (i2 <= 0 || (i = format.height) <= 0) {
                return true;
            }
            return isVideoSizeAndRateSupportedV21(format.frameRate, i2, i);
        }
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.capabilities;
        int i3 = format.sampleRate;
        if (i3 != -1) {
            if (codecCapabilities == null) {
                logNoSupport("sampleRate.caps");
            } else {
                MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities == null) {
                    logNoSupport("sampleRate.aCaps");
                } else if (!audioCapabilities.isSampleRateSupported(i3)) {
                    logNoSupport("sampleRate.support, " + i3);
                }
            }
            return false;
        }
        int i4 = format.channelCount;
        if (i4 == -1) {
            return true;
        }
        if (codecCapabilities == null) {
            logNoSupport("channelCount.caps");
        } else {
            MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities.getAudioCapabilities();
            if (audioCapabilities2 == null) {
                logNoSupport("channelCount.aCaps");
            } else {
                int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
                if (maxInputChannelCount <= 1 && ((Util.SDK_INT < 26 || maxInputChannelCount <= 0) && !"audio/mpeg".equals(str2) && !"audio/3gpp".equals(str2) && !"audio/amr-wb".equals(str2) && !"audio/mp4a-latm".equals(str2) && !"audio/vorbis".equals(str2) && !"audio/opus".equals(str2) && !"audio/raw".equals(str2) && !"audio/flac".equals(str2) && !"audio/g711-alaw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/gsm".equals(str2))) {
                    int i5 = "audio/ac3".equals(str2) ? 6 : "audio/eac3".equals(str2) ? 16 : 30;
                    Log.w("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + this.name + ", [" + maxInputChannelCount + " to " + i5 + "]");
                    maxInputChannelCount = i5;
                }
                if (maxInputChannelCount >= i4) {
                    return true;
                }
                logNoSupport("channelCount.support, " + i4);
            }
        }
        return false;
    }

    public final boolean isSeamlessAdaptationSupported(Format format) {
        if (this.isVideo) {
            return this.adaptive;
        }
        Pair codecProfileAndLevel = MediaCodecUtil.getCodecProfileAndLevel(format);
        return codecProfileAndLevel != null && ((Integer) codecProfileAndLevel.first).intValue() == 42;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0084, code lost:
    
        if (r2 == false) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0089 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean isVideoSizeAndRateSupportedV21(double d, int i, int i2) {
        char c;
        Boolean bool;
        List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints;
        boolean z;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.capabilities;
        if (codecCapabilities == null) {
            logNoSupport("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            logNoSupport("sizeAndRate.vCaps");
            return false;
        }
        int i3 = Util.SDK_INT;
        if (i3 >= 29) {
            if (i3 >= 29 && (((bool = WindowCompat.shouldIgnorePerformancePoints) == null || !bool.booleanValue()) && (supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty())) {
                MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint = new MediaCodecInfo.VideoCapabilities.PerformancePoint(i, i2, (int) d);
                int i4 = 0;
                while (true) {
                    if (i4 >= supportedPerformancePoints.size()) {
                        c = 1;
                        break;
                    }
                    if (supportedPerformancePoints.get(i4).covers(performancePoint)) {
                        c = 2;
                        break;
                    }
                    i4++;
                }
                if (c == 1 && WindowCompat.shouldIgnorePerformancePoints == null) {
                    if (i3 < 35) {
                        int evaluateH264RequiredSupport = FragmentManager$FragmentIntentSenderContract.evaluateH264RequiredSupport(false);
                        int evaluateH264RequiredSupport2 = FragmentManager$FragmentIntentSenderContract.evaluateH264RequiredSupport(true);
                        if (evaluateH264RequiredSupport == 0 || (evaluateH264RequiredSupport2 != 0 ? evaluateH264RequiredSupport != 2 || evaluateH264RequiredSupport2 != 2 : evaluateH264RequiredSupport != 2)) {
                            z = true;
                            WindowCompat.shouldIgnorePerformancePoints = Boolean.valueOf(z);
                        }
                    }
                    z = false;
                    WindowCompat.shouldIgnorePerformancePoints = Boolean.valueOf(z);
                }
                if (c != 2) {
                    return true;
                }
                if (c == 1) {
                    logNoSupport("sizeAndRate.cover, " + i + "x" + i2 + "@" + d);
                    return false;
                }
            }
            c = 0;
            if (c != 2) {
            }
        }
        if (!areSizeAndRateSupported(videoCapabilities, i, i2, d)) {
            if (i < i2) {
                String str = this.name;
                if ((!"OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(Util.DEVICE)) && areSizeAndRateSupported(videoCapabilities, i2, i, d)) {
                    Log.d("MediaCodecInfo", "AssumedSupport [" + ("sizeAndRate.rotated, " + i + "x" + i2 + "@" + d) + "] [" + str + ", " + this.mimeType + "] [" + Util.DEVICE_DEBUG_INFO + "]");
                }
            }
            logNoSupport("sizeAndRate.support, " + i + "x" + i2 + "@" + d);
            return false;
        }
        return true;
    }

    public final void logNoSupport(String str) {
        Log.d("MediaCodecInfo", "NoSupport [" + str + "] [" + this.name + ", " + this.mimeType + "] [" + Util.DEVICE_DEBUG_INFO + "]");
    }

    public final String toString() {
        return this.name;
    }
}
