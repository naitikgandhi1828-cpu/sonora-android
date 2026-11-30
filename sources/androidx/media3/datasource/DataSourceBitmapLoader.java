package androidx.media3.datasource;

import android.net.Uri;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.common.util.BitmapLoader;
import androidx.media3.common.util.Log;
import androidx.media3.exoplayer.ExoPlayer$Builder$$ExternalSyntheticLambda4;
import coil.util.Contexts;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.google.common.util.concurrent.MoreExecutors$ListeningDecorator;
import com.sonora.player.audio.PlaybackService;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class DataSourceBitmapLoader implements BitmapLoader {
    public static final Supplier DEFAULT_EXECUTOR_SERVICE = Contexts.memoize(new ExoPlayer$Builder$$ExternalSyntheticLambda4(1));
    public final LoaderManagerImpl dataSourceFactory;
    public final ListeningExecutorService listeningExecutorService;
    public final int maximumOutputDimension;

    public DataSourceBitmapLoader(PlaybackService playbackService) {
        ListeningExecutorService listeningExecutorService = (ListeningExecutorService) DEFAULT_EXECUTOR_SERVICE.get();
        Log.checkStateNotNull(listeningExecutorService);
        LoaderManagerImpl loaderManagerImpl = new LoaderManagerImpl(playbackService, 23);
        this.listeningExecutorService = listeningExecutorService;
        this.dataSourceFactory = loaderManagerImpl;
        this.maximumOutputDimension = -1;
    }

    @Override // androidx.media3.common.util.BitmapLoader
    public final ListenableFuture decodeBitmap(byte[] bArr) {
        return ((MoreExecutors$ListeningDecorator) this.listeningExecutorService).submit((Callable) new DataSourceBitmapLoader$$ExternalSyntheticLambda1(this, bArr, 0));
    }

    @Override // androidx.media3.common.util.BitmapLoader
    public final ListenableFuture loadBitmap(Uri uri) {
        return ((MoreExecutors$ListeningDecorator) this.listeningExecutorService).submit((Callable) new DataSourceBitmapLoader$$ExternalSyntheticLambda1(this, uri, 1));
    }
}
