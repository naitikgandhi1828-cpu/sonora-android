package androidx.compose.foundation.text;

import androidx.compose.foundation.contextmenu.ContextMenuState;
import androidx.compose.ui.text.TextRangeKt;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class ContextMenu_androidKt$ContextMenuArea$1$1 extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ ContextMenuState $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ContextMenu_androidKt$ContextMenuArea$1$1(ContextMenuState contextMenuState, int i) {
        super(0);
        this.$r8$classId = i;
        this.$state = contextMenuState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                TextRangeKt.close(this.$state);
                break;
            default:
                TextRangeKt.close(this.$state);
                break;
        }
        return Unit.INSTANCE;
    }
}
