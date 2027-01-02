package com.sonora.player.library;

import androidx.compose.foundation.layout.OffsetKt;
import coil.util.Collections;
import coil.util.Lifecycles;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.internal.StreamingJsonEncoder;

/* loaded from: classes.dex */
public final /* synthetic */ class Track$$serializer implements GeneratedSerializer {
    public static final Track$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        Track$$serializer track$$serializer = new Track$$serializer();
        INSTANCE = track$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sonora.player.library.Track", track$$serializer, 36);
        pluginGeneratedSerialDescriptor.addElement("id", true);
        pluginGeneratedSerialDescriptor.addElement("rootId", true);
        pluginGeneratedSerialDescriptor.addElement("relativePath", true);
        pluginGeneratedSerialDescriptor.addElement("path", true);
        pluginGeneratedSerialDescriptor.addElement("title", true);
        pluginGeneratedSerialDescriptor.addElement("artist", true);
        pluginGeneratedSerialDescriptor.addElement("albumArtist", true);
        pluginGeneratedSerialDescriptor.addElement("album", true);
        pluginGeneratedSerialDescriptor.addElement("genre", true);
        pluginGeneratedSerialDescriptor.addElement("composer", true);
        pluginGeneratedSerialDescriptor.addElement("year", true);
        pluginGeneratedSerialDescriptor.addElement("trackNumber", true);
        pluginGeneratedSerialDescriptor.addElement("trackTotal", true);
        pluginGeneratedSerialDescriptor.addElement("discNumber", true);
        pluginGeneratedSerialDescriptor.addElement("comment", true);
        pluginGeneratedSerialDescriptor.addElement("lyrics", true);
        pluginGeneratedSerialDescriptor.addElement("duration", true);
        pluginGeneratedSerialDescriptor.addElement("sampleRate", true);
        pluginGeneratedSerialDescriptor.addElement("channelCount", true);
        pluginGeneratedSerialDescriptor.addElement("bitDepth", true);
        pluginGeneratedSerialDescriptor.addElement("bitrate", true);
        pluginGeneratedSerialDescriptor.addElement("fileSize", true);
        pluginGeneratedSerialDescriptor.addElement("fileExtension", true);
        pluginGeneratedSerialDescriptor.addElement("codec", true);
        pluginGeneratedSerialDescriptor.addElement("replayGainTrack", true);
        pluginGeneratedSerialDescriptor.addElement("replayGainAlbum", true);
        pluginGeneratedSerialDescriptor.addElement("peakTrack", true);
        pluginGeneratedSerialDescriptor.addElement("cueStart", true);
        pluginGeneratedSerialDescriptor.addElement("cueEnd", true);
        pluginGeneratedSerialDescriptor.addElement("dateAdded", true);
        pluginGeneratedSerialDescriptor.addElement("dateModified", true);
        pluginGeneratedSerialDescriptor.addElement("playCount", true);
        pluginGeneratedSerialDescriptor.addElement("lastPlayed", true);
        pluginGeneratedSerialDescriptor.addElement("rating", true);
        pluginGeneratedSerialDescriptor.addElement("artworkKey", true);
        pluginGeneratedSerialDescriptor.addElement("hasEmbeddedArtwork", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        KSerializer nullable = Collections.getNullable(stringSerializer);
        IntSerializer intSerializer = IntSerializer.INSTANCE;
        KSerializer nullable2 = Collections.getNullable(intSerializer);
        KSerializer nullable3 = Collections.getNullable(intSerializer);
        KSerializer nullable4 = Collections.getNullable(intSerializer);
        KSerializer nullable5 = Collections.getNullable(intSerializer);
        KSerializer nullable6 = Collections.getNullable(stringSerializer);
        DoubleSerializer doubleSerializer = DoubleSerializer.INSTANCE;
        KSerializer nullable7 = Collections.getNullable(intSerializer);
        KSerializer nullable8 = Collections.getNullable(intSerializer);
        LongSerializer longSerializer = LongSerializer.INSTANCE;
        FloatSerializer floatSerializer = FloatSerializer.INSTANCE;
        return new KSerializer[]{stringSerializer, nullable, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, stringSerializer, nullable2, nullable3, nullable4, nullable5, stringSerializer, nullable6, doubleSerializer, doubleSerializer, intSerializer, nullable7, nullable8, longSerializer, stringSerializer, stringSerializer, Collections.getNullable(floatSerializer), Collections.getNullable(floatSerializer), Collections.getNullable(floatSerializer), Collections.getNullable(doubleSerializer), Collections.getNullable(doubleSerializer), longSerializer, longSerializer, intSerializer, Collections.getNullable(longSerializer), intSerializer, Collections.getNullable(stringSerializer), BooleanSerializer.INSTANCE};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        Integer num;
        Long l;
        String str;
        Integer num2;
        Integer num3;
        Float f;
        Double d;
        String str2;
        Integer num4;
        Integer num5;
        Long l2;
        String str3;
        Integer num6;
        Integer num7;
        Float f2;
        String str4;
        int i;
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        Long l3 = null;
        Float f3 = null;
        Integer num8 = null;
        Integer num9 = null;
        Double d2 = null;
        Double d3 = null;
        Float f4 = null;
        Float f5 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        String str13 = null;
        String str14 = null;
        String str15 = null;
        Integer num10 = null;
        Integer num11 = null;
        String str16 = null;
        String str17 = null;
        double d4 = 0.0d;
        double d5 = 0.0d;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        boolean z = true;
        int i5 = 0;
        int i6 = 0;
        boolean z2 = false;
        String str18 = null;
        Integer num12 = null;
        Integer num13 = null;
        String str19 = null;
        while (z) {
            Integer num14 = num12;
            int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
            switch (decodeElementIndex) {
                case -1:
                    num = num8;
                    l = l3;
                    str = str18;
                    num2 = num13;
                    num3 = num14;
                    f = f3;
                    String str20 = str14;
                    d = d3;
                    str2 = str20;
                    z = false;
                    f3 = f;
                    num8 = num;
                    num14 = num3;
                    num4 = num2;
                    l3 = l;
                    str18 = str;
                    Double d6 = d;
                    str14 = str2;
                    d3 = d6;
                    num12 = num14;
                    num13 = num4;
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    num = num8;
                    l = l3;
                    str = str18;
                    num2 = num13;
                    num3 = num14;
                    f = f3;
                    String str21 = str14;
                    d = d3;
                    str2 = str21;
                    str13 = beginStructure.decodeStringElement(serialDescriptor, 0);
                    i2 |= 1;
                    f3 = f;
                    num8 = num;
                    num14 = num3;
                    num4 = num2;
                    l3 = l;
                    str18 = str;
                    Double d62 = d;
                    str14 = str2;
                    d3 = d62;
                    num12 = num14;
                    num13 = num4;
                case 1:
                    i2 |= 2;
                    d3 = d3;
                    f3 = f3;
                    num8 = num8;
                    num14 = num14;
                    num4 = num13;
                    str14 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, str14);
                    l3 = l3;
                    str18 = str18;
                    num12 = num14;
                    num13 = num4;
                case 2:
                    num5 = num8;
                    l2 = l3;
                    str3 = str18;
                    num6 = num13;
                    num7 = num14;
                    f2 = f3;
                    i2 |= 4;
                    str12 = beginStructure.decodeStringElement(serialDescriptor, 2);
                    f3 = f2;
                    num8 = num5;
                    num14 = num7;
                    num4 = num6;
                    l3 = l2;
                    str18 = str3;
                    num12 = num14;
                    num13 = num4;
                case 3:
                    num5 = num8;
                    l2 = l3;
                    str3 = str18;
                    num6 = num13;
                    num7 = num14;
                    f2 = f3;
                    i2 |= 8;
                    str11 = beginStructure.decodeStringElement(serialDescriptor, 3);
                    f3 = f2;
                    num8 = num5;
                    num14 = num7;
                    num4 = num6;
                    l3 = l2;
                    str18 = str3;
                    num12 = num14;
                    num13 = num4;
                case 4:
                    num5 = num8;
                    l2 = l3;
                    str3 = str18;
                    num6 = num13;
                    num7 = num14;
                    f2 = f3;
                    i2 |= 16;
                    str5 = beginStructure.decodeStringElement(serialDescriptor, 4);
                    f3 = f2;
                    num8 = num5;
                    num14 = num7;
                    num4 = num6;
                    l3 = l2;
                    str18 = str3;
                    num12 = num14;
                    num13 = num4;
                case OffsetKt.Right /* 5 */:
                    num5 = num8;
                    l2 = l3;
                    str3 = str18;
                    num6 = num13;
                    num7 = num14;
                    f2 = f3;
                    i2 |= 32;
                    str6 = beginStructure.decodeStringElement(serialDescriptor, 5);
                    f3 = f2;
                    num8 = num5;
                    num14 = num7;
                    num4 = num6;
                    l3 = l2;
                    str18 = str3;
                    num12 = num14;
                    num13 = num4;
                case OffsetKt.End /* 6 */:
                    num5 = num8;
                    l2 = l3;
                    str3 = str18;
                    num6 = num13;
                    num7 = num14;
                    f2 = f3;
                    i2 |= 64;
                    str7 = beginStructure.decodeStringElement(serialDescriptor, 6);
                    f3 = f2;
                    num8 = num5;
                    num14 = num7;
                    num4 = num6;
                    l3 = l2;
                    str18 = str3;
                    num12 = num14;
                    num13 = num4;
                case 7:
                    num5 = num8;
                    l2 = l3;
                    str3 = str18;
                    num6 = num13;
                    num7 = num14;
                    f2 = f3;
                    i2 |= 128;
                    str8 = beginStructure.decodeStringElement(serialDescriptor, 7);
                    f3 = f2;
                    num8 = num5;
                    num14 = num7;
                    num4 = num6;
                    l3 = l2;
                    str18 = str3;
                    num12 = num14;
                    num13 = num4;
                case 8:
                    num5 = num8;
                    l2 = l3;
                    str3 = str18;
                    num6 = num13;
                    num7 = num14;
                    f2 = f3;
                    i2 |= 256;
                    str9 = beginStructure.decodeStringElement(serialDescriptor, 8);
                    f3 = f2;
                    num8 = num5;
                    num14 = num7;
                    num4 = num6;
                    l3 = l2;
                    str18 = str3;
                    num12 = num14;
                    num13 = num4;
                case OffsetKt.Start /* 9 */:
                    num5 = num8;
                    l2 = l3;
                    str3 = str18;
                    num6 = num13;
                    num7 = num14;
                    f2 = f3;
                    i2 |= 512;
                    str10 = beginStructure.decodeStringElement(serialDescriptor, 9);
                    f3 = f2;
                    num8 = num5;
                    num14 = num7;
                    num4 = num6;
                    l3 = l2;
                    str18 = str3;
                    num12 = num14;
                    num13 = num4;
                case OffsetKt.Left /* 10 */:
                    l2 = l3;
                    str3 = str18;
                    num6 = num13;
                    num7 = num14;
                    f2 = f3;
                    num5 = num8;
                    i2 |= 1024;
                    num10 = (Integer) beginStructure.decodeNullableSerializableElement(serialDescriptor, 10, IntSerializer.INSTANCE, num10);
                    f3 = f2;
                    num8 = num5;
                    num14 = num7;
                    num4 = num6;
                    l3 = l2;
                    str18 = str3;
                    num12 = num14;
                    num13 = num4;
                case 11:
                    i2 |= 2048;
                    num11 = (Integer) beginStructure.decodeNullableSerializableElement(serialDescriptor, 11, IntSerializer.INSTANCE, num11);
                    num4 = num13;
                    f3 = f3;
                    str18 = str18;
                    num14 = num14;
                    l3 = l3;
                    num12 = num14;
                    num13 = num4;
                case 12:
                    str4 = str18;
                    i2 |= 4096;
                    num14 = (Integer) beginStructure.decodeNullableSerializableElement(serialDescriptor, 12, IntSerializer.INSTANCE, num14);
                    num4 = num13;
                    l3 = l3;
                    str18 = str4;
                    num12 = num14;
                    num13 = num4;
                case 13:
                    str4 = str18;
                    i2 |= 8192;
                    num4 = (Integer) beginStructure.decodeNullableSerializableElement(serialDescriptor, 13, IntSerializer.INSTANCE, num13);
                    str18 = str4;
                    num12 = num14;
                    num13 = num4;
                case 14:
                    num4 = num13;
                    i2 |= 16384;
                    str15 = beginStructure.decodeStringElement(serialDescriptor, 14);
                    num12 = num14;
                    num13 = num4;
                case OffsetKt.Horizontal /* 15 */:
                    num4 = num13;
                    i2 |= 32768;
                    str19 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 15, StringSerializer.INSTANCE, str19);
                    num12 = num14;
                    num13 = num4;
                case 16:
                    num4 = num13;
                    i2 |= 65536;
                    d4 = beginStructure.decodeDoubleElement(serialDescriptor, 16);
                    num12 = num14;
                    num13 = num4;
                case 17:
                    num4 = num13;
                    i2 |= 131072;
                    d5 = beginStructure.decodeDoubleElement(serialDescriptor, 17);
                    num12 = num14;
                    num13 = num4;
                case 18:
                    num4 = num13;
                    i4 = beginStructure.decodeIntElement(serialDescriptor, 18);
                    i = 262144;
                    i2 |= i;
                    num12 = num14;
                    num13 = num4;
                case 19:
                    num4 = num13;
                    i2 |= 524288;
                    num9 = (Integer) beginStructure.decodeNullableSerializableElement(serialDescriptor, 19, IntSerializer.INSTANCE, num9);
                    num12 = num14;
                    num13 = num4;
                case 20:
                    num4 = num13;
                    num8 = (Integer) beginStructure.decodeNullableSerializableElement(serialDescriptor, 20, IntSerializer.INSTANCE, num8);
                    i = 1048576;
                    i2 |= i;
                    num12 = num14;
                    num13 = num4;
                case 21:
                    num4 = num13;
                    i2 |= 2097152;
                    j = beginStructure.decodeLongElement(serialDescriptor, 21);
                    num12 = num14;
                    num13 = num4;
                case 22:
                    num4 = num13;
                    i2 |= 4194304;
                    str16 = beginStructure.decodeStringElement(serialDescriptor, 22);
                    num12 = num14;
                    num13 = num4;
                case 23:
                    num4 = num13;
                    i2 |= 8388608;
                    str17 = beginStructure.decodeStringElement(serialDescriptor, 23);
                    num12 = num14;
                    num13 = num4;
                case 24:
                    num4 = num13;
                    f3 = (Float) beginStructure.decodeNullableSerializableElement(serialDescriptor, 24, FloatSerializer.INSTANCE, f3);
                    i = 16777216;
                    i2 |= i;
                    num12 = num14;
                    num13 = num4;
                case 25:
                    num4 = num13;
                    i2 |= 33554432;
                    f5 = (Float) beginStructure.decodeNullableSerializableElement(serialDescriptor, 25, FloatSerializer.INSTANCE, f5);
                    num12 = num14;
                    num13 = num4;
                case 26:
                    num4 = num13;
                    i2 |= 67108864;
                    f4 = (Float) beginStructure.decodeNullableSerializableElement(serialDescriptor, 26, FloatSerializer.INSTANCE, f4);
                    num12 = num14;
                    num13 = num4;
                case 27:
                    num4 = num13;
                    i2 |= 134217728;
                    d2 = (Double) beginStructure.decodeNullableSerializableElement(serialDescriptor, 27, DoubleSerializer.INSTANCE, d2);
                    num12 = num14;
                    num13 = num4;
                case 28:
                    num4 = num13;
                    i2 |= 268435456;
                    d3 = (Double) beginStructure.decodeNullableSerializableElement(serialDescriptor, 28, DoubleSerializer.INSTANCE, d3);
                    num12 = num14;
                    num13 = num4;
                case 29:
                    num4 = num13;
                    i2 |= 536870912;
                    j2 = beginStructure.decodeLongElement(serialDescriptor, 29);
                    num12 = num14;
                    num13 = num4;
                case 30:
                    num4 = num13;
                    i2 |= 1073741824;
                    j3 = beginStructure.decodeLongElement(serialDescriptor, 30);
                    num12 = num14;
                    num13 = num4;
                case 31:
                    num4 = num13;
                    i5 = beginStructure.decodeIntElement(serialDescriptor, 31);
                    i = Integer.MIN_VALUE;
                    i2 |= i;
                    num12 = num14;
                    num13 = num4;
                case 32:
                    num4 = num13;
                    l3 = (Long) beginStructure.decodeNullableSerializableElement(serialDescriptor, 32, LongSerializer.INSTANCE, l3);
                    i3 |= 1;
                    num12 = num14;
                    num13 = num4;
                case 33:
                    num4 = num13;
                    i6 = beginStructure.decodeIntElement(serialDescriptor, 33);
                    i3 |= 2;
                    num12 = num14;
                    num13 = num4;
                case 34:
                    num4 = num13;
                    str18 = (String) beginStructure.decodeNullableSerializableElement(serialDescriptor, 34, StringSerializer.INSTANCE, str18);
                    i3 |= 4;
                    num12 = num14;
                    num13 = num4;
                case 35:
                    z2 = beginStructure.decodeBooleanElement(serialDescriptor, 35);
                    i3 |= 8;
                    num4 = num13;
                    num12 = num14;
                    num13 = num4;
                default:
                    throw new UnknownFieldException(decodeElementIndex);
            }
        }
        Float f6 = f3;
        Integer num15 = num8;
        Long l4 = l3;
        String str22 = str18;
        Integer num16 = num10;
        Integer num17 = num11;
        String str23 = str14;
        beginStructure.endStructure(serialDescriptor);
        return new Track(i2, i3, str13, str23, str12, str11, str5, str6, str7, str8, str9, str10, num16, num17, num12, num13, str15, str19, d4, d5, i4, num9, num15, j, str16, str17, f6, f5, f4, d2, d3, j2, j3, i5, l4, i6, str22, z2);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(StreamingJsonEncoder streamingJsonEncoder, Object obj) {
        Track value = (Track) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        StreamingJsonEncoder beginStructure = streamingJsonEncoder.beginStructure(serialDescriptor);
        boolean shouldEncodeElementDefault = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        String str = value.id;
        if (shouldEncodeElementDefault || !Intrinsics.areEqual(str, Lifecycles.newId())) {
            beginStructure.encodeStringElement(serialDescriptor, 0, str);
        }
        boolean shouldEncodeElementDefault2 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        String str2 = value.rootId;
        if (shouldEncodeElementDefault2 || str2 != null) {
            beginStructure.encodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, str2);
        }
        boolean shouldEncodeElementDefault3 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        String str3 = value.relativePath;
        if (shouldEncodeElementDefault3 || !Intrinsics.areEqual(str3, "")) {
            beginStructure.encodeStringElement(serialDescriptor, 2, str3);
        }
        boolean shouldEncodeElementDefault4 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        String str4 = value.path;
        if (shouldEncodeElementDefault4 || !Intrinsics.areEqual(str4, "")) {
            beginStructure.encodeStringElement(serialDescriptor, 3, str4);
        }
        boolean shouldEncodeElementDefault5 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        String str5 = value.title;
        if (shouldEncodeElementDefault5 || !Intrinsics.areEqual(str5, "")) {
            beginStructure.encodeStringElement(serialDescriptor, 4, str5);
        }
        boolean shouldEncodeElementDefault6 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        String str6 = value.artist;
        if (shouldEncodeElementDefault6 || !Intrinsics.areEqual(str6, "")) {
            beginStructure.encodeStringElement(serialDescriptor, 5, str6);
        }
        boolean shouldEncodeElementDefault7 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        String str7 = value.albumArtist;
        if (shouldEncodeElementDefault7 || !Intrinsics.areEqual(str7, "")) {
            beginStructure.encodeStringElement(serialDescriptor, 6, str7);
        }
        boolean shouldEncodeElementDefault8 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        String str8 = value.album;
        if (shouldEncodeElementDefault8 || !Intrinsics.areEqual(str8, "")) {
            beginStructure.encodeStringElement(serialDescriptor, 7, str8);
        }
        boolean shouldEncodeElementDefault9 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        String str9 = value.genre;
        if (shouldEncodeElementDefault9 || !Intrinsics.areEqual(str9, "")) {
            beginStructure.encodeStringElement(serialDescriptor, 8, str9);
        }
        boolean shouldEncodeElementDefault10 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        String str10 = value.composer;
        if (shouldEncodeElementDefault10 || !Intrinsics.areEqual(str10, "")) {
            beginStructure.encodeStringElement(serialDescriptor, 9, str10);
        }
        boolean shouldEncodeElementDefault11 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        Integer num = value.year;
        if (shouldEncodeElementDefault11 || num != null) {
            beginStructure.encodeNullableSerializableElement(serialDescriptor, 10, IntSerializer.INSTANCE, num);
        }
        boolean shouldEncodeElementDefault12 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        Integer num2 = value.trackNumber;
        if (shouldEncodeElementDefault12 || num2 != null) {
            beginStructure.encodeNullableSerializableElement(serialDescriptor, 11, IntSerializer.INSTANCE, num2);
        }
        boolean shouldEncodeElementDefault13 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        Integer num3 = value.trackTotal;
        if (shouldEncodeElementDefault13 || num3 != null) {
            beginStructure.encodeNullableSerializableElement(serialDescriptor, 12, IntSerializer.INSTANCE, num3);
        }
        boolean shouldEncodeElementDefault14 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        Integer num4 = value.discNumber;
        if (shouldEncodeElementDefault14 || num4 != null) {
            beginStructure.encodeNullableSerializableElement(serialDescriptor, 13, IntSerializer.INSTANCE, num4);
        }
        boolean shouldEncodeElementDefault15 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        String str11 = value.comment;
        if (shouldEncodeElementDefault15 || !Intrinsics.areEqual(str11, "")) {
            beginStructure.encodeStringElement(serialDescriptor, 14, str11);
        }
        boolean shouldEncodeElementDefault16 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        String str12 = value.lyrics;
        if (shouldEncodeElementDefault16 || str12 != null) {
            beginStructure.encodeNullableSerializableElement(serialDescriptor, 15, StringSerializer.INSTANCE, str12);
        }
        boolean shouldEncodeElementDefault17 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        double d = value.duration;
        if (shouldEncodeElementDefault17 || Double.compare(d, 0.0d) != 0) {
            beginStructure.encodeDoubleElement(serialDescriptor, 16, d);
        }
        boolean shouldEncodeElementDefault18 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        double d2 = value.sampleRate;
        if (shouldEncodeElementDefault18 || Double.compare(d2, 0.0d) != 0) {
            beginStructure.encodeDoubleElement(serialDescriptor, 17, d2);
        }
        boolean shouldEncodeElementDefault19 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        int i = value.channelCount;
        if (shouldEncodeElementDefault19 || i != 2) {
            beginStructure.encodeIntElement(18, i, serialDescriptor);
        }
        boolean shouldEncodeElementDefault20 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        Integer num5 = value.bitDepth;
        if (shouldEncodeElementDefault20 || num5 != null) {
            beginStructure.encodeNullableSerializableElement(serialDescriptor, 19, IntSerializer.INSTANCE, num5);
        }
        boolean shouldEncodeElementDefault21 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        Integer num6 = value.bitrate;
        if (shouldEncodeElementDefault21 || num6 != null) {
            beginStructure.encodeNullableSerializableElement(serialDescriptor, 20, IntSerializer.INSTANCE, num6);
        }
        boolean shouldEncodeElementDefault22 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        long j = value.fileSize;
        if (shouldEncodeElementDefault22 || j != 0) {
            beginStructure.encodeLongElement(serialDescriptor, 21, j);
        }
        boolean shouldEncodeElementDefault23 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        String str13 = value.fileExtension;
        if (shouldEncodeElementDefault23 || !Intrinsics.areEqual(str13, "")) {
            beginStructure.encodeStringElement(serialDescriptor, 22, str13);
        }
        boolean shouldEncodeElementDefault24 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        String str14 = value.codec;
        if (shouldEncodeElementDefault24 || !Intrinsics.areEqual(str14, "")) {
            beginStructure.encodeStringElement(serialDescriptor, 23, str14);
        }
        boolean shouldEncodeElementDefault25 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        Float f = value.replayGainTrack;
        if (shouldEncodeElementDefault25 || f != null) {
            beginStructure.encodeNullableSerializableElement(serialDescriptor, 24, FloatSerializer.INSTANCE, f);
        }
        boolean shouldEncodeElementDefault26 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        Float f2 = value.replayGainAlbum;
        if (shouldEncodeElementDefault26 || f2 != null) {
            beginStructure.encodeNullableSerializableElement(serialDescriptor, 25, FloatSerializer.INSTANCE, f2);
        }
        boolean shouldEncodeElementDefault27 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        Float f3 = value.peakTrack;
        if (shouldEncodeElementDefault27 || f3 != null) {
            beginStructure.encodeNullableSerializableElement(serialDescriptor, 26, FloatSerializer.INSTANCE, f3);
        }
        boolean shouldEncodeElementDefault28 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        Double d3 = value.cueStart;
        if (shouldEncodeElementDefault28 || d3 != null) {
            beginStructure.encodeNullableSerializableElement(serialDescriptor, 27, DoubleSerializer.INSTANCE, d3);
        }
        boolean shouldEncodeElementDefault29 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        Double d4 = value.cueEnd;
        if (shouldEncodeElementDefault29 || d4 != null) {
            beginStructure.encodeNullableSerializableElement(serialDescriptor, 28, DoubleSerializer.INSTANCE, d4);
        }
        boolean shouldEncodeElementDefault30 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        long j2 = value.dateAdded;
        if (shouldEncodeElementDefault30 || j2 != System.currentTimeMillis()) {
            beginStructure.encodeLongElement(serialDescriptor, 29, j2);
        }
        boolean shouldEncodeElementDefault31 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        long j3 = value.dateModified;
        if (shouldEncodeElementDefault31 || j3 != System.currentTimeMillis()) {
            beginStructure.encodeLongElement(serialDescriptor, 30, j3);
        }
        boolean shouldEncodeElementDefault32 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        int i2 = value.playCount;
        if (shouldEncodeElementDefault32 || i2 != 0) {
            beginStructure.encodeIntElement(31, i2, serialDescriptor);
        }
        boolean shouldEncodeElementDefault33 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        Long l = value.lastPlayed;
        if (shouldEncodeElementDefault33 || l != null) {
            beginStructure.encodeNullableSerializableElement(serialDescriptor, 32, LongSerializer.INSTANCE, l);
        }
        boolean shouldEncodeElementDefault34 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        int i3 = value.rating;
        if (shouldEncodeElementDefault34 || i3 != 0) {
            beginStructure.encodeIntElement(33, i3, serialDescriptor);
        }
        boolean shouldEncodeElementDefault35 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        String str15 = value.artworkKey;
        if (shouldEncodeElementDefault35 || str15 != null) {
            beginStructure.encodeNullableSerializableElement(serialDescriptor, 34, StringSerializer.INSTANCE, str15);
        }
        boolean shouldEncodeElementDefault36 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        boolean z = value.hasEmbeddedArtwork;
        if (shouldEncodeElementDefault36 || z) {
            beginStructure.encodeBooleanElement(serialDescriptor, 35, z);
        }
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return EnumsKt.EMPTY_SERIALIZER_ARRAY;
    }
}
