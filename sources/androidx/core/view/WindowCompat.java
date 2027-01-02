package androidx.core.view;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.Window;
import androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$ImageAndVideo;
import androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$ImageOnly;
import androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$VisualMediaType;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.DefaultFlingBehavior;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.LazyListScrollPosition;
import androidx.compose.foundation.lazy.grid.GridSlotCache;
import androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsState;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.grid.LazySemanticsKt$rememberLazyGridSemanticState$1$1;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.LazyLayoutKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScopeImpl;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode$updateCachedSemanticsValues$3$2;
import androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2$1;
import androidx.compose.material3.ScaffoldKt$Scaffold$1$1;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Recomposer$performRecompose$1$1;
import androidx.compose.runtime.SnapshotStateKt__DerivedStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotIdSetKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.node.NodeCoordinator$drawBlock$1;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.CollectionInfo;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.os.BuildCompat;
import androidx.core.view.WindowCompat;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.extractor.ts.TsUtil;
import androidx.media3.session.DefaultMediaNotificationProvider;
import coil.ImageLoader$Builder;
import coil.network.HttpException;
import com.google.android.gms.internal.auth.zzdh;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty0;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.LockFreeLinkedListNode$toString$1;
import okhttp3.internal.http.RealInterceptorChain;

/* loaded from: classes.dex */
public abstract class WindowCompat {
    public static ImageVector _adjust;
    public static ImageVector _bedtime;
    public static ImageVector _compress;
    public static ImageVector _cropSquare;
    public static ImageVector _delete;
    public static ImageVector _dragHandle;
    public static ImageVector _formatListNumbered;
    public static ImageVector _howToReg;
    public static ImageVector _keyboardArrowRight;
    public static ImageVector _lyrics;
    public static ImageVector _pauseCircle;
    public static ImageVector _remove;
    public static ImageVector _search;
    public static ImageVector _sell;
    public static ImageVector _splitscreen;
    public static ImageVector _tune;
    public static ImageVector _volumeOff;
    public static Boolean shouldIgnorePerformancePoints;
    public static volatile zzdh zza;

    public static final void LazyGrid(final Modifier modifier, final LazyGridState lazyGridState, final GridSlotCache gridSlotCache, final PaddingValues paddingValues, final boolean z, final DefaultFlingBehavior defaultFlingBehavior, final boolean z2, final Arrangement.Vertical vertical, final Arrangement.Horizontal horizontal, final Function1 function1, ComposerImpl composerImpl, final int i, final int i2) {
        int i3;
        int i4;
        Object obj;
        boolean z3;
        int i5;
        int i6;
        ComposerImpl composerImpl2;
        composerImpl.startRestartGroup(-649686062);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changed(lazyGridState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? composerImpl.changed(gridSlotCache) : composerImpl.changedInstance(gridSlotCache) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerImpl.changed(paddingValues) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerImpl.changed(z) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= composerImpl.changed(true) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= composerImpl.changed(defaultFlingBehavior) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= composerImpl.changed(z2) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= composerImpl.changed(vertical) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= composerImpl.changed(horizontal) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (composerImpl.changedInstance(function1) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i3 & 306783379) == 306783378 && (i4 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            composerImpl.startDefaults();
            int i7 = i & 1;
            Object obj2 = Composer$Companion.Empty;
            if (i7 != 0 && !composerImpl.getDefaultsInvalid()) {
                composerImpl.skipToGroupEnd();
            }
            composerImpl.endDefaults();
            int i8 = i3 >> 3;
            int i9 = i8 & 14;
            int i10 = i9 | ((i4 << 3) & 112);
            MutableState rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(function1, composerImpl);
            boolean z4 = (((i10 & 14) ^ 6) > 4 && composerImpl.changed(lazyGridState)) || (i10 & 6) == 4;
            Object rememberedValue = composerImpl.rememberedValue();
            if (z4 || rememberedValue == obj2) {
                NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$1;
                CoreTextFieldKt$CoreTextField$2$1.AnonymousClass1 anonymousClass1 = new CoreTextFieldKt$CoreTextField$2$1.AnonymousClass1(rememberUpdatedState, 2);
                ImageLoader$Builder imageLoader$Builder = SnapshotStateKt__DerivedStateKt.calculationBlockNestedLevel;
                rememberedValue = new LockFreeLinkedListNode$toString$1(0, 2, State.class, new DerivedSnapshotState(neverEqualPolicy, new Recomposer$performRecompose$1$1(new DerivedSnapshotState(neverEqualPolicy, anonymousClass1), 3, lazyGridState)), "value", "getValue()Ljava/lang/Object;");
                composerImpl.updateRememberedValue(rememberedValue);
            }
            final KProperty0 kProperty0 = (KProperty0) rememberedValue;
            int i11 = i3 >> 9;
            int i12 = i9 | (i11 & 112);
            boolean z5 = ((((i12 & 112) ^ 48) > 32 && composerImpl.changed(z)) || (i12 & 48) == 32) | ((((i12 & 14) ^ 6) > 4 && composerImpl.changed(lazyGridState)) || (i12 & 6) == 4);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (z5 || rememberedValue2 == obj2) {
                rememberedValue2 = new LazyLayoutSemanticState() { // from class: androidx.compose.foundation.lazy.grid.LazySemanticsKt$rememberLazyGridSemanticState$1$1
                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final CollectionInfo collectionInfo() {
                        return new CollectionInfo(-1, -1);
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final int getContentPadding() {
                        LazyGridState lazyGridState2 = LazyGridState.this;
                        return (-lazyGridState2.getLayoutInfo().viewportStartOffset) + lazyGridState2.getLayoutInfo().afterContentPadding;
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final float getMaxScrollOffset() {
                        LazyGridState lazyGridState2 = LazyGridState.this;
                        int intValue = lazyGridState2.scrollPosition.index$delegate.getIntValue();
                        int intValue2 = lazyGridState2.scrollPosition.scrollOffset$delegate.getIntValue();
                        return lazyGridState2.getCanScrollForward() ? (intValue * 500) + intValue2 + 100 : (intValue * 500) + intValue2;
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final float getScrollOffset() {
                        LazyGridState lazyGridState2 = LazyGridState.this;
                        return (lazyGridState2.scrollPosition.index$delegate.getIntValue() * 500) + lazyGridState2.scrollPosition.scrollOffset$delegate.getIntValue();
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final int getViewport() {
                        long IntSize;
                        LazyGridState lazyGridState2 = LazyGridState.this;
                        if (lazyGridState2.getLayoutInfo().orientation == Orientation.Vertical) {
                            MeasureResult measureResult = lazyGridState2.getLayoutInfo().$$delegate_0;
                            IntSize = IntSizeKt.IntSize(measureResult.getWidth(), measureResult.getHeight()) & 4294967295L;
                        } else {
                            MeasureResult measureResult2 = lazyGridState2.getLayoutInfo().$$delegate_0;
                            IntSize = IntSizeKt.IntSize(measureResult2.getWidth(), measureResult2.getHeight()) >> 32;
                        }
                        return (int) IntSize;
                    }

                    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                    public final Object scrollToItem(int i13, LazyLayoutSemanticsModifierNode$updateCachedSemanticsValues$3$2 lazyLayoutSemanticsModifierNode$updateCachedSemanticsValues$3$2) {
                        LoaderManagerImpl loaderManagerImpl = LazyGridState.Saver;
                        LazyGridState lazyGridState2 = LazyGridState.this;
                        lazyGridState2.getClass();
                        Object scroll = lazyGridState2.scroll(MutatePriority.Default, new LazyGridState$scrollToItem$2(lazyGridState2, i13, 0, null), lazyLayoutSemanticsModifierNode$updateCachedSemanticsValues$3$2);
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        Unit unit = Unit.INSTANCE;
                        if (scroll != coroutineSingletons) {
                            scroll = unit;
                        }
                        return scroll == coroutineSingletons ? scroll : unit;
                    }
                };
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            LazySemanticsKt$rememberLazyGridSemanticState$1$1 lazySemanticsKt$rememberLazyGridSemanticState$1$1 = (LazySemanticsKt$rememberLazyGridSemanticState$1$1) rememberedValue2;
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (rememberedValue3 == obj2) {
                rememberedValue3 = Transition$$ExternalSyntheticOutline0.m(AnchoredGroupPath.createCompositionCoroutineScope(composerImpl), composerImpl);
            }
            final ContextScope contextScope = ((CompositionScopedCoroutineScopeCanceller) rememberedValue3).coroutineScope;
            final GraphicsContext graphicsContext = (GraphicsContext) composerImpl.consume(CompositionLocalsKt.LocalGraphicsContext);
            int i13 = (i11 & 3670016) | (i3 & 524272) | (i8 & 29360128);
            boolean changed = ((((29360128 & i13) ^ 12582912) > 8388608 && composerImpl.changed(vertical)) || (i13 & 12582912) == 8388608) | ((((i13 & 896) ^ 384) > 256 && composerImpl.changed(gridSlotCache)) || (i13 & 384) == 256) | ((((i13 & 112) ^ 48) > 32 && composerImpl.changed(lazyGridState)) || (i13 & 48) == 32) | ((((i13 & 7168) ^ 3072) > 2048 && composerImpl.changed(paddingValues)) || (i13 & 3072) == 2048) | ((((57344 & i13) ^ 24576) > 16384 && composerImpl.changed(z)) || (i13 & 24576) == 16384) | ((((458752 & i13) ^ 196608) > 131072 && composerImpl.changed(true)) || (i13 & 196608) == 131072) | ((((i13 & 3670016) ^ 1572864) > 1048576 && composerImpl.changed(horizontal)) || (i13 & 1572864) == 1048576) | composerImpl.changed(graphicsContext);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (changed || rememberedValue4 == obj2) {
                obj = obj2;
                z3 = true;
                i5 = 512;
                i6 = i8;
                composerImpl2 = composerImpl;
                Object obj3 = new Function2(paddingValues, z, kProperty0, gridSlotCache, vertical, horizontal, contextScope, graphicsContext) { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1
                    public final /* synthetic */ PaddingValues $contentPadding;
                    public final /* synthetic */ ContextScope $coroutineScope;
                    public final /* synthetic */ GraphicsContext $graphicsContext;
                    public final /* synthetic */ KProperty0 $itemProviderLambda;
                    public final /* synthetic */ boolean $reverseLayout;
                    public final /* synthetic */ GridSlotCache $slots;
                    public final /* synthetic */ Arrangement.Vertical $verticalArrangement;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                        this.$coroutineScope = contextScope;
                        this.$graphicsContext = graphicsContext;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:118:0x03da  */
                    /* JADX WARN: Removed duplicated region for block: B:129:0x0427 A[EDGE_INSN: B:129:0x0427->B:130:0x0427 BREAK  A[LOOP:4: B:116:0x03d4->B:126:0x041c], SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:132:0x042f  */
                    /* JADX WARN: Removed duplicated region for block: B:135:0x043e  */
                    /* JADX WARN: Removed duplicated region for block: B:148:0x0487  */
                    /* JADX WARN: Removed duplicated region for block: B:154:0x04ce  */
                    /* JADX WARN: Removed duplicated region for block: B:161:0x04eb A[LOOP:6: B:160:0x04e9->B:161:0x04eb, LOOP_END] */
                    /* JADX WARN: Removed duplicated region for block: B:165:0x0505  */
                    /* JADX WARN: Removed duplicated region for block: B:206:0x065f  */
                    /* JADX WARN: Removed duplicated region for block: B:226:0x06e1  */
                    /* JADX WARN: Removed duplicated region for block: B:246:0x05c3  */
                    /* JADX WARN: Removed duplicated region for block: B:265:0x04d1  */
                    /* JADX WARN: Removed duplicated region for block: B:268:0x049c  */
                    /* JADX WARN: Removed duplicated region for block: B:279:0x0432  */
                    /* JADX WARN: Removed duplicated region for block: B:313:0x0722  */
                    /* JADX WARN: Removed duplicated region for block: B:35:0x01b2  */
                    @Override // kotlin.jvm.functions.Function2
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object invoke(Object obj4, Object obj5) {
                        LazyGridSlots lazyGridSlots;
                        int i14;
                        char c;
                        int lineIndexOfItem;
                        int intValue;
                        int i15;
                        SubcomposeMeasureScope subcomposeMeasureScope;
                        boolean z6;
                        int i16;
                        int i17;
                        Object obj6;
                        int i18;
                        int size;
                        int i19;
                        RealInterceptorChain realInterceptorChain;
                        List list;
                        int size2;
                        int i20;
                        List list2;
                        int i21;
                        int i22;
                        int i23;
                        LazyGridMeasuredLine lazyGridMeasuredLine;
                        int m565getMaxWidthimpl;
                        int i24;
                        int m717constrainHeightK40F9xA;
                        boolean z7;
                        int size3;
                        int i25;
                        ArrayList arrayList;
                        int i26;
                        long j;
                        long m120getMinSizeToFitDisappearingItemsYbymL2g;
                        LazyGridState lazyGridState2;
                        int size4;
                        int i27;
                        ArrayList arrayList2;
                        LazyGridMeasureResult lazyGridMeasureResult;
                        IntProgression indices;
                        int[] iArr;
                        int i28;
                        int i29;
                        int i30;
                        int i31;
                        RealInterceptorChain realInterceptorChain2;
                        int i32;
                        LazyLayoutMeasureScopeImpl lazyLayoutMeasureScopeImpl = (LazyLayoutMeasureScopeImpl) obj4;
                        long j2 = ((Constraints) obj5).value;
                        LazyGridState lazyGridState3 = LazyGridState.this;
                        lazyGridState3.measurementScopeInvalidator.getValue();
                        Orientation orientation = Orientation.Vertical;
                        ImageKt.m36checkScrollableContainerConstraintsK40F9xA(j2, orientation);
                        LayoutDirection layoutDirection = lazyLayoutMeasureScopeImpl.subcomposeMeasureScope.getLayoutDirection();
                        PaddingValues paddingValues2 = this.$contentPadding;
                        int mo53roundToPx0680j_4 = lazyLayoutMeasureScopeImpl.subcomposeMeasureScope.mo53roundToPx0680j_4(paddingValues2.mo83calculateLeftPaddingu2uoSUM(layoutDirection));
                        int mo53roundToPx0680j_42 = lazyLayoutMeasureScopeImpl.subcomposeMeasureScope.mo53roundToPx0680j_4(paddingValues2.mo84calculateRightPaddingu2uoSUM(lazyLayoutMeasureScopeImpl.subcomposeMeasureScope.getLayoutDirection()));
                        int mo53roundToPx0680j_43 = lazyLayoutMeasureScopeImpl.subcomposeMeasureScope.mo53roundToPx0680j_4(paddingValues2.mo85calculateTopPaddingD9Ej5fM());
                        float mo82calculateBottomPaddingD9Ej5fM = paddingValues2.mo82calculateBottomPaddingD9Ej5fM();
                        SubcomposeMeasureScope subcomposeMeasureScope2 = lazyLayoutMeasureScopeImpl.subcomposeMeasureScope;
                        int mo53roundToPx0680j_44 = subcomposeMeasureScope2.mo53roundToPx0680j_4(mo82calculateBottomPaddingD9Ej5fM);
                        int i33 = mo53roundToPx0680j_43 + mo53roundToPx0680j_44;
                        int i34 = mo53roundToPx0680j_4 + mo53roundToPx0680j_42;
                        boolean z8 = this.$reverseLayout;
                        int i35 = !z8 ? mo53roundToPx0680j_43 : z8 ? mo53roundToPx0680j_44 : mo53roundToPx0680j_42;
                        int i36 = i33 - i35;
                        long m722offsetNN6EwU = MathKt.m722offsetNN6EwU(-i34, -i33, j2);
                        LazyGridItemProviderImpl lazyGridItemProviderImpl = (LazyGridItemProviderImpl) this.$itemProviderLambda.invoke();
                        RealInterceptorChain realInterceptorChain3 = lazyGridItemProviderImpl.intervalContent.spanLayoutProvider;
                        GridSlotCache gridSlotCache2 = this.$slots;
                        int i37 = i35;
                        if (gridSlotCache2.cachedSizes != null && Constraints.m559equalsimpl0(gridSlotCache2.cachedConstraints, j2) && gridSlotCache2.cachedDensity == subcomposeMeasureScope2.getDensity()) {
                            LazyGridSlots lazyGridSlots2 = gridSlotCache2.cachedSizes;
                            Intrinsics.checkNotNull(lazyGridSlots2);
                            lazyGridSlots = lazyGridSlots2;
                        } else {
                            gridSlotCache2.cachedConstraints = j2;
                            gridSlotCache2.cachedDensity = subcomposeMeasureScope2.getDensity();
                            LazyGridSlots lazyGridSlots3 = (LazyGridSlots) gridSlotCache2.calculation.invoke(lazyLayoutMeasureScopeImpl, new Constraints(j2));
                            gridSlotCache2.cachedSizes = lazyGridSlots3;
                            lazyGridSlots = lazyGridSlots3;
                        }
                        int length = lazyGridSlots.sizes.length;
                        if (length != realInterceptorChain3.calls) {
                            realInterceptorChain3.calls = length;
                            ArrayList arrayList3 = realInterceptorChain3.interceptors;
                            arrayList3.clear();
                            i14 = i34;
                            arrayList3.add(new LazyGridSpanLayoutProvider$Bucket(0, 0));
                            realInterceptorChain3.index = 0;
                            realInterceptorChain3.connectTimeoutMillis = 0;
                            realInterceptorChain3.readTimeoutMillis = 0;
                            c = 65535;
                            realInterceptorChain3.writeTimeoutMillis = -1;
                            ((ArrayList) realInterceptorChain3.exchange).clear();
                        } else {
                            i14 = i34;
                            c = 65535;
                        }
                        Arrangement.Vertical vertical2 = this.$verticalArrangement;
                        if (vertical2 == null) {
                            throw new IllegalArgumentException("null verticalArrangement when isVertical == true");
                        }
                        int mo53roundToPx0680j_45 = subcomposeMeasureScope2.mo53roundToPx0680j_4(vertical2.mo71getSpacingD9Ej5fM());
                        int i38 = lazyGridItemProviderImpl.intervalContent.getIntervals$1().limit;
                        int m564getMaxHeightimpl = Constraints.m564getMaxHeightimpl(j2) - i33;
                        long IntOffset = (!z8 || m564getMaxHeightimpl > 0) ? TsUtil.IntOffset(mo53roundToPx0680j_4, mo53roundToPx0680j_43) : TsUtil.IntOffset(mo53roundToPx0680j_4, mo53roundToPx0680j_43 + m564getMaxHeightimpl);
                        boolean z9 = this.$reverseLayout;
                        LazyGridState lazyGridState4 = LazyGridState.this;
                        int i39 = i14;
                        SubcomposeMeasureScope subcomposeMeasureScope3 = subcomposeMeasureScope2;
                        LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1 lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1 = new LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1(lazyGridItemProviderImpl, lazyLayoutMeasureScopeImpl, mo53roundToPx0680j_45, lazyGridState4, z9, i37, i36, IntOffset);
                        DefaultMediaNotificationProvider defaultMediaNotificationProvider = new DefaultMediaNotificationProvider(lazyGridSlots, i38, mo53roundToPx0680j_45, lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1, realInterceptorChain3);
                        ScaffoldKt$Scaffold$1$1 scaffoldKt$Scaffold$1$1 = new ScaffoldKt$Scaffold$1$1(realInterceptorChain3, 17, defaultMediaNotificationProvider);
                        Snapshot currentThreadSnapshot = SnapshotIdSetKt.getCurrentThreadSnapshot();
                        Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
                        Snapshot makeCurrentNonObservable = SnapshotIdSetKt.makeCurrentNonObservable(currentThreadSnapshot);
                        try {
                            LazyListScrollPosition lazyListScrollPosition = lazyGridState4.scrollPosition;
                            int intValue2 = lazyListScrollPosition.index$delegate.getIntValue();
                            int findIndexByKey = LazyLayoutKt.findIndexByKey(intValue2, lazyGridItemProviderImpl, lazyListScrollPosition.lastKnownFirstItemKey);
                            if (intValue2 != findIndexByKey) {
                                lazyListScrollPosition.index$delegate.setIntValue(findIndexByKey);
                                lazyListScrollPosition.nearestRangeState.update(intValue2);
                            }
                            if (findIndexByKey >= i38 && i38 > 0) {
                                lineIndexOfItem = realInterceptorChain3.getLineIndexOfItem(i38 - 1);
                                intValue = 0;
                                SnapshotIdSetKt.restoreNonObservable(currentThreadSnapshot, makeCurrentNonObservable, readObserver);
                                List calculateLazyLayoutPinnedIndices = LazyLayoutKt.calculateLazyLayoutPinnedIndices(lazyGridItemProviderImpl, lazyGridState3.pinnedItems, lazyGridState3.beyondBoundsInfo);
                                float f = lazyGridState3.scrollToBeConsumed;
                                if (i37 >= 0) {
                                    throw new IllegalArgumentException("negative beforeContentPadding");
                                }
                                if (i36 < 0) {
                                    throw new IllegalArgumentException("negative afterContentPadding");
                                }
                                List list3 = EmptyList.INSTANCE;
                                EmptyMap emptyMap = EmptyMap.INSTANCE;
                                List list4 = calculateLazyLayoutPinnedIndices;
                                ContextScope contextScope2 = this.$coroutineScope;
                                DefaultMediaNotificationProvider defaultMediaNotificationProvider2 = defaultMediaNotificationProvider;
                                LazyLayoutItemAnimator lazyLayoutItemAnimator = lazyGridState3.itemAnimator;
                                GraphicsContext graphicsContext2 = this.$graphicsContext;
                                int i40 = lineIndexOfItem;
                                if (i38 <= 0) {
                                    int m567getMinWidthimpl = Constraints.m567getMinWidthimpl(m722offsetNN6EwU);
                                    int m566getMinHeightimpl = Constraints.m566getMinHeightimpl(m722offsetNN6EwU);
                                    lazyLayoutItemAnimator.onMeasured(0, m567getMinWidthimpl, m566getMinHeightimpl, new ArrayList(), lazyGridItemProviderImpl.keyIndexMap, lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1, true, false, length, false, 0, 0, contextScope2, graphicsContext2);
                                    long m120getMinSizeToFitDisappearingItemsYbymL2g2 = lazyLayoutItemAnimator.m120getMinSizeToFitDisappearingItemsYbymL2g();
                                    if (!IntSize.m582equalsimpl0(m120getMinSizeToFitDisappearingItemsYbymL2g2, 0L)) {
                                        int m718constrainWidthK40F9xA = MathKt.m718constrainWidthK40F9xA(m722offsetNN6EwU, (int) (m120getMinSizeToFitDisappearingItemsYbymL2g2 >> 32));
                                        m566getMinHeightimpl = MathKt.m717constrainHeightK40F9xA(m722offsetNN6EwU, (int) (m120getMinSizeToFitDisappearingItemsYbymL2g2 & 4294967295L));
                                        m567getMinWidthimpl = m718constrainWidthK40F9xA;
                                    }
                                    lazyGridMeasureResult = new LazyGridMeasureResult(null, 0, false, 0.0f, subcomposeMeasureScope3.layout$1(MathKt.m718constrainWidthK40F9xA(j2, m567getMinWidthimpl + i39), MathKt.m717constrainHeightK40F9xA(j2, m566getMinHeightimpl + i33), emptyMap, LazyGridState$Companion$Saver$2.INSTANCE$1), false, length, scaffoldKt$Scaffold$1$1, list3, -i37, m564getMaxHeightimpl + i36, 0, orientation, i36, mo53roundToPx0680j_45);
                                    lazyGridState2 = lazyGridState3;
                                } else {
                                    Orientation orientation2 = orientation;
                                    int round = Math.round(f);
                                    int i41 = intValue - round;
                                    if (i40 == 0 && i41 < 0) {
                                        round += i41;
                                        i41 = 0;
                                    }
                                    ArrayDeque arrayDeque = new ArrayDeque();
                                    int i42 = -i37;
                                    int i43 = i42 + (mo53roundToPx0680j_45 < 0 ? mo53roundToPx0680j_45 : 0);
                                    int i44 = i41 + i43;
                                    while (i44 < 0 && i40 > 0) {
                                        Orientation orientation3 = orientation2;
                                        int i45 = i40 - 1;
                                        ScaffoldKt$Scaffold$1$1 scaffoldKt$Scaffold$1$12 = scaffoldKt$Scaffold$1$1;
                                        int i46 = i42;
                                        DefaultMediaNotificationProvider defaultMediaNotificationProvider3 = defaultMediaNotificationProvider2;
                                        LazyGridMeasuredLine andMeasure = defaultMediaNotificationProvider3.getAndMeasure(i45);
                                        arrayDeque.add(0, andMeasure);
                                        i44 += andMeasure.mainAxisSizeWithSpacings;
                                        orientation2 = orientation3;
                                        i40 = i45;
                                        scaffoldKt$Scaffold$1$1 = scaffoldKt$Scaffold$1$12;
                                        defaultMediaNotificationProvider2 = defaultMediaNotificationProvider3;
                                        i42 = i46;
                                    }
                                    ScaffoldKt$Scaffold$1$1 scaffoldKt$Scaffold$1$13 = scaffoldKt$Scaffold$1$1;
                                    int i47 = i42;
                                    Orientation orientation4 = orientation2;
                                    DefaultMediaNotificationProvider defaultMediaNotificationProvider4 = defaultMediaNotificationProvider2;
                                    int i48 = 0;
                                    if (i44 < i43) {
                                        round += i44;
                                        i44 = i43;
                                    }
                                    int i49 = i44 - i43;
                                    int i50 = m564getMaxHeightimpl + i36;
                                    if (i50 < 0) {
                                        i15 = i50;
                                    } else {
                                        i48 = i50;
                                        i15 = i48;
                                    }
                                    int i51 = -i49;
                                    int i52 = i49;
                                    int i53 = i40;
                                    int i54 = 0;
                                    boolean z10 = false;
                                    while (i54 < arrayDeque.size) {
                                        if (i51 >= i48) {
                                            arrayDeque.removeAt(i54);
                                            z10 = true;
                                        } else {
                                            i53++;
                                            i51 += ((LazyGridMeasuredLine) arrayDeque.get(i54)).mainAxisSizeWithSpacings;
                                            i54++;
                                        }
                                    }
                                    boolean z11 = z10;
                                    int i55 = i53;
                                    while (i55 < i38 && (i51 < i48 || i51 <= 0 || arrayDeque.isEmpty())) {
                                        int i56 = i48;
                                        LazyGridMeasuredLine andMeasure2 = defaultMediaNotificationProvider4.getAndMeasure(i55);
                                        z6 = z11;
                                        LazyGridMeasuredItem[] lazyGridMeasuredItemArr = andMeasure2.items;
                                        subcomposeMeasureScope = subcomposeMeasureScope3;
                                        if (lazyGridMeasuredItemArr.length == 0) {
                                            break;
                                        }
                                        int i57 = andMeasure2.mainAxisSizeWithSpacings;
                                        int i58 = i51 + i57;
                                        if (i58 <= i43) {
                                            if (lazyGridMeasuredItemArr.length == 0) {
                                                throw new NoSuchElementException("Array is empty.");
                                            }
                                            if (lazyGridMeasuredItemArr[lazyGridMeasuredItemArr.length - 1].index != i38 - 1) {
                                                i52 -= i57;
                                                i40 = i55 + 1;
                                                z11 = true;
                                                i55++;
                                                i48 = i56;
                                                i51 = i58;
                                                subcomposeMeasureScope3 = subcomposeMeasureScope;
                                            }
                                        }
                                        arrayDeque.addLast(andMeasure2);
                                        z11 = z6;
                                        i55++;
                                        i48 = i56;
                                        i51 = i58;
                                        subcomposeMeasureScope3 = subcomposeMeasureScope;
                                    }
                                    z6 = z11;
                                    subcomposeMeasureScope = subcomposeMeasureScope3;
                                    if (i51 < m564getMaxHeightimpl) {
                                        int i59 = m564getMaxHeightimpl - i51;
                                        i51 += i59;
                                        i16 = i52 - i59;
                                        while (i16 < i37 && i40 > 0) {
                                            int i60 = i40 - 1;
                                            LazyGridMeasuredLine andMeasure3 = defaultMediaNotificationProvider4.getAndMeasure(i60);
                                            arrayDeque.add(0, andMeasure3);
                                            i16 += andMeasure3.mainAxisSizeWithSpacings;
                                            i40 = i60;
                                        }
                                        round += i59;
                                        if (i16 < 0) {
                                            round += i16;
                                            i51 += i16;
                                            i16 = 0;
                                        }
                                    } else {
                                        i16 = i52;
                                    }
                                    if (Integer.signum(Math.round(f)) == Integer.signum(round) && Math.abs(Math.round(f)) >= Math.abs(round)) {
                                        f = round;
                                    }
                                    if (i16 < 0) {
                                        throw new IllegalArgumentException("negative initial offset");
                                    }
                                    int i61 = -i16;
                                    LazyGridMeasuredLine lazyGridMeasuredLine2 = (LazyGridMeasuredLine) arrayDeque.first();
                                    LazyGridMeasuredItem[] lazyGridMeasuredItemArr2 = lazyGridMeasuredLine2.items;
                                    LazyGridMeasuredItem lazyGridMeasuredItem = lazyGridMeasuredItemArr2.length == 0 ? null : lazyGridMeasuredItemArr2[0];
                                    int i62 = lazyGridMeasuredItem != null ? lazyGridMeasuredItem.index : 0;
                                    if (arrayDeque.isEmpty()) {
                                        i17 = i16;
                                        obj6 = null;
                                    } else {
                                        i17 = i16;
                                        obj6 = arrayDeque.elementData[arrayDeque.positiveMod(CollectionsKt__CollectionsKt.getLastIndex(arrayDeque) + arrayDeque.head)];
                                    }
                                    LazyGridMeasuredLine lazyGridMeasuredLine3 = (LazyGridMeasuredLine) obj6;
                                    if (lazyGridMeasuredLine3 != null) {
                                        LazyGridMeasuredItem[] lazyGridMeasuredItemArr3 = lazyGridMeasuredLine3.items;
                                        LazyGridMeasuredItem lazyGridMeasuredItem2 = lazyGridMeasuredItemArr3.length == 0 ? null : lazyGridMeasuredItemArr3[lazyGridMeasuredItemArr3.length - 1];
                                        if (lazyGridMeasuredItem2 != null) {
                                            i18 = lazyGridMeasuredItem2.index;
                                            size = list4.size();
                                            i19 = 0;
                                            List list5 = null;
                                            while (true) {
                                                realInterceptorChain = (RealInterceptorChain) defaultMediaNotificationProvider4.notificationManager;
                                                if (i19 < size) {
                                                    break;
                                                }
                                                int i63 = size;
                                                List list6 = list4;
                                                ContextScope contextScope3 = contextScope2;
                                                int intValue3 = ((Number) list6.get(i19)).intValue();
                                                if (intValue3 < 0 || intValue3 >= i62) {
                                                    i32 = i62;
                                                } else {
                                                    i32 = i62;
                                                    int i64 = realInterceptorChain.calls;
                                                    int spanOf = realInterceptorChain.spanOf(intValue3);
                                                    LazyGridMeasuredItem m116getAndMeasurem8Kt_7k = lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1.m116getAndMeasurem8Kt_7k(intValue3, defaultMediaNotificationProvider4.m636childConstraintsJhjzzOo$foundation_release(0, spanOf), 0, spanOf, lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1.defaultMainAxisSpacing);
                                                    if (list5 == null) {
                                                        list5 = new ArrayList();
                                                    }
                                                    List list7 = list5;
                                                    list7.add(m116getAndMeasurem8Kt_7k);
                                                    list5 = list7;
                                                }
                                                i19++;
                                                list4 = list6;
                                                size = i63;
                                                contextScope2 = contextScope3;
                                                i62 = i32;
                                            }
                                            List list8 = list4;
                                            ContextScope contextScope4 = contextScope2;
                                            int i65 = i62;
                                            list = list5 != null ? list3 : list5;
                                            size2 = list8.size();
                                            i20 = 0;
                                            list2 = null;
                                            while (i20 < size2) {
                                                int i66 = size2;
                                                int intValue4 = ((Number) list8.get(i20)).intValue();
                                                List list9 = list8;
                                                if (i18 + 1 > intValue4 || intValue4 >= i38) {
                                                    realInterceptorChain2 = realInterceptorChain;
                                                } else {
                                                    int i67 = realInterceptorChain.calls;
                                                    int spanOf2 = realInterceptorChain.spanOf(intValue4);
                                                    realInterceptorChain2 = realInterceptorChain;
                                                    LazyGridMeasuredItem m116getAndMeasurem8Kt_7k2 = lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1.m116getAndMeasurem8Kt_7k(intValue4, defaultMediaNotificationProvider4.m636childConstraintsJhjzzOo$foundation_release(0, spanOf2), 0, spanOf2, lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1.defaultMainAxisSpacing);
                                                    if (list2 == null) {
                                                        list2 = new ArrayList();
                                                    }
                                                    list2.add(m116getAndMeasurem8Kt_7k2);
                                                }
                                                i20++;
                                                size2 = i66;
                                                list8 = list9;
                                                realInterceptorChain = realInterceptorChain2;
                                            }
                                            if (list2 == null) {
                                                list2 = list3;
                                            }
                                            if (i37 <= 0 || mo53roundToPx0680j_45 < 0) {
                                                i21 = arrayDeque.size;
                                                i22 = i17;
                                                LazyGridMeasuredLine lazyGridMeasuredLine4 = lazyGridMeasuredLine2;
                                                i23 = 0;
                                                while (i23 < i21) {
                                                    int i68 = ((LazyGridMeasuredLine) arrayDeque.get(i23)).mainAxisSizeWithSpacings;
                                                    if (i22 == 0 || i68 > i22 || i23 == CollectionsKt__CollectionsKt.getLastIndex(arrayDeque)) {
                                                        break;
                                                    }
                                                    i22 -= i68;
                                                    i23++;
                                                    lazyGridMeasuredLine4 = (LazyGridMeasuredLine) arrayDeque.get(i23);
                                                }
                                                lazyGridMeasuredLine = lazyGridMeasuredLine4;
                                            } else {
                                                i22 = i17;
                                                lazyGridMeasuredLine = lazyGridMeasuredLine2;
                                            }
                                            m565getMaxWidthimpl = Constraints.m565getMaxWidthimpl(m722offsetNN6EwU);
                                            i24 = i18;
                                            int i69 = i38;
                                            m717constrainHeightK40F9xA = MathKt.m717constrainHeightK40F9xA(m722offsetNN6EwU, i51);
                                            z7 = i51 >= Math.min(m717constrainHeightK40F9xA, m564getMaxHeightimpl);
                                            if (!z7 && i61 != 0) {
                                                throw new IllegalStateException("non-zero firstLineScrollOffset");
                                            }
                                            int i70 = 0;
                                            i25 = 0;
                                            for (size3 = arrayDeque.getSize(); i25 < size3; size3 = size3) {
                                                i70 += ((LazyGridMeasuredLine) arrayDeque.get(i25)).items.length;
                                                i25++;
                                            }
                                            arrayList = new ArrayList(i70);
                                            if (z7) {
                                                i26 = i69;
                                                j = m722offsetNN6EwU;
                                                int size5 = list.size() - 1;
                                                if (size5 >= 0) {
                                                    int i71 = i61;
                                                    while (true) {
                                                        int i72 = size5 - 1;
                                                        LazyGridMeasuredItem lazyGridMeasuredItem3 = (LazyGridMeasuredItem) list.get(size5);
                                                        i71 -= lazyGridMeasuredItem3.mainAxisSizeWithSpacings;
                                                        lazyGridMeasuredItem3.position(i71, 0, m565getMaxWidthimpl, m717constrainHeightK40F9xA);
                                                        arrayList.add(lazyGridMeasuredItem3);
                                                        if (i72 < 0) {
                                                            break;
                                                        }
                                                        size5 = i72;
                                                    }
                                                }
                                                int size6 = arrayDeque.getSize();
                                                int i73 = i61;
                                                int i74 = 0;
                                                while (i74 < size6) {
                                                    LazyGridMeasuredLine lazyGridMeasuredLine5 = (LazyGridMeasuredLine) arrayDeque.get(i74);
                                                    LazyGridMeasuredItem[] position = lazyGridMeasuredLine5.position(i73, m565getMaxWidthimpl, m717constrainHeightK40F9xA);
                                                    int length2 = position.length;
                                                    int i75 = size6;
                                                    int i76 = 0;
                                                    while (i76 < length2) {
                                                        arrayList.add(position[i76]);
                                                        i76++;
                                                        arrayDeque = arrayDeque;
                                                    }
                                                    i73 += lazyGridMeasuredLine5.mainAxisSizeWithSpacings;
                                                    i74++;
                                                    size6 = i75;
                                                }
                                                int size7 = list2.size();
                                                for (int i77 = 0; i77 < size7; i77++) {
                                                    LazyGridMeasuredItem lazyGridMeasuredItem4 = (LazyGridMeasuredItem) list2.get(i77);
                                                    lazyGridMeasuredItem4.position(i73, 0, m565getMaxWidthimpl, m717constrainHeightK40F9xA);
                                                    arrayList.add(lazyGridMeasuredItem4);
                                                    i73 += lazyGridMeasuredItem4.mainAxisSizeWithSpacings;
                                                }
                                            } else {
                                                if (!list.isEmpty() || !list2.isEmpty()) {
                                                    throw new IllegalArgumentException("no items");
                                                }
                                                int size8 = arrayDeque.getSize();
                                                int[] iArr2 = new int[size8];
                                                int i78 = 0;
                                                while (i78 < size8) {
                                                    if (z8) {
                                                        i30 = i69;
                                                        i31 = (size8 - i78) - 1;
                                                    } else {
                                                        i30 = i69;
                                                        i31 = i78;
                                                    }
                                                    iArr2[i78] = ((LazyGridMeasuredLine) arrayDeque.get(i31)).mainAxisSize;
                                                    i78++;
                                                    i69 = i30;
                                                }
                                                i26 = i69;
                                                int[] iArr3 = new int[size8];
                                                for (int i79 = 0; i79 < size8; i79++) {
                                                    iArr3[i79] = 0;
                                                }
                                                if (vertical2 == null) {
                                                    throw new IllegalArgumentException("null verticalArrangement");
                                                }
                                                j = m722offsetNN6EwU;
                                                vertical2.arrange(lazyLayoutMeasureScopeImpl, m717constrainHeightK40F9xA, iArr2, iArr3);
                                                if (z8) {
                                                    IntRange indices2 = ArraysKt.getIndices(iArr3);
                                                    indices = new IntProgression(indices2.last, indices2.first, -indices2.step);
                                                } else {
                                                    indices = ArraysKt.getIndices(iArr3);
                                                }
                                                int i80 = indices.first;
                                                int i81 = indices.last;
                                                int i82 = indices.step;
                                                if ((i82 > 0 && i80 <= i81) || (i82 < 0 && i81 <= i80)) {
                                                    while (true) {
                                                        int i83 = iArr3[i80];
                                                        if (z8) {
                                                            iArr = iArr3;
                                                            i28 = (size8 - i80) - 1;
                                                        } else {
                                                            iArr = iArr3;
                                                            i28 = i80;
                                                        }
                                                        LazyGridMeasuredLine lazyGridMeasuredLine6 = (LazyGridMeasuredLine) arrayDeque.get(i28);
                                                        if (z8) {
                                                            i29 = size8;
                                                            i83 = (m717constrainHeightK40F9xA - i83) - lazyGridMeasuredLine6.mainAxisSize;
                                                        } else {
                                                            i29 = size8;
                                                        }
                                                        LazyGridMeasuredItem[] position2 = lazyGridMeasuredLine6.position(i83, m565getMaxWidthimpl, m717constrainHeightK40F9xA);
                                                        int i84 = 0;
                                                        for (int length3 = position2.length; i84 < length3; length3 = length3) {
                                                            arrayList.add(position2[i84]);
                                                            i84++;
                                                        }
                                                        if (i80 == i81) {
                                                            break;
                                                        }
                                                        i80 += i82;
                                                        size8 = i29;
                                                        iArr3 = iArr;
                                                    }
                                                }
                                            }
                                            lazyLayoutItemAnimator.onMeasured((int) f, m565getMaxWidthimpl, m717constrainHeightK40F9xA, arrayList, lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1.itemProvider.keyIndexMap, lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1, true, false, length, false, i22, i51, contextScope4, graphicsContext2);
                                            m120getMinSizeToFitDisappearingItemsYbymL2g = lazyLayoutItemAnimator.m120getMinSizeToFitDisappearingItemsYbymL2g();
                                            if (!IntSize.m582equalsimpl0(m120getMinSizeToFitDisappearingItemsYbymL2g, 0L)) {
                                                long j3 = j;
                                                m565getMaxWidthimpl = MathKt.m718constrainWidthK40F9xA(j3, Math.max(m565getMaxWidthimpl, (int) (m120getMinSizeToFitDisappearingItemsYbymL2g >> 32)));
                                                int m717constrainHeightK40F9xA2 = MathKt.m717constrainHeightK40F9xA(j3, Math.max(m717constrainHeightK40F9xA, (int) (m120getMinSizeToFitDisappearingItemsYbymL2g & 4294967295L)));
                                                if (m717constrainHeightK40F9xA2 != m717constrainHeightK40F9xA) {
                                                    int size9 = arrayList.size();
                                                    for (int i85 = 0; i85 < size9; i85++) {
                                                        LazyGridMeasuredItem lazyGridMeasuredItem5 = (LazyGridMeasuredItem) arrayList.get(i85);
                                                        lazyGridMeasuredItem5.mainAxisLayoutSize = m717constrainHeightK40F9xA2;
                                                        lazyGridMeasuredItem5.maxMainAxisOffset = lazyGridMeasuredItem5.afterContentPadding + m717constrainHeightK40F9xA2;
                                                    }
                                                }
                                                m717constrainHeightK40F9xA = m717constrainHeightK40F9xA2;
                                            }
                                            boolean z12 = i24 == i26 + (-1) || i51 > m564getMaxHeightimpl;
                                            lazyGridState2 = lazyGridState3;
                                            MeasureResult layout$1 = subcomposeMeasureScope.layout$1(MathKt.m718constrainWidthK40F9xA(j2, m565getMaxWidthimpl + i39), MathKt.m717constrainHeightK40F9xA(j2, m717constrainHeightK40F9xA + i33), emptyMap, new ScaffoldKt$Scaffold$1$1(arrayList, 18, lazyGridState2.placementScopeInvalidator));
                                            if (list.isEmpty() || !list2.isEmpty()) {
                                                ArrayList arrayList4 = new ArrayList(arrayList.size());
                                                size4 = arrayList.size();
                                                i27 = 0;
                                                while (i27 < size4) {
                                                    Object obj7 = arrayList.get(i27);
                                                    int i86 = ((LazyGridMeasuredItem) obj7).index;
                                                    int i87 = i65;
                                                    if (i87 <= i86 && i86 <= i24) {
                                                        arrayList4.add(obj7);
                                                    }
                                                    i27++;
                                                    i65 = i87;
                                                }
                                                arrayList2 = arrayList4;
                                            } else {
                                                arrayList2 = arrayList;
                                            }
                                            lazyGridMeasureResult = new LazyGridMeasureResult(lazyGridMeasuredLine, i22, z12, f, layout$1, z6, length, scaffoldKt$Scaffold$1$13, arrayList2, i47, i15, i26, orientation4, i36, mo53roundToPx0680j_45);
                                        }
                                    }
                                    i18 = 0;
                                    size = list4.size();
                                    i19 = 0;
                                    List list52 = null;
                                    while (true) {
                                        realInterceptorChain = (RealInterceptorChain) defaultMediaNotificationProvider4.notificationManager;
                                        if (i19 < size) {
                                        }
                                        i19++;
                                        list4 = list6;
                                        size = i63;
                                        contextScope2 = contextScope3;
                                        i62 = i32;
                                    }
                                    List list82 = list4;
                                    ContextScope contextScope42 = contextScope2;
                                    int i652 = i62;
                                    if (list52 != null) {
                                    }
                                    size2 = list82.size();
                                    i20 = 0;
                                    list2 = null;
                                    while (i20 < size2) {
                                    }
                                    if (list2 == null) {
                                    }
                                    if (i37 <= 0) {
                                    }
                                    i21 = arrayDeque.size;
                                    i22 = i17;
                                    LazyGridMeasuredLine lazyGridMeasuredLine42 = lazyGridMeasuredLine2;
                                    i23 = 0;
                                    while (i23 < i21) {
                                    }
                                    lazyGridMeasuredLine = lazyGridMeasuredLine42;
                                    m565getMaxWidthimpl = Constraints.m565getMaxWidthimpl(m722offsetNN6EwU);
                                    i24 = i18;
                                    int i692 = i38;
                                    m717constrainHeightK40F9xA = MathKt.m717constrainHeightK40F9xA(m722offsetNN6EwU, i51);
                                    if (i51 >= Math.min(m717constrainHeightK40F9xA, m564getMaxHeightimpl)) {
                                    }
                                    if (!z7) {
                                    }
                                    int i702 = 0;
                                    i25 = 0;
                                    while (i25 < size3) {
                                    }
                                    arrayList = new ArrayList(i702);
                                    if (z7) {
                                    }
                                    lazyLayoutItemAnimator.onMeasured((int) f, m565getMaxWidthimpl, m717constrainHeightK40F9xA, arrayList, lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1.itemProvider.keyIndexMap, lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1, true, false, length, false, i22, i51, contextScope42, graphicsContext2);
                                    m120getMinSizeToFitDisappearingItemsYbymL2g = lazyLayoutItemAnimator.m120getMinSizeToFitDisappearingItemsYbymL2g();
                                    if (!IntSize.m582equalsimpl0(m120getMinSizeToFitDisappearingItemsYbymL2g, 0L)) {
                                    }
                                    if (i24 == i26 + (-1)) {
                                    }
                                    lazyGridState2 = lazyGridState3;
                                    MeasureResult layout$12 = subcomposeMeasureScope.layout$1(MathKt.m718constrainWidthK40F9xA(j2, m565getMaxWidthimpl + i39), MathKt.m717constrainHeightK40F9xA(j2, m717constrainHeightK40F9xA + i33), emptyMap, new ScaffoldKt$Scaffold$1$1(arrayList, 18, lazyGridState2.placementScopeInvalidator));
                                    if (list.isEmpty()) {
                                    }
                                    ArrayList arrayList42 = new ArrayList(arrayList.size());
                                    size4 = arrayList.size();
                                    i27 = 0;
                                    while (i27 < size4) {
                                    }
                                    arrayList2 = arrayList42;
                                    lazyGridMeasureResult = new LazyGridMeasureResult(lazyGridMeasuredLine, i22, z12, f, layout$12, z6, length, scaffoldKt$Scaffold$1$13, arrayList2, i47, i15, i26, orientation4, i36, mo53roundToPx0680j_45);
                                }
                                lazyGridState2.applyMeasureResult$foundation_release(lazyGridMeasureResult, false);
                                return lazyGridMeasureResult;
                            }
                            lineIndexOfItem = realInterceptorChain3.getLineIndexOfItem(findIndexByKey);
                            intValue = lazyListScrollPosition.scrollOffset$delegate.getIntValue();
                            SnapshotIdSetKt.restoreNonObservable(currentThreadSnapshot, makeCurrentNonObservable, readObserver);
                            List calculateLazyLayoutPinnedIndices2 = LazyLayoutKt.calculateLazyLayoutPinnedIndices(lazyGridItemProviderImpl, lazyGridState3.pinnedItems, lazyGridState3.beyondBoundsInfo);
                            float f2 = lazyGridState3.scrollToBeConsumed;
                            if (i37 >= 0) {
                            }
                        } catch (Throwable th) {
                            SnapshotIdSetKt.restoreNonObservable(currentThreadSnapshot, makeCurrentNonObservable, readObserver);
                            throw th;
                        }
                    }
                };
                composerImpl2.updateRememberedValue(obj3);
                rememberedValue4 = obj3;
            } else {
                obj = obj2;
                i6 = i8;
                composerImpl2 = composerImpl;
                z3 = true;
                i5 = 512;
            }
            Function2 function2 = (Function2) rememberedValue4;
            Orientation orientation = Orientation.Vertical;
            Modifier lazyLayoutSemantics = LazyLayoutKt.lazyLayoutSemantics(modifier.then(lazyGridState.remeasurementModifier).then(lazyGridState.awaitLayoutModifier), kProperty0, lazySemanticsKt$rememberLazyGridSemanticState$1$1, orientation, z2, z);
            boolean z6 = (((i9 ^ 6) <= 4 || !composerImpl2.changed(lazyGridState)) && (i6 & 6) != 4) ? false : z3;
            Object rememberedValue5 = composerImpl.rememberedValue();
            if (z6 || rememberedValue5 == obj) {
                rememberedValue5 = new LazyGridBeyondBoundsState(lazyGridState);
                composerImpl2.updateRememberedValue(rememberedValue5);
            }
            LazyLayoutKt.LazyLayout(kProperty0, ImageKt.scrollingContainer(LazyLayoutKt.lazyLayoutBeyondBoundsModifier(lazyLayoutSemantics, (LazyGridBeyondBoundsState) rememberedValue5, lazyGridState.beyondBoundsInfo, z, (LayoutDirection) composerImpl2.consume(CompositionLocalsKt.LocalLayoutDirection), orientation, z2, composerImpl, i5 | (i6 & 7168) | (i6 & 3670016)).then(lazyGridState.itemAnimator.modifier), lazyGridState, orientation, z2, z, defaultFlingBehavior, lazyGridState.internalInteractionSource, composerImpl), lazyGridState.prefetchState, function2, composerImpl, 0);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    ((Number) obj5).intValue();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(i2);
                    boolean z7 = z2;
                    Arrangement.Vertical vertical2 = vertical;
                    WindowCompat.LazyGrid(Modifier.this, lazyGridState, gridSlotCache, paddingValues, z, defaultFlingBehavior, z7, vertical2, horizontal, function1, (ComposerImpl) obj4, updateChangedFlags, updateChangedFlags2);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static Object access$000(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() != 0) {
            return creator.createFromParcel(parcel);
        }
        return null;
    }

    public static void access$100(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
        }
    }

    public static final boolean containsInclusive(Rect rect, float f, float f2) {
        return f <= rect.right && rect.left <= f && f2 <= rect.bottom && rect.top <= f2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long[] convertToLongArray(Serializable serializable) {
        if (!(serializable instanceof int[])) {
            if (serializable instanceof long[]) {
                return (long[]) serializable;
            }
            return null;
        }
        int[] iArr = (int[]) serializable;
        long[] jArr = new long[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            jArr[i] = iArr[i];
        }
        return jArr;
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m607equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* renamed from: equals-impl0$1, reason: not valid java name */
    public static final boolean m608equalsimpl0$1(int i, int i2) {
        return i == i2;
    }

    public static String fastJoinToString$default(String str, List list) {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            i++;
            if (i > 1) {
                sb.append((CharSequence) str);
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb.append(((Character) obj).charValue());
            } else {
                sb.append((CharSequence) String.valueOf(obj));
            }
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static final Object getOrNull(SemanticsConfiguration semanticsConfiguration, SemanticsPropertyKey semanticsPropertyKey) {
        Object obj = semanticsConfiguration.props.get(semanticsPropertyKey);
        if (obj == null) {
            return null;
        }
        return obj;
    }

    public static String getVisualMimeType$activity_release(ActivityResultContracts$PickVisualMedia$VisualMediaType activityResultContracts$PickVisualMedia$VisualMediaType) {
        if (activityResultContracts$PickVisualMedia$VisualMediaType instanceof ActivityResultContracts$PickVisualMedia$ImageOnly) {
            return "image/*";
        }
        if (activityResultContracts$PickVisualMedia$VisualMediaType instanceof ActivityResultContracts$PickVisualMedia$ImageAndVideo) {
            return null;
        }
        throw new HttpException();
    }

    public static final LoaderManagerImpl listSaver(Function2 function2, Function1 function1) {
        NodeCoordinator$drawBlock$1 nodeCoordinator$drawBlock$1 = new NodeCoordinator$drawBlock$1(function2);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(1, function1);
        LoaderManagerImpl loaderManagerImpl = SaverKt.AutoSaver;
        return new LoaderManagerImpl(nodeCoordinator$drawBlock$1, 6, function1);
    }

    public static void setDecorFitsSystemWindows(Window window, boolean z) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            window.setDecorFitsSystemWindows(z);
        } else {
            if (i >= 30) {
                BuildCompat.Api30Impl.setDecorFitsSystemWindows(window, z);
                return;
            }
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m609toStringimpl(int i) {
        return m608equalsimpl0$1(i, 1) ? "Clip" : m608equalsimpl0$1(i, 2) ? "Ellipsis" : m608equalsimpl0$1(i, 3) ? "Visible" : "Invalid";
    }
}
