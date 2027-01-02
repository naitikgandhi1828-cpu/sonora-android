package androidx.compose.ui.window;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.TargetBasedAnimation;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter;
import androidx.compose.material3.ModalBottomSheetDialogWrapper;
import androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$2$1$1;
import androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$2$1$2;
import androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$2$1$3;
import androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$2$1$4;
import androidx.compose.material3.ModalBottomSheetProperties;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.SheetValue;
import androidx.compose.material3.SwipeToDismissBoxState;
import androidx.compose.material3.SwipeToDismissBoxValue;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class AndroidDialog_androidKt$Dialog$2$1 extends Lambda implements Function0 {
    public final /* synthetic */ Object $dialog;
    public final /* synthetic */ Object $layoutDirection;
    public final /* synthetic */ Object $onDismissRequest;
    public final /* synthetic */ Object $properties;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidDialog_androidKt$Dialog$2$1(SheetState sheetState, ContextScope contextScope, Animatable animatable, Function0 function0) {
        super(0);
        this.$r8$classId = 3;
        this.$dialog = sheetState;
        this.$properties = contextScope;
        this.$layoutDirection = animatable;
        this.$onDismissRequest = function0;
    }

    /* JADX WARN: Type inference failed for: r1v18, types: [java.lang.Object, java.util.Map] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MutableSharedFlow stylusHandwritingTrigger;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((DialogWrapper) this.$dialog).updateParameters((Function0) this.$onDismissRequest, (DialogProperties) this.$properties, (LayoutDirection) this.$layoutDirection);
                return Unit.INSTANCE;
            case 1:
                InfiniteTransition.TransitionAnimationState transitionAnimationState = (InfiniteTransition.TransitionAnimationState) this.$onDismissRequest;
                Number number = transitionAnimationState.initialValue;
                Number number2 = (Number) this.$dialog;
                boolean equals = number2.equals(number);
                Number number3 = (Number) this.$properties;
                if (!equals || !number3.equals(transitionAnimationState.targetValue)) {
                    transitionAnimationState.initialValue = number2;
                    transitionAnimationState.targetValue = number3;
                    transitionAnimationState.animation = new TargetBasedAnimation((InfiniteRepeatableSpec) this.$layoutDirection, transitionAnimationState.typeConverter, number2, number3, null);
                    InfiniteTransition.this.refreshChildNeeded$delegate.setValue(Boolean.TRUE);
                    transitionAnimationState.isFinished = false;
                    transitionAnimationState.startOnTheNextFrame = true;
                }
                return Unit.INSTANCE;
            case 2:
                if (!((LegacyTextFieldState) this.$dialog).getHasFocus()) {
                    ((FocusRequester) this.$onDismissRequest).focus$ui_release();
                }
                int i = ((ImeOptions) this.$properties).keyboardType;
                if (!KeyboardType.m545equalsimpl0(i, 7) && !KeyboardType.m545equalsimpl0(i, 8) && (stylusHandwritingTrigger = ((AndroidLegacyPlatformTextInputServiceAdapter) this.$layoutDirection).getStylusHandwritingTrigger()) != null) {
                    ((SharedFlowImpl) stylusHandwritingTrigger).tryEmit(Unit.INSTANCE);
                }
                return Boolean.TRUE;
            case 3:
                SheetState sheetState = (SheetState) this.$dialog;
                SheetValue sheetValue = (SheetValue) sheetState.anchoredDraggableState.currentValue$delegate.getValue();
                SheetValue sheetValue2 = SheetValue.Expanded;
                ContextScope contextScope = (ContextScope) this.$properties;
                if (sheetValue == sheetValue2) {
                    if (sheetState.anchoredDraggableState.getAnchors().anchors.containsKey(SheetValue.PartiallyExpanded)) {
                        JobKt.launch$default(contextScope, null, null, new ModalBottomSheetKt$ModalBottomSheet$2$1$1((Animatable) this.$layoutDirection, null), 3);
                        JobKt.launch$default(contextScope, null, null, new ModalBottomSheetKt$ModalBottomSheet$2$1$2(sheetState, null), 3);
                        return Unit.INSTANCE;
                    }
                }
                JobKt.launch$default(contextScope, null, null, new ModalBottomSheetKt$ModalBottomSheet$2$1$3(sheetState, null), 3).invokeOnCompletion(new ModalBottomSheetKt$ModalBottomSheet$2$1$4((Function0) this.$onDismissRequest, 0));
                return Unit.INSTANCE;
            case 4:
                ((ModalBottomSheetDialogWrapper) this.$dialog).updateParameters((Function0) this.$onDismissRequest, (ModalBottomSheetProperties) this.$properties, (LayoutDirection) this.$layoutDirection);
                return Unit.INSTANCE;
            default:
                return new SwipeToDismissBoxState((SwipeToDismissBoxValue) this.$dialog, (Density) this.$onDismissRequest, (Function1) this.$properties, (Function1) this.$layoutDirection);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AndroidDialog_androidKt$Dialog$2$1(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        super(0);
        this.$r8$classId = i;
        this.$dialog = obj;
        this.$onDismissRequest = obj2;
        this.$properties = obj3;
        this.$layoutDirection = obj4;
    }
}
