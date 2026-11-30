package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.datasource.DataSpec;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class LoadEventInfo {
    public static final AtomicLong idSource = new AtomicLong();

    public LoadEventInfo(DataSpec dataSpec) {
        Uri uri = dataSpec.uri;
        Collections.emptyMap();
    }
}
