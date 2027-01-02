package com.sonora.player.audio;

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.MediaRouter;
import android.net.Uri;
import android.os.BatteryManager;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.snapshots.SnapshotKt$emptyLambda$1;
import androidx.media3.common.MediaItem;
import androidx.media3.common.util.SystemHandlerWrapper;
import androidx.media3.exoplayer.ExoPlayerImpl;
import androidx.tracing.Trace;
import coil.disk.DiskLruCache$$ExternalSyntheticLambda0;
import coil.memory.RealStrongMemoryCache;
import coil.network.HttpException;
import coil.size.Dimension;
import coil.util.Collections;
import com.google.android.gms.common.api.internal.zabx;
import com.sonora.player.App;
import com.sonora.player.App$$ExternalSyntheticLambda0;
import com.sonora.player.core.JsonStore;
import com.sonora.player.library.ArtworkStore;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.Track;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.settings.RepeatMode;
import com.sonora.player.settings.ReplayGainMode;
import com.sonora.player.settings.ShuffleMode;
import com.sonora.player.ui.browse.RootViewKt$$ExternalSyntheticLambda4;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonImpl;
import okhttp3.ConnectionPool;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class PlayerController {
    public final HashSet analyzing;
    public final ArtworkStore artwork;
    public StandaloneCoroutine artworkJob;
    public final RealStrongMemoryCache clock;
    public final Context context;
    public final ParcelableSnapshotMutableState currentArtwork$delegate;
    public final ParcelableSnapshotMutableIntState currentIndex$delegate;
    public final ParcelableSnapshotMutableState currentTrack$delegate;
    public final DSPChain dsp;
    public double duration;
    public final PlaybackEngine engine;
    public final ParcelableSnapshotMutableState errorMessage$delegate;
    public final Handler handler;
    public boolean isForeground;
    public boolean isScrubbing;
    public final MediaItemFactory items;
    public long lastStateSave;
    public volatile long lastWrittenSequence;
    public final MediaLibrary library;
    public int loadGeneration;
    public final ConnectionPool meters;
    public final QueueModel model;
    public App$$ExternalSyntheticLambda0 onTrackStarted;
    public String pendingQueueSourceName;
    public SavedState pendingRestore;
    public final ParcelableSnapshotMutableState playingState$delegate;
    public double position;
    public double positionAtLoad;
    public Double preSleepPreampDB;
    public final ParcelableSnapshotMutableState queue$delegate;
    public final ParcelableSnapshotMutableState queueSourceName$delegate;
    public final HashSet rescueTried;
    public long resumeRequestedAt;
    public final MutexImpl saveLock;
    public long saveSequence;
    public final CoroutineScope scope;
    public final SessionPlayer sessionPlayer;
    public final AppSettings settings;
    public String shownArtworkKey;
    public final SleepTimer sleepTimer;
    public int unplayableStreak;
    public int visualizerViewers;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0241  */
    /* JADX WARN: Type inference failed for: r0v76, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r9v6, types: [kotlin.collections.EmptyMap] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PlayerController(Application application, MediaLibrary mediaLibrary, AppSettings appSettings, ArtworkStore artworkStore) {
        Object obj;
        EQRouteSnapshot eQRouteSnapshot;
        int i = 7;
        int i2 = 6;
        int i3 = 3;
        int i4 = 2;
        int i5 = 8;
        int i6 = 4;
        int i7 = 1;
        int i8 = 0;
        ContextScope scope = App.scope;
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.library = mediaLibrary;
        this.settings = appSettings;
        this.artwork = artworkStore;
        this.scope = scope;
        Context applicationContext = application.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.context = applicationContext;
        EmptyList emptyList = EmptyList.INSTANCE;
        NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
        this.queue$delegate = AnchoredGroupPath.mutableStateOf(emptyList, neverEqualPolicy);
        this.currentIndex$delegate = AnchoredGroupPath.mutableIntStateOf(-1);
        this.playingState$delegate = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, neverEqualPolicy);
        this.currentTrack$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        this.currentArtwork$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        this.errorMessage$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        this.meters = new ConnectionPool(8);
        this.queueSourceName$delegate = AnchoredGroupPath.mutableStateOf("", neverEqualPolicy);
        this.clock = new RealStrongMemoryCache(25, (byte) 0);
        this.sleepTimer = new SleepTimer();
        this.model = new QueueModel(new PlayerController$$ExternalSyntheticLambda0(this, i8));
        this.items = new MediaItemFactory(mediaLibrary, artworkStore);
        this.handler = new Handler(Looper.getMainLooper());
        this.dsp = new DSPChain();
        this.rescueTried = new HashSet();
        this.analyzing = new HashSet();
        this.saveLock = MutexKt.Mutex$default();
        if (SnapshotPump.started.compareAndSet(false, true)) {
            DiskLruCache$$ExternalSyntheticLambda0 diskLruCache$$ExternalSyntheticLambda0 = new DiskLruCache$$ExternalSyntheticLambda0(i6, new Handler(Looper.getMainLooper()));
            synchronized (SnapshotKt.lock) {
                SnapshotKt.globalWriteObservers = CollectionsKt.plus(diskLruCache$$ExternalSyntheticLambda0, (Collection) SnapshotKt.globalWriteObservers);
            }
            SnapshotKt.advanceGlobalSnapshot(SnapshotKt$emptyLambda$1.INSTANCE$1);
        }
        if (PcmDecoder.appContext == null) {
            Context applicationContext2 = applicationContext.getApplicationContext();
            PcmDecoder.appContext = applicationContext2;
            Object systemService = applicationContext2.getSystemService("power");
            PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
            appSettings.systemLowPowerMode$delegate.setValue(Boolean.valueOf(powerManager != null && powerManager.isPowerSaveMode()));
            try {
                Trace.registerReceiver(applicationContext2, new zabx(appSettings, powerManager), new IntentFilter("android.os.action.POWER_SAVE_MODE_CHANGED"), 4);
            } catch (Throwable th) {
                ResultKt.createFailure(th);
            }
        }
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = AudioSessionManager.currentRouteName$delegate;
        Context context = this.context;
        CoroutineScope scope2 = this.scope;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scope2, "scope");
        if (AudioSessionManager.appContext != null) {
            AudioSessionManager.refreshRoute();
        } else {
            Context applicationContext3 = context.getApplicationContext();
            AudioSessionManager.appContext = applicationContext3;
            AudioSessionManager.scope = scope2;
            Object systemService2 = applicationContext3.getSystemService("audio");
            AudioManager audioManager = systemService2 instanceof AudioManager ? (AudioManager) systemService2 : null;
            AudioSessionManager.audioManager = audioManager;
            if (audioManager != null) {
                try {
                    AudioDeviceInfo[] devices = audioManager.getDevices(2);
                    if (devices != null) {
                        for (AudioDeviceInfo audioDeviceInfo : devices) {
                            AudioSessionManager.knownDeviceIds.add(Integer.valueOf(audioDeviceInfo.getId()));
                        }
                    }
                } catch (Throwable th2) {
                    ResultKt.createFailure(th2);
                }
            }
            if (audioManager != null) {
                ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = AudioSessionManager.currentRouteName$delegate;
                audioManager.registerAudioDeviceCallback(new AudioSessionManager$configure$1$2(), AudioSessionManager.handler);
            }
            try {
                Object systemService3 = applicationContext3.getSystemService("media_router");
                MediaRouter mediaRouter = systemService3 instanceof MediaRouter ? (MediaRouter) systemService3 : null;
                if (mediaRouter != null) {
                    ParcelableSnapshotMutableState parcelableSnapshotMutableState3 = AudioSessionManager.currentRouteName$delegate;
                    mediaRouter.addCallback(1, new AudioSessionManager$configure$2$1());
                }
            } catch (Throwable th3) {
                ResultKt.createFailure(th3);
            }
            try {
                ParcelableSnapshotMutableState parcelableSnapshotMutableState4 = AudioSessionManager.currentRouteName$delegate;
                Trace.registerReceiver(applicationContext3, new AudioSessionManager$configure$3$1(), new IntentFilter("androidx.car.app.connection.action.CAR_CONNECTION_UPDATED"), 2);
            } catch (Throwable th4) {
                ResultKt.createFailure(th4);
            }
            AudioSessionManager.refreshRoute();
            AudioSessionManager.refreshCarConnection();
        }
        ParcelableSnapshotMutableState parcelableSnapshotMutableState5 = EQRouteMemory.currentRouteLabel$delegate;
        AppSettings settings = this.settings;
        CoroutineScope scope3 = this.scope;
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(scope3, "scope");
        if (EQRouteMemory.settings == null) {
            EQRouteMemory.settings = settings;
            String string = settings.getString("eqRouteSnapshots", "");
            int length = string.length();
            ?? r9 = EmptyMap.INSTANCE;
            if (length != 0) {
                try {
                    obj = (Map) JsonStore.json.decodeFromString(string, EQRouteMemory.storageFormat);
                } catch (Throwable th5) {
                    obj = ResultKt.createFailure(th5);
                }
                r9 = (Map) (obj instanceof Result.Failure ? r9 : obj);
            }
            EQRouteBook eQRouteBook = new EQRouteBook(r9, new EQRouteMemory$$ExternalSyntheticLambda0(settings, i8));
            EQRouteMemory.book = eQRouteBook;
            ParcelableSnapshotMutableState parcelableSnapshotMutableState6 = AudioSessionManager.currentRouteName$delegate;
            OutputRoute currentRoute = AudioSessionManager.getCurrentRoute();
            EQRouteMemory.currentRouteLabel$delegate.setValue(currentRoute != null ? currentRoute.label : "Output");
            String str = currentRoute != null ? currentRoute.key : null;
            boolean eqPerDevice = settings.getEqPerDevice();
            EQRouteSnapshot snapshotOf = EQRouteMemory.snapshotOf(settings);
            if (str != null) {
                eQRouteBook.currentKey = str;
                if (eqPerDevice) {
                    eQRouteSnapshot = (EQRouteSnapshot) ((LinkedHashMap) eQRouteBook.snapshots).get(str);
                    if (eQRouteSnapshot == null) {
                        eQRouteBook.store(snapshotOf, str);
                    }
                    if (eQRouteSnapshot != null) {
                        EQRouteMemory.apply(eQRouteSnapshot);
                    }
                    JobKt.launch$default(scope3, null, null, new EQRouteMemory$start$2(2, null), 3);
                    JobKt.launch$default(scope3, null, null, new EQRouteMemory$start$3(eQRouteBook, settings, null), 3);
                    JobKt.launch$default(scope3, null, null, new EQRouteMemory$start$4(eQRouteBook, settings, null), 3);
                }
            }
            eQRouteSnapshot = null;
            if (eQRouteSnapshot != null) {
            }
            JobKt.launch$default(scope3, null, null, new EQRouteMemory$start$2(2, null), 3);
            JobKt.launch$default(scope3, null, null, new EQRouteMemory$start$3(eQRouteBook, settings, null), 3);
            JobKt.launch$default(scope3, null, null, new EQRouteMemory$start$4(eQRouteBook, settings, null), 3);
        }
        PlaybackEngine playbackEngine = new PlaybackEngine(this.context, this.settings, this.scope);
        this.engine = playbackEngine;
        this.sessionPlayer = new SessionPlayer(playbackEngine.player, this, this.settings);
        playbackEngine.onTick = new PlayerController$$ExternalSyntheticLambda19(this, i8);
        playbackEngine.onAdvanced = new PlayerController$$ExternalSyntheticLambda19(this, i7);
        playbackEngine.onFinished = new RootViewKt$$ExternalSyntheticLambda4(this, i2);
        playbackEngine.onEnded = new PlayerController$$ExternalSyntheticLambda0(this, i2);
        playbackEngine.onRanOutEarly = new PlayerController$$ExternalSyntheticLambda0(this, i);
        playbackEngine.provideNextIndex = new RootViewKt$$ExternalSyntheticLambda4(this, i);
        playbackEngine.onUnplayable = new PlayerController$$ExternalSyntheticLambda25(i8, this);
        playbackEngine.onPlayStateChanged = new PlayerController$$ExternalSyntheticLambda0(this, i5);
        AudioSessionManager.onNewDeviceAvailable = new RootViewKt$$ExternalSyntheticLambda4(this, i5);
        AppSettings appSettings2 = this.settings;
        Double doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(appSettings2.getString("player.preSleepPreampDB", ""));
        if (doubleOrNull != null) {
            appSettings2.setMasterPreampDB(doubleOrNull.doubleValue());
            appSettings2.putString("player.preSleepPreampDB", "");
        }
        int i9 = 5;
        PlayerController$$ExternalSyntheticLambda0 playerController$$ExternalSyntheticLambda0 = new PlayerController$$ExternalSyntheticLambda0(this, i9);
        SleepTimer sleepTimer = this.sleepTimer;
        sleepTimer.onFade = playerController$$ExternalSyntheticLambda0;
        sleepTimer.onExpire = new RootViewKt$$ExternalSyntheticLambda4(this, i9);
        int i10 = 12;
        observe(new RootViewKt$$ExternalSyntheticLambda4(this, 9), new PlayerController$$ExternalSyntheticLambda0(this, i10));
        observe(new RootViewKt$$ExternalSyntheticLambda4(this, i10), new PlayerController$$ExternalSyntheticLambda0(this, i7));
        observe(new RootViewKt$$ExternalSyntheticLambda4(this, i4), new PlayerController$$ExternalSyntheticLambda0(this, i4));
        observe(new RootViewKt$$ExternalSyntheticLambda4(this, i3), new PlayerController$$ExternalSyntheticLambda0(this, i3));
        int i11 = 4;
        observe(new RootViewKt$$ExternalSyntheticLambda4(this, i11), new PlayerController$$ExternalSyntheticLambda0(this, i11));
        int i12 = 10;
        observe(new RootViewKt$$ExternalSyntheticLambda4(this, i12), new PlayerController$$ExternalSyntheticLambda0(this, i12));
        int i13 = 11;
        observe(new RootViewKt$$ExternalSyntheticLambda4(this, i13), new PlayerController$$ExternalSyntheticLambda0(this, i13));
        JobKt.launch$default(this.scope, null, null, new PlayerController$observeSettings$15(this, null), 3);
        Context context2 = this.context;
        Application application2 = context2 instanceof Application ? (Application) context2 : null;
        if (application2 != null) {
            application2.registerActivityLifecycleCallbacks(new PlayerController$observeAppLifecycle$1(this));
        }
        applyModes();
        AppSettings appSettings3 = this.settings;
        appSettings3.getClass();
        if (((Boolean) appSettings3.resumeOnLaunch$delegate.getValue(AppSettings.$$delegatedProperties[12])).booleanValue()) {
            JsonImpl jsonImpl = JsonStore.json;
            SavedState savedState = (SavedState) JsonStore.load(new File(this.context.getFilesDir(), "SonoraPlaybackState.json"), SavedState.Companion.serializer());
            if (savedState == null) {
                return;
            }
            List list = savedState.queue;
            if (list.isEmpty()) {
                return;
            }
            MediaLibrary mediaLibrary2 = this.library;
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (mediaLibrary2.track((String) it.next()) != null) {
                        applyRestore(savedState);
                        return;
                    }
                }
            }
            if (mediaLibrary2.tracks.isEmpty()) {
                this.pendingRestore = savedState;
                JobKt.launch$default(this.scope, null, null, new PlayerController$restoreState$2(this, null), 3);
            }
        }
    }

    public static final void access$setForeground(PlayerController playerController, boolean z) {
        if (playerController.isForeground == z) {
            return;
        }
        playerController.isForeground = z;
        PlaybackEngine playbackEngine = playerController.engine;
        if (playbackEngine.isForeground != z) {
            playbackEngine.isForeground = z;
            playbackEngine.updateTicker();
        }
        if (z) {
            if (!playerController.isScrubbing && playerController.getCurrentTrack() != null) {
                playerController.setPosition(playerController.filePosition());
            }
            playerController.clock.update(playerController.position, playerController.duration);
        }
        playerController.updateMeterTap();
    }

    public static String fileName(Track track) {
        String fileName = track.getFileName();
        if (fileName.length() != 0) {
            return fileName;
        }
        String name = new File(track.path).getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    public static /* synthetic */ void play$default(int i, PlayerController playerController, String str, List list) {
        if ((i & 4) != 0) {
            str = "";
        }
        playerController.play(0, str, list);
    }

    public final void analyzeGainIfNeeded(String str) {
        File file;
        AppSettings appSettings = this.settings;
        appSettings.getClass();
        if (((Boolean) appSettings.autoAnalyzeGain$delegate.getValue(AppSettings.$$delegatedProperties[21])).booleanValue()) {
            if (appSettings.getBatterySaverActive()) {
                Context context = PcmDecoder.appContext;
                if (context == null) {
                    return;
                }
                Object systemService = context.getSystemService("batterymanager");
                BatteryManager batteryManager = systemService instanceof BatteryManager ? (BatteryManager) systemService : null;
                if (batteryManager == null || !batteryManager.isCharging()) {
                    return;
                }
            }
            MediaLibrary mediaLibrary = this.library;
            Track track = mediaLibrary.track(str);
            if (track != null && track.replayGainTrack == null && (file = mediaLibrary.file(track)) != null && this.analyzing.add(str)) {
                JobKt.launch$default(this.scope, null, null, new PlayerController$analyzeGainIfNeeded$1(file, track, this, str, null), 3);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    public final void applyModes() {
        AppSettings appSettings = this.settings;
        RepeatMode repeat = appSettings.getRepeatMode();
        boolean z = this.model.stopAfterCurrent;
        ?? r5 = 1;
        r5 = 1;
        r5 = 1;
        boolean z2 = appSettings.getShuffleMode() != ShuffleMode.off;
        PlaybackEngine playbackEngine = this.engine;
        playbackEngine.getClass();
        Intrinsics.checkNotNullParameter(repeat, "repeat");
        int ordinal = repeat.ordinal();
        int i = ordinal != 1 ? ordinal != 2 ? 0 : 1 : 2;
        ExoPlayerImpl exoPlayerImpl = playbackEngine.player;
        exoPlayerImpl.verifyApplicationThread();
        if (exoPlayerImpl.repeatMode != i) {
            exoPlayerImpl.setRepeatMode(i);
        }
        if (!z && repeat != RepeatMode.stopAfterCurrent) {
            AppSettings appSettings2 = playbackEngine.settings;
            appSettings2.getClass();
            if (((Boolean) appSettings2.gaplessEnabled$delegate.getValue(AppSettings.$$delegatedProperties[0])).booleanValue()) {
                r5 = 0;
            }
        }
        exoPlayerImpl.verifyApplicationThread();
        if (exoPlayerImpl.pauseAtEndOfMediaItems != r5) {
            exoPlayerImpl.verifyApplicationThread();
            if (exoPlayerImpl.pauseAtEndOfMediaItems != r5) {
                exoPlayerImpl.pauseAtEndOfMediaItems = r5;
                SystemHandlerWrapper systemHandlerWrapper = exoPlayerImpl.internalPlayer.handler;
                systemHandlerWrapper.getClass();
                SystemHandlerWrapper.SystemMessage obtainSystemMessage = SystemHandlerWrapper.obtainSystemMessage();
                obtainSystemMessage.message = systemHandlerWrapper.handler.obtainMessage(23, r5, 0);
                obtainSystemMessage.sendToTarget();
            }
        }
        exoPlayerImpl.verifyApplicationThread();
        if (exoPlayerImpl.shuffleModeEnabled != z2) {
            exoPlayerImpl.setShuffleModeEnabled(z2);
        }
    }

    public final void applyRestore(SavedState savedState) {
        boolean z;
        double trackStart;
        int i;
        List savedQueue = savedState.queue;
        QueueModel queueModel = this.model;
        queueModel.getClass();
        Intrinsics.checkNotNullParameter(savedQueue, "savedQueue");
        List savedUnshuffled = savedState.unshuffled;
        Intrinsics.checkNotNullParameter(savedUnshuffled, "savedUnshuffled");
        String sourceName = savedState.sourceName;
        Intrinsics.checkNotNullParameter(sourceName, "sourceName");
        QueueModel$$ExternalSyntheticLambda0 queueModel$$ExternalSyntheticLambda0 = new QueueModel$$ExternalSyntheticLambda0(queueModel, 1);
        ArrayList arrayList = new ArrayList();
        for (Object obj : savedQueue) {
            if (((Boolean) queueModel$$ExternalSyntheticLambda0.invoke(obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        queueModel.queue = arrayList;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : savedUnshuffled) {
            if (((Boolean) queueModel$$ExternalSyntheticLambda0.invoke(obj2)).booleanValue()) {
                arrayList2.add(obj2);
            }
        }
        queueModel.unshuffledQueue = arrayList2;
        queueModel.queueSourceName = sourceName;
        queueModel.shuffleHistory = EmptyList.INSTANCE;
        queueModel.restoredSameSong = false;
        int i2 = savedState.index;
        if (i2 < 0 || i2 >= savedQueue.size() || queueModel.queue.isEmpty()) {
            queueModel.currentIndex = -1;
            z = false;
        } else {
            List subList = savedQueue.subList(0, i2);
            if (subList == null || !subList.isEmpty()) {
                Iterator it = subList.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (((Boolean) queueModel$$ExternalSyntheticLambda0.invoke(it.next())).booleanValue() && (i = i + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                        throw null;
                    }
                }
            } else {
                i = 0;
            }
            if (((Boolean) queueModel$$ExternalSyntheticLambda0.invoke(savedQueue.get(i2))).booleanValue()) {
                queueModel.currentIndex = i;
                queueModel.restoredSameSong = true;
            } else {
                queueModel.currentIndex = Math.min(i, queueModel.queue.size() - 1);
            }
            z = true;
        }
        publishQueue();
        if (z) {
            String str = (String) getQueue().get(queueModel.currentIndex);
            setCurrent(str);
            Track track = this.library.track(str);
            if (track == null) {
                return;
            }
            this.loadGeneration++;
            if (queueModel.restoredSameSong) {
                Double d = track.cueStart;
                trackStart = Math.max(d != null ? d.doubleValue() : 0.0d, savedState.position);
            } else {
                trackStart = getTrackStart();
            }
            double d2 = track.duration;
            if (d2 > 1.0d && trackStart - getTrackStart() > d2 - 1) {
                trackStart = getTrackStart();
            }
            setPosition(trackStart);
            this.positionAtLoad = trackStart;
            pushGains();
            this.engine.load(this.items.items(getQueue()), queueModel.currentIndex, trackStart - getTrackStart(), false);
            setPlaying(false);
            refreshNowPlaying();
        }
    }

    public final double elapsed(double d) {
        Double d2;
        double max = Math.max(0.0d, d - getTrackStart());
        double trackStart = getTrackStart() + 0.01d;
        Track currentTrack = getCurrentTrack();
        return Math.min(max, Math.max(trackStart, (currentTrack == null || (d2 = currentTrack.cueEnd) == null) ? this.duration : d2.doubleValue()) - getTrackStart());
    }

    public final void enqueue(List list, boolean z) {
        Integer valueOf;
        if (list.isEmpty()) {
            return;
        }
        QueueModel queueModel = this.model;
        queueModel.getClass();
        if (queueModel.queue.isEmpty()) {
            valueOf = null;
        } else {
            int min = z ? Math.min(queueModel.currentIndex + 1, queueModel.queue.size()) : queueModel.queue.size();
            ArrayList mutableList = CollectionsKt.toMutableList((Collection) queueModel.queue);
            mutableList.addAll(Collections.coerceIn(min, 0, mutableList.size()), list);
            queueModel.queue = mutableList;
            queueModel.unshuffledQueue = CollectionsKt.plus((Collection) queueModel.unshuffledQueue, (Iterable) list);
            valueOf = Integer.valueOf(min);
        }
        if (valueOf == null) {
            play$default(6, this, null, list);
            return;
        }
        if (getCurrentTrack() != null) {
            PlaybackEngine playbackEngine = this.engine;
            if (playbackEngine.player.getMediaItemCount() > 0) {
                int intValue = valueOf.intValue();
                ArrayList items = this.items.items(list);
                ExoPlayerImpl exoPlayerImpl = playbackEngine.player;
                exoPlayerImpl.addMediaItems(Collections.coerceIn(intValue, 0, exoPlayerImpl.getMediaItemCount()), items);
            }
        }
        queueChanged();
    }

    public final double filePosition() {
        return this.engine.getCurrentTime() + getTrackStart();
    }

    public final Track getCurrentTrack() {
        return (Track) this.currentTrack$delegate.getValue();
    }

    public final boolean getPlayingState() {
        return ((Boolean) this.playingState$delegate.getValue()).booleanValue();
    }

    public final List getQueue() {
        return (List) this.queue$delegate.getValue();
    }

    public final double getTrackStart() {
        Double d;
        Track currentTrack = getCurrentTrack();
        if (currentTrack == null || (d = currentTrack.cueStart) == null) {
            return 0.0d;
        }
        return d.doubleValue();
    }

    public final void handlePlaybackFinished() {
        QueueModel queueModel = this.model;
        if (queueModel.stopAfterCurrent) {
            queueModel.stopAfterCurrent = false;
            applyModes();
            pause();
            restorePreampAfterSleep();
            pushGains();
            return;
        }
        AppSettings appSettings = this.settings;
        if (appSettings.getRepeatMode() == RepeatMode.stopAfterCurrent) {
            pause();
            return;
        }
        if (appSettings.getRepeatMode() == RepeatMode.one) {
            restartCurrent();
            return;
        }
        Integer indexAfter = queueModel.indexAfter(queueModel.currentIndex, appSettings.getRepeatMode(), false);
        if (indexAfter == null) {
            handleQueueEnded(false);
            return;
        }
        if (indexAfter.intValue() == queueModel.currentIndex) {
            restartCurrent();
            return;
        }
        queueModel.currentIndex = indexAfter.intValue();
        publishQueue();
        startCurrent(true);
    }

    public final void handleQueueEnded(boolean z) {
        Double d;
        QueueModel queueModel = this.model;
        if (queueModel.stopAfterCurrent) {
            queueModel.stopAfterCurrent = false;
            applyModes();
            restorePreampAfterSleep();
        }
        PlaybackEngine playbackEngine = this.engine;
        if (!z || getCurrentTrack() == null) {
            playbackEngine.rearm(queueModel.currentIndex);
            setPlaying(false);
            Track currentTrack = getCurrentTrack();
            setPosition((currentTrack == null || (d = currentTrack.cueStart) == null) ? 0.0d : d.doubleValue());
            refreshNowPlaying();
            return;
        }
        Track currentTrack2 = getCurrentTrack();
        String fileName = currentTrack2 != null ? fileName(currentTrack2) : null;
        if (fileName == null) {
            fileName = "A song";
        }
        String m = Scale$$ExternalSyntheticOutline0.m("“", fileName, "” has no sound that can be played, so Sonora skipped it. The file is probably damaged or incomplete.");
        playbackEngine.rearm(queueModel.currentIndex);
        handleUnplayable(new AudioFileDoctor$Failure(AudioFileDoctor$Problem.unreadable, m), true);
    }

    public final void handleUnplayable(AudioFileDoctor$Failure audioFileDoctor$Failure, boolean z) {
        int intValue;
        setPlaying(false);
        refreshNowPlaying();
        int i = this.unplayableStreak + 1;
        this.unplayableStreak = i;
        if (i == 1) {
            setErrorMessage(audioFileDoctor$Failure.message);
        }
        if (!z || this.unplayableStreak > 5 || getQueue().size() <= 1) {
            return;
        }
        QueueModel queueModel = this.model;
        Integer indexAfter = queueModel.indexAfter(queueModel.currentIndex, this.settings.getRepeatMode(), true);
        if (indexAfter == null || (intValue = indexAfter.intValue()) == queueModel.currentIndex || intValue < 0 || intValue >= getQueue().size()) {
            return;
        }
        queueModel.currentIndex = intValue;
        publishQueue();
        startCurrent(true);
    }

    public final void jump(int i) {
        if (i < 0 || i >= getQueue().size()) {
            return;
        }
        this.model.currentIndex = i;
        publishQueue();
        startCurrent(true);
    }

    public final void loadArtwork(String str, boolean z) {
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.currentArtwork$delegate;
        if (z || !Intrinsics.areEqual(str, this.shownArtworkKey) || (str != null && ((Bitmap) parcelableSnapshotMutableState.getValue()) == null)) {
            StandaloneCoroutine standaloneCoroutine = this.artworkJob;
            if (standaloneCoroutine != null) {
                standaloneCoroutine.cancel(null);
            }
            if (!Intrinsics.areEqual(str, this.shownArtworkKey)) {
                parcelableSnapshotMutableState.setValue(null);
            }
            this.shownArtworkKey = str;
            if (str == null) {
                parcelableSnapshotMutableState.setValue(null);
            } else {
                this.artworkJob = JobKt.launch$default(this.scope, null, null, new PlayerController$loadArtwork$1(this, str, null), 3);
            }
        }
    }

    public final void moveInQueue(int i, List list) {
        Integer num;
        int i2;
        Object obj;
        int intValue;
        Integer num2 = (Integer) CollectionsKt.singleOrNull(list);
        if (num2 == null || (intValue = num2.intValue()) < 0 || intValue >= getQueue().size()) {
            num2 = null;
        }
        QueueModel queueModel = this.model;
        if (num2 != null) {
            int intValue2 = num2.intValue();
            int coerceIn = Collections.coerceIn(i, 0, queueModel.queue.size());
            if (coerceIn > intValue2) {
                coerceIn--;
            }
            num = Integer.valueOf(coerceIn);
        } else {
            num = null;
        }
        queueModel.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            int intValue3 = ((Number) obj2).intValue();
            if (intValue3 >= 0 && intValue3 < queueModel.queue.size()) {
                arrayList.add(obj2);
            }
        }
        TreeSet treeSet = new TreeSet();
        CollectionsKt.toCollection(arrayList, treeSet);
        boolean isEmpty = treeSet.isEmpty();
        QueueModel$Change$None queueModel$Change$None = QueueModel$Change$None.INSTANCE;
        if (isEmpty) {
            obj = queueModel$Change$None;
        } else {
            int coerceIn2 = Collections.coerceIn(i, 0, queueModel.queue.size());
            List mutableList = CollectionsKt.toMutableList(CollectionsKt__CollectionsKt.getIndices(queueModel.queue));
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = (ArrayList) mutableList;
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (treeSet.contains(Integer.valueOf(((Number) next).intValue()))) {
                    arrayList2.add(next);
                }
            }
            if (treeSet.isEmpty()) {
                i2 = 0;
            } else {
                Iterator it2 = treeSet.iterator();
                i2 = 0;
                while (it2.hasNext()) {
                    if (((Integer) it2.next()).intValue() < coerceIn2 && (i2 = i2 + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                        throw null;
                    }
                }
            }
            CollectionsKt__MutableCollectionsKt.removeAll(mutableList, new DiskLruCache$$ExternalSyntheticLambda0(3, treeSet));
            arrayList3.addAll(Collections.coerceIn(coerceIn2 - i2, 0, arrayList3.size()), arrayList2);
            List list2 = queueModel.queue;
            int i3 = queueModel.currentIndex;
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                arrayList4.add((String) list2.get(((Number) it3.next()).intValue()));
            }
            queueModel.queue = arrayList4;
            if (i3 >= 0) {
                queueModel.currentIndex = arrayList3.indexOf(Integer.valueOf(i3));
            }
            obj = QueueModel$Change$Reordered.INSTANCE;
        }
        if (obj.equals(queueModel$Change$None)) {
            return;
        }
        if (num2 != null && num != null && getCurrentTrack() != null) {
            int intValue4 = num2.intValue();
            int intValue5 = num.intValue();
            ExoPlayerImpl exoPlayerImpl = this.engine.player;
            int mediaItemCount = exoPlayerImpl.getMediaItemCount();
            if (intValue4 >= 0 && intValue4 < mediaItemCount && intValue5 >= 0 && intValue5 < mediaItemCount && intValue4 != intValue5) {
                exoPlayerImpl.moveMediaItem(intValue4, intValue5);
            }
        }
        queueChanged();
    }

    public final void next() {
        QueueModel queueModel = this.model;
        int i = queueModel.currentIndex;
        AppSettings appSettings = this.settings;
        Integer indexAfter = queueModel.indexAfter(i, appSettings.getRepeatMode(), true);
        if (indexAfter != null) {
            queueModel.currentIndex = indexAfter.intValue();
            publishQueue();
            startCurrent(true);
        } else if (appSettings.getRepeatMode() == RepeatMode.off) {
            pause();
            setPosition(0.0d);
        }
    }

    public final void observe(Function0 function0, Function1 function1) {
        JobKt.launch$default(this.scope, null, null, new PlayerController$observe$1(function0, function1, null), 3);
    }

    public final void pause() {
        PlaybackEngine playbackEngine = this.engine;
        ExoPlayerImpl exoPlayerImpl = playbackEngine.player;
        if (!exoPlayerImpl.getPlayWhenReady()) {
            playbackEngine.pauseNow();
        } else if (!playbackEngine.pausePending) {
            playbackEngine.cancelCrossfade(false);
            AppSettings appSettings = playbackEngine.settings;
            appSettings.getClass();
            KProperty[] kPropertyArr = AppSettings.$$delegatedProperties;
            if (((Boolean) appSettings.fadeOnPauseResume$delegate.getValue(kPropertyArr[4])).booleanValue() && exoPlayerImpl.isPlaying()) {
                playbackEngine.pausePending = true;
                playbackEngine.startFade(0.0f, ((Number) appSettings.pauseFadeMS$delegate.getValue(kPropertyArr[5])).doubleValue() / 1000, new PlaybackEngine$$ExternalSyntheticLambda0(playbackEngine, 0));
                playbackEngine.publishPlayState();
            } else {
                playbackEngine.pauseNow();
            }
        }
        setPlaying(false);
        setPosition(filePosition());
        refreshNowPlaying();
    }

    public final void persistNow() {
        this.lastStateSave = 0L;
        saveState();
    }

    public final void play(int i, String sourceName, List list) {
        Intrinsics.checkNotNullParameter(sourceName, "sourceName");
        if (list.isEmpty()) {
            return;
        }
        this.pendingRestore = null;
        ShuffleMode shuffle = this.settings.getShuffleMode();
        QueueModel queueModel = this.model;
        queueModel.getClass();
        Intrinsics.checkNotNullParameter(shuffle, "shuffle");
        if (!list.isEmpty()) {
            queueModel.unshuffledQueue = CollectionsKt.toList(list);
            queueModel.queueSourceName = sourceName;
            queueModel.shuffleHistory = EmptyList.INSTANCE;
            int coerceIn = Collections.coerceIn(i, 0, list.size() - 1);
            int ordinal = shuffle.ordinal();
            if (ordinal == 0) {
                queueModel.queue = CollectionsKt.toList(list);
                queueModel.currentIndex = coerceIn;
            } else if (ordinal == 1) {
                queueModel.queue = queueModel.shuffled((String) list.get(coerceIn), list);
                queueModel.currentIndex = 0;
            } else {
                if (ordinal != 2) {
                    throw new HttpException();
                }
                String str = (String) list.get(coerceIn);
                ArrayList shuffledByAlbum = queueModel.shuffledByAlbum(str, list);
                int indexOf = shuffledByAlbum.indexOf(str);
                if (indexOf >= 0) {
                    queueModel.queue = shuffledByAlbum;
                    queueModel.currentIndex = indexOf;
                } else {
                    queueModel.queue = queueModel.shuffled(str, list);
                    queueModel.currentIndex = 0;
                }
            }
        }
        publishQueue();
        startCurrent(true);
    }

    public final void previous(boolean z) {
        QueueModel$Previous$SeekToStart queueModel$Previous$SeekToStart;
        Double d;
        double d2 = 0.0d;
        double elapsed = getCurrentTrack() != null ? elapsed(filePosition()) : 0.0d;
        AppSettings appSettings = this.settings;
        double rewindOnPrevSeconds = appSettings.getRewindOnPrevSeconds();
        Track currentTrack = getCurrentTrack();
        String str = currentTrack != null ? currentTrack.id : null;
        ShuffleMode shuffle = appSettings.getShuffleMode();
        RepeatMode repeat = appSettings.getRepeatMode();
        QueueModel queueModel = this.model;
        queueModel.getClass();
        Intrinsics.checkNotNullParameter(shuffle, "shuffle");
        Intrinsics.checkNotNullParameter(repeat, "repeat");
        Object obj = QueueModel$Previous$SeekToStart.INSTANCE;
        Object obj2 = QueueModel$Previous$StartCurrent.INSTANCE;
        Object obj3 = QueueModel$Previous$RestartTrack.INSTANCE;
        if (!z || elapsed <= rewindOnPrevSeconds) {
            if (shuffle != ShuffleMode.off) {
                ArrayList mutableList = CollectionsKt.toMutableList((Collection) queueModel.shuffleHistory);
                while (!mutableList.isEmpty() && Intrinsics.areEqual(CollectionsKt.last(mutableList), str)) {
                    mutableList.remove(mutableList.size() - 1);
                }
                while (!mutableList.isEmpty()) {
                    int indexOf = queueModel.queue.indexOf((String) mutableList.remove(mutableList.size() - 1));
                    if (indexOf >= 0) {
                        queueModel.shuffleHistory = mutableList;
                        queueModel.currentIndex = indexOf;
                        break;
                    }
                }
                queueModel.shuffleHistory = mutableList;
            }
            int i = queueModel.currentIndex;
            if (i > 0) {
                queueModel.currentIndex = i - 1;
            } else if (repeat != RepeatMode.all || queueModel.queue.isEmpty()) {
                queueModel$Previous$SeekToStart = obj;
            } else {
                queueModel.currentIndex = queueModel.queue.size() - 1;
            }
            queueModel$Previous$SeekToStart = obj2;
        } else {
            queueModel$Previous$SeekToStart = obj3;
        }
        if (queueModel$Previous$SeekToStart.equals(obj3)) {
            Track currentTrack2 = getCurrentTrack();
            if (currentTrack2 != null && (d = currentTrack2.cueStart) != null) {
                d2 = d.doubleValue();
            }
            seek(d2);
            return;
        }
        if (queueModel$Previous$SeekToStart.equals(obj)) {
            seek(0.0d);
        } else {
            if (!queueModel$Previous$SeekToStart.equals(obj2)) {
                throw new HttpException();
            }
            publishQueue();
            startCurrent(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0134 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void pruneQueue() {
        int i;
        Object obj;
        Track currentTrack = getCurrentTrack();
        String str = currentTrack != null ? currentTrack.id : null;
        QueueModel queueModel = this.model;
        queueModel.getClass();
        QueueModel$$ExternalSyntheticLambda0 queueModel$$ExternalSyntheticLambda0 = new QueueModel$$ExternalSyntheticLambda0(queueModel, 0);
        List list = queueModel.queue;
        QueueModel$Change$None queueModel$Change$None = QueueModel$Change$None.INSTANCE;
        QueueModel$Change$Reordered queueModel$Change$Reordered = QueueModel$Change$Reordered.INSTANCE;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!((Boolean) queueModel$$ExternalSyntheticLambda0.invoke(it.next())).booleanValue()) {
                    int i2 = queueModel.currentIndex;
                    List list2 = queueModel.queue;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list2) {
                        if (((Boolean) queueModel$$ExternalSyntheticLambda0.invoke(obj2)).booleanValue()) {
                            arrayList.add(obj2);
                        }
                    }
                    if (str == null || !((Boolean) queueModel$$ExternalSyntheticLambda0.invoke(str)).booleanValue()) {
                        i = -1;
                    } else if (i2 < 0 || i2 >= queueModel.queue.size() || !Intrinsics.areEqual(queueModel.queue.get(i2), str)) {
                        i = arrayList.indexOf(str);
                    } else {
                        i = 0;
                        List subList = queueModel.queue.subList(0, i2);
                        if (subList == null || !subList.isEmpty()) {
                            Iterator it2 = subList.iterator();
                            while (it2.hasNext()) {
                                if (((Boolean) queueModel$$ExternalSyntheticLambda0.invoke(it2.next())).booleanValue() && (i = i + 1) < 0) {
                                    CollectionsKt__CollectionsKt.throwCountOverflow();
                                    throw null;
                                }
                            }
                        }
                    }
                    queueModel.queue = arrayList;
                    List list3 = queueModel.unshuffledQueue;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj3 : list3) {
                        if (((Boolean) queueModel$$ExternalSyntheticLambda0.invoke(obj3)).booleanValue()) {
                            arrayList2.add(obj3);
                        }
                    }
                    queueModel.unshuffledQueue = arrayList2;
                    List list4 = queueModel.shuffleHistory;
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj4 : list4) {
                        if (((Boolean) queueModel$$ExternalSyntheticLambda0.invoke(obj4)).booleanValue()) {
                            arrayList3.add(obj4);
                        }
                    }
                    queueModel.shuffleHistory = arrayList3;
                    if (i >= 0) {
                        queueModel.currentIndex = i;
                        obj = queueModel$Change$Reordered;
                    } else {
                        queueModel.currentIndex = -1;
                        if (queueModel.queue.isEmpty()) {
                            queueModel.queueSourceName = "";
                        }
                        obj = QueueModel$Change$Stop.INSTANCE;
                    }
                    if (obj.equals(queueModel$Change$None)) {
                        if (obj.equals(queueModel$Change$Reordered)) {
                            queueChanged();
                            return;
                        } else {
                            stop();
                            publishQueue();
                            return;
                        }
                    }
                    return;
                }
            }
        }
        obj = queueModel$Change$None;
        if (obj.equals(queueModel$Change$None)) {
        }
    }

    public final void publishQueue() {
        List queue = getQueue();
        QueueModel queueModel = this.model;
        List list = queueModel.queue;
        if (queue != list) {
            this.queue$delegate.setValue(list);
        }
        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = this.currentIndex$delegate;
        int intValue = parcelableSnapshotMutableIntState.getIntValue();
        int i = queueModel.currentIndex;
        if (intValue != i) {
            parcelableSnapshotMutableIntState.setIntValue(i);
        }
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.queueSourceName$delegate;
        if (Intrinsics.areEqual((String) parcelableSnapshotMutableState.getValue(), queueModel.queueSourceName)) {
            return;
        }
        parcelableSnapshotMutableState.setValue(queueModel.queueSourceName);
    }

    public final void pushGains() {
        String str;
        Track track;
        double replayGain = getCurrentTrack() != null ? replayGain(r0) : 0.0d;
        QueueModel queueModel = this.model;
        Integer indexAfter = queueModel.indexAfter(queueModel.currentIndex, this.settings.getRepeatMode(), false);
        Double valueOf = (indexAfter == null || (str = (String) CollectionsKt.getOrNull(indexAfter.intValue(), getQueue())) == null || (track = this.library.track(str)) == null) ? null : Double.valueOf(replayGain(track));
        PlaybackEngine playbackEngine = this.engine;
        playbackEngine.currentGainDb = replayGain;
        playbackEngine.nextGainDb = valueOf;
        playbackEngine.pushDsp();
    }

    public final void queueChanged() {
        publishQueue();
        if (getCurrentTrack() != null) {
            PlaybackEngine playbackEngine = this.engine;
            if (playbackEngine.player.getMediaItemCount() > 0 && !playbackEngine.playlistMatches(getQueue())) {
                List queue = getQueue();
                MediaItemFactory mediaItemFactory = this.items;
                ArrayList items = mediaItemFactory.items(queue);
                ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = this.currentIndex$delegate;
                if (!playbackEngine.syncAroundCurrent(parcelableSnapshotMutableIntState.getIntValue(), items)) {
                    this.engine.load(mediaItemFactory.items(getQueue()), parcelableSnapshotMutableIntState.getIntValue(), playbackEngine.getCurrentTime(), getPlayingState());
                }
            }
        }
        pushGains();
    }

    public final void refreshCurrentTrackFromLibrary() {
        Track track;
        Track currentTrack = getCurrentTrack();
        if (currentTrack == null || (track = this.library.track(currentTrack.id)) == null) {
            return;
        }
        this.currentTrack$delegate.setValue(track);
        String str = currentTrack.artworkKey;
        String str2 = track.artworkKey;
        loadArtwork(str2, !Intrinsics.areEqual(str2, str) || ((Bitmap) this.currentArtwork$delegate.getValue()) == null);
        this.model.albumCacheFor = null;
        refreshQueueMetadata();
        pushGains();
        refreshNowPlaying();
    }

    public final void refreshNowPlaying() {
        if (!this.isScrubbing && getCurrentTrack() != null) {
            setPosition(filePosition());
        }
        saveState();
    }

    public final void refreshQueueMetadata() {
        ExoPlayerImpl exoPlayerImpl;
        int currentMediaItemIndex;
        if (getCurrentTrack() != null) {
            PlaybackEngine playbackEngine = this.engine;
            if (playbackEngine.player.getMediaItemCount() == 0 || !playbackEngine.playlistMatches(getQueue()) || (currentMediaItemIndex = (exoPlayerImpl = playbackEngine.player).getCurrentMediaItemIndex()) != this.currentIndex$delegate.getIntValue() || currentMediaItemIndex < 0 || currentMediaItemIndex >= getQueue().size()) {
                return;
            }
            ArrayList items = this.items.items(getQueue());
            MediaItem mediaItemAt = exoPlayerImpl.getMediaItemAt(currentMediaItemIndex);
            Intrinsics.checkNotNullExpressionValue(mediaItemAt, "getMediaItemAt(...)");
            if (!mediaItemAt.equals(items.get(currentMediaItemIndex))) {
                MediaItem.LocalConfiguration localConfiguration = mediaItemAt.localConfiguration;
                Uri uri = localConfiguration != null ? localConfiguration.uri : null;
                MediaItem.LocalConfiguration localConfiguration2 = ((MediaItem) items.get(currentMediaItemIndex)).localConfiguration;
                if (Intrinsics.areEqual(uri, localConfiguration2 != null ? localConfiguration2.uri : null)) {
                    MediaItem item = (MediaItem) items.get(currentMediaItemIndex);
                    Intrinsics.checkNotNullParameter(item, "item");
                    if (currentMediaItemIndex >= 0 && currentMediaItemIndex < exoPlayerImpl.getMediaItemCount()) {
                        exoPlayerImpl.replaceMediaItem(currentMediaItemIndex, item);
                    }
                }
            }
            playbackEngine.syncAroundCurrent(currentMediaItemIndex, items);
        }
    }

    public final void removeFromQueue(List list) {
        QueueModel$Change$Reordered queueModel$Change$Reordered;
        int i;
        int i2;
        int intValue;
        Integer num = (Integer) CollectionsKt.singleOrNull(list);
        if (num == null || (intValue = num.intValue()) < 0 || intValue >= getQueue().size() || intValue == this.currentIndex$delegate.getIntValue()) {
            num = null;
        }
        QueueModel queueModel = this.model;
        queueModel.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            int intValue2 = ((Number) obj).intValue();
            if (intValue2 >= 0 && intValue2 < queueModel.queue.size()) {
                arrayList.add(obj);
            }
        }
        TreeSet treeSet = new TreeSet();
        CollectionsKt.toCollection(arrayList, treeSet);
        boolean isEmpty = treeSet.isEmpty();
        Object obj2 = QueueModel$Change$Reordered.INSTANCE;
        Object obj3 = QueueModel$Change$StartCurrent.INSTANCE;
        Object obj4 = QueueModel$Change$Stop.INSTANCE;
        Object obj5 = QueueModel$Change$None.INSTANCE;
        if (isEmpty) {
            queueModel$Change$Reordered = obj5;
        } else {
            boolean contains = treeSet.contains(Integer.valueOf(queueModel.currentIndex));
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(treeSet, 10));
            Iterator it = treeSet.iterator();
            while (it.hasNext()) {
                Integer num2 = (Integer) it.next();
                List list2 = queueModel.queue;
                Intrinsics.checkNotNull(num2);
                arrayList2.add((String) list2.get(num2.intValue()));
            }
            Set set = CollectionsKt.toSet(arrayList2);
            int i3 = queueModel.currentIndex;
            List list3 = queueModel.queue;
            ArrayList arrayList3 = new ArrayList();
            int i4 = 0;
            for (Object obj6 : list3) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                if (!treeSet.contains(Integer.valueOf(i4))) {
                    arrayList3.add(obj6);
                }
                i4 = i5;
            }
            queueModel.queue = arrayList3;
            List list4 = queueModel.unshuffledQueue;
            ArrayList arrayList4 = new ArrayList();
            for (Object obj7 : list4) {
                if (!set.contains((String) obj7)) {
                    arrayList4.add(obj7);
                }
            }
            queueModel.unshuffledQueue = arrayList4;
            if (queueModel.queue.isEmpty()) {
                queueModel$Change$Reordered = obj4;
            } else if (contains) {
                if (treeSet.isEmpty()) {
                    i2 = 0;
                } else {
                    Iterator it2 = treeSet.iterator();
                    i2 = 0;
                    while (it2.hasNext()) {
                        if (((Integer) it2.next()).intValue() < i3 && (i2 = i2 + 1) < 0) {
                            CollectionsKt__CollectionsKt.throwCountOverflow();
                            throw null;
                        }
                    }
                }
                queueModel.currentIndex = Math.min(i3 - i2, queueModel.queue.size() - 1);
                queueModel$Change$Reordered = obj3;
            } else {
                if (i3 >= 0) {
                    if (treeSet.isEmpty()) {
                        i = 0;
                    } else {
                        Iterator it3 = treeSet.iterator();
                        i = 0;
                        while (it3.hasNext()) {
                            if (((Integer) it3.next()).intValue() < i3 && (i = i + 1) < 0) {
                                CollectionsKt__CollectionsKt.throwCountOverflow();
                                throw null;
                            }
                        }
                    }
                    queueModel.currentIndex = i3 - i;
                }
                queueModel$Change$Reordered = obj2;
            }
        }
        if (queueModel$Change$Reordered.equals(obj5)) {
            return;
        }
        if (queueModel$Change$Reordered.equals(obj4)) {
            stop();
            publishQueue();
            return;
        }
        if (queueModel$Change$Reordered.equals(obj3)) {
            publishQueue();
            startCurrent(getPlayingState());
            return;
        }
        if (!queueModel$Change$Reordered.equals(obj2)) {
            throw new HttpException();
        }
        if (num != null && getCurrentTrack() != null) {
            int intValue3 = num.intValue();
            PlaybackEngine playbackEngine = this.engine;
            if (intValue3 >= 0) {
                ExoPlayerImpl exoPlayerImpl = playbackEngine.player;
                if (intValue3 < exoPlayerImpl.getMediaItemCount()) {
                    exoPlayerImpl.removeMediaItem(intValue3);
                }
            } else {
                playbackEngine.getClass();
            }
        }
        queueChanged();
    }

    public final float replayGain(Track track) {
        Float f;
        PlayerController$$ExternalSyntheticLambda1 playerController$$ExternalSyntheticLambda1 = new PlayerController$$ExternalSyntheticLambda1(this, track, 0);
        AppSettings settings = this.settings;
        Intrinsics.checkNotNullParameter(settings, "settings");
        ReplayGainMode mode = settings.getReplayGainMode();
        double replayGainFallbackDB = settings.getReplayGainFallbackDB();
        double replayGainPreampDB = settings.getReplayGainPreampDB();
        boolean preventClipping = settings.getPreventClipping();
        Intrinsics.checkNotNullParameter(mode, "mode");
        float f2 = (float) replayGainFallbackDB;
        int ordinal = mode.ordinal();
        if (ordinal == 0) {
            return 0.0f;
        }
        Float f3 = track.replayGainTrack;
        if (ordinal != 1) {
            Float f4 = track.replayGainAlbum;
            if (ordinal != 2) {
                if (ordinal != 3) {
                    throw new HttpException();
                }
                if (((Boolean) playerController$$ExternalSyntheticLambda1.invoke()).booleanValue()) {
                    if (f4 != null) {
                        f2 = f4.floatValue();
                    } else if (f3 != null) {
                        f2 = f3.floatValue();
                    }
                } else if (f3 != null) {
                    f2 = f3.floatValue();
                }
            } else if (f4 != null) {
                f2 = f4.floatValue();
            } else if (f3 != null) {
                f2 = f3.floatValue();
            }
        } else if (f3 != null) {
            f2 = f3.floatValue();
        }
        float f5 = f2 + ((float) replayGainPreampDB);
        if (preventClipping && (f = track.peakTrack) != null && f.floatValue() > 0.0f) {
            f5 = Math.min(f5, (-20) * ((float) Math.log10(f.floatValue())));
        }
        if (Float.isNaN(f5)) {
            return 0.0f;
        }
        return Collections.coerceIn(f5, -24.0f, 24.0f);
    }

    public final void restartCurrent() {
        Double d;
        Track currentTrack = getCurrentTrack();
        seek((currentTrack == null || (d = currentTrack.cueStart) == null) ? 0.0d : d.doubleValue());
        PlaybackEngine playbackEngine = this.engine;
        if (playbackEngine.player.getMediaItemCount() != 0) {
            playbackEngine.startPlayback(!playbackEngine.effectivelyPlaying());
        }
        setPlaying(playbackEngine.effectivelyPlaying());
    }

    public final void restorePreampAfterSleep() {
        Double d = this.preSleepPreampDB;
        if (d != null) {
            double doubleValue = d.doubleValue();
            AppSettings appSettings = this.settings;
            appSettings.setMasterPreampDB(doubleValue);
            this.preSleepPreampDB = null;
            appSettings.putString("player.preSleepPreampDB", "");
        }
    }

    public final void saveState() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.lastStateSave;
        if ((j == 0 || elapsedRealtime - j >= 30000) && this.pendingRestore == null) {
            this.lastStateSave = elapsedRealtime;
            QueueModel queueModel = this.model;
            SavedState savedState = new SavedState(queueModel.queue, queueModel.unshuffledQueue, queueModel.currentIndex, this.position, queueModel.queueSourceName);
            File file = new File(this.context.getFilesDir(), "SonoraPlaybackState.json");
            long j2 = this.saveSequence + 1;
            this.saveSequence = j2;
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            JobKt.launch$default(this.scope, DefaultIoScheduler.INSTANCE, null, new PlayerController$saveState$1(this, j2, file, savedState, null), 2);
        }
    }

    public final void seek(double d) {
        Double d2;
        double trackStart = getTrackStart();
        double trackStart2 = getTrackStart() + 0.01d;
        Track currentTrack = getCurrentTrack();
        double max = Math.max(trackStart, Math.min(d, Math.max(trackStart2, (currentTrack == null || (d2 = currentTrack.cueEnd) == null) ? this.duration : d2.doubleValue())));
        setPosition(max);
        double trackStart3 = max - getTrackStart();
        PlaybackEngine playbackEngine = this.engine;
        ExoPlayerImpl exoPlayerImpl = playbackEngine.player;
        if (exoPlayerImpl.getMediaItemCount() != 0) {
            playbackEngine.cancelCrossfade(true);
            if (playbackEngine.pausePending) {
                playbackEngine.pauseNow();
            }
            double currentDuration = playbackEngine.getCurrentDuration();
            double d3 = 0.0d;
            double max2 = currentDuration > 0.0d ? Math.max(0.0d, currentDuration - 0.25d) : Double.MAX_VALUE;
            if (!Double.isInfinite(trackStart3) && !Double.isNaN(trackStart3)) {
                d3 = Math.max(0.0d, Math.min(trackStart3, max2));
            }
            long j = playbackEngine.lastKnownDurationMs;
            playbackEngine.beginStretch(PlaybackEngine.seconds(d3));
            playbackEngine.lastKnownDurationMs = j;
            exoPlayerImpl.seekTo(exoPlayerImpl.getCurrentMediaItemIndex(), playbackEngine.segmentStartMs, false);
            if (playbackEngine.effectivelyPlaying()) {
                playbackEngine.startPlayback(true);
            }
            PlayerController$$ExternalSyntheticLambda19 playerController$$ExternalSyntheticLambda19 = playbackEngine.onTick;
            if (playerController$$ExternalSyntheticLambda19 != null) {
                playerController$$ExternalSyntheticLambda19.invoke(Double.valueOf(playbackEngine.getCurrentTime()), Double.valueOf(playbackEngine.getCurrentDuration()));
            }
        }
        refreshNowPlaying();
    }

    public final void setCurrent(String str) {
        Track track = this.library.track(str);
        if (track == null) {
            return;
        }
        this.currentTrack$delegate.setValue(track);
        loadArtwork(track.artworkKey, false);
        double trackStart = getTrackStart();
        double d = track.duration;
        double d2 = trackStart + d;
        this.duration = d2;
        if (this.isForeground) {
            this.clock.update(this.position, d2);
        }
        this.engine.fallbackDuration = d;
        App$$ExternalSyntheticLambda0 app$$ExternalSyntheticLambda0 = this.onTrackStarted;
        if (app$$ExternalSyntheticLambda0 != null) {
            app$$ExternalSyntheticLambda0.invoke(track);
        }
    }

    public final void setErrorMessage(String str) {
        this.errorMessage$delegate.setValue(str);
    }

    public final void setPlaying(boolean z) {
        if (getPlayingState() == z) {
            return;
        }
        this.playingState$delegate.setValue(Boolean.valueOf(z));
        updateMeterTap();
    }

    public final void setPosition(double d) {
        this.position = d;
        if (this.isForeground) {
            this.clock.update(d, this.duration);
        }
    }

    public final void startCurrent(boolean z) {
        QueueModel queueModel = this.model;
        int i = queueModel.currentIndex;
        if (i < 0 || i >= getQueue().size()) {
            setErrorMessage("That file could not be opened.");
            return;
        }
        String str = (String) getQueue().get(i);
        this.loadGeneration++;
        setCurrent(str);
        setPosition(getTrackStart());
        this.positionAtLoad = getTrackStart();
        pushGains();
        List queue = getQueue();
        PlaybackEngine playbackEngine = this.engine;
        if (playbackEngine.playlistMatches(queue)) {
            playbackEngine.jump(i, z);
        } else {
            this.engine.load(this.items.items(getQueue()), i, 0.0d, z);
        }
        setPlaying(z && playbackEngine.effectivelyPlaying());
        this.library.markPlayed(str);
        queueModel.noteStarted(str, this.settings.getShuffleMode());
        refreshNowPlaying();
        analyzeGainIfNeeded(str);
    }

    public final void stop() {
        this.loadGeneration++;
        PlaybackEngine playbackEngine = this.engine;
        playbackEngine.getClass();
        playbackEngine.cancelCrossfade(true);
        playbackEngine.fade = null;
        playbackEngine.pausePending = false;
        ExoPlayerImpl exoPlayerImpl = playbackEngine.player;
        exoPlayerImpl.stop();
        exoPlayerImpl.clearMediaItems();
        exoPlayerImpl.setVolume(1.0f);
        playbackEngine.lastKnownDurationMs = -9223372036854775807L;
        PlayerController$$ExternalSyntheticLambda19 playerController$$ExternalSyntheticLambda19 = playbackEngine.onTick;
        if (playerController$$ExternalSyntheticLambda19 != null) {
            playerController$$ExternalSyntheticLambda19.invoke(Double.valueOf(0.0d), Double.valueOf(0.0d));
        }
        playbackEngine.publishPlayState();
        setPlaying(false);
        setPosition(0.0d);
        this.currentTrack$delegate.setValue(null);
        loadArtwork(null, true);
        this.model.currentIndex = -1;
        publishQueue();
    }

    public final void tryPendingRestore() {
        SavedState savedState = this.pendingRestore;
        if (savedState == null) {
            return;
        }
        MediaLibrary mediaLibrary = this.library;
        List list = savedState.queue;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (mediaLibrary.track((String) it.next()) != null) {
                    this.pendingRestore = null;
                    if (getQueue().isEmpty()) {
                        applyRestore(savedState);
                        return;
                    }
                    return;
                }
            }
        }
        if (mediaLibrary.tracks.isEmpty()) {
            return;
        }
        this.pendingRestore = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateMeterTap() {
        boolean z;
        PlaybackEngine playbackEngine;
        if (this.visualizerViewers > 0 && this.isForeground && getPlayingState()) {
            AppSettings appSettings = this.settings;
            if (appSettings.getShowVisualizer() && !appSettings.getBatterySaverActive()) {
                z = true;
                playbackEngine = this.engine;
                if (z != (playbackEngine.meterHandler == null)) {
                    return;
                }
                if (z) {
                    playbackEngine.meterHandler = new PlayerController$$ExternalSyntheticLambda0(this, 9);
                    playbackEngine.processor.metersEnabled = true;
                    return;
                }
                playbackEngine.meterHandler = null;
                playbackEngine.processor.metersEnabled = false;
                ConnectionPool connectionPool = this.meters;
                for (float f : (float[]) ((ParcelableSnapshotMutableState) connectionPool.delegate).getValue()) {
                    if (f != 0.0f) {
                        ((ParcelableSnapshotMutableState) connectionPool.delegate).setValue(new float[((float[]) ((ParcelableSnapshotMutableState) connectionPool.delegate).getValue()).length]);
                        return;
                    }
                }
                return;
            }
        }
        z = false;
        playbackEngine = this.engine;
        if (z != (playbackEngine.meterHandler == null)) {
        }
    }

    public final class SavedState {
        public static final KSerializer[] $childSerializers;
        public static final Companion Companion = new Companion();
        public final int index;
        public final double position;
        public final List queue;
        public final String sourceName;
        public final List unshuffled;

        public final class Companion {
            public final KSerializer serializer() {
                return PlayerController$SavedState$$serializer.INSTANCE;
            }
        }

        static {
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            $childSerializers = new KSerializer[]{new ArrayListSerializer(stringSerializer), new ArrayListSerializer(stringSerializer), null, null, null};
        }

        public /* synthetic */ SavedState(int i, List list, List list2, int i2, double d, String str) {
            int i3 = i & 1;
            EmptyList emptyList = EmptyList.INSTANCE;
            if (i3 == 0) {
                this.queue = emptyList;
            } else {
                this.queue = list;
            }
            if ((i & 2) == 0) {
                this.unshuffled = emptyList;
            } else {
                this.unshuffled = list2;
            }
            if ((i & 4) == 0) {
                this.index = -1;
            } else {
                this.index = i2;
            }
            if ((i & 8) == 0) {
                this.position = 0.0d;
            } else {
                this.position = d;
            }
            if ((i & 16) == 0) {
                this.sourceName = "";
            } else {
                this.sourceName = str;
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SavedState)) {
                return false;
            }
            SavedState savedState = (SavedState) obj;
            return Intrinsics.areEqual(this.queue, savedState.queue) && Intrinsics.areEqual(this.unshuffled, savedState.unshuffled) && this.index == savedState.index && Double.compare(this.position, savedState.position) == 0 && Intrinsics.areEqual(this.sourceName, savedState.sourceName);
        }

        public final int hashCode() {
            return this.sourceName.hashCode() + ErrorCode$EnumUnboxingLocalUtility.m(this.position, Transition$$ExternalSyntheticOutline0.m(this.index, (this.unshuffled.hashCode() + (this.queue.hashCode() * 31)) * 31, 31), 31);
        }

        public final String toString() {
            return "SavedState(queue=" + this.queue + ", unshuffled=" + this.unshuffled + ", index=" + this.index + ", position=" + this.position + ", sourceName=" + this.sourceName + ")";
        }

        public SavedState(List queue, List unshuffled, int i, double d, String sourceName) {
            Intrinsics.checkNotNullParameter(queue, "queue");
            Intrinsics.checkNotNullParameter(unshuffled, "unshuffled");
            Intrinsics.checkNotNullParameter(sourceName, "sourceName");
            this.queue = queue;
            this.unshuffled = unshuffled;
            this.index = i;
            this.position = d;
            this.sourceName = sourceName;
        }
    }

    public final void play() {
        tryPendingRestore();
        if (getCurrentTrack() == null && !getQueue().isEmpty()) {
            QueueModel queueModel = this.model;
            queueModel.currentIndex = Math.max(0, queueModel.currentIndex);
            publishQueue();
            startCurrent(true);
            return;
        }
        if (getCurrentTrack() == null) {
            return;
        }
        PlaybackEngine playbackEngine = this.engine;
        if (playbackEngine.player.getMediaItemCount() != 0) {
            playbackEngine.startPlayback(true ^ playbackEngine.effectivelyPlaying());
        }
        setPlaying(playbackEngine.effectivelyPlaying());
        setPosition(filePosition());
        refreshNowPlaying();
    }

    public final void moveInQueue(int i, int i2) {
        if (i == i2) {
            return;
        }
        List listOf = Dimension.listOf(Integer.valueOf(i));
        if (i2 > i) {
            i2++;
        }
        moveInQueue(i2, listOf);
    }
}
