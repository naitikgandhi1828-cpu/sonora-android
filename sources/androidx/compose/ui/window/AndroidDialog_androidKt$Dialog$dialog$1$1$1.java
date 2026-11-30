package androidx.compose.ui.window;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.material3.MenuKt;
import androidx.compose.material3.SurfaceKt$Surface$1;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.window.AndroidPopup_androidKt$Popup$5$1;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public final class AndroidDialog_androidKt$Dialog$dialog$1$1$1 extends Lambda implements Function2 {
    public final /* synthetic */ MutableState $currentContent$delegate;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AndroidDialog_androidKt$Dialog$dialog$1$1$1(MutableState mutableState, int i) {
        super(2);
        this.$r8$classId = i;
        this.$currentContent$delegate = mutableState;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x010a  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj, Object obj2) {
        float min;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        Unit unit = Unit.INSTANCE;
        MutableState mutableState = this.$currentContent$delegate;
        int i = 3;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ComposerImpl composerImpl = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl.getSkipping()) {
                    MathKt.access$DialogLayout(SemanticsModifierKt.semantics(companion, false, AndroidPopup_androidKt$Popup$5$1.AnonymousClass1.INSTANCE$1), ThreadMap_jvmKt.rememberComposableLambda(-533674951, new AndroidDialog_androidKt$Dialog$dialog$1$1$1(mutableState, i), composerImpl), composerImpl, 48);
                    break;
                } else {
                    composerImpl.skipToGroupEnd();
                    break;
                }
                break;
            case 1:
                IntRect intRect = (IntRect) obj;
                IntRect intRect2 = (IntRect) obj2;
                float f = MenuKt.MenuVerticalMargin;
                int i2 = intRect2.left;
                float f2 = 1.0f;
                if (i2 < intRect.right) {
                    int i3 = intRect2.right;
                    if (i3 <= intRect.left) {
                        min = 1.0f;
                    } else if (i3 - i2 != 0) {
                        min = (((Math.min(intRect.right, i3) + Math.max(r6, i2)) / 2) - i2) / (i3 - intRect2.left);
                    }
                    if (intRect2.top < intRect.bottom) {
                        if (intRect2.bottom > intRect.top) {
                            if (intRect2.getHeight() != 0) {
                                f2 = (((Math.min(r6, r7) + Math.max(r9, r0)) / 2) - r0) / intRect2.getHeight();
                            }
                        }
                        mutableState.setValue(new TransformOrigin(ColorKt.TransformOrigin(min, f2)));
                        break;
                    }
                    f2 = 0.0f;
                    mutableState.setValue(new TransformOrigin(ColorKt.TransformOrigin(min, f2)));
                }
                min = 0.0f;
                if (intRect2.top < intRect.bottom) {
                }
                f2 = 0.0f;
                mutableState.setValue(new TransformOrigin(ColorKt.TransformOrigin(min, f2)));
            case 2:
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl2.getSkipping()) {
                    Modifier semantics = SemanticsModifierKt.semantics(companion, false, SurfaceKt$Surface$1.AnonymousClass2.INSTANCE$4);
                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                    int i4 = composerImpl2.compoundKeyHash;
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
                    if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i4))) {
                        Scale$$ExternalSyntheticOutline0.m(i4, composerImpl2, i4, composeUiNode$Companion$SetModifier$1);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier, ComposeUiNode.Companion.SetModifier);
                    ((Function2) mutableState.getValue()).invoke(composerImpl2, 0);
                    composerImpl2.end(true);
                    break;
                } else {
                    composerImpl2.skipToGroupEnd();
                    break;
                }
                break;
            case 3:
                ComposerImpl composerImpl3 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl3.getSkipping()) {
                    ((Function2) mutableState.getValue()).invoke(composerImpl3, 0);
                    break;
                } else {
                    composerImpl3.skipToGroupEnd();
                    break;
                }
            default:
                ComposerImpl composerImpl4 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl4.getSkipping()) {
                    DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = AndroidPopup_androidKt.LocalPopupTestTag;
                    ((Function2) mutableState.getValue()).invoke(composerImpl4, 0);
                    break;
                } else {
                    composerImpl4.skipToGroupEnd();
                    break;
                }
        }
        return unit;
    }
}
