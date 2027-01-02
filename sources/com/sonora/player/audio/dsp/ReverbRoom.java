package com.sonora.player.audio.dsp;

/* loaded from: classes.dex */
public enum ReverbRoom {
    smallRoom(0.006f, 0.03f, 0.9f, 0.4f),
    mediumRoom(0.01f, 0.045f, 1.4f, 0.6f),
    largeRoom(0.014f, 0.06f, 2.2f, 0.9f),
    mediumHall(0.02f, 0.08f, 2.6f, 1.1f),
    largeHall(0.03f, 0.11f, 4.2f, 1.7f),
    /* JADX INFO: Fake field, exist only in values array */
    plate(0.004f, 0.024f, 1.6f, 1.0f),
    mediumChamber(0.012f, 0.055f, 1.8f, 0.8f),
    largeChamber(0.018f, 0.075f, 2.6f, 1.2f),
    cathedral(0.04f, 0.14f, 7.0f, 2.6f),
    /* JADX INFO: Fake field, exist only in values array */
    largeRoom2(0.018f, 0.07f, 2.8f, 1.1f),
    /* JADX INFO: Fake field, exist only in values array */
    mediumHall2(0.024f, 0.09f, 3.1f, 1.3f),
    /* JADX INFO: Fake field, exist only in values array */
    mediumHall3(0.028f, 0.1f, 3.6f, 1.5f),
    /* JADX INFO: Fake field, exist only in values array */
    largeHall2(0.034f, 0.12f, 5.0f, 2.0f);

    public static final EqResponse Companion = new EqResponse();
    public final float decayAt0Hz;
    public final float decayAtNyquist;
    public final float maxDelay;
    public final float minDelay;

    ReverbRoom(float f, float f2, float f3, float f4) {
        this.minDelay = f;
        this.maxDelay = f2;
        this.decayAt0Hz = f3;
        this.decayAtNyquist = f4;
    }
}
