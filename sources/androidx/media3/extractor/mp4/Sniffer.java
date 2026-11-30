package androidx.media3.extractor.mp4;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.container.MdtaMetadataEntry;
import androidx.media3.decoder.Buffer;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.SniffFailure;
import androidx.media3.extractor.metadata.id3.ApicFrame;
import androidx.media3.extractor.metadata.id3.CommentFrame;
import androidx.media3.extractor.metadata.id3.Id3Frame;
import androidx.media3.extractor.metadata.id3.TextInformationFrame;
import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.ImmutableIntArray;
import java.io.Serializable;
import java.util.Arrays;
import java.util.UUID;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public abstract class Sniffer {
    public static final int[] COMPATIBLE_BRANDS = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    public static MdtaMetadataEntry findMdtaMetadataEntryWithKey(Metadata metadata, String str) {
        int i = 0;
        while (true) {
            Metadata.Entry[] entryArr = metadata.entries;
            if (i >= entryArr.length) {
                return null;
            }
            Metadata.Entry entry = entryArr[i];
            if (entry instanceof MdtaMetadataEntry) {
                MdtaMetadataEntry mdtaMetadataEntry = (MdtaMetadataEntry) entry;
                if (mdtaMetadataEntry.key.equals(str)) {
                    return mdtaMetadataEntry;
                }
            }
            i++;
        }
    }

    public static boolean isCompatibleBrand(int i, boolean z) {
        if ((i >>> 8) == 3368816) {
            return true;
        }
        if (i == 1751476579 && z) {
            return true;
        }
        int[] iArr = COMPATIBLE_BRANDS;
        for (int i2 = 0; i2 < 29; i2++) {
            if (iArr[i2] == i) {
                return true;
            }
        }
        return false;
    }

    public static CommentFrame parseCommentAttribute(int i, ParsableByteArray parsableByteArray) {
        int readInt = parsableByteArray.readInt();
        if (parsableByteArray.readInt() == 1684108385) {
            parsableByteArray.skipBytes(8);
            String readNullTerminatedString = parsableByteArray.readNullTerminatedString(readInt - 16);
            return new CommentFrame("und", readNullTerminatedString, readNullTerminatedString);
        }
        Log.w("MetadataUtil", "Failed to parse comment attribute: " + Buffer.getBoxTypeString(i));
        return null;
    }

    public static ApicFrame parseCoverArt(ParsableByteArray parsableByteArray) {
        int readInt = parsableByteArray.readInt();
        if (parsableByteArray.readInt() != 1684108385) {
            Log.w("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int readInt2 = parsableByteArray.readInt();
        byte[] bArr = BoxParser.opusMagic;
        int i = readInt2 & 16777215;
        String str = i == 13 ? "image/jpeg" : i == 14 ? "image/png" : null;
        if (str == null) {
            ErrorCode$EnumUnboxingLocalUtility.m(i, "Unrecognized cover art flags: ", "MetadataUtil");
            return null;
        }
        parsableByteArray.skipBytes(4);
        int i2 = readInt - 16;
        byte[] bArr2 = new byte[i2];
        parsableByteArray.readBytes(bArr2, 0, i2);
        return new ApicFrame(str, null, 3, bArr2);
    }

    public static TextInformationFrame parseIndexAndCountAttribute(int i, ParsableByteArray parsableByteArray, String str) {
        int readInt = parsableByteArray.readInt();
        if (parsableByteArray.readInt() == 1684108385 && readInt >= 22) {
            parsableByteArray.skipBytes(10);
            int readUnsignedShort = parsableByteArray.readUnsignedShort();
            if (readUnsignedShort > 0) {
                String m = Scale$$ExternalSyntheticOutline0.m("", readUnsignedShort);
                int readUnsignedShort2 = parsableByteArray.readUnsignedShort();
                if (readUnsignedShort2 > 0) {
                    m = m + "/" + readUnsignedShort2;
                }
                return new TextInformationFrame(str, null, ImmutableList.of((Object) m));
            }
        }
        Log.w("MetadataUtil", "Failed to parse index/count attribute: " + Buffer.getBoxTypeString(i));
        return null;
    }

    public static Id3Frame parseIntegerAttribute(int i, String str, ParsableByteArray parsableByteArray, boolean z, boolean z2) {
        int parseIntegerAttribute = parseIntegerAttribute(parsableByteArray);
        if (z2) {
            parseIntegerAttribute = Math.min(1, parseIntegerAttribute);
        }
        if (parseIntegerAttribute >= 0) {
            return z ? new TextInformationFrame(str, null, ImmutableList.of((Object) Integer.toString(parseIntegerAttribute))) : new CommentFrame("und", str, Integer.toString(parseIntegerAttribute));
        }
        Log.w("MetadataUtil", "Failed to parse uint8 attribute: " + Buffer.getBoxTypeString(i));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [byte[], java.io.Serializable] */
    public static Splitter parsePsshAtom(byte[] bArr) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr);
        if (parsableByteArray.limit < 32) {
            return null;
        }
        parsableByteArray.setPosition(0);
        int bytesLeft = parsableByteArray.bytesLeft();
        int readInt = parsableByteArray.readInt();
        if (readInt != bytesLeft) {
            Log.w("PsshAtomUtil", "Advertised atom size (" + readInt + ") does not match buffer size: " + bytesLeft);
            return null;
        }
        int readInt2 = parsableByteArray.readInt();
        if (readInt2 != 1886614376) {
            ErrorCode$EnumUnboxingLocalUtility.m(readInt2, "Atom type is not pssh: ", "PsshAtomUtil");
            return null;
        }
        int parseFullBoxVersion = BoxParser.parseFullBoxVersion(parsableByteArray.readInt());
        if (parseFullBoxVersion > 1) {
            ErrorCode$EnumUnboxingLocalUtility.m(parseFullBoxVersion, "Unsupported pssh version: ", "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(parsableByteArray.readLong(), parsableByteArray.readLong());
        if (parseFullBoxVersion == 1) {
            int readUnsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
            UUID[] uuidArr = new UUID[readUnsignedIntToInt];
            for (int i = 0; i < readUnsignedIntToInt; i++) {
                uuidArr[i] = new UUID(parsableByteArray.readLong(), parsableByteArray.readLong());
            }
        }
        int readUnsignedIntToInt2 = parsableByteArray.readUnsignedIntToInt();
        int bytesLeft2 = parsableByteArray.bytesLeft();
        if (readUnsignedIntToInt2 == bytesLeft2) {
            ?? r2 = new byte[readUnsignedIntToInt2];
            parsableByteArray.readBytes(r2, 0, readUnsignedIntToInt2);
            return new Splitter(uuid, parseFullBoxVersion, (Serializable) r2, 8);
        }
        Log.w("PsshAtomUtil", "Atom data size (" + readUnsignedIntToInt2 + ") does not match the bytes left: " + bytesLeft2);
        return null;
    }

    public static byte[] parseSchemeSpecificData(UUID uuid, byte[] bArr) {
        Splitter parsePsshAtom = parsePsshAtom(bArr);
        if (parsePsshAtom == null) {
            return null;
        }
        UUID uuid2 = (UUID) parsePsshAtom.trimmer;
        if (uuid.equals(uuid2)) {
            return (byte[]) parsePsshAtom.strategy;
        }
        Log.w("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + uuid2 + ".");
        return null;
    }

    public static TextInformationFrame parseTextAttribute(int i, ParsableByteArray parsableByteArray, String str) {
        int readInt = parsableByteArray.readInt();
        if (parsableByteArray.readInt() == 1684108385) {
            parsableByteArray.skipBytes(8);
            return new TextInformationFrame(str, null, ImmutableList.of((Object) parsableByteArray.readNullTerminatedString(readInt - 16)));
        }
        Log.w("MetadataUtil", "Failed to parse text attribute: " + Buffer.getBoxTypeString(i));
        return null;
    }

    public static SniffFailure sniffInternal(ExtractorInput extractorInput, boolean z, boolean z2) {
        int i;
        long j;
        long j2;
        int i2;
        int i3;
        boolean z3;
        int[] iArr;
        long j3;
        boolean z4 = true;
        long length = extractorInput.getLength();
        long j4 = -1;
        long j5 = 4096;
        if (length != -1 && length <= 4096) {
            j5 = length;
        }
        int i4 = (int) j5;
        ParsableByteArray parsableByteArray = new ParsableByteArray(64);
        int i5 = 0;
        int i6 = 0;
        boolean z5 = false;
        while (i6 < i4) {
            parsableByteArray.reset(8);
            if (!extractorInput.peekFully(parsableByteArray.data, i5, 8, z4)) {
                break;
            }
            long readUnsignedInt = parsableByteArray.readUnsignedInt();
            int readInt = parsableByteArray.readInt();
            if (readUnsignedInt == 1) {
                extractorInput.peekFully(parsableByteArray.data, 8, 8);
                i2 = 16;
                parsableByteArray.setLimit(16);
                j2 = parsableByteArray.readLong();
                j = length;
            } else {
                if (readUnsignedInt == 0) {
                    long length2 = extractorInput.getLength();
                    if (length2 != j4) {
                        readUnsignedInt = (length2 - extractorInput.getPeekPosition()) + 8;
                    }
                }
                j = length;
                j2 = readUnsignedInt;
                i2 = 8;
            }
            long j6 = i2;
            if (j2 < j6) {
                return new NoDeclaredBrandSniffFailure();
            }
            i6 += i2;
            if (readInt == 1836019574) {
                i4 += (int) j2;
                if (length == -1 || i4 <= j) {
                    j3 = j;
                } else {
                    j3 = j;
                    i4 = (int) j3;
                }
                length = j3;
                z4 = true;
            } else {
                if (readInt == 1836019558 || readInt == 1836475768) {
                    i = 1;
                    break;
                }
                if (readInt == 1835295092) {
                    z5 = true;
                }
                if ((i6 + j2) - j6 >= i4) {
                    i = 0;
                    break;
                }
                int i7 = (int) (j2 - j6);
                i6 += i7;
                if (readInt != 1718909296) {
                    i3 = 0;
                    z3 = true;
                    if (i7 != 0) {
                        extractorInput.advancePeekPosition(i7);
                    }
                } else {
                    if (i7 < 8) {
                        return new NoDeclaredBrandSniffFailure();
                    }
                    parsableByteArray.reset(i7);
                    i3 = 0;
                    extractorInput.peekFully(parsableByteArray.data, 0, i7);
                    if (isCompatibleBrand(parsableByteArray.readInt(), z2)) {
                        z5 = true;
                    }
                    parsableByteArray.skipBytes(4);
                    int bytesLeft = parsableByteArray.bytesLeft() / 4;
                    if (!z5 && bytesLeft > 0) {
                        iArr = new int[bytesLeft];
                        int i8 = 0;
                        while (true) {
                            if (i8 >= bytesLeft) {
                                z3 = true;
                                break;
                            }
                            int readInt2 = parsableByteArray.readInt();
                            iArr[i8] = readInt2;
                            if (isCompatibleBrand(readInt2, z2)) {
                                z3 = true;
                                z5 = true;
                                break;
                            }
                            i8++;
                        }
                    } else {
                        z3 = true;
                        iArr = null;
                    }
                    if (!z5) {
                        NoDeclaredBrandSniffFailure noDeclaredBrandSniffFailure = new NoDeclaredBrandSniffFailure();
                        if (iArr != null) {
                            ImmutableIntArray immutableIntArray = ImmutableIntArray.EMPTY;
                            if (iArr.length == 0) {
                                ImmutableIntArray immutableIntArray2 = ImmutableIntArray.EMPTY;
                            } else {
                                new ImmutableIntArray(Arrays.copyOf(iArr, iArr.length));
                            }
                        } else {
                            ImmutableIntArray immutableIntArray3 = ImmutableIntArray.EMPTY;
                        }
                        return noDeclaredBrandSniffFailure;
                    }
                }
                i5 = i3;
                z4 = z3;
                length = j;
            }
            j4 = -1;
        }
        i = i5;
        if (!z5) {
            return NoDeclaredBrandSniffFailure.INSTANCE;
        }
        if (z != i) {
            return i != 0 ? NoDeclaredBrandSniffFailure.FILE_FRAGMENTED : NoDeclaredBrandSniffFailure.FILE_NOT_FRAGMENTED;
        }
        return null;
    }

    public static int parseIntegerAttribute(ParsableByteArray parsableByteArray) {
        int readInt = parsableByteArray.readInt();
        if (parsableByteArray.readInt() == 1684108385) {
            parsableByteArray.skipBytes(8);
            int i = readInt - 16;
            if (i == 1) {
                return parsableByteArray.readUnsignedByte();
            }
            if (i == 2) {
                return parsableByteArray.readUnsignedShort();
            }
            if (i != 3) {
                if (i == 4 && (parsableByteArray.data[parsableByteArray.position] & 128) == 0) {
                    return parsableByteArray.readUnsignedIntToInt();
                }
            } else {
                return parsableByteArray.readUnsignedInt24();
            }
        }
        Log.w("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }
}
