package com.sonora.player.ui.common;

import android.graphics.Bitmap;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Modifier;
import coil.size.Dimension;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.signin.zaa;
import com.sonora.player.settings.VisualizerStyle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final /* synthetic */ class ListsKt$$ExternalSyntheticLambda5 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Modifier f$1;
    public final /* synthetic */ Object f$2;
    public final /* synthetic */ long f$3;
    public final /* synthetic */ int f$4;

    public /* synthetic */ ListsKt$$ExternalSyntheticLambda5(Object obj, Modifier modifier, Object obj2, long j, int i, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = modifier;
        this.f$2 = obj2;
        this.f$3 = j;
        this.f$4 = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Integer) obj2).getClass();
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.f$4 | 1);
                String str = (String) this.f$0;
                String str2 = (String) this.f$2;
                long j = this.f$3;
                ListsKt.m692NoticeRowww6aTOc(str, this.f$1, str2, j, (ComposerImpl) obj, updateChangedFlags);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.f$4 | 1);
                long j2 = this.f$3;
                Modifier modifier = this.f$1;
                Dimension.m656ArtBackdropcf5BqRc((String) this.f$0, (Bitmap) this.f$2, j2, modifier, (ComposerImpl) obj, updateChangedFlags2);
                break;
            default:
                ((Integer) obj2).getClass();
                int updateChangedFlags3 = AnchoredGroupPath.updateChangedFlags(this.f$4 | 1);
                VisualizerStyle visualizerStyle = (VisualizerStyle) this.f$2;
                long j3 = this.f$3;
                zaa.m671SpectrumViewww6aTOc((Function0) this.f$0, this.f$1, visualizerStyle, j3, (ComposerImpl) obj, updateChangedFlags3);
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ ListsKt$$ExternalSyntheticLambda5(String str, Bitmap bitmap, long j, Modifier modifier, int i) {
        this.$r8$classId = 1;
        this.f$0 = str;
        this.f$2 = bitmap;
        this.f$3 = j;
        this.f$1 = modifier;
        this.f$4 = i;
    }
}
