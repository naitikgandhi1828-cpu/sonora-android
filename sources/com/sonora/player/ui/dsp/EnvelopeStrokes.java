package com.sonora.player.ui.dsp;

import android.graphics.DashPathEffect;
import androidx.compose.ui.graphics.AndroidPathEffect;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.unit.Density;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class EnvelopeStrokes {
    public final float baseline;
    public final Stroke bass;
    public final float direct;
    public final float spike;
    public final Stroke tail;
    public final Stroke treble;

    public EnvelopeStrokes(Density density) {
        Intrinsics.checkNotNullParameter(density, "density");
        float f = (float) 1.5d;
        this.tail = new Stroke(density.mo59toPx0680j_4(f), 0.0f, 0, 0, null, 30);
        float f2 = 1;
        float f3 = 3;
        this.bass = new Stroke(density.mo59toPx0680j_4(f2), 0.0f, 0, 0, new AndroidPathEffect(new DashPathEffect(new float[]{density.mo59toPx0680j_4(f3), density.mo59toPx0680j_4(f3)}, 0.0f)), 14);
        float f4 = 2;
        this.treble = new Stroke(density.mo59toPx0680j_4(f2), 0.0f, 0, 0, new AndroidPathEffect(new DashPathEffect(new float[]{density.mo59toPx0680j_4(f2), density.mo59toPx0680j_4(f4)}, 0.0f)), 14);
        this.baseline = density.mo59toPx0680j_4(f2);
        this.direct = density.mo59toPx0680j_4(f4);
        this.spike = density.mo59toPx0680j_4(f);
    }
}
