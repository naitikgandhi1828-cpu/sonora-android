package kotlinx.serialization.json.internal;

import coil.ImageLoaders;
import com.google.android.gms.signin.zaa;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.Json;
import okhttp3.Dispatcher;

/* loaded from: classes.dex */
public final class JsonDecoderForUnsignedTypes extends ImageLoaders {
    public final Dispatcher lexer;

    public JsonDecoderForUnsignedTypes(Dispatcher dispatcher, Json json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.lexer = dispatcher;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0029 A[Catch: IllegalArgumentException -> 0x002d, TryCatch #0 {IllegalArgumentException -> 0x002d, blocks: (B:3:0x0007, B:5:0x0012, B:7:0x001e, B:9:0x0026, B:12:0x0029, B:13:0x002c), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026 A[Catch: IllegalArgumentException -> 0x002d, TryCatch #0 {IllegalArgumentException -> 0x002d, blocks: (B:3:0x0007, B:5:0x0012, B:7:0x001e, B:9:0x0026, B:12:0x0029, B:13:0x002c), top: B:2:0x0007 }] */
    @Override // coil.ImageLoaders, kotlinx.serialization.encoding.Decoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final byte decodeByte() {
        UByte uByte;
        Dispatcher dispatcher = this.lexer;
        String consumeStringLenient = dispatcher.consumeStringLenient();
        try {
            Intrinsics.checkNotNullParameter(consumeStringLenient, "<this>");
            UInt uIntOrNull = zaa.toUIntOrNull(consumeStringLenient);
            if (uIntOrNull != null) {
                int i = uIntOrNull.data;
                if (Integer.compareUnsigned(i, 255) <= 0) {
                    uByte = new UByte((byte) i);
                    if (uByte == null) {
                        return uByte.data;
                    }
                    StringsKt__StringsJVMKt.numberFormatError(consumeStringLenient);
                    throw null;
                }
            }
            uByte = null;
            if (uByte == null) {
            }
        } catch (IllegalArgumentException unused) {
            Dispatcher.fail$default(dispatcher, "Failed to parse type 'UByte' for input '" + consumeStringLenient + '\'', 0, null, 6);
            throw null;
        }
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final int decodeElementIndex(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        throw new IllegalStateException("unsupported");
    }

    @Override // coil.ImageLoaders, kotlinx.serialization.encoding.Decoder
    public final int decodeInt() {
        Dispatcher dispatcher = this.lexer;
        String consumeStringLenient = dispatcher.consumeStringLenient();
        try {
            Intrinsics.checkNotNullParameter(consumeStringLenient, "<this>");
            UInt uIntOrNull = zaa.toUIntOrNull(consumeStringLenient);
            if (uIntOrNull != null) {
                return uIntOrNull.data;
            }
            StringsKt__StringsJVMKt.numberFormatError(consumeStringLenient);
            throw null;
        } catch (IllegalArgumentException unused) {
            Dispatcher.fail$default(dispatcher, "Failed to parse type 'UInt' for input '" + consumeStringLenient + '\'', 0, null, 6);
            throw null;
        }
    }

    @Override // coil.ImageLoaders, kotlinx.serialization.encoding.Decoder
    public final long decodeLong() {
        Dispatcher dispatcher = this.lexer;
        String consumeStringLenient = dispatcher.consumeStringLenient();
        try {
            Intrinsics.checkNotNullParameter(consumeStringLenient, "<this>");
            ULong uLongOrNull = zaa.toULongOrNull(consumeStringLenient);
            if (uLongOrNull != null) {
                return uLongOrNull.data;
            }
            StringsKt__StringsJVMKt.numberFormatError(consumeStringLenient);
            throw null;
        } catch (IllegalArgumentException unused) {
            Dispatcher.fail$default(dispatcher, "Failed to parse type 'ULong' for input '" + consumeStringLenient + '\'', 0, null, 6);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a A[Catch: IllegalArgumentException -> 0x002e, TryCatch #0 {IllegalArgumentException -> 0x002e, blocks: (B:3:0x0007, B:5:0x0012, B:7:0x001f, B:9:0x0027, B:12:0x002a, B:13:0x002d), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[Catch: IllegalArgumentException -> 0x002e, TryCatch #0 {IllegalArgumentException -> 0x002e, blocks: (B:3:0x0007, B:5:0x0012, B:7:0x001f, B:9:0x0027, B:12:0x002a, B:13:0x002d), top: B:2:0x0007 }] */
    @Override // coil.ImageLoaders, kotlinx.serialization.encoding.Decoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final short decodeShort() {
        UShort uShort;
        Dispatcher dispatcher = this.lexer;
        String consumeStringLenient = dispatcher.consumeStringLenient();
        try {
            Intrinsics.checkNotNullParameter(consumeStringLenient, "<this>");
            UInt uIntOrNull = zaa.toUIntOrNull(consumeStringLenient);
            if (uIntOrNull != null) {
                int i = uIntOrNull.data;
                if (Integer.compareUnsigned(i, 65535) <= 0) {
                    uShort = new UShort((short) i);
                    if (uShort == null) {
                        return uShort.data;
                    }
                    StringsKt__StringsJVMKt.numberFormatError(consumeStringLenient);
                    throw null;
                }
            }
            uShort = null;
            if (uShort == null) {
            }
        } catch (IllegalArgumentException unused) {
            Dispatcher.fail$default(dispatcher, "Failed to parse type 'UShort' for input '" + consumeStringLenient + '\'', 0, null, 6);
            throw null;
        }
    }
}
