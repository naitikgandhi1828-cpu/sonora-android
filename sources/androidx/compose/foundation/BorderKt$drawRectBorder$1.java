package androidx.compose.foundation;

import androidx.compose.material3.AppBarKt$settleAppBar$2;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.unit.IntOffset;
import androidx.media3.extractor.ts.TsUtil;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class BorderKt$drawRectBorder$1 extends Lambda implements Function1 {
    public final /* synthetic */ Object $brush;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ long $rectTopLeft;
    public final /* synthetic */ long $size;
    public final /* synthetic */ Object $style;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BorderKt$drawRectBorder$1(Object obj, long j, long j2, Object obj2, int i) {
        super(1);
        this.$r8$classId = i;
        this.$brush = obj;
        this.$rectTopLeft = j;
        this.$size = j2;
        this.$style = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) obj;
                layoutNodeDrawScope.drawContent();
                DrawScope.m385drawRectAsUm42w$default(layoutNodeDrawScope, (SolidColor) this.$brush, this.$rectTopLeft, this.$size, 0.0f, (DrawStyle) this.$style, 104);
                break;
            default:
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                long j = this.$rectTopLeft;
                long j2 = this.$size;
                AppBarKt$settleAppBar$2 appBarKt$settleAppBar$2 = (AppBarKt$settleAppBar$2) this.$style;
                Placeable placeable = (Placeable) this.$brush;
                placementScope.getClass();
                long IntOffset = TsUtil.IntOffset(((int) (j >> 32)) + ((int) (j2 >> 32)), ((int) (j & 4294967295L)) + ((int) (j2 & 4294967295L)));
                Placeable.PlacementScope.access$handleMotionFrameOfReferencePlacement(placementScope, placeable);
                placeable.mo419placeAtf8xVGno(IntOffset.m580plusqkQi6aY(IntOffset, placeable.apparentToRealOffset), 0.0f, appBarKt$settleAppBar$2);
                break;
        }
        return Unit.INSTANCE;
    }
}
