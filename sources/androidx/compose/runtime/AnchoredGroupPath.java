package androidx.compose.runtime;

import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSetKt;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.CanvasKt$Canvas$1;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ComposerImpl.CompositionContextImpl;
import androidx.compose.runtime.changelist.ChangeList;
import androidx.compose.runtime.changelist.Operation;
import androidx.compose.runtime.changelist.Operations;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.ui.node.NodeChain;
import androidx.tracing.Trace;
import coil.ImageLoader$Builder;
import coil.memory.RealWeakMemoryCache;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.internal.ContextScope;
import okhttp3.ConnectionPool;

/* loaded from: classes.dex */
public final class AnchoredGroupPath {
    public static final OpaqueKey invocation = new OpaqueKey("provider");
    public static final OpaqueKey provider = new OpaqueKey("provider");
    public static final OpaqueKey compositionLocalMap = new OpaqueKey("compositionLocalMap");
    public static final OpaqueKey providerMaps = new OpaqueKey("providers");
    public static final OpaqueKey reference = new OpaqueKey("reference");
    public static final ComposerKt$$ExternalSyntheticLambda1 InvalidationLocationAscending = new ComposerKt$$ExternalSyntheticLambda1(0);
    public static final Object PendingApplyNoModifications = new Object();
    public static final DisposableEffectScope InternalDisposableEffectScope = new DisposableEffectScope();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v4, types: [androidx.compose.runtime.PersistentCompositionLocalMap, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void CompositionLocalProvider(ProvidedValue[] providedValueArr, Function2 function2, ComposerImpl composerImpl, int i) {
        PersistentCompositionLocalHashMap updateProviderMapGroup;
        boolean z;
        RecomposeScopeImpl endRestartGroup;
        composerImpl.startRestartGroup(-1390796515);
        PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
        composerImpl.startGroup(201, provider);
        if (composerImpl.inserting) {
            updateProviderMapGroup = composerImpl.updateProviderMapGroup(currentCompositionLocalScope, updateCompositionMap(providedValueArr, currentCompositionLocalScope, PersistentCompositionLocalHashMap.Empty));
            composerImpl.writerHasAProvider = true;
        } else {
            SlotReader slotReader = composerImpl.reader;
            Object groupGet = slotReader.groupGet(slotReader.currentGroup, 0);
            Intrinsics.checkNotNull(groupGet, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            ?? r1 = (PersistentCompositionLocalMap) groupGet;
            SlotReader slotReader2 = composerImpl.reader;
            Object groupGet2 = slotReader2.groupGet(slotReader2.currentGroup, 1);
            Intrinsics.checkNotNull(groupGet2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            PersistentCompositionLocalMap persistentCompositionLocalMap = (PersistentCompositionLocalMap) groupGet2;
            PersistentCompositionLocalHashMap updateCompositionMap = updateCompositionMap(providedValueArr, currentCompositionLocalScope, persistentCompositionLocalMap);
            if (composerImpl.getSkipping() && !composerImpl.reusing && persistentCompositionLocalMap.equals(updateCompositionMap)) {
                composerImpl.groupNodeCount = composerImpl.reader.skipGroup() + composerImpl.groupNodeCount;
                updateProviderMapGroup = r1;
            } else {
                updateProviderMapGroup = composerImpl.updateProviderMapGroup(currentCompositionLocalScope, updateCompositionMap);
                if (composerImpl.reusing || !Intrinsics.areEqual(updateProviderMapGroup, (Object) r1)) {
                    z = true;
                    if (z && !composerImpl.inserting) {
                        composerImpl.recordProviderUpdate(updateProviderMapGroup);
                    }
                    boolean z2 = composerImpl.providersInvalid;
                    IntStack intStack = composerImpl.providersInvalidStack;
                    intStack.push(z2 ? 1 : 0);
                    composerImpl.providersInvalid = z;
                    composerImpl.providerCache = updateProviderMapGroup;
                    composerImpl.m238startBaiHCIY(compositionLocalMap, 202, updateProviderMapGroup, 0);
                    function2.invoke(composerImpl, Integer.valueOf((i >> 3) & 14));
                    composerImpl.end(false);
                    composerImpl.end(false);
                    composerImpl.providersInvalid = intStack.pop() != 0;
                    composerImpl.providerCache = null;
                    endRestartGroup = composerImpl.endRestartGroup();
                    if (endRestartGroup == null) {
                        endRestartGroup.block = new CanvasKt$Canvas$1(providedValueArr, function2, i, 7);
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        if (z) {
            composerImpl.recordProviderUpdate(updateProviderMapGroup);
        }
        boolean z22 = composerImpl.providersInvalid;
        IntStack intStack2 = composerImpl.providersInvalidStack;
        intStack2.push(z22 ? 1 : 0);
        composerImpl.providersInvalid = z;
        composerImpl.providerCache = updateProviderMapGroup;
        composerImpl.m238startBaiHCIY(compositionLocalMap, 202, updateProviderMapGroup, 0);
        function2.invoke(composerImpl, Integer.valueOf((i >> 3) & 14));
        composerImpl.end(false);
        composerImpl.end(false);
        composerImpl.providersInvalid = intStack2.pop() != 0;
        composerImpl.providerCache = null;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void DisposableEffect(Object obj, Function1 function1, ComposerImpl composerImpl) {
        boolean changed = composerImpl.changed(obj);
        Object rememberedValue = composerImpl.rememberedValue();
        if (changed || rememberedValue == Composer$Companion.Empty) {
            rememberedValue = new DisposableEffectImpl(function1);
            composerImpl.updateRememberedValue(rememberedValue);
        }
    }

    public static final void LaunchedEffect(ComposerImpl composerImpl, Object obj, Function2 function2) {
        CoroutineContext effectCoroutineContext = composerImpl.parentContext.getEffectCoroutineContext();
        boolean changed = composerImpl.changed(obj);
        Object rememberedValue = composerImpl.rememberedValue();
        if (changed || rememberedValue == Composer$Companion.Empty) {
            rememberedValue = new LaunchedEffectImpl(effectCoroutineContext, function2);
            composerImpl.updateRememberedValue(rememberedValue);
        }
    }

    public static final void SideEffect(Function0 function0, ComposerImpl composerImpl) {
        ChangeList changeList = composerImpl.changeListWriter.changeList;
        changeList.getClass();
        Operation.SideEffect sideEffect = Operation.SideEffect.INSTANCE;
        Operations operations = changeList.operations;
        operations.pushOp(sideEffect);
        Trace.m645setObjectDKhxnng(operations, 0, function0);
        int i = operations.pushedIntMask;
        int i2 = sideEffect.ints;
        int access$createExpectedArgMask = Operations.access$createExpectedArgMask(operations, i2);
        int i3 = sideEffect.objects;
        if (i == access$createExpectedArgMask && operations.pushedObjectMask == Operations.access$createExpectedArgMask(operations, i3)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            if (((1 << i5) & operations.pushedIntMask) != 0) {
                if (i4 > 0) {
                    sb.append(", ");
                }
                sb.append(sideEffect.mo239intParamNamew8GmfQM(i5));
                i4++;
            }
        }
        String sb2 = sb.toString();
        StringBuilder m = Scale$$ExternalSyntheticOutline0.m(sb2, "StringBuilder().apply(builderAction).toString()");
        int i6 = 0;
        for (int i7 = 0; i7 < i3; i7++) {
            if (((1 << i7) & operations.pushedObjectMask) != 0) {
                if (i4 > 0) {
                    m.append(", ");
                }
                m.append(sideEffect.mo240objectParamName31yXWZQ(i7));
                i6++;
            }
        }
        String sb3 = m.toString();
        Intrinsics.checkNotNullExpressionValue(sb3, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb4 = new StringBuilder("Error while pushing ");
        sb4.append(sideEffect);
        sb4.append(". Not all arguments were provided. Missing ");
        Scale$$ExternalSyntheticOutline0.m(sb4, i4, " int arguments (", sb2, ") and ");
        Scale$$ExternalSyntheticOutline0.m$1(sb4, i6, " object arguments (", sb3, ").");
        throw null;
    }

    public static final boolean access$containsMark(int[] iArr, int i) {
        return (iArr[(i * 5) + 1] & 67108864) != 0;
    }

    public static final int access$dataAnchor(int[] iArr, int i) {
        return iArr[(i * 5) + 4];
    }

    public static final int access$groupSize(int[] iArr, int i) {
        return iArr[(i * 5) + 3];
    }

    public static final boolean access$hasAux(int[] iArr, int i) {
        return (iArr[(i * 5) + 1] & 268435456) != 0;
    }

    public static final boolean access$hasObjectKey(int[] iArr, int i) {
        return (iArr[(i * 5) + 1] & 536870912) != 0;
    }

    public static final boolean access$isNode(int[] iArr, int i) {
        return (iArr[(i * 5) + 1] & 1073741824) != 0;
    }

    public static final int access$locationOf(ArrayList arrayList, int i, int i2) {
        int search = search(arrayList, i, i2);
        return search >= 0 ? search : -(search + 1);
    }

    public static final int access$nodeCount(int[] iArr, int i) {
        return iArr[(i * 5) + 1] & 67108863;
    }

    public static final int access$parentAnchor(int[] iArr, int i) {
        return iArr[(i * 5) + 2];
    }

    public static final void access$removeRange(ArrayList arrayList, int i, int i2) {
        int findLocation = findLocation(i, arrayList);
        if (findLocation < 0) {
            findLocation = -(findLocation + 1);
        }
        while (findLocation < arrayList.size() && ((Invalidation) arrayList.get(findLocation)).location < i2) {
            arrayList.remove(findLocation);
        }
    }

    public static final int access$slotAnchor(int[] iArr, int i) {
        int i2 = i * 5;
        return countOneBits(iArr[i2 + 1] >> 28) + iArr[i2 + 4];
    }

    public static final void access$updateGroupSize(int[] iArr, int i, int i2) {
        runtimeCheck(i2 >= 0);
        iArr[(i * 5) + 3] = i2;
    }

    public static final void access$updateNodeCount(int[] iArr, int i, int i2) {
        runtimeCheck(i2 >= 0 && i2 < 67108863);
        int i3 = (i * 5) + 1;
        iArr[i3] = i2 | (iArr[i3] & (-67108864));
    }

    public static final void composeImmediateRuntimeError(String str) {
        throw new ComposeRuntimeError(Scale$$ExternalSyntheticOutline0.m("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static final void composeRuntimeError(String str) {
        throw new ComposeRuntimeError(Scale$$ExternalSyntheticOutline0.m("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static final int countOneBits(int i) {
        switch (i) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return 0;
            case 1:
            case 2:
            case 4:
                return 1;
            case 3:
            case OffsetKt.Right /* 5 */:
            case OffsetKt.End /* 6 */:
                return 2;
            default:
                return 3;
        }
    }

    public static final ContextScope createCompositionCoroutineScope(ComposerImpl composerImpl) {
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        Job.Key key = Job.Key.$$INSTANCE;
        CoroutineContext effectCoroutineContext = composerImpl.parentContext.getEffectCoroutineContext();
        return JobKt.CoroutineScope(effectCoroutineContext.plus(new JobImpl((Job) effectCoroutineContext.get(key))).plus(emptyCoroutineContext));
    }

    public static final long currentThreadId() {
        return Thread.currentThread().getId();
    }

    public static final void deactivateCurrentGroup(SlotWriter slotWriter, NodeChain nodeChain) {
        int i;
        int i2;
        int i3;
        int i4 = slotWriter.currentGroup;
        int i5 = slotWriter.currentGroupEnd;
        while (i4 < i5) {
            Object node = slotWriter.node(i4);
            if (node instanceof ComposeNodeLifecycleCallback) {
                nodeChain.recordLeaving((ComposeNodeLifecycleCallback) node, slotWriter.getSlotsSize() - slotWriter.slotIndex(slotWriter.groups, slotWriter.groupIndexToAddress(i4)), -1, -1);
            }
            int slotIndex = slotWriter.slotIndex(slotWriter.groups, slotWriter.groupIndexToAddress(i4));
            int i6 = i4 + 1;
            int dataIndex = slotWriter.dataIndex(slotWriter.groups, slotWriter.groupIndexToAddress(i6));
            int i7 = slotIndex;
            while (i7 < dataIndex) {
                int i8 = i7 - slotIndex;
                Object obj = slotWriter.slots[slotWriter.dataIndexToDataAddress(i7)];
                boolean z = obj instanceof RememberObserverHolder;
                NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
                if (z) {
                    RememberObserverHolder rememberObserverHolder = (RememberObserverHolder) obj;
                    RememberObserver rememberObserver = rememberObserverHolder.wrapped;
                    if (rememberObserver instanceof ComposerImpl.CompositionContextHolder) {
                        i = i5;
                    } else {
                        int dataIndexToDataAddress = slotWriter.dataIndexToDataAddress(slotWriter.slotIndexOfGroupSlotIndex(i4, i8));
                        Object[] objArr = slotWriter.slots;
                        i = i5;
                        Object obj2 = objArr[dataIndexToDataAddress];
                        objArr[dataIndexToDataAddress] = neverEqualPolicy;
                        if (obj != obj2) {
                            composeImmediateRuntimeError("Slot table is out of sync");
                            throw null;
                        }
                        int slotsSize = slotWriter.getSlotsSize() - i8;
                        Anchor anchor = rememberObserverHolder.after;
                        if (anchor == null || !anchor.getValid()) {
                            i2 = -1;
                            i3 = -1;
                        } else {
                            i2 = slotWriter.anchorIndex(anchor);
                            i3 = slotWriter.getSlotsSize() - slotWriter.dataIndex(slotWriter.groups, slotWriter.groupIndexToAddress(slotWriter.groupSize(i2) + i2));
                        }
                        nodeChain.recordLeaving(rememberObserver, slotsSize, i2, i3);
                    }
                } else {
                    i = i5;
                    if (obj instanceof RecomposeScopeImpl) {
                        int dataIndexToDataAddress2 = slotWriter.dataIndexToDataAddress(slotWriter.slotIndexOfGroupSlotIndex(i4, i8));
                        Object[] objArr2 = slotWriter.slots;
                        Object obj3 = objArr2[dataIndexToDataAddress2];
                        objArr2[dataIndexToDataAddress2] = neverEqualPolicy;
                        if (obj != obj3) {
                            composeImmediateRuntimeError("Slot table is out of sync");
                            throw null;
                        }
                        ((RecomposeScopeImpl) obj).release();
                    } else {
                        continue;
                    }
                }
                i7++;
                i5 = i;
            }
            i4 = i6;
        }
    }

    public static final MutableVector derivedStateObservers() {
        ImageLoader$Builder imageLoader$Builder = SnapshotStateKt__DerivedStateKt.derivedStateObservers;
        MutableVector mutableVector = (MutableVector) imageLoader$Builder.get();
        if (mutableVector != null) {
            return mutableVector;
        }
        MutableVector mutableVector2 = new MutableVector(new ComposerImpl$derivedStateObserver$1[0]);
        imageLoader$Builder.set(mutableVector2);
        return mutableVector2;
    }

    public static final DerivedSnapshotState derivedStateOf(Function0 function0) {
        ImageLoader$Builder imageLoader$Builder = SnapshotStateKt__DerivedStateKt.calculationBlockNestedLevel;
        return new DerivedSnapshotState(null, function0);
    }

    public static final int findLocation(int i, ArrayList arrayList) {
        int size = arrayList.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            int compare = Intrinsics.compare(((Invalidation) arrayList.get(i3)).location, i);
            if (compare < 0) {
                i2 = i3 + 1;
            } else {
                if (compare <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final MonotonicFrameClock getMonotonicFrameClock(CoroutineContext coroutineContext) {
        MonotonicFrameClock monotonicFrameClock = (MonotonicFrameClock) coroutineContext.get(NeverEqualPolicy.$$INSTANCE);
        if (monotonicFrameClock != null) {
            return monotonicFrameClock;
        }
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
    }

    public static final void invokeComposable(ComposerImpl composerImpl, Function2 function2) {
        Intrinsics.checkNotNull(function2, "null cannot be cast to non-null type kotlin.Function2<androidx.compose.runtime.Composer, kotlin.Int, kotlin.Unit>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(2, function2);
        function2.invoke(composerImpl, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List moveGroup(SlotWriter slotWriter, int i, SlotWriter slotWriter2, boolean z, boolean z2, boolean z3) {
        EmptyList emptyList;
        boolean removeGroups;
        int i2;
        int i3;
        int i4;
        int groupSize = slotWriter.groupSize(i);
        int i5 = i + groupSize;
        int dataIndex = slotWriter.dataIndex(slotWriter.groups, slotWriter.groupIndexToAddress(i));
        int dataIndex2 = slotWriter.dataIndex(slotWriter.groups, slotWriter.groupIndexToAddress(i5));
        int i6 = dataIndex2 - dataIndex;
        boolean z4 = i >= 0 && (slotWriter.groups[(slotWriter.groupIndexToAddress(i) * 5) + 1] & 201326592) != 0;
        slotWriter2.insertGroups(groupSize);
        slotWriter2.insertSlots(i6, slotWriter2.currentGroup);
        if (slotWriter.groupGapStart < i5) {
            slotWriter.moveGroupGapTo(i5);
        }
        if (slotWriter.slotsGapStart < dataIndex2) {
            slotWriter.moveSlotGapTo(dataIndex2, i5);
        }
        int[] iArr = slotWriter2.groups;
        int i7 = slotWriter2.currentGroup;
        int i8 = i7 * 5;
        ArraysKt.copyInto(i8, i * 5, i5 * 5, slotWriter.groups, iArr);
        Object[] objArr = slotWriter2.slots;
        int i9 = slotWriter2.currentSlot;
        ArraysKt.copyInto(i9, dataIndex, dataIndex2, slotWriter.slots, objArr);
        int i10 = slotWriter2.parent;
        iArr[i8 + 2] = i10;
        int i11 = i7 - i;
        int i12 = i7 + groupSize;
        int dataIndex3 = i9 - slotWriter2.dataIndex(iArr, i7);
        int i13 = slotWriter2.slotsGapOwner;
        int i14 = slotWriter2.slotsGapLen;
        int length = objArr.length;
        boolean z5 = z4;
        int i15 = i13;
        int i16 = i7;
        while (i16 < i12) {
            if (i16 != i7) {
                int i17 = (i16 * 5) + 2;
                iArr[i17] = iArr[i17] + i11;
            }
            int i18 = i12;
            int dataIndex4 = slotWriter2.dataIndex(iArr, i16) + dataIndex3;
            if (i15 < i16) {
                i3 = i7;
                i4 = 0;
            } else {
                i3 = i7;
                i4 = slotWriter2.slotsGapStart;
            }
            iArr[(i16 * 5) + 4] = SlotWriter.dataIndexToDataAnchor(dataIndex4, i4, i14, length);
            if (i16 == i15) {
                i15++;
            }
            i16++;
            i7 = i3;
            i12 = i18;
        }
        int i19 = i7;
        int i20 = i12;
        slotWriter2.slotsGapOwner = i15;
        int access$locationOf = access$locationOf(slotWriter.anchors, i, slotWriter.getSize$runtime_release());
        int access$locationOf2 = access$locationOf(slotWriter.anchors, i5, slotWriter.getSize$runtime_release());
        if (access$locationOf < access$locationOf2) {
            ArrayList arrayList = slotWriter.anchors;
            ArrayList arrayList2 = new ArrayList(access$locationOf2 - access$locationOf);
            for (int i21 = access$locationOf; i21 < access$locationOf2; i21++) {
                Anchor anchor = (Anchor) arrayList.get(i21);
                anchor.location += i11;
                arrayList2.add(anchor);
            }
            slotWriter2.anchors.addAll(access$locationOf(slotWriter2.anchors, slotWriter2.currentGroup, slotWriter2.getSize$runtime_release()), arrayList2);
            arrayList.subList(access$locationOf, access$locationOf2).clear();
            emptyList = arrayList2;
        } else {
            emptyList = EmptyList.INSTANCE;
        }
        if (!emptyList.isEmpty()) {
            HashMap hashMap = slotWriter.sourceInformationMap;
            HashMap hashMap2 = slotWriter2.sourceInformationMap;
            if (hashMap != null && hashMap2 != null) {
                int size = emptyList.size();
                for (int i22 = 0; i22 < size; i22++) {
                }
            }
        }
        int i23 = slotWriter2.parent;
        slotWriter2.sourceInformationOf(i10);
        int parent = slotWriter.parent(slotWriter.groups, i);
        if (!z3) {
            i2 = 1;
            removeGroups = false;
        } else if (z) {
            boolean z6 = parent >= 0;
            if (z6) {
                slotWriter.startGroup();
                slotWriter.advanceBy(parent - slotWriter.currentGroup);
                slotWriter.startGroup();
            }
            slotWriter.advanceBy(i - slotWriter.currentGroup);
            boolean removeGroup = slotWriter.removeGroup();
            if (z6) {
                slotWriter.skipToGroupEnd();
                slotWriter.endGroup();
                slotWriter.skipToGroupEnd();
                slotWriter.endGroup();
            }
            removeGroups = removeGroup;
            i2 = 1;
        } else {
            removeGroups = slotWriter.removeGroups(i, groupSize);
            i2 = 1;
            slotWriter.removeSlots(dataIndex, i6, i - 1);
        }
        if (removeGroups) {
            composeImmediateRuntimeError("Unexpectedly removed anchors");
            throw null;
        }
        slotWriter2.nodeCount += access$isNode(iArr, i19) ? i2 : access$nodeCount(iArr, i19);
        if (z2) {
            slotWriter2.currentGroup = i20;
            slotWriter2.currentSlot = i9 + i6;
        }
        if (z5) {
            slotWriter2.updateContainsMark(i10);
        }
        return emptyList;
    }

    public static final ParcelableSnapshotMutableDoubleState mutableDoubleStateOf(double d) {
        int i = ActualAndroid_androidKt.$r8$clinit;
        return new ParcelableSnapshotMutableDoubleState(d);
    }

    public static final ParcelableSnapshotMutableFloatState mutableFloatStateOf(float f) {
        int i = ActualAndroid_androidKt.$r8$clinit;
        return new ParcelableSnapshotMutableFloatState(f);
    }

    public static final ParcelableSnapshotMutableIntState mutableIntStateOf(int i) {
        int i2 = ActualAndroid_androidKt.$r8$clinit;
        return new ParcelableSnapshotMutableIntState(i);
    }

    public static final ParcelableSnapshotMutableLongState mutableLongStateOf(long j) {
        int i = ActualAndroid_androidKt.$r8$clinit;
        return new ParcelableSnapshotMutableLongState(j);
    }

    public static final ParcelableSnapshotMutableState mutableStateOf(Object obj, SnapshotMutationPolicy snapshotMutationPolicy) {
        int i = ActualAndroid_androidKt.$r8$clinit;
        return new ParcelableSnapshotMutableState(obj, snapshotMutationPolicy);
    }

    public static final Object read(PersistentCompositionLocalMap persistentCompositionLocalMap, ProvidableCompositionLocal providableCompositionLocal) {
        Intrinsics.checkNotNull(providableCompositionLocal, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        Object obj = persistentCompositionLocalMap.get(providableCompositionLocal);
        if (obj == null) {
            obj = providableCompositionLocal.getDefaultValueHolder$runtime_release();
        }
        return ((ValueHolder) obj).readValue(persistentCompositionLocalMap);
    }

    public static final ComposerImpl.CompositionContextImpl rememberCompositionContext(ComposerImpl composerImpl) {
        composerImpl.startGroup(206, reference);
        if (composerImpl.inserting) {
            SlotWriter slotWriter = composerImpl.writer;
            int i = slotWriter.parent;
            int groupIndexToAddress = slotWriter.groupIndexToAddress(i);
            int[] iArr = slotWriter.groups;
            int i2 = (groupIndexToAddress * 5) + 1;
            int i3 = iArr[i2];
            if ((i3 & 134217728) == 0) {
                iArr[i2] = i3 | 134217728;
                if (!access$containsMark(iArr, groupIndexToAddress)) {
                    slotWriter.updateContainsMark(slotWriter.parent(slotWriter.groups, i));
                }
            }
        }
        Object nextSlot = composerImpl.nextSlot();
        ComposerImpl.CompositionContextHolder compositionContextHolder = nextSlot instanceof ComposerImpl.CompositionContextHolder ? (ComposerImpl.CompositionContextHolder) nextSlot : null;
        if (compositionContextHolder == null) {
            compositionContextHolder = new ComposerImpl.CompositionContextHolder(composerImpl.new CompositionContextImpl(composerImpl.compoundKeyHash, composerImpl.forceRecomposeScopes, composerImpl.sourceMarkersEnabled, composerImpl.composition.observerHolder));
            composerImpl.updateValue(compositionContextHolder);
        }
        PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
        ComposerImpl.CompositionContextImpl compositionContextImpl = compositionContextHolder.ref;
        compositionContextImpl.compositionLocalScope$delegate.setValue(currentCompositionLocalScope);
        composerImpl.end(false);
        return compositionContextImpl;
    }

    public static final MutableState rememberUpdatedState(Object obj, ComposerImpl composerImpl) {
        Object rememberedValue = composerImpl.rememberedValue();
        if (rememberedValue == Composer$Companion.Empty) {
            rememberedValue = mutableStateOf(obj, NeverEqualPolicy.INSTANCE$3);
            composerImpl.updateRememberedValue(rememberedValue);
        }
        MutableState mutableState = (MutableState) rememberedValue;
        mutableState.setValue(obj);
        return mutableState;
    }

    public static final void removeCurrentGroup(SlotWriter slotWriter, NodeChain nodeChain) {
        int i;
        int[] iArr = slotWriter.groups;
        int i2 = slotWriter.currentGroup;
        int dataIndex = slotWriter.dataIndex(iArr, slotWriter.groupIndexToAddress(slotWriter.groupSize(i2) + i2));
        for (int dataIndex2 = slotWriter.dataIndex(slotWriter.groups, slotWriter.groupIndexToAddress(slotWriter.currentGroup)); dataIndex2 < dataIndex; dataIndex2++) {
            Object obj = slotWriter.slots[slotWriter.dataIndexToDataAddress(dataIndex2)];
            int i3 = -1;
            if (obj instanceof ComposeNodeLifecycleCallback) {
                int slotsSize = slotWriter.getSlotsSize() - dataIndex2;
                ComposeNodeLifecycleCallback composeNodeLifecycleCallback = (ComposeNodeLifecycleCallback) obj;
                MutableScatterSet mutableScatterSet = (MutableScatterSet) nodeChain.head;
                if (mutableScatterSet == null) {
                    int i4 = ScatterSetKt.$r8$clinit;
                    mutableScatterSet = new MutableScatterSet();
                    nodeChain.head = mutableScatterSet;
                }
                mutableScatterSet.elements[mutableScatterSet.findAbsoluteInsertIndex(composeNodeLifecycleCallback)] = composeNodeLifecycleCallback;
                nodeChain.recordLeaving(composeNodeLifecycleCallback, slotsSize, -1, -1);
            }
            if (obj instanceof RememberObserverHolder) {
                int slotsSize2 = slotWriter.getSlotsSize() - dataIndex2;
                RememberObserverHolder rememberObserverHolder = (RememberObserverHolder) obj;
                Anchor anchor = rememberObserverHolder.after;
                if (anchor == null || !anchor.getValid()) {
                    i = -1;
                } else {
                    i3 = slotWriter.anchorIndex(anchor);
                    i = slotWriter.getSlotsSize() - slotWriter.dataIndex(slotWriter.groups, slotWriter.groupIndexToAddress(slotWriter.groupSize(i3) + i3));
                }
                nodeChain.recordLeaving(rememberObserverHolder.wrapped, slotsSize2, i3, i);
            }
            if (obj instanceof RecomposeScopeImpl) {
                ((RecomposeScopeImpl) obj).release();
            }
        }
        slotWriter.removeGroup();
    }

    public static final void runtimeCheck(boolean z) {
        if (z) {
            return;
        }
        composeImmediateRuntimeError("Check failed");
        throw null;
    }

    public static final int search(ArrayList arrayList, int i, int i2) {
        int size = arrayList.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            int i5 = ((Anchor) arrayList.get(i4)).location;
            if (i5 < 0) {
                i5 += i2;
            }
            int compare = Intrinsics.compare(i5, i);
            if (compare < 0) {
                i3 = i4 + 1;
            } else {
                if (compare <= 0) {
                    return i4;
                }
                size = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    /* renamed from: set-impl, reason: not valid java name */
    public static final void m237setimpl(ComposerImpl composerImpl, Object obj, Function2 function2) {
        if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), obj)) {
            composerImpl.updateRememberedValue(obj);
            composerImpl.apply(obj, function2);
        }
    }

    public static final ConnectionPool snapshotFlow(Function0 function0) {
        return new ConnectionPool(new SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1(function0, null));
    }

    public static final void throwIllegalArgumentException(String str) {
        throw new IllegalArgumentException(str);
    }

    public static final void throwIllegalStateException(String str) {
        throw new IllegalStateException(str);
    }

    public static final int updateChangedFlags(int i) {
        int i2 = 306783378 & i;
        int i3 = 613566756 & i;
        return (i & (-920350135)) | (i3 >> 1) | i2 | ((i2 << 1) & i3);
    }

    public static final PersistentCompositionLocalHashMap updateCompositionMap(ProvidedValue[] providedValueArr, PersistentCompositionLocalMap persistentCompositionLocalMap, PersistentCompositionLocalMap persistentCompositionLocalMap2) {
        PersistentCompositionLocalHashMap persistentCompositionLocalHashMap = PersistentCompositionLocalHashMap.Empty;
        PersistentCompositionLocalHashMap.Builder builder = new PersistentCompositionLocalHashMap.Builder(persistentCompositionLocalHashMap);
        builder.map = persistentCompositionLocalHashMap;
        for (ProvidedValue providedValue : providedValueArr) {
            ProvidableCompositionLocal providableCompositionLocal = providedValue.compositionLocal;
            if (providedValue.canOverride || !persistentCompositionLocalMap.containsKey(providableCompositionLocal)) {
                builder.put(providableCompositionLocal, providableCompositionLocal.updatedStateOf$runtime_release(providedValue, (ValueHolder) persistentCompositionLocalMap2.get(providableCompositionLocal)));
            }
        }
        return builder.build();
    }

    public static final void DisposableEffect(Object obj, Object obj2, Function1 function1, ComposerImpl composerImpl) {
        boolean changed = composerImpl.changed(obj) | composerImpl.changed(obj2);
        Object rememberedValue = composerImpl.rememberedValue();
        if (changed || rememberedValue == Composer$Companion.Empty) {
            rememberedValue = new DisposableEffectImpl(function1);
            composerImpl.updateRememberedValue(rememberedValue);
        }
    }

    public static final void LaunchedEffect(Object obj, Object obj2, Function2 function2, ComposerImpl composerImpl) {
        CoroutineContext effectCoroutineContext = composerImpl.parentContext.getEffectCoroutineContext();
        boolean changed = composerImpl.changed(obj) | composerImpl.changed(obj2);
        Object rememberedValue = composerImpl.rememberedValue();
        if (changed || rememberedValue == Composer$Companion.Empty) {
            rememberedValue = new LaunchedEffectImpl(effectCoroutineContext, function2);
            composerImpl.updateRememberedValue(rememberedValue);
        }
    }

    public static final void DisposableEffect(Object obj, Object obj2, Object obj3, Function1 function1, ComposerImpl composerImpl) {
        boolean changed = composerImpl.changed(obj) | composerImpl.changed(obj2) | composerImpl.changed(obj3);
        Object rememberedValue = composerImpl.rememberedValue();
        if (changed || rememberedValue == Composer$Companion.Empty) {
            rememberedValue = new DisposableEffectImpl(function1);
            composerImpl.updateRememberedValue(rememberedValue);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0044, code lost:
    
        if (r1 == false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void CompositionLocalProvider(ProvidedValue providedValue, Function2 function2, ComposerImpl composerImpl, int i) {
        ValueHolder valueHolder;
        PersistentCompositionLocalMap persistentCompositionLocalHashMap;
        boolean z;
        PersistentCompositionLocalMap persistentCompositionLocalMap;
        RecomposeScopeImpl endRestartGroup;
        PersistentCompositionLocalMap persistentCompositionLocalMap2;
        PersistentCompositionLocalMap persistentCompositionLocalHashMap2;
        composerImpl.startRestartGroup(-1350970552);
        PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
        composerImpl.startGroup(201, provider);
        Object rememberedValue = composerImpl.rememberedValue();
        if (Intrinsics.areEqual(rememberedValue, Composer$Companion.Empty)) {
            valueHolder = null;
        } else {
            Intrinsics.checkNotNull(rememberedValue, "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>");
            valueHolder = (ValueHolder) rememberedValue;
        }
        ProvidableCompositionLocal providableCompositionLocal = providedValue.compositionLocal;
        Object updatedStateOf$runtime_release = providableCompositionLocal.updatedStateOf$runtime_release(providedValue, valueHolder);
        boolean equals = updatedStateOf$runtime_release.equals(valueHolder);
        if (!equals) {
            composerImpl.updateRememberedValue(updatedStateOf$runtime_release);
        }
        if (composerImpl.inserting) {
            if (!providedValue.canOverride) {
                boolean containsKey = currentCompositionLocalScope.containsKey(providableCompositionLocal);
                persistentCompositionLocalHashMap2 = currentCompositionLocalScope;
            }
            PersistentCompositionLocalHashMap persistentCompositionLocalHashMap3 = (PersistentCompositionLocalHashMap) currentCompositionLocalScope;
            persistentCompositionLocalHashMap3.getClass();
            RealWeakMemoryCache put = persistentCompositionLocalHashMap3.node.put(providableCompositionLocal, providableCompositionLocal.hashCode(), updatedStateOf$runtime_release, 0);
            persistentCompositionLocalHashMap2 = persistentCompositionLocalHashMap3;
            if (put != null) {
                persistentCompositionLocalHashMap2 = new PersistentCompositionLocalHashMap((TrieNode) put.cache, persistentCompositionLocalHashMap3.size + put.operationsSinceCleanUp);
            }
            composerImpl.writerHasAProvider = true;
            persistentCompositionLocalMap2 = persistentCompositionLocalHashMap2;
        } else {
            SlotReader slotReader = composerImpl.reader;
            Object aux = slotReader.aux(slotReader.groups, slotReader.currentGroup);
            Intrinsics.checkNotNull(aux, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            PersistentCompositionLocalMap persistentCompositionLocalMap3 = (PersistentCompositionLocalMap) aux;
            if (!(composerImpl.getSkipping() && equals) && (providedValue.canOverride || !currentCompositionLocalScope.containsKey(providableCompositionLocal))) {
                PersistentCompositionLocalHashMap persistentCompositionLocalHashMap4 = (PersistentCompositionLocalHashMap) currentCompositionLocalScope;
                persistentCompositionLocalHashMap4.getClass();
                RealWeakMemoryCache put2 = persistentCompositionLocalHashMap4.node.put(providableCompositionLocal, providableCompositionLocal.hashCode(), updatedStateOf$runtime_release, 0);
                persistentCompositionLocalHashMap = persistentCompositionLocalHashMap4;
                if (put2 != null) {
                    persistentCompositionLocalHashMap = new PersistentCompositionLocalHashMap((TrieNode) put2.cache, persistentCompositionLocalHashMap4.size + put2.operationsSinceCleanUp);
                }
            } else {
                persistentCompositionLocalHashMap = persistentCompositionLocalMap3;
            }
            persistentCompositionLocalMap2 = persistentCompositionLocalHashMap;
            if (composerImpl.reusing || persistentCompositionLocalMap3 != persistentCompositionLocalHashMap) {
                z = true;
                persistentCompositionLocalMap = persistentCompositionLocalHashMap;
                if (z && !composerImpl.inserting) {
                    composerImpl.recordProviderUpdate(persistentCompositionLocalMap);
                }
                boolean z2 = composerImpl.providersInvalid;
                IntStack intStack = composerImpl.providersInvalidStack;
                intStack.push(z2 ? 1 : 0);
                composerImpl.providersInvalid = z;
                composerImpl.providerCache = persistentCompositionLocalMap;
                composerImpl.m238startBaiHCIY(compositionLocalMap, 202, persistentCompositionLocalMap, 0);
                function2.invoke(composerImpl, Integer.valueOf((i >> 3) & 14));
                composerImpl.end(false);
                composerImpl.end(false);
                composerImpl.providersInvalid = intStack.pop() != 0;
                composerImpl.providerCache = null;
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup == null) {
                    endRestartGroup.block = new CanvasKt$Canvas$1(providedValue, function2, i, 8);
                    return;
                }
                return;
            }
        }
        z = false;
        persistentCompositionLocalMap = persistentCompositionLocalMap2;
        if (z) {
            composerImpl.recordProviderUpdate(persistentCompositionLocalMap);
        }
        boolean z22 = composerImpl.providersInvalid;
        IntStack intStack2 = composerImpl.providersInvalidStack;
        intStack2.push(z22 ? 1 : 0);
        composerImpl.providersInvalid = z;
        composerImpl.providerCache = persistentCompositionLocalMap;
        composerImpl.m238startBaiHCIY(compositionLocalMap, 202, persistentCompositionLocalMap, 0);
        function2.invoke(composerImpl, Integer.valueOf((i >> 3) & 14));
        composerImpl.end(false);
        composerImpl.end(false);
        composerImpl.providersInvalid = intStack2.pop() != 0;
        composerImpl.providerCache = null;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }
}
