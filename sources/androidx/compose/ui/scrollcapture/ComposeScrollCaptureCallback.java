package androidx.compose.ui.scrollcapture;

import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import android.view.Surface;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.internal.HandwritingGestureApi34$$ExternalSyntheticLambda31;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.unit.IntRect;
import androidx.media3.common.util.Util$$ExternalSyntheticApiModelOutline0;
import coil.util.Collections;
import java.util.function.Consumer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.AbstractMap$toString$1;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class ComposeScrollCaptureCallback implements ScrollCaptureCallback {
    public final ContextScope coroutineScope;
    public final ScrollCapture listener;
    public final SemanticsNode node;
    public final RelativeScroller scrollTracker;
    public final IntRect viewportBoundsInWindow;

    public ComposeScrollCaptureCallback(SemanticsNode semanticsNode, IntRect intRect, ContextScope contextScope, ScrollCapture scrollCapture) {
        this.node = semanticsNode;
        this.viewportBoundsInWindow = intRect;
        this.listener = scrollCapture;
        this.coroutineScope = new ContextScope(contextScope.coroutineContext.plus(DisableAnimationMotionDurationScale.INSTANCE));
        this.scrollTracker = new RelativeScroller(intRect.getHeight(), new ComposeScrollCaptureCallback$scrollTracker$1(this, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$onScrollCaptureImageRequest(ComposeScrollCaptureCallback composeScrollCaptureCallback, ScrollCaptureSession scrollCaptureSession, IntRect intRect, ContinuationImpl continuationImpl) {
        ComposeScrollCaptureCallback$onScrollCaptureImageRequest$2 composeScrollCaptureCallback$onScrollCaptureImageRequest$2;
        CoroutineSingletons coroutineSingletons;
        int i;
        int i2;
        int i3;
        ScrollCapture$onScrollCaptureSearch$2 scrollCapture$onScrollCaptureSearch$2;
        CoroutineContext coroutineContext;
        ComposeScrollCaptureCallback composeScrollCaptureCallback2;
        ScrollCaptureSession scrollCaptureSession2;
        int i4;
        int i5;
        int coerceIn;
        int coerceIn2;
        Surface surface;
        Surface surface2;
        Surface surface3;
        composeScrollCaptureCallback.getClass();
        if (continuationImpl instanceof ComposeScrollCaptureCallback$onScrollCaptureImageRequest$2) {
            composeScrollCaptureCallback$onScrollCaptureImageRequest$2 = (ComposeScrollCaptureCallback$onScrollCaptureImageRequest$2) continuationImpl;
            int i6 = composeScrollCaptureCallback$onScrollCaptureImageRequest$2.label;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                composeScrollCaptureCallback$onScrollCaptureImageRequest$2.label = i6 - Integer.MIN_VALUE;
                Object obj = composeScrollCaptureCallback$onScrollCaptureImageRequest$2.result;
                coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = composeScrollCaptureCallback$onScrollCaptureImageRequest$2.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    i2 = intRect.top;
                    RelativeScroller relativeScroller = composeScrollCaptureCallback.scrollTracker;
                    composeScrollCaptureCallback$onScrollCaptureImageRequest$2.L$0 = composeScrollCaptureCallback;
                    composeScrollCaptureCallback$onScrollCaptureImageRequest$2.L$1 = scrollCaptureSession;
                    composeScrollCaptureCallback$onScrollCaptureImageRequest$2.L$2 = intRect;
                    composeScrollCaptureCallback$onScrollCaptureImageRequest$2.I$0 = i2;
                    i3 = intRect.bottom;
                    composeScrollCaptureCallback$onScrollCaptureImageRequest$2.I$1 = i3;
                    composeScrollCaptureCallback$onScrollCaptureImageRequest$2.label = 1;
                    if (i2 > i3) {
                        relativeScroller.getClass();
                        throw new IllegalArgumentException(("Expected min=" + i2 + " ≤ max=" + i3).toString());
                    }
                    int i7 = i3 - i2;
                    int i8 = relativeScroller.viewportSize;
                    if (i7 > i8) {
                        throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m(i7, i8, "Expected range (", ") to be ≤ viewportSize=").toString());
                    }
                    float f = i2;
                    float f2 = relativeScroller.scrollAmount;
                    Object obj2 = Unit.INSTANCE;
                    if (f < f2 || i3 > i8 + f2) {
                        Object scrollBy = relativeScroller.scrollBy((f < f2 ? i2 : i3 - i8) - f2, composeScrollCaptureCallback$onScrollCaptureImageRequest$2);
                        if (scrollBy != coroutineSingletons) {
                            scrollBy = obj2;
                        }
                        if (scrollBy == coroutineSingletons) {
                            obj2 = scrollBy;
                        }
                    }
                    if (obj2 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i5 = composeScrollCaptureCallback$onScrollCaptureImageRequest$2.I$1;
                        i4 = composeScrollCaptureCallback$onScrollCaptureImageRequest$2.I$0;
                        intRect = composeScrollCaptureCallback$onScrollCaptureImageRequest$2.L$2;
                        scrollCaptureSession2 = Util$$ExternalSyntheticApiModelOutline0.m(composeScrollCaptureCallback$onScrollCaptureImageRequest$2.L$1);
                        composeScrollCaptureCallback2 = composeScrollCaptureCallback$onScrollCaptureImageRequest$2.L$0;
                        ResultKt.throwOnFailure(obj);
                        RelativeScroller relativeScroller2 = composeScrollCaptureCallback2.scrollTracker;
                        coerceIn = Collections.coerceIn(i4 - MathKt.roundToInt(relativeScroller2.scrollAmount), 0, relativeScroller2.viewportSize);
                        RelativeScroller relativeScroller3 = composeScrollCaptureCallback2.scrollTracker;
                        coerceIn2 = Collections.coerceIn(i5 - MathKt.roundToInt(relativeScroller3.scrollAmount), 0, relativeScroller3.viewportSize);
                        int i9 = intRect.left;
                        if (coerceIn != coerceIn2) {
                            return IntRect.Zero;
                        }
                        NodeCoordinator findCoordinatorToGetBounds$ui_release = composeScrollCaptureCallback2.node.findCoordinatorToGetBounds$ui_release();
                        if (findCoordinatorToGetBounds$ui_release == null) {
                            throw new IllegalStateException("Could not find coordinator for semantics node.");
                        }
                        surface = scrollCaptureSession2.getSurface();
                        Canvas lockHardwareCanvas = surface.lockHardwareCanvas();
                        try {
                            lockHardwareCanvas.drawColor(0, BlendMode.CLEAR);
                            Canvas canvas = AndroidCanvas_androidKt.EmptyCanvas;
                            AndroidCanvas androidCanvas = new AndroidCanvas();
                            androidCanvas.internalCanvas = lockHardwareCanvas;
                            androidCanvas.translate(-i9, -coerceIn);
                            findCoordinatorToGetBounds$ui_release.draw(androidCanvas, null);
                            surface3 = scrollCaptureSession2.getSurface();
                            surface3.unlockCanvasAndPost(lockHardwareCanvas);
                            int roundToInt = MathKt.roundToInt(composeScrollCaptureCallback2.scrollTracker.scrollAmount);
                            return new IntRect(i9, coerceIn + roundToInt, intRect.right, coerceIn2 + roundToInt);
                        } catch (Throwable th) {
                            surface2 = scrollCaptureSession2.getSurface();
                            surface2.unlockCanvasAndPost(lockHardwareCanvas);
                            throw th;
                        }
                    }
                    int i10 = composeScrollCaptureCallback$onScrollCaptureImageRequest$2.I$1;
                    int i11 = composeScrollCaptureCallback$onScrollCaptureImageRequest$2.I$0;
                    intRect = composeScrollCaptureCallback$onScrollCaptureImageRequest$2.L$2;
                    ScrollCaptureSession m = Util$$ExternalSyntheticApiModelOutline0.m(composeScrollCaptureCallback$onScrollCaptureImageRequest$2.L$1);
                    ComposeScrollCaptureCallback composeScrollCaptureCallback3 = composeScrollCaptureCallback$onScrollCaptureImageRequest$2.L$0;
                    ResultKt.throwOnFailure(obj);
                    i3 = i10;
                    i2 = i11;
                    scrollCaptureSession = m;
                    composeScrollCaptureCallback = composeScrollCaptureCallback3;
                }
                scrollCapture$onScrollCaptureSearch$2 = ScrollCapture$onScrollCaptureSearch$2.INSTANCE$1;
                composeScrollCaptureCallback$onScrollCaptureImageRequest$2.L$0 = composeScrollCaptureCallback;
                composeScrollCaptureCallback$onScrollCaptureImageRequest$2.L$1 = scrollCaptureSession;
                composeScrollCaptureCallback$onScrollCaptureImageRequest$2.L$2 = intRect;
                composeScrollCaptureCallback$onScrollCaptureImageRequest$2.I$0 = i2;
                composeScrollCaptureCallback$onScrollCaptureImageRequest$2.I$1 = i3;
                composeScrollCaptureCallback$onScrollCaptureImageRequest$2.label = 2;
                coroutineContext = composeScrollCaptureCallback$onScrollCaptureImageRequest$2._context;
                Intrinsics.checkNotNull(coroutineContext);
                if (AnchoredGroupPath.getMonotonicFrameClock(coroutineContext).withFrameNanos(scrollCapture$onScrollCaptureSearch$2, composeScrollCaptureCallback$onScrollCaptureImageRequest$2) != coroutineSingletons) {
                    return coroutineSingletons;
                }
                composeScrollCaptureCallback2 = composeScrollCaptureCallback;
                scrollCaptureSession2 = scrollCaptureSession;
                i4 = i2;
                i5 = i3;
                RelativeScroller relativeScroller22 = composeScrollCaptureCallback2.scrollTracker;
                coerceIn = Collections.coerceIn(i4 - MathKt.roundToInt(relativeScroller22.scrollAmount), 0, relativeScroller22.viewportSize);
                RelativeScroller relativeScroller32 = composeScrollCaptureCallback2.scrollTracker;
                coerceIn2 = Collections.coerceIn(i5 - MathKt.roundToInt(relativeScroller32.scrollAmount), 0, relativeScroller32.viewportSize);
                int i92 = intRect.left;
                if (coerceIn != coerceIn2) {
                }
            }
        }
        composeScrollCaptureCallback$onScrollCaptureImageRequest$2 = new ComposeScrollCaptureCallback$onScrollCaptureImageRequest$2(composeScrollCaptureCallback, continuationImpl);
        Object obj3 = composeScrollCaptureCallback$onScrollCaptureImageRequest$2.result;
        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = composeScrollCaptureCallback$onScrollCaptureImageRequest$2.label;
        if (i != 0) {
        }
        scrollCapture$onScrollCaptureSearch$2 = ScrollCapture$onScrollCaptureSearch$2.INSTANCE$1;
        composeScrollCaptureCallback$onScrollCaptureImageRequest$2.L$0 = composeScrollCaptureCallback;
        composeScrollCaptureCallback$onScrollCaptureImageRequest$2.L$1 = scrollCaptureSession;
        composeScrollCaptureCallback$onScrollCaptureImageRequest$2.L$2 = intRect;
        composeScrollCaptureCallback$onScrollCaptureImageRequest$2.I$0 = i2;
        composeScrollCaptureCallback$onScrollCaptureImageRequest$2.I$1 = i3;
        composeScrollCaptureCallback$onScrollCaptureImageRequest$2.label = 2;
        coroutineContext = composeScrollCaptureCallback$onScrollCaptureImageRequest$2._context;
        Intrinsics.checkNotNull(coroutineContext);
        if (AnchoredGroupPath.getMonotonicFrameClock(coroutineContext).withFrameNanos(scrollCapture$onScrollCaptureSearch$2, composeScrollCaptureCallback$onScrollCaptureImageRequest$2) != coroutineSingletons) {
        }
    }

    public final void onScrollCaptureEnd(Runnable runnable) {
        JobKt.launch$default(this.coroutineScope, NonCancellable.INSTANCE, null, new ComposeScrollCaptureCallback$onScrollCaptureEnd$1(this, runnable, null), 2);
    }

    public final void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer consumer) {
        StandaloneCoroutine launch$default = JobKt.launch$default(this.coroutineScope, null, null, new ComposeScrollCaptureCallback$onScrollCaptureImageRequest$1(this, scrollCaptureSession, rect, consumer, null), 3);
        launch$default.invokeOnCompletion(new AbstractMap$toString$1(10, cancellationSignal));
        cancellationSignal.setOnCancelListener(new HandwritingGestureApi34$$ExternalSyntheticLambda31(1, launch$default));
    }

    public final void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer consumer) {
        consumer.accept(ColorKt.toAndroidRect(this.viewportBoundsInWindow));
    }

    public final void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.scrollTracker.scrollAmount = 0.0f;
        ScrollCapture scrollCapture = this.listener;
        scrollCapture.scrollCaptureInProgress$delegate.setValue(Boolean.TRUE);
        runnable.run();
    }
}
