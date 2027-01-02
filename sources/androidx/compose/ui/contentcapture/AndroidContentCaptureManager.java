package androidx.compose.ui.contentcapture;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import androidx.activity.ComponentDialog$$ExternalSyntheticLambda1;
import androidx.activity.OnBackPressedDispatcher$addCallback$1;
import androidx.collection.ArraySet;
import androidx.collection.IntObjectMapKt;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableIntSet;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.Snake;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.InvertMatrixKt;
import androidx.compose.ui.platform.SemanticsNodeCopy;
import androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds;
import androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat;
import androidx.compose.ui.platform.coreshims.ViewCompatShims$Api26Impl;
import androidx.compose.ui.platform.coreshims.ViewStructureCompat;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.TextUnit;
import androidx.core.view.WindowCompat;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.media3.common.util.Util$$ExternalSyntheticApiModelOutline0;
import androidx.media3.extractor.ts.TsUtil;
import com.sonora.player.library.MediaLibrary$$ExternalSyntheticLambda5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.Consumer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator;
import kotlinx.coroutines.channels.ChannelKt;

/* loaded from: classes.dex */
public final class AndroidContentCaptureManager implements DefaultLifecycleObserver, View.OnAttachStateChangeListener {
    public boolean checkingForSemanticsChanges;
    public final ComponentDialog$$ExternalSyntheticLambda1 contentCaptureChangeChecker;
    public ContentCaptureSessionCompat contentCaptureSession;
    public MutableIntObjectMap currentSemanticsNodes;
    public long currentSemanticsNodesSnapshotTimestampMillis;
    public final OnBackPressedDispatcher$addCallback$1 onContentCaptureSession;
    public final MutableIntObjectMap previousSemanticsNodes;
    public SemanticsNodeCopy previousSemanticsRoot;
    public final AndroidComposeView view;
    public final MutableIntObjectMap bufferedAppearedNodes = new MutableIntObjectMap();
    public final MutableIntSet bufferedDisappearedNodes = new MutableIntSet();
    public final long SendRecurringContentCaptureEventsIntervalMillis = 100;
    public int translateStatus = 1;
    public boolean currentSemanticsNodesInvalidated = true;
    public final ArraySet subtreeChangedLayoutNodes = new ArraySet(null);
    public final BufferedChannel boundsUpdateChannel = ChannelKt.Channel$default(1, 6, null);
    public final Handler handler = new Handler(Looper.getMainLooper());

    public final class ViewTranslationHelperMethods {
        public static final ViewTranslationHelperMethods INSTANCE = new ViewTranslationHelperMethods();

        /* JADX WARN: Code restructure failed: missing block: B:6:0x0017, code lost:
        
            r0 = r0.getValue("android:text");
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x001d, code lost:
        
            r0 = r0.getText();
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static void doTranslation(AndroidContentCaptureManager androidContentCaptureManager, LongSparseArray longSparseArray) {
            TranslationResponseValue value;
            CharSequence text;
            SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds;
            SemanticsNode semanticsNode;
            Function1 function1;
            int i = 0;
            while (i < longSparseArray.size()) {
                int i2 = i + 1;
                long keyAt = longSparseArray.keyAt(i);
                ViewTranslationResponse m621m = Util$$ExternalSyntheticApiModelOutline0.m621m(longSparseArray.get(keyAt));
                if (m621m != null && value != null && text != null && (semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) androidContentCaptureManager.getCurrentSemanticsNodes$ui_release().get((int) keyAt)) != null && (semanticsNode = semanticsNodeWithAdjustedBounds.semanticsNode) != null) {
                    Object obj = semanticsNode.unmergedConfig.props.get(SemanticsActions.SetTextSubstitution);
                    if (obj == null) {
                        obj = null;
                    }
                    AccessibilityAction accessibilityAction = (AccessibilityAction) obj;
                    if (accessibilityAction != null && (function1 = (Function1) accessibilityAction.action) != null) {
                    }
                }
                i = i2;
            }
        }

        public final void onCreateVirtualViewTranslationRequests(AndroidContentCaptureManager androidContentCaptureManager, long[] jArr, int[] iArr, Consumer<ViewTranslationRequest> consumer) {
            SemanticsNode semanticsNode;
            String fastJoinToString$default;
            TranslationRequestValue forText;
            ViewTranslationRequest build;
            for (long j : jArr) {
                SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) androidContentCaptureManager.getCurrentSemanticsNodes$ui_release().get((int) j);
                if (semanticsNodeWithAdjustedBounds != null && (semanticsNode = semanticsNodeWithAdjustedBounds.semanticsNode) != null) {
                    Util$$ExternalSyntheticApiModelOutline0.m622m();
                    ViewTranslationRequest.Builder m = Util$$ExternalSyntheticApiModelOutline0.m(androidContentCaptureManager.view.getAutofillId(), semanticsNode.id);
                    Object obj = semanticsNode.unmergedConfig.props.get(SemanticsProperties.Text);
                    if (obj == null) {
                        obj = null;
                    }
                    List list = (List) obj;
                    if (list != null && (fastJoinToString$default = WindowCompat.fastJoinToString$default("\n", list)) != null) {
                        forText = TranslationRequestValue.forText(new AnnotatedString(fastJoinToString$default, null, 6));
                        m.setValue("android:text", forText);
                        build = m.build();
                        consumer.accept(build);
                    }
                }
            }
        }

        public final void onVirtualViewTranslationResponses(AndroidContentCaptureManager androidContentCaptureManager, LongSparseArray<ViewTranslationResponse> longSparseArray) {
            if (Build.VERSION.SDK_INT < 31) {
                return;
            }
            if (Intrinsics.areEqual(Looper.getMainLooper().getThread(), Thread.currentThread())) {
                doTranslation(androidContentCaptureManager, longSparseArray);
            } else {
                androidContentCaptureManager.view.post(new MediaLibrary$$ExternalSyntheticLambda5(androidContentCaptureManager, 2, longSparseArray));
            }
        }
    }

    public AndroidContentCaptureManager(AndroidComposeView androidComposeView, OnBackPressedDispatcher$addCallback$1 onBackPressedDispatcher$addCallback$1) {
        this.view = androidComposeView;
        this.onContentCaptureSession = onBackPressedDispatcher$addCallback$1;
        MutableIntObjectMap mutableIntObjectMap = IntObjectMapKt.EmptyIntObjectMap;
        Intrinsics.checkNotNull(mutableIntObjectMap, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.currentSemanticsNodes = mutableIntObjectMap;
        this.previousSemanticsNodes = new MutableIntObjectMap();
        SemanticsNode unmergedRootSemanticsNode = androidComposeView.getSemanticsOwner().getUnmergedRootSemanticsNode();
        Intrinsics.checkNotNull(mutableIntObjectMap, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.previousSemanticsRoot = new SemanticsNodeCopy(unmergedRootSemanticsNode, mutableIntObjectMap);
        this.contentCaptureChangeChecker = new ComponentDialog$$ExternalSyntheticLambda1(3, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0060 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0069 A[Catch: all -> 0x0076, TryCatch #1 {all -> 0x0076, blocks: (B:11:0x0054, B:15:0x0061, B:17:0x0069, B:19:0x0072, B:20:0x007a, B:22:0x007e, B:23:0x0087, B:10:0x004a), top: B:9:0x004a }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0022 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0047  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0098 -> B:11:0x0054). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object boundsUpdatesEventLoop$ui_release(ContinuationImpl continuationImpl) {
        AndroidContentCaptureManager$boundsUpdatesEventLoop$1 androidContentCaptureManager$boundsUpdatesEventLoop$1;
        Object obj;
        CoroutineSingletons coroutineSingletons;
        AndroidContentCaptureManager androidContentCaptureManager;
        BufferedChannel.BufferedChannelIterator bufferedChannelIterator;
        if (continuationImpl instanceof AndroidContentCaptureManager$boundsUpdatesEventLoop$1) {
            androidContentCaptureManager$boundsUpdatesEventLoop$1 = (AndroidContentCaptureManager$boundsUpdatesEventLoop$1) continuationImpl;
            int i = androidContentCaptureManager$boundsUpdatesEventLoop$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                androidContentCaptureManager$boundsUpdatesEventLoop$1.label = i - Integer.MIN_VALUE;
                obj = androidContentCaptureManager$boundsUpdatesEventLoop$1.result;
                coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                androidContentCaptureManager = androidContentCaptureManager$boundsUpdatesEventLoop$1.label;
                if (androidContentCaptureManager == 0) {
                    try {
                        if (androidContentCaptureManager == 1) {
                            BufferedChannel.BufferedChannelIterator bufferedChannelIterator2 = androidContentCaptureManager$boundsUpdatesEventLoop$1.L$1;
                            AndroidContentCaptureManager androidContentCaptureManager2 = androidContentCaptureManager$boundsUpdatesEventLoop$1.L$0;
                            ResultKt.throwOnFailure(obj);
                            bufferedChannelIterator = bufferedChannelIterator2;
                            this = androidContentCaptureManager2;
                            if (!((Boolean) obj).booleanValue()) {
                                this.subtreeChangedLayoutNodes.clear();
                                return Unit.INSTANCE;
                            }
                            bufferedChannelIterator.next();
                            if (this.isEnabled$ui_release()) {
                                this.notifyContentCaptureChanges();
                            }
                            if (!this.checkingForSemanticsChanges) {
                                this.checkingForSemanticsChanges = true;
                                this.handler.post(this.contentCaptureChangeChecker);
                            }
                            this.subtreeChangedLayoutNodes.clear();
                            long j = this.SendRecurringContentCaptureEventsIntervalMillis;
                            androidContentCaptureManager$boundsUpdatesEventLoop$1.L$0 = this;
                            androidContentCaptureManager$boundsUpdatesEventLoop$1.L$1 = bufferedChannelIterator;
                            androidContentCaptureManager$boundsUpdatesEventLoop$1.label = 2;
                            if (JobKt.delay(j, androidContentCaptureManager$boundsUpdatesEventLoop$1) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } else {
                            if (androidContentCaptureManager != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            BufferedChannel.BufferedChannelIterator bufferedChannelIterator3 = androidContentCaptureManager$boundsUpdatesEventLoop$1.L$1;
                            AndroidContentCaptureManager androidContentCaptureManager3 = androidContentCaptureManager$boundsUpdatesEventLoop$1.L$0;
                            ResultKt.throwOnFailure(obj);
                            bufferedChannelIterator = bufferedChannelIterator3;
                            this = androidContentCaptureManager3;
                        }
                    } catch (Throwable th) {
                        th = th;
                        androidContentCaptureManager.subtreeChangedLayoutNodes.clear();
                        throw th;
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    try {
                        BufferedChannel bufferedChannel = this.boundsUpdateChannel;
                        bufferedChannel.getClass();
                        bufferedChannelIterator = bufferedChannel.new BufferedChannelIterator();
                    } catch (Throwable th2) {
                        androidContentCaptureManager = this;
                        th = th2;
                        androidContentCaptureManager.subtreeChangedLayoutNodes.clear();
                        throw th;
                    }
                }
                androidContentCaptureManager$boundsUpdatesEventLoop$1.L$0 = this;
                androidContentCaptureManager$boundsUpdatesEventLoop$1.L$1 = bufferedChannelIterator;
                androidContentCaptureManager$boundsUpdatesEventLoop$1.label = 1;
                obj = bufferedChannelIterator.hasNext(androidContentCaptureManager$boundsUpdatesEventLoop$1);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
                if (!((Boolean) obj).booleanValue()) {
                }
            }
        }
        androidContentCaptureManager$boundsUpdatesEventLoop$1 = new AndroidContentCaptureManager$boundsUpdatesEventLoop$1(this, continuationImpl);
        obj = androidContentCaptureManager$boundsUpdatesEventLoop$1.result;
        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        androidContentCaptureManager = androidContentCaptureManager$boundsUpdatesEventLoop$1.label;
        if (androidContentCaptureManager == 0) {
        }
        androidContentCaptureManager$boundsUpdatesEventLoop$1.L$0 = this;
        androidContentCaptureManager$boundsUpdatesEventLoop$1.L$1 = bufferedChannelIterator;
        androidContentCaptureManager$boundsUpdatesEventLoop$1.label = 1;
        obj = bufferedChannelIterator.hasNext(androidContentCaptureManager$boundsUpdatesEventLoop$1);
        if (obj == coroutineSingletons) {
        }
        if (!((Boolean) obj).booleanValue()) {
        }
    }

    public final MutableIntObjectMap getCurrentSemanticsNodes$ui_release() {
        if (this.currentSemanticsNodesInvalidated) {
            this.currentSemanticsNodesInvalidated = false;
            this.currentSemanticsNodes = InvertMatrixKt.getAllUncoveredSemanticsNodesToIntObjectMap(this.view.getSemanticsOwner());
            this.currentSemanticsNodesSnapshotTimestampMillis = System.currentTimeMillis();
        }
        return this.currentSemanticsNodes;
    }

    public final boolean isEnabled$ui_release() {
        return this.contentCaptureSession != null;
    }

    public final void notifyContentCaptureChanges() {
        String str;
        ContentCaptureSessionCompat contentCaptureSessionCompat = this.contentCaptureSession;
        if (contentCaptureSessionCompat == null) {
            return;
        }
        MutableIntObjectMap mutableIntObjectMap = this.bufferedAppearedNodes;
        int i = mutableIntObjectMap._size;
        ContentCaptureSession contentCaptureSession = contentCaptureSessionCompat.mWrappedObj;
        char c = 7;
        int i2 = 0;
        View view = contentCaptureSessionCompat.mView;
        if (i != 0) {
            ArrayList arrayList = new ArrayList();
            Object[] objArr = mutableIntObjectMap.values;
            long[] jArr = mutableIntObjectMap.metadata;
            int length = jArr.length - 2;
            str = "TREAT_AS_VIEW_TREE_APPEARED";
            if (length >= 0) {
                int i3 = 0;
                while (true) {
                    long j = jArr[i3];
                    if ((((~j) << c) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        for (int i5 = 0; i5 < i4; i5++) {
                            if ((j & 255) < 128) {
                                arrayList.add((ViewStructureCompat) objArr[(i3 << 3) + i5]);
                            }
                            j >>= 8;
                        }
                        if (i4 != 8) {
                            break;
                        }
                    }
                    if (i3 == length) {
                        break;
                    }
                    i3++;
                    c = 7;
                }
            }
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                arrayList2.add(((ViewStructureCompat) arrayList.get(i6)).mWrappedObj);
            }
            if (Build.VERSION.SDK_INT >= 34) {
                ContentCaptureSessionCompat.Api34Impl.notifyViewsAppeared(contentCaptureSession, arrayList2);
            } else {
                ViewStructure newViewStructure = ContentCaptureSessionCompat.Api29Impl.newViewStructure(contentCaptureSession, view);
                ContentCaptureSessionCompat.Api23Impl.getExtras(newViewStructure).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
                ContentCaptureSessionCompat.Api29Impl.notifyViewAppeared(contentCaptureSession, newViewStructure);
                for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                    ContentCaptureSessionCompat.Api29Impl.notifyViewAppeared(contentCaptureSession, (ViewStructure) arrayList2.get(i7));
                }
                ViewStructure newViewStructure2 = ContentCaptureSessionCompat.Api29Impl.newViewStructure(contentCaptureSession, view);
                ContentCaptureSessionCompat.Api23Impl.getExtras(newViewStructure2).putBoolean(str, true);
                ContentCaptureSessionCompat.Api29Impl.notifyViewAppeared(contentCaptureSession, newViewStructure2);
            }
            mutableIntObjectMap.clear();
        } else {
            str = "TREAT_AS_VIEW_TREE_APPEARED";
        }
        MutableIntSet mutableIntSet = this.bufferedDisappearedNodes;
        if (mutableIntSet._size != 0) {
            ArrayList arrayList3 = new ArrayList();
            int[] iArr = mutableIntSet.elements;
            long[] jArr2 = mutableIntSet.metadata;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                int i8 = 0;
                while (true) {
                    long j2 = jArr2[i8];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i9 = 8 - ((~(i8 - length2)) >>> 31);
                        for (int i10 = 0; i10 < i9; i10++) {
                            if ((j2 & 255) < 128) {
                                arrayList3.add(Integer.valueOf(iArr[(i8 << 3) + i10]));
                            }
                            j2 >>= 8;
                        }
                        if (i9 != 8) {
                            break;
                        }
                    }
                    if (i8 == length2) {
                        break;
                    } else {
                        i8++;
                    }
                }
            }
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            int size2 = arrayList3.size();
            for (int i11 = 0; i11 < size2; i11++) {
                arrayList4.add(Long.valueOf(((Number) arrayList3.get(i11)).intValue()));
            }
            long[] jArr3 = new long[arrayList4.size()];
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                jArr3[i2] = ((Number) it.next()).longValue();
                i2++;
            }
            if (Build.VERSION.SDK_INT >= 34) {
                ContentCaptureSessionCompat.Api29Impl.notifyViewsDisappeared(contentCaptureSession, ViewCompatShims$Api26Impl.getAutofillId(view), jArr3);
            } else {
                ViewStructure newViewStructure3 = ContentCaptureSessionCompat.Api29Impl.newViewStructure(contentCaptureSession, view);
                ContentCaptureSessionCompat.Api23Impl.getExtras(newViewStructure3).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
                ContentCaptureSessionCompat.Api29Impl.notifyViewAppeared(contentCaptureSession, newViewStructure3);
                ContentCaptureSessionCompat.Api29Impl.notifyViewsDisappeared(contentCaptureSession, ViewCompatShims$Api26Impl.getAutofillId(view), jArr3);
                ViewStructure newViewStructure4 = ContentCaptureSessionCompat.Api29Impl.newViewStructure(contentCaptureSession, view);
                ContentCaptureSessionCompat.Api23Impl.getExtras(newViewStructure4).putBoolean(str, true);
                ContentCaptureSessionCompat.Api29Impl.notifyViewAppeared(contentCaptureSession, newViewStructure4);
            }
            mutableIntSet.clear();
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(LifecycleOwner lifecycleOwner) {
        this.contentCaptureSession = (ContentCaptureSessionCompat) this.onContentCaptureSession.invoke();
        updateBuffersOnAppeared(this.view.getSemanticsOwner().getUnmergedRootSemanticsNode());
        notifyContentCaptureChanges();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(LifecycleOwner lifecycleOwner) {
        updateBuffersOnDisappeared(this.view.getSemanticsOwner().getUnmergedRootSemanticsNode());
        notifyContentCaptureChanges();
        this.contentCaptureSession = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.handler.removeCallbacks(this.contentCaptureChangeChecker);
        this.contentCaptureSession = null;
    }

    public final void sendContentCaptureStructureChangeEvents(SemanticsNode semanticsNode, SemanticsNodeCopy semanticsNodeCopy) {
        List children$ui_release$default = SemanticsNode.getChildren$ui_release$default(semanticsNode, true, 4);
        int size = children$ui_release$default.size();
        for (int i = 0; i < size; i++) {
            SemanticsNode semanticsNode2 = (SemanticsNode) children$ui_release$default.get(i);
            if (getCurrentSemanticsNodes$ui_release().contains(semanticsNode2.id) && !semanticsNodeCopy.children.contains(semanticsNode2.id)) {
                updateBuffersOnAppeared(semanticsNode2);
            }
        }
        MutableIntObjectMap mutableIntObjectMap = this.previousSemanticsNodes;
        int[] iArr = mutableIntObjectMap.keys;
        long[] jArr = mutableIntObjectMap.metadata;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = iArr[(i2 << 3) + i4];
                            if (!getCurrentSemanticsNodes$ui_release().contains(i5)) {
                                MutableIntObjectMap mutableIntObjectMap2 = this.bufferedAppearedNodes;
                                if (mutableIntObjectMap2.containsKey(i5)) {
                                    mutableIntObjectMap2.remove(i5);
                                } else {
                                    this.bufferedDisappearedNodes.add(i5);
                                }
                            }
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
        for (int i6 = 0; i6 < size2; i6++) {
            SemanticsNode semanticsNode3 = (SemanticsNode) children$ui_release$default2.get(i6);
            if (getCurrentSemanticsNodes$ui_release().contains(semanticsNode3.id)) {
                int i7 = semanticsNode3.id;
                if (mutableIntObjectMap.contains(i7)) {
                    Object obj = mutableIntObjectMap.get(i7);
                    if (obj == null) {
                        TsUtil.throwIllegalStateExceptionForNullCheck("node not present in pruned tree before this change");
                        throw null;
                    }
                    sendContentCaptureStructureChangeEvents(semanticsNode3, (SemanticsNodeCopy) obj);
                } else {
                    continue;
                }
            }
        }
    }

    public final void sendSemanticsStructureChangeEvents(SemanticsNode semanticsNode, SemanticsNodeCopy semanticsNodeCopy) {
        MutableIntSet mutableIntSet = new MutableIntSet();
        List children$ui_release$default = SemanticsNode.getChildren$ui_release$default(semanticsNode, true, 4);
        int size = children$ui_release$default.size();
        int i = 0;
        while (true) {
            BufferedChannel bufferedChannel = this.boundsUpdateChannel;
            Unit unit = Unit.INSTANCE;
            ArraySet arraySet = this.subtreeChangedLayoutNodes;
            LayoutNode layoutNode = semanticsNode.layoutNode;
            if (i >= size) {
                MutableIntSet mutableIntSet2 = semanticsNodeCopy.children;
                int[] iArr = mutableIntSet2.elements;
                long[] jArr = mutableIntSet2.metadata;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j = jArr[i2];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8;
                            int i4 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((j & 255) < 128) {
                                    if (!mutableIntSet.contains(iArr[(i2 << 3) + i5])) {
                                        if (arraySet.add(layoutNode)) {
                                            bufferedChannel.mo743trySendJP2dKIU(unit);
                                            return;
                                        }
                                        return;
                                    }
                                    i3 = 8;
                                }
                                j >>= i3;
                            }
                            if (i4 != i3) {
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
                for (int i6 = 0; i6 < size2; i6++) {
                    SemanticsNode semanticsNode2 = (SemanticsNode) children$ui_release$default2.get(i6);
                    if (getCurrentSemanticsNodes$ui_release().contains(semanticsNode2.id)) {
                        Object obj = this.previousSemanticsNodes.get(semanticsNode2.id);
                        if (obj == null) {
                            TsUtil.throwIllegalStateExceptionForNullCheck("node not present in pruned tree before this change");
                            throw null;
                        }
                        sendSemanticsStructureChangeEvents(semanticsNode2, (SemanticsNodeCopy) obj);
                    }
                }
                return;
            }
            SemanticsNode semanticsNode3 = (SemanticsNode) children$ui_release$default.get(i);
            if (getCurrentSemanticsNodes$ui_release().contains(semanticsNode3.id)) {
                MutableIntSet mutableIntSet3 = semanticsNodeCopy.children;
                int i7 = semanticsNode3.id;
                if (!mutableIntSet3.contains(i7)) {
                    if (arraySet.add(layoutNode)) {
                        bufferedChannel.mo743trySendJP2dKIU(unit);
                        return;
                    }
                    return;
                }
                mutableIntSet.add(i7);
            }
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0092, code lost:
    
        if (r8 == null) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01f7, code lost:
    
        if (((r5 & ((~r5) << 6)) & (-9187201950435737472L)) == 0) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01f9, code lost:
    
        r15 = -1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v16, types: [androidx.compose.ui.platform.coreshims.ViewStructureCompat] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateBuffersOnAppeared(SemanticsNode semanticsNode) {
        Function1 function1;
        int i;
        NodeCoordinator findCoordinatorToGetBounds$ui_release;
        String m500toLegacyClassNameV4PA4sw;
        Function1 function12;
        if (isEnabled$ui_release()) {
            SemanticsConfiguration semanticsConfiguration = semanticsNode.unmergedConfig;
            SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.IsShowingTextSubstitution;
            LinkedHashMap linkedHashMap = semanticsConfiguration.props;
            Object obj = linkedHashMap.get(semanticsPropertyKey);
            if (obj == null) {
                obj = null;
            }
            Boolean bool = (Boolean) obj;
            int i2 = 1;
            if (this.translateStatus == 1 && Intrinsics.areEqual(bool, Boolean.TRUE)) {
                Object obj2 = linkedHashMap.get(SemanticsActions.ShowTextSubstitution);
                if (obj2 == null) {
                    obj2 = null;
                }
                AccessibilityAction accessibilityAction = (AccessibilityAction) obj2;
                if (accessibilityAction != null && (function12 = (Function1) accessibilityAction.action) != null) {
                }
            } else if (this.translateStatus == 2 && Intrinsics.areEqual(bool, Boolean.FALSE)) {
                Object obj3 = linkedHashMap.get(SemanticsActions.ShowTextSubstitution);
                if (obj3 == null) {
                    obj3 = null;
                }
                AccessibilityAction accessibilityAction2 = (AccessibilityAction) obj3;
                if (accessibilityAction2 != null && (function1 = (Function1) accessibilityAction2.action) != null) {
                }
            }
            ContentCaptureSessionCompat contentCaptureSessionCompat = this.contentCaptureSession;
            int i3 = semanticsNode.id;
            if (contentCaptureSessionCompat != null) {
                AutofillId autofillId = ViewCompatShims$Api26Impl.getAutofillId(this.view);
                SemanticsNode parent = semanticsNode.getParent();
                ContentCaptureSession contentCaptureSession = contentCaptureSessionCompat.mWrappedObj;
                if (parent != null) {
                    autofillId = ContentCaptureSessionCompat.Api29Impl.newAutofillId(contentCaptureSession, ViewCompatShims$Api26Impl.getAutofillId(contentCaptureSessionCompat.mView), parent.id);
                }
                ViewStructure newVirtualViewStructure = ContentCaptureSessionCompat.Api29Impl.newVirtualViewStructure(contentCaptureSession, autofillId, i3);
                ?? viewStructureCompat = new ViewStructureCompat(newVirtualViewStructure);
                SemanticsPropertyKey semanticsPropertyKey2 = SemanticsProperties.Password;
                SemanticsConfiguration semanticsConfiguration2 = semanticsNode.unmergedConfig;
                LinkedHashMap linkedHashMap2 = semanticsConfiguration2.props;
                if (!linkedHashMap2.containsKey(semanticsPropertyKey2)) {
                    Bundle extras = ViewStructureCompat.Api23Impl.getExtras(newVirtualViewStructure);
                    if (extras != null) {
                        extras.putLong("android.view.contentcapture.EventTimestamp", this.currentSemanticsNodesSnapshotTimestampMillis);
                    }
                    Object obj4 = linkedHashMap2.get(SemanticsProperties.TestTag);
                    if (obj4 == null) {
                        obj4 = null;
                    }
                    String str = (String) obj4;
                    if (str != null) {
                        newVirtualViewStructure.setId(i3, null, null, str);
                    }
                    Object obj5 = linkedHashMap2.get(SemanticsProperties.Text);
                    if (obj5 == null) {
                        obj5 = null;
                    }
                    List list = (List) obj5;
                    if (list != null) {
                        ViewStructureCompat.Api23Impl.setClassName(newVirtualViewStructure, "android.widget.TextView");
                        ViewStructureCompat.Api23Impl.setText(newVirtualViewStructure, WindowCompat.fastJoinToString$default("\n", list));
                    }
                    Object obj6 = linkedHashMap2.get(SemanticsProperties.EditableText);
                    if (obj6 == null) {
                        obj6 = null;
                    }
                    AnnotatedString annotatedString = (AnnotatedString) obj6;
                    if (annotatedString != null) {
                        ViewStructureCompat.Api23Impl.setClassName(newVirtualViewStructure, "android.widget.EditText");
                        ViewStructureCompat.Api23Impl.setText(newVirtualViewStructure, annotatedString);
                    }
                    Object obj7 = linkedHashMap2.get(SemanticsProperties.ContentDescription);
                    if (obj7 == null) {
                        obj7 = null;
                    }
                    List list2 = (List) obj7;
                    if (list2 != null) {
                        ViewStructureCompat.Api23Impl.setContentDescription(newVirtualViewStructure, WindowCompat.fastJoinToString$default("\n", list2));
                    }
                    Object obj8 = linkedHashMap2.get(SemanticsProperties.Role);
                    if (obj8 == null) {
                        obj8 = null;
                    }
                    Role role = (Role) obj8;
                    if (role != null && (m500toLegacyClassNameV4PA4sw = InvertMatrixKt.m500toLegacyClassNameV4PA4sw(role.value)) != null) {
                        ViewStructureCompat.Api23Impl.setClassName(newVirtualViewStructure, m500toLegacyClassNameV4PA4sw);
                    }
                    TextLayoutResult textLayoutResult = InvertMatrixKt.getTextLayoutResult(semanticsConfiguration2);
                    if (textLayoutResult != null) {
                        TextLayoutInput textLayoutInput = textLayoutResult.layoutInput;
                        float m590getValueimpl = TextUnit.m590getValueimpl(textLayoutInput.style.spanStyle.fontSize);
                        Density density = textLayoutInput.density;
                        ViewStructureCompat.Api23Impl.setTextStyle(newVirtualViewStructure, density.getFontScale() * density.getDensity() * m590getValueimpl, 0, 0, 0);
                    }
                    SemanticsNode parent2 = semanticsNode.getParent();
                    Rect rect = Rect.Zero;
                    if (parent2 != null && (findCoordinatorToGetBounds$ui_release = semanticsNode.findCoordinatorToGetBounds$ui_release()) != null) {
                        r4 = findCoordinatorToGetBounds$ui_release.getTail().isAttached ? findCoordinatorToGetBounds$ui_release : null;
                        if (r4 != null) {
                            rect = Snake.m483requireCoordinator64DMado(parent2.outerSemanticsNode, 8).localBoundingBoxOf(r4, true);
                        }
                    }
                    ViewStructureCompat.Api23Impl.setDimens(newVirtualViewStructure, (int) rect.left, (int) rect.top, 0, 0, (int) rect.getWidth(), (int) rect.getHeight());
                    r4 = viewStructureCompat;
                }
            }
            if (r4 != null) {
                MutableIntSet mutableIntSet = this.bufferedDisappearedNodes;
                if (mutableIntSet.contains(i3)) {
                    int hashCode = Integer.hashCode(i3) * (-862048943);
                    int i4 = hashCode ^ (hashCode << 16);
                    int i5 = i4 & 127;
                    int i6 = mutableIntSet._capacity;
                    int i7 = (i4 >>> 7) & i6;
                    int i8 = 0;
                    loop0: while (true) {
                        long[] jArr = mutableIntSet.metadata;
                        int i9 = i7 >> 3;
                        int i10 = (i7 & 7) << 3;
                        long j = (((-i10) >> 63) & (jArr[i9 + i2] << (64 - i10))) | (jArr[i9] >>> i10);
                        long j2 = (i5 * 72340172838076673L) ^ j;
                        long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L);
                        while (true) {
                            if (j3 == 0) {
                                break;
                            }
                            i = ((Long.numberOfTrailingZeros(j3) >> 3) + i7) & i6;
                            if (mutableIntSet.elements[i] == i3) {
                                break loop0;
                            } else {
                                j3 &= j3 - 1;
                            }
                        }
                        i8 += 8;
                        i7 = (i7 + i8) & i6;
                        i2 = 1;
                    }
                    if (i >= 0) {
                        mutableIntSet.removeElementAt(i);
                    }
                } else {
                    this.bufferedAppearedNodes.set(i3, r4);
                }
            }
            List children$ui_release$default = SemanticsNode.getChildren$ui_release$default(semanticsNode, true, 4);
            int size = children$ui_release$default.size();
            for (int i11 = 0; i11 < size; i11++) {
                updateBuffersOnAppeared((SemanticsNode) children$ui_release$default.get(i11));
            }
        }
    }

    public final void updateBuffersOnDisappeared(SemanticsNode semanticsNode) {
        if (isEnabled$ui_release()) {
            int i = semanticsNode.id;
            MutableIntObjectMap mutableIntObjectMap = this.bufferedAppearedNodes;
            if (mutableIntObjectMap.containsKey(i)) {
                mutableIntObjectMap.remove(i);
            } else {
                this.bufferedDisappearedNodes.add(i);
            }
            List children$ui_release$default = SemanticsNode.getChildren$ui_release$default(semanticsNode, true, 4);
            int size = children$ui_release$default.size();
            for (int i2 = 0; i2 < size; i2++) {
                updateBuffersOnDisappeared((SemanticsNode) children$ui_release$default.get(i2));
            }
        }
    }
}
