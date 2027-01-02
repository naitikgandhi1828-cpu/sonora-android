package com.sonora.player.tags;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import coil.disk.DiskLruCache$$ExternalSyntheticLambda0;
import coil.network.HttpException;
import coil.size.Dimension;
import coil.util.Collections;
import com.sonora.player.App$$ExternalSyntheticLambda0;
import com.sonora.player.audio.QueueModel$$ExternalSyntheticLambda2;
import com.sonora.player.drive.DriveAPI$$ExternalSyntheticLambda3;
import com.sonora.player.tags.ArtworkChange;
import com.sonora.player.tags.ID3;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FileSystemException;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.ranges.IntProgressionIterator;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.http1.HeadersReader;
import okio.internal.ZipFilesKt$buildIndex$$inlined$sortedBy$1;

/* loaded from: classes.dex */
public abstract class BytesKt {
    public static final int[] bitratesV1L1 = {0, 32, 64, 96, 128, 160, 192, 224, 256, 288, 320, 352, 384, 416, 448};
    public static final int[] bitratesV1L2 = {0, 32, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384};
    public static final int[] bitratesV1L3 = {0, 32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320};
    public static final int[] bitratesV2L1 = {0, 32, 48, 56, 64, 80, 96, 112, 128, 144, 160, 176, 192, 224, 256};
    public static final int[] bitratesV2L23 = {0, 8, 16, 24, 32, 40, 48, 56, 64, 80, 96, 112, 128, 144, 160};
    public static final int[] sampleRatesV1 = {44100, 48000, 32000};

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:37:0x023a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void apply(byte[] bArr, TagFields tagFields) {
        boolean z = true;
        int indexOf = ArraysKt.indexOf(bArr, (byte) 61);
        if (indexOf <= 0) {
        }
        Charset charset = Charsets.UTF_8;
        String str = new String(bArr, 0, indexOf, charset);
        String str2 = new String(bArr, indexOf + 1, (bArr.length - indexOf) - 1, charset);
        String upperCase = str.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        int hashCode = upperCase.hashCode();
        byte[] bArr2 = null;
        byte[] bArr3 = null;
        r10 = null;
        Integer num = null;
        r10 = null;
        Integer num2 = null;
        boolean z2 = tagFields.wantArtwork;
        switch (hashCode) {
            case -2034443276:
                if (!upperCase.equals("LYRICS")) {
                }
                tagFields.takeLyrics(str2);
                break;
            case -1935137620:
                if (!upperCase.equals("TOTALTRACKS")) {
                }
                if (tagFields.trackTotal != null) {
                    Integer swiftInt = TagParsingKt.toSwiftInt(TagParsingKt.trimSpaces(str2));
                    if (swiftInt != null && swiftInt.intValue() > 0) {
                        num = swiftInt;
                    }
                    tagFields.trackTotal = num;
                    break;
                }
                break;
            case -1396715976:
                if (!upperCase.equals("ALBUM ARTIST")) {
                }
                tagFields.albumArtist = TagFields.text(tagFields.albumArtist, str2);
                break;
            case -1318558921:
                if (!upperCase.equals("ALBUM_ARTIST")) {
                }
                tagFields.albumArtist = TagFields.text(tagFields.albumArtist, str2);
                break;
            case -1131813369:
                if (!upperCase.equals("UNSYNCEDLYRICS")) {
                }
                tagFields.takeLyrics(str2);
                break;
            case -859839128:
                if (upperCase.equals("REPLAYGAIN_ALBUM_GAIN") && tagFields.replayGainAlbum == null) {
                    Regex regex = TagParsing.plainNumber;
                    tagFields.replayGainAlbum = TagParsing.number(TagParsingKt.trimSpaces(StringsKt__StringsJVMKt.replace(str2, "dB", "", true)));
                    break;
                }
                break;
            case -321425939:
                if (upperCase.equals("R128_TRACK_GAIN") && tagFields.r128Track == null) {
                    tagFields.r128Track = TagParsingKt.toSwiftInt(TagParsingKt.trimSpaces(str2)) != null ? Double.valueOf((r12.intValue() / 256.0d) + 5.0d) : null;
                    break;
                }
                break;
            case -113312716:
                if (upperCase.equals("TRACKNUMBER")) {
                    tagFields.takeTrack(str2);
                    break;
                }
                break;
            case 2090926:
                if (!upperCase.equals("DATE")) {
                }
                tagFields.takeYear(str2);
                break;
            case 2719805:
                if (!upperCase.equals("YEAR")) {
                }
                tagFields.takeYear(str2);
                break;
            case 62359119:
                if (upperCase.equals("ALBUM")) {
                    tagFields.album = TagFields.text(tagFields.album, str2);
                    break;
                }
                break;
            case 67703139:
                if (upperCase.equals("GENRE")) {
                    tagFields.genre = TagFields.joined(tagFields.genre, str2);
                    break;
                }
                break;
            case 79833656:
                if (upperCase.equals("TITLE")) {
                    tagFields.title = TagFields.text(tagFields.title, str2);
                    break;
                }
                break;
            case 183284000:
                if (upperCase.equals("COMPOSER")) {
                    tagFields.composer = TagFields.joined(tagFields.composer, str2);
                    break;
                }
                break;
            case 428414940:
                if (!upperCase.equals("DESCRIPTION")) {
                }
                tagFields.comment = TagFields.text(tagFields.comment, str2);
                break;
            case 430860108:
                if (upperCase.equals("COVERART")) {
                    if (!tagFields.hasArtwork && str2.length() <= 0) {
                        z = false;
                    }
                    tagFields.hasArtwork = z;
                    if (z2) {
                        try {
                            bArr2 = Base64.getMimeDecoder().decode(str2);
                        } catch (IllegalArgumentException unused) {
                        }
                        tagFields.offerArtwork(3, bArr2);
                        break;
                    }
                }
                break;
            case 433790460:
                if (upperCase.equals("METADATA_BLOCK_PICTURE") && str2.length() != 0) {
                    if (!z2) {
                        tagFields.hasArtwork = true;
                        break;
                    } else {
                        try {
                            bArr3 = Base64.getMimeDecoder().decode(str2);
                        } catch (IllegalArgumentException unused2) {
                        }
                        if (bArr3 != null) {
                            tagFields.offerFlacPicture(bArr3);
                            break;
                        }
                    }
                }
                break;
            case 993300766:
                if (upperCase.equals("DISCNUMBER") && tagFields.discNumber == null) {
                    Integer num3 = (Integer) TagParsing.parsePair(str2).first;
                    if (num3 != null && num3.intValue() > 0) {
                        num2 = num3;
                    }
                    tagFields.discNumber = num2;
                    break;
                }
                break;
            case 1146280972:
                if (upperCase.equals("REPLAYGAIN_TRACK_GAIN") && tagFields.replayGainTrack == null) {
                    Regex regex2 = TagParsing.plainNumber;
                    tagFields.replayGainTrack = TagParsing.number(TagParsingKt.trimSpaces(StringsKt__StringsJVMKt.replace(str2, "dB", "", true)));
                    break;
                }
                break;
            case 1146552684:
                if (upperCase.equals("REPLAYGAIN_TRACK_PEAK")) {
                    tagFields.takePeakTrack(str2);
                    break;
                }
                break;
            case 1664281817:
                if (!upperCase.equals("TRACKTOTAL")) {
                }
                if (tagFields.trackTotal != null) {
                }
                break;
            case 1668381247:
                if (!upperCase.equals("COMMENT")) {
                }
                tagFields.comment = TagFields.text(tagFields.comment, str2);
                break;
            case 1746739798:
                if (!upperCase.equals("ALBUMARTIST")) {
                }
                tagFields.albumArtist = TagFields.text(tagFields.albumArtist, str2);
                break;
            case 1939198791:
                if (upperCase.equals("ARTIST")) {
                    tagFields.artist = TagFields.joined(tagFields.artist, str2);
                    break;
                }
                break;
            case 1967421257:
                if (upperCase.equals("R128_ALBUM_GAIN") && tagFields.r128Album == null) {
                    tagFields.r128Album = TagParsingKt.toSwiftInt(TagParsingKt.trimSpaces(str2)) != null ? Double.valueOf((r12.intValue() / 256.0d) + 5.0d) : null;
                    break;
                }
                break;
        }
    }

    public static final String applyFields$numberText(Integer num) {
        if (num == null) {
            return null;
        }
        return num.intValue() > 0 ? num.toString() : "";
    }

    public static final void applyFields$replace(ArrayList arrayList, MP4TagWriter$Item mP4TagWriter$Item, Function1 function1) {
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (((Boolean) function1.invoke(it.next())).booleanValue()) {
                break;
            } else {
                i++;
            }
        }
        CollectionsKt__MutableCollectionsKt.removeAll(arrayList, function1);
        if (mP4TagWriter$Item == null) {
            return;
        }
        if (i >= 0) {
            arrayList.add(i, mP4TagWriter$Item);
        } else {
            arrayList.add(mP4TagWriter$Item);
        }
    }

    public static final void applyFields$setField(ArrayList arrayList, List list, String str) {
        if (str == null) {
            return;
        }
        CollectionsKt__MutableCollectionsKt.removeAll(arrayList, new DiskLruCache$$ExternalSyntheticLambda0(9, list));
        if (str.length() > 0) {
            byte[] bytes = (list.get(0) + "=" + str).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            arrayList.add(bytes);
        }
    }

    public static final void applyFields$text(String str, String str2, String str3, ArrayList arrayList) {
        MP4TagWriter$Item mP4TagWriter$Item;
        if (str == null) {
            return;
        }
        if (str.length() > 0) {
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            mP4TagWriter$Item = dataItem(1, str2, bytes);
        } else {
            mP4TagWriter$Item = null;
        }
        applyFields$replace(arrayList, mP4TagWriter$Item, new DriveAPI$$ExternalSyntheticLambda3(1, str2, str3));
    }

    public static HeadersReader atom(String str, HeadersReader headersReader) {
        long j = 8 + headersReader.headerLimit;
        if (j > 2147483647L) {
            throw new TagWriteError$Malformed("Couldn't save the file: ".concat("the tags are too large (artwork over 2 GB?)"));
        }
        byte[] bArr = new byte[8];
        putU32be(bArr, 0, j);
        System.arraycopy(fourCCBytes(str), 0, bArr, 4, 4);
        HeadersReader headersReader2 = new HeadersReader();
        headersReader2.add(bArr, 0, 8);
        headersReader2.add(headersReader);
        return headersReader2;
    }

    public static final byte[] bytesOf(Function1 function1) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        function1.invoke(byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0056 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0058 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean canWrite(String fileExtension) {
        Intrinsics.checkNotNullParameter(fileExtension, "fileExtension");
        String lowerCase = fileExtension.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case 96323:
                return lowerCase.equals("aac");
            case 106458:
                if (lowerCase.equals("m4a")) {
                }
                break;
            case 106459:
                if (!lowerCase.equals("m4b")) {
                }
                break;
            case 108272:
                if (!lowerCase.equals("mp3")) {
                }
                break;
            case 108273:
                if (!lowerCase.equals("mp4")) {
                }
                break;
            case 2996621:
                if (!lowerCase.equals("alac")) {
                }
                break;
            case 3145576:
                if (!lowerCase.equals("flac")) {
                }
                break;
        }
    }

    public static final boolean carryOver$has(ArrayList arrayList, String... strArr) {
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (ArraysKt.contains(strArr, ((ID3TagWriter$Frame) it.next()).id)) {
                return true;
            }
        }
        return false;
    }

    public static MP4TagWriter$Child child(byte[] bArr, MP4TagWriter$Child mP4TagWriter$Child, String str) {
        Object obj;
        Iterator it = children(bArr, mP4TagWriter$Child.getBodyStart(), mP4TagWriter$Child.end).list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((MP4TagWriter$Child) obj).type.equals(str)) {
                break;
            }
        }
        return (MP4TagWriter$Child) obj;
    }

    public static MP4TagWriter$Children children(byte[] bArr, int i, int i2) {
        MemSrc memSrc = new MemSrc(bArr);
        ArrayList arrayList = new ArrayList();
        while (i < i2) {
            memSrc.seek(i);
            Atom next = Atoms.next(memSrc, i2, false);
            if (next == null) {
                break;
            }
            arrayList.add(new MP4TagWriter$Child(next.type, i, next.headerSize, (int) next.getEnd()));
            i = (int) next.getEnd();
        }
        return new MP4TagWriter$Children(i, arrayList);
    }

    public static void collectFragmentPatches(BinFile binFile, MP4TagWriter$Layout mP4TagWriter$Layout, long j, ArrayList arrayList) {
        Iterator it;
        Atom atom;
        long j2;
        long j3;
        ArrayList arrayList2;
        long j4;
        BinFile binFile2 = binFile;
        ArrayList arrayList3 = arrayList;
        Atom atom2 = mP4TagWriter$Layout.moov;
        long end = atom2.getEnd() + mP4TagWriter$Layout.freeAfterMoov;
        Iterator it2 = mP4TagWriter$Layout.topLevel.iterator();
        while (it2.hasNext()) {
            Atom atom3 = (Atom) it2.next();
            String str = atom3.type;
            int hashCode = str.hashCode();
            int i = 16;
            int i2 = atom3.headerSize;
            long j5 = atom3.start;
            long j6 = atom3.size;
            if (hashCode != 3348872) {
                if (hashCode != 3357433) {
                    if (hashCode == 3530090 && str.equals("sidx") && atom3.getEnd() <= atom2.start && 32 <= j6 && j6 < 1048577) {
                        binFile2.seek(j5);
                        byte[] read = binFile2.read((int) j6);
                        int u8 = u8(i2, read);
                        int i3 = u8 == 0 ? i2 + 16 : i2 + 20;
                        boolean z = u8 != 0;
                        if ((z ? 8 : 4) + i3 > read.length) {
                            continue;
                        } else {
                            long u64be = z ? u64be(i3, read) : u32be(i3, read);
                            if (atom3.getEnd() + u64be >= end) {
                                long j7 = u64be + j;
                                if (j7 < 0 || (!z && j7 > 4294967295L)) {
                                    throw new TagWriteError$Malformed("Couldn't save the file: ".concat("the file's segment index can't hold the new layout"));
                                }
                                byte[] bArr = new byte[z ? 8 : 4];
                                if (z) {
                                    putU64be(bArr, 0, j7);
                                } else {
                                    putU32be(bArr, 0, j7);
                                }
                                arrayList3.add(new MP4TagWriter$Patch(j5 + i3, bArr));
                            } else {
                                continue;
                            }
                        }
                    }
                } else if (str.equals("moof") && j5 >= end && j6 <= 67108864) {
                    binFile2.seek(j5);
                    byte[] read2 = binFile2.read((int) j6);
                    MP4TagWriter$Children children = children(read2, i2, read2.length);
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it3 = children.list.iterator();
                    while (it3.hasNext()) {
                        Object next = it3.next();
                        if (((MP4TagWriter$Child) next).type.equals("traf")) {
                            arrayList4.add(next);
                        }
                    }
                    Iterator it4 = arrayList4.iterator();
                    while (it4.hasNext()) {
                        MP4TagWriter$Child child = child(read2, (MP4TagWriter$Child) it4.next(), "tfhd");
                        if (child != null) {
                            int bodyStart = child.getBodyStart();
                            if (child.end - bodyStart >= 16 && (u32be(bodyStart, read2) & 1) != 0) {
                                long u64be2 = u64be(bodyStart + 8, read2);
                                if (u64be2 >= end) {
                                    byte[] bArr2 = read2;
                                    byte[] bArr3 = new byte[8];
                                    putU64be(bArr3, 0, u64be2 + j);
                                    arrayList3.add(new MP4TagWriter$Patch(bodyStart + j5 + 8, bArr3));
                                    read2 = bArr2;
                                    it4 = it4;
                                }
                            }
                        }
                    }
                }
            } else if (str.equals("mfra")) {
                if (j5 >= end && j6 <= 67108864) {
                    binFile2.seek(j5);
                    byte[] read3 = binFile2.read((int) j6);
                    MP4TagWriter$Children children2 = children(read3, i2, read3.length);
                    ArrayList arrayList5 = new ArrayList();
                    Iterator it5 = children2.list.iterator();
                    while (it5.hasNext()) {
                        Object next2 = it5.next();
                        if (((MP4TagWriter$Child) next2).type.equals("tfra")) {
                            arrayList5.add(next2);
                        }
                    }
                    Iterator it6 = arrayList5.iterator();
                    while (it6.hasNext()) {
                        MP4TagWriter$Child mP4TagWriter$Child = (MP4TagWriter$Child) it6.next();
                        int bodyStart2 = mP4TagWriter$Child.getBodyStart();
                        if (mP4TagWriter$Child.end - bodyStart2 < i) {
                            it = it2;
                            atom = atom2;
                            j4 = end;
                            j2 = j5;
                            arrayList2 = arrayList3;
                        } else {
                            int u82 = u8(bodyStart2, read3);
                            long u32be = u32be(bodyStart2 + 8, read3);
                            int i4 = ((int) ((u32be >> 4) & 3)) + 1;
                            it = it2;
                            int i5 = ((int) ((u32be >> 2) & 3)) + 1;
                            int i6 = ((int) (u32be & 3)) + 1;
                            atom = atom2;
                            long u32be2 = u32be(bodyStart2 + 12, read3);
                            boolean z2 = u82 == 1;
                            int i7 = (z2 ? 16 : 8) + i4 + i5 + i6;
                            j2 = j5;
                            if (i7 * u32be2 <= r8 - 16) {
                                int i8 = bodyStart2 + 16;
                                int i9 = (int) u32be2;
                                int i10 = 0;
                                while (i10 < i9) {
                                    int i11 = (z2 ? 8 : 4) + i8;
                                    long u64be3 = z2 ? u64be(i11, read3) : u32be(i11, read3);
                                    if (u64be3 >= end) {
                                        long j8 = u64be3 + j;
                                        if (j8 < 0 || (!z2 && j8 > 4294967295L)) {
                                            throw new TagWriteError$Malformed("Couldn't save the file: ".concat("the file is too large for its 32-bit index"));
                                        }
                                        byte[] bArr4 = new byte[z2 ? 8 : 4];
                                        if (z2) {
                                            putU64be(bArr4, 0, j8);
                                        } else {
                                            putU32be(bArr4, 0, j8);
                                        }
                                        j3 = end;
                                        arrayList.add(new MP4TagWriter$Patch(j2 + i11, bArr4));
                                    } else {
                                        j3 = end;
                                    }
                                    i8 += i7;
                                    i10++;
                                    end = j3;
                                }
                            }
                            arrayList2 = arrayList;
                            j4 = end;
                        }
                        it2 = it;
                        arrayList3 = arrayList2;
                        atom2 = atom;
                        end = j4;
                        j5 = j2;
                        i = 16;
                    }
                }
                binFile2 = binFile;
            } else {
                continue;
            }
        }
    }

    public static void copyPatched(RandomAccessFile randomAccessFile, long j, long j2, OutputStream outputStream, ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        long j3 = j;
        while (it.hasNext()) {
            MP4TagWriter$Patch mP4TagWriter$Patch = (MP4TagWriter$Patch) it.next();
            long j4 = mP4TagWriter$Patch.offset;
            byte[] bArr = mP4TagWriter$Patch.bytes;
            long length = j4 + bArr.length;
            if (j4 >= j3 && length <= j2) {
                copyRange(randomAccessFile, j3, j4, outputStream);
                outputStream.write(bArr);
                j3 = length;
            }
        }
        copyRange(randomAccessFile, j3, j2, outputStream);
    }

    public static final void copyRange(RandomAccessFile randomAccessFile, long j, long j2, OutputStream out) {
        Intrinsics.checkNotNullParameter(out, "out");
        if (j2 <= j) {
            return;
        }
        byte[] bArr = new byte[262144];
        randomAccessFile.seek(j);
        while (true) {
            j2 -= j;
            if (j2 <= 0) {
                return;
            }
            int read = randomAccessFile.read(bArr, 0, (int) Math.min(j2, 262144));
            if (read < 0) {
                throw new EOFException("the file got shorter while it was being copied");
            }
            out.write(bArr, 0, read);
            j = read;
        }
    }

    public static MP4TagWriter$Item dataItem(int i, String str, byte[] bArr) {
        byte[] bArr2 = new byte[8];
        putU32be(bArr2, 0, i);
        return new MP4TagWriter$Item(str, atom(str, Dimension.listOf(atom("data", CollectionsKt__CollectionsKt.listOf((Object[]) new byte[][]{bArr2, bArr})))));
    }

    public static String embeddableMimeType(byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (isJPEG(data)) {
            return "image/jpeg";
        }
        if (isPNG(data)) {
            return "image/png";
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005c A[LOOP:0: B:2:0x000b->B:14:0x005c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0061 A[EDGE_INSN: B:15:0x0061->B:16:0x0061 BREAK  A[LOOP:0: B:2:0x000b->B:14:0x005c], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ID3.Picture firstData(BinFile binFile, Atom atom, long j) {
        Set set = Atoms.metaChildTypes;
        long bodyStart = atom.getBodyStart();
        long end = atom.getEnd();
        ID3.Picture picture = null;
        while (bodyStart < end) {
            binFile.seek(bodyStart);
            boolean z = false;
            Atom next = Atoms.next(binFile, end, false);
            if (next == null) {
                break;
            }
            if (next.type.equals("data")) {
                long j2 = next.size - next.headerSize;
                if (j2 >= 8) {
                    long j3 = j2 - 8;
                    if (j3 <= j) {
                        binFile.seek(next.getBodyStart());
                        int u32be = (int) (u32be(binFile) & 16777215);
                        binFile.skip(4L);
                        picture = new ID3.Picture(u32be, binFile.read((int) j3));
                    }
                    if (z) {
                        break;
                    }
                    bodyStart = next.getEnd();
                }
            }
            z = true;
            if (z) {
            }
        }
        return picture;
    }

    public static String formatNumberPair(Integer num, Integer num2) {
        if (num == null || num.intValue() <= 0) {
            return null;
        }
        if (num2 == null || num2.intValue() <= 0) {
            return num.toString();
        }
        return num + "/" + num2;
    }

    public static final String fourCC(int i, byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return new String(bArr, i, 4, Charsets.ISO_8859_1);
    }

    public static final byte[] fourCCBytes(String str) {
        byte[] bytes = str.getBytes(Charsets.ISO_8859_1);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    public static byte[] frameBody(byte[] raw, int i, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        if (i == 2) {
            return raw;
        }
        if (i == 3) {
            if ((i2 & 64) != 0) {
                return null;
            }
            boolean z2 = (i2 & 128) != 0;
            int i3 = z2 ? 4 : 0;
            if ((i2 & 32) != 0) {
                i3++;
            }
            if (i3 > raw.length) {
                return null;
            }
            if (!z2) {
                return i3 == 0 ? raw : ArraysKt.copyOfRange(raw, i3, raw.length);
            }
            List list = ID3.genres;
            return ID3.inflate(i3, raw);
        }
        if ((i2 & 4) != 0) {
            return null;
        }
        int i4 = (i2 & 64) != 0 ? 1 : 0;
        if ((1 & i2) != 0) {
            i4 += 4;
        }
        if (i4 > raw.length) {
            return null;
        }
        if (i4 != 0) {
            raw = ArraysKt.copyOfRange(raw, i4, raw.length);
        }
        if ((i2 & 2) != 0 || z) {
            List list2 = ID3.genres;
            raw = ID3.removeUnsynchronisation(raw);
        }
        if ((i2 & 8) == 0) {
            return raw;
        }
        List list3 = ID3.genres;
        return ID3.inflate(0, raw);
    }

    public static int frameLength(int i, byte[] bArr) {
        int i2 = i + 4;
        int i3 = 0;
        if (i2 > bArr.length) {
            return 0;
        }
        int u8 = u8(i, bArr);
        int u82 = u8(i + 1, bArr);
        int u83 = u8(i + 2, bArr);
        if (u8 == 255 && (u82 & 224) == 224) {
            int i4 = (u82 >> 3) & 3;
            int i5 = (u82 >> 1) & 3;
            if (i5 == 0) {
                if ((u82 & 240) != 240 || i + 6 > bArr.length || ((u83 >> 2) & 15) > 12) {
                    return 0;
                }
                int u84 = (u8(i + 5, bArr) >> 5) | (u8(i2, bArr) << 3) | ((u8(i + 3, bArr) & 3) << 11);
                if (u84 >= 7) {
                    return u84;
                }
                return 0;
            }
            if (i4 == 1) {
                return 0;
            }
            int i6 = u83 >> 4;
            int i7 = (u83 >> 2) & 3;
            if (i6 != 0 && i6 != 15 && i7 != 3) {
                int i8 = (u83 >> 1) & 1;
                int i9 = sampleRatesV1[i7];
                if (i4 == 2) {
                    i3 = 1;
                } else if (i4 != 3) {
                    i3 = 2;
                }
                int i10 = i9 >> i3;
                int i11 = (i4 == 3 && i5 == 3) ? bitratesV1L1[i6] : (i4 == 3 && i5 == 2) ? bitratesV1L2[i6] : i4 == 3 ? bitratesV1L3[i6] : i5 == 3 ? bitratesV2L1[i6] : bitratesV2L23[i6];
                if (i5 == 3) {
                    return (((i11 * 12000) / i10) + i8) * 4;
                }
                return ((i5 == 2 || i4 == 3) ? (i11 * 144000) / i10 : (i11 * 72000) / i10) + i8;
            }
        }
        return 0;
    }

    public static final boolean frameSizeV24$lands(ByteSrc byteSrc, long j) {
        long position = byteSrc.getPosition() + j;
        if (position > byteSrc.getLimit()) {
            return false;
        }
        if (byteSrc.getLimit() - position < 10) {
            return true;
        }
        long position2 = byteSrc.getPosition();
        byteSrc.seek(position);
        byte[] read = byteSrc.read(4);
        byteSrc.seek(position2);
        if (u8(0, read) != 0) {
            Iterable until = Collections.until(0, 4);
            if (!(until instanceof Collection) || !((Collection) until).isEmpty()) {
                IntProgressionIterator it = until.iterator();
                while (it.hasNext) {
                    int nextInt = it.nextInt();
                    List list = ID3.genres;
                    if (!ID3.isFrameIDByte(u8(nextInt, read))) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static final boolean hasAscii(int i, String str, byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        if (i < 0 || str.length() + i > bArr.length) {
            return false;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (bArr[i + i2] != ((byte) str.charAt(i2))) {
                return false;
            }
        }
        return true;
    }

    public static ImageInfo heif(byte[] bArr) {
        if (bArr.length < 12) {
            return null;
        }
        String fourCC = fourCC(8, bArr);
        switch (fourCC.hashCode()) {
            case 3006482:
                if (!fourCC.equals("avif")) {
                    return null;
                }
                break;
            case 3006495:
                if (!fourCC.equals("avis")) {
                    return null;
                }
                break;
            case 3198679:
                if (!fourCC.equals("heic")) {
                    return null;
                }
                break;
            case 3198689:
                if (!fourCC.equals("heim")) {
                    return null;
                }
                break;
            case 3198695:
                if (!fourCC.equals("heis")) {
                    return null;
                }
                break;
            case 3198700:
                if (!fourCC.equals("heix")) {
                    return null;
                }
                break;
            case 3199082:
                if (!fourCC.equals("hevc")) {
                    return null;
                }
                break;
            case 3199103:
                if (!fourCC.equals("hevx")) {
                    return null;
                }
                break;
            case 3351335:
                if (!fourCC.equals("mif1")) {
                    return null;
                }
                break;
            case 3360945:
                if (!fourCC.equals("msf1")) {
                    return null;
                }
                break;
            default:
                return null;
        }
        return new ImageInfo("image/heic", 0, 0, false);
    }

    public static boolean isJPEG(byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return data.length >= 3 && u8(0, data) == 255 && u8(1, data) == 216 && u8(2, data) == 255;
    }

    public static boolean isPNG(byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return data.length >= 8 && u8(0, data) == 137 && hasAscii(1, "PNG", data) && u8(4, data) == 13 && u8(5, data) == 10 && u8(6, data) == 26 && u8(7, data) == 10;
    }

    public static int jpegExifOrientation(byte[] bArr) {
        int i;
        int u16be;
        int i2;
        boolean z;
        int i3 = 2;
        while (true) {
            int i4 = i3 + 4;
            if (i4 > bArr.length || u8(i3, bArr) != 255) {
                return 1;
            }
            int i5 = i3 + 1;
            int u8 = u8(i5, bArr);
            if (u8 == 255) {
                i3 = i5;
            } else if (u8 == 1 || (208 <= u8 && u8 < 217)) {
                i3 += 2;
            } else {
                if (u8 == 217 || u8 == 218 || (u16be = u16be((i = i3 + 2), bArr)) < 2) {
                    return 1;
                }
                if (u8 == 225 && u16be >= 16 && hasAscii(i4, "Exif", bArr) && (i2 = i + u16be) <= bArr.length) {
                    int i6 = i3 + 10;
                    Integer num = null;
                    if (i3 + 18 <= i2) {
                        int i7 = 0;
                        if (hasAscii(i6, "II", bArr)) {
                            z = true;
                        } else if (hasAscii(i6, "MM", bArr)) {
                            z = false;
                        }
                        if (tiffOrientation$u16(i3 + 12, z, bArr) == 42) {
                            int i8 = i3 + 14;
                            long u32le = z ? u32le(i8, bArr) : u32be(i8, bArr);
                            if (u32le >= 8 && u32le <= (i2 - i6) - 2) {
                                int i9 = i6 + ((int) u32le);
                                int tiffOrientation$u16 = tiffOrientation$u16(i9, z, bArr);
                                while (true) {
                                    if (i7 >= tiffOrientation$u16) {
                                        break;
                                    }
                                    int i10 = (i7 * 12) + i9 + 2;
                                    if (i10 + 12 > i2) {
                                        break;
                                    }
                                    if (tiffOrientation$u16(i10, z, bArr) == 274) {
                                        int tiffOrientation$u162 = tiffOrientation$u16(i10 + 8, z, bArr);
                                        if (1 <= tiffOrientation$u162 && tiffOrientation$u162 < 9) {
                                            num = Integer.valueOf(tiffOrientation$u162);
                                        }
                                    } else {
                                        i7++;
                                    }
                                }
                            }
                        }
                    }
                    if (num != null) {
                        return num.intValue();
                    }
                }
                i3 += u16be + 2;
            }
        }
    }

    public static boolean keyMatches(byte[] bArr, List list) {
        String upperCase;
        int indexOf = ArraysKt.indexOf(bArr, (byte) 61);
        if (indexOf < 0) {
            upperCase = null;
        } else {
            upperCase = new String(bArr, 0, indexOf, Charsets.UTF_8).toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        }
        if (upperCase == null || list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String upperCase2 = ((String) it.next()).toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
            if (upperCase2.equals(upperCase)) {
                return true;
            }
        }
        return false;
    }

    public static Pair numberPair(String str, ArrayList arrayList) {
        Object obj;
        Object obj2;
        Iterator it = arrayList.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            if (((MP4TagWriter$Item) obj2).type.equals(str)) {
                break;
            }
        }
        MP4TagWriter$Item mP4TagWriter$Item = (MP4TagWriter$Item) obj2;
        if (mP4TagWriter$Item == null) {
            return new Pair(0, 0);
        }
        byte[] bArr = mP4TagWriter$Item.bytes;
        Iterator it2 = children(bArr, 8, bArr.length).list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (((MP4TagWriter$Child) next).type.equals("data")) {
                obj = next;
                break;
            }
        }
        MP4TagWriter$Child mP4TagWriter$Child = (MP4TagWriter$Child) obj;
        if (mP4TagWriter$Child == null) {
            return new Pair(0, 0);
        }
        int bodyStart = mP4TagWriter$Child.getBodyStart();
        return mP4TagWriter$Child.end - (bodyStart + 8) < 6 ? new Pair(0, 0) : new Pair(Integer.valueOf(u16be(bodyStart + 10, bArr)), Integer.valueOf(u16be(bodyStart + 12, bArr)));
    }

    public static ImageInfo of(byte[] bArr) {
        ImageInfo imageInfo;
        ImageInfo imageInfo2;
        int u16be;
        if (bArr == null || bArr.length < 8) {
            return null;
        }
        try {
            if (isJPEG(bArr)) {
                int i = 2;
                while (true) {
                    if (i + 4 > bArr.length) {
                        break;
                    }
                    if (u8(i, bArr) != 255) {
                        imageInfo2 = new ImageInfo("image/jpeg", 0, 0, false);
                        break;
                    }
                    int i2 = i + 1;
                    int u8 = u8(i2, bArr);
                    if (u8 == 255) {
                        i = i2;
                    } else {
                        if (u8 != 1 && (208 > u8 || u8 >= 217)) {
                            if (u8 == 217 || u8 == 218 || (u16be = u16be(i + 2, bArr)) < 2) {
                                break;
                            }
                            if (192 > u8 || u8 >= 208 || u8 == 196 || u8 == 200 || u8 == 204) {
                                i += u16be + 2;
                            } else if (i + 9 <= bArr.length) {
                                imageInfo = new ImageInfo("image/jpeg", u16be(i + 7, bArr), u16be(i + 5, bArr), false);
                            }
                        }
                        i += 2;
                    }
                }
                return imageInfo2;
            }
            if (isPNG(bArr)) {
                return png(bArr);
            }
            if (!hasAscii(0, "GIF87a", bArr) && !hasAscii(0, "GIF89a", bArr)) {
                if (hasAscii(0, "RIFF", bArr) && hasAscii(8, "WEBP", bArr)) {
                    return webp(bArr);
                }
                if (!hasAscii(0, "BM", bArr)) {
                    if (hasAscii(4, "ftyp", bArr)) {
                        return heif(bArr);
                    }
                    return null;
                }
                if (bArr.length >= 26 && u8(6, bArr) == 0 && u8(7, bArr) == 0 && u8(8, bArr) == 0 && u8(9, bArr) == 0) {
                    int u32le = (int) u32le(18, bArr);
                    int u32le2 = (int) u32le(22, bArr);
                    if (u32le > 0 && u32le2 != 0) {
                        imageInfo = new ImageInfo("image/bmp", u32le, Math.abs(u32le2), false);
                    }
                    return null;
                }
                return null;
            }
            if (bArr.length < 10) {
                return null;
            }
            imageInfo = new ImageInfo("image/gif", u8(6, bArr) | (u8(7, bArr) << 8), (u8(9, bArr) << 8) | u8(8, bArr), true);
            return imageInfo;
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public static FLACTagWriter$Parsed parse(RandomAccessFile randomAccessFile) {
        int i = 0;
        long length = randomAccessFile.length();
        long j = 0;
        if (length >= 10) {
            byte[] bArr = new byte[10];
            randomAccessFile.seek(0L);
            randomAccessFile.readFully(bArr);
            if (hasAscii(0, "ID3", bArr)) {
                List list = ID3.genres;
                if (ID3.decodeSyncsafe(6, bArr) == null) {
                    throw new TagWriteError$Malformed("invalid ID3 tag in front of FLAC data", 0);
                }
                j = r7.intValue() + 10;
                if ((u8(5, bArr) & 16) != 0) {
                    j += 10;
                }
                if (j > length) {
                    throw new TagWriteError$Malformed("ID3 tag is larger than the file", 0);
                }
            }
        }
        byte[] bArr2 = new byte[4];
        long j2 = 4;
        long j3 = j + j2;
        if (length < j3) {
            throw new TagWriteError$Malformed("not a FLAC file (missing fLaC marker)", 0);
        }
        randomAccessFile.seek(j);
        randomAccessFile.readFully(bArr2);
        if (!hasAscii(0, "fLaC", bArr2)) {
            throw new TagWriteError$Malformed("not a FLAC file (missing fLaC marker)", 0);
        }
        ArrayList arrayList = new ArrayList();
        byte[] bArr3 = new byte[4];
        int i2 = 0;
        while (i2 == 0) {
            long j4 = j3 + j2;
            if (j4 > length) {
                throw new TagWriteError$Malformed("metadata ends unexpectedly", i);
            }
            randomAccessFile.seek(j3);
            randomAccessFile.readFully(bArr3);
            int i3 = (u8(i, bArr3) & 128) != 0 ? 1 : i;
            int u8 = u8(i, bArr3) & 127;
            if (u8 == 127) {
                throw new TagWriteError$Malformed("invalid metadata block type", i);
            }
            int u24be = u24be(1, bArr3);
            long j5 = u24be;
            if (j5 > length - j4) {
                throw new TagWriteError$Malformed("metadata block overruns the file", 0);
            }
            byte[] bArr4 = new byte[u24be];
            try {
                randomAccessFile.readFully(bArr4);
                arrayList.add(new FLACTagWriter$Block(u8, bArr4));
                j3 = j4 + j5;
                i2 = i3;
                i = 0;
            } catch (EOFException unused) {
                throw new TagWriteError$Malformed("metadata block overruns the file", 0);
            }
        }
        FLACTagWriter$Parsed fLACTagWriter$Parsed = new FLACTagWriter$Parsed();
        fLACTagWriter$Parsed.blocks = arrayList;
        fLACTagWriter$Parsed.audioStart = j3;
        fLACTagWriter$Parsed.fileLength = length;
        return fLACTagWriter$Parsed;
    }

    public static final String parse$field(byte[] bArr, int i, int i2) {
        int i3 = i;
        while (i3 < i + i2 && bArr[i3] != 0) {
            i3++;
        }
        return StringsKt.trim(new String(bArr, i, i3 - i, Charsets.ISO_8859_1)).toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0200, code lost:
    
        if (r8.equals("WXXX") == false) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0207, code lost:
    
        if (r8.equals("USLT") == false) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0210, code lost:
    
        if (r8.equals("USER") == false) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0219, code lost:
    
        if (r8.equals("SYLT") == false) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0222, code lost:
    
        if (r8.equals("OWNE") == false) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x022b, code lost:
    
        if (r8.equals("IPLS") == false) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0234, code lost:
    
        if (r8.equals("GEOB") == false) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x023d, code lost:
    
        if (r8.equals("COMR") != false) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0244, code lost:
    
        if (r8.equals("COMM") == false) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x024b, code lost:
    
        if (r8.equals("APIC") == false) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x0427, code lost:
    
        r5 = r4;
        r0 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0252, code lost:
    
        if (r7 == 2) goto L180;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:143:0x01f8. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0418 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x049f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x040a A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v31, types: [java.lang.Object, java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static MP4TagWriter$Children parseExistingTag(byte[] bArr) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        String textValue;
        String take;
        int i5;
        int i6;
        int i7;
        long u24be;
        int i8;
        byte[] bArr2;
        int i9;
        int i10;
        int i11;
        ID3TagWriter$Frame iD3TagWriter$Frame;
        ID3TagWriter$Frame iD3TagWriter$Frame2;
        ID3TagWriter$Frame iD3TagWriter$Frame3;
        ID3TagWriter$Frame iD3TagWriter$Frame4;
        ID3TagWriter$Frame iD3TagWriter$Frame5;
        ID3TagWriter$Frame iD3TagWriter$Frame6;
        byte[] bArr3 = bArr;
        int i12 = 4;
        int i13 = 0;
        if (bArr3.length < 10 || !hasAscii(0, "ID3", bArr3)) {
            return new MP4TagWriter$Children(0, new ArrayList());
        }
        int u8 = u8(3, bArr3);
        int u82 = u8(5, bArr3);
        if (u8 < 2 || u8 > 4) {
            throw new TagWriteError$Malformed(Scale$$ExternalSyntheticOutline0.m("unsupported ID3v2 version 2.", u8), 0);
        }
        List list = ID3.genres;
        Integer decodeSyncsafe = ID3.decodeSyncsafe(6, bArr3);
        if (decodeSyncsafe == null) {
            throw new TagWriteError$Malformed("invalid syncsafe size", 0);
        }
        int intValue = decodeSyncsafe.intValue();
        int i14 = intValue + 10;
        int i15 = (u8 != 4 || (u82 & 16) == 0) ? i14 : intValue + 20;
        if (i15 > bArr3.length) {
            throw new TagWriteError$Malformed("ID3 tag is larger than the file", 0);
        }
        boolean z2 = (u82 & 128) != 0;
        if (u8 == 2 && (u82 & 64) != 0) {
            return new MP4TagWriter$Children(i15, new ArrayList());
        }
        if (!z2 || u8 >= 4) {
            i = 10;
        } else {
            bArr3 = ID3.removeUnsynchronisation(ArraysKt.copyOfRange(bArr3, 10, i14));
            i14 = bArr3.length;
            i = 0;
        }
        if (u8 < 3 || (u82 & 64) == 0) {
            i2 = 6;
        } else {
            if (i + 4 > i14) {
                throw new TagWriteError$Malformed("truncated extended header", 0);
            }
            if (u8 == 3) {
                long u32be = u32be(i, bArr3);
                if (u32be > (i14 - i) - 4) {
                    throw new TagWriteError$Malformed("extended header overruns the tag", 0);
                }
                i = ((int) u32be) + 4 + i;
                i2 = 6;
            } else {
                Integer decodeSyncsafe2 = ID3.decodeSyncsafe(i, bArr3);
                if (decodeSyncsafe2 == null) {
                    throw new TagWriteError$Malformed("invalid syncsafe size", 0);
                }
                int intValue2 = decodeSyncsafe2.intValue();
                i2 = 6;
                if (intValue2 < 6) {
                    throw new TagWriteError$Malformed("bad extended header size", 0);
                }
                i += intValue2;
            }
            if (i > i14) {
                throw new TagWriteError$Malformed("extended header overruns the tag", 0);
            }
        }
        int i16 = u8 == 2 ? i2 : 10;
        int i17 = u8 == 2 ? 3 : 4;
        ArrayList arrayList = new ArrayList();
        while (true) {
            int i18 = i + i16;
            if (i18 <= i14 && u8(i, bArr3) != 0) {
                Iterable until = Collections.until(i13, i17);
                if (!(until instanceof Collection) || !((Collection) until).isEmpty()) {
                    IntProgressionIterator it = until.iterator();
                    while (it.hasNext) {
                        int nextInt = it.nextInt();
                        List list2 = ID3.genres;
                        if (!ID3.isFrameIDByte(u8(nextInt + i, bArr3))) {
                            i4 = i12;
                            i3 = u8;
                        }
                    }
                }
                String str = new String(bArr3, i, i17, Charsets.ISO_8859_1);
                if (u8 == 2) {
                    i6 = u8;
                    i7 = i16;
                    u24be = u24be(i + 3, bArr3);
                } else if (u8 != i12) {
                    i8 = u8;
                    i7 = i16;
                    u24be = u32be(i + 4, bArr3);
                    int u83 = i8 != 2 ? 0 : u8(i + 8, bArr3);
                    int u84 = i8 != 2 ? 0 : u8(i + 9, bArr3);
                    int i19 = i14;
                    if (u24be <= i14 - i18) {
                        throw new TagWriteError$Malformed(Scale$$ExternalSyntheticOutline0.m("frame ", str, " overruns the tag"), 0);
                    }
                    int i20 = ((int) u24be) + i18;
                    byte[] copyOfRange = ArraysKt.copyOfRange(bArr3, i18, i20);
                    if (u24be != 0) {
                        if (i8 == 3) {
                            bArr2 = bArr3;
                            i9 = i17;
                            i10 = i20;
                            arrayList.add(new ID3TagWriter$Frame(str, copyOfRange, u83, u84));
                        } else if (i8 != 4) {
                            List list3 = ID3.genres;
                            String str2 = (String) ID3.v22to23.get(str);
                            if (str2 != null) {
                                if (str.equals("PIC")) {
                                    byte[] pictureFromV22 = ID3.pictureFromV22(copyOfRange);
                                    if (pictureFromV22 != null) {
                                        iD3TagWriter$Frame5 = new ID3TagWriter$Frame(str2, pictureFromV22, 0, 0);
                                    }
                                } else {
                                    iD3TagWriter$Frame5 = new ID3TagWriter$Frame(str2, copyOfRange, 0, 0);
                                }
                                iD3TagWriter$Frame6 = iD3TagWriter$Frame5;
                                if (iD3TagWriter$Frame6 != null) {
                                    arrayList.add(iD3TagWriter$Frame6);
                                }
                            }
                            iD3TagWriter$Frame6 = null;
                            if (iD3TagWriter$Frame6 != null) {
                            }
                        } else {
                            byte[] frameBody = frameBody(copyOfRange, 4, u84, z2);
                            if (frameBody == null || frameBody.length == 0) {
                                bArr2 = bArr3;
                                i9 = i17;
                                i10 = i20;
                                iD3TagWriter$Frame = null;
                            } else {
                                int u85 = u8(0, frameBody);
                                bArr2 = bArr3;
                                if (!StringsKt__StringsJVMKt.startsWith(str, "T", false)) {
                                    switch (str.hashCode()) {
                                        case 2015625:
                                            break;
                                        case 2074380:
                                            break;
                                        case 2074385:
                                            break;
                                        case 2183985:
                                            break;
                                        case 2254062:
                                            break;
                                        case 2439583:
                                            break;
                                        case 2560622:
                                            break;
                                        case 2614219:
                                            break;
                                        case 2614438:
                                            break;
                                        case 2679201:
                                            break;
                                        default:
                                            i11 = 2;
                                            i9 = i17;
                                            iD3TagWriter$Frame = new ID3TagWriter$Frame(str, frameBody, 0, 0);
                                            i10 = i20;
                                            break;
                                    }
                                    if (iD3TagWriter$Frame != null) {
                                        arrayList.add(iD3TagWriter$Frame);
                                    }
                                }
                                if (u85 != 3) {
                                    i11 = 2;
                                } else {
                                    i11 = 2;
                                }
                                List list4 = ID3.genres;
                                i9 = i17;
                                int i21 = (u85 == 1 || u85 == i11) ? 2 : 1;
                                if (!StringsKt__StringsJVMKt.startsWith(str, "T", false) || str.equals("TXXX")) {
                                    i10 = i20;
                                    if (str.equals("TXXX")) {
                                        int terminator = ID3.terminator(frameBody, 1, u85);
                                        String decodeText = ID3.decodeText(u85, 1, terminator, frameBody);
                                        String joinToString$default = CollectionsKt.joinToString$default(ID3.textValues$default(frameBody, u85, Math.min(frameBody.length, terminator + i21)), "/", null, null, null, 62);
                                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                        byteArrayOutputStream.write(1);
                                        List list5 = ID3.genres;
                                        byteArrayOutputStream.write(ID3.utf16WithBOM(decodeText));
                                        byteArrayOutputStream.write(0);
                                        byteArrayOutputStream.write(0);
                                        byteArrayOutputStream.write(ID3.utf16WithBOM(joinToString$default));
                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                                        iD3TagWriter$Frame2 = new ID3TagWriter$Frame("TXXX", byteArray, 0, 0);
                                    } else {
                                        if (!str.equals("COMM") && !str.equals("USLT")) {
                                            if (str.equals("APIC")) {
                                                int terminator2 = ID3.terminator(frameBody, 1, 0) + 2;
                                                if (terminator2 <= frameBody.length) {
                                                    int terminator3 = ID3.terminator(frameBody, terminator2, u85);
                                                    String decodeText2 = ID3.decodeText(u85, terminator2, terminator3, frameBody);
                                                    int min = Math.min(frameBody.length, terminator3 + i21);
                                                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                                    byteArrayOutputStream2.write(1);
                                                    byteArrayOutputStream2.write(frameBody, 1, terminator2 - 1);
                                                    List list6 = ID3.genres;
                                                    byteArrayOutputStream2.write(ID3.utf16WithBOM(decodeText2));
                                                    byteArrayOutputStream2.write(0);
                                                    byteArrayOutputStream2.write(0);
                                                    byteArrayOutputStream2.write(frameBody, min, frameBody.length - min);
                                                    byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                                                    Intrinsics.checkNotNullExpressionValue(byteArray2, "toByteArray(...)");
                                                    iD3TagWriter$Frame4 = new ID3TagWriter$Frame(str, byteArray2, 0, 0);
                                                }
                                            } else if (str.equals("WXXX")) {
                                                int terminator4 = ID3.terminator(frameBody, 1, u85);
                                                String decodeText3 = ID3.decodeText(u85, 1, terminator4, frameBody);
                                                int min2 = Math.min(frameBody.length, terminator4 + i21);
                                                ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                                                byteArrayOutputStream3.write(1);
                                                List list7 = ID3.genres;
                                                byteArrayOutputStream3.write(ID3.utf16WithBOM(decodeText3));
                                                byteArrayOutputStream3.write(0);
                                                byteArrayOutputStream3.write(0);
                                                byteArrayOutputStream3.write(frameBody, min2, frameBody.length - min2);
                                                byte[] byteArray3 = byteArrayOutputStream3.toByteArray();
                                                Intrinsics.checkNotNullExpressionValue(byteArray3, "toByteArray(...)");
                                                iD3TagWriter$Frame4 = new ID3TagWriter$Frame(str, byteArray3, 0, 0);
                                            } else {
                                                iD3TagWriter$Frame2 = null;
                                                iD3TagWriter$Frame3 = iD3TagWriter$Frame2;
                                                iD3TagWriter$Frame = iD3TagWriter$Frame3;
                                                if (iD3TagWriter$Frame != null) {
                                                }
                                            }
                                            iD3TagWriter$Frame2 = iD3TagWriter$Frame4;
                                            iD3TagWriter$Frame3 = iD3TagWriter$Frame2;
                                            iD3TagWriter$Frame = iD3TagWriter$Frame3;
                                            if (iD3TagWriter$Frame != null) {
                                            }
                                        } else if (frameBody.length >= 4) {
                                            int terminator5 = ID3.terminator(frameBody, 4, u85);
                                            String decodeText4 = ID3.decodeText(u85, 4, terminator5, frameBody);
                                            String decodeText5 = ID3.decodeText(u85, Math.min(frameBody.length, terminator5 + i21), frameBody.length, frameBody);
                                            ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                                            byteArrayOutputStream4.write(1);
                                            byteArrayOutputStream4.write(frameBody, 1, 3);
                                            List list8 = ID3.genres;
                                            byteArrayOutputStream4.write(ID3.utf16WithBOM(decodeText4));
                                            byteArrayOutputStream4.write(0);
                                            byteArrayOutputStream4.write(0);
                                            byteArrayOutputStream4.write(ID3.utf16WithBOM(decodeText5));
                                            byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                                            Intrinsics.checkNotNullExpressionValue(byteArray4, "toByteArray(...)");
                                            iD3TagWriter$Frame2 = new ID3TagWriter$Frame(str, byteArray4, 0, 0);
                                            iD3TagWriter$Frame3 = iD3TagWriter$Frame2;
                                            iD3TagWriter$Frame = iD3TagWriter$Frame3;
                                            if (iD3TagWriter$Frame != null) {
                                            }
                                        }
                                        iD3TagWriter$Frame3 = null;
                                        iD3TagWriter$Frame = iD3TagWriter$Frame3;
                                        if (iD3TagWriter$Frame != null) {
                                        }
                                    }
                                } else {
                                    String joinToString$default2 = CollectionsKt.joinToString$default(ID3.textValues$default(frameBody, u85, 1), "/", null, null, null, 62);
                                    if (joinToString$default2.length() == 0) {
                                        i10 = i20;
                                        iD3TagWriter$Frame2 = null;
                                    } else {
                                        iD3TagWriter$Frame2 = textFrame(str, joinToString$default2);
                                        i10 = i20;
                                    }
                                }
                                iD3TagWriter$Frame3 = iD3TagWriter$Frame2;
                                iD3TagWriter$Frame = iD3TagWriter$Frame3;
                                if (iD3TagWriter$Frame != null) {
                                }
                            }
                            if (iD3TagWriter$Frame != null) {
                            }
                        }
                        i16 = i7;
                        u8 = i8;
                        i14 = i19;
                        bArr3 = bArr2;
                        i = i10;
                        i17 = i9;
                        i12 = 4;
                        i13 = 0;
                    }
                    bArr2 = bArr3;
                    i9 = i17;
                    i10 = i20;
                    i16 = i7;
                    u8 = i8;
                    i14 = i19;
                    bArr3 = bArr2;
                    i = i10;
                    i17 = i9;
                    i12 = 4;
                    i13 = 0;
                } else {
                    int i22 = i + 4;
                    i7 = i16;
                    long u32be2 = u32be(i22, bArr3);
                    List list9 = ID3.genres;
                    Integer decodeSyncsafe3 = ID3.decodeSyncsafe(i22, bArr3);
                    if (decodeSyncsafe3 != null) {
                        i6 = u8;
                        long intValue3 = decodeSyncsafe3.intValue();
                        if (intValue3 != u32be2 && (frameSizeV24$lands(intValue3, bArr3, i, i14) || !frameSizeV24$lands(u32be2, bArr3, i, i14))) {
                            u32be2 = intValue3;
                        }
                    } else {
                        i6 = u8;
                    }
                    u24be = u32be2;
                }
                i8 = i6;
                if (i8 != 2) {
                }
                if (i8 != 2) {
                }
                int i192 = i14;
                if (u24be <= i14 - i18) {
                }
            }
        }
        if (i3 == i4) {
            Iterator it2 = arrayList.iterator();
            int i23 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i23 = -1;
                } else if (!((ID3TagWriter$Frame) it2.next()).id.equals("TDRC")) {
                    i23++;
                }
            }
            if (i23 >= 0) {
                if (!arrayList.isEmpty()) {
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        if (((ID3TagWriter$Frame) it3.next()).id.equals("TYER")) {
                            z = true;
                            textValue = textValue("TDRC", arrayList);
                            if (textValue == null) {
                                textValue = "";
                            }
                            take = StringsKt.take(textValue, 4);
                            arrayList.remove(i23);
                            if (!z && take.length() == 4) {
                                while (true) {
                                    if (i5 >= take.length()) {
                                        char charAt = take.charAt(i5);
                                        i5 = ('0' <= charAt && charAt < ':') ? i5 + 1 : 0;
                                    } else {
                                        arrayList.add(textFrame("TYER", take));
                                    }
                                }
                            }
                        }
                    }
                }
                z = false;
                textValue = textValue("TDRC", arrayList);
                if (textValue == null) {
                }
                take = StringsKt.take(textValue, 4);
                arrayList.remove(i23);
                if (!z) {
                    while (true) {
                        if (i5 >= take.length()) {
                        }
                    }
                }
            }
        }
        return new MP4TagWriter$Children(i15, arrayList);
    }

    public static final byte[] parseVorbisComment$readBytes(byte[] bArr, Ref$IntRef ref$IntRef, long j) {
        int length = bArr.length;
        int i = ref$IntRef.element;
        if (j > length - i) {
            throw new TagWriteError$Malformed("Vorbis comment entry overruns its block", 0);
        }
        int i2 = (int) j;
        byte[] copyOfRange = ArraysKt.copyOfRange(bArr, i, i + i2);
        ref$IntRef.element += i2;
        return copyOfRange;
    }

    public static final long parseVorbisComment$readLength(Ref$IntRef ref$IntRef, byte[] bArr) {
        int i = ref$IntRef.element;
        if (i + 4 > bArr.length) {
            throw new TagWriteError$Malformed("truncated Vorbis comment", 0);
        }
        long u32le = u32le(i, bArr);
        ref$IntRef.element += 4;
        return u32le;
    }

    public static ImageInfo png(byte[] bArr) {
        if (bArr.length < 26 || !hasAscii(12, "IHDR", bArr)) {
            return new ImageInfo("image/png", 0, 0, false);
        }
        int coerceAtMost = (int) Collections.coerceAtMost(u32be(16, bArr), 2147483647L);
        int coerceAtMost2 = (int) Collections.coerceAtMost(u32be(20, bArr), 2147483647L);
        int u8 = u8(25, bArr);
        boolean z = true;
        boolean z2 = u8 == 4 || u8 == 6;
        if (!z2) {
            int i = 8;
            while (i + 8 <= bArr.length) {
                long u32be = u32be(i, bArr);
                int i2 = i + 4;
                if (!hasAscii(i2, "tRNS", bArr)) {
                    if (!hasAscii(i2, "IDAT", bArr) && !hasAscii(i2, "IEND", bArr)) {
                        long j = i + 12 + u32be;
                        if (j > bArr.length) {
                            break;
                        }
                        i = (int) j;
                    } else {
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        z = z2;
        return new ImageInfo("image/png", coerceAtMost, coerceAtMost2, z);
    }

    public static final void putU32be(byte[] bArr, int i, long j) {
        bArr[i] = (byte) ((j >> 24) & 255);
        bArr[i + 1] = (byte) ((j >> 16) & 255);
        bArr[i + 2] = (byte) ((j >> 8) & 255);
        bArr[i + 3] = (byte) (j & 255);
    }

    public static final void putU64be(byte[] bArr, int i, long j) {
        putU32be(bArr, i, (j >>> 32) & 4294967295L);
        putU32be(bArr, i + 4, j & 4294967295L);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x02bc, code lost:
    
        if (r4.equals("USLT") == false) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0332, code lost:
    
        if (r33 > 4194304) goto L440;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0334, code lost:
    
        r11 = frameBody(r32.read((int) r33), r14, r30, r31);
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0351, code lost:
    
        if (r11 == null) goto L439;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0354, code lost:
    
        if (r11.length != 0) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0356, code lost:
    
        r13 = r45;
        r12 = r46;
        r31 = r14;
        r33 = r31;
        r10 = r22;
        r9 = r25;
        r7 = r28;
        r2 = r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0368, code lost:
    
        r31 = r14;
        r3 = u8(0, r11);
        r12 = r4.hashCode();
        r33 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x037b, code lost:
    
        if (r12 == 2074380) goto L300;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0380, code lost:
    
        if (r12 == 2589828) goto L226;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0385, code lost:
    
        if (r12 == 2614438) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0387, code lost:
    
        r12 = r46;
        r14 = "";
        r15 = "TPE1";
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x04ef, code lost:
    
        r2 = kotlin.collections.CollectionsKt.joinToString$default(com.sonora.player.tags.ID3.textValues$default(r11, r3, 1), "/", null, null, null, 62);
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0505, code lost:
    
        if (r2.length() != 0) goto L306;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0507, code lost:
    
        r13 = r45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x03e0, code lost:
    
        r9 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x03e2, code lost:
    
        r7 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x03e4, code lost:
    
        r0 = 4;
        r14 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0758, code lost:
    
        r10 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x075a, code lost:
    
        r2 = r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x050f, code lost:
    
        switch(r4.hashCode()) {
            case 2567331: goto L410;
            case 2569357: goto L406;
            case 2569358: goto L344;
            case 2570401: goto L340;
            case 2575251: goto L336;
            case 2581512: goto L332;
            case 2581513: goto L328;
            case 2581856: goto L316;
            case 2583398: goto L312;
            case 2590194: goto L309;
            default: goto L305;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0517, code lost:
    
        if (r4.equals("TYER") != false) goto L343;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x057c, code lost:
    
        r12.takeYear(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x051e, code lost:
    
        if (r4.equals("TRCK") != false) goto L315;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0521, code lost:
    
        r12.takeTrack(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0529, code lost:
    
        if (r4.equals("TPOS") != false) goto L319;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x052e, code lost:
    
        if (r12.discNumber != null) goto L305;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0530, code lost:
    
        r0 = (java.lang.Integer) com.sonora.player.tags.TagParsing.parsePair(r2).first;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0538, code lost:
    
        if (r0 == null) goto L326;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x053e, code lost:
    
        if (r0.intValue() <= 0) goto L326;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0542, code lost:
    
        r12.discNumber = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0541, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0549, code lost:
    
        if (r4.equals("TPE2") != false) goto L331;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x054c, code lost:
    
        r12.albumArtist = com.sonora.player.tags.TagFields.text(r12.albumArtist, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0559, code lost:
    
        if (r4.equals(r15) != false) goto L335;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x055c, code lost:
    
        r12.artist = com.sonora.player.tags.TagFields.text(r12.artist, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0569, code lost:
    
        if (r4.equals("TIT2") != false) goto L339;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x056c, code lost:
    
        r12.title = com.sonora.player.tags.TagFields.text(r12.title, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0579, code lost:
    
        if (r4.equals("TDRC") != false) goto L343;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0584, code lost:
    
        if (r4.equals("TCON") != false) goto L347;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0587, code lost:
    
        r0 = r12.genre;
        r2 = com.sonora.player.tags.ID3.textValues$default(r11, r3, 1);
        r1 = new java.util.ArrayList(kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r2, 10));
        r2 = r2.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x05a1, code lost:
    
        if (r2.hasNext() == false) goto L470;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x05a3, code lost:
    
        r3 = (java.lang.String) r2.next();
        r4 = com.sonora.player.tags.ID3.genres;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, "text");
        r3 = kotlin.text.StringsKt.trim(r3).toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x05bc, code lost:
    
        if (r3.length() != 0) goto L354;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x05be, code lost:
    
        r3 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x067e, code lost:
    
        r1.add(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x05c2, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x05c3, code lost:
    
        r6 = r3.length();
        r7 = com.sonora.player.tags.ID3.genres;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x05c9, code lost:
    
        if (r4 >= r6) goto L481;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x05cb, code lost:
    
        r6 = r3.charAt(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x05d3, code lost:
    
        if ('0' > r6) goto L479;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x05d5, code lost:
    
        if (r6 >= ':') goto L480;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x05d7, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x05e4, code lost:
    
        if (kotlin.text.StringsKt__StringsJVMKt.startsWith(r3, "((", false) == false) goto L364;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x05e6, code lost:
    
        r3 = r3.substring(1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, "substring(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x05f4, code lost:
    
        if (kotlin.text.StringsKt__StringsJVMKt.startsWith(r3, "(", false) == false) goto L353;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x05f6, code lost:
    
        r13 = kotlin.text.StringsKt.indexOf$default((java.lang.CharSequence) r3, ')', 0, false, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x05fd, code lost:
    
        if (r13 <= 1) goto L473;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x05ff, code lost:
    
        r10 = r3.substring(1, r13);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, "substring(...)");
        r6 = r3.substring(r13 + 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, "substring(...)");
        r6 = kotlin.text.StringsKt.trim(r6).toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x061c, code lost:
    
        if (r10.equals("RX") == false) goto L371;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x061e, code lost:
    
        r7 = "Remix";
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x0650, code lost:
    
        if (r7 == null) goto L474;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x0656, code lost:
    
        if (r6.length() <= 0) goto L391;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x065d, code lost:
    
        if (kotlin.text.StringsKt__StringsJVMKt.startsWith(r6, "(", false) != false) goto L391;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x065f, code lost:
    
        r3 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0661, code lost:
    
        r3 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x0627, code lost:
    
        if (r10.equals("CR") == false) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x0629, code lost:
    
        r7 = "Cover";
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x062c, code lost:
    
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x0631, code lost:
    
        if (r11 >= r10.length()) goto L482;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x0633, code lost:
    
        r13 = r10.charAt(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x0637, code lost:
    
        if ('0' > r13) goto L483;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x0639, code lost:
    
        if (r13 >= ':') goto L484;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x063b, code lost:
    
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x063e, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x0640, code lost:
    
        r8 = kotlin.text.StringsKt__StringsJVMKt.toIntOrNull(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0644, code lost:
    
        if (r8 == null) goto L381;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x0646, code lost:
    
        r7 = (java.lang.String) kotlin.collections.CollectionsKt.getOrNull(r8.intValue(), r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x0663, code lost:
    
        r4 = kotlin.text.StringsKt__StringsJVMKt.toIntOrNull(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x0668, code lost:
    
        if (r4 == null) goto L477;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x0672, code lost:
    
        if (r4.intValue() >= r7.size()) goto L478;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x0674, code lost:
    
        r3 = (java.lang.String) r7.get(r4.intValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x0683, code lost:
    
        r6 = new java.util.ArrayList();
        r1 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x0691, code lost:
    
        if (r1.hasNext() == false) goto L485;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x0693, code lost:
    
        r2 = r1.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x069e, code lost:
    
        if (((java.lang.String) r2).length() <= 0) goto L488;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x06a0, code lost:
    
        r6.add(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x06a4, code lost:
    
        r12.genre = com.sonora.player.tags.TagFields.text(r0, kotlin.collections.CollectionsKt.joinToString$default(r6, "/", null, null, null, 62));
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x06b5, code lost:
    
        r13 = r45;
        r9 = r25;
        r7 = r28;
        r0 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x06f1, code lost:
    
        r14 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x06c7, code lost:
    
        if (r4.equals("TCOM") != false) goto L409;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x06ca, code lost:
    
        r12.composer = com.sonora.player.tags.TagFields.text(r12.composer, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x06da, code lost:
    
        if (r4.equals("TALB") != false) goto L413;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x06dd, code lost:
    
        r12.album = com.sonora.player.tags.TagFields.text(r12.album, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x0394, code lost:
    
        if (r4.equals("USLT") != false) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x0397, code lost:
    
        r12 = r46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x06e8, code lost:
    
        if (r11.length >= 5) goto L418;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x06ea, code lost:
    
        r13 = r45;
        r9 = r25;
        r7 = r28;
        r0 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x06f5, code lost:
    
        r0 = com.sonora.player.tags.ID3.genres;
        r0 = 4;
        r2 = com.sonora.player.tags.ID3.terminator(r11, 4, r3);
        r6 = kotlin.text.StringsKt.trim(com.sonora.player.tags.ID3.decodeText(r3, 4, r2, r11), 65279);
        r8 = r11.length;
        r14 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x070c, code lost:
    
        if (r3 == 1) goto L422;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x070e, code lost:
    
        if (r3 == 2) goto L422;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x0710, code lost:
    
        r7 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x0713, code lost:
    
        r2 = kotlin.text.StringsKt.trim(com.sonora.player.tags.ID3.decodeText(r3, java.lang.Math.min(r8, r7 + r2), r11.length, r11), 65279);
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x072b, code lost:
    
        if (r4.equals("USLT") == false) goto L428;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x072d, code lost:
    
        r12.takeLyrics(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x0730, code lost:
    
        r13 = r45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x0732, code lost:
    
        r9 = r25;
        r7 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x073b, code lost:
    
        if (r2.length() <= 0) goto L426;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x0743, code lost:
    
        if (kotlin.text.StringsKt__StringsJVMKt.startsWith(r6, "iTun", false) != false) goto L426;
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x0749, code lost:
    
        if (r6.length() != 0) goto L435;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x074b, code lost:
    
        r12.comment = com.sonora.player.tags.TagFields.text(r12.comment, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x0754, code lost:
    
        if (r45 != null) goto L426;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x0756, code lost:
    
        r13 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x0712, code lost:
    
        r7 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x03a2, code lost:
    
        if (r4.equals("TXXX") != false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x03a5, code lost:
    
        r0 = com.sonora.player.tags.ID3.genres;
        r1 = com.sonora.player.tags.ID3.terminator(r11, 1, r3);
        r2 = kotlin.text.StringsKt.trim(com.sonora.player.tags.ID3.decodeText(r3, 1, r1, r11), 65279);
        r4 = r11.length;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x03ba, code lost:
    
        if (r3 == 1) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x03bd, code lost:
    
        if (r3 == 2) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x03bf, code lost:
    
        r0 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x03c2, code lost:
    
        r0 = kotlin.collections.CollectionsKt.joinToString$default(com.sonora.player.tags.ID3.textValues$default(r11, r3, java.lang.Math.min(r4, r0 + r1)), "/", null, null, null, 62);
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x03da, code lost:
    
        if (r0.length() != 0) goto L241;
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x03dc, code lost:
    
        r13 = r45;
        r12 = r46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x03ee, code lost:
    
        r1 = r2.toUpperCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "toUpperCase(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x03ff, code lost:
    
        switch(r1.hashCode()) {
            case -2034443276: goto L295;
            case -1935137620: goto L289;
            case -1396715976: goto L282;
            case -1131813369: goto L279;
            case -859839128: goto L273;
            case 2614438: goto L270;
            case 1146280972: goto L264;
            case 1146552684: goto L260;
            case 1664281817: goto L256;
            case 1668381247: goto L249;
            case 1746739798: goto L245;
            default: goto L243;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:0x0402, code lost:
    
        r12 = r46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x0404, code lost:
    
        r9 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x04cd, code lost:
    
        r13 = r45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x040e, code lost:
    
        if (r1.equals("ALBUMARTIST") != false) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x0411, code lost:
    
        r12 = r46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x04b3, code lost:
    
        if (r26 != null) goto L287;
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x04b5, code lost:
    
        r8 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x04b9, code lost:
    
        r13 = r45;
        r26 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x04b7, code lost:
    
        r8 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x041b, code lost:
    
        if (r1.equals("COMMENT") != false) goto L252;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x041e, code lost:
    
        if (r28 != null) goto L254;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x0420, code lost:
    
        r7 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x0424, code lost:
    
        r13 = r45;
        r12 = r46;
        r9 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:331:0x0422, code lost:
    
        r7 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x0431, code lost:
    
        if (r1.equals("TRACKTOTAL") != false) goto L259;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x0434, code lost:
    
        r12 = r46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x04ca, code lost:
    
        if (r25 != null) goto L244;
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x04cc, code lost:
    
        r9 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x043e, code lost:
    
        if (r1.equals("REPLAYGAIN_TRACK_PEAK") != false) goto L263;
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x0441, code lost:
    
        r12 = r46;
        r12.takePeakTrack(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x0448, code lost:
    
        r12 = r46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x0450, code lost:
    
        if (r1.equals("REPLAYGAIN_TRACK_GAIN") != false) goto L267;
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x0456, code lost:
    
        if (r12.replayGainTrack != null) goto L305;
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x0458, code lost:
    
        r1 = com.sonora.player.tags.TagParsing.plainNumber;
        r12.replayGainTrack = com.sonora.player.tags.TagParsing.number(com.sonora.player.tags.TagParsingKt.trimSpaces(kotlin.text.StringsKt__StringsJVMKt.replace(r0, "dB", "", true)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x046d, code lost:
    
        r12 = r46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x0473, code lost:
    
        if (r1.equals("USLT") != false) goto L298;
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x04dc, code lost:
    
        if (r24 != null) goto L305;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x04de, code lost:
    
        r24 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x0477, code lost:
    
        r12 = r46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x0481, code lost:
    
        if (r1.equals("REPLAYGAIN_ALBUM_GAIN") != false) goto L276;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x0487, code lost:
    
        if (r12.replayGainAlbum != null) goto L305;
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x0489, code lost:
    
        r1 = com.sonora.player.tags.TagParsing.plainNumber;
        r12.replayGainAlbum = com.sonora.player.tags.TagParsing.number(com.sonora.player.tags.TagParsingKt.trimSpaces(kotlin.text.StringsKt__StringsJVMKt.replace(r0, "dB", "", true)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x049c, code lost:
    
        r12 = r46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x04a4, code lost:
    
        if (r1.equals("UNSYNCEDLYRICS") != false) goto L298;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x04a8, code lost:
    
        r12 = r46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x04b0, code lost:
    
        if (r1.equals("ALBUM ARTIST") != false) goto L285;
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x04bf, code lost:
    
        r12 = r46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x04c7, code lost:
    
        if (r1.equals("TOTALTRACKS") != false) goto L292;
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x04d1, code lost:
    
        r12 = r46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x04d9, code lost:
    
        if (r1.equals("LYRICS") != false) goto L298;
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x03c1, code lost:
    
        r0 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x04e1, code lost:
    
        r12 = r46;
        r14 = "";
        r15 = "TPE1";
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x04eb, code lost:
    
        if (r4.equals("COMM") != false) goto L225;
     */
    /* JADX WARN: Code restructure failed: missing block: B:365:0x075d, code lost:
    
        r12 = r46;
        r31 = r14;
        r33 = r31;
        r0 = 4;
        r14 = 2;
        r13 = r45;
        r10 = r22;
        r9 = r25;
        r7 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:366:0x0774, code lost:
    
        r12 = r46;
        r33 = r31;
        r0 = 4;
        r14 = 2;
        r31 = r14;
        r13 = r45;
        r10 = r22;
        r9 = r25;
        r7 = r28;
        r2 = r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x02c3, code lost:
    
        if (r4.equals("TYER") != false) goto L206;
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x02cb, code lost:
    
        if (r4.equals("TXXX") == false) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x02d2, code lost:
    
        if (r4.equals("TRCK") == false) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x02d9, code lost:
    
        if (r4.equals("TPOS") == false) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x02e0, code lost:
    
        if (r4.equals("TPE2") == false) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x02e7, code lost:
    
        if (r4.equals("TPE1") == false) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x02ee, code lost:
    
        if (r4.equals("TIT2") == false) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x02f5, code lost:
    
        if (r4.equals("TDRC") == false) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x02fc, code lost:
    
        if (r4.equals("TCON") == false) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:386:0x0303, code lost:
    
        if (r4.equals("TCOM") == false) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:0x030a, code lost:
    
        if (r4.equals("TALB") == false) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:390:0x0311, code lost:
    
        if (r4.equals("COMM") == false) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x012b, code lost:
    
        r43 = r1;
        r28 = r7;
        r26 = r8;
        r25 = r9;
        r24 = r12;
        r45 = r13;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:131:0x027a  */
    /* JADX WARN: Type inference failed for: r1v71, types: [java.lang.Object, java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Long read(BinFile binFile, long j, long j2, TagFields tagFields) {
        ByteSrc slice;
        long j3;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i;
        long u24be;
        int i2;
        long j4;
        boolean z;
        String str6;
        String str7;
        TagFields tagFields2;
        long j5;
        boolean z2;
        ByteSrc byteSrc;
        char c;
        char c2;
        int i3;
        ID3.Picture picture;
        int intValue;
        TagFields tagFields3 = tagFields;
        if (j2 - j < 10) {
            return null;
        }
        binFile.seek(j);
        byte[] read = binFile.read(10);
        if (!hasAscii(0, "ID3", read)) {
            return null;
        }
        int u8 = u8(3, read);
        int u82 = u8(5, read);
        List list = ID3.genres;
        Integer decodeSyncsafe = ID3.decodeSyncsafe(6, read);
        if (decodeSyncsafe == null) {
            throw new FileSystemException("invalid ID3 tag size");
        }
        int intValue2 = decodeSyncsafe.intValue();
        long j6 = 10;
        long j7 = j + j6;
        long j8 = intValue2;
        long j9 = j7 + j8;
        if (j9 > j2) {
            throw new FileSystemException("ID3 tag is larger than the file");
        }
        long min = (u8 != 4 || (u82 & 16) == 0) ? j9 : Math.min(j2, j6 + j9);
        if (2 > u8 || u8 >= 5) {
            return Long.valueOf(min);
        }
        if (u8 == 2 && (u82 & 64) != 0) {
            return Long.valueOf(min);
        }
        boolean z3 = (u82 & 128) != 0;
        if (!z3 || u8 >= 4) {
            slice = binFile.slice(j7, j9);
        } else {
            if (j8 > 67108864) {
                return Long.valueOf(min);
            }
            slice = new MemSrc(ID3.removeUnsynchronisation(binFile.read(intValue2)));
        }
        if (u8 >= 3 && (u82 & 64) != 0) {
            if (slice.getRemaining() >= 4) {
                if (u8 == 3) {
                    long u32be = u32be(slice);
                    if (u32be <= slice.getRemaining()) {
                        slice.skip(u32be);
                    }
                } else {
                    Integer decodeSyncsafe2 = ID3.decodeSyncsafe(0, slice.read(4));
                    if (decodeSyncsafe2 != null && (intValue = decodeSyncsafe2.intValue()) >= 6) {
                        long j10 = intValue - 4;
                        if (j10 <= slice.getRemaining()) {
                            slice.skip(j10);
                        }
                    }
                }
            }
            return Long.valueOf(min);
        }
        int i4 = u8 == 2 ? 6 : 10;
        int i5 = u8 == 2 ? 3 : 4;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        while (true) {
            int i6 = u8;
            if (slice.getRemaining() >= i4) {
                byte[] read2 = slice.read(i4);
                if (u8(0, read2) != 0) {
                    Iterable until = Collections.until(0, i5);
                    if (!(until instanceof Collection) || !((Collection) until).isEmpty()) {
                        IntProgressionIterator it = until.iterator();
                        while (it.hasNext) {
                            int nextInt = it.nextInt();
                            List list2 = ID3.genres;
                            if (!ID3.isFrameIDByte(u8(nextInt, read2))) {
                            }
                        }
                    }
                    Charset charset = Charsets.ISO_8859_1;
                    int i7 = i4;
                    String str13 = new String(read2, 0, i5, charset);
                    if (i6 == 2) {
                        j3 = min;
                        str5 = str12;
                        i = i5;
                        u24be = u24be(3, read2);
                        i2 = 0;
                    } else if (i6 != 3) {
                        j3 = min;
                        i = i5;
                        long u32be2 = u32be(4, read2);
                        List list3 = ID3.genres;
                        Integer decodeSyncsafe3 = ID3.decodeSyncsafe(4, read2);
                        if (decodeSyncsafe3 != null) {
                            str5 = str12;
                            long intValue3 = decodeSyncsafe3.intValue();
                            if (intValue3 != u32be2 && (frameSizeV24$lands(slice, intValue3) || !frameSizeV24$lands(slice, u32be2))) {
                                u32be2 = intValue3;
                            }
                        } else {
                            str5 = str12;
                        }
                        i2 = u8(9, read2);
                        u24be = u32be2;
                    } else {
                        j3 = min;
                        str5 = str12;
                        i = i5;
                        long u32be3 = u32be(4, read2);
                        i2 = u8(9, read2);
                        u24be = u32be3;
                    }
                    if (u24be <= slice.getRemaining()) {
                        if (u24be != 0) {
                            long position = slice.getPosition() + u24be;
                            int i8 = i;
                            if (i6 == 2 && str13.equals("PIC")) {
                                j4 = position;
                                z = true;
                            } else {
                                j4 = position;
                                z = false;
                            }
                            if (i6 == 2) {
                                String str14 = (String) ID3.v22to23.get(str13);
                                str13 = str14 == null ? "" : str14;
                            }
                            if (str13.equals("APIC")) {
                                str6 = str11;
                                if (!tagFields3.wantArtwork) {
                                    if (u24be > 16) {
                                        tagFields3.hasArtwork = true;
                                    }
                                    str12 = str5;
                                    tagFields2 = tagFields3;
                                    byteSrc = slice;
                                    i3 = i6;
                                    str7 = str9;
                                    z2 = z3;
                                    j5 = j4;
                                    c = 4;
                                    c2 = 2;
                                    byteSrc.seek(j5);
                                    slice = byteSrc;
                                    tagFields3 = tagFields2;
                                    i4 = i7;
                                    str11 = str6;
                                    str9 = str7;
                                    u8 = i3;
                                    z3 = z2;
                                    i5 = i8;
                                }
                            } else {
                                str6 = str11;
                            }
                            if (str13.equals("APIC")) {
                                if (u24be <= 67108864) {
                                    byte[] frameBody = frameBody(slice.read((int) u24be), i6, i2, z3);
                                    if (frameBody != null && z) {
                                        List list4 = ID3.genres;
                                        frameBody = ID3.pictureFromV22(frameBody);
                                    }
                                    if (frameBody != null) {
                                        List list5 = ID3.genres;
                                        if (frameBody.length >= 4) {
                                            int u83 = u8(0, frameBody);
                                            int terminator = ID3.terminator(frameBody, 1, 0);
                                            if (terminator < frameBody.length) {
                                                String str15 = new String(frameBody, 1, terminator - 1, charset);
                                                int i9 = terminator + 1;
                                                if (i9 < frameBody.length) {
                                                    int u84 = u8(i9, frameBody);
                                                    int terminator2 = ((u83 == 1 || u83 == 2) ? 2 : 1) + ID3.terminator(frameBody, terminator + 2, u83);
                                                    if (terminator2 < frameBody.length && !str15.equals("-->")) {
                                                        picture = new ID3.Picture(u84, str15, ArraysKt.copyOfRange(frameBody, terminator2, frameBody.length));
                                                        if (picture != null) {
                                                            tagFields3.offerArtwork(picture.type, picture.data);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    picture = null;
                                    if (picture != null) {
                                    }
                                }
                                str12 = str5;
                                tagFields2 = tagFields3;
                                byteSrc = slice;
                                i3 = i6;
                                str7 = str9;
                                z2 = z3;
                                j5 = j4;
                                c = 4;
                                c2 = 2;
                                byteSrc.seek(j5);
                                slice = byteSrc;
                                tagFields3 = tagFields2;
                                i4 = i7;
                                str11 = str6;
                                str9 = str7;
                                u8 = i3;
                                z3 = z2;
                                i5 = i8;
                            } else {
                                String str16 = str10;
                                str7 = str9;
                                String str17 = str8;
                                int i10 = i2;
                                boolean z4 = z3;
                                ByteSrc byteSrc2 = slice;
                                long j11 = u24be;
                                switch (str13.hashCode()) {
                                    case 2074380:
                                        break;
                                    case 2567331:
                                        break;
                                    case 2569357:
                                        break;
                                    case 2569358:
                                        break;
                                    case 2570401:
                                        break;
                                    case 2575251:
                                        break;
                                    case 2581512:
                                        break;
                                    case 2581513:
                                        break;
                                    case 2581856:
                                        break;
                                    case 2583398:
                                        break;
                                    case 2589828:
                                        break;
                                    case 2590194:
                                        break;
                                    case 2614438:
                                        break;
                                    default:
                                        str12 = str5;
                                        tagFields2 = tagFields;
                                        j5 = j4;
                                        str10 = str16;
                                        str8 = str17;
                                        z2 = z4;
                                        byteSrc = byteSrc2;
                                        c = 4;
                                        c2 = 2;
                                        i3 = i6;
                                        break;
                                }
                                byteSrc.seek(j5);
                                slice = byteSrc;
                                tagFields3 = tagFields2;
                                i4 = i7;
                                str11 = str6;
                                str9 = str7;
                                u8 = i3;
                                z3 = z2;
                                i5 = i8;
                            }
                        } else {
                            i5 = i;
                            str12 = str5;
                            u8 = i6;
                            i4 = i7;
                            str11 = str11;
                        }
                        min = j3;
                    } else {
                        str = str8;
                        str2 = str9;
                        str3 = str10;
                        str4 = str11;
                    }
                }
            }
        }
        TagFields tagFields4 = tagFields3;
        String text = TagFields.text(tagFields4.comment, str5);
        tagFields4.comment = text;
        tagFields4.comment = TagFields.text(text, str);
        tagFields4.takeLyrics(str4);
        tagFields4.albumArtist = TagFields.text(tagFields4.albumArtist, str2);
        if (tagFields4.trackTotal == null && str3 != null) {
            Integer swiftInt = TagParsingKt.toSwiftInt(TagParsingKt.trimSpaces(str3));
            tagFields4.trackTotal = (swiftInt == null || swiftInt.intValue() <= 0) ? null : swiftInt;
        }
        return Long.valueOf(j3);
    }

    public static MP4TagWriter$Layout readLayout(BinFile binFile, String str) {
        boolean hasAscii;
        boolean z = false;
        long j = binFile.length;
        if (j < 8) {
            hasAscii = false;
        } else {
            binFile.seek(0L);
            hasAscii = hasAscii(4, "ftyp", binFile.read(8));
        }
        if (!hasAscii) {
            throw new TagWriteError$Malformed(str, 2);
        }
        ArrayList arrayList = new ArrayList();
        Set set = Atoms.metaChildTypes;
        long j2 = 0;
        while (j2 < j) {
            binFile.seek(j2);
            Atom next = Atoms.next(binFile, j, true);
            if (next == null) {
                break;
            }
            arrayList.add(next);
            j2 = next.getEnd();
        }
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (((Atom) it.next()).type.equals("moov")) {
                break;
            }
            i++;
        }
        if (i < 0) {
            throw new TagWriteError$Malformed("no moov atom (the file is cut short or not finished)", 0);
        }
        Atom atom = (Atom) arrayList.get(i);
        if (atom.size > 536870912) {
            throw new TagWriteError$Malformed("Couldn't save the file: ".concat("the file's index is too large to edit on this phone"));
        }
        binFile.seek(atom.start);
        byte[] read = binFile.read((int) atom.size);
        ArrayList arrayList2 = children(read, atom.headerSize, read.length).list;
        if (!arrayList2.isEmpty()) {
            Iterator it2 = arrayList2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (((MP4TagWriter$Child) it2.next()).type.equals("cmov")) {
                    z = true;
                    break;
                }
            }
        }
        if (z) {
            throw new TagWriteError$Malformed(str, 2);
        }
        long j3 = 0;
        for (Atom atom2 : CollectionsKt.drop(i + 1, arrayList)) {
            if (!atom2.type.equals("free") && !atom2.type.equals("skip")) {
                break;
            }
            j3 += atom2.size;
        }
        return new MP4TagWriter$Layout(binFile.length, atom, read, j3, arrayList);
    }

    public static byte[] readTagArea(RandomAccessFile randomAccessFile, long j) {
        int min = (int) Math.min(12L, j);
        byte[] bArr = new byte[min];
        randomAccessFile.seek(0L);
        randomAccessFile.readFully(bArr);
        if (min < 10 || !hasAscii(0, "ID3", bArr)) {
            if (hasAscii(0, "fLaC", bArr) || hasAscii(0, "OggS", bArr) || hasAscii(0, "RIFF", bArr) || hasAscii(0, "FORM", bArr) || hasAscii(4, "ftyp", bArr)) {
                throw new TagWriteError$Malformed("this is not an MP3 file", 0);
            }
            return bArr;
        }
        List list = ID3.genres;
        if (ID3.decodeSyncsafe(6, bArr) == null) {
            throw new TagWriteError$Malformed("invalid syncsafe size", 0);
        }
        long intValue = r0.intValue() + 10;
        if (u8(3, bArr) == 4 && (u8(5, bArr) & 16) != 0) {
            intValue += 10;
        }
        if (intValue > j) {
            throw new TagWriteError$Malformed("ID3 tag is larger than the file", 0);
        }
        byte[] bArr2 = new byte[(int) intValue];
        randomAccessFile.seek(0L);
        randomAccessFile.readFully(bArr2);
        return bArr2;
    }

    public static void replace(ArrayList arrayList, ID3TagWriter$Frame iD3TagWriter$Frame, Function1 function1) {
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (((Boolean) function1.invoke(it.next())).booleanValue()) {
                break;
            } else {
                i++;
            }
        }
        CollectionsKt__MutableCollectionsKt.removeAll(arrayList, function1);
        if (iD3TagWriter$Frame == null) {
            return;
        }
        if (i >= 0) {
            arrayList.add(i, iD3TagWriter$Frame);
        } else {
            arrayList.add(iD3TagWriter$Frame);
        }
    }

    public static void replaceFile(File file, Function1 function1) {
        Intrinsics.checkNotNullParameter(file, "file");
        File absoluteFile = file.getAbsoluteFile();
        File parentFile = absoluteFile.getParentFile();
        if (parentFile == null) {
            throw new TagWriteError$Malformed("Couldn't save the file: ".concat("the file has no folder"));
        }
        File file2 = new File(parentFile, ".sonora-tagtmp-" + UUID.randomUUID() + "." + FilesKt.getExtension(file));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream, 262144);
                function1.invoke(bufferedOutputStream);
                bufferedOutputStream.flush();
                fileOutputStream.getFD().sync();
                CloseableKt.closeFinally(fileOutputStream, null);
                try {
                    Files.move(file2.toPath(), absoluteFile.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                } catch (AtomicMoveNotSupportedException unused) {
                    Files.move(file2.toPath(), absoluteFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (TagWriteError$Malformed e) {
            file2.delete();
            throw e;
        } catch (Exception e2) {
            file2.delete();
            String message = e2.getMessage();
            if (message == null) {
                message = e2.getClass().getSimpleName();
            }
            throw new TagWriteError$Malformed("Couldn't save the file: ".concat(message));
        } catch (OutOfMemoryError unused2) {
            file2.delete();
            throw new TagWriteError$Malformed("Couldn't save the file: ".concat("not enough memory"));
        }
    }

    public static void setText(String str, String str2, ArrayList arrayList) {
        if (str2 == null) {
            return;
        }
        replace(arrayList, str2.length() > 0 ? textFrame(str, str2) : null, new ID3TagWriter$$ExternalSyntheticLambda8(str, 0));
    }

    public static Pair splitNumberPair(String str) {
        String trimSpaces;
        if (str == null) {
            return new Pair(null, null);
        }
        List split$default = StringsKt.split$default(str, new String[]{"/"});
        String str2 = (String) CollectionsKt.firstOrNull(split$default);
        return new Pair((str2 == null || (trimSpaces = TagParsingKt.trimSpaces(str2)) == null) ? null : TagParsingKt.toSwiftInt(trimSpaces), split$default.size() > 1 ? TagParsingKt.toSwiftInt(TagParsingKt.trimSpaces((String) split$default.get(1))) : null);
    }

    public static ID3TagWriter$Frame textFrame(String str, String str2) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(1);
        List list = ID3.genres;
        byteArrayOutputStream.write(ID3.utf16WithBOM(str2));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return new ID3TagWriter$Frame(str, byteArray, 0, 0);
    }

    public static String textValue(String str, ArrayList arrayList) {
        Object obj;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((ID3TagWriter$Frame) obj).id.equals(str)) {
                break;
            }
        }
        ID3TagWriter$Frame iD3TagWriter$Frame = (ID3TagWriter$Frame) obj;
        if (iD3TagWriter$Frame == null) {
            return null;
        }
        byte[] bArr = iD3TagWriter$Frame.body;
        if (bArr.length == 0 || iD3TagWriter$Frame.flag2 != 0) {
            return null;
        }
        List list = ID3.genres;
        return (String) CollectionsKt.firstOrNull(ID3.textValues$default(bArr, u8(0, bArr), 1));
    }

    public static final int tiffOrientation$u16(int i, boolean z, byte[] bArr) {
        if (!z) {
            return u16be(i, bArr);
        }
        return (u8(i + 1, bArr) << 8) | u8(i, bArr);
    }

    public static final int u16be(int i, byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return u8(i + 1, bArr) | (u8(i, bArr) << 8);
    }

    public static final int u24be(int i, byte[] bArr) {
        return u8(i + 2, bArr) | (u8(i, bArr) << 16) | (u8(i + 1, bArr) << 8);
    }

    public static final long u32be(ByteSrc byteSrc) {
        return u32be(0, byteSrc.read(4));
    }

    public static final long u32le(int i, byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return (u8(i + 3, bArr) << 24) | u8(i, bArr) | (u8(i + 1, bArr) << 8) | (u8(i + 2, bArr) << 16);
    }

    public static final long u64be(int i, byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return u32be(i + 4, bArr) | (u32be(i, bArr) << 32);
    }

    public static final int u8(int i, byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return bArr[i] & 255;
    }

    public static ImageInfo webp(byte[] bArr) {
        if (bArr.length < 30) {
            return null;
        }
        if (hasAscii(12, "VP8X", bArr)) {
            return new ImageInfo("image/webp", (u8(24, bArr) | (u8(25, bArr) << 8) | (u8(26, bArr) << 16)) + 1, ((u8(29, bArr) << 16) | u8(27, bArr) | (u8(28, bArr) << 8)) + 1, (u8(20, bArr) & 16) != 0);
        }
        if (hasAscii(12, "VP8L", bArr)) {
            long u32le = u32le(21, bArr);
            return new ImageInfo("image/webp", ((int) (u32le & 16383)) + 1, ((int) (16383 & (u32le >> 14))) + 1, ((u32le >> 28) & 1) == 1);
        }
        if (hasAscii(12, "VP8 ", bArr)) {
            return new ImageInfo("image/webp", (u8(26, bArr) | (u8(27, bArr) << 8)) & 16383, ((u8(29, bArr) << 8) | u8(28, bArr)) & 16383, false);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0244  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void write(TagSet tags, ArtworkChange artwork, File file) {
        Object obj;
        ArrayList arrayList;
        FLACTagWriter$Parsed fLACTagWriter$Parsed;
        String str;
        boolean z;
        FLACTagWriter$Block fLACTagWriter$Block;
        Object obj2;
        int indexOf;
        String str2;
        Integer swiftInt;
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(artwork, "artwork");
        Intrinsics.checkNotNullParameter(file, "file");
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            try {
                FLACTagWriter$Parsed parse = parse(randomAccessFile);
                CloseableKt.closeFinally(randomAccessFile, null);
                ArrayList arrayList2 = (ArrayList) parse.blocks;
                FLACTagWriter$Block fLACTagWriter$Block2 = (FLACTagWriter$Block) CollectionsKt.firstOrNull(arrayList2);
                if (fLACTagWriter$Block2 == null || fLACTagWriter$Block2.type != 0) {
                    throw new TagWriteError$Malformed("STREAMINFO is not the first metadata block", 0);
                }
                byte[] bytes = "Sonora".getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                ArrayList arrayList3 = new ArrayList();
                Iterator it = arrayList2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj = it.next();
                        if (((FLACTagWriter$Block) obj).type == 4) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                FLACTagWriter$Block fLACTagWriter$Block3 = (FLACTagWriter$Block) obj;
                if (fLACTagWriter$Block3 != null) {
                    Ref$IntRef ref$IntRef = new Ref$IntRef();
                    byte[] bArr = fLACTagWriter$Block3.body;
                    byte[] parseVorbisComment$readBytes = parseVorbisComment$readBytes(bArr, ref$IntRef, parseVorbisComment$readLength(ref$IntRef, bArr));
                    long parseVorbisComment$readLength = parseVorbisComment$readLength(ref$IntRef, bArr);
                    if (parseVorbisComment$readLength > (bArr.length - ref$IntRef.element) / 4) {
                        throw new TagWriteError$Malformed("bad Vorbis comment count", 0);
                    }
                    int i = (int) parseVorbisComment$readLength;
                    ArrayList arrayList4 = new ArrayList(i);
                    for (int i2 = 0; i2 < i; i2++) {
                        byte[] parseVorbisComment$readBytes2 = parseVorbisComment$readBytes(bArr, ref$IntRef, parseVorbisComment$readLength(ref$IntRef, bArr));
                        if (parseVorbisComment$readBytes2.length != 0) {
                            arrayList4.add(parseVorbisComment$readBytes2);
                        }
                    }
                    arrayList3.addAll(arrayList4);
                    bytes = parseVorbisComment$readBytes;
                }
                Integer num = tags.trackNumber;
                Integer num2 = tags.trackTotal;
                if (num != null && num2 == null) {
                    List listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"TRACKTOTAL", "TOTALTRACKS"});
                    if (!arrayList3.isEmpty()) {
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            if (keyMatches((byte[]) it2.next(), listOf)) {
                            }
                        }
                    }
                    Iterator it3 = arrayList3.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        Object next = it3.next();
                        Iterator it4 = it3;
                        if (keyMatches((byte[]) next, Dimension.listOf("TRACKNUMBER"))) {
                            obj2 = next;
                            break;
                        }
                        it3 = it4;
                    }
                    byte[] bArr2 = (byte[]) obj2;
                    if (bArr2 != null && (indexOf = ArraysKt.indexOf(bArr2, (byte) 61)) >= 0) {
                        fLACTagWriter$Parsed = parse;
                        arrayList = arrayList2;
                        str2 = new String(bArr2, indexOf + 1, (bArr2.length - indexOf) - 1, Charsets.UTF_8);
                    } else {
                        arrayList = arrayList2;
                        fLACTagWriter$Parsed = parse;
                        str2 = null;
                    }
                    if (str2 != null) {
                        List split$default = StringsKt.split$default(str2, new String[]{"/"});
                        if (split$default.size() == 2 && (swiftInt = TagParsingKt.toSwiftInt(TagParsingKt.trimSpaces((String) split$default.get(1)))) != null && swiftInt.intValue() > 0) {
                            str = swiftInt.toString();
                            applyFields$setField(arrayList3, Dimension.listOf("TITLE"), tags.title);
                            applyFields$setField(arrayList3, Dimension.listOf("ARTIST"), tags.artist);
                            applyFields$setField(arrayList3, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"ALBUMARTIST", "ALBUM ARTIST", "ALBUM_ARTIST"}), tags.albumArtist);
                            applyFields$setField(arrayList3, Dimension.listOf("ALBUM"), tags.album);
                            applyFields$setField(arrayList3, Dimension.listOf("GENRE"), tags.genre);
                            applyFields$setField(arrayList3, Dimension.listOf("COMPOSER"), tags.composer);
                            applyFields$setField(arrayList3, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"DATE", "YEAR"}), applyFields$numberText(tags.year));
                            applyFields$setField(arrayList3, Dimension.listOf("TRACKNUMBER"), applyFields$numberText(num));
                            applyFields$setField(arrayList3, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"TRACKTOTAL", "TOTALTRACKS"}), applyFields$numberText(num2));
                            if (str != null) {
                                byte[] bytes2 = "TRACKTOTAL=".concat(str).getBytes(Charsets.UTF_8);
                                Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                                arrayList3.add(bytes2);
                            }
                            applyFields$setField(arrayList3, Dimension.listOf("DISCNUMBER"), applyFields$numberText(tags.discNumber));
                            applyFields$setField(arrayList3, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"COMMENT", "DESCRIPTION"}), tags.comment);
                            applyFields$setField(arrayList3, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"LYRICS", "UNSYNCEDLYRICS"}), tags.lyrics);
                            z = artwork instanceof ArtworkChange.Keep;
                            if (!z) {
                                if (!(artwork instanceof ArtworkChange.Remove) && !(artwork instanceof ArtworkChange.Replace)) {
                                    throw new HttpException();
                                }
                                CollectionsKt__MutableCollectionsKt.removeAll(arrayList3, new App$$ExternalSyntheticLambda0(26));
                            }
                            if (artwork instanceof ArtworkChange.Replace) {
                                final byte[] bArr3 = ((ArtworkChange.Replace) artwork).data;
                                final String embeddableMimeType = embeddableMimeType(bArr3);
                                if (embeddableMimeType == null) {
                                    throw new TagWriteError$Malformed("Couldn't save the file: ".concat("the artwork must be a JPEG or PNG image"));
                                }
                                if (bArr3.length > 16777183 - embeddableMimeType.length()) {
                                    throw new TagWriteError$Malformed("Couldn't save the file: ".concat("artwork too large"));
                                }
                                ImageInfo of = of(bArr3);
                                final int i3 = of != null ? of.width : 0;
                                final int i4 = of != null ? of.height : 0;
                                final int i5 = (embeddableMimeType.equals("image/png") && of != null && of.hasAlpha) ? 32 : 24;
                                fLACTagWriter$Block = new FLACTagWriter$Block(6, bytesOf(new Function1() { // from class: com.sonora.player.tags.FLACTagWriter$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj3) {
                                        ByteArrayOutputStream bytesOf = (ByteArrayOutputStream) obj3;
                                        Intrinsics.checkNotNullParameter(bytesOf, "$this$bytesOf");
                                        BytesKt.u32be(bytesOf, 3L);
                                        String str3 = embeddableMimeType;
                                        BytesKt.u32be(bytesOf, str3.length());
                                        byte[] bytes3 = str3.getBytes(Charsets.US_ASCII);
                                        Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
                                        bytesOf.write(bytes3);
                                        BytesKt.u32be(bytesOf, 0L);
                                        BytesKt.u32be(bytesOf, i3);
                                        BytesKt.u32be(bytesOf, i4);
                                        BytesKt.u32be(bytesOf, i5);
                                        BytesKt.u32be(bytesOf, 0L);
                                        byte[] bArr4 = bArr3;
                                        BytesKt.u32be(bytesOf, bArr4.length);
                                        bytesOf.write(bArr4);
                                        return Unit.INSTANCE;
                                    }
                                }));
                            } else {
                                fLACTagWriter$Block = null;
                            }
                            ArrayList<FLACTagWriter$Block> mutableListOf = CollectionsKt__CollectionsKt.mutableListOf(fLACTagWriter$Block2);
                            mutableListOf.add(new FLACTagWriter$Block(4, bytesOf(new QueueModel$$ExternalSyntheticLambda2(bytes, 2, arrayList3))));
                            if (fLACTagWriter$Block != null) {
                                mutableListOf.add(fLACTagWriter$Block);
                            }
                            int i6 = 1;
                            for (FLACTagWriter$Block fLACTagWriter$Block4 : CollectionsKt.drop(1, arrayList)) {
                                int i7 = fLACTagWriter$Block4.type;
                                if (i7 != 0 && i7 != i6) {
                                    if (i7 != 4) {
                                        if (i7 != 6) {
                                            mutableListOf.add(fLACTagWriter$Block4);
                                        } else {
                                            if (!z) {
                                                byte[] bArr4 = fLACTagWriter$Block4.body;
                                                if (bArr4.length >= 4) {
                                                    long u32be = u32be(0, bArr4);
                                                    if (u32be != 3) {
                                                        if (u32be == 0) {
                                                        }
                                                        mutableListOf.add(fLACTagWriter$Block4);
                                                    }
                                                    i6 = 1;
                                                }
                                            }
                                            mutableListOf.add(fLACTagWriter$Block4);
                                            i6 = 1;
                                        }
                                    }
                                }
                                i6 = 1;
                            }
                            mutableListOf.add(new FLACTagWriter$Block(1, new byte[1024]));
                            for (FLACTagWriter$Block fLACTagWriter$Block5 : mutableListOf) {
                                if (fLACTagWriter$Block5.body.length > 16777215) {
                                    throw new TagWriteError$Malformed("Couldn't save the file: ".concat(fLACTagWriter$Block5.type != 6 ? "tags too large" : "artwork too large"));
                                }
                            }
                            FLACTagWriter$Parsed fLACTagWriter$Parsed2 = fLACTagWriter$Parsed;
                            replaceFile(file, new ID3TagWriter$$ExternalSyntheticLambda7(1, fLACTagWriter$Parsed2.audioStart, mutableListOf, fLACTagWriter$Parsed2, file));
                        }
                    }
                    str = null;
                    applyFields$setField(arrayList3, Dimension.listOf("TITLE"), tags.title);
                    applyFields$setField(arrayList3, Dimension.listOf("ARTIST"), tags.artist);
                    applyFields$setField(arrayList3, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"ALBUMARTIST", "ALBUM ARTIST", "ALBUM_ARTIST"}), tags.albumArtist);
                    applyFields$setField(arrayList3, Dimension.listOf("ALBUM"), tags.album);
                    applyFields$setField(arrayList3, Dimension.listOf("GENRE"), tags.genre);
                    applyFields$setField(arrayList3, Dimension.listOf("COMPOSER"), tags.composer);
                    applyFields$setField(arrayList3, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"DATE", "YEAR"}), applyFields$numberText(tags.year));
                    applyFields$setField(arrayList3, Dimension.listOf("TRACKNUMBER"), applyFields$numberText(num));
                    applyFields$setField(arrayList3, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"TRACKTOTAL", "TOTALTRACKS"}), applyFields$numberText(num2));
                    if (str != null) {
                    }
                    applyFields$setField(arrayList3, Dimension.listOf("DISCNUMBER"), applyFields$numberText(tags.discNumber));
                    applyFields$setField(arrayList3, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"COMMENT", "DESCRIPTION"}), tags.comment);
                    applyFields$setField(arrayList3, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"LYRICS", "UNSYNCEDLYRICS"}), tags.lyrics);
                    z = artwork instanceof ArtworkChange.Keep;
                    if (!z) {
                    }
                    if (artwork instanceof ArtworkChange.Replace) {
                    }
                    ArrayList<FLACTagWriter$Block> mutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(fLACTagWriter$Block2);
                    mutableListOf2.add(new FLACTagWriter$Block(4, bytesOf(new QueueModel$$ExternalSyntheticLambda2(bytes, 2, arrayList3))));
                    if (fLACTagWriter$Block != null) {
                    }
                    int i62 = 1;
                    while (r2.hasNext()) {
                    }
                    mutableListOf2.add(new FLACTagWriter$Block(1, new byte[1024]));
                    while (r0.hasNext()) {
                    }
                    FLACTagWriter$Parsed fLACTagWriter$Parsed22 = fLACTagWriter$Parsed;
                    replaceFile(file, new ID3TagWriter$$ExternalSyntheticLambda7(1, fLACTagWriter$Parsed22.audioStart, mutableListOf2, fLACTagWriter$Parsed22, file));
                }
                arrayList = arrayList2;
                fLACTagWriter$Parsed = parse;
                str = null;
                applyFields$setField(arrayList3, Dimension.listOf("TITLE"), tags.title);
                applyFields$setField(arrayList3, Dimension.listOf("ARTIST"), tags.artist);
                applyFields$setField(arrayList3, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"ALBUMARTIST", "ALBUM ARTIST", "ALBUM_ARTIST"}), tags.albumArtist);
                applyFields$setField(arrayList3, Dimension.listOf("ALBUM"), tags.album);
                applyFields$setField(arrayList3, Dimension.listOf("GENRE"), tags.genre);
                applyFields$setField(arrayList3, Dimension.listOf("COMPOSER"), tags.composer);
                applyFields$setField(arrayList3, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"DATE", "YEAR"}), applyFields$numberText(tags.year));
                applyFields$setField(arrayList3, Dimension.listOf("TRACKNUMBER"), applyFields$numberText(num));
                applyFields$setField(arrayList3, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"TRACKTOTAL", "TOTALTRACKS"}), applyFields$numberText(num2));
                if (str != null) {
                }
                applyFields$setField(arrayList3, Dimension.listOf("DISCNUMBER"), applyFields$numberText(tags.discNumber));
                applyFields$setField(arrayList3, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"COMMENT", "DESCRIPTION"}), tags.comment);
                applyFields$setField(arrayList3, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"LYRICS", "UNSYNCEDLYRICS"}), tags.lyrics);
                z = artwork instanceof ArtworkChange.Keep;
                if (!z) {
                }
                if (artwork instanceof ArtworkChange.Replace) {
                }
                ArrayList<FLACTagWriter$Block> mutableListOf22 = CollectionsKt__CollectionsKt.mutableListOf(fLACTagWriter$Block2);
                mutableListOf22.add(new FLACTagWriter$Block(4, bytesOf(new QueueModel$$ExternalSyntheticLambda2(bytes, 2, arrayList3))));
                if (fLACTagWriter$Block != null) {
                }
                int i622 = 1;
                while (r2.hasNext()) {
                }
                mutableListOf22.add(new FLACTagWriter$Block(1, new byte[1024]));
                while (r0.hasNext()) {
                }
                FLACTagWriter$Parsed fLACTagWriter$Parsed222 = fLACTagWriter$Parsed;
                replaceFile(file, new ID3TagWriter$$ExternalSyntheticLambda7(1, fLACTagWriter$Parsed222.audioStart, mutableListOf22, fLACTagWriter$Parsed222, file));
            } finally {
            }
        } catch (TagWriteError$Malformed e) {
            throw e;
        } catch (IOException e2) {
            String message = e2.getMessage();
            if (message == null) {
                message = "the file could not be opened";
            }
            throw new TagWriteError$Malformed("Couldn't read the file: ".concat(message));
        }
    }

    public static void write$1(TagSet tags, ArtworkChange artwork, File file) {
        ID3v1 parse;
        String str;
        Integer num;
        Integer num2;
        String str2;
        String str3;
        String str4;
        ID3v1 iD3v1;
        long j;
        Integer num3;
        Integer num4;
        Object obj;
        String str5;
        String trimSpaces;
        String str6;
        String str7;
        String formatNumberPair;
        boolean z;
        String trim;
        ID3TagWriter$Frame iD3TagWriter$Frame;
        int i;
        ID3TagWriter$Frame iD3TagWriter$Frame2;
        ID3TagWriter$Frame iD3TagWriter$Frame3;
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(artwork, "artwork");
        Intrinsics.checkNotNullParameter(file, "file");
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            try {
                long length = randomAccessFile.length();
                MP4TagWriter$Children parseExistingTag = parseExistingTag(readTagArea(randomAccessFile, length));
                long j2 = parseExistingTag.tailStart;
                if (length - j2 < 128) {
                    parse = null;
                } else {
                    byte[] bArr = new byte[128];
                    randomAccessFile.seek(length - 128);
                    randomAccessFile.readFully(bArr);
                    parse = parse(bArr);
                }
                CloseableKt.closeFinally(randomAccessFile, null);
                ArrayList arrayList = parseExistingTag.list;
                Pair splitNumberPair = splitNumberPair(textValue("TRCK", arrayList));
                Pair splitNumberPair2 = splitNumberPair(textValue("TPOS", arrayList));
                String str8 = tags.title;
                setText("TIT2", str8, arrayList);
                String str9 = tags.artist;
                setText("TPE1", str9, arrayList);
                String str10 = tags.albumArtist;
                setText("TPE2", str10, arrayList);
                String str11 = tags.album;
                setText("TALB", str11, arrayList);
                String str12 = tags.genre;
                setText("TCON", str12, arrayList);
                setText("TCOM", tags.composer, arrayList);
                if (str10 != null) {
                    CollectionsKt__MutableCollectionsKt.removeAll(arrayList, new DiskLruCache$$ExternalSyntheticLambda0(10, new String[]{"ALBUMARTIST", "ALBUM ARTIST"}));
                }
                Integer num5 = tags.year;
                if (num5 != null) {
                    int intValue = num5.intValue();
                    if (intValue > 0) {
                        iD3TagWriter$Frame3 = textFrame("TYER", String.valueOf(intValue));
                        str = "TYER";
                    } else {
                        str = "TYER";
                        iD3TagWriter$Frame3 = null;
                    }
                    num = num5;
                    replace(arrayList, iD3TagWriter$Frame3, new App$$ExternalSyntheticLambda0(27));
                } else {
                    str = "TYER";
                    num = num5;
                }
                Integer num6 = tags.trackTotal;
                Integer num7 = tags.trackNumber;
                if (num7 == null && num6 == null) {
                    str4 = str8;
                    num2 = num7;
                    iD3v1 = parse;
                    str2 = str11;
                    str3 = str9;
                    j = length;
                    num3 = num6;
                } else {
                    num2 = num7;
                    if (num7 == null) {
                        num7 = (Integer) splitNumberPair.first;
                    }
                    str2 = str11;
                    str3 = str9;
                    if (num6 == null) {
                        num4 = (Integer) splitNumberPair.second;
                        if (num4 == null) {
                            String[] strArr = {"TRACKTOTAL", "TOTALTRACKS"};
                            Iterator it = arrayList.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    str4 = str8;
                                    iD3v1 = parse;
                                    j = length;
                                    num3 = num6;
                                    obj = null;
                                    break;
                                }
                                obj = it.next();
                                num3 = num6;
                                ID3TagWriter$Frame iD3TagWriter$Frame4 = (ID3TagWriter$Frame) obj;
                                str4 = str8;
                                byte[] bArr2 = iD3TagWriter$Frame4.body;
                                iD3v1 = parse;
                                j = length;
                                if (iD3TagWriter$Frame4.id.equals("TXXX") && bArr2.length != 0 && iD3TagWriter$Frame4.flag2 == 0) {
                                    int u8 = u8(0, bArr2);
                                    str6 = StringsKt.trim(ID3.decodeText(u8, 1, ID3.terminator(bArr2, 1, u8), bArr2), 65279).toUpperCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(str6, "toUpperCase(...)");
                                } else {
                                    str6 = "";
                                }
                                if (ArraysKt.contains(strArr, str6)) {
                                    break;
                                }
                                num6 = num3;
                                str8 = str4;
                                parse = iD3v1;
                                length = j;
                            }
                            ID3TagWriter$Frame iD3TagWriter$Frame5 = (ID3TagWriter$Frame) obj;
                            if (iD3TagWriter$Frame5 == null) {
                                str5 = null;
                            } else {
                                byte[] bArr3 = iD3TagWriter$Frame5.body;
                                int u82 = u8(0, bArr3);
                                int length2 = bArr3.length;
                                List list = ID3.genres;
                                str5 = (String) CollectionsKt.firstOrNull(ID3.textValues$default(bArr3, u82, Math.min(length2, ((u82 == 1 || u82 == 2) ? 2 : 1) + ID3.terminator(bArr3, 1, u82))));
                            }
                            num4 = (str5 == null || (trimSpaces = TagParsingKt.trimSpaces(str5)) == null) ? null : TagParsingKt.toSwiftInt(trimSpaces);
                        } else {
                            str4 = str8;
                            iD3v1 = parse;
                            j = length;
                            num3 = num6;
                        }
                    } else {
                        str4 = str8;
                        iD3v1 = parse;
                        j = length;
                        num3 = num6;
                        num4 = num3;
                    }
                    String formatNumberPair2 = formatNumberPair(num7, num4);
                    replace(arrayList, formatNumberPair2 != null ? textFrame("TRCK", formatNumberPair2) : null, new App$$ExternalSyntheticLambda0(28));
                    CollectionsKt__MutableCollectionsKt.removeAll(arrayList, new DiskLruCache$$ExternalSyntheticLambda0(10, new String[]{"TRACKTOTAL", "TOTALTRACKS"}));
                }
                Integer num8 = tags.discNumber;
                if (num8 != null) {
                    String formatNumberPair3 = formatNumberPair(Integer.valueOf(num8.intValue()), (Integer) splitNumberPair2.second);
                    replace(arrayList, formatNumberPair3 != null ? textFrame("TPOS", formatNumberPair3) : null, new App$$ExternalSyntheticLambda0(29));
                }
                String str13 = tags.comment;
                if (str13 != null) {
                    if (str13.length() > 0) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byteArrayOutputStream.write(new byte[]{1, 101, 110, 103});
                        byteArrayOutputStream.write(ID3.utf16WithBOM(""));
                        i = 0;
                        byteArrayOutputStream.write(0);
                        byteArrayOutputStream.write(0);
                        byteArrayOutputStream.write(ID3.utf16WithBOM(str13));
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                        iD3TagWriter$Frame2 = new ID3TagWriter$Frame("COMM", byteArray, 0, 0);
                    } else {
                        i = 0;
                        iD3TagWriter$Frame2 = null;
                    }
                    replace(arrayList, iD3TagWriter$Frame2, new ID3TagWriter$$ExternalSyntheticLambda3(i));
                    CollectionsKt__MutableCollectionsKt.removeAll(arrayList, new DiskLruCache$$ExternalSyntheticLambda0(10, new String[]{"COMMENT"}));
                }
                String str14 = tags.lyrics;
                if (str14 != null) {
                    if (str14.length() > 0) {
                        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                        byteArrayOutputStream2.write(new byte[]{1, 101, 110, 103});
                        byteArrayOutputStream2.write(ID3.utf16WithBOM(""));
                        byteArrayOutputStream2.write(0);
                        byteArrayOutputStream2.write(0);
                        byteArrayOutputStream2.write(ID3.utf16WithBOM(str14));
                        byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                        Intrinsics.checkNotNullExpressionValue(byteArray2, "toByteArray(...)");
                        iD3TagWriter$Frame = new ID3TagWriter$Frame("USLT", byteArray2, 0, 0);
                    } else {
                        iD3TagWriter$Frame = null;
                    }
                    replace(arrayList, iD3TagWriter$Frame, new ID3TagWriter$$ExternalSyntheticLambda3(1));
                    CollectionsKt__MutableCollectionsKt.removeAll(arrayList, new DiskLruCache$$ExternalSyntheticLambda0(10, new String[]{"LYRICS", "UNSYNCEDLYRICS", "USLT"}));
                }
                if (!(artwork instanceof ArtworkChange.Keep)) {
                    if (artwork instanceof ArtworkChange.Remove) {
                        CollectionsKt__MutableCollectionsKt.removeAll(arrayList, new ID3TagWriter$$ExternalSyntheticLambda3(2));
                    } else {
                        if (!(artwork instanceof ArtworkChange.Replace)) {
                            throw new HttpException();
                        }
                        byte[] bArr4 = ((ArtworkChange.Replace) artwork).data;
                        String embeddableMimeType = embeddableMimeType(bArr4);
                        if (embeddableMimeType == null) {
                            throw new TagWriteError$Malformed("Couldn't save the file: ".concat("the artwork must be a JPEG or PNG image"));
                        }
                        ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                        byteArrayOutputStream3.write(0);
                        byte[] bytes = embeddableMimeType.getBytes(Charsets.US_ASCII);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        byteArrayOutputStream3.write(bytes);
                        byteArrayOutputStream3.write(new byte[]{0, 3, 0});
                        byteArrayOutputStream3.write(bArr4);
                        byte[] byteArray3 = byteArrayOutputStream3.toByteArray();
                        Intrinsics.checkNotNullExpressionValue(byteArray3, "toByteArray(...)");
                        replace(arrayList, new ID3TagWriter$Frame("APIC", byteArray3, 0, 0), new ID3TagWriter$$ExternalSyntheticLambda3(3));
                    }
                }
                Ref$LongRef ref$LongRef = new Ref$LongRef();
                long j3 = j;
                ref$LongRef.element = j3;
                if (iD3v1 != null) {
                    boolean z2 = (str4 == null && str3 == null && str2 == null) ? false : true;
                    boolean z3 = (num == null && str13 == null && str12 == null && num2 == null) ? false : true;
                    if (z2 || z3) {
                        ref$LongRef.element = j3 - 128;
                        ID3v1 iD3v12 = iD3v1;
                        if (str4 == null) {
                            String str15 = (String) iD3v12.title;
                            if (str15.length() > 0 && !carryOver$has(arrayList, "TIT2")) {
                                arrayList.add(textFrame("TIT2", str15));
                            }
                        }
                        if (str3 == null) {
                            String str16 = (String) iD3v12.artist;
                            if (str16.length() > 0 && !carryOver$has(arrayList, "TPE1")) {
                                arrayList.add(textFrame("TPE1", str16));
                            }
                        }
                        if (str2 == null) {
                            String str17 = (String) iD3v12.album;
                            if (str17.length() > 0 && !carryOver$has(arrayList, "TALB")) {
                                arrayList.add(textFrame("TALB", str17));
                            }
                        }
                        if (num == null) {
                            String str18 = str;
                            if (!carryOver$has(arrayList, str18, "TDRC")) {
                                Regex regex = TagParsing.plainNumber;
                                Integer parseYear = TagParsing.parseYear((String) iD3v12.year);
                                if (parseYear != null && parseYear.intValue() > 0) {
                                    arrayList.add(textFrame(str18, parseYear.toString()));
                                }
                            }
                        }
                        if (str13 == null) {
                            String str19 = (String) iD3v12.comment;
                            if (str19.length() > 0) {
                                if (!arrayList.isEmpty()) {
                                    Iterator it2 = arrayList.iterator();
                                    while (it2.hasNext()) {
                                        ID3TagWriter$Frame iD3TagWriter$Frame6 = (ID3TagWriter$Frame) it2.next();
                                        if (iD3TagWriter$Frame6.id.equals("COMM")) {
                                            byte[] bArr5 = iD3TagWriter$Frame6.body;
                                            if (bArr5.length < 4) {
                                                trim = "";
                                                z = false;
                                            } else {
                                                z = false;
                                                int u83 = u8(0, bArr5);
                                                trim = StringsKt.trim(ID3.decodeText(u83, 4, ID3.terminator(bArr5, 4, u83), bArr5), 65279);
                                            }
                                            if (!StringsKt__StringsJVMKt.startsWith(trim, "iTun", z)) {
                                                break;
                                            }
                                        }
                                    }
                                }
                                ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                                byteArrayOutputStream4.write(new byte[]{1, 101, 110, 103});
                                byteArrayOutputStream4.write(ID3.utf16WithBOM(""));
                                byteArrayOutputStream4.write(0);
                                byteArrayOutputStream4.write(0);
                                byteArrayOutputStream4.write(ID3.utf16WithBOM(str19));
                                byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                                Intrinsics.checkNotNullExpressionValue(byteArray4, "toByteArray(...)");
                                arrayList.add(new ID3TagWriter$Frame("COMM", byteArray4, 0, 0));
                            }
                        }
                        if (num2 == null && num3 == null && !carryOver$has(arrayList, "TRCK") && (formatNumberPair = formatNumberPair((Integer) iD3v12.track, null)) != null) {
                            arrayList.add(textFrame("TRCK", formatNumberPair));
                        }
                        if (str12 == null && !carryOver$has(arrayList, "TCON") && (str7 = (String) CollectionsKt.getOrNull(iD3v12.genre, ID3.genres)) != null) {
                            arrayList.add(textFrame("TCON", str7));
                        }
                    }
                }
                ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    ID3TagWriter$Frame iD3TagWriter$Frame7 = (ID3TagWriter$Frame) it3.next();
                    byte[] bytes2 = iD3TagWriter$Frame7.id.getBytes(Charsets.ISO_8859_1);
                    Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                    byteArrayOutputStream5.write(bytes2);
                    byte[] bArr6 = iD3TagWriter$Frame7.body;
                    u32be(byteArrayOutputStream5, bArr6.length);
                    byteArrayOutputStream5.write(iD3TagWriter$Frame7.flag1);
                    byteArrayOutputStream5.write(iD3TagWriter$Frame7.flag2);
                    byteArrayOutputStream5.write(bArr6);
                }
                byteArrayOutputStream5.write(new byte[1024]);
                if (byteArrayOutputStream5.size() > 268435455) {
                    throw new TagWriteError$Malformed("Couldn't save the file: ".concat("the tag is too large (artwork over 256 MB?)"));
                }
                replaceFile(file, new ID3TagWriter$$ExternalSyntheticLambda7(byteArrayOutputStream5, ref$LongRef, j2, file));
            } finally {
            }
        } catch (TagWriteError$Malformed e) {
            throw e;
        } catch (IOException e2) {
            String message = e2.getMessage();
            if (message == null) {
                message = "the file could not be opened";
            }
            throw new TagWriteError$Malformed("Couldn't read the file: ".concat(message));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x057f A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void write$2(TagSet tags, ArtworkChange artwork, File file) {
        String str;
        Object obj;
        MP4TagWriter$Child mP4TagWriter$Child;
        String str2;
        MP4TagWriter$Children mP4TagWriter$Children;
        Integer num;
        MP4TagWriter$Child mP4TagWriter$Child2;
        Integer num2;
        MP4TagWriter$Children mP4TagWriter$Children2;
        MP4TagWriter$Item dataItem;
        int i;
        File file2;
        MP4TagWriter$Layout mP4TagWriter$Layout;
        MP4TagWriter$Child child;
        MP4TagWriter$Child child2;
        Iterator it;
        Iterator it2;
        ArrayList arrayList;
        MP4TagWriter$Layout mP4TagWriter$Layout2;
        boolean z;
        String str3;
        int bodyStart;
        String str4;
        int i2;
        MP4TagWriter$Item mP4TagWriter$Item;
        MP4TagWriter$Child mP4TagWriter$Child3;
        Object obj2;
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(artwork, "artwork");
        Intrinsics.checkNotNullParameter(file, "file");
        String lowerCase = FilesKt.getExtension(file).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        try {
            try {
                BinFile binFile = new BinFile(file);
                try {
                    MP4TagWriter$Layout readLayout = readLayout(binFile, lowerCase);
                    CloseableKt.closeFinally(binFile, null);
                    Atom atom = readLayout.moov;
                    byte[] bArr = readLayout.moovBytes;
                    MP4TagWriter$Children children = children(bArr, atom.headerSize, bArr.length);
                    Iterator it3 = children.list.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            obj = null;
                            break;
                        } else {
                            obj = it3.next();
                            if (((MP4TagWriter$Child) obj).type.equals("udta")) {
                                break;
                            }
                        }
                    }
                    MP4TagWriter$Child mP4TagWriter$Child4 = (MP4TagWriter$Child) obj;
                    MP4TagWriter$Children children2 = mP4TagWriter$Child4 != null ? children(bArr, mP4TagWriter$Child4.getBodyStart(), mP4TagWriter$Child4.end) : null;
                    if (children2 != null) {
                        Iterator it4 = children2.list.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                obj2 = null;
                                break;
                            } else {
                                obj2 = it4.next();
                                if (((MP4TagWriter$Child) obj2).type.equals("meta")) {
                                    break;
                                }
                            }
                        }
                        mP4TagWriter$Child = (MP4TagWriter$Child) obj2;
                    } else {
                        mP4TagWriter$Child = null;
                    }
                    if (mP4TagWriter$Child != null) {
                        Set set = Atoms.metaChildTypes;
                        mP4TagWriter$Children = children;
                        str2 = "Couldn't read the file: ";
                        num = Integer.valueOf((int) Atoms.metaChildrenStart(new MemSrc(bArr), new Atom("meta", mP4TagWriter$Child.start, mP4TagWriter$Child.headerSize, mP4TagWriter$Child.end - r13)));
                    } else {
                        str2 = "Couldn't read the file: ";
                        mP4TagWriter$Children = children;
                        num = null;
                    }
                    MP4TagWriter$Children children3 = (mP4TagWriter$Child == null || num == null) ? null : children(bArr, num.intValue(), mP4TagWriter$Child.end);
                    if (children3 != null) {
                        ArrayList arrayList2 = children3.list;
                        if (!arrayList2.isEmpty()) {
                            Iterator it5 = arrayList2.iterator();
                            while (it5.hasNext()) {
                                if (((MP4TagWriter$Child) it5.next()).type.equals("keys")) {
                                    throw new TagWriteError$Malformed(lowerCase, 2);
                                }
                            }
                        }
                    }
                    if (children3 != null) {
                        Iterator it6 = children3.list.iterator();
                        while (true) {
                            if (!it6.hasNext()) {
                                mP4TagWriter$Child3 = 0;
                                break;
                            } else {
                                mP4TagWriter$Child3 = it6.next();
                                if (((MP4TagWriter$Child) mP4TagWriter$Child3).type.equals("ilst")) {
                                    break;
                                }
                            }
                        }
                        mP4TagWriter$Child2 = mP4TagWriter$Child3;
                    } else {
                        mP4TagWriter$Child2 = null;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    if (mP4TagWriter$Child2 != null) {
                        Iterator it7 = children(bArr, mP4TagWriter$Child2.getBodyStart(), mP4TagWriter$Child2.end).list.iterator();
                        while (it7.hasNext()) {
                            MP4TagWriter$Child mP4TagWriter$Child5 = (MP4TagWriter$Child) it7.next();
                            Iterator it8 = it7;
                            if (!mP4TagWriter$Child5.type.equals("free")) {
                                arrayList3.add(new MP4TagWriter$Item(mP4TagWriter$Child5.type, ArraysKt.copyOfRange(bArr, mP4TagWriter$Child5.start, mP4TagWriter$Child5.end)));
                            }
                            it7 = it8;
                        }
                    }
                    Pair numberPair = numberPair("trkn", arrayList3);
                    Pair numberPair2 = numberPair("disk", arrayList3);
                    MP4TagWriter$Children mP4TagWriter$Children3 = children2;
                    applyFields$text(tags.title, "©nam", null, arrayList3);
                    applyFields$text(tags.artist, "©ART", null, arrayList3);
                    applyFields$text(tags.albumArtist, "aART", null, arrayList3);
                    applyFields$text(tags.album, "©alb", null, arrayList3);
                    applyFields$text(tags.genre, "©gen", "gnre", arrayList3);
                    applyFields$text(tags.composer, "©wrt", null, arrayList3);
                    Integer num3 = tags.year;
                    if (num3 != null) {
                        int intValue = num3.intValue();
                        applyFields$text(intValue > 0 ? String.valueOf(intValue) : "", "©day", null, arrayList3);
                    }
                    applyFields$text(tags.comment, "©cmt", null, arrayList3);
                    applyFields$text(tags.lyrics, "©lyr", null, arrayList3);
                    Integer num4 = tags.trackTotal;
                    Integer num5 = tags.trackNumber;
                    if (num5 == null && num4 == null) {
                        num2 = num;
                        mP4TagWriter$Children2 = children3;
                    } else {
                        int intValue2 = num5 != null ? num5.intValue() : ((Number) numberPair.first).intValue();
                        int intValue3 = num4 != null ? num4.intValue() : ((Number) numberPair.second).intValue();
                        if (intValue2 > 0 || intValue3 > 0) {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            num2 = num;
                            u16be(byteArrayOutputStream, 0);
                            mP4TagWriter$Children2 = children3;
                            u16be(byteArrayOutputStream, Collections.coerceIn(intValue2, 0, 65535));
                            u16be(byteArrayOutputStream, Collections.coerceIn(intValue3, 0, 65535));
                            u16be(byteArrayOutputStream, 0);
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                            dataItem = dataItem(0, "trkn", byteArray);
                        } else {
                            num2 = num;
                            mP4TagWriter$Children2 = children3;
                            dataItem = null;
                        }
                        applyFields$replace(arrayList3, dataItem, new ID3TagWriter$$ExternalSyntheticLambda3(4));
                    }
                    Integer num6 = tags.discNumber;
                    if (num6 != null) {
                        int intValue4 = num6.intValue();
                        if (intValue4 > 0) {
                            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                            u16be(byteArrayOutputStream2, 0);
                            u16be(byteArrayOutputStream2, Collections.coerceIn(intValue4, 0, 65535));
                            u16be(byteArrayOutputStream2, Collections.coerceIn(((Number) numberPair2.second).intValue(), 0, 65535));
                            byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                            Intrinsics.checkNotNullExpressionValue(byteArray2, "toByteArray(...)");
                            mP4TagWriter$Item = dataItem(0, "disk", byteArray2);
                        } else {
                            mP4TagWriter$Item = null;
                        }
                        applyFields$replace(arrayList3, mP4TagWriter$Item, new ID3TagWriter$$ExternalSyntheticLambda3(5));
                    }
                    String str5 = "Couldn't save the file: ";
                    if (!(artwork instanceof ArtworkChange.Keep)) {
                        if (artwork instanceof ArtworkChange.Remove) {
                            CollectionsKt__MutableCollectionsKt.removeAll(arrayList3, new ID3TagWriter$$ExternalSyntheticLambda3(6));
                        } else {
                            if (!(artwork instanceof ArtworkChange.Replace)) {
                                throw new HttpException();
                            }
                            byte[] bArr2 = ((ArtworkChange.Replace) artwork).data;
                            if (isJPEG(bArr2)) {
                                i2 = 13;
                            } else {
                                if (!isPNG(bArr2)) {
                                    throw new TagWriteError$Malformed("Couldn't save the file: ".concat("the artwork must be a JPEG or PNG image"));
                                }
                                i2 = 14;
                            }
                            applyFields$replace(arrayList3, dataItem(i2, "covr", bArr2), new ID3TagWriter$$ExternalSyntheticLambda3(7));
                        }
                    }
                    HeadersReader headersReader = new HeadersReader();
                    Iterator it9 = arrayList3.iterator();
                    while (it9.hasNext()) {
                        byte[] bArr3 = ((MP4TagWriter$Item) it9.next()).bytes;
                        headersReader.add(bArr3, 0, bArr3.length);
                    }
                    HeadersReader atom2 = atom("ilst", headersReader);
                    long end = atom.getEnd();
                    long j = readLayout.freeAfterMoov;
                    long j2 = (end + j) - atom.start;
                    MP4TagWriter$Children mP4TagWriter$Children4 = mP4TagWriter$Children;
                    long j3 = j2 - write$buildMoov(mP4TagWriter$Child, mP4TagWriter$Children2, num2, bArr, atom2, mP4TagWriter$Child4, mP4TagWriter$Children3, mP4TagWriter$Children4, 0).headerLimit;
                    if (j3 == 0) {
                        i = 0;
                    } else {
                        i = (8 > j3 || j3 >= 262145) ? 1024 : (int) j3;
                    }
                    HeadersReader write$buildMoov = write$buildMoov(mP4TagWriter$Child, mP4TagWriter$Children2, num2, bArr, atom2, mP4TagWriter$Child4, mP4TagWriter$Children3, mP4TagWriter$Children4, i);
                    int i3 = (int) write$buildMoov.headerLimit;
                    byte[] bArr4 = new byte[i3];
                    Iterator it10 = ((ArrayList) write$buildMoov.source).iterator();
                    Intrinsics.checkNotNullExpressionValue(it10, "iterator(...)");
                    int i4 = 0;
                    while (it10.hasNext()) {
                        Object next = it10.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        MP4TagWriter$Pieces$Piece mP4TagWriter$Pieces$Piece = (MP4TagWriter$Pieces$Piece) next;
                        int i5 = mP4TagWriter$Pieces$Piece.until;
                        int i6 = mP4TagWriter$Pieces$Piece.from;
                        int i7 = i5 - i6;
                        System.arraycopy(mP4TagWriter$Pieces$Piece.bytes, i6, bArr4, i4, i7);
                        i4 += i7;
                    }
                    long j4 = i3 - j2;
                    ArrayList arrayList4 = new ArrayList();
                    if (j4 != 0) {
                        long end2 = atom.getEnd() + j;
                        MP4TagWriter$Children children4 = children(bArr4, 8, i3);
                        ArrayList arrayList5 = new ArrayList();
                        Iterator it11 = children4.list.iterator();
                        while (it11.hasNext()) {
                            Object next2 = it11.next();
                            if (((MP4TagWriter$Child) next2).type.equals("trak")) {
                                arrayList5.add(next2);
                            }
                        }
                        Iterator it12 = arrayList5.iterator();
                        while (it12.hasNext()) {
                            MP4TagWriter$Child child3 = child(bArr4, (MP4TagWriter$Child) it12.next(), "mdia");
                            if (child3 != null && (child = child(bArr4, child3, "minf")) != null && (child2 = child(bArr4, child, "stbl")) != null) {
                                Iterator it13 = children(bArr4, child2.getBodyStart(), child2.end).list.iterator();
                                while (it13.hasNext()) {
                                    MP4TagWriter$Child mP4TagWriter$Child6 = (MP4TagWriter$Child) it13.next();
                                    String str6 = mP4TagWriter$Child6.type;
                                    int hashCode = str6.hashCode();
                                    int i8 = mP4TagWriter$Child6.end;
                                    if (hashCode != 3057706) {
                                        if (hashCode != 3522548) {
                                            if (hashCode == 3540621 && str6.equals("stco")) {
                                                it = it12;
                                                it2 = it13;
                                                arrayList = arrayList4;
                                                mP4TagWriter$Layout2 = readLayout;
                                                z = false;
                                                bodyStart = mP4TagWriter$Child6.getBodyStart();
                                                if (i8 - bodyStart >= 8) {
                                                    throw new TagWriteError$Malformed("chunk offset table is cut short", 0);
                                                }
                                                long u32be = u32be(bodyStart + 4, bArr4);
                                                int i9 = z ? 8 : 4;
                                                str3 = str5;
                                                if (i9 * u32be > r15 - 8) {
                                                    throw new TagWriteError$Malformed("chunk offset table is cut short", 0);
                                                }
                                                int i10 = bodyStart + 8;
                                                int i11 = (int) u32be;
                                                int i12 = 0;
                                                while (i12 < i11) {
                                                    long u64be = z ? u64be(i10, bArr4) : u32be(i10, bArr4);
                                                    if (u64be >= end2) {
                                                        long j5 = u64be + j4;
                                                        if (z) {
                                                            putU64be(bArr4, i10, j5);
                                                        } else {
                                                            if (j5 < 0 || j5 > 4294967295L) {
                                                                throw new TagWriteError$Malformed(str3.concat("the file is too large for its 32-bit index"));
                                                            }
                                                            putU32be(bArr4, i10, j5);
                                                            str4 = str3;
                                                            i10 += i9;
                                                            i12++;
                                                            str3 = str4;
                                                        }
                                                    }
                                                    str4 = str3;
                                                    i10 += i9;
                                                    i12++;
                                                    str3 = str4;
                                                }
                                                it12 = it;
                                                it13 = it2;
                                                readLayout = mP4TagWriter$Layout2;
                                                str5 = str3;
                                            }
                                        } else if (str6.equals("saio")) {
                                            int bodyStart2 = mP4TagWriter$Child6.getBodyStart();
                                            if (i8 - bodyStart2 < 8) {
                                                throw new TagWriteError$Malformed("auxiliary offset table is cut short", 0);
                                            }
                                            int u8 = u8(bodyStart2, bArr4);
                                            int i13 = bodyStart2 + 4;
                                            if ((u32be(bodyStart2, bArr4) & 1) != 0) {
                                                i13 = bodyStart2 + 12;
                                            }
                                            it = it12;
                                            int i14 = i13;
                                            if (i8 - i14 < 4) {
                                                throw new TagWriteError$Malformed("auxiliary offset table is cut short", 0);
                                            }
                                            it2 = it13;
                                            long u32be2 = u32be(i14, bArr4);
                                            int i15 = i14 + 4;
                                            boolean z2 = u8 != 0;
                                            mP4TagWriter$Layout2 = readLayout;
                                            int i16 = z2 ? 8 : 4;
                                            str3 = str5;
                                            arrayList = arrayList4;
                                            if (i16 * u32be2 > i8 - i15) {
                                                throw new TagWriteError$Malformed("auxiliary offset table is cut short", 0);
                                            }
                                            int i17 = (int) u32be2;
                                            int i18 = 0;
                                            while (i18 < i17) {
                                                long u64be2 = z2 ? u64be(i15, bArr4) : u32be(i15, bArr4);
                                                if (u64be2 >= end2) {
                                                    long j6 = u64be2 + j4;
                                                    if (z2) {
                                                        putU64be(bArr4, i15, j6);
                                                    } else {
                                                        if (j6 < 0 || j6 > 4294967295L) {
                                                            throw new TagWriteError$Malformed(str3.concat("the file is too large for its 32-bit index"));
                                                        }
                                                        putU32be(bArr4, i15, j6);
                                                    }
                                                }
                                                i15 += i16;
                                                i18++;
                                                str3 = str3;
                                            }
                                            it12 = it;
                                            it13 = it2;
                                            readLayout = mP4TagWriter$Layout2;
                                            str5 = str3;
                                        }
                                        it = it12;
                                        it2 = it13;
                                        arrayList = arrayList4;
                                        mP4TagWriter$Layout2 = readLayout;
                                        it12 = it;
                                        it13 = it2;
                                        readLayout = mP4TagWriter$Layout2;
                                    } else {
                                        it = it12;
                                        it2 = it13;
                                        arrayList = arrayList4;
                                        mP4TagWriter$Layout2 = readLayout;
                                        if (str6.equals("co64")) {
                                            z = true;
                                            bodyStart = mP4TagWriter$Child6.getBodyStart();
                                            if (i8 - bodyStart >= 8) {
                                            }
                                        }
                                        it12 = it;
                                        it13 = it2;
                                        readLayout = mP4TagWriter$Layout2;
                                    }
                                    arrayList4 = arrayList;
                                }
                            }
                        }
                        ArrayList arrayList6 = arrayList4;
                        MP4TagWriter$Layout mP4TagWriter$Layout3 = readLayout;
                        try {
                            file2 = file;
                            BinFile binFile2 = new BinFile(file2);
                            mP4TagWriter$Layout = mP4TagWriter$Layout3;
                            arrayList4 = arrayList6;
                            try {
                                collectFragmentPatches(binFile2, mP4TagWriter$Layout, j4, arrayList4);
                                CloseableKt.closeFinally(binFile2, null);
                            } finally {
                            }
                        } catch (TagWriteError$Malformed e) {
                            throw e;
                        } catch (IOException e2) {
                            String message = e2.getMessage();
                            if (message == null) {
                                message = "the file could not be read";
                            }
                            throw new TagWriteError$Malformed(str2.concat(message));
                        }
                    } else {
                        file2 = file;
                        mP4TagWriter$Layout = readLayout;
                    }
                    if (arrayList4.size() > 1) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList4, new ZipFilesKt$buildIndex$$inlined$sortedBy$1(18));
                    }
                    replaceFile(file2, new MP4TagWriter$$ExternalSyntheticLambda0(file, mP4TagWriter$Layout, arrayList4, bArr4, 0));
                } catch (Throwable th) {
                    str = "Couldn't read the file: ";
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            CloseableKt.closeFinally(binFile, th);
                            throw th2;
                        } catch (IOException e3) {
                            e = e3;
                            String message2 = e.getMessage();
                            if (message2 == null) {
                                message2 = "the file could not be opened";
                            }
                            throw new TagWriteError$Malformed(str.concat(message2));
                        }
                    }
                }
            } catch (TagWriteError$Malformed e4) {
                throw e4;
            }
        } catch (IOException e5) {
            e = e5;
            str = "Couldn't read the file: ";
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0071, code lost:
    
        if (r1.equals("aac") != false) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void write$3(TagSet tags, ArtworkChange artwork, File file) {
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(artwork, "artwork");
        Intrinsics.checkNotNullParameter(file, "file");
        String lowerCase = FilesKt.getExtension(file).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        try {
            switch (lowerCase.hashCode()) {
                case 96323:
                    break;
                case 106458:
                    if (lowerCase.equals("m4a")) {
                        break;
                    }
                    throw new TagWriteError$Malformed(lowerCase, 2);
                case 106459:
                    if (lowerCase.equals("m4b")) {
                        break;
                    }
                    throw new TagWriteError$Malformed(lowerCase, 2);
                case 108272:
                    if (lowerCase.equals("mp3")) {
                        write$1(tags, artwork, file);
                        return;
                    }
                    throw new TagWriteError$Malformed(lowerCase, 2);
                case 108273:
                    if (lowerCase.equals("mp4")) {
                        break;
                    }
                    throw new TagWriteError$Malformed(lowerCase, 2);
                case 2996621:
                    if (lowerCase.equals("alac")) {
                        break;
                    }
                    throw new TagWriteError$Malformed(lowerCase, 2);
                case 3145576:
                    if (lowerCase.equals("flac")) {
                        write(tags, artwork, file);
                        return;
                    }
                    throw new TagWriteError$Malformed(lowerCase, 2);
                default:
                    throw new TagWriteError$Malformed(lowerCase, 2);
            }
            write$2(tags, artwork, file);
        } catch (TagWriteError$Malformed e) {
            throw e;
        } catch (IOException e2) {
            String message = e2.getMessage();
            if (message == null) {
                message = e2.getClass().getSimpleName();
            }
            throw new TagWriteError$Malformed("Couldn't save the file: ".concat(message));
        } catch (OutOfMemoryError unused) {
            throw new TagWriteError$Malformed("Couldn't save the file: ".concat("the file's tags are too large to edit on this phone"));
        } catch (RuntimeException e3) {
            String message2 = e3.getMessage();
            if (message2 == null) {
                message2 = e3.getClass().getSimpleName();
            }
            throw new TagWriteError$Malformed(message2, 0);
        }
    }

    public static final HeadersReader write$buildMoov(MP4TagWriter$Child mP4TagWriter$Child, MP4TagWriter$Children mP4TagWriter$Children, Integer num, byte[] bArr, HeadersReader headersReader, MP4TagWriter$Child mP4TagWriter$Child2, MP4TagWriter$Children mP4TagWriter$Children2, MP4TagWriter$Children mP4TagWriter$Children3, int i) {
        boolean z;
        HeadersReader headersReader2 = new HeadersReader();
        if (mP4TagWriter$Child == null || mP4TagWriter$Children == null || num == null) {
            headersReader2.add(new byte[4], 0, 4);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            u32be(byteArrayOutputStream, 0L);
            u32be(byteArrayOutputStream, 0L);
            byteArrayOutputStream.write(fourCCBytes("mdir"));
            byteArrayOutputStream.write(fourCCBytes("appl"));
            u32be(byteArrayOutputStream, 0L);
            u32be(byteArrayOutputStream, 0L);
            byteArrayOutputStream.write(0);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            byte[] atom = atom("hdlr", Dimension.listOf(byteArray));
            z = false;
            headersReader2.add(atom, 0, atom.length);
            headersReader2.add(headersReader);
            if (i > 0) {
                byte[] bArr2 = new byte[i];
                putU32be(bArr2, 0, i);
                System.arraycopy(fourCCBytes("free"), 0, bArr2, 4, 4);
                headersReader2.add(bArr2, 0, i);
            }
        } else {
            headersReader2.add(bArr, mP4TagWriter$Child.getBodyStart(), num.intValue());
            Iterator it = mP4TagWriter$Children.list.iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                MP4TagWriter$Child mP4TagWriter$Child3 = (MP4TagWriter$Child) it.next();
                String str = mP4TagWriter$Child3.type;
                int hashCode = str.hashCode();
                if (hashCode != 3151468) {
                    if (hashCode != 3235524) {
                        if (hashCode == 3532159 && str.equals("skip")) {
                        }
                        headersReader2.add(bArr, mP4TagWriter$Child3.start, mP4TagWriter$Child3.end);
                    } else if (!str.equals("ilst")) {
                        headersReader2.add(bArr, mP4TagWriter$Child3.start, mP4TagWriter$Child3.end);
                    } else if (!z2) {
                        headersReader2.add(headersReader);
                        z2 = true;
                    }
                } else if (!str.equals("free")) {
                    headersReader2.add(bArr, mP4TagWriter$Child3.start, mP4TagWriter$Child3.end);
                }
            }
            if (!z2) {
                headersReader2.add(headersReader);
            }
            if (i > 0) {
                byte[] bArr3 = new byte[i];
                putU32be(bArr3, 0, i);
                System.arraycopy(fourCCBytes("free"), 0, bArr3, 4, 4);
                headersReader2.add(bArr3, 0, i);
            }
            headersReader2.add(bArr, mP4TagWriter$Children.tailStart, mP4TagWriter$Child.end);
            z = false;
        }
        HeadersReader atom2 = atom("meta", headersReader2);
        HeadersReader headersReader3 = new HeadersReader();
        if (mP4TagWriter$Child2 == null || mP4TagWriter$Children2 == null) {
            headersReader3.add(atom2);
        } else {
            Iterator it2 = mP4TagWriter$Children2.list.iterator();
            boolean z3 = z;
            while (it2.hasNext()) {
                MP4TagWriter$Child mP4TagWriter$Child4 = (MP4TagWriter$Child) it2.next();
                if (mP4TagWriter$Child4 == mP4TagWriter$Child) {
                    headersReader3.add(atom2);
                    z3 = true;
                } else {
                    headersReader3.add(bArr, mP4TagWriter$Child4.start, mP4TagWriter$Child4.end);
                }
            }
            if (!z3) {
                headersReader3.add(atom2);
            }
            headersReader3.add(bArr, mP4TagWriter$Children2.tailStart, mP4TagWriter$Child2.end);
        }
        HeadersReader atom3 = atom("udta", headersReader3);
        HeadersReader headersReader4 = new HeadersReader();
        Iterator it3 = mP4TagWriter$Children3.list.iterator();
        boolean z4 = z;
        while (it3.hasNext()) {
            MP4TagWriter$Child mP4TagWriter$Child5 = (MP4TagWriter$Child) it3.next();
            if (mP4TagWriter$Child5 == mP4TagWriter$Child2) {
                headersReader4.add(atom3);
                z4 = true;
            } else {
                headersReader4.add(bArr, mP4TagWriter$Child5.start, mP4TagWriter$Child5.end);
            }
        }
        if (!z4) {
            headersReader4.add(atom3);
        }
        headersReader4.add(bArr, mP4TagWriter$Children3.tailStart, bArr.length);
        return atom("moov", headersReader4);
    }

    public static final void u16be(ByteArrayOutputStream byteArrayOutputStream, int i) {
        Intrinsics.checkNotNullParameter(byteArrayOutputStream, "<this>");
        byteArrayOutputStream.write((i >> 8) & 255);
        byteArrayOutputStream.write(i & 255);
    }

    public static final long u32be(int i, byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return u8(i + 3, bArr) | (u8(i, bArr) << 24) | (u8(i + 1, bArr) << 16) | (u8(i + 2, bArr) << 8);
    }

    public static final void u32le(ByteArrayOutputStream byteArrayOutputStream, long j) {
        Intrinsics.checkNotNullParameter(byteArrayOutputStream, "<this>");
        byteArrayOutputStream.write((int) (j & 255));
        byteArrayOutputStream.write((int) ((j >> 8) & 255));
        byteArrayOutputStream.write((int) ((j >> 16) & 255));
        byteArrayOutputStream.write((int) ((j >> 24) & 255));
    }

    public static final void u32be(ByteArrayOutputStream byteArrayOutputStream, long j) {
        Intrinsics.checkNotNullParameter(byteArrayOutputStream, "<this>");
        byteArrayOutputStream.write((int) ((j >> 24) & 255));
        byteArrayOutputStream.write((int) ((j >> 16) & 255));
        byteArrayOutputStream.write((int) ((j >> 8) & 255));
        byteArrayOutputStream.write((int) (j & 255));
    }

    public static byte[] atom(String str, List list) {
        long j = 8;
        while (list.iterator().hasNext()) {
            j += ((byte[]) r0.next()).length;
        }
        if (j <= 2147483647L) {
            byte[] bArr = new byte[(int) j];
            putU32be(bArr, 0, j);
            System.arraycopy(fourCCBytes(str), 0, bArr, 4, 4);
            Iterator it = list.iterator();
            int i = 8;
            while (it.hasNext()) {
                byte[] bArr2 = (byte[]) it.next();
                System.arraycopy(bArr2, 0, bArr, i, bArr2.length);
                i += bArr2.length;
            }
            return bArr;
        }
        throw new TagWriteError$Malformed("Couldn't save the file: ".concat("the tags are too large (artwork over 2 GB?)"));
    }

    public static final boolean frameSizeV24$lands(long j, byte[] bArr, int i, int i2) {
        long j2 = i + 10 + j;
        long j3 = i2;
        if (j2 > j3) {
            return false;
        }
        if (j3 - j2 < 10) {
            return true;
        }
        int i3 = (int) j2;
        if (u8(i3, bArr) != 0) {
            Iterable until = Collections.until(0, 4);
            if (!(until instanceof Collection) || !((Collection) until).isEmpty()) {
                IntProgressionIterator it = until.iterator();
                while (it.hasNext) {
                    int nextInt = it.nextInt();
                    List list = ID3.genres;
                    if (!ID3.isFrameIDByte(u8(nextInt + i3, bArr))) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static ID3v1 parse(byte[] bArr) {
        if (bArr.length == 128) {
            boolean z = false;
            if (hasAscii(0, "TAG", bArr)) {
                if (bArr[125] == 0 && bArr[126] != 0) {
                    z = true;
                }
                return new ID3v1(parse$field(bArr, 3, 30), parse$field(bArr, 33, 30), parse$field(bArr, 63, 30), parse$field(bArr, 93, 4), parse$field(bArr, 97, z ? 28 : 30), z ? Integer.valueOf(u8(126, bArr)) : null, u8(127, bArr));
            }
        }
        return null;
    }

    public static void read(ForwardSrc forwardSrc, TagFields tagFields) {
        int i = 4;
        forwardSrc.skip(u32le(0, forwardSrc.read(4)));
        long u32le = u32le(0, forwardSrc.read(4));
        long j = 0;
        while (j < u32le) {
            long u32le2 = u32le(0, forwardSrc.read(i));
            if (u32le2 <= 65536) {
                apply(forwardSrc.read((int) u32le2), tagFields);
            } else {
                byte[] read = forwardSrc.read(32);
                long j2 = u32le2 - 32;
                int indexOf = ArraysKt.indexOf(read, (byte) 61);
                String str = null;
                String str2 = indexOf <= 0 ? null : new String(read, 0, indexOf, Charsets.UTF_8);
                if (str2 != null) {
                    str = str2.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(str, "toUpperCase(...)");
                }
                boolean z = Intrinsics.areEqual(str, "METADATA_BLOCK_PICTURE") || Intrinsics.areEqual(str, "COVERART");
                if (z && !tagFields.wantArtwork) {
                    tagFields.hasArtwork = true;
                    forwardSrc.skip(j2);
                } else if (z && u32le2 <= 100663296) {
                    byte[] read2 = forwardSrc.read((int) j2);
                    int length = read.length;
                    int length2 = read2.length;
                    byte[] copyOf = Arrays.copyOf(read, length + length2);
                    System.arraycopy(read2, 0, copyOf, length, length2);
                    Intrinsics.checkNotNull(copyOf);
                    apply(copyOf, tagFields);
                } else if (str != null && u32le2 <= 4194304) {
                    byte[] read3 = forwardSrc.read((int) j2);
                    int length3 = read.length;
                    int length4 = read3.length;
                    byte[] copyOf2 = Arrays.copyOf(read, length3 + length4);
                    System.arraycopy(read3, 0, copyOf2, length3, length4);
                    Intrinsics.checkNotNull(copyOf2);
                    apply(copyOf2, tagFields);
                } else {
                    forwardSrc.skip(j2);
                }
            }
            j++;
            i = 4;
        }
    }

    public static void read(BinFile binFile, long j, TagFields tagFields) {
        int i;
        binFile.seek(j);
        int i2 = 4;
        int i3 = 0;
        if (!hasAscii(0, "fLaC", binFile.read(4))) {
            throw new FileSystemException("missing fLaC marker");
        }
        long j2 = 4;
        long j3 = j + j2;
        int i4 = 0;
        boolean z = false;
        boolean z2 = false;
        while (i4 == 0) {
            binFile.seek(j3);
            byte[] read = binFile.read(i2);
            int i5 = (u8(i3, read) & 128) != 0 ? 1 : i3;
            int u8 = u8(i3, read) & 127;
            long u24be = u24be(1, read);
            long j4 = j3 + j2;
            if (u8 != 127) {
                long j5 = j2;
                if (u24be <= binFile.length - j4) {
                    if (u8 != 0) {
                        i = 4;
                        if (u8 != 4) {
                            if (u8 == 6 && u24be >= 32) {
                                if (!tagFields.wantArtwork) {
                                    tagFields.hasArtwork = true;
                                } else if (u24be <= 100663296) {
                                    binFile.seek(j4);
                                    tagFields.offerFlacPicture(binFile.read((int) u24be));
                                }
                            }
                        } else if (!z2) {
                            read(binFile.slice(j4, j4 + u24be), tagFields);
                            z2 = true;
                        }
                    } else {
                        i = 4;
                        z = true;
                    }
                    j3 = j4 + u24be;
                    i2 = i;
                    i4 = i5;
                    j2 = j5;
                    i3 = 0;
                }
            }
            throw new FileSystemException("metadata block overruns the file");
        }
        if (!z) {
            throw new FileSystemException("no STREAMINFO block");
        }
    }

    public static ID3v1 read(BinFile binFile, long j) {
        long j2 = binFile.length;
        if (j2 - j < 128) {
            return null;
        }
        binFile.seek(j2 - 128);
        return parse(binFile.read(128));
    }
}
