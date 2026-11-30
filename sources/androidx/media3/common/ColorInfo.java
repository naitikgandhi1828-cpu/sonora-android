package androidx.media3.common;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.media3.common.util.Util;
import java.util.Arrays;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class ColorInfo {
    public static final String FIELD_CHROMA_BITDEPTH;
    public static final String FIELD_COLOR_RANGE;
    public static final String FIELD_COLOR_SPACE;
    public static final String FIELD_COLOR_TRANSFER;
    public static final String FIELD_HDR_STATIC_INFO;
    public static final String FIELD_LUMA_BITDEPTH;
    public static final ColorInfo SDR_BT709_LIMITED = new ColorInfo(1, 2, 3, -1, -1, null);
    public final int chromaBitdepth;
    public final int colorRange;
    public final int colorSpace;
    public final int colorTransfer;
    public int hashCode;
    public final byte[] hdrStaticInfo;
    public final int lumaBitdepth;

    static {
        int i = Util.SDK_INT;
        FIELD_COLOR_SPACE = Integer.toString(0, 36);
        FIELD_COLOR_RANGE = Integer.toString(1, 36);
        FIELD_COLOR_TRANSFER = Integer.toString(2, 36);
        FIELD_HDR_STATIC_INFO = Integer.toString(3, 36);
        FIELD_LUMA_BITDEPTH = Integer.toString(4, 36);
        FIELD_CHROMA_BITDEPTH = Integer.toString(5, 36);
    }

    public ColorInfo(int i, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.colorSpace = i;
        this.colorRange = i2;
        this.colorTransfer = i3;
        this.hdrStaticInfo = bArr;
        this.lumaBitdepth = i4;
        this.chromaBitdepth = i5;
    }

    public static String colorRangeToString(int i) {
        return i != -1 ? i != 1 ? i != 2 ? Scale$$ExternalSyntheticOutline0.m("Undefined color range ", i) : "Limited range" : "Full range" : "Unset color range";
    }

    public static String colorSpaceToString(int i) {
        return i != -1 ? i != 6 ? i != 1 ? i != 2 ? Scale$$ExternalSyntheticOutline0.m("Undefined color space ", i) : "BT601" : "BT709" : "BT2020" : "Unset color space";
    }

    public static String colorTransferToString(int i) {
        return i != -1 ? i != 10 ? i != 1 ? i != 2 ? i != 3 ? i != 6 ? i != 7 ? Scale$$ExternalSyntheticOutline0.m("Undefined color transfer ", i) : "HLG" : "ST2084 PQ" : "SDR SMPTE 170M" : "sRGB" : "Linear" : "Gamma 2.2" : "Unset color transfer";
    }

    public static boolean isEquivalentToAssumedSdrDefault(ColorInfo colorInfo) {
        int i;
        int i2;
        int i3;
        int i4;
        if (colorInfo == null) {
            return true;
        }
        int i5 = colorInfo.colorSpace;
        return (i5 == -1 || i5 == 1 || i5 == 2) && ((i = colorInfo.colorRange) == -1 || i == 2) && (((i2 = colorInfo.colorTransfer) == -1 || i2 == 3) && colorInfo.hdrStaticInfo == null && (((i3 = colorInfo.chromaBitdepth) == -1 || i3 == 8) && ((i4 = colorInfo.lumaBitdepth) == -1 || i4 == 8)));
    }

    public static int isoColorPrimariesToColorSpace(int i) {
        if (i == 1) {
            return 1;
        }
        if (i != 9) {
            return (i == 4 || i == 5 || i == 6 || i == 7) ? 2 : -1;
        }
        return 6;
    }

    public static int isoTransferCharacteristicsToColorTransfer(int i) {
        if (i == 1) {
            return 3;
        }
        if (i == 4) {
            return 10;
        }
        if (i == 13) {
            return 2;
        }
        if (i == 16) {
            return 6;
        }
        if (i != 18) {
            return (i == 6 || i == 7) ? 3 : -1;
        }
        return 7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ColorInfo.class != obj.getClass()) {
            return false;
        }
        ColorInfo colorInfo = (ColorInfo) obj;
        return this.colorSpace == colorInfo.colorSpace && this.colorRange == colorInfo.colorRange && this.colorTransfer == colorInfo.colorTransfer && Arrays.equals(this.hdrStaticInfo, colorInfo.hdrStaticInfo) && this.lumaBitdepth == colorInfo.lumaBitdepth && this.chromaBitdepth == colorInfo.chromaBitdepth;
    }

    public final int hashCode() {
        if (this.hashCode == 0) {
            this.hashCode = ((((Arrays.hashCode(this.hdrStaticInfo) + ((((((527 + this.colorSpace) * 31) + this.colorRange) * 31) + this.colorTransfer) * 31)) * 31) + this.lumaBitdepth) * 31) + this.chromaBitdepth;
        }
        return this.hashCode;
    }

    public final boolean isDataSpaceValid() {
        return (this.colorSpace == -1 || this.colorRange == -1 || this.colorTransfer == -1) ? false : true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ColorInfo(");
        sb.append(colorSpaceToString(this.colorSpace));
        sb.append(", ");
        sb.append(colorRangeToString(this.colorRange));
        sb.append(", ");
        sb.append(colorTransferToString(this.colorTransfer));
        sb.append(", ");
        sb.append(this.hdrStaticInfo != null);
        sb.append(", ");
        int i = this.lumaBitdepth;
        sb.append(i != -1 ? ErrorCode$EnumUnboxingLocalUtility.m("bit Luma", i) : "NA");
        sb.append(", ");
        int i2 = this.chromaBitdepth;
        return Scale$$ExternalSyntheticOutline0.m(sb, i2 != -1 ? ErrorCode$EnumUnboxingLocalUtility.m("bit Chroma", i2) : "NA", ")");
    }
}
