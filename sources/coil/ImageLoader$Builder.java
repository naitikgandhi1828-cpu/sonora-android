package coil;

import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextPaint;
import android.util.SparseArray;
import androidx.collection.LongSparseArray;
import androidx.collection.MutableLongObjectMap;
import androidx.collection.MutableObjectList;
import androidx.collection.ScatterMapKt;
import androidx.collection.internal.Lock;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.ActualAndroid_androidKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerKt$$ExternalSyntheticLambda1;
import androidx.compose.runtime.Pending$keyMap$2;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.ThreadMap;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.runtime.saveable.SaveableStateRegistryImpl;
import androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPostFling$1;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher$dispatchPreFling$1;
import androidx.compose.ui.input.nestedscroll.NestedScrollNode;
import androidx.compose.ui.input.pointer.Node;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.Snake;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.text.font.TypefaceResult$Immutable;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.Velocity;
import androidx.core.graphics.PaintCompat;
import androidx.emoji2.text.DefaultGlyphChecker;
import androidx.emoji2.text.EmojiProcessor$EmojiProcessCallback;
import androidx.emoji2.text.EmojiProcessor$ProcessorSm;
import androidx.emoji2.text.MetadataRepo;
import androidx.emoji2.text.TypefaceEmojiRasterizer;
import androidx.emoji2.text.flatbuffer.MetadataItem;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.SavedStateViewModelFactory;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.MutableCreationExtras;
import androidx.lifecycle.viewmodel.internal.SynchronizedObject;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.common.BasePlayer;
import androidx.media3.common.C;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.audio.SonicAudioProcessor;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.Util;
import androidx.media3.container.ReorderingSeiMessageQueue;
import androidx.media3.datasource.DataSource;
import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import androidx.media3.exoplayer.drm.FrameworkMediaDrm$$ExternalSyntheticLambda0;
import androidx.media3.exoplayer.mediacodec.LoudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0;
import androidx.media3.exoplayer.source.ProgressiveMediaPeriod;
import androidx.media3.exoplayer.source.UnrecognizedInputFormatException;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.text.SubtitleTranscodingTrackOutput;
import androidx.media3.extractor.text.webvtt.WebvttCueInfo;
import androidx.media3.extractor.ts.SectionPayloadReader;
import androidx.media3.extractor.ts.TsPayloadReader;
import androidx.media3.session.legacy.IMediaControllerCallback;
import androidx.media3.session.legacy.MediaSessionCompat$MediaSessionImplApi29;
import androidx.media3.session.legacy.MediaSessionManager;
import androidx.media3.session.legacy.PlaybackStateCompat;
import androidx.savedstate.SavedStateRegistry;
import coil.ImageLoader$Builder;
import coil.disk.DiskLruCache;
import coil.network.NetworkObserver;
import coil.network.RealNetworkObserver$networkCallback$1;
import coil.util.Bitmaps;
import coil.util.SystemCallbacks;
import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import com.google.common.collect.RegularImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.time.DurationKt;
import okhttp3.internal.http2.Huffman;
import okio.Path;

/* loaded from: classes.dex */
public final class ImageLoader$Builder implements ExtractorOutput, Subtitle, SectionPayloadReader, NetworkObserver {
    public static int sMaxBitmapSize;
    public Object applicationContext;
    public Object defaults;
    public Object options;

    public /* synthetic */ ImageLoader$Builder(Object obj, Object obj2, Object obj3) {
        this.applicationContext = obj;
        this.defaults = obj2;
        this.options = obj3;
    }

    public static final void access$onConnectivityChange(ImageLoader$Builder imageLoader$Builder, Network network, boolean z) {
        boolean z2;
        Network[] allNetworks = ((ConnectivityManager) imageLoader$Builder.applicationContext).getAllNetworks();
        int length = allNetworks.length;
        boolean z3 = false;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Network network2 = allNetworks[i];
            if (Intrinsics.areEqual(network2, network)) {
                z2 = z;
            } else {
                NetworkCapabilities networkCapabilities = ((ConnectivityManager) imageLoader$Builder.applicationContext).getNetworkCapabilities(network2);
                z2 = networkCapabilities != null && networkCapabilities.hasCapability(12);
            }
            if (z2) {
                z3 = true;
                break;
            }
            i++;
        }
        SystemCallbacks systemCallbacks = (SystemCallbacks) imageLoader$Builder.defaults;
        synchronized (systemCallbacks) {
            try {
                if (((RealImageLoader) systemCallbacks.imageLoader.get()) != null) {
                    systemCallbacks._isOnline = z3;
                } else {
                    systemCallbacks.shutdown();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static DefaultDrmSessionManager createManager(MediaItem.DrmConfiguration drmConfiguration) {
        int i = 2;
        Huffman.Node node = new Huffman.Node(2);
        Uri uri = drmConfiguration.licenseUri;
        DiskLruCache.Editor editor = new DiskLruCache.Editor(uri == null ? null : uri.toString(), drmConfiguration.forceDefaultLicenseUri, node);
        ImmutableMap immutableMap = drmConfiguration.licenseRequestHeaders;
        ImmutableSet immutableSet = immutableMap.entrySet;
        if (immutableSet == null) {
            immutableSet = immutableMap.createEntrySet();
            immutableMap.entrySet = immutableSet;
        }
        UnmodifiableIterator it = immutableSet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            str2.getClass();
            synchronized (((HashMap) editor.this$0)) {
                ((HashMap) editor.this$0).put(str, str2);
            }
        }
        HashMap hashMap = new HashMap();
        UUID uuid = C.UUID_NIL;
        Path.Companion companion = new Path.Companion(i);
        UUID uuid2 = drmConfiguration.scheme;
        uuid2.getClass();
        boolean z = drmConfiguration.multiSession;
        boolean z2 = drmConfiguration.playClearContentWithoutKey;
        int[] array = DurationKt.toArray(drmConfiguration.forcedSessionTrackTypes);
        int length = array.length;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = array[i2];
            Log.checkArgument(i3 == 2 || i3 == 1);
        }
        DefaultDrmSessionManager defaultDrmSessionManager = new DefaultDrmSessionManager(uuid2, editor, hashMap, z, (int[]) array.clone(), z2, companion);
        byte[] bArr = drmConfiguration.keySetId;
        byte[] copyOf = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        Log.checkState(defaultDrmSessionManager.sessions.isEmpty());
        defaultDrmSessionManager.offlineLicenseKeySetId = copyOf;
        return defaultDrmSessionManager;
    }

    public static void ensureClassLoader(Bundle bundle) {
        if (bundle != null) {
            ClassLoader classLoader = ImageLoader$Builder.class.getClassLoader();
            classLoader.getClass();
            bundle.setClassLoader(classLoader);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a5  */
    /* JADX WARN: Type inference failed for: r13v7, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* renamed from: addHitPath-QJqDSyo, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m646addHitPathQJqDSyo(long j, List list, boolean z) {
        long[] jArr;
        long[] jArr2;
        int i;
        Node node;
        Node node2;
        DrawResult drawResult = (DrawResult) this.defaults;
        MutableLongObjectMap mutableLongObjectMap = (MutableLongObjectMap) this.options;
        int i2 = 0;
        mutableLongObjectMap._size = 0;
        long[] jArr3 = mutableLongObjectMap.metadata;
        char c = 7;
        if (jArr3 != ScatterMapKt.EmptyGroup) {
            ArraysKt.fill$default(jArr3);
            long[] jArr4 = mutableLongObjectMap.metadata;
            int i3 = mutableLongObjectMap._capacity;
            int i4 = i3 >> 3;
            long j2 = 255 << ((i3 & 7) << 3);
            jArr4[i4] = (jArr4[i4] & (~j2)) | j2;
        }
        ArraysKt.fill(mutableLongObjectMap.values, 0, mutableLongObjectMap._capacity);
        mutableLongObjectMap.growthLimit = ScatterMapKt.loadedCapacity(mutableLongObjectMap._capacity) - mutableLongObjectMap._size;
        int size = list.size();
        DrawResult drawResult2 = drawResult;
        int i5 = 0;
        boolean z2 = true;
        while (i5 < size) {
            Modifier.Node node3 = (Modifier.Node) list.get(i5);
            if (z2) {
                MutableVector mutableVector = (MutableVector) drawResult2.block;
                int i6 = mutableVector.size;
                if (i6 > 0) {
                    ?? r13 = mutableVector.content;
                    int i7 = i2;
                    while (true) {
                        node2 = r13[i7];
                        if (Intrinsics.areEqual(((Node) node2).modifierNode, node3)) {
                            break;
                        }
                        int i8 = i7 + 1;
                        if (i8 >= i6) {
                            break;
                        } else {
                            i7 = i8;
                        }
                    }
                    node = node2;
                    if (node == null) {
                        node.isIn = true;
                        node.pointerIds.m619add0FcD4WY(j);
                        Object obj = mutableLongObjectMap.get(j);
                        if (obj == null) {
                            obj = new MutableObjectList();
                            int findAbsoluteInsertIndex = mutableLongObjectMap.findAbsoluteInsertIndex(j);
                            mutableLongObjectMap.keys[findAbsoluteInsertIndex] = j;
                            mutableLongObjectMap.values[findAbsoluteInsertIndex] = obj;
                        }
                        ((MutableObjectList) obj).add(node);
                        drawResult2 = node;
                        i5++;
                        i2 = 0;
                    } else {
                        z2 = false;
                    }
                }
                node2 = 0;
                node = node2;
                if (node == null) {
                }
            }
            node = new Node(node3);
            node.pointerIds.m619add0FcD4WY(j);
            Object obj2 = mutableLongObjectMap.get(j);
            if (obj2 == null) {
                obj2 = new MutableObjectList();
                int findAbsoluteInsertIndex2 = mutableLongObjectMap.findAbsoluteInsertIndex(j);
                mutableLongObjectMap.keys[findAbsoluteInsertIndex2] = j;
                mutableLongObjectMap.values[findAbsoluteInsertIndex2] = obj2;
            }
            ((MutableObjectList) obj2).add(node);
            ((MutableVector) drawResult2.block).add(node);
            drawResult2 = node;
            i5++;
            i2 = 0;
        }
        if (!z) {
            return;
        }
        long[] jArr5 = mutableLongObjectMap.keys;
        Object[] objArr = mutableLongObjectMap.values;
        long[] jArr6 = mutableLongObjectMap.metadata;
        int length = jArr6.length - 2;
        if (length < 0) {
            return;
        }
        int i9 = 0;
        while (true) {
            long j3 = jArr6[i9];
            if ((((~j3) << c) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i10 = 8;
                int i11 = 8 - ((~(i9 - length)) >>> 31);
                int i12 = 0;
                while (i12 < i11) {
                    if ((j3 & 255) < 128) {
                        int i13 = (i9 << 3) + i12;
                        long j4 = jArr5[i13];
                        MutableObjectList mutableObjectList = (MutableObjectList) objArr[i13];
                        MutableVector mutableVector2 = (MutableVector) drawResult.block;
                        int i14 = mutableVector2.size;
                        if (i14 > 0) {
                            Object[] objArr2 = mutableVector2.content;
                            int i15 = 0;
                            while (true) {
                                jArr2 = jArr6;
                                ((Node) objArr2[i15]).removeInvalidPointerIdsAndChanges(j4, mutableObjectList);
                                int i16 = i15 + 1;
                                if (i16 >= i14) {
                                    break;
                                }
                                i15 = i16;
                                jArr6 = jArr2;
                            }
                        } else {
                            jArr2 = jArr6;
                        }
                        i = 8;
                    } else {
                        jArr2 = jArr6;
                        i = i10;
                    }
                    j3 >>= i;
                    i12++;
                    i10 = i;
                    jArr6 = jArr2;
                }
                jArr = jArr6;
                if (i11 != i10) {
                    return;
                }
            } else {
                jArr = jArr6;
            }
            if (i9 == length) {
                return;
            }
            i9++;
            jArr6 = jArr;
            c = 7;
        }
    }

    public void clear() {
        ((ArrayList) this.defaults).clear();
        this.options = (LayoutNode) this.applicationContext;
        ((LayoutNode) this.applicationContext).removeAll$ui_release();
    }

    @Override // androidx.media3.extractor.ts.SectionPayloadReader
    public void consume(ParsableByteArray parsableByteArray) {
        long firstSampleTimestampUs;
        long j;
        Log.checkStateNotNull((TimestampAdjuster) this.defaults);
        int i = Util.SDK_INT;
        TimestampAdjuster timestampAdjuster = (TimestampAdjuster) this.defaults;
        synchronized (timestampAdjuster) {
            try {
                long j2 = timestampAdjuster.lastUnadjustedTimestampUs;
                firstSampleTimestampUs = j2 != -9223372036854775807L ? j2 + timestampAdjuster.timestampOffsetUs : timestampAdjuster.getFirstSampleTimestampUs();
            } finally {
            }
        }
        TimestampAdjuster timestampAdjuster2 = (TimestampAdjuster) this.defaults;
        synchronized (timestampAdjuster2) {
            j = timestampAdjuster2.timestampOffsetUs;
        }
        if (firstSampleTimestampUs == -9223372036854775807L || j == -9223372036854775807L) {
            return;
        }
        Format format = (Format) this.applicationContext;
        if (j != format.subsampleOffsetUs) {
            Format.Builder buildUpon = format.buildUpon();
            buildUpon.subsampleOffsetUs = j;
            Format format2 = new Format(buildUpon);
            this.applicationContext = format2;
            ((TrackOutput) this.options).format(format2);
        }
        int bytesLeft = parsableByteArray.bytesLeft();
        ((TrackOutput) this.options).sampleData(parsableByteArray, bytesLeft, 0);
        ((TrackOutput) this.options).sampleMetadata(firstSampleTimestampUs, 1, bytesLeft, 0, null);
    }

    public void createTracks(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        int i = 0;
        while (true) {
            TrackOutput[] trackOutputArr = (TrackOutput[]) this.defaults;
            if (i >= trackOutputArr.length) {
                return;
            }
            trackIdGenerator.generateNewId();
            trackIdGenerator.maybeThrowUninitializedError();
            TrackOutput track = extractorOutput.track(trackIdGenerator.trackId, 3);
            Format format = (Format) ((List) this.applicationContext).get(i);
            String str = format.sampleMimeType;
            Log.checkArgument("Invalid closed caption MIME type provided: " + str, "application/cea-608".equals(str) || "application/cea-708".equals(str));
            String str2 = format.id;
            if (str2 == null) {
                trackIdGenerator.maybeThrowUninitializedError();
                str2 = trackIdGenerator.formatId;
            }
            Format.Builder builder = new Format.Builder();
            builder.id = str2;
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

    public boolean dispatchChanges(LoaderManagerImpl loaderManagerImpl, boolean z) {
        boolean z2;
        boolean z3;
        DrawResult drawResult = (DrawResult) this.defaults;
        if (!drawResult.buildCache((LongSparseArray) loaderManagerImpl.mLifecycleOwner, (LayoutCoordinates) this.applicationContext, loaderManagerImpl, z)) {
            return false;
        }
        MutableVector mutableVector = (MutableVector) drawResult.block;
        int i = mutableVector.size;
        if (i > 0) {
            Object[] objArr = mutableVector.content;
            int i2 = 0;
            z2 = false;
            do {
                z2 = ((Node) objArr[i2]).dispatchMainEventPass(loaderManagerImpl, z) || z2;
                i2++;
            } while (i2 < i);
        } else {
            z2 = false;
        }
        int i3 = mutableVector.size;
        if (i3 > 0) {
            Object[] objArr2 = mutableVector.content;
            int i4 = 0;
            z3 = false;
            do {
                z3 = ((Node) objArr2[i4]).dispatchFinalEventPass(loaderManagerImpl) || z3;
                i4++;
            } while (i4 < i3);
        } else {
            z3 = false;
        }
        drawResult.cleanUpHits(loaderManagerImpl);
        return z3 || z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* renamed from: dispatchPostFling-RZ2iAVY, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m647dispatchPostFlingRZ2iAVY(long j, long j2, ContinuationImpl continuationImpl) {
        NestedScrollDispatcher$dispatchPostFling$1 nestedScrollDispatcher$dispatchPostFling$1;
        int i;
        long j3;
        if (continuationImpl instanceof NestedScrollDispatcher$dispatchPostFling$1) {
            nestedScrollDispatcher$dispatchPostFling$1 = (NestedScrollDispatcher$dispatchPostFling$1) continuationImpl;
            int i2 = nestedScrollDispatcher$dispatchPostFling$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nestedScrollDispatcher$dispatchPostFling$1.label = i2 - Integer.MIN_VALUE;
                NestedScrollDispatcher$dispatchPostFling$1 nestedScrollDispatcher$dispatchPostFling$12 = nestedScrollDispatcher$dispatchPostFling$1;
                Object obj = nestedScrollDispatcher$dispatchPostFling$12.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = nestedScrollDispatcher$dispatchPostFling$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    NestedScrollNode nestedScrollNode = (NestedScrollNode) this.applicationContext;
                    NestedScrollNode nestedScrollNode2 = null;
                    if (nestedScrollNode != null && nestedScrollNode.isAttached) {
                        nestedScrollNode2 = (NestedScrollNode) Snake.findNearestAncestor(nestedScrollNode);
                    }
                    NestedScrollNode nestedScrollNode3 = nestedScrollNode2;
                    if (nestedScrollNode3 == null) {
                        j3 = 0;
                        return new Velocity(j3);
                    }
                    nestedScrollDispatcher$dispatchPostFling$12.label = 1;
                    obj = nestedScrollNode3.mo64onPostFlingRZ2iAVY(j, j2, nestedScrollDispatcher$dispatchPostFling$12);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                j3 = ((Velocity) obj).packedValue;
                return new Velocity(j3);
            }
        }
        nestedScrollDispatcher$dispatchPostFling$1 = new NestedScrollDispatcher$dispatchPostFling$1(this, continuationImpl);
        NestedScrollDispatcher$dispatchPostFling$1 nestedScrollDispatcher$dispatchPostFling$122 = nestedScrollDispatcher$dispatchPostFling$1;
        Object obj2 = nestedScrollDispatcher$dispatchPostFling$122.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = nestedScrollDispatcher$dispatchPostFling$122.label;
        if (i != 0) {
        }
        j3 = ((Velocity) obj2).packedValue;
        return new Velocity(j3);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: dispatchPreFling-QWom1Mo, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m648dispatchPreFlingQWom1Mo(long j, ContinuationImpl continuationImpl) {
        NestedScrollDispatcher$dispatchPreFling$1 nestedScrollDispatcher$dispatchPreFling$1;
        int i;
        long j2;
        if (continuationImpl instanceof NestedScrollDispatcher$dispatchPreFling$1) {
            nestedScrollDispatcher$dispatchPreFling$1 = (NestedScrollDispatcher$dispatchPreFling$1) continuationImpl;
            int i2 = nestedScrollDispatcher$dispatchPreFling$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nestedScrollDispatcher$dispatchPreFling$1.label = i2 - Integer.MIN_VALUE;
                Object obj = nestedScrollDispatcher$dispatchPreFling$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = nestedScrollDispatcher$dispatchPreFling$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    NestedScrollNode nestedScrollNode = (NestedScrollNode) this.applicationContext;
                    NestedScrollNode nestedScrollNode2 = null;
                    if (nestedScrollNode != null && nestedScrollNode.isAttached) {
                        nestedScrollNode2 = (NestedScrollNode) Snake.findNearestAncestor(nestedScrollNode);
                    }
                    if (nestedScrollNode2 == null) {
                        j2 = 0;
                        return new Velocity(j2);
                    }
                    nestedScrollDispatcher$dispatchPreFling$1.label = 1;
                    obj = nestedScrollNode2.mo222onPreFlingQWom1Mo(j, nestedScrollDispatcher$dispatchPreFling$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                j2 = ((Velocity) obj).packedValue;
                return new Velocity(j2);
            }
        }
        nestedScrollDispatcher$dispatchPreFling$1 = new NestedScrollDispatcher$dispatchPreFling$1(this, continuationImpl);
        Object obj2 = nestedScrollDispatcher$dispatchPreFling$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = nestedScrollDispatcher$dispatchPreFling$1.label;
        if (i != 0) {
        }
        j2 = ((Velocity) obj2).packedValue;
        return new Velocity(j2);
    }

    public void down(Object obj) {
        ((ArrayList) this.defaults).add(this.options);
        this.options = obj;
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public void endTracks() {
        ((ExtractorOutput) this.applicationContext).endTracks();
    }

    public Object get() {
        long id = Thread.currentThread().getId();
        if (id == ActualAndroid_androidKt.MainThreadId) {
            return this.options;
        }
        ThreadMap threadMap = (ThreadMap) ((AtomicReference) this.applicationContext).get();
        int find = threadMap.find(id);
        if (find >= 0) {
            return threadMap.values[find];
        }
        return null;
    }

    public Canvas getCanvas() {
        return ((CanvasDrawScope) this.options).drawParams.canvas;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public List getCues(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (true) {
            List list = (List) this.applicationContext;
            if (i >= list.size()) {
                break;
            }
            int i2 = i * 2;
            long[] jArr = (long[]) this.defaults;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                WebvttCueInfo webvttCueInfo = (WebvttCueInfo) list.get(i);
                Cue cue = webvttCueInfo.cue;
                if (cue.line == -3.4028235E38f) {
                    arrayList2.add(webvttCueInfo);
                } else {
                    arrayList.add(cue);
                }
            }
            i++;
        }
        Collections.sort(arrayList2, new ComposerKt$$ExternalSyntheticLambda1(17));
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            Cue cue2 = ((WebvttCueInfo) arrayList2.get(i3)).cue;
            arrayList.add(new Cue(cue2.text, cue2.textAlignment, cue2.multiRowAlignment, cue2.bitmap, (-1) - i3, 1, cue2.lineAnchor, cue2.position, cue2.positionAnchor, cue2.textSizeType, cue2.textSize, cue2.size, cue2.bitmapHeight, cue2.windowColorSet, cue2.windowColor, cue2.verticalType, cue2.shearDegrees));
        }
        return arrayList;
    }

    public Object getCurrent() {
        return this.options;
    }

    public MediaSessionManager.RemoteUserInfo getCurrentControllerInfo() {
        return new MediaSessionManager.RemoteUserInfo(((MediaSessionCompat$MediaSessionImplApi29) this.applicationContext).mSessionFwk.getCurrentControllerInfo());
    }

    public long getCurrentInputPosition() {
        DefaultExtractorInput defaultExtractorInput = (DefaultExtractorInput) this.options;
        if (defaultExtractorInput != null) {
            return defaultExtractorInput.position;
        }
        return -1L;
    }

    public Density getDensity() {
        return ((CanvasDrawScope) this.options).drawParams.density;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public long getEventTime(int i) {
        Log.checkArgument(i >= 0);
        long[] jArr = (long[]) this.options;
        Log.checkArgument(i < jArr.length);
        return jArr[i];
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public int getEventTimeCount() {
        return ((long[]) this.options).length;
    }

    public LayoutDirection getLayoutDirection() {
        return ((CanvasDrawScope) this.options).drawParams.layoutDirection;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public int getNextEventTimeIndex(long j) {
        long[] jArr = (long[]) this.options;
        int binarySearchCeil = Util.binarySearchCeil(jArr, j, false);
        if (binarySearchCeil < jArr.length) {
            return binarySearchCeil;
        }
        return -1;
    }

    /* renamed from: getSize-NH-jbRc, reason: not valid java name */
    public long m649getSizeNHjbRc() {
        return ((CanvasDrawScope) this.options).drawParams.size;
    }

    public ViewModel getViewModel$lifecycle_viewmodel_release(ClassReference classReference, String key) {
        boolean isInstance;
        ViewModel viewModel;
        Intrinsics.checkNotNullParameter(key, "key");
        ViewModelStore viewModelStore = (ViewModelStore) this.applicationContext;
        viewModelStore.getClass();
        LinkedHashMap linkedHashMap = viewModelStore.map;
        ViewModel viewModel2 = (ViewModel) linkedHashMap.get(key);
        Class jClass = classReference.jClass;
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        Map map = ClassReference.FUNCTION_CLASSES;
        Intrinsics.checkNotNull(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        Integer num = (Integer) map.get(jClass);
        if (num != null) {
            isInstance = TypeIntrinsics.isFunctionOfArity(num.intValue(), viewModel2);
        } else {
            if (jClass.isPrimitive()) {
                jClass = Bitmaps.getJavaObjectType(Reflection.getOrCreateKotlinClass(jClass));
            }
            isInstance = jClass.isInstance(viewModel2);
        }
        ViewModelProvider.Factory factory = (ViewModelProvider.Factory) this.defaults;
        if (isInstance) {
            if (factory instanceof SavedStateViewModelFactory) {
                SavedStateViewModelFactory savedStateViewModelFactory = (SavedStateViewModelFactory) factory;
                Intrinsics.checkNotNull(viewModel2);
                Lifecycle lifecycle = savedStateViewModelFactory.lifecycle;
                if (lifecycle != null) {
                    SavedStateRegistry savedStateRegistry = savedStateViewModelFactory.savedStateRegistry;
                    Intrinsics.checkNotNull(savedStateRegistry);
                    Lifecycle.attachHandleIfNeeded(viewModel2, savedStateRegistry, lifecycle);
                }
            }
            Intrinsics.checkNotNull(viewModel2, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
            return viewModel2;
        }
        MutableCreationExtras mutableCreationExtras = new MutableCreationExtras((BasePlayer) this.options);
        ((LinkedHashMap) mutableCreationExtras.window).put(SynchronizedObject.INSTANCE, key);
        try {
            try {
                viewModel = factory.create(classReference, mutableCreationExtras);
            } catch (AbstractMethodError unused) {
                viewModel = factory.create(Bitmaps.getJavaClass(classReference), mutableCreationExtras);
            }
        } catch (AbstractMethodError unused2) {
            viewModel = factory.create(Bitmaps.getJavaClass(classReference));
        }
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ViewModel viewModel3 = (ViewModel) linkedHashMap.put(key, viewModel);
        if (viewModel3 != null) {
            viewModel3.clear$lifecycle_viewmodel_release();
        }
        return viewModel;
    }

    public boolean hasGlyph(CharSequence charSequence, int i, int i2, TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
        if ((typefaceEmojiRasterizer.mCache & 3) == 0) {
            DefaultGlyphChecker defaultGlyphChecker = (DefaultGlyphChecker) this.options;
            MetadataItem metadataItem = typefaceEmojiRasterizer.getMetadataItem();
            int __offset = metadataItem.__offset(8);
            if (__offset != 0) {
                ((ByteBuffer) metadataItem.bb).getShort(__offset + metadataItem.bb_pos);
            }
            defaultGlyphChecker.getClass();
            ThreadLocal threadLocal = DefaultGlyphChecker.sStringBuilder;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = defaultGlyphChecker.mTextPaint;
            String sb2 = sb.toString();
            int i3 = PaintCompat.$r8$clinit;
            boolean hasGlyph = textPaint.hasGlyph(sb2);
            int i4 = typefaceEmojiRasterizer.mCache & 4;
            typefaceEmojiRasterizer.mCache = hasGlyph ? i4 | 2 : i4 | 1;
        }
        return (typefaceEmojiRasterizer.mCache & 3) == 2;
    }

    @Override // androidx.media3.extractor.ts.SectionPayloadReader
    public void init(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        this.defaults = timestampAdjuster;
        trackIdGenerator.generateNewId();
        trackIdGenerator.maybeThrowUninitializedError();
        TrackOutput track = extractorOutput.track(trackIdGenerator.trackId, 5);
        this.options = track;
        track.format((Format) this.applicationContext);
    }

    @Override // coil.network.NetworkObserver
    public boolean isOnline() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.applicationContext;
        for (Network network : connectivityManager.getAllNetworks()) {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
            if (networkCapabilities != null && networkCapabilities.hasCapability(12)) {
                return true;
            }
        }
        return false;
    }

    public boolean isStaleResolvedFont() {
        ImageLoader$Builder imageLoader$Builder;
        return ((TypefaceResult$Immutable) this.applicationContext).value != this.options || ((imageLoader$Builder = (ImageLoader$Builder) this.defaults) != null && imageLoader$Builder.isStaleResolvedFont());
    }

    public void onEndChanges() {
        AndroidComposeView androidComposeView = ((LayoutNode) this.applicationContext).owner;
        if (androidComposeView != null) {
            androidComposeView.onEndApplyChanges();
        }
    }

    public Object process(CharSequence charSequence, int i, int i2, int i3, boolean z, EmojiProcessor$EmojiProcessCallback emojiProcessor$EmojiProcessCallback) {
        int i4;
        char c;
        EmojiProcessor$ProcessorSm emojiProcessor$ProcessorSm = new EmojiProcessor$ProcessorSm((MetadataRepo.Node) ((MetadataRepo) this.defaults).mRootNode);
        int codePointAt = Character.codePointAt(charSequence, i);
        boolean z2 = true;
        int i5 = 0;
        int i6 = i;
        loop0: while (true) {
            i4 = i6;
            while (i6 < i2 && i5 < i3 && z2) {
                SparseArray sparseArray = emojiProcessor$ProcessorSm.mCurrentNode.mChildren;
                MetadataRepo.Node node = sparseArray == null ? null : (MetadataRepo.Node) sparseArray.get(codePointAt);
                if (emojiProcessor$ProcessorSm.mState == 2) {
                    if (node != null) {
                        emojiProcessor$ProcessorSm.mCurrentNode = node;
                        emojiProcessor$ProcessorSm.mCurrentDepth++;
                    } else {
                        if (codePointAt == 65038) {
                            emojiProcessor$ProcessorSm.reset();
                        } else if (codePointAt != 65039) {
                            MetadataRepo.Node node2 = emojiProcessor$ProcessorSm.mCurrentNode;
                            if (node2.mData != null) {
                                if (emojiProcessor$ProcessorSm.mCurrentDepth != 1) {
                                    emojiProcessor$ProcessorSm.mFlushNode = node2;
                                    emojiProcessor$ProcessorSm.reset();
                                } else if (emojiProcessor$ProcessorSm.shouldUseEmojiPresentationStyleForSingleCodepoint()) {
                                    emojiProcessor$ProcessorSm.mFlushNode = emojiProcessor$ProcessorSm.mCurrentNode;
                                    emojiProcessor$ProcessorSm.reset();
                                } else {
                                    emojiProcessor$ProcessorSm.reset();
                                }
                                c = 3;
                            } else {
                                emojiProcessor$ProcessorSm.reset();
                            }
                        }
                        c = 1;
                    }
                    c = 2;
                } else if (node == null) {
                    emojiProcessor$ProcessorSm.reset();
                    c = 1;
                } else {
                    emojiProcessor$ProcessorSm.mState = 2;
                    emojiProcessor$ProcessorSm.mCurrentNode = node;
                    emojiProcessor$ProcessorSm.mCurrentDepth = 1;
                    c = 2;
                }
                emojiProcessor$ProcessorSm.mLastCodepoint = codePointAt;
                if (c == 1) {
                    i6 = Character.charCount(Character.codePointAt(charSequence, i4)) + i4;
                    if (i6 < i2) {
                        codePointAt = Character.codePointAt(charSequence, i6);
                    }
                } else if (c == 2) {
                    int charCount = Character.charCount(codePointAt) + i6;
                    if (charCount < i2) {
                        codePointAt = Character.codePointAt(charSequence, charCount);
                    }
                    i6 = charCount;
                } else if (c == 3) {
                    if (z || !hasGlyph(charSequence, i4, i6, emojiProcessor$ProcessorSm.mFlushNode.mData)) {
                        z2 = emojiProcessor$EmojiProcessCallback.handleEmoji(charSequence, i4, i6, emojiProcessor$ProcessorSm.mFlushNode.mData);
                        i5++;
                    }
                }
            }
        }
        if (emojiProcessor$ProcessorSm.mState == 2 && emojiProcessor$ProcessorSm.mCurrentNode.mData != null && ((emojiProcessor$ProcessorSm.mCurrentDepth > 1 || emojiProcessor$ProcessorSm.shouldUseEmojiPresentationStyleForSingleCodepoint()) && i5 < i3 && z2 && (z || !hasGlyph(charSequence, i4, i6, emojiProcessor$ProcessorSm.mCurrentNode.mData)))) {
            emojiProcessor$EmojiProcessCallback.handleEmoji(charSequence, i4, i6, emojiProcessor$ProcessorSm.mCurrentNode.mData);
        }
        return emojiProcessor$EmojiProcessCallback.getResult();
    }

    public void removeMediaCodec(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController;
        if (!((HashSet) this.applicationContext).remove(mediaCodec) || (loudnessCodecController = (LoudnessCodecController) this.options) == null) {
            return;
        }
        loudnessCodecController.removeMediaCodec(mediaCodec);
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public void seekMap(SeekMap seekMap) {
        ((ExtractorOutput) this.applicationContext).seekMap(seekMap);
    }

    public void set(Object obj) {
        long id = Thread.currentThread().getId();
        if (id == ActualAndroid_androidKt.MainThreadId) {
            this.options = obj;
            return;
        }
        synchronized (this.defaults) {
            ThreadMap threadMap = (ThreadMap) ((AtomicReference) this.applicationContext).get();
            int find = threadMap.find(id);
            if (find < 0) {
                ((AtomicReference) this.applicationContext).set(threadMap.newWith(id, obj));
            } else {
                threadMap.values[find] = obj;
            }
        }
    }

    public void setCanvas(Canvas canvas) {
        ((CanvasDrawScope) this.options).drawParams.canvas = canvas;
    }

    public void setDensity(Density density) {
        ((CanvasDrawScope) this.options).drawParams.density = density;
    }

    public void setLayoutDirection(LayoutDirection layoutDirection) {
        ((CanvasDrawScope) this.options).drawParams.layoutDirection = layoutDirection;
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.AbstractCollection, java.util.List] */
    public void setPlaybackState(PlaybackStateCompat playbackStateCompat) {
        MediaSessionCompat$MediaSessionImplApi29 mediaSessionCompat$MediaSessionImplApi29 = (MediaSessionCompat$MediaSessionImplApi29) this.applicationContext;
        mediaSessionCompat$MediaSessionImplApi29.mPlaybackState = playbackStateCompat;
        synchronized (mediaSessionCompat$MediaSessionImplApi29.mLock) {
            for (int beginBroadcast = mediaSessionCompat$MediaSessionImplApi29.mExtraControllerCallbacks.beginBroadcast() - 1; beginBroadcast >= 0; beginBroadcast--) {
                try {
                    ((IMediaControllerCallback) mediaSessionCompat$MediaSessionImplApi29.mExtraControllerCallbacks.getBroadcastItem(beginBroadcast)).onPlaybackStateChanged(playbackStateCompat);
                } catch (RemoteException unused) {
                }
            }
            mediaSessionCompat$MediaSessionImplApi29.mExtraControllerCallbacks.finishBroadcast();
        }
        MediaSession mediaSession = mediaSessionCompat$MediaSessionImplApi29.mSessionFwk;
        if (playbackStateCompat.mStateFwk == null) {
            PlaybackState.Builder builder = new PlaybackState.Builder();
            builder.setState(playbackStateCompat.mState, playbackStateCompat.mPosition, playbackStateCompat.mSpeed, playbackStateCompat.mUpdateTime);
            builder.setBufferedPosition(playbackStateCompat.mBufferedPosition);
            builder.setActions(playbackStateCompat.mActions);
            builder.setErrorMessage(playbackStateCompat.mErrorMessage);
            for (PlaybackStateCompat.CustomAction customAction : playbackStateCompat.mCustomActions) {
                customAction.getClass();
                PlaybackState.CustomAction.Builder builder2 = new PlaybackState.CustomAction.Builder(customAction.mAction, customAction.mName, customAction.mIcon);
                builder2.setExtras(customAction.mExtras);
                PlaybackState.CustomAction build = builder2.build();
                if (build != null) {
                    builder.addCustomAction(build);
                }
            }
            builder.setActiveQueueItemId(playbackStateCompat.mActiveItemId);
            builder.setExtras(playbackStateCompat.mExtras);
            playbackStateCompat.mStateFwk = builder.build();
        }
        mediaSession.setPlaybackState(playbackStateCompat.mStateFwk);
    }

    /* renamed from: setSize-uvyYCjk, reason: not valid java name */
    public void m650setSizeuvyYCjk(long j) {
        ((CanvasDrawScope) this.options).drawParams.size = j;
    }

    @Override // coil.network.NetworkObserver
    public void shutdown() {
        ((ConnectivityManager) this.applicationContext).unregisterNetworkCallback((RealNetworkObserver$networkCallback$1) this.options);
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public TrackOutput track(int i, int i2) {
        ExtractorOutput extractorOutput = (ExtractorOutput) this.applicationContext;
        if (i2 != 3) {
            return extractorOutput.track(i, i2);
        }
        SparseArray sparseArray = (SparseArray) this.options;
        SubtitleTranscodingTrackOutput subtitleTranscodingTrackOutput = (SubtitleTranscodingTrackOutput) sparseArray.get(i);
        if (subtitleTranscodingTrackOutput != null) {
            return subtitleTranscodingTrackOutput;
        }
        SubtitleTranscodingTrackOutput subtitleTranscodingTrackOutput2 = new SubtitleTranscodingTrackOutput(extractorOutput.track(i, i2), (SubtitleParser.Factory) this.defaults);
        sparseArray.put(i, subtitleTranscodingTrackOutput2);
        return subtitleTranscodingTrackOutput2;
    }

    public void unregister() {
        SaveableStateRegistryImpl saveableStateRegistryImpl = (SaveableStateRegistryImpl) this.applicationContext;
        LinkedHashMap linkedHashMap = saveableStateRegistryImpl.valueProviders;
        String str = (String) this.defaults;
        List list = (List) linkedHashMap.remove(str);
        if (list != null) {
            list.remove((Pending$keyMap$2) this.options);
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        saveableStateRegistryImpl.valueProviders.put(str, list);
    }

    public void up() {
        ArrayList arrayList = (ArrayList) this.defaults;
        if (arrayList.isEmpty()) {
            AnchoredGroupPath.throwIllegalStateException("empty stack");
            throw null;
        }
        this.options = arrayList.remove(arrayList.size() - 1);
    }

    public ImageLoader$Builder(ViewModelStore store, ViewModelProvider.Factory factory, BasePlayer extras) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(extras, "extras");
        this.applicationContext = store;
        this.defaults = factory;
        this.options = extras;
    }

    public ImageLoader$Builder(List list) {
        this.applicationContext = list;
        this.defaults = new TrackOutput[list.size()];
        this.options = new ReorderingSeiMessageQueue(new Snapshot$Companion$$ExternalSyntheticLambda0(17, this));
    }

    public void init(DataSource dataSource, Uri uri, Map map, long j, long j2, ProgressiveMediaPeriod progressiveMediaPeriod) {
        boolean z;
        DefaultExtractorInput defaultExtractorInput = new DefaultExtractorInput(dataSource, j, j2);
        this.options = defaultExtractorInput;
        if (((Extractor) this.defaults) != null) {
            return;
        }
        Extractor[] createExtractors = ((ExtractorsFactory) this.applicationContext).createExtractors(uri, map);
        ImmutableList.Builder builderWithExpectedSize = ImmutableList.builderWithExpectedSize(createExtractors.length);
        boolean z2 = true;
        if (createExtractors.length == 1) {
            this.defaults = createExtractors[0];
        } else {
            int length = createExtractors.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                Extractor extractor = createExtractors[i];
                try {
                } catch (EOFException unused) {
                    z = ((Extractor) this.defaults) != null || defaultExtractorInput.position == j;
                } catch (Throwable th) {
                    if (((Extractor) this.defaults) == null && defaultExtractorInput.position != j) {
                        z2 = false;
                    }
                    Log.checkState(z2);
                    defaultExtractorInput.peekBufferPosition = 0;
                    throw th;
                }
                if (extractor.sniff(defaultExtractorInput)) {
                    this.defaults = extractor;
                    defaultExtractorInput.peekBufferPosition = 0;
                    break;
                } else {
                    builderWithExpectedSize.addAll(extractor.getSniffFailureDetails());
                    z = ((Extractor) this.defaults) != null || defaultExtractorInput.position == j;
                    Log.checkState(z);
                    defaultExtractorInput.peekBufferPosition = 0;
                    i++;
                }
            }
            if (((Extractor) this.defaults) == null) {
                StringBuilder sb = new StringBuilder("None of the available extractors (");
                Joiner joiner = new Joiner(", ");
                Iterator it = Maps.transform(new FrameworkMediaDrm$$ExternalSyntheticLambda0(24), ImmutableList.copyOf(createExtractors)).iterator();
                StringBuilder sb2 = new StringBuilder();
                joiner.appendTo(sb2, it);
                sb.append(sb2.toString());
                sb.append(") could read the stream.");
                String sb3 = sb.toString();
                uri.getClass();
                RegularImmutableList build = builderWithExpectedSize.build();
                UnrecognizedInputFormatException unrecognizedInputFormatException = new UnrecognizedInputFormatException(sb3, null, false, 1);
                ImmutableList.copyOf((Collection) build);
                throw unrecognizedInputFormatException;
            }
        }
        ((Extractor) this.defaults).init(progressiveMediaPeriod);
    }

    public ImageLoader$Builder(String str) {
        Format.Builder builder = new Format.Builder();
        builder.sampleMimeType = MimeTypes.normalizeMimeType(str);
        this.applicationContext = new Format(builder);
    }

    public ImageLoader$Builder(ExtractorOutput extractorOutput, SubtitleParser.Factory factory) {
        this.applicationContext = extractorOutput;
        this.defaults = factory;
        this.options = new SparseArray();
    }

    public ImageLoader$Builder(int i) {
        switch (i) {
            case OffsetKt.End /* 6 */:
                this.defaults = new Pending$keyMap$2(27, this);
                break;
            case OffsetKt.Left /* 10 */:
                this.options = new Lock(12, false);
                break;
            case 12:
                this.applicationContext = new WeakHashMap();
                this.defaults = new WeakHashMap();
                this.options = new WeakHashMap();
                break;
            case 21:
                this.applicationContext = new Object();
                break;
            case 22:
                LoudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0 loudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0 = LoudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0.DEFAULT;
                this.applicationContext = new HashSet();
                this.defaults = loudnessCodecController$LoudnessParameterUpdateListener$$ExternalSyntheticLambda0;
                break;
            default:
                this.applicationContext = new AtomicReference(ThreadMap_jvmKt.emptyThreadMap);
                this.defaults = new Object();
                break;
        }
    }

    public ImageLoader$Builder(ConnectivityManager connectivityManager, SystemCallbacks systemCallbacks) {
        this.applicationContext = connectivityManager;
        this.defaults = systemCallbacks;
        ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: coil.network.RealNetworkObserver$networkCallback$1
            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onAvailable(Network network) {
                ImageLoader$Builder.access$onConnectivityChange(ImageLoader$Builder.this, network, true);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onLost(Network network) {
                ImageLoader$Builder.access$onConnectivityChange(ImageLoader$Builder.this, network, false);
            }
        };
        this.options = networkCallback;
        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), networkCallback);
    }

    public ImageLoader$Builder(AudioProcessor... audioProcessorArr) {
        SilenceSkippingAudioProcessor silenceSkippingAudioProcessor = new SilenceSkippingAudioProcessor();
        SonicAudioProcessor sonicAudioProcessor = new SonicAudioProcessor();
        sonicAudioProcessor.speed = 1.0f;
        sonicAudioProcessor.pitch = 1.0f;
        AudioProcessor.AudioFormat audioFormat = AudioProcessor.AudioFormat.NOT_SET;
        sonicAudioProcessor.pendingInputAudioFormat = audioFormat;
        sonicAudioProcessor.pendingOutputAudioFormat = audioFormat;
        sonicAudioProcessor.inputAudioFormat = audioFormat;
        sonicAudioProcessor.outputAudioFormat = audioFormat;
        ByteBuffer byteBuffer = AudioProcessor.EMPTY_BUFFER;
        sonicAudioProcessor.buffer = byteBuffer;
        sonicAudioProcessor.shortBuffer = byteBuffer.asShortBuffer();
        sonicAudioProcessor.outputBuffer = byteBuffer;
        sonicAudioProcessor.pendingOutputSampleRate = -1;
        AudioProcessor[] audioProcessorArr2 = new AudioProcessor[audioProcessorArr.length + 2];
        this.applicationContext = audioProcessorArr2;
        System.arraycopy(audioProcessorArr, 0, audioProcessorArr2, 0, audioProcessorArr.length);
        this.defaults = silenceSkippingAudioProcessor;
        this.options = sonicAudioProcessor;
        audioProcessorArr2[audioProcessorArr.length] = silenceSkippingAudioProcessor;
        audioProcessorArr2[audioProcessorArr.length + 1] = sonicAudioProcessor;
    }

    public ImageLoader$Builder(TypefaceResult$Immutable typefaceResult$Immutable, ImageLoader$Builder imageLoader$Builder) {
        this.applicationContext = typefaceResult$Immutable;
        this.defaults = imageLoader$Builder;
        this.options = typefaceResult$Immutable.value;
    }

    public ImageLoader$Builder(LayoutNode layoutNode) {
        this.applicationContext = layoutNode;
        this.defaults = new ArrayList();
        this.options = layoutNode;
    }
}
