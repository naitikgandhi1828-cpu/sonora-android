package androidx.compose.ui.platform;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Point;
import android.os.Build;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.activity.ComponentDialog$$ExternalSyntheticLambda1;
import androidx.activity.OnBackPressedDispatcher$addCallback$1;
import androidx.collection.MutableLongObjectMap;
import androidx.collection.MutableScatterSet;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.Recomposer$performRecompose$1$1;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.snapshots.GlobalSnapshot;
import androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda0;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.snapshots.SnapshotKt$emptyLambda$1;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.SessionMutex$Session;
import androidx.compose.ui.SessionMutex$withSessionCancellingPrevious$2;
import androidx.compose.ui.autofill.AndroidAutofill;
import androidx.compose.ui.autofill.Autofill;
import androidx.compose.ui.autofill.AutofillApi23Helper;
import androidx.compose.ui.autofill.AutofillApi26Helper;
import androidx.compose.ui.autofill.AutofillCallback;
import androidx.compose.ui.autofill.AutofillTree;
import androidx.compose.ui.contentcapture.AndroidContentCaptureManager;
import androidx.compose.ui.draganddrop.DragAndDropManager;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusOwner;
import androidx.compose.ui.focus.FocusOwner$dispatchKeyEvent$1;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.focus.FocusOwnerImpl$takeFocus$1;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.focus.FocusTraversalKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.graphics.AndroidGraphicsContext;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.PlatformHapticFeedback;
import androidx.compose.ui.input.InputMode;
import androidx.compose.ui.input.InputModeManager;
import androidx.compose.ui.input.InputModeManagerImpl;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.pointer.MotionEventAdapter;
import androidx.compose.ui.input.pointer.PointerIconService;
import androidx.compose.ui.input.pointer.PointerInputEventData;
import androidx.compose.ui.input.pointer.PointerKeyboardModifiers;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.input.rotary.RotaryInputModifierKt;
import androidx.compose.ui.input.rotary.RotaryInputNode;
import androidx.compose.ui.layout.OuterPlacementScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.PlaceableKt;
import androidx.compose.ui.layout.RootMeasurePolicy;
import androidx.compose.ui.modifier.ModifierLocalManager;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.HitTestResult;
import androidx.compose.ui.node.InnerNodeCoordinator;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.node.LookaheadAlignmentLines;
import androidx.compose.ui.node.MeasureAndLayoutDelegate;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.NodeCoordinator$drawBlock$1;
import androidx.compose.ui.node.OwnedLayer;
import androidx.compose.ui.node.Owner;
import androidx.compose.ui.node.OwnerSnapshotObserver;
import androidx.compose.ui.node.PointerInputModifierNode;
import androidx.compose.ui.node.RootForTest;
import androidx.compose.ui.node.Snake;
import androidx.compose.ui.node.TailModifierNode;
import androidx.compose.ui.scrollcapture.ScrollCapture;
import androidx.compose.ui.semantics.EmptySemanticsElement;
import androidx.compose.ui.semantics.EmptySemanticsModifier;
import androidx.compose.ui.semantics.SemanticsOwner;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.font.Font$ResourceLoader;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.KeyboardCapitalization;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.NullableInputConnectionWrapperApi25;
import androidx.compose.ui.text.input.NullableInputConnectionWrapperApi34;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputService;
import androidx.compose.ui.text.input.TextInputServiceAndroid;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import androidx.compose.ui.unit.DensityWithConverter;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.compose.ui.window.PopupLayout;
import androidx.core.view.ViewCompat;
import androidx.emoji2.text.EmojiCompat;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData$1;
import androidx.lifecycle.ViewModelProvider;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.extractor.ts.TsUtil;
import androidx.savedstate.SavedStateRegistryOwner;
import coil.ImageLoader$Builder;
import coil.network.HttpException;
import com.google.android.gms.tasks.zzr;
import com.google.android.gms.tasks.zzw;
import com.sonora.player.ui.dsp.DSPHomeViewKt$GainCard$1$2$1;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import kotlin.Deprecated;
import kotlin.NotImplementedError;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.AbstractMap$toString$1;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.coroutines.JobKt;
import okhttp3.Handshake$peerCertificates$2;

/* loaded from: classes.dex */
public final class AndroidComposeView extends ViewGroup implements Owner, RootForTest, DefaultLifecycleObserver {
    public static Method getBooleanMethod;
    public static Class systemPropertiesClass;
    public AndroidViewsHandler _androidViewsHandler;
    public final AndroidAutofill _autofill;
    public final InputModeManagerImpl _inputModeManager;
    public final ParcelableSnapshotMutableState _viewTreeOwners$delegate;
    public final WindowInfoImpl _windowInfo;
    public final AndroidAccessibilityManager accessibilityManager;
    public final AutofillTree autofillTree;
    public final ViewModelProvider canvasHolder;
    public final AndroidClipboardManager clipboardManager;
    public final AndroidComposeViewAccessibilityDelegateCompat composeAccessibilityDelegate;
    public Function1 configurationChangeObserver;
    public AndroidContentCaptureManager contentCaptureManager;
    public CoroutineContext coroutineContext;
    public int currentFontWeightAdjustment;
    public final ParcelableSnapshotMutableState density$delegate;
    public final ArrayList dirtyLayers;
    public final DragAndDropModifierOnDragListener dragAndDropManager;
    public final MutableVector endApplyChangesListeners;
    public final FocusOwnerImpl focusOwner;
    public final ParcelableSnapshotMutableState fontFamilyResolver$delegate;
    public final AndroidFontResourceLoader fontLoader;
    public boolean forceUseMatrixCache;
    public final AndroidComposeView$$ExternalSyntheticLambda1 globalLayoutListener;
    public long globalPosition;
    public final AndroidGraphicsContext graphicsContext;
    public final PlatformHapticFeedback hapticFeedBack;
    public boolean hoverExitReceived;
    public boolean isDrawingContent;
    public boolean isRenderNodeCompatible;
    public boolean keyboardModifiersRequireUpdate;
    public long lastDownPointerPosition;
    public long lastMatrixRecalculationAnimationTime;
    public final LoaderManagerImpl layerCache;
    public final ParcelableSnapshotMutableState layoutDirection$delegate;
    public final TextInputServiceAndroid legacyTextInputServiceAndroid;
    public final CalculateMatrixToWindowApi29 matrixToWindow;
    public final MeasureAndLayoutDelegate measureAndLayoutDelegate;
    public final ModifierLocalManager modifierLocalManager;
    public final MotionEventAdapter motionEventAdapter;
    public boolean observationClearRequested;
    public Constraints onMeasureConstraints;
    public Function1 onViewTreeOwnersAvailable;
    public final AndroidComposeView$pointerIconService$1 pointerIconService;
    public final zzw pointerInputEventProcessor;
    public ArrayList postponedDirtyLayers;
    public MotionEvent previousMotionEvent;
    public long relayoutTime;
    public final AndroidComposeView$viewTreeOwners$2 resendMotionEventOnLayout;
    public final LiveData$1 resendMotionEventRunnable;
    public final LayoutNode root;
    public final AndroidComposeView rootForTest;
    public final ScrollCapture scrollCapture;
    public final AndroidComposeView$$ExternalSyntheticLambda2 scrollChangedListener;
    public final SemanticsOwner semanticsOwner;
    public final ComponentDialog$$ExternalSyntheticLambda1 sendHoverExitEvent;
    public final LayoutNodeDrawScope sharedDrawScope;
    public boolean showLayoutBounds;
    public final OwnerSnapshotObserver snapshotObserver;
    public final DelegatingSoftwareKeyboardController softwareKeyboardController;
    public final boolean superclassInitComplete;
    public final TextInputService textInputService;
    public final AtomicReference textInputSessionMutex;
    public final AndroidTextToolbar textToolbar;
    public final float[] tmpMatrix;
    public final int[] tmpPositionArray;
    public final AndroidComposeView$$ExternalSyntheticLambda3 touchModeChangeListener;
    public final AndroidViewConfiguration viewConfiguration;
    public DrawChildContainer viewLayersContainer;
    public final float[] viewToWindowMatrix;
    public final DerivedSnapshotState viewTreeOwners$delegate;
    public boolean wasMeasuredWithMultipleConstraints;
    public long windowPosition;
    public final float[] windowToViewMatrix;

    public final class ViewTreeOwners {
        public final LifecycleOwner lifecycleOwner;
        public final SavedStateRegistryOwner savedStateRegistryOwner;

        public ViewTreeOwners(LifecycleOwner lifecycleOwner, SavedStateRegistryOwner savedStateRegistryOwner) {
            this.lifecycleOwner = lifecycleOwner;
            this.savedStateRegistryOwner = savedStateRegistryOwner;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v17, types: [androidx.compose.ui.platform.AndroidComposeView$$ExternalSyntheticLambda1] */
    /* JADX WARN: Type inference failed for: r2v18, types: [androidx.compose.ui.platform.AndroidComposeView$$ExternalSyntheticLambda2] */
    /* JADX WARN: Type inference failed for: r2v19, types: [androidx.compose.ui.platform.AndroidComposeView$$ExternalSyntheticLambda3] */
    public AndroidComposeView(Context context, CoroutineContext coroutineContext) {
        super(context);
        int i = 0;
        this.lastDownPointerPosition = 9205357640488583168L;
        this.superclassInitComplete = true;
        this.sharedDrawScope = new LayoutNodeDrawScope();
        DensityWithConverter Density = MathHelpersKt.Density(context);
        NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$1;
        this.density$delegate = AnchoredGroupPath.mutableStateOf(Density, neverEqualPolicy);
        EmptySemanticsModifier emptySemanticsModifier = new EmptySemanticsModifier();
        EmptySemanticsElement emptySemanticsElement = new EmptySemanticsElement(emptySemanticsModifier);
        this.focusOwner = new FocusOwnerImpl(new DSPHomeViewKt$GainCard$1$2$1(1, this, AndroidComposeView.class, "registerOnEndApplyChangesListener", "registerOnEndApplyChangesListener(Lkotlin/jvm/functions/Function0;)V", 0, 2), new AndroidComposeView$focusOwner$2(2, this, AndroidComposeView.class, "onRequestFocusForOwner", "onRequestFocusForOwner-7o62pno(Landroidx/compose/ui/focus/FocusDirection;Landroidx/compose/ui/geometry/Rect;)Z", 0, 0), new DSPHomeViewKt$GainCard$1$2$1(1, this, AndroidComposeView.class, "onMoveFocusInChildren", "onMoveFocusInChildren-3ESFkO8(I)Z", 0, 3), new OnBackPressedDispatcher$addCallback$1(0, this, AndroidComposeView.class, "onClearFocusForOwner", "onClearFocusForOwner()V", 0, 7), new OnBackPressedDispatcher$addCallback$1(0, this, AndroidComposeView.class, "onFetchFocusRect", "onFetchFocusRect()Landroidx/compose/ui/geometry/Rect;", 0, 8), new AndroidComposeView$focusOwner$6(this, AndroidComposeView.class, "layoutDirection", "getLayoutDirection()Landroidx/compose/ui/unit/LayoutDirection;", 0));
        DragAndDropModifierOnDragListener dragAndDropModifierOnDragListener = new DragAndDropModifierOnDragListener();
        this.coroutineContext = coroutineContext;
        this.dragAndDropManager = dragAndDropModifierOnDragListener;
        this._windowInfo = new WindowInfoImpl();
        Modifier onKeyEvent = KeyEventType.onKeyEvent(Modifier.Companion.$$INSTANCE, new AndroidComposeView$keyInputModifier$1(this, i));
        Modifier onRotaryScrollEvent = RotaryInputModifierKt.onRotaryScrollEvent();
        this.canvasHolder = new ViewModelProvider(10, false);
        LayoutNode layoutNode = new LayoutNode(3, 0, false);
        layoutNode.setMeasurePolicy(RootMeasurePolicy.INSTANCE);
        layoutNode.setDensity(getDensity());
        layoutNode.setModifier(emptySemanticsElement.then(onRotaryScrollEvent).then(onKeyEvent).then(((FocusOwnerImpl) getFocusOwner()).modifier).then(dragAndDropModifierOnDragListener.modifier));
        this.root = layoutNode;
        this.rootForTest = this;
        this.semanticsOwner = new SemanticsOwner(getRoot(), emptySemanticsModifier);
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = new AndroidComposeViewAccessibilityDelegateCompat(this);
        this.composeAccessibilityDelegate = androidComposeViewAccessibilityDelegateCompat;
        this.contentCaptureManager = new AndroidContentCaptureManager(this, new OnBackPressedDispatcher$addCallback$1(0, this, InvertMatrixKt.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", 1, 6));
        AndroidAccessibilityManager androidAccessibilityManager = new AndroidAccessibilityManager();
        Object systemService = context.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.accessibilityManager = androidAccessibilityManager;
        this.graphicsContext = new AndroidGraphicsContext(this);
        this.autofillTree = new AutofillTree();
        this.dirtyLayers = new ArrayList();
        this.motionEventAdapter = new MotionEventAdapter();
        LayoutNode root = getRoot();
        zzw zzwVar = new zzw();
        zzwVar.zza = root;
        InnerNodeCoordinator innerNodeCoordinator = (InnerNodeCoordinator) root.nodes.innerCoordinator;
        ImageLoader$Builder imageLoader$Builder = new ImageLoader$Builder();
        imageLoader$Builder.applicationContext = innerNodeCoordinator;
        imageLoader$Builder.defaults = new DrawResult(14);
        imageLoader$Builder.options = new MutableLongObjectMap(10);
        zzwVar.zze = imageLoader$Builder;
        zzwVar.zzb = new ViewModelProvider(11, false);
        zzwVar.zzf = new HitTestResult();
        this.pointerInputEventProcessor = zzwVar;
        this.configurationChangeObserver = AndroidComposeView$focusSearch$1.INSTANCE$1;
        this._autofill = new AndroidAutofill(this, getAutofillTree());
        this.clipboardManager = new AndroidClipboardManager(context);
        this.snapshotObserver = new OwnerSnapshotObserver(new AndroidComposeView$keyInputModifier$1(this, 1));
        this.measureAndLayoutDelegate = new MeasureAndLayoutDelegate(getRoot());
        this.viewConfiguration = new AndroidViewConfiguration(android.view.ViewConfiguration.get(context));
        this.globalPosition = TsUtil.IntOffset(Integer.MAX_VALUE, Integer.MAX_VALUE);
        this.tmpPositionArray = new int[]{0, 0};
        this.tmpMatrix = Matrix.m340constructorimpl$default();
        this.viewToWindowMatrix = Matrix.m340constructorimpl$default();
        this.windowToViewMatrix = Matrix.m340constructorimpl$default();
        this.lastMatrixRecalculationAnimationTime = -1L;
        this.windowPosition = 9187343241974906880L;
        this.isRenderNodeCompatible = true;
        NeverEqualPolicy neverEqualPolicy2 = NeverEqualPolicy.INSTANCE$3;
        this._viewTreeOwners$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy2);
        this.viewTreeOwners$delegate = AnchoredGroupPath.derivedStateOf(new AndroidComposeView$viewTreeOwners$2(this, i));
        this.globalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.compose.ui.platform.AndroidComposeView$$ExternalSyntheticLambda1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                AndroidComposeView.this.updatePositionCacheAndDispatch();
            }
        };
        this.scrollChangedListener = new ViewTreeObserver.OnScrollChangedListener() { // from class: androidx.compose.ui.platform.AndroidComposeView$$ExternalSyntheticLambda2
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                AndroidComposeView.this.updatePositionCacheAndDispatch();
            }
        };
        this.touchModeChangeListener = new ViewTreeObserver.OnTouchModeChangeListener() { // from class: androidx.compose.ui.platform.AndroidComposeView$$ExternalSyntheticLambda3
            @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
            public final void onTouchModeChanged(boolean z) {
                InputModeManagerImpl inputModeManagerImpl = AndroidComposeView.this._inputModeManager;
                int i2 = z ? 1 : 2;
                inputModeManagerImpl.getClass();
                inputModeManagerImpl.inputMode$delegate.setValue(new InputMode(i2));
            }
        };
        TextInputServiceAndroid textInputServiceAndroid = new TextInputServiceAndroid(getView(), this);
        this.legacyTextInputServiceAndroid = textInputServiceAndroid;
        this.textInputService = new TextInputService(textInputServiceAndroid);
        this.textInputSessionMutex = new AtomicReference(null);
        this.softwareKeyboardController = new DelegatingSoftwareKeyboardController(getTextInputService());
        this.fontLoader = new AndroidFontResourceLoader();
        this.fontFamilyResolver$delegate = AnchoredGroupPath.mutableStateOf(FragmentManager$FragmentIntentSenderContract.createFontFamilyResolver(context), neverEqualPolicy);
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = Build.VERSION.SDK_INT;
        this.currentFontWeightAdjustment = i2 >= 31 ? configuration.fontWeightAdjustment : 0;
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
        LayoutDirection layoutDirection3 = layoutDirection != 0 ? layoutDirection != 1 ? null : LayoutDirection.Rtl : layoutDirection2;
        this.layoutDirection$delegate = AnchoredGroupPath.mutableStateOf(layoutDirection3 != null ? layoutDirection3 : layoutDirection2, neverEqualPolicy2);
        this.hapticFeedBack = new PlatformHapticFeedback(this);
        this._inputModeManager = new InputModeManagerImpl(isInTouchMode() ? 1 : 2);
        this.modifierLocalManager = new ModifierLocalManager(this);
        this.textToolbar = new AndroidTextToolbar(this);
        this.layerCache = new LoaderManagerImpl(15);
        this.endApplyChangesListeners = new MutableVector(new Function0[16]);
        int i3 = 1;
        this.resendMotionEventRunnable = new LiveData$1(i3, this);
        this.sendHoverExitEvent = new ComponentDialog$$ExternalSyntheticLambda1(4, this);
        this.resendMotionEventOnLayout = new AndroidComposeView$viewTreeOwners$2(this, i3);
        this.matrixToWindow = new CalculateMatrixToWindowApi29();
        addOnAttachStateChangeListener(this.contentCaptureManager);
        setWillNotDraw(false);
        setFocusable(true);
        AndroidComposeViewVerificationHelperMethodsO.INSTANCE.focusable(this, 1, false);
        setFocusableInTouchMode(true);
        setClipChildren(false);
        int i4 = ViewCompat.$r8$clinit;
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        setAccessibilityDelegate(androidComposeViewAccessibilityDelegateCompat.mBridge);
        setOnDragListener(dragAndDropModifierOnDragListener);
        getRoot().attach$ui_release(this);
        AndroidComposeViewForceDarkModeQ.INSTANCE.disallowForceDark(this);
        this.scrollCapture = i2 >= 31 ? new ScrollCapture() : null;
        this.pointerIconService = new AndroidComposeView$pointerIconService$1(this);
    }

    /* renamed from: access$onRequestFocusForOwner-7o62pno, reason: not valid java name */
    public static final boolean m484access$onRequestFocusForOwner7o62pno(AndroidComposeView androidComposeView, FocusDirection focusDirection, Rect rect) {
        Integer m272toAndroidFocusDirection3ESFkO8;
        if (androidComposeView.isFocused() || androidComposeView.hasFocus()) {
            return true;
        }
        return super.requestFocus((focusDirection == null || (m272toAndroidFocusDirection3ESFkO8 = FocusTraversalKt.m272toAndroidFocusDirection3ESFkO8(focusDirection.value)) == null) ? 130 : m272toAndroidFocusDirection3ESFkO8.intValue(), rect != null ? ColorKt.toAndroidRect(rect) : null);
    }

    public static void clearChildInvalidObservations(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof AndroidComposeView) {
                ((AndroidComposeView) childAt).onEndApplyChanges();
            } else if (childAt instanceof ViewGroup) {
                clearChildInvalidObservations((ViewGroup) childAt);
            }
        }
    }

    /* renamed from: convertMeasureSpec-I7RO_PI, reason: not valid java name */
    public static long m485convertMeasureSpecI7RO_PI(int i) {
        long j;
        long j2;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            j = 0 << 32;
        } else {
            if (mode != 0) {
                if (mode != 1073741824) {
                    throw new IllegalStateException();
                }
                j2 = size;
                j = j2 << 32;
                return j | j2;
            }
            j = 0 << 32;
            size = Integer.MAX_VALUE;
        }
        j2 = size;
        return j | j2;
    }

    @Deprecated
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ViewTreeOwners get_viewTreeOwners() {
        return (ViewTreeOwners) this._viewTreeOwners$delegate.getValue();
    }

    public static void invalidateLayers(LayoutNode layoutNode) {
        layoutNode.invalidateLayers$ui_release();
        MutableVector mutableVector = layoutNode.get_children$ui_release();
        int i = mutableVector.size;
        if (i > 0) {
            Object[] objArr = mutableVector.content;
            int i2 = 0;
            do {
                invalidateLayers((LayoutNode) objArr[i2]);
                i2++;
            } while (i2 < i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007c A[LOOP:0: B:20:0x004c->B:33:0x007c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007f A[EDGE_INSN: B:34:0x007f->B:37:0x007f BREAK  A[LOOP:0: B:20:0x004c->B:33:0x007c], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean isBadMotionEvent(MotionEvent motionEvent) {
        boolean z;
        float x = motionEvent.getX();
        if (!Float.isInfinite(x) && !Float.isNaN(x)) {
            float y = motionEvent.getY();
            if (!Float.isInfinite(y) && !Float.isNaN(y)) {
                float rawX = motionEvent.getRawX();
                if (!Float.isInfinite(rawX) && !Float.isNaN(rawX)) {
                    float rawY = motionEvent.getRawY();
                    if (!Float.isInfinite(rawY) && !Float.isNaN(rawY)) {
                        z = false;
                        if (!z) {
                            int pointerCount = motionEvent.getPointerCount();
                            for (int i = 1; i < pointerCount; i++) {
                                float x2 = motionEvent.getX(i);
                                if (!Float.isInfinite(x2) && !Float.isNaN(x2)) {
                                    float y2 = motionEvent.getY(i);
                                    if (!Float.isInfinite(y2) && !Float.isNaN(y2) && MotionEventVerifierApi29.INSTANCE.isValidMotionEvent(motionEvent, i)) {
                                        z = false;
                                        if (!z) {
                                            break;
                                        }
                                    }
                                }
                                z = true;
                                if (!z) {
                                }
                            }
                        }
                        return z;
                    }
                }
            }
        }
        z = true;
        if (!z) {
        }
        return z;
    }

    private void setDensity(Density density) {
        this.density$delegate.setValue(density);
    }

    private void setFontFamilyResolver(FontFamily.Resolver resolver) {
        this.fontFamilyResolver$delegate.setValue(resolver);
    }

    private void setLayoutDirection(LayoutDirection layoutDirection) {
        this.layoutDirection$delegate.setValue(layoutDirection);
    }

    private final void set_viewTreeOwners(ViewTreeOwners viewTreeOwners) {
        this._viewTreeOwners$delegate.setValue(viewTreeOwners);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        AndroidAutofill androidAutofill = this._autofill;
        if (androidAutofill != null) {
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                int keyAt = sparseArray.keyAt(i);
                AutofillValue autofillValue = (AutofillValue) sparseArray.get(keyAt);
                AutofillApi26Helper autofillApi26Helper = AutofillApi26Helper.INSTANCE;
                if (autofillApi26Helper.isText(autofillValue)) {
                    autofillApi26Helper.textValue(autofillValue).toString();
                    if (androidAutofill.autofillTree.children.get(Integer.valueOf(keyAt)) != null) {
                        throw new ClassCastException();
                    }
                } else {
                    if (autofillApi26Helper.isDate(autofillValue)) {
                        throw new NotImplementedError("An operation is not implemented: b/138604541: Add onFill() callback for date");
                    }
                    if (autofillApi26Helper.isList(autofillValue)) {
                        throw new NotImplementedError("An operation is not implemented: b/138604541: Add onFill() callback for list");
                    }
                    if (autofillApi26Helper.isToggle(autofillValue)) {
                        throw new NotImplementedError("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.composeAccessibilityDelegate.m493canScroll0AR0LA0$ui_release(i, this.lastDownPointerPosition, false);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return this.composeAccessibilityDelegate.m493canScroll0AR0LA0$ui_release(i, this.lastDownPointerPosition, true);
    }

    public final OwnedLayer createLayer(NodeCoordinator$drawBlock$1 nodeCoordinator$drawBlock$1, Handshake$peerCertificates$2 handshake$peerCertificates$2, GraphicsLayer graphicsLayer) {
        Reference poll;
        MutableVector mutableVector;
        Object obj;
        if (graphicsLayer != null) {
            return new GraphicsLayerOwnerLayer(graphicsLayer, null, this, nodeCoordinator$drawBlock$1, handshake$peerCertificates$2);
        }
        do {
            LoaderManagerImpl loaderManagerImpl = this.layerCache;
            poll = ((ReferenceQueue) loaderManagerImpl.mLoaderViewModel).poll();
            mutableVector = (MutableVector) loaderManagerImpl.mLifecycleOwner;
            if (poll != null) {
                mutableVector.remove(poll);
            }
        } while (poll != null);
        while (true) {
            if (!mutableVector.isNotEmpty()) {
                obj = null;
                break;
            }
            obj = ((Reference) mutableVector.removeAt(mutableVector.size - 1)).get();
            if (obj != null) {
                break;
            }
        }
        OwnedLayer ownedLayer = (OwnedLayer) obj;
        if (ownedLayer != null) {
            ownedLayer.reuseLayer(nodeCoordinator$drawBlock$1, handshake$peerCertificates$2);
            return ownedLayer;
        }
        if (isHardwareAccelerated()) {
            return new GraphicsLayerOwnerLayer(getGraphicsContext().createGraphicsLayer(), getGraphicsContext(), this, nodeCoordinator$drawBlock$1, handshake$peerCertificates$2);
        }
        if (isHardwareAccelerated() && this.isRenderNodeCompatible) {
            try {
                return new RenderNodeLayer(this, nodeCoordinator$drawBlock$1, handshake$peerCertificates$2);
            } catch (Throwable unused) {
                this.isRenderNodeCompatible = false;
            }
        }
        if (this.viewLayersContainer == null) {
            if (!ViewLayer.hasRetrievedMethod) {
                InvertMatrixKt.updateDisplayList(new View(getContext()));
            }
            DrawChildContainer drawChildContainer = ViewLayer.shouldUseDispatchDraw ? new DrawChildContainer(getContext()) : new ViewLayerContainer(getContext());
            this.viewLayersContainer = drawChildContainer;
            addView(drawChildContainer, -1);
        }
        DrawChildContainer drawChildContainer2 = this.viewLayersContainer;
        Intrinsics.checkNotNull(drawChildContainer2);
        return new ViewLayer(this, drawChildContainer2, nodeCoordinator$drawBlock$1, handshake$peerCertificates$2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        if (!isAttachedToWindow()) {
            invalidateLayers(getRoot());
        }
        measureAndLayout(true);
        synchronized (SnapshotKt.lock) {
            MutableScatterSet mutableScatterSet = ((GlobalSnapshot) SnapshotKt.currentGlobalSnapshot.get()).modified;
            if (mutableScatterSet != null) {
                z = mutableScatterSet.isNotEmpty();
            }
        }
        if (z) {
            SnapshotKt.advanceGlobalSnapshot(SnapshotKt$emptyLambda$1.INSTANCE$1);
        }
        this.isDrawingContent = true;
        ViewModelProvider viewModelProvider = this.canvasHolder;
        AndroidCanvas androidCanvas = (AndroidCanvas) viewModelProvider.impl;
        Canvas canvas2 = androidCanvas.internalCanvas;
        androidCanvas.internalCanvas = canvas;
        getRoot().draw$ui_release(androidCanvas, null);
        ((AndroidCanvas) viewModelProvider.impl).internalCanvas = canvas2;
        if (!this.dirtyLayers.isEmpty()) {
            int size = this.dirtyLayers.size();
            for (int i = 0; i < size; i++) {
                ((OwnedLayer) this.dirtyLayers.get(i)).updateDisplayList();
            }
        }
        if (ViewLayer.shouldUseDispatchDraw) {
            int save = canvas.save();
            canvas.clipRect(0.0f, 0.0f, 0.0f, 0.0f);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(save);
        }
        this.dirtyLayers.clear();
        this.isDrawingContent = false;
        ArrayList arrayList = this.postponedDirtyLayers;
        if (arrayList != null) {
            this.dirtyLayers.addAll(arrayList);
            arrayList.clear();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        RotaryInputNode rotaryInputNode;
        int size;
        NodeChain nodeChain;
        Modifier.Node node;
        NodeChain nodeChain2;
        if (this.hoverExitReceived) {
            ComponentDialog$$ExternalSyntheticLambda1 componentDialog$$ExternalSyntheticLambda1 = this.sendHoverExitEvent;
            removeCallbacks(componentDialog$$ExternalSyntheticLambda1);
            if (motionEvent.getActionMasked() == 8) {
                this.hoverExitReceived = false;
            } else {
                componentDialog$$ExternalSyntheticLambda1.run();
            }
        }
        if (motionEvent.getActionMasked() != 8) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (isBadMotionEvent(motionEvent) || !isAttachedToWindow()) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (!motionEvent.isFromSource(4194304)) {
            return (m486handleMotionEvent8iAsVTc(motionEvent) & 1) != 0;
        }
        android.view.ViewConfiguration viewConfiguration = android.view.ViewConfiguration.get(getContext());
        motionEvent.getAxisValue(26);
        getContext();
        viewConfiguration.getScaledVerticalScrollFactor();
        getContext();
        viewConfiguration.getScaledHorizontalScrollFactor();
        motionEvent.getEventTime();
        motionEvent.getDeviceId();
        FocusOwnerImpl focusOwnerImpl = (FocusOwnerImpl) getFocusOwner();
        if (focusOwnerImpl.focusInvalidationManager.hasPendingInvalidation()) {
            throw new IllegalStateException("Dispatching rotary event while focus system is invalidated.");
        }
        FocusTargetNode findActiveFocusNode = FocusTraversalKt.findActiveFocusNode(focusOwnerImpl.rootFocusNode);
        if (findActiveFocusNode != null) {
            Modifier.Node node2 = findActiveFocusNode.node;
            if (!node2.isAttached) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            LayoutNode requireLayoutNode = Snake.requireLayoutNode(findActiveFocusNode);
            loop0: while (true) {
                if (requireLayoutNode == null) {
                    node = null;
                    break;
                }
                if ((((Modifier.Node) requireLayoutNode.nodes.head).aggregateChildKindSet & 16384) != 0) {
                    while (node2 != null) {
                        if ((node2.kindSet & 16384) != 0) {
                            MutableVector mutableVector = null;
                            node = node2;
                            while (node != null) {
                                if (node instanceof RotaryInputNode) {
                                    break loop0;
                                }
                                if ((node.kindSet & 16384) != 0 && (node instanceof DelegatingNode)) {
                                    int i = 0;
                                    for (Modifier.Node node3 = ((DelegatingNode) node).delegate; node3 != null; node3 = node3.child) {
                                        if ((node3.kindSet & 16384) != 0) {
                                            i++;
                                            if (i == 1) {
                                                node = node3;
                                            } else {
                                                if (mutableVector == null) {
                                                    mutableVector = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (node != null) {
                                                    mutableVector.add(node);
                                                    node = null;
                                                }
                                                mutableVector.add(node3);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                node = Snake.access$pop(mutableVector);
                            }
                        }
                        node2 = node2.parent;
                    }
                }
                requireLayoutNode = requireLayoutNode.getParent$ui_release();
                node2 = (requireLayoutNode == null || (nodeChain2 = requireLayoutNode.nodes) == null) ? null : (TailModifierNode) nodeChain2.tail;
            }
            rotaryInputNode = (RotaryInputNode) node;
        } else {
            rotaryInputNode = null;
        }
        if (rotaryInputNode == null) {
            return false;
        }
        RotaryInputNode rotaryInputNode2 = rotaryInputNode;
        Modifier.Node node4 = rotaryInputNode2.node;
        if (!node4.isAttached) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.Node node5 = node4.parent;
        LayoutNode requireLayoutNode2 = Snake.requireLayoutNode(rotaryInputNode);
        ArrayList arrayList = null;
        while (requireLayoutNode2 != null) {
            if ((((Modifier.Node) requireLayoutNode2.nodes.head).aggregateChildKindSet & 16384) != 0) {
                while (node5 != null) {
                    if ((node5.kindSet & 16384) != 0) {
                        Modifier.Node node6 = node5;
                        MutableVector mutableVector2 = null;
                        while (node6 != null) {
                            if (node6 instanceof RotaryInputNode) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                arrayList.add(node6);
                            } else if ((node6.kindSet & 16384) != 0 && (node6 instanceof DelegatingNode)) {
                                int i2 = 0;
                                for (Modifier.Node node7 = ((DelegatingNode) node6).delegate; node7 != null; node7 = node7.child) {
                                    if ((node7.kindSet & 16384) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            node6 = node7;
                                        } else {
                                            if (mutableVector2 == null) {
                                                mutableVector2 = new MutableVector(new Modifier.Node[16]);
                                            }
                                            if (node6 != null) {
                                                mutableVector2.add(node6);
                                                node6 = null;
                                            }
                                            mutableVector2.add(node7);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            node6 = Snake.access$pop(mutableVector2);
                        }
                    }
                    node5 = node5.parent;
                }
            }
            requireLayoutNode2 = requireLayoutNode2.getParent$ui_release();
            node5 = (requireLayoutNode2 == null || (nodeChain = requireLayoutNode2.nodes) == null) ? null : (TailModifierNode) nodeChain.tail;
        }
        if (arrayList != null && arrayList.size() - 1 >= 0) {
            while (true) {
                int i3 = size - 1;
                ((RotaryInputNode) arrayList.get(size)).getClass();
                if (i3 < 0) {
                    break;
                }
                size = i3;
            }
        }
        Modifier.Node node8 = rotaryInputNode2.node;
        MutableVector mutableVector3 = null;
        while (node8 != null) {
            if (node8 instanceof RotaryInputNode) {
            } else if ((node8.kindSet & 16384) != 0 && (node8 instanceof DelegatingNode)) {
                int i4 = 0;
                for (Modifier.Node node9 = ((DelegatingNode) node8).delegate; node9 != null; node9 = node9.child) {
                    if ((node9.kindSet & 16384) != 0) {
                        i4++;
                        if (i4 == 1) {
                            node8 = node9;
                        } else {
                            if (mutableVector3 == null) {
                                mutableVector3 = new MutableVector(new Modifier.Node[16]);
                            }
                            if (node8 != null) {
                                mutableVector3.add(node8);
                                node8 = null;
                            }
                            mutableVector3.add(node9);
                        }
                    }
                }
                if (i4 == 1) {
                }
            }
            node8 = Snake.access$pop(mutableVector3);
        }
        Modifier.Node node10 = rotaryInputNode2.node;
        MutableVector mutableVector4 = null;
        while (node10 != null) {
            if (node10 instanceof RotaryInputNode) {
            } else if ((node10.kindSet & 16384) != 0 && (node10 instanceof DelegatingNode)) {
                int i5 = 0;
                for (Modifier.Node node11 = ((DelegatingNode) node10).delegate; node11 != null; node11 = node11.child) {
                    if ((node11.kindSet & 16384) != 0) {
                        i5++;
                        if (i5 == 1) {
                            node10 = node11;
                        } else {
                            if (mutableVector4 == null) {
                                mutableVector4 = new MutableVector(new Modifier.Node[16]);
                            }
                            if (node10 != null) {
                                mutableVector4.add(node10);
                                node10 = null;
                            }
                            mutableVector4.add(node11);
                        }
                    }
                }
                if (i5 == 1) {
                }
            }
            node10 = Snake.access$pop(mutableVector4);
        }
        if (arrayList == null) {
            return false;
        }
        int size2 = arrayList.size();
        for (int i6 = 0; i6 < size2; i6++) {
            AndroidComposeView$focusSearch$1 androidComposeView$focusSearch$1 = ((RotaryInputNode) arrayList.get(i6)).onEvent;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i;
        boolean z = this.hoverExitReceived;
        ComponentDialog$$ExternalSyntheticLambda1 componentDialog$$ExternalSyntheticLambda1 = this.sendHoverExitEvent;
        if (z) {
            removeCallbacks(componentDialog$$ExternalSyntheticLambda1);
            componentDialog$$ExternalSyntheticLambda1.run();
        }
        if (isBadMotionEvent(motionEvent) || !isAttachedToWindow()) {
            return false;
        }
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = this.composeAccessibilityDelegate;
        android.view.accessibility.AccessibilityManager accessibilityManager = androidComposeViewAccessibilityDelegateCompat.accessibilityManager;
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            AndroidComposeView androidComposeView = androidComposeViewAccessibilityDelegateCompat.view;
            if (action == 7 || action == 9) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                androidComposeView.measureAndLayout(true);
                HitTestResult hitTestResult = new HitTestResult();
                LayoutNode root = androidComposeView.getRoot();
                long Offset = TsUtil.Offset(x, y);
                NodeChain nodeChain = root.nodes;
                NodeCoordinator nodeCoordinator = (NodeCoordinator) nodeChain.outerCoordinator;
                ReusableGraphicsLayerScope reusableGraphicsLayerScope = NodeCoordinator.graphicsLayerScope;
                ((NodeCoordinator) nodeChain.outerCoordinator).m465hitTestYqVAtuI(NodeCoordinator.SemanticsSource, nodeCoordinator.m461fromParentPosition8S9VItk(Offset, true), hitTestResult, true, true);
                int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(hitTestResult);
                while (true) {
                    if (-1 >= lastIndex) {
                        i = Integer.MIN_VALUE;
                        break;
                    }
                    Object obj = hitTestResult.values[lastIndex];
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
                    LayoutNode requireLayoutNode = Snake.requireLayoutNode((Modifier.Node) obj);
                    if (androidComposeView.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(requireLayoutNode) != null) {
                        throw new ClassCastException();
                    }
                    if (requireLayoutNode.nodes.m457hasH91voCI$ui_release(8)) {
                        int semanticsNodeIdToAccessibilityVirtualNodeId = androidComposeViewAccessibilityDelegateCompat.semanticsNodeIdToAccessibilityVirtualNodeId(requireLayoutNode.semanticsId);
                        if (InvertMatrixKt.isImportantForAccessibility(MathHelpersKt.SemanticsNode(requireLayoutNode, false))) {
                            i = semanticsNodeIdToAccessibilityVirtualNodeId;
                            break;
                        }
                    }
                    lastIndex--;
                }
                androidComposeView.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                int i2 = androidComposeViewAccessibilityDelegateCompat.hoveredVirtualViewId;
                if (i2 != i) {
                    androidComposeViewAccessibilityDelegateCompat.hoveredVirtualViewId = i;
                    AndroidComposeViewAccessibilityDelegateCompat.sendEventForVirtualView$default(androidComposeViewAccessibilityDelegateCompat, i, 128, null, 12);
                    AndroidComposeViewAccessibilityDelegateCompat.sendEventForVirtualView$default(androidComposeViewAccessibilityDelegateCompat, i2, 256, null, 12);
                }
            } else if (action == 10) {
                int i3 = androidComposeViewAccessibilityDelegateCompat.hoveredVirtualViewId;
                if (i3 == Integer.MIN_VALUE) {
                    androidComposeView.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                } else if (i3 != Integer.MIN_VALUE) {
                    androidComposeViewAccessibilityDelegateCompat.hoveredVirtualViewId = Integer.MIN_VALUE;
                    AndroidComposeViewAccessibilityDelegateCompat.sendEventForVirtualView$default(androidComposeViewAccessibilityDelegateCompat, Integer.MIN_VALUE, 128, null, 12);
                    AndroidComposeViewAccessibilityDelegateCompat.sendEventForVirtualView$default(androidComposeViewAccessibilityDelegateCompat, i3, 256, null, 12);
                }
            }
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10 && isInBounds(motionEvent)) {
                if (motionEvent.getToolType(0) == 3 && motionEvent.getButtonState() != 0) {
                    return false;
                }
                MotionEvent motionEvent2 = this.previousMotionEvent;
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                this.previousMotionEvent = MotionEvent.obtainNoHistory(motionEvent);
                this.hoverExitReceived = true;
                postDelayed(componentDialog$$ExternalSyntheticLambda1, 8L);
                return false;
            }
        } else if (!isPositionChanged(motionEvent)) {
            return false;
        }
        return (m486handleMotionEvent8iAsVTc(motionEvent) & 1) != 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!isFocused()) {
            return ((FocusOwnerImpl) getFocusOwner()).m257dispatchKeyEventYhN2O0w(keyEvent, new Recomposer$performRecompose$1$1(this, 15, keyEvent));
        }
        int metaState = keyEvent.getMetaState();
        this._windowInfo.getClass();
        WindowInfoImpl.GlobalKeyboardModifiers.setValue(new PointerKeyboardModifiers(metaState));
        return ((FocusOwnerImpl) getFocusOwner()).m257dispatchKeyEventYhN2O0w(keyEvent, FocusOwner$dispatchKeyEvent$1.INSTANCE) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        NodeChain nodeChain;
        if (isFocused()) {
            FocusOwnerImpl focusOwnerImpl = (FocusOwnerImpl) getFocusOwner();
            if (focusOwnerImpl.focusInvalidationManager.hasPendingInvalidation()) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            } else {
                FocusTargetNode findActiveFocusNode = FocusTraversalKt.findActiveFocusNode(focusOwnerImpl.rootFocusNode);
                if (findActiveFocusNode != null) {
                    Modifier.Node node = findActiveFocusNode.node;
                    if (!node.isAttached) {
                        throw new IllegalStateException("visitAncestors called on an unattached node");
                    }
                    LayoutNode requireLayoutNode = Snake.requireLayoutNode(findActiveFocusNode);
                    while (requireLayoutNode != null) {
                        if ((((Modifier.Node) requireLayoutNode.nodes.head).aggregateChildKindSet & 131072) != 0) {
                            while (node != null) {
                                if ((node.kindSet & 131072) != 0) {
                                    Modifier.Node node2 = node;
                                    MutableVector mutableVector = null;
                                    while (node2 != null) {
                                        if ((node2.kindSet & 131072) != 0 && (node2 instanceof DelegatingNode)) {
                                            int i = 0;
                                            for (Modifier.Node node3 = ((DelegatingNode) node2).delegate; node3 != null; node3 = node3.child) {
                                                if ((node3.kindSet & 131072) != 0) {
                                                    i++;
                                                    if (i == 1) {
                                                        node2 = node3;
                                                    } else {
                                                        if (mutableVector == null) {
                                                            mutableVector = new MutableVector(new Modifier.Node[16]);
                                                        }
                                                        if (node2 != null) {
                                                            mutableVector.add(node2);
                                                            node2 = null;
                                                        }
                                                        mutableVector.add(node3);
                                                    }
                                                }
                                            }
                                            if (i == 1) {
                                            }
                                        }
                                        node2 = Snake.access$pop(mutableVector);
                                    }
                                }
                                node = node.parent;
                            }
                        }
                        requireLayoutNode = requireLayoutNode.getParent$ui_release();
                        node = (requireLayoutNode == null || (nodeChain = requireLayoutNode.nodes) == null) ? null : (TailModifierNode) nodeChain.tail;
                    }
                }
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.hoverExitReceived) {
            ComponentDialog$$ExternalSyntheticLambda1 componentDialog$$ExternalSyntheticLambda1 = this.sendHoverExitEvent;
            removeCallbacks(componentDialog$$ExternalSyntheticLambda1);
            MotionEvent motionEvent2 = this.previousMotionEvent;
            Intrinsics.checkNotNull(motionEvent2);
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.hoverExitReceived = false;
            } else {
                componentDialog$$ExternalSyntheticLambda1.run();
            }
        }
        if (isBadMotionEvent(motionEvent) || !isAttachedToWindow()) {
            return false;
        }
        if (motionEvent.getActionMasked() == 2 && !isPositionChanged(motionEvent)) {
            return false;
        }
        int m486handleMotionEvent8iAsVTc = m486handleMotionEvent8iAsVTc(motionEvent);
        if ((m486handleMotionEvent8iAsVTc & 2) != 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return (m486handleMotionEvent8iAsVTc & 1) != 0;
    }

    public final View findViewByAccessibilityIdTraversal(int i) {
        try {
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(this, Integer.valueOf(i));
            if (invoke instanceof View) {
                return (View) invoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i) {
        if (view != null) {
            Rect calculateBoundingRect = FocusTraversalKt.calculateBoundingRect(view);
            FocusDirection focusDirection = FocusTraversalKt.toFocusDirection(i);
            if (Intrinsics.areEqual(((FocusOwnerImpl) getFocusOwner()).m258focusSearchULY8qGw(focusDirection != null ? focusDirection.value : 6, calculateBoundingRect, AndroidComposeView$focusSearch$1.INSTANCE), Boolean.TRUE)) {
                return this;
            }
        }
        return super.focusSearch(view, i);
    }

    public final AndroidViewsHandler getAndroidViewsHandler$ui_release() {
        if (this._androidViewsHandler == null) {
            AndroidViewsHandler androidViewsHandler = new AndroidViewsHandler(getContext());
            this._androidViewsHandler = androidViewsHandler;
            addView(androidViewsHandler, -1);
            requestLayout();
        }
        AndroidViewsHandler androidViewsHandler2 = this._androidViewsHandler;
        Intrinsics.checkNotNull(androidViewsHandler2);
        return androidViewsHandler2;
    }

    public Autofill getAutofill() {
        return this._autofill;
    }

    public AutofillTree getAutofillTree() {
        return this.autofillTree;
    }

    public final Function1 getConfigurationChangeObserver() {
        return this.configurationChangeObserver;
    }

    public final AndroidContentCaptureManager getContentCaptureManager$ui_release() {
        return this.contentCaptureManager;
    }

    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    public Density getDensity() {
        return (Density) this.density$delegate.getValue();
    }

    public DragAndDropManager getDragAndDropManager() {
        return this.dragAndDropManager;
    }

    public FocusOwner getFocusOwner() {
        return this.focusOwner;
    }

    @Override // android.view.View
    public final void getFocusedRect(android.graphics.Rect rect) {
        Unit unit;
        Rect onFetchFocusRect = onFetchFocusRect();
        if (onFetchFocusRect != null) {
            rect.left = Math.round(onFetchFocusRect.left);
            rect.top = Math.round(onFetchFocusRect.top);
            rect.right = Math.round(onFetchFocusRect.right);
            rect.bottom = Math.round(onFetchFocusRect.bottom);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            super.getFocusedRect(rect);
        }
    }

    public FontFamily.Resolver getFontFamilyResolver() {
        return (FontFamily.Resolver) this.fontFamilyResolver$delegate.getValue();
    }

    public Font$ResourceLoader getFontLoader() {
        return this.fontLoader;
    }

    public GraphicsContext getGraphicsContext() {
        return this.graphicsContext;
    }

    public HapticFeedback getHapticFeedBack() {
        return this.hapticFeedBack;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return this.measureAndLayoutDelegate.relayoutNodes.isNotEmpty();
    }

    public InputModeManager getInputModeManager() {
        return this._inputModeManager;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui_release() {
        return this.lastMatrixRecalculationAnimationTime;
    }

    @Override // android.view.View, android.view.ViewParent
    public LayoutDirection getLayoutDirection() {
        return (LayoutDirection) this.layoutDirection$delegate.getValue();
    }

    public long getMeasureIteration() {
        MeasureAndLayoutDelegate measureAndLayoutDelegate = this.measureAndLayoutDelegate;
        if (measureAndLayoutDelegate.duringMeasureLayout) {
            return measureAndLayoutDelegate.measureIteration;
        }
        TsUtil.throwIllegalArgumentException("measureIteration should be only used during the measure/layout pass");
        throw null;
    }

    public ModifierLocalManager getModifierLocalManager() {
        return this.modifierLocalManager;
    }

    public Placeable.PlacementScope getPlacementScope() {
        int i = PlaceableKt.$r8$clinit;
        return new OuterPlacementScope(0, this);
    }

    public PointerIconService getPointerIconService() {
        return this.pointerIconService;
    }

    public LayoutNode getRoot() {
        return this.root;
    }

    public RootForTest getRootForTest() {
        return this.rootForTest;
    }

    public final boolean getScrollCaptureInProgress$ui_release() {
        ScrollCapture scrollCapture;
        if (Build.VERSION.SDK_INT < 31 || (scrollCapture = this.scrollCapture) == null) {
            return false;
        }
        return ((Boolean) scrollCapture.scrollCaptureInProgress$delegate.getValue()).booleanValue();
    }

    public SemanticsOwner getSemanticsOwner() {
        return this.semanticsOwner;
    }

    public LayoutNodeDrawScope getSharedDrawScope() {
        return this.sharedDrawScope;
    }

    public boolean getShowLayoutBounds() {
        return this.showLayoutBounds;
    }

    public OwnerSnapshotObserver getSnapshotObserver() {
        return this.snapshotObserver;
    }

    public SoftwareKeyboardController getSoftwareKeyboardController() {
        return this.softwareKeyboardController;
    }

    public TextInputService getTextInputService() {
        return this.textInputService;
    }

    public TextToolbar getTextToolbar() {
        return this.textToolbar;
    }

    public View getView() {
        return this;
    }

    public ViewConfiguration getViewConfiguration() {
        return this.viewConfiguration;
    }

    public final ViewTreeOwners getViewTreeOwners() {
        return (ViewTreeOwners) this.viewTreeOwners$delegate.getValue();
    }

    public WindowInfo getWindowInfo() {
        return this._windowInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0085 A[Catch: all -> 0x0062, TryCatch #0 {all -> 0x0062, blocks: (B:5:0x004f, B:7:0x0058, B:12:0x006b, B:14:0x0075, B:19:0x0085, B:22:0x00ae, B:23:0x008c, B:29:0x0098, B:32:0x00a0, B:34:0x00b1, B:42:0x00c4, B:44:0x00ca, B:46:0x00de, B:47:0x00e1, B:49:0x00e5, B:51:0x00eb, B:53:0x00ef, B:54:0x00f5, B:57:0x00fd, B:60:0x0105, B:61:0x0111, B:63:0x0117, B:65:0x011d, B:67:0x0123, B:68:0x0129, B:70:0x012d, B:71:0x0131, B:76:0x0144, B:78:0x0148, B:79:0x014f, B:85:0x015f, B:86:0x0169, B:92:0x0178), top: B:4:0x004f, outer: #1 }] */
    /* renamed from: handleMotionEvent-8iAsVTc, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m486handleMotionEvent8iAsVTc(MotionEvent motionEvent) {
        int i;
        boolean z;
        int actionMasked;
        float[] fArr = this.viewToWindowMatrix;
        removeCallbacks(this.resendMotionEventRunnable);
        try {
            this.lastMatrixRecalculationAnimationTime = AnimationUtils.currentAnimationTimeMillis();
            this.matrixToWindow.m494calculateMatrixToWindowEL8BTi8(this, fArr);
            InvertMatrixKt.m498invertToJiSxe2E(fArr, this.windowToViewMatrix);
            long m341mapMKHz9U = Matrix.m341mapMKHz9U(TsUtil.Offset(motionEvent.getX(), motionEvent.getY()), fArr);
            this.windowPosition = TsUtil.Offset(motionEvent.getRawX() - Offset.m281getXimpl(m341mapMKHz9U), motionEvent.getRawY() - Offset.m282getYimpl(m341mapMKHz9U));
            boolean z2 = true;
            this.forceUseMatrixCache = true;
            measureAndLayout(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked2 = motionEvent.getActionMasked();
                MotionEvent motionEvent2 = this.previousMotionEvent;
                boolean z3 = motionEvent2 != null && motionEvent2.getToolType(0) == 3;
                zzw zzwVar = this.pointerInputEventProcessor;
                if (motionEvent2 != null) {
                    if (motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                        z = false;
                        if (z) {
                            if (motionEvent2.getButtonState() == 0 && (actionMasked = motionEvent2.getActionMasked()) != 0 && actionMasked != 2 && actionMasked != 6) {
                                if (motionEvent2.getActionMasked() != 10 && z3) {
                                    sendSimulatedEvent(motionEvent2, 10, motionEvent2.getEventTime(), true);
                                }
                            }
                            zzwVar.processCancel();
                        }
                    }
                    z = true;
                    if (z) {
                    }
                }
                boolean z4 = motionEvent.getToolType(0) == 3;
                if (z3 || !z4 || actionMasked2 == 3 || actionMasked2 == 9 || !isInBounds(motionEvent)) {
                    i = 9;
                } else {
                    i = 9;
                    sendSimulatedEvent(motionEvent, 9, motionEvent.getEventTime(), true);
                }
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                MotionEvent motionEvent3 = this.previousMotionEvent;
                if (motionEvent3 != null && motionEvent3.getAction() == 10) {
                    MotionEvent motionEvent4 = this.previousMotionEvent;
                    int pointerId = motionEvent4 != null ? motionEvent4.getPointerId(0) : -1;
                    int action = motionEvent.getAction();
                    MotionEventAdapter motionEventAdapter = this.motionEventAdapter;
                    if (action == i && motionEvent.getHistorySize() == 0) {
                        if (pointerId >= 0) {
                            motionEventAdapter.activeHoverIds.delete(pointerId);
                            motionEventAdapter.motionEventToComposePointerIdMap.delete(pointerId);
                        }
                    } else if (motionEvent.getAction() == 0 && motionEvent.getHistorySize() == 0) {
                        MotionEvent motionEvent5 = this.previousMotionEvent;
                        float x = motionEvent5 != null ? motionEvent5.getX() : Float.NaN;
                        MotionEvent motionEvent6 = this.previousMotionEvent;
                        boolean z5 = (x == motionEvent.getX() && (motionEvent6 != null ? motionEvent6.getY() : Float.NaN) == motionEvent.getY()) ? false : true;
                        MotionEvent motionEvent7 = this.previousMotionEvent;
                        if ((motionEvent7 != null ? motionEvent7.getEventTime() : -1L) == motionEvent.getEventTime()) {
                            z2 = false;
                        }
                        if (z5 || z2) {
                            if (pointerId >= 0) {
                                motionEventAdapter.activeHoverIds.delete(pointerId);
                                motionEventAdapter.motionEventToComposePointerIdMap.delete(pointerId);
                            }
                            ((MutableVector) ((DrawResult) ((ImageLoader$Builder) zzwVar.zze).defaults).block).clear();
                        }
                    }
                }
                this.previousMotionEvent = MotionEvent.obtainNoHistory(motionEvent);
                return m490sendMotionEvent8iAsVTc(motionEvent);
            } finally {
                Trace.endSection();
            }
        } finally {
            this.forceUseMatrixCache = false;
        }
    }

    public final void invalidateLayoutNodeMeasurement(LayoutNode layoutNode) {
        int i = 0;
        this.measureAndLayoutDelegate.requestRemeasure(layoutNode, false);
        MutableVector mutableVector = layoutNode.get_children$ui_release();
        int i2 = mutableVector.size;
        if (i2 > 0) {
            Object[] objArr = mutableVector.content;
            do {
                invalidateLayoutNodeMeasurement((LayoutNode) objArr[i]);
                i++;
            } while (i < i2);
        }
    }

    public final boolean isInBounds(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        return 0.0f <= x && x <= ((float) getWidth()) && 0.0f <= y && y <= ((float) getHeight());
    }

    public final boolean isPositionChanged(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.previousMotionEvent) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    /* renamed from: localToScreen-MK-Hz9U, reason: not valid java name */
    public final long m487localToScreenMKHz9U(long j) {
        recalculateWindowPosition();
        long m341mapMKHz9U = Matrix.m341mapMKHz9U(j, this.viewToWindowMatrix);
        return TsUtil.Offset(Offset.m281getXimpl(this.windowPosition) + Offset.m281getXimpl(m341mapMKHz9U), Offset.m282getYimpl(this.windowPosition) + Offset.m282getYimpl(m341mapMKHz9U));
    }

    public final void measureAndLayout(boolean z) {
        AndroidComposeView$viewTreeOwners$2 androidComposeView$viewTreeOwners$2;
        MeasureAndLayoutDelegate measureAndLayoutDelegate = this.measureAndLayoutDelegate;
        if (measureAndLayoutDelegate.relayoutNodes.isNotEmpty() || ((MutableVector) measureAndLayoutDelegate.onPositionedDispatcher.mLifecycleOwner).isNotEmpty()) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (z) {
                try {
                    androidComposeView$viewTreeOwners$2 = this.resendMotionEventOnLayout;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            } else {
                androidComposeView$viewTreeOwners$2 = null;
            }
            if (measureAndLayoutDelegate.measureAndLayout(androidComposeView$viewTreeOwners$2)) {
                requestLayout();
            }
            measureAndLayoutDelegate.dispatchOnPositionedCallbacks(false);
            Trace.endSection();
        }
    }

    /* renamed from: measureAndLayout-0kLqBqw, reason: not valid java name */
    public final void m488measureAndLayout0kLqBqw(LayoutNode layoutNode, long j) {
        MeasureAndLayoutDelegate measureAndLayoutDelegate = this.measureAndLayoutDelegate;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            measureAndLayoutDelegate.m455measureAndLayout0kLqBqw(layoutNode, j);
            if (!measureAndLayoutDelegate.relayoutNodes.isNotEmpty()) {
                measureAndLayoutDelegate.dispatchOnPositionedCallbacks(false);
            }
        } finally {
            Trace.endSection();
        }
    }

    public final void notifyLayerIsDirty$ui_release(OwnedLayer ownedLayer, boolean z) {
        ArrayList arrayList = this.dirtyLayers;
        if (!z) {
            if (this.isDrawingContent) {
                return;
            }
            arrayList.remove(ownedLayer);
            ArrayList arrayList2 = this.postponedDirtyLayers;
            if (arrayList2 != null) {
                arrayList2.remove(ownedLayer);
                return;
            }
            return;
        }
        if (!this.isDrawingContent) {
            arrayList.add(ownedLayer);
            return;
        }
        ArrayList arrayList3 = this.postponedDirtyLayers;
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
            this.postponedDirtyLayers = arrayList3;
        }
        arrayList3.add(ownedLayer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwner;
        super.onAttachedToWindow();
        this._windowInfo._isWindowFocused.setValue(Boolean.valueOf(hasWindowFocus()));
        invalidateLayoutNodeMeasurement(getRoot());
        invalidateLayers(getRoot());
        getSnapshotObserver().observer.start();
        AndroidAutofill androidAutofill = this._autofill;
        if (androidAutofill != null) {
            AutofillCallback.INSTANCE.register(androidAutofill);
        }
        LifecycleOwner lifecycleOwner2 = Lifecycle.get((View) this);
        SavedStateRegistryOwner savedStateRegistryOwner = DensityKt.get(this);
        ViewTreeOwners viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners == null || (lifecycleOwner2 != null && savedStateRegistryOwner != null && (lifecycleOwner2 != (lifecycleOwner = viewTreeOwners.lifecycleOwner) || savedStateRegistryOwner != lifecycleOwner))) {
            if (lifecycleOwner2 == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
            if (savedStateRegistryOwner == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
            if (viewTreeOwners != null && (lifecycle = viewTreeOwners.lifecycleOwner.getLifecycle()) != null) {
                lifecycle.removeObserver(this);
            }
            lifecycleOwner2.getLifecycle().addObserver(this);
            ViewTreeOwners viewTreeOwners2 = new ViewTreeOwners(lifecycleOwner2, savedStateRegistryOwner);
            set_viewTreeOwners(viewTreeOwners2);
            Function1 function1 = this.onViewTreeOwnersAvailable;
            if (function1 != null) {
                function1.invoke(viewTreeOwners2);
            }
            this.onViewTreeOwnersAvailable = null;
        }
        int i = isInTouchMode() ? 1 : 2;
        InputModeManagerImpl inputModeManagerImpl = this._inputModeManager;
        inputModeManagerImpl.getClass();
        inputModeManagerImpl.inputMode$delegate.setValue(new InputMode(i));
        ViewTreeOwners viewTreeOwners3 = getViewTreeOwners();
        Lifecycle lifecycle2 = viewTreeOwners3 != null ? viewTreeOwners3.lifecycleOwner.getLifecycle() : null;
        if (lifecycle2 == null) {
            TsUtil.throwIllegalStateExceptionForNullCheck("No lifecycle owner exists");
            throw null;
        }
        lifecycle2.addObserver(this);
        lifecycle2.addObserver(this.contentCaptureManager);
        getViewTreeObserver().addOnGlobalLayoutListener(this.globalLayoutListener);
        getViewTreeObserver().addOnScrollChangedListener(this.scrollChangedListener);
        getViewTreeObserver().addOnTouchModeChangeListener(this.touchModeChangeListener);
        if (Build.VERSION.SDK_INT >= 31) {
            AndroidComposeViewTranslationCallbackS.INSTANCE.setViewTranslationCallback(this);
        }
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        SessionMutex$Session sessionMutex$Session = (SessionMutex$Session) this.textInputSessionMutex.get();
        AndroidPlatformTextInputSession androidPlatformTextInputSession = (AndroidPlatformTextInputSession) (sessionMutex$Session != null ? sessionMutex$Session.value : null);
        if (androidPlatformTextInputSession == null) {
            return this.legacyTextInputServiceAndroid.editorHasFocus;
        }
        SessionMutex$Session sessionMutex$Session2 = (SessionMutex$Session) androidPlatformTextInputSession.methodSessionMutex.get();
        InputMethodSession inputMethodSession = (InputMethodSession) (sessionMutex$Session2 != null ? sessionMutex$Session2.value : null);
        return inputMethodSession != null && (inputMethodSession.disposed ^ true);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setDensity(MathHelpersKt.Density(getContext()));
        int i = Build.VERSION.SDK_INT;
        if ((i >= 31 ? configuration.fontWeightAdjustment : 0) != this.currentFontWeightAdjustment) {
            this.currentFontWeightAdjustment = i >= 31 ? configuration.fontWeightAdjustment : 0;
            setFontFamilyResolver(FragmentManager$FragmentIntentSenderContract.createFontFamilyResolver(getContext()));
        }
        this.configurationChangeObserver.invoke(configuration);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0033, code lost:
    
        if (r6 != false) goto L14;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i = 9;
        SessionMutex$Session sessionMutex$Session = (SessionMutex$Session) this.textInputSessionMutex.get();
        InputConnection inputConnection = null;
        AndroidPlatformTextInputSession androidPlatformTextInputSession = (AndroidPlatformTextInputSession) (sessionMutex$Session != null ? sessionMutex$Session.value : null);
        if (androidPlatformTextInputSession != null) {
            SessionMutex$Session sessionMutex$Session2 = (SessionMutex$Session) androidPlatformTextInputSession.methodSessionMutex.get();
            InputMethodSession inputMethodSession = (InputMethodSession) (sessionMutex$Session2 != null ? sessionMutex$Session2.value : null);
            if (inputMethodSession != null) {
                synchronized (inputMethodSession.lock) {
                    if (!inputMethodSession.disposed) {
                        RecordingInputConnection createInputConnection = inputMethodSession.request.createInputConnection(editorInfo);
                        AbstractMap$toString$1 abstractMap$toString$1 = new AbstractMap$toString$1(i, inputMethodSession);
                        inputConnection = Build.VERSION.SDK_INT >= 34 ? new NullableInputConnectionWrapperApi34(createInputConnection, abstractMap$toString$1) : new NullableInputConnectionWrapperApi25(createInputConnection, abstractMap$toString$1);
                        inputMethodSession.connections.add(new WeakReference(inputConnection));
                    }
                }
            }
            return inputConnection;
        }
        TextInputServiceAndroid textInputServiceAndroid = this.legacyTextInputServiceAndroid;
        if (!textInputServiceAndroid.editorHasFocus) {
            return null;
        }
        ImeOptions imeOptions = textInputServiceAndroid.imeOptions;
        TextFieldValue textFieldValue = textInputServiceAndroid.state;
        int i2 = imeOptions.imeAction;
        boolean m541equalsimpl0 = ImeAction.m541equalsimpl0(i2, 1);
        boolean z = imeOptions.singleLine;
        int i3 = 0;
        if (!m541equalsimpl0) {
            if (ImeAction.m541equalsimpl0(i2, 0)) {
                i3 = 1;
            } else if (ImeAction.m541equalsimpl0(i2, 2)) {
                i3 = 2;
            } else if (ImeAction.m541equalsimpl0(i2, 6)) {
                i3 = 5;
            } else if (ImeAction.m541equalsimpl0(i2, 5)) {
                i3 = 7;
            } else if (ImeAction.m541equalsimpl0(i2, 3)) {
                i3 = 3;
            } else if (ImeAction.m541equalsimpl0(i2, 4)) {
                i3 = 4;
            } else {
                if (!ImeAction.m541equalsimpl0(i2, 7)) {
                    throw new IllegalStateException("invalid ImeAction");
                }
                i3 = 6;
            }
            editorInfo.imeOptions = i3;
            int i4 = imeOptions.keyboardType;
            if (KeyboardType.m545equalsimpl0(i4, 1)) {
                editorInfo.inputType = 1;
            } else if (KeyboardType.m545equalsimpl0(i4, 2)) {
                editorInfo.inputType = 1;
                editorInfo.imeOptions |= Integer.MIN_VALUE;
            } else if (KeyboardType.m545equalsimpl0(i4, 3)) {
                editorInfo.inputType = 2;
            } else if (KeyboardType.m545equalsimpl0(i4, 4)) {
                editorInfo.inputType = 3;
            } else if (KeyboardType.m545equalsimpl0(i4, 5)) {
                editorInfo.inputType = 17;
            } else if (KeyboardType.m545equalsimpl0(i4, 6)) {
                editorInfo.inputType = 33;
            } else if (KeyboardType.m545equalsimpl0(i4, 7)) {
                editorInfo.inputType = 129;
            } else if (KeyboardType.m545equalsimpl0(i4, 8)) {
                editorInfo.inputType = 18;
            } else {
                if (!KeyboardType.m545equalsimpl0(i4, 9)) {
                    throw new IllegalStateException("Invalid Keyboard Type");
                }
                editorInfo.inputType = 8194;
            }
            if (!z) {
                int i5 = editorInfo.inputType;
                if ((i5 & 1) == 1) {
                    editorInfo.inputType = i5 | 131072;
                    if (ImeAction.m541equalsimpl0(imeOptions.imeAction, 1)) {
                        editorInfo.imeOptions |= 1073741824;
                    }
                }
            }
            if ((editorInfo.inputType & 1) == 1) {
                int i6 = imeOptions.capitalization;
                if (KeyboardCapitalization.m543equalsimpl0(i6, 1)) {
                    editorInfo.inputType |= 4096;
                } else if (KeyboardCapitalization.m543equalsimpl0(i6, 2)) {
                    editorInfo.inputType |= 8192;
                } else if (KeyboardCapitalization.m543equalsimpl0(i6, 3)) {
                    editorInfo.inputType |= 16384;
                }
                if (imeOptions.autoCorrect) {
                    editorInfo.inputType |= 32768;
                }
            }
            long j = textFieldValue.selection;
            int i7 = TextRange.$r8$clinit;
            editorInfo.initialSelStart = (int) (j >> 32);
            editorInfo.initialSelEnd = (int) (j & 4294967295L);
            androidx.tracing.Trace.setInitialSurroundingText(editorInfo, textFieldValue.annotatedString.text);
            editorInfo.imeOptions |= 33554432;
            if (EmojiCompat.isConfigured()) {
                EmojiCompat.get().updateEditorInfo(editorInfo);
            }
            androidx.compose.ui.text.input.RecordingInputConnection recordingInputConnection = new androidx.compose.ui.text.input.RecordingInputConnection(textInputServiceAndroid.state, new DrawResult(textInputServiceAndroid), textInputServiceAndroid.imeOptions.autoCorrect);
            textInputServiceAndroid.ics.add(new WeakReference(recordingInputConnection));
            return recordingInputConnection;
        }
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        AndroidContentCaptureManager androidContentCaptureManager = this.contentCaptureManager;
        androidContentCaptureManager.getClass();
        AndroidContentCaptureManager.ViewTranslationHelperMethods.INSTANCE.onCreateVirtualViewTranslationRequests(androidContentCaptureManager, jArr, iArr, consumer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        SnapshotStateObserver snapshotStateObserver = getSnapshotObserver().observer;
        Snapshot$Companion$$ExternalSyntheticLambda0 snapshot$Companion$$ExternalSyntheticLambda0 = snapshotStateObserver.applyUnsubscribe;
        if (snapshot$Companion$$ExternalSyntheticLambda0 != null) {
            snapshot$Companion$$ExternalSyntheticLambda0.dispose();
        }
        snapshotStateObserver.clear();
        ViewTreeOwners viewTreeOwners = getViewTreeOwners();
        Lifecycle lifecycle = viewTreeOwners != null ? viewTreeOwners.lifecycleOwner.getLifecycle() : null;
        if (lifecycle == null) {
            TsUtil.throwIllegalStateExceptionForNullCheck("No lifecycle owner exists");
            throw null;
        }
        lifecycle.removeObserver(this.contentCaptureManager);
        lifecycle.removeObserver(this);
        AndroidAutofill androidAutofill = this._autofill;
        if (androidAutofill != null) {
            AutofillCallback.INSTANCE.unregister(androidAutofill);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.globalLayoutListener);
        getViewTreeObserver().removeOnScrollChangedListener(this.scrollChangedListener);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.touchModeChangeListener);
        if (Build.VERSION.SDK_INT >= 31) {
            AndroidComposeViewTranslationCallbackS.INSTANCE.clearViewTranslationCallback(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    public final void onEndApplyChanges() {
        if (this.observationClearRequested) {
            SnapshotStateObserver snapshotStateObserver = getSnapshotObserver().observer;
            synchronized (snapshotStateObserver.observedScopeMaps) {
                try {
                    MutableVector mutableVector = snapshotStateObserver.observedScopeMaps;
                    int i = mutableVector.size;
                    int i2 = 0;
                    for (int i3 = 0; i3 < i; i3++) {
                        SnapshotStateObserver.ObservedScopeMap observedScopeMap = (SnapshotStateObserver.ObservedScopeMap) mutableVector.content[i3];
                        observedScopeMap.removeScopeIf();
                        if (!(observedScopeMap.scopeToValues._size != 0)) {
                            i2++;
                        } else if (i2 > 0) {
                            Object[] objArr = mutableVector.content;
                            objArr[i3 - i2] = objArr[i3];
                        }
                    }
                    int i4 = i - i2;
                    ArraysKt.fill(mutableVector.content, i4, i);
                    mutableVector.size = i4;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.observationClearRequested = false;
        }
        AndroidViewsHandler androidViewsHandler = this._androidViewsHandler;
        if (androidViewsHandler != null) {
            clearChildInvalidObservations(androidViewsHandler);
        }
        while (this.endApplyChangesListeners.isNotEmpty()) {
            int i5 = this.endApplyChangesListeners.size;
            for (int i6 = 0; i6 < i5; i6++) {
                Object[] objArr2 = this.endApplyChangesListeners.content;
                Function0 function0 = (Function0) objArr2[i6];
                objArr2[i6] = null;
                if (function0 != null) {
                    function0.invoke();
                }
            }
            this.endApplyChangesListeners.removeRange(0, i5);
        }
    }

    public final Rect onFetchFocusRect() {
        if (isFocused()) {
            FocusTargetNode findActiveFocusNode = FocusTraversalKt.findActiveFocusNode(((FocusOwnerImpl) getFocusOwner()).rootFocusNode);
            if (findActiveFocusNode != null) {
                return FocusTraversalKt.focusRect(findActiveFocusNode);
            }
            return null;
        }
        View findFocus = findFocus();
        if (findFocus != null) {
            return FocusTraversalKt.calculateBoundingRect(findFocus);
        }
        return null;
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, android.graphics.Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z || hasFocus()) {
            return;
        }
        FocusOwnerImpl focusOwnerImpl = (FocusOwnerImpl) getFocusOwner();
        zzr zzrVar = focusOwnerImpl.focusTransactionManager;
        boolean z2 = zzrVar.zzc;
        FocusTargetNode focusTargetNode = focusOwnerImpl.rootFocusNode;
        if (z2) {
            FocusTraversalKt.clearFocus(focusTargetNode, true, true);
            return;
        }
        try {
            zzrVar.zzc = true;
            FocusTraversalKt.clearFocus(focusTargetNode, true, true);
        } finally {
            zzr.access$commitTransaction(zzrVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.measureAndLayoutDelegate.measureAndLayout(this.resendMotionEventOnLayout);
        this.onMeasureConstraints = null;
        updatePositionCacheAndDispatch();
        if (this._androidViewsHandler != null) {
            getAndroidViewsHandler$ui_release().layout(0, 0, i3 - i, i4 - i2);
        }
    }

    public final void onLayoutChange(LayoutNode layoutNode) {
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = this.composeAccessibilityDelegate;
        androidComposeViewAccessibilityDelegateCompat.currentSemanticsNodesInvalidated = true;
        if (androidComposeViewAccessibilityDelegateCompat.isEnabled$ui_release()) {
            androidComposeViewAccessibilityDelegateCompat.notifySubtreeAccessibilityStateChangedIfNeeded(layoutNode);
        }
        AndroidContentCaptureManager androidContentCaptureManager = this.contentCaptureManager;
        androidContentCaptureManager.currentSemanticsNodesInvalidated = true;
        if (androidContentCaptureManager.isEnabled$ui_release() && androidContentCaptureManager.subtreeChangedLayoutNodes.add(layoutNode)) {
            androidContentCaptureManager.boundsUpdateChannel.mo743trySendJP2dKIU(Unit.INSTANCE);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        MeasureAndLayoutDelegate measureAndLayoutDelegate = this.measureAndLayoutDelegate;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                invalidateLayoutNodeMeasurement(getRoot());
            }
            long m485convertMeasureSpecI7RO_PI = m485convertMeasureSpecI7RO_PI(i);
            int i3 = (int) (m485convertMeasureSpecI7RO_PI >>> 32);
            int i4 = (int) (m485convertMeasureSpecI7RO_PI & 4294967295L);
            long m485convertMeasureSpecI7RO_PI2 = m485convertMeasureSpecI7RO_PI(i2);
            int i5 = (int) (4294967295L & m485convertMeasureSpecI7RO_PI2);
            int min = Math.min((int) (m485convertMeasureSpecI7RO_PI2 >>> 32), 262142);
            int i6 = Integer.MAX_VALUE;
            int min2 = i5 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i5, 262142);
            int access$maxAllowedForSize = MathKt.access$maxAllowedForSize(min2 == Integer.MAX_VALUE ? min : min2);
            if (i4 != Integer.MAX_VALUE) {
                i6 = Math.min(access$maxAllowedForSize, i4);
            }
            long Constraints = MathKt.Constraints(Math.min(access$maxAllowedForSize, i3), i6, min, min2);
            Constraints constraints = this.onMeasureConstraints;
            if (constraints == null) {
                this.onMeasureConstraints = new Constraints(Constraints);
                this.wasMeasuredWithMultipleConstraints = false;
            } else if (!Constraints.m559equalsimpl0(constraints.value, Constraints)) {
                this.wasMeasuredWithMultipleConstraints = true;
            }
            measureAndLayoutDelegate.m456updateRootConstraintsBRTryo0(Constraints);
            measureAndLayoutDelegate.measureOnly();
            setMeasuredDimension(getRoot().layoutDelegate.measurePassDelegate.width, getRoot().layoutDelegate.measurePassDelegate.height);
            if (this._androidViewsHandler != null) {
                getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(getRoot().layoutDelegate.measurePassDelegate.width, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().layoutDelegate.measurePassDelegate.height, 1073741824));
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i) {
        AndroidAutofill androidAutofill;
        if (viewStructure == null || (androidAutofill = this._autofill) == null) {
            return;
        }
        AutofillApi23Helper autofillApi23Helper = AutofillApi23Helper.INSTANCE;
        AutofillTree autofillTree = androidAutofill.autofillTree;
        int addChildCount = autofillApi23Helper.addChildCount(viewStructure, autofillTree.children.size());
        for (Map.Entry entry : autofillTree.children.entrySet()) {
            int intValue = ((Number) entry.getKey()).intValue();
            if (entry.getValue() != null) {
                throw new ClassCastException();
            }
            ViewStructure newChild = autofillApi23Helper.newChild(viewStructure, addChildCount);
            if (newChild != null) {
                AutofillApi26Helper autofillApi26Helper = AutofillApi26Helper.INSTANCE;
                AutofillId autofillId = autofillApi26Helper.getAutofillId(viewStructure);
                Intrinsics.checkNotNull(autofillId);
                autofillApi26Helper.setAutofillId(newChild, autofillId, intValue);
                autofillApi23Helper.setId(newChild, intValue, androidAutofill.view.getContext().getPackageName(), null, null);
                autofillApi26Helper.setAutofillType(newChild, 1);
                throw null;
            }
            addChildCount++;
        }
    }

    public final void onRequestMeasure(LayoutNode layoutNode, boolean z, boolean z2, boolean z3) {
        LayoutNode parent$ui_release;
        LayoutNode parent$ui_release2;
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate;
        LookaheadAlignmentLines lookaheadAlignmentLines;
        MeasureAndLayoutDelegate measureAndLayoutDelegate = this.measureAndLayoutDelegate;
        if (!z) {
            if (measureAndLayoutDelegate.requestRemeasure(layoutNode, z2) && z3) {
                scheduleMeasureAndLayout(layoutNode);
                return;
            }
            return;
        }
        measureAndLayoutDelegate.getClass();
        if (layoutNode.lookaheadRoot == null) {
            TsUtil.throwIllegalStateException("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
            throw null;
        }
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.layoutDelegate;
        int ordinal = Transition$$ExternalSyntheticOutline0.ordinal(layoutNodeLayoutDelegate.layoutState);
        if (ordinal != 0) {
            if (ordinal == 1) {
                return;
            }
            if (ordinal != 2 && ordinal != 3) {
                if (ordinal != 4) {
                    throw new HttpException();
                }
                if (!layoutNodeLayoutDelegate.lookaheadMeasurePending || z2) {
                    layoutNodeLayoutDelegate.lookaheadMeasurePending = true;
                    layoutNodeLayoutDelegate.measurePending = true;
                    if (layoutNode.isDeactivated) {
                        return;
                    }
                    boolean areEqual = Intrinsics.areEqual(layoutNode.isPlacedInLookahead(), Boolean.TRUE);
                    LoaderManagerImpl loaderManagerImpl = measureAndLayoutDelegate.relayoutNodes;
                    if ((areEqual || (layoutNodeLayoutDelegate.lookaheadMeasurePending && (layoutNode.getMeasuredByParentInLookahead$ui_release() == 1 || !((lookaheadPassDelegate = layoutNodeLayoutDelegate.lookaheadPassDelegate) == null || (lookaheadAlignmentLines = lookaheadPassDelegate.alignmentLines) == null || !lookaheadAlignmentLines.getRequired$ui_release())))) && ((parent$ui_release = layoutNode.getParent$ui_release()) == null || !parent$ui_release.layoutDelegate.lookaheadMeasurePending)) {
                        loaderManagerImpl.add(layoutNode, true);
                    } else if ((layoutNode.isPlaced() || MeasureAndLayoutDelegate.getCanAffectParent(layoutNode)) && ((parent$ui_release2 = layoutNode.getParent$ui_release()) == null || !parent$ui_release2.layoutDelegate.measurePending)) {
                        loaderManagerImpl.add(layoutNode, false);
                    }
                    if (measureAndLayoutDelegate.duringFullMeasureLayoutPass || !z3) {
                        return;
                    }
                    scheduleMeasureAndLayout(layoutNode);
                    return;
                }
                return;
            }
        }
        measureAndLayoutDelegate.postponedMeasureRequests.add(new MeasureAndLayoutDelegate.PostponedRequest(layoutNode, true, z2));
    }

    public final void onRequestRelayout(LayoutNode layoutNode, boolean z, boolean z2) {
        MeasureAndLayoutDelegate measureAndLayoutDelegate = this.measureAndLayoutDelegate;
        if (!z) {
            measureAndLayoutDelegate.getClass();
            int ordinal = Transition$$ExternalSyntheticOutline0.ordinal(layoutNode.layoutDelegate.layoutState);
            if (ordinal == 0 || ordinal == 1 || ordinal == 2 || ordinal == 3) {
                return;
            }
            if (ordinal != 4) {
                throw new HttpException();
            }
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.layoutDelegate;
            if (!z2 && layoutNode.isPlaced() == layoutNodeLayoutDelegate.measurePassDelegate.isPlacedByParent && (layoutNodeLayoutDelegate.measurePending || layoutNodeLayoutDelegate.layoutPending)) {
                return;
            }
            layoutNodeLayoutDelegate.layoutPending = true;
            layoutNodeLayoutDelegate.layoutPendingForAlignment = true;
            if (!layoutNode.isDeactivated && layoutNodeLayoutDelegate.measurePassDelegate.isPlacedByParent) {
                LayoutNode parent$ui_release = layoutNode.getParent$ui_release();
                if ((parent$ui_release == null || !parent$ui_release.layoutDelegate.layoutPending) && (parent$ui_release == null || !parent$ui_release.layoutDelegate.measurePending)) {
                    measureAndLayoutDelegate.relayoutNodes.add(layoutNode, false);
                }
                if (measureAndLayoutDelegate.duringFullMeasureLayoutPass) {
                    return;
                }
                scheduleMeasureAndLayout(null);
                return;
            }
            return;
        }
        measureAndLayoutDelegate.getClass();
        int ordinal2 = Transition$$ExternalSyntheticOutline0.ordinal(layoutNode.layoutDelegate.layoutState);
        if (ordinal2 != 0) {
            if (ordinal2 == 1) {
                return;
            }
            if (ordinal2 != 2) {
                if (ordinal2 == 3) {
                    return;
                }
                if (ordinal2 != 4) {
                    throw new HttpException();
                }
            }
        }
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate2 = layoutNode.layoutDelegate;
        if ((layoutNodeLayoutDelegate2.lookaheadMeasurePending || layoutNodeLayoutDelegate2.lookaheadLayoutPending) && !z2) {
            return;
        }
        layoutNodeLayoutDelegate2.lookaheadLayoutPending = true;
        layoutNodeLayoutDelegate2.lookaheadLayoutPendingForAlignment = true;
        layoutNodeLayoutDelegate2.layoutPending = true;
        layoutNodeLayoutDelegate2.layoutPendingForAlignment = true;
        if (layoutNode.isDeactivated) {
            return;
        }
        LayoutNode parent$ui_release2 = layoutNode.getParent$ui_release();
        boolean areEqual = Intrinsics.areEqual(layoutNode.isPlacedInLookahead(), Boolean.TRUE);
        LoaderManagerImpl loaderManagerImpl = measureAndLayoutDelegate.relayoutNodes;
        if (areEqual && ((parent$ui_release2 == null || !parent$ui_release2.layoutDelegate.lookaheadMeasurePending) && (parent$ui_release2 == null || !parent$ui_release2.layoutDelegate.lookaheadLayoutPending))) {
            loaderManagerImpl.add(layoutNode, true);
        } else if (layoutNode.isPlaced() && ((parent$ui_release2 == null || !parent$ui_release2.layoutDelegate.layoutPending) && (parent$ui_release2 == null || !parent$ui_release2.layoutDelegate.measurePending))) {
            loaderManagerImpl.add(layoutNode, false);
        }
        if (measureAndLayoutDelegate.duringFullMeasureLayoutPass) {
            return;
        }
        scheduleMeasureAndLayout(null);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner lifecycleOwner) {
        setShowLayoutBounds(AndroidFontResourceLoader.access$getIsShowingLayoutBounds());
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        if (this.superclassInitComplete) {
            LayoutDirection layoutDirection = LayoutDirection.Ltr;
            LayoutDirection layoutDirection2 = i != 0 ? i != 1 ? null : LayoutDirection.Rtl : layoutDirection;
            if (layoutDirection2 != null) {
                layoutDirection = layoutDirection2;
            }
            setLayoutDirection(layoutDirection);
        }
    }

    @Override // android.view.View
    public final void onScrollCaptureSearch(android.graphics.Rect rect, Point point, Consumer consumer) {
        ScrollCapture scrollCapture;
        if (Build.VERSION.SDK_INT < 31 || (scrollCapture = this.scrollCapture) == null) {
            return;
        }
        scrollCapture.onScrollCaptureSearch(this, getSemanticsOwner(), getCoroutineContext(), consumer);
    }

    public final void onSemanticsChange() {
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = this.composeAccessibilityDelegate;
        androidComposeViewAccessibilityDelegateCompat.currentSemanticsNodesInvalidated = true;
        if (androidComposeViewAccessibilityDelegateCompat.isEnabled$ui_release() && !androidComposeViewAccessibilityDelegateCompat.checkingForSemanticsChanges) {
            androidComposeViewAccessibilityDelegateCompat.checkingForSemanticsChanges = true;
            androidComposeViewAccessibilityDelegateCompat.handler.post(androidComposeViewAccessibilityDelegateCompat.semanticsChangeChecker);
        }
        AndroidContentCaptureManager androidContentCaptureManager = this.contentCaptureManager;
        androidContentCaptureManager.currentSemanticsNodesInvalidated = true;
        if (!androidContentCaptureManager.isEnabled$ui_release() || androidContentCaptureManager.checkingForSemanticsChanges) {
            return;
        }
        androidContentCaptureManager.checkingForSemanticsChanges = true;
        androidContentCaptureManager.handler.post(androidContentCaptureManager.contentCaptureChangeChecker);
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        AndroidContentCaptureManager androidContentCaptureManager = this.contentCaptureManager;
        androidContentCaptureManager.getClass();
        AndroidContentCaptureManager.ViewTranslationHelperMethods.INSTANCE.onVirtualViewTranslationResponses(androidContentCaptureManager, longSparseArray);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        boolean access$getIsShowingLayoutBounds;
        this._windowInfo._isWindowFocused.setValue(Boolean.valueOf(z));
        this.keyboardModifiersRequireUpdate = true;
        super.onWindowFocusChanged(z);
        if (!z || getShowLayoutBounds() == (access$getIsShowingLayoutBounds = AndroidFontResourceLoader.access$getIsShowingLayoutBounds())) {
            return;
        }
        setShowLayoutBounds(access$getIsShowingLayoutBounds);
        invalidateLayers(getRoot());
    }

    public final void recalculateWindowPosition() {
        if (this.forceUseMatrixCache) {
            return;
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (currentAnimationTimeMillis != this.lastMatrixRecalculationAnimationTime) {
            this.lastMatrixRecalculationAnimationTime = currentAnimationTimeMillis;
            CalculateMatrixToWindowApi29 calculateMatrixToWindowApi29 = this.matrixToWindow;
            float[] fArr = this.viewToWindowMatrix;
            calculateMatrixToWindowApi29.m494calculateMatrixToWindowEL8BTi8(this, fArr);
            InvertMatrixKt.m498invertToJiSxe2E(fArr, this.windowToViewMatrix);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            int[] iArr = this.tmpPositionArray;
            view.getLocationOnScreen(iArr);
            float f = iArr[0];
            float f2 = iArr[1];
            view.getLocationInWindow(iArr);
            this.windowPosition = TsUtil.Offset(f - iArr[0], f2 - iArr[1]);
        }
    }

    public final void recycle$ui_release(OwnedLayer ownedLayer) {
        LoaderManagerImpl loaderManagerImpl;
        Reference poll;
        MutableVector mutableVector;
        if (this.viewLayersContainer != null) {
            PopupLayout.AnonymousClass2 anonymousClass2 = ViewLayer.OutlineProvider;
        }
        do {
            loaderManagerImpl = this.layerCache;
            poll = ((ReferenceQueue) loaderManagerImpl.mLoaderViewModel).poll();
            mutableVector = (MutableVector) loaderManagerImpl.mLifecycleOwner;
            if (poll != null) {
                mutableVector.remove(poll);
            }
        } while (poll != null);
        mutableVector.add(new WeakReference(ownedLayer, (ReferenceQueue) loaderManagerImpl.mLoaderViewModel));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, android.graphics.Rect rect) {
        if (isFocused()) {
            return true;
        }
        int ordinal = ((FocusOwnerImpl) getFocusOwner()).rootFocusNode.getFocusState().ordinal();
        if (ordinal == 0 || ordinal == 1 || ordinal == 2) {
            return super.requestFocus(i, rect);
        }
        if (ordinal != 3) {
            throw new HttpException();
        }
        FocusDirection focusDirection = FocusTraversalKt.toFocusDirection(i);
        int i2 = focusDirection != null ? focusDirection.value : 7;
        Boolean m258focusSearchULY8qGw = ((FocusOwnerImpl) getFocusOwner()).m258focusSearchULY8qGw(i2, rect != null ? new Rect(rect.left, rect.top, rect.right, rect.bottom) : null, new FocusOwnerImpl$takeFocus$1(i2, 1));
        if (m258focusSearchULY8qGw != null) {
            return m258focusSearchULY8qGw.booleanValue();
        }
        return false;
    }

    public final void scheduleMeasureAndLayout(LayoutNode layoutNode) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (layoutNode != null) {
            while (layoutNode != null && layoutNode.layoutDelegate.measurePassDelegate.measuredByParent == 1) {
                if (!this.wasMeasuredWithMultipleConstraints) {
                    LayoutNode parent$ui_release = layoutNode.getParent$ui_release();
                    if (parent$ui_release == null) {
                        break;
                    }
                    long j = ((InnerNodeCoordinator) parent$ui_release.nodes.innerCoordinator).measurementConstraints;
                    if (Constraints.m563getHasFixedWidthimpl(j) && Constraints.m562getHasFixedHeightimpl(j)) {
                        break;
                    }
                }
                layoutNode = layoutNode.getParent$ui_release();
            }
            if (layoutNode == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    /* renamed from: screenToLocal-MK-Hz9U, reason: not valid java name */
    public final long m489screenToLocalMKHz9U(long j) {
        recalculateWindowPosition();
        float m281getXimpl = Offset.m281getXimpl(j) - Offset.m281getXimpl(this.windowPosition);
        float m282getYimpl = Offset.m282getYimpl(j) - Offset.m282getYimpl(this.windowPosition);
        return Matrix.m341mapMKHz9U(TsUtil.Offset(m281getXimpl, m282getYimpl), this.windowToViewMatrix);
    }

    /* renamed from: sendMotionEvent-8iAsVTc, reason: not valid java name */
    public final int m490sendMotionEvent8iAsVTc(MotionEvent motionEvent) {
        Object obj;
        int i = 0;
        if (this.keyboardModifiersRequireUpdate) {
            this.keyboardModifiersRequireUpdate = false;
            int metaState = motionEvent.getMetaState();
            this._windowInfo.getClass();
            WindowInfoImpl.GlobalKeyboardModifiers.setValue(new PointerKeyboardModifiers(metaState));
        }
        MotionEventAdapter motionEventAdapter = this.motionEventAdapter;
        LoaderManagerImpl convertToPointerInputEvent$ui_release = motionEventAdapter.convertToPointerInputEvent$ui_release(motionEvent, this);
        zzw zzwVar = this.pointerInputEventProcessor;
        if (convertToPointerInputEvent$ui_release != null) {
            ArrayList arrayList = (ArrayList) convertToPointerInputEvent$ui_release.mLifecycleOwner;
            int size = arrayList.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i2 = size - 1;
                    obj = arrayList.get(size);
                    if (((PointerInputEventData) obj).down) {
                        break;
                    }
                    if (i2 < 0) {
                        break;
                    }
                    size = i2;
                }
            }
            obj = null;
            PointerInputEventData pointerInputEventData = (PointerInputEventData) obj;
            if (pointerInputEventData != null) {
                this.lastDownPointerPosition = pointerInputEventData.position;
            }
            i = zzwVar.m674processBIzXfog(convertToPointerInputEvent$ui_release, this, isInBounds(motionEvent));
            int actionMasked = motionEvent.getActionMasked();
            if ((actionMasked == 0 || actionMasked == 5) && (i & 1) == 0) {
                int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                motionEventAdapter.activeHoverIds.delete(pointerId);
                motionEventAdapter.motionEventToComposePointerIdMap.delete(pointerId);
            }
        } else {
            zzwVar.processCancel();
        }
        return i;
    }

    public final void sendSimulatedEvent(MotionEvent motionEvent, int i, long j, boolean z) {
        int actionMasked = motionEvent.getActionMasked();
        int i2 = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                i2 = motionEvent.getActionIndex();
            }
        } else if (i != 9 && i != 10) {
            i2 = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (i2 >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i3 = 0; i3 < pointerCount; i3++) {
            pointerPropertiesArr[i3] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i4 = 0; i4 < pointerCount; i4++) {
            pointerCoordsArr[i4] = new MotionEvent.PointerCoords();
        }
        int i5 = 0;
        while (i5 < pointerCount) {
            int i6 = ((i2 < 0 || i5 < i2) ? 0 : 1) + i5;
            motionEvent.getPointerProperties(i6, pointerPropertiesArr[i5]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i5];
            motionEvent.getPointerCoords(i6, pointerCoords);
            long m487localToScreenMKHz9U = m487localToScreenMKHz9U(TsUtil.Offset(pointerCoords.x, pointerCoords.y));
            pointerCoords.x = Offset.m281getXimpl(m487localToScreenMKHz9U);
            pointerCoords.y = Offset.m282getYimpl(m487localToScreenMKHz9U);
            i5++;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j : motionEvent.getDownTime(), j, i, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        LoaderManagerImpl convertToPointerInputEvent$ui_release = this.motionEventAdapter.convertToPointerInputEvent$ui_release(obtain, this);
        Intrinsics.checkNotNull(convertToPointerInputEvent$ui_release);
        this.pointerInputEventProcessor.m674processBIzXfog(convertToPointerInputEvent$ui_release, this, true);
        obtain.recycle();
    }

    public void setAccessibilityEventBatchIntervalMillis(long j) {
        this.composeAccessibilityDelegate.SendRecurringAccessibilityEventsIntervalMillis = j;
    }

    public final void setConfigurationChangeObserver(Function1 function1) {
        this.configurationChangeObserver = function1;
    }

    public final void setContentCaptureManager$ui_release(AndroidContentCaptureManager androidContentCaptureManager) {
        this.contentCaptureManager = androidContentCaptureManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public void setCoroutineContext(CoroutineContext coroutineContext) {
        int i;
        int i2;
        this.coroutineContext = coroutineContext;
        Modifier.Node node = (Modifier.Node) getRoot().nodes.head;
        if (node instanceof SuspendingPointerInputModifierNodeImpl) {
            ((SuspendingPointerInputModifierNodeImpl) node).resetPointerInputHandler();
        }
        Modifier.Node node2 = node.node;
        if (!node2.isAttached) {
            TsUtil.throwIllegalStateException("visitSubtree called on an unattached node");
            throw null;
        }
        Modifier.Node node3 = node2.child;
        LayoutNode requireLayoutNode = Snake.requireLayoutNode(node);
        int[] iArr = new int[16];
        MutableVector[] mutableVectorArr = new MutableVector[16];
        int i3 = 0;
        while (requireLayoutNode != null) {
            if (node3 == null) {
                node3 = (Modifier.Node) requireLayoutNode.nodes.head;
            }
            if ((node3.aggregateChildKindSet & 16) != 0) {
                while (node3 != null) {
                    if ((node3.kindSet & 16) != 0) {
                        DelegatingNode delegatingNode = node3;
                        ?? r8 = 0;
                        while (delegatingNode != 0) {
                            if (delegatingNode instanceof PointerInputModifierNode) {
                                PointerInputModifierNode pointerInputModifierNode = (PointerInputModifierNode) delegatingNode;
                                if (pointerInputModifierNode instanceof SuspendingPointerInputModifierNodeImpl) {
                                    ((SuspendingPointerInputModifierNodeImpl) pointerInputModifierNode).resetPointerInputHandler();
                                }
                            } else if ((delegatingNode.kindSet & 16) != 0 && (delegatingNode instanceof DelegatingNode)) {
                                Modifier.Node node4 = delegatingNode.delegate;
                                int i4 = 0;
                                delegatingNode = delegatingNode;
                                r8 = r8;
                                while (node4 != null) {
                                    if ((node4.kindSet & 16) != 0) {
                                        i4++;
                                        r8 = r8;
                                        if (i4 == 1) {
                                            delegatingNode = node4;
                                        } else {
                                            if (r8 == 0) {
                                                r8 = new MutableVector(new Modifier.Node[16]);
                                            }
                                            if (delegatingNode != 0) {
                                                r8.add(delegatingNode);
                                                delegatingNode = 0;
                                            }
                                            r8.add(node4);
                                        }
                                    }
                                    node4 = node4.child;
                                    delegatingNode = delegatingNode;
                                    r8 = r8;
                                }
                                if (i4 == 1) {
                                }
                            }
                            delegatingNode = Snake.access$pop(r8);
                        }
                    }
                    node3 = node3.child;
                }
            }
            MutableVector mutableVector = requireLayoutNode.get_children$ui_release();
            if (!mutableVector.isEmpty()) {
                if (i3 >= iArr.length) {
                    iArr = Arrays.copyOf(iArr, iArr.length * 2);
                    Intrinsics.checkNotNullExpressionValue(iArr, "copyOf(this, newSize)");
                    Object[] copyOf = Arrays.copyOf(mutableVectorArr, mutableVectorArr.length * 2);
                    Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(this, newSize)");
                    mutableVectorArr = (MutableVector[]) copyOf;
                }
                iArr[i3] = mutableVector.size - 1;
                mutableVectorArr[i3] = mutableVector;
                i3++;
            }
            if (i3 <= 0 || (i2 = iArr[i3 - 1]) < 0) {
                requireLayoutNode = null;
            } else {
                if (i3 <= 0) {
                    throw new IllegalStateException("Cannot call pop() on an empty stack. Guard with a call to isNotEmpty()");
                }
                MutableVector mutableVector2 = mutableVectorArr[i];
                Intrinsics.checkNotNull(mutableVector2);
                if (i2 > 0) {
                    iArr[i] = iArr[i] - 1;
                } else if (i2 == 0) {
                    mutableVectorArr[i] = null;
                    i3--;
                }
                requireLayoutNode = (LayoutNode) mutableVector2.content[i2];
            }
            node3 = null;
        }
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long j) {
        this.lastMatrixRecalculationAnimationTime = j;
    }

    public final void setOnViewTreeOwnersAvailable(Function1 function1) {
        ViewTreeOwners viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            function1.invoke(viewTreeOwners);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.onViewTreeOwnersAvailable = function1;
    }

    public void setShowLayoutBounds(boolean z) {
        this.showLayoutBounds = z;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void textInputSession(AndroidLegacyPlatformTextInputServiceAdapter$startInput$2 androidLegacyPlatformTextInputServiceAdapter$startInput$2, ContinuationImpl continuationImpl) {
        AndroidComposeView$textInputSession$1 androidComposeView$textInputSession$1;
        int i;
        if (continuationImpl instanceof AndroidComposeView$textInputSession$1) {
            androidComposeView$textInputSession$1 = (AndroidComposeView$textInputSession$1) continuationImpl;
            int i2 = androidComposeView$textInputSession$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                androidComposeView$textInputSession$1.label = i2 - Integer.MIN_VALUE;
                Object obj = androidComposeView$textInputSession$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = androidComposeView$textInputSession$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    AtomicReference atomicReference = this.textInputSessionMutex;
                    AndroidComposeView$keyInputModifier$1 androidComposeView$keyInputModifier$1 = new AndroidComposeView$keyInputModifier$1(this, 2);
                    androidComposeView$textInputSession$1.label = 1;
                    if (JobKt.coroutineScope(new SessionMutex$withSessionCancellingPrevious$2(androidComposeView$keyInputModifier$1, atomicReference, androidLegacyPlatformTextInputServiceAdapter$startInput$2, null), androidComposeView$textInputSession$1) == coroutineSingletons) {
                        return;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new HttpException();
            }
        }
        androidComposeView$textInputSession$1 = new AndroidComposeView$textInputSession$1(this, continuationImpl);
        Object obj2 = androidComposeView$textInputSession$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = androidComposeView$textInputSession$1.label;
        if (i != 0) {
        }
        throw new HttpException();
    }

    public final void updatePositionCacheAndDispatch() {
        int[] iArr = this.tmpPositionArray;
        getLocationOnScreen(iArr);
        long j = this.globalPosition;
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        boolean z = false;
        int i3 = iArr[0];
        if (i != i3 || i2 != iArr[1]) {
            this.globalPosition = TsUtil.IntOffset(i3, iArr[1]);
            if (i != Integer.MAX_VALUE && i2 != Integer.MAX_VALUE) {
                getRoot().layoutDelegate.measurePassDelegate.notifyChildrenUsingCoordinatesWhilePlacing();
                z = true;
            }
        }
        this.measureAndLayoutDelegate.dispatchOnPositionedCallbacks(z);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        Intrinsics.checkNotNull(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addViewInLayout(view, i, layoutParams, true);
    }

    public AndroidAccessibilityManager getAccessibilityManager() {
        return this.accessibilityManager;
    }

    /* renamed from: getClipboardManager, reason: merged with bridge method [inline-methods] */
    public AndroidClipboardManager m492getClipboardManager() {
        return this.clipboardManager;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        ViewGroup.LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
        generateDefaultLayoutParams.width = i;
        generateDefaultLayoutParams.height = i2;
        addViewInLayout(view, -1, generateDefaultLayoutParams, true);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i, layoutParams, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, -1, layoutParams, true);
    }
}
