package androidx.compose.material3.pulltorefresh;

import androidx.compose.animation.core.Animatable;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollNode;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.Snake;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Velocity;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.media3.extractor.ts.TsUtil;
import coil.util.Collections;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class PullToRefreshModifierNode extends DelegatingNode implements CompositionLocalConsumerModifierNode, NestedScrollConnection {
    public boolean enabled;
    public boolean isRefreshing;
    public Function0 onRefresh;
    public PullToRefreshState state;
    public float threshold;
    public final NestedScrollNode nestedScrollNode = new NestedScrollNode(this, null);
    public final ParcelableSnapshotMutableFloatState verticalOffset$delegate = AnchoredGroupPath.mutableFloatStateOf(0.0f);
    public final ParcelableSnapshotMutableFloatState distancePulled$delegate = AnchoredGroupPath.mutableFloatStateOf(0.0f);

    public PullToRefreshModifierNode(boolean z, Function0 function0, boolean z2, PullToRefreshState pullToRefreshState, float f) {
        this.isRefreshing = z;
        this.onRefresh = function0;
        this.enabled = z2;
        this.state = pullToRefreshState;
        this.threshold = f;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object animateToHidden(ContinuationImpl continuationImpl) {
        PullToRefreshModifierNode$animateToHidden$1 pullToRefreshModifierNode$animateToHidden$1;
        int i;
        if (continuationImpl instanceof PullToRefreshModifierNode$animateToHidden$1) {
            pullToRefreshModifierNode$animateToHidden$1 = (PullToRefreshModifierNode$animateToHidden$1) continuationImpl;
            int i2 = pullToRefreshModifierNode$animateToHidden$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pullToRefreshModifierNode$animateToHidden$1.label = i2 - Integer.MIN_VALUE;
                PullToRefreshModifierNode$animateToHidden$1 pullToRefreshModifierNode$animateToHidden$12 = pullToRefreshModifierNode$animateToHidden$1;
                Object obj = pullToRefreshModifierNode$animateToHidden$12.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = pullToRefreshModifierNode$animateToHidden$12.label;
                Unit unit = Unit.INSTANCE;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    PullToRefreshState pullToRefreshState = this.state;
                    pullToRefreshModifierNode$animateToHidden$12.L$0 = this;
                    pullToRefreshModifierNode$animateToHidden$12.label = 1;
                    PullToRefreshStateImpl pullToRefreshStateImpl = (PullToRefreshStateImpl) pullToRefreshState;
                    pullToRefreshStateImpl.getClass();
                    Object animateTo$default = Animatable.animateTo$default(pullToRefreshStateImpl.anim, new Float(0.0f), null, null, pullToRefreshModifierNode$animateToHidden$12, 14);
                    if (animateTo$default != coroutineSingletons) {
                        animateTo$default = unit;
                    }
                    if (animateTo$default == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    this = pullToRefreshModifierNode$animateToHidden$12.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                this.distancePulled$delegate.setFloatValue(0.0f);
                this.verticalOffset$delegate.setFloatValue(0.0f);
                return unit;
            }
        }
        pullToRefreshModifierNode$animateToHidden$1 = new PullToRefreshModifierNode$animateToHidden$1(this, continuationImpl);
        PullToRefreshModifierNode$animateToHidden$1 pullToRefreshModifierNode$animateToHidden$122 = pullToRefreshModifierNode$animateToHidden$1;
        Object obj2 = pullToRefreshModifierNode$animateToHidden$122.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = pullToRefreshModifierNode$animateToHidden$122.label;
        Unit unit2 = Unit.INSTANCE;
        if (i != 0) {
        }
        this.distancePulled$delegate.setFloatValue(0.0f);
        this.verticalOffset$delegate.setFloatValue(0.0f);
        return unit2;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object animateToThreshold(ContinuationImpl continuationImpl) {
        PullToRefreshModifierNode$animateToThreshold$1 pullToRefreshModifierNode$animateToThreshold$1;
        int i;
        if (continuationImpl instanceof PullToRefreshModifierNode$animateToThreshold$1) {
            pullToRefreshModifierNode$animateToThreshold$1 = (PullToRefreshModifierNode$animateToThreshold$1) continuationImpl;
            int i2 = pullToRefreshModifierNode$animateToThreshold$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pullToRefreshModifierNode$animateToThreshold$1.label = i2 - Integer.MIN_VALUE;
                PullToRefreshModifierNode$animateToThreshold$1 pullToRefreshModifierNode$animateToThreshold$12 = pullToRefreshModifierNode$animateToThreshold$1;
                Object obj = pullToRefreshModifierNode$animateToThreshold$12.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = pullToRefreshModifierNode$animateToThreshold$12.label;
                Unit unit = Unit.INSTANCE;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    PullToRefreshState pullToRefreshState = this.state;
                    pullToRefreshModifierNode$animateToThreshold$12.L$0 = this;
                    pullToRefreshModifierNode$animateToThreshold$12.label = 1;
                    PullToRefreshStateImpl pullToRefreshStateImpl = (PullToRefreshStateImpl) pullToRefreshState;
                    pullToRefreshStateImpl.getClass();
                    Object animateTo$default = Animatable.animateTo$default(pullToRefreshStateImpl.anim, new Float(1.0f), null, null, pullToRefreshModifierNode$animateToThreshold$12, 14);
                    if (animateTo$default != coroutineSingletons) {
                        animateTo$default = unit;
                    }
                    if (animateTo$default == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    this = pullToRefreshModifierNode$animateToThreshold$12.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                this.distancePulled$delegate.setFloatValue(this.getThresholdPx());
                this.verticalOffset$delegate.setFloatValue(this.getThresholdPx());
                return unit;
            }
        }
        pullToRefreshModifierNode$animateToThreshold$1 = new PullToRefreshModifierNode$animateToThreshold$1(this, continuationImpl);
        PullToRefreshModifierNode$animateToThreshold$1 pullToRefreshModifierNode$animateToThreshold$122 = pullToRefreshModifierNode$animateToThreshold$1;
        Object obj2 = pullToRefreshModifierNode$animateToThreshold$122.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = pullToRefreshModifierNode$animateToThreshold$122.label;
        Unit unit2 = Unit.INSTANCE;
        if (i != 0) {
        }
        this.distancePulled$delegate.setFloatValue(this.getThresholdPx());
        this.verticalOffset$delegate.setFloatValue(this.getThresholdPx());
        return unit2;
    }

    /* renamed from: consumeAvailableOffset-MK-Hz9U, reason: not valid java name */
    public final long m236consumeAvailableOffsetMKHz9U(long j) {
        float floatValue;
        float thresholdPx;
        if (this.isRefreshing) {
            floatValue = 0.0f;
        } else {
            ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = this.distancePulled$delegate;
            float coerceAtLeast = Collections.coerceAtLeast(Offset.m282getYimpl(j) + parcelableSnapshotMutableFloatState.getFloatValue(), 0.0f);
            floatValue = coerceAtLeast - parcelableSnapshotMutableFloatState.getFloatValue();
            parcelableSnapshotMutableFloatState.setFloatValue(coerceAtLeast);
            if (parcelableSnapshotMutableFloatState.getFloatValue() * 0.5f <= getThresholdPx()) {
                thresholdPx = parcelableSnapshotMutableFloatState.getFloatValue() * 0.5f;
            } else {
                float coerceIn = Collections.coerceIn(Math.abs((parcelableSnapshotMutableFloatState.getFloatValue() * 0.5f) / getThresholdPx()) - 1.0f, 0.0f, 2.0f);
                thresholdPx = getThresholdPx() + (getThresholdPx() * (coerceIn - (((float) Math.pow(coerceIn, 2)) / 4)));
            }
            this.verticalOffset$delegate.setFloatValue(thresholdPx);
        }
        return TsUtil.Offset(0.0f, floatValue);
    }

    public final int getThresholdPx() {
        return ((Density) Snake.currentValueOf(this, CompositionLocalsKt.LocalDensity)).mo53roundToPx0680j_4(this.threshold);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        delegate(this.nestedScrollNode);
        JobKt.launch$default(getCoroutineScope(), null, null, new PullToRefreshModifierNode$onAttach$1(this, null), 3);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostScroll-DzOQY0M */
    public final long mo65onPostScrollDzOQY0M(int i, long j, long j2) {
        if (((PullToRefreshStateImpl) this.state).anim.isRunning() || !this.enabled || !NestedScrollSource.m403equalsimpl0(i)) {
            return 0L;
        }
        long m236consumeAvailableOffsetMKHz9U = m236consumeAvailableOffsetMKHz9U(j2);
        JobKt.launch$default(getCoroutineScope(), null, null, new PullToRefreshModifierNode$onPostScroll$1(this, null), 3);
        return m236consumeAvailableOffsetMKHz9U;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreFling-QWom1Mo */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo222onPreFlingQWom1Mo(long j, Continuation continuation) {
        PullToRefreshModifierNode$onPreFling$1 pullToRefreshModifierNode$onPreFling$1;
        int i;
        if (continuation instanceof PullToRefreshModifierNode$onPreFling$1) {
            pullToRefreshModifierNode$onPreFling$1 = (PullToRefreshModifierNode$onPreFling$1) continuation;
            int i2 = pullToRefreshModifierNode$onPreFling$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pullToRefreshModifierNode$onPreFling$1.label = i2 - Integer.MIN_VALUE;
                Object obj = pullToRefreshModifierNode$onPreFling$1.result;
                Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = pullToRefreshModifierNode$onPreFling$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    float m597getYimpl = Velocity.m597getYimpl(j);
                    pullToRefreshModifierNode$onPreFling$1.label = 1;
                    obj = onRelease(m597getYimpl, pullToRefreshModifierNode$onPreFling$1);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return new Velocity(FragmentManager$FragmentIntentSenderContract.Velocity(0.0f, ((Number) obj).floatValue()));
            }
        }
        pullToRefreshModifierNode$onPreFling$1 = new PullToRefreshModifierNode$onPreFling$1(this, (ContinuationImpl) continuation);
        Object obj3 = pullToRefreshModifierNode$onPreFling$1.result;
        Object obj22 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = pullToRefreshModifierNode$onPreFling$1.label;
        if (i != 0) {
        }
        return new Velocity(FragmentManager$FragmentIntentSenderContract.Velocity(0.0f, ((Number) obj3).floatValue()));
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreScroll-OzD1aCk */
    public final long mo208onPreScrollOzD1aCk(long j, int i) {
        if (!((PullToRefreshStateImpl) this.state).anim.isRunning() && this.enabled && NestedScrollSource.m403equalsimpl0(i) && Offset.m282getYimpl(j) < 0.0f) {
            return m236consumeAvailableOffsetMKHz9U(j);
        }
        return 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onRelease(float f, ContinuationImpl continuationImpl) {
        PullToRefreshModifierNode$onRelease$1 pullToRefreshModifierNode$onRelease$1;
        int i;
        if (continuationImpl instanceof PullToRefreshModifierNode$onRelease$1) {
            pullToRefreshModifierNode$onRelease$1 = (PullToRefreshModifierNode$onRelease$1) continuationImpl;
            int i2 = pullToRefreshModifierNode$onRelease$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pullToRefreshModifierNode$onRelease$1.label = i2 - Integer.MIN_VALUE;
                Object obj = pullToRefreshModifierNode$onRelease$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = pullToRefreshModifierNode$onRelease$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.isRefreshing) {
                        return new Float(0.0f);
                    }
                    if (this.distancePulled$delegate.getFloatValue() * 0.5f > getThresholdPx()) {
                        pullToRefreshModifierNode$onRelease$1.L$0 = this;
                        pullToRefreshModifierNode$onRelease$1.F$0 = f;
                        pullToRefreshModifierNode$onRelease$1.label = 1;
                        if (animateToThreshold(pullToRefreshModifierNode$onRelease$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        this.onRefresh.invoke();
                    } else {
                        pullToRefreshModifierNode$onRelease$1.L$0 = this;
                        pullToRefreshModifierNode$onRelease$1.F$0 = f;
                        pullToRefreshModifierNode$onRelease$1.label = 2;
                        if (animateToHidden(pullToRefreshModifierNode$onRelease$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                } else if (i == 1) {
                    f = pullToRefreshModifierNode$onRelease$1.F$0;
                    this = pullToRefreshModifierNode$onRelease$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    this.onRefresh.invoke();
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    f = pullToRefreshModifierNode$onRelease$1.F$0;
                    this = pullToRefreshModifierNode$onRelease$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                if (this.distancePulled$delegate.getFloatValue() != 0.0f || f < 0.0f) {
                    f = 0.0f;
                }
                this.distancePulled$delegate.setFloatValue(0.0f);
                return new Float(f);
            }
        }
        pullToRefreshModifierNode$onRelease$1 = new PullToRefreshModifierNode$onRelease$1(this, continuationImpl);
        Object obj2 = pullToRefreshModifierNode$onRelease$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = pullToRefreshModifierNode$onRelease$1.label;
        if (i != 0) {
        }
        if (this.distancePulled$delegate.getFloatValue() != 0.0f) {
        }
        f = 0.0f;
        this.distancePulled$delegate.setFloatValue(0.0f);
        return new Float(f);
    }
}
