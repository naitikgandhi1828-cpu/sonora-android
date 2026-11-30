package androidx.compose.animation;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.TwoWayConverterImpl;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.text.selection.SelectionManager;
import androidx.compose.foundation.text.selection.SelectionRegistrarImpl;
import androidx.compose.foundation.text.selection.SelectionRegistrarKt;
import androidx.compose.material3.MenuKt$DropdownMenuContent$2;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.Recomposer$effectJob$1$1;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class CrossfadeKt$Crossfade$5$1 extends Lambda implements Function2 {
    public final /* synthetic */ Object $animationSpec;
    public final /* synthetic */ ComposableLambdaImpl $content;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $stateForContent;
    public final /* synthetic */ Object $this_Crossfade;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CrossfadeKt$Crossfade$5$1(Object obj, Object obj2, Object obj3, ComposableLambdaImpl composableLambdaImpl, int i) {
        super(2);
        this.$r8$classId = i;
        this.$this_Crossfade = obj;
        this.$animationSpec = obj2;
        this.$stateForContent = obj3;
        this.$content = composableLambdaImpl;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Unit unit = Unit.INSTANCE;
        Object obj3 = this.$animationSpec;
        Object obj4 = this.$stateForContent;
        ComposableLambdaImpl composableLambdaImpl = this.$content;
        Object obj5 = this.$this_Crossfade;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ComposerImpl composerImpl = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl.getSkipping()) {
                    TwoWayConverterImpl twoWayConverterImpl = VectorConvertersKt.FloatToVector;
                    Transition transition = (Transition) obj5;
                    Object currentState = transition.getCurrentState();
                    composerImpl.startReplaceGroup(-438678252);
                    float f = Intrinsics.areEqual(currentState, obj4) ? 1.0f : 0.0f;
                    composerImpl.end(false);
                    Float valueOf = Float.valueOf(f);
                    Object value = transition.targetState$delegate.getValue();
                    composerImpl.startReplaceGroup(-438678252);
                    float f2 = Intrinsics.areEqual(value, obj4) ? 1.0f : 0.0f;
                    composerImpl.end(false);
                    Float valueOf2 = Float.valueOf(f2);
                    transition.getSegment();
                    composerImpl.startReplaceGroup(438406499);
                    composerImpl.end(false);
                    Transition.TransitionAnimationState createTransitionAnimation = TransitionKt.createTransitionAnimation(transition, valueOf, valueOf2, (FiniteAnimationSpec) obj3, composerImpl);
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    boolean changed = composerImpl.changed(createTransitionAnimation);
                    Object rememberedValue = composerImpl.rememberedValue();
                    if (changed || rememberedValue == Composer$Companion.Empty) {
                        rememberedValue = new Recomposer$effectJob$1$1(3, createTransitionAnimation);
                        composerImpl.updateRememberedValue(rememberedValue);
                    }
                    Modifier graphicsLayer = ColorKt.graphicsLayer(companion, (Function1) rememberedValue);
                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                    int i = composerImpl.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, graphicsLayer);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i))) {
                        Scale$$ExternalSyntheticOutline0.m(i, composerImpl, i, composeUiNode$Companion$SetModifier$1);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
                    composableLambdaImpl.invoke(obj4, (Object) composerImpl, (Object) 0);
                    composerImpl.end(true);
                    break;
                } else {
                    composerImpl.skipToGroupEnd();
                    break;
                }
                break;
            default:
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl2.getSkipping()) {
                    AnchoredGroupPath.CompositionLocalProvider(SelectionRegistrarKt.LocalSelectionRegistrar.defaultProvidedValue$runtime_release((SelectionRegistrarImpl) obj5), ThreadMap_jvmKt.rememberComposableLambda(935424596, new MenuKt$DropdownMenuContent$2((Modifier) obj3, (SelectionManager) obj4, composableLambdaImpl, 4), composerImpl2), composerImpl2, 56);
                    break;
                } else {
                    composerImpl2.skipToGroupEnd();
                    break;
                }
        }
        return unit;
    }
}
