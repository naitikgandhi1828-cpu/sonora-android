package androidx.media3.session;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Intent;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.SparseBooleanArray;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.node.NodeChain;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.FlagSet;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Player;
import androidx.media3.common.Rating;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.NetworkTypeObserver;
import androidx.media3.common.util.Util;
import androidx.media3.common.util.Util$$ExternalSyntheticLambda3;
import androidx.media3.session.MediaSessionLegacyStub;
import androidx.media3.session.legacy.MediaControllerCompat$MediaControllerImplApi29;
import androidx.media3.session.legacy.MediaSessionCompat$MediaSessionImplApi29;
import androidx.media3.session.legacy.MediaSessionManager;
import coil.ImageLoader$Builder;
import coil.memory.RealStrongMemoryCache;
import coil.request.RequestService;
import coil.size.Dimension;
import coil.util.Collections;
import com.google.android.gms.common.api.internal.zacv;
import com.google.android.gms.tasks.zzi;
import com.google.android.gms.tasks.zzr;
import com.google.common.base.Splitter;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import com.google.common.util.concurrent.DirectExecutor;
import com.google.common.util.concurrent.ImmediateFuture;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.sonora.player.App;
import com.sonora.player.audio.AudioSessionManager;
import com.sonora.player.audio.MediaItemFactory;
import com.sonora.player.audio.NowPlayingCenter;
import com.sonora.player.audio.PlaybackService;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.audio.SessionPlayer;
import com.sonora.player.auto.AutoLibrary;
import com.sonora.player.library.AlbumGroup;
import com.sonora.player.library.ArtistGroup;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.MediaLibrary$$ExternalSyntheticLambda5;
import com.sonora.player.library.Track;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.settings.RepeatMode;
import com.sonora.player.settings.ShuffleMode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.ConnectionPool;

/* loaded from: classes.dex */
public final class MediaLibrarySessionImpl {
    public final Handler applicationHandler;
    public final RealStrongMemoryCache bitmapLoader;
    public MediaLibraryServiceLegacyStub browserServiceLegacyStub;
    public final RequestService callback;
    public final RequestService callback$1;
    public boolean closed;
    public final RegularImmutableList commandButtonsForMediaItems;
    public final PlaybackService context;
    public final HashMultimap controllerToSubscribedParentIds;
    public ImmutableList customLayout;
    public final MediaLibraryService$MediaLibrarySession instance;
    public final MediaLibraryService$MediaLibrarySession instance$1;
    public boolean isMediaNotificationControllerConnected;
    public final boolean isPeriodicPositionUpdateEnabled;
    public final int libraryErrorReplicationMode;
    public final Object lock = new Object();
    public final Handler mainHandler;
    public final RegularImmutableList mediaButtonPreferences;
    public final MediaSessionImpl$MediaPlayPauseKeyHandler mediaPlayPauseKeyHandler;
    public ViewModelProvider mediaSessionListener;
    public final MediaSessionImpl$PlayerInfoChangedHandler onPlayerInfoChangedHandler;
    public final HashMultimap parentIdToSubscribedControllers;
    public final MediaSessionImpl$$ExternalSyntheticLambda0 periodicSessionPositionInfoUpdateRunnable;
    public final boolean playIfSuppressed;
    public PlayerInfo playerInfo;
    public MediaSessionImpl$PlayerListener playerListener;
    public PlayerWrapper playerWrapper;
    public final PendingIntent sessionActivity;
    public final Bundle sessionExtras;
    public final String sessionId;
    public final MediaSessionLegacyStub sessionLegacyStub;
    public final long sessionPositionUpdateDelayMs;
    public final MediaSessionStub sessionStub;
    public final SessionToken sessionToken;
    public final Uri sessionUri;

    static {
        new SessionResult(1);
    }

    public MediaLibrarySessionImpl(MediaLibraryService$MediaLibrarySession mediaLibraryService$MediaLibrarySession, PlaybackService playbackService, SessionPlayer sessionPlayer, PendingIntent pendingIntent, ImmutableList immutableList, RegularImmutableList regularImmutableList, RegularImmutableList regularImmutableList2, RequestService requestService, Bundle bundle, Bundle bundle2, RealStrongMemoryCache realStrongMemoryCache) {
        Log.i("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.5.1] [" + Util.DEVICE_DEBUG_INFO + "]");
        this.instance$1 = mediaLibraryService$MediaLibrarySession;
        this.context = playbackService;
        this.sessionId = "";
        this.sessionActivity = pendingIntent;
        this.customLayout = immutableList;
        this.mediaButtonPreferences = regularImmutableList;
        this.commandButtonsForMediaItems = regularImmutableList2;
        this.callback$1 = requestService;
        this.sessionExtras = bundle2;
        this.bitmapLoader = realStrongMemoryCache;
        this.playIfSuppressed = true;
        this.isPeriodicPositionUpdateEnabled = true;
        MediaSessionStub mediaSessionStub = new MediaSessionStub(this);
        this.sessionStub = mediaSessionStub;
        this.mainHandler = new Handler(Looper.getMainLooper());
        Looper applicationLooper = ((Player) sessionPlayer.window).getApplicationLooper();
        Handler handler = new Handler(applicationLooper);
        this.applicationHandler = handler;
        this.playerInfo = PlayerInfo.DEFAULT;
        this.onPlayerInfoChangedHandler = new MediaSessionImpl$PlayerInfoChangedHandler(this, applicationLooper);
        this.mediaPlayPauseKeyHandler = new MediaSessionImpl$MediaPlayPauseKeyHandler(this, applicationLooper);
        Uri build = new Uri.Builder().scheme(MediaLibrarySessionImpl.class.getName()).appendPath("").appendPath(String.valueOf(SystemClock.elapsedRealtime())).build();
        this.sessionUri = build;
        MediaSessionLegacyStub mediaSessionLegacyStub = new MediaSessionLegacyStub(this, build, handler, bundle);
        this.sessionLegacyStub = mediaSessionLegacyStub;
        this.sessionToken = new SessionToken(Process.myUid(), 1005001300, 4, playbackService.getPackageName(), mediaSessionStub, bundle, (MediaSession.Token) ((MediaSessionCompat$MediaSessionImplApi29) mediaSessionLegacyStub.sessionCompat.applicationContext).mToken.mInner);
        Player.Commands commands = MediaSession$ConnectionResult.DEFAULT_PLAYER_COMMANDS;
        SessionCommands sessionCommands = mediaLibraryService$MediaLibrarySession != null ? MediaSession$ConnectionResult.DEFAULT_SESSION_AND_LIBRARY_COMMANDS : MediaSession$ConnectionResult.DEFAULT_SESSION_COMMANDS;
        PlayerWrapper playerWrapper = new PlayerWrapper(3, sessionPlayer);
        playerWrapper.customLayout = immutableList;
        playerWrapper.mediaButtonPreferences = regularImmutableList;
        playerWrapper.availableSessionCommands = sessionCommands;
        playerWrapper.availablePlayerCommands = commands;
        playerWrapper.legacyExtras = bundle2;
        this.playerWrapper = playerWrapper;
        Util.postOrRun(handler, new MediaLibrary$$ExternalSyntheticLambda5(this, 18, playerWrapper));
        this.sessionPositionUpdateDelayMs = 3000L;
        this.periodicSessionPositionInfoUpdateRunnable = new MediaSessionImpl$$ExternalSyntheticLambda0(this, 2);
        Util.postOrRun(handler, new MediaSessionImpl$$ExternalSyntheticLambda0(this, 3));
        this.instance = mediaLibraryService$MediaLibrarySession;
        this.callback = requestService;
        this.libraryErrorReplicationMode = 1;
        this.parentIdToSubscribedControllers = new HashMultimap();
        this.controllerToSubscribedParentIds = new HashMultimap();
    }

    public static boolean isSystemUiController(MediaSession$ControllerInfo mediaSession$ControllerInfo) {
        return mediaSession$ControllerInfo != null && mediaSession$ControllerInfo.libraryVersion == 0 && Objects.equals(mediaSession$ControllerInfo.remoteUserInfo.mImpl.mPackageName, "com.android.systemui");
    }

    public static Object tryGetFutureResult(Future future) {
        Log.checkState(future.isDone());
        try {
            return future.get();
        } catch (InterruptedException | CancellationException | ExecutionException e) {
            Log.w("MediaSessionImpl", "Library operation failed", e);
            return null;
        }
    }

    public static void verifyResultItems(int i, LibraryResult libraryResult) {
        if (libraryResult.resultCode == 0) {
            ImmutableList immutableList = (ImmutableList) libraryResult.value;
            immutableList.getClass();
            if (immutableList.size() <= i) {
                return;
            }
            throw new IllegalStateException("Invalid size=" + immutableList.size() + ", pageSize=" + i);
        }
    }

    public final boolean applyMediaButtonKeyEvent(KeyEvent keyEvent, boolean z) {
        MediaSessionImpl$$ExternalSyntheticLambda5 mediaSessionImpl$$ExternalSyntheticLambda5;
        MediaSession$ControllerInfo mediaNotificationControllerInfo = this.instance$1.impl.getMediaNotificationControllerInfo();
        mediaNotificationControllerInfo.getClass();
        int keyCode = keyEvent.getKeyCode();
        if ((keyCode == 85 || keyCode == 79) && z) {
            keyCode = 87;
        }
        if (keyCode == 126) {
            mediaSessionImpl$$ExternalSyntheticLambda5 = new MediaSessionImpl$$ExternalSyntheticLambda5(this, mediaNotificationControllerInfo, 7);
        } else if (keyCode != 127) {
            if (keyCode != 272) {
                if (keyCode != 273) {
                    switch (keyCode) {
                        case 85:
                            if (!this.playerWrapper.getPlayWhenReady()) {
                                mediaSessionImpl$$ExternalSyntheticLambda5 = new MediaSessionImpl$$ExternalSyntheticLambda5(this, mediaNotificationControllerInfo, 6);
                                break;
                            } else {
                                mediaSessionImpl$$ExternalSyntheticLambda5 = new MediaSessionImpl$$ExternalSyntheticLambda5(this, mediaNotificationControllerInfo, 0);
                                break;
                            }
                        case 86:
                            mediaSessionImpl$$ExternalSyntheticLambda5 = new MediaSessionImpl$$ExternalSyntheticLambda5(this, mediaNotificationControllerInfo, 5);
                            break;
                        case 87:
                            break;
                        case 88:
                            break;
                        case 89:
                            mediaSessionImpl$$ExternalSyntheticLambda5 = new MediaSessionImpl$$ExternalSyntheticLambda5(this, mediaNotificationControllerInfo, 4);
                            break;
                        case 90:
                            mediaSessionImpl$$ExternalSyntheticLambda5 = new MediaSessionImpl$$ExternalSyntheticLambda5(this, mediaNotificationControllerInfo, 3);
                            break;
                        default:
                            return false;
                    }
                }
                mediaSessionImpl$$ExternalSyntheticLambda5 = new MediaSessionImpl$$ExternalSyntheticLambda5(this, mediaNotificationControllerInfo, 2);
            }
            mediaSessionImpl$$ExternalSyntheticLambda5 = new MediaSessionImpl$$ExternalSyntheticLambda5(this, mediaNotificationControllerInfo, 9);
        } else {
            mediaSessionImpl$$ExternalSyntheticLambda5 = new MediaSessionImpl$$ExternalSyntheticLambda5(this, mediaNotificationControllerInfo, 8);
        }
        Util.postOrRun(this.applicationHandler, new Util$$ExternalSyntheticLambda3(this, mediaSessionImpl$$ExternalSyntheticLambda5, mediaNotificationControllerInfo, 11));
        return true;
    }

    public final void dispatchRemoteControllerTaskWithoutReturn(MediaSessionImpl$RemoteControllerTask mediaSessionImpl$RemoteControllerTask) {
        ImmutableList connectedControllers = this.sessionStub.connectedControllersManager.getConnectedControllers();
        for (int i = 0; i < connectedControllers.size(); i++) {
            dispatchRemoteControllerTaskWithoutReturn((MediaSession$ControllerInfo) connectedControllers.get(i), mediaSessionImpl$RemoteControllerTask);
        }
        try {
            mediaSessionImpl$RemoteControllerTask.run(this.sessionLegacyStub.controllerLegacyCbForBroadcast, 0);
        } catch (RemoteException e) {
            Log.e("MediaSessionImpl", "Exception in using media1 API", e);
        }
        MediaLibraryServiceLegacyStub legacyBrowserService = getLegacyBrowserService();
        if (legacyBrowserService != null) {
            try {
                mediaSessionImpl$RemoteControllerTask.run(legacyBrowserService.browserLegacyCbForBroadcast, 0);
            } catch (RemoteException e2) {
                Log.e("MediaSessionImpl", "Exception in using media1 API", e2);
            }
        }
    }

    public final Handler getApplicationHandler() {
        return this.applicationHandler;
    }

    public final ArrayList getConnectedControllers() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.sessionStub.getConnectedControllersManager().getConnectedControllers());
        boolean z = this.isMediaNotificationControllerConnected;
        MediaSessionLegacyStub mediaSessionLegacyStub = this.sessionLegacyStub;
        if (z) {
            ImmutableList connectedControllers = mediaSessionLegacyStub.getConnectedControllersManager().getConnectedControllers();
            for (int i = 0; i < connectedControllers.size(); i++) {
                MediaSession$ControllerInfo mediaSession$ControllerInfo = (MediaSession$ControllerInfo) connectedControllers.get(i);
                if (!isSystemUiController(mediaSession$ControllerInfo)) {
                    arrayList.add(mediaSession$ControllerInfo);
                }
            }
        } else {
            arrayList.addAll(mediaSessionLegacyStub.getConnectedControllersManager().getConnectedControllers());
        }
        MediaLibraryServiceLegacyStub legacyBrowserService = getLegacyBrowserService();
        if (legacyBrowserService != null) {
            arrayList.addAll(legacyBrowserService.connectedControllersManager.getConnectedControllers());
        }
        return arrayList;
    }

    public final MediaLibraryServiceLegacyStub getLegacyBrowserService() {
        MediaLibraryServiceLegacyStub mediaLibraryServiceLegacyStub;
        synchronized (this.lock) {
            mediaLibraryServiceLegacyStub = this.browserServiceLegacyStub;
        }
        return mediaLibraryServiceLegacyStub;
    }

    public final MediaSession$ControllerInfo getMediaNotificationControllerInfo() {
        ImmutableList connectedControllers = this.sessionStub.getConnectedControllersManager().getConnectedControllers();
        for (int i = 0; i < connectedControllers.size(); i++) {
            MediaSession$ControllerInfo mediaSession$ControllerInfo = (MediaSession$ControllerInfo) connectedControllers.get(i);
            if (isMediaNotificationController(mediaSession$ControllerInfo)) {
                return mediaSession$ControllerInfo;
            }
        }
        return null;
    }

    public final MediaSession$ControllerInfo getSystemUiControllerInfo() {
        ImmutableList connectedControllers = this.sessionLegacyStub.getConnectedControllersManager().getConnectedControllers();
        for (int i = 0; i < connectedControllers.size(); i++) {
            MediaSession$ControllerInfo mediaSession$ControllerInfo = (MediaSession$ControllerInfo) connectedControllers.get(i);
            if (isSystemUiController(mediaSession$ControllerInfo)) {
                return mediaSession$ControllerInfo;
            }
        }
        return null;
    }

    public final void handleAvailablePlayerCommandsChanged(Player.Commands commands) {
        this.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(false, false);
        dispatchRemoteControllerTaskWithoutReturn(new MediaSessionImpl$$ExternalSyntheticLambda16(commands));
        try {
            MediaSessionLegacyStub.ControllerLegacyCbForBroadcast controllerLegacyCbForBroadcast = this.sessionLegacyStub.controllerLegacyCbForBroadcast;
            DeviceInfo deviceInfo = this.playerInfo.deviceInfo;
            controllerLegacyCbForBroadcast.onDeviceInfoChanged();
        } catch (RemoteException e) {
            Log.e("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final void handleMediaControllerPlayRequest(MediaSession$ControllerInfo mediaSession$ControllerInfo, boolean z) {
        if (onPlayRequested()) {
            boolean z2 = this.playerWrapper.isCommandAvailable(16) && this.playerWrapper.getCurrentMediaItem() != null;
            boolean z3 = this.playerWrapper.isCommandAvailable(31) || this.playerWrapper.isCommandAvailable(20);
            MediaSession$ControllerInfo resolveControllerInfoForCallback = resolveControllerInfoForCallback(mediaSession$ControllerInfo);
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            Log.checkState(!false);
            sparseBooleanArray.append(1, true);
            Log.checkState(!false);
            Player.Commands commands = new Player.Commands(new FlagSet(sparseBooleanArray));
            if (!z2 && z3) {
                ListenableFuture onPlaybackResumption = this.callback$1.onPlaybackResumption(this.instance$1, resolveControllerInfoForCallback);
                onPlaybackResumption.addListener(new zzi(onPlaybackResumption, 1, new zzr(this, resolveControllerInfoForCallback, z, commands)), new MediaSessionImpl$$ExternalSyntheticLambda18(this, 0));
            } else {
                if (!z2) {
                    Log.w("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                }
                Util.handlePlayButtonAction(this.playerWrapper);
                if (z) {
                    onPlayerInteractionFinishedOnHandler(resolveControllerInfoForCallback);
                }
            }
        }
    }

    public final boolean isConnected(MediaSession$ControllerInfo mediaSession$ControllerInfo) {
        if (this.sessionStub.connectedControllersManager.isConnected(mediaSession$ControllerInfo) || this.sessionLegacyStub.connectedControllersManager.isConnected(mediaSession$ControllerInfo)) {
            return true;
        }
        MediaLibraryServiceLegacyStub legacyBrowserService = getLegacyBrowserService();
        return legacyBrowserService != null && legacyBrowserService.connectedControllersManager.isConnected(mediaSession$ControllerInfo);
    }

    public final boolean isMediaNotificationController(MediaSession$ControllerInfo mediaSession$ControllerInfo) {
        return Objects.equals(mediaSession$ControllerInfo.remoteUserInfo.mImpl.mPackageName, this.context.getPackageName()) && mediaSession$ControllerInfo.libraryVersion != 0 && new Bundle(mediaSession$ControllerInfo.connectionHints).getBoolean("androidx.media3.session.MediaNotificationManager", false);
    }

    public final boolean isReleased() {
        boolean z;
        synchronized (this.lock) {
            z = this.closed;
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void maybeUpdateLegacyErrorState(MediaSession$ControllerInfo mediaSession$ControllerInfo, LibraryResult libraryResult) {
        int i = this.libraryErrorReplicationMode;
        if (i == 0 || mediaSession$ControllerInfo.libraryVersion != 0) {
            return;
        }
        PlayerWrapper playerWrapper = this.playerWrapper;
        int i2 = libraryResult.resultCode;
        MediaSessionLegacyStub mediaSessionLegacyStub = this.sessionLegacyStub;
        if (i2 == -102 || i2 == -105) {
            int convertToLegacyErrorCode = LegacyConversions.convertToLegacyErrorCode(i2);
            zacv zacvVar = playerWrapper.legacyError;
            if (zacvVar == null || zacvVar.zac != convertToLegacyErrorCode) {
                SessionError sessionError = libraryResult.sessionError;
                String str = sessionError != null ? sessionError.message : "no error message provided";
                Bundle bundle = Bundle.EMPTY;
                MediaLibraryService$LibraryParams mediaLibraryService$LibraryParams = libraryResult.params;
                if (mediaLibraryService$LibraryParams != null) {
                    Bundle bundle2 = mediaLibraryService$LibraryParams.extras;
                    if (bundle2.containsKey("android.media.extras.ERROR_RESOLUTION_ACTION_INTENT")) {
                        bundle = bundle2;
                        boolean z = i == 1;
                        zacv zacvVar2 = new zacv();
                        zacvVar2.zab = z;
                        zacvVar2.zac = convertToLegacyErrorCode;
                        zacvVar2.zaa$1 = str;
                        if (bundle == null) {
                            bundle = Bundle.EMPTY;
                        }
                        zacvVar2.zaa = bundle;
                        playerWrapper.legacyError = zacvVar2;
                        mediaSessionLegacyStub.sessionCompat.setPlaybackState(playerWrapper.createPlaybackStateCompat());
                        return;
                    }
                }
                if (sessionError != null) {
                    bundle = sessionError.extras;
                }
                if (i == 1) {
                }
                zacv zacvVar22 = new zacv();
                zacvVar22.zab = z;
                zacvVar22.zac = convertToLegacyErrorCode;
                zacvVar22.zaa$1 = str;
                if (bundle == null) {
                }
                zacvVar22.zaa = bundle;
                playerWrapper.legacyError = zacvVar22;
                mediaSessionLegacyStub.sessionCompat.setPlaybackState(playerWrapper.createPlaybackStateCompat());
                return;
            }
        }
        if (i2 == 0) {
            PlayerWrapper playerWrapper2 = this.playerWrapper;
            if (playerWrapper2.legacyError != null) {
                playerWrapper2.legacyError = null;
                mediaSessionLegacyStub.sessionCompat.setPlaybackState(playerWrapper2.createPlaybackStateCompat());
            }
        }
    }

    public final ImmediateFuture onAddMediaItemsOnHandler(MediaSession$ControllerInfo mediaSession$ControllerInfo, RegularImmutableList mediaItems) {
        MediaSession$ControllerInfo controller = resolveControllerInfoForCallback(mediaSession$ControllerInfo);
        this.callback$1.getClass();
        MediaLibraryService$MediaLibrarySession session = this.instance$1;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(mediaItems, "mediaItems");
        PlayerController player = App.getPlayer();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mediaItems, 10));
        ImmutableList.Itr listIterator = mediaItems.listIterator(0);
        while (listIterator.hasNext()) {
            arrayList.add(((MediaItem) listIterator.next()).mediaId);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            String str = (String) next;
            MediaLibrary library = App.getLibrary();
            Intrinsics.checkNotNull(str);
            if (library.track(str) != null) {
                arrayList2.add(next);
            }
        }
        return new ImmediateFuture(player.items.items(arrayList2));
    }

    public final MediaSession$ConnectionResult onConnectOnHandler(MediaSession$ControllerInfo mediaSession$ControllerInfo) {
        int i = 1;
        if (this.isMediaNotificationControllerConnected && isSystemUiController(mediaSession$ControllerInfo)) {
            SessionCommands sessionCommands = MediaSession$ConnectionResult.DEFAULT_SESSION_COMMANDS;
            SessionCommands sessionCommands2 = this.playerWrapper.availableSessionCommands;
            sessionCommands2.getClass();
            Player.Commands commands = this.playerWrapper.availablePlayerCommands;
            commands.getClass();
            ImmutableList immutableList = this.playerWrapper.customLayout;
            ImmutableList copyOf = immutableList == null ? null : ImmutableList.copyOf((Collection) immutableList);
            RegularImmutableList regularImmutableList = this.playerWrapper.mediaButtonPreferences;
            return new MediaSession$ConnectionResult(sessionCommands2, commands, copyOf, regularImmutableList != null ? ImmutableList.copyOf((Collection) regularImmutableList) : null);
        }
        this.callback$1.getClass();
        MediaLibraryService$MediaLibrarySession session = this.instance$1;
        Intrinsics.checkNotNullParameter(session, "session");
        MediaLibrarySessionImpl mediaLibrarySessionImpl = session.impl;
        mediaLibrarySessionImpl.getClass();
        MediaSessionManager.RemoteUserInfo remoteUserInfo = mediaSession$ControllerInfo.remoteUserInfo;
        int i2 = mediaSession$ControllerInfo.libraryVersion;
        if ((i2 == 0 && (remoteUserInfo.mImpl.mPackageName.equals("com.android.car.media") || remoteUserInfo.mImpl.mPackageName.equals("com.android.car.carlauncher"))) || (i2 == 0 && remoteUserInfo.mImpl.mPackageName.equals("com.google.android.projection.gearhead"))) {
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = AudioSessionManager.currentRouteName$delegate;
            AudioSessionManager.refreshCarConnection();
        }
        SessionCommands sessionCommands3 = MediaSession$ConnectionResult.DEFAULT_SESSION_AND_LIBRARY_COMMANDS;
        sessionCommands3.getClass();
        HashSet hashSet = new HashSet(sessionCommands3.commands);
        for (SessionCommand sessionCommand : NowPlayingCenter.customCommands) {
            sessionCommand.getClass();
            hashSet.add(sessionCommand);
        }
        Player.Commands commands2 = MediaSession$ConnectionResult.DEFAULT_PLAYER_COMMANDS;
        SessionCommands sessionCommands4 = new SessionCommands(hashSet);
        SessionCommand sessionCommand2 = NowPlayingCenter.shuffleCommand;
        ImmutableList copyOf2 = ImmutableList.copyOf((Collection) NowPlayingCenter.buttons(App.getSettings()));
        MediaSession$ConnectionResult mediaSession$ConnectionResult = new MediaSession$ConnectionResult(sessionCommands4, commands2, copyOf2, null);
        if (isMediaNotificationController(mediaSession$ControllerInfo)) {
            this.isMediaNotificationControllerConnected = true;
            PlayerWrapper playerWrapper = this.playerWrapper;
            if (copyOf2 == null) {
                copyOf2 = mediaLibrarySessionImpl.customLayout;
            }
            playerWrapper.customLayout = copyOf2;
            playerWrapper.mediaButtonPreferences = mediaLibrarySessionImpl.mediaButtonPreferences;
            boolean z = playerWrapper.availablePlayerCommands.contains(17) != commands2.contains(17);
            PlayerWrapper playerWrapper2 = this.playerWrapper;
            playerWrapper2.availableSessionCommands = sessionCommands4;
            playerWrapper2.availablePlayerCommands = commands2;
            MediaSessionLegacyStub mediaSessionLegacyStub = this.sessionLegacyStub;
            if (z) {
                Util.postOrRun(mediaSessionLegacyStub.sessionImpl.applicationHandler, new MediaSessionLegacyStub$$ExternalSyntheticLambda21(mediaSessionLegacyStub, playerWrapper2, i));
            } else {
                mediaSessionLegacyStub.updateLegacySessionPlaybackState(playerWrapper2);
            }
        }
        return mediaSession$ConnectionResult;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final ImmediateFuture onCustomCommandOnHandler(MediaSession$ControllerInfo mediaSession$ControllerInfo, SessionCommand sessionCommand, Bundle args) {
        MediaSession$ControllerInfo controller = resolveControllerInfoForCallback(mediaSession$ControllerInfo);
        this.callback$1.getClass();
        MediaLibraryService$MediaLibrarySession session = this.instance$1;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(args, "args");
        PlayerController player = App.getPlayer();
        String str = sessionCommand.customAction;
        int hashCode = str.hashCode();
        AppSettings appSettings = player.settings;
        switch (hashCode) {
            case -1920890499:
                if (str.equals("com.sonora.player.SKIP_FORWARD")) {
                    double seekStepSeconds = appSettings.getSeekStepSeconds();
                    if (player.getCurrentTrack() != null) {
                        player.seek(player.filePosition() + seekStepSeconds);
                    }
                    return new ImmediateFuture(new SessionResult(0));
                }
                break;
            case -719200703:
                if (str.equals("com.sonora.player.SHUFFLE")) {
                    appSettings.setShuffleMode((ShuffleMode) ShuffleMode.$ENTRIES.get((appSettings.getShuffleMode().rawValue + 1) % 3));
                    return new ImmediateFuture(new SessionResult(0));
                }
                break;
            case -479706865:
                if (str.equals("com.sonora.player.SKIP_BACK")) {
                    double d = -appSettings.getSeekStepSeconds();
                    if (player.getCurrentTrack() != null) {
                        player.seek(player.filePosition() + d);
                    }
                    return new ImmediateFuture(new SessionResult(0));
                }
                break;
            case 915081523:
                if (str.equals("com.sonora.player.REPEAT")) {
                    appSettings.setRepeatMode((RepeatMode) RepeatMode.$ENTRIES.get((appSettings.getRepeatMode().rawValue + 1) % 4));
                    return new ImmediateFuture(new SessionResult(0));
                }
                break;
        }
        return new ImmediateFuture(new SessionResult(-6));
    }

    public final ListenableFuture onGetChildrenOnHandler(MediaSession$ControllerInfo mediaSession$ControllerInfo, String parentId, int i, int i2, MediaLibraryService$LibraryParams mediaLibraryService$LibraryParams) {
        ImmediateFuture immediateFuture;
        List children;
        MediaSession$ControllerInfo mediaSession$ControllerInfo2;
        int i3 = 1;
        boolean equals = Objects.equals(parentId, "androidx.media3.session.recent.root");
        MediaLibraryService$MediaLibrarySession session = this.instance;
        RequestService requestService = this.callback;
        if (!equals) {
            MediaSession$ControllerInfo browser = resolveControllerInfoForCallback(mediaSession$ControllerInfo);
            requestService.getClass();
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(browser, "browser");
            Intrinsics.checkNotNullParameter(parentId, "parentId");
            AutoLibrary autoLibrary = ((PlaybackService) requestService.systemCallbacks).auto;
            if (autoLibrary == null || (children = autoLibrary.children(parentId)) == null) {
                immediateFuture = new ImmediateFuture(LibraryResult.ofError(-3));
            } else {
                long j = i2;
                int coerceIn = (int) Collections.coerceIn(i * j, 0L, children.size());
                long j2 = coerceIn;
                immediateFuture = new ImmediateFuture(LibraryResult.ofItemList(children.subList(coerceIn, (int) Collections.coerceIn(j2 + j, j2, children.size())), mediaLibraryService$LibraryParams));
            }
            ImmediateFuture immediateFuture2 = immediateFuture;
            immediateFuture2.addListener(new MediaLibrarySessionImpl$$ExternalSyntheticLambda0(this, immediateFuture2, mediaSession$ControllerInfo, i2, 0), new MediaSessionImpl$$ExternalSyntheticLambda18(this, i3));
            return immediateFuture2;
        }
        if (this.sessionLegacyStub.broadcastReceiverComponentName == null) {
            return new ImmediateFuture(LibraryResult.ofError(-6));
        }
        if (this.playerWrapper.getPlaybackState() == 1) {
            SettableFuture settableFuture = new SettableFuture();
            if (this.isMediaNotificationControllerConnected) {
                mediaSession$ControllerInfo2 = getMediaNotificationControllerInfo();
                mediaSession$ControllerInfo2.getClass();
            } else {
                mediaSession$ControllerInfo2 = mediaSession$ControllerInfo;
            }
            ListenableFuture onPlaybackResumption = requestService.onPlaybackResumption(session, mediaSession$ControllerInfo2);
            onPlaybackResumption.addListener(new zzi(onPlaybackResumption, i3, new RealStrongMemoryCache(settableFuture, 15, mediaLibraryService$LibraryParams)), DirectExecutor.INSTANCE);
            return settableFuture;
        }
        MediaItem.ClippingConfiguration.Builder builder = new MediaItem.ClippingConfiguration.Builder();
        ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
        RegularImmutableList regularImmutableList = RegularImmutableList.EMPTY;
        java.util.Collections.emptyList();
        RegularImmutableList regularImmutableList2 = RegularImmutableList.EMPTY;
        MediaItem.LiveConfiguration.Builder builder2 = new MediaItem.LiveConfiguration.Builder();
        MediaItem.RequestMetadata requestMetadata = MediaItem.RequestMetadata.EMPTY;
        MediaMetadata.Builder builder3 = new MediaMetadata.Builder();
        builder3.isBrowsable = Boolean.FALSE;
        builder3.isPlayable = Boolean.TRUE;
        return new ImmediateFuture(LibraryResult.ofItemList(ImmutableList.of((Object) new MediaItem("androidx.media3.session.recent.item", new MediaItem.ClippingProperties(builder), null, new MediaItem.LiveConfiguration(builder2), new MediaMetadata(builder3), requestMetadata)), mediaLibraryService$LibraryParams));
    }

    public final ImmediateFuture onGetLibraryRootOnHandler(MediaSession$ControllerInfo mediaSession$ControllerInfo, MediaLibraryService$LibraryParams mediaLibraryService$LibraryParams) {
        if (mediaLibraryService$LibraryParams == null || !mediaLibraryService$LibraryParams.isRecent || !isSystemUiController(mediaSession$ControllerInfo)) {
            MediaSession$ControllerInfo browser = resolveControllerInfoForCallback(mediaSession$ControllerInfo);
            RequestService requestService = this.callback;
            requestService.getClass();
            MediaLibraryService$MediaLibrarySession session = this.instance;
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(browser, "browser");
            if (((PlaybackService) requestService.systemCallbacks).auto == null) {
                return new ImmediateFuture(LibraryResult.ofError(-6));
            }
            MediaItem folder = AutoLibrary.folder("sonora.root", "Sonora", null, null, 20);
            LibraryResult.verifyMediaItem(folder);
            return new ImmediateFuture(new LibraryResult(0, SystemClock.elapsedRealtime(), mediaLibraryService$LibraryParams, null, folder, 2));
        }
        if (this.sessionLegacyStub.broadcastReceiverComponentName == null) {
            return new ImmediateFuture(LibraryResult.ofError(-6));
        }
        MediaItem.ClippingConfiguration.Builder builder = new MediaItem.ClippingConfiguration.Builder();
        ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
        RegularImmutableList regularImmutableList = RegularImmutableList.EMPTY;
        java.util.Collections.emptyList();
        RegularImmutableList regularImmutableList2 = RegularImmutableList.EMPTY;
        MediaItem.LiveConfiguration.Builder builder2 = new MediaItem.LiveConfiguration.Builder();
        MediaItem.RequestMetadata requestMetadata = MediaItem.RequestMetadata.EMPTY;
        MediaMetadata.Builder builder3 = new MediaMetadata.Builder();
        builder3.isBrowsable = Boolean.TRUE;
        builder3.isPlayable = Boolean.FALSE;
        MediaItem mediaItem = new MediaItem("androidx.media3.session.recent.root", new MediaItem.ClippingProperties(builder), null, new MediaItem.LiveConfiguration(builder2), new MediaMetadata(builder3), requestMetadata);
        LibraryResult.verifyMediaItem(mediaItem);
        return new ImmediateFuture(new LibraryResult(0, SystemClock.elapsedRealtime(), mediaLibraryService$LibraryParams, null, mediaItem, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onMediaButtonEvent(MediaSession$ControllerInfo mediaSession$ControllerInfo, Intent intent) {
        boolean z;
        Bundle extras = intent.getExtras();
        Util$$ExternalSyntheticLambda3 util$$ExternalSyntheticLambda3 = null;
        KeyEvent keyEvent = (extras == null || !extras.containsKey("android.intent.extra.KEY_EVENT")) ? null : (KeyEvent) extras.getParcelable("android.intent.extra.KEY_EVENT");
        ComponentName component = intent.getComponent();
        if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON")) {
            PlaybackService playbackService = this.context;
            if ((component == null || Objects.equals(component.getPackageName(), playbackService.getPackageName())) && keyEvent != null && keyEvent.getAction() == 0) {
                verifyApplicationThread();
                this.callback$1.getClass();
                int keyCode = keyEvent.getKeyCode();
                boolean hasSystemFeature = playbackService.getPackageManager().hasSystemFeature("android.software.leanback");
                int i = mediaSession$ControllerInfo.libraryVersion;
                MediaSessionImpl$MediaPlayPauseKeyHandler mediaSessionImpl$MediaPlayPauseKeyHandler = this.mediaPlayPauseKeyHandler;
                if (keyCode != 79 && keyCode != 85) {
                    Util$$ExternalSyntheticLambda3 util$$ExternalSyntheticLambda32 = mediaSessionImpl$MediaPlayPauseKeyHandler.playPauseTask;
                    if (util$$ExternalSyntheticLambda32 != null) {
                        mediaSessionImpl$MediaPlayPauseKeyHandler.removeCallbacks(util$$ExternalSyntheticLambda32);
                        Util$$ExternalSyntheticLambda3 util$$ExternalSyntheticLambda33 = mediaSessionImpl$MediaPlayPauseKeyHandler.playPauseTask;
                        mediaSessionImpl$MediaPlayPauseKeyHandler.playPauseTask = null;
                        util$$ExternalSyntheticLambda3 = util$$ExternalSyntheticLambda33;
                    }
                    if (util$$ExternalSyntheticLambda3 != null) {
                        Util.postOrRun(mediaSessionImpl$MediaPlayPauseKeyHandler, util$$ExternalSyntheticLambda3);
                    }
                } else {
                    if (!hasSystemFeature && i == 0 && keyEvent.getRepeatCount() == 0) {
                        Util$$ExternalSyntheticLambda3 util$$ExternalSyntheticLambda34 = mediaSessionImpl$MediaPlayPauseKeyHandler.playPauseTask;
                        if (util$$ExternalSyntheticLambda34 == null) {
                            Util$$ExternalSyntheticLambda3 util$$ExternalSyntheticLambda35 = new Util$$ExternalSyntheticLambda3(mediaSessionImpl$MediaPlayPauseKeyHandler, mediaSession$ControllerInfo, keyEvent, 12);
                            mediaSessionImpl$MediaPlayPauseKeyHandler.playPauseTask = util$$ExternalSyntheticLambda35;
                            mediaSessionImpl$MediaPlayPauseKeyHandler.postDelayed(util$$ExternalSyntheticLambda35, ViewConfiguration.getDoubleTapTimeout());
                            return true;
                        }
                        if (util$$ExternalSyntheticLambda34 != null) {
                            mediaSessionImpl$MediaPlayPauseKeyHandler.removeCallbacks(util$$ExternalSyntheticLambda34);
                            mediaSessionImpl$MediaPlayPauseKeyHandler.playPauseTask = null;
                        }
                        z = true;
                        if (!this.isMediaNotificationControllerConnected) {
                            return applyMediaButtonKeyEvent(keyEvent, z);
                        }
                        MediaSessionLegacyStub mediaSessionLegacyStub = this.sessionLegacyStub;
                        if ((keyCode == 85 || keyCode == 79) && z) {
                            mediaSessionLegacyStub.onSkipToNext();
                            return true;
                        }
                        if (i == 0) {
                            return false;
                        }
                        ((MediaControllerCompat$MediaControllerImplApi29) ((ConnectionPool) mediaSessionLegacyStub.sessionCompat.defaults).delegate).mControllerFwk.dispatchMediaButtonEvent(keyEvent);
                        return true;
                    }
                    Util$$ExternalSyntheticLambda3 util$$ExternalSyntheticLambda36 = mediaSessionImpl$MediaPlayPauseKeyHandler.playPauseTask;
                    if (util$$ExternalSyntheticLambda36 != null) {
                        mediaSessionImpl$MediaPlayPauseKeyHandler.removeCallbacks(util$$ExternalSyntheticLambda36);
                        Util$$ExternalSyntheticLambda3 util$$ExternalSyntheticLambda37 = mediaSessionImpl$MediaPlayPauseKeyHandler.playPauseTask;
                        mediaSessionImpl$MediaPlayPauseKeyHandler.playPauseTask = null;
                        util$$ExternalSyntheticLambda3 = util$$ExternalSyntheticLambda37;
                    }
                    if (util$$ExternalSyntheticLambda3 != null) {
                        Util.postOrRun(mediaSessionImpl$MediaPlayPauseKeyHandler, util$$ExternalSyntheticLambda3);
                    }
                }
                z = false;
                if (!this.isMediaNotificationControllerConnected) {
                }
            }
        }
        return false;
    }

    public final boolean onPlayRequested() {
        int i;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            SettableFuture settableFuture = new SettableFuture();
            this.mainHandler.post(new MediaLibrary$$ExternalSyntheticLambda5(this, 19, settableFuture));
            try {
                return ((Boolean) settableFuture.get()).booleanValue();
            } catch (InterruptedException | ExecutionException e) {
                throw new IllegalStateException(e);
            }
        }
        ViewModelProvider viewModelProvider = this.mediaSessionListener;
        if (viewModelProvider == null || (i = Util.SDK_INT) < 31 || i >= 33) {
            return true;
        }
        PlaybackService playbackService = (PlaybackService) viewModelProvider.impl;
        if (playbackService.getMediaNotificationManager().startedInForeground) {
            return true;
        }
        return playbackService.onUpdateNotificationInternal(this.instance$1, true);
    }

    public final void onPlayerInteractionFinishedOnHandler(MediaSession$ControllerInfo mediaSession$ControllerInfo) {
        resolveControllerInfoForCallback(mediaSession$ControllerInfo);
        this.callback$1.getClass();
    }

    public final ImmediateFuture onSearchOnHandler(MediaSession$ControllerInfo mediaSession$ControllerInfo) {
        resolveControllerInfoForCallback(mediaSession$ControllerInfo);
        this.callback.getClass();
        ImmediateFuture immediateFuture = new ImmediateFuture(LibraryResult.ofError(-6));
        immediateFuture.addListener(new MediaLibrarySessionImpl$$ExternalSyntheticLambda3(this, immediateFuture, mediaSession$ControllerInfo, 1), new MediaSessionImpl$$ExternalSyntheticLambda18(this, 1));
        return immediateFuture;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0287  */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.google.common.util.concurrent.AbstractFuture, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ListenableFuture onSetMediaItemsOnHandler(MediaSession$ControllerInfo mediaSession$ControllerInfo, RegularImmutableList mediaItems, int i, long j) {
        ImmediateFuture immediateFuture;
        Object obj;
        Object obj2;
        Splitter splitter;
        Splitter splitter2;
        ArrayList arrayList;
        List list;
        MediaSession$ControllerInfo controller = resolveControllerInfoForCallback(mediaSession$ControllerInfo);
        RequestService requestService = this.callback$1;
        requestService.getClass();
        MediaLibraryService$MediaLibrarySession session = this.instance$1;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(mediaItems, "mediaItems");
        PlayerController player = App.getPlayer();
        AutoLibrary autoLibrary = ((PlaybackService) requestService.systemCallbacks).auto;
        int i2 = mediaItems.size;
        MediaItemFactory mediaItemFactory = player.items;
        if (i2 == 1 && autoLibrary != null) {
            MediaItem mediaItem = (MediaItem) mediaItems.get(0);
            String str = mediaItem.requestMetadata.searchQuery;
            String mediaId = mediaItem.mediaId;
            Intrinsics.checkNotNullExpressionValue(mediaId, "mediaId");
            if (mediaId.length() == 0 && str != null && StringsKt.isBlank(str) && !player.getQueue().isEmpty()) {
                return requestService.onPlaybackResumption(session, controller);
            }
            int length = mediaId.length();
            MediaLibrary mediaLibrary = autoLibrary.library;
            if (length > 0) {
                Pair tracksOf = autoLibrary.tracksOf(mediaId);
                if (tracksOf != null) {
                    List list2 = (List) tracksOf.first;
                    String str2 = (String) tracksOf.second;
                    if (!list2.isEmpty()) {
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(((Track) it.next()).id);
                        }
                        splitter2 = new Splitter(0, str2, arrayList2);
                        if (splitter2 != null) {
                            player.pendingQueueSourceName = (String) splitter2.strategy;
                            immediateFuture = new ImmediateFuture(new MediaSession$MediaItemsWithStartPosition(mediaItemFactory.items((List) splitter2.trimmer), splitter2.limit, -9223372036854775807L));
                        }
                    }
                    splitter2 = null;
                    if (splitter2 != null) {
                    }
                } else {
                    Track track = mediaLibrary.track(mediaId);
                    if (track != null) {
                        AutoLibrary.Shown shown = (AutoLibrary.Shown) autoLibrary.shownIn.get(mediaId);
                        if (shown != null) {
                            Pair tracksOf2 = autoLibrary.tracksOf(shown.parentId);
                            if (tracksOf2 == null || (list = (List) tracksOf2.first) == null) {
                                arrayList = null;
                            } else {
                                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                                Iterator it2 = list.iterator();
                                while (it2.hasNext()) {
                                    arrayList.add(((Track) it2.next()).id);
                                }
                            }
                            int indexOf = arrayList != null ? arrayList.indexOf(mediaId) : -1;
                            if (arrayList != null && indexOf >= 0) {
                                splitter2 = new Splitter(indexOf, shown.sourceName, arrayList);
                                if (splitter2 != null) {
                                }
                            }
                        }
                        AlbumGroup album = mediaLibrary.album(track);
                        if (album != null) {
                            List albumTracks = autoLibrary.albumTracks(album);
                            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(albumTracks, 10));
                            Iterator it3 = albumTracks.iterator();
                            while (it3.hasNext()) {
                                arrayList3.add(((Track) it3.next()).id);
                            }
                            int indexOf2 = arrayList3.indexOf(mediaId);
                            if (indexOf2 >= 0) {
                                splitter2 = new Splitter(indexOf2, album.title, arrayList3);
                                if (splitter2 != null) {
                                }
                            }
                        }
                        splitter2 = new Splitter(0, "", Dimension.listOf(mediaId));
                        if (splitter2 != null) {
                        }
                    }
                    splitter2 = null;
                    if (splitter2 != null) {
                    }
                }
            } else {
                if (str != null) {
                    String lowerCase = StringsKt.trim(str).toString().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (lowerCase.length() == 0) {
                        SnapshotStateList snapshotStateList = mediaLibrary.tracks;
                        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(snapshotStateList, 10));
                        ListIterator listIterator = snapshotStateList.listIterator();
                        while (true) {
                            ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
                            if (!itr.hasNext()) {
                                break;
                            }
                            arrayList4.add(((Track) itr.next()).id);
                        }
                        if (!arrayList4.isEmpty()) {
                            splitter2 = new Splitter(0, "All Songs", arrayList4);
                        }
                    } else {
                        ListIterator listIterator2 = mediaLibrary.albums.listIterator();
                        while (true) {
                            ListBuilder.Itr itr2 = (ListBuilder.Itr) listIterator2;
                            if (!itr2.hasNext()) {
                                obj = null;
                                break;
                            }
                            obj = itr2.next();
                            String lowerCase2 = ((AlbumGroup) obj).title.toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                            if (lowerCase2.equals(lowerCase)) {
                                break;
                            }
                        }
                        AlbumGroup albumGroup = (AlbumGroup) obj;
                        if (albumGroup != null) {
                            List albumTracks2 = autoLibrary.albumTracks(albumGroup);
                            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(albumTracks2, 10));
                            Iterator it4 = albumTracks2.iterator();
                            while (it4.hasNext()) {
                                arrayList5.add(((Track) it4.next()).id);
                            }
                            if (!arrayList5.isEmpty()) {
                                splitter = new Splitter(0, albumGroup.title, arrayList5);
                                splitter2 = splitter;
                            }
                        }
                        ListIterator listIterator3 = mediaLibrary.artists.listIterator();
                        while (true) {
                            ListBuilder.Itr itr3 = (ListBuilder.Itr) listIterator3;
                            if (!itr3.hasNext()) {
                                obj2 = null;
                                break;
                            }
                            obj2 = itr3.next();
                            String lowerCase3 = ((ArtistGroup) obj2).name.toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                            if (lowerCase3.equals(lowerCase)) {
                                break;
                            }
                        }
                        ArtistGroup artistGroup = (ArtistGroup) obj2;
                        if (artistGroup != null) {
                            ArrayList arrayList6 = artistGroup.trackIds;
                            if (!arrayList6.isEmpty()) {
                                splitter2 = new Splitter(0, artistGroup.name, arrayList6);
                            }
                        }
                        String query = StringsKt.trim(str).toString();
                        Intrinsics.checkNotNullParameter(query, "query");
                        List search = Collections.search(200, query, mediaLibrary._tracks.getReadable$runtime_release().list);
                        ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(search, 10));
                        Iterator it5 = search.iterator();
                        while (it5.hasNext()) {
                            arrayList7.add(((Track) it5.next()).id);
                        }
                        splitter = arrayList7.isEmpty() ? null : new Splitter(0, StringsKt.trim(str).toString(), arrayList7);
                        splitter2 = splitter;
                    }
                    if (splitter2 != null) {
                    }
                }
                splitter2 = null;
                if (splitter2 != null) {
                }
            }
            return immediateFuture;
        }
        ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mediaItems, 10));
        ImmutableList.Itr listIterator4 = mediaItems.listIterator(0);
        while (listIterator4.hasNext()) {
            arrayList8.add(((MediaItem) listIterator4.next()).mediaId);
        }
        ArrayList arrayList9 = new ArrayList();
        Iterator it6 = arrayList8.iterator();
        while (it6.hasNext()) {
            Object next = it6.next();
            String str3 = (String) next;
            MediaLibrary library = App.getLibrary();
            Intrinsics.checkNotNull(str3);
            if (library.track(str3) != null) {
                arrayList9.add(next);
            }
        }
        if (arrayList9.isEmpty()) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Nothing playable was asked for");
            ?? immediateFailedFuture = new ImmediateFuture.ImmediateFailedFuture();
            immediateFailedFuture.setException(unsupportedOperationException);
            immediateFuture = immediateFailedFuture;
        } else {
            player.pendingQueueSourceName = null;
            immediateFuture = new ImmediateFuture(new MediaSession$MediaItemsWithStartPosition(mediaItemFactory.items(arrayList9), i != -1 ? Collections.coerceIn(i, 0, arrayList9.size() - 1) : 0, j));
        }
        return immediateFuture;
    }

    public final ImmediateFuture onSetRatingOnHandler(MediaSession$ControllerInfo mediaSession$ControllerInfo, String mediaId, Rating rating) {
        String str;
        MediaSession$ControllerInfo controller = resolveControllerInfoForCallback(mediaSession$ControllerInfo);
        this.callback$1.getClass();
        MediaLibraryService$MediaLibrarySession session = this.instance$1;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        PlayerController player = App.getPlayer();
        Track currentTrack = player.getCurrentTrack();
        if (mediaId.equals(currentTrack != null ? currentTrack.id : null)) {
            int stars = RequestService.stars(rating);
            Track currentTrack2 = player.getCurrentTrack();
            if (currentTrack2 != null && (str = currentTrack2.id) != null) {
                player.library.setRating(str, Collections.coerceIn(stars, 0, 5));
                player.refreshCurrentTrackFromLibrary();
            }
        } else if (App.getLibrary().track(mediaId) != null) {
            App.getLibrary().setRating(mediaId, RequestService.stars(rating));
        }
        return new ImmediateFuture(new SessionResult(0));
    }

    public final SettableFuture onSubscribeOnHandler(MediaSession$ControllerInfo mediaSession$ControllerInfo, String str, MediaLibraryService$LibraryParams mediaLibraryService$LibraryParams) {
        MediaSession$ControllerCb mediaSession$ControllerCb = mediaSession$ControllerInfo.controllerCb;
        mediaSession$ControllerCb.getClass();
        this.controllerToSubscribedParentIds.put(mediaSession$ControllerCb, str);
        this.parentIdToSubscribedControllers.put(str, mediaSession$ControllerInfo);
        MediaSession$ControllerInfo resolveControllerInfoForCallback = resolveControllerInfoForCallback(mediaSession$ControllerInfo);
        RequestService requestService = this.callback;
        MediaLibraryService$MediaLibrarySession mediaLibraryService$MediaLibrarySession = this.instance;
        SettableFuture transformFutureAsync = Util.transformFutureAsync(requestService.onGetItem(mediaLibraryService$MediaLibrarySession, resolveControllerInfoForCallback, str), new MediaSessionLegacyStub$$ExternalSyntheticLambda17(resolveControllerInfoForCallback, mediaLibraryService$MediaLibrarySession, str, mediaLibraryService$LibraryParams));
        transformFutureAsync.addListener(new MediaSessionStub$$ExternalSyntheticLambda3(this, (Object) transformFutureAsync, (Object) mediaSession$ControllerInfo, (Object) str, 6), new MediaSessionImpl$$ExternalSyntheticLambda18(this, 1));
        return transformFutureAsync;
    }

    public final ImmediateFuture onUnsubscribeOnHandler(MediaSession$ControllerInfo mediaSession$ControllerInfo, String str) {
        resolveControllerInfoForCallback(mediaSession$ControllerInfo);
        this.callback.getClass();
        ImmediateFuture immediateFuture = new ImmediateFuture(new LibraryResult(0, SystemClock.elapsedRealtime(), null, null, null, 1));
        immediateFuture.addListener(new Util$$ExternalSyntheticLambda3(this, mediaSession$ControllerInfo, str, 9), new MediaSessionImpl$$ExternalSyntheticLambda18(this, 1));
        return immediateFuture;
    }

    public final void release() {
        String str;
        int i = 0;
        StringBuilder sb = new StringBuilder("Release ");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" [AndroidXMedia3/1.5.1] [");
        sb.append(Util.DEVICE_DEBUG_INFO);
        sb.append("] [");
        HashSet hashSet = MediaLibraryInfo.registeredModules;
        synchronized (MediaLibraryInfo.class) {
            str = MediaLibraryInfo.registeredModulesString;
        }
        sb.append(str);
        sb.append("]");
        Log.i("MediaSessionImpl", sb.toString());
        synchronized (this.lock) {
            try {
                if (this.closed) {
                    return;
                }
                this.closed = true;
                MediaSessionImpl$MediaPlayPauseKeyHandler mediaSessionImpl$MediaPlayPauseKeyHandler = this.mediaPlayPauseKeyHandler;
                Util$$ExternalSyntheticLambda3 util$$ExternalSyntheticLambda3 = mediaSessionImpl$MediaPlayPauseKeyHandler.playPauseTask;
                if (util$$ExternalSyntheticLambda3 != null) {
                    mediaSessionImpl$MediaPlayPauseKeyHandler.removeCallbacks(util$$ExternalSyntheticLambda3);
                    mediaSessionImpl$MediaPlayPauseKeyHandler.playPauseTask = null;
                }
                this.applicationHandler.removeCallbacksAndMessages(null);
                try {
                    Util.postOrRun(this.applicationHandler, new MediaSessionImpl$$ExternalSyntheticLambda0(this, i));
                } catch (Exception e) {
                    Log.w("MediaSessionImpl", "Exception thrown while closing", e);
                }
                MediaSessionLegacyStub mediaSessionLegacyStub = this.sessionLegacyStub;
                mediaSessionLegacyStub.getClass();
                int i2 = Util.SDK_INT;
                MediaLibrarySessionImpl mediaLibrarySessionImpl = mediaSessionLegacyStub.sessionImpl;
                ImageLoader$Builder imageLoader$Builder = mediaSessionLegacyStub.sessionCompat;
                if (i2 < 31) {
                    ComponentName componentName = mediaSessionLegacyStub.broadcastReceiverComponentName;
                    if (componentName == null) {
                        ((MediaSessionCompat$MediaSessionImplApi29) imageLoader$Builder.applicationContext).mSessionFwk.setMediaButtonReceiver(null);
                    } else {
                        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON", mediaLibrarySessionImpl.sessionUri);
                        intent.setComponent(componentName);
                        ((MediaSessionCompat$MediaSessionImplApi29) imageLoader$Builder.applicationContext).mSessionFwk.setMediaButtonReceiver(PendingIntent.getBroadcast(mediaLibrarySessionImpl.context, 0, intent, MediaSessionLegacyStub.PENDING_INTENT_FLAG_MUTABLE));
                    }
                }
                NetworkTypeObserver.Receiver receiver = mediaSessionLegacyStub.runtimeBroadcastReceiver;
                if (receiver != null) {
                    mediaLibrarySessionImpl.context.unregisterReceiver(receiver);
                }
                MediaSessionCompat$MediaSessionImplApi29 mediaSessionCompat$MediaSessionImplApi29 = (MediaSessionCompat$MediaSessionImplApi29) imageLoader$Builder.applicationContext;
                mediaSessionCompat$MediaSessionImplApi29.mExtraControllerCallbacks.kill();
                MediaSession mediaSession = mediaSessionCompat$MediaSessionImplApi29.mSessionFwk;
                mediaSession.setCallback(null);
                mediaSessionCompat$MediaSessionImplApi29.mExtraSession.mMediaSessionImplRef.set(null);
                mediaSession.release();
                MediaSessionStub mediaSessionStub = this.sessionStub;
                Iterator it = mediaSessionStub.connectedControllersManager.getConnectedControllers().iterator();
                while (it.hasNext()) {
                    MediaSession$ControllerCb mediaSession$ControllerCb = ((MediaSession$ControllerInfo) it.next()).controllerCb;
                    if (mediaSession$ControllerCb != null) {
                        try {
                            mediaSession$ControllerCb.onDisconnected();
                        } catch (RemoteException unused) {
                        }
                    }
                }
                Iterator it2 = mediaSessionStub.pendingControllers.iterator();
                while (it2.hasNext()) {
                    MediaSession$ControllerCb mediaSession$ControllerCb2 = ((MediaSession$ControllerInfo) it2.next()).controllerCb;
                    if (mediaSession$ControllerCb2 != null) {
                        try {
                            mediaSession$ControllerCb2.onDisconnected();
                        } catch (RemoteException unused2) {
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final MediaSession$ControllerInfo resolveControllerInfoForCallback(MediaSession$ControllerInfo mediaSession$ControllerInfo) {
        if (!this.isMediaNotificationControllerConnected || !isSystemUiController(mediaSession$ControllerInfo)) {
            return mediaSession$ControllerInfo;
        }
        MediaSession$ControllerInfo mediaNotificationControllerInfo = getMediaNotificationControllerInfo();
        mediaNotificationControllerInfo.getClass();
        return mediaNotificationControllerInfo;
    }

    public final void schedulePeriodicSessionPositionInfoChanges() {
        Handler handler = this.applicationHandler;
        MediaSessionImpl$$ExternalSyntheticLambda0 mediaSessionImpl$$ExternalSyntheticLambda0 = this.periodicSessionPositionInfoUpdateRunnable;
        handler.removeCallbacks(mediaSessionImpl$$ExternalSyntheticLambda0);
        if (this.isPeriodicPositionUpdateEnabled) {
            long j = this.sessionPositionUpdateDelayMs;
            if (j > 0) {
                if (this.playerWrapper.isPlaying() || this.playerWrapper.isLoading()) {
                    handler.postDelayed(mediaSessionImpl$$ExternalSyntheticLambda0, j);
                }
            }
        }
    }

    public final void verifyApplicationThread() {
        if (Looper.myLooper() != this.applicationHandler.getLooper()) {
            throw new IllegalStateException("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
        }
    }

    public final void dispatchRemoteControllerTaskWithoutReturn(MediaSession$ControllerInfo mediaSession$ControllerInfo, MediaSessionImpl$RemoteControllerTask mediaSessionImpl$RemoteControllerTask) {
        int i;
        MediaSessionStub mediaSessionStub = this.sessionStub;
        try {
            NodeChain.Differ sequencedFutureManager = mediaSessionStub.connectedControllersManager.getSequencedFutureManager(mediaSession$ControllerInfo);
            if (sequencedFutureManager != null) {
                i = sequencedFutureManager.obtainNextSequenceNumber();
            } else if (!isConnected(mediaSession$ControllerInfo)) {
                return;
            } else {
                i = 0;
            }
            MediaSession$ControllerCb mediaSession$ControllerCb = mediaSession$ControllerInfo.controllerCb;
            if (mediaSession$ControllerCb != null) {
                mediaSessionImpl$RemoteControllerTask.run(mediaSession$ControllerCb, i);
            }
        } catch (DeadObjectException unused) {
            mediaSessionStub.connectedControllersManager.removeController(mediaSession$ControllerInfo);
        } catch (RemoteException e) {
            Log.w("MediaSessionImpl", "Exception in " + mediaSession$ControllerInfo.toString(), e);
        }
    }
}
