package androidx.compose.foundation.lazy.layout;

import android.view.View;
import androidx.activity.compose.BackHandlerKt$BackHandler$2$1$invoke$$inlined$onDispose$1;
import androidx.compose.foundation.CanvasKt$Canvas$1;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo;
import androidx.compose.foundation.lazy.layout.LazySaveableStateHolder;
import androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2$1;
import androidx.compose.material3.AlertDialogKt$AlertDialogFlowRow$2;
import androidx.compose.material3.MaterialThemeKt$MaterialTheme$1;
import androidx.compose.material3.MaterialThemeKt$MaterialTheme$2;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DisposableEffectImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.Pending$keyMap$2;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Recomposer$effectJob$1$1;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.runtime.saveable.SaveableStateHolder;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import androidx.compose.runtime.saveable.SaveableStateRegistryKt;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotIdSetKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.PinnableContainerKt;
import androidx.compose.ui.layout.SubcomposeLayoutState;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.loader.app.LoaderManagerImpl;
import coil.ImageLoader$Builder;
import com.google.common.base.Splitter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty0;

/* loaded from: classes.dex */
public abstract class LazyLayoutKt {
    public static final LazyLayoutItemAnimation[] EmptyArray = new LazyLayoutItemAnimation[0];

    public static final void LazyLayout(KProperty0 kProperty0, final Modifier modifier, final LazyLayoutPrefetchState lazyLayoutPrefetchState, final Function2 function2, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(2002163445);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(kProperty0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(lazyLayoutPrefetchState) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changedInstance(function2) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            final MutableState rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(kProperty0, composerImpl);
            LazySaveableStateHolderProvider(ThreadMap_jvmKt.rememberComposableLambda(-1488997347, new Function3() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutKt$LazyLayout$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Modifier then;
                    SaveableStateHolder saveableStateHolder = (SaveableStateHolder) obj;
                    ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                    ((Number) obj3).intValue();
                    Object rememberedValue = composerImpl2.rememberedValue();
                    Object obj4 = Composer$Companion.Empty;
                    if (rememberedValue == obj4) {
                        rememberedValue = new LazyLayoutItemContentFactory(saveableStateHolder, new CoreTextFieldKt$CoreTextField$2$1.AnonymousClass1(rememberUpdatedState, 3));
                        composerImpl2.updateRememberedValue(rememberedValue);
                    }
                    final LazyLayoutItemContentFactory lazyLayoutItemContentFactory = (LazyLayoutItemContentFactory) rememberedValue;
                    Object rememberedValue2 = composerImpl2.rememberedValue();
                    if (rememberedValue2 == obj4) {
                        rememberedValue2 = new SubcomposeLayoutState(new LoaderManagerImpl(lazyLayoutItemContentFactory));
                        composerImpl2.updateRememberedValue(rememberedValue2);
                    }
                    final SubcomposeLayoutState subcomposeLayoutState = (SubcomposeLayoutState) rememberedValue2;
                    final LazyLayoutPrefetchState lazyLayoutPrefetchState2 = LazyLayoutPrefetchState.this;
                    if (lazyLayoutPrefetchState2 != null) {
                        composerImpl2.startReplaceGroup(205264983);
                        composerImpl2.startReplaceGroup(6622915);
                        final PrefetchScheduler prefetchScheduler = PrefetchScheduler_androidKt.RobolectricImpl;
                        if (prefetchScheduler != null) {
                            composerImpl2.startReplaceGroup(1213893039);
                            composerImpl2.end(false);
                        } else {
                            composerImpl2.startReplaceGroup(1213931944);
                            View view = (View) composerImpl2.consume(AndroidCompositionLocals_androidKt.LocalView);
                            boolean changed = composerImpl2.changed(view);
                            Object rememberedValue3 = composerImpl2.rememberedValue();
                            if (changed || rememberedValue3 == obj4) {
                                rememberedValue3 = new AndroidPrefetchScheduler(view);
                                composerImpl2.updateRememberedValue(rememberedValue3);
                            }
                            prefetchScheduler = (AndroidPrefetchScheduler) rememberedValue3;
                            composerImpl2.end(false);
                        }
                        composerImpl2.end(false);
                        Object[] objArr = {lazyLayoutPrefetchState2, lazyLayoutItemContentFactory, subcomposeLayoutState, prefetchScheduler};
                        boolean changed2 = composerImpl2.changed(lazyLayoutPrefetchState2) | composerImpl2.changedInstance(lazyLayoutItemContentFactory) | composerImpl2.changedInstance(subcomposeLayoutState) | composerImpl2.changedInstance(prefetchScheduler);
                        Object rememberedValue4 = composerImpl2.rememberedValue();
                        if (changed2 || rememberedValue4 == obj4) {
                            rememberedValue4 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutKt$LazyLayout$3$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj5) {
                                    ImageLoader$Builder imageLoader$Builder = new ImageLoader$Builder(lazyLayoutItemContentFactory, subcomposeLayoutState, prefetchScheduler);
                                    LazyLayoutPrefetchState lazyLayoutPrefetchState3 = LazyLayoutPrefetchState.this;
                                    lazyLayoutPrefetchState3.prefetchHandleProvider = imageLoader$Builder;
                                    return new BackHandlerKt$BackHandler$2$1$invoke$$inlined$onDispose$1(3, lazyLayoutPrefetchState3);
                                }
                            };
                            composerImpl2.updateRememberedValue(rememberedValue4);
                        }
                        Function1 function1 = (Function1) rememberedValue4;
                        boolean z = false;
                        for (Object obj5 : Arrays.copyOf(objArr, 4)) {
                            z |= composerImpl2.changed(obj5);
                        }
                        Object rememberedValue5 = composerImpl2.rememberedValue();
                        if (z || rememberedValue5 == obj4) {
                            composerImpl2.updateRememberedValue(new DisposableEffectImpl(function1));
                        }
                        composerImpl2.end(false);
                    } else {
                        composerImpl2.startReplaceGroup(205858881);
                        composerImpl2.end(false);
                    }
                    int i3 = LazyLayoutPrefetchStateKt.$r8$clinit;
                    Modifier modifier2 = modifier;
                    if (lazyLayoutPrefetchState2 != null && (then = modifier2.then(new TraversablePrefetchStateModifierElement(lazyLayoutPrefetchState2))) != null) {
                        modifier2 = then;
                    }
                    boolean changed3 = composerImpl2.changed(lazyLayoutItemContentFactory);
                    Object obj6 = function2;
                    boolean changed4 = changed3 | composerImpl2.changed(obj6);
                    Object rememberedValue6 = composerImpl2.rememberedValue();
                    if (changed4 || rememberedValue6 == obj4) {
                        rememberedValue6 = new MaterialThemeKt$MaterialTheme$1(lazyLayoutItemContentFactory, 6, obj6);
                        composerImpl2.updateRememberedValue(rememberedValue6);
                    }
                    LayoutIdKt.SubcomposeLayout(subcomposeLayoutState, modifier2, (Function2) rememberedValue6, composerImpl2, 8);
                    return Unit.INSTANCE;
                }
            }, composerImpl), composerImpl, 6);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MaterialThemeKt$MaterialTheme$2(kProperty0, modifier, lazyLayoutPrefetchState, function2, i, 2);
        }
    }

    public static final void LazyLayoutPinnableItem(Object obj, int i, LazyLayoutPinnedItemList lazyLayoutPinnedItemList, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i2) {
        int i3;
        composerImpl.startRestartGroup(-2079116560);
        if ((i2 & 6) == 0) {
            i3 = (composerImpl.changedInstance(obj) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerImpl.changed(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerImpl.changedInstance(lazyLayoutPinnedItemList) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= composerImpl.changedInstance(composableLambdaImpl) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            boolean changed = composerImpl.changed(obj) | composerImpl.changed(lazyLayoutPinnedItemList);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj2 = Composer$Companion.Empty;
            if (changed || rememberedValue == obj2) {
                rememberedValue = new LazyLayoutPinnableItem(obj, lazyLayoutPinnedItemList);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            LazyLayoutPinnableItem lazyLayoutPinnableItem = (LazyLayoutPinnableItem) rememberedValue;
            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = lazyLayoutPinnableItem.index$delegate;
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = lazyLayoutPinnableItem.parentHandle$delegate;
            ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = lazyLayoutPinnableItem._parentPinnableContainer$delegate;
            parcelableSnapshotMutableIntState.setIntValue(i);
            ProvidableCompositionLocal providableCompositionLocal = PinnableContainerKt.LocalPinnableContainer;
            LazyLayoutPinnableItem lazyLayoutPinnableItem2 = (LazyLayoutPinnableItem) composerImpl.consume(providableCompositionLocal);
            Snapshot currentThreadSnapshot = SnapshotIdSetKt.getCurrentThreadSnapshot();
            Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
            Snapshot makeCurrentNonObservable = SnapshotIdSetKt.makeCurrentNonObservable(currentThreadSnapshot);
            try {
                if (lazyLayoutPinnableItem2 != ((LazyLayoutPinnableItem) parcelableSnapshotMutableState2.getValue())) {
                    parcelableSnapshotMutableState2.setValue(lazyLayoutPinnableItem2);
                    if (lazyLayoutPinnableItem.pinsCount$delegate.getIntValue() > 0) {
                        LazyLayoutPinnableItem lazyLayoutPinnableItem3 = (LazyLayoutPinnableItem) parcelableSnapshotMutableState.getValue();
                        if (lazyLayoutPinnableItem3 != null) {
                            lazyLayoutPinnableItem3.release();
                        }
                        if (lazyLayoutPinnableItem2 != null) {
                            lazyLayoutPinnableItem2.pin();
                        } else {
                            lazyLayoutPinnableItem2 = null;
                        }
                        parcelableSnapshotMutableState.setValue(lazyLayoutPinnableItem2);
                    }
                }
                SnapshotIdSetKt.restoreNonObservable(currentThreadSnapshot, makeCurrentNonObservable, readObserver);
                boolean changed2 = composerImpl.changed(lazyLayoutPinnableItem);
                Object rememberedValue2 = composerImpl.rememberedValue();
                if (changed2 || rememberedValue2 == obj2) {
                    rememberedValue2 = new Recomposer$effectJob$1$1(14, lazyLayoutPinnableItem);
                    composerImpl.updateRememberedValue(rememberedValue2);
                }
                AnchoredGroupPath.DisposableEffect(lazyLayoutPinnableItem, (Function1) rememberedValue2, composerImpl);
                AnchoredGroupPath.CompositionLocalProvider(providableCompositionLocal.defaultProvidedValue$runtime_release(lazyLayoutPinnableItem), composableLambdaImpl, composerImpl, ((i3 >> 6) & 112) | 8);
            } catch (Throwable th) {
                SnapshotIdSetKt.restoreNonObservable(currentThreadSnapshot, makeCurrentNonObservable, readObserver);
                throw th;
            }
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new LazyLayoutItemContentFactoryKt$SkippableItem$2(obj, i, lazyLayoutPinnedItemList, composableLambdaImpl, i2);
        }
    }

    public static final void LazySaveableStateHolderProvider(ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i) {
        int i2;
        int i3 = 7;
        int i4 = 1;
        composerImpl.startRestartGroup(674185128);
        int i5 = 6;
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(composableLambdaImpl) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            ProvidableCompositionLocal providableCompositionLocal = SaveableStateRegistryKt.LocalSaveableStateRegistry;
            SaveableStateRegistry saveableStateRegistry = (SaveableStateRegistry) composerImpl.consume(providableCompositionLocal);
            Object[] objArr = {saveableStateRegistry};
            LazySaveableStateHolder$Companion$saver$1 lazySaveableStateHolder$Companion$saver$1 = LazySaveableStateHolder$Companion$saver$1.INSTANCE;
            LazySaveableStateHolder.AnonymousClass1 anonymousClass1 = new LazySaveableStateHolder.AnonymousClass1(saveableStateRegistry, i4);
            LoaderManagerImpl loaderManagerImpl = SaverKt.AutoSaver;
            LoaderManagerImpl loaderManagerImpl2 = new LoaderManagerImpl(lazySaveableStateHolder$Companion$saver$1, i5, anonymousClass1);
            boolean changedInstance = composerImpl.changedInstance(saveableStateRegistry);
            Object rememberedValue = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new Pending$keyMap$2(i3, saveableStateRegistry);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            Object obj = (LazySaveableStateHolder) MathHelpersKt.rememberSaveable(objArr, loaderManagerImpl2, (Function0) rememberedValue, composerImpl, 0, 4);
            AnchoredGroupPath.CompositionLocalProvider(providableCompositionLocal.defaultProvidedValue$runtime_release(obj), ThreadMap_jvmKt.rememberComposableLambda(1863926504, new MaterialThemeKt$MaterialTheme$1(obj, i3, composableLambdaImpl), composerImpl), composerImpl, 56);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new AlertDialogKt$AlertDialogFlowRow$2(i, 1, composableLambdaImpl);
        }
    }

    /* renamed from: access$SkippableItem-JVlU9Rs, reason: not valid java name */
    public static final void m121access$SkippableItemJVlU9Rs(LazyLayoutItemProvider lazyLayoutItemProvider, Object obj, int i, Object obj2, ComposerImpl composerImpl, int i2) {
        int i3;
        composerImpl.startRestartGroup(1439843069);
        if ((i2 & 6) == 0) {
            i3 = (composerImpl.changed(lazyLayoutItemProvider) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerImpl.changed(obj) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerImpl.changed(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= composerImpl.changed(obj2) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            ((SaveableStateHolder) obj).SaveableStateProvider(obj2, ThreadMap_jvmKt.rememberComposableLambda(980966366, new CanvasKt$Canvas$1(i, lazyLayoutItemProvider, obj2), composerImpl), composerImpl, 48);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new LazyLayoutItemContentFactoryKt$SkippableItem$2(lazyLayoutItemProvider, obj, i, obj2, i2);
        }
    }

    public static final int access$binarySearch(int i, MutableVector mutableVector) {
        int i2 = mutableVector.size - 1;
        int i3 = 0;
        while (i3 < i2) {
            int i4 = ((i2 - i3) / 2) + i3;
            Object[] objArr = mutableVector.content;
            int i5 = ((IntervalList$Interval) objArr[i4]).startIndex;
            if (i5 != i) {
                if (i5 < i) {
                    i3 = i4 + 1;
                    if (i < ((IntervalList$Interval) objArr[i3]).startIndex) {
                    }
                } else {
                    i2 = i4 - 1;
                }
            }
            return i4;
        }
        return i3;
    }

    public static final List calculateLazyLayoutPinnedIndices(LazyLayoutItemProvider lazyLayoutItemProvider, LazyLayoutPinnedItemList lazyLayoutPinnedItemList, LazyLayoutBeyondBoundsInfo lazyLayoutBeyondBoundsInfo) {
        IntRange intRange;
        if (!lazyLayoutBeyondBoundsInfo.beyondBoundsItems.isNotEmpty() && lazyLayoutPinnedItemList.items.isEmpty()) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        MutableVector mutableVector = lazyLayoutBeyondBoundsInfo.beyondBoundsItems;
        if (!mutableVector.isNotEmpty()) {
            intRange = IntRange.EMPTY;
        } else {
            if (mutableVector.isEmpty()) {
                throw new NoSuchElementException("MutableVector is empty.");
            }
            Object[] objArr = mutableVector.content;
            int i = ((LazyLayoutBeyondBoundsInfo.Interval) objArr[0]).start;
            int i2 = mutableVector.size;
            if (i2 > 0) {
                int i3 = 0;
                do {
                    int i4 = ((LazyLayoutBeyondBoundsInfo.Interval) objArr[i3]).start;
                    if (i4 < i) {
                        i = i4;
                    }
                    i3++;
                } while (i3 < i2);
            }
            if (i < 0) {
                throw new IllegalArgumentException("negative minIndex");
            }
            if (mutableVector.isEmpty()) {
                throw new NoSuchElementException("MutableVector is empty.");
            }
            Object[] objArr2 = mutableVector.content;
            int i5 = ((LazyLayoutBeyondBoundsInfo.Interval) objArr2[0]).end;
            int i6 = mutableVector.size;
            if (i6 > 0) {
                int i7 = 0;
                do {
                    int i8 = ((LazyLayoutBeyondBoundsInfo.Interval) objArr2[i7]).end;
                    if (i8 > i5) {
                        i5 = i8;
                    }
                    i7++;
                } while (i7 < i6);
            }
            intRange = new IntRange(i, Math.min(i5, lazyLayoutItemProvider.getItemCount() - 1), 1);
        }
        int size = lazyLayoutPinnedItemList.items.size();
        for (int i9 = 0; i9 < size; i9++) {
            LazyLayoutPinnableItem lazyLayoutPinnableItem = (LazyLayoutPinnableItem) lazyLayoutPinnedItemList.get(i9);
            int findIndexByKey = findIndexByKey(lazyLayoutPinnableItem.index$delegate.getIntValue(), lazyLayoutItemProvider, lazyLayoutPinnableItem.key);
            int i10 = intRange.first;
            if ((findIndexByKey > intRange.last || i10 > findIndexByKey) && findIndexByKey >= 0 && findIndexByKey < lazyLayoutItemProvider.getItemCount()) {
                arrayList.add(Integer.valueOf(findIndexByKey));
            }
        }
        int i11 = intRange.first;
        int i12 = intRange.last;
        if (i11 <= i12) {
            while (true) {
                arrayList.add(Integer.valueOf(i11));
                if (i11 == i12) {
                    break;
                }
                i11++;
            }
        }
        return arrayList;
    }

    public static final int findIndexByKey(int i, LazyLayoutItemProvider lazyLayoutItemProvider, Object obj) {
        int index;
        return (obj == null || lazyLayoutItemProvider.getItemCount() == 0 || (i < lazyLayoutItemProvider.getItemCount() && obj.equals(lazyLayoutItemProvider.getKey(i))) || (index = lazyLayoutItemProvider.getIndex(obj)) == -1) ? i : index;
    }

    public static final Modifier lazyLayoutBeyondBoundsModifier(Modifier modifier, LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsState, LazyLayoutBeyondBoundsInfo lazyLayoutBeyondBoundsInfo, boolean z, LayoutDirection layoutDirection, Orientation orientation, boolean z2, ComposerImpl composerImpl, int i) {
        if (!z2) {
            composerImpl.startReplaceGroup(-1890658823);
            composerImpl.end(false);
            return modifier;
        }
        composerImpl.startReplaceGroup(-1890632411);
        boolean z3 = true;
        boolean z4 = ((((i & 112) ^ 48) > 32 && composerImpl.changed(lazyLayoutBeyondBoundsState)) || (i & 48) == 32) | ((((i & 896) ^ 384) > 256 && composerImpl.changed(lazyLayoutBeyondBoundsInfo)) || (i & 384) == 256) | ((((i & 7168) ^ 3072) > 2048 && composerImpl.changed(z)) || (i & 3072) == 2048) | ((((57344 & i) ^ 24576) > 16384 && composerImpl.changed(layoutDirection)) || (i & 24576) == 16384);
        if ((((458752 & i) ^ 196608) <= 131072 || !composerImpl.changed(orientation)) && (i & 196608) != 131072) {
            z3 = false;
        }
        boolean z5 = z4 | z3;
        Object rememberedValue = composerImpl.rememberedValue();
        if (z5 || rememberedValue == Composer$Companion.Empty) {
            rememberedValue = new LazyLayoutBeyondBoundsModifierLocal(lazyLayoutBeyondBoundsState, lazyLayoutBeyondBoundsInfo, z, layoutDirection, orientation);
            composerImpl.updateRememberedValue(rememberedValue);
        }
        Modifier then = modifier.then((LazyLayoutBeyondBoundsModifierLocal) rememberedValue);
        composerImpl.end(false);
        return then;
    }

    public static final Modifier lazyLayoutSemantics(Modifier modifier, KProperty0 kProperty0, LazyLayoutSemanticState lazyLayoutSemanticState, Orientation orientation, boolean z, boolean z2) {
        return modifier.then(new LazyLayoutSemanticsModifier(kProperty0, lazyLayoutSemanticState, orientation, z, z2));
    }

    public Object getContentType(int i) {
        IntervalList$Interval intervalList$Interval = getIntervals$1().get(i);
        return intervalList$Interval.value.getType().invoke(Integer.valueOf(i - intervalList$Interval.startIndex));
    }

    public abstract Splitter getIntervals$1();

    public Object getKey(int i) {
        Object invoke;
        IntervalList$Interval intervalList$Interval = getIntervals$1().get(i);
        int i2 = i - intervalList$Interval.startIndex;
        Function1 key = intervalList$Interval.value.getKey();
        return (key == null || (invoke = key.invoke(Integer.valueOf(i2))) == null) ? new DefaultLazyKey(i) : invoke;
    }
}
