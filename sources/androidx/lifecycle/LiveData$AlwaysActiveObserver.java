package androidx.lifecycle;

/* loaded from: classes.dex */
public final class LiveData$AlwaysActiveObserver extends LiveData$ObserverWrapper {
    @Override // androidx.lifecycle.LiveData$ObserverWrapper
    public final boolean shouldBeActive() {
        return true;
    }
}
