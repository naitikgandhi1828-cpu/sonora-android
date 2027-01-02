package androidx.media3.session;

import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import androidx.media3.common.util.Util;
import coil.size.Dimension;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class SessionTokenImplBase {
    public static final String FIELD_COMPONENT_NAME;
    public static final String FIELD_EXTRAS;
    public static final String FIELD_INTERFACE_VERSION;
    public static final String FIELD_ISESSION;
    public static final String FIELD_LIBRARY_VERSION;
    public static final String FIELD_PACKAGE_NAME;
    public static final String FIELD_PLATFORM_TOKEN;
    public static final String FIELD_SERVICE_NAME;
    public static final String FIELD_TYPE;
    public static final String FIELD_UID;
    public final Bundle extras;
    public final IBinder iSession;
    public final int interfaceVersion;
    public final int libraryVersion;
    public final String packageName;
    public final MediaSession.Token platformToken;
    public final String serviceName;
    public final int uid;

    static {
        int i = Util.SDK_INT;
        FIELD_UID = Integer.toString(0, 36);
        FIELD_TYPE = Integer.toString(1, 36);
        FIELD_LIBRARY_VERSION = Integer.toString(2, 36);
        FIELD_PACKAGE_NAME = Integer.toString(3, 36);
        FIELD_SERVICE_NAME = Integer.toString(4, 36);
        FIELD_COMPONENT_NAME = Integer.toString(5, 36);
        FIELD_ISESSION = Integer.toString(6, 36);
        FIELD_EXTRAS = Integer.toString(7, 36);
        FIELD_INTERFACE_VERSION = Integer.toString(8, 36);
        FIELD_PLATFORM_TOKEN = Integer.toString(9, 36);
    }

    public SessionTokenImplBase(int i, int i2, int i3, String str, IMediaSession iMediaSession, Bundle bundle, MediaSession.Token token) {
        str.getClass();
        IBinder asBinder = iMediaSession.asBinder();
        bundle.getClass();
        this.uid = i;
        this.libraryVersion = i2;
        this.interfaceVersion = i3;
        this.packageName = str;
        this.serviceName = "";
        this.iSession = asBinder;
        this.extras = bundle;
        this.platformToken = token;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SessionTokenImplBase)) {
            return false;
        }
        SessionTokenImplBase sessionTokenImplBase = (SessionTokenImplBase) obj;
        return this.uid == sessionTokenImplBase.uid && this.libraryVersion == sessionTokenImplBase.libraryVersion && this.interfaceVersion == sessionTokenImplBase.interfaceVersion && TextUtils.equals(this.packageName, sessionTokenImplBase.packageName) && TextUtils.equals(this.serviceName, sessionTokenImplBase.serviceName) && Dimension.equal(null, null) && Dimension.equal(this.iSession, sessionTokenImplBase.iSession) && Dimension.equal(this.platformToken, sessionTokenImplBase.platformToken);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.uid), 0, Integer.valueOf(this.libraryVersion), Integer.valueOf(this.interfaceVersion), this.packageName, this.serviceName, null, this.iSession, this.platformToken});
    }

    public final String toString() {
        return "SessionToken {pkg=" + this.packageName + " type=0 libraryVersion=" + this.libraryVersion + " interfaceVersion=" + this.interfaceVersion + " service=" + this.serviceName + " IMediaSession=" + this.iSession + " extras=" + this.extras + "}";
    }
}
