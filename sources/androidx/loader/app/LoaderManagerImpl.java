package androidx.loader.app;

import android.content.ClipDescription;
import android.content.Context;
import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.inputmethod.InputMethodManager;
import androidx.collection.MutableIntIntMap;
import androidx.collection.MutableIntList;
import androidx.collection.MutableObjectIntMap;
import androidx.collection.ObjectIntMapKt;
import androidx.collection.SparseArrayCompat;
import androidx.collection.internal.Lock;
import androidx.collection.internal.RuntimeHelpersKt;
import androidx.compose.foundation.layout.FlowLayoutBuildingBlocks;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory;
import androidx.compose.material3.internal.MappedInteractionSource;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Latch$await$2$2;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.Pending$keyMap$2;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.saveable.SaveableHolder;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputEventData;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.SubcomposeSlotReusePolicy;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.DepthSortedSet$DepthComparator$1;
import androidx.compose.ui.node.GlobalPositionAwareModifierNode;
import androidx.compose.ui.node.InnerNodeCoordinator;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.Snake;
import androidx.compose.ui.node.TreeSet;
import androidx.compose.ui.platform.AccessibilityIterators$AbstractTextSegmentIterator;
import androidx.compose.ui.platform.AccessibilityIterators$PageTextSegmentIterator;
import androidx.compose.ui.platform.AccessibilityIterators$ParagraphTextSegmentIterator;
import androidx.compose.ui.platform.AccessibilityIterators$WordTextSegmentIterator;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.AndroidComposeView$focusSearch$1;
import androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat;
import androidx.compose.ui.platform.InvertMatrixKt;
import androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.CollectionInfo;
import androidx.compose.ui.semantics.ProgressBarRangeInfo;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.ScrollAxisRange;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesAndroid;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.state.ToggleableState;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.AnnotatedStringKt;
import androidx.compose.ui.text.LinkAnnotation;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.UrlAnnotation;
import androidx.compose.ui.text.VerbatimTtsAnnotation;
import androidx.compose.ui.text.android.selection.SegmentFinder;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.EditCommand;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.platform.ComposeClickableSpan;
import androidx.compose.ui.text.platform.extensions.LocaleListHelperMethods;
import androidx.compose.ui.text.style.ColorStyle;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextForegroundStyle;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.graphics.Insets;
import androidx.core.os.BuildCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.emoji2.text.EmojiProcessor$EmojiProcessCallback;
import androidx.emoji2.text.TypefaceEmojiRasterizer;
import androidx.emoji2.text.TypefaceEmojiSpan;
import androidx.emoji2.text.UnprecomputeTextOnModificationSpannable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.fragment.app.FragmentManagerImpl;
import androidx.fragment.app.FragmentManagerViewModel;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.common.FlagSet;
import androidx.media3.common.util.TimedValueQueue;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DefaultDataSource;
import androidx.media3.datasource.ResolvingDataSource;
import androidx.media3.extractor.ts.TsUtil;
import androidx.media3.extractor.wav.WavFormat;
import androidx.tracing.Trace;
import coil.ImageLoader$Builder;
import coil.network.HttpException;
import coil.util.Collections;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import com.google.android.gms.auth.api.signin.internal.zbc;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.R;
import com.sonora.player.audio.EQRouteMemory$start$4;
import java.io.PrintWriter;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Function;
import kotlin.LazyThreadSafetyMode;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatRange;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import okhttp3.internal.http2.Hpack;
import okhttp3.internal.http2.Huffman;

/* loaded from: classes.dex */
public final class LoaderManagerImpl implements SubcomposeSlotReusePolicy, Flow, Saver, SegmentFinder, EmojiProcessor$EmojiProcessCallback, DataSource.Factory {
    public final /* synthetic */ int $r8$classId;
    public Object mLifecycleOwner;
    public Object mLoaderViewModel;

    public final class LoaderInfo extends MutableLiveData {
        public LifecycleOwner mLifecycleOwner;
        public final zbc mLoader;
        public FlagSet.Builder mObserver;

        public LoaderInfo(zbc zbcVar) {
            this.mLoader = zbcVar;
            if (zbcVar.mListener != null) {
                throw new IllegalStateException("There is already a listener registered");
            }
            zbcVar.mListener = this;
        }

        public final void markForRedelivery() {
            LifecycleOwner lifecycleOwner = this.mLifecycleOwner;
            FlagSet.Builder builder = this.mObserver;
            if (lifecycleOwner == null || builder == null) {
                return;
            }
            super.removeObserver(builder);
            observe(lifecycleOwner, builder);
        }

        @Override // androidx.lifecycle.MutableLiveData
        public final void onActive() {
            zbc zbcVar = this.mLoader;
            zbcVar.mStarted = true;
            zbcVar.mReset = false;
            zbcVar.mAbandoned = false;
            zbcVar.zba.drainPermits();
            zbcVar.forceLoad();
        }

        @Override // androidx.lifecycle.MutableLiveData
        public final void onInactive() {
            this.mLoader.mStarted = false;
        }

        @Override // androidx.lifecycle.MutableLiveData
        public final void removeObserver(Observer observer) {
            super.removeObserver(observer);
            this.mLifecycleOwner = null;
            this.mObserver = null;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #0 : ");
            Class<?> cls = this.mLoader.getClass();
            sb.append(cls.getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(cls)));
            sb.append("}}");
            return sb.toString();
        }
    }

    public class LoaderViewModel extends ViewModel {
        public static final FragmentManagerViewModel.AnonymousClass1 FACTORY = new FragmentManagerViewModel.AnonymousClass1(1);
        public final SparseArrayCompat mLoaders = new SparseArrayCompat(0);
        public boolean mCreatingLoader = false;

        @Override // androidx.lifecycle.ViewModel
        public final void onCleared() {
            SparseArrayCompat sparseArrayCompat = this.mLoaders;
            int i = sparseArrayCompat.size;
            for (int i2 = 0; i2 < i; i2++) {
                LoaderInfo loaderInfo = (LoaderInfo) sparseArrayCompat.values[i2];
                zbc zbcVar = loaderInfo.mLoader;
                zbcVar.cancelLoad();
                zbcVar.mAbandoned = true;
                FlagSet.Builder builder = loaderInfo.mObserver;
                if (builder != null) {
                    loaderInfo.removeObserver(builder);
                }
                LoaderInfo loaderInfo2 = zbcVar.mListener;
                if (loaderInfo2 == null) {
                    throw new IllegalStateException("No listener register");
                }
                if (loaderInfo2 != loaderInfo) {
                    throw new IllegalArgumentException("Attempting to unregister the wrong listener");
                }
                zbcVar.mListener = null;
                if (builder != null) {
                    boolean z = builder.buildCalled;
                }
                zbcVar.mReset = true;
                zbcVar.mStarted = false;
                zbcVar.mAbandoned = false;
                zbcVar.mContentChanged = false;
            }
            int i3 = sparseArrayCompat.size;
            Object[] objArr = sparseArrayCompat.values;
            for (int i4 = 0; i4 < i3; i4++) {
                objArr[i4] = null;
            }
            sparseArrayCompat.size = 0;
        }
    }

    public /* synthetic */ LoaderManagerImpl(int i, boolean z) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static void dispatchHierarchy(LayoutNode layoutNode) {
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.layoutDelegate;
        int i = 0;
        if (layoutNodeLayoutDelegate.layoutState == 5 && !layoutNodeLayoutDelegate.layoutPending && !layoutNodeLayoutDelegate.measurePending && !layoutNode.isDeactivated && layoutNode.isPlaced()) {
            Modifier.Node node = (Modifier.Node) layoutNode.nodes.head;
            if ((node.aggregateChildKindSet & 256) != 0) {
                while (node != null) {
                    if ((node.kindSet & 256) != 0) {
                        DelegatingNode delegatingNode = node;
                        ?? r6 = 0;
                        while (delegatingNode != 0) {
                            if (delegatingNode instanceof GlobalPositionAwareModifierNode) {
                                GlobalPositionAwareModifierNode globalPositionAwareModifierNode = (GlobalPositionAwareModifierNode) delegatingNode;
                                globalPositionAwareModifierNode.onGloballyPositioned(Snake.m483requireCoordinator64DMado(globalPositionAwareModifierNode, 256));
                            } else if ((delegatingNode.kindSet & 256) != 0 && (delegatingNode instanceof DelegatingNode)) {
                                Modifier.Node node2 = delegatingNode.delegate;
                                int i2 = 0;
                                delegatingNode = delegatingNode;
                                r6 = r6;
                                while (node2 != null) {
                                    if ((node2.kindSet & 256) != 0) {
                                        i2++;
                                        r6 = r6;
                                        if (i2 == 1) {
                                            delegatingNode = node2;
                                        } else {
                                            if (r6 == 0) {
                                                r6 = new MutableVector(new Modifier.Node[16]);
                                            }
                                            if (delegatingNode != 0) {
                                                r6.add(delegatingNode);
                                                delegatingNode = 0;
                                            }
                                            r6.add(node2);
                                        }
                                    }
                                    node2 = node2.child;
                                    delegatingNode = delegatingNode;
                                    r6 = r6;
                                }
                                if (i2 == 1) {
                                }
                            }
                            delegatingNode = Snake.access$pop(r6);
                        }
                    }
                    if ((node.aggregateChildKindSet & 256) == 0) {
                        break;
                    } else {
                        node = node.child;
                    }
                }
            }
        }
        layoutNode.needsOnPositionedDispatch = false;
        MutableVector mutableVector = layoutNode.get_children$ui_release();
        int i3 = mutableVector.size;
        if (i3 > 0) {
            Object[] objArr = mutableVector.content;
            do {
                dispatchHierarchy((LayoutNode) objArr[i]);
                i++;
            } while (i < i3);
        }
    }

    /* renamed from: activeHoverEvent-0FcD4WY, reason: not valid java name */
    public boolean m617activeHoverEvent0FcD4WY(long j) {
        Object obj;
        ArrayList arrayList = (ArrayList) ((LoaderManagerImpl) this.mLoaderViewModel).mLifecycleOwner;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            if (PointerId.m405equalsimpl0(((PointerInputEventData) obj).id, j)) {
                break;
            }
            i++;
        }
        PointerInputEventData pointerInputEventData = (PointerInputEventData) obj;
        if (pointerInputEventData != null) {
            return pointerInputEventData.activeHover;
        }
        return false;
    }

    public void add(LayoutNode layoutNode) {
        if (layoutNode.isAttached()) {
            ((TreeSet) this.mLoaderViewModel).add(layoutNode);
        } else {
            TsUtil.throwIllegalStateException("DepthSortedSet.add called on an unattached node");
            throw null;
        }
    }

    public TextFieldValue apply(List list) {
        EditCommand editCommand;
        Exception e;
        EditCommand editCommand2;
        try {
            int size = list.size();
            int i = 0;
            editCommand = null;
            while (i < size) {
                try {
                    editCommand2 = (EditCommand) list.get(i);
                } catch (Exception e2) {
                    e = e2;
                }
                try {
                    editCommand2.applyTo((WavFormat) this.mLoaderViewModel);
                    i++;
                    editCommand = editCommand2;
                } catch (Exception e3) {
                    e = e3;
                    editCommand = editCommand2;
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sb2 = new StringBuilder("Error while applying EditCommand batch to buffer (length=");
                    sb2.append(((TimedValueQueue) ((WavFormat) this.mLoaderViewModel).extraData).getLength());
                    sb2.append(", composition=");
                    sb2.append(((WavFormat) this.mLoaderViewModel).m635getCompositionMzsxiRA$ui_text_release());
                    sb2.append(", selection=");
                    WavFormat wavFormat = (WavFormat) this.mLoaderViewModel;
                    sb2.append((Object) TextRange.m526toStringimpl(TextRangeKt.TextRange(wavFormat.numChannels, wavFormat.frameRateHz)));
                    sb2.append("):");
                    sb.append(sb2.toString());
                    sb.append('\n');
                    CollectionsKt.joinTo$default(list, sb, new Latch$await$2$2(editCommand, 15, this), 60);
                    String sb3 = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(sb3, "StringBuilder().apply(builderAction).toString()");
                    throw new RuntimeException(sb3, e);
                }
            }
            WavFormat wavFormat2 = (WavFormat) this.mLoaderViewModel;
            wavFormat2.getClass();
            AnnotatedString annotatedString = new AnnotatedString(((TimedValueQueue) wavFormat2.extraData).toString(), null, 6);
            WavFormat wavFormat3 = (WavFormat) this.mLoaderViewModel;
            long TextRange = TextRangeKt.TextRange(wavFormat3.numChannels, wavFormat3.frameRateHz);
            TextRange textRange = TextRange.m525getReversedimpl(((TextFieldValue) this.mLifecycleOwner).selection) ? null : new TextRange(TextRange);
            TextFieldValue textFieldValue = new TextFieldValue(annotatedString, textRange != null ? textRange.packedValue : TextRangeKt.TextRange(TextRange.m523getMaximpl(TextRange), TextRange.m524getMinimpl(TextRange)), ((WavFormat) this.mLoaderViewModel).m635getCompositionMzsxiRA$ui_text_release());
            this.mLifecycleOwner = textFieldValue;
            return textFieldValue;
        } catch (Exception e4) {
            editCommand = null;
            e = e4;
        }
    }

    @Override // androidx.compose.ui.layout.SubcomposeSlotReusePolicy
    public boolean areCompatible(Object obj, Object obj2) {
        LazyLayoutItemContentFactory lazyLayoutItemContentFactory = (LazyLayoutItemContentFactory) this.mLifecycleOwner;
        return Intrinsics.areEqual(lazyLayoutItemContentFactory.getContentType(obj), lazyLayoutItemContentFactory.getContentType(obj2));
    }

    public void clear() {
        this.mLifecycleOwner = null;
        this.mLoaderViewModel = null;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public Object collect(FlowCollector flowCollector, Continuation continuation) {
        Object collect = ((Flow) this.mLifecycleOwner).collect(new EQRouteMemory$start$4.AnonymousClass2(flowCollector, 5, (MappedInteractionSource) this.mLoaderViewModel), continuation);
        return collect == CoroutineSingletons.COROUTINE_SUSPENDED ? collect : Unit.INSTANCE;
    }

    public boolean contains(LayoutNode layoutNode, boolean z) {
        boolean contains = ((TreeSet) ((LoaderManagerImpl) this.mLifecycleOwner).mLoaderViewModel).contains(layoutNode);
        return z ? contains : contains || ((TreeSet) ((LoaderManagerImpl) this.mLoaderViewModel).mLoaderViewModel).contains(layoutNode);
    }

    /* JADX WARN: Code restructure failed: missing block: B:383:0x074e, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r3, java.lang.Boolean.TRUE) == false) goto L393;
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x0750, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:400:0x078a, code lost:
    
        if (r3 == false) goto L393;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0b95  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0606  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x062a  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x06ce  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x06da  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x07a9  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x07b5  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x07ce  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x07e0  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x07e5  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x089e  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x08a3  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x092e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:452:0x093e  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0941  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x0958  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x096f  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0979  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x09b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:486:0x09c9  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x09cc  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x09e3  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x09fa  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x0a04  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x0a3c  */
    /* JADX WARN: Removed duplicated region for block: B:539:0x0b58  */
    /* JADX WARN: Removed duplicated region for block: B:542:0x0b62  */
    /* JADX WARN: Removed duplicated region for block: B:545:0x0b7f  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x0b89  */
    /* JADX WARN: Removed duplicated region for block: B:549:0x0b85  */
    /* JADX WARN: Removed duplicated region for block: B:550:0x0b75  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x0b5e  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x08b0  */
    /* JADX WARN: Type inference failed for: r2v15, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AccessibilityNodeInfoCompat createAccessibilityNodeInfo(int i) {
        AndroidComposeView androidComposeView;
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat;
        AccessibilityNodeInfo accessibilityNodeInfo;
        SemanticsNode semanticsNode;
        SemanticsConfiguration semanticsConfiguration;
        SpannableString spannableString;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat2;
        Object obj;
        AccessibilityAction accessibilityAction;
        Object obj2;
        AccessibilityAction accessibilityAction2;
        String iterableTextForAccessibility;
        CharSequence text;
        Object obj3;
        ProgressBarRangeInfo progressBarRangeInfo;
        Object obj4;
        CollectionInfo collectionInfo;
        ScrollAxisRange scrollAxisRange;
        ScrollAxisRange scrollAxisRange2;
        int i2;
        int i3;
        AndroidComposeView androidComposeView2;
        int findKeyIndex;
        int i4;
        int i5;
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat3;
        Object obj5;
        boolean z;
        Object obj6;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ArrayList arrayList;
        ArrayList arrayList2;
        ImageLoader$Builder imageLoader$Builder;
        int i6;
        Lifecycle lifecycle;
        boolean z6 = true;
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = (AndroidComposeViewAccessibilityDelegateCompat) this.mLoaderViewModel;
        AndroidComposeView androidComposeView3 = androidComposeViewAccessibilityDelegateCompat.view;
        AndroidComposeView.ViewTreeOwners viewTreeOwners = androidComposeView3.getViewTreeOwners();
        if (((viewTreeOwners == null || (lifecycle = viewTreeOwners.lifecycleOwner.getLifecycle()) == null) ? null : lifecycle.getCurrentState()) != Lifecycle.State.DESTROYED) {
            AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain();
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompat4 = new AccessibilityNodeInfoCompat(obtain);
            AccessibilityNodeInfo accessibilityNodeInfo3 = accessibilityNodeInfoCompat4.mInfo;
            SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) androidComposeViewAccessibilityDelegateCompat.getCurrentSemanticsNodes().get(i);
            if (semanticsNodeWithAdjustedBounds != null) {
                SemanticsNode semanticsNode2 = semanticsNodeWithAdjustedBounds.semanticsNode;
                if (i == -1) {
                    Object parentForAccessibility = androidComposeView3.getParentForAccessibility();
                    View view = parentForAccessibility instanceof View ? (View) parentForAccessibility : null;
                    accessibilityNodeInfoCompat4.mParentVirtualDescendantId = -1;
                    obtain.setParent(view);
                } else {
                    SemanticsNode parent = semanticsNode2.getParent();
                    Integer valueOf = parent != null ? Integer.valueOf(parent.id) : null;
                    if (valueOf == null) {
                        TsUtil.throwIllegalStateExceptionForNullCheck("semanticsNode " + i + " has null parent");
                        throw null;
                    }
                    int intValue = valueOf.intValue();
                    if (intValue == androidComposeView3.getSemanticsOwner().getUnmergedRootSemanticsNode().id) {
                        intValue = -1;
                    }
                    accessibilityNodeInfoCompat4.mParentVirtualDescendantId = intValue;
                    obtain.setParent(androidComposeView3, intValue);
                }
                accessibilityNodeInfoCompat4.mVirtualDescendantId = i;
                obtain.setSource(androidComposeView3, i);
                obtain.setBoundsInScreen(androidComposeViewAccessibilityDelegateCompat.boundsInScreen(semanticsNodeWithAdjustedBounds));
                accessibilityNodeInfoCompat4.setClassName("android.view.View");
                if (semanticsNode2.unmergedConfig.props.containsKey(SemanticsProperties.EditableText)) {
                    accessibilityNodeInfoCompat4.setClassName("android.widget.EditText");
                }
                SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.Text;
                SemanticsConfiguration semanticsConfiguration2 = semanticsNode2.unmergedConfig;
                LinkedHashMap linkedHashMap = semanticsConfiguration2.props;
                if (linkedHashMap.containsKey(semanticsPropertyKey)) {
                    accessibilityNodeInfoCompat4.setClassName("android.widget.TextView");
                }
                Object obj7 = linkedHashMap.get(SemanticsProperties.Role);
                if (obj7 == null) {
                    obj7 = null;
                }
                Role role = (Role) obj7;
                if (role != null && (semanticsNode2.isFake || SemanticsNode.getChildren$ui_release$default(semanticsNode2, true, 4).isEmpty())) {
                    int i7 = role.value;
                    if (Role.m504equalsimpl0(i7, 4)) {
                        obtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", androidComposeView3.getContext().getResources().getString(R.string.tab));
                    } else if (Role.m504equalsimpl0(i7, 2)) {
                        obtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", androidComposeView3.getContext().getResources().getString(R.string.switch_role));
                    } else {
                        String m500toLegacyClassNameV4PA4sw = InvertMatrixKt.m500toLegacyClassNameV4PA4sw(i7);
                        if (!Role.m504equalsimpl0(i7, 5) || semanticsNode2.isUnmergedLeafNode$ui_release() || semanticsConfiguration2.isMergingSemanticsOfDescendants) {
                            accessibilityNodeInfoCompat4.setClassName(m500toLegacyClassNameV4PA4sw);
                        }
                    }
                }
                obtain.setPackageName(androidComposeView3.getContext().getPackageName());
                obtain.setImportantForAccessibility(InvertMatrixKt.isImportantForAccessibility(semanticsNode2));
                List children$ui_release$default = SemanticsNode.getChildren$ui_release$default(semanticsNode2, true, 4);
                int size = children$ui_release$default.size();
                int i8 = 0;
                while (i8 < size) {
                    SemanticsNode semanticsNode3 = (SemanticsNode) children$ui_release$default.get(i8);
                    if (androidComposeViewAccessibilityDelegateCompat.getCurrentSemanticsNodes().contains(semanticsNode3.id)) {
                        if (androidComposeView3.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(semanticsNode3.layoutNode) != null) {
                            throw new ClassCastException();
                        }
                        int i9 = semanticsNode3.id;
                        if (i9 != -1) {
                            obtain.addChild(androidComposeView3, i9);
                        }
                    }
                    i8++;
                    z6 = true;
                }
                boolean z7 = z6;
                if (i == androidComposeViewAccessibilityDelegateCompat.focusedVirtualViewId) {
                    accessibilityNodeInfo3.setAccessibilityFocused(z7);
                    accessibilityNodeInfoCompat4.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLEAR_ACCESSIBILITY_FOCUS);
                } else {
                    accessibilityNodeInfo3.setAccessibilityFocused(false);
                    accessibilityNodeInfoCompat4.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_ACCESSIBILITY_FOCUS);
                }
                AnnotatedString infoText = AndroidComposeViewAccessibilityDelegateCompat.getInfoText(semanticsNode2);
                if (infoText != null) {
                    androidComposeView3.getFontFamilyResolver();
                    Density density = androidComposeView3.getDensity();
                    String str = infoText.text;
                    SpannableString spannableString2 = new SpannableString(str);
                    List list = infoText.spanStylesOrNull;
                    if (list != null) {
                        int size2 = list.size();
                        int i10 = 0;
                        while (i10 < size2) {
                            List list2 = list;
                            AnnotatedString.Range range = (AnnotatedString.Range) list.get(i10);
                            int i11 = size2;
                            SpanStyle spanStyle = (SpanStyle) range.item;
                            AndroidComposeView androidComposeView4 = androidComposeView3;
                            AccessibilityNodeInfoCompat accessibilityNodeInfoCompat5 = accessibilityNodeInfoCompat4;
                            AccessibilityNodeInfo accessibilityNodeInfo4 = accessibilityNodeInfo3;
                            long mo552getColor0d7_KjU = spanStyle.textForegroundStyle.mo552getColor0d7_KjU();
                            TextForegroundStyle textForegroundStyle = spanStyle.textForegroundStyle;
                            SemanticsNode semanticsNode4 = semanticsNode2;
                            SemanticsConfiguration semanticsConfiguration3 = semanticsConfiguration2;
                            if (!Color.m314equalsimpl0(mo552getColor0d7_KjU, textForegroundStyle.mo552getColor0d7_KjU())) {
                                textForegroundStyle = mo552getColor0d7_KjU != 16 ? new ColorStyle(mo552getColor0d7_KjU) : TextForegroundStyle.Unspecified.INSTANCE;
                            }
                            long mo552getColor0d7_KjU2 = textForegroundStyle.mo552getColor0d7_KjU();
                            int i12 = range.start;
                            int i13 = range.end;
                            Trace.m642setColorRPmYEkk(spannableString2, mo552getColor0d7_KjU2, i12, i13);
                            Trace.m643setFontSizeKmRG4DE(spannableString2, spanStyle.fontSize, density, i12, i13);
                            FontWeight fontWeight = spanStyle.fontWeight;
                            FontStyle fontStyle = spanStyle.fontStyle;
                            if (fontWeight == null && fontStyle == null) {
                                i6 = 33;
                            } else {
                                if (fontWeight == null) {
                                    fontWeight = FontWeight.Normal;
                                }
                                int i14 = fontStyle != null ? fontStyle.value : 0;
                                boolean z8 = Intrinsics.compare(fontWeight.weight, FontWeight.W600.weight) >= 0;
                                boolean m538equalsimpl0 = FontStyle.m538equalsimpl0(i14, 1);
                                StyleSpan styleSpan = new StyleSpan((m538equalsimpl0 && z8) ? 3 : z8 ? 1 : m538equalsimpl0 ? 2 : 0);
                                i6 = 33;
                                spannableString2.setSpan(styleSpan, i12, i13, 33);
                            }
                            TextDecoration textDecoration = spanStyle.textDecoration;
                            if (textDecoration != null) {
                                int i15 = textDecoration.mask;
                                if ((i15 | 1) == i15) {
                                    spannableString2.setSpan(new UnderlineSpan(), i12, i13, i6);
                                }
                                if ((i15 | 2) == i15) {
                                    spannableString2.setSpan(new StrikethroughSpan(), i12, i13, i6);
                                }
                            }
                            TextGeometricTransform textGeometricTransform = spanStyle.textGeometricTransform;
                            if (textGeometricTransform != null) {
                                spannableString2.setSpan(new ScaleXSpan(textGeometricTransform.scaleX), i12, i13, i6);
                            }
                            LocaleList localeList = spanStyle.localeList;
                            if (localeList != null) {
                                spannableString2.setSpan(LocaleListHelperMethods.INSTANCE.localeSpan(localeList), i12, i13, i6);
                            }
                            long j = spanStyle.background;
                            if (j != 16) {
                                spannableString2.setSpan(new BackgroundColorSpan(ColorKt.m336toArgb8_81llA(j)), i12, i13, i6);
                            }
                            i10++;
                            list = list2;
                            size2 = i11;
                            androidComposeView3 = androidComposeView4;
                            accessibilityNodeInfoCompat4 = accessibilityNodeInfoCompat5;
                            accessibilityNodeInfo3 = accessibilityNodeInfo4;
                            semanticsNode2 = semanticsNode4;
                            semanticsConfiguration2 = semanticsConfiguration3;
                        }
                    }
                    androidComposeView = androidComposeView3;
                    accessibilityNodeInfoCompat = accessibilityNodeInfoCompat4;
                    accessibilityNodeInfo = accessibilityNodeInfo3;
                    semanticsNode = semanticsNode2;
                    semanticsConfiguration = semanticsConfiguration2;
                    int length = str.length();
                    ?? r2 = EmptyList.INSTANCE;
                    List list3 = infoText.annotations;
                    if (list3 != null) {
                        arrayList = new ArrayList(list3.size());
                        int size3 = list3.size();
                        for (int i16 = 0; i16 < size3; i16++) {
                            Object obj8 = list3.get(i16);
                            AnnotatedString.Range range2 = (AnnotatedString.Range) obj8;
                            if ((range2.item instanceof VerbatimTtsAnnotation) && AnnotatedStringKt.intersect(0, length, range2.start, range2.end)) {
                                arrayList.add(obj8);
                            }
                        }
                    } else {
                        arrayList = r2;
                    }
                    int size4 = arrayList.size();
                    for (int i17 = 0; i17 < size4; i17++) {
                        AnnotatedString.Range range3 = (AnnotatedString.Range) arrayList.get(i17);
                        VerbatimTtsAnnotation verbatimTtsAnnotation = (VerbatimTtsAnnotation) range3.item;
                        if (!(verbatimTtsAnnotation instanceof VerbatimTtsAnnotation)) {
                            throw new HttpException();
                        }
                        spannableString2.setSpan(new TtsSpan.VerbatimBuilder(verbatimTtsAnnotation.verbatim).build(), range3.start, range3.end, 33);
                    }
                    int length2 = str.length();
                    if (list3 != null) {
                        arrayList2 = new ArrayList(list3.size());
                        int size5 = list3.size();
                        for (int i18 = 0; i18 < size5; i18++) {
                            Object obj9 = list3.get(i18);
                            AnnotatedString.Range range4 = (AnnotatedString.Range) obj9;
                            if ((range4.item instanceof UrlAnnotation) && AnnotatedStringKt.intersect(0, length2, range4.start, range4.end)) {
                                arrayList2.add(obj9);
                            }
                        }
                    } else {
                        arrayList2 = r2;
                    }
                    int size6 = arrayList2.size();
                    int i19 = 0;
                    while (true) {
                        imageLoader$Builder = androidComposeViewAccessibilityDelegateCompat.urlSpanCache;
                        if (i19 >= size6) {
                            break;
                        }
                        AnnotatedString.Range range5 = (AnnotatedString.Range) arrayList2.get(i19);
                        UrlAnnotation urlAnnotation = (UrlAnnotation) range5.item;
                        WeakHashMap weakHashMap = (WeakHashMap) imageLoader$Builder.applicationContext;
                        Object obj10 = weakHashMap.get(urlAnnotation);
                        if (obj10 == null) {
                            obj10 = new URLSpan(urlAnnotation.url);
                            weakHashMap.put(urlAnnotation, obj10);
                        }
                        spannableString2.setSpan((URLSpan) obj10, range5.start, range5.end, 33);
                        i19++;
                    }
                    int length3 = str.length();
                    if (list3 != null) {
                        r2 = new ArrayList(list3.size());
                        int size7 = list3.size();
                        for (int i20 = 0; i20 < size7; i20++) {
                            Object obj11 = list3.get(i20);
                            AnnotatedString.Range range6 = (AnnotatedString.Range) obj11;
                            if ((range6.item instanceof LinkAnnotation) && AnnotatedStringKt.intersect(0, length3, range6.start, range6.end)) {
                                r2.add(obj11);
                            }
                        }
                    }
                    int size8 = r2.size();
                    for (int i21 = 0; i21 < size8; i21++) {
                        AnnotatedString.Range range7 = (AnnotatedString.Range) r2.get(i21);
                        int i22 = range7.start;
                        int i23 = range7.end;
                        if (i22 != i23) {
                            Object obj12 = range7.item;
                            LinkAnnotation linkAnnotation = (LinkAnnotation) obj12;
                            if (linkAnnotation instanceof LinkAnnotation.Url) {
                                linkAnnotation.getClass();
                                Intrinsics.checkNotNull(obj12, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
                                LinkAnnotation.Url url = (LinkAnnotation.Url) obj12;
                                AnnotatedString.Range range8 = new AnnotatedString.Range(i22, i23, url);
                                WeakHashMap weakHashMap2 = (WeakHashMap) imageLoader$Builder.defaults;
                                Object obj13 = weakHashMap2.get(range8);
                                if (obj13 == null) {
                                    obj13 = new URLSpan(url.url);
                                    weakHashMap2.put(range8, obj13);
                                }
                                spannableString2.setSpan((URLSpan) obj13, i22, i23, 33);
                            } else {
                                WeakHashMap weakHashMap3 = (WeakHashMap) imageLoader$Builder.options;
                                Object obj14 = weakHashMap3.get(range7);
                                if (obj14 == null) {
                                    obj14 = new ComposeClickableSpan(linkAnnotation);
                                    weakHashMap3.put(range7, obj14);
                                }
                                spannableString2.setSpan((ClickableSpan) obj14, i22, i23, 33);
                            }
                        }
                    }
                    spannableString = (SpannableString) AndroidComposeViewAccessibilityDelegateCompat.trimToSize(spannableString2);
                } else {
                    androidComposeView = androidComposeView3;
                    accessibilityNodeInfoCompat = accessibilityNodeInfoCompat4;
                    accessibilityNodeInfo = accessibilityNodeInfo3;
                    semanticsNode = semanticsNode2;
                    semanticsConfiguration = semanticsConfiguration2;
                    spannableString = null;
                }
                obtain.setText(spannableString);
                SemanticsPropertyKey semanticsPropertyKey2 = SemanticsProperties.Error;
                if (linkedHashMap.containsKey(semanticsPropertyKey2)) {
                    obtain.setContentInvalid(true);
                    Object obj15 = linkedHashMap.get(semanticsPropertyKey2);
                    if (obj15 == null) {
                        obj15 = null;
                    }
                    obtain.setError((CharSequence) obj15);
                }
                SemanticsNode semanticsNode5 = semanticsNode;
                String infoStateDescriptionOrNull = androidComposeViewAccessibilityDelegateCompat.getInfoStateDescriptionOrNull(semanticsNode5);
                if (Build.VERSION.SDK_INT >= 30) {
                    accessibilityNodeInfo2 = accessibilityNodeInfo;
                    BuildCompat.Api30Impl.setStateDescription(accessibilityNodeInfo2, infoStateDescriptionOrNull);
                } else {
                    accessibilityNodeInfo2 = accessibilityNodeInfo;
                    accessibilityNodeInfo2.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", infoStateDescriptionOrNull);
                }
                obtain.setCheckable(AndroidComposeViewAccessibilityDelegateCompat.getInfoIsCheckable(semanticsNode5));
                Object obj16 = linkedHashMap.get(SemanticsProperties.ToggleableState);
                if (obj16 == null) {
                    obj16 = null;
                }
                ToggleableState toggleableState = (ToggleableState) obj16;
                if (toggleableState != null) {
                    if (toggleableState == ToggleableState.On) {
                        accessibilityNodeInfo2.setChecked(true);
                    } else if (toggleableState == ToggleableState.Off) {
                        accessibilityNodeInfo2.setChecked(false);
                    }
                }
                Object obj17 = linkedHashMap.get(SemanticsProperties.Selected);
                if (obj17 == null) {
                    obj17 = null;
                }
                Boolean bool = (Boolean) obj17;
                if (bool != null) {
                    boolean booleanValue = bool.booleanValue();
                    if (role == null ? false : Role.m504equalsimpl0(role.value, 4)) {
                        obtain.setSelected(booleanValue);
                    } else {
                        accessibilityNodeInfo2.setChecked(booleanValue);
                    }
                }
                SemanticsConfiguration semanticsConfiguration4 = semanticsConfiguration;
                if (!semanticsConfiguration4.isMergingSemanticsOfDescendants || SemanticsNode.getChildren$ui_release$default(semanticsNode5, true, 4).isEmpty()) {
                    Object obj18 = linkedHashMap.get(SemanticsProperties.ContentDescription);
                    if (obj18 == null) {
                        obj18 = null;
                    }
                    List list4 = (List) obj18;
                    obtain.setContentDescription(list4 != null ? (String) CollectionsKt.firstOrNull(list4) : null);
                }
                Object obj19 = linkedHashMap.get(SemanticsProperties.TestTag);
                if (obj19 == null) {
                    obj19 = null;
                }
                String str2 = (String) obj19;
                if (str2 != null) {
                    SemanticsNode semanticsNode6 = semanticsNode5;
                    while (true) {
                        if (semanticsNode6 == null) {
                            z5 = false;
                            break;
                        }
                        SemanticsPropertyKey semanticsPropertyKey3 = SemanticsPropertiesAndroid.TestTagsAsResourceId;
                        SemanticsConfiguration semanticsConfiguration5 = semanticsNode6.unmergedConfig;
                        if (semanticsConfiguration5.props.containsKey(semanticsPropertyKey3)) {
                            z5 = ((Boolean) semanticsConfiguration5.get(semanticsPropertyKey3)).booleanValue();
                            break;
                        }
                        semanticsNode6 = semanticsNode6.getParent();
                    }
                    if (z5) {
                        obtain.setViewIdResourceName(str2);
                    }
                }
                SemanticsPropertyKey semanticsPropertyKey4 = SemanticsProperties.ContentDescription;
                Object obj20 = linkedHashMap.get(SemanticsProperties.Heading);
                if (obj20 == null) {
                    obj20 = null;
                }
                if (((Unit) obj20) != null) {
                    accessibilityNodeInfo2.setHeading(true);
                }
                obtain.setPassword(linkedHashMap.containsKey(SemanticsProperties.Password));
                obtain.setEditable(linkedHashMap.containsKey(SemanticsProperties.IsEditable));
                Object obj21 = linkedHashMap.get(SemanticsProperties.MaxTextLength);
                if (obj21 == null) {
                    obj21 = null;
                }
                Integer num = (Integer) obj21;
                obtain.setMaxTextLength(num != null ? num.intValue() : -1);
                obtain.setEnabled(InvertMatrixKt.access$enabled(semanticsNode5));
                SemanticsPropertyKey semanticsPropertyKey5 = SemanticsProperties.Focused;
                obtain.setFocusable(linkedHashMap.containsKey(semanticsPropertyKey5));
                if (obtain.isFocusable()) {
                    obtain.setFocused(((Boolean) semanticsConfiguration4.get(semanticsPropertyKey5)).booleanValue());
                    if (obtain.isFocused()) {
                        accessibilityNodeInfo2.addAction(2);
                    } else {
                        accessibilityNodeInfo2.addAction(1);
                    }
                }
                obtain.setVisibleToUser(InvertMatrixKt.isVisible(semanticsNode5));
                Object obj22 = linkedHashMap.get(SemanticsProperties.LiveRegion);
                if (obj22 == null) {
                    obj22 = null;
                }
                if (obj22 != null) {
                    throw new ClassCastException();
                }
                accessibilityNodeInfo2.setClickable(false);
                Object obj23 = linkedHashMap.get(SemanticsActions.OnClick);
                if (obj23 == null) {
                    obj23 = null;
                }
                AccessibilityAction accessibilityAction3 = (AccessibilityAction) obj23;
                if (accessibilityAction3 != null) {
                    Object obj24 = linkedHashMap.get(SemanticsProperties.Selected);
                    if (obj24 == null) {
                        obj24 = null;
                    }
                    boolean areEqual = Intrinsics.areEqual(obj24, Boolean.TRUE);
                    if (!(role == null ? false : Role.m504equalsimpl0(role.value, 4))) {
                        if (!(role == null ? false : Role.m504equalsimpl0(role.value, 3))) {
                            z4 = false;
                            accessibilityNodeInfo2.setClickable(z4 || (z4 && !areEqual));
                            if (InvertMatrixKt.access$enabled(semanticsNode5) && obtain.isClickable()) {
                                AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat = new AccessibilityNodeInfoCompat.AccessibilityActionCompat(null, 16, accessibilityAction3.label, null);
                                accessibilityNodeInfoCompat2 = accessibilityNodeInfoCompat;
                                accessibilityNodeInfoCompat2.addAction(accessibilityActionCompat);
                                accessibilityNodeInfo2.setLongClickable(false);
                                obj = linkedHashMap.get(SemanticsActions.OnLongClick);
                                if (obj == null) {
                                    obj = null;
                                }
                                accessibilityAction = (AccessibilityAction) obj;
                                if (accessibilityAction != null) {
                                    accessibilityNodeInfo2.setLongClickable(true);
                                    if (InvertMatrixKt.access$enabled(semanticsNode5)) {
                                        accessibilityNodeInfoCompat2.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(null, 32, accessibilityAction.label, null));
                                    }
                                }
                                obj2 = linkedHashMap.get(SemanticsActions.CopyText);
                                if (obj2 == null) {
                                    obj2 = null;
                                }
                                accessibilityAction2 = (AccessibilityAction) obj2;
                                if (accessibilityAction2 != null) {
                                    accessibilityNodeInfoCompat2.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(null, 16384, accessibilityAction2.label, null));
                                }
                                if (InvertMatrixKt.access$enabled(semanticsNode5)) {
                                    Object obj25 = linkedHashMap.get(SemanticsActions.SetText);
                                    if (obj25 == null) {
                                        obj25 = null;
                                    }
                                    AccessibilityAction accessibilityAction4 = (AccessibilityAction) obj25;
                                    if (accessibilityAction4 != null) {
                                        accessibilityNodeInfoCompat2.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(null, 2097152, accessibilityAction4.label, null));
                                    }
                                    Object obj26 = linkedHashMap.get(SemanticsActions.OnImeAction);
                                    if (obj26 == null) {
                                        obj26 = null;
                                    }
                                    AccessibilityAction accessibilityAction5 = (AccessibilityAction) obj26;
                                    if (accessibilityAction5 != null) {
                                        accessibilityNodeInfoCompat2.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(null, android.R.id.accessibilityActionImeEnter, accessibilityAction5.label, null));
                                    }
                                    Object obj27 = linkedHashMap.get(SemanticsActions.CutText);
                                    if (obj27 == null) {
                                        obj27 = null;
                                    }
                                    AccessibilityAction accessibilityAction6 = (AccessibilityAction) obj27;
                                    if (accessibilityAction6 != null) {
                                        accessibilityNodeInfoCompat2.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(null, 65536, accessibilityAction6.label, null));
                                    }
                                    Object obj28 = linkedHashMap.get(SemanticsActions.PasteText);
                                    if (obj28 == null) {
                                        obj28 = null;
                                    }
                                    AccessibilityAction accessibilityAction7 = (AccessibilityAction) obj28;
                                    if (accessibilityAction7 != null && obtain.isFocused()) {
                                        ClipDescription primaryClipDescription = androidComposeView.m492getClipboardManager().clipboardManager.getPrimaryClipDescription();
                                        if (primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/*") : false) {
                                            accessibilityNodeInfoCompat2.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(null, 32768, accessibilityAction7.label, null));
                                        }
                                    }
                                }
                                iterableTextForAccessibility = AndroidComposeViewAccessibilityDelegateCompat.getIterableTextForAccessibility(semanticsNode5);
                                if (!(iterableTextForAccessibility != null || iterableTextForAccessibility.length() == 0)) {
                                    obtain.setTextSelection(androidComposeViewAccessibilityDelegateCompat.getAccessibilitySelectionStart(semanticsNode5), androidComposeViewAccessibilityDelegateCompat.getAccessibilitySelectionEnd(semanticsNode5));
                                    Object obj29 = linkedHashMap.get(SemanticsActions.SetSelection);
                                    if (obj29 == null) {
                                        obj29 = null;
                                    }
                                    AccessibilityAction accessibilityAction8 = (AccessibilityAction) obj29;
                                    accessibilityNodeInfoCompat2.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(null, 131072, accessibilityAction8 != null ? accessibilityAction8.label : null, null));
                                    accessibilityNodeInfo2.addAction(256);
                                    accessibilityNodeInfo2.addAction(512);
                                    accessibilityNodeInfo2.setMovementGranularities(11);
                                    Object obj30 = semanticsConfiguration4.props.get(SemanticsProperties.ContentDescription);
                                    if (obj30 == null) {
                                        obj30 = null;
                                    }
                                    List list5 = (List) obj30;
                                    if (list5 == null || list5.isEmpty()) {
                                        if (semanticsConfiguration4.props.containsKey(SemanticsActions.GetTextLayoutResult)) {
                                            if (semanticsConfiguration4.props.containsKey(SemanticsProperties.EditableText)) {
                                                Object obj31 = semanticsConfiguration4.props.get(semanticsPropertyKey5);
                                                if (obj31 == null) {
                                                    obj31 = null;
                                                }
                                            }
                                            AndroidComposeView$focusSearch$1 androidComposeView$focusSearch$1 = AndroidComposeView$focusSearch$1.INSTANCE$3;
                                            LayoutNode parent$ui_release = semanticsNode5.layoutNode.getParent$ui_release();
                                            while (true) {
                                                if (parent$ui_release == null) {
                                                    parent$ui_release = null;
                                                    break;
                                                }
                                                if (((Boolean) androidComposeView$focusSearch$1.invoke(parent$ui_release)).booleanValue()) {
                                                    break;
                                                }
                                                parent$ui_release = parent$ui_release.getParent$ui_release();
                                            }
                                            if (parent$ui_release != null) {
                                                SemanticsConfiguration collapsedSemantics$ui_release = parent$ui_release.getCollapsedSemantics$ui_release();
                                                if (collapsedSemantics$ui_release != null) {
                                                    Object obj32 = collapsedSemantics$ui_release.props.get(SemanticsProperties.Focused);
                                                    if (obj32 == null) {
                                                        obj32 = null;
                                                    }
                                                    z3 = Intrinsics.areEqual(obj32, Boolean.TRUE);
                                                } else {
                                                    z3 = false;
                                                }
                                            }
                                            boolean z9 = false;
                                            if (!z9) {
                                                accessibilityNodeInfo2.setMovementGranularities(accessibilityNodeInfo2.getMovementGranularities() | 20);
                                            }
                                        }
                                    }
                                }
                                ArrayList arrayList3 = new ArrayList();
                                arrayList3.add("androidx.compose.ui.semantics.id");
                                text = accessibilityNodeInfoCompat2.getText();
                                if (!(text != null || text.length() == 0)) {
                                    if (semanticsConfiguration4.props.containsKey(SemanticsActions.GetTextLayoutResult)) {
                                        arrayList3.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                                    }
                                }
                                if (semanticsConfiguration4.props.containsKey(SemanticsProperties.TestTag)) {
                                    arrayList3.add("androidx.compose.ui.semantics.testTag");
                                }
                                accessibilityNodeInfo2.setAvailableExtraData(arrayList3);
                                obj3 = semanticsConfiguration4.props.get(SemanticsProperties.ProgressBarRangeInfo);
                                if (obj3 == null) {
                                    obj3 = null;
                                }
                                progressBarRangeInfo = (ProgressBarRangeInfo) obj3;
                                if (progressBarRangeInfo != null) {
                                    SemanticsPropertyKey semanticsPropertyKey6 = SemanticsActions.SetProgress;
                                    if (semanticsConfiguration4.props.containsKey(semanticsPropertyKey6)) {
                                        accessibilityNodeInfoCompat2.setClassName("android.widget.SeekBar");
                                    } else {
                                        accessibilityNodeInfoCompat2.setClassName("android.widget.ProgressBar");
                                    }
                                    ProgressBarRangeInfo progressBarRangeInfo2 = ProgressBarRangeInfo.Indeterminate;
                                    float f = progressBarRangeInfo.current;
                                    if (progressBarRangeInfo != progressBarRangeInfo2) {
                                        ClosedFloatRange closedFloatRange = progressBarRangeInfo.range;
                                        accessibilityNodeInfo2.setRangeInfo((AccessibilityNodeInfo.RangeInfo) new ViewModelProvider(AccessibilityNodeInfo.RangeInfo.obtain(1, Float.valueOf(closedFloatRange._start).floatValue(), Float.valueOf(closedFloatRange._endInclusive).floatValue(), f)).impl);
                                    }
                                    if (semanticsConfiguration4.contains(semanticsPropertyKey6) && InvertMatrixKt.access$enabled(semanticsNode5)) {
                                        if (f < Collections.coerceAtLeast(((Number) ((ClosedFloatRange) progressBarRangeInfo.getRange()).getEndInclusive()).floatValue(), ((Number) ((ClosedFloatRange) progressBarRangeInfo.getRange()).getStart()).floatValue())) {
                                            accessibilityNodeInfoCompat2.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD);
                                        }
                                        if (f > Collections.coerceAtMost(((Number) ((ClosedFloatRange) progressBarRangeInfo.getRange()).getStart()).floatValue(), ((Number) ((ClosedFloatRange) progressBarRangeInfo.getRange()).getEndInclusive()).floatValue())) {
                                            accessibilityNodeInfoCompat2.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD);
                                        }
                                    }
                                }
                                AndroidComposeViewAccessibilityDelegateCompat.Api24Impl.addSetProgressAction(accessibilityNodeInfoCompat2, semanticsNode5);
                                obj4 = semanticsNode5.getConfig().props.get(SemanticsProperties.CollectionInfo);
                                if (obj4 == null) {
                                    obj4 = null;
                                }
                                collectionInfo = (CollectionInfo) obj4;
                                if (collectionInfo != null) {
                                    accessibilityNodeInfo2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(collectionInfo.rowCount, collectionInfo.columnCount, false, 0));
                                } else {
                                    ArrayList arrayList4 = new ArrayList();
                                    Object obj33 = semanticsNode5.getConfig().props.get(SemanticsProperties.SelectableGroup);
                                    if (obj33 == null) {
                                        obj33 = null;
                                    }
                                    if (obj33 != null) {
                                        List children$ui_release$default2 = SemanticsNode.getChildren$ui_release$default(semanticsNode5, true, 4);
                                        int size9 = children$ui_release$default2.size();
                                        for (int i24 = 0; i24 < size9; i24++) {
                                            SemanticsNode semanticsNode7 = (SemanticsNode) children$ui_release$default2.get(i24);
                                            if (semanticsNode7.getConfig().props.containsKey(SemanticsProperties.Selected)) {
                                                arrayList4.add(semanticsNode7);
                                            }
                                        }
                                    }
                                    if (!arrayList4.isEmpty()) {
                                        boolean calculateIfHorizontallyStacked = TextUnitKt.calculateIfHorizontallyStacked(arrayList4);
                                        accessibilityNodeInfo2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(calculateIfHorizontallyStacked ? 1 : arrayList4.size(), calculateIfHorizontallyStacked ? arrayList4.size() : 1, false, 0));
                                    }
                                }
                                TextUnitKt.setCollectionItemInfo(accessibilityNodeInfoCompat2, semanticsNode5);
                                scrollAxisRange = (ScrollAxisRange) WindowCompat.getOrNull(semanticsNode5.getUnmergedConfig$ui_release(), SemanticsProperties.HorizontalScrollAxisRange);
                                AccessibilityAction accessibilityAction9 = (AccessibilityAction) WindowCompat.getOrNull(semanticsNode5.getUnmergedConfig$ui_release(), SemanticsActions.ScrollBy);
                                if (scrollAxisRange != null && accessibilityAction9 != null) {
                                    obj6 = semanticsNode5.getConfig().props.get(SemanticsProperties.CollectionInfo);
                                    if (obj6 == null) {
                                        obj6 = null;
                                    }
                                    if (obj6 == null) {
                                        Object obj34 = semanticsNode5.getConfig().props.get(SemanticsProperties.SelectableGroup);
                                        if (obj34 == null) {
                                            obj34 = null;
                                        }
                                        if (obj34 == null) {
                                            z2 = false;
                                            if (!z2) {
                                                accessibilityNodeInfoCompat2.setClassName("android.widget.HorizontalScrollView");
                                            }
                                            if (((Number) scrollAxisRange.getMaxValue().invoke()).floatValue() > 0.0f) {
                                                accessibilityNodeInfo2.setScrollable(true);
                                            }
                                            if (InvertMatrixKt.access$enabled(semanticsNode5)) {
                                                if (AndroidComposeViewAccessibilityDelegateCompat.populateAccessibilityNodeInfoProperties$canScrollForward(scrollAxisRange)) {
                                                    accessibilityNodeInfoCompat2.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD);
                                                    accessibilityNodeInfoCompat2.addAction(!InvertMatrixKt.access$isRtl(semanticsNode5) ? AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_RIGHT : AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_LEFT);
                                                }
                                                if (AndroidComposeViewAccessibilityDelegateCompat.populateAccessibilityNodeInfoProperties$canScrollBackward(scrollAxisRange)) {
                                                    accessibilityNodeInfoCompat2.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD);
                                                    accessibilityNodeInfoCompat2.addAction(!InvertMatrixKt.access$isRtl(semanticsNode5) ? AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_LEFT : AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_RIGHT);
                                                }
                                            }
                                        }
                                    }
                                    z2 = true;
                                    if (!z2) {
                                    }
                                    if (((Number) scrollAxisRange.getMaxValue().invoke()).floatValue() > 0.0f) {
                                    }
                                    if (InvertMatrixKt.access$enabled(semanticsNode5)) {
                                    }
                                }
                                scrollAxisRange2 = (ScrollAxisRange) WindowCompat.getOrNull(semanticsNode5.getUnmergedConfig$ui_release(), SemanticsProperties.VerticalScrollAxisRange);
                                if (scrollAxisRange2 != null && accessibilityAction9 != null) {
                                    obj5 = semanticsNode5.getConfig().props.get(SemanticsProperties.CollectionInfo);
                                    if (obj5 == null) {
                                        obj5 = null;
                                    }
                                    if (obj5 == null) {
                                        Object obj35 = semanticsNode5.getConfig().props.get(SemanticsProperties.SelectableGroup);
                                        if (obj35 == null) {
                                            obj35 = null;
                                        }
                                        if (obj35 == null) {
                                            z = false;
                                            if (!z) {
                                                accessibilityNodeInfoCompat2.setClassName("android.widget.ScrollView");
                                            }
                                            if (((Number) scrollAxisRange2.getMaxValue().invoke()).floatValue() > 0.0f) {
                                                accessibilityNodeInfo2.setScrollable(true);
                                            }
                                            if (InvertMatrixKt.access$enabled(semanticsNode5)) {
                                                if (AndroidComposeViewAccessibilityDelegateCompat.populateAccessibilityNodeInfoProperties$canScrollForward(scrollAxisRange2)) {
                                                    accessibilityNodeInfoCompat2.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_FORWARD);
                                                    accessibilityNodeInfoCompat2.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_DOWN);
                                                }
                                                if (AndroidComposeViewAccessibilityDelegateCompat.populateAccessibilityNodeInfoProperties$canScrollBackward(scrollAxisRange2)) {
                                                    accessibilityNodeInfoCompat2.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_BACKWARD);
                                                    accessibilityNodeInfoCompat2.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_UP);
                                                }
                                            }
                                        }
                                    }
                                    z = true;
                                    if (!z) {
                                    }
                                    if (((Number) scrollAxisRange2.getMaxValue().invoke()).floatValue() > 0.0f) {
                                    }
                                    if (InvertMatrixKt.access$enabled(semanticsNode5)) {
                                    }
                                }
                                AndroidComposeViewAccessibilityDelegateCompat.Api29Impl.addPageActions(accessibilityNodeInfoCompat2, semanticsNode5);
                                accessibilityNodeInfo2.setPaneTitle((CharSequence) WindowCompat.getOrNull(semanticsNode5.getUnmergedConfig$ui_release(), SemanticsProperties.PaneTitle));
                                if (InvertMatrixKt.access$enabled(semanticsNode5)) {
                                    AccessibilityAction accessibilityAction10 = (AccessibilityAction) WindowCompat.getOrNull(semanticsNode5.getUnmergedConfig$ui_release(), SemanticsActions.Expand);
                                    if (accessibilityAction10 != null) {
                                        accessibilityNodeInfoCompat2.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(accessibilityAction10.label, 262144));
                                    }
                                    AccessibilityAction accessibilityAction11 = (AccessibilityAction) WindowCompat.getOrNull(semanticsNode5.getUnmergedConfig$ui_release(), SemanticsActions.Collapse);
                                    if (accessibilityAction11 != null) {
                                        accessibilityNodeInfoCompat2.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(accessibilityAction11.label, 524288));
                                    }
                                    AccessibilityAction accessibilityAction12 = (AccessibilityAction) WindowCompat.getOrNull(semanticsNode5.getUnmergedConfig$ui_release(), SemanticsActions.Dismiss);
                                    if (accessibilityAction12 != null) {
                                        accessibilityNodeInfoCompat2.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(accessibilityAction12.label, 1048576));
                                    }
                                    SemanticsConfiguration unmergedConfig$ui_release = semanticsNode5.getUnmergedConfig$ui_release();
                                    SemanticsPropertyKey semanticsPropertyKey7 = SemanticsActions.CustomActions;
                                    if (unmergedConfig$ui_release.contains(semanticsPropertyKey7)) {
                                        List list6 = (List) semanticsNode5.getUnmergedConfig$ui_release().get(semanticsPropertyKey7);
                                        int size10 = list6.size();
                                        MutableIntList mutableIntList = AndroidComposeViewAccessibilityDelegateCompat.AccessibilityActionsResourceIds;
                                        if (size10 >= mutableIntList._size) {
                                            throw new IllegalStateException("Can't have more than " + mutableIntList._size + " custom actions for one widget");
                                        }
                                        SparseArrayCompat sparseArrayCompat = new SparseArrayCompat(0);
                                        MutableObjectIntMap mutableObjectIntMap = ObjectIntMapKt.EmptyObjectIntMap;
                                        MutableObjectIntMap mutableObjectIntMap2 = new MutableObjectIntMap();
                                        SparseArrayCompat sparseArrayCompat2 = androidComposeViewAccessibilityDelegateCompat.labelToActionId;
                                        i2 = i;
                                        if (RuntimeHelpersKt.binarySearch(sparseArrayCompat2.keys, sparseArrayCompat2.size, i2) >= 0) {
                                            MutableObjectIntMap mutableObjectIntMap3 = (MutableObjectIntMap) sparseArrayCompat2.get(i2);
                                            MutableIntList mutableIntList2 = new MutableIntList();
                                            int[] iArr = mutableIntList.content;
                                            int i25 = mutableIntList._size;
                                            for (int i26 = 0; i26 < i25; i26++) {
                                                mutableIntList2.add(iArr[i26]);
                                            }
                                            ArrayList arrayList5 = new ArrayList();
                                            if (list6.size() > 0) {
                                                ErrorCode$EnumUnboxingLocalUtility.m(list6.get(0));
                                                Intrinsics.checkNotNull(mutableObjectIntMap3);
                                                throw null;
                                            }
                                            if (arrayList5.size() > 0) {
                                                ErrorCode$EnumUnboxingLocalUtility.m(arrayList5.get(0));
                                                mutableIntList2.get(0);
                                                throw null;
                                            }
                                        } else if (list6.size() > 0) {
                                            ErrorCode$EnumUnboxingLocalUtility.m(list6.get(0));
                                            mutableIntList.get(0);
                                            throw null;
                                        }
                                        androidComposeViewAccessibilityDelegateCompat.actionIdToLabel.put(i2, sparseArrayCompat);
                                        sparseArrayCompat2.put(i2, mutableObjectIntMap2);
                                        accessibilityNodeInfo2.setScreenReaderFocusable(androidComposeViewAccessibilityDelegateCompat.isScreenReaderFocusable(semanticsNode5));
                                        MutableIntIntMap mutableIntIntMap = androidComposeViewAccessibilityDelegateCompat.idToBeforeMap;
                                        int findKeyIndex2 = mutableIntIntMap.findKeyIndex(i2);
                                        i3 = findKeyIndex2 < 0 ? mutableIntIntMap.values[findKeyIndex2] : -1;
                                        if (i3 == -1) {
                                            InvertMatrixKt.semanticsIdToView(androidComposeView.getAndroidViewsHandler$ui_release(), i3);
                                            androidComposeView2 = androidComposeView;
                                            accessibilityNodeInfo2.setTraversalBefore(androidComposeView2, i3);
                                            androidComposeViewAccessibilityDelegateCompat.addExtraDataToAccessibilityNodeInfoHelper(i2, accessibilityNodeInfoCompat2, androidComposeViewAccessibilityDelegateCompat.ExtraDataTestTraversalBeforeVal, null);
                                        } else {
                                            androidComposeView2 = androidComposeView;
                                        }
                                        MutableIntIntMap mutableIntIntMap2 = androidComposeViewAccessibilityDelegateCompat.idToAfterMap;
                                        findKeyIndex = mutableIntIntMap2.findKeyIndex(i2);
                                        if (findKeyIndex < 0) {
                                            i5 = mutableIntIntMap2.values[findKeyIndex];
                                            i4 = -1;
                                        } else {
                                            i4 = -1;
                                            i5 = -1;
                                        }
                                        if (i5 != i4) {
                                            InvertMatrixKt.semanticsIdToView(androidComposeView2.getAndroidViewsHandler$ui_release(), i5);
                                        }
                                        accessibilityNodeInfoCompat3 = accessibilityNodeInfoCompat2;
                                        if (androidComposeViewAccessibilityDelegateCompat.sendingFocusAffectingEvent && i2 == androidComposeViewAccessibilityDelegateCompat.focusedVirtualViewId) {
                                            androidComposeViewAccessibilityDelegateCompat.currentlyFocusedANI = accessibilityNodeInfoCompat3;
                                        }
                                        return accessibilityNodeInfoCompat3;
                                    }
                                }
                                i2 = i;
                                accessibilityNodeInfo2.setScreenReaderFocusable(androidComposeViewAccessibilityDelegateCompat.isScreenReaderFocusable(semanticsNode5));
                                MutableIntIntMap mutableIntIntMap3 = androidComposeViewAccessibilityDelegateCompat.idToBeforeMap;
                                int findKeyIndex22 = mutableIntIntMap3.findKeyIndex(i2);
                                if (findKeyIndex22 < 0) {
                                }
                                if (i3 == -1) {
                                }
                                MutableIntIntMap mutableIntIntMap22 = androidComposeViewAccessibilityDelegateCompat.idToAfterMap;
                                findKeyIndex = mutableIntIntMap22.findKeyIndex(i2);
                                if (findKeyIndex < 0) {
                                }
                                if (i5 != i4) {
                                }
                                accessibilityNodeInfoCompat3 = accessibilityNodeInfoCompat2;
                                if (androidComposeViewAccessibilityDelegateCompat.sendingFocusAffectingEvent) {
                                    androidComposeViewAccessibilityDelegateCompat.currentlyFocusedANI = accessibilityNodeInfoCompat3;
                                }
                                return accessibilityNodeInfoCompat3;
                            }
                        }
                    }
                    z4 = true;
                    accessibilityNodeInfo2.setClickable(z4 || (z4 && !areEqual));
                    if (InvertMatrixKt.access$enabled(semanticsNode5)) {
                        AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat2 = new AccessibilityNodeInfoCompat.AccessibilityActionCompat(null, 16, accessibilityAction3.label, null);
                        accessibilityNodeInfoCompat2 = accessibilityNodeInfoCompat;
                        accessibilityNodeInfoCompat2.addAction(accessibilityActionCompat2);
                        accessibilityNodeInfo2.setLongClickable(false);
                        obj = linkedHashMap.get(SemanticsActions.OnLongClick);
                        if (obj == null) {
                        }
                        accessibilityAction = (AccessibilityAction) obj;
                        if (accessibilityAction != null) {
                        }
                        obj2 = linkedHashMap.get(SemanticsActions.CopyText);
                        if (obj2 == null) {
                        }
                        accessibilityAction2 = (AccessibilityAction) obj2;
                        if (accessibilityAction2 != null) {
                        }
                        if (InvertMatrixKt.access$enabled(semanticsNode5)) {
                        }
                        iterableTextForAccessibility = AndroidComposeViewAccessibilityDelegateCompat.getIterableTextForAccessibility(semanticsNode5);
                        if (!(iterableTextForAccessibility != null || iterableTextForAccessibility.length() == 0)) {
                        }
                        ArrayList arrayList32 = new ArrayList();
                        arrayList32.add("androidx.compose.ui.semantics.id");
                        text = accessibilityNodeInfoCompat2.getText();
                        if (!(text != null || text.length() == 0)) {
                        }
                        if (semanticsConfiguration4.props.containsKey(SemanticsProperties.TestTag)) {
                        }
                        accessibilityNodeInfo2.setAvailableExtraData(arrayList32);
                        obj3 = semanticsConfiguration4.props.get(SemanticsProperties.ProgressBarRangeInfo);
                        if (obj3 == null) {
                        }
                        progressBarRangeInfo = (ProgressBarRangeInfo) obj3;
                        if (progressBarRangeInfo != null) {
                        }
                        AndroidComposeViewAccessibilityDelegateCompat.Api24Impl.addSetProgressAction(accessibilityNodeInfoCompat2, semanticsNode5);
                        obj4 = semanticsNode5.getConfig().props.get(SemanticsProperties.CollectionInfo);
                        if (obj4 == null) {
                        }
                        collectionInfo = (CollectionInfo) obj4;
                        if (collectionInfo != null) {
                        }
                        TextUnitKt.setCollectionItemInfo(accessibilityNodeInfoCompat2, semanticsNode5);
                        scrollAxisRange = (ScrollAxisRange) WindowCompat.getOrNull(semanticsNode5.getUnmergedConfig$ui_release(), SemanticsProperties.HorizontalScrollAxisRange);
                        AccessibilityAction accessibilityAction92 = (AccessibilityAction) WindowCompat.getOrNull(semanticsNode5.getUnmergedConfig$ui_release(), SemanticsActions.ScrollBy);
                        if (scrollAxisRange != null) {
                            obj6 = semanticsNode5.getConfig().props.get(SemanticsProperties.CollectionInfo);
                            if (obj6 == null) {
                            }
                            if (obj6 == null) {
                            }
                            z2 = true;
                            if (!z2) {
                            }
                            if (((Number) scrollAxisRange.getMaxValue().invoke()).floatValue() > 0.0f) {
                            }
                            if (InvertMatrixKt.access$enabled(semanticsNode5)) {
                            }
                        }
                        scrollAxisRange2 = (ScrollAxisRange) WindowCompat.getOrNull(semanticsNode5.getUnmergedConfig$ui_release(), SemanticsProperties.VerticalScrollAxisRange);
                        if (scrollAxisRange2 != null) {
                            obj5 = semanticsNode5.getConfig().props.get(SemanticsProperties.CollectionInfo);
                            if (obj5 == null) {
                            }
                            if (obj5 == null) {
                            }
                            z = true;
                            if (!z) {
                            }
                            if (((Number) scrollAxisRange2.getMaxValue().invoke()).floatValue() > 0.0f) {
                            }
                            if (InvertMatrixKt.access$enabled(semanticsNode5)) {
                            }
                        }
                        AndroidComposeViewAccessibilityDelegateCompat.Api29Impl.addPageActions(accessibilityNodeInfoCompat2, semanticsNode5);
                        accessibilityNodeInfo2.setPaneTitle((CharSequence) WindowCompat.getOrNull(semanticsNode5.getUnmergedConfig$ui_release(), SemanticsProperties.PaneTitle));
                        if (InvertMatrixKt.access$enabled(semanticsNode5)) {
                        }
                        i2 = i;
                        accessibilityNodeInfo2.setScreenReaderFocusable(androidComposeViewAccessibilityDelegateCompat.isScreenReaderFocusable(semanticsNode5));
                        MutableIntIntMap mutableIntIntMap32 = androidComposeViewAccessibilityDelegateCompat.idToBeforeMap;
                        int findKeyIndex222 = mutableIntIntMap32.findKeyIndex(i2);
                        if (findKeyIndex222 < 0) {
                        }
                        if (i3 == -1) {
                        }
                        MutableIntIntMap mutableIntIntMap222 = androidComposeViewAccessibilityDelegateCompat.idToAfterMap;
                        findKeyIndex = mutableIntIntMap222.findKeyIndex(i2);
                        if (findKeyIndex < 0) {
                        }
                        if (i5 != i4) {
                        }
                        accessibilityNodeInfoCompat3 = accessibilityNodeInfoCompat2;
                        if (androidComposeViewAccessibilityDelegateCompat.sendingFocusAffectingEvent) {
                        }
                        return accessibilityNodeInfoCompat3;
                    }
                }
                accessibilityNodeInfoCompat2 = accessibilityNodeInfoCompat;
                accessibilityNodeInfo2.setLongClickable(false);
                obj = linkedHashMap.get(SemanticsActions.OnLongClick);
                if (obj == null) {
                }
                accessibilityAction = (AccessibilityAction) obj;
                if (accessibilityAction != null) {
                }
                obj2 = linkedHashMap.get(SemanticsActions.CopyText);
                if (obj2 == null) {
                }
                accessibilityAction2 = (AccessibilityAction) obj2;
                if (accessibilityAction2 != null) {
                }
                if (InvertMatrixKt.access$enabled(semanticsNode5)) {
                }
                iterableTextForAccessibility = AndroidComposeViewAccessibilityDelegateCompat.getIterableTextForAccessibility(semanticsNode5);
                if (!(iterableTextForAccessibility != null || iterableTextForAccessibility.length() == 0)) {
                }
                ArrayList arrayList322 = new ArrayList();
                arrayList322.add("androidx.compose.ui.semantics.id");
                text = accessibilityNodeInfoCompat2.getText();
                if (!(text != null || text.length() == 0)) {
                }
                if (semanticsConfiguration4.props.containsKey(SemanticsProperties.TestTag)) {
                }
                accessibilityNodeInfo2.setAvailableExtraData(arrayList322);
                obj3 = semanticsConfiguration4.props.get(SemanticsProperties.ProgressBarRangeInfo);
                if (obj3 == null) {
                }
                progressBarRangeInfo = (ProgressBarRangeInfo) obj3;
                if (progressBarRangeInfo != null) {
                }
                AndroidComposeViewAccessibilityDelegateCompat.Api24Impl.addSetProgressAction(accessibilityNodeInfoCompat2, semanticsNode5);
                obj4 = semanticsNode5.getConfig().props.get(SemanticsProperties.CollectionInfo);
                if (obj4 == null) {
                }
                collectionInfo = (CollectionInfo) obj4;
                if (collectionInfo != null) {
                }
                TextUnitKt.setCollectionItemInfo(accessibilityNodeInfoCompat2, semanticsNode5);
                scrollAxisRange = (ScrollAxisRange) WindowCompat.getOrNull(semanticsNode5.getUnmergedConfig$ui_release(), SemanticsProperties.HorizontalScrollAxisRange);
                AccessibilityAction accessibilityAction922 = (AccessibilityAction) WindowCompat.getOrNull(semanticsNode5.getUnmergedConfig$ui_release(), SemanticsActions.ScrollBy);
                if (scrollAxisRange != null) {
                }
                scrollAxisRange2 = (ScrollAxisRange) WindowCompat.getOrNull(semanticsNode5.getUnmergedConfig$ui_release(), SemanticsProperties.VerticalScrollAxisRange);
                if (scrollAxisRange2 != null) {
                }
                AndroidComposeViewAccessibilityDelegateCompat.Api29Impl.addPageActions(accessibilityNodeInfoCompat2, semanticsNode5);
                accessibilityNodeInfo2.setPaneTitle((CharSequence) WindowCompat.getOrNull(semanticsNode5.getUnmergedConfig$ui_release(), SemanticsProperties.PaneTitle));
                if (InvertMatrixKt.access$enabled(semanticsNode5)) {
                }
                i2 = i;
                accessibilityNodeInfo2.setScreenReaderFocusable(androidComposeViewAccessibilityDelegateCompat.isScreenReaderFocusable(semanticsNode5));
                MutableIntIntMap mutableIntIntMap322 = androidComposeViewAccessibilityDelegateCompat.idToBeforeMap;
                int findKeyIndex2222 = mutableIntIntMap322.findKeyIndex(i2);
                if (findKeyIndex2222 < 0) {
                }
                if (i3 == -1) {
                }
                MutableIntIntMap mutableIntIntMap2222 = androidComposeViewAccessibilityDelegateCompat.idToAfterMap;
                findKeyIndex = mutableIntIntMap2222.findKeyIndex(i2);
                if (findKeyIndex < 0) {
                }
                if (i5 != i4) {
                }
                accessibilityNodeInfoCompat3 = accessibilityNodeInfoCompat2;
                if (androidComposeViewAccessibilityDelegateCompat.sendingFocusAffectingEvent) {
                }
                return accessibilityNodeInfoCompat3;
            }
        }
        i2 = i;
        accessibilityNodeInfoCompat3 = null;
        if (androidComposeViewAccessibilityDelegateCompat.sendingFocusAffectingEvent) {
        }
        return accessibilityNodeInfoCompat3;
    }

    @Override // androidx.media3.datasource.DataSource.Factory
    public DataSource createDataSource() {
        switch (this.$r8$classId) {
            case 23:
                return new DefaultDataSource((Context) this.mLifecycleOwner, ((Huffman.Node) this.mLoaderViewModel).createDataSource());
            default:
                return new ResolvingDataSource(((LoaderManagerImpl) this.mLifecycleOwner).createDataSource(), (Snapshot$Companion$$ExternalSyntheticLambda0) this.mLoaderViewModel);
        }
    }

    public void dispatchOnFragmentActivityCreated(boolean z) {
        Fragment fragment = ((FragmentManagerImpl) this.mLoaderViewModel).mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentActivityCreated(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.mLifecycleOwner).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public void dispatchOnFragmentAttached(boolean z) {
        FragmentManagerImpl fragmentManagerImpl = (FragmentManagerImpl) this.mLoaderViewModel;
        SignInHubActivity signInHubActivity = fragmentManagerImpl.mHost.mContext;
        Fragment fragment = fragmentManagerImpl.mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentAttached(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.mLifecycleOwner).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public void dispatchOnFragmentCreated(boolean z) {
        Fragment fragment = ((FragmentManagerImpl) this.mLoaderViewModel).mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentCreated(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.mLifecycleOwner).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public void dispatchOnFragmentDestroyed(boolean z) {
        Fragment fragment = ((FragmentManagerImpl) this.mLoaderViewModel).mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentDestroyed(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.mLifecycleOwner).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public void dispatchOnFragmentDetached(boolean z) {
        Fragment fragment = ((FragmentManagerImpl) this.mLoaderViewModel).mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentDetached(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.mLifecycleOwner).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public void dispatchOnFragmentPaused(boolean z) {
        Fragment fragment = ((FragmentManagerImpl) this.mLoaderViewModel).mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentPaused(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.mLifecycleOwner).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public void dispatchOnFragmentPreAttached(boolean z) {
        FragmentManagerImpl fragmentManagerImpl = (FragmentManagerImpl) this.mLoaderViewModel;
        SignInHubActivity signInHubActivity = fragmentManagerImpl.mHost.mContext;
        Fragment fragment = fragmentManagerImpl.mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentPreAttached(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.mLifecycleOwner).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public void dispatchOnFragmentPreCreated(boolean z) {
        Fragment fragment = ((FragmentManagerImpl) this.mLoaderViewModel).mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentPreCreated(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.mLifecycleOwner).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public void dispatchOnFragmentResumed(boolean z) {
        Fragment fragment = ((FragmentManagerImpl) this.mLoaderViewModel).mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentResumed(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.mLifecycleOwner).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public void dispatchOnFragmentSaveInstanceState(boolean z) {
        Fragment fragment = ((FragmentManagerImpl) this.mLoaderViewModel).mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentSaveInstanceState(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.mLifecycleOwner).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public void dispatchOnFragmentStarted(boolean z) {
        Fragment fragment = ((FragmentManagerImpl) this.mLoaderViewModel).mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentStarted(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.mLifecycleOwner).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public void dispatchOnFragmentStopped(boolean z) {
        Fragment fragment = ((FragmentManagerImpl) this.mLoaderViewModel).mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentStopped(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.mLifecycleOwner).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public void dispatchOnFragmentViewDestroyed(boolean z) {
        Fragment fragment = ((FragmentManagerImpl) this.mLoaderViewModel).mParent;
        if (fragment != null) {
            fragment.getParentFragmentManager().mLifecycleCallbacksDispatcher.dispatchOnFragmentViewDestroyed(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.mLifecycleOwner).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z) {
                throw null;
            }
            throw null;
        }
    }

    public void dump(String str, PrintWriter printWriter) {
        LoaderViewModel loaderViewModel = (LoaderViewModel) this.mLoaderViewModel;
        if (loaderViewModel.mLoaders.size <= 0) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Loaders:");
        String str2 = str + "    ";
        int i = 0;
        while (true) {
            SparseArrayCompat sparseArrayCompat = loaderViewModel.mLoaders;
            if (i >= sparseArrayCompat.size) {
                return;
            }
            LoaderInfo loaderInfo = (LoaderInfo) sparseArrayCompat.values[i];
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(loaderViewModel.mLoaders.keys[i]);
            printWriter.print(": ");
            printWriter.println(loaderInfo.toString());
            printWriter.print(str2);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mArgs=");
            printWriter.println((Object) null);
            printWriter.print(str2);
            printWriter.print("mLoader=");
            printWriter.println(loaderInfo.mLoader);
            zbc zbcVar = loaderInfo.mLoader;
            String str3 = str2 + "  ";
            zbcVar.getClass();
            printWriter.print(str3);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mListener=");
            printWriter.println(zbcVar.mListener);
            if (zbcVar.mStarted || zbcVar.mContentChanged) {
                printWriter.print(str3);
                printWriter.print("mStarted=");
                printWriter.print(zbcVar.mStarted);
                printWriter.print(" mContentChanged=");
                printWriter.print(zbcVar.mContentChanged);
                printWriter.print(" mProcessingChange=");
                printWriter.println(false);
            }
            if (zbcVar.mAbandoned || zbcVar.mReset) {
                printWriter.print(str3);
                printWriter.print("mAbandoned=");
                printWriter.print(zbcVar.mAbandoned);
                printWriter.print(" mReset=");
                printWriter.println(zbcVar.mReset);
            }
            if (zbcVar.mTask != null) {
                printWriter.print(str3);
                printWriter.print("mTask=");
                printWriter.print(zbcVar.mTask);
                printWriter.print(" waiting=");
                zbcVar.mTask.getClass();
                printWriter.println(false);
            }
            if (zbcVar.mCancellingTask != null) {
                printWriter.print(str3);
                printWriter.print("mCancellingTask=");
                printWriter.print(zbcVar.mCancellingTask);
                printWriter.print(" waiting=");
                zbcVar.mCancellingTask.getClass();
                printWriter.println(false);
            }
            if (loaderInfo.mObserver != null) {
                printWriter.print(str2);
                printWriter.print("mCallbacks=");
                printWriter.println(loaderInfo.mObserver);
                FlagSet.Builder builder = loaderInfo.mObserver;
                builder.getClass();
                printWriter.print(str2 + "  ");
                printWriter.print("mDeliveredData=");
                printWriter.println(builder.buildCalled);
            }
            printWriter.print(str2);
            printWriter.print("mData=");
            zbc zbcVar2 = loaderInfo.mLoader;
            Object obj = loaderInfo.mData;
            Object obj2 = obj != MutableLiveData.NOT_SET ? obj : null;
            zbcVar2.getClass();
            StringBuilder sb = new StringBuilder(64);
            if (obj2 == null) {
                sb.append("null");
            } else {
                Class<?> cls = obj2.getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}");
            }
            printWriter.println(sb.toString());
            printWriter.print(str2);
            printWriter.print("mStarted=");
            printWriter.println(loaderInfo.mActiveCount > 0);
            i++;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    public InputMethodManager getImm() {
        return (InputMethodManager) this.mLoaderViewModel.getValue();
    }

    public MeasurePolicy getMeasurePolicyState() {
        return (MeasurePolicy) ((ParcelableSnapshotMutableState) this.mLoaderViewModel).getValue();
    }

    @Override // androidx.emoji2.text.EmojiProcessor$EmojiProcessCallback
    public Object getResult() {
        return (UnprecomputeTextOnModificationSpannable) this.mLifecycleOwner;
    }

    @Override // androidx.compose.ui.layout.SubcomposeSlotReusePolicy
    public void getSlotsToRetain(SubcomposeSlotReusePolicy.SlotIdsSet slotIdsSet) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.mLoaderViewModel;
        linkedHashMap.clear();
        Iterator it = slotIdsSet.set.iterator();
        while (it.hasNext()) {
            Object contentType = ((LazyLayoutItemContentFactory) this.mLifecycleOwner).getContentType(it.next());
            Integer num = (Integer) linkedHashMap.get(contentType);
            int intValue = num != null ? num.intValue() : 0;
            if (intValue == 7) {
                it.remove();
            } else {
                linkedHashMap.put(contentType, Integer.valueOf(intValue + 1));
            }
        }
    }

    public synchronized Map getSnapshot() {
        try {
            if (((Map) this.mLoaderViewModel) == null) {
                this.mLoaderViewModel = java.util.Collections.unmodifiableMap(new HashMap((HashMap) this.mLifecycleOwner));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (Map) this.mLoaderViewModel;
    }

    @Override // androidx.emoji2.text.EmojiProcessor$EmojiProcessCallback
    public boolean handleEmoji(CharSequence charSequence, int i, int i2, TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
        if ((typefaceEmojiRasterizer.mCache & 4) > 0) {
            return true;
        }
        if (((UnprecomputeTextOnModificationSpannable) this.mLifecycleOwner) == null) {
            this.mLifecycleOwner = new UnprecomputeTextOnModificationSpannable(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((Lock) this.mLoaderViewModel).getClass();
        ((UnprecomputeTextOnModificationSpannable) this.mLifecycleOwner).setSpan(new TypefaceEmojiSpan(typefaceEmojiRasterizer), i, i2, 33);
        return true;
    }

    public boolean isNotEmpty() {
        return !(((TreeSet) ((LoaderManagerImpl) this.mLoaderViewModel).mLoaderViewModel).isEmpty() && ((TreeSet) ((LoaderManagerImpl) this.mLifecycleOwner).mLoaderViewModel).isEmpty());
    }

    @Override // androidx.compose.ui.text.android.selection.SegmentFinder
    public int nextEndBoundary(int i) {
        switch (this.$r8$classId) {
            case 16:
                CharSequence charSequence = (CharSequence) this.mLifecycleOwner;
                return ((TextPaint) this.mLoaderViewModel).getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 0);
        }
        do {
            TimedValueQueue timedValueQueue = (TimedValueQueue) this.mLoaderViewModel;
            timedValueQueue.checkOffsetIsValid(i);
            i = ((BreakIterator) timedValueQueue.values).following(i);
            if (i == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.mLifecycleOwner).charAt(i - 1)));
        return i;
    }

    @Override // androidx.compose.ui.text.android.selection.SegmentFinder
    public int nextStartBoundary(int i) {
        CharSequence charSequence;
        switch (this.$r8$classId) {
            case 16:
                CharSequence charSequence2 = (CharSequence) this.mLifecycleOwner;
                int textRunCursor = ((TextPaint) this.mLoaderViewModel).getTextRunCursor(charSequence2, 0, charSequence2.length(), false, i, 0);
                if (textRunCursor == -1) {
                    return -1;
                }
                if (((TextPaint) this.mLoaderViewModel).getTextRunCursor(charSequence2, 0, charSequence2.length(), false, textRunCursor, 0) == -1) {
                    textRunCursor = -1;
                }
                return textRunCursor;
        }
        do {
            TimedValueQueue timedValueQueue = (TimedValueQueue) this.mLoaderViewModel;
            timedValueQueue.checkOffsetIsValid(i);
            i = ((BreakIterator) timedValueQueue.values).following(i);
            if (i != -1) {
                charSequence = (CharSequence) this.mLifecycleOwner;
                if (i == charSequence.length()) {
                }
            }
            return -1;
        } while (Character.isWhitespace(charSequence.charAt(i)));
        return i;
    }

    @Override // androidx.compose.ui.text.android.selection.SegmentFinder
    public int previousEndBoundary(int i) {
        switch (this.$r8$classId) {
            case 16:
                CharSequence charSequence = (CharSequence) this.mLifecycleOwner;
                int textRunCursor = ((TextPaint) this.mLoaderViewModel).getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 2);
                if (textRunCursor == -1) {
                    return -1;
                }
                if (((TextPaint) this.mLoaderViewModel).getTextRunCursor(charSequence, 0, charSequence.length(), false, textRunCursor, 2) == -1) {
                    textRunCursor = -1;
                }
                return textRunCursor;
        }
        do {
            TimedValueQueue timedValueQueue = (TimedValueQueue) this.mLoaderViewModel;
            timedValueQueue.checkOffsetIsValid(i);
            i = ((BreakIterator) timedValueQueue.values).preceding(i);
            if (i == -1 || i == 0) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.mLifecycleOwner).charAt(i - 1)));
        return i;
    }

    @Override // androidx.compose.ui.text.android.selection.SegmentFinder
    public int previousStartBoundary(int i) {
        switch (this.$r8$classId) {
            case 16:
                CharSequence charSequence = (CharSequence) this.mLifecycleOwner;
                return ((TextPaint) this.mLoaderViewModel).getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 2);
        }
        do {
            TimedValueQueue timedValueQueue = (TimedValueQueue) this.mLoaderViewModel;
            timedValueQueue.checkOffsetIsValid(i);
            i = ((BreakIterator) timedValueQueue.values).preceding(i);
            if (i == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.mLifecycleOwner).charAt(i)));
        return i;
    }

    public boolean remove(LayoutNode layoutNode) {
        if (layoutNode.isAttached()) {
            return ((TreeSet) this.mLoaderViewModel).remove(layoutNode);
        }
        TsUtil.throwIllegalStateException("DepthSortedSet.remove called on an unattached node");
        throw null;
    }

    @Override // androidx.compose.runtime.saveable.Saver
    public Object save(SaveableHolder saveableHolder, Object obj) {
        return ((Function2) this.mLifecycleOwner).invoke(saveableHolder, obj);
    }

    public String toString() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                Class<?> cls = ((LifecycleOwner) this.mLifecycleOwner).getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}}");
                return sb.toString();
            case OffsetKt.Start /* 9 */:
                return ((TreeSet) this.mLoaderViewModel).toString();
            case 20:
                return "Bounds{lower=" + ((Insets) this.mLifecycleOwner) + " upper=" + ((Insets) this.mLoaderViewModel) + "}";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ LoaderManagerImpl(Object obj, int i, Object obj2) {
        this.$r8$classId = i;
        this.mLifecycleOwner = obj;
        this.mLoaderViewModel = obj2;
    }

    public LoaderManagerImpl(LayoutNode layoutNode, MeasurePolicy measurePolicy) {
        this.$r8$classId = 11;
        this.mLifecycleOwner = layoutNode;
        this.mLoaderViewModel = AnchoredGroupPath.mutableStateOf(measurePolicy, NeverEqualPolicy.INSTANCE$3);
    }

    public void add(LayoutNode layoutNode, boolean z) {
        LoaderManagerImpl loaderManagerImpl = (LoaderManagerImpl) this.mLoaderViewModel;
        LoaderManagerImpl loaderManagerImpl2 = (LoaderManagerImpl) this.mLifecycleOwner;
        if (z) {
            loaderManagerImpl2.add(layoutNode);
            loaderManagerImpl.add(layoutNode);
        } else {
            if (((TreeSet) loaderManagerImpl2.mLoaderViewModel).contains(layoutNode)) {
                return;
            }
            loaderManagerImpl.add(layoutNode);
        }
    }

    public LoaderManagerImpl(LifecycleOwner lifecycleOwner, ViewModelStore viewModelStore) {
        this.$r8$classId = 0;
        this.mLifecycleOwner = lifecycleOwner;
        this.mLoaderViewModel = (LoaderViewModel) new ViewModelProvider(viewModelStore, LoaderViewModel.FACTORY).get(LoaderViewModel.class);
    }

    public LoaderManagerImpl(FragmentManagerImpl fragmentManagerImpl) {
        this.$r8$classId = 22;
        this.mLifecycleOwner = new CopyOnWriteArrayList();
        this.mLoaderViewModel = fragmentManagerImpl;
    }

    public LoaderManagerImpl(View view) {
        this.$r8$classId = 1;
        this.mLifecycleOwner = view;
        this.mLoaderViewModel = ResultKt.lazy(LazyThreadSafetyMode.NONE, new Pending$keyMap$2(12, this));
    }

    public LoaderManagerImpl(Context context, int i) {
        this.$r8$classId = i;
        switch (i) {
            case 29:
                this.mLifecycleOwner = context;
                break;
            default:
                Huffman.Node node = new Huffman.Node(2);
                this.mLifecycleOwner = context.getApplicationContext();
                this.mLoaderViewModel = node;
                break;
        }
    }

    public LoaderManagerImpl(LazyLayoutItemContentFactory lazyLayoutItemContentFactory) {
        this.$r8$classId = 2;
        this.mLifecycleOwner = lazyLayoutItemContentFactory;
        this.mLoaderViewModel = new LinkedHashMap();
    }

    public LoaderManagerImpl(int i) {
        this.$r8$classId = i;
        switch (i) {
            case OffsetKt.Start /* 9 */:
                this.mLifecycleOwner = ResultKt.lazy(LazyThreadSafetyMode.NONE, LayoutNode$Companion$Constructor$1.INSTANCE$2);
                this.mLoaderViewModel = new TreeSet(new DepthSortedSet$DepthComparator$1(0));
                break;
            case OffsetKt.Left /* 10 */:
                this.mLifecycleOwner = new LoaderManagerImpl(9);
                this.mLoaderViewModel = new LoaderManagerImpl(9);
                break;
            case 13:
                this.mLifecycleOwner = new MutableVector(new LayoutNode[16]);
                break;
            case 14:
                this.mLifecycleOwner = new AccessibilityNodeProvider(this) { // from class: androidx.core.view.accessibility.AccessibilityNodeProviderCompat$AccessibilityNodeProviderApi26
                    public final LoaderManagerImpl mCompat;

                    {
                        this.mCompat = this;
                    }

                    @Override // android.view.accessibility.AccessibilityNodeProvider
                    public final void addExtraDataToAccessibilityNodeInfo(int i2, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
                        ((AndroidComposeViewAccessibilityDelegateCompat) this.mCompat.mLoaderViewModel).addExtraDataToAccessibilityNodeInfoHelper(i2, new AccessibilityNodeInfoCompat(accessibilityNodeInfo), str, bundle);
                    }

                    @Override // android.view.accessibility.AccessibilityNodeProvider
                    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i2) {
                        AccessibilityNodeInfoCompat createAccessibilityNodeInfo = this.mCompat.createAccessibilityNodeInfo(i2);
                        if (createAccessibilityNodeInfo == null) {
                            return null;
                        }
                        return createAccessibilityNodeInfo.mInfo;
                    }

                    @Override // android.view.accessibility.AccessibilityNodeProvider
                    public final List findAccessibilityNodeInfosByText(String str, int i2) {
                        this.mCompat.getClass();
                        return null;
                    }

                    @Override // android.view.accessibility.AccessibilityNodeProvider
                    public final AccessibilityNodeInfo findFocus(int i2) {
                        LoaderManagerImpl loaderManagerImpl = this.mCompat;
                        AccessibilityNodeInfoCompat createAccessibilityNodeInfo = loaderManagerImpl.createAccessibilityNodeInfo(((AndroidComposeViewAccessibilityDelegateCompat) loaderManagerImpl.mLoaderViewModel).focusedVirtualViewId);
                        if (createAccessibilityNodeInfo == null) {
                            return null;
                        }
                        return createAccessibilityNodeInfo.mInfo;
                    }

                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Code restructure failed: missing block: B:189:0x0185, code lost:
                    
                        r1 = null;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:508:0x06a1, code lost:
                    
                        if (r0 != 16) goto L511;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:148:0x01e8  */
                    /* JADX WARN: Removed duplicated region for block: B:151:0x01fe  */
                    /* JADX WARN: Removed duplicated region for block: B:154:0x020a  */
                    /* JADX WARN: Removed duplicated region for block: B:157:0x0223  */
                    /* JADX WARN: Removed duplicated region for block: B:166:0x0240  */
                    /* JADX WARN: Removed duplicated region for block: B:169:0x0257  */
                    /* JADX WARN: Removed duplicated region for block: B:184:0x0232  */
                    /* JADX WARN: Removed duplicated region for block: B:262:0x035c  */
                    @Override // android.view.accessibility.AccessibilityNodeProvider
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final boolean performAction(int i2, int i3, Bundle bundle) {
                        boolean z;
                        SemanticsNode semanticsNode;
                        int i4;
                        int i5;
                        int i6;
                        AccessibilityIterators$AbstractTextSegmentIterator accessibilityIterators$AbstractTextSegmentIterator;
                        TextLayoutResult textLayoutResult;
                        Function0 function0;
                        int i7;
                        int i8;
                        Function0 function02;
                        Function0 function03;
                        Function0 function04;
                        float f;
                        float f2;
                        AccessibilityAction accessibilityAction;
                        Function0 function05;
                        AccessibilityAction accessibilityAction2;
                        Function0 function06;
                        Function1 function1;
                        Function0 function07;
                        Function0 function08;
                        Function0 function09;
                        Function0 function010;
                        Function0 function011;
                        Function1 function12;
                        AccessibilityAction accessibilityAction3;
                        long j;
                        Object obj;
                        ScrollAxisRange scrollAxisRange;
                        ScrollAxisRange scrollAxisRange2;
                        float f3;
                        float f4;
                        float f5;
                        Function2 function2;
                        Function1 function13;
                        Function0 function012;
                        Function0 function013;
                        Function0 function014;
                        Function0 function015;
                        Function0 function016;
                        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = (AndroidComposeViewAccessibilityDelegateCompat) this.mCompat.mLoaderViewModel;
                        SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) androidComposeViewAccessibilityDelegateCompat.getCurrentSemanticsNodes().get(i2);
                        if (semanticsNodeWithAdjustedBounds == null || (semanticsNode = semanticsNodeWithAdjustedBounds.semanticsNode) == null) {
                            z = false;
                        } else {
                            AccessibilityIterators$AbstractTextSegmentIterator accessibilityIterators$AbstractTextSegmentIterator2 = null;
                            accessibilityIterators$AbstractTextSegmentIterator2 = null;
                            accessibilityIterators$AbstractTextSegmentIterator2 = null;
                            accessibilityIterators$AbstractTextSegmentIterator2 = null;
                            accessibilityIterators$AbstractTextSegmentIterator2 = null;
                            AndroidComposeView androidComposeView = androidComposeViewAccessibilityDelegateCompat.view;
                            if (i3 == 64) {
                                z = false;
                                AccessibilityManager accessibilityManager = androidComposeViewAccessibilityDelegateCompat.accessibilityManager;
                                if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i4 = androidComposeViewAccessibilityDelegateCompat.focusedVirtualViewId) != i2) {
                                    if (i4 != Integer.MIN_VALUE) {
                                        AndroidComposeViewAccessibilityDelegateCompat.sendEventForVirtualView$default(androidComposeViewAccessibilityDelegateCompat, i4, 65536, null, 12);
                                    }
                                    androidComposeViewAccessibilityDelegateCompat.focusedVirtualViewId = i2;
                                    androidComposeView.invalidate();
                                    AndroidComposeViewAccessibilityDelegateCompat.sendEventForVirtualView$default(androidComposeViewAccessibilityDelegateCompat, i2, 32768, null, 12);
                                    return true;
                                }
                            } else if (i3 != 128) {
                                SemanticsConfiguration semanticsConfiguration = semanticsNode.unmergedConfig;
                                int i9 = semanticsNode.id;
                                LinkedHashMap linkedHashMap = semanticsConfiguration.props;
                                if (i3 != 256 && i3 != 512) {
                                    if (i3 == 16384) {
                                        Object obj2 = linkedHashMap.get(SemanticsActions.CopyText);
                                        AccessibilityAction accessibilityAction4 = (AccessibilityAction) (obj2 != null ? obj2 : null);
                                        if (accessibilityAction4 != null && (function0 = (Function0) accessibilityAction4.action) != null) {
                                            return ((Boolean) function0.invoke()).booleanValue();
                                        }
                                    } else {
                                        if (i3 == 131072) {
                                            if (bundle != null) {
                                                i7 = -1;
                                                i8 = bundle.getInt("ACTION_ARGUMENT_SELECTION_START_INT", -1);
                                            } else {
                                                i7 = -1;
                                                i8 = -1;
                                            }
                                            boolean accessibilitySelection = androidComposeViewAccessibilityDelegateCompat.setAccessibilitySelection(semanticsNode, i8, bundle != null ? bundle.getInt("ACTION_ARGUMENT_SELECTION_END_INT", i7) : -1, false);
                                            if (accessibilitySelection) {
                                                AndroidComposeViewAccessibilityDelegateCompat.sendEventForVirtualView$default(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.semanticsNodeIdToAccessibilityVirtualNodeId(i9), 0, null, 12);
                                            }
                                            return accessibilitySelection;
                                        }
                                        if (!InvertMatrixKt.access$enabled(semanticsNode)) {
                                            return false;
                                        }
                                        if (i3 == 1) {
                                            Object obj3 = linkedHashMap.get(SemanticsActions.RequestFocus);
                                            AccessibilityAction accessibilityAction5 = (AccessibilityAction) (obj3 != null ? obj3 : null);
                                            if (accessibilityAction5 != null && (function02 = (Function0) accessibilityAction5.action) != null) {
                                                return ((Boolean) function02.invoke()).booleanValue();
                                            }
                                        } else if (i3 != 2) {
                                            switch (i3) {
                                                case 16:
                                                    Object obj4 = linkedHashMap.get(SemanticsActions.OnClick);
                                                    if (obj4 == null) {
                                                        obj4 = null;
                                                    }
                                                    AccessibilityAction accessibilityAction6 = (AccessibilityAction) obj4;
                                                    Boolean bool = (accessibilityAction6 == null || (function03 = (Function0) accessibilityAction6.action) == null) ? null : (Boolean) function03.invoke();
                                                    AndroidComposeViewAccessibilityDelegateCompat.sendEventForVirtualView$default(androidComposeViewAccessibilityDelegateCompat, i2, 1, null, 12);
                                                    if (bool != null) {
                                                        return bool.booleanValue();
                                                    }
                                                    break;
                                                case 32:
                                                    Object obj5 = linkedHashMap.get(SemanticsActions.OnLongClick);
                                                    AccessibilityAction accessibilityAction7 = (AccessibilityAction) (obj5 != null ? obj5 : null);
                                                    if (accessibilityAction7 != null && (function04 = (Function0) accessibilityAction7.action) != null) {
                                                        return ((Boolean) function04.invoke()).booleanValue();
                                                    }
                                                    break;
                                                case 4096:
                                                case 8192:
                                                    boolean z2 = i3 == 4096;
                                                    boolean z3 = i3 == 8192;
                                                    boolean z4 = i3 == 16908345;
                                                    boolean z5 = i3 == 16908347;
                                                    boolean z6 = i3 == 16908344;
                                                    boolean z7 = i3 == 16908346;
                                                    boolean z8 = z4 || z5 || z2 || z3;
                                                    boolean z9 = z6 || z7 || z2 || z3;
                                                    if (z2 || z3) {
                                                        Object obj6 = linkedHashMap.get(SemanticsProperties.ProgressBarRangeInfo);
                                                        if (obj6 == null) {
                                                            obj6 = null;
                                                        }
                                                        ProgressBarRangeInfo progressBarRangeInfo = (ProgressBarRangeInfo) obj6;
                                                        Object obj7 = linkedHashMap.get(SemanticsActions.SetProgress);
                                                        if (obj7 == null) {
                                                            obj7 = null;
                                                        }
                                                        AccessibilityAction accessibilityAction8 = (AccessibilityAction) obj7;
                                                        if (progressBarRangeInfo != null && accessibilityAction8 != null) {
                                                            ClosedFloatRange closedFloatRange = progressBarRangeInfo.range;
                                                            float floatValue = Float.valueOf(closedFloatRange._endInclusive).floatValue();
                                                            float f6 = closedFloatRange._start;
                                                            float coerceAtLeast = Collections.coerceAtLeast(floatValue, Float.valueOf(f6).floatValue());
                                                            float coerceAtMost = Collections.coerceAtMost(Float.valueOf(f6).floatValue(), Float.valueOf(closedFloatRange._endInclusive).floatValue());
                                                            int i10 = progressBarRangeInfo.steps;
                                                            if (i10 > 0) {
                                                                f = coerceAtLeast - coerceAtMost;
                                                                f2 = i10 + 1;
                                                            } else {
                                                                f = coerceAtLeast - coerceAtMost;
                                                                f2 = 20;
                                                            }
                                                            float f7 = f / f2;
                                                            if (z3) {
                                                                f7 = -f7;
                                                            }
                                                            Function1 function14 = (Function1) accessibilityAction8.action;
                                                            if (function14 != null) {
                                                                return ((Boolean) function14.invoke(Float.valueOf(progressBarRangeInfo.current + f7))).booleanValue();
                                                            }
                                                            return false;
                                                        }
                                                    }
                                                    Rect boundsInParent = LayoutIdKt.boundsInParent((InnerNodeCoordinator) semanticsNode.layoutNode.nodes.innerCoordinator);
                                                    long Size = FragmentManager$FragmentIntentSenderContract.Size(boundsInParent.getWidth(), boundsInParent.getHeight());
                                                    ArrayList arrayList = new ArrayList();
                                                    Object obj8 = linkedHashMap.get(SemanticsActions.GetScrollViewportLength);
                                                    if (obj8 == null) {
                                                        obj8 = null;
                                                    }
                                                    AccessibilityAction accessibilityAction9 = (AccessibilityAction) obj8;
                                                    Float f8 = (accessibilityAction9 == null || (function1 = (Function1) accessibilityAction9.action) == null || !((Boolean) function1.invoke(arrayList)).booleanValue()) ? null : (Float) arrayList.get(0);
                                                    Object obj9 = linkedHashMap.get(SemanticsActions.ScrollBy);
                                                    if (obj9 == null) {
                                                        obj9 = null;
                                                    }
                                                    AccessibilityAction accessibilityAction10 = (AccessibilityAction) obj9;
                                                    if (accessibilityAction10 == null) {
                                                        return false;
                                                    }
                                                    Object obj10 = linkedHashMap.get(SemanticsProperties.HorizontalScrollAxisRange);
                                                    if (obj10 == null) {
                                                        obj10 = null;
                                                    }
                                                    ScrollAxisRange scrollAxisRange3 = (ScrollAxisRange) obj10;
                                                    Function function = accessibilityAction10.action;
                                                    if (scrollAxisRange3 != null && z8) {
                                                        float floatValue2 = f8 != null ? f8.floatValue() : Size.m294getWidthimpl(Size);
                                                        if (z4 || z3) {
                                                            floatValue2 = -floatValue2;
                                                        }
                                                        if (scrollAxisRange3.reverseScrolling) {
                                                            floatValue2 = -floatValue2;
                                                        }
                                                        if (InvertMatrixKt.access$isRtl(semanticsNode) && (z4 || z5)) {
                                                            floatValue2 = -floatValue2;
                                                        }
                                                        if (AndroidComposeViewAccessibilityDelegateCompat.performActionHelper$canScroll(scrollAxisRange3, floatValue2)) {
                                                            SemanticsPropertyKey semanticsPropertyKey = SemanticsActions.PageLeft;
                                                            if (linkedHashMap.containsKey(semanticsPropertyKey) || linkedHashMap.containsKey(SemanticsActions.PageRight)) {
                                                                if (floatValue2 > 0.0f) {
                                                                    Object obj11 = linkedHashMap.get(SemanticsActions.PageRight);
                                                                    accessibilityAction2 = (AccessibilityAction) (obj11 != null ? obj11 : null);
                                                                } else {
                                                                    Object obj12 = linkedHashMap.get(semanticsPropertyKey);
                                                                    accessibilityAction2 = (AccessibilityAction) (obj12 != null ? obj12 : null);
                                                                }
                                                                if (accessibilityAction2 != null && (function06 = (Function0) accessibilityAction2.action) != null) {
                                                                    return ((Boolean) function06.invoke()).booleanValue();
                                                                }
                                                            } else {
                                                                Function2 function22 = (Function2) function;
                                                                if (function22 != null) {
                                                                    return ((Boolean) function22.invoke(Float.valueOf(floatValue2), Float.valueOf(0.0f))).booleanValue();
                                                                }
                                                            }
                                                        }
                                                    }
                                                    Object obj13 = linkedHashMap.get(SemanticsProperties.VerticalScrollAxisRange);
                                                    if (obj13 == null) {
                                                        obj13 = null;
                                                    }
                                                    ScrollAxisRange scrollAxisRange4 = (ScrollAxisRange) obj13;
                                                    if (scrollAxisRange4 != null && z9) {
                                                        float floatValue3 = f8 != null ? f8.floatValue() : Size.m292getHeightimpl(Size);
                                                        if (z6 || z3) {
                                                            floatValue3 = -floatValue3;
                                                        }
                                                        if (scrollAxisRange4.reverseScrolling) {
                                                            floatValue3 = -floatValue3;
                                                        }
                                                        if (AndroidComposeViewAccessibilityDelegateCompat.performActionHelper$canScroll(scrollAxisRange4, floatValue3)) {
                                                            SemanticsPropertyKey semanticsPropertyKey2 = SemanticsActions.PageUp;
                                                            if (linkedHashMap.containsKey(semanticsPropertyKey2) || linkedHashMap.containsKey(SemanticsActions.PageDown)) {
                                                                if (floatValue3 > 0.0f) {
                                                                    Object obj14 = linkedHashMap.get(SemanticsActions.PageDown);
                                                                    accessibilityAction = (AccessibilityAction) (obj14 != null ? obj14 : null);
                                                                } else {
                                                                    Object obj15 = linkedHashMap.get(semanticsPropertyKey2);
                                                                    accessibilityAction = (AccessibilityAction) (obj15 != null ? obj15 : null);
                                                                }
                                                                if (accessibilityAction != null && (function05 = (Function0) accessibilityAction.action) != null) {
                                                                    return ((Boolean) function05.invoke()).booleanValue();
                                                                }
                                                            } else {
                                                                Function2 function23 = (Function2) function;
                                                                if (function23 != null) {
                                                                    return ((Boolean) function23.invoke(Float.valueOf(0.0f), Float.valueOf(floatValue3))).booleanValue();
                                                                }
                                                            }
                                                        }
                                                    }
                                                    break;
                                                case 32768:
                                                    Object obj16 = linkedHashMap.get(SemanticsActions.PasteText);
                                                    AccessibilityAction accessibilityAction11 = (AccessibilityAction) (obj16 != null ? obj16 : null);
                                                    if (accessibilityAction11 == null || (function07 = (Function0) accessibilityAction11.action) == null) {
                                                        return false;
                                                    }
                                                    return ((Boolean) function07.invoke()).booleanValue();
                                                case 65536:
                                                    Object obj17 = linkedHashMap.get(SemanticsActions.CutText);
                                                    AccessibilityAction accessibilityAction12 = (AccessibilityAction) (obj17 != null ? obj17 : null);
                                                    if (accessibilityAction12 == null || (function08 = (Function0) accessibilityAction12.action) == null) {
                                                        return false;
                                                    }
                                                    return ((Boolean) function08.invoke()).booleanValue();
                                                case 262144:
                                                    Object obj18 = linkedHashMap.get(SemanticsActions.Expand);
                                                    AccessibilityAction accessibilityAction13 = (AccessibilityAction) (obj18 != null ? obj18 : null);
                                                    if (accessibilityAction13 == null || (function09 = (Function0) accessibilityAction13.action) == null) {
                                                        return false;
                                                    }
                                                    return ((Boolean) function09.invoke()).booleanValue();
                                                case 524288:
                                                    Object obj19 = linkedHashMap.get(SemanticsActions.Collapse);
                                                    AccessibilityAction accessibilityAction14 = (AccessibilityAction) (obj19 != null ? obj19 : null);
                                                    if (accessibilityAction14 == null || (function010 = (Function0) accessibilityAction14.action) == null) {
                                                        return false;
                                                    }
                                                    return ((Boolean) function010.invoke()).booleanValue();
                                                case 1048576:
                                                    Object obj20 = linkedHashMap.get(SemanticsActions.Dismiss);
                                                    AccessibilityAction accessibilityAction15 = (AccessibilityAction) (obj20 != null ? obj20 : null);
                                                    if (accessibilityAction15 == null || (function011 = (Function0) accessibilityAction15.action) == null) {
                                                        return false;
                                                    }
                                                    return ((Boolean) function011.invoke()).booleanValue();
                                                case 2097152:
                                                    String string = bundle != null ? bundle.getString("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE") : null;
                                                    Object obj21 = linkedHashMap.get(SemanticsActions.SetText);
                                                    if (obj21 == null) {
                                                        obj21 = null;
                                                    }
                                                    AccessibilityAction accessibilityAction16 = (AccessibilityAction) obj21;
                                                    if (accessibilityAction16 == null || (function12 = (Function1) accessibilityAction16.action) == null) {
                                                        return false;
                                                    }
                                                    if (string == null) {
                                                        string = "";
                                                    }
                                                    return ((Boolean) function12.invoke(new AnnotatedString(string, null, 6))).booleanValue();
                                                case android.R.id.accessibilityActionShowOnScreen:
                                                    SemanticsNode parent = semanticsNode.getParent();
                                                    if (parent != null) {
                                                        Object obj22 = parent.unmergedConfig.props.get(SemanticsActions.ScrollBy);
                                                        if (obj22 == null) {
                                                            obj22 = null;
                                                        }
                                                        accessibilityAction3 = (AccessibilityAction) obj22;
                                                        while (parent != null && accessibilityAction3 == null) {
                                                            parent = parent.getParent();
                                                            if (parent != null) {
                                                                Object obj23 = parent.unmergedConfig.props.get(SemanticsActions.ScrollBy);
                                                                if (obj23 == null) {
                                                                    obj23 = null;
                                                                }
                                                                accessibilityAction3 = (AccessibilityAction) obj23;
                                                            }
                                                        }
                                                        if (parent == null) {
                                                            return false;
                                                        }
                                                        LayoutNode layoutNode = parent.layoutNode;
                                                        Rect boundsInParent2 = LayoutIdKt.boundsInParent((InnerNodeCoordinator) layoutNode.nodes.innerCoordinator);
                                                        LayoutCoordinates parentLayoutCoordinates = ((InnerNodeCoordinator) layoutNode.nodes.innerCoordinator).getParentLayoutCoordinates();
                                                        Rect m290translatek4lQ0M = boundsInParent2.m290translatek4lQ0M(parentLayoutCoordinates != null ? ((NodeCoordinator) parentLayoutCoordinates).mo422localToRootMKHz9U(0L) : 0L);
                                                        NodeCoordinator findCoordinatorToGetBounds$ui_release = semanticsNode.findCoordinatorToGetBounds$ui_release();
                                                        if (findCoordinatorToGetBounds$ui_release != null) {
                                                            if (!findCoordinatorToGetBounds$ui_release.getTail().isAttached) {
                                                                findCoordinatorToGetBounds$ui_release = null;
                                                            }
                                                            if (findCoordinatorToGetBounds$ui_release != null) {
                                                                j = findCoordinatorToGetBounds$ui_release.mo422localToRootMKHz9U(0L);
                                                                NodeCoordinator findCoordinatorToGetBounds$ui_release2 = semanticsNode.findCoordinatorToGetBounds$ui_release();
                                                                Rect m585Recttz77jQw = IntSizeKt.m585Recttz77jQw(j, IntSizeKt.m587toSizeozmzZPI(findCoordinatorToGetBounds$ui_release2 != null ? findCoordinatorToGetBounds$ui_release2.measuredSize : 0L));
                                                                SemanticsPropertyKey semanticsPropertyKey3 = SemanticsProperties.HorizontalScrollAxisRange;
                                                                LinkedHashMap linkedHashMap2 = parent.unmergedConfig.props;
                                                                obj = linkedHashMap2.get(semanticsPropertyKey3);
                                                                if (obj == null) {
                                                                    obj = null;
                                                                }
                                                                scrollAxisRange = (ScrollAxisRange) obj;
                                                                Object obj24 = linkedHashMap2.get(SemanticsProperties.VerticalScrollAxisRange);
                                                                scrollAxisRange2 = (ScrollAxisRange) (obj24 != null ? obj24 : null);
                                                                f3 = m585Recttz77jQw.left - m290translatek4lQ0M.left;
                                                                f4 = m585Recttz77jQw.right - m290translatek4lQ0M.right;
                                                                if (Math.signum(f3) == Math.signum(f4)) {
                                                                    f3 = 0.0f;
                                                                } else if (Math.abs(f3) >= Math.abs(f4)) {
                                                                    f3 = f4;
                                                                }
                                                                if (scrollAxisRange != null && scrollAxisRange.reverseScrolling) {
                                                                    f3 = -f3;
                                                                }
                                                                if (InvertMatrixKt.access$isRtl(semanticsNode)) {
                                                                    f3 = -f3;
                                                                }
                                                                float f9 = m585Recttz77jQw.top - m290translatek4lQ0M.top;
                                                                float f10 = m585Recttz77jQw.bottom - m290translatek4lQ0M.bottom;
                                                                f5 = Math.signum(f9) == Math.signum(f10) ? Math.abs(f9) < Math.abs(f10) ? f9 : f10 : 0.0f;
                                                                if (scrollAxisRange2 != null && scrollAxisRange2.reverseScrolling) {
                                                                    f5 = -f5;
                                                                }
                                                                if (accessibilityAction3 == null && (function2 = (Function2) accessibilityAction3.action) != null) {
                                                                    return ((Boolean) function2.invoke(Float.valueOf(f3), Float.valueOf(f5))).booleanValue();
                                                                }
                                                            }
                                                        }
                                                        j = 0;
                                                        NodeCoordinator findCoordinatorToGetBounds$ui_release22 = semanticsNode.findCoordinatorToGetBounds$ui_release();
                                                        Rect m585Recttz77jQw2 = IntSizeKt.m585Recttz77jQw(j, IntSizeKt.m587toSizeozmzZPI(findCoordinatorToGetBounds$ui_release22 != null ? findCoordinatorToGetBounds$ui_release22.measuredSize : 0L));
                                                        SemanticsPropertyKey semanticsPropertyKey32 = SemanticsProperties.HorizontalScrollAxisRange;
                                                        LinkedHashMap linkedHashMap22 = parent.unmergedConfig.props;
                                                        obj = linkedHashMap22.get(semanticsPropertyKey32);
                                                        if (obj == null) {
                                                        }
                                                        scrollAxisRange = (ScrollAxisRange) obj;
                                                        Object obj242 = linkedHashMap22.get(SemanticsProperties.VerticalScrollAxisRange);
                                                        scrollAxisRange2 = (ScrollAxisRange) (obj242 != null ? obj242 : null);
                                                        f3 = m585Recttz77jQw2.left - m290translatek4lQ0M.left;
                                                        f4 = m585Recttz77jQw2.right - m290translatek4lQ0M.right;
                                                        if (Math.signum(f3) == Math.signum(f4)) {
                                                        }
                                                        if (scrollAxisRange != null) {
                                                            f3 = -f3;
                                                        }
                                                        if (InvertMatrixKt.access$isRtl(semanticsNode)) {
                                                        }
                                                        float f92 = m585Recttz77jQw2.top - m290translatek4lQ0M.top;
                                                        float f102 = m585Recttz77jQw2.bottom - m290translatek4lQ0M.bottom;
                                                        if (Math.signum(f92) == Math.signum(f102)) {
                                                        }
                                                        if (scrollAxisRange2 != null) {
                                                            f5 = -f5;
                                                        }
                                                        return accessibilityAction3 == null ? false : false;
                                                    }
                                                    accessibilityAction3 = null;
                                                    break;
                                                case android.R.id.accessibilityActionSetProgress:
                                                    if (bundle == null || !bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                                                        return false;
                                                    }
                                                    Object obj25 = linkedHashMap.get(SemanticsActions.SetProgress);
                                                    AccessibilityAction accessibilityAction17 = (AccessibilityAction) (obj25 != null ? obj25 : null);
                                                    if (accessibilityAction17 == null || (function13 = (Function1) accessibilityAction17.action) == null) {
                                                        return false;
                                                    }
                                                    return ((Boolean) function13.invoke(Float.valueOf(bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")))).booleanValue();
                                                case android.R.id.accessibilityActionImeEnter:
                                                    Object obj26 = linkedHashMap.get(SemanticsActions.OnImeAction);
                                                    AccessibilityAction accessibilityAction18 = (AccessibilityAction) (obj26 != null ? obj26 : null);
                                                    if (accessibilityAction18 == null || (function012 = (Function0) accessibilityAction18.action) == null) {
                                                        return false;
                                                    }
                                                    return ((Boolean) function012.invoke()).booleanValue();
                                                default:
                                                    switch (i3) {
                                                        case android.R.id.accessibilityActionScrollUp:
                                                        case android.R.id.accessibilityActionScrollLeft:
                                                        case android.R.id.accessibilityActionScrollDown:
                                                        case android.R.id.accessibilityActionScrollRight:
                                                            break;
                                                        default:
                                                            switch (i3) {
                                                                case android.R.id.accessibilityActionPageUp:
                                                                    Object obj27 = linkedHashMap.get(SemanticsActions.PageUp);
                                                                    AccessibilityAction accessibilityAction19 = (AccessibilityAction) (obj27 != null ? obj27 : null);
                                                                    if (accessibilityAction19 == null || (function013 = (Function0) accessibilityAction19.action) == null) {
                                                                        return false;
                                                                    }
                                                                    return ((Boolean) function013.invoke()).booleanValue();
                                                                case android.R.id.accessibilityActionPageDown:
                                                                    Object obj28 = linkedHashMap.get(SemanticsActions.PageDown);
                                                                    AccessibilityAction accessibilityAction20 = (AccessibilityAction) (obj28 != null ? obj28 : null);
                                                                    if (accessibilityAction20 == null || (function014 = (Function0) accessibilityAction20.action) == null) {
                                                                        return false;
                                                                    }
                                                                    return ((Boolean) function014.invoke()).booleanValue();
                                                                case android.R.id.accessibilityActionPageLeft:
                                                                    Object obj29 = linkedHashMap.get(SemanticsActions.PageLeft);
                                                                    AccessibilityAction accessibilityAction21 = (AccessibilityAction) (obj29 != null ? obj29 : null);
                                                                    if (accessibilityAction21 == null || (function015 = (Function0) accessibilityAction21.action) == null) {
                                                                        return false;
                                                                    }
                                                                    return ((Boolean) function015.invoke()).booleanValue();
                                                                case android.R.id.accessibilityActionPageRight:
                                                                    Object obj30 = linkedHashMap.get(SemanticsActions.PageRight);
                                                                    AccessibilityAction accessibilityAction22 = (AccessibilityAction) (obj30 != null ? obj30 : null);
                                                                    if (accessibilityAction22 == null || (function016 = (Function0) accessibilityAction22.action) == null) {
                                                                        return false;
                                                                    }
                                                                    return ((Boolean) function016.invoke()).booleanValue();
                                                                default:
                                                                    SparseArrayCompat sparseArrayCompat = (SparseArrayCompat) androidComposeViewAccessibilityDelegateCompat.actionIdToLabel.get(i2);
                                                                    if (sparseArrayCompat == null || ((CharSequence) sparseArrayCompat.get(i3)) == null) {
                                                                        return false;
                                                                    }
                                                                    Object obj31 = linkedHashMap.get(SemanticsActions.CustomActions);
                                                                    List list = (List) (obj31 != null ? obj31 : null);
                                                                    if (list == null || list.size() <= 0) {
                                                                        return false;
                                                                    }
                                                                    list.get(0).getClass();
                                                                    throw new ClassCastException();
                                                            }
                                                    }
                                            }
                                        } else {
                                            Object obj32 = linkedHashMap.get(SemanticsProperties.Focused);
                                            if (Intrinsics.areEqual(obj32 != null ? obj32 : null, Boolean.TRUE)) {
                                                ((FocusOwnerImpl) androidComposeView.getFocusOwner()).m256clearFocusI7lrPNg(8, false, true);
                                                return true;
                                            }
                                        }
                                    }
                                    return false;
                                }
                                if (bundle != null) {
                                    int i11 = bundle.getInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT");
                                    boolean z10 = bundle.getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN");
                                    boolean z11 = i3 == 256;
                                    Integer num = androidComposeViewAccessibilityDelegateCompat.previousTraversedNode;
                                    if (num == null || i9 != num.intValue()) {
                                        androidComposeViewAccessibilityDelegateCompat.accessibilityCursorPosition = -1;
                                        androidComposeViewAccessibilityDelegateCompat.previousTraversedNode = Integer.valueOf(i9);
                                    }
                                    String iterableTextForAccessibility = AndroidComposeViewAccessibilityDelegateCompat.getIterableTextForAccessibility(semanticsNode);
                                    if (iterableTextForAccessibility != null && iterableTextForAccessibility.length() != 0) {
                                        String iterableTextForAccessibility2 = AndroidComposeViewAccessibilityDelegateCompat.getIterableTextForAccessibility(semanticsNode);
                                        if (iterableTextForAccessibility2 != null && iterableTextForAccessibility2.length() != 0) {
                                            if (i11 == 1) {
                                                Locale locale = androidComposeView.getContext().getResources().getConfiguration().locale;
                                                if (AccessibilityIterators$WordTextSegmentIterator.instance$1 == null) {
                                                    AccessibilityIterators$WordTextSegmentIterator accessibilityIterators$WordTextSegmentIterator = new AccessibilityIterators$WordTextSegmentIterator(1);
                                                    accessibilityIterators$WordTextSegmentIterator.impl = BreakIterator.getCharacterInstance(locale);
                                                    AccessibilityIterators$WordTextSegmentIterator.instance$1 = accessibilityIterators$WordTextSegmentIterator;
                                                }
                                                AccessibilityIterators$WordTextSegmentIterator accessibilityIterators$WordTextSegmentIterator2 = AccessibilityIterators$WordTextSegmentIterator.instance$1;
                                                Intrinsics.checkNotNull(accessibilityIterators$WordTextSegmentIterator2, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator");
                                                accessibilityIterators$WordTextSegmentIterator2.initialize(iterableTextForAccessibility2);
                                                accessibilityIterators$AbstractTextSegmentIterator = accessibilityIterators$WordTextSegmentIterator2;
                                            } else if (i11 != 2) {
                                                if (i11 != 4) {
                                                    if (i11 == 8) {
                                                        if (AccessibilityIterators$ParagraphTextSegmentIterator.instance == null) {
                                                            AccessibilityIterators$ParagraphTextSegmentIterator.instance = new AccessibilityIterators$ParagraphTextSegmentIterator();
                                                        }
                                                        AccessibilityIterators$ParagraphTextSegmentIterator accessibilityIterators$ParagraphTextSegmentIterator = AccessibilityIterators$ParagraphTextSegmentIterator.instance;
                                                        Intrinsics.checkNotNull(accessibilityIterators$ParagraphTextSegmentIterator, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator");
                                                        accessibilityIterators$ParagraphTextSegmentIterator.text = iterableTextForAccessibility2;
                                                        accessibilityIterators$AbstractTextSegmentIterator = accessibilityIterators$ParagraphTextSegmentIterator;
                                                    }
                                                }
                                                if (linkedHashMap.containsKey(SemanticsActions.GetTextLayoutResult) && (textLayoutResult = InvertMatrixKt.getTextLayoutResult(semanticsConfiguration)) != null) {
                                                    if (i11 == 4) {
                                                        if (AccessibilityIterators$WordTextSegmentIterator.lineInstance == null) {
                                                            AccessibilityIterators$WordTextSegmentIterator.lineInstance = new AccessibilityIterators$WordTextSegmentIterator(2);
                                                        }
                                                        AccessibilityIterators$WordTextSegmentIterator accessibilityIterators$WordTextSegmentIterator3 = AccessibilityIterators$WordTextSegmentIterator.lineInstance;
                                                        Intrinsics.checkNotNull(accessibilityIterators$WordTextSegmentIterator3, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator");
                                                        accessibilityIterators$WordTextSegmentIterator3.text = iterableTextForAccessibility2;
                                                        accessibilityIterators$WordTextSegmentIterator3.impl = textLayoutResult;
                                                        accessibilityIterators$AbstractTextSegmentIterator2 = accessibilityIterators$WordTextSegmentIterator3;
                                                    } else {
                                                        if (AccessibilityIterators$PageTextSegmentIterator.pageInstance == null) {
                                                            AccessibilityIterators$PageTextSegmentIterator accessibilityIterators$PageTextSegmentIterator = new AccessibilityIterators$PageTextSegmentIterator();
                                                            new android.graphics.Rect();
                                                            AccessibilityIterators$PageTextSegmentIterator.pageInstance = accessibilityIterators$PageTextSegmentIterator;
                                                        }
                                                        AccessibilityIterators$PageTextSegmentIterator accessibilityIterators$PageTextSegmentIterator2 = AccessibilityIterators$PageTextSegmentIterator.pageInstance;
                                                        Intrinsics.checkNotNull(accessibilityIterators$PageTextSegmentIterator2, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator");
                                                        accessibilityIterators$PageTextSegmentIterator2.text = iterableTextForAccessibility2;
                                                        accessibilityIterators$PageTextSegmentIterator2.layoutResult = textLayoutResult;
                                                        accessibilityIterators$PageTextSegmentIterator2.node = semanticsNode;
                                                        accessibilityIterators$AbstractTextSegmentIterator2 = accessibilityIterators$PageTextSegmentIterator2;
                                                    }
                                                }
                                            } else {
                                                Locale locale2 = androidComposeView.getContext().getResources().getConfiguration().locale;
                                                if (AccessibilityIterators$WordTextSegmentIterator.instance == null) {
                                                    AccessibilityIterators$WordTextSegmentIterator accessibilityIterators$WordTextSegmentIterator4 = new AccessibilityIterators$WordTextSegmentIterator(0);
                                                    accessibilityIterators$WordTextSegmentIterator4.impl = BreakIterator.getWordInstance(locale2);
                                                    AccessibilityIterators$WordTextSegmentIterator.instance = accessibilityIterators$WordTextSegmentIterator4;
                                                }
                                                AccessibilityIterators$WordTextSegmentIterator accessibilityIterators$WordTextSegmentIterator5 = AccessibilityIterators$WordTextSegmentIterator.instance;
                                                Intrinsics.checkNotNull(accessibilityIterators$WordTextSegmentIterator5, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator");
                                                accessibilityIterators$WordTextSegmentIterator5.initialize(iterableTextForAccessibility2);
                                                accessibilityIterators$AbstractTextSegmentIterator = accessibilityIterators$WordTextSegmentIterator5;
                                            }
                                            accessibilityIterators$AbstractTextSegmentIterator2 = accessibilityIterators$AbstractTextSegmentIterator;
                                        }
                                        if (accessibilityIterators$AbstractTextSegmentIterator2 != null) {
                                            int accessibilitySelectionEnd = androidComposeViewAccessibilityDelegateCompat.getAccessibilitySelectionEnd(semanticsNode);
                                            if (accessibilitySelectionEnd == -1) {
                                                accessibilitySelectionEnd = z11 ? 0 : iterableTextForAccessibility.length();
                                            }
                                            int[] following = z11 ? accessibilityIterators$AbstractTextSegmentIterator2.following(accessibilitySelectionEnd) : accessibilityIterators$AbstractTextSegmentIterator2.preceding(accessibilitySelectionEnd);
                                            if (following != null) {
                                                int i12 = following[0];
                                                int i13 = following[1];
                                                if (z10 && !linkedHashMap.containsKey(SemanticsProperties.ContentDescription) && linkedHashMap.containsKey(SemanticsProperties.EditableText)) {
                                                    i5 = androidComposeViewAccessibilityDelegateCompat.getAccessibilitySelectionStart(semanticsNode);
                                                    if (i5 == -1) {
                                                        i5 = z11 ? i12 : i13;
                                                    }
                                                    i6 = z11 ? i13 : i12;
                                                } else {
                                                    i5 = z11 ? i13 : i12;
                                                    i6 = i5;
                                                }
                                                androidComposeViewAccessibilityDelegateCompat.pendingTextTraversedEvent = new FlowLayoutBuildingBlocks(semanticsNode, z11 ? 256 : 512, i11, i12, i13, SystemClock.uptimeMillis());
                                                androidComposeViewAccessibilityDelegateCompat.setAccessibilitySelection(semanticsNode, i5, i6, true);
                                                return true;
                                            }
                                        }
                                        return false;
                                    }
                                }
                                z = false;
                            } else {
                                z = false;
                                if (androidComposeViewAccessibilityDelegateCompat.focusedVirtualViewId == i2) {
                                    androidComposeViewAccessibilityDelegateCompat.focusedVirtualViewId = Integer.MIN_VALUE;
                                    androidComposeViewAccessibilityDelegateCompat.currentlyFocusedANI = null;
                                    androidComposeView.invalidate();
                                    AndroidComposeViewAccessibilityDelegateCompat.sendEventForVirtualView$default(androidComposeViewAccessibilityDelegateCompat, i2, 65536, null, 12);
                                    return true;
                                }
                            }
                        }
                        return z;
                    }
                };
                break;
            case OffsetKt.Horizontal /* 15 */:
                this.mLifecycleOwner = new MutableVector(new Reference[16]);
                this.mLoaderViewModel = new ReferenceQueue();
                break;
            case 18:
                this.mLifecycleOwner = new Lock(12, false);
                this.mLoaderViewModel = new Hpack.Reader(16);
                break;
            case 24:
                this.mLifecycleOwner = new HashMap();
                break;
            default:
                this.mLifecycleOwner = new LinkedHashMap();
                this.mLoaderViewModel = new LinkedHashMap();
                break;
        }
    }

    public LoaderManagerImpl(MediaCodec.CryptoInfo cryptoInfo) {
        this.$r8$classId = 26;
        this.mLifecycleOwner = cryptoInfo;
        this.mLoaderViewModel = new MediaCodec.CryptoInfo.Pattern(0, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoaderManagerImpl(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat) {
        this(14);
        this.$r8$classId = 14;
        this.mLoaderViewModel = androidComposeViewAccessibilityDelegateCompat;
    }
}
