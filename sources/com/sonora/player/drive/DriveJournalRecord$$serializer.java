package com.sonora.player.drive;

import androidx.compose.foundation.layout.OffsetKt;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.drive.DriveJournalRecord;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.internal.StreamingJsonEncoder;

/* loaded from: classes.dex */
public final /* synthetic */ class DriveJournalRecord$$serializer implements GeneratedSerializer {
    public static final DriveJournalRecord$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        DriveJournalRecord$$serializer driveJournalRecord$$serializer = new DriveJournalRecord$$serializer();
        INSTANCE = driveJournalRecord$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sonora.player.drive.DriveJournalRecord", driveJournalRecord$$serializer, 6);
        pluginGeneratedSerialDescriptor.addElement("kind", false);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("entry", true);
        pluginGeneratedSerialDescriptor.addElement("fresh", true);
        pluginGeneratedSerialDescriptor.addElement("video", true);
        pluginGeneratedSerialDescriptor.addElement("expected", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        KSerializer kSerializer = DriveJournalRecord.$childSerializers[0];
        KSerializer nullable = Collections.getNullable(DriveIndexEntry$$serializer.INSTANCE);
        KSerializer nullable2 = Collections.getNullable(LongSerializer.INSTANCE);
        BooleanSerializer booleanSerializer = BooleanSerializer.INSTANCE;
        return new KSerializer[]{kSerializer, StringSerializer.INSTANCE, nullable, booleanSerializer, booleanSerializer, nullable2};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder beginStructure = decoder.beginStructure(serialDescriptor);
        KSerializer[] kSerializerArr = DriveJournalRecord.$childSerializers;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        DriveJournalRecord.Kind kind = null;
        String str = null;
        DriveIndexEntry driveIndexEntry = null;
        Long l = null;
        boolean z3 = true;
        while (z3) {
            int decodeElementIndex = beginStructure.decodeElementIndex(serialDescriptor);
            switch (decodeElementIndex) {
                case -1:
                    z3 = false;
                    break;
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    kind = (DriveJournalRecord.Kind) beginStructure.decodeSerializableElement(serialDescriptor, 0, kSerializerArr[0], kind);
                    i |= 1;
                    break;
                case 1:
                    str = beginStructure.decodeStringElement(serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    driveIndexEntry = (DriveIndexEntry) beginStructure.decodeNullableSerializableElement(serialDescriptor, 2, DriveIndexEntry$$serializer.INSTANCE, driveIndexEntry);
                    i |= 4;
                    break;
                case 3:
                    z = beginStructure.decodeBooleanElement(serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    z2 = beginStructure.decodeBooleanElement(serialDescriptor, 4);
                    i |= 16;
                    break;
                case OffsetKt.Right /* 5 */:
                    l = (Long) beginStructure.decodeNullableSerializableElement(serialDescriptor, 5, LongSerializer.INSTANCE, l);
                    i |= 32;
                    break;
                default:
                    throw new UnknownFieldException(decodeElementIndex);
            }
        }
        beginStructure.endStructure(serialDescriptor);
        return new DriveJournalRecord(i, kind, str, driveIndexEntry, z, z2, l);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(StreamingJsonEncoder streamingJsonEncoder, Object obj) {
        DriveJournalRecord value = (DriveJournalRecord) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        StreamingJsonEncoder beginStructure = streamingJsonEncoder.beginStructure(serialDescriptor);
        beginStructure.encodeSerializableElement(serialDescriptor, 0, DriveJournalRecord.$childSerializers[0], value.kind);
        beginStructure.encodeStringElement(serialDescriptor, 1, value.id);
        boolean shouldEncodeElementDefault = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        DriveIndexEntry driveIndexEntry = value.entry;
        if (shouldEncodeElementDefault || driveIndexEntry != null) {
            beginStructure.encodeNullableSerializableElement(serialDescriptor, 2, DriveIndexEntry$$serializer.INSTANCE, driveIndexEntry);
        }
        boolean shouldEncodeElementDefault2 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        boolean z = value.fresh;
        if (shouldEncodeElementDefault2 || z) {
            beginStructure.encodeBooleanElement(serialDescriptor, 3, z);
        }
        boolean shouldEncodeElementDefault3 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        boolean z2 = value.video;
        if (shouldEncodeElementDefault3 || z2) {
            beginStructure.encodeBooleanElement(serialDescriptor, 4, z2);
        }
        boolean shouldEncodeElementDefault4 = beginStructure.shouldEncodeElementDefault(serialDescriptor);
        Long l = value.expected;
        if (shouldEncodeElementDefault4 || l != null) {
            beginStructure.encodeNullableSerializableElement(serialDescriptor, 5, LongSerializer.INSTANCE, l);
        }
        beginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return EnumsKt.EMPTY_SERIALIZER_ARRAY;
    }
}
