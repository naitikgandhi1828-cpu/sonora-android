package androidx.compose.ui.platform;

import android.graphics.Matrix;
import android.view.View;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class ViewLayer$Companion$getMatrix$1 extends Lambda implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public static final ViewLayer$Companion$getMatrix$1 INSTANCE$1 = new ViewLayer$Companion$getMatrix$1(2, 1);
    public static final ViewLayer$Companion$getMatrix$1 INSTANCE$2 = new ViewLayer$Companion$getMatrix$1(2, 2);
    public static final ViewLayer$Companion$getMatrix$1 INSTANCE$3 = new ViewLayer$Companion$getMatrix$1(2, 3);
    public static final ViewLayer$Companion$getMatrix$1 INSTANCE = new ViewLayer$Companion$getMatrix$1(2, 0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ViewLayer$Companion$getMatrix$1(int i, int i2) {
        super(i);
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Matrix) obj2).set(((View) obj).getMatrix());
                break;
            case 1:
                SemanticsNode semanticsNode = (SemanticsNode) obj2;
                SemanticsConfiguration semanticsConfiguration = ((SemanticsNode) obj).unmergedConfig;
                SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.TraversalIndex;
                Object obj3 = semanticsConfiguration.props.get(semanticsPropertyKey);
                if (obj3 == null) {
                    obj3 = Float.valueOf(0.0f);
                }
                float floatValue = ((Number) obj3).floatValue();
                Object obj4 = semanticsNode.unmergedConfig.props.get(semanticsPropertyKey);
                if (obj4 == null) {
                    obj4 = Float.valueOf(0.0f);
                }
                break;
            case 2:
                ComposerImpl composerImpl = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                }
                break;
            default:
                ((RenderNodeApi29) obj).renderNode.getMatrix((Matrix) obj2);
                break;
        }
        return Unit.INSTANCE;
    }
}
