package com.sonora.player.audio.dsp;

/* loaded from: classes.dex */
public final class Gate {
    public float blend;
    public boolean easeInput;
    public final float fadeInSeconds;
    public final float fadeOutSeconds;
    public float inc;
    public int left;
    public boolean on;
    public float target;

    public Gate(float f, float f2) {
        this.fadeInSeconds = f;
        this.fadeOutSeconds = f2;
    }

    public final void close() {
        this.blend = 0.0f;
        this.target = 0.0f;
        this.inc = 0.0f;
        this.left = 0;
        this.on = false;
        this.easeInput = false;
    }

    public final boolean getClosed() {
        return !this.on && this.blend == 0.0f && this.left == 0;
    }
}
