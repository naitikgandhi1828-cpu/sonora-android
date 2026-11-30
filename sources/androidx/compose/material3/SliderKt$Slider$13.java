package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.material3.pulltorefresh.PullToRefreshKt;
import androidx.compose.material3.pulltorefresh.PullToRefreshState;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class SliderKt$Slider$13 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ Object $colors;
    public final /* synthetic */ boolean $enabled;
    public final /* synthetic */ Object $interactionSource;
    public final /* synthetic */ Modifier $modifier;
    public final /* synthetic */ int $r8$classId = 0;
    public final /* synthetic */ Object $state;
    public final /* synthetic */ Function3 $thumb;
    public final /* synthetic */ Function3 $track;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliderKt$Slider$13(SliderState sliderState, Modifier modifier, boolean z, SliderColors sliderColors, MutableInteractionSourceImpl mutableInteractionSourceImpl, Function3 function3, Function3 function32, int i) {
        super(2);
        this.$state = sliderState;
        this.$modifier = modifier;
        this.$enabled = z;
        this.$colors = sliderColors;
        this.$interactionSource = mutableInteractionSourceImpl;
        this.$thumb = function3;
        this.$track = function32;
        this.$$changed = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Number) obj2).intValue();
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                SliderState sliderState = (SliderState) this.$state;
                SliderColors sliderColors = (SliderColors) this.$colors;
                MutableInteractionSourceImpl mutableInteractionSourceImpl = (MutableInteractionSourceImpl) this.$interactionSource;
                SliderKt.Slider(sliderState, this.$modifier, this.$enabled, sliderColors, mutableInteractionSourceImpl, this.$thumb, this.$track, (ComposerImpl) obj, updateChangedFlags);
                break;
            default:
                ((Number) obj2).intValue();
                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) this.$track;
                PullToRefreshState pullToRefreshState = (PullToRefreshState) this.$colors;
                Alignment alignment = (Alignment) this.$interactionSource;
                PullToRefreshKt.PullToRefreshBox(this.$enabled, (Function0) this.$state, this.$modifier, pullToRefreshState, alignment, this.$thumb, composableLambdaImpl, (ComposerImpl) obj, updateChangedFlags2);
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliderKt$Slider$13(boolean z, Function0 function0, Modifier modifier, PullToRefreshState pullToRefreshState, Alignment alignment, Function3 function3, ComposableLambdaImpl composableLambdaImpl, int i) {
        super(2);
        this.$enabled = z;
        this.$state = function0;
        this.$modifier = modifier;
        this.$colors = pullToRefreshState;
        this.$interactionSource = alignment;
        this.$thumb = function3;
        this.$track = composableLambdaImpl;
        this.$$changed = i;
    }
}
