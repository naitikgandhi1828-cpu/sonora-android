package com.sonora.player.ui.visual;

import android.graphics.Paint;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.SweepGradient;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import coil.ImageLoader$Builder;
import coil.ImageLoaders;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.QueueModel$$ExternalSyntheticLambda2;
import com.sonora.player.tags.ID3TagWriter$$ExternalSyntheticLambda7;
import com.sonora.player.ui.common.ArtworkAnchor;
import com.sonora.player.ui.common.ComponentsKt;
import com.sonora.player.ui.common.SonoraThemeKt;
import com.sonora.player.ui.player.ArtworkPagerKt$$ExternalSyntheticLambda0;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public abstract class VinylDiscViewKt {
    public static final long RecordColour = ColorKt.Color$default(0.06f, 0.06f, 0.07f, 0.0f, 24);
    public static final long SpindleColour = ColorKt.Color$default(0.08f, 0.08f, 0.09f, 0.0f, 24);

    /* renamed from: VinylDisc-FU0evQE, reason: not valid java name */
    public static final void m706VinylDiscFU0evQE(AndroidImageBitmap androidImageBitmap, boolean z, long j, Modifier modifier, float f, ArtworkAnchor artworkAnchor, ComposerImpl composerImpl, int i) {
        int i2;
        boolean z2;
        Object obj;
        final float f2;
        composerImpl.startRestartGroup(-1021692854);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(androidImageBitmap) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changed(modifier) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImpl.changed(f) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImpl.changedInstance(artworkAnchor) ? 131072 : 65536;
        }
        if ((74899 & i2) == 74898 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            final float coerceIn = Collections.coerceIn(f, 0.0f, 1.0f);
            boolean z3 = false;
            boolean z4 = z && !SonoraThemeKt.rememberReduceMotion(composerImpl);
            composerImpl.startReplaceGroup(-1852610277);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj2 = Composer$Companion.Empty;
            if (rememberedValue == obj2) {
                rememberedValue = AnchoredGroupPath.mutableFloatStateOf(0.0f);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = (ParcelableSnapshotMutableFloatState) rememberedValue;
            composerImpl.end(false);
            composerImpl.startReplaceGroup(-1852608172);
            if (z4) {
                Unit unit = Unit.INSTANCE;
                composerImpl.startReplaceGroup(-1852606938);
                boolean changedInstance = composerImpl.changedInstance(artworkAnchor);
                Object rememberedValue2 = composerImpl.rememberedValue();
                if (changedInstance || rememberedValue2 == obj2) {
                    rememberedValue2 = new VinylDiscViewKt$VinylDisc$1$1(parcelableSnapshotMutableFloatState, artworkAnchor, null);
                    composerImpl.updateRememberedValue(rememberedValue2);
                }
                z3 = false;
                composerImpl.end(false);
                AnchoredGroupPath.LaunchedEffect(composerImpl, unit, (Function2) rememberedValue2);
            }
            composerImpl.end(z3);
            composerImpl.startReplaceGroup(-1852577560);
            if (artworkAnchor != null) {
                composerImpl.startReplaceGroup(-1852575861);
                boolean changedInstance2 = composerImpl.changedInstance(artworkAnchor);
                Object rememberedValue3 = composerImpl.rememberedValue();
                if (changedInstance2 || rememberedValue3 == obj2) {
                    rememberedValue3 = new QueueModel$$ExternalSyntheticLambda2(artworkAnchor, 19, parcelableSnapshotMutableFloatState);
                    composerImpl.updateRememberedValue(rememberedValue3);
                }
                z2 = false;
                composerImpl.end(false);
                AnchoredGroupPath.DisposableEffect(artworkAnchor, (Function1) rememberedValue3, composerImpl);
            } else {
                z2 = false;
            }
            Object m = ErrorCode$EnumUnboxingLocalUtility.m(-1852571086, composerImpl, z2);
            if (m == obj2) {
                m = AnimatableKt.Animatable$default(1.0f);
                composerImpl.updateRememberedValue(m);
            }
            Animatable animatable = (Animatable) m;
            composerImpl.end(z2);
            composerImpl.startReplaceGroup(-1852569234);
            boolean changedInstance3 = composerImpl.changedInstance(animatable);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (changedInstance3 || rememberedValue4 == obj2) {
                rememberedValue4 = new VinylDiscViewKt$VinylDisc$3$1(animatable, null);
                composerImpl.updateRememberedValue(rememberedValue4);
            }
            composerImpl.end(false);
            AnchoredGroupPath.LaunchedEffect(composerImpl, androidImageBitmap, (Function2) rememberedValue4);
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int i3 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, modifier);
            ComposeUiNode.Companion.getClass();
            Function0 function0 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(function0);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i3))) {
                Scale$$ExternalSyntheticOutline0.m(i3, composerImpl, i3, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            Modifier matchParentSize = boxScopeInstance.matchParentSize();
            composerImpl.startReplaceGroup(739490857);
            boolean changed = composerImpl.changed(coerceIn);
            Object rememberedValue5 = composerImpl.rememberedValue();
            if (changed || rememberedValue5 == obj2) {
                final int i4 = 0;
                rememberedValue5 = new Function1() { // from class: com.sonora.player.ui.visual.VinylDiscViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        long Color;
                        long Color2;
                        long Color3;
                        switch (i4) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                DrawScope Canvas = (DrawScope) obj3;
                                Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
                                float m293getMinDimensionimpl = Size.m293getMinDimensionimpl(Canvas.mo391getSizeNHjbRc()) / 2;
                                if (m293getMinDimensionimpl > 1.0f) {
                                    Color = ColorKt.Color(Color.m319getRedimpl(r4), Color.m318getGreenimpl(r4), Color.m316getBlueimpl(r4), coerceIn * 0.45f, Color.m317getColorSpaceimpl(Color.Black));
                                    Paint m652shadowPaintek8zF_U = ImageLoaders.m652shadowPaintek8zF_U(Canvas.mo59toPx0680j_4(22), Canvas.mo59toPx0680j_4(12), Color);
                                    if (m652shadowPaintek8zF_U != null) {
                                        AndroidCanvas_androidKt.getNativeCanvas(Canvas.getDrawContext().getCanvas()).drawCircle(Offset.m281getXimpl(Canvas.mo390getCenterF1C5BW0()), Offset.m282getYimpl(Canvas.mo390getCenterF1C5BW0()), m293getMinDimensionimpl - 1.0f, m652shadowPaintek8zF_U);
                                    }
                                }
                                return Unit.INSTANCE;
                            default:
                                DrawScope Canvas2 = (DrawScope) obj3;
                                Intrinsics.checkNotNullParameter(Canvas2, "$this$Canvas");
                                float f3 = 2;
                                float m293getMinDimensionimpl2 = Size.m293getMinDimensionimpl(Canvas2.mo391getSizeNHjbRc()) / f3;
                                if (m293getMinDimensionimpl2 > 0.0f) {
                                    float f4 = coerceIn;
                                    if (f4 > 0.0f) {
                                        float f5 = 0.66f * m293getMinDimensionimpl2;
                                        long j2 = Color.White;
                                        Color2 = ColorKt.Color(Color.m319getRedimpl(j2), Color.m318getGreenimpl(j2), Color.m316getBlueimpl(j2), f4 * 0.1f, Color.m317getColorSpaceimpl(j2));
                                        Color3 = ColorKt.Color(Color.m319getRedimpl(j2), Color.m318getGreenimpl(j2), Color.m316getBlueimpl(j2), 0.0f, Color.m317getColorSpaceimpl(j2));
                                        Pair[] pairArr = {new Pair(Float.valueOf(0.0f), new Color(Color3)), new Pair(Float.valueOf(0.08f), new Color(Color2)), new Pair(Float.valueOf(0.2f), new Color(Color3)), new Pair(Float.valueOf(0.5f), new Color(Color3)), new Pair(Float.valueOf(0.58f), new Color(Color2)), new Pair(Float.valueOf(0.7f), new Color(Color3)), new Pair(Float.valueOf(1.0f), new Color(Color3))};
                                        long mo390getCenterF1C5BW0 = Canvas2.mo390getCenterF1C5BW0();
                                        ArrayList arrayList = new ArrayList(7);
                                        for (int i5 = 0; i5 < 7; i5++) {
                                            arrayList.add(new Color(((Color) pairArr[i5].second).value));
                                        }
                                        ArrayList arrayList2 = new ArrayList(7);
                                        for (int i6 = 0; i6 < 7; i6++) {
                                            arrayList2.add(Float.valueOf(((Number) pairArr[i6].first).floatValue()));
                                        }
                                        SweepGradient sweepGradient = new SweepGradient(mo390getCenterF1C5BW0, arrayList, arrayList2);
                                        long mo390getCenterF1C5BW02 = Canvas2.mo390getCenterF1C5BW0();
                                        ImageLoader$Builder drawContext = Canvas2.getDrawContext();
                                        long m649getSizeNHjbRc = drawContext.m649getSizeNHjbRc();
                                        drawContext.getCanvas().save();
                                        try {
                                            ((DrawResult) drawContext.applicationContext).m249rotateUv8p0NA(-90.0f, mo390getCenterF1C5BW02);
                                            DrawScope.m378drawCircleV9BoPsw$default(Canvas2, sweepGradient, (m293getMinDimensionimpl2 + f5) / f3, Canvas2.mo390getCenterF1C5BW0(), new Stroke(m293getMinDimensionimpl2 - f5, 0.0f, 0, 0, null, 30), 104);
                                        } finally {
                                            Scale$$ExternalSyntheticOutline0.m(drawContext, m649getSizeNHjbRc);
                                        }
                                    }
                                }
                                return Unit.INSTANCE;
                        }
                    }
                };
                composerImpl.updateRememberedValue(rememberedValue5);
            }
            composerImpl.end(false);
            ImageKt.Canvas(matchParentSize, (Function1) rememberedValue5, composerImpl, 0);
            Modifier matchParentSize2 = boxScopeInstance.matchParentSize();
            composerImpl.startReplaceGroup(739504345);
            boolean changed2 = composerImpl.changed(coerceIn);
            Object rememberedValue6 = composerImpl.rememberedValue();
            if (changed2 || rememberedValue6 == obj2) {
                rememberedValue6 = new ArtworkPagerKt$$ExternalSyntheticLambda0(parcelableSnapshotMutableFloatState, coerceIn);
                composerImpl.updateRememberedValue(rememberedValue6);
            }
            composerImpl.end(false);
            Modifier graphicsLayer = ColorKt.graphicsLayer(matchParentSize2, (Function1) rememberedValue6);
            composerImpl.startReplaceGroup(739512225);
            boolean changedInstance4 = ((i2 & 896) == 256) | composerImpl.changedInstance(artworkAnchor) | composerImpl.changedInstance(androidImageBitmap) | composerImpl.changedInstance(animatable);
            Object rememberedValue7 = composerImpl.rememberedValue();
            if (changedInstance4 || rememberedValue7 == obj2) {
                obj = obj2;
                f2 = coerceIn;
                Object iD3TagWriter$$ExternalSyntheticLambda7 = new ID3TagWriter$$ExternalSyntheticLambda7(2, j, artworkAnchor, androidImageBitmap, animatable);
                composerImpl.updateRememberedValue(iD3TagWriter$$ExternalSyntheticLambda7);
                rememberedValue7 = iD3TagWriter$$ExternalSyntheticLambda7;
            } else {
                obj = obj2;
                f2 = coerceIn;
            }
            composerImpl.end(false);
            ImageKt.Canvas(graphicsLayer, (Function1) rememberedValue7, composerImpl, 0);
            Modifier matchParentSize3 = boxScopeInstance.matchParentSize();
            composerImpl.startReplaceGroup(739594273);
            boolean changed3 = composerImpl.changed(f2);
            Object rememberedValue8 = composerImpl.rememberedValue();
            if (changed3 || rememberedValue8 == obj) {
                final int i5 = 1;
                rememberedValue8 = new Function1() { // from class: com.sonora.player.ui.visual.VinylDiscViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        long Color;
                        long Color2;
                        long Color3;
                        switch (i5) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                DrawScope Canvas = (DrawScope) obj3;
                                Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
                                float m293getMinDimensionimpl = Size.m293getMinDimensionimpl(Canvas.mo391getSizeNHjbRc()) / 2;
                                if (m293getMinDimensionimpl > 1.0f) {
                                    Color = ColorKt.Color(Color.m319getRedimpl(r4), Color.m318getGreenimpl(r4), Color.m316getBlueimpl(r4), f2 * 0.45f, Color.m317getColorSpaceimpl(Color.Black));
                                    Paint m652shadowPaintek8zF_U = ImageLoaders.m652shadowPaintek8zF_U(Canvas.mo59toPx0680j_4(22), Canvas.mo59toPx0680j_4(12), Color);
                                    if (m652shadowPaintek8zF_U != null) {
                                        AndroidCanvas_androidKt.getNativeCanvas(Canvas.getDrawContext().getCanvas()).drawCircle(Offset.m281getXimpl(Canvas.mo390getCenterF1C5BW0()), Offset.m282getYimpl(Canvas.mo390getCenterF1C5BW0()), m293getMinDimensionimpl - 1.0f, m652shadowPaintek8zF_U);
                                    }
                                }
                                return Unit.INSTANCE;
                            default:
                                DrawScope Canvas2 = (DrawScope) obj3;
                                Intrinsics.checkNotNullParameter(Canvas2, "$this$Canvas");
                                float f3 = 2;
                                float m293getMinDimensionimpl2 = Size.m293getMinDimensionimpl(Canvas2.mo391getSizeNHjbRc()) / f3;
                                if (m293getMinDimensionimpl2 > 0.0f) {
                                    float f4 = f2;
                                    if (f4 > 0.0f) {
                                        float f5 = 0.66f * m293getMinDimensionimpl2;
                                        long j2 = Color.White;
                                        Color2 = ColorKt.Color(Color.m319getRedimpl(j2), Color.m318getGreenimpl(j2), Color.m316getBlueimpl(j2), f4 * 0.1f, Color.m317getColorSpaceimpl(j2));
                                        Color3 = ColorKt.Color(Color.m319getRedimpl(j2), Color.m318getGreenimpl(j2), Color.m316getBlueimpl(j2), 0.0f, Color.m317getColorSpaceimpl(j2));
                                        Pair[] pairArr = {new Pair(Float.valueOf(0.0f), new Color(Color3)), new Pair(Float.valueOf(0.08f), new Color(Color2)), new Pair(Float.valueOf(0.2f), new Color(Color3)), new Pair(Float.valueOf(0.5f), new Color(Color3)), new Pair(Float.valueOf(0.58f), new Color(Color2)), new Pair(Float.valueOf(0.7f), new Color(Color3)), new Pair(Float.valueOf(1.0f), new Color(Color3))};
                                        long mo390getCenterF1C5BW0 = Canvas2.mo390getCenterF1C5BW0();
                                        ArrayList arrayList = new ArrayList(7);
                                        for (int i52 = 0; i52 < 7; i52++) {
                                            arrayList.add(new Color(((Color) pairArr[i52].second).value));
                                        }
                                        ArrayList arrayList2 = new ArrayList(7);
                                        for (int i6 = 0; i6 < 7; i6++) {
                                            arrayList2.add(Float.valueOf(((Number) pairArr[i6].first).floatValue()));
                                        }
                                        SweepGradient sweepGradient = new SweepGradient(mo390getCenterF1C5BW0, arrayList, arrayList2);
                                        long mo390getCenterF1C5BW02 = Canvas2.mo390getCenterF1C5BW0();
                                        ImageLoader$Builder drawContext = Canvas2.getDrawContext();
                                        long m649getSizeNHjbRc = drawContext.m649getSizeNHjbRc();
                                        drawContext.getCanvas().save();
                                        try {
                                            ((DrawResult) drawContext.applicationContext).m249rotateUv8p0NA(-90.0f, mo390getCenterF1C5BW02);
                                            DrawScope.m378drawCircleV9BoPsw$default(Canvas2, sweepGradient, (m293getMinDimensionimpl2 + f5) / f3, Canvas2.mo390getCenterF1C5BW0(), new Stroke(m293getMinDimensionimpl2 - f5, 0.0f, 0, 0, null, 30), 104);
                                        } finally {
                                            Scale$$ExternalSyntheticOutline0.m(drawContext, m649getSizeNHjbRc);
                                        }
                                    }
                                }
                                return Unit.INSTANCE;
                        }
                    }
                };
                composerImpl.updateRememberedValue(rememberedValue8);
            }
            composerImpl.end(false);
            ImageKt.Canvas(matchParentSize3, (Function1) rememberedValue8, composerImpl, 0);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new VinylDiscViewKt$$ExternalSyntheticLambda0(androidImageBitmap, z, j, modifier, f, artworkAnchor, i, 1);
        }
    }

    /* renamed from: VinylDiscView-FU0evQE, reason: not valid java name */
    public static final void m707VinylDiscViewFU0evQE(String str, boolean z, long j, Modifier modifier, float f, ArtworkAnchor artworkAnchor, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-1570919150);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changed(modifier) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImpl.changed(f) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImpl.changedInstance(artworkAnchor) ? 131072 : 65536;
        }
        if ((74899 & i2) == 74898 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            m706VinylDiscFU0evQE(ComponentsKt.rememberArtwork(str, false, composerImpl, (i2 & 14) | 48), z, j, modifier, f, artworkAnchor, composerImpl, i2 & 524272);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new VinylDiscViewKt$$ExternalSyntheticLambda0(str, z, j, modifier, f, artworkAnchor, i, 0);
        }
    }
}
