package androidx.media3.session;

import androidx.media3.common.MediaItem;
import androidx.media3.session.MediaSessionStub;
import com.google.common.collect.ImmutableList;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaSessionStub$$ExternalSyntheticLambda20 implements MediaSessionStub.SessionTask {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MediaItem f$0;

    public /* synthetic */ MediaSessionStub$$ExternalSyntheticLambda20(int i, MediaItem mediaItem) {
        this.$r8$classId = i;
        this.f$0 = mediaItem;
    }

    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public final Object run(MediaLibrarySessionImpl mediaLibrarySessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        switch (this.$r8$classId) {
        }
        return mediaLibrarySessionImpl.onAddMediaItemsOnHandler(mediaSession$ControllerInfo, ImmutableList.of((Object) this.f$0));
    }
}
