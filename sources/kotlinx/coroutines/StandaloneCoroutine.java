package kotlinx.coroutines;

/* loaded from: classes.dex */
public class StandaloneCoroutine extends AbstractCoroutine {
    @Override // kotlinx.coroutines.JobSupport
    public final boolean handleJobException(Throwable th) {
        JobKt.handleCoroutineException(th, this.context);
        return true;
    }
}
