package androidx.compose.material3;

import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.material3.tokens.ColorLightTokens;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.ui.graphics.Color;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public abstract class ColorSchemeKt {
    public static final StaticProvidableCompositionLocal LocalColorScheme = new StaticProvidableCompositionLocal(ShapesKt$LocalShapes$1.INSTANCE$1);
    public static final StaticProvidableCompositionLocal LocalTonalElevationEnabled = new StaticProvidableCompositionLocal(ShapesKt$LocalShapes$1.INSTANCE$2);

    /* renamed from: contentColorFor-ek8zF_U, reason: not valid java name */
    public static final long m204contentColorForek8zF_U(long j, ComposerImpl composerImpl) {
        long j2;
        composerImpl.startReplaceGroup(-1680936624);
        ColorScheme colorScheme = (ColorScheme) composerImpl.consume(LocalColorScheme);
        if (Color.m314equalsimpl0(j, colorScheme.primary)) {
            j2 = colorScheme.onPrimary;
        } else if (Color.m314equalsimpl0(j, colorScheme.secondary)) {
            j2 = colorScheme.onSecondary;
        } else if (Color.m314equalsimpl0(j, colorScheme.tertiary)) {
            j2 = colorScheme.onTertiary;
        } else if (Color.m314equalsimpl0(j, colorScheme.background)) {
            j2 = colorScheme.onBackground;
        } else if (Color.m314equalsimpl0(j, colorScheme.error)) {
            j2 = colorScheme.onError;
        } else if (Color.m314equalsimpl0(j, colorScheme.primaryContainer)) {
            j2 = colorScheme.onPrimaryContainer;
        } else if (Color.m314equalsimpl0(j, colorScheme.secondaryContainer)) {
            j2 = colorScheme.onSecondaryContainer;
        } else if (Color.m314equalsimpl0(j, colorScheme.tertiaryContainer)) {
            j2 = colorScheme.onTertiaryContainer;
        } else if (Color.m314equalsimpl0(j, colorScheme.errorContainer)) {
            j2 = colorScheme.onErrorContainer;
        } else if (Color.m314equalsimpl0(j, colorScheme.inverseSurface)) {
            j2 = colorScheme.inverseOnSurface;
        } else {
            boolean m314equalsimpl0 = Color.m314equalsimpl0(j, colorScheme.surface);
            long j3 = colorScheme.onSurface;
            if (!m314equalsimpl0) {
                if (Color.m314equalsimpl0(j, colorScheme.surfaceVariant)) {
                    j2 = colorScheme.onSurfaceVariant;
                } else if (!Color.m314equalsimpl0(j, colorScheme.surfaceBright) && !Color.m314equalsimpl0(j, colorScheme.surfaceContainer) && !Color.m314equalsimpl0(j, colorScheme.surfaceContainerHigh) && !Color.m314equalsimpl0(j, colorScheme.surfaceContainerHighest) && !Color.m314equalsimpl0(j, colorScheme.surfaceContainerLow) && !Color.m314equalsimpl0(j, colorScheme.surfaceContainerLowest)) {
                    int i = Color.$r8$clinit;
                    j2 = Color.Unspecified;
                }
            }
            j2 = j3;
        }
        if (j2 == 16) {
            j2 = ((Color) composerImpl.consume(ContentColorKt.LocalContentColor)).value;
        }
        composerImpl.end(false);
        return j2;
    }

    public static final long fromToken(ColorScheme colorScheme, int i) {
        switch (Transition$$ExternalSyntheticOutline0.ordinal(i)) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return colorScheme.background;
            case 1:
                return colorScheme.error;
            case 2:
                return colorScheme.errorContainer;
            case 3:
                return colorScheme.inverseOnSurface;
            case 4:
                return colorScheme.inversePrimary;
            case OffsetKt.Right /* 5 */:
                return colorScheme.inverseSurface;
            case OffsetKt.End /* 6 */:
                return colorScheme.onBackground;
            case 7:
                return colorScheme.onError;
            case 8:
                return colorScheme.onErrorContainer;
            case OffsetKt.Start /* 9 */:
                return colorScheme.onPrimary;
            case OffsetKt.Left /* 10 */:
                return colorScheme.onPrimaryContainer;
            case 11:
            case 12:
            case OffsetKt.Horizontal /* 15 */:
            case 16:
            case 21:
            case 22:
            case 27:
            case 28:
            case 32:
            case 33:
            default:
                return Color.Unspecified;
            case 13:
                return colorScheme.onSecondary;
            case 14:
                return colorScheme.onSecondaryContainer;
            case 17:
                return colorScheme.onSurface;
            case 18:
                return colorScheme.onSurfaceVariant;
            case 19:
                return colorScheme.onTertiary;
            case 20:
                return colorScheme.onTertiaryContainer;
            case 23:
                return colorScheme.outline;
            case 24:
                return colorScheme.outlineVariant;
            case 25:
                return colorScheme.primary;
            case 26:
                return colorScheme.primaryContainer;
            case 29:
                return colorScheme.scrim;
            case 30:
                return colorScheme.secondary;
            case 31:
                return colorScheme.secondaryContainer;
            case 34:
                return colorScheme.surface;
            case 35:
                return colorScheme.surfaceBright;
            case 36:
                return colorScheme.surfaceContainer;
            case 37:
                return colorScheme.surfaceContainerHigh;
            case 38:
                return colorScheme.surfaceContainerHighest;
            case 39:
                return colorScheme.surfaceContainerLow;
            case 40:
                return colorScheme.surfaceContainerLowest;
            case 41:
                return colorScheme.surfaceDim;
            case 42:
                return colorScheme.surfaceTint;
            case 43:
                return colorScheme.surfaceVariant;
            case 44:
                return colorScheme.tertiary;
            case 45:
                return colorScheme.tertiaryContainer;
        }
    }

    public static final long getValue(int i, ComposerImpl composerImpl) {
        return fromToken((ColorScheme) composerImpl.consume(LocalColorScheme), i);
    }

    /* renamed from: lightColorScheme-C-Xl9yA$default, reason: not valid java name */
    public static ColorScheme m205lightColorSchemeCXl9yA$default() {
        long j = ColorLightTokens.Primary;
        return new ColorScheme(j, ColorLightTokens.OnPrimary, ColorLightTokens.PrimaryContainer, ColorLightTokens.OnPrimaryContainer, ColorLightTokens.InversePrimary, ColorLightTokens.Secondary, ColorLightTokens.OnSecondary, ColorLightTokens.SecondaryContainer, ColorLightTokens.OnSecondaryContainer, ColorLightTokens.Tertiary, ColorLightTokens.OnTertiary, ColorLightTokens.TertiaryContainer, ColorLightTokens.OnTertiaryContainer, ColorLightTokens.Background, ColorLightTokens.OnBackground, ColorLightTokens.Surface, ColorLightTokens.OnSurface, ColorLightTokens.SurfaceVariant, ColorLightTokens.OnSurfaceVariant, j, ColorLightTokens.InverseSurface, ColorLightTokens.InverseOnSurface, ColorLightTokens.Error, ColorLightTokens.OnError, ColorLightTokens.ErrorContainer, ColorLightTokens.OnErrorContainer, ColorLightTokens.Outline, ColorLightTokens.OutlineVariant, ColorLightTokens.Scrim, ColorLightTokens.SurfaceBright, ColorLightTokens.SurfaceDim, ColorLightTokens.SurfaceContainer, ColorLightTokens.SurfaceContainerHigh, ColorLightTokens.SurfaceContainerHighest, ColorLightTokens.SurfaceContainerLow, ColorLightTokens.SurfaceContainerLowest);
    }
}
