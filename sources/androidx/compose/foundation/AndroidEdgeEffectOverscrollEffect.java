package androidx.compose.foundation;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import androidx.compose.foundation.gestures.ScrollingLogic;
import androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.Recomposer$effectJob$1$1;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.Velocity;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.media3.extractor.ts.TsUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public final class AndroidEdgeEffectOverscrollEffect implements OverscrollEffect {
    public long containerSize;
    public final EdgeEffectWrapper edgeEffectWrapper;
    public final Modifier effectModifier;
    public final boolean invalidationEnabled;
    public PointerId pointerId;
    public Offset pointerPosition;
    public final ParcelableSnapshotMutableState redrawSignal;
    public boolean scrollCycleInProgress;

    public AndroidEdgeEffectOverscrollEffect(Context context, OverscrollConfiguration overscrollConfiguration) {
        EdgeEffectWrapper edgeEffectWrapper = new EdgeEffectWrapper(context, ColorKt.m336toArgb8_81llA(overscrollConfiguration.glowColor));
        this.edgeEffectWrapper = edgeEffectWrapper;
        Unit unit = Unit.INSTANCE;
        this.redrawSignal = AnchoredGroupPath.mutableStateOf(unit, NeverEqualPolicy.INSTANCE);
        this.invalidationEnabled = true;
        this.containerSize = 0L;
        this.effectModifier = SuspendingPointerInputFilterKt.pointerInput(Modifier.Companion.$$INSTANCE, unit, new AndroidEdgeEffectOverscrollEffect$effectModifier$1(this, null)).then(Build.VERSION.SDK_INT >= 31 ? new DrawGlowOverscrollModifier(this, edgeEffectWrapper) : new DrawGlowOverscrollModifier(this, edgeEffectWrapper, overscrollConfiguration));
    }

    public final void animateToRelease() {
        boolean z;
        EdgeEffectWrapper edgeEffectWrapper = this.edgeEffectWrapper;
        EdgeEffect edgeEffect = edgeEffectWrapper.topEffect;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z = edgeEffect.isFinished();
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = edgeEffectWrapper.bottomEffect;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z = edgeEffect2.isFinished() || z;
        }
        EdgeEffect edgeEffect3 = edgeEffectWrapper.leftEffect;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z = edgeEffect3.isFinished() || z;
        }
        EdgeEffect edgeEffect4 = edgeEffectWrapper.rightEffect;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z = edgeEffect4.isFinished() || z;
        }
        if (z) {
            invalidateOverscroll$foundation_release();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    @Override // androidx.compose.foundation.OverscrollEffect
    /* renamed from: applyToFling-BMRW4eQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo24applyToFlingBMRW4eQ(long j, ScrollingLogic$onDragStopped$performFling$1 scrollingLogic$onDragStopped$performFling$1, Continuation continuation) {
        AndroidEdgeEffectOverscrollEffect$applyToFling$1 androidEdgeEffectOverscrollEffect$applyToFling$1;
        int i;
        float f;
        float f2;
        long m598minusAH228Gc;
        long m598minusAH228Gc2;
        float m596getXimpl;
        AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect = this;
        if (continuation instanceof AndroidEdgeEffectOverscrollEffect$applyToFling$1) {
            androidEdgeEffectOverscrollEffect$applyToFling$1 = (AndroidEdgeEffectOverscrollEffect$applyToFling$1) continuation;
            int i2 = androidEdgeEffectOverscrollEffect$applyToFling$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                androidEdgeEffectOverscrollEffect$applyToFling$1.label = i2 - Integer.MIN_VALUE;
                Object obj = androidEdgeEffectOverscrollEffect$applyToFling$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = androidEdgeEffectOverscrollEffect$applyToFling$1.label;
                Unit unit = Unit.INSTANCE;
                if (i == 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    }
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    long j2 = androidEdgeEffectOverscrollEffect$applyToFling$1.J$0;
                    AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect2 = androidEdgeEffectOverscrollEffect$applyToFling$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    androidEdgeEffectOverscrollEffect = androidEdgeEffectOverscrollEffect2;
                    m598minusAH228Gc = j2;
                    m598minusAH228Gc2 = Velocity.m598minusAH228Gc(m598minusAH228Gc, ((Velocity) obj).packedValue);
                    androidEdgeEffectOverscrollEffect.scrollCycleInProgress = false;
                    m596getXimpl = Velocity.m596getXimpl(m598minusAH228Gc2);
                    EdgeEffectWrapper edgeEffectWrapper = androidEdgeEffectOverscrollEffect.edgeEffectWrapper;
                    if (m596getXimpl <= 0.0f) {
                        EdgeEffect orCreateLeftEffect = edgeEffectWrapper.getOrCreateLeftEffect();
                        int roundToInt = MathKt.roundToInt(Velocity.m596getXimpl(m598minusAH228Gc2));
                        if (Build.VERSION.SDK_INT >= 31) {
                            orCreateLeftEffect.onAbsorb(roundToInt);
                        } else if (orCreateLeftEffect.isFinished()) {
                            orCreateLeftEffect.onAbsorb(roundToInt);
                        }
                    } else if (Velocity.m596getXimpl(m598minusAH228Gc2) < 0.0f) {
                        EdgeEffect orCreateRightEffect = edgeEffectWrapper.getOrCreateRightEffect();
                        int i3 = -MathKt.roundToInt(Velocity.m596getXimpl(m598minusAH228Gc2));
                        if (Build.VERSION.SDK_INT >= 31) {
                            orCreateRightEffect.onAbsorb(i3);
                        } else if (orCreateRightEffect.isFinished()) {
                            orCreateRightEffect.onAbsorb(i3);
                        }
                    }
                    if (Velocity.m597getYimpl(m598minusAH228Gc2) <= 0.0f) {
                        EdgeEffect orCreateTopEffect = edgeEffectWrapper.getOrCreateTopEffect();
                        int roundToInt2 = MathKt.roundToInt(Velocity.m597getYimpl(m598minusAH228Gc2));
                        if (Build.VERSION.SDK_INT >= 31) {
                            orCreateTopEffect.onAbsorb(roundToInt2);
                        } else if (orCreateTopEffect.isFinished()) {
                            orCreateTopEffect.onAbsorb(roundToInt2);
                        }
                    } else if (Velocity.m597getYimpl(m598minusAH228Gc2) < 0.0f) {
                        EdgeEffect orCreateBottomEffect = edgeEffectWrapper.getOrCreateBottomEffect();
                        int i4 = -MathKt.roundToInt(Velocity.m597getYimpl(m598minusAH228Gc2));
                        if (Build.VERSION.SDK_INT >= 31) {
                            orCreateBottomEffect.onAbsorb(i4);
                        } else if (orCreateBottomEffect.isFinished()) {
                            orCreateBottomEffect.onAbsorb(i4);
                        }
                    }
                    if (m598minusAH228Gc2 != 0) {
                        androidEdgeEffectOverscrollEffect.invalidateOverscroll$foundation_release();
                    }
                    androidEdgeEffectOverscrollEffect.animateToRelease();
                    return unit;
                }
                ResultKt.throwOnFailure(obj);
                if (Size.m295isEmptyimpl(androidEdgeEffectOverscrollEffect.containerSize)) {
                    androidEdgeEffectOverscrollEffect$applyToFling$1.label = 1;
                    scrollingLogic$onDragStopped$performFling$1.getClass();
                    ScrollingLogic$onDragStopped$performFling$1 scrollingLogic$onDragStopped$performFling$12 = new ScrollingLogic$onDragStopped$performFling$1(scrollingLogic$onDragStopped$performFling$1.this$0, androidEdgeEffectOverscrollEffect$applyToFling$1);
                    scrollingLogic$onDragStopped$performFling$12.J$0 = j;
                    return scrollingLogic$onDragStopped$performFling$12.invokeSuspend(unit) == coroutineSingletons ? coroutineSingletons : unit;
                }
                float m596getXimpl2 = Velocity.m596getXimpl(j);
                EdgeEffectWrapper edgeEffectWrapper2 = androidEdgeEffectOverscrollEffect.edgeEffectWrapper;
                if (m596getXimpl2 > 0.0f && EdgeEffectWrapper.isStretched(edgeEffectWrapper2.leftEffect)) {
                    EdgeEffect orCreateLeftEffect2 = edgeEffectWrapper2.getOrCreateLeftEffect();
                    int roundToInt3 = MathKt.roundToInt(Velocity.m596getXimpl(j));
                    if (Build.VERSION.SDK_INT >= 31) {
                        orCreateLeftEffect2.onAbsorb(roundToInt3);
                    } else if (orCreateLeftEffect2.isFinished()) {
                        orCreateLeftEffect2.onAbsorb(roundToInt3);
                    }
                    f = Velocity.m596getXimpl(j);
                } else if (Velocity.m596getXimpl(j) >= 0.0f || !EdgeEffectWrapper.isStretched(edgeEffectWrapper2.rightEffect)) {
                    f = 0.0f;
                } else {
                    EdgeEffect orCreateRightEffect2 = edgeEffectWrapper2.getOrCreateRightEffect();
                    int i5 = -MathKt.roundToInt(Velocity.m596getXimpl(j));
                    if (Build.VERSION.SDK_INT >= 31) {
                        orCreateRightEffect2.onAbsorb(i5);
                    } else if (orCreateRightEffect2.isFinished()) {
                        orCreateRightEffect2.onAbsorb(i5);
                    }
                    f = Velocity.m596getXimpl(j);
                }
                if (Velocity.m597getYimpl(j) > 0.0f && EdgeEffectWrapper.isStretched(edgeEffectWrapper2.topEffect)) {
                    EdgeEffect orCreateTopEffect2 = edgeEffectWrapper2.getOrCreateTopEffect();
                    int roundToInt4 = MathKt.roundToInt(Velocity.m597getYimpl(j));
                    if (Build.VERSION.SDK_INT >= 31) {
                        orCreateTopEffect2.onAbsorb(roundToInt4);
                    } else if (orCreateTopEffect2.isFinished()) {
                        orCreateTopEffect2.onAbsorb(roundToInt4);
                    }
                    f2 = Velocity.m597getYimpl(j);
                } else if (Velocity.m597getYimpl(j) >= 0.0f || !EdgeEffectWrapper.isStretched(edgeEffectWrapper2.bottomEffect)) {
                    f2 = 0.0f;
                } else {
                    EdgeEffect orCreateBottomEffect2 = edgeEffectWrapper2.getOrCreateBottomEffect();
                    int i6 = -MathKt.roundToInt(Velocity.m597getYimpl(j));
                    if (Build.VERSION.SDK_INT >= 31) {
                        orCreateBottomEffect2.onAbsorb(i6);
                    } else if (orCreateBottomEffect2.isFinished()) {
                        orCreateBottomEffect2.onAbsorb(i6);
                    }
                    f2 = Velocity.m597getYimpl(j);
                }
                long Velocity = FragmentManager$FragmentIntentSenderContract.Velocity(f, f2);
                if (Velocity != 0) {
                    invalidateOverscroll$foundation_release();
                }
                m598minusAH228Gc = Velocity.m598minusAH228Gc(j, Velocity);
                androidEdgeEffectOverscrollEffect$applyToFling$1.L$0 = androidEdgeEffectOverscrollEffect;
                androidEdgeEffectOverscrollEffect$applyToFling$1.J$0 = m598minusAH228Gc;
                androidEdgeEffectOverscrollEffect$applyToFling$1.label = 2;
                scrollingLogic$onDragStopped$performFling$1.getClass();
                ScrollingLogic$onDragStopped$performFling$1 scrollingLogic$onDragStopped$performFling$13 = new ScrollingLogic$onDragStopped$performFling$1(scrollingLogic$onDragStopped$performFling$1.this$0, androidEdgeEffectOverscrollEffect$applyToFling$1);
                scrollingLogic$onDragStopped$performFling$13.J$0 = m598minusAH228Gc;
                obj = scrollingLogic$onDragStopped$performFling$13.invokeSuspend(unit);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
                m598minusAH228Gc2 = Velocity.m598minusAH228Gc(m598minusAH228Gc, ((Velocity) obj).packedValue);
                androidEdgeEffectOverscrollEffect.scrollCycleInProgress = false;
                m596getXimpl = Velocity.m596getXimpl(m598minusAH228Gc2);
                EdgeEffectWrapper edgeEffectWrapper3 = androidEdgeEffectOverscrollEffect.edgeEffectWrapper;
                if (m596getXimpl <= 0.0f) {
                }
                if (Velocity.m597getYimpl(m598minusAH228Gc2) <= 0.0f) {
                }
                if (m598minusAH228Gc2 != 0) {
                }
                androidEdgeEffectOverscrollEffect.animateToRelease();
                return unit;
            }
        }
        androidEdgeEffectOverscrollEffect$applyToFling$1 = new AndroidEdgeEffectOverscrollEffect$applyToFling$1(androidEdgeEffectOverscrollEffect, (ContinuationImpl) continuation);
        Object obj2 = androidEdgeEffectOverscrollEffect$applyToFling$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = androidEdgeEffectOverscrollEffect$applyToFling$1.label;
        Unit unit2 = Unit.INSTANCE;
        if (i == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x014b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0255 A[ADDED_TO_REGION] */
    @Override // androidx.compose.foundation.OverscrollEffect
    /* renamed from: applyToScroll-Rhakbz0, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long mo25applyToScrollRhakbz0(long j, int i, Recomposer$effectJob$1$1 recomposer$effectJob$1$1) {
        float m27pullBottomk4lQ0M;
        float m29pullRightk4lQ0M;
        long Offset;
        boolean z;
        boolean z2;
        EdgeEffect orCreateBottomEffect;
        EdgeEffect orCreateTopEffect;
        EdgeEffect orCreateRightEffect;
        boolean z3;
        boolean z4;
        if (Size.m295isEmptyimpl(this.containerSize)) {
            recomposer$effectJob$1$1.getClass();
            ScrollingLogic scrollingLogic = (ScrollingLogic) recomposer$effectJob$1$1.this$0;
            return new Offset(ScrollingLogic.m66access$performScroll3eAAhYA(scrollingLogic, scrollingLogic.outerStateScope, j, scrollingLogic.latestScrollSource)).packedValue;
        }
        boolean z5 = this.scrollCycleInProgress;
        boolean z6 = true;
        EdgeEffectWrapper edgeEffectWrapper = this.edgeEffectWrapper;
        if (!z5) {
            if (EdgeEffectWrapper.isStretched(edgeEffectWrapper.leftEffect)) {
                m28pullLeftk4lQ0M(0L);
            }
            if (EdgeEffectWrapper.isStretched(edgeEffectWrapper.rightEffect)) {
                m29pullRightk4lQ0M(0L);
            }
            if (EdgeEffectWrapper.isStretched(edgeEffectWrapper.topEffect)) {
                m30pullTopk4lQ0M(0L);
            }
            if (EdgeEffectWrapper.isStretched(edgeEffectWrapper.bottomEffect)) {
                m27pullBottomk4lQ0M(0L);
            }
            this.scrollCycleInProgress = true;
        }
        if (Offset.m282getYimpl(j) != 0.0f) {
            if (EdgeEffectWrapper.isStretched(edgeEffectWrapper.topEffect)) {
                m27pullBottomk4lQ0M = m30pullTopk4lQ0M(j);
                if (!EdgeEffectWrapper.isStretched(edgeEffectWrapper.topEffect)) {
                    edgeEffectWrapper.getOrCreateTopEffect().onRelease();
                }
            } else if (EdgeEffectWrapper.isStretched(edgeEffectWrapper.bottomEffect)) {
                m27pullBottomk4lQ0M = m27pullBottomk4lQ0M(j);
                if (!EdgeEffectWrapper.isStretched(edgeEffectWrapper.bottomEffect)) {
                    edgeEffectWrapper.getOrCreateBottomEffect().onRelease();
                }
            }
            if (Offset.m281getXimpl(j) != 0.0f) {
                if (EdgeEffectWrapper.isStretched(edgeEffectWrapper.leftEffect)) {
                    m29pullRightk4lQ0M = m28pullLeftk4lQ0M(j);
                    if (!EdgeEffectWrapper.isStretched(edgeEffectWrapper.leftEffect)) {
                        edgeEffectWrapper.getOrCreateLeftEffect().onRelease();
                    }
                } else if (EdgeEffectWrapper.isStretched(edgeEffectWrapper.rightEffect)) {
                    m29pullRightk4lQ0M = m29pullRightk4lQ0M(j);
                    if (!EdgeEffectWrapper.isStretched(edgeEffectWrapper.rightEffect)) {
                        edgeEffectWrapper.getOrCreateRightEffect().onRelease();
                    }
                }
                Offset = TsUtil.Offset(m29pullRightk4lQ0M, m27pullBottomk4lQ0M);
                if (!Offset.m279equalsimpl0(Offset, 0L)) {
                    invalidateOverscroll$foundation_release();
                }
                long m284minusMKHz9U = Offset.m284minusMKHz9U(j, Offset);
                recomposer$effectJob$1$1.getClass();
                ScrollingLogic scrollingLogic2 = (ScrollingLogic) recomposer$effectJob$1$1.this$0;
                long j2 = new Offset(ScrollingLogic.m66access$performScroll3eAAhYA(scrollingLogic2, scrollingLogic2.outerStateScope, m284minusMKHz9U, scrollingLogic2.latestScrollSource)).packedValue;
                long m284minusMKHz9U2 = Offset.m284minusMKHz9U(m284minusMKHz9U, j2);
                if (NestedScrollSource.m403equalsimpl0(i)) {
                    if (Offset.m281getXimpl(m284minusMKHz9U2) > 0.5f) {
                        m28pullLeftk4lQ0M(m284minusMKHz9U2);
                    } else {
                        if (Offset.m281getXimpl(m284minusMKHz9U2) >= -0.5f) {
                            z3 = false;
                            if (Offset.m282getYimpl(m284minusMKHz9U2) <= 0.5f) {
                                m30pullTopk4lQ0M(m284minusMKHz9U2);
                            } else if (Offset.m282getYimpl(m284minusMKHz9U2) < -0.5f) {
                                m27pullBottomk4lQ0M(m284minusMKHz9U2);
                            } else {
                                z4 = false;
                                if (!z3 || z4) {
                                    z = true;
                                    if (EdgeEffectWrapper.isAnimating(edgeEffectWrapper.leftEffect) || Offset.m281getXimpl(j) >= 0.0f) {
                                        z2 = false;
                                    } else {
                                        EdgeEffect orCreateLeftEffect = edgeEffectWrapper.getOrCreateLeftEffect();
                                        float m281getXimpl = Offset.m281getXimpl(j);
                                        if (orCreateLeftEffect instanceof GlowEdgeEffectCompat) {
                                            GlowEdgeEffectCompat glowEdgeEffectCompat = (GlowEdgeEffectCompat) orCreateLeftEffect;
                                            float f = glowEdgeEffectCompat.oppositeReleaseDelta + m281getXimpl;
                                            glowEdgeEffectCompat.oppositeReleaseDelta = f;
                                            if (Math.abs(f) > glowEdgeEffectCompat.oppositeReleaseDeltaThreshold) {
                                                glowEdgeEffectCompat.onRelease();
                                            }
                                        } else {
                                            orCreateLeftEffect.onRelease();
                                        }
                                        z2 = !EdgeEffectWrapper.isAnimating(edgeEffectWrapper.leftEffect);
                                    }
                                    if (EdgeEffectWrapper.isAnimating(edgeEffectWrapper.rightEffect) && Offset.m281getXimpl(j) > 0.0f) {
                                        orCreateRightEffect = edgeEffectWrapper.getOrCreateRightEffect();
                                        float m281getXimpl2 = Offset.m281getXimpl(j);
                                        if (orCreateRightEffect instanceof GlowEdgeEffectCompat) {
                                            orCreateRightEffect.onRelease();
                                        } else {
                                            GlowEdgeEffectCompat glowEdgeEffectCompat2 = (GlowEdgeEffectCompat) orCreateRightEffect;
                                            float f2 = glowEdgeEffectCompat2.oppositeReleaseDelta + m281getXimpl2;
                                            glowEdgeEffectCompat2.oppositeReleaseDelta = f2;
                                            if (Math.abs(f2) > glowEdgeEffectCompat2.oppositeReleaseDeltaThreshold) {
                                                glowEdgeEffectCompat2.onRelease();
                                            }
                                        }
                                        z2 = (z2 && EdgeEffectWrapper.isAnimating(edgeEffectWrapper.rightEffect)) ? false : true;
                                    }
                                    if (EdgeEffectWrapper.isAnimating(edgeEffectWrapper.topEffect) && Offset.m282getYimpl(j) < 0.0f) {
                                        orCreateTopEffect = edgeEffectWrapper.getOrCreateTopEffect();
                                        float m282getYimpl = Offset.m282getYimpl(j);
                                        if (orCreateTopEffect instanceof GlowEdgeEffectCompat) {
                                            orCreateTopEffect.onRelease();
                                        } else {
                                            GlowEdgeEffectCompat glowEdgeEffectCompat3 = (GlowEdgeEffectCompat) orCreateTopEffect;
                                            float f3 = glowEdgeEffectCompat3.oppositeReleaseDelta + m282getYimpl;
                                            glowEdgeEffectCompat3.oppositeReleaseDelta = f3;
                                            if (Math.abs(f3) > glowEdgeEffectCompat3.oppositeReleaseDeltaThreshold) {
                                                glowEdgeEffectCompat3.onRelease();
                                            }
                                        }
                                        z2 = (z2 && EdgeEffectWrapper.isAnimating(edgeEffectWrapper.topEffect)) ? false : true;
                                    }
                                    if (EdgeEffectWrapper.isAnimating(edgeEffectWrapper.bottomEffect) && Offset.m282getYimpl(j) > 0.0f) {
                                        orCreateBottomEffect = edgeEffectWrapper.getOrCreateBottomEffect();
                                        float m282getYimpl2 = Offset.m282getYimpl(j);
                                        if (orCreateBottomEffect instanceof GlowEdgeEffectCompat) {
                                            orCreateBottomEffect.onRelease();
                                        } else {
                                            GlowEdgeEffectCompat glowEdgeEffectCompat4 = (GlowEdgeEffectCompat) orCreateBottomEffect;
                                            float f4 = glowEdgeEffectCompat4.oppositeReleaseDelta + m282getYimpl2;
                                            glowEdgeEffectCompat4.oppositeReleaseDelta = f4;
                                            if (Math.abs(f4) > glowEdgeEffectCompat4.oppositeReleaseDeltaThreshold) {
                                                glowEdgeEffectCompat4.onRelease();
                                            }
                                        }
                                        z2 = (z2 && EdgeEffectWrapper.isAnimating(edgeEffectWrapper.bottomEffect)) ? false : true;
                                    }
                                    if (!z2 && !z) {
                                        z6 = false;
                                    }
                                    if (z6) {
                                        invalidateOverscroll$foundation_release();
                                    }
                                    return Offset.m285plusMKHz9U(Offset, j2);
                                }
                            }
                            z4 = true;
                            if (!z3) {
                            }
                            z = true;
                            if (EdgeEffectWrapper.isAnimating(edgeEffectWrapper.leftEffect)) {
                            }
                            z2 = false;
                            if (EdgeEffectWrapper.isAnimating(edgeEffectWrapper.rightEffect)) {
                                orCreateRightEffect = edgeEffectWrapper.getOrCreateRightEffect();
                                float m281getXimpl22 = Offset.m281getXimpl(j);
                                if (orCreateRightEffect instanceof GlowEdgeEffectCompat) {
                                }
                                if (z2) {
                                }
                            }
                            if (EdgeEffectWrapper.isAnimating(edgeEffectWrapper.topEffect)) {
                                orCreateTopEffect = edgeEffectWrapper.getOrCreateTopEffect();
                                float m282getYimpl3 = Offset.m282getYimpl(j);
                                if (orCreateTopEffect instanceof GlowEdgeEffectCompat) {
                                }
                                if (z2) {
                                }
                            }
                            if (EdgeEffectWrapper.isAnimating(edgeEffectWrapper.bottomEffect)) {
                                orCreateBottomEffect = edgeEffectWrapper.getOrCreateBottomEffect();
                                float m282getYimpl22 = Offset.m282getYimpl(j);
                                if (orCreateBottomEffect instanceof GlowEdgeEffectCompat) {
                                }
                                if (z2) {
                                }
                            }
                            if (!z2) {
                                z6 = false;
                            }
                            if (z6) {
                            }
                            return Offset.m285plusMKHz9U(Offset, j2);
                        }
                        m29pullRightk4lQ0M(m284minusMKHz9U2);
                    }
                    z3 = true;
                    if (Offset.m282getYimpl(m284minusMKHz9U2) <= 0.5f) {
                    }
                    z4 = true;
                    if (!z3) {
                    }
                    z = true;
                    if (EdgeEffectWrapper.isAnimating(edgeEffectWrapper.leftEffect)) {
                    }
                    z2 = false;
                    if (EdgeEffectWrapper.isAnimating(edgeEffectWrapper.rightEffect)) {
                    }
                    if (EdgeEffectWrapper.isAnimating(edgeEffectWrapper.topEffect)) {
                    }
                    if (EdgeEffectWrapper.isAnimating(edgeEffectWrapper.bottomEffect)) {
                    }
                    if (!z2) {
                    }
                    if (z6) {
                    }
                    return Offset.m285plusMKHz9U(Offset, j2);
                }
                z = false;
                if (EdgeEffectWrapper.isAnimating(edgeEffectWrapper.leftEffect)) {
                }
                z2 = false;
                if (EdgeEffectWrapper.isAnimating(edgeEffectWrapper.rightEffect)) {
                }
                if (EdgeEffectWrapper.isAnimating(edgeEffectWrapper.topEffect)) {
                }
                if (EdgeEffectWrapper.isAnimating(edgeEffectWrapper.bottomEffect)) {
                }
                if (!z2) {
                }
                if (z6) {
                }
                return Offset.m285plusMKHz9U(Offset, j2);
            }
            m29pullRightk4lQ0M = 0.0f;
            Offset = TsUtil.Offset(m29pullRightk4lQ0M, m27pullBottomk4lQ0M);
            if (!Offset.m279equalsimpl0(Offset, 0L)) {
            }
            long m284minusMKHz9U3 = Offset.m284minusMKHz9U(j, Offset);
            recomposer$effectJob$1$1.getClass();
            ScrollingLogic scrollingLogic22 = (ScrollingLogic) recomposer$effectJob$1$1.this$0;
            long j22 = new Offset(ScrollingLogic.m66access$performScroll3eAAhYA(scrollingLogic22, scrollingLogic22.outerStateScope, m284minusMKHz9U3, scrollingLogic22.latestScrollSource)).packedValue;
            long m284minusMKHz9U22 = Offset.m284minusMKHz9U(m284minusMKHz9U3, j22);
            if (NestedScrollSource.m403equalsimpl0(i)) {
            }
            z = false;
            if (EdgeEffectWrapper.isAnimating(edgeEffectWrapper.leftEffect)) {
            }
            z2 = false;
            if (EdgeEffectWrapper.isAnimating(edgeEffectWrapper.rightEffect)) {
            }
            if (EdgeEffectWrapper.isAnimating(edgeEffectWrapper.topEffect)) {
            }
            if (EdgeEffectWrapper.isAnimating(edgeEffectWrapper.bottomEffect)) {
            }
            if (!z2) {
            }
            if (z6) {
            }
            return Offset.m285plusMKHz9U(Offset, j22);
        }
        m27pullBottomk4lQ0M = 0.0f;
        if (Offset.m281getXimpl(j) != 0.0f) {
        }
        m29pullRightk4lQ0M = 0.0f;
        Offset = TsUtil.Offset(m29pullRightk4lQ0M, m27pullBottomk4lQ0M);
        if (!Offset.m279equalsimpl0(Offset, 0L)) {
        }
        long m284minusMKHz9U32 = Offset.m284minusMKHz9U(j, Offset);
        recomposer$effectJob$1$1.getClass();
        ScrollingLogic scrollingLogic222 = (ScrollingLogic) recomposer$effectJob$1$1.this$0;
        long j222 = new Offset(ScrollingLogic.m66access$performScroll3eAAhYA(scrollingLogic222, scrollingLogic222.outerStateScope, m284minusMKHz9U32, scrollingLogic222.latestScrollSource)).packedValue;
        long m284minusMKHz9U222 = Offset.m284minusMKHz9U(m284minusMKHz9U32, j222);
        if (NestedScrollSource.m403equalsimpl0(i)) {
        }
        z = false;
        if (EdgeEffectWrapper.isAnimating(edgeEffectWrapper.leftEffect)) {
        }
        z2 = false;
        if (EdgeEffectWrapper.isAnimating(edgeEffectWrapper.rightEffect)) {
        }
        if (EdgeEffectWrapper.isAnimating(edgeEffectWrapper.topEffect)) {
        }
        if (EdgeEffectWrapper.isAnimating(edgeEffectWrapper.bottomEffect)) {
        }
        if (!z2) {
        }
        if (z6) {
        }
        return Offset.m285plusMKHz9U(Offset, j222);
    }

    /* renamed from: displacement-F1C5BW0$foundation_release, reason: not valid java name */
    public final long m26displacementF1C5BW0$foundation_release() {
        Offset offset = this.pointerPosition;
        long m614getCenteruvyYCjk = offset != null ? offset.packedValue : FragmentManager$FragmentIntentSenderContract.m614getCenteruvyYCjk(this.containerSize);
        return TsUtil.Offset(Offset.m281getXimpl(m614getCenteruvyYCjk) / Size.m294getWidthimpl(this.containerSize), Offset.m282getYimpl(m614getCenteruvyYCjk) / Size.m292getHeightimpl(this.containerSize));
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public final Modifier getEffectModifier() {
        return this.effectModifier;
    }

    public final void invalidateOverscroll$foundation_release() {
        if (this.invalidationEnabled) {
            this.redrawSignal.setValue(Unit.INSTANCE);
        }
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public final boolean isInProgress() {
        EdgeEffectWrapper edgeEffectWrapper = this.edgeEffectWrapper;
        EdgeEffect edgeEffect = edgeEffectWrapper.topEffect;
        Api31Impl api31Impl = Api31Impl.INSTANCE;
        if (edgeEffect != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? api31Impl.getDistance(edgeEffect) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect2 = edgeEffectWrapper.bottomEffect;
        if (edgeEffect2 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? api31Impl.getDistance(edgeEffect2) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect3 = edgeEffectWrapper.leftEffect;
        if (edgeEffect3 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? api31Impl.getDistance(edgeEffect3) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect4 = edgeEffectWrapper.rightEffect;
        if (edgeEffect4 != null) {
            return (Build.VERSION.SDK_INT >= 31 ? api31Impl.getDistance(edgeEffect4) : 0.0f) != 0.0f;
        }
        return false;
    }

    /* renamed from: pullBottom-k-4lQ0M, reason: not valid java name */
    public final float m27pullBottomk4lQ0M(long j) {
        float m281getXimpl = Offset.m281getXimpl(m26displacementF1C5BW0$foundation_release());
        float m282getYimpl = Offset.m282getYimpl(j) / Size.m292getHeightimpl(this.containerSize);
        EdgeEffect orCreateBottomEffect = this.edgeEffectWrapper.getOrCreateBottomEffect();
        float f = -m282getYimpl;
        float f2 = 1 - m281getXimpl;
        int i = Build.VERSION.SDK_INT;
        Api31Impl api31Impl = Api31Impl.INSTANCE;
        if (i >= 31) {
            f = api31Impl.onPullDistance(orCreateBottomEffect, f, f2);
        } else {
            orCreateBottomEffect.onPull(f, f2);
        }
        return (i >= 31 ? api31Impl.getDistance(orCreateBottomEffect) : 0.0f) == 0.0f ? Size.m292getHeightimpl(this.containerSize) * (-f) : Offset.m282getYimpl(j);
    }

    /* renamed from: pullLeft-k-4lQ0M, reason: not valid java name */
    public final float m28pullLeftk4lQ0M(long j) {
        float m282getYimpl = Offset.m282getYimpl(m26displacementF1C5BW0$foundation_release());
        float m281getXimpl = Offset.m281getXimpl(j) / Size.m294getWidthimpl(this.containerSize);
        EdgeEffect orCreateLeftEffect = this.edgeEffectWrapper.getOrCreateLeftEffect();
        float f = 1 - m282getYimpl;
        int i = Build.VERSION.SDK_INT;
        Api31Impl api31Impl = Api31Impl.INSTANCE;
        if (i >= 31) {
            m281getXimpl = api31Impl.onPullDistance(orCreateLeftEffect, m281getXimpl, f);
        } else {
            orCreateLeftEffect.onPull(m281getXimpl, f);
        }
        return (i >= 31 ? api31Impl.getDistance(orCreateLeftEffect) : 0.0f) == 0.0f ? Size.m294getWidthimpl(this.containerSize) * m281getXimpl : Offset.m281getXimpl(j);
    }

    /* renamed from: pullRight-k-4lQ0M, reason: not valid java name */
    public final float m29pullRightk4lQ0M(long j) {
        float m282getYimpl = Offset.m282getYimpl(m26displacementF1C5BW0$foundation_release());
        float m281getXimpl = Offset.m281getXimpl(j) / Size.m294getWidthimpl(this.containerSize);
        EdgeEffect orCreateRightEffect = this.edgeEffectWrapper.getOrCreateRightEffect();
        float f = -m281getXimpl;
        int i = Build.VERSION.SDK_INT;
        Api31Impl api31Impl = Api31Impl.INSTANCE;
        if (i >= 31) {
            f = api31Impl.onPullDistance(orCreateRightEffect, f, m282getYimpl);
        } else {
            orCreateRightEffect.onPull(f, m282getYimpl);
        }
        return (i >= 31 ? api31Impl.getDistance(orCreateRightEffect) : 0.0f) == 0.0f ? Size.m294getWidthimpl(this.containerSize) * (-f) : Offset.m281getXimpl(j);
    }

    /* renamed from: pullTop-k-4lQ0M, reason: not valid java name */
    public final float m30pullTopk4lQ0M(long j) {
        float m281getXimpl = Offset.m281getXimpl(m26displacementF1C5BW0$foundation_release());
        float m282getYimpl = Offset.m282getYimpl(j) / Size.m292getHeightimpl(this.containerSize);
        EdgeEffect orCreateTopEffect = this.edgeEffectWrapper.getOrCreateTopEffect();
        int i = Build.VERSION.SDK_INT;
        Api31Impl api31Impl = Api31Impl.INSTANCE;
        if (i >= 31) {
            m282getYimpl = api31Impl.onPullDistance(orCreateTopEffect, m282getYimpl, m281getXimpl);
        } else {
            orCreateTopEffect.onPull(m282getYimpl, m281getXimpl);
        }
        return (i >= 31 ? api31Impl.getDistance(orCreateTopEffect) : 0.0f) == 0.0f ? Size.m292getHeightimpl(this.containerSize) * m282getYimpl : Offset.m282getYimpl(j);
    }

    /* renamed from: updateSize-uvyYCjk$foundation_release, reason: not valid java name */
    public final void m31updateSizeuvyYCjk$foundation_release(long j) {
        boolean m291equalsimpl0 = Size.m291equalsimpl0(this.containerSize, 0L);
        boolean m291equalsimpl02 = Size.m291equalsimpl0(j, this.containerSize);
        this.containerSize = j;
        if (!m291equalsimpl02) {
            long IntSize = IntSizeKt.IntSize(MathKt.roundToInt(Size.m294getWidthimpl(j)), MathKt.roundToInt(Size.m292getHeightimpl(j)));
            EdgeEffectWrapper edgeEffectWrapper = this.edgeEffectWrapper;
            edgeEffectWrapper.size = IntSize;
            EdgeEffect edgeEffect = edgeEffectWrapper.topEffect;
            if (edgeEffect != null) {
                edgeEffect.setSize((int) (IntSize >> 32), (int) (IntSize & 4294967295L));
            }
            EdgeEffect edgeEffect2 = edgeEffectWrapper.bottomEffect;
            if (edgeEffect2 != null) {
                edgeEffect2.setSize((int) (IntSize >> 32), (int) (IntSize & 4294967295L));
            }
            EdgeEffect edgeEffect3 = edgeEffectWrapper.leftEffect;
            if (edgeEffect3 != null) {
                edgeEffect3.setSize((int) (IntSize & 4294967295L), (int) (IntSize >> 32));
            }
            EdgeEffect edgeEffect4 = edgeEffectWrapper.rightEffect;
            if (edgeEffect4 != null) {
                edgeEffect4.setSize((int) (IntSize & 4294967295L), (int) (IntSize >> 32));
            }
            EdgeEffect edgeEffect5 = edgeEffectWrapper.topEffectNegation;
            if (edgeEffect5 != null) {
                edgeEffect5.setSize((int) (IntSize >> 32), (int) (IntSize & 4294967295L));
            }
            EdgeEffect edgeEffect6 = edgeEffectWrapper.bottomEffectNegation;
            if (edgeEffect6 != null) {
                edgeEffect6.setSize((int) (IntSize >> 32), (int) (IntSize & 4294967295L));
            }
            EdgeEffect edgeEffect7 = edgeEffectWrapper.leftEffectNegation;
            if (edgeEffect7 != null) {
                edgeEffect7.setSize((int) (IntSize & 4294967295L), (int) (IntSize >> 32));
            }
            EdgeEffect edgeEffect8 = edgeEffectWrapper.rightEffectNegation;
            if (edgeEffect8 != null) {
                edgeEffect8.setSize((int) (IntSize & 4294967295L), (int) (IntSize >> 32));
            }
        }
        if (m291equalsimpl0 || m291equalsimpl02) {
            return;
        }
        invalidateOverscroll$foundation_release();
        animateToRelease();
    }
}
