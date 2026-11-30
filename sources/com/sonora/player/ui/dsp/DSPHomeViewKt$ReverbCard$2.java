package com.sonora.player.ui.dsp;

import androidx.compose.animation.AnimatedContentScopeImpl;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.runtime.saveable.SaveableStateHolderImpl;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.text.font.FontWeight;
import coil.ImageLoaders;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.DSPChain;
import com.sonora.player.audio.EQRouteMemory$$ExternalSyntheticLambda0;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.Playlist;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.settings.ReverbEngine;
import com.sonora.player.tags.ID3TagWriter$$ExternalSyntheticLambda3;
import com.sonora.player.ui.browse.BrowseViewsKt$AlbumsView$3;
import com.sonora.player.ui.browse.BrowseViewsKt$PlaylistsView$2$2$1$2$$ExternalSyntheticLambda0;
import com.sonora.player.ui.common.ControlsKt$$ExternalSyntheticLambda15;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.nav.Navigator;
import com.sonora.player.ui.nav.NavigatorKt$NavigatorHost$2$2$2$1;
import java.util.ListIterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.builders.ListBuilder;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class DSPHomeViewKt$ReverbCard$2 implements Function4 {
    public final /* synthetic */ Object $dsp;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $settings;
    public final /* synthetic */ Object $theme;

    public /* synthetic */ DSPHomeViewKt$ReverbCard$2(Object obj, Object obj2, Object obj3, int i) {
        this.$r8$classId = i;
        this.$settings = obj;
        this.$theme = obj2;
        this.$dsp = obj3;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Object obj5;
        Unit unit = Unit.INSTANCE;
        boolean z = true;
        Object obj6 = this.$dsp;
        Object obj7 = this.$theme;
        Object obj8 = Composer$Companion.Empty;
        Object obj9 = this.$settings;
        int i = 0;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ColumnScopeInstance ToggleCard = (ColumnScopeInstance) obj;
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                ComposerImpl composerImpl = (ComposerImpl) obj3;
                int intValue = ((Number) obj4).intValue();
                Intrinsics.checkNotNullParameter(ToggleCard, "$this$ToggleCard");
                if ((intValue & 48) == 0) {
                    intValue |= composerImpl.changed(booleanValue) ? 32 : 16;
                }
                int i2 = intValue;
                if ((i2 & 145) != 144 || !composerImpl.getSkipping()) {
                    Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
                    Arrangement.SpacedAligned spacedAligned = new Arrangement.SpacedAligned(6);
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(spacedAligned, Alignment.Companion.Start, composerImpl, 6);
                    int i3 = composerImpl.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, companion);
                    ComposeUiNode.Companion.getClass();
                    Function0 function0 = ComposeUiNode.Companion.Constructor;
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(function0);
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
                    TextKt.m227Text4IGK_g("Engine", null, ((Theme) obj7).textPrimary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(13, FontWeight.Medium, false, composerImpl, 4), composerImpl, 6, 0, 65530);
                    EnumEntriesList enumEntriesList = ReverbEngine.$ENTRIES;
                    AppSettings appSettings = (AppSettings) obj9;
                    ReverbEngine reverbEngine = appSettings.getReverbEngine();
                    composerImpl.startReplaceGroup(1577689908);
                    boolean changedInstance = composerImpl.changedInstance(appSettings);
                    Object rememberedValue = composerImpl.rememberedValue();
                    if (changedInstance || rememberedValue == obj8) {
                        rememberedValue = new EQRouteMemory$$ExternalSyntheticLambda0(appSettings, 25);
                        composerImpl.updateRememberedValue(rememberedValue);
                    }
                    Function1 function1 = (Function1) rememberedValue;
                    Object m = ErrorCode$EnumUnboxingLocalUtility.m(1577703643, composerImpl, false);
                    if (m == obj8) {
                        m = new ID3TagWriter$$ExternalSyntheticLambda3(27);
                        composerImpl.updateRememberedValue(m);
                    }
                    composerImpl.end(false);
                    DurationKt.SegmentedPicker(enumEntriesList, reverbEngine, function1, null, booleanValue, (Function1) m, composerImpl, ((i2 << 9) & 57344) | 196608, 8);
                    DspEntryKt.DspNote(appSettings.getReverbEngine().blurb, null, null, composerImpl, 0, 6);
                    composerImpl.startReplaceGroup(1577706296);
                    ReverbEngine reverbEngine2 = appSettings.getReverbEngine();
                    ReverbEngine reverbEngine3 = ReverbEngine.studio;
                    DSPChain dSPChain = (DSPChain) obj6;
                    if (reverbEngine2 == reverbEngine3) {
                        dSPChain.getClass();
                    }
                    if (appSettings.getReverbEngine() == ReverbEngine.classic) {
                        dSPChain.getClass();
                    }
                    composerImpl.end(false);
                    composerImpl.end(true);
                    if (appSettings.getReverbEngine() != reverbEngine3) {
                        composerImpl.startReplaceGroup(810314674);
                        DSPHomeViewKt.ClassicReverbControls(appSettings, booleanValue, composerImpl, (i2 & 112) | AppSettings.$stable);
                        composerImpl.end(false);
                        break;
                    } else {
                        composerImpl.startReplaceGroup(810250039);
                        StudioReverbViewKt.StudioReverbView(null, booleanValue, composerImpl, i2 & 112);
                        composerImpl.end(false);
                        break;
                    }
                } else {
                    composerImpl.skipToGroupEnd();
                    break;
                }
                break;
            case 1:
                ((Number) obj).intValue();
                Playlist playlist = (Playlist) obj2;
                ComposerImpl composerImpl2 = (ComposerImpl) obj3;
                int intValue2 = ((Number) obj4).intValue();
                Intrinsics.checkNotNullParameter(playlist, "playlist");
                if ((48 & intValue2) == 0) {
                    intValue2 |= (intValue2 & 64) == 0 ? composerImpl2.changed(playlist) : composerImpl2.changedInstance(playlist) ? 32 : 16;
                }
                if ((intValue2 & 145) != 144 || !composerImpl2.getSkipping()) {
                    composerImpl2.startReplaceGroup(300356455);
                    MediaLibrary mediaLibrary = (MediaLibrary) obj9;
                    boolean changedInstance2 = composerImpl2.changedInstance(mediaLibrary);
                    if ((intValue2 & 112) != 32 && ((intValue2 & 64) == 0 || !composerImpl2.changedInstance(playlist))) {
                        z = false;
                    }
                    boolean z2 = changedInstance2 | z;
                    Object rememberedValue2 = composerImpl2.rememberedValue();
                    if (z2 || rememberedValue2 == obj8) {
                        rememberedValue2 = new BrowseViewsKt$PlaylistsView$2$2$1$2$$ExternalSyntheticLambda0(mediaLibrary, playlist, i);
                        composerImpl2.updateRememberedValue(rememberedValue2);
                    }
                    composerImpl2.end(false);
                    DurationKt.m731SwipeToDeleteRowcd68TDI((Function0) rememberedValue2, null, false, null, null, 0L, ThreadMap_jvmKt.rememberComposableLambda(758968349, new BrowseViewsKt$AlbumsView$3(playlist, (Navigator) obj7, mediaLibrary, (MutableState) obj6), composerImpl2), composerImpl2, 1572864, 62);
                    break;
                } else {
                    composerImpl2.skipToGroupEnd();
                    break;
                }
                break;
            default:
                AnimatedContentScopeImpl AnimatedContent = (AnimatedContentScopeImpl) obj;
                Pair destruct$ = (Pair) obj2;
                ComposerImpl composerImpl3 = (ComposerImpl) obj3;
                ((Number) obj4).intValue();
                Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
                Intrinsics.checkNotNullParameter(destruct$, "$destruct$");
                int intValue3 = ((Number) destruct$.first).intValue();
                Navigator navigator = (Navigator) obj9;
                ListIterator listIterator = navigator.stack.listIterator();
                while (true) {
                    ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
                    if (itr.hasNext()) {
                        obj5 = itr.next();
                        if (((Navigator.Entry) obj5).id == intValue3) {
                        }
                    } else {
                        obj5 = null;
                    }
                }
                Navigator.Entry entry = (Navigator.Entry) obj5;
                composerImpl3.startReplaceGroup(2098746415);
                boolean changed = composerImpl3.changed(intValue3);
                Object rememberedValue3 = composerImpl3.rememberedValue();
                if (changed || rememberedValue3 == obj8) {
                    Object obj10 = entry != null ? entry.content : null;
                    composerImpl3.updateRememberedValue(obj10);
                    rememberedValue3 = obj10;
                }
                Function2 function2 = (Function2) rememberedValue3;
                composerImpl3.end(false);
                Integer valueOf = Integer.valueOf(intValue3);
                composerImpl3.startReplaceGroup(2098753129);
                SaveableStateHolderImpl saveableStateHolderImpl = (SaveableStateHolderImpl) obj7;
                boolean changed2 = composerImpl3.changed(intValue3) | composerImpl3.changedInstance(navigator) | composerImpl3.changedInstance(saveableStateHolderImpl);
                Object rememberedValue4 = composerImpl3.rememberedValue();
                if (changed2 || rememberedValue4 == obj8) {
                    rememberedValue4 = new ControlsKt$$ExternalSyntheticLambda15(navigator, intValue3, saveableStateHolderImpl, 2);
                    composerImpl3.updateRememberedValue(rememberedValue4);
                }
                composerImpl3.end(false);
                AnchoredGroupPath.DisposableEffect(valueOf, (Function1) rememberedValue4, composerImpl3);
                FillElement fillElement = SizeKt.FillWholeMaxSize;
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                int i4 = composerImpl3.compoundKeyHash;
                PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl3.currentCompositionLocalScope();
                Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl3, fillElement);
                ComposeUiNode.Companion.getClass();
                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                composerImpl3.startReusableNode();
                if (composerImpl3.inserting) {
                    composerImpl3.createNode(layoutNode$Companion$Constructor$1);
                } else {
                    composerImpl3.useNode();
                }
                AnchoredGroupPath.m237setimpl(composerImpl3, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
                if (composerImpl3.inserting || !Intrinsics.areEqual(composerImpl3.rememberedValue(), Integer.valueOf(i4))) {
                    Scale$$ExternalSyntheticOutline0.m(i4, composerImpl3, i4, composeUiNode$Companion$SetModifier$12);
                }
                AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier2, ComposeUiNode.Companion.SetModifier);
                saveableStateHolderImpl.SaveableStateProvider(Integer.valueOf(intValue3), ThreadMap_jvmKt.rememberComposableLambda(-477160084, new NavigatorKt$NavigatorHost$2$2$2$1(intValue3, function2, navigator, (ComposableLambdaImpl) obj6), composerImpl3), composerImpl3, 48);
                composerImpl3.end(true);
                break;
        }
        return unit;
    }
}
