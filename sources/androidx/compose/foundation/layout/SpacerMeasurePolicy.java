package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.unit.Constraints;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.List;
import kotlin.collections.EmptyMap;

/* loaded from: classes.dex */
public final class SpacerMeasurePolicy implements MeasurePolicy {
    public final /* synthetic */ int $r8$classId;
    public static final SpacerMeasurePolicy INSTANCE$1 = new SpacerMeasurePolicy(1);
    public static final SpacerMeasurePolicy INSTANCE = new SpacerMeasurePolicy(0);

    public /* synthetic */ SpacerMeasurePolicy(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public final MeasureResult mo12measure3p2s80s(MeasureScope measureScope, List list, long j) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return measureScope.layout$1(Constraints.m563getHasFixedWidthimpl(j) ? Constraints.m565getMaxWidthimpl(j) : 0, Constraints.m562getHasFixedHeightimpl(j) ? Constraints.m564getMaxHeightimpl(j) : 0, EmptyMap.INSTANCE, BoxMeasurePolicy$measure$1.INSTANCE$4);
            default:
                return measureScope.layout$1(Constraints.m567getMinWidthimpl(j), Constraints.m566getMinHeightimpl(j), EmptyMap.INSTANCE, BoxMeasurePolicy$measure$1.INSTANCE$1);
        }
    }
}
