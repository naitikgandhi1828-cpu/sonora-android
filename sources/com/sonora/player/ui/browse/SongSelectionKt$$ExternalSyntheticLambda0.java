package com.sonora.player.ui.browse;

import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class SongSelectionKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ SongSelection f$0;

    public /* synthetic */ SongSelectionKt$$ExternalSyntheticLambda0(SongSelection songSelection, int i) {
        this.$r8$classId = i;
        this.f$0 = songSelection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.f$0.end();
                break;
            case 1:
                this.f$0.selected$delegate.setValue(EmptySet.INSTANCE);
                break;
            case 2:
                this.f$0.end();
                break;
            case 3:
                this.f$0.end();
                break;
            default:
                EmptySet emptySet = EmptySet.INSTANCE;
                SongSelection songSelection = this.f$0;
                songSelection.selected$delegate.setValue(emptySet);
                songSelection.active$delegate.setValue(Boolean.TRUE);
                break;
        }
        return Unit.INSTANCE;
    }
}
