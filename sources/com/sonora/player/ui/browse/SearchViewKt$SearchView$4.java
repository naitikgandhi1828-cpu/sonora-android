package com.sonora.player.ui.browse;

import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScopeImpl;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.State;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import coil.ImageLoaders;
import coil.util.Lifecycles;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.library.AlbumGroup;
import com.sonora.player.library.DuplicateQuestion;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.Track;
import com.sonora.player.ui.common.ComponentsKt;
import com.sonora.player.ui.common.DialogsKt$$ExternalSyntheticLambda11;
import com.sonora.player.ui.common.DialogsKt$$ExternalSyntheticLambda8;
import com.sonora.player.ui.common.ListsKt;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.common.SonoraThemeKt;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.common.ThemedButtonStyle;
import com.sonora.player.ui.nav.Navigator;
import com.sonora.player.ui.tags.LyricsViewKt$$ExternalSyntheticLambda1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationKt;
import kotlinx.coroutines.internal.ContextScope;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class SearchViewKt$SearchView$4 implements Function3 {
    public final /* synthetic */ Object $actions;
    public final /* synthetic */ Object $albumResults;
    public final /* synthetic */ Object $artistResults;
    public final /* synthetic */ Object $nav;
    public final /* synthetic */ Object $player;
    public final /* synthetic */ int $r8$classId = 3;
    public final /* synthetic */ Object $results;
    public final /* synthetic */ Object $scope$delegate;
    public final /* synthetic */ Object $searched;

    public SearchViewKt$SearchView$4(ManagedActivityResultLauncher managedActivityResultLauncher, ManagedActivityResultLauncher managedActivityResultLauncher2, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MediaLibrary mediaLibrary, Navigator navigator, ContextScope contextScope) {
        this.$searched = managedActivityResultLauncher;
        this.$results = managedActivityResultLauncher2;
        this.$nav = navigator;
        this.$albumResults = mediaLibrary;
        this.$artistResults = contextScope;
        this.$scope$delegate = mutableState;
        this.$actions = mutableState2;
        this.$player = mutableState3;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                BoxScope SelectableScaffold = (BoxScope) obj;
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                int intValue = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(SelectableScaffold, "$this$SelectableScaffold");
                if ((intValue & 17) == 16 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    String str = (String) this.$searched;
                    int length = str.length();
                    List list = (List) this.$results;
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    if (length == 0 && list.isEmpty()) {
                        composerImpl.startReplaceGroup(-1251474126);
                        ComponentsKt.EmptyStateView("magnifyingglass", "Search your library", "Your songs will be listed here once you add some music.", SonoraThemeKt.miniPlayerClearance(composerImpl, companion), null, null, composerImpl, 438, 48);
                        composerImpl.end(false);
                    } else {
                        boolean isEmpty = list.isEmpty();
                        List list2 = (List) this.$artistResults;
                        List list3 = (List) this.$albumResults;
                        if (isEmpty && list3.isEmpty() && list2.isEmpty()) {
                            composerImpl.startReplaceGroup(-1251105598);
                            ComponentsKt.EmptyStateView("questionmark.folder", "No matches", "Nothing in your library matches “" + str + "”.", SonoraThemeKt.miniPlayerClearance(composerImpl, companion), null, null, composerImpl, 54, 48);
                            composerImpl.end(false);
                        } else {
                            composerImpl.startReplaceGroup(-1250767295);
                            composerImpl.startReplaceGroup(1206579422);
                            boolean changed = composerImpl.changed(str) | composerImpl.changed((MutableState) this.$scope$delegate) | composerImpl.changedInstance(list2) | composerImpl.changedInstance((Navigator) this.$nav) | composerImpl.changedInstance(list3) | composerImpl.changedInstance(list) | composerImpl.changed((TrackActions) this.$actions);
                            PlayerController playerController = (PlayerController) this.$player;
                            boolean changedInstance = changed | composerImpl.changedInstance(playerController);
                            Object rememberedValue = composerImpl.rememberedValue();
                            if (changedInstance || rememberedValue == Composer$Companion.Empty) {
                                z = false;
                                rememberedValue = new SearchViewKt$SearchView$4$$ExternalSyntheticLambda0((MutableState) this.$scope$delegate, playerController, (TrackActions) this.$actions, (Navigator) this.$nav, (String) this.$searched, list2, list3, list);
                                composerImpl.updateRememberedValue(rememberedValue);
                            } else {
                                z = false;
                            }
                            composerImpl.end(z);
                            ListsKt.ThemedList(null, null, null, false, null, (Function1) rememberedValue, composerImpl, 0, 31);
                            composerImpl.end(z);
                        }
                    }
                }
                break;
            case 1:
                LazyItemScopeImpl item = (LazyItemScopeImpl) obj;
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                int intValue2 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(item, "$this$item");
                if ((intValue2 & 17) == 16 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                    float f = 16;
                    Modifier m94paddingqDBjuR0$default = OffsetKt.m94paddingqDBjuR0$default(OffsetKt.m92paddingVpY3zN4$default(SizeKt.FillWholeMaxWidth, f, 0.0f, 2), 0.0f, 8, 0.0f, f, 5);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.CenterHorizontally, composerImpl2, 48);
                    int i = composerImpl2.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl2, m94paddingqDBjuR0$default);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl2.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
                    AnchoredGroupPath.m237setimpl(composerImpl2, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$12);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i))) {
                        Scale$$ExternalSyntheticOutline0.m(i, composerImpl2, i, composeUiNode$Companion$SetModifier$13);
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetModifier;
                    AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier, composeUiNode$Companion$SetModifier$14);
                    ComponentsKt.m686ArtworkView1yyLQnY(200, 14, 28032, 34, composerImpl2, null, (String) this.$searched, null, false);
                    float f2 = 12;
                    OffsetKt.Spacer(composerImpl2, SizeKt.m97height3ABfNKs(companion2, f2));
                    TextStyle system = ImageLoaders.system(19, FontWeight.Bold, false, composerImpl2, 4);
                    Theme theme = (Theme) this.$results;
                    TextKt.m227Text4IGK_g((String) this.$albumResults, null, theme.textPrimary, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 0, false, 0, 0, null, system, composerImpl2, 0, 0, 65018);
                    float f3 = 3;
                    OffsetKt.Spacer(composerImpl2, SizeKt.m97height3ABfNKs(companion2, f3));
                    TextKt.m227Text4IGK_g((String) this.$artistResults, null, theme.textSecondary, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 0, false, 0, 0, null, ImageLoaders.system(14, null, false, composerImpl2, 6), composerImpl2, 0, 0, 65018);
                    OffsetKt.Spacer(composerImpl2, SizeKt.m97height3ABfNKs(companion2, f3));
                    AlbumGroup albumGroup = (AlbumGroup) this.$nav;
                    int size = albumGroup.trackIds.size();
                    Integer num = (Integer) this.$scope$delegate;
                    TextKt.m227Text4IGK_g(CollectionsKt.joinToString$default(ArraysKt.filterNotNull(new String[]{num != null ? num.toString() : null, ErrorCode$EnumUnboxingLocalUtility.m(" tracks", size), Lifecycles.getLongFormat(albumGroup.totalDuration)}), " · ", null, null, null, 62), null, theme.textSecondary, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 0, false, 0, 0, null, ImageLoaders.system(11, null, false, composerImpl2, 6), composerImpl2, 0, 0, 65018);
                    OffsetKt.Spacer(composerImpl2, SizeKt.m97height3ABfNKs(companion2, f2));
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(new Arrangement.SpacedAligned(10), Alignment.Companion.Top, composerImpl2, 6);
                    int i2 = composerImpl2.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl2.currentCompositionLocalScope();
                    Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl2, companion2);
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl2.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl2, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$12);
                    if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i2))) {
                        Scale$$ExternalSyntheticOutline0.m(i2, composerImpl2, i2, composeUiNode$Companion$SetModifier$13);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier2, composeUiNode$Companion$SetModifier$14);
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    composerImpl2.startReplaceGroup(218071502);
                    PlayerController playerController2 = (PlayerController) this.$player;
                    boolean changedInstance2 = composerImpl2.changedInstance(playerController2) | composerImpl2.changedInstance(albumGroup);
                    Object rememberedValue2 = composerImpl2.rememberedValue();
                    NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
                    if (changedInstance2 || rememberedValue2 == neverEqualPolicy) {
                        rememberedValue2 = new MenusKt$$ExternalSyntheticLambda0(playerController2, 5, albumGroup);
                        composerImpl2.updateRememberedValue(rememberedValue2);
                    }
                    composerImpl2.end(false);
                    DurationKt.ThemedButton("Play", (Function0) rememberedValue2, rowScopeInstance.weight(companion2, 1.0f, true), "play.fill", null, false, false, false, composerImpl2, 3078, 240);
                    composerImpl2.startReplaceGroup(218078963);
                    boolean changedInstance3 = composerImpl2.changedInstance(playerController2);
                    State state = (State) this.$actions;
                    boolean changed2 = changedInstance3 | composerImpl2.changed(state) | composerImpl2.changedInstance(albumGroup);
                    Object rememberedValue3 = composerImpl2.rememberedValue();
                    if (changed2 || rememberedValue3 == neverEqualPolicy) {
                        rememberedValue3 = new LyricsViewKt$$ExternalSyntheticLambda1(playerController2, albumGroup, state, 1);
                        composerImpl2.updateRememberedValue(rememberedValue3);
                    }
                    composerImpl2.end(false);
                    DurationKt.ThemedButton("Shuffle", (Function0) rememberedValue3, rowScopeInstance.weight(companion2, 1.0f, true), "shuffle", ThemedButtonStyle.tinted, false, false, false, composerImpl2, 27654, 224);
                    composerImpl2.end(true);
                    composerImpl2.end(true);
                }
                break;
            case 2:
                ColumnScopeInstance ThemedScrollColumn = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl3 = (ComposerImpl) obj2;
                int intValue3 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedScrollColumn, "$this$ThemedScrollColumn");
                if ((intValue3 & 17) == 16 && composerImpl3.getSkipping()) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    int size2 = ((ArrayList) this.$artistResults).size();
                    MutableState mutableState = (MutableState) this.$scope$delegate;
                    boolean booleanValue = ((Boolean) mutableState.getValue()).booleanValue();
                    composerImpl3.startReplaceGroup(1806332728);
                    Object rememberedValue4 = composerImpl3.rememberedValue();
                    Object obj4 = Composer$Companion.Empty;
                    if (rememberedValue4 == obj4) {
                        rememberedValue4 = new DialogsKt$$ExternalSyntheticLambda11(mutableState, 4);
                        composerImpl3.updateRememberedValue(rememberedValue4);
                    }
                    Function1 function1 = (Function1) rememberedValue4;
                    composerImpl3.end(false);
                    composerImpl3.startReplaceGroup(1806334300);
                    Object obj5 = (PlayerController) this.$player;
                    boolean changedInstance4 = composerImpl3.changedInstance(obj5);
                    Track track = (Track) this.$results;
                    boolean changed3 = changedInstance4 | composerImpl3.changed(track);
                    Track track2 = (Track) this.$albumResults;
                    boolean changed4 = changed3 | composerImpl3.changed(track2);
                    Object rememberedValue5 = composerImpl3.rememberedValue();
                    if (changed4 || rememberedValue5 == obj4) {
                        rememberedValue5 = new DialogsKt$$ExternalSyntheticLambda8(track, track2, obj5, 6);
                        composerImpl3.updateRememberedValue(rememberedValue5);
                    }
                    Function1 function12 = (Function1) rememberedValue5;
                    composerImpl3.end(false);
                    composerImpl3.startReplaceGroup(1806336957);
                    Object obj6 = (MediaLibrary) this.$nav;
                    boolean changedInstance5 = composerImpl3.changedInstance(obj6);
                    DuplicateQuestion duplicateQuestion = (DuplicateQuestion) this.$searched;
                    boolean changed5 = changedInstance5 | composerImpl3.changed(duplicateQuestion);
                    Object rememberedValue6 = composerImpl3.rememberedValue();
                    if (changed5 || rememberedValue6 == obj4) {
                        rememberedValue6 = new DialogsKt$$ExternalSyntheticLambda8(duplicateQuestion, obj6, mutableState, 7);
                        composerImpl3.updateRememberedValue(rememberedValue6);
                    }
                    Function1 function13 = (Function1) rememberedValue6;
                    composerImpl3.end(false);
                    composerImpl3.startReplaceGroup(1806338709);
                    boolean changed6 = composerImpl3.changed(duplicateQuestion);
                    Object rememberedValue7 = composerImpl3.rememberedValue();
                    if (changed6 || rememberedValue7 == obj4) {
                        rememberedValue7 = new LyricsViewKt$$ExternalSyntheticLambda1(duplicateQuestion, (MutableState) this.$actions, mutableState, 2);
                        composerImpl3.updateRememberedValue(rememberedValue7);
                    }
                    composerImpl3.end(false);
                    DurationKt.Ask(duplicateQuestion, track, track2, size2, booleanValue, function1, function12, function13, (Function0) rememberedValue7, composerImpl3, 196608);
                }
                break;
            default:
                RowScope ThemedScaffold = (RowScope) obj;
                ComposerImpl composerImpl4 = (ComposerImpl) obj2;
                int intValue4 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedScaffold, "$this$ThemedScaffold");
                if ((intValue4 & 17) == 16 && composerImpl4.getSkipping()) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    composerImpl4.startReplaceGroup(-1086362264);
                    boolean changedInstance6 = composerImpl4.changedInstance((ManagedActivityResultLauncher) this.$searched) | composerImpl4.changedInstance((ManagedActivityResultLauncher) this.$results) | composerImpl4.changedInstance((Navigator) this.$nav);
                    MediaLibrary mediaLibrary = (MediaLibrary) this.$albumResults;
                    boolean changedInstance7 = changedInstance6 | composerImpl4.changedInstance(mediaLibrary);
                    ContextScope contextScope = (ContextScope) this.$artistResults;
                    boolean changedInstance8 = changedInstance7 | composerImpl4.changedInstance(contextScope);
                    Object rememberedValue8 = composerImpl4.rememberedValue();
                    if (changedInstance8 || rememberedValue8 == Composer$Companion.Empty) {
                        rememberedValue8 = new SearchViewKt$SearchView$4$$ExternalSyntheticLambda0((ManagedActivityResultLauncher) this.$searched, (ManagedActivityResultLauncher) this.$results, (MutableState) this.$scope$delegate, (MutableState) this.$actions, (MutableState) this.$player, mediaLibrary, (Navigator) this.$nav, contextScope);
                        composerImpl4.updateRememberedValue(rememberedValue8);
                    }
                    composerImpl4.end(false);
                    CloseableKt.m710MenuButtonT042LqI(null, "plus.circle", 0L, false, (Function1) rememberedValue8, composerImpl4, 48, 13);
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public SearchViewKt$SearchView$4(MutableState mutableState, PlayerController playerController, TrackActions trackActions, Navigator navigator, String str, List list, List list2, List list3) {
        this.$searched = str;
        this.$results = list;
        this.$albumResults = list2;
        this.$artistResults = list3;
        this.$scope$delegate = mutableState;
        this.$nav = navigator;
        this.$actions = trackActions;
        this.$player = playerController;
    }

    public SearchViewKt$SearchView$4(DuplicateQuestion duplicateQuestion, Track track, Track track2, ArrayList arrayList, PlayerController playerController, MediaLibrary mediaLibrary, MutableState mutableState, MutableState mutableState2) {
        this.$searched = duplicateQuestion;
        this.$results = track;
        this.$albumResults = track2;
        this.$artistResults = arrayList;
        this.$player = playerController;
        this.$nav = mediaLibrary;
        this.$scope$delegate = mutableState;
        this.$actions = mutableState2;
    }

    public SearchViewKt$SearchView$4(String str, Theme theme, String str2, String str3, Integer num, AlbumGroup albumGroup, PlayerController playerController, State state) {
        this.$searched = str;
        this.$results = theme;
        this.$albumResults = str2;
        this.$artistResults = str3;
        this.$scope$delegate = num;
        this.$nav = albumGroup;
        this.$player = playerController;
        this.$actions = state;
    }
}
