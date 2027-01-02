package coil.memory;

import android.graphics.Bitmap;
import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.Surface;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableDoubleState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.unit.DensityKt;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.BitmapLoader;
import androidx.media3.common.util.ColorParser;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet$$ExternalSyntheticLambda0;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.Util;
import androidx.media3.common.util.Util$$ExternalSyntheticLambda5;
import androidx.media3.datasource.DataSourceBitmapLoader;
import androidx.media3.decoder.CryptoInfo;
import androidx.media3.exoplayer.drm.DefaultDrmSession;
import androidx.media3.exoplayer.drm.ExoMediaDrm;
import androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecAdapter$Factory$$ExternalSyntheticLambda0;
import androidx.media3.exoplayer.mediacodec.AsynchronousMediaCodecBufferEnqueuer;
import androidx.media3.exoplayer.mediacodec.MediaCodecAdapter;
import androidx.media3.exoplayer.mediacodec.MediaCodecInfo;
import androidx.media3.exoplayer.mediacodec.SynchronousMediaCodecAdapter$$ExternalSyntheticLambda0;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.video.MediaCodecVideoRenderer;
import androidx.media3.exoplayer.video.VideoFrameReleaseControl;
import androidx.media3.exoplayer.video.VideoFrameRenderControl;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.BinarySearchSeeker$TimestampSearchResult;
import androidx.media3.extractor.BinarySearchSeeker$TimestampSeeker;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.VorbisBitArray;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.text.webvtt.WebvttCssParser;
import androidx.media3.extractor.text.webvtt.WebvttCssStyle;
import androidx.media3.extractor.text.webvtt.WebvttCueInfo;
import androidx.media3.extractor.text.webvtt.WebvttCueParser;
import androidx.media3.extractor.text.webvtt.WebvttParserUtil;
import androidx.media3.extractor.ts.PsBinarySearchSeeker;
import androidx.media3.extractor.ts.PsDurationReader;
import androidx.media3.extractor.ts.SectionPayloadReader;
import androidx.media3.extractor.ts.SectionReader;
import androidx.media3.extractor.ts.TsExtractor;
import androidx.media3.extractor.ts.TsPayloadReader;
import androidx.media3.session.DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0;
import androidx.media3.session.LibraryResult;
import androidx.media3.session.MediaControllerImplBase;
import androidx.media3.session.MediaLibraryService$LibraryParams;
import androidx.media3.session.MediaSession$MediaItemsWithStartPosition;
import coil.ImageLoader$Builder;
import coil.request.Parameters;
import coil.util.Bitmaps;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.signin.zaa;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.zzw;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.drive.DriveLibraryPaths;
import com.sonora.player.library.FolderRoot;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.Track;
import com.sonora.player.tags.online.LookupResponse;
import com.sonora.player.tags.online.OkHttpLookupFetcher;
import com.sonora.player.ui.browse.RootViewKt$$ExternalSyntheticLambda4;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.ResultKt;
import kotlin.collections.EmptySet;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CancellableContinuationImpl;
import okhttp3.Callback;
import okhttp3.Dispatcher;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import okio.Buffer;
import okio.BufferedSource;
import okio.Path;

/* loaded from: classes.dex */
public class RealStrongMemoryCache implements MediaCodecAdapter.Factory, MediaCodecAdapter, SubtitleParser, BinarySearchSeeker$TimestampSeeker, SectionPayloadReader, BitmapLoader, FutureCallback, StrongMemoryCache, OnCompleteListener, Callback {
    public final /* synthetic */ int $r8$classId;
    public Object cache;
    public Object weakMemoryCache;

    public final class InternalValue {
        public final Bitmap bitmap;
        public final Map extras;
        public final int size;

        public InternalValue(Bitmap bitmap, Map map, int i) {
            this.bitmap = bitmap;
            this.extras = map;
            this.size = i;
        }
    }

    public /* synthetic */ RealStrongMemoryCache(int i, char c) {
        this.$r8$classId = i;
    }

    public void add(Object obj, String str) {
        ((ArrayList) this.weakMemoryCache).add(ErrorCode$EnumUnboxingLocalUtility.m(str, "=", String.valueOf(obj)));
    }

    public void consume(long j, ParsableByteArray parsableByteArray) {
        if (parsableByteArray.bytesLeft() < 9) {
            return;
        }
        int readInt = parsableByteArray.readInt();
        int readInt2 = parsableByteArray.readInt();
        int readUnsignedByte = parsableByteArray.readUnsignedByte();
        if (readInt == 434 && readInt2 == 1195456820 && readUnsignedByte == 3) {
            AacUtil.consumeCcData(j, parsableByteArray, (TrackOutput[]) this.cache);
        }
    }

    public void createTracks(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        int i = 0;
        while (true) {
            TrackOutput[] trackOutputArr = (TrackOutput[]) this.cache;
            if (i >= trackOutputArr.length) {
                return;
            }
            trackIdGenerator.generateNewId();
            trackIdGenerator.maybeThrowUninitializedError();
            TrackOutput track = extractorOutput.track(trackIdGenerator.trackId, 3);
            Format format = (Format) ((List) this.weakMemoryCache).get(i);
            String str = format.sampleMimeType;
            Log.checkArgument("Invalid closed caption MIME type provided: " + str, "application/cea-608".equals(str) || "application/cea-708".equals(str));
            Format.Builder builder = new Format.Builder();
            trackIdGenerator.maybeThrowUninitializedError();
            builder.id = trackIdGenerator.formatId;
            builder.sampleMimeType = MimeTypes.normalizeMimeType(str);
            builder.selectionFlags = format.selectionFlags;
            builder.language = format.language;
            builder.accessibilityChannel = format.accessibilityChannel;
            builder.initializationData = format.initializationData;
            track.format(new Format(builder));
            trackOutputArr[i] = track;
            i++;
        }
    }

    @Override // androidx.media3.common.util.BitmapLoader
    public ListenableFuture decodeBitmap(byte[] bArr) {
        byte[] bArr2;
        ImageLoader$Builder imageLoader$Builder = (ImageLoader$Builder) this.cache;
        if (imageLoader$Builder != null && (bArr2 = (byte[]) imageLoader$Builder.applicationContext) != null && Arrays.equals(bArr2, bArr)) {
            ListenableFuture listenableFuture = (ListenableFuture) ((ImageLoader$Builder) this.cache).options;
            Log.checkStateNotNull(listenableFuture);
            return listenableFuture;
        }
        ListenableFuture decodeBitmap = ((DataSourceBitmapLoader) this.weakMemoryCache).decodeBitmap(bArr);
        ImageLoader$Builder imageLoader$Builder2 = new ImageLoader$Builder();
        imageLoader$Builder2.applicationContext = bArr;
        imageLoader$Builder2.defaults = null;
        imageLoader$Builder2.options = decodeBitmap;
        this.cache = imageLoader$Builder2;
        return decodeBitmap;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public int dequeueInputBufferIndex() {
        return ((MediaCodec) this.weakMemoryCache).dequeueInputBuffer(0L);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public int dequeueOutputBufferIndex(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = ((MediaCodec) this.weakMemoryCache).dequeueOutputBuffer(bufferInfo, 0L);
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public void detachOutputSurface() {
        ((MediaCodec) this.weakMemoryCache).detachOutputSurface();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public void flush() {
        ((MediaCodec) this.weakMemoryCache).flush();
    }

    @Override // coil.memory.StrongMemoryCache
    public MemoryCache$Value get(MemoryCache$Key memoryCache$Key) {
        InternalValue internalValue = (InternalValue) ((RealStrongMemoryCache$cache$1) this.cache).get(memoryCache$Key);
        if (internalValue != null) {
            return new MemoryCache$Value(internalValue.bitmap, internalValue.extras);
        }
        return null;
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public int getCueReplacementBehavior() {
        return 1;
    }

    public Extractor getExtractor(Object... objArr) {
        Constructor constructor;
        synchronized (((AtomicBoolean) this.cache)) {
            if (!((AtomicBoolean) this.cache).get()) {
                try {
                    constructor = ((DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0) this.weakMemoryCache).getConstructor();
                } catch (ClassNotFoundException unused) {
                    ((AtomicBoolean) this.cache).set(true);
                } catch (Exception e) {
                    throw new RuntimeException("Error instantiating extension", e);
                }
            }
            constructor = null;
        }
        if (constructor == null) {
            return null;
        }
        try {
            return (Extractor) constructor.newInstance(objArr);
        } catch (Exception e2) {
            throw new IllegalStateException("Unexpected error creating extractor", e2);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public ByteBuffer getInputBuffer(int i) {
        return ((MediaCodec) this.weakMemoryCache).getInputBuffer(i);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public ByteBuffer getOutputBuffer(int i) {
        return ((MediaCodec) this.weakMemoryCache).getOutputBuffer(i);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public MediaFormat getOutputFormat() {
        return ((MediaCodec) this.weakMemoryCache).getOutputFormat();
    }

    public Object getValue(KProperty property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return ((ParcelableSnapshotMutableState) this.cache).getValue();
    }

    @Override // androidx.media3.extractor.ts.SectionPayloadReader
    public void init(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
    }

    public DriveLibraryPaths knownPaths() {
        FolderRoot appFolderRoot = ((MediaLibrary) this.weakMemoryCache).appFolderRoot("Google Drive");
        if (appFolderRoot == null) {
            EmptySet emptySet = EmptySet.INSTANCE;
            return new DriveLibraryPaths(emptySet, emptySet);
        }
        MediaLibrary mediaLibrary = (MediaLibrary) this.weakMemoryCache;
        String rootId = appFolderRoot.id;
        Intrinsics.checkNotNullParameter(rootId, "rootId");
        mediaLibrary.getMergedGroups();
        HashSet hashSet = new HashSet();
        ListIterator listIterator = mediaLibrary._tracks.getReadable$runtime_release().list.listIterator(0);
        while (listIterator.hasNext()) {
            Track track = (Track) listIterator.next();
            if (Intrinsics.areEqual(track.rootId, rootId)) {
                hashSet.add(track.relativePath);
            }
        }
        HashSet hashSet2 = new HashSet();
        for (Track track2 : mediaLibrary.hiddenTracks) {
            if (Intrinsics.areEqual(track2.rootId, rootId) && !hashSet.contains(track2.relativePath)) {
                hashSet2.add(track2.relativePath);
            }
        }
        return new DriveLibraryPaths(hashSet, hashSet2);
    }

    @Override // androidx.media3.common.util.BitmapLoader
    public ListenableFuture loadBitmap(Uri uri) {
        Uri uri2;
        ImageLoader$Builder imageLoader$Builder = (ImageLoader$Builder) this.cache;
        if (imageLoader$Builder != null && (uri2 = (Uri) imageLoader$Builder.defaults) != null && uri2.equals(uri)) {
            ListenableFuture listenableFuture = (ListenableFuture) ((ImageLoader$Builder) this.cache).options;
            Log.checkStateNotNull(listenableFuture);
            return listenableFuture;
        }
        ListenableFuture loadBitmap = ((DataSourceBitmapLoader) this.weakMemoryCache).loadBitmap(uri);
        ImageLoader$Builder imageLoader$Builder2 = new ImageLoader$Builder();
        imageLoader$Builder2.applicationContext = null;
        imageLoader$Builder2.defaults = uri;
        imageLoader$Builder2.options = loadBitmap;
        this.cache = imageLoader$Builder2;
        return loadBitmap;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(zzw zzwVar) {
        ((Map) ((RealStrongMemoryCache) this.cache).cache).remove((TaskCompletionSource) this.weakMemoryCache);
    }

    @Override // okhttp3.Callback
    public void onFailure(RealCall call, IOException iOException) {
        Intrinsics.checkNotNullParameter(call, "call");
        CancellableContinuationImpl cancellableContinuationImpl = (CancellableContinuationImpl) this.weakMemoryCache;
        if (cancellableContinuationImpl.isCancelled()) {
            return;
        }
        cancellableContinuationImpl.resumeWith(ResultKt.createFailure(OkHttpLookupFetcher.access$failure((OkHttpLookupFetcher) this.cache, iOException)));
    }

    public void onProvisionError(Exception exc, boolean z) {
        this.cache = null;
        HashSet hashSet = (HashSet) this.weakMemoryCache;
        ImmutableList copyOf = ImmutableList.copyOf((Collection) hashSet);
        hashSet.clear();
        ImmutableList.Itr listIterator = copyOf.listIterator(0);
        while (listIterator.hasNext()) {
            DefaultDrmSession defaultDrmSession = (DefaultDrmSession) listIterator.next();
            defaultDrmSession.getClass();
            defaultDrmSession.onError(exc, z ? 1 : 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    @Override // okhttp3.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onResponse(RealCall call, Response response) {
        byte[] bArr;
        BufferedSource source;
        OkHttpLookupFetcher okHttpLookupFetcher = (OkHttpLookupFetcher) this.cache;
        CancellableContinuationImpl cancellableContinuationImpl = (CancellableContinuationImpl) this.weakMemoryCache;
        Intrinsics.checkNotNullParameter(call, "call");
        try {
            try {
                int i = response.code;
                okHttpLookupFetcher.getClass();
                ResponseBody responseBody = response.body;
                if (responseBody != null && (source = responseBody.source()) != null) {
                    Buffer buffer = new Buffer();
                    while (source.read(buffer, 65536L) >= 0) {
                        if (buffer.size > 50331648) {
                            throw new IOException("response is too large");
                        }
                    }
                    bArr = buffer.readByteArray(buffer.size);
                    LookupResponse lookupResponse = new LookupResponse(i, bArr);
                    CloseableKt.closeFinally(response, null);
                    if (cancellableContinuationImpl.isCancelled()) {
                        cancellableContinuationImpl.resumeWith(lookupResponse);
                        return;
                    }
                    return;
                }
                bArr = new byte[0];
                LookupResponse lookupResponse2 = new LookupResponse(i, bArr);
                CloseableKt.closeFinally(response, null);
                if (cancellableContinuationImpl.isCancelled()) {
                }
            } finally {
            }
        } catch (IOException e) {
            if (cancellableContinuationImpl.isCancelled()) {
                return;
            }
            cancellableContinuationImpl.resumeWith(ResultKt.createFailure(OkHttpLookupFetcher.access$failure(okHttpLookupFetcher, e)));
        }
    }

    @Override // androidx.media3.extractor.BinarySearchSeeker$TimestampSeeker
    public void onSeekFinished() {
        byte[] bArr = Util.EMPTY_BYTE_ARRAY;
        ParsableByteArray parsableByteArray = (ParsableByteArray) this.cache;
        parsableByteArray.getClass();
        parsableByteArray.reset(bArr.length, bArr);
    }

    @Override // com.google.common.util.concurrent.FutureCallback
    public void onSuccess(Object obj) {
        MediaSession$MediaItemsWithStartPosition mediaSession$MediaItemsWithStartPosition = (MediaSession$MediaItemsWithStartPosition) obj;
        boolean isEmpty = mediaSession$MediaItemsWithStartPosition.mediaItems.isEmpty();
        SettableFuture settableFuture = (SettableFuture) this.weakMemoryCache;
        MediaLibraryService$LibraryParams mediaLibraryService$LibraryParams = (MediaLibraryService$LibraryParams) this.cache;
        if (isEmpty) {
            settableFuture.set(LibraryResult.ofError(-2, mediaLibraryService$LibraryParams));
            return;
        }
        ImmutableList immutableList = mediaSession$MediaItemsWithStartPosition.mediaItems;
        settableFuture.set(LibraryResult.ofItemList(ImmutableList.of(immutableList.get(Math.max(0, Math.min(mediaSession$MediaItemsWithStartPosition.startIndex, immutableList.size() - 1)))), mediaLibraryService$LibraryParams));
    }

    /* JADX WARN: Code restructure failed: missing block: B:212:0x039c, code lost:
    
        r1.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x0114, code lost:
    
        if (")".equals(androidx.media3.extractor.text.webvtt.WebvttCssParser.parseNextToken(r8, r11)) == false) goto L36;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.media3.extractor.text.SubtitleParser
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void parse(byte[] bArr, int i, int i2, SubtitleParser.OutputOptions outputOptions, Consumer consumer) {
        WebvttCueInfo parseCue;
        String str;
        String sb;
        char c;
        int i3;
        RealStrongMemoryCache realStrongMemoryCache = this;
        boolean z = false;
        int i4 = -1;
        int i5 = 2;
        int i6 = 1;
        ParsableByteArray parsableByteArray = (ParsableByteArray) realStrongMemoryCache.weakMemoryCache;
        parsableByteArray.reset(i + i2, bArr);
        parsableByteArray.setPosition(i);
        ArrayList arrayList = new ArrayList();
        try {
            WebvttParserUtil.validateWebvttHeaderLine(parsableByteArray);
            while (!TextUtils.isEmpty(parsableByteArray.readLine(StandardCharsets.UTF_8))) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int i7 = z ? 1 : 0;
                int i8 = i4;
                while (i8 == i4) {
                    i7 = parsableByteArray.position;
                    String readLine = parsableByteArray.readLine(StandardCharsets.UTF_8);
                    i8 = readLine == null ? z ? 1 : 0 : "STYLE".equals(readLine) ? i5 : readLine.startsWith("NOTE") ? i6 : 3;
                }
                parsableByteArray.setPosition(i7);
                if (i8 == 0) {
                    ImageLoader$Builder imageLoader$Builder = new ImageLoader$Builder();
                    imageLoader$Builder.applicationContext = Collections.unmodifiableList(new ArrayList(arrayList2));
                    imageLoader$Builder.defaults = new long[arrayList2.size() * 2];
                    for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                        WebvttCueInfo webvttCueInfo = (WebvttCueInfo) arrayList2.get(i9);
                        int i10 = i9 * 2;
                        long[] jArr = (long[]) imageLoader$Builder.defaults;
                        jArr[i10] = webvttCueInfo.startTimeUs;
                        jArr[i10 + 1] = webvttCueInfo.endTimeUs;
                    }
                    long[] jArr2 = (long[]) imageLoader$Builder.defaults;
                    long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
                    imageLoader$Builder.options = copyOf;
                    Arrays.sort(copyOf);
                    DensityKt.toCuesWithTiming(imageLoader$Builder, outputOptions, consumer);
                    return;
                }
                if (i8 == i6) {
                    while (!TextUtils.isEmpty(parsableByteArray.readLine(StandardCharsets.UTF_8))) {
                    }
                } else {
                    String str2 = null;
                    if (i8 == i5) {
                        if (!arrayList2.isEmpty()) {
                            throw new IllegalArgumentException("A style block was found after the first cue.");
                        }
                        parsableByteArray.readLine(StandardCharsets.UTF_8);
                        WebvttCssParser webvttCssParser = (WebvttCssParser) realStrongMemoryCache.cache;
                        StringBuilder sb2 = webvttCssParser.stringBuilder;
                        sb2.setLength(z ? 1 : 0);
                        int i11 = parsableByteArray.position;
                        while (!TextUtils.isEmpty(parsableByteArray.readLine(StandardCharsets.UTF_8))) {
                        }
                        byte[] bArr2 = parsableByteArray.data;
                        int i12 = parsableByteArray.position;
                        ParsableByteArray parsableByteArray2 = webvttCssParser.styleInput;
                        parsableByteArray2.reset(i12, bArr2);
                        parsableByteArray2.setPosition(i11);
                        ArrayList arrayList3 = new ArrayList();
                        boolean z2 = z;
                        while (true) {
                            WebvttCssParser.skipWhitespaceAndComments(parsableByteArray2);
                            if (parsableByteArray2.bytesLeft() >= 5 && "::cue".equals(parsableByteArray2.readString(5, StandardCharsets.UTF_8))) {
                                int i13 = parsableByteArray2.position;
                                String parseNextToken = WebvttCssParser.parseNextToken(parsableByteArray2, sb2);
                                if (parseNextToken != null) {
                                    if ("{".equals(parseNextToken)) {
                                        parsableByteArray2.setPosition(i13);
                                        str = "";
                                    } else if ("(".equals(parseNextToken)) {
                                        int i14 = parsableByteArray2.position;
                                        int i15 = parsableByteArray2.limit;
                                        int i16 = z2 ? 1 : 0;
                                        while (i14 < i15 && i16 == 0) {
                                            int i17 = i14 + 1;
                                            i16 = ((char) parsableByteArray2.data[i14]) == ')' ? i6 : z2 ? 1 : 0;
                                            i14 = i17;
                                        }
                                        str = parsableByteArray2.readString((i14 + i4) - parsableByteArray2.position, StandardCharsets.UTF_8).trim();
                                    } else {
                                        str = str2;
                                    }
                                    if (str == null && "{".equals(WebvttCssParser.parseNextToken(parsableByteArray2, sb2))) {
                                        WebvttCssStyle webvttCssStyle = new WebvttCssStyle();
                                        webvttCssStyle.targetId = "";
                                        webvttCssStyle.targetTag = "";
                                        webvttCssStyle.targetClasses = Collections.emptySet();
                                        webvttCssStyle.targetVoice = "";
                                        webvttCssStyle.fontFamily = str2;
                                        webvttCssStyle.hasFontColor = z2;
                                        webvttCssStyle.hasBackgroundColor = z2;
                                        webvttCssStyle.underline = i4;
                                        webvttCssStyle.bold = i4;
                                        webvttCssStyle.italic = i4;
                                        webvttCssStyle.fontSizeUnit = i4;
                                        webvttCssStyle.rubyPosition = i4;
                                        webvttCssStyle.combineUpright = z2;
                                        if (!"".equals(str)) {
                                            int indexOf = str.indexOf(91);
                                            if (indexOf != i4) {
                                                Matcher matcher = WebvttCssParser.VOICE_NAME_PATTERN.matcher(str.substring(indexOf));
                                                if (matcher.matches()) {
                                                    String group = matcher.group(i6);
                                                    group.getClass();
                                                    webvttCssStyle.targetVoice = group;
                                                }
                                                str = str.substring(z2 ? 1 : 0, indexOf);
                                            }
                                            int i18 = Util.SDK_INT;
                                            String[] split = str.split("\\.", i4);
                                            String str3 = split[z2 ? 1 : 0];
                                            int indexOf2 = str3.indexOf(35);
                                            if (indexOf2 != i4) {
                                                webvttCssStyle.targetTag = str3.substring(z2 ? 1 : 0, indexOf2);
                                                webvttCssStyle.targetId = str3.substring(indexOf2 + i6);
                                            } else {
                                                webvttCssStyle.targetTag = str3;
                                            }
                                            if (split.length > i6) {
                                                int length = split.length;
                                                Log.checkArgument(length <= split.length ? i6 : z2 ? 1 : 0);
                                                webvttCssStyle.targetClasses = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(split, i6, length)));
                                            }
                                        }
                                        int i19 = z2 ? 1 : 0;
                                        String str4 = null;
                                        int i20 = z2;
                                        while (i19 == 0) {
                                            int i21 = parsableByteArray2.position;
                                            str4 = WebvttCssParser.parseNextToken(parsableByteArray2, sb2);
                                            int i22 = (str4 == null || "}".equals(str4)) ? i6 : i20;
                                            if (i22 == 0) {
                                                parsableByteArray2.setPosition(i21);
                                                WebvttCssParser.skipWhitespaceAndComments(parsableByteArray2);
                                                String parseIdentifier = WebvttCssParser.parseIdentifier(parsableByteArray2, sb2);
                                                if (!"".equals(parseIdentifier) && ":".equals(WebvttCssParser.parseNextToken(parsableByteArray2, sb2))) {
                                                    WebvttCssParser.skipWhitespaceAndComments(parsableByteArray2);
                                                    StringBuilder sb3 = new StringBuilder();
                                                    boolean z3 = false;
                                                    while (true) {
                                                        if (z3) {
                                                            sb = sb3.toString();
                                                        } else {
                                                            int i23 = parsableByteArray2.position;
                                                            boolean z4 = z3;
                                                            String parseNextToken2 = WebvttCssParser.parseNextToken(parsableByteArray2, sb2);
                                                            if (parseNextToken2 == null) {
                                                                sb = null;
                                                            } else if ("}".equals(parseNextToken2) || ";".equals(parseNextToken2)) {
                                                                parsableByteArray2.setPosition(i23);
                                                                z3 = true;
                                                            } else {
                                                                sb3.append(parseNextToken2);
                                                                z3 = z4;
                                                            }
                                                        }
                                                    }
                                                    if (sb != null && !"".equals(sb)) {
                                                        int i24 = parsableByteArray2.position;
                                                        String parseNextToken3 = WebvttCssParser.parseNextToken(parsableByteArray2, sb2);
                                                        if (!";".equals(parseNextToken3)) {
                                                            if ("}".equals(parseNextToken3)) {
                                                                parsableByteArray2.setPosition(i24);
                                                            } else {
                                                                continue;
                                                            }
                                                        }
                                                        if ("color".equals(parseIdentifier)) {
                                                            webvttCssStyle.fontColor = ColorParser.parseColorInternal(sb, true);
                                                            webvttCssStyle.hasFontColor = true;
                                                        } else if ("background-color".equals(parseIdentifier)) {
                                                            webvttCssStyle.backgroundColor = ColorParser.parseColorInternal(sb, true);
                                                            webvttCssStyle.hasBackgroundColor = true;
                                                        } else if ("ruby-position".equals(parseIdentifier)) {
                                                            if ("over".equals(sb)) {
                                                                webvttCssStyle.rubyPosition = 1;
                                                            } else if ("under".equals(sb)) {
                                                                webvttCssStyle.rubyPosition = 2;
                                                            }
                                                        } else if ("text-combine-upright".equals(parseIdentifier)) {
                                                            webvttCssStyle.combineUpright = "all".equals(sb) || sb.startsWith("digits");
                                                        } else if ("text-decoration".equals(parseIdentifier)) {
                                                            if ("underline".equals(sb)) {
                                                                webvttCssStyle.underline = 1;
                                                            }
                                                        } else if ("font-family".equals(parseIdentifier)) {
                                                            webvttCssStyle.fontFamily = CloseableKt.toLowerCase(sb);
                                                        } else if ("font-weight".equals(parseIdentifier)) {
                                                            if ("bold".equals(sb)) {
                                                                webvttCssStyle.bold = 1;
                                                            }
                                                        } else if ("font-style".equals(parseIdentifier)) {
                                                            if ("italic".equals(sb)) {
                                                                webvttCssStyle.italic = 1;
                                                            }
                                                        } else if ("font-size".equals(parseIdentifier)) {
                                                            Matcher matcher2 = WebvttCssParser.FONT_SIZE_PATTERN.matcher(CloseableKt.toLowerCase(sb));
                                                            if (matcher2.matches()) {
                                                                String group2 = matcher2.group(2);
                                                                group2.getClass();
                                                                switch (group2.hashCode()) {
                                                                    case 37:
                                                                        if (group2.equals("%")) {
                                                                            c = 0;
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case 3240:
                                                                        if (group2.equals("em")) {
                                                                            c = 1;
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case 3592:
                                                                        if (group2.equals("px")) {
                                                                            c = 2;
                                                                            break;
                                                                        }
                                                                        break;
                                                                }
                                                                c = 65535;
                                                                switch (c) {
                                                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                                        i3 = 1;
                                                                        webvttCssStyle.fontSizeUnit = 3;
                                                                        break;
                                                                    case 1:
                                                                        i3 = 1;
                                                                        webvttCssStyle.fontSizeUnit = 2;
                                                                        break;
                                                                    case 2:
                                                                        i3 = 1;
                                                                        webvttCssStyle.fontSizeUnit = 1;
                                                                        break;
                                                                    default:
                                                                        throw new IllegalStateException();
                                                                }
                                                                String group3 = matcher2.group(i3);
                                                                group3.getClass();
                                                                webvttCssStyle.fontSize = Float.parseFloat(group3);
                                                            } else {
                                                                Log.w("WebvttCssParser", "Invalid font-size: '" + sb + "'.");
                                                            }
                                                        } else {
                                                            continue;
                                                        }
                                                    }
                                                }
                                            }
                                            i19 = i22;
                                            i20 = 0;
                                            i6 = 1;
                                        }
                                        if ("}".equals(str4)) {
                                            arrayList3.add(webvttCssStyle);
                                        }
                                        z2 = 0;
                                        i4 = -1;
                                        i6 = 1;
                                        str2 = null;
                                    }
                                }
                            }
                            str = str2;
                            if (str == null) {
                            }
                        }
                    } else if (i8 == 3) {
                        Pattern pattern = WebvttCueParser.CUE_HEADER_PATTERN;
                        Charset charset = StandardCharsets.UTF_8;
                        String readLine2 = parsableByteArray.readLine(charset);
                        if (readLine2 == null) {
                            parseCue = null;
                        } else {
                            Pattern pattern2 = WebvttCueParser.CUE_HEADER_PATTERN;
                            Matcher matcher3 = pattern2.matcher(readLine2);
                            if (matcher3.matches()) {
                                parseCue = WebvttCueParser.parseCue(null, matcher3, parsableByteArray, arrayList);
                            } else {
                                String readLine3 = parsableByteArray.readLine(charset);
                                if (readLine3 != null) {
                                    Matcher matcher4 = pattern2.matcher(readLine3);
                                    if (matcher4.matches()) {
                                        parseCue = WebvttCueParser.parseCue(readLine2.trim(), matcher4, parsableByteArray, arrayList);
                                    }
                                }
                                parseCue = null;
                            }
                        }
                        if (parseCue != null) {
                            arrayList2.add(parseCue);
                        }
                    }
                    realStrongMemoryCache = this;
                    z = false;
                    i4 = -1;
                    i5 = 2;
                    i6 = 1;
                }
            }
        } catch (ParserException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public void provisionRequired(DefaultDrmSession defaultDrmSession) {
        ((HashSet) this.weakMemoryCache).add(defaultDrmSession);
        if (((DefaultDrmSession) this.cache) != null) {
            return;
        }
        this.cache = defaultDrmSession;
        ExoMediaDrm.ProvisionRequest provisionRequest = defaultDrmSession.mediaDrm.getProvisionRequest();
        defaultDrmSession.currentProvisionRequest = provisionRequest;
        DefaultDrmSession.RequestHandler requestHandler = defaultDrmSession.requestHandler;
        int i = Util.SDK_INT;
        provisionRequest.getClass();
        requestHandler.getClass();
        requestHandler.obtainMessage(1, new DefaultDrmSession.RequestTask(LoadEventInfo.idSource.getAndIncrement(), true, SystemClock.elapsedRealtime(), provisionRequest)).sendToTarget();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public void queueInputBuffer(int i, int i2, int i3, long j) {
        ((MediaCodec) this.weakMemoryCache).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public void queueSecureInputBuffer(int i, CryptoInfo cryptoInfo, long j, int i2) {
        ((MediaCodec) this.weakMemoryCache).queueSecureInputBuffer(i, 0, cryptoInfo.frameworkCryptoInfo, j, i2);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public void release() {
        ImageLoader$Builder imageLoader$Builder = (ImageLoader$Builder) this.cache;
        MediaCodec mediaCodec = (MediaCodec) this.weakMemoryCache;
        try {
            int i = Util.SDK_INT;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
            if (i >= 35 && imageLoader$Builder != null) {
                imageLoader$Builder.removeMediaCodec(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th) {
            if (Util.SDK_INT >= 35 && imageLoader$Builder != null) {
                imageLoader$Builder.removeMediaCodec(mediaCodec);
            }
            mediaCodec.release();
            throw th;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public void releaseOutputBuffer(int i) {
        ((MediaCodec) this.weakMemoryCache).releaseOutputBuffer(i, false);
    }

    @Override // androidx.media3.extractor.BinarySearchSeeker$TimestampSeeker
    public BinarySearchSeeker$TimestampSearchResult searchForTimestamp(DefaultExtractorInput defaultExtractorInput, long j) {
        BinarySearchSeeker$TimestampSearchResult binarySearchSeeker$TimestampSearchResult;
        long j2 = defaultExtractorInput.position;
        int min = (int) Math.min(20000L, defaultExtractorInput.streamLength - j2);
        ParsableByteArray parsableByteArray = (ParsableByteArray) this.cache;
        parsableByteArray.reset(min);
        defaultExtractorInput.peekFully(parsableByteArray.data, 0, min, false);
        int i = -1;
        int i2 = -1;
        long j3 = -9223372036854775807L;
        while (parsableByteArray.bytesLeft() >= 4) {
            if (PsBinarySearchSeeker.access$100(parsableByteArray.position, parsableByteArray.data) != 442) {
                parsableByteArray.skipBytes(1);
            } else {
                parsableByteArray.skipBytes(4);
                long readScrValueFromPack = PsDurationReader.readScrValueFromPack(parsableByteArray);
                if (readScrValueFromPack != -9223372036854775807L) {
                    long adjustTsTimestamp = ((TimestampAdjuster) this.weakMemoryCache).adjustTsTimestamp(readScrValueFromPack);
                    if (adjustTsTimestamp > j) {
                        if (j3 == -9223372036854775807L) {
                            return new BinarySearchSeeker$TimestampSearchResult(-1, adjustTsTimestamp, j2);
                        }
                        binarySearchSeeker$TimestampSearchResult = new BinarySearchSeeker$TimestampSearchResult(0, -9223372036854775807L, j2 + i2);
                    } else if (100000 + adjustTsTimestamp > j) {
                        binarySearchSeeker$TimestampSearchResult = new BinarySearchSeeker$TimestampSearchResult(0, -9223372036854775807L, j2 + parsableByteArray.position);
                    } else {
                        i2 = parsableByteArray.position;
                        j3 = adjustTsTimestamp;
                    }
                    return binarySearchSeeker$TimestampSearchResult;
                }
                int i3 = parsableByteArray.limit;
                if (parsableByteArray.bytesLeft() >= 10) {
                    parsableByteArray.skipBytes(9);
                    int readUnsignedByte = parsableByteArray.readUnsignedByte() & 7;
                    if (parsableByteArray.bytesLeft() >= readUnsignedByte) {
                        parsableByteArray.skipBytes(readUnsignedByte);
                        if (parsableByteArray.bytesLeft() >= 4) {
                            if (PsBinarySearchSeeker.access$100(parsableByteArray.position, parsableByteArray.data) == 443) {
                                parsableByteArray.skipBytes(4);
                                int readUnsignedShort = parsableByteArray.readUnsignedShort();
                                if (parsableByteArray.bytesLeft() < readUnsignedShort) {
                                    parsableByteArray.setPosition(i3);
                                } else {
                                    parsableByteArray.skipBytes(readUnsignedShort);
                                }
                            }
                            while (true) {
                                if (parsableByteArray.bytesLeft() < 4) {
                                    break;
                                }
                                int access$100 = PsBinarySearchSeeker.access$100(parsableByteArray.position, parsableByteArray.data);
                                if (access$100 == 442 || access$100 == 441 || (access$100 >>> 8) != 1) {
                                    break;
                                }
                                parsableByteArray.skipBytes(4);
                                if (parsableByteArray.bytesLeft() < 2) {
                                    parsableByteArray.setPosition(i3);
                                    break;
                                }
                                parsableByteArray.setPosition(Math.min(parsableByteArray.limit, parsableByteArray.position + parsableByteArray.readUnsignedShort()));
                            }
                        } else {
                            parsableByteArray.setPosition(i3);
                        }
                    } else {
                        parsableByteArray.setPosition(i3);
                    }
                } else {
                    parsableByteArray.setPosition(i3);
                }
                i = parsableByteArray.position;
            }
        }
        return j3 != -9223372036854775807L ? new BinarySearchSeeker$TimestampSearchResult(-2, j3, j2 + i) : BinarySearchSeeker$TimestampSearchResult.NO_TIMESTAMP_IN_RANGE_RESULT;
    }

    @Override // coil.memory.StrongMemoryCache
    public void set(MemoryCache$Key memoryCache$Key, Bitmap bitmap, Map map) {
        int i;
        Object remove;
        int allocationByteCountCompat = Bitmaps.getAllocationByteCountCompat(bitmap);
        RealStrongMemoryCache$cache$1 realStrongMemoryCache$cache$1 = (RealStrongMemoryCache$cache$1) this.cache;
        synchronized (realStrongMemoryCache$cache$1.lock) {
            i = realStrongMemoryCache$cache$1.maxSize;
        }
        if (allocationByteCountCompat <= i) {
            ((RealStrongMemoryCache$cache$1) this.cache).put(memoryCache$Key, new InternalValue(bitmap, map, allocationByteCountCompat));
            return;
        }
        RealStrongMemoryCache$cache$1 realStrongMemoryCache$cache$12 = (RealStrongMemoryCache$cache$1) this.cache;
        realStrongMemoryCache$cache$12.getClass();
        synchronized (realStrongMemoryCache$cache$12.lock) {
            Parameters.Builder builder = realStrongMemoryCache$cache$12.map;
            builder.getClass();
            remove = builder.entries.remove(memoryCache$Key);
            if (remove != null) {
                realStrongMemoryCache$cache$12.size -= realStrongMemoryCache$cache$12.safeSizeOf(memoryCache$Key, remove);
            }
        }
        if (remove != null) {
            realStrongMemoryCache$cache$12.entryRemoved(memoryCache$Key, remove, null);
        }
        ((RealWeakMemoryCache) this.weakMemoryCache).set(memoryCache$Key, bitmap, map, allocationByteCountCompat);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public void setOnFrameRenderedListener(MediaCodecVideoRenderer.OnFrameRenderedListenerV23 onFrameRenderedListenerV23, Handler handler) {
        ((MediaCodec) this.weakMemoryCache).setOnFrameRenderedListener(new SynchronousMediaCodecAdapter$$ExternalSyntheticLambda0(this, onFrameRenderedListenerV23, 0), handler);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public void setOutputSurface(Surface surface) {
        ((MediaCodec) this.weakMemoryCache).setOutputSurface(surface);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public void setParameters(Bundle bundle) {
        ((MediaCodec) this.weakMemoryCache).setParameters(bundle);
    }

    public void setValue(KProperty property, Object obj) {
        Intrinsics.checkNotNullParameter(property, "property");
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = (ParcelableSnapshotMutableState) this.cache;
        if (Intrinsics.areEqual(parcelableSnapshotMutableState.getValue(), obj)) {
            return;
        }
        parcelableSnapshotMutableState.setValue(obj);
        ((Function1) this.weakMemoryCache).invoke(obj);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public void setVideoScalingMode(int i) {
        ((MediaCodec) this.weakMemoryCache).setVideoScalingMode(i);
    }

    public String toString() {
        switch (this.$r8$classId) {
            case 21:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.cache.getClass().getSimpleName());
                sb.append('{');
                ArrayList arrayList = (ArrayList) this.weakMemoryCache;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    sb.append((String) arrayList.get(i));
                    if (i < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // coil.memory.StrongMemoryCache
    public void trimMemory(int i) {
        int i2;
        if (i >= 40) {
            ((RealStrongMemoryCache$cache$1) this.cache).trimToSize(-1);
            return;
        }
        if (10 > i || i >= 20) {
            return;
        }
        RealStrongMemoryCache$cache$1 realStrongMemoryCache$cache$1 = (RealStrongMemoryCache$cache$1) this.cache;
        synchronized (realStrongMemoryCache$cache$1.lock) {
            i2 = realStrongMemoryCache$cache$1.size;
        }
        realStrongMemoryCache$cache$1.trimToSize(i2 / 2);
    }

    public void update(double d, double d2) {
        ParcelableSnapshotMutableDoubleState parcelableSnapshotMutableDoubleState = (ParcelableSnapshotMutableDoubleState) this.weakMemoryCache;
        if (Math.abs(parcelableSnapshotMutableDoubleState.getDoubleValue() - d) >= 0.01d) {
            parcelableSnapshotMutableDoubleState.setDoubleValue(d);
        }
        ParcelableSnapshotMutableDoubleState parcelableSnapshotMutableDoubleState2 = (ParcelableSnapshotMutableDoubleState) this.cache;
        if (Math.abs(parcelableSnapshotMutableDoubleState2.getDoubleValue() - d2) >= 0.01d) {
            parcelableSnapshotMutableDoubleState2.setDoubleValue(d2);
        }
    }

    public void zah(boolean z, Status status) {
        HashMap hashMap;
        HashMap hashMap2;
        synchronized (((Map) this.weakMemoryCache)) {
            hashMap = new HashMap((Map) this.weakMemoryCache);
        }
        synchronized (((Map) this.cache)) {
            hashMap2 = new HashMap((Map) this.cache);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).forceFailureUnlessReady(status);
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((TaskCompletionSource) entry2.getKey()).trySetException(new ApiException(status));
            }
        }
    }

    public /* synthetic */ RealStrongMemoryCache(int i, Object obj, Object obj2, boolean z) {
        this.$r8$classId = i;
        this.cache = obj;
        this.weakMemoryCache = obj2;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter.Factory
    public NodeChain.Differ createAdapter(Request request) {
        MediaCodec mediaCodec;
        String str = ((MediaCodecInfo) request.url).name;
        NodeChain.Differ differ = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                NodeChain.Differ differ2 = new NodeChain.Differ(mediaCodec, (HandlerThread) ((AsynchronousMediaCodecAdapter$Factory$$ExternalSyntheticLambda0) this.weakMemoryCache).get(), new AsynchronousMediaCodecBufferEnqueuer(mediaCodec, (HandlerThread) ((AsynchronousMediaCodecAdapter$Factory$$ExternalSyntheticLambda0) this.cache).get()), (ImageLoader$Builder) request.lazyCacheControl);
                try {
                    Trace.endSection();
                    Surface surface = (Surface) request.body;
                    NodeChain.Differ.access$100(differ2, (MediaFormat) request.method, surface, (MediaCrypto) request.tags, (surface == null && ((MediaCodecInfo) request.url).detachedSurfaceSupported && Util.SDK_INT >= 35) ? 8 : 0);
                    return differ2;
                } catch (Exception e) {
                    e = e;
                    differ = differ2;
                    if (differ != null) {
                        differ.release();
                    } else if (mediaCodec != null) {
                        mediaCodec.release();
                    }
                    throw e;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception e3) {
            e = e3;
            mediaCodec = null;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter
    public void releaseOutputBuffer(long j, int i) {
        ((MediaCodec) this.weakMemoryCache).releaseOutputBuffer(i, j);
    }

    public /* synthetic */ RealStrongMemoryCache(Object obj, int i, Object obj2) {
        this.$r8$classId = i;
        this.weakMemoryCache = obj;
        this.cache = obj2;
    }

    @Override // com.google.common.util.concurrent.FutureCallback
    public void onFailure(Throwable th) {
        ((SettableFuture) this.weakMemoryCache).set(LibraryResult.ofError(-1, (MediaLibraryService$LibraryParams) this.cache));
        Log.e("MediaSessionImpl", "Failed fetching recent media item at boot time: " + th.getMessage(), th);
    }

    public /* synthetic */ RealStrongMemoryCache(Object obj) {
        this.$r8$classId = 21;
        this.cache = obj;
        this.weakMemoryCache = new ArrayList();
    }

    public RealStrongMemoryCache(String str, zaa zaaVar, Path.Companion companion) {
        this.$r8$classId = 17;
        this.cache = str;
        this.weakMemoryCache = zaaVar;
    }

    @Override // androidx.media3.extractor.ts.SectionPayloadReader
    public void consume(ParsableByteArray parsableByteArray) {
        if (parsableByteArray.readUnsignedByte() != 0 || (parsableByteArray.readUnsignedByte() & 128) == 0) {
            return;
        }
        parsableByteArray.skipBytes(6);
        int bytesLeft = parsableByteArray.bytesLeft() / 4;
        int i = 0;
        while (true) {
            TsExtractor tsExtractor = (TsExtractor) this.cache;
            if (i < bytesLeft) {
                VorbisBitArray vorbisBitArray = (VorbisBitArray) this.weakMemoryCache;
                parsableByteArray.readBytes(vorbisBitArray.data, 0, 4);
                vorbisBitArray.setPosition(0);
                int readBits = vorbisBitArray.readBits(16);
                vorbisBitArray.skipBits(3);
                if (readBits == 0) {
                    vorbisBitArray.skipBits(13);
                } else {
                    int readBits2 = vorbisBitArray.readBits(13);
                    if (tsExtractor.tsPayloadReaders.get(readBits2) == null) {
                        tsExtractor.tsPayloadReaders.put(readBits2, new SectionReader(new Dispatcher(tsExtractor, readBits2)));
                        tsExtractor.remainingPmts++;
                    }
                }
                i++;
            } else {
                tsExtractor.getClass();
                tsExtractor.tsPayloadReaders.remove(0);
                return;
            }
        }
    }

    public RealStrongMemoryCache(List list) {
        this.$r8$classId = 12;
        this.weakMemoryCache = list;
        this.cache = new TrackOutput[list.size()];
    }

    public RealStrongMemoryCache(VideoFrameReleaseControl videoFrameReleaseControl, VideoFrameRenderControl videoFrameRenderControl) {
        this.$r8$classId = 4;
        this.weakMemoryCache = videoFrameReleaseControl;
        this.cache = videoFrameRenderControl;
        new Format(new Format.Builder());
    }

    public RealStrongMemoryCache(DataSourceBitmapLoader dataSourceBitmapLoader) {
        this.$r8$classId = 13;
        this.weakMemoryCache = dataSourceBitmapLoader;
    }

    public RealStrongMemoryCache(File file) {
        this.$r8$classId = 27;
        this.weakMemoryCache = file;
        this.cache = new ThreadPoolExecutor(0, 1, 5L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new Util$$ExternalSyntheticLambda5(2));
    }

    public RealStrongMemoryCache(int i, RealWeakMemoryCache realWeakMemoryCache) {
        this.$r8$classId = 0;
        this.weakMemoryCache = realWeakMemoryCache;
        this.cache = new RealStrongMemoryCache$cache$1(i, this);
    }

    public RealStrongMemoryCache(TimestampAdjuster timestampAdjuster) {
        this.$r8$classId = 10;
        this.weakMemoryCache = timestampAdjuster;
        this.cache = new ParsableByteArray();
    }

    public RealStrongMemoryCache(int i) {
        this.$r8$classId = 2;
        AsynchronousMediaCodecAdapter$Factory$$ExternalSyntheticLambda0 asynchronousMediaCodecAdapter$Factory$$ExternalSyntheticLambda0 = new AsynchronousMediaCodecAdapter$Factory$$ExternalSyntheticLambda0(i, 0);
        AsynchronousMediaCodecAdapter$Factory$$ExternalSyntheticLambda0 asynchronousMediaCodecAdapter$Factory$$ExternalSyntheticLambda02 = new AsynchronousMediaCodecAdapter$Factory$$ExternalSyntheticLambda0(i, 1);
        this.weakMemoryCache = asynchronousMediaCodecAdapter$Factory$$ExternalSyntheticLambda0;
        this.cache = asynchronousMediaCodecAdapter$Factory$$ExternalSyntheticLambda02;
    }

    public RealStrongMemoryCache(MediaCodec mediaCodec, ImageLoader$Builder imageLoader$Builder) {
        boolean addMediaCodec;
        this.$r8$classId = 3;
        this.weakMemoryCache = mediaCodec;
        this.cache = imageLoader$Builder;
        if (Util.SDK_INT < 35 || imageLoader$Builder == null) {
            return;
        }
        LoudnessCodecController loudnessCodecController = (LoudnessCodecController) imageLoader$Builder.options;
        if (loudnessCodecController != null) {
            addMediaCodec = loudnessCodecController.addMediaCodec(mediaCodec);
            if (!addMediaCodec) {
                return;
            }
        }
        Log.checkState(((HashSet) imageLoader$Builder.applicationContext).add(mediaCodec));
    }

    public RealStrongMemoryCache(MediaLibrary mediaLibrary, PlayerController playerController) {
        this.$r8$classId = 26;
        RootViewKt$$ExternalSyntheticLambda4 rootViewKt$$ExternalSyntheticLambda4 = new RootViewKt$$ExternalSyntheticLambda4(playerController, 15);
        this.weakMemoryCache = mediaLibrary;
        this.cache = rootViewKt$$ExternalSyntheticLambda4;
    }

    public RealStrongMemoryCache(Object obj, Function1 function1) {
        this.$r8$classId = 28;
        this.weakMemoryCache = function1;
        this.cache = AnchoredGroupPath.mutableStateOf(obj, NeverEqualPolicy.INSTANCE$3);
    }

    public RealStrongMemoryCache(DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0 defaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0) {
        this.$r8$classId = 5;
        this.weakMemoryCache = defaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0;
        this.cache = new AtomicBoolean(false);
    }

    public RealStrongMemoryCache(TsExtractor tsExtractor) {
        this.$r8$classId = 11;
        this.cache = tsExtractor;
        this.weakMemoryCache = new VorbisBitArray(4, new byte[4]);
    }

    public RealStrongMemoryCache(int i, byte b) {
        this.$r8$classId = i;
        switch (i) {
            case 7:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.weakMemoryCache = byteArrayOutputStream;
                this.cache = new DataOutputStream(byteArrayOutputStream);
                break;
            case OffsetKt.Start /* 9 */:
                this.weakMemoryCache = new ParsableByteArray();
                this.cache = new WebvttCssParser();
                break;
            case 19:
                this.weakMemoryCache = Collections.synchronizedMap(new WeakHashMap());
                this.cache = Collections.synchronizedMap(new WeakHashMap());
                break;
            case 22:
                GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.zab;
                this.weakMemoryCache = new SparseIntArray();
                this.cache = googleApiAvailability;
                break;
            case 24:
                this.weakMemoryCache = new Handler(Looper.getMainLooper());
                break;
            case 25:
                this.weakMemoryCache = AnchoredGroupPath.mutableDoubleStateOf(0.0d);
                this.cache = AnchoredGroupPath.mutableDoubleStateOf(0.0d);
                break;
            default:
                this.weakMemoryCache = new HashSet();
                break;
        }
    }

    public RealStrongMemoryCache(MediaControllerImplBase mediaControllerImplBase, Looper looper) {
        this.$r8$classId = 14;
        this.cache = mediaControllerImplBase;
        this.weakMemoryCache = new Handler(looper, new ListenerSet$$ExternalSyntheticLambda0(1, this));
    }
}
