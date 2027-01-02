package androidx.collection;

import androidx.collection.internal.Lock;
import androidx.collection.internal.RuntimeHelpersKt;
import coil.request.Parameters;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public class LruCache {
    public int hitCount;
    public final Lock lock;
    public final Parameters.Builder map;
    public final int maxSize;
    public int missCount;
    public int size;

    public LruCache(int i) {
        this.maxSize = i;
        if (i <= 0) {
            RuntimeHelpersKt.throwIllegalArgumentException("maxSize <= 0");
            throw null;
        }
        this.map = new Parameters.Builder();
        this.lock = new Lock(0, false);
    }

    public void entryRemoved(Object key, Object oldValue, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(oldValue, "oldValue");
    }

    public final Object get(Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.lock) {
            Parameters.Builder builder = this.map;
            builder.getClass();
            Object obj = builder.entries.get(key);
            if (obj != null) {
                this.hitCount++;
                return obj;
            }
            this.missCount++;
            return null;
        }
    }

    public final void put(Object key, Object obj) {
        Object put;
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.lock) {
            this.size += safeSizeOf(key, obj);
            Parameters.Builder builder = this.map;
            builder.getClass();
            put = builder.entries.put(key, obj);
            if (put != null) {
                this.size -= safeSizeOf(key, put);
            }
        }
        if (put != null) {
            entryRemoved(key, put, obj);
        }
        trimToSize(this.maxSize);
    }

    public final int safeSizeOf(Object obj, Object obj2) {
        int sizeOf = sizeOf(obj, obj2);
        if (sizeOf >= 0) {
            return sizeOf;
        }
        String message = "Negative size: " + obj + '=' + obj2;
        Intrinsics.checkNotNullParameter(message, "message");
        throw new IllegalStateException(message);
    }

    public int sizeOf(Object key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return 1;
    }

    public final String toString() {
        String str;
        synchronized (this.lock) {
            try {
                int i = this.hitCount;
                int i2 = this.missCount + i;
                str = "LruCache[maxSize=" + this.maxSize + ",hits=" + this.hitCount + ",misses=" + this.missCount + ",hitRate=" + (i2 != 0 ? (i * 100) / i2 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001f A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:4:0x0003, B:6:0x0008, B:8:0x0012, B:13:0x001f, B:15:0x0023, B:17:0x002e, B:19:0x0042, B:22:0x0060, B:24:0x0066, B:31:0x004c, B:32:0x0051, B:35:0x005c, B:42:0x008e, B:43:0x0095), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0066 A[Catch: all -> 0x0017, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0017, blocks: (B:4:0x0003, B:6:0x0008, B:8:0x0012, B:13:0x001f, B:15:0x0023, B:17:0x002e, B:19:0x0042, B:22:0x0060, B:24:0x0066, B:31:0x004c, B:32:0x0051, B:35:0x005c, B:42:0x008e, B:43:0x0095), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void trimToSize(int i) {
        boolean z;
        Object next;
        Map.Entry entry;
        Object key;
        Object value;
        while (true) {
            synchronized (this.lock) {
                try {
                    if (this.size < 0 || (this.map.entries.isEmpty() && this.size != 0)) {
                        z = false;
                        if (!z) {
                            if (this.size <= i || this.map.entries.isEmpty()) {
                                break;
                            }
                            Set entrySet = this.map.entries.entrySet();
                            Intrinsics.checkNotNullExpressionValue(entrySet, "map.entries");
                            Set set = entrySet;
                            if (set instanceof List) {
                                List list = (List) set;
                                if (!list.isEmpty()) {
                                    next = list.get(0);
                                    entry = (Map.Entry) next;
                                    if (entry != null) {
                                        return;
                                    }
                                    key = entry.getKey();
                                    value = entry.getValue();
                                    Parameters.Builder builder = this.map;
                                    builder.getClass();
                                    Intrinsics.checkNotNullParameter(key, "key");
                                    builder.entries.remove(key);
                                    this.size -= safeSizeOf(key, value);
                                }
                                next = null;
                                entry = (Map.Entry) next;
                                if (entry != null) {
                                }
                            } else {
                                Iterator it = set.iterator();
                                if (it.hasNext()) {
                                    next = it.next();
                                    entry = (Map.Entry) next;
                                    if (entry != null) {
                                    }
                                } else {
                                    next = null;
                                    entry = (Map.Entry) next;
                                    if (entry != null) {
                                    }
                                }
                            }
                        } else {
                            throw new IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
                        }
                    }
                    z = true;
                    if (!z) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            entryRemoved(key, value, null);
        }
    }
}
