package androidx.media3.extractor.ogg;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.DefaultExtractorInput;
import java.io.EOFException;

/* loaded from: classes.dex */
public final class OggPageHeader {
    public int bodySize;
    public long granulePosition;
    public int headerSize;
    public int pageSegmentCount;
    public int type;
    public final int[] laces = new int[255];
    public final ParsableByteArray scratch = new ParsableByteArray(255);

    public final boolean populate(DefaultExtractorInput defaultExtractorInput, boolean z) {
        boolean z2;
        boolean z3;
        this.type = 0;
        this.granulePosition = 0L;
        this.pageSegmentCount = 0;
        this.headerSize = 0;
        this.bodySize = 0;
        ParsableByteArray parsableByteArray = this.scratch;
        parsableByteArray.reset(27);
        try {
            z2 = defaultExtractorInput.peekFully(parsableByteArray.data, 0, 27, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            z2 = false;
        }
        if (!z2 || parsableByteArray.readUnsignedInt() != 1332176723) {
            return false;
        }
        if (parsableByteArray.readUnsignedByte() != 0) {
            if (z) {
                return false;
            }
            throw ParserException.createForUnsupportedContainerFeature("unsupported bit stream revision");
        }
        this.type = parsableByteArray.readUnsignedByte();
        this.granulePosition = parsableByteArray.readLittleEndianLong();
        parsableByteArray.readLittleEndianUnsignedInt();
        parsableByteArray.readLittleEndianUnsignedInt();
        parsableByteArray.readLittleEndianUnsignedInt();
        int readUnsignedByte = parsableByteArray.readUnsignedByte();
        this.pageSegmentCount = readUnsignedByte;
        this.headerSize = readUnsignedByte + 27;
        parsableByteArray.reset(readUnsignedByte);
        try {
            z3 = defaultExtractorInput.peekFully(parsableByteArray.data, 0, this.pageSegmentCount, z);
        } catch (EOFException e2) {
            if (!z) {
                throw e2;
            }
            z3 = false;
        }
        if (!z3) {
            return false;
        }
        for (int i = 0; i < this.pageSegmentCount; i++) {
            int readUnsignedByte2 = parsableByteArray.readUnsignedByte();
            this.laces[i] = readUnsignedByte2;
            this.bodySize += readUnsignedByte2;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0046, code lost:
    
        if (r10 == (-1)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004c, code lost:
    
        if (r9.position >= r10) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0056, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (r9.skip(1) == (-1)) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean skipToNextPage(DefaultExtractorInput defaultExtractorInput, long j) {
        boolean z;
        Log.checkArgument(defaultExtractorInput.position == defaultExtractorInput.getPeekPosition());
        ParsableByteArray parsableByteArray = this.scratch;
        parsableByteArray.reset(4);
        while (true) {
            if (j != -1 && defaultExtractorInput.position + 4 >= j) {
                break;
            }
            try {
                z = defaultExtractorInput.peekFully(parsableByteArray.data, 0, 4, true);
            } catch (EOFException unused) {
                z = false;
            }
            if (!z) {
                break;
            }
            parsableByteArray.setPosition(0);
            if (parsableByteArray.readUnsignedInt() == 1332176723) {
                defaultExtractorInput.peekBufferPosition = 0;
                return true;
            }
            defaultExtractorInput.skipFully(1);
        }
    }
}
