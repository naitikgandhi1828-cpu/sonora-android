package androidx.compose.material3;

import androidx.compose.animation.EnterTransitionImpl;
import androidx.compose.animation.ExitTransitionImpl;
import androidx.compose.animation.Scale;
import androidx.compose.foundation.contextmenu.ContextMenuColors;
import androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.state.ToggleableState;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class SliderKt$SliderImpl$3 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ boolean $enabled;
    public final /* synthetic */ Object $interactionSource;
    public final /* synthetic */ Object $modifier;
    public final /* synthetic */ int $r8$classId = 4;
    public final /* synthetic */ Object $state;
    public final /* synthetic */ Object $thumb;
    public final /* synthetic */ Object $track;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliderKt$SliderImpl$3(ComposableLambdaImpl composableLambdaImpl, ComposableLambdaImpl composableLambdaImpl2, ComposableLambdaImpl composableLambdaImpl3, ComposableLambdaImpl composableLambdaImpl4, boolean z, Function0 function0, int i) {
        super(2);
        this.$modifier = composableLambdaImpl;
        this.$state = composableLambdaImpl2;
        this.$interactionSource = composableLambdaImpl3;
        this.$thumb = composableLambdaImpl4;
        this.$enabled = z;
        this.$track = function0;
        this.$$changed = i;
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Number) obj2).intValue();
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                Function3 function3 = (Function3) this.$thumb;
                Function3 function32 = (Function3) this.$track;
                SliderKt.SliderImpl((Modifier) this.$modifier, (SliderState) this.$state, this.$enabled, (MutableInteractionSourceImpl) this.$interactionSource, function3, function32, (ComposerImpl) obj, updateChangedFlags);
                break;
            case 1:
                ((Number) obj2).intValue();
                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) this.$track;
                EnterTransitionImpl enterTransitionImpl = (EnterTransitionImpl) this.$state;
                ExitTransitionImpl exitTransitionImpl = (ExitTransitionImpl) this.$interactionSource;
                Scale.AnimatedVisibility(this.$enabled, (Modifier) this.$modifier, enterTransitionImpl, exitTransitionImpl, (String) this.$thumb, composableLambdaImpl, (ComposerImpl) obj, updateChangedFlags2);
                break;
            case 2:
                ((Number) obj2).intValue();
                int updateChangedFlags3 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                ?? r5 = (Lambda) this.$track;
                ContextMenuColors contextMenuColors = (ContextMenuColors) this.$interactionSource;
                Modifier modifier = (Modifier) this.$modifier;
                ContextMenuUi_androidKt.ContextMenuItem((String) this.$state, this.$enabled, contextMenuColors, modifier, (Function3) this.$thumb, r5, (ComposerImpl) obj, updateChangedFlags3);
                break;
            case 3:
                ((Number) obj2).intValue();
                int updateChangedFlags4 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                ToggleableState toggleableState = (ToggleableState) this.$state;
                Modifier modifier2 = (Modifier) this.$modifier;
                boolean z = this.$enabled;
                CheckboxKt.TriStateCheckbox(toggleableState, (Function0) this.$thumb, modifier2, z, (CheckboxColors) this.$track, (MutableInteractionSourceImpl) this.$interactionSource, (ComposerImpl) obj, updateChangedFlags4);
                break;
            default:
                ((Number) obj2).intValue();
                NavigationBarKt.NavigationBarItemLayout((ComposableLambdaImpl) this.$modifier, (ComposableLambdaImpl) this.$state, (ComposableLambdaImpl) this.$interactionSource, (ComposableLambdaImpl) this.$thumb, this.$enabled, (Function0) this.$track, (ComposerImpl) obj, AnchoredGroupPath.updateChangedFlags(this.$$changed | 1));
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliderKt$SliderImpl$3(Modifier modifier, SliderState sliderState, boolean z, MutableInteractionSourceImpl mutableInteractionSourceImpl, Function3 function3, Function3 function32, int i) {
        super(2);
        this.$modifier = modifier;
        this.$state = sliderState;
        this.$enabled = z;
        this.$interactionSource = mutableInteractionSourceImpl;
        this.$thumb = function3;
        this.$track = function32;
        this.$$changed = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliderKt$SliderImpl$3(ToggleableState toggleableState, Function0 function0, Modifier modifier, boolean z, CheckboxColors checkboxColors, MutableInteractionSourceImpl mutableInteractionSourceImpl, int i) {
        super(2);
        this.$state = toggleableState;
        this.$thumb = function0;
        this.$modifier = modifier;
        this.$enabled = z;
        this.$track = checkboxColors;
        this.$interactionSource = mutableInteractionSourceImpl;
        this.$$changed = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SliderKt$SliderImpl$3(String str, boolean z, ContextMenuColors contextMenuColors, Modifier modifier, Function3 function3, Function0 function0, int i) {
        super(2);
        this.$state = str;
        this.$enabled = z;
        this.$interactionSource = contextMenuColors;
        this.$modifier = modifier;
        this.$thumb = function3;
        this.$track = (Lambda) function0;
        this.$$changed = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliderKt$SliderImpl$3(boolean z, Modifier modifier, EnterTransitionImpl enterTransitionImpl, ExitTransitionImpl exitTransitionImpl, String str, ComposableLambdaImpl composableLambdaImpl, int i) {
        super(2);
        this.$enabled = z;
        this.$modifier = modifier;
        this.$state = enterTransitionImpl;
        this.$interactionSource = exitTransitionImpl;
        this.$thumb = str;
        this.$track = composableLambdaImpl;
        this.$$changed = i;
    }
}
