package androidx.activity.compose;

import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.unit.IntSizeKt;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class BackHandlerKt$BackHandler$3 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ boolean $enabled;
    public final /* synthetic */ Object $onBack;
    public final /* synthetic */ int $r8$classId = 1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackHandlerKt$BackHandler$3(TextFieldSelectionManager textFieldSelectionManager, boolean z, int i) {
        super(2);
        this.$onBack = textFieldSelectionManager;
        this.$enabled = z;
        this.$$changed = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        ComposerImpl composerImpl = (ComposerImpl) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                IntSizeKt.BackHandler(this.$enabled, (Function0) this.$onBack, composerImpl, this.$$changed | 1);
                break;
            default:
                BasicTextKt.access$SelectionToolbarAndHandles((TextFieldSelectionManager) this.$onBack, this.$enabled, composerImpl, AnchoredGroupPath.updateChangedFlags(this.$$changed | 1));
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackHandlerKt$BackHandler$3(boolean z, Function0 function0, int i) {
        super(2);
        this.$enabled = z;
        this.$onBack = function0;
        this.$$changed = i;
    }
}
