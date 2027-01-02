package com.sonora.player.tags;

import com.sonora.player.tags.ID3;
import java.io.File;
import java.util.Locale;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FileSystemException;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes.dex */
public abstract class TagReader {
    public static final Set mp4FirstAtoms = SetsKt.setOf((Object[]) new String[]{"ftyp", "moov", "mdat", "free", "skip", "wide", "pnot"});
    public static final Set mpegExtensions = SetsKt.setOf((Object[]) new String[]{"mp3", "mp2", "mp1", "mpga", "aac"});

    public static String decodeLoose(byte[] bArr) {
        int indexOf = ArraysKt.indexOf(bArr, (byte) 0);
        if (indexOf < 0) {
            indexOf = bArr.length;
        }
        String str = new String(bArr, 0, indexOf, Charsets.UTF_8);
        if (StringsKt.contains$default(str, (char) 65533)) {
            str = new String(bArr, 0, indexOf, Charsets.ISO_8859_1);
        }
        return StringsKt.trim(str).toString();
    }

    public static TagFields parse(File file, boolean z) {
        try {
            if (!file.isFile()) {
                return null;
            }
            BinFile binFile = new BinFile(file);
            try {
                String lowerCase = FilesKt.getExtension(file).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                TagFields parse = parse(binFile, lowerCase, z);
                CloseableKt.closeFinally(binFile, null);
                return parse;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(binFile, th);
                    throw th2;
                }
            }
        } catch (Exception | OutOfMemoryError unused) {
            return null;
        }
    }

    public static FileTags read(File file) {
        TagFields parse = parse(file, false);
        if (parse == null) {
            return null;
        }
        TagSet tagSet = new TagSet(parse.title, parse.artist, parse.albumArtist, parse.album, parse.genre, parse.composer, parse.year, parse.trackNumber, parse.trackTotal, parse.discNumber, parse.comment, parse.lyrics);
        Double d = parse.replayGainTrack;
        if (d == null) {
            d = parse.r128Track;
        }
        Double d2 = d;
        Double d3 = parse.replayGainAlbum;
        if (d3 == null) {
            d3 = parse.r128Album;
        }
        return new FileTags(tagSet, d2, d3, parse.hasArtwork, parse.peakTrack);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x04cf, code lost:
    
        if (r0.equals("©wrt") == false) goto L297;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x04d3, code lost:
    
        r2 = "aART";
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x05c6, code lost:
    
        r5 = com.sonora.player.tags.BytesKt.firstData(r33, r1, 4194304);
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x05cd, code lost:
    
        if (r5 != null) goto L343;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x05d1, code lost:
    
        r6 = r5.data;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x05d6, code lost:
    
        if (r5.type != 2) goto L347;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x05d8, code lost:
    
        r5 = new java.lang.String(r6, kotlin.text.Charsets.UTF_16BE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x05e9, code lost:
    
        r5 = kotlin.text.StringsKt.trimEnd(r5, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x05f6, code lost:
    
        switch(r0.hashCode()) {
            case 2954818: goto L383;
            case 5099770: goto L379;
            case 5131342: goto L375;
            case 5133313: goto L371;
            case 5133907: goto L367;
            case 5136903: goto L363;
            case 5142332: goto L359;
            case 5143505: goto L355;
            case 5152688: goto L351;
            default: goto L297;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x05ff, code lost:
    
        if (r0.equals("©wrt") != false) goto L354;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x0603, code lost:
    
        r6.composer = com.sonora.player.tags.TagFields.text(r6.composer, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x0611, code lost:
    
        if (r0.equals("©nam") != false) goto L358;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x0615, code lost:
    
        r6.title = com.sonora.player.tags.TagFields.text(r6.title, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x0623, code lost:
    
        if (r0.equals("©lyr") != false) goto L362;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x0627, code lost:
    
        r6.takeLyrics(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x0630, code lost:
    
        if (r0.equals("©gen") != false) goto L366;
     */
    /* JADX WARN: Code restructure failed: missing block: B:304:0x0634, code lost:
    
        r6.genre = com.sonora.player.tags.TagFields.text(r6.genre, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x0642, code lost:
    
        if (r0.equals("©day") != false) goto L370;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x0646, code lost:
    
        r6.takeYear(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x064f, code lost:
    
        if (r0.equals("©cmt") != false) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x0653, code lost:
    
        r6.comment = com.sonora.player.tags.TagFields.text(r6.comment, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x0661, code lost:
    
        if (r0.equals("©alb") != false) goto L378;
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x0665, code lost:
    
        r6.album = com.sonora.player.tags.TagFields.text(r6.album, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x0673, code lost:
    
        if (r0.equals("©ART") != false) goto L382;
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:0x0677, code lost:
    
        r6.artist = com.sonora.player.tags.TagFields.text(r6.artist, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x0685, code lost:
    
        if (r0.equals(r2) != false) goto L386;
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x0689, code lost:
    
        r6.albumArtist = com.sonora.player.tags.TagFields.text(r6.albumArtist, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x05e1, code lost:
    
        r5 = new java.lang.String(r6, kotlin.text.Charsets.UTF_8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x04db, code lost:
    
        if (r0.equals("©nam") == false) goto L297;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x04e3, code lost:
    
        if (r0.equals("©lyr") == false) goto L297;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x04ea, code lost:
    
        if (r0.equals("©gen") == false) goto L297;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x04f1, code lost:
    
        if (r0.equals("©day") == false) goto L297;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x04f8, code lost:
    
        if (r0.equals("©cmt") == false) goto L297;
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x04ff, code lost:
    
        if (r0.equals("©alb") == false) goto L297;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x0506, code lost:
    
        if (r0.equals("©ART") == false) goto L297;
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x050d, code lost:
    
        if (r0.equals("trkn") == false) goto L297;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x054e, code lost:
    
        r2 = com.sonora.player.tags.BytesKt.firstData(r33, r1, 64);
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x0552, code lost:
    
        if (r2 == null) goto L297;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x0554, code lost:
    
        r2 = r2.data;
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x0558, code lost:
    
        if (r2.length >= 4) goto L306;
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x055b, code lost:
    
        r3 = com.sonora.player.tags.BytesKt.u16be(2, r2);
        r5 = java.lang.Integer.valueOf(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x0563, code lost:
    
        if (r3 <= 0) goto L309;
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x0566, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x056a, code lost:
    
        if (r2.length < 6) goto L315;
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x056c, code lost:
    
        r2 = com.sonora.player.tags.BytesKt.u16be(4, r2);
        r3 = java.lang.Integer.valueOf(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x0574, code lost:
    
        if (r2 <= 0) goto L315;
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x057d, code lost:
    
        if (r0.equals("trkn") == false) goto L324;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x0581, code lost:
    
        if (r6.trackNumber != null) goto L321;
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x0583, code lost:
    
        r6.trackNumber = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x0587, code lost:
    
        if (r6.trackTotal != null) goto L297;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x0589, code lost:
    
        r6.trackTotal = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x058e, code lost:
    
        if (r6.discNumber != null) goto L297;
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x0590, code lost:
    
        r6.discNumber = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x0577, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:369:0x054b, code lost:
    
        if (r0.equals("disk") == false) goto L297;
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x05c2, code lost:
    
        if (r0.equals(r2) == false) goto L297;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:128:0x0238. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0734  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x07a7 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static TagFields parse(BinFile binFile, String str, boolean z) {
        int frameLength;
        Atom find;
        Atom find2;
        char c;
        String str2;
        ID3.Picture firstData;
        long j;
        TagFields tagFields;
        String str3;
        int i;
        long j2;
        boolean z2 = z;
        int i2 = 4;
        int i3 = 0;
        long j3 = binFile.length;
        long j4 = 4;
        if (j3 < 4) {
            return null;
        }
        TagFields tagFields2 = new TagFields(z2);
        binFile.seek(0L);
        long j5 = 12;
        byte[] read = binFile.read((int) Math.min(12L, j3));
        if (BytesKt.hasAscii(0, "ID3", read)) {
            Long read2 = BytesKt.read(binFile, 0L, binFile.length, tagFields2);
            if (read2 != null) {
                long longValue = read2.longValue();
                if (j3 - longValue >= 4) {
                    binFile.seek(longValue);
                    if (BytesKt.hasAscii(0, "fLaC", binFile.read(4))) {
                        TagFields tagFields3 = new TagFields(z2);
                        BytesKt.read(binFile, longValue, tagFields3);
                        tagFields3.fillBlanks(tagFields2);
                        return tagFields3;
                    }
                }
                ID3v1 read3 = BytesKt.read(binFile, longValue);
                if (read3 != null) {
                    read3.fill(tagFields2);
                }
                return tagFields2;
            }
            throw new FileSystemException("unreadable ID3 tag");
        }
        if (BytesKt.hasAscii(0, "fLaC", read)) {
            BytesKt.read(binFile, 0L, tagFields2);
        } else {
            int i4 = 8;
            if (BytesKt.hasAscii(0, "OggS", read)) {
                OggPackets oggPackets = new OggPackets(binFile);
                byte[] read4 = oggPackets.read(Math.min(8, oggPackets.advance() ? oggPackets.segmentLeft : 0));
                if (read4.length >= 7 && BytesKt.u8(0, read4) == 1 && BytesKt.hasAscii(1, "vorbis", read4)) {
                    oggPackets.nextPacket();
                    byte[] read5 = oggPackets.read(7);
                    if (BytesKt.u8(0, read5) == 3 && BytesKt.hasAscii(1, "vorbis", read5)) {
                        BytesKt.read(oggPackets, tagFields2);
                    } else {
                        throw new FileSystemException("missing Vorbis comment header");
                    }
                } else if (read4.length >= 8 && BytesKt.hasAscii(0, "OpusHead", read4)) {
                    oggPackets.nextPacket();
                    if (BytesKt.hasAscii(0, "OpusTags", oggPackets.read(8))) {
                        BytesKt.read(oggPackets, tagFields2);
                    } else {
                        throw new FileSystemException("missing Opus comment header");
                    }
                } else if (read4.length >= 8 && BytesKt.hasAscii(0, "Speex   ", read4)) {
                    oggPackets.nextPacket();
                    BytesKt.read(oggPackets, tagFields2);
                } else {
                    if (read4.length < 5 || BytesKt.u8(0, read4) != 127 || !BytesKt.hasAscii(1, "FLAC", read4)) {
                        throw new FileSystemException("unknown Ogg codec");
                    }
                    boolean z3 = false;
                    for (int i5 = 0; i5 < 64; i5++) {
                        oggPackets.nextPacket();
                        byte[] read6 = oggPackets.read(4);
                        boolean z4 = (BytesKt.u8(0, read6) & 128) != 0;
                        int u8 = BytesKt.u8(0, read6) & 127;
                        int u24be = BytesKt.u24be(1, read6);
                        if (u8 == 4 && !z3) {
                            BytesKt.read(oggPackets, tagFields2);
                            z3 = true;
                        } else if (u8 == 6 && u24be >= 32) {
                            if (!z2) {
                                tagFields2.hasArtwork = true;
                            } else {
                                tagFields2.offerFlacPicture(oggPackets.read(u24be));
                            }
                        }
                        if (z4) {
                            break;
                        }
                    }
                }
            } else {
                String str4 = "id3 ";
                if (read.length >= 12 && ((BytesKt.hasAscii(0, "RIFF", read) || BytesKt.hasAscii(0, "RF64", read)) && BytesKt.hasAscii(8, "WAVE", read))) {
                    TagFields tagFields4 = new TagFields(z2);
                    boolean z5 = false;
                    while (j3 - j5 >= 8) {
                        binFile.seek(j5);
                        byte[] read7 = binFile.read(i4);
                        String fourCC = BytesKt.fourCC(i3, read7);
                        long u32le = BytesKt.u32le(i2, read7);
                        String str5 = str4;
                        long j6 = i4;
                        long j7 = j5 + j6;
                        long j8 = j3 - j7;
                        if (u32le > j8) {
                            u32le = j8;
                        }
                        String lowerCase = fourCC.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        int hashCode = lowerCase.hashCode();
                        if (hashCode != 3147059) {
                            if (hashCode != 3225768) {
                                if (hashCode == 3322014 && lowerCase.equals("list") && u32le >= j4) {
                                    binFile.seek(j7);
                                    if (BytesKt.hasAscii(0, "INFO", binFile.read(i2))) {
                                        long j9 = i2 + j7;
                                        long j10 = j7 + u32le;
                                        while (j10 - j9 >= 8) {
                                            binFile.seek(j9);
                                            byte[] read8 = binFile.read(8);
                                            String fourCC2 = BytesKt.fourCC(0, read8);
                                            long u32le2 = BytesKt.u32le(i2, read8);
                                            long j11 = j9 + j6;
                                            if (u32le2 <= j10 - j11) {
                                                if (1 <= u32le2 && u32le2 < 65537) {
                                                    String decodeLoose = decodeLoose(binFile.read((int) u32le2));
                                                    switch (fourCC2.hashCode()) {
                                                        case 2239834:
                                                            j2 = j6;
                                                            if (fourCC2.equals("IART")) {
                                                                tagFields4.artist = TagFields.text(tagFields4.artist, decodeLoose);
                                                                break;
                                                            } else {
                                                                break;
                                                            }
                                                        case 2241601:
                                                            j2 = j6;
                                                            if (fourCC2.equals("ICMT")) {
                                                                tagFields4.comment = TagFields.text(tagFields4.comment, decodeLoose);
                                                                break;
                                                            } else {
                                                                break;
                                                            }
                                                        case 2241740:
                                                            j2 = j6;
                                                            if (fourCC2.equals("ICRD")) {
                                                                tagFields4.takeYear(decodeLoose);
                                                                break;
                                                            } else {
                                                                break;
                                                            }
                                                        case 2245474:
                                                            j2 = j6;
                                                            if (fourCC2.equals("IGNR")) {
                                                                tagFields4.genre = TagFields.text(tagFields4.genre, decodeLoose);
                                                                break;
                                                            } else {
                                                                break;
                                                            }
                                                        case 2251458:
                                                            j2 = j6;
                                                            if (fourCC2.equals("IMUS")) {
                                                                tagFields4.composer = TagFields.text(tagFields4.composer, decodeLoose);
                                                                break;
                                                            } else {
                                                                break;
                                                            }
                                                        case 2251793:
                                                            j2 = j6;
                                                            if (fourCC2.equals("INAM")) {
                                                                tagFields4.title = TagFields.text(tagFields4.title, decodeLoose);
                                                                break;
                                                            } else {
                                                                break;
                                                            }
                                                        case 2254233:
                                                            j2 = j6;
                                                            if (fourCC2.equals("IPRD")) {
                                                                tagFields4.album = TagFields.text(tagFields4.album, decodeLoose);
                                                                break;
                                                            } else {
                                                                break;
                                                            }
                                                        case 2254249:
                                                            j2 = j6;
                                                            if (!fourCC2.equals("IPRT")) {
                                                                break;
                                                            }
                                                            tagFields4.takeTrack(decodeLoose);
                                                            break;
                                                        case 2258084:
                                                            j2 = j6;
                                                            if (!fourCC2.equals("ITRK")) {
                                                                break;
                                                            }
                                                            tagFields4.takeTrack(decodeLoose);
                                                            break;
                                                    }
                                                    j9 = j11 + u32le2 + (u32le2 & 1);
                                                    j6 = j2;
                                                    i2 = 4;
                                                }
                                                j2 = j6;
                                                j9 = j11 + u32le2 + (u32le2 & 1);
                                                j6 = j2;
                                                i2 = 4;
                                            }
                                        }
                                    }
                                }
                                j = j7;
                                tagFields = tagFields4;
                                str3 = str5;
                            } else {
                                str3 = str5;
                                if (lowerCase.equals(str3)) {
                                    i = 8;
                                    j = j7;
                                    tagFields = tagFields4;
                                    BytesKt.read(binFile, j7, j7 + u32le, tagFields2);
                                } else {
                                    j = j7;
                                    tagFields = tagFields4;
                                }
                            }
                            i = 8;
                        } else {
                            j = j7;
                            tagFields = tagFields4;
                            str3 = str5;
                            i = 8;
                            if (lowerCase.equals("fmt ")) {
                                z5 = true;
                            }
                        }
                        j5 = j + u32le + (u32le & 1);
                        i4 = i;
                        tagFields4 = tagFields;
                        i3 = 0;
                        j4 = 4;
                        str4 = str3;
                        i2 = 4;
                    }
                    TagFields tagFields5 = tagFields4;
                    if (z5) {
                        tagFields2.fillBlanks(tagFields5);
                    } else {
                        throw new FileSystemException("no fmt chunk");
                    }
                } else if (read.length >= 12 && BytesKt.hasAscii(0, "FORM", read) && (BytesKt.hasAscii(8, "AIFF", read) || BytesKt.hasAscii(8, "AIFC", read))) {
                    TagFields tagFields6 = new TagFields(z2);
                    boolean z6 = false;
                    while (j3 - j5 >= 8) {
                        binFile.seek(j5);
                        byte[] read9 = binFile.read(8);
                        String fourCC3 = BytesKt.fourCC(0, read9);
                        long u32be = BytesKt.u32be(4, read9);
                        long j12 = j5 + 8;
                        long j13 = j3 - j12;
                        if (u32be > j13) {
                            u32be = j13;
                        }
                        switch (fourCC3.hashCode()) {
                            case 2013870:
                                if (fourCC3.equals("ANNO") && 1 <= u32be && u32be < 65537) {
                                    tagFields6.comment = TagFields.text(tagFields6.comment, decodeLoose(binFile.read((int) u32be)));
                                    break;
                                }
                                break;
                            case 2020776:
                                if (fourCC3.equals("AUTH") && 1 <= u32be && u32be < 65537) {
                                    tagFields6.artist = TagFields.text(tagFields6.artist, decodeLoose(binFile.read((int) u32be)));
                                    break;
                                }
                                break;
                            case 2074380:
                                if (fourCC3.equals("COMM")) {
                                    z6 = true;
                                    break;
                                } else {
                                    break;
                                }
                            case 2241704:
                                if (!fourCC3.equals("ID3 ")) {
                                    break;
                                }
                                BytesKt.read(binFile, j12, j12 + u32be, tagFields2);
                                break;
                            case 2388619:
                                if (fourCC3.equals("NAME") && 1 <= u32be && u32be < 65537) {
                                    tagFields6.title = TagFields.text(tagFields6.title, decodeLoose(binFile.read((int) u32be)));
                                    break;
                                }
                                break;
                            case 3225768:
                                if (!fourCC3.equals("id3 ")) {
                                    break;
                                }
                                BytesKt.read(binFile, j12, j12 + u32be, tagFields2);
                                break;
                        }
                        j5 = j12 + u32be + (u32be & 1);
                    }
                    if (z6) {
                        tagFields2.fillBlanks(tagFields6);
                    } else {
                        throw new FileSystemException("no COMM chunk");
                    }
                } else {
                    if (read.length >= 8 && mp4FirstAtoms.contains(BytesKt.fourCC(4, read))) {
                        Set set = Atoms.metaChildTypes;
                        Atom find3 = Atoms.find(binFile, 0L, binFile.length, "moov", true);
                        if (find3 != null) {
                            Atom find4 = Atoms.find(binFile, find3.getBodyStart(), find3.getEnd(), "udta", false);
                            if (find4 == null || (find = Atoms.find(binFile, find4.getBodyStart(), find4.getEnd(), "meta", false)) == null || (find2 = Atoms.find(binFile, Atoms.metaChildrenStart(binFile, find), find.getEnd(), "ilst", false)) == null) {
                                return tagFields2;
                            }
                            long bodyStart = find2.getBodyStart();
                            long end = find2.getEnd();
                            while (bodyStart < end) {
                                binFile.seek(bodyStart);
                                Atom next = Atoms.next(binFile, end, false);
                                if (next == null) {
                                    return tagFields2;
                                }
                                String str6 = next.type;
                                long j14 = end;
                                switch (str6.hashCode()) {
                                    case 1385280:
                                        if (str6.equals("----")) {
                                            long bodyStart2 = next.getBodyStart();
                                            long end2 = next.getEnd();
                                            String str7 = null;
                                            String str8 = null;
                                            while (bodyStart2 < end2) {
                                                binFile.seek(bodyStart2);
                                                Atom next2 = Atoms.next(binFile, end2, false);
                                                if (next2 == null) {
                                                    c = '\b';
                                                    if (str7 != null) {
                                                        if (str8 != null) {
                                                            str2 = str8.toUpperCase(Locale.ROOT);
                                                            Intrinsics.checkNotNullExpressionValue(str2, "toUpperCase(...)");
                                                        } else {
                                                            str2 = null;
                                                        }
                                                        if (str2 == null) {
                                                            break;
                                                        } else {
                                                            int hashCode2 = str2.hashCode();
                                                            if (hashCode2 != -859839128) {
                                                                if (hashCode2 != 1146280972) {
                                                                    if (hashCode2 == 1146552684 && str2.equals("REPLAYGAIN_TRACK_PEAK")) {
                                                                        tagFields2.takePeakTrack(str7);
                                                                        break;
                                                                    }
                                                                } else if (str2.equals("REPLAYGAIN_TRACK_GAIN") && tagFields2.replayGainTrack == null) {
                                                                    Regex regex = TagParsing.plainNumber;
                                                                    tagFields2.replayGainTrack = TagParsing.number(TagParsingKt.trimSpaces(StringsKt__StringsJVMKt.replace(str7, "dB", "", true)));
                                                                    break;
                                                                }
                                                            } else if (str2.equals("REPLAYGAIN_ALBUM_GAIN") && tagFields2.replayGainAlbum == null) {
                                                                Regex regex2 = TagParsing.plainNumber;
                                                                tagFields2.replayGainAlbum = TagParsing.number(TagParsingKt.trimSpaces(StringsKt__StringsJVMKt.replace(str7, "dB", "", true)));
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        break;
                                                    }
                                                } else {
                                                    long j15 = next2.size - next2.headerSize;
                                                    String str9 = next2.type;
                                                    if (str9.equals("name")) {
                                                        if (4 <= j15 && j15 < 1025) {
                                                            long j16 = 4;
                                                            binFile.seek(next2.getBodyStart() + j16);
                                                            str8 = new String(binFile.read((int) (j15 - j16)), Charsets.UTF_8);
                                                        }
                                                    } else if (str9.equals("data") && str7 == null && 8 <= j15 && j15 < 4194305) {
                                                        long j17 = 8;
                                                        binFile.seek(next2.getBodyStart() + j17);
                                                        str7 = StringsKt.trimEnd(new String(binFile.read((int) (j15 - j17)), Charsets.UTF_8), 0);
                                                        bodyStart2 = next2.getEnd();
                                                    }
                                                    bodyStart2 = next2.getEnd();
                                                }
                                            }
                                            c = '\b';
                                            if (str7 != null) {
                                            }
                                        }
                                        c = '\b';
                                        break;
                                    case 2954818:
                                        Object obj = "aART";
                                        break;
                                    case 3059752:
                                        if (str6.equals("covr")) {
                                            if (z2) {
                                                ID3.Picture firstData2 = BytesKt.firstData(binFile, next, 100663296L);
                                                if (firstData2 != null) {
                                                    tagFields2.offerArtwork(3, firstData2.data);
                                                }
                                            } else if (next.size > 24) {
                                                tagFields2.hasArtwork = true;
                                            }
                                        }
                                        c = '\b';
                                        break;
                                    case 3083677:
                                        break;
                                    case 3177818:
                                        if (str6.equals("gnre") && (firstData = BytesKt.firstData(binFile, next, 64L)) != null) {
                                            byte[] bArr = firstData.data;
                                            if (bArr.length >= 2) {
                                                tagFields2.genre = TagFields.text(tagFields2.genre, (String) CollectionsKt.getOrNull(BytesKt.u16be(0, bArr) - 1, ID3.genres));
                                            }
                                        }
                                        c = '\b';
                                        break;
                                    case 3568737:
                                        break;
                                    case 5099770:
                                        break;
                                    case 5131342:
                                        break;
                                    case 5133313:
                                        break;
                                    case 5133907:
                                        break;
                                    case 5136903:
                                        break;
                                    case 5142332:
                                        break;
                                    case 5143505:
                                        break;
                                    case 5152688:
                                        break;
                                    default:
                                        c = '\b';
                                        break;
                                }
                                z2 = z;
                                end = j14;
                                bodyStart = next.getEnd();
                            }
                            return tagFields2;
                        }
                        throw new FileSystemException("no moov atom (the file is cut short or not MPEG-4 audio)");
                    }
                    ID3v1 read10 = BytesKt.read(binFile, 0L);
                    if (read10 != null) {
                        read10.fill(tagFields2);
                        return tagFields2;
                    }
                    if (mpegExtensions.contains(str) && 0 < j3) {
                        binFile.seek(0L);
                        byte[] read11 = binFile.read((int) Math.min(65544L, j3));
                        for (int i6 = 0; i6 + 4 <= read11.length; i6++) {
                            if (BytesKt.u8(i6, read11) == 255 && (frameLength = BytesKt.frameLength(i6, read11)) > 0) {
                                int i7 = frameLength + i6;
                                if (i7 + 4 <= read11.length) {
                                    if (BytesKt.frameLength(i7, read11) > 0) {
                                        return tagFields2;
                                    }
                                } else if (i7 <= j3) {
                                    return tagFields2;
                                }
                            }
                        }
                    }
                    return null;
                }
            }
        }
        return tagFields2;
    }
}
