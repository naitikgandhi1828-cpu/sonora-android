package com.sonora.player.library;

import com.sonora.player.library.DuplicateMemory;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.json.internal.StreamingJsonEncoder;

/* loaded from: classes.dex */
public final /* synthetic */ class DuplicateMemory$$serializer implements GeneratedSerializer {
    public static final DuplicateMemory$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        DuplicateMemory$$serializer duplicateMemory$$serializer = new DuplicateMemory$$serializer();
        INSTANCE = duplicateMemory$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sonora.player.library.DuplicateMemory", duplicateMemory$$serializer, 5);
        pluginGeneratedSerialDescriptor.addElement("enabled", true);
        pluginGeneratedSerialDescriptor.addElement("pairs", true);
        pluginGeneratedSerialDescriptor.addElement("rules", true);
        pluginGeneratedSerialDescriptor.addElement("manualGroups", true);
        pluginGeneratedSerialDescriptor.addElement("preferredKeepers", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArr = DuplicateMemory.$childSerializers;
        return new KSerializer[]{BooleanSerializer.INSTANCE, kSerializerArr[1], kSerializerArr[2], kSerializerArr[3], kSerializerArr[4]};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        KSerializer[] kSerializerArr = DuplicateMemory.$childSerializers;
        int i = 0;
        boolean z = false;
        Map map = null;
        Map map2 = null;
        List list = null;
        List list2 = null;
        boolean z2 = true;
        while (z2) {
            int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
            if (decodeElementIndex == -1) {
                z2 = false;
            } else if (decodeElementIndex == 0) {
                z = beginStructure.decodeBooleanElement(serialDescriptor, 0);
                i |= 1;
            } else if (decodeElementIndex == 1) {
                map = (Map) beginStructure.decodeSerializableElement(serialDescriptor, 1, kSerializerArr[1], map);
                i |= 2;
            } else if (decodeElementIndex == 2) {
                map2 = (Map) beginStructure.decodeSerializableElement(serialDescriptor, 2, kSerializerArr[2], map2);
                i |= 4;
            } else if (decodeElementIndex == 3) {
                list = (List) beginStructure.decodeSerializableElement(serialDescriptor, 3, kSerializerArr[3], list);
                i |= 8;
            } else {
                if (decodeElementIndex != 4) {
                    throw new UnknownFieldException(decodeElementIndex);
                }
                list2 = (List) beginStructure.decodeSerializableElement(serialDescriptor, 4, kSerializerArr[4], list2);
                i |= 16;
            }
        }
        beginStructure.endStructure(serialDescriptor);
        return new DuplicateMemory(i, z, map, map2, list, list2);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(StreamingJsonEncoder streamingJsonEncoder, Object obj) {
        DuplicateMemory value = (DuplicateMemory) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        StreamingJsonEncoder beginStructure = streamingJsonEncoder.beginStructure(serialDescriptor);
        DuplicateMemory.Companion companion = DuplicateMemory.Companion;
        boolean shouldEncodeElementDefault = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        boolean z = value.enabled;
        if (shouldEncodeElementDefault || !z) {
            beginStructure.encodeBooleanElement(serialDescriptor, 0, z);
        }
        boolean shouldEncodeElementDefault2 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        EmptyMap emptyMap = EmptyMap.INSTANCE;
        KSerializer[] kSerializerArr = DuplicateMemory.$childSerializers;
        Map map = value.pairs;
        if (shouldEncodeElementDefault2 || !Intrinsics.areEqual(map, emptyMap)) {
            beginStructure.encodeSerializableElement(serialDescriptor, 1, kSerializerArr[1], map);
        }
        boolean shouldEncodeElementDefault3 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        Map map2 = value.rules;
        if (shouldEncodeElementDefault3 || !Intrinsics.areEqual(map2, emptyMap)) {
            beginStructure.encodeSerializableElement(serialDescriptor, 2, kSerializerArr[2], map2);
        }
        boolean shouldEncodeElementDefault4 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        EmptyList emptyList = EmptyList.INSTANCE;
        List list = value.manualGroups;
        if (shouldEncodeElementDefault4 || !Intrinsics.areEqual(list, emptyList)) {
            beginStructure.encodeSerializableElement(serialDescriptor, 3, kSerializerArr[3], list);
        }
        boolean shouldEncodeElementDefault5 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        List list2 = value.preferredKeepers;
        if (shouldEncodeElementDefault5 || !Intrinsics.areEqual(list2, emptyList)) {
            beginStructure.encodeSerializableElement(serialDescriptor, 4, kSerializerArr[4], list2);
        }
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return EnumsKt.EMPTY_SERIALIZER_ARRAY;
    }
}
