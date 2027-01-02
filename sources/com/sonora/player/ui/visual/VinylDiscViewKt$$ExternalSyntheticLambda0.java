package com.sonora.player.ui.visual;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.common.ArtworkAnchor;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final /* synthetic */ class VinylDiscViewKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ boolean f$1;
    public final /* synthetic */ long f$2;
    public final /* synthetic */ Modifier f$3;
    public final /* synthetic */ float f$4;
    public final /* synthetic */ ArtworkAnchor f$5;
    public final /* synthetic */ int f$6;

    public /* synthetic */ VinylDiscViewKt$$ExternalSyntheticLambda0(Object obj, boolean z, long j, Modifier modifier, float f, ArtworkAnchor artworkAnchor, int i, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = z;
        this.f$2 = j;
        this.f$3 = modifier;
        this.f$4 = f;
        this.f$5 = artworkAnchor;
        this.f$6 = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Integer) obj2).getClass();
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.f$6 | 1);
                float f = this.f$4;
                ArtworkAnchor artworkAnchor = this.f$5;
                VinylDiscViewKt.m707VinylDiscViewFU0evQE((String) this.f$0, this.f$1, this.f$2, this.f$3, f, artworkAnchor, (ComposerImpl) obj, updateChangedFlags);
                break;
            default:
                ((Integer) obj2).getClass();
                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.f$6 | 1);
                float f2 = this.f$4;
                ArtworkAnchor artworkAnchor2 = this.f$5;
                VinylDiscViewKt.m706VinylDiscFU0evQE((AndroidImageBitmap) this.f$0, this.f$1, this.f$2, this.f$3, f2, artworkAnchor2, (ComposerImpl) obj, updateChangedFlags2);
                break;
        }
        return Unit.INSTANCE;
    }
}
