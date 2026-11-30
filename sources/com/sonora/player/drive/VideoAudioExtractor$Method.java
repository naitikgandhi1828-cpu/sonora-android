package com.sonora.player.drive;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class VideoAudioExtractor$Method {
    public static final /* synthetic */ VideoAudioExtractor$Method[] $VALUES;
    public static final VideoAudioExtractor$Method converted;
    public static final VideoAudioExtractor$Method copied;

    static {
        VideoAudioExtractor$Method videoAudioExtractor$Method = new VideoAudioExtractor$Method("copied", 0);
        copied = videoAudioExtractor$Method;
        VideoAudioExtractor$Method videoAudioExtractor$Method2 = new VideoAudioExtractor$Method("converted", 1);
        converted = videoAudioExtractor$Method2;
        $VALUES = new VideoAudioExtractor$Method[]{videoAudioExtractor$Method, videoAudioExtractor$Method2};
    }

    public static VideoAudioExtractor$Method valueOf(String str) {
        return (VideoAudioExtractor$Method) Enum.valueOf(VideoAudioExtractor$Method.class, str);
    }

    public static VideoAudioExtractor$Method[] values() {
        return (VideoAudioExtractor$Method[]) $VALUES.clone();
    }
}
