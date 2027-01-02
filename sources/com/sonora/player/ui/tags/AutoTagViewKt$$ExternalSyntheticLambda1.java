package com.sonora.player.ui.tags;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.tags.online.CoverCandidate;
import com.sonora.player.tags.online.TagLookupCandidate;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationKt;

/* loaded from: classes.dex */
public final /* synthetic */ class AutoTagViewKt$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ boolean f$1;
    public final /* synthetic */ boolean f$2;
    public final /* synthetic */ Function0 f$3;
    public final /* synthetic */ int f$4;

    public /* synthetic */ AutoTagViewKt$$ExternalSyntheticLambda1(Object obj, boolean z, boolean z2, Function0 function0, int i, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = z;
        this.f$2 = z2;
        this.f$3 = function0;
        this.f$4 = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Integer) obj2).intValue();
                DurationKt.MatchRow((TagLookupCandidate) this.f$0, this.f$1, this.f$2, this.f$3, (ComposerImpl) obj, AnchoredGroupPath.updateChangedFlags(this.f$4 | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                CloseableKt.CoverTile((CoverCandidate) this.f$0, this.f$1, this.f$2, this.f$3, (ComposerImpl) obj, AnchoredGroupPath.updateChangedFlags(this.f$4 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
