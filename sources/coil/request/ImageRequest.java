package coil.request;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import coil.compose.AsyncImagePainter$updateRequest$2$1;
import coil.request.Parameters;
import coil.size.DisplaySizeResolver;
import coil.size.Precision;
import coil.size.Scale;
import coil.size.SizeResolver;
import coil.size.ViewSizeResolver;
import coil.transition.NoneTransition$Factory;
import coil.util.Collections;
import coil.util.Requests;
import coil.util.Utils;
import java.util.Arrays;
import java.util.LinkedHashMap;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import okhttp3.Headers;

/* loaded from: classes.dex */
public final class ImageRequest {
    public final boolean allowConversionToBitmap;
    public final boolean allowHardware;
    public final boolean allowRgb565;
    public final Bitmap.Config bitmapConfig;
    public final Context context;
    public final Object data;
    public final CoroutineDispatcher decoderDispatcher;
    public final DefaultRequestOptions defaults;
    public final DefinedRequestOptions defined;
    public final CachePolicy diskCachePolicy;
    public final CoroutineDispatcher fetcherDispatcher;
    public final Headers headers;
    public final CoroutineDispatcher interceptorDispatcher;
    public final Lifecycle lifecycle;
    public final CachePolicy memoryCachePolicy;
    public final CachePolicy networkCachePolicy;
    public final Parameters parameters;
    public final Precision precision;
    public final boolean premultipliedAlpha;
    public final Scale scale;
    public final SizeResolver sizeResolver;
    public final Tags tags;
    public final AsyncImagePainter$updateRequest$2$1 target;
    public final CoroutineDispatcher transformationDispatcher;
    public final EmptyList transformations;
    public final NoneTransition$Factory transitionFactory;

    public ImageRequest(Context context, Object obj, AsyncImagePainter$updateRequest$2$1 asyncImagePainter$updateRequest$2$1, Bitmap.Config config, Precision precision, EmptyList emptyList, NoneTransition$Factory noneTransition$Factory, Headers headers, Tags tags, boolean z, boolean z2, boolean z3, boolean z4, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, CoroutineDispatcher coroutineDispatcher3, CoroutineDispatcher coroutineDispatcher4, Lifecycle lifecycle, SizeResolver sizeResolver, Scale scale, Parameters parameters, DefinedRequestOptions definedRequestOptions, DefaultRequestOptions defaultRequestOptions) {
        this.context = context;
        this.data = obj;
        this.target = asyncImagePainter$updateRequest$2$1;
        this.bitmapConfig = config;
        this.precision = precision;
        this.transformations = emptyList;
        this.transitionFactory = noneTransition$Factory;
        this.headers = headers;
        this.tags = tags;
        this.allowConversionToBitmap = z;
        this.allowHardware = z2;
        this.allowRgb565 = z3;
        this.premultipliedAlpha = z4;
        this.memoryCachePolicy = cachePolicy;
        this.diskCachePolicy = cachePolicy2;
        this.networkCachePolicy = cachePolicy3;
        this.interceptorDispatcher = coroutineDispatcher;
        this.fetcherDispatcher = coroutineDispatcher2;
        this.decoderDispatcher = coroutineDispatcher3;
        this.transformationDispatcher = coroutineDispatcher4;
        this.lifecycle = lifecycle;
        this.sizeResolver = sizeResolver;
        this.scale = scale;
        this.parameters = parameters;
        this.defined = definedRequestOptions;
        this.defaults = defaultRequestOptions;
    }

    public static Builder newBuilder$default(ImageRequest imageRequest) {
        Context context = imageRequest.context;
        imageRequest.getClass();
        return new Builder(imageRequest, context);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ImageRequest) {
            ImageRequest imageRequest = (ImageRequest) obj;
            if (Intrinsics.areEqual(this.context, imageRequest.context) && this.data.equals(imageRequest.data) && Intrinsics.areEqual(this.target, imageRequest.target) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && this.bitmapConfig == imageRequest.bitmapConfig && Intrinsics.areEqual((Object) null, (Object) null) && this.precision == imageRequest.precision && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.transformations, imageRequest.transformations) && Intrinsics.areEqual(this.transitionFactory, imageRequest.transitionFactory) && Intrinsics.areEqual(this.headers, imageRequest.headers) && this.tags.equals(imageRequest.tags) && this.allowConversionToBitmap == imageRequest.allowConversionToBitmap && this.allowHardware == imageRequest.allowHardware && this.allowRgb565 == imageRequest.allowRgb565 && this.premultipliedAlpha == imageRequest.premultipliedAlpha && this.memoryCachePolicy == imageRequest.memoryCachePolicy && this.diskCachePolicy == imageRequest.diskCachePolicy && this.networkCachePolicy == imageRequest.networkCachePolicy && Intrinsics.areEqual(this.interceptorDispatcher, imageRequest.interceptorDispatcher) && Intrinsics.areEqual(this.fetcherDispatcher, imageRequest.fetcherDispatcher) && Intrinsics.areEqual(this.decoderDispatcher, imageRequest.decoderDispatcher) && Intrinsics.areEqual(this.transformationDispatcher, imageRequest.transformationDispatcher) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.lifecycle, imageRequest.lifecycle) && this.sizeResolver.equals(imageRequest.sizeResolver) && this.scale == imageRequest.scale && this.parameters.equals(imageRequest.parameters) && this.defined.equals(imageRequest.defined) && Intrinsics.areEqual(this.defaults, imageRequest.defaults)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.data.hashCode() + (this.context.hashCode() * 31)) * 31;
        AsyncImagePainter$updateRequest$2$1 asyncImagePainter$updateRequest$2$1 = this.target;
        int hashCode2 = (this.precision.hashCode() + ((this.bitmapConfig.hashCode() + ((hashCode + (asyncImagePainter$updateRequest$2$1 != null ? asyncImagePainter$updateRequest$2$1.hashCode() : 0)) * 923521)) * 961)) * 29791;
        this.transformations.getClass();
        this.transitionFactory.getClass();
        return this.defaults.hashCode() + ((this.defined.hashCode() + ((this.parameters.entries.hashCode() + ((this.scale.hashCode() + ((this.sizeResolver.hashCode() + ((this.lifecycle.hashCode() + ((this.transformationDispatcher.hashCode() + ((this.decoderDispatcher.hashCode() + ((this.fetcherDispatcher.hashCode() + ((this.interceptorDispatcher.hashCode() + ((this.networkCachePolicy.hashCode() + ((this.diskCachePolicy.hashCode() + ((this.memoryCachePolicy.hashCode() + Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m((this.tags.tags.hashCode() + ((((NoneTransition$Factory.class.hashCode() + ((1 + hashCode2) * 31)) * 31) + Arrays.hashCode(this.headers.namesAndValues)) * 31)) * 31, 31, this.allowConversionToBitmap), 31, this.allowHardware), 31, this.allowRgb565), 31, this.premultipliedAlpha)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * (-1807454463))) * 31);
    }

    public final class Builder {
        public final boolean allowConversionToBitmap;
        public final Context context;
        public Object data;
        public DefaultRequestOptions defaults;
        public final Headers.Builder headers;
        public final Parameters.Builder parameters;
        public Precision precision;
        public final boolean premultipliedAlpha;
        public Lifecycle resolvedLifecycle;
        public Scale resolvedScale;
        public SizeResolver resolvedSizeResolver;
        public Scale scale;
        public SizeResolver sizeResolver;
        public final LinkedHashMap tags;
        public AsyncImagePainter$updateRequest$2$1 target;
        public final EmptyList transformations;

        public Builder(Context context) {
            this.context = context;
            this.defaults = Requests.DEFAULT_REQUEST_OPTIONS;
            this.data = null;
            this.target = null;
            this.precision = null;
            this.transformations = EmptyList.INSTANCE;
            this.headers = null;
            this.tags = null;
            this.allowConversionToBitmap = true;
            this.premultipliedAlpha = true;
            this.parameters = null;
            this.sizeResolver = null;
            this.scale = null;
            this.resolvedLifecycle = null;
            this.resolvedSizeResolver = null;
            this.resolvedScale = null;
        }

        public final ImageRequest build() {
            CoroutineDispatcher coroutineDispatcher;
            SizeResolver sizeResolver;
            Parameters parameters;
            Scale scale;
            Object obj = this.data;
            if (obj == null) {
                obj = NullRequestData.INSTANCE;
            }
            Object obj2 = obj;
            AsyncImagePainter$updateRequest$2$1 asyncImagePainter$updateRequest$2$1 = this.target;
            DefaultRequestOptions defaultRequestOptions = this.defaults;
            Bitmap.Config config = defaultRequestOptions.bitmapConfig;
            Precision precision = this.precision;
            if (precision == null) {
                precision = defaultRequestOptions.precision;
            }
            Precision precision2 = precision;
            NoneTransition$Factory noneTransition$Factory = defaultRequestOptions.transitionFactory;
            Headers.Builder builder = this.headers;
            Headers build = builder != null ? builder.build() : null;
            if (build == null) {
                build = Utils.EMPTY_HEADERS;
            } else {
                Bitmap.Config config2 = Utils.DEFAULT_BITMAP_CONFIG;
            }
            Headers headers = build;
            LinkedHashMap linkedHashMap = this.tags;
            Tags tags = linkedHashMap != null ? new Tags(Collections.toImmutableMap(linkedHashMap)) : null;
            Tags tags2 = tags == null ? Tags.EMPTY : tags;
            DefaultRequestOptions defaultRequestOptions2 = this.defaults;
            boolean z = defaultRequestOptions2.allowHardware;
            boolean z2 = defaultRequestOptions2.allowRgb565;
            CachePolicy cachePolicy = defaultRequestOptions2.memoryCachePolicy;
            CachePolicy cachePolicy2 = defaultRequestOptions2.diskCachePolicy;
            CachePolicy cachePolicy3 = defaultRequestOptions2.networkCachePolicy;
            CoroutineDispatcher coroutineDispatcher2 = defaultRequestOptions2.interceptorDispatcher;
            CoroutineDispatcher coroutineDispatcher3 = defaultRequestOptions2.fetcherDispatcher;
            CoroutineDispatcher coroutineDispatcher4 = defaultRequestOptions2.decoderDispatcher;
            CoroutineDispatcher coroutineDispatcher5 = defaultRequestOptions2.transformationDispatcher;
            Lifecycle lifecycle = this.resolvedLifecycle;
            Context context = this.context;
            if (lifecycle == null) {
                Object obj3 = context;
                coroutineDispatcher = coroutineDispatcher2;
                while (true) {
                    if (obj3 instanceof LifecycleOwner) {
                        lifecycle = ((LifecycleOwner) obj3).getLifecycle();
                        break;
                    }
                    if (!(obj3 instanceof ContextWrapper)) {
                        lifecycle = null;
                        break;
                    }
                    obj3 = ((ContextWrapper) obj3).getBaseContext();
                }
                if (lifecycle == null) {
                    lifecycle = GlobalLifecycle.INSTANCE;
                }
            } else {
                coroutineDispatcher = coroutineDispatcher2;
            }
            Lifecycle lifecycle2 = lifecycle;
            SizeResolver sizeResolver2 = this.sizeResolver;
            if (sizeResolver2 == null) {
                SizeResolver sizeResolver3 = this.resolvedSizeResolver;
                if (sizeResolver3 == null) {
                    sizeResolver3 = new DisplaySizeResolver(context);
                }
                sizeResolver = sizeResolver3;
            } else {
                sizeResolver = sizeResolver2;
            }
            Scale scale2 = this.scale;
            if (scale2 == null && (scale2 = this.resolvedScale) == null) {
                if ((sizeResolver2 instanceof ViewSizeResolver ? (ViewSizeResolver) sizeResolver2 : null) != null) {
                    throw null;
                }
                scale = Scale.FIT;
                parameters = null;
            } else {
                parameters = null;
                scale = scale2;
            }
            Parameters.Builder builder2 = this.parameters;
            if (builder2 != null) {
                parameters = new Parameters(Collections.toImmutableMap(builder2.entries));
            }
            if (parameters == null) {
                parameters = Parameters.EMPTY;
            }
            return new ImageRequest(this.context, obj2, asyncImagePainter$updateRequest$2$1, config, precision2, this.transformations, noneTransition$Factory, headers, tags2, this.allowConversionToBitmap, z, z2, this.premultipliedAlpha, cachePolicy, cachePolicy2, cachePolicy3, coroutineDispatcher, coroutineDispatcher3, coroutineDispatcher4, coroutineDispatcher5, lifecycle2, sizeResolver, scale, parameters, new DefinedRequestOptions(this.sizeResolver, this.scale, this.precision), this.defaults);
        }

        public Builder(ImageRequest imageRequest, Context context) {
            this.context = context;
            this.defaults = imageRequest.defaults;
            this.data = imageRequest.data;
            this.target = imageRequest.target;
            DefinedRequestOptions definedRequestOptions = imageRequest.defined;
            this.precision = definedRequestOptions.precision;
            this.transformations = imageRequest.transformations;
            this.headers = imageRequest.headers.newBuilder();
            this.tags = MapsKt__MapsKt.toMutableMap(imageRequest.tags.tags);
            this.allowConversionToBitmap = imageRequest.allowConversionToBitmap;
            this.premultipliedAlpha = imageRequest.premultipliedAlpha;
            this.parameters = new Parameters.Builder(imageRequest.parameters);
            this.sizeResolver = definedRequestOptions.sizeResolver;
            this.scale = definedRequestOptions.scale;
            if (imageRequest.context == context) {
                this.resolvedLifecycle = imageRequest.lifecycle;
                this.resolvedSizeResolver = imageRequest.sizeResolver;
                this.resolvedScale = imageRequest.scale;
            } else {
                this.resolvedLifecycle = null;
                this.resolvedSizeResolver = null;
                this.resolvedScale = null;
            }
        }
    }
}
