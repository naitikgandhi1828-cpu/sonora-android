package androidx.media3.exoplayer.source;

import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.decoder.DecoderInputBuffer;

/* loaded from: classes.dex */
public interface SampleStream {
    boolean isReady();

    void maybeThrowError();

    int readData(LoaderManagerImpl loaderManagerImpl, DecoderInputBuffer decoderInputBuffer, int i);

    int skipData(long j);
}
