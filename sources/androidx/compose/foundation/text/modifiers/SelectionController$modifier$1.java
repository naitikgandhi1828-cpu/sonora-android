package androidx.compose.foundation.text.modifiers;

import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class SelectionController$modifier$1 extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ SelectionController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SelectionController$modifier$1(SelectionController selectionController, int i) {
        super(0);
        this.$r8$classId = i;
        this.this$0 = selectionController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return this.this$0.params.layoutCoordinates;
            case 1:
                return this.this$0.params.layoutCoordinates;
            default:
                return this.this$0.params.textLayoutResult;
        }
    }
}
