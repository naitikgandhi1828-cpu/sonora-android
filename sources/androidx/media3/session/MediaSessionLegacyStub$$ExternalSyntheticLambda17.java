package androidx.media3.session;

import android.os.Bundle;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.common.MediaItem;
import androidx.media3.session.MediaSessionLegacyStub;
import com.google.common.util.concurrent.AsyncFunction;
import com.google.common.util.concurrent.DirectExecutor;
import com.google.common.util.concurrent.ImmediateFuture;
import com.google.common.util.concurrent.ListenableFuture;
import com.sonora.player.library.MediaLibrary$$ExternalSyntheticLambda5;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaSessionLegacyStub$$ExternalSyntheticLambda17 implements AsyncFunction, MediaSessionLegacyStub.SessionTask {
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;
    public final /* synthetic */ Object f$3;

    public /* synthetic */ MediaSessionLegacyStub$$ExternalSyntheticLambda17(Object obj, Object obj2, Object obj3, Object obj4) {
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = obj3;
        this.f$3 = obj4;
    }

    @Override // com.google.common.util.concurrent.AsyncFunction
    public ListenableFuture apply(Object obj) {
        Object obj2;
        Boolean bool;
        LibraryResult libraryResult = (LibraryResult) obj;
        if (libraryResult.resultCode != 0 || (obj2 = libraryResult.value) == null || (bool = ((MediaItem) obj2).mediaMetadata.isBrowsable) == null || !bool.booleanValue()) {
            int i = libraryResult.resultCode;
            if (i == 0) {
                i = -3;
            }
            return new ImmediateFuture(LibraryResult.ofError(i));
        }
        MediaSession$ControllerInfo mediaSession$ControllerInfo = (MediaSession$ControllerInfo) this.f$0;
        if (mediaSession$ControllerInfo.libraryVersion != 0) {
            MediaLibraryService$MediaLibrarySession mediaLibraryService$MediaLibrarySession = (MediaLibraryService$MediaLibrarySession) this.f$1;
            mediaLibraryService$MediaLibrarySession.getClass();
            String str = (String) this.f$2;
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException();
            }
            MediaLibrarySessionImpl mediaLibrarySessionImpl = mediaLibraryService$MediaLibrarySession.impl;
            if (!mediaLibrarySessionImpl.isMediaNotificationControllerConnected || !mediaLibrarySessionImpl.isMediaNotificationController(mediaSession$ControllerInfo) || (mediaSession$ControllerInfo = mediaLibrarySessionImpl.getSystemUiControllerInfo()) != null) {
                mediaLibrarySessionImpl.dispatchRemoteControllerTaskWithoutReturn(mediaSession$ControllerInfo, new MediaLibrarySessionImpl$$ExternalSyntheticLambda4(mediaLibrarySessionImpl, str, Integer.MAX_VALUE, (MediaLibraryService$LibraryParams) this.f$3));
            }
        }
        return new ImmediateFuture(new LibraryResult(0, SystemClock.elapsedRealtime(), null, null, null, 1));
    }

    @Override // androidx.media3.session.MediaSessionLegacyStub.SessionTask
    public void run(MediaSession$ControllerInfo mediaSession$ControllerInfo) {
        MediaSessionLegacyStub mediaSessionLegacyStub = (MediaSessionLegacyStub) this.f$0;
        Bundle bundle = (Bundle) this.f$2;
        if (bundle == null) {
            mediaSessionLegacyStub.getClass();
            bundle = Bundle.EMPTY;
        }
        ImmediateFuture onCustomCommandOnHandler = mediaSessionLegacyStub.sessionImpl.onCustomCommandOnHandler(mediaSession$ControllerInfo, (SessionCommand) this.f$1, bundle);
        ResultReceiver resultReceiver = (ResultReceiver) this.f$3;
        if (resultReceiver != null) {
            onCustomCommandOnHandler.addListener(new MediaLibrary$$ExternalSyntheticLambda5(onCustomCommandOnHandler, 20, resultReceiver), DirectExecutor.INSTANCE);
        }
    }
}
