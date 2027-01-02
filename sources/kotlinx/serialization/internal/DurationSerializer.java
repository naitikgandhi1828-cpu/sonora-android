package kotlinx.serialization.internal;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationJvmKt;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.json.internal.StreamingJsonEncoder;

/* loaded from: classes.dex */
public final class DurationSerializer implements KSerializer {
    public static final DurationSerializer INSTANCE = new DurationSerializer();
    public static final PrimitiveSerialDescriptor descriptor = new PrimitiveSerialDescriptor("kotlin.time.Duration", PrimitiveKind.INT.INSTANCE$8);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        int i = Duration.$r8$clinit;
        String value = decoder.decodeString();
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            return new Duration(DurationKt.access$parseDuration(value));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m("Invalid ISO duration string format: '", value, "'."), e);
        }
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(StreamingJsonEncoder streamingJsonEncoder, Object obj) {
        long j;
        long j2 = ((Duration) obj).rawValue;
        int i = Duration.$r8$clinit;
        StringBuilder sb = new StringBuilder();
        if (j2 < 0) {
            sb.append('-');
        }
        sb.append("PT");
        boolean z = true;
        if (j2 < 0) {
            j = ((-(j2 >> 1)) << 1) + (((int) j2) & 1);
            int i2 = DurationJvmKt.$r8$clinit;
        } else {
            j = j2;
        }
        long m728toLongimpl = Duration.m728toLongimpl(j, DurationUnit.HOURS);
        int m728toLongimpl2 = Duration.m726isInfiniteimpl(j) ? 0 : (int) (Duration.m728toLongimpl(j, DurationUnit.MINUTES) % 60);
        int m728toLongimpl3 = Duration.m726isInfiniteimpl(j) ? 0 : (int) (Duration.m728toLongimpl(j, DurationUnit.SECONDS) % 60);
        int m725getNanosecondsComponentimpl = Duration.m725getNanosecondsComponentimpl(j);
        if (Duration.m726isInfiniteimpl(j2)) {
            m728toLongimpl = 9999999999999L;
        }
        boolean z2 = m728toLongimpl != 0;
        boolean z3 = (m728toLongimpl3 == 0 && m725getNanosecondsComponentimpl == 0) ? false : true;
        if (m728toLongimpl2 == 0 && (!z3 || !z2)) {
            z = false;
        }
        if (z2) {
            sb.append(m728toLongimpl);
            sb.append('H');
        }
        if (z) {
            sb.append(m728toLongimpl2);
            sb.append('M');
        }
        if (z3 || (!z2 && !z)) {
            Duration.m724appendFractionalimpl(sb, m728toLongimpl3, m725getNanosecondsComponentimpl, 9, "S", true);
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        streamingJsonEncoder.encodeString(sb2);
    }
}
