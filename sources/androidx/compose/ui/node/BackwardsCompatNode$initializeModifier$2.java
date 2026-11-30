package androidx.compose.ui.node;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.modifier.ModifierLocalConsumer;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class BackwardsCompatNode$initializeModifier$2 extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ BackwardsCompatNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BackwardsCompatNode$initializeModifier$2(BackwardsCompatNode backwardsCompatNode, int i) {
        super(0);
        this.$r8$classId = i;
        this.this$0 = backwardsCompatNode;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.this$0.updateModifierLocalConsumer();
                break;
            default:
                BackwardsCompatNode backwardsCompatNode = this.this$0;
                Modifier.Element element = backwardsCompatNode.element;
                Intrinsics.checkNotNull(element, "null cannot be cast to non-null type androidx.compose.ui.modifier.ModifierLocalConsumer");
                ((ModifierLocalConsumer) element).onModifierLocalsUpdated(backwardsCompatNode);
                break;
        }
        return Unit.INSTANCE;
    }
}
