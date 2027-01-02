package androidx.media3.exoplayer.video;

import okio.Path;

/* loaded from: classes.dex */
public interface VideoSink$Listener {
    public static final Path.Companion NO_OP = new Path.Companion(3);

    void onFirstFrameRendered();

    void onFrameDropped();
}
