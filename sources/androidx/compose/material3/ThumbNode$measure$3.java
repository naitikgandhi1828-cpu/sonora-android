package androidx.compose.material3;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationScope;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.gestures.UpdatableAnimationState;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import coil.ImageLoader$Builder;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public final class ThumbNode$measure$3 extends Lambda implements Function1 {
    public final /* synthetic */ float $offset;
    public final /* synthetic */ Object $placeable;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ThumbNode$measure$3(float f, Object obj, Object obj2, int i) {
        super(1);
        this.$r8$classId = i;
        this.$offset = f;
        this.$placeable = obj;
        this.this$0 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                Animatable animatable = ((ThumbNode) this.this$0).offsetAnim;
                Placeable.PlacementScope.placeRelative$default(placementScope, (Placeable) this.$placeable, (int) (animatable != null ? ((Number) animatable.getValue()).floatValue() : this.$offset), 0);
                return Unit.INSTANCE;
            case 1:
                long longValue = ((Number) obj).longValue();
                UpdatableAnimationState updatableAnimationState = (UpdatableAnimationState) this.$placeable;
                if (updatableAnimationState.lastFrameTime == Long.MIN_VALUE) {
                    updatableAnimationState.lastFrameTime = longValue;
                }
                float f = updatableAnimationState.value;
                AnimationVector1D animationVector1D = new AnimationVector1D(f);
                float f2 = this.$offset;
                AnimationVector1D animationVector1D2 = UpdatableAnimationState.ZeroVector;
                long durationNanos = f2 == 0.0f ? updatableAnimationState.vectorizedSpec.getDurationNanos(new AnimationVector1D(f), animationVector1D2, updatableAnimationState.lastVelocity) : MathKt.roundToLong((longValue - updatableAnimationState.lastFrameTime) / f2);
                float f3 = ((AnimationVector1D) updatableAnimationState.vectorizedSpec.getValueFromNanos(durationNanos, animationVector1D, animationVector1D2, updatableAnimationState.lastVelocity)).value;
                updatableAnimationState.lastVelocity = (AnimationVector1D) updatableAnimationState.vectorizedSpec.getVelocityFromNanos(durationNanos, animationVector1D, animationVector1D2, updatableAnimationState.lastVelocity);
                updatableAnimationState.lastFrameTime = longValue;
                float f4 = updatableAnimationState.value - f3;
                updatableAnimationState.value = f3;
                ((Function1) this.this$0).invoke(Float.valueOf(f4));
                return Unit.INSTANCE;
            case 2:
                AnimationScope animationScope = (AnimationScope) obj;
                float f5 = this.$offset;
                float f6 = 0.0f;
                if (f5 > 0.0f) {
                    f6 = Collections.coerceAtMost(((Number) animationScope.value$delegate.getValue()).floatValue(), f5);
                } else if (f5 < 0.0f) {
                    f6 = Collections.coerceAtLeast(((Number) animationScope.value$delegate.getValue()).floatValue(), f5);
                }
                Ref$FloatRef ref$FloatRef = (Ref$FloatRef) this.$placeable;
                float f7 = f6 - ref$FloatRef.element;
                if (f7 != ((ScrollScope) this.this$0).scrollBy(f7) || f6 != ((Number) animationScope.value$delegate.getValue()).floatValue()) {
                    animationScope.cancelAnimation();
                }
                ref$FloatRef.element += f7;
                return Unit.INSTANCE;
            default:
                LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) obj;
                layoutNodeDrawScope.drawContent();
                float f8 = this.$offset;
                AndroidImageBitmap androidImageBitmap = (AndroidImageBitmap) this.$placeable;
                BlendModeColorFilter blendModeColorFilter = (BlendModeColorFilter) this.this$0;
                ImageLoader$Builder imageLoader$Builder = layoutNodeDrawScope.canvasDrawScope.drawContext;
                long m649getSizeNHjbRc = imageLoader$Builder.m649getSizeNHjbRc();
                imageLoader$Builder.getCanvas().save();
                try {
                    DrawResult drawResult = (DrawResult) imageLoader$Builder.applicationContext;
                    drawResult.translate(f8, 0.0f);
                    drawResult.m249rotateUv8p0NA(45.0f, 0L);
                    DrawScope.m381drawImagegbVJVH8$default(layoutNodeDrawScope, androidImageBitmap, blendModeColorFilter);
                    Scale$$ExternalSyntheticOutline0.m(imageLoader$Builder, m649getSizeNHjbRc);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    Scale$$ExternalSyntheticOutline0.m(imageLoader$Builder, m649getSizeNHjbRc);
                    throw th;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThumbNode$measure$3(UpdatableAnimationState updatableAnimationState, float f, Function1 function1) {
        super(1);
        this.$r8$classId = 1;
        this.$placeable = updatableAnimationState;
        this.$offset = f;
        this.this$0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThumbNode$measure$3(Placeable placeable, ThumbNode thumbNode, float f) {
        super(1);
        this.$r8$classId = 0;
        this.$placeable = placeable;
        this.this$0 = thumbNode;
        this.$offset = f;
    }
}
