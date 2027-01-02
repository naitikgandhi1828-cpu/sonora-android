package kotlinx.serialization.json;

import kotlinx.serialization.KSerializer;

/* loaded from: classes.dex */
public abstract class JsonElement {
    public static final Companion Companion = new Companion();

    public final class Companion {
        public final KSerializer serializer() {
            return JsonElementSerializer.INSTANCE;
        }
    }
}
