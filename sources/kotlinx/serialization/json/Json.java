package kotlinx.serialization.json;

import coil.memory.RealWeakMemoryCache;
import coil.request.RequestService;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.internal.CharArrayPool;
import kotlinx.serialization.json.internal.StreamingJsonDecoder;
import kotlinx.serialization.json.internal.StringJsonLexerWithComments;
import kotlinx.serialization.json.internal.WriteMode;
import kotlinx.serialization.json.internal.WriteModeKt;
import kotlinx.serialization.modules.SerializersModuleKt;
import okhttp3.Dispatcher;
import okio.Path;

/* loaded from: classes.dex */
public abstract class Json {
    public static final Default Default = new Default(new JsonConfiguration(false, false, false, false, false, true, "    ", false, false, "type", false, true, false, false, false, ClassDiscriminatorMode.POLYMORPHIC), SerializersModuleKt.EmptySerializersModule);
    public final RequestService _schemaCache = new RequestService(12);
    public final JsonConfiguration configuration;
    public final Path.Companion serializersModule;

    public final class Default extends Json {
    }

    public Json(JsonConfiguration jsonConfiguration, Path.Companion companion) {
        this.configuration = jsonConfiguration;
        this.serializersModule = companion;
    }

    public final Object decodeFromString(String source, KSerializer deserializer) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        Intrinsics.checkNotNullParameter(source, "string");
        Intrinsics.checkNotNullParameter(this, "json");
        Intrinsics.checkNotNullParameter(source, "source");
        Dispatcher dispatcher = !this.configuration.allowComments ? new Dispatcher(source) : new StringJsonLexerWithComments(source);
        Object decodeSerializableValue$1 = new StreamingJsonDecoder(this, WriteMode.OBJ, dispatcher, deserializer.getDescriptor()).decodeSerializableValue$1(deserializer);
        if (dispatcher.consumeNextToken() == 10) {
            return decodeSerializableValue$1;
        }
        Dispatcher.fail$default(dispatcher, "Expected EOF after parsing, but had " + ((String) dispatcher.runningSyncCalls).charAt(dispatcher.maxRequestsPerHost - 1) + " instead", 0, null, 6);
        throw null;
    }

    public final String encodeToString(KSerializer serializer, Object obj) {
        char[] cArr;
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        RealWeakMemoryCache realWeakMemoryCache = new RealWeakMemoryCache(9);
        CharArrayPool charArrayPool = CharArrayPool.INSTANCE;
        synchronized (charArrayPool) {
            ArrayDeque arrayDeque = charArrayPool.arrays;
            cArr = null;
            char[] cArr2 = (char[]) (arrayDeque.isEmpty() ? null : arrayDeque.removeLast());
            if (cArr2 != null) {
                charArrayPool.charsTotal -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        realWeakMemoryCache.cache = cArr;
        try {
            WriteModeKt.encodeByWriter(this, realWeakMemoryCache, serializer, obj);
            return realWeakMemoryCache.toString();
        } finally {
            realWeakMemoryCache.release();
        }
    }
}
