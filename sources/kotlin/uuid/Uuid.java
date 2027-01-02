package kotlin.uuid;

import coil.size.Dimension;
import java.io.Serializable;
import kotlin.text.Charsets;

/* loaded from: classes.dex */
public final class Uuid implements Serializable {
    public static final Uuid NIL = new Uuid(0, 0);
    public final long leastSignificantBits;
    public final long mostSignificantBits;

    public Uuid(long j, long j2) {
        this.mostSignificantBits = j;
        this.leastSignificantBits = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Uuid)) {
            return false;
        }
        Uuid uuid = (Uuid) obj;
        return this.mostSignificantBits == uuid.mostSignificantBits && this.leastSignificantBits == uuid.leastSignificantBits;
    }

    public final int hashCode() {
        long j = this.mostSignificantBits ^ this.leastSignificantBits;
        return ((int) (j >> 32)) ^ ((int) j);
    }

    public final String toString() {
        byte[] bArr = new byte[36];
        long j = this.leastSignificantBits;
        Dimension.access$formatBytesInto(j, bArr, 24, 6);
        bArr[23] = 45;
        Dimension.access$formatBytesInto(j >>> 48, bArr, 19, 2);
        bArr[18] = 45;
        long j2 = this.mostSignificantBits;
        Dimension.access$formatBytesInto(j2, bArr, 14, 2);
        bArr[13] = 45;
        Dimension.access$formatBytesInto(j2 >>> 16, bArr, 9, 2);
        bArr[8] = 45;
        Dimension.access$formatBytesInto(j2 >>> 32, bArr, 0, 4);
        return new String(bArr, Charsets.UTF_8);
    }
}
