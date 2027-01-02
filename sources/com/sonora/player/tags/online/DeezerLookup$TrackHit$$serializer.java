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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.internal.StreamingJsonEncoder;

/* loaded from: classes.dex */
public final /* synthetic */ class DeezerLookup$TrackHit$$serializer implements GeneratedSerializer {
    public static final DeezerLookup$TrackHit$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        DeezerLookup$TrackHit$$serializer deezerLookup$TrackHit$$serializer = new DeezerLookup$TrackHit$$serializer();
        INSTANCE = deezerLookup$TrackHit$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sonora.player.tags.online.DeezerLookup.TrackHit", deezerLookup$TrackHit$$serializer, 5);
        pluginGeneratedSerialDescriptor.addElement("id", true);
        pluginGeneratedSerialDescriptor.addElement("title", true);
        pluginGeneratedSerialDescriptor.addElement("duration", true);
        pluginGeneratedSerialDescriptor.addElement("artist", true);
        pluginGeneratedSerialDescriptor.addElement("album", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{Collections.getNullable(LongSerializer.INSTANCE), Collections.getNullable(StringSerializer.INSTANCE), Collections.getNullable(IntSerializer.INSTANCE), Collections.getNullable(DeezerLookup$ArtistRef$$serializer.INSTANCE), Collections.getNullable(DeezerLookup$AlbumRef$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        int i = 0;
        Long l = null;
        String str = null;
        Integer num = null;
        DeezerLookup.ArtistRef artistRef = null;
        DeezerLookup.AlbumRef albumRef = null;
        boolean z = true;
        while (z) {
            int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
            if (decodeElementIndex == -1) {
                z = false;
            } else if (decodeElementIndex == 0) {
                l = (Long) beginStructure.decodeNullableSerializableElement(serialDescriptor, 0, LongSerializer.INSTANCE, l);
                i |= 1;
            } else if (decodeElementIndex == 1) {
                str = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, str);
                i |= 2;
            } else if (decodeElementIndex == 2) {
                num = (Integer) beginStructure.decodeNullableSerializableElement(serialDescriptor, 2, IntSerializer.INSTANCE, num);
                i |= 4;
            } else if (decodeElementIndex == 3) {
                artistRef = (DeezerLookup.ArtistRef) beginStructure.decodeNullableSerializableElement(serialDescriptor, 3, DeezerLookup$ArtistRef$$serializer.INSTANCE, artistRef);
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
        return new DeezerLookup.TrackHit(i, l, str, num, artistRef, albumRef);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(StreamingJsonEncoder streamingJsonEncoder, Object obj) {
        DeezerLookup.TrackHit value = (DeezerLookup.TrackHit) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        StreamingJsonEncoder beginStructure = streamingJsonEncoder.beginStructure(serialDescriptor);
        boolean shouldEncodeElementDefault = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        Long l = value.id;
        if (shouldEncodeElementDefault || l != null) {
            beginStructure.encodeNullableSerializableElement(serialDescriptor, 0, LongSerializer.INSTANCE, l);
        }
        boolean shouldEncodeElementDefault2 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        String str = value.title;
        if (shouldEncodeElementDefault2 || str != null) {
            beginStructure.encodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, str);
        }
        boolean shouldEncodeElementDefault3 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        Integer num = value.duration;
        if (shouldEncodeElementDefault3 || num != null) {
            beginStructure.encodeNullableSerializableElement(serialDescriptor, 2, IntSerializer.INSTANCE, num);
        }
        boolean shouldEncodeElementDefault4 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        DeezerLookup.ArtistRef artistRef = value.artist;
        if (shouldEncodeElementDefault4 || artistRef != null) {
            beginStructure.encodeNullableSerializableElement(serialDescriptor, 3, DeezerLookup$ArtistRef$$serializer.INSTANCE, artistRef);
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
