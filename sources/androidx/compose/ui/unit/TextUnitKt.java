package androidx.compose.ui.unit;

import android.content.Context;
import android.graphics.Paint;
import android.net.Uri;
import android.text.Layout;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.DefaultFlingBehavior;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.LazyItemScopeImpl;
import androidx.compose.foundation.lazy.LazyListBeyondBoundsState;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.foundation.lazy.layout.LazyLayoutKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScopeImpl;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState;
import androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode$updateCachedSemanticsValues$3$2;
import androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2$1;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.SnapshotStateKt__DerivedStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotIdSetKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.node.NodeCoordinator$drawBlock$1;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.CollectionInfo;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.text.android.TextAndroidCanvas;
import androidx.compose.ui.text.android.TextLayout_androidKt;
import androidx.compose.ui.text.android.style.IndentationFixSpan_androidKt$WhenMappings;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSourceInputStream;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.StatsDataSource;
import androidx.media3.exoplayer.drm.MediaDrmCallbackException;
import androidx.media3.extractor.ts.TsUtil;
import coil.ImageLoader$Builder;
import com.google.common.io.ByteStreams;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty0;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.LockFreeLinkedListNode$toString$1;

/* loaded from: classes.dex */
public abstract class TextUnitKt {
    public static final int Simple = 66305;
    public static ImageVector _addCircleOutline;
    public static ImageVector _autoFixHigh;
    public static ImageVector _close;
    public static ImageVector _cloudDownload;
    public static ImageVector _domain;
    public static ImageVector _folder;
    public static ImageVector _history;
    public static ImageVector _insertDriveFile;
    public static ImageVector _link;
    public static ImageVector _openInFull;
    public static ImageVector _photoLibrary;
    public static ImageVector _refresh;
    public static ImageVector _schedule;
    public static ImageVector _sort;
    public static ImageVector _speakerGroup;
    public static ImageVector _textFields;
    public static ImageVector _wifi;
    public static Context zza;
    public static Boolean zzb;

    /* JADX WARN: Code restructure failed: missing block: B:155:0x0346, code lost:
    
        if (r57.changed(r9) == false) goto L224;
     */
    /* JADX WARN: Removed duplicated region for block: B:116:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0366 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0168  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void LazyList(final Modifier modifier, final LazyListState lazyListState, final PaddingValues paddingValues, final boolean z, final boolean z2, final DefaultFlingBehavior defaultFlingBehavior, final boolean z3, int i, Alignment.Horizontal horizontal, Arrangement.Vertical vertical, BiasAlignment.Vertical vertical2, Arrangement.Horizontal horizontal2, final Function1 function1, ComposerImpl composerImpl, final int i2, final int i3, final int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        Arrangement.Vertical vertical3;
        boolean z4;
        Object rememberedValue;
        Object obj;
        Arrangement.Vertical vertical4;
        boolean z5;
        Object rememberedValue2;
        Object rememberedValue3;
        int i12;
        Arrangement.Vertical vertical5;
        boolean z6;
        boolean changed;
        Object rememberedValue4;
        int i13;
        final BiasAlignment.Vertical vertical6;
        final Arrangement.Vertical vertical7;
        final Arrangement.Horizontal horizontal3;
        int i14;
        final Alignment.Horizontal horizontal4;
        Object obj2;
        int i15;
        int i16;
        ComposerImpl composerImpl2;
        boolean z7;
        Object rememberedValue5;
        final int i17;
        final Alignment.Horizontal horizontal5;
        final Arrangement.Vertical vertical8;
        final Arrangement.Horizontal horizontal6;
        RecomposeScopeImpl endRestartGroup;
        composerImpl.startRestartGroup(620764179);
        if ((i2 & 6) == 0) {
            i5 = (composerImpl.changed(modifier) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= composerImpl.changed(lazyListState) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= composerImpl.changed(paddingValues) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= composerImpl.changed(z) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= composerImpl.changed(z2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i5 |= composerImpl.changed(defaultFlingBehavior) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i5 |= composerImpl.changed(z3) ? 1048576 : 524288;
        }
        int i18 = i5 | 12582912;
        int i19 = i4 & 256;
        if (i19 != 0) {
            i18 = i5 | 113246208;
        } else if ((i2 & 100663296) == 0) {
            i18 |= composerImpl.changed(horizontal) ? 67108864 : 33554432;
            i6 = i4 & 512;
            if (i6 == 0) {
                i18 |= 805306368;
            } else if ((i2 & 805306368) == 0) {
                i18 |= composerImpl.changed(vertical) ? 536870912 : 268435456;
            }
            i7 = i18;
            i8 = 1024 & i4;
            if (i8 == 0) {
                i9 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                i9 = i3 | (composerImpl.changed(vertical2) ? 4 : 2);
            } else {
                i9 = i3;
            }
            i10 = i4 & 2048;
            if (i10 == 0) {
                i9 |= 48;
            } else if ((i3 & 48) == 0) {
                i9 |= composerImpl.changed(horizontal2) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                i9 |= composerImpl.changedInstance(function1) ? 256 : 128;
            }
            i11 = i9;
            if ((i7 & 306783379) != 306783378 && (i11 & 147) == 146 && composerImpl.getSkipping()) {
                composerImpl.skipToGroupEnd();
                i17 = i;
                horizontal5 = horizontal;
                vertical8 = vertical;
                vertical6 = vertical2;
                horizontal6 = horizontal2;
            } else {
                Alignment.Horizontal horizontal7 = i19 == 0 ? null : horizontal;
                vertical3 = i6 == 0 ? null : vertical;
                BiasAlignment.Vertical vertical9 = i8 == 0 ? null : vertical2;
                Arrangement.Horizontal horizontal8 = i10 == 0 ? horizontal2 : null;
                int i20 = (i7 >> 3) & 14;
                int i21 = i20 | ((i11 >> 3) & 112);
                MutableState rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(function1, composerImpl);
                z4 = (((i21 & 14) ^ 6) <= 4 && composerImpl.changed(lazyListState)) || (i21 & 6) == 4;
                rememberedValue = composerImpl.rememberedValue();
                obj = Composer$Companion.Empty;
                if (!z4 || rememberedValue == obj) {
                    LazyItemScopeImpl lazyItemScopeImpl = new LazyItemScopeImpl();
                    lazyItemScopeImpl.maxWidthState = AnchoredGroupPath.mutableIntStateOf(Integer.MAX_VALUE);
                    lazyItemScopeImpl.maxHeightState = AnchoredGroupPath.mutableIntStateOf(Integer.MAX_VALUE);
                    NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$1;
                    vertical4 = vertical3;
                    CoreTextFieldKt$CoreTextField$2$1.AnonymousClass1 anonymousClass1 = new CoreTextFieldKt$CoreTextField$2$1.AnonymousClass1(rememberUpdatedState, 1);
                    ImageLoader$Builder imageLoader$Builder = SnapshotStateKt__DerivedStateKt.calculationBlockNestedLevel;
                    rememberedValue = new LockFreeLinkedListNode$toString$1(0, 1, State.class, new DerivedSnapshotState(neverEqualPolicy, new NodeCoordinator$drawBlock$1.AnonymousClass1(new DerivedSnapshotState(neverEqualPolicy, anonymousClass1), lazyListState, lazyItemScopeImpl, 3)), "value", "getValue()Ljava/lang/Object;");
                    composerImpl.updateRememberedValue(rememberedValue);
                } else {
                    vertical4 = vertical3;
                }
                final KProperty0 kProperty0 = (KProperty0) rememberedValue;
                int i22 = i20 | ((i7 >> 9) & 112);
                z5 = ((((i22 & 112) ^ 48) <= 32 && composerImpl.changed(z2)) || (i22 & 48) == 32) | ((((i22 & 14) ^ 6) <= 4 && composerImpl.changed(lazyListState)) || (i22 & 6) == 4);
                rememberedValue2 = composerImpl.rememberedValue();
                if (!z5 || rememberedValue2 == obj) {
                    rememberedValue2 = new LazyLayoutSemanticState() { // from class: androidx.compose.foundation.lazy.LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1
                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final CollectionInfo collectionInfo() {
                            return z2 ? new CollectionInfo(-1, 1) : new CollectionInfo(1, -1);
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final int getContentPadding() {
                            LazyListState lazyListState2 = LazyListState.this;
                            return (-lazyListState2.getLayoutInfo().viewportStartOffset) + lazyListState2.getLayoutInfo().afterContentPadding;
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final float getMaxScrollOffset() {
                            LazyListState lazyListState2 = LazyListState.this;
                            int intValue = lazyListState2.scrollPosition.index$delegate.getIntValue();
                            int intValue2 = lazyListState2.scrollPosition.scrollOffset$delegate.getIntValue();
                            return lazyListState2.getCanScrollForward() ? (intValue * 500) + intValue2 + 100 : (intValue * 500) + intValue2;
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final float getScrollOffset() {
                            LazyListState lazyListState2 = LazyListState.this;
                            return (lazyListState2.scrollPosition.index$delegate.getIntValue() * 500) + lazyListState2.scrollPosition.scrollOffset$delegate.getIntValue();
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final int getViewport() {
                            LazyListState lazyListState2 = LazyListState.this;
                            return (int) (lazyListState2.getLayoutInfo().orientation == Orientation.Vertical ? lazyListState2.getLayoutInfo().m112getViewportSizeYbymL2g() & 4294967295L : lazyListState2.getLayoutInfo().m112getViewportSizeYbymL2g() >> 32);
                        }

                        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
                        public final Object scrollToItem(int i23, LazyLayoutSemanticsModifierNode$updateCachedSemanticsValues$3$2 lazyLayoutSemanticsModifierNode$updateCachedSemanticsValues$3$2) {
                            LoaderManagerImpl loaderManagerImpl = LazyListState.Saver;
                            LazyListState lazyListState2 = LazyListState.this;
                            lazyListState2.getClass();
                            Object scroll = lazyListState2.scroll(MutatePriority.Default, new LazyListState$scrollToItem$2(lazyListState2, i23, 0, null), lazyLayoutSemanticsModifierNode$updateCachedSemanticsValues$3$2);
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
                LazyLayoutSemanticState lazyLayoutSemanticState = (LazyLayoutSemanticState) rememberedValue2;
                rememberedValue3 = composerImpl.rememberedValue();
                if (rememberedValue3 == obj) {
                    rememberedValue3 = Transition$$ExternalSyntheticOutline0.m(AnchoredGroupPath.createCompositionCoroutineScope(composerImpl), composerImpl);
                }
                final ContextScope contextScope = ((CompositionScopedCoroutineScopeCanceller) rememberedValue3).coroutineScope;
                final GraphicsContext graphicsContext = (GraphicsContext) composerImpl.consume(CompositionLocalsKt.LocalGraphicsContext);
                final boolean z8 = !((Boolean) composerImpl.consume(CompositionLocalsKt.LocalProvidableScrollCaptureInProgress)).booleanValue();
                int i23 = i7 & 7168;
                int i24 = i7 >> 6;
                int i25 = i11 << 21;
                i12 = (i7 & 65520) | (i24 & 458752) | (i24 & 3670016) | (i25 & 29360128) | (i25 & 234881024) | (i7 & 1879048192);
                boolean z9 = ((((i12 & 112) ^ 48) <= 32 && composerImpl.changed(lazyListState)) || (i12 & 48) == 32) | ((((i12 & 896) ^ 384) <= 256 && composerImpl.changed(paddingValues)) || (i12 & 384) == 256) | ((((i12 & 7168) ^ 3072) <= 2048 && composerImpl.changed(z)) || (i12 & 3072) == 2048) | ((((57344 & i12) ^ 24576) <= 16384 && composerImpl.changed(z2)) || (i12 & 24576) == 16384) | ((((i12 & 3670016) ^ 1572864) <= 1048576 && composerImpl.changed(horizontal7)) || (i12 & 1572864) == 1048576) | ((((i12 & 29360128) ^ 12582912) <= 8388608 && composerImpl.changed(vertical9)) || (i12 & 12582912) == 8388608) | ((((i12 & 234881024) ^ 100663296) <= 67108864 && composerImpl.changed(horizontal8)) || (i12 & 100663296) == 67108864);
                if (((i12 & 1879048192) ^ 805306368) <= 536870912) {
                    vertical5 = vertical4;
                } else {
                    vertical5 = vertical4;
                }
                if ((i12 & 805306368) != 536870912) {
                    z6 = false;
                    changed = z9 | z6 | composerImpl.changed(graphicsContext) | composerImpl.changed(z8);
                    rememberedValue4 = composerImpl.rememberedValue();
                    final int i26 = 0;
                    if (!changed || rememberedValue4 == obj) {
                        i13 = i23;
                        vertical6 = vertical9;
                        vertical7 = vertical5;
                        horizontal3 = horizontal8;
                        i14 = 512;
                        horizontal4 = horizontal7;
                        obj2 = obj;
                        i15 = 0;
                        i16 = i7;
                        Object obj3 = new Function2() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX WARN: Code restructure failed: missing block: B:398:0x09db, code lost:
                            
                                if (r12.index > ((androidx.compose.foundation.lazy.LazyListMeasuredItem) r7.elementData[r7.positiveMod(kotlin.collections.CollectionsKt__CollectionsKt.getLastIndex(r7) + r7.head)]).index) goto L462;
                             */
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:254:0x065c  */
                            /* JADX WARN: Removed duplicated region for block: B:264:0x067b  */
                            /* JADX WARN: Removed duplicated region for block: B:267:0x0688 A[LOOP:15: B:266:0x0686->B:267:0x0688, LOOP_END] */
                            /* JADX WARN: Removed duplicated region for block: B:277:0x06b2  */
                            /* JADX WARN: Removed duplicated region for block: B:280:0x06c0  */
                            /* JADX WARN: Removed duplicated region for block: B:283:0x06c8  */
                            /* JADX WARN: Removed duplicated region for block: B:287:0x06d6  */
                            /* JADX WARN: Removed duplicated region for block: B:295:0x0701  */
                            /* JADX WARN: Removed duplicated region for block: B:335:0x0868  */
                            /* JADX WARN: Removed duplicated region for block: B:350:0x08b6  */
                            /* JADX WARN: Removed duplicated region for block: B:381:0x0967  */
                            /* JADX WARN: Removed duplicated region for block: B:386:0x0992  */
                            /* JADX WARN: Removed duplicated region for block: B:388:0x09f8  */
                            /* JADX WARN: Removed duplicated region for block: B:390:0x09fb  */
                            /* JADX WARN: Removed duplicated region for block: B:391:0x0996  */
                            /* JADX WARN: Removed duplicated region for block: B:422:0x095c  */
                            /* JADX WARN: Removed duplicated region for block: B:438:0x07e3  */
                            /* JADX WARN: Removed duplicated region for block: B:450:0x06d8  */
                            /* JADX WARN: Removed duplicated region for block: B:451:0x06cc  */
                            /* JADX WARN: Removed duplicated region for block: B:452:0x06b6  */
                            /* JADX WARN: Removed duplicated region for block: B:454:0x067e  */
                            /* JADX WARN: Type inference failed for: r2v81, types: [kotlin.ranges.IntProgression] */
                            /* JADX WARN: Type inference failed for: r3v19 */
                            /* JADX WARN: Type inference failed for: r3v20, types: [boolean] */
                            /* JADX WARN: Type inference failed for: r3v21 */
                            /* JADX WARN: Type inference failed for: r6v33, types: [java.lang.Object, java.util.Collection, java.util.List] */
                            /* JADX WARN: Type inference failed for: r6v36 */
                            /* JADX WARN: Type inference failed for: r6v37 */
                            /* JADX WARN: Type inference failed for: r6v38, types: [java.lang.Object] */
                            @Override // kotlin.jvm.functions.Function2
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final Object invoke(Object obj4, Object obj5) {
                                float mo71getSpacingD9Ej5fM;
                                long IntOffset;
                                List list;
                                int i27;
                                long j;
                                int i28;
                                int i29;
                                int i30;
                                int i31;
                                int i32;
                                int i33;
                                float f;
                                List list2;
                                List list3;
                                int i34;
                                int i35;
                                List list4;
                                int i36;
                                int i37;
                                boolean z10;
                                List list5;
                                List list6;
                                int size;
                                int i38;
                                List list7;
                                int size2;
                                int i39;
                                long j2;
                                int i40;
                                int m717constrainHeightK40F9xA;
                                boolean z11;
                                LazyLayoutMeasureScopeImpl lazyLayoutMeasureScopeImpl;
                                int i41;
                                boolean z12;
                                long j3;
                                int i42;
                                LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1;
                                int i43;
                                int i44;
                                int i45;
                                int i46;
                                boolean z13;
                                int i47;
                                int i48;
                                int i49;
                                LazyListMeasuredItem lazyListMeasuredItem;
                                SubcomposeMeasureScope subcomposeMeasureScope;
                                ArrayList arrayList;
                                LazyListMeasureResult lazyListMeasureResult;
                                SubcomposeMeasureScope subcomposeMeasureScope2;
                                LazyListState lazyListState2;
                                int i50;
                                int[] iArr;
                                int i51;
                                int i52;
                                int i53;
                                LazyListMeasuredItem lazyListMeasuredItem2;
                                int i54;
                                LazyListMeasuredItem lazyListMeasuredItem3;
                                LazyListMeasuredItem lazyListMeasuredItem4;
                                int i55;
                                Object obj6;
                                int min;
                                int i56;
                                LazyListMeasuredItem lazyListMeasuredItem5;
                                Object obj7;
                                int i57;
                                LazyLayoutMeasureScopeImpl lazyLayoutMeasureScopeImpl2 = (LazyLayoutMeasureScopeImpl) obj4;
                                long j4 = ((Constraints) obj5).value;
                                LazyListState lazyListState3 = LazyListState.this;
                                lazyListState3.measurementScopeInvalidator.getValue();
                                boolean z14 = lazyListState3.hasLookaheadPassOccurred || lazyLayoutMeasureScopeImpl2.subcomposeMeasureScope.isLookingAhead();
                                Orientation orientation = Orientation.Horizontal;
                                Orientation orientation2 = Orientation.Vertical;
                                boolean z15 = z2;
                                ImageKt.m36checkScrollableContainerConstraintsK40F9xA(j4, z15 ? orientation2 : orientation);
                                PaddingValues paddingValues2 = paddingValues;
                                int mo53roundToPx0680j_4 = z15 ? lazyLayoutMeasureScopeImpl2.subcomposeMeasureScope.mo53roundToPx0680j_4(paddingValues2.mo83calculateLeftPaddingu2uoSUM(lazyLayoutMeasureScopeImpl2.subcomposeMeasureScope.getLayoutDirection())) : lazyLayoutMeasureScopeImpl2.subcomposeMeasureScope.mo53roundToPx0680j_4(OffsetKt.calculateStartPadding(paddingValues2, lazyLayoutMeasureScopeImpl2.subcomposeMeasureScope.getLayoutDirection()));
                                int mo53roundToPx0680j_42 = z15 ? lazyLayoutMeasureScopeImpl2.subcomposeMeasureScope.mo53roundToPx0680j_4(paddingValues2.mo84calculateRightPaddingu2uoSUM(lazyLayoutMeasureScopeImpl2.subcomposeMeasureScope.getLayoutDirection())) : lazyLayoutMeasureScopeImpl2.subcomposeMeasureScope.mo53roundToPx0680j_4(OffsetKt.calculateEndPadding(paddingValues2, lazyLayoutMeasureScopeImpl2.subcomposeMeasureScope.getLayoutDirection()));
                                int mo53roundToPx0680j_43 = lazyLayoutMeasureScopeImpl2.subcomposeMeasureScope.mo53roundToPx0680j_4(paddingValues2.mo85calculateTopPaddingD9Ej5fM());
                                float mo82calculateBottomPaddingD9Ej5fM = paddingValues2.mo82calculateBottomPaddingD9Ej5fM();
                                SubcomposeMeasureScope subcomposeMeasureScope3 = lazyLayoutMeasureScopeImpl2.subcomposeMeasureScope;
                                int mo53roundToPx0680j_44 = subcomposeMeasureScope3.mo53roundToPx0680j_4(mo82calculateBottomPaddingD9Ej5fM);
                                int i58 = mo53roundToPx0680j_43 + mo53roundToPx0680j_44;
                                int i59 = mo53roundToPx0680j_4 + mo53roundToPx0680j_42;
                                int i60 = z15 ? i58 : i59;
                                boolean z16 = z;
                                if (z15 && !z16) {
                                    mo53roundToPx0680j_42 = mo53roundToPx0680j_43;
                                } else if (z15 && z16) {
                                    mo53roundToPx0680j_42 = mo53roundToPx0680j_44;
                                } else if (!z15 && !z16) {
                                    mo53roundToPx0680j_42 = mo53roundToPx0680j_4;
                                }
                                int i61 = i60 - mo53roundToPx0680j_42;
                                long m722offsetNN6EwU = MathKt.m722offsetNN6EwU(-i59, -i58, j4);
                                LazyListItemProviderImpl lazyListItemProviderImpl = (LazyListItemProviderImpl) kProperty0.invoke();
                                LazyItemScopeImpl lazyItemScopeImpl2 = lazyListItemProviderImpl.itemScope;
                                int m565getMaxWidthimpl = Constraints.m565getMaxWidthimpl(m722offsetNN6EwU);
                                int i62 = mo53roundToPx0680j_42;
                                int m564getMaxHeightimpl = Constraints.m564getMaxHeightimpl(m722offsetNN6EwU);
                                lazyItemScopeImpl2.maxWidthState.setIntValue(m565getMaxWidthimpl);
                                lazyItemScopeImpl2.maxHeightState.setIntValue(m564getMaxHeightimpl);
                                Arrangement.Horizontal horizontal9 = horizontal3;
                                Arrangement.Vertical vertical10 = vertical7;
                                if (z15) {
                                    if (vertical10 == null) {
                                        throw new IllegalArgumentException("null verticalArrangement when isVertical == true");
                                    }
                                    mo71getSpacingD9Ej5fM = vertical10.mo71getSpacingD9Ej5fM();
                                } else {
                                    if (horizontal9 == null) {
                                        throw new IllegalArgumentException("null horizontalAlignment when isVertical == false");
                                    }
                                    mo71getSpacingD9Ej5fM = horizontal9.mo71getSpacingD9Ej5fM();
                                }
                                int mo53roundToPx0680j_45 = subcomposeMeasureScope3.mo53roundToPx0680j_4(mo71getSpacingD9Ej5fM);
                                LazyListIntervalContent lazyListIntervalContent = lazyListItemProviderImpl.intervalContent;
                                int i63 = lazyListIntervalContent.getIntervals$1().limit;
                                int m564getMaxHeightimpl2 = z15 ? Constraints.m564getMaxHeightimpl(j4) - i58 : Constraints.m565getMaxWidthimpl(j4) - i59;
                                if (!z16 || m564getMaxHeightimpl2 > 0) {
                                    IntOffset = TsUtil.IntOffset(mo53roundToPx0680j_4, mo53roundToPx0680j_43);
                                } else {
                                    if (!z15) {
                                        mo53roundToPx0680j_4 += m564getMaxHeightimpl2;
                                    }
                                    if (z15) {
                                        mo53roundToPx0680j_43 += m564getMaxHeightimpl2;
                                    }
                                    IntOffset = TsUtil.IntOffset(mo53roundToPx0680j_4, mo53roundToPx0680j_43);
                                }
                                LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12 = new LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1(m722offsetNN6EwU, z2, lazyListItemProviderImpl, lazyLayoutMeasureScopeImpl2, i63, mo53roundToPx0680j_45, horizontal4, vertical6, z, i62, i61, IntOffset, LazyListState.this);
                                Snapshot currentThreadSnapshot = SnapshotIdSetKt.getCurrentThreadSnapshot();
                                Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
                                Snapshot makeCurrentNonObservable = SnapshotIdSetKt.makeCurrentNonObservable(currentThreadSnapshot);
                                try {
                                    LazyListScrollPosition lazyListScrollPosition = lazyListState3.scrollPosition;
                                    int intValue = lazyListScrollPosition.index$delegate.getIntValue();
                                    int findIndexByKey = LazyLayoutKt.findIndexByKey(intValue, lazyListItemProviderImpl, lazyListScrollPosition.lastKnownFirstItemKey);
                                    if (intValue != findIndexByKey) {
                                        lazyListScrollPosition.index$delegate.setIntValue(findIndexByKey);
                                        lazyListScrollPosition.nearestRangeState.update(intValue);
                                    }
                                    int intValue2 = lazyListScrollPosition.scrollOffset$delegate.getIntValue();
                                    SnapshotIdSetKt.restoreNonObservable(currentThreadSnapshot, makeCurrentNonObservable, readObserver);
                                    List calculateLazyLayoutPinnedIndices = LazyLayoutKt.calculateLazyLayoutPinnedIndices(lazyListItemProviderImpl, lazyListState3.pinnedItems, lazyListState3.beyondBoundsInfo);
                                    float floatValue = (subcomposeMeasureScope3.isLookingAhead() || !z14) ? lazyListState3.scrollToBeConsumed : ((Number) lazyListState3._scrollDeltaBetweenPasses.value$delegate.getValue()).floatValue();
                                    List list8 = EmptyList.INSTANCE;
                                    if (z8) {
                                        List list9 = lazyListIntervalContent._headerIndexes;
                                        if (list9 == null) {
                                            list9 = list8;
                                        }
                                        list = list9;
                                    } else {
                                        list = list8;
                                    }
                                    boolean isLookingAhead = subcomposeMeasureScope3.isLookingAhead();
                                    LazyListMeasureResult lazyListMeasureResult2 = lazyListState3.postLookaheadLayoutInfo;
                                    if (i62 < 0) {
                                        throw new IllegalArgumentException("invalid beforeContentPadding");
                                    }
                                    if (i61 < 0) {
                                        throw new IllegalArgumentException("invalid afterContentPadding");
                                    }
                                    EmptyMap emptyMap = EmptyMap.INSTANCE;
                                    ContextScope contextScope2 = contextScope;
                                    LazyLayoutItemAnimator lazyLayoutItemAnimator = lazyListState3.itemAnimator;
                                    boolean z17 = z2;
                                    float f2 = floatValue;
                                    boolean z18 = z;
                                    int i64 = intValue2;
                                    GraphicsContext graphicsContext2 = graphicsContext;
                                    List list10 = calculateLazyLayoutPinnedIndices;
                                    int i65 = i63;
                                    if (i65 <= 0) {
                                        int m567getMinWidthimpl = Constraints.m567getMinWidthimpl(m722offsetNN6EwU);
                                        int m566getMinHeightimpl = Constraints.m566getMinHeightimpl(m722offsetNN6EwU);
                                        lazyLayoutItemAnimator.onMeasured(0, m567getMinWidthimpl, m566getMinHeightimpl, new ArrayList(), lazyListItemProviderImpl.keyIndexMap, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12, z17, isLookingAhead, 1, z14, 0, 0, contextScope2, graphicsContext2);
                                        if (!isLookingAhead) {
                                            long m120getMinSizeToFitDisappearingItemsYbymL2g = lazyLayoutItemAnimator.m120getMinSizeToFitDisappearingItemsYbymL2g();
                                            if (!IntSize.m582equalsimpl0(m120getMinSizeToFitDisappearingItemsYbymL2g, 0L)) {
                                                m567getMinWidthimpl = MathKt.m718constrainWidthK40F9xA(m722offsetNN6EwU, (int) (m120getMinSizeToFitDisappearingItemsYbymL2g >> 32));
                                                m566getMinHeightimpl = MathKt.m717constrainHeightK40F9xA(m722offsetNN6EwU, (int) (m120getMinSizeToFitDisappearingItemsYbymL2g & 4294967295L));
                                            }
                                        }
                                        lazyListMeasureResult = new LazyListMeasureResult(null, 0, false, 0.0f, subcomposeMeasureScope3.layout$1(MathKt.m718constrainWidthK40F9xA(j4, m567getMinWidthimpl + i59), MathKt.m717constrainHeightK40F9xA(j4, m566getMinHeightimpl + i58), emptyMap, LazyListState$Companion$Saver$2.INSTANCE$1), 0.0f, false, contextScope2, lazyLayoutMeasureScopeImpl2, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.childConstraints, list8, -i62, m564getMaxHeightimpl2 + i61, 0, z18, z17 ? orientation2 : orientation, i61, mo53roundToPx0680j_45);
                                        lazyListState2 = lazyListState3;
                                        subcomposeMeasureScope2 = subcomposeMeasureScope3;
                                    } else {
                                        long j5 = m722offsetNN6EwU;
                                        int i66 = m564getMaxHeightimpl2;
                                        if (findIndexByKey >= i65) {
                                            findIndexByKey = i65 - 1;
                                            i64 = 0;
                                        }
                                        int round = Math.round(f2);
                                        int i67 = i64 - round;
                                        if (findIndexByKey != 0 || i67 >= 0) {
                                            i27 = findIndexByKey;
                                        } else {
                                            round += i67;
                                            i27 = findIndexByKey;
                                            i67 = 0;
                                        }
                                        ArrayDeque arrayDeque = new ArrayDeque();
                                        List list11 = list;
                                        int i68 = -i62;
                                        int i69 = i68 + (mo53roundToPx0680j_45 < 0 ? mo53roundToPx0680j_45 : 0);
                                        int i70 = i67 + i69;
                                        int i71 = 0;
                                        while (true) {
                                            j = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.childConstraints;
                                            if (i70 >= 0 || i27 <= 0) {
                                                break;
                                            }
                                            long j6 = j5;
                                            int i72 = i27 - 1;
                                            LazyListMeasuredItem m111getAndMeasure0kLqBqw = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m111getAndMeasure0kLqBqw(j, i72);
                                            arrayDeque.add(0, m111getAndMeasure0kLqBqw);
                                            i71 = Math.max(i71, m111getAndMeasure0kLqBqw.crossAxisSize);
                                            i70 += m111getAndMeasure0kLqBqw.mainAxisSizeWithSpacings;
                                            i27 = i72;
                                            j5 = j6;
                                        }
                                        long j7 = j5;
                                        if (i70 < i69) {
                                            round += i70;
                                            i70 = i69;
                                        }
                                        int i73 = round;
                                        int i74 = i70 - i69;
                                        int i75 = i66 + i61;
                                        int i76 = i71;
                                        int i77 = i75 >= 0 ? i75 : 0;
                                        int i78 = -i74;
                                        int i79 = i74;
                                        int i80 = i27;
                                        int i81 = 0;
                                        boolean z19 = false;
                                        while (i81 < arrayDeque.size) {
                                            if (i78 >= i77) {
                                                arrayDeque.removeAt(i81);
                                                z19 = true;
                                            } else {
                                                i80++;
                                                i78 += ((LazyListMeasuredItem) arrayDeque.get(i81)).mainAxisSizeWithSpacings;
                                                i81++;
                                            }
                                        }
                                        int i82 = i78;
                                        int i83 = i76;
                                        boolean z20 = z19;
                                        int i84 = i80;
                                        while (i84 < i65 && (i82 < i77 || i82 <= 0 || arrayDeque.isEmpty())) {
                                            int i85 = i77;
                                            LazyListMeasuredItem m111getAndMeasure0kLqBqw2 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m111getAndMeasure0kLqBqw(j, i84);
                                            LazyListMeasureResult lazyListMeasureResult3 = lazyListMeasureResult2;
                                            int i86 = m111getAndMeasure0kLqBqw2.mainAxisSizeWithSpacings;
                                            i82 += i86;
                                            if (i82 <= i69) {
                                                i57 = i69;
                                                if (i84 != i65 - 1) {
                                                    i79 -= i86;
                                                    i27 = i84 + 1;
                                                    z20 = true;
                                                    i84++;
                                                    i77 = i85;
                                                    lazyListMeasureResult2 = lazyListMeasureResult3;
                                                    i69 = i57;
                                                }
                                            } else {
                                                i57 = i69;
                                            }
                                            int max = Math.max(i83, m111getAndMeasure0kLqBqw2.crossAxisSize);
                                            arrayDeque.addLast(m111getAndMeasure0kLqBqw2);
                                            i83 = max;
                                            i84++;
                                            i77 = i85;
                                            lazyListMeasureResult2 = lazyListMeasureResult3;
                                            i69 = i57;
                                        }
                                        LazyListMeasureResult lazyListMeasureResult4 = lazyListMeasureResult2;
                                        if (i82 < i66) {
                                            int i87 = i66 - i82;
                                            i82 += i87;
                                            i29 = i83;
                                            i31 = i79 - i87;
                                            while (i31 < i62 && i27 > 0) {
                                                int i88 = i27 - 1;
                                                int i89 = i84;
                                                LazyListMeasuredItem m111getAndMeasure0kLqBqw3 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m111getAndMeasure0kLqBqw(j, i88);
                                                arrayDeque.add(0, m111getAndMeasure0kLqBqw3);
                                                i29 = Math.max(i29, m111getAndMeasure0kLqBqw3.crossAxisSize);
                                                i31 += m111getAndMeasure0kLqBqw3.mainAxisSizeWithSpacings;
                                                i27 = i88;
                                                i84 = i89;
                                            }
                                            i28 = i84;
                                            i30 = i87 + i73;
                                            if (i31 < 0) {
                                                i30 += i31;
                                                i82 += i31;
                                                i31 = 0;
                                            }
                                        } else {
                                            i28 = i84;
                                            i29 = i83;
                                            i30 = i73;
                                            i31 = i79;
                                        }
                                        float f3 = (Integer.signum(Math.round(f2)) != Integer.signum(i30) || Math.abs(Math.round(f2)) < Math.abs(i30)) ? f2 : i30;
                                        float f4 = f2 - f3;
                                        float f5 = (!isLookingAhead || i30 <= i73 || f4 > 0.0f) ? 0.0f : (i30 - i73) + f4;
                                        if (i31 < 0) {
                                            throw new IllegalArgumentException("negative currentFirstItemScrollOffset");
                                        }
                                        int i90 = -i31;
                                        LazyListMeasuredItem lazyListMeasuredItem6 = (LazyListMeasuredItem) arrayDeque.first();
                                        if (i62 > 0 || mo53roundToPx0680j_45 < 0) {
                                            int i91 = arrayDeque.size;
                                            LazyListMeasuredItem lazyListMeasuredItem7 = lazyListMeasuredItem6;
                                            int i92 = i31;
                                            int i93 = 0;
                                            while (true) {
                                                if (i93 >= i91) {
                                                    i32 = i29;
                                                    break;
                                                }
                                                i32 = i29;
                                                int i94 = ((LazyListMeasuredItem) arrayDeque.get(i93)).mainAxisSizeWithSpacings;
                                                if (i92 == 0 || i94 > i92) {
                                                    break;
                                                }
                                                int i95 = i91;
                                                if (i93 == CollectionsKt__CollectionsKt.getLastIndex(arrayDeque)) {
                                                    break;
                                                }
                                                i92 -= i94;
                                                i93++;
                                                lazyListMeasuredItem7 = (LazyListMeasuredItem) arrayDeque.get(i93);
                                                i91 = i95;
                                                i29 = i32;
                                            }
                                            i33 = i92;
                                            lazyListMeasuredItem6 = lazyListMeasuredItem7;
                                        } else {
                                            i32 = i29;
                                            i33 = i31;
                                        }
                                        int i96 = i26;
                                        int max2 = Math.max(0, i27 - i96);
                                        int i97 = i27 - 1;
                                        if (max2 <= i97) {
                                            List list12 = null;
                                            while (true) {
                                                if (list12 == null) {
                                                    list12 = new ArrayList();
                                                }
                                                f = f5;
                                                list2 = list12;
                                                list2.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m111getAndMeasure0kLqBqw(j, i97));
                                                if (i97 == max2) {
                                                    break;
                                                }
                                                i97--;
                                                list12 = list2;
                                                f5 = f;
                                            }
                                        } else {
                                            f = f5;
                                            list2 = null;
                                        }
                                        int size3 = list10.size() - 1;
                                        if (size3 >= 0) {
                                            while (true) {
                                                int i98 = size3 - 1;
                                                list3 = list10;
                                                int intValue3 = ((Number) list3.get(size3)).intValue();
                                                if (intValue3 < max2) {
                                                    if (list2 == null) {
                                                        list2 = new ArrayList();
                                                    }
                                                    list2.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m111getAndMeasure0kLqBqw(j, intValue3));
                                                }
                                                if (i98 < 0) {
                                                    break;
                                                }
                                                list10 = list3;
                                                size3 = i98;
                                            }
                                        } else {
                                            list3 = list10;
                                        }
                                        if (list2 == null) {
                                            list2 = list8;
                                        }
                                        int i99 = i32;
                                        int i100 = 0;
                                        for (int size4 = list2.size(); i100 < size4; size4 = size4) {
                                            i99 = Math.max(i99, ((LazyListMeasuredItem) list2.get(i100)).crossAxisSize);
                                            i100++;
                                        }
                                        int i101 = ((LazyListMeasuredItem) CollectionsKt.last(arrayDeque)).index + i96;
                                        int i102 = i65 - 1;
                                        int min2 = Math.min(i101, i102);
                                        int i103 = ((LazyListMeasuredItem) CollectionsKt.last(arrayDeque)).index + 1;
                                        if (i103 <= min2) {
                                            List list13 = null;
                                            while (true) {
                                                if (list13 == null) {
                                                    list13 = new ArrayList();
                                                }
                                                i34 = i82;
                                                i35 = i99;
                                                list4 = list13;
                                                list4.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m111getAndMeasure0kLqBqw(j, i103));
                                                if (i103 == min2) {
                                                    break;
                                                }
                                                i103++;
                                                list13 = list4;
                                                i99 = i35;
                                                i82 = i34;
                                            }
                                        } else {
                                            i34 = i82;
                                            i35 = i99;
                                            list4 = null;
                                        }
                                        if (isLookingAhead && lazyListMeasureResult4 != null) {
                                            ?? r6 = lazyListMeasureResult4.visibleItemsInfo;
                                            if (!r6.isEmpty()) {
                                                z10 = isLookingAhead;
                                                List list14 = list4;
                                                for (int size5 = r6.size() - 1; -1 < size5; size5--) {
                                                    if (((LazyListMeasuredItem) r6.get(size5)).index > min2 && (size5 == 0 || ((LazyListMeasuredItem) r6.get(size5 - 1)).index <= min2)) {
                                                        lazyListMeasuredItem2 = (LazyListMeasuredItem) r6.get(size5);
                                                        break;
                                                    }
                                                }
                                                lazyListMeasuredItem2 = null;
                                                LazyListMeasuredItem lazyListMeasuredItem8 = (LazyListMeasuredItem) CollectionsKt.last(r6);
                                                if (lazyListMeasuredItem2 != null && (i56 = lazyListMeasuredItem2.index) <= (min = Math.min(lazyListMeasuredItem8.index, i102))) {
                                                    list6 = list14;
                                                    while (true) {
                                                        i37 = i66;
                                                        if (list6 != null) {
                                                            int size6 = list6.size();
                                                            list5 = list2;
                                                            int i104 = 0;
                                                            while (true) {
                                                                if (i104 >= size6) {
                                                                    obj7 = null;
                                                                    break;
                                                                }
                                                                obj7 = list6.get(i104);
                                                                int i105 = size6;
                                                                if (((LazyListMeasuredItem) obj7).index == i56) {
                                                                    break;
                                                                }
                                                                i104++;
                                                                size6 = i105;
                                                            }
                                                            lazyListMeasuredItem5 = (LazyListMeasuredItem) obj7;
                                                        } else {
                                                            list5 = list2;
                                                            lazyListMeasuredItem5 = null;
                                                        }
                                                        if (lazyListMeasuredItem5 == null) {
                                                            if (list6 == null) {
                                                                list6 = new ArrayList();
                                                            }
                                                            list6.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m111getAndMeasure0kLqBqw(j, i56));
                                                        }
                                                        if (i56 == min) {
                                                            break;
                                                        }
                                                        i56++;
                                                        i66 = i37;
                                                        list2 = list5;
                                                    }
                                                } else {
                                                    i37 = i66;
                                                    list5 = list2;
                                                    list6 = list14;
                                                }
                                                float f6 = ((lazyListMeasureResult4.viewportEndOffset - lazyListMeasuredItem8.offset) - lazyListMeasuredItem8.size) - f3;
                                                if (f6 > 0.0f) {
                                                    int i106 = lazyListMeasuredItem8.index + 1;
                                                    int i107 = 0;
                                                    while (i106 < i65 && i107 < f6) {
                                                        if (i106 <= min2) {
                                                            int size7 = arrayDeque.getSize();
                                                            int i108 = 0;
                                                            while (true) {
                                                                if (i108 >= size7) {
                                                                    i54 = i65;
                                                                    obj6 = null;
                                                                    break;
                                                                }
                                                                obj6 = arrayDeque.get(i108);
                                                                i54 = i65;
                                                                if (((LazyListMeasuredItem) obj6).index == i106) {
                                                                    break;
                                                                }
                                                                i108++;
                                                                i65 = i54;
                                                            }
                                                            lazyListMeasuredItem3 = (LazyListMeasuredItem) obj6;
                                                        } else {
                                                            i54 = i65;
                                                            if (list6 != null) {
                                                                int size8 = list6.size();
                                                                int i109 = 0;
                                                                while (true) {
                                                                    if (i109 >= size8) {
                                                                        lazyListMeasuredItem4 = 0;
                                                                        break;
                                                                    }
                                                                    lazyListMeasuredItem4 = list6.get(i109);
                                                                    if (((LazyListMeasuredItem) lazyListMeasuredItem4).index == i106) {
                                                                        break;
                                                                    }
                                                                    i109++;
                                                                }
                                                                lazyListMeasuredItem3 = lazyListMeasuredItem4;
                                                            } else {
                                                                lazyListMeasuredItem3 = null;
                                                            }
                                                        }
                                                        if (lazyListMeasuredItem3 != null) {
                                                            i106++;
                                                            i55 = lazyListMeasuredItem3.mainAxisSizeWithSpacings;
                                                        } else {
                                                            if (list6 == null) {
                                                                list6 = new ArrayList();
                                                            }
                                                            list6.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m111getAndMeasure0kLqBqw(j, i106));
                                                            i106++;
                                                            i55 = ((LazyListMeasuredItem) CollectionsKt.last(list6)).mainAxisSizeWithSpacings;
                                                        }
                                                        i107 += i55;
                                                        i65 = i54;
                                                    }
                                                }
                                                i36 = i65;
                                                if (list6 != null && ((LazyListMeasuredItem) CollectionsKt.last(list6)).index > min2) {
                                                    min2 = ((LazyListMeasuredItem) CollectionsKt.last(list6)).index;
                                                }
                                                size = list3.size();
                                                for (i38 = 0; i38 < size; i38++) {
                                                    int intValue4 = ((Number) list3.get(i38)).intValue();
                                                    if (intValue4 > min2) {
                                                        if (list6 == null) {
                                                            list6 = new ArrayList();
                                                        }
                                                        list6.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m111getAndMeasure0kLqBqw(j, intValue4));
                                                    }
                                                }
                                                list7 = list6 != null ? list8 : list6;
                                                size2 = list7.size();
                                                int i110 = i35;
                                                for (i39 = 0; i39 < size2; i39++) {
                                                    i110 = Math.max(i110, ((LazyListMeasuredItem) list7.get(i39)).crossAxisSize);
                                                }
                                                boolean z21 = !Intrinsics.areEqual(lazyListMeasuredItem6, arrayDeque.first()) && list5.isEmpty() && list7.isEmpty();
                                                if (z17) {
                                                    j2 = j7;
                                                    i40 = i34;
                                                } else {
                                                    i40 = i110;
                                                    j2 = j7;
                                                }
                                                int m718constrainWidthK40F9xA = MathKt.m718constrainWidthK40F9xA(j2, i40);
                                                if (z17) {
                                                    i110 = i34;
                                                }
                                                m717constrainHeightK40F9xA = MathKt.m717constrainHeightK40F9xA(j2, i110);
                                                int i111 = !z17 ? m717constrainHeightK40F9xA : m718constrainWidthK40F9xA;
                                                int i112 = i37;
                                                int i113 = i34;
                                                z11 = i113 >= Math.min(i111, i112);
                                                if (!z11 && i90 != 0) {
                                                    throw new IllegalStateException("non-zero itemsScrollOffset");
                                                }
                                                LazyListMeasuredItem lazyListMeasuredItem9 = lazyListMeasuredItem6;
                                                ArrayList arrayList2 = new ArrayList(list7.size() + list5.size() + arrayDeque.getSize());
                                                if (z11) {
                                                    lazyLayoutMeasureScopeImpl = lazyLayoutMeasureScopeImpl2;
                                                    i41 = i113;
                                                    z12 = z21;
                                                    j3 = j;
                                                    i42 = i36;
                                                    lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12;
                                                    i43 = i112;
                                                    i44 = m718constrainWidthK40F9xA;
                                                    int size9 = list5.size();
                                                    int i114 = i90;
                                                    int i115 = 0;
                                                    while (i115 < size9) {
                                                        List list15 = list5;
                                                        LazyListMeasuredItem lazyListMeasuredItem10 = (LazyListMeasuredItem) list15.get(i115);
                                                        i114 -= lazyListMeasuredItem10.mainAxisSizeWithSpacings;
                                                        lazyListMeasuredItem10.position(i114, i44, m717constrainHeightK40F9xA);
                                                        arrayList2.add(lazyListMeasuredItem10);
                                                        i115++;
                                                        list5 = list15;
                                                    }
                                                    int size10 = arrayDeque.getSize();
                                                    int i116 = i90;
                                                    for (int i117 = 0; i117 < size10; i117++) {
                                                        LazyListMeasuredItem lazyListMeasuredItem11 = (LazyListMeasuredItem) arrayDeque.get(i117);
                                                        lazyListMeasuredItem11.position(i116, i44, m717constrainHeightK40F9xA);
                                                        arrayList2.add(lazyListMeasuredItem11);
                                                        i116 += lazyListMeasuredItem11.mainAxisSizeWithSpacings;
                                                    }
                                                    int size11 = list7.size();
                                                    for (int i118 = 0; i118 < size11; i118++) {
                                                        LazyListMeasuredItem lazyListMeasuredItem12 = (LazyListMeasuredItem) list7.get(i118);
                                                        lazyListMeasuredItem12.position(i116, i44, m717constrainHeightK40F9xA);
                                                        arrayList2.add(lazyListMeasuredItem12);
                                                        i116 += lazyListMeasuredItem12.mainAxisSizeWithSpacings;
                                                    }
                                                } else {
                                                    if (!list5.isEmpty() || !list7.isEmpty()) {
                                                        throw new IllegalArgumentException("no extra items");
                                                    }
                                                    int size12 = arrayDeque.getSize();
                                                    int[] iArr2 = new int[size12];
                                                    int i119 = 0;
                                                    while (i119 < size12) {
                                                        if (z18) {
                                                            i52 = i113;
                                                            i53 = (size12 - i119) - 1;
                                                        } else {
                                                            i52 = i113;
                                                            i53 = i119;
                                                        }
                                                        iArr2[i119] = ((LazyListMeasuredItem) arrayDeque.get(i53)).size;
                                                        i119++;
                                                        i113 = i52;
                                                    }
                                                    int i120 = i113;
                                                    int[] iArr3 = new int[size12];
                                                    for (int i121 = 0; i121 < size12; i121++) {
                                                        iArr3[i121] = 0;
                                                    }
                                                    if (!z17) {
                                                        z12 = z21;
                                                        if (horizontal9 == null) {
                                                            throw new IllegalArgumentException("null horizontalArrangement when isVertical == false");
                                                        }
                                                        j3 = j;
                                                        i42 = i36;
                                                        lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12;
                                                        iArr = iArr3;
                                                        i41 = i120;
                                                        i51 = i111;
                                                        i43 = i112;
                                                        lazyLayoutMeasureScopeImpl = lazyLayoutMeasureScopeImpl2;
                                                        i44 = m718constrainWidthK40F9xA;
                                                        horizontal9.arrange(lazyLayoutMeasureScopeImpl2, i111, iArr2, LayoutDirection.Ltr, iArr);
                                                    } else {
                                                        if (vertical10 == null) {
                                                            throw new IllegalArgumentException("null verticalArrangement when isVertical == true");
                                                        }
                                                        z12 = z21;
                                                        vertical10.arrange(lazyLayoutMeasureScopeImpl2, i111, iArr2, iArr3);
                                                        i51 = i111;
                                                        lazyLayoutMeasureScopeImpl = lazyLayoutMeasureScopeImpl2;
                                                        j3 = j;
                                                        i42 = i36;
                                                        lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12;
                                                        i41 = i120;
                                                        iArr = iArr3;
                                                        i43 = i112;
                                                        i44 = m718constrainWidthK40F9xA;
                                                    }
                                                    IntRange indices = ArraysKt.getIndices(iArr);
                                                    if (z18) {
                                                        indices = new IntProgression(indices.last, indices.first, -indices.step);
                                                    }
                                                    int i122 = indices.first;
                                                    int i123 = indices.last;
                                                    int i124 = indices.step;
                                                    if ((i124 > 0 && i122 <= i123) || (i124 < 0 && i123 <= i122)) {
                                                        while (true) {
                                                            int i125 = iArr[i122];
                                                            LazyListMeasuredItem lazyListMeasuredItem13 = (LazyListMeasuredItem) arrayDeque.get(!z18 ? i122 : (size12 - i122) - 1);
                                                            if (z18) {
                                                                i125 = (i51 - i125) - lazyListMeasuredItem13.size;
                                                            }
                                                            lazyListMeasuredItem13.position(i125, i44, m717constrainHeightK40F9xA);
                                                            arrayList2.add(lazyListMeasuredItem13);
                                                            if (i122 == i123) {
                                                                break;
                                                            }
                                                            i122 += i124;
                                                        }
                                                    }
                                                }
                                                lazyLayoutItemAnimator.onMeasured((int) f3, i44, m717constrainHeightK40F9xA, arrayList2, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1.itemProvider.keyIndexMap, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1, z17, z10, 1, z14, i33, i41, contextScope2, graphicsContext2);
                                                if (!z10) {
                                                    long m120getMinSizeToFitDisappearingItemsYbymL2g2 = lazyLayoutItemAnimator.m120getMinSizeToFitDisappearingItemsYbymL2g();
                                                    if (!IntSize.m582equalsimpl0(m120getMinSizeToFitDisappearingItemsYbymL2g2, 0L)) {
                                                        int i126 = z17 ? m717constrainHeightK40F9xA : i44;
                                                        int m718constrainWidthK40F9xA2 = MathKt.m718constrainWidthK40F9xA(j2, Math.max(i44, (int) (m120getMinSizeToFitDisappearingItemsYbymL2g2 >> 32)));
                                                        m717constrainHeightK40F9xA = MathKt.m717constrainHeightK40F9xA(j2, Math.max(m717constrainHeightK40F9xA, (int) (m120getMinSizeToFitDisappearingItemsYbymL2g2 & 4294967295L)));
                                                        int i127 = z17 ? m717constrainHeightK40F9xA : m718constrainWidthK40F9xA2;
                                                        if (i127 != i126) {
                                                            int size13 = arrayList2.size();
                                                            for (int i128 = 0; i128 < size13; i128++) {
                                                                LazyListMeasuredItem lazyListMeasuredItem14 = (LazyListMeasuredItem) arrayList2.get(i128);
                                                                lazyListMeasuredItem14.mainAxisLayoutSize = i127;
                                                                lazyListMeasuredItem14.maxMainAxisOffset = lazyListMeasuredItem14.afterContentPadding + i127;
                                                            }
                                                        }
                                                        i45 = m718constrainWidthK40F9xA2;
                                                        if (list11.isEmpty()) {
                                                            i46 = i68;
                                                            z13 = true;
                                                            i47 = 0;
                                                            i48 = i28;
                                                            i49 = i42;
                                                            lazyListMeasuredItem = null;
                                                        } else {
                                                            int i129 = ((LazyListMeasuredItem) CollectionsKt.first((List) arrayList2)).index;
                                                            int size14 = list11.size();
                                                            int i130 = -1;
                                                            int i131 = -1;
                                                            int i132 = 0;
                                                            while (i132 < size14) {
                                                                List list16 = list11;
                                                                if (((Number) list16.get(i132)).intValue() > i129) {
                                                                    break;
                                                                }
                                                                i131 = ((Number) list16.get(i132)).intValue();
                                                                i132++;
                                                                i130 = ((Number) ((i132 < 0 || i132 > CollectionsKt__CollectionsKt.getLastIndex(list16)) ? -1 : list16.get(i132))).intValue();
                                                                list11 = list16;
                                                            }
                                                            int size15 = arrayList2.size();
                                                            int i133 = -1;
                                                            int i134 = Integer.MIN_VALUE;
                                                            int i135 = Integer.MIN_VALUE;
                                                            for (int i136 = 0; i136 < size15; i136++) {
                                                                LazyListMeasuredItem lazyListMeasuredItem15 = (LazyListMeasuredItem) arrayList2.get(i136);
                                                                int i137 = lazyListMeasuredItem15.index;
                                                                if (i137 == i131) {
                                                                    i134 = lazyListMeasuredItem15.offset;
                                                                    i133 = i136;
                                                                } else if (i137 == i130) {
                                                                    i135 = lazyListMeasuredItem15.offset;
                                                                }
                                                            }
                                                            if (i131 == -1) {
                                                                i46 = i68;
                                                                z13 = true;
                                                                lazyListMeasuredItem = null;
                                                                i47 = 0;
                                                            } else {
                                                                LazyListMeasuredItem m111getAndMeasure0kLqBqw4 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1.m111getAndMeasure0kLqBqw(j3, i131);
                                                                z13 = true;
                                                                m111getAndMeasure0kLqBqw4.nonScrollableItem = true;
                                                                if (i134 != Integer.MIN_VALUE) {
                                                                    i46 = i68;
                                                                    i50 = Math.max(i46, i134);
                                                                } else {
                                                                    i46 = i68;
                                                                    i50 = i46;
                                                                }
                                                                if (i135 != Integer.MIN_VALUE) {
                                                                    i50 = Math.min(i50, i135 - m111getAndMeasure0kLqBqw4.size);
                                                                }
                                                                m111getAndMeasure0kLqBqw4.position(i50, i45, m717constrainHeightK40F9xA);
                                                                if (i133 != -1) {
                                                                    arrayList2.set(i133, m111getAndMeasure0kLqBqw4);
                                                                    i47 = 0;
                                                                } else {
                                                                    i47 = 0;
                                                                    arrayList2.add(0, m111getAndMeasure0kLqBqw4);
                                                                }
                                                                lazyListMeasuredItem = m111getAndMeasure0kLqBqw4;
                                                            }
                                                            i48 = i28;
                                                            i49 = i42;
                                                        }
                                                        ?? r3 = (i48 >= i49 || i41 > i43) ? z13 : i47;
                                                        SubcomposeMeasureScope subcomposeMeasureScope4 = subcomposeMeasureScope3;
                                                        MeasureResult layout$1 = subcomposeMeasureScope4.layout$1(MathKt.m718constrainWidthK40F9xA(j4, i45 + i59), MathKt.m717constrainHeightK40F9xA(j4, m717constrainHeightK40F9xA + i58), emptyMap, new LazyListMeasureKt$measureLazyList$8(arrayList2, lazyListMeasuredItem, z10, lazyListState3.placementScopeInvalidator));
                                                        if (z12) {
                                                            subcomposeMeasureScope = subcomposeMeasureScope4;
                                                            arrayList = arrayList2;
                                                        } else {
                                                            ArrayList arrayList3 = new ArrayList(arrayList2.size());
                                                            int size16 = arrayList2.size();
                                                            int i138 = i47;
                                                            while (i138 < size16) {
                                                                Object obj8 = arrayList2.get(i138);
                                                                LazyListMeasuredItem lazyListMeasuredItem16 = (LazyListMeasuredItem) obj8;
                                                                int i139 = size16;
                                                                SubcomposeMeasureScope subcomposeMeasureScope5 = subcomposeMeasureScope4;
                                                                if (lazyListMeasuredItem16.index >= ((LazyListMeasuredItem) arrayDeque.first()).index) {
                                                                    if (arrayDeque.isEmpty()) {
                                                                        throw new NoSuchElementException("ArrayDeque is empty.");
                                                                    }
                                                                }
                                                                if (lazyListMeasuredItem16 != lazyListMeasuredItem) {
                                                                    i138++;
                                                                    size16 = i139;
                                                                    subcomposeMeasureScope4 = subcomposeMeasureScope5;
                                                                }
                                                                arrayList3.add(obj8);
                                                                i138++;
                                                                size16 = i139;
                                                                subcomposeMeasureScope4 = subcomposeMeasureScope5;
                                                            }
                                                            subcomposeMeasureScope = subcomposeMeasureScope4;
                                                            arrayList = arrayList3;
                                                        }
                                                        subcomposeMeasureScope2 = subcomposeMeasureScope;
                                                        lazyListState2 = lazyListState3;
                                                        lazyListMeasureResult = new LazyListMeasureResult(lazyListMeasuredItem9, i33, r3, f3, layout$1, f, z20, contextScope2, lazyLayoutMeasureScopeImpl, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1.childConstraints, arrayList, i46, i75, i49, z18, z17 ? orientation2 : orientation, i61, mo53roundToPx0680j_45);
                                                    }
                                                }
                                                i45 = i44;
                                                if (list11.isEmpty()) {
                                                }
                                                if (i48 >= i49) {
                                                }
                                                SubcomposeMeasureScope subcomposeMeasureScope42 = subcomposeMeasureScope3;
                                                MeasureResult layout$12 = subcomposeMeasureScope42.layout$1(MathKt.m718constrainWidthK40F9xA(j4, i45 + i59), MathKt.m717constrainHeightK40F9xA(j4, m717constrainHeightK40F9xA + i58), emptyMap, new LazyListMeasureKt$measureLazyList$8(arrayList2, lazyListMeasuredItem, z10, lazyListState3.placementScopeInvalidator));
                                                if (z12) {
                                                }
                                                if (z17) {
                                                }
                                                subcomposeMeasureScope2 = subcomposeMeasureScope;
                                                lazyListState2 = lazyListState3;
                                                lazyListMeasureResult = new LazyListMeasureResult(lazyListMeasuredItem9, i33, r3, f3, layout$12, f, z20, contextScope2, lazyLayoutMeasureScopeImpl, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1.childConstraints, arrayList, i46, i75, i49, z18, z17 ? orientation2 : orientation, i61, mo53roundToPx0680j_45);
                                            }
                                        }
                                        i36 = i65;
                                        i37 = i66;
                                        z10 = isLookingAhead;
                                        list5 = list2;
                                        list6 = list4;
                                        if (list6 != null) {
                                            min2 = ((LazyListMeasuredItem) CollectionsKt.last(list6)).index;
                                        }
                                        size = list3.size();
                                        while (i38 < size) {
                                        }
                                        if (list6 != null) {
                                        }
                                        size2 = list7.size();
                                        int i1102 = i35;
                                        while (i39 < size2) {
                                        }
                                        if (Intrinsics.areEqual(lazyListMeasuredItem6, arrayDeque.first())) {
                                        }
                                        if (z17) {
                                        }
                                        int m718constrainWidthK40F9xA3 = MathKt.m718constrainWidthK40F9xA(j2, i40);
                                        if (z17) {
                                        }
                                        m717constrainHeightK40F9xA = MathKt.m717constrainHeightK40F9xA(j2, i1102);
                                        if (!z17) {
                                        }
                                        int i1122 = i37;
                                        int i1132 = i34;
                                        if (i1132 >= Math.min(i111, i1122)) {
                                        }
                                        if (!z11) {
                                        }
                                        LazyListMeasuredItem lazyListMeasuredItem92 = lazyListMeasuredItem6;
                                        ArrayList arrayList22 = new ArrayList(list7.size() + list5.size() + arrayDeque.getSize());
                                        if (z11) {
                                        }
                                        lazyLayoutItemAnimator.onMeasured((int) f3, i44, m717constrainHeightK40F9xA, arrayList22, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1.itemProvider.keyIndexMap, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1, z17, z10, 1, z14, i33, i41, contextScope2, graphicsContext2);
                                        if (!z10) {
                                        }
                                        i45 = i44;
                                        if (list11.isEmpty()) {
                                        }
                                        if (i48 >= i49) {
                                        }
                                        SubcomposeMeasureScope subcomposeMeasureScope422 = subcomposeMeasureScope3;
                                        MeasureResult layout$122 = subcomposeMeasureScope422.layout$1(MathKt.m718constrainWidthK40F9xA(j4, i45 + i59), MathKt.m717constrainHeightK40F9xA(j4, m717constrainHeightK40F9xA + i58), emptyMap, new LazyListMeasureKt$measureLazyList$8(arrayList22, lazyListMeasuredItem, z10, lazyListState3.placementScopeInvalidator));
                                        if (z12) {
                                        }
                                        if (z17) {
                                        }
                                        subcomposeMeasureScope2 = subcomposeMeasureScope;
                                        lazyListState2 = lazyListState3;
                                        lazyListMeasureResult = new LazyListMeasureResult(lazyListMeasuredItem92, i33, r3, f3, layout$122, f, z20, contextScope2, lazyLayoutMeasureScopeImpl, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1.childConstraints, arrayList, i46, i75, i49, z18, z17 ? orientation2 : orientation, i61, mo53roundToPx0680j_45);
                                    }
                                    lazyListState2.applyMeasureResult$foundation_release(lazyListMeasureResult, subcomposeMeasureScope2.isLookingAhead(), false);
                                    return lazyListMeasureResult;
                                } catch (Throwable th) {
                                    SnapshotIdSetKt.restoreNonObservable(currentThreadSnapshot, makeCurrentNonObservable, readObserver);
                                    throw th;
                                }
                            }
                        };
                        composerImpl2 = composerImpl;
                        composerImpl2.updateRememberedValue(obj3);
                        rememberedValue4 = obj3;
                    } else {
                        vertical6 = vertical9;
                        horizontal3 = horizontal8;
                        horizontal4 = horizontal7;
                        vertical7 = vertical5;
                        obj2 = obj;
                        i15 = 0;
                        composerImpl2 = composerImpl;
                        i13 = i23;
                        i16 = i7;
                        i14 = 512;
                    }
                    Function2 function2 = (Function2) rememberedValue4;
                    Orientation orientation = z2 ? Orientation.Vertical : Orientation.Horizontal;
                    Modifier lazyLayoutSemantics = LazyLayoutKt.lazyLayoutSemantics(modifier.then(lazyListState.remeasurementModifier).then(lazyListState.awaitLayoutModifier), kProperty0, lazyLayoutSemanticState, orientation, z3, z);
                    int i27 = i20 | ((i16 >> 18) & 112);
                    int i28 = i15;
                    z7 = ((((i27 & 14) ^ 6) <= 4 && composerImpl2.changed(lazyListState)) || (i27 & 6) == 4) | (((i27 & 112) ^ 48) <= 32 && composerImpl2.changed(i28));
                    rememberedValue5 = composerImpl.rememberedValue();
                    if (!z7 || rememberedValue5 == obj2) {
                        rememberedValue5 = new LazyListBeyondBoundsState(lazyListState, i28);
                        composerImpl2.updateRememberedValue(rememberedValue5);
                    }
                    LazyLayoutKt.LazyLayout(kProperty0, ImageKt.scrollingContainer(LazyLayoutKt.lazyLayoutBeyondBoundsModifier(lazyLayoutSemantics, (LazyListBeyondBoundsState) rememberedValue5, lazyListState.beyondBoundsInfo, z, (LayoutDirection) composerImpl2.consume(CompositionLocalsKt.LocalLayoutDirection), orientation, z3, composerImpl, i14 | i13 | (i16 & 3670016)).then(lazyListState.itemAnimator.modifier), lazyListState, orientation, z3, z, defaultFlingBehavior, lazyListState.internalInteractionSource, composerImpl), lazyListState.prefetchState, function2, composerImpl, 0);
                    i17 = i28;
                    horizontal5 = horizontal4;
                    vertical8 = vertical7;
                    horizontal6 = horizontal3;
                }
                z6 = true;
                changed = z9 | z6 | composerImpl.changed(graphicsContext) | composerImpl.changed(z8);
                rememberedValue4 = composerImpl.rememberedValue();
                final int i262 = 0;
                if (changed) {
                }
                i13 = i23;
                vertical6 = vertical9;
                vertical7 = vertical5;
                horizontal3 = horizontal8;
                i14 = 512;
                horizontal4 = horizontal7;
                obj2 = obj;
                i15 = 0;
                i16 = i7;
                Object obj32 = new Function2() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:398:0x09db, code lost:
                    
                        if (r12.index > ((androidx.compose.foundation.lazy.LazyListMeasuredItem) r7.elementData[r7.positiveMod(kotlin.collections.CollectionsKt__CollectionsKt.getLastIndex(r7) + r7.head)]).index) goto L462;
                     */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:254:0x065c  */
                    /* JADX WARN: Removed duplicated region for block: B:264:0x067b  */
                    /* JADX WARN: Removed duplicated region for block: B:267:0x0688 A[LOOP:15: B:266:0x0686->B:267:0x0688, LOOP_END] */
                    /* JADX WARN: Removed duplicated region for block: B:277:0x06b2  */
                    /* JADX WARN: Removed duplicated region for block: B:280:0x06c0  */
                    /* JADX WARN: Removed duplicated region for block: B:283:0x06c8  */
                    /* JADX WARN: Removed duplicated region for block: B:287:0x06d6  */
                    /* JADX WARN: Removed duplicated region for block: B:295:0x0701  */
                    /* JADX WARN: Removed duplicated region for block: B:335:0x0868  */
                    /* JADX WARN: Removed duplicated region for block: B:350:0x08b6  */
                    /* JADX WARN: Removed duplicated region for block: B:381:0x0967  */
                    /* JADX WARN: Removed duplicated region for block: B:386:0x0992  */
                    /* JADX WARN: Removed duplicated region for block: B:388:0x09f8  */
                    /* JADX WARN: Removed duplicated region for block: B:390:0x09fb  */
                    /* JADX WARN: Removed duplicated region for block: B:391:0x0996  */
                    /* JADX WARN: Removed duplicated region for block: B:422:0x095c  */
                    /* JADX WARN: Removed duplicated region for block: B:438:0x07e3  */
                    /* JADX WARN: Removed duplicated region for block: B:450:0x06d8  */
                    /* JADX WARN: Removed duplicated region for block: B:451:0x06cc  */
                    /* JADX WARN: Removed duplicated region for block: B:452:0x06b6  */
                    /* JADX WARN: Removed duplicated region for block: B:454:0x067e  */
                    /* JADX WARN: Type inference failed for: r2v81, types: [kotlin.ranges.IntProgression] */
                    /* JADX WARN: Type inference failed for: r3v19 */
                    /* JADX WARN: Type inference failed for: r3v20, types: [boolean] */
                    /* JADX WARN: Type inference failed for: r3v21 */
                    /* JADX WARN: Type inference failed for: r6v33, types: [java.lang.Object, java.util.Collection, java.util.List] */
                    /* JADX WARN: Type inference failed for: r6v36 */
                    /* JADX WARN: Type inference failed for: r6v37 */
                    /* JADX WARN: Type inference failed for: r6v38, types: [java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function2
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object invoke(Object obj4, Object obj5) {
                        float mo71getSpacingD9Ej5fM;
                        long IntOffset;
                        List list;
                        int i272;
                        long j;
                        int i282;
                        int i29;
                        int i30;
                        int i31;
                        int i32;
                        int i33;
                        float f;
                        List list2;
                        List list3;
                        int i34;
                        int i35;
                        List list4;
                        int i36;
                        int i37;
                        boolean z10;
                        List list5;
                        List list6;
                        int size;
                        int i38;
                        List list7;
                        int size2;
                        int i39;
                        long j2;
                        int i40;
                        int m717constrainHeightK40F9xA;
                        boolean z11;
                        LazyLayoutMeasureScopeImpl lazyLayoutMeasureScopeImpl;
                        int i41;
                        boolean z12;
                        long j3;
                        int i42;
                        LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1;
                        int i43;
                        int i44;
                        int i45;
                        int i46;
                        boolean z13;
                        int i47;
                        int i48;
                        int i49;
                        LazyListMeasuredItem lazyListMeasuredItem;
                        SubcomposeMeasureScope subcomposeMeasureScope;
                        ArrayList arrayList;
                        LazyListMeasureResult lazyListMeasureResult;
                        SubcomposeMeasureScope subcomposeMeasureScope2;
                        LazyListState lazyListState2;
                        int i50;
                        int[] iArr;
                        int i51;
                        int i52;
                        int i53;
                        LazyListMeasuredItem lazyListMeasuredItem2;
                        int i54;
                        LazyListMeasuredItem lazyListMeasuredItem3;
                        LazyListMeasuredItem lazyListMeasuredItem4;
                        int i55;
                        Object obj6;
                        int min;
                        int i56;
                        LazyListMeasuredItem lazyListMeasuredItem5;
                        Object obj7;
                        int i57;
                        LazyLayoutMeasureScopeImpl lazyLayoutMeasureScopeImpl2 = (LazyLayoutMeasureScopeImpl) obj4;
                        long j4 = ((Constraints) obj5).value;
                        LazyListState lazyListState3 = LazyListState.this;
                        lazyListState3.measurementScopeInvalidator.getValue();
                        boolean z14 = lazyListState3.hasLookaheadPassOccurred || lazyLayoutMeasureScopeImpl2.subcomposeMeasureScope.isLookingAhead();
                        Orientation orientation2 = Orientation.Horizontal;
                        Orientation orientation22 = Orientation.Vertical;
                        boolean z15 = z2;
                        ImageKt.m36checkScrollableContainerConstraintsK40F9xA(j4, z15 ? orientation22 : orientation2);
                        PaddingValues paddingValues2 = paddingValues;
                        int mo53roundToPx0680j_4 = z15 ? lazyLayoutMeasureScopeImpl2.subcomposeMeasureScope.mo53roundToPx0680j_4(paddingValues2.mo83calculateLeftPaddingu2uoSUM(lazyLayoutMeasureScopeImpl2.subcomposeMeasureScope.getLayoutDirection())) : lazyLayoutMeasureScopeImpl2.subcomposeMeasureScope.mo53roundToPx0680j_4(OffsetKt.calculateStartPadding(paddingValues2, lazyLayoutMeasureScopeImpl2.subcomposeMeasureScope.getLayoutDirection()));
                        int mo53roundToPx0680j_42 = z15 ? lazyLayoutMeasureScopeImpl2.subcomposeMeasureScope.mo53roundToPx0680j_4(paddingValues2.mo84calculateRightPaddingu2uoSUM(lazyLayoutMeasureScopeImpl2.subcomposeMeasureScope.getLayoutDirection())) : lazyLayoutMeasureScopeImpl2.subcomposeMeasureScope.mo53roundToPx0680j_4(OffsetKt.calculateEndPadding(paddingValues2, lazyLayoutMeasureScopeImpl2.subcomposeMeasureScope.getLayoutDirection()));
                        int mo53roundToPx0680j_43 = lazyLayoutMeasureScopeImpl2.subcomposeMeasureScope.mo53roundToPx0680j_4(paddingValues2.mo85calculateTopPaddingD9Ej5fM());
                        float mo82calculateBottomPaddingD9Ej5fM = paddingValues2.mo82calculateBottomPaddingD9Ej5fM();
                        SubcomposeMeasureScope subcomposeMeasureScope3 = lazyLayoutMeasureScopeImpl2.subcomposeMeasureScope;
                        int mo53roundToPx0680j_44 = subcomposeMeasureScope3.mo53roundToPx0680j_4(mo82calculateBottomPaddingD9Ej5fM);
                        int i58 = mo53roundToPx0680j_43 + mo53roundToPx0680j_44;
                        int i59 = mo53roundToPx0680j_4 + mo53roundToPx0680j_42;
                        int i60 = z15 ? i58 : i59;
                        boolean z16 = z;
                        if (z15 && !z16) {
                            mo53roundToPx0680j_42 = mo53roundToPx0680j_43;
                        } else if (z15 && z16) {
                            mo53roundToPx0680j_42 = mo53roundToPx0680j_44;
                        } else if (!z15 && !z16) {
                            mo53roundToPx0680j_42 = mo53roundToPx0680j_4;
                        }
                        int i61 = i60 - mo53roundToPx0680j_42;
                        long m722offsetNN6EwU = MathKt.m722offsetNN6EwU(-i59, -i58, j4);
                        LazyListItemProviderImpl lazyListItemProviderImpl = (LazyListItemProviderImpl) kProperty0.invoke();
                        LazyItemScopeImpl lazyItemScopeImpl2 = lazyListItemProviderImpl.itemScope;
                        int m565getMaxWidthimpl = Constraints.m565getMaxWidthimpl(m722offsetNN6EwU);
                        int i62 = mo53roundToPx0680j_42;
                        int m564getMaxHeightimpl = Constraints.m564getMaxHeightimpl(m722offsetNN6EwU);
                        lazyItemScopeImpl2.maxWidthState.setIntValue(m565getMaxWidthimpl);
                        lazyItemScopeImpl2.maxHeightState.setIntValue(m564getMaxHeightimpl);
                        Arrangement.Horizontal horizontal9 = horizontal3;
                        Arrangement.Vertical vertical10 = vertical7;
                        if (z15) {
                            if (vertical10 == null) {
                                throw new IllegalArgumentException("null verticalArrangement when isVertical == true");
                            }
                            mo71getSpacingD9Ej5fM = vertical10.mo71getSpacingD9Ej5fM();
                        } else {
                            if (horizontal9 == null) {
                                throw new IllegalArgumentException("null horizontalAlignment when isVertical == false");
                            }
                            mo71getSpacingD9Ej5fM = horizontal9.mo71getSpacingD9Ej5fM();
                        }
                        int mo53roundToPx0680j_45 = subcomposeMeasureScope3.mo53roundToPx0680j_4(mo71getSpacingD9Ej5fM);
                        LazyListIntervalContent lazyListIntervalContent = lazyListItemProviderImpl.intervalContent;
                        int i63 = lazyListIntervalContent.getIntervals$1().limit;
                        int m564getMaxHeightimpl2 = z15 ? Constraints.m564getMaxHeightimpl(j4) - i58 : Constraints.m565getMaxWidthimpl(j4) - i59;
                        if (!z16 || m564getMaxHeightimpl2 > 0) {
                            IntOffset = TsUtil.IntOffset(mo53roundToPx0680j_4, mo53roundToPx0680j_43);
                        } else {
                            if (!z15) {
                                mo53roundToPx0680j_4 += m564getMaxHeightimpl2;
                            }
                            if (z15) {
                                mo53roundToPx0680j_43 += m564getMaxHeightimpl2;
                            }
                            IntOffset = TsUtil.IntOffset(mo53roundToPx0680j_4, mo53roundToPx0680j_43);
                        }
                        LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12 = new LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1(m722offsetNN6EwU, z2, lazyListItemProviderImpl, lazyLayoutMeasureScopeImpl2, i63, mo53roundToPx0680j_45, horizontal4, vertical6, z, i62, i61, IntOffset, LazyListState.this);
                        Snapshot currentThreadSnapshot = SnapshotIdSetKt.getCurrentThreadSnapshot();
                        Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
                        Snapshot makeCurrentNonObservable = SnapshotIdSetKt.makeCurrentNonObservable(currentThreadSnapshot);
                        try {
                            LazyListScrollPosition lazyListScrollPosition = lazyListState3.scrollPosition;
                            int intValue = lazyListScrollPosition.index$delegate.getIntValue();
                            int findIndexByKey = LazyLayoutKt.findIndexByKey(intValue, lazyListItemProviderImpl, lazyListScrollPosition.lastKnownFirstItemKey);
                            if (intValue != findIndexByKey) {
                                lazyListScrollPosition.index$delegate.setIntValue(findIndexByKey);
                                lazyListScrollPosition.nearestRangeState.update(intValue);
                            }
                            int intValue2 = lazyListScrollPosition.scrollOffset$delegate.getIntValue();
                            SnapshotIdSetKt.restoreNonObservable(currentThreadSnapshot, makeCurrentNonObservable, readObserver);
                            List calculateLazyLayoutPinnedIndices = LazyLayoutKt.calculateLazyLayoutPinnedIndices(lazyListItemProviderImpl, lazyListState3.pinnedItems, lazyListState3.beyondBoundsInfo);
                            float floatValue = (subcomposeMeasureScope3.isLookingAhead() || !z14) ? lazyListState3.scrollToBeConsumed : ((Number) lazyListState3._scrollDeltaBetweenPasses.value$delegate.getValue()).floatValue();
                            List list8 = EmptyList.INSTANCE;
                            if (z8) {
                                List list9 = lazyListIntervalContent._headerIndexes;
                                if (list9 == null) {
                                    list9 = list8;
                                }
                                list = list9;
                            } else {
                                list = list8;
                            }
                            boolean isLookingAhead = subcomposeMeasureScope3.isLookingAhead();
                            LazyListMeasureResult lazyListMeasureResult2 = lazyListState3.postLookaheadLayoutInfo;
                            if (i62 < 0) {
                                throw new IllegalArgumentException("invalid beforeContentPadding");
                            }
                            if (i61 < 0) {
                                throw new IllegalArgumentException("invalid afterContentPadding");
                            }
                            EmptyMap emptyMap = EmptyMap.INSTANCE;
                            ContextScope contextScope2 = contextScope;
                            LazyLayoutItemAnimator lazyLayoutItemAnimator = lazyListState3.itemAnimator;
                            boolean z17 = z2;
                            float f2 = floatValue;
                            boolean z18 = z;
                            int i64 = intValue2;
                            GraphicsContext graphicsContext2 = graphicsContext;
                            List list10 = calculateLazyLayoutPinnedIndices;
                            int i65 = i63;
                            if (i65 <= 0) {
                                int m567getMinWidthimpl = Constraints.m567getMinWidthimpl(m722offsetNN6EwU);
                                int m566getMinHeightimpl = Constraints.m566getMinHeightimpl(m722offsetNN6EwU);
                                lazyLayoutItemAnimator.onMeasured(0, m567getMinWidthimpl, m566getMinHeightimpl, new ArrayList(), lazyListItemProviderImpl.keyIndexMap, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12, z17, isLookingAhead, 1, z14, 0, 0, contextScope2, graphicsContext2);
                                if (!isLookingAhead) {
                                    long m120getMinSizeToFitDisappearingItemsYbymL2g = lazyLayoutItemAnimator.m120getMinSizeToFitDisappearingItemsYbymL2g();
                                    if (!IntSize.m582equalsimpl0(m120getMinSizeToFitDisappearingItemsYbymL2g, 0L)) {
                                        m567getMinWidthimpl = MathKt.m718constrainWidthK40F9xA(m722offsetNN6EwU, (int) (m120getMinSizeToFitDisappearingItemsYbymL2g >> 32));
                                        m566getMinHeightimpl = MathKt.m717constrainHeightK40F9xA(m722offsetNN6EwU, (int) (m120getMinSizeToFitDisappearingItemsYbymL2g & 4294967295L));
                                    }
                                }
                                lazyListMeasureResult = new LazyListMeasureResult(null, 0, false, 0.0f, subcomposeMeasureScope3.layout$1(MathKt.m718constrainWidthK40F9xA(j4, m567getMinWidthimpl + i59), MathKt.m717constrainHeightK40F9xA(j4, m566getMinHeightimpl + i58), emptyMap, LazyListState$Companion$Saver$2.INSTANCE$1), 0.0f, false, contextScope2, lazyLayoutMeasureScopeImpl2, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.childConstraints, list8, -i62, m564getMaxHeightimpl2 + i61, 0, z18, z17 ? orientation22 : orientation2, i61, mo53roundToPx0680j_45);
                                lazyListState2 = lazyListState3;
                                subcomposeMeasureScope2 = subcomposeMeasureScope3;
                            } else {
                                long j5 = m722offsetNN6EwU;
                                int i66 = m564getMaxHeightimpl2;
                                if (findIndexByKey >= i65) {
                                    findIndexByKey = i65 - 1;
                                    i64 = 0;
                                }
                                int round = Math.round(f2);
                                int i67 = i64 - round;
                                if (findIndexByKey != 0 || i67 >= 0) {
                                    i272 = findIndexByKey;
                                } else {
                                    round += i67;
                                    i272 = findIndexByKey;
                                    i67 = 0;
                                }
                                ArrayDeque arrayDeque = new ArrayDeque();
                                List list11 = list;
                                int i68 = -i62;
                                int i69 = i68 + (mo53roundToPx0680j_45 < 0 ? mo53roundToPx0680j_45 : 0);
                                int i70 = i67 + i69;
                                int i71 = 0;
                                while (true) {
                                    j = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.childConstraints;
                                    if (i70 >= 0 || i272 <= 0) {
                                        break;
                                    }
                                    long j6 = j5;
                                    int i72 = i272 - 1;
                                    LazyListMeasuredItem m111getAndMeasure0kLqBqw = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m111getAndMeasure0kLqBqw(j, i72);
                                    arrayDeque.add(0, m111getAndMeasure0kLqBqw);
                                    i71 = Math.max(i71, m111getAndMeasure0kLqBqw.crossAxisSize);
                                    i70 += m111getAndMeasure0kLqBqw.mainAxisSizeWithSpacings;
                                    i272 = i72;
                                    j5 = j6;
                                }
                                long j7 = j5;
                                if (i70 < i69) {
                                    round += i70;
                                    i70 = i69;
                                }
                                int i73 = round;
                                int i74 = i70 - i69;
                                int i75 = i66 + i61;
                                int i76 = i71;
                                int i77 = i75 >= 0 ? i75 : 0;
                                int i78 = -i74;
                                int i79 = i74;
                                int i80 = i272;
                                int i81 = 0;
                                boolean z19 = false;
                                while (i81 < arrayDeque.size) {
                                    if (i78 >= i77) {
                                        arrayDeque.removeAt(i81);
                                        z19 = true;
                                    } else {
                                        i80++;
                                        i78 += ((LazyListMeasuredItem) arrayDeque.get(i81)).mainAxisSizeWithSpacings;
                                        i81++;
                                    }
                                }
                                int i82 = i78;
                                int i83 = i76;
                                boolean z20 = z19;
                                int i84 = i80;
                                while (i84 < i65 && (i82 < i77 || i82 <= 0 || arrayDeque.isEmpty())) {
                                    int i85 = i77;
                                    LazyListMeasuredItem m111getAndMeasure0kLqBqw2 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m111getAndMeasure0kLqBqw(j, i84);
                                    LazyListMeasureResult lazyListMeasureResult3 = lazyListMeasureResult2;
                                    int i86 = m111getAndMeasure0kLqBqw2.mainAxisSizeWithSpacings;
                                    i82 += i86;
                                    if (i82 <= i69) {
                                        i57 = i69;
                                        if (i84 != i65 - 1) {
                                            i79 -= i86;
                                            i272 = i84 + 1;
                                            z20 = true;
                                            i84++;
                                            i77 = i85;
                                            lazyListMeasureResult2 = lazyListMeasureResult3;
                                            i69 = i57;
                                        }
                                    } else {
                                        i57 = i69;
                                    }
                                    int max = Math.max(i83, m111getAndMeasure0kLqBqw2.crossAxisSize);
                                    arrayDeque.addLast(m111getAndMeasure0kLqBqw2);
                                    i83 = max;
                                    i84++;
                                    i77 = i85;
                                    lazyListMeasureResult2 = lazyListMeasureResult3;
                                    i69 = i57;
                                }
                                LazyListMeasureResult lazyListMeasureResult4 = lazyListMeasureResult2;
                                if (i82 < i66) {
                                    int i87 = i66 - i82;
                                    i82 += i87;
                                    i29 = i83;
                                    i31 = i79 - i87;
                                    while (i31 < i62 && i272 > 0) {
                                        int i88 = i272 - 1;
                                        int i89 = i84;
                                        LazyListMeasuredItem m111getAndMeasure0kLqBqw3 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m111getAndMeasure0kLqBqw(j, i88);
                                        arrayDeque.add(0, m111getAndMeasure0kLqBqw3);
                                        i29 = Math.max(i29, m111getAndMeasure0kLqBqw3.crossAxisSize);
                                        i31 += m111getAndMeasure0kLqBqw3.mainAxisSizeWithSpacings;
                                        i272 = i88;
                                        i84 = i89;
                                    }
                                    i282 = i84;
                                    i30 = i87 + i73;
                                    if (i31 < 0) {
                                        i30 += i31;
                                        i82 += i31;
                                        i31 = 0;
                                    }
                                } else {
                                    i282 = i84;
                                    i29 = i83;
                                    i30 = i73;
                                    i31 = i79;
                                }
                                float f3 = (Integer.signum(Math.round(f2)) != Integer.signum(i30) || Math.abs(Math.round(f2)) < Math.abs(i30)) ? f2 : i30;
                                float f4 = f2 - f3;
                                float f5 = (!isLookingAhead || i30 <= i73 || f4 > 0.0f) ? 0.0f : (i30 - i73) + f4;
                                if (i31 < 0) {
                                    throw new IllegalArgumentException("negative currentFirstItemScrollOffset");
                                }
                                int i90 = -i31;
                                LazyListMeasuredItem lazyListMeasuredItem6 = (LazyListMeasuredItem) arrayDeque.first();
                                if (i62 > 0 || mo53roundToPx0680j_45 < 0) {
                                    int i91 = arrayDeque.size;
                                    LazyListMeasuredItem lazyListMeasuredItem7 = lazyListMeasuredItem6;
                                    int i92 = i31;
                                    int i93 = 0;
                                    while (true) {
                                        if (i93 >= i91) {
                                            i32 = i29;
                                            break;
                                        }
                                        i32 = i29;
                                        int i94 = ((LazyListMeasuredItem) arrayDeque.get(i93)).mainAxisSizeWithSpacings;
                                        if (i92 == 0 || i94 > i92) {
                                            break;
                                        }
                                        int i95 = i91;
                                        if (i93 == CollectionsKt__CollectionsKt.getLastIndex(arrayDeque)) {
                                            break;
                                        }
                                        i92 -= i94;
                                        i93++;
                                        lazyListMeasuredItem7 = (LazyListMeasuredItem) arrayDeque.get(i93);
                                        i91 = i95;
                                        i29 = i32;
                                    }
                                    i33 = i92;
                                    lazyListMeasuredItem6 = lazyListMeasuredItem7;
                                } else {
                                    i32 = i29;
                                    i33 = i31;
                                }
                                int i96 = i262;
                                int max2 = Math.max(0, i272 - i96);
                                int i97 = i272 - 1;
                                if (max2 <= i97) {
                                    List list12 = null;
                                    while (true) {
                                        if (list12 == null) {
                                            list12 = new ArrayList();
                                        }
                                        f = f5;
                                        list2 = list12;
                                        list2.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m111getAndMeasure0kLqBqw(j, i97));
                                        if (i97 == max2) {
                                            break;
                                        }
                                        i97--;
                                        list12 = list2;
                                        f5 = f;
                                    }
                                } else {
                                    f = f5;
                                    list2 = null;
                                }
                                int size3 = list10.size() - 1;
                                if (size3 >= 0) {
                                    while (true) {
                                        int i98 = size3 - 1;
                                        list3 = list10;
                                        int intValue3 = ((Number) list3.get(size3)).intValue();
                                        if (intValue3 < max2) {
                                            if (list2 == null) {
                                                list2 = new ArrayList();
                                            }
                                            list2.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m111getAndMeasure0kLqBqw(j, intValue3));
                                        }
                                        if (i98 < 0) {
                                            break;
                                        }
                                        list10 = list3;
                                        size3 = i98;
                                    }
                                } else {
                                    list3 = list10;
                                }
                                if (list2 == null) {
                                    list2 = list8;
                                }
                                int i99 = i32;
                                int i100 = 0;
                                for (int size4 = list2.size(); i100 < size4; size4 = size4) {
                                    i99 = Math.max(i99, ((LazyListMeasuredItem) list2.get(i100)).crossAxisSize);
                                    i100++;
                                }
                                int i101 = ((LazyListMeasuredItem) CollectionsKt.last(arrayDeque)).index + i96;
                                int i102 = i65 - 1;
                                int min2 = Math.min(i101, i102);
                                int i103 = ((LazyListMeasuredItem) CollectionsKt.last(arrayDeque)).index + 1;
                                if (i103 <= min2) {
                                    List list13 = null;
                                    while (true) {
                                        if (list13 == null) {
                                            list13 = new ArrayList();
                                        }
                                        i34 = i82;
                                        i35 = i99;
                                        list4 = list13;
                                        list4.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m111getAndMeasure0kLqBqw(j, i103));
                                        if (i103 == min2) {
                                            break;
                                        }
                                        i103++;
                                        list13 = list4;
                                        i99 = i35;
                                        i82 = i34;
                                    }
                                } else {
                                    i34 = i82;
                                    i35 = i99;
                                    list4 = null;
                                }
                                if (isLookingAhead && lazyListMeasureResult4 != null) {
                                    ?? r6 = lazyListMeasureResult4.visibleItemsInfo;
                                    if (!r6.isEmpty()) {
                                        z10 = isLookingAhead;
                                        List list14 = list4;
                                        for (int size5 = r6.size() - 1; -1 < size5; size5--) {
                                            if (((LazyListMeasuredItem) r6.get(size5)).index > min2 && (size5 == 0 || ((LazyListMeasuredItem) r6.get(size5 - 1)).index <= min2)) {
                                                lazyListMeasuredItem2 = (LazyListMeasuredItem) r6.get(size5);
                                                break;
                                            }
                                        }
                                        lazyListMeasuredItem2 = null;
                                        LazyListMeasuredItem lazyListMeasuredItem8 = (LazyListMeasuredItem) CollectionsKt.last(r6);
                                        if (lazyListMeasuredItem2 != null && (i56 = lazyListMeasuredItem2.index) <= (min = Math.min(lazyListMeasuredItem8.index, i102))) {
                                            list6 = list14;
                                            while (true) {
                                                i37 = i66;
                                                if (list6 != null) {
                                                    int size6 = list6.size();
                                                    list5 = list2;
                                                    int i104 = 0;
                                                    while (true) {
                                                        if (i104 >= size6) {
                                                            obj7 = null;
                                                            break;
                                                        }
                                                        obj7 = list6.get(i104);
                                                        int i105 = size6;
                                                        if (((LazyListMeasuredItem) obj7).index == i56) {
                                                            break;
                                                        }
                                                        i104++;
                                                        size6 = i105;
                                                    }
                                                    lazyListMeasuredItem5 = (LazyListMeasuredItem) obj7;
                                                } else {
                                                    list5 = list2;
                                                    lazyListMeasuredItem5 = null;
                                                }
                                                if (lazyListMeasuredItem5 == null) {
                                                    if (list6 == null) {
                                                        list6 = new ArrayList();
                                                    }
                                                    list6.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m111getAndMeasure0kLqBqw(j, i56));
                                                }
                                                if (i56 == min) {
                                                    break;
                                                }
                                                i56++;
                                                i66 = i37;
                                                list2 = list5;
                                            }
                                        } else {
                                            i37 = i66;
                                            list5 = list2;
                                            list6 = list14;
                                        }
                                        float f6 = ((lazyListMeasureResult4.viewportEndOffset - lazyListMeasuredItem8.offset) - lazyListMeasuredItem8.size) - f3;
                                        if (f6 > 0.0f) {
                                            int i106 = lazyListMeasuredItem8.index + 1;
                                            int i107 = 0;
                                            while (i106 < i65 && i107 < f6) {
                                                if (i106 <= min2) {
                                                    int size7 = arrayDeque.getSize();
                                                    int i108 = 0;
                                                    while (true) {
                                                        if (i108 >= size7) {
                                                            i54 = i65;
                                                            obj6 = null;
                                                            break;
                                                        }
                                                        obj6 = arrayDeque.get(i108);
                                                        i54 = i65;
                                                        if (((LazyListMeasuredItem) obj6).index == i106) {
                                                            break;
                                                        }
                                                        i108++;
                                                        i65 = i54;
                                                    }
                                                    lazyListMeasuredItem3 = (LazyListMeasuredItem) obj6;
                                                } else {
                                                    i54 = i65;
                                                    if (list6 != null) {
                                                        int size8 = list6.size();
                                                        int i109 = 0;
                                                        while (true) {
                                                            if (i109 >= size8) {
                                                                lazyListMeasuredItem4 = 0;
                                                                break;
                                                            }
                                                            lazyListMeasuredItem4 = list6.get(i109);
                                                            if (((LazyListMeasuredItem) lazyListMeasuredItem4).index == i106) {
                                                                break;
                                                            }
                                                            i109++;
                                                        }
                                                        lazyListMeasuredItem3 = lazyListMeasuredItem4;
                                                    } else {
                                                        lazyListMeasuredItem3 = null;
                                                    }
                                                }
                                                if (lazyListMeasuredItem3 != null) {
                                                    i106++;
                                                    i55 = lazyListMeasuredItem3.mainAxisSizeWithSpacings;
                                                } else {
                                                    if (list6 == null) {
                                                        list6 = new ArrayList();
                                                    }
                                                    list6.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m111getAndMeasure0kLqBqw(j, i106));
                                                    i106++;
                                                    i55 = ((LazyListMeasuredItem) CollectionsKt.last(list6)).mainAxisSizeWithSpacings;
                                                }
                                                i107 += i55;
                                                i65 = i54;
                                            }
                                        }
                                        i36 = i65;
                                        if (list6 != null && ((LazyListMeasuredItem) CollectionsKt.last(list6)).index > min2) {
                                            min2 = ((LazyListMeasuredItem) CollectionsKt.last(list6)).index;
                                        }
                                        size = list3.size();
                                        for (i38 = 0; i38 < size; i38++) {
                                            int intValue4 = ((Number) list3.get(i38)).intValue();
                                            if (intValue4 > min2) {
                                                if (list6 == null) {
                                                    list6 = new ArrayList();
                                                }
                                                list6.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m111getAndMeasure0kLqBqw(j, intValue4));
                                            }
                                        }
                                        list7 = list6 != null ? list8 : list6;
                                        size2 = list7.size();
                                        int i1102 = i35;
                                        for (i39 = 0; i39 < size2; i39++) {
                                            i1102 = Math.max(i1102, ((LazyListMeasuredItem) list7.get(i39)).crossAxisSize);
                                        }
                                        boolean z21 = !Intrinsics.areEqual(lazyListMeasuredItem6, arrayDeque.first()) && list5.isEmpty() && list7.isEmpty();
                                        if (z17) {
                                            j2 = j7;
                                            i40 = i34;
                                        } else {
                                            i40 = i1102;
                                            j2 = j7;
                                        }
                                        int m718constrainWidthK40F9xA3 = MathKt.m718constrainWidthK40F9xA(j2, i40);
                                        if (z17) {
                                            i1102 = i34;
                                        }
                                        m717constrainHeightK40F9xA = MathKt.m717constrainHeightK40F9xA(j2, i1102);
                                        int i111 = !z17 ? m717constrainHeightK40F9xA : m718constrainWidthK40F9xA3;
                                        int i1122 = i37;
                                        int i1132 = i34;
                                        z11 = i1132 >= Math.min(i111, i1122);
                                        if (!z11 && i90 != 0) {
                                            throw new IllegalStateException("non-zero itemsScrollOffset");
                                        }
                                        LazyListMeasuredItem lazyListMeasuredItem92 = lazyListMeasuredItem6;
                                        ArrayList arrayList22 = new ArrayList(list7.size() + list5.size() + arrayDeque.getSize());
                                        if (z11) {
                                            lazyLayoutMeasureScopeImpl = lazyLayoutMeasureScopeImpl2;
                                            i41 = i1132;
                                            z12 = z21;
                                            j3 = j;
                                            i42 = i36;
                                            lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12;
                                            i43 = i1122;
                                            i44 = m718constrainWidthK40F9xA3;
                                            int size9 = list5.size();
                                            int i114 = i90;
                                            int i115 = 0;
                                            while (i115 < size9) {
                                                List list15 = list5;
                                                LazyListMeasuredItem lazyListMeasuredItem10 = (LazyListMeasuredItem) list15.get(i115);
                                                i114 -= lazyListMeasuredItem10.mainAxisSizeWithSpacings;
                                                lazyListMeasuredItem10.position(i114, i44, m717constrainHeightK40F9xA);
                                                arrayList22.add(lazyListMeasuredItem10);
                                                i115++;
                                                list5 = list15;
                                            }
                                            int size10 = arrayDeque.getSize();
                                            int i116 = i90;
                                            for (int i117 = 0; i117 < size10; i117++) {
                                                LazyListMeasuredItem lazyListMeasuredItem11 = (LazyListMeasuredItem) arrayDeque.get(i117);
                                                lazyListMeasuredItem11.position(i116, i44, m717constrainHeightK40F9xA);
                                                arrayList22.add(lazyListMeasuredItem11);
                                                i116 += lazyListMeasuredItem11.mainAxisSizeWithSpacings;
                                            }
                                            int size11 = list7.size();
                                            for (int i118 = 0; i118 < size11; i118++) {
                                                LazyListMeasuredItem lazyListMeasuredItem12 = (LazyListMeasuredItem) list7.get(i118);
                                                lazyListMeasuredItem12.position(i116, i44, m717constrainHeightK40F9xA);
                                                arrayList22.add(lazyListMeasuredItem12);
                                                i116 += lazyListMeasuredItem12.mainAxisSizeWithSpacings;
                                            }
                                        } else {
                                            if (!list5.isEmpty() || !list7.isEmpty()) {
                                                throw new IllegalArgumentException("no extra items");
                                            }
                                            int size12 = arrayDeque.getSize();
                                            int[] iArr2 = new int[size12];
                                            int i119 = 0;
                                            while (i119 < size12) {
                                                if (z18) {
                                                    i52 = i1132;
                                                    i53 = (size12 - i119) - 1;
                                                } else {
                                                    i52 = i1132;
                                                    i53 = i119;
                                                }
                                                iArr2[i119] = ((LazyListMeasuredItem) arrayDeque.get(i53)).size;
                                                i119++;
                                                i1132 = i52;
                                            }
                                            int i120 = i1132;
                                            int[] iArr3 = new int[size12];
                                            for (int i121 = 0; i121 < size12; i121++) {
                                                iArr3[i121] = 0;
                                            }
                                            if (!z17) {
                                                z12 = z21;
                                                if (horizontal9 == null) {
                                                    throw new IllegalArgumentException("null horizontalArrangement when isVertical == false");
                                                }
                                                j3 = j;
                                                i42 = i36;
                                                lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12;
                                                iArr = iArr3;
                                                i41 = i120;
                                                i51 = i111;
                                                i43 = i1122;
                                                lazyLayoutMeasureScopeImpl = lazyLayoutMeasureScopeImpl2;
                                                i44 = m718constrainWidthK40F9xA3;
                                                horizontal9.arrange(lazyLayoutMeasureScopeImpl2, i111, iArr2, LayoutDirection.Ltr, iArr);
                                            } else {
                                                if (vertical10 == null) {
                                                    throw new IllegalArgumentException("null verticalArrangement when isVertical == true");
                                                }
                                                z12 = z21;
                                                vertical10.arrange(lazyLayoutMeasureScopeImpl2, i111, iArr2, iArr3);
                                                i51 = i111;
                                                lazyLayoutMeasureScopeImpl = lazyLayoutMeasureScopeImpl2;
                                                j3 = j;
                                                i42 = i36;
                                                lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12;
                                                i41 = i120;
                                                iArr = iArr3;
                                                i43 = i1122;
                                                i44 = m718constrainWidthK40F9xA3;
                                            }
                                            IntRange indices = ArraysKt.getIndices(iArr);
                                            if (z18) {
                                                indices = new IntProgression(indices.last, indices.first, -indices.step);
                                            }
                                            int i122 = indices.first;
                                            int i123 = indices.last;
                                            int i124 = indices.step;
                                            if ((i124 > 0 && i122 <= i123) || (i124 < 0 && i123 <= i122)) {
                                                while (true) {
                                                    int i125 = iArr[i122];
                                                    LazyListMeasuredItem lazyListMeasuredItem13 = (LazyListMeasuredItem) arrayDeque.get(!z18 ? i122 : (size12 - i122) - 1);
                                                    if (z18) {
                                                        i125 = (i51 - i125) - lazyListMeasuredItem13.size;
                                                    }
                                                    lazyListMeasuredItem13.position(i125, i44, m717constrainHeightK40F9xA);
                                                    arrayList22.add(lazyListMeasuredItem13);
                                                    if (i122 == i123) {
                                                        break;
                                                    }
                                                    i122 += i124;
                                                }
                                            }
                                        }
                                        lazyLayoutItemAnimator.onMeasured((int) f3, i44, m717constrainHeightK40F9xA, arrayList22, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1.itemProvider.keyIndexMap, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1, z17, z10, 1, z14, i33, i41, contextScope2, graphicsContext2);
                                        if (!z10) {
                                            long m120getMinSizeToFitDisappearingItemsYbymL2g2 = lazyLayoutItemAnimator.m120getMinSizeToFitDisappearingItemsYbymL2g();
                                            if (!IntSize.m582equalsimpl0(m120getMinSizeToFitDisappearingItemsYbymL2g2, 0L)) {
                                                int i126 = z17 ? m717constrainHeightK40F9xA : i44;
                                                int m718constrainWidthK40F9xA2 = MathKt.m718constrainWidthK40F9xA(j2, Math.max(i44, (int) (m120getMinSizeToFitDisappearingItemsYbymL2g2 >> 32)));
                                                m717constrainHeightK40F9xA = MathKt.m717constrainHeightK40F9xA(j2, Math.max(m717constrainHeightK40F9xA, (int) (m120getMinSizeToFitDisappearingItemsYbymL2g2 & 4294967295L)));
                                                int i127 = z17 ? m717constrainHeightK40F9xA : m718constrainWidthK40F9xA2;
                                                if (i127 != i126) {
                                                    int size13 = arrayList22.size();
                                                    for (int i128 = 0; i128 < size13; i128++) {
                                                        LazyListMeasuredItem lazyListMeasuredItem14 = (LazyListMeasuredItem) arrayList22.get(i128);
                                                        lazyListMeasuredItem14.mainAxisLayoutSize = i127;
                                                        lazyListMeasuredItem14.maxMainAxisOffset = lazyListMeasuredItem14.afterContentPadding + i127;
                                                    }
                                                }
                                                i45 = m718constrainWidthK40F9xA2;
                                                if (list11.isEmpty()) {
                                                    i46 = i68;
                                                    z13 = true;
                                                    i47 = 0;
                                                    i48 = i282;
                                                    i49 = i42;
                                                    lazyListMeasuredItem = null;
                                                } else {
                                                    int i129 = ((LazyListMeasuredItem) CollectionsKt.first((List) arrayList22)).index;
                                                    int size14 = list11.size();
                                                    int i130 = -1;
                                                    int i131 = -1;
                                                    int i132 = 0;
                                                    while (i132 < size14) {
                                                        List list16 = list11;
                                                        if (((Number) list16.get(i132)).intValue() > i129) {
                                                            break;
                                                        }
                                                        i131 = ((Number) list16.get(i132)).intValue();
                                                        i132++;
                                                        i130 = ((Number) ((i132 < 0 || i132 > CollectionsKt__CollectionsKt.getLastIndex(list16)) ? -1 : list16.get(i132))).intValue();
                                                        list11 = list16;
                                                    }
                                                    int size15 = arrayList22.size();
                                                    int i133 = -1;
                                                    int i134 = Integer.MIN_VALUE;
                                                    int i135 = Integer.MIN_VALUE;
                                                    for (int i136 = 0; i136 < size15; i136++) {
                                                        LazyListMeasuredItem lazyListMeasuredItem15 = (LazyListMeasuredItem) arrayList22.get(i136);
                                                        int i137 = lazyListMeasuredItem15.index;
                                                        if (i137 == i131) {
                                                            i134 = lazyListMeasuredItem15.offset;
                                                            i133 = i136;
                                                        } else if (i137 == i130) {
                                                            i135 = lazyListMeasuredItem15.offset;
                                                        }
                                                    }
                                                    if (i131 == -1) {
                                                        i46 = i68;
                                                        z13 = true;
                                                        lazyListMeasuredItem = null;
                                                        i47 = 0;
                                                    } else {
                                                        LazyListMeasuredItem m111getAndMeasure0kLqBqw4 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1.m111getAndMeasure0kLqBqw(j3, i131);
                                                        z13 = true;
                                                        m111getAndMeasure0kLqBqw4.nonScrollableItem = true;
                                                        if (i134 != Integer.MIN_VALUE) {
                                                            i46 = i68;
                                                            i50 = Math.max(i46, i134);
                                                        } else {
                                                            i46 = i68;
                                                            i50 = i46;
                                                        }
                                                        if (i135 != Integer.MIN_VALUE) {
                                                            i50 = Math.min(i50, i135 - m111getAndMeasure0kLqBqw4.size);
                                                        }
                                                        m111getAndMeasure0kLqBqw4.position(i50, i45, m717constrainHeightK40F9xA);
                                                        if (i133 != -1) {
                                                            arrayList22.set(i133, m111getAndMeasure0kLqBqw4);
                                                            i47 = 0;
                                                        } else {
                                                            i47 = 0;
                                                            arrayList22.add(0, m111getAndMeasure0kLqBqw4);
                                                        }
                                                        lazyListMeasuredItem = m111getAndMeasure0kLqBqw4;
                                                    }
                                                    i48 = i282;
                                                    i49 = i42;
                                                }
                                                ?? r3 = (i48 >= i49 || i41 > i43) ? z13 : i47;
                                                SubcomposeMeasureScope subcomposeMeasureScope422 = subcomposeMeasureScope3;
                                                MeasureResult layout$122 = subcomposeMeasureScope422.layout$1(MathKt.m718constrainWidthK40F9xA(j4, i45 + i59), MathKt.m717constrainHeightK40F9xA(j4, m717constrainHeightK40F9xA + i58), emptyMap, new LazyListMeasureKt$measureLazyList$8(arrayList22, lazyListMeasuredItem, z10, lazyListState3.placementScopeInvalidator));
                                                if (z12) {
                                                    subcomposeMeasureScope = subcomposeMeasureScope422;
                                                    arrayList = arrayList22;
                                                } else {
                                                    ArrayList arrayList3 = new ArrayList(arrayList22.size());
                                                    int size16 = arrayList22.size();
                                                    int i138 = i47;
                                                    while (i138 < size16) {
                                                        Object obj8 = arrayList22.get(i138);
                                                        LazyListMeasuredItem lazyListMeasuredItem16 = (LazyListMeasuredItem) obj8;
                                                        int i139 = size16;
                                                        SubcomposeMeasureScope subcomposeMeasureScope5 = subcomposeMeasureScope422;
                                                        if (lazyListMeasuredItem16.index >= ((LazyListMeasuredItem) arrayDeque.first()).index) {
                                                            if (arrayDeque.isEmpty()) {
                                                                throw new NoSuchElementException("ArrayDeque is empty.");
                                                            }
                                                        }
                                                        if (lazyListMeasuredItem16 != lazyListMeasuredItem) {
                                                            i138++;
                                                            size16 = i139;
                                                            subcomposeMeasureScope422 = subcomposeMeasureScope5;
                                                        }
                                                        arrayList3.add(obj8);
                                                        i138++;
                                                        size16 = i139;
                                                        subcomposeMeasureScope422 = subcomposeMeasureScope5;
                                                    }
                                                    subcomposeMeasureScope = subcomposeMeasureScope422;
                                                    arrayList = arrayList3;
                                                }
                                                subcomposeMeasureScope2 = subcomposeMeasureScope;
                                                lazyListState2 = lazyListState3;
                                                lazyListMeasureResult = new LazyListMeasureResult(lazyListMeasuredItem92, i33, r3, f3, layout$122, f, z20, contextScope2, lazyLayoutMeasureScopeImpl, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1.childConstraints, arrayList, i46, i75, i49, z18, z17 ? orientation22 : orientation2, i61, mo53roundToPx0680j_45);
                                            }
                                        }
                                        i45 = i44;
                                        if (list11.isEmpty()) {
                                        }
                                        if (i48 >= i49) {
                                        }
                                        SubcomposeMeasureScope subcomposeMeasureScope4222 = subcomposeMeasureScope3;
                                        MeasureResult layout$1222 = subcomposeMeasureScope4222.layout$1(MathKt.m718constrainWidthK40F9xA(j4, i45 + i59), MathKt.m717constrainHeightK40F9xA(j4, m717constrainHeightK40F9xA + i58), emptyMap, new LazyListMeasureKt$measureLazyList$8(arrayList22, lazyListMeasuredItem, z10, lazyListState3.placementScopeInvalidator));
                                        if (z12) {
                                        }
                                        if (z17) {
                                        }
                                        subcomposeMeasureScope2 = subcomposeMeasureScope;
                                        lazyListState2 = lazyListState3;
                                        lazyListMeasureResult = new LazyListMeasureResult(lazyListMeasuredItem92, i33, r3, f3, layout$1222, f, z20, contextScope2, lazyLayoutMeasureScopeImpl, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1.childConstraints, arrayList, i46, i75, i49, z18, z17 ? orientation22 : orientation2, i61, mo53roundToPx0680j_45);
                                    }
                                }
                                i36 = i65;
                                i37 = i66;
                                z10 = isLookingAhead;
                                list5 = list2;
                                list6 = list4;
                                if (list6 != null) {
                                    min2 = ((LazyListMeasuredItem) CollectionsKt.last(list6)).index;
                                }
                                size = list3.size();
                                while (i38 < size) {
                                }
                                if (list6 != null) {
                                }
                                size2 = list7.size();
                                int i11022 = i35;
                                while (i39 < size2) {
                                }
                                if (Intrinsics.areEqual(lazyListMeasuredItem6, arrayDeque.first())) {
                                }
                                if (z17) {
                                }
                                int m718constrainWidthK40F9xA32 = MathKt.m718constrainWidthK40F9xA(j2, i40);
                                if (z17) {
                                }
                                m717constrainHeightK40F9xA = MathKt.m717constrainHeightK40F9xA(j2, i11022);
                                if (!z17) {
                                }
                                int i11222 = i37;
                                int i11322 = i34;
                                if (i11322 >= Math.min(i111, i11222)) {
                                }
                                if (!z11) {
                                }
                                LazyListMeasuredItem lazyListMeasuredItem922 = lazyListMeasuredItem6;
                                ArrayList arrayList222 = new ArrayList(list7.size() + list5.size() + arrayDeque.getSize());
                                if (z11) {
                                }
                                lazyLayoutItemAnimator.onMeasured((int) f3, i44, m717constrainHeightK40F9xA, arrayList222, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1.itemProvider.keyIndexMap, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1, z17, z10, 1, z14, i33, i41, contextScope2, graphicsContext2);
                                if (!z10) {
                                }
                                i45 = i44;
                                if (list11.isEmpty()) {
                                }
                                if (i48 >= i49) {
                                }
                                SubcomposeMeasureScope subcomposeMeasureScope42222 = subcomposeMeasureScope3;
                                MeasureResult layout$12222 = subcomposeMeasureScope42222.layout$1(MathKt.m718constrainWidthK40F9xA(j4, i45 + i59), MathKt.m717constrainHeightK40F9xA(j4, m717constrainHeightK40F9xA + i58), emptyMap, new LazyListMeasureKt$measureLazyList$8(arrayList222, lazyListMeasuredItem, z10, lazyListState3.placementScopeInvalidator));
                                if (z12) {
                                }
                                if (z17) {
                                }
                                subcomposeMeasureScope2 = subcomposeMeasureScope;
                                lazyListState2 = lazyListState3;
                                lazyListMeasureResult = new LazyListMeasureResult(lazyListMeasuredItem922, i33, r3, f3, layout$12222, f, z20, contextScope2, lazyLayoutMeasureScopeImpl, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1.childConstraints, arrayList, i46, i75, i49, z18, z17 ? orientation22 : orientation2, i61, mo53roundToPx0680j_45);
                            }
                            lazyListState2.applyMeasureResult$foundation_release(lazyListMeasureResult, subcomposeMeasureScope2.isLookingAhead(), false);
                            return lazyListMeasureResult;
                        } catch (Throwable th) {
                            SnapshotIdSetKt.restoreNonObservable(currentThreadSnapshot, makeCurrentNonObservable, readObserver);
                            throw th;
                        }
                    }
                };
                composerImpl2 = composerImpl;
                composerImpl2.updateRememberedValue(obj32);
                rememberedValue4 = obj32;
                Function2 function22 = (Function2) rememberedValue4;
                Orientation orientation2 = z2 ? Orientation.Vertical : Orientation.Horizontal;
                Modifier lazyLayoutSemantics2 = LazyLayoutKt.lazyLayoutSemantics(modifier.then(lazyListState.remeasurementModifier).then(lazyListState.awaitLayoutModifier), kProperty0, lazyLayoutSemanticState, orientation2, z3, z);
                int i272 = i20 | ((i16 >> 18) & 112);
                int i282 = i15;
                z7 = ((((i272 & 14) ^ 6) <= 4 && composerImpl2.changed(lazyListState)) || (i272 & 6) == 4) | (((i272 & 112) ^ 48) <= 32 && composerImpl2.changed(i282));
                rememberedValue5 = composerImpl.rememberedValue();
                if (!z7) {
                }
                rememberedValue5 = new LazyListBeyondBoundsState(lazyListState, i282);
                composerImpl2.updateRememberedValue(rememberedValue5);
                LazyLayoutKt.LazyLayout(kProperty0, ImageKt.scrollingContainer(LazyLayoutKt.lazyLayoutBeyondBoundsModifier(lazyLayoutSemantics2, (LazyListBeyondBoundsState) rememberedValue5, lazyListState.beyondBoundsInfo, z, (LayoutDirection) composerImpl2.consume(CompositionLocalsKt.LocalLayoutDirection), orientation2, z3, composerImpl, i14 | i13 | (i16 & 3670016)).then(lazyListState.itemAnimator.modifier), lazyListState, orientation2, z3, z, defaultFlingBehavior, lazyListState.internalInteractionSource, composerImpl), lazyListState.prefetchState, function22, composerImpl, 0);
                i17 = i282;
                horizontal5 = horizontal4;
                vertical8 = vertical7;
                horizontal6 = horizontal3;
            }
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
                final BiasAlignment.Vertical vertical10 = vertical6;
                endRestartGroup.block = new Function2() { // from class: androidx.compose.foundation.lazy.LazyListKt$LazyList$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj4, Object obj5) {
                        ((Number) obj5).intValue();
                        int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i2 | 1);
                        int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(i3);
                        BiasAlignment.Vertical vertical11 = vertical10;
                        int i29 = i4;
                        TextUnitKt.LazyList(Modifier.this, lazyListState, paddingValues, z, z2, defaultFlingBehavior, z3, i17, horizontal5, vertical8, vertical11, horizontal6, function1, (ComposerImpl) obj4, updateChangedFlags, updateChangedFlags2, i29);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        i6 = i4 & 512;
        if (i6 == 0) {
        }
        i7 = i18;
        i8 = 1024 & i4;
        if (i8 == 0) {
        }
        i10 = i4 & 2048;
        if (i10 == 0) {
        }
        if ((i3 & 384) == 0) {
        }
        i11 = i9;
        if ((i7 & 306783379) != 306783378) {
        }
        if (i19 == 0) {
        }
        if (i6 == 0) {
        }
        if (i8 == 0) {
        }
        if (i10 == 0) {
        }
        int i202 = (i7 >> 3) & 14;
        int i212 = i202 | ((i11 >> 3) & 112);
        MutableState rememberUpdatedState2 = AnchoredGroupPath.rememberUpdatedState(function1, composerImpl);
        if (((i212 & 14) ^ 6) <= 4) {
        }
        rememberedValue = composerImpl.rememberedValue();
        obj = Composer$Companion.Empty;
        if (z4) {
        }
        LazyItemScopeImpl lazyItemScopeImpl2 = new LazyItemScopeImpl();
        lazyItemScopeImpl2.maxWidthState = AnchoredGroupPath.mutableIntStateOf(Integer.MAX_VALUE);
        lazyItemScopeImpl2.maxHeightState = AnchoredGroupPath.mutableIntStateOf(Integer.MAX_VALUE);
        NeverEqualPolicy neverEqualPolicy2 = NeverEqualPolicy.INSTANCE$1;
        vertical4 = vertical3;
        CoreTextFieldKt$CoreTextField$2$1.AnonymousClass1 anonymousClass12 = new CoreTextFieldKt$CoreTextField$2$1.AnonymousClass1(rememberUpdatedState2, 1);
        ImageLoader$Builder imageLoader$Builder2 = SnapshotStateKt__DerivedStateKt.calculationBlockNestedLevel;
        rememberedValue = new LockFreeLinkedListNode$toString$1(0, 1, State.class, new DerivedSnapshotState(neverEqualPolicy2, new NodeCoordinator$drawBlock$1.AnonymousClass1(new DerivedSnapshotState(neverEqualPolicy2, anonymousClass12), lazyListState, lazyItemScopeImpl2, 3)), "value", "getValue()Ljava/lang/Object;");
        composerImpl.updateRememberedValue(rememberedValue);
        final KProperty0 kProperty02 = (KProperty0) rememberedValue;
        int i222 = i202 | ((i7 >> 9) & 112);
        if (((i222 & 14) ^ 6) <= 4) {
        }
        z5 = ((((i222 & 112) ^ 48) <= 32 && composerImpl.changed(z2)) || (i222 & 48) == 32) | ((((i222 & 14) ^ 6) <= 4 && composerImpl.changed(lazyListState)) || (i222 & 6) == 4);
        rememberedValue2 = composerImpl.rememberedValue();
        if (!z5) {
        }
        rememberedValue2 = new LazyLayoutSemanticState() { // from class: androidx.compose.foundation.lazy.LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1
            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
            public final CollectionInfo collectionInfo() {
                return z2 ? new CollectionInfo(-1, 1) : new CollectionInfo(1, -1);
            }

            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
            public final int getContentPadding() {
                LazyListState lazyListState2 = LazyListState.this;
                return (-lazyListState2.getLayoutInfo().viewportStartOffset) + lazyListState2.getLayoutInfo().afterContentPadding;
            }

            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
            public final float getMaxScrollOffset() {
                LazyListState lazyListState2 = LazyListState.this;
                int intValue = lazyListState2.scrollPosition.index$delegate.getIntValue();
                int intValue2 = lazyListState2.scrollPosition.scrollOffset$delegate.getIntValue();
                return lazyListState2.getCanScrollForward() ? (intValue * 500) + intValue2 + 100 : (intValue * 500) + intValue2;
            }

            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
            public final float getScrollOffset() {
                LazyListState lazyListState2 = LazyListState.this;
                return (lazyListState2.scrollPosition.index$delegate.getIntValue() * 500) + lazyListState2.scrollPosition.scrollOffset$delegate.getIntValue();
            }

            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
            public final int getViewport() {
                LazyListState lazyListState2 = LazyListState.this;
                return (int) (lazyListState2.getLayoutInfo().orientation == Orientation.Vertical ? lazyListState2.getLayoutInfo().m112getViewportSizeYbymL2g() & 4294967295L : lazyListState2.getLayoutInfo().m112getViewportSizeYbymL2g() >> 32);
            }

            @Override // androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState
            public final Object scrollToItem(int i232, LazyLayoutSemanticsModifierNode$updateCachedSemanticsValues$3$2 lazyLayoutSemanticsModifierNode$updateCachedSemanticsValues$3$2) {
                LoaderManagerImpl loaderManagerImpl = LazyListState.Saver;
                LazyListState lazyListState2 = LazyListState.this;
                lazyListState2.getClass();
                Object scroll = lazyListState2.scroll(MutatePriority.Default, new LazyListState$scrollToItem$2(lazyListState2, i232, 0, null), lazyLayoutSemanticsModifierNode$updateCachedSemanticsValues$3$2);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                Unit unit = Unit.INSTANCE;
                if (scroll != coroutineSingletons) {
                    scroll = unit;
                }
                return scroll == coroutineSingletons ? scroll : unit;
            }
        };
        composerImpl.updateRememberedValue(rememberedValue2);
        LazyLayoutSemanticState lazyLayoutSemanticState2 = (LazyLayoutSemanticState) rememberedValue2;
        rememberedValue3 = composerImpl.rememberedValue();
        if (rememberedValue3 == obj) {
        }
        final ContextScope contextScope2 = ((CompositionScopedCoroutineScopeCanceller) rememberedValue3).coroutineScope;
        final GraphicsContext graphicsContext2 = (GraphicsContext) composerImpl.consume(CompositionLocalsKt.LocalGraphicsContext);
        final boolean z82 = !((Boolean) composerImpl.consume(CompositionLocalsKt.LocalProvidableScrollCaptureInProgress)).booleanValue();
        int i232 = i7 & 7168;
        int i242 = i7 >> 6;
        int i252 = i11 << 21;
        i12 = (i7 & 65520) | (i242 & 458752) | (i242 & 3670016) | (i252 & 29360128) | (i252 & 234881024) | (i7 & 1879048192);
        boolean z92 = ((((i12 & 112) ^ 48) <= 32 && composerImpl.changed(lazyListState)) || (i12 & 48) == 32) | ((((i12 & 896) ^ 384) <= 256 && composerImpl.changed(paddingValues)) || (i12 & 384) == 256) | ((((i12 & 7168) ^ 3072) <= 2048 && composerImpl.changed(z)) || (i12 & 3072) == 2048) | ((((57344 & i12) ^ 24576) <= 16384 && composerImpl.changed(z2)) || (i12 & 24576) == 16384) | ((((i12 & 3670016) ^ 1572864) <= 1048576 && composerImpl.changed(horizontal7)) || (i12 & 1572864) == 1048576) | ((((i12 & 29360128) ^ 12582912) <= 8388608 && composerImpl.changed(vertical9)) || (i12 & 12582912) == 8388608) | ((((i12 & 234881024) ^ 100663296) <= 67108864 && composerImpl.changed(horizontal8)) || (i12 & 100663296) == 67108864);
        if (((i12 & 1879048192) ^ 805306368) <= 536870912) {
        }
        if ((i12 & 805306368) != 536870912) {
        }
        z6 = true;
        changed = z92 | z6 | composerImpl.changed(graphicsContext2) | composerImpl.changed(z82);
        rememberedValue4 = composerImpl.rememberedValue();
        final int i2622 = 0;
        if (changed) {
        }
        i13 = i232;
        vertical6 = vertical9;
        vertical7 = vertical5;
        horizontal3 = horizontal8;
        i14 = 512;
        horizontal4 = horizontal7;
        obj2 = obj;
        i15 = 0;
        i16 = i7;
        Object obj322 = new Function2() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Code restructure failed: missing block: B:398:0x09db, code lost:
            
                if (r12.index > ((androidx.compose.foundation.lazy.LazyListMeasuredItem) r7.elementData[r7.positiveMod(kotlin.collections.CollectionsKt__CollectionsKt.getLastIndex(r7) + r7.head)]).index) goto L462;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:254:0x065c  */
            /* JADX WARN: Removed duplicated region for block: B:264:0x067b  */
            /* JADX WARN: Removed duplicated region for block: B:267:0x0688 A[LOOP:15: B:266:0x0686->B:267:0x0688, LOOP_END] */
            /* JADX WARN: Removed duplicated region for block: B:277:0x06b2  */
            /* JADX WARN: Removed duplicated region for block: B:280:0x06c0  */
            /* JADX WARN: Removed duplicated region for block: B:283:0x06c8  */
            /* JADX WARN: Removed duplicated region for block: B:287:0x06d6  */
            /* JADX WARN: Removed duplicated region for block: B:295:0x0701  */
            /* JADX WARN: Removed duplicated region for block: B:335:0x0868  */
            /* JADX WARN: Removed duplicated region for block: B:350:0x08b6  */
            /* JADX WARN: Removed duplicated region for block: B:381:0x0967  */
            /* JADX WARN: Removed duplicated region for block: B:386:0x0992  */
            /* JADX WARN: Removed duplicated region for block: B:388:0x09f8  */
            /* JADX WARN: Removed duplicated region for block: B:390:0x09fb  */
            /* JADX WARN: Removed duplicated region for block: B:391:0x0996  */
            /* JADX WARN: Removed duplicated region for block: B:422:0x095c  */
            /* JADX WARN: Removed duplicated region for block: B:438:0x07e3  */
            /* JADX WARN: Removed duplicated region for block: B:450:0x06d8  */
            /* JADX WARN: Removed duplicated region for block: B:451:0x06cc  */
            /* JADX WARN: Removed duplicated region for block: B:452:0x06b6  */
            /* JADX WARN: Removed duplicated region for block: B:454:0x067e  */
            /* JADX WARN: Type inference failed for: r2v81, types: [kotlin.ranges.IntProgression] */
            /* JADX WARN: Type inference failed for: r3v19 */
            /* JADX WARN: Type inference failed for: r3v20, types: [boolean] */
            /* JADX WARN: Type inference failed for: r3v21 */
            /* JADX WARN: Type inference failed for: r6v33, types: [java.lang.Object, java.util.Collection, java.util.List] */
            /* JADX WARN: Type inference failed for: r6v36 */
            /* JADX WARN: Type inference failed for: r6v37 */
            /* JADX WARN: Type inference failed for: r6v38, types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke(Object obj4, Object obj5) {
                float mo71getSpacingD9Ej5fM;
                long IntOffset;
                List list;
                int i2722;
                long j;
                int i2822;
                int i29;
                int i30;
                int i31;
                int i32;
                int i33;
                float f;
                List list2;
                List list3;
                int i34;
                int i35;
                List list4;
                int i36;
                int i37;
                boolean z10;
                List list5;
                List list6;
                int size;
                int i38;
                List list7;
                int size2;
                int i39;
                long j2;
                int i40;
                int m717constrainHeightK40F9xA;
                boolean z11;
                LazyLayoutMeasureScopeImpl lazyLayoutMeasureScopeImpl;
                int i41;
                boolean z12;
                long j3;
                int i42;
                LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1;
                int i43;
                int i44;
                int i45;
                int i46;
                boolean z13;
                int i47;
                int i48;
                int i49;
                LazyListMeasuredItem lazyListMeasuredItem;
                SubcomposeMeasureScope subcomposeMeasureScope;
                ArrayList arrayList;
                LazyListMeasureResult lazyListMeasureResult;
                SubcomposeMeasureScope subcomposeMeasureScope2;
                LazyListState lazyListState2;
                int i50;
                int[] iArr;
                int i51;
                int i52;
                int i53;
                LazyListMeasuredItem lazyListMeasuredItem2;
                int i54;
                LazyListMeasuredItem lazyListMeasuredItem3;
                LazyListMeasuredItem lazyListMeasuredItem4;
                int i55;
                Object obj6;
                int min;
                int i56;
                LazyListMeasuredItem lazyListMeasuredItem5;
                Object obj7;
                int i57;
                LazyLayoutMeasureScopeImpl lazyLayoutMeasureScopeImpl2 = (LazyLayoutMeasureScopeImpl) obj4;
                long j4 = ((Constraints) obj5).value;
                LazyListState lazyListState3 = LazyListState.this;
                lazyListState3.measurementScopeInvalidator.getValue();
                boolean z14 = lazyListState3.hasLookaheadPassOccurred || lazyLayoutMeasureScopeImpl2.subcomposeMeasureScope.isLookingAhead();
                Orientation orientation22 = Orientation.Horizontal;
                Orientation orientation222 = Orientation.Vertical;
                boolean z15 = z2;
                ImageKt.m36checkScrollableContainerConstraintsK40F9xA(j4, z15 ? orientation222 : orientation22);
                PaddingValues paddingValues2 = paddingValues;
                int mo53roundToPx0680j_4 = z15 ? lazyLayoutMeasureScopeImpl2.subcomposeMeasureScope.mo53roundToPx0680j_4(paddingValues2.mo83calculateLeftPaddingu2uoSUM(lazyLayoutMeasureScopeImpl2.subcomposeMeasureScope.getLayoutDirection())) : lazyLayoutMeasureScopeImpl2.subcomposeMeasureScope.mo53roundToPx0680j_4(OffsetKt.calculateStartPadding(paddingValues2, lazyLayoutMeasureScopeImpl2.subcomposeMeasureScope.getLayoutDirection()));
                int mo53roundToPx0680j_42 = z15 ? lazyLayoutMeasureScopeImpl2.subcomposeMeasureScope.mo53roundToPx0680j_4(paddingValues2.mo84calculateRightPaddingu2uoSUM(lazyLayoutMeasureScopeImpl2.subcomposeMeasureScope.getLayoutDirection())) : lazyLayoutMeasureScopeImpl2.subcomposeMeasureScope.mo53roundToPx0680j_4(OffsetKt.calculateEndPadding(paddingValues2, lazyLayoutMeasureScopeImpl2.subcomposeMeasureScope.getLayoutDirection()));
                int mo53roundToPx0680j_43 = lazyLayoutMeasureScopeImpl2.subcomposeMeasureScope.mo53roundToPx0680j_4(paddingValues2.mo85calculateTopPaddingD9Ej5fM());
                float mo82calculateBottomPaddingD9Ej5fM = paddingValues2.mo82calculateBottomPaddingD9Ej5fM();
                SubcomposeMeasureScope subcomposeMeasureScope3 = lazyLayoutMeasureScopeImpl2.subcomposeMeasureScope;
                int mo53roundToPx0680j_44 = subcomposeMeasureScope3.mo53roundToPx0680j_4(mo82calculateBottomPaddingD9Ej5fM);
                int i58 = mo53roundToPx0680j_43 + mo53roundToPx0680j_44;
                int i59 = mo53roundToPx0680j_4 + mo53roundToPx0680j_42;
                int i60 = z15 ? i58 : i59;
                boolean z16 = z;
                if (z15 && !z16) {
                    mo53roundToPx0680j_42 = mo53roundToPx0680j_43;
                } else if (z15 && z16) {
                    mo53roundToPx0680j_42 = mo53roundToPx0680j_44;
                } else if (!z15 && !z16) {
                    mo53roundToPx0680j_42 = mo53roundToPx0680j_4;
                }
                int i61 = i60 - mo53roundToPx0680j_42;
                long m722offsetNN6EwU = MathKt.m722offsetNN6EwU(-i59, -i58, j4);
                LazyListItemProviderImpl lazyListItemProviderImpl = (LazyListItemProviderImpl) kProperty02.invoke();
                LazyItemScopeImpl lazyItemScopeImpl22 = lazyListItemProviderImpl.itemScope;
                int m565getMaxWidthimpl = Constraints.m565getMaxWidthimpl(m722offsetNN6EwU);
                int i62 = mo53roundToPx0680j_42;
                int m564getMaxHeightimpl = Constraints.m564getMaxHeightimpl(m722offsetNN6EwU);
                lazyItemScopeImpl22.maxWidthState.setIntValue(m565getMaxWidthimpl);
                lazyItemScopeImpl22.maxHeightState.setIntValue(m564getMaxHeightimpl);
                Arrangement.Horizontal horizontal9 = horizontal3;
                Arrangement.Vertical vertical102 = vertical7;
                if (z15) {
                    if (vertical102 == null) {
                        throw new IllegalArgumentException("null verticalArrangement when isVertical == true");
                    }
                    mo71getSpacingD9Ej5fM = vertical102.mo71getSpacingD9Ej5fM();
                } else {
                    if (horizontal9 == null) {
                        throw new IllegalArgumentException("null horizontalAlignment when isVertical == false");
                    }
                    mo71getSpacingD9Ej5fM = horizontal9.mo71getSpacingD9Ej5fM();
                }
                int mo53roundToPx0680j_45 = subcomposeMeasureScope3.mo53roundToPx0680j_4(mo71getSpacingD9Ej5fM);
                LazyListIntervalContent lazyListIntervalContent = lazyListItemProviderImpl.intervalContent;
                int i63 = lazyListIntervalContent.getIntervals$1().limit;
                int m564getMaxHeightimpl2 = z15 ? Constraints.m564getMaxHeightimpl(j4) - i58 : Constraints.m565getMaxWidthimpl(j4) - i59;
                if (!z16 || m564getMaxHeightimpl2 > 0) {
                    IntOffset = TsUtil.IntOffset(mo53roundToPx0680j_4, mo53roundToPx0680j_43);
                } else {
                    if (!z15) {
                        mo53roundToPx0680j_4 += m564getMaxHeightimpl2;
                    }
                    if (z15) {
                        mo53roundToPx0680j_43 += m564getMaxHeightimpl2;
                    }
                    IntOffset = TsUtil.IntOffset(mo53roundToPx0680j_4, mo53roundToPx0680j_43);
                }
                LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12 = new LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1(m722offsetNN6EwU, z2, lazyListItemProviderImpl, lazyLayoutMeasureScopeImpl2, i63, mo53roundToPx0680j_45, horizontal4, vertical6, z, i62, i61, IntOffset, LazyListState.this);
                Snapshot currentThreadSnapshot = SnapshotIdSetKt.getCurrentThreadSnapshot();
                Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
                Snapshot makeCurrentNonObservable = SnapshotIdSetKt.makeCurrentNonObservable(currentThreadSnapshot);
                try {
                    LazyListScrollPosition lazyListScrollPosition = lazyListState3.scrollPosition;
                    int intValue = lazyListScrollPosition.index$delegate.getIntValue();
                    int findIndexByKey = LazyLayoutKt.findIndexByKey(intValue, lazyListItemProviderImpl, lazyListScrollPosition.lastKnownFirstItemKey);
                    if (intValue != findIndexByKey) {
                        lazyListScrollPosition.index$delegate.setIntValue(findIndexByKey);
                        lazyListScrollPosition.nearestRangeState.update(intValue);
                    }
                    int intValue2 = lazyListScrollPosition.scrollOffset$delegate.getIntValue();
                    SnapshotIdSetKt.restoreNonObservable(currentThreadSnapshot, makeCurrentNonObservable, readObserver);
                    List calculateLazyLayoutPinnedIndices = LazyLayoutKt.calculateLazyLayoutPinnedIndices(lazyListItemProviderImpl, lazyListState3.pinnedItems, lazyListState3.beyondBoundsInfo);
                    float floatValue = (subcomposeMeasureScope3.isLookingAhead() || !z14) ? lazyListState3.scrollToBeConsumed : ((Number) lazyListState3._scrollDeltaBetweenPasses.value$delegate.getValue()).floatValue();
                    List list8 = EmptyList.INSTANCE;
                    if (z82) {
                        List list9 = lazyListIntervalContent._headerIndexes;
                        if (list9 == null) {
                            list9 = list8;
                        }
                        list = list9;
                    } else {
                        list = list8;
                    }
                    boolean isLookingAhead = subcomposeMeasureScope3.isLookingAhead();
                    LazyListMeasureResult lazyListMeasureResult2 = lazyListState3.postLookaheadLayoutInfo;
                    if (i62 < 0) {
                        throw new IllegalArgumentException("invalid beforeContentPadding");
                    }
                    if (i61 < 0) {
                        throw new IllegalArgumentException("invalid afterContentPadding");
                    }
                    EmptyMap emptyMap = EmptyMap.INSTANCE;
                    ContextScope contextScope22 = contextScope2;
                    LazyLayoutItemAnimator lazyLayoutItemAnimator = lazyListState3.itemAnimator;
                    boolean z17 = z2;
                    float f2 = floatValue;
                    boolean z18 = z;
                    int i64 = intValue2;
                    GraphicsContext graphicsContext22 = graphicsContext2;
                    List list10 = calculateLazyLayoutPinnedIndices;
                    int i65 = i63;
                    if (i65 <= 0) {
                        int m567getMinWidthimpl = Constraints.m567getMinWidthimpl(m722offsetNN6EwU);
                        int m566getMinHeightimpl = Constraints.m566getMinHeightimpl(m722offsetNN6EwU);
                        lazyLayoutItemAnimator.onMeasured(0, m567getMinWidthimpl, m566getMinHeightimpl, new ArrayList(), lazyListItemProviderImpl.keyIndexMap, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12, z17, isLookingAhead, 1, z14, 0, 0, contextScope22, graphicsContext22);
                        if (!isLookingAhead) {
                            long m120getMinSizeToFitDisappearingItemsYbymL2g = lazyLayoutItemAnimator.m120getMinSizeToFitDisappearingItemsYbymL2g();
                            if (!IntSize.m582equalsimpl0(m120getMinSizeToFitDisappearingItemsYbymL2g, 0L)) {
                                m567getMinWidthimpl = MathKt.m718constrainWidthK40F9xA(m722offsetNN6EwU, (int) (m120getMinSizeToFitDisappearingItemsYbymL2g >> 32));
                                m566getMinHeightimpl = MathKt.m717constrainHeightK40F9xA(m722offsetNN6EwU, (int) (m120getMinSizeToFitDisappearingItemsYbymL2g & 4294967295L));
                            }
                        }
                        lazyListMeasureResult = new LazyListMeasureResult(null, 0, false, 0.0f, subcomposeMeasureScope3.layout$1(MathKt.m718constrainWidthK40F9xA(j4, m567getMinWidthimpl + i59), MathKt.m717constrainHeightK40F9xA(j4, m566getMinHeightimpl + i58), emptyMap, LazyListState$Companion$Saver$2.INSTANCE$1), 0.0f, false, contextScope22, lazyLayoutMeasureScopeImpl2, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.childConstraints, list8, -i62, m564getMaxHeightimpl2 + i61, 0, z18, z17 ? orientation222 : orientation22, i61, mo53roundToPx0680j_45);
                        lazyListState2 = lazyListState3;
                        subcomposeMeasureScope2 = subcomposeMeasureScope3;
                    } else {
                        long j5 = m722offsetNN6EwU;
                        int i66 = m564getMaxHeightimpl2;
                        if (findIndexByKey >= i65) {
                            findIndexByKey = i65 - 1;
                            i64 = 0;
                        }
                        int round = Math.round(f2);
                        int i67 = i64 - round;
                        if (findIndexByKey != 0 || i67 >= 0) {
                            i2722 = findIndexByKey;
                        } else {
                            round += i67;
                            i2722 = findIndexByKey;
                            i67 = 0;
                        }
                        ArrayDeque arrayDeque = new ArrayDeque();
                        List list11 = list;
                        int i68 = -i62;
                        int i69 = i68 + (mo53roundToPx0680j_45 < 0 ? mo53roundToPx0680j_45 : 0);
                        int i70 = i67 + i69;
                        int i71 = 0;
                        while (true) {
                            j = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.childConstraints;
                            if (i70 >= 0 || i2722 <= 0) {
                                break;
                            }
                            long j6 = j5;
                            int i72 = i2722 - 1;
                            LazyListMeasuredItem m111getAndMeasure0kLqBqw = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m111getAndMeasure0kLqBqw(j, i72);
                            arrayDeque.add(0, m111getAndMeasure0kLqBqw);
                            i71 = Math.max(i71, m111getAndMeasure0kLqBqw.crossAxisSize);
                            i70 += m111getAndMeasure0kLqBqw.mainAxisSizeWithSpacings;
                            i2722 = i72;
                            j5 = j6;
                        }
                        long j7 = j5;
                        if (i70 < i69) {
                            round += i70;
                            i70 = i69;
                        }
                        int i73 = round;
                        int i74 = i70 - i69;
                        int i75 = i66 + i61;
                        int i76 = i71;
                        int i77 = i75 >= 0 ? i75 : 0;
                        int i78 = -i74;
                        int i79 = i74;
                        int i80 = i2722;
                        int i81 = 0;
                        boolean z19 = false;
                        while (i81 < arrayDeque.size) {
                            if (i78 >= i77) {
                                arrayDeque.removeAt(i81);
                                z19 = true;
                            } else {
                                i80++;
                                i78 += ((LazyListMeasuredItem) arrayDeque.get(i81)).mainAxisSizeWithSpacings;
                                i81++;
                            }
                        }
                        int i82 = i78;
                        int i83 = i76;
                        boolean z20 = z19;
                        int i84 = i80;
                        while (i84 < i65 && (i82 < i77 || i82 <= 0 || arrayDeque.isEmpty())) {
                            int i85 = i77;
                            LazyListMeasuredItem m111getAndMeasure0kLqBqw2 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m111getAndMeasure0kLqBqw(j, i84);
                            LazyListMeasureResult lazyListMeasureResult3 = lazyListMeasureResult2;
                            int i86 = m111getAndMeasure0kLqBqw2.mainAxisSizeWithSpacings;
                            i82 += i86;
                            if (i82 <= i69) {
                                i57 = i69;
                                if (i84 != i65 - 1) {
                                    i79 -= i86;
                                    i2722 = i84 + 1;
                                    z20 = true;
                                    i84++;
                                    i77 = i85;
                                    lazyListMeasureResult2 = lazyListMeasureResult3;
                                    i69 = i57;
                                }
                            } else {
                                i57 = i69;
                            }
                            int max = Math.max(i83, m111getAndMeasure0kLqBqw2.crossAxisSize);
                            arrayDeque.addLast(m111getAndMeasure0kLqBqw2);
                            i83 = max;
                            i84++;
                            i77 = i85;
                            lazyListMeasureResult2 = lazyListMeasureResult3;
                            i69 = i57;
                        }
                        LazyListMeasureResult lazyListMeasureResult4 = lazyListMeasureResult2;
                        if (i82 < i66) {
                            int i87 = i66 - i82;
                            i82 += i87;
                            i29 = i83;
                            i31 = i79 - i87;
                            while (i31 < i62 && i2722 > 0) {
                                int i88 = i2722 - 1;
                                int i89 = i84;
                                LazyListMeasuredItem m111getAndMeasure0kLqBqw3 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m111getAndMeasure0kLqBqw(j, i88);
                                arrayDeque.add(0, m111getAndMeasure0kLqBqw3);
                                i29 = Math.max(i29, m111getAndMeasure0kLqBqw3.crossAxisSize);
                                i31 += m111getAndMeasure0kLqBqw3.mainAxisSizeWithSpacings;
                                i2722 = i88;
                                i84 = i89;
                            }
                            i2822 = i84;
                            i30 = i87 + i73;
                            if (i31 < 0) {
                                i30 += i31;
                                i82 += i31;
                                i31 = 0;
                            }
                        } else {
                            i2822 = i84;
                            i29 = i83;
                            i30 = i73;
                            i31 = i79;
                        }
                        float f3 = (Integer.signum(Math.round(f2)) != Integer.signum(i30) || Math.abs(Math.round(f2)) < Math.abs(i30)) ? f2 : i30;
                        float f4 = f2 - f3;
                        float f5 = (!isLookingAhead || i30 <= i73 || f4 > 0.0f) ? 0.0f : (i30 - i73) + f4;
                        if (i31 < 0) {
                            throw new IllegalArgumentException("negative currentFirstItemScrollOffset");
                        }
                        int i90 = -i31;
                        LazyListMeasuredItem lazyListMeasuredItem6 = (LazyListMeasuredItem) arrayDeque.first();
                        if (i62 > 0 || mo53roundToPx0680j_45 < 0) {
                            int i91 = arrayDeque.size;
                            LazyListMeasuredItem lazyListMeasuredItem7 = lazyListMeasuredItem6;
                            int i92 = i31;
                            int i93 = 0;
                            while (true) {
                                if (i93 >= i91) {
                                    i32 = i29;
                                    break;
                                }
                                i32 = i29;
                                int i94 = ((LazyListMeasuredItem) arrayDeque.get(i93)).mainAxisSizeWithSpacings;
                                if (i92 == 0 || i94 > i92) {
                                    break;
                                }
                                int i95 = i91;
                                if (i93 == CollectionsKt__CollectionsKt.getLastIndex(arrayDeque)) {
                                    break;
                                }
                                i92 -= i94;
                                i93++;
                                lazyListMeasuredItem7 = (LazyListMeasuredItem) arrayDeque.get(i93);
                                i91 = i95;
                                i29 = i32;
                            }
                            i33 = i92;
                            lazyListMeasuredItem6 = lazyListMeasuredItem7;
                        } else {
                            i32 = i29;
                            i33 = i31;
                        }
                        int i96 = i2622;
                        int max2 = Math.max(0, i2722 - i96);
                        int i97 = i2722 - 1;
                        if (max2 <= i97) {
                            List list12 = null;
                            while (true) {
                                if (list12 == null) {
                                    list12 = new ArrayList();
                                }
                                f = f5;
                                list2 = list12;
                                list2.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m111getAndMeasure0kLqBqw(j, i97));
                                if (i97 == max2) {
                                    break;
                                }
                                i97--;
                                list12 = list2;
                                f5 = f;
                            }
                        } else {
                            f = f5;
                            list2 = null;
                        }
                        int size3 = list10.size() - 1;
                        if (size3 >= 0) {
                            while (true) {
                                int i98 = size3 - 1;
                                list3 = list10;
                                int intValue3 = ((Number) list3.get(size3)).intValue();
                                if (intValue3 < max2) {
                                    if (list2 == null) {
                                        list2 = new ArrayList();
                                    }
                                    list2.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m111getAndMeasure0kLqBqw(j, intValue3));
                                }
                                if (i98 < 0) {
                                    break;
                                }
                                list10 = list3;
                                size3 = i98;
                            }
                        } else {
                            list3 = list10;
                        }
                        if (list2 == null) {
                            list2 = list8;
                        }
                        int i99 = i32;
                        int i100 = 0;
                        for (int size4 = list2.size(); i100 < size4; size4 = size4) {
                            i99 = Math.max(i99, ((LazyListMeasuredItem) list2.get(i100)).crossAxisSize);
                            i100++;
                        }
                        int i101 = ((LazyListMeasuredItem) CollectionsKt.last(arrayDeque)).index + i96;
                        int i102 = i65 - 1;
                        int min2 = Math.min(i101, i102);
                        int i103 = ((LazyListMeasuredItem) CollectionsKt.last(arrayDeque)).index + 1;
                        if (i103 <= min2) {
                            List list13 = null;
                            while (true) {
                                if (list13 == null) {
                                    list13 = new ArrayList();
                                }
                                i34 = i82;
                                i35 = i99;
                                list4 = list13;
                                list4.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m111getAndMeasure0kLqBqw(j, i103));
                                if (i103 == min2) {
                                    break;
                                }
                                i103++;
                                list13 = list4;
                                i99 = i35;
                                i82 = i34;
                            }
                        } else {
                            i34 = i82;
                            i35 = i99;
                            list4 = null;
                        }
                        if (isLookingAhead && lazyListMeasureResult4 != null) {
                            ?? r6 = lazyListMeasureResult4.visibleItemsInfo;
                            if (!r6.isEmpty()) {
                                z10 = isLookingAhead;
                                List list14 = list4;
                                for (int size5 = r6.size() - 1; -1 < size5; size5--) {
                                    if (((LazyListMeasuredItem) r6.get(size5)).index > min2 && (size5 == 0 || ((LazyListMeasuredItem) r6.get(size5 - 1)).index <= min2)) {
                                        lazyListMeasuredItem2 = (LazyListMeasuredItem) r6.get(size5);
                                        break;
                                    }
                                }
                                lazyListMeasuredItem2 = null;
                                LazyListMeasuredItem lazyListMeasuredItem8 = (LazyListMeasuredItem) CollectionsKt.last(r6);
                                if (lazyListMeasuredItem2 != null && (i56 = lazyListMeasuredItem2.index) <= (min = Math.min(lazyListMeasuredItem8.index, i102))) {
                                    list6 = list14;
                                    while (true) {
                                        i37 = i66;
                                        if (list6 != null) {
                                            int size6 = list6.size();
                                            list5 = list2;
                                            int i104 = 0;
                                            while (true) {
                                                if (i104 >= size6) {
                                                    obj7 = null;
                                                    break;
                                                }
                                                obj7 = list6.get(i104);
                                                int i105 = size6;
                                                if (((LazyListMeasuredItem) obj7).index == i56) {
                                                    break;
                                                }
                                                i104++;
                                                size6 = i105;
                                            }
                                            lazyListMeasuredItem5 = (LazyListMeasuredItem) obj7;
                                        } else {
                                            list5 = list2;
                                            lazyListMeasuredItem5 = null;
                                        }
                                        if (lazyListMeasuredItem5 == null) {
                                            if (list6 == null) {
                                                list6 = new ArrayList();
                                            }
                                            list6.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m111getAndMeasure0kLqBqw(j, i56));
                                        }
                                        if (i56 == min) {
                                            break;
                                        }
                                        i56++;
                                        i66 = i37;
                                        list2 = list5;
                                    }
                                } else {
                                    i37 = i66;
                                    list5 = list2;
                                    list6 = list14;
                                }
                                float f6 = ((lazyListMeasureResult4.viewportEndOffset - lazyListMeasuredItem8.offset) - lazyListMeasuredItem8.size) - f3;
                                if (f6 > 0.0f) {
                                    int i106 = lazyListMeasuredItem8.index + 1;
                                    int i107 = 0;
                                    while (i106 < i65 && i107 < f6) {
                                        if (i106 <= min2) {
                                            int size7 = arrayDeque.getSize();
                                            int i108 = 0;
                                            while (true) {
                                                if (i108 >= size7) {
                                                    i54 = i65;
                                                    obj6 = null;
                                                    break;
                                                }
                                                obj6 = arrayDeque.get(i108);
                                                i54 = i65;
                                                if (((LazyListMeasuredItem) obj6).index == i106) {
                                                    break;
                                                }
                                                i108++;
                                                i65 = i54;
                                            }
                                            lazyListMeasuredItem3 = (LazyListMeasuredItem) obj6;
                                        } else {
                                            i54 = i65;
                                            if (list6 != null) {
                                                int size8 = list6.size();
                                                int i109 = 0;
                                                while (true) {
                                                    if (i109 >= size8) {
                                                        lazyListMeasuredItem4 = 0;
                                                        break;
                                                    }
                                                    lazyListMeasuredItem4 = list6.get(i109);
                                                    if (((LazyListMeasuredItem) lazyListMeasuredItem4).index == i106) {
                                                        break;
                                                    }
                                                    i109++;
                                                }
                                                lazyListMeasuredItem3 = lazyListMeasuredItem4;
                                            } else {
                                                lazyListMeasuredItem3 = null;
                                            }
                                        }
                                        if (lazyListMeasuredItem3 != null) {
                                            i106++;
                                            i55 = lazyListMeasuredItem3.mainAxisSizeWithSpacings;
                                        } else {
                                            if (list6 == null) {
                                                list6 = new ArrayList();
                                            }
                                            list6.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m111getAndMeasure0kLqBqw(j, i106));
                                            i106++;
                                            i55 = ((LazyListMeasuredItem) CollectionsKt.last(list6)).mainAxisSizeWithSpacings;
                                        }
                                        i107 += i55;
                                        i65 = i54;
                                    }
                                }
                                i36 = i65;
                                if (list6 != null && ((LazyListMeasuredItem) CollectionsKt.last(list6)).index > min2) {
                                    min2 = ((LazyListMeasuredItem) CollectionsKt.last(list6)).index;
                                }
                                size = list3.size();
                                for (i38 = 0; i38 < size; i38++) {
                                    int intValue4 = ((Number) list3.get(i38)).intValue();
                                    if (intValue4 > min2) {
                                        if (list6 == null) {
                                            list6 = new ArrayList();
                                        }
                                        list6.add(lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12.m111getAndMeasure0kLqBqw(j, intValue4));
                                    }
                                }
                                list7 = list6 != null ? list8 : list6;
                                size2 = list7.size();
                                int i11022 = i35;
                                for (i39 = 0; i39 < size2; i39++) {
                                    i11022 = Math.max(i11022, ((LazyListMeasuredItem) list7.get(i39)).crossAxisSize);
                                }
                                boolean z21 = !Intrinsics.areEqual(lazyListMeasuredItem6, arrayDeque.first()) && list5.isEmpty() && list7.isEmpty();
                                if (z17) {
                                    j2 = j7;
                                    i40 = i34;
                                } else {
                                    i40 = i11022;
                                    j2 = j7;
                                }
                                int m718constrainWidthK40F9xA32 = MathKt.m718constrainWidthK40F9xA(j2, i40);
                                if (z17) {
                                    i11022 = i34;
                                }
                                m717constrainHeightK40F9xA = MathKt.m717constrainHeightK40F9xA(j2, i11022);
                                int i111 = !z17 ? m717constrainHeightK40F9xA : m718constrainWidthK40F9xA32;
                                int i11222 = i37;
                                int i11322 = i34;
                                z11 = i11322 >= Math.min(i111, i11222);
                                if (!z11 && i90 != 0) {
                                    throw new IllegalStateException("non-zero itemsScrollOffset");
                                }
                                LazyListMeasuredItem lazyListMeasuredItem922 = lazyListMeasuredItem6;
                                ArrayList arrayList222 = new ArrayList(list7.size() + list5.size() + arrayDeque.getSize());
                                if (z11) {
                                    lazyLayoutMeasureScopeImpl = lazyLayoutMeasureScopeImpl2;
                                    i41 = i11322;
                                    z12 = z21;
                                    j3 = j;
                                    i42 = i36;
                                    lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12;
                                    i43 = i11222;
                                    i44 = m718constrainWidthK40F9xA32;
                                    int size9 = list5.size();
                                    int i114 = i90;
                                    int i115 = 0;
                                    while (i115 < size9) {
                                        List list15 = list5;
                                        LazyListMeasuredItem lazyListMeasuredItem10 = (LazyListMeasuredItem) list15.get(i115);
                                        i114 -= lazyListMeasuredItem10.mainAxisSizeWithSpacings;
                                        lazyListMeasuredItem10.position(i114, i44, m717constrainHeightK40F9xA);
                                        arrayList222.add(lazyListMeasuredItem10);
                                        i115++;
                                        list5 = list15;
                                    }
                                    int size10 = arrayDeque.getSize();
                                    int i116 = i90;
                                    for (int i117 = 0; i117 < size10; i117++) {
                                        LazyListMeasuredItem lazyListMeasuredItem11 = (LazyListMeasuredItem) arrayDeque.get(i117);
                                        lazyListMeasuredItem11.position(i116, i44, m717constrainHeightK40F9xA);
                                        arrayList222.add(lazyListMeasuredItem11);
                                        i116 += lazyListMeasuredItem11.mainAxisSizeWithSpacings;
                                    }
                                    int size11 = list7.size();
                                    for (int i118 = 0; i118 < size11; i118++) {
                                        LazyListMeasuredItem lazyListMeasuredItem12 = (LazyListMeasuredItem) list7.get(i118);
                                        lazyListMeasuredItem12.position(i116, i44, m717constrainHeightK40F9xA);
                                        arrayList222.add(lazyListMeasuredItem12);
                                        i116 += lazyListMeasuredItem12.mainAxisSizeWithSpacings;
                                    }
                                } else {
                                    if (!list5.isEmpty() || !list7.isEmpty()) {
                                        throw new IllegalArgumentException("no extra items");
                                    }
                                    int size12 = arrayDeque.getSize();
                                    int[] iArr2 = new int[size12];
                                    int i119 = 0;
                                    while (i119 < size12) {
                                        if (z18) {
                                            i52 = i11322;
                                            i53 = (size12 - i119) - 1;
                                        } else {
                                            i52 = i11322;
                                            i53 = i119;
                                        }
                                        iArr2[i119] = ((LazyListMeasuredItem) arrayDeque.get(i53)).size;
                                        i119++;
                                        i11322 = i52;
                                    }
                                    int i120 = i11322;
                                    int[] iArr3 = new int[size12];
                                    for (int i121 = 0; i121 < size12; i121++) {
                                        iArr3[i121] = 0;
                                    }
                                    if (!z17) {
                                        z12 = z21;
                                        if (horizontal9 == null) {
                                            throw new IllegalArgumentException("null horizontalArrangement when isVertical == false");
                                        }
                                        j3 = j;
                                        i42 = i36;
                                        lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12;
                                        iArr = iArr3;
                                        i41 = i120;
                                        i51 = i111;
                                        i43 = i11222;
                                        lazyLayoutMeasureScopeImpl = lazyLayoutMeasureScopeImpl2;
                                        i44 = m718constrainWidthK40F9xA32;
                                        horizontal9.arrange(lazyLayoutMeasureScopeImpl2, i111, iArr2, LayoutDirection.Ltr, iArr);
                                    } else {
                                        if (vertical102 == null) {
                                            throw new IllegalArgumentException("null verticalArrangement when isVertical == true");
                                        }
                                        z12 = z21;
                                        vertical102.arrange(lazyLayoutMeasureScopeImpl2, i111, iArr2, iArr3);
                                        i51 = i111;
                                        lazyLayoutMeasureScopeImpl = lazyLayoutMeasureScopeImpl2;
                                        j3 = j;
                                        i42 = i36;
                                        lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$12;
                                        i41 = i120;
                                        iArr = iArr3;
                                        i43 = i11222;
                                        i44 = m718constrainWidthK40F9xA32;
                                    }
                                    IntRange indices = ArraysKt.getIndices(iArr);
                                    if (z18) {
                                        indices = new IntProgression(indices.last, indices.first, -indices.step);
                                    }
                                    int i122 = indices.first;
                                    int i123 = indices.last;
                                    int i124 = indices.step;
                                    if ((i124 > 0 && i122 <= i123) || (i124 < 0 && i123 <= i122)) {
                                        while (true) {
                                            int i125 = iArr[i122];
                                            LazyListMeasuredItem lazyListMeasuredItem13 = (LazyListMeasuredItem) arrayDeque.get(!z18 ? i122 : (size12 - i122) - 1);
                                            if (z18) {
                                                i125 = (i51 - i125) - lazyListMeasuredItem13.size;
                                            }
                                            lazyListMeasuredItem13.position(i125, i44, m717constrainHeightK40F9xA);
                                            arrayList222.add(lazyListMeasuredItem13);
                                            if (i122 == i123) {
                                                break;
                                            }
                                            i122 += i124;
                                        }
                                    }
                                }
                                lazyLayoutItemAnimator.onMeasured((int) f3, i44, m717constrainHeightK40F9xA, arrayList222, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1.itemProvider.keyIndexMap, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1, z17, z10, 1, z14, i33, i41, contextScope22, graphicsContext22);
                                if (!z10) {
                                    long m120getMinSizeToFitDisappearingItemsYbymL2g2 = lazyLayoutItemAnimator.m120getMinSizeToFitDisappearingItemsYbymL2g();
                                    if (!IntSize.m582equalsimpl0(m120getMinSizeToFitDisappearingItemsYbymL2g2, 0L)) {
                                        int i126 = z17 ? m717constrainHeightK40F9xA : i44;
                                        int m718constrainWidthK40F9xA2 = MathKt.m718constrainWidthK40F9xA(j2, Math.max(i44, (int) (m120getMinSizeToFitDisappearingItemsYbymL2g2 >> 32)));
                                        m717constrainHeightK40F9xA = MathKt.m717constrainHeightK40F9xA(j2, Math.max(m717constrainHeightK40F9xA, (int) (m120getMinSizeToFitDisappearingItemsYbymL2g2 & 4294967295L)));
                                        int i127 = z17 ? m717constrainHeightK40F9xA : m718constrainWidthK40F9xA2;
                                        if (i127 != i126) {
                                            int size13 = arrayList222.size();
                                            for (int i128 = 0; i128 < size13; i128++) {
                                                LazyListMeasuredItem lazyListMeasuredItem14 = (LazyListMeasuredItem) arrayList222.get(i128);
                                                lazyListMeasuredItem14.mainAxisLayoutSize = i127;
                                                lazyListMeasuredItem14.maxMainAxisOffset = lazyListMeasuredItem14.afterContentPadding + i127;
                                            }
                                        }
                                        i45 = m718constrainWidthK40F9xA2;
                                        if (list11.isEmpty()) {
                                            i46 = i68;
                                            z13 = true;
                                            i47 = 0;
                                            i48 = i2822;
                                            i49 = i42;
                                            lazyListMeasuredItem = null;
                                        } else {
                                            int i129 = ((LazyListMeasuredItem) CollectionsKt.first((List) arrayList222)).index;
                                            int size14 = list11.size();
                                            int i130 = -1;
                                            int i131 = -1;
                                            int i132 = 0;
                                            while (i132 < size14) {
                                                List list16 = list11;
                                                if (((Number) list16.get(i132)).intValue() > i129) {
                                                    break;
                                                }
                                                i131 = ((Number) list16.get(i132)).intValue();
                                                i132++;
                                                i130 = ((Number) ((i132 < 0 || i132 > CollectionsKt__CollectionsKt.getLastIndex(list16)) ? -1 : list16.get(i132))).intValue();
                                                list11 = list16;
                                            }
                                            int size15 = arrayList222.size();
                                            int i133 = -1;
                                            int i134 = Integer.MIN_VALUE;
                                            int i135 = Integer.MIN_VALUE;
                                            for (int i136 = 0; i136 < size15; i136++) {
                                                LazyListMeasuredItem lazyListMeasuredItem15 = (LazyListMeasuredItem) arrayList222.get(i136);
                                                int i137 = lazyListMeasuredItem15.index;
                                                if (i137 == i131) {
                                                    i134 = lazyListMeasuredItem15.offset;
                                                    i133 = i136;
                                                } else if (i137 == i130) {
                                                    i135 = lazyListMeasuredItem15.offset;
                                                }
                                            }
                                            if (i131 == -1) {
                                                i46 = i68;
                                                z13 = true;
                                                lazyListMeasuredItem = null;
                                                i47 = 0;
                                            } else {
                                                LazyListMeasuredItem m111getAndMeasure0kLqBqw4 = lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1.m111getAndMeasure0kLqBqw(j3, i131);
                                                z13 = true;
                                                m111getAndMeasure0kLqBqw4.nonScrollableItem = true;
                                                if (i134 != Integer.MIN_VALUE) {
                                                    i46 = i68;
                                                    i50 = Math.max(i46, i134);
                                                } else {
                                                    i46 = i68;
                                                    i50 = i46;
                                                }
                                                if (i135 != Integer.MIN_VALUE) {
                                                    i50 = Math.min(i50, i135 - m111getAndMeasure0kLqBqw4.size);
                                                }
                                                m111getAndMeasure0kLqBqw4.position(i50, i45, m717constrainHeightK40F9xA);
                                                if (i133 != -1) {
                                                    arrayList222.set(i133, m111getAndMeasure0kLqBqw4);
                                                    i47 = 0;
                                                } else {
                                                    i47 = 0;
                                                    arrayList222.add(0, m111getAndMeasure0kLqBqw4);
                                                }
                                                lazyListMeasuredItem = m111getAndMeasure0kLqBqw4;
                                            }
                                            i48 = i2822;
                                            i49 = i42;
                                        }
                                        ?? r3 = (i48 >= i49 || i41 > i43) ? z13 : i47;
                                        SubcomposeMeasureScope subcomposeMeasureScope42222 = subcomposeMeasureScope3;
                                        MeasureResult layout$12222 = subcomposeMeasureScope42222.layout$1(MathKt.m718constrainWidthK40F9xA(j4, i45 + i59), MathKt.m717constrainHeightK40F9xA(j4, m717constrainHeightK40F9xA + i58), emptyMap, new LazyListMeasureKt$measureLazyList$8(arrayList222, lazyListMeasuredItem, z10, lazyListState3.placementScopeInvalidator));
                                        if (z12) {
                                            subcomposeMeasureScope = subcomposeMeasureScope42222;
                                            arrayList = arrayList222;
                                        } else {
                                            ArrayList arrayList3 = new ArrayList(arrayList222.size());
                                            int size16 = arrayList222.size();
                                            int i138 = i47;
                                            while (i138 < size16) {
                                                Object obj8 = arrayList222.get(i138);
                                                LazyListMeasuredItem lazyListMeasuredItem16 = (LazyListMeasuredItem) obj8;
                                                int i139 = size16;
                                                SubcomposeMeasureScope subcomposeMeasureScope5 = subcomposeMeasureScope42222;
                                                if (lazyListMeasuredItem16.index >= ((LazyListMeasuredItem) arrayDeque.first()).index) {
                                                    if (arrayDeque.isEmpty()) {
                                                        throw new NoSuchElementException("ArrayDeque is empty.");
                                                    }
                                                }
                                                if (lazyListMeasuredItem16 != lazyListMeasuredItem) {
                                                    i138++;
                                                    size16 = i139;
                                                    subcomposeMeasureScope42222 = subcomposeMeasureScope5;
                                                }
                                                arrayList3.add(obj8);
                                                i138++;
                                                size16 = i139;
                                                subcomposeMeasureScope42222 = subcomposeMeasureScope5;
                                            }
                                            subcomposeMeasureScope = subcomposeMeasureScope42222;
                                            arrayList = arrayList3;
                                        }
                                        subcomposeMeasureScope2 = subcomposeMeasureScope;
                                        lazyListState2 = lazyListState3;
                                        lazyListMeasureResult = new LazyListMeasureResult(lazyListMeasuredItem922, i33, r3, f3, layout$12222, f, z20, contextScope22, lazyLayoutMeasureScopeImpl, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1.childConstraints, arrayList, i46, i75, i49, z18, z17 ? orientation222 : orientation22, i61, mo53roundToPx0680j_45);
                                    }
                                }
                                i45 = i44;
                                if (list11.isEmpty()) {
                                }
                                if (i48 >= i49) {
                                }
                                SubcomposeMeasureScope subcomposeMeasureScope422222 = subcomposeMeasureScope3;
                                MeasureResult layout$122222 = subcomposeMeasureScope422222.layout$1(MathKt.m718constrainWidthK40F9xA(j4, i45 + i59), MathKt.m717constrainHeightK40F9xA(j4, m717constrainHeightK40F9xA + i58), emptyMap, new LazyListMeasureKt$measureLazyList$8(arrayList222, lazyListMeasuredItem, z10, lazyListState3.placementScopeInvalidator));
                                if (z12) {
                                }
                                if (z17) {
                                }
                                subcomposeMeasureScope2 = subcomposeMeasureScope;
                                lazyListState2 = lazyListState3;
                                lazyListMeasureResult = new LazyListMeasureResult(lazyListMeasuredItem922, i33, r3, f3, layout$122222, f, z20, contextScope22, lazyLayoutMeasureScopeImpl, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1.childConstraints, arrayList, i46, i75, i49, z18, z17 ? orientation222 : orientation22, i61, mo53roundToPx0680j_45);
                            }
                        }
                        i36 = i65;
                        i37 = i66;
                        z10 = isLookingAhead;
                        list5 = list2;
                        list6 = list4;
                        if (list6 != null) {
                            min2 = ((LazyListMeasuredItem) CollectionsKt.last(list6)).index;
                        }
                        size = list3.size();
                        while (i38 < size) {
                        }
                        if (list6 != null) {
                        }
                        size2 = list7.size();
                        int i110222 = i35;
                        while (i39 < size2) {
                        }
                        if (Intrinsics.areEqual(lazyListMeasuredItem6, arrayDeque.first())) {
                        }
                        if (z17) {
                        }
                        int m718constrainWidthK40F9xA322 = MathKt.m718constrainWidthK40F9xA(j2, i40);
                        if (z17) {
                        }
                        m717constrainHeightK40F9xA = MathKt.m717constrainHeightK40F9xA(j2, i110222);
                        if (!z17) {
                        }
                        int i112222 = i37;
                        int i113222 = i34;
                        if (i113222 >= Math.min(i111, i112222)) {
                        }
                        if (!z11) {
                        }
                        LazyListMeasuredItem lazyListMeasuredItem9222 = lazyListMeasuredItem6;
                        ArrayList arrayList2222 = new ArrayList(list7.size() + list5.size() + arrayDeque.getSize());
                        if (z11) {
                        }
                        lazyLayoutItemAnimator.onMeasured((int) f3, i44, m717constrainHeightK40F9xA, arrayList2222, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1.itemProvider.keyIndexMap, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1, z17, z10, 1, z14, i33, i41, contextScope22, graphicsContext22);
                        if (!z10) {
                        }
                        i45 = i44;
                        if (list11.isEmpty()) {
                        }
                        if (i48 >= i49) {
                        }
                        SubcomposeMeasureScope subcomposeMeasureScope4222222 = subcomposeMeasureScope3;
                        MeasureResult layout$1222222 = subcomposeMeasureScope4222222.layout$1(MathKt.m718constrainWidthK40F9xA(j4, i45 + i59), MathKt.m717constrainHeightK40F9xA(j4, m717constrainHeightK40F9xA + i58), emptyMap, new LazyListMeasureKt$measureLazyList$8(arrayList2222, lazyListMeasuredItem, z10, lazyListState3.placementScopeInvalidator));
                        if (z12) {
                        }
                        if (z17) {
                        }
                        subcomposeMeasureScope2 = subcomposeMeasureScope;
                        lazyListState2 = lazyListState3;
                        lazyListMeasureResult = new LazyListMeasureResult(lazyListMeasuredItem9222, i33, r3, f3, layout$1222222, f, z20, contextScope22, lazyLayoutMeasureScopeImpl, lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1.childConstraints, arrayList, i46, i75, i49, z18, z17 ? orientation222 : orientation22, i61, mo53roundToPx0680j_45);
                    }
                    lazyListState2.applyMeasureResult$foundation_release(lazyListMeasureResult, subcomposeMeasureScope2.isLookingAhead(), false);
                    return lazyListMeasureResult;
                } catch (Throwable th) {
                    SnapshotIdSetKt.restoreNonObservable(currentThreadSnapshot, makeCurrentNonObservable, readObserver);
                    throw th;
                }
            }
        };
        composerImpl2 = composerImpl;
        composerImpl2.updateRememberedValue(obj322);
        rememberedValue4 = obj322;
        Function2 function222 = (Function2) rememberedValue4;
        Orientation orientation22 = z2 ? Orientation.Vertical : Orientation.Horizontal;
        Modifier lazyLayoutSemantics22 = LazyLayoutKt.lazyLayoutSemantics(modifier.then(lazyListState.remeasurementModifier).then(lazyListState.awaitLayoutModifier), kProperty02, lazyLayoutSemanticState2, orientation22, z3, z);
        int i2722 = i202 | ((i16 >> 18) & 112);
        int i2822 = i15;
        z7 = ((((i2722 & 14) ^ 6) <= 4 && composerImpl2.changed(lazyListState)) || (i2722 & 6) == 4) | (((i2722 & 112) ^ 48) <= 32 && composerImpl2.changed(i2822));
        rememberedValue5 = composerImpl.rememberedValue();
        if (!z7) {
        }
        rememberedValue5 = new LazyListBeyondBoundsState(lazyListState, i2822);
        composerImpl2.updateRememberedValue(rememberedValue5);
        LazyLayoutKt.LazyLayout(kProperty02, ImageKt.scrollingContainer(LazyLayoutKt.lazyLayoutBeyondBoundsModifier(lazyLayoutSemantics22, (LazyListBeyondBoundsState) rememberedValue5, lazyListState.beyondBoundsInfo, z, (LayoutDirection) composerImpl2.consume(CompositionLocalsKt.LocalLayoutDirection), orientation22, z3, composerImpl, i14 | i13 | (i16 & 3670016)).then(lazyListState.itemAnimator.modifier), lazyListState, orientation22, z3, z, defaultFlingBehavior, lazyListState.internalInteractionSource, composerImpl), lazyListState.prefetchState, function222, composerImpl, 0);
        i17 = i2822;
        horizontal5 = horizontal4;
        vertical8 = vertical7;
        horizontal6 = horizontal3;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final Object[] access$insertEntryAtIndex(Object[] objArr, int i, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        ArraysKt.copyInto$default(0, i, 6, objArr, objArr2);
        ArraysKt.copyInto(i + 2, i, objArr.length, objArr, objArr2);
        objArr2[i] = obj;
        objArr2[i + 1] = obj2;
        return objArr2;
    }

    public static final Object[] access$removeEntryAtIndex(int i, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 2];
        ArraysKt.copyInto$default(0, i, 6, objArr, objArr2);
        ArraysKt.copyInto(i, i + 2, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public static final Object[] access$removeNodeAtIndex(int i, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 1];
        ArraysKt.copyInto$default(0, i, 6, objArr, objArr2);
        ArraysKt.copyInto(i, i + 1, objArr.length, objArr, objArr2);
        return objArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    public static final boolean calculateIfHorizontallyStacked(ArrayList arrayList) {
        ?? r0;
        long j;
        if (arrayList.size() < 2) {
            return true;
        }
        if (arrayList.size() == 0 || arrayList.size() == 1) {
            r0 = EmptyList.INSTANCE;
        } else {
            r0 = new ArrayList();
            Object obj = arrayList.get(0);
            int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(arrayList);
            int i = 0;
            while (i < lastIndex) {
                i++;
                Object obj2 = arrayList.get(i);
                SemanticsNode semanticsNode = (SemanticsNode) obj2;
                SemanticsNode semanticsNode2 = (SemanticsNode) obj;
                r0.add(new Offset(TsUtil.Offset(Math.abs(Offset.m281getXimpl(semanticsNode2.getBoundsInRoot().m289getCenterF1C5BW0()) - Offset.m281getXimpl(semanticsNode.getBoundsInRoot().m289getCenterF1C5BW0())), Math.abs(Offset.m282getYimpl(semanticsNode2.getBoundsInRoot().m289getCenterF1C5BW0()) - Offset.m282getYimpl(semanticsNode.getBoundsInRoot().m289getCenterF1C5BW0())))));
                obj = obj2;
            }
        }
        if (r0.size() == 1) {
            j = ((Offset) CollectionsKt.first((List) r0)).packedValue;
        } else {
            if (r0.isEmpty()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            Object first = CollectionsKt.first((List) r0);
            int lastIndex2 = CollectionsKt__CollectionsKt.getLastIndex(r0);
            if (1 <= lastIndex2) {
                int i2 = 1;
                while (true) {
                    first = new Offset(Offset.m285plusMKHz9U(((Offset) first).packedValue, ((Offset) r0.get(i2)).packedValue));
                    if (i2 == lastIndex2) {
                        break;
                    }
                    i2++;
                }
            }
            j = ((Offset) first).packedValue;
        }
        return Offset.m282getYimpl(j) < Offset.m281getXimpl(j);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:15|16|17|(1:40)|(6:22|23|24|25|27|28)(2:30|31)) */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
    
        r2 = r1.responseCode;
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0039, code lost:
    
        if (r2 == 307) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
    
        if (r4 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:
    
        r14 = r14 + 1;
        r12 = r12.buildUpon();
        r12.uri = android.net.Uri.parse(r4);
        r12 = r12.build();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0071, code lost:
    
        r15.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0075, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0056, code lost:
    
        r4 = (java.lang.String) r2.get(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0031, code lost:
    
        r12 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0076, code lost:
    
        r13 = androidx.media3.common.util.Util.SDK_INT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0078, code lost:
    
        r15.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x007b, code lost:
    
        throw r12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] executePost(DataSource dataSource, String str, byte[] bArr, Map map) {
        StatsDataSource statsDataSource = new StatsDataSource(dataSource);
        Collections.emptyMap();
        Uri parse = Uri.parse(str);
        Log.checkStateNotNull(parse, "The uri must be set.");
        DataSpec dataSpec = new DataSpec(parse, 2, bArr, map, 0L, -1L, null, 1);
        int i = 0;
        while (true) {
            try {
                DataSourceInputStream dataSourceInputStream = new DataSourceInputStream(statsDataSource, dataSpec);
                byte[] byteArray = ByteStreams.toByteArray(dataSourceInputStream);
                try {
                    dataSourceInputStream.close();
                } catch (IOException unused) {
                }
                return byteArray;
            } catch (Exception e) {
                statsDataSource.lastOpenedUri.getClass();
                statsDataSource.dataSource.getResponseHeaders();
                throw new MediaDrmCallbackException(e);
            }
        }
    }

    public static final float getEllipsizedLeftPadding(Layout layout, int i, Paint paint) {
        float abs;
        float width;
        float lineLeft = layout.getLineLeft(i);
        TextAndroidCanvas textAndroidCanvas = TextLayout_androidKt.SharedTextAndroidCanvas;
        if (layout.getEllipsisCount(i) <= 0 || layout.getParagraphDirection(i) != 1 || lineLeft >= 0.0f) {
            return 0.0f;
        }
        float measureText = paint.measureText("…") + (layout.getPrimaryHorizontal(layout.getEllipsisStart(i) + layout.getLineStart(i)) - lineLeft);
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i);
        if ((paragraphAlignment == null ? -1 : IndentationFixSpan_androidKt$WhenMappings.$EnumSwitchMapping$0[paragraphAlignment.ordinal()]) == 1) {
            abs = Math.abs(lineLeft);
            width = (layout.getWidth() - measureText) / 2.0f;
        } else {
            abs = Math.abs(lineLeft);
            width = layout.getWidth() - measureText;
        }
        return width + abs;
    }

    public static final float getEllipsizedRightPadding(Layout layout, int i, Paint paint) {
        float width;
        float width2;
        TextAndroidCanvas textAndroidCanvas = TextLayout_androidKt.SharedTextAndroidCanvas;
        if (layout.getEllipsisCount(i) <= 0) {
            return 0.0f;
        }
        if (layout.getParagraphDirection(i) != -1 || layout.getWidth() >= layout.getLineRight(i)) {
            return 0.0f;
        }
        float measureText = paint.measureText("…") + (layout.getLineRight(i) - layout.getPrimaryHorizontal(layout.getEllipsisStart(i) + layout.getLineStart(i)));
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i);
        if ((paragraphAlignment != null ? IndentationFixSpan_androidKt$WhenMappings.$EnumSwitchMapping$0[paragraphAlignment.ordinal()] : -1) == 1) {
            width = layout.getWidth() - layout.getLineRight(i);
            width2 = (layout.getWidth() - measureText) / 2.0f;
        } else {
            width = layout.getWidth() - layout.getLineRight(i);
            width2 = layout.getWidth() - measureText;
        }
        return width - width2;
    }

    public static Set getExclusions() {
        try {
            Object invoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (invoke == null) {
                return Collections.emptySet();
            }
            Set set = (Set) invoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.emptySet();
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.emptySet();
        }
    }

    public static final long getSp(double d) {
        return pack((float) d, 4294967296L);
    }

    public static final int indexSegment(int i, int i2) {
        return (i >> i2) & 31;
    }

    public static boolean isFailureToConstructNotProvisionedException(Throwable th) {
        return Util.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/NotProvisionedException;.<init>(");
    }

    public static boolean isFailureToConstructResourceBusyException(Throwable th) {
        return Util.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/ResourceBusyException;.<init>(");
    }

    public static final boolean isSimple(RoundRect roundRect) {
        float m275getXimpl = CornerRadius.m275getXimpl(roundRect.topLeftCornerRadius);
        long j = roundRect.topLeftCornerRadius;
        if (m275getXimpl == CornerRadius.m276getYimpl(j)) {
            float m275getXimpl2 = CornerRadius.m275getXimpl(j);
            long j2 = roundRect.topRightCornerRadius;
            if (m275getXimpl2 == CornerRadius.m275getXimpl(j2) && CornerRadius.m275getXimpl(j) == CornerRadius.m276getYimpl(j2)) {
                float m275getXimpl3 = CornerRadius.m275getXimpl(j);
                long j3 = roundRect.bottomRightCornerRadius;
                if (m275getXimpl3 == CornerRadius.m275getXimpl(j3) && CornerRadius.m275getXimpl(j) == CornerRadius.m276getYimpl(j3)) {
                    float m275getXimpl4 = CornerRadius.m275getXimpl(j);
                    long j4 = roundRect.bottomLeftCornerRadius;
                    if (m275getXimpl4 == CornerRadius.m275getXimpl(j4) && CornerRadius.m275getXimpl(j) == CornerRadius.m276getYimpl(j4)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: isUnspecified--R2X_6o, reason: not valid java name */
    public static final boolean m592isUnspecifiedR2X_6o(long j) {
        TextUnitType[] textUnitTypeArr = TextUnit.TextUnitTypes;
        return (j & 1095216660480L) == 0;
    }

    public static final long pack(float f, long j) {
        long floatToIntBits = j | (Float.floatToIntBits(f) & 4294967295L);
        TextUnitType[] textUnitTypeArr = TextUnit.TextUnitTypes;
        return floatToIntBits;
    }

    public static final void setCollectionItemInfo(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, SemanticsNode semanticsNode) {
        Object obj = semanticsNode.getConfig().props.get(SemanticsProperties.CollectionItemInfo);
        if (obj == null) {
            obj = null;
        }
        if (obj != null) {
            throw new ClassCastException();
        }
        SemanticsNode parent = semanticsNode.getParent();
        if (parent == null) {
            return;
        }
        Object obj2 = parent.getConfig().props.get(SemanticsProperties.SelectableGroup);
        if (obj2 == null) {
            obj2 = null;
        }
        if (obj2 != null) {
            Object obj3 = parent.getConfig().props.get(SemanticsProperties.CollectionInfo);
            CollectionInfo collectionInfo = (CollectionInfo) (obj3 != null ? obj3 : null);
            if (collectionInfo == null || (collectionInfo.rowCount >= 0 && collectionInfo.columnCount >= 0)) {
                if (semanticsNode.getConfig().props.containsKey(SemanticsProperties.Selected)) {
                    ArrayList arrayList = new ArrayList();
                    List children$ui_release$default = SemanticsNode.getChildren$ui_release$default(parent, true, 4);
                    int size = children$ui_release$default.size();
                    int i = 0;
                    for (int i2 = 0; i2 < size; i2++) {
                        SemanticsNode semanticsNode2 = (SemanticsNode) children$ui_release$default.get(i2);
                        if (semanticsNode2.getConfig().props.containsKey(SemanticsProperties.Selected)) {
                            arrayList.add(semanticsNode2);
                            if (semanticsNode2.layoutNode.getPlaceOrder$ui_release() < semanticsNode.layoutNode.getPlaceOrder$ui_release()) {
                                i++;
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    boolean calculateIfHorizontallyStacked = calculateIfHorizontallyStacked(arrayList);
                    int i3 = calculateIfHorizontallyStacked ? 0 : i;
                    int i4 = calculateIfHorizontallyStacked ? i : 0;
                    Object obj4 = semanticsNode.getConfig().props.get(SemanticsProperties.Selected);
                    if (obj4 == null) {
                        obj4 = Boolean.FALSE;
                    }
                    accessibilityNodeInfoCompat.mInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i3, 1, i4, 1, false, ((Boolean) obj4).booleanValue()));
                }
            }
        }
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m593toStringimpl(int i) {
        StringBuilder sb = new StringBuilder("LineBreak(strategy=");
        int i2 = i & 255;
        String str = "Invalid";
        sb.append((Object) (TsUtil.m630equalsimpl0(i2, 1) ? "Strategy.Simple" : TsUtil.m630equalsimpl0(i2, 2) ? "Strategy.HighQuality" : TsUtil.m630equalsimpl0(i2, 3) ? "Strategy.Balanced" : TsUtil.m630equalsimpl0(i2, 0) ? "Strategy.Unspecified" : "Invalid"));
        sb.append(", strictness=");
        int i3 = (i >> 8) & 255;
        sb.append((Object) (IntSizeKt.m586equalsimpl0(i3, 1) ? "Strictness.None" : IntSizeKt.m586equalsimpl0(i3, 2) ? "Strictness.Loose" : IntSizeKt.m586equalsimpl0(i3, 3) ? "Strictness.Normal" : IntSizeKt.m586equalsimpl0(i3, 4) ? "Strictness.Strict" : IntSizeKt.m586equalsimpl0(i3, 0) ? "Strictness.Unspecified" : "Invalid"));
        sb.append(", wordBreak=");
        int i4 = (i >> 16) & 255;
        if (i4 == 1) {
            str = "WordBreak.None";
        } else if (i4 == 2) {
            str = "WordBreak.Phrase";
        } else if (i4 == 0) {
            str = "WordBreak.Unspecified";
        }
        sb.append((Object) str);
        sb.append(')');
        return sb.toString();
    }

    public static final long getSp(int i) {
        return pack(i, 4294967296L);
    }
}
