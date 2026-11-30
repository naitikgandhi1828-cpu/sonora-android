package androidx.compose.ui.platform;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.MonotonicFrameClock;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.Recomposer;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.MotionDurationScale;
import androidx.compose.ui.node.NodeCoordinator$drawBlock$1;
import androidx.compose.ui.node.Owner;
import androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat;
import androidx.compose.ui.text.TextRangeKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.media3.extractor.ts.TsUtil;
import coil.disk.DiskLruCache;
import com.sonora.player.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.SynchronizedLazyImpl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.android.HandlerDispatcherKt;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public abstract class AbstractComposeView extends ViewGroup {
    public WeakReference cachedViewTreeCompositionContext;
    public WrappedComposition composition;
    public boolean creatingComposition;
    public NodeCoordinator$drawBlock$1.AnonymousClass1 disposeViewCompositionStrategy;
    public boolean isTransitionGroupSet;
    public CompositionContext parentContext;
    public IBinder previousAttachedWindowToken;
    public boolean showLayoutBounds;

    public /* synthetic */ AbstractComposeView(Context context) {
        this(context, null, 0);
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    private final void setParentContext(CompositionContext compositionContext) {
        if (this.parentContext != compositionContext) {
            this.parentContext = compositionContext;
            if (compositionContext != null) {
                this.cachedViewTreeCompositionContext = null;
            }
            WrappedComposition wrappedComposition = this.composition;
            if (wrappedComposition != null) {
                wrappedComposition.dispose();
                this.composition = null;
                if (isAttachedToWindow()) {
                    ensureCompositionCreated();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.previousAttachedWindowToken != iBinder) {
            this.previousAttachedWindowToken = iBinder;
            this.cachedViewTreeCompositionContext = null;
        }
    }

    public abstract void Content(int i, ComposerImpl composerImpl);

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        checkAddView();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams) {
        checkAddView();
        return super.addViewInLayout(view, i, layoutParams);
    }

    public final void checkAddView() {
        if (this.creatingComposition) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    public final void createComposition() {
        if (this.parentContext == null && !isAttachedToWindow()) {
            throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.");
        }
        ensureCompositionCreated();
    }

    public final void disposeComposition() {
        WrappedComposition wrappedComposition = this.composition;
        if (wrappedComposition != null) {
            wrappedComposition.dispose();
        }
        this.composition = null;
        requestLayout();
    }

    public final void ensureCompositionCreated() {
        if (this.composition == null) {
            try {
                this.creatingComposition = true;
                this.composition = Wrapper_androidKt.setContent(this, resolveParentCompositionContext(), new ComposableLambdaImpl(-656146368, new NodeCoordinator$drawBlock$1(18, this), true));
            } finally {
                this.creatingComposition = false;
            }
        }
    }

    public final boolean getHasComposition() {
        return this.composition != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.showLayoutBounds;
    }

    public void internalOnLayout$ui_release(boolean z, int i, int i2, int i3, int i4) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i3 - i) - getPaddingRight(), (i4 - i2) - getPaddingBottom());
        }
    }

    public void internalOnMeasure$ui_release(int i, int i2) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i, i2);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i2) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i2)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.isTransitionGroupSet || super.isTransitionGroup();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setPreviousAttachedWindowToken(getWindowToken());
        if (getShouldCreateCompositionOnAttachedToWindow()) {
            ensureCompositionCreated();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        internalOnLayout$ui_release(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ensureCompositionCreated();
        internalOnMeasure$ui_release(i, i2);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        childAt.setLayoutDirection(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x006e, code lost:
    
        if (r3 > 0) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
    /* JADX WARN: Type inference failed for: r1v0, types: [androidx.compose.runtime.CompositionContext] */
    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.compose.runtime.CompositionContext] */
    /* JADX WARN: Type inference failed for: r1v15, types: [androidx.compose.runtime.Recomposer] */
    /* JADX WARN: Type inference failed for: r1v2, types: [androidx.compose.runtime.CompositionContext] */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.compose.ui.platform.AndroidUiFrameClock] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CompositionContext resolveParentCompositionContext() {
        CoroutineContext coroutineContext;
        final ?? r5;
        CompositionContext compositionContext;
        int i = 2;
        Recomposer recomposer = this.parentContext;
        if (recomposer == 0) {
            recomposer = WindowRecomposer_androidKt.getCompositionContext(this);
            if (recomposer == 0) {
                ViewParent parent = getParent();
                recomposer = recomposer;
                while (recomposer == 0 && (parent instanceof View)) {
                    CompositionContext compositionContext2 = WindowRecomposer_androidKt.getCompositionContext((View) parent);
                    parent = parent.getParent();
                    recomposer = compositionContext2;
                }
            }
            if (recomposer != 0) {
                Object obj = (!(recomposer instanceof Recomposer) || ((Recomposer.State) recomposer._state.getValue()).compareTo(Recomposer.State.ShuttingDown) > 0) ? recomposer : null;
                if (obj != null) {
                    this.cachedViewTreeCompositionContext = new WeakReference(obj);
                }
            } else {
                recomposer = 0;
            }
            if (recomposer == 0) {
                WeakReference weakReference = this.cachedViewTreeCompositionContext;
                if (weakReference != null && (compositionContext = (CompositionContext) weakReference.get()) != null) {
                    boolean z = compositionContext instanceof Recomposer;
                    recomposer = compositionContext;
                    if (z) {
                        int compareTo = ((Recomposer.State) ((Recomposer) compositionContext)._state.getValue()).compareTo(Recomposer.State.ShuttingDown);
                        recomposer = compositionContext;
                    }
                    if (recomposer == 0) {
                        if (!isAttachedToWindow()) {
                            TsUtil.throwIllegalStateException("Cannot locate windowRecomposer; View " + this + " is not attached to a window");
                            throw null;
                        }
                        Object parent2 = getParent();
                        final View view = this;
                        while (parent2 instanceof View) {
                            View view2 = (View) parent2;
                            if (view2.getId() == 16908290) {
                                break;
                            }
                            view = view2;
                            parent2 = view2.getParent();
                        }
                        CompositionContext compositionContext3 = WindowRecomposer_androidKt.getCompositionContext(view);
                        if (compositionContext3 == null) {
                            ((WindowRecomposerFactory$Companion$$ExternalSyntheticLambda0) WindowRecomposerPolicy.factory.get()).getClass();
                            EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
                            SynchronizedLazyImpl synchronizedLazyImpl = AndroidUiDispatcher.Main$delegate;
                            if (Looper.myLooper() == Looper.getMainLooper()) {
                                coroutineContext = (CoroutineContext) AndroidUiDispatcher.Main$delegate.getValue();
                            } else {
                                coroutineContext = (CoroutineContext) AndroidUiDispatcher.currentThread.get();
                                if (coroutineContext == null) {
                                    throw new IllegalStateException("no AndroidUiDispatcher for this thread");
                                }
                            }
                            CoroutineContext plus = coroutineContext.plus(emptyCoroutineContext);
                            MonotonicFrameClock monotonicFrameClock = (MonotonicFrameClock) plus.get(NeverEqualPolicy.$$INSTANCE);
                            if (monotonicFrameClock != null) {
                                AndroidUiFrameClock androidUiFrameClock = new AndroidUiFrameClock(monotonicFrameClock);
                                DiskLruCache.Editor editor = (DiskLruCache.Editor) androidUiFrameClock.dispatcher;
                                synchronized (editor.entry) {
                                    editor.closed = false;
                                    r5 = androidUiFrameClock;
                                }
                            } else {
                                r5 = 0;
                            }
                            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                            CoroutineContext coroutineContext2 = (MotionDurationScale) plus.get(Alignment.Companion.$$INSTANCE);
                            if (coroutineContext2 == null) {
                                coroutineContext2 = new MotionDurationScaleImpl();
                                ref$ObjectRef.element = coroutineContext2;
                            }
                            if (r5 != 0) {
                                emptyCoroutineContext = r5;
                            }
                            CoroutineContext plus2 = plus.plus(emptyCoroutineContext).plus(coroutineContext2);
                            final Recomposer recomposer2 = new Recomposer(plus2);
                            synchronized (recomposer2.stateLock) {
                                recomposer2.frameClockPaused = true;
                            }
                            final ContextScope CoroutineScope = JobKt.CoroutineScope(plus2);
                            LifecycleOwner lifecycleOwner = Lifecycle.get(view);
                            Lifecycle lifecycle = lifecycleOwner != null ? lifecycleOwner.getLifecycle() : null;
                            if (lifecycle == null) {
                                TsUtil.throwIllegalStateExceptionForNullCheck("ViewTreeLifecycleOwner not found from " + view);
                                throw null;
                            }
                            view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$1
                                @Override // android.view.View.OnAttachStateChangeListener
                                public final void onViewAttachedToWindow(View view3) {
                                }

                                @Override // android.view.View.OnAttachStateChangeListener
                                public final void onViewDetachedFromWindow(View view3) {
                                    view.removeOnAttachStateChangeListener(this);
                                    recomposer2.cancel();
                                }
                            });
                            final View view3 = view;
                            lifecycle.addObserver(new LifecycleEventObserver() { // from class: androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2

                                public abstract /* synthetic */ class WhenMappings {
                                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                                    static {
                                        int[] iArr = new int[Lifecycle.Event.values().length];
                                        try {
                                            iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
                                        } catch (NoSuchFieldError unused) {
                                        }
                                        try {
                                            iArr[Lifecycle.Event.ON_START.ordinal()] = 2;
                                        } catch (NoSuchFieldError unused2) {
                                        }
                                        try {
                                            iArr[Lifecycle.Event.ON_STOP.ordinal()] = 3;
                                        } catch (NoSuchFieldError unused3) {
                                        }
                                        try {
                                            iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 4;
                                        } catch (NoSuchFieldError unused4) {
                                        }
                                        try {
                                            iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 5;
                                        } catch (NoSuchFieldError unused5) {
                                        }
                                        try {
                                            iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 6;
                                        } catch (NoSuchFieldError unused6) {
                                        }
                                        try {
                                            iArr[Lifecycle.Event.ON_ANY.ordinal()] = 7;
                                        } catch (NoSuchFieldError unused7) {
                                        }
                                        $EnumSwitchMapping$0 = iArr;
                                    }
                                }

                                @Override // androidx.lifecycle.LifecycleEventObserver
                                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                                    boolean z2;
                                    int i2 = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
                                    CancellableContinuation cancellableContinuation = null;
                                    if (i2 == 1) {
                                        JobKt.launch$default(ContextScope.this, null, CoroutineStart.UNDISPATCHED, new WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1(ref$ObjectRef, recomposer2, lifecycleOwner2, this, view3, null), 1);
                                        return;
                                    }
                                    if (i2 != 2) {
                                        if (i2 != 3) {
                                            if (i2 != 4) {
                                                return;
                                            }
                                            recomposer2.cancel();
                                            return;
                                        } else {
                                            Recomposer recomposer3 = recomposer2;
                                            synchronized (recomposer3.stateLock) {
                                                recomposer3.frameClockPaused = true;
                                            }
                                            return;
                                        }
                                    }
                                    AndroidUiFrameClock androidUiFrameClock2 = r5;
                                    if (androidUiFrameClock2 != null) {
                                        DiskLruCache.Editor editor2 = (DiskLruCache.Editor) androidUiFrameClock2.dispatcher;
                                        synchronized (editor2.entry) {
                                            try {
                                                synchronized (editor2.entry) {
                                                    z2 = editor2.closed;
                                                }
                                                if (!z2) {
                                                    ArrayList arrayList = (ArrayList) editor2.written;
                                                    editor2.written = (ArrayList) editor2.this$0;
                                                    editor2.this$0 = arrayList;
                                                    editor2.closed = true;
                                                    int size = arrayList.size();
                                                    for (int i3 = 0; i3 < size; i3++) {
                                                        ((Continuation) arrayList.get(i3)).resumeWith(Unit.INSTANCE);
                                                    }
                                                    arrayList.clear();
                                                }
                                            } catch (Throwable th) {
                                                throw th;
                                            }
                                        }
                                    }
                                    Recomposer recomposer4 = recomposer2;
                                    synchronized (recomposer4.stateLock) {
                                        if (recomposer4.frameClockPaused) {
                                            recomposer4.frameClockPaused = false;
                                            cancellableContinuation = recomposer4.deriveStateLocked();
                                        }
                                    }
                                    if (cancellableContinuation != null) {
                                        ((CancellableContinuationImpl) cancellableContinuation).resumeWith(Unit.INSTANCE);
                                    }
                                }
                            });
                            view.setTag(R.id.androidx_compose_ui_view_composition_context, recomposer2);
                            GlobalScope globalScope = GlobalScope.INSTANCE;
                            Handler handler = view.getHandler();
                            int i2 = HandlerDispatcherKt.$r8$clinit;
                            view.addOnAttachStateChangeListener(new AndroidComposeViewAccessibilityDelegateCompat.AnonymousClass1(i, JobKt.launch$default(globalScope, new HandlerContext(handler, "windowRecomposer cleanup", false).immediate, null, new WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1(recomposer2, view, null), 2)));
                            recomposer = recomposer2;
                        } else {
                            if (!(compositionContext3 instanceof Recomposer)) {
                                throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer");
                            }
                            recomposer = (Recomposer) compositionContext3;
                        }
                        Object obj2 = ((Recomposer.State) recomposer._state.getValue()).compareTo(Recomposer.State.ShuttingDown) > 0 ? recomposer : null;
                        if (obj2 != null) {
                            this.cachedViewTreeCompositionContext = new WeakReference(obj2);
                        }
                    }
                }
                recomposer = 0;
                if (recomposer == 0) {
                }
            }
        }
        return recomposer;
    }

    public final void setParentCompositionContext(CompositionContext compositionContext) {
        setParentContext(compositionContext);
    }

    public final void setShowLayoutBounds(boolean z) {
        this.showLayoutBounds = z;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((AndroidComposeView) ((Owner) childAt)).setShowLayoutBounds(z);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z) {
        super.setTransitionGroup(z);
        this.isTransitionGroupSet = true;
    }

    public final void setViewCompositionStrategy(ViewCompositionStrategy viewCompositionStrategy) {
        NodeCoordinator$drawBlock$1.AnonymousClass1 anonymousClass1 = this.disposeViewCompositionStrategy;
        if (anonymousClass1 != null) {
            anonymousClass1.invoke();
        }
        ((InvertMatrixKt) viewCompositionStrategy).getClass();
        AndroidComposeViewAccessibilityDelegateCompat.AnonymousClass1 anonymousClass12 = new AndroidComposeViewAccessibilityDelegateCompat.AnonymousClass1(1, this);
        addOnAttachStateChangeListener(anonymousClass12);
        ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0 viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0 = new ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0(0);
        TextRangeKt.getPoolingContainerListenerHolder(this).listeners.add(viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0);
        this.disposeViewCompositionStrategy = new NodeCoordinator$drawBlock$1.AnonymousClass1(this, anonymousClass12, viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0, 9);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public AbstractComposeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setClipChildren(false);
        setClipToPadding(false);
        AndroidComposeViewAccessibilityDelegateCompat.AnonymousClass1 anonymousClass1 = new AndroidComposeViewAccessibilityDelegateCompat.AnonymousClass1(1, this);
        addOnAttachStateChangeListener(anonymousClass1);
        ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0 viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0 = new ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0(0);
        TextRangeKt.getPoolingContainerListenerHolder(this).listeners.add(viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0);
        this.disposeViewCompositionStrategy = new NodeCoordinator$drawBlock$1.AnonymousClass1(this, anonymousClass1, viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0, 9);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        checkAddView();
        super.addView(view, i);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        checkAddView();
        return super.addViewInLayout(view, i, layoutParams, z);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        checkAddView();
        super.addView(view, i, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        checkAddView();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        checkAddView();
        super.addView(view, i, layoutParams);
    }
}
