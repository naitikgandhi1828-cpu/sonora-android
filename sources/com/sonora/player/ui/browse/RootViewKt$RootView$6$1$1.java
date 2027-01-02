package com.sonora.player.ui.browse;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusOwner;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import coil.ImageLoaders;
import coil.size.Dimension;
import coil.util.Bitmaps;
import coil.util.Contexts;
import coil.util.ContinuationCallback;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.QueueModel$$ExternalSyntheticLambda2;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.settings.EQPreset;
import com.sonora.player.tags.MP4TagWriter$$ExternalSyntheticLambda0;
import com.sonora.player.ui.common.ControlsKt$PullToRefresh$3;
import com.sonora.player.ui.common.ListsKt;
import com.sonora.player.ui.common.MenusKt$ThemedMenu$1;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.common.ThemeManager;
import com.sonora.player.ui.drive.DriveBrowserState;
import com.sonora.player.ui.drive.DriveBrowserViewKt$DriveBrowserView$2$$ExternalSyntheticLambda2;
import com.sonora.player.ui.player.TrackInfoViewKt$$ExternalSyntheticLambda2;
import com.sonora.player.ui.settings.ThemePickerViewKt;
import com.sonora.player.ui.tags.LyricsViewKt$$ExternalSyntheticLambda1;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class RootViewKt$RootView$6$1$1 implements Function2 {
    public final /* synthetic */ Object $focusManager;
    public final /* synthetic */ Object $navigators;
    public final /* synthetic */ Object $opened$delegate;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $selectedTab$delegate;

    public RootViewKt$RootView$6$1$1(Color color, ThemeManager themeManager, MutableState mutableState, MutableState mutableState2) {
        this.$r8$classId = 4;
        this.$selectedTab$delegate = color;
        this.$navigators = themeManager;
        this.$opened$delegate = mutableState;
        this.$focusManager = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function1 function1;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ComposerImpl composerImpl = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    List list = RootViewKt.tabs;
                    ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = (ParcelableSnapshotMutableIntState) this.$selectedTab$delegate;
                    int intValue = parcelableSnapshotMutableIntState.getIntValue();
                    composerImpl.startReplaceGroup(-189202860);
                    boolean changed = composerImpl.changed(parcelableSnapshotMutableIntState);
                    Object obj3 = (List) this.$navigators;
                    boolean changedInstance = changed | composerImpl.changedInstance(obj3);
                    Object obj4 = (FocusOwner) this.$focusManager;
                    boolean changedInstance2 = changedInstance | composerImpl.changedInstance(obj4);
                    Object rememberedValue = composerImpl.rememberedValue();
                    if (changedInstance2 || rememberedValue == Composer$Companion.Empty) {
                        rememberedValue = new MP4TagWriter$$ExternalSyntheticLambda0(obj3, obj4, parcelableSnapshotMutableIntState, (MutableState) this.$opened$delegate, 3);
                        composerImpl.updateRememberedValue(rememberedValue);
                    }
                    composerImpl.end(false);
                    Bitmaps.ThemedTabBar(list, intValue, (Function1) rememberedValue, null, composerImpl, 0);
                }
                break;
            case 1:
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    MaterialThemeKt.MaterialTheme((ColorScheme) this.$selectedTab$delegate, null, (Typography) this.$navigators, ThreadMap_jvmKt.rememberComposableLambda(-799630174, new MenusKt$ThemedMenu$1.AnonymousClass1((Theme) this.$focusManager, 3, (ComposableLambdaImpl) this.$opened$delegate), composerImpl2), composerImpl2, 3072);
                }
                break;
            case 2:
                ComposerImpl composerImpl3 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(SizeKt.FillWholeMaxWidth, 16, 11);
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl3, 48);
                    int i = composerImpl3.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl3.currentCompositionLocalScope();
                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl3, m91paddingVpY3zN4);
                    ComposeUiNode.Companion.getClass();
                    Function0 function0 = ComposeUiNode.Companion.Constructor;
                    composerImpl3.startReusableNode();
                    if (composerImpl3.inserting) {
                        composerImpl3.createNode(function0);
                    } else {
                        composerImpl3.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl3, rowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl3.inserting || !Intrinsics.areEqual(composerImpl3.rememberedValue(), Integer.valueOf(i))) {
                        Scale$$ExternalSyntheticOutline0.m(i, composerImpl3, i, composeUiNode$Companion$SetModifier$1);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier, ComposeUiNode.Companion.SetModifier);
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    Theme theme = (Theme) this.$focusManager;
                    Dimension.m657SFIcon_UE9MAk("exclamationmark.triangle", null, 20, theme.accent, null, composerImpl3, 390, 18);
                    OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(10));
                    TextKt.m227Text4IGK_g((String) this.$opened$delegate, rowScopeInstance.weight(companion, 1.0f, true), theme.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(14, null, false, composerImpl3, 6), composerImpl3, 0, 0, 65528);
                    composerImpl3.end(true);
                    composerImpl3.startReplaceGroup(1988050801);
                    ContextScope contextScope = (ContextScope) this.$selectedTab$delegate;
                    boolean changedInstance3 = composerImpl3.changedInstance(contextScope);
                    DriveBrowserState driveBrowserState = (DriveBrowserState) this.$navigators;
                    boolean changedInstance4 = changedInstance3 | composerImpl3.changedInstance(driveBrowserState);
                    Object rememberedValue2 = composerImpl3.rememberedValue();
                    if (changedInstance4 || rememberedValue2 == Composer$Companion.Empty) {
                        rememberedValue2 = new DriveBrowserViewKt$DriveBrowserView$2$$ExternalSyntheticLambda2(contextScope, driveBrowserState, 1);
                        composerImpl3.updateRememberedValue(rememberedValue2);
                    }
                    composerImpl3.end(false);
                    ListsKt.ButtonRow("Try Again", null, null, null, false, false, null, (Function0) rememberedValue2, composerImpl3, 6, 126);
                }
                break;
            case 3:
                ComposerImpl composerImpl4 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl4.getSkipping()) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    AppSettings appSettings = (AppSettings) this.$selectedTab$delegate;
                    EQPreset.Companion.getClass();
                    Iterator it = CollectionsKt.plus((Collection) EQPreset.builtIns, (Iterable) appSettings.getUserPresets()).iterator();
                    while (it.hasNext()) {
                        EQPreset eQPreset = (EQPreset) it.next();
                        composerImpl4.startMovableGroup(146077519, eQPreset.id);
                        boolean areEqual = Intrinsics.areEqual((String) this.$navigators, eQPreset.name);
                        Object obj5 = Composer$Companion.Empty;
                        if (eQPreset.isBuiltIn) {
                            function1 = null;
                        } else {
                            composerImpl4.startReplaceGroup(146085174);
                            boolean changedInstance5 = composerImpl4.changedInstance(appSettings) | composerImpl4.changedInstance(eQPreset);
                            Object rememberedValue3 = composerImpl4.rememberedValue();
                            if (changedInstance5 || rememberedValue3 == obj5) {
                                rememberedValue3 = new QueueModel$$ExternalSyntheticLambda2(appSettings, 14, eQPreset);
                                composerImpl4.updateRememberedValue(rememberedValue3);
                            }
                            function1 = (Function1) rememberedValue3;
                            composerImpl4.end(false);
                        }
                        Modifier clip = ClipKt.clip(Modifier.Companion.$$INSTANCE, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(9));
                        Theme theme2 = (Theme) this.$focusManager;
                        Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(clip, areEqual ? theme2.accent : theme2.surfaceElevated, ColorKt.RectangleShape);
                        composerImpl4.startReplaceGroup(146096734);
                        boolean changedInstance6 = composerImpl4.changedInstance(appSettings) | composerImpl4.changedInstance(eQPreset);
                        Object obj6 = (Function0) this.$opened$delegate;
                        boolean changed2 = changedInstance6 | composerImpl4.changed(obj6);
                        Object rememberedValue4 = composerImpl4.rememberedValue();
                        if (changed2 || rememberedValue4 == obj5) {
                            rememberedValue4 = new LyricsViewKt$$ExternalSyntheticLambda1(appSettings, eQPreset, obj6, 11);
                            composerImpl4.updateRememberedValue(rememberedValue4);
                        }
                        composerImpl4.end(false);
                        CloseableKt.PressableBox(m34backgroundbw27NRU, false, (Function0) rememberedValue4, null, function1, Alignment.Companion.Center, ThreadMap_jvmKt.rememberComposableLambda(1799235065, new ControlsKt$PullToRefresh$3(3, eQPreset, theme2, areEqual), composerImpl4), composerImpl4, 1769472, 10);
                        composerImpl4.end(false);
                    }
                }
                break;
            default:
                ComposerImpl composerImpl5 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl5.getSkipping()) {
                    composerImpl5.skipToGroupEnd();
                } else {
                    Color color = (Color) this.$selectedTab$delegate;
                    boolean z = color != null;
                    composerImpl5.startReplaceGroup(-914089234);
                    ThemeManager themeManager = (ThemeManager) this.$navigators;
                    boolean changedInstance7 = composerImpl5.changedInstance(themeManager);
                    Object rememberedValue5 = composerImpl5.rememberedValue();
                    NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
                    MutableState mutableState = (MutableState) this.$opened$delegate;
                    if (changedInstance7 || rememberedValue5 == neverEqualPolicy) {
                        rememberedValue5 = new QueueModel$$ExternalSyntheticLambda2(themeManager, 17, mutableState);
                        composerImpl5.updateRememberedValue(rememberedValue5);
                    }
                    composerImpl5.end(false);
                    ListsKt.ToggleRow("Custom accent colour", z, (Function1) rememberedValue5, null, null, null, false, composerImpl5, 6, 120);
                    if (color != null) {
                        composerImpl5.startReplaceGroup(-914083926);
                        Object rememberedValue6 = composerImpl5.rememberedValue();
                        if (rememberedValue6 == neverEqualPolicy) {
                            rememberedValue6 = new TrackInfoViewKt$$ExternalSyntheticLambda2((MutableState) this.$focusManager, 13);
                            composerImpl5.updateRememberedValue(rememberedValue6);
                        }
                        composerImpl5.end(false);
                        ListsKt.m695ThemedRowRioW2k("Accent", null, null, null, 0L, 0L, null, 0L, false, false, (Function0) rememberedValue6, null, null, null, ThreadMap_jvmKt.rememberComposableLambda(-164355542, new BrowseViewsKt$AlbumSheet$1(4, color), composerImpl5), composerImpl5, 6, 24582, 15358);
                        String m666getHexString8_81llA = Contexts.m666getHexString8_81llA(color.value);
                        composerImpl5.startReplaceGroup(-914077862);
                        boolean changedInstance8 = composerImpl5.changedInstance(themeManager);
                        Object rememberedValue7 = composerImpl5.rememberedValue();
                        if (changedInstance8 || rememberedValue7 == neverEqualPolicy) {
                            rememberedValue7 = new ContinuationCallback(themeManager, 1, mutableState);
                            composerImpl5.updateRememberedValue(rememberedValue7);
                        }
                        composerImpl5.end(false);
                        ThemePickerViewKt.SwatchRow(m666getHexString8_81llA, (Function1) rememberedValue7, composerImpl5, 0);
                    }
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ RootViewKt$RootView$6$1$1(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$r8$classId = i;
        this.$selectedTab$delegate = obj;
        this.$navigators = obj2;
        this.$focusManager = obj3;
        this.$opened$delegate = obj4;
    }
}
