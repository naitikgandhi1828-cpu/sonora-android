package androidx.media3.exoplayer;

import android.content.Context;
import android.media.AudioManager;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.common.util.SystemClock;
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.exoplayer.upstream.DefaultBandwidthMeter;
import androidx.media3.extractor.DefaultExtractorsFactory;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.base.Supplier;
import com.google.common.collect.RegularImmutableList;
import java.util.HashMap;

/* loaded from: classes.dex */
public final /* synthetic */ class AudioFocusManager$$ExternalSyntheticLambda0 implements Supplier {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Context f$0;

    public /* synthetic */ AudioFocusManager$$ExternalSyntheticLambda0(Context context, int i) {
        this.$r8$classId = i;
        this.f$0 = context;
    }

    @Override // com.google.common.base.Supplier
    public final Object get() {
        DefaultBandwidthMeter defaultBandwidthMeter;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                AudioManager audioManager = (AudioManager) this.f$0.getApplicationContext().getSystemService("audio");
                audioManager.getClass();
                return audioManager;
            case 1:
                return new DefaultMediaSourceFactory(new LoaderManagerImpl(this.f$0, 23), new DefaultExtractorsFactory());
            case 2:
                return new DefaultTrackSelector(this.f$0);
            default:
                Context context = this.f$0;
                RegularImmutableList regularImmutableList = DefaultBandwidthMeter.DEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI;
                synchronized (DefaultBandwidthMeter.class) {
                    try {
                        if (DefaultBandwidthMeter.singletonInstance == null) {
                            DefaultBandwidthMeter.Builder builder = new DefaultBandwidthMeter.Builder(context, 0);
                            DefaultBandwidthMeter.singletonInstance = new DefaultBandwidthMeter(builder.context, (HashMap) builder.initialBitrateEstimates, builder.slidingWindowMaxWeight, (SystemClock) builder.clock, builder.resetOnNetworkTypeChange);
                        }
                        defaultBandwidthMeter = DefaultBandwidthMeter.singletonInstance;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return defaultBandwidthMeter;
        }
    }
}
