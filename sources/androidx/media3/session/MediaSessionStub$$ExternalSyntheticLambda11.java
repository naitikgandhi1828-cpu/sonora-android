package androidx.media3.session;

import androidx.media3.common.BundleListRetriever;
import androidx.media3.common.MediaItem;
import androidx.media3.session.MediaControllerImplBase;
import androidx.media3.session.MediaSessionStub;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaSessionStub$$ExternalSyntheticLambda11 implements MediaControllerImplBase.RemoteSessionTask, MediaSessionStub.SessionTask {
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ int f$1;
    public final /* synthetic */ int f$2;
    public final /* synthetic */ Object f$3;

    public /* synthetic */ MediaSessionStub$$ExternalSyntheticLambda11(int i, int i2, MediaLibraryService$LibraryParams mediaLibraryService$LibraryParams, String str) {
        this.f$0 = str;
        this.f$1 = i;
        this.f$2 = i2;
        this.f$3 = mediaLibraryService$LibraryParams;
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public void run(IMediaSession iMediaSession, int i) {
        MediaControllerImplBase mediaControllerImplBase = (MediaControllerImplBase) this.f$0;
        mediaControllerImplBase.getClass();
        ImmutableList.Builder builder = ImmutableList.builder();
        int i2 = 0;
        while (true) {
            List list = (List) this.f$3;
            if (i2 >= list.size()) {
                break;
            }
            builder.add(((MediaItem) list.get(i2)).toBundle(true));
            i2++;
        }
        BundleListRetriever bundleListRetriever = new BundleListRetriever(builder.build());
        SessionToken sessionToken = mediaControllerImplBase.connectedToken;
        sessionToken.getClass();
        int i3 = sessionToken.impl.interfaceVersion;
        int i4 = this.f$1;
        int i5 = this.f$2;
        if (i3 >= 2) {
            iMediaSession.replaceMediaItems(mediaControllerImplBase.controllerStub, i, i4, i5, bundleListRetriever);
            return;
        }
        MediaControllerStub mediaControllerStub = mediaControllerImplBase.controllerStub;
        iMediaSession.addMediaItemsWithIndex(mediaControllerStub, i, i5, bundleListRetriever);
        iMediaSession.removeMediaItems(mediaControllerStub, i, i4, i5);
    }

    public /* synthetic */ MediaSessionStub$$ExternalSyntheticLambda11(MediaControllerImplBase mediaControllerImplBase, List list, int i, int i2) {
        this.f$0 = mediaControllerImplBase;
        this.f$3 = list;
        this.f$1 = i;
        this.f$2 = i2;
    }

    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public Object run(MediaLibrarySessionImpl mediaLibrarySessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        return mediaLibrarySessionImpl.onGetChildrenOnHandler(mediaSession$ControllerInfo, (String) this.f$0, this.f$1, this.f$2, (MediaLibraryService$LibraryParams) this.f$3);
    }
}
