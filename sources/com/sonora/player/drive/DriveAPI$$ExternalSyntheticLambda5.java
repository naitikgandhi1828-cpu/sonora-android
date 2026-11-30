package com.sonora.player.drive;

import androidx.compose.ui.node.NodeCoordinator$drawBlock$1;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.Comparator;
import kotlin.jvm.functions.Function1;
import okio.Okio;

/* loaded from: classes.dex */
public final /* synthetic */ class DriveAPI$$ExternalSyntheticLambda5 implements Comparator {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ DriveAPI$$ExternalSyntheticLambda5(int i, Object obj) {
        this.$r8$classId = i;
        this.f$0 = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return ((Number) ((DriveAPI$$ExternalSyntheticLambda4) this.f$0).invoke(obj, obj2)).intValue();
            case 1:
                return ((Number) ((NodeCoordinator$drawBlock$1) this.f$0).invoke(obj, obj2)).intValue();
            case 2:
                MediaCodecUtil.ScoreProvider scoreProvider = (MediaCodecUtil.ScoreProvider) this.f$0;
                return scoreProvider.getScore(obj2) - scoreProvider.getScore(obj);
            default:
                for (Function1 function1 : (Function1[]) this.f$0) {
                    int compareValues = Okio.compareValues((Comparable) function1.invoke(obj), (Comparable) function1.invoke(obj2));
                    if (compareValues != 0) {
                        return compareValues;
                    }
                }
                return 0;
        }
    }
}
