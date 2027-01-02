package com.sonora.player.settings;

import kotlin.enums.EnumEntriesList;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class PowerMode {
    public static final /* synthetic */ EnumEntriesList $ENTRIES;
    public static final /* synthetic */ PowerMode[] $VALUES;
    public static final PowerMode always;
    public final String label;
    public final int rawValue;

    static {
        PowerMode powerMode = new PowerMode(0, 0, "off", "Off");
        PowerMode powerMode2 = new PowerMode(1, 1, "lowPowerOnly", "In Battery Saver");
        PowerMode powerMode3 = new PowerMode(2, 2, "always", "Always");
        always = powerMode3;
        PowerMode[] powerModeArr = {powerMode, powerMode2, powerMode3};
        $VALUES = powerModeArr;
        $ENTRIES = new EnumEntriesList(powerModeArr);
    }

    public PowerMode(int i, int i2, String str, String str2) {
        this.rawValue = i2;
        this.label = str2;
    }

    public static PowerMode valueOf(String str) {
        return (PowerMode) Enum.valueOf(PowerMode.class, str);
    }

    public static PowerMode[] values() {
        return (PowerMode[]) $VALUES.clone();
    }
}
