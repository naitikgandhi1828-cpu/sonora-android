package com.sonora.player.ui.player;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.util.MathHelpersKt;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.Track;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final /* synthetic */ class PlayerEntryKt$$ExternalSyntheticLambda3 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Track f$0;
    public final /* synthetic */ Function0 f$1;
    public final /* synthetic */ int f$2;

    public /* synthetic */ PlayerEntryKt$$ExternalSyntheticLambda3(Track track, Function0 function0, int i, int i2) {
        this.$r8$classId = i2;
        this.f$0 = track;
        this.f$1 = function0;
        this.f$2 = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        ComposerImpl composerImpl = (ComposerImpl) obj;
        ((Integer) obj2).intValue();
        switch (i) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Collections.TrackInfoSheet(this.f$0, this.f$1, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$2 | 1));
                break;
            default:
                MathHelpersKt.TrackInfoSheetContent(this.f$0, this.f$1, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
