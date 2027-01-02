package com.sonora.player.audio;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class AudioFileDoctor$Problem {
    public static final /* synthetic */ AudioFileDoctor$Problem[] $VALUES;
    public static final AudioFileDoctor$Problem missing;
    public static final AudioFileDoctor$Problem unreadable;
    public static final AudioFileDoctor$Problem unsupported;

    static {
        AudioFileDoctor$Problem audioFileDoctor$Problem = new AudioFileDoctor$Problem("missing", 0);
        missing = audioFileDoctor$Problem;
        AudioFileDoctor$Problem audioFileDoctor$Problem2 = new AudioFileDoctor$Problem("unsupported", 1);
        unsupported = audioFileDoctor$Problem2;
        AudioFileDoctor$Problem audioFileDoctor$Problem3 = new AudioFileDoctor$Problem("unreadable", 2);
        unreadable = audioFileDoctor$Problem3;
        $VALUES = new AudioFileDoctor$Problem[]{audioFileDoctor$Problem, audioFileDoctor$Problem2, audioFileDoctor$Problem3};
    }

    public static AudioFileDoctor$Problem valueOf(String str) {
        return (AudioFileDoctor$Problem) Enum.valueOf(AudioFileDoctor$Problem.class, str);
    }

    public static AudioFileDoctor$Problem[] values() {
        return (AudioFileDoctor$Problem[]) $VALUES.clone();
    }
}
