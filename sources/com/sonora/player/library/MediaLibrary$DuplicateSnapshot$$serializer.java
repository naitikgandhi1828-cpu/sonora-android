package com.sonora.player.library;

import com.sonora.player.library.MediaLibrary;
import java.util.List;
import kotlin.collections.EmptyList;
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
public final /* synthetic */ class MediaLibrary$DuplicateSnapshot$$serializer implements GeneratedSerializer {
    public static final MediaLibrary$DuplicateSnapshot$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        MediaLibrary$DuplicateSnapshot$$serializer mediaLibrary$DuplicateSnapshot$$serializer = new MediaLibrary$DuplicateSnapshot$$serializer();
        INSTANCE = mediaLibrary$DuplicateSnapshot$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sonora.player.library.MediaLibrary.DuplicateSnapshot", mediaLibrary$DuplicateSnapshot$$serializer, 2);
        pluginGeneratedSerialDescriptor.addElement("memory", true);
        pluginGeneratedSerialDescriptor.addElement("hidden", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{DuplicateMemory$$serializer.INSTANCE, MediaLibrary.DuplicateSnapshot.$childSerializers[1]};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        KSerializer[] kSerializerArr = MediaLibrary.DuplicateSnapshot.$childSerializers;
        DuplicateMemory duplicateMemory = null;
        boolean z = true;
        int i = 0;
        List list = null;
        while (z) {
            int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
            if (decodeElementIndex == -1) {
                z = false;
            } else if (decodeElementIndex == 0) {
                duplicateMemory = (DuplicateMemory) beginStructure.decodeSerializableElement(serialDescriptor, 0, DuplicateMemory$$serializer.INSTANCE, duplicateMemory);
                i |= 1;
            } else {
                if (decodeElementIndex != 1) {
                    throw new UnknownFieldException(decodeElementIndex);
                }
                list = (List) beginStructure.decodeSerializableElement(serialDescriptor, 1, kSerializerArr[1], list);
                i |= 2;
            }
        }
        beginStructure.endStructure(serialDescriptor);
        return new MediaLibrary.DuplicateSnapshot(i, duplicateMemory, list);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(StreamingJsonEncoder streamingJsonEncoder, Object obj) {
        MediaLibrary.DuplicateSnapshot value = (MediaLibrary.DuplicateSnapshot) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        StreamingJsonEncoder beginStructure = streamingJsonEncoder.beginStructure(serialDescriptor);
        MediaLibrary.DuplicateSnapshot.Companion companion = MediaLibrary.DuplicateSnapshot.Companion;
        boolean shouldEncodeElementDefault = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        DuplicateMemory duplicateMemory = value.memory;
        if (shouldEncodeElementDefault || !Intrinsics.areEqual(duplicateMemory, new DuplicateMemory())) {
            beginStructure.encodeSerializableElement(serialDescriptor, 0, DuplicateMemory$$serializer.INSTANCE, duplicateMemory);
        }
        boolean shouldEncodeElementDefault2 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        List list = value.hidden;
        if (shouldEncodeElementDefault2 || !Intrinsics.areEqual(list, EmptyList.INSTANCE)) {
            beginStructure.encodeSerializableElement(serialDescriptor, 1, MediaLibrary.DuplicateSnapshot.$childSerializers[1], list);
        }
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return EnumsKt.EMPTY_SERIALIZER_ARRAY;
    }
}
