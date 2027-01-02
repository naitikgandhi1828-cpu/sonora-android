package com.sonora.player.ui.settings;

import android.content.Context;
import androidx.collection.internal.Lock;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.ClearAndSetSemanticsElement;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Density;
import coil.ImageLoaders;
import coil.memory.RealStrongMemoryCache;
import coil.size.Dimension;
import coil.util.Bitmaps;
import coil.util.Collections;
import com.sonora.player.App;
import com.sonora.player.MainActivity$$ExternalSyntheticLambda0;
import com.sonora.player.core.AppIcon;
import com.sonora.player.core.AppIcons;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.ui.browse.BrowseViewsKt$AlbumDetailScreen$3;
import com.sonora.player.ui.browse.SearchViewKt$SearchView$3;
import com.sonora.player.ui.common.DialogsKt;
import com.sonora.player.ui.common.ListsKt$ThemedRow$1;
import com.sonora.player.ui.common.SonoraThemeKt;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.player.QueueViewKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.player.TrackInfoViewKt$$ExternalSyntheticLambda2;
import com.sonora.player.ui.tags.TagsEntryKt$$ExternalSyntheticLambda0;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public abstract class AppIconPickerViewKt {
    public static final float thumbnailSize = 72;

    public static final void AppIconPickerView(int i, ComposerImpl composerImpl) {
        composerImpl.startRestartGroup(-1136793531);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            AppSettings settings = App.getSettings();
            Context applicationContext = ((Context) composerImpl.consume(AndroidCompositionLocals_androidKt.LocalContext)).getApplicationContext();
            composerImpl.startReplaceGroup(1322645126);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
            if (rememberedValue == obj) {
                List list = AppIcons.all;
                rememberedValue = AnchoredGroupPath.mutableStateOf(AppIcons.named((String) settings.appIconId$delegate.getValue(AppSettings.$$delegatedProperties[92])).id, neverEqualPolicy);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            MutableState mutableState = (MutableState) rememberedValue;
            Object m = ErrorCode$EnumUnboxingLocalUtility.m(1322647989, composerImpl, false);
            RealStrongMemoryCache realStrongMemoryCache = settings.appIconDark$delegate;
            if (m == obj) {
                Boolean bool = (Boolean) realStrongMemoryCache.getValue(AppSettings.$$delegatedProperties[93]);
                bool.getClass();
                m = AnchoredGroupPath.mutableStateOf(bool, neverEqualPolicy);
                composerImpl.updateRememberedValue(m);
            }
            MutableState mutableState2 = (MutableState) m;
            Object m2 = ErrorCode$EnumUnboxingLocalUtility.m(1322652373, composerImpl, false);
            if (m2 == obj) {
                Boolean bool2 = (Boolean) realStrongMemoryCache.getValue(AppSettings.$$delegatedProperties[93]);
                bool2.getClass();
                m2 = AnchoredGroupPath.mutableStateOf(bool2, neverEqualPolicy);
                composerImpl.updateRememberedValue(m2);
            }
            MutableState mutableState3 = (MutableState) m2;
            Object m3 = ErrorCode$EnumUnboxingLocalUtility.m(1322654726, composerImpl, false);
            if (m3 == obj) {
                m3 = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, neverEqualPolicy);
                composerImpl.updateRememberedValue(m3);
            }
            MutableState mutableState4 = (MutableState) m3;
            Object m4 = ErrorCode$EnumUnboxingLocalUtility.m(1322656550, composerImpl, false);
            if (m4 == obj) {
                m4 = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, neverEqualPolicy);
                composerImpl.updateRememberedValue(m4);
            }
            MutableState mutableState5 = (MutableState) m4;
            Object m5 = ErrorCode$EnumUnboxingLocalUtility.m(1322658286, composerImpl, false);
            if (m5 == obj) {
                m5 = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
                composerImpl.updateRememberedValue(m5);
            }
            MutableState mutableState6 = (MutableState) m5;
            composerImpl.end(false);
            Unit unit = Unit.INSTANCE;
            composerImpl.startReplaceGroup(1322660638);
            boolean changedInstance = composerImpl.changedInstance(applicationContext);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue2 == obj) {
                rememberedValue2 = new AppIconPickerViewKt$AppIconPickerView$1$1(applicationContext, mutableState, mutableState2, mutableState4, mutableState3, null);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            AnchoredGroupPath.LaunchedEffect(composerImpl, unit, (Function2) rememberedValue2);
            composerImpl.startReplaceGroup(1322672182);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (rememberedValue3 == obj) {
                rememberedValue3 = new SnapshotStateMap();
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            SnapshotStateMap snapshotStateMap = (SnapshotStateMap) rememberedValue3;
            composerImpl.end(false);
            int mo53roundToPx0680j_4 = ((Density) composerImpl.consume(CompositionLocalsKt.LocalDensity)).mo53roundToPx0680j_4(thumbnailSize);
            Boolean valueOf = Boolean.valueOf(((Boolean) mutableState3.getValue()).booleanValue());
            Integer valueOf2 = Integer.valueOf(mo53roundToPx0680j_4);
            composerImpl.startReplaceGroup(1322677888);
            boolean changedInstance2 = composerImpl.changedInstance(applicationContext) | composerImpl.changed(mo53roundToPx0680j_4);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (changedInstance2 || rememberedValue4 == obj) {
                rememberedValue4 = new AppIconPickerViewKt$AppIconPickerView$2$1(applicationContext, snapshotStateMap, mutableState3, mo53roundToPx0680j_4, null);
                composerImpl.updateRememberedValue(rememberedValue4);
            }
            composerImpl.end(false);
            AnchoredGroupPath.LaunchedEffect(valueOf, valueOf2, (Function2) rememberedValue4, composerImpl);
            Bitmaps.m661ThemedScaffoldFItCLgY("App Icon", null, false, null, null, null, null, ThreadMap_jvmKt.rememberComposableLambda(-456703302, new SearchViewKt$SearchView$3(mutableState3, mutableState4, 1), composerImpl), 0L, ThreadMap_jvmKt.rememberComposableLambda(194263811, new BrowseViewsKt$AlbumDetailScreen$3(theme, mutableState3, mutableState2, mutableState, snapshotStateMap, applicationContext, settings, mutableState5, mutableState6, 2), composerImpl), composerImpl, 817889286, 382);
            String str = (String) mutableState6.getValue();
            if (str != null) {
                composerImpl.startReplaceGroup(-529902955);
                Object rememberedValue5 = composerImpl.rememberedValue();
                if (rememberedValue5 == obj) {
                    rememberedValue5 = new TrackInfoViewKt$$ExternalSyntheticLambda2(mutableState6, 6);
                    composerImpl.updateRememberedValue(rememberedValue5);
                }
                composerImpl.end(false);
                DialogsKt.ThemedAlert("App Icon", str, null, (Function0) rememberedValue5, composerImpl, 3078, 4);
            }
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new QueueViewKt$$ExternalSyntheticLambda0(i, 10);
        }
    }

    public static final void IconCell(AppIcon appIcon, AndroidImageBitmap androidImageBitmap, boolean z, boolean z2, Modifier modifier, Function0 function0, ComposerImpl composerImpl, int i) {
        int i2;
        int i3;
        long j;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1;
        Modifier.Companion companion;
        Theme theme;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12;
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1;
        int i4;
        Theme theme2;
        int i5;
        composerImpl.startRestartGroup(704118864);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(appIcon) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(androidImageBitmap) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changed(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImpl.changed(modifier) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImpl.changedInstance(function0) ? 131072 : 65536;
        }
        if ((74899 & i2) == 74898 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme3 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            RoundedCornerShape m129RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(14);
            Modifier clip = ClipKt.clip(modifier, m129RoundedCornerShape0680j_4);
            long j2 = theme3.surface;
            Lock lock = ColorKt.RectangleShape;
            Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(clip, j2, lock);
            float f = 2;
            if (z) {
                i3 = i2;
                j = theme3.accent;
            } else {
                i3 = i2;
                j = Color.Transparent;
            }
            Modifier m38clickableXHw0xAI$default = ImageKt.m38clickableXHw0xAI$default(ImageKt.m35borderxT4_qwU(m34backgroundbw27NRU, f, j, m129RoundedCornerShape0680j_4), z2, null, null, function0, 6);
            composerImpl.startReplaceGroup(1743765587);
            int i6 = i3;
            boolean z3 = ((i6 & 896) == 256) | ((i6 & 14) == 4);
            Object rememberedValue = composerImpl.rememberedValue();
            if (z3 || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new MainActivity$$ExternalSyntheticLambda0(1, appIcon, z);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            AtomicInteger atomicInteger = SemanticsModifierKt.lastIdentifier;
            Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(m38clickableXHw0xAI$default.then(new ClearAndSetSemanticsElement((Function1) rememberedValue)), 8, 12);
            BiasAlignment.Horizontal horizontal = Alignment.Companion.CenterHorizontally;
            Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(9), horizontal, composerImpl, 54);
            int i7 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m91paddingVpY3zN4);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$12);
            } else {
                composerImpl.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetMeasurePolicy;
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, composeUiNode$Companion$SetModifier$13);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$14);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i7))) {
                Scale$$ExternalSyntheticOutline0.m(i7, composerImpl, i7, composeUiNode$Companion$SetModifier$15);
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$16 = ComposeUiNode.Companion.SetModifier;
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, composeUiNode$Companion$SetModifier$16);
            float f2 = 16;
            RoundedCornerShape m129RoundedCornerShape0680j_42 = RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(f2);
            Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
            Modifier m35borderxT4_qwU = ImageKt.m35borderxT4_qwU(ImageKt.m34backgroundbw27NRU(ClipKt.clip(SizeKt.m103size3ABfNKs(companion2, thumbnailSize), m129RoundedCornerShape0680j_42), theme3.surfaceElevated, lock), (float) 0.5d, theme3.separator, m129RoundedCornerShape0680j_42);
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int i8 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, m35borderxT4_qwU);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$12);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$13);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$14);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i8))) {
                Scale$$ExternalSyntheticOutline0.m(i8, composerImpl, i8, composeUiNode$Companion$SetModifier$15);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, composeUiNode$Companion$SetModifier$16);
            composerImpl.startReplaceGroup(82150598);
            if (androidImageBitmap != null) {
                composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$14;
                companion = companion2;
                i4 = 4;
                theme = theme3;
                composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$15;
                layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$12;
                ImageKt.m33Image5hnEew(androidImageBitmap, SizeKt.FillWholeMaxSize, null, 3, composerImpl, ((i6 >> 3) & 14) | 432, 120);
            } else {
                composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$14;
                companion = companion2;
                theme = theme3;
                composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$15;
                layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$12;
                i4 = 4;
            }
            composerImpl.end(false);
            composerImpl.end(true);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(new Arrangement.SpacedAligned(5), Alignment.Companion.CenterVertically, composerImpl, 54);
            int i9 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl, companion);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, composeUiNode$Companion$SetModifier$13);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$1);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i9))) {
                Scale$$ExternalSyntheticOutline0.m(i9, composerImpl, i9, composeUiNode$Companion$SetModifier$12);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier3, composeUiNode$Companion$SetModifier$16);
            composerImpl.startReplaceGroup(82161140);
            if (z) {
                theme2 = theme;
                i5 = i4;
                Dimension.m657SFIcon_UE9MAk("checkmark.circle.fill", null, f2, theme.accent, null, composerImpl, 390, 18);
            } else {
                theme2 = theme;
                i5 = i4;
            }
            composerImpl.end(false);
            String str = appIcon.name;
            TextStyle system = ImageLoaders.system(13, z ? FontWeight.SemiBold : FontWeight.Normal, false, composerImpl, i5);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            TextKt.m227Text4IGK_g(str, new LayoutWeightElement(Collections.coerceAtMost(1.0f, Float.MAX_VALUE), false), theme2.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, system, composerImpl, 0, 3120, 55288);
            composerImpl.end(true);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new AppIconPickerViewKt$$ExternalSyntheticLambda4(appIcon, androidImageBitmap, z, z2, modifier, function0, i);
        }
    }

    public static final void IconGrid(ArrayList arrayList, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(1707720116);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(arrayList) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(composableLambdaImpl) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            OffsetKt.BoxWithConstraints(SizeKt.FillWholeMaxWidth, null, false, ThreadMap_jvmKt.rememberComposableLambda(1281985054, new ListsKt$ThemedRow$1(arrayList, 10, composableLambdaImpl), composerImpl), composerImpl, 3078, 6);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new TagsEntryKt$$ExternalSyntheticLambda0(arrayList, composableLambdaImpl, i, 13);
        }
    }
}
