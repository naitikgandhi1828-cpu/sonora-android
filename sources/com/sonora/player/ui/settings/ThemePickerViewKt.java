package com.sonora.player.ui.settings;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.graphics.Color;
import coil.util.Bitmaps;
import coil.util.Contexts;
import coil.util.ContinuationCallback;
import com.sonora.player.MainActivity$$ExternalSyntheticLambda1;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.ui.browse.BrowseViewsKt$AlbumsView$3;
import com.sonora.player.ui.common.DialogsKt;
import com.sonora.player.ui.common.ListsKt;
import com.sonora.player.ui.common.ListsKt$ThemedRow$1;
import com.sonora.player.ui.common.MenusKt$ThemedMenu$1;
import com.sonora.player.ui.common.SonoraThemeKt;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.common.ThemeManager;
import com.sonora.player.ui.player.QueueViewKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.player.TrackInfoViewKt$$ExternalSyntheticLambda2;
import com.sonora.player.ui.tags.TagsEntryKt$$ExternalSyntheticLambda0;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import sh.calvin.reorderable.ScrollerKt$$ExternalSyntheticLambda0;

/* loaded from: classes.dex */
public abstract class ThemePickerViewKt {
    public static final List accentPicks;

    static {
        Theme.Companion companion = Theme.Companion;
        accentPicks = CollectionsKt__CollectionsKt.listOf((Object[]) new Color[]{new Color(Theme.Companion.m697rgbwmQWz5c$default(companion, 255, 135, 76)), new Color(Theme.Companion.m697rgbwmQWz5c$default(companion, 239, 58, 72)), new Color(Theme.Companion.m697rgbwmQWz5c$default(companion, 255, 68, 173)), new Color(Theme.Companion.m697rgbwmQWz5c$default(companion, 178, 140, 255)), new Color(Theme.Companion.m697rgbwmQWz5c$default(companion, 94, 158, 255)), new Color(Theme.Companion.m697rgbwmQWz5c$default(companion, 38, 198, 218)), new Color(Theme.Companion.m697rgbwmQWz5c$default(companion, 76, 217, 148)), new Color(Theme.Companion.m697rgbwmQWz5c$default(companion, 232, 190, 92))});
    }

    public static final void SwatchRow(String str, Function1 function1, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(1268888681);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(function1) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            OffsetKt.BoxWithConstraints(OffsetKt.m91paddingVpY3zN4(SizeKt.FillWholeMaxWidth, 16, 10), null, false, ThreadMap_jvmKt.rememberComposableLambda(-638031681, new ListsKt$ThemedRow$1(str, 11, function1), composerImpl), composerImpl, 3078, 6);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new TagsEntryKt$$ExternalSyntheticLambda0(str, function1, i, 14);
        }
    }

    public static final void ThemeChoiceRow(Theme theme, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-708576000);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(theme) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            ThemeManager themeManager = (ThemeManager) composerImpl.consume(SonoraThemeKt.LocalThemeManager);
            Theme theme2 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            composerImpl.startReplaceGroup(1383528759);
            boolean changedInstance = ((i2 & 14) == 4) | composerImpl.changedInstance(themeManager);
            Object rememberedValue = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new ScrollerKt$$ExternalSyntheticLambda0(themeManager, 3, theme);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            ListsKt.ThemedRow(null, false, (Function0) rememberedValue, null, null, null, ThreadMap_jvmKt.rememberComposableLambda(639607174, new MenusKt$ThemedMenu$1(theme, themeManager, theme2), composerImpl), composerImpl, 1572864, 59);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MainActivity$$ExternalSyntheticLambda1(i, 7, theme);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ed, code lost:
    
        if (r4 == r3) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ThemePickerView(int i, ComposerImpl composerImpl) {
        Object obj;
        long j;
        composerImpl.startRestartGroup(-1477850843);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            ThemeManager themeManager = (ThemeManager) composerImpl.consume(SonoraThemeKt.LocalThemeManager);
            composerImpl.startReplaceGroup(805564734);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj2 = Composer$Companion.Empty;
            NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
            if (rememberedValue == obj2) {
                themeManager.getClass();
                int i2 = Color.$r8$clinit;
                AppSettings appSettings = themeManager.settings;
                Color fromHex = Contexts.fromHex(appSettings.getCustomAccentHex());
                if (fromHex != null) {
                    j = fromHex.value;
                } else {
                    Theme.Companion companion = Theme.Companion;
                    j = Theme.Companion.named(appSettings.getThemeID()).accent;
                }
                rememberedValue = AnchoredGroupPath.mutableStateOf(new Color(j), neverEqualPolicy);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            MutableState mutableState = (MutableState) rememberedValue;
            Object m = ErrorCode$EnumUnboxingLocalUtility.m(805568021, composerImpl, false);
            if (m == obj2) {
                m = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, neverEqualPolicy);
                composerImpl.updateRememberedValue(m);
            }
            MutableState mutableState2 = (MutableState) m;
            composerImpl.end(false);
            themeManager.getClass();
            int i3 = Color.$r8$clinit;
            Color fromHex2 = Contexts.fromHex(themeManager.settings.getCustomAccentHex());
            Bitmaps.m661ThemedScaffoldFItCLgY("Theme", null, false, null, null, null, null, null, 0L, ThreadMap_jvmKt.rememberComposableLambda(2053319395, new BrowseViewsKt$AlbumsView$3(fromHex2, themeManager, mutableState, mutableState2, 7), composerImpl), composerImpl, 805306374, 510);
            if (((Boolean) mutableState2.getValue()).booleanValue()) {
                long j2 = fromHex2 != null ? fromHex2.value : ((Color) mutableState.getValue()).value;
                composerImpl.startReplaceGroup(805622941);
                boolean changedInstance = composerImpl.changedInstance(themeManager);
                Object rememberedValue2 = composerImpl.rememberedValue();
                if (changedInstance) {
                    obj = obj2;
                } else {
                    obj = obj2;
                }
                rememberedValue2 = new ContinuationCallback(themeManager, 2, mutableState);
                composerImpl.updateRememberedValue(rememberedValue2);
                Function1 function1 = (Function1) rememberedValue2;
                Object m2 = ErrorCode$EnumUnboxingLocalUtility.m(805627311, composerImpl, false);
                if (m2 == obj) {
                    m2 = new TrackInfoViewKt$$ExternalSyntheticLambda2(mutableState2, 12);
                    composerImpl.updateRememberedValue(m2);
                }
                composerImpl.end(false);
                DialogsKt.m688ColorPickerDialogyWKOrZg(j2, function1, (Function0) m2, "Accent", null, composerImpl, 3456);
            }
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new QueueViewKt$$ExternalSyntheticLambda0(i, 22);
        }
    }
}
