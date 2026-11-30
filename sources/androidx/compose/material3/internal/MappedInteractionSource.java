package androidx.compose.material3.internal;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.loader.app.LoaderManagerImpl;
import java.util.LinkedHashMap;
import kotlinx.coroutines.flow.Flow;

/* loaded from: classes.dex */
public final class MappedInteractionSource implements InteractionSource {
    public final long delta;
    public final LoaderManagerImpl interactions;
    public final LinkedHashMap mappedPresses = new LinkedHashMap();

    public MappedInteractionSource(MutableInteractionSourceImpl mutableInteractionSourceImpl, long j) {
        this.delta = j;
        this.interactions = new LoaderManagerImpl(mutableInteractionSourceImpl.interactions, 5, this);
    }

    @Override // androidx.compose.foundation.interaction.InteractionSource
    public final Flow getInteractions() {
        return this.interactions;
    }
}
