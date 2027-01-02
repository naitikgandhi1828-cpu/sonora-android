package com.sonora.player.ui.common;

import androidx.compose.runtime.ParcelableSnapshotMutableDoubleState;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.dsp.DSPHomeViewKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final /* synthetic */ class ComponentsKt$$ExternalSyntheticLambda9 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ ParcelableSnapshotMutableDoubleState f$0;

    public /* synthetic */ ComponentsKt$$ExternalSyntheticLambda9(ParcelableSnapshotMutableDoubleState parcelableSnapshotMutableDoubleState, int i) {
        this.$r8$classId = i;
        this.f$0 = parcelableSnapshotMutableDoubleState;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit unit = Unit.INSTANCE;
        ParcelableSnapshotMutableDoubleState parcelableSnapshotMutableDoubleState = this.f$0;
        Double d = (Double) obj;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                parcelableSnapshotMutableDoubleState.setDoubleValue(d.doubleValue() * 5.711986642890532d);
                break;
            default:
                double doubleValue = d.doubleValue();
                List list = DSPHomeViewKt.soundTabs;
                parcelableSnapshotMutableDoubleState.setDoubleValue(doubleValue);
                break;
        }
        return unit;
    }
}
