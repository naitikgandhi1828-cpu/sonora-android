package androidx.compose.material3;

import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import okhttp3.Request;

/* loaded from: classes.dex */
public final class AppBarKt$TwoRowsTopAppBar$appBarDragModifier$1$1 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Request.Builder $scrollBehavior;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AppBarKt$TwoRowsTopAppBar$appBarDragModifier$1$1(Request.Builder builder, int i) {
        super(1);
        this.$r8$classId = i;
        this.$scrollBehavior = builder;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                float floatValue = ((Number) obj).floatValue();
                TopAppBarState topAppBarState = (TopAppBarState) this.$scrollBehavior.url;
                topAppBarState.setHeightOffset(topAppBarState._heightOffset.getFloatValue() + floatValue);
                break;
            default:
                float floatValue2 = ((Number) obj).floatValue();
                TopAppBarState topAppBarState2 = (TopAppBarState) this.$scrollBehavior.url;
                topAppBarState2.setHeightOffset(topAppBarState2._heightOffset.getFloatValue() + floatValue2);
                break;
        }
        return Unit.INSTANCE;
    }
}
