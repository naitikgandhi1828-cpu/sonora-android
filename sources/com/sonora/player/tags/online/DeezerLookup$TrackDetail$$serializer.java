package com.sonora.player.tags.online;

import coil.util.Collections;
import com.sonora.player.tags.online.DeezerLookup;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.internal.StreamingJsonEncoder;

/* loaded from: classes.dex */
public final /* synthetic */ class DeezerLookup$TrackDetail$$serializer implements GeneratedSerializer {
    public static final DeezerLookup$TrackDetail$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        DeezerLookup$TrackDetail$$serializer deezerLookup$TrackDetail$$serializer = new DeezerLookup$TrackDetail$$serializer();
        INSTANCE = deezerLookup$TrackDetail$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sonora.player.tags.online.DeezerLookup.TrackDetail", deezerLookup$TrackDetail$$serializer, 5);
        pluginGeneratedSerialDescriptor.addElement("track_position", true);
        pluginGeneratedSerialDescriptor.addElement("disk_number", true);
        pluginGeneratedSerialDescriptor.addElement("release_date", true);
        pluginGeneratedSerialDescriptor.addElement("bpm", true);
        pluginGeneratedSerialDescriptor.addElement("album", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        IntSerializer intSerializer = IntSerializer.INSTANCE;
        return new KSerializer[]{Collections.getNullable(intSerializer), Collections.getNullable(intSerializer), Collections.getNullable(StringSerializer.INSTANCE), Collections.getNullable(DoubleSerializer.INSTANCE), Collections.getNullable(DeezerLookup$AlbumRef$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        int i = 0;
        Integer num = null;
        Integer num2 = null;
        String str = null;
        Double d = null;
        DeezerLookup.AlbumRef albumRef = null;
        boolean z = true;
        while (z) {
            int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
            if (decodeElementIndex == -1) {
                z = false;
            } else if (decodeElementIndex == 0) {
                num = (Integer) beginStructure.decodeNullableSerializableElement(serialDescriptor, 0, IntSerializer.INSTANCE, num);
                i |= 1;
            } else if (decodeElementIndex == 1) {
                num2 = (Integer) beginStructure.decodeNullableSerializableElement(serialDescriptor, 1, IntSerializer.INSTANCE, num2);
                i |= 2;
            } else if (decodeElementIndex == 2) {
                str = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, str);
                i |= 4;
            } else if (decodeElementIndex == 3) {
                d = (Double) beginStructure.decodeNullableSerializableElement(serialDescriptor, 3, DoubleSerializer.INSTANCE, d);
                i |= 8;
            } else {
                if (decodeElementIndex != 4) {
                    throw new UnknownFieldException(decodeElementIndex);
                }
                albumRef = (DeezerLookup.AlbumRef) beginStructure.decodeNullableSerializableElement(serialDescriptor, 4, DeezerLookup$AlbumRef$$serializer.INSTANCE, albumRef);
                i |= 16;
            }
        }
        beginStructure.endStructure(serialDescriptor);
        return new DeezerLookup.TrackDetail(i, num, num2, str, d, albumRef);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(StreamingJsonEncoder streamingJsonEncoder, Object obj) {
        DeezerLookup.TrackDetail value = (DeezerLookup.TrackDetail) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        StreamingJsonEncoder beginStructure = streamingJsonEncoder.beginStructure(serialDescriptor);
        boolean shouldEncodeElementDefault = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        Integer num = value.track_position;
        if (shouldEncodeElementDefault || num != null) {
            beginStructure.encodeNullableSerializableElement(serialDescriptor, 0, IntSerializer.INSTANCE, num);
        }
        boolean shouldEncodeElementDefault2 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        Integer num2 = value.disk_number;
        if (shouldEncodeElementDefault2 || num2 != null) {
            beginStructure.encodeNullableSerializableElement(serialDescriptor, 1, IntSerializer.INSTANCE, num2);
        }
        boolean shouldEncodeElementDefault3 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        String str = value.release_date;
        if (shouldEncodeElementDefault3 || str != null) {
            beginStructure.encodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, str);
        }
        boolean shouldEncodeElementDefault4 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        Double d = value.bpm;
        if (shouldEncodeElementDefault4 || d != null) {
            beginStructure.encodeNullableSerializableElement(serialDescriptor, 3, DoubleSerializer.INSTANCE, d);
        }
        boolean shouldEncodeElementDefault5 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        DeezerLookup.AlbumRef albumRef = value.album;
        if (shouldEncodeElementDefault5 || albumRef != null) {
            beginStructure.encodeNullableSerializableElement(serialDescriptor, 4, DeezerLookup$AlbumRef$$serializer.INSTANCE, albumRef);
        }
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return EnumsKt.EMPTY_SERIALIZER_ARRAY;
    }
}
