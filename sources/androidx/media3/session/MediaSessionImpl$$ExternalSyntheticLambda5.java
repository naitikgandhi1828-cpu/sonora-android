package androidx.media3.session;

import androidx.compose.foundation.layout.OffsetKt;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Collection;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaSessionImpl$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MediaLibrarySessionImpl f$0;
    public final /* synthetic */ MediaSession$ControllerInfo f$1;

    public /* synthetic */ MediaSessionImpl$$ExternalSyntheticLambda5(MediaLibrarySessionImpl mediaLibrarySessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        this.$r8$classId = i;
        this.f$0 = mediaLibrarySessionImpl;
        this.f$1 = mediaSession$ControllerInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.f$0.sessionStub.queueSessionTaskWithPlayerCommandForControllerInfo(this.f$1, Integer.MIN_VALUE, 1, MediaSessionStub.sendSessionResultSuccess(new MediaSessionStub$$ExternalSyntheticLambda8(1)));
                break;
            case 1:
                MediaLibrarySessionImpl mediaLibrarySessionImpl = this.f$0;
                if (!mediaLibrarySessionImpl.isReleased()) {
                    MediaSession$ControllerInfo mediaSession$ControllerInfo = this.f$1;
                    MediaSession$ControllerCb mediaSession$ControllerCb = mediaSession$ControllerInfo.controllerCb;
                    mediaSession$ControllerCb.getClass();
                    HashMultimap hashMultimap = mediaLibrarySessionImpl.controllerToSubscribedParentIds;
                    Collection collection = (Collection) hashMultimap.map.get(mediaSession$ControllerCb);
                    if (collection == null) {
                        collection = hashMultimap.createCollection();
                    }
                    UnmodifiableIterator it = ImmutableSet.copyOf(hashMultimap.wrapCollection(mediaSession$ControllerCb, collection)).iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        MediaSession$ControllerCb mediaSession$ControllerCb2 = mediaSession$ControllerInfo.controllerCb;
                        mediaSession$ControllerCb2.getClass();
                        mediaLibrarySessionImpl.parentIdToSubscribedControllers.remove(str, mediaSession$ControllerInfo);
                        hashMultimap.remove(mediaSession$ControllerCb2, str);
                    }
                    if (mediaLibrarySessionImpl.isMediaNotificationControllerConnected) {
                        if (!MediaLibrarySessionImpl.isSystemUiController(mediaSession$ControllerInfo)) {
                            if (mediaLibrarySessionImpl.isMediaNotificationController(mediaSession$ControllerInfo)) {
                                mediaLibrarySessionImpl.isMediaNotificationControllerConnected = false;
                            }
                        }
                    }
                    mediaLibrarySessionImpl.callback$1.getClass();
                    break;
                }
                break;
            case 2:
                this.f$0.sessionStub.queueSessionTaskWithPlayerCommandForControllerInfo(this.f$1, Integer.MIN_VALUE, 7, MediaSessionStub.sendSessionResultSuccess(new MediaSessionStub$$ExternalSyntheticLambda8(5)));
                break;
            case 3:
                this.f$0.sessionStub.queueSessionTaskWithPlayerCommandForControllerInfo(this.f$1, Integer.MIN_VALUE, 12, MediaSessionStub.sendSessionResultSuccess(new MediaSessionStub$$ExternalSyntheticLambda8(7)));
                break;
            case 4:
                this.f$0.sessionStub.queueSessionTaskWithPlayerCommandForControllerInfo(this.f$1, Integer.MIN_VALUE, 11, MediaSessionStub.sendSessionResultSuccess(new MediaSessionStub$$ExternalSyntheticLambda8(4)));
                break;
            case OffsetKt.Right /* 5 */:
                this.f$0.sessionStub.queueSessionTaskWithPlayerCommandForControllerInfo(this.f$1, Integer.MIN_VALUE, 3, MediaSessionStub.sendSessionResultSuccess(new MediaSessionStub$$ExternalSyntheticLambda8(12)));
                break;
            case OffsetKt.End /* 6 */:
                MediaSessionStub mediaSessionStub = this.f$0.sessionStub;
                MediaSession$ControllerInfo mediaSession$ControllerInfo2 = this.f$1;
                mediaSessionStub.getClass();
                mediaSessionStub.queueSessionTaskWithPlayerCommandForControllerInfo(mediaSession$ControllerInfo2, Integer.MIN_VALUE, 1, MediaSessionStub.sendSessionResultSuccess(new MediaSessionStub$$ExternalSyntheticLambda1(mediaSessionStub, 18, mediaSession$ControllerInfo2)));
                break;
            case 7:
                MediaSessionStub mediaSessionStub2 = this.f$0.sessionStub;
                MediaSession$ControllerInfo mediaSession$ControllerInfo3 = this.f$1;
                mediaSessionStub2.getClass();
                mediaSessionStub2.queueSessionTaskWithPlayerCommandForControllerInfo(mediaSession$ControllerInfo3, Integer.MIN_VALUE, 1, MediaSessionStub.sendSessionResultSuccess(new MediaSessionStub$$ExternalSyntheticLambda1(mediaSessionStub2, 18, mediaSession$ControllerInfo3)));
                break;
            case 8:
                this.f$0.sessionStub.queueSessionTaskWithPlayerCommandForControllerInfo(this.f$1, Integer.MIN_VALUE, 1, MediaSessionStub.sendSessionResultSuccess(new MediaSessionStub$$ExternalSyntheticLambda8(1)));
                break;
            default:
                this.f$0.sessionStub.queueSessionTaskWithPlayerCommandForControllerInfo(this.f$1, Integer.MIN_VALUE, 9, MediaSessionStub.sendSessionResultSuccess(new MediaSessionStub$$ExternalSyntheticLambda8(8)));
                break;
        }
    }
}
