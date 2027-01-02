package androidx.compose.material3;

import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.internal.DropdownMenuPositionProvider;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1;
import androidx.compose.ui.window.AndroidPopup_androidKt;
import androidx.compose.ui.window.PopupProperties;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public abstract class AndroidMenu_androidKt {
    public static final PopupProperties DefaultMenuProperties = new PopupProperties(14, true);

    /* renamed from: DropdownMenu-IlH_yew, reason: not valid java name */
    public static final void m198DropdownMenuIlH_yew(final boolean z, final Function0 function0, final Modifier modifier, final long j, ScrollState scrollState, PopupProperties popupProperties, final Shape shape, final long j2, final float f, final float f2, final ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, final int i, final int i2) {
        int i3;
        PopupProperties popupProperties2;
        int i4;
        ScrollState scrollState2;
        final ScrollState scrollState3;
        final PopupProperties popupProperties3;
        composerImpl.startRestartGroup(1431928300);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerImpl.changed(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerImpl.changed(j) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= 8192;
        }
        int i5 = i3 | 196608;
        if ((1572864 & i) == 0) {
            i5 |= composerImpl.changed(shape) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i5 |= composerImpl.changed(j2) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i5 |= composerImpl.changed(f) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i5 |= composerImpl.changed(f2) ? 536870912 : 268435456;
        }
        int i6 = i2 | 6;
        if ((i2 & 48) == 0) {
            i6 |= composerImpl.changedInstance(composableLambdaImpl) ? 32 : 16;
        }
        if ((306783379 & i5) == 306783378 && (i6 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            scrollState3 = scrollState;
            popupProperties3 = popupProperties;
        } else {
            composerImpl.startDefaults();
            if ((i & 1) == 0 || composerImpl.getDefaultsInvalid()) {
                ScrollState rememberScrollState = ImageKt.rememberScrollState(composerImpl);
                popupProperties2 = DefaultMenuProperties;
                i4 = i5 & (-57345);
                scrollState2 = rememberScrollState;
            } else {
                composerImpl.skipToGroupEnd();
                popupProperties2 = popupProperties;
                i4 = i5 & (-57345);
                scrollState2 = scrollState;
            }
            composerImpl.endDefaults();
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (rememberedValue == obj) {
                rememberedValue = new MutableTransitionState(Boolean.FALSE);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            final MutableTransitionState mutableTransitionState = (MutableTransitionState) rememberedValue;
            mutableTransitionState.targetState$delegate.setValue(Boolean.valueOf(z));
            if (((Boolean) mutableTransitionState.currentState$delegate.getValue()).booleanValue() || ((Boolean) mutableTransitionState.targetState$delegate.getValue()).booleanValue()) {
                Object rememberedValue2 = composerImpl.rememberedValue();
                if (rememberedValue2 == obj) {
                    rememberedValue2 = AnchoredGroupPath.mutableStateOf(new TransformOrigin(TransformOrigin.Center), NeverEqualPolicy.INSTANCE$3);
                    composerImpl.updateRememberedValue(rememberedValue2);
                }
                final MutableState mutableState = (MutableState) rememberedValue2;
                Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
                boolean changed = ((i4 & 7168) == 2048) | composerImpl.changed(density);
                Object rememberedValue3 = composerImpl.rememberedValue();
                if (changed || rememberedValue3 == obj) {
                    rememberedValue3 = new DropdownMenuPositionProvider(j, density, new AndroidDialog_androidKt$Dialog$dialog$1$1$1(mutableState, 1));
                    composerImpl.updateRememberedValue(rememberedValue3);
                }
                final ScrollState scrollState4 = scrollState2;
                AndroidPopup_androidKt.Popup((DropdownMenuPositionProvider) rememberedValue3, function0, popupProperties2, ThreadMap_jvmKt.rememberComposableLambda(2126968933, new Function2() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$1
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
                            MenuKt.m212DropdownMenuContentQj0Zi0g(Modifier.this, mutableTransitionState, mutableState, scrollState4, shape, j2, f, f2, composableLambdaImpl, composerImpl2, 384);
                        }
                        return Unit.INSTANCE;
                    }
                }, composerImpl), composerImpl, (i4 & 112) | 3072 | ((i4 >> 9) & 896), 0);
            }
            scrollState3 = scrollState2;
            popupProperties3 = popupProperties2;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$2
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
                    float f3 = f;
                    float f4 = f2;
                    AndroidMenu_androidKt.m198DropdownMenuIlH_yew(z, function0, modifier, j, scrollState3, popupProperties3, shape, j2, f3, f4, composableLambdaImpl2, (ComposerImpl) obj2, updateChangedFlags, updateChangedFlags2);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void DropdownMenuItem(final ComposableLambdaImpl composableLambdaImpl, final Function0 function0, Modifier modifier, final Function2 function2, Function2 function22, boolean z, final MenuItemColors menuItemColors, PaddingValues paddingValues, MutableInteractionSourceImpl mutableInteractionSourceImpl, ComposerImpl composerImpl, final int i, final int i2) {
        int i3;
        Function2 function23;
        int i4;
        boolean z2;
        int i5;
        PaddingValues paddingValues2;
        Function2 function24;
        boolean z3;
        Modifier modifier2;
        MutableInteractionSourceImpl mutableInteractionSourceImpl2;
        final Modifier modifier3;
        final Function2 function25;
        final boolean z4;
        final PaddingValues paddingValues3;
        final MutableInteractionSourceImpl mutableInteractionSourceImpl3;
        RecomposeScopeImpl endRestartGroup;
        composerImpl.startRestartGroup(1826340448);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changedInstance(composableLambdaImpl) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changedInstance(function0) ? 32 : 16;
        }
        int i6 = i3 | 384;
        if ((i & 3072) == 0) {
            i6 |= composerImpl.changedInstance(function2) ? 2048 : 1024;
        }
        int i7 = i2 & 16;
        if (i7 != 0) {
            i6 |= 24576;
        } else if ((i & 24576) == 0) {
            function23 = function22;
            i6 |= composerImpl.changedInstance(function23) ? 16384 : 8192;
            i4 = i2 & 32;
            if (i4 == 0) {
                i6 |= 196608;
            } else if ((196608 & i) == 0) {
                z2 = z;
                i6 |= composerImpl.changed(z2) ? 131072 : 65536;
                if ((1572864 & i) == 0) {
                    i6 |= composerImpl.changed(menuItemColors) ? 1048576 : 524288;
                }
                i5 = i6 | 113246208;
                if ((38347923 & i5) == 38347922 || !composerImpl.getSkipping()) {
                    composerImpl.startDefaults();
                    if ((i & 1) != 0 || composerImpl.getDefaultsInvalid()) {
                        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                        if (i7 != 0) {
                            function23 = null;
                        }
                        if (i4 != 0) {
                            z2 = true;
                        }
                        paddingValues2 = MenuDefaults.DropdownMenuItemContentPadding;
                        function24 = function23;
                        z3 = z2;
                        modifier2 = companion;
                        mutableInteractionSourceImpl2 = null;
                    } else {
                        composerImpl.skipToGroupEnd();
                        modifier2 = modifier;
                        paddingValues2 = paddingValues;
                        mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
                        function24 = function23;
                        z3 = z2;
                    }
                    composerImpl.endDefaults();
                    MenuKt.DropdownMenuItemContent(composableLambdaImpl, function0, modifier2, function2, function24, z3, menuItemColors, paddingValues2, mutableInteractionSourceImpl2, composerImpl, i5 & 268435454);
                    modifier3 = modifier2;
                    function25 = function24;
                    z4 = z3;
                    paddingValues3 = paddingValues2;
                    mutableInteractionSourceImpl3 = mutableInteractionSourceImpl2;
                } else {
                    composerImpl.skipToGroupEnd();
                    modifier3 = modifier;
                    paddingValues3 = paddingValues;
                    mutableInteractionSourceImpl3 = mutableInteractionSourceImpl;
                    function25 = function23;
                    z4 = z2;
                }
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.block = new Function2() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenuItem$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                            ComposableLambdaImpl composableLambdaImpl2 = ComposableLambdaImpl.this;
                            MenuItemColors menuItemColors2 = menuItemColors;
                            AndroidMenu_androidKt.DropdownMenuItem(composableLambdaImpl2, function0, modifier3, function2, function25, z4, menuItemColors2, paddingValues3, mutableInteractionSourceImpl3, (ComposerImpl) obj, updateChangedFlags, i2);
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            z2 = z;
            if ((1572864 & i) == 0) {
            }
            i5 = i6 | 113246208;
            if ((38347923 & i5) == 38347922) {
            }
            composerImpl.startDefaults();
            if ((i & 1) != 0) {
            }
            Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
            if (i7 != 0) {
            }
            if (i4 != 0) {
            }
            paddingValues2 = MenuDefaults.DropdownMenuItemContentPadding;
            function24 = function23;
            z3 = z2;
            modifier2 = companion2;
            mutableInteractionSourceImpl2 = null;
            composerImpl.endDefaults();
            MenuKt.DropdownMenuItemContent(composableLambdaImpl, function0, modifier2, function2, function24, z3, menuItemColors, paddingValues2, mutableInteractionSourceImpl2, composerImpl, i5 & 268435454);
            modifier3 = modifier2;
            function25 = function24;
            z4 = z3;
            paddingValues3 = paddingValues2;
            mutableInteractionSourceImpl3 = mutableInteractionSourceImpl2;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        function23 = function22;
        i4 = i2 & 32;
        if (i4 == 0) {
        }
        z2 = z;
        if ((1572864 & i) == 0) {
        }
        i5 = i6 | 113246208;
        if ((38347923 & i5) == 38347922) {
        }
        composerImpl.startDefaults();
        if ((i & 1) != 0) {
        }
        Modifier.Companion companion22 = Modifier.Companion.$$INSTANCE;
        if (i7 != 0) {
        }
        if (i4 != 0) {
        }
        paddingValues2 = MenuDefaults.DropdownMenuItemContentPadding;
        function24 = function23;
        z3 = z2;
        modifier2 = companion22;
        mutableInteractionSourceImpl2 = null;
        composerImpl.endDefaults();
        MenuKt.DropdownMenuItemContent(composableLambdaImpl, function0, modifier2, function2, function24, z3, menuItemColors, paddingValues2, mutableInteractionSourceImpl2, composerImpl, i5 & 268435454);
        modifier3 = modifier2;
        function25 = function24;
        z4 = z3;
        paddingValues3 = paddingValues2;
        mutableInteractionSourceImpl3 = mutableInteractionSourceImpl2;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }
}
