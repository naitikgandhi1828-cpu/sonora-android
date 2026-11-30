package com.sonora.player.audio;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import coil.util.Collections;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.settings.EQPreset;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.StringSerializer;

/* loaded from: classes.dex */
public abstract class EQRouteMemory {
    public static EQRouteBook book;
    public static final ParcelableSnapshotMutableState currentRouteLabel$delegate = AnchoredGroupPath.mutableStateOf("Output", NeverEqualPolicy.INSTANCE$3);
    public static boolean isApplying;
    public static AppSettings settings;
    public static final LinkedHashMapSerializer storageFormat;

    static {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        storageFormat = Collections.MapSerializer(EQRouteSnapshot.Companion.serializer());
    }

    public static void apply(EQRouteSnapshot eQRouteSnapshot) {
        AppSettings appSettings = settings;
        if (appSettings == null) {
            return;
        }
        String str = eQRouteSnapshot.presetName;
        List list = eQRouteSnapshot.bands;
        int size = list.size();
        EQPreset.Companion.getClass();
        if (size == EQPreset.standardFrequencies.size()) {
            isApplying = true;
            try {
                if (!Intrinsics.areEqual(appSettings.getEqBands(), list)) {
                    appSettings.setEqBands(list);
                }
                double eqPreampDB = appSettings.getEqPreampDB();
                double d = eQRouteSnapshot.preampDB;
                if (eqPreampDB != d) {
                    appSettings.setEqPreampDB(d);
                }
                if (!Intrinsics.areEqual(appSettings.getSelectedPresetName(), str)) {
                    appSettings.setSelectedPresetName(str);
                }
                boolean eqEnabled = appSettings.getEqEnabled();
                boolean z = eQRouteSnapshot.enabled;
                if (eqEnabled != z) {
                    appSettings.eqEnabled$delegate.setValue(AppSettings.$$delegatedProperties[22], Boolean.valueOf(z));
                }
                isApplying = false;
            } catch (Throwable th) {
                isApplying = false;
                throw th;
            }
        }
    }

    public static EQRouteSnapshot snapshotOf(AppSettings appSettings) {
        return new EQRouteSnapshot(appSettings.getEqEnabled(), appSettings.getEqPreampDB(), appSettings.getEqBands(), appSettings.getSelectedPresetName());
    }
}
