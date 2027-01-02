package com.sonora.player.audio;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.view.Surface;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.OffsetKt;
import coil.network.HttpException;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.nio.MappedByteBuffer;
import java.nio.ShortBuffer;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public abstract class PcmDecoder {
    public static Context appContext;
    public static final int[][] bitrates = {new int[]{32, 64, 96, 128, 160, 192, 224, 256, 288, 320, 352, 384, 416, 448}, new int[]{32, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384}, new int[]{32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320}, new int[]{32, 48, 56, 64, 80, 96, 112, 128, 144, 160, 176, 192, 224, 256}, new int[]{8, 16, 24, 32, 40, 48, 56, 64, 80, 96, 112, 128, 144, 160}};

    public final class Format {
        public final int channels;
        public final long totalFrames;

        public Format(long j, int i) {
            this.channels = i;
            this.totalFrames = j;
        }
    }

    public static String article(String str) {
        String upperCase;
        if (str.length() == 0) {
            upperCase = "audio";
        } else {
            upperCase = str.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        }
        Character valueOf = upperCase.length() == 0 ? null : Character.valueOf(upperCase.charAt(0));
        return (valueOf != null ? StringsKt.contains$default("AEFHILMNORSX", valueOf.charValue()) : false ? "an " : "a ").concat(upperCase);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(25:(7:91|(2:268|269)(1:93)|94|95|(2:266|267)(1:99)|100|(9:205|206|207|208|210|211|212|213|214)(1:102))(1:270)|103|(2:(1:(1:(1:108))(1:202))|203)(1:204)|109|(2:111|112)(1:201)|113|(1:115)(1:200)|116|117|(2:119|(13:121|122|(1:196)(5:125|(1:127)|128|(2:130|(2:132|(2:134|(3:136|(1:138)|139)(3:183|(1:185)|186))(3:187|(1:189)|190))(1:191))(3:192|(1:194)|195)|140)|141|142|(3:145|146|(7:149|150|152|153|155|156|157)(1:148))|167|168|170|171|173|174|175))(1:199)|197|198|122|(0)|196|141|142|(3:145|146|(0)(0))|167|168|170|171|173|174|175) */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x03f4, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x03f5, code lost:
    
        kotlin.ResultKt.createFailure(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x03eb, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x03ec, code lost:
    
        kotlin.ResultKt.createFailure(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x03e2, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x03e3, code lost:
    
        kotlin.ResultKt.createFailure(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x049a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x048f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x047a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x046f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:352:0x00b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bc A[Catch: all -> 0x0463, Exception -> 0x0469, TRY_ENTER, TRY_LEAVE, TryCatch #37 {Exception -> 0x0469, all -> 0x0463, blocks: (B:3:0x000f, B:14:0x004d, B:16:0x0066, B:35:0x00bc, B:42:0x00e5, B:344:0x00c7), top: B:2:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0198 A[Catch: all -> 0x014b, Exception -> 0x0150, TRY_ENTER, TryCatch #18 {Exception -> 0x0150, blocks: (B:45:0x00ef, B:46:0x0108, B:303:0x0138, B:305:0x013e, B:307:0x0144, B:308:0x0156, B:315:0x0165, B:52:0x0189, B:55:0x0198, B:57:0x01ad, B:291:0x01d6, B:293:0x01dd, B:295:0x01eb, B:317:0x0174), top: B:44:0x00ef }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0455 A[LOOP:1: B:46:0x0108->B:64:0x0455, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0439 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean decode(File file, double d, Double d2, double d3, Function0 function0, Function1 function1, Function2 function2) {
        MediaExtractor mediaExtractor;
        Throwable th;
        MediaCodec mediaCodec;
        MediaCodec mediaCodec2;
        long j;
        int i;
        int dequeueOutputBuffer;
        long j2;
        long j3;
        long j4;
        MediaCodec.BufferInfo bufferInfo;
        float[] fArr;
        int i2;
        int i3;
        int i4;
        int i5;
        float[] fArr2;
        int i6;
        int i7;
        boolean z;
        int i8;
        int i9;
        float[] fArr3;
        boolean z2;
        long min;
        long j5;
        int i10;
        Intrinsics.checkNotNullParameter(file, "file");
        MediaExtractor mediaExtractor2 = new MediaExtractor();
        int i11 = 0;
        try {
            mediaExtractor2.setDataSource(file.getPath());
            int trackCount = mediaExtractor2.getTrackCount();
            int i12 = 0;
            while (true) {
                if (i12 >= trackCount) {
                    i12 = -1;
                    break;
                }
                try {
                    String string = mediaExtractor2.getTrackFormat(i12).getString("mime");
                    if (string != null && StringsKt__StringsJVMKt.startsWith(string, "audio/", false)) {
                        break;
                    }
                    i12++;
                } catch (Exception unused) {
                    mediaExtractor = mediaExtractor2;
                    mediaCodec2 = null;
                    if (mediaCodec2 != null) {
                        try {
                            mediaCodec2.stop();
                        } catch (Throwable th2) {
                            ResultKt.createFailure(th2);
                        }
                    }
                    if (mediaCodec2 != null) {
                        try {
                            mediaCodec2.release();
                        } catch (Throwable th3) {
                            ResultKt.createFailure(th3);
                        }
                    }
                    try {
                        mediaExtractor.release();
                        return false;
                    } catch (Throwable th4) {
                        ResultKt.createFailure(th4);
                        return false;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    mediaExtractor = mediaExtractor2;
                    mediaCodec = null;
                    th = th;
                    if (mediaCodec != null) {
                    }
                    if (mediaCodec != null) {
                    }
                    try {
                        mediaExtractor.release();
                        throw th;
                    } catch (Throwable th6) {
                        ResultKt.createFailure(th6);
                        throw th;
                    }
                }
            }
            if (i12 < 0) {
                try {
                    mediaExtractor2.release();
                } catch (Throwable th7) {
                    ResultKt.createFailure(th7);
                }
                return false;
            }
            MediaFormat trackFormat = mediaExtractor2.getTrackFormat(i12);
            Intrinsics.checkNotNullExpressionValue(trackFormat, "getTrackFormat(...)");
            String string2 = trackFormat.getString("mime");
            if (string2 == null) {
                try {
                    mediaExtractor2.release();
                } catch (Throwable th8) {
                    ResultKt.createFailure(th8);
                }
                return false;
            }
            mediaExtractor2.selectTrack(i12);
            long j6 = 0;
            long j7 = (Double.isInfinite(d) || Double.isNaN(d) || d <= 0.0d) ? 0L : (long) (1000000 * d);
            if (d2 != null) {
                double doubleValue = d2.doubleValue();
                if (!Double.isInfinite(doubleValue) && !Double.isNaN(doubleValue) && d2.doubleValue() > 0.0d) {
                    j = (long) (1000000 * d2.doubleValue());
                    if (j > j7) {
                        try {
                            mediaExtractor2.release();
                        } catch (Throwable th9) {
                            ResultKt.createFailure(th9);
                        }
                        return false;
                    }
                    long j8 = trackFormat.containsKey("durationUs") ? trackFormat.getLong("durationUs") : (Double.isInfinite(d3) || Double.isNaN(d3) || d3 <= 0.0d) ? 0L : ((long) (1000000 * d3)) + j7;
                    if (j7 > 0) {
                        mediaExtractor2.seekTo(j7, 0);
                    }
                    MediaCodec createDecoderByType = MediaCodec.createDecoderByType(string2);
                    Intrinsics.checkNotNullExpressionValue(createDecoderByType, "createDecoderByType(...)");
                    try {
                        try {
                            createDecoderByType.configure(trackFormat, (Surface) null, (MediaCrypto) null, 0);
                            createDecoderByType.start();
                            MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                            float[] fArr4 = new float[0];
                            boolean z3 = false;
                            boolean z4 = false;
                            int i13 = 0;
                            int i14 = 0;
                            int i15 = 0;
                            int i16 = 2;
                            while (((Boolean) function0.invoke()).booleanValue()) {
                                long j9 = j8;
                                if (!z3) {
                                    try {
                                        int dequeueInputBuffer = createDecoderByType.dequeueInputBuffer(5000L);
                                        if (dequeueInputBuffer >= 0) {
                                            ByteBuffer inputBuffer = createDecoderByType.getInputBuffer(dequeueInputBuffer);
                                            int readSampleData = inputBuffer != null ? mediaExtractor2.readSampleData(inputBuffer, i11) : -1;
                                            long sampleTime = mediaExtractor2.getSampleTime();
                                            if (readSampleData >= 0 && sampleTime >= j6 && sampleTime < j) {
                                                createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, sampleTime, 0);
                                                mediaExtractor2.advance();
                                                i = 1;
                                                dequeueOutputBuffer = createDecoderByType.dequeueOutputBuffer(bufferInfo2, 5000L);
                                                if (dequeueOutputBuffer == -2) {
                                                    MediaFormat outputFormat = createDecoderByType.getOutputFormat();
                                                    Intrinsics.checkNotNullExpressionValue(outputFormat, "getOutputFormat(...)");
                                                    i14 = outputFormat.getInteger("sample-rate");
                                                    i15 = outputFormat.getInteger("channel-count");
                                                    i16 = outputFormat.containsKey("pcm-encoding") ? outputFormat.getInteger("pcm-encoding") : 2;
                                                    j2 = j9;
                                                    mediaExtractor = mediaExtractor2;
                                                    j3 = j;
                                                    j4 = j7;
                                                    i = 1;
                                                } else {
                                                    if (dequeueOutputBuffer >= 0) {
                                                        if (i14 <= 0 || i15 <= 0) {
                                                            MediaFormat outputFormat2 = createDecoderByType.getOutputFormat();
                                                            Intrinsics.checkNotNullExpressionValue(outputFormat2, "getOutputFormat(...)");
                                                            try {
                                                                i14 = outputFormat2.getInteger("sample-rate");
                                                                i15 = outputFormat2.getInteger("channel-count");
                                                                i16 = outputFormat2.containsKey("pcm-encoding") ? outputFormat2.getInteger("pcm-encoding") : 2;
                                                            } catch (Throwable th10) {
                                                                th = th10;
                                                                mediaExtractor = mediaExtractor2;
                                                                th = th;
                                                                mediaCodec = createDecoderByType;
                                                                if (mediaCodec != null) {
                                                                }
                                                                if (mediaCodec != null) {
                                                                }
                                                                mediaExtractor.release();
                                                                throw th;
                                                            }
                                                        }
                                                        int i17 = i14;
                                                        int i18 = i15;
                                                        int i19 = i16;
                                                        if (i17 <= 0 || i18 <= 0) {
                                                            MediaExtractor mediaExtractor3 = mediaExtractor2;
                                                            try {
                                                                createDecoderByType.stop();
                                                            } catch (Throwable th11) {
                                                                ResultKt.createFailure(th11);
                                                            }
                                                            try {
                                                                createDecoderByType.release();
                                                            } catch (Throwable th12) {
                                                                ResultKt.createFailure(th12);
                                                            }
                                                            try {
                                                                mediaExtractor3.release();
                                                                return false;
                                                            } catch (Throwable th13) {
                                                                ResultKt.createFailure(th13);
                                                                return false;
                                                            }
                                                        }
                                                        if (z4) {
                                                            j2 = j9;
                                                            bufferInfo = bufferInfo2;
                                                            mediaExtractor = mediaExtractor2;
                                                            fArr = fArr4;
                                                        } else {
                                                            mediaExtractor = mediaExtractor2;
                                                            bufferInfo = bufferInfo2;
                                                            if (j9 > 0) {
                                                                try {
                                                                    min = Math.min(j, j9);
                                                                } catch (Exception unused2) {
                                                                    mediaCodec2 = createDecoderByType;
                                                                    if (mediaCodec2 != null) {
                                                                    }
                                                                    if (mediaCodec2 != null) {
                                                                    }
                                                                    mediaExtractor.release();
                                                                    return false;
                                                                } catch (Throwable th14) {
                                                                    th = th14;
                                                                    th = th;
                                                                    mediaCodec = createDecoderByType;
                                                                    if (mediaCodec != null) {
                                                                    }
                                                                    if (mediaCodec != null) {
                                                                    }
                                                                    mediaExtractor.release();
                                                                    throw th;
                                                                }
                                                            } else {
                                                                min = j;
                                                            }
                                                            if (min == Long.MAX_VALUE || min <= j7) {
                                                                j2 = j9;
                                                                fArr = fArr4;
                                                                j5 = 0;
                                                            } else {
                                                                j2 = j9;
                                                                fArr = fArr4;
                                                                j5 = ((min - j7) * i17) / 1000000;
                                                            }
                                                            if (!((Boolean) function1.invoke(new Format(j5, i18))).booleanValue()) {
                                                                createDecoderByType.releaseOutputBuffer(dequeueOutputBuffer, false);
                                                                try {
                                                                    createDecoderByType.stop();
                                                                } catch (Throwable th15) {
                                                                    ResultKt.createFailure(th15);
                                                                }
                                                                try {
                                                                    createDecoderByType.release();
                                                                } catch (Throwable th16) {
                                                                    ResultKt.createFailure(th16);
                                                                }
                                                                try {
                                                                    mediaExtractor.release();
                                                                } catch (Throwable th17) {
                                                                    ResultKt.createFailure(th17);
                                                                }
                                                                return true;
                                                            }
                                                            z4 = true;
                                                        }
                                                        if (i19 != 3) {
                                                            if (i19 != 4) {
                                                                if (i19 == 21) {
                                                                    i2 = 3;
                                                                } else if (i19 != 22) {
                                                                    i2 = 2;
                                                                }
                                                            }
                                                            i2 = 4;
                                                        } else {
                                                            i2 = 1;
                                                        }
                                                        int i20 = i2 * i18;
                                                        if (i20 > 0) {
                                                            bufferInfo2 = bufferInfo;
                                                            i3 = bufferInfo2.size / i20;
                                                        } else {
                                                            bufferInfo2 = bufferInfo;
                                                            i3 = 0;
                                                        }
                                                        long j10 = bufferInfo2.presentationTimeUs;
                                                        if (j10 < j7) {
                                                            i4 = i18;
                                                            i5 = i19;
                                                            j4 = j7;
                                                            fArr2 = fArr;
                                                            i6 = (int) Math.min(i3, ((j7 - j10) * i17) / 1000000);
                                                        } else {
                                                            i4 = i18;
                                                            i5 = i19;
                                                            j4 = j7;
                                                            fArr2 = fArr;
                                                            i6 = 0;
                                                        }
                                                        if (j != Long.MAX_VALUE) {
                                                            j3 = j;
                                                            i7 = i17;
                                                            long j11 = ((j - bufferInfo2.presentationTimeUs) * i17) / 1000000;
                                                            if (j11 <= i3) {
                                                                i3 = (int) Math.max(0L, j11);
                                                                z = true;
                                                                i8 = i3 - i6;
                                                                ByteBuffer outputBuffer = createDecoderByType.getOutputBuffer(dequeueOutputBuffer);
                                                                if (i8 > 0 || outputBuffer == null) {
                                                                    i9 = i5;
                                                                    fArr3 = fArr2;
                                                                    z2 = true;
                                                                } else {
                                                                    int i21 = i8 * i4;
                                                                    fArr3 = fArr2;
                                                                    if (fArr3.length < i21) {
                                                                        fArr3 = new float[i21];
                                                                    }
                                                                    outputBuffer.order(ByteOrder.nativeOrder());
                                                                    outputBuffer.position((i6 * i20) + bufferInfo2.offset);
                                                                    i9 = i5;
                                                                    if (i9 == 3) {
                                                                        for (int i22 = 0; i22 < i21; i22++) {
                                                                            fArr3[i22] = ((outputBuffer.get() & 255) - 128) / 128.0f;
                                                                        }
                                                                    } else if (i9 == 4) {
                                                                        outputBuffer.asFloatBuffer().get(fArr3, 0, i21);
                                                                    } else if (i9 == 21) {
                                                                        for (int i23 = 0; i23 < i21; i23++) {
                                                                            fArr3[i23] = ((outputBuffer.get() & 255) | ((outputBuffer.get() << 16) | ((outputBuffer.get() & 255) << 8))) / 8388608.0f;
                                                                        }
                                                                    } else if (i9 != 22) {
                                                                        ShortBuffer asShortBuffer = outputBuffer.asShortBuffer();
                                                                        for (int i24 = 0; i24 < i21; i24++) {
                                                                            fArr3[i24] = asShortBuffer.get() / 32768.0f;
                                                                        }
                                                                    } else {
                                                                        IntBuffer asIntBuffer = outputBuffer.asIntBuffer();
                                                                        for (int i25 = 0; i25 < i21; i25++) {
                                                                            fArr3[i25] = asIntBuffer.get() / 2.1474836E9f;
                                                                        }
                                                                    }
                                                                    z2 = ((Boolean) function2.invoke(fArr3, Integer.valueOf(i8))).booleanValue();
                                                                }
                                                                createDecoderByType.releaseOutputBuffer(dequeueOutputBuffer, false);
                                                                if (z2 && !z) {
                                                                    if ((bufferInfo2.flags & 4) == 0) {
                                                                        try {
                                                                            createDecoderByType.stop();
                                                                        } catch (Throwable th18) {
                                                                            ResultKt.createFailure(th18);
                                                                        }
                                                                        try {
                                                                            createDecoderByType.release();
                                                                        } catch (Throwable th19) {
                                                                            ResultKt.createFailure(th19);
                                                                        }
                                                                        try {
                                                                            mediaExtractor.release();
                                                                        } catch (Throwable th20) {
                                                                            ResultKt.createFailure(th20);
                                                                        }
                                                                        return z4;
                                                                    }
                                                                    i16 = i9;
                                                                    fArr4 = fArr3;
                                                                    i15 = i4;
                                                                    i = 1;
                                                                    i14 = i7;
                                                                }
                                                                createDecoderByType.stop();
                                                                createDecoderByType.release();
                                                                mediaExtractor.release();
                                                                return true;
                                                            }
                                                        } else {
                                                            j3 = j;
                                                            i7 = i17;
                                                        }
                                                        z = false;
                                                        i8 = i3 - i6;
                                                        ByteBuffer outputBuffer2 = createDecoderByType.getOutputBuffer(dequeueOutputBuffer);
                                                        if (i8 > 0) {
                                                        }
                                                        i9 = i5;
                                                        fArr3 = fArr2;
                                                        z2 = true;
                                                        createDecoderByType.releaseOutputBuffer(dequeueOutputBuffer, false);
                                                        if (z2) {
                                                            if ((bufferInfo2.flags & 4) == 0) {
                                                            }
                                                        }
                                                        createDecoderByType.stop();
                                                        createDecoderByType.release();
                                                        mediaExtractor.release();
                                                        return true;
                                                    }
                                                    j2 = j9;
                                                    mediaExtractor = mediaExtractor2;
                                                    j3 = j;
                                                    j4 = j7;
                                                }
                                                i10 = i != 0 ? 0 : i13 + 1;
                                                if (i10 > 1500) {
                                                    try {
                                                        createDecoderByType.stop();
                                                    } catch (Throwable th21) {
                                                        ResultKt.createFailure(th21);
                                                    }
                                                    try {
                                                        createDecoderByType.release();
                                                    } catch (Throwable th22) {
                                                        ResultKt.createFailure(th22);
                                                    }
                                                    try {
                                                        mediaExtractor.release();
                                                    } catch (Throwable th23) {
                                                        ResultKt.createFailure(th23);
                                                    }
                                                    return z4;
                                                }
                                                j8 = j2;
                                                i13 = i10;
                                                mediaExtractor2 = mediaExtractor;
                                                j7 = j4;
                                                j = j3;
                                                i11 = 0;
                                                j6 = 0;
                                            }
                                            createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                                            z3 = true;
                                            i = 1;
                                            dequeueOutputBuffer = createDecoderByType.dequeueOutputBuffer(bufferInfo2, 5000L);
                                            if (dequeueOutputBuffer == -2) {
                                            }
                                            if (i != 0) {
                                            }
                                            if (i10 > 1500) {
                                            }
                                        }
                                    } catch (Throwable th24) {
                                        th = th24;
                                        mediaExtractor = mediaExtractor2;
                                        mediaCodec = createDecoderByType;
                                        th = th;
                                        if (mediaCodec != null) {
                                            try {
                                                mediaCodec.stop();
                                            } catch (Throwable th25) {
                                                ResultKt.createFailure(th25);
                                            }
                                        }
                                        if (mediaCodec != null) {
                                            try {
                                                mediaCodec.release();
                                            } catch (Throwable th26) {
                                                ResultKt.createFailure(th26);
                                            }
                                        }
                                        mediaExtractor.release();
                                        throw th;
                                    }
                                }
                                i = i11;
                                dequeueOutputBuffer = createDecoderByType.dequeueOutputBuffer(bufferInfo2, 5000L);
                                if (dequeueOutputBuffer == -2) {
                                }
                                if (i != 0) {
                                }
                                if (i10 > 1500) {
                                }
                            }
                            try {
                                createDecoderByType.stop();
                            } catch (Throwable th27) {
                                ResultKt.createFailure(th27);
                            }
                            try {
                                createDecoderByType.release();
                            } catch (Throwable th28) {
                                ResultKt.createFailure(th28);
                            }
                            try {
                                mediaExtractor2.release();
                            } catch (Throwable th29) {
                                ResultKt.createFailure(th29);
                            }
                            return true;
                        } catch (Exception unused3) {
                            mediaExtractor = mediaExtractor2;
                        }
                    } catch (Throwable th30) {
                        th = th30;
                    }
                }
            }
            j = Long.MAX_VALUE;
            if (j > j7) {
            }
        } catch (Exception unused4) {
            mediaExtractor = mediaExtractor2;
            mediaCodec2 = null;
        } catch (Throwable th31) {
            mediaExtractor = mediaExtractor2;
            th = th31;
            mediaCodec = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AudioFileDoctor$Failure diagnose(File file, String str, Integer num, boolean z) {
        Object createFailure;
        AudioFileDoctor$Kind audioFileDoctor$Kind;
        boolean z2;
        String str2;
        RandomAccessFile randomAccessFile;
        Object sniff$app_release;
        AudioFileDoctor$Kind audioFileDoctor$Kind2 = AudioFileDoctor$Kind.unknown;
        AudioFileDoctor$Problem audioFileDoctor$Problem = AudioFileDoctor$Problem.missing;
        if (file == null) {
            return new AudioFileDoctor$Failure(audioFileDoctor$Problem, "That file could not be opened.");
        }
        if (num.intValue() == 2006 || !(z || file.canRead())) {
            return noAccess(str);
        }
        if (!file.exists()) {
            return new AudioFileDoctor$Failure(audioFileDoctor$Problem, Scale$$ExternalSyntheticOutline0.m("“", str, "” is no longer in its folder. It may have been moved, renamed or deleted. Rescan your folders in Settings → Library."));
        }
        if (!file.canRead()) {
            return noAccess(str);
        }
        long length = file.length();
        AudioFileDoctor$Problem audioFileDoctor$Problem2 = AudioFileDoctor$Problem.unreadable;
        if (length <= 16) {
            return new AudioFileDoctor$Failure(audioFileDoctor$Problem2, Scale$$ExternalSyntheticOutline0.m("“", str, "” is empty or could not be read."));
        }
        try {
            randomAccessFile = new RandomAccessFile(file, "r");
            try {
                long id3TagEnd = id3TagEnd(randomAccessFile);
                createFailure = sniff$app_release(readAt(randomAccessFile, 0L, 16));
                sniff$app_release = id3TagEnd > 0 ? sniff$app_release(readAt(randomAccessFile, id3TagEnd, 16)) : null;
            } finally {
            }
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        if (sniff$app_release != null) {
            if (sniff$app_release != AudioFileDoctor$Kind.mp3) {
                createFailure = sniff$app_release;
                CloseableKt.closeFinally(randomAccessFile, null);
                audioFileDoctor$Kind = (AudioFileDoctor$Kind) (createFailure instanceof Result.Failure ? null : createFailure);
                if (audioFileDoctor$Kind != null) {
                    audioFileDoctor$Kind2 = audioFileDoctor$Kind;
                }
                String lowerCase = FilesKt.getExtension(file).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                z2 = audioFileDoctor$Kind2.androidCanPlay;
                AudioFileDoctor$Problem audioFileDoctor$Problem3 = AudioFileDoctor$Problem.unsupported;
                if (!z2) {
                    if (num.intValue() == 4001 || num.intValue() == 4002 || num.intValue() == 4005 || num.intValue() == 4004) {
                        return new AudioFileDoctor$Failure(audioFileDoctor$Problem3, Scale$$ExternalSyntheticOutline0.m("“", str, "” uses a sound format the player cannot handle. Convert it to MP3, M4A or FLAC on your laptop."));
                    }
                    String m = Scale$$ExternalSyntheticOutline0.m(num.intValue(), " (Android error ", ")");
                    if (m == null) {
                        m = "";
                    }
                    return new AudioFileDoctor$Failure(audioFileDoctor$Problem2, "“" + str + "” could not be played" + m + ". The file looks damaged or is in a format the phone cannot decode.");
                }
                boolean contains = ArraysKt.contains(audioFileDoctor$Kind2.fileExtensions, lowerCase);
                String str3 = audioFileDoctor$Kind2.displayName;
                if (contains) {
                    str2 = "“" + str + "” is " + str3 + ", and this phone cannot play that format. Convert it to MP3 or M4A on your laptop.";
                } else {
                    str2 = "“" + str + "” is not really " + article(lowerCase) + " file. It is " + str3 + " with " + article(lowerCase) + " name, and this phone cannot play that format. Convert it to MP3 or M4A on your laptop.";
                }
                return new AudioFileDoctor$Failure(audioFileDoctor$Problem3, str2);
            }
        }
        if (createFailure == null) {
            createFailure = audioFileDoctor$Kind2;
        }
        CloseableKt.closeFinally(randomAccessFile, null);
        audioFileDoctor$Kind = (AudioFileDoctor$Kind) (createFailure instanceof Result.Failure ? null : createFailure);
        if (audioFileDoctor$Kind != null) {
        }
        String lowerCase2 = FilesKt.getExtension(file).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        z2 = audioFileDoctor$Kind2.androidCanPlay;
        AudioFileDoctor$Problem audioFileDoctor$Problem32 = AudioFileDoctor$Problem.unsupported;
        if (!z2) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0054, code lost:
    
        return java.lang.Integer.valueOf(r10);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Integer firstMPEGFrame$app_release(MappedByteBuffer mappedByteBuffer, int i) {
        AudioFileDoctor$FrameHeader parseFrame;
        AudioFileDoctor$FrameHeader parseFrame2;
        int limit = mappedByteBuffer.limit();
        if (i >= 0 && i < limit) {
            int min = (int) Math.min(limit - 4, i + 16777216);
            while (i < min) {
                if (mappedByteBuffer.get(i) == -1 && (parseFrame = parseFrame(mappedByteBuffer, i)) != null) {
                    int i2 = parseFrame.length + i;
                    int i3 = 1;
                    while (i3 < 4 && (parseFrame2 = parseFrame(mappedByteBuffer, i2)) != null && parseFrame2.version == parseFrame.version && parseFrame2.layer == parseFrame.layer && parseFrame2.sampleRateIndex == parseFrame.sampleRateIndex) {
                        i2 += parseFrame2.length;
                        i3++;
                    }
                }
                i++;
            }
        }
        return null;
    }

    public static long id3TagEnd(RandomAccessFile randomAccessFile) {
        Long valueOf;
        long length = randomAccessFile.length();
        long j = 0;
        while (true) {
            long j2 = 10;
            long j3 = j + j2;
            if (j3 > length) {
                break;
            }
            byte[] readAt = readAt(randomAccessFile, j, 10);
            if (readAt.length >= 10 && (readAt[0] & 255) == 73 && (readAt[1] & 255) == 68 && (readAt[2] & 255) == 51) {
                int[] iArr = {readAt[6] & 255, readAt[7] & 255, readAt[8] & 255, readAt[9] & 255};
                int i = 0;
                while (true) {
                    if (i >= 4) {
                        long j4 = j3 + ((iArr[0] << 21) | (iArr[1] << 14) | (iArr[2] << 7) | iArr[3]);
                        if ((readAt[5] & 16) != 0) {
                            j4 += j2;
                        }
                        if (j4 <= length) {
                            valueOf = Long.valueOf(j4);
                        }
                    } else {
                        if (iArr[i] >= 128) {
                            break;
                        }
                        i++;
                    }
                }
            }
            valueOf = null;
            if (valueOf == null) {
                break;
            }
            j = valueOf.longValue();
        }
        return j;
    }

    public static AudioFileDoctor$Failure noAccess(String str) {
        return new AudioFileDoctor$Failure(AudioFileDoctor$Problem.unreadable, Scale$$ExternalSyntheticOutline0.m("“", str, "” could not be read. Check that Sonora still has “All files access” in the phone's settings."));
    }

    public static OutputRoute of(String str, int i) {
        OutputKind outputKind;
        String str2;
        switch (i) {
            case 1:
                outputKind = OutputKind.earpiece;
                break;
            case 2:
            case 24:
                outputKind = OutputKind.speaker;
                break;
            case 3:
            case 4:
            case OffsetKt.Right /* 5 */:
            case OffsetKt.End /* 6 */:
            case 19:
                outputKind = OutputKind.wired;
                break;
            case 7:
            case 8:
            case 23:
            case 26:
            case 27:
            case 30:
                outputKind = OutputKind.bluetooth;
                break;
            case OffsetKt.Start /* 9 */:
            case OffsetKt.Left /* 10 */:
            case 29:
                outputKind = OutputKind.hdmi;
                break;
            case 11:
            case 12:
            case 13:
            case 22:
                outputKind = OutputKind.usb;
                break;
            case 14:
            case OffsetKt.Horizontal /* 15 */:
            case 16:
            case 17:
            case 18:
            case 20:
            case 25:
            case 28:
            default:
                outputKind = OutputKind.other;
                break;
            case 21:
                outputKind = OutputKind.car;
                break;
        }
        String obj = StringsKt.trim(str).toString();
        int ordinal = outputKind.ordinal();
        String str3 = ordinal != 0 ? ordinal != 1 ? ordinal != 2 ? obj.length() == 0 ? "Output" : obj : "Headphones" : "Phone Earpiece" : "Phone Speaker";
        int ordinal2 = outputKind.ordinal();
        String name = (ordinal2 == 0 || ordinal2 == 1 || ordinal2 == 2) ? str3 : obj;
        Intrinsics.checkNotNullParameter(name, "name");
        switch (outputKind.ordinal()) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                str2 = "Speaker";
                break;
            case 1:
                str2 = "Earpiece";
                break;
            case 2:
                str2 = "Wired";
                break;
            case 3:
                str2 = "Bluetooth";
                break;
            case 4:
                str2 = "USB";
                break;
            case OffsetKt.Right /* 5 */:
                str2 = "HDMI";
                break;
            case OffsetKt.End /* 6 */:
                str2 = "Car";
                break;
            case 7:
                str2 = "Other";
                break;
            default:
                throw new HttpException();
        }
        return new OutputRoute(outputKind, obj, ErrorCode$EnumUnboxingLocalUtility.m(str2, "|", name), str3);
    }

    public static AudioFileDoctor$FrameHeader parseFrame(MappedByteBuffer mappedByteBuffer, int i) {
        int i2;
        if (i >= 0 && i + 4 <= mappedByteBuffer.limit()) {
            int i3 = mappedByteBuffer.get(i) & 255;
            byte b = mappedByteBuffer.get(i + 1);
            int i4 = b & 255;
            int i5 = mappedByteBuffer.get(i + 2) & 255;
            if (i3 == 255 && (b & 224) == 224) {
                int i6 = (i4 >> 3) & 3;
                int i7 = (i4 >> 1) & 3;
                int i8 = i5 >> 4;
                int i9 = (i5 >> 2) & 3;
                int i10 = (i5 >> 1) & 1;
                if (i6 != 1 && i7 != 0 && i8 != 0 && i8 != 15 && i9 != 3) {
                    int i11 = bitrates[i6 == 3 ? i7 != 2 ? i7 != 3 ? (char) 2 : (char) 0 : (char) 1 : i7 == 3 ? (char) 3 : (char) 4][i8 - 1];
                    int i12 = new int[]{44100, 48000, 32000}[i9];
                    if (i6 == 2) {
                        i12 /= 2;
                    }
                    if (i6 == 0) {
                        i12 /= 4;
                    }
                    if (i7 == 3) {
                        i2 = (((i11 * 12000) / i12) + i10) * 4;
                    } else {
                        i2 = ((i7 != 1 || i6 == 3) ? (i11 * 144000) / i12 : (i11 * 72000) / i12) + i10;
                    }
                    if (i2 < 24) {
                        return null;
                    }
                    return new AudioFileDoctor$FrameHeader(i6, i7, i9, i2);
                }
            }
        }
        return null;
    }

    public static byte[] readAt(RandomAccessFile randomAccessFile, long j, int i) {
        if (j < 0 || j >= randomAccessFile.length()) {
            return new byte[0];
        }
        byte[] bArr = new byte[(int) Math.min(i, randomAccessFile.length() - j)];
        randomAccessFile.seek(j);
        randomAccessFile.readFully(bArr);
        return bArr;
    }

    public static AudioFileDoctor$Kind sniff$app_release(byte[] bArr) {
        if (12 > bArr.length) {
            return null;
        }
        if (sniff$tag(4, "ftyp", bArr)) {
            return AudioFileDoctor$Kind.mp4;
        }
        if (sniff$tag(0, "fLaC", bArr)) {
            return AudioFileDoctor$Kind.flac;
        }
        if (sniff$tag(0, "RIFF", bArr) && sniff$tag(8, "WAVE", bArr)) {
            return AudioFileDoctor$Kind.wav;
        }
        if (sniff$tag(0, "FORM", bArr) && (sniff$tag(8, "AIFF", bArr) || sniff$tag(8, "AIFC", bArr))) {
            return AudioFileDoctor$Kind.aiff;
        }
        if (sniff$tag(0, "caff", bArr)) {
            return AudioFileDoctor$Kind.caf;
        }
        if (sniff$tag(0, "OggS", bArr)) {
            return AudioFileDoctor$Kind.oggOrOpus;
        }
        int i = bArr[0] & 255;
        if (i == 26 && (bArr[1] & 255) == 69 && (bArr[2] & 255) == 223 && (bArr[3] & 255) == 163) {
            return AudioFileDoctor$Kind.webm;
        }
        if (i == 48 && (bArr[1] & 255) == 38 && (bArr[2] & 255) == 178 && (bArr[3] & 255) == 117) {
            return AudioFileDoctor$Kind.wma;
        }
        if (sniff$tag(0, "MAC ", bArr)) {
            return AudioFileDoctor$Kind.monkeysAudio;
        }
        if (sniff$tag(0, "wvpk", bArr)) {
            return AudioFileDoctor$Kind.wavPack;
        }
        if (sniff$tag(0, "DSD ", bArr) || sniff$tag(0, "FRM8", bArr)) {
            return AudioFileDoctor$Kind.dsd;
        }
        if (sniff$tag(0, "MPCK", bArr) || sniff$tag(0, "MP+", bArr)) {
            return AudioFileDoctor$Kind.musepack;
        }
        if (sniff$tag(0, "TTA1", bArr)) {
            return AudioFileDoctor$Kind.trueAudio;
        }
        if (sniff$tag(0, "tBaK", bArr)) {
            return AudioFileDoctor$Kind.tak;
        }
        boolean sniff$tag = sniff$tag(0, "ID3", bArr);
        AudioFileDoctor$Kind audioFileDoctor$Kind = AudioFileDoctor$Kind.mp3;
        if (sniff$tag) {
            return audioFileDoctor$Kind;
        }
        int i2 = bArr[0] & 255;
        if (i2 == 255 && (bArr[1] & 246) == 240) {
            return AudioFileDoctor$Kind.adts;
        }
        if (i2 == 255 && (bArr[1] & 224) == 224) {
            return audioFileDoctor$Kind;
        }
        return null;
    }

    public static final boolean sniff$tag(int i, String str, byte[] bArr) {
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if ((bArr[i + i2] & 255) != str.charAt(i2)) {
                return false;
            }
        }
        return true;
    }
}
