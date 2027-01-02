package com.sonora.player.ui.player;

import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final /* synthetic */ class ArtworkPagerKt$ArtworkPager$3$1$1$1$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ ParcelableSnapshotMutableFloatState f$0;

    public /* synthetic */ ArtworkPagerKt$ArtworkPager$3$1$1$1$$ExternalSyntheticLambda0(ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState, int i) {
        this.$r8$classId = i;
        this.f$0 = parcelableSnapshotMutableFloatState;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        float floatValue = ((Float) obj).floatValue();
        ((Float) obj2).getClass();
        switch (i) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.f$0.setFloatValue(floatValue);
                break;
            case 1:
                this.f$0.setFloatValue(floatValue);
                break;
            default:
                this.f$0.setFloatValue(floatValue);
                break;
        }
        return Unit.INSTANCE;
    }
}
