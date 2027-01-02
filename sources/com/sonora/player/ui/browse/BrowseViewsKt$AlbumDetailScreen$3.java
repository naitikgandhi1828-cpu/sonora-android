package com.sonora.player.ui.browse;

import android.content.Context;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import coil.ImageLoaders;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.App;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.core.AppIcon;
import com.sonora.player.core.AppIcons;
import com.sonora.player.library.AlbumGroup;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.ui.common.ComponentsKt;
import com.sonora.player.ui.common.ListsKt;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.settings.AppIconFamily;
import com.sonora.player.ui.settings.AppIconPickerViewKt;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineContextKt$$ExternalSyntheticLambda0;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class BrowseViewsKt$AlbumDetailScreen$3 implements Function3 {
    public final /* synthetic */ Object $actions;
    public final /* synthetic */ Object $album;
    public final /* synthetic */ Object $headerArtist;
    public final /* synthetic */ Object $headerArtworkKey;
    public final /* synthetic */ Object $headerTitle;
    public final /* synthetic */ Object $headerYear;
    public final /* synthetic */ Object $player;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Theme $theme;
    public final /* synthetic */ State $tracks$delegate;

    public /* synthetic */ BrowseViewsKt$AlbumDetailScreen$3(Theme theme, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, SnapshotStateMap snapshotStateMap, Context context, AppSettings appSettings, MutableState mutableState4, MutableState mutableState5, int i) {
        this.$r8$classId = i;
        this.$theme = theme;
        this.$headerArtworkKey = mutableState;
        this.$headerTitle = mutableState2;
        this.$headerArtist = mutableState3;
        this.$headerYear = snapshotStateMap;
        this.$album = context;
        this.$player = appSettings;
        this.$tracks$delegate = mutableState4;
        this.$actions = mutableState5;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Theme theme = this.$theme;
        State state = this.$tracks$delegate;
        Unit unit = Unit.INSTANCE;
        Object obj4 = this.$player;
        Object obj5 = this.$album;
        Object obj6 = this.$headerYear;
        Object obj7 = this.$actions;
        Object obj8 = this.$headerArtworkKey;
        Object obj9 = this.$headerArtist;
        Object obj10 = this.$headerTitle;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                BoxScope SelectableScaffold = (BoxScope) obj;
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                int intValue = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(SelectableScaffold, "$this$SelectableScaffold");
                if ((intValue & 17) != 16 || !composerImpl.getSkipping()) {
                    composerImpl.startReplaceGroup(-1938494523);
                    final PlayerController playerController = (PlayerController) obj4;
                    boolean changed = composerImpl.changed(theme) | composerImpl.changed((String) obj8) | composerImpl.changed((String) obj10) | composerImpl.changed((String) obj9) | composerImpl.changed((Integer) obj6) | composerImpl.changedInstance((AlbumGroup) obj5) | composerImpl.changedInstance(playerController);
                    final State state2 = this.$tracks$delegate;
                    boolean changed2 = changed | composerImpl.changed(state2) | composerImpl.changed((TrackActions) obj7);
                    Object rememberedValue = composerImpl.rememberedValue();
                    if (changed2 || rememberedValue == Composer$Companion.Empty) {
                        final AlbumGroup albumGroup = (AlbumGroup) obj5;
                        final String str = (String) obj8;
                        final Theme theme2 = this.$theme;
                        final String str2 = (String) obj10;
                        final String str3 = (String) obj9;
                        final Integer num = (Integer) obj6;
                        final TrackActions trackActions = (TrackActions) obj7;
                        rememberedValue = new Function1() { // from class: com.sonora.player.ui.browse.BrowseViewsKt$AlbumDetailScreen$3$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj11) {
                                LazyListIntervalContent ThemedList = (LazyListIntervalContent) obj11;
                                Intrinsics.checkNotNullParameter(ThemedList, "$this$ThemedList");
                                PlayerController playerController2 = playerController;
                                State state3 = state2;
                                String str4 = str;
                                Theme theme3 = theme2;
                                String str5 = str2;
                                String str6 = str3;
                                Integer num2 = num;
                                AlbumGroup albumGroup2 = albumGroup;
                                ThemedList.item("album-header", "albumHeader", new ComposableLambdaImpl(878409950, new SearchViewKt$SearchView$4(str4, theme3, str5, str6, num2, albumGroup2, playerController2, state3), true));
                                ListsKt.m696plainItems2lqI77k$default(ThemedList, (List) state3.getValue(), new CoroutineContextKt$$ExternalSyntheticLambda0(5), new ComposableLambdaImpl(952018513, new SearchViewKt$SearchView$4$1$1$6(trackActions, playerController2, state3, albumGroup2, 1), true));
                                return Unit.INSTANCE;
                            }
                        };
                        composerImpl.updateRememberedValue(rememberedValue);
                    }
                    composerImpl.end(false);
                    ListsKt.ThemedList(null, null, null, false, null, (Function1) rememberedValue, composerImpl, 0, 31);
                    break;
                } else {
                    composerImpl.skipToGroupEnd();
                    break;
                }
            case 1:
                ColumnScopeInstance ThemedScrollColumn = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                int intValue2 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedScrollColumn, "$this$ThemedScrollColumn");
                if ((intValue2 & 17) != 16 || !composerImpl2.getSkipping()) {
                    Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
                    Arrangement.SpacedAligned spacedAligned = new Arrangement.SpacedAligned(8);
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(spacedAligned, horizontal, composerImpl2, 6);
                    int i = composerImpl2.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl2, companion);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl2.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl2, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i))) {
                        Scale$$ExternalSyntheticOutline0.m(i, composerImpl2, i, composeUiNode$Companion$SetModifier$1);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier, ComposeUiNode.Companion.SetModifier);
                    TextKt.m227Text4IGK_g("Each icon comes in a light and a dark version. Choose the style above, then tap the icon you want on your home screen.", null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(13, null, false, composerImpl2, 6), composerImpl2, 6, 0, 65530);
                    composerImpl2.startReplaceGroup(2015097152);
                    final MutableState mutableState = (MutableState) obj8;
                    float f = AppIconPickerViewKt.thumbnailSize;
                    MutableState mutableState2 = (MutableState) obj10;
                    if (((Boolean) mutableState.getValue()).booleanValue() != ((Boolean) mutableState2.getValue()).booleanValue()) {
                        List list = AppIcons.all;
                        String str4 = AppIcons.named((String) ((MutableState) obj9).getValue()).name;
                        boolean booleanValue = ((Boolean) mutableState2.getValue()).booleanValue();
                        String str5 = booleanValue ? "Dark" : "Light";
                        Locale locale = Locale.ROOT;
                        String lowerCase = str5.toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        String lowerCase2 = (booleanValue ? "Light" : "Dark").toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        TextKt.m227Text4IGK_g("Your home screen shows “" + str4 + "” in its " + lowerCase + " version. Tap an icon to use its " + lowerCase2 + " version.", null, theme.accent, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(13, null, false, composerImpl2, 6), composerImpl2, 0, 0, 65530);
                    }
                    composerImpl2.end(false);
                    composerImpl2.end(true);
                    composerImpl2.startReplaceGroup(1267630995);
                    Iterator it = AppIconFamily.all.iterator();
                    while (it.hasNext()) {
                        AppIconFamily appIconFamily = (AppIconFamily) it.next();
                        Arrangement$End$1 arrangement$End$12 = Arrangement.Start;
                        ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(10), horizontal, composerImpl2, 6);
                        int i2 = composerImpl2.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl2.currentCompositionLocalScope();
                        Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl2, companion);
                        ComposeUiNode.Companion.getClass();
                        Modifier.Companion companion2 = companion;
                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
                        composerImpl2.startReusableNode();
                        Iterator it2 = it;
                        if (composerImpl2.inserting) {
                            composerImpl2.createNode(layoutNode$Companion$Constructor$12);
                        } else {
                            composerImpl2.useNode();
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl2, columnMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                        AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
                        if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i2))) {
                            Scale$$ExternalSyntheticOutline0.m(i2, composerImpl2, i2, composeUiNode$Companion$SetModifier$12);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier2, ComposeUiNode.Companion.SetModifier);
                        ComponentsKt.SectionHeader(appIconFamily.title, null, null, null, null, composerImpl2, 0);
                        final AppSettings appSettings = (AppSettings) obj4;
                        final MutableState mutableState3 = (MutableState) obj9;
                        final MutableState mutableState4 = (MutableState) obj10;
                        final SnapshotStateMap snapshotStateMap = (SnapshotStateMap) obj6;
                        final Context context = (Context) obj5;
                        final MutableState mutableState5 = (MutableState) state;
                        final MutableState mutableState6 = (MutableState) obj7;
                        AppIconPickerViewKt.IconGrid(appIconFamily.choices, ThreadMap_jvmKt.rememberComposableLambda(-518007513, new Function4() { // from class: com.sonora.player.ui.settings.AppIconPickerViewKt$AppIconPickerView$4$1$2$1
                            @Override // kotlin.jvm.functions.Function4
                            public final Object invoke(Object obj11, Object obj12, Object obj13, Object obj14) {
                                int i3;
                                int i4;
                                final AppIcon icon = (AppIcon) obj11;
                                Modifier cellModifier = (Modifier) obj12;
                                ComposerImpl composerImpl3 = (ComposerImpl) obj13;
                                int intValue3 = ((Number) obj14).intValue();
                                Intrinsics.checkNotNullParameter(icon, "icon");
                                Intrinsics.checkNotNullParameter(cellModifier, "cellModifier");
                                if ((intValue3 & 6) == 0) {
                                    i3 = (composerImpl3.changed(icon) ? 4 : 2) | intValue3;
                                } else {
                                    i3 = intValue3;
                                }
                                if ((intValue3 & 48) == 0) {
                                    i3 |= composerImpl3.changed(cellModifier) ? 32 : 16;
                                }
                                int i5 = i3;
                                if ((i5 & 147) == 146 && composerImpl3.getSkipping()) {
                                    composerImpl3.skipToGroupEnd();
                                } else {
                                    final MutableState mutableState7 = mutableState;
                                    float f2 = AppIconPickerViewKt.thumbnailSize;
                                    AndroidImageBitmap androidImageBitmap = (AndroidImageBitmap) SnapshotStateMap.this.get(Integer.valueOf(((Boolean) mutableState7.getValue()).booleanValue() ? icon.darkRes : icon.lightRes));
                                    boolean booleanValue2 = ((Boolean) mutableState7.getValue()).booleanValue();
                                    String currentId = (String) mutableState3.getValue();
                                    boolean booleanValue3 = ((Boolean) mutableState4.getValue()).booleanValue();
                                    String str6 = icon.id;
                                    Intrinsics.checkNotNullParameter(currentId, "currentId");
                                    boolean z = str6.equals(currentId) && booleanValue2 == booleanValue3;
                                    boolean z2 = !((Boolean) mutableState5.getValue()).booleanValue();
                                    composerImpl3.startReplaceGroup(2068342352);
                                    boolean changedInstance = composerImpl3.changedInstance(context);
                                    final AppSettings appSettings2 = appSettings;
                                    int i6 = i5 & 14;
                                    boolean changedInstance2 = changedInstance | composerImpl3.changedInstance(appSettings2) | (i6 == 4);
                                    Object rememberedValue2 = composerImpl3.rememberedValue();
                                    if (changedInstance2 || rememberedValue2 == Composer$Companion.Empty) {
                                        final MutableState mutableState8 = mutableState4;
                                        final MutableState mutableState9 = mutableState5;
                                        final MutableState mutableState10 = mutableState3;
                                        final Context context2 = context;
                                        final MutableState mutableState11 = mutableState6;
                                        i4 = i6;
                                        Function0 function0 = new Function0() { // from class: com.sonora.player.ui.settings.AppIconPickerViewKt$AppIconPickerView$4$1$2$1$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                MutableState mutableState12 = mutableState7;
                                                float f3 = AppIconPickerViewKt.thumbnailSize;
                                                boolean booleanValue4 = ((Boolean) mutableState12.getValue()).booleanValue();
                                                MutableState mutableState13 = mutableState9;
                                                if (!((Boolean) mutableState13.getValue()).booleanValue()) {
                                                    AppIcon appIcon = AppIcon.this;
                                                    String str7 = appIcon.id;
                                                    MutableState mutableState14 = mutableState10;
                                                    String currentId2 = (String) mutableState14.getValue();
                                                    MutableState mutableState15 = mutableState8;
                                                    boolean booleanValue5 = ((Boolean) mutableState15.getValue()).booleanValue();
                                                    Intrinsics.checkNotNullParameter(currentId2, "currentId");
                                                    if (!str7.equals(currentId2) || booleanValue4 != booleanValue5) {
                                                        mutableState13.setValue(Boolean.TRUE);
                                                        JobKt.launch$default(App.scope, null, null, new AppIconPickerViewKt$AppIconPickerView$choose$1(appIcon, booleanValue4, appSettings2, context2, mutableState14, mutableState15, mutableState11, mutableState13, null), 3);
                                                    }
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        };
                                        composerImpl3.updateRememberedValue(function0);
                                        rememberedValue2 = function0;
                                    } else {
                                        i4 = i6;
                                    }
                                    composerImpl3.end(false);
                                    AppIconPickerViewKt.IconCell(icon, androidImageBitmap, z, z2, cellModifier, (Function0) rememberedValue2, composerImpl3, i4 | ((i5 << 9) & 57344));
                                }
                                return Unit.INSTANCE;
                            }
                        }, composerImpl2), composerImpl2, 48);
                        composerImpl2.end(true);
                        it = it2;
                        companion = companion2;
                    }
                    composerImpl2.end(false);
                    TextKt.m227Text4IGK_g("The home screen may take a few seconds to show the new icon. Some launchers move or remove a home-screen shortcut when an app's icon changes; Sonora stays in the app list, so it can always be put back. Android launchers don't switch an icon between light and dark by themselves, which is why the style is chosen here.", null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(12, null, false, composerImpl2, 6), composerImpl2, 6, 0, 65530);
                    break;
                } else {
                    composerImpl2.skipToGroupEnd();
                    break;
                }
                break;
            default:
                BoxScope ThemedScaffold = (BoxScope) obj;
                ComposerImpl composerImpl3 = (ComposerImpl) obj2;
                int intValue3 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedScaffold, "$this$ThemedScaffold");
                if ((intValue3 & 17) != 16 || !composerImpl3.getSkipping()) {
                    float f2 = 18;
                    PaddingValuesImpl paddingValuesImpl = new PaddingValuesImpl(f2, 10, f2, 24);
                    Arrangement$End$1 arrangement$End$13 = Arrangement.Start;
                    ListsKt.ThemedScrollColumn(null, paddingValuesImpl, false, new Arrangement.SpacedAligned(22), null, ThreadMap_jvmKt.rememberComposableLambda(1627525635, new BrowseViewsKt$AlbumDetailScreen$3(this.$theme, (MutableState) obj8, (MutableState) obj10, (MutableState) obj9, (SnapshotStateMap) obj6, (Context) obj5, (AppSettings) obj4, (MutableState) state, (MutableState) obj7, 1), composerImpl3), composerImpl3, 199680, 21);
                    break;
                } else {
                    composerImpl3.skipToGroupEnd();
                    break;
                }
                break;
        }
        return unit;
    }

    public BrowseViewsKt$AlbumDetailScreen$3(String str, Theme theme, String str2, String str3, Integer num, AlbumGroup albumGroup, PlayerController playerController, State state, TrackActions trackActions) {
        this.$r8$classId = 0;
        this.$headerArtworkKey = str;
        this.$theme = theme;
        this.$headerTitle = str2;
        this.$headerArtist = str3;
        this.$headerYear = num;
        this.$album = albumGroup;
        this.$player = playerController;
        this.$tracks$delegate = state;
        this.$actions = trackActions;
    }
}
