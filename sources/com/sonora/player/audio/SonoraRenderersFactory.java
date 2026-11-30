package com.sonora.player.audio;

import android.content.Context;
import android.os.Handler;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.Log;
import androidx.media3.exoplayer.BaseRenderer;
import androidx.media3.exoplayer.ExoPlayerImpl;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import androidx.media3.exoplayer.audio.MediaCodecAudioRenderer;
import androidx.media3.exoplayer.image.ImageDecoder$Factory;
import androidx.media3.exoplayer.image.ImageRenderer;
import androidx.media3.exoplayer.metadata.MetadataRenderer;
import androidx.media3.exoplayer.text.TextRenderer;
import androidx.media3.exoplayer.video.MediaCodecVideoRenderer;
import androidx.media3.exoplayer.video.spherical.CameraMotionRenderer;
import coil.ImageLoader$Builder;
import com.google.android.gms.common.wrappers.PackageManagerWrapper;
import com.google.android.gms.tasks.zzr;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SonoraRenderersFactory {
    public final PackageManagerWrapper codecAdapterFactory;
    public final Context context;
    public boolean enableDecoderFallback;
    public final SonoraAudioProcessor processor;
    public final boolean withTaps;

    public SonoraRenderersFactory(Context context, SonoraAudioProcessor sonoraAudioProcessor, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.codecAdapterFactory = new PackageManagerWrapper(context, false);
        this.processor = sonoraAudioProcessor;
        this.withTaps = z;
        this.enableDecoderFallback = true;
    }

    public final BaseRenderer[] createRenderers(Handler handler, ExoPlayerImpl.ComponentListener componentListener, ExoPlayerImpl.ComponentListener componentListener2, ExoPlayerImpl.ComponentListener componentListener3, ExoPlayerImpl.ComponentListener componentListener4) {
        ArrayList arrayList = new ArrayList();
        boolean z = this.enableDecoderFallback;
        PackageManagerWrapper packageManagerWrapper = this.codecAdapterFactory;
        arrayList.add(new MediaCodecVideoRenderer(this.context, packageManagerWrapper, z, handler, componentListener));
        Context context = this.context;
        Intrinsics.checkNotNullParameter(context, "context");
        DefaultAudioSink.Builder builder = new DefaultAudioSink.Builder(context);
        SonoraAudioProcessor sonoraAudioProcessor = this.processor;
        builder.audioProcessorChain = new ImageLoader$Builder(sonoraAudioProcessor);
        Log.checkState(!builder.buildCalled);
        builder.buildCalled = true;
        if (((ImageLoader$Builder) builder.audioProcessorChain) == null) {
            builder.audioProcessorChain = new ImageLoader$Builder(new AudioProcessor[0]);
        }
        if (((LoaderManagerImpl) builder.audioOffloadSupportProvider) == null) {
            builder.audioOffloadSupportProvider = new LoaderManagerImpl(context, 29);
        }
        DefaultAudioSink defaultAudioSink = new DefaultAudioSink(builder);
        arrayList.add(new MediaCodecAudioRenderer(this.context, packageManagerWrapper, this.enableDecoderFallback, handler, componentListener2, this.withTaps ? new zzr(defaultAudioSink, sonoraAudioProcessor) : defaultAudioSink));
        arrayList.add(new TextRenderer(componentListener3, handler.getLooper()));
        arrayList.add(new MetadataRenderer(componentListener4, handler.getLooper()));
        arrayList.add(new CameraMotionRenderer());
        arrayList.add(new ImageRenderer(ImageDecoder$Factory.DEFAULT));
        return (BaseRenderer[]) arrayList.toArray(new BaseRenderer[0]);
    }
}
