package com.sonora.player.ui.dsp;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.media3.session.SessionCommand;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.EQRouteMemory;
import com.sonora.player.audio.NowPlayingCenter;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.settings.EQPreset;
import com.sonora.player.settings.ReverbPreset;
import com.sonora.player.settings.SpatialPreset;
import com.sonora.player.settings.StudioReverbPreset;
import com.sonora.player.ui.common.Haptics;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KProperty;

/* loaded from: classes.dex */
public final /* synthetic */ class DSPHomeViewKt$$ExternalSyntheticLambda21 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ AppSettings f$0;

    public /* synthetic */ DSPHomeViewKt$$ExternalSyntheticLambda21(AppSettings appSettings, int i) {
        this.$r8$classId = i;
        this.f$0 = appSettings;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Unit unit = Unit.INSTANCE;
        AppSettings appSettings = this.f$0;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                KProperty[] kPropertyArr = AppSettings.$$delegatedProperties;
                appSettings.bassDB$delegate.setValue(kPropertyArr[30], Double.valueOf(0.0d));
                appSettings.trebleDB$delegate.setValue(kPropertyArr[31], Double.valueOf(0.0d));
                KProperty kProperty = kPropertyArr[29];
                Boolean bool = Boolean.FALSE;
                appSettings.toneEnabled$delegate.setValue(kProperty, bool);
                appSettings.stereoWidth$delegate.setValue(kPropertyArr[68], Double.valueOf(1.0d));
                appSettings.balance$delegate.setValue(kPropertyArr[69], Double.valueOf(0.0d));
                appSettings.monoDownmix$delegate.setValue(kPropertyArr[70], bool);
                appSettings.setReverbEnabled(false);
                appSettings.apply(ReverbPreset.scene);
                appSettings.apply(StudioReverbPreset.chamber);
                appSettings.studioFreeze$delegate.setValue(bool);
                appSettings.spatialEnabled$delegate.setValue(kPropertyArr[62], bool);
                appSettings.applySpatialPreset(SpatialPreset.headphones);
                appSettings.setPlaybackRate(1.0d);
                appSettings.setPitchCents(0.0d);
                appSettings.setMasterPreampDB(0.0d);
                Haptics.perform(1);
                break;
            case 1:
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = EQRouteMemory.currentRouteLabel$delegate;
                break;
            case 2:
                break;
            case 3:
                SessionCommand sessionCommand = NowPlayingCenter.shuffleCommand;
                break;
            case 4:
                Boolean bool2 = (Boolean) appSettings.parseCueSheets$delegate.getValue(AppSettings.$$delegatedProperties[76]);
                bool2.booleanValue();
                break;
            case OffsetKt.Right /* 5 */:
                Boolean bool3 = (Boolean) appSettings.importM3U$delegate.getValue(AppSettings.$$delegatedProperties[77]);
                bool3.booleanValue();
                break;
            case OffsetKt.End /* 6 */:
                break;
            case 7:
                appSettings.setMasterPreampDB(0.0d);
                break;
            case 8:
                appSettings.replayGainPreampDB$delegate.setValue(AppSettings.$$delegatedProperties[18], Double.valueOf(0.0d));
                break;
            case OffsetKt.Start /* 9 */:
                appSettings.replayGainFallbackDB$delegate.setValue(AppSettings.$$delegatedProperties[19], Double.valueOf(-6.0d));
                break;
            case OffsetKt.Left /* 10 */:
                appSettings.stereoWidth$delegate.setValue(AppSettings.$$delegatedProperties[68], Double.valueOf(1.0d));
                break;
            case 11:
                appSettings.balance$delegate.setValue(AppSettings.$$delegatedProperties[69], Double.valueOf(0.0d));
                break;
            case 12:
                appSettings.setPlaybackRate(1.0d);
                appSettings.setPitchCents(0.0d);
                break;
            case 13:
                appSettings.setPlaybackRate(1.0d);
                break;
            case 14:
                appSettings.setPitchCents(0.0d);
                break;
            case OffsetKt.Horizontal /* 15 */:
                appSettings.setSelectedPresetName("Custom");
                break;
            case 16:
                appSettings.setSelectedPresetName("Custom");
                break;
            case 17:
                appSettings.setEqPreampDB(0.0d);
                break;
            case 18:
                EQPreset.Companion.getClass();
                appSettings.setEqBands(EQPreset.Companion.flatBands());
                appSettings.setEqPreampDB(0.0d);
                appSettings.setSelectedPresetName("Flat");
                Haptics.perform(1);
                break;
            default:
                appSettings.studioFreeze$delegate.setValue(Boolean.valueOf(!((Boolean) r12.getValue()).booleanValue()));
                Haptics.perform(1);
                break;
        }
        return unit;
    }
}
