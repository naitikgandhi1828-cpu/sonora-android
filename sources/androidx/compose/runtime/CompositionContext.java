package androidx.compose.runtime;

import androidx.compose.runtime.internal.ComposableLambdaImpl;
import java.util.Set;
import kotlin.coroutines.CoroutineContext;

/* loaded from: classes.dex */
public abstract class CompositionContext {
    public abstract void composeInitial$runtime_release(CompositionImpl compositionImpl, ComposableLambdaImpl composableLambdaImpl);

    public void doneComposing$runtime_release() {
    }

    public abstract boolean getCollectingCallByInformation$runtime_release();

    public abstract boolean getCollectingParameterInformation$runtime_release();

    public abstract boolean getCollectingSourceInformation$runtime_release();

    public PersistentCompositionLocalMap getCompositionLocalScope$runtime_release() {
        return CompositionContextKt.EmptyPersistentCompositionLocalMap;
    }

    public abstract int getCompoundHashKey$runtime_release();

    public abstract CoroutineContext getEffectCoroutineContext();

    public abstract void invalidate$runtime_release(CompositionImpl compositionImpl);

    public abstract void recordInspectionTable$runtime_release(Set set);

    public void registerComposer$runtime_release(ComposerImpl composerImpl) {
    }

    public abstract void reportRemovedComposition$runtime_release(CompositionImpl compositionImpl);

    public void startComposing$runtime_release() {
    }

    public void unregisterComposer$runtime_release(ComposerImpl composerImpl) {
    }

    public abstract void unregisterComposition$runtime_release(CompositionImpl compositionImpl);
}
