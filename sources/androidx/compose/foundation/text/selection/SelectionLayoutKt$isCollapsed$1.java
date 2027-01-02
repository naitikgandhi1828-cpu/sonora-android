package androidx.compose.foundation.text.selection;

import androidx.compose.ui.draganddrop.DragAndDropNode;
import androidx.compose.ui.input.pointer.PointerHoverIconModifierNode;
import androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$BooleanRef;

/* loaded from: classes.dex */
public final class SelectionLayoutKt$isCollapsed$1 extends Lambda implements Function1 {
    public final /* synthetic */ Ref$BooleanRef $allTextsEmpty;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionLayoutKt$isCollapsed$1(ViewModelProvider viewModelProvider, DragAndDropNode dragAndDropNode, Ref$BooleanRef ref$BooleanRef) {
        super(1);
        this.$r8$classId = 1;
        this.$allTextsEmpty = ref$BooleanRef;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                if (((SelectableInfo) obj).textLayoutResult.layoutInput.text.text.length() > 0) {
                    this.$allTextsEmpty.element = false;
                }
                break;
            case 1:
                if (!((DragAndDropNode) obj).isAttached) {
                    break;
                } else {
                    Ref$BooleanRef ref$BooleanRef = this.$allTextsEmpty;
                    ref$BooleanRef.element = ref$BooleanRef.element;
                    break;
                }
            default:
                if (!((PointerHoverIconModifierNode) obj).cursorInBoundsOfNode) {
                    break;
                } else {
                    this.$allTextsEmpty.element = false;
                    break;
                }
        }
        return TraversableNode$Companion$TraverseDescendantsAction.ContinueTraversal;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SelectionLayoutKt$isCollapsed$1(Ref$BooleanRef ref$BooleanRef, int i) {
        super(1);
        this.$r8$classId = i;
        this.$allTextsEmpty = ref$BooleanRef;
    }
}
