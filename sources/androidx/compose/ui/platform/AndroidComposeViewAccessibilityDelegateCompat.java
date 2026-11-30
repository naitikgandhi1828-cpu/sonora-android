package androidx.compose.ui.platform;

import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.activity.ComponentDialog$$ExternalSyntheticLambda1;
import androidx.collection.ArraySet;
import androidx.collection.IntListKt;
import androidx.collection.IntObjectMapKt;
import androidx.collection.IntSetKt;
import androidx.collection.MutableIntIntMap;
import androidx.collection.MutableIntList;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableIntSet;
import androidx.collection.SparseArrayCompat;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FlowLayoutBuildingBlocks;
import androidx.compose.runtime.ComposerKt$$ExternalSyntheticLambda1;
import androidx.compose.runtime.Recomposer$performRecompose$1$1;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.ProgressBarRangeInfo;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.ScrollAxisRange;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.state.ToggleableState;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewKt$ancestors$1;
import androidx.core.view.WindowCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.extractor.ts.TsUtil;
import coil.ImageLoader$Builder;
import coil.network.HttpException;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.R;
import com.sonora.player.drive.DriveNameOrder;
import com.sonora.player.library.TrackSort$comparator$$inlined$thenBy$1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatRange;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator;
import kotlinx.coroutines.channels.ChannelKt;

/* loaded from: classes.dex */
public final class AndroidComposeViewAccessibilityDelegateCompat extends AccessibilityDelegateCompat {
    public static final MutableIntList AccessibilityActionsResourceIds;
    public final String ExtraDataTestTraversalAfterVal;
    public final String ExtraDataTestTraversalBeforeVal;
    public long SendRecurringAccessibilityEventsIntervalMillis;
    public int accessibilityCursorPosition;
    public final android.view.accessibility.AccessibilityManager accessibilityManager;
    public final SparseArrayCompat actionIdToLabel;
    public final BufferedChannel boundsUpdateChannel;
    public boolean checkingForSemanticsChanges;
    public MutableIntObjectMap currentSemanticsNodes;
    public boolean currentSemanticsNodesInvalidated;
    public AccessibilityNodeInfoCompat currentlyFocusedANI;
    public List enabledServices;
    public final AndroidComposeViewAccessibilityDelegateCompat$$ExternalSyntheticLambda2 enabledStateListener;
    public int focusedVirtualViewId;
    public final Handler handler;
    public final MutableIntIntMap idToAfterMap;
    public final MutableIntIntMap idToBeforeMap;
    public final SparseArrayCompat labelToActionId;
    public final LoaderManagerImpl nodeProvider;
    public final MutableIntSet paneDisplayed;
    public final MutableIntObjectMap pendingHorizontalScrollEvents;
    public FlowLayoutBuildingBlocks pendingTextTraversedEvent;
    public final MutableIntObjectMap pendingVerticalScrollEvents;
    public final MutableIntObjectMap previousSemanticsNodes;
    public SemanticsNodeCopy previousSemanticsRoot;
    public Integer previousTraversedNode;
    public final AndroidComposeViewAccessibilityDelegateCompat$onSendAccessibilityEvent$1 scheduleScrollEventIfNeededLambda;
    public final ArrayList scrollObservationScopes;
    public final ComponentDialog$$ExternalSyntheticLambda1 semanticsChangeChecker;
    public boolean sendingFocusAffectingEvent;
    public final ArraySet subtreeChangedLayoutNodes;
    public final AndroidComposeViewAccessibilityDelegateCompat$$ExternalSyntheticLambda3 touchExplorationStateListener;
    public final ImageLoader$Builder urlSpanCache;
    public final AndroidComposeView view;
    public int hoveredVirtualViewId = Integer.MIN_VALUE;
    public final AndroidComposeViewAccessibilityDelegateCompat$onSendAccessibilityEvent$1 onSendAccessibilityEvent = new AndroidComposeViewAccessibilityDelegateCompat$onSendAccessibilityEvent$1(this, 0);

    /* renamed from: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnAttachStateChangeListener {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass1(int i, Object obj) {
            this.$r8$classId = i;
            this.this$0 = obj;
        }

        private final void onViewAttachedToWindow$androidx$compose$ui$platform$ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$installFor$listener$1(View view) {
        }

        private final void onViewAttachedToWindow$androidx$compose$ui$platform$WindowRecomposerPolicy$createAndInstallWindowRecomposer$1(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = (AndroidComposeViewAccessibilityDelegateCompat) this.this$0;
                    android.view.accessibility.AccessibilityManager accessibilityManager = androidComposeViewAccessibilityDelegateCompat.accessibilityManager;
                    accessibilityManager.addAccessibilityStateChangeListener(androidComposeViewAccessibilityDelegateCompat.enabledStateListener);
                    accessibilityManager.addTouchExplorationStateChangeListener(androidComposeViewAccessibilityDelegateCompat.touchExplorationStateListener);
                    break;
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            boolean z;
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = (AndroidComposeViewAccessibilityDelegateCompat) this.this$0;
                    androidComposeViewAccessibilityDelegateCompat.handler.removeCallbacks(androidComposeViewAccessibilityDelegateCompat.semanticsChangeChecker);
                    android.view.accessibility.AccessibilityManager accessibilityManager = androidComposeViewAccessibilityDelegateCompat.accessibilityManager;
                    accessibilityManager.removeAccessibilityStateChangeListener(androidComposeViewAccessibilityDelegateCompat.enabledStateListener);
                    accessibilityManager.removeTouchExplorationStateChangeListener(androidComposeViewAccessibilityDelegateCompat.touchExplorationStateListener);
                    break;
                case 1:
                    AbstractComposeView abstractComposeView = (AbstractComposeView) this.this$0;
                    Intrinsics.checkNotNullParameter(abstractComposeView, "<this>");
                    Iterator it = SequencesKt.generateSequence(abstractComposeView.getParent(), ViewKt$ancestors$1.INSTANCE).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object obj = (ViewParent) it.next();
                            if (obj instanceof View) {
                                View view2 = (View) obj;
                                Intrinsics.checkNotNullParameter(view2, "<this>");
                                Object tag = view2.getTag(R.id.is_pooling_container_tag);
                                Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                                if (bool != null ? bool.booleanValue() : false) {
                                    z = true;
                                }
                            }
                        }
                    }
                    if (!z) {
                        abstractComposeView.disposeComposition();
                        break;
                    }
                    break;
                default:
                    view.removeOnAttachStateChangeListener(this);
                    ((StandaloneCoroutine) this.this$0).cancel(null);
                    break;
            }
        }
    }

    public abstract class Api24Impl {
        public static final void addSetProgressAction(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, SemanticsNode semanticsNode) {
            if (InvertMatrixKt.access$enabled(semanticsNode)) {
                Object obj = semanticsNode.unmergedConfig.props.get(SemanticsActions.SetProgress);
                if (obj == null) {
                    obj = null;
                }
                AccessibilityAction accessibilityAction = (AccessibilityAction) obj;
                if (accessibilityAction != null) {
                    accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(null, android.R.id.accessibilityActionSetProgress, accessibilityAction.label, null));
                }
            }
        }
    }

    public abstract class Api29Impl {
        public static final void addPageActions(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, SemanticsNode semanticsNode) {
            if (InvertMatrixKt.access$enabled(semanticsNode)) {
                SemanticsPropertyKey semanticsPropertyKey = SemanticsActions.PageUp;
                LinkedHashMap linkedHashMap = semanticsNode.unmergedConfig.props;
                Object obj = linkedHashMap.get(semanticsPropertyKey);
                if (obj == null) {
                    obj = null;
                }
                AccessibilityAction accessibilityAction = (AccessibilityAction) obj;
                if (accessibilityAction != null) {
                    accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(null, android.R.id.accessibilityActionPageUp, accessibilityAction.label, null));
                }
                Object obj2 = linkedHashMap.get(SemanticsActions.PageDown);
                if (obj2 == null) {
                    obj2 = null;
                }
                AccessibilityAction accessibilityAction2 = (AccessibilityAction) obj2;
                if (accessibilityAction2 != null) {
                    accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(null, android.R.id.accessibilityActionPageDown, accessibilityAction2.label, null));
                }
                Object obj3 = linkedHashMap.get(SemanticsActions.PageLeft);
                if (obj3 == null) {
                    obj3 = null;
                }
                AccessibilityAction accessibilityAction3 = (AccessibilityAction) obj3;
                if (accessibilityAction3 != null) {
                    accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(null, android.R.id.accessibilityActionPageLeft, accessibilityAction3.label, null));
                }
                Object obj4 = linkedHashMap.get(SemanticsActions.PageRight);
                if (obj4 == null) {
                    obj4 = null;
                }
                AccessibilityAction accessibilityAction4 = (AccessibilityAction) obj4;
                if (accessibilityAction4 != null) {
                    accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(null, android.R.id.accessibilityActionPageRight, accessibilityAction4.label, null));
                }
            }
        }
    }

    public final class LtrBoundsComparator implements Comparator {
        public static final LtrBoundsComparator INSTANCE = new LtrBoundsComparator(0);
        public static final LtrBoundsComparator INSTANCE$1 = new LtrBoundsComparator(1);
        public static final LtrBoundsComparator INSTANCE$2 = new LtrBoundsComparator(2);
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ LtrBoundsComparator(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    Rect boundsInWindow = ((SemanticsNode) obj).getBoundsInWindow();
                    Rect boundsInWindow2 = ((SemanticsNode) obj2).getBoundsInWindow();
                    int compare = Float.compare(boundsInWindow.left, boundsInWindow2.left);
                    if (compare != 0) {
                        return compare;
                    }
                    int compare2 = Float.compare(boundsInWindow.top, boundsInWindow2.top);
                    if (compare2 != 0) {
                        return compare2;
                    }
                    int compare3 = Float.compare(boundsInWindow.bottom, boundsInWindow2.bottom);
                    return compare3 != 0 ? compare3 : Float.compare(boundsInWindow.right, boundsInWindow2.right);
                case 1:
                    Rect boundsInWindow3 = ((SemanticsNode) obj).getBoundsInWindow();
                    Rect boundsInWindow4 = ((SemanticsNode) obj2).getBoundsInWindow();
                    int compare4 = Float.compare(boundsInWindow4.right, boundsInWindow3.right);
                    if (compare4 != 0) {
                        return compare4;
                    }
                    int compare5 = Float.compare(boundsInWindow3.top, boundsInWindow4.top);
                    if (compare5 != 0) {
                        return compare5;
                    }
                    int compare6 = Float.compare(boundsInWindow3.bottom, boundsInWindow4.bottom);
                    return compare6 != 0 ? compare6 : Float.compare(boundsInWindow4.left, boundsInWindow3.left);
                default:
                    Pair pair = (Pair) obj;
                    Pair pair2 = (Pair) obj2;
                    int compare7 = Float.compare(((Rect) pair.first).top, ((Rect) pair2.first).top);
                    return compare7 != 0 ? compare7 : Float.compare(((Rect) pair.first).bottom, ((Rect) pair2.first).bottom);
            }
        }
    }

    static {
        int[] iArr = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
        int i = IntListKt.$r8$clinit;
        MutableIntList mutableIntList = new MutableIntList(32);
        int i2 = mutableIntList._size;
        if (i2 < 0) {
            StringBuilder m16m = Scale$$ExternalSyntheticOutline0.m16m(i2, "Index ", " must be in 0..");
            m16m.append(mutableIntList._size);
            throw new IndexOutOfBoundsException(m16m.toString());
        }
        int i3 = i2 + 32;
        mutableIntList.ensureCapacity(i3);
        int[] iArr2 = mutableIntList.content;
        int i4 = mutableIntList._size;
        if (i2 != i4) {
            ArraysKt.copyInto(i3, i2, i4, iArr2, iArr2);
        }
        ArraysKt.copyInto$default(i2, 0, 12, iArr, iArr2);
        mutableIntList._size += 32;
        AccessibilityActionsResourceIds = mutableIntList;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$$ExternalSyntheticLambda2] */
    /* JADX WARN: Type inference failed for: r2v5, types: [androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$$ExternalSyntheticLambda3] */
    public AndroidComposeViewAccessibilityDelegateCompat(AndroidComposeView androidComposeView) {
        this.view = androidComposeView;
        Object systemService = androidComposeView.getContext().getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        android.view.accessibility.AccessibilityManager accessibilityManager = (android.view.accessibility.AccessibilityManager) systemService;
        this.accessibilityManager = accessibilityManager;
        this.SendRecurringAccessibilityEventsIntervalMillis = 100L;
        this.enabledStateListener = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$$ExternalSyntheticLambda2
            @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
            public final void onAccessibilityStateChanged(boolean z) {
                AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = AndroidComposeViewAccessibilityDelegateCompat.this;
                androidComposeViewAccessibilityDelegateCompat.enabledServices = z ? androidComposeViewAccessibilityDelegateCompat.accessibilityManager.getEnabledAccessibilityServiceList(-1) : EmptyList.INSTANCE;
            }
        };
        this.touchExplorationStateListener = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$$ExternalSyntheticLambda3
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z) {
                AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = AndroidComposeViewAccessibilityDelegateCompat.this;
                androidComposeViewAccessibilityDelegateCompat.enabledServices = androidComposeViewAccessibilityDelegateCompat.accessibilityManager.getEnabledAccessibilityServiceList(-1);
            }
        };
        this.enabledServices = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        this.handler = new Handler(Looper.getMainLooper());
        this.nodeProvider = new LoaderManagerImpl(this);
        this.focusedVirtualViewId = Integer.MIN_VALUE;
        this.pendingHorizontalScrollEvents = new MutableIntObjectMap();
        this.pendingVerticalScrollEvents = new MutableIntObjectMap();
        this.actionIdToLabel = new SparseArrayCompat(0);
        this.labelToActionId = new SparseArrayCompat(0);
        this.accessibilityCursorPosition = -1;
        this.subtreeChangedLayoutNodes = new ArraySet(null);
        this.boundsUpdateChannel = ChannelKt.Channel$default(1, 6, null);
        this.currentSemanticsNodesInvalidated = true;
        MutableIntObjectMap mutableIntObjectMap = IntObjectMapKt.EmptyIntObjectMap;
        Intrinsics.checkNotNull(mutableIntObjectMap, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.currentSemanticsNodes = mutableIntObjectMap;
        this.paneDisplayed = new MutableIntSet();
        this.idToBeforeMap = new MutableIntIntMap();
        this.idToAfterMap = new MutableIntIntMap();
        this.ExtraDataTestTraversalBeforeVal = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.ExtraDataTestTraversalAfterVal = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.urlSpanCache = new ImageLoader$Builder(12);
        this.previousSemanticsNodes = new MutableIntObjectMap();
        SemanticsNode unmergedRootSemanticsNode = androidComposeView.getSemanticsOwner().getUnmergedRootSemanticsNode();
        Intrinsics.checkNotNull(mutableIntObjectMap, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.previousSemanticsRoot = new SemanticsNodeCopy(unmergedRootSemanticsNode, mutableIntObjectMap);
        androidComposeView.addOnAttachStateChangeListener(new AnonymousClass1(0, this));
        this.semanticsChangeChecker = new ComponentDialog$$ExternalSyntheticLambda1(5, this);
        this.scrollObservationScopes = new ArrayList();
        this.scheduleScrollEventIfNeededLambda = new AndroidComposeViewAccessibilityDelegateCompat$onSendAccessibilityEvent$1(this, 1);
    }

    public static boolean getInfoIsCheckable(SemanticsNode semanticsNode) {
        Object obj = semanticsNode.unmergedConfig.props.get(SemanticsProperties.ToggleableState);
        if (obj == null) {
            obj = null;
        }
        ToggleableState toggleableState = (ToggleableState) obj;
        SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.Role;
        LinkedHashMap linkedHashMap = semanticsNode.unmergedConfig.props;
        Object obj2 = linkedHashMap.get(semanticsPropertyKey);
        if (obj2 == null) {
            obj2 = null;
        }
        Role role = (Role) obj2;
        boolean z = toggleableState != null;
        Object obj3 = linkedHashMap.get(SemanticsProperties.Selected);
        if (((Boolean) (obj3 != null ? obj3 : null)) != null) {
            return role != null ? Role.m504equalsimpl0(role.value, 4) : false ? z : true;
        }
        return z;
    }

    public static AnnotatedString getInfoText(SemanticsNode semanticsNode) {
        Object obj = semanticsNode.unmergedConfig.props.get(SemanticsProperties.EditableText);
        if (obj == null) {
            obj = null;
        }
        AnnotatedString annotatedString = (AnnotatedString) obj;
        Object obj2 = semanticsNode.unmergedConfig.props.get(SemanticsProperties.Text);
        if (obj2 == null) {
            obj2 = null;
        }
        List list = (List) obj2;
        return annotatedString == null ? list != null ? (AnnotatedString) CollectionsKt.firstOrNull(list) : null : annotatedString;
    }

    public static String getIterableTextForAccessibility(SemanticsNode semanticsNode) {
        AnnotatedString annotatedString;
        if (semanticsNode == null) {
            return null;
        }
        SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.ContentDescription;
        SemanticsConfiguration semanticsConfiguration = semanticsNode.unmergedConfig;
        LinkedHashMap linkedHashMap = semanticsConfiguration.props;
        if (linkedHashMap.containsKey(semanticsPropertyKey)) {
            return WindowCompat.fastJoinToString$default(",", (List) semanticsConfiguration.get(semanticsPropertyKey));
        }
        SemanticsPropertyKey semanticsPropertyKey2 = SemanticsProperties.EditableText;
        if (linkedHashMap.containsKey(semanticsPropertyKey2)) {
            Object obj = linkedHashMap.get(semanticsPropertyKey2);
            if (obj == null) {
                obj = null;
            }
            AnnotatedString annotatedString2 = (AnnotatedString) obj;
            if (annotatedString2 != null) {
                return annotatedString2.text;
            }
            return null;
        }
        Object obj2 = linkedHashMap.get(SemanticsProperties.Text);
        if (obj2 == null) {
            obj2 = null;
        }
        List list = (List) obj2;
        if (list == null || (annotatedString = (AnnotatedString) CollectionsKt.firstOrNull(list)) == null) {
            return null;
        }
        return annotatedString.text;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r3v2, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    public static final boolean performActionHelper$canScroll(ScrollAxisRange scrollAxisRange, float f) {
        ?? r2 = scrollAxisRange.value;
        return (f < 0.0f && ((Number) r2.invoke()).floatValue() > 0.0f) || (f > 0.0f && ((Number) r2.invoke()).floatValue() < ((Number) scrollAxisRange.maxValue.invoke()).floatValue());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r3v1, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    public static final boolean populateAccessibilityNodeInfoProperties$canScrollBackward(ScrollAxisRange scrollAxisRange) {
        ?? r0 = scrollAxisRange.value;
        float floatValue = ((Number) r0.invoke()).floatValue();
        boolean z = scrollAxisRange.reverseScrolling;
        return (floatValue > 0.0f && !z) || (((Number) r0.invoke()).floatValue() < ((Number) scrollAxisRange.maxValue.invoke()).floatValue() && z);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    public static final boolean populateAccessibilityNodeInfoProperties$canScrollForward(ScrollAxisRange scrollAxisRange) {
        ?? r0 = scrollAxisRange.value;
        float floatValue = ((Number) r0.invoke()).floatValue();
        float floatValue2 = ((Number) scrollAxisRange.maxValue.invoke()).floatValue();
        boolean z = scrollAxisRange.reverseScrolling;
        return (floatValue < floatValue2 && !z) || (((Number) r0.invoke()).floatValue() > 0.0f && z);
    }

    public static /* synthetic */ void sendEventForVirtualView$default(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, int i, int i2, Integer num, int i3) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        androidComposeViewAccessibilityDelegateCompat.sendEventForVirtualView(i, i2, num, null);
    }

    public static CharSequence trimToSize(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            int i = 100000;
            if (charSequence.length() > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
                    i = 99999;
                }
                CharSequence subSequence = charSequence.subSequence(0, i);
                Intrinsics.checkNotNull(subSequence, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize");
                return subSequence;
            }
        }
        return charSequence;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void addExtraDataToAccessibilityNodeInfoHelper(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, String str, Bundle bundle) {
        SemanticsNode semanticsNode;
        RectF rectF;
        SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) getCurrentSemanticsNodes().get(i);
        if (semanticsNodeWithAdjustedBounds == null || (semanticsNode = semanticsNodeWithAdjustedBounds.semanticsNode) == null) {
            return;
        }
        String iterableTextForAccessibility = getIterableTextForAccessibility(semanticsNode);
        boolean areEqual = Intrinsics.areEqual(str, this.ExtraDataTestTraversalBeforeVal);
        AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.mInfo;
        if (areEqual) {
            MutableIntIntMap mutableIntIntMap = this.idToBeforeMap;
            int findKeyIndex = mutableIntIntMap.findKeyIndex(i);
            int i2 = findKeyIndex >= 0 ? mutableIntIntMap.values[findKeyIndex] : -1;
            if (i2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, i2);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(str, this.ExtraDataTestTraversalAfterVal)) {
            MutableIntIntMap mutableIntIntMap2 = this.idToAfterMap;
            int findKeyIndex2 = mutableIntIntMap2.findKeyIndex(i);
            int i3 = findKeyIndex2 >= 0 ? mutableIntIntMap2.values[findKeyIndex2] : -1;
            if (i3 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, i3);
                return;
            }
            return;
        }
        SemanticsPropertyKey semanticsPropertyKey = SemanticsActions.GetTextLayoutResult;
        SemanticsConfiguration semanticsConfiguration = semanticsNode.unmergedConfig;
        LinkedHashMap linkedHashMap = semanticsConfiguration.props;
        NodeCoordinator nodeCoordinator = null;
        if (!linkedHashMap.containsKey(semanticsPropertyKey) || bundle == null || !Intrinsics.areEqual(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            SemanticsPropertyKey semanticsPropertyKey2 = SemanticsProperties.TestTag;
            if (!linkedHashMap.containsKey(semanticsPropertyKey2) || bundle == null || !Intrinsics.areEqual(str, "androidx.compose.ui.semantics.testTag")) {
                if (Intrinsics.areEqual(str, "androidx.compose.ui.semantics.id")) {
                    accessibilityNodeInfo.getExtras().putInt(str, semanticsNode.id);
                    return;
                }
                return;
            } else {
                Object obj = linkedHashMap.get(semanticsPropertyKey2);
                String str2 = (String) (obj == null ? null : obj);
                if (str2 != null) {
                    accessibilityNodeInfo.getExtras().putCharSequence(str, str2);
                    return;
                }
                return;
            }
        }
        int i4 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
        int i5 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
        if (i5 > 0 && i4 >= 0) {
            if (i4 < (iterableTextForAccessibility != null ? iterableTextForAccessibility.length() : Integer.MAX_VALUE)) {
                TextLayoutResult textLayoutResult = InvertMatrixKt.getTextLayoutResult(semanticsConfiguration);
                if (textLayoutResult == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                int i6 = 0;
                while (i6 < i5) {
                    int i7 = i4 + i6;
                    if (i7 >= textLayoutResult.layoutInput.text.text.length()) {
                        arrayList.add(nodeCoordinator);
                    } else {
                        Rect boundingBox = textLayoutResult.getBoundingBox(i7);
                        NodeCoordinator findCoordinatorToGetBounds$ui_release = semanticsNode.findCoordinatorToGetBounds$ui_release();
                        long j = 0;
                        if (findCoordinatorToGetBounds$ui_release != null) {
                            if (!findCoordinatorToGetBounds$ui_release.getTail().isAttached) {
                                findCoordinatorToGetBounds$ui_release = nodeCoordinator;
                            }
                            if (findCoordinatorToGetBounds$ui_release != null) {
                                j = findCoordinatorToGetBounds$ui_release.mo422localToRootMKHz9U(0L);
                            }
                        }
                        Rect m290translatek4lQ0M = boundingBox.m290translatek4lQ0M(j);
                        Rect boundsInRoot = semanticsNode.getBoundsInRoot();
                        Rect intersect = m290translatek4lQ0M.overlaps(boundsInRoot) ? m290translatek4lQ0M.intersect(boundsInRoot) : nodeCoordinator;
                        if (intersect != 0) {
                            long Offset = TsUtil.Offset(intersect.left, intersect.top);
                            AndroidComposeView androidComposeView = this.view;
                            long m487localToScreenMKHz9U = androidComposeView.m487localToScreenMKHz9U(Offset);
                            long m487localToScreenMKHz9U2 = androidComposeView.m487localToScreenMKHz9U(TsUtil.Offset(intersect.right, intersect.bottom));
                            rectF = new RectF(Offset.m281getXimpl(m487localToScreenMKHz9U), Offset.m282getYimpl(m487localToScreenMKHz9U), Offset.m281getXimpl(m487localToScreenMKHz9U2), Offset.m282getYimpl(m487localToScreenMKHz9U2));
                        } else {
                            rectF = null;
                        }
                        arrayList.add(rectF);
                    }
                    i6++;
                    nodeCoordinator = null;
                }
                accessibilityNodeInfo.getExtras().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
                return;
            }
        }
        Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
    }

    public final android.graphics.Rect boundsInScreen(SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds) {
        android.graphics.Rect rect = semanticsNodeWithAdjustedBounds.adjustedBounds;
        long Offset = TsUtil.Offset(rect.left, rect.top);
        AndroidComposeView androidComposeView = this.view;
        long m487localToScreenMKHz9U = androidComposeView.m487localToScreenMKHz9U(Offset);
        long m487localToScreenMKHz9U2 = androidComposeView.m487localToScreenMKHz9U(TsUtil.Offset(rect.right, rect.bottom));
        return new android.graphics.Rect((int) Math.floor(Offset.m281getXimpl(m487localToScreenMKHz9U)), (int) Math.floor(Offset.m282getYimpl(m487localToScreenMKHz9U)), (int) Math.ceil(Offset.m281getXimpl(m487localToScreenMKHz9U2)), (int) Math.ceil(Offset.m282getYimpl(m487localToScreenMKHz9U2)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x005e, code lost:
    
        r11 = r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x006c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0078 A[Catch: all -> 0x0097, TRY_LEAVE, TryCatch #1 {all -> 0x0097, blocks: (B:11:0x005e, B:16:0x0070, B:18:0x0078, B:21:0x0083, B:23:0x0088, B:25:0x009b, B:27:0x00a2, B:28:0x00ab, B:10:0x004f), top: B:9:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0022 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object boundsUpdatesEventLoop$ui_release(ContinuationImpl continuationImpl) {
        AndroidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1 androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1;
        CoroutineSingletons coroutineSingletons;
        int i;
        MutableIntSet mutableIntSet;
        BufferedChannel.BufferedChannelIterator bufferedChannelIterator;
        MutableIntSet mutableIntSet2;
        Object hasNext;
        if (continuationImpl instanceof AndroidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1) {
            androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1 = (AndroidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1) continuationImpl;
            int i2 = androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.label = i2 - Integer.MIN_VALUE;
                Object obj = androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.result;
                coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.label;
                if (i == 0) {
                    try {
                        if (i == 1) {
                            BufferedChannel.BufferedChannelIterator bufferedChannelIterator2 = androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.L$2;
                            mutableIntSet = androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.L$1;
                            AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.L$0;
                            ResultKt.throwOnFailure(obj);
                            bufferedChannelIterator = bufferedChannelIterator2;
                            this = androidComposeViewAccessibilityDelegateCompat;
                            if (((Boolean) obj).booleanValue()) {
                                this.subtreeChangedLayoutNodes.clear();
                                return Unit.INSTANCE;
                            }
                            bufferedChannelIterator.next();
                            boolean isEnabled$ui_release = this.isEnabled$ui_release();
                            ArraySet arraySet = this.subtreeChangedLayoutNodes;
                            if (isEnabled$ui_release) {
                                int i3 = arraySet._size;
                                for (int i4 = 0; i4 < i3; i4++) {
                                    LayoutNode layoutNode = (LayoutNode) arraySet.array[i4];
                                    this.sendSubtreeChangeAccessibilityEvents(layoutNode, mutableIntSet);
                                    this.sendTypeViewScrolledAccessibilityEvent(layoutNode);
                                }
                                mutableIntSet.clear();
                                if (!this.checkingForSemanticsChanges) {
                                    this.checkingForSemanticsChanges = true;
                                    this.handler.post(this.semanticsChangeChecker);
                                }
                                arraySet.clear();
                                this.pendingHorizontalScrollEvents.clear();
                                this.pendingVerticalScrollEvents.clear();
                                long j = this.SendRecurringAccessibilityEventsIntervalMillis;
                                androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.L$0 = this;
                                androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.L$1 = mutableIntSet;
                                androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.L$2 = bufferedChannelIterator;
                                androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.label = 2;
                                if (JobKt.delay(j, androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            }
                            mutableIntSet2 = mutableIntSet;
                        } else {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            BufferedChannel.BufferedChannelIterator bufferedChannelIterator3 = androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.L$2;
                            MutableIntSet mutableIntSet3 = androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.L$1;
                            AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat2 = androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.L$0;
                            ResultKt.throwOnFailure(obj);
                            mutableIntSet2 = mutableIntSet3;
                            bufferedChannelIterator = bufferedChannelIterator3;
                            this = androidComposeViewAccessibilityDelegateCompat2;
                        }
                    } catch (Throwable th) {
                        th = th;
                        r5.subtreeChangedLayoutNodes.clear();
                        throw th;
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    try {
                        mutableIntSet2 = new MutableIntSet();
                        BufferedChannel bufferedChannel = this.boundsUpdateChannel;
                        bufferedChannel.getClass();
                        bufferedChannelIterator = bufferedChannel.new BufferedChannelIterator();
                    } catch (Throwable th2) {
                        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat3 = this;
                        th = th2;
                        androidComposeViewAccessibilityDelegateCompat3.subtreeChangedLayoutNodes.clear();
                        throw th;
                    }
                }
                androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.L$0 = this;
                androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.L$1 = mutableIntSet2;
                androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.L$2 = bufferedChannelIterator;
                androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.label = 1;
                hasNext = bufferedChannelIterator.hasNext(androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1);
                if (hasNext != coroutineSingletons) {
                    return coroutineSingletons;
                }
                mutableIntSet = mutableIntSet2;
                obj = hasNext;
                if (((Boolean) obj).booleanValue()) {
                }
            }
        }
        androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1 = new AndroidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1(this, continuationImpl);
        Object obj2 = androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.result;
        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.label;
        if (i == 0) {
        }
        androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.L$0 = this;
        androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.L$1 = mutableIntSet2;
        androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.L$2 = bufferedChannelIterator;
        androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1.label = 1;
        hasNext = bufferedChannelIterator.hasNext(androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$1);
        if (hasNext != coroutineSingletons) {
        }
    }

    /* JADX WARN: Type inference failed for: r2v23, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r3v10, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    /* renamed from: canScroll-0AR0LA0$ui_release, reason: not valid java name */
    public final boolean m493canScroll0AR0LA0$ui_release(int i, long j, boolean z) {
        SemanticsPropertyKey semanticsPropertyKey;
        long[] jArr;
        Object[] objArr;
        long[] jArr2;
        Object[] objArr2;
        int i2;
        int i3 = 0;
        if (!Intrinsics.areEqual(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return false;
        }
        MutableIntObjectMap currentSemanticsNodes = getCurrentSemanticsNodes();
        if (!Offset.m279equalsimpl0(j, 9205357640488583168L) && Offset.m283isValidimpl(j)) {
            if (z) {
                semanticsPropertyKey = SemanticsProperties.VerticalScrollAxisRange;
            } else {
                if (z) {
                    throw new HttpException();
                }
                semanticsPropertyKey = SemanticsProperties.HorizontalScrollAxisRange;
            }
            Object[] objArr3 = currentSemanticsNodes.values;
            long[] jArr3 = currentSemanticsNodes.metadata;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i4 = 0;
                boolean z2 = false;
                while (true) {
                    long j2 = jArr3[i4];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8;
                        int i6 = 8 - ((~(i4 - length)) >>> 31);
                        int i7 = i3;
                        while (i7 < i6) {
                            if ((j2 & 255) < 128) {
                                SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) objArr3[(i4 << 3) + i7];
                                android.graphics.Rect rect = semanticsNodeWithAdjustedBounds.adjustedBounds;
                                jArr2 = jArr3;
                                objArr2 = objArr3;
                                if (Offset.m281getXimpl(j) >= ((float) rect.left) && Offset.m281getXimpl(j) < ((float) rect.right) && Offset.m282getYimpl(j) >= ((float) rect.top) && Offset.m282getYimpl(j) < ((float) rect.bottom)) {
                                    Object obj = semanticsNodeWithAdjustedBounds.semanticsNode.unmergedConfig.props.get(semanticsPropertyKey);
                                    if (obj == null) {
                                        obj = null;
                                    }
                                    ScrollAxisRange scrollAxisRange = (ScrollAxisRange) obj;
                                    if (scrollAxisRange != null) {
                                        boolean z3 = scrollAxisRange.reverseScrolling;
                                        int i8 = z3 ? -i : i;
                                        if (i == 0 && z3) {
                                            i8 = -1;
                                        }
                                        ?? r3 = scrollAxisRange.value;
                                        if (i8 >= 0 ? ((Number) r3.invoke()).floatValue() < ((Number) scrollAxisRange.maxValue.invoke()).floatValue() : ((Number) r3.invoke()).floatValue() > 0.0f) {
                                            z2 = true;
                                        }
                                    }
                                }
                                i2 = 8;
                            } else {
                                jArr2 = jArr3;
                                objArr2 = objArr3;
                                i2 = i5;
                            }
                            j2 >>= i2;
                            i7++;
                            i5 = i2;
                            jArr3 = jArr2;
                            objArr3 = objArr2;
                        }
                        jArr = jArr3;
                        objArr = objArr3;
                        if (i6 != i5) {
                            break;
                        }
                    } else {
                        jArr = jArr3;
                        objArr = objArr3;
                    }
                    if (i4 == length) {
                        break;
                    }
                    i4++;
                    jArr3 = jArr;
                    objArr3 = objArr;
                    i3 = 0;
                }
                return z2;
            }
        }
        return false;
    }

    public final void checkForSemanticsChanges() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (isEnabled$ui_release()) {
                sendAccessibilitySemanticsStructureChangeEvents(this.view.getSemanticsOwner().getUnmergedRootSemanticsNode(), this.previousSemanticsRoot);
            }
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                sendSemanticsPropertyChangeEvents(getCurrentSemanticsNodes());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    updateSemanticsNodesCopyAndPanes();
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    public final AccessibilityEvent createEvent(int i, int i2) {
        SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds;
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i2);
        obtain.setEnabled(true);
        obtain.setClassName("android.view.View");
        AndroidComposeView androidComposeView = this.view;
        obtain.setPackageName(androidComposeView.getContext().getPackageName());
        obtain.setSource(androidComposeView, i);
        if (isEnabled$ui_release() && (semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) getCurrentSemanticsNodes().get(i)) != null) {
            obtain.setPassword(semanticsNodeWithAdjustedBounds.semanticsNode.unmergedConfig.props.containsKey(SemanticsProperties.Password));
        }
        return obtain;
    }

    public final AccessibilityEvent createTextSelectionChangedEvent(int i, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent createEvent = createEvent(i, 8192);
        if (num != null) {
            createEvent.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            createEvent.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            createEvent.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            createEvent.getText().add(charSequence);
        }
        return createEvent;
    }

    public final void geometryDepthFirstSearch(SemanticsNode semanticsNode, ArrayList arrayList, MutableIntObjectMap mutableIntObjectMap) {
        boolean access$isRtl = InvertMatrixKt.access$isRtl(semanticsNode);
        Object obj = semanticsNode.unmergedConfig.props.get(SemanticsProperties.IsTraversalGroup);
        if (obj == null) {
            obj = Boolean.FALSE;
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        int i = semanticsNode.id;
        if ((booleanValue || isScreenReaderFocusable(semanticsNode)) && getCurrentSemanticsNodes().containsKey(i)) {
            arrayList.add(semanticsNode);
        }
        if (booleanValue) {
            mutableIntObjectMap.set(i, subtreeSortedByGeometryGrouping(CollectionsKt.toMutableList((Collection) SemanticsNode.getChildren$ui_release$default(semanticsNode, false, 7)), access$isRtl));
            return;
        }
        List children$ui_release$default = SemanticsNode.getChildren$ui_release$default(semanticsNode, false, 7);
        int size = children$ui_release$default.size();
        for (int i2 = 0; i2 < size; i2++) {
            geometryDepthFirstSearch((SemanticsNode) children$ui_release$default.get(i2), arrayList, mutableIntObjectMap);
        }
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final LoaderManagerImpl getAccessibilityNodeProvider(View view) {
        return this.nodeProvider;
    }

    public final int getAccessibilitySelectionEnd(SemanticsNode semanticsNode) {
        SemanticsConfiguration semanticsConfiguration = semanticsNode.unmergedConfig;
        if (!semanticsConfiguration.props.containsKey(SemanticsProperties.ContentDescription)) {
            SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.TextSelectionRange;
            SemanticsConfiguration semanticsConfiguration2 = semanticsNode.unmergedConfig;
            if (semanticsConfiguration2.props.containsKey(semanticsPropertyKey)) {
                return (int) (((TextRange) semanticsConfiguration2.get(semanticsPropertyKey)).packedValue & 4294967295L);
            }
        }
        return this.accessibilityCursorPosition;
    }

    public final int getAccessibilitySelectionStart(SemanticsNode semanticsNode) {
        SemanticsConfiguration semanticsConfiguration = semanticsNode.unmergedConfig;
        if (!semanticsConfiguration.props.containsKey(SemanticsProperties.ContentDescription)) {
            SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.TextSelectionRange;
            SemanticsConfiguration semanticsConfiguration2 = semanticsNode.unmergedConfig;
            if (semanticsConfiguration2.props.containsKey(semanticsPropertyKey)) {
                return (int) (((TextRange) semanticsConfiguration2.get(semanticsPropertyKey)).packedValue >> 32);
            }
        }
        return this.accessibilityCursorPosition;
    }

    public final MutableIntObjectMap getCurrentSemanticsNodes() {
        if (this.currentSemanticsNodesInvalidated) {
            this.currentSemanticsNodesInvalidated = false;
            this.currentSemanticsNodes = InvertMatrixKt.getAllUncoveredSemanticsNodesToIntObjectMap(this.view.getSemanticsOwner());
            if (isEnabled$ui_release()) {
                MutableIntIntMap mutableIntIntMap = this.idToBeforeMap;
                mutableIntIntMap.clear();
                MutableIntIntMap mutableIntIntMap2 = this.idToAfterMap;
                mutableIntIntMap2.clear();
                SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) getCurrentSemanticsNodes().get(-1);
                SemanticsNode semanticsNode = semanticsNodeWithAdjustedBounds != null ? semanticsNodeWithAdjustedBounds.semanticsNode : null;
                Intrinsics.checkNotNull(semanticsNode);
                ArrayList subtreeSortedByGeometryGrouping = subtreeSortedByGeometryGrouping(CollectionsKt__CollectionsKt.mutableListOf(semanticsNode), InvertMatrixKt.access$isRtl(semanticsNode));
                int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(subtreeSortedByGeometryGrouping);
                int i = 1;
                if (1 <= lastIndex) {
                    while (true) {
                        int i2 = ((SemanticsNode) subtreeSortedByGeometryGrouping.get(i - 1)).id;
                        int i3 = ((SemanticsNode) subtreeSortedByGeometryGrouping.get(i)).id;
                        mutableIntIntMap.set(i2, i3);
                        mutableIntIntMap2.set(i3, i2);
                        if (i == lastIndex) {
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return this.currentSemanticsNodes;
    }

    public final String getInfoStateDescriptionOrNull(SemanticsNode semanticsNode) {
        Object obj = semanticsNode.unmergedConfig.props.get(SemanticsProperties.StateDescription);
        String str = null;
        if (obj == null) {
            obj = null;
        }
        SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.ToggleableState;
        SemanticsConfiguration semanticsConfiguration = semanticsNode.unmergedConfig;
        LinkedHashMap linkedHashMap = semanticsConfiguration.props;
        Object obj2 = linkedHashMap.get(semanticsPropertyKey);
        if (obj2 == null) {
            obj2 = null;
        }
        ToggleableState toggleableState = (ToggleableState) obj2;
        Object obj3 = linkedHashMap.get(SemanticsProperties.Role);
        if (obj3 == null) {
            obj3 = null;
        }
        Role role = (Role) obj3;
        AndroidComposeView androidComposeView = this.view;
        if (toggleableState != null) {
            int ordinal = toggleableState.ordinal();
            if (ordinal == 0) {
                if ((role == null ? false : Role.m504equalsimpl0(role.value, 2)) && obj == null) {
                    obj = androidComposeView.getContext().getResources().getString(R.string.state_on);
                }
            } else if (ordinal == 1) {
                if ((role == null ? false : Role.m504equalsimpl0(role.value, 2)) && obj == null) {
                    obj = androidComposeView.getContext().getResources().getString(R.string.state_off);
                }
            } else if (ordinal == 2 && obj == null) {
                obj = androidComposeView.getContext().getResources().getString(R.string.indeterminate);
            }
        }
        Object obj4 = linkedHashMap.get(SemanticsProperties.Selected);
        if (obj4 == null) {
            obj4 = null;
        }
        Boolean bool = (Boolean) obj4;
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            if (!(role == null ? false : Role.m504equalsimpl0(role.value, 4)) && obj == null) {
                obj = booleanValue ? androidComposeView.getContext().getResources().getString(R.string.selected) : androidComposeView.getContext().getResources().getString(R.string.not_selected);
            }
        }
        Object obj5 = linkedHashMap.get(SemanticsProperties.ProgressBarRangeInfo);
        if (obj5 == null) {
            obj5 = null;
        }
        ProgressBarRangeInfo progressBarRangeInfo = (ProgressBarRangeInfo) obj5;
        if (progressBarRangeInfo != null) {
            if (progressBarRangeInfo != ProgressBarRangeInfo.Indeterminate) {
                if (obj == null) {
                    ClosedFloatRange closedFloatRange = progressBarRangeInfo.range;
                    float floatValue = Float.valueOf(closedFloatRange._endInclusive).floatValue();
                    float f = closedFloatRange._start;
                    float floatValue2 = ((floatValue - Float.valueOf(f).floatValue()) > 0.0f ? 1 : ((floatValue - Float.valueOf(f).floatValue()) == 0.0f ? 0 : -1)) == 0 ? 0.0f : (progressBarRangeInfo.current - Float.valueOf(f).floatValue()) / (Float.valueOf(closedFloatRange._endInclusive).floatValue() - Float.valueOf(f).floatValue());
                    if (floatValue2 < 0.0f) {
                        floatValue2 = 0.0f;
                    }
                    if (floatValue2 > 1.0f) {
                        floatValue2 = 1.0f;
                    }
                    if (!(floatValue2 == 0.0f)) {
                        r7 = (floatValue2 == 1.0f ? 1 : 0) != 0 ? 100 : Collections.coerceIn(Math.round(floatValue2 * 100), 1, 99);
                    }
                    obj = androidComposeView.getContext().getResources().getString(R.string.template_percent, Integer.valueOf(r7));
                }
            } else if (obj == null) {
                obj = androidComposeView.getContext().getResources().getString(R.string.in_progress);
            }
        }
        SemanticsPropertyKey semanticsPropertyKey2 = SemanticsProperties.EditableText;
        if (linkedHashMap.containsKey(semanticsPropertyKey2)) {
            SemanticsConfiguration config = new SemanticsNode(semanticsNode.outerSemanticsNode, true, semanticsNode.layoutNode, semanticsConfiguration).getConfig();
            SemanticsPropertyKey semanticsPropertyKey3 = SemanticsProperties.ContentDescription;
            LinkedHashMap linkedHashMap2 = config.props;
            Object obj6 = linkedHashMap2.get(semanticsPropertyKey3);
            if (obj6 == null) {
                obj6 = null;
            }
            Collection collection = (Collection) obj6;
            if (collection == null || collection.isEmpty()) {
                Object obj7 = linkedHashMap2.get(SemanticsProperties.Text);
                if (obj7 == null) {
                    obj7 = null;
                }
                Collection collection2 = (Collection) obj7;
                if (collection2 == null || collection2.isEmpty()) {
                    Object obj8 = linkedHashMap2.get(semanticsPropertyKey2);
                    if (obj8 == null) {
                        obj8 = null;
                    }
                    CharSequence charSequence = (CharSequence) obj8;
                    if (charSequence == null || charSequence.length() == 0) {
                        str = androidComposeView.getContext().getResources().getString(R.string.state_empty);
                    }
                }
            }
            obj = str;
        }
        return (String) obj;
    }

    public final boolean isEnabled$ui_release() {
        return this.accessibilityManager.isEnabled() && !this.enabledServices.isEmpty();
    }

    public final boolean isScreenReaderFocusable(SemanticsNode semanticsNode) {
        Object obj = semanticsNode.unmergedConfig.props.get(SemanticsProperties.ContentDescription);
        if (obj == null) {
            obj = null;
        }
        List list = (List) obj;
        boolean z = ((list != null ? (String) CollectionsKt.firstOrNull(list) : null) == null && getInfoText(semanticsNode) == null && getInfoStateDescriptionOrNull(semanticsNode) == null && !getInfoIsCheckable(semanticsNode)) ? false : true;
        if (InvertMatrixKt.isVisible(semanticsNode)) {
            if (semanticsNode.unmergedConfig.isMergingSemanticsOfDescendants) {
                return true;
            }
            if (semanticsNode.isUnmergedLeafNode$ui_release() && z) {
                return true;
            }
        }
        return false;
    }

    public final void notifySubtreeAccessibilityStateChangedIfNeeded(LayoutNode layoutNode) {
        if (this.subtreeChangedLayoutNodes.add(layoutNode)) {
            this.boundsUpdateChannel.mo743trySendJP2dKIU(Unit.INSTANCE);
        }
    }

    public final int semanticsNodeIdToAccessibilityVirtualNodeId(int i) {
        if (i == this.view.getSemanticsOwner().getUnmergedRootSemanticsNode().id) {
            return -1;
        }
        return i;
    }

    public final void sendAccessibilitySemanticsStructureChangeEvents(SemanticsNode semanticsNode, SemanticsNodeCopy semanticsNodeCopy) {
        int[] iArr = IntSetKt.EmptyIntArray;
        MutableIntSet mutableIntSet = new MutableIntSet();
        List children$ui_release$default = SemanticsNode.getChildren$ui_release$default(semanticsNode, true, 4);
        int size = children$ui_release$default.size();
        int i = 0;
        while (true) {
            LayoutNode layoutNode = semanticsNode.layoutNode;
            if (i >= size) {
                MutableIntSet mutableIntSet2 = semanticsNodeCopy.children;
                int[] iArr2 = mutableIntSet2.elements;
                long[] jArr = mutableIntSet2.metadata;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j = jArr[i2];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((j & 255) < 128 && !mutableIntSet.contains(iArr2[(i2 << 3) + i4])) {
                                    notifySubtreeAccessibilityStateChangedIfNeeded(layoutNode);
                                    return;
                                }
                                j >>= 8;
                            }
                            if (i3 != 8) {
                                break;
                            }
                        }
                        if (i2 == length) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
                List children$ui_release$default2 = SemanticsNode.getChildren$ui_release$default(semanticsNode, true, 4);
                int size2 = children$ui_release$default2.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    SemanticsNode semanticsNode2 = (SemanticsNode) children$ui_release$default2.get(i5);
                    if (getCurrentSemanticsNodes().contains(semanticsNode2.id)) {
                        Object obj = this.previousSemanticsNodes.get(semanticsNode2.id);
                        Intrinsics.checkNotNull(obj);
                        sendAccessibilitySemanticsStructureChangeEvents(semanticsNode2, (SemanticsNodeCopy) obj);
                    }
                }
                return;
            }
            SemanticsNode semanticsNode3 = (SemanticsNode) children$ui_release$default.get(i);
            if (getCurrentSemanticsNodes().contains(semanticsNode3.id)) {
                MutableIntSet mutableIntSet3 = semanticsNodeCopy.children;
                int i6 = semanticsNode3.id;
                if (!mutableIntSet3.contains(i6)) {
                    notifySubtreeAccessibilityStateChangedIfNeeded(layoutNode);
                    return;
                }
                mutableIntSet.add(i6);
            }
            i++;
        }
    }

    public final boolean sendEvent(AccessibilityEvent accessibilityEvent) {
        if (!isEnabled$ui_release()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.sendingFocusAffectingEvent = true;
        }
        try {
            return ((Boolean) this.onSendAccessibilityEvent.invoke(accessibilityEvent)).booleanValue();
        } finally {
            this.sendingFocusAffectingEvent = false;
        }
    }

    public final boolean sendEventForVirtualView(int i, int i2, Integer num, List list) {
        if (i == Integer.MIN_VALUE || !isEnabled$ui_release()) {
            return false;
        }
        AccessibilityEvent createEvent = createEvent(i, i2);
        if (num != null) {
            createEvent.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            createEvent.setContentDescription(WindowCompat.fastJoinToString$default(",", list));
        }
        Trace.beginSection("sendEvent");
        try {
            return sendEvent(createEvent);
        } finally {
            Trace.endSection();
        }
    }

    public final void sendPaneChangeEvents(int i, int i2, String str) {
        AccessibilityEvent createEvent = createEvent(semanticsNodeIdToAccessibilityVirtualNodeId(i), 32);
        createEvent.setContentChangeTypes(i2);
        if (str != null) {
            createEvent.getText().add(str);
        }
        sendEvent(createEvent);
    }

    public final void sendPendingTextTraversedAtGranularityEvent(int i) {
        FlowLayoutBuildingBlocks flowLayoutBuildingBlocks = this.pendingTextTraversedEvent;
        if (flowLayoutBuildingBlocks != null) {
            SemanticsNode semanticsNode = (SemanticsNode) flowLayoutBuildingBlocks.overflow;
            if (i != semanticsNode.id) {
                return;
            }
            if (SystemClock.uptimeMillis() - flowLayoutBuildingBlocks.constraints <= 1000) {
                AccessibilityEvent createEvent = createEvent(semanticsNodeIdToAccessibilityVirtualNodeId(semanticsNode.id), 131072);
                createEvent.setFromIndex(flowLayoutBuildingBlocks.mainAxisSpacing);
                createEvent.setToIndex(flowLayoutBuildingBlocks.crossAxisSpacing);
                createEvent.setAction(flowLayoutBuildingBlocks.maxItemsInMainAxis);
                createEvent.setMovementGranularity(flowLayoutBuildingBlocks.maxLines);
                createEvent.getText().add(getIterableTextForAccessibility(semanticsNode));
                sendEvent(createEvent);
            }
        }
        this.pendingTextTraversedEvent = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x05d3, code lost:
    
        if (r2 != null) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x05d8, code lost:
    
        if (r2 == null) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0541, code lost:
    
        if (r2.containsAll(r3) != false) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0544, code lost:
    
        r21 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x05db, code lost:
    
        if (r1 != false) goto L221;
     */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x012e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void sendSemanticsPropertyChangeEvents(MutableIntObjectMap mutableIntObjectMap) {
        ArrayList arrayList;
        int[] iArr;
        long[] jArr;
        int i;
        int i2;
        int i3;
        ArrayList arrayList2;
        int[] iArr2;
        long[] jArr2;
        int i4;
        int i5;
        int i6;
        ScrollObservationScope scrollObservationScope;
        boolean z;
        SemanticsPropertyKey semanticsPropertyKey;
        SemanticsPropertyKey semanticsPropertyKey2;
        int i7;
        ArrayList arrayList3;
        int[] iArr3;
        long[] jArr3;
        int i8;
        SemanticsNodeCopy semanticsNodeCopy;
        int i9;
        SemanticsNode semanticsNode;
        char c;
        int i10;
        char c2;
        char c3;
        SemanticsNodeCopy semanticsNodeCopy2;
        int i11;
        AccessibilityEvent createTextSelectionChangedEvent;
        String str;
        ScrollObservationScope scrollObservationScope2;
        boolean z2;
        MutableIntObjectMap mutableIntObjectMap2 = mutableIntObjectMap;
        ArrayList arrayList4 = this.scrollObservationScopes;
        ArrayList arrayList5 = new ArrayList(arrayList4);
        arrayList4.clear();
        int[] iArr4 = mutableIntObjectMap2.keys;
        long[] jArr4 = mutableIntObjectMap2.metadata;
        int length = jArr4.length - 2;
        if (length < 0) {
            return;
        }
        int i12 = 0;
        while (true) {
            long j = jArr4[i12];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i13 = 8;
                int i14 = 8 - ((~(i12 - length)) >>> 31);
                long j2 = j;
                int i15 = 0;
                while (i15 < i14) {
                    if ((j2 & 255) < 128) {
                        int i16 = iArr4[(i12 << 3) + i15];
                        SemanticsNodeCopy semanticsNodeCopy3 = (SemanticsNodeCopy) this.previousSemanticsNodes.get(i16);
                        if (semanticsNodeCopy3 != null) {
                            SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) mutableIntObjectMap2.get(i16);
                            SemanticsNode semanticsNode2 = semanticsNodeWithAdjustedBounds != null ? semanticsNodeWithAdjustedBounds.semanticsNode : null;
                            if (semanticsNode2 == null) {
                                TsUtil.throwIllegalStateExceptionForNullCheck("no value for specified key");
                                throw null;
                            }
                            SemanticsConfiguration semanticsConfiguration = semanticsNode2.unmergedConfig;
                            Iterator it = semanticsConfiguration.iterator();
                            boolean z3 = false;
                            while (true) {
                                boolean hasNext = it.hasNext();
                                SemanticsConfiguration semanticsConfiguration2 = semanticsNodeCopy3.unmergedConfig;
                                if (hasNext) {
                                    Map.Entry entry = (Map.Entry) it.next();
                                    Object key = entry.getKey();
                                    SemanticsNodeCopy semanticsNodeCopy4 = semanticsNodeCopy3;
                                    SemanticsPropertyKey semanticsPropertyKey3 = SemanticsProperties.HorizontalScrollAxisRange;
                                    if (Intrinsics.areEqual(key, semanticsPropertyKey3)) {
                                        i6 = i15;
                                    } else {
                                        i6 = i15;
                                        if (!Intrinsics.areEqual(entry.getKey(), SemanticsProperties.VerticalScrollAxisRange)) {
                                            z = false;
                                            LinkedHashMap linkedHashMap = semanticsConfiguration2.props;
                                            if (!z) {
                                                Object value = entry.getValue();
                                                Object obj = linkedHashMap.get((SemanticsPropertyKey) entry.getKey());
                                                if (obj == null) {
                                                    obj = null;
                                                }
                                                if (Intrinsics.areEqual(value, obj)) {
                                                    i7 = i16;
                                                    arrayList3 = arrayList5;
                                                    iArr3 = iArr4;
                                                    jArr3 = jArr4;
                                                    i8 = length;
                                                    semanticsNodeCopy = semanticsNodeCopy4;
                                                    i9 = i6;
                                                    c = '\b';
                                                    semanticsNode = semanticsNode2;
                                                    i10 = i14;
                                                    i14 = i10;
                                                    semanticsNode2 = semanticsNode;
                                                    i16 = i7;
                                                    semanticsNodeCopy3 = semanticsNodeCopy;
                                                    i15 = i9;
                                                    arrayList5 = arrayList3;
                                                    iArr4 = iArr3;
                                                    jArr4 = jArr3;
                                                    length = i8;
                                                }
                                            }
                                            semanticsPropertyKey = (SemanticsPropertyKey) entry.getKey();
                                            semanticsPropertyKey2 = SemanticsProperties.PaneTitle;
                                            if (Intrinsics.areEqual(semanticsPropertyKey, semanticsPropertyKey2)) {
                                                if (Intrinsics.areEqual(semanticsPropertyKey, SemanticsProperties.StateDescription) ? true : Intrinsics.areEqual(semanticsPropertyKey, SemanticsProperties.ToggleableState)) {
                                                    sendEventForVirtualView$default(this, semanticsNodeIdToAccessibilityVirtualNodeId(i16), 2048, 64, 8);
                                                    sendEventForVirtualView$default(this, semanticsNodeIdToAccessibilityVirtualNodeId(i16), 2048, 0, 8);
                                                    arrayList3 = arrayList5;
                                                    iArr3 = iArr4;
                                                    jArr3 = jArr4;
                                                    i8 = length;
                                                    c = '\b';
                                                    semanticsNodeCopy = semanticsNodeCopy4;
                                                    i9 = i6;
                                                    semanticsNode = semanticsNode2;
                                                    i7 = i16;
                                                } else {
                                                    int i17 = i14;
                                                    if (Intrinsics.areEqual(semanticsPropertyKey, SemanticsProperties.ProgressBarRangeInfo)) {
                                                        sendEventForVirtualView$default(this, semanticsNodeIdToAccessibilityVirtualNodeId(i16), 2048, 64, 8);
                                                        sendEventForVirtualView$default(this, semanticsNodeIdToAccessibilityVirtualNodeId(i16), 2048, 0, 8);
                                                        arrayList3 = arrayList5;
                                                        iArr3 = iArr4;
                                                        jArr3 = jArr4;
                                                        i8 = length;
                                                        c = '\b';
                                                        semanticsNodeCopy = semanticsNodeCopy4;
                                                        i9 = i6;
                                                        semanticsNode = semanticsNode2;
                                                        i7 = i16;
                                                    } else {
                                                        SemanticsPropertyKey semanticsPropertyKey4 = SemanticsProperties.Selected;
                                                        boolean areEqual = Intrinsics.areEqual(semanticsPropertyKey, semanticsPropertyKey4);
                                                        LayoutNode layoutNode = semanticsNode2.layoutNode;
                                                        arrayList3 = arrayList5;
                                                        LinkedHashMap linkedHashMap2 = semanticsConfiguration.props;
                                                        iArr3 = iArr4;
                                                        if (areEqual) {
                                                            Object obj2 = linkedHashMap2.get(SemanticsProperties.Role);
                                                            if (obj2 == null) {
                                                                obj2 = null;
                                                            }
                                                            Role role = (Role) obj2;
                                                            if (role == null ? false : Role.m504equalsimpl0(role.value, 4)) {
                                                                Object obj3 = linkedHashMap2.get(semanticsPropertyKey4);
                                                                if (obj3 == null) {
                                                                    obj3 = null;
                                                                }
                                                                if (Intrinsics.areEqual(obj3, Boolean.TRUE)) {
                                                                    AccessibilityEvent createEvent = createEvent(semanticsNodeIdToAccessibilityVirtualNodeId(i16), 4);
                                                                    SemanticsNode semanticsNode3 = new SemanticsNode(semanticsNode2.outerSemanticsNode, true, layoutNode, semanticsConfiguration);
                                                                    Object obj4 = semanticsNode3.getConfig().props.get(SemanticsProperties.ContentDescription);
                                                                    if (obj4 == null) {
                                                                        obj4 = null;
                                                                    }
                                                                    List list = (List) obj4;
                                                                    String fastJoinToString$default = list != null ? WindowCompat.fastJoinToString$default(",", list) : null;
                                                                    Object obj5 = semanticsNode3.getConfig().props.get(SemanticsProperties.Text);
                                                                    if (obj5 == null) {
                                                                        obj5 = null;
                                                                    }
                                                                    List list2 = (List) obj5;
                                                                    String fastJoinToString$default2 = list2 != null ? WindowCompat.fastJoinToString$default(",", list2) : null;
                                                                    if (fastJoinToString$default != null) {
                                                                        createEvent.setContentDescription(fastJoinToString$default);
                                                                    }
                                                                    if (fastJoinToString$default2 != null) {
                                                                        createEvent.getText().add(fastJoinToString$default2);
                                                                    }
                                                                    sendEvent(createEvent);
                                                                    semanticsNode = semanticsNode2;
                                                                    i7 = i16;
                                                                    jArr3 = jArr4;
                                                                    i8 = length;
                                                                    semanticsNodeCopy = semanticsNodeCopy4;
                                                                    i9 = i6;
                                                                    i10 = i17;
                                                                    c = '\b';
                                                                } else {
                                                                    c2 = '\b';
                                                                    sendEventForVirtualView$default(this, semanticsNodeIdToAccessibilityVirtualNodeId(i16), 2048, 0, 8);
                                                                }
                                                            } else {
                                                                c2 = '\b';
                                                                sendEventForVirtualView$default(this, semanticsNodeIdToAccessibilityVirtualNodeId(i16), 2048, 64, 8);
                                                                sendEventForVirtualView$default(this, semanticsNodeIdToAccessibilityVirtualNodeId(i16), 2048, 0, 8);
                                                            }
                                                            semanticsNode = semanticsNode2;
                                                            i7 = i16;
                                                            jArr3 = jArr4;
                                                            i8 = length;
                                                            semanticsNodeCopy = semanticsNodeCopy4;
                                                            i9 = i6;
                                                            i10 = i17;
                                                            c = c2;
                                                        } else if (Intrinsics.areEqual(semanticsPropertyKey, SemanticsProperties.ContentDescription)) {
                                                            int semanticsNodeIdToAccessibilityVirtualNodeId = semanticsNodeIdToAccessibilityVirtualNodeId(i16);
                                                            Object value2 = entry.getValue();
                                                            Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                            sendEventForVirtualView(semanticsNodeIdToAccessibilityVirtualNodeId, 2048, 4, (List) value2);
                                                            semanticsNode = semanticsNode2;
                                                            i7 = i16;
                                                            jArr3 = jArr4;
                                                            i8 = length;
                                                            c = '\b';
                                                            semanticsNodeCopy = semanticsNodeCopy4;
                                                            i9 = i6;
                                                        } else {
                                                            SemanticsPropertyKey semanticsPropertyKey5 = SemanticsProperties.EditableText;
                                                            String str2 = "";
                                                            if (Intrinsics.areEqual(semanticsPropertyKey, semanticsPropertyKey5)) {
                                                                if (linkedHashMap2.containsKey(SemanticsActions.SetText)) {
                                                                    Object obj6 = linkedHashMap.get(semanticsPropertyKey5);
                                                                    if (obj6 == null) {
                                                                        obj6 = null;
                                                                    }
                                                                    AnnotatedString annotatedString = (AnnotatedString) obj6;
                                                                    if (annotatedString == null) {
                                                                        annotatedString = "";
                                                                    }
                                                                    Object obj7 = linkedHashMap2.get(semanticsPropertyKey5);
                                                                    if (obj7 == null) {
                                                                        obj7 = null;
                                                                    }
                                                                    CharSequence charSequence = (AnnotatedString) obj7;
                                                                    if (charSequence == null) {
                                                                        charSequence = "";
                                                                    }
                                                                    CharSequence trimToSize = trimToSize(charSequence);
                                                                    int length2 = annotatedString.length();
                                                                    int length3 = charSequence.length();
                                                                    int i18 = length2 > length3 ? length3 : length2;
                                                                    SemanticsNode semanticsNode4 = semanticsNode2;
                                                                    int i19 = 0;
                                                                    while (true) {
                                                                        jArr3 = jArr4;
                                                                        if (i19 >= i18) {
                                                                            i8 = length;
                                                                            break;
                                                                        }
                                                                        i8 = length;
                                                                        if (annotatedString.charAt(i19) != charSequence.charAt(i19)) {
                                                                            break;
                                                                        }
                                                                        i19++;
                                                                        jArr4 = jArr3;
                                                                        length = i8;
                                                                    }
                                                                    int i20 = 0;
                                                                    while (i20 < i18 - i19) {
                                                                        int i21 = i18;
                                                                        if (annotatedString.charAt((length2 - 1) - i20) != charSequence.charAt((length3 - 1) - i20)) {
                                                                            break;
                                                                        }
                                                                        i20++;
                                                                        i18 = i21;
                                                                    }
                                                                    int i22 = (length2 - i20) - i19;
                                                                    int i23 = (length3 - i20) - i19;
                                                                    SemanticsPropertyKey semanticsPropertyKey6 = SemanticsProperties.Password;
                                                                    boolean containsKey = linkedHashMap.containsKey(semanticsPropertyKey6);
                                                                    boolean containsKey2 = linkedHashMap2.containsKey(semanticsPropertyKey6);
                                                                    boolean containsKey3 = linkedHashMap.containsKey(SemanticsProperties.EditableText);
                                                                    boolean z4 = containsKey3 && !containsKey && containsKey2;
                                                                    boolean z5 = containsKey3 && containsKey && !containsKey2;
                                                                    if (z4 || z5) {
                                                                        int semanticsNodeIdToAccessibilityVirtualNodeId2 = semanticsNodeIdToAccessibilityVirtualNodeId(i16);
                                                                        Integer valueOf = Integer.valueOf(length3);
                                                                        semanticsNode = semanticsNode4;
                                                                        semanticsNodeCopy2 = semanticsNodeCopy4;
                                                                        i7 = i16;
                                                                        i9 = i6;
                                                                        i11 = i17;
                                                                        c3 = '\b';
                                                                        createTextSelectionChangedEvent = createTextSelectionChangedEvent(semanticsNodeIdToAccessibilityVirtualNodeId2, 0, 0, valueOf, trimToSize);
                                                                    } else {
                                                                        createTextSelectionChangedEvent = createEvent(semanticsNodeIdToAccessibilityVirtualNodeId(i16), 16);
                                                                        createTextSelectionChangedEvent.setFromIndex(i19);
                                                                        createTextSelectionChangedEvent.setRemovedCount(i22);
                                                                        createTextSelectionChangedEvent.setAddedCount(i23);
                                                                        createTextSelectionChangedEvent.setBeforeText(annotatedString);
                                                                        createTextSelectionChangedEvent.getText().add(trimToSize);
                                                                        i7 = i16;
                                                                        c3 = '\b';
                                                                        semanticsNodeCopy2 = semanticsNodeCopy4;
                                                                        i9 = i6;
                                                                        i11 = i17;
                                                                        semanticsNode = semanticsNode4;
                                                                    }
                                                                    createTextSelectionChangedEvent.setClassName("android.widget.EditText");
                                                                    sendEvent(createTextSelectionChangedEvent);
                                                                    if (z4 || z5) {
                                                                        long j3 = ((TextRange) semanticsConfiguration.get(SemanticsProperties.TextSelectionRange)).packedValue;
                                                                        createTextSelectionChangedEvent.setFromIndex((int) (j3 >> 32));
                                                                        createTextSelectionChangedEvent.setToIndex((int) (j3 & 4294967295L));
                                                                        sendEvent(createTextSelectionChangedEvent);
                                                                    }
                                                                } else {
                                                                    semanticsNode = semanticsNode2;
                                                                    i7 = i16;
                                                                    jArr3 = jArr4;
                                                                    i8 = length;
                                                                    c3 = '\b';
                                                                    semanticsNodeCopy2 = semanticsNodeCopy4;
                                                                    i9 = i6;
                                                                    i11 = i17;
                                                                    sendEventForVirtualView$default(this, semanticsNodeIdToAccessibilityVirtualNodeId(i7), 2048, 2, 8);
                                                                }
                                                                i10 = i11;
                                                                semanticsNodeCopy = semanticsNodeCopy2;
                                                                c = c3;
                                                            } else {
                                                                semanticsNode = semanticsNode2;
                                                                i7 = i16;
                                                                jArr3 = jArr4;
                                                                i8 = length;
                                                                i9 = i6;
                                                                i10 = i17;
                                                                SemanticsPropertyKey semanticsPropertyKey7 = SemanticsProperties.TextSelectionRange;
                                                                boolean areEqual2 = Intrinsics.areEqual(semanticsPropertyKey, semanticsPropertyKey7);
                                                                int i24 = semanticsNode.id;
                                                                if (areEqual2) {
                                                                    Object obj8 = linkedHashMap2.get(semanticsPropertyKey5);
                                                                    if (obj8 == null) {
                                                                        obj8 = null;
                                                                    }
                                                                    AnnotatedString annotatedString2 = (AnnotatedString) obj8;
                                                                    if (annotatedString2 != null && (str = annotatedString2.text) != null) {
                                                                        str2 = str;
                                                                    }
                                                                    TextRange textRange = (TextRange) semanticsConfiguration.get(semanticsPropertyKey7);
                                                                    int semanticsNodeIdToAccessibilityVirtualNodeId3 = semanticsNodeIdToAccessibilityVirtualNodeId(i7);
                                                                    long j4 = textRange.packedValue;
                                                                    semanticsNodeCopy = semanticsNodeCopy4;
                                                                    c = '\b';
                                                                    sendEvent(createTextSelectionChangedEvent(semanticsNodeIdToAccessibilityVirtualNodeId3, Integer.valueOf((int) (j4 >> 32)), Integer.valueOf((int) (j4 & 4294967295L)), Integer.valueOf(str2.length()), trimToSize(str2)));
                                                                    sendPendingTextTraversedAtGranularityEvent(i24);
                                                                    i10 = i10;
                                                                } else {
                                                                    semanticsNodeCopy = semanticsNodeCopy4;
                                                                    c = '\b';
                                                                    if (Intrinsics.areEqual(semanticsPropertyKey, semanticsPropertyKey3) ? true : Intrinsics.areEqual(semanticsPropertyKey, SemanticsProperties.VerticalScrollAxisRange)) {
                                                                        notifySubtreeAccessibilityStateChangedIfNeeded(layoutNode);
                                                                        int size = arrayList4.size();
                                                                        int i25 = 0;
                                                                        while (true) {
                                                                            if (i25 >= size) {
                                                                                scrollObservationScope2 = null;
                                                                                break;
                                                                            } else {
                                                                                if (((ScrollObservationScope) arrayList4.get(i25)).semanticsNodeId == i7) {
                                                                                    scrollObservationScope2 = (ScrollObservationScope) arrayList4.get(i25);
                                                                                    break;
                                                                                }
                                                                                i25++;
                                                                            }
                                                                        }
                                                                        Intrinsics.checkNotNull(scrollObservationScope2);
                                                                        Object obj9 = linkedHashMap2.get(semanticsPropertyKey3);
                                                                        if (obj9 == null) {
                                                                            obj9 = null;
                                                                        }
                                                                        scrollObservationScope2.horizontalScrollAxisRange = (ScrollAxisRange) obj9;
                                                                        Object obj10 = linkedHashMap2.get(SemanticsProperties.VerticalScrollAxisRange);
                                                                        if (obj10 == null) {
                                                                            obj10 = null;
                                                                        }
                                                                        scrollObservationScope2.verticalScrollAxisRange = (ScrollAxisRange) obj10;
                                                                        if (scrollObservationScope2.allScopes.contains(scrollObservationScope2)) {
                                                                            this.view.getSnapshotObserver().observeReads$ui_release(scrollObservationScope2, this.scheduleScrollEventIfNeededLambda, new Recomposer$performRecompose$1$1(scrollObservationScope2, 16, this));
                                                                        }
                                                                    } else if (Intrinsics.areEqual(semanticsPropertyKey, SemanticsProperties.Focused)) {
                                                                        Object value3 = entry.getValue();
                                                                        Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type kotlin.Boolean");
                                                                        if (((Boolean) value3).booleanValue()) {
                                                                            sendEvent(createEvent(semanticsNodeIdToAccessibilityVirtualNodeId(i24), 8));
                                                                        }
                                                                        sendEventForVirtualView$default(this, semanticsNodeIdToAccessibilityVirtualNodeId(i24), 2048, 0, 8);
                                                                    } else {
                                                                        SemanticsPropertyKey semanticsPropertyKey8 = SemanticsActions.CustomActions;
                                                                        if (Intrinsics.areEqual(semanticsPropertyKey, semanticsPropertyKey8)) {
                                                                            List list3 = (List) semanticsConfiguration.get(semanticsPropertyKey8);
                                                                            Object obj11 = linkedHashMap.get(semanticsPropertyKey8);
                                                                            if (obj11 == null) {
                                                                                obj11 = null;
                                                                            }
                                                                            List list4 = (List) obj11;
                                                                            if (list4 != null) {
                                                                                LinkedHashSet linkedHashSet = new LinkedHashSet();
                                                                                if (list3.size() > 0) {
                                                                                    list3.get(0).getClass();
                                                                                    throw new ClassCastException();
                                                                                }
                                                                                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                                                                                if (list4.size() > 0) {
                                                                                    list4.get(0).getClass();
                                                                                    throw new ClassCastException();
                                                                                }
                                                                                if (linkedHashSet.containsAll(linkedHashSet2)) {
                                                                                }
                                                                                z3 = true;
                                                                            } else if (!list3.isEmpty()) {
                                                                                i14 = i10;
                                                                                semanticsNode2 = semanticsNode;
                                                                                i16 = i7;
                                                                                semanticsNodeCopy3 = semanticsNodeCopy;
                                                                                i15 = i9;
                                                                                arrayList5 = arrayList3;
                                                                                iArr4 = iArr3;
                                                                                jArr4 = jArr3;
                                                                                length = i8;
                                                                                z3 = true;
                                                                            }
                                                                        } else {
                                                                            if (entry.getValue() instanceof AccessibilityAction) {
                                                                                Object value4 = entry.getValue();
                                                                                Intrinsics.checkNotNull(value4, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                                                                                AccessibilityAction accessibilityAction = (AccessibilityAction) value4;
                                                                                Object obj12 = linkedHashMap.get((SemanticsPropertyKey) entry.getKey());
                                                                                if (obj12 == null) {
                                                                                    obj12 = null;
                                                                                }
                                                                                if (accessibilityAction != obj12) {
                                                                                    if (obj12 instanceof AccessibilityAction) {
                                                                                        AccessibilityAction accessibilityAction2 = (AccessibilityAction) obj12;
                                                                                        if (Intrinsics.areEqual(accessibilityAction.label, accessibilityAction2.label)) {
                                                                                            Function function = accessibilityAction2.action;
                                                                                            Function function2 = accessibilityAction.action;
                                                                                            if (function2 == null) {
                                                                                            }
                                                                                            if (function2 != null) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    z2 = false;
                                                                                }
                                                                                z2 = true;
                                                                            }
                                                                            z3 = true;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        i14 = i10;
                                                        semanticsNode2 = semanticsNode;
                                                        i16 = i7;
                                                        semanticsNodeCopy3 = semanticsNodeCopy;
                                                        i15 = i9;
                                                        arrayList5 = arrayList3;
                                                        iArr4 = iArr3;
                                                        jArr4 = jArr3;
                                                        length = i8;
                                                    }
                                                    i10 = i17;
                                                    i14 = i10;
                                                    semanticsNode2 = semanticsNode;
                                                    i16 = i7;
                                                    semanticsNodeCopy3 = semanticsNodeCopy;
                                                    i15 = i9;
                                                    arrayList5 = arrayList3;
                                                    iArr4 = iArr3;
                                                    jArr4 = jArr3;
                                                    length = i8;
                                                }
                                            } else {
                                                Object value5 = entry.getValue();
                                                Intrinsics.checkNotNull(value5, "null cannot be cast to non-null type kotlin.String");
                                                String str3 = (String) value5;
                                                if (linkedHashMap.containsKey(semanticsPropertyKey2)) {
                                                    sendPaneChangeEvents(i16, 8, str3);
                                                    i7 = i16;
                                                    arrayList3 = arrayList5;
                                                    iArr3 = iArr4;
                                                    jArr3 = jArr4;
                                                    i8 = length;
                                                    semanticsNodeCopy = semanticsNodeCopy4;
                                                    i9 = i6;
                                                    semanticsNode = semanticsNode2;
                                                    c = '\b';
                                                }
                                                i7 = i16;
                                                arrayList3 = arrayList5;
                                                iArr3 = iArr4;
                                                jArr3 = jArr4;
                                                i8 = length;
                                                semanticsNodeCopy = semanticsNodeCopy4;
                                                i9 = i6;
                                                c = '\b';
                                                semanticsNode = semanticsNode2;
                                            }
                                            i10 = i14;
                                            i14 = i10;
                                            semanticsNode2 = semanticsNode;
                                            i16 = i7;
                                            semanticsNodeCopy3 = semanticsNodeCopy;
                                            i15 = i9;
                                            arrayList5 = arrayList3;
                                            iArr4 = iArr3;
                                            jArr4 = jArr3;
                                            length = i8;
                                        }
                                    }
                                    int size2 = arrayList5.size();
                                    int i26 = 0;
                                    while (true) {
                                        if (i26 >= size2) {
                                            scrollObservationScope = null;
                                            break;
                                        }
                                        int i27 = size2;
                                        if (((ScrollObservationScope) arrayList5.get(i26)).semanticsNodeId == i16) {
                                            scrollObservationScope = (ScrollObservationScope) arrayList5.get(i26);
                                            break;
                                        } else {
                                            i26++;
                                            size2 = i27;
                                        }
                                    }
                                    if (scrollObservationScope != null) {
                                        z = false;
                                    } else {
                                        scrollObservationScope = new ScrollObservationScope(i16, arrayList4);
                                        z = true;
                                    }
                                    arrayList4.add(scrollObservationScope);
                                    LinkedHashMap linkedHashMap3 = semanticsConfiguration2.props;
                                    if (!z) {
                                    }
                                    semanticsPropertyKey = (SemanticsPropertyKey) entry.getKey();
                                    semanticsPropertyKey2 = SemanticsProperties.PaneTitle;
                                    if (Intrinsics.areEqual(semanticsPropertyKey, semanticsPropertyKey2)) {
                                    }
                                    i10 = i14;
                                    i14 = i10;
                                    semanticsNode2 = semanticsNode;
                                    i16 = i7;
                                    semanticsNodeCopy3 = semanticsNodeCopy;
                                    i15 = i9;
                                    arrayList5 = arrayList3;
                                    iArr4 = iArr3;
                                    jArr4 = jArr3;
                                    length = i8;
                                } else {
                                    int i28 = i16;
                                    i2 = i15;
                                    arrayList2 = arrayList5;
                                    iArr2 = iArr4;
                                    jArr2 = jArr4;
                                    i4 = length;
                                    i5 = 8;
                                    SemanticsNode semanticsNode5 = semanticsNode2;
                                    i3 = i14;
                                    if (!z3) {
                                        Iterator it2 = semanticsConfiguration2.iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                z3 = false;
                                                break;
                                            }
                                            if (!semanticsNode5.getConfig().props.containsKey((SemanticsPropertyKey) ((Map.Entry) it2.next()).getKey())) {
                                                z3 = true;
                                                break;
                                            }
                                        }
                                    }
                                    if (z3) {
                                        sendEventForVirtualView$default(this, semanticsNodeIdToAccessibilityVirtualNodeId(i28), 2048, 0, 8);
                                    }
                                }
                            }
                        }
                    }
                    i2 = i15;
                    i3 = i14;
                    arrayList2 = arrayList5;
                    iArr2 = iArr4;
                    jArr2 = jArr4;
                    i4 = length;
                    i5 = i13;
                    j2 >>= i5;
                    i15 = i2 + 1;
                    mutableIntObjectMap2 = mutableIntObjectMap;
                    i14 = i3;
                    i13 = i5;
                    arrayList5 = arrayList2;
                    iArr4 = iArr2;
                    jArr4 = jArr2;
                    length = i4;
                }
                arrayList = arrayList5;
                iArr = iArr4;
                jArr = jArr4;
                int i29 = length;
                if (i14 != i13) {
                    return;
                } else {
                    i = i29;
                }
            } else {
                arrayList = arrayList5;
                iArr = iArr4;
                jArr = jArr4;
                i = length;
            }
            if (i12 == i) {
                return;
            }
            i12++;
            mutableIntObjectMap2 = mutableIntObjectMap;
            length = i;
            arrayList5 = arrayList;
            iArr4 = iArr;
            jArr4 = jArr;
        }
    }

    public final void sendSubtreeChangeAccessibilityEvents(LayoutNode layoutNode, MutableIntSet mutableIntSet) {
        SemanticsConfiguration collapsedSemantics$ui_release;
        if (layoutNode.isAttached() && !this.view.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(layoutNode)) {
            LayoutNode layoutNode2 = null;
            if (!layoutNode.nodes.m457hasH91voCI$ui_release(8)) {
                layoutNode = layoutNode.getParent$ui_release();
                while (true) {
                    if (layoutNode == null) {
                        layoutNode = null;
                        break;
                    } else if (layoutNode.nodes.m457hasH91voCI$ui_release(8)) {
                        break;
                    } else {
                        layoutNode = layoutNode.getParent$ui_release();
                    }
                }
            }
            if (layoutNode == null || (collapsedSemantics$ui_release = layoutNode.getCollapsedSemantics$ui_release()) == null) {
                return;
            }
            if (!collapsedSemantics$ui_release.isMergingSemanticsOfDescendants) {
                LayoutNode parent$ui_release = layoutNode.getParent$ui_release();
                while (true) {
                    if (parent$ui_release != null) {
                        SemanticsConfiguration collapsedSemantics$ui_release2 = parent$ui_release.getCollapsedSemantics$ui_release();
                        if (collapsedSemantics$ui_release2 != null && collapsedSemantics$ui_release2.isMergingSemanticsOfDescendants) {
                            layoutNode2 = parent$ui_release;
                            break;
                        }
                        parent$ui_release = parent$ui_release.getParent$ui_release();
                    } else {
                        break;
                    }
                }
                if (layoutNode2 != null) {
                    layoutNode = layoutNode2;
                }
            }
            int i = layoutNode.semanticsId;
            if (mutableIntSet.add(i)) {
                sendEventForVirtualView$default(this, semanticsNodeIdToAccessibilityVirtualNodeId(i), 2048, 1, 8);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r0v18, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r0v8, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    public final void sendTypeViewScrolledAccessibilityEvent(LayoutNode layoutNode) {
        if (layoutNode.isAttached() && !this.view.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(layoutNode)) {
            int i = layoutNode.semanticsId;
            ScrollAxisRange scrollAxisRange = (ScrollAxisRange) this.pendingHorizontalScrollEvents.get(i);
            ScrollAxisRange scrollAxisRange2 = (ScrollAxisRange) this.pendingVerticalScrollEvents.get(i);
            if (scrollAxisRange == null && scrollAxisRange2 == null) {
                return;
            }
            AccessibilityEvent createEvent = createEvent(i, 4096);
            if (scrollAxisRange != null) {
                createEvent.setScrollX((int) ((Number) scrollAxisRange.value.invoke()).floatValue());
                createEvent.setMaxScrollX((int) ((Number) scrollAxisRange.maxValue.invoke()).floatValue());
            }
            if (scrollAxisRange2 != null) {
                createEvent.setScrollY((int) ((Number) scrollAxisRange2.value.invoke()).floatValue());
                createEvent.setMaxScrollY((int) ((Number) scrollAxisRange2.maxValue.invoke()).floatValue());
            }
            sendEvent(createEvent);
        }
    }

    public final boolean setAccessibilitySelection(SemanticsNode semanticsNode, int i, int i2, boolean z) {
        String iterableTextForAccessibility;
        SemanticsConfiguration semanticsConfiguration = semanticsNode.unmergedConfig;
        SemanticsPropertyKey semanticsPropertyKey = SemanticsActions.SetSelection;
        if (semanticsConfiguration.props.containsKey(semanticsPropertyKey) && InvertMatrixKt.access$enabled(semanticsNode)) {
            Function3 function3 = (Function3) ((AccessibilityAction) semanticsNode.unmergedConfig.get(semanticsPropertyKey)).action;
            if (function3 != null) {
                return ((Boolean) function3.invoke(Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
            }
            return false;
        }
        if ((i == i2 && i2 == this.accessibilityCursorPosition) || (iterableTextForAccessibility = getIterableTextForAccessibility(semanticsNode)) == null) {
            return false;
        }
        if (i < 0 || i != i2 || i2 > iterableTextForAccessibility.length()) {
            i = -1;
        }
        this.accessibilityCursorPosition = i;
        boolean z2 = iterableTextForAccessibility.length() > 0;
        int i3 = semanticsNode.id;
        sendEvent(createTextSelectionChangedEvent(semanticsNodeIdToAccessibilityVirtualNodeId(i3), z2 ? Integer.valueOf(this.accessibilityCursorPosition) : null, z2 ? Integer.valueOf(this.accessibilityCursorPosition) : null, z2 ? Integer.valueOf(iterableTextForAccessibility.length()) : null, iterableTextForAccessibility));
        sendPendingTextTraversedAtGranularityEvent(i3);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00ce A[LOOP:1: B:8:0x002f->B:26:0x00ce, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d1 A[EDGE_INSN: B:27:0x00d1->B:34:0x00d1 BREAK  A[LOOP:1: B:8:0x002f->B:26:0x00ce], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList subtreeSortedByGeometryGrouping(ArrayList arrayList, boolean z) {
        MutableIntObjectMap mutableIntObjectMap = IntObjectMapKt.EmptyIntObjectMap;
        MutableIntObjectMap mutableIntObjectMap2 = new MutableIntObjectMap();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            geometryDepthFirstSearch((SemanticsNode) arrayList.get(i), arrayList2, mutableIntObjectMap2);
        }
        ArrayList arrayList3 = new ArrayList();
        int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(arrayList2);
        if (lastIndex >= 0) {
            int i2 = 0;
            while (true) {
                SemanticsNode semanticsNode = (SemanticsNode) arrayList2.get(i2);
                if (i2 != 0) {
                    Rect boundsInWindow = semanticsNode.getBoundsInWindow();
                    Rect boundsInWindow2 = semanticsNode.getBoundsInWindow();
                    float f = boundsInWindow.top;
                    float f2 = boundsInWindow2.bottom;
                    boolean z2 = f >= f2;
                    int lastIndex2 = CollectionsKt__CollectionsKt.getLastIndex(arrayList3);
                    if (lastIndex2 >= 0) {
                        int i3 = 0;
                        while (true) {
                            Rect rect = (Rect) ((Pair) arrayList3.get(i3)).first;
                            float f3 = rect.top;
                            float f4 = rect.bottom;
                            boolean z3 = f3 >= f4;
                            if (!z2 && !z3 && Math.max(f, f3) < Math.min(f2, f4)) {
                                arrayList3.set(i3, new Pair(new Rect(Math.max(rect.left, 0.0f), Math.max(rect.top, f), Math.min(rect.right, Float.POSITIVE_INFINITY), Math.min(f4, f2)), ((Pair) arrayList3.get(i3)).second));
                                ((List) ((Pair) arrayList3.get(i3)).second).add(semanticsNode);
                                break;
                            }
                            if (i3 == lastIndex2) {
                                break;
                            }
                            i3++;
                        }
                        if (i2 != lastIndex) {
                            break;
                        }
                        i2++;
                    }
                }
                arrayList3.add(new Pair(semanticsNode.getBoundsInWindow(), CollectionsKt__CollectionsKt.mutableListOf(semanticsNode)));
                if (i2 != lastIndex) {
                }
            }
        }
        CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList3, LtrBoundsComparator.INSTANCE$2);
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        for (int i4 = 0; i4 < size2; i4++) {
            Pair pair = (Pair) arrayList3.get(i4);
            CollectionsKt__MutableCollectionsJVMKt.sortWith((List) pair.second, new DriveNameOrder(2, new TrackSort$comparator$$inlined$thenBy$1(z ? LtrBoundsComparator.INSTANCE$1 : LtrBoundsComparator.INSTANCE)));
            arrayList4.addAll((Collection) pair.second);
        }
        CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList4, new ComposerKt$$ExternalSyntheticLambda1(2));
        int i5 = 0;
        while (i5 <= CollectionsKt__CollectionsKt.getLastIndex(arrayList4)) {
            List list = (List) mutableIntObjectMap2.get(((SemanticsNode) arrayList4.get(i5)).id);
            if (list != null) {
                if (isScreenReaderFocusable((SemanticsNode) arrayList4.get(i5))) {
                    i5++;
                } else {
                    arrayList4.remove(i5);
                }
                arrayList4.addAll(i5, list);
                i5 += list.size();
            } else {
                i5++;
            }
        }
        return arrayList4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0140, code lost:
    
        r28 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x014e, code lost:
    
        if (((r0 & ((~r0) << 6)) & (-9187201950435737472L)) == 0) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0150, code lost:
    
        r24 = -1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateSemanticsNodesCopyAndPanes() {
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int i;
        int i2;
        int[] iArr2;
        int i3;
        int i4;
        MutableIntSet mutableIntSet = new MutableIntSet();
        MutableIntSet mutableIntSet2 = this.paneDisplayed;
        int[] iArr3 = mutableIntSet2.elements;
        long[] jArr3 = mutableIntSet2.metadata;
        int length = jArr3.length - 2;
        MutableIntObjectMap mutableIntObjectMap = this.previousSemanticsNodes;
        char c = 7;
        long j = -9187201950435737472L;
        int i5 = 8;
        if (length >= 0) {
            int i6 = 0;
            while (true) {
                long j2 = jArr3[i6];
                if ((((~j2) << c) & j2 & j) != j) {
                    int i7 = 8 - ((~(i6 - length)) >>> 31);
                    for (int i8 = 0; i8 < i7; i8++) {
                        if ((j2 & 255) < 128) {
                            int i9 = iArr3[(i6 << 3) + i8];
                            SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) getCurrentSemanticsNodes().get(i9);
                            SemanticsNode semanticsNode = semanticsNodeWithAdjustedBounds != null ? semanticsNodeWithAdjustedBounds.semanticsNode : null;
                            if (semanticsNode != null) {
                                if (semanticsNode.unmergedConfig.props.containsKey(SemanticsProperties.PaneTitle)) {
                                }
                            }
                            mutableIntSet.add(i9);
                            SemanticsNodeCopy semanticsNodeCopy = (SemanticsNodeCopy) mutableIntObjectMap.get(i9);
                            if (semanticsNodeCopy != null) {
                                Object obj = semanticsNodeCopy.unmergedConfig.props.get(SemanticsProperties.PaneTitle);
                                r20 = obj != 0 ? obj : null;
                            }
                            sendPaneChangeEvents(i9, 32, r20);
                        }
                        j2 >>= 8;
                    }
                    if (i7 != 8) {
                        break;
                    }
                }
                if (i6 == length) {
                    break;
                }
                i6++;
                c = 7;
                j = -9187201950435737472L;
            }
        }
        int[] iArr4 = mutableIntSet.elements;
        long[] jArr4 = mutableIntSet.metadata;
        int length2 = jArr4.length - 2;
        if (length2 >= 0) {
            int i10 = 0;
            while (true) {
                long j3 = jArr4[i10];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length2)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j3 & 255) < 128) {
                            int i13 = iArr4[(i10 << 3) + i12];
                            int hashCode = Integer.hashCode(i13) * (-862048943);
                            int i14 = hashCode ^ (hashCode << 16);
                            int i15 = i14 & 127;
                            int i16 = mutableIntSet2._capacity;
                            int i17 = (i14 >>> 7) & i16;
                            int i18 = 0;
                            while (true) {
                                long[] jArr5 = mutableIntSet2.metadata;
                                int i19 = i17 >> 3;
                                jArr2 = jArr4;
                                int i20 = (i17 & 7) << 3;
                                long j4 = (jArr5[i19] >>> i20) | ((jArr5[i19 + 1] << (64 - i20)) & ((-i20) >> 63));
                                iArr2 = iArr4;
                                i = length2;
                                long j5 = (i15 * 72340172838076673L) ^ j4;
                                long j6 = (j5 - 72340172838076673L) & (~j5) & (-9187201950435737472L);
                                while (true) {
                                    if (j6 == 0) {
                                        break;
                                    }
                                    i4 = (i17 + (Long.numberOfTrailingZeros(j6) >> 3)) & i16;
                                    int i21 = i15;
                                    if (mutableIntSet2.elements[i4] == i13) {
                                        break;
                                    }
                                    j6 &= j6 - 1;
                                    i15 = i21;
                                }
                                i18 += 8;
                                i17 = (i17 + i18) & i16;
                                iArr4 = iArr2;
                                length2 = i;
                                jArr4 = jArr2;
                                i15 = i3;
                            }
                            int i22 = i4;
                            if (i22 >= 0) {
                                mutableIntSet2.removeElementAt(i22);
                            }
                            i2 = 8;
                        } else {
                            jArr2 = jArr4;
                            i = length2;
                            i2 = i5;
                            iArr2 = iArr4;
                        }
                        j3 >>= i2;
                        i12++;
                        iArr4 = iArr2;
                        length2 = i;
                        jArr4 = jArr2;
                        i5 = i2;
                    }
                    jArr = jArr4;
                    int i23 = length2;
                    int i24 = i5;
                    iArr = iArr4;
                    if (i11 != i24) {
                        break;
                    } else {
                        length2 = i23;
                    }
                } else {
                    jArr = jArr4;
                    iArr = iArr4;
                }
                if (i10 == length2) {
                    break;
                }
                i10++;
                iArr4 = iArr;
                jArr4 = jArr;
                i5 = 8;
            }
        }
        mutableIntObjectMap.clear();
        MutableIntObjectMap currentSemanticsNodes = getCurrentSemanticsNodes();
        int[] iArr5 = currentSemanticsNodes.keys;
        Object[] objArr = currentSemanticsNodes.values;
        long[] jArr6 = currentSemanticsNodes.metadata;
        int length3 = jArr6.length - 2;
        if (length3 >= 0) {
            int i25 = 0;
            while (true) {
                long j7 = jArr6[i25];
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i26 = 8 - ((~(i25 - length3)) >>> 31);
                    for (int i27 = 0; i27 < i26; i27++) {
                        if ((j7 & 255) < 128) {
                            int i28 = (i25 << 3) + i27;
                            int i29 = iArr5[i28];
                            SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds2 = (SemanticsNodeWithAdjustedBounds) objArr[i28];
                            SemanticsConfiguration semanticsConfiguration = semanticsNodeWithAdjustedBounds2.semanticsNode.unmergedConfig;
                            SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.PaneTitle;
                            boolean containsKey = semanticsConfiguration.props.containsKey(semanticsPropertyKey);
                            SemanticsNode semanticsNode2 = semanticsNodeWithAdjustedBounds2.semanticsNode;
                            if (containsKey && mutableIntSet2.add(i29)) {
                                sendPaneChangeEvents(i29, 16, (String) semanticsNode2.unmergedConfig.get(semanticsPropertyKey));
                            }
                            mutableIntObjectMap.set(i29, new SemanticsNodeCopy(semanticsNode2, getCurrentSemanticsNodes()));
                        }
                        j7 >>= 8;
                    }
                    androidComposeViewAccessibilityDelegateCompat = this;
                    if (i26 != 8) {
                        break;
                    }
                } else {
                    androidComposeViewAccessibilityDelegateCompat = this;
                }
                if (i25 == length3) {
                    break;
                } else {
                    i25++;
                }
            }
        } else {
            androidComposeViewAccessibilityDelegateCompat = this;
        }
        androidComposeViewAccessibilityDelegateCompat.previousSemanticsRoot = new SemanticsNodeCopy(androidComposeViewAccessibilityDelegateCompat.view.getSemanticsOwner().getUnmergedRootSemanticsNode(), getCurrentSemanticsNodes());
    }
}
