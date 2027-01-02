package androidx.compose.animation.core;

import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes.dex */
public abstract class VisibilityThresholdsKt {
    public static final Object visibilityThresholdMap;

    static {
        Float valueOf = Float.valueOf(0.5f);
        TwoWayConverterImpl twoWayConverterImpl = VectorConvertersKt.IntToVector;
        Float valueOf2 = Float.valueOf(1.0f);
        visibilityThresholdMap = MapsKt__MapsKt.mapOf(new Pair(twoWayConverterImpl, valueOf2), new Pair(VectorConvertersKt.IntSizeToVector, valueOf2), new Pair(VectorConvertersKt.IntOffsetToVector, valueOf2), new Pair(VectorConvertersKt.FloatToVector, Float.valueOf(0.01f)), new Pair(VectorConvertersKt.RectToVector, valueOf), new Pair(VectorConvertersKt.SizeToVector, valueOf), new Pair(VectorConvertersKt.OffsetToVector, valueOf), new Pair(VectorConvertersKt.DpToVector, Float.valueOf(0.1f)), new Pair(VectorConvertersKt.DpOffsetToVector, Float.valueOf(0.1f)));
    }
}
