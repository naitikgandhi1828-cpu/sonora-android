package androidx.compose.material3;

import android.content.res.Configuration;
import android.view.View;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.ripple.RippleAlpha;
import androidx.compose.material3.ModalBottomSheetDialogWrapper;
import androidx.compose.material3.tokens.CheckboxTokens;
import androidx.compose.material3.tokens.DialogTokens;
import androidx.compose.material3.tokens.NavigationBarTokens;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$2$1;
import androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1;
import androidx.compose.ui.window.DialogProperties;
import androidx.media3.extractor.ts.TsUtil;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public abstract class DividerKt {
    public static final ModalBottomSheetProperties properties = new ModalBottomSheetProperties(true);
    public static final RippleAlpha RippleAlpha = new RippleAlpha(0.16f, 0.1f, 0.08f, 0.1f);

    /* JADX WARN: Removed duplicated region for block: B:100:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0161  */
    /* renamed from: AlertDialog-Oix01E0, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m206AlertDialogOix01E0(final Function0 function0, final ComposableLambdaImpl composableLambdaImpl, Modifier modifier, Function2 function2, Function2 function22, final Function2 function23, final Function2 function24, Shape shape, final long j, long j2, final long j3, final long j4, final float f, DialogProperties dialogProperties, ComposerImpl composerImpl, final int i, final int i2, final int i3) {
        int i4;
        Function2 function25;
        int i5;
        Shape shape2;
        int i6;
        int i7;
        DialogProperties dialogProperties2;
        Modifier modifier2;
        Function2 function26;
        Shape shape3;
        int i8;
        DialogProperties dialogProperties3;
        long j5;
        Function2 function27;
        final Modifier modifier3;
        final Function2 function28;
        final Function2 function29;
        final Shape shape4;
        final long j6;
        final DialogProperties dialogProperties4;
        RecomposeScopeImpl endRestartGroup;
        composerImpl.startRestartGroup(-2081346864);
        if ((i & 6) == 0) {
            i4 = (composerImpl.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= composerImpl.changedInstance(composableLambdaImpl) ? 32 : 16;
        }
        int i9 = i4 | 384;
        int i10 = i3 & 8;
        if (i10 != 0) {
            i9 = i4 | 3456;
        } else if ((i & 3072) == 0) {
            function25 = function2;
            i9 |= composerImpl.changedInstance(function25) ? 2048 : 1024;
            i5 = i9 | 24576;
            if ((i & 196608) == 0) {
                i5 |= composerImpl.changedInstance(function23) ? 131072 : 65536;
            }
            if ((i & 1572864) == 0) {
                i5 |= composerImpl.changedInstance(function24) ? 1048576 : 524288;
            }
            if ((i & 12582912) != 0) {
                shape2 = shape;
                i5 |= ((i3 & 128) == 0 && composerImpl.changed(shape2)) ? 8388608 : 4194304;
            } else {
                shape2 = shape;
            }
            if ((100663296 & i) == 0) {
                i5 |= composerImpl.changed(j) ? 67108864 : 33554432;
            }
            if ((805306368 & i) == 0) {
                i5 |= 268435456;
            }
            if ((i2 & 6) != 0) {
                i6 = i2 | (composerImpl.changed(j3) ? 4 : 2);
            } else {
                i6 = i2;
            }
            if ((i2 & 48) == 0) {
                i6 |= composerImpl.changed(j4) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                i6 |= composerImpl.changed(f) ? 256 : 128;
            }
            i7 = i3 & 8192;
            if (i7 == 0) {
                i6 |= 3072;
            } else if ((i2 & 3072) == 0) {
                dialogProperties2 = dialogProperties;
                i6 |= composerImpl.changed(dialogProperties2) ? 2048 : 1024;
                if ((306783379 & i5) != 306783378 && (i6 & 1171) == 1170 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                    modifier3 = modifier;
                    function29 = function22;
                    j6 = j2;
                    function28 = function25;
                    dialogProperties4 = dialogProperties2;
                    shape4 = shape2;
                } else {
                    composerImpl.startDefaults();
                    if ((i & 1) != 0 || composerImpl.getDefaultsInvalid()) {
                        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                        if (i10 != 0) {
                            function25 = null;
                        }
                        if ((128 & i3) != 0) {
                            int i11 = AlertDialogDefaults.$r8$clinit;
                            shape2 = ShapesKt.getValue(DialogTokens.ContainerShape, composerImpl);
                            i5 &= -29360129;
                        }
                        int i12 = AlertDialogDefaults.$r8$clinit;
                        long value = ColorSchemeKt.getValue(DialogTokens.IconColor, composerImpl);
                        int i13 = i5 & (-1879048193);
                        if (i7 != 0) {
                            modifier2 = companion;
                            function26 = function25;
                            shape3 = shape2;
                            i8 = i13;
                            dialogProperties3 = new DialogProperties(7, false, false);
                        } else {
                            modifier2 = companion;
                            function26 = function25;
                            shape3 = shape2;
                            i8 = i13;
                            dialogProperties3 = dialogProperties2;
                        }
                        j5 = value;
                        function27 = null;
                    } else {
                        composerImpl.skipToGroupEnd();
                        if ((128 & i3) != 0) {
                            i5 &= -29360129;
                        }
                        i8 = i5 & (-1879048193);
                        modifier2 = modifier;
                        function27 = function22;
                        j5 = j2;
                        function26 = function25;
                        shape3 = shape2;
                        dialogProperties3 = dialogProperties2;
                    }
                    composerImpl.endDefaults();
                    AlertDialogKt.m197AlertDialogImplwrnwzgE(function0, composableLambdaImpl, modifier2, function26, function27, function23, function24, shape3, j, j5, j3, j4, f, dialogProperties3, composerImpl, i8 & 2147483646, i6 & 8190);
                    modifier3 = modifier2;
                    function28 = function26;
                    function29 = function27;
                    shape4 = shape3;
                    j6 = j5;
                    dialogProperties4 = dialogProperties3;
                }
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.block = new Function2() { // from class: androidx.compose.material3.AndroidAlertDialog_androidKt$AlertDialog$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                            int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(i2);
                            ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImpl;
                            long j7 = j4;
                            int i14 = i3;
                            DividerKt.m206AlertDialogOix01E0(Function0.this, composableLambdaImpl2, modifier3, function28, function29, function23, function24, shape4, j, j6, j3, j7, f, dialogProperties4, (ComposerImpl) obj, updateChangedFlags, updateChangedFlags2, i14);
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            dialogProperties2 = dialogProperties;
            if ((306783379 & i5) != 306783378) {
            }
            composerImpl.startDefaults();
            if ((i & 1) != 0) {
            }
            Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
            if (i10 != 0) {
            }
            if ((128 & i3) != 0) {
            }
            int i122 = AlertDialogDefaults.$r8$clinit;
            long value2 = ColorSchemeKt.getValue(DialogTokens.IconColor, composerImpl);
            int i132 = i5 & (-1879048193);
            if (i7 != 0) {
            }
            j5 = value2;
            function27 = null;
            composerImpl.endDefaults();
            AlertDialogKt.m197AlertDialogImplwrnwzgE(function0, composableLambdaImpl, modifier2, function26, function27, function23, function24, shape3, j, j5, j3, j4, f, dialogProperties3, composerImpl, i8 & 2147483646, i6 & 8190);
            modifier3 = modifier2;
            function28 = function26;
            function29 = function27;
            shape4 = shape3;
            j6 = j5;
            dialogProperties4 = dialogProperties3;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        function25 = function2;
        i5 = i9 | 24576;
        if ((i & 196608) == 0) {
        }
        if ((i & 1572864) == 0) {
        }
        if ((i & 12582912) != 0) {
        }
        if ((100663296 & i) == 0) {
        }
        if ((805306368 & i) == 0) {
        }
        if ((i2 & 6) != 0) {
        }
        if ((i2 & 48) == 0) {
        }
        if ((i2 & 384) == 0) {
        }
        i7 = i3 & 8192;
        if (i7 == 0) {
        }
        dialogProperties2 = dialogProperties;
        if ((306783379 & i5) != 306783378) {
        }
        composerImpl.startDefaults();
        if ((i & 1) != 0) {
        }
        Modifier.Companion companion22 = Modifier.Companion.$$INSTANCE;
        if (i10 != 0) {
        }
        if ((128 & i3) != 0) {
        }
        int i1222 = AlertDialogDefaults.$r8$clinit;
        long value22 = ColorSchemeKt.getValue(DialogTokens.IconColor, composerImpl);
        int i1322 = i5 & (-1879048193);
        if (i7 != 0) {
        }
        j5 = value22;
        function27 = null;
        composerImpl.endDefaults();
        AlertDialogKt.m197AlertDialogImplwrnwzgE(function0, composableLambdaImpl, modifier2, function26, function27, function23, function24, shape3, j, j5, j3, j4, f, dialogProperties3, composerImpl, i8 & 2147483646, i6 & 8190);
        modifier3 = modifier2;
        function28 = function26;
        function29 = function27;
        shape4 = shape3;
        j6 = j5;
        dialogProperties4 = dialogProperties3;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* renamed from: HorizontalDivider-9IZ8Weo, reason: not valid java name */
    public static final void m207HorizontalDivider9IZ8Weo(Modifier modifier, float f, final long j, ComposerImpl composerImpl, final int i) {
        Modifier modifier2;
        final float f2;
        final Modifier modifier3;
        final float f3;
        composerImpl.startRestartGroup(75144485);
        int i2 = i | 54;
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(j) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            modifier3 = modifier;
            f3 = f;
        } else {
            composerImpl.startDefaults();
            if ((i & 1) == 0 || composerImpl.getDefaultsInvalid()) {
                modifier2 = Modifier.Companion.$$INSTANCE;
                f2 = DividerDefaults.Thickness;
            } else {
                composerImpl.skipToGroupEnd();
                modifier2 = modifier;
                f2 = f;
            }
            composerImpl.endDefaults();
            Modifier m97height3ABfNKs = SizeKt.m97height3ABfNKs(modifier2.then(SizeKt.FillWholeMaxWidth), f2);
            boolean z = true;
            boolean z2 = (i2 & 112) == 32;
            if ((((i2 & 896) ^ 384) <= 256 || !composerImpl.changed(j)) && (i2 & 384) != 256) {
                z = false;
            }
            boolean z3 = z2 | z;
            Object rememberedValue = composerImpl.rememberedValue();
            if (z3 || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new Function1() { // from class: androidx.compose.material3.DividerKt$HorizontalDivider$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        DrawScope drawScope = (DrawScope) obj;
                        float f4 = f2;
                        float f5 = 2;
                        drawScope.mo370drawLineNGM6Ib0(j, TsUtil.Offset(0.0f, drawScope.mo59toPx0680j_4(f4) / f5), TsUtil.Offset(Size.m294getWidthimpl(drawScope.mo391getSizeNHjbRc()), drawScope.mo59toPx0680j_4(f4) / f5), drawScope.mo59toPx0680j_4(f4), 0, null, 1.0f, null, 3);
                        return Unit.INSTANCE;
                    }
                };
                composerImpl.updateRememberedValue(rememberedValue);
            }
            ImageKt.Canvas(m97height3ABfNKs, (Function1) rememberedValue, composerImpl, 0);
            modifier3 = modifier2;
            f3 = f2;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: androidx.compose.material3.DividerKt$HorizontalDivider$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    long j2 = j;
                    DividerKt.m207HorizontalDivider9IZ8Weo(Modifier.this, f3, j2, (ComposerImpl) obj, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x014e, code lost:
    
        if (r1 == r0) goto L59;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ModalBottomSheetDialog(Function0 function0, ModalBottomSheetProperties modalBottomSheetProperties, Animatable animatable, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i) {
        int i2;
        boolean z;
        Object obj;
        int i3;
        Object obj2;
        composerImpl.startRestartGroup(1254951810);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(modalBottomSheetProperties) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? composerImpl.changed(animatable) : composerImpl.changedInstance(animatable) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changedInstance(composableLambdaImpl) ? 2048 : 1024;
        }
        int i4 = i2;
        if ((i4 & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            View view = (View) composerImpl.consume(AndroidCompositionLocals_androidKt.LocalView);
            Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
            LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
            ComposerImpl.CompositionContextImpl rememberCompositionContext = AnchoredGroupPath.rememberCompositionContext(composerImpl);
            MutableState rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(composableLambdaImpl, composerImpl);
            UUID uuid = (UUID) MathHelpersKt.rememberSaveable(new Object[0], null, ShapesKt$LocalShapes$1.INSTANCE$7, composerImpl, 3072, 6);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj3 = Composer$Companion.Empty;
            if (rememberedValue == obj3) {
                rememberedValue = Transition$$ExternalSyntheticOutline0.m(AnchoredGroupPath.createCompositionCoroutineScope(composerImpl), composerImpl);
            }
            ContextScope contextScope = ((CompositionScopedCoroutineScopeCanceller) rememberedValue).coroutineScope;
            boolean z2 = (((Configuration) composerImpl.consume(AndroidCompositionLocals_androidKt.LocalConfiguration)).uiMode & 48) == 32;
            boolean changed = composerImpl.changed(view) | composerImpl.changed(density);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changed || rememberedValue2 == obj3) {
                z = true;
                obj = obj3;
                i3 = i4;
                ModalBottomSheetDialogWrapper modalBottomSheetDialogWrapper = new ModalBottomSheetDialogWrapper(function0, modalBottomSheetProperties, view, layoutDirection, density, uuid, animatable, contextScope, z2);
                ComposableLambdaImpl composableLambdaImpl2 = new ComposableLambdaImpl(-1560960657, new AndroidDialog_androidKt$Dialog$dialog$1$1$1(rememberUpdatedState, 2), true);
                ModalBottomSheetDialogLayout modalBottomSheetDialogLayout = modalBottomSheetDialogWrapper.dialogLayout;
                modalBottomSheetDialogLayout.setParentCompositionContext(rememberCompositionContext);
                modalBottomSheetDialogLayout.content$delegate.setValue(composableLambdaImpl2);
                modalBottomSheetDialogLayout.shouldCreateCompositionOnAttachedToWindow = true;
                modalBottomSheetDialogLayout.createComposition();
                composerImpl.updateRememberedValue(modalBottomSheetDialogWrapper);
                rememberedValue2 = modalBottomSheetDialogWrapper;
            } else {
                z = true;
                obj = obj3;
                i3 = i4;
            }
            ModalBottomSheetDialogWrapper modalBottomSheetDialogWrapper2 = (ModalBottomSheetDialogWrapper) rememberedValue2;
            boolean changedInstance = composerImpl.changedInstance(modalBottomSheetDialogWrapper2);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changedInstance) {
                obj2 = obj;
            } else {
                obj2 = obj;
            }
            rememberedValue3 = new ModalBottomSheetDialogWrapper.AnonymousClass3(modalBottomSheetDialogWrapper2, 1);
            composerImpl.updateRememberedValue(rememberedValue3);
            AnchoredGroupPath.DisposableEffect(modalBottomSheetDialogWrapper2, (Function1) rememberedValue3, composerImpl);
            boolean changedInstance2 = composerImpl.changedInstance(modalBottomSheetDialogWrapper2) | ((i3 & 14) == 4 ? z : false);
            if ((i3 & 112) != 32) {
                z = false;
            }
            boolean changed2 = changedInstance2 | z | composerImpl.changed(layoutDirection);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (changed2 || rememberedValue4 == obj2) {
                Object androidDialog_androidKt$Dialog$2$1 = new AndroidDialog_androidKt$Dialog$2$1(modalBottomSheetDialogWrapper2, function0, modalBottomSheetProperties, layoutDirection, 4);
                composerImpl.updateRememberedValue(androidDialog_androidKt$Dialog$2$1);
                rememberedValue4 = androidDialog_androidKt$Dialog$2$1;
            }
            AnchoredGroupPath.SideEffect((Function0) rememberedValue4, composerImpl);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MaterialThemeKt$MaterialTheme$2(function0, modalBottomSheetProperties, animatable, composableLambdaImpl, i, 5);
        }
    }

    public static CheckboxColors getDefaultCheckboxColors$material3_release(ColorScheme colorScheme) {
        long Color;
        long Color2;
        long Color3;
        long Color4;
        long Color5;
        CheckboxColors checkboxColors = colorScheme.defaultCheckboxColorsCached;
        if (checkboxColors != null) {
            return checkboxColors;
        }
        long fromToken = ColorSchemeKt.fromToken(colorScheme, CheckboxTokens.SelectedIconColor);
        long j = Color.Transparent;
        int i = CheckboxTokens.SelectedContainerColor;
        long fromToken2 = ColorSchemeKt.fromToken(colorScheme, i);
        int i2 = CheckboxTokens.SelectedDisabledContainerColor;
        Color = ColorKt.Color(Color.m319getRedimpl(r9), Color.m318getGreenimpl(r9), Color.m316getBlueimpl(r9), 0.38f, Color.m317getColorSpaceimpl(ColorSchemeKt.fromToken(colorScheme, i2)));
        Color2 = ColorKt.Color(Color.m319getRedimpl(r9), Color.m318getGreenimpl(r9), Color.m316getBlueimpl(r9), 0.38f, Color.m317getColorSpaceimpl(ColorSchemeKt.fromToken(colorScheme, i2)));
        long fromToken3 = ColorSchemeKt.fromToken(colorScheme, i);
        long fromToken4 = ColorSchemeKt.fromToken(colorScheme, CheckboxTokens.UnselectedOutlineColor);
        Color3 = ColorKt.Color(Color.m319getRedimpl(r9), Color.m318getGreenimpl(r9), Color.m316getBlueimpl(r9), 0.38f, Color.m317getColorSpaceimpl(ColorSchemeKt.fromToken(colorScheme, i2)));
        Color4 = ColorKt.Color(Color.m319getRedimpl(r9), Color.m318getGreenimpl(r9), Color.m316getBlueimpl(r9), 0.38f, Color.m317getColorSpaceimpl(ColorSchemeKt.fromToken(colorScheme, CheckboxTokens.UnselectedDisabledOutlineColor)));
        Color5 = ColorKt.Color(Color.m319getRedimpl(r9), Color.m318getGreenimpl(r9), Color.m316getBlueimpl(r9), 0.38f, Color.m317getColorSpaceimpl(ColorSchemeKt.fromToken(colorScheme, i2)));
        CheckboxColors checkboxColors2 = new CheckboxColors(fromToken, j, fromToken2, j, Color, j, Color2, fromToken3, fromToken4, Color3, Color4, Color5);
        colorScheme.defaultCheckboxColorsCached = checkboxColors2;
        return checkboxColors2;
    }

    public static NavigationBarItemColors getDefaultNavigationBarItemColors$material3_release(ColorScheme colorScheme) {
        long Color;
        long Color2;
        NavigationBarItemColors navigationBarItemColors = colorScheme.defaultNavigationBarItemColorsCached;
        if (navigationBarItemColors != null) {
            return navigationBarItemColors;
        }
        float f = NavigationBarTokens.ActiveIndicatorHeight;
        long fromToken = ColorSchemeKt.fromToken(colorScheme, 15);
        long fromToken2 = ColorSchemeKt.fromToken(colorScheme, 18);
        long fromToken3 = ColorSchemeKt.fromToken(colorScheme, 32);
        int i = NavigationBarTokens.InactiveIconColor;
        long fromToken4 = ColorSchemeKt.fromToken(colorScheme, i);
        int i2 = NavigationBarTokens.InactiveLabelTextColor;
        long fromToken5 = ColorSchemeKt.fromToken(colorScheme, i2);
        Color = ColorKt.Color(Color.m319getRedimpl(r14), Color.m318getGreenimpl(r14), Color.m316getBlueimpl(r14), 0.38f, Color.m317getColorSpaceimpl(ColorSchemeKt.fromToken(colorScheme, i)));
        Color2 = ColorKt.Color(Color.m319getRedimpl(r14), Color.m318getGreenimpl(r14), Color.m316getBlueimpl(r14), 0.38f, Color.m317getColorSpaceimpl(ColorSchemeKt.fromToken(colorScheme, i2)));
        NavigationBarItemColors navigationBarItemColors2 = new NavigationBarItemColors(fromToken, fromToken2, fromToken3, fromToken4, fromToken5, Color, Color2);
        colorScheme.defaultNavigationBarItemColorsCached = navigationBarItemColors2;
        return navigationBarItemColors2;
    }
}
