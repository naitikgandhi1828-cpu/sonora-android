package com.sonora.player.audio.dsp;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import coil.network.HttpException;
import com.sonora.player.App$$ExternalSyntheticLambda3;
import com.sonora.player.settings.EQBand;
import com.sonora.player.settings.EQBandType;
import com.sonora.player.settings.ReverbEngine;
import java.util.List;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DspParams {
    public static final SynchronizedLazyImpl flatBands$delegate = ResultKt.lazy(new App$$ExternalSyntheticLambda3(6));
    public final double balance;
    public final double bassDB;
    public final double bassFrequency;
    public volatile BoostMemo boostMemo;
    public final boolean eqAutoPreamp;
    public final List eqBands;
    public final float[] eqBandwidth;
    public final boolean[] eqBypass;
    public final int eqCount;
    public final boolean eqEnabled;
    public final float[] eqFrequency;
    public final float[] eqGain;
    public final double eqPreampDB;
    public final EQBandType[] eqType;
    public final boolean limiterEnabled;
    public final double limiterReleaseMS;
    public final double limiterThresholdDB;
    public final double masterPreampDB;
    public final boolean monoDownmix;
    public final boolean needsProcessing;
    public final double reverbBassDistance;
    public final double reverbClarity;
    public final double reverbDamp;
    public final boolean reverbEnabled;
    public final ReverbEngine reverbEngine;
    public final double reverbFade;
    public final double reverbFilter;
    public final double reverbMix;
    public final double reverbPreDelay;
    public final double reverbPreDelayMix;
    public final double reverbSize;
    public final double reverbTailSeconds;
    public final double sourceGainDb;
    public final double spatialAmount;
    public final double spatialCrossfeed;
    public final double spatialDepth;
    public final double spatialElevation;
    public final boolean spatialEnabled;
    public final double spatialWidth;
    public final double stereoWidth;
    public final double studioBassDecay;
    public final double studioDecay;
    public final double studioDiffusion;
    public final double studioEarly;
    public final boolean studioFreeze;
    public final double studioHighCut;
    public final double studioLowCut;
    public final double studioMix;
    public final double studioModulation;
    public final double studioPreDelayMS;
    public final double studioPresence;
    public final double studioSize;
    public final double studioTrebleDecay;
    public final double studioWidth;
    public final boolean toneEnabled;
    public final double trebleDB;
    public final double trebleFrequency;

    public final class BoostMemo {
        public final double boostDB;
        public final double sampleRate;

        public BoostMemo(double d, double d2) {
            this.sampleRate = d;
            this.boostDB = d2;
        }
    }

    public DspParams(double d, boolean z, List eqBands, double d2, boolean z2, boolean z3, double d3, double d4, double d5, double d6, boolean z4, ReverbEngine reverbEngine, double d7, double d8, double d9, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17, double d18, double d19, double d20, double d21, double d22, double d23, double d24, double d25, double d26, double d27, double d28, boolean z5, boolean z6, double d29, double d30, double d31, double d32, double d33, double d34, double d35, boolean z7, boolean z8, double d36, double d37, double d38) {
        double max;
        double d39;
        double max2;
        Intrinsics.checkNotNullParameter(eqBands, "eqBands");
        Intrinsics.checkNotNullParameter(reverbEngine, "reverbEngine");
        this.sourceGainDb = d;
        this.eqEnabled = z;
        this.eqPreampDB = d2;
        this.eqAutoPreamp = z2;
        this.toneEnabled = z3;
        this.bassDB = d3;
        this.trebleDB = d4;
        this.bassFrequency = d5;
        this.trebleFrequency = d6;
        this.reverbEnabled = z4;
        this.reverbEngine = reverbEngine;
        this.reverbMix = d7;
        this.reverbDamp = d8;
        this.reverbFilter = d9;
        this.reverbFade = d10;
        this.reverbPreDelay = d11;
        this.reverbPreDelayMix = d12;
        this.reverbSize = d13;
        this.reverbClarity = d14;
        this.reverbBassDistance = d15;
        this.studioMix = d16;
        this.studioDecay = d17;
        this.studioSize = d18;
        this.studioPreDelayMS = d19;
        this.studioBassDecay = d20;
        this.studioTrebleDecay = d21;
        this.studioLowCut = d22;
        this.studioHighCut = d23;
        this.studioDiffusion = d24;
        this.studioModulation = d25;
        this.studioEarly = d26;
        this.studioWidth = d27;
        this.studioPresence = d28;
        this.studioFreeze = z5;
        this.spatialEnabled = z6;
        this.spatialAmount = d29;
        this.spatialWidth = d30;
        this.spatialCrossfeed = d31;
        this.spatialDepth = d32;
        this.spatialElevation = d33;
        this.stereoWidth = d34;
        this.balance = d35;
        this.monoDownmix = z7;
        this.limiterEnabled = z8;
        this.limiterThresholdDB = d36;
        this.limiterReleaseMS = d37;
        this.masterPreampDB = d38;
        List list = CollectionsKt.toList(eqBands);
        this.eqBands = list;
        this.needsProcessing = z || z3 || z4 || z6 || Math.abs(d34 - ((double) 1)) > 0.01d || Math.abs(d35) > 0.01d || z7 || Math.abs(d38) > 0.01d || z8 || Math.abs(d) > 0.001d;
        if (z4) {
            int ordinal = reverbEngine.ordinal();
            if (ordinal != 0) {
                if (ordinal == 1) {
                    max = Math.max(EqResponse.access$limit(d11, 0.0d, 1.0d, 0.0d) * 0.2d, clarityFloorMS(d13) / 1000) + (((-3) * (((EqResponse.access$limit(d13, 0.0d, 1.0d, 0.5d) * 1.25d) + 0.35d) * 0.037188208616780044d)) / Math.log10((EqResponse.access$limit(d10, 0.0d, 1.0d, 0.5d) * 0.28d) + 0.7d));
                    d39 = 20.0d;
                    max2 = Math.max(0.0d, Math.min(d39, max));
                } else {
                    if (ordinal != 2) {
                        throw new HttpException();
                    }
                    double access$limit = EqResponse.access$limit(d13, 0.0d, 1.0d, 0.0d);
                    ReverbRoom.Companion.getClass();
                    ReverbRoom forSize = EqResponse.forSize(access$limit);
                    max = Math.max((EqResponse.access$limit(d11, 0.0d, 1.0d, 0.0d) * 0.2d) + forSize.minDelay, clarityFloorMS(d13) / 1000) + Math.min(20.0d, Math.max(0.05d, forSize.decayAt0Hz * (Math.max(0.1d, (EqResponse.access$limit(d10, 0.0d, 1.0d, 0.5d) * 7.5d) + 0.4d) / 2.4d)));
                    d39 = 20.0d;
                    max2 = Math.max(0.0d, Math.min(d39, max));
                }
            } else if (z5) {
                d39 = 20.0d;
                max = 20.0d;
                max2 = Math.max(0.0d, Math.min(d39, max));
            } else {
                max = (Math.max(EqResponse.access$limit(d19, 0.0d, 250.0d, 0.0d), clarityFloorMS(d18)) / 1000) + (Math.max(EqResponse.access$limit(d20, 0.5d, 2.0d, 1.0d), EqResponse.access$limit(d21, 0.1d, 1.0d, 0.5d)) * EqResponse.access$limit(d17, 0.2d, 20.0d, 1.6d)) + 0.1d;
                d39 = 20.0d;
                max2 = Math.max(0.0d, Math.min(d39, max));
            }
        } else {
            max2 = 0.0d;
        }
        this.reverbTailSeconds = max2;
        int min = Math.min(10, list.size());
        this.eqCount = min;
        EQBandType[] eQBandTypeArr = new EQBandType[min];
        for (int i = 0; i < min; i++) {
            eQBandTypeArr[i] = ((EQBand) this.eqBands.get(i)).type;
        }
        this.eqType = eQBandTypeArr;
        int i2 = this.eqCount;
        float[] fArr = new float[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            fArr[i3] = ((EQBand) this.eqBands.get(i3)).frequency;
        }
        this.eqFrequency = fArr;
        int i4 = this.eqCount;
        float[] fArr2 = new float[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            fArr2[i5] = ((EQBand) this.eqBands.get(i5)).bandwidth;
        }
        this.eqBandwidth = fArr2;
        int i6 = this.eqCount;
        float[] fArr3 = new float[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            fArr3[i7] = ((EQBand) this.eqBands.get(i7)).gain;
        }
        this.eqGain = fArr3;
        int i8 = this.eqCount;
        boolean[] zArr = new boolean[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            zArr[i9] = ((EQBand) this.eqBands.get(i9)).bypass;
        }
        this.eqBypass = zArr;
    }

    public final double clarityFloorMS(double d) {
        float access$limit = (float) EqResponse.access$limit(d, 0.0d, 1.0d, 0.5d);
        float min = Math.min(1.0f, Math.max(0.0f, (float) EqResponse.access$limit(this.reverbClarity, 0.0d, 1.0d, 0.0d)) / 0.5f);
        if (access$limit < 0.0f) {
            access$limit = 0.0f;
        } else if (access$limit > 1.0f) {
            access$limit = 1.0f;
        }
        return Scale$$ExternalSyntheticOutline0.m$1(access$limit, 25.0f, 15.0f, min);
    }

    public final double eqGlobalGainDB(double d) {
        double d2;
        if (!this.eqEnabled) {
            return 0.0d;
        }
        double d3 = this.eqPreampDB;
        double d4 = (Double.isInfinite(d3) || Double.isNaN(d3)) ? 0.0d : this.eqPreampDB;
        if (this.eqAutoPreamp) {
            BoostMemo boostMemo = this.boostMemo;
            if (boostMemo == null || boostMemo.sampleRate != d) {
                double maxBoostDB = EqResponse.maxBoostDB(this.eqBands.size() > 10 ? this.eqBands.subList(0, 10) : this.eqBands, d > 0.0d ? d : 48000.0d);
                this.boostMemo = new BoostMemo(d, maxBoostDB);
                d2 = maxBoostDB;
            } else {
                d2 = boostMemo.boostDB;
            }
            d4 = Math.min(d4, -d2);
        }
        return Math.max(-24.0d, Math.min(24.0d, d4));
    }
}
