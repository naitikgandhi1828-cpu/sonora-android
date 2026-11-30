package androidx.media3.container;

import androidx.compose.animation.core.VectorizedSnapSpec;
import androidx.compose.material3.FabPlacement;
import androidx.emoji2.text.MetadataRepo;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.util.Log;
import androidx.media3.extractor.VorbisBitArray;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import com.google.common.math.DoubleMath;
import java.lang.reflect.Array;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Collection;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public abstract class NalUnitUtil {
    public static final byte[] NAL_START_CODE = {0, 0, 0, 1};
    public static final float[] ASPECT_RATIO_IDC_VALUES = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    public static final Object scratchEscapePositionsLock = new Object();
    public static int[] scratchEscapePositions = new int[10];

    public final class H265LayerInfo {
        public final int layerIdInVps;
        public final int viewId;

        public H265LayerInfo(int i, int i2) {
            this.layerIdInVps = i;
            this.viewId = i2;
        }
    }

    public final class H265ProfileTierLevel {
        public final int[] constraintBytes;
        public final int generalLevelIdc;
        public final int generalProfileCompatibilityFlags;
        public final int generalProfileIdc;
        public final int generalProfileSpace;
        public final boolean generalTierFlag;

        public H265ProfileTierLevel(int i, boolean z, int i2, int i3, int[] iArr, int i4) {
            this.generalProfileSpace = i;
            this.generalTierFlag = z;
            this.generalProfileIdc = i2;
            this.generalProfileCompatibilityFlags = i3;
            this.constraintBytes = iArr;
            this.generalLevelIdc = i4;
        }
    }

    public final class H265RepFormat {
        public final int bitDepthChromaMinus8;
        public final int bitDepthLumaMinus8;
        public final int chromaFormatIdc;
        public final int height;
        public final int width;

        public H265RepFormat(int i, int i2, int i3, int i4, int i5) {
            this.chromaFormatIdc = i;
            this.bitDepthLumaMinus8 = i2;
            this.bitDepthChromaMinus8 = i3;
            this.width = i4;
            this.height = i5;
        }
    }

    public final class H265RepFormatsAndIndices {
        public final int[] indices;
        public final ImmutableList repFormats;

        public H265RepFormatsAndIndices(RegularImmutableList regularImmutableList, int[] iArr, int i) {
            switch (i) {
                case 1:
                    this.repFormats = ImmutableList.copyOf((Collection) regularImmutableList);
                    this.indices = iArr;
                    break;
                case 2:
                    this.repFormats = ImmutableList.copyOf((Collection) regularImmutableList);
                    this.indices = iArr;
                    break;
                default:
                    this.repFormats = ImmutableList.copyOf((Collection) regularImmutableList);
                    this.indices = iArr;
                    break;
            }
        }
    }

    public final class H265SpsData {
        public final int bitDepthChromaMinus8;
        public final int bitDepthLumaMinus8;
        public final int colorRange;
        public final int colorSpace;
        public final int colorTransfer;
        public final int height;
        public final int maxNumReorderPics;
        public final float pixelWidthHeightRatio;
        public final H265ProfileTierLevel profileTierLevel;
        public final int width;

        public H265SpsData(H265ProfileTierLevel h265ProfileTierLevel, int i, int i2, int i3, int i4, float f, int i5, int i6, int i7, int i8) {
            this.profileTierLevel = h265ProfileTierLevel;
            this.bitDepthLumaMinus8 = i;
            this.bitDepthChromaMinus8 = i2;
            this.width = i3;
            this.height = i4;
            this.pixelWidthHeightRatio = f;
            this.maxNumReorderPics = i5;
            this.colorSpace = i6;
            this.colorRange = i7;
            this.colorTransfer = i8;
        }
    }

    public final class H265VideoSignalInfo {
        public final int colorRange;
        public final int colorSpace;
        public final int colorTransfer;

        public H265VideoSignalInfo(int i, int i2, int i3) {
            this.colorSpace = i;
            this.colorRange = i2;
            this.colorTransfer = i3;
        }
    }

    public final class PpsData {
        public final boolean bottomFieldPicOrderInFramePresentFlag;
        public final int seqParameterSetId;

        public PpsData(int i, int i2, boolean z) {
            this.seqParameterSetId = i2;
            this.bottomFieldPicOrderInFramePresentFlag = z;
        }
    }

    public final class SpsData {
        public final int bitDepthChromaMinus8;
        public final int bitDepthLumaMinus8;
        public final int colorRange;
        public final int colorSpace;
        public final int colorTransfer;
        public final int constraintsFlagsAndReservedZero2Bits;
        public final boolean deltaPicOrderAlwaysZeroFlag;
        public final boolean frameMbsOnlyFlag;
        public final int frameNumLength;
        public final int height;
        public final int levelIdc;
        public final int maxNumReorderFrames;
        public final int picOrderCntLsbLength;
        public final int picOrderCountType;
        public final float pixelWidthHeightRatio;
        public final int profileIdc;
        public final boolean separateColorPlaneFlag;
        public final int seqParameterSetId;
        public final int width;

        public SpsData(int i, int i2, int i3, int i4, int i5, int i6, float f, int i7, int i8, boolean z, boolean z2, int i9, int i10, int i11, boolean z3, int i12, int i13, int i14, int i15) {
            this.profileIdc = i;
            this.constraintsFlagsAndReservedZero2Bits = i2;
            this.levelIdc = i3;
            this.seqParameterSetId = i4;
            this.width = i5;
            this.height = i6;
            this.pixelWidthHeightRatio = f;
            this.bitDepthLumaMinus8 = i7;
            this.bitDepthChromaMinus8 = i8;
            this.separateColorPlaneFlag = z;
            this.frameMbsOnlyFlag = z2;
            this.frameNumLength = i9;
            this.picOrderCountType = i10;
            this.picOrderCntLsbLength = i11;
            this.deltaPicOrderAlwaysZeroFlag = z3;
            this.colorSpace = i12;
            this.colorRange = i13;
            this.colorTransfer = i14;
            this.maxNumReorderFrames = i15;
        }
    }

    public static void clearPrefixFlags(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static int findNalUnit(byte[] bArr, int i, int i2, boolean[] zArr) {
        int i3 = i2 - i;
        Log.checkState(i3 >= 0);
        if (i3 == 0) {
            return i2;
        }
        if (zArr[0]) {
            clearPrefixFlags(zArr);
            return i - 3;
        }
        if (i3 > 1 && zArr[1] && bArr[i] == 1) {
            clearPrefixFlags(zArr);
            return i - 2;
        }
        if (i3 > 2 && zArr[2] && bArr[i] == 0 && bArr[i + 1] == 1) {
            clearPrefixFlags(zArr);
            return i - 1;
        }
        int i4 = i2 - 1;
        int i5 = i + 2;
        while (i5 < i4) {
            byte b = bArr[i5];
            if ((b & 254) == 0) {
                int i6 = i5 - 2;
                if (bArr[i6] == 0 && bArr[i5 - 1] == 0 && b == 1) {
                    clearPrefixFlags(zArr);
                    return i6;
                }
                i5 -= 2;
            }
            i5 += 3;
        }
        zArr[0] = i3 <= 2 ? !(i3 != 2 ? !(zArr[1] && bArr[i4] == 1) : !(zArr[2] && bArr[i2 + (-2)] == 0 && bArr[i4] == 1)) : bArr[i2 + (-3)] == 0 && bArr[i2 + (-2)] == 0 && bArr[i4] == 1;
        zArr[1] = i3 <= 1 ? zArr[2] && bArr[i4] == 0 : bArr[i2 + (-2)] == 0 && bArr[i4] == 0;
        zArr[2] = bArr[i4] == 0;
        return i2;
    }

    public static boolean isH264NalUnitDependedOn(byte b) {
        if (((b & 96) >> 5) != 0) {
            return true;
        }
        int i = b & 31;
        return (i == 1 || i == 9 || i == 14) ? false : true;
    }

    public static FabPlacement parseH265NalHeader(VorbisBitArray vorbisBitArray) {
        vorbisBitArray.skipBit();
        int readBits = vorbisBitArray.readBits(6);
        int readBits2 = vorbisBitArray.readBits(6);
        vorbisBitArray.readBits(3);
        return new FabPlacement(readBits, readBits2);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static H265ProfileTierLevel parseH265ProfileTierLevel(VorbisBitArray vorbisBitArray, boolean z, int i, H265ProfileTierLevel h265ProfileTierLevel) {
        int[] iArr;
        int i2;
        boolean z2;
        int i3;
        int i4;
        boolean z3;
        int i5;
        int i6;
        int[] iArr2 = new int[6];
        if (z) {
            int readBits = vorbisBitArray.readBits(2);
            z3 = vorbisBitArray.readBit();
            i5 = vorbisBitArray.readBits(5);
            i6 = 0;
            for (int i7 = 0; i7 < 32; i7++) {
                if (vorbisBitArray.readBit()) {
                    i6 |= 1 << i7;
                }
            }
            for (int i8 = 0; i8 < 6; i8++) {
                iArr2[i8] = vorbisBitArray.readBits(8);
            }
            i2 = readBits;
        } else {
            if (h265ProfileTierLevel == null) {
                iArr = iArr2;
                i2 = 0;
                z2 = false;
                i3 = 0;
                i4 = 0;
                int readBits2 = vorbisBitArray.readBits(8);
                int i9 = 0;
                for (int i10 = 0; i10 < i; i10++) {
                    if (vorbisBitArray.readBit()) {
                        i9 += 88;
                    }
                    if (vorbisBitArray.readBit()) {
                        i9 += 8;
                    }
                }
                vorbisBitArray.skipBits(i9);
                if (i > 0) {
                    vorbisBitArray.skipBits((8 - i) * 2);
                }
                return new H265ProfileTierLevel(i2, z2, i3, i4, iArr, readBits2);
            }
            int i11 = h265ProfileTierLevel.generalProfileSpace;
            z3 = h265ProfileTierLevel.generalTierFlag;
            i5 = h265ProfileTierLevel.generalProfileIdc;
            i6 = h265ProfileTierLevel.generalProfileCompatibilityFlags;
            iArr2 = h265ProfileTierLevel.constraintBytes;
            i2 = i11;
        }
        iArr = iArr2;
        z2 = z3;
        i3 = i5;
        i4 = i6;
        int readBits22 = vorbisBitArray.readBits(8);
        int i92 = 0;
        while (i10 < i) {
        }
        vorbisBitArray.skipBits(i92);
        if (i > 0) {
        }
        return new H265ProfileTierLevel(i2, z2, i3, i4, iArr, readBits22);
    }

    public static VectorizedSnapSpec parseH265Sei3dRefDisplayInfo(byte[] bArr, int i, int i2) {
        byte b;
        int i3 = i + 2;
        do {
            i2--;
            b = bArr[i2];
            if (b != 0) {
                break;
            }
        } while (i2 > i3);
        if (b != 0 && i2 > i3) {
            VorbisBitArray vorbisBitArray = new VorbisBitArray(bArr, i3, i2 + 1);
            while (vorbisBitArray.canReadBits(16)) {
                int readBits = vorbisBitArray.readBits(8);
                int i4 = 0;
                while (readBits == 255) {
                    i4 += 255;
                    readBits = vorbisBitArray.readBits(8);
                }
                int i5 = i4 + readBits;
                int readBits2 = vorbisBitArray.readBits(8);
                int i6 = 0;
                while (readBits2 == 255) {
                    i6 += 255;
                    readBits2 = vorbisBitArray.readBits(8);
                }
                int i7 = i6 + readBits2;
                if (i7 == 0 || !vorbisBitArray.canReadBits(i7)) {
                    break;
                }
                if (i5 == 176) {
                    int readExpGolombCodeNum = vorbisBitArray.readExpGolombCodeNum();
                    boolean readBit = vorbisBitArray.readBit();
                    int readExpGolombCodeNum2 = readBit ? vorbisBitArray.readExpGolombCodeNum() : 0;
                    int readExpGolombCodeNum3 = vorbisBitArray.readExpGolombCodeNum();
                    int i8 = -1;
                    for (int i9 = 0; i9 <= readExpGolombCodeNum3; i9++) {
                        i8 = vorbisBitArray.readExpGolombCodeNum();
                        vorbisBitArray.readExpGolombCodeNum();
                        int readBits3 = vorbisBitArray.readBits(6);
                        if (readBits3 == 63) {
                            return null;
                        }
                        vorbisBitArray.readBits(readBits3 == 0 ? Math.max(0, readExpGolombCodeNum - 30) : Math.max(0, (readBits3 + readExpGolombCodeNum) - 31));
                        if (readBit) {
                            int readBits4 = vorbisBitArray.readBits(6);
                            if (readBits4 == 63) {
                                return null;
                            }
                            vorbisBitArray.readBits(readBits4 == 0 ? Math.max(0, readExpGolombCodeNum2 - 30) : Math.max(0, (readBits4 + readExpGolombCodeNum2) - 31));
                        }
                        if (vorbisBitArray.readBit()) {
                            vorbisBitArray.skipBits(10);
                        }
                    }
                    return new VectorizedSnapSpec(i8);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static H265SpsData parseH265SpsNalUnit(byte[] bArr, int i, int i2, MetadataRepo metadataRepo) {
        int i3;
        int readUnsignedExpGolombCodedInt;
        int i4;
        int i5;
        int i6;
        int i7;
        int readExpGolombCodeNum;
        int i8;
        float f;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        H265RepFormatsAndIndices h265RepFormatsAndIndices;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        H265RepFormatsAndIndices h265RepFormatsAndIndices2;
        FabPlacement parseH265NalHeader = parseH265NalHeader(new VorbisBitArray(bArr, i, i2));
        VorbisBitArray vorbisBitArray = new VorbisBitArray(bArr, i + 2, i2);
        vorbisBitArray.skipBits(4);
        int readBits = vorbisBitArray.readBits(3);
        int i21 = 1;
        int i22 = parseH265NalHeader.height;
        boolean z = i22 != 0 && readBits == 7;
        if (metadataRepo != null) {
            ImmutableList immutableList = (ImmutableList) metadataRepo.mMetadataList;
            if (!immutableList.isEmpty()) {
                i3 = ((H265LayerInfo) immutableList.get(Math.min(i22, immutableList.size() - 1))).layerIdInVps;
                H265ProfileTierLevel h265ProfileTierLevel = null;
                if (z) {
                    vorbisBitArray.skipBit();
                    h265ProfileTierLevel = parseH265ProfileTierLevel(vorbisBitArray, true, readBits, null);
                } else if (metadataRepo != null) {
                    H265RepFormatsAndIndices h265RepFormatsAndIndices3 = (H265RepFormatsAndIndices) metadataRepo.mEmojiCharArray;
                    int i23 = h265RepFormatsAndIndices3.indices[i3];
                    ImmutableList immutableList2 = h265RepFormatsAndIndices3.repFormats;
                    if (immutableList2.size() > i23) {
                        h265ProfileTierLevel = (H265ProfileTierLevel) immutableList2.get(i23);
                    }
                }
                H265ProfileTierLevel h265ProfileTierLevel2 = h265ProfileTierLevel;
                vorbisBitArray.readUnsignedExpGolombCodedInt();
                if (z) {
                    int readUnsignedExpGolombCodedInt2 = vorbisBitArray.readUnsignedExpGolombCodedInt();
                    if (readUnsignedExpGolombCodedInt2 == 3) {
                        vorbisBitArray.skipBit();
                    }
                    int readUnsignedExpGolombCodedInt3 = vorbisBitArray.readUnsignedExpGolombCodedInt();
                    int readUnsignedExpGolombCodedInt4 = vorbisBitArray.readUnsignedExpGolombCodedInt();
                    if (vorbisBitArray.readBit()) {
                        int readUnsignedExpGolombCodedInt5 = vorbisBitArray.readUnsignedExpGolombCodedInt();
                        int readUnsignedExpGolombCodedInt6 = vorbisBitArray.readUnsignedExpGolombCodedInt();
                        int readUnsignedExpGolombCodedInt7 = vorbisBitArray.readUnsignedExpGolombCodedInt();
                        int readUnsignedExpGolombCodedInt8 = vorbisBitArray.readUnsignedExpGolombCodedInt();
                        readUnsignedExpGolombCodedInt3 -= (readUnsignedExpGolombCodedInt5 + readUnsignedExpGolombCodedInt6) * ((readUnsignedExpGolombCodedInt2 == 1 || readUnsignedExpGolombCodedInt2 == 2) ? 2 : 1);
                        readUnsignedExpGolombCodedInt4 -= (readUnsignedExpGolombCodedInt7 + readUnsignedExpGolombCodedInt8) * (readUnsignedExpGolombCodedInt2 == 1 ? 2 : 1);
                    }
                    int i24 = readUnsignedExpGolombCodedInt4;
                    int readUnsignedExpGolombCodedInt9 = vorbisBitArray.readUnsignedExpGolombCodedInt();
                    readUnsignedExpGolombCodedInt = vorbisBitArray.readUnsignedExpGolombCodedInt();
                    int i25 = readUnsignedExpGolombCodedInt3;
                    i4 = readUnsignedExpGolombCodedInt9;
                    i5 = i24;
                    i6 = i25;
                } else {
                    int readBits2 = vorbisBitArray.readBit() ? vorbisBitArray.readBits(8) : -1;
                    if (metadataRepo != null && (h265RepFormatsAndIndices2 = (H265RepFormatsAndIndices) metadataRepo.mRootNode) != null) {
                        if (readBits2 == -1) {
                            readBits2 = h265RepFormatsAndIndices2.indices[i3];
                        }
                        if (readBits2 != -1) {
                            ImmutableList immutableList3 = h265RepFormatsAndIndices2.repFormats;
                            if (immutableList3.size() > readBits2) {
                                H265RepFormat h265RepFormat = (H265RepFormat) immutableList3.get(readBits2);
                                int i26 = h265RepFormat.chromaFormatIdc;
                                int i27 = h265RepFormat.width;
                                int i28 = h265RepFormat.height;
                                int i29 = h265RepFormat.bitDepthLumaMinus8;
                                int i30 = h265RepFormat.bitDepthChromaMinus8;
                                i4 = i29;
                                i5 = i28;
                                i6 = i27;
                                readUnsignedExpGolombCodedInt = i30;
                            }
                        }
                    }
                    i5 = 0;
                    i4 = 0;
                    readUnsignedExpGolombCodedInt = 0;
                    i6 = 0;
                }
                int readUnsignedExpGolombCodedInt10 = vorbisBitArray.readUnsignedExpGolombCodedInt();
                if (z) {
                    int i31 = -1;
                    for (int i32 = vorbisBitArray.readBit() ? 0 : readBits; i32 <= readBits; i32++) {
                        vorbisBitArray.readUnsignedExpGolombCodedInt();
                        i31 = Math.max(vorbisBitArray.readUnsignedExpGolombCodedInt(), i31);
                        vorbisBitArray.readUnsignedExpGolombCodedInt();
                    }
                    i7 = i31;
                } else {
                    i7 = -1;
                }
                vorbisBitArray.readUnsignedExpGolombCodedInt();
                vorbisBitArray.readUnsignedExpGolombCodedInt();
                vorbisBitArray.readUnsignedExpGolombCodedInt();
                vorbisBitArray.readUnsignedExpGolombCodedInt();
                vorbisBitArray.readUnsignedExpGolombCodedInt();
                vorbisBitArray.readUnsignedExpGolombCodedInt();
                if (vorbisBitArray.readBit()) {
                    if (z ? vorbisBitArray.readBit() : false) {
                        vorbisBitArray.skipBits(6);
                    } else if (vorbisBitArray.readBit()) {
                        int i33 = 0;
                        while (i33 < 4) {
                            for (int i34 = 0; i34 < 6; i34 += i33 == 3 ? 3 : 1) {
                                if (vorbisBitArray.readBit()) {
                                    int min = Math.min(64, 1 << ((i33 << 1) + 4));
                                    if (i33 > 1) {
                                        vorbisBitArray.readSignedExpGolombCodedInt();
                                    }
                                    for (int i35 = 0; i35 < min; i35++) {
                                        vorbisBitArray.readSignedExpGolombCodedInt();
                                    }
                                } else {
                                    vorbisBitArray.readExpGolombCodeNum();
                                }
                            }
                            i33++;
                        }
                    }
                }
                vorbisBitArray.skipBits(2);
                if (vorbisBitArray.readBit()) {
                    vorbisBitArray.skipBits(8);
                    vorbisBitArray.readUnsignedExpGolombCodedInt();
                    vorbisBitArray.readUnsignedExpGolombCodedInt();
                    vorbisBitArray.skipBit();
                }
                readExpGolombCodeNum = vorbisBitArray.readExpGolombCodeNum();
                int[] iArr = new int[0];
                int[] iArr2 = new int[0];
                i8 = 0;
                int i36 = -1;
                int i37 = -1;
                while (i8 < readExpGolombCodeNum) {
                    if (i8 == 0 || !vorbisBitArray.readBit()) {
                        i16 = readExpGolombCodeNum;
                        i17 = i4;
                        i18 = readUnsignedExpGolombCodedInt;
                        i19 = i6;
                        int readExpGolombCodeNum2 = vorbisBitArray.readExpGolombCodeNum();
                        int readExpGolombCodeNum3 = vorbisBitArray.readExpGolombCodeNum();
                        int[] iArr3 = new int[readExpGolombCodeNum2];
                        int i38 = 0;
                        while (i38 < readExpGolombCodeNum2) {
                            iArr3[i38] = (i38 > 0 ? iArr3[i38 - 1] : 0) - (vorbisBitArray.readExpGolombCodeNum() + 1);
                            vorbisBitArray.skipBit();
                            i38++;
                        }
                        int[] iArr4 = new int[readExpGolombCodeNum3];
                        int i39 = 0;
                        while (i39 < readExpGolombCodeNum3) {
                            iArr4[i39] = vorbisBitArray.readExpGolombCodeNum() + 1 + (i39 > 0 ? iArr4[i39 - 1] : 0);
                            vorbisBitArray.skipBit();
                            i39++;
                        }
                        i20 = 1;
                        i37 = readExpGolombCodeNum2;
                        iArr2 = iArr4;
                        iArr = iArr3;
                        i36 = readExpGolombCodeNum3;
                    } else {
                        int i40 = i37 + i36;
                        int readExpGolombCodeNum4 = (1 - ((vorbisBitArray.readBit() ? 1 : 0) * 2)) * (vorbisBitArray.readExpGolombCodeNum() + 1);
                        int i41 = i40 + 1;
                        i16 = readExpGolombCodeNum;
                        boolean[] zArr = new boolean[i41];
                        i19 = i6;
                        for (int i42 = 0; i42 <= i40; i42++) {
                            if (vorbisBitArray.readBit()) {
                                zArr[i42] = true;
                            } else {
                                zArr[i42] = vorbisBitArray.readBit();
                            }
                        }
                        int[] iArr5 = new int[i41];
                        int[] iArr6 = new int[i41];
                        int i43 = 0;
                        for (int i44 = i36 - 1; i44 >= 0; i44--) {
                            int i45 = iArr2[i44] + readExpGolombCodeNum4;
                            if (i45 < 0 && zArr[i37 + i44]) {
                                iArr5[i43] = i45;
                                i43++;
                            }
                        }
                        if (readExpGolombCodeNum4 < 0 && zArr[i40]) {
                            iArr5[i43] = readExpGolombCodeNum4;
                            i43++;
                        }
                        i18 = readUnsignedExpGolombCodedInt;
                        int i46 = i43;
                        i17 = i4;
                        for (int i47 = 0; i47 < i37; i47++) {
                            int i48 = iArr[i47] + readExpGolombCodeNum4;
                            if (i48 < 0 && zArr[i47]) {
                                iArr5[i46] = i48;
                                i46++;
                            }
                        }
                        int[] copyOf = Arrays.copyOf(iArr5, i46);
                        int i49 = 0;
                        for (int i50 = i37 - 1; i50 >= 0; i50--) {
                            int i51 = iArr[i50] + readExpGolombCodeNum4;
                            if (i51 > 0 && zArr[i50]) {
                                iArr6[i49] = i51;
                                i49++;
                            }
                        }
                        if (readExpGolombCodeNum4 > 0 && zArr[i40]) {
                            iArr6[i49] = readExpGolombCodeNum4;
                            i49++;
                        }
                        int i52 = i49;
                        for (int i53 = 0; i53 < i36; i53++) {
                            int i54 = iArr2[i53] + readExpGolombCodeNum4;
                            if (i54 > 0 && zArr[i37 + i53]) {
                                iArr6[i52] = i54;
                                i52++;
                            }
                        }
                        iArr2 = Arrays.copyOf(iArr6, i52);
                        i36 = i52;
                        iArr = copyOf;
                        i37 = i46;
                        i20 = 1;
                    }
                    i8++;
                    i21 = i20;
                    readExpGolombCodeNum = i16;
                    i6 = i19;
                    readUnsignedExpGolombCodedInt = i18;
                    i4 = i17;
                }
                int i55 = i4;
                int i56 = readUnsignedExpGolombCodedInt;
                int i57 = i6;
                int i58 = i21;
                if (vorbisBitArray.readBit()) {
                    int readUnsignedExpGolombCodedInt11 = vorbisBitArray.readUnsignedExpGolombCodedInt();
                    for (int i59 = 0; i59 < readUnsignedExpGolombCodedInt11; i59++) {
                        vorbisBitArray.skipBits(readUnsignedExpGolombCodedInt10 + 5);
                    }
                }
                vorbisBitArray.skipBits(2);
                float f2 = 1.0f;
                if (vorbisBitArray.readBit()) {
                    f = 1.0f;
                    i9 = i5;
                    i10 = -1;
                    i11 = -1;
                    i12 = -1;
                } else {
                    if (vorbisBitArray.readBit()) {
                        int readBits3 = vorbisBitArray.readBits(8);
                        if (readBits3 == 255) {
                            int readBits4 = vorbisBitArray.readBits(16);
                            int readBits5 = vorbisBitArray.readBits(16);
                            if (readBits4 != 0 && readBits5 != 0) {
                                f2 = readBits4 / readBits5;
                            }
                        } else if (readBits3 < 17) {
                            f2 = ASPECT_RATIO_IDC_VALUES[readBits3];
                        } else {
                            ErrorCode$EnumUnboxingLocalUtility.m(readBits3, "Unexpected aspect_ratio_idc value: ", "NalUnitUtil");
                        }
                    }
                    if (vorbisBitArray.readBit()) {
                        vorbisBitArray.skipBit();
                    }
                    if (vorbisBitArray.readBit()) {
                        vorbisBitArray.skipBits(3);
                        i15 = vorbisBitArray.readBit() ? i58 : 2;
                        if (vorbisBitArray.readBit()) {
                            int readBits6 = vorbisBitArray.readBits(8);
                            int readBits7 = vorbisBitArray.readBits(8);
                            vorbisBitArray.skipBits(8);
                            i13 = ColorInfo.isoColorPrimariesToColorSpace(readBits6);
                            i14 = ColorInfo.isoTransferCharacteristicsToColorTransfer(readBits7);
                        } else {
                            i13 = -1;
                            i14 = -1;
                        }
                    } else {
                        if (metadataRepo != null && (h265RepFormatsAndIndices = (H265RepFormatsAndIndices) metadataRepo.mTypeface) != null) {
                            int i60 = h265RepFormatsAndIndices.indices[i3];
                            ImmutableList immutableList4 = h265RepFormatsAndIndices.repFormats;
                            if (immutableList4.size() > i60) {
                                H265VideoSignalInfo h265VideoSignalInfo = (H265VideoSignalInfo) immutableList4.get(i60);
                                int i61 = h265VideoSignalInfo.colorSpace;
                                i15 = h265VideoSignalInfo.colorRange;
                                i14 = h265VideoSignalInfo.colorTransfer;
                                i13 = i61;
                            }
                        }
                        i13 = -1;
                        i14 = -1;
                        i15 = -1;
                    }
                    if (vorbisBitArray.readBit()) {
                        vorbisBitArray.readUnsignedExpGolombCodedInt();
                        vorbisBitArray.readUnsignedExpGolombCodedInt();
                    }
                    vorbisBitArray.skipBit();
                    if (vorbisBitArray.readBit()) {
                        i5 *= 2;
                    }
                    i10 = i13;
                    i12 = i14;
                    f = f2;
                    i11 = i15;
                    i9 = i5;
                }
                return new H265SpsData(h265ProfileTierLevel2, i55, i56, i57, i9, f, i7, i10, i11, i12);
            }
        }
        i3 = 0;
        H265ProfileTierLevel h265ProfileTierLevel3 = null;
        if (z) {
        }
        H265ProfileTierLevel h265ProfileTierLevel22 = h265ProfileTierLevel3;
        vorbisBitArray.readUnsignedExpGolombCodedInt();
        if (z) {
        }
        int readUnsignedExpGolombCodedInt102 = vorbisBitArray.readUnsignedExpGolombCodedInt();
        if (z) {
        }
        vorbisBitArray.readUnsignedExpGolombCodedInt();
        vorbisBitArray.readUnsignedExpGolombCodedInt();
        vorbisBitArray.readUnsignedExpGolombCodedInt();
        vorbisBitArray.readUnsignedExpGolombCodedInt();
        vorbisBitArray.readUnsignedExpGolombCodedInt();
        vorbisBitArray.readUnsignedExpGolombCodedInt();
        if (vorbisBitArray.readBit()) {
        }
        vorbisBitArray.skipBits(2);
        if (vorbisBitArray.readBit()) {
        }
        readExpGolombCodeNum = vorbisBitArray.readExpGolombCodeNum();
        int[] iArr7 = new int[0];
        int[] iArr22 = new int[0];
        i8 = 0;
        int i362 = -1;
        int i372 = -1;
        while (i8 < readExpGolombCodeNum) {
        }
        int i552 = i4;
        int i562 = readUnsignedExpGolombCodedInt;
        int i572 = i6;
        int i582 = i21;
        if (vorbisBitArray.readBit()) {
        }
        vorbisBitArray.skipBits(2);
        float f22 = 1.0f;
        if (vorbisBitArray.readBit()) {
        }
        return new H265SpsData(h265ProfileTierLevel22, i552, i562, i572, i9, f, i7, i10, i11, i12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static MetadataRepo parseH265VpsNalUnit(byte[] bArr, int i, int i2) {
        int[][] iArr;
        int i3;
        H265RepFormatsAndIndices h265RepFormatsAndIndices;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean[][] zArr;
        int i10;
        boolean[][] zArr2;
        int[] iArr2;
        boolean z;
        int i11;
        boolean z2;
        boolean readBit;
        int i12;
        int i13;
        int i14;
        boolean readBit2;
        int i15;
        int i16;
        boolean z3;
        boolean z4;
        VorbisBitArray vorbisBitArray = new VorbisBitArray(bArr, i, i2);
        parseH265NalHeader(vorbisBitArray);
        vorbisBitArray.skipBits(4);
        boolean readBit3 = vorbisBitArray.readBit();
        boolean readBit4 = vorbisBitArray.readBit();
        int readBits = vorbisBitArray.readBits(6);
        int i17 = readBits + 1;
        int readBits2 = vorbisBitArray.readBits(3);
        vorbisBitArray.skipBits(17);
        H265ProfileTierLevel parseH265ProfileTierLevel = parseH265ProfileTierLevel(vorbisBitArray, true, readBits2, null);
        int i18 = 0;
        for (int i19 = vorbisBitArray.readBit() ? 0 : readBits2; i19 <= readBits2; i19++) {
            vorbisBitArray.readUnsignedExpGolombCodedInt();
            vorbisBitArray.readUnsignedExpGolombCodedInt();
            vorbisBitArray.readUnsignedExpGolombCodedInt();
        }
        int readBits3 = vorbisBitArray.readBits(6);
        int readUnsignedExpGolombCodedInt = vorbisBitArray.readUnsignedExpGolombCodedInt() + 1;
        H265RepFormatsAndIndices h265RepFormatsAndIndices2 = new H265RepFormatsAndIndices(ImmutableList.of((Object) parseH265ProfileTierLevel), new int[1], 1);
        boolean z5 = i17 >= 2 && readUnsignedExpGolombCodedInt >= 2;
        boolean z6 = readBit3 && readBit4;
        int i20 = readBits3 + 1;
        boolean z7 = i20 >= i17;
        if (!z5 || !z6 || !z7) {
            return new MetadataRepo((RegularImmutableList) null, h265RepFormatsAndIndices2, (H265RepFormatsAndIndices) null, (H265RepFormatsAndIndices) null);
        }
        int[][] iArr3 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, readUnsignedExpGolombCodedInt, i20);
        int[] iArr4 = new int[readUnsignedExpGolombCodedInt];
        int[] iArr5 = new int[readUnsignedExpGolombCodedInt];
        iArr3[0][0] = 0;
        iArr4[0] = 1;
        iArr5[0] = 0;
        for (int i21 = 1; i21 < readUnsignedExpGolombCodedInt; i21++) {
            int i22 = 0;
            for (int i23 = 0; i23 <= readBits3; i23++) {
                if (vorbisBitArray.readBit()) {
                    iArr3[i21][i22] = i23;
                    iArr5[i21] = i23;
                    i22++;
                }
                iArr4[i21] = i22;
            }
        }
        int i24 = 8;
        if (vorbisBitArray.readBit()) {
            vorbisBitArray.skipBits(64);
            if (vorbisBitArray.readBit()) {
                vorbisBitArray.readUnsignedExpGolombCodedInt();
            }
            int readUnsignedExpGolombCodedInt2 = vorbisBitArray.readUnsignedExpGolombCodedInt();
            while (i18 < readUnsignedExpGolombCodedInt2) {
                vorbisBitArray.readUnsignedExpGolombCodedInt();
                if (i18 == 0 || vorbisBitArray.readBit()) {
                    boolean readBit5 = vorbisBitArray.readBit();
                    boolean readBit6 = vorbisBitArray.readBit();
                    z4 = readBit5;
                    z3 = readBit6;
                    if (readBit5 || readBit6) {
                        readBit = vorbisBitArray.readBit();
                        if (readBit) {
                            vorbisBitArray.skipBits(19);
                        }
                        vorbisBitArray.skipBits(i24);
                        if (readBit) {
                            vorbisBitArray.skipBits(4);
                        }
                        vorbisBitArray.skipBits(15);
                        i13 = readBit5;
                        i12 = readBit6;
                        i14 = 0;
                        while (i14 <= readBits2) {
                            boolean readBit7 = vorbisBitArray.readBit();
                            if (!readBit7) {
                                readBit7 = vorbisBitArray.readBit();
                            }
                            if (readBit7) {
                                vorbisBitArray.readExpGolombCodeNum();
                                readBit2 = false;
                            } else {
                                readBit2 = vorbisBitArray.readBit();
                            }
                            if (readBit2) {
                                i15 = readUnsignedExpGolombCodedInt2;
                                i16 = 0;
                            } else {
                                i15 = readUnsignedExpGolombCodedInt2;
                                i16 = vorbisBitArray.readExpGolombCodeNum();
                            }
                            int i25 = i13 + i12;
                            int[] iArr6 = iArr5;
                            int i26 = 0;
                            while (i26 < i25) {
                                int i27 = i25;
                                for (int i28 = 0; i28 <= i16; i28++) {
                                    vorbisBitArray.readExpGolombCodeNum();
                                    vorbisBitArray.readExpGolombCodeNum();
                                    if (readBit) {
                                        vorbisBitArray.readExpGolombCodeNum();
                                        vorbisBitArray.readExpGolombCodeNum();
                                    }
                                    vorbisBitArray.skipBit();
                                }
                                i26++;
                                i25 = i27;
                            }
                            i14++;
                            readUnsignedExpGolombCodedInt2 = i15;
                            iArr5 = iArr6;
                        }
                        i18++;
                        i24 = 8;
                    }
                } else {
                    z4 = false;
                    z3 = false;
                }
                readBit = false;
                i13 = z4;
                i12 = z3;
                i14 = 0;
                while (i14 <= readBits2) {
                }
                i18++;
                i24 = 8;
            }
        }
        int[] iArr7 = iArr5;
        if (!vorbisBitArray.readBit()) {
            return new MetadataRepo((RegularImmutableList) null, h265RepFormatsAndIndices2, (H265RepFormatsAndIndices) null, (H265RepFormatsAndIndices) null);
        }
        vorbisBitArray.byteAlign();
        H265ProfileTierLevel parseH265ProfileTierLevel2 = parseH265ProfileTierLevel(vorbisBitArray, false, readBits2, parseH265ProfileTierLevel);
        boolean readBit8 = vorbisBitArray.readBit();
        boolean[] zArr3 = new boolean[16];
        int i29 = 0;
        for (int i30 = 0; i30 < 16; i30++) {
            boolean readBit9 = vorbisBitArray.readBit();
            zArr3[i30] = readBit9;
            if (readBit9) {
                i29++;
            }
        }
        if (i29 == 0 || !zArr3[1]) {
            return new MetadataRepo((RegularImmutableList) null, h265RepFormatsAndIndices2, (H265RepFormatsAndIndices) null, (H265RepFormatsAndIndices) null);
        }
        int[] iArr8 = new int[i29];
        for (int i31 = 0; i31 < i29 - (readBit8 ? 1 : 0); i31++) {
            iArr8[i31] = vorbisBitArray.readBits(3);
        }
        int[] iArr9 = new int[i29 + 1];
        if (readBit8) {
            int i32 = 1;
            while (i32 < i29) {
                int[][] iArr10 = iArr3;
                for (int i33 = 0; i33 < i32; i33++) {
                    iArr9[i32] = iArr8[i33] + 1 + iArr9[i32];
                }
                i32++;
                iArr3 = iArr10;
            }
            iArr = iArr3;
            iArr9[i29] = 6;
        } else {
            iArr = iArr3;
        }
        int[][] iArr11 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i17, i29);
        int[] iArr12 = new int[i17];
        iArr12[0] = 0;
        boolean readBit10 = vorbisBitArray.readBit();
        int i34 = 1;
        while (i34 < i17) {
            if (readBit10) {
                i11 = readBits2;
                iArr12[i34] = vorbisBitArray.readBits(6);
            } else {
                i11 = readBits2;
                iArr12[i34] = i34;
            }
            if (readBit8) {
                z2 = readBit8 ? 1 : 0;
                for (int i35 = 0; i35 < i29; i35++) {
                    iArr11[i34][i35] = (iArr12[i34] & ((1 << iArr9[r29]) - 1)) >> iArr9[i35];
                }
            } else {
                int i36 = 0;
                while (i36 < i29) {
                    iArr11[i34][i36] = vorbisBitArray.readBits(iArr8[i36] + 1);
                    i36++;
                    readBit8 = readBit8;
                }
                z2 = readBit8;
            }
            i34++;
            readBits2 = i11;
            readBit8 = z2;
        }
        int i37 = readBits2;
        int[] iArr13 = new int[i20];
        int i38 = 1;
        for (int i39 = 0; i39 < i17; i39++) {
            iArr13[iArr12[i39]] = -1;
            int i40 = 0;
            for (int i41 = 0; i41 < 16; i41++) {
                if (zArr3[i41]) {
                    if (i41 == 1) {
                        iArr13[iArr12[i39]] = iArr11[i39][i40];
                    }
                    i40++;
                }
            }
            if (i39 > 0) {
                int i42 = 0;
                while (true) {
                    if (i42 >= i39) {
                        z = true;
                        break;
                    }
                    if (iArr13[iArr12[i39]] == iArr13[iArr12[i42]]) {
                        z = false;
                        break;
                    }
                    i42++;
                }
                if (z) {
                    i38++;
                }
            }
        }
        int readBits4 = vorbisBitArray.readBits(4);
        if (i38 < 2 || readBits4 == 0) {
            return new MetadataRepo((RegularImmutableList) null, h265RepFormatsAndIndices2, (H265RepFormatsAndIndices) null, (H265RepFormatsAndIndices) null);
        }
        int[] iArr14 = new int[i38];
        for (int i43 = 0; i43 < i38; i43++) {
            iArr14[i43] = vorbisBitArray.readBits(readBits4);
        }
        int[] iArr15 = new int[i20];
        for (int i44 = 0; i44 < i17; i44++) {
            iArr15[Math.min(iArr12[i44], readBits3)] = i44;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        int i45 = 0;
        while (i45 <= readBits3) {
            int min = Math.min(iArr13[i45], i38 - 1);
            builder.add$1((Object) new H265LayerInfo(iArr15[i45], min >= 0 ? iArr14[min] : -1));
            i45++;
            iArr13 = iArr13;
        }
        RegularImmutableList build = builder.build();
        if (((H265LayerInfo) build.get(0)).viewId == -1) {
            return new MetadataRepo((RegularImmutableList) null, h265RepFormatsAndIndices2, (H265RepFormatsAndIndices) null, (H265RepFormatsAndIndices) null);
        }
        int i46 = 1;
        while (true) {
            if (i46 > readBits3) {
                i46 = -1;
                break;
            }
            if (((H265LayerInfo) build.get(i46)).viewId != -1) {
                break;
            }
            i46++;
        }
        if (i46 == -1) {
            return new MetadataRepo((RegularImmutableList) null, h265RepFormatsAndIndices2, (H265RepFormatsAndIndices) null, (H265RepFormatsAndIndices) null);
        }
        Class cls = Boolean.TYPE;
        boolean[][] zArr4 = (boolean[][]) Array.newInstance((Class<?>) cls, i17, i17);
        boolean[][] zArr5 = (boolean[][]) Array.newInstance((Class<?>) cls, i17, i17);
        for (int i47 = 1; i47 < i17; i47++) {
            for (int i48 = 0; i48 < i47; i48++) {
                boolean[] zArr6 = zArr4[i47];
                boolean[] zArr7 = zArr5[i47];
                boolean readBit11 = vorbisBitArray.readBit();
                zArr7[i48] = readBit11;
                zArr6[i48] = readBit11;
            }
        }
        for (int i49 = 1; i49 < i17; i49++) {
            for (int i50 = 0; i50 < readBits; i50++) {
                int i51 = 0;
                while (true) {
                    if (i51 < i49) {
                        boolean[] zArr8 = zArr5[i49];
                        if (zArr8[i51] && zArr5[i51][i50]) {
                            zArr8[i50] = true;
                            break;
                        }
                        i51++;
                    }
                }
            }
        }
        int[] iArr16 = new int[i20];
        for (int i52 = 0; i52 < i17; i52++) {
            int i53 = 0;
            for (int i54 = 0; i54 < i52; i54++) {
                i53 += zArr4[i52][i54] ? 1 : 0;
            }
            iArr16[iArr12[i52]] = i53;
        }
        int i55 = 0;
        for (int i56 = 0; i56 < i17; i56++) {
            if (iArr16[iArr12[i56]] == 0) {
                i55++;
            }
        }
        if (i55 > 1) {
            return new MetadataRepo((RegularImmutableList) null, h265RepFormatsAndIndices2, (H265RepFormatsAndIndices) null, (H265RepFormatsAndIndices) null);
        }
        int[] iArr17 = new int[i17];
        int[] iArr18 = new int[readUnsignedExpGolombCodedInt];
        if (vorbisBitArray.readBit()) {
            for (int i57 = 0; i57 < i17; i57++) {
                iArr17[i57] = vorbisBitArray.readBits(3);
            }
            i3 = i37;
        } else {
            i3 = i37;
            Arrays.fill(iArr17, 0, i17, i3);
        }
        int i58 = 0;
        while (i58 < readUnsignedExpGolombCodedInt) {
            boolean[][] zArr9 = zArr5;
            int[] iArr19 = iArr16;
            int[] iArr20 = iArr12;
            int i59 = 0;
            for (int i60 = 0; i60 < iArr4[i58]; i60++) {
                i59 = Math.max(i59, iArr17[((H265LayerInfo) build.get(iArr[i58][i60])).layerIdInVps]);
            }
            iArr18[i58] = i59 + 1;
            i58++;
            zArr5 = zArr9;
            iArr12 = iArr20;
            iArr16 = iArr19;
        }
        boolean[][] zArr10 = zArr5;
        int[] iArr21 = iArr16;
        int[] iArr22 = iArr12;
        if (vorbisBitArray.readBit()) {
            int i61 = 0;
            while (i61 < readBits) {
                int i62 = i61 + 1;
                for (int i63 = i62; i63 < i17; i63++) {
                    if (zArr4[i63][i61]) {
                        vorbisBitArray.skipBits(3);
                    }
                }
                i61 = i62;
            }
        }
        vorbisBitArray.skipBit();
        int readUnsignedExpGolombCodedInt3 = vorbisBitArray.readUnsignedExpGolombCodedInt() + 1;
        ImmutableList.Builder builder2 = ImmutableList.builder();
        builder2.add$1((Object) parseH265ProfileTierLevel);
        if (readUnsignedExpGolombCodedInt3 > 1) {
            H265ProfileTierLevel h265ProfileTierLevel = parseH265ProfileTierLevel2;
            builder2.add$1((Object) h265ProfileTierLevel);
            for (int i64 = 2; i64 < readUnsignedExpGolombCodedInt3; i64++) {
                h265ProfileTierLevel = parseH265ProfileTierLevel(vorbisBitArray, vorbisBitArray.readBit(), i3, h265ProfileTierLevel);
                builder2.add$1((Object) h265ProfileTierLevel);
            }
        }
        RegularImmutableList build2 = builder2.build();
        int readUnsignedExpGolombCodedInt4 = vorbisBitArray.readUnsignedExpGolombCodedInt() + readUnsignedExpGolombCodedInt;
        if (readUnsignedExpGolombCodedInt4 > readUnsignedExpGolombCodedInt) {
            return new MetadataRepo((RegularImmutableList) null, h265RepFormatsAndIndices2, (H265RepFormatsAndIndices) null, (H265RepFormatsAndIndices) null);
        }
        int readBits5 = vorbisBitArray.readBits(2);
        boolean[][] zArr11 = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, readUnsignedExpGolombCodedInt4, i20);
        int[] iArr23 = new int[readUnsignedExpGolombCodedInt4];
        int[] iArr24 = new int[readUnsignedExpGolombCodedInt4];
        int i65 = 0;
        while (i65 < readUnsignedExpGolombCodedInt) {
            int i66 = readUnsignedExpGolombCodedInt;
            iArr23[i65] = 0;
            iArr24[i65] = iArr7[i65];
            if (readBits5 == 0) {
                zArr2 = zArr4;
                iArr2 = iArr18;
                i10 = i17;
                Arrays.fill(zArr11[i65], 0, iArr4[i65], true);
                iArr23[i65] = iArr4[i65];
            } else {
                i10 = i17;
                zArr2 = zArr4;
                iArr2 = iArr18;
                if (readBits5 == 1) {
                    int i67 = iArr7[i65];
                    for (int i68 = 0; i68 < iArr4[i65]; i68++) {
                        zArr11[i65][i68] = iArr[i65][i68] == i67;
                    }
                    iArr23[i65] = 1;
                } else {
                    zArr11[0][0] = true;
                    iArr23[0] = 1;
                    i65++;
                    readUnsignedExpGolombCodedInt = i66;
                    zArr4 = zArr2;
                    iArr18 = iArr2;
                    i17 = i10;
                }
            }
            i65++;
            readUnsignedExpGolombCodedInt = i66;
            zArr4 = zArr2;
            iArr18 = iArr2;
            i17 = i10;
        }
        int i69 = i17;
        boolean[][] zArr12 = zArr4;
        int[] iArr25 = iArr18;
        int i70 = readUnsignedExpGolombCodedInt;
        int[] iArr26 = new int[i20];
        int i71 = 2;
        boolean[][] zArr13 = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, readUnsignedExpGolombCodedInt4, i20);
        int i72 = 0;
        int i73 = 1;
        while (i73 < readUnsignedExpGolombCodedInt4) {
            if (readBits5 == i71) {
                for (int i74 = 0; i74 < iArr4[i73]; i74++) {
                    zArr11[i73][i74] = vorbisBitArray.readBit();
                    int i75 = iArr23[i73];
                    boolean z8 = zArr11[i73][i74];
                    iArr23[i73] = i75 + (z8 ? 1 : 0);
                    if (z8) {
                        iArr24[i73] = iArr[i73][i74];
                    }
                }
            }
            if (i72 == 0 && iArr[i73][0] == 0 && zArr11[i73][0]) {
                for (int i76 = 1; i76 < iArr4[i73]; i76++) {
                    if (iArr[i73][i76] == i46 && zArr11[i73][i46]) {
                        i72 = i73;
                    }
                }
            }
            int i77 = 0;
            while (i77 < iArr4[i73]) {
                if (readUnsignedExpGolombCodedInt3 > 1) {
                    zArr13[i73][i77] = zArr11[i73][i77];
                    zArr = zArr11;
                    i7 = i46;
                    int log2 = DoubleMath.log2(readUnsignedExpGolombCodedInt3, RoundingMode.CEILING);
                    if (!zArr13[i73][i77]) {
                        H265LayerInfo h265LayerInfo = (H265LayerInfo) build.get(iArr[i73][i77]);
                        int i78 = 0;
                        while (i78 < i77) {
                            i8 = readUnsignedExpGolombCodedInt3;
                            i9 = readBits5;
                            if (zArr10[h265LayerInfo.layerIdInVps][((H265LayerInfo) build.get(iArr[i73][i78])).layerIdInVps]) {
                                zArr13[i73][i77] = true;
                                break;
                            }
                            i78++;
                            readBits5 = i9;
                            readUnsignedExpGolombCodedInt3 = i8;
                        }
                    }
                    i8 = readUnsignedExpGolombCodedInt3;
                    i9 = readBits5;
                    if (zArr13[i73][i77]) {
                        if (i72 <= 0 || i73 != i72) {
                            vorbisBitArray.skipBits(log2);
                        } else {
                            iArr26[i77] = vorbisBitArray.readBits(log2);
                        }
                    }
                } else {
                    i7 = i46;
                    i8 = readUnsignedExpGolombCodedInt3;
                    i9 = readBits5;
                    zArr = zArr11;
                }
                i77++;
                zArr11 = zArr;
                i46 = i7;
                readBits5 = i9;
                readUnsignedExpGolombCodedInt3 = i8;
            }
            int i79 = i46;
            int i80 = readUnsignedExpGolombCodedInt3;
            int i81 = readBits5;
            boolean[][] zArr14 = zArr11;
            if (iArr23[i73] == 1 && iArr21[iArr24[i73]] > 0) {
                vorbisBitArray.skipBit();
            }
            i73++;
            zArr11 = zArr14;
            i46 = i79;
            readBits5 = i81;
            readUnsignedExpGolombCodedInt3 = i80;
            i71 = 2;
        }
        if (i72 == 0) {
            return new MetadataRepo((RegularImmutableList) null, h265RepFormatsAndIndices2, (H265RepFormatsAndIndices) null, (H265RepFormatsAndIndices) null);
        }
        int readExpGolombCodeNum = vorbisBitArray.readExpGolombCodeNum();
        int i82 = readExpGolombCodeNum + 1;
        ImmutableList.Builder builderWithExpectedSize = ImmutableList.builderWithExpectedSize(i82);
        int[] iArr27 = new int[i69];
        for (int i83 = 0; i83 < i82; i83++) {
            int readBits6 = vorbisBitArray.readBits(16);
            int readBits7 = vorbisBitArray.readBits(16);
            if (vorbisBitArray.readBit()) {
                i4 = vorbisBitArray.readBits(2);
                if (i4 == 3) {
                    vorbisBitArray.skipBit();
                }
                i5 = vorbisBitArray.readBits(4);
                i6 = vorbisBitArray.readBits(4);
            } else {
                i4 = 0;
                i5 = 0;
                i6 = 0;
            }
            if (vorbisBitArray.readBit()) {
                int readExpGolombCodeNum2 = vorbisBitArray.readExpGolombCodeNum();
                int readExpGolombCodeNum3 = vorbisBitArray.readExpGolombCodeNum();
                int readExpGolombCodeNum4 = vorbisBitArray.readExpGolombCodeNum();
                int readExpGolombCodeNum5 = vorbisBitArray.readExpGolombCodeNum();
                readBits6 -= (readExpGolombCodeNum2 + readExpGolombCodeNum3) * ((i4 == 1 || i4 == 2) ? 2 : 1);
                readBits7 -= (readExpGolombCodeNum4 + readExpGolombCodeNum5) * (i4 == 1 ? 2 : 1);
            }
            builderWithExpectedSize.add(new H265RepFormat(i4, i5, i6, readBits6, readBits7));
        }
        if (i82 <= 1 || !vorbisBitArray.readBit()) {
            for (int i84 = 1; i84 < i69; i84++) {
                iArr27[i84] = Math.min(i84, readExpGolombCodeNum);
            }
        } else {
            int log22 = DoubleMath.log2(i82, RoundingMode.CEILING);
            for (int i85 = 1; i85 < i69; i85++) {
                iArr27[i85] = vorbisBitArray.readBits(log22);
            }
        }
        H265RepFormatsAndIndices h265RepFormatsAndIndices3 = new H265RepFormatsAndIndices(builderWithExpectedSize.build(), iArr27, 0);
        vorbisBitArray.skipBits(2);
        for (int i86 = 1; i86 < i69; i86++) {
            if (iArr21[iArr22[i86]] == 0) {
                vorbisBitArray.skipBit();
            }
        }
        for (int i87 = 1; i87 < readUnsignedExpGolombCodedInt4; i87++) {
            boolean readBit12 = vorbisBitArray.readBit();
            int i88 = 0;
            while (i88 < iArr25[i87]) {
                if ((i88 <= 0 || !readBit12) ? i88 == 0 : vorbisBitArray.readBit()) {
                    for (int i89 = 0; i89 < iArr4[i87]; i89++) {
                        if (zArr13[i87][i89]) {
                            vorbisBitArray.readExpGolombCodeNum();
                        }
                    }
                    vorbisBitArray.readExpGolombCodeNum();
                    vorbisBitArray.readExpGolombCodeNum();
                }
                i88++;
            }
        }
        int readExpGolombCodeNum6 = vorbisBitArray.readExpGolombCodeNum() + 2;
        if (vorbisBitArray.readBit()) {
            vorbisBitArray.skipBits(readExpGolombCodeNum6);
        } else {
            for (int i90 = 1; i90 < i69; i90++) {
                for (int i91 = 0; i91 < i90; i91++) {
                    if (zArr12[i90][i91]) {
                        vorbisBitArray.skipBits(readExpGolombCodeNum6);
                    }
                }
            }
        }
        int readExpGolombCodeNum7 = vorbisBitArray.readExpGolombCodeNum();
        for (int i92 = 1; i92 <= readExpGolombCodeNum7; i92++) {
            vorbisBitArray.skipBits(8);
        }
        if (vorbisBitArray.readBit()) {
            vorbisBitArray.byteAlign();
            if (!vorbisBitArray.readBit() ? vorbisBitArray.readBit() : true) {
                vorbisBitArray.skipBit();
            }
            boolean readBit13 = vorbisBitArray.readBit();
            boolean readBit14 = vorbisBitArray.readBit();
            if (readBit13 || readBit14) {
                for (int i93 = 0; i93 < i70; i93++) {
                    for (int i94 = 0; i94 < iArr25[i93]; i94++) {
                        boolean readBit15 = readBit13 ? vorbisBitArray.readBit() : false;
                        boolean readBit16 = readBit14 ? vorbisBitArray.readBit() : false;
                        if (readBit15) {
                            vorbisBitArray.skipBits(32);
                        }
                        if (readBit16) {
                            vorbisBitArray.skipBits(18);
                        }
                    }
                }
            }
            boolean readBit17 = vorbisBitArray.readBit();
            int readBits8 = readBit17 ? vorbisBitArray.readBits(4) + 1 : i69;
            ImmutableList.Builder builderWithExpectedSize2 = ImmutableList.builderWithExpectedSize(readBits8);
            int[] iArr28 = new int[i69];
            for (int i95 = 0; i95 < readBits8; i95++) {
                vorbisBitArray.skipBits(3);
                int i96 = vorbisBitArray.readBit() ? 1 : 2;
                int isoColorPrimariesToColorSpace = ColorInfo.isoColorPrimariesToColorSpace(vorbisBitArray.readBits(8));
                int isoTransferCharacteristicsToColorTransfer = ColorInfo.isoTransferCharacteristicsToColorTransfer(vorbisBitArray.readBits(8));
                vorbisBitArray.skipBits(8);
                builderWithExpectedSize2.add(new H265VideoSignalInfo(isoColorPrimariesToColorSpace, i96, isoTransferCharacteristicsToColorTransfer));
            }
            if (readBit17 && readBits8 > 1) {
                for (int i97 = 0; i97 < i69; i97++) {
                    iArr28[i97] = vorbisBitArray.readBits(4);
                }
            }
            h265RepFormatsAndIndices = new H265RepFormatsAndIndices(builderWithExpectedSize2.build(), iArr28, 2);
        } else {
            h265RepFormatsAndIndices = null;
        }
        return new MetadataRepo(build, new H265RepFormatsAndIndices(build2, iArr26, 1), h265RepFormatsAndIndices3, h265RepFormatsAndIndices);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x025b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SpsData parseSpsNalUnit(byte[] bArr, int i, int i2) {
        int readExpGolombCodeNum;
        boolean z;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z2;
        boolean readBit;
        int i8;
        float f;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean readBit2;
        boolean readBit3;
        int i15;
        int i16;
        VorbisBitArray vorbisBitArray = new VorbisBitArray(bArr, i + 1, i2);
        int readBits = vorbisBitArray.readBits(8);
        int readBits2 = vorbisBitArray.readBits(8);
        int readBits3 = vorbisBitArray.readBits(8);
        int readExpGolombCodeNum2 = vorbisBitArray.readExpGolombCodeNum();
        if (readBits == 100 || readBits == 110 || readBits == 122 || readBits == 244 || readBits == 44 || readBits == 83 || readBits == 86 || readBits == 118 || readBits == 128 || readBits == 138) {
            readExpGolombCodeNum = vorbisBitArray.readExpGolombCodeNum();
            boolean readBit4 = readExpGolombCodeNum == 3 ? vorbisBitArray.readBit() : false;
            int readExpGolombCodeNum3 = vorbisBitArray.readExpGolombCodeNum();
            int readExpGolombCodeNum4 = vorbisBitArray.readExpGolombCodeNum();
            vorbisBitArray.skipBit();
            if (vorbisBitArray.readBit()) {
                int i17 = readExpGolombCodeNum == 3 ? 12 : 8;
                int i18 = 0;
                while (i18 < i17) {
                    if (vorbisBitArray.readBit()) {
                        int i19 = i18 < 6 ? 16 : 64;
                        int i20 = 8;
                        int i21 = 8;
                        for (int i22 = 0; i22 < i19; i22++) {
                            if (i20 != 0) {
                                i20 = ((vorbisBitArray.readSignedExpGolombCodedInt() + i21) + 256) % 256;
                            }
                            if (i20 != 0) {
                                i21 = i20;
                            }
                        }
                    }
                    i18++;
                }
            }
            z = readBit4;
            i3 = readExpGolombCodeNum3;
            i4 = readExpGolombCodeNum4;
        } else {
            readExpGolombCodeNum = 1;
            i3 = 0;
            i4 = 0;
            z = false;
        }
        int readExpGolombCodeNum5 = vorbisBitArray.readExpGolombCodeNum() + 4;
        int readExpGolombCodeNum6 = vorbisBitArray.readExpGolombCodeNum();
        if (readExpGolombCodeNum6 == 0) {
            i5 = readExpGolombCodeNum6;
            i6 = readExpGolombCodeNum;
            i7 = vorbisBitArray.readExpGolombCodeNum() + 4;
        } else {
            if (readExpGolombCodeNum6 == 1) {
                boolean readBit5 = vorbisBitArray.readBit();
                vorbisBitArray.readSignedExpGolombCodedInt();
                vorbisBitArray.readSignedExpGolombCodedInt();
                i5 = readExpGolombCodeNum6;
                long readExpGolombCodeNum7 = vorbisBitArray.readExpGolombCodeNum();
                i6 = readExpGolombCodeNum;
                for (int i23 = 0; i23 < readExpGolombCodeNum7; i23++) {
                    vorbisBitArray.readExpGolombCodeNum();
                }
                z2 = readBit5;
                i7 = 0;
                vorbisBitArray.readExpGolombCodeNum();
                vorbisBitArray.skipBit();
                int readExpGolombCodeNum8 = vorbisBitArray.readExpGolombCodeNum() + 1;
                int readExpGolombCodeNum9 = vorbisBitArray.readExpGolombCodeNum() + 1;
                readBit = vorbisBitArray.readBit();
                int i24 = 2 - (readBit ? 1 : 0);
                int i25 = readExpGolombCodeNum9 * i24;
                if (!readBit) {
                    vorbisBitArray.skipBit();
                }
                vorbisBitArray.skipBit();
                int i26 = readExpGolombCodeNum8 * 16;
                int i27 = i25 * 16;
                if (!vorbisBitArray.readBit()) {
                    int readExpGolombCodeNum10 = vorbisBitArray.readExpGolombCodeNum();
                    int readExpGolombCodeNum11 = vorbisBitArray.readExpGolombCodeNum();
                    int readExpGolombCodeNum12 = vorbisBitArray.readExpGolombCodeNum();
                    int readExpGolombCodeNum13 = vorbisBitArray.readExpGolombCodeNum();
                    if (i6 == 0) {
                        i15 = 1;
                    } else {
                        int i28 = i6;
                        if (i28 == 3) {
                            i16 = 1;
                            i15 = 1;
                        } else {
                            i15 = 2;
                            i16 = 1;
                        }
                        i24 *= i28 == i16 ? 2 : i16;
                    }
                    i26 -= (readExpGolombCodeNum10 + readExpGolombCodeNum11) * i15;
                    i27 -= (readExpGolombCodeNum12 + readExpGolombCodeNum13) * i24;
                }
                int i29 = ((readBits != 44 || readBits == 86 || readBits == 100 || readBits == 110 || readBits == 122 || readBits == 244) && (readBits2 & 16) != 0) ? 0 : 16;
                float f2 = 1.0f;
                if (vorbisBitArray.readBit()) {
                    i8 = i29;
                    f = 1.0f;
                    i9 = -1;
                    i10 = -1;
                    i11 = -1;
                } else {
                    if (vorbisBitArray.readBit()) {
                        int readBits4 = vorbisBitArray.readBits(8);
                        if (readBits4 == 255) {
                            int readBits5 = vorbisBitArray.readBits(16);
                            int readBits6 = vorbisBitArray.readBits(16);
                            if (readBits5 != 0 && readBits6 != 0) {
                                f2 = readBits5 / readBits6;
                            }
                        } else if (readBits4 < 17) {
                            f2 = ASPECT_RATIO_IDC_VALUES[readBits4];
                        } else {
                            ErrorCode$EnumUnboxingLocalUtility.m(readBits4, "Unexpected aspect_ratio_idc value: ", "NalUnitUtil");
                        }
                    }
                    if (vorbisBitArray.readBit()) {
                        vorbisBitArray.skipBit();
                    }
                    if (vorbisBitArray.readBit()) {
                        vorbisBitArray.skipBits(3);
                        i12 = vorbisBitArray.readBit() ? 1 : 2;
                        if (vorbisBitArray.readBit()) {
                            int readBits7 = vorbisBitArray.readBits(8);
                            int readBits8 = vorbisBitArray.readBits(8);
                            vorbisBitArray.skipBits(8);
                            i14 = ColorInfo.isoColorPrimariesToColorSpace(readBits7);
                            i13 = ColorInfo.isoTransferCharacteristicsToColorTransfer(readBits8);
                            if (vorbisBitArray.readBit()) {
                                vorbisBitArray.readExpGolombCodeNum();
                                vorbisBitArray.readExpGolombCodeNum();
                            }
                            int i30 = i12;
                            if (vorbisBitArray.readBit()) {
                                vorbisBitArray.skipBits(65);
                            }
                            readBit2 = vorbisBitArray.readBit();
                            if (readBit2) {
                                skipHrdParameters(vorbisBitArray);
                            }
                            readBit3 = vorbisBitArray.readBit();
                            if (readBit3) {
                                skipHrdParameters(vorbisBitArray);
                            }
                            if (!readBit2 || readBit3) {
                                vorbisBitArray.skipBit();
                            }
                            vorbisBitArray.skipBit();
                            if (vorbisBitArray.readBit()) {
                                i9 = i30;
                                i11 = i13;
                                i10 = i14;
                                i8 = i29;
                                f = f2;
                            } else {
                                vorbisBitArray.skipBit();
                                vorbisBitArray.readExpGolombCodeNum();
                                vorbisBitArray.readExpGolombCodeNum();
                                vorbisBitArray.readExpGolombCodeNum();
                                vorbisBitArray.readExpGolombCodeNum();
                                int readExpGolombCodeNum14 = vorbisBitArray.readExpGolombCodeNum();
                                vorbisBitArray.readExpGolombCodeNum();
                                i8 = readExpGolombCodeNum14;
                                i11 = i13;
                                i10 = i14;
                                f = f2;
                                i9 = i30;
                            }
                        }
                    } else {
                        i12 = -1;
                    }
                    i13 = -1;
                    i14 = -1;
                    if (vorbisBitArray.readBit()) {
                    }
                    int i302 = i12;
                    if (vorbisBitArray.readBit()) {
                    }
                    readBit2 = vorbisBitArray.readBit();
                    if (readBit2) {
                    }
                    readBit3 = vorbisBitArray.readBit();
                    if (readBit3) {
                    }
                    if (!readBit2) {
                    }
                    vorbisBitArray.skipBit();
                    vorbisBitArray.skipBit();
                    if (vorbisBitArray.readBit()) {
                    }
                }
                return new SpsData(readBits, readBits2, readBits3, readExpGolombCodeNum2, i26, i27, f, i3, i4, z, readBit, readExpGolombCodeNum5, i5, i7, z2, i10, i9, i11, i8);
            }
            i5 = readExpGolombCodeNum6;
            i6 = readExpGolombCodeNum;
            i7 = 0;
        }
        z2 = false;
        vorbisBitArray.readExpGolombCodeNum();
        vorbisBitArray.skipBit();
        int readExpGolombCodeNum82 = vorbisBitArray.readExpGolombCodeNum() + 1;
        int readExpGolombCodeNum92 = vorbisBitArray.readExpGolombCodeNum() + 1;
        readBit = vorbisBitArray.readBit();
        int i242 = 2 - (readBit ? 1 : 0);
        int i252 = readExpGolombCodeNum92 * i242;
        if (!readBit) {
        }
        vorbisBitArray.skipBit();
        int i262 = readExpGolombCodeNum82 * 16;
        int i272 = i252 * 16;
        if (!vorbisBitArray.readBit()) {
        }
        if (readBits != 44) {
        }
        float f22 = 1.0f;
        if (vorbisBitArray.readBit()) {
        }
        return new SpsData(readBits, readBits2, readBits3, readExpGolombCodeNum2, i262, i272, f, i3, i4, z, readBit, readExpGolombCodeNum5, i5, i7, z2, i10, i9, i11, i8);
    }

    public static void skipHrdParameters(VorbisBitArray vorbisBitArray) {
        int readExpGolombCodeNum = vorbisBitArray.readExpGolombCodeNum() + 1;
        vorbisBitArray.skipBits(8);
        for (int i = 0; i < readExpGolombCodeNum; i++) {
            vorbisBitArray.readExpGolombCodeNum();
            vorbisBitArray.readExpGolombCodeNum();
            vorbisBitArray.skipBit();
        }
        vorbisBitArray.skipBits(20);
    }

    public static int unescapeStream(int i, byte[] bArr) {
        int i2;
        synchronized (scratchEscapePositionsLock) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i) {
                while (true) {
                    if (i3 >= i - 2) {
                        i3 = i;
                        break;
                    }
                    try {
                        if (bArr[i3] == 0 && bArr[i3 + 1] == 0 && bArr[i3 + 2] == 3) {
                            break;
                        }
                        i3++;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i3 < i) {
                    int[] iArr = scratchEscapePositions;
                    if (iArr.length <= i4) {
                        scratchEscapePositions = Arrays.copyOf(iArr, iArr.length * 2);
                    }
                    scratchEscapePositions[i4] = i3;
                    i3 += 3;
                    i4++;
                }
            }
            i2 = i - i4;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < i4; i7++) {
                int i8 = scratchEscapePositions[i7] - i6;
                System.arraycopy(bArr, i6, bArr, i5, i8);
                int i9 = i5 + i8;
                int i10 = i9 + 1;
                bArr[i9] = 0;
                i5 = i9 + 2;
                bArr[i10] = 0;
                i6 += i8 + 3;
            }
            System.arraycopy(bArr, i6, bArr, i5, i2 - i5);
        }
        return i2;
    }
}
