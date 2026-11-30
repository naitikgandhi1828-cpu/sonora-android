package com.sonora.player.ui.dsp;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.IntSize;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.drive.DriveAPI$$ExternalSyntheticLambda4;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.ui.common.MenusKt$ThemedMenu$1;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.player.NowPlayingViewKt$$ExternalSyntheticLambda40;
import com.sonora.player.ui.player.TrackInfoViewKt$$ExternalSyntheticLambda1;
import com.sonora.player.ui.tags.TagsUiSupportKt$$ExternalSyntheticLambda0;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.ContextScope;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import sh.calvin.reorderable.DraggableKt$draggable$3;
import sh.calvin.reorderable.ReorderableCollectionItemScopeImpl;
import sh.calvin.reorderable.ReorderableLazyListState;
import sh.calvin.reorderable.ScrollerKt$$ExternalSyntheticLambda0;

/* loaded from: classes.dex */
public final class DspPartsKt$ToggleCard$1 implements Function3 {
    public final /* synthetic */ Object $content;
    public final /* synthetic */ boolean $isOn;
    public final /* synthetic */ Object $onChange;
    public final /* synthetic */ int $r8$classId = 1;
    public final /* synthetic */ Object $symbol;
    public final /* synthetic */ Object $title;

    public DspPartsKt$ToggleCard$1(State state, PlayerController playerController, AppSettings appSettings, String str, boolean z) {
        this.$onChange = playerController;
        this.$symbol = state;
        this.$title = str;
        this.$isOn = z;
        this.$content = appSettings;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long Color;
        boolean z;
        boolean changedInstance;
        Object rememberedValue;
        boolean changed;
        Object rememberedValue2;
        boolean changed2;
        Object rememberedValue3;
        Object obj4 = Composer$Companion.Empty;
        Unit unit = Unit.INSTANCE;
        Object obj5 = this.$symbol;
        Object obj6 = this.$content;
        Object obj7 = this.$onChange;
        boolean z2 = this.$isOn;
        Object obj8 = this.$title;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ColumnScopeInstance DspCard = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                int intValue = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(DspCard, "$this$DspCard");
                if ((intValue & 17) == 16 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    DspEntryKt.SwitchRow(3072, 4, composerImpl, ThreadMap_jvmKt.rememberComposableLambda(-1878957714, new MenusKt$ThemedMenu$1.AnonymousClass1((String) obj8, 5, (String) obj5), composerImpl), null, (Function1) obj7, this.$isOn);
                    Modifier alpha = ClipKt.alpha(SizeKt.FillWholeMaxWidth, z2 ? 1.0f : 0.45f);
                    Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(12), Alignment.Companion.Start, composerImpl, 6);
                    int i = composerImpl.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, alpha);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i))) {
                        Scale$$ExternalSyntheticOutline0.m(i, composerImpl, i, composeUiNode$Companion$SetModifier$1);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
                    ((ComposableLambdaImpl) obj6).invoke((Object) ColumnScopeInstance.INSTANCE, (Object) Boolean.valueOf(z2), (Object) composerImpl, (Object) 6);
                    composerImpl.end(true);
                }
                return unit;
            case 1:
                RowScope SelectableScaffold = (RowScope) obj;
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                int intValue2 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(SelectableScaffold, "$this$SelectableScaffold");
                if ((intValue2 & 17) == 16 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    composerImpl2.startReplaceGroup(-1268919357);
                    PlayerController playerController = (PlayerController) obj7;
                    State state = (State) obj5;
                    AppSettings appSettings = (AppSettings) obj6;
                    boolean changedInstance2 = composerImpl2.changedInstance(playerController) | composerImpl2.changed(state) | composerImpl2.changed((String) obj8) | composerImpl2.changed(z2) | composerImpl2.changedInstance(appSettings);
                    Object rememberedValue4 = composerImpl2.rememberedValue();
                    if (changedInstance2 || rememberedValue4 == obj4) {
                        rememberedValue4 = new NowPlayingViewKt$$ExternalSyntheticLambda40(state, playerController, appSettings, (String) obj8, this.$isOn);
                        composerImpl2.updateRememberedValue(rememberedValue4);
                    }
                    composerImpl2.end(false);
                    CloseableKt.m710MenuButtonT042LqI(null, null, 0L, false, (Function1) rememberedValue4, composerImpl2, 0, 15);
                }
                return unit;
            case 2:
                Function2 inner = (Function2) obj;
                ComposerImpl composerImpl3 = (ComposerImpl) obj2;
                int intValue3 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(inner, "inner");
                if ((6 & intValue3) == 0) {
                    intValue3 |= composerImpl3.changedInstance(inner) ? 4 : 2;
                }
                if ((intValue3 & 19) == 18 && composerImpl3.getSkipping()) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    BiasAlignment biasAlignment = z2 ? Alignment.Companion.CenterStart : Alignment.Companion.TopStart;
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                    int i2 = composerImpl3.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl3.currentCompositionLocalScope();
                    Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl3, companion);
                    ComposeUiNode.Companion.getClass();
                    Function0 function0 = ComposeUiNode.Companion.Constructor;
                    composerImpl3.startReusableNode();
                    if (composerImpl3.inserting) {
                        composerImpl3.createNode(function0);
                    } else {
                        composerImpl3.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl3, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl3.inserting || !Intrinsics.areEqual(composerImpl3.rememberedValue(), Integer.valueOf(i2))) {
                        Scale$$ExternalSyntheticOutline0.m(i2, composerImpl3, i2, composeUiNode$Companion$SetModifier$12);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier2, ComposeUiNode.Companion.SetModifier);
                    composerImpl3.startReplaceGroup(1670091770);
                    if (((String) obj8).length() == 0) {
                        String str = (String) obj5;
                        if (str.length() > 0) {
                            Color = ColorKt.Color(Color.m319getRedimpl(r4), Color.m318getGreenimpl(r4), Color.m316getBlueimpl(r4), 0.6f, Color.m317getColorSpaceimpl(((Theme) obj6).textSecondary));
                            TextKt.m227Text4IGK_g(str, SizeKt.FillWholeMaxWidth, 0L, 0L, null, null, null, 0L, null, null, 0L, 2, false, z2 ? 1 : 3, 0, null, TextStyle.m530copyp1EtxEg$default((TextStyle) obj7, Color, 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composerImpl3, 48, 48, 55292);
                        }
                    }
                    composerImpl3.end(false);
                    inner.invoke(composerImpl3, Integer.valueOf(intValue3 & 14));
                    composerImpl3.end(true);
                }
                return unit;
            default:
                Modifier composed = (Modifier) obj;
                ComposerImpl composerImpl4 = (ComposerImpl) obj2;
                ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(composed, "$this$composed");
                composerImpl4.startReplaceGroup(-1794533607);
                composerImpl4.startReplaceGroup(-1020149859);
                Object rememberedValue5 = composerImpl4.rememberedValue();
                NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
                if (rememberedValue5 == obj4) {
                    rememberedValue5 = AnchoredGroupPath.mutableStateOf(new Offset(0L), neverEqualPolicy);
                    composerImpl4.updateRememberedValue(rememberedValue5);
                }
                MutableState mutableState = (MutableState) rememberedValue5;
                Object m = ErrorCode$EnumUnboxingLocalUtility.m(-1020147714, composerImpl4, false);
                if (m == obj4) {
                    m = AnchoredGroupPath.mutableStateOf(new IntSize(0L), neverEqualPolicy);
                    composerImpl4.updateRememberedValue(m);
                }
                MutableState mutableState2 = (MutableState) m;
                composerImpl4.end(false);
                Object rememberedValue6 = composerImpl4.rememberedValue();
                if (rememberedValue6 == obj4) {
                    rememberedValue6 = Transition$$ExternalSyntheticOutline0.m(AnchoredGroupPath.createCompositionCoroutineScope(composerImpl4), composerImpl4);
                }
                ContextScope contextScope = ((CompositionScopedCoroutineScopeCanceller) rememberedValue6).coroutineScope;
                composerImpl4.startReplaceGroup(-1020143600);
                Object rememberedValue7 = composerImpl4.rememberedValue();
                if (rememberedValue7 == obj4) {
                    rememberedValue7 = new TagsUiSupportKt$$ExternalSyntheticLambda0(mutableState, mutableState2, 2);
                    composerImpl4.updateRememberedValue(rememberedValue7);
                }
                composerImpl4.end(false);
                Modifier onGloballyPositioned = LayoutIdKt.onGloballyPositioned(composed, (Function1) rememberedValue7);
                ReorderableCollectionItemScopeImpl reorderableCollectionItemScopeImpl = (ReorderableCollectionItemScopeImpl) obj8;
                ReorderableLazyListState reorderableLazyListState = reorderableCollectionItemScopeImpl.reorderableLazyCollectionState;
                if (z2) {
                    Long l = reorderableCollectionItemScopeImpl.key;
                    reorderableLazyListState.getClass();
                    if (((Boolean) AnchoredGroupPath.derivedStateOf(new ScrollerKt$$ExternalSyntheticLambda0(l, 12, reorderableLazyListState)).getValue()).booleanValue() || !((Boolean) reorderableCollectionItemScopeImpl.reorderableLazyCollectionState.isAnyItemDragging$delegate.getValue()).booleanValue()) {
                        z = true;
                        composerImpl4.startReplaceGroup(-1020131057);
                        Function1 function1 = (Function1) obj7;
                        changedInstance = composerImpl4.changedInstance(contextScope) | composerImpl4.changed(reorderableCollectionItemScopeImpl) | composerImpl4.changed(function1);
                        rememberedValue = composerImpl4.rememberedValue();
                        if (!changedInstance || rememberedValue == obj4) {
                            rememberedValue = new TrackInfoViewKt$$ExternalSyntheticLambda1(contextScope, function1, (ReorderableCollectionItemScopeImpl) obj8, mutableState, mutableState2, 6);
                            composerImpl4.updateRememberedValue(rememberedValue);
                        }
                        Function1 onDragStarted = (Function1) rememberedValue;
                        composerImpl4.end(false);
                        composerImpl4.startReplaceGroup(-1020114304);
                        Function0 function02 = (Function0) obj6;
                        changed = composerImpl4.changed(reorderableCollectionItemScopeImpl) | composerImpl4.changed(function02);
                        rememberedValue2 = composerImpl4.rememberedValue();
                        if (!changed || rememberedValue2 == obj4) {
                            rememberedValue2 = new ScrollerKt$$ExternalSyntheticLambda0(reorderableCollectionItemScopeImpl, 11, function02);
                            composerImpl4.updateRememberedValue(rememberedValue2);
                        }
                        Function0 onDragStopped = (Function0) rememberedValue2;
                        composerImpl4.end(false);
                        composerImpl4.startReplaceGroup(-1020110115);
                        changed2 = composerImpl4.changed(reorderableCollectionItemScopeImpl);
                        rememberedValue3 = composerImpl4.rememberedValue();
                        if (!changed2 || rememberedValue3 == obj4) {
                            rememberedValue3 = new DriveAPI$$ExternalSyntheticLambda4(5, reorderableCollectionItemScopeImpl);
                            composerImpl4.updateRememberedValue(rememberedValue3);
                        }
                        Function2 onDrag = (Function2) rememberedValue3;
                        composerImpl4.end(false);
                        Intrinsics.checkNotNullParameter(onGloballyPositioned, "<this>");
                        Intrinsics.checkNotNullParameter(onDragStarted, "onDragStarted");
                        Intrinsics.checkNotNullParameter(onDragStopped, "onDragStopped");
                        Intrinsics.checkNotNullParameter(onDrag, "onDrag");
                        Modifier composed2 = Actual_jvmKt.composed(onGloballyPositioned, new DraggableKt$draggable$3(reorderableLazyListState, (MutableInteractionSourceImpl) obj5, onDragStopped, z, onDragStarted, onDrag));
                        composerImpl4.end(false);
                        return composed2;
                    }
                }
                z = false;
                composerImpl4.startReplaceGroup(-1020131057);
                Function1 function12 = (Function1) obj7;
                changedInstance = composerImpl4.changedInstance(contextScope) | composerImpl4.changed(reorderableCollectionItemScopeImpl) | composerImpl4.changed(function12);
                rememberedValue = composerImpl4.rememberedValue();
                if (!changedInstance) {
                }
                rememberedValue = new TrackInfoViewKt$$ExternalSyntheticLambda1(contextScope, function12, (ReorderableCollectionItemScopeImpl) obj8, mutableState, mutableState2, 6);
                composerImpl4.updateRememberedValue(rememberedValue);
                Function1 onDragStarted2 = (Function1) rememberedValue;
                composerImpl4.end(false);
                composerImpl4.startReplaceGroup(-1020114304);
                Function0 function022 = (Function0) obj6;
                changed = composerImpl4.changed(reorderableCollectionItemScopeImpl) | composerImpl4.changed(function022);
                rememberedValue2 = composerImpl4.rememberedValue();
                if (!changed) {
                }
                rememberedValue2 = new ScrollerKt$$ExternalSyntheticLambda0(reorderableCollectionItemScopeImpl, 11, function022);
                composerImpl4.updateRememberedValue(rememberedValue2);
                Function0 onDragStopped2 = (Function0) rememberedValue2;
                composerImpl4.end(false);
                composerImpl4.startReplaceGroup(-1020110115);
                changed2 = composerImpl4.changed(reorderableCollectionItemScopeImpl);
                rememberedValue3 = composerImpl4.rememberedValue();
                if (!changed2) {
                }
                rememberedValue3 = new DriveAPI$$ExternalSyntheticLambda4(5, reorderableCollectionItemScopeImpl);
                composerImpl4.updateRememberedValue(rememberedValue3);
                Function2 onDrag2 = (Function2) rememberedValue3;
                composerImpl4.end(false);
                Intrinsics.checkNotNullParameter(onGloballyPositioned, "<this>");
                Intrinsics.checkNotNullParameter(onDragStarted2, "onDragStarted");
                Intrinsics.checkNotNullParameter(onDragStopped2, "onDragStopped");
                Intrinsics.checkNotNullParameter(onDrag2, "onDrag");
                Modifier composed22 = Actual_jvmKt.composed(onGloballyPositioned, new DraggableKt$draggable$3(reorderableLazyListState, (MutableInteractionSourceImpl) obj5, onDragStopped2, z, onDragStarted2, onDrag2));
                composerImpl4.end(false);
                return composed22;
        }
    }

    public DspPartsKt$ToggleCard$1(ReorderableCollectionItemScopeImpl reorderableCollectionItemScopeImpl, boolean z, MutableInteractionSourceImpl mutableInteractionSourceImpl, Function1 function1, Function0 function0) {
        this.$title = reorderableCollectionItemScopeImpl;
        this.$isOn = z;
        this.$symbol = mutableInteractionSourceImpl;
        this.$onChange = function1;
        this.$content = function0;
    }

    public DspPartsKt$ToggleCard$1(boolean z, String str, String str2, TextStyle textStyle, Theme theme) {
        this.$isOn = z;
        this.$title = str;
        this.$symbol = str2;
        this.$onChange = textStyle;
        this.$content = theme;
    }

    public DspPartsKt$ToggleCard$1(boolean z, Function1 function1, String str, String str2, ComposableLambdaImpl composableLambdaImpl) {
        this.$isOn = z;
        this.$onChange = function1;
        this.$title = str;
        this.$symbol = str2;
        this.$content = composableLambdaImpl;
    }
}
