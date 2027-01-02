package androidx.media3.exoplayer.source;

import androidx.media3.common.MediaItem;
import okio.Path;

/* loaded from: classes.dex */
public interface MediaSource$Factory {
    BaseMediaSource createMediaSource(MediaItem mediaItem);

    default void experimentalParseSubtitlesDuringExtraction(boolean z) {
    }

    default void setSubtitleParserFactory(Path.Companion companion) {
    }
}
