package com.sonora.player.tags.online;

import coil.util.Collections;
import com.sonora.player.tags.online.DeezerLookup;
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
public final /* synthetic */ class DeezerLookup$ErrorBody$$serializer implements GeneratedSerializer {
    public static final DeezerLookup$ErrorBody$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        DeezerLookup$ErrorBody$$serializer deezerLookup$ErrorBody$$serializer = new DeezerLookup$ErrorBody$$serializer();
        INSTANCE = deezerLookup$ErrorBody$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sonora.player.tags.online.DeezerLookup.ErrorBody", deezerLookup$ErrorBody$$serializer, 1);
        pluginGeneratedSerialDescriptor.addElement("error", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{Collections.getNullable(DeezerLookup$ErrorBody$Info$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        DeezerLookup.ErrorBody.Info info = null;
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
                info = (DeezerLookup.ErrorBody.Info) beginStructure.decodeNullableSerializableElement(serialDescriptor, 0, DeezerLookup$ErrorBody$Info$$serializer.INSTANCE, info);
                i = 1;
            }
        }
        beginStructure.endStructure(serialDescriptor);
        return new DeezerLookup.ErrorBody(i, info);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(StreamingJsonEncoder streamingJsonEncoder, Object obj) {
        DeezerLookup.ErrorBody value = (DeezerLookup.ErrorBody) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        StreamingJsonEncoder beginStructure = streamingJsonEncoder.beginStructure(serialDescriptor);
        boolean shouldEncodeElementDefault = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        DeezerLookup.ErrorBody.Info info = value.error;
        if (shouldEncodeElementDefault || info != null) {
            beginStructure.encodeNullableSerializableElement(serialDescriptor, 0, DeezerLookup$ErrorBody$Info$$serializer.INSTANCE, info);
        }
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return EnumsKt.EMPTY_SERIALIZER_ARRAY;
    }
}
