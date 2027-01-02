package androidx.media3.extractor.text.dvb;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.VorbisBitArray;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.SubtitleParser;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import java.util.ArrayList;
import java.util.List;
import okhttp3.internal.http2.Huffman;

/* loaded from: classes.dex */
public final class DvbParser implements SubtitleParser {
    public static final byte[] defaultMap2To4 = {0, 7, 8, 15};
    public static final byte[] defaultMap2To8 = {0, 119, -120, -1};
    public static final byte[] defaultMap4To8 = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    public Bitmap bitmap;
    public final Canvas canvas;
    public final ClutDefinition defaultClutDefinition;
    public final DisplayDefinition defaultDisplayDefinition;
    public final Paint defaultPaint;
    public final Paint fillRegionPaint;
    public final SubtitleService subtitleService;

    public final class ClutDefinition {
        public final int[] clutEntries2Bit;
        public final int[] clutEntries4Bit;
        public final int[] clutEntries8Bit;
        public final int id;

        public ClutDefinition(int i, int[] iArr, int[] iArr2, int[] iArr3) {
            this.id = i;
            this.clutEntries2Bit = iArr;
            this.clutEntries4Bit = iArr2;
            this.clutEntries8Bit = iArr3;
        }
    }

    public final class DisplayDefinition {
        public final int height;
        public final int horizontalPositionMaximum;
        public final int horizontalPositionMinimum;
        public final int verticalPositionMaximum;
        public final int verticalPositionMinimum;
        public final int width;

        public DisplayDefinition(int i, int i2, int i3, int i4, int i5, int i6) {
            this.width = i;
            this.height = i2;
            this.horizontalPositionMinimum = i3;
            this.horizontalPositionMaximum = i4;
            this.verticalPositionMinimum = i5;
            this.verticalPositionMaximum = i6;
        }
    }

    public final class ObjectData {
        public final byte[] bottomFieldData;
        public final int id;
        public final boolean nonModifyingColorFlag;
        public final byte[] topFieldData;

        public ObjectData(int i, boolean z, byte[] bArr, byte[] bArr2) {
            this.id = i;
            this.nonModifyingColorFlag = z;
            this.topFieldData = bArr;
            this.bottomFieldData = bArr2;
        }
    }

    public final class PageRegion {
        public final int horizontalAddress;
        public final int verticalAddress;

        public PageRegion(int i, int i2) {
            this.horizontalAddress = i;
            this.verticalAddress = i2;
        }
    }

    public final class RegionComposition {
        public final int clutId;
        public final int depth;
        public final boolean fillFlag;
        public final int height;
        public final int id;
        public final int pixelCode2Bit;
        public final int pixelCode4Bit;
        public final int pixelCode8Bit;
        public final SparseArray regionObjects;
        public final int width;

        public RegionComposition(int i, boolean z, int i2, int i3, int i4, int i5, int i6, int i7, int i8, SparseArray sparseArray) {
            this.id = i;
            this.fillFlag = z;
            this.width = i2;
            this.height = i3;
            this.depth = i4;
            this.clutId = i5;
            this.pixelCode8Bit = i6;
            this.pixelCode4Bit = i7;
            this.pixelCode2Bit = i8;
            this.regionObjects = sparseArray;
        }
    }

    public final class RegionObject {
        public final int horizontalPosition;
        public final int verticalPosition;

        public RegionObject(int i, int i2) {
            this.horizontalPosition = i;
            this.verticalPosition = i2;
        }
    }

    public final class SubtitleService {
        public final int ancillaryPageId;
        public DisplayDefinition displayDefinition;
        public Huffman.Node pageComposition;
        public final int subtitlePageId;
        public final SparseArray regions = new SparseArray();
        public final SparseArray cluts = new SparseArray();
        public final SparseArray objects = new SparseArray();
        public final SparseArray ancillaryCluts = new SparseArray();
        public final SparseArray ancillaryObjects = new SparseArray();

        public SubtitleService(int i, int i2) {
            this.subtitlePageId = i;
            this.ancillaryPageId = i2;
        }
    }

    public DvbParser(List list) {
        ParsableByteArray parsableByteArray = new ParsableByteArray((byte[]) list.get(0));
        int readUnsignedShort = parsableByteArray.readUnsignedShort();
        int readUnsignedShort2 = parsableByteArray.readUnsignedShort();
        Paint paint = new Paint();
        this.defaultPaint = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.fillRegionPaint = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.canvas = new Canvas();
        this.defaultDisplayDefinition = new DisplayDefinition(719, 575, 0, 719, 0, 575);
        this.defaultClutDefinition = new ClutDefinition(0, new int[]{0, -1, -16777216, -8421505}, generateDefault4BitClutEntries(), generateDefault8BitClutEntries());
        this.subtitleService = new SubtitleService(readUnsignedShort, readUnsignedShort2);
    }

    public static byte[] buildClutMapTable(int i, int i2, VorbisBitArray vorbisBitArray) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) vorbisBitArray.readBits(i2);
        }
        return bArr;
    }

    public static int[] generateDefault4BitClutEntries() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            if (i < 8) {
                iArr[i] = getColor(255, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                iArr[i] = getColor(255, (i & 1) != 0 ? 127 : 0, (i & 2) != 0 ? 127 : 0, (i & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    public static int[] generateDefault8BitClutEntries() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i = 0; i < 256; i++) {
            if (i < 8) {
                iArr[i] = getColor(63, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) == 0 ? 0 : 255);
            } else {
                int i2 = i & 136;
                if (i2 == 0) {
                    iArr[i] = getColor(255, ((i & 1) != 0 ? 85 : 0) + ((i & 16) != 0 ? 170 : 0), ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0), ((i & 4) == 0 ? 0 : 85) + ((i & 64) == 0 ? 0 : 170));
                } else if (i2 == 8) {
                    iArr[i] = getColor(127, ((i & 1) != 0 ? 85 : 0) + ((i & 16) != 0 ? 170 : 0), ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0), ((i & 4) == 0 ? 0 : 85) + ((i & 64) == 0 ? 0 : 170));
                } else if (i2 == 128) {
                    iArr[i] = getColor(255, ((i & 1) != 0 ? 43 : 0) + 127 + ((i & 16) != 0 ? 85 : 0), ((i & 2) != 0 ? 43 : 0) + 127 + ((i & 32) != 0 ? 85 : 0), ((i & 4) == 0 ? 0 : 43) + 127 + ((i & 64) == 0 ? 0 : 85));
                } else if (i2 == 136) {
                    iArr[i] = getColor(255, ((i & 1) != 0 ? 43 : 0) + ((i & 16) != 0 ? 85 : 0), ((i & 2) != 0 ? 43 : 0) + ((i & 32) != 0 ? 85 : 0), ((i & 4) == 0 ? 0 : 43) + ((i & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static int getColor(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0224 A[LOOP:3: B:89:0x0172->B:100:0x0224, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:101:0x021f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01f1 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void paintPixelDataSubBlock(byte[] bArr, int[] iArr, int i, int i2, int i3, Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        int i4;
        int i5;
        int readBits;
        char c;
        char c2;
        int i6;
        int i7;
        int i8;
        byte[] bArr4;
        int i9;
        boolean z;
        int readBits2;
        int readBits3;
        int i10;
        int i11;
        int i12;
        int readBits4;
        int i13;
        VorbisBitArray vorbisBitArray = new VorbisBitArray(bArr.length, bArr);
        int i14 = i2;
        int i15 = i3;
        byte[] bArr5 = null;
        byte[] bArr6 = null;
        byte[] bArr7 = null;
        while (vorbisBitArray.bitsLeft() != 0) {
            int i16 = 8;
            int readBits5 = vorbisBitArray.readBits(8);
            if (readBits5 != 240) {
                int i17 = 1;
                int i18 = 3;
                int i19 = 4;
                switch (readBits5) {
                    case 16:
                        int i20 = 1;
                        if (i == 3) {
                            bArr3 = bArr5 == null ? defaultMap2To8 : bArr5;
                        } else if (i == 2) {
                            bArr3 = bArr7 == null ? defaultMap2To4 : bArr7;
                        } else {
                            bArr2 = null;
                            i4 = i14;
                            i5 = 0;
                            while (true) {
                                readBits = vorbisBitArray.readBits(2);
                                if (readBits == 0) {
                                    i7 = i20;
                                    i6 = i5;
                                } else if (vorbisBitArray.readBit()) {
                                    i6 = i5;
                                    i7 = vorbisBitArray.readBits(3) + 3;
                                    readBits = vorbisBitArray.readBits(2);
                                } else if (vorbisBitArray.readBit()) {
                                    i7 = i20;
                                    i6 = i5;
                                    readBits = 0;
                                } else {
                                    int readBits6 = vorbisBitArray.readBits(2);
                                    if (readBits6 == 0) {
                                        c = 4;
                                        c2 = '\b';
                                        i6 = i20;
                                        readBits = 0;
                                        i7 = 0;
                                    } else if (readBits6 == i20) {
                                        c = 4;
                                        c2 = '\b';
                                        i6 = i5;
                                        i7 = 2;
                                        readBits = 0;
                                    } else if (readBits6 == 2) {
                                        c = 4;
                                        c2 = '\b';
                                        i6 = i5;
                                        i7 = vorbisBitArray.readBits(4) + 12;
                                        readBits = vorbisBitArray.readBits(2);
                                    } else if (readBits6 != 3) {
                                        i6 = i5;
                                        readBits = 0;
                                        i7 = 0;
                                    } else {
                                        c2 = '\b';
                                        i6 = i5;
                                        i7 = vorbisBitArray.readBits(8) + 29;
                                        readBits = vorbisBitArray.readBits(2);
                                        c = 4;
                                    }
                                    if (i7 != 0 || paint == null) {
                                        i8 = i4;
                                    } else {
                                        if (bArr2 != 0) {
                                            readBits = bArr2[readBits];
                                        }
                                        paint.setColor(iArr[readBits]);
                                        i8 = i4;
                                        canvas.drawRect(i4, i15, i4 + i7, i15 + 1, paint);
                                    }
                                    i4 = i8 + i7;
                                    if (i6 != 0) {
                                        vorbisBitArray.byteAlign();
                                        break;
                                    } else {
                                        i5 = i6;
                                        i20 = 1;
                                    }
                                }
                                c = 4;
                                c2 = '\b';
                                if (i7 != 0) {
                                }
                                i8 = i4;
                                i4 = i8 + i7;
                                if (i6 != 0) {
                                }
                            }
                        }
                        bArr2 = bArr3;
                        i4 = i14;
                        i5 = 0;
                        while (true) {
                            readBits = vorbisBitArray.readBits(2);
                            if (readBits == 0) {
                            }
                            c = 4;
                            c2 = '\b';
                            if (i7 != 0) {
                            }
                            i8 = i4;
                            i4 = i8 + i7;
                            if (i6 != 0) {
                            }
                            i5 = i6;
                            i20 = 1;
                        }
                    case 17:
                        if (i == 3) {
                            bArr4 = bArr6 == null ? defaultMap4To8 : bArr6;
                        } else {
                            bArr4 = null;
                        }
                        i4 = i14;
                        boolean z2 = false;
                        while (true) {
                            int readBits7 = vorbisBitArray.readBits(i19);
                            if (readBits7 != 0) {
                                i9 = 1;
                                z = z2;
                            } else if (vorbisBitArray.readBit()) {
                                if (vorbisBitArray.readBit()) {
                                    int readBits8 = vorbisBitArray.readBits(2);
                                    if (readBits8 == 0) {
                                        i9 = 1;
                                        z = z2;
                                    } else if (readBits8 == 1) {
                                        z = z2;
                                        i9 = 2;
                                    } else if (readBits8 == 2) {
                                        readBits2 = vorbisBitArray.readBits(i19) + 9;
                                        readBits3 = vorbisBitArray.readBits(i19);
                                    } else if (readBits8 != i18) {
                                        z = z2;
                                        readBits7 = 0;
                                        i9 = 0;
                                    } else {
                                        readBits2 = vorbisBitArray.readBits(i16) + 25;
                                        readBits3 = vorbisBitArray.readBits(i19);
                                    }
                                    readBits7 = 0;
                                } else {
                                    readBits2 = vorbisBitArray.readBits(2) + i19;
                                    readBits3 = vorbisBitArray.readBits(i19);
                                }
                                z = z2;
                                i9 = readBits2;
                                readBits7 = readBits3;
                            } else {
                                int readBits9 = vorbisBitArray.readBits(i18);
                                if (readBits9 != 0) {
                                    z = z2;
                                    i9 = readBits9 + 2;
                                    readBits7 = 0;
                                } else {
                                    z = true;
                                    readBits7 = 0;
                                    i9 = 0;
                                }
                            }
                            if (i9 == 0 || paint == null) {
                                i10 = i18;
                                i11 = i4;
                            } else {
                                if (bArr4 != 0) {
                                    readBits7 = bArr4[readBits7];
                                }
                                paint.setColor(iArr[readBits7]);
                                i10 = i18;
                                i11 = i4;
                                canvas.drawRect(i4, i15, i4 + i9, i15 + 1, paint);
                            }
                            i4 = i11 + i9;
                            if (z) {
                                vorbisBitArray.byteAlign();
                                break;
                            } else {
                                i18 = i10;
                                z2 = z;
                                i19 = 4;
                                i16 = 8;
                            }
                        }
                    case 18:
                        int i21 = i14;
                        int i22 = 0;
                        while (true) {
                            int readBits10 = vorbisBitArray.readBits(8);
                            if (readBits10 != 0) {
                                i12 = i22;
                                readBits4 = i17;
                            } else if (vorbisBitArray.readBit()) {
                                i12 = i22;
                                readBits4 = vorbisBitArray.readBits(7);
                                readBits10 = vorbisBitArray.readBits(8);
                            } else {
                                int readBits11 = vorbisBitArray.readBits(7);
                                if (readBits11 != 0) {
                                    i12 = i22;
                                    readBits4 = readBits11;
                                    readBits10 = 0;
                                } else {
                                    i12 = i17;
                                    readBits10 = 0;
                                    readBits4 = 0;
                                }
                            }
                            if (readBits4 == 0 || paint == null) {
                                i13 = i17;
                            } else {
                                paint.setColor(iArr[readBits10]);
                                i13 = i17;
                                canvas.drawRect(i21, i15, i21 + readBits4, i15 + 1, paint);
                            }
                            i21 += readBits4;
                            if (i12 != 0) {
                                i14 = i21;
                                continue;
                            } else {
                                i17 = i13;
                                i22 = i12;
                            }
                        }
                    default:
                        switch (readBits5) {
                            case 32:
                                bArr7 = buildClutMapTable(4, 4, vorbisBitArray);
                                break;
                            case 33:
                                bArr5 = buildClutMapTable(4, 8, vorbisBitArray);
                                break;
                            case 34:
                                bArr6 = buildClutMapTable(16, 8, vorbisBitArray);
                                break;
                            default:
                                continue;
                        }
                }
                i14 = i4;
            } else {
                i15 += 2;
                i14 = i2;
            }
        }
    }

    public static ClutDefinition parseClutDefinition(VorbisBitArray vorbisBitArray, int i) {
        int readBits;
        int i2;
        int readBits2;
        int i3;
        int i4;
        int i5 = 8;
        int readBits3 = vorbisBitArray.readBits(8);
        vorbisBitArray.skipBits(8);
        int i6 = 2;
        int i7 = i - 2;
        int i8 = 0;
        int[] iArr = {0, -1, -16777216, -8421505};
        int[] generateDefault4BitClutEntries = generateDefault4BitClutEntries();
        int[] generateDefault8BitClutEntries = generateDefault8BitClutEntries();
        while (i7 > 0) {
            int readBits4 = vorbisBitArray.readBits(i5);
            int readBits5 = vorbisBitArray.readBits(i5);
            int[] iArr2 = (readBits5 & 128) != 0 ? iArr : (readBits5 & 64) != 0 ? generateDefault4BitClutEntries : generateDefault8BitClutEntries;
            if ((readBits5 & 1) != 0) {
                i3 = vorbisBitArray.readBits(i5);
                i4 = vorbisBitArray.readBits(i5);
                readBits = vorbisBitArray.readBits(i5);
                readBits2 = vorbisBitArray.readBits(i5);
                i2 = i7 - 6;
            } else {
                int readBits6 = vorbisBitArray.readBits(6) << i6;
                int readBits7 = vorbisBitArray.readBits(4) << 4;
                readBits = vorbisBitArray.readBits(4) << 4;
                i2 = i7 - 4;
                readBits2 = vorbisBitArray.readBits(i6) << 6;
                i3 = readBits6;
                i4 = readBits7;
            }
            if (i3 == 0) {
                i4 = i8;
                readBits = i4;
                readBits2 = 255;
            }
            double d = i3;
            double d2 = i4 - 128;
            double d3 = readBits - 128;
            iArr2[readBits4] = getColor((byte) (255 - (readBits2 & 255)), Util.constrainValue((int) ((1.402d * d2) + d), 0, 255), Util.constrainValue((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255), Util.constrainValue((int) ((d3 * 1.772d) + d), 0, 255));
            i7 = i2;
            i8 = 0;
            readBits3 = readBits3;
            generateDefault8BitClutEntries = generateDefault8BitClutEntries;
            i5 = 8;
            i6 = 2;
        }
        return new ClutDefinition(readBits3, iArr, generateDefault4BitClutEntries, generateDefault8BitClutEntries);
    }

    public static ObjectData parseObjectData(VorbisBitArray vorbisBitArray) {
        byte[] bArr;
        int readBits = vorbisBitArray.readBits(16);
        vorbisBitArray.skipBits(4);
        int readBits2 = vorbisBitArray.readBits(2);
        boolean readBit = vorbisBitArray.readBit();
        vorbisBitArray.skipBits(1);
        byte[] bArr2 = Util.EMPTY_BYTE_ARRAY;
        if (readBits2 == 1) {
            vorbisBitArray.skipBits(vorbisBitArray.readBits(8) * 16);
        } else if (readBits2 == 0) {
            int readBits3 = vorbisBitArray.readBits(16);
            int readBits4 = vorbisBitArray.readBits(16);
            if (readBits3 > 0) {
                bArr2 = new byte[readBits3];
                vorbisBitArray.readBytes(readBits3, bArr2);
            }
            if (readBits4 > 0) {
                bArr = new byte[readBits4];
                vorbisBitArray.readBytes(readBits4, bArr);
                return new ObjectData(readBits, readBit, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new ObjectData(readBits, readBit, bArr2, bArr);
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public final int getCueReplacementBehavior() {
        return 2;
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public final void parse(byte[] bArr, int i, int i2, SubtitleParser.OutputOptions outputOptions, Consumer consumer) {
        SubtitleService subtitleService;
        CuesWithTiming cuesWithTiming;
        int i3;
        char c;
        int i4;
        DisplayDefinition displayDefinition;
        ArrayList arrayList;
        int i5;
        SubtitleService subtitleService2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        RegionComposition regionComposition;
        RegionComposition regionComposition2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15 = 8;
        VorbisBitArray vorbisBitArray = new VorbisBitArray(i + i2, bArr);
        vorbisBitArray.setPosition(i);
        while (true) {
            int bitsLeft = vorbisBitArray.bitsLeft();
            subtitleService = this.subtitleService;
            if (bitsLeft >= 48 && vorbisBitArray.readBits(i15) == 15) {
                int readBits = vorbisBitArray.readBits(i15);
                int i16 = 16;
                int readBits2 = vorbisBitArray.readBits(16);
                int readBits3 = vorbisBitArray.readBits(16);
                int bytePosition = vorbisBitArray.getBytePosition() + readBits3;
                if (readBits3 * 8 > vorbisBitArray.bitsLeft()) {
                    Log.w("DvbParser", "Data field length exceeds limit");
                    vorbisBitArray.skipBits(vorbisBitArray.bitsLeft());
                } else {
                    switch (readBits) {
                        case 16:
                            if (readBits2 == subtitleService.subtitlePageId) {
                                Huffman.Node node = subtitleService.pageComposition;
                                vorbisBitArray.readBits(i15);
                                int readBits4 = vorbisBitArray.readBits(4);
                                int readBits5 = vorbisBitArray.readBits(2);
                                vorbisBitArray.skipBits(2);
                                int i17 = readBits3 - 2;
                                SparseArray sparseArray = new SparseArray();
                                while (i17 > 0) {
                                    int readBits6 = vorbisBitArray.readBits(i15);
                                    vorbisBitArray.skipBits(i15);
                                    i17 -= 6;
                                    sparseArray.put(readBits6, new PageRegion(vorbisBitArray.readBits(16), vorbisBitArray.readBits(16)));
                                    i15 = 8;
                                }
                                Huffman.Node node2 = new Huffman.Node(readBits4, readBits5, sparseArray);
                                if (readBits5 == 0) {
                                    if (node != null && node.symbol != readBits4) {
                                        subtitleService.pageComposition = node2;
                                        break;
                                    }
                                } else {
                                    subtitleService.pageComposition = node2;
                                    subtitleService.regions.clear();
                                    subtitleService.cluts.clear();
                                    subtitleService.objects.clear();
                                    break;
                                }
                            }
                            break;
                        case 17:
                            Huffman.Node node3 = subtitleService.pageComposition;
                            if (readBits2 == subtitleService.subtitlePageId && node3 != null) {
                                int readBits7 = vorbisBitArray.readBits(i15);
                                vorbisBitArray.skipBits(4);
                                boolean readBit = vorbisBitArray.readBit();
                                vorbisBitArray.skipBits(3);
                                int readBits8 = vorbisBitArray.readBits(16);
                                int readBits9 = vorbisBitArray.readBits(16);
                                vorbisBitArray.readBits(3);
                                int readBits10 = vorbisBitArray.readBits(3);
                                vorbisBitArray.skipBits(2);
                                int readBits11 = vorbisBitArray.readBits(i15);
                                int readBits12 = vorbisBitArray.readBits(i15);
                                int readBits13 = vorbisBitArray.readBits(4);
                                int readBits14 = vorbisBitArray.readBits(2);
                                vorbisBitArray.skipBits(2);
                                int i18 = readBits3 - 10;
                                SparseArray sparseArray2 = new SparseArray();
                                while (i18 > 0) {
                                    int readBits15 = vorbisBitArray.readBits(i16);
                                    int readBits16 = vorbisBitArray.readBits(2);
                                    vorbisBitArray.readBits(2);
                                    int readBits17 = vorbisBitArray.readBits(12);
                                    vorbisBitArray.skipBits(4);
                                    int readBits18 = vorbisBitArray.readBits(12);
                                    int i19 = i18 - 6;
                                    if (readBits16 == 1 || readBits16 == 2) {
                                        vorbisBitArray.readBits(i15);
                                        vorbisBitArray.readBits(i15);
                                        i18 -= 8;
                                    } else {
                                        i18 = i19;
                                    }
                                    sparseArray2.put(readBits15, new RegionObject(readBits17, readBits18));
                                    i16 = 16;
                                }
                                RegionComposition regionComposition3 = new RegionComposition(readBits7, readBit, readBits8, readBits9, readBits10, readBits11, readBits12, readBits13, readBits14, sparseArray2);
                                SparseArray sparseArray3 = subtitleService.regions;
                                if (node3.terminalBitCount == 0 && (regionComposition2 = (RegionComposition) sparseArray3.get(readBits7)) != null) {
                                    int i20 = 0;
                                    while (true) {
                                        SparseArray sparseArray4 = regionComposition2.regionObjects;
                                        if (i20 < sparseArray4.size()) {
                                            regionComposition3.regionObjects.put(sparseArray4.keyAt(i20), (RegionObject) sparseArray4.valueAt(i20));
                                            i20++;
                                        }
                                    }
                                }
                                sparseArray3.put(regionComposition3.id, regionComposition3);
                                break;
                            }
                            break;
                        case 18:
                            if (readBits2 != subtitleService.subtitlePageId) {
                                if (readBits2 == subtitleService.ancillaryPageId) {
                                    ClutDefinition parseClutDefinition = parseClutDefinition(vorbisBitArray, readBits3);
                                    subtitleService.ancillaryCluts.put(parseClutDefinition.id, parseClutDefinition);
                                    break;
                                }
                            } else {
                                ClutDefinition parseClutDefinition2 = parseClutDefinition(vorbisBitArray, readBits3);
                                subtitleService.cluts.put(parseClutDefinition2.id, parseClutDefinition2);
                                break;
                            }
                            break;
                        case 19:
                            if (readBits2 != subtitleService.subtitlePageId) {
                                if (readBits2 == subtitleService.ancillaryPageId) {
                                    ObjectData parseObjectData = parseObjectData(vorbisBitArray);
                                    subtitleService.ancillaryObjects.put(parseObjectData.id, parseObjectData);
                                    break;
                                }
                            } else {
                                ObjectData parseObjectData2 = parseObjectData(vorbisBitArray);
                                subtitleService.objects.put(parseObjectData2.id, parseObjectData2);
                                break;
                            }
                            break;
                        case 20:
                            if (readBits2 == subtitleService.subtitlePageId) {
                                vorbisBitArray.skipBits(4);
                                boolean readBit2 = vorbisBitArray.readBit();
                                vorbisBitArray.skipBits(3);
                                int readBits19 = vorbisBitArray.readBits(16);
                                int readBits20 = vorbisBitArray.readBits(16);
                                if (readBit2) {
                                    int readBits21 = vorbisBitArray.readBits(16);
                                    int readBits22 = vorbisBitArray.readBits(16);
                                    int readBits23 = vorbisBitArray.readBits(16);
                                    i11 = readBits22;
                                    i12 = vorbisBitArray.readBits(16);
                                    i14 = readBits23;
                                    i13 = readBits21;
                                } else {
                                    i11 = readBits19;
                                    i12 = readBits20;
                                    i13 = 0;
                                    i14 = 0;
                                }
                                subtitleService.displayDefinition = new DisplayDefinition(readBits19, readBits20, i13, i11, i14, i12);
                                break;
                            }
                            break;
                    }
                    vorbisBitArray.skipBytes(bytePosition - vorbisBitArray.getBytePosition());
                }
                i15 = 8;
            }
        }
        Huffman.Node node4 = subtitleService.pageComposition;
        if (node4 == null) {
            ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
            cuesWithTiming = new CuesWithTiming(RegularImmutableList.EMPTY, -9223372036854775807L, -9223372036854775807L);
        } else {
            DisplayDefinition displayDefinition2 = subtitleService.displayDefinition;
            if (displayDefinition2 == null) {
                displayDefinition2 = this.defaultDisplayDefinition;
            }
            Bitmap bitmap = this.bitmap;
            Canvas canvas = this.canvas;
            if (bitmap == null || displayDefinition2.width + 1 != bitmap.getWidth() || displayDefinition2.height + 1 != this.bitmap.getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(displayDefinition2.width + 1, displayDefinition2.height + 1, Bitmap.Config.ARGB_8888);
                this.bitmap = createBitmap;
                canvas.setBitmap(createBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            int i21 = 0;
            while (true) {
                SparseArray sparseArray5 = (SparseArray) node4.children;
                if (i21 < sparseArray5.size()) {
                    canvas.save();
                    PageRegion pageRegion = (PageRegion) sparseArray5.valueAt(i21);
                    RegionComposition regionComposition4 = (RegionComposition) subtitleService.regions.get(sparseArray5.keyAt(i21));
                    int i22 = pageRegion.horizontalAddress + displayDefinition2.horizontalPositionMinimum;
                    int i23 = pageRegion.verticalAddress + displayDefinition2.verticalPositionMinimum;
                    int min = Math.min(regionComposition4.width + i22, displayDefinition2.horizontalPositionMaximum);
                    int i24 = regionComposition4.height;
                    int i25 = i23 + i24;
                    canvas.clipRect(i22, i23, min, Math.min(i25, displayDefinition2.verticalPositionMaximum));
                    SparseArray sparseArray6 = subtitleService.cluts;
                    int i26 = regionComposition4.clutId;
                    ClutDefinition clutDefinition = (ClutDefinition) sparseArray6.get(i26);
                    if (clutDefinition == null && (clutDefinition = (ClutDefinition) subtitleService.ancillaryCluts.get(i26)) == null) {
                        clutDefinition = this.defaultClutDefinition;
                    }
                    int i27 = 0;
                    while (true) {
                        SparseArray sparseArray7 = regionComposition4.regionObjects;
                        if (i27 < sparseArray7.size()) {
                            int keyAt = sparseArray7.keyAt(i27);
                            RegionObject regionObject = (RegionObject) sparseArray7.valueAt(i27);
                            Huffman.Node node5 = node4;
                            ObjectData objectData = (ObjectData) subtitleService.objects.get(keyAt);
                            if (objectData == null) {
                                objectData = (ObjectData) subtitleService.ancillaryObjects.get(keyAt);
                            }
                            if (objectData != null) {
                                Paint paint = objectData.nonModifyingColorFlag ? null : this.defaultPaint;
                                subtitleService2 = subtitleService;
                                int i28 = regionObject.horizontalPosition + i22;
                                int i29 = regionObject.verticalPosition + i23;
                                i5 = i21;
                                int i30 = regionComposition4.depth;
                                int i31 = i27;
                                int[] iArr = i30 == 3 ? clutDefinition.clutEntries8Bit : i30 == 2 ? clutDefinition.clutEntries4Bit : clutDefinition.clutEntries2Bit;
                                i6 = i31;
                                arrayList = arrayList2;
                                displayDefinition = displayDefinition2;
                                i8 = i24;
                                i7 = i25;
                                i10 = i22;
                                i9 = i23;
                                regionComposition = regionComposition4;
                                Paint paint2 = paint;
                                paintPixelDataSubBlock(objectData.topFieldData, iArr, i30, i28, i29, paint2, canvas);
                                paintPixelDataSubBlock(objectData.bottomFieldData, iArr, i30, i28, i29 + 1, paint2, canvas);
                            } else {
                                displayDefinition = displayDefinition2;
                                arrayList = arrayList2;
                                i5 = i21;
                                subtitleService2 = subtitleService;
                                i6 = i27;
                                i7 = i25;
                                i8 = i24;
                                i9 = i23;
                                i10 = i22;
                                regionComposition = regionComposition4;
                            }
                            i27 = i6 + 1;
                            regionComposition4 = regionComposition;
                            i22 = i10;
                            node4 = node5;
                            subtitleService = subtitleService2;
                            i21 = i5;
                            displayDefinition2 = displayDefinition;
                            i24 = i8;
                            i25 = i7;
                            i23 = i9;
                            arrayList2 = arrayList;
                        } else {
                            Huffman.Node node6 = node4;
                            DisplayDefinition displayDefinition3 = displayDefinition2;
                            ArrayList arrayList3 = arrayList2;
                            int i32 = i21;
                            SubtitleService subtitleService3 = subtitleService;
                            int i33 = i25;
                            int i34 = i24;
                            int i35 = i23;
                            int i36 = i22;
                            RegionComposition regionComposition5 = regionComposition4;
                            boolean z = regionComposition5.fillFlag;
                            int i37 = regionComposition5.width;
                            if (z) {
                                int i38 = regionComposition5.depth;
                                if (i38 == 3) {
                                    i4 = clutDefinition.clutEntries8Bit[regionComposition5.pixelCode8Bit];
                                    c = 2;
                                } else {
                                    c = 2;
                                    i4 = i38 == 2 ? clutDefinition.clutEntries4Bit[regionComposition5.pixelCode4Bit] : clutDefinition.clutEntries2Bit[regionComposition5.pixelCode2Bit];
                                }
                                Paint paint3 = this.fillRegionPaint;
                                paint3.setColor(i4);
                                i3 = i35;
                                canvas.drawRect(i36, i3, i36 + i37, i33, paint3);
                            } else {
                                i3 = i35;
                                c = 2;
                            }
                            Bitmap createBitmap2 = Bitmap.createBitmap(this.bitmap, i36, i3, i37, i34);
                            float f = displayDefinition3.width;
                            float f2 = displayDefinition3.height;
                            arrayList3.add(new Cue(null, null, null, createBitmap2, i3 / f2, 0, 0, i36 / f, 0, Integer.MIN_VALUE, -3.4028235E38f, i37 / f, i34 / f2, false, -16777216, Integer.MIN_VALUE, 0.0f));
                            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                            canvas.restore();
                            subtitleService = subtitleService3;
                            i21 = i32 + 1;
                            node4 = node6;
                            arrayList2 = arrayList3;
                            displayDefinition2 = displayDefinition3;
                        }
                    }
                } else {
                    cuesWithTiming = new CuesWithTiming(arrayList2, -9223372036854775807L, -9223372036854775807L);
                }
            }
        }
        consumer.accept(cuesWithTiming);
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public final void reset() {
        SubtitleService subtitleService = this.subtitleService;
        subtitleService.regions.clear();
        subtitleService.cluts.clear();
        subtitleService.objects.clear();
        subtitleService.ancillaryCluts.clear();
        subtitleService.ancillaryObjects.clear();
        subtitleService.displayDefinition = null;
        subtitleService.pageComposition = null;
    }
}
