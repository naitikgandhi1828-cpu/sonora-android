package com.sonora.player.ui.player;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class DragAxis {
    public static final /* synthetic */ DragAxis[] $VALUES;
    public static final DragAxis horizontal;
    public static final DragAxis undecided;
    public static final DragAxis vertical;

    static {
        DragAxis dragAxis = new DragAxis("undecided", 0);
        undecided = dragAxis;
        DragAxis dragAxis2 = new DragAxis("horizontal", 1);
        horizontal = dragAxis2;
        DragAxis dragAxis3 = new DragAxis("vertical", 2);
        vertical = dragAxis3;
        $VALUES = new DragAxis[]{dragAxis, dragAxis2, dragAxis3};
    }

    public static DragAxis valueOf(String str) {
        return (DragAxis) Enum.valueOf(DragAxis.class, str);
    }

    public static DragAxis[] values() {
        return (DragAxis[]) $VALUES.clone();
    }
}
