package coil.key;

import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import coil.request.Options;
import coil.util.Utils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class UriKeyer implements Keyer {
    @Override // coil.key.Keyer
    public final String key(Object obj, Options options) {
        Uri uri = (Uri) obj;
        if (!Intrinsics.areEqual(uri.getScheme(), "android.resource")) {
            return uri.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(uri);
        sb.append('-');
        Configuration configuration = options.context.getResources().getConfiguration();
        Bitmap.Config config = Utils.DEFAULT_BITMAP_CONFIG;
        sb.append(configuration.uiMode & 48);
        return sb.toString();
    }
}
