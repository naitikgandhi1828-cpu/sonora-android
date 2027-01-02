package androidx.compose.animation;

import androidx.compose.foundation.contextmenu.ContextMenuState;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Modifier;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public final class AnimatedVisibilityKt$AnimatedVisibility$2 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $$default;
    public final /* synthetic */ ComposableLambdaImpl $content;
    public final /* synthetic */ Object $enter;
    public final /* synthetic */ Object $exit;
    public final /* synthetic */ Serializable $label;
    public final /* synthetic */ Modifier $modifier;
    public final /* synthetic */ int $r8$classId = 1;
    public final /* synthetic */ boolean $visible;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AnimatedVisibilityKt$AnimatedVisibility$2(ContextMenuState contextMenuState, Function0 function0, Function1 function1, Modifier modifier, boolean z, ComposableLambdaImpl composableLambdaImpl, int i, int i2) {
        super(2);
        this.$enter = contextMenuState;
        this.$exit = function0;
        this.$label = (Lambda) function1;
        this.$modifier = modifier;
        this.$visible = z;
        this.$content = composableLambdaImpl;
        this.$$changed = i;
        this.$$default = i2;
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Number) obj2).intValue();
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                ComposableLambdaImpl composableLambdaImpl = this.$content;
                ExitTransitionImpl exitTransitionImpl = (ExitTransitionImpl) this.$exit;
                Scale.AnimatedVisibility(this.$visible, this.$modifier, (EnterTransitionImpl) this.$enter, exitTransitionImpl, (String) this.$label, composableLambdaImpl, (ComposerImpl) obj, updateChangedFlags, this.$$default);
                break;
            default:
                ((Number) obj2).intValue();
                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                ComposableLambdaImpl composableLambdaImpl2 = this.$content;
                ?? r3 = (Lambda) this.$label;
                Modifier modifier = this.$modifier;
                MathKt.ContextMenuArea((ContextMenuState) this.$enter, (Function0) this.$exit, r3, modifier, this.$visible, composableLambdaImpl2, (ComposerImpl) obj, updateChangedFlags2, this.$$default);
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedVisibilityKt$AnimatedVisibility$2(boolean z, Modifier modifier, EnterTransitionImpl enterTransitionImpl, ExitTransitionImpl exitTransitionImpl, String str, ComposableLambdaImpl composableLambdaImpl, int i, int i2) {
        super(2);
        this.$visible = z;
        this.$modifier = modifier;
        this.$enter = enterTransitionImpl;
        this.$exit = exitTransitionImpl;
        this.$label = str;
        this.$content = composableLambdaImpl;
        this.$$changed = i;
        this.$$default = i2;
    }
}
