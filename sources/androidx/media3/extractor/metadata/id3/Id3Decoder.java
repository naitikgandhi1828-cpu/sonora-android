package androidx.media3.extractor.metadata.id3;

import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.VorbisBitArray;
import androidx.media3.extractor.metadata.MetadataInputBuffer;
import androidx.media3.session.DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.io.CloseableKt;
import kotlin.math.MathKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class Id3Decoder extends MathKt {
    public static final DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0 NO_FRAMES_PREDICATE = new DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0(8);
    public final DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0 framePredicate;

    public final class Id3Header {
        public final int framesSize;
        public final boolean isUnsynchronized;
        public final int majorVersion;

        public Id3Header(int i, int i2, boolean z) {
            this.majorVersion = i;
            this.isUnsynchronized = z;
            this.framesSize = i2;
        }
    }

    public Id3Decoder(DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0 defaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0) {
        this.framePredicate = defaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0;
    }

    public static ApicFrame decodeApicFrame(ParsableByteArray parsableByteArray, int i, int i2) {
        int indexOfZeroByte;
        String concat;
        int readUnsignedByte = parsableByteArray.readUnsignedByte();
        Charset charset = getCharset(readUnsignedByte);
        int i3 = i - 1;
        byte[] bArr = new byte[i3];
        parsableByteArray.readBytes(bArr, 0, i3);
        if (i2 == 2) {
            concat = "image/" + CloseableKt.toLowerCase(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1));
            if ("image/jpg".equals(concat)) {
                concat = "image/jpeg";
            }
            indexOfZeroByte = 2;
        } else {
            indexOfZeroByte = indexOfZeroByte(0, bArr);
            String lowerCase = CloseableKt.toLowerCase(new String(bArr, 0, indexOfZeroByte, StandardCharsets.ISO_8859_1));
            concat = lowerCase.indexOf(47) == -1 ? "image/".concat(lowerCase) : lowerCase;
        }
        int i4 = bArr[indexOfZeroByte + 1] & 255;
        int i5 = indexOfZeroByte + 2;
        int indexOfTerminator = indexOfTerminator(bArr, i5, readUnsignedByte);
        String str = new String(bArr, i5, indexOfTerminator - i5, charset);
        int delimiterLength = delimiterLength(readUnsignedByte) + indexOfTerminator;
        return new ApicFrame(concat, str, i4, i3 <= delimiterLength ? Util.EMPTY_BYTE_ARRAY : Arrays.copyOfRange(bArr, delimiterLength, i3));
    }

    public static ChapterFrame decodeChapterFrame(ParsableByteArray parsableByteArray, int i, int i2, boolean z, int i3, DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0 defaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0) {
        int i4 = parsableByteArray.position;
        int indexOfZeroByte = indexOfZeroByte(i4, parsableByteArray.data);
        String str = new String(parsableByteArray.data, i4, indexOfZeroByte - i4, StandardCharsets.ISO_8859_1);
        parsableByteArray.setPosition(indexOfZeroByte + 1);
        int readInt = parsableByteArray.readInt();
        int readInt2 = parsableByteArray.readInt();
        long readUnsignedInt = parsableByteArray.readUnsignedInt();
        long j = readUnsignedInt == 4294967295L ? -1L : readUnsignedInt;
        long readUnsignedInt2 = parsableByteArray.readUnsignedInt();
        long j2 = readUnsignedInt2 == 4294967295L ? -1L : readUnsignedInt2;
        ArrayList arrayList = new ArrayList();
        int i5 = i4 + i;
        while (parsableByteArray.position < i5) {
            Id3Frame decodeFrame = decodeFrame(i2, parsableByteArray, z, i3, defaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0);
            if (decodeFrame != null) {
                arrayList.add(decodeFrame);
            }
        }
        return new ChapterFrame(str, readInt, readInt2, j, j2, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    public static ChapterTocFrame decodeChapterTOCFrame(ParsableByteArray parsableByteArray, int i, int i2, boolean z, int i3, DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0 defaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0) {
        int i4 = parsableByteArray.position;
        int indexOfZeroByte = indexOfZeroByte(i4, parsableByteArray.data);
        String str = new String(parsableByteArray.data, i4, indexOfZeroByte - i4, StandardCharsets.ISO_8859_1);
        parsableByteArray.setPosition(indexOfZeroByte + 1);
        int readUnsignedByte = parsableByteArray.readUnsignedByte();
        boolean z2 = (readUnsignedByte & 2) != 0;
        boolean z3 = (readUnsignedByte & 1) != 0;
        int readUnsignedByte2 = parsableByteArray.readUnsignedByte();
        String[] strArr = new String[readUnsignedByte2];
        for (int i5 = 0; i5 < readUnsignedByte2; i5++) {
            int i6 = parsableByteArray.position;
            int indexOfZeroByte2 = indexOfZeroByte(i6, parsableByteArray.data);
            strArr[i5] = new String(parsableByteArray.data, i6, indexOfZeroByte2 - i6, StandardCharsets.ISO_8859_1);
            parsableByteArray.setPosition(indexOfZeroByte2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i7 = i4 + i;
        while (parsableByteArray.position < i7) {
            Id3Frame decodeFrame = decodeFrame(i2, parsableByteArray, z, i3, defaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0);
            if (decodeFrame != null) {
                arrayList.add(decodeFrame);
            }
        }
        return new ChapterTocFrame(str, z2, z3, strArr, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    public static CommentFrame decodeCommentFrame(int i, ParsableByteArray parsableByteArray) {
        if (i < 4) {
            return null;
        }
        int readUnsignedByte = parsableByteArray.readUnsignedByte();
        Charset charset = getCharset(readUnsignedByte);
        byte[] bArr = new byte[3];
        parsableByteArray.readBytes(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        parsableByteArray.readBytes(bArr2, 0, i2);
        int indexOfTerminator = indexOfTerminator(bArr2, 0, readUnsignedByte);
        String str2 = new String(bArr2, 0, indexOfTerminator, charset);
        int delimiterLength = delimiterLength(readUnsignedByte) + indexOfTerminator;
        return new CommentFrame(str, str2, decodeStringIfValid(bArr2, delimiterLength, indexOfTerminator(bArr2, delimiterLength, readUnsignedByte), charset));
    }

    /* JADX WARN: Code restructure failed: missing block: B:155:0x0197, code lost:
    
        if (r12 == 67) goto L150;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:79:0x021a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Id3Frame decodeFrame(int i, ParsableByteArray parsableByteArray, boolean z, int i2, DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0 defaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0) {
        int readUnsignedIntToInt;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int i3;
        Throwable th;
        Id3Frame id3Frame;
        boolean z7;
        int readUnsignedByte = parsableByteArray.readUnsignedByte();
        int readUnsignedByte2 = parsableByteArray.readUnsignedByte();
        int readUnsignedByte3 = parsableByteArray.readUnsignedByte();
        int readUnsignedByte4 = i >= 3 ? parsableByteArray.readUnsignedByte() : 0;
        if (i == 4) {
            readUnsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
            if (!z) {
                readUnsignedIntToInt = (((readUnsignedIntToInt >> 24) & 255) << 21) | (readUnsignedIntToInt & 255) | (((readUnsignedIntToInt >> 8) & 255) << 7) | (((readUnsignedIntToInt >> 16) & 255) << 14);
            }
        } else {
            readUnsignedIntToInt = i == 3 ? parsableByteArray.readUnsignedIntToInt() : parsableByteArray.readUnsignedInt24();
        }
        int readUnsignedShort = i >= 3 ? parsableByteArray.readUnsignedShort() : 0;
        if (readUnsignedByte == 0 && readUnsignedByte2 == 0 && readUnsignedByte3 == 0 && readUnsignedByte4 == 0 && readUnsignedIntToInt == 0 && readUnsignedShort == 0) {
            parsableByteArray.setPosition(parsableByteArray.limit);
            return null;
        }
        int i4 = parsableByteArray.position + readUnsignedIntToInt;
        if (i4 > parsableByteArray.limit) {
            Log.w("Id3Decoder", "Frame size exceeds remaining tag data");
            parsableByteArray.setPosition(parsableByteArray.limit);
            return null;
        }
        if (defaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0 != null) {
            switch (defaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0.$r8$classId) {
                default:
                    if ((readUnsignedByte == 67 && readUnsignedByte2 == 79 && readUnsignedByte3 == 77 && (readUnsignedByte4 == 77 || i == 2)) || (readUnsignedByte == 77 && readUnsignedByte2 == 76 && readUnsignedByte3 == 76 && (readUnsignedByte4 == 84 || i == 2))) {
                        z7 = true;
                        break;
                    }
                    break;
                case 8:
                    z7 = false;
                    break;
            }
            if (!z7) {
                parsableByteArray.setPosition(i4);
                return null;
            }
        }
        if (i == 3) {
            z2 = (readUnsignedShort & 128) != 0;
            z3 = (readUnsignedShort & 64) != 0;
            z5 = (readUnsignedShort & 32) != 0;
            z6 = false;
            z4 = z2;
        } else if (i == 4) {
            boolean z8 = (readUnsignedShort & 64) != 0;
            boolean z9 = (readUnsignedShort & 8) != 0;
            boolean z10 = (readUnsignedShort & 4) != 0;
            z6 = (readUnsignedShort & 2) != 0;
            z4 = (readUnsignedShort & 1) != 0;
            boolean z11 = z10;
            z5 = z8;
            z2 = z9;
            z3 = z11;
        } else {
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
        }
        if (z2 || z3) {
            Log.w("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            parsableByteArray.setPosition(i4);
            return null;
        }
        if (z5) {
            readUnsignedIntToInt--;
            parsableByteArray.skipBytes(1);
        }
        if (z4) {
            readUnsignedIntToInt -= 4;
            parsableByteArray.skipBytes(4);
        }
        if (z6) {
            readUnsignedIntToInt = removeUnsynchronization(readUnsignedIntToInt, parsableByteArray);
        }
        int i5 = readUnsignedIntToInt;
        try {
            try {
            } catch (Exception | OutOfMemoryError e) {
                e = e;
                i3 = i5;
            }
            if (readUnsignedByte == 84 && readUnsignedByte2 == 88 && readUnsignedByte3 == 88 && (i == 2 || readUnsignedByte4 == 88)) {
                id3Frame = decodeTxxxFrame(i5, parsableByteArray);
            } else if (readUnsignedByte == 84) {
                id3Frame = decodeTextInformationFrame(i5, parsableByteArray, getFrameId(i, readUnsignedByte, readUnsignedByte2, readUnsignedByte3, readUnsignedByte4));
            } else if (readUnsignedByte == 87 && readUnsignedByte2 == 88 && readUnsignedByte3 == 88 && (i == 2 || readUnsignedByte4 == 88)) {
                id3Frame = decodeWxxxFrame(i5, parsableByteArray);
            } else if (readUnsignedByte == 87) {
                id3Frame = decodeUrlLinkFrame(i5, parsableByteArray, getFrameId(i, readUnsignedByte, readUnsignedByte2, readUnsignedByte3, readUnsignedByte4));
            } else if (readUnsignedByte == 80 && readUnsignedByte2 == 82 && readUnsignedByte3 == 73 && readUnsignedByte4 == 86) {
                id3Frame = decodePrivFrame(i5, parsableByteArray);
            } else {
                i3 = 79;
                if (readUnsignedByte == 71 && readUnsignedByte2 == 69 && readUnsignedByte3 == 79 && (readUnsignedByte4 == 66 || i == 2)) {
                    id3Frame = decodeGeobFrame(i5, parsableByteArray);
                } else {
                    if (i != 2) {
                        if (readUnsignedByte == 65) {
                            if (readUnsignedByte2 == 80) {
                                if (readUnsignedByte3 == 73) {
                                }
                            }
                        }
                        if (readUnsignedByte == 67) {
                        }
                        if (readUnsignedByte != 67) {
                        }
                        if (readUnsignedByte != 67) {
                        }
                        i3 = i5;
                        if (readUnsignedByte != 77) {
                        }
                        String frameId = getFrameId(i, readUnsignedByte, readUnsignedByte2, readUnsignedByte3, readUnsignedByte4);
                        byte[] bArr = new byte[i3];
                        parsableByteArray.readBytes(bArr, 0, i3);
                        id3Frame = new BinaryFrame(frameId, bArr);
                        parsableByteArray.setPosition(i4);
                        th = null;
                        if (id3Frame == null) {
                        }
                        return id3Frame;
                    }
                    if (readUnsignedByte == 80 && readUnsignedByte2 == 73 && readUnsignedByte3 == 67) {
                        id3Frame = decodeApicFrame(parsableByteArray, i5, i);
                    }
                    if (readUnsignedByte == 67 || readUnsignedByte2 != 79 || readUnsignedByte3 != 77 || (readUnsignedByte4 != 77 && i != 2)) {
                        try {
                            if (readUnsignedByte != 67 && readUnsignedByte2 == 72 && readUnsignedByte3 == 65 && readUnsignedByte4 == 80) {
                                i3 = i5;
                                id3Frame = decodeChapterFrame(parsableByteArray, i5, i, z, i2, defaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0);
                            } else if (readUnsignedByte != 67 && readUnsignedByte2 == 84 && readUnsignedByte3 == 79 && readUnsignedByte4 == 67) {
                                i3 = i5;
                                id3Frame = decodeChapterTOCFrame(parsableByteArray, i5, i, z, i2, defaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0);
                            } else {
                                i3 = i5;
                                if (readUnsignedByte != 77 && readUnsignedByte2 == 76 && readUnsignedByte3 == 76 && readUnsignedByte4 == 84) {
                                    id3Frame = decodeMlltFrame(i3, parsableByteArray);
                                } else {
                                    String frameId2 = getFrameId(i, readUnsignedByte, readUnsignedByte2, readUnsignedByte3, readUnsignedByte4);
                                    byte[] bArr2 = new byte[i3];
                                    parsableByteArray.readBytes(bArr2, 0, i3);
                                    id3Frame = new BinaryFrame(frameId2, bArr2);
                                }
                            }
                            parsableByteArray.setPosition(i4);
                            th = null;
                        } catch (Exception | OutOfMemoryError e2) {
                            e = e2;
                            parsableByteArray.setPosition(i4);
                            th = e;
                            id3Frame = null;
                            if (id3Frame == null) {
                            }
                            return id3Frame;
                        }
                        if (id3Frame == null) {
                            Log.w("Id3Decoder", "Failed to decode frame: id=" + getFrameId(i, readUnsignedByte, readUnsignedByte2, readUnsignedByte3, readUnsignedByte4) + ", frameSize=" + i3, th);
                        }
                        return id3Frame;
                    }
                    id3Frame = decodeCommentFrame(i5, parsableByteArray);
                }
            }
            i3 = i5;
            parsableByteArray.setPosition(i4);
            th = null;
            if (id3Frame == null) {
            }
            return id3Frame;
        } catch (Throwable th2) {
            parsableByteArray.setPosition(i4);
            throw th2;
        }
    }

    public static GeobFrame decodeGeobFrame(int i, ParsableByteArray parsableByteArray) {
        int readUnsignedByte = parsableByteArray.readUnsignedByte();
        Charset charset = getCharset(readUnsignedByte);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        parsableByteArray.readBytes(bArr, 0, i2);
        int indexOfZeroByte = indexOfZeroByte(0, bArr);
        String normalizeMimeType = MimeTypes.normalizeMimeType(new String(bArr, 0, indexOfZeroByte, StandardCharsets.ISO_8859_1));
        int i3 = indexOfZeroByte + 1;
        int indexOfTerminator = indexOfTerminator(bArr, i3, readUnsignedByte);
        String decodeStringIfValid = decodeStringIfValid(bArr, i3, indexOfTerminator, charset);
        int delimiterLength = delimiterLength(readUnsignedByte) + indexOfTerminator;
        int indexOfTerminator2 = indexOfTerminator(bArr, delimiterLength, readUnsignedByte);
        String decodeStringIfValid2 = decodeStringIfValid(bArr, delimiterLength, indexOfTerminator2, charset);
        int delimiterLength2 = delimiterLength(readUnsignedByte) + indexOfTerminator2;
        return new GeobFrame(normalizeMimeType, decodeStringIfValid, decodeStringIfValid2, i2 <= delimiterLength2 ? Util.EMPTY_BYTE_ARRAY : Arrays.copyOfRange(bArr, delimiterLength2, i2));
    }

    public static MlltFrame decodeMlltFrame(int i, ParsableByteArray parsableByteArray) {
        int readUnsignedShort = parsableByteArray.readUnsignedShort();
        int readUnsignedInt24 = parsableByteArray.readUnsignedInt24();
        int readUnsignedInt242 = parsableByteArray.readUnsignedInt24();
        int readUnsignedByte = parsableByteArray.readUnsignedByte();
        int readUnsignedByte2 = parsableByteArray.readUnsignedByte();
        VorbisBitArray vorbisBitArray = new VorbisBitArray();
        vorbisBitArray.reset(parsableByteArray);
        int i2 = ((i - 10) * 8) / (readUnsignedByte + readUnsignedByte2);
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int readBits = vorbisBitArray.readBits(readUnsignedByte);
            int readBits2 = vorbisBitArray.readBits(readUnsignedByte2);
            iArr[i3] = readBits;
            iArr2[i3] = readBits2;
        }
        return new MlltFrame(readUnsignedShort, readUnsignedInt24, readUnsignedInt242, iArr, iArr2);
    }

    public static PrivFrame decodePrivFrame(int i, ParsableByteArray parsableByteArray) {
        byte[] bArr = new byte[i];
        parsableByteArray.readBytes(bArr, 0, i);
        int indexOfZeroByte = indexOfZeroByte(0, bArr);
        String str = new String(bArr, 0, indexOfZeroByte, StandardCharsets.ISO_8859_1);
        int i2 = indexOfZeroByte + 1;
        return new PrivFrame(str, i <= i2 ? Util.EMPTY_BYTE_ARRAY : Arrays.copyOfRange(bArr, i2, i));
    }

    public static String decodeStringIfValid(byte[] bArr, int i, int i2, Charset charset) {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, charset);
    }

    public static TextInformationFrame decodeTextInformationFrame(int i, ParsableByteArray parsableByteArray, String str) {
        if (i < 1) {
            return null;
        }
        int readUnsignedByte = parsableByteArray.readUnsignedByte();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        parsableByteArray.readBytes(bArr, 0, i2);
        return new TextInformationFrame(str, null, decodeTextInformationFrameValues(bArr, readUnsignedByte, 0));
    }

    public static RegularImmutableList decodeTextInformationFrameValues(byte[] bArr, int i, int i2) {
        if (i2 >= bArr.length) {
            return ImmutableList.of((Object) "");
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        int indexOfTerminator = indexOfTerminator(bArr, i2, i);
        while (i2 < indexOfTerminator) {
            builder.add(new String(bArr, i2, indexOfTerminator - i2, getCharset(i)));
            i2 = delimiterLength(i) + indexOfTerminator;
            indexOfTerminator = indexOfTerminator(bArr, i2, i);
        }
        RegularImmutableList build = builder.build();
        return build.isEmpty() ? ImmutableList.of((Object) "") : build;
    }

    public static TextInformationFrame decodeTxxxFrame(int i, ParsableByteArray parsableByteArray) {
        if (i < 1) {
            return null;
        }
        int readUnsignedByte = parsableByteArray.readUnsignedByte();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        parsableByteArray.readBytes(bArr, 0, i2);
        int indexOfTerminator = indexOfTerminator(bArr, 0, readUnsignedByte);
        return new TextInformationFrame("TXXX", new String(bArr, 0, indexOfTerminator, getCharset(readUnsignedByte)), decodeTextInformationFrameValues(bArr, readUnsignedByte, delimiterLength(readUnsignedByte) + indexOfTerminator));
    }

    public static UrlLinkFrame decodeUrlLinkFrame(int i, ParsableByteArray parsableByteArray, String str) {
        byte[] bArr = new byte[i];
        parsableByteArray.readBytes(bArr, 0, i);
        return new UrlLinkFrame(str, null, new String(bArr, 0, indexOfZeroByte(0, bArr), StandardCharsets.ISO_8859_1));
    }

    public static UrlLinkFrame decodeWxxxFrame(int i, ParsableByteArray parsableByteArray) {
        if (i < 1) {
            return null;
        }
        int readUnsignedByte = parsableByteArray.readUnsignedByte();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        parsableByteArray.readBytes(bArr, 0, i2);
        int indexOfTerminator = indexOfTerminator(bArr, 0, readUnsignedByte);
        String str = new String(bArr, 0, indexOfTerminator, getCharset(readUnsignedByte));
        int delimiterLength = delimiterLength(readUnsignedByte) + indexOfTerminator;
        return new UrlLinkFrame("WXXX", str, decodeStringIfValid(bArr, delimiterLength, indexOfZeroByte(delimiterLength, bArr), StandardCharsets.ISO_8859_1));
    }

    public static int delimiterLength(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    public static Charset getCharset(int i) {
        return i != 1 ? i != 2 ? i != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8 : StandardCharsets.UTF_16BE : StandardCharsets.UTF_16;
    }

    public static String getFrameId(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    public static int indexOfTerminator(byte[] bArr, int i, int i2) {
        int indexOfZeroByte = indexOfZeroByte(i, bArr);
        if (i2 == 0 || i2 == 3) {
            return indexOfZeroByte;
        }
        while (indexOfZeroByte < bArr.length - 1) {
            if ((indexOfZeroByte - i) % 2 == 0 && bArr[indexOfZeroByte + 1] == 0) {
                return indexOfZeroByte;
            }
            indexOfZeroByte = indexOfZeroByte(indexOfZeroByte + 1, bArr);
        }
        return bArr.length;
    }

    public static int indexOfZeroByte(int i, byte[] bArr) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    public static int removeUnsynchronization(int i, ParsableByteArray parsableByteArray) {
        byte[] bArr = parsableByteArray.data;
        int i2 = parsableByteArray.position;
        int i3 = i2;
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= i2 + i) {
                return i;
            }
            if ((bArr[i3] & 255) == 255 && bArr[i4] == 0) {
                System.arraycopy(bArr, i3 + 2, bArr, i4, (i - (i3 - i2)) - 2);
                i--;
            }
            i3 = i4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0077, code lost:
    
        if ((r10 & 1) != 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007a, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0087, code lost:
    
        if ((r10 & 128) != 0) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean validateFrames(ParsableByteArray parsableByteArray, int i, int i2, boolean z) {
        int readUnsignedInt24;
        long readUnsignedInt242;
        int i3;
        int i4;
        int i5 = parsableByteArray.position;
        while (true) {
            try {
                boolean z2 = true;
                if (parsableByteArray.bytesLeft() < i2) {
                    parsableByteArray.setPosition(i5);
                    return true;
                }
                if (i >= 3) {
                    readUnsignedInt24 = parsableByteArray.readInt();
                    readUnsignedInt242 = parsableByteArray.readUnsignedInt();
                    i3 = parsableByteArray.readUnsignedShort();
                } else {
                    readUnsignedInt24 = parsableByteArray.readUnsignedInt24();
                    readUnsignedInt242 = parsableByteArray.readUnsignedInt24();
                    i3 = 0;
                }
                if (readUnsignedInt24 == 0 && readUnsignedInt242 == 0 && i3 == 0) {
                    parsableByteArray.setPosition(i5);
                    return true;
                }
                if (i == 4 && !z) {
                    if ((8421504 & readUnsignedInt242) != 0) {
                        parsableByteArray.setPosition(i5);
                        return false;
                    }
                    readUnsignedInt242 = (((readUnsignedInt242 >> 24) & 255) << 21) | (readUnsignedInt242 & 255) | (((readUnsignedInt242 >> 8) & 255) << 7) | (((readUnsignedInt242 >> 16) & 255) << 14);
                }
                if (i == 4) {
                    i4 = (i3 & 64) != 0 ? 1 : 0;
                } else {
                    if (i == 3) {
                        i4 = (i3 & 32) != 0 ? 1 : 0;
                    } else {
                        i4 = 0;
                        z2 = false;
                    }
                    if (z2) {
                        i4 += 4;
                    }
                    if (readUnsignedInt242 < i4) {
                        parsableByteArray.setPosition(i5);
                        return false;
                    }
                    if (parsableByteArray.bytesLeft() < readUnsignedInt242) {
                        parsableByteArray.setPosition(i5);
                        return false;
                    }
                    parsableByteArray.skipBytes((int) readUnsignedInt242);
                }
            } catch (Throwable th) {
                parsableByteArray.setPosition(i5);
                throw th;
            }
        }
    }

    @Override // kotlin.math.MathKt
    public final Metadata decode(MetadataInputBuffer metadataInputBuffer, ByteBuffer byteBuffer) {
        return decode(byteBuffer.limit(), byteBuffer.array());
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x009b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Metadata decode(int i, byte[] bArr) {
        Id3Header id3Header;
        ArrayList arrayList = new ArrayList();
        ParsableByteArray parsableByteArray = new ParsableByteArray(i, bArr);
        boolean z = false;
        if (parsableByteArray.bytesLeft() < 10) {
            Log.w("Id3Decoder", "Data too short to be an ID3 tag");
        } else {
            int readUnsignedInt24 = parsableByteArray.readUnsignedInt24();
            if (readUnsignedInt24 == 4801587) {
                int readUnsignedByte = parsableByteArray.readUnsignedByte();
                parsableByteArray.skipBytes(1);
                int readUnsignedByte2 = parsableByteArray.readUnsignedByte();
                int readSynchSafeInt = parsableByteArray.readSynchSafeInt();
                if (readUnsignedByte == 2) {
                    if ((readUnsignedByte2 & 64) != 0) {
                        Log.w("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                    }
                    id3Header = new Id3Header(readUnsignedByte, readSynchSafeInt, readUnsignedByte >= 4 && (readUnsignedByte2 & 128) != 0);
                } else {
                    if (readUnsignedByte == 3) {
                        if ((readUnsignedByte2 & 64) != 0) {
                            int readInt = parsableByteArray.readInt();
                            parsableByteArray.skipBytes(readInt);
                            readSynchSafeInt -= readInt + 4;
                        }
                    } else if (readUnsignedByte == 4) {
                        if ((readUnsignedByte2 & 64) != 0) {
                            int readSynchSafeInt2 = parsableByteArray.readSynchSafeInt();
                            parsableByteArray.skipBytes(readSynchSafeInt2 - 4);
                            readSynchSafeInt -= readSynchSafeInt2;
                        }
                        if ((readUnsignedByte2 & 16) != 0) {
                            readSynchSafeInt -= 10;
                        }
                    } else {
                        ErrorCode$EnumUnboxingLocalUtility.m(readUnsignedByte, "Skipped ID3 tag with unsupported majorVersion=", "Id3Decoder");
                    }
                    id3Header = new Id3Header(readUnsignedByte, readSynchSafeInt, readUnsignedByte >= 4 && (readUnsignedByte2 & 128) != 0);
                }
                if (id3Header != null) {
                    return null;
                }
                int i2 = parsableByteArray.position;
                int i3 = id3Header.majorVersion;
                int i4 = i3 == 2 ? 6 : 10;
                boolean z2 = id3Header.isUnsynchronized;
                int i5 = id3Header.framesSize;
                if (z2) {
                    i5 = removeUnsynchronization(i5, parsableByteArray);
                }
                parsableByteArray.setLimit(i2 + i5);
                if (!validateFrames(parsableByteArray, i3, i4, false)) {
                    if (i3 != 4 || !validateFrames(parsableByteArray, 4, i4, true)) {
                        ErrorCode$EnumUnboxingLocalUtility.m(i3, "Failed to validate ID3 tag with majorVersion=", "Id3Decoder");
                        return null;
                    }
                    z = true;
                }
                while (parsableByteArray.bytesLeft() >= i4) {
                    Id3Frame decodeFrame = decodeFrame(i3, parsableByteArray, z, i4, this.framePredicate);
                    if (decodeFrame != null) {
                        arrayList.add(decodeFrame);
                    }
                }
                return new Metadata(arrayList);
            }
            Log.w("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x".concat(String.format("%06X", Integer.valueOf(readUnsignedInt24))));
        }
        id3Header = null;
        if (id3Header != null) {
        }
    }
}
