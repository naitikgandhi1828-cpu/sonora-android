package coil.fetch;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.TypedValue;
import android.webkit.MimeTypeMap;
import androidx.appcompat.widget.ResourceManagerInternal;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.core.content.res.ResourcesCompat;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import coil.ImageLoaders;
import coil.decode.AssetMetadata;
import coil.decode.DataSource;
import coil.decode.ResourceMetadata;
import coil.decode.SourceImageSource;
import coil.request.Options;
import coil.size.Dimension;
import coil.size.Size;
import coil.util.Utils;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.io.InputStream;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okio.Okio;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public final class AssetUriFetcher implements Fetcher {
    public final /* synthetic */ int $r8$classId;
    public final Uri data;
    public final Options options;

    public /* synthetic */ AssetUriFetcher(Uri uri, Options options, int i) {
        this.$r8$classId = i;
        this.data = uri;
        this.options = options;
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0203  */
    @Override // coil.fetch.Fetcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetch(Continuation continuation) {
        InputStream openInputStream;
        List<String> pathSegments;
        int size;
        Bundle bundle;
        Integer intOrNull;
        Drawable drawable;
        DataSource dataSource = DataSource.DISK;
        boolean z = true;
        Options options = this.options;
        Uri uri = this.data;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                String joinToString$default = CollectionsKt.joinToString$default(CollectionsKt.drop(1, uri.getPathSegments()), "/", null, null, null, 62);
                return new SourceResult(new SourceImageSource(Okio.buffer(Okio.source(options.context.getAssets().open(joinToString$default))), new AssetMetadata()), Utils.getMimeTypeFromUrl(MimeTypeMap.getSingleton(), joinToString$default), dataSource);
            case 1:
                ContentResolver contentResolver = options.context.getContentResolver();
                if (Intrinsics.areEqual(uri.getAuthority(), "com.android.contacts") && Intrinsics.areEqual(uri.getLastPathSegment(), "display_photo")) {
                    AssetFileDescriptor openAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
                    openInputStream = openAssetFileDescriptor != null ? openAssetFileDescriptor.createInputStream() : null;
                    if (openInputStream == null) {
                        throw new IllegalStateException(("Unable to find a contact photo associated with '" + uri + "'.").toString());
                    }
                } else if (Intrinsics.areEqual(uri.getAuthority(), "media") && (size = (pathSegments = uri.getPathSegments()).size()) >= 3 && Intrinsics.areEqual(pathSegments.get(size - 3), "audio") && Intrinsics.areEqual(pathSegments.get(size - 2), "albums")) {
                    Size size2 = options.size;
                    Dimension dimension = size2.width;
                    Dimension.Pixels pixels = dimension instanceof Dimension.Pixels ? (Dimension.Pixels) dimension : null;
                    if (pixels != null) {
                        Dimension dimension2 = size2.height;
                        Dimension.Pixels pixels2 = dimension2 instanceof Dimension.Pixels ? (Dimension.Pixels) dimension2 : null;
                        if (pixels2 != null) {
                            bundle = new Bundle(1);
                            bundle.putParcelable("android.content.extra.SIZE", new Point(pixels.px, pixels2.px));
                            AssetFileDescriptor openTypedAssetFile = contentResolver.openTypedAssetFile(uri, "image/*", bundle, null);
                            openInputStream = openTypedAssetFile != null ? openTypedAssetFile.createInputStream() : null;
                            if (openInputStream == null) {
                                throw new IllegalStateException(("Unable to find a music thumbnail associated with '" + uri + "'.").toString());
                            }
                        }
                    }
                    bundle = null;
                    AssetFileDescriptor openTypedAssetFile2 = contentResolver.openTypedAssetFile(uri, "image/*", bundle, null);
                    if (openTypedAssetFile2 != null) {
                    }
                    if (openInputStream == null) {
                    }
                } else {
                    openInputStream = contentResolver.openInputStream(uri);
                    if (openInputStream == null) {
                        throw new IllegalStateException(("Unable to open '" + uri + "'.").toString());
                    }
                }
                return new SourceResult(new SourceImageSource(Okio.buffer(Okio.source(openInputStream)), new AssetMetadata()), contentResolver.getType(uri), dataSource);
            default:
                String authority = uri.getAuthority();
                if (authority != null) {
                    String str = StringsKt.isBlank(authority) ? null : authority;
                    if (str != null) {
                        String str2 = (String) CollectionsKt.lastOrNull(uri.getPathSegments());
                        if (str2 == null || (intOrNull = StringsKt__StringsJVMKt.toIntOrNull(str2)) == null) {
                            throw new IllegalStateException("Invalid android.resource URI: " + uri);
                        }
                        int intValue = intOrNull.intValue();
                        Context context = options.context;
                        Resources resources = str.equals(context.getPackageName()) ? context.getResources() : context.getPackageManager().getResourcesForApplication(str);
                        TypedValue typedValue = new TypedValue();
                        resources.getValue(intValue, typedValue, true);
                        CharSequence charSequence = typedValue.string;
                        String mimeTypeFromUrl = Utils.getMimeTypeFromUrl(MimeTypeMap.getSingleton(), charSequence.subSequence(StringsKt.lastIndexOf$default(charSequence, '/', 0, 6), charSequence.length()).toString());
                        if (!Intrinsics.areEqual(mimeTypeFromUrl, "text/xml")) {
                            TypedValue typedValue2 = new TypedValue();
                            return new SourceResult(new SourceImageSource(Okio.buffer(Okio.source(resources.openRawResource(intValue, typedValue2))), new ResourceMetadata(typedValue2.density)), mimeTypeFromUrl, dataSource);
                        }
                        if (str.equals(context.getPackageName())) {
                            drawable = ResourceManagerInternal.get().getDrawable(context, intValue);
                            if (drawable == null) {
                                throw new IllegalStateException(Scale$$ExternalSyntheticOutline0.m("Invalid resource ID: ", intValue).toString());
                            }
                        } else {
                            XmlResourceParser xml = resources.getXml(intValue);
                            int next = xml.next();
                            while (next != 2 && next != 1) {
                                next = xml.next();
                            }
                            if (next != 2) {
                                throw new XmlPullParserException("No start tag found.");
                            }
                            Resources.Theme theme = context.getTheme();
                            int i = ResourcesCompat.$r8$clinit;
                            drawable = resources.getDrawable(intValue, theme);
                            if (drawable == null) {
                                throw new IllegalStateException(Scale$$ExternalSyntheticOutline0.m("Invalid resource ID: ", intValue).toString());
                            }
                        }
                        if (!(drawable instanceof VectorDrawable) && !(drawable instanceof VectorDrawableCompat)) {
                            z = false;
                        }
                        if (z) {
                            drawable = new BitmapDrawable(context.getResources(), ImageLoaders.convertToBitmap(drawable, options.config, options.size, options.scale, options.allowInexactSize));
                        }
                        return new DrawableResult(drawable, z, dataSource);
                    }
                }
                throw new IllegalStateException("Invalid android.resource URI: " + uri);
        }
    }
}
