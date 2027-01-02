package androidx.compose.ui.node;

import androidx.compose.ui.Modifier;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class NodeCoordinator$hitNear$1 extends Lambda implements Function0 {
    public final /* synthetic */ float $distanceFromEdge;
    public final /* synthetic */ HitTestResult $hitTestResult;
    public final /* synthetic */ NodeCoordinator$Companion$SemanticsSource$1 $hitTestSource;
    public final /* synthetic */ boolean $isInLayer;
    public final /* synthetic */ boolean $isTouchEvent;
    public final /* synthetic */ long $pointerPosition;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Modifier.Node $this_hitNear;
    public final /* synthetic */ NodeCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ NodeCoordinator$hitNear$1(NodeCoordinator nodeCoordinator, Modifier.Node node, NodeCoordinator$Companion$SemanticsSource$1 nodeCoordinator$Companion$SemanticsSource$1, long j, HitTestResult hitTestResult, boolean z, boolean z2, float f, int i) {
        super(0);
        this.$r8$classId = i;
        this.this$0 = nodeCoordinator;
        this.$this_hitNear = node;
        this.$hitTestSource = nodeCoordinator$Companion$SemanticsSource$1;
        this.$pointerPosition = j;
        this.$hitTestResult = hitTestResult;
        this.$isTouchEvent = z;
        this.$isInLayer = z2;
        this.$distanceFromEdge = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Modifier.Node m480access$nextUntilhw7D004 = Snake.m480access$nextUntilhw7D004(this.$this_hitNear, this.$hitTestSource.m472entityTypeOLwlOKw());
                boolean z = this.$isInLayer;
                NodeCoordinator nodeCoordinator = this.this$0;
                NodeCoordinator$Companion$SemanticsSource$1 nodeCoordinator$Companion$SemanticsSource$1 = this.$hitTestSource;
                long j = this.$pointerPosition;
                HitTestResult hitTestResult = this.$hitTestResult;
                boolean z2 = this.$isTouchEvent;
                if (m480access$nextUntilhw7D004 == null) {
                    nodeCoordinator.mo439hitTestChildYqVAtuI(nodeCoordinator$Companion$SemanticsSource$1, j, hitTestResult, z2, z);
                } else {
                    nodeCoordinator.getClass();
                    float f = this.$distanceFromEdge;
                    hitTestResult.hitInMinimumTouchTarget(m480access$nextUntilhw7D004, f, z, new NodeCoordinator$hitNear$1(nodeCoordinator, m480access$nextUntilhw7D004, nodeCoordinator$Companion$SemanticsSource$1, j, hitTestResult, z2, z, f, 0));
                }
                break;
            default:
                this.this$0.m468speculativeHitJHbHoSQ(Snake.m480access$nextUntilhw7D004(this.$this_hitNear, this.$hitTestSource.m472entityTypeOLwlOKw()), this.$hitTestSource, this.$pointerPosition, this.$hitTestResult, this.$isTouchEvent, this.$isInLayer, this.$distanceFromEdge);
                break;
        }
        return Unit.INSTANCE;
    }
}
