package coil.compose;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Trace;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.RememberObserver;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import coil.RealImageLoader;
import coil.request.DefaultRequestOptions;
import coil.request.ErrorResult;
import coil.request.ImageRequest;
import coil.request.ImageResult;
import coil.request.SuccessResult;
import coil.util.Lifecycles;
import coil.util.Requests;
import com.google.accompanist.drawablepainter.DrawablePainter;
import com.sonora.player.App$$ExternalSyntheticLambda0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorJobImpl;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* loaded from: classes.dex */
public final class AsyncImagePainter extends Painter implements RememberObserver {
    public static final App$$ExternalSyntheticLambda0 DefaultTransform = new App$$ExternalSyntheticLambda0(2);
    public Painter _painter;
    public State _state;
    public final ParcelableSnapshotMutableFloatState alpha$delegate;
    public final ParcelableSnapshotMutableState colorFilter$delegate;
    public ContentScale contentScale;
    public final StateFlowImpl drawSize = FlowKt.MutableStateFlow(new Size(0));
    public int filterQuality;
    public final ParcelableSnapshotMutableState imageLoader$delegate;
    public boolean isPreview;
    public Function1 onState;
    public final ParcelableSnapshotMutableState painter$delegate;
    public ContextScope rememberScope;
    public final ParcelableSnapshotMutableState request$delegate;
    public final ParcelableSnapshotMutableState state$delegate;
    public Function1 transform;

    public abstract class State {

        public final class Empty extends State {
            public static final Empty INSTANCE = new Empty();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof Empty);
            }

            @Override // coil.compose.AsyncImagePainter.State
            public final Painter getPainter() {
                return null;
            }

            public final int hashCode() {
                return -1515560141;
            }

            public final String toString() {
                return "Empty";
            }
        }

        public final class Error extends State {
            public final Painter painter;
            public final ErrorResult result;

            public Error(Painter painter, ErrorResult errorResult) {
                this.painter = painter;
                this.result = errorResult;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Error)) {
                    return false;
                }
                Error error = (Error) obj;
                return Intrinsics.areEqual(this.painter, error.painter) && Intrinsics.areEqual(this.result, error.result);
            }

            @Override // coil.compose.AsyncImagePainter.State
            public final Painter getPainter() {
                return this.painter;
            }

            public final int hashCode() {
                Painter painter = this.painter;
                return this.result.hashCode() + ((painter == null ? 0 : painter.hashCode()) * 31);
            }

            public final String toString() {
                return "Error(painter=" + this.painter + ", result=" + this.result + ')';
            }
        }

        public final class Loading extends State {
            public final Painter painter;

            public Loading(Painter painter) {
                this.painter = painter;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Loading) && Intrinsics.areEqual(this.painter, ((Loading) obj).painter);
            }

            @Override // coil.compose.AsyncImagePainter.State
            public final Painter getPainter() {
                return this.painter;
            }

            public final int hashCode() {
                Painter painter = this.painter;
                if (painter == null) {
                    return 0;
                }
                return painter.hashCode();
            }

            public final String toString() {
                return "Loading(painter=" + this.painter + ')';
            }
        }

        public final class Success extends State {
            public final Painter painter;
            public final SuccessResult result;

            public Success(Painter painter, SuccessResult successResult) {
                this.painter = painter;
                this.result = successResult;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Success)) {
                    return false;
                }
                Success success = (Success) obj;
                return Intrinsics.areEqual(this.painter, success.painter) && Intrinsics.areEqual(this.result, success.result);
            }

            @Override // coil.compose.AsyncImagePainter.State
            public final Painter getPainter() {
                return this.painter;
            }

            public final int hashCode() {
                return this.result.hashCode() + (this.painter.hashCode() * 31);
            }

            public final String toString() {
                return "Success(painter=" + this.painter + ", result=" + this.result + ')';
            }
        }

        public abstract Painter getPainter();
    }

    public AsyncImagePainter(ImageRequest imageRequest, RealImageLoader realImageLoader) {
        NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
        this.painter$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        this.alpha$delegate = AnchoredGroupPath.mutableFloatStateOf(1.0f);
        this.colorFilter$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        State.Empty empty = State.Empty.INSTANCE;
        this._state = empty;
        this.transform = DefaultTransform;
        this.contentScale = ContentScale.Companion.Fit;
        this.filterQuality = 1;
        this.state$delegate = AnchoredGroupPath.mutableStateOf(empty, neverEqualPolicy);
        this.request$delegate = AnchoredGroupPath.mutableStateOf(imageRequest, neverEqualPolicy);
        this.imageLoader$delegate = AnchoredGroupPath.mutableStateOf(realImageLoader, neverEqualPolicy);
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final boolean applyAlpha(float f) {
        this.alpha$delegate.setFloatValue(f);
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final boolean applyColorFilter(BlendModeColorFilter blendModeColorFilter) {
        this.colorFilter$delegate.setValue(blendModeColorFilter);
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    /* renamed from: getIntrinsicSize-NH-jbRc */
    public final long mo394getIntrinsicSizeNHjbRc() {
        Painter painter = (Painter) this.painter$delegate.getValue();
        if (painter != null) {
            return painter.mo394getIntrinsicSizeNHjbRc();
        }
        return 9205357640488583168L;
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void onAbandoned() {
        ContextScope contextScope = this.rememberScope;
        if (contextScope != null) {
            JobKt.cancel(contextScope, null);
        }
        this.rememberScope = null;
        Object obj = this._painter;
        RememberObserver rememberObserver = obj instanceof RememberObserver ? (RememberObserver) obj : null;
        if (rememberObserver != null) {
            rememberObserver.onAbandoned();
        }
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final void onDraw(LayoutNodeDrawScope layoutNodeDrawScope) {
        CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
        Size size = new Size(canvasDrawScope.mo391getSizeNHjbRc());
        StateFlowImpl stateFlowImpl = this.drawSize;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, size);
        Painter painter = (Painter) this.painter$delegate.getValue();
        if (painter != null) {
            painter.m395drawx_KDEd0(layoutNodeDrawScope, canvasDrawScope.mo391getSizeNHjbRc(), this.alpha$delegate.getFloatValue(), (BlendModeColorFilter) this.colorFilter$delegate.getValue());
        }
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void onForgotten() {
        ContextScope contextScope = this.rememberScope;
        if (contextScope != null) {
            JobKt.cancel(contextScope, null);
        }
        this.rememberScope = null;
        Object obj = this._painter;
        RememberObserver rememberObserver = obj instanceof RememberObserver ? (RememberObserver) obj : null;
        if (rememberObserver != null) {
            rememberObserver.onForgotten();
        }
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void onRemembered() {
        Trace.beginSection("AsyncImagePainter.onRemembered");
        try {
            if (this.rememberScope == null) {
                SupervisorJobImpl SupervisorJob$default = JobKt.SupervisorJob$default();
                DefaultScheduler defaultScheduler = Dispatchers.Default;
                ContextScope CoroutineScope = JobKt.CoroutineScope(Lifecycles.plus(SupervisorJob$default, MainDispatcherLoader.dispatcher.immediate));
                this.rememberScope = CoroutineScope;
                Object obj = this._painter;
                RememberObserver rememberObserver = obj instanceof RememberObserver ? (RememberObserver) obj : null;
                if (rememberObserver != null) {
                    rememberObserver.onRemembered();
                }
                if (this.isPreview) {
                    ImageRequest.Builder newBuilder$default = ImageRequest.newBuilder$default((ImageRequest) this.request$delegate.getValue());
                    newBuilder$default.defaults = ((RealImageLoader) this.imageLoader$delegate.getValue()).defaults;
                    newBuilder$default.resolvedScale = null;
                    Drawable drawable = newBuilder$default.build().defaults.placeholder;
                    DefaultRequestOptions defaultRequestOptions = Requests.DEFAULT_REQUEST_OPTIONS;
                    updateState(new State.Loading(drawable != null ? toPainter(drawable) : null));
                } else {
                    JobKt.launch$default(CoroutineScope, null, null, new AsyncImagePainter$onRemembered$1$1(this, null), 3);
                }
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final Painter toPainter(Drawable drawable) {
        return drawable instanceof BitmapDrawable ? MathKt.m714BitmapPainterQZhYCtY$default(new AndroidImageBitmap(((BitmapDrawable) drawable).getBitmap()), this.filterQuality) : new DrawablePainter(drawable.mutate());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateState(State state) {
        ImageResult imageResult;
        Function1 function1;
        RememberObserver rememberObserver;
        RememberObserver rememberObserver2;
        State state2 = this._state;
        State state3 = (State) this.transform.invoke(state);
        this._state = state3;
        this.state$delegate.setValue(state3);
        if (!(state3 instanceof State.Success)) {
            if (state3 instanceof State.Error) {
                imageResult = ((State.Error) state3).result;
            }
            Painter painter = state3.getPainter();
            this._painter = painter;
            this.painter$delegate.setValue(painter);
            if (this.rememberScope != null && state2.getPainter() != state3.getPainter()) {
                Object painter2 = state2.getPainter();
                rememberObserver = !(painter2 instanceof RememberObserver) ? (RememberObserver) painter2 : null;
                if (rememberObserver != null) {
                    rememberObserver.onForgotten();
                }
                Object painter3 = state3.getPainter();
                rememberObserver2 = painter3 instanceof RememberObserver ? (RememberObserver) painter3 : null;
                if (rememberObserver2 != null) {
                    rememberObserver2.onRemembered();
                }
            }
            function1 = this.onState;
            if (function1 == null) {
                function1.invoke(state3);
                return;
            }
            return;
        }
        imageResult = ((State.Success) state3).result;
        imageResult.getRequest().transitionFactory.getClass();
        Painter painter4 = state3.getPainter();
        this._painter = painter4;
        this.painter$delegate.setValue(painter4);
        if (this.rememberScope != null) {
            Object painter22 = state2.getPainter();
            if (!(painter22 instanceof RememberObserver)) {
            }
            if (rememberObserver != null) {
            }
            Object painter32 = state3.getPainter();
            if (painter32 instanceof RememberObserver) {
            }
            if (rememberObserver2 != null) {
            }
        }
        function1 = this.onState;
        if (function1 == null) {
        }
    }
}
