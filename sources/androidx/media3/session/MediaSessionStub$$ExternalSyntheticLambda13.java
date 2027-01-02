package androidx.media3.session;

import androidx.media3.session.MediaSessionStub;
import com.google.common.collect.RegularImmutableList;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaSessionStub$$ExternalSyntheticLambda13 implements MediaSessionStub.SessionTask {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ RegularImmutableList f$0;

    public /* synthetic */ MediaSessionStub$$ExternalSyntheticLambda13(int i, RegularImmutableList regularImmutableList) {
        this.$r8$classId = i;
        this.f$0 = regularImmutableList;
    }

    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public final Object run(MediaLibrarySessionImpl mediaLibrarySessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        switch (this.$r8$classId) {
        }
        return mediaLibrarySessionImpl.onAddMediaItemsOnHandler(mediaSession$ControllerInfo, this.f$0);
    }
}
