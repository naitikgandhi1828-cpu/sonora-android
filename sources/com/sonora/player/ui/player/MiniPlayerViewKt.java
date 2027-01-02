package com.sonora.player.ui.player;

import androidx.collection.internal.Lock;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$Top$1;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableDoubleState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.font.FontWeight;
import coil.ImageLoaders;
import coil.memory.RealStrongMemoryCache;
import coil.size.Dimension;
import com.google.android.gms.signin.zaa;
import com.sonora.player.App;
import com.sonora.player.MainActivityKt$$ExternalSyntheticLambda0;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.library.Track;
import com.sonora.player.ui.browse.RootViewKt$$ExternalSyntheticLambda4;
import com.sonora.player.ui.common.ArtworkAnchor;
import com.sonora.player.ui.common.ArtworkAnchors;
import com.sonora.player.ui.common.ArtworkAnchorsKt;
import com.sonora.player.ui.common.ComponentsKt;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda8;
import com.sonora.player.ui.common.SonoraThemeKt;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.common.ThemeManager;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationKt;

/* loaded from: classes.dex */
public abstract class MiniPlayerViewKt {
    public static final float MiniPlayerHeight = 64;

    /* JADX WARN: Code restructure failed: missing block: B:85:0x03e6, code lost:
    
        if (r4 == r2) goto L103;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void MiniPlayerBar(Modifier modifier, Function0 onOpen, ComposerImpl composerImpl, int i) {
        int i2;
        PlayerController playerController;
        long Color;
        long Color2;
        long Color3;
        Modifier modifier2;
        String str;
        Object obj;
        Function0 function0;
        Intrinsics.checkNotNullParameter(onOpen, "onOpen");
        composerImpl.startRestartGroup(-945677034);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(onOpen) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            PlayerController player = App.getPlayer();
            ProvidableCompositionLocal providableCompositionLocal = SonoraThemeKt.LocalTheme;
            Theme theme = (Theme) composerImpl.consume(providableCompositionLocal);
            Track currentTrack = player.getCurrentTrack();
            boolean playingState = player.getPlayingState();
            MutableState rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(onOpen, composerImpl);
            FillElement fillElement = SizeKt.FillWholeMaxWidth;
            Modifier m97height3ABfNKs = SizeKt.m97height3ABfNKs(modifier.then(fillElement), MiniPlayerHeight);
            composerImpl.startReplaceGroup(1723115818);
            Theme theme2 = (Theme) composerImpl.consume(providableCompositionLocal);
            ThemeManager themeManager = (ThemeManager) composerImpl.consume(SonoraThemeKt.LocalThemeManager);
            boolean glassControls = App.getSettings().getGlassControls();
            Lock lock = ColorKt.RectangleShape;
            if (glassControls) {
                playerController = player;
                Color = ColorKt.Color(Color.m319getRedimpl(r11), Color.m318getGreenimpl(r11), Color.m316getBlueimpl(r11), 0.93f, Color.m317getColorSpaceimpl(theme2.surface));
                Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(m97height3ABfNKs, Color, lock);
                Color2 = ColorKt.Color(Color.m319getRedimpl(r11), Color.m318getGreenimpl(r11), Color.m316getBlueimpl(r11), 0.16f, Color.m317getColorSpaceimpl(themeManager.m698getPlayerAccent0d7_KjU()));
                Color color = new Color(Color2);
                Color3 = ColorKt.Color(Color.m319getRedimpl(r11), Color.m318getGreenimpl(r11), Color.m316getBlueimpl(r11), 0.0f, Color.m317getColorSpaceimpl(themeManager.m698getPlayerAccent0d7_KjU()));
                Modifier background$default = ImageKt.background$default(m34backgroundbw27NRU, Lock.m7horizontalGradient8A3gB4$default(CollectionsKt__CollectionsKt.listOf((Object[]) new Color[]{color, new Color(Color3)}), 0.0f, 0.0f, 14), null, 6);
                composerImpl.end(false);
                modifier2 = background$default;
            } else {
                playerController = player;
                Modifier m34backgroundbw27NRU2 = ImageKt.m34backgroundbw27NRU(m97height3ABfNKs, theme2.surface, lock);
                composerImpl.end(false);
                modifier2 = m34backgroundbw27NRU2;
            }
            Role role = new Role(0);
            composerImpl.startReplaceGroup(1879590108);
            boolean z = (i2 & 112) == 32;
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj2 = Composer$Companion.Empty;
            if (z || rememberedValue == obj2) {
                rememberedValue = new MenusKt$$ExternalSyntheticLambda8(onOpen, 4);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            Modifier m38clickableXHw0xAI$default = ImageKt.m38clickableXHw0xAI$default(modifier2, false, null, role, (Function0) rememberedValue, 3);
            Unit unit = Unit.INSTANCE;
            composerImpl.startReplaceGroup(1879594961);
            PlayerController playerController2 = playerController;
            boolean changed = composerImpl.changed(rememberUpdatedState) | composerImpl.changedInstance(playerController2);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changed || rememberedValue2 == obj2) {
                rememberedValue2 = new MiniPlayerViewKt$MiniPlayerBar$2$1(playerController2, rememberUpdatedState, null);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(m38clickableXHw0xAI$default, unit, (Function2) rememberedValue2);
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int i3 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, pointerInput);
            ComposeUiNode.Companion.getClass();
            Function0 function02 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(function02);
            } else {
                composerImpl.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
            AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$12);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i3))) {
                Scale$$ExternalSyntheticOutline0.m(i3, composerImpl, i3, composeUiNode$Companion$SetModifier$13);
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetModifier;
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, composeUiNode$Companion$SetModifier$14);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Arrangement$Top$1 arrangement$Top$1 = Arrangement.Top;
            BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement$Top$1, horizontal, composerImpl, 0);
            int i4 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, fillElement);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(function02);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$12);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i4))) {
                Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$13);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, composeUiNode$Companion$SetModifier$14);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            MiniProgress(0, composerImpl);
            float f = 12;
            Modifier m92paddingVpY3zN4$default = OffsetKt.m92paddingVpY3zN4$default(columnScopeInstance.weight(fillElement, true), f, 0.0f, 2);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
            int i5 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl, m92paddingVpY3zN4$default);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(function02);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$12);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i5))) {
                Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$13);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier3, composeUiNode$Companion$SetModifier$14);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ArtworkAnchors artworkAnchors = (ArtworkAnchors) composerImpl.consume(ArtworkAnchorsKt.LocalArtworkAnchors);
            ArtworkAnchor artworkAnchor = artworkAnchors != null ? artworkAnchors.mini : null;
            if (artworkAnchor != null) {
                artworkAnchor.cornerFraction = 0.16666667f;
            }
            ComponentsKt.m686ArtworkView1yyLQnY(42, 7, 3456, 48, composerImpl, ArtworkAnchorsKt.artworkAnchor(companion, artworkAnchor, false, composerImpl, 6, 2), currentTrack != null ? currentTrack.artworkKey : null, null, false);
            OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(f));
            Modifier weight = rowScopeInstance.weight(companion, 1.0f, true);
            ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement$Top$1, horizontal, composerImpl, 0);
            int i6 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope4 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier4 = Actual_jvmKt.materializeModifier(composerImpl, weight);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(function02);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope4, composeUiNode$Companion$SetModifier$12);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i6))) {
                Scale$$ExternalSyntheticOutline0.m(i6, composerImpl, i6, composeUiNode$Companion$SetModifier$13);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier4, composeUiNode$Companion$SetModifier$14);
            TextKt.m227Text4IGK_g(currentTrack != null ? currentTrack.getDisplayTitle() : "Nothing playing", null, theme.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(14, FontWeight.SemiBold, false, composerImpl, 4), composerImpl, 0, 3120, 55290);
            OffsetKt.Spacer(composerImpl, SizeKt.m97height3ABfNKs(companion, 2));
            if (currentTrack == null || (str = currentTrack.getDisplayArtist()) == null) {
                str = "—";
            }
            TextKt.m227Text4IGK_g(str, null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(12, null, false, composerImpl, 6), composerImpl, 0, 3120, 55290);
            composerImpl.end(true);
            OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(4));
            float f2 = 44;
            Modifier m103size3ABfNKs = SizeKt.m103size3ABfNKs(companion, f2);
            RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.CircleShape;
            Modifier clip = ClipKt.clip(m103size3ABfNKs, roundedCornerShape);
            Role role2 = new Role(0);
            composerImpl.startReplaceGroup(-327983112);
            boolean changedInstance = composerImpl.changedInstance(playerController2);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changedInstance) {
                obj = obj2;
            } else {
                obj = obj2;
            }
            rememberedValue3 = new RootViewKt$$ExternalSyntheticLambda4(playerController2, 18);
            composerImpl.updateRememberedValue(rememberedValue3);
            composerImpl.end(false);
            Modifier m38clickableXHw0xAI$default2 = ImageKt.m38clickableXHw0xAI$default(clip, false, null, role2, (Function0) rememberedValue3, 3);
            BiasAlignment biasAlignment = Alignment.Companion.Center;
            MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
            int i7 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope5 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier5 = Actual_jvmKt.materializeModifier(composerImpl, m38clickableXHw0xAI$default2);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                function0 = function02;
                composerImpl.createNode(function0);
            } else {
                function0 = function02;
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope5, composeUiNode$Companion$SetModifier$12);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i7))) {
                Scale$$ExternalSyntheticOutline0.m(i7, composerImpl, i7, composeUiNode$Companion$SetModifier$13);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier5, composeUiNode$Companion$SetModifier$14);
            Function0 function03 = function0;
            Object obj3 = obj;
            Dimension.m657SFIcon_UE9MAk(playingState ? "pause.fill" : "play.fill", null, 26, theme.textPrimary, playingState ? "Pause" : "Play", composerImpl, 384, 2);
            composerImpl.end(true);
            Modifier clip2 = ClipKt.clip(SizeKt.m104sizeVpY3zN4(companion, 40, f2), roundedCornerShape);
            Role role3 = new Role(0);
            composerImpl.startReplaceGroup(-327968127);
            boolean changedInstance2 = composerImpl.changedInstance(playerController2);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (changedInstance2 || rememberedValue4 == obj3) {
                rememberedValue4 = new RootViewKt$$ExternalSyntheticLambda4(playerController2, 19);
                composerImpl.updateRememberedValue(rememberedValue4);
            }
            composerImpl.end(false);
            Modifier m38clickableXHw0xAI$default3 = ImageKt.m38clickableXHw0xAI$default(clip2, false, null, role3, (Function0) rememberedValue4, 3);
            MeasurePolicy maybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
            int i8 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope6 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier6 = Actual_jvmKt.materializeModifier(composerImpl, m38clickableXHw0xAI$default3);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(function03);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy3, composeUiNode$Companion$SetModifier$1);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope6, composeUiNode$Companion$SetModifier$12);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i8))) {
                Scale$$ExternalSyntheticOutline0.m(i8, composerImpl, i8, composeUiNode$Companion$SetModifier$13);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier6, composeUiNode$Companion$SetModifier$14);
            Dimension.m657SFIcon_UE9MAk("forward.fill", null, 24, theme.textPrimary, "Next", composerImpl, 24966, 2);
            composerImpl.end(true);
            composerImpl.end(true);
            composerImpl.end(true);
            DurationKt.m732ThemedDividerrAjV9yQ(boxScopeInstance.align(companion, Alignment.Companion.TopCenter), 0.0f, composerImpl, 0, 2);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new PlayerEntryKt$$ExternalSyntheticLambda2(modifier, onOpen, i, 1);
        }
    }

    public static final void MiniProgress(int i, ComposerImpl composerImpl) {
        Double d;
        composerImpl.startRestartGroup(-1901863602);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            PlayerController player = App.getPlayer();
            RealStrongMemoryCache realStrongMemoryCache = player.clock;
            ((ParcelableSnapshotMutableDoubleState) realStrongMemoryCache.cache).getDoubleValue();
            double trackStart = player.getTrackStart() + 0.01d;
            Track currentTrack = player.getCurrentTrack();
            double max = Math.max(trackStart, (currentTrack == null || (d = currentTrack.cueEnd) == null) ? player.duration : d.doubleValue()) - player.getTrackStart();
            zaa.m670SlimProgressBar942rkJo(max > 0.0d ? player.elapsed(((ParcelableSnapshotMutableDoubleState) realStrongMemoryCache.weakMemoryCache).getDoubleValue()) / max : 0.0d, null, 0.0f, true, composerImpl, 3072);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MainActivityKt$$ExternalSyntheticLambda0(i, 28);
        }
    }
}
