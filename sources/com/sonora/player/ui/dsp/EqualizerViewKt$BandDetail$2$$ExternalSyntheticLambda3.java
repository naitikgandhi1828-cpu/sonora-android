package com.sonora.player.ui.dsp;

import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.settings.EQBand;
import com.sonora.player.settings.EQPreset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* loaded from: classes.dex */
public final /* synthetic */ class EqualizerViewKt$BandDetail$2$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId = 1;
    public final /* synthetic */ Integer f$0;
    public final /* synthetic */ AppSettings f$1;

    public /* synthetic */ EqualizerViewKt$BandDetail$2$$ExternalSyntheticLambda3(AppSettings appSettings, Integer num) {
        this.f$1 = appSettings;
        this.f$0 = num;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                EQPreset.Companion.getClass();
                IntRange indices = CollectionsKt__CollectionsKt.getIndices(EQPreset.standardFrequencies);
                Integer num = this.f$0;
                if (indices.contains(num.intValue())) {
                    int intValue = num.intValue();
                    AppSettings appSettings = this.f$1;
                    List eqBands = appSettings.getEqBands();
                    if (intValue >= 0 && intValue < eqBands.size()) {
                        EQBand it = (EQBand) eqBands.get(intValue);
                        Intrinsics.checkNotNullParameter(it, "it");
                        EQPreset.Companion.getClass();
                        EQBand copy$default = EQBand.copy$default(it, ((Number) EQPreset.standardFrequencies.get(num.intValue())).floatValue(), 0.0f, 0.0f, null, false, 61);
                        if (!copy$default.equals(eqBands.get(intValue))) {
                            ArrayList mutableList = CollectionsKt.toMutableList((Collection) eqBands);
                            mutableList.set(intValue, copy$default);
                            appSettings.setEqBands(mutableList);
                        }
                    }
                }
                break;
            default:
                int intValue2 = this.f$0.intValue();
                AppSettings appSettings2 = this.f$1;
                List eqBands2 = appSettings2.getEqBands();
                if (intValue2 >= 0 && intValue2 < eqBands2.size()) {
                    EQBand it2 = (EQBand) eqBands2.get(intValue2);
                    Intrinsics.checkNotNullParameter(it2, "it");
                    EQBand copy$default2 = EQBand.copy$default(it2, 0.0f, 0.0f, 0.5f, null, false, 55);
                    if (!copy$default2.equals(eqBands2.get(intValue2))) {
                        ArrayList mutableList2 = CollectionsKt.toMutableList((Collection) eqBands2);
                        mutableList2.set(intValue2, copy$default2);
                        appSettings2.setEqBands(mutableList2);
                    }
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ EqualizerViewKt$BandDetail$2$$ExternalSyntheticLambda3(Integer num, AppSettings appSettings) {
        this.f$0 = num;
        this.f$1 = appSettings;
    }
}
