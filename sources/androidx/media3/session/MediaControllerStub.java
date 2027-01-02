package androidx.media3.session;

import android.app.PendingIntent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda0;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.media3.common.Player;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.ExoPlayerImpl$$ExternalSyntheticLambda17;
import androidx.media3.exoplayer.ExoPlayerImplInternal$$ExternalSyntheticLambda1;
import androidx.media3.session.PlayerInfo;
import com.google.common.collect.ImmutableList;
import com.sonora.player.library.MediaLibrary$$ExternalSyntheticLambda5;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class MediaControllerStub extends Binder implements IMediaController {
    public final WeakReference controller;

    public interface ControllerTask {
        void run(MediaControllerImplBase mediaControllerImplBase);
    }

    public MediaControllerStub(MediaControllerImplBase mediaControllerImplBase) {
        attachInterface(this, "androidx.media3.session.IMediaController");
        this.controller = new WeakReference(mediaControllerImplBase);
    }

    public static IMediaController asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaController");
        if (queryLocalInterface != null && (queryLocalInterface instanceof IMediaController)) {
            return (IMediaController) queryLocalInterface;
        }
        IMediaController$Stub$Proxy iMediaController$Stub$Proxy = new IMediaController$Stub$Proxy();
        iMediaController$Stub$Proxy.mRemote = iBinder;
        return iMediaController$Stub$Proxy;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    public final void dispatchControllerTaskOnHandler(ControllerTask controllerTask) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            MediaControllerImplBase mediaControllerImplBase = (MediaControllerImplBase) this.controller.get();
            if (mediaControllerImplBase == null) {
                return;
            }
            Util.postOrRun(mediaControllerImplBase.instance.applicationHandler, new MediaLibrary$$ExternalSyntheticLambda5(mediaControllerImplBase, 14, controllerTask));
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final int getSessionInterfaceVersion() {
        SessionToken sessionToken;
        MediaControllerImplBase mediaControllerImplBase = (MediaControllerImplBase) this.controller.get();
        if (mediaControllerImplBase == null || (sessionToken = mediaControllerImplBase.connectedToken) == null) {
            return -1;
        }
        return sessionToken.impl.interfaceVersion;
    }

    @Override // androidx.media3.session.IMediaController
    public final void onAvailableCommandsChangedFromPlayer(int i, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            dispatchControllerTaskOnHandler(new MediaSessionImpl$$ExternalSyntheticLambda16(Player.Commands.fromBundle(bundle)));
        } catch (RuntimeException e) {
            Log.w("MediaControllerStub", "Ignoring malformed Bundle for Commands", e);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public final void onChildrenChanged(int i, String str, int i2, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            Log.w("MediaControllerStub", "onChildrenChanged(): Ignoring empty parentId");
            return;
        }
        if (i2 < 0) {
            ErrorCode$EnumUnboxingLocalUtility.m(i2, "onChildrenChanged(): Ignoring negative itemCount: ", "MediaControllerStub");
            return;
        }
        if (bundle != null) {
            try {
                MediaLibraryService$LibraryParams.fromBundle(bundle);
            } catch (RuntimeException e) {
                Log.w("MediaControllerStub", "Ignoring malformed Bundle for LibraryParams", e);
                return;
            }
        }
        dispatchControllerTaskOnHandler(new DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0(24));
    }

    @Override // androidx.media3.session.IMediaController
    public final void onConnected(int i, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            dispatchControllerTaskOnHandler(new Snapshot$Companion$$ExternalSyntheticLambda0(19, ConnectionState.fromBundle(bundle)));
        } catch (RuntimeException e) {
            Log.w("MediaControllerStub", "Malformed Bundle for ConnectionResult. Disconnected from the session.", e);
            onDisconnected();
        }
    }

    @Override // androidx.media3.session.IMediaController
    public final void onDisconnected() {
        dispatchControllerTaskOnHandler(new DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0(23));
    }

    @Override // androidx.media3.session.IMediaController
    public final void onLibraryResult(int i, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            setControllerFutureResult(i, LibraryResult.fromUnknownBundle(bundle));
        } catch (RuntimeException e) {
            Log.w("MediaControllerStub", "Ignoring malformed Bundle for LibraryResult", e);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public final void onPeriodicSessionPositionInfoChanged(int i, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            dispatchControllerTaskOnHandler(new Snapshot$Companion$$ExternalSyntheticLambda0(18, SessionPositionInfo.fromBundle(bundle)));
        } catch (RuntimeException e) {
            Log.w("MediaControllerStub", "Ignoring malformed Bundle for SessionPositionInfo", e);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public final void onPlayerInfoChanged(int i, Bundle bundle, boolean z) {
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean(PlayerInfo.BundlingExclusions.FIELD_IS_TIMELINE_EXCLUDED, z);
        bundle2.putBoolean(PlayerInfo.BundlingExclusions.FIELD_ARE_CURRENT_TRACKS_EXCLUDED, true);
        onPlayerInfoChangedWithExclusions(i, bundle, bundle2);
    }

    @Override // androidx.media3.session.IMediaController
    public final void onPlayerInfoChangedWithExclusions(int i, Bundle bundle, Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            return;
        }
        try {
            int sessionInterfaceVersion = getSessionInterfaceVersion();
            if (sessionInterfaceVersion == -1) {
                return;
            }
            try {
                dispatchControllerTaskOnHandler(new MediaSessionStub$$ExternalSyntheticLambda1(PlayerInfo.fromBundle(sessionInterfaceVersion, bundle), 13, new PlayerInfo.BundlingExclusions(bundle2.getBoolean(PlayerInfo.BundlingExclusions.FIELD_IS_TIMELINE_EXCLUDED, false), bundle2.getBoolean(PlayerInfo.BundlingExclusions.FIELD_ARE_CURRENT_TRACKS_EXCLUDED, false))));
            } catch (RuntimeException e) {
                Log.w("MediaControllerStub", "Ignoring malformed Bundle for BundlingExclusions", e);
            }
        } catch (RuntimeException e2) {
            Log.w("MediaControllerStub", "Ignoring malformed Bundle for PlayerInfo", e2);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public final void onRenderedFirstFrame(int i) {
        dispatchControllerTaskOnHandler(new DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0(22));
    }

    @Override // androidx.media3.session.IMediaController
    public final void onSessionResult(int i, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            setControllerFutureResult(i, SessionResult.fromBundle(bundle));
        } catch (RuntimeException e) {
            Log.w("MediaControllerStub", "Ignoring malformed Bundle for SessionResult", e);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public final void onSetCustomLayout(int i, List list) {
        if (list == null) {
            return;
        }
        try {
            int sessionInterfaceVersion = getSessionInterfaceVersion();
            if (sessionInterfaceVersion == -1) {
                return;
            }
            ImmutableList.Builder builder = ImmutableList.builder();
            for (int i2 = 0; i2 < list.size(); i2++) {
                Bundle bundle = (Bundle) list.get(i2);
                bundle.getClass();
                builder.add(CommandButton.fromBundle(sessionInterfaceVersion, bundle));
            }
            dispatchControllerTaskOnHandler(new MediaControllerStub$$ExternalSyntheticLambda0(i, builder.build(), 1));
        } catch (RuntimeException e) {
            Log.w("MediaControllerStub", "Ignoring malformed Bundle for CommandButton", e);
        }
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("androidx.media3.session.IMediaController");
        }
        if (i == 1598968902) {
            parcel2.writeString("androidx.media3.session.IMediaController");
            return true;
        }
        if (i == 4001) {
            onChildrenChanged(parcel.readInt(), parcel.readString(), parcel.readInt(), (Bundle) FragmentManager$FragmentIntentSenderContract.access$000(parcel, Bundle.CREATOR));
        } else if (i != 4002) {
            switch (i) {
                case 3001:
                    onConnected(parcel.readInt(), (Bundle) FragmentManager$FragmentIntentSenderContract.access$000(parcel, Bundle.CREATOR));
                    break;
                case 3002:
                    onSessionResult(parcel.readInt(), (Bundle) FragmentManager$FragmentIntentSenderContract.access$000(parcel, Bundle.CREATOR));
                    break;
                case 3003:
                    onLibraryResult(parcel.readInt(), (Bundle) FragmentManager$FragmentIntentSenderContract.access$000(parcel, Bundle.CREATOR));
                    break;
                case 3004:
                    onSetCustomLayout(parcel.readInt(), parcel.createTypedArrayList(Bundle.CREATOR));
                    break;
                case 3005:
                    int readInt = parcel.readInt();
                    Parcelable.Creator creator = Bundle.CREATOR;
                    Bundle bundle = (Bundle) FragmentManager$FragmentIntentSenderContract.access$000(parcel, creator);
                    Bundle bundle2 = (Bundle) FragmentManager$FragmentIntentSenderContract.access$000(parcel, creator);
                    if (bundle != null && bundle2 != null) {
                        try {
                            dispatchControllerTaskOnHandler(new ExoPlayerImpl$$ExternalSyntheticLambda17(readInt, SessionCommand.fromBundle(bundle), bundle2));
                            break;
                        } catch (RuntimeException e) {
                            Log.w("MediaControllerStub", "Ignoring malformed Bundle for SessionCommand", e);
                            break;
                        }
                    } else {
                        Log.w("MediaControllerStub", "Ignoring custom command with null args.");
                        break;
                    }
                case 3006:
                    parcel.readInt();
                    onDisconnected();
                    break;
                case 3007:
                    onPlayerInfoChanged(parcel.readInt(), (Bundle) FragmentManager$FragmentIntentSenderContract.access$000(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                    break;
                case 3008:
                    onPeriodicSessionPositionInfoChanged(parcel.readInt(), (Bundle) FragmentManager$FragmentIntentSenderContract.access$000(parcel, Bundle.CREATOR));
                    break;
                case 3009:
                    onAvailableCommandsChangedFromPlayer(parcel.readInt(), (Bundle) FragmentManager$FragmentIntentSenderContract.access$000(parcel, Bundle.CREATOR));
                    break;
                case 3010:
                    parcel.readInt();
                    Parcelable.Creator creator2 = Bundle.CREATOR;
                    Bundle bundle3 = (Bundle) FragmentManager$FragmentIntentSenderContract.access$000(parcel, creator2);
                    Bundle bundle4 = (Bundle) FragmentManager$FragmentIntentSenderContract.access$000(parcel, creator2);
                    if (bundle3 != null && bundle4 != null) {
                        try {
                            try {
                                dispatchControllerTaskOnHandler(new MediaSessionStub$$ExternalSyntheticLambda1(SessionCommands.fromBundle(bundle3), 14, Player.Commands.fromBundle(bundle4)));
                                break;
                            } catch (RuntimeException e2) {
                                Log.w("MediaControllerStub", "Ignoring malformed Bundle for Commands", e2);
                                break;
                            }
                        } catch (RuntimeException e3) {
                            Log.w("MediaControllerStub", "Ignoring malformed Bundle for SessionCommands", e3);
                            break;
                        }
                    }
                    break;
                case 3011:
                    onRenderedFirstFrame(parcel.readInt());
                    break;
                case 3012:
                    parcel.readInt();
                    if (((Bundle) FragmentManager$FragmentIntentSenderContract.access$000(parcel, Bundle.CREATOR)) == null) {
                        Log.w("MediaControllerStub", "Ignoring null Bundle for extras");
                        break;
                    } else {
                        dispatchControllerTaskOnHandler(new DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0(26));
                        break;
                    }
                case 3013:
                    int readInt2 = parcel.readInt();
                    Parcelable.Creator creator3 = Bundle.CREATOR;
                    onPlayerInfoChangedWithExclusions(readInt2, (Bundle) FragmentManager$FragmentIntentSenderContract.access$000(parcel, creator3), (Bundle) FragmentManager$FragmentIntentSenderContract.access$000(parcel, creator3));
                    break;
                case 3014:
                    parcel.readInt();
                    if (((PendingIntent) FragmentManager$FragmentIntentSenderContract.access$000(parcel, PendingIntent.CREATOR)) == null) {
                        Log.w("MediaControllerStub", "Ignoring null session activity intent");
                        break;
                    } else {
                        dispatchControllerTaskOnHandler(new DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0(25));
                        break;
                    }
                case 3015:
                    parcel.readInt();
                    try {
                        SessionError.fromBundle((Bundle) FragmentManager$FragmentIntentSenderContract.access$000(parcel, Bundle.CREATOR));
                        dispatchControllerTaskOnHandler(new DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0(21));
                        break;
                    } catch (RuntimeException e4) {
                        Log.w("MediaControllerStub", "Ignoring malformed Bundle for SessionError", e4);
                        break;
                    }
                case 3016:
                    int readInt3 = parcel.readInt();
                    ArrayList createTypedArrayList = parcel.createTypedArrayList(Bundle.CREATOR);
                    if (createTypedArrayList != null) {
                        try {
                            int sessionInterfaceVersion = getSessionInterfaceVersion();
                            if (sessionInterfaceVersion == -1) {
                                break;
                            } else {
                                ImmutableList.Builder builder = ImmutableList.builder();
                                for (int i3 = 0; i3 < createTypedArrayList.size(); i3++) {
                                    Bundle bundle5 = (Bundle) createTypedArrayList.get(i3);
                                    bundle5.getClass();
                                    builder.add(CommandButton.fromBundle(sessionInterfaceVersion, bundle5));
                                }
                                dispatchControllerTaskOnHandler(new MediaControllerStub$$ExternalSyntheticLambda0(readInt3, builder.build(), 0));
                                break;
                            }
                        } catch (RuntimeException e5) {
                            Log.w("MediaControllerStub", "Ignoring malformed Bundle for CommandButton", e5);
                            break;
                        }
                    }
                    break;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        } else {
            parcel.readInt();
            String readString = parcel.readString();
            int readInt4 = parcel.readInt();
            Bundle bundle6 = (Bundle) FragmentManager$FragmentIntentSenderContract.access$000(parcel, Bundle.CREATOR);
            if (TextUtils.isEmpty(readString)) {
                Log.w("MediaControllerStub", "onSearchResultChanged(): Ignoring empty query");
            } else if (readInt4 < 0) {
                ErrorCode$EnumUnboxingLocalUtility.m(readInt4, "onSearchResultChanged(): Ignoring negative itemCount: ", "MediaControllerStub");
            } else {
                if (bundle6 != null) {
                    try {
                        MediaLibraryService$LibraryParams.fromBundle(bundle6);
                    } catch (RuntimeException e6) {
                        Log.w("MediaControllerStub", "Ignoring malformed Bundle for LibraryParams", e6);
                    }
                }
                dispatchControllerTaskOnHandler(new DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0(24));
            }
        }
        return true;
    }

    public final void setControllerFutureResult(int i, Object obj) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            MediaControllerImplBase mediaControllerImplBase = (MediaControllerImplBase) this.controller.get();
            if (mediaControllerImplBase == null) {
                return;
            }
            mediaControllerImplBase.sequencedFutureManager.setFutureResult(i, obj);
            mediaControllerImplBase.instance.runOnApplicationLooper(new ExoPlayerImplInternal$$ExternalSyntheticLambda1(i, 3, mediaControllerImplBase));
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }
}
