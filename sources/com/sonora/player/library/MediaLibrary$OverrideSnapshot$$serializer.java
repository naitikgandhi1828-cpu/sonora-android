package com.sonora.player.library;

import com.sonora.player.library.MediaLibrary;
import java.util.Map;
import kotlin.collections.EmptyMap;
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
public final /* synthetic */ class MediaLibrary$OverrideSnapshot$$serializer implements GeneratedSerializer {
    public static final MediaLibrary$OverrideSnapshot$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        MediaLibrary$OverrideSnapshot$$serializer mediaLibrary$OverrideSnapshot$$serializer = new MediaLibrary$OverrideSnapshot$$serializer();
        INSTANCE = mediaLibrary$OverrideSnapshot$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sonora.player.library.MediaLibrary.OverrideSnapshot", mediaLibrary$OverrideSnapshot$$serializer, 2);
        pluginGeneratedSerialDescriptor.addElement("tags", true);
        pluginGeneratedSerialDescriptor.addElement("artwork", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArr = MediaLibrary.OverrideSnapshot.$childSerializers;
        return new KSerializer[]{kSerializerArr[0], kSerializerArr[1]};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        KSerializer[] kSerializerArr = MediaLibrary.OverrideSnapshot.$childSerializers;
        Map map = null;
        boolean z = true;
        int i = 0;
        Map map2 = null;
        while (z) {
            int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
            if (decodeElementIndex == -1) {
                z = false;
            } else if (decodeElementIndex == 0) {
                map = (Map) beginStructure.decodeSerializableElement(serialDescriptor, 0, kSerializerArr[0], map);
                i |= 1;
            } else {
                if (decodeElementIndex != 1) {
                    throw new UnknownFieldException(decodeElementIndex);
                }
                map2 = (Map) beginStructure.decodeSerializableElement(serialDescriptor, 1, kSerializerArr[1], map2);
                i |= 2;
            }
        }
        beginStructure.endStructure(serialDescriptor);
        return new MediaLibrary.OverrideSnapshot(i, map, map2);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(StreamingJsonEncoder streamingJsonEncoder, Object obj) {
        MediaLibrary.OverrideSnapshot value = (MediaLibrary.OverrideSnapshot) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        StreamingJsonEncoder beginStructure = streamingJsonEncoder.beginStructure(serialDescriptor);
        MediaLibrary.OverrideSnapshot.Companion companion = MediaLibrary.OverrideSnapshot.Companion;
        boolean shouldEncodeElementDefault = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        EmptyMap emptyMap = EmptyMap.INSTANCE;
        KSerializer[] kSerializerArr = MediaLibrary.OverrideSnapshot.$childSerializers;
        Map map = value.tags;
        if (shouldEncodeElementDefault || !Intrinsics.areEqual(map, emptyMap)) {
            beginStructure.encodeSerializableElement(serialDescriptor, 0, kSerializerArr[0], map);
        }
        boolean shouldEncodeElementDefault2 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        Map map2 = value.artwork;
        if (shouldEncodeElementDefault2 || !Intrinsics.areEqual(map2, emptyMap)) {
            beginStructure.encodeSerializableElement(serialDescriptor, 1, kSerializerArr[1], map2);
        }
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return EnumsKt.EMPTY_SERIALIZER_ARRAY;
    }
}
