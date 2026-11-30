package okhttp3;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.util.Log;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.lazy.LazyListMeasureResult;
import androidx.compose.foundation.lazy.LazyListMeasuredItem;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.media3.session.legacy.MediaControllerCompat$MediaControllerImplApi29;
import androidx.media3.session.legacy.MediaSessionCompat$Token;
import androidx.profileinstaller.ProfileInstallReceiver;
import androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback;
import coil.memory.MemoryCache$Key;
import coil.memory.MemoryCache$Value;
import coil.memory.RealWeakMemoryCache;
import coil.memory.StrongMemoryCache;
import coil.network.HttpException;
import coil.util.Bitmaps;
import com.google.android.gms.auth.api.identity.AuthorizationRequest;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.common.internal.service.zai;
import com.google.android.gms.common.internal.service.zap;
import com.google.android.gms.internal.base.zac;
import com.google.android.gms.internal.p000authapi.zbc;
import com.google.android.gms.internal.p000authapi.zbf;
import com.google.android.gms.internal.p000authapi.zbj;
import com.google.android.gms.internal.p000authapi.zby;
import com.google.android.gms.internal.p000authapi.zbz;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.common.collect.Maps;
import com.google.common.collect.MultimapBuilder$ArrayListSupplier;
import com.google.common.collect.Multimaps$CustomListMultimap;
import com.sonora.player.audio.EQRouteMemory$start$4;
import com.sonora.player.audio.PlaybackService;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.flow.AbstractFlow$collect$1;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.SafeCollector;
import okhttp3.internal.Util$$ExternalSyntheticLambda1;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.RealConnectionPool;
import sh.calvin.reorderable.AbsolutePixelPadding;
import sh.calvin.reorderable.CollectionScrollPadding;
import sh.calvin.reorderable.ReorderableLazyListKt$toLazyCollectionItemInfo$1;
import sh.calvin.reorderable.ScrollAreaOffsets;

/* loaded from: classes.dex */
public final class ConnectionPool implements ProfileInstaller$DiagnosticsCallback, StrongMemoryCache, RemoteCall, Flow {
    public final /* synthetic */ int $r8$classId;
    public final Object delegate;

    public /* synthetic */ ConnectionPool(int i, Object obj) {
        this.$r8$classId = i;
        this.delegate = obj;
    }

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public void accept(Object obj, Object obj2) {
        Object obj3 = this.delegate;
        switch (this.$r8$classId) {
            case OffsetKt.Right /* 5 */:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                zai zaiVar = (zai) ((zap) obj).getService();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(zaiVar.zzb);
                int i = zac.$r8$clinit;
                TelemetryData telemetryData = (TelemetryData) obj3;
                if (telemetryData == null) {
                    obtain.writeInt(0);
                } else {
                    obtain.writeInt(1);
                    telemetryData.writeToParcel(obtain, 0);
                }
                try {
                    zaiVar.zza.transact(1, obtain, null, 1);
                    obtain.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    obtain.recycle();
                    throw th;
                }
            default:
                zby zbyVar = new zby((TaskCompletionSource) obj2);
                zbj zbjVar = (zbj) ((zbf) obj).getService();
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken(zbjVar.zzb);
                int i2 = zbc.$r8$clinit;
                obtain2.writeStrongBinder(zbyVar);
                obtain2.writeInt(1);
                ((AuthorizationRequest) obj3).writeToParcel(obtain2, 0);
                zbjVar.zbb(obtain2, 1);
                return;
        }
    }

    public Multimaps$CustomListMultimap build() {
        Map createMap = ((Maps) this.delegate).createMap();
        MultimapBuilder$ArrayListSupplier multimapBuilder$ArrayListSupplier = new MultimapBuilder$ArrayListSupplier();
        Multimaps$CustomListMultimap multimaps$CustomListMultimap = new Multimaps$CustomListMultimap(createMap);
        multimaps$CustomListMultimap.factory = multimapBuilder$ArrayListSupplier;
        return multimaps$CustomListMultimap;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003a  */
    /* JADX WARN: Type inference failed for: r5v8, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function2] */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(FlowCollector flowCollector, Continuation continuation) {
        AbstractFlow$collect$1 abstractFlow$collect$1;
        int i;
        SafeCollector safeCollector;
        switch (this.$r8$classId) {
            case OffsetKt.Start /* 9 */:
                Object collect = ((ConnectionPool) this.delegate).collect(new EQRouteMemory$start$4.AnonymousClass2(new Ref$IntRef(), 7, flowCollector), continuation);
                return collect == CoroutineSingletons.COROUTINE_SUSPENDED ? collect : Unit.INSTANCE;
            default:
                if (continuation instanceof AbstractFlow$collect$1) {
                    abstractFlow$collect$1 = (AbstractFlow$collect$1) continuation;
                    int i2 = abstractFlow$collect$1.label;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        abstractFlow$collect$1.label = i2 - Integer.MIN_VALUE;
                        Object obj = abstractFlow$collect$1.result;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        i = abstractFlow$collect$1.label;
                        Unit unit = Unit.INSTANCE;
                        if (i != 0) {
                            ResultKt.throwOnFailure(obj);
                            CoroutineContext coroutineContext = abstractFlow$collect$1._context;
                            Intrinsics.checkNotNull(coroutineContext);
                            SafeCollector safeCollector2 = new SafeCollector(flowCollector, coroutineContext);
                            try {
                                abstractFlow$collect$1.L$0 = safeCollector2;
                                abstractFlow$collect$1.label = 1;
                                try {
                                    Object invoke = ((SuspendLambda) this.delegate).invoke(safeCollector2, abstractFlow$collect$1);
                                    if (invoke != coroutineSingletons) {
                                        invoke = unit;
                                    }
                                    if (invoke == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                    safeCollector = safeCollector2;
                                } catch (Throwable th) {
                                    th = th;
                                    safeCollector = safeCollector2;
                                    safeCollector.releaseIntercepted();
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            safeCollector = abstractFlow$collect$1.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                            } catch (Throwable th3) {
                                th = th3;
                                safeCollector.releaseIntercepted();
                                throw th;
                            }
                        }
                        safeCollector.releaseIntercepted();
                        return unit;
                    }
                }
                abstractFlow$collect$1 = new AbstractFlow$collect$1(this, continuation);
                Object obj2 = abstractFlow$collect$1.result;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = abstractFlow$collect$1.label;
                Unit unit2 = Unit.INSTANCE;
                if (i != 0) {
                }
                safeCollector.releaseIntercepted();
                return unit2;
        }
    }

    @Override // coil.memory.StrongMemoryCache
    public MemoryCache$Value get(MemoryCache$Key memoryCache$Key) {
        return null;
    }

    public ArrayList getItemsInContentArea(AbsolutePixelPadding absolutePixelPadding) {
        CollectionScrollPadding padding;
        ArrayList arrayList;
        Orientation orientation = getOrientation();
        boolean z = ((LazyListMeasureResult) this.delegate).reverseLayout;
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        int ordinal = orientation.ordinal();
        if (ordinal == 0) {
            padding = new CollectionScrollPadding(absolutePixelPadding.top, absolutePixelPadding.bottom);
        } else {
            if (ordinal != 1) {
                throw new HttpException();
            }
            padding = new CollectionScrollPadding(absolutePixelPadding.start, absolutePixelPadding.end);
        }
        if (z) {
            padding = new CollectionScrollPadding(padding.end, padding.start);
        } else if (z) {
            throw new HttpException();
        }
        Intrinsics.checkNotNullParameter(padding, "padding");
        ScrollAreaOffsets scrollAreaOffsets = getScrollAreaOffsets(padding);
        int ordinal2 = getOrientation().ordinal();
        float f = scrollAreaOffsets.start;
        float f2 = scrollAreaOffsets.end;
        if (ordinal2 == 0) {
            ArrayList visibleItemsInfo = getVisibleItemsInfo();
            arrayList = new ArrayList();
            Iterator it = visibleItemsInfo.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                ReorderableLazyListKt$toLazyCollectionItemInfo$1 reorderableLazyListKt$toLazyCollectionItemInfo$1 = (ReorderableLazyListKt$toLazyCollectionItemInfo$1) next;
                if (((int) (reorderableLazyListKt$toLazyCollectionItemInfo$1.m761getOffsetnOccac() & 4294967295L)) >= f && ((int) (reorderableLazyListKt$toLazyCollectionItemInfo$1.m761getOffsetnOccac() & 4294967295L)) + ((int) (reorderableLazyListKt$toLazyCollectionItemInfo$1.m762getSizeYbymL2g() & 4294967295L)) <= f2) {
                    arrayList.add(next);
                }
            }
        } else {
            if (ordinal2 != 1) {
                throw new HttpException();
            }
            ArrayList visibleItemsInfo2 = getVisibleItemsInfo();
            arrayList = new ArrayList();
            Iterator it2 = visibleItemsInfo2.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                ReorderableLazyListKt$toLazyCollectionItemInfo$1 reorderableLazyListKt$toLazyCollectionItemInfo$12 = (ReorderableLazyListKt$toLazyCollectionItemInfo$1) next2;
                if (((int) (reorderableLazyListKt$toLazyCollectionItemInfo$12.m761getOffsetnOccac() >> 32)) >= f && ((int) (reorderableLazyListKt$toLazyCollectionItemInfo$12.m761getOffsetnOccac() >> 32)) + ((int) (reorderableLazyListKt$toLazyCollectionItemInfo$12.m762getSizeYbymL2g() >> 32)) <= f2) {
                    arrayList.add(next2);
                }
            }
        }
        return arrayList;
    }

    public Orientation getOrientation() {
        return ((LazyListMeasureResult) this.delegate).orientation;
    }

    public ScrollAreaOffsets getScrollAreaOffsets(CollectionScrollPadding padding) {
        long m112getViewportSizeYbymL2g;
        Intrinsics.checkNotNullParameter(padding, "padding");
        int ordinal = getOrientation().ordinal();
        LazyListMeasureResult lazyListMeasureResult = (LazyListMeasureResult) this.delegate;
        if (ordinal == 0) {
            m112getViewportSizeYbymL2g = lazyListMeasureResult.m112getViewportSizeYbymL2g() & 4294967295L;
        } else {
            if (ordinal != 1) {
                throw new HttpException();
            }
            m112getViewportSizeYbymL2g = lazyListMeasureResult.m112getViewportSizeYbymL2g() >> 32;
        }
        return new ScrollAreaOffsets(padding.start, ((int) m112getViewportSizeYbymL2g) - padding.end);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Iterable, java.lang.Object] */
    public ArrayList getVisibleItemsInfo() {
        ?? r0 = ((LazyListMeasureResult) this.delegate).visibleItemsInfo;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(r0, 10));
        Iterator it = r0.iterator();
        while (it.hasNext()) {
            arrayList.add(new ReorderableLazyListKt$toLazyCollectionItemInfo$1((LazyListMeasuredItem) it.next(), getOrientation()));
        }
        return arrayList;
    }

    @Override // androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback
    public void onDiagnosticReceived() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // androidx.profileinstaller.ProfileInstaller$DiagnosticsCallback
    public void onResultReceived(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case OffsetKt.Right /* 5 */:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case OffsetKt.End /* 6 */:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case OffsetKt.Start /* 9 */:
            default:
                str = "";
                break;
            case OffsetKt.Left /* 10 */:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.delegate).setResultCode(i);
    }

    @Override // coil.memory.StrongMemoryCache
    public void set(MemoryCache$Key memoryCache$Key, Bitmap bitmap, Map map) {
        ((RealWeakMemoryCache) this.delegate).set(memoryCache$Key, bitmap, map, Bitmaps.getAllocationByteCountCompat(bitmap));
    }

    @Override // coil.memory.StrongMemoryCache
    public void trimMemory(int i) {
    }

    public /* synthetic */ ConnectionPool(zbz zbzVar, AuthorizationRequest authorizationRequest) {
        this.$r8$classId = 6;
        this.delegate = authorizationRequest;
    }

    public ConnectionPool(int i) {
        this.$r8$classId = i;
        switch (i) {
            case 8:
                this.delegate = AnchoredGroupPath.mutableStateOf(new float[24], NeverEqualPolicy.INSTANCE$3);
                break;
            default:
                TimeUnit timeUnit = TimeUnit.MINUTES;
                Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
                this.delegate = new RealConnectionPool(TaskRunner.INSTANCE, timeUnit);
                break;
        }
    }

    public ConnectionPool(PlaybackService playbackService, MediaSessionCompat$Token mediaSessionCompat$Token) {
        this.$r8$classId = 1;
        if (mediaSessionCompat$Token != null) {
            Collections.synchronizedSet(new HashSet());
            this.delegate = new MediaControllerCompat$MediaControllerImplApi29(playbackService, mediaSessionCompat$Token);
            return;
        }
        throw new IllegalArgumentException("sessionToken must not be null");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ConnectionPool(Function2 function2) {
        this.$r8$classId = 10;
        this.delegate = (SuspendLambda) function2;
    }

    public ConnectionPool(Util$$ExternalSyntheticLambda1 util$$ExternalSyntheticLambda1) {
        this.$r8$classId = 11;
        this.delegate = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), util$$ExternalSyntheticLambda1);
    }
}
