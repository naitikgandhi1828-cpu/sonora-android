package com.sonora.player.audio;

import androidx.compose.foundation.layout.OffsetKt;
import coil.memory.RealStrongMemoryCache;
import coil.network.HttpException;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.core.JsonStore;
import com.sonora.player.library.TrackSort;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.settings.ReplayGainMode;
import com.sonora.player.settings.ReverbEngine;
import com.sonora.player.ui.common.Haptics;
import com.sonora.player.ui.common.MenuBuilder;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.dsp.DSPHomeViewKt;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.UIntArray;
import kotlin.Unit;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes.dex */
public final /* synthetic */ class EQRouteMemory$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ AppSettings f$0;

    public /* synthetic */ EQRouteMemory$$ExternalSyntheticLambda0(AppSettings appSettings, int i) {
        this.$r8$classId = i;
        this.f$0 = appSettings;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                AppSettings appSettings = this.f$0;
                Map all = (Map) obj;
                Intrinsics.checkNotNullParameter(all, "all");
                try {
                    appSettings.putString("eqRouteSnapshots", JsonStore.json.encodeToString(EQRouteMemory.storageFormat, all));
                } catch (Throwable th) {
                    ResultKt.createFailure(th);
                }
                return Unit.INSTANCE;
            case 1:
                Enum it = (Enum) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                this.f$0.prefs.edit().putString("trackSort", it.name()).apply();
                return Unit.INSTANCE;
            case 2:
                TrackSort it2 = (TrackSort) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                this.f$0.trackSort$delegate.setValue(AppSettings.$$delegatedProperties[79], it2);
                return Unit.INSTANCE;
            case 3:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                this.f$0.trackSortAscending$delegate.setValue(AppSettings.$$delegatedProperties[80], bool);
                return Unit.INSTANCE;
            case 4:
                this.f$0.setReverbClarity(((Double) obj).doubleValue());
                return Unit.INSTANCE;
            case OffsetKt.Right /* 5 */:
                this.f$0.setReverbBassDistance(((Double) obj).doubleValue());
                return Unit.INSTANCE;
            case OffsetKt.End /* 6 */:
                Double d = (Double) obj;
                d.doubleValue();
                AppSettings appSettings2 = this.f$0;
                appSettings2.reverbDamp$delegate.setValue(AppSettings.$$delegatedProperties[36], d);
                DSPHomeViewKt.markReverbCustom(appSettings2);
                return Unit.INSTANCE;
            case 7:
                Double d2 = (Double) obj;
                d2.doubleValue();
                AppSettings appSettings3 = this.f$0;
                appSettings3.reverbFilter$delegate.setValue(AppSettings.$$delegatedProperties[37], d2);
                DSPHomeViewKt.markReverbCustom(appSettings3);
                return Unit.INSTANCE;
            case 8:
                Double d3 = (Double) obj;
                d3.doubleValue();
                AppSettings appSettings4 = this.f$0;
                appSettings4.reverbFade$delegate.setValue(AppSettings.$$delegatedProperties[38], d3);
                DSPHomeViewKt.markReverbCustom(appSettings4);
                return Unit.INSTANCE;
            case OffsetKt.Start /* 9 */:
                Double d4 = (Double) obj;
                d4.doubleValue();
                AppSettings appSettings5 = this.f$0;
                appSettings5.reverbPreDelay$delegate.setValue(AppSettings.$$delegatedProperties[39], d4);
                DSPHomeViewKt.markReverbCustom(appSettings5);
                return Unit.INSTANCE;
            case OffsetKt.Left /* 10 */:
                this.f$0.setReverbEnabled(((Boolean) obj).booleanValue());
                return Unit.INSTANCE;
            case 11:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                this.f$0.spatialEnabled$delegate.setValue(AppSettings.$$delegatedProperties[62], bool2);
                return Unit.INSTANCE;
            case 12:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                this.f$0.toneEnabled$delegate.setValue(AppSettings.$$delegatedProperties[29], bool3);
                return Unit.INSTANCE;
            case 13:
                Boolean bool4 = (Boolean) obj;
                bool4.getClass();
                this.f$0.limiterEnabled$delegate.setValue(AppSettings.$$delegatedProperties[71], bool4);
                return Unit.INSTANCE;
            case 14:
                Double d5 = (Double) obj;
                d5.doubleValue();
                AppSettings appSettings6 = this.f$0;
                appSettings6.reverbPreDelayMix$delegate.setValue(AppSettings.$$delegatedProperties[40], d5);
                DSPHomeViewKt.markReverbCustom(appSettings6);
                return Unit.INSTANCE;
            case OffsetKt.Horizontal /* 15 */:
                Double d6 = (Double) obj;
                d6.doubleValue();
                AppSettings appSettings7 = this.f$0;
                appSettings7.reverbSize$delegate.setValue(AppSettings.$$delegatedProperties[41], d6);
                DSPHomeViewKt.markReverbCustom(appSettings7);
                return Unit.INSTANCE;
            case 16:
                Double d7 = (Double) obj;
                d7.doubleValue();
                AppSettings appSettings8 = this.f$0;
                appSettings8.reverbMix$delegate.setValue(AppSettings.$$delegatedProperties[42], d7);
                DSPHomeViewKt.markReverbCustom(appSettings8);
                return Unit.INSTANCE;
            case 17:
                this.f$0.setMasterPreampDB(((Double) obj).doubleValue());
                return Unit.INSTANCE;
            case 18:
                Double d8 = (Double) obj;
                d8.doubleValue();
                this.f$0.limiterThresholdDB$delegate.setValue(AppSettings.$$delegatedProperties[72], d8);
                return Unit.INSTANCE;
            case 19:
                Double d9 = (Double) obj;
                d9.doubleValue();
                this.f$0.limiterReleaseMS$delegate.setValue(AppSettings.$$delegatedProperties[73], d9);
                return Unit.INSTANCE;
            case 20:
                MenuBuilder MenuPickerLabel = (MenuBuilder) obj;
                Intrinsics.checkNotNullParameter(MenuPickerLabel, "$this$MenuPickerLabel");
                EnumEntriesList enumEntriesList = ReplayGainMode.$ENTRIES;
                enumEntriesList.getClass();
                UIntArray.Iterator iterator = new UIntArray.Iterator(4, enumEntriesList);
                while (iterator.hasNext()) {
                    ReplayGainMode replayGainMode = (ReplayGainMode) iterator.next();
                    String str = replayGainMode.label;
                    AppSettings appSettings9 = this.f$0;
                    MenuBuilder.item$default(MenuPickerLabel, str, null, false, false, replayGainMode == appSettings9.getReplayGainMode(), new MenusKt$$ExternalSyntheticLambda0(appSettings9, 25, replayGainMode), 14);
                }
                return Unit.INSTANCE;
            case 21:
                Double d10 = (Double) obj;
                d10.doubleValue();
                this.f$0.replayGainPreampDB$delegate.setValue(AppSettings.$$delegatedProperties[18], d10);
                return Unit.INSTANCE;
            case 22:
                Double d11 = (Double) obj;
                d11.doubleValue();
                this.f$0.replayGainFallbackDB$delegate.setValue(AppSettings.$$delegatedProperties[19], d11);
                return Unit.INSTANCE;
            case 23:
                Boolean bool5 = (Boolean) obj;
                bool5.getClass();
                this.f$0.preventClipping$delegate.setValue(AppSettings.$$delegatedProperties[20], bool5);
                return Unit.INSTANCE;
            case 24:
                Boolean bool6 = (Boolean) obj;
                bool6.getClass();
                this.f$0.autoAnalyzeGain$delegate.setValue(AppSettings.$$delegatedProperties[21], bool6);
                return Unit.INSTANCE;
            case 25:
                ReverbEngine engine = (ReverbEngine) obj;
                Intrinsics.checkNotNullParameter(engine, "engine");
                AppSettings appSettings10 = this.f$0;
                KProperty[] kPropertyArr = AppSettings.$$delegatedProperties;
                appSettings10.reverbEngine$delegate.setValue(kPropertyArr[45], engine);
                int ordinal = engine.ordinal();
                if (ordinal != 0) {
                    RealStrongMemoryCache realStrongMemoryCache = appSettings10.reverbUseFreeverb$delegate;
                    if (ordinal == 1) {
                        realStrongMemoryCache.setValue(kPropertyArr[44], Boolean.TRUE);
                    } else {
                        if (ordinal != 2) {
                            throw new HttpException();
                        }
                        realStrongMemoryCache.setValue(kPropertyArr[44], Boolean.FALSE);
                    }
                }
                Haptics.perform(4);
                return Unit.INSTANCE;
            case 26:
                Boolean bool7 = (Boolean) obj;
                bool7.getClass();
                this.f$0.sleepFadeOut$delegate.setValue(AppSettings.$$delegatedProperties[101], bool7);
                return Unit.INSTANCE;
            case 27:
                Double d12 = (Double) obj;
                d12.getClass();
                this.f$0.sleepFadeSeconds$delegate.setValue(AppSettings.$$delegatedProperties[102], d12);
                return Unit.INSTANCE;
            case 28:
                Boolean bool8 = (Boolean) obj;
                bool8.getClass();
                this.f$0.sleepFinishTrack$delegate.setValue(AppSettings.$$delegatedProperties[103], bool8);
                return Unit.INSTANCE;
            default:
                Double d13 = (Double) obj;
                d13.doubleValue();
                this.f$0.spatialAmount$delegate.setValue(AppSettings.$$delegatedProperties[63], d13);
                return Unit.INSTANCE;
        }
    }
}
