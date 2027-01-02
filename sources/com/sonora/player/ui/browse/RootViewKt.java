package com.sonora.player.ui.browse;

import android.graphics.Bitmap;
import androidx.collection.internal.Lock;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.AndroidWindowInsets;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.FixedIntInsets;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.text.TextFieldSizeKt$textFieldMinSize$1;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusOwner;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.modifier.ProvidableModifierLocal;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.loader.app.LoaderManagerImpl;
import coil.decode.BitmapFactoryDecoder$$ExternalSyntheticLambda0;
import coil.disk.DiskLruCache$$ExternalSyntheticLambda0;
import coil.size.Dimension;
import coil.util.Bitmaps;
import com.sonora.player.App;
import com.sonora.player.App$$ExternalSyntheticLambda3;
import com.sonora.player.MainActivityKt$$ExternalSyntheticLambda0;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.ui.common.AlertButton;
import com.sonora.player.ui.common.ArtworkAnchors;
import com.sonora.player.ui.common.ArtworkAnchorsKt;
import com.sonora.player.ui.common.ButtonRole;
import com.sonora.player.ui.common.DialogsKt;
import com.sonora.player.ui.common.DialogsKt$$ExternalSyntheticLambda8;
import com.sonora.player.ui.common.ListsKt$$ExternalSyntheticLambda14;
import com.sonora.player.ui.common.ListsKt$ChoiceDialog$2;
import com.sonora.player.ui.common.SonoraThemeKt;
import com.sonora.player.ui.common.TabItem;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.common.ThemeManager;
import com.sonora.player.ui.nav.Navigator;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationKt;
import kotlinx.coroutines.CoroutineContextKt$$ExternalSyntheticLambda0;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public abstract class RootViewKt {
    public static final List tabs = CollectionsKt__CollectionsKt.listOf((Object[]) new TabItem[]{new TabItem("Library", "music.note.house"), new TabItem("Search", "magnifyingglass"), new TabItem("Queue", "list.bullet"), new TabItem("Settings", "gearshape")});
    public static final float miniPlayerHeight = 64;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v55 */
    /* JADX WARN: Type inference failed for: r1v56, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v57 */
    public static final void RootView(int i, ComposerImpl composerImpl) {
        MutableState mutableState;
        Object obj;
        MutableState mutableState2;
        Unit unit;
        boolean z;
        Object obj2;
        MutableState mutableState3;
        boolean z2;
        final PlayerController playerController;
        Object obj3;
        ?? r1;
        int i2 = 6;
        composerImpl.startRestartGroup(-1991857064);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            PlayerController player = App.getPlayer();
            MediaLibrary library = App.getLibrary();
            AppSettings settings = App.getSettings();
            ThemeManager themeManager = (ThemeManager) composerImpl.consume(SonoraThemeKt.LocalThemeManager);
            final Theme theme = themeManager.getTheme();
            final FocusOwner focusOwner = (FocusOwner) composerImpl.consume(CompositionLocalsKt.LocalFocusManager);
            Object[] objArr = new Object[0];
            composerImpl.startReplaceGroup(1556493121);
            Object rememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
            Object obj4 = rememberedValue;
            if (rememberedValue == neverEqualPolicy) {
                App$$ExternalSyntheticLambda3 app$$ExternalSyntheticLambda3 = new App$$ExternalSyntheticLambda3(27);
                composerImpl.updateRememberedValue(app$$ExternalSyntheticLambda3);
                obj4 = app$$ExternalSyntheticLambda3;
            }
            composerImpl.end(false);
            final ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = (ParcelableSnapshotMutableIntState) MathHelpersKt.rememberSaveable(objArr, null, (Function0) obj4, composerImpl, 3072, 6);
            composerImpl.startReplaceGroup(1556500678);
            Object rememberedValue2 = composerImpl.rememberedValue();
            Object obj5 = rememberedValue2;
            if (rememberedValue2 == neverEqualPolicy) {
                ArtworkAnchors artworkAnchors = new ArtworkAnchors();
                composerImpl.updateRememberedValue(artworkAnchors);
                obj5 = artworkAnchors;
            }
            ArtworkAnchors anchors = (ArtworkAnchors) obj5;
            composerImpl.end(false);
            Intrinsics.checkNotNullParameter(anchors, "anchors");
            composerImpl.startReplaceGroup(631098341);
            Object[] objArr2 = new Object[0];
            CoroutineContextKt$$ExternalSyntheticLambda0 coroutineContextKt$$ExternalSyntheticLambda0 = new CoroutineContextKt$$ExternalSyntheticLambda0(16);
            DiskLruCache$$ExternalSyntheticLambda0 diskLruCache$$ExternalSyntheticLambda0 = new DiskLruCache$$ExternalSyntheticLambda0(11, anchors);
            LoaderManagerImpl loaderManagerImpl = SaverKt.AutoSaver;
            LoaderManagerImpl loaderManagerImpl2 = new LoaderManagerImpl(coroutineContextKt$$ExternalSyntheticLambda0, i2, diskLruCache$$ExternalSyntheticLambda0);
            composerImpl.startReplaceGroup(1447904777);
            boolean changedInstance = composerImpl.changedInstance(anchors);
            Object rememberedValue3 = composerImpl.rememberedValue();
            Object obj6 = rememberedValue3;
            if (changedInstance || rememberedValue3 == neverEqualPolicy) {
                BitmapFactoryDecoder$$ExternalSyntheticLambda0 bitmapFactoryDecoder$$ExternalSyntheticLambda0 = new BitmapFactoryDecoder$$ExternalSyntheticLambda0(9, anchors);
                composerImpl.updateRememberedValue(bitmapFactoryDecoder$$ExternalSyntheticLambda0);
                obj6 = bitmapFactoryDecoder$$ExternalSyntheticLambda0;
            }
            composerImpl.end(false);
            final PlayerTransition playerTransition = (PlayerTransition) MathHelpersKt.rememberSaveable(objArr2, loaderManagerImpl2, (Function0) obj6, composerImpl, 0, 4);
            Object rememberedValue4 = composerImpl.rememberedValue();
            Object obj7 = rememberedValue4;
            if (rememberedValue4 == neverEqualPolicy) {
                obj7 = Transition$$ExternalSyntheticOutline0.m(AnchoredGroupPath.createCompositionCoroutineScope(composerImpl), composerImpl);
            }
            playerTransition.scope = ((CompositionScopedCoroutineScopeCanceller) obj7).coroutineScope;
            composerImpl.end(false);
            boolean isShown = playerTransition.isShown();
            composerImpl.startReplaceGroup(1556505643);
            Object rememberedValue5 = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy2 = NeverEqualPolicy.INSTANCE$3;
            Object obj8 = rememberedValue5;
            if (rememberedValue5 == neverEqualPolicy) {
                ParcelableSnapshotMutableState mutableStateOf = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, neverEqualPolicy2);
                composerImpl.updateRememberedValue(mutableStateOf);
                obj8 = mutableStateOf;
            }
            MutableState mutableState4 = (MutableState) obj8;
            Object m = ErrorCode$EnumUnboxingLocalUtility.m(1556507755, composerImpl, false);
            Object obj9 = m;
            if (m == neverEqualPolicy) {
                ParcelableSnapshotMutableState mutableStateOf2 = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, neverEqualPolicy2);
                composerImpl.updateRememberedValue(mutableStateOf2);
                obj9 = mutableStateOf2;
            }
            MutableState mutableState5 = (MutableState) obj9;
            composerImpl.end(false);
            Object[] objArr3 = new Object[0];
            composerImpl.startReplaceGroup(1556514530);
            Object rememberedValue6 = composerImpl.rememberedValue();
            Object obj10 = rememberedValue6;
            if (rememberedValue6 == neverEqualPolicy) {
                App$$ExternalSyntheticLambda3 app$$ExternalSyntheticLambda32 = new App$$ExternalSyntheticLambda3(28);
                composerImpl.updateRememberedValue(app$$ExternalSyntheticLambda32);
                obj10 = app$$ExternalSyntheticLambda32;
            }
            composerImpl.end(false);
            MutableState mutableState6 = (MutableState) MathHelpersKt.rememberSaveable(objArr3, null, (Function0) obj10, composerImpl, 3072, 6);
            composerImpl.startReplaceGroup(1556521109);
            Object rememberedValue7 = composerImpl.rememberedValue();
            if (rememberedValue7 == neverEqualPolicy) {
                int size = tabs.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i3 = 0; i3 < size; i3++) {
                    arrayList.add(new Navigator());
                }
                composerImpl.updateRememberedValue(arrayList);
                rememberedValue7 = arrayList;
            }
            final List list = (List) rememberedValue7;
            Object m2 = ErrorCode$EnumUnboxingLocalUtility.m(1556523119, composerImpl, false);
            Object obj11 = m2;
            if (m2 == neverEqualPolicy) {
                ParcelableSnapshotMutableState mutableStateOf3 = AnchoredGroupPath.mutableStateOf(Dimension.listOf(0), neverEqualPolicy2);
                composerImpl.updateRememberedValue(mutableStateOf3);
                obj11 = mutableStateOf3;
            }
            final MutableState mutableState7 = (MutableState) obj11;
            composerImpl.end(false);
            WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
            WindowInsetsHolder current = Arrangement$End$1.current(composerImpl);
            final Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
            composerImpl.startReplaceGroup(1556537329);
            AndroidWindowInsets androidWindowInsets = current.ime;
            boolean changed = composerImpl.changed(androidWindowInsets) | composerImpl.changed(density);
            Object rememberedValue8 = composerImpl.rememberedValue();
            Object obj12 = rememberedValue8;
            if (changed || rememberedValue8 == neverEqualPolicy) {
                DerivedSnapshotState derivedStateOf = AnchoredGroupPath.derivedStateOf(new BitmapFactoryDecoder$$ExternalSyntheticLambda0(androidWindowInsets, density));
                composerImpl.updateRememberedValue(derivedStateOf);
                obj12 = derivedStateOf;
            }
            final State state = (State) obj12;
            composerImpl.end(false);
            Bitmap bitmap = (Bitmap) player.currentArtwork$delegate.getValue();
            composerImpl.startReplaceGroup(1556551646);
            boolean changedInstance2 = composerImpl.changedInstance(themeManager) | composerImpl.changedInstance(bitmap);
            Object rememberedValue9 = composerImpl.rememberedValue();
            Object obj13 = rememberedValue9;
            if (changedInstance2 || rememberedValue9 == neverEqualPolicy) {
                RootViewKt$RootView$1$1 rootViewKt$RootView$1$1 = new RootViewKt$RootView$1$1(themeManager, bitmap, null);
                composerImpl.updateRememberedValue(rootViewKt$RootView$1$1);
                obj13 = rootViewKt$RootView$1$1;
            }
            composerImpl.end(false);
            AnchoredGroupPath.LaunchedEffect(composerImpl, bitmap, (Function2) obj13);
            Boolean valueOf = Boolean.valueOf(settings.getUseAlbumArtColors());
            composerImpl.startReplaceGroup(1556554856);
            boolean changedInstance3 = composerImpl.changedInstance(themeManager);
            Object rememberedValue10 = composerImpl.rememberedValue();
            Object obj14 = rememberedValue10;
            if (changedInstance3 || rememberedValue10 == neverEqualPolicy) {
                RootViewKt$RootView$2$1 rootViewKt$RootView$2$1 = new RootViewKt$RootView$2$1(themeManager, null);
                composerImpl.updateRememberedValue(rootViewKt$RootView$2$1);
                obj14 = rootViewKt$RootView$2$1;
            }
            composerImpl.end(false);
            AnchoredGroupPath.LaunchedEffect(composerImpl, valueOf, (Function2) obj14);
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = player.errorMessage$delegate;
            String str = (String) parcelableSnapshotMutableState.getValue();
            composerImpl.startReplaceGroup(1556562437);
            boolean changed2 = composerImpl.changed(str) | composerImpl.changed(isShown);
            Object rememberedValue11 = composerImpl.rememberedValue();
            if (changed2 || rememberedValue11 == neverEqualPolicy) {
                mutableState = mutableState4;
                RootViewKt$RootView$3$1 rootViewKt$RootView$3$1 = new RootViewKt$RootView$3$1(str, isShown, mutableState, null);
                composerImpl.updateRememberedValue(rootViewKt$RootView$3$1);
                obj = rootViewKt$RootView$3$1;
            } else {
                mutableState = mutableState4;
                obj = rememberedValue11;
            }
            composerImpl.end(false);
            AnchoredGroupPath.LaunchedEffect(composerImpl, str, (Function2) obj);
            Unit unit2 = Unit.INSTANCE;
            composerImpl.startReplaceGroup(1556575334);
            boolean changedInstance4 = composerImpl.changedInstance(library) | composerImpl.changedInstance(playerTransition) | composerImpl.changed(mutableState6);
            Object rememberedValue12 = composerImpl.rememberedValue();
            if (changedInstance4 || rememberedValue12 == neverEqualPolicy) {
                mutableState2 = mutableState;
                unit = unit2;
                RootViewKt$RootView$4$1 rootViewKt$RootView$4$1 = new RootViewKt$RootView$4$1(library, playerTransition, mutableState6, mutableState5, null);
                composerImpl.updateRememberedValue(rootViewKt$RootView$4$1);
                rememberedValue12 = rootViewKt$RootView$4$1;
            } else {
                mutableState2 = mutableState;
                unit = unit2;
            }
            int i4 = 0;
            composerImpl.end(false);
            AnchoredGroupPath.LaunchedEffect(composerImpl, unit, (Function2) rememberedValue12);
            composerImpl.startReplaceGroup(1556589988);
            Object rememberedValue13 = composerImpl.rememberedValue();
            Object obj15 = rememberedValue13;
            if (rememberedValue13 == neverEqualPolicy) {
                DerivedSnapshotState derivedStateOf2 = AnchoredGroupPath.derivedStateOf(new RootViewKt$$ExternalSyntheticLambda4(player, i4));
                composerImpl.updateRememberedValue(derivedStateOf2);
                obj15 = derivedStateOf2;
            }
            final State state2 = (State) obj15;
            composerImpl.end(false);
            boolean z3 = ((Boolean) state2.getValue()).booleanValue() && !((Boolean) state.getValue()).booleanValue();
            composerImpl.startReplaceGroup(1556594744);
            boolean changed3 = composerImpl.changed(playerTransition);
            Object rememberedValue14 = composerImpl.rememberedValue();
            if (changed3 || rememberedValue14 == neverEqualPolicy) {
                z = false;
                RootViewKt$$ExternalSyntheticLambda5 rootViewKt$$ExternalSyntheticLambda5 = new RootViewKt$$ExternalSyntheticLambda5(playerTransition, false ? 1 : 0);
                composerImpl.updateRememberedValue(rootViewKt$$ExternalSyntheticLambda5);
                obj2 = rootViewKt$$ExternalSyntheticLambda5;
            } else {
                z = false;
                obj2 = rememberedValue14;
            }
            final Function0 function0 = (Function0) obj2;
            composerImpl.end(z);
            composerImpl.startReplaceGroup(1556597335);
            boolean changed4 = composerImpl.changed(playerTransition);
            Object rememberedValue15 = composerImpl.rememberedValue();
            Object obj16 = rememberedValue15;
            if (changed4 || rememberedValue15 == neverEqualPolicy) {
                RootViewKt$$ExternalSyntheticLambda5 rootViewKt$$ExternalSyntheticLambda52 = new RootViewKt$$ExternalSyntheticLambda5(playerTransition, 1);
                composerImpl.updateRememberedValue(rootViewKt$$ExternalSyntheticLambda52);
                obj16 = rootViewKt$$ExternalSyntheticLambda52;
            }
            final Function0 function02 = (Function0) obj16;
            composerImpl.end(false);
            final boolean rememberReduceMotion = SonoraThemeKt.rememberReduceMotion(composerImpl);
            final int m336toArgb8_81llA = ColorKt.m336toArgb8_81llA(theme.surfaceElevated);
            composerImpl.startReplaceGroup(1556605510);
            boolean changedInstance5 = composerImpl.changedInstance(playerTransition) | composerImpl.changed(rememberReduceMotion) | composerImpl.changed(z3) | composerImpl.changed(density) | composerImpl.changed(m336toArgb8_81llA) | composerImpl.changedInstance(player);
            Object rememberedValue16 = composerImpl.rememberedValue();
            if (changedInstance5 || rememberedValue16 == neverEqualPolicy) {
                mutableState3 = mutableState2;
                z2 = isShown;
                playerController = player;
                final boolean z4 = z3;
                Function0 function03 = new Function0() { // from class: com.sonora.player.ui.browse.RootViewKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        PlayerTransition playerTransition2 = PlayerTransition.this;
                        playerTransition2.animationsOff = rememberReduceMotion;
                        playerTransition2.miniUsable = z4;
                        playerTransition2.hasTrack = ((Boolean) state2.getValue()).booleanValue();
                        density.getDensity();
                        playerTransition2.placeholderArgb = m336toArgb8_81llA;
                        playerTransition2.artwork = new RootViewKt$$ExternalSyntheticLambda4(playerController, 16);
                        return Unit.INSTANCE;
                    }
                };
                composerImpl.updateRememberedValue(function03);
                obj3 = function03;
            } else {
                z2 = isShown;
                playerController = player;
                mutableState3 = mutableState2;
                obj3 = rememberedValue16;
            }
            composerImpl.end(false);
            AnchoredGroupPath.SideEffect((Function0) obj3, composerImpl);
            final boolean z5 = z2;
            final boolean z6 = z3;
            AnchoredGroupPath.CompositionLocalProvider(ArtworkAnchorsKt.LocalArtworkAnchors.defaultProvidedValue$runtime_release(anchors), ThreadMap_jvmKt.rememberComposableLambda(585281816, new Function2() { // from class: com.sonora.player.ui.browse.RootViewKt$RootView$6
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r5v6 */
                /* JADX WARN: Type inference failed for: r5v7, types: [boolean, int] */
                /* JADX WARN: Type inference failed for: r5v8 */
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj17, Object obj18) {
                    PlayerTransition playerTransition2;
                    boolean z7;
                    ?? r5;
                    ComposerImpl composerImpl2 = (ComposerImpl) obj17;
                    if ((((Number) obj18).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    } else {
                        FillElement fillElement = SizeKt.FillWholeMaxSize;
                        Theme theme2 = Theme.this;
                        Lock lock = ColorKt.RectangleShape;
                        long j = theme2.background;
                        Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(fillElement, j, lock);
                        BiasAlignment biasAlignment = Alignment.Companion.TopStart;
                        MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                        int i5 = composerImpl2.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
                        Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl2, m34backgroundbw27NRU);
                        ComposeUiNode.Companion.getClass();
                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                        composerImpl2.startReusableNode();
                        if (composerImpl2.inserting) {
                            composerImpl2.createNode(layoutNode$Companion$Constructor$1);
                        } else {
                            composerImpl2.useNode();
                        }
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
                        AnchoredGroupPath.m237setimpl(composerImpl2, maybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                        AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$12);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetCompositeKeyHash;
                        if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i5))) {
                            Scale$$ExternalSyntheticOutline0.m(i5, composerImpl2, i5, composeUiNode$Companion$SetModifier$13);
                        }
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetModifier;
                        AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier, composeUiNode$Companion$SetModifier$14);
                        FixedIntInsets fixedIntInsets = new FixedIntInsets();
                        final ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState2 = parcelableSnapshotMutableIntState;
                        final List list2 = list;
                        FocusOwner focusOwner2 = focusOwner;
                        final MutableState mutableState8 = mutableState7;
                        ComposableLambdaImpl rememberComposableLambda = ThreadMap_jvmKt.rememberComposableLambda(175669155, new RootViewKt$RootView$6$1$1(parcelableSnapshotMutableIntState2, list2, focusOwner2, mutableState8, 0), composerImpl2);
                        final State state3 = state2;
                        final PlayerTransition playerTransition3 = playerTransition;
                        final boolean z8 = z6;
                        final boolean z9 = z5;
                        final State state4 = state;
                        final Function0 function04 = function02;
                        ScaffoldKt.m220ScaffoldTvnljyQ(null, null, rememberComposableLambda, null, null, 0, theme2.background, 0L, fixedIntInsets, ThreadMap_jvmKt.rememberComposableLambda(-1333267475, new Function3() { // from class: com.sonora.player.ui.browse.RootViewKt$RootView$6$1$2
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj19, Object obj20, Object obj21) {
                                int i6 = 2;
                                PaddingValues inner = (PaddingValues) obj19;
                                ComposerImpl composerImpl3 = (ComposerImpl) obj20;
                                int intValue = ((Number) obj21).intValue();
                                Intrinsics.checkNotNullParameter(inner, "inner");
                                if ((intValue & 6) == 0) {
                                    intValue |= composerImpl3.changed(inner) ? 4 : 2;
                                }
                                if ((intValue & 19) == 18 && composerImpl3.getSkipping()) {
                                    composerImpl3.skipToGroupEnd();
                                } else {
                                    Modifier padding = OffsetKt.padding(Modifier.Companion.$$INSTANCE, inner);
                                    ProvidableModifierLocal providableModifierLocal = WindowInsetsPaddingKt.ModifierLocalConsumedWindowInsets;
                                    Modifier then = Actual_jvmKt.composed(padding, new TextFieldSizeKt$textFieldMinSize$1(i6, inner)).then(SizeKt.FillWholeMaxSize);
                                    MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                                    int i7 = composerImpl3.compoundKeyHash;
                                    PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl3.currentCompositionLocalScope();
                                    Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl3, then);
                                    ComposeUiNode.Companion.getClass();
                                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
                                    composerImpl3.startReusableNode();
                                    if (composerImpl3.inserting) {
                                        composerImpl3.createNode(layoutNode$Companion$Constructor$12);
                                    } else {
                                        composerImpl3.useNode();
                                    }
                                    AnchoredGroupPath.m237setimpl(composerImpl3, maybeCachedBoxMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                                    AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                    if (composerImpl3.inserting || !Intrinsics.areEqual(composerImpl3.rememberedValue(), Integer.valueOf(i7))) {
                                        Scale$$ExternalSyntheticOutline0.m(i7, composerImpl3, i7, composeUiNode$Companion$SetModifier$15);
                                    }
                                    AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier2, ComposeUiNode.Companion.SetModifier);
                                    AnchoredGroupPath.CompositionLocalProvider(SonoraThemeKt.LocalMiniPlayerClearance.defaultProvidedValue$runtime_release(new Dp(z8 ? RootViewKt.miniPlayerHeight : 0)), ThreadMap_jvmKt.rememberComposableLambda(-860040985, new RootViewKt$RootView$6$1$2$1$1(z9, parcelableSnapshotMutableIntState2, mutableState8, list2, state4, state3, playerTransition3, function04), composerImpl3), composerImpl3, 56);
                                    composerImpl3.end(true);
                                }
                                return Unit.INSTANCE;
                            }
                        }, composerImpl2), composerImpl2, 805306752);
                        composerImpl2.startReplaceGroup(-1216850911);
                        if (((Boolean) playerTransition3.isPresent$delegate.getValue()).booleanValue()) {
                            playerTransition2 = playerTransition3;
                            Function0 function05 = function0;
                            z7 = z9;
                            r5 = 0;
                            IntSizeKt.BackHandler(z7, function05, composerImpl2, 0);
                            composerImpl2.startReplaceGroup(-1216835849);
                            boolean changedInstance6 = composerImpl2.changedInstance(playerTransition2);
                            Object rememberedValue17 = composerImpl2.rememberedValue();
                            Object obj19 = Composer$Companion.Empty;
                            if (changedInstance6 || rememberedValue17 == obj19) {
                                rememberedValue17 = new RootViewKt$RootView$6$1$3$1(playerTransition2, null);
                                composerImpl2.updateRememberedValue(rememberedValue17);
                            }
                            composerImpl2.end(false);
                            Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(fillElement, playerTransition2, (Function2) rememberedValue17);
                            composerImpl2.startReplaceGroup(-1216828306);
                            boolean changedInstance7 = composerImpl2.changedInstance(playerTransition2);
                            Object rememberedValue18 = composerImpl2.rememberedValue();
                            if (changedInstance7 || rememberedValue18 == obj19) {
                                rememberedValue18 = new PlayerTransitionKt$$ExternalSyntheticLambda1(playerTransition2, 3);
                                composerImpl2.updateRememberedValue(rememberedValue18);
                            }
                            composerImpl2.end(false);
                            Modifier graphicsLayer = ColorKt.graphicsLayer(pointerInput, (Function1) rememberedValue18);
                            composerImpl2.startReplaceGroup(-1216823576);
                            boolean changedInstance8 = composerImpl2.changedInstance(playerTransition2);
                            Object rememberedValue19 = composerImpl2.rememberedValue();
                            if (changedInstance8 || rememberedValue19 == obj19) {
                                rememberedValue19 = new PlayerTransitionKt$$ExternalSyntheticLambda1(playerTransition2, 4);
                                composerImpl2.updateRememberedValue(rememberedValue19);
                            }
                            composerImpl2.end(false);
                            Modifier m34backgroundbw27NRU2 = ImageKt.m34backgroundbw27NRU(LayoutIdKt.onPlaced(graphicsLayer, (Function1) rememberedValue19), j, lock);
                            MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                            int i6 = composerImpl2.compoundKeyHash;
                            PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl2.currentCompositionLocalScope();
                            Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl2, m34backgroundbw27NRU2);
                            composerImpl2.startReusableNode();
                            if (composerImpl2.inserting) {
                                composerImpl2.createNode(layoutNode$Companion$Constructor$1);
                            } else {
                                composerImpl2.useNode();
                            }
                            AnchoredGroupPath.m237setimpl(composerImpl2, maybeCachedBoxMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
                            AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$12);
                            if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i6))) {
                                Scale$$ExternalSyntheticOutline0.m(i6, composerImpl2, i6, composeUiNode$Companion$SetModifier$13);
                            }
                            AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier2, composeUiNode$Companion$SetModifier$14);
                            AnchoredGroupPath.CompositionLocalProvider(new ProvidedValue[]{SonoraThemeKt.LocalDismiss.defaultProvidedValue$runtime_release(function05), SonoraThemeKt.LocalBackAction.defaultProvidedValue$runtime_release(null), SonoraThemeKt.LocalMiniPlayerClearance.defaultProvidedValue$runtime_release(new Dp(0)), ArtworkAnchorsKt.LocalPlayerTransitionHost.defaultProvidedValue$runtime_release(playerTransition2), ArtworkAnchorsKt.LocalArtworkAnchorsActive.defaultProvidedValue$runtime_release(Boolean.FALSE)}, ThreadMap_jvmKt.rememberComposableLambda(1871625727, new ListsKt$ChoiceDialog$2(function05, 3), composerImpl2), composerImpl2, 56);
                            composerImpl2.end(true);
                        } else {
                            playerTransition2 = playerTransition3;
                            z7 = z9;
                            r5 = 0;
                        }
                        composerImpl2.end(r5);
                        Bitmaps.PlayerTransitionOverlay(playerTransition2, null, composerImpl2, r5);
                        composerImpl2.startReplaceGroup(-1216799030);
                        if (z7) {
                            AnchoredGroupPath.CompositionLocalProvider(SonoraThemeKt.LocalMiniPlayerClearance.defaultProvidedValue$runtime_release(new Dp((float) r5)), ThreadMap_jvmKt.rememberComposableLambda(1922815024, new RootViewKt$RootView$6$1$7(0), composerImpl2), composerImpl2, 56);
                        }
                        composerImpl2.end(r5);
                        composerImpl2.end(true);
                    }
                    return Unit.INSTANCE;
                }
            }, composerImpl), composerImpl, 56);
            composerImpl.startReplaceGroup(1556802357);
            if (((Boolean) mutableState3.getValue()).booleanValue()) {
                String str2 = (String) parcelableSnapshotMutableState.getValue();
                if (str2 == null) {
                    str2 = "";
                }
                ButtonRole buttonRole = ButtonRole.cancel;
                composerImpl.startReplaceGroup(1556808418);
                boolean changedInstance6 = composerImpl.changedInstance(playerController);
                Object rememberedValue17 = composerImpl.rememberedValue();
                Object obj17 = rememberedValue17;
                if (changedInstance6 || rememberedValue17 == neverEqualPolicy) {
                    RootViewKt$$ExternalSyntheticLambda4 rootViewKt$$ExternalSyntheticLambda4 = new RootViewKt$$ExternalSyntheticLambda4(playerController, 17);
                    composerImpl.updateRememberedValue(rootViewKt$$ExternalSyntheticLambda4);
                    obj17 = rootViewKt$$ExternalSyntheticLambda4;
                }
                composerImpl.end(false);
                List listOf = Dimension.listOf(new AlertButton("OK", buttonRole, (Function0) obj17, 4));
                composerImpl.startReplaceGroup(1556810307);
                Object rememberedValue18 = composerImpl.rememberedValue();
                Object obj18 = rememberedValue18;
                if (rememberedValue18 == neverEqualPolicy) {
                    ListsKt$$ExternalSyntheticLambda14 listsKt$$ExternalSyntheticLambda14 = new ListsKt$$ExternalSyntheticLambda14(mutableState3, 24);
                    composerImpl.updateRememberedValue(listsKt$$ExternalSyntheticLambda14);
                    obj18 = listsKt$$ExternalSyntheticLambda14;
                }
                composerImpl.end(false);
                DialogsKt.ThemedAlert("Playback problem", str2, listOf, (Function0) obj18, composerImpl, 3078, 0);
            }
            composerImpl.end(false);
            composerImpl.startReplaceGroup(1556811923);
            if (((Boolean) mutableState5.getValue()).booleanValue()) {
                composerImpl.startReplaceGroup(1556814024);
                Object rememberedValue19 = composerImpl.rememberedValue();
                Object obj19 = rememberedValue19;
                if (rememberedValue19 == neverEqualPolicy) {
                    ListsKt$$ExternalSyntheticLambda14 listsKt$$ExternalSyntheticLambda142 = new ListsKt$$ExternalSyntheticLambda14(mutableState5, 23);
                    composerImpl.updateRememberedValue(listsKt$$ExternalSyntheticLambda142);
                    obj19 = listsKt$$ExternalSyntheticLambda142;
                }
                r1 = 0;
                composerImpl.end(false);
                DurationKt.DuplicateReviewSheet((Function0) obj19, composerImpl, 6);
            } else {
                r1 = 0;
            }
            composerImpl.end(r1);
            CloseableKt.FileDeletionHost(r1, composerImpl);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MainActivityKt$$ExternalSyntheticLambda0(i, 17);
        }
    }

    public static final void TabLifecycle(boolean z, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-2058771961);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(composableLambdaImpl) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            ProvidableCompositionLocal providableCompositionLocal = LocalLifecycleOwnerKt.LocalLifecycleOwner;
            LifecycleOwner lifecycleOwner = (LifecycleOwner) composerImpl.consume(providableCompositionLocal);
            composerImpl.startReplaceGroup(649434391);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (rememberedValue == obj) {
                rememberedValue = new TabLifecycleOwner();
                composerImpl.updateRememberedValue(rememberedValue);
            }
            TabLifecycleOwner tabLifecycleOwner = (TabLifecycleOwner) rememberedValue;
            composerImpl.end(false);
            int i3 = i2 & 14;
            Object rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(Boolean.valueOf(z), composerImpl);
            composerImpl.startReplaceGroup(649438141);
            boolean changedInstance = composerImpl.changedInstance(tabLifecycleOwner) | composerImpl.changedInstance(lifecycleOwner) | composerImpl.changed(rememberUpdatedState);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue2 == obj) {
                rememberedValue2 = new DialogsKt$$ExternalSyntheticLambda8(lifecycleOwner, tabLifecycleOwner, rememberUpdatedState, 9);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            AnchoredGroupPath.DisposableEffect(lifecycleOwner, (Function1) rememberedValue2, composerImpl);
            composerImpl.startReplaceGroup(649448398);
            boolean changedInstance2 = (i3 == 4) | composerImpl.changedInstance(tabLifecycleOwner) | composerImpl.changedInstance(lifecycleOwner);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changedInstance2 || rememberedValue3 == obj) {
                rememberedValue3 = new RootViewKt$$ExternalSyntheticLambda14(tabLifecycleOwner, lifecycleOwner, z);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            composerImpl.end(false);
            AnchoredGroupPath.SideEffect((Function0) rememberedValue3, composerImpl);
            composerImpl.startReplaceGroup(649451116);
            boolean changedInstance3 = composerImpl.changedInstance(tabLifecycleOwner);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (changedInstance3 || rememberedValue4 == obj) {
                rememberedValue4 = new DiskLruCache$$ExternalSyntheticLambda0(12, tabLifecycleOwner);
                composerImpl.updateRememberedValue(rememberedValue4);
            }
            composerImpl.end(false);
            AnchoredGroupPath.DisposableEffect(tabLifecycleOwner, (Function1) rememberedValue4, composerImpl);
            AnchoredGroupPath.CompositionLocalProvider(providableCompositionLocal.defaultProvidedValue$runtime_release(tabLifecycleOwner), composableLambdaImpl, composerImpl, (i2 & 112) | 8);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new RootViewKt$$ExternalSyntheticLambda16(z, composableLambdaImpl, i);
        }
    }

    public static final void TabStack(final int i, List list, final ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i2) {
        int i3;
        composerImpl.startRestartGroup(-225080121);
        if ((i2 & 6) == 0) {
            i3 = (composerImpl.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerImpl.changedInstance(list) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerImpl.changedInstance(composableLambdaImpl) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            FillElement fillElement = SizeKt.FillWholeMaxSize;
            composerImpl.startReplaceGroup(1145260873);
            boolean z = (i3 & 14) == 4;
            Object rememberedValue = composerImpl.rememberedValue();
            if (z || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new RootViewKt$TabStack$2$1(i, 0);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) rememberedValue;
            composerImpl.end(false);
            int i4 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, fillElement);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, measurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i4))) {
                Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            composerImpl.startReplaceGroup(1935142496);
            int size = tabs.size();
            final int i5 = 0;
            while (i5 < size) {
                composerImpl.startReplaceGroup(1935143908);
                if (list.contains(Integer.valueOf(i5)) || i5 == i) {
                    composerImpl.startMovableGroup(1935145874, Integer.valueOf(i5));
                    Modifier layoutId = LayoutIdKt.layoutId(Integer.valueOf(i5));
                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                    int i6 = composerImpl.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
                    Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, layoutId);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(layoutNode$Companion$Constructor$12);
                    } else {
                        composerImpl.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i6))) {
                        Scale$$ExternalSyntheticOutline0.m(i6, composerImpl, i6, composeUiNode$Companion$SetModifier$12);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, ComposeUiNode.Companion.SetModifier);
                    AnchoredGroupPath.CompositionLocalProvider(ArtworkAnchorsKt.LocalArtworkAnchorsActive.defaultProvidedValue$runtime_release(Boolean.valueOf(i5 == i)), ThreadMap_jvmKt.rememberComposableLambda(-420997464, new Function2() { // from class: com.sonora.player.ui.browse.RootViewKt$TabStack$1$1$1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ComposerImpl composerImpl2 = (ComposerImpl) obj;
                            if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                                composerImpl2.skipToGroupEnd();
                            } else {
                                int i7 = i;
                                final int i8 = i5;
                                boolean z2 = i8 == i7;
                                final ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImpl;
                                RootViewKt.TabLifecycle(z2, ThreadMap_jvmKt.rememberComposableLambda(2066078565, new Function2() { // from class: com.sonora.player.ui.browse.RootViewKt$TabStack$1$1$1.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj3, Object obj4) {
                                        ComposerImpl composerImpl3 = (ComposerImpl) obj3;
                                        if ((((Number) obj4).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                                            composerImpl3.skipToGroupEnd();
                                        } else {
                                            ComposableLambdaImpl.this.invoke((Object) Integer.valueOf(i8), (Object) composerImpl3, (Object) 0);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }, composerImpl2), composerImpl2, 48);
                            }
                            return Unit.INSTANCE;
                        }
                    }, composerImpl), composerImpl, 56);
                    composerImpl.end(true);
                    composerImpl.end(false);
                }
                composerImpl.end(false);
                i5++;
            }
            composerImpl.end(false);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new RootViewKt$$ExternalSyntheticLambda12(i, list, composableLambdaImpl, i2);
        }
    }
}
