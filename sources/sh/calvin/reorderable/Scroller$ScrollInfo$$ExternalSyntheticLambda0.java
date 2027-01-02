package sh.calvin.reorderable;

import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.json.JsonArraySerializer;
import sh.calvin.reorderable.Scroller;

/* loaded from: classes.dex */
public final /* synthetic */ class Scroller$ScrollInfo$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ Scroller$ScrollInfo$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Scroller.ScrollInfo scrollInfo = Scroller.ScrollInfo.Null;
                return Float.valueOf(0.0f);
            default:
                return JsonArraySerializer.descriptor;
        }
    }
}
