package okhttp3;

import android.graphics.Paint;
import android.graphics.Shader;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.ui.graphics.AndroidPaint_androidKt$WhenMappings;
import androidx.compose.ui.graphics.AndroidPathEffect;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.WrapperVerificationHelperMethods;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.MpegAudioUtil$Header;
import androidx.media3.extractor.VorbisBitArray;
import androidx.media3.extractor.VorbisUtil$Mode;
import androidx.media3.extractor.ts.Ac3Reader;
import androidx.media3.extractor.ts.AdtsReader;
import androidx.media3.extractor.ts.DtsReader;
import androidx.media3.extractor.ts.H262Reader;
import androidx.media3.extractor.ts.H263Reader;
import androidx.media3.extractor.ts.H264Reader;
import androidx.media3.extractor.ts.H265Reader;
import androidx.media3.extractor.ts.Id3Reader;
import androidx.media3.extractor.ts.LatmReader;
import androidx.media3.extractor.ts.MpegAudioReader;
import androidx.media3.extractor.ts.MpeghReader;
import androidx.media3.extractor.ts.PesReader;
import androidx.media3.extractor.ts.SectionPayloadReader;
import androidx.media3.extractor.ts.SectionReader;
import androidx.media3.extractor.ts.TsExtractor;
import androidx.media3.extractor.ts.TsPayloadReader;
import coil.ImageLoader$Builder;
import coil.memory.RealStrongMemoryCache;
import com.google.common.base.Splitter;
import java.io.InterruptedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.CharMappings;
import kotlinx.serialization.json.internal.WriteModeKt;
import okhttp3.internal.Util;
import okhttp3.internal.Util$$ExternalSyntheticLambda1;
import okhttp3.internal.connection.RealCall;

/* loaded from: classes.dex */
public class Dispatcher implements SectionPayloadReader {
    public final /* synthetic */ int $r8$classId;
    public Object executorServiceOrNull;
    public int maxRequestsPerHost;
    public Object readyAsyncCalls;
    public Object runningAsyncCalls;
    public Object runningSyncCalls;

    public Dispatcher() {
        this.$r8$classId = 0;
        this.maxRequestsPerHost = 5;
        this.readyAsyncCalls = new ArrayDeque();
        this.runningAsyncCalls = new ArrayDeque();
        this.runningSyncCalls = new ArrayDeque();
    }

    public static /* synthetic */ void fail$default(Dispatcher dispatcher, String str, int i, String str2, int i2) {
        if ((i2 & 2) != 0) {
            i = dispatcher.maxRequestsPerHost;
        }
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        dispatcher.fail(i, str, str2);
        throw null;
    }

    public int appendHex(CharSequence charSequence, int i) {
        int i2 = i + 4;
        if (i2 < charSequence.length()) {
            ((StringBuilder) this.runningAsyncCalls).append((char) (fromHexChar(charSequence, i + 3) + (fromHexChar(charSequence, i) << 12) + (fromHexChar(charSequence, i + 1) << 8) + (fromHexChar(charSequence, i + 2) << 4)));
            return i2;
        }
        this.maxRequestsPerHost = i;
        if (i2 < charSequence.length()) {
            return appendHex(charSequence, this.maxRequestsPerHost);
        }
        fail$default(this, "Unexpected EOF during unicode escape", 0, null, 6);
        throw null;
    }

    public boolean canConsumeValue() {
        int i = this.maxRequestsPerHost;
        if (i == -1) {
            return false;
        }
        while (true) {
            String str = (String) this.runningSyncCalls;
            if (i >= str.length()) {
                this.maxRequestsPerHost = i;
                return false;
            }
            char charAt = str.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                this.maxRequestsPerHost = i;
                return (charAt == ',' || charAt == ':' || charAt == ']' || charAt == '}') ? false : true;
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01d0  */
    /* JADX WARN: Type inference failed for: r0v18, types: [androidx.media3.extractor.ts.SectionReader] */
    /* JADX WARN: Type inference failed for: r0v25, types: [androidx.media3.extractor.ts.SectionReader] */
    @Override // androidx.media3.extractor.ts.SectionPayloadReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void consume(ParsableByteArray parsableByteArray) {
        TimestampAdjuster timestampAdjuster;
        int i;
        char c;
        int i2;
        PesReader pesReader;
        String str;
        PesReader pesReader2;
        TimestampAdjuster timestampAdjuster2;
        int i3;
        if (parsableByteArray.readUnsignedByte() != 2) {
            return;
        }
        TsExtractor tsExtractor = (TsExtractor) this.runningSyncCalls;
        tsExtractor.getClass();
        int i4 = 0;
        TimestampAdjuster timestampAdjuster3 = (TimestampAdjuster) tsExtractor.timestampAdjusters.get(0);
        if ((parsableByteArray.readUnsignedByte() & 128) == 0) {
            return;
        }
        parsableByteArray.skipBytes(1);
        int readUnsignedShort = parsableByteArray.readUnsignedShort();
        int i5 = 3;
        parsableByteArray.skipBytes(3);
        VorbisBitArray vorbisBitArray = (VorbisBitArray) this.executorServiceOrNull;
        parsableByteArray.readBytes(vorbisBitArray.data, 0, 2);
        vorbisBitArray.setPosition(0);
        vorbisBitArray.skipBits(3);
        int i6 = 13;
        tsExtractor.pcrPid = vorbisBitArray.readBits(13);
        parsableByteArray.readBytes(vorbisBitArray.data, 0, 2);
        vorbisBitArray.setPosition(0);
        int i7 = 4;
        vorbisBitArray.skipBits(4);
        parsableByteArray.skipBytes(vorbisBitArray.readBits(12));
        SparseArray sparseArray = (SparseArray) this.readyAsyncCalls;
        sparseArray.clear();
        SparseIntArray sparseIntArray = (SparseIntArray) this.runningAsyncCalls;
        sparseIntArray.clear();
        int bytesLeft = parsableByteArray.bytesLeft();
        while (true) {
            SparseBooleanArray sparseBooleanArray = tsExtractor.trackIds;
            if (bytesLeft > 0) {
                parsableByteArray.readBytes(vorbisBitArray.data, i4, 5);
                vorbisBitArray.setPosition(i4);
                int readBits = vorbisBitArray.readBits(8);
                vorbisBitArray.skipBits(i5);
                int readBits2 = vorbisBitArray.readBits(i6);
                vorbisBitArray.skipBits(i7);
                int readBits3 = vorbisBitArray.readBits(12);
                int i8 = parsableByteArray.position;
                int i9 = i8 + readBits3;
                int i10 = -1;
                ArrayList arrayList = null;
                String str2 = null;
                int i11 = 0;
                while (parsableByteArray.position < i9) {
                    int readUnsignedByte = parsableByteArray.readUnsignedByte();
                    int readUnsignedByte2 = parsableByteArray.position + parsableByteArray.readUnsignedByte();
                    if (readUnsignedByte2 > i9) {
                        TimestampAdjuster timestampAdjuster4 = timestampAdjuster3;
                        int i12 = readUnsignedShort;
                        VorbisBitArray vorbisBitArray2 = vorbisBitArray;
                        parsableByteArray.setPosition(i9);
                        Splitter splitter = new Splitter(i10, str2, i11, arrayList, Arrays.copyOfRange(parsableByteArray.data, i8, i9));
                        if (readBits != 6 || readBits == 5) {
                            readBits = i10;
                        }
                        bytesLeft -= readBits3 + 5;
                        if (sparseBooleanArray.get(readBits2)) {
                            ViewModelProvider viewModelProvider = tsExtractor.payloadReaderFactory;
                            c = 2;
                            i5 = 3;
                            if (readBits != 2) {
                                if (readBits != 3) {
                                    i2 = 4;
                                    if (readBits != 4) {
                                        if (readBits != 21) {
                                            if (readBits == 27) {
                                                pesReader = new PesReader(new H264Reader(new ImageLoader$Builder(viewModelProvider.getClosedCaptionFormats(splitter)), false, false));
                                            } else if (readBits == 36) {
                                                pesReader = new PesReader(new H265Reader(new ImageLoader$Builder(viewModelProvider.getClosedCaptionFormats(splitter))));
                                            } else if (readBits == 45) {
                                                pesReader2 = new PesReader(new MpeghReader());
                                            } else if (readBits == 89) {
                                                pesReader = new PesReader(new Id3Reader((List) splitter.trimmer));
                                            } else if (readBits == 172) {
                                                pesReader = new PesReader(new Ac3Reader(splitter.getRoleFlags(), 1, str2));
                                            } else if (readBits != 257) {
                                                if (readBits != 138) {
                                                    if (readBits != 139) {
                                                        switch (readBits) {
                                                            case OffsetKt.Horizontal /* 15 */:
                                                                pesReader = new PesReader(new AdtsReader(splitter.getRoleFlags(), str2, false));
                                                                break;
                                                            case 16:
                                                                pesReader = new PesReader(new H263Reader(new RealStrongMemoryCache(viewModelProvider.getClosedCaptionFormats(splitter))));
                                                                break;
                                                            case 17:
                                                                pesReader = new PesReader(new LatmReader(str2, splitter.getRoleFlags()));
                                                                break;
                                                            default:
                                                                switch (readBits) {
                                                                    case 128:
                                                                        break;
                                                                    case 129:
                                                                        pesReader = new PesReader(new Ac3Reader(splitter.getRoleFlags(), 0, str2));
                                                                        break;
                                                                    case 130:
                                                                        pesReader = null;
                                                                        break;
                                                                    default:
                                                                        switch (readBits) {
                                                                            case 134:
                                                                                pesReader2 = new SectionReader(new ImageLoader$Builder("application/x-scte35"));
                                                                                break;
                                                                        }
                                                                }
                                                        }
                                                    } else {
                                                        pesReader = new PesReader(new DtsReader(splitter.getRoleFlags(), 5408, str2));
                                                    }
                                                }
                                                pesReader = new PesReader(new DtsReader(splitter.getRoleFlags(), 4096, str2));
                                            } else {
                                                pesReader2 = new SectionReader(new ImageLoader$Builder("application/vnd.dvb.ait"));
                                            }
                                            sparseIntArray.put(readBits2, readBits2);
                                            sparseArray.put(readBits2, pesReader);
                                        } else {
                                            pesReader2 = new PesReader(new Id3Reader());
                                        }
                                        pesReader = pesReader2;
                                        sparseIntArray.put(readBits2, readBits2);
                                        sparseArray.put(readBits2, pesReader);
                                    } else {
                                        str = str2;
                                    }
                                } else {
                                    str = str2;
                                    i2 = 4;
                                }
                                pesReader = new PesReader(new MpegAudioReader(str, splitter.getRoleFlags()));
                                sparseIntArray.put(readBits2, readBits2);
                                sparseArray.put(readBits2, pesReader);
                            } else {
                                i2 = 4;
                            }
                            pesReader = new PesReader(new H262Reader(new RealStrongMemoryCache(viewModelProvider.getClosedCaptionFormats(splitter))));
                            sparseIntArray.put(readBits2, readBits2);
                            sparseArray.put(readBits2, pesReader);
                        } else {
                            c = 2;
                            i5 = 3;
                            i2 = 4;
                        }
                        i7 = i2;
                        vorbisBitArray = vorbisBitArray2;
                        timestampAdjuster3 = timestampAdjuster4;
                        readUnsignedShort = i12;
                        i4 = 0;
                        i6 = 13;
                    } else {
                        VorbisBitArray vorbisBitArray3 = vorbisBitArray;
                        if (readUnsignedByte == 5) {
                            long readUnsignedInt = parsableByteArray.readUnsignedInt();
                            if (readUnsignedInt == 1094921523) {
                                i10 = 129;
                            } else if (readUnsignedInt == 1161904947) {
                                i10 = 135;
                            } else {
                                if (readUnsignedInt != 1094921524) {
                                    if (readUnsignedInt == 1212503619) {
                                        i10 = 36;
                                    }
                                }
                                i10 = 172;
                            }
                            timestampAdjuster2 = timestampAdjuster3;
                            i3 = readUnsignedShort;
                            parsableByteArray.skipBytes(readUnsignedByte2 - parsableByteArray.position);
                            vorbisBitArray = vorbisBitArray3;
                            timestampAdjuster3 = timestampAdjuster2;
                            readUnsignedShort = i3;
                        } else {
                            if (readUnsignedByte == 106) {
                                timestampAdjuster2 = timestampAdjuster3;
                                i3 = readUnsignedShort;
                                i10 = 129;
                            } else if (readUnsignedByte == 122) {
                                timestampAdjuster2 = timestampAdjuster3;
                                i3 = readUnsignedShort;
                                i10 = 135;
                            } else if (readUnsignedByte == 127) {
                                int readUnsignedByte3 = parsableByteArray.readUnsignedByte();
                                if (readUnsignedByte3 != 21) {
                                    if (readUnsignedByte3 == 14) {
                                        i10 = 136;
                                    } else if (readUnsignedByte3 == 33) {
                                        i10 = 139;
                                    }
                                    timestampAdjuster2 = timestampAdjuster3;
                                    i3 = readUnsignedShort;
                                }
                                i10 = 172;
                                timestampAdjuster2 = timestampAdjuster3;
                                i3 = readUnsignedShort;
                            } else if (readUnsignedByte == 123) {
                                timestampAdjuster2 = timestampAdjuster3;
                                i3 = readUnsignedShort;
                                i10 = 138;
                            } else if (readUnsignedByte == 10) {
                                str2 = parsableByteArray.readString(3, StandardCharsets.UTF_8).trim();
                                timestampAdjuster2 = timestampAdjuster3;
                                i3 = readUnsignedShort;
                                i11 = parsableByteArray.readUnsignedByte();
                            } else if (readUnsignedByte == 89) {
                                ArrayList arrayList2 = new ArrayList();
                                while (parsableByteArray.position < readUnsignedByte2) {
                                    String trim = parsableByteArray.readString(3, StandardCharsets.UTF_8).trim();
                                    parsableByteArray.readUnsignedByte();
                                    TimestampAdjuster timestampAdjuster5 = timestampAdjuster3;
                                    byte[] bArr = new byte[4];
                                    parsableByteArray.readBytes(bArr, 0, 4);
                                    arrayList2.add(new TsPayloadReader.DvbSubtitleInfo(trim, bArr));
                                    timestampAdjuster3 = timestampAdjuster5;
                                    readUnsignedShort = readUnsignedShort;
                                }
                                timestampAdjuster2 = timestampAdjuster3;
                                i3 = readUnsignedShort;
                                arrayList = arrayList2;
                                i10 = 89;
                            } else {
                                timestampAdjuster2 = timestampAdjuster3;
                                i3 = readUnsignedShort;
                                if (readUnsignedByte == 111) {
                                    i10 = 257;
                                }
                            }
                            parsableByteArray.skipBytes(readUnsignedByte2 - parsableByteArray.position);
                            vorbisBitArray = vorbisBitArray3;
                            timestampAdjuster3 = timestampAdjuster2;
                            readUnsignedShort = i3;
                        }
                    }
                }
                TimestampAdjuster timestampAdjuster42 = timestampAdjuster3;
                int i122 = readUnsignedShort;
                VorbisBitArray vorbisBitArray22 = vorbisBitArray;
                parsableByteArray.setPosition(i9);
                Splitter splitter2 = new Splitter(i10, str2, i11, arrayList, Arrays.copyOfRange(parsableByteArray.data, i8, i9));
                if (readBits != 6) {
                }
                readBits = i10;
                bytesLeft -= readBits3 + 5;
                if (sparseBooleanArray.get(readBits2)) {
                }
                i7 = i2;
                vorbisBitArray = vorbisBitArray22;
                timestampAdjuster3 = timestampAdjuster42;
                readUnsignedShort = i122;
                i4 = 0;
                i6 = 13;
            } else {
                TimestampAdjuster timestampAdjuster6 = timestampAdjuster3;
                int i13 = readUnsignedShort;
                int size = sparseIntArray.size();
                int i14 = 0;
                while (true) {
                    SparseArray sparseArray2 = tsExtractor.tsPayloadReaders;
                    if (i14 >= size) {
                        sparseArray2.remove(this.maxRequestsPerHost);
                        tsExtractor.remainingPmts = 0;
                        tsExtractor.output.endTracks();
                        tsExtractor.tracksEnded = true;
                        return;
                    }
                    int keyAt = sparseIntArray.keyAt(i14);
                    int valueAt = sparseIntArray.valueAt(i14);
                    sparseBooleanArray.put(keyAt, true);
                    tsExtractor.trackPids.put(valueAt, true);
                    TsPayloadReader tsPayloadReader = (TsPayloadReader) sparseArray.valueAt(i14);
                    if (tsPayloadReader != null) {
                        ExtractorOutput extractorOutput = tsExtractor.output;
                        i = i13;
                        TsPayloadReader.TrackIdGenerator trackIdGenerator = new TsPayloadReader.TrackIdGenerator(i, keyAt, 8192);
                        timestampAdjuster = timestampAdjuster6;
                        tsPayloadReader.init(timestampAdjuster, extractorOutput, trackIdGenerator);
                        sparseArray2.put(valueAt, tsPayloadReader);
                    } else {
                        timestampAdjuster = timestampAdjuster6;
                        i = i13;
                    }
                    i14++;
                    timestampAdjuster6 = timestampAdjuster;
                    i13 = i;
                }
            }
        }
    }

    public void consumeBooleanLiteral(String str, int i) {
        String str2 = (String) this.runningSyncCalls;
        if (str2.length() - i < str.length()) {
            fail$default(this, "Unexpected end of boolean literal", 0, null, 6);
            throw null;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) != (str2.charAt(i + i2) | ' ')) {
                fail$default(this, "Expected valid boolean literal prefix, but had '" + consumeStringLenient() + '\'', 0, null, 6);
                throw null;
            }
        }
        this.maxRequestsPerHost = str.length() + i;
    }

    public String consumeKeyString() {
        consumeNextToken('\"');
        int i = this.maxRequestsPerHost;
        String str = (String) this.runningSyncCalls;
        int indexOf$default = StringsKt.indexOf$default((CharSequence) str, '\"', i, false, 4);
        if (indexOf$default == -1) {
            consumeStringLenient();
            fail$kotlinx_serialization_json((byte) 1, false);
            throw null;
        }
        int i2 = i;
        while (i2 < indexOf$default) {
            if (str.charAt(i2) == '\\') {
                int i3 = this.maxRequestsPerHost;
                char charAt = str.charAt(i2);
                boolean z = false;
                while (charAt != '\"') {
                    if (charAt == '\\') {
                        ((StringBuilder) this.runningAsyncCalls).append((CharSequence) str, i3, i2);
                        int prefetchOrEof = prefetchOrEof(i2 + 1);
                        if (prefetchOrEof == -1) {
                            fail$default(this, "Expected escape sequence to continue, got EOF", 0, null, 6);
                            throw null;
                        }
                        int i4 = prefetchOrEof + 1;
                        char charAt2 = str.charAt(prefetchOrEof);
                        if (charAt2 == 'u') {
                            i4 = appendHex(str, i4);
                        } else {
                            char c = charAt2 < 'u' ? CharMappings.ESCAPE_2_CHAR[charAt2] : (char) 0;
                            if (c == 0) {
                                fail$default(this, "Invalid escaped char '" + charAt2 + '\'', 0, null, 6);
                                throw null;
                            }
                            ((StringBuilder) this.runningAsyncCalls).append(c);
                        }
                        i3 = prefetchOrEof(i4);
                        if (i3 == -1) {
                            fail$default(this, "Unexpected EOF", i3, null, 4);
                            throw null;
                        }
                    } else {
                        i2++;
                        if (i2 >= str.length()) {
                            ((StringBuilder) this.runningAsyncCalls).append((CharSequence) str, i3, i2);
                            i3 = prefetchOrEof(i2);
                            if (i3 == -1) {
                                fail$default(this, "Unexpected EOF", i3, null, 4);
                                throw null;
                            }
                        } else {
                            continue;
                            charAt = str.charAt(i2);
                        }
                    }
                    i2 = i3;
                    z = true;
                    charAt = str.charAt(i2);
                }
                String obj = !z ? str.subSequence(i3, i2).toString() : decodedString(i3, i2);
                this.maxRequestsPerHost = i2 + 1;
                return obj;
            }
            i2++;
        }
        this.maxRequestsPerHost = indexOf$default + 1;
        String substring = str.substring(i, indexOf$default);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring;
    }

    public byte consumeNextToken() {
        String str;
        int i = this.maxRequestsPerHost;
        while (true) {
            str = (String) this.runningSyncCalls;
            if (i == -1 || i >= str.length()) {
                break;
            }
            int i2 = i + 1;
            char charAt = str.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                this.maxRequestsPerHost = i2;
                return WriteModeKt.charToTokenClass(charAt);
            }
            i = i2;
        }
        this.maxRequestsPerHost = str.length();
        return (byte) 10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f9, code lost:
    
        fail$default(r19, "Unexpected symbol '" + r5 + "' in numeric literal", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0112, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0119, code lost:
    
        if (r12 == r1) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x011b, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x011e, code lost:
    
        if (r1 == r12) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0120, code lost:
    
        if (r14 == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0124, code lost:
    
        if (r1 == (r12 - 1)) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x012c, code lost:
    
        if (r3 == false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x012e, code lost:
    
        if (r2 == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0138, code lost:
    
        if (r18.charAt(r12) != '\"') goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x013a, code lost:
    
        r12 = r12 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x013d, code lost:
    
        fail$default(r19, "Expected closing quotation mark", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0145, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0146, code lost:
    
        fail$default(r19, r17, 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x014e, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x014f, code lost:
    
        r19.maxRequestsPerHost = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0151, code lost:
    
        if (r13 == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0153, code lost:
    
        r1 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0156, code lost:
    
        if (r16 != false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0158, code lost:
    
        r3 = java.lang.Math.pow(10.0d, -r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0169, code lost:
    
        r1 = r1 * r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x016e, code lost:
    
        if (r1 > 9.223372036854776E18d) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0174, code lost:
    
        if (r1 < (-9.223372036854776E18d)) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x017c, code lost:
    
        if (java.lang.Math.floor(r1) != r1) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x017e, code lost:
    
        r8 = (long) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0180, code lost:
    
        fail$default(r19, "Can't convert " + r1 + " to Long", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0199, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x019a, code lost:
    
        fail$default(r19, "Numeric value overflow", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01a0, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0162, code lost:
    
        if (r16 != true) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0164, code lost:
    
        r3 = java.lang.Math.pow(10.0d, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01a6, code lost:
    
        throw new coil.network.HttpException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01a7, code lost:
    
        if (r14 == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01ae, code lost:
    
        if (r8 == Long.MIN_VALUE) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01b1, code lost:
    
        return -r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01b2, code lost:
    
        fail$default(r19, "Numeric value overflow", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01b8, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:?, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01b9, code lost:
    
        fail$default(r19, "Expected numeric literal", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01be, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x011d, code lost:
    
        r2 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long consumeNumericLiteral() {
        boolean z;
        String str;
        String str2;
        boolean z2;
        int prefetchOrEof = prefetchOrEof(skipWhitespaces());
        String str3 = (String) this.runningSyncCalls;
        String str4 = "EOF";
        if (prefetchOrEof < str3.length() && prefetchOrEof != -1) {
            if (str3.charAt(prefetchOrEof) == '\"') {
                prefetchOrEof++;
                if (prefetchOrEof == str3.length()) {
                    fail$default(this, "EOF", 0, null, 6);
                    throw null;
                }
                z = true;
            } else {
                z = false;
            }
            int i = prefetchOrEof;
            boolean z3 = false;
            boolean z4 = false;
            boolean z5 = false;
            long j = 0;
            long j2 = 0;
            while (true) {
                if (i == str3.length()) {
                    str = str3;
                    str2 = str4;
                    z2 = z5;
                    break;
                }
                char charAt = str3.charAt(i);
                if ((charAt != 'e' && charAt != 'E') || z3) {
                    str2 = str4;
                    z2 = z5;
                    if (charAt == '-' && z3) {
                        if (i == prefetchOrEof) {
                            fail$default(this, "Unexpected symbol '-' in numeric literal", 0, null, 6);
                            throw null;
                        }
                        i++;
                        str4 = str2;
                        z5 = false;
                    } else if (charAt != '+' || !z3) {
                        str = str3;
                        if (charAt != '-') {
                            if (WriteModeKt.charToTokenClass(charAt) != 0) {
                                break;
                            }
                            i++;
                            int i2 = charAt - '0';
                            if (i2 < 0 || i2 >= 10) {
                                break;
                            }
                            if (z3) {
                                j2 = (j2 * 10) + i2;
                            } else {
                                j = (j * 10) - i2;
                                if (j > 0) {
                                    fail$default(this, "Numeric value overflow", 0, null, 6);
                                    throw null;
                                }
                            }
                            z5 = z2;
                            str4 = str2;
                            str3 = str;
                        } else {
                            if (i != prefetchOrEof) {
                                fail$default(this, "Unexpected symbol '-' in numeric literal", 0, null, 6);
                                throw null;
                            }
                            i++;
                            z5 = z2;
                            str4 = str2;
                            str3 = str;
                            z4 = true;
                        }
                    } else {
                        if (i == prefetchOrEof) {
                            fail$default(this, "Unexpected symbol '+' in numeric literal", 0, null, 6);
                            throw null;
                        }
                        i++;
                        str4 = str2;
                    }
                } else {
                    if (i == prefetchOrEof) {
                        fail$default(this, "Unexpected symbol " + charAt + " in numeric literal", 0, null, 6);
                        throw null;
                    }
                    i++;
                    z3 = true;
                }
                z5 = true;
            }
        } else {
            fail$default(this, "EOF", 0, null, 6);
            throw null;
        }
    }

    public String consumeString() {
        String str = (String) this.readyAsyncCalls;
        if (str == null) {
            return consumeKeyString();
        }
        Intrinsics.checkNotNull(str);
        this.readyAsyncCalls = null;
        return str;
    }

    public String consumeStringLenient() {
        String str = (String) this.readyAsyncCalls;
        if (str != null) {
            Intrinsics.checkNotNull(str);
            this.readyAsyncCalls = null;
            return str;
        }
        int skipWhitespaces = skipWhitespaces();
        String str2 = (String) this.runningSyncCalls;
        if (skipWhitespaces >= str2.length() || skipWhitespaces == -1) {
            fail$default(this, "EOF", skipWhitespaces, null, 4);
            throw null;
        }
        byte charToTokenClass = WriteModeKt.charToTokenClass(str2.charAt(skipWhitespaces));
        if (charToTokenClass == 1) {
            return consumeString();
        }
        if (charToTokenClass != 0) {
            fail$default(this, "Expected beginning of the string, but got " + str2.charAt(skipWhitespaces), 0, null, 6);
            throw null;
        }
        boolean z = false;
        while (WriteModeKt.charToTokenClass(str2.charAt(skipWhitespaces)) == 0) {
            skipWhitespaces++;
            if (skipWhitespaces >= str2.length()) {
                ((StringBuilder) this.runningAsyncCalls).append((CharSequence) str2, this.maxRequestsPerHost, skipWhitespaces);
                int prefetchOrEof = prefetchOrEof(skipWhitespaces);
                if (prefetchOrEof == -1) {
                    this.maxRequestsPerHost = skipWhitespaces;
                    return decodedString(0, 0);
                }
                skipWhitespaces = prefetchOrEof;
                z = true;
            }
        }
        String obj = !z ? str2.subSequence(this.maxRequestsPerHost, skipWhitespaces).toString() : decodedString(this.maxRequestsPerHost, skipWhitespaces);
        this.maxRequestsPerHost = skipWhitespaces;
        return obj;
    }

    public String consumeStringLenientNotNull() {
        String consumeStringLenient = consumeStringLenient();
        if (Intrinsics.areEqual(consumeStringLenient, "null")) {
            if (((String) this.runningSyncCalls).charAt(this.maxRequestsPerHost - 1) != '\"') {
                fail$default(this, "Unexpected 'null' value instead of string literal", 0, null, 6);
                throw null;
            }
        }
        return consumeStringLenient;
    }

    public String decodedString(int i, int i2) {
        ((StringBuilder) this.runningAsyncCalls).append((CharSequence) this.runningSyncCalls, i, i2);
        StringBuilder sb = (StringBuilder) this.runningAsyncCalls;
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        sb.setLength(0);
        return sb2;
    }

    public void fail(int i, String message, String hint) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(hint, "hint");
        throw WriteModeKt.JsonDecodingException(i, message + " at path: " + ((Splitter) this.executorServiceOrNull).getPath() + (hint.length() == 0 ? "" : "\n".concat(hint)), (String) this.runningSyncCalls);
    }

    public void fail$kotlinx_serialization_json(byte b, boolean z) {
        String str = WriteModeKt.tokenDescription(b);
        int i = z ? this.maxRequestsPerHost - 1 : this.maxRequestsPerHost;
        int i2 = this.maxRequestsPerHost;
        String str2 = (String) this.runningSyncCalls;
        fail$default(this, "Expected " + str + ", but had '" + ((i2 == str2.length() || i < 0) ? "EOF" : String.valueOf(str2.charAt(i))) + "' instead", i, null, 4);
        throw null;
    }

    public void finished(ArrayDeque arrayDeque, Object obj) {
        synchronized (this) {
            if (!arrayDeque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        promoteAndExecute();
    }

    public void finished$okhttp(RealCall.AsyncCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        call.callsPerHost.decrementAndGet();
        finished((ArrayDeque) this.runningAsyncCalls, call);
    }

    public int fromHexChar(CharSequence charSequence, int i) {
        char charAt = charSequence.charAt(i);
        if ('0' <= charAt && charAt < ':') {
            return charAt - '0';
        }
        if ('a' <= charAt && charAt < 'g') {
            return charAt - 'W';
        }
        if ('A' <= charAt && charAt < 'G') {
            return charAt - '7';
        }
        fail$default(this, "Invalid toHexChar char '" + charAt + "' in unicode escape", 0, null, 6);
        throw null;
    }

    /* renamed from: getStrokeCap-KaPHkGw, reason: not valid java name */
    public int m748getStrokeCapKaPHkGw() {
        Paint.Cap strokeCap = ((Paint) this.executorServiceOrNull).getStrokeCap();
        int i = strokeCap == null ? -1 : AndroidPaint_androidKt$WhenMappings.$EnumSwitchMapping$1[strokeCap.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 2;
        }
        return 1;
    }

    /* renamed from: getStrokeJoin-LxFBmk8, reason: not valid java name */
    public int m749getStrokeJoinLxFBmk8() {
        Paint.Join strokeJoin = ((Paint) this.executorServiceOrNull).getStrokeJoin();
        int i = strokeJoin == null ? -1 : AndroidPaint_androidKt$WhenMappings.$EnumSwitchMapping$2[strokeJoin.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 2;
    }

    @Override // androidx.media3.extractor.ts.SectionPayloadReader
    public void init(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
    }

    public byte peekNextToken() {
        int i = this.maxRequestsPerHost;
        while (true) {
            int prefetchOrEof = prefetchOrEof(i);
            if (prefetchOrEof == -1) {
                this.maxRequestsPerHost = prefetchOrEof;
                return (byte) 10;
            }
            char charAt = ((String) this.runningSyncCalls).charAt(prefetchOrEof);
            if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                this.maxRequestsPerHost = prefetchOrEof;
                return WriteModeKt.charToTokenClass(charAt);
            }
            i = prefetchOrEof + 1;
        }
    }

    public int prefetchOrEof(int i) {
        if (i < ((String) this.runningSyncCalls).length()) {
            return i;
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void promoteAndExecute() {
        int size;
        int i;
        ThreadPoolExecutor threadPoolExecutor;
        byte[] bArr = Util.EMPTY_BYTE_ARRAY;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = ((ArrayDeque) this.readyAsyncCalls).iterator();
                Intrinsics.checkNotNullExpressionValue(it, "readyAsyncCalls.iterator()");
                while (it.hasNext()) {
                    RealCall.AsyncCall asyncCall = (RealCall.AsyncCall) it.next();
                    if (((ArrayDeque) this.runningAsyncCalls).size() >= 64) {
                        break;
                    }
                    if (asyncCall.callsPerHost.get() < this.maxRequestsPerHost) {
                        it.remove();
                        asyncCall.callsPerHost.incrementAndGet();
                        arrayList.add(asyncCall);
                        ((ArrayDeque) this.runningAsyncCalls).add(asyncCall);
                    }
                }
                synchronized (this) {
                    ((ArrayDeque) this.runningAsyncCalls).size();
                    ((ArrayDeque) this.runningSyncCalls).size();
                }
                size = arrayList.size();
                for (i = 0; i < size; i++) {
                    RealCall.AsyncCall asyncCall2 = (RealCall.AsyncCall) arrayList.get(i);
                    synchronized (this) {
                        try {
                            if (((ThreadPoolExecutor) this.executorServiceOrNull) == null) {
                                TimeUnit timeUnit = TimeUnit.SECONDS;
                                SynchronousQueue synchronousQueue = new SynchronousQueue();
                                String name = Util.okHttpName + " Dispatcher";
                                Intrinsics.checkNotNullParameter(name, "name");
                                this.executorServiceOrNull = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, new Util$$ExternalSyntheticLambda1(name, false));
                            }
                            threadPoolExecutor = (ThreadPoolExecutor) this.executorServiceOrNull;
                            Intrinsics.checkNotNull(threadPoolExecutor);
                        } finally {
                        }
                    }
                    asyncCall2.getClass();
                    RealCall realCall = RealCall.this;
                    Dispatcher dispatcher = realCall.client.dispatcher;
                    byte[] bArr2 = Util.EMPTY_BYTE_ARRAY;
                    try {
                        try {
                            threadPoolExecutor.execute(asyncCall2);
                        } catch (RejectedExecutionException e) {
                            InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                            interruptedIOException.initCause(e);
                            realCall.noMoreExchanges$okhttp(interruptedIOException);
                            asyncCall2.responseCallback.onFailure(realCall, interruptedIOException);
                            realCall.client.dispatcher.finished$okhttp(asyncCall2);
                        }
                    } catch (Throwable th) {
                        realCall.client.dispatcher.finished$okhttp(asyncCall2);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        size = arrayList.size();
        while (i < size) {
        }
    }

    public void setAlpha(float f) {
        ((Paint) this.executorServiceOrNull).setAlpha((int) Math.rint(f * 255.0f));
    }

    /* renamed from: setBlendMode-s9anfk8, reason: not valid java name */
    public void m750setBlendModes9anfk8(int i) {
        if (ColorKt.m324equalsimpl0(this.maxRequestsPerHost, i)) {
            return;
        }
        this.maxRequestsPerHost = i;
        WrapperVerificationHelperMethods.INSTANCE.m358setBlendModeGB0RdKg((Paint) this.executorServiceOrNull, i);
    }

    /* renamed from: setColor-8_81llA, reason: not valid java name */
    public void m751setColor8_81llA(long j) {
        ((Paint) this.executorServiceOrNull).setColor(ColorKt.m336toArgb8_81llA(j));
    }

    public void setColorFilter(BlendModeColorFilter blendModeColorFilter) {
        this.runningAsyncCalls = blendModeColorFilter;
        ((Paint) this.executorServiceOrNull).setColorFilter(blendModeColorFilter != null ? blendModeColorFilter.nativeColorFilter : null);
    }

    /* renamed from: setFilterQuality-vDHp3xo, reason: not valid java name */
    public void m752setFilterQualityvDHp3xo(int i) {
        ((Paint) this.executorServiceOrNull).setFilterBitmap(!ColorKt.m326equalsimpl0$2(i, 0));
    }

    public void setMaxRequestsPerHost(int i) {
        if (i < 1) {
            throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m("max < 1: ", i).toString());
        }
        synchronized (this) {
            this.maxRequestsPerHost = i;
        }
        promoteAndExecute();
    }

    public void setPathEffect(AndroidPathEffect androidPathEffect) {
        ((Paint) this.executorServiceOrNull).setPathEffect(androidPathEffect != null ? androidPathEffect.nativePathEffect : null);
        this.runningSyncCalls = androidPathEffect;
    }

    public void setShader(Shader shader) {
        this.readyAsyncCalls = shader;
        ((Paint) this.executorServiceOrNull).setShader(shader);
    }

    /* renamed from: setStrokeCap-BeK7IIE, reason: not valid java name */
    public void m753setStrokeCapBeK7IIE(int i) {
        ((Paint) this.executorServiceOrNull).setStrokeCap(ColorKt.m327equalsimpl0$3(i, 2) ? Paint.Cap.SQUARE : ColorKt.m327equalsimpl0$3(i, 1) ? Paint.Cap.ROUND : ColorKt.m327equalsimpl0$3(i, 0) ? Paint.Cap.BUTT : Paint.Cap.BUTT);
    }

    /* renamed from: setStrokeJoin-Ww9F2mQ, reason: not valid java name */
    public void m754setStrokeJoinWw9F2mQ(int i) {
        ((Paint) this.executorServiceOrNull).setStrokeJoin(ColorKt.m328equalsimpl0$4(i, 0) ? Paint.Join.MITER : ColorKt.m328equalsimpl0$4(i, 2) ? Paint.Join.BEVEL : ColorKt.m328equalsimpl0$4(i, 1) ? Paint.Join.ROUND : Paint.Join.MITER);
    }

    public void setStrokeWidth(float f) {
        ((Paint) this.executorServiceOrNull).setStrokeWidth(f);
    }

    /* renamed from: setStyle-k9PVt8s, reason: not valid java name */
    public void m755setStylek9PVt8s(int i) {
        ((Paint) this.executorServiceOrNull).setStyle(i == 1 ? Paint.Style.STROKE : Paint.Style.FILL);
    }

    public int skipWhitespaces() {
        char charAt;
        int i = this.maxRequestsPerHost;
        if (i == -1) {
            return i;
        }
        while (true) {
            String str = (String) this.runningSyncCalls;
            if (i >= str.length() || !((charAt = str.charAt(i)) == ' ' || charAt == '\n' || charAt == '\r' || charAt == '\t')) {
                break;
            }
            i++;
        }
        this.maxRequestsPerHost = i;
        return i;
    }

    public String toString() {
        switch (this.$r8$classId) {
            case 4:
                StringBuilder sb = new StringBuilder("JsonReader(source='");
                sb.append(this.runningSyncCalls);
                sb.append("', currentPosition=");
                return Scale$$ExternalSyntheticOutline0.m(sb, this.maxRequestsPerHost, ')');
            default:
                return super.toString();
        }
    }

    public boolean tryConsumeComma() {
        int skipWhitespaces = skipWhitespaces();
        String str = (String) this.runningSyncCalls;
        if (skipWhitespaces >= str.length() || skipWhitespaces == -1 || str.charAt(skipWhitespaces) != ',') {
            return false;
        }
        this.maxRequestsPerHost++;
        return true;
    }

    public boolean tryConsumeNull(boolean z) {
        int prefetchOrEof = prefetchOrEof(skipWhitespaces());
        String str = (String) this.runningSyncCalls;
        int length = str.length() - prefetchOrEof;
        if (length < 4 || prefetchOrEof == -1) {
            return false;
        }
        for (int i = 0; i < 4; i++) {
            if ("null".charAt(i) != str.charAt(prefetchOrEof + i)) {
                return false;
            }
        }
        if (length > 4 && WriteModeKt.charToTokenClass(str.charAt(prefetchOrEof + 4)) == 0) {
            return false;
        }
        if (!z) {
            return true;
        }
        this.maxRequestsPerHost = prefetchOrEof + 4;
        return true;
    }

    public void unexpectedToken(char c) {
        int i = this.maxRequestsPerHost;
        if (i > 0 && c == '\"') {
            try {
                this.maxRequestsPerHost = i - 1;
                String consumeStringLenient = consumeStringLenient();
                this.maxRequestsPerHost = i;
                if (Intrinsics.areEqual(consumeStringLenient, "null")) {
                    fail(this.maxRequestsPerHost - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.maxRequestsPerHost = i;
                throw th;
            }
        }
        fail$kotlinx_serialization_json(WriteModeKt.charToTokenClass(c), true);
        throw null;
    }

    public Dispatcher(Paint paint) {
        this.$r8$classId = 1;
        this.executorServiceOrNull = paint;
        this.maxRequestsPerHost = 3;
    }

    public void consumeNextToken(char c) {
        int i = this.maxRequestsPerHost;
        if (i == -1) {
            unexpectedToken(c);
            throw null;
        }
        while (true) {
            String str = (String) this.runningSyncCalls;
            if (i < str.length()) {
                int i2 = i + 1;
                char charAt = str.charAt(i);
                if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                    this.maxRequestsPerHost = i2;
                    if (charAt == c) {
                        return;
                    }
                    unexpectedToken(c);
                    throw null;
                }
                i = i2;
            } else {
                this.maxRequestsPerHost = -1;
                unexpectedToken(c);
                throw null;
            }
        }
    }

    public Dispatcher(String source) {
        this.$r8$classId = 4;
        Intrinsics.checkNotNullParameter(source, "source");
        Splitter splitter = new Splitter(16, (char) 0);
        splitter.trimmer = new Object[8];
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        splitter.strategy = iArr;
        splitter.limit = -1;
        this.executorServiceOrNull = splitter;
        this.runningAsyncCalls = new StringBuilder();
        this.runningSyncCalls = source;
    }

    public byte consumeNextToken(byte b) {
        byte consumeNextToken = consumeNextToken();
        if (consumeNextToken == b) {
            return consumeNextToken;
        }
        fail$kotlinx_serialization_json(b, true);
        throw null;
    }

    public Dispatcher(MpegAudioUtil$Header mpegAudioUtil$Header, ViewModelProvider viewModelProvider, byte[] bArr, VorbisUtil$Mode[] vorbisUtil$ModeArr, int i) {
        this.$r8$classId = 2;
        this.executorServiceOrNull = mpegAudioUtil$Header;
        this.readyAsyncCalls = viewModelProvider;
        this.runningAsyncCalls = bArr;
        this.runningSyncCalls = vorbisUtil$ModeArr;
        this.maxRequestsPerHost = i;
    }

    public Dispatcher(TsExtractor tsExtractor, int i) {
        this.$r8$classId = 3;
        this.runningSyncCalls = tsExtractor;
        this.executorServiceOrNull = new VorbisBitArray(5, new byte[5]);
        this.readyAsyncCalls = new SparseArray();
        this.runningAsyncCalls = new SparseIntArray();
        this.maxRequestsPerHost = i;
    }
}
