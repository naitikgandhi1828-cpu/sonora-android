package androidx.media3.common.util;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.KeyEvent;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.emoji2.text.FontRequestEmojiCompatConfig;
import androidx.emoji2.text.MetadataRepo;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.exoplayer.MediaPeriodQueue;
import androidx.media3.exoplayer.MediaSourceList;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSource$MediaPeriodId;
import androidx.media3.extractor.ts.TsUtil;
import androidx.media3.session.IMediaSession;
import androidx.media3.session.LegacyConversions;
import androidx.media3.session.MediaController;
import androidx.media3.session.MediaControllerHolder;
import androidx.media3.session.MediaControllerHolder$$ExternalSyntheticLambda0;
import androidx.media3.session.MediaControllerImplBase;
import androidx.media3.session.MediaLibraryService$MediaLibrarySession;
import androidx.media3.session.MediaLibraryServiceLegacyStub;
import androidx.media3.session.MediaLibrarySessionImpl;
import androidx.media3.session.MediaNotificationManager;
import androidx.media3.session.MediaSession$ControllerCb;
import androidx.media3.session.MediaSession$ControllerInfo;
import androidx.media3.session.MediaSession$MediaItemsWithStartPosition;
import androidx.media3.session.MediaSessionImpl$MediaPlayPauseKeyHandler;
import androidx.media3.session.MediaSessionLegacyStub;
import androidx.media3.session.MediaSessionLegacyStub$$ExternalSyntheticLambda0;
import androidx.media3.session.MediaSessionStub$$ExternalSyntheticLambda3;
import androidx.media3.session.MediaSessionStub$$ExternalSyntheticLambda76;
import androidx.media3.session.MediaSessionStub$$ExternalSyntheticLambda8;
import androidx.media3.session.MediaUtils;
import androidx.media3.session.PlayerWrapper;
import androidx.media3.session.SessionCommand;
import androidx.media3.session.SessionCommands;
import androidx.media3.session.SessionResult;
import androidx.media3.session.SessionToken;
import androidx.media3.session.legacy.MediaSessionManager;
import coil.util.Bitmaps;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.wrappers.PackageManagerWrapper;
import com.google.android.gms.tasks.zzi;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.util.concurrent.AbstractFuture;
import com.google.common.util.concurrent.AsyncFunction;
import com.google.common.util.concurrent.DirectExecutor;
import com.google.common.util.concurrent.ImmediateFuture;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.sonora.player.audio.PlaybackService;
import com.sonora.player.library.MediaLibrary$$ExternalSyntheticLambda5;
import java.util.Collection;
import java.util.HashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import kotlinx.coroutines.internal.Symbol;
import okhttp3.Request;

/* loaded from: classes.dex */
public final /* synthetic */ class Util$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;

    public /* synthetic */ Util$$ExternalSyntheticLambda3(MediaNotificationManager mediaNotificationManager, MediaController mediaController, String str, Bundle bundle) {
        this.$r8$classId = 10;
        this.f$0 = mediaController;
        this.f$1 = str;
        this.f$2 = bundle;
    }

    /* JADX WARN: Type inference failed for: r2v20, types: [androidx.media3.exoplayer.drm.DrmSessionEventListener, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        SessionCommand sessionCommand;
        ListenableFuture immediateFuture;
        Bitmap bitmap = null;
        IMediaSession iMediaSession = null;
        int i = 1;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ListenableFuture listenableFuture = (ListenableFuture) this.f$0;
                SettableFuture settableFuture = (SettableFuture) this.f$1;
                try {
                    try {
                        settableFuture.setFuture(((AsyncFunction) this.f$2).apply(Bitmaps.getDone(listenableFuture)));
                        return;
                    } catch (Throwable th) {
                        settableFuture.setException(th);
                        return;
                    }
                } catch (Error | RuntimeException e) {
                    settableFuture.setException(e);
                    return;
                } catch (CancellationException unused) {
                    settableFuture.cancel(false);
                    return;
                } catch (ExecutionException e2) {
                    e = e2;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    settableFuture.setException(e);
                    return;
                }
            case 1:
                PackageManagerWrapper packageManagerWrapper = (PackageManagerWrapper) this.f$0;
                final IntSizeKt intSizeKt = (IntSizeKt) this.f$1;
                final ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f$2;
                packageManagerWrapper.getClass();
                try {
                    FontRequestEmojiCompatConfig create = TsUtil.create(packageManagerWrapper.zza);
                    if (create == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    FontRequestEmojiCompatConfig.FontRequestMetadataLoader fontRequestMetadataLoader = (FontRequestEmojiCompatConfig.FontRequestMetadataLoader) create.mMetadataLoader;
                    synchronized (fontRequestMetadataLoader.mLock) {
                        fontRequestMetadataLoader.mExecutor = threadPoolExecutor;
                    }
                    create.mMetadataLoader.load(new IntSizeKt() { // from class: androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader$1
                        @Override // androidx.compose.ui.unit.IntSizeKt
                        public final void onFailed(Throwable th2) {
                            ThreadPoolExecutor threadPoolExecutor2 = threadPoolExecutor;
                            try {
                                IntSizeKt.this.onFailed(th2);
                            } finally {
                                threadPoolExecutor2.shutdown();
                            }
                        }

                        @Override // androidx.compose.ui.unit.IntSizeKt
                        public final void onLoaded(MetadataRepo metadataRepo) {
                            ThreadPoolExecutor threadPoolExecutor2 = threadPoolExecutor;
                            try {
                                IntSizeKt.this.onLoaded(metadataRepo);
                            } finally {
                                threadPoolExecutor2.shutdown();
                            }
                        }
                    });
                    return;
                } catch (Throwable th2) {
                    intSizeKt.onFailed(th2);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 2:
                SettableFuture settableFuture2 = (SettableFuture) this.f$1;
                MediaLibrary$$ExternalSyntheticLambda5 mediaLibrary$$ExternalSyntheticLambda5 = (MediaLibrary$$ExternalSyntheticLambda5) this.f$0;
                SessionResult sessionResult = (SessionResult) this.f$2;
                try {
                    if (settableFuture2.value instanceof AbstractFuture.Cancellation) {
                        return;
                    }
                    mediaLibrary$$ExternalSyntheticLambda5.run();
                    settableFuture2.set(sessionResult);
                    return;
                } catch (Throwable th3) {
                    settableFuture2.setException(th3);
                    return;
                }
            case 3:
                MediaPeriodQueue mediaPeriodQueue = (MediaPeriodQueue) this.f$0;
                mediaPeriodQueue.getClass();
                RegularImmutableList build = ((ImmutableList.Builder) this.f$1).build();
                DefaultAnalyticsCollector defaultAnalyticsCollector = mediaPeriodQueue.analyticsCollector;
                Player player = defaultAnalyticsCollector.player;
                player.getClass();
                Request request = defaultAnalyticsCollector.mediaPeriodQueueTracker;
                request.getClass();
                request.method = ImmutableList.copyOf((Collection) build);
                if (!build.isEmpty()) {
                    request.tags = (MediaSource$MediaPeriodId) build.get(0);
                    MediaSource$MediaPeriodId mediaSource$MediaPeriodId = (MediaSource$MediaPeriodId) this.f$2;
                    mediaSource$MediaPeriodId.getClass();
                    request.lazyCacheControl = mediaSource$MediaPeriodId;
                }
                if (((MediaSource$MediaPeriodId) request.body) == null) {
                    request.body = Request.findCurrentPlayerMediaPeriodInQueue(player, (ImmutableList) request.method, (MediaSource$MediaPeriodId) request.tags, (Timeline.Period) request.url);
                }
                request.updateMediaPeriodTimelines(player.getCurrentTimeline());
                return;
            case 4:
                DefaultAnalyticsCollector defaultAnalyticsCollector2 = MediaSourceList.this.eventListener;
                Pair pair = (Pair) this.f$1;
                defaultAnalyticsCollector2.onDownstreamFormatChanged(((Integer) pair.first).intValue(), (MediaSource$MediaPeriodId) pair.second, (MediaLoadData) this.f$2);
                return;
            case OffsetKt.Right /* 5 */:
                DefaultAnalyticsCollector defaultAnalyticsCollector3 = MediaSourceList.this.eventListener;
                Pair pair2 = (Pair) this.f$1;
                defaultAnalyticsCollector3.onDrmSessionManagerError(((Integer) pair2.first).intValue(), (MediaSource$MediaPeriodId) pair2.second, (Exception) this.f$2);
                return;
            case OffsetKt.End /* 6 */:
                DrmSessionEventListener.EventDispatcher eventDispatcher = (DrmSessionEventListener.EventDispatcher) this.f$0;
                this.f$1.onDrmSessionManagerError(eventDispatcher.windowIndex, eventDispatcher.mediaPeriodId, (Exception) this.f$2);
                return;
            case 7:
                try {
                    bitmap = (Bitmap) Bitmaps.getDone((ListenableFuture) this.f$0);
                } catch (CancellationException | ExecutionException e3) {
                    Log.d("MLSLegacyStub", "failed to get bitmap", e3);
                }
                ((SettableFuture) this.f$1).set(LegacyConversions.convertToBrowserItem((MediaItem) this.f$2, bitmap));
                return;
            case 8:
                MediaLibraryServiceLegacyStub mediaLibraryServiceLegacyStub = (MediaLibraryServiceLegacyStub) this.f$0;
                MetadataRepo metadataRepo = mediaLibraryServiceLegacyStub.connectedControllersManager;
                MediaSession$ControllerInfo mediaSession$ControllerInfo = (MediaSession$ControllerInfo) this.f$1;
                if (metadataRepo.isSessionCommandAvailable(mediaSession$ControllerInfo, 50002)) {
                    mediaLibraryServiceLegacyStub.librarySessionImpl.onUnsubscribeOnHandler(mediaSession$ControllerInfo, (String) this.f$2);
                    return;
                }
                return;
            case OffsetKt.Start /* 9 */:
                MediaLibrarySessionImpl mediaLibrarySessionImpl = (MediaLibrarySessionImpl) this.f$0;
                mediaLibrarySessionImpl.getClass();
                MediaSession$ControllerInfo mediaSession$ControllerInfo2 = (MediaSession$ControllerInfo) this.f$1;
                MediaSession$ControllerCb mediaSession$ControllerCb = mediaSession$ControllerInfo2.controllerCb;
                mediaSession$ControllerCb.getClass();
                HashMultimap hashMultimap = mediaLibrarySessionImpl.parentIdToSubscribedControllers;
                String str2 = (String) this.f$2;
                hashMultimap.remove(str2, mediaSession$ControllerInfo2);
                mediaLibrarySessionImpl.controllerToSubscribedParentIds.remove(mediaSession$ControllerCb, str2);
                return;
            case OffsetKt.Left /* 10 */:
                MediaController mediaController = (MediaController) this.f$0;
                mediaController.verifyApplicationThread$2();
                MediaControllerImplBase mediaControllerImplBase = mediaController.impl;
                UnmodifiableIterator it = (!mediaControllerImplBase.isConnected() ? SessionCommands.EMPTY : mediaControllerImplBase.sessionCommands).commands.iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    str = (String) this.f$1;
                    if (hasNext) {
                        sessionCommand = (SessionCommand) it.next();
                        if (sessionCommand.commandCode != 0 || !sessionCommand.customAction.equals(str)) {
                        }
                    } else {
                        sessionCommand = null;
                    }
                }
                if (sessionCommand != null) {
                    mediaController.verifyApplicationThread$2();
                    SessionCommands sessionCommands = !mediaControllerImplBase.isConnected() ? SessionCommands.EMPTY : mediaControllerImplBase.sessionCommands;
                    sessionCommands.getClass();
                    if (sessionCommands.commands.contains(sessionCommand)) {
                        SessionCommand sessionCommand2 = new SessionCommand(str, (Bundle) this.f$2);
                        Bundle bundle = Bundle.EMPTY;
                        mediaController.verifyApplicationThread$2();
                        if (mediaControllerImplBase.isConnected()) {
                            mediaControllerImplBase.getClass();
                            MediaSessionStub$$ExternalSyntheticLambda76 mediaSessionStub$$ExternalSyntheticLambda76 = new MediaSessionStub$$ExternalSyntheticLambda76(mediaControllerImplBase, sessionCommand2, bundle, i);
                            SessionCommands sessionCommands2 = mediaControllerImplBase.sessionCommands;
                            sessionCommands2.getClass();
                            if (sessionCommands2.commands.contains(sessionCommand2)) {
                                iMediaSession = mediaControllerImplBase.iSession;
                            } else {
                                Log.w("MCImplBase", "Controller isn't allowed to call custom session command:".concat(str));
                            }
                            immediateFuture = mediaControllerImplBase.dispatchRemoteSessionTask(iMediaSession, mediaSessionStub$$ExternalSyntheticLambda76, false);
                        } else {
                            immediateFuture = new ImmediateFuture(new SessionResult(-100));
                        }
                        immediateFuture.addListener(new zzi(immediateFuture, i, new Symbol(str, 1)), DirectExecutor.INSTANCE);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                MediaLibrarySessionImpl mediaLibrarySessionImpl2 = (MediaLibrarySessionImpl) this.f$0;
                mediaLibrarySessionImpl2.getClass();
                ((Runnable) this.f$1).run();
                mediaLibrarySessionImpl2.sessionStub.connectedControllersManager.flushCommandQueue((MediaSession$ControllerInfo) this.f$2);
                return;
            case 12:
                MediaSessionImpl$MediaPlayPauseKeyHandler mediaSessionImpl$MediaPlayPauseKeyHandler = (MediaSessionImpl$MediaPlayPauseKeyHandler) this.f$0;
                MediaLibrarySessionImpl mediaLibrarySessionImpl3 = mediaSessionImpl$MediaPlayPauseKeyHandler.this$0;
                MediaSession$ControllerInfo mediaSession$ControllerInfo3 = (MediaSession$ControllerInfo) this.f$1;
                if (mediaLibrarySessionImpl3.isMediaNotificationController(mediaSession$ControllerInfo3)) {
                    mediaLibrarySessionImpl3.applyMediaButtonKeyEvent((KeyEvent) this.f$2, false);
                } else {
                    MediaSessionManager.RemoteUserInfo remoteUserInfo = mediaSession$ControllerInfo3.remoteUserInfo;
                    remoteUserInfo.getClass();
                    MediaSessionLegacyStub mediaSessionLegacyStub = mediaLibrarySessionImpl3.sessionLegacyStub;
                    mediaSessionLegacyStub.getClass();
                    mediaSessionLegacyStub.dispatchSessionTaskWithPlayerCommand(1, new MediaSessionLegacyStub$$ExternalSyntheticLambda0(mediaSessionLegacyStub, 6), remoteUserInfo, true);
                }
                mediaSessionImpl$MediaPlayPauseKeyHandler.playPauseTask = null;
                return;
            case 13:
                PlaybackService playbackService = (PlaybackService) this.f$0;
                playbackService.getClass();
                MediaNotificationManager mediaNotificationManager = (MediaNotificationManager) this.f$1;
                HashMap hashMap = mediaNotificationManager.controllerMap;
                MediaLibraryService$MediaLibrarySession mediaLibraryService$MediaLibrarySession = (MediaLibraryService$MediaLibrarySession) this.f$2;
                if (!hashMap.containsKey(mediaLibraryService$MediaLibrarySession)) {
                    PlaybackService playbackService2 = mediaNotificationManager.mediaSessionService;
                    MediaNotificationManager.MediaControllerListener mediaControllerListener = new MediaNotificationManager.MediaControllerListener(playbackService2, mediaLibraryService$MediaLibrarySession);
                    Bundle bundle2 = new Bundle();
                    bundle2.putBoolean("androidx.media3.session.MediaNotificationManager", true);
                    SessionToken sessionToken = mediaLibraryService$MediaLibrarySession.impl.sessionToken;
                    playbackService2.getClass();
                    sessionToken.getClass();
                    Bundle bundle3 = Bundle.EMPTY;
                    int i2 = Util.SDK_INT;
                    if (Looper.myLooper() == null) {
                        Looper.getMainLooper();
                    }
                    Bundle bundle4 = new Bundle(bundle2);
                    Looper mainLooper = Looper.getMainLooper();
                    mainLooper.getClass();
                    MediaControllerHolder mediaControllerHolder = new MediaControllerHolder(mainLooper);
                    sessionToken.impl.getClass();
                    Util.postOrRun(new Handler(mainLooper), new MediaControllerHolder$$ExternalSyntheticLambda0(mediaControllerHolder, new MediaController(playbackService2, sessionToken, bundle4, mediaControllerListener, mainLooper, mediaControllerHolder), i));
                    hashMap.put(mediaLibraryService$MediaLibrarySession, mediaControllerHolder);
                    mediaControllerHolder.addListener(new MediaSessionStub$$ExternalSyntheticLambda3(mediaNotificationManager, mediaControllerHolder, mediaControllerListener, mediaLibraryService$MediaLibrarySession, 7), mediaNotificationManager.mainExecutor);
                }
                mediaLibraryService$MediaLibrarySession.impl.mediaSessionListener = new ViewModelProvider((Object) playbackService);
                return;
            default:
                MediaLibrarySessionImpl mediaLibrarySessionImpl4 = (MediaLibrarySessionImpl) this.f$0;
                if (mediaLibrarySessionImpl4.isReleased()) {
                    return;
                }
                PlayerWrapper playerWrapper = mediaLibrarySessionImpl4.playerWrapper;
                MediaSessionStub$$ExternalSyntheticLambda8 mediaSessionStub$$ExternalSyntheticLambda8 = (MediaSessionStub$$ExternalSyntheticLambda8) this.f$1;
                MediaSession$MediaItemsWithStartPosition mediaSession$MediaItemsWithStartPosition = (MediaSession$MediaItemsWithStartPosition) this.f$2;
                mediaSessionStub$$ExternalSyntheticLambda8.getClass();
                MediaUtils.setMediaItemsWithStartIndexAndPosition(playerWrapper, mediaSession$MediaItemsWithStartPosition);
                return;
        }
    }

    public /* synthetic */ Util$$ExternalSyntheticLambda3(SettableFuture settableFuture, MediaLibrary$$ExternalSyntheticLambda5 mediaLibrary$$ExternalSyntheticLambda5, SessionResult sessionResult) {
        this.$r8$classId = 2;
        this.f$1 = settableFuture;
        this.f$0 = mediaLibrary$$ExternalSyntheticLambda5;
        this.f$2 = sessionResult;
    }

    public /* synthetic */ Util$$ExternalSyntheticLambda3(Object obj, Object obj2, Object obj3, int i) {
        this.$r8$classId = i;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = obj3;
    }
}
