package com.sonora.player.ui.dsp;

import androidx.collection.internal.Lock;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.CacheDrawScope$onDrawBehind$1;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.LinearGradient;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextMeasurer;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.media3.extractor.ts.TsUtil;
import androidx.tracing.Trace;
import coil.ImageLoaders;
import coil.util.Collections;
import coil.util.Contexts;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.App;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.settings.StudioReverbPreset;
import com.sonora.player.tags.ID3TagWriter$$ExternalSyntheticLambda8;
import com.sonora.player.ui.browse.RootViewKt$$ExternalSyntheticLambda16;
import com.sonora.player.ui.common.ComponentsKt;
import com.sonora.player.ui.common.ControlsKt$ThemedSlider$1$4;
import com.sonora.player.ui.common.DialogsKt$ThemedAlert$2;
import com.sonora.player.ui.common.SonoraThemeKt;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.player.BackdropKt$ArtBackdrop$2;
import com.sonora.player.ui.tags.TagsEntryKt$$ExternalSyntheticLambda0;
import java.util.Locale;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedDoubleRange;
import kotlin.reflect.KProperty;
import kotlin.time.DurationKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public abstract class StudioReverbViewKt {
    public static final StudioReverbPreset defaults;

    static {
        StudioReverbPreset studioReverbPreset = StudioReverbPreset.chamber;
        defaults = StudioReverbPreset.chamber;
    }

    public static final void CharacterSection(AppSettings appSettings, boolean z, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-482641372);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerImpl.changed(appSettings) : composerImpl.changedInstance(appSettings) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(z) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            StudioSection("Character", ThreadMap_jvmKt.rememberComposableLambda(1541657463, new ControlsKt$ThemedSlider$1$4(1, appSettings, z), composerImpl), composerImpl, 54);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DSPHomeViewKt$$ExternalSyntheticLambda9(appSettings, z, i, 2);
        }
    }

    public static final void LogSlider(final String str, final double d, final Function1 function1, final double d2, final double d3, final boolean z, final Function1 function12, final Function0 function0, ComposerImpl composerImpl, final int i) {
        int i2;
        int i3;
        int i4;
        double d4;
        NeverEqualPolicy neverEqualPolicy;
        int i5;
        int i6;
        boolean z2;
        composerImpl.startRestartGroup(266319049);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(d) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changedInstance(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changed(d2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImpl.changed(d3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImpl.changed(z) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerImpl.changedInstance(function12) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= composerImpl.changedInstance(function0) ? 8388608 : 4194304;
        }
        if ((i2 & 4793491) == 4793490 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            double min = (d <= 0.0d || d2 <= 0.0d || d3 <= d2) ? 0.0d : Math.min(1.0d, Math.max(0.0d, Math.log(d / d2) / Math.log(d3 / d2)));
            composerImpl.startReplaceGroup(373720393);
            int i7 = i2 & 7168;
            int i8 = i2 & 57344;
            boolean z3 = ((i2 & 896) == 256) | (i7 == 2048) | (i8 == 16384);
            Object rememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy2 = Composer$Companion.Empty;
            if (z3 || rememberedValue == neverEqualPolicy2) {
                final int i9 = 0;
                i3 = i2;
                i4 = i7;
                d4 = 0.0d;
                neverEqualPolicy = neverEqualPolicy2;
                i5 = i8;
                i6 = 1048576;
                z2 = false;
                Function1 function13 = new Function1() { // from class: com.sonora.player.ui.dsp.StudioReverbViewKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Double d5 = (Double) obj;
                        switch (i9) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                double min2 = Math.min(1.0d, Math.max(0.0d, d5.doubleValue()));
                                double d6 = d3;
                                double d7 = d2;
                                function1.invoke(Double.valueOf(Math.pow(d6 / d7, min2) * d7));
                                return Unit.INSTANCE;
                            default:
                                double min3 = Math.min(1.0d, Math.max(0.0d, d5.doubleValue()));
                                double d8 = d3;
                                double d9 = d2;
                                return (String) function1.invoke(Double.valueOf(Math.pow(d8 / d9, min3) * d9));
                        }
                    }
                };
                composerImpl.updateRememberedValue(function13);
                rememberedValue = function13;
            } else {
                i3 = i2;
                i4 = i7;
                neverEqualPolicy = neverEqualPolicy2;
                i5 = i8;
                i6 = 1048576;
                d4 = 0.0d;
                z2 = false;
            }
            Function1 function14 = (Function1) rememberedValue;
            composerImpl.end(z2);
            ClosedDoubleRange closedDoubleRange = new ClosedDoubleRange(d4, 1.0d);
            composerImpl.startReplaceGroup(373725282);
            boolean z4 = (i4 == 2048 ? true : z2) | ((i3 & 3670016) == i6 ? true : z2) | (i5 != 16384 ? z2 : true);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (z4 || rememberedValue2 == neverEqualPolicy) {
                final int i10 = 1;
                Function1 function15 = new Function1() { // from class: com.sonora.player.ui.dsp.StudioReverbViewKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Double d5 = (Double) obj;
                        switch (i10) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                double min2 = Math.min(1.0d, Math.max(0.0d, d5.doubleValue()));
                                double d6 = d3;
                                double d7 = d2;
                                function12.invoke(Double.valueOf(Math.pow(d6 / d7, min2) * d7));
                                return Unit.INSTANCE;
                            default:
                                double min3 = Math.min(1.0d, Math.max(0.0d, d5.doubleValue()));
                                double d8 = d3;
                                double d9 = d2;
                                return (String) function12.invoke(Double.valueOf(Math.pow(d8 / d9, min3) * d9));
                        }
                    }
                };
                composerImpl.updateRememberedValue(function15);
                rememberedValue2 = function15;
            }
            Function1 function16 = (Function1) rememberedValue2;
            composerImpl.end(z2);
            int i11 = i3 << 3;
            ComponentsKt.LabeledSlider(str, min, function14, closedDoubleRange, null, 0.0d, z, function16, function0, composerImpl, (i3 & 14) | (i11 & 3670016) | (i11 & 234881024), 48);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.dsp.StudioReverbViewKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    String str2 = str;
                    Function1 function17 = function12;
                    Function0 function02 = function0;
                    StudioReverbViewKt.LogSlider(str2, d, function1, d2, d3, z, function17, function02, (ComposerImpl) obj, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* renamed from: ReverbEnvelopeView-v-nKSRU, reason: not valid java name */
    public static final void m705ReverbEnvelopeViewvnKSRU(final double d, final double d2, final double d3, final double d4, final double d5, final long j, final long j2, final long j3, final Modifier modifier, ComposerImpl composerImpl, final int i) {
        int i2;
        int i3;
        NeverEqualPolicy neverEqualPolicy;
        ComposerImpl composerImpl2;
        composerImpl.startRestartGroup(-820305652);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(d) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(d2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(d3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changed(d4) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImpl.changed(d5) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImpl.changed(j) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerImpl.changed(j2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerImpl.changed(j3) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= composerImpl.changed(modifier) ? 67108864 : 33554432;
        }
        int i4 = i2;
        if ((38347923 & i4) == 38347922 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            composerImpl.startReplaceGroup(1811438277);
            boolean z = ((i4 & 14) == 4) | ((i4 & 112) == 32) | ((i4 & 896) == 256) | ((i4 & 7168) == 2048) | ((57344 & i4) == 16384);
            Object rememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy2 = Composer$Companion.Empty;
            if (z || rememberedValue == neverEqualPolicy2) {
                i3 = i4;
                ComposerImpl composerImpl3 = composerImpl;
                neverEqualPolicy = neverEqualPolicy2;
                ReverbEnvelopeMath reverbEnvelopeMath = new ReverbEnvelopeMath(d, d2, d3, d4, d5);
                composerImpl3.updateRememberedValue(reverbEnvelopeMath);
                rememberedValue = reverbEnvelopeMath;
                composerImpl2 = composerImpl3;
            } else {
                composerImpl2 = composerImpl;
                i3 = i4;
                neverEqualPolicy = neverEqualPolicy2;
            }
            final ReverbEnvelopeMath reverbEnvelopeMath2 = (ReverbEnvelopeMath) rememberedValue;
            composerImpl2.end(false);
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = CompositionLocalsKt.LocalDensity;
            Density density = (Density) composerImpl2.consume(staticProvidableCompositionLocal);
            composerImpl2.startReplaceGroup(1811444612);
            boolean changed = composerImpl2.changed(density);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changed || rememberedValue2 == neverEqualPolicy) {
                rememberedValue2 = new EnvelopeStrokes(density);
                composerImpl2.updateRememberedValue(rememberedValue2);
            }
            final EnvelopeStrokes envelopeStrokes = (EnvelopeStrokes) rememberedValue2;
            Object m = ErrorCode$EnumUnboxingLocalUtility.m(1811446737, composerImpl2, false);
            Object obj = m;
            if (m == neverEqualPolicy) {
                EnvelopeFill envelopeFill = new EnvelopeFill();
                envelopeFill.color = Color.Unspecified;
                envelopeFill.top = Float.NaN;
                envelopeFill.bottom = Float.NaN;
                composerImpl2.updateRememberedValue(envelopeFill);
                obj = envelopeFill;
            }
            final EnvelopeFill envelopeFill2 = (EnvelopeFill) obj;
            Object m2 = ErrorCode$EnumUnboxingLocalUtility.m(1811448105, composerImpl2, false);
            if (m2 == neverEqualPolicy) {
                m2 = ColorKt.Path();
                composerImpl2.updateRememberedValue(m2);
            }
            final Path path = (Path) m2;
            Object m3 = ErrorCode$EnumUnboxingLocalUtility.m(1811449225, composerImpl2, false);
            if (m3 == neverEqualPolicy) {
                m3 = ColorKt.Path();
                composerImpl2.updateRememberedValue(m3);
            }
            final Path path2 = (Path) m3;
            Object m4 = ErrorCode$EnumUnboxingLocalUtility.m(1811450473, composerImpl2, false);
            if (m4 == neverEqualPolicy) {
                m4 = ColorKt.Path();
                composerImpl2.updateRememberedValue(m4);
            }
            final Path path3 = (Path) m4;
            Object m5 = ErrorCode$EnumUnboxingLocalUtility.m(1811451785, composerImpl2, false);
            if (m5 == neverEqualPolicy) {
                m5 = ColorKt.Path();
                composerImpl2.updateRememberedValue(m5);
            }
            final Path path4 = (Path) m5;
            composerImpl2.end(false);
            FontFamily.Resolver resolver = (FontFamily.Resolver) composerImpl2.consume(CompositionLocalsKt.LocalFontFamilyResolver);
            Density density2 = (Density) composerImpl2.consume(staticProvidableCompositionLocal);
            LayoutDirection layoutDirection = (LayoutDirection) composerImpl2.consume(CompositionLocalsKt.LocalLayoutDirection);
            boolean changed2 = composerImpl2.changed(resolver) | composerImpl2.changed(density2) | composerImpl2.changed(layoutDirection) | composerImpl2.changed(8);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changed2 || rememberedValue3 == neverEqualPolicy) {
                rememberedValue3 = new TextMeasurer(resolver, density2, layoutDirection, 8);
                composerImpl2.updateRememberedValue(rememberedValue3);
            }
            TextMeasurer textMeasurer = (TextMeasurer) rememberedValue3;
            TextStyle m530copyp1EtxEg$default = TextStyle.m530copyp1EtxEg$default(ImageLoaders.system(9, FontWeight.Medium, false, composerImpl2, 4), j2, 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
            composerImpl2.startReplaceGroup(1811459933);
            boolean changed3 = composerImpl2.changed(textMeasurer) | composerImpl2.changed(m530copyp1EtxEg$default);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (changed3 || rememberedValue4 == neverEqualPolicy) {
                rememberedValue4 = TextMeasurer.m519measurewNUYSr0$default(textMeasurer, "Bass", m530copyp1EtxEg$default);
                composerImpl2.updateRememberedValue(rememberedValue4);
            }
            final TextLayoutResult textLayoutResult = (TextLayoutResult) rememberedValue4;
            composerImpl2.end(false);
            composerImpl2.startReplaceGroup(1811462943);
            boolean changed4 = composerImpl2.changed(textMeasurer) | composerImpl2.changed(m530copyp1EtxEg$default);
            Object rememberedValue5 = composerImpl.rememberedValue();
            if (changed4 || rememberedValue5 == neverEqualPolicy) {
                rememberedValue5 = TextMeasurer.m519measurewNUYSr0$default(textMeasurer, "Treble", m530copyp1EtxEg$default);
                composerImpl2.updateRememberedValue(rememberedValue5);
            }
            final TextLayoutResult textLayoutResult2 = (TextLayoutResult) rememberedValue5;
            composerImpl2.end(false);
            composerImpl2.startReplaceGroup(1811465946);
            boolean changed5 = composerImpl2.changed(textMeasurer) | composerImpl2.changed(m530copyp1EtxEg$default);
            Object rememberedValue6 = composerImpl.rememberedValue();
            if (changed5 || rememberedValue6 == neverEqualPolicy) {
                rememberedValue6 = TextMeasurer.m519measurewNUYSr0$default(textMeasurer, "0", m530copyp1EtxEg$default);
                composerImpl2.updateRememberedValue(rememberedValue6);
            }
            final TextLayoutResult textLayoutResult3 = (TextLayoutResult) rememberedValue6;
            composerImpl2.end(false);
            DspFormat dspFormat = DspFormat.INSTANCE;
            String seconds = dspFormat.seconds(reverbEnvelopeMath2.tMax);
            composerImpl2.startReplaceGroup(1811470279);
            boolean changed6 = composerImpl2.changed(textMeasurer) | composerImpl2.changed(m530copyp1EtxEg$default) | composerImpl2.changed(seconds);
            Object rememberedValue7 = composerImpl.rememberedValue();
            if (changed6 || rememberedValue7 == neverEqualPolicy) {
                rememberedValue7 = TextMeasurer.m519measurewNUYSr0$default(textMeasurer, seconds, m530copyp1EtxEg$default);
                composerImpl2.updateRememberedValue(rememberedValue7);
            }
            final TextLayoutResult textLayoutResult4 = (TextLayoutResult) rememberedValue7;
            composerImpl2.end(false);
            String str = "RT60 " + dspFormat.seconds(reverbEnvelopeMath2.rt60);
            composerImpl2.startReplaceGroup(1811475401);
            boolean changed7 = composerImpl2.changed(textMeasurer) | composerImpl2.changed(m530copyp1EtxEg$default) | composerImpl2.changed(str);
            Object rememberedValue8 = composerImpl.rememberedValue();
            if (changed7 || rememberedValue8 == neverEqualPolicy) {
                rememberedValue8 = TextMeasurer.m519measurewNUYSr0$default(textMeasurer, str, m530copyp1EtxEg$default);
                composerImpl2.updateRememberedValue(rememberedValue8);
            }
            final TextLayoutResult textLayoutResult5 = (TextLayoutResult) rememberedValue8;
            composerImpl2.end(false);
            String milliseconds = dspFormat.milliseconds(d);
            composerImpl2.startReplaceGroup(1811480391);
            boolean changed8 = composerImpl2.changed(textMeasurer) | composerImpl2.changed(m530copyp1EtxEg$default) | composerImpl2.changed(milliseconds);
            Object rememberedValue9 = composerImpl.rememberedValue();
            if (changed8 || rememberedValue9 == neverEqualPolicy) {
                rememberedValue9 = TextMeasurer.m519measurewNUYSr0$default(textMeasurer, milliseconds, m530copyp1EtxEg$default);
                composerImpl2.updateRememberedValue(rememberedValue9);
            }
            final TextLayoutResult textLayoutResult6 = (TextLayoutResult) rememberedValue9;
            composerImpl2.end(false);
            String m$1 = ErrorCode$EnumUnboxingLocalUtility.m$1(dspFormat.seconds(d2), " decay");
            final long m6 = Scale$$ExternalSyntheticOutline0.m(0.35f, j2, j2);
            final long m7 = Scale$$ExternalSyntheticOutline0.m(0.8f, j2, j2);
            final long m8 = Scale$$ExternalSyntheticOutline0.m(0.75f, j2, j2);
            final long m9 = Scale$$ExternalSyntheticOutline0.m(0.9f, j, j);
            Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(modifier, j3, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(10));
            composerImpl2.startReplaceGroup(1811497169);
            boolean changed9 = composerImpl2.changed(m$1);
            Object rememberedValue10 = composerImpl.rememberedValue();
            if (changed9 || rememberedValue10 == neverEqualPolicy) {
                rememberedValue10 = new ID3TagWriter$$ExternalSyntheticLambda8(m$1, 3);
                composerImpl2.updateRememberedValue(rememberedValue10);
            }
            composerImpl2.end(false);
            Modifier semantics = SemanticsModifierKt.semantics(m34backgroundbw27NRU, false, (Function1) rememberedValue10);
            composerImpl2.startReplaceGroup(1811506067);
            boolean changed10 = composerImpl2.changed(reverbEnvelopeMath2) | composerImpl2.changedInstance(path) | composerImpl2.changedInstance(path2) | composerImpl2.changedInstance(envelopeFill2) | ((i3 & 458752) == 131072) | composerImpl2.changedInstance(path3) | composerImpl2.changedInstance(path4) | composerImpl2.changedInstance(textLayoutResult6) | composerImpl2.changedInstance(textLayoutResult) | composerImpl2.changedInstance(textLayoutResult2) | composerImpl2.changedInstance(textLayoutResult3) | composerImpl2.changedInstance(textLayoutResult4) | composerImpl2.changedInstance(textLayoutResult5) | composerImpl2.changed(m6) | composerImpl2.changedInstance(envelopeStrokes) | composerImpl2.changed(m7) | composerImpl2.changed(m8) | composerImpl2.changed(m9);
            Object rememberedValue11 = composerImpl.rememberedValue();
            if (changed10 || rememberedValue11 == neverEqualPolicy) {
                rememberedValue11 = new Function1() { // from class: com.sonora.player.ui.dsp.StudioReverbViewKt$$ExternalSyntheticLambda3
                    /* JADX WARN: Code restructure failed: missing block: B:8:0x00be, code lost:
                    
                        if (r12 == r5.bottom) goto L10;
                     */
                    @Override // kotlin.jvm.functions.Function1
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object invoke(Object obj2) {
                        float f;
                        CacheDrawScope drawWithCache = (CacheDrawScope) obj2;
                        Intrinsics.checkNotNullParameter(drawWithCache, "$this$drawWithCache");
                        float f2 = 8;
                        final float density3 = drawWithCache.getDensity() * f2;
                        float density4 = drawWithCache.getDensity() * f2;
                        float f3 = 16;
                        float density5 = drawWithCache.getDensity() * f3;
                        float density6 = drawWithCache.getDensity() * f3;
                        final float max = Math.max(1.0f, (Size.m294getWidthimpl(drawWithCache.cacheParams.mo244getSizeNHjbRc()) - density3) - density4);
                        final float max2 = Math.max(1.0f, (Size.m292getHeightimpl(drawWithCache.cacheParams.mo244getSizeNHjbRc()) - density5) - density6);
                        final float f4 = density5 + max2;
                        final ReverbEnvelopeMath reverbEnvelopeMath3 = ReverbEnvelopeMath.this;
                        double d6 = reverbEnvelopeMath3.rt60;
                        double d7 = reverbEnvelopeMath3.pre;
                        final double d8 = reverbEnvelopeMath3.tMax;
                        final Path path5 = path;
                        StudioReverbViewKt.ReverbEnvelopeView_v_nKSRU$lambda$38$lambda$37$trace(d7, f4, reverbEnvelopeMath3, density3, d8, max, max2, path5, d6);
                        Path path6 = path2;
                        StudioReverbViewKt.ReverbEnvelopeView_v_nKSRU$lambda$38$lambda$37$trace(d7, f4, reverbEnvelopeMath3, density3, d8, max, max2, path6, reverbEnvelopeMath3.rt60);
                        final AndroidPath androidPath = (AndroidPath) path6;
                        androidPath.lineTo(StudioReverbViewKt.ReverbEnvelopeView_v_nKSRU$lambda$38$lambda$37$xPos(density3, d8, max, d8), f4);
                        androidPath.internalPath.close();
                        EnvelopeFill envelopeFill3 = envelopeFill2;
                        LinearGradient linearGradient = envelopeFill3.brush;
                        final long j4 = j;
                        if (linearGradient == null || !Color.m314equalsimpl0(j4, envelopeFill3.color)) {
                            f = density5;
                        } else {
                            f = density5;
                            if (f == envelopeFill3.top) {
                            }
                        }
                        linearGradient = Lock.m9verticalGradient8A3gB4$default(CollectionsKt__CollectionsKt.listOf((Object[]) new Color[]{new Color(Scale$$ExternalSyntheticOutline0.m(0.35f, j4, j4)), new Color(Scale$$ExternalSyntheticOutline0.m(0.04f, j4, j4))}), f, f4, 8);
                        envelopeFill3.color = j4;
                        envelopeFill3.top = f;
                        envelopeFill3.bottom = f4;
                        envelopeFill3.brush = linearGradient;
                        final LinearGradient linearGradient2 = linearGradient;
                        final Path path7 = path3;
                        StudioReverbViewKt.ReverbEnvelopeView_v_nKSRU$lambda$38$lambda$37$trace(d7, f4, reverbEnvelopeMath3, density3, d8, max, max2, path7, reverbEnvelopeMath3.bassRT);
                        final Path path8 = path4;
                        StudioReverbViewKt.ReverbEnvelopeView_v_nKSRU$lambda$38$lambda$37$trace(d7, f4, reverbEnvelopeMath3, density3, d8, max, max2, path8, reverbEnvelopeMath3.trebleRT);
                        float ReverbEnvelopeView_v_nKSRU$lambda$38$lambda$37$xPos = StudioReverbViewKt.ReverbEnvelopeView_v_nKSRU$lambda$38$lambda$37$xPos(density3, d8, max, d7) - StudioReverbViewKt.ReverbEnvelopeView_v_nKSRU$lambda$38$lambda$37$xPos(density3, d8, max, 0.0d);
                        final boolean z2 = ReverbEnvelopeView_v_nKSRU$lambda$38$lambda$37$xPos > drawWithCache.getDensity() * ((float) 44);
                        float f5 = 2;
                        float ReverbEnvelopeView_v_nKSRU$lambda$38$lambda$37$xPos2 = (ReverbEnvelopeView_v_nKSRU$lambda$38$lambda$37$xPos / f5) + StudioReverbViewKt.ReverbEnvelopeView_v_nKSRU$lambda$38$lambda$37$xPos(density3, d8, max, 0.0d);
                        float density7 = drawWithCache.getDensity();
                        final TextLayoutResult textLayoutResult7 = textLayoutResult6;
                        final long labelOffset = StudioReverbViewKt.labelOffset(textLayoutResult7, ReverbEnvelopeView_v_nKSRU$lambda$38$lambda$37$xPos2, f4 - (density7 * 4), 0.5f, 1.0f);
                        double d9 = reverbEnvelopeMath3.bassRT;
                        double markTime = reverbEnvelopeMath3.markTime(d9);
                        float f6 = 3;
                        float density8 = (drawWithCache.getDensity() * f6) + StudioReverbViewKt.ReverbEnvelopeView_v_nKSRU$lambda$38$lambda$37$xPos(density3, d8, max, markTime);
                        float ReverbEnvelopeView_v_nKSRU$lambda$38$lambda$37$yPos = StudioReverbViewKt.ReverbEnvelopeView_v_nKSRU$lambda$38$lambda$37$yPos(reverbEnvelopeMath3.envelope(markTime, d9), f4, max2) - (drawWithCache.getDensity() * f5);
                        final TextLayoutResult textLayoutResult8 = textLayoutResult;
                        final long labelOffset2 = StudioReverbViewKt.labelOffset(textLayoutResult8, density8, ReverbEnvelopeView_v_nKSRU$lambda$38$lambda$37$yPos, 0.0f, 1.0f);
                        double d10 = reverbEnvelopeMath3.trebleRT;
                        double markTime2 = reverbEnvelopeMath3.markTime(d10);
                        float density9 = (drawWithCache.getDensity() * f6) + StudioReverbViewKt.ReverbEnvelopeView_v_nKSRU$lambda$38$lambda$37$xPos(density3, d8, max, markTime2);
                        float density10 = (drawWithCache.getDensity() * f6) + StudioReverbViewKt.ReverbEnvelopeView_v_nKSRU$lambda$38$lambda$37$yPos(reverbEnvelopeMath3.envelope(markTime2, d10), f4, max2);
                        final TextLayoutResult textLayoutResult9 = textLayoutResult2;
                        final long labelOffset3 = StudioReverbViewKt.labelOffset(textLayoutResult9, density9, density10, 0.0f, 0.0f);
                        float density11 = (drawWithCache.getDensity() * f6) + f4;
                        final TextLayoutResult textLayoutResult10 = textLayoutResult3;
                        final long labelOffset4 = StudioReverbViewKt.labelOffset(textLayoutResult10, density3, density11, 0.0f, 0.0f);
                        float f7 = density3 + max;
                        float density12 = (drawWithCache.getDensity() * f6) + f4;
                        final TextLayoutResult textLayoutResult11 = textLayoutResult4;
                        final long labelOffset5 = StudioReverbViewKt.labelOffset(textLayoutResult11, f7, density12, 1.0f, 0.0f);
                        float density13 = drawWithCache.getDensity() * f6;
                        final TextLayoutResult textLayoutResult12 = textLayoutResult5;
                        final long labelOffset6 = StudioReverbViewKt.labelOffset(textLayoutResult12, f7, density13, 1.0f, 0.0f);
                        final float density14 = (drawWithCache.getDensity() * 1) + density3;
                        final float ReverbEnvelopeView_v_nKSRU$lambda$38$lambda$37$yPos2 = StudioReverbViewKt.ReverbEnvelopeView_v_nKSRU$lambda$38$lambda$37$yPos(1.0d, f4, max2);
                        boolean z3 = reverbEnvelopeMath3.early > 0.01d;
                        final long j5 = m8;
                        final long j6 = m9;
                        final long j7 = m6;
                        final EnvelopeStrokes envelopeStrokes2 = envelopeStrokes;
                        final long j8 = m7;
                        final boolean z4 = z3;
                        return drawWithCache.onDrawWithContent(new CacheDrawScope$onDrawBehind$1(0, new Function1() { // from class: com.sonora.player.ui.dsp.StudioReverbViewKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                DrawScope onDrawBehind = (DrawScope) obj3;
                                Intrinsics.checkNotNullParameter(onDrawBehind, "$this$onDrawBehind");
                                float f8 = density3;
                                float f9 = f4;
                                long Offset = TsUtil.Offset(f8, f9);
                                float f10 = max;
                                long Offset2 = TsUtil.Offset(f8 + f10, f9);
                                EnvelopeStrokes envelopeStrokes3 = envelopeStrokes2;
                                onDrawBehind.mo370drawLineNGM6Ib0(j7, Offset, Offset2, envelopeStrokes3.baseline, 0, null, 1.0f, null, 3);
                                float f11 = density14;
                                onDrawBehind.mo370drawLineNGM6Ib0(j8, TsUtil.Offset(f11, f9), TsUtil.Offset(f11, ReverbEnvelopeView_v_nKSRU$lambda$38$lambda$37$yPos2), envelopeStrokes3.direct, 0, null, 1.0f, null, 3);
                                if (z2) {
                                    Trace.m641drawTextd8rzKo$default(onDrawBehind, textLayoutResult7, labelOffset);
                                }
                                DrawScope.m383drawPathGBMwjPU$default(onDrawBehind, androidPath, linearGradient2, 0.0f, null, 60);
                                DrawScope.m384drawPathLG529CI$default(onDrawBehind, path5, j4, 0.0f, envelopeStrokes3.tail, 52);
                                Stroke stroke = envelopeStrokes3.bass;
                                Path path9 = path7;
                                long j9 = j5;
                                DrawScope.m384drawPathLG529CI$default(onDrawBehind, path9, j9, 0.0f, stroke, 52);
                                DrawScope.m384drawPathLG529CI$default(onDrawBehind, path8, j9, 0.0f, envelopeStrokes3.treble, 52);
                                if (z4) {
                                    for (int i5 = 0; i5 < 6; i5++) {
                                        ReverbEnvelopeMath reverbEnvelopeMath4 = reverbEnvelopeMath3;
                                        float ReverbEnvelopeView_v_nKSRU$lambda$38$lambda$37$xPos3 = StudioReverbViewKt.ReverbEnvelopeView_v_nKSRU$lambda$38$lambda$37$xPos(f8, d8, f10, Math.min(reverbEnvelopeMath4.tMax, (((i5 + 0.5d) * reverbEnvelopeMath4.earlySpan) / 6) + reverbEnvelopeMath4.pre));
                                        onDrawBehind.mo370drawLineNGM6Ib0(j6, TsUtil.Offset(ReverbEnvelopeView_v_nKSRU$lambda$38$lambda$37$xPos3, f9), TsUtil.Offset(ReverbEnvelopeView_v_nKSRU$lambda$38$lambda$37$xPos3, StudioReverbViewKt.ReverbEnvelopeView_v_nKSRU$lambda$38$lambda$37$yPos(Math.min(1.0d, reverbEnvelopeMath4.early) * 0.95d * ReverbEnvelopeMath.earlyPattern[i5], f9, max2)), envelopeStrokes3.spike, 0, null, 1.0f, null, 3);
                                    }
                                }
                                Trace.m641drawTextd8rzKo$default(onDrawBehind, textLayoutResult8, labelOffset2);
                                Trace.m641drawTextd8rzKo$default(onDrawBehind, textLayoutResult9, labelOffset3);
                                Trace.m641drawTextd8rzKo$default(onDrawBehind, textLayoutResult10, labelOffset4);
                                Trace.m641drawTextd8rzKo$default(onDrawBehind, textLayoutResult11, labelOffset5);
                                Trace.m641drawTextd8rzKo$default(onDrawBehind, textLayoutResult12, labelOffset6);
                                return Unit.INSTANCE;
                            }
                        }));
                    }
                };
                composerImpl2.updateRememberedValue(rememberedValue11);
            }
            composerImpl2.end(false);
            BoxKt.Box(ClipKt.drawWithCache(semantics, (Function1) rememberedValue11), composerImpl2, 0);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.dsp.StudioReverbViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    long j4 = j3;
                    Modifier modifier2 = modifier;
                    StudioReverbViewKt.m705ReverbEnvelopeViewvnKSRU(d, d2, d3, d4, d5, j, j2, j4, modifier2, (ComposerImpl) obj2, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void ReverbEnvelopeView_v_nKSRU$lambda$38$lambda$37$trace(double d, float f, ReverbEnvelopeMath reverbEnvelopeMath, float f2, double d2, float f3, float f4, Path path, double d3) {
        AndroidPath androidPath = (AndroidPath) path;
        androidPath.rewind();
        androidPath.moveTo(ReverbEnvelopeView_v_nKSRU$lambda$38$lambda$37$xPos(f2, d2, f3, d), f);
        for (int i = 0; i < 121; i++) {
            double d4 = reverbEnvelopeMath.tMax;
            double d5 = reverbEnvelopeMath.pre;
            double d6 = (((d4 - d5) * i) / 120) + d5;
            androidPath.lineTo(ReverbEnvelopeView_v_nKSRU$lambda$38$lambda$37$xPos(f2, d2, f3, d6), ReverbEnvelopeView_v_nKSRU$lambda$38$lambda$37$yPos(reverbEnvelopeMath.envelope(d6, d3), f, f4));
        }
    }

    public static final float ReverbEnvelopeView_v_nKSRU$lambda$38$lambda$37$xPos(float f, double d, float f2, double d2) {
        return (((float) (d2 / d)) * f2) + f;
    }

    public static final float ReverbEnvelopeView_v_nKSRU$lambda$38$lambda$37$yPos(double d, float f, float f2) {
        return f - (((float) Collections.coerceIn(d, 0.0d, 1.0d)) * f2);
    }

    public static final void SpaceSection(AppSettings appSettings, boolean z, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-346985151);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerImpl.changed(appSettings) : composerImpl.changedInstance(appSettings) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(z) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            StudioSection("Space", ThreadMap_jvmKt.rememberComposableLambda(954820628, new ControlsKt$ThemedSlider$1$4(2, appSettings, z), composerImpl), composerImpl, 54);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DSPHomeViewKt$$ExternalSyntheticLambda9(appSettings, z, i, 5);
        }
    }

    public static final void StudioHeader(AppSettings appSettings, boolean z, ComposerImpl composerImpl, int i) {
        int i2;
        int i3;
        composerImpl.startRestartGroup(-815188035);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerImpl.changed(appSettings) : composerImpl.changedInstance(appSettings) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(z) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            i3 = i;
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            final boolean booleanValue = ((Boolean) appSettings.studioFreeze$delegate.getValue()).booleanValue();
            BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, vertical, composerImpl, 48);
            int i4 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, companion);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
            AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$12);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i4))) {
                Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$13);
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetModifier;
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, composeUiNode$Companion$SetModifier$14);
            Modifier weight = RowScopeInstance.INSTANCE.weight(companion, 1.0f, true);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(2), Alignment.Companion.Start, composerImpl, 6);
            int i5 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, weight);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$12);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i5))) {
                Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$13);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, composeUiNode$Companion$SetModifier$14);
            TextKt.m227Text4IGK_g("Room", null, theme.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(13, FontWeight.Medium, false, composerImpl, 4), composerImpl, 6, 0, 65530);
            TextKt.m227Text4IGK_g(appSettings.getStudioPresetName(), null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(12, null, false, composerImpl, 6), composerImpl, 0, 3120, 55290);
            composerImpl.end(true);
            OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(8));
            ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(3), Alignment.Companion.End, composerImpl, 54);
            int i6 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl, companion);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$12);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i6))) {
                Scale$$ExternalSyntheticOutline0.m(i6, composerImpl, i6, composeUiNode$Companion$SetModifier$13);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier3, composeUiNode$Companion$SetModifier$14);
            long j = theme.accent;
            long m665getContentOnTop8_81llA = booleanValue ? Contexts.m665getContentOnTop8_81llA(j) : theme.textPrimary;
            RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.CircleShape;
            if (!booleanValue) {
                j = theme.surfaceElevated;
            }
            Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(companion, j, roundedCornerShape);
            composerImpl.startReplaceGroup(1209762242);
            boolean changed = composerImpl.changed(booleanValue);
            Object rememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
            if (changed || rememberedValue == neverEqualPolicy) {
                rememberedValue = new Function1() { // from class: com.sonora.player.ui.dsp.StudioReverbViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        SemanticsConfiguration semantics = (SemanticsConfiguration) obj;
                        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                        String str = booleanValue ? "On" : "Off";
                        KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
                        SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.StateDescription;
                        KProperty kProperty = SemanticsPropertiesKt.$$delegatedProperties[0];
                        semanticsPropertyKey.setValue(semantics, str);
                        return Unit.INSTANCE;
                    }
                };
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            Modifier semantics = SemanticsModifierKt.semantics(m34backgroundbw27NRU, false, (Function1) rememberedValue);
            composerImpl.startReplaceGroup(1209752008);
            boolean z2 = (i2 & 14) == 4 || ((i2 & 8) != 0 && composerImpl.changedInstance(appSettings));
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (z2 || rememberedValue2 == neverEqualPolicy) {
                rememberedValue2 = new DSPHomeViewKt$$ExternalSyntheticLambda21(appSettings, 19);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            DurationKt.PlainButton((Function0) rememberedValue2, semantics, z, roundedCornerShape, ThreadMap_jvmKt.rememberComposableLambda(-1488616764, new BackdropKt$ArtBackdrop$2(m665getContentOnTop8_81llA, 1), composerImpl), composerImpl, ((i2 << 3) & 896) | 24576, 0);
            i3 = i;
            TextKt.m227Text4IGK_g("Holds the current tail", null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(10, null, false, composerImpl, 6), composerImpl, 6, 3072, 57338);
            composerImpl.end(true);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DSPHomeViewKt$$ExternalSyntheticLambda9(appSettings, z, i3, 3);
        }
    }

    public static final void StudioPresetGrid(AppSettings appSettings, boolean z, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(1349483141);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerImpl.changed(appSettings) : composerImpl.changedInstance(appSettings) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(z) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            DspEntryKt.m701AdaptiveGridW1UzQ48(96, null, 8, ThreadMap_jvmKt.rememberComposableLambda(1437749809, new DialogsKt$ThemedAlert$2(appSettings.getStudioPresetName(), (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme), appSettings, z), composerImpl), composerImpl, 3462);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DSPHomeViewKt$$ExternalSyntheticLambda9(appSettings, z, i, 4);
        }
    }

    public static final void StudioReverbView(Modifier modifier, boolean z, ComposerImpl composerImpl, int i) {
        Modifier modifier2;
        composerImpl.startRestartGroup(-1824949274);
        int i2 = i | 6;
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(z) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            AppSettings settings = App.getSettings();
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            FillElement fillElement = SizeKt.FillWholeMaxWidth;
            Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(14), Alignment.Companion.Start, composerImpl, 6);
            int i3 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, fillElement);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i3))) {
                Scale$$ExternalSyntheticOutline0.m(i3, composerImpl, i3, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            int i4 = AppSettings.$stable | (i2 & 112);
            StudioHeader(settings, z, composerImpl, i4);
            m705ReverbEnvelopeViewvnKSRU(settings.getStudioPreDelayMS(), settings.getStudioDecay(), settings.getStudioEarly(), settings.getStudioBassDecay(), settings.getStudioTrebleDecay(), theme.accent, theme.textSecondary, theme.surfaceElevated, SizeKt.m97height3ABfNKs(fillElement, 110), composerImpl, 100663296);
            StudioPresetGrid(settings, z, composerImpl, i4);
            SpaceSection(settings, z, composerImpl, i4);
            ToneSection(settings, z, composerImpl, i4);
            CharacterSection(settings, z, composerImpl, i4);
            composerImpl.end(true);
            modifier2 = companion;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new RootViewKt$$ExternalSyntheticLambda16(modifier2, z, i);
        }
    }

    public static final void StudioSection(String str, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-1949659122);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(composableLambdaImpl) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            FillElement fillElement = SizeKt.FillWholeMaxWidth;
            long j = theme.surfaceElevated;
            float f = 12;
            Modifier m90padding3ABfNKs = OffsetKt.m90padding3ABfNKs(ImageKt.m34backgroundbw27NRU(fillElement, Scale$$ExternalSyntheticOutline0.m(0.5f, j, j), RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(f)), f);
            Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(10), Alignment.Companion.Start, composerImpl, 6);
            int i4 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m90padding3ABfNKs);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i4))) {
                Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            String upperCase = str.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            TextKt.m227Text4IGK_g(upperCase, null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, TextStyle.m530copyp1EtxEg$default(ImageLoaders.system(11, FontWeight.SemiBold, false, composerImpl, 4), 0L, 0L, null, null, null, TextUnitKt.getSp(0.8d), 0, 0L, null, null, 16777087), composerImpl, 0, 3072, 57338);
            composableLambdaImpl.invoke(columnScopeInstance, composerImpl, Integer.valueOf(6 | (i3 & 112)));
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new TagsEntryKt$$ExternalSyntheticLambda0(str, composableLambdaImpl, i, 10);
        }
    }

    public static final void ToneSection(AppSettings appSettings, boolean z, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(859388233);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerImpl.changed(appSettings) : composerImpl.changedInstance(appSettings) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(z) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            StudioSection("Tone", ThreadMap_jvmKt.rememberComposableLambda(-1038280682, new ControlsKt$ThemedSlider$1$4(3, appSettings, z), composerImpl), composerImpl, 54);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DSPHomeViewKt$$ExternalSyntheticLambda9(appSettings, z, i, 1);
        }
    }

    public static final void access$markCustom(AppSettings appSettings) {
        if (Intrinsics.areEqual(appSettings.getStudioPresetName(), "Custom")) {
            return;
        }
        appSettings.studioPresetName$delegate.setValue(AppSettings.$$delegatedProperties[46], "Custom");
    }

    public static final long labelOffset(TextLayoutResult textLayoutResult, float f, float f2, float f3, float f4) {
        long j = textLayoutResult.size;
        return TsUtil.Offset(f - (((int) (j >> 32)) * f3), f2 - (((int) (j & 4294967295L)) * f4));
    }
}
