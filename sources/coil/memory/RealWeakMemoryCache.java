package coil.memory;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.view.KeyEvent;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.session.MediaLibraryService$MediaLibrarySession;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.zzah;
import com.sonora.player.audio.PlaybackService;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.ArrayPoolsKt;
import kotlinx.serialization.json.internal.CharArrayPool;

/* loaded from: classes.dex */
public final class RealWeakMemoryCache implements MediaCodecUtil.MediaCodecListCompat {
    public final /* synthetic */ int $r8$classId;
    public Object cache;
    public int operationsSinceCleanUp;

    public final class InternalValue {
        public final WeakReference bitmap;
        public final Map extras;
        public final int identityHashCode;
        public final int size;

        public InternalValue(int i, WeakReference weakReference, Map map, int i2) {
            this.identityHashCode = i;
            this.bitmap = weakReference;
            this.extras = map;
            this.size = i2;
        }
    }

    public /* synthetic */ RealWeakMemoryCache(int i, Object obj) {
        this.$r8$classId = i;
        this.operationsSinceCleanUp = 0;
        this.cache = obj;
    }

    public void cleanUp$coil_base_release() {
        WeakReference weakReference;
        this.operationsSinceCleanUp = 0;
        Iterator it = ((LinkedHashMap) this.cache).values().iterator();
        while (it.hasNext()) {
            ArrayList arrayList = (ArrayList) it.next();
            if (arrayList.size() <= 1) {
                InternalValue internalValue = (InternalValue) CollectionsKt.firstOrNull(arrayList);
                if (((internalValue == null || (weakReference = internalValue.bitmap) == null) ? null : (Bitmap) weakReference.get()) == null) {
                    it.remove();
                }
            } else {
                int size = arrayList.size();
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    int i3 = i2 - i;
                    if (((InternalValue) arrayList.get(i3)).bitmap.get() == null) {
                        arrayList.remove(i3);
                        i++;
                    }
                }
                if (arrayList.isEmpty()) {
                    it.remove();
                }
            }
        }
    }

    public PendingIntent createMediaActionPendingIntent(MediaLibraryService$MediaLibrarySession mediaLibraryService$MediaLibrarySession, long j) {
        int i = (j == 8 || j == 9) ? 87 : (j == 6 || j == 7) ? 88 : j == 3 ? 86 : j == 12 ? 90 : j == 11 ? 89 : j == 1 ? 85 : 0;
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setData(mediaLibraryService$MediaLibrarySession.impl.sessionUri);
        PlaybackService playbackService = (PlaybackService) this.cache;
        intent.setComponent(new ComponentName(playbackService, playbackService.getClass()));
        intent.putExtra("android.intent.extra.KEY_EVENT", new KeyEvent(0, i));
        int i2 = Util.SDK_INT;
        if (i2 < 26 || j != 1 || mediaLibraryService$MediaLibrarySession.getPlayer().getPlayWhenReady()) {
            return PendingIntent.getService(playbackService, i, intent, i2 >= 23 ? 67108864 : 0);
        }
        return PendingIntent.getForegroundService(playbackService, i, intent, 67108864);
    }

    public void ensureTotalCapacity(int i, int i2) {
        int i3 = i2 + i;
        char[] cArr = (char[]) this.cache;
        if (cArr.length <= i3) {
            int i4 = i * 2;
            if (i3 < i4) {
                i3 = i4;
            }
            char[] copyOf = Arrays.copyOf(cArr, i3);
            Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
            this.cache = copyOf;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
    public int getCodecCount() {
        if (((MediaCodecInfo[]) this.cache) == null) {
            this.cache = new MediaCodecList(this.operationsSinceCleanUp).getCodecInfos();
        }
        return ((MediaCodecInfo[]) this.cache).length;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
    public MediaCodecInfo getCodecInfoAt(int i) {
        if (((MediaCodecInfo[]) this.cache) == null) {
            this.cache = new MediaCodecList(this.operationsSinceCleanUp).getCodecInfos();
        }
        return ((MediaCodecInfo[]) this.cache)[i];
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
    public boolean isFeatureRequired(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
    public boolean isFeatureSupported(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    public long readUint(DefaultExtractorInput defaultExtractorInput) {
        ParsableByteArray parsableByteArray = (ParsableByteArray) this.cache;
        int i = 0;
        defaultExtractorInput.peekFully(parsableByteArray.data, 0, 1, false);
        int i2 = parsableByteArray.data[0] & 255;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (~i3);
        defaultExtractorInput.peekFully(parsableByteArray.data, 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (parsableByteArray.data[i] & 255) + (i5 << 8);
        }
        this.operationsSinceCleanUp = i4 + 1 + this.operationsSinceCleanUp;
        return i5;
    }

    public void release() {
        CharArrayPool charArrayPool = CharArrayPool.INSTANCE;
        char[] array = (char[]) this.cache;
        charArrayPool.getClass();
        Intrinsics.checkNotNullParameter(array, "array");
        synchronized (charArrayPool) {
            int i = charArrayPool.charsTotal;
            if (array.length + i < ArrayPoolsKt.MAX_CHARS_IN_POOL) {
                charArrayPool.charsTotal = i + array.length;
                charArrayPool.arrays.addLast(array);
            }
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
    public boolean secureDecodersExplicit() {
        return true;
    }

    public synchronized void set(MemoryCache$Key memoryCache$Key, Bitmap bitmap, Map map, int i) {
        try {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.cache;
            Object obj = linkedHashMap.get(memoryCache$Key);
            if (obj == null) {
                obj = new ArrayList();
                linkedHashMap.put(memoryCache$Key, obj);
            }
            ArrayList arrayList = (ArrayList) obj;
            int identityHashCode = System.identityHashCode(bitmap);
            InternalValue internalValue = new InternalValue(identityHashCode, new WeakReference(bitmap), map, i);
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    arrayList.add(internalValue);
                    break;
                }
                InternalValue internalValue2 = (InternalValue) arrayList.get(i2);
                if (i < internalValue2.size) {
                    i2++;
                } else if (internalValue2.identityHashCode == identityHashCode && internalValue2.bitmap.get() == bitmap) {
                    arrayList.set(i2, internalValue);
                } else {
                    arrayList.add(i2, internalValue);
                }
            }
            int i3 = this.operationsSinceCleanUp;
            this.operationsSinceCleanUp = i3 + 1;
            if (i3 >= 10) {
                cleanUp$coil_base_release();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public String toString() {
        switch (this.$r8$classId) {
            case OffsetKt.Start /* 9 */:
                return new String((char[]) this.cache, 0, this.operationsSinceCleanUp);
            default:
                return super.toString();
        }
    }

    public void write(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        int length = text.length();
        if (length == 0) {
            return;
        }
        ensureTotalCapacity(this.operationsSinceCleanUp, length);
        text.getChars(0, text.length(), (char[]) this.cache, this.operationsSinceCleanUp);
        this.operationsSinceCleanUp += length;
    }

    public RealWeakMemoryCache(ConnectionResult connectionResult, int i) {
        this.$r8$classId = 7;
        zzah.checkNotNull(connectionResult);
        this.cache = connectionResult;
        this.operationsSinceCleanUp = i;
    }

    public RealWeakMemoryCache(int i, List list) {
        this.$r8$classId = 1;
        this.operationsSinceCleanUp = i;
        this.cache = list;
    }

    public RealWeakMemoryCache(int i) {
        this.$r8$classId = i;
        switch (i) {
            case 3:
                this.operationsSinceCleanUp = 1;
                this.cache = Collections.singletonList(null);
                break;
            case 4:
            case OffsetKt.End /* 6 */:
            case 7:
            default:
                this.cache = new LinkedHashMap();
                break;
            case OffsetKt.Right /* 5 */:
                this.cache = new ParsableByteArray(8);
                break;
            case 8:
                this.operationsSinceCleanUp = 24;
                this.cache = new float[24];
                break;
            case OffsetKt.Start /* 9 */:
                break;
        }
    }

    public RealWeakMemoryCache(TrieNode trieNode, int i) {
        this.$r8$classId = 2;
        this.cache = trieNode;
        this.operationsSinceCleanUp = i;
    }

    public RealWeakMemoryCache(boolean z, boolean z2) {
        this.$r8$classId = 4;
        this.operationsSinceCleanUp = (z || z2) ? 1 : 0;
    }
}
