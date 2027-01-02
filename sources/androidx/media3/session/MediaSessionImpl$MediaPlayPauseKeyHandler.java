package androidx.media3.session;

import android.os.Handler;
import android.os.Looper;
import androidx.media3.common.util.Util$$ExternalSyntheticLambda3;

/* loaded from: classes.dex */
public final class MediaSessionImpl$MediaPlayPauseKeyHandler extends Handler {
    public Util$$ExternalSyntheticLambda3 playPauseTask;
    public final /* synthetic */ MediaLibrarySessionImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaSessionImpl$MediaPlayPauseKeyHandler(MediaLibrarySessionImpl mediaLibrarySessionImpl, Looper looper) {
        super(looper);
        this.this$0 = mediaLibrarySessionImpl;
    }
}
