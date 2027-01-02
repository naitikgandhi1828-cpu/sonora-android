package coil.request;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Network;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Rating;
import androidx.media3.common.StarRating;
import androidx.media3.session.LibraryResult;
import androidx.media3.session.MediaLibraryService$MediaLibrarySession;
import androidx.media3.session.MediaSession$ControllerInfo;
import androidx.media3.session.MediaSession$MediaItemsWithStartPosition;
import androidx.media3.session.legacy.MediaMetadataCompat;
import androidx.media3.session.legacy.RatingCompat;
import coil.EventListener$Companion$NONE$1;
import coil.RealImageLoader;
import coil.decode.DataSource;
import coil.disk.DiskLruCache;
import coil.disk.RealDiskCache;
import coil.intercept.RealInterceptorChain;
import coil.key.Keyer;
import coil.memory.MemoryCache$Key;
import coil.memory.MemoryCache$Value;
import coil.memory.RealMemoryCache;
import coil.memory.RealWeakMemoryCache;
import coil.size.Dimension;
import coil.size.Scale;
import coil.size.Size;
import coil.util.Collections;
import coil.util.Requests;
import coil.util.SystemCallbacks;
import coil.util.Utils;
import com.google.android.gms.signin.zaa;
import com.google.common.util.concurrent.ImmediateFuture;
import com.google.common.util.concurrent.ListenableFuture;
import com.sonora.player.App;
import com.sonora.player.audio.PlaybackService;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.audio.dsp.BiquadBank;
import com.sonora.player.audio.dsp.DspEngine;
import com.sonora.player.audio.dsp.DspParams;
import com.sonora.player.audio.dsp.SonoraDspUnit;
import com.sonora.player.auto.AutoLibrary;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.EmptyMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.math.MathKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1$1;
import kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.internal.JsonPath$Tombstone;
import okhttp3.ConnectionPool;
import okhttp3.Dns;

/* loaded from: classes.dex */
public final class RequestService implements Dns, Flow {
    public final Object systemCallbacks;

    public /* synthetic */ RequestService(Object obj) {
        this.systemCallbacks = obj;
    }

    public static ErrorResult errorResult(ImageRequest imageRequest, Throwable th) {
        Drawable drawable;
        if (th instanceof NullRequestDataException) {
            DefaultRequestOptions defaultRequestOptions = imageRequest.defaults;
            drawable = defaultRequestOptions.fallback;
            DefaultRequestOptions defaultRequestOptions2 = Requests.DEFAULT_REQUEST_OPTIONS;
            if (drawable == null) {
                drawable = defaultRequestOptions.error;
            }
        } else {
            drawable = imageRequest.defaults.error;
            DefaultRequestOptions defaultRequestOptions3 = Requests.DEFAULT_REQUEST_OPTIONS;
        }
        return new ErrorResult(drawable, imageRequest, th);
    }

    public static SuccessResult newResult(RealInterceptorChain realInterceptorChain, ImageRequest imageRequest, MemoryCache$Key memoryCache$Key, MemoryCache$Value memoryCache$Value) {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(imageRequest.context.getResources(), memoryCache$Value.bitmap);
        DataSource dataSource = DataSource.MEMORY_CACHE;
        Map map = memoryCache$Value.extras;
        Object obj = map.get("coil#disk_cache_key");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("coil#is_sampled");
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        boolean booleanValue = bool != null ? bool.booleanValue() : false;
        Bitmap.Config config = Utils.DEFAULT_BITMAP_CONFIG;
        return new SuccessResult(bitmapDrawable, imageRequest, dataSource, memoryCache$Key, str, booleanValue, realInterceptorChain != null && realInterceptorChain.isPlaceholderCached);
    }

    public static int stars(Rating rating) {
        StarRating starRating = rating instanceof StarRating ? (StarRating) rating : null;
        if (starRating == null) {
            return 0;
        }
        StarRating starRating2 = starRating.isRated() ? starRating : null;
        if (starRating2 != null) {
            return Collections.coerceIn(MathKt.roundToInt(starRating2.starRating), 0, 5);
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(FlowCollector flowCollector, Continuation continuation) {
        FlowKt__LimitKt$take$$inlined$unsafeFlow$1$1 flowKt__LimitKt$take$$inlined$unsafeFlow$1$1;
        int i;
        AbortFlowException e;
        Object obj;
        if (continuation instanceof FlowKt__LimitKt$take$$inlined$unsafeFlow$1$1) {
            flowKt__LimitKt$take$$inlined$unsafeFlow$1$1 = (FlowKt__LimitKt$take$$inlined$unsafeFlow$1$1) continuation;
            int i2 = flowKt__LimitKt$take$$inlined$unsafeFlow$1$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                flowKt__LimitKt$take$$inlined$unsafeFlow$1$1.label = i2 - Integer.MIN_VALUE;
                Object obj2 = flowKt__LimitKt$take$$inlined$unsafeFlow$1$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = flowKt__LimitKt$take$$inlined$unsafeFlow$1$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    Object obj3 = new Object();
                    Ref$IntRef ref$IntRef = new Ref$IntRef();
                    try {
                        ConnectionPool connectionPool = (ConnectionPool) this.systemCallbacks;
                        try {
                            FlowKt__LimitKt$take$2$1 flowKt__LimitKt$take$2$1 = new FlowKt__LimitKt$take$2$1(ref$IntRef, flowCollector, obj3, 0);
                            flowKt__LimitKt$take$$inlined$unsafeFlow$1$1.L$0 = obj3;
                            flowKt__LimitKt$take$$inlined$unsafeFlow$1$1.label = 1;
                            if (connectionPool.collect(flowKt__LimitKt$take$2$1, flowKt__LimitKt$take$$inlined$unsafeFlow$1$1) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } catch (AbortFlowException e2) {
                            e = e2;
                            obj = obj3;
                            if (e.owner != obj) {
                                throw e;
                            }
                            return Unit.INSTANCE;
                        }
                    } catch (AbortFlowException e3) {
                        e = e3;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = flowKt__LimitKt$take$$inlined$unsafeFlow$1$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj2);
                    } catch (AbortFlowException e4) {
                        e = e4;
                        if (e.owner != obj) {
                        }
                        return Unit.INSTANCE;
                    }
                }
                return Unit.INSTANCE;
            }
        }
        flowKt__LimitKt$take$$inlined$unsafeFlow$1$1 = new FlowKt__LimitKt$take$$inlined$unsafeFlow$1$1(this, continuation);
        Object obj22 = flowKt__LimitKt$take$$inlined$unsafeFlow$1$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = flowKt__LimitKt$take$$inlined$unsafeFlow$1$1.label;
        if (i != 0) {
        }
        return Unit.INSTANCE;
    }

    public RealDiskCache.RealSnapshot commitAndOpenSnapshot$1() {
        DiskLruCache.Snapshot snapshot;
        DiskLruCache.Editor editor = (DiskLruCache.Editor) this.systemCallbacks;
        DiskLruCache diskLruCache = (DiskLruCache) editor.this$0;
        synchronized (diskLruCache) {
            editor.complete(true);
            snapshot = diskLruCache.get(((DiskLruCache.Entry) editor.entry).key);
        }
        if (snapshot != null) {
            return new RealDiskCache.RealSnapshot(snapshot);
        }
        return null;
    }

    public Object get(SerialDescriptor descriptor, JsonPath$Tombstone jsonPath$Tombstone) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Map map = (Map) ((ConcurrentHashMap) this.systemCallbacks).get(descriptor);
        Object obj = map != null ? map.get(jsonPath$Tombstone) : null;
        if (obj == null) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x0151, code lost:
    
        if (r0 != false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0159, code lost:
    
        if (r6 == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x013d, code lost:
    
        if (java.lang.Math.abs(r7 - r1) <= 1) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0149, code lost:
    
        if (java.lang.Math.abs(r2 - r3) <= r5) goto L105;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MemoryCache$Value getCacheValue(ImageRequest imageRequest, MemoryCache$Key memoryCache$Key, Size size, Scale scale) {
        MemoryCache$Value memoryCache$Value;
        Scale scale2;
        int i;
        MemoryCache$Value memoryCache$Value2;
        ?? r5;
        boolean z;
        boolean z2;
        MemoryCache$Value memoryCache$Value3;
        if (!imageRequest.memoryCachePolicy.readEnabled) {
            return null;
        }
        RealMemoryCache realMemoryCache = (RealMemoryCache) ((RealImageLoader) this.systemCallbacks).memoryCacheLazy.getValue();
        if (realMemoryCache != null) {
            memoryCache$Value = realMemoryCache.strongMemoryCache.get(memoryCache$Key);
            if (memoryCache$Value == null) {
                RealWeakMemoryCache realWeakMemoryCache = realMemoryCache.weakMemoryCache;
                synchronized (realWeakMemoryCache) {
                    try {
                        ArrayList arrayList = (ArrayList) ((LinkedHashMap) realWeakMemoryCache.cache).get(memoryCache$Key);
                        memoryCache$Value3 = null;
                        if (arrayList != null) {
                            int size2 = arrayList.size();
                            int i2 = 0;
                            while (true) {
                                if (i2 >= size2) {
                                    break;
                                }
                                RealWeakMemoryCache.InternalValue internalValue = (RealWeakMemoryCache.InternalValue) arrayList.get(i2);
                                Bitmap bitmap = (Bitmap) internalValue.bitmap.get();
                                MemoryCache$Value memoryCache$Value4 = bitmap != null ? new MemoryCache$Value(bitmap, internalValue.extras) : null;
                                if (memoryCache$Value4 != null) {
                                    memoryCache$Value3 = memoryCache$Value4;
                                    break;
                                }
                                i2++;
                            }
                            int i3 = realWeakMemoryCache.operationsSinceCleanUp;
                            realWeakMemoryCache.operationsSinceCleanUp = i3 + 1;
                            if (i3 >= 10) {
                                realWeakMemoryCache.cleanUp$coil_base_release();
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                memoryCache$Value = memoryCache$Value3;
            }
        } else {
            memoryCache$Value = null;
        }
        if (memoryCache$Value != null) {
            Bitmap bitmap2 = memoryCache$Value.bitmap;
            Bitmap.Config config = bitmap2.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            if (config != Bitmap.Config.HARDWARE || imageRequest.allowHardware) {
                Object obj = memoryCache$Value.extras.get("coil#is_sampled");
                Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                boolean booleanValue = bool != null ? bool.booleanValue() : false;
                if (!Intrinsics.areEqual(size, Size.ORIGINAL)) {
                    String str = (String) memoryCache$Key.extras.get("coil#transformation_size");
                    if (str != null) {
                        z = str.equals(size.toString());
                        memoryCache$Value2 = memoryCache$Value;
                    } else {
                        int width = bitmap2.getWidth();
                        int height = bitmap2.getHeight();
                        Dimension dimension = size.width;
                        int i4 = dimension instanceof Dimension.Pixels ? ((Dimension.Pixels) dimension).px : Integer.MAX_VALUE;
                        Dimension dimension2 = size.height;
                        if (dimension2 instanceof Dimension.Pixels) {
                            i = ((Dimension.Pixels) dimension2).px;
                            scale2 = scale;
                        } else {
                            scale2 = scale;
                            i = Integer.MAX_VALUE;
                        }
                        double computeSizeMultiplier = zaa.computeSizeMultiplier(width, height, i4, i, scale2);
                        boolean allowInexactSize = Requests.getAllowInexactSize(imageRequest);
                        if (allowInexactSize) {
                            memoryCache$Value2 = memoryCache$Value;
                            double d = computeSizeMultiplier > 1.0d ? 1.0d : computeSizeMultiplier;
                            if (Math.abs(i4 - (width * d)) > 1.0d && Math.abs(i - (d * height)) > 1.0d) {
                                r5 = 1;
                            }
                            z = true;
                        } else {
                            memoryCache$Value2 = memoryCache$Value;
                            if (i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE) {
                                r5 = 1;
                            } else {
                                r5 = 1;
                                r5 = 1;
                            }
                            if (i != Integer.MIN_VALUE && i != Integer.MAX_VALUE) {
                                r5 = r5;
                            }
                            z = r5;
                        }
                        if (computeSizeMultiplier != 1.0d) {
                        }
                        if (computeSizeMultiplier > 1.0d) {
                        }
                        z = r5;
                    }
                } else if (booleanValue) {
                    memoryCache$Value2 = memoryCache$Value;
                    z = false;
                } else {
                    memoryCache$Value2 = memoryCache$Value;
                    z = true;
                }
                z2 = z;
            } else {
                memoryCache$Value2 = memoryCache$Value;
                z2 = false;
            }
            if (z2) {
                return memoryCache$Value2;
            }
        }
        return null;
    }

    @Override // okhttp3.Dns
    public List lookup(String hostname) {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        try {
            InetAddress[] allByName = ((Network) this.systemCallbacks).getAllByName(hostname);
            Intrinsics.checkNotNullExpressionValue(allByName, "getAllByName(...)");
            return ArraysKt.toList(allByName);
        } catch (UnknownHostException e) {
            throw e;
        } catch (Exception e2) {
            UnknownHostException unknownHostException = new UnknownHostException(hostname);
            unknownHostException.initCause(e2);
            throw unknownHostException;
        }
    }

    public MemoryCache$Key newCacheKey(ImageRequest imageRequest, Object obj, Options options, EventListener$Companion$NONE$1 eventListener$Companion$NONE$1) {
        String str;
        Map linkedHashMap;
        imageRequest.getClass();
        List list = ((RealImageLoader) this.systemCallbacks).components.keyers;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                str = null;
                break;
            }
            Pair pair = (Pair) list.get(i);
            Keyer keyer = (Keyer) pair.first;
            if (((Class) pair.second).isAssignableFrom(obj.getClass())) {
                Intrinsics.checkNotNull(keyer, "null cannot be cast to non-null type coil.key.Keyer<kotlin.Any>");
                str = keyer.key(obj, options);
                if (str != null) {
                    break;
                }
            }
            i++;
        }
        if (str == null) {
            return null;
        }
        Map map = imageRequest.parameters.entries;
        boolean isEmpty = map.isEmpty();
        EmptyMap emptyMap = EmptyMap.INSTANCE;
        if (isEmpty) {
            linkedHashMap = emptyMap;
        } else {
            linkedHashMap = new LinkedHashMap();
            Iterator it = map.entrySet().iterator();
            if (it.hasNext()) {
                ((Map.Entry) it.next()).getValue().getClass();
                throw new ClassCastException();
            }
        }
        imageRequest.transformations.getClass();
        return linkedHashMap.isEmpty() ? new MemoryCache$Key(str, emptyMap) : new MemoryCache$Key(str, MapsKt__MapsKt.toMutableMap(linkedHashMap));
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004f, code lost:
    
        if (r10 != null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
    
        r6 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a2, code lost:
    
        if (r10 != null) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImmediateFuture onGetItem(MediaLibraryService$MediaLibrarySession session, MediaSession$ControllerInfo browser, String mediaId) {
        MediaItem item;
        Object obj;
        MediaItem mediaItem;
        Object obj2;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(browser, "browser");
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        AutoLibrary autoLibrary = ((PlaybackService) this.systemCallbacks).auto;
        if (autoLibrary != null) {
            if (mediaId.equals("sonora.root")) {
                item = AutoLibrary.folder("sonora.root", "Sonora", null, null, 20);
            } else {
                List children = autoLibrary.children("sonora.root");
                if (children != null) {
                    Iterator it = children.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        obj2 = it.next();
                        if (Intrinsics.areEqual(((MediaItem) obj2).mediaId, mediaId)) {
                            break;
                        }
                    }
                    mediaItem = (MediaItem) obj2;
                }
                List children2 = StringsKt__StringsJVMKt.startsWith(mediaId, "sonora.album/", false) ? autoLibrary.children("sonora.albums") : StringsKt__StringsJVMKt.startsWith(mediaId, "sonora.playlist/", false) ? autoLibrary.children("sonora.playlists") : StringsKt__StringsJVMKt.startsWith(mediaId, "sonora.folder/", false) ? autoLibrary.children("sonora.folders") : null;
                if (children2 != null) {
                    Iterator it2 = children2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it2.next();
                        if (Intrinsics.areEqual(((MediaItem) obj).mediaId, mediaId)) {
                            break;
                        }
                    }
                    mediaItem = (MediaItem) obj;
                }
                item = autoLibrary.library.track(mediaId) != null ? autoLibrary.items.item(mediaId) : null;
            }
            MediaItem mediaItem2 = item;
            if (mediaItem2 != null) {
                LibraryResult.verifyMediaItem(mediaItem2);
                return new ImmediateFuture(new LibraryResult(0, SystemClock.elapsedRealtime(), null, null, mediaItem2, 2));
            }
        }
        return new ImmediateFuture(LibraryResult.ofError(-3));
    }

    public ListenableFuture onPlaybackResumption(MediaLibraryService$MediaLibrarySession session, MediaSession$ControllerInfo controller) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(controller, "controller");
        PlayerController player = App.getPlayer();
        List queue = player.getQueue();
        if (queue.isEmpty()) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Nothing to resume");
            ImmediateFuture.ImmediateFailedFuture immediateFailedFuture = new ImmediateFuture.ImmediateFailedFuture();
            immediateFailedFuture.setException(unsupportedOperationException);
            return immediateFailedFuture;
        }
        player.pendingQueueSourceName = (String) player.queueSourceName$delegate.getValue();
        player.resumeRequestedAt = SystemClock.elapsedRealtime();
        return new ImmediateFuture(new MediaSession$MediaItemsWithStartPosition(player.items.items(queue), Collections.coerceIn(player.currentIndex$delegate.getIntValue(), 0, queue.size() - 1), (long) (player.elapsed(player.position) * 1000)));
    }

    public Options options(ImageRequest imageRequest, Size size) {
        boolean z;
        imageRequest.transformations.getClass();
        Bitmap.Config config = Bitmap.Config.HARDWARE;
        Bitmap.Config config2 = imageRequest.bitmapConfig;
        if (config2 == config && config2 == config && !imageRequest.allowHardware) {
            config2 = Bitmap.Config.ARGB_8888;
        }
        Dimension dimension = size.width;
        Dimension.Undefined undefined = Dimension.Undefined.INSTANCE;
        Scale scale = (dimension.equals(undefined) || size.height.equals(undefined)) ? Scale.FIT : imageRequest.scale;
        if (imageRequest.allowRgb565) {
            imageRequest.transformations.getClass();
            if (config2 != Bitmap.Config.ALPHA_8) {
                z = true;
                return new Options(imageRequest.context, config2, null, size, scale, Requests.getAllowInexactSize(imageRequest), z, imageRequest.premultipliedAlpha, null, imageRequest.headers, imageRequest.tags, imageRequest.parameters, imageRequest.memoryCachePolicy, imageRequest.diskCachePolicy, imageRequest.networkCachePolicy);
            }
        }
        z = false;
        return new Options(imageRequest.context, config2, null, size, scale, Requests.getAllowInexactSize(imageRequest), z, imageRequest.premultipliedAlpha, null, imageRequest.headers, imageRequest.tags, imageRequest.parameters, imageRequest.memoryCachePolicy, imageRequest.diskCachePolicy, imageRequest.networkCachePolicy);
    }

    /* JADX WARN: Code restructure failed: missing block: B:209:0x037e, code lost:
    
        if (r0 < 1.0f) goto L148;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:294:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:297:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void process(float[] fArr, int i) {
        boolean z;
        DspEngine.Staged staged;
        int i2;
        DspEngine dspEngine;
        BiquadBank biquadBank;
        BiquadBank biquadBank2;
        float[] fArr2;
        float[] fArr3;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        int i7;
        float f2;
        int i8;
        float m;
        float f3;
        float f4;
        float f5;
        float f6;
        int i9;
        int i10;
        int i11;
        boolean z2;
        float[] samples = fArr;
        Intrinsics.checkNotNullParameter(samples, "samples");
        DspEngine dspEngine2 = (DspEngine) this.systemCallbacks;
        dspEngine2.getClass();
        int i12 = 2;
        if (!dspEngine2.configured) {
            dspEngine2.configure(48000, 2);
        }
        int i13 = 0;
        if (dspEngine2.resetPending) {
            dspEngine2.resetPending = false;
            dspEngine2.hardReset();
        }
        DspEngine.Staged staged2 = (DspEngine.Staged) dspEngine2.staged.get();
        int min = Math.min(i, samples.length / dspEngine2.channels);
        int i14 = 1;
        float f7 = 1.0f;
        if (!dspEngine2.engineOn) {
            if (!staged2.params.needsProcessing || min <= 0) {
                if (min > 0) {
                    dspEngine2.flowing = true;
                    return;
                }
                return;
            }
            dspEngine2.eq.clear();
            dspEngine2.tone.clear();
            dspEngine2.dsp.clear();
            if (dspEngine2.flowing || System.nanoTime() - dspEngine2.resetNanos > dspEngine2.midSongAfterNanos) {
                dspEngine2.inGain = 1.0f;
                dspEngine2.inGainTarget = 1.0f;
                dspEngine2.inGainInc = 0.0f;
                dspEngine2.inGainLeft = 0;
                for (int i15 = 0; i15 < 10; i15++) {
                    dspEngine2.eq.setIdentity(i15, true);
                }
                BiquadBank biquadBank3 = dspEngine2.tone;
                biquadBank3.setIdentity(0, true);
                biquadBank3.setIdentity(1, true);
                dspEngine2.dsp.setNeutral();
                dspEngine2.apply(staged2, false);
            } else {
                dspEngine2.apply(staged2, true);
            }
            dspEngine2.engineOn = true;
        } else if (staged2 != dspEngine2.applied) {
            Intrinsics.checkNotNull(staged2);
            dspEngine2.apply(staged2, false);
        }
        if (min <= 0) {
            return;
        }
        int i16 = 0;
        while (i16 < min) {
            int min2 = Math.min(512, min - i16);
            int i17 = dspEngine2.channels;
            float[][] fArr4 = dspEngine2.ch;
            float[] fArr5 = fArr4[i13];
            float[] fArr6 = fArr4[i14];
            int i18 = i16 * i17;
            if (i17 == i14) {
                int i19 = i13;
                int i20 = i18;
                while (i19 < min2) {
                    fArr5[i19] = DspEngine.clean(samples[i20]);
                    i19++;
                    i20++;
                }
            } else if (i17 != i12) {
                int i21 = i18;
                for (int i22 = i13; i22 < min2; i22++) {
                    int i23 = i13;
                    while (i23 < i17) {
                        fArr4[i23][i22] = DspEngine.clean(samples[i21]);
                        i23++;
                        i21++;
                    }
                }
            } else {
                int i24 = i18;
                for (int i25 = i13; i25 < min2; i25++) {
                    fArr5[i25] = DspEngine.clean(samples[i24]);
                    fArr6[i25] = DspEngine.clean(samples[i24 + 1]);
                    i24 += i12;
                }
            }
            int i26 = dspEngine2.inGainLeft;
            if (i26 > 0 || dspEngine2.inGain != f7) {
                float f8 = dspEngine2.inGain;
                float f9 = dspEngine2.inGainInc;
                float f10 = dspEngine2.inGainTarget;
                while (i13 < i17) {
                    float[] fArr7 = fArr4[i13];
                    f8 = dspEngine2.inGain;
                    int i27 = dspEngine2.inGainLeft;
                    float f11 = f10;
                    for (int i28 = 0; i28 < min2; i28++) {
                        if (i27 > 0) {
                            i27--;
                            f8 = i27 == 0 ? f11 : f8 + f9;
                        }
                        fArr7[i28] = fArr7[i28] * f8;
                    }
                    i13++;
                    i26 = i27;
                    f10 = f11;
                }
                dspEngine2.inGain = f8;
                dspEngine2.inGainLeft = i26;
            }
            BiquadBank biquadBank4 = dspEngine2.eq;
            biquadBank4.process(fArr4, i17, min2);
            BiquadBank biquadBank5 = dspEngine2.tone;
            biquadBank5.process(fArr4, i17, min2);
            if (i17 == 1) {
                System.arraycopy(fArr5, 0, fArr6, 0, min2);
            }
            DspEngine dspEngine3 = dspEngine2;
            int i29 = min;
            dspEngine3.run(dspEngine2.hallGate, dspEngine2.hall, fArr5, fArr6, min2);
            dspEngine3.run(dspEngine2.freeverbGate, dspEngine2.freeverb, fArr5, fArr6, min2);
            dspEngine3.run(dspEngine2.reverbGate, dspEngine2.reverb, fArr5, fArr6, min2);
            dspEngine3.run(dspEngine2.spatialGate, dspEngine2.spatial, fArr5, fArr6, min2);
            int max = Math.max(2, i17);
            SonoraDspUnit sonoraDspUnit = dspEngine2.dsp;
            sonoraDspUnit.getClass();
            if (sonoraDspUnit.isNeutral()) {
                dspEngine = dspEngine2;
                biquadBank2 = biquadBank4;
                biquadBank = biquadBank5;
                staged = staged2;
                i4 = i17;
                fArr2 = fArr5;
                i2 = i16;
                i3 = min2;
                i5 = 1;
                fArr3 = fArr6;
            } else {
                float[] fArr8 = fArr4[0];
                float[] fArr9 = fArr4[1];
                float[][] fArr10 = sonoraDspUnit.look;
                float[] fArr11 = fArr10[0];
                float[] fArr12 = fArr10[1];
                int i30 = sonoraDspUnit.lookMask;
                int i31 = sonoraDspUnit.lookSize;
                staged = staged2;
                int i32 = sonoraDspUnit.lookWrite;
                if (max > fArr10.length) {
                    max = fArr10.length;
                }
                float[] fArr13 = sonoraDspUnit.cur;
                float f12 = fArr13[0];
                float f13 = fArr13[1];
                float f14 = fArr13[2];
                float f15 = fArr13[3];
                float f16 = fArr13[4];
                float f17 = fArr13[5];
                i2 = i16;
                float[] fArr14 = sonoraDspUnit.inc;
                float f18 = fArr14[0];
                float f19 = fArr14[1];
                float f20 = fArr14[2];
                float f21 = fArr14[3];
                float f22 = fArr14[4];
                float f23 = fArr14[5];
                int i33 = sonoraDspUnit.rampLeft;
                boolean z3 = sonoraDspUnit.limiterOn;
                dspEngine = dspEngine2;
                float f24 = sonoraDspUnit.releaseCoef;
                biquadBank = biquadBank5;
                float f25 = sonoraDspUnit.attackCoef;
                biquadBank2 = biquadBank4;
                float f26 = 1 - f24;
                float f27 = sonoraDspUnit.offStep;
                float f28 = sonoraDspUnit.envelope;
                float f29 = sonoraDspUnit.gain;
                float f30 = sonoraDspUnit.ease;
                float f31 = sonoraDspUnit.easeStep;
                int i34 = i33;
                float f32 = f16;
                float f33 = f14;
                float f34 = f12;
                int i35 = i32;
                fArr2 = fArr5;
                float f35 = f29;
                float f36 = f17;
                float f37 = f15;
                float f38 = f13;
                int i36 = 0;
                fArr3 = fArr6;
                float f39 = f30;
                int i37 = min2;
                while (i36 < i37) {
                    if (i34 > 0) {
                        int i38 = i34 - 1;
                        if (i38 == 0) {
                            i9 = i38;
                            float[] fArr15 = sonoraDspUnit.tgt;
                            f34 = fArr15[0];
                            f38 = fArr15[1];
                            f33 = fArr15[2];
                            f37 = fArr15[3];
                            f32 = fArr15[4];
                            f = fArr15[5];
                        } else {
                            i9 = i38;
                            f34 += f18;
                            f38 += f19;
                            f33 += f20;
                            f37 += f21;
                            f32 += f22;
                            f = f36 + f23;
                        }
                        i6 = i9;
                    } else {
                        float f40 = f36;
                        i6 = i34;
                        f = f40;
                    }
                    float f41 = fArr8[i36] * f34;
                    float f42 = fArr9[i36] * f34;
                    if (f38 == 1.0f) {
                        i7 = i37;
                    } else {
                        float f43 = (f41 + f42) * 0.5f;
                        float f44 = (f41 - f42) * 0.5f * f38;
                        float f45 = f43 + f44;
                        float f46 = f43 - f44;
                        i7 = i37;
                        f42 = f46;
                        f41 = f45;
                    }
                    float f47 = f41 * f33;
                    float[] fArr16 = fArr13;
                    float f48 = f42 * f37;
                    int i39 = i35 & i30;
                    int i40 = (i35 - i31) & i30;
                    if (f == 1.0f) {
                        float f49 = fArr11[i40];
                        m = fArr12[i40];
                        i8 = i31;
                        f3 = f49;
                        f2 = 0.0f;
                    } else {
                        f2 = 0.0f;
                        if (f == 0.0f) {
                            i8 = i31;
                            m = f48;
                            f3 = f47;
                        } else {
                            i8 = i31;
                            float m2 = Scale$$ExternalSyntheticOutline0.m(fArr11[i40], f47, f, f47);
                            m = Scale$$ExternalSyntheticOutline0.m(fArr12[i40], f48, f, f48);
                            f3 = m2;
                        }
                    }
                    fArr11[i39] = f47;
                    fArr12[i39] = f48;
                    if (f47 < f2) {
                        f47 = -f47;
                    }
                    if (f48 < f2) {
                        f48 = -f48;
                    }
                    if (f48 > f47) {
                        f47 = f48;
                    }
                    int i41 = 2;
                    while (i41 < max) {
                        float[] fArr17 = fArr4[i41];
                        int i42 = i30;
                        float[] fArr18 = sonoraDspUnit.look[i41];
                        float[] fArr19 = fArr8;
                        float f50 = fArr17[i36] * f34;
                        float f51 = f27;
                        float f52 = fArr18[i40];
                        fArr18[i39] = f50;
                        if (f != 1.0f) {
                            f52 = f == 0.0f ? f50 : Scale$$ExternalSyntheticOutline0.m(f52, f50, f, f50);
                        }
                        fArr17[i36] = f52;
                        if (f50 < 0.0f) {
                            f50 = -f50;
                        }
                        if (f50 > f47) {
                            f47 = f50;
                        }
                        i41++;
                        i30 = i42;
                        f27 = f51;
                        fArr8 = fArr19;
                    }
                    float[] fArr20 = fArr8;
                    int i43 = i30;
                    float f53 = f27;
                    if (z3) {
                        if (f39 == 1.0f) {
                            f4 = f;
                            f6 = f32;
                        } else if (f39 == 0.0f) {
                            float[][] fArr21 = sonoraDspUnit.look;
                            int length = fArr21.length;
                            float f54 = 0.0f;
                            int i44 = 0;
                            while (i44 < length) {
                                float[] fArr22 = fArr21[i44];
                                float f55 = f;
                                int length2 = fArr22.length;
                                float[][] fArr23 = fArr21;
                                int i45 = 0;
                                while (i45 < length2) {
                                    int i46 = length2;
                                    float f56 = fArr22[i45];
                                    if (f56 < 0.0f) {
                                        f56 = -f56;
                                    }
                                    if (f56 > f54) {
                                        f54 = f56;
                                    }
                                    i45++;
                                    length2 = i46;
                                }
                                i44++;
                                f = f55;
                                fArr21 = fArr23;
                            }
                            f4 = f;
                            if (f47 > f54) {
                                f54 = f47;
                            }
                            if (f54 > f32) {
                                f5 = f54 / f32;
                                f6 = f32 * f5;
                                f39 = f5;
                            }
                            f5 = 1.0f;
                            f6 = f32 * f5;
                            f39 = f5;
                        } else {
                            f4 = f;
                            f5 = f39 * f31;
                        }
                        f28 = f47 > f28 ? f47 : f28 * f24;
                        float f57 = f28 > f6 ? f6 / f28 : 1.0f;
                        float f58 = ((f57 - f35) * (f57 < f35 ? f25 : f26)) + f35;
                        if (f58 > 1.0f) {
                            f58 = 1.0f;
                        }
                        if (f58 < 1.0E-4f) {
                            f58 = 1.0E-4f;
                        }
                        f3 *= f58;
                        m *= f58;
                        if (f3 > f6) {
                            f3 = f6;
                        } else {
                            float f59 = -f6;
                            if (f3 < f59) {
                                f3 = f59;
                            }
                        }
                        if (m > f6) {
                            m = f6;
                        } else {
                            float f60 = -f6;
                            if (m < f60) {
                                m = f60;
                            }
                        }
                        for (int i47 = 2; i47 < max; i47++) {
                            float[] fArr24 = fArr4[i47];
                            float f61 = fArr24[i36] * f58;
                            if (f61 > f6) {
                                f61 = f6;
                            } else {
                                float f62 = -f6;
                                if (f61 < f62) {
                                    f61 = f62;
                                }
                            }
                            fArr24[i36] = f61;
                        }
                        f35 = f58;
                    } else {
                        f4 = f;
                        if (f35 < 1.0f) {
                            float f63 = f35 + f53;
                            if (f63 > 1.0f) {
                                f63 = 1.0f;
                            }
                            f3 *= f63;
                            m *= f63;
                            for (int i48 = 2; i48 < max; i48++) {
                                float[] fArr25 = fArr4[i48];
                                fArr25[i36] = fArr25[i36] * f63;
                            }
                            f35 = f63;
                        }
                    }
                    fArr20[i36] = f3;
                    fArr9[i36] = m;
                    i35++;
                    i36++;
                    i34 = i6;
                    fArr13 = fArr16;
                    f36 = f4;
                    i37 = i7;
                    i31 = i8;
                    i30 = i43;
                    f27 = f53;
                    fArr8 = fArr20;
                }
                float[] fArr26 = fArr13;
                int i49 = i30;
                i3 = i37;
                fArr26[0] = f34;
                fArr26[1] = f38;
                fArr26[2] = f33;
                fArr26[3] = f37;
                fArr26[4] = f32;
                fArr26[5] = f36;
                sonoraDspUnit.rampLeft = i34;
                if (i34 == 0) {
                    for (int i50 = 0; i50 < 6; i50++) {
                        fArr14[i50] = 0.0f;
                    }
                }
                sonoraDspUnit.envelope = f28 < 1.0E-20f ? 0.0f : f28;
                sonoraDspUnit.gain = f35;
                sonoraDspUnit.ease = f39;
                sonoraDspUnit.lookWrite = i35 & i49;
                i4 = i17;
                i5 = 1;
            }
            if (i4 != i5) {
                if (i4 != 2) {
                    i10 = i3;
                    int i51 = 0;
                    boolean z4 = false;
                    while (i51 < i10) {
                        boolean z5 = z4;
                        int i52 = 0;
                        while (i52 < i4) {
                            float f64 = fArr4[i52][i51];
                            if (f64 - f64 != 0.0f) {
                                z5 = true;
                                f64 = 0.0f;
                            }
                            fArr[i18] = f64;
                            i52++;
                            i18++;
                        }
                        i51++;
                        z4 = z5;
                    }
                    z2 = z4;
                } else {
                    i10 = i3;
                    z2 = false;
                    for (int i53 = 0; i53 < i10; i53++) {
                        float f65 = fArr2[i53];
                        float f66 = fArr3[i53];
                        if (f65 - f65 != 0.0f) {
                            f65 = 0.0f;
                            z2 = true;
                        }
                        if (f66 - f66 != 0.0f) {
                            z2 = true;
                            f66 = 0.0f;
                        }
                        fArr[i18] = f65;
                        fArr[i18 + 1] = f66;
                        i18 += 2;
                    }
                }
                i11 = 2;
            } else {
                i10 = i3;
                i11 = 2;
                int i54 = 0;
                z2 = false;
                while (i54 < i10) {
                    float f67 = (fArr2[i54] + fArr3[i54]) * 0.5f;
                    if (f67 - f67 != 0.0f) {
                        f67 = 0.0f;
                        z2 = true;
                    }
                    fArr[i18] = f67;
                    i54++;
                    i18++;
                }
            }
            if (z2) {
                biquadBank2.clear();
                biquadBank.clear();
                dspEngine2 = dspEngine;
                dspEngine2.hall.clear();
                dspEngine2.freeverb.clear();
                dspEngine2.reverb.clear();
                dspEngine2.spatial.clear();
                sonoraDspUnit.clear();
            } else {
                dspEngine2 = dspEngine;
            }
            i16 = i2 + i10;
            samples = fArr;
            i12 = i11;
            min = i29;
            staged2 = staged;
            i13 = 0;
            i14 = 1;
            f7 = 1.0f;
        }
        boolean z6 = i14;
        dspEngine2.flowing = z6;
        if (staged2.params.needsProcessing) {
            return;
        }
        if (dspEngine2.inGainLeft == 0 && dspEngine2.inGain == 1.0f) {
            if (dspEngine2.eq.liveCount == 0 ? z6 ? 1 : 0 : false) {
                if ((dspEngine2.tone.liveCount == 0 ? z6 ? 1 : 0 : false) && dspEngine2.hallGate.getClosed() && dspEngine2.freeverbGate.getClosed() && dspEngine2.reverbGate.getClosed() && dspEngine2.spatialGate.getClosed() && dspEngine2.dsp.isNeutral()) {
                    z = z6 ? 1 : 0;
                    if (z) {
                        return;
                    }
                    dspEngine2.engineOn = false;
                    return;
                }
            }
        }
        z = false;
        if (z) {
        }
    }

    public void putBitmap(Bitmap bitmap, String str) {
        Integer num = (Integer) MediaMetadataCompat.METADATA_KEYS_TYPE.get(str);
        if (num != null && num.intValue() != 2) {
            throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m("The ", str, " key cannot be used to put a Bitmap"));
        }
        ((Bundle) this.systemCallbacks).putParcelable(str, bitmap);
    }

    public void putLong(long j, String str) {
        Integer num = (Integer) MediaMetadataCompat.METADATA_KEYS_TYPE.get(str);
        if (num != null && num.intValue() != 0) {
            throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m("The ", str, " key cannot be used to put a long"));
        }
        ((Bundle) this.systemCallbacks).putLong(str, j);
    }

    public void putRating(String str, RatingCompat ratingCompat) {
        Object obj;
        Integer num = (Integer) MediaMetadataCompat.METADATA_KEYS_TYPE.get(str);
        if (num != null && num.intValue() != 3) {
            throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m("The ", str, " key cannot be used to put a Rating"));
        }
        if (ratingCompat.mRatingObj == null) {
            boolean isRated = ratingCompat.isRated();
            int i = ratingCompat.mRatingStyle;
            if (isRated) {
                boolean z = false;
                float f = ratingCompat.mRatingValue;
                switch (i) {
                    case 1:
                        if (i == 1) {
                            z = f == 1.0f;
                        }
                        ratingCompat.mRatingObj = android.media.Rating.newHeartRating(z);
                        break;
                    case 2:
                        if (i == 2) {
                            z = f == 1.0f;
                        }
                        ratingCompat.mRatingObj = android.media.Rating.newThumbRating(z);
                        break;
                    case 3:
                    case 4:
                    case OffsetKt.Right /* 5 */:
                        ratingCompat.mRatingObj = android.media.Rating.newStarRating(i, ratingCompat.getStarRating());
                        break;
                    case OffsetKt.End /* 6 */:
                        if (i != 6 || !ratingCompat.isRated()) {
                            f = -1.0f;
                        }
                        ratingCompat.mRatingObj = android.media.Rating.newPercentageRating(f);
                        break;
                    default:
                        obj = null;
                        break;
                }
                ((Bundle) this.systemCallbacks).putParcelable(str, (Parcelable) obj);
            }
            ratingCompat.mRatingObj = android.media.Rating.newUnratedRating(i);
        }
        obj = ratingCompat.mRatingObj;
        ((Bundle) this.systemCallbacks).putParcelable(str, (Parcelable) obj);
    }

    public void putString(String str, String str2) {
        Integer num = (Integer) MediaMetadataCompat.METADATA_KEYS_TYPE.get(str);
        if (num != null && num.intValue() != 1) {
            throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m("The ", str, " key cannot be used to put a String"));
        }
        ((Bundle) this.systemCallbacks).putCharSequence(str, str2);
    }

    public void putText(String str, CharSequence charSequence) {
        Integer num = (Integer) MediaMetadataCompat.METADATA_KEYS_TYPE.get(str);
        if (num != null && num.intValue() != 1) {
            throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m("The ", str, " key cannot be used to put a CharSequence"));
        }
        ((Bundle) this.systemCallbacks).putCharSequence(str, charSequence);
    }

    public void update(Object obj) {
        int i;
        DspParams params = (DspParams) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        DspEngine dspEngine = (DspEngine) this.systemCallbacks;
        dspEngine.getClass();
        do {
            i = dspEngine.updateRate;
            dspEngine.staged.set(new DspEngine.Staged(params, i, params.eqGlobalGainDB(i)));
        } while (dspEngine.updateRate != i);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0049 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Options updateOptionsOnWorkerThread(Options options) {
        boolean z;
        boolean z2;
        Bitmap.Config config = options.config;
        CachePolicy cachePolicy = options.networkCachePolicy;
        Bitmap.Config config2 = Bitmap.Config.HARDWARE;
        if (cachePolicy.readEnabled) {
            SystemCallbacks systemCallbacks = (SystemCallbacks) this.systemCallbacks;
            synchronized (systemCallbacks) {
                systemCallbacks.registerNetworkObserver();
                z2 = systemCallbacks._isOnline;
            }
            if (!z2) {
                cachePolicy = CachePolicy.DISABLED;
                z = true;
                return !z ? new Options(options.context, config, options.colorSpace, options.size, options.scale, options.allowInexactSize, options.allowRgb565, options.premultipliedAlpha, options.diskCacheKey, options.headers, options.tags, options.parameters, options.memoryCachePolicy, options.diskCachePolicy, cachePolicy) : options;
            }
        }
        z = false;
        if (!z) {
        }
    }

    public RequestService(RealImageLoader realImageLoader, SystemCallbacks systemCallbacks) {
        this.systemCallbacks = systemCallbacks;
    }

    public RequestService(RealImageLoader realImageLoader, RequestService requestService) {
        this.systemCallbacks = realImageLoader;
    }

    public RequestService(int i) {
        switch (i) {
            case OffsetKt.Right /* 5 */:
                this.systemCallbacks = new CountDownLatch(1);
                break;
            case 7:
                DspEngine dspEngine = new DspEngine();
                this.systemCallbacks = dspEngine;
                dspEngine.midSongAfterNanos = Long.MAX_VALUE;
                break;
            case 12:
                this.systemCallbacks = new ConcurrentHashMap(16);
                break;
            case 13:
                this.systemCallbacks = new LinkedHashSet();
                break;
            default:
                this.systemCallbacks = new Bundle();
                break;
        }
    }
}
