package androidx.media3.extractor.mp4;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.container.ReorderingSeiMessageQueue;
import androidx.media3.extractor.AacUtil;
import com.google.common.base.Function;

/* loaded from: classes.dex */
public final /* synthetic */ class FragmentedMp4Extractor$$ExternalSyntheticLambda0 implements Function, ReorderingSeiMessageQueue.SeiConsumer {
    public final /* synthetic */ FragmentedMp4Extractor f$0;

    @Override // com.google.common.base.Function
    public Object apply(Object obj) {
        Track track = (Track) obj;
        this.f$0.getClass();
        return track;
    }

    @Override // androidx.media3.container.ReorderingSeiMessageQueue.SeiConsumer
    public void consume(long j, ParsableByteArray parsableByteArray) {
        AacUtil.consume(j, parsableByteArray, this.f$0.ceaTrackOutputs);
    }
}
