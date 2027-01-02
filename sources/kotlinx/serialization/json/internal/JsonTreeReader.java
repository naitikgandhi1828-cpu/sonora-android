package kotlinx.serialization.json.internal;

import java.net.UnknownServiceException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.DeepRecursiveScopeImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.comparisons.NaturalOrderComparator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonLiteral;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.CipherSuite;
import okhttp3.CipherSuite$Companion$ORDER_BY_NAME$1;
import okhttp3.ConnectionSpec;
import okhttp3.Dispatcher;
import okhttp3.internal.Util;

/* loaded from: classes.dex */
public final class JsonTreeReader {
    public boolean isLenient;
    public final Object lexer;
    public int stackDepth;
    public boolean trailingCommaAllowed;

    public JsonTreeReader(JsonConfiguration jsonConfiguration, Dispatcher dispatcher) {
        this.lexer = dispatcher;
        this.isLenient = jsonConfiguration.isLenient;
        this.trailingCommaAllowed = jsonConfiguration.allowTrailingComma;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$readObject(JsonTreeReader jsonTreeReader, DeepRecursiveScopeImpl deepRecursiveScopeImpl, BaseContinuationImpl baseContinuationImpl) {
        JsonTreeReader$readObject$2 jsonTreeReader$readObject$2;
        int i;
        byte consumeNextToken;
        LinkedHashMap linkedHashMap;
        Dispatcher dispatcher;
        LinkedHashMap linkedHashMap2;
        JsonTreeReader jsonTreeReader2;
        byte b;
        jsonTreeReader.getClass();
        if (baseContinuationImpl instanceof JsonTreeReader$readObject$2) {
            jsonTreeReader$readObject$2 = (JsonTreeReader$readObject$2) baseContinuationImpl;
            int i2 = jsonTreeReader$readObject$2.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jsonTreeReader$readObject$2.label = i2 - Integer.MIN_VALUE;
                Object obj = jsonTreeReader$readObject$2.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = jsonTreeReader$readObject$2.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Dispatcher dispatcher2 = (Dispatcher) jsonTreeReader.lexer;
                    consumeNextToken = dispatcher2.consumeNextToken((byte) 6);
                    if (dispatcher2.peekNextToken() == 4) {
                        Dispatcher.fail$default(dispatcher2, "Unexpected leading comma", 0, null, 6);
                        throw null;
                    }
                    linkedHashMap = new LinkedHashMap();
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    String str = jsonTreeReader$readObject$2.L$3;
                    linkedHashMap2 = jsonTreeReader$readObject$2.L$2;
                    jsonTreeReader2 = jsonTreeReader$readObject$2.L$1;
                    DeepRecursiveScopeImpl deepRecursiveScopeImpl2 = jsonTreeReader$readObject$2.L$0;
                    ResultKt.throwOnFailure(obj);
                    linkedHashMap2.put(str, (JsonElement) obj);
                    b = ((Dispatcher) jsonTreeReader2.lexer).consumeNextToken();
                    if (b != 4) {
                        if (b != 7) {
                            Dispatcher.fail$default((Dispatcher) jsonTreeReader2.lexer, "Expected end of the object or comma", 0, null, 6);
                            throw null;
                        }
                        Dispatcher dispatcher3 = (Dispatcher) jsonTreeReader2.lexer;
                        if (b != 6) {
                            dispatcher3.consumeNextToken((byte) 7);
                        } else if (b == 4) {
                            if (!jsonTreeReader2.trailingCommaAllowed) {
                                WriteModeKt.invalidTrailingComma(dispatcher3, "object");
                                throw null;
                            }
                            dispatcher3.consumeNextToken((byte) 7);
                        }
                        return new JsonObject(linkedHashMap2);
                    }
                    linkedHashMap = linkedHashMap2;
                    deepRecursiveScopeImpl = deepRecursiveScopeImpl2;
                    consumeNextToken = b;
                    jsonTreeReader = jsonTreeReader2;
                }
                dispatcher = (Dispatcher) jsonTreeReader.lexer;
                if (dispatcher.canConsumeValue()) {
                    linkedHashMap2 = linkedHashMap;
                    byte b2 = consumeNextToken;
                    jsonTreeReader2 = jsonTreeReader;
                    b = b2;
                    Dispatcher dispatcher32 = (Dispatcher) jsonTreeReader2.lexer;
                    if (b != 6) {
                    }
                    return new JsonObject(linkedHashMap2);
                }
                String consumeStringLenient = jsonTreeReader.isLenient ? dispatcher.consumeStringLenient() : dispatcher.consumeString();
                dispatcher.consumeNextToken((byte) 5);
                jsonTreeReader$readObject$2.L$0 = deepRecursiveScopeImpl;
                jsonTreeReader$readObject$2.L$1 = jsonTreeReader;
                jsonTreeReader$readObject$2.L$2 = linkedHashMap;
                jsonTreeReader$readObject$2.L$3 = consumeStringLenient;
                jsonTreeReader$readObject$2.label = 1;
                deepRecursiveScopeImpl.getClass();
                deepRecursiveScopeImpl.cont = jsonTreeReader$readObject$2;
                return coroutineSingletons;
            }
        }
        jsonTreeReader$readObject$2 = new JsonTreeReader$readObject$2(jsonTreeReader, baseContinuationImpl);
        Object obj2 = jsonTreeReader$readObject$2.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = jsonTreeReader$readObject$2.label;
        if (i != 0) {
        }
        dispatcher = (Dispatcher) jsonTreeReader.lexer;
        if (dispatcher.canConsumeValue()) {
        }
    }

    public ConnectionSpec configureSecureSocket(SSLSocket sSLSocket) {
        ConnectionSpec connectionSpec;
        int i;
        boolean z;
        String[] cipherSuitesIntersection;
        String[] tlsVersionsIntersection;
        int i2 = this.stackDepth;
        List list = (List) this.lexer;
        int size = list.size();
        while (true) {
            if (i2 >= size) {
                connectionSpec = null;
                break;
            }
            connectionSpec = (ConnectionSpec) list.get(i2);
            if (connectionSpec.isCompatible(sSLSocket)) {
                this.stackDepth = i2 + 1;
                break;
            }
            i2++;
        }
        if (connectionSpec == null) {
            StringBuilder sb = new StringBuilder("Unable to find acceptable protocols. isFallback=");
            sb.append(this.trailingCommaAllowed);
            sb.append(", modes=");
            sb.append(list);
            sb.append(", supported protocols=");
            String[] enabledProtocols = sSLSocket.getEnabledProtocols();
            Intrinsics.checkNotNull(enabledProtocols);
            String arrays = Arrays.toString(enabledProtocols);
            Intrinsics.checkNotNullExpressionValue(arrays, "toString(this)");
            sb.append(arrays);
            throw new UnknownServiceException(sb.toString());
        }
        int i3 = this.stackDepth;
        int size2 = list.size();
        while (true) {
            i = 0;
            if (i3 >= size2) {
                z = false;
                break;
            }
            if (((ConnectionSpec) list.get(i3)).isCompatible(sSLSocket)) {
                z = true;
                break;
            }
            i3++;
        }
        this.isLenient = z;
        boolean z2 = this.trailingCommaAllowed;
        String[] strArr = connectionSpec.cipherSuitesAsString;
        if (strArr != null) {
            String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
            Intrinsics.checkNotNullExpressionValue(enabledCipherSuites, "sslSocket.enabledCipherSuites");
            cipherSuitesIntersection = Util.intersect(enabledCipherSuites, strArr, CipherSuite.ORDER_BY_NAME);
        } else {
            cipherSuitesIntersection = sSLSocket.getEnabledCipherSuites();
        }
        String[] strArr2 = connectionSpec.tlsVersionsAsString;
        if (strArr2 != null) {
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            Intrinsics.checkNotNullExpressionValue(enabledProtocols2, "sslSocket.enabledProtocols");
            tlsVersionsIntersection = Util.intersect(enabledProtocols2, strArr2, NaturalOrderComparator.INSTANCE);
        } else {
            tlsVersionsIntersection = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        Intrinsics.checkNotNullExpressionValue(supportedCipherSuites, "supportedCipherSuites");
        CipherSuite$Companion$ORDER_BY_NAME$1 cipherSuite$Companion$ORDER_BY_NAME$1 = CipherSuite.ORDER_BY_NAME;
        byte[] bArr = Util.EMPTY_BYTE_ARRAY;
        int length = supportedCipherSuites.length;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            }
            if (cipherSuite$Companion$ORDER_BY_NAME$1.compare(supportedCipherSuites[i], "TLS_FALLBACK_SCSV") == 0) {
                break;
            }
            i++;
        }
        if (z2 && i != -1) {
            Intrinsics.checkNotNullExpressionValue(cipherSuitesIntersection, "cipherSuitesIntersection");
            String str = supportedCipherSuites[i];
            Intrinsics.checkNotNullExpressionValue(str, "supportedCipherSuites[indexOfFallbackScsv]");
            Object[] copyOf = Arrays.copyOf(cipherSuitesIntersection, cipherSuitesIntersection.length + 1);
            Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(this, newSize)");
            cipherSuitesIntersection = (String[]) copyOf;
            cipherSuitesIntersection[cipherSuitesIntersection.length - 1] = str;
        }
        ConnectionSpec.Builder builder = new ConnectionSpec.Builder();
        builder.tls = connectionSpec.isTls;
        builder.cipherSuites = strArr;
        builder.tlsVersions = strArr2;
        builder.supportsTlsExtensions = connectionSpec.supportsTlsExtensions;
        Intrinsics.checkNotNullExpressionValue(cipherSuitesIntersection, "cipherSuitesIntersection");
        builder.cipherSuites((String[]) Arrays.copyOf(cipherSuitesIntersection, cipherSuitesIntersection.length));
        Intrinsics.checkNotNullExpressionValue(tlsVersionsIntersection, "tlsVersionsIntersection");
        builder.tlsVersions((String[]) Arrays.copyOf(tlsVersionsIntersection, tlsVersionsIntersection.length));
        ConnectionSpec build = builder.build();
        if (build.tlsVersions() != null) {
            sSLSocket.setEnabledProtocols(build.tlsVersionsAsString);
        }
        if (build.cipherSuites() != null) {
            sSLSocket.setEnabledCipherSuites(build.cipherSuitesAsString);
        }
        return connectionSpec;
    }

    public JsonElement read() {
        JsonElement jsonObject;
        Object obj;
        Dispatcher dispatcher = (Dispatcher) this.lexer;
        byte peekNextToken = dispatcher.peekNextToken();
        if (peekNextToken == 1) {
            return readValue(true);
        }
        if (peekNextToken == 0) {
            return readValue(false);
        }
        if (peekNextToken != 6) {
            if (peekNextToken == 8) {
                return readArray();
            }
            Dispatcher.fail$default(dispatcher, "Cannot read Json element because of unexpected ".concat(WriteModeKt.tokenDescription(peekNextToken)), 0, null, 6);
            throw null;
        }
        int i = this.stackDepth + 1;
        this.stackDepth = i;
        if (i == 200) {
            JsonTreeReader$readDeepRecursive$1 jsonTreeReader$readDeepRecursive$1 = new JsonTreeReader$readDeepRecursive$1(this, null);
            DeepRecursiveScopeImpl deepRecursiveScopeImpl = new DeepRecursiveScopeImpl();
            deepRecursiveScopeImpl.function = jsonTreeReader$readDeepRecursive$1;
            deepRecursiveScopeImpl.cont = deepRecursiveScopeImpl;
            CoroutineSingletons coroutineSingletons = ResultKt.UNDEFINED_RESULT;
            deepRecursiveScopeImpl.result = coroutineSingletons;
            while (true) {
                obj = deepRecursiveScopeImpl.result;
                Continuation continuation = deepRecursiveScopeImpl.cont;
                if (continuation == null) {
                    break;
                }
                if (Intrinsics.areEqual(coroutineSingletons, obj)) {
                    try {
                        JsonTreeReader$readDeepRecursive$1 jsonTreeReader$readDeepRecursive$12 = deepRecursiveScopeImpl.function;
                        Unit unit = Unit.INSTANCE;
                        TypeIntrinsics.beforeCheckcastToFunctionOfArity(3, jsonTreeReader$readDeepRecursive$12);
                        Object invoke = jsonTreeReader$readDeepRecursive$12.invoke(deepRecursiveScopeImpl, unit, continuation);
                        if (invoke != CoroutineSingletons.COROUTINE_SUSPENDED) {
                            continuation.resumeWith(invoke);
                        }
                    } catch (Throwable th) {
                        continuation.resumeWith(ResultKt.createFailure(th));
                    }
                } else {
                    deepRecursiveScopeImpl.result = coroutineSingletons;
                    continuation.resumeWith(obj);
                }
            }
            ResultKt.throwOnFailure(obj);
            jsonObject = (JsonElement) obj;
        } else {
            byte consumeNextToken = dispatcher.consumeNextToken((byte) 6);
            if (dispatcher.peekNextToken() == 4) {
                Dispatcher.fail$default(dispatcher, "Unexpected leading comma", 0, null, 6);
                throw null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (true) {
                if (!dispatcher.canConsumeValue()) {
                    break;
                }
                String consumeStringLenient = this.isLenient ? dispatcher.consumeStringLenient() : dispatcher.consumeString();
                dispatcher.consumeNextToken((byte) 5);
                linkedHashMap.put(consumeStringLenient, read());
                consumeNextToken = dispatcher.consumeNextToken();
                if (consumeNextToken != 4) {
                    if (consumeNextToken != 7) {
                        Dispatcher.fail$default(dispatcher, "Expected end of the object or comma", 0, null, 6);
                        throw null;
                    }
                }
            }
            if (consumeNextToken == 6) {
                dispatcher.consumeNextToken((byte) 7);
            } else if (consumeNextToken == 4) {
                if (!this.trailingCommaAllowed) {
                    WriteModeKt.invalidTrailingComma(dispatcher, "object");
                    throw null;
                }
                dispatcher.consumeNextToken((byte) 7);
            }
            jsonObject = new JsonObject(linkedHashMap);
        }
        this.stackDepth--;
        return jsonObject;
    }

    public JsonArray readArray() {
        Dispatcher dispatcher = (Dispatcher) this.lexer;
        byte consumeNextToken = dispatcher.consumeNextToken();
        if (dispatcher.peekNextToken() == 4) {
            Dispatcher.fail$default(dispatcher, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        while (dispatcher.canConsumeValue()) {
            arrayList.add(read());
            consumeNextToken = dispatcher.consumeNextToken();
            if (consumeNextToken != 4) {
                boolean z = consumeNextToken == 9;
                int i = dispatcher.maxRequestsPerHost;
                if (!z) {
                    Dispatcher.fail$default(dispatcher, "Expected end of the array or comma", i, null, 4);
                    throw null;
                }
            }
        }
        if (consumeNextToken == 8) {
            dispatcher.consumeNextToken((byte) 9);
        } else if (consumeNextToken == 4) {
            if (!this.trailingCommaAllowed) {
                WriteModeKt.invalidTrailingComma(dispatcher, "array");
                throw null;
            }
            dispatcher.consumeNextToken((byte) 9);
        }
        return new JsonArray(arrayList);
    }

    public JsonPrimitive readValue(boolean z) {
        Dispatcher dispatcher = (Dispatcher) this.lexer;
        String consumeStringLenient = (this.isLenient || !z) ? dispatcher.consumeStringLenient() : dispatcher.consumeString();
        return (z || !Intrinsics.areEqual(consumeStringLenient, "null")) ? new JsonLiteral(consumeStringLenient, z) : JsonNull.INSTANCE;
    }

    public JsonTreeReader(List connectionSpecs) {
        Intrinsics.checkNotNullParameter(connectionSpecs, "connectionSpecs");
        this.lexer = connectionSpecs;
    }
}
