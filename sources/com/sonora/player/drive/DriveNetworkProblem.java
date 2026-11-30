package com.sonora.player.drive;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class DriveNetworkProblem {
    public static final /* synthetic */ DriveNetworkProblem[] $VALUES;
    public static final DriveNetworkProblem cannotReach;
    public static final DriveNetworkProblem connectionLost;
    public static final DriveNetworkProblem offline;
    public static final DriveNetworkProblem other;
    public static final DriveNetworkProblem timedOut;

    static {
        DriveNetworkProblem driveNetworkProblem = new DriveNetworkProblem("offline", 0);
        offline = driveNetworkProblem;
        DriveNetworkProblem driveNetworkProblem2 = new DriveNetworkProblem("timedOut", 1);
        timedOut = driveNetworkProblem2;
        DriveNetworkProblem driveNetworkProblem3 = new DriveNetworkProblem("connectionLost", 2);
        connectionLost = driveNetworkProblem3;
        DriveNetworkProblem driveNetworkProblem4 = new DriveNetworkProblem("cannotReach", 3);
        cannotReach = driveNetworkProblem4;
        DriveNetworkProblem driveNetworkProblem5 = new DriveNetworkProblem("other", 4);
        other = driveNetworkProblem5;
        $VALUES = new DriveNetworkProblem[]{driveNetworkProblem, driveNetworkProblem2, driveNetworkProblem3, driveNetworkProblem4, driveNetworkProblem5};
    }

    public static DriveNetworkProblem valueOf(String str) {
        return (DriveNetworkProblem) Enum.valueOf(DriveNetworkProblem.class, str);
    }

    public static DriveNetworkProblem[] values() {
        return (DriveNetworkProblem[]) $VALUES.clone();
    }
}
