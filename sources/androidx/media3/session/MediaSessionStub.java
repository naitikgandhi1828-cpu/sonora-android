package androidx.media3.session;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.Surface;
import androidx.collection.ArrayMap;
import androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda0;
import androidx.compose.ui.node.NodeChain;
import androidx.core.view.WindowCompat;
import androidx.emoji2.text.MetadataRepo;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.BundleListRetriever;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Rating;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.TrackSelectionOverride;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda10;
import androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda14;
import androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda15;
import androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda17;
import androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda19;
import androidx.media3.session.MediaSessionStub;
import androidx.media3.session.PlayerInfo;
import androidx.media3.session.PlayerInfo.InProcessBinder;
import androidx.media3.session.legacy.MediaSessionManager;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.collect.ImmutableBiMap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableBiMap;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.util.concurrent.DirectExecutor;
import com.google.common.util.concurrent.ImmediateFuture;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.sonora.player.library.MediaLibrary$$ExternalSyntheticLambda5;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes.dex */
public final class MediaSessionStub extends Binder implements IMediaSession {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final MetadataRepo connectedControllersManager;
    public int nextUniqueTrackGroupIdPrefix;
    public final Set pendingControllers;
    public final WeakReference sessionImpl;
    public final MediaSessionManager sessionManager;
    public RegularImmutableBiMap trackGroupIdMap;

    public final class Controller2Cb implements MediaSession$ControllerCb {
        public final int controllerInterfaceVersion;
        public final IMediaController iController;

        public Controller2Cb(IMediaController iMediaController, int i) {
            this.iController = iMediaController;
            this.controllerInterfaceVersion = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != Controller2Cb.class) {
                return false;
            }
            IBinder asBinder = this.iController.asBinder();
            IBinder asBinder2 = ((Controller2Cb) obj).iController.asBinder();
            int i = Util.SDK_INT;
            return Objects.equals(asBinder, asBinder2);
        }

        public final int hashCode() {
            return Objects.hash(this.iController.asBinder());
        }

        @Override // androidx.media3.session.MediaSession$ControllerCb
        public final void onAvailableCommandsChangedFromPlayer(int i, Player.Commands commands) {
            this.iController.onAvailableCommandsChangedFromPlayer(i, commands.toBundle());
        }

        @Override // androidx.media3.session.MediaSession$ControllerCb
        public final void onChildrenChanged(int i, int i2, MediaLibraryService$LibraryParams mediaLibraryService$LibraryParams, String str) {
            this.iController.onChildrenChanged(i, str, i2, mediaLibraryService$LibraryParams == null ? null : mediaLibraryService$LibraryParams.toBundle());
        }

        @Override // androidx.media3.session.MediaSession$ControllerCb
        public final void onDisconnected() {
            this.iController.onDisconnected();
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
        
            if (r2 != 4) goto L26;
         */
        @Override // androidx.media3.session.MediaSession$ControllerCb
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void onLibraryResult(int i, LibraryResult libraryResult) {
            Bundle bundle = new Bundle();
            bundle.putInt(LibraryResult.FIELD_RESULT_CODE, libraryResult.resultCode);
            bundle.putLong(LibraryResult.FIELD_COMPLETION_TIME_MS, libraryResult.completionTimeMs);
            MediaLibraryService$LibraryParams mediaLibraryService$LibraryParams = libraryResult.params;
            if (mediaLibraryService$LibraryParams != null) {
                bundle.putBundle(LibraryResult.FIELD_PARAMS, mediaLibraryService$LibraryParams.toBundle());
            }
            SessionError sessionError = libraryResult.sessionError;
            if (sessionError != null) {
                bundle.putBundle(LibraryResult.FIELD_SESSION_ERROR, sessionError.toBundle());
            }
            String str = LibraryResult.FIELD_VALUE_TYPE;
            int i2 = libraryResult.valueType;
            bundle.putInt(str, i2);
            Object obj = libraryResult.value;
            if (obj != null) {
                if (i2 != 1) {
                    String str2 = LibraryResult.FIELD_VALUE;
                    if (i2 == 2) {
                        bundle.putBundle(str2, ((MediaItem) obj).toBundle(false));
                    } else if (i2 == 3) {
                        ImmutableList immutableList = (ImmutableList) obj;
                        ImmutableList.Builder builder = ImmutableList.builder();
                        for (int i3 = 0; i3 < immutableList.size(); i3++) {
                            builder.add(((MediaItem) immutableList.get(i3)).toBundle(false));
                        }
                        bundle.putBinder(str2, new BundleListRetriever(builder.build()));
                    }
                }
                throw new IllegalStateException();
            }
            this.iController.onLibraryResult(i, bundle);
        }

        @Override // androidx.media3.session.MediaSession$ControllerCb
        public final void onPeriodicSessionPositionInfoChanged(int i, SessionPositionInfo sessionPositionInfo, boolean z, boolean z2, int i2) {
            this.iController.onPeriodicSessionPositionInfoChanged(i, sessionPositionInfo.filterByAvailableCommands(z, z2).toBundle(i2));
        }

        @Override // androidx.media3.session.MediaSession$ControllerCb
        public final void onPlayerInfoChanged(int i, PlayerInfo playerInfo, Player.Commands commands, boolean z, boolean z2) {
            Bundle bundleForRemoteProcess;
            int i2 = this.controllerInterfaceVersion;
            Log.checkState(i2 != 0);
            boolean z3 = z || !commands.contains(17);
            boolean z4 = z2 || !commands.contains(30);
            IMediaController iMediaController = this.iController;
            if (i2 < 2) {
                iMediaController.onPlayerInfoChanged(i, playerInfo.filterByAvailableCommands(commands, z, true).toBundleForRemoteProcess(i2), z3);
                return;
            }
            PlayerInfo filterByAvailableCommands = playerInfo.filterByAvailableCommands(commands, z, z2);
            if (iMediaController instanceof MediaControllerStub) {
                bundleForRemoteProcess = new Bundle();
                bundleForRemoteProcess.putBinder(PlayerInfo.FIELD_IN_PROCESS_BINDER, filterByAvailableCommands.new InProcessBinder());
            } else {
                bundleForRemoteProcess = filterByAvailableCommands.toBundleForRemoteProcess(i2);
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean(PlayerInfo.BundlingExclusions.FIELD_IS_TIMELINE_EXCLUDED, z3);
            bundle.putBoolean(PlayerInfo.BundlingExclusions.FIELD_ARE_CURRENT_TRACKS_EXCLUDED, z4);
            iMediaController.onPlayerInfoChangedWithExclusions(i, bundleForRemoteProcess, bundle);
        }

        @Override // androidx.media3.session.MediaSession$ControllerCb
        public final void onRenderedFirstFrame(int i) {
            this.iController.onRenderedFirstFrame(i);
        }

        @Override // androidx.media3.session.MediaSession$ControllerCb
        public final void onSessionResult(int i, SessionResult sessionResult) {
            this.iController.onSessionResult(i, sessionResult.toBundle());
        }

        @Override // androidx.media3.session.MediaSession$ControllerCb
        public final void setCustomLayout(int i, List list) {
            ImmutableList.Builder builder = ImmutableList.builder();
            for (int i2 = 0; i2 < list.size(); i2++) {
                builder.add(((CommandButton) list.get(i2)).toBundle());
            }
            this.iController.onSetCustomLayout(i, builder.build());
        }
    }

    public interface ControllerPlayerTask {
        void run(PlayerWrapper playerWrapper, MediaSession$ControllerInfo mediaSession$ControllerInfo);
    }

    public interface MediaItemPlayerTask {
        void run(PlayerWrapper playerWrapper, MediaSession$ControllerInfo mediaSession$ControllerInfo, List list);
    }

    public interface SessionTask {
        Object run(MediaLibrarySessionImpl mediaLibrarySessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i);
    }

    public MediaSessionStub(MediaLibrarySessionImpl mediaLibrarySessionImpl) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.sessionImpl = new WeakReference(mediaLibrarySessionImpl);
        this.sessionManager = MediaSessionManager.getSessionManager(mediaLibrarySessionImpl.context);
        this.connectedControllersManager = new MetadataRepo(mediaLibrarySessionImpl);
        this.pendingControllers = Collections.synchronizedSet(new HashSet());
        this.trackGroupIdMap = RegularImmutableBiMap.EMPTY;
    }

    public static ListenableFuture handleSessionTaskWhenReady(MediaLibrarySessionImpl mediaLibrarySessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i, SessionTask sessionTask, Consumer consumer) {
        if (mediaLibrarySessionImpl.isReleased()) {
            return ImmediateFuture.NULL;
        }
        ListenableFuture listenableFuture = (ListenableFuture) sessionTask.run(mediaLibrarySessionImpl, mediaSession$ControllerInfo, i);
        SettableFuture settableFuture = new SettableFuture();
        listenableFuture.addListener(new MediaSessionStub$$ExternalSyntheticLambda3(mediaLibrarySessionImpl, (Object) settableFuture, (Object) consumer, (Object) listenableFuture, 11), DirectExecutor.INSTANCE);
        return settableFuture;
    }

    public static void sendSessionResult(MediaSession$ControllerInfo mediaSession$ControllerInfo, int i, SessionResult sessionResult) {
        try {
            MediaSession$ControllerCb mediaSession$ControllerCb = mediaSession$ControllerInfo.controllerCb;
            Log.checkStateNotNull(mediaSession$ControllerCb);
            mediaSession$ControllerCb.onSessionResult(i, sessionResult);
        } catch (RemoteException e) {
            Log.w("MediaSessionStub", "Failed to send result to controller " + mediaSession$ControllerInfo, e);
        }
    }

    public static Snapshot$Companion$$ExternalSyntheticLambda0 sendSessionResultSuccess(Consumer consumer) {
        return new Snapshot$Companion$$ExternalSyntheticLambda0(23, new Snapshot$Companion$$ExternalSyntheticLambda0(24, consumer));
    }

    @Override // androidx.media3.session.IMediaSession
    public final void addMediaItemWithIndex(IMediaController iMediaController, int i, int i2, Bundle bundle) {
        if (iMediaController == null || bundle == null || i2 < 0) {
            return;
        }
        try {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 20, new MediaSessionStub$$ExternalSyntheticLambda72(new MediaSessionStub$$ExternalSyntheticLambda1(new MediaSessionStub$$ExternalSyntheticLambda20(0, MediaItem.fromBundle(bundle)), 22, new MediaSessionStub$$ExternalSyntheticLambda6(this, i2, 2)), 1));
        } catch (RuntimeException e) {
            Log.w("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public final void addMediaItems(IMediaController iMediaController, int i, IBinder iBinder) {
        if (iMediaController == null || iBinder == null) {
            return;
        }
        try {
            ImmutableList list = BundleListRetriever.getList(iBinder);
            ImmutableList.Builder builder = ImmutableList.builder();
            for (int i2 = 0; i2 < list.size(); i2++) {
                Bundle bundle = (Bundle) list.get(i2);
                bundle.getClass();
                builder.add(MediaItem.fromBundle(bundle));
            }
            queueSessionTaskWithPlayerCommand(iMediaController, i, 20, new MediaSessionStub$$ExternalSyntheticLambda72(new MediaSessionStub$$ExternalSyntheticLambda1(new MediaSessionStub$$ExternalSyntheticLambda13(2, builder.build()), 22, new MediaSessionStub$$ExternalSyntheticLambda8(9)), 1));
        } catch (RuntimeException e) {
            Log.w("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public final void addMediaItemsWithIndex(IMediaController iMediaController, int i, int i2, IBinder iBinder) {
        if (iMediaController == null || iBinder == null || i2 < 0) {
            return;
        }
        try {
            ImmutableList list = BundleListRetriever.getList(iBinder);
            ImmutableList.Builder builder = ImmutableList.builder();
            for (int i3 = 0; i3 < list.size(); i3++) {
                Bundle bundle = (Bundle) list.get(i3);
                bundle.getClass();
                builder.add(MediaItem.fromBundle(bundle));
            }
            queueSessionTaskWithPlayerCommand(iMediaController, i, 20, new MediaSessionStub$$ExternalSyntheticLambda72(new MediaSessionStub$$ExternalSyntheticLambda1(new MediaSessionStub$$ExternalSyntheticLambda13(1, builder.build()), 22, new MediaSessionStub$$ExternalSyntheticLambda6(this, i2, 4)), 1));
        } catch (RuntimeException e) {
            Log.w("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // androidx.media3.session.IMediaSession
    public final void clearMediaItems(IMediaController iMediaController, int i) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 20, sendSessionResultSuccess(new MediaSessionStub$$ExternalSyntheticLambda8(15)));
    }

    public final void connect(IMediaController iMediaController, MediaSession$ControllerInfo mediaSession$ControllerInfo) {
        if (iMediaController != null) {
            MediaLibrarySessionImpl mediaLibrarySessionImpl = (MediaLibrarySessionImpl) this.sessionImpl.get();
            if (mediaLibrarySessionImpl == null || mediaLibrarySessionImpl.isReleased()) {
                try {
                    iMediaController.onDisconnected();
                } catch (RemoteException unused) {
                }
            } else {
                this.pendingControllers.add(mediaSession$ControllerInfo);
                Util.postOrRun(mediaLibrarySessionImpl.applicationHandler, new MediaSessionStub$$ExternalSyntheticLambda3(this, mediaSession$ControllerInfo, mediaLibrarySessionImpl, iMediaController, 0));
            }
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public final void decreaseDeviceVolume(IMediaController iMediaController, int i) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 26, sendSessionResultSuccess(new MediaSessionStub$$ExternalSyntheticLambda8(10)));
    }

    @Override // androidx.media3.session.IMediaSession
    public final void decreaseDeviceVolumeWithFlags(IMediaController iMediaController, int i, int i2) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 34, sendSessionResultSuccess(new ExoPlayerImpl$$ExternalSyntheticLambda17(i2, 4)));
    }

    public final void dispatchSessionTaskWithSessionCommand(IMediaController iMediaController, final int i, final SessionCommand sessionCommand, final int i2, final SessionTask sessionTask) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final MediaLibrarySessionImpl mediaLibrarySessionImpl = (MediaLibrarySessionImpl) this.sessionImpl.get();
            if (mediaLibrarySessionImpl != null && !mediaLibrarySessionImpl.isReleased()) {
                final MediaSession$ControllerInfo controller = this.connectedControllersManager.getController(iMediaController.asBinder());
                if (controller == null) {
                    return;
                }
                Util.postOrRun(mediaLibrarySessionImpl.applicationHandler, new Runnable() { // from class: androidx.media3.session.MediaSessionStub$$ExternalSyntheticLambda68
                    @Override // java.lang.Runnable
                    public final void run() {
                        MetadataRepo metadataRepo = MediaSessionStub.this.connectedControllersManager;
                        MediaSession$ControllerInfo mediaSession$ControllerInfo = controller;
                        if (metadataRepo.isConnected(mediaSession$ControllerInfo)) {
                            SessionCommand sessionCommand2 = sessionCommand;
                            int i3 = i;
                            if (sessionCommand2 != null) {
                                if (!metadataRepo.isSessionCommandAvailable(mediaSession$ControllerInfo, sessionCommand2)) {
                                    MediaSessionStub.sendSessionResult(mediaSession$ControllerInfo, i3, new SessionResult(-4));
                                    return;
                                }
                            } else if (!metadataRepo.isSessionCommandAvailable(mediaSession$ControllerInfo, i2)) {
                                MediaSessionStub.sendSessionResult(mediaSession$ControllerInfo, i3, new SessionResult(-4));
                                return;
                            }
                            sessionTask.run(mediaLibrarySessionImpl, mediaSession$ControllerInfo, i3);
                        }
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public final void flushCommandQueue(IMediaController iMediaController) {
        if (iMediaController == null) {
            return;
        }
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            MediaLibrarySessionImpl mediaLibrarySessionImpl = (MediaLibrarySessionImpl) this.sessionImpl.get();
            if (mediaLibrarySessionImpl != null && !mediaLibrarySessionImpl.isReleased()) {
                MediaSession$ControllerInfo controller = this.connectedControllersManager.getController(iMediaController.asBinder());
                if (controller != null) {
                    Util.postOrRun(mediaLibrarySessionImpl.applicationHandler, new MediaLibrary$$ExternalSyntheticLambda5(this, 24, controller));
                }
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final PlayerInfo generateAndCacheUniqueTrackGroupIds(PlayerInfo playerInfo) {
        ImmutableList immutableList = playerInfo.currentTracks.groups;
        ImmutableList.Builder builder = ImmutableList.builder();
        ImmutableBiMap.Builder builder2 = new ImmutableBiMap.Builder(4);
        for (int i = 0; i < immutableList.size(); i++) {
            Tracks.Group group = (Tracks.Group) immutableList.get(i);
            TrackGroup trackGroup = group.mediaTrackGroup;
            String str = (String) this.trackGroupIdMap.get(trackGroup);
            if (str == null) {
                StringBuilder sb = new StringBuilder();
                int i2 = this.nextUniqueTrackGroupIdPrefix;
                this.nextUniqueTrackGroupIdPrefix = i2 + 1;
                int i3 = Util.SDK_INT;
                sb.append(Integer.toString(i2, 36));
                sb.append("-");
                sb.append(trackGroup.id);
                str = sb.toString();
            }
            builder2.put(trackGroup, str);
            builder.add$1((Object) new Tracks.Group(group.mediaTrackGroup.copyWithId(str), group.adaptiveSupported, group.trackSupport, group.trackSelected));
        }
        this.trackGroupIdMap = builder2.buildOrThrow();
        PlayerInfo copyWithCurrentTracks = playerInfo.copyWithCurrentTracks(new Tracks(builder.build()));
        TrackSelectionParameters trackSelectionParameters = copyWithCurrentTracks.trackSelectionParameters;
        if (trackSelectionParameters.overrides.isEmpty()) {
            return copyWithCurrentTracks;
        }
        TrackSelectionParameters.Builder clearOverrides = trackSelectionParameters.buildUpon().clearOverrides();
        UnmodifiableIterator it = trackSelectionParameters.overrides.values().iterator();
        while (it.hasNext()) {
            TrackSelectionOverride trackSelectionOverride = (TrackSelectionOverride) it.next();
            TrackGroup trackGroup2 = trackSelectionOverride.mediaTrackGroup;
            String str2 = (String) this.trackGroupIdMap.get(trackGroup2);
            if (str2 != null) {
                clearOverrides.addOverride(new TrackSelectionOverride(trackGroup2.copyWithId(str2), trackSelectionOverride.trackIndices));
            } else {
                clearOverrides.addOverride(trackSelectionOverride);
            }
        }
        return copyWithCurrentTracks.copyWithTrackSelectionParameters(clearOverrides.build());
    }

    public final MetadataRepo getConnectedControllersManager() {
        return this.connectedControllersManager;
    }

    @Override // androidx.media3.session.IMediaSession
    public final void increaseDeviceVolume(IMediaController iMediaController, int i) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 26, sendSessionResultSuccess(new MediaSessionStub$$ExternalSyntheticLambda8(3)));
    }

    @Override // androidx.media3.session.IMediaSession
    public final void increaseDeviceVolumeWithFlags(IMediaController iMediaController, int i, int i2) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 34, sendSessionResultSuccess(new ExoPlayerImpl$$ExternalSyntheticLambda17(i2, 5)));
    }

    public final int maybeCorrectMediaItemIndex(MediaSession$ControllerInfo mediaSession$ControllerInfo, PlayerWrapper playerWrapper, int i) {
        if (playerWrapper.isCommandAvailable(17)) {
            MetadataRepo metadataRepo = this.connectedControllersManager;
            if (!metadataRepo.isPlayerCommandAvailable(mediaSession$ControllerInfo, 17) && metadataRepo.isPlayerCommandAvailable(mediaSession$ControllerInfo, 16)) {
                return playerWrapper.getCurrentMediaItemIndex() + i;
            }
        }
        return i;
    }

    @Override // androidx.media3.session.IMediaSession
    public final void moveMediaItem(IMediaController iMediaController, int i, int i2, int i3) {
        if (iMediaController == null || i2 < 0 || i3 < 0) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 20, sendSessionResultSuccess(new ExoPlayerImpl$$ExternalSyntheticLambda15(i2, i3, 3)));
    }

    @Override // androidx.media3.session.IMediaSession
    public final void moveMediaItems(IMediaController iMediaController, int i, final int i2, final int i3, final int i4) {
        if (iMediaController == null || i2 < 0 || i3 < i2 || i4 < 0) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 20, sendSessionResultSuccess(new Consumer() { // from class: androidx.media3.session.MediaSessionStub$$ExternalSyntheticLambda38
            @Override // androidx.media3.common.util.Consumer
            public final void accept(Object obj) {
                ((PlayerWrapper) obj).moveMediaItems(i2, i3, i4);
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public final void onControllerResult(IMediaController iMediaController, int i, Bundle bundle) {
        ConnectedControllersManager$ConnectedControllerRecord connectedControllersManager$ConnectedControllerRecord;
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            SessionResult fromBundle = SessionResult.fromBundle(bundle);
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                MetadataRepo metadataRepo = this.connectedControllersManager;
                IBinder asBinder = iMediaController.asBinder();
                synchronized (metadataRepo.mMetadataList) {
                    try {
                        MediaSession$ControllerInfo controller = metadataRepo.getController(asBinder);
                        connectedControllersManager$ConnectedControllerRecord = controller != null ? (ConnectedControllersManager$ConnectedControllerRecord) ((ArrayMap) metadataRepo.mRootNode).get(controller) : null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                NodeChain.Differ differ = connectedControllersManager$ConnectedControllerRecord != null ? connectedControllersManager$ConnectedControllerRecord.sequencedFutureManager : null;
                if (differ == null) {
                    return;
                }
                differ.setFutureResult(i, fromBundle);
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        } catch (RuntimeException e) {
            Log.w("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public final void onCustomCommand(IMediaController iMediaController, int i, Bundle bundle, Bundle bundle2) {
        if (iMediaController == null || bundle == null || bundle2 == null) {
            return;
        }
        try {
            SessionCommand fromBundle = SessionCommand.fromBundle(bundle);
            dispatchSessionTaskWithSessionCommand(iMediaController, i, fromBundle, 0, new MediaSessionStub$$ExternalSyntheticLambda72(new MediaSessionStub$$ExternalSyntheticLambda1(fromBundle, 17, bundle2), 1));
        } catch (RuntimeException e) {
            Log.w("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e);
        }
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("androidx.media3.session.IMediaSession");
        }
        if (i == 1598968902) {
            parcel2.writeString("androidx.media3.session.IMediaSession");
            return true;
        }
        switch (i) {
            case 3002:
                setVolume(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), parcel.readFloat());
                return true;
            case 3003:
                setDeviceVolume(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3004:
                increaseDeviceVolume(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3005:
                decreaseDeviceVolume(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3006:
                setDeviceMuted(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                return true;
            case 3007:
                setMediaItemWithResetPosition(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), (Bundle) WindowCompat.access$000(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                setMediaItemWithStartPosition(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), (Bundle) WindowCompat.access$000(parcel, Bundle.CREATOR), parcel.readLong());
                return true;
            case 3009:
                setMediaItemWithResetPosition(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), (Bundle) WindowCompat.access$000(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                setMediaItemsWithResetPosition(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                setMediaItemsWithResetPosition(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                setMediaItemsWithStartIndex(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt(), parcel.readLong());
                return true;
            case 3013:
                setPlayWhenReady(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                return true;
            case 3014:
                onControllerResult(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), (Bundle) WindowCompat.access$000(parcel, Bundle.CREATOR));
                return true;
            case 3015:
                connect(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), (Bundle) WindowCompat.access$000(parcel, Bundle.CREATOR));
                return true;
            case 3016:
                IMediaController asInterface = MediaControllerStub.asInterface(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                onCustomCommand(asInterface, readInt, (Bundle) WindowCompat.access$000(parcel, creator), (Bundle) WindowCompat.access$000(parcel, creator));
                return true;
            case 3017:
                setRepeatMode(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3018:
                setShuffleModeEnabled(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                return true;
            case 3019:
                removeMediaItem(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3020:
                removeMediaItems(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            case 3021:
                clearMediaItems(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3022:
                moveMediaItem(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            case 3023:
                moveMediaItems(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            case 3024:
                play(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3025:
                pause(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3026:
                prepare(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3027:
                setPlaybackParameters(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), (Bundle) WindowCompat.access$000(parcel, Bundle.CREATOR));
                return true;
            case 3028:
                setPlaybackSpeed(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), parcel.readFloat());
                return true;
            case 3029:
                IMediaController asInterface2 = MediaControllerStub.asInterface(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                Bundle bundle = (Bundle) WindowCompat.access$000(parcel, Bundle.CREATOR);
                if (asInterface2 != null && bundle != null) {
                    try {
                        queueSessionTaskWithPlayerCommand(asInterface2, readInt2, 20, new MediaSessionStub$$ExternalSyntheticLambda72(new MediaSessionStub$$ExternalSyntheticLambda1(new MediaSessionStub$$ExternalSyntheticLambda20(2, MediaItem.fromBundle(bundle)), 22, new MediaSessionStub$$ExternalSyntheticLambda8(11)), 1));
                    } catch (RuntimeException e) {
                        Log.w("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    }
                }
                return true;
            case 3030:
                addMediaItemWithIndex(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), (Bundle) WindowCompat.access$000(parcel, Bundle.CREATOR));
                return true;
            case 3031:
                addMediaItems(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder());
                return true;
            case 3032:
                addMediaItemsWithIndex(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readStrongBinder());
                return true;
            case 3033:
                setPlaylistMetadata(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), (Bundle) WindowCompat.access$000(parcel, Bundle.CREATOR));
                return true;
            case 3034:
                stop(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3035:
                release(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3036:
                seekToDefaultPosition(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3037:
                seekToDefaultPositionWithMediaItemIndex(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3038:
                seekTo(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), parcel.readLong());
                return true;
            case 3039:
                seekToWithMediaItemIndex(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readLong());
                return true;
            case 3040:
                seekBack(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3041:
                seekForward(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3042:
                seekToPreviousMediaItem(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3043:
                seekToNextMediaItem(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3044:
                setVideoSurface(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), (Surface) WindowCompat.access$000(parcel, Surface.CREATOR));
                return true;
            case 3045:
                flushCommandQueue(MediaControllerStub.asInterface(parcel.readStrongBinder()));
                return true;
            case 3046:
                seekToPrevious(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3047:
                seekToNext(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt());
                return true;
            case 3048:
                setTrackSelectionParameters(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), (Bundle) WindowCompat.access$000(parcel, Bundle.CREATOR));
                return true;
            case 3049:
                IMediaController asInterface3 = MediaControllerStub.asInterface(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                String readString = parcel.readString();
                Bundle bundle2 = (Bundle) WindowCompat.access$000(parcel, Bundle.CREATOR);
                if (asInterface3 != null && readString != null && bundle2 != null) {
                    if (TextUtils.isEmpty(readString)) {
                        Log.w("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                    } else {
                        try {
                            dispatchSessionTaskWithSessionCommand(asInterface3, readInt3, null, 40010, new MediaSessionStub$$ExternalSyntheticLambda72(new MediaSessionStub$$ExternalSyntheticLambda1(readString, 19, Rating.fromBundle(bundle2)), 1));
                        } catch (RuntimeException e2) {
                            Log.w("MediaSessionStub", "Ignoring malformed Bundle for Rating", e2);
                        }
                    }
                }
                return true;
            case 3050:
                IMediaController asInterface4 = MediaControllerStub.asInterface(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                Bundle bundle3 = (Bundle) WindowCompat.access$000(parcel, Bundle.CREATOR);
                if (asInterface4 != null && bundle3 != null) {
                    try {
                        dispatchSessionTaskWithSessionCommand(asInterface4, readInt4, null, 40010, new MediaSessionStub$$ExternalSyntheticLambda72(new Snapshot$Companion$$ExternalSyntheticLambda0(25, Rating.fromBundle(bundle3)), 1));
                    } catch (RuntimeException e3) {
                        Log.w("MediaSessionStub", "Ignoring malformed Bundle for Rating", e3);
                    }
                }
                return true;
            case 3051:
                setDeviceVolumeWithFlags(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                return true;
            case 3052:
                increaseDeviceVolumeWithFlags(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3053:
                decreaseDeviceVolumeWithFlags(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                return true;
            case 3054:
                setDeviceMutedWithFlags(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0, parcel.readInt());
                return true;
            case 3055:
                replaceMediaItem(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), (Bundle) WindowCompat.access$000(parcel, Bundle.CREATOR));
                return true;
            case 3056:
                replaceMediaItems(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readStrongBinder());
                return true;
            case 3057:
                setAudioAttributes(MediaControllerStub.asInterface(parcel.readStrongBinder()), parcel.readInt(), (Bundle) WindowCompat.access$000(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            default:
                MediaLibraryService$LibraryParams mediaLibraryService$LibraryParams = null;
                switch (i) {
                    case 4001:
                        IMediaController asInterface5 = MediaControllerStub.asInterface(parcel.readStrongBinder());
                        int readInt5 = parcel.readInt();
                        Bundle bundle4 = (Bundle) WindowCompat.access$000(parcel, Bundle.CREATOR);
                        if (asInterface5 != null) {
                            if (bundle4 != null) {
                                try {
                                    mediaLibraryService$LibraryParams = MediaLibraryService$LibraryParams.fromBundle(bundle4);
                                } catch (RuntimeException e4) {
                                    Log.w("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e4);
                                }
                            }
                            dispatchSessionTaskWithSessionCommand(asInterface5, readInt5, null, 50000, new MediaSessionStub$$ExternalSyntheticLambda72(new Snapshot$Companion$$ExternalSyntheticLambda0(22, mediaLibraryService$LibraryParams), 0));
                        }
                        return true;
                    case 4002:
                        IMediaController asInterface6 = MediaControllerStub.asInterface(parcel.readStrongBinder());
                        int readInt6 = parcel.readInt();
                        final String readString2 = parcel.readString();
                        if (asInterface6 != null) {
                            if (TextUtils.isEmpty(readString2)) {
                                Log.w("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                            } else {
                                final int i3 = 1;
                                dispatchSessionTaskWithSessionCommand(asInterface6, readInt6, null, 50004, new MediaSessionStub$$ExternalSyntheticLambda72(new SessionTask() { // from class: androidx.media3.session.MediaSessionStub$$ExternalSyntheticLambda10
                                    @Override // androidx.media3.session.MediaSessionStub.SessionTask
                                    public final Object run(MediaLibrarySessionImpl mediaLibrarySessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i4) {
                                        switch (i3) {
                                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                return mediaLibrarySessionImpl.onUnsubscribeOnHandler(mediaSession$ControllerInfo, readString2);
                                            default:
                                                ImmediateFuture onGetItem = mediaLibrarySessionImpl.callback.onGetItem(mediaLibrarySessionImpl.instance, mediaLibrarySessionImpl.resolveControllerInfoForCallback(mediaSession$ControllerInfo), readString2);
                                                onGetItem.addListener(new MediaLibrarySessionImpl$$ExternalSyntheticLambda3(mediaLibrarySessionImpl, onGetItem, mediaSession$ControllerInfo, 0), new MediaSessionImpl$$ExternalSyntheticLambda18(mediaLibrarySessionImpl, 1));
                                                return onGetItem;
                                        }
                                    }
                                }, 0));
                            }
                        }
                        return true;
                    case 4003:
                        IMediaController asInterface7 = MediaControllerStub.asInterface(parcel.readStrongBinder());
                        int readInt7 = parcel.readInt();
                        String readString3 = parcel.readString();
                        int readInt8 = parcel.readInt();
                        int readInt9 = parcel.readInt();
                        Bundle bundle5 = (Bundle) WindowCompat.access$000(parcel, Bundle.CREATOR);
                        if (asInterface7 != null) {
                            if (TextUtils.isEmpty(readString3)) {
                                Log.w("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                            } else if (readInt8 < 0) {
                                Log.w("MediaSessionStub", "getChildren(): Ignoring negative page");
                            } else if (readInt9 < 1) {
                                Log.w("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                            } else {
                                if (bundle5 != null) {
                                    try {
                                        mediaLibraryService$LibraryParams = MediaLibraryService$LibraryParams.fromBundle(bundle5);
                                    } catch (RuntimeException e5) {
                                        Log.w("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e5);
                                    }
                                }
                                dispatchSessionTaskWithSessionCommand(asInterface7, readInt7, null, 50003, new MediaSessionStub$$ExternalSyntheticLambda72(new MediaSessionStub$$ExternalSyntheticLambda11(readInt8, readInt9, mediaLibraryService$LibraryParams, readString3), 0));
                            }
                        }
                        return true;
                    case 4004:
                        IMediaController asInterface8 = MediaControllerStub.asInterface(parcel.readStrongBinder());
                        int readInt10 = parcel.readInt();
                        String readString4 = parcel.readString();
                        Bundle bundle6 = (Bundle) WindowCompat.access$000(parcel, Bundle.CREATOR);
                        if (asInterface8 != null) {
                            if (TextUtils.isEmpty(readString4)) {
                                Log.w("MediaSessionStub", "search(): Ignoring empty query");
                            } else {
                                if (bundle6 != null) {
                                    try {
                                        mediaLibraryService$LibraryParams = MediaLibraryService$LibraryParams.fromBundle(bundle6);
                                    } catch (RuntimeException e6) {
                                        Log.w("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e6);
                                    }
                                }
                                dispatchSessionTaskWithSessionCommand(asInterface8, readInt10, null, 50005, new MediaSessionStub$$ExternalSyntheticLambda72(new MediaSessionStub$$ExternalSyntheticLambda8(readString4, mediaLibraryService$LibraryParams), 0));
                            }
                        }
                        return true;
                    case 4005:
                        IMediaController asInterface9 = MediaControllerStub.asInterface(parcel.readStrongBinder());
                        int readInt11 = parcel.readInt();
                        String readString5 = parcel.readString();
                        int readInt12 = parcel.readInt();
                        int readInt13 = parcel.readInt();
                        Bundle bundle7 = (Bundle) WindowCompat.access$000(parcel, Bundle.CREATOR);
                        if (asInterface9 != null) {
                            if (TextUtils.isEmpty(readString5)) {
                                Log.w("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                            } else if (readInt12 < 0) {
                                Log.w("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                            } else if (readInt13 < 1) {
                                Log.w("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                            } else {
                                if (bundle7 != null) {
                                    try {
                                        mediaLibraryService$LibraryParams = MediaLibraryService$LibraryParams.fromBundle(bundle7);
                                    } catch (RuntimeException e7) {
                                        Log.w("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e7);
                                    }
                                }
                                dispatchSessionTaskWithSessionCommand(asInterface9, readInt11, null, 50006, new MediaSessionStub$$ExternalSyntheticLambda72(new ExoPlayerImpl$$ExternalSyntheticLambda17(readInt12, readInt13, mediaLibraryService$LibraryParams, readString5), 0));
                            }
                        }
                        return true;
                    case 4006:
                        IMediaController asInterface10 = MediaControllerStub.asInterface(parcel.readStrongBinder());
                        int readInt14 = parcel.readInt();
                        String readString6 = parcel.readString();
                        Bundle bundle8 = (Bundle) WindowCompat.access$000(parcel, Bundle.CREATOR);
                        if (asInterface10 != null) {
                            if (TextUtils.isEmpty(readString6)) {
                                Log.w("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                            } else {
                                if (bundle8 != null) {
                                    try {
                                        mediaLibraryService$LibraryParams = MediaLibraryService$LibraryParams.fromBundle(bundle8);
                                    } catch (RuntimeException e8) {
                                        Log.w("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e8);
                                    }
                                }
                                dispatchSessionTaskWithSessionCommand(asInterface10, readInt14, null, 50001, new MediaSessionStub$$ExternalSyntheticLambda72(new MediaSessionStub$$ExternalSyntheticLambda1(readString6, 20, mediaLibraryService$LibraryParams), 0));
                            }
                        }
                        return true;
                    case 4007:
                        IMediaController asInterface11 = MediaControllerStub.asInterface(parcel.readStrongBinder());
                        int readInt15 = parcel.readInt();
                        final String readString7 = parcel.readString();
                        if (asInterface11 != null) {
                            if (TextUtils.isEmpty(readString7)) {
                                Log.w("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                            } else {
                                final int i4 = 0;
                                dispatchSessionTaskWithSessionCommand(asInterface11, readInt15, null, 50002, new MediaSessionStub$$ExternalSyntheticLambda72(new SessionTask() { // from class: androidx.media3.session.MediaSessionStub$$ExternalSyntheticLambda10
                                    @Override // androidx.media3.session.MediaSessionStub.SessionTask
                                    public final Object run(MediaLibrarySessionImpl mediaLibrarySessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i42) {
                                        switch (i4) {
                                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                return mediaLibrarySessionImpl.onUnsubscribeOnHandler(mediaSession$ControllerInfo, readString7);
                                            default:
                                                ImmediateFuture onGetItem = mediaLibrarySessionImpl.callback.onGetItem(mediaLibrarySessionImpl.instance, mediaLibrarySessionImpl.resolveControllerInfoForCallback(mediaSession$ControllerInfo), readString7);
                                                onGetItem.addListener(new MediaLibrarySessionImpl$$ExternalSyntheticLambda3(mediaLibrarySessionImpl, onGetItem, mediaSession$ControllerInfo, 0), new MediaSessionImpl$$ExternalSyntheticLambda18(mediaLibrarySessionImpl, 1));
                                                return onGetItem;
                                        }
                                    }
                                }, 0));
                            }
                        }
                        return true;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public final void pause(IMediaController iMediaController, int i) {
        MediaSession$ControllerInfo controller;
        if (iMediaController == null || (controller = this.connectedControllersManager.getController(iMediaController.asBinder())) == null) {
            return;
        }
        queueSessionTaskWithPlayerCommandForControllerInfo(controller, i, 1, sendSessionResultSuccess(new MediaSessionStub$$ExternalSyntheticLambda8(1)));
    }

    @Override // androidx.media3.session.IMediaSession
    public final void play(IMediaController iMediaController, int i) {
        MediaSession$ControllerInfo controller;
        if (iMediaController == null || (controller = this.connectedControllersManager.getController(iMediaController.asBinder())) == null) {
            return;
        }
        queueSessionTaskWithPlayerCommandForControllerInfo(controller, i, 1, sendSessionResultSuccess(new MediaSessionStub$$ExternalSyntheticLambda1(this, 18, controller)));
    }

    @Override // androidx.media3.session.IMediaSession
    public final void prepare(IMediaController iMediaController, int i) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 2, sendSessionResultSuccess(new MediaSessionStub$$ExternalSyntheticLambda8(13)));
    }

    public final void queueSessionTaskWithPlayerCommand(IMediaController iMediaController, int i, int i2, SessionTask sessionTask) {
        MediaSession$ControllerInfo controller = this.connectedControllersManager.getController(iMediaController.asBinder());
        if (controller != null) {
            queueSessionTaskWithPlayerCommandForControllerInfo(controller, i, i2, sessionTask);
        }
    }

    public final void queueSessionTaskWithPlayerCommandForControllerInfo(final MediaSession$ControllerInfo mediaSession$ControllerInfo, final int i, final int i2, final SessionTask sessionTask) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final MediaLibrarySessionImpl mediaLibrarySessionImpl = (MediaLibrarySessionImpl) this.sessionImpl.get();
            if (mediaLibrarySessionImpl != null && !mediaLibrarySessionImpl.isReleased()) {
                Util.postOrRun(mediaLibrarySessionImpl.applicationHandler, new Runnable() { // from class: androidx.media3.session.MediaSessionStub$$ExternalSyntheticLambda69
                    @Override // java.lang.Runnable
                    public final void run() {
                        MetadataRepo metadataRepo = MediaSessionStub.this.connectedControllersManager;
                        final MediaSession$ControllerInfo mediaSession$ControllerInfo2 = mediaSession$ControllerInfo;
                        int i3 = i2;
                        boolean isPlayerCommandAvailable = metadataRepo.isPlayerCommandAvailable(mediaSession$ControllerInfo2, i3);
                        final int i4 = i;
                        if (!isPlayerCommandAvailable) {
                            MediaSessionStub.sendSessionResult(mediaSession$ControllerInfo2, i4, new SessionResult(-4));
                            return;
                        }
                        final MediaLibrarySessionImpl mediaLibrarySessionImpl2 = mediaLibrarySessionImpl;
                        mediaLibrarySessionImpl2.resolveControllerInfoForCallback(mediaSession$ControllerInfo2);
                        mediaLibrarySessionImpl2.callback$1.getClass();
                        final MediaSessionStub.SessionTask sessionTask2 = sessionTask;
                        if (i3 != 27) {
                            metadataRepo.addToCommandQueue(mediaSession$ControllerInfo2, i3, new ConnectedControllersManager$AsyncCommand() { // from class: androidx.media3.session.MediaSessionStub$$ExternalSyntheticLambda79
                                @Override // androidx.media3.session.ConnectedControllersManager$AsyncCommand
                                public final ListenableFuture run() {
                                    return (ListenableFuture) MediaSessionStub.SessionTask.this.run(mediaLibrarySessionImpl2, mediaSession$ControllerInfo2, i4);
                                }
                            });
                        } else {
                            sessionTask2.run(mediaLibrarySessionImpl2, mediaSession$ControllerInfo2, i4);
                            metadataRepo.addToCommandQueue(mediaSession$ControllerInfo2, i3, new MediaSessionStub$$ExternalSyntheticLambda78());
                        }
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public final void release(IMediaController iMediaController, int i) {
        if (iMediaController == null) {
            return;
        }
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            MediaLibrarySessionImpl mediaLibrarySessionImpl = (MediaLibrarySessionImpl) this.sessionImpl.get();
            if (mediaLibrarySessionImpl != null && !mediaLibrarySessionImpl.isReleased()) {
                Util.postOrRun(mediaLibrarySessionImpl.applicationHandler, new MediaLibrary$$ExternalSyntheticLambda5(this, 23, iMediaController));
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public final void removeMediaItem(IMediaController iMediaController, int i, int i2) {
        if (iMediaController == null || i2 < 0) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 20, new Snapshot$Companion$$ExternalSyntheticLambda0(23, new MediaSessionStub$$ExternalSyntheticLambda6(this, i2, 0)));
    }

    @Override // androidx.media3.session.IMediaSession
    public final void removeMediaItems(IMediaController iMediaController, int i, int i2, int i3) {
        if (iMediaController == null || i2 < 0 || i3 < i2) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 20, new Snapshot$Companion$$ExternalSyntheticLambda0(23, new MediaSessionStub$$ExternalSyntheticLambda0(this, i2, i3)));
    }

    @Override // androidx.media3.session.IMediaSession
    public final void replaceMediaItem(IMediaController iMediaController, int i, int i2, Bundle bundle) {
        if (iMediaController == null || bundle == null || i2 < 0) {
            return;
        }
        try {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 20, new MediaSessionStub$$ExternalSyntheticLambda72(new MediaSessionStub$$ExternalSyntheticLambda1(new MediaSessionStub$$ExternalSyntheticLambda20(1, MediaItem.fromBundle(bundle)), 22, new MediaSessionStub$$ExternalSyntheticLambda6(this, i2, 3)), 1));
        } catch (RuntimeException e) {
            Log.w("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public final void replaceMediaItems(IMediaController iMediaController, int i, int i2, int i3, IBinder iBinder) {
        if (iMediaController == null || iBinder == null || i2 < 0 || i3 < i2) {
            return;
        }
        try {
            ImmutableList list = BundleListRetriever.getList(iBinder);
            ImmutableList.Builder builder = ImmutableList.builder();
            for (int i4 = 0; i4 < list.size(); i4++) {
                Bundle bundle = (Bundle) list.get(i4);
                bundle.getClass();
                builder.add(MediaItem.fromBundle(bundle));
            }
            queueSessionTaskWithPlayerCommand(iMediaController, i, 20, new MediaSessionStub$$ExternalSyntheticLambda72(new MediaSessionStub$$ExternalSyntheticLambda1(new MediaSessionStub$$ExternalSyntheticLambda13(0, builder.build()), 22, new MediaSessionStub$$ExternalSyntheticLambda0(this, i2, i3)), 1));
        } catch (RuntimeException e) {
            Log.w("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public final void seekBack(IMediaController iMediaController, int i) {
        MediaSession$ControllerInfo controller;
        if (iMediaController == null || (controller = this.connectedControllersManager.getController(iMediaController.asBinder())) == null) {
            return;
        }
        queueSessionTaskWithPlayerCommandForControllerInfo(controller, i, 11, sendSessionResultSuccess(new MediaSessionStub$$ExternalSyntheticLambda8(4)));
    }

    @Override // androidx.media3.session.IMediaSession
    public final void seekForward(IMediaController iMediaController, int i) {
        MediaSession$ControllerInfo controller;
        if (iMediaController == null || (controller = this.connectedControllersManager.getController(iMediaController.asBinder())) == null) {
            return;
        }
        queueSessionTaskWithPlayerCommandForControllerInfo(controller, i, 12, sendSessionResultSuccess(new MediaSessionStub$$ExternalSyntheticLambda8(7)));
    }

    @Override // androidx.media3.session.IMediaSession
    public final void seekTo(IMediaController iMediaController, int i, final long j) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 5, sendSessionResultSuccess(new Consumer() { // from class: androidx.media3.session.MediaSessionStub$$ExternalSyntheticLambda64
            @Override // androidx.media3.common.util.Consumer
            public final void accept(Object obj) {
                ((PlayerWrapper) obj).seekTo(j);
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public final void seekToDefaultPosition(IMediaController iMediaController, int i) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 4, sendSessionResultSuccess(new MediaSessionStub$$ExternalSyntheticLambda8(14)));
    }

    @Override // androidx.media3.session.IMediaSession
    public final void seekToDefaultPositionWithMediaItemIndex(IMediaController iMediaController, int i, int i2) {
        if (iMediaController == null || i2 < 0) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 10, new Snapshot$Companion$$ExternalSyntheticLambda0(23, new MediaSessionStub$$ExternalSyntheticLambda6(this, i2, 1)));
    }

    @Override // androidx.media3.session.IMediaSession
    public final void seekToNext(IMediaController iMediaController, int i) {
        MediaSession$ControllerInfo controller;
        if (iMediaController == null || (controller = this.connectedControllersManager.getController(iMediaController.asBinder())) == null) {
            return;
        }
        queueSessionTaskWithPlayerCommandForControllerInfo(controller, i, 9, sendSessionResultSuccess(new MediaSessionStub$$ExternalSyntheticLambda8(8)));
    }

    @Override // androidx.media3.session.IMediaSession
    public final void seekToNextMediaItem(IMediaController iMediaController, int i) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 8, sendSessionResultSuccess(new MediaSessionStub$$ExternalSyntheticLambda8(2)));
    }

    @Override // androidx.media3.session.IMediaSession
    public final void seekToPrevious(IMediaController iMediaController, int i) {
        MediaSession$ControllerInfo controller;
        if (iMediaController == null || (controller = this.connectedControllersManager.getController(iMediaController.asBinder())) == null) {
            return;
        }
        queueSessionTaskWithPlayerCommandForControllerInfo(controller, i, 7, sendSessionResultSuccess(new MediaSessionStub$$ExternalSyntheticLambda8(5)));
    }

    @Override // androidx.media3.session.IMediaSession
    public final void seekToPreviousMediaItem(IMediaController iMediaController, int i) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 6, sendSessionResultSuccess(new MediaSessionStub$$ExternalSyntheticLambda8(6)));
    }

    @Override // androidx.media3.session.IMediaSession
    public final void seekToWithMediaItemIndex(IMediaController iMediaController, int i, int i2, long j) {
        if (iMediaController == null || i2 < 0) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 10, new Snapshot$Companion$$ExternalSyntheticLambda0(23, new MediaSessionStub$$ExternalSyntheticLambda18(i2, j, this)));
    }

    @Override // androidx.media3.session.IMediaSession
    public final void setAudioAttributes(IMediaController iMediaController, int i, Bundle bundle, boolean z) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 35, sendSessionResultSuccess(new MediaSessionStub$$ExternalSyntheticLambda7(2, AudioAttributes.fromBundle(bundle), z)));
        } catch (RuntimeException e) {
            Log.w("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public final void setDeviceMuted(IMediaController iMediaController, int i, boolean z) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 26, sendSessionResultSuccess(new ExoPlayerImpl$$ExternalSyntheticLambda19(4, z)));
    }

    @Override // androidx.media3.session.IMediaSession
    public final void setDeviceMutedWithFlags(IMediaController iMediaController, int i, final boolean z, final int i2) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 34, sendSessionResultSuccess(new Consumer() { // from class: androidx.media3.session.MediaSessionStub$$ExternalSyntheticLambda58
            @Override // androidx.media3.common.util.Consumer
            public final void accept(Object obj) {
                ((PlayerWrapper) obj).setDeviceMuted(i2, z);
            }
        }));
    }

    @Override // androidx.media3.session.IMediaSession
    public final void setDeviceVolume(IMediaController iMediaController, int i, int i2) {
        if (iMediaController == null || i2 < 0) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 25, sendSessionResultSuccess(new ExoPlayerImpl$$ExternalSyntheticLambda17(i2, 8)));
    }

    @Override // androidx.media3.session.IMediaSession
    public final void setDeviceVolumeWithFlags(IMediaController iMediaController, int i, int i2, int i3) {
        if (iMediaController == null || i2 < 0) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 33, sendSessionResultSuccess(new ExoPlayerImpl$$ExternalSyntheticLambda15(i2, i3, 2)));
    }

    @Override // androidx.media3.session.IMediaSession
    public final void setMediaItemWithResetPosition(IMediaController iMediaController, int i, Bundle bundle, boolean z) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 31, new MediaSessionStub$$ExternalSyntheticLambda72(new MediaSessionStub$$ExternalSyntheticLambda1(new MediaSessionStub$$ExternalSyntheticLambda7(1, MediaItem.fromBundle(bundle), z), 21, new MediaSessionStub$$ExternalSyntheticLambda8(0)), 1));
        } catch (RuntimeException e) {
            Log.w("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public final void setMediaItemWithStartPosition(IMediaController iMediaController, int i, Bundle bundle, long j) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 31, new MediaSessionStub$$ExternalSyntheticLambda72(new MediaSessionStub$$ExternalSyntheticLambda1(new MediaSessionStub$$ExternalSyntheticLambda60(j, MediaItem.fromBundle(bundle)), 21, new MediaSessionStub$$ExternalSyntheticLambda8(0)), 1));
        } catch (RuntimeException e) {
            Log.w("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public final void setMediaItemsWithResetPosition(IMediaController iMediaController, int i, IBinder iBinder, boolean z) {
        if (iMediaController == null || iBinder == null) {
            return;
        }
        try {
            ImmutableList list = BundleListRetriever.getList(iBinder);
            ImmutableList.Builder builder = ImmutableList.builder();
            for (int i2 = 0; i2 < list.size(); i2++) {
                Bundle bundle = (Bundle) list.get(i2);
                bundle.getClass();
                builder.add(MediaItem.fromBundle(bundle));
            }
            queueSessionTaskWithPlayerCommand(iMediaController, i, 20, new MediaSessionStub$$ExternalSyntheticLambda72(new MediaSessionStub$$ExternalSyntheticLambda1(new MediaSessionStub$$ExternalSyntheticLambda7(0, builder.build(), z), 21, new MediaSessionStub$$ExternalSyntheticLambda8(0)), 1));
        } catch (RuntimeException e) {
            Log.w("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public final void setMediaItemsWithStartIndex(IMediaController iMediaController, int i, IBinder iBinder, int i2, long j) {
        if (iMediaController == null || iBinder == null) {
            return;
        }
        if (i2 == -1 || i2 >= 0) {
            try {
                ImmutableList list = BundleListRetriever.getList(iBinder);
                ImmutableList.Builder builder = ImmutableList.builder();
                for (int i3 = 0; i3 < list.size(); i3++) {
                    Bundle bundle = (Bundle) list.get(i3);
                    bundle.getClass();
                    builder.add(MediaItem.fromBundle(bundle));
                }
                queueSessionTaskWithPlayerCommand(iMediaController, i, 20, new MediaSessionStub$$ExternalSyntheticLambda72(new MediaSessionStub$$ExternalSyntheticLambda1(new MediaSessionStub$$ExternalSyntheticLambda18(i2, j, builder.build()), 21, new MediaSessionStub$$ExternalSyntheticLambda8(0)), 1));
            } catch (RuntimeException e) {
                Log.w("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
            }
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public final void setPlayWhenReady(IMediaController iMediaController, int i, boolean z) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 1, sendSessionResultSuccess(new ExoPlayerImpl$$ExternalSyntheticLambda19(3, z)));
    }

    @Override // androidx.media3.session.IMediaSession
    public final void setPlaybackParameters(IMediaController iMediaController, int i, Bundle bundle) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 13, sendSessionResultSuccess(new MediaSessionStub$$ExternalSyntheticLambda29(new PlaybackParameters(bundle.getFloat(PlaybackParameters.FIELD_SPEED, 1.0f), bundle.getFloat(PlaybackParameters.FIELD_PITCH, 1.0f)), 0)));
        } catch (RuntimeException e) {
            Log.w("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public final void setPlaybackSpeed(IMediaController iMediaController, int i, float f) {
        if (iMediaController == null || f <= 0.0f) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 13, sendSessionResultSuccess(new ExoPlayerImpl$$ExternalSyntheticLambda14(f, 2)));
    }

    @Override // androidx.media3.session.IMediaSession
    public final void setPlaylistMetadata(IMediaController iMediaController, int i, Bundle bundle) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 19, sendSessionResultSuccess(new ExoPlayerImpl$$ExternalSyntheticLambda10(MediaMetadata.fromBundle(bundle), 2)));
        } catch (RuntimeException e) {
            Log.w("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public final void setRepeatMode(IMediaController iMediaController, int i, int i2) {
        if (iMediaController == null) {
            return;
        }
        if (i2 == 2 || i2 == 0 || i2 == 1) {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 15, sendSessionResultSuccess(new ExoPlayerImpl$$ExternalSyntheticLambda17(i2, 6)));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public final void setShuffleModeEnabled(IMediaController iMediaController, int i, boolean z) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 14, sendSessionResultSuccess(new ExoPlayerImpl$$ExternalSyntheticLambda19(5, z)));
    }

    @Override // androidx.media3.session.IMediaSession
    public final void setTrackSelectionParameters(IMediaController iMediaController, int i, Bundle bundle) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            queueSessionTaskWithPlayerCommand(iMediaController, i, 29, sendSessionResultSuccess(new MediaSessionStub$$ExternalSyntheticLambda1(this, 0, TrackSelectionParameters.fromBundle(bundle))));
        } catch (RuntimeException e) {
            Log.w("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public final void setVideoSurface(IMediaController iMediaController, int i, Surface surface) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 27, sendSessionResultSuccess(new Snapshot$Companion$$ExternalSyntheticLambda0(21, surface)));
    }

    @Override // androidx.media3.session.IMediaSession
    public final void setVolume(IMediaController iMediaController, int i, float f) {
        if (iMediaController == null || f < 0.0f || f > 1.0f) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 24, sendSessionResultSuccess(new ExoPlayerImpl$$ExternalSyntheticLambda14(f, 3)));
    }

    @Override // androidx.media3.session.IMediaSession
    public final void stop(IMediaController iMediaController, int i) {
        MediaSession$ControllerInfo controller;
        if (iMediaController == null || (controller = this.connectedControllersManager.getController(iMediaController.asBinder())) == null) {
            return;
        }
        queueSessionTaskWithPlayerCommandForControllerInfo(controller, i, 3, sendSessionResultSuccess(new MediaSessionStub$$ExternalSyntheticLambda8(12)));
    }

    @Override // androidx.media3.session.IMediaSession
    public final void connect(IMediaController iMediaController, int i, Bundle bundle) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            ConnectionRequest fromBundle = ConnectionRequest.fromBundle(bundle);
            int callingUid = Binder.getCallingUid();
            int callingPid = Binder.getCallingPid();
            long clearCallingIdentity = Binder.clearCallingIdentity();
            if (callingPid == 0) {
                callingPid = fromBundle.pid;
            }
            try {
                MediaSessionManager.RemoteUserInfo remoteUserInfo = new MediaSessionManager.RemoteUserInfo(callingPid, callingUid, fromBundle.packageName);
                connect(iMediaController, new MediaSession$ControllerInfo(remoteUserInfo, fromBundle.libraryVersion, fromBundle.controllerInterfaceVersion, this.sessionManager.isTrustedForMediaControl(remoteUserInfo), new Controller2Cb(iMediaController, fromBundle.controllerInterfaceVersion), fromBundle.connectionHints));
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        } catch (RuntimeException e) {
            Log.w("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e);
        }
    }
}
