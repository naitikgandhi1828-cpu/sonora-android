package androidx.compose.foundation.gestures;

import androidx.compose.ui.unit.Density;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.sync.MutexImpl;

/* loaded from: classes.dex */
public final class PressGestureScopeImpl implements Density {
    public final /* synthetic */ Density $$delegate_0;
    public boolean isCanceled;
    public boolean isReleased;
    public final MutexImpl mutex = new MutexImpl(false);

    public PressGestureScopeImpl(Density density) {
        this.$$delegate_0 = density;
    }

    @Override // androidx.compose.ui.unit.Density
    public final float getDensity() {
        return this.$$delegate_0.getDensity();
    }

    @Override // androidx.compose.ui.unit.Density
    public final float getFontScale() {
        return this.$$delegate_0.getFontScale();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object reset(ContinuationImpl continuationImpl) {
        PressGestureScopeImpl$reset$1 pressGestureScopeImpl$reset$1;
        int i;
        if (continuationImpl instanceof PressGestureScopeImpl$reset$1) {
            pressGestureScopeImpl$reset$1 = (PressGestureScopeImpl$reset$1) continuationImpl;
            int i2 = pressGestureScopeImpl$reset$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pressGestureScopeImpl$reset$1.label = i2 - Integer.MIN_VALUE;
                Object obj = pressGestureScopeImpl$reset$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = pressGestureScopeImpl$reset$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    pressGestureScopeImpl$reset$1.L$0 = this;
                    pressGestureScopeImpl$reset$1.label = 1;
                    if (this.mutex.lock(null, pressGestureScopeImpl$reset$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    this = pressGestureScopeImpl$reset$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                this.isReleased = false;
                this.isCanceled = false;
                return Unit.INSTANCE;
            }
        }
        pressGestureScopeImpl$reset$1 = new PressGestureScopeImpl$reset$1(this, continuationImpl);
        Object obj2 = pressGestureScopeImpl$reset$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = pressGestureScopeImpl$reset$1.label;
        if (i != 0) {
        }
        this.isReleased = false;
        this.isCanceled = false;
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: roundToPx-0680j_4, reason: not valid java name */
    public final int mo53roundToPx0680j_4(float f) {
        return this.$$delegate_0.mo53roundToPx0680j_4(f);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toDp-GaN1DYA, reason: not valid java name */
    public final float mo54toDpGaN1DYA(long j) {
        return this.$$delegate_0.mo54toDpGaN1DYA(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toDp-u2uoSUM, reason: not valid java name */
    public final float mo55toDpu2uoSUM(float f) {
        return this.$$delegate_0.mo55toDpu2uoSUM(f);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toDpSize-k-rfVVM, reason: not valid java name */
    public final long mo57toDpSizekrfVVM(long j) {
        return this.$$delegate_0.mo57toDpSizekrfVVM(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toPx--R2X_6o, reason: not valid java name */
    public final float mo58toPxR2X_6o(long j) {
        return this.$$delegate_0.mo58toPxR2X_6o(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toPx-0680j_4, reason: not valid java name */
    public final float mo59toPx0680j_4(float f) {
        return this.$$delegate_0.mo59toPx0680j_4(f);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toSize-XkaWNTQ, reason: not valid java name */
    public final long mo60toSizeXkaWNTQ(long j) {
        return this.$$delegate_0.mo60toSizeXkaWNTQ(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toSp-0xMU5do, reason: not valid java name */
    public final long mo61toSp0xMU5do(float f) {
        return this.$$delegate_0.mo61toSp0xMU5do(f);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toSp-kPz2Gy4, reason: not valid java name */
    public final long mo62toSpkPz2Gy4(float f) {
        return this.$$delegate_0.mo62toSpkPz2Gy4(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object tryAwaitRelease(ContinuationImpl continuationImpl) {
        PressGestureScopeImpl$tryAwaitRelease$1 pressGestureScopeImpl$tryAwaitRelease$1;
        int i;
        if (continuationImpl instanceof PressGestureScopeImpl$tryAwaitRelease$1) {
            pressGestureScopeImpl$tryAwaitRelease$1 = (PressGestureScopeImpl$tryAwaitRelease$1) continuationImpl;
            int i2 = pressGestureScopeImpl$tryAwaitRelease$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pressGestureScopeImpl$tryAwaitRelease$1.label = i2 - Integer.MIN_VALUE;
                Object obj = pressGestureScopeImpl$tryAwaitRelease$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = pressGestureScopeImpl$tryAwaitRelease$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!this.isReleased && !this.isCanceled) {
                        pressGestureScopeImpl$tryAwaitRelease$1.L$0 = this;
                        pressGestureScopeImpl$tryAwaitRelease$1.label = 1;
                        if (this.mutex.lock(null, pressGestureScopeImpl$tryAwaitRelease$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    return Boolean.valueOf(this.isReleased);
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = pressGestureScopeImpl$tryAwaitRelease$1.L$0;
                ResultKt.throwOnFailure(obj);
                this.mutex.unlock(null);
                return Boolean.valueOf(this.isReleased);
            }
        }
        pressGestureScopeImpl$tryAwaitRelease$1 = new PressGestureScopeImpl$tryAwaitRelease$1(this, continuationImpl);
        Object obj2 = pressGestureScopeImpl$tryAwaitRelease$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = pressGestureScopeImpl$tryAwaitRelease$1.label;
        if (i != 0) {
        }
        this.mutex.unlock(null);
        return Boolean.valueOf(this.isReleased);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toDp-u2uoSUM, reason: not valid java name */
    public final float mo56toDpu2uoSUM(int i) {
        return this.$$delegate_0.mo56toDpu2uoSUM(i);
    }
}
