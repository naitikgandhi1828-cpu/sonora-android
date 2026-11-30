package androidx.media3.extractor.ts;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.ts.TsPayloadReader;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class Id3Reader implements ElementaryStreamReader {
    public final /* synthetic */ int $r8$classId;
    public final Object id3Header;
    public Object output;
    public int sampleBytesRead;
    public int sampleSize;
    public long sampleTimeUs;
    public boolean writingSample;

    public Id3Reader(List list) {
        this.$r8$classId = 1;
        this.id3Header = list;
        this.output = new TrackOutput[list.size()];
        this.sampleTimeUs = -9223372036854775807L;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void consume(ParsableByteArray parsableByteArray) {
        boolean z;
        boolean z2;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Log.checkStateNotNull((TrackOutput) this.output);
                if (this.writingSample) {
                    int bytesLeft = parsableByteArray.bytesLeft();
                    int i = this.sampleBytesRead;
                    if (i < 10) {
                        int min = Math.min(bytesLeft, 10 - i);
                        byte[] bArr = parsableByteArray.data;
                        int i2 = parsableByteArray.position;
                        ParsableByteArray parsableByteArray2 = (ParsableByteArray) this.id3Header;
                        System.arraycopy(bArr, i2, parsableByteArray2.data, this.sampleBytesRead, min);
                        if (this.sampleBytesRead + min == 10) {
                            parsableByteArray2.setPosition(0);
                            if (73 != parsableByteArray2.readUnsignedByte() || 68 != parsableByteArray2.readUnsignedByte() || 51 != parsableByteArray2.readUnsignedByte()) {
                                Log.w("Id3Reader", "Discarding invalid ID3 tag");
                                this.writingSample = false;
                                break;
                            } else {
                                parsableByteArray2.skipBytes(3);
                                this.sampleSize = parsableByteArray2.readSynchSafeInt() + 10;
                            }
                        }
                    }
                    int min2 = Math.min(bytesLeft, this.sampleSize - this.sampleBytesRead);
                    ((TrackOutput) this.output).sampleData(parsableByteArray, min2, 0);
                    this.sampleBytesRead += min2;
                    break;
                }
                break;
            default:
                if (this.writingSample) {
                    if (this.sampleSize == 2) {
                        if (parsableByteArray.bytesLeft() == 0) {
                            z2 = false;
                        } else {
                            if (parsableByteArray.readUnsignedByte() != 32) {
                                this.writingSample = false;
                            }
                            this.sampleSize--;
                            z2 = this.writingSample;
                        }
                        if (!z2) {
                        }
                    }
                    if (this.sampleSize == 1) {
                        if (parsableByteArray.bytesLeft() == 0) {
                            z = false;
                        } else {
                            if (parsableByteArray.readUnsignedByte() != 0) {
                                this.writingSample = false;
                            }
                            this.sampleSize--;
                            z = this.writingSample;
                        }
                        if (!z) {
                        }
                    }
                    int i3 = parsableByteArray.position;
                    int bytesLeft2 = parsableByteArray.bytesLeft();
                    for (TrackOutput trackOutput : (TrackOutput[]) this.output) {
                        parsableByteArray.setPosition(i3);
                        trackOutput.sampleData(parsableByteArray, bytesLeft2, 0);
                    }
                    this.sampleBytesRead += bytesLeft2;
                    break;
                }
                break;
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void createTracks(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                trackIdGenerator.generateNewId();
                trackIdGenerator.maybeThrowUninitializedError();
                TrackOutput track = extractorOutput.track(trackIdGenerator.trackId, 5);
                this.output = track;
                Format.Builder builder = new Format.Builder();
                trackIdGenerator.maybeThrowUninitializedError();
                builder.id = trackIdGenerator.formatId;
                builder.sampleMimeType = MimeTypes.normalizeMimeType("application/id3");
                track.format(new Format(builder));
                break;
            default:
                int i = 0;
                while (true) {
                    TrackOutput[] trackOutputArr = (TrackOutput[]) this.output;
                    if (i >= trackOutputArr.length) {
                        break;
                    } else {
                        TsPayloadReader.DvbSubtitleInfo dvbSubtitleInfo = (TsPayloadReader.DvbSubtitleInfo) ((List) this.id3Header).get(i);
                        trackIdGenerator.generateNewId();
                        trackIdGenerator.maybeThrowUninitializedError();
                        TrackOutput track2 = extractorOutput.track(trackIdGenerator.trackId, 3);
                        Format.Builder builder2 = new Format.Builder();
                        trackIdGenerator.maybeThrowUninitializedError();
                        builder2.id = trackIdGenerator.formatId;
                        builder2.sampleMimeType = MimeTypes.normalizeMimeType("application/dvbsubs");
                        builder2.initializationData = Collections.singletonList(dvbSubtitleInfo.initializationData);
                        builder2.language = dvbSubtitleInfo.language;
                        track2.format(new Format(builder2));
                        trackOutputArr[i] = track2;
                        i++;
                    }
                }
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void packetFinished(boolean z) {
        int i;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Log.checkStateNotNull((TrackOutput) this.output);
                if (this.writingSample && (i = this.sampleSize) != 0 && this.sampleBytesRead == i) {
                    Log.checkState(this.sampleTimeUs != -9223372036854775807L);
                    ((TrackOutput) this.output).sampleMetadata(this.sampleTimeUs, 1, this.sampleSize, 0, null);
                    this.writingSample = false;
                    break;
                }
                break;
            default:
                if (this.writingSample) {
                    Log.checkState(this.sampleTimeUs != -9223372036854775807L);
                    for (TrackOutput trackOutput : (TrackOutput[]) this.output) {
                        trackOutput.sampleMetadata(this.sampleTimeUs, 1, this.sampleBytesRead, 0, null);
                    }
                    this.writingSample = false;
                    break;
                }
                break;
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void packetStarted(long j, int i) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                if ((i & 4) != 0) {
                    this.writingSample = true;
                    this.sampleTimeUs = j;
                    this.sampleSize = 0;
                    this.sampleBytesRead = 0;
                    break;
                }
                break;
            default:
                if ((i & 4) != 0) {
                    this.writingSample = true;
                    this.sampleTimeUs = j;
                    this.sampleBytesRead = 0;
                    this.sampleSize = 2;
                    break;
                }
                break;
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void seek() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.writingSample = false;
                this.sampleTimeUs = -9223372036854775807L;
                break;
            default:
                this.writingSample = false;
                this.sampleTimeUs = -9223372036854775807L;
                break;
        }
    }

    public Id3Reader() {
        this.$r8$classId = 0;
        this.id3Header = new ParsableByteArray(10);
        this.sampleTimeUs = -9223372036854775807L;
    }
}
