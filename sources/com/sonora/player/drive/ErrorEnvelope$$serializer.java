package com.sonora.player.drive;

import coil.util.Collections;
import com.sonora.player.drive.ErrorEnvelope;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.json.internal.StreamingJsonEncoder;

/* loaded from: classes.dex */
public final /* synthetic */ class ErrorEnvelope$$serializer implements GeneratedSerializer {
    public static final ErrorEnvelope$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        ErrorEnvelope$$serializer errorEnvelope$$serializer = new ErrorEnvelope$$serializer();
        INSTANCE = errorEnvelope$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sonora.player.drive.ErrorEnvelope", errorEnvelope$$serializer, 1);
        pluginGeneratedSerialDescriptor.addElement("error", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{Collections.getNullable(ErrorEnvelope$Body$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        ErrorEnvelope.Body body = null;
        boolean z = true;
        int i = 0;
        while (z) {
            int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
            if (decodeElementIndex == -1) {
                z = false;
            } else {
                if (decodeElementIndex != 0) {
                    throw new UnknownFieldException(decodeElementIndex);
                }
                body = (ErrorEnvelope.Body) beginStructure.decodeNullableSerializableElement(serialDescriptor, 0, ErrorEnvelope$Body$$serializer.INSTANCE, body);
                i = 1;
            }
        }
        beginStructure.endStructure(serialDescriptor);
        return new ErrorEnvelope(i, body);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(StreamingJsonEncoder streamingJsonEncoder, Object obj) {
        ErrorEnvelope value = (ErrorEnvelope) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        StreamingJsonEncoder beginStructure = streamingJsonEncoder.beginStructure(serialDescriptor);
        boolean shouldEncodeElementDefault = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        ErrorEnvelope.Body body = value.error;
        if (shouldEncodeElementDefault || body != null) {
            beginStructure.encodeNullableSerializableElement(serialDescriptor, 0, ErrorEnvelope$Body$$serializer.INSTANCE, body);
        }
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return EnumsKt.EMPTY_SERIALIZER_ARRAY;
    }
}
