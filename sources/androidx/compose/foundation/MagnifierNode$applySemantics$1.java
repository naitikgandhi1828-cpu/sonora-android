package androidx.compose.foundation;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class MagnifierNode$applySemantics$1 extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MagnifierNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MagnifierNode$applySemantics$1(MagnifierNode magnifierNode, int i) {
        super(0);
        this.$r8$classId = i;
        this.this$0 = magnifierNode;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return new Offset(this.this$0.sourceCenterInRoot);
            case 1:
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) this.this$0.layoutCoordinates$delegate.getValue();
                return new Offset(layoutCoordinates != null ? layoutCoordinates.mo422localToRootMKHz9U(0L) : 9205357640488583168L);
            default:
                this.this$0.updateMagnifier();
                return Unit.INSTANCE;
        }
    }
}
