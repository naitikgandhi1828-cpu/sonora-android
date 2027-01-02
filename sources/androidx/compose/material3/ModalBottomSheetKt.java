package androidx.compose.material3;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.gestures.DraggableElement;
import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.SurfaceKt$Surface$1;
import androidx.compose.material3.internal.AnchoredDraggableState;
import androidx.compose.material3.internal.AnchoredDraggableState$draggableState$1;
import androidx.compose.material3.internal.Strings_androidKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollElement;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.NodeCoordinator$drawBlock$1;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Velocity;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$2$1;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.extractor.ts.TsUtil;
import com.sonora.player.R;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt$splitToSequence$1;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public abstract class ModalBottomSheetKt {
    public static final float PredictiveBackMaxScaleXDistance = 48;
    public static final float PredictiveBackMaxScaleYDistance = 24;
    public static final long PredictiveBackChildTransformOrigin = ColorKt.TransformOrigin(0.5f, 0.0f);

    /* JADX WARN: Removed duplicated region for block: B:125:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0233  */
    /* JADX WARN: Type inference failed for: r2v40, types: [java.lang.Object, java.util.Map] */
    /* renamed from: ModalBottomSheet-dYc4hso, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m213ModalBottomSheetdYc4hso(final Function0 function0, final Modifier modifier, final SheetState sheetState, float f, final Shape shape, final long j, final long j2, final float f2, long j3, final Function2 function2, Function2 function22, ModalBottomSheetProperties modalBottomSheetProperties, final ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, final int i, final int i2, final int i3) {
        int i4;
        long Color;
        float f3;
        ModalBottomSheetProperties modalBottomSheetProperties2;
        int i5;
        Function2 function23;
        long j4;
        int i6;
        int i7;
        boolean z;
        boolean changedInstance;
        Object rememberedValue;
        final float f4;
        final long j5;
        final Function2 function24;
        final ModalBottomSheetProperties modalBottomSheetProperties3;
        composerImpl.startRestartGroup(2132719801);
        if ((i & 6) == 0) {
            i4 = (composerImpl.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= composerImpl.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= composerImpl.changed(sheetState) ? 256 : 128;
        }
        int i8 = i4 | 3072;
        if ((i & 24576) == 0) {
            i8 |= composerImpl.changed(shape) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i8 |= composerImpl.changed(j) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i8 |= composerImpl.changed(j2) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i8 |= composerImpl.changed(f2) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i8 |= 33554432;
        }
        if ((i & 805306368) == 0) {
            i8 |= composerImpl.changedInstance(function2) ? 536870912 : 268435456;
        }
        int i9 = (i2 & 6) == 0 ? i2 | 2 : i2;
        int i10 = i3 & 2048;
        if (i10 != 0) {
            i9 |= 48;
        } else if ((i2 & 48) == 0) {
            i9 |= composerImpl.changed(modalBottomSheetProperties) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i9 |= composerImpl.changedInstance(composableLambdaImpl) ? 256 : 128;
        }
        int i11 = i9;
        if ((306783379 & i8) == 306783378 && (i11 & 147) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            f4 = f;
            j5 = j3;
            function24 = function22;
            modalBottomSheetProperties3 = modalBottomSheetProperties;
        } else {
            composerImpl.startDefaults();
            if ((i & 1) == 0 || composerImpl.getDefaultsInvalid()) {
                float f5 = BottomSheetDefaults.SheetMaxWidth;
                Color = ColorKt.Color(Color.m319getRedimpl(r6), Color.m318getGreenimpl(r6), Color.m316getBlueimpl(r6), 0.32f, Color.m317getColorSpaceimpl(ColorSchemeKt.getValue(30, composerImpl)));
                int i12 = i8 & (-234881025);
                SheetState$Companion$Saver$1 sheetState$Companion$Saver$1 = SheetState$Companion$Saver$1.INSTANCE$10;
                int i13 = i11 & (-15);
                if (i10 != 0) {
                    f3 = f5;
                    i5 = i13;
                    function23 = sheetState$Companion$Saver$1;
                    modalBottomSheetProperties2 = DividerKt.properties;
                } else {
                    f3 = f5;
                    modalBottomSheetProperties2 = modalBottomSheetProperties;
                    i5 = i13;
                    function23 = sheetState$Companion$Saver$1;
                }
                j4 = Color;
                i6 = i12;
            } else {
                composerImpl.skipToGroupEnd();
                f3 = f;
                j4 = j3;
                function23 = function22;
                modalBottomSheetProperties2 = modalBottomSheetProperties;
                i6 = i8 & (-234881025);
                i5 = i11 & (-15);
            }
            composerImpl.endDefaults();
            Object rememberedValue2 = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (rememberedValue2 == obj) {
                rememberedValue2 = Transition$$ExternalSyntheticOutline0.m(AnchoredGroupPath.createCompositionCoroutineScope(composerImpl), composerImpl);
            }
            final ContextScope contextScope = ((CompositionScopedCoroutineScopeCanceller) rememberedValue2).coroutineScope;
            int i14 = (i6 & 896) ^ 384;
            boolean z2 = true;
            int i15 = i6 & 14;
            boolean changedInstance2 = ((i14 > 256 && composerImpl.changed(sheetState)) || (i6 & 384) == 256) | composerImpl.changedInstance(contextScope) | (i15 == 4);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changedInstance2 || rememberedValue3 == obj) {
                rememberedValue3 = new NodeCoordinator$drawBlock$1.AnonymousClass1(sheetState, contextScope, function0, 6);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            final Function0 function02 = (Function0) rememberedValue3;
            boolean changedInstance3 = composerImpl.changedInstance(contextScope) | ((i14 > 256 && composerImpl.changed(sheetState)) || (i6 & 384) == 256) | (i15 == 4);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (changedInstance3 || rememberedValue4 == obj) {
                rememberedValue4 = new AppBarKt$settleAppBar$2(contextScope, sheetState, function0, 14);
                composerImpl.updateRememberedValue(rememberedValue4);
            }
            final Function1 function1 = (Function1) rememberedValue4;
            Object rememberedValue5 = composerImpl.rememberedValue();
            if (rememberedValue5 == obj) {
                rememberedValue5 = AnimatableKt.Animatable$default(0.0f);
                composerImpl.updateRememberedValue(rememberedValue5);
            }
            final Animatable animatable = (Animatable) rememberedValue5;
            if (i14 <= 256 || !composerImpl.changed(sheetState)) {
                i7 = i14;
                if ((i6 & 384) != 256) {
                    z = false;
                    changedInstance = (i15 != 4) | z | composerImpl.changedInstance(contextScope) | composerImpl.changedInstance(animatable);
                    rememberedValue = composerImpl.rememberedValue();
                    if (!changedInstance || rememberedValue == obj) {
                        rememberedValue = new AndroidDialog_androidKt$Dialog$2$1(sheetState, contextScope, animatable, function0);
                        composerImpl.updateRememberedValue(rememberedValue);
                    }
                    Function0 function03 = (Function0) rememberedValue;
                    int i16 = i7;
                    final long j6 = j4;
                    int i17 = i6;
                    final float f6 = f3;
                    final Function2 function25 = function23;
                    DividerKt.ModalBottomSheetDialog(function03, modalBottomSheetProperties2, animatable, ThreadMap_jvmKt.rememberComposableLambda(-314673510, new Function2() { // from class: androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                            if ((((Number) obj3).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                                composerImpl2.skipToGroupEnd();
                            } else {
                                Modifier semantics = SemanticsModifierKt.semantics(OffsetKt.imePadding(SizeKt.FillWholeMaxSize), false, SurfaceKt$Surface$1.AnonymousClass2.INSTANCE$2);
                                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                                int i18 = composerImpl2.compoundKeyHash;
                                PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
                                Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl2, semantics);
                                ComposeUiNode.Companion.getClass();
                                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                                composerImpl2.startReusableNode();
                                if (composerImpl2.inserting) {
                                    composerImpl2.createNode(layoutNode$Companion$Constructor$1);
                                } else {
                                    composerImpl2.useNode();
                                }
                                AnchoredGroupPath.m237setimpl(composerImpl2, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i18))) {
                                    Scale$$ExternalSyntheticOutline0.m(i18, composerImpl2, i18, composeUiNode$Companion$SetModifier$1);
                                }
                                AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier, ComposeUiNode.Companion.SetModifier);
                                SheetState sheetState2 = sheetState;
                                boolean z3 = ((SheetValue) sheetState2.anchoredDraggableState.targetValue$delegate.getValue()) != SheetValue.Hidden;
                                long j7 = j6;
                                Function0 function04 = function02;
                                ModalBottomSheetKt.m215access$Scrim3JVO9M(j7, function04, z3, composerImpl2, 0);
                                ModalBottomSheetKt.m214ModalBottomSheetContentIQkwcL4(animatable, contextScope, function04, function1, modifier, sheetState2, f6, shape, j, j2, f2, function2, function25, composableLambdaImpl, composerImpl2, 70, 0);
                                composerImpl2.end(true);
                            }
                            return Unit.INSTANCE;
                        }
                    }, composerImpl), composerImpl, (i5 & 112) | 3584);
                    if (sheetState.anchoredDraggableState.getAnchors().anchors.containsKey(SheetValue.Expanded)) {
                        if ((i16 <= 256 || !composerImpl.changed(sheetState)) && (i17 & 384) != 256) {
                            z2 = false;
                        }
                        Object rememberedValue6 = composerImpl.rememberedValue();
                        if (z2 || rememberedValue6 == obj) {
                            rememberedValue6 = new ModalBottomSheetKt$ModalBottomSheet$4$1(sheetState, null);
                            composerImpl.updateRememberedValue(rememberedValue6);
                        }
                        AnchoredGroupPath.LaunchedEffect(composerImpl, sheetState, (Function2) rememberedValue6);
                    }
                    f4 = f3;
                    j5 = j4;
                    function24 = function23;
                    modalBottomSheetProperties3 = modalBottomSheetProperties2;
                }
            } else {
                i7 = i14;
            }
            z = true;
            changedInstance = (i15 != 4) | z | composerImpl.changedInstance(contextScope) | composerImpl.changedInstance(animatable);
            rememberedValue = composerImpl.rememberedValue();
            if (!changedInstance) {
            }
            rememberedValue = new AndroidDialog_androidKt$Dialog$2$1(sheetState, contextScope, animatable, function0);
            composerImpl.updateRememberedValue(rememberedValue);
            Function0 function032 = (Function0) rememberedValue;
            int i162 = i7;
            final long j62 = j4;
            int i172 = i6;
            final float f62 = f3;
            final Function2 function252 = function23;
            DividerKt.ModalBottomSheetDialog(function032, modalBottomSheetProperties2, animatable, ThreadMap_jvmKt.rememberComposableLambda(-314673510, new Function2() { // from class: androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                    if ((((Number) obj3).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    } else {
                        Modifier semantics = SemanticsModifierKt.semantics(OffsetKt.imePadding(SizeKt.FillWholeMaxSize), false, SurfaceKt$Surface$1.AnonymousClass2.INSTANCE$2);
                        MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                        int i18 = composerImpl2.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
                        Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl2, semantics);
                        ComposeUiNode.Companion.getClass();
                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                        composerImpl2.startReusableNode();
                        if (composerImpl2.inserting) {
                            composerImpl2.createNode(layoutNode$Companion$Constructor$1);
                        } else {
                            composerImpl2.useNode();
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl2, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                        AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                        if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i18))) {
                            Scale$$ExternalSyntheticOutline0.m(i18, composerImpl2, i18, composeUiNode$Companion$SetModifier$1);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier, ComposeUiNode.Companion.SetModifier);
                        SheetState sheetState2 = sheetState;
                        boolean z3 = ((SheetValue) sheetState2.anchoredDraggableState.targetValue$delegate.getValue()) != SheetValue.Hidden;
                        long j7 = j62;
                        Function0 function04 = function02;
                        ModalBottomSheetKt.m215access$Scrim3JVO9M(j7, function04, z3, composerImpl2, 0);
                        ModalBottomSheetKt.m214ModalBottomSheetContentIQkwcL4(animatable, contextScope, function04, function1, modifier, sheetState2, f62, shape, j, j2, f2, function2, function252, composableLambdaImpl, composerImpl2, 70, 0);
                        composerImpl2.end(true);
                    }
                    return Unit.INSTANCE;
                }
            }, composerImpl), composerImpl, (i5 & 112) | 3584);
            if (sheetState.anchoredDraggableState.getAnchors().anchors.containsKey(SheetValue.Expanded)) {
            }
            f4 = f3;
            j5 = j4;
            function24 = function23;
            modalBottomSheetProperties3 = modalBottomSheetProperties2;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Number) obj3).intValue();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(i2);
                    ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImpl;
                    Function2 function26 = function24;
                    int i18 = i3;
                    ModalBottomSheetKt.m213ModalBottomSheetdYc4hso(Function0.this, modifier, sheetState, f4, shape, j, j2, f2, j5, function2, function26, modalBottomSheetProperties3, composableLambdaImpl2, (ComposerImpl) obj2, updateChangedFlags, updateChangedFlags2, i18);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:159:0x0280, code lost:
    
        if (r55.changedInstance(r7) != false) goto L185;
     */
    /* renamed from: ModalBottomSheetContent-IQkwcL4, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m214ModalBottomSheetContentIQkwcL4(final Animatable animatable, final ContextScope contextScope, final Function0 function0, final Function1 function1, final Modifier modifier, final SheetState sheetState, final float f, final Shape shape, final long j, final long j2, final float f2, final Function2 function2, final Function2 function22, final ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, final int i, final int i2) {
        int i3;
        int i4;
        Modifier then;
        Modifier then2;
        Object obj;
        boolean z;
        Object rememberedValue;
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
        composerImpl.startRestartGroup(-1676960531);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(boxScopeInstance) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? composerImpl.changed(animatable) : composerImpl.changedInstance(animatable) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerImpl.changedInstance(contextScope) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerImpl.changedInstance(function0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerImpl.changedInstance(function1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= composerImpl.changed(modifier) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= composerImpl.changed(sheetState) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= composerImpl.changed(f) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= composerImpl.changed(shape) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= composerImpl.changed(j) ? 536870912 : 268435456;
        }
        int i5 = i3;
        if ((i2 & 6) == 0) {
            i4 = i2 | (composerImpl.changed(j2) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerImpl.changed(f2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerImpl.changedInstance(function2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= composerImpl.changedInstance(function22) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= composerImpl.changedInstance(composableLambdaImpl) ? 16384 : 8192;
        }
        int i6 = i4;
        if ((i5 & 306783379) == 306783378 && (i6 & 9363) == 9362 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            composerImpl.startDefaults();
            if ((i & 1) != 0 && !composerImpl.getDefaultsInvalid()) {
                composerImpl.skipToGroupEnd();
            }
            composerImpl.endDefaults();
            String m232getString2EP1pXo = Strings_androidKt.m232getString2EP1pXo(R.string.m3c_bottom_sheet_pane_title, composerImpl);
            Modifier then3 = SizeKt.m108widthInVpY3zN4(boxScopeInstance.align(modifier, Alignment.Companion.TopCenter), Float.NaN, f).then(SizeKt.FillWholeMaxWidth);
            int i7 = (i5 & 3670016) ^ 1572864;
            boolean z2 = (i7 > 1048576 && composerImpl.changed(sheetState)) || (i5 & 1572864) == 1048576;
            Object rememberedValue2 = composerImpl.rememberedValue();
            Object obj2 = Composer$Companion.Empty;
            if (z2 || rememberedValue2 == obj2) {
                TweenSpec tweenSpec = SheetDefaultsKt.BottomSheetAnimationSpec;
                rememberedValue2 = new NestedScrollConnection() { // from class: androidx.compose.material3.SheetDefaultsKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1
                    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
                    /* renamed from: onPostFling-RZ2iAVY */
                    public final Object mo64onPostFlingRZ2iAVY(long j3, long j4, Continuation continuation) {
                        function1.invoke(new Float(Velocity.m597getYimpl(j4)));
                        return new Velocity(j4);
                    }

                    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
                    /* renamed from: onPostScroll-DzOQY0M */
                    public final long mo65onPostScrollDzOQY0M(int i8, long j3, long j4) {
                        if (!NestedScrollSource.m403equalsimpl0(i8)) {
                            return 0L;
                        }
                        AnchoredDraggableState anchoredDraggableState = SheetState.this.anchoredDraggableState;
                        float newOffsetForDelta$material3_release = anchoredDraggableState.newOffsetForDelta$material3_release(Offset.m282getYimpl(j4));
                        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = anchoredDraggableState.offset$delegate;
                        float floatValue = Float.isNaN(parcelableSnapshotMutableFloatState.getFloatValue()) ? 0.0f : parcelableSnapshotMutableFloatState.getFloatValue();
                        parcelableSnapshotMutableFloatState.setFloatValue(newOffsetForDelta$material3_release);
                        return TsUtil.Offset(0.0f, newOffsetForDelta$material3_release - floatValue);
                    }

                    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
                    /* renamed from: onPreFling-QWom1Mo, reason: not valid java name */
                    public final Object mo222onPreFlingQWom1Mo(long j3, Continuation continuation) {
                        float m597getYimpl = Velocity.m597getYimpl(j3);
                        SheetState sheetState2 = SheetState.this;
                        float requireOffset = sheetState2.anchoredDraggableState.requireOffset();
                        float minAnchor = sheetState2.anchoredDraggableState.getAnchors().minAnchor();
                        if (m597getYimpl >= 0.0f || requireOffset <= minAnchor) {
                            j3 = 0;
                        } else {
                            function1.invoke(new Float(m597getYimpl));
                        }
                        return new Velocity(j3);
                    }

                    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
                    /* renamed from: onPreScroll-OzD1aCk */
                    public final long mo208onPreScrollOzD1aCk(long j3, int i8) {
                        float m282getYimpl = Offset.m282getYimpl(j3);
                        if (m282getYimpl >= 0.0f || !NestedScrollSource.m403equalsimpl0(i8)) {
                            return 0L;
                        }
                        AnchoredDraggableState anchoredDraggableState = SheetState.this.anchoredDraggableState;
                        float newOffsetForDelta$material3_release = anchoredDraggableState.newOffsetForDelta$material3_release(m282getYimpl);
                        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = anchoredDraggableState.offset$delegate;
                        float floatValue = Float.isNaN(parcelableSnapshotMutableFloatState.getFloatValue()) ? 0.0f : parcelableSnapshotMutableFloatState.getFloatValue();
                        parcelableSnapshotMutableFloatState.setFloatValue(newOffsetForDelta$material3_release);
                        return TsUtil.Offset(0.0f, newOffsetForDelta$material3_release - floatValue);
                    }
                };
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            then = then3.then(new NestedScrollElement((NestedScrollConnection) rememberedValue2, null));
            AnchoredDraggableState anchoredDraggableState = sheetState.anchoredDraggableState;
            Orientation orientation = Orientation.Vertical;
            boolean z3 = (i7 > 1048576 && composerImpl.changed(sheetState)) || (i5 & 1572864) == 1048576;
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (z3 || rememberedValue3 == obj2) {
                rememberedValue3 = new NodeCoordinator$drawBlock$1(10, sheetState);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            Modifier draggableAnchors = Strings_androidKt.draggableAnchors(then, anchoredDraggableState, orientation, (Function2) rememberedValue3);
            AnchoredDraggableState$draggableState$1 anchoredDraggableState$draggableState$1 = sheetState.anchoredDraggableState.draggableState;
            boolean isVisible = sheetState.isVisible();
            boolean z4 = sheetState.anchoredDraggableState.dragTarget$delegate.getValue() != null;
            boolean z5 = (i5 & 57344) == 16384;
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (z5 || rememberedValue4 == obj2) {
                rememberedValue4 = new ModalBottomSheetKt$ModalBottomSheetContent$4$1(function1, null);
                composerImpl.updateRememberedValue(rememberedValue4);
            }
            then2 = draggableAnchors.then(new DraggableElement(anchoredDraggableState$draggableState$1, orientation, (r19 & 4) != 0 ? true : isVisible, (r19 & 8) != 0 ? null : null, (r19 & 16) != 0 ? false : z4, DraggableKt.NoOpOnDragStarted, (Function3) rememberedValue4, (r19 & 128) != 0 ? false : false));
            boolean changed = composerImpl.changed(m232getString2EP1pXo);
            Object rememberedValue5 = composerImpl.rememberedValue();
            if (changed || rememberedValue5 == obj2) {
                rememberedValue5 = new StringsKt__StringsKt$splitToSequence$1(m232getString2EP1pXo, 3);
                composerImpl.updateRememberedValue(rememberedValue5);
            }
            boolean z6 = false;
            Modifier semantics = SemanticsModifierKt.semantics(then2, false, (Function1) rememberedValue5);
            boolean z7 = (i7 > 1048576 && composerImpl.changed(sheetState)) || (i5 & 1572864) == 1048576;
            if ((i5 & 112) != 32) {
                obj = animatable;
                if ((i5 & 64) != 0) {
                }
                z = z7 | z6;
                rememberedValue = composerImpl.rememberedValue();
                if (!z || rememberedValue == obj2) {
                    rememberedValue = new ScaffoldKt$Scaffold$1$1(sheetState, 27, obj);
                    composerImpl.updateRememberedValue(rememberedValue);
                }
                int i8 = i5 >> 21;
                int i9 = i6 << 9;
                SurfaceKt.m226SurfaceT9BRK9s(ColorKt.graphicsLayer(semantics, (Function1) rememberedValue), shape, j, j2, f2, 0.0f, ThreadMap_jvmKt.rememberComposableLambda(-692668920, new Function2() { // from class: androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$7
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
                        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r7v1 ??, still in use, count: 1, list:
                          (r7v1 ?? I:java.lang.Object) from 0x0111: INVOKE (r1v1 ?? I:androidx.compose.runtime.ComposerImpl), (r7v1 ?? I:java.lang.Object) VIRTUAL call: androidx.compose.runtime.ComposerImpl.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
                        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
                        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
                        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
                        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
                        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
                        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
                        */
                    @Override // kotlin.jvm.functions.Function2
                    public final java.lang.Object invoke(
                    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
                        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r7v1 ??, still in use, count: 1, list:
                          (r7v1 ?? I:java.lang.Object) from 0x0111: INVOKE (r1v1 ?? I:androidx.compose.runtime.ComposerImpl), (r7v1 ?? I:java.lang.Object) VIRTUAL call: androidx.compose.runtime.ComposerImpl.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
                        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
                        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
                        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
                        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
                        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
                        */
                    /*  JADX ERROR: Method generation error
                        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r23v0 ??
                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:238)
                        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:223)
                        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:168)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:401)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                        */
                }, composerImpl), composerImpl, (i8 & 896) | (i8 & 112) | 12582912 | (i9 & 7168) | (i9 & 57344), 96);
            } else {
                obj = animatable;
            }
            z6 = true;
            z = z7 | z6;
            rememberedValue = composerImpl.rememberedValue();
            if (!z) {
            }
            rememberedValue = new ScaffoldKt$Scaffold$1$1(sheetState, 27, obj);
            composerImpl.updateRememberedValue(rememberedValue);
            int i82 = i5 >> 21;
            int i92 = i6 << 9;
            SurfaceKt.m226SurfaceT9BRK9s(ColorKt.graphicsLayer(semantics, (Function1) rememberedValue), shape, j, j2, f2, 0.0f, ThreadMap_jvmKt.rememberComposableLambda(-692668920, new Function2() { // from class: androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
                    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r7v1 ??, still in use, count: 1, list:
                      (r7v1 ?? I:java.lang.Object) from 0x0111: INVOKE (r1v1 ?? I:androidx.compose.runtime.ComposerImpl), (r7v1 ?? I:java.lang.Object) VIRTUAL call: androidx.compose.runtime.ComposerImpl.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
                    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
                    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
                    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
                    	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
                    */
                /*  JADX ERROR: Method generation error
                    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r23v0 ??
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:238)
                    	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:223)
                    	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:168)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:401)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                    */
                @Override // kotlin.jvm.functions.Function2
                public final java.lang.Object invoke(
                /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
                    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r7v1 ??, still in use, count: 1, list:
                      (r7v1 ?? I:java.lang.Object) from 0x0111: INVOKE (r1v1 ?? I:androidx.compose.runtime.ComposerImpl), (r7v1 ?? I:java.lang.Object) VIRTUAL call: androidx.compose.runtime.ComposerImpl.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
                    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
                    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
                    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
                    */
                /*  JADX ERROR: Method generation error
                    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r23v0 ??
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:238)
                    	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:223)
                    	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:168)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:401)
                    */
            }, composerImpl), composerImpl, (i82 & 896) | (i82 & 112) | 12582912 | (i92 & 7168) | (i92 & 57344), 96);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$8
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    ((Number) obj4).intValue();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(i2);
                    ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImpl;
                    ContextScope contextScope2 = contextScope;
                    float f3 = f2;
                    Function2 function23 = function2;
                    ModalBottomSheetKt.m214ModalBottomSheetContentIQkwcL4(Animatable.this, contextScope2, function0, function1, modifier, sheetState, f, shape, j, j2, f3, function23, function22, composableLambdaImpl2, (ComposerImpl) obj3, updateChangedFlags, updateChangedFlags2);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* renamed from: access$Scrim-3J-VO9M, reason: not valid java name */
    public static final void m215access$Scrim3JVO9M(final long j, final Function0 function0, final boolean z, ComposerImpl composerImpl, final int i) {
        int i2;
        boolean z2;
        composerImpl.startRestartGroup(951870469);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(z) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 147) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else if (j != 16) {
            State animateFloatAsState = AnimateAsStateKt.animateFloatAsState(z ? 1.0f : 0.0f, new TweenSpec(0, (ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0) null, 7), null, composerImpl, 48, 28);
            Object m232getString2EP1pXo = Strings_androidKt.m232getString2EP1pXo(R.string.close_sheet, composerImpl);
            composerImpl.startReplaceGroup(-1785653838);
            Object obj = Composer$Companion.Empty;
            Modifier modifier = Modifier.Companion.$$INSTANCE;
            if (z) {
                int i4 = i3 & 112;
                boolean z3 = i4 == 32;
                Object rememberedValue = composerImpl.rememberedValue();
                if (z3 || rememberedValue == obj) {
                    rememberedValue = new ModalBottomSheetKt$Scrim$dismissSheet$1$1(function0, null);
                    composerImpl.updateRememberedValue(rememberedValue);
                }
                Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(modifier, function0, (Function2) rememberedValue);
                boolean changed = (i4 == 32) | composerImpl.changed(m232getString2EP1pXo);
                Object rememberedValue2 = composerImpl.rememberedValue();
                if (changed || rememberedValue2 == obj) {
                    rememberedValue2 = new ScaffoldKt$Scaffold$1$1(m232getString2EP1pXo, 28, function0);
                    composerImpl.updateRememberedValue(rememberedValue2);
                }
                modifier = SemanticsModifierKt.semantics(pointerInput, true, (Function1) rememberedValue2);
                z2 = false;
            } else {
                z2 = false;
            }
            composerImpl.end(z2);
            Modifier then = SizeKt.FillWholeMaxSize.then(modifier);
            boolean changed2 = composerImpl.changed(animateFloatAsState) | ((i3 & 14) == 4);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changed2 || rememberedValue3 == obj) {
                rememberedValue3 = new ModalBottomSheetKt$Scrim$1$1(j, animateFloatAsState);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            ImageKt.Canvas(then, (Function1) rememberedValue3, composerImpl, 0);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: androidx.compose.material3.ModalBottomSheetKt$Scrim$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Number) obj3).intValue();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    Function0 function02 = function0;
                    boolean z4 = z;
                    ModalBottomSheetKt.m215access$Scrim3JVO9M(j, function02, z4, (ComposerImpl) obj2, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final float access$calculatePredictiveBackScaleX(ReusableGraphicsLayerScope reusableGraphicsLayerScope, float f) {
        float m294getWidthimpl = Size.m294getWidthimpl(reusableGraphicsLayerScope.size);
        if (Float.isNaN(m294getWidthimpl) || m294getWidthimpl == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (MathHelpersKt.lerp(0.0f, Math.min(reusableGraphicsLayerScope.graphicsDensity.getDensity() * PredictiveBackMaxScaleXDistance, m294getWidthimpl), f) / m294getWidthimpl);
    }

    public static final float access$calculatePredictiveBackScaleY(ReusableGraphicsLayerScope reusableGraphicsLayerScope, float f) {
        float m292getHeightimpl = Size.m292getHeightimpl(reusableGraphicsLayerScope.size);
        if (Float.isNaN(m292getHeightimpl) || m292getHeightimpl == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (MathHelpersKt.lerp(0.0f, Math.min(reusableGraphicsLayerScope.graphicsDensity.getDensity() * PredictiveBackMaxScaleYDistance, m292getHeightimpl), f) / m292getHeightimpl);
    }

    public static final SheetState rememberModalBottomSheetState(int i, int i2, ComposerImpl composerImpl, Function1 function1, boolean z) {
        int i3 = 6;
        final SheetValue sheetValue = SheetValue.Hidden;
        boolean z2 = true;
        final boolean z3 = (i2 & 1) != 0 ? false : z;
        final Function1 function12 = (i2 & 2) != 0 ? SurfaceKt$Surface$1.AnonymousClass2.INSTANCE$3 : function1;
        int i4 = (i & 14) | 384 | (i & 112);
        TweenSpec tweenSpec = SheetDefaultsKt.BottomSheetAnimationSpec;
        final Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
        Object[] objArr = {Boolean.valueOf(z3), function12, Boolean.FALSE};
        SheetState$Companion$Saver$1 sheetState$Companion$Saver$1 = SheetState$Companion$Saver$1.INSTANCE;
        final boolean z4 = false;
        SheetState$Companion$Saver$2 sheetState$Companion$Saver$2 = new SheetState$Companion$Saver$2(z3, density, function12, false);
        LoaderManagerImpl loaderManagerImpl = SaverKt.AutoSaver;
        LoaderManagerImpl loaderManagerImpl2 = new LoaderManagerImpl(sheetState$Companion$Saver$1, i3, sheetState$Companion$Saver$2);
        boolean changed = ((((i4 & 14) ^ 6) > 4 && composerImpl.changed(z3)) || (6 & i4) == 4) | composerImpl.changed(density);
        if ((((i4 & 112) ^ 48) <= 32 || !composerImpl.changed(function12)) && (i4 & 48) != 32) {
            z2 = false;
        }
        boolean changed2 = changed | z2 | composerImpl.changed(false);
        Object rememberedValue = composerImpl.rememberedValue();
        if (changed2 || rememberedValue == Composer$Companion.Empty) {
            rememberedValue = new Function0() { // from class: androidx.compose.material3.SheetDefaultsKt$rememberSheetState$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return new SheetState(z3, density, sheetValue, function12, z4);
                }
            };
            composerImpl.updateRememberedValue(rememberedValue);
        }
        return (SheetState) MathHelpersKt.rememberSaveable(objArr, loaderManagerImpl2, (Function0) rememberedValue, composerImpl, 0, 4);
    }
}
