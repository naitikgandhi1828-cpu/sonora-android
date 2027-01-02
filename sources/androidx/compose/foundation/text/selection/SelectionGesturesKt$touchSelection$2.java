package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerType;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class SelectionGesturesKt$touchSelection$2 extends Lambda implements Function1 {
    public final /* synthetic */ TextDragObserver $observer;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SelectionGesturesKt$touchSelection$2(TextDragObserver textDragObserver, int i) {
        super(1);
        this.$r8$classId = i;
        this.$observer = textDragObserver;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                PointerInputChange pointerInputChange = (PointerInputChange) obj;
                this.$observer.mo140onDragk4lQ0M(PointerType.positionChangeInternal(pointerInputChange, false));
                pointerInputChange.consume();
                break;
            default:
                this.$observer.mo141onStartk4lQ0M(((Offset) obj).packedValue);
                break;
        }
        return Unit.INSTANCE;
    }
}
