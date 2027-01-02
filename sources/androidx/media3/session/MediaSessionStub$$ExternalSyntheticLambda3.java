package androidx.media3.session;

import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.media.AudioTrack;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.node.NodeChain;
import androidx.emoji2.text.MetadataRepo;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Player;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.common.util.Util$$ExternalSyntheticLambda3;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import androidx.media3.extractor.Ac4Util$Ac4Presentation;
import androidx.media3.extractor.VorbisUtil$Mode;
import androidx.media3.session.ConnectionState.InProcessBinder;
import androidx.media3.session.MediaLibraryServiceLegacyStub;
import androidx.media3.session.MediaNotificationManager;
import androidx.media3.session.MediaSessionLegacyStub;
import androidx.media3.session.MediaSessionStub;
import androidx.media3.session.legacy.MediaBrowserServiceCompat;
import androidx.media3.session.legacy.MediaSessionCompat$MediaSessionImplApi29;
import androidx.media3.session.legacy.MediaSessionCompat$QueueItem;
import coil.util.Bitmaps;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import com.google.common.util.concurrent.DirectExecutor;
import com.google.common.util.concurrent.ImmediateFuture;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.sonora.player.library.MediaLibrary$$ExternalSyntheticLambda5;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import okio.Path;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaSessionStub$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;
    public final /* synthetic */ Object f$3;

    public /* synthetic */ MediaSessionStub$$ExternalSyntheticLambda3(MediaLibraryServiceLegacyStub mediaLibraryServiceLegacyStub, MediaSession$ControllerInfo mediaSession$ControllerInfo, MediaBrowserServiceCompat.AnonymousClass2 anonymousClass2, String str, Bundle bundle) {
        this.$r8$classId = 5;
        this.f$0 = mediaLibraryServiceLegacyStub;
        this.f$1 = mediaSession$ControllerInfo;
        this.f$2 = anonymousClass2;
        this.f$3 = bundle;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012a A[Catch: InterruptedException | CancellationException | ExecutionException | TimeoutException -> 0x0135, TryCatch #8 {InterruptedException | CancellationException | ExecutionException | TimeoutException -> 0x0135, blocks: (B:50:0x0104, B:52:0x0115, B:54:0x011f, B:58:0x012a, B:59:0x0131), top: B:49:0x0104 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Bundle bundleForRemoteProcess;
        boolean z;
        Bitmap bitmap;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                MediaSession$ControllerInfo mediaSession$ControllerInfo = (MediaSession$ControllerInfo) this.f$1;
                MediaLibrarySessionImpl mediaLibrarySessionImpl = (MediaLibrarySessionImpl) this.f$2;
                IMediaController iMediaController = (IMediaController) this.f$3;
                MediaSessionStub mediaSessionStub = (MediaSessionStub) this.f$0;
                MetadataRepo metadataRepo = mediaSessionStub.connectedControllersManager;
                boolean z2 = false;
                try {
                    mediaSessionStub.pendingControllers.remove(mediaSession$ControllerInfo);
                    if (!mediaLibrarySessionImpl.isReleased()) {
                        MediaSessionStub.Controller2Cb controller2Cb = (MediaSessionStub.Controller2Cb) mediaSession$ControllerInfo.controllerCb;
                        Log.checkStateNotNull(controller2Cb);
                        IBinder asBinder = controller2Cb.iController.asBinder();
                        MediaSession$ConnectionResult onConnectOnHandler = mediaLibrarySessionImpl.onConnectOnHandler(mediaSession$ControllerInfo);
                        if (metadataRepo.isConnected(mediaSession$ControllerInfo)) {
                            Log.w("MediaSessionStub", "Controller " + mediaSession$ControllerInfo + " has sent connection request multiple times");
                        }
                        metadataRepo.addController(asBinder, mediaSession$ControllerInfo, onConnectOnHandler.availableSessionCommands, onConnectOnHandler.availablePlayerCommands);
                        NodeChain.Differ sequencedFutureManager = metadataRepo.getSequencedFutureManager(mediaSession$ControllerInfo);
                        if (sequencedFutureManager == null) {
                            Log.w("MediaSessionStub", "Ignoring connection request from unknown controller info");
                        } else {
                            PlayerWrapper playerWrapper = mediaLibrarySessionImpl.playerWrapper;
                            PlayerInfo generateAndCacheUniqueTrackGroupIds = mediaSessionStub.generateAndCacheUniqueTrackGroupIds(playerWrapper.createPlayerInfoForBundling());
                            MediaSession.Token token = (MediaSession.Token) ((MediaSessionCompat$MediaSessionImplApi29) mediaLibrarySessionImpl.sessionLegacyStub.sessionCompat.applicationContext).mToken.mInner;
                            PendingIntent pendingIntent = mediaLibrarySessionImpl.sessionActivity;
                            ImmutableList immutableList = onConnectOnHandler.customLayout;
                            if (immutableList == null) {
                                immutableList = mediaLibrarySessionImpl.customLayout;
                            }
                            ImmutableList immutableList2 = immutableList;
                            ImmutableList immutableList3 = onConnectOnHandler.mediaButtonPreferences;
                            if (immutableList3 == null) {
                                immutableList3 = mediaLibrarySessionImpl.mediaButtonPreferences;
                            }
                            ImmutableList immutableList4 = immutableList3;
                            RegularImmutableList regularImmutableList = mediaLibrarySessionImpl.commandButtonsForMediaItems;
                            SessionCommands sessionCommands = onConnectOnHandler.availableSessionCommands;
                            Player.Commands commands = onConnectOnHandler.availablePlayerCommands;
                            Player.Commands availableCommands = playerWrapper.getAvailableCommands();
                            SessionTokenImplBase sessionTokenImplBase = mediaLibrarySessionImpl.sessionToken.impl;
                            sessionTokenImplBase.getClass();
                            ConnectionState connectionState = new ConnectionState(1005001300, 4, mediaSessionStub, pendingIntent, immutableList2, immutableList4, regularImmutableList, sessionCommands, commands, availableCommands, new Bundle(sessionTokenImplBase.extras), mediaLibrarySessionImpl.sessionExtras, generateAndCacheUniqueTrackGroupIds, token);
                            if (!mediaLibrarySessionImpl.isReleased()) {
                                try {
                                    int obtainNextSequenceNumber = sequencedFutureManager.obtainNextSequenceNumber();
                                    if (iMediaController instanceof MediaControllerStub) {
                                        bundleForRemoteProcess = new Bundle();
                                        bundleForRemoteProcess.putBinder(ConnectionState.FIELD_IN_PROCESS_BINDER, connectionState.new InProcessBinder());
                                    } else {
                                        bundleForRemoteProcess = connectionState.toBundleForRemoteProcess(mediaSession$ControllerInfo.interfaceVersion);
                                    }
                                    iMediaController.onConnected(obtainNextSequenceNumber, bundleForRemoteProcess);
                                    z2 = true;
                                } catch (RemoteException unused) {
                                }
                                if (z2 && (!mediaLibrarySessionImpl.isMediaNotificationControllerConnected || !MediaLibrarySessionImpl.isSystemUiController(mediaSession$ControllerInfo))) {
                                    mediaLibrarySessionImpl.callback$1.getClass();
                                    break;
                                }
                                return;
                            }
                        }
                    }
                    try {
                        iMediaController.onDisconnected();
                        return;
                    } catch (RemoteException unused2) {
                        return;
                    }
                } finally {
                    if (0 == 0) {
                        try {
                            iMediaController.onDisconnected();
                        } catch (RemoteException unused3) {
                        }
                    }
                }
            case 1:
                AudioTrack audioTrack = (AudioTrack) this.f$0;
                DrawResult drawResult = (DrawResult) this.f$1;
                Handler handler = (Handler) this.f$2;
                Ac4Util$Ac4Presentation ac4Util$Ac4Presentation = (Ac4Util$Ac4Presentation) this.f$3;
                try {
                    audioTrack.flush();
                    audioTrack.release();
                    if (drawResult != null && handler.getLooper().getThread().isAlive()) {
                        handler.post(new MediaLibrary$$ExternalSyntheticLambda5(drawResult, 8, ac4Util$Ac4Presentation));
                    }
                    synchronized (DefaultAudioSink.releaseExecutorLock) {
                        try {
                            int i = DefaultAudioSink.pendingReleaseCount - 1;
                            DefaultAudioSink.pendingReleaseCount = i;
                            if (i == 0) {
                                DefaultAudioSink.releaseExecutor.shutdown();
                                DefaultAudioSink.releaseExecutor = null;
                            }
                        } finally {
                        }
                    }
                    return;
                } catch (Throwable th) {
                    if (drawResult != null && handler.getLooper().getThread().isAlive()) {
                        handler.post(new MediaLibrary$$ExternalSyntheticLambda5(drawResult, 8, ac4Util$Ac4Presentation));
                    }
                    synchronized (DefaultAudioSink.releaseExecutorLock) {
                        try {
                            int i2 = DefaultAudioSink.pendingReleaseCount - 1;
                            DefaultAudioSink.pendingReleaseCount = i2;
                            if (i2 == 0) {
                                DefaultAudioSink.releaseExecutor.shutdown();
                                DefaultAudioSink.releaseExecutor = null;
                            }
                            throw th;
                        } finally {
                        }
                    }
                }
            case 2:
                MetadataRepo metadataRepo2 = (MetadataRepo) this.f$0;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.f$1;
                ConnectedControllersManager$ConnectedControllerRecord connectedControllersManager$ConnectedControllerRecord = (ConnectedControllersManager$ConnectedControllerRecord) this.f$2;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.f$3;
                synchronized (metadataRepo2.mMetadataList) {
                    try {
                        if (atomicBoolean.get()) {
                            atomicBoolean2.set(true);
                        } else {
                            metadataRepo2.flushCommandQueue(connectedControllersManager$ConnectedControllerRecord);
                        }
                    } finally {
                    }
                }
                return;
            case 3:
                MediaLibraryServiceLegacyStub mediaLibraryServiceLegacyStub = (MediaLibraryServiceLegacyStub) this.f$0;
                MetadataRepo metadataRepo3 = mediaLibraryServiceLegacyStub.connectedControllersManager;
                MediaSession$ControllerInfo mediaSession$ControllerInfo2 = (MediaSession$ControllerInfo) this.f$1;
                if (metadataRepo3.isSessionCommandAvailable(mediaSession$ControllerInfo2, 50001)) {
                    MediaLibrarySessionImpl mediaLibrarySessionImpl2 = mediaLibraryServiceLegacyStub.librarySessionImpl;
                    mediaLibrarySessionImpl2.onSubscribeOnHandler(mediaSession$ControllerInfo2, (String) this.f$3, LegacyConversions.convertToLibraryParams(mediaLibrarySessionImpl2.context, (Bundle) this.f$2));
                    return;
                }
                return;
            case 4:
                MediaLibraryServiceLegacyStub mediaLibraryServiceLegacyStub2 = (MediaLibraryServiceLegacyStub) this.f$0;
                MetadataRepo metadataRepo4 = mediaLibraryServiceLegacyStub2.connectedControllersManager;
                MediaSession$ControllerInfo mediaSession$ControllerInfo3 = (MediaSession$ControllerInfo) this.f$1;
                boolean isSessionCommandAvailable = metadataRepo4.isSessionCommandAvailable(mediaSession$ControllerInfo3, 50004);
                MediaBrowserServiceCompat.Result result = (MediaBrowserServiceCompat.Result) this.f$2;
                if (!isSessionCommandAvailable) {
                    result.sendResult(null);
                    return;
                }
                MediaLibrarySessionImpl mediaLibrarySessionImpl3 = mediaLibraryServiceLegacyStub2.librarySessionImpl;
                ImmediateFuture onGetItem = mediaLibrarySessionImpl3.callback.onGetItem(mediaLibrarySessionImpl3.instance, mediaLibrarySessionImpl3.resolveControllerInfoForCallback(mediaSession$ControllerInfo3), (String) this.f$3);
                onGetItem.addListener(new MediaLibrarySessionImpl$$ExternalSyntheticLambda3(mediaLibrarySessionImpl3, onGetItem, mediaSession$ControllerInfo3, 0), new MediaSessionImpl$$ExternalSyntheticLambda18(mediaLibrarySessionImpl3, 1));
                SettableFuture transformFutureAsync = Util.transformFutureAsync(onGetItem, new MediaLibraryServiceLegacyStub$$ExternalSyntheticLambda8(mediaLibraryServiceLegacyStub2, 1));
                transformFutureAsync.addListener(new MediaLibraryServiceLegacyStub$$ExternalSyntheticLambda7(transformFutureAsync, result, 0), DirectExecutor.INSTANCE);
                return;
            case OffsetKt.Right /* 5 */:
                MediaLibraryServiceLegacyStub mediaLibraryServiceLegacyStub3 = (MediaLibraryServiceLegacyStub) this.f$0;
                MediaSession$ControllerInfo mediaSession$ControllerInfo4 = (MediaSession$ControllerInfo) this.f$1;
                MediaBrowserServiceCompat.AnonymousClass2 anonymousClass2 = (MediaBrowserServiceCompat.AnonymousClass2) this.f$2;
                Bundle bundle = (Bundle) this.f$3;
                if (!mediaLibraryServiceLegacyStub3.connectedControllersManager.isSessionCommandAvailable(mediaSession$ControllerInfo4, 50005)) {
                    anonymousClass2.sendResult(null);
                    return;
                }
                MediaSession$ControllerCb mediaSession$ControllerCb = mediaSession$ControllerInfo4.controllerCb;
                Log.checkStateNotNull(mediaSession$ControllerCb);
                MediaLibraryServiceLegacyStub.BrowserLegacyCb browserLegacyCb = (MediaLibraryServiceLegacyStub.BrowserLegacyCb) mediaSession$ControllerCb;
                synchronized (browserLegacyCb.lock) {
                    browserLegacyCb.searchRequests.add(new Path.Companion(12));
                }
                LegacyConversions.convertToLibraryParams(mediaLibraryServiceLegacyStub3.librarySessionImpl.context, bundle);
                mediaLibraryServiceLegacyStub3.librarySessionImpl.onSearchOnHandler(mediaSession$ControllerInfo4);
                return;
            case OffsetKt.End /* 6 */:
                MediaLibrarySessionImpl mediaLibrarySessionImpl4 = (MediaLibrarySessionImpl) this.f$2;
                mediaLibrarySessionImpl4.getClass();
                LibraryResult libraryResult = (LibraryResult) MediaLibrarySessionImpl.tryGetFutureResult((SettableFuture) this.f$0);
                if (libraryResult == null || libraryResult.resultCode != 0) {
                    MediaSession$ControllerInfo mediaSession$ControllerInfo5 = (MediaSession$ControllerInfo) this.f$1;
                    MediaSession$ControllerCb mediaSession$ControllerCb2 = mediaSession$ControllerInfo5.controllerCb;
                    mediaSession$ControllerCb2.getClass();
                    HashMultimap hashMultimap = mediaLibrarySessionImpl4.parentIdToSubscribedControllers;
                    String str = (String) this.f$3;
                    hashMultimap.remove(str, mediaSession$ControllerInfo5);
                    mediaLibrarySessionImpl4.controllerToSubscribedParentIds.remove(mediaSession$ControllerCb2, str);
                    return;
                }
                return;
            case 7:
                MediaControllerHolder mediaControllerHolder = (MediaControllerHolder) this.f$1;
                MediaNotificationManager.MediaControllerListener mediaControllerListener = (MediaNotificationManager.MediaControllerListener) this.f$2;
                MediaLibraryService$MediaLibrarySession mediaLibraryService$MediaLibrarySession = (MediaLibraryService$MediaLibrarySession) this.f$3;
                MediaNotificationManager mediaNotificationManager = (MediaNotificationManager) this.f$0;
                mediaNotificationManager.getClass();
                try {
                    MediaController mediaController = (MediaController) mediaControllerHolder.get(0L, TimeUnit.MILLISECONDS);
                    MediaController connectedControllerForSession = mediaNotificationManager.getConnectedControllerForSession(mediaLibraryService$MediaLibrarySession);
                    if (connectedControllerForSession != null && !connectedControllerForSession.getCurrentTimeline().isEmpty()) {
                        z = true;
                        if (connectedControllerForSession.getPlaybackState() != 1) {
                            if (z) {
                                mediaControllerListener.mediaSessionService.onUpdateNotificationInternal(mediaControllerListener.session, false);
                            }
                            mediaController.addListener(mediaControllerListener);
                            return;
                        }
                    }
                    z = false;
                    if (z) {
                    }
                    mediaController.addListener(mediaControllerListener);
                    return;
                } catch (InterruptedException | CancellationException | ExecutionException | TimeoutException unused4) {
                    mediaNotificationManager.mediaSessionService.removeSession(mediaLibraryService$MediaLibrarySession);
                    return;
                }
            case 8:
                MediaNotificationManager mediaNotificationManager2 = (MediaNotificationManager) this.f$0;
                mediaNotificationManager2.mediaNotificationProvider.getClass();
                mediaNotificationManager2.mainExecutor.execute(new Util$$ExternalSyntheticLambda3(mediaNotificationManager2, (MediaController) this.f$3, (String) this.f$1, (Bundle) this.f$2));
                return;
            case OffsetKt.Start /* 9 */:
                MediaSessionLegacyStub.ControllerLegacyCbForBroadcast controllerLegacyCbForBroadcast = (MediaSessionLegacyStub.ControllerLegacyCbForBroadcast) this.f$0;
                controllerLegacyCbForBroadcast.getClass();
                int incrementAndGet = ((AtomicInteger) this.f$1).incrementAndGet();
                ArrayList arrayList = (ArrayList) this.f$2;
                if (incrementAndGet != arrayList.size()) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                int i3 = 0;
                while (true) {
                    ArrayList arrayList3 = (ArrayList) this.f$3;
                    if (i3 >= arrayList3.size()) {
                        MediaSessionLegacyStub.access$500(((MediaSessionLegacyStub) controllerLegacyCbForBroadcast.this$0).sessionCompat, arrayList2);
                        return;
                    }
                    ListenableFuture listenableFuture = (ListenableFuture) arrayList3.get(i3);
                    if (listenableFuture != null) {
                        try {
                            bitmap = (Bitmap) Bitmaps.getDone(listenableFuture);
                        } catch (CancellationException | ExecutionException e) {
                            Log.d("MediaSessionLegacyStub", "Failed to get bitmap", e);
                        }
                        arrayList2.add(new MediaSessionCompat$QueueItem(null, LegacyConversions.convertToMediaDescriptionCompat((MediaItem) arrayList.get(i3), bitmap), i3 != -1 ? -1L : i3));
                        i3++;
                    }
                    bitmap = null;
                    arrayList2.add(new MediaSessionCompat$QueueItem(null, LegacyConversions.convertToMediaDescriptionCompat((MediaItem) arrayList.get(i3), bitmap), i3 != -1 ? -1L : i3));
                    i3++;
                }
            case OffsetKt.Left /* 10 */:
                ((AtomicReference) this.f$2).set(((MediaLibraryServiceLegacyStub) this.f$0).sessionImpl.onConnectOnHandler((MediaSession$ControllerInfo) this.f$1));
                ((VorbisUtil$Mode) this.f$3).open();
                return;
            case 11:
                Consumer consumer = (Consumer) this.f$1;
                ListenableFuture listenableFuture2 = (ListenableFuture) this.f$3;
                boolean isReleased = ((MediaLibrarySessionImpl) this.f$2).isReleased();
                SettableFuture settableFuture = (SettableFuture) this.f$0;
                if (isReleased) {
                    settableFuture.set(null);
                    return;
                }
                try {
                    consumer.accept(listenableFuture2);
                    settableFuture.set(null);
                    return;
                } catch (Throwable th2) {
                    settableFuture.setException(th2);
                    return;
                }
            default:
                MediaLibrarySessionImpl mediaLibrarySessionImpl5 = (MediaLibrarySessionImpl) this.f$2;
                if (mediaLibrarySessionImpl5.isReleased()) {
                    return;
                }
                ((MediaSessionStub.MediaItemPlayerTask) this.f$0).run(mediaLibrarySessionImpl5.playerWrapper, (MediaSession$ControllerInfo) this.f$1, (List) this.f$3);
                return;
        }
    }

    public /* synthetic */ MediaSessionStub$$ExternalSyntheticLambda3(MediaLibraryServiceLegacyStub mediaLibraryServiceLegacyStub, AtomicReference atomicReference, MediaSession$ControllerInfo mediaSession$ControllerInfo, VorbisUtil$Mode vorbisUtil$Mode) {
        this.$r8$classId = 10;
        this.f$0 = mediaLibraryServiceLegacyStub;
        this.f$2 = atomicReference;
        this.f$1 = mediaSession$ControllerInfo;
        this.f$3 = vorbisUtil$Mode;
    }

    public /* synthetic */ MediaSessionStub$$ExternalSyntheticLambda3(MediaLibrarySessionImpl mediaLibrarySessionImpl, Object obj, Object obj2, Object obj3, int i) {
        this.$r8$classId = i;
        this.f$2 = mediaLibrarySessionImpl;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$3 = obj3;
    }

    public /* synthetic */ MediaSessionStub$$ExternalSyntheticLambda3(MediaNotificationManager mediaNotificationManager, MediaLibraryService$MediaLibrarySession mediaLibraryService$MediaLibrarySession, String str, Bundle bundle, MediaController mediaController) {
        this.$r8$classId = 8;
        this.f$0 = mediaNotificationManager;
        this.f$1 = str;
        this.f$2 = bundle;
        this.f$3 = mediaController;
    }

    public /* synthetic */ MediaSessionStub$$ExternalSyntheticLambda3(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$r8$classId = i;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = obj3;
        this.f$3 = obj4;
    }
}
