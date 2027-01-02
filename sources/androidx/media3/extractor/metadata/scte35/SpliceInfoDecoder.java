package androidx.media3.extractor.metadata.scte35;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.extractor.VorbisBitArray;
import androidx.media3.extractor.metadata.MetadataInputBuffer;
import androidx.media3.extractor.metadata.scte35.SpliceInsertCommand;
import androidx.media3.extractor.metadata.scte35.SpliceScheduleCommand;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public final class SpliceInfoDecoder extends MathKt {
    public final ParsableByteArray sectionData = new ParsableByteArray();
    public final VorbisBitArray sectionHeader = new VorbisBitArray();
    public TimestampAdjuster timestampAdjuster;

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0013, code lost:
    
        if (r6 != r8) goto L14;
     */
    @Override // kotlin.math.MathKt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Metadata decode(MetadataInputBuffer metadataInputBuffer, ByteBuffer byteBuffer) {
        Metadata.Entry spliceNullCommand;
        int i;
        long j;
        ArrayList arrayList;
        long j2;
        long j3;
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        int i3;
        int i4;
        long j4;
        boolean z4;
        List list;
        long j5;
        long j6;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        int i5;
        int i6;
        int i7;
        Metadata.Entry spliceInsertCommand;
        boolean z9;
        int i8 = 32;
        boolean z10 = true;
        TimestampAdjuster timestampAdjuster = this.timestampAdjuster;
        if (timestampAdjuster != null) {
            long j7 = metadataInputBuffer.subsampleOffsetUs;
            synchronized (timestampAdjuster) {
                long j8 = timestampAdjuster.timestampOffsetUs;
            }
        }
        TimestampAdjuster timestampAdjuster2 = new TimestampAdjuster(metadataInputBuffer.timeUs);
        this.timestampAdjuster = timestampAdjuster2;
        timestampAdjuster2.adjustSampleTimestamp(metadataInputBuffer.timeUs - metadataInputBuffer.subsampleOffsetUs);
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        ParsableByteArray parsableByteArray = this.sectionData;
        parsableByteArray.reset(limit, array);
        VorbisBitArray vorbisBitArray = this.sectionHeader;
        vorbisBitArray.reset(limit, array);
        vorbisBitArray.skipBits(39);
        long readBits = (vorbisBitArray.readBits(1) << 32) | vorbisBitArray.readBits(32);
        vorbisBitArray.skipBits(20);
        int readBits2 = vorbisBitArray.readBits(12);
        int readBits3 = vorbisBitArray.readBits(8);
        parsableByteArray.skipBytes(14);
        if (readBits3 == 0) {
            spliceNullCommand = new SpliceNullCommand();
        } else if (readBits3 != 255) {
            long j9 = 1;
            long j10 = -9223372036854775807L;
            if (readBits3 != 4) {
                if (readBits3 == 5) {
                    TimestampAdjuster timestampAdjuster3 = this.timestampAdjuster;
                    long readUnsignedInt = parsableByteArray.readUnsignedInt();
                    boolean z11 = (parsableByteArray.readUnsignedByte() & 128) != 0;
                    List emptyList = Collections.emptyList();
                    if (z11) {
                        list = emptyList;
                        j5 = -9223372036854775807L;
                        j6 = -9223372036854775807L;
                        z5 = false;
                        z6 = false;
                        z7 = false;
                        z8 = false;
                        i5 = 0;
                        i6 = 0;
                        i7 = 0;
                    } else {
                        int readUnsignedByte = parsableByteArray.readUnsignedByte();
                        boolean z12 = (readUnsignedByte & 128) != 0;
                        boolean z13 = (readUnsignedByte & 64) != 0;
                        boolean z14 = (readUnsignedByte & 32) != 0;
                        boolean z15 = (readUnsignedByte & 16) != 0;
                        long parseSpliceTime = (!z13 || z15) ? -9223372036854775807L : TimeSignalCommand.parseSpliceTime(readBits, parsableByteArray);
                        if (!z13) {
                            int readUnsignedByte2 = parsableByteArray.readUnsignedByte();
                            ArrayList arrayList2 = new ArrayList(readUnsignedByte2);
                            for (int i9 = 0; i9 < readUnsignedByte2; i9++) {
                                int readUnsignedByte3 = parsableByteArray.readUnsignedByte();
                                long parseSpliceTime2 = !z15 ? TimeSignalCommand.parseSpliceTime(readBits, parsableByteArray) : -9223372036854775807L;
                                arrayList2.add(new SpliceInsertCommand.ComponentSplice(readUnsignedByte3, parseSpliceTime2, timestampAdjuster3.adjustTsTimestamp(parseSpliceTime2)));
                            }
                            emptyList = arrayList2;
                        }
                        if (z14) {
                            long readUnsignedByte4 = parsableByteArray.readUnsignedByte();
                            z9 = (readUnsignedByte4 & 128) != 0;
                            j10 = ((((readUnsignedByte4 & 1) << 32) | parsableByteArray.readUnsignedInt()) * 1000) / 90;
                        } else {
                            z9 = false;
                        }
                        int readUnsignedShort = parsableByteArray.readUnsignedShort();
                        int readUnsignedByte5 = parsableByteArray.readUnsignedByte();
                        list = emptyList;
                        z8 = z9;
                        i5 = readUnsignedShort;
                        z7 = z15;
                        i7 = parsableByteArray.readUnsignedByte();
                        i6 = readUnsignedByte5;
                        j6 = j10;
                        j5 = parseSpliceTime;
                        z5 = z12;
                        z6 = z13;
                    }
                    spliceInsertCommand = new SpliceInsertCommand(readUnsignedInt, z11, z5, z6, z7, j5, timestampAdjuster3.adjustTsTimestamp(j5), list, z8, j6, i5, i6, i7);
                } else if (readBits3 != 6) {
                    spliceNullCommand = null;
                } else {
                    TimestampAdjuster timestampAdjuster4 = this.timestampAdjuster;
                    long parseSpliceTime3 = TimeSignalCommand.parseSpliceTime(readBits, parsableByteArray);
                    spliceInsertCommand = new TimeSignalCommand(parseSpliceTime3, timestampAdjuster4.adjustTsTimestamp(parseSpliceTime3));
                }
                spliceNullCommand = spliceInsertCommand;
            } else {
                int readUnsignedByte6 = parsableByteArray.readUnsignedByte();
                ArrayList arrayList3 = new ArrayList(readUnsignedByte6);
                int i10 = 0;
                while (i10 < readUnsignedByte6) {
                    long readUnsignedInt2 = parsableByteArray.readUnsignedInt();
                    boolean z16 = (parsableByteArray.readUnsignedByte() & 128) != 0 ? z10 : false;
                    ArrayList arrayList4 = new ArrayList();
                    if (z16) {
                        i = i8;
                        j = j9;
                        arrayList = arrayList4;
                        j2 = -9223372036854775807L;
                        j3 = -9223372036854775807L;
                        z = false;
                        z2 = false;
                        z3 = false;
                        i2 = 0;
                        i3 = 0;
                        i4 = 0;
                    } else {
                        int readUnsignedByte7 = parsableByteArray.readUnsignedByte();
                        boolean z17 = (readUnsignedByte7 & 128) != 0 ? z10 : false;
                        boolean z18 = (readUnsignedByte7 & 64) != 0 ? z10 : false;
                        boolean z19 = (readUnsignedByte7 & i8) != 0 ? z10 : false;
                        long readUnsignedInt3 = z18 ? parsableByteArray.readUnsignedInt() : -9223372036854775807L;
                        if (!z18) {
                            int readUnsignedByte8 = parsableByteArray.readUnsignedByte();
                            ArrayList arrayList5 = new ArrayList(readUnsignedByte8);
                            for (int i11 = 0; i11 < readUnsignedByte8; i11++) {
                                arrayList5.add(new SpliceScheduleCommand.ComponentSplice(parsableByteArray.readUnsignedInt(), parsableByteArray.readUnsignedByte()));
                            }
                            arrayList4 = arrayList5;
                        }
                        if (z19) {
                            long readUnsignedByte9 = parsableByteArray.readUnsignedByte();
                            z4 = (readUnsignedByte9 & 128) != 0;
                            j = 1;
                            i = 32;
                            j4 = ((((readUnsignedByte9 & 1) << 32) | parsableByteArray.readUnsignedInt()) * 1000) / 90;
                        } else {
                            j = 1;
                            i = 32;
                            j4 = -9223372036854775807L;
                            z4 = false;
                        }
                        j3 = j4;
                        arrayList = arrayList4;
                        z3 = z4;
                        z = z17;
                        z2 = z18;
                        j2 = readUnsignedInt3;
                        i2 = parsableByteArray.readUnsignedShort();
                        i3 = parsableByteArray.readUnsignedByte();
                        i4 = parsableByteArray.readUnsignedByte();
                    }
                    arrayList3.add(new SpliceScheduleCommand.Event(readUnsignedInt2, z16, z, z2, arrayList, j2, z3, j3, i2, i3, i4));
                    i10++;
                    z10 = true;
                    j9 = j;
                    i8 = i;
                }
                spliceNullCommand = new SpliceScheduleCommand(arrayList3);
            }
        } else {
            long readUnsignedInt4 = parsableByteArray.readUnsignedInt();
            int i12 = readBits2 - 4;
            byte[] bArr = new byte[i12];
            parsableByteArray.readBytes(bArr, 0, i12);
            spliceNullCommand = new PrivateCommand(readUnsignedInt4, bArr, readBits);
        }
        return spliceNullCommand == null ? new Metadata(new Metadata.Entry[0]) : new Metadata(spliceNullCommand);
    }
}
