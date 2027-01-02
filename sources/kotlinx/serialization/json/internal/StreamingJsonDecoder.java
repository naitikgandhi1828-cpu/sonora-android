package kotlinx.serialization.json.internal;

import androidx.compose.ui.platform.AndroidComposeView$focusOwner$2;
import coil.ImageLoaders;
import com.google.common.base.Splitter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind$ENUM;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.internal.ElementMarker;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.json.JsonElement;
import okhttp3.Dispatcher;

/* loaded from: classes.dex */
public final class StreamingJsonDecoder extends ImageLoaders implements Decoder, CompositeDecoder {
    public final JsonConfiguration configuration;
    public int currentIndex;
    public final JsonElementMarker elementMarker;
    public final Json json;
    public final Dispatcher lexer;
    public final WriteMode mode;

    public StreamingJsonDecoder(Json json, WriteMode writeMode, Dispatcher dispatcher, SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.json = json;
        this.mode = writeMode;
        this.lexer = dispatcher;
        this.currentIndex = -1;
        JsonConfiguration jsonConfiguration = json.configuration;
        this.configuration = jsonConfiguration;
        this.elementMarker = jsonConfiguration.explicitNulls ? null : new JsonElementMarker(descriptor);
    }

    @Override // coil.ImageLoaders, kotlinx.serialization.encoding.Decoder
    public final CompositeDecoder beginStructure(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Json json = this.json;
        WriteMode switchMode = WriteModeKt.switchMode(descriptor, json);
        Dispatcher dispatcher = this.lexer;
        Splitter splitter = (Splitter) dispatcher.executorServiceOrNull;
        int i = splitter.limit + 1;
        splitter.limit = i;
        Object[] objArr = (Object[]) splitter.trimmer;
        if (i == objArr.length) {
            int i2 = i * 2;
            Object[] copyOf = Arrays.copyOf(objArr, i2);
            Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
            splitter.trimmer = copyOf;
            int[] copyOf2 = Arrays.copyOf((int[]) splitter.strategy, i2);
            Intrinsics.checkNotNullExpressionValue(copyOf2, "copyOf(...)");
            splitter.strategy = copyOf2;
        }
        ((Object[]) splitter.trimmer)[i] = descriptor;
        dispatcher.consumeNextToken(switchMode.begin);
        if (dispatcher.peekNextToken() != 4) {
            int ordinal = switchMode.ordinal();
            return (ordinal == 1 || ordinal == 2 || ordinal == 3) ? new StreamingJsonDecoder(json, switchMode, dispatcher, descriptor) : (this.mode == switchMode && json.configuration.explicitNulls) ? this : new StreamingJsonDecoder(json, switchMode, dispatcher, descriptor);
        }
        Dispatcher.fail$default(dispatcher, "Unexpected leading comma", 0, null, 6);
        throw null;
    }

    @Override // coil.ImageLoaders, kotlinx.serialization.encoding.Decoder
    public final boolean decodeBoolean() {
        boolean z;
        boolean z2;
        Dispatcher dispatcher = this.lexer;
        int skipWhitespaces = dispatcher.skipWhitespaces();
        String str = (String) dispatcher.runningSyncCalls;
        if (skipWhitespaces == str.length()) {
            Dispatcher.fail$default(dispatcher, "EOF", 0, null, 6);
            throw null;
        }
        if (str.charAt(skipWhitespaces) == '\"') {
            skipWhitespaces++;
            z = true;
        } else {
            z = false;
        }
        int prefetchOrEof = dispatcher.prefetchOrEof(skipWhitespaces);
        if (prefetchOrEof >= str.length() || prefetchOrEof == -1) {
            Dispatcher.fail$default(dispatcher, "EOF", 0, null, 6);
            throw null;
        }
        int i = prefetchOrEof + 1;
        int charAt = str.charAt(prefetchOrEof) | ' ';
        if (charAt == 102) {
            dispatcher.consumeBooleanLiteral("alse", i);
            z2 = false;
        } else {
            if (charAt != 116) {
                Dispatcher.fail$default(dispatcher, "Expected valid boolean literal prefix, but had '" + dispatcher.consumeStringLenient() + '\'', 0, null, 6);
                throw null;
            }
            dispatcher.consumeBooleanLiteral("rue", i);
            z2 = true;
        }
        if (z) {
            if (dispatcher.maxRequestsPerHost == str.length()) {
                Dispatcher.fail$default(dispatcher, "EOF", 0, null, 6);
                throw null;
            }
            if (str.charAt(dispatcher.maxRequestsPerHost) != '\"') {
                Dispatcher.fail$default(dispatcher, "Expected closing quotation mark", 0, null, 6);
                throw null;
            }
            dispatcher.maxRequestsPerHost++;
        }
        return z2;
    }

    @Override // coil.ImageLoaders, kotlinx.serialization.encoding.Decoder
    public final byte decodeByte() {
        Dispatcher dispatcher = this.lexer;
        long consumeNumericLiteral = dispatcher.consumeNumericLiteral();
        byte b = (byte) consumeNumericLiteral;
        if (consumeNumericLiteral == b) {
            return b;
        }
        Dispatcher.fail$default(dispatcher, "Failed to parse byte for input '" + consumeNumericLiteral + '\'', 0, null, 6);
        throw null;
    }

    @Override // coil.ImageLoaders, kotlinx.serialization.encoding.Decoder
    public final char decodeChar() {
        Dispatcher dispatcher = this.lexer;
        String consumeStringLenient = dispatcher.consumeStringLenient();
        if (consumeStringLenient.length() == 1) {
            return consumeStringLenient.charAt(0);
        }
        Dispatcher.fail$default(dispatcher, "Expected single char, but got '" + consumeStringLenient + '\'', 0, null, 6);
        throw null;
    }

    @Override // coil.ImageLoaders, kotlinx.serialization.encoding.Decoder
    public final double decodeDouble() {
        Dispatcher dispatcher = this.lexer;
        String consumeStringLenient = dispatcher.consumeStringLenient();
        try {
            double parseDouble = Double.parseDouble(consumeStringLenient);
            if (this.json.configuration.allowSpecialFloatingPointValues || !(Double.isInfinite(parseDouble) || Double.isNaN(parseDouble))) {
                return parseDouble;
            }
            WriteModeKt.throwInvalidFloatingPointDecoded(dispatcher, Double.valueOf(parseDouble));
            throw null;
        } catch (IllegalArgumentException unused) {
            Dispatcher.fail$default(dispatcher, "Failed to parse type 'double' for input '" + consumeStringLenient + '\'', 0, null, 6);
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final int decodeElementIndex(SerialDescriptor descriptor) {
        JsonElementMarker jsonElementMarker;
        int jsonNameIndex;
        boolean z;
        boolean z2;
        boolean z3;
        String consumeString;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        WriteMode writeMode = this.mode;
        int ordinal = writeMode.ordinal();
        Dispatcher dispatcher = this.lexer;
        boolean z4 = true;
        int i = 0;
        r7 = false;
        boolean z5 = false;
        Throwable th = null;
        char c = ':';
        Json json = this.json;
        int i2 = -1;
        Splitter splitter = (Splitter) dispatcher.executorServiceOrNull;
        if (ordinal == 0) {
            boolean tryConsumeComma = dispatcher.tryConsumeComma();
            while (true) {
                boolean canConsumeValue = dispatcher.canConsumeValue();
                jsonElementMarker = this.elementMarker;
                if (canConsumeValue) {
                    JsonConfiguration jsonConfiguration = this.configuration;
                    boolean z6 = jsonConfiguration.isLenient;
                    String consumeStringLenientNotNull = z6 ? dispatcher.consumeStringLenientNotNull() : dispatcher.consumeKeyString();
                    dispatcher.consumeNextToken(c);
                    jsonNameIndex = WriteModeKt.getJsonNameIndex(descriptor, json, consumeStringLenientNotNull);
                    if (jsonNameIndex == -3) {
                        z = false;
                        z2 = true;
                    } else {
                        if (!jsonConfiguration.coerceInputValues) {
                            break;
                        }
                        boolean isElementOptional = descriptor.isElementOptional(jsonNameIndex);
                        SerialDescriptor elementDescriptor = descriptor.getElementDescriptor(jsonNameIndex);
                        if (!isElementOptional || elementDescriptor.isNullable() || !dispatcher.tryConsumeNull(z4)) {
                            if (!Intrinsics.areEqual(elementDescriptor.getKind(), SerialKind$ENUM.INSTANCE) || (elementDescriptor.isNullable() && dispatcher.tryConsumeNull(false))) {
                                break;
                            }
                            byte peekNextToken = dispatcher.peekNextToken();
                            if (z6) {
                                if (peekNextToken == 1 || peekNextToken == 0) {
                                    consumeString = dispatcher.consumeStringLenient();
                                    dispatcher.readyAsyncCalls = consumeString;
                                }
                                consumeString = null;
                            } else {
                                if (peekNextToken == 1) {
                                    consumeString = dispatcher.consumeString();
                                    dispatcher.readyAsyncCalls = consumeString;
                                }
                                consumeString = null;
                            }
                            if (consumeString != null) {
                                int jsonNameIndex2 = WriteModeKt.getJsonNameIndex(elementDescriptor, json, consumeString);
                                boolean z7 = !json.configuration.explicitNulls && elementDescriptor.isNullable();
                                if (jsonNameIndex2 != -3 || (!isElementOptional && !z7)) {
                                    break;
                                }
                                dispatcher.consumeString();
                            } else {
                                break;
                            }
                        }
                        z = dispatcher.tryConsumeComma();
                        z2 = false;
                    }
                    if (z2) {
                        boolean z8 = jsonConfiguration.ignoreUnknownKeys;
                        String str = (String) dispatcher.runningSyncCalls;
                        if (!z8) {
                            dispatcher.fail(StringsKt.lastIndexOf$default(6, str.subSequence(0, dispatcher.maxRequestsPerHost).toString(), consumeStringLenientNotNull), "Encountered an unknown key '" + consumeStringLenientNotNull + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                            throw null;
                        }
                        ArrayList arrayList = new ArrayList();
                        byte peekNextToken2 = dispatcher.peekNextToken();
                        if (peekNextToken2 == 8 || peekNextToken2 == 6) {
                            while (true) {
                                byte peekNextToken3 = dispatcher.peekNextToken();
                                z3 = true;
                                if (peekNextToken3 != 1) {
                                    if (peekNextToken3 == 8 || peekNextToken3 == 6) {
                                        arrayList.add(Byte.valueOf(peekNextToken3));
                                    } else if (peekNextToken3 == 9) {
                                        if (((Number) CollectionsKt.last(arrayList)).byteValue() != 8) {
                                            throw WriteModeKt.JsonDecodingException(dispatcher.maxRequestsPerHost, "found ] instead of } at path: " + splitter, str);
                                        }
                                        if (arrayList.isEmpty()) {
                                            throw new NoSuchElementException("List is empty.");
                                        }
                                        arrayList.remove(CollectionsKt__CollectionsKt.getLastIndex(arrayList));
                                    } else if (peekNextToken3 == 7) {
                                        if (((Number) CollectionsKt.last(arrayList)).byteValue() != 6) {
                                            throw WriteModeKt.JsonDecodingException(dispatcher.maxRequestsPerHost, "found } instead of ] at path: " + splitter, str);
                                        }
                                        if (arrayList.isEmpty()) {
                                            throw new NoSuchElementException("List is empty.");
                                        }
                                        arrayList.remove(CollectionsKt__CollectionsKt.getLastIndex(arrayList));
                                    } else if (peekNextToken3 == 10) {
                                        Dispatcher.fail$default(dispatcher, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6);
                                        throw null;
                                    }
                                    dispatcher.consumeNextToken();
                                    if (arrayList.size() == 0) {
                                        break;
                                    }
                                } else if (z6) {
                                    dispatcher.consumeStringLenient();
                                } else {
                                    dispatcher.consumeKeyString();
                                }
                            }
                        } else {
                            dispatcher.consumeStringLenient();
                            z3 = true;
                        }
                        tryConsumeComma = dispatcher.tryConsumeComma();
                        z4 = z3;
                    } else {
                        tryConsumeComma = z;
                        z4 = true;
                    }
                    i = 0;
                    th = null;
                    c = ':';
                } else {
                    if (tryConsumeComma && !json.configuration.allowTrailingComma) {
                        WriteModeKt.invalidTrailingComma(dispatcher, "object");
                        throw th;
                    }
                    if (jsonElementMarker != null) {
                        ElementMarker elementMarker = jsonElementMarker.origin;
                        SerialDescriptor serialDescriptor = elementMarker.descriptor;
                        int elementsCount = serialDescriptor.getElementsCount();
                        while (true) {
                            long j = elementMarker.lowerMarks;
                            AndroidComposeView$focusOwner$2 androidComposeView$focusOwner$2 = elementMarker.readIfAbsent;
                            if (j != -1) {
                                int numberOfTrailingZeros = Long.numberOfTrailingZeros(~j);
                                elementMarker.lowerMarks |= 1 << numberOfTrailingZeros;
                                if (((Boolean) androidComposeView$focusOwner$2.invoke(serialDescriptor, Integer.valueOf(numberOfTrailingZeros))).booleanValue()) {
                                    i2 = numberOfTrailingZeros;
                                    break;
                                }
                            } else if (elementsCount > 64) {
                                long[] jArr = elementMarker.highMarksArray;
                                int length = jArr.length;
                                loop3: while (i < length) {
                                    int i3 = i + 1;
                                    int i4 = i3 * 64;
                                    long j2 = jArr[i];
                                    while (j2 != -1) {
                                        int numberOfTrailingZeros2 = Long.numberOfTrailingZeros(~j2);
                                        j2 |= 1 << numberOfTrailingZeros2;
                                        int i5 = numberOfTrailingZeros2 + i4;
                                        if (((Boolean) androidComposeView$focusOwner$2.invoke(serialDescriptor, Integer.valueOf(i5))).booleanValue()) {
                                            jArr[i] = j2;
                                            i2 = i5;
                                            break loop3;
                                        }
                                    }
                                    jArr[i] = j2;
                                    i = i3;
                                }
                            }
                        }
                    }
                    i2 = -1;
                }
            }
            if (jsonElementMarker != null) {
                ElementMarker elementMarker2 = jsonElementMarker.origin;
                if (jsonNameIndex < 64) {
                    elementMarker2.lowerMarks |= 1 << jsonNameIndex;
                } else {
                    int i6 = (jsonNameIndex >>> 6) - 1;
                    long[] jArr2 = elementMarker2.highMarksArray;
                    jArr2[i6] = jArr2[i6] | (1 << (jsonNameIndex & 63));
                }
            }
            i2 = jsonNameIndex;
        } else if (ordinal != 2) {
            boolean tryConsumeComma2 = dispatcher.tryConsumeComma();
            if (dispatcher.canConsumeValue()) {
                int i7 = this.currentIndex;
                if (i7 != -1 && !tryConsumeComma2) {
                    Dispatcher.fail$default(dispatcher, "Expected end of the array or comma", 0, null, 6);
                    throw null;
                }
                i2 = i7 + 1;
                this.currentIndex = i2;
            } else if (tryConsumeComma2 && !json.configuration.allowTrailingComma) {
                WriteModeKt.invalidTrailingComma(dispatcher, "array");
                throw null;
            }
        } else {
            int i8 = this.currentIndex;
            Object[] objArr = i8 % 2 != 0;
            if (objArr != true) {
                dispatcher.consumeNextToken(':');
            } else if (i8 != -1) {
                z5 = dispatcher.tryConsumeComma();
            }
            if (dispatcher.canConsumeValue()) {
                if (objArr != false) {
                    if (this.currentIndex == -1) {
                        int i9 = dispatcher.maxRequestsPerHost;
                        if (z5) {
                            Dispatcher.fail$default(dispatcher, "Unexpected leading comma", i9, null, 4);
                            throw null;
                        }
                    } else {
                        int i10 = dispatcher.maxRequestsPerHost;
                        if (!z5) {
                            Dispatcher.fail$default(dispatcher, "Expected comma after the key-value pair", i10, null, 4);
                            throw null;
                        }
                    }
                }
                i2 = this.currentIndex + 1;
                this.currentIndex = i2;
            } else if (z5 && !json.configuration.allowTrailingComma) {
                WriteModeKt.invalidTrailingComma(dispatcher, "object");
                throw null;
            }
        }
        if (writeMode != WriteMode.MAP) {
            ((int[]) splitter.strategy)[splitter.limit] = i2;
        }
        return i2;
    }

    @Override // coil.ImageLoaders, kotlinx.serialization.encoding.Decoder
    public final int decodeEnum(SerialDescriptor enumDescriptor) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        String name = decodeString();
        String suffix = " at path ".concat(((Splitter) this.lexer.executorServiceOrNull).getPath());
        Json json = this.json;
        Intrinsics.checkNotNullParameter(enumDescriptor, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        int jsonNameIndex = WriteModeKt.getJsonNameIndex(enumDescriptor, json, name);
        if (jsonNameIndex != -3) {
            return jsonNameIndex;
        }
        throw new SerializationException(enumDescriptor.getSerialName() + " does not contain element with name '" + name + '\'' + suffix);
    }

    @Override // coil.ImageLoaders, kotlinx.serialization.encoding.Decoder
    public final float decodeFloat() {
        Dispatcher dispatcher = this.lexer;
        String consumeStringLenient = dispatcher.consumeStringLenient();
        try {
            float parseFloat = Float.parseFloat(consumeStringLenient);
            if (this.json.configuration.allowSpecialFloatingPointValues || !(Float.isInfinite(parseFloat) || Float.isNaN(parseFloat))) {
                return parseFloat;
            }
            WriteModeKt.throwInvalidFloatingPointDecoded(dispatcher, Float.valueOf(parseFloat));
            throw null;
        } catch (IllegalArgumentException unused) {
            Dispatcher.fail$default(dispatcher, "Failed to parse type 'float' for input '" + consumeStringLenient + '\'', 0, null, 6);
            throw null;
        }
    }

    @Override // coil.ImageLoaders, kotlinx.serialization.encoding.Decoder
    public final Decoder decodeInline(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return StreamingJsonEncoderKt.isUnsignedNumber(descriptor) ? new JsonDecoderForUnsignedTypes(this.lexer, this.json) : this;
    }

    @Override // coil.ImageLoaders, kotlinx.serialization.encoding.Decoder
    public final int decodeInt() {
        Dispatcher dispatcher = this.lexer;
        long consumeNumericLiteral = dispatcher.consumeNumericLiteral();
        int i = (int) consumeNumericLiteral;
        if (consumeNumericLiteral == i) {
            return i;
        }
        Dispatcher.fail$default(dispatcher, "Failed to parse int for input '" + consumeNumericLiteral + '\'', 0, null, 6);
        throw null;
    }

    public final JsonElement decodeJsonElement() {
        return new JsonTreeReader(this.json.configuration, this.lexer).read();
    }

    @Override // coil.ImageLoaders, kotlinx.serialization.encoding.Decoder
    public final long decodeLong() {
        return this.lexer.consumeNumericLiteral();
    }

    @Override // coil.ImageLoaders, kotlinx.serialization.encoding.Decoder
    public final boolean decodeNotNullMark() {
        JsonElementMarker jsonElementMarker = this.elementMarker;
        return ((jsonElementMarker != null ? jsonElementMarker.isUnmarkedNull : false) || this.lexer.tryConsumeNull(true)) ? false : true;
    }

    @Override // coil.ImageLoaders, kotlinx.serialization.encoding.CompositeDecoder
    public final Object decodeSerializableElement(SerialDescriptor descriptor, int i, KSerializer deserializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        boolean z = this.mode == WriteMode.MAP && (i & 1) == 0;
        Splitter splitter = (Splitter) this.lexer.executorServiceOrNull;
        if (z) {
            int[] iArr = (int[]) splitter.strategy;
            int i2 = splitter.limit;
            if (iArr[i2] == -2) {
                ((Object[]) splitter.trimmer)[i2] = JsonPath$Tombstone.INSTANCE;
            }
        }
        Object decodeSerializableElement = super.decodeSerializableElement(descriptor, i, deserializer, obj);
        if (z) {
            int[] iArr2 = (int[]) splitter.strategy;
            int i3 = splitter.limit;
            if (iArr2[i3] != -2) {
                int i4 = i3 + 1;
                splitter.limit = i4;
                Object[] objArr = (Object[]) splitter.trimmer;
                if (i4 == objArr.length) {
                    int i5 = i4 * 2;
                    Object[] copyOf = Arrays.copyOf(objArr, i5);
                    Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
                    splitter.trimmer = copyOf;
                    int[] copyOf2 = Arrays.copyOf((int[]) splitter.strategy, i5);
                    Intrinsics.checkNotNullExpressionValue(copyOf2, "copyOf(...)");
                    splitter.strategy = copyOf2;
                }
            }
            Object[] objArr2 = (Object[]) splitter.trimmer;
            int i6 = splitter.limit;
            objArr2[i6] = decodeSerializableElement;
            ((int[]) splitter.strategy)[i6] = -2;
        }
        return decodeSerializableElement;
    }

    @Override // coil.ImageLoaders, kotlinx.serialization.encoding.Decoder
    public final Object decodeSerializableValue$1(KSerializer deserializer) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        try {
            return deserializer.deserialize(this);
        } catch (MissingFieldException e) {
            String message = e.getMessage();
            Intrinsics.checkNotNull(message);
            if (StringsKt.contains(message, "at path", false)) {
                throw e;
            }
            throw new MissingFieldException(e.missingFields, e.getMessage() + " at path: " + ((Splitter) this.lexer.executorServiceOrNull).getPath(), e);
        }
    }

    @Override // coil.ImageLoaders, kotlinx.serialization.encoding.Decoder
    public final short decodeShort() {
        Dispatcher dispatcher = this.lexer;
        long consumeNumericLiteral = dispatcher.consumeNumericLiteral();
        short s = (short) consumeNumericLiteral;
        if (consumeNumericLiteral == s) {
            return s;
        }
        Dispatcher.fail$default(dispatcher, "Failed to parse short for input '" + consumeNumericLiteral + '\'', 0, null, 6);
        throw null;
    }

    @Override // coil.ImageLoaders, kotlinx.serialization.encoding.Decoder
    public final String decodeString() {
        boolean z = this.configuration.isLenient;
        Dispatcher dispatcher = this.lexer;
        return z ? dispatcher.consumeStringLenientNotNull() : dispatcher.consumeString();
    }

    @Override // coil.ImageLoaders, kotlinx.serialization.encoding.CompositeDecoder
    public final void endStructure(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Json json = this.json;
        if (json.configuration.ignoreUnknownKeys && descriptor.getElementsCount() == 0) {
            while (decodeElementIndex(descriptor) != -1) {
            }
        }
        Dispatcher dispatcher = this.lexer;
        if (dispatcher.tryConsumeComma() && !json.configuration.allowTrailingComma) {
            WriteModeKt.invalidTrailingComma(dispatcher, "");
            throw null;
        }
        dispatcher.consumeNextToken(this.mode.end);
        Splitter splitter = (Splitter) dispatcher.executorServiceOrNull;
        int i = splitter.limit;
        int[] iArr = (int[]) splitter.strategy;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            splitter.limit = i - 1;
        }
        int i2 = splitter.limit;
        if (i2 != -1) {
            splitter.limit = i2 - 1;
        }
    }
}
