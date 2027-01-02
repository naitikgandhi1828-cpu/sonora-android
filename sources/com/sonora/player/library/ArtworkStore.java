package com.sonora.player.library;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.os.Handler;
import android.os.Looper;
import android.util.LruCache;
import androidx.activity.ComponentDialog$$ExternalSyntheticLambda1;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import coil.ImageLoaders;
import coil.decode.BitmapFactoryDecoder$$ExternalSyntheticLambda0;
import coil.util.Lifecycles;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import okio.internal.ZipFilesKt$buildIndex$$inlined$sortedBy$1;

/* loaded from: classes.dex */
public final class ArtworkStore {
    public final BitmapFactoryDecoder$$ExternalSyntheticLambda0 directoryProvider;
    public static final List sidecarNames = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"cover", "folder", "front", "album", "albumart", "artwork", "thumb"});
    public static final List sidecarExtensions = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"jpg", "jpeg", "png", "webp"});
    public final ParcelableSnapshotMutableIntState revision$delegate = AnchoredGroupPath.mutableIntStateOf(0);
    public final SynchronizedLazyImpl directory$delegate = ResultKt.lazy(new BitmapFactoryDecoder$$ExternalSyntheticLambda0(5, this));
    public final SizedCache memory = new SizedCache(50331648, 24);
    public final SizedCache thumbMemory = new SizedCache(16777216, 300);
    public final AtomicBoolean bumpPending = new AtomicBoolean(false);

    public final class SizedCache extends LruCache {
        public final int share;

        public SizedCache(int i, int i2) {
            super(i);
            this.share = i / i2;
        }

        @Override // android.util.LruCache
        public final int sizeOf(Object obj, Object obj2) {
            String key = (String) obj;
            Bitmap value = (Bitmap) obj2;
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            return Math.max(this.share, value.getByteCount());
        }
    }

    public ArtworkStore(Application application) {
        this.directoryProvider = new BitmapFactoryDecoder$$ExternalSyntheticLambda0(4, application);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap decode(File file, int i, boolean z) {
        Object createFailure;
        BitmapFactory.Options options;
        Object createFailure2;
        if (!file.isFile()) {
            return null;
        }
        try {
            options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(file.getPath(), options);
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        if (options.outWidth > 0 && options.outHeight > 0) {
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            int max = Math.max(options.outWidth, options.outHeight);
            int i2 = 1;
            while (i > 0) {
                int i3 = i2 * 2;
                if (max / i3 < i) {
                    break;
                }
                i2 = i3;
            }
            options2.inSampleSize = i2;
            Bitmap decodeFile = BitmapFactory.decodeFile(file.getPath(), options2);
            if (decodeFile != null) {
                if (z) {
                    try {
                        createFailure2 = Integer.valueOf(new ExifInterface(file.getPath()).getAttributeInt("Orientation", 1));
                    } catch (Throwable th2) {
                        createFailure2 = ResultKt.createFailure(th2);
                    }
                    if (createFailure2 instanceof Result.Failure) {
                        createFailure2 = 1;
                    }
                    decodeFile = upright(decodeFile, ((Number) createFailure2).intValue());
                }
                createFailure = ImageLoaders.resized(decodeFile, i);
                return (Bitmap) (createFailure instanceof Result.Failure ? null : createFailure);
            }
        }
        createFailure = null;
        return (Bitmap) (createFailure instanceof Result.Failure ? null : createFailure);
    }

    public static Bitmap image$default(ArtworkStore artworkStore, String str) {
        artworkStore.getClass();
        if (str == null || str.length() == 0) {
            return null;
        }
        String str2 = str + "@1200";
        SizedCache sizedCache = artworkStore.memory;
        Bitmap bitmap = (Bitmap) sizedCache.get(str2);
        if (bitmap != null) {
            return bitmap;
        }
        Bitmap decode = decode(artworkStore.fullFile(str), 1200, false);
        if (decode == null) {
            return null;
        }
        sizedCache.put(str2, decode);
        return decode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [kotlin.Result$Failure] */
    public static Bitmap upright(Bitmap bitmap, int i) {
        Bitmap bitmap2;
        Matrix matrix = new Matrix();
        switch (i) {
            case 2:
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 3:
                matrix.postRotate(180.0f);
                break;
            case 4:
                matrix.postScale(1.0f, -1.0f);
                break;
            case OffsetKt.Right /* 5 */:
                matrix.postRotate(90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case OffsetKt.End /* 6 */:
                matrix.postRotate(90.0f);
                break;
            case 7:
                matrix.postRotate(270.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 8:
                matrix.postRotate(270.0f);
                break;
            default:
                return bitmap;
        }
        try {
            bitmap2 = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        } catch (Throwable th) {
            bitmap2 = ResultKt.createFailure(th);
        }
        if (!(bitmap2 instanceof Result.Failure)) {
            bitmap = bitmap2;
        }
        return bitmap;
    }

    public static boolean writeJpeg(Bitmap bitmap, File file, int i) {
        Object createFailure;
        try {
            File file2 = new File(file.getParentFile(), file.getName() + "." + System.nanoTime() + ".tmp");
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                boolean compress = bitmap.compress(Bitmap.CompressFormat.JPEG, i, fileOutputStream);
                CloseableKt.closeFinally(fileOutputStream, null);
                boolean z = false;
                if (compress) {
                    if (!file2.renameTo(file)) {
                        file.delete();
                        if (!file2.renameTo(file)) {
                            file2.delete();
                        }
                    }
                    z = true;
                } else {
                    file2.delete();
                }
                createFailure = Boolean.valueOf(z);
            } finally {
            }
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        Object obj = Boolean.FALSE;
        if (createFailure instanceof Result.Failure) {
            createFailure = obj;
        }
        return ((Boolean) createFailure).booleanValue();
    }

    public final void bumpRevision() {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper == null || Intrinsics.areEqual(Looper.myLooper(), mainLooper)) {
            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = this.revision$delegate;
            parcelableSnapshotMutableIntState.setIntValue(parcelableSnapshotMutableIntState.getIntValue() + 1);
            return;
        }
        AtomicBoolean atomicBoolean = this.bumpPending;
        if (!atomicBoolean.compareAndSet(false, true) || new Handler(mainLooper).post(new ComponentDialog$$ExternalSyntheticLambda1(22, this))) {
            return;
        }
        atomicBoolean.set(false);
    }

    public final void clear() {
        this.memory.evictAll();
        this.thumbMemory.evictAll();
        try {
            File[] listFiles = ((File) this.directory$delegate.getValue()).listFiles();
            if (listFiles != null) {
                for (File file : listFiles) {
                    file.delete();
                }
            }
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
        bumpRevision();
    }

    public final File fullFile(String str) {
        return new File((File) this.directory$delegate.getValue(), ErrorCode$EnumUnboxingLocalUtility.m$1(str, ".jpg"));
    }

    public final String hasArtwork(String forAlbumKey) {
        Intrinsics.checkNotNullParameter(forAlbumKey, "forAlbumKey");
        String hash$app_release = Lifecycles.hash$app_release(forAlbumKey);
        if (fullFile(hash$app_release).isFile()) {
            return hash$app_release;
        }
        return null;
    }

    public final String importSidecarArtwork(File file, String albumKey) {
        Object createFailure;
        List<String> list;
        Bitmap decode;
        Intrinsics.checkNotNullParameter(albumKey, "albumKey");
        try {
            createFailure = file.listFiles();
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        if (createFailure instanceof Result.Failure) {
            createFailure = null;
        }
        File[] fileArr = (File[]) createFailure;
        if (fileArr == null) {
            return null;
        }
        for (File file2 : ArraysKt.sortedWith(fileArr, new ZipFilesKt$buildIndex$$inlined$sortedBy$1(1))) {
            String name = file2.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (!StringsKt__StringsJVMKt.startsWith(name, ".", false)) {
                String deletingPathExtension = PathTextKt.deletingPathExtension(name);
                Locale locale = Locale.ROOT;
                String lowerCase = deletingPathExtension.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String lowerCase2 = PathTextKt.pathExtension(name).toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (sidecarExtensions.contains(lowerCase2) && ((list = sidecarNames) == null || !list.isEmpty())) {
                    for (String str : list) {
                        if (lowerCase.equals(str) || StringsKt__StringsJVMKt.startsWith(lowerCase, str, false)) {
                            if (file2.isFile()) {
                                String hash$app_release = Lifecycles.hash$app_release(albumKey);
                                if (!fullFile(hash$app_release).isFile() && ((decode = decode(file2, 1000, true)) == null || !write(decode, hash$app_release))) {
                                    hash$app_release = null;
                                }
                                if (hash$app_release != null) {
                                    return hash$app_release;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String store(String forAlbumKey, byte[] data) {
        Object createFailure;
        Bitmap bitmap;
        BitmapFactory.Options options;
        Object createFailure2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(forAlbumKey, "forAlbumKey");
        String hash$app_release = Lifecycles.hash$app_release(forAlbumKey);
        if (fullFile(hash$app_release).isFile()) {
            return hash$app_release;
        }
        if (data.length == 0) {
            bitmap = null;
        } else {
            try {
                options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeByteArray(data, 0, data.length, options);
            } catch (Throwable th) {
                createFailure = ResultKt.createFailure(th);
            }
            if (options.outWidth > 0 && options.outHeight > 0) {
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                int i = 1;
                while (true) {
                    int i2 = i * 2;
                    if (Math.max(options.outWidth, options.outHeight) / i2 < 1000) {
                        break;
                    }
                    i = i2;
                }
                options2.inSampleSize = i;
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(data, 0, data.length, options2);
                if (decodeByteArray != null) {
                    try {
                        createFailure2 = Integer.valueOf(new ExifInterface(new ByteArrayInputStream(data)).getAttributeInt("Orientation", 1));
                    } catch (Throwable th2) {
                        createFailure2 = ResultKt.createFailure(th2);
                    }
                    if (createFailure2 instanceof Result.Failure) {
                        createFailure2 = 1;
                    }
                    createFailure = ImageLoaders.resized(upright(decodeByteArray, ((Number) createFailure2).intValue()), 1000);
                    if (createFailure instanceof Result.Failure) {
                        createFailure = null;
                    }
                    bitmap = (Bitmap) createFailure;
                }
            }
            createFailure = null;
            if (createFailure instanceof Result.Failure) {
            }
            bitmap = (Bitmap) createFailure;
        }
        if (bitmap != null && write(bitmap, hash$app_release)) {
            return hash$app_release;
        }
        return null;
    }

    public final boolean write(Bitmap bitmap, String str) {
        Object createFailure;
        boolean z;
        SynchronizedLazyImpl synchronizedLazyImpl = this.directory$delegate;
        try {
            try {
                ((File) synchronizedLazyImpl.getValue()).mkdirs();
            } catch (Throwable th) {
                ResultKt.createFailure(th);
            }
            if (writeJpeg(ImageLoaders.resized(bitmap, 1000), fullFile(str), 88)) {
                writeJpeg(ImageLoaders.resized(bitmap, 200), new File((File) synchronizedLazyImpl.getValue(), str.concat("_t.jpg")), 80);
                bumpRevision();
                z = true;
            } else {
                z = false;
            }
            createFailure = Boolean.valueOf(z);
        } catch (Throwable th2) {
            createFailure = ResultKt.createFailure(th2);
        }
        Object obj = Boolean.FALSE;
        if (createFailure instanceof Result.Failure) {
            createFailure = obj;
        }
        return ((Boolean) createFailure).booleanValue();
    }
}
