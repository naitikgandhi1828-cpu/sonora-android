package com.sonora.player.settings;

import kotlin.enums.EnumEntriesList;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class VisualizerStyle {
    public static final /* synthetic */ EnumEntriesList $ENTRIES;
    public static final /* synthetic */ VisualizerStyle[] $VALUES;
    public static final VisualizerStyle bars;
    public final String label;
    public final int rawValue;

    static {
        VisualizerStyle visualizerStyle = new VisualizerStyle(0, 0, "bars", "Bars");
        bars = visualizerStyle;
        VisualizerStyle[] visualizerStyleArr = {visualizerStyle, new VisualizerStyle(1, 1, "mirror", "Mirror"), new VisualizerStyle(2, 2, "wave", "Wave")};
        $VALUES = visualizerStyleArr;
        $ENTRIES = new EnumEntriesList(visualizerStyleArr);
    }

    public VisualizerStyle(int i, int i2, String str, String str2) {
        this.rawValue = i2;
        this.label = str2;
    }

    public static VisualizerStyle valueOf(String str) {
        return (VisualizerStyle) Enum.valueOf(VisualizerStyle.class, str);
    }

    public static VisualizerStyle[] values() {
        return (VisualizerStyle[]) $VALUES.clone();
    }
}
