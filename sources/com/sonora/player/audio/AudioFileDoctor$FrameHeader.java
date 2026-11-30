package com.sonora.player.audio;

/* loaded from: classes.dex */
public final class AudioFileDoctor$FrameHeader {
    public final int layer;
    public final int length;
    public final int sampleRateIndex;
    public final int version;

    public AudioFileDoctor$FrameHeader(int i, int i2, int i3, int i4) {
        this.version = i;
        this.layer = i2;
        this.sampleRateIndex = i3;
        this.length = i4;
    }
}
