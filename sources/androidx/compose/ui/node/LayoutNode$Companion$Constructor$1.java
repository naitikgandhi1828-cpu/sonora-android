package androidx.compose.ui.node;

import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class LayoutNode$Companion$Constructor$1 extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public static final LayoutNode$Companion$Constructor$1 INSTANCE$1 = new LayoutNode$Companion$Constructor$1(0, 1);
    public static final LayoutNode$Companion$Constructor$1 INSTANCE$2 = new LayoutNode$Companion$Constructor$1(0, 2);
    public static final LayoutNode$Companion$Constructor$1 INSTANCE = new LayoutNode$Companion$Constructor$1(0, 0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LayoutNode$Companion$Constructor$1(int i, int i2) {
        super(i);
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return new LayoutNode(3, 0, false);
            case 1:
                return new LayoutNode(2, 0, true);
            default:
                return new LinkedHashMap();
        }
    }
}
