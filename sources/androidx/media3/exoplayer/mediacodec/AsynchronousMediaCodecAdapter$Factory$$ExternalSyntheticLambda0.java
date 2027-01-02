package androidx.media3.exoplayer.mediacodec;

import android.os.HandlerThread;
import androidx.compose.ui.node.NodeChain;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.base.Supplier;

/* loaded from: classes.dex */
public final /* synthetic */ class AsynchronousMediaCodecAdapter$Factory$$ExternalSyntheticLambda0 implements Supplier {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ int f$0;

    public /* synthetic */ AsynchronousMediaCodecAdapter$Factory$$ExternalSyntheticLambda0(int i, int i2) {
        this.$r8$classId = i2;
        this.f$0 = i;
    }

    @Override // com.google.common.base.Supplier
    public final Object get() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return new HandlerThread(NodeChain.Differ.createThreadLabel("ExoPlayer:MediaCodecAsyncAdapter:", this.f$0));
            default:
                return new HandlerThread(NodeChain.Differ.createThreadLabel("ExoPlayer:MediaCodecQueueingThread:", this.f$0));
        }
    }
}
