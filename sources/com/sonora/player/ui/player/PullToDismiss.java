package com.sonora.player.ui.player;

import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.unit.Velocity;
import androidx.media3.extractor.ts.TsUtil;
import coil.util.Contexts;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda4;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* loaded from: classes.dex */
public final class PullToDismiss implements NestedScrollConnection {
    public boolean closing;
    public final float density;
    public final boolean handOver;
    public float height;
    public final ParcelableSnapshotMutableFloatState offset$delegate = AnchoredGroupPath.mutableFloatStateOf(0.0f);
    public final MenusKt$$ExternalSyntheticLambda4 onDismiss;

    public PullToDismiss(float f, boolean z, MenusKt$$ExternalSyntheticLambda4 menusKt$$ExternalSyntheticLambda4) {
        this.density = f;
        this.handOver = z;
        this.onDismiss = menusKt$$ExternalSyntheticLambda4;
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostScroll-DzOQY0M */
    public final long mo65onPostScrollDzOQY0M(int i, long j, long j2) {
        if (!NestedScrollSource.m403equalsimpl0(i) || this.closing || Offset.m282getYimpl(j2) <= 0.0f) {
            return 0L;
        }
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = this.offset$delegate;
        parcelableSnapshotMutableFloatState.setFloatValue(Offset.m282getYimpl(j2) + parcelableSnapshotMutableFloatState.getFloatValue());
        return TsUtil.Offset(0.0f, Offset.m282getYimpl(j2));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreFling-QWom1Mo */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo222onPreFlingQWom1Mo(long j, Continuation continuation) {
        PullToDismiss$onPreFling$1 pullToDismiss$onPreFling$1;
        int i;
        if (continuation instanceof PullToDismiss$onPreFling$1) {
            pullToDismiss$onPreFling$1 = (PullToDismiss$onPreFling$1) continuation;
            int i2 = pullToDismiss$onPreFling$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pullToDismiss$onPreFling$1.label = i2 - Integer.MIN_VALUE;
                PullToDismiss$onPreFling$1 pullToDismiss$onPreFling$12 = pullToDismiss$onPreFling$1;
                Object obj = pullToDismiss$onPreFling$12.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = pullToDismiss$onPreFling$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = this.offset$delegate;
                    if (parcelableSnapshotMutableFloatState.getFloatValue() <= 0.0f || this.closing) {
                        return new Velocity(0L);
                    }
                    float floatValue = parcelableSnapshotMutableFloatState.getFloatValue();
                    float f = this.density;
                    float f2 = floatValue / f;
                    float m597getYimpl = Velocity.m597getYimpl(j) / f;
                    if (f2 > 140.0f || (f2 > 24.0f && m597getYimpl > 900.0f)) {
                        this.closing = true;
                        if (this.handOver) {
                            this.onDismiss.invoke();
                            return new Velocity(j);
                        }
                        float max = Math.max(this.height, parcelableSnapshotMutableFloatState.getFloatValue());
                        float floatValue2 = parcelableSnapshotMutableFloatState.getFloatValue();
                        TweenSpec tween$default = AnimatableKt.tween$default(220, 0, null, 6);
                        PullToDismiss$$ExternalSyntheticLambda0 pullToDismiss$$ExternalSyntheticLambda0 = new PullToDismiss$$ExternalSyntheticLambda0(this, 0);
                        pullToDismiss$onPreFling$12.L$0 = this;
                        pullToDismiss$onPreFling$12.J$0 = j;
                        pullToDismiss$onPreFling$12.label = 1;
                        if (AnimatableKt.animate$default(floatValue2, max, tween$default, pullToDismiss$$ExternalSyntheticLambda0, pullToDismiss$onPreFling$12, 4) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        this.onDismiss.invoke();
                    } else {
                        float floatValue3 = parcelableSnapshotMutableFloatState.getFloatValue();
                        SpringSpec swiftSpring = Contexts.swiftSpring(0.35d, 0.85d, new Float(0.5f));
                        PullToDismiss$$ExternalSyntheticLambda0 pullToDismiss$$ExternalSyntheticLambda02 = new PullToDismiss$$ExternalSyntheticLambda0(this, 1);
                        pullToDismiss$onPreFling$12.J$0 = j;
                        pullToDismiss$onPreFling$12.label = 2;
                        if (AnimatableKt.animate$default(floatValue3, 0.0f, swiftSpring, pullToDismiss$$ExternalSyntheticLambda02, pullToDismiss$onPreFling$12, 4) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                } else if (i == 1) {
                    j = pullToDismiss$onPreFling$12.J$0;
                    this = pullToDismiss$onPreFling$12.L$0;
                    ResultKt.throwOnFailure(obj);
                    this.onDismiss.invoke();
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j = pullToDismiss$onPreFling$12.J$0;
                    ResultKt.throwOnFailure(obj);
                }
                return new Velocity(j);
            }
        }
        pullToDismiss$onPreFling$1 = new PullToDismiss$onPreFling$1(this, (ContinuationImpl) continuation);
        PullToDismiss$onPreFling$1 pullToDismiss$onPreFling$122 = pullToDismiss$onPreFling$1;
        Object obj2 = pullToDismiss$onPreFling$122.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = pullToDismiss$onPreFling$122.label;
        if (i != 0) {
        }
        return new Velocity(j);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreScroll-OzD1aCk */
    public final long mo208onPreScrollOzD1aCk(long j, int i) {
        if (!NestedScrollSource.m403equalsimpl0(i) || this.closing) {
            return 0L;
        }
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = this.offset$delegate;
        if (parcelableSnapshotMutableFloatState.getFloatValue() <= 0.0f || Offset.m282getYimpl(j) >= 0.0f) {
            return 0L;
        }
        float max = Math.max(0.0f, Offset.m282getYimpl(j) + parcelableSnapshotMutableFloatState.getFloatValue());
        float floatValue = max - parcelableSnapshotMutableFloatState.getFloatValue();
        parcelableSnapshotMutableFloatState.setFloatValue(max);
        return TsUtil.Offset(0.0f, floatValue);
    }
}
