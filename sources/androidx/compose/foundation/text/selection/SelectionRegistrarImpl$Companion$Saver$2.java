package androidx.compose.foundation.text.selection;

import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.ui.geometry.Offset;
import androidx.media3.extractor.ts.TsUtil;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class SelectionRegistrarImpl$Companion$Saver$2 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public static final SelectionRegistrarImpl$Companion$Saver$2 INSTANCE$1 = new SelectionRegistrarImpl$Companion$Saver$2(1, 1);
    public static final SelectionRegistrarImpl$Companion$Saver$2 INSTANCE$2 = new SelectionRegistrarImpl$Companion$Saver$2(1, 2);
    public static final SelectionRegistrarImpl$Companion$Saver$2 INSTANCE = new SelectionRegistrarImpl$Companion$Saver$2(1, 0);
    public static final SelectionRegistrarImpl$Companion$Saver$2 INSTANCE$3 = new SelectionRegistrarImpl$Companion$Saver$2(1, 3);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SelectionRegistrarImpl$Companion$Saver$2(int i, int i2) {
        super(i);
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return new SelectionRegistrarImpl(((Number) obj).longValue());
            case 1:
                long j = ((Offset) obj).packedValue;
                return TsUtil.m632isSpecifiedk4lQ0M(j) ? new AnimationVector2D(Offset.m281getXimpl(j), Offset.m282getYimpl(j)) : SelectionMagnifierKt.UnspecifiedAnimationVector2D;
            case 2:
                AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                return new Offset(TsUtil.Offset(animationVector2D.v1, animationVector2D.v2));
            default:
                return Unit.INSTANCE;
        }
    }
}
