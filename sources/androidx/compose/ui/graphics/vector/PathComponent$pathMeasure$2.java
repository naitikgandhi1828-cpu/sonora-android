package androidx.compose.ui.graphics.vector;

import android.graphics.PathMeasure;
import androidx.compose.ui.graphics.AndroidPathMeasure;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class PathComponent$pathMeasure$2 extends Lambda implements Function0 {
    public static final PathComponent$pathMeasure$2 INSTANCE = new PathComponent$pathMeasure$2(0, 0);
    public static final PathComponent$pathMeasure$2 INSTANCE$1 = new PathComponent$pathMeasure$2(0, 1);
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PathComponent$pathMeasure$2(int i, int i2) {
        super(i);
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return new AndroidPathMeasure(new PathMeasure());
            default:
                return Unit.INSTANCE;
        }
    }
}
