package androidx.compose.foundation.text;

import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.material3.AppBarKt$settleAppBar$2;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Recomposer$performRecompose$1$1;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.KeyboardCapitalization;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation$Companion;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.tracing.Trace;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* loaded from: classes.dex */
public abstract class BasicTextFieldKt {
    static {
        float f = 40;
        Trace.m640DpSizeYgX7TsA(f, f);
    }

    public static final void BasicTextField(String str, Function1 function1, Modifier modifier, boolean z, boolean z2, TextStyle textStyle, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, boolean z3, int i, int i2, ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0 viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0, Function1 function12, MutableInteractionSourceImpl mutableInteractionSourceImpl, Brush brush, Function3 function3, ComposerImpl composerImpl, int i3, int i4) {
        int i5;
        int i6;
        ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0 viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda02;
        Function1 function13;
        boolean z4;
        MutableInteractionSourceImpl mutableInteractionSourceImpl2;
        boolean z5;
        ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0 viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda03;
        Function1 function14;
        MutableInteractionSourceImpl mutableInteractionSourceImpl3;
        composerImpl.startRestartGroup(945255183);
        if ((i3 & 6) == 0) {
            i5 = (composerImpl.changed(str) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= composerImpl.changedInstance(function1) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= composerImpl.changed(modifier) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= composerImpl.changed(z) ? 2048 : 1024;
        }
        int i7 = i5 | 24576;
        if ((i3 & 196608) == 0) {
            i7 |= composerImpl.changed(textStyle) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i7 |= composerImpl.changed(keyboardOptions) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i7 |= composerImpl.changed(keyboardActions) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i7 |= composerImpl.changed(z3) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i7 |= composerImpl.changed(i) ? 536870912 : 268435456;
        }
        if ((i4 & 6) == 0) {
            i6 = (composerImpl.changed(i2) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        int i8 = i6 | 3504;
        if ((i4 & 24576) == 0) {
            i8 |= composerImpl.changed(brush) ? 16384 : 8192;
        }
        if ((i4 & 196608) == 0) {
            i8 |= composerImpl.changedInstance(function3) ? 131072 : 65536;
        }
        int i9 = i8;
        if ((306783379 & i7) == 306783378 && (i9 & 74899) == 74898 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            z5 = z2;
            viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda03 = viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
            function14 = function12;
            mutableInteractionSourceImpl3 = mutableInteractionSourceImpl;
        } else {
            composerImpl.startDefaults();
            if ((i3 & 1) == 0 || composerImpl.getDefaultsInvalid()) {
                viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda02 = VisualTransformation$Companion.None;
                function13 = TextFieldKeyInput$process$2$3.INSTANCE$1;
                z4 = false;
                mutableInteractionSourceImpl2 = null;
            } else {
                composerImpl.skipToGroupEnd();
                z4 = z2;
                viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda02 = viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
                function13 = function12;
                mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
            }
            composerImpl.endDefaults();
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
            if (rememberedValue == obj) {
                rememberedValue = AnchoredGroupPath.mutableStateOf(new TextFieldValue(6, 0L, str), neverEqualPolicy);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            MutableState mutableState = (MutableState) rememberedValue;
            TextFieldValue textFieldValue = (TextFieldValue) mutableState.getValue();
            TextFieldValue textFieldValue2 = new TextFieldValue(new AnnotatedString(str, null, 6), textFieldValue.selection, textFieldValue.composition);
            boolean changed = composerImpl.changed(textFieldValue2);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changed || rememberedValue2 == obj) {
                rememberedValue2 = new Recomposer$performRecompose$1$1(textFieldValue2, 5, mutableState);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            AnchoredGroupPath.SideEffect((Function0) rememberedValue2, composerImpl);
            boolean z6 = (i7 & 14) == 4;
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (z6 || rememberedValue3 == obj) {
                rememberedValue3 = AnchoredGroupPath.mutableStateOf(str, neverEqualPolicy);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            Object obj2 = (MutableState) rememberedValue3;
            keyboardOptions.getClass();
            int i10 = keyboardOptions.capitalization;
            KeyboardCapitalization keyboardCapitalization = new KeyboardCapitalization(i10);
            if (KeyboardCapitalization.m543equalsimpl0(i10, -1)) {
                keyboardCapitalization = null;
            }
            int i11 = keyboardCapitalization != null ? keyboardCapitalization.value : 0;
            Boolean bool = keyboardOptions.autoCorrectEnabled;
            boolean booleanValue = bool != null ? bool.booleanValue() : true;
            int i12 = keyboardOptions.keyboardType;
            KeyboardType keyboardType = new KeyboardType(i12);
            if (KeyboardType.m545equalsimpl0(i12, 0)) {
                keyboardType = null;
            }
            int i13 = keyboardType != null ? keyboardType.value : 1;
            int i14 = keyboardOptions.imeAction;
            ImeAction imeAction = new ImeAction(i14);
            if (ImeAction.m541equalsimpl0(i14, -1)) {
                imeAction = null;
            }
            int i15 = imeAction != null ? imeAction.value : 1;
            LocaleList localeList = keyboardOptions.hintLocales;
            if (localeList == null) {
                localeList = LocaleList.Empty;
            }
            ImeOptions imeOptions = new ImeOptions(z3, i11, booleanValue, i13, i15, localeList);
            boolean z7 = !z3;
            int i16 = z3 ? 1 : i2;
            int i17 = z3 ? 1 : i;
            boolean changed2 = composerImpl.changed(obj2) | ((i7 & 112) == 32);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (changed2 || rememberedValue4 == obj) {
                rememberedValue4 = new AppBarKt$settleAppBar$2(function1, mutableState, obj2, 10);
                composerImpl.updateRememberedValue(rememberedValue4);
            }
            int i18 = i9 << 9;
            BasicTextKt.CoreTextField(textFieldValue2, (Function1) rememberedValue4, modifier, textStyle, viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda02, function13, mutableInteractionSourceImpl2, brush, z7, i17, i16, imeOptions, keyboardActions, z, z4, function3, composerImpl, (i7 & 896) | ((i7 >> 6) & 7168) | (i18 & 57344) | (i18 & 458752) | (3670016 & i18) | (i18 & 29360128), (i7 & 57344) | ((i7 >> 15) & 896) | (i7 & 7168) | (i9 & 458752));
            z5 = z4;
            viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda03 = viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda02;
            function14 = function13;
            mutableInteractionSourceImpl3 = mutableInteractionSourceImpl2;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new CoreTextFieldKt$CoreTextField$6(str, function1, modifier, z, z5, textStyle, keyboardOptions, keyboardActions, z3, i, i2, viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda03, function14, mutableInteractionSourceImpl3, brush, function3, i3, i4);
        }
    }
}
