package com.sonora.player.settings;

import androidx.compose.foundation.layout.OffsetKt;
import coil.util.Lifecycles;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.settings.EQBand;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.internal.StreamingJsonEncoder;

/* loaded from: classes.dex */
public final /* synthetic */ class EQBand$$serializer implements GeneratedSerializer {
    public static final EQBand$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        EQBand$$serializer eQBand$$serializer = new EQBand$$serializer();
        INSTANCE = eQBand$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sonora.player.settings.EQBand", eQBand$$serializer, 6);
        pluginGeneratedSerialDescriptor.addElement("id", true);
        pluginGeneratedSerialDescriptor.addElement("frequency", false);
        pluginGeneratedSerialDescriptor.addElement("gain", true);
        pluginGeneratedSerialDescriptor.addElement("bandwidth", true);
        pluginGeneratedSerialDescriptor.addElement("type", true);
        pluginGeneratedSerialDescriptor.addElement("bypass", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        KSerializer kSerializer = EQBand.$childSerializers[4];
        FloatSerializer floatSerializer = FloatSerializer.INSTANCE;
        return new KSerializer[]{StringSerializer.INSTANCE, floatSerializer, floatSerializer, floatSerializer, kSerializer, BooleanSerializer.INSTANCE};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        KSerializer[] kSerializerArr = EQBand.$childSerializers;
        int i = 0;
        boolean z = false;
        String str = null;
        EQBandType eQBandType = null;
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        boolean z2 = true;
        while (z2) {
            int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
            switch (decodeElementIndex) {
                case -1:
                    z2 = false;
                    break;
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    str = beginStructure.decodeStringElement(serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    f = beginStructure.decodeFloatElement(serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    f2 = beginStructure.decodeFloatElement(serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    f3 = beginStructure.decodeFloatElement(serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    eQBandType = (EQBandType) beginStructure.decodeSerializableElement(serialDescriptor, 4, kSerializerArr[4], eQBandType);
                    i |= 16;
                    break;
                case OffsetKt.Right /* 5 */:
                    z = beginStructure.decodeBooleanElement(serialDescriptor, 5);
                    i |= 32;
                    break;
                default:
                    throw new UnknownFieldException(decodeElementIndex);
            }
        }
        beginStructure.endStructure(serialDescriptor);
        return new EQBand(i, str, f, f2, f3, eQBandType, z);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(StreamingJsonEncoder streamingJsonEncoder, Object obj) {
        EQBand value = (EQBand) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        StreamingJsonEncoder beginStructure = streamingJsonEncoder.beginStructure(serialDescriptor);
        EQBand.Companion companion = EQBand.Companion;
        boolean shouldEncodeElementDefault = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        String str = value.id;
        if (shouldEncodeElementDefault || !Intrinsics.areEqual(str, Lifecycles.newId())) {
            beginStructure.encodeStringElement(serialDescriptor, 0, str);
        }
        beginStructure.encodeFloatElement(serialDescriptor, 1, value.frequency);
        boolean shouldEncodeElementDefault2 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        float f = value.gain;
        if (shouldEncodeElementDefault2 || Float.compare(f, 0.0f) != 0) {
            beginStructure.encodeFloatElement(serialDescriptor, 2, f);
        }
        boolean shouldEncodeElementDefault3 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        float f2 = value.bandwidth;
        if (shouldEncodeElementDefault3 || Float.compare(f2, 0.5f) != 0) {
            beginStructure.encodeFloatElement(serialDescriptor, 3, f2);
        }
        boolean shouldEncodeElementDefault4 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        EQBandType eQBandType = value.type;
        if (shouldEncodeElementDefault4 || eQBandType != EQBandType.parametric) {
            beginStructure.encodeSerializableElement(serialDescriptor, 4, EQBand.$childSerializers[4], eQBandType);
        }
        boolean shouldEncodeElementDefault5 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        boolean z = value.bypass;
        if (shouldEncodeElementDefault5 || z) {
            beginStructure.encodeBooleanElement(serialDescriptor, 5, z);
        }
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return EnumsKt.EMPTY_SERIALIZER_ARRAY;
    }
}
