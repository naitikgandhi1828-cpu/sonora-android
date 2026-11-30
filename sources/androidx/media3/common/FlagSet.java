package androidx.media3.common;

import android.net.Uri;
import android.util.SparseBooleanArray;
import androidx.lifecycle.Observer;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import coil.memory.RealWeakMemoryCache;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import com.google.android.gms.auth.api.signin.internal.zbc;
import com.google.android.gms.internal.auth.zzcv;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.StringOpsKt;
import okhttp3.ConnectionPool;

/* loaded from: classes.dex */
public final class FlagSet {
    public final SparseBooleanArray flags;

    public class Builder implements Observer {
        public final /* synthetic */ int $r8$classId;
        public boolean buildCalled;
        public final Object flags;

        public Builder(Uri uri, boolean z, boolean z2) {
            this.$r8$classId = 3;
            this.flags = uri;
            this.buildCalled = z;
        }

        public void add(int i) {
            Log.checkState(!this.buildCalled);
            ((SparseBooleanArray) this.flags).append(i, true);
        }

        public void addAll(FlagSet flagSet) {
            for (int i = 0; i < flagSet.flags.size(); i++) {
                add(flagSet.get(i));
            }
        }

        public FlagSet build() {
            Log.checkState(!this.buildCalled);
            this.buildCalled = true;
            return new FlagSet((SparseBooleanArray) this.flags);
        }

        public void indent() {
            this.buildCalled = true;
        }

        public void nextItem() {
            this.buildCalled = false;
        }

        public void nextItemIfNotFirst() {
            this.buildCalled = false;
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(Object obj) {
            this.buildCalled = true;
            ConnectionPool connectionPool = (ConnectionPool) this.flags;
            connectionPool.getClass();
            SignInHubActivity signInHubActivity = (SignInHubActivity) connectionPool.delegate;
            signInHubActivity.setResult(signInHubActivity.zbe, signInHubActivity.zbf);
            signInHubActivity.finish();
        }

        public void print(String v) {
            Intrinsics.checkNotNullParameter(v, "v");
            ((RealWeakMemoryCache) this.flags).write(v);
        }

        public void printQuoted(String value) {
            int i;
            Intrinsics.checkNotNullParameter(value, "value");
            RealWeakMemoryCache realWeakMemoryCache = (RealWeakMemoryCache) this.flags;
            realWeakMemoryCache.ensureTotalCapacity(realWeakMemoryCache.operationsSinceCleanUp, value.length() + 2);
            char[] cArr = (char[]) realWeakMemoryCache.cache;
            int i2 = realWeakMemoryCache.operationsSinceCleanUp;
            int i3 = i2 + 1;
            cArr[i2] = '\"';
            int length = value.length();
            value.getChars(0, length, cArr, i3);
            int i4 = length + i3;
            int i5 = i3;
            while (i5 < i4) {
                char c = cArr[i5];
                byte[] bArr = StringOpsKt.ESCAPE_MARKERS;
                if (c < bArr.length && bArr[c] != 0) {
                    int length2 = value.length();
                    for (int i6 = i5 - i3; i6 < length2; i6++) {
                        realWeakMemoryCache.ensureTotalCapacity(i5, 2);
                        char charAt = value.charAt(i6);
                        byte[] bArr2 = StringOpsKt.ESCAPE_MARKERS;
                        if (charAt < bArr2.length) {
                            byte b = bArr2[charAt];
                            if (b == 0) {
                                i = i5 + 1;
                                ((char[]) realWeakMemoryCache.cache)[i5] = charAt;
                            } else {
                                if (b == 1) {
                                    String str = StringOpsKt.ESCAPE_STRINGS[charAt];
                                    Intrinsics.checkNotNull(str);
                                    realWeakMemoryCache.ensureTotalCapacity(i5, str.length());
                                    str.getChars(0, str.length(), (char[]) realWeakMemoryCache.cache, i5);
                                    int length3 = str.length() + i5;
                                    realWeakMemoryCache.operationsSinceCleanUp = length3;
                                    i5 = length3;
                                } else {
                                    char[] cArr2 = (char[]) realWeakMemoryCache.cache;
                                    cArr2[i5] = '\\';
                                    cArr2[i5 + 1] = (char) b;
                                    i5 += 2;
                                    realWeakMemoryCache.operationsSinceCleanUp = i5;
                                }
                            }
                        } else {
                            i = i5 + 1;
                            ((char[]) realWeakMemoryCache.cache)[i5] = charAt;
                        }
                        i5 = i;
                    }
                    realWeakMemoryCache.ensureTotalCapacity(i5, 1);
                    ((char[]) realWeakMemoryCache.cache)[i5] = '\"';
                    realWeakMemoryCache.operationsSinceCleanUp = i5 + 1;
                    return;
                }
                i5++;
            }
            cArr[i4] = '\"';
            realWeakMemoryCache.operationsSinceCleanUp = i4 + 1;
        }

        public void space() {
        }

        public String toString() {
            switch (this.$r8$classId) {
                case 1:
                    return ((ConnectionPool) this.flags).toString();
                default:
                    return super.toString();
            }
        }

        public void unIndent() {
        }

        public void zzd(long j, String str) {
            new zzcv(this, str, Long.valueOf(j), 0);
        }

        public zzcv zze(String str, boolean z) {
            return new zzcv(this, str, Boolean.valueOf(z), 1);
        }

        public Builder(String str, boolean z) {
            this.$r8$classId = 2;
            this.flags = str;
            this.buildCalled = z;
        }

        public void print(char c) {
            RealWeakMemoryCache realWeakMemoryCache = (RealWeakMemoryCache) this.flags;
            realWeakMemoryCache.ensureTotalCapacity(realWeakMemoryCache.operationsSinceCleanUp, 1);
            char[] cArr = (char[]) realWeakMemoryCache.cache;
            int i = realWeakMemoryCache.operationsSinceCleanUp;
            realWeakMemoryCache.operationsSinceCleanUp = i + 1;
            cArr[i] = c;
        }

        public Builder(RealWeakMemoryCache realWeakMemoryCache) {
            this.$r8$classId = 4;
            this.flags = realWeakMemoryCache;
            this.buildCalled = true;
        }

        public Builder() {
            this.$r8$classId = 0;
            this.flags = new SparseBooleanArray();
        }

        public void print(byte b) {
            ((RealWeakMemoryCache) this.flags).write(String.valueOf(b));
        }

        public Builder(zbc zbcVar, ConnectionPool connectionPool) {
            this.$r8$classId = 1;
            this.buildCalled = false;
            this.flags = connectionPool;
        }

        public void print(short s) {
            ((RealWeakMemoryCache) this.flags).write(String.valueOf(s));
        }

        public void print(int i) {
            ((RealWeakMemoryCache) this.flags).write(String.valueOf(i));
        }

        public void print(long j) {
            ((RealWeakMemoryCache) this.flags).write(String.valueOf(j));
        }
    }

    public FlagSet(SparseBooleanArray sparseBooleanArray) {
        this.flags = sparseBooleanArray;
    }

    public final boolean containsAny(int... iArr) {
        for (int i : iArr) {
            if (this.flags.get(i)) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlagSet)) {
            return false;
        }
        FlagSet flagSet = (FlagSet) obj;
        int i = Util.SDK_INT;
        SparseBooleanArray sparseBooleanArray = this.flags;
        if (i >= 24) {
            return sparseBooleanArray.equals(flagSet.flags);
        }
        if (sparseBooleanArray.size() != flagSet.flags.size()) {
            return false;
        }
        for (int i2 = 0; i2 < sparseBooleanArray.size(); i2++) {
            if (get(i2) != flagSet.get(i2)) {
                return false;
            }
        }
        return true;
    }

    public final int get(int i) {
        SparseBooleanArray sparseBooleanArray = this.flags;
        Log.checkIndex(i, sparseBooleanArray.size());
        return sparseBooleanArray.keyAt(i);
    }

    public final int hashCode() {
        int i = Util.SDK_INT;
        SparseBooleanArray sparseBooleanArray = this.flags;
        if (i >= 24) {
            return sparseBooleanArray.hashCode();
        }
        int size = sparseBooleanArray.size();
        for (int i2 = 0; i2 < sparseBooleanArray.size(); i2++) {
            size = (size * 31) + get(i2);
        }
        return size;
    }
}
