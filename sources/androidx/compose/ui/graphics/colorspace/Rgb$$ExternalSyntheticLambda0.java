package androidx.compose.ui.graphics.colorspace;

import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final /* synthetic */ class Rgb$$ExternalSyntheticLambda0 implements DoubleFunction {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Rgb f$0;

    public /* synthetic */ Rgb$$ExternalSyntheticLambda0(Rgb rgb, int i) {
        this.$r8$classId = i;
        this.f$0 = rgb;
    }

    @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
    public final double invoke(double d) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return Collections.coerceIn(this.f$0.oetfOrig.invoke(d), r8.min, r8.max);
            default:
                return this.f$0.eotfOrig.invoke(Collections.coerceIn(d, r8.min, r8.max));
        }
    }
}
