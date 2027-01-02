package com.sonora.player.settings;

import kotlin.enums.EnumEntriesList;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ReplayGainMode {
    public static final /* synthetic */ EnumEntriesList $ENTRIES;
    public static final /* synthetic */ ReplayGainMode[] $VALUES;
    public static final ReplayGainMode off;
    public final String label;
    public final int rawValue;

    static {
        ReplayGainMode replayGainMode = new ReplayGainMode(0, 0, "off", "Off");
        off = replayGainMode;
        ReplayGainMode[] replayGainModeArr = {replayGainMode, new ReplayGainMode(1, 1, "track", "Track Gain"), new ReplayGainMode(2, 2, "album", "Album Gain"), new ReplayGainMode(3, 3, "smart", "Smart (album in album order)")};
        $VALUES = replayGainModeArr;
        $ENTRIES = new EnumEntriesList(replayGainModeArr);
    }

    public ReplayGainMode(int i, int i2, String str, String str2) {
        this.rawValue = i2;
        this.label = str2;
    }

    public static ReplayGainMode valueOf(String str) {
        return (ReplayGainMode) Enum.valueOf(ReplayGainMode.class, str);
    }

    public static ReplayGainMode[] values() {
        return (ReplayGainMode[]) $VALUES.clone();
    }
}
