package androidx.compose.ui.window;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.material3.MaterialThemeKt$MaterialTheme$1;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.Latch$await$2$2;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.compose.ui.window.AndroidPopup_androidKt$Popup$5$1;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class AndroidPopup_androidKt {
    public static final DynamicProvidableCompositionLocal LocalPopupTestTag = new DynamicProvidableCompositionLocal(NeverEqualPolicy.INSTANCE$3, AndroidPopup_androidKt$Popup$popupId$1.INSTANCE$2);

    /* JADX WARN: Code restructure failed: missing block: B:51:0x013c, code lost:
    
        if (r7 == r1) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Popup(final PopupPositionProvider popupPositionProvider, Function0 function0, final PopupProperties popupProperties, final ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, final int i, final int i2) {
        int i3;
        final Function0 function02;
        int i4;
        Function0 function03;
        final String str;
        Object rememberedValue;
        Object obj;
        boolean z;
        Object obj2;
        int i5;
        int i6;
        boolean changedInstance;
        Object obj3;
        boolean changedInstance2;
        Object rememberedValue2;
        boolean z2;
        Object rememberedValue3;
        boolean changedInstance3;
        Object rememberedValue4;
        boolean changedInstance4;
        Object rememberedValue5;
        boolean changedInstance5;
        Object rememberedValue6;
        int i7;
        RecomposeScopeImpl endRestartGroup;
        composerImpl.startRestartGroup(-830247068);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(popupPositionProvider) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            function02 = function0;
            i3 |= composerImpl.changedInstance(function02) ? 32 : 16;
            if ((i & 384) == 0) {
                i3 |= composerImpl.changed(popupProperties) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i3 |= composerImpl.changedInstance(composableLambdaImpl) ? 2048 : 1024;
            }
            i4 = i3;
            if ((i4 & 1171) == 1170 || !composerImpl.getSkipping()) {
                function03 = i8 == 0 ? null : function02;
                View view = (View) composerImpl.consume(AndroidCompositionLocals_androidKt.LocalView);
                Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
                str = (String) composerImpl.consume(LocalPopupTestTag);
                final LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
                ComposerImpl.CompositionContextImpl rememberCompositionContext = AnchoredGroupPath.rememberCompositionContext(composerImpl);
                MutableState rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(composableLambdaImpl, composerImpl);
                boolean z3 = false;
                UUID uuid = (UUID) MathHelpersKt.rememberSaveable(new Object[0], null, AndroidPopup_androidKt$Popup$popupId$1.INSTANCE, composerImpl, 3072, 6);
                rememberedValue = composerImpl.rememberedValue();
                obj = Composer$Companion.Empty;
                if (rememberedValue != obj) {
                    z = true;
                    obj2 = obj;
                    i5 = i4;
                    PopupLayout popupLayout = new PopupLayout(function03, popupProperties, str, view, density, popupPositionProvider, uuid);
                    popupLayout.setContent(rememberCompositionContext, new ComposableLambdaImpl(1302892335, new MaterialThemeKt$MaterialTheme$1(popupLayout, 15, rememberUpdatedState), true));
                    composerImpl.updateRememberedValue(popupLayout);
                    rememberedValue = popupLayout;
                } else {
                    z = true;
                    obj2 = obj;
                    i5 = i4;
                }
                final PopupLayout popupLayout2 = (PopupLayout) rememberedValue;
                i6 = i5;
                int i9 = i6 & 112;
                int i10 = i6 & 896;
                changedInstance = composerImpl.changedInstance(popupLayout2) | (i9 != 32 ? z : false) | (i10 != 256 ? z : false) | composerImpl.changed(str) | composerImpl.changed(layoutDirection);
                Object rememberedValue7 = composerImpl.rememberedValue();
                if (changedInstance) {
                    obj3 = obj2;
                } else {
                    obj3 = obj2;
                }
                rememberedValue7 = new AndroidPopup_androidKt$Popup$2$1(popupLayout2, function03, popupProperties, str, layoutDirection, 0);
                composerImpl.updateRememberedValue(rememberedValue7);
                AnchoredGroupPath.DisposableEffect(popupLayout2, (Function1) rememberedValue7, composerImpl);
                changedInstance2 = (i9 != 32 ? z : false) | composerImpl.changedInstance(popupLayout2) | (i10 != 256 ? z : false) | composerImpl.changed(str) | composerImpl.changed(layoutDirection);
                rememberedValue2 = composerImpl.rememberedValue();
                if (!changedInstance2 || rememberedValue2 == obj3) {
                    final Function0 function04 = function03;
                    rememberedValue2 = new Function0() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            PopupLayout.this.updateParameters(function04, popupProperties, str, layoutDirection);
                            return Unit.INSTANCE;
                        }
                    };
                    composerImpl.updateRememberedValue(rememberedValue2);
                }
                AnchoredGroupPath.SideEffect((Function0) rememberedValue2, composerImpl);
                boolean changedInstance6 = composerImpl.changedInstance(popupLayout2);
                if ((i6 & 14) == 4) {
                    z3 = z;
                }
                z2 = changedInstance6 | z3;
                rememberedValue3 = composerImpl.rememberedValue();
                if (!z2 || rememberedValue3 == obj3) {
                    rememberedValue3 = new Latch$await$2$2(popupLayout2, 16, popupPositionProvider);
                    composerImpl.updateRememberedValue(rememberedValue3);
                }
                AnchoredGroupPath.DisposableEffect(popupPositionProvider, (Function1) rememberedValue3, composerImpl);
                changedInstance3 = composerImpl.changedInstance(popupLayout2);
                rememberedValue4 = composerImpl.rememberedValue();
                if (!changedInstance3 || rememberedValue4 == obj3) {
                    rememberedValue4 = new AndroidPopup_androidKt$Popup$5$1(popupLayout2, null);
                    composerImpl.updateRememberedValue(rememberedValue4);
                }
                AnchoredGroupPath.LaunchedEffect(composerImpl, popupLayout2, (Function2) rememberedValue4);
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                changedInstance4 = composerImpl.changedInstance(popupLayout2);
                rememberedValue5 = composerImpl.rememberedValue();
                if (!changedInstance4 || rememberedValue5 == obj3) {
                    rememberedValue5 = new AndroidPopup_androidKt$Popup$7$1(popupLayout2, 0);
                    composerImpl.updateRememberedValue(rememberedValue5);
                }
                Modifier onGloballyPositioned = LayoutIdKt.onGloballyPositioned(companion, (Function1) rememberedValue5);
                changedInstance5 = composerImpl.changedInstance(popupLayout2) | composerImpl.changed(layoutDirection);
                rememberedValue6 = composerImpl.rememberedValue();
                if (!changedInstance5 || rememberedValue6 == obj3) {
                    rememberedValue6 = new MeasurePolicy() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1
                        @Override // androidx.compose.ui.layout.MeasurePolicy
                        /* renamed from: measure-3p2s80s */
                        public final MeasureResult mo12measure3p2s80s(MeasureScope measureScope, List list, long j) {
                            PopupLayout.this.setParentLayoutDirection(layoutDirection);
                            return measureScope.layout$1(0, 0, EmptyMap.INSTANCE, AndroidPopup_androidKt$Popup$5$1.AnonymousClass1.INSTANCE$2);
                        }
                    };
                    composerImpl.updateRememberedValue(rememberedValue6);
                }
                MeasurePolicy measurePolicy = (MeasurePolicy) rememberedValue6;
                i7 = composerImpl.compoundKeyHash;
                PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, onGloballyPositioned);
                ComposeUiNode.Companion.getClass();
                Function0 function05 = ComposeUiNode.Companion.Constructor;
                composerImpl.startReusableNode();
                if (composerImpl.inserting) {
                    composerImpl.useNode();
                } else {
                    composerImpl.createNode(function05);
                }
                AnchoredGroupPath.m237setimpl(composerImpl, measurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                if (!composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i7))) {
                    Scale$$ExternalSyntheticOutline0.m(i7, composerImpl, i7, composeUiNode$Companion$SetModifier$1);
                }
                AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
                composerImpl.end(z);
                function02 = function03;
            } else {
                composerImpl.skipToGroupEnd();
            }
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.block = new Function2() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$9
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj4, Object obj5) {
                        ((Number) obj5).intValue();
                        int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                        ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImpl;
                        Function0 function06 = function02;
                        AndroidPopup_androidKt.Popup(PopupPositionProvider.this, function06, popupProperties, composableLambdaImpl2, (ComposerImpl) obj4, updateChangedFlags, i2);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        function02 = function0;
        if ((i & 384) == 0) {
        }
        if ((i & 3072) == 0) {
        }
        i4 = i3;
        if ((i4 & 1171) == 1170) {
        }
        if (i8 == 0) {
        }
        View view2 = (View) composerImpl.consume(AndroidCompositionLocals_androidKt.LocalView);
        Density density2 = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
        str = (String) composerImpl.consume(LocalPopupTestTag);
        final LayoutDirection layoutDirection2 = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
        ComposerImpl.CompositionContextImpl rememberCompositionContext2 = AnchoredGroupPath.rememberCompositionContext(composerImpl);
        MutableState rememberUpdatedState2 = AnchoredGroupPath.rememberUpdatedState(composableLambdaImpl, composerImpl);
        boolean z32 = false;
        UUID uuid2 = (UUID) MathHelpersKt.rememberSaveable(new Object[0], null, AndroidPopup_androidKt$Popup$popupId$1.INSTANCE, composerImpl, 3072, 6);
        rememberedValue = composerImpl.rememberedValue();
        obj = Composer$Companion.Empty;
        if (rememberedValue != obj) {
        }
        final PopupLayout popupLayout22 = (PopupLayout) rememberedValue;
        i6 = i5;
        int i92 = i6 & 112;
        int i102 = i6 & 896;
        changedInstance = composerImpl.changedInstance(popupLayout22) | (i92 != 32 ? z : false) | (i102 != 256 ? z : false) | composerImpl.changed(str) | composerImpl.changed(layoutDirection2);
        Object rememberedValue72 = composerImpl.rememberedValue();
        if (changedInstance) {
        }
        rememberedValue72 = new AndroidPopup_androidKt$Popup$2$1(popupLayout22, function03, popupProperties, str, layoutDirection2, 0);
        composerImpl.updateRememberedValue(rememberedValue72);
        AnchoredGroupPath.DisposableEffect(popupLayout22, (Function1) rememberedValue72, composerImpl);
        changedInstance2 = (i92 != 32 ? z : false) | composerImpl.changedInstance(popupLayout22) | (i102 != 256 ? z : false) | composerImpl.changed(str) | composerImpl.changed(layoutDirection2);
        rememberedValue2 = composerImpl.rememberedValue();
        if (!changedInstance2) {
        }
        final Function0 function042 = function03;
        rememberedValue2 = new Function0() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                PopupLayout.this.updateParameters(function042, popupProperties, str, layoutDirection2);
                return Unit.INSTANCE;
            }
        };
        composerImpl.updateRememberedValue(rememberedValue2);
        AnchoredGroupPath.SideEffect((Function0) rememberedValue2, composerImpl);
        boolean changedInstance62 = composerImpl.changedInstance(popupLayout22);
        if ((i6 & 14) == 4) {
        }
        z2 = changedInstance62 | z32;
        rememberedValue3 = composerImpl.rememberedValue();
        if (!z2) {
        }
        rememberedValue3 = new Latch$await$2$2(popupLayout22, 16, popupPositionProvider);
        composerImpl.updateRememberedValue(rememberedValue3);
        AnchoredGroupPath.DisposableEffect(popupPositionProvider, (Function1) rememberedValue3, composerImpl);
        changedInstance3 = composerImpl.changedInstance(popupLayout22);
        rememberedValue4 = composerImpl.rememberedValue();
        if (!changedInstance3) {
        }
        rememberedValue4 = new AndroidPopup_androidKt$Popup$5$1(popupLayout22, null);
        composerImpl.updateRememberedValue(rememberedValue4);
        AnchoredGroupPath.LaunchedEffect(composerImpl, popupLayout22, (Function2) rememberedValue4);
        Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
        changedInstance4 = composerImpl.changedInstance(popupLayout22);
        rememberedValue5 = composerImpl.rememberedValue();
        if (!changedInstance4) {
        }
        rememberedValue5 = new AndroidPopup_androidKt$Popup$7$1(popupLayout22, 0);
        composerImpl.updateRememberedValue(rememberedValue5);
        Modifier onGloballyPositioned2 = LayoutIdKt.onGloballyPositioned(companion2, (Function1) rememberedValue5);
        changedInstance5 = composerImpl.changedInstance(popupLayout22) | composerImpl.changed(layoutDirection2);
        rememberedValue6 = composerImpl.rememberedValue();
        if (!changedInstance5) {
        }
        rememberedValue6 = new MeasurePolicy() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1
            @Override // androidx.compose.ui.layout.MeasurePolicy
            /* renamed from: measure-3p2s80s */
            public final MeasureResult mo12measure3p2s80s(MeasureScope measureScope, List list, long j) {
                PopupLayout.this.setParentLayoutDirection(layoutDirection2);
                return measureScope.layout$1(0, 0, EmptyMap.INSTANCE, AndroidPopup_androidKt$Popup$5$1.AnonymousClass1.INSTANCE$2);
            }
        };
        composerImpl.updateRememberedValue(rememberedValue6);
        MeasurePolicy measurePolicy2 = (MeasurePolicy) rememberedValue6;
        i7 = composerImpl.compoundKeyHash;
        PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
        Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, onGloballyPositioned2);
        ComposeUiNode.Companion.getClass();
        Function0 function052 = ComposeUiNode.Companion.Constructor;
        composerImpl.startReusableNode();
        if (composerImpl.inserting) {
        }
        AnchoredGroupPath.m237setimpl(composerImpl, measurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
        if (!composerImpl.inserting) {
        }
        Scale$$ExternalSyntheticOutline0.m(i7, composerImpl, i7, composeUiNode$Companion$SetModifier$12);
        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, ComposeUiNode.Companion.SetModifier);
        composerImpl.end(z);
        function02 = function03;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final boolean isFlagSecureEnabled(View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
    }
}
