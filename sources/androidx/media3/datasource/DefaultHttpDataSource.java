package androidx.media3.datasource;

import android.net.Uri;
import android.text.TextUtils;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import com.google.common.collect.Maps;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.collect.Sets$FilteredSet;
import com.google.common.io.ByteStreams;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;

/* loaded from: classes.dex */
public final class DefaultHttpDataSource extends BaseDataSource {
    public long bytesRead;
    public long bytesToRead;
    public final int connectTimeoutMillis;
    public HttpURLConnection connection;
    public DataSpec dataSpec;
    public final LoaderManagerImpl defaultRequestProperties;
    public InputStream inputStream;
    public final int readTimeoutMillis;
    public final LoaderManagerImpl requestProperties;
    public int responseCode;
    public boolean transferStarted;

    public final class NullFilteringHeadersMap extends Maps implements Map {
        public final Map headers;

        public NullFilteringHeadersMap(Map map) {
            super(3);
            this.headers = map;
        }

        @Override // java.util.Map
        public final void clear() {
            this.headers.clear();
        }

        @Override // java.util.Map
        public final boolean containsKey(Object obj) {
            return obj != null && this.headers.containsKey(obj);
        }

        @Override // java.util.Map
        public final boolean containsValue(Object obj) {
            Iterator it = ((Sets$FilteredSet) entrySet()).iterator();
            it.getClass();
            if (obj == null) {
                while (it.hasNext()) {
                    if (((Map.Entry) it.next()).getValue() == null) {
                        return true;
                    }
                }
            } else {
                while (it.hasNext()) {
                    if (obj.equals(((Map.Entry) it.next()).getValue())) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // com.google.common.collect.Maps
        public final Object delegate() {
            return this.headers;
        }

        @Override // java.util.Map
        public final Set entrySet() {
            return Maps.filter(this.headers.entrySet(), new DefaultHttpDataSource$NullFilteringHeadersMap$$ExternalSyntheticLambda0(0));
        }

        @Override // java.util.Map
        public final boolean equals(Object obj) {
            return obj != null && Maps.equalsImpl(obj, this);
        }

        @Override // java.util.Map
        public final Object get(Object obj) {
            if (obj == null) {
                return null;
            }
            return (List) this.headers.get(obj);
        }

        @Override // java.util.Map
        public final int hashCode() {
            return Maps.hashCodeImpl(entrySet());
        }

        @Override // java.util.Map
        public final boolean isEmpty() {
            Map map = this.headers;
            if (map.isEmpty()) {
                return true;
            }
            return map.size() == 1 && map.containsKey(null);
        }

        @Override // java.util.Map
        public final Set keySet() {
            return Maps.filter(this.headers.keySet(), new DefaultHttpDataSource$NullFilteringHeadersMap$$ExternalSyntheticLambda0(1));
        }

        @Override // java.util.Map
        public final Object put(Object obj, Object obj2) {
            return this.headers.put(obj, obj2);
        }

        @Override // java.util.Map
        public final void putAll(Map map) {
            this.headers.putAll(map);
        }

        @Override // java.util.Map
        public final Object remove(Object obj) {
            return this.headers.remove(obj);
        }

        @Override // java.util.Map
        public final int size() {
            Map map = this.headers;
            return map.size() - (map.containsKey(null) ? 1 : 0);
        }

        @Override // java.util.Map
        public final Collection values() {
            return this.headers.values();
        }
    }

    public DefaultHttpDataSource(int i, int i2, LoaderManagerImpl loaderManagerImpl) {
        super(true);
        this.connectTimeoutMillis = i;
        this.readTimeoutMillis = i2;
        this.defaultRequestProperties = loaderManagerImpl;
        this.requestProperties = new LoaderManagerImpl(24);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.media3.datasource.DataSource
    public final void close() {
        try {
            InputStream inputStream = this.inputStream;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    int i = Util.SDK_INT;
                    throw new HttpDataSource$HttpDataSourceException(2000, 3, e);
                }
            }
        } finally {
            this.inputStream = null;
            closeConnectionQuietly();
            if (this.transferStarted) {
                this.transferStarted = false;
                transferEnded();
            }
            this.connection = null;
            this.dataSpec = null;
        }
    }

    public final void closeConnectionQuietly() {
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                Log.e("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
        }
    }

    @Override // androidx.media3.datasource.DataSource
    public final Map getResponseHeaders() {
        HttpURLConnection httpURLConnection = this.connection;
        return httpURLConnection == null ? RegularImmutableMap.EMPTY : new NullFilteringHeadersMap(httpURLConnection.getHeaderFields());
    }

    @Override // androidx.media3.datasource.DataSource
    public final Uri getUri() {
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        DataSpec dataSpec = this.dataSpec;
        if (dataSpec != null) {
            return dataSpec.uri;
        }
        return null;
    }

    public final HttpURLConnection makeConnection(URL url, int i, byte[] bArr, long j, long j2, boolean z, boolean z2, Map map) {
        String sb;
        String str;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.connectTimeoutMillis);
        httpURLConnection.setReadTimeout(this.readTimeoutMillis);
        HashMap hashMap = new HashMap();
        LoaderManagerImpl loaderManagerImpl = this.defaultRequestProperties;
        if (loaderManagerImpl != null) {
            hashMap.putAll(loaderManagerImpl.getSnapshot());
        }
        hashMap.putAll(this.requestProperties.getSnapshot());
        hashMap.putAll(map);
        for (Map.Entry entry : hashMap.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        Pattern pattern = HttpUtil.CONTENT_RANGE_WITH_START_AND_END;
        if (j == 0 && j2 == -1) {
            sb = null;
        } else {
            StringBuilder sb2 = new StringBuilder("bytes=");
            sb2.append(j);
            sb2.append("-");
            if (j2 != -1) {
                sb2.append((j + j2) - 1);
            }
            sb = sb2.toString();
        }
        if (sb != null) {
            httpURLConnection.setRequestProperty("Range", sb);
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", z ? "gzip" : "identity");
        httpURLConnection.setInstanceFollowRedirects(z2);
        httpURLConnection.setDoOutput(bArr != null);
        int i2 = DataSpec.$r8$clinit;
        if (i == 1) {
            str = "GET";
        } else if (i == 2) {
            str = "POST";
        } else {
            if (i != 3) {
                throw new IllegalStateException();
            }
            str = "HEAD";
        }
        httpURLConnection.setRequestMethod(str);
        if (bArr != null) {
            httpURLConnection.setFixedLengthStreamingMode(bArr.length);
            httpURLConnection.connect();
            OutputStream outputStream = httpURLConnection.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
        } else {
            httpURLConnection.connect();
        }
        return httpURLConnection;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0154 A[Catch: IOException -> 0x015e, TRY_LEAVE, TryCatch #4 {IOException -> 0x015e, blocks: (B:22:0x014c, B:24:0x0154), top: B:21:0x014c }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01bf  */
    @Override // androidx.media3.datasource.DataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long open(DataSpec dataSpec) {
        HttpURLConnection httpURLConnection;
        long parseLong;
        HttpURLConnection httpURLConnection2;
        long j;
        long parseLong2;
        long j2;
        long j3;
        long parseLong3;
        this.dataSpec = dataSpec;
        this.bytesRead = 0L;
        this.bytesToRead = 0L;
        transferInitializing();
        try {
            HttpURLConnection makeConnection = makeConnection(new URL(dataSpec.uri.toString()), dataSpec.httpMethod, dataSpec.httpBody, dataSpec.position, dataSpec.length, (dataSpec.flags & 1) == 1, true, dataSpec.httpRequestHeaders);
            this.connection = makeConnection;
            this.responseCode = makeConnection.getResponseCode();
            makeConnection.getResponseMessage();
            int i = this.responseCode;
            long j4 = dataSpec.position;
            long j5 = dataSpec.length;
            if (i < 200 || i > 299) {
                Map<String, List<String>> headerFields = makeConnection.getHeaderFields();
                if (this.responseCode == 416) {
                    httpURLConnection = makeConnection;
                    String headerField = httpURLConnection.getHeaderField("Content-Range");
                    Pattern pattern = HttpUtil.CONTENT_RANGE_WITH_START_AND_END;
                    if (!TextUtils.isEmpty(headerField)) {
                        Matcher matcher = HttpUtil.CONTENT_RANGE_WITH_SIZE.matcher(headerField);
                        if (matcher.matches()) {
                            String group = matcher.group(1);
                            group.getClass();
                            parseLong = Long.parseLong(group);
                            if (j4 == parseLong) {
                                this.transferStarted = true;
                                transferStarted(dataSpec);
                                if (j5 != -1) {
                                    return j5;
                                }
                                return 0L;
                            }
                        }
                    }
                    parseLong = -1;
                    if (j4 == parseLong) {
                    }
                } else {
                    httpURLConnection = makeConnection;
                }
                InputStream errorStream = httpURLConnection.getErrorStream();
                try {
                    if (errorStream != null) {
                        ByteStreams.toByteArray(errorStream);
                    } else {
                        int i2 = Util.SDK_INT;
                    }
                } catch (IOException unused) {
                    int i3 = Util.SDK_INT;
                }
                closeConnectionQuietly();
                throw new HttpDataSource$InvalidResponseCodeException(this.responseCode, this.responseCode == 416 ? new DataSourceException(2008) : null, headerFields);
            }
            makeConnection.getContentType();
            if (this.responseCode != 200 || j4 == 0) {
                j4 = 0;
            }
            boolean equalsIgnoreCase = "gzip".equalsIgnoreCase(makeConnection.getHeaderField("Content-Encoding"));
            if (equalsIgnoreCase) {
                httpURLConnection2 = makeConnection;
                j = j4;
                this.bytesToRead = j5;
            } else if (j5 != -1) {
                this.bytesToRead = j5;
                httpURLConnection2 = makeConnection;
                j = j4;
            } else {
                String headerField2 = makeConnection.getHeaderField("Content-Length");
                String headerField3 = makeConnection.getHeaderField("Content-Range");
                Pattern pattern2 = HttpUtil.CONTENT_RANGE_WITH_START_AND_END;
                if (!TextUtils.isEmpty(headerField2)) {
                    try {
                        parseLong2 = Long.parseLong(headerField2);
                    } catch (NumberFormatException unused2) {
                        Log.e("HttpUtil", "Unexpected Content-Length [" + headerField2 + "]");
                    }
                    if (!TextUtils.isEmpty(headerField3)) {
                        Matcher matcher2 = HttpUtil.CONTENT_RANGE_WITH_START_AND_END.matcher(headerField3);
                        if (matcher2.matches()) {
                            try {
                                String group2 = matcher2.group(2);
                                group2.getClass();
                                long parseLong4 = Long.parseLong(group2);
                                String group3 = matcher2.group(1);
                                group3.getClass();
                                parseLong3 = (parseLong4 - Long.parseLong(group3)) + 1;
                                httpURLConnection2 = makeConnection;
                                j = j4;
                                j2 = parseLong2;
                            } catch (NumberFormatException unused3) {
                                httpURLConnection2 = makeConnection;
                                j = j4;
                                j2 = parseLong2;
                            }
                            if (j2 < 0) {
                                j3 = parseLong3;
                            } else {
                                if (j2 != parseLong3) {
                                    try {
                                        Log.w("HttpUtil", "Inconsistent headers [" + headerField2 + "] [" + headerField3 + "]");
                                        j3 = Math.max(j2, parseLong3);
                                    } catch (NumberFormatException unused4) {
                                        Log.e("HttpUtil", "Unexpected Content-Range [" + headerField3 + "]");
                                        j3 = j2;
                                        this.bytesToRead = j3 == -1 ? j3 - j : -1L;
                                        this.inputStream = httpURLConnection2.getInputStream();
                                        if (equalsIgnoreCase) {
                                        }
                                        this.transferStarted = true;
                                        transferStarted(dataSpec);
                                        try {
                                            skipFully(j);
                                            return this.bytesToRead;
                                        } catch (IOException e) {
                                            closeConnectionQuietly();
                                            if (e instanceof HttpDataSource$HttpDataSourceException) {
                                                throw ((HttpDataSource$HttpDataSourceException) e);
                                            }
                                            throw new HttpDataSource$HttpDataSourceException(2000, 1, e);
                                        }
                                    }
                                }
                                j3 = j2;
                            }
                            this.bytesToRead = j3 == -1 ? j3 - j : -1L;
                        }
                    }
                    httpURLConnection2 = makeConnection;
                    j = j4;
                    j2 = parseLong2;
                    j3 = j2;
                    this.bytesToRead = j3 == -1 ? j3 - j : -1L;
                }
                parseLong2 = -1;
                if (!TextUtils.isEmpty(headerField3)) {
                }
                httpURLConnection2 = makeConnection;
                j = j4;
                j2 = parseLong2;
                j3 = j2;
                this.bytesToRead = j3 == -1 ? j3 - j : -1L;
            }
            try {
                this.inputStream = httpURLConnection2.getInputStream();
                if (equalsIgnoreCase) {
                    this.inputStream = new GZIPInputStream(this.inputStream);
                }
                this.transferStarted = true;
                transferStarted(dataSpec);
                skipFully(j);
                return this.bytesToRead;
            } catch (IOException e2) {
                closeConnectionQuietly();
                throw new HttpDataSource$HttpDataSourceException(2000, 1, e2);
            }
        } catch (IOException e3) {
            closeConnectionQuietly();
            throw HttpDataSource$HttpDataSourceException.createForIOException(1, e3);
        }
    }

    @Override // androidx.media3.common.DataReader
    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        try {
            long j = this.bytesToRead;
            if (j != -1) {
                long j2 = j - this.bytesRead;
                if (j2 != 0) {
                    i2 = (int) Math.min(i2, j2);
                }
                return -1;
            }
            InputStream inputStream = this.inputStream;
            int i3 = Util.SDK_INT;
            int read = inputStream.read(bArr, i, i2);
            if (read == -1) {
                return -1;
            }
            this.bytesRead += read;
            bytesTransferred(read);
            return read;
        } catch (IOException e) {
            int i4 = Util.SDK_INT;
            throw HttpDataSource$HttpDataSourceException.createForIOException(2, e);
        }
    }

    public final void skipFully(long j) {
        if (j == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j > 0) {
            int min = (int) Math.min(j, 4096);
            InputStream inputStream = this.inputStream;
            int i = Util.SDK_INT;
            int read = inputStream.read(bArr, 0, min);
            if (Thread.currentThread().isInterrupted()) {
                throw new HttpDataSource$HttpDataSourceException(2000, 1, new InterruptedIOException());
            }
            if (read == -1) {
                throw new HttpDataSource$HttpDataSourceException();
            }
            j -= read;
            bytesTransferred(read);
        }
    }
}
