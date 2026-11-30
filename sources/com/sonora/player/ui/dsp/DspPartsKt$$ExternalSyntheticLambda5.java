package com.sonora.player.ui.dsp;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.common.ComponentsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final /* synthetic */ class DspPartsKt$$ExternalSyntheticLambda5 implements Function2 {
    public final /* synthetic */ int $r8$classId = 0;
    public final /* synthetic */ Modifier f$0;
    public final /* synthetic */ float f$1;
    public final /* synthetic */ float f$2;
    public final /* synthetic */ Object f$3;
    public final /* synthetic */ Object f$4;
    public final /* synthetic */ int f$5;
    public final /* synthetic */ int f$6;

    public /* synthetic */ DspPartsKt$$ExternalSyntheticLambda5(Modifier modifier, float f, float f2, Alignment.Horizontal horizontal, ComposableLambdaImpl composableLambdaImpl, int i, int i2) {
        this.f$0 = modifier;
        this.f$1 = f;
        this.f$2 = f2;
        this.f$3 = horizontal;
        this.f$4 = composableLambdaImpl;
        this.f$5 = i;
        this.f$6 = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Integer) obj2).getClass();
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.f$5 | 1);
                ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) this.f$4;
                DspEntryKt.m702DspCardo3XDK20(this.f$0, this.f$1, this.f$2, (Alignment.Horizontal) this.f$3, composableLambdaImpl, (ComposerImpl) obj, updateChangedFlags, this.f$6);
                break;
            default:
                ((Integer) obj2).getClass();
                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.f$5 | 1);
                String str = (String) this.f$4;
                ComponentsKt.m685ArtworkImagevz2T9sI((AndroidImageBitmap) this.f$3, this.f$0, this.f$1, this.f$2, str, (ComposerImpl) obj, updateChangedFlags2, this.f$6);
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ DspPartsKt$$ExternalSyntheticLambda5(AndroidImageBitmap androidImageBitmap, Modifier modifier, float f, float f2, String str, int i, int i2) {
        this.f$3 = androidImageBitmap;
        this.f$0 = modifier;
        this.f$1 = f;
        this.f$2 = f2;
        this.f$4 = str;
        this.f$5 = i;
        this.f$6 = i2;
    }
}
