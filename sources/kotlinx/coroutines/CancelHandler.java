package kotlinx.coroutines;

/* loaded from: classes.dex */
public interface CancelHandler extends NotCompleted {
    void invoke(Throwable th);
}
