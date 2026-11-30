package sh.calvin.reorderable;

import androidx.compose.foundation.interaction.DragInteraction$Start;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.tags.online.TagLookupCandidate;
import com.sonora.player.ui.tags.AutoTagModel;
import com.sonora.player.ui.tags.AutoTagModel$pick$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final /* synthetic */ class DraggableKt$draggable$3$2$1$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Function0 f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ ContextScope f$2;
    public final /* synthetic */ Object f$3;
    public final /* synthetic */ Object f$4;

    public /* synthetic */ DraggableKt$draggable$3$2$1$$ExternalSyntheticLambda1(AutoTagModel autoTagModel, ContextScope contextScope, TagLookupCandidate tagLookupCandidate, Function2 function2, Function0 function0) {
        this.$r8$classId = 2;
        this.f$1 = autoTagModel;
        this.f$2 = contextScope;
        this.f$4 = tagLookupCandidate;
        this.f$3 = function2;
        this.f$0 = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                DragInteraction$Start dragInteraction$Start = (DragInteraction$Start) ((MutableState) this.f$1).getValue();
                if (dragInteraction$Start != null) {
                    JobKt.launch$default(this.f$2, null, null, new DraggableKt$draggable$3$2$1$2$1$1((MutableInteractionSourceImpl) this.f$3, dragInteraction$Start, null), 3);
                }
                MutableState mutableState = (MutableState) this.f$4;
                if (((Boolean) mutableState.getValue()).booleanValue()) {
                    this.f$0.invoke();
                }
                mutableState.setValue(Boolean.FALSE);
                break;
            case 1:
                DragInteraction$Start dragInteraction$Start2 = (DragInteraction$Start) ((MutableState) this.f$1).getValue();
                if (dragInteraction$Start2 != null) {
                    JobKt.launch$default(this.f$2, null, null, new DraggableKt$draggable$3$2$1$3$1$1((MutableInteractionSourceImpl) this.f$3, dragInteraction$Start2, null), 3);
                }
                MutableState mutableState2 = (MutableState) this.f$4;
                if (((Boolean) mutableState2.getValue()).booleanValue()) {
                    this.f$0.invoke();
                }
                mutableState2.setValue(Boolean.FALSE);
                break;
            default:
                AutoTagModel autoTagModel = (AutoTagModel) this.f$1;
                autoTagModel.getClass();
                ContextScope contextScope = this.f$2;
                TagLookupCandidate item = (TagLookupCandidate) this.f$4;
                Intrinsics.checkNotNullParameter(item, "item");
                Function2 onPick = (Function2) this.f$3;
                Intrinsics.checkNotNullParameter(onPick, "onPick");
                Function0 dismiss = this.f$0;
                Intrinsics.checkNotNullParameter(dismiss, "dismiss");
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = autoTagModel.applyingID$delegate;
                if (((String) parcelableSnapshotMutableState.getValue()) == null) {
                    parcelableSnapshotMutableState.setValue(item.id);
                    JobKt.launch$default(contextScope, null, null, new AutoTagModel$pick$1(item, autoTagModel, onPick, dismiss, null), 3);
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ DraggableKt$draggable$3$2$1$$ExternalSyntheticLambda1(Function0 function0, MutableState mutableState, ContextScope contextScope, MutableInteractionSourceImpl mutableInteractionSourceImpl, MutableState mutableState2, int i) {
        this.$r8$classId = i;
        this.f$0 = function0;
        this.f$1 = mutableState;
        this.f$2 = contextScope;
        this.f$3 = mutableInteractionSourceImpl;
        this.f$4 = mutableState2;
    }
}
