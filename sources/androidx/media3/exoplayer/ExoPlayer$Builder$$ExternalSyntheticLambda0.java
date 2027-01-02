package androidx.media3.exoplayer;

import androidx.media3.exoplayer.source.DefaultMediaSourceFactory;
import androidx.media3.exoplayer.source.MediaSource$Factory;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.base.Supplier;
import com.sonora.player.audio.SonoraRenderersFactory;

/* loaded from: classes.dex */
public final /* synthetic */ class ExoPlayer$Builder$$ExternalSyntheticLambda0 implements Supplier {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ExoPlayer$Builder$$ExternalSyntheticLambda0(int i, Object obj) {
        this.$r8$classId = i;
        this.f$0 = obj;
    }

    @Override // com.google.common.base.Supplier
    public final Object get() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return (DefaultMediaSourceFactory) this.f$0;
            case 1:
                return (SonoraRenderersFactory) this.f$0;
            case 2:
                return Boolean.valueOf(((ExoPlayerImplInternal) this.f$0).released);
            default:
                try {
                    return (MediaSource$Factory) ((Class) this.f$0).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    throw new IllegalStateException(e);
                }
        }
    }
}
