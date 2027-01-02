package androidx.media3.exoplayer.video;

import androidx.media3.common.Format;

/* loaded from: classes.dex */
public final class VideoSink$VideoSinkException extends Exception {
    public final Format format;

    public VideoSink$VideoSinkException(Exception exc, Format format) {
        super(exc);
        this.format = format;
    }
}
