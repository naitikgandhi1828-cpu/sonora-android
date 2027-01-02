package com.sonora.player.audio;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class OutputKind {
    public static final /* synthetic */ OutputKind[] $VALUES;
    public static final OutputKind bluetooth;
    public static final OutputKind car;
    public static final OutputKind earpiece;
    public static final OutputKind hdmi;
    public static final OutputKind other;
    public static final OutputKind speaker;
    public static final OutputKind usb;
    public static final OutputKind wired;

    static {
        OutputKind outputKind = new OutputKind("speaker", 0);
        speaker = outputKind;
        OutputKind outputKind2 = new OutputKind("earpiece", 1);
        earpiece = outputKind2;
        OutputKind outputKind3 = new OutputKind("wired", 2);
        wired = outputKind3;
        OutputKind outputKind4 = new OutputKind("bluetooth", 3);
        bluetooth = outputKind4;
        OutputKind outputKind5 = new OutputKind("usb", 4);
        usb = outputKind5;
        OutputKind outputKind6 = new OutputKind("hdmi", 5);
        hdmi = outputKind6;
        OutputKind outputKind7 = new OutputKind("car", 6);
        car = outputKind7;
        OutputKind outputKind8 = new OutputKind("other", 7);
        other = outputKind8;
        $VALUES = new OutputKind[]{outputKind, outputKind2, outputKind3, outputKind4, outputKind5, outputKind6, outputKind7, outputKind8};
    }

    public static OutputKind valueOf(String str) {
        return (OutputKind) Enum.valueOf(OutputKind.class, str);
    }

    public static OutputKind[] values() {
        return (OutputKind[]) $VALUES.clone();
    }
}
