package androidx.compose.material.ripple;

import androidx.collection.MutableScatterMap;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.material3.DelegatingThemeAwareRippleNode$updateConfiguration$1;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.Snake;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.extractor.ts.TsUtil;
import coil.ImageLoader$Builder;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class CommonRippleNode extends RippleNode {
    public final MutableScatterMap ripples;

    public CommonRippleNode(InteractionSource interactionSource, boolean z, float f, ViewModelProvider viewModelProvider, DelegatingThemeAwareRippleNode$updateConfiguration$1 delegatingThemeAwareRippleNode$updateConfiguration$1) {
        super(interactionSource, z, f, viewModelProvider, delegatingThemeAwareRippleNode$updateConfiguration$1);
        this.ripples = new MutableScatterMap();
    }

    @Override // androidx.compose.material.ripple.RippleNode
    /* renamed from: addRipple-12SF9DM */
    public final void mo189addRipple12SF9DM(PressInteraction.Press press, long j, float f) {
        MutableScatterMap mutableScatterMap = this.ripples;
        Object[] objArr = mutableScatterMap.keys;
        Object[] objArr2 = mutableScatterMap.values;
        long[] jArr = mutableScatterMap.metadata;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j2 = jArr[i];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j2) < 128) {
                            int i4 = (i << 3) + i3;
                            Object obj = objArr[i4];
                            RippleAnimation rippleAnimation = (RippleAnimation) objArr2[i4];
                            rippleAnimation.finishRequested$delegate.setValue(Boolean.TRUE);
                            rippleAnimation.finishSignalDeferred.makeCompleting$kotlinx_coroutines_core(Unit.INSTANCE);
                        }
                        j2 >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                }
                if (i == length) {
                    break;
                } else {
                    i++;
                }
            }
        }
        boolean z = this.bounded;
        RippleAnimation rippleAnimation2 = new RippleAnimation(z ? new Offset(press.pressPosition) : null, f, z);
        mutableScatterMap.set(press, rippleAnimation2);
        JobKt.launch$default(getCoroutineScope(), null, null, new CommonRippleNode$addRipple$2(rippleAnimation2, this, press, null), 3);
        Snake.invalidateDraw(this);
    }

    @Override // androidx.compose.material.ripple.RippleNode
    public final void drawRipples(LayoutNodeDrawScope layoutNodeDrawScope) {
        float f;
        long[] jArr;
        Object[] objArr;
        Object[] objArr2;
        float f2;
        long[] jArr2;
        Object[] objArr3;
        Object[] objArr4;
        int i;
        long Color;
        CommonRippleNode commonRippleNode = this;
        float f3 = ((RippleAlpha) commonRippleNode.rippleAlpha.invoke()).pressedAlpha;
        if (f3 == 0.0f) {
            return;
        }
        MutableScatterMap mutableScatterMap = commonRippleNode.ripples;
        Object[] objArr5 = mutableScatterMap.keys;
        Object[] objArr6 = mutableScatterMap.values;
        long[] jArr3 = mutableScatterMap.metadata;
        int length = jArr3.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j = jArr3[i2];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8;
                int i4 = 8 - ((~(i2 - length)) >>> 31);
                int i5 = 0;
                while (i5 < i4) {
                    if ((255 & j) < 128) {
                        int i6 = (i2 << 3) + i5;
                        Object obj = objArr5[i6];
                        RippleAnimation rippleAnimation = (RippleAnimation) objArr6[i6];
                        Color = ColorKt.Color(Color.m319getRedimpl(r14), Color.m318getGreenimpl(r14), Color.m316getBlueimpl(r14), f3, Color.m317getColorSpaceimpl(commonRippleNode.color.mo248invoke0d7_KjU()));
                        Float f4 = rippleAnimation.startRadius;
                        CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
                        if (f4 == null) {
                            long mo391getSizeNHjbRc = canvasDrawScope.mo391getSizeNHjbRc();
                            float f5 = RippleAnimationKt.BoundedRippleExtraRadius;
                            f2 = f3;
                            rippleAnimation.startRadius = Float.valueOf(Math.max(Size.m294getWidthimpl(mo391getSizeNHjbRc), Size.m292getHeightimpl(mo391getSizeNHjbRc)) * 0.3f);
                        } else {
                            f2 = f3;
                        }
                        long[] jArr4 = jArr3;
                        if (rippleAnimation.origin == null) {
                            objArr3 = objArr5;
                            rippleAnimation.origin = new Offset(canvasDrawScope.mo390getCenterF1C5BW0());
                        } else {
                            objArr3 = objArr5;
                        }
                        if (rippleAnimation.targetCenter == null) {
                            rippleAnimation.targetCenter = new Offset(TsUtil.Offset(Size.m294getWidthimpl(canvasDrawScope.mo391getSizeNHjbRc()) / 2.0f, Size.m292getHeightimpl(canvasDrawScope.mo391getSizeNHjbRc()) / 2.0f));
                        }
                        float floatValue = (!((Boolean) rippleAnimation.finishRequested$delegate.getValue()).booleanValue() || ((Boolean) rippleAnimation.finishedFadingIn$delegate.getValue()).booleanValue()) ? ((Number) rippleAnimation.animatedAlpha.getValue()).floatValue() : 1.0f;
                        Float f6 = rippleAnimation.startRadius;
                        Intrinsics.checkNotNull(f6);
                        objArr4 = objArr6;
                        float lerp = MathHelpersKt.lerp(f6.floatValue(), rippleAnimation.radius, ((Number) rippleAnimation.animatedRadiusPercent.getValue()).floatValue());
                        Offset offset = rippleAnimation.origin;
                        Intrinsics.checkNotNull(offset);
                        float m281getXimpl = Offset.m281getXimpl(offset.packedValue);
                        Offset offset2 = rippleAnimation.targetCenter;
                        Intrinsics.checkNotNull(offset2);
                        float m281getXimpl2 = Offset.m281getXimpl(offset2.packedValue);
                        Animatable animatable = rippleAnimation.animatedCenterPercent;
                        jArr2 = jArr4;
                        float lerp2 = MathHelpersKt.lerp(m281getXimpl, m281getXimpl2, ((Number) animatable.getValue()).floatValue());
                        Offset offset3 = rippleAnimation.origin;
                        Intrinsics.checkNotNull(offset3);
                        i = length;
                        float m282getYimpl = Offset.m282getYimpl(offset3.packedValue);
                        Offset offset4 = rippleAnimation.targetCenter;
                        Intrinsics.checkNotNull(offset4);
                        long Offset = TsUtil.Offset(lerp2, MathHelpersKt.lerp(m282getYimpl, Offset.m282getYimpl(offset4.packedValue), ((Number) animatable.getValue()).floatValue()));
                        long m = Scale$$ExternalSyntheticOutline0.m(floatValue, Color, Color);
                        if (rippleAnimation.bounded) {
                            float m294getWidthimpl = Size.m294getWidthimpl(canvasDrawScope.mo391getSizeNHjbRc());
                            float m292getHeightimpl = Size.m292getHeightimpl(canvasDrawScope.mo391getSizeNHjbRc());
                            ImageLoader$Builder imageLoader$Builder = canvasDrawScope.drawContext;
                            long m649getSizeNHjbRc = imageLoader$Builder.m649getSizeNHjbRc();
                            imageLoader$Builder.getCanvas().save();
                            try {
                                ((DrawResult) imageLoader$Builder.applicationContext).m246clipRectN_I0leg(0.0f, 0.0f, m294getWidthimpl, m292getHeightimpl, 1);
                                layoutNodeDrawScope.mo368drawCircleVaOC9Bg(m, lerp, (r20 & 4) != 0 ? layoutNodeDrawScope.mo390getCenterF1C5BW0() : Offset, (r20 & 8) != 0 ? 1.0f : 0.0f, (r20 & 16) != 0 ? Fill.INSTANCE : null, null, 3);
                            } finally {
                                Scale$$ExternalSyntheticOutline0.m(imageLoader$Builder, m649getSizeNHjbRc);
                            }
                        } else {
                            layoutNodeDrawScope.mo368drawCircleVaOC9Bg(m, lerp, (r20 & 4) != 0 ? layoutNodeDrawScope.mo390getCenterF1C5BW0() : Offset, (r20 & 8) != 0 ? 1.0f : 0.0f, (r20 & 16) != 0 ? Fill.INSTANCE : null, null, 3);
                        }
                    } else {
                        f2 = f3;
                        jArr2 = jArr3;
                        objArr3 = objArr5;
                        objArr4 = objArr6;
                        i = length;
                    }
                    j >>= 8;
                    i5++;
                    i3 = 8;
                    f3 = f2;
                    objArr5 = objArr3;
                    objArr6 = objArr4;
                    jArr3 = jArr2;
                    length = i;
                    commonRippleNode = this;
                }
                f = f3;
                jArr = jArr3;
                objArr = objArr5;
                objArr2 = objArr6;
                int i7 = length;
                if (i4 != i3) {
                    return;
                } else {
                    length = i7;
                }
            } else {
                f = f3;
                jArr = jArr3;
                objArr = objArr5;
                objArr2 = objArr6;
            }
            if (i2 == length) {
                return;
            }
            i2++;
            commonRippleNode = this;
            f3 = f;
            objArr5 = objArr;
            objArr6 = objArr2;
            jArr3 = jArr;
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        this.ripples.clear();
    }

    @Override // androidx.compose.material.ripple.RippleNode
    public final void removeRipple(PressInteraction.Press press) {
        RippleAnimation rippleAnimation = (RippleAnimation) this.ripples.get(press);
        if (rippleAnimation != null) {
            rippleAnimation.finishRequested$delegate.setValue(Boolean.TRUE);
            rippleAnimation.finishSignalDeferred.makeCompleting$kotlinx_coroutines_core(Unit.INSTANCE);
        }
    }
}
