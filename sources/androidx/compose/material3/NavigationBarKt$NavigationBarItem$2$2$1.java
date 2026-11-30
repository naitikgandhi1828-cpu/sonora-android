package androidx.compose.material3;

import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.foundation.text.selection.SelectionMagnifierKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class NavigationBarKt$NavigationBarItem$2$2$1 extends Lambda implements Function0 {
    public final /* synthetic */ State $animationProgress;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ NavigationBarKt$NavigationBarItem$2$2$1(State state, int i) {
        super(0);
        this.$r8$classId = i;
        this.$animationProgress = state;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        State state = this.$animationProgress;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return (Float) state.getValue();
            default:
                AnimationVector2D animationVector2D = SelectionMagnifierKt.UnspecifiedAnimationVector2D;
                return new Offset(((Offset) state.getValue()).packedValue);
        }
    }
}
