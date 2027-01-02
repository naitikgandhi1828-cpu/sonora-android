package kotlinx.coroutines;

/* loaded from: classes.dex */
public final class CompletableDeferredImpl extends JobSupport implements Deferred {
    public final boolean completeExceptionally(Throwable th) {
        return makeCompleting$kotlinx_coroutines_core(new CompletedExceptionally(th, false));
    }
}
