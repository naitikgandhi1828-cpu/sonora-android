package androidx.compose.ui.text.platform;

import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.ShaderBrush;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.node.LookaheadDelegate;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class AndroidTextPaint$setBrush$1 extends Lambda implements Function0 {
    public final /* synthetic */ Object $brush;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ long $size;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AndroidTextPaint$setBrush$1(int i, long j, Object obj) {
        super(0);
        this.$r8$classId = i;
        this.$brush = obj;
        this.$size = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return ((ShaderBrush) ((Brush) this.$brush)).mo310createShaderuvyYCjk(this.$size);
            default:
                LookaheadDelegate lookaheadDelegate = ((LayoutNodeLayoutDelegate) this.$brush).getOuterCoordinator().getLookaheadDelegate();
                Intrinsics.checkNotNull(lookaheadDelegate);
                lookaheadDelegate.mo415measureBRTryo0(this.$size);
                return Unit.INSTANCE;
        }
    }
}
