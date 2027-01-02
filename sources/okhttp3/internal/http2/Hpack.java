package okhttp3.internal.http2;

import androidx.collection.internal.Lock;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import okhttp3.internal.Util;
import okhttp3.internal.http2.Http2Reader;
import okhttp3.internal.http2.Huffman;
import okio.Buffer;
import okio.ByteString;
import okio.Okio;
import okio.RealBufferedSource;

/* loaded from: classes.dex */
public abstract class Hpack {
    public static final Map NAME_TO_FIRST_INDEX;
    public static final Header[] STATIC_HEADER_TABLE;

    public final class Writer {
        public int dynamicTableByteCount;
        public boolean emitDynamicTableSizeUpdate;
        public int headerCount;
        public final Buffer out;
        public final boolean useCompression = true;
        public int smallestHeaderTableSizeSetting = Integer.MAX_VALUE;
        public int maxDynamicTableByteCount = 4096;
        public Header[] dynamicTable = new Header[8];
        public int nextHeaderIndex = 7;

        public Writer(Buffer buffer) {
            this.out = buffer;
        }

        public final void evictToRecoverBytes(int i) {
            int i2;
            if (i > 0) {
                int length = this.dynamicTable.length - 1;
                int i3 = 0;
                while (true) {
                    i2 = this.nextHeaderIndex;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    Header header = this.dynamicTable[length];
                    Intrinsics.checkNotNull(header);
                    i -= header.hpackSize;
                    int i4 = this.dynamicTableByteCount;
                    Header header2 = this.dynamicTable[length];
                    Intrinsics.checkNotNull(header2);
                    this.dynamicTableByteCount = i4 - header2.hpackSize;
                    this.headerCount--;
                    i3++;
                    length--;
                }
                Header[] headerArr = this.dynamicTable;
                int i5 = i2 + 1;
                System.arraycopy(headerArr, i5, headerArr, i5 + i3, this.headerCount);
                Header[] headerArr2 = this.dynamicTable;
                int i6 = this.nextHeaderIndex + 1;
                Arrays.fill(headerArr2, i6, i6 + i3, (Object) null);
                this.nextHeaderIndex += i3;
            }
        }

        public final void insertIntoDynamicTable(Header header) {
            int i = this.maxDynamicTableByteCount;
            int i2 = header.hpackSize;
            if (i2 > i) {
                Header[] headerArr = this.dynamicTable;
                ArraysKt.fill(headerArr, 0, headerArr.length);
                this.nextHeaderIndex = this.dynamicTable.length - 1;
                this.headerCount = 0;
                this.dynamicTableByteCount = 0;
                return;
            }
            evictToRecoverBytes((this.dynamicTableByteCount + i2) - i);
            int i3 = this.headerCount + 1;
            Header[] headerArr2 = this.dynamicTable;
            if (i3 > headerArr2.length) {
                Header[] headerArr3 = new Header[headerArr2.length * 2];
                System.arraycopy(headerArr2, 0, headerArr3, headerArr2.length, headerArr2.length);
                this.nextHeaderIndex = this.dynamicTable.length - 1;
                this.dynamicTable = headerArr3;
            }
            int i4 = this.nextHeaderIndex;
            this.nextHeaderIndex = i4 - 1;
            this.dynamicTable[i4] = header;
            this.headerCount++;
            this.dynamicTableByteCount += i2;
        }

        public final void writeByteString(ByteString data) {
            Intrinsics.checkNotNullParameter(data, "data");
            Buffer buffer = this.out;
            if (this.useCompression) {
                int[] iArr = Huffman.CODES;
                int size$okio = data.getSize$okio();
                long j = 0;
                for (int i = 0; i < size$okio; i++) {
                    byte internalGet$okio = data.internalGet$okio(i);
                    byte[] bArr = Util.EMPTY_BYTE_ARRAY;
                    j += Huffman.CODE_BIT_COUNTS[internalGet$okio & 255];
                }
                if (((int) ((j + 7) >> 3)) < data.getSize$okio()) {
                    Buffer buffer2 = new Buffer();
                    int[] iArr2 = Huffman.CODES;
                    int size$okio2 = data.getSize$okio();
                    long j2 = 0;
                    int i2 = 0;
                    for (int i3 = 0; i3 < size$okio2; i3++) {
                        byte internalGet$okio2 = data.internalGet$okio(i3);
                        byte[] bArr2 = Util.EMPTY_BYTE_ARRAY;
                        int i4 = internalGet$okio2 & 255;
                        int i5 = Huffman.CODES[i4];
                        byte b = Huffman.CODE_BIT_COUNTS[i4];
                        j2 = (j2 << b) | i5;
                        i2 += b;
                        while (i2 >= 8) {
                            i2 -= 8;
                            buffer2.m758writeByte((int) (j2 >> i2));
                        }
                    }
                    if (i2 > 0) {
                        buffer2.m758writeByte((int) ((255 >>> i2) | (j2 << (8 - i2))));
                    }
                    ByteString readByteString = buffer2.readByteString(buffer2.size);
                    writeInt(readByteString.getSize$okio(), 127, 128);
                    buffer.write(readByteString);
                    return;
                }
            }
            writeInt(data.getSize$okio(), 127, 0);
            buffer.write(data);
        }

        public final void writeHeaders(ArrayList arrayList) {
            int i;
            int i2;
            if (this.emitDynamicTableSizeUpdate) {
                int i3 = this.smallestHeaderTableSizeSetting;
                if (i3 < this.maxDynamicTableByteCount) {
                    writeInt(i3, 31, 32);
                }
                this.emitDynamicTableSizeUpdate = false;
                this.smallestHeaderTableSizeSetting = Integer.MAX_VALUE;
                writeInt(this.maxDynamicTableByteCount, 31, 32);
            }
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                Header header = (Header) arrayList.get(i4);
                ByteString asciiLowercase = header.name.toAsciiLowercase();
                Integer num = (Integer) Hpack.NAME_TO_FIRST_INDEX.get(asciiLowercase);
                ByteString byteString = header.value;
                if (num != null) {
                    int intValue = num.intValue();
                    i2 = intValue + 1;
                    if (2 <= i2 && i2 < 8) {
                        Header[] headerArr = Hpack.STATIC_HEADER_TABLE;
                        if (Intrinsics.areEqual(headerArr[intValue].value, byteString)) {
                            i = i2;
                        } else if (Intrinsics.areEqual(headerArr[i2].value, byteString)) {
                            i2 = intValue + 2;
                            i = i2;
                        }
                    }
                    i = i2;
                    i2 = -1;
                } else {
                    i = -1;
                    i2 = -1;
                }
                if (i2 == -1) {
                    int i5 = this.nextHeaderIndex + 1;
                    int length = this.dynamicTable.length;
                    while (true) {
                        if (i5 >= length) {
                            break;
                        }
                        Header header2 = this.dynamicTable[i5];
                        Intrinsics.checkNotNull(header2);
                        if (Intrinsics.areEqual(header2.name, asciiLowercase)) {
                            Header header3 = this.dynamicTable[i5];
                            Intrinsics.checkNotNull(header3);
                            if (Intrinsics.areEqual(header3.value, byteString)) {
                                i2 = Hpack.STATIC_HEADER_TABLE.length + (i5 - this.nextHeaderIndex);
                                break;
                            } else if (i == -1) {
                                i = (i5 - this.nextHeaderIndex) + Hpack.STATIC_HEADER_TABLE.length;
                            }
                        }
                        i5++;
                    }
                }
                if (i2 != -1) {
                    writeInt(i2, 127, 128);
                } else if (i == -1) {
                    this.out.m758writeByte(64);
                    writeByteString(asciiLowercase);
                    writeByteString(byteString);
                    insertIntoDynamicTable(header);
                } else {
                    ByteString prefix = Header.PSEUDO_PREFIX;
                    asciiLowercase.getClass();
                    Intrinsics.checkNotNullParameter(prefix, "prefix");
                    if (!asciiLowercase.rangeEquals(0, prefix, prefix.getSize$okio()) || Intrinsics.areEqual(Header.TARGET_AUTHORITY, asciiLowercase)) {
                        writeInt(i, 63, 64);
                        writeByteString(byteString);
                        insertIntoDynamicTable(header);
                    } else {
                        writeInt(i, 15, 0);
                        writeByteString(byteString);
                    }
                }
            }
        }

        public final void writeInt(int i, int i2, int i3) {
            Buffer buffer = this.out;
            if (i < i2) {
                buffer.m758writeByte(i | i3);
                return;
            }
            buffer.m758writeByte(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                buffer.m758writeByte(128 | (i4 & 127));
                i4 >>>= 7;
            }
            buffer.m758writeByte(i4);
        }
    }

    static {
        Header header = new Header(Header.TARGET_AUTHORITY, "");
        ByteString byteString = Header.TARGET_METHOD;
        Header header2 = new Header(byteString, "GET");
        Header header3 = new Header(byteString, "POST");
        ByteString byteString2 = Header.TARGET_PATH;
        Header header4 = new Header(byteString2, "/");
        Header header5 = new Header(byteString2, "/index.html");
        ByteString byteString3 = Header.TARGET_SCHEME;
        Header header6 = new Header(byteString3, "http");
        Header header7 = new Header(byteString3, "https");
        ByteString byteString4 = Header.RESPONSE_STATUS;
        Header[] headerArr = {header, header2, header3, header4, header5, header6, header7, new Header(byteString4, "200"), new Header(byteString4, "204"), new Header(byteString4, "206"), new Header(byteString4, "304"), new Header(byteString4, "400"), new Header(byteString4, "404"), new Header(byteString4, "500"), new Header("accept-charset", ""), new Header("accept-encoding", "gzip, deflate"), new Header("accept-language", ""), new Header("accept-ranges", ""), new Header("accept", ""), new Header("access-control-allow-origin", ""), new Header("age", ""), new Header("allow", ""), new Header("authorization", ""), new Header("cache-control", ""), new Header("content-disposition", ""), new Header("content-encoding", ""), new Header("content-language", ""), new Header("content-length", ""), new Header("content-location", ""), new Header("content-range", ""), new Header("content-type", ""), new Header("cookie", ""), new Header("date", ""), new Header("etag", ""), new Header("expect", ""), new Header("expires", ""), new Header("from", ""), new Header("host", ""), new Header("if-match", ""), new Header("if-modified-since", ""), new Header("if-none-match", ""), new Header("if-range", ""), new Header("if-unmodified-since", ""), new Header("last-modified", ""), new Header("link", ""), new Header("location", ""), new Header("max-forwards", ""), new Header("proxy-authenticate", ""), new Header("proxy-authorization", ""), new Header("range", ""), new Header("referer", ""), new Header("refresh", ""), new Header("retry-after", ""), new Header("server", ""), new Header("set-cookie", ""), new Header("strict-transport-security", ""), new Header("transfer-encoding", ""), new Header("user-agent", ""), new Header("vary", ""), new Header("via", ""), new Header("www-authenticate", "")};
        STATIC_HEADER_TABLE = headerArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i = 0; i < 61; i++) {
            if (!linkedHashMap.containsKey(headerArr[i].name)) {
                linkedHashMap.put(headerArr[i].name, Integer.valueOf(i));
            }
        }
        Map unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        Intrinsics.checkNotNullExpressionValue(unmodifiableMap, "unmodifiableMap(result)");
        NAME_TO_FIRST_INDEX = unmodifiableMap;
    }

    public static void checkLowercase(ByteString name) {
        Intrinsics.checkNotNullParameter(name, "name");
        int size$okio = name.getSize$okio();
        for (int i = 0; i < size$okio; i++) {
            byte internalGet$okio = name.internalGet$okio(i);
            if (65 <= internalGet$okio && internalGet$okio < 91) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(name.utf8()));
            }
        }
    }

    public final class Reader {
        public final /* synthetic */ int $r8$classId;
        public Object dynamicTable;
        public int dynamicTableByteCount;
        public int headerCount;
        public final Object headerList;
        public int maxDynamicTableByteCount;
        public int nextHeaderIndex;
        public final Object source;

        public Reader(int i) {
            this.$r8$classId = 1;
            this.headerList = new Lock(12, false);
            if (i <= 0) {
                throw new IllegalArgumentException("maxSize <= 0");
            }
            this.nextHeaderIndex = i;
            this.source = new HashMap(0, 0.75f);
            this.dynamicTable = new LinkedHashSet();
        }

        public int evictToRecoverBytes(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = ((Header[]) this.dynamicTable).length;
                while (true) {
                    length--;
                    i2 = this.nextHeaderIndex;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    Header header = ((Header[]) this.dynamicTable)[length];
                    Intrinsics.checkNotNull(header);
                    int i4 = header.hpackSize;
                    i -= i4;
                    this.dynamicTableByteCount -= i4;
                    this.headerCount--;
                    i3++;
                }
                Header[] headerArr = (Header[]) this.dynamicTable;
                System.arraycopy(headerArr, i2 + 1, headerArr, i2 + 1 + i3, this.headerCount);
                this.nextHeaderIndex += i3;
            }
            return i3;
        }

        public Object get(Object obj) {
            synchronized (((Lock) this.headerList)) {
                Object obj2 = ((HashMap) this.source).get(obj);
                if (obj2 == null) {
                    this.dynamicTableByteCount++;
                    return null;
                }
                ((LinkedHashSet) this.dynamicTable).remove(obj);
                ((LinkedHashSet) this.dynamicTable).add(obj);
                this.headerCount++;
                return obj2;
            }
        }

        public ByteString getName(int i) {
            if (i >= 0) {
                Header[] headerArr = Hpack.STATIC_HEADER_TABLE;
                if (i <= headerArr.length - 1) {
                    return headerArr[i].name;
                }
            }
            int length = this.nextHeaderIndex + 1 + (i - Hpack.STATIC_HEADER_TABLE.length);
            if (length >= 0) {
                Header[] headerArr2 = (Header[]) this.dynamicTable;
                if (length < headerArr2.length) {
                    Header header = headerArr2[length];
                    Intrinsics.checkNotNull(header);
                    return header.name;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        public void insertIntoDynamicTable(Header header) {
            ((ArrayList) this.headerList).add(header);
            int i = this.maxDynamicTableByteCount;
            int i2 = header.hpackSize;
            if (i2 > i) {
                ArraysKt.fill(r7, 0, ((Header[]) this.dynamicTable).length);
                this.nextHeaderIndex = ((Header[]) this.dynamicTable).length - 1;
                this.headerCount = 0;
                this.dynamicTableByteCount = 0;
                return;
            }
            evictToRecoverBytes((this.dynamicTableByteCount + i2) - i);
            int i3 = this.headerCount + 1;
            Header[] headerArr = (Header[]) this.dynamicTable;
            if (i3 > headerArr.length) {
                Header[] headerArr2 = new Header[headerArr.length * 2];
                System.arraycopy(headerArr, 0, headerArr2, headerArr.length, headerArr.length);
                this.nextHeaderIndex = ((Header[]) this.dynamicTable).length - 1;
                this.dynamicTable = headerArr2;
            }
            int i4 = this.nextHeaderIndex;
            this.nextHeaderIndex = i4 - 1;
            ((Header[]) this.dynamicTable)[i4] = header;
            this.headerCount++;
            this.dynamicTableByteCount += i2;
        }

        public Object put(Object obj, Object obj2) {
            Object put;
            Object obj3;
            Object obj4;
            if (obj == null) {
                throw null;
            }
            if (obj2 == null) {
                throw null;
            }
            synchronized (((Lock) this.headerList)) {
                try {
                    this.maxDynamicTableByteCount = size() + 1;
                    put = ((HashMap) this.source).put(obj, obj2);
                    if (put != null) {
                        this.maxDynamicTableByteCount = size() - 1;
                    }
                    if (((LinkedHashSet) this.dynamicTable).contains(obj)) {
                        ((LinkedHashSet) this.dynamicTable).remove(obj);
                    }
                    ((LinkedHashSet) this.dynamicTable).add(obj);
                } catch (Throwable th) {
                    throw th;
                }
            }
            int i = this.nextHeaderIndex;
            while (true) {
                synchronized (((Lock) this.headerList)) {
                    try {
                        if (size() >= 0) {
                            if (((HashMap) this.source).isEmpty() && size() != 0) {
                                break;
                            }
                            if (((HashMap) this.source).isEmpty() != ((LinkedHashSet) this.dynamicTable).isEmpty()) {
                                break;
                            }
                            if (size() <= i || ((HashMap) this.source).isEmpty()) {
                                obj3 = null;
                                obj4 = null;
                            } else {
                                obj3 = CollectionsKt.first((LinkedHashSet) this.dynamicTable);
                                obj4 = ((HashMap) this.source).get(obj3);
                                if (obj4 == null) {
                                    throw new IllegalStateException("inconsistent state");
                                }
                                TypeIntrinsics.asMutableMap((HashMap) this.source).remove(obj3);
                                LinkedHashSet linkedHashSet = (LinkedHashSet) this.dynamicTable;
                                TypeIntrinsics.asMutableCollection(linkedHashSet);
                                linkedHashSet.remove(obj3);
                                int size = size();
                                Intrinsics.checkNotNull(obj3);
                                this.maxDynamicTableByteCount = size - 1;
                            }
                        } else {
                            break;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (obj3 == null && obj4 == null) {
                    return put;
                }
                Intrinsics.checkNotNull(obj3);
                Intrinsics.checkNotNull(obj4);
            }
            throw new IllegalStateException("map/keySet size inconsistency");
        }

        public ByteString readByteString() {
            int i;
            RealBufferedSource source = (RealBufferedSource) this.source;
            byte readByte = source.readByte();
            byte[] bArr = Util.EMPTY_BYTE_ARRAY;
            int i2 = readByte & 255;
            int i3 = 0;
            boolean z = (readByte & 128) == 128;
            long readInt = readInt(i2, 127);
            if (!z) {
                return source.readByteString(readInt);
            }
            Buffer buffer = new Buffer();
            int[] iArr = Huffman.CODES;
            Intrinsics.checkNotNullParameter(source, "source");
            Huffman.Node node = Huffman.root;
            Huffman.Node node2 = node;
            int i4 = 0;
            for (long j = 0; j < readInt; j++) {
                byte readByte2 = source.readByte();
                byte[] bArr2 = Util.EMPTY_BYTE_ARRAY;
                i3 = (i3 << 8) | (readByte2 & 255);
                i4 += 8;
                while (i4 >= 8) {
                    Huffman.Node[] nodeArr = (Huffman.Node[]) node2.children;
                    Intrinsics.checkNotNull(nodeArr);
                    node2 = nodeArr[(i3 >>> (i4 - 8)) & 255];
                    Intrinsics.checkNotNull(node2);
                    if (((Huffman.Node[]) node2.children) == null) {
                        buffer.m758writeByte(node2.symbol);
                        i4 -= node2.terminalBitCount;
                        node2 = node;
                    } else {
                        i4 -= 8;
                    }
                }
            }
            while (i4 > 0) {
                Huffman.Node[] nodeArr2 = (Huffman.Node[]) node2.children;
                Intrinsics.checkNotNull(nodeArr2);
                Huffman.Node node3 = nodeArr2[(i3 << (8 - i4)) & 255];
                Intrinsics.checkNotNull(node3);
                if (((Huffman.Node[]) node3.children) != null || (i = node3.terminalBitCount) > i4) {
                    break;
                }
                buffer.m758writeByte(node3.symbol);
                i4 -= i;
                node2 = node;
            }
            return buffer.readByteString(buffer.size);
        }

        public int readInt(int i, int i2) {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                byte readByte = ((RealBufferedSource) this.source).readByte();
                byte[] bArr = Util.EMPTY_BYTE_ARRAY;
                int i5 = readByte & 255;
                if ((readByte & 128) == 0) {
                    return i2 + (i5 << i4);
                }
                i2 += (readByte & Byte.MAX_VALUE) << i4;
                i4 += 7;
            }
        }

        public Object remove(Object obj) {
            Object remove;
            synchronized (((Lock) this.headerList)) {
                remove = ((HashMap) this.source).remove(obj);
                ((LinkedHashSet) this.dynamicTable).remove(obj);
                if (remove != null) {
                    this.maxDynamicTableByteCount = size() - 1;
                }
            }
            return remove;
        }

        public int size() {
            int i;
            synchronized (((Lock) this.headerList)) {
                i = this.maxDynamicTableByteCount;
            }
            return i;
        }

        public String toString() {
            String str;
            switch (this.$r8$classId) {
                case 1:
                    synchronized (((Lock) this.headerList)) {
                        try {
                            int i = this.headerCount;
                            int i2 = this.dynamicTableByteCount + i;
                            str = "LruCache[maxSize=" + this.nextHeaderIndex + ",hits=" + this.headerCount + ",misses=" + this.dynamicTableByteCount + ",hitRate=" + (i2 != 0 ? (i * 100) / i2 : 0) + "%]";
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return str;
                default:
                    return super.toString();
            }
        }

        public Reader(Http2Reader.ContinuationSource continuationSource) {
            this.$r8$classId = 0;
            this.maxDynamicTableByteCount = 4096;
            this.headerList = new ArrayList();
            this.source = Okio.buffer(continuationSource);
            this.dynamicTable = new Header[8];
            this.nextHeaderIndex = 7;
        }
    }
}
