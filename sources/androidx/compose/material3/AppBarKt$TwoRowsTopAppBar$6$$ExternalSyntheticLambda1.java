package androidx.compose.material3;

import com.google.android.gms.common.GooglePlayServicesUtil;
import okhttp3.Request;

/* loaded from: classes.dex */
public final /* synthetic */ class AppBarKt$TwoRowsTopAppBar$6$$ExternalSyntheticLambda1 implements ScrolledOffset {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Request.Builder f$0;

    public /* synthetic */ AppBarKt$TwoRowsTopAppBar$6$$ExternalSyntheticLambda1(Request.Builder builder, int i) {
        this.$r8$classId = i;
        this.f$0 = builder;
    }

    @Override // androidx.compose.material3.ScrolledOffset
    public final float offset() {
        TopAppBarState topAppBarState;
        TopAppBarState topAppBarState2;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Request.Builder builder = this.f$0;
                if (builder == null || (topAppBarState = (TopAppBarState) builder.url) == null) {
                    return 0.0f;
                }
                return topAppBarState._heightOffset.getFloatValue();
            default:
                Request.Builder builder2 = this.f$0;
                if (builder2 == null || (topAppBarState2 = (TopAppBarState) builder2.url) == null) {
                    return 0.0f;
                }
                return topAppBarState2._heightOffset.getFloatValue();
        }
    }
}
