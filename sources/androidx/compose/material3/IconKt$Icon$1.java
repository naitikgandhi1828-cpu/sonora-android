package androidx.compose.material3;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.VectorPainter;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class IconKt$Icon$1 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ String $contentDescription;
    public final /* synthetic */ Object $imageVector;
    public final /* synthetic */ Modifier $modifier;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ long $tint;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ IconKt$Icon$1(Object obj, String str, Modifier modifier, long j, int i, int i2) {
        super(2);
        this.$r8$classId = i2;
        this.$imageVector = obj;
        this.$contentDescription = str;
        this.$modifier = modifier;
        this.$tint = j;
        this.$$changed = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Number) obj2).intValue();
                IconKt.m209Iconww6aTOc((ImageVector) this.$imageVector, this.$contentDescription, this.$modifier, this.$tint, (ComposerImpl) obj, AnchoredGroupPath.updateChangedFlags(this.$$changed | 1));
                break;
            default:
                ((Number) obj2).intValue();
                IconKt.m210Iconww6aTOc((VectorPainter) this.$imageVector, this.$contentDescription, this.$modifier, this.$tint, (ComposerImpl) obj, AnchoredGroupPath.updateChangedFlags(this.$$changed | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
