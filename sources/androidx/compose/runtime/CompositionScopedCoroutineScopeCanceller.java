package androidx.compose.runtime;

import androidx.compose.foundation.MutationInterruptedException;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class CompositionScopedCoroutineScopeCanceller implements RememberObserver {
    public final ContextScope coroutineScope;

    public CompositionScopedCoroutineScopeCanceller(ContextScope contextScope) {
        this.coroutineScope = contextScope;
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void onAbandoned() {
        JobKt.cancel(this.coroutineScope, new MutationInterruptedException());
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void onForgotten() {
        JobKt.cancel(this.coroutineScope, new MutationInterruptedException());
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void onRemembered() {
    }
}
