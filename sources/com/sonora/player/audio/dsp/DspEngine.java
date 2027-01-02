package com.sonora.player.audio.dsp;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import coil.util.Collections;
import coil.util.Lifecycles;
import com.sonora.player.settings.EQBandType;
import com.sonora.player.settings.ReverbEngine;
import com.sonora.player.settings.ReverbPreset;
import com.sonora.player.settings.StudioReverbPreset;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DspEngine {
    public Staged applied;
    public float[][] ch;
    public int channels;
    public boolean configured;
    public final float[] dryL;
    public final float[] dryR;
    public final SonoraDspUnit dsp;
    public volatile boolean engineOn;
    public final BiquadBank eq;
    public final float[] fade;
    public boolean flowing;
    public final FreeverbUnit freeverb;
    public final Gate freeverbGate;
    public int glideSamples;
    public final HallReverbUnit hall;
    public final Gate hallGate;
    public float inGain;
    public float inGainInc;
    public int inGainLeft;
    public float inGainTarget;
    public long midSongAfterNanos;
    public volatile long resetNanos;
    public volatile boolean resetPending;
    public final ReverbUnit reverb;
    public final Gate reverbGate;
    public int sampleRate;
    public final SpatialUnit spatial;
    public final Gate spatialGate;
    public final AtomicReference staged;
    public final BiquadBank tone;
    public volatile int updateRate;

    public final class Staged {
        public final double eqGainDb;
        public final DspParams params;
        public final int rate;

        public Staged(DspParams params, int i, double d) {
            Intrinsics.checkNotNullParameter(params, "params");
            this.params = params;
            this.rate = i;
            this.eqGainDb = d;
        }
    }

    public DspEngine() {
        List list = (List) DspParams.flatBands$delegate.getValue();
        ReverbEngine reverbEngine = ReverbEngine.studio;
        ReverbPreset reverbPreset = ReverbPreset.scene;
        double d = reverbPreset.mix;
        double d2 = reverbPreset.damp;
        double d3 = reverbPreset.filter;
        double d4 = reverbPreset.fade;
        double d5 = reverbPreset.preDelay;
        double d6 = reverbPreset.preDelayMix;
        double d7 = reverbPreset.size;
        StudioReverbPreset studioReverbPreset = StudioReverbPreset.chamber;
        this.staged = new AtomicReference(new Staged(new DspParams(0.0d, false, list, 0.0d, true, false, 0.0d, 0.0d, 120.0d, 6000.0d, false, reverbEngine, d, d2, d3, d4, d5, d6, d7, 0.6d, 0.6d, studioReverbPreset.mix, studioReverbPreset.decay, studioReverbPreset.size, studioReverbPreset.preDelayMS, studioReverbPreset.bassDecay, studioReverbPreset.trebleDecay, studioReverbPreset.lowCut, studioReverbPreset.highCut, studioReverbPreset.diffusion, studioReverbPreset.modulation, studioReverbPreset.early, studioReverbPreset.width, studioReverbPreset.getPresence(), false, false, 60.0d, 1.25d, 45.0d, 40.0d, 35.0d, 1.0d, 0.0d, false, true, -0.5d, 120.0d, 0.0d), 48000, 0.0d));
        this.updateRate = 48000;
        this.resetNanos = System.nanoTime();
        this.sampleRate = 48000;
        this.channels = 2;
        this.midSongAfterNanos = 250000000L;
        this.ch = new float[0][];
        this.dryL = new float[512];
        this.dryR = new float[512];
        this.fade = new float[512];
        this.inGain = 1.0f;
        this.inGainTarget = 1.0f;
        this.glideSamples = 1440;
        this.eq = new BiquadBank(10);
        this.tone = new BiquadBank(2);
        this.hall = new HallReverbUnit();
        this.freeverb = new FreeverbUnit();
        this.reverb = new ReverbUnit();
        this.spatial = new SpatialUnit();
        this.dsp = new SonoraDspUnit();
        this.hallGate = new Gate(0.05f, 0.15f);
        this.freeverbGate = new Gate(0.05f, 0.15f);
        this.reverbGate = new Gate(0.05f, 0.15f);
        this.spatialGate = new Gate(0.04f, 0.04f);
    }

    public static float clean(float f) {
        if (f > -32.0f && f < 32.0f) {
            return f;
        }
        if (f == f) {
            return f > 0.0f ? 32.0f : -32.0f;
        }
        return 0.0f;
    }

    public static float lim(double d, double d2, double d3, double d4) {
        if (d < d2) {
            d = d < d2 ? d2 : d4;
        } else if (d > d3) {
            d = d3;
        }
        return (float) d;
    }

    public static void setGate(Gate gate, boolean z, boolean z2, float f) {
        if (z2) {
            if (!z) {
                gate.close();
                return;
            }
            gate.blend = 1.0f;
            gate.target = 1.0f;
            gate.inc = 0.0f;
            gate.left = 0;
            gate.on = true;
            gate.easeInput = false;
            return;
        }
        if (z != gate.on) {
            if (z && gate.getClosed()) {
                gate.easeInput = true;
            }
            gate.on = z;
            float f2 = z ? 1.0f : 0.0f;
            gate.target = f2;
            int i = (int) ((z ? gate.fadeInSeconds : gate.fadeOutSeconds) * f * (z ? 1.0f - gate.blend : gate.blend));
            if (i >= 1) {
                gate.inc = (f2 - gate.blend) / i;
                gate.left = i;
            } else {
                gate.blend = f2;
                gate.inc = 0.0f;
                gate.left = 0;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void apply(Staged staged, boolean z) {
        int i;
        int i2;
        boolean z2;
        boolean z3;
        boolean z4;
        Gate gate;
        float f;
        boolean z5;
        int i3;
        int i4;
        this.applied = staged;
        DspParams dspParams = staged.params;
        boolean z6 = dspParams.needsProcessing;
        float f2 = this.sampleRate;
        double lim = z6 ? lim(dspParams.sourceGainDb, -96.0d, 36.0d, 0.0d) + staged.eqGainDb : 0.0d;
        float pow = lim == 0.0d ? 1.0f : (float) Math.pow(10.0d, lim / 20);
        if (z) {
            this.inGain = pow;
            this.inGainTarget = pow;
            this.inGainInc = 0.0f;
            this.inGainLeft = 0;
        } else if (pow != this.inGainTarget) {
            this.inGainTarget = pow;
            float f3 = pow - this.inGain;
            int i5 = this.glideSamples;
            this.inGainInc = f3 / i5;
            this.inGainLeft = i5;
        }
        int i6 = 1;
        boolean z7 = z6 && dspParams.eqEnabled;
        int i7 = 0;
        while (i7 < 10) {
            if (!z7 || i7 >= dspParams.eqCount || dspParams.eqBypass[i7]) {
                i3 = i7;
                i4 = i6;
                this.eq.setIdentity(i3, z);
            } else {
                i3 = i7;
                i4 = i6;
                this.eq.setBand(i7, dspParams.eqType[i7], dspParams.eqFrequency[i7], dspParams.eqBandwidth[i7], dspParams.eqGain[i7], z);
            }
            i7 = i3 + 1;
            i6 = i4;
        }
        int i8 = i6;
        if (z6 && dspParams.toneEnabled) {
            this.tone.setBand(0, EQBandType.lowShelf, lim(dspParams.bassFrequency, 20.0d, 500.0d, 120.0d), 0.5f, lim(dspParams.bassDB, -18.0d, 18.0d, 0.0d), z);
            this.tone.setBand(1, EQBandType.highShelf, lim(dspParams.trebleFrequency, 1000.0d, 16000.0d, 6000.0d), 0.5f, lim(dspParams.trebleDB, -18.0d, 18.0d, 0.0d), z);
        } else {
            BiquadBank biquadBank = this.tone;
            biquadBank.setIdentity(0, z);
            biquadBank.setIdentity(i8, z);
        }
        int i9 = (z6 && dspParams.reverbEnabled) ? i8 : 0;
        ReverbEngine reverbEngine = dspParams.reverbEngine;
        int i10 = (i9 == 0 || reverbEngine != ReverbEngine.studio) ? 0 : i8;
        int i11 = (i9 == 0 || reverbEngine != ReverbEngine.classic) ? 0 : i8;
        int i12 = (i9 != 0 && i10 == 0 && i11 == 0) ? i8 : 0;
        Gate gate2 = this.hallGate;
        if (i10 != 0) {
            boolean closed = gate2.getClosed();
            HallReverbUnit hallReverbUnit = this.hall;
            if (closed) {
                hallReverbUnit.clear();
            }
            float lim2 = lim(dspParams.studioMix, 0.0d, 1.0d, 0.0d);
            int i13 = i12;
            float lim3 = lim(dspParams.studioDecay, 0.2d, 20.0d, 1.6d);
            float lim4 = lim(dspParams.studioSize, 0.0d, 1.0d, 0.5d);
            float lim5 = lim(dspParams.studioPreDelayMS, 0.0d, 250.0d, 0.0d);
            float lim6 = lim(dspParams.studioBassDecay, 0.5d, 2.0d, 1.0d);
            float lim7 = lim(dspParams.studioTrebleDecay, 0.1d, 1.0d, 0.5d);
            int i14 = i11;
            float lim8 = lim(dspParams.studioLowCut, 20.0d, 600.0d, 80.0d);
            int i15 = i10;
            float lim9 = lim(dspParams.studioHighCut, 1000.0d, 20000.0d, 9000.0d);
            float lim10 = lim(dspParams.studioDiffusion, 0.0d, 1.0d, 0.75d);
            float lim11 = lim(dspParams.studioModulation, 0.0d, 1.0d, 0.0d);
            float lim12 = lim(dspParams.studioEarly, 0.0d, 1.0d, 0.0d);
            float lim13 = lim(dspParams.studioWidth, 0.0d, 1.0d, 1.0d);
            float lim14 = lim(dspParams.reverbClarity, 0.0d, 1.0d, 0.0d);
            float lim15 = lim(dspParams.studioPresence, 0.0d, 1.0d, 0.0d);
            float lim16 = lim(dspParams.reverbBassDistance, 0.0d, 1.0d, 0.0d);
            boolean z8 = z || closed;
            hallReverbUnit.getClass();
            z2 = z6;
            i2 = i13;
            i = i14;
            float lim17 = HallReverbUnit.lim(lim2, 0.0f, 1.0f);
            float lim18 = HallReverbUnit.lim(lim3, 0.2f, 20.0f);
            float lim19 = HallReverbUnit.lim(lim4, 0.0f, 1.0f);
            float lim20 = HallReverbUnit.lim(lim5, 0.0f, 250.0f);
            float lim21 = HallReverbUnit.lim(lim6, 0.5f, 2.0f);
            float lim22 = HallReverbUnit.lim(lim7, 0.1f, 1.0f);
            float lim23 = HallReverbUnit.lim(lim8, 20.0f, 600.0f);
            float lim24 = HallReverbUnit.lim(lim9, 1000.0f, 20000.0f);
            float lim25 = HallReverbUnit.lim(lim10, 0.0f, 1.0f);
            float lim26 = HallReverbUnit.lim(lim11, 0.0f, 1.0f);
            boolean z9 = z8;
            float lim27 = HallReverbUnit.lim(lim12, 0.0f, 1.0f);
            float lim28 = HallReverbUnit.lim(lim13, 0.0f, 1.0f);
            float lim29 = HallReverbUnit.lim(lim14, 0.0f, 1.0f);
            float lim30 = HallReverbUnit.lim(lim15, 0.0f, 1.0f);
            float lim31 = HallReverbUnit.lim(lim16, 0.0f, 1.0f);
            float f4 = hallReverbUnit.mix;
            boolean z10 = dspParams.studioFreeze;
            if (lim17 != f4 || lim18 != hallReverbUnit.decay || lim19 != hallReverbUnit.size || lim20 != hallReverbUnit.preDelayMS || lim21 != hallReverbUnit.bassDecay || lim22 != hallReverbUnit.trebleDecay || lim23 != hallReverbUnit.lowCut || lim24 != hallReverbUnit.highCut || lim25 != hallReverbUnit.diffusion || lim26 != hallReverbUnit.modulation || lim27 != hallReverbUnit.early || lim28 != hallReverbUnit.width || z10 != hallReverbUnit.freeze || lim29 != hallReverbUnit.clarity || lim30 != hallReverbUnit.presence || lim31 != hallReverbUnit.bassDistance || z9) {
                hallReverbUnit.mix = lim17;
                hallReverbUnit.decay = lim18;
                hallReverbUnit.size = lim19;
                hallReverbUnit.preDelayMS = lim20;
                hallReverbUnit.bassDecay = lim21;
                hallReverbUnit.trebleDecay = lim22;
                hallReverbUnit.lowCut = lim23;
                hallReverbUnit.highCut = lim24;
                hallReverbUnit.diffusion = lim25;
                hallReverbUnit.modulation = lim26;
                hallReverbUnit.early = lim27;
                hallReverbUnit.width = lim28;
                hallReverbUnit.freeze = z10;
                hallReverbUnit.clarity = lim29;
                hallReverbUnit.presence = lim30;
                hallReverbUnit.bassDistance = lim31;
                hallReverbUnit.settingsChanged(z9);
            }
            z3 = z;
            z4 = i15;
            gate = gate2;
            f = f2;
        } else {
            i = i11;
            i2 = i12;
            z2 = z6;
            z3 = z;
            z4 = i10;
            gate = gate2;
            f = f2;
        }
        setGate(gate, z4, z3, f);
        Gate gate3 = this.freeverbGate;
        if (i != 0) {
            boolean closed2 = gate3.getClosed();
            FreeverbUnit freeverbUnit = this.freeverb;
            if (closed2) {
                freeverbUnit.clear();
            }
            float lim32 = lim(dspParams.reverbMix, 0.0d, 1.0d, 0.0d);
            float lim33 = lim(dspParams.reverbSize, 0.0d, 1.0d, 0.0d);
            float lim34 = lim(dspParams.reverbFade, 0.0d, 1.0d, 0.0d);
            float lim35 = lim(dspParams.reverbDamp, 0.0d, 1.0d, 0.0d);
            float lim36 = lim(dspParams.reverbFilter, 0.0d, 1.0d, 0.0d);
            float lim37 = lim(dspParams.reverbPreDelay, 0.0d, 1.0d, 0.0d);
            float lim38 = lim(dspParams.reverbPreDelayMix, 0.0d, 1.0d, 0.0d);
            float lim39 = lim(dspParams.reverbClarity, 0.0d, 1.0d, 0.0d);
            float f5 = f;
            float lim40 = lim(dspParams.reverbBassDistance, 0.0d, 1.0d, 0.0d);
            boolean z11 = z3 || closed2;
            freeverbUnit.getClass();
            float unit = FreeverbUnit.unit(lim32);
            float unit2 = FreeverbUnit.unit(lim33);
            float unit3 = FreeverbUnit.unit(lim34);
            float unit4 = FreeverbUnit.unit(lim35);
            float unit5 = FreeverbUnit.unit(lim36);
            float unit6 = FreeverbUnit.unit(lim37);
            float unit7 = FreeverbUnit.unit(lim38);
            float unit8 = FreeverbUnit.unit(1.0f);
            float unit9 = FreeverbUnit.unit(lim39);
            float unit10 = FreeverbUnit.unit(lim40);
            if (unit != freeverbUnit.mix || unit2 != freeverbUnit.size || unit3 != freeverbUnit.fade || unit4 != freeverbUnit.dampSetting || unit5 != freeverbUnit.filter || unit6 != freeverbUnit.preDelay || unit7 != freeverbUnit.preDelayMix || unit8 != freeverbUnit.width || unit9 != freeverbUnit.clarity || unit10 != freeverbUnit.bassDistance || z11) {
                freeverbUnit.mix = unit;
                freeverbUnit.size = unit2;
                freeverbUnit.fade = unit3;
                freeverbUnit.dampSetting = unit4;
                freeverbUnit.filter = unit5;
                freeverbUnit.preDelay = unit6;
                freeverbUnit.preDelayMix = unit7;
                freeverbUnit.width = unit8;
                freeverbUnit.clarity = unit9;
                freeverbUnit.bassDistance = unit10;
                freeverbUnit.settingsChanged(z11);
            }
            z5 = i;
            f = f5;
        } else {
            z5 = i;
        }
        setGate(gate3, z5, z3, f);
        Gate gate4 = this.reverbGate;
        if (i2 != 0) {
            boolean closed3 = gate4.getClosed();
            ReverbUnit reverbUnit = this.reverb;
            if (closed3) {
                reverbUnit.clear();
            }
            float lim41 = lim(dspParams.reverbMix, 0.0d, 1.0d, 0.0d);
            float lim42 = lim(dspParams.reverbSize, 0.0d, 1.0d, 0.0d);
            float lim43 = lim(dspParams.reverbFade, 0.0d, 1.0d, 0.0d);
            float lim44 = lim(dspParams.reverbDamp, 0.0d, 1.0d, 0.0d);
            float lim45 = lim(dspParams.reverbPreDelay, 0.0d, 1.0d, 0.0d);
            float lim46 = lim(dspParams.reverbClarity, 0.0d, 1.0d, 0.0d);
            float lim47 = lim(dspParams.reverbBassDistance, 0.0d, 1.0d, 0.0d);
            boolean z12 = z3 || closed3;
            reverbUnit.getClass();
            float unit$1 = ReverbUnit.unit$1(lim41);
            float unit$12 = ReverbUnit.unit$1(lim42);
            float unit$13 = ReverbUnit.unit$1(lim43);
            float unit$14 = ReverbUnit.unit$1(lim44);
            float unit$15 = ReverbUnit.unit$1(lim45);
            float unit$16 = ReverbUnit.unit$1(lim46);
            float unit$17 = ReverbUnit.unit$1(lim47);
            if (unit$1 != reverbUnit.mix || unit$12 != reverbUnit.size || unit$13 != reverbUnit.fade || unit$14 != reverbUnit.dampSetting || unit$15 != reverbUnit.preDelay || unit$16 != reverbUnit.clarity || unit$17 != reverbUnit.bassDistance || z12) {
                reverbUnit.mix = unit$1;
                reverbUnit.size = unit$12;
                reverbUnit.fade = unit$13;
                reverbUnit.dampSetting = unit$14;
                reverbUnit.preDelay = unit$15;
                reverbUnit.clarity = unit$16;
                reverbUnit.bassDistance = unit$17;
                reverbUnit.settingsChanged(z12);
            }
        }
        setGate(gate4, i2, z3, f);
        boolean z13 = z2 && dspParams.spatialEnabled;
        Gate gate5 = this.spatialGate;
        if (z13) {
            boolean closed4 = gate5.getClosed();
            SpatialUnit spatialUnit = this.spatial;
            if (closed4) {
                spatialUnit.clear();
            }
            float lim48 = lim(dspParams.spatialAmount, 0.0d, 100.0d, 0.0d);
            float lim49 = lim(dspParams.spatialWidth, 0.0d, 2.0d, 1.0d);
            float lim50 = lim(dspParams.spatialCrossfeed, 0.0d, 100.0d, 0.0d);
            float lim51 = lim(dspParams.spatialDepth, 0.0d, 100.0d, 0.0d);
            float lim52 = lim(dspParams.spatialElevation, 0.0d, 100.0d, 0.0d);
            boolean z14 = z3 || closed4;
            if (lim48 != spatialUnit.amount || lim49 != spatialUnit.width || lim50 != spatialUnit.crossfeed || lim51 != spatialUnit.depth || lim52 != spatialUnit.elevation || z14) {
                spatialUnit.amount = lim48;
                spatialUnit.width = lim49;
                spatialUnit.crossfeed = lim50;
                spatialUnit.depth = lim51;
                spatialUnit.elevation = lim52;
                spatialUnit.settingsChanged(z14);
            }
        }
        setGate(gate5, z13, z3, f);
        double d = 10.0f;
        float f6 = 20;
        float pow2 = (float) Math.pow(d, lim(dspParams.limiterThresholdDB, -12.0d, 0.0d, -0.5d) / f6);
        float lim53 = lim(dspParams.limiterReleaseMS, 10.0d, 1000.0d, 120.0d);
        if (!z2) {
            this.dsp.set(1.0f, 1.0f, 0.0f, false, pow2, lim53, z);
            return;
        }
        this.dsp.set((float) Math.pow(d, lim(dspParams.masterPreampDB, -24.0d, 12.0d, 0.0d) / f6), dspParams.monoDownmix ? 0.0f : lim(dspParams.stereoWidth, 0.0d, 2.0d, 1.0d), this.channels == 1 ? 0.0f : lim(dspParams.balance, -1.0d, 1.0d, 0.0d), dspParams.limiterEnabled, pow2, lim53, z);
    }

    public final void configure(int i, int i2) {
        int coerceIn = Collections.coerceIn(i, 8000, 192000);
        int max = Math.max(1, i2);
        if (!this.configured || coerceIn != this.sampleRate || max != this.channels) {
            this.sampleRate = coerceIn;
            this.channels = max;
            int max2 = Math.max(2, max);
            if (this.ch.length != max2) {
                float[][] fArr = new float[max2][];
                for (int i3 = 0; i3 < max2; i3++) {
                    fArr[i3] = new float[512];
                }
                this.ch = fArr;
            }
            float f = coerceIn;
            this.glideSamples = Math.max(1, (int) (f * 0.03f));
            this.eq.configure(coerceIn, max);
            this.tone.configure(coerceIn, max);
            HallReverbUnit hallReverbUnit = this.hall;
            hallReverbUnit.setRate(coerceIn);
            float f2 = hallReverbUnit.sampleRate;
            float f3 = f2 / 48000.0f;
            int ringSize = Lifecycles.ringSize((((int) (0.0025f * f2)) * 2) + ((int) (HallReverbUnit.lineBase[7] * f3 * 1.6f)) + 16);
            int ringSize2 = Lifecycles.ringSize(((int) ((HallReverbUnit.diffBase[3] + 19) * f3 * 1.6f)) + 92);
            int ringSize3 = Lifecycles.ringSize(((int) (Math.max(HallReverbUnit.tapMSL[7], HallReverbUnit.tapMSR[7]) * 0.001f * f2 * 1.25f)) + 16);
            int ringSize4 = Lifecycles.ringSize(((int) (f2 * 0.25f)) + 16);
            if (ringSize != hallReverbUnit.lineCap) {
                hallReverbUnit.lineCap = ringSize;
                hallReverbUnit.lineMask = ringSize - 1;
                hallReverbUnit.lines = new float[ringSize * 8];
            }
            if (ringSize2 != hallReverbUnit.diffCap) {
                hallReverbUnit.diffCap = ringSize2;
                hallReverbUnit.diffMask = ringSize2 - 1;
                hallReverbUnit.diff = new float[ringSize2 * 8];
            }
            if (ringSize3 != hallReverbUnit.erCap) {
                hallReverbUnit.erCap = ringSize3;
                hallReverbUnit.erMask = ringSize3 - 1;
                hallReverbUnit.erL = new float[ringSize3];
                hallReverbUnit.erR = new float[ringSize3];
            }
            if (ringSize4 != hallReverbUnit.preCap) {
                hallReverbUnit.preCap = ringSize4;
                hallReverbUnit.preMask = ringSize4 - 1;
                hallReverbUnit.preL = new float[ringSize4];
                hallReverbUnit.preR = new float[ringSize4];
            }
            float f4 = 1;
            hallReverbUnit.scHPCoef = f4 - ((float) Math.exp((-1570.7964f) / f2));
            hallReverbUnit.scLPCoef = f4 - ((float) Math.exp((Math.min(4000.0f, f2 * 0.45f) * (-6.2831855f)) / f2));
            hallReverbUnit.decor.configure(coerceIn);
            hallReverbUnit.directLows.configure(coerceIn);
            hallReverbUnit.roomLows.configure(coerceIn);
            hallReverbUnit.clear();
            hallReverbUnit.settingsChanged(true);
            FreeverbUnit freeverbUnit = this.freeverb;
            freeverbUnit.setRate(coerceIn);
            float f5 = freeverbUnit.sampleRate;
            float f6 = (f5 / 44100.0f) * 1.6f;
            int ringSize5 = Lifecycles.ringSize(((int) ((FreeverbUnit.combTuning[7] + 23) * f6)) + 4);
            int ringSize6 = Lifecycles.ringSize(((int) ((FreeverbUnit.allpassTuning[0] + 23) * f6)) + 4);
            int ringSize7 = Lifecycles.ringSize(((int) (0.2f * f5)) + 4);
            if (ringSize5 != freeverbUnit.combCap) {
                freeverbUnit.combCap = ringSize5;
                freeverbUnit.combMask = ringSize5 - 1;
                freeverbUnit.combs = new float[ringSize5 * 16];
            }
            if (ringSize6 != freeverbUnit.allpassCap) {
                freeverbUnit.allpassCap = ringSize6;
                freeverbUnit.allpassMask = ringSize6 - 1;
                freeverbUnit.allpasses = new float[ringSize6 * 8];
            }
            if (ringSize7 != freeverbUnit.preCap) {
                freeverbUnit.preCap = ringSize7;
                freeverbUnit.preMask = ringSize7 - 1;
                freeverbUnit.preL = new float[ringSize7];
                freeverbUnit.preR = new float[ringSize7];
            }
            freeverbUnit.scHPCoef = f4 - ((float) Math.exp((-1570.7964f) / f5));
            freeverbUnit.scLPCoef = f4 - ((float) Math.exp((Math.min(4000.0f, f5 * 0.45f) * (-6.2831855f)) / f5));
            freeverbUnit.decor.configure(coerceIn);
            freeverbUnit.directLows.configure(coerceIn);
            freeverbUnit.roomLows.configure(coerceIn);
            freeverbUnit.clear();
            freeverbUnit.settingsChanged(true);
            ReverbUnit reverbUnit = this.reverb;
            reverbUnit.setRate(coerceIn);
            float f7 = reverbUnit.sampleRate;
            int ringSize8 = Lifecycles.ringSize(((int) (0.0788f * f7)) + 16);
            int ringSize9 = Lifecycles.ringSize(((int) (0.029156001f * f7)) + 16);
            int ringSize10 = Lifecycles.ringSize(((int) (ReverbUnit.diffuserMS[3] * 0.001f * f7 * 1.6f)) + 16);
            int ringSize11 = Lifecycles.ringSize(((int) (f7 * 0.25f)) + 16);
            if (ringSize8 != reverbUnit.lineCap) {
                reverbUnit.lineCap = ringSize8;
                reverbUnit.lineMask = ringSize8 - 1;
                reverbUnit.lines = new float[ringSize8 * 4];
            }
            if (ringSize9 != reverbUnit.loopApCap) {
                reverbUnit.loopApCap = ringSize9;
                reverbUnit.loopApMask = ringSize9 - 1;
                reverbUnit.loopAp = new float[ringSize9 * 4];
            }
            if (ringSize10 != reverbUnit.diffCap) {
                reverbUnit.diffCap = ringSize10;
                reverbUnit.diffMask = ringSize10 - 1;
                reverbUnit.diff = new float[ringSize10 * 6];
            }
            if (ringSize11 != reverbUnit.preCap) {
                reverbUnit.preCap = ringSize11;
                reverbUnit.preMask = ringSize11 - 1;
                reverbUnit.preL = new float[ringSize11];
                reverbUnit.preR = new float[ringSize11];
            }
            float f8 = (-2) * 3.1415927f;
            reverbUnit.scHPCoef = f4 - ((float) Math.exp((250 * f8) / f7));
            reverbUnit.scLPCoef = f4 - ((float) Math.exp((Math.min(4000.0f, 0.45f * f7) * f8) / f7));
            reverbUnit.decor.configure(coerceIn);
            reverbUnit.directLows.configure(coerceIn);
            reverbUnit.roomLows.configure(coerceIn);
            reverbUnit.clear();
            reverbUnit.settingsChanged(true);
            SpatialUnit spatialUnit = this.spatial;
            spatialUnit.setRate(coerceIn);
            float f9 = spatialUnit.sampleRate;
            float[] fArr2 = SpatialUnit.tapsMS;
            int ringSize12 = Lifecycles.ringSize(((int) (fArr2[11] * 0.001f * f9)) + 16);
            int ringSize13 = Lifecycles.ringSize(((int) (0.00108f * f9)) + 8);
            if (ringSize12 != spatialUnit.erCap) {
                spatialUnit.erCap = ringSize12;
                spatialUnit.erMask = ringSize12 - 1;
                spatialUnit.erL = new float[ringSize12];
                spatialUnit.erR = new float[ringSize12];
            }
            if (ringSize13 != spatialUnit.itdCap) {
                spatialUnit.itdCap = ringSize13;
                spatialUnit.itdMask = ringSize13 - 1;
                spatialUnit.itdL = new float[ringSize13];
                spatialUnit.itdR = new float[ringSize13];
            }
            for (int i4 = 0; i4 < 12; i4++) {
                spatialUnit.tapSizes[i4] = Math.max(1, Math.min(spatialUnit.erCap - 1, (int) (fArr2[i4] * 0.001f * f9)));
            }
            spatialUnit.itdSize = Math.max(1, Math.min(spatialUnit.itdCap - 1, (int) (2.7E-4f * f9)));
            spatialUnit.shadowCoef = SpatialUnit.onePole(900.0f, f9);
            spatialUnit.elevCoefLow = SpatialUnit.onePole(5000.0f, f9);
            spatialUnit.elevCoefHigh = SpatialUnit.onePole(9000.0f, f9);
            spatialUnit.clear();
            spatialUnit.settingsChanged(true);
            SonoraDspUnit sonoraDspUnit = this.dsp;
            sonoraDspUnit.getClass();
            float coerceIn2 = Collections.coerceIn(f, 8000.0f, 192000.0f);
            sonoraDspUnit.sampleRate = coerceIn2;
            sonoraDspUnit.glideSamples = Math.max(1, (int) (coerceIn2 * 0.03f));
            sonoraDspUnit.offStep = 1.0f / Math.max(1.0f, sonoraDspUnit.sampleRate * 0.05f);
            sonoraDspUnit.easeStep = (float) Math.pow(0.015625d, 1.0d / sonoraDspUnit.glideSamples);
            int max3 = Math.max(16, Math.min(1024, (int) (sonoraDspUnit.sampleRate * 0.0015d)));
            sonoraDspUnit.lookSize = max3;
            int ringSize14 = Lifecycles.ringSize(max3 + 1);
            int max4 = Math.max(2, max2);
            if (sonoraDspUnit.look.length != max4 || sonoraDspUnit.lookMask != ringSize14 - 1) {
                float[][] fArr3 = new float[max4][];
                for (int i5 = 0; i5 < max4; i5++) {
                    fArr3[i5] = new float[ringSize14];
                }
                sonoraDspUnit.look = fArr3;
                sonoraDspUnit.lookMask = ringSize14 - 1;
            }
            sonoraDspUnit.refreshReleaseCoef();
            sonoraDspUnit.attackCoef = f4 - ((float) Math.exp((-1.0f) / Math.max(Math.max(1, sonoraDspUnit.lookSize) * 0.4f, 1.0f)));
            sonoraDspUnit.clear();
            this.configured = true;
        }
        this.updateRate = coerceIn;
        loop0: while (true) {
            Staged staged = (Staged) this.staged.get();
            if (staged.rate == coerceIn) {
                break;
            }
            AtomicReference atomicReference = this.staged;
            DspParams dspParams = staged.params;
            Staged staged2 = new Staged(dspParams, coerceIn, dspParams.eqGlobalGainDB(coerceIn));
            while (!atomicReference.compareAndSet(staged, staged2)) {
                if (atomicReference.get() != staged) {
                    break;
                }
            }
            break loop0;
        }
        this.resetNanos = System.nanoTime();
        this.resetPending = false;
        hardReset();
    }

    public final void hardReset() {
        this.eq.clear();
        this.tone.clear();
        this.dsp.clear();
        this.hallGate.close();
        this.freeverbGate.close();
        this.reverbGate.close();
        this.spatialGate.close();
        this.inGain = 1.0f;
        this.inGainTarget = 1.0f;
        this.inGainInc = 0.0f;
        this.inGainLeft = 0;
        this.applied = null;
        this.flowing = false;
        this.engineOn = false;
    }

    public final void run(Gate gate, GlidingUnit glidingUnit, float[] fArr, float[] fArr2, int i) {
        float[] fArr3;
        float f = 1.0f;
        if (gate.left == 0) {
            float f2 = gate.blend;
            if (f2 == 0.0f) {
                return;
            }
            if (f2 == 1.0f) {
                glidingUnit.process(fArr, fArr2, i);
                return;
            }
        }
        float[] fArr4 = this.dryL;
        System.arraycopy(fArr, 0, fArr4, 0, i);
        float[] fArr5 = this.dryR;
        System.arraycopy(fArr2, 0, fArr5, 0, i);
        float f3 = gate.blend;
        int i2 = gate.left;
        float f4 = gate.inc;
        float f5 = gate.target;
        int i3 = 0;
        while (true) {
            fArr3 = this.fade;
            if (i3 >= i) {
                break;
            }
            if (i2 > 0) {
                i2--;
                f3 = i2 == 0 ? f5 : f3 + f4;
            }
            fArr3[i3] = f3;
            i3++;
        }
        int i4 = gate.left;
        gate.blend = f3;
        gate.left = i2;
        float dryLevel = glidingUnit.getDryLevel();
        boolean z = gate.easeInput && dryLevel >= 0.0f;
        if (z) {
            for (int i5 = 0; i5 < i; i5++) {
                fArr[i5] = fArr[i5] * fArr3[i5];
                fArr2[i5] = fArr2[i5] * fArr3[i5];
            }
        }
        glidingUnit.process(fArr, fArr2, i);
        int i6 = 0;
        while (i6 < i) {
            float f6 = fArr3[i6];
            if (i6 < i4) {
                if (z) {
                    float f7 = (f - f6) * f6 * dryLevel;
                    float f8 = fArr4[i6];
                    fArr[i6] = (f8 * f7) + Scale$$ExternalSyntheticOutline0.m(fArr[i6], f8, f6, f8);
                    float f9 = fArr5[i6];
                    fArr2[i6] = (f9 * f7) + Scale$$ExternalSyntheticOutline0.m(fArr2[i6], f9, f6, f9);
                } else {
                    float f10 = fArr4[i6];
                    fArr[i6] = Scale$$ExternalSyntheticOutline0.m(fArr[i6], f10, f6, f10);
                    float f11 = fArr5[i6];
                    fArr2[i6] = Scale$$ExternalSyntheticOutline0.m(fArr2[i6], f11, f6, f11);
                }
            } else if (f6 == 0.0f) {
                fArr[i6] = fArr4[i6];
                fArr2[i6] = fArr5[i6];
            }
            i6++;
            f = 1.0f;
        }
        if (i2 == 0) {
            gate.easeInput = false;
        }
    }
}
