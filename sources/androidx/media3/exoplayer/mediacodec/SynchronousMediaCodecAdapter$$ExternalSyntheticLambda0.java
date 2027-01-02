package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.Message;
import androidx.compose.ui.node.NodeChain;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.video.MediaCodecVideoRenderer;
import coil.memory.RealStrongMemoryCache;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final /* synthetic */ class SynchronousMediaCodecAdapter$$ExternalSyntheticLambda0 implements MediaCodec.OnFrameRenderedListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MediaCodecAdapter f$0;
    public final /* synthetic */ MediaCodecVideoRenderer.OnFrameRenderedListenerV23 f$1;

    public /* synthetic */ SynchronousMediaCodecAdapter$$ExternalSyntheticLambda0(MediaCodecAdapter mediaCodecAdapter, MediaCodecVideoRenderer.OnFrameRenderedListenerV23 onFrameRenderedListenerV23, int i) {
        this.$r8$classId = i;
        this.f$0 = mediaCodecAdapter;
        this.f$1 = onFrameRenderedListenerV23;
    }

    @Override // android.media.MediaCodec.OnFrameRenderedListener
    public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((RealStrongMemoryCache) this.f$0).getClass();
                MediaCodecVideoRenderer.OnFrameRenderedListenerV23 onFrameRenderedListenerV23 = this.f$1;
                onFrameRenderedListenerV23.getClass();
                if (Util.SDK_INT >= 30) {
                    onFrameRenderedListenerV23.handleFrameRendered(j);
                    break;
                } else {
                    Handler handler = onFrameRenderedListenerV23.handler;
                    handler.sendMessageAtFrontOfQueue(Message.obtain(handler, 0, (int) (j >> 32), (int) j));
                    break;
                }
            default:
                ((NodeChain.Differ) this.f$0).getClass();
                MediaCodecVideoRenderer.OnFrameRenderedListenerV23 onFrameRenderedListenerV232 = this.f$1;
                onFrameRenderedListenerV232.getClass();
                if (Util.SDK_INT >= 30) {
                    onFrameRenderedListenerV232.handleFrameRendered(j);
                    break;
                } else {
                    Handler handler2 = onFrameRenderedListenerV232.handler;
                    handler2.sendMessageAtFrontOfQueue(Message.obtain(handler2, 0, (int) (j >> 32), (int) j));
                    break;
                }
        }
    }
}
