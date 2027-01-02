package com.sonora.player.ui.common;

import android.content.Context;
import android.provider.Settings;
import android.view.View;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.tokens.ColorDarkTokens;
import androidx.compose.material3.tokens.TypographyTokens;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.unit.Dp;
import coil.decode.BitmapFactoryDecoder$$ExternalSyntheticLambda0;
import coil.network.HttpException;
import coil.util.Contexts;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.settings.FontStyle;
import com.sonora.player.ui.browse.RootViewKt$RootView$6$1$1;
import com.sonora.player.ui.dsp.DSPHomeViewKt$$ExternalSyntheticLambda22;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class SonoraThemeKt {
    public static final StaticProvidableCompositionLocal LocalTheme = new StaticProvidableCompositionLocal(new Toasts$$ExternalSyntheticLambda0(9));
    public static final StaticProvidableCompositionLocal LocalThemeManager = new StaticProvidableCompositionLocal(new Toasts$$ExternalSyntheticLambda0(11));
    public static final StaticProvidableCompositionLocal LocalAppFontFamily = new StaticProvidableCompositionLocal(new Toasts$$ExternalSyntheticLambda0(12));
    public static final DynamicProvidableCompositionLocal LocalMiniPlayerClearance = new DynamicProvidableCompositionLocal(NeverEqualPolicy.INSTANCE$3, new Toasts$$ExternalSyntheticLambda0(13));
    public static final StaticProvidableCompositionLocal LocalBackAction = new StaticProvidableCompositionLocal(new Toasts$$ExternalSyntheticLambda0(14));
    public static final StaticProvidableCompositionLocal LocalDismiss = new StaticProvidableCompositionLocal(new Toasts$$ExternalSyntheticLambda0(15));
    public static final SynchronizedLazyImpl roundedFamily$delegate = ResultKt.lazy(new Toasts$$ExternalSyntheticLambda0(16));

    public static final void SonoraTheme(ThemeManager themes, boolean z, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i) {
        int i2;
        Object obj;
        long Color;
        long Color2;
        long Color3;
        FontFamily fontFamily;
        boolean z2;
        Intrinsics.checkNotNullParameter(themes, "themes");
        composerImpl.startRestartGroup(-982372338);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(themes) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i & 384) == 0) {
            i3 |= composerImpl.changedInstance(composableLambdaImpl) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            z2 = z;
        } else {
            Theme theme = themes.getTheme();
            FontStyle fontStyle = (FontStyle) themes.settings.fontStyle$delegate.getValue(AppSettings.$$delegatedProperties[98]);
            composerImpl.startReplaceGroup(-1462214968);
            boolean changed = composerImpl.changed(fontStyle);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj2 = Composer$Companion.Empty;
            if (changed || rememberedValue == obj2) {
                Intrinsics.checkNotNullParameter(fontStyle, "<this>");
                int ordinal = fontStyle.ordinal();
                if (ordinal == 0) {
                    obj = FontFamily.Default;
                } else if (ordinal == 1) {
                    obj = (FontFamily) roundedFamily$delegate.getValue();
                } else if (ordinal == 2) {
                    obj = FontFamily.Serif;
                } else {
                    if (ordinal != 3) {
                        throw new HttpException();
                    }
                    obj = FontFamily.Monospace;
                }
                rememberedValue = obj;
                composerImpl.updateRememberedValue(rememberedValue);
            }
            FontFamily fontFamily2 = (FontFamily) rememberedValue;
            composerImpl.end(false);
            composerImpl.startReplaceGroup(-1462212987);
            boolean changed2 = composerImpl.changed(theme);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changed2 || rememberedValue2 == obj2) {
                Intrinsics.checkNotNullParameter(theme, "<this>");
                long j = theme.accent;
                long m665getContentOnTop8_81llA = Contexts.m665getContentOnTop8_81llA(j);
                Color = ColorKt.Color(Color.m319getRedimpl(j), Color.m318getGreenimpl(j), Color.m316getBlueimpl(j), 0.16f, Color.m317getColorSpaceimpl(j));
                long j2 = theme.surface;
                long m323compositeOverOWjLjI = ColorKt.m323compositeOverOWjLjI(Color, j2);
                if (theme.isDark) {
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = ColorSchemeKt.LocalColorScheme;
                    int i4 = ColorDarkTokens.$r8$clinit;
                } else {
                    ColorSchemeKt.m205lightColorSchemeCXl9yA$default();
                }
                long j3 = theme.accentSecondary;
                long m665getContentOnTop8_81llA2 = Contexts.m665getContentOnTop8_81llA(j3);
                long j4 = theme.accentSecondary;
                long m665getContentOnTop8_81llA3 = Contexts.m665getContentOnTop8_81llA(j4);
                long j5 = Color.Transparent;
                long destructive = Contexts.getDestructive(theme);
                long j6 = Color.White;
                Color2 = ColorKt.Color(Color.m319getRedimpl(r14), Color.m318getGreenimpl(r14), Color.m316getBlueimpl(r14), 0.16f, Color.m317getColorSpaceimpl(Contexts.getDestructive(theme)));
                long m323compositeOverOWjLjI2 = ColorKt.m323compositeOverOWjLjI(Color2, j2);
                long destructive2 = Contexts.getDestructive(theme);
                Color3 = ColorKt.Color(Color.m319getRedimpl(r2), Color.m318getGreenimpl(r2), Color.m316getBlueimpl(r2), 0.5f, Color.m317getColorSpaceimpl(theme.textSecondary));
                long m323compositeOverOWjLjI3 = ColorKt.m323compositeOverOWjLjI(Color3, theme.background);
                long j7 = Color.Black;
                long j8 = theme.background;
                long j9 = theme.surface;
                long j10 = theme.accent;
                fontFamily = fontFamily2;
                long j11 = theme.textPrimary;
                long j12 = theme.surfaceElevated;
                Object colorScheme = new ColorScheme(j10, m665getContentOnTop8_81llA, m323compositeOverOWjLjI, j10, j3, j3, m665getContentOnTop8_81llA2, m323compositeOverOWjLjI, j11, j4, m665getContentOnTop8_81llA3, j12, j11, j8, j11, j9, j11, j12, theme.textSecondary, j5, j11, j8, destructive, j6, m323compositeOverOWjLjI2, destructive2, m323compositeOverOWjLjI3, theme.separator, j7, j12, j8, j9, j12, j12, j9, j8);
                composerImpl.updateRememberedValue(colorScheme);
                rememberedValue2 = colorScheme;
            } else {
                fontFamily = fontFamily2;
            }
            ColorScheme colorScheme2 = (ColorScheme) rememberedValue2;
            composerImpl.end(false);
            composerImpl.startReplaceGroup(-1462210967);
            boolean changed3 = composerImpl.changed(fontFamily);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changed3 || rememberedValue3 == obj2) {
                Object typography = new Typography(TextStyle.m530copyp1EtxEg$default(TypographyTokens.DisplayLarge, 0L, 0L, null, fontFamily, null, 0L, 0, 0L, null, null, 16777183), TextStyle.m530copyp1EtxEg$default(TypographyTokens.DisplayMedium, 0L, 0L, null, fontFamily, null, 0L, 0, 0L, null, null, 16777183), TextStyle.m530copyp1EtxEg$default(TypographyTokens.DisplaySmall, 0L, 0L, null, fontFamily, null, 0L, 0, 0L, null, null, 16777183), TextStyle.m530copyp1EtxEg$default(TypographyTokens.HeadlineLarge, 0L, 0L, null, fontFamily, null, 0L, 0, 0L, null, null, 16777183), TextStyle.m530copyp1EtxEg$default(TypographyTokens.HeadlineMedium, 0L, 0L, null, fontFamily, null, 0L, 0, 0L, null, null, 16777183), TextStyle.m530copyp1EtxEg$default(TypographyTokens.HeadlineSmall, 0L, 0L, null, fontFamily, null, 0L, 0, 0L, null, null, 16777183), TextStyle.m530copyp1EtxEg$default(TypographyTokens.TitleLarge, 0L, 0L, null, fontFamily, null, 0L, 0, 0L, null, null, 16777183), TextStyle.m530copyp1EtxEg$default(TypographyTokens.TitleMedium, 0L, 0L, null, fontFamily, null, 0L, 0, 0L, null, null, 16777183), TextStyle.m530copyp1EtxEg$default(TypographyTokens.TitleSmall, 0L, 0L, null, fontFamily, null, 0L, 0, 0L, null, null, 16777183), TextStyle.m530copyp1EtxEg$default(TypographyTokens.BodyLarge, 0L, 0L, null, fontFamily, null, 0L, 0, 0L, null, null, 16777183), TextStyle.m530copyp1EtxEg$default(TypographyTokens.BodyMedium, 0L, 0L, null, fontFamily, null, 0L, 0, 0L, null, null, 16777183), TextStyle.m530copyp1EtxEg$default(TypographyTokens.BodySmall, 0L, 0L, null, fontFamily, null, 0L, 0, 0L, null, null, 16777183), TextStyle.m530copyp1EtxEg$default(TypographyTokens.LabelLarge, 0L, 0L, null, fontFamily, null, 0L, 0, 0L, null, null, 16777183), TextStyle.m530copyp1EtxEg$default(TypographyTokens.LabelMedium, 0L, 0L, null, fontFamily, null, 0L, 0, 0L, null, null, 16777183), TextStyle.m530copyp1EtxEg$default(TypographyTokens.LabelSmall, 0L, 0L, null, fontFamily, null, 0L, 0, 0L, null, null, 16777183));
                composerImpl.updateRememberedValue(typography);
                rememberedValue3 = typography;
            }
            Typography typography2 = (Typography) rememberedValue3;
            composerImpl.end(false);
            Object obj3 = (View) composerImpl.consume(AndroidCompositionLocals_androidKt.LocalView);
            composerImpl.startReplaceGroup(-1462207948);
            boolean changedInstance = composerImpl.changedInstance(obj3);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue4 == obj2) {
                rememberedValue4 = new BitmapFactoryDecoder$$ExternalSyntheticLambda0(11, obj3);
                composerImpl.updateRememberedValue(rememberedValue4);
            }
            composerImpl.end(false);
            AnchoredGroupPath.SideEffect((Function0) rememberedValue4, composerImpl);
            composerImpl.startReplaceGroup(-1462206981);
            SystemBarIcons(0, composerImpl, !theme.isDark);
            composerImpl.end(false);
            AnchoredGroupPath.CompositionLocalProvider(new ProvidedValue[]{LocalThemeManager.defaultProvidedValue$runtime_release(themes), LocalTheme.defaultProvidedValue$runtime_release(theme), LocalAppFontFamily.defaultProvidedValue$runtime_release(fontFamily)}, ThreadMap_jvmKt.rememberComposableLambda(-230431538, new RootViewKt$RootView$6$1$1(colorScheme2, typography2, theme, composableLambdaImpl, 1), composerImpl), composerImpl, 56);
            z2 = true;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DialogsKt$$ExternalSyntheticLambda4(themes, z2, composableLambdaImpl, i, 2);
        }
    }

    public static final void SystemBarIcons(int i, ComposerImpl composerImpl, boolean z) {
        int i2;
        composerImpl.startRestartGroup(-1318074654);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            View view = (View) composerImpl.consume(AndroidCompositionLocals_androidKt.LocalView);
            if (view.isInEditMode()) {
                RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.block = new DSPHomeViewKt$$ExternalSyntheticLambda22(i, 3, z);
                    return;
                }
                return;
            }
            composerImpl.startReplaceGroup(1673197806);
            boolean changedInstance = ((i2 & 14) == 4) | composerImpl.changedInstance(view);
            Object rememberedValue = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new MenuBuilder$$ExternalSyntheticLambda0(3, view, z);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            AnchoredGroupPath.SideEffect((Function0) rememberedValue, composerImpl);
        }
        RecomposeScopeImpl endRestartGroup2 = composerImpl.endRestartGroup();
        if (endRestartGroup2 != null) {
            endRestartGroup2.block = new DSPHomeViewKt$$ExternalSyntheticLambda22(i, 2, z);
        }
    }

    public static final Modifier miniPlayerClearance(ComposerImpl composerImpl, Modifier modifier) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        composerImpl.startReplaceGroup(-179937172);
        Modifier m94paddingqDBjuR0$default = OffsetKt.m94paddingqDBjuR0$default(modifier, 0.0f, 0.0f, 0.0f, ((Dp) composerImpl.consume(LocalMiniPlayerClearance)).value, 7);
        composerImpl.end(false);
        return m94paddingqDBjuR0$default;
    }

    public static final boolean rememberReduceMotion(ComposerImpl composerImpl) {
        Object createFailure;
        composerImpl.startReplaceGroup(-1951718647);
        Context context = (Context) composerImpl.consume(AndroidCompositionLocals_androidKt.LocalContext);
        composerImpl.startReplaceGroup(-1513266584);
        boolean changed = composerImpl.changed(context);
        Object rememberedValue = composerImpl.rememberedValue();
        if (changed || rememberedValue == Composer$Companion.Empty) {
            try {
                createFailure = Boolean.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) == 0.0f);
            } catch (Throwable th) {
                createFailure = ResultKt.createFailure(th);
            }
            Object obj = Boolean.FALSE;
            if (createFailure instanceof Result.Failure) {
                createFailure = obj;
            }
            rememberedValue = (Boolean) createFailure;
            composerImpl.updateRememberedValue(rememberedValue);
        }
        boolean booleanValue = ((Boolean) rememberedValue).booleanValue();
        composerImpl.end(false);
        composerImpl.end(false);
        return booleanValue;
    }
}
