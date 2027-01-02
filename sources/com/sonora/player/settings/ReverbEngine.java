package com.sonora.player.settings;

import kotlin.enums.EnumEntriesList;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ReverbEngine {
    public static final /* synthetic */ EnumEntriesList $ENTRIES;
    public static final /* synthetic */ ReverbEngine[] $VALUES;
    public static final ReverbEngine apple;
    public static final ReverbEngine classic;
    public static final ReverbEngine studio;
    public final String blurb;
    public final String label;
    public final int rawValue;

    static {
        ReverbEngine reverbEngine = new ReverbEngine("studio", 0, 0, "Studio", "Dense, smooth tail with separate bass and treble decay. Best quality.");
        studio = reverbEngine;
        ReverbEngine reverbEngine2 = new ReverbEngine("classic", 1, 1, "Classic", "Freeverb comb-filter reverb with Poweramp-style controls.");
        classic = reverbEngine2;
        ReverbEngine reverbEngine3 = new ReverbEngine("apple", 2, 2, "Lite", "Simple built-in rooms. Lightest on battery.");
        apple = reverbEngine3;
        ReverbEngine[] reverbEngineArr = {reverbEngine, reverbEngine2, reverbEngine3};
        $VALUES = reverbEngineArr;
        $ENTRIES = new EnumEntriesList(reverbEngineArr);
    }

    public ReverbEngine(String str, int i, int i2, String str2, String str3) {
        this.rawValue = i2;
        this.label = str2;
        this.blurb = str3;
    }

    public static ReverbEngine valueOf(String str) {
        return (ReverbEngine) Enum.valueOf(ReverbEngine.class, str);
    }

    public static ReverbEngine[] values() {
        return (ReverbEngine[]) $VALUES.clone();
    }
}
