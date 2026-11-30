package androidx.media3.container;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import com.google.common.base.Joiner;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.time.DurationKt;

/* loaded from: classes.dex */
public final class MdtaMetadataEntry implements Metadata.Entry {
    public static final Parcelable.Creator<MdtaMetadataEntry> CREATOR = new Metadata.AnonymousClass1(16);
    public final String key;
    public final int localeIndicator;
    public final int typeIndicator;
    public final byte[] value;

    public MdtaMetadataEntry(String str, byte[] bArr, int i, int i2) {
        validateData(i2, str, bArr);
        this.key = str;
        this.value = bArr;
        this.localeIndicator = i;
        this.typeIndicator = i2;
    }

    public static void validateData(int i, String str, byte[] bArr) {
        boolean z;
        byte b;
        str.getClass();
        switch (str) {
            case "com.android.capture.fps":
                if (i == 23 && bArr.length == 4) {
                    z = true;
                }
                Log.checkArgument(z);
                break;
            case "editable.tracks.samples.location":
                if (i == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    z = true;
                }
                Log.checkArgument(z);
                break;
            case "editable.tracks.length":
            case "editable.tracks.offset":
                if (i == 78 && bArr.length == 8) {
                    z = true;
                }
                Log.checkArgument(z);
                break;
            case "editable.tracks.map":
                Log.checkArgument(i == 0);
                break;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MdtaMetadataEntry.class != obj.getClass()) {
            return false;
        }
        MdtaMetadataEntry mdtaMetadataEntry = (MdtaMetadataEntry) obj;
        return this.key.equals(mdtaMetadataEntry.key) && Arrays.equals(this.value, mdtaMetadataEntry.value) && this.localeIndicator == mdtaMetadataEntry.localeIndicator && this.typeIndicator == mdtaMetadataEntry.typeIndicator;
    }

    public final ArrayList getEditableTrackTypesFromMap() {
        Log.checkState("Metadata is not an editable tracks map", this.key.equals("editable.tracks.map"));
        byte[] bArr = this.value;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i++) {
            arrayList.add(Integer.valueOf(bArr[i + 2]));
        }
        return arrayList;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.value) + Scale$$ExternalSyntheticOutline0.m(527, 31, this.key)) * 31) + this.localeIndicator) * 31) + this.typeIndicator;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008d A[LOOP:0: B:17:0x008a->B:19:0x008d, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String sb;
        String str = this.key;
        byte[] bArr = this.value;
        int i = this.typeIndicator;
        if (i == 0) {
            if (str.equals("editable.tracks.map")) {
                ArrayList editableTrackTypesFromMap = getEditableTrackTypesFromMap();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("track types = ");
                new Joiner(String.valueOf(',')).appendTo(sb2, editableTrackTypesFromMap.iterator());
                sb = sb2.toString();
            }
            int i2 = Util.SDK_INT;
            StringBuilder sb3 = new StringBuilder(bArr.length * 2);
            while (r2 < bArr.length) {
            }
            sb = sb3.toString();
        } else if (i == 1) {
            sb = Util.fromUtf8Bytes(bArr);
        } else if (i == 23) {
            sb = String.valueOf(Float.intBitsToFloat(DurationKt.fromByteArray(bArr)));
        } else if (i == 67) {
            sb = String.valueOf(DurationKt.fromByteArray(bArr));
        } else if (i != 75) {
            if (i == 78) {
                sb = String.valueOf(new ParsableByteArray(bArr).readUnsignedLongToLong());
            }
            int i22 = Util.SDK_INT;
            StringBuilder sb32 = new StringBuilder(bArr.length * 2);
            for (int i3 = 0; i3 < bArr.length; i3++) {
                sb32.append(Character.forDigit((bArr[i3] >> 4) & 15, 16));
                sb32.append(Character.forDigit(bArr[i3] & 15, 16));
            }
            sb = sb32.toString();
        } else {
            sb = String.valueOf(Byte.toUnsignedInt(bArr[0]));
        }
        return "mdta: key=" + str + ", value=" + sb;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.key);
        parcel.writeByteArray(this.value);
        parcel.writeInt(this.localeIndicator);
        parcel.writeInt(this.typeIndicator);
    }

    public MdtaMetadataEntry(Parcel parcel) {
        String readString = parcel.readString();
        int i = Util.SDK_INT;
        this.key = readString;
        byte[] createByteArray = parcel.createByteArray();
        this.value = createByteArray;
        this.localeIndicator = parcel.readInt();
        int readInt = parcel.readInt();
        this.typeIndicator = readInt;
        validateData(readInt, readString, createByteArray);
    }
}
