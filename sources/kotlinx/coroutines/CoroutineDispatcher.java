package kotlinx.coroutines;

import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.InlineList;
import kotlinx.coroutines.internal.LimitedDispatcher;
import kotlinx.serialization.json.JsonObject$$ExternalSyntheticLambda0;

/* loaded from: classes.dex */
public abstract class CoroutineDispatcher extends AbstractCoroutineContextElement implements ContinuationInterceptor {
    public static final Key Key = new Key(ContinuationInterceptor.Key.$$INSTANCE, new JsonObject$$ExternalSyntheticLambda0(17));

    public final class Key implements CoroutineContext.Key {
        public final Function1 safeCast;
        public final CoroutineContext.Key topmostKey;

        public Key(CoroutineContext.Key baseKey, Function1 function1) {
            Intrinsics.checkNotNullParameter(baseKey, "baseKey");
            this.safeCast = function1;
            this.topmostKey = baseKey instanceof Key ? ((Key) baseKey).topmostKey : baseKey;
        }
    }

    public CoroutineDispatcher() {
        super(ContinuationInterceptor.Key.$$INSTANCE);
    }

    public abstract void dispatch(CoroutineContext coroutineContext, Runnable runnable);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // kotlin.coroutines.AbstractCoroutineContextElement, kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element get(CoroutineContext.Key key) {
        ?? r3;
        Intrinsics.checkNotNullParameter(key, "key");
        if (key instanceof Key) {
            Key key2 = (Key) key;
            CoroutineContext.Key key3 = this.key;
            if (key3 != key2 && key2.topmostKey != key3) {
                return null;
            }
            CoroutineContext.Element element = (CoroutineContext.Element) key2.safeCast.invoke(this);
            r3 = element;
            if (element == null) {
                return null;
            }
        } else {
            this = this;
            if (ContinuationInterceptor.Key.$$INSTANCE != key) {
                r3 = 0;
            }
        }
        return r3;
    }

    public boolean isDispatchNeeded(CoroutineContext coroutineContext) {
        return !(this instanceof Unconfined);
    }

    public CoroutineDispatcher limitedParallelism(String str, int i) {
        InlineList.checkParallelism(i);
        return new LimitedDispatcher(this, i, str);
    }

    @Override // kotlin.coroutines.AbstractCoroutineContextElement, kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(CoroutineContext.Key key) {
        Intrinsics.checkNotNullParameter(key, "key");
        boolean z = key instanceof Key;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        if (z) {
            Key key2 = (Key) key;
            CoroutineContext.Key key3 = this.key;
            if ((key3 != key2 && key2.topmostKey != key3) || ((CoroutineContext.Element) key2.safeCast.invoke(this)) == null) {
                return this;
            }
        } else if (ContinuationInterceptor.Key.$$INSTANCE != key) {
            return this;
        }
        return emptyCoroutineContext;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + JobKt.getHexAddress(this);
    }
}
