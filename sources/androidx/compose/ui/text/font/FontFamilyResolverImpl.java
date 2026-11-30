package androidx.compose.ui.text.font;

import androidx.collection.internal.Lock;
import androidx.compose.runtime.Latch$await$2$2;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.platform.DispatcherKt;
import androidx.loader.app.LoaderManagerImpl;
import coil.util.Lifecycles;
import kotlin.collections.AbstractMap$toString$1;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorJobImpl;
import kotlinx.coroutines.android.HandlerContext;
import okhttp3.internal.http2.Hpack;

/* loaded from: classes.dex */
public final class FontFamilyResolverImpl implements FontFamily.Resolver {
    public final FontListFontFamilyTypefaceAdapter fontListFontFamilyTypefaceAdapter;
    public final Lock platformFamilyTypefaceAdapter;
    public final Lock platformFontLoader;
    public final PlatformResolveInterceptor platformResolveInterceptor;
    public final LoaderManagerImpl typefaceRequestCache;

    public FontFamilyResolverImpl(Lock lock, AndroidFontResolveInterceptor androidFontResolveInterceptor) {
        LoaderManagerImpl loaderManagerImpl = FontFamilyResolverKt.GlobalTypefaceRequestCache;
        LoaderManagerImpl loaderManagerImpl2 = FontFamilyResolverKt.GlobalTypefaceRequestCache;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        FontListFontFamilyTypefaceAdapter fontListFontFamilyTypefaceAdapter = new FontListFontFamilyTypefaceAdapter();
        HandlerContext handlerContext = DispatcherKt.FontCacheManagementDispatcher;
        FontListFontFamilyTypefaceAdapter$special$$inlined$CoroutineExceptionHandler$1 fontListFontFamilyTypefaceAdapter$special$$inlined$CoroutineExceptionHandler$1 = FontListFontFamilyTypefaceAdapter.DropExceptionHandler;
        fontListFontFamilyTypefaceAdapter$special$$inlined$CoroutineExceptionHandler$1.getClass();
        JobKt.CoroutineScope(Lifecycles.plus(fontListFontFamilyTypefaceAdapter$special$$inlined$CoroutineExceptionHandler$1, handlerContext).plus(emptyCoroutineContext).plus(new SupervisorJobImpl(null)));
        Lock lock2 = new Lock(10, false);
        this.platformFontLoader = lock;
        this.platformResolveInterceptor = androidFontResolveInterceptor;
        this.typefaceRequestCache = loaderManagerImpl;
        this.fontListFontFamilyTypefaceAdapter = fontListFontFamilyTypefaceAdapter;
        this.platformFamilyTypefaceAdapter = lock2;
        new AbstractMap$toString$1(13, this);
    }

    public final TypefaceResult$Immutable resolve(TypefaceRequest typefaceRequest) {
        TypefaceResult$Immutable typefaceResult$Immutable;
        LoaderManagerImpl loaderManagerImpl = this.typefaceRequestCache;
        Latch$await$2$2 latch$await$2$2 = new Latch$await$2$2(this, 13, typefaceRequest);
        synchronized (((Lock) loaderManagerImpl.mLifecycleOwner)) {
            typefaceResult$Immutable = (TypefaceResult$Immutable) ((Hpack.Reader) loaderManagerImpl.mLoaderViewModel).get(typefaceRequest);
            if (typefaceResult$Immutable != null) {
                if (!typefaceResult$Immutable.cacheable) {
                }
            }
            try {
                typefaceResult$Immutable = (TypefaceResult$Immutable) latch$await$2$2.invoke(new Latch$await$2$2(loaderManagerImpl, 14, typefaceRequest));
                synchronized (((Lock) loaderManagerImpl.mLifecycleOwner)) {
                    if (((Hpack.Reader) loaderManagerImpl.mLoaderViewModel).get(typefaceRequest) == null && typefaceResult$Immutable.cacheable) {
                        ((Hpack.Reader) loaderManagerImpl.mLoaderViewModel).put(typefaceRequest, typefaceResult$Immutable);
                    }
                }
            } catch (Exception e) {
                throw new IllegalStateException("Could not load font", e);
            }
        }
        return typefaceResult$Immutable;
    }

    /* renamed from: resolve-DPcqOEQ, reason: not valid java name */
    public final TypefaceResult$Immutable m537resolveDPcqOEQ(FontFamily fontFamily, FontWeight fontWeight, int i, int i2) {
        PlatformResolveInterceptor platformResolveInterceptor = this.platformResolveInterceptor;
        platformResolveInterceptor.getClass();
        FontWeight interceptFontWeight = platformResolveInterceptor.interceptFontWeight(fontWeight);
        this.platformFontLoader.getClass();
        return resolve(new TypefaceRequest(fontFamily, interceptFontWeight, i, i2, null));
    }
}
