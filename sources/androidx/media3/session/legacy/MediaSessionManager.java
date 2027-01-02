package androidx.media3.session.legacy;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.session.MediaSessionManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import java.util.Objects;

/* loaded from: classes.dex */
public final class MediaSessionManager {
    public static final boolean DEBUG = Log.isLoggable("MediaSessionManager", 3);
    public static final Object sLock = new Object();
    public static volatile MediaSessionManager sSessionManager;
    public MediaSessionManagerImplApi28 mImpl;

    public final class MediaSessionManagerImplApi28 {
        public static final boolean DEBUG = MediaSessionManager.DEBUG;
        public ContentResolver mContentResolver;
        public Context mContext;

        public final class RemoteUserInfoImplApi28 {
            public final String mPackageName;
            public final int mPid;
            public final int mUid;

            public RemoteUserInfoImplApi28(int i, int i2, String str) {
                this.mPackageName = str;
                this.mPid = i;
                this.mUid = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof RemoteUserInfoImplApi28)) {
                    return false;
                }
                RemoteUserInfoImplApi28 remoteUserInfoImplApi28 = (RemoteUserInfoImplApi28) obj;
                int i = this.mUid;
                String str = this.mPackageName;
                int i2 = this.mPid;
                return (i2 < 0 || remoteUserInfoImplApi28.mPid < 0) ? TextUtils.equals(str, remoteUserInfoImplApi28.mPackageName) && i == remoteUserInfoImplApi28.mUid : TextUtils.equals(str, remoteUserInfoImplApi28.mPackageName) && i2 == remoteUserInfoImplApi28.mPid && i == remoteUserInfoImplApi28.mUid;
            }

            public final int hashCode() {
                return Objects.hash(this.mPackageName, Integer.valueOf(this.mUid));
            }
        }

        public final boolean isPermissionGranted(RemoteUserInfoImplApi28 remoteUserInfoImplApi28, String str) {
            int i = remoteUserInfoImplApi28.mPid;
            return i < 0 ? this.mContext.getPackageManager().checkPermission(str, remoteUserInfoImplApi28.mPackageName) == 0 : this.mContext.checkPermission(str, i, remoteUserInfoImplApi28.mUid) == 0;
        }
    }

    public static MediaSessionManager getSessionManager(Context context) {
        MediaSessionManager mediaSessionManager;
        if (context == null) {
            throw new IllegalArgumentException("context cannot be null");
        }
        synchronized (sLock) {
            try {
                if (sSessionManager == null) {
                    Context applicationContext = context.getApplicationContext();
                    MediaSessionManager mediaSessionManager2 = new MediaSessionManager();
                    MediaSessionManagerImplApi28 mediaSessionManagerImplApi28 = new MediaSessionManagerImplApi28();
                    mediaSessionManagerImplApi28.mContext = applicationContext;
                    mediaSessionManagerImplApi28.mContentResolver = applicationContext.getContentResolver();
                    mediaSessionManagerImplApi28.mContext = applicationContext;
                    mediaSessionManager2.mImpl = mediaSessionManagerImplApi28;
                    sSessionManager = mediaSessionManager2;
                }
                mediaSessionManager = sSessionManager;
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaSessionManager;
    }

    public final boolean isTrustedForMediaControl(RemoteUserInfo remoteUserInfo) {
        if (remoteUserInfo == null) {
            throw new IllegalArgumentException("userInfo should not be null");
        }
        MediaSessionManagerImplApi28 mediaSessionManagerImplApi28 = this.mImpl;
        MediaSessionManagerImplApi28.RemoteUserInfoImplApi28 remoteUserInfoImplApi28 = remoteUserInfo.mImpl;
        if (mediaSessionManagerImplApi28.mContext.checkPermission("android.permission.MEDIA_CONTENT_CONTROL", remoteUserInfoImplApi28.mPid, remoteUserInfoImplApi28.mUid) != 0) {
            try {
                if (mediaSessionManagerImplApi28.mContext.getPackageManager().getApplicationInfo(remoteUserInfoImplApi28.mPackageName, 0) == null) {
                    return false;
                }
                if (!mediaSessionManagerImplApi28.isPermissionGranted(remoteUserInfoImplApi28, "android.permission.STATUS_BAR_SERVICE") && !mediaSessionManagerImplApi28.isPermissionGranted(remoteUserInfoImplApi28, "android.permission.MEDIA_CONTENT_CONTROL") && remoteUserInfoImplApi28.mUid != 1000) {
                    String string = Settings.Secure.getString(mediaSessionManagerImplApi28.mContentResolver, "enabled_notification_listeners");
                    if (string == null) {
                        return false;
                    }
                    for (String str : string.split(":")) {
                        ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
                        if (unflattenFromString == null || !unflattenFromString.getPackageName().equals(remoteUserInfoImplApi28.mPackageName)) {
                        }
                    }
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                if (!MediaSessionManagerImplApi28.DEBUG) {
                    return false;
                }
                Log.d("MediaSessionManager", "Package " + remoteUserInfoImplApi28.mPackageName + " doesn't exist");
                return false;
            }
        }
        return true;
    }

    public final class RemoteUserInfo {
        public final MediaSessionManagerImplApi28.RemoteUserInfoImplApi28 mImpl;

        public RemoteUserInfo(int i, int i2, String str) {
            if (str == null) {
                throw new NullPointerException("package shouldn't be null");
            }
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("packageName should be nonempty");
            }
            MediaSessionManagerImplApi28.RemoteUserInfoImplApi28 remoteUserInfoImplApi28 = new MediaSessionManagerImplApi28.RemoteUserInfoImplApi28(i, i2, str);
            new MediaSessionManager.RemoteUserInfo(str, i, i2);
            this.mImpl = remoteUserInfoImplApi28;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RemoteUserInfo)) {
                return false;
            }
            return this.mImpl.equals(((RemoteUserInfo) obj).mImpl);
        }

        public final int hashCode() {
            return this.mImpl.hashCode();
        }

        public RemoteUserInfo(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            String packageName = remoteUserInfo.getPackageName();
            if (packageName != null) {
                if (!TextUtils.isEmpty(packageName)) {
                    this.mImpl = new MediaSessionManagerImplApi28.RemoteUserInfoImplApi28(remoteUserInfo.getPid(), remoteUserInfo.getUid(), remoteUserInfo.getPackageName());
                    return;
                }
                throw new IllegalArgumentException("packageName should be nonempty");
            }
            throw new NullPointerException("package shouldn't be null");
        }
    }
}
