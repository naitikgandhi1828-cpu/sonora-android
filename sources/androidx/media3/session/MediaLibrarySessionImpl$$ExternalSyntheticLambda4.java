package androidx.media3.session;

import java.util.Collection;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaLibrarySessionImpl$$ExternalSyntheticLambda4 implements MediaSessionImpl$RemoteControllerTask {
    public final /* synthetic */ MediaLibrarySessionImpl f$0;
    public final /* synthetic */ String f$1;
    public final /* synthetic */ int f$2;
    public final /* synthetic */ MediaLibraryService$LibraryParams f$3;

    public /* synthetic */ MediaLibrarySessionImpl$$ExternalSyntheticLambda4(MediaLibrarySessionImpl mediaLibrarySessionImpl, String str, int i, MediaLibraryService$LibraryParams mediaLibraryService$LibraryParams) {
        this.f$0 = mediaLibrarySessionImpl;
        this.f$1 = str;
        this.f$2 = i;
        this.f$3 = mediaLibraryService$LibraryParams;
    }

    @Override // androidx.media3.session.MediaSessionImpl$RemoteControllerTask
    public final void run(MediaSession$ControllerCb mediaSession$ControllerCb, int i) {
        Collection collection = (Collection) this.f$0.controllerToSubscribedParentIds.asMap().get(mediaSession$ControllerCb);
        if (collection != null) {
            String str = this.f$1;
            if (collection.contains(str)) {
                mediaSession$ControllerCb.onChildrenChanged(i, this.f$2, this.f$3, str);
            }
        }
    }
}
