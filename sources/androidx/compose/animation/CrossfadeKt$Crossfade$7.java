package androidx.compose.animation;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.foundation.contextmenu.ContextMenuColors;
import androidx.compose.foundation.contextmenu.ContextMenuPopupPositionProvider;
import androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Modifier;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class CrossfadeKt$Crossfade$7 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ Object $animationSpec;
    public final /* synthetic */ Function $content;
    public final /* synthetic */ Object $contentKey;
    public final /* synthetic */ Modifier $modifier;
    public final /* synthetic */ int $r8$classId = 0;
    public final /* synthetic */ Object $this_Crossfade;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CrossfadeKt$Crossfade$7(Transition transition, Modifier modifier, FiniteAnimationSpec finiteAnimationSpec, Function1 function1, ComposableLambdaImpl composableLambdaImpl, int i) {
        super(2);
        this.$this_Crossfade = transition;
        this.$modifier = modifier;
        this.$animationSpec = finiteAnimationSpec;
        this.$contentKey = function1;
        this.$content = composableLambdaImpl;
        this.$$changed = i;
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Number) obj2).intValue();
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) this.$content;
                Scale.Crossfade((Transition) this.$this_Crossfade, this.$modifier, (FiniteAnimationSpec) this.$animationSpec, (Function1) this.$contentKey, composableLambdaImpl, (ComposerImpl) obj, updateChangedFlags);
                break;
            default:
                ((Number) obj2).intValue();
                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.$$changed | 1);
                ?? r5 = (Lambda) this.$content;
                Function0 function0 = (Function0) this.$animationSpec;
                Modifier modifier = this.$modifier;
                ContextMenuUi_androidKt.ContextMenuPopup((ContextMenuPopupPositionProvider) this.$this_Crossfade, function0, modifier, (ContextMenuColors) this.$contentKey, r5, (ComposerImpl) obj, updateChangedFlags2);
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CrossfadeKt$Crossfade$7(ContextMenuPopupPositionProvider contextMenuPopupPositionProvider, Function0 function0, Modifier modifier, ContextMenuColors contextMenuColors, Function1 function1, int i) {
        super(2);
        this.$this_Crossfade = contextMenuPopupPositionProvider;
        this.$animationSpec = function0;
        this.$modifier = modifier;
        this.$contentKey = contextMenuColors;
        this.$content = (Lambda) function1;
        this.$$changed = i;
    }
}
