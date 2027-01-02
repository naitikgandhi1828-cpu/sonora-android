package androidx.compose.foundation.lazy;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import coil.ImageLoader$Builder;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class LazyListMeasureKt$measureLazyList$8 extends Lambda implements Function1 {
    public final /* synthetic */ Object $headerItem;
    public final /* synthetic */ boolean $isLookingAhead;
    public final /* synthetic */ Object $placementScopeInvalidator;
    public final /* synthetic */ Object $positionedItems;
    public final /* synthetic */ int $r8$classId = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyListMeasureKt$measureLazyList$8(ArrayList arrayList, LazyListMeasuredItem lazyListMeasuredItem, boolean z, MutableState mutableState) {
        super(1);
        this.$positionedItems = arrayList;
        this.$headerItem = lazyListMeasuredItem;
        this.$isLookingAhead = z;
        this.$placementScopeInvalidator = mutableState;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                ArrayList arrayList = (ArrayList) this.$positionedItems;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    LazyListMeasuredItem lazyListMeasuredItem = (LazyListMeasuredItem) this.$headerItem;
                    boolean z = this.$isLookingAhead;
                    if (i >= size) {
                        if (lazyListMeasuredItem != null) {
                            lazyListMeasuredItem.place(placementScope, z);
                        }
                        ((MutableState) this.$placementScopeInvalidator).getValue();
                        return Unit.INSTANCE;
                    }
                    LazyListMeasuredItem lazyListMeasuredItem2 = (LazyListMeasuredItem) arrayList.get(i);
                    if (lazyListMeasuredItem2 != lazyListMeasuredItem) {
                        lazyListMeasuredItem2.place(placementScope, z);
                    }
                    i++;
                }
            default:
                LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) obj;
                layoutNodeDrawScope.drawContent();
                if (((Boolean) ((Function0) this.$positionedItems).invoke()).booleanValue()) {
                    boolean z2 = this.$isLookingAhead;
                    BlendModeColorFilter blendModeColorFilter = (BlendModeColorFilter) this.$placementScopeInvalidator;
                    AndroidImageBitmap androidImageBitmap = (AndroidImageBitmap) this.$headerItem;
                    if (z2) {
                        CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
                        long mo390getCenterF1C5BW0 = canvasDrawScope.mo390getCenterF1C5BW0();
                        ImageLoader$Builder imageLoader$Builder = canvasDrawScope.drawContext;
                        long m649getSizeNHjbRc = imageLoader$Builder.m649getSizeNHjbRc();
                        imageLoader$Builder.getCanvas().save();
                        try {
                            ((DrawResult) imageLoader$Builder.applicationContext).m250scale0AR0LA0(-1.0f, 1.0f, mo390getCenterF1C5BW0);
                            DrawScope.m381drawImagegbVJVH8$default(layoutNodeDrawScope, androidImageBitmap, blendModeColorFilter);
                        } finally {
                            Scale$$ExternalSyntheticOutline0.m(imageLoader$Builder, m649getSizeNHjbRc);
                        }
                    } else {
                        DrawScope.m381drawImagegbVJVH8$default(layoutNodeDrawScope, androidImageBitmap, blendModeColorFilter);
                    }
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyListMeasureKt$measureLazyList$8(Function0 function0, boolean z, AndroidImageBitmap androidImageBitmap, BlendModeColorFilter blendModeColorFilter) {
        super(1);
        this.$positionedItems = function0;
        this.$isLookingAhead = z;
        this.$headerItem = androidImageBitmap;
        this.$placementScopeInvalidator = blendModeColorFilter;
    }
}
