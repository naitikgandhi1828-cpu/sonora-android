package androidx.media3.common;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import com.google.common.collect.RegularImmutableList;
import com.google.common.math.DoubleMath;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;

/* loaded from: classes.dex */
public final class Format {
    public final int accessibilityChannel;
    public final int auxiliaryTrackType;
    public final int averageBitrate;
    public final int bitrate;
    public final int channelCount;
    public final String codecs;
    public final ColorInfo colorInfo;
    public final String containerMimeType;
    public final int cryptoType;
    public final int cueReplacementBehavior;
    public final DrmInitData drmInitData;
    public final int encoderDelay;
    public final int encoderPadding;
    public final float frameRate;
    public final boolean hasPrerollSamples;
    public int hashCode;
    public final int height;
    public final String id;
    public final List initializationData;
    public final String label;
    public final ImmutableList labels;
    public final String language;
    public final int maxInputSize;
    public final int maxNumReorderSamples;
    public final Metadata metadata;
    public final int pcmEncoding;
    public final int peakBitrate;
    public final float pixelWidthHeightRatio;
    public final byte[] projectionData;
    public final int roleFlags;
    public final int rotationDegrees;
    public final String sampleMimeType;
    public final int sampleRate;
    public final int selectionFlags;
    public final int stereoMode;
    public final long subsampleOffsetUs;
    public final int tileCountHorizontal;
    public final int tileCountVertical;
    public final int width;
    public static final Format DEFAULT = new Format(new Builder());
    public static final String FIELD_ID = Integer.toString(0, 36);
    public static final String FIELD_LABEL = Integer.toString(1, 36);
    public static final String FIELD_LANGUAGE = Integer.toString(2, 36);
    public static final String FIELD_SELECTION_FLAGS = Integer.toString(3, 36);
    public static final String FIELD_ROLE_FLAGS = Integer.toString(4, 36);
    public static final String FIELD_AVERAGE_BITRATE = Integer.toString(5, 36);
    public static final String FIELD_PEAK_BITRATE = Integer.toString(6, 36);
    public static final String FIELD_CODECS = Integer.toString(7, 36);
    public static final String FIELD_METADATA = Integer.toString(8, 36);
    public static final String FIELD_CONTAINER_MIME_TYPE = Integer.toString(9, 36);
    public static final String FIELD_SAMPLE_MIME_TYPE = Integer.toString(10, 36);
    public static final String FIELD_MAX_INPUT_SIZE = Integer.toString(11, 36);
    public static final String FIELD_INITIALIZATION_DATA = Integer.toString(12, 36);
    public static final String FIELD_DRM_INIT_DATA = Integer.toString(13, 36);
    public static final String FIELD_SUBSAMPLE_OFFSET_US = Integer.toString(14, 36);
    public static final String FIELD_WIDTH = Integer.toString(15, 36);
    public static final String FIELD_HEIGHT = Integer.toString(16, 36);
    public static final String FIELD_FRAME_RATE = Integer.toString(17, 36);
    public static final String FIELD_ROTATION_DEGREES = Integer.toString(18, 36);
    public static final String FIELD_PIXEL_WIDTH_HEIGHT_RATIO = Integer.toString(19, 36);
    public static final String FIELD_PROJECTION_DATA = Integer.toString(20, 36);
    public static final String FIELD_STEREO_MODE = Integer.toString(21, 36);
    public static final String FIELD_COLOR_INFO = Integer.toString(22, 36);
    public static final String FIELD_CHANNEL_COUNT = Integer.toString(23, 36);
    public static final String FIELD_SAMPLE_RATE = Integer.toString(24, 36);
    public static final String FIELD_PCM_ENCODING = Integer.toString(25, 36);
    public static final String FIELD_ENCODER_DELAY = Integer.toString(26, 36);
    public static final String FIELD_ENCODER_PADDING = Integer.toString(27, 36);
    public static final String FIELD_ACCESSIBILITY_CHANNEL = Integer.toString(28, 36);
    public static final String FIELD_CRYPTO_TYPE = Integer.toString(29, 36);
    public static final String FIELD_TILE_COUNT_HORIZONTAL = Integer.toString(30, 36);
    public static final String FIELD_TILE_COUNT_VERTICAL = Integer.toString(31, 36);
    public static final String FIELD_LABELS = Integer.toString(32, 36);
    public static final String FIELD_AUXILIARY_TRACK_TYPE = Integer.toString(33, 36);

    public final class Builder {
        public int accessibilityChannel;
        public int auxiliaryTrackType;
        public int averageBitrate;
        public int channelCount;
        public String codecs;
        public ColorInfo colorInfo;
        public String containerMimeType;
        public int cryptoType;
        public int cueReplacementBehavior;
        public DrmInitData drmInitData;
        public int encoderDelay;
        public int encoderPadding;
        public float frameRate;
        public boolean hasPrerollSamples;
        public int height;
        public String id;
        public List initializationData;
        public String label;
        public ImmutableList labels;
        public String language;
        public int maxInputSize;
        public int maxNumReorderSamples;
        public Metadata metadata;
        public int pcmEncoding;
        public int peakBitrate;
        public float pixelWidthHeightRatio;
        public byte[] projectionData;
        public int roleFlags;
        public int rotationDegrees;
        public String sampleMimeType;
        public int sampleRate;
        public int selectionFlags;
        public int stereoMode;
        public long subsampleOffsetUs;
        public int tileCountHorizontal;
        public int tileCountVertical;
        public int width;

        public Builder() {
            ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
            this.labels = RegularImmutableList.EMPTY;
            this.averageBitrate = -1;
            this.peakBitrate = -1;
            this.maxInputSize = -1;
            this.maxNumReorderSamples = -1;
            this.subsampleOffsetUs = Long.MAX_VALUE;
            this.width = -1;
            this.height = -1;
            this.frameRate = -1.0f;
            this.pixelWidthHeightRatio = 1.0f;
            this.stereoMode = -1;
            this.channelCount = -1;
            this.sampleRate = -1;
            this.pcmEncoding = -1;
            this.accessibilityChannel = -1;
            this.cueReplacementBehavior = 1;
            this.tileCountHorizontal = -1;
            this.tileCountVertical = -1;
            this.cryptoType = 0;
            this.auxiliaryTrackType = 0;
        }
    }

    public Format(Builder builder) {
        boolean z;
        String str;
        this.id = builder.id;
        String normalizeLanguageCode = Util.normalizeLanguageCode(builder.language);
        this.language = normalizeLanguageCode;
        if (builder.labels.isEmpty() && builder.label != null) {
            this.labels = ImmutableList.of((Object) new Label(normalizeLanguageCode, builder.label));
            this.label = builder.label;
        } else if (builder.labels.isEmpty() || builder.label != null) {
            if (!builder.labels.isEmpty() || builder.label != null) {
                for (int i = 0; i < builder.labels.size(); i++) {
                    if (!((Label) builder.labels.get(i)).value.equals(builder.label)) {
                    }
                }
                z = false;
                Log.checkState(z);
                this.labels = builder.labels;
                this.label = builder.label;
            }
            z = true;
            Log.checkState(z);
            this.labels = builder.labels;
            this.label = builder.label;
        } else {
            ImmutableList immutableList = builder.labels;
            this.labels = immutableList;
            Iterator it = immutableList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = ((Label) immutableList.get(0)).value;
                    break;
                }
                Label label = (Label) it.next();
                if (TextUtils.equals(label.language, normalizeLanguageCode)) {
                    str = label.value;
                    break;
                }
            }
            this.label = str;
        }
        this.selectionFlags = builder.selectionFlags;
        Log.checkState("Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set", builder.auxiliaryTrackType == 0 || (builder.roleFlags & 32768) != 0);
        this.roleFlags = builder.roleFlags;
        this.auxiliaryTrackType = builder.auxiliaryTrackType;
        int i2 = builder.averageBitrate;
        this.averageBitrate = i2;
        int i3 = builder.peakBitrate;
        this.peakBitrate = i3;
        this.bitrate = i3 != -1 ? i3 : i2;
        this.codecs = builder.codecs;
        this.metadata = builder.metadata;
        this.containerMimeType = builder.containerMimeType;
        this.sampleMimeType = builder.sampleMimeType;
        this.maxInputSize = builder.maxInputSize;
        this.maxNumReorderSamples = builder.maxNumReorderSamples;
        List list = builder.initializationData;
        this.initializationData = list == null ? Collections.emptyList() : list;
        DrmInitData drmInitData = builder.drmInitData;
        this.drmInitData = drmInitData;
        this.subsampleOffsetUs = builder.subsampleOffsetUs;
        this.hasPrerollSamples = builder.hasPrerollSamples;
        this.width = builder.width;
        this.height = builder.height;
        this.frameRate = builder.frameRate;
        int i4 = builder.rotationDegrees;
        this.rotationDegrees = i4 == -1 ? 0 : i4;
        float f = builder.pixelWidthHeightRatio;
        this.pixelWidthHeightRatio = f == -1.0f ? 1.0f : f;
        this.projectionData = builder.projectionData;
        this.stereoMode = builder.stereoMode;
        this.colorInfo = builder.colorInfo;
        this.channelCount = builder.channelCount;
        this.sampleRate = builder.sampleRate;
        this.pcmEncoding = builder.pcmEncoding;
        int i5 = builder.encoderDelay;
        this.encoderDelay = i5 == -1 ? 0 : i5;
        int i6 = builder.encoderPadding;
        this.encoderPadding = i6 != -1 ? i6 : 0;
        this.accessibilityChannel = builder.accessibilityChannel;
        this.cueReplacementBehavior = builder.cueReplacementBehavior;
        this.tileCountHorizontal = builder.tileCountHorizontal;
        this.tileCountVertical = builder.tileCountVertical;
        int i7 = builder.cryptoType;
        if (i7 != 0 || drmInitData == null) {
            this.cryptoType = i7;
        } else {
            this.cryptoType = 1;
        }
    }

    public static String toLogString(Format format) {
        String str;
        String str2;
        int i;
        if (format == null) {
            return "null";
        }
        Joiner joiner = new Joiner(String.valueOf(','));
        StringBuilder sb = new StringBuilder();
        sb.append("id=");
        sb.append(format.id);
        sb.append(", mimeType=");
        sb.append(format.sampleMimeType);
        String str3 = format.containerMimeType;
        if (str3 != null) {
            sb.append(", container=");
            sb.append(str3);
        }
        int i2 = format.bitrate;
        if (i2 != -1) {
            sb.append(", bitrate=");
            sb.append(i2);
        }
        String str4 = format.codecs;
        if (str4 != null) {
            sb.append(", codecs=");
            sb.append(str4);
        }
        DrmInitData drmInitData = format.drmInitData;
        if (drmInitData != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (int i3 = 0; i3 < drmInitData.schemeDataCount; i3++) {
                UUID uuid = drmInitData.schemeDatas[i3].uuid;
                if (uuid.equals(C.COMMON_PSSH_UUID)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(C.CLEARKEY_UUID)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(C.PLAYREADY_UUID)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(C.WIDEVINE_UUID)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(C.UUID_NIL)) {
                    linkedHashSet.add("universal");
                } else {
                    linkedHashSet.add("unknown (" + uuid + ")");
                }
            }
            sb.append(", drm=[");
            joiner.appendTo(sb, linkedHashSet.iterator());
            sb.append(']');
        }
        int i4 = format.width;
        if (i4 != -1 && (i = format.height) != -1) {
            sb.append(", res=");
            sb.append(i4);
            sb.append("x");
            sb.append(i);
        }
        float f = format.pixelWidthHeightRatio;
        double d = f;
        int i5 = DoubleMath.$r8$clinit;
        if (Math.copySign(d - 1.0d, 1.0d) > 0.001d && d != 1.0d && (!Double.isNaN(d) || !Double.isNaN(1.0d))) {
            sb.append(", par=");
            Object[] objArr = {Float.valueOf(f)};
            int i6 = Util.SDK_INT;
            sb.append(String.format(Locale.US, "%.3f", objArr));
        }
        ColorInfo colorInfo = format.colorInfo;
        if (colorInfo != null) {
            int i7 = colorInfo.chromaBitdepth;
            int i8 = colorInfo.lumaBitdepth;
            if ((i8 != -1 && i7 != -1) || colorInfo.isDataSpaceValid()) {
                sb.append(", color=");
                if (colorInfo.isDataSpaceValid()) {
                    String colorSpaceToString = ColorInfo.colorSpaceToString(colorInfo.colorSpace);
                    String colorRangeToString = ColorInfo.colorRangeToString(colorInfo.colorRange);
                    String colorTransferToString = ColorInfo.colorTransferToString(colorInfo.colorTransfer);
                    int i9 = Util.SDK_INT;
                    Locale locale = Locale.US;
                    str2 = colorSpaceToString + "/" + colorRangeToString + "/" + colorTransferToString;
                } else {
                    str2 = "NA/NA/NA";
                }
                sb.append(str2 + "/" + ((i8 == -1 || i7 == -1) ? "NA/NA" : i8 + "/" + i7));
            }
        }
        float f2 = format.frameRate;
        if (f2 != -1.0f) {
            sb.append(", fps=");
            sb.append(f2);
        }
        int i10 = format.channelCount;
        if (i10 != -1) {
            sb.append(", channels=");
            sb.append(i10);
        }
        int i11 = format.sampleRate;
        if (i11 != -1) {
            sb.append(", sample_rate=");
            sb.append(i11);
        }
        String str5 = format.language;
        if (str5 != null) {
            sb.append(", language=");
            sb.append(str5);
        }
        ImmutableList immutableList = format.labels;
        if (!immutableList.isEmpty()) {
            sb.append(", labels=[");
            joiner.appendTo(sb, Maps.transform(new ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0(9), immutableList).iterator());
            sb.append("]");
        }
        int i12 = format.selectionFlags;
        if (i12 != 0) {
            sb.append(", selectionFlags=[");
            int i13 = Util.SDK_INT;
            ArrayList arrayList = new ArrayList();
            if ((i12 & 4) != 0) {
                arrayList.add("auto");
            }
            if ((i12 & 1) != 0) {
                arrayList.add("default");
            }
            if ((i12 & 2) != 0) {
                arrayList.add("forced");
            }
            joiner.appendTo(sb, arrayList.iterator());
            sb.append("]");
        }
        int i14 = format.roleFlags;
        if (i14 != 0) {
            sb.append(", roleFlags=[");
            int i15 = Util.SDK_INT;
            ArrayList arrayList2 = new ArrayList();
            if ((i14 & 1) != 0) {
                arrayList2.add("main");
            }
            if ((i14 & 2) != 0) {
                arrayList2.add("alt");
            }
            if ((i14 & 4) != 0) {
                arrayList2.add("supplementary");
            }
            if ((i14 & 8) != 0) {
                arrayList2.add("commentary");
            }
            if ((i14 & 16) != 0) {
                arrayList2.add("dub");
            }
            if ((i14 & 32) != 0) {
                arrayList2.add("emergency");
            }
            if ((i14 & 64) != 0) {
                arrayList2.add("caption");
            }
            if ((i14 & 128) != 0) {
                arrayList2.add("subtitle");
            }
            if ((i14 & 256) != 0) {
                arrayList2.add("sign");
            }
            if ((i14 & 512) != 0) {
                arrayList2.add("describes-video");
            }
            if ((i14 & 1024) != 0) {
                arrayList2.add("describes-music");
            }
            if ((i14 & 2048) != 0) {
                arrayList2.add("enhanced-intelligibility");
            }
            if ((i14 & 4096) != 0) {
                arrayList2.add("transcribes-dialog");
            }
            if ((i14 & 8192) != 0) {
                arrayList2.add("easy-read");
            }
            if ((i14 & 16384) != 0) {
                arrayList2.add("trick-play");
            }
            if ((i14 & 32768) != 0) {
                arrayList2.add("auxiliary");
            }
            joiner.appendTo(sb, arrayList2.iterator());
            sb.append("]");
        }
        if ((i14 & 32768) != 0) {
            sb.append(", auxiliaryTrackType=");
            int i16 = Util.SDK_INT;
            int i17 = format.auxiliaryTrackType;
            if (i17 == 0) {
                str = "undefined";
            } else if (i17 == 1) {
                str = "original";
            } else if (i17 == 2) {
                str = "depth-linear";
            } else if (i17 == 3) {
                str = "depth-inverse";
            } else {
                if (i17 != 4) {
                    throw new IllegalStateException("Unsupported auxiliary track type");
                }
                str = "depth metadata";
            }
            sb.append(str);
        }
        return sb.toString();
    }

    public final Builder buildUpon() {
        Builder builder = new Builder();
        builder.id = this.id;
        builder.label = this.label;
        builder.labels = this.labels;
        builder.language = this.language;
        builder.selectionFlags = this.selectionFlags;
        builder.roleFlags = this.roleFlags;
        builder.averageBitrate = this.averageBitrate;
        builder.peakBitrate = this.peakBitrate;
        builder.codecs = this.codecs;
        builder.metadata = this.metadata;
        builder.containerMimeType = this.containerMimeType;
        builder.sampleMimeType = this.sampleMimeType;
        builder.maxInputSize = this.maxInputSize;
        builder.maxNumReorderSamples = this.maxNumReorderSamples;
        builder.initializationData = this.initializationData;
        builder.drmInitData = this.drmInitData;
        builder.subsampleOffsetUs = this.subsampleOffsetUs;
        builder.hasPrerollSamples = this.hasPrerollSamples;
        builder.width = this.width;
        builder.height = this.height;
        builder.frameRate = this.frameRate;
        builder.rotationDegrees = this.rotationDegrees;
        builder.pixelWidthHeightRatio = this.pixelWidthHeightRatio;
        builder.projectionData = this.projectionData;
        builder.stereoMode = this.stereoMode;
        builder.colorInfo = this.colorInfo;
        builder.channelCount = this.channelCount;
        builder.sampleRate = this.sampleRate;
        builder.pcmEncoding = this.pcmEncoding;
        builder.encoderDelay = this.encoderDelay;
        builder.encoderPadding = this.encoderPadding;
        builder.accessibilityChannel = this.accessibilityChannel;
        builder.cueReplacementBehavior = this.cueReplacementBehavior;
        builder.tileCountHorizontal = this.tileCountHorizontal;
        builder.tileCountVertical = this.tileCountVertical;
        builder.cryptoType = this.cryptoType;
        return builder;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj == null || Format.class != obj.getClass()) {
            return false;
        }
        Format format = (Format) obj;
        int i2 = this.hashCode;
        if (i2 == 0 || (i = format.hashCode) == 0 || i2 == i) {
            return this.selectionFlags == format.selectionFlags && this.roleFlags == format.roleFlags && this.auxiliaryTrackType == format.auxiliaryTrackType && this.averageBitrate == format.averageBitrate && this.peakBitrate == format.peakBitrate && this.maxInputSize == format.maxInputSize && this.subsampleOffsetUs == format.subsampleOffsetUs && this.width == format.width && this.height == format.height && this.rotationDegrees == format.rotationDegrees && this.stereoMode == format.stereoMode && this.channelCount == format.channelCount && this.sampleRate == format.sampleRate && this.pcmEncoding == format.pcmEncoding && this.encoderDelay == format.encoderDelay && this.encoderPadding == format.encoderPadding && this.accessibilityChannel == format.accessibilityChannel && this.tileCountHorizontal == format.tileCountHorizontal && this.tileCountVertical == format.tileCountVertical && this.cryptoType == format.cryptoType && Float.compare(this.frameRate, format.frameRate) == 0 && Float.compare(this.pixelWidthHeightRatio, format.pixelWidthHeightRatio) == 0 && Objects.equals(this.id, format.id) && Objects.equals(this.label, format.label) && this.labels.equals(format.labels) && Objects.equals(this.codecs, format.codecs) && Objects.equals(this.containerMimeType, format.containerMimeType) && Objects.equals(this.sampleMimeType, format.sampleMimeType) && Objects.equals(this.language, format.language) && Arrays.equals(this.projectionData, format.projectionData) && Objects.equals(this.metadata, format.metadata) && Objects.equals(this.colorInfo, format.colorInfo) && Objects.equals(this.drmInitData, format.drmInitData) && initializationDataEquals(format);
        }
        return false;
    }

    public final int getPixelCount() {
        int i;
        int i2 = this.width;
        if (i2 == -1 || (i = this.height) == -1) {
            return -1;
        }
        return i2 * i;
    }

    public final int hashCode() {
        if (this.hashCode == 0) {
            String str = this.id;
            int hashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.label;
            int hashCode2 = (this.labels.hashCode() + ((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
            String str3 = this.language;
            int hashCode3 = (((((((((((hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.selectionFlags) * 31) + this.roleFlags) * 31) + this.auxiliaryTrackType) * 31) + this.averageBitrate) * 31) + this.peakBitrate) * 31;
            String str4 = this.codecs;
            int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Metadata metadata = this.metadata;
            int hashCode5 = (hashCode4 + (metadata == null ? 0 : metadata.hashCode())) * 961;
            String str5 = this.containerMimeType;
            int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.sampleMimeType;
            this.hashCode = ((((((((((((((((((((Float.floatToIntBits(this.pixelWidthHeightRatio) + ((((Float.floatToIntBits(this.frameRate) + ((((((((((hashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.maxInputSize) * 31) + ((int) this.subsampleOffsetUs)) * 31) + this.width) * 31) + this.height) * 31)) * 31) + this.rotationDegrees) * 31)) * 31) + this.stereoMode) * 31) + this.channelCount) * 31) + this.sampleRate) * 31) + this.pcmEncoding) * 31) + this.encoderDelay) * 31) + this.encoderPadding) * 31) + this.accessibilityChannel) * 31) + this.tileCountHorizontal) * 31) + this.tileCountVertical) * 31) + this.cryptoType;
        }
        return this.hashCode;
    }

    public final boolean initializationDataEquals(Format format) {
        List list = this.initializationData;
        if (list.size() != format.initializationData.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) format.initializationData.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final Bundle toBundle(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putString(FIELD_ID, this.id);
        bundle.putString(FIELD_LABEL, this.label);
        ImmutableList<Label> immutableList = this.labels;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(immutableList.size());
        for (Label label : immutableList) {
            label.getClass();
            Bundle bundle2 = new Bundle();
            String str = label.language;
            if (str != null) {
                bundle2.putString(Label.FIELD_LANGUAGE_INDEX, str);
            }
            bundle2.putString(Label.FIELD_VALUE_INDEX, label.value);
            arrayList.add(bundle2);
        }
        bundle.putParcelableArrayList(FIELD_LABELS, arrayList);
        bundle.putString(FIELD_LANGUAGE, this.language);
        bundle.putInt(FIELD_SELECTION_FLAGS, this.selectionFlags);
        bundle.putInt(FIELD_ROLE_FLAGS, this.roleFlags);
        int i = DEFAULT.auxiliaryTrackType;
        int i2 = this.auxiliaryTrackType;
        if (i2 != i) {
            bundle.putInt(FIELD_AUXILIARY_TRACK_TYPE, i2);
        }
        bundle.putInt(FIELD_AVERAGE_BITRATE, this.averageBitrate);
        bundle.putInt(FIELD_PEAK_BITRATE, this.peakBitrate);
        bundle.putString(FIELD_CODECS, this.codecs);
        if (!z) {
            bundle.putParcelable(FIELD_METADATA, this.metadata);
        }
        bundle.putString(FIELD_CONTAINER_MIME_TYPE, this.containerMimeType);
        bundle.putString(FIELD_SAMPLE_MIME_TYPE, this.sampleMimeType);
        bundle.putInt(FIELD_MAX_INPUT_SIZE, this.maxInputSize);
        int i3 = 0;
        while (true) {
            List list = this.initializationData;
            if (i3 >= list.size()) {
                break;
            }
            bundle.putByteArray(FIELD_INITIALIZATION_DATA + "_" + Integer.toString(i3, 36), (byte[]) list.get(i3));
            i3++;
        }
        bundle.putParcelable(FIELD_DRM_INIT_DATA, this.drmInitData);
        bundle.putLong(FIELD_SUBSAMPLE_OFFSET_US, this.subsampleOffsetUs);
        bundle.putInt(FIELD_WIDTH, this.width);
        bundle.putInt(FIELD_HEIGHT, this.height);
        bundle.putFloat(FIELD_FRAME_RATE, this.frameRate);
        bundle.putInt(FIELD_ROTATION_DEGREES, this.rotationDegrees);
        bundle.putFloat(FIELD_PIXEL_WIDTH_HEIGHT_RATIO, this.pixelWidthHeightRatio);
        bundle.putByteArray(FIELD_PROJECTION_DATA, this.projectionData);
        bundle.putInt(FIELD_STEREO_MODE, this.stereoMode);
        ColorInfo colorInfo = this.colorInfo;
        if (colorInfo != null) {
            Bundle bundle3 = new Bundle();
            bundle3.putInt(ColorInfo.FIELD_COLOR_SPACE, colorInfo.colorSpace);
            bundle3.putInt(ColorInfo.FIELD_COLOR_RANGE, colorInfo.colorRange);
            bundle3.putInt(ColorInfo.FIELD_COLOR_TRANSFER, colorInfo.colorTransfer);
            bundle3.putByteArray(ColorInfo.FIELD_HDR_STATIC_INFO, colorInfo.hdrStaticInfo);
            bundle3.putInt(ColorInfo.FIELD_LUMA_BITDEPTH, colorInfo.lumaBitdepth);
            bundle3.putInt(ColorInfo.FIELD_CHROMA_BITDEPTH, colorInfo.chromaBitdepth);
            bundle.putBundle(FIELD_COLOR_INFO, bundle3);
        }
        bundle.putInt(FIELD_CHANNEL_COUNT, this.channelCount);
        bundle.putInt(FIELD_SAMPLE_RATE, this.sampleRate);
        bundle.putInt(FIELD_PCM_ENCODING, this.pcmEncoding);
        bundle.putInt(FIELD_ENCODER_DELAY, this.encoderDelay);
        bundle.putInt(FIELD_ENCODER_PADDING, this.encoderPadding);
        bundle.putInt(FIELD_ACCESSIBILITY_CHANNEL, this.accessibilityChannel);
        bundle.putInt(FIELD_TILE_COUNT_HORIZONTAL, this.tileCountHorizontal);
        bundle.putInt(FIELD_TILE_COUNT_VERTICAL, this.tileCountVertical);
        bundle.putInt(FIELD_CRYPTO_TYPE, this.cryptoType);
        return bundle;
    }

    public final String toString() {
        return "Format(" + this.id + ", " + this.label + ", " + this.containerMimeType + ", " + this.sampleMimeType + ", " + this.codecs + ", " + this.bitrate + ", " + this.language + ", [" + this.width + ", " + this.height + ", " + this.frameRate + ", " + this.colorInfo + "], [" + this.channelCount + ", " + this.sampleRate + "])";
    }
}
