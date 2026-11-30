package androidx.media3.exoplayer.source;

import android.media.MediaCodec;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.CryptoInfo;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.upstream.Allocation;
import androidx.media3.exoplayer.upstream.DefaultAllocator;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.mp4.BoxParser;
import com.google.android.gms.internal.auth.zzdt;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class SampleDataQueue {
    public final int allocationLength;
    public final DefaultAllocator allocator;
    public BoxParser.EsdsData firstAllocationNode;
    public BoxParser.EsdsData readAllocationNode;
    public final ParsableByteArray scratch;
    public long totalBytesWritten;
    public BoxParser.EsdsData writeAllocationNode;

    public SampleDataQueue(DefaultAllocator defaultAllocator) {
        this.allocator = defaultAllocator;
        int i = defaultAllocator.individualAllocationSize;
        this.allocationLength = i;
        this.scratch = new ParsableByteArray(32);
        BoxParser.EsdsData esdsData = new BoxParser.EsdsData(0L, i);
        this.firstAllocationNode = esdsData;
        this.readAllocationNode = esdsData;
        this.writeAllocationNode = esdsData;
    }

    public static BoxParser.EsdsData readData(BoxParser.EsdsData esdsData, long j, ByteBuffer byteBuffer, int i) {
        while (j >= esdsData.peakBitrate) {
            esdsData = (BoxParser.EsdsData) esdsData.initializationData;
        }
        while (i > 0) {
            int min = Math.min(i, (int) (esdsData.peakBitrate - j));
            Allocation allocation = (Allocation) esdsData.mimeType;
            byteBuffer.put(allocation.data, ((int) (j - esdsData.bitrate)) + allocation.offset, min);
            i -= min;
            j += min;
            if (j == esdsData.peakBitrate) {
                esdsData = (BoxParser.EsdsData) esdsData.initializationData;
            }
        }
        return esdsData;
    }

    public static BoxParser.EsdsData readSampleData(BoxParser.EsdsData esdsData, DecoderInputBuffer decoderInputBuffer, zzdt zzdtVar, ParsableByteArray parsableByteArray) {
        int i;
        if (decoderInputBuffer.getFlag(1073741824)) {
            long j = zzdtVar.zzb;
            parsableByteArray.reset(1);
            BoxParser.EsdsData readData = readData(esdsData, j, parsableByteArray.data, 1);
            long j2 = j + 1;
            byte b = parsableByteArray.data[0];
            boolean z = (b & 128) != 0;
            int i2 = b & Byte.MAX_VALUE;
            CryptoInfo cryptoInfo = decoderInputBuffer.cryptoInfo;
            byte[] bArr = cryptoInfo.iv;
            if (bArr == null) {
                cryptoInfo.iv = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            esdsData = readData(readData, j2, cryptoInfo.iv, i2);
            long j3 = j2 + i2;
            if (z) {
                parsableByteArray.reset(2);
                esdsData = readData(esdsData, j3, parsableByteArray.data, 2);
                j3 += 2;
                i = parsableByteArray.readUnsignedShort();
            } else {
                i = 1;
            }
            int[] iArr = cryptoInfo.numBytesOfClearData;
            if (iArr == null || iArr.length < i) {
                iArr = new int[i];
            }
            int[] iArr2 = cryptoInfo.numBytesOfEncryptedData;
            if (iArr2 == null || iArr2.length < i) {
                iArr2 = new int[i];
            }
            if (z) {
                int i3 = i * 6;
                parsableByteArray.reset(i3);
                esdsData = readData(esdsData, j3, parsableByteArray.data, i3);
                j3 += i3;
                parsableByteArray.setPosition(0);
                for (int i4 = 0; i4 < i; i4++) {
                    iArr[i4] = parsableByteArray.readUnsignedShort();
                    iArr2[i4] = parsableByteArray.readUnsignedIntToInt();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = zzdtVar.zza - ((int) (j3 - zzdtVar.zzb));
            }
            TrackOutput.CryptoData cryptoData = (TrackOutput.CryptoData) zzdtVar.zzc;
            int i5 = Util.SDK_INT;
            byte[] bArr2 = cryptoData.encryptionKey;
            byte[] bArr3 = cryptoInfo.iv;
            cryptoInfo.numSubSamples = i;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            int i6 = cryptoData.cryptoMode;
            cryptoInfo.mode = i6;
            int i7 = cryptoData.encryptedBlocks;
            cryptoInfo.encryptedBlocks = i7;
            int i8 = cryptoData.clearBlocks;
            cryptoInfo.clearBlocks = i8;
            MediaCodec.CryptoInfo cryptoInfo2 = cryptoInfo.frameworkCryptoInfo;
            cryptoInfo2.numSubSamples = i;
            cryptoInfo2.numBytesOfClearData = iArr;
            cryptoInfo2.numBytesOfEncryptedData = iArr2;
            cryptoInfo2.key = bArr2;
            cryptoInfo2.iv = bArr3;
            cryptoInfo2.mode = i6;
            if (Util.SDK_INT >= 24) {
                LoaderManagerImpl loaderManagerImpl = cryptoInfo.patternHolder;
                loaderManagerImpl.getClass();
                MediaCodec.CryptoInfo.Pattern pattern = (MediaCodec.CryptoInfo.Pattern) loaderManagerImpl.mLoaderViewModel;
                pattern.set(i7, i8);
                ((MediaCodec.CryptoInfo) loaderManagerImpl.mLifecycleOwner).setPattern(pattern);
            }
            long j4 = zzdtVar.zzb;
            int i9 = (int) (j3 - j4);
            zzdtVar.zzb = j4 + i9;
            zzdtVar.zza -= i9;
        }
        if (!decoderInputBuffer.getFlag(268435456)) {
            decoderInputBuffer.ensureSpaceForWrite(zzdtVar.zza);
            return readData(esdsData, zzdtVar.zzb, decoderInputBuffer.data, zzdtVar.zza);
        }
        parsableByteArray.reset(4);
        BoxParser.EsdsData readData2 = readData(esdsData, zzdtVar.zzb, parsableByteArray.data, 4);
        int readUnsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
        zzdtVar.zzb += 4;
        zzdtVar.zza -= 4;
        decoderInputBuffer.ensureSpaceForWrite(readUnsignedIntToInt);
        BoxParser.EsdsData readData3 = readData(readData2, zzdtVar.zzb, decoderInputBuffer.data, readUnsignedIntToInt);
        zzdtVar.zzb += readUnsignedIntToInt;
        int i10 = zzdtVar.zza - readUnsignedIntToInt;
        zzdtVar.zza = i10;
        ByteBuffer byteBuffer = decoderInputBuffer.supplementalData;
        if (byteBuffer == null || byteBuffer.capacity() < i10) {
            decoderInputBuffer.supplementalData = ByteBuffer.allocate(i10);
        } else {
            decoderInputBuffer.supplementalData.clear();
        }
        return readData(readData3, zzdtVar.zzb, decoderInputBuffer.supplementalData, zzdtVar.zza);
    }

    public final void discardDownstreamTo(long j) {
        BoxParser.EsdsData esdsData;
        if (j == -1) {
            return;
        }
        while (true) {
            esdsData = this.firstAllocationNode;
            if (j < esdsData.peakBitrate) {
                break;
            }
            DefaultAllocator defaultAllocator = this.allocator;
            Allocation allocation = (Allocation) esdsData.mimeType;
            synchronized (defaultAllocator) {
                Allocation[] allocationArr = defaultAllocator.availableAllocations;
                int i = defaultAllocator.availableCount;
                defaultAllocator.availableCount = i + 1;
                allocationArr[i] = allocation;
                defaultAllocator.allocatedCount--;
                defaultAllocator.notifyAll();
            }
            BoxParser.EsdsData esdsData2 = this.firstAllocationNode;
            esdsData2.mimeType = null;
            BoxParser.EsdsData esdsData3 = (BoxParser.EsdsData) esdsData2.initializationData;
            esdsData2.initializationData = null;
            this.firstAllocationNode = esdsData3;
        }
        if (this.readAllocationNode.bitrate < esdsData.bitrate) {
            this.readAllocationNode = esdsData;
        }
    }

    public final int preAppend(int i) {
        Allocation allocation;
        BoxParser.EsdsData esdsData = this.writeAllocationNode;
        if (((Allocation) esdsData.mimeType) == null) {
            DefaultAllocator defaultAllocator = this.allocator;
            synchronized (defaultAllocator) {
                try {
                    int i2 = defaultAllocator.allocatedCount + 1;
                    defaultAllocator.allocatedCount = i2;
                    int i3 = defaultAllocator.availableCount;
                    if (i3 > 0) {
                        Allocation[] allocationArr = defaultAllocator.availableAllocations;
                        int i4 = i3 - 1;
                        defaultAllocator.availableCount = i4;
                        allocation = allocationArr[i4];
                        allocation.getClass();
                        defaultAllocator.availableAllocations[defaultAllocator.availableCount] = null;
                    } else {
                        Allocation allocation2 = new Allocation(0, new byte[defaultAllocator.individualAllocationSize]);
                        Allocation[] allocationArr2 = defaultAllocator.availableAllocations;
                        if (i2 > allocationArr2.length) {
                            defaultAllocator.availableAllocations = (Allocation[]) Arrays.copyOf(allocationArr2, allocationArr2.length * 2);
                        }
                        allocation = allocation2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            BoxParser.EsdsData esdsData2 = new BoxParser.EsdsData(this.writeAllocationNode.peakBitrate, this.allocationLength);
            esdsData.mimeType = allocation;
            esdsData.initializationData = esdsData2;
        }
        return Math.min(i, (int) (this.writeAllocationNode.peakBitrate - this.totalBytesWritten));
    }

    public static BoxParser.EsdsData readData(BoxParser.EsdsData esdsData, long j, byte[] bArr, int i) {
        while (j >= esdsData.peakBitrate) {
            esdsData = (BoxParser.EsdsData) esdsData.initializationData;
        }
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (esdsData.peakBitrate - j));
            Allocation allocation = (Allocation) esdsData.mimeType;
            System.arraycopy(allocation.data, ((int) (j - esdsData.bitrate)) + allocation.offset, bArr, i - i2, min);
            i2 -= min;
            j += min;
            if (j == esdsData.peakBitrate) {
                esdsData = (BoxParser.EsdsData) esdsData.initializationData;
            }
        }
        return esdsData;
    }
}
