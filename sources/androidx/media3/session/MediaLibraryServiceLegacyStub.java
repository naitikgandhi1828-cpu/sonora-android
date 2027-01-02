package androidx.media3.session;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.compose.ui.draw.DrawResult;
import androidx.emoji2.text.MetadataRepo;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.common.util.Util$$ExternalSyntheticLambda3;
import androidx.media3.extractor.VorbisUtil$Mode;
import androidx.media3.session.legacy.MediaBrowserServiceCompat;
import androidx.media3.session.legacy.MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26;
import androidx.media3.session.legacy.MediaBrowserServiceCompat$ServiceBinderImpl$4;
import androidx.media3.session.legacy.MediaSessionCompat$Token;
import androidx.media3.session.legacy.MediaSessionManager;
import com.google.android.gms.auth.zzh;
import com.google.android.gms.tasks.zzi;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import com.google.common.util.concurrent.DirectExecutor;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.sonora.player.library.MediaLibrary$$ExternalSyntheticLambda5;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class MediaLibraryServiceLegacyStub extends MediaBrowserServiceCompat {
    public final DrawResult browserLegacyCbForBroadcast = new DrawResult(this);
    public final MetadataRepo connectedControllersManager;
    public final MediaLibrarySessionImpl librarySessionImpl;
    public final MediaSessionManager manager;
    public final MediaLibrarySessionImpl sessionImpl;

    public final class BrowserLegacyCb implements MediaSession$ControllerCb {
        public final MediaSessionManager.RemoteUserInfo remoteUserInfo;
        public final Object lock = new Object();
        public final ArrayList searchRequests = new ArrayList();

        public BrowserLegacyCb(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            this.remoteUserInfo = remoteUserInfo;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BrowserLegacyCb)) {
                return false;
            }
            MediaSessionManager.RemoteUserInfo remoteUserInfo = ((BrowserLegacyCb) obj).remoteUserInfo;
            int i = Util.SDK_INT;
            return Objects.equals(this.remoteUserInfo, remoteUserInfo);
        }

        public final int hashCode() {
            return Objects.hash(this.remoteUserInfo);
        }

        @Override // androidx.media3.session.MediaSession$ControllerCb
        public final void onChildrenChanged(int i, int i2, MediaLibraryService$LibraryParams mediaLibraryService$LibraryParams, String str) {
            Bundle bundle = mediaLibraryService$LibraryParams != null ? mediaLibraryService$LibraryParams.extras : null;
            if (bundle == null) {
                bundle = Bundle.EMPTY;
            }
            Bundle bundle2 = bundle;
            MediaLibraryServiceLegacyStub mediaLibraryServiceLegacyStub = MediaLibraryServiceLegacyStub.this;
            MediaSessionManager.RemoteUserInfo remoteUserInfo = this.remoteUserInfo;
            if (remoteUserInfo == null) {
                throw new IllegalArgumentException("remoteUserInfo cannot be null in notifyChildrenChanged");
            }
            if (str == null) {
                throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
            }
            if (bundle2 == null) {
                throw new IllegalArgumentException("options cannot be null in notifyChildrenChanged");
            }
            MediaBrowserServiceCompat.MediaBrowserServiceImplApi28 mediaBrowserServiceImplApi28 = mediaLibraryServiceLegacyStub.mImpl;
            mediaBrowserServiceImplApi28.getClass();
            ((MediaBrowserServiceCompat) mediaBrowserServiceImplApi28.mCallbackHandler).mHandler.post(new MediaBrowserServiceCompat$ServiceBinderImpl$4(mediaBrowserServiceImplApi28, remoteUserInfo, str, bundle2, 1));
        }
    }

    public static SettableFuture $r8$lambda$cHHIiTjJV9qSpnyj3Tf9csEXph0(MediaLibraryServiceLegacyStub mediaLibraryServiceLegacyStub, LibraryResult libraryResult) {
        Object obj;
        mediaLibraryServiceLegacyStub.getClass();
        Log.checkNotNull(libraryResult, "LibraryResult must not be null");
        SettableFuture create = SettableFuture.create();
        if (libraryResult.resultCode != 0 || (obj = libraryResult.value) == null) {
            create.set(null);
        } else {
            ImmutableList immutableList = (ImmutableList) obj;
            if (immutableList.isEmpty()) {
                create.set(new ArrayList());
            } else {
                ArrayList arrayList = new ArrayList();
                MediaLibrary$$ExternalSyntheticLambda5 mediaLibrary$$ExternalSyntheticLambda5 = new MediaLibrary$$ExternalSyntheticLambda5(create, 16, arrayList);
                DirectExecutor directExecutor = DirectExecutor.INSTANCE;
                create.addListener(mediaLibrary$$ExternalSyntheticLambda5, directExecutor);
                ConnectedControllersManager$$ExternalSyntheticLambda2 connectedControllersManager$$ExternalSyntheticLambda2 = new ConnectedControllersManager$$ExternalSyntheticLambda2(mediaLibraryServiceLegacyStub, new AtomicInteger(0), immutableList, arrayList, create, 2);
                for (int i = 0; i < immutableList.size(); i++) {
                    MediaMetadata mediaMetadata = ((MediaItem) immutableList.get(i)).mediaMetadata;
                    if (mediaMetadata.artworkData == null) {
                        arrayList.add(null);
                        connectedControllersManager$$ExternalSyntheticLambda2.run();
                    } else {
                        ListenableFuture decodeBitmap = mediaLibraryServiceLegacyStub.librarySessionImpl.bitmapLoader.decodeBitmap(mediaMetadata.artworkData);
                        arrayList.add(decodeBitmap);
                        decodeBitmap.addListener(connectedControllersManager$$ExternalSyntheticLambda2, directExecutor);
                    }
                }
            }
        }
        return create;
    }

    public MediaLibraryServiceLegacyStub(MediaLibrarySessionImpl mediaLibrarySessionImpl) {
        this.manager = MediaSessionManager.getSessionManager(mediaLibrarySessionImpl.context);
        this.sessionImpl = mediaLibrarySessionImpl;
        this.connectedControllersManager = new MetadataRepo(mediaLibrarySessionImpl);
        this.librarySessionImpl = mediaLibrarySessionImpl;
    }

    public final MetadataRepo getConnectedControllersManager() {
        return this.connectedControllersManager;
    }

    public final MediaSession$ControllerInfo getCurrentController() {
        MediaSessionManager.RemoteUserInfo remoteUserInfo;
        MediaBrowserServiceCompat.MediaBrowserServiceImplApi28 mediaBrowserServiceImplApi28 = this.mImpl;
        mediaBrowserServiceImplApi28.getClass();
        MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
        MediaBrowserServiceCompat.ConnectionRecord connectionRecord = mediaBrowserServiceCompat.mCurConnection;
        if (connectionRecord == null) {
            throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
        }
        if (connectionRecord == mediaBrowserServiceCompat.mConnectionFromFwk) {
            MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26 mediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26 = (MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26) mediaBrowserServiceImplApi28.mCallbackFwk;
            mediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26.getClass();
            remoteUserInfo = new MediaSessionManager.RemoteUserInfo(mediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26.getCurrentBrowserInfo());
        } else {
            remoteUserInfo = connectionRecord.browserInfo;
        }
        return this.connectedControllersManager.getController(remoteUserInfo);
    }

    public final void initialize(MediaSessionCompat$Token mediaSessionCompat$Token) {
        attachBaseContext(this.sessionImpl.context);
        onCreate();
        if (mediaSessionCompat$Token == null) {
            throw new IllegalArgumentException("Session token may not be null");
        }
        if (this.mSession != null) {
            throw new IllegalStateException("The session token has already been set");
        }
        this.mSession = mediaSessionCompat$Token;
        MediaBrowserServiceCompat.MediaBrowserServiceImplApi28 mediaBrowserServiceImplApi28 = this.mImpl;
        mediaBrowserServiceImplApi28.getClass();
        ((MediaBrowserServiceCompat) mediaBrowserServiceImplApi28.mCallbackHandler).mHandler.postOrRun(new zzi(4, (Object) mediaBrowserServiceImplApi28, (Object) mediaSessionCompat$Token, false));
    }

    @Override // androidx.media3.session.legacy.MediaBrowserServiceCompat
    public final zzh onGetRoot(String str, int i, Bundle bundle) {
        MediaSessionManager.RemoteUserInfo remoteUserInfo;
        zzh zzhVar;
        MediaSession$ControllerInfo currentController;
        LibraryResult libraryResult;
        Object obj;
        Bundle bundle2;
        MediaBrowserServiceCompat.MediaBrowserServiceImplApi28 mediaBrowserServiceImplApi28 = this.mImpl;
        mediaBrowserServiceImplApi28.getClass();
        MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
        MediaBrowserServiceCompat.ConnectionRecord connectionRecord = mediaBrowserServiceCompat.mCurConnection;
        if (connectionRecord == null) {
            throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
        }
        if (connectionRecord == mediaBrowserServiceCompat.mConnectionFromFwk) {
            MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26 mediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26 = (MediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26) mediaBrowserServiceImplApi28.mCallbackFwk;
            mediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26.getClass();
            remoteUserInfo = new MediaSessionManager.RemoteUserInfo(mediaBrowserServiceCompat$MediaBrowserServiceImplApi26$MediaBrowserServiceApi26.getCurrentBrowserInfo());
        } else {
            remoteUserInfo = connectionRecord.browserInfo;
        }
        Bundle bundle3 = bundle != null ? bundle : Bundle.EMPTY;
        boolean isTrustedForMediaControl = this.manager.isTrustedForMediaControl(remoteUserInfo);
        BrowserLegacyCb browserLegacyCb = new BrowserLegacyCb(remoteUserInfo);
        int i2 = LegacyConversions.$r8$clinit;
        Math.max(0, bundle3.getInt("androidx.media.utils.MediaBrowserCompat.extras.CUSTOM_BROWSER_ACTION_LIMIT", 0));
        MediaSession$ControllerInfo mediaSession$ControllerInfo = new MediaSession$ControllerInfo(remoteUserInfo, 0, 0, isTrustedForMediaControl, browserLegacyCb, bundle3);
        AtomicReference atomicReference = new AtomicReference();
        VorbisUtil$Mode vorbisUtil$Mode = new VorbisUtil$Mode();
        Util.postOrRun(this.sessionImpl.applicationHandler, new MediaSessionStub$$ExternalSyntheticLambda3(this, atomicReference, mediaSession$ControllerInfo, vorbisUtil$Mode));
        try {
            vorbisUtil$Mode.block();
            MediaSession$ConnectionResult mediaSession$ConnectionResult = (MediaSession$ConnectionResult) atomicReference.get();
            mediaSession$ConnectionResult.getClass();
            this.connectedControllersManager.addController(remoteUserInfo, mediaSession$ControllerInfo, mediaSession$ConnectionResult.availableSessionCommands, mediaSession$ConnectionResult.availablePlayerCommands);
            zzhVar = MediaUtils.defaultBrowserRoot;
        } catch (InterruptedException e) {
            Log.e("MSSLegacyStub", "Couldn't get a result from onConnect", e);
            zzhVar = null;
        }
        if (zzhVar == null || (currentController = getCurrentController()) == null || !getConnectedControllersManager().isSessionCommandAvailable(currentController, 50000)) {
            return null;
        }
        MediaLibrarySessionImpl mediaLibrarySessionImpl = this.librarySessionImpl;
        MediaLibraryService$LibraryParams convertToLibraryParams = LegacyConversions.convertToLibraryParams(mediaLibrarySessionImpl.context, bundle);
        AtomicReference atomicReference2 = new AtomicReference();
        VorbisUtil$Mode vorbisUtil$Mode2 = new VorbisUtil$Mode();
        Util.postOrRun(mediaLibrarySessionImpl.getApplicationHandler(), new ConnectedControllersManager$$ExternalSyntheticLambda2(this, atomicReference2, currentController, convertToLibraryParams, vorbisUtil$Mode2, 1));
        try {
            vorbisUtil$Mode2.block();
            libraryResult = (LibraryResult) ((ListenableFuture) atomicReference2.get()).get();
            Log.checkNotNull(libraryResult, "LibraryResult must not be null");
        } catch (InterruptedException | CancellationException | ExecutionException e2) {
            Log.e("MLSLegacyStub", "Couldn't get a result from onGetLibraryRoot", e2);
            libraryResult = null;
        }
        if (libraryResult == null || libraryResult.resultCode != 0 || (obj = libraryResult.value) == null) {
            if (libraryResult == null || libraryResult.resultCode == 0) {
                return MediaUtils.defaultBrowserRoot;
            }
            return null;
        }
        MediaLibraryService$LibraryParams mediaLibraryService$LibraryParams = libraryResult.params;
        if (mediaLibraryService$LibraryParams == null) {
            bundle2 = new Bundle();
        } else if (mediaLibraryService$LibraryParams == null) {
            bundle2 = null;
        } else {
            Bundle bundle4 = mediaLibraryService$LibraryParams.extras;
            bundle2 = new Bundle(bundle4);
            if (bundle4.containsKey("androidx.media3.session.LibraryParams.Extras.KEY_ROOT_CHILDREN_BROWSABLE_ONLY")) {
                boolean z = bundle4.getBoolean("androidx.media3.session.LibraryParams.Extras.KEY_ROOT_CHILDREN_BROWSABLE_ONLY", false);
                bundle2.remove("androidx.media3.session.LibraryParams.Extras.KEY_ROOT_CHILDREN_BROWSABLE_ONLY");
                bundle2.putInt("androidx.media.MediaBrowserCompat.Extras.KEY_ROOT_CHILDREN_SUPPORTED_FLAGS", z ? 1 : 3);
            }
            bundle2.putBoolean("android.service.media.extra.RECENT", mediaLibraryService$LibraryParams.isRecent);
            bundle2.putBoolean("android.service.media.extra.OFFLINE", mediaLibraryService$LibraryParams.isOffline);
            bundle2.putBoolean("android.service.media.extra.SUGGESTED", mediaLibraryService$LibraryParams.isSuggested);
        }
        boolean isSessionCommandAvailable = getConnectedControllersManager().isSessionCommandAvailable(currentController, 50005);
        bundle2.getClass();
        bundle2.putBoolean("android.media.browse.SEARCH_SUPPORTED", isSessionCommandAvailable);
        RegularImmutableList regularImmutableList = mediaLibrarySessionImpl.commandButtonsForMediaItems;
        if (!regularImmutableList.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            for (int i3 = 0; i3 < regularImmutableList.size(); i3++) {
                CommandButton commandButton = (CommandButton) regularImmutableList.get(i3);
                SessionCommand sessionCommand = commandButton.sessionCommand;
                if (sessionCommand != null && sessionCommand.commandCode == 0) {
                    Bundle bundle5 = new Bundle();
                    SessionCommand sessionCommand2 = commandButton.sessionCommand;
                    if (sessionCommand2 != null) {
                        bundle5.putString("androidx.media.utils.extras.KEY_CUSTOM_BROWSER_ACTION_ID", sessionCommand2.customAction);
                    }
                    bundle5.putString("androidx.media.utils.extras.KEY_CUSTOM_BROWSER_ACTION_LABEL", commandButton.displayName.toString());
                    Uri uri = commandButton.iconUri;
                    if (uri != null) {
                        bundle5.putString("androidx.media.utils.extras.KEY_CUSTOM_BROWSER_ACTION_ICON_URI", uri.toString());
                    }
                    Bundle bundle6 = commandButton.extras;
                    if (!bundle6.isEmpty()) {
                        bundle5.putBundle("androidx.media.utils.extras.KEY_CUSTOM_BROWSER_ACTION_EXTRAS", bundle6);
                    }
                    arrayList.add(bundle5);
                }
            }
            if (!arrayList.isEmpty()) {
                bundle2.putParcelableArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ROOT_LIST", arrayList);
            }
        }
        return new zzh(((MediaItem) obj).mediaId, 1, bundle2);
    }

    @Override // androidx.media3.session.legacy.MediaBrowserServiceCompat
    public final void onLoadChildren(String str, MediaBrowserServiceCompat.Result result, Bundle bundle) {
        MediaSession$ControllerInfo currentController = getCurrentController();
        if (currentController == null) {
            result.sendResult(null);
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            result.detach();
            Util.postOrRun(this.librarySessionImpl.applicationHandler, new ConnectedControllersManager$$ExternalSyntheticLambda2(this, currentController, result, bundle, str, 4));
        } else {
            Log.w("MLSLegacyStub", "onLoadChildren(): Ignoring empty parentId from " + currentController);
            result.sendResult(null);
        }
    }

    @Override // androidx.media3.session.legacy.MediaBrowserServiceCompat
    public final void onLoadItem(String str, MediaBrowserServiceCompat.Result result) {
        MediaSession$ControllerInfo currentController = getCurrentController();
        if (currentController == null) {
            result.sendResult(null);
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            result.detach();
            Util.postOrRun(this.librarySessionImpl.applicationHandler, new MediaSessionStub$$ExternalSyntheticLambda3(this, currentController, result, str, 4));
        } else {
            Log.w("MLSLegacyStub", "Ignoring empty itemId from " + currentController);
            result.sendResult(null);
        }
    }

    @Override // androidx.media3.session.legacy.MediaBrowserServiceCompat
    public final void onUnsubscribe(String str) {
        MediaSession$ControllerInfo currentController = getCurrentController();
        if (currentController == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            Util.postOrRun(this.librarySessionImpl.applicationHandler, new Util$$ExternalSyntheticLambda3(this, currentController, str, 8));
            return;
        }
        Log.w("MLSLegacyStub", "onUnsubscribe(): Ignoring empty id from " + currentController);
    }
}
