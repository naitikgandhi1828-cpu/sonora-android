package androidx.media3.datasource;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import java.util.Map;

/* loaded from: classes.dex */
public final class HttpDataSource$InvalidResponseCodeException extends HttpDataSource$HttpDataSourceException {
    public final Map headerFields;
    public final int responseCode;

    public HttpDataSource$InvalidResponseCodeException(int i, DataSourceException dataSourceException, Map map) {
        super(Scale$$ExternalSyntheticOutline0.m("Response code: ", i), dataSourceException, 2004);
        this.responseCode = i;
        this.headerFields = map;
    }
}
