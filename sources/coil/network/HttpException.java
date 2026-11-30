package coil.network;

import android.os.Parcel;

/* loaded from: classes.dex */
public final class HttpException extends RuntimeException {
    public HttpException(String str, Parcel parcel) {
        super(str + " Parcel: pos=" + parcel.dataPosition() + " size=" + parcel.dataSize());
    }
}
