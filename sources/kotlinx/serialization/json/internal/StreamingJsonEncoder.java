package kotlinx.serialization.json.internal;

import androidx.media3.common.FlagSet;
import coil.memory.RealWeakMemoryCache;
import coil.network.HttpException;
import coil.util.Lifecycles;
import java.lang.annotation.Annotation;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.internal.PrimitiveArrayDescriptor;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonClassDiscriminator;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.json.JsonElementKt;

/* loaded from: classes.dex */
public final class StreamingJsonEncoder {
    public final FlagSet.Builder composer;
    public final JsonConfiguration configuration;
    public boolean forceQuoting;
    public final Json json;
    public final WriteMode mode;
    public final StreamingJsonEncoder[] modeReuseCache;
    public String polymorphicDiscriminator;
    public String polymorphicSerialName;

    public StreamingJsonEncoder(FlagSet.Builder composer, Json json, WriteMode writeMode, StreamingJsonEncoder[] streamingJsonEncoderArr) {
        Intrinsics.checkNotNullParameter(composer, "composer");
        Intrinsics.checkNotNullParameter(json, "json");
        this.composer = composer;
        this.json = json;
        this.mode = writeMode;
        this.modeReuseCache = streamingJsonEncoderArr;
        this.configuration = json.configuration;
        int ordinal = writeMode.ordinal();
        if (streamingJsonEncoderArr != null) {
            StreamingJsonEncoder streamingJsonEncoder = streamingJsonEncoderArr[ordinal];
            if (streamingJsonEncoder == null && streamingJsonEncoder == this) {
                return;
            }
            streamingJsonEncoderArr[ordinal] = this;
        }
    }

    public final StreamingJsonEncoder beginStructure(SerialDescriptor descriptor) {
        StreamingJsonEncoder streamingJsonEncoder;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Json json = this.json;
        WriteMode switchMode = WriteModeKt.switchMode(descriptor, json);
        char c = switchMode.begin;
        FlagSet.Builder builder = this.composer;
        builder.print(c);
        builder.indent();
        String str = this.polymorphicDiscriminator;
        if (str != null) {
            String str2 = this.polymorphicSerialName;
            if (str2 == null) {
                str2 = descriptor.getSerialName();
            }
            builder.nextItem();
            encodeString(str);
            builder.print(':');
            builder.space();
            encodeString(str2);
            this.polymorphicDiscriminator = null;
            this.polymorphicSerialName = null;
        }
        if (this.mode == switchMode) {
            return this;
        }
        StreamingJsonEncoder[] streamingJsonEncoderArr = this.modeReuseCache;
        return (streamingJsonEncoderArr == null || (streamingJsonEncoder = streamingJsonEncoderArr[switchMode.ordinal()]) == null) ? new StreamingJsonEncoder(builder, json, switchMode, streamingJsonEncoderArr) : streamingJsonEncoder;
    }

    public final void encodeBoolean(boolean z) {
        if (this.forceQuoting) {
            encodeString(String.valueOf(z));
        } else {
            ((RealWeakMemoryCache) this.composer.flags).write(String.valueOf(z));
        }
    }

    public final void encodeBooleanElement(SerialDescriptor descriptor, int i, boolean z) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        encodeElement(descriptor, i);
        encodeBoolean(z);
    }

    public final void encodeByte(byte b) {
        if (this.forceQuoting) {
            encodeString(String.valueOf((int) b));
        } else {
            this.composer.print(b);
        }
    }

    public final void encodeChar(char c) {
        encodeString(String.valueOf(c));
    }

    public final void encodeDouble(double d) {
        boolean z = this.forceQuoting;
        FlagSet.Builder builder = this.composer;
        if (z) {
            encodeString(String.valueOf(d));
        } else {
            ((RealWeakMemoryCache) builder.flags).write(String.valueOf(d));
        }
        if (this.configuration.allowSpecialFloatingPointValues) {
            return;
        }
        if (Double.isInfinite(d) || Double.isNaN(d)) {
            throw WriteModeKt.InvalidFloatingPointEncoded(Double.valueOf(d), ((RealWeakMemoryCache) builder.flags).toString());
        }
    }

    public final void encodeDoubleElement(SerialDescriptor descriptor, int i, double d) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        encodeElement(descriptor, i);
        encodeDouble(d);
    }

    public final void encodeElement(SerialDescriptor descriptor, int i) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        int ordinal = this.mode.ordinal();
        boolean z = true;
        FlagSet.Builder builder = this.composer;
        if (ordinal == 1) {
            if (!builder.buildCalled) {
                builder.print(',');
            }
            builder.nextItem();
            return;
        }
        if (ordinal == 2) {
            if (builder.buildCalled) {
                this.forceQuoting = true;
                builder.nextItem();
                return;
            }
            if (i % 2 == 0) {
                builder.print(',');
                builder.nextItem();
            } else {
                builder.print(':');
                builder.space();
                z = false;
            }
            this.forceQuoting = z;
            return;
        }
        if (ordinal == 3) {
            if (i == 0) {
                this.forceQuoting = true;
            }
            if (i == 1) {
                builder.print(',');
                builder.space();
                this.forceQuoting = false;
                return;
            }
            return;
        }
        if (!builder.buildCalled) {
            builder.print(',');
        }
        builder.nextItem();
        Json json = this.json;
        Intrinsics.checkNotNullParameter(json, "json");
        WriteModeKt.namingStrategy(descriptor, json);
        encodeString(descriptor.getElementName(i));
        builder.print(':');
        builder.space();
    }

    public final void encodeFloat(float f) {
        boolean z = this.forceQuoting;
        FlagSet.Builder builder = this.composer;
        if (z) {
            encodeString(String.valueOf(f));
        } else {
            ((RealWeakMemoryCache) builder.flags).write(String.valueOf(f));
        }
        if (this.configuration.allowSpecialFloatingPointValues) {
            return;
        }
        if (Float.isInfinite(f) || Float.isNaN(f)) {
            throw WriteModeKt.InvalidFloatingPointEncoded(Float.valueOf(f), ((RealWeakMemoryCache) builder.flags).toString());
        }
    }

    public final void encodeFloatElement(SerialDescriptor descriptor, int i, float f) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        encodeElement(descriptor, i);
        encodeFloat(f);
    }

    public final StreamingJsonEncoder encodeInline(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        boolean isUnsignedNumber = StreamingJsonEncoderKt.isUnsignedNumber(descriptor);
        WriteMode writeMode = this.mode;
        Json json = this.json;
        FlagSet.Builder builder = this.composer;
        if (isUnsignedNumber) {
            if (!(builder instanceof ComposerForUnsignedNumbers)) {
                builder = new ComposerForUnsignedNumbers((RealWeakMemoryCache) builder.flags, this.forceQuoting);
            }
            return new StreamingJsonEncoder(builder, json, writeMode, null);
        }
        if (descriptor.isInline() && descriptor.equals(JsonElementKt.jsonUnquotedLiteralDescriptor)) {
            if (!(builder instanceof ComposerForUnquotedLiterals)) {
                builder = new ComposerForUnquotedLiterals((RealWeakMemoryCache) builder.flags, this.forceQuoting);
            }
            return new StreamingJsonEncoder(builder, json, writeMode, null);
        }
        if (this.polymorphicDiscriminator == null) {
            return this;
        }
        this.polymorphicSerialName = descriptor.getSerialName();
        return this;
    }

    public final StreamingJsonEncoder encodeInlineElement(PrimitiveArrayDescriptor descriptor, int i) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        encodeElement(descriptor, i);
        return encodeInline(descriptor.getElementDescriptor(i));
    }

    public final void encodeInt(int i) {
        if (this.forceQuoting) {
            encodeString(String.valueOf(i));
        } else {
            this.composer.print(i);
        }
    }

    public final void encodeIntElement(int i, int i2, SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        encodeElement(descriptor, i);
        encodeInt(i2);
    }

    public final void encodeLong(long j) {
        if (this.forceQuoting) {
            encodeString(String.valueOf(j));
        } else {
            this.composer.print(j);
        }
    }

    public final void encodeLongElement(SerialDescriptor descriptor, int i, long j) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        encodeElement(descriptor, i);
        encodeLong(j);
    }

    public final void encodeNull() {
        this.composer.print("null");
    }

    public final void encodeNullableSerializableElement(SerialDescriptor descriptor, int i, KSerializer serializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (obj != null || this.configuration.explicitNulls) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(serializer, "serializer");
            encodeElement(descriptor, i);
            if (serializer.getDescriptor().isNullable()) {
                encodeSerializableValue(serializer, obj);
            } else if (obj == null) {
                encodeNull();
            } else {
                encodeSerializableValue(serializer, obj);
            }
        }
    }

    public final void encodeSerializableElement(SerialDescriptor descriptor, int i, KSerializer serializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        encodeElement(descriptor, i);
        encodeSerializableValue(serializer, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void encodeSerializableValue(KSerializer serializer, Object obj) {
        String str;
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Json json = this.json;
        JsonConfiguration jsonConfiguration = json.configuration;
        if (jsonConfiguration.useArrayPolymorphism) {
            serializer.serialize(this, obj);
            return;
        }
        int ordinal = jsonConfiguration.classDiscriminatorMode.ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                Lifecycles kind = serializer.getDescriptor().getKind();
                if (Intrinsics.areEqual(kind, StructureKind.MAP.INSTANCE$1) || Intrinsics.areEqual(kind, StructureKind.MAP.INSTANCE$3)) {
                    SerialDescriptor descriptor = serializer.getDescriptor();
                    Intrinsics.checkNotNullParameter(descriptor, "<this>");
                    Iterator it = descriptor.getAnnotations().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str = json.configuration.classDiscriminator;
                            break;
                        }
                        Annotation annotation = (Annotation) it.next();
                        if (annotation instanceof JsonClassDiscriminator) {
                            str = ((JsonClassDiscriminator) annotation).discriminator();
                            break;
                        }
                    }
                    if (str != null) {
                        String serialName = serializer.getDescriptor().getSerialName();
                        this.polymorphicDiscriminator = str;
                        this.polymorphicSerialName = serialName;
                    }
                    serializer.serialize(this, obj);
                }
            } else if (ordinal != 2) {
                throw new HttpException();
            }
        }
        str = null;
        if (str != null) {
        }
        serializer.serialize(this, obj);
    }

    public final void encodeShort(short s) {
        if (this.forceQuoting) {
            encodeString(String.valueOf((int) s));
        } else {
            this.composer.print(s);
        }
    }

    public final void encodeString(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.composer.printQuoted(value);
    }

    public final void encodeStringElement(SerialDescriptor descriptor, int i, String value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(value, "value");
        encodeElement(descriptor, i);
        encodeString(value);
    }

    public final void endStructure(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        WriteMode writeMode = this.mode;
        FlagSet.Builder builder = this.composer;
        builder.unIndent();
        builder.nextItemIfNotFirst();
        builder.print(writeMode.end);
    }

    public final boolean shouldEncodeElementDefault(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this.configuration.encodeDefaults;
    }
}
