package androidx.media3.session;

import android.media.session.MediaSession;
import android.os.Bundle;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.util.Util;

/* loaded from: classes.dex */
public final class SessionToken {
    public static final String FIELD_IMPL;
    public static final String FIELD_IMPL_TYPE;
    public final SessionTokenImplBase impl;

    static {
        MediaLibraryInfo.registerModule("media3.session");
        int i = Util.SDK_INT;
        FIELD_IMPL_TYPE = Integer.toString(0, 36);
        FIELD_IMPL = Integer.toString(1, 36);
    }

    public SessionToken(int i, int i2, int i3, String str, IMediaSession iMediaSession, Bundle bundle, MediaSession.Token token) {
        this.impl = new SessionTokenImplBase(i, i2, i3, str, iMediaSession, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof SessionToken) {
            return this.impl.equals(((SessionToken) obj).impl);
        }
        return false;
    }

    public final int hashCode() {
        return this.impl.hashCode();
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        SessionTokenImplBase sessionTokenImplBase = this.impl;
        String str = FIELD_IMPL_TYPE;
        if (sessionTokenImplBase != null) {
            bundle.putInt(str, 0);
        } else {
            bundle.putInt(str, 1);
        }
        sessionTokenImplBase.getClass();
        Bundle bundle2 = new Bundle();
        bundle2.putInt(SessionTokenImplBase.FIELD_UID, sessionTokenImplBase.uid);
        bundle2.putInt(SessionTokenImplBase.FIELD_TYPE, 0);
        bundle2.putInt(SessionTokenImplBase.FIELD_LIBRARY_VERSION, sessionTokenImplBase.libraryVersion);
        bundle2.putString(SessionTokenImplBase.FIELD_PACKAGE_NAME, sessionTokenImplBase.packageName);
        bundle2.putString(SessionTokenImplBase.FIELD_SERVICE_NAME, sessionTokenImplBase.serviceName);
        bundle2.putBinder(SessionTokenImplBase.FIELD_ISESSION, sessionTokenImplBase.iSession);
        bundle2.putParcelable(SessionTokenImplBase.FIELD_COMPONENT_NAME, null);
        bundle2.putBundle(SessionTokenImplBase.FIELD_EXTRAS, sessionTokenImplBase.extras);
        bundle2.putInt(SessionTokenImplBase.FIELD_INTERFACE_VERSION, sessionTokenImplBase.interfaceVersion);
        MediaSession.Token token = sessionTokenImplBase.platformToken;
        if (token != null) {
            bundle2.putParcelable(SessionTokenImplBase.FIELD_PLATFORM_TOKEN, token);
        }
        bundle.putBundle(FIELD_IMPL, bundle2);
        return bundle;
    }

    public final String toString() {
        return this.impl.toString();
    }
}
