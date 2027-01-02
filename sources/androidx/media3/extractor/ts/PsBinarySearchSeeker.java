package androidx.media3.extractor.ts;

import androidx.media3.common.util.Log;
import androidx.media3.extractor.BinarySearchSeeker$BinarySearchSeekMap;
import androidx.media3.extractor.BinarySearchSeeker$SeekOperationParams;
import androidx.media3.extractor.BinarySearchSeeker$SeekTimestampConverter;
import androidx.media3.extractor.BinarySearchSeeker$TimestampSearchResult;
import androidx.media3.extractor.BinarySearchSeeker$TimestampSeeker;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.PositionHolder;

/* loaded from: classes.dex */
public final class PsBinarySearchSeeker {
    public final int minimumSearchRange;
    public final BinarySearchSeeker$BinarySearchSeekMap seekMap;
    public BinarySearchSeeker$SeekOperationParams seekOperationParams;
    public final BinarySearchSeeker$TimestampSeeker timestampSeeker;

    public PsBinarySearchSeeker(BinarySearchSeeker$SeekTimestampConverter binarySearchSeeker$SeekTimestampConverter, BinarySearchSeeker$TimestampSeeker binarySearchSeeker$TimestampSeeker, long j, long j2, long j3, long j4, long j5, int i) {
        this.timestampSeeker = binarySearchSeeker$TimestampSeeker;
        this.minimumSearchRange = i;
        this.seekMap = new BinarySearchSeeker$BinarySearchSeekMap(binarySearchSeeker$SeekTimestampConverter, j, j2, j3, j4, j5);
    }

    public static int access$100(int i, byte[] bArr) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    public static int seekToPosition(DefaultExtractorInput defaultExtractorInput, long j, PositionHolder positionHolder) {
        if (j == defaultExtractorInput.position) {
            return 0;
        }
        positionHolder.position = j;
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00d1, code lost:
    
        return seekToPosition(r28, r8, r29);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int handlePendingSeek(DefaultExtractorInput defaultExtractorInput, PositionHolder positionHolder) {
        while (true) {
            BinarySearchSeeker$SeekOperationParams binarySearchSeeker$SeekOperationParams = this.seekOperationParams;
            Log.checkStateNotNull(binarySearchSeeker$SeekOperationParams);
            long j = binarySearchSeeker$SeekOperationParams.floorBytePosition;
            long j2 = binarySearchSeeker$SeekOperationParams.ceilingBytePosition;
            long j3 = binarySearchSeeker$SeekOperationParams.nextSearchBytePosition;
            long j4 = j2 - j;
            long j5 = this.minimumSearchRange;
            BinarySearchSeeker$TimestampSeeker binarySearchSeeker$TimestampSeeker = this.timestampSeeker;
            if (j4 <= j5) {
                this.seekOperationParams = null;
                binarySearchSeeker$TimestampSeeker.onSeekFinished();
                return seekToPosition(defaultExtractorInput, j, positionHolder);
            }
            long j6 = j3 - defaultExtractorInput.position;
            if (j6 < 0 || j6 > 262144) {
                break;
            }
            defaultExtractorInput.skipFully((int) j6);
            defaultExtractorInput.peekBufferPosition = 0;
            BinarySearchSeeker$TimestampSearchResult searchForTimestamp = binarySearchSeeker$TimestampSeeker.searchForTimestamp(defaultExtractorInput, binarySearchSeeker$SeekOperationParams.targetTimePosition);
            int i = searchForTimestamp.type;
            if (i == -3) {
                this.seekOperationParams = null;
                binarySearchSeeker$TimestampSeeker.onSeekFinished();
                return seekToPosition(defaultExtractorInput, j3, positionHolder);
            }
            long j7 = searchForTimestamp.timestampToUpdate;
            long j8 = searchForTimestamp.bytePositionToUpdate;
            if (i == -2) {
                binarySearchSeeker$SeekOperationParams.floorTimePosition = j7;
                binarySearchSeeker$SeekOperationParams.floorBytePosition = j8;
                binarySearchSeeker$SeekOperationParams.nextSearchBytePosition = BinarySearchSeeker$SeekOperationParams.calculateNextSearchBytePosition(binarySearchSeeker$SeekOperationParams.targetTimePosition, j7, binarySearchSeeker$SeekOperationParams.ceilingTimePosition, j8, binarySearchSeeker$SeekOperationParams.ceilingBytePosition, binarySearchSeeker$SeekOperationParams.approxBytesPerFrame);
            } else {
                if (i != -1) {
                    if (i != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    long j9 = j8 - defaultExtractorInput.position;
                    if (j9 >= 0 && j9 <= 262144) {
                        defaultExtractorInput.skipFully((int) j9);
                    }
                    this.seekOperationParams = null;
                    binarySearchSeeker$TimestampSeeker.onSeekFinished();
                    return seekToPosition(defaultExtractorInput, j8, positionHolder);
                }
                binarySearchSeeker$SeekOperationParams.ceilingTimePosition = j7;
                binarySearchSeeker$SeekOperationParams.ceilingBytePosition = j8;
                binarySearchSeeker$SeekOperationParams.nextSearchBytePosition = BinarySearchSeeker$SeekOperationParams.calculateNextSearchBytePosition(binarySearchSeeker$SeekOperationParams.targetTimePosition, binarySearchSeeker$SeekOperationParams.floorTimePosition, j7, binarySearchSeeker$SeekOperationParams.floorBytePosition, j8, binarySearchSeeker$SeekOperationParams.approxBytesPerFrame);
            }
        }
    }

    public final void setSeekTargetUs(long j) {
        BinarySearchSeeker$SeekOperationParams binarySearchSeeker$SeekOperationParams = this.seekOperationParams;
        if (binarySearchSeeker$SeekOperationParams == null || binarySearchSeeker$SeekOperationParams.seekTimeUs != j) {
            BinarySearchSeeker$BinarySearchSeekMap binarySearchSeeker$BinarySearchSeekMap = this.seekMap;
            this.seekOperationParams = new BinarySearchSeeker$SeekOperationParams(j, binarySearchSeeker$BinarySearchSeekMap.seekTimestampConverter.timeUsToTargetTime(j), binarySearchSeeker$BinarySearchSeekMap.ceilingTimePosition, binarySearchSeeker$BinarySearchSeekMap.floorBytePosition, binarySearchSeeker$BinarySearchSeekMap.ceilingBytePosition, binarySearchSeeker$BinarySearchSeekMap.approxBytesPerFrame);
        }
    }
}
