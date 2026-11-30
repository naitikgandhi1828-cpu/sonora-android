package coil.decode;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$ImageOnly;
import androidx.compose.foundation.layout.AndroidWindowInsets;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList;
import androidx.compose.ui.unit.Density;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Lifecycle;
import coil.compose.AsyncImagePainter;
import coil.decode.BitmapFactoryDecoder;
import coil.disk.DiskLruCache$$ExternalSyntheticLambda0;
import coil.network.HttpException;
import coil.request.ImageRequest;
import coil.request.Options;
import coil.size.Scale;
import coil.size.Size;
import coil.util.Utils;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.drive.DriveAPI;
import com.sonora.player.library.ArtworkStore;
import com.sonora.player.library.LibraryIndexer;
import com.sonora.player.library.Track;
import com.sonora.player.ui.browse.PlayerTransition;
import com.sonora.player.ui.common.ArtworkAnchors;
import com.sonora.player.ui.common.Haptics;
import com.sonora.player.ui.tags.LyricsModel;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.math.MathKt;
import kotlin.time.DurationKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorImpl;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.ObjectSerializer;
import okhttp3.OkHttpClient;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import okio.Buffer$inputStream$1;
import okio.Okio;
import okio.PeekSource;
import okio.RealBufferedSource;

/* loaded from: classes.dex */
public final /* synthetic */ class BitmapFactoryDecoder$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ BitmapFactoryDecoder$$ExternalSyntheticLambda0(int i, Object obj) {
        this.$r8$classId = i;
        this.f$0 = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:231:0x019f, code lost:
    
        if (coil.decode.ExifUtilsKt.RESPECT_PERFORMANCE_MIME_TYPES.contains(r8) != false) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x01e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01fc  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke() {
        ExifData exifData;
        Exception exc;
        int i;
        boolean z;
        int i2;
        boolean z2;
        int min;
        double max;
        Bitmap createBitmap;
        int intValue;
        ExifInterface.ExifAttribute exifAttribute;
        int intValue2;
        int i3;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                BitmapFactory.Options options = new BitmapFactory.Options();
                BitmapFactoryDecoder bitmapFactoryDecoder = (BitmapFactoryDecoder) this.f$0;
                ResponseBody responseBody = bitmapFactoryDecoder.source;
                BitmapFactoryDecoder.ExceptionCatchingSource exceptionCatchingSource = new BitmapFactoryDecoder.ExceptionCatchingSource(responseBody.source());
                RealBufferedSource buffer = Okio.buffer(exceptionCatchingSource);
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(new Buffer$inputStream$1(Okio.buffer(new PeekSource(buffer)), r2 ? 1 : 0), null, options);
                Exception exc2 = exceptionCatchingSource.exception;
                if (exc2 != null) {
                    throw exc2;
                }
                options.inJustDecodeBounds = false;
                Paint paint = ExifUtils.PAINT;
                String str = options.outMimeType;
                Set set = ExifUtilsKt.RESPECT_PERFORMANCE_MIME_TYPES;
                int ordinal = bitmapFactoryDecoder.exifOrientationPolicy.ordinal();
                if (ordinal != 0) {
                    if (ordinal == 1) {
                        if (str != null) {
                            break;
                        }
                    } else if (ordinal != 2) {
                        throw new HttpException();
                    }
                    ExifInterface exifInterface = new ExifInterface(new ExifInterfaceInputStream(new Buffer$inputStream$1(Okio.buffer(new PeekSource(buffer)), r2 ? 1 : 0)));
                    ExifInterface.ExifAttribute exifAttribute2 = exifInterface.getExifAttribute("Orientation");
                    if (exifAttribute2 != null) {
                        try {
                            intValue = exifAttribute2.getIntValue(exifInterface.mExifByteOrder);
                        } catch (NumberFormatException unused) {
                        }
                        boolean z3 = intValue != 2 || intValue == 7 || intValue == 4 || intValue == 5;
                        exifAttribute = exifInterface.getExifAttribute("Orientation");
                        if (exifAttribute != null) {
                            try {
                                intValue2 = exifAttribute.getIntValue(exifInterface.mExifByteOrder);
                            } catch (NumberFormatException unused2) {
                            }
                            switch (intValue2) {
                                case 3:
                                case 4:
                                    i3 = 180;
                                    break;
                                case OffsetKt.Right /* 5 */:
                                case 8:
                                    i3 = 270;
                                    break;
                                case OffsetKt.End /* 6 */:
                                case 7:
                                    i3 = 90;
                                    break;
                                default:
                                    i3 = 0;
                                    break;
                            }
                            exifData = new ExifData(i3, z3);
                            exc = exceptionCatchingSource.exception;
                            if (exc == null) {
                                throw exc;
                            }
                            options.inMutable = false;
                            Options options2 = bitmapFactoryDecoder.options;
                            ColorSpace colorSpace = options2.colorSpace;
                            if (colorSpace != null) {
                                options.inPreferredColorSpace = colorSpace;
                            }
                            options.inPremultiplied = options2.premultipliedAlpha;
                            int i4 = exifData.rotationDegrees;
                            Bitmap.Config config = options2.config;
                            boolean z4 = exifData.isFlipped;
                            if ((z4 || i4 > 0) && (config == null || config == Bitmap.Config.HARDWARE)) {
                                config = Bitmap.Config.ARGB_8888;
                            }
                            if (options2.allowRgb565 && config == Bitmap.Config.ARGB_8888 && Intrinsics.areEqual(options.outMimeType, "image/jpeg")) {
                                config = Bitmap.Config.RGB_565;
                            }
                            Bitmap.Config config2 = options.outConfig;
                            Bitmap.Config config3 = Bitmap.Config.RGBA_F16;
                            if (config2 == config3 && config != Bitmap.Config.HARDWARE) {
                                config = config3;
                            }
                            options.inPreferredConfig = config;
                            DurationKt metadata = responseBody.getMetadata();
                            boolean z5 = metadata instanceof ResourceMetadata;
                            Context context = options2.context;
                            Size size = options2.size;
                            if (z5 && Intrinsics.areEqual(size, Size.ORIGINAL)) {
                                options.inSampleSize = 1;
                                options.inScaled = true;
                                options.inDensity = ((ResourceMetadata) metadata).density;
                                options.inTargetDensity = context.getResources().getDisplayMetrics().densityDpi;
                                i2 = 1;
                                z2 = false;
                                i = i4;
                                z = z4;
                            } else {
                                int i5 = options.outWidth;
                                if (i5 > 0) {
                                    int i6 = options.outHeight;
                                    if (i6 <= 0) {
                                        i2 = 1;
                                        i = i4;
                                        z = z4;
                                    } else {
                                        int i7 = (i4 == 90 || i4 == 270) ? i6 : i5;
                                        if (i4 != 90 && i4 != 270) {
                                            i5 = i6;
                                        }
                                        Size size2 = Size.ORIGINAL;
                                        boolean areEqual = Intrinsics.areEqual(size, size2);
                                        Scale scale = options2.scale;
                                        int px = areEqual ? i7 : Utils.toPx(size.width, scale);
                                        int px2 = Intrinsics.areEqual(size, size2) ? i5 : Utils.toPx(size.height, scale);
                                        int highestOneBit = Integer.highestOneBit(i7 / px);
                                        int highestOneBit2 = Integer.highestOneBit(i5 / px2);
                                        int ordinal2 = scale.ordinal();
                                        if (ordinal2 == 0) {
                                            min = Math.min(highestOneBit, highestOneBit2);
                                        } else {
                                            if (ordinal2 != 1) {
                                                throw new HttpException();
                                            }
                                            min = Math.max(highestOneBit, highestOneBit2);
                                        }
                                        if (min < 1) {
                                            min = 1;
                                        }
                                        options.inSampleSize = min;
                                        double d = min;
                                        i = i4;
                                        z = z4;
                                        double d2 = i5 / d;
                                        double d3 = px / (i7 / d);
                                        double d4 = px2 / d2;
                                        int ordinal3 = scale.ordinal();
                                        if (ordinal3 == 0) {
                                            max = Math.max(d3, d4);
                                        } else {
                                            if (ordinal3 != 1) {
                                                throw new HttpException();
                                            }
                                            max = Math.min(d3, d4);
                                        }
                                        if (options2.allowInexactSize && max > 1.0d) {
                                            max = 1.0d;
                                        }
                                        boolean z6 = max == 1.0d;
                                        options.inScaled = !z6;
                                        if (!z6) {
                                            if (max > 1.0d) {
                                                options.inDensity = MathKt.roundToInt(Integer.MAX_VALUE / max);
                                                options.inTargetDensity = Integer.MAX_VALUE;
                                            } else {
                                                options.inDensity = Integer.MAX_VALUE;
                                                options.inTargetDensity = MathKt.roundToInt(Integer.MAX_VALUE * max);
                                            }
                                        }
                                        i2 = 1;
                                        z2 = false;
                                    }
                                } else {
                                    i = i4;
                                    z = z4;
                                    i2 = 1;
                                }
                                options.inSampleSize = i2;
                                z2 = false;
                                options.inScaled = false;
                            }
                            try {
                                Bitmap decodeStream = BitmapFactory.decodeStream(new Buffer$inputStream$1(buffer, i2), null, options);
                                CloseableKt.closeFinally(buffer, null);
                                Exception exc3 = exceptionCatchingSource.exception;
                                if (exc3 != null) {
                                    throw exc3;
                                }
                                if (decodeStream == null) {
                                    throw new IllegalStateException("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the input source (e.g. network, disk, or memory) as it's not encoded as a valid image format.");
                                }
                                decodeStream.setDensity(context.getResources().getDisplayMetrics().densityDpi);
                                if (z || i > 0) {
                                    Matrix matrix = new Matrix();
                                    float width = decodeStream.getWidth() / 2.0f;
                                    float height = decodeStream.getHeight() / 2.0f;
                                    if (z) {
                                        matrix.postScale(-1.0f, 1.0f, width, height);
                                    }
                                    if (i > 0) {
                                        matrix.postRotate(i, width, height);
                                    }
                                    RectF rectF = new RectF(0.0f, 0.0f, decodeStream.getWidth(), decodeStream.getHeight());
                                    matrix.mapRect(rectF);
                                    float f = rectF.left;
                                    if (f != 0.0f || rectF.top != 0.0f) {
                                        matrix.postTranslate(-f, -rectF.top);
                                    }
                                    if (i == 90 || i == 270) {
                                        int height2 = decodeStream.getHeight();
                                        int width2 = decodeStream.getWidth();
                                        Bitmap.Config config4 = decodeStream.getConfig();
                                        if (config4 == null) {
                                            config4 = Bitmap.Config.ARGB_8888;
                                        }
                                        createBitmap = Bitmap.createBitmap(height2, width2, config4);
                                    } else {
                                        int width3 = decodeStream.getWidth();
                                        int height3 = decodeStream.getHeight();
                                        Bitmap.Config config5 = decodeStream.getConfig();
                                        if (config5 == null) {
                                            config5 = Bitmap.Config.ARGB_8888;
                                        }
                                        createBitmap = Bitmap.createBitmap(width3, height3, config5);
                                    }
                                    new Canvas(createBitmap).drawBitmap(decodeStream, matrix, ExifUtils.PAINT);
                                    decodeStream.recycle();
                                    decodeStream = createBitmap;
                                }
                                BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), decodeStream);
                                if (options.inSampleSize > 1 || options.inScaled) {
                                    z2 = true;
                                }
                                return new DecodeResult(bitmapDrawable, z2);
                            } finally {
                            }
                        }
                        intValue2 = 1;
                        switch (intValue2) {
                        }
                        exifData = new ExifData(i3, z3);
                        exc = exceptionCatchingSource.exception;
                        if (exc == null) {
                        }
                    }
                    intValue = 1;
                    if (intValue != 2) {
                    }
                    exifAttribute = exifInterface.getExifAttribute("Orientation");
                    if (exifAttribute != null) {
                    }
                    intValue2 = 1;
                    switch (intValue2) {
                    }
                    exifData = new ExifData(i3, z3);
                    exc = exceptionCatchingSource.exception;
                    if (exc == null) {
                    }
                }
                exifData = ExifData.NONE;
                exc = exceptionCatchingSource.exception;
                if (exc == null) {
                }
                break;
            case 1:
                return (ImageRequest) ((AsyncImagePainter) this.f$0).request$delegate.getValue();
            case 2:
                OkHttpClient.Builder newBuilder = ((DriveAPI) this.f$0).client.newBuilder();
                TimeUnit unit = TimeUnit.SECONDS;
                Intrinsics.checkNotNullParameter(unit, "unit");
                newBuilder.readTimeout = Util.checkDuration(60L, unit);
                TimeUnit unit2 = TimeUnit.HOURS;
                Intrinsics.checkNotNullParameter(unit2, "unit");
                newBuilder.callTimeout = Util.checkDuration(2L, unit2);
                return new OkHttpClient(newBuilder);
            case 3:
                return Boolean.valueOf(((Lifecycle) this.f$0).getCurrentState().compareTo(Lifecycle.State.RESUMED) >= 0);
            case 4:
                File file = new File(((Application) this.f$0).getFilesDir(), "Artwork");
                file.mkdirs();
                return file;
            case OffsetKt.Right /* 5 */:
                return (File) ((ArtworkStore) this.f$0).directoryProvider.invoke();
            case OffsetKt.End /* 6 */:
                return ((Context) this.f$0).getSharedPreferences("sonora.library", 0);
            case 7:
                return Boolean.valueOf(((LibraryIndexer) this.f$0).cancelled);
            case 8:
                HashMap hashMap = new HashMap();
                ListIterator listIterator = ((AbstractPersistentList) this.f$0).listIterator(0);
                while (listIterator.hasNext()) {
                    Track track = (Track) listIterator.next();
                    String str2 = track.artworkKey;
                    if (str2 != null) {
                        hashMap.putIfAbsent(track.getAlbumKey(), str2);
                    }
                }
                return hashMap;
            case OffsetKt.Start /* 9 */:
                return new PlayerTransition(false, (ArtworkAnchors) this.f$0);
            case OffsetKt.Left /* 10 */:
                return Boolean.valueOf(((AndroidWindowInsets) this.f$0).getInsets$foundation_layout_release().bottom > 0);
            case 11:
                WeakReference weakReference = Haptics.view;
                View view = (View) this.f$0;
                Intrinsics.checkNotNullParameter(view, "view");
                if (Haptics.view.get() != view) {
                    Haptics.view = new WeakReference(view);
                }
                return Unit.INSTANCE;
            case 12:
                ((Ref$LongRef) this.f$0).element = 0L;
                return Unit.INSTANCE;
            case 13:
                LyricsModel lyricsModel = (LyricsModel) this.f$0;
                lyricsModel.found$delegate.setValue(null);
                lyricsModel.foundForTrackID$delegate.setValue(null);
                lyricsModel.setMessage(null);
                return Unit.INSTANCE;
            case 14:
                ActivityResultContracts$PickVisualMedia$ImageOnly activityResultContracts$PickVisualMedia$ImageOnly = ActivityResultContracts$PickVisualMedia$ImageOnly.INSTANCE;
                PickVisualMediaRequest pickVisualMediaRequest = new PickVisualMediaRequest();
                pickVisualMediaRequest.mediaType = activityResultContracts$PickVisualMedia$ImageOnly;
                ((ManagedActivityResultLauncher) this.f$0).launch(pickVisualMediaRequest);
                return Unit.INSTANCE;
            case OffsetKt.Horizontal /* 15 */:
                SerialDescriptorImpl serialDescriptorImpl = (SerialDescriptorImpl) this.f$0;
                return Integer.valueOf(EnumsKt.hashCodeImpl(serialDescriptorImpl, serialDescriptorImpl.typeParametersDescriptors));
            default:
                return Okio.buildSerialDescriptor("kotlin.Unit", StructureKind.MAP.INSTANCE$3, new SerialDescriptor[0], new DiskLruCache$$ExternalSyntheticLambda0(24, (ObjectSerializer) this.f$0));
        }
    }

    public /* synthetic */ BitmapFactoryDecoder$$ExternalSyntheticLambda0(AndroidWindowInsets androidWindowInsets, Density density) {
        this.$r8$classId = 10;
        this.f$0 = androidWindowInsets;
    }
}
