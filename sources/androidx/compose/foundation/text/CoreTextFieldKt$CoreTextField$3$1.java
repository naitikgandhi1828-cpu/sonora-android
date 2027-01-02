package androidx.compose.foundation.text;

import androidx.activity.compose.BackHandlerKt$BackHandler$2$1$invoke$$inlined$onDispose$1;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.ui.geometry.Offset;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class CoreTextFieldKt$CoreTextField$3$1 extends Lambda implements Function1 {
    public final /* synthetic */ TextFieldSelectionManager $manager;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CoreTextFieldKt$CoreTextField$3$1(TextFieldSelectionManager textFieldSelectionManager, int i) {
        super(1);
        this.$r8$classId = i;
        this.$manager = textFieldSelectionManager;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return new BackHandlerKt$BackHandler$2$1$invoke$$inlined$onDispose$1(5, this.$manager);
            default:
                long j = ((Offset) obj).packedValue;
                this.$manager.showSelectionToolbar$foundation_release();
                return Unit.INSTANCE;
        }
    }
}
