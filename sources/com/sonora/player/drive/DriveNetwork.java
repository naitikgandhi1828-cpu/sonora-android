package com.sonora.player.drive;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.media.MediaMuxer;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.util.Range;
import android.view.Surface;
import androidx.media3.extractor.Ac4Util$SyncFrameInfo;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.LoudnessAnalyzer$measure$2$$ExternalSyntheticLambda0;
import com.sonora.player.drive.VideoAudioExtractor$Failure;
import com.sonora.player.tags.ArtworkChange;
import com.sonora.player.tags.BytesKt;
import com.sonora.player.tags.TagSet;
import com.sonora.player.tags.online.LookupImages;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.http2.Huffman;
import okio.Okio;

/* loaded from: classes.dex */
public final class DriveNetwork {
    public static final DriveNetwork INSTANCE = new DriveNetwork();
    public static final int[] aacRates = {8000, 11025, 12000, 16000, 22050, 24000, 32000, 44100, 48000};
    public static Triple bound;

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0065, code lost:
    
        if (r1.length == 0) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [kotlin.Result$Failure] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void access$carryTags(File file, File file2) {
        byte[] bArr;
        Integer intOrNull;
        int intValue;
        if (BytesKt.canWrite("m4a")) {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                try {
                    mediaMetadataRetriever.setDataSource(file.getPath());
                    String carryTags$text = carryTags$text(mediaMetadataRetriever, 7);
                    String carryTags$text2 = carryTags$text(mediaMetadataRetriever, 2);
                    String carryTags$text3 = carryTags$text(mediaMetadataRetriever, 13);
                    String carryTags$text4 = carryTags$text(mediaMetadataRetriever, 1);
                    String carryTags$text5 = carryTags$text(mediaMetadataRetriever, 6);
                    String carryTags$text6 = carryTags$text(mediaMetadataRetriever, 4);
                    String carryTags$text7 = carryTags$text(mediaMetadataRetriever, 8);
                    TagSet tagSet = new TagSet(carryTags$text, carryTags$text2, carryTags$text3, carryTags$text4, carryTags$text5, carryTags$text6, (carryTags$text7 == null || (intOrNull = StringsKt__StringsJVMKt.toIntOrNull(carryTags$text7)) == null || 1 > (intValue = intOrNull.intValue()) || intValue >= 10000) ? null : intOrNull, null, 3968);
                    byte[] embeddedPicture = mediaMetadataRetriever.getEmbeddedPicture();
                    if (embeddedPicture != null) {
                    }
                    embeddedPicture = null;
                    try {
                        mediaMetadataRetriever.release();
                    } catch (Throwable th) {
                        ResultKt.createFailure(th);
                    }
                    if (embeddedPicture != null) {
                        if (BytesKt.embeddableMimeType(embeddedPicture) != null) {
                            r11 = embeddedPicture;
                        } else {
                            try {
                                bArr = (byte[]) LookupImages.normalizer.invoke(embeddedPicture, 1200);
                            } catch (Throwable th2) {
                                bArr = ResultKt.createFailure(th2);
                            }
                            r11 = bArr instanceof Result.Failure ? null : bArr;
                        }
                    }
                    if (tagSet.isEmpty() && r11 == null) {
                        return;
                    }
                    try {
                        BytesKt.write$3(tagSet, r11 != null ? new ArtworkChange.Replace(r11) : ArtworkChange.Keep.INSTANCE, file2);
                    } catch (Throwable th3) {
                        ResultKt.createFailure(th3);
                    }
                } catch (Throwable th4) {
                    ResultKt.createFailure(th4);
                }
            } catch (Exception unused) {
                mediaMetadataRetriever.release();
            } catch (Throwable th5) {
                try {
                    mediaMetadataRetriever.release();
                } catch (Throwable th6) {
                    ResultKt.createFailure(th6);
                }
                throw th5;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x03bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x03b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02fd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02e1 A[Catch: all -> 0x0299, TryCatch #22 {all -> 0x0299, blocks: (B:53:0x02cc, B:58:0x02e1, B:63:0x02f7, B:64:0x02fc, B:128:0x027c, B:130:0x02b0, B:134:0x029c, B:135:0x02a3, B:173:0x02fd, B:174:0x0302), top: B:52:0x02cc }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x03a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x03dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x03d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x03c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void access$convertSound(File file, File file2, LoudnessAnalyzer$measure$2$$ExternalSyntheticLambda0 loudnessAnalyzer$measure$2$$ExternalSyntheticLambda0) {
        MediaExtractor mediaExtractor;
        int i;
        Throwable th;
        MediaCodec mediaCodec;
        MediaCodec mediaCodec2;
        int i2;
        Integer firstSoundTrack;
        MediaCodec.BufferInfo bufferInfo;
        MediaCodec.BufferInfo bufferInfo2;
        long j;
        Ac4Util$SyncFrameInfo ac4Util$SyncFrameInfo;
        MediaCodec mediaCodec3;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        long nanoTime;
        long j2;
        long j3;
        long j4;
        long j5;
        VideoAudioExtractor$PcmPipe videoAudioExtractor$PcmPipe;
        boolean z5;
        MediaCodec mediaCodec4;
        int dequeueInputBuffer;
        long j6;
        int i4;
        boolean z6;
        MediaCodec.BufferInfo bufferInfo3;
        long j7;
        int i5;
        int i6;
        int dequeueInputBuffer2;
        int i7;
        VideoAudioExtractor$PcmPipe videoAudioExtractor$PcmPipe2;
        MediaMuxer mediaMuxer;
        MediaCodec mediaCodec5;
        MediaExtractor mediaExtractor2 = new MediaExtractor();
        MediaMuxer mediaMuxer2 = null;
        int i8 = 0;
        try {
            mediaExtractor2.setDataSource(file.getPath());
            firstSoundTrack = firstSoundTrack(mediaExtractor2);
            try {
            } catch (Throwable th2) {
                th = th2;
                th = th;
                mediaCodec = null;
                mediaCodec2 = null;
                i2 = i;
                if (i2 != 0) {
                }
                if (mediaMuxer2 != null) {
                }
                if (mediaCodec2 != null) {
                }
                if (mediaCodec2 != null) {
                }
                if (mediaCodec != null) {
                }
                if (mediaCodec != null) {
                }
                try {
                    mediaExtractor.release();
                    throw th;
                } catch (Throwable th3) {
                    ResultKt.createFailure(th3);
                    throw th;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            mediaExtractor = mediaExtractor2;
            i = 0;
        }
        if (firstSoundTrack == null) {
            throw VideoAudioExtractor$Failure.NoSound.INSTANCE;
        }
        int intValue = firstSoundTrack.intValue();
        MediaFormat trackFormat = mediaExtractor2.getTrackFormat(intValue);
        Intrinsics.checkNotNullExpressionValue(trackFormat, "getTrackFormat(...)");
        String string = trackFormat.getString("mime");
        if (string == null) {
            string = "";
        }
        mediaExtractor2.selectTrack(intValue);
        MediaCodec openDecoder = openDecoder(trackFormat, string);
        if (openDecoder == null) {
            throw new VideoAudioExtractor$Failure.CannotSave("This phone can't read the kind of sound it has (" + StringsKt.removePrefix(string, "audio/") + ").");
        }
        try {
            bufferInfo = new MediaCodec.BufferInfo();
            bufferInfo2 = new MediaCodec.BufferInfo();
            j = 0;
            ac4Util$SyncFrameInfo = null;
            mediaCodec3 = null;
            z = false;
            i2 = 0;
            z2 = false;
            z3 = false;
            z4 = false;
            i3 = -1;
            nanoTime = System.nanoTime();
            j2 = 0;
            j3 = 0;
            j4 = 0;
            j5 = Long.MIN_VALUE;
            videoAudioExtractor$PcmPipe = null;
        } catch (Throwable th5) {
            mediaExtractor = mediaExtractor2;
            i = 0;
            mediaCodec2 = openDecoder;
            th = th5;
            mediaCodec = null;
            i2 = i;
            if (i2 != 0) {
            }
            if (mediaMuxer2 != null) {
            }
            if (mediaCodec2 != null) {
            }
            if (mediaCodec2 != null) {
            }
            if (mediaCodec != null) {
            }
            if (mediaCodec != null) {
            }
            mediaExtractor.release();
            throw th;
        }
        while (!z) {
            try {
                loudnessAnalyzer$measure$2$$ExternalSyntheticLambda0.invoke();
                z5 = true;
            } catch (Throwable th6) {
                th = th6;
                mediaExtractor = mediaExtractor2;
                mediaCodec2 = openDecoder;
                th = th;
                mediaCodec = mediaCodec3;
                if (i2 != 0) {
                }
                if (mediaMuxer2 != null) {
                }
                if (mediaCodec2 != null) {
                }
                if (mediaCodec2 != null) {
                }
                if (mediaCodec != null) {
                }
                if (mediaCodec != null) {
                }
                mediaExtractor.release();
                throw th;
            }
            if (!z2) {
                try {
                    dequeueInputBuffer = openDecoder.dequeueInputBuffer(j);
                } catch (Throwable th7) {
                    th = th7;
                    mediaCodec4 = openDecoder;
                }
                if (dequeueInputBuffer >= 0) {
                    ByteBuffer inputBuffer = openDecoder.getInputBuffer(dequeueInputBuffer);
                    if (inputBuffer == null) {
                        mediaCodec4 = openDecoder;
                        throw new VideoAudioExtractor$Failure.CannotSave("");
                    }
                    inputBuffer.clear();
                    int readSampleData = mediaExtractor2.readSampleData(inputBuffer, i8);
                    if (readSampleData < 0) {
                        j6 = j2;
                        mediaCodec4 = openDecoder;
                        i4 = i3;
                        try {
                            openDecoder.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                            z2 = true;
                        } catch (Throwable th8) {
                            th = th8;
                        }
                    } else {
                        mediaCodec4 = openDecoder;
                        j6 = j2;
                        i4 = i3;
                        mediaCodec4.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, Collections.coerceAtLeast(mediaExtractor2.getSampleTime(), j), 0);
                        mediaExtractor2.advance();
                    }
                    z6 = true;
                    if (!z3) {
                        if ((videoAudioExtractor$PcmPipe != null ? videoAudioExtractor$PcmPipe.tail - videoAudioExtractor$PcmPipe.head : 0) < 96000) {
                            mediaCodec2 = mediaCodec4;
                            try {
                                int dequeueOutputBuffer = mediaCodec2.dequeueOutputBuffer(bufferInfo, 5000L);
                                if (dequeueOutputBuffer == -2) {
                                    MediaFormat outputFormat = mediaCodec2.getOutputFormat();
                                    Intrinsics.checkNotNullExpressionValue(outputFormat, "getOutputFormat(...)");
                                    Ac4Util$SyncFrameInfo of = Okio.of(outputFormat);
                                    if (videoAudioExtractor$PcmPipe != null) {
                                        videoAudioExtractor$PcmPipe.setInput(of);
                                    }
                                    ac4Util$SyncFrameInfo = of;
                                    mediaCodec = mediaCodec3;
                                } else {
                                    if (dequeueOutputBuffer >= 0) {
                                        if (bufferInfo.size > 0) {
                                            ByteBuffer outputBuffer = mediaCodec2.getOutputBuffer(dequeueOutputBuffer);
                                            if (outputBuffer == null) {
                                                throw new VideoAudioExtractor$Failure.CannotSave("");
                                            }
                                            if (ac4Util$SyncFrameInfo == null) {
                                                MediaFormat outputFormat2 = mediaCodec2.getOutputFormat(dequeueOutputBuffer);
                                                Intrinsics.checkNotNullExpressionValue(outputFormat2, "getOutputFormat(...)");
                                                ac4Util$SyncFrameInfo = Okio.of(outputFormat2);
                                            }
                                            Ac4Util$SyncFrameInfo ac4Util$SyncFrameInfo2 = ac4Util$SyncFrameInfo;
                                            if (videoAudioExtractor$PcmPipe == null) {
                                                Huffman.Node openEncoder = openEncoder(ac4Util$SyncFrameInfo2);
                                                if (openEncoder == null) {
                                                    throw new VideoAudioExtractor$Failure.CannotSave("This phone couldn't convert the sound.");
                                                }
                                                MediaCodec mediaCodec6 = (MediaCodec) openEncoder.children;
                                                try {
                                                    videoAudioExtractor$PcmPipe2 = new VideoAudioExtractor$PcmPipe(openEncoder.symbol, openEncoder.terminalBitCount);
                                                    videoAudioExtractor$PcmPipe2.setInput(ac4Util$SyncFrameInfo2);
                                                    mediaMuxer = new MediaMuxer(file2.getPath(), 0);
                                                    mediaCodec5 = mediaCodec6;
                                                } catch (Throwable th9) {
                                                    th = th9;
                                                    mediaExtractor = mediaExtractor2;
                                                    mediaCodec = mediaCodec6;
                                                }
                                            } else {
                                                videoAudioExtractor$PcmPipe2 = videoAudioExtractor$PcmPipe;
                                                mediaMuxer = mediaMuxer2;
                                                mediaCodec5 = mediaCodec3;
                                            }
                                            try {
                                                outputBuffer.position(bufferInfo.offset);
                                                outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                                                videoAudioExtractor$PcmPipe2.push(outputBuffer);
                                                ac4Util$SyncFrameInfo = ac4Util$SyncFrameInfo2;
                                            } catch (Throwable th10) {
                                                th = th10;
                                                mediaExtractor = mediaExtractor2;
                                                mediaCodec = mediaCodec5;
                                                mediaMuxer2 = mediaMuxer;
                                            }
                                        } else {
                                            videoAudioExtractor$PcmPipe2 = videoAudioExtractor$PcmPipe;
                                            mediaMuxer = mediaMuxer2;
                                            mediaCodec5 = mediaCodec3;
                                        }
                                        boolean z7 = (bufferInfo.flags & 4) != 0;
                                        mediaCodec2.releaseOutputBuffer(dequeueOutputBuffer, false);
                                        if (z7) {
                                            z3 = true;
                                        }
                                        mediaCodec = mediaCodec5;
                                        mediaMuxer2 = mediaMuxer;
                                        videoAudioExtractor$PcmPipe = videoAudioExtractor$PcmPipe2;
                                    }
                                    mediaCodec = mediaCodec3;
                                    try {
                                        if (mediaCodec != null || videoAudioExtractor$PcmPipe == null || mediaMuxer2 == null) {
                                            bufferInfo3 = bufferInfo;
                                            mediaExtractor = mediaExtractor2;
                                            j7 = j6;
                                            i5 = i4;
                                            i6 = 0;
                                            if (!z3) {
                                                throw new VideoAudioExtractor$Failure.CannotSave("");
                                            }
                                        } else {
                                            if (!z4) {
                                                try {
                                                    if ((videoAudioExtractor$PcmPipe.tail - videoAudioExtractor$PcmPipe.head > 0 || z3) && (dequeueInputBuffer2 = mediaCodec.dequeueInputBuffer(0L)) >= 0) {
                                                        ByteBuffer inputBuffer2 = mediaCodec.getInputBuffer(dequeueInputBuffer2);
                                                        if (inputBuffer2 == null) {
                                                            throw new VideoAudioExtractor$Failure.CannotSave("");
                                                        }
                                                        inputBuffer2.clear();
                                                        int pull = videoAudioExtractor$PcmPipe.pull(inputBuffer2);
                                                        long j8 = (1000000 * j4) / videoAudioExtractor$PcmPipe.sampleRate;
                                                        j4 += pull;
                                                        boolean z8 = z3 && videoAudioExtractor$PcmPipe.tail - videoAudioExtractor$PcmPipe.head == 0;
                                                        mediaCodec.queueInputBuffer(dequeueInputBuffer2, 0, pull * videoAudioExtractor$PcmPipe.channels * 2, j8, z8 ? 4 : 0);
                                                        if (z8) {
                                                            z4 = true;
                                                        }
                                                        z6 = true;
                                                    }
                                                } catch (Throwable th11) {
                                                    th = th11;
                                                    mediaExtractor = mediaExtractor2;
                                                }
                                            }
                                            int dequeueOutputBuffer2 = mediaCodec.dequeueOutputBuffer(bufferInfo, 5000L);
                                            if (dequeueOutputBuffer2 == -2) {
                                                if (i2 == 0) {
                                                    i7 = mediaMuxer2.addTrack(mediaCodec.getOutputFormat());
                                                    mediaMuxer2.start();
                                                    i2 = 1;
                                                } else {
                                                    i7 = i4;
                                                }
                                                bufferInfo3 = bufferInfo;
                                                mediaExtractor = mediaExtractor2;
                                                i5 = i7;
                                                j2 = j6;
                                                i6 = 0;
                                            } else if (dequeueOutputBuffer2 >= 0) {
                                                int i9 = bufferInfo.flags;
                                                if (((i9 & 2) != 0) || bufferInfo.size <= 0 || i2 == 0) {
                                                    bufferInfo3 = bufferInfo;
                                                    mediaExtractor = mediaExtractor2;
                                                    i5 = i4;
                                                    j2 = j6;
                                                } else {
                                                    ByteBuffer outputBuffer2 = mediaCodec.getOutputBuffer(dequeueOutputBuffer2);
                                                    if (outputBuffer2 == null) {
                                                        throw new VideoAudioExtractor$Failure.CannotSave("");
                                                    }
                                                    outputBuffer2.position(bufferInfo.offset);
                                                    outputBuffer2.limit(bufferInfo.offset + bufferInfo.size);
                                                    int i10 = bufferInfo.offset;
                                                    int i11 = bufferInfo.size;
                                                    long j9 = bufferInfo.presentationTimeUs;
                                                    if (j5 == Long.MIN_VALUE) {
                                                        j5 = j9;
                                                    }
                                                    bufferInfo3 = bufferInfo;
                                                    mediaExtractor = mediaExtractor2;
                                                    long coerceAtLeast = Collections.coerceAtLeast(j9 - j5, j6);
                                                    bufferInfo2.set(i10, i11, coerceAtLeast, 1);
                                                    i5 = i4;
                                                    mediaMuxer2.writeSampleData(i5, outputBuffer2, bufferInfo2);
                                                    j3++;
                                                    j2 = coerceAtLeast;
                                                }
                                                i6 = 0;
                                                mediaCodec.releaseOutputBuffer(dequeueOutputBuffer2, false);
                                                if ((i9 & 4) != 0) {
                                                    z = true;
                                                }
                                            } else {
                                                bufferInfo3 = bufferInfo;
                                                mediaExtractor = mediaExtractor2;
                                                j7 = j6;
                                                i5 = i4;
                                                i6 = 0;
                                            }
                                            long nanoTime2 = System.nanoTime();
                                            if (!z5) {
                                                nanoTime = nanoTime2;
                                                mediaCodec3 = mediaCodec;
                                                i8 = i6;
                                                openDecoder = mediaCodec2;
                                                mediaExtractor2 = mediaExtractor;
                                                j = 0;
                                                bufferInfo = bufferInfo3;
                                            } else {
                                                if (nanoTime2 - nanoTime > 30000000000L) {
                                                    throw new VideoAudioExtractor$Failure.CannotSave("");
                                                }
                                                bufferInfo = bufferInfo3;
                                                mediaCodec3 = mediaCodec;
                                                i8 = i6;
                                                openDecoder = mediaCodec2;
                                                mediaExtractor2 = mediaExtractor;
                                                j = 0;
                                            }
                                            i3 = i5;
                                        }
                                        long nanoTime22 = System.nanoTime();
                                        if (!z5) {
                                        }
                                        i3 = i5;
                                    } catch (Throwable th12) {
                                        th = th12;
                                    }
                                    j2 = j7;
                                    z5 = z6;
                                }
                                z6 = true;
                                if (mediaCodec != null) {
                                }
                                bufferInfo3 = bufferInfo;
                                mediaExtractor = mediaExtractor2;
                                j7 = j6;
                                i5 = i4;
                                i6 = 0;
                                if (!z3) {
                                }
                            } catch (Throwable th13) {
                                th = th13;
                            }
                        }
                    }
                    mediaCodec2 = mediaCodec4;
                    mediaCodec = mediaCodec3;
                    if (mediaCodec != null) {
                    }
                    bufferInfo3 = bufferInfo;
                    mediaExtractor = mediaExtractor2;
                    j7 = j6;
                    i5 = i4;
                    i6 = 0;
                    if (!z3) {
                    }
                    th = th8;
                    mediaCodec2 = mediaCodec4;
                    mediaExtractor = mediaExtractor2;
                    mediaCodec = mediaCodec3;
                    th = th;
                    if (i2 != 0 && mediaMuxer2 != null) {
                        try {
                            mediaMuxer2.stop();
                        } catch (Throwable th14) {
                            ResultKt.createFailure(th14);
                        }
                    }
                    if (mediaMuxer2 != null) {
                        try {
                            mediaMuxer2.release();
                        } catch (Throwable th15) {
                            ResultKt.createFailure(th15);
                        }
                    }
                    if (mediaCodec2 != null) {
                        try {
                            mediaCodec2.stop();
                        } catch (Throwable th16) {
                            ResultKt.createFailure(th16);
                        }
                    }
                    if (mediaCodec2 != null) {
                        try {
                            mediaCodec2.release();
                        } catch (Throwable th17) {
                            ResultKt.createFailure(th17);
                        }
                    }
                    if (mediaCodec != null) {
                        try {
                            mediaCodec.stop();
                        } catch (Throwable th18) {
                            ResultKt.createFailure(th18);
                        }
                    }
                    if (mediaCodec != null) {
                        try {
                            mediaCodec.release();
                        } catch (Throwable th19) {
                            ResultKt.createFailure(th19);
                        }
                    }
                    mediaExtractor.release();
                    throw th;
                }
            }
            mediaCodec4 = openDecoder;
            j6 = j2;
            i4 = i3;
            z6 = false;
            if (!z3) {
            }
            mediaCodec2 = mediaCodec4;
            mediaCodec = mediaCodec3;
            if (mediaCodec != null) {
            }
            bufferInfo3 = bufferInfo;
            mediaExtractor = mediaExtractor2;
            j7 = j6;
            i5 = i4;
            i6 = 0;
            if (!z3) {
            }
        }
        mediaExtractor = mediaExtractor2;
        int i12 = i8;
        mediaCodec2 = openDecoder;
        if (i2 == 0 || j3 == 0) {
            try {
                throw new VideoAudioExtractor$Failure.CannotSave("");
            } catch (Throwable th20) {
                th = th20;
                th = th;
                mediaCodec = mediaCodec3;
                if (i2 != 0) {
                    mediaMuxer2.stop();
                }
                if (mediaMuxer2 != null) {
                }
                if (mediaCodec2 != null) {
                }
                if (mediaCodec2 != null) {
                }
                if (mediaCodec != null) {
                }
                if (mediaCodec != null) {
                }
                mediaExtractor.release();
                throw th;
            }
        }
        if (mediaMuxer2 != null) {
            try {
                mediaMuxer2.stop();
            } catch (Throwable th21) {
                th = th21;
                i2 = i12;
                mediaCodec = mediaCodec3;
                if (i2 != 0) {
                }
                if (mediaMuxer2 != null) {
                }
                if (mediaCodec2 != null) {
                }
                if (mediaCodec2 != null) {
                }
                if (mediaCodec != null) {
                }
                if (mediaCodec != null) {
                }
                mediaExtractor.release();
                throw th;
            }
        }
        if (mediaMuxer2 != null) {
            try {
                mediaMuxer2.release();
            } catch (Throwable th22) {
                ResultKt.createFailure(th22);
            }
        }
        try {
            mediaCodec2.stop();
        } catch (Throwable th23) {
            ResultKt.createFailure(th23);
        }
        try {
            mediaCodec2.release();
        } catch (Throwable th24) {
            ResultKt.createFailure(th24);
        }
        if (mediaCodec3 != null) {
            try {
                mediaCodec3.stop();
            } catch (Throwable th25) {
                ResultKt.createFailure(th25);
            }
        }
        if (mediaCodec3 != null) {
            try {
                mediaCodec3.release();
            } catch (Throwable th26) {
                ResultKt.createFailure(th26);
            }
        }
        try {
            mediaExtractor.release();
        } catch (Throwable th27) {
            ResultKt.createFailure(th27);
        }
    }

    public static final void access$copySound(File file, File file2, LoudnessAnalyzer$measure$2$$ExternalSyntheticLambda0 loudnessAnalyzer$measure$2$$ExternalSyntheticLambda0) {
        Object createFailure;
        int intValue;
        MediaExtractor mediaExtractor = new MediaExtractor();
        MediaMuxer mediaMuxer = null;
        boolean z = false;
        try {
            mediaExtractor.setDataSource(file.getPath());
            Integer firstSoundTrack = firstSoundTrack(mediaExtractor);
            if (firstSoundTrack == null) {
                throw VideoAudioExtractor$Failure.NoSound.INSTANCE;
            }
            int intValue2 = firstSoundTrack.intValue();
            MediaFormat trackFormat = mediaExtractor.getTrackFormat(intValue2);
            Intrinsics.checkNotNullExpressionValue(trackFormat, "getTrackFormat(...)");
            mediaExtractor.selectTrack(intValue2);
            MediaMuxer mediaMuxer2 = new MediaMuxer(file2.getPath(), 0);
            try {
                int addTrack = mediaMuxer2.addTrack(trackFormat);
                mediaMuxer2.start();
                try {
                    if (trackFormat.containsKey("max-input-size")) {
                        try {
                            createFailure = Integer.valueOf(trackFormat.getInteger("max-input-size"));
                        } catch (Throwable th) {
                            createFailure = ResultKt.createFailure(th);
                        }
                        if (createFailure instanceof Result.Failure) {
                            createFailure = 0;
                        }
                        intValue = ((Number) createFailure).intValue();
                    } else {
                        intValue = 0;
                    }
                    ByteBuffer allocate = ByteBuffer.allocate(Collections.coerceIn(intValue, 65536, 8388608));
                    MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                    long j = 0;
                    long j2 = 0;
                    long j3 = 0;
                    long j4 = Long.MIN_VALUE;
                    while (true) {
                        loudnessAnalyzer$measure$2$$ExternalSyntheticLambda0.invoke();
                        long sampleSize = mediaExtractor.getSampleSize();
                        if (sampleSize < j) {
                            break;
                        }
                        if (sampleSize > allocate.capacity()) {
                            if (sampleSize > 16777216) {
                                throw new VideoAudioExtractor$Failure.CannotSave("");
                            }
                            allocate = ByteBuffer.allocate((int) sampleSize);
                        }
                        allocate.clear();
                        int readSampleData = mediaExtractor.readSampleData(allocate, 0);
                        if (readSampleData < 0) {
                            break;
                        }
                        if (readSampleData > 0) {
                            long sampleTime = mediaExtractor.getSampleTime();
                            long j5 = j4 == Long.MIN_VALUE ? sampleTime : j4;
                            long coerceAtLeast = Collections.coerceAtLeast(sampleTime - j5, j2);
                            bufferInfo.set(0, readSampleData, coerceAtLeast, 1);
                            mediaMuxer2.writeSampleData(addTrack, allocate, bufferInfo);
                            j3++;
                            j4 = j5;
                            j2 = coerceAtLeast;
                        }
                        if (!mediaExtractor.advance()) {
                            break;
                        } else {
                            j = 0;
                        }
                    }
                    if (j3 == 0) {
                        throw new VideoAudioExtractor$Failure.CannotSave("");
                    }
                    mediaMuxer2.stop();
                    try {
                        mediaMuxer2.release();
                    } catch (Throwable th2) {
                        ResultKt.createFailure(th2);
                    }
                    try {
                        mediaExtractor.release();
                    } catch (Throwable th3) {
                        ResultKt.createFailure(th3);
                    }
                } catch (Throwable th4) {
                    th = th4;
                    mediaMuxer = mediaMuxer2;
                    z = true;
                    Throwable th5 = th;
                    if (z && mediaMuxer != null) {
                        try {
                            mediaMuxer.stop();
                        } catch (Throwable th6) {
                            ResultKt.createFailure(th6);
                        }
                    }
                    if (mediaMuxer != null) {
                        try {
                            mediaMuxer.release();
                        } catch (Throwable th7) {
                            ResultKt.createFailure(th7);
                        }
                    }
                    try {
                        mediaExtractor.release();
                        throw th5;
                    } catch (Throwable th8) {
                        ResultKt.createFailure(th8);
                        throw th5;
                    }
                }
            } catch (Throwable th9) {
                th = th9;
                mediaMuxer = mediaMuxer2;
            }
        } catch (Throwable th10) {
            th = th10;
        }
    }

    public static boolean canCopy(MediaFormat mediaFormat) {
        Object createFailure;
        boolean z = false;
        if (!Intrinsics.areEqual(mediaFormat.getString("mime"), "audio/mp4a-latm") || !mediaFormat.containsKey("csd-0")) {
            return false;
        }
        if (mediaFormat.containsKey("is-adts")) {
            try {
                createFailure = Integer.valueOf(mediaFormat.getInteger("is-adts"));
            } catch (Throwable th) {
                createFailure = ResultKt.createFailure(th);
            }
            if (createFailure instanceof Result.Failure) {
                createFailure = 0;
            }
            if (((Number) createFailure).intValue() == 1) {
                z = true;
            }
        }
        return !z;
    }

    public static final String carryTags$text(MediaMetadataRetriever mediaMetadataRetriever, int i) {
        String obj;
        String extractMetadata = mediaMetadataRetriever.extractMetadata(i);
        if (extractMetadata == null || (obj = StringsKt.trim(extractMetadata).toString()) == null || obj.length() <= 0) {
            return null;
        }
        return obj;
    }

    public static Integer firstSoundTrack(MediaExtractor mediaExtractor) {
        Object createFailure;
        int trackCount = mediaExtractor.getTrackCount();
        int i = 0;
        while (true) {
            if (i >= trackCount) {
                return null;
            }
            try {
                createFailure = mediaExtractor.getTrackFormat(i).getString("mime");
            } catch (Throwable th) {
                createFailure = ResultKt.createFailure(th);
            }
            String str = (String) (createFailure instanceof Result.Failure ? null : createFailure);
            if (str != null && StringsKt__StringsJVMKt.startsWith(str, "audio/", false)) {
                return Integer.valueOf(i);
            }
            i++;
        }
    }

    public static MediaCodec openDecoder(MediaFormat mediaFormat, final String str) {
        Object createFailure;
        Object obj;
        final int i = 1;
        final int i2 = 0;
        try {
            createFailure = new MediaCodecList(0).findDecoderForFormat(mediaFormat);
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        if (createFailure instanceof Result.Failure) {
            createFailure = null;
        }
        final String str2 = (String) createFailure;
        Iterator it = ArraysKt.filterNotNull(new Function0[]{str2 != null ? new Function0() { // from class: com.sonora.player.drive.VideoAudioExtractor$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                        return MediaCodec.createByCodecName(str2);
                    default:
                        return MediaCodec.createDecoderByType(str2);
                }
            }
        } : null, new Function0() { // from class: com.sonora.player.drive.VideoAudioExtractor$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                        return MediaCodec.createByCodecName(str);
                    default:
                        return MediaCodec.createDecoderByType(str);
                }
            }
        }}).iterator();
        while (it.hasNext()) {
            try {
                obj = ((Function0) it.next()).invoke();
                try {
                    ((MediaCodec) obj).configure(mediaFormat, (Surface) null, (MediaCrypto) null, 0);
                    ((MediaCodec) obj).start();
                    return (MediaCodec) obj;
                } catch (Exception unused) {
                    try {
                        MediaCodec mediaCodec = (MediaCodec) obj;
                        if (mediaCodec != null) {
                            mediaCodec.release();
                        }
                    } catch (Throwable th2) {
                        ResultKt.createFailure(th2);
                    }
                }
            } catch (Exception unused2) {
                obj = null;
            }
        }
        return null;
    }

    public static Huffman.Node openEncoder(Ac4Util$SyncFrameInfo ac4Util$SyncFrameInfo) {
        MediaCodec mediaCodec;
        MediaCodecInfo.AudioCapabilities audioCapabilities;
        Range<Integer> bitrateRange;
        Integer num;
        int i = ac4Util$SyncFrameInfo.frameSize <= 1 ? 1 : 2;
        int[] iArr = aacRates;
        int i2 = ac4Util$SyncFrameInfo.sampleRate;
        if (!ArraysKt.contains(iArr, i2)) {
            if (i2 > 48000) {
                if (i2 % 44100 == 0) {
                    i2 = 44100;
                }
                i2 = 48000;
            } else {
                int i3 = 0;
                while (true) {
                    if (i3 >= 9) {
                        num = null;
                        break;
                    }
                    int i4 = iArr[i3];
                    if (i4 >= i2) {
                        num = Integer.valueOf(i4);
                        break;
                    }
                    i3++;
                }
                if (num != null) {
                    i2 = num.intValue();
                }
                i2 = 48000;
            }
        }
        Iterator it = CollectionsKt.toList(CollectionsKt.toMutableSet(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(i2), 48000, 44100}))).iterator();
        while (it.hasNext()) {
            int intValue = ((Number) it.next()).intValue();
            try {
                mediaCodec = MediaCodec.createEncoderByType("audio/mp4a-latm");
            } catch (Exception unused) {
                mediaCodec = null;
            }
            try {
                audioCapabilities = mediaCodec.getCodecInfo().getCapabilitiesForType("audio/mp4a-latm").getAudioCapabilities();
            } catch (Exception unused2) {
                if (mediaCodec != null) {
                    try {
                        mediaCodec.release();
                    } catch (Throwable th) {
                        ResultKt.createFailure(th);
                    }
                }
            }
            if (audioCapabilities == null || audioCapabilities.isSampleRateSupported(intValue)) {
                int min = Math.min(i == 1 ? 128000 : 256000, (int) ((((intValue * i) * 6) * 9) / 10));
                if (audioCapabilities != null && (bitrateRange = audioCapabilities.getBitrateRange()) != null) {
                    min = bitrateRange.clamp(Integer.valueOf(min)).intValue();
                }
                MediaFormat createAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", intValue, i);
                Intrinsics.checkNotNullExpressionValue(createAudioFormat, "createAudioFormat(...)");
                createAudioFormat.setInteger("aac-profile", 2);
                createAudioFormat.setInteger("bitrate", min);
                createAudioFormat.setInteger("max-input-size", 65536);
                mediaCodec.configure(createAudioFormat, (Surface) null, (MediaCrypto) null, 1);
                mediaCodec.start();
                return new Huffman.Node(mediaCodec, intValue, i);
            }
            mediaCodec.release();
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0045, code lost:
    
        if (r3.hasCapability(11) != false) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Network wifiNetwork(Context context) {
        Object obj;
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object systemService = context.getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager != null && (activeNetwork = connectivityManager.getActiveNetwork()) != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null && networkCapabilities.hasTransport(1) && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16)) {
                obj = activeNetwork;
            }
            obj = null;
        } catch (Throwable th) {
            obj = ResultKt.createFailure(th);
        }
        return (Network) (obj instanceof Result.Failure ? null : obj);
    }
}
