package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.material3.tokens.ElevationTokens;
import androidx.compose.material3.tokens.ListTokens;
import androidx.compose.material3.tokens.MenuTokens;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;

/* loaded from: classes.dex */
public abstract class MenuDefaults {
    public static final PaddingValuesImpl DropdownMenuItemContentPadding;

    static {
        float f = ElevationTokens.Level0;
        float f2 = MenuTokens.ContainerElevation;
        float f3 = MenuKt.DropdownMenuItemHorizontalPadding;
        float f4 = 0;
        DropdownMenuItemContentPadding = new PaddingValuesImpl(f3, f4, f3, f4);
    }

    /* renamed from: itemColors-5tl4gsc, reason: not valid java name */
    public static MenuItemColors m211itemColors5tl4gsc(long j, long j2, long j3, long j4, long j5, long j6, ComposerImpl composerImpl, int i) {
        long j7;
        long Color;
        long Color2;
        long Color3;
        long j8 = (i & 4) != 0 ? Color.Unspecified : j3;
        long j9 = (i & 8) != 0 ? Color.Unspecified : j4;
        long j10 = (i & 16) != 0 ? Color.Unspecified : j5;
        long j11 = (i & 32) != 0 ? Color.Unspecified : j6;
        ColorScheme colorScheme = (ColorScheme) composerImpl.consume(ColorSchemeKt.LocalColorScheme);
        MenuItemColors menuItemColors = colorScheme.defaultMenuItemColorsCached;
        if (menuItemColors == null) {
            long fromToken = ColorSchemeKt.fromToken(colorScheme, ListTokens.ListItemLabelTextColor);
            long fromToken2 = ColorSchemeKt.fromToken(colorScheme, ListTokens.ListItemLeadingIconColor);
            long fromToken3 = ColorSchemeKt.fromToken(colorScheme, ListTokens.ListItemTrailingIconColor);
            j7 = j11;
            Color = ColorKt.Color(Color.m319getRedimpl(r6), Color.m318getGreenimpl(r6), Color.m316getBlueimpl(r6), ListTokens.ListItemDisabledLabelTextOpacity, Color.m317getColorSpaceimpl(ColorSchemeKt.fromToken(colorScheme, ListTokens.ListItemDisabledLabelTextColor)));
            Color2 = ColorKt.Color(Color.m319getRedimpl(r6), Color.m318getGreenimpl(r6), Color.m316getBlueimpl(r6), ListTokens.ListItemDisabledLeadingIconOpacity, Color.m317getColorSpaceimpl(ColorSchemeKt.fromToken(colorScheme, ListTokens.ListItemDisabledLeadingIconColor)));
            Color3 = ColorKt.Color(Color.m319getRedimpl(r6), Color.m318getGreenimpl(r6), Color.m316getBlueimpl(r6), ListTokens.ListItemDisabledTrailingIconOpacity, Color.m317getColorSpaceimpl(ColorSchemeKt.fromToken(colorScheme, ListTokens.ListItemDisabledTrailingIconColor)));
            menuItemColors = new MenuItemColors(fromToken, fromToken2, fromToken3, Color, Color2, Color3);
            colorScheme.defaultMenuItemColorsCached = menuItemColors;
        } else {
            j7 = j11;
        }
        long j12 = j != 16 ? j : menuItemColors.textColor;
        long j13 = j2 != 16 ? j2 : menuItemColors.leadingIconColor;
        if (j8 == 16) {
            j8 = menuItemColors.trailingIconColor;
        }
        long j14 = j8;
        if (j9 == 16) {
            j9 = menuItemColors.disabledTextColor;
        }
        long j15 = j9;
        if (j10 == 16) {
            j10 = menuItemColors.disabledLeadingIconColor;
        }
        long j16 = j7;
        return new MenuItemColors(j12, j13, j14, j15, j10, j16 != 16 ? j16 : menuItemColors.disabledTrailingIconColor);
    }
}
