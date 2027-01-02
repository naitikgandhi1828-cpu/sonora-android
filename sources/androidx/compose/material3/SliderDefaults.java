package androidx.compose.material3;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.tokens.SliderTokens;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.media3.extractor.ts.TsUtil;
import androidx.tracing.Trace;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* loaded from: classes.dex */
public final class SliderDefaults {
    public static final SliderDefaults INSTANCE = new SliderDefaults();
    public static final float TickSize;
    public static final float TrackStopIndicatorSize;
    public static final AndroidPath trackPath;

    static {
        float f = SliderTokens.StopIndicatorSize;
        TrackStopIndicatorSize = f;
        TickSize = f;
        trackPath = ColorKt.Path();
    }

    /* renamed from: drawTrackPath-Cx2C_VA, reason: not valid java name */
    public static void m224drawTrackPathCx2C_VA(DrawScope drawScope, long j, long j2, long j3, float f, float f2) {
        long CornerRadius = Trace.CornerRadius(f, f);
        long CornerRadius2 = Trace.CornerRadius(f2, f2);
        Rect m585Recttz77jQw = IntSizeKt.m585Recttz77jQw(TsUtil.Offset(Offset.m281getXimpl(j), 0.0f), FragmentManager$FragmentIntentSenderContract.Size(Size.m294getWidthimpl(j2), Size.m292getHeightimpl(j2)));
        RoundRect roundRect = new RoundRect(m585Recttz77jQw.left, m585Recttz77jQw.top, m585Recttz77jQw.right, m585Recttz77jQw.bottom, CornerRadius, CornerRadius2, CornerRadius2, CornerRadius);
        AndroidPath androidPath = trackPath;
        Path.addRoundRect$default(androidPath, roundRect);
        DrawScope.m384drawPathLG529CI$default(drawScope, androidPath, j3, 0.0f, null, 60);
        androidPath.rewind();
    }

    public static SliderColors getDefaultSliderColors$material3_release(ColorScheme colorScheme) {
        long Color;
        long Color2;
        long Color3;
        long Color4;
        long Color5;
        SliderColors sliderColors = colorScheme.defaultSliderColorsCached;
        if (sliderColors != null) {
            return sliderColors;
        }
        float f = SliderTokens.ActiveHandleLeadingSpace;
        long fromToken = ColorSchemeKt.fromToken(colorScheme, 26);
        long fromToken2 = ColorSchemeKt.fromToken(colorScheme, 26);
        long fromToken3 = ColorSchemeKt.fromToken(colorScheme, 32);
        long fromToken4 = ColorSchemeKt.fromToken(colorScheme, 32);
        long fromToken5 = ColorSchemeKt.fromToken(colorScheme, 26);
        Color = ColorKt.Color(Color.m319getRedimpl(r12), Color.m318getGreenimpl(r12), Color.m316getBlueimpl(r12), 0.38f, Color.m317getColorSpaceimpl(ColorSchemeKt.fromToken(colorScheme, 18)));
        long m323compositeOverOWjLjI = ColorKt.m323compositeOverOWjLjI(Color, colorScheme.surface);
        Color2 = ColorKt.Color(Color.m319getRedimpl(r12), Color.m318getGreenimpl(r12), Color.m316getBlueimpl(r12), 0.38f, Color.m317getColorSpaceimpl(ColorSchemeKt.fromToken(colorScheme, 18)));
        Color3 = ColorKt.Color(Color.m319getRedimpl(r12), Color.m318getGreenimpl(r12), Color.m316getBlueimpl(r12), 0.12f, Color.m317getColorSpaceimpl(ColorSchemeKt.fromToken(colorScheme, 18)));
        Color4 = ColorKt.Color(Color.m319getRedimpl(r12), Color.m318getGreenimpl(r12), Color.m316getBlueimpl(r12), 0.12f, Color.m317getColorSpaceimpl(ColorSchemeKt.fromToken(colorScheme, 18)));
        Color5 = ColorKt.Color(Color.m319getRedimpl(r12), Color.m318getGreenimpl(r12), Color.m316getBlueimpl(r12), 0.38f, Color.m317getColorSpaceimpl(ColorSchemeKt.fromToken(colorScheme, 18)));
        SliderColors sliderColors2 = new SliderColors(fromToken, fromToken2, fromToken3, fromToken4, fromToken5, m323compositeOverOWjLjI, Color2, Color3, Color4, Color5);
        colorScheme.defaultSliderColorsCached = sliderColors2;
        return sliderColors2;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x021f  */
    /* renamed from: Track-4EFweAY, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m225Track4EFweAY(final SliderState sliderState, Modifier modifier, final boolean z, final SliderColors sliderColors, Function2 function2, Function3 function3, float f, float f2, ComposerImpl composerImpl, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        Function2 function22;
        int i4;
        int i5;
        int i6;
        final float f3;
        int i7;
        Function2 function23;
        Modifier modifier3;
        Function3 function32;
        float f4;
        float f5;
        Function2 function24;
        long j;
        NeverEqualPolicy neverEqualPolicy;
        long j2;
        Modifier modifier4;
        float f6;
        Modifier modifier5;
        boolean changedInstance;
        Object rememberedValue;
        Modifier modifier6;
        final Function2 function25;
        Modifier modifier7;
        ComposerImpl composerImpl2;
        final Modifier modifier8;
        final Function3 function33;
        final float f7;
        final Function2 function26;
        RecomposeScopeImpl endRestartGroup;
        int i8;
        composerImpl.startRestartGroup(49984771);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changedInstance(sliderState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= composerImpl.changed(modifier2) ? 32 : 16;
            if ((i & 384) == 0) {
                i3 |= composerImpl.changed(z) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i3 |= composerImpl.changed(sliderColors) ? 2048 : 1024;
            }
            if ((i & 24576) != 0) {
                if ((i2 & 16) == 0) {
                    function22 = function2;
                    if (composerImpl.changedInstance(function22)) {
                        i8 = 16384;
                        i3 |= i8;
                    }
                } else {
                    function22 = function2;
                }
                i8 = 8192;
                i3 |= i8;
            } else {
                function22 = function2;
            }
            i4 = 196608 | i3;
            i5 = i2 & 64;
            if (i5 == 0) {
                i4 = 1769472 | i3;
            } else if ((1572864 & i) == 0) {
                i4 |= composerImpl.changed(f) ? 1048576 : 524288;
                i6 = i2 & 128;
                if (i6 != 0) {
                    i4 |= 12582912;
                    f3 = f2;
                } else {
                    f3 = f2;
                    if ((i & 12582912) == 0) {
                        i4 |= composerImpl.changed(f3) ? 8388608 : 4194304;
                    }
                }
                if ((i & 100663296) == 0) {
                    i4 |= composerImpl.changed(this) ? 67108864 : 33554432;
                }
                if ((i4 & 38347923) == 38347922 || !composerImpl.getSkipping()) {
                    composerImpl.startDefaults();
                    i7 = i & 1;
                    NeverEqualPolicy neverEqualPolicy2 = Composer$Companion.Empty;
                    if (i7 != 0 || composerImpl.getDefaultsInvalid()) {
                        Modifier modifier9 = i9 != 0 ? Modifier.Companion.$$INSTANCE : modifier;
                        if ((i2 & 16) != 0) {
                            boolean z2 = ((((i4 & 7168) ^ 3072) > 2048 && composerImpl.changed(sliderColors)) || (i4 & 3072) == 2048) | ((i4 & 896) == 256);
                            Object rememberedValue2 = composerImpl.rememberedValue();
                            if (z2 || rememberedValue2 == neverEqualPolicy2) {
                                rememberedValue2 = new SliderDefaults$Track$4$1(0, sliderColors, z);
                                composerImpl.updateRememberedValue(rememberedValue2);
                            }
                            function23 = (Function2) rememberedValue2;
                            i4 &= -57345;
                        } else {
                            function23 = function22;
                        }
                        SliderDefaults$Track$5 sliderDefaults$Track$5 = SliderDefaults$Track$5.INSTANCE;
                        float f8 = i5 != 0 ? SliderKt.ThumbTrackGapSize : f;
                        if (i6 != 0) {
                            modifier3 = modifier9;
                            function24 = function23;
                            function32 = sliderDefaults$Track$5;
                            f4 = f8;
                            f5 = SliderKt.TrackInsideCornerSize;
                        } else {
                            modifier3 = modifier9;
                            function32 = sliderDefaults$Track$5;
                            f4 = f8;
                            f5 = f3;
                            function24 = function23;
                        }
                    } else {
                        composerImpl.skipToGroupEnd();
                        if ((i2 & 16) != 0) {
                            i4 &= -57345;
                        }
                        modifier3 = modifier;
                        function32 = function3;
                        f4 = f;
                        f5 = f3;
                        function24 = function22;
                    }
                    composerImpl.endDefaults();
                    final long m223trackColorWaAFU9c$material3_release = sliderColors.m223trackColorWaAFU9c$material3_release(z, false);
                    final long m223trackColorWaAFU9c$material3_release2 = sliderColors.m223trackColorWaAFU9c$material3_release(z, true);
                    j = z ? sliderColors.inactiveTickColor : sliderColors.disabledInactiveTickColor;
                    if (z) {
                        neverEqualPolicy = neverEqualPolicy2;
                        j2 = sliderColors.activeTickColor;
                    } else {
                        neverEqualPolicy = neverEqualPolicy2;
                        j2 = sliderColors.disabledActiveTickColor;
                    }
                    NeverEqualPolicy neverEqualPolicy3 = neverEqualPolicy;
                    modifier4 = modifier3;
                    Modifier m97height3ABfNKs = SizeKt.m97height3ABfNKs(modifier3.then(SizeKt.FillWholeMaxWidth), SliderKt.TrackHeight);
                    f6 = composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection) == LayoutDirection.Rtl ? 180.0f : 0.0f;
                    if (f6 != 0.0f) {
                        m97height3ABfNKs = ColorKt.m330graphicsLayerAp8cVGQ$default(m97height3ABfNKs, 0.0f, 0.0f, f6, null, false, 130815);
                    }
                    modifier5 = m97height3ABfNKs;
                    changedInstance = ((i4 & 3670016) == 1048576) | composerImpl.changedInstance(sliderState) | composerImpl.changed(m223trackColorWaAFU9c$material3_release) | composerImpl.changed(m223trackColorWaAFU9c$material3_release2) | composerImpl.changed(j) | composerImpl.changed(j2) | ((29360128 & i4) == 8388608) | ((((57344 & i4) ^ 24576) <= 16384 && composerImpl.changed(function24)) || (i4 & 24576) == 16384) | ((458752 & i4) == 131072);
                    rememberedValue = composerImpl.rememberedValue();
                    if (!changedInstance || rememberedValue == neverEqualPolicy3) {
                        final long j3 = j;
                        final long j4 = j2;
                        modifier6 = modifier4;
                        function25 = function24;
                        final float f9 = f4;
                        final float f10 = f5;
                        modifier7 = modifier5;
                        composerImpl2 = composerImpl;
                        final Function3 function34 = function32;
                        Function1 function1 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX WARN: Removed duplicated region for block: B:34:0x01db  */
                            /* JADX WARN: Removed duplicated region for block: B:36:0x01de  */
                            @Override // kotlin.jvm.functions.Function1
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final Object invoke(Object obj) {
                                float f11;
                                Function2 function27;
                                float f12;
                                boolean z3;
                                float[] fArr;
                                float f13;
                                int i10;
                                int i11;
                                long j5;
                                float m281getXimpl;
                                DrawScope drawScope = (DrawScope) obj;
                                SliderDefaults sliderDefaults = SliderDefaults.INSTANCE;
                                SliderState sliderState2 = SliderState.this;
                                float[] fArr2 = sliderState2.tickFractions;
                                float coercedValueAsFraction$material3_release = sliderState2.getCoercedValueAsFraction$material3_release();
                                float mo55toDpu2uoSUM = drawScope.mo55toDpu2uoSUM(sliderState2.trackHeight$delegate.getFloatValue());
                                float mo56toDpu2uoSUM = drawScope.mo56toDpu2uoSUM(0);
                                float mo55toDpu2uoSUM2 = drawScope.mo55toDpu2uoSUM(sliderState2.thumbWidth$delegate.getFloatValue());
                                long Offset = TsUtil.Offset(0.0f, Offset.m282getYimpl(drawScope.mo390getCenterF1C5BW0()));
                                long Offset2 = TsUtil.Offset(Size.m294getWidthimpl(drawScope.mo391getSizeNHjbRc()), Offset.m282getYimpl(drawScope.mo390getCenterF1C5BW0()));
                                float mo59toPx0680j_4 = drawScope.mo59toPx0680j_4(mo55toDpu2uoSUM);
                                long Offset3 = TsUtil.Offset(((Offset.m281getXimpl(Offset2) - Offset.m281getXimpl(Offset)) * coercedValueAsFraction$material3_release) + Offset.m281getXimpl(Offset), Offset.m282getYimpl(drawScope.mo390getCenterF1C5BW0()));
                                long Offset4 = TsUtil.Offset(((Offset.m281getXimpl(Offset2) - Offset.m281getXimpl(Offset)) * 0.0f) + Offset.m281getXimpl(Offset), Offset.m282getYimpl(drawScope.mo390getCenterF1C5BW0()));
                                float f14 = 2;
                                float f15 = mo59toPx0680j_4 / f14;
                                float mo59toPx0680j_42 = drawScope.mo59toPx0680j_4(f10);
                                float f16 = f9;
                                if (Float.compare(f16, 0) > 0) {
                                    drawScope.mo59toPx0680j_4(mo56toDpu2uoSUM);
                                    drawScope.mo59toPx0680j_4(f16);
                                    f11 = drawScope.mo59toPx0680j_4(f16) + (drawScope.mo59toPx0680j_4(mo55toDpu2uoSUM2) / f14);
                                } else {
                                    f11 = 0.0f;
                                }
                                float m281getXimpl2 = Offset.m281getXimpl(Offset3);
                                float m281getXimpl3 = (Offset.m281getXimpl(Offset2) - f11) - f15;
                                Function2 function28 = function25;
                                if (m281getXimpl2 < m281getXimpl3) {
                                    float m281getXimpl4 = Offset.m281getXimpl(Offset3) + f11;
                                    float m281getXimpl5 = Offset.m281getXimpl(Offset2);
                                    function27 = function28;
                                    f12 = mo59toPx0680j_4;
                                    SliderDefaults.m224drawTrackPathCx2C_VA(drawScope, TsUtil.Offset(m281getXimpl4, 0.0f), FragmentManager$FragmentIntentSenderContract.Size(m281getXimpl5 - m281getXimpl4, mo59toPx0680j_4), m223trackColorWaAFU9c$material3_release, mo59toPx0680j_42, f15);
                                    if (function27 != null) {
                                        function27.invoke(drawScope, new Offset(TsUtil.Offset(m281getXimpl5 - f15, Offset.m282getYimpl(drawScope.mo390getCenterF1C5BW0()))));
                                    }
                                } else {
                                    function27 = function28;
                                    f12 = mo59toPx0680j_4;
                                }
                                float m281getXimpl6 = (Offset.m281getXimpl(Offset3) - f11) - 0.0f;
                                if (m281getXimpl6 > f15) {
                                    SliderDefaults.m224drawTrackPathCx2C_VA(drawScope, TsUtil.Offset(0.0f, 0.0f), FragmentManager$FragmentIntentSenderContract.Size(m281getXimpl6, f12), m223trackColorWaAFU9c$material3_release2, f15, mo59toPx0680j_42);
                                }
                                long Offset5 = TsUtil.Offset(Offset.m281getXimpl(Offset) + f15, Offset.m282getYimpl(Offset));
                                long Offset6 = TsUtil.Offset(Offset.m281getXimpl(Offset2) - f15, Offset.m282getYimpl(Offset2));
                                Offset.m281getXimpl(Offset4);
                                Offset.m281getXimpl(Offset4);
                                float m281getXimpl7 = Offset.m281getXimpl(Offset3) - f11;
                                float m281getXimpl8 = Offset.m281getXimpl(Offset3) + f11;
                                int length = fArr2.length;
                                int i12 = 0;
                                int i13 = 0;
                                while (i12 < length) {
                                    float f17 = fArr2[i12];
                                    int i14 = i13 + 1;
                                    if (function27 == null || i13 != fArr2.length - 1) {
                                        if (f17 <= coercedValueAsFraction$material3_release && f17 >= 0.0f) {
                                            z3 = false;
                                            fArr = fArr2;
                                            f13 = coercedValueAsFraction$material3_release;
                                            float lerp = MathHelpersKt.lerp(Float.intBitsToFloat((int) (Offset5 >> 32)), Float.intBitsToFloat((int) (Offset6 >> 32)), f17);
                                            i10 = length;
                                            i11 = i12;
                                            j5 = Offset5;
                                            long Offset7 = TsUtil.Offset(Offset.m281getXimpl((Float.floatToRawIntBits(MathHelpersKt.lerp(Float.intBitsToFloat((int) (Offset5 & 4294967295L)), Float.intBitsToFloat((int) (Offset6 & 4294967295L)), f17)) & 4294967295L) | (Float.floatToRawIntBits(lerp) << 32)), Offset.m282getYimpl(drawScope.mo390getCenterF1C5BW0()));
                                            m281getXimpl = Offset.m281getXimpl(Offset7);
                                            if (m281getXimpl >= m281getXimpl7 || m281getXimpl > m281getXimpl8) {
                                                function34.invoke(drawScope, new Offset(Offset7), new Color(!z3 ? j3 : j4));
                                            }
                                        }
                                        z3 = true;
                                        fArr = fArr2;
                                        f13 = coercedValueAsFraction$material3_release;
                                        float lerp2 = MathHelpersKt.lerp(Float.intBitsToFloat((int) (Offset5 >> 32)), Float.intBitsToFloat((int) (Offset6 >> 32)), f17);
                                        i10 = length;
                                        i11 = i12;
                                        j5 = Offset5;
                                        long Offset72 = TsUtil.Offset(Offset.m281getXimpl((Float.floatToRawIntBits(MathHelpersKt.lerp(Float.intBitsToFloat((int) (Offset5 & 4294967295L)), Float.intBitsToFloat((int) (Offset6 & 4294967295L)), f17)) & 4294967295L) | (Float.floatToRawIntBits(lerp2) << 32)), Offset.m282getYimpl(drawScope.mo390getCenterF1C5BW0()));
                                        m281getXimpl = Offset.m281getXimpl(Offset72);
                                        if (m281getXimpl >= m281getXimpl7) {
                                        }
                                        function34.invoke(drawScope, new Offset(Offset72), new Color(!z3 ? j3 : j4));
                                    } else {
                                        j5 = Offset5;
                                        i11 = i12;
                                        fArr = fArr2;
                                        f13 = coercedValueAsFraction$material3_release;
                                        i10 = length;
                                    }
                                    i12 = i11 + 1;
                                    length = i10;
                                    i13 = i14;
                                    coercedValueAsFraction$material3_release = f13;
                                    Offset5 = j5;
                                    fArr2 = fArr;
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        composerImpl2.updateRememberedValue(function1);
                        rememberedValue = function1;
                    } else {
                        modifier6 = modifier4;
                        modifier7 = modifier5;
                        function25 = function24;
                        composerImpl2 = composerImpl;
                    }
                    ImageKt.Canvas(modifier7, (Function1) rememberedValue, composerImpl2, 0);
                    modifier8 = modifier6;
                    function33 = function32;
                    f7 = f4;
                    function26 = function25;
                    f3 = f5;
                } else {
                    composerImpl.skipToGroupEnd();
                    function33 = function3;
                    f7 = f;
                    function26 = function22;
                    modifier8 = modifier2;
                }
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.block = new Function2() { // from class: androidx.compose.material3.SliderDefaults$Track$7
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                            Function3 function35 = function33;
                            SliderDefaults.this.m225Track4EFweAY(sliderState, modifier8, z, sliderColors, function26, function35, f7, f3, (ComposerImpl) obj, updateChangedFlags, i2);
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            i6 = i2 & 128;
            if (i6 != 0) {
            }
            if ((i & 100663296) == 0) {
            }
            if ((i4 & 38347923) == 38347922) {
            }
            composerImpl.startDefaults();
            i7 = i & 1;
            NeverEqualPolicy neverEqualPolicy22 = Composer$Companion.Empty;
            if (i7 != 0) {
            }
            if (i9 != 0) {
            }
            if ((i2 & 16) != 0) {
            }
            SliderDefaults$Track$5 sliderDefaults$Track$52 = SliderDefaults$Track$5.INSTANCE;
            if (i5 != 0) {
            }
            if (i6 != 0) {
            }
            composerImpl.endDefaults();
            final long m223trackColorWaAFU9c$material3_release3 = sliderColors.m223trackColorWaAFU9c$material3_release(z, false);
            final long m223trackColorWaAFU9c$material3_release22 = sliderColors.m223trackColorWaAFU9c$material3_release(z, true);
            if (z) {
            }
            if (z) {
            }
            NeverEqualPolicy neverEqualPolicy32 = neverEqualPolicy;
            modifier4 = modifier3;
            Modifier m97height3ABfNKs2 = SizeKt.m97height3ABfNKs(modifier3.then(SizeKt.FillWholeMaxWidth), SliderKt.TrackHeight);
            if (composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection) == LayoutDirection.Rtl) {
            }
            if (f6 != 0.0f) {
            }
            modifier5 = m97height3ABfNKs2;
            changedInstance = ((i4 & 3670016) == 1048576) | composerImpl.changedInstance(sliderState) | composerImpl.changed(m223trackColorWaAFU9c$material3_release3) | composerImpl.changed(m223trackColorWaAFU9c$material3_release22) | composerImpl.changed(j) | composerImpl.changed(j2) | ((29360128 & i4) == 8388608) | ((((57344 & i4) ^ 24576) <= 16384 && composerImpl.changed(function24)) || (i4 & 24576) == 16384) | ((458752 & i4) == 131072);
            rememberedValue = composerImpl.rememberedValue();
            if (changedInstance) {
            }
            final long j32 = j;
            final long j42 = j2;
            modifier6 = modifier4;
            function25 = function24;
            final float f92 = f4;
            final float f102 = f5;
            modifier7 = modifier5;
            composerImpl2 = composerImpl;
            final Function3 function342 = function32;
            Function1 function12 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:34:0x01db  */
                /* JADX WARN: Removed duplicated region for block: B:36:0x01de  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke(Object obj) {
                    float f11;
                    Function2 function27;
                    float f12;
                    boolean z3;
                    float[] fArr;
                    float f13;
                    int i10;
                    int i11;
                    long j5;
                    float m281getXimpl;
                    DrawScope drawScope = (DrawScope) obj;
                    SliderDefaults sliderDefaults = SliderDefaults.INSTANCE;
                    SliderState sliderState2 = SliderState.this;
                    float[] fArr2 = sliderState2.tickFractions;
                    float coercedValueAsFraction$material3_release = sliderState2.getCoercedValueAsFraction$material3_release();
                    float mo55toDpu2uoSUM = drawScope.mo55toDpu2uoSUM(sliderState2.trackHeight$delegate.getFloatValue());
                    float mo56toDpu2uoSUM = drawScope.mo56toDpu2uoSUM(0);
                    float mo55toDpu2uoSUM2 = drawScope.mo55toDpu2uoSUM(sliderState2.thumbWidth$delegate.getFloatValue());
                    long Offset = TsUtil.Offset(0.0f, Offset.m282getYimpl(drawScope.mo390getCenterF1C5BW0()));
                    long Offset2 = TsUtil.Offset(Size.m294getWidthimpl(drawScope.mo391getSizeNHjbRc()), Offset.m282getYimpl(drawScope.mo390getCenterF1C5BW0()));
                    float mo59toPx0680j_4 = drawScope.mo59toPx0680j_4(mo55toDpu2uoSUM);
                    long Offset3 = TsUtil.Offset(((Offset.m281getXimpl(Offset2) - Offset.m281getXimpl(Offset)) * coercedValueAsFraction$material3_release) + Offset.m281getXimpl(Offset), Offset.m282getYimpl(drawScope.mo390getCenterF1C5BW0()));
                    long Offset4 = TsUtil.Offset(((Offset.m281getXimpl(Offset2) - Offset.m281getXimpl(Offset)) * 0.0f) + Offset.m281getXimpl(Offset), Offset.m282getYimpl(drawScope.mo390getCenterF1C5BW0()));
                    float f14 = 2;
                    float f15 = mo59toPx0680j_4 / f14;
                    float mo59toPx0680j_42 = drawScope.mo59toPx0680j_4(f102);
                    float f16 = f92;
                    if (Float.compare(f16, 0) > 0) {
                        drawScope.mo59toPx0680j_4(mo56toDpu2uoSUM);
                        drawScope.mo59toPx0680j_4(f16);
                        f11 = drawScope.mo59toPx0680j_4(f16) + (drawScope.mo59toPx0680j_4(mo55toDpu2uoSUM2) / f14);
                    } else {
                        f11 = 0.0f;
                    }
                    float m281getXimpl2 = Offset.m281getXimpl(Offset3);
                    float m281getXimpl3 = (Offset.m281getXimpl(Offset2) - f11) - f15;
                    Function2 function28 = function25;
                    if (m281getXimpl2 < m281getXimpl3) {
                        float m281getXimpl4 = Offset.m281getXimpl(Offset3) + f11;
                        float m281getXimpl5 = Offset.m281getXimpl(Offset2);
                        function27 = function28;
                        f12 = mo59toPx0680j_4;
                        SliderDefaults.m224drawTrackPathCx2C_VA(drawScope, TsUtil.Offset(m281getXimpl4, 0.0f), FragmentManager$FragmentIntentSenderContract.Size(m281getXimpl5 - m281getXimpl4, mo59toPx0680j_4), m223trackColorWaAFU9c$material3_release3, mo59toPx0680j_42, f15);
                        if (function27 != null) {
                            function27.invoke(drawScope, new Offset(TsUtil.Offset(m281getXimpl5 - f15, Offset.m282getYimpl(drawScope.mo390getCenterF1C5BW0()))));
                        }
                    } else {
                        function27 = function28;
                        f12 = mo59toPx0680j_4;
                    }
                    float m281getXimpl6 = (Offset.m281getXimpl(Offset3) - f11) - 0.0f;
                    if (m281getXimpl6 > f15) {
                        SliderDefaults.m224drawTrackPathCx2C_VA(drawScope, TsUtil.Offset(0.0f, 0.0f), FragmentManager$FragmentIntentSenderContract.Size(m281getXimpl6, f12), m223trackColorWaAFU9c$material3_release22, f15, mo59toPx0680j_42);
                    }
                    long Offset5 = TsUtil.Offset(Offset.m281getXimpl(Offset) + f15, Offset.m282getYimpl(Offset));
                    long Offset6 = TsUtil.Offset(Offset.m281getXimpl(Offset2) - f15, Offset.m282getYimpl(Offset2));
                    Offset.m281getXimpl(Offset4);
                    Offset.m281getXimpl(Offset4);
                    float m281getXimpl7 = Offset.m281getXimpl(Offset3) - f11;
                    float m281getXimpl8 = Offset.m281getXimpl(Offset3) + f11;
                    int length = fArr2.length;
                    int i12 = 0;
                    int i13 = 0;
                    while (i12 < length) {
                        float f17 = fArr2[i12];
                        int i14 = i13 + 1;
                        if (function27 == null || i13 != fArr2.length - 1) {
                            if (f17 <= coercedValueAsFraction$material3_release && f17 >= 0.0f) {
                                z3 = false;
                                fArr = fArr2;
                                f13 = coercedValueAsFraction$material3_release;
                                float lerp2 = MathHelpersKt.lerp(Float.intBitsToFloat((int) (Offset5 >> 32)), Float.intBitsToFloat((int) (Offset6 >> 32)), f17);
                                i10 = length;
                                i11 = i12;
                                j5 = Offset5;
                                long Offset72 = TsUtil.Offset(Offset.m281getXimpl((Float.floatToRawIntBits(MathHelpersKt.lerp(Float.intBitsToFloat((int) (Offset5 & 4294967295L)), Float.intBitsToFloat((int) (Offset6 & 4294967295L)), f17)) & 4294967295L) | (Float.floatToRawIntBits(lerp2) << 32)), Offset.m282getYimpl(drawScope.mo390getCenterF1C5BW0()));
                                m281getXimpl = Offset.m281getXimpl(Offset72);
                                if (m281getXimpl >= m281getXimpl7 || m281getXimpl > m281getXimpl8) {
                                    function342.invoke(drawScope, new Offset(Offset72), new Color(!z3 ? j32 : j42));
                                }
                            }
                            z3 = true;
                            fArr = fArr2;
                            f13 = coercedValueAsFraction$material3_release;
                            float lerp22 = MathHelpersKt.lerp(Float.intBitsToFloat((int) (Offset5 >> 32)), Float.intBitsToFloat((int) (Offset6 >> 32)), f17);
                            i10 = length;
                            i11 = i12;
                            j5 = Offset5;
                            long Offset722 = TsUtil.Offset(Offset.m281getXimpl((Float.floatToRawIntBits(MathHelpersKt.lerp(Float.intBitsToFloat((int) (Offset5 & 4294967295L)), Float.intBitsToFloat((int) (Offset6 & 4294967295L)), f17)) & 4294967295L) | (Float.floatToRawIntBits(lerp22) << 32)), Offset.m282getYimpl(drawScope.mo390getCenterF1C5BW0()));
                            m281getXimpl = Offset.m281getXimpl(Offset722);
                            if (m281getXimpl >= m281getXimpl7) {
                            }
                            function342.invoke(drawScope, new Offset(Offset722), new Color(!z3 ? j32 : j42));
                        } else {
                            j5 = Offset5;
                            i11 = i12;
                            fArr = fArr2;
                            f13 = coercedValueAsFraction$material3_release;
                            i10 = length;
                        }
                        i12 = i11 + 1;
                        length = i10;
                        i13 = i14;
                        coercedValueAsFraction$material3_release = f13;
                        Offset5 = j5;
                        fArr2 = fArr;
                    }
                    return Unit.INSTANCE;
                }
            };
            composerImpl2.updateRememberedValue(function12);
            rememberedValue = function12;
            ImageKt.Canvas(modifier7, (Function1) rememberedValue, composerImpl2, 0);
            modifier8 = modifier6;
            function33 = function32;
            f7 = f4;
            function26 = function25;
            f3 = f5;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        if ((i & 384) == 0) {
        }
        if ((i & 3072) == 0) {
        }
        if ((i & 24576) != 0) {
        }
        i4 = 196608 | i3;
        i5 = i2 & 64;
        if (i5 == 0) {
        }
        i6 = i2 & 128;
        if (i6 != 0) {
        }
        if ((i & 100663296) == 0) {
        }
        if ((i4 & 38347923) == 38347922) {
        }
        composerImpl.startDefaults();
        i7 = i & 1;
        NeverEqualPolicy neverEqualPolicy222 = Composer$Companion.Empty;
        if (i7 != 0) {
        }
        if (i9 != 0) {
        }
        if ((i2 & 16) != 0) {
        }
        SliderDefaults$Track$5 sliderDefaults$Track$522 = SliderDefaults$Track$5.INSTANCE;
        if (i5 != 0) {
        }
        if (i6 != 0) {
        }
        composerImpl.endDefaults();
        final long m223trackColorWaAFU9c$material3_release32 = sliderColors.m223trackColorWaAFU9c$material3_release(z, false);
        final long m223trackColorWaAFU9c$material3_release222 = sliderColors.m223trackColorWaAFU9c$material3_release(z, true);
        if (z) {
        }
        if (z) {
        }
        NeverEqualPolicy neverEqualPolicy322 = neverEqualPolicy;
        modifier4 = modifier3;
        Modifier m97height3ABfNKs22 = SizeKt.m97height3ABfNKs(modifier3.then(SizeKt.FillWholeMaxWidth), SliderKt.TrackHeight);
        if (composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection) == LayoutDirection.Rtl) {
        }
        if (f6 != 0.0f) {
        }
        modifier5 = m97height3ABfNKs22;
        changedInstance = ((i4 & 3670016) == 1048576) | composerImpl.changedInstance(sliderState) | composerImpl.changed(m223trackColorWaAFU9c$material3_release32) | composerImpl.changed(m223trackColorWaAFU9c$material3_release222) | composerImpl.changed(j) | composerImpl.changed(j2) | ((29360128 & i4) == 8388608) | ((((57344 & i4) ^ 24576) <= 16384 && composerImpl.changed(function24)) || (i4 & 24576) == 16384) | ((458752 & i4) == 131072);
        rememberedValue = composerImpl.rememberedValue();
        if (changedInstance) {
        }
        final long j322 = j;
        final long j422 = j2;
        modifier6 = modifier4;
        function25 = function24;
        final float f922 = f4;
        final float f1022 = f5;
        modifier7 = modifier5;
        composerImpl2 = composerImpl;
        final Function3 function3422 = function32;
        Function1 function122 = new Function1() { // from class: androidx.compose.material3.SliderDefaults$Track$6$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:34:0x01db  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x01de  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke(Object obj) {
                float f11;
                Function2 function27;
                float f12;
                boolean z3;
                float[] fArr;
                float f13;
                int i10;
                int i11;
                long j5;
                float m281getXimpl;
                DrawScope drawScope = (DrawScope) obj;
                SliderDefaults sliderDefaults = SliderDefaults.INSTANCE;
                SliderState sliderState2 = SliderState.this;
                float[] fArr2 = sliderState2.tickFractions;
                float coercedValueAsFraction$material3_release = sliderState2.getCoercedValueAsFraction$material3_release();
                float mo55toDpu2uoSUM = drawScope.mo55toDpu2uoSUM(sliderState2.trackHeight$delegate.getFloatValue());
                float mo56toDpu2uoSUM = drawScope.mo56toDpu2uoSUM(0);
                float mo55toDpu2uoSUM2 = drawScope.mo55toDpu2uoSUM(sliderState2.thumbWidth$delegate.getFloatValue());
                long Offset = TsUtil.Offset(0.0f, Offset.m282getYimpl(drawScope.mo390getCenterF1C5BW0()));
                long Offset2 = TsUtil.Offset(Size.m294getWidthimpl(drawScope.mo391getSizeNHjbRc()), Offset.m282getYimpl(drawScope.mo390getCenterF1C5BW0()));
                float mo59toPx0680j_4 = drawScope.mo59toPx0680j_4(mo55toDpu2uoSUM);
                long Offset3 = TsUtil.Offset(((Offset.m281getXimpl(Offset2) - Offset.m281getXimpl(Offset)) * coercedValueAsFraction$material3_release) + Offset.m281getXimpl(Offset), Offset.m282getYimpl(drawScope.mo390getCenterF1C5BW0()));
                long Offset4 = TsUtil.Offset(((Offset.m281getXimpl(Offset2) - Offset.m281getXimpl(Offset)) * 0.0f) + Offset.m281getXimpl(Offset), Offset.m282getYimpl(drawScope.mo390getCenterF1C5BW0()));
                float f14 = 2;
                float f15 = mo59toPx0680j_4 / f14;
                float mo59toPx0680j_42 = drawScope.mo59toPx0680j_4(f1022);
                float f16 = f922;
                if (Float.compare(f16, 0) > 0) {
                    drawScope.mo59toPx0680j_4(mo56toDpu2uoSUM);
                    drawScope.mo59toPx0680j_4(f16);
                    f11 = drawScope.mo59toPx0680j_4(f16) + (drawScope.mo59toPx0680j_4(mo55toDpu2uoSUM2) / f14);
                } else {
                    f11 = 0.0f;
                }
                float m281getXimpl2 = Offset.m281getXimpl(Offset3);
                float m281getXimpl3 = (Offset.m281getXimpl(Offset2) - f11) - f15;
                Function2 function28 = function25;
                if (m281getXimpl2 < m281getXimpl3) {
                    float m281getXimpl4 = Offset.m281getXimpl(Offset3) + f11;
                    float m281getXimpl5 = Offset.m281getXimpl(Offset2);
                    function27 = function28;
                    f12 = mo59toPx0680j_4;
                    SliderDefaults.m224drawTrackPathCx2C_VA(drawScope, TsUtil.Offset(m281getXimpl4, 0.0f), FragmentManager$FragmentIntentSenderContract.Size(m281getXimpl5 - m281getXimpl4, mo59toPx0680j_4), m223trackColorWaAFU9c$material3_release32, mo59toPx0680j_42, f15);
                    if (function27 != null) {
                        function27.invoke(drawScope, new Offset(TsUtil.Offset(m281getXimpl5 - f15, Offset.m282getYimpl(drawScope.mo390getCenterF1C5BW0()))));
                    }
                } else {
                    function27 = function28;
                    f12 = mo59toPx0680j_4;
                }
                float m281getXimpl6 = (Offset.m281getXimpl(Offset3) - f11) - 0.0f;
                if (m281getXimpl6 > f15) {
                    SliderDefaults.m224drawTrackPathCx2C_VA(drawScope, TsUtil.Offset(0.0f, 0.0f), FragmentManager$FragmentIntentSenderContract.Size(m281getXimpl6, f12), m223trackColorWaAFU9c$material3_release222, f15, mo59toPx0680j_42);
                }
                long Offset5 = TsUtil.Offset(Offset.m281getXimpl(Offset) + f15, Offset.m282getYimpl(Offset));
                long Offset6 = TsUtil.Offset(Offset.m281getXimpl(Offset2) - f15, Offset.m282getYimpl(Offset2));
                Offset.m281getXimpl(Offset4);
                Offset.m281getXimpl(Offset4);
                float m281getXimpl7 = Offset.m281getXimpl(Offset3) - f11;
                float m281getXimpl8 = Offset.m281getXimpl(Offset3) + f11;
                int length = fArr2.length;
                int i12 = 0;
                int i13 = 0;
                while (i12 < length) {
                    float f17 = fArr2[i12];
                    int i14 = i13 + 1;
                    if (function27 == null || i13 != fArr2.length - 1) {
                        if (f17 <= coercedValueAsFraction$material3_release && f17 >= 0.0f) {
                            z3 = false;
                            fArr = fArr2;
                            f13 = coercedValueAsFraction$material3_release;
                            float lerp22 = MathHelpersKt.lerp(Float.intBitsToFloat((int) (Offset5 >> 32)), Float.intBitsToFloat((int) (Offset6 >> 32)), f17);
                            i10 = length;
                            i11 = i12;
                            j5 = Offset5;
                            long Offset722 = TsUtil.Offset(Offset.m281getXimpl((Float.floatToRawIntBits(MathHelpersKt.lerp(Float.intBitsToFloat((int) (Offset5 & 4294967295L)), Float.intBitsToFloat((int) (Offset6 & 4294967295L)), f17)) & 4294967295L) | (Float.floatToRawIntBits(lerp22) << 32)), Offset.m282getYimpl(drawScope.mo390getCenterF1C5BW0()));
                            m281getXimpl = Offset.m281getXimpl(Offset722);
                            if (m281getXimpl >= m281getXimpl7 || m281getXimpl > m281getXimpl8) {
                                function3422.invoke(drawScope, new Offset(Offset722), new Color(!z3 ? j322 : j422));
                            }
                        }
                        z3 = true;
                        fArr = fArr2;
                        f13 = coercedValueAsFraction$material3_release;
                        float lerp222 = MathHelpersKt.lerp(Float.intBitsToFloat((int) (Offset5 >> 32)), Float.intBitsToFloat((int) (Offset6 >> 32)), f17);
                        i10 = length;
                        i11 = i12;
                        j5 = Offset5;
                        long Offset7222 = TsUtil.Offset(Offset.m281getXimpl((Float.floatToRawIntBits(MathHelpersKt.lerp(Float.intBitsToFloat((int) (Offset5 & 4294967295L)), Float.intBitsToFloat((int) (Offset6 & 4294967295L)), f17)) & 4294967295L) | (Float.floatToRawIntBits(lerp222) << 32)), Offset.m282getYimpl(drawScope.mo390getCenterF1C5BW0()));
                        m281getXimpl = Offset.m281getXimpl(Offset7222);
                        if (m281getXimpl >= m281getXimpl7) {
                        }
                        function3422.invoke(drawScope, new Offset(Offset7222), new Color(!z3 ? j322 : j422));
                    } else {
                        j5 = Offset5;
                        i11 = i12;
                        fArr = fArr2;
                        f13 = coercedValueAsFraction$material3_release;
                        i10 = length;
                    }
                    i12 = i11 + 1;
                    length = i10;
                    i13 = i14;
                    coercedValueAsFraction$material3_release = f13;
                    Offset5 = j5;
                    fArr2 = fArr;
                }
                return Unit.INSTANCE;
            }
        };
        composerImpl2.updateRememberedValue(function122);
        rememberedValue = function122;
        ImageKt.Canvas(modifier7, (Function1) rememberedValue, composerImpl2, 0);
        modifier8 = modifier6;
        function33 = function32;
        f7 = f4;
        function26 = function25;
        f3 = f5;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }
}
