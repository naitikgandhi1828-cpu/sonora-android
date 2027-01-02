package androidx.compose.ui.window;

import android.graphics.Paint;
import androidx.activity.ComponentActivity$activityResultRegistry$1;
import androidx.activity.compose.ActivityResultLauncherHolder;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.LegacyTextFieldState$onValueChange$1;
import androidx.compose.foundation.text.TextFieldCursorKt;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter;
import androidx.compose.foundation.text.input.internal.CursorAnimationState;
import androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNode;
import androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest;
import androidx.compose.material3.AppBarKt$settleAppBar$2;
import androidx.compose.material3.FabPlacement;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda0;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPathEffect;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.Snake;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.media3.extractor.ts.TsUtil;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import okhttp3.Dispatcher;

/* loaded from: classes.dex */
public final class AndroidPopup_androidKt$Popup$2$1 extends Lambda implements Function1 {
    public final /* synthetic */ Object $layoutDirection;
    public final /* synthetic */ Object $onDismissRequest;
    public final /* synthetic */ Object $popupLayout;
    public final /* synthetic */ Object $properties;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $testTag;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidPopup_androidKt$Popup$2$1(ActivityResultLauncherHolder activityResultLauncherHolder, ComponentActivity$activityResultRegistry$1 componentActivity$activityResultRegistry$1, String str, FragmentManager$FragmentIntentSenderContract fragmentManager$FragmentIntentSenderContract, MutableState mutableState) {
        super(1);
        this.$r8$classId = 1;
        this.$popupLayout = activityResultLauncherHolder;
        this.$onDismissRequest = componentActivity$activityResultRegistry$1;
        this.$testTag = str;
        this.$properties = fragmentManager$FragmentIntentSenderContract;
        this.$layoutDirection = mutableState;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit unit = Unit.INSTANCE;
        int i = 1;
        Object obj2 = this.$layoutDirection;
        Object obj3 = this.$testTag;
        Object obj4 = this.$properties;
        Object obj5 = this.$popupLayout;
        Object obj6 = this.$onDismissRequest;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                PopupLayout popupLayout = (PopupLayout) obj5;
                popupLayout.windowManager.addView(popupLayout, popupLayout.params);
                popupLayout.updateParameters((Function0) obj6, (PopupProperties) obj4, (String) obj3, (LayoutDirection) obj2);
                break;
            case 1:
                ActivityResultLauncherHolder activityResultLauncherHolder = (ActivityResultLauncherHolder) obj5;
                activityResultLauncherHolder.launcher = ((ComponentActivity$activityResultRegistry$1) obj6).register((String) obj3, (FragmentManager$FragmentIntentSenderContract) obj4, new Snapshot$Companion$$ExternalSyntheticLambda0(i, (MutableState) obj2));
                break;
            case 2:
                LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) obj;
                layoutNodeDrawScope.drawContent();
                float floatValue = ((CursorAnimationState) obj5).cursorAlpha$delegate.getFloatValue();
                if (floatValue != 0.0f) {
                    int i2 = TextRange.$r8$clinit;
                    int i3 = (int) (((TextFieldValue) obj4).selection >> 32);
                    ((FabPlacement) obj6).originalToTransformed(i3);
                    TextLayoutResultProxy layoutResult = ((LegacyTextFieldState) obj3).getLayoutResult();
                    Rect cursorRect = layoutResult != null ? layoutResult.value.getCursorRect(i3) : new Rect(0.0f, 0.0f, 0.0f, 0.0f);
                    float mo59toPx0680j_4 = layoutNodeDrawScope.mo59toPx0680j_4(TextFieldCursorKt.DefaultCursorThickness);
                    float f = mo59toPx0680j_4 / 2;
                    float f2 = cursorRect.left + f;
                    CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
                    float coerceAtLeast = Collections.coerceAtLeast(Collections.coerceAtMost(f2, Size.m294getWidthimpl(canvasDrawScope.mo391getSizeNHjbRc()) - f), f);
                    long Offset = TsUtil.Offset(coerceAtLeast, cursorRect.top);
                    long Offset2 = TsUtil.Offset(coerceAtLeast, cursorRect.bottom);
                    Canvas canvas = canvasDrawScope.drawParams.canvas;
                    Dispatcher dispatcher = canvasDrawScope.strokePaint;
                    if (dispatcher == null) {
                        dispatcher = ColorKt.Paint();
                        dispatcher.m755setStylek9PVt8s(1);
                        canvasDrawScope.strokePaint = dispatcher;
                    }
                    Dispatcher dispatcher2 = dispatcher;
                    Brush brush = (Brush) obj2;
                    if (brush != null) {
                        brush.mo309applyToPq9zytI(floatValue, canvasDrawScope.mo391getSizeNHjbRc(), dispatcher2);
                    } else if (((Paint) dispatcher2.executorServiceOrNull).getAlpha() / 255.0f != floatValue) {
                        dispatcher2.setAlpha(floatValue);
                    }
                    if (!Intrinsics.areEqual((BlendModeColorFilter) dispatcher2.runningAsyncCalls, (Object) null)) {
                        dispatcher2.setColorFilter(null);
                    }
                    if (!ColorKt.m324equalsimpl0(dispatcher2.maxRequestsPerHost, 3)) {
                        dispatcher2.m750setBlendModes9anfk8(3);
                    }
                    Paint paint = (Paint) dispatcher2.executorServiceOrNull;
                    if (paint.getStrokeWidth() != mo59toPx0680j_4) {
                        dispatcher2.setStrokeWidth(mo59toPx0680j_4);
                    }
                    if (paint.getStrokeMiter() != 4.0f) {
                        ((Paint) dispatcher2.executorServiceOrNull).setStrokeMiter(4.0f);
                    }
                    if (!ColorKt.m327equalsimpl0$3(dispatcher2.m748getStrokeCapKaPHkGw(), 0)) {
                        dispatcher2.m753setStrokeCapBeK7IIE(0);
                    }
                    if (!ColorKt.m328equalsimpl0$4(dispatcher2.m749getStrokeJoinLxFBmk8(), 0)) {
                        dispatcher2.m754setStrokeJoinWw9F2mQ(0);
                    }
                    if (!Intrinsics.areEqual((AndroidPathEffect) dispatcher2.runningSyncCalls, (Object) null)) {
                        dispatcher2.setPathEffect(null);
                    }
                    if (!ColorKt.m326equalsimpl0$2(paint.isFilterBitmap() ? 1 : 0, 1)) {
                        dispatcher2.m752setFilterQualityvDHp3xo(1);
                    }
                    canvas.mo303drawLineWko1d7g(Offset, Offset2, dispatcher2);
                    break;
                }
                break;
            default:
                LegacyTextInputMethodRequest legacyTextInputMethodRequest = (LegacyTextInputMethodRequest) obj;
                LegacyAdaptingPlatformTextInputModifierNode legacyAdaptingPlatformTextInputModifierNode = ((AndroidLegacyPlatformTextInputServiceAdapter) obj6).textInputModifierNode;
                legacyTextInputMethodRequest.state = (TextFieldValue) obj5;
                legacyTextInputMethodRequest.imeOptions = (ImeOptions) obj4;
                legacyTextInputMethodRequest.onEditCommand = (AppBarKt$settleAppBar$2) obj3;
                legacyTextInputMethodRequest.onImeActionPerformed = (LegacyTextFieldState$onValueChange$1) obj2;
                legacyTextInputMethodRequest.legacyTextFieldState = legacyAdaptingPlatformTextInputModifierNode != null ? legacyAdaptingPlatformTextInputModifierNode.legacyTextFieldState : null;
                legacyTextInputMethodRequest.textFieldSelectionManager = legacyAdaptingPlatformTextInputModifierNode != null ? legacyAdaptingPlatformTextInputModifierNode.textFieldSelectionManager : null;
                legacyTextInputMethodRequest.viewConfiguration = legacyAdaptingPlatformTextInputModifierNode != null ? (ViewConfiguration) Snake.currentValueOf(legacyAdaptingPlatformTextInputModifierNode, CompositionLocalsKt.LocalViewConfiguration) : null;
                break;
        }
        return unit;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AndroidPopup_androidKt$Popup$2$1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        super(1);
        this.$r8$classId = i;
        this.$popupLayout = obj;
        this.$onDismissRequest = obj2;
        this.$properties = obj3;
        this.$testTag = obj4;
        this.$layoutDirection = obj5;
    }
}
