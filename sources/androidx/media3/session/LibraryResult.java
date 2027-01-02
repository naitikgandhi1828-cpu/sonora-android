package androidx.media3.session;

import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.common.BundleListRetriever;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class LibraryResult {
    public static final String FIELD_COMPLETION_TIME_MS;
    public static final String FIELD_PARAMS;
    public static final String FIELD_RESULT_CODE;
    public static final String FIELD_SESSION_ERROR;
    public static final String FIELD_VALUE;
    public static final String FIELD_VALUE_TYPE;
    public final long completionTimeMs;
    public final MediaLibraryService$LibraryParams params;
    public final int resultCode;
    public final SessionError sessionError;
    public final Object value;
    public final int valueType;

    static {
        int i = Util.SDK_INT;
        FIELD_RESULT_CODE = Integer.toString(0, 36);
        FIELD_COMPLETION_TIME_MS = Integer.toString(1, 36);
        FIELD_PARAMS = Integer.toString(2, 36);
        FIELD_VALUE = Integer.toString(3, 36);
        FIELD_VALUE_TYPE = Integer.toString(4, 36);
        FIELD_SESSION_ERROR = Integer.toString(5, 36);
    }

    public LibraryResult(int i, long j, MediaLibraryService$LibraryParams mediaLibraryService$LibraryParams, SessionError sessionError, Object obj, int i2) {
        this.resultCode = i;
        this.completionTimeMs = j;
        this.params = mediaLibraryService$LibraryParams;
        this.sessionError = sessionError;
        this.value = obj;
        this.valueType = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LibraryResult fromUnknownBundle(Bundle bundle) {
        SessionError sessionError;
        SessionError sessionError2;
        int i;
        int i2 = bundle.getInt(FIELD_RESULT_CODE, 0);
        long j = bundle.getLong(FIELD_COMPLETION_TIME_MS, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(FIELD_PARAMS);
        Object obj = null;
        MediaLibraryService$LibraryParams fromBundle = bundle2 == null ? null : MediaLibraryService$LibraryParams.fromBundle(bundle2);
        Bundle bundle3 = bundle.getBundle(FIELD_SESSION_ERROR);
        if (bundle3 != null) {
            sessionError2 = SessionError.fromBundle(bundle3);
        } else {
            if (i2 == 0) {
                sessionError = null;
                i = bundle.getInt(FIELD_VALUE_TYPE);
                if (i != 1) {
                    String str = FIELD_VALUE;
                    if (i == 2) {
                        Bundle bundle4 = bundle.getBundle(str);
                        if (bundle4 != null) {
                            obj = MediaItem.fromBundle(bundle4);
                        }
                    } else if (i == 3) {
                        IBinder binder = bundle.getBinder(str);
                        if (binder != null) {
                            ImmutableList list = BundleListRetriever.getList(binder);
                            ImmutableList.Builder builder = ImmutableList.builder();
                            for (int i3 = 0; i3 < list.size(); i3++) {
                                Bundle bundle5 = (Bundle) list.get(i3);
                                bundle5.getClass();
                                builder.add(MediaItem.fromBundle(bundle5));
                            }
                            obj = builder.build();
                        }
                    } else if (i != 4) {
                        throw new IllegalStateException();
                    }
                }
                return new LibraryResult(i2, j, fromBundle, sessionError, obj, i);
            }
            sessionError2 = new SessionError(i2);
        }
        sessionError = sessionError2;
        i = bundle.getInt(FIELD_VALUE_TYPE);
        if (i != 1) {
        }
        return new LibraryResult(i2, j, fromBundle, sessionError, obj, i);
    }

    public static LibraryResult ofError(int i) {
        SessionError sessionError = new SessionError("no error message provided", i, Bundle.EMPTY);
        return new LibraryResult(sessionError.code, SystemClock.elapsedRealtime(), null, sessionError, null, 4);
    }

    public static LibraryResult ofItemList(List list, MediaLibraryService$LibraryParams mediaLibraryService$LibraryParams) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            verifyMediaItem((MediaItem) it.next());
        }
        return new LibraryResult(0, SystemClock.elapsedRealtime(), mediaLibraryService$LibraryParams, null, ImmutableList.copyOf((Collection) list), 3);
    }

    public static void verifyMediaItem(MediaItem mediaItem) {
        if (TextUtils.isEmpty(mediaItem.mediaId)) {
            throw new IllegalArgumentException("mediaId must not be empty");
        }
        MediaMetadata mediaMetadata = mediaItem.mediaMetadata;
        Log.checkArgument("mediaMetadata must specify isBrowsable", mediaMetadata.isBrowsable != null);
        Log.checkArgument("mediaMetadata must specify isPlayable", mediaMetadata.isPlayable != null);
    }

    public static LibraryResult ofError(int i, MediaLibraryService$LibraryParams mediaLibraryService$LibraryParams) {
        return new LibraryResult(i, SystemClock.elapsedRealtime(), mediaLibraryService$LibraryParams, new SessionError("no error message provided", i, Bundle.EMPTY), null, 4);
    }
}
