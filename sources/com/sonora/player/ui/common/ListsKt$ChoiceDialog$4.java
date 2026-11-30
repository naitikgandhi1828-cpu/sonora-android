package com.sonora.player.ui.common;

import android.content.Context;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt$scroll$2;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import coil.ImageLoaders;
import coil.size.Dimension;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.settings.SettingsEntryKt$$ExternalSyntheticLambda6;
import com.sonora.player.ui.tags.AutoTagModel;
import com.sonora.player.ui.tags.AutoTagViewKt$AutoTagView$4$1$1$2$$ExternalSyntheticLambda0;
import com.sonora.player.ui.tags.AutoTagViewKt$AutoTagView$4$1$1$2$$ExternalSyntheticLambda1;
import com.sonora.player.ui.tags.LookupPhase;
import com.sonora.player.ui.tags.LyricsViewKt$$ExternalSyntheticLambda1;
import java.util.ArrayList;
import kotlin.UIntArray;
import kotlin.Unit;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationKt;
import kotlinx.coroutines.internal.ContextScope;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class ListsKt$ChoiceDialog$4 implements Function2 {
    public final /* synthetic */ Object $onDismissRequest;
    public final /* synthetic */ Object $onSelect;
    public final /* synthetic */ Object $optionLabel;
    public final /* synthetic */ Object $options;
    public final /* synthetic */ int $r8$classId = 1;
    public final /* synthetic */ Object $selected;
    public final /* synthetic */ Object $theme;

    public ListsKt$ChoiceDialog$4(ManagedActivityResultLauncher managedActivityResultLauncher, Context context, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4) {
        this.$options = managedActivityResultLauncher;
        this.$onSelect = context;
        this.$optionLabel = mutableState;
        this.$onDismissRequest = mutableState2;
        this.$theme = mutableState3;
        this.$selected = mutableState4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier composed;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ComposerImpl composerImpl = (ComposerImpl) obj;
                int i = 3;
                int i2 = 2;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    float f = 0.0f;
                    boolean z = true;
                    composed = Actual_jvmKt.composed(SizeKt.m99heightInVpY3zN4$default(SizeKt.FillWholeMaxWidth, 0.0f, 420, 1), new ScrollKt$scroll$2(ImageKt.rememberScrollState(composerImpl), false, null, true, true));
                    boolean z2 = false;
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl, 0);
                    int i3 = composerImpl.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, composed);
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
                    if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i3))) {
                        Scale$$ExternalSyntheticOutline0.m(i3, composerImpl, i3, composeUiNode$Companion$SetModifier$1);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
                    composerImpl.startReplaceGroup(515614691);
                    EnumEntriesList enumEntriesList = (EnumEntriesList) this.$options;
                    enumEntriesList.getClass();
                    UIntArray.Iterator iterator = new UIntArray.Iterator(4, enumEntriesList);
                    while (iterator.hasNext()) {
                        Object next = iterator.next();
                        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                        float f2 = 8;
                        Modifier clip = ClipKt.clip(SizeKt.FillWholeMaxWidth, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(f2));
                        Role role = new Role(i);
                        composerImpl.startReplaceGroup(515619792);
                        Function1 function1 = (Function1) this.$onSelect;
                        boolean changed = composerImpl.changed(function1) | composerImpl.changedInstance(next);
                        Function0 function0 = (Function0) this.$onDismissRequest;
                        boolean changed2 = changed | composerImpl.changed(function0);
                        Object rememberedValue = composerImpl.rememberedValue();
                        if (changed2 || rememberedValue == Composer$Companion.Empty) {
                            rememberedValue = new LyricsViewKt$$ExternalSyntheticLambda1(function1, next, function0, 8);
                            composerImpl.updateRememberedValue(rememberedValue);
                        }
                        composerImpl.end(z2);
                        Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(SizeKt.m99heightInVpY3zN4$default(ImageKt.m38clickableXHw0xAI$default(clip, false, null, role, (Function0) rememberedValue, 3), 44, f, i2), f2, f2);
                        RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
                        int i4 = composerImpl.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
                        Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, m91paddingVpY3zN4);
                        ComposeUiNode.Companion.getClass();
                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
                        composerImpl.startReusableNode();
                        if (composerImpl.inserting) {
                            composerImpl.createNode(layoutNode$Companion$Constructor$12);
                        } else {
                            composerImpl.useNode();
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
                        if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i4))) {
                            Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$12);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, ComposeUiNode.Companion.SetModifier);
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        String str = (String) ((Function1) this.$optionLabel).invoke(next);
                        TextStyle system = ImageLoaders.system(15, null, z2, composerImpl, 6);
                        Theme theme = (Theme) this.$theme;
                        UIntArray.Iterator iterator2 = iterator;
                        float f3 = f;
                        int i5 = i2;
                        ComposerImpl composerImpl2 = composerImpl;
                        int i6 = i;
                        TextKt.m227Text4IGK_g(str, rowScopeInstance.weight(companion, 1.0f, z), theme.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, system, composerImpl2, 0, 0, 65528);
                        composerImpl2.startReplaceGroup(-1758084075);
                        if (Intrinsics.areEqual(next, (Enum) this.$selected)) {
                            Dimension.m657SFIcon_UE9MAk("checkmark", null, 20, theme.accent, null, composerImpl2, 390, 18);
                        }
                        composerImpl2.end(false);
                        composerImpl2.end(true);
                        z2 = false;
                        z = true;
                        composerImpl = composerImpl2;
                        i = i6;
                        iterator = iterator2;
                        f = f3;
                        i2 = i5;
                    }
                    ComposerImpl composerImpl3 = composerImpl;
                    composerImpl3.end(z2);
                    composerImpl3.end(z);
                }
                break;
            case 1:
                ComposerImpl composerImpl4 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl4.getSkipping()) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    MutableState mutableState = (MutableState) this.$optionLabel;
                    boolean booleanValue = ((Boolean) mutableState.getValue()).booleanValue();
                    composerImpl4.startReplaceGroup(-45461245);
                    ManagedActivityResultLauncher managedActivityResultLauncher = (ManagedActivityResultLauncher) this.$options;
                    boolean changedInstance = composerImpl4.changedInstance(managedActivityResultLauncher);
                    Object rememberedValue2 = composerImpl4.rememberedValue();
                    Object obj3 = Composer$Companion.Empty;
                    MutableState mutableState2 = (MutableState) this.$theme;
                    if (changedInstance || rememberedValue2 == obj3) {
                        rememberedValue2 = new SheetsKt$$ExternalSyntheticLambda1(mutableState, (MutableState) this.$onDismissRequest, managedActivityResultLauncher, mutableState2);
                        composerImpl4.updateRememberedValue(rememberedValue2);
                    }
                    Function0 function02 = (Function0) rememberedValue2;
                    composerImpl4.end(false);
                    composerImpl4.startReplaceGroup(-45459355);
                    Context context = (Context) this.$onSelect;
                    boolean changedInstance2 = composerImpl4.changedInstance(context);
                    Object rememberedValue3 = composerImpl4.rememberedValue();
                    if (changedInstance2 || rememberedValue3 == obj3) {
                        rememberedValue3 = new SettingsEntryKt$$ExternalSyntheticLambda6(context, mutableState2, 1);
                        composerImpl4.updateRememberedValue(rememberedValue3);
                    }
                    Function0 function03 = (Function0) rememberedValue3;
                    Object m = ErrorCode$EnumUnboxingLocalUtility.m(-45457532, composerImpl4, false);
                    if (m == obj3) {
                        m = new DialogsKt$$ExternalSyntheticLambda11((MutableState) this.$selected, 14);
                        composerImpl4.updateRememberedValue(m);
                    }
                    composerImpl4.end(false);
                    ImageLoaders.FoldersSection(booleanValue, function02, function03, (Function1) m, composerImpl4, 3072);
                }
                break;
            default:
                ComposerImpl composerImpl5 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl5.getSkipping()) {
                    composerImpl5.skipToGroupEnd();
                } else {
                    Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                    float f4 = 8;
                    Modifier m94paddingqDBjuR0$default = OffsetKt.m94paddingqDBjuR0$default(SizeKt.m99heightInVpY3zN4$default(SizeKt.FillWholeMaxWidth, 44, 0.0f, 2), 16, 0.0f, f4, 0.0f, 10);
                    RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl5, 48);
                    int i7 = composerImpl5.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl5.currentCompositionLocalScope();
                    Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl5, m94paddingqDBjuR0$default);
                    ComposeUiNode.Companion.getClass();
                    Function0 function04 = ComposeUiNode.Companion.Constructor;
                    composerImpl5.startReusableNode();
                    if (composerImpl5.inserting) {
                        composerImpl5.createNode(function04);
                    } else {
                        composerImpl5.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl5, rowMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl5, currentCompositionLocalScope3, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl5.inserting || !Intrinsics.areEqual(composerImpl5.rememberedValue(), Integer.valueOf(i7))) {
                        Scale$$ExternalSyntheticOutline0.m(i7, composerImpl5, i7, composeUiNode$Companion$SetModifier$13);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl5, materializeModifier3, ComposeUiNode.Companion.SetModifier);
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    Dimension.m657SFIcon_UE9MAk("magnifyingglass", null, 20, ((Theme) this.$theme).textSecondary, null, composerImpl5, 390, 18);
                    float f5 = 10;
                    OffsetKt.Spacer(composerImpl5, SizeKt.m107width3ABfNKs(f5));
                    AutoTagModel autoTagModel = (AutoTagModel) this.$options;
                    String str2 = (String) autoTagModel.query$delegate.getValue();
                    composerImpl5.startReplaceGroup(2012616044);
                    boolean changedInstance3 = composerImpl5.changedInstance(autoTagModel);
                    Object rememberedValue4 = composerImpl5.rememberedValue();
                    Object obj4 = Composer$Companion.Empty;
                    if (changedInstance3 || rememberedValue4 == obj4) {
                        rememberedValue4 = new AutoTagViewKt$AutoTagView$4$1$1$2$$ExternalSyntheticLambda0(autoTagModel, 0);
                        composerImpl5.updateRememberedValue(rememberedValue4);
                    }
                    Function1 function12 = (Function1) rememberedValue4;
                    composerImpl5.end(false);
                    Modifier m92paddingVpY3zN4$default = OffsetKt.m92paddingVpY3zN4$default(rowScopeInstance2.weight(companion2, 1.0f, true), 0.0f, f5, 1);
                    composerImpl5.startReplaceGroup(2012625682);
                    boolean changedInstance4 = composerImpl5.changedInstance(autoTagModel);
                    ContextScope contextScope = (ContextScope) this.$onSelect;
                    boolean changedInstance5 = changedInstance4 | composerImpl5.changedInstance(contextScope);
                    Object rememberedValue5 = composerImpl5.rememberedValue();
                    if (changedInstance5 || rememberedValue5 == obj4) {
                        rememberedValue5 = new AutoTagViewKt$AutoTagView$4$1$1$2$$ExternalSyntheticLambda1(autoTagModel, contextScope, 0);
                        composerImpl5.updateRememberedValue(rememberedValue5);
                    }
                    composerImpl5.end(false);
                    DurationKt.m736ThemedTextFieldO6l1KIo(str2, function12, m92paddingVpY3zN4$default, "Artist and song title", false, 0, 0, false, 0, null, 0, 0, false, 3, (Function0) rememberedValue5, null, composerImpl5, 3072, 3456, 36848);
                    OffsetKt.Spacer(composerImpl5, SizeKt.m107width3ABfNKs(6));
                    if (Intrinsics.areEqual((LookupPhase) this.$optionLabel, LookupPhase.Searching.INSTANCE)) {
                        composerImpl5.startReplaceGroup(-2032957087);
                        DurationKt.m735ThemedSpinnerFNF3uiM(OffsetKt.m94paddingqDBjuR0$default(companion2, 0.0f, 0.0f, f4, 0.0f, 11), true, 0L, composerImpl5, 54, 4);
                        composerImpl5.end(false);
                    } else {
                        composerImpl5.startReplaceGroup(-2032837148);
                        boolean z3 = autoTagModel.getTrimmedQuery().length() > 0 && !((ArrayList) this.$onDismissRequest).isEmpty();
                        composerImpl5.startReplaceGroup(2012641449);
                        SoftwareKeyboardController softwareKeyboardController = (SoftwareKeyboardController) this.$selected;
                        boolean changed3 = composerImpl5.changed(softwareKeyboardController) | composerImpl5.changedInstance(autoTagModel) | composerImpl5.changedInstance(contextScope);
                        Object rememberedValue6 = composerImpl5.rememberedValue();
                        if (changed3 || rememberedValue6 == obj4) {
                            rememberedValue6 = new LyricsViewKt$$ExternalSyntheticLambda1(softwareKeyboardController, autoTagModel, contextScope);
                            composerImpl5.updateRememberedValue(rememberedValue6);
                        }
                        composerImpl5.end(false);
                        DurationKt.m738ToolbarTextButtonV9fs2A("Search", (Function0) rememberedValue6, null, false, z3, 0L, composerImpl5, 6, 44);
                        composerImpl5.end(false);
                    }
                    composerImpl5.end(true);
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public ListsKt$ChoiceDialog$4(Theme theme, AutoTagModel autoTagModel, ContextScope contextScope, LookupPhase lookupPhase, ArrayList arrayList, SoftwareKeyboardController softwareKeyboardController) {
        this.$theme = theme;
        this.$options = autoTagModel;
        this.$onSelect = contextScope;
        this.$optionLabel = lookupPhase;
        this.$onDismissRequest = arrayList;
        this.$selected = softwareKeyboardController;
    }

    public ListsKt$ChoiceDialog$4(EnumEntriesList enumEntriesList, Function1 function1, Function0 function0, Function1 function12, Theme theme, Enum r7) {
        this.$options = enumEntriesList;
        this.$onSelect = function1;
        this.$onDismissRequest = function0;
        this.$optionLabel = function12;
        this.$theme = theme;
        this.$selected = r7;
    }
}
