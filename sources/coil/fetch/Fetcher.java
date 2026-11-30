package coil.fetch;

import coil.request.Options;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public interface Fetcher {

    public interface Factory {
        Fetcher create(Object obj, Options options);
    }

    Object fetch(Continuation continuation);
}
