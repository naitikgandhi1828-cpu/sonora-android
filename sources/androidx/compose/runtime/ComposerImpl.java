package androidx.compose.runtime;

import android.util.SparseArray;
import androidx.collection.MutableIntIntMap;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableObjectIntMap;
import androidx.collection.MutableObjectList;
import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSetKt;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.runtime.changelist.ChangeList;
import androidx.compose.runtime.changelist.ComposerChangeListWriter;
import androidx.compose.runtime.changelist.FixupList;
import androidx.compose.runtime.changelist.Operation;
import androidx.compose.runtime.changelist.Operations;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.PersistentCompositionLocalHashMap;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.tooling.InspectionTablesKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.extractor.VorbisUtil$Mode;
import androidx.tracing.Trace;
import coil.ImageLoader$Builder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.jvm.internal.markers.KMutableList;

/* loaded from: classes.dex */
public final class ComposerImpl {
    public final MutableScatterSet.MutableSetWrapper abandonSet;
    public final ImageLoader$Builder applier;
    public final ComposerChangeListWriter changeListWriter;
    public final ChangeList changes;
    public int childrenComposing;
    public final CompositionImpl composition;
    public int compositionToken;
    public int compoundKeyHash;
    public ChangeList deferredChanges;
    public final ComposerImpl$derivedStateObserver$1 derivedStateObserver;
    public boolean forceRecomposeScopes;
    public int groupNodeCount;
    public Anchor insertAnchor;
    public FixupList insertFixups;
    public SlotTable insertTable;
    public boolean inserting;
    public final Stack invalidateStack;
    public boolean isComposing;
    public final ChangeList lateChanges;
    public int[] nodeCountOverrides;
    public MutableIntIntMap nodeCountVirtualOverrides;
    public boolean nodeExpected;
    public int nodeIndex;
    public final CompositionContext parentContext;
    public Pending pending;
    public PersistentCompositionLocalMap providerCache;
    public DrawResult providerUpdates;
    public boolean providersInvalid;
    public int rGroupIndex;
    public SlotReader reader;
    public boolean reusing;
    public final SlotTable slotTable;
    public boolean sourceMarkersEnabled;
    public SlotWriter writer;
    public boolean writerHasAProvider;
    public final Stack pendingStack = new Stack(0);
    public final IntStack parentStateStack = new IntStack();
    public final ArrayList invalidations = new ArrayList();
    public final IntStack entersStack = new IntStack();
    public PersistentCompositionLocalMap parentProvider = PersistentCompositionLocalHashMap.Empty;
    public final IntStack providersInvalidStack = new IntStack();
    public int reusingGroup = -1;

    public final class CompositionContextHolder implements RememberObserver {
        public final CompositionContextImpl ref;

        public CompositionContextHolder(CompositionContextImpl compositionContextImpl) {
            this.ref = compositionContextImpl;
        }

        @Override // androidx.compose.runtime.RememberObserver
        public final void onAbandoned() {
            this.ref.dispose();
        }

        @Override // androidx.compose.runtime.RememberObserver
        public final void onForgotten() {
            this.ref.dispose();
        }

        @Override // androidx.compose.runtime.RememberObserver
        public final void onRemembered() {
        }
    }

    public final class CompositionContextImpl extends CompositionContext {
        public final boolean collectingParameterInformation;
        public final boolean collectingSourceInformation;
        public final LinkedHashSet composers = new LinkedHashSet();
        public final ParcelableSnapshotMutableState compositionLocalScope$delegate = AnchoredGroupPath.mutableStateOf(PersistentCompositionLocalHashMap.Empty, NeverEqualPolicy.INSTANCE$1);
        public final int compoundHashKey;
        public HashSet inspectionTables;

        public CompositionContextImpl(int i, boolean z, boolean z2, VorbisUtil$Mode vorbisUtil$Mode) {
            this.compoundHashKey = i;
            this.collectingParameterInformation = z;
            this.collectingSourceInformation = z2;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void composeInitial$runtime_release(CompositionImpl compositionImpl, ComposableLambdaImpl composableLambdaImpl) {
            ComposerImpl.this.parentContext.composeInitial$runtime_release(compositionImpl, composableLambdaImpl);
        }

        public final void dispose() {
            LinkedHashSet<ComposerImpl> linkedHashSet = this.composers;
            if (linkedHashSet.isEmpty()) {
                return;
            }
            HashSet hashSet = this.inspectionTables;
            if (hashSet != null) {
                for (ComposerImpl composerImpl : linkedHashSet) {
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        ((Set) it.next()).remove(composerImpl.slotTable);
                    }
                }
            }
            linkedHashSet.clear();
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void doneComposing$runtime_release() {
            ComposerImpl composerImpl = ComposerImpl.this;
            composerImpl.childrenComposing--;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final boolean getCollectingCallByInformation$runtime_release() {
            return ComposerImpl.this.parentContext.getCollectingCallByInformation$runtime_release();
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final boolean getCollectingParameterInformation$runtime_release() {
            return this.collectingParameterInformation;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final boolean getCollectingSourceInformation$runtime_release() {
            return this.collectingSourceInformation;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final PersistentCompositionLocalMap getCompositionLocalScope$runtime_release() {
            return (PersistentCompositionLocalMap) this.compositionLocalScope$delegate.getValue();
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final int getCompoundHashKey$runtime_release() {
            return this.compoundHashKey;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final CoroutineContext getEffectCoroutineContext() {
            return ComposerImpl.this.parentContext.getEffectCoroutineContext();
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void invalidate$runtime_release(CompositionImpl compositionImpl) {
            ComposerImpl composerImpl = ComposerImpl.this;
            composerImpl.parentContext.invalidate$runtime_release(composerImpl.composition);
            composerImpl.parentContext.invalidate$runtime_release(compositionImpl);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void recordInspectionTable$runtime_release(Set set) {
            HashSet hashSet = this.inspectionTables;
            if (hashSet == null) {
                hashSet = new HashSet();
                this.inspectionTables = hashSet;
            }
            hashSet.add(set);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void registerComposer$runtime_release(ComposerImpl composerImpl) {
            this.composers.add(composerImpl);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void reportRemovedComposition$runtime_release(CompositionImpl compositionImpl) {
            ComposerImpl.this.parentContext.reportRemovedComposition$runtime_release(compositionImpl);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void startComposing$runtime_release() {
            ComposerImpl.this.childrenComposing++;
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void unregisterComposer$runtime_release(ComposerImpl composerImpl) {
            HashSet hashSet = this.inspectionTables;
            if (hashSet != null) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Set set = (Set) it.next();
                    Intrinsics.checkNotNull(composerImpl, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
                    set.remove(composerImpl.slotTable);
                }
            }
            LinkedHashSet linkedHashSet = this.composers;
            TypeIntrinsics.asMutableCollection(linkedHashSet);
            linkedHashSet.remove(composerImpl);
        }

        @Override // androidx.compose.runtime.CompositionContext
        public final void unregisterComposition$runtime_release(CompositionImpl compositionImpl) {
            ComposerImpl.this.parentContext.unregisterComposition$runtime_release(compositionImpl);
        }
    }

    public ComposerImpl(ImageLoader$Builder imageLoader$Builder, CompositionContext compositionContext, SlotTable slotTable, MutableScatterSet.MutableSetWrapper mutableSetWrapper, ChangeList changeList, ChangeList changeList2, CompositionImpl compositionImpl) {
        this.applier = imageLoader$Builder;
        this.parentContext = compositionContext;
        this.slotTable = slotTable;
        this.abandonSet = mutableSetWrapper;
        this.changes = changeList;
        this.lateChanges = changeList2;
        this.composition = compositionImpl;
        this.sourceMarkersEnabled = compositionContext.getCollectingSourceInformation$runtime_release() || compositionContext.getCollectingCallByInformation$runtime_release();
        this.derivedStateObserver = new ComposerImpl$derivedStateObserver$1(0, this);
        this.invalidateStack = new Stack(0);
        SlotReader openReader = slotTable.openReader();
        openReader.close();
        this.reader = openReader;
        SlotTable slotTable2 = new SlotTable();
        if (compositionContext.getCollectingSourceInformation$runtime_release()) {
            slotTable2.collectSourceInformation();
        }
        if (compositionContext.getCollectingCallByInformation$runtime_release()) {
            slotTable2.calledByMap = new MutableIntObjectMap();
        }
        this.insertTable = slotTable2;
        SlotWriter openWriter = slotTable2.openWriter();
        openWriter.close(true);
        this.writer = openWriter;
        this.changeListWriter = new ComposerChangeListWriter(this, changeList);
        SlotReader openReader2 = this.insertTable.openReader();
        try {
            Anchor anchor = openReader2.anchor(0);
            openReader2.close();
            this.insertAnchor = anchor;
            this.insertFixups = new FixupList();
        } catch (Throwable th) {
            openReader2.close();
            throw th;
        }
    }

    public static final int reportFreeMovableContent$reportGroup(ComposerImpl composerImpl, int i, boolean z, int i2) {
        SlotReader slotReader = composerImpl.reader;
        int[] iArr = slotReader.groups;
        int i3 = i * 5;
        if (!((iArr[i3 + 1] & 134217728) != 0)) {
            if (!AnchoredGroupPath.access$containsMark(iArr, i)) {
                if (AnchoredGroupPath.access$isNode(iArr, i)) {
                    return 1;
                }
                return AnchoredGroupPath.access$nodeCount(iArr, i);
            }
            int i4 = iArr[i3 + 3] + i;
            int i5 = 0;
            for (int i6 = i + 1; i6 < i4; i6 += iArr[(i6 * 5) + 3]) {
                boolean access$isNode = AnchoredGroupPath.access$isNode(iArr, i6);
                ComposerChangeListWriter composerChangeListWriter = composerImpl.changeListWriter;
                if (access$isNode) {
                    composerChangeListWriter.realizeNodeMovementOperations();
                    Object node = slotReader.node(i6);
                    composerChangeListWriter.realizeNodeMovementOperations();
                    composerChangeListWriter.pendingDownNodes.backing.add(node);
                }
                i5 += reportFreeMovableContent$reportGroup(composerImpl, i6, access$isNode || z, access$isNode ? 0 : i2 + i5);
                if (access$isNode) {
                    composerChangeListWriter.realizeNodeMovementOperations();
                    composerChangeListWriter.moveUp();
                }
            }
            if (AnchoredGroupPath.access$isNode(iArr, i)) {
                return 1;
            }
            return i5;
        }
        int i7 = iArr[i3];
        Object objectKey = slotReader.objectKey(iArr, i);
        if (i7 != 206 || !Intrinsics.areEqual(objectKey, AnchoredGroupPath.reference)) {
            if (AnchoredGroupPath.access$isNode(iArr, i)) {
                return 1;
            }
            return AnchoredGroupPath.access$nodeCount(iArr, i);
        }
        Object groupGet = slotReader.groupGet(i, 0);
        CompositionContextHolder compositionContextHolder = groupGet instanceof CompositionContextHolder ? (CompositionContextHolder) groupGet : null;
        if (compositionContextHolder != null) {
            for (ComposerImpl composerImpl2 : compositionContextHolder.ref.composers) {
                ComposerChangeListWriter composerChangeListWriter2 = composerImpl2.changeListWriter;
                SlotTable slotTable = composerImpl2.slotTable;
                if (slotTable.groupsSize > 0 && AnchoredGroupPath.access$containsMark(slotTable.groups, 0)) {
                    ChangeList changeList = new ChangeList();
                    composerImpl2.deferredChanges = changeList;
                    SlotReader openReader = slotTable.openReader();
                    try {
                        composerImpl2.reader = openReader;
                        ChangeList changeList2 = composerChangeListWriter2.changeList;
                        try {
                            composerChangeListWriter2.changeList = changeList;
                            reportFreeMovableContent$reportGroup(composerImpl2, 0, false, 0);
                            composerChangeListWriter2.realizeNodeMovementOperations();
                            composerChangeListWriter2.pushPendingUpsAndDowns();
                            if (composerChangeListWriter2.startedGroup) {
                                ChangeList changeList3 = composerChangeListWriter2.changeList;
                                changeList3.getClass();
                                changeList3.operations.push(Operation.SkipToEndOfCurrentGroup.INSTANCE);
                                if (composerChangeListWriter2.startedGroup) {
                                    composerChangeListWriter2.realizeOperationLocation(false);
                                    composerChangeListWriter2.realizeOperationLocation(false);
                                    ChangeList changeList4 = composerChangeListWriter2.changeList;
                                    changeList4.getClass();
                                    changeList4.operations.push(Operation.EndCurrentGroup.INSTANCE);
                                    composerChangeListWriter2.startedGroup = false;
                                }
                            }
                            composerChangeListWriter2.changeList = changeList2;
                        } catch (Throwable th) {
                            composerChangeListWriter2.changeList = changeList2;
                            throw th;
                        }
                    } finally {
                        openReader.close();
                    }
                }
                composerImpl.parentContext.reportRemovedComposition$runtime_release(composerImpl2.composition);
            }
        }
        return AnchoredGroupPath.access$nodeCount(iArr, i);
    }

    public final void abortRoot() {
        cleanUpCompose();
        this.pendingStack.backing.clear();
        this.parentStateStack.tos = 0;
        this.entersStack.tos = 0;
        this.providersInvalidStack.tos = 0;
        this.providerUpdates = null;
        FixupList fixupList = this.insertFixups;
        fixupList.pendingOperations.clear();
        fixupList.operations.clear();
        this.compoundKeyHash = 0;
        this.childrenComposing = 0;
        this.nodeExpected = false;
        this.inserting = false;
        this.reusing = false;
        this.isComposing = false;
        this.reusingGroup = -1;
        SlotReader slotReader = this.reader;
        if (!slotReader.closed) {
            slotReader.close();
        }
        if (this.writer.closed) {
            return;
        }
        forceFreshInsertTable();
    }

    public final void apply(Object obj, Function2 function2) {
        int i = 1;
        int i2 = 0;
        if (this.inserting) {
            FixupList fixupList = this.insertFixups;
            fixupList.getClass();
            Operation.UpdateNode updateNode = Operation.UpdateNode.INSTANCE;
            Operations operations = fixupList.operations;
            operations.pushOp(updateNode);
            Trace.m645setObjectDKhxnng(operations, 0, obj);
            Intrinsics.checkNotNull(function2, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(2, function2);
            Trace.m645setObjectDKhxnng(operations, 1, function2);
            int i3 = operations.pushedIntMask;
            int i4 = updateNode.ints;
            int access$createExpectedArgMask = Operations.access$createExpectedArgMask(operations, i4);
            int i5 = updateNode.objects;
            if (i3 == access$createExpectedArgMask && operations.pushedObjectMask == Operations.access$createExpectedArgMask(operations, i5)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i6 = 0;
            while (i6 < i4) {
                if (((i << i6) & operations.pushedIntMask) != 0) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(updateNode.mo239intParamNamew8GmfQM(i6));
                    i2++;
                }
                i6++;
                i = 1;
            }
            String sb2 = sb.toString();
            StringBuilder m = Scale$$ExternalSyntheticOutline0.m(sb2, "StringBuilder().apply(builderAction).toString()");
            int i7 = 0;
            int i8 = 0;
            while (i7 < i5) {
                int i9 = i5;
                if (((1 << i7) & operations.pushedObjectMask) != 0) {
                    if (i2 > 0) {
                        m.append(", ");
                    }
                    m.append(updateNode.mo240objectParamName31yXWZQ(i7));
                    i8++;
                }
                i7++;
                i5 = i9;
            }
            String sb3 = m.toString();
            Intrinsics.checkNotNullExpressionValue(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(updateNode);
            sb4.append(". Not all arguments were provided. Missing ");
            Scale$$ExternalSyntheticOutline0.m(sb4, i2, " int arguments (", sb2, ") and ");
            Scale$$ExternalSyntheticOutline0.m$1(sb4, i8, " object arguments (", sb3, ").");
            throw null;
        }
        ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
        composerChangeListWriter.pushPendingUpsAndDowns();
        ChangeList changeList = composerChangeListWriter.changeList;
        changeList.getClass();
        Operation.UpdateNode updateNode2 = Operation.UpdateNode.INSTANCE;
        Operations operations2 = changeList.operations;
        operations2.pushOp(updateNode2);
        Trace.m645setObjectDKhxnng(operations2, 0, obj);
        Intrinsics.checkNotNull(function2, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(2, function2);
        Trace.m645setObjectDKhxnng(operations2, 1, function2);
        int i10 = operations2.pushedIntMask;
        int i11 = updateNode2.ints;
        int access$createExpectedArgMask2 = Operations.access$createExpectedArgMask(operations2, i11);
        int i12 = updateNode2.objects;
        if (i10 == access$createExpectedArgMask2 && operations2.pushedObjectMask == Operations.access$createExpectedArgMask(operations2, i12)) {
            return;
        }
        StringBuilder sb5 = new StringBuilder();
        int i13 = 0;
        for (int i14 = 0; i14 < i11; i14++) {
            if (((1 << i14) & operations2.pushedIntMask) != 0) {
                if (i13 > 0) {
                    sb5.append(", ");
                }
                sb5.append(updateNode2.mo239intParamNamew8GmfQM(i14));
                i13++;
            }
        }
        String sb6 = sb5.toString();
        StringBuilder m2 = Scale$$ExternalSyntheticOutline0.m(sb6, "StringBuilder().apply(builderAction).toString()");
        int i15 = 0;
        int i16 = 0;
        while (i15 < i12) {
            int i17 = i12;
            if (((1 << i15) & operations2.pushedObjectMask) != 0) {
                if (i13 > 0) {
                    m2.append(", ");
                }
                m2.append(updateNode2.mo240objectParamName31yXWZQ(i15));
                i16++;
            }
            i15++;
            i12 = i17;
        }
        String sb7 = m2.toString();
        Intrinsics.checkNotNullExpressionValue(sb7, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb8 = new StringBuilder("Error while pushing ");
        sb8.append(updateNode2);
        sb8.append(". Not all arguments were provided. Missing ");
        Scale$$ExternalSyntheticOutline0.m(sb8, i13, " int arguments (", sb6, ") and ");
        Scale$$ExternalSyntheticOutline0.m$1(sb8, i16, " object arguments (", sb7, ").");
        throw null;
    }

    public final boolean changed(Object obj) {
        if (Intrinsics.areEqual(nextSlot(), obj)) {
            return false;
        }
        updateValue(obj);
        return true;
    }

    public final boolean changedInstance(Object obj) {
        if (nextSlot() == obj) {
            return false;
        }
        updateValue(obj);
        return true;
    }

    public final void cleanUpCompose() {
        this.pending = null;
        this.nodeIndex = 0;
        this.groupNodeCount = 0;
        this.compoundKeyHash = 0;
        this.nodeExpected = false;
        ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
        composerChangeListWriter.startedGroup = false;
        composerChangeListWriter.startedGroups.tos = 0;
        composerChangeListWriter.writersReaderDelta = 0;
        this.invalidateStack.backing.clear();
        this.nodeCountOverrides = null;
        this.nodeCountVirtualOverrides = null;
    }

    public final int compoundKeyOf(int i, int i2, int i3, int i4) {
        int i5;
        Object aux;
        if (i == i3) {
            return i4;
        }
        SlotReader slotReader = this.reader;
        boolean access$hasObjectKey = AnchoredGroupPath.access$hasObjectKey(slotReader.groups, i);
        int[] iArr = slotReader.groups;
        if (access$hasObjectKey) {
            Object objectKey = slotReader.objectKey(iArr, i);
            i5 = objectKey != null ? objectKey instanceof Enum ? ((Enum) objectKey).ordinal() : objectKey.hashCode() : 0;
        } else {
            int i6 = iArr[i * 5];
            if (i6 == 207 && (aux = slotReader.aux(iArr, i)) != null && !aux.equals(Composer$Companion.Empty)) {
                i6 = aux.hashCode();
            }
            i5 = i6;
        }
        if (i5 == 126665345) {
            return i5;
        }
        int i7 = this.reader.groups[(i * 5) + 2];
        if (i7 != i3) {
            i4 = compoundKeyOf(i7, rGroupIndexOf(i7), i3, i4);
        }
        if (AnchoredGroupPath.access$hasObjectKey(this.reader.groups, i)) {
            i2 = 0;
        }
        return Integer.rotateLeft(Integer.rotateLeft(i4, 3) ^ i5, 3) ^ i2;
    }

    public final Object consume(ProvidableCompositionLocal providableCompositionLocal) {
        return AnchoredGroupPath.read(currentCompositionLocalScope(), providableCompositionLocal);
    }

    public final void createNode(Function0 function0) {
        int i;
        int i2;
        if (!this.nodeExpected) {
            AnchoredGroupPath.composeImmediateRuntimeError("A call to createNode(), emitNode() or useNode() expected was not expected");
            throw null;
        }
        int i3 = 0;
        this.nodeExpected = false;
        if (!this.inserting) {
            AnchoredGroupPath.composeImmediateRuntimeError("createNode() can only be called when inserting");
            throw null;
        }
        IntStack intStack = this.parentStateStack;
        int i4 = intStack.slots[intStack.tos - 1];
        SlotWriter slotWriter = this.writer;
        Anchor anchor = slotWriter.anchor(slotWriter.parent);
        this.groupNodeCount++;
        FixupList fixupList = this.insertFixups;
        Operation.UpdateValue updateValue = Operation.UpdateValue.INSTANCE$1;
        Operations operations = fixupList.operations;
        operations.pushOp(updateValue);
        Trace.m645setObjectDKhxnng(operations, 0, function0);
        Trace.m644setIntA6tL2VI(operations, 0, i4);
        Trace.m645setObjectDKhxnng(operations, 1, anchor);
        if (!(operations.pushedIntMask == Operations.access$createExpectedArgMask(operations, 1) && operations.pushedObjectMask == Operations.access$createExpectedArgMask(operations, 2))) {
            StringBuilder sb = new StringBuilder();
            if ((operations.pushedIntMask & 1) != 0) {
                sb.append(updateValue.mo239intParamNamew8GmfQM(0));
                i2 = 1;
            } else {
                i2 = 0;
            }
            String sb2 = sb.toString();
            StringBuilder m = Scale$$ExternalSyntheticOutline0.m(sb2, "StringBuilder().apply(builderAction).toString()");
            int i5 = 0;
            while (i3 < 2) {
                if (((1 << i3) & operations.pushedObjectMask) != 0) {
                    if (i2 > 0) {
                        m.append(", ");
                    }
                    m.append(updateValue.mo240objectParamName31yXWZQ(i3));
                    i5++;
                }
                i3++;
            }
            String sb3 = m.toString();
            Intrinsics.checkNotNullExpressionValue(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(updateValue);
            sb4.append(". Not all arguments were provided. Missing ");
            Scale$$ExternalSyntheticOutline0.m(sb4, i2, " int arguments (", sb2, ") and ");
            Scale$$ExternalSyntheticOutline0.m$1(sb4, i5, " object arguments (", sb3, ").");
            throw null;
        }
        Operation.UpdateValue updateValue2 = Operation.UpdateValue.INSTANCE$2;
        Operations operations2 = fixupList.pendingOperations;
        operations2.pushOp(updateValue2);
        Trace.m644setIntA6tL2VI(operations2, 0, i4);
        Trace.m645setObjectDKhxnng(operations2, 0, anchor);
        if (operations2.pushedIntMask == Operations.access$createExpectedArgMask(operations2, 1) && operations2.pushedObjectMask == Operations.access$createExpectedArgMask(operations2, 1)) {
            return;
        }
        StringBuilder sb5 = new StringBuilder();
        if ((operations2.pushedIntMask & 1) != 0) {
            sb5.append(updateValue2.mo239intParamNamew8GmfQM(0));
            i = 1;
        } else {
            i = 0;
        }
        String sb6 = sb5.toString();
        StringBuilder m2 = Scale$$ExternalSyntheticOutline0.m(sb6, "StringBuilder().apply(builderAction).toString()");
        if ((operations2.pushedObjectMask & 1) != 0) {
            if (i > 0) {
                m2.append(", ");
            }
            m2.append(updateValue2.mo240objectParamName31yXWZQ(0));
            i3 = 1;
        }
        String sb7 = m2.toString();
        Intrinsics.checkNotNullExpressionValue(sb7, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb8 = new StringBuilder("Error while pushing ");
        sb8.append(updateValue2);
        sb8.append(". Not all arguments were provided. Missing ");
        Scale$$ExternalSyntheticOutline0.m(sb8, i, " int arguments (", sb6, ") and ");
        Scale$$ExternalSyntheticOutline0.m$1(sb8, i3, " object arguments (", sb7, ").");
        throw null;
    }

    public final PersistentCompositionLocalMap currentCompositionLocalScope() {
        PersistentCompositionLocalMap persistentCompositionLocalMap;
        PersistentCompositionLocalMap persistentCompositionLocalMap2;
        Object obj;
        Object obj2;
        PersistentCompositionLocalMap persistentCompositionLocalMap3 = this.providerCache;
        if (persistentCompositionLocalMap3 != null) {
            return persistentCompositionLocalMap3;
        }
        int i = this.reader.parent;
        boolean z = this.inserting;
        OpaqueKey opaqueKey = AnchoredGroupPath.compositionLocalMap;
        if (z && this.writerHasAProvider) {
            int i2 = this.writer.parent;
            while (i2 > 0) {
                SlotWriter slotWriter = this.writer;
                if (slotWriter.groups[slotWriter.groupIndexToAddress(i2) * 5] == 202) {
                    SlotWriter slotWriter2 = this.writer;
                    int groupIndexToAddress = slotWriter2.groupIndexToAddress(i2);
                    if (AnchoredGroupPath.access$hasObjectKey(slotWriter2.groups, groupIndexToAddress)) {
                        Object[] objArr = slotWriter2.slots;
                        int[] iArr = slotWriter2.groups;
                        int i3 = groupIndexToAddress * 5;
                        obj = objArr[AnchoredGroupPath.countOneBits(iArr[i3 + 1] >> 30) + iArr[i3 + 4]];
                    } else {
                        obj = null;
                    }
                    if (Intrinsics.areEqual(obj, opaqueKey)) {
                        SlotWriter slotWriter3 = this.writer;
                        int groupIndexToAddress2 = slotWriter3.groupIndexToAddress(i2);
                        if (AnchoredGroupPath.access$hasAux(slotWriter3.groups, groupIndexToAddress2)) {
                            Object[] objArr2 = slotWriter3.slots;
                            int[] iArr2 = slotWriter3.groups;
                            obj2 = objArr2[AnchoredGroupPath.countOneBits(iArr2[(groupIndexToAddress2 * 5) + 1] >> 29) + slotWriter3.dataIndex(iArr2, groupIndexToAddress2)];
                        } else {
                            obj2 = Composer$Companion.Empty;
                        }
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        PersistentCompositionLocalMap persistentCompositionLocalMap4 = (PersistentCompositionLocalMap) obj2;
                        this.providerCache = persistentCompositionLocalMap4;
                        return persistentCompositionLocalMap4;
                    }
                }
                SlotWriter slotWriter4 = this.writer;
                i2 = slotWriter4.parent(slotWriter4.groups, i2);
            }
        }
        if (this.reader.groupsSize > 0) {
            while (i > 0) {
                SlotReader slotReader = this.reader;
                int i4 = i * 5;
                int[] iArr3 = slotReader.groups;
                if (iArr3[i4] == 202 && Intrinsics.areEqual(slotReader.objectKey(iArr3, i), opaqueKey)) {
                    DrawResult drawResult = this.providerUpdates;
                    if (drawResult == null || (persistentCompositionLocalMap2 = (PersistentCompositionLocalMap) ((SparseArray) drawResult.block).get(i)) == null) {
                        SlotReader slotReader2 = this.reader;
                        Object aux = slotReader2.aux(slotReader2.groups, i);
                        Intrinsics.checkNotNull(aux, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        persistentCompositionLocalMap = (PersistentCompositionLocalMap) aux;
                    } else {
                        persistentCompositionLocalMap = persistentCompositionLocalMap2;
                    }
                    this.providerCache = persistentCompositionLocalMap;
                    return persistentCompositionLocalMap;
                }
                i = this.reader.groups[i4 + 2];
            }
        }
        PersistentCompositionLocalMap persistentCompositionLocalMap5 = this.parentProvider;
        this.providerCache = persistentCompositionLocalMap5;
        return persistentCompositionLocalMap5;
    }

    public final void doCompose(ViewModelProvider viewModelProvider, ComposableLambdaImpl composableLambdaImpl) {
        int i;
        if (this.isComposing) {
            AnchoredGroupPath.composeImmediateRuntimeError("Reentrant composition is not supported");
            throw null;
        }
        android.os.Trace.beginSection("Compose:recompose");
        try {
            this.compositionToken = SnapshotKt.currentSnapshot().getId();
            this.providerUpdates = null;
            MutableScatterMap mutableScatterMap = (MutableScatterMap) viewModelProvider.impl;
            Object[] objArr = mutableScatterMap.keys;
            Object[] objArr2 = mutableScatterMap.values;
            long[] jArr = mutableScatterMap.metadata;
            int length = jArr.length - 2;
            ArrayList arrayList = this.invalidations;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j = jArr[i2];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i3 = 8;
                        int i4 = 8 - ((~(i2 - length)) >>> 31);
                        int i5 = 0;
                        while (i5 < i4) {
                            if ((j & 255) < 128) {
                                int i6 = (i2 << 3) + i5;
                                Object obj = objArr[i6];
                                Object obj2 = objArr2[i6];
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
                                Anchor anchor = ((RecomposeScopeImpl) obj).anchor;
                                if (anchor != null) {
                                    int i7 = anchor.location;
                                    RecomposeScopeImpl recomposeScopeImpl = (RecomposeScopeImpl) obj;
                                    if (obj2 == NeverEqualPolicy.INSTANCE$2) {
                                        obj2 = null;
                                    }
                                    arrayList.add(new Invalidation(recomposeScopeImpl, i7, obj2));
                                }
                                i = 8;
                            } else {
                                i = i3;
                            }
                            j >>= i;
                            i5++;
                            i3 = i;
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
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, AnchoredGroupPath.InvalidationLocationAscending);
            this.nodeIndex = 0;
            this.isComposing = true;
            try {
                startRoot();
                Object nextSlot = nextSlot();
                if (nextSlot != composableLambdaImpl && composableLambdaImpl != null) {
                    updateValue(composableLambdaImpl);
                }
                ComposerImpl$derivedStateObserver$1 composerImpl$derivedStateObserver$1 = this.derivedStateObserver;
                MutableVector derivedStateObservers = AnchoredGroupPath.derivedStateObservers();
                try {
                    derivedStateObservers.add(composerImpl$derivedStateObserver$1);
                    OpaqueKey opaqueKey = AnchoredGroupPath.invocation;
                    if (composableLambdaImpl != null) {
                        startGroup(200, opaqueKey);
                        AnchoredGroupPath.invokeComposable(this, composableLambdaImpl);
                        end(false);
                    } else if (!this.providersInvalid || nextSlot == null || nextSlot.equals(Composer$Companion.Empty)) {
                        skipCurrentGroup();
                    } else {
                        startGroup(200, opaqueKey);
                        TypeIntrinsics.beforeCheckcastToFunctionOfArity(2, nextSlot);
                        AnchoredGroupPath.invokeComposable(this, (Function2) nextSlot);
                        end(false);
                    }
                    derivedStateObservers.removeAt(derivedStateObservers.size - 1);
                    endRoot();
                    this.isComposing = false;
                    arrayList.clear();
                    AnchoredGroupPath.runtimeCheck(this.writer.closed);
                    forceFreshInsertTable();
                    android.os.Trace.endSection();
                } finally {
                    derivedStateObservers.removeAt(derivedStateObservers.size - 1);
                }
            } catch (Throwable th) {
                this.isComposing = false;
                arrayList.clear();
                abortRoot();
                AnchoredGroupPath.runtimeCheck(this.writer.closed);
                forceFreshInsertTable();
                throw th;
            }
        } catch (Throwable th2) {
            android.os.Trace.endSection();
            throw th2;
        }
    }

    public final void doRecordDownsFor(int i, int i2) {
        if (i <= 0 || i == i2) {
            return;
        }
        doRecordDownsFor(this.reader.groups[(i * 5) + 2], i2);
        if (AnchoredGroupPath.access$isNode(this.reader.groups, i)) {
            Object node = this.reader.node(i);
            ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
            composerChangeListWriter.realizeNodeMovementOperations();
            composerChangeListWriter.pendingDownNodes.backing.add(node);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0623  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0649  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x083a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void end(boolean z) {
        int hashCode;
        IntStack intStack;
        int i;
        ArrayList arrayList;
        ComposerChangeListWriter composerChangeListWriter;
        int i2;
        SlotReader slotReader;
        boolean z2;
        boolean z3;
        ComposerImpl composerImpl;
        int i3;
        Pending pending;
        String str;
        String str2;
        int i4;
        int i5;
        int i6;
        SlotTable slotTable;
        FixupList fixupList;
        int i7;
        Operation.InsertSlots insertSlots;
        int i8;
        int i9;
        int access$createExpectedArgMask;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        char c;
        IntStack intStack2;
        int i17;
        LinkedHashSet linkedHashSet;
        ArrayList arrayList2;
        int i18;
        MutableIntObjectMap mutableIntObjectMap;
        ComposerChangeListWriter composerChangeListWriter2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i19;
        Pending pending2;
        int i20;
        MutableIntObjectMap mutableIntObjectMap2;
        Object[] objArr;
        long[] jArr;
        int i21;
        Object[] objArr2;
        long[] jArr2;
        Object[] objArr3;
        long[] jArr3;
        Object[] objArr4;
        long[] jArr4;
        Object obj;
        Object obj2;
        int hashCode2;
        ComposerImpl composerImpl2 = this;
        IntStack intStack3 = composerImpl2.parentStateStack;
        int i22 = intStack3.slots[intStack3.tos - 2] - 1;
        boolean z4 = composerImpl2.inserting;
        NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
        if (z4) {
            SlotWriter slotWriter = composerImpl2.writer;
            int i23 = slotWriter.parent;
            int i24 = slotWriter.groups[slotWriter.groupIndexToAddress(i23) * 5];
            SlotWriter slotWriter2 = composerImpl2.writer;
            int groupIndexToAddress = slotWriter2.groupIndexToAddress(i23);
            if (AnchoredGroupPath.access$hasObjectKey(slotWriter2.groups, groupIndexToAddress)) {
                Object[] objArr5 = slotWriter2.slots;
                int[] iArr = slotWriter2.groups;
                int i25 = groupIndexToAddress * 5;
                obj = objArr5[AnchoredGroupPath.countOneBits(iArr[i25 + 1] >> 30) + iArr[i25 + 4]];
            } else {
                obj = null;
            }
            SlotWriter slotWriter3 = composerImpl2.writer;
            int groupIndexToAddress2 = slotWriter3.groupIndexToAddress(i23);
            if (AnchoredGroupPath.access$hasAux(slotWriter3.groups, groupIndexToAddress2)) {
                Object[] objArr6 = slotWriter3.slots;
                int[] iArr2 = slotWriter3.groups;
                obj2 = objArr6[AnchoredGroupPath.countOneBits(iArr2[(groupIndexToAddress2 * 5) + 1] >> 29) + slotWriter3.dataIndex(iArr2, groupIndexToAddress2)];
            } else {
                obj2 = neverEqualPolicy;
            }
            if (obj != null) {
                hashCode2 = Integer.hashCode(obj instanceof Enum ? ((Enum) obj).ordinal() : obj.hashCode()) ^ Integer.rotateRight(composerImpl2.compoundKeyHash, 3);
            } else if (obj2 == null || i24 != 207 || obj2.equals(neverEqualPolicy)) {
                hashCode2 = Integer.rotateRight(i22 ^ composerImpl2.compoundKeyHash, 3) ^ Integer.hashCode(i24);
            } else {
                composerImpl2.compoundKeyHash = Integer.rotateRight(Integer.rotateRight(i22 ^ composerImpl2.compoundKeyHash, 3) ^ Integer.hashCode(obj2.hashCode()), 3);
            }
            composerImpl2.compoundKeyHash = Integer.rotateRight(hashCode2, 3);
        } else {
            SlotReader slotReader2 = composerImpl2.reader;
            int i26 = slotReader2.parent;
            int[] iArr3 = slotReader2.groups;
            int i27 = iArr3[i26 * 5];
            Object objectKey = slotReader2.objectKey(iArr3, i26);
            SlotReader slotReader3 = composerImpl2.reader;
            Object aux = slotReader3.aux(slotReader3.groups, i26);
            if (objectKey != null) {
                hashCode = Integer.hashCode(objectKey instanceof Enum ? ((Enum) objectKey).ordinal() : objectKey.hashCode()) ^ Integer.rotateRight(composerImpl2.compoundKeyHash, 3);
            } else if (aux == null || i27 != 207 || aux.equals(neverEqualPolicy)) {
                hashCode = Integer.rotateRight(i22 ^ composerImpl2.compoundKeyHash, 3) ^ Integer.hashCode(i27);
            } else {
                composerImpl2.compoundKeyHash = Integer.rotateRight(Integer.rotateRight(i22 ^ composerImpl2.compoundKeyHash, 3) ^ Integer.hashCode(aux.hashCode()), 3);
            }
            composerImpl2.compoundKeyHash = Integer.rotateRight(hashCode, 3);
        }
        int i28 = composerImpl2.groupNodeCount;
        Pending pending3 = composerImpl2.pending;
        ArrayList arrayList5 = composerImpl2.invalidations;
        ComposerChangeListWriter composerChangeListWriter3 = composerImpl2.changeListWriter;
        if (pending3 != null) {
            ArrayList arrayList6 = pending3.keyInfos;
            if (arrayList6.size() > 0) {
                ArrayList arrayList7 = pending3.usedKeys;
                HashSet hashSet = new HashSet(arrayList7.size());
                int size = arrayList7.size();
                for (int i29 = 0; i29 < size; i29++) {
                    hashSet.add(arrayList7.get(i29));
                }
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                int size2 = arrayList7.size();
                int size3 = arrayList6.size();
                int i30 = 0;
                int i31 = 0;
                int i32 = 0;
                while (i31 < size3) {
                    KeyInfo keyInfo = (KeyInfo) arrayList6.get(i31);
                    boolean contains = hashSet.contains(keyInfo);
                    MutableIntObjectMap mutableIntObjectMap3 = pending3.groupInfos;
                    HashSet hashSet2 = hashSet;
                    int i33 = pending3.startIndex;
                    if (contains) {
                        i16 = size3;
                        c = 3;
                        if (!linkedHashSet2.contains(keyInfo)) {
                            if (i30 < size2) {
                                KeyInfo keyInfo2 = (KeyInfo) arrayList7.get(i30);
                                if (keyInfo2 != keyInfo) {
                                    GroupInfo groupInfo = (GroupInfo) mutableIntObjectMap3.get(keyInfo2.location);
                                    int i34 = groupInfo != null ? groupInfo.nodeIndex : -1;
                                    linkedHashSet2.add(keyInfo2);
                                    linkedHashSet = linkedHashSet2;
                                    i19 = i32;
                                    if (i34 != i19) {
                                        pending2 = pending3;
                                        GroupInfo groupInfo2 = (GroupInfo) mutableIntObjectMap3.get(keyInfo2.location);
                                        int i35 = groupInfo2 != null ? groupInfo2.nodeCount : keyInfo2.nodes;
                                        i18 = size2;
                                        int i36 = i34 + i33;
                                        int i37 = i33 + i19;
                                        if (i35 > 0) {
                                            arrayList4 = arrayList7;
                                            int i38 = composerChangeListWriter3.moveCount;
                                            if (i38 > 0) {
                                                arrayList2 = arrayList5;
                                                intStack2 = intStack3;
                                                if (composerChangeListWriter3.moveFrom == i36 - i38 && composerChangeListWriter3.moveTo == i37 - i38) {
                                                    composerChangeListWriter3.moveCount = i38 + i35;
                                                }
                                            } else {
                                                intStack2 = intStack3;
                                                arrayList2 = arrayList5;
                                            }
                                            composerChangeListWriter3.realizeNodeMovementOperations();
                                            composerChangeListWriter3.moveFrom = i36;
                                            composerChangeListWriter3.moveTo = i37;
                                            composerChangeListWriter3.moveCount = i35;
                                        } else {
                                            intStack2 = intStack3;
                                            arrayList2 = arrayList5;
                                            arrayList4 = arrayList7;
                                            composerChangeListWriter3.getClass();
                                        }
                                        char c2 = 7;
                                        if (i34 > i19) {
                                            Object[] objArr7 = mutableIntObjectMap3.values;
                                            long[] jArr5 = mutableIntObjectMap3.metadata;
                                            int length = jArr5.length - 2;
                                            if (length >= 0) {
                                                composerChangeListWriter2 = composerChangeListWriter3;
                                                arrayList3 = arrayList6;
                                                int i39 = 0;
                                                while (true) {
                                                    long j = jArr5[i39];
                                                    i20 = i31;
                                                    mutableIntObjectMap2 = mutableIntObjectMap3;
                                                    if ((((~j) << c2) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i40 = 8 - ((~(i39 - length)) >>> 31);
                                                        int i41 = 0;
                                                        while (i41 < i40) {
                                                            if ((j & 255) < 128) {
                                                                GroupInfo groupInfo3 = (GroupInfo) objArr7[(i39 << 3) + i41];
                                                                objArr4 = objArr7;
                                                                int i42 = groupInfo3.nodeIndex;
                                                                jArr4 = jArr5;
                                                                if (i34 <= i42 && i42 < i34 + i35) {
                                                                    groupInfo3.nodeIndex = (i42 - i34) + i19;
                                                                } else if (i19 <= i42 && i42 < i34) {
                                                                    groupInfo3.nodeIndex = i42 + i35;
                                                                }
                                                            } else {
                                                                objArr4 = objArr7;
                                                                jArr4 = jArr5;
                                                            }
                                                            j >>= 8;
                                                            i41++;
                                                            objArr7 = objArr4;
                                                            jArr5 = jArr4;
                                                        }
                                                        objArr3 = objArr7;
                                                        jArr3 = jArr5;
                                                        if (i40 != 8) {
                                                            break;
                                                        }
                                                    } else {
                                                        objArr3 = objArr7;
                                                        jArr3 = jArr5;
                                                    }
                                                    if (i39 == length) {
                                                        break;
                                                    }
                                                    i39++;
                                                    mutableIntObjectMap3 = mutableIntObjectMap2;
                                                    i31 = i20;
                                                    objArr7 = objArr3;
                                                    jArr5 = jArr3;
                                                    c2 = 7;
                                                }
                                            } else {
                                                i20 = i31;
                                                mutableIntObjectMap2 = mutableIntObjectMap3;
                                                composerChangeListWriter2 = composerChangeListWriter3;
                                                arrayList3 = arrayList6;
                                            }
                                        } else {
                                            i20 = i31;
                                            mutableIntObjectMap2 = mutableIntObjectMap3;
                                            composerChangeListWriter2 = composerChangeListWriter3;
                                            arrayList3 = arrayList6;
                                            if (i19 > i34) {
                                                mutableIntObjectMap = mutableIntObjectMap2;
                                                Object[] objArr8 = mutableIntObjectMap.values;
                                                long[] jArr6 = mutableIntObjectMap.metadata;
                                                int length2 = jArr6.length - 2;
                                                if (length2 >= 0) {
                                                    int i43 = 0;
                                                    while (true) {
                                                        long j2 = jArr6[i43];
                                                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i44 = 8 - ((~(i43 - length2)) >>> 31);
                                                            int i45 = 0;
                                                            while (i45 < i44) {
                                                                if ((j2 & 255) < 128) {
                                                                    objArr2 = objArr8;
                                                                    GroupInfo groupInfo4 = (GroupInfo) objArr8[(i43 << 3) + i45];
                                                                    jArr2 = jArr6;
                                                                    int i46 = groupInfo4.nodeIndex;
                                                                    i21 = i28;
                                                                    if (i34 <= i46 && i46 < i34 + i35) {
                                                                        groupInfo4.nodeIndex = (i46 - i34) + i19;
                                                                    } else if (i34 + 1 <= i46 && i46 < i19) {
                                                                        groupInfo4.nodeIndex = i46 - i35;
                                                                    }
                                                                } else {
                                                                    i21 = i28;
                                                                    objArr2 = objArr8;
                                                                    jArr2 = jArr6;
                                                                }
                                                                j2 >>= 8;
                                                                i45++;
                                                                jArr6 = jArr2;
                                                                objArr8 = objArr2;
                                                                i28 = i21;
                                                            }
                                                            i17 = i28;
                                                            objArr = objArr8;
                                                            jArr = jArr6;
                                                            if (i44 != 8) {
                                                                break;
                                                            }
                                                        } else {
                                                            i17 = i28;
                                                            objArr = objArr8;
                                                            jArr = jArr6;
                                                        }
                                                        if (i43 == length2) {
                                                            break;
                                                        }
                                                        i43++;
                                                        jArr6 = jArr;
                                                        objArr8 = objArr;
                                                        i28 = i17;
                                                    }
                                                } else {
                                                    i17 = i28;
                                                }
                                            }
                                        }
                                        i17 = i28;
                                        mutableIntObjectMap = mutableIntObjectMap2;
                                    } else {
                                        intStack2 = intStack3;
                                        i17 = i28;
                                        pending2 = pending3;
                                        arrayList2 = arrayList5;
                                        i18 = size2;
                                        i20 = i31;
                                        mutableIntObjectMap = mutableIntObjectMap3;
                                        composerChangeListWriter2 = composerChangeListWriter3;
                                        arrayList3 = arrayList6;
                                        arrayList4 = arrayList7;
                                    }
                                    i31 = i20;
                                } else {
                                    intStack2 = intStack3;
                                    i17 = i28;
                                    linkedHashSet = linkedHashSet2;
                                    arrayList2 = arrayList5;
                                    i18 = size2;
                                    mutableIntObjectMap = mutableIntObjectMap3;
                                    composerChangeListWriter2 = composerChangeListWriter3;
                                    arrayList3 = arrayList6;
                                    arrayList4 = arrayList7;
                                    i19 = i32;
                                    pending2 = pending3;
                                    i31++;
                                }
                                i30++;
                                GroupInfo groupInfo5 = (GroupInfo) mutableIntObjectMap.get(keyInfo2.location);
                                int i47 = (groupInfo5 != null ? groupInfo5.nodeCount : keyInfo2.nodes) + i19;
                                pending3 = pending2;
                                size3 = i16;
                                linkedHashSet2 = linkedHashSet;
                                hashSet = hashSet2;
                                size2 = i18;
                                arrayList7 = arrayList4;
                                arrayList5 = arrayList2;
                                composerChangeListWriter3 = composerChangeListWriter2;
                                arrayList6 = arrayList3;
                                i28 = i17;
                                i32 = i47;
                                intStack3 = intStack2;
                            } else {
                                size3 = i16;
                                linkedHashSet2 = linkedHashSet2;
                                hashSet = hashSet2;
                            }
                        }
                    } else {
                        i16 = size3;
                        GroupInfo groupInfo6 = (GroupInfo) mutableIntObjectMap3.get(keyInfo.location);
                        composerChangeListWriter3.removeNode((groupInfo6 != null ? groupInfo6.nodeIndex : -1) + i33, keyInfo.nodes);
                        int i48 = keyInfo.location;
                        pending3.updateNodeCount(i48, 0);
                        composerChangeListWriter3.writersReaderDelta = (i48 - composerChangeListWriter3.composer.reader.currentGroup) + composerChangeListWriter3.writersReaderDelta;
                        composerImpl2.reader.reposition(i48);
                        recordDelete();
                        composerImpl2.reader.skipGroup();
                        c = 3;
                        AnchoredGroupPath.access$removeRange(arrayList5, i48, composerImpl2.reader.groups[(i48 * 5) + 3] + i48);
                    }
                    i31++;
                    size3 = i16;
                    hashSet = hashSet2;
                }
                intStack = intStack3;
                i = i28;
                arrayList = arrayList5;
                ComposerChangeListWriter composerChangeListWriter4 = composerChangeListWriter3;
                composerChangeListWriter4.realizeNodeMovementOperations();
                if (arrayList6.size() > 0) {
                    SlotReader slotReader4 = composerImpl2.reader;
                    composerChangeListWriter = composerChangeListWriter4;
                    composerChangeListWriter.writersReaderDelta = (slotReader4.currentEnd - composerChangeListWriter.composer.reader.currentGroup) + composerChangeListWriter.writersReaderDelta;
                    slotReader4.skipToGroupEnd();
                } else {
                    composerChangeListWriter = composerChangeListWriter4;
                }
                i2 = composerImpl2.nodeIndex;
                while (true) {
                    slotReader = composerImpl2.reader;
                    if (slotReader.emptyCount > 0 && (i15 = slotReader.currentGroup) != slotReader.currentEnd) {
                        ComposerImpl composerImpl3 = composerImpl2;
                        recordDelete();
                        composerChangeListWriter.removeNode(i2, composerImpl3.reader.skipGroup());
                        ArrayList arrayList8 = arrayList;
                        AnchoredGroupPath.access$removeRange(arrayList8, i15, composerImpl3.reader.currentGroup);
                        composerImpl2 = composerImpl3;
                        i = i;
                        arrayList = arrayList8;
                    }
                }
                z2 = composerImpl2.inserting;
                String str3 = " object arguments (";
                if (z2) {
                    z3 = z2;
                    ComposerImpl composerImpl4 = composerImpl2;
                    if (z) {
                        composerChangeListWriter.moveUp();
                    }
                    SlotReader slotReader5 = composerImpl4.reader;
                    int i49 = slotReader5.currentSlotEnd - slotReader5.currentSlot;
                    if (i49 > 0) {
                        if (i49 > 0) {
                            composerChangeListWriter.realizeOperationLocation(false);
                            SlotReader slotReader6 = composerChangeListWriter.composer.reader;
                            if (slotReader6.groupsSize > 0) {
                                int i50 = slotReader6.parent;
                                IntStack intStack4 = composerChangeListWriter.startedGroups;
                                int i51 = intStack4.tos;
                                if ((i51 > 0 ? intStack4.slots[i51 - 1] : -2) != i50) {
                                    if (!composerChangeListWriter.startedGroup && composerChangeListWriter.implicitRootStart) {
                                        composerChangeListWriter.realizeOperationLocation(false);
                                        ChangeList changeList = composerChangeListWriter.changeList;
                                        changeList.getClass();
                                        changeList.operations.push(Operation.EnsureRootGroupStarted.INSTANCE);
                                        composerChangeListWriter.startedGroup = true;
                                    }
                                    if (i50 > 0) {
                                        Anchor anchor = slotReader6.anchor(i50);
                                        intStack4.push(i50);
                                        composerChangeListWriter.realizeOperationLocation(false);
                                        ChangeList changeList2 = composerChangeListWriter.changeList;
                                        changeList2.getClass();
                                        Operation.EnsureGroupStarted ensureGroupStarted = Operation.EnsureGroupStarted.INSTANCE;
                                        Operations operations = changeList2.operations;
                                        operations.pushOp(ensureGroupStarted);
                                        Trace.m645setObjectDKhxnng(operations, 0, anchor);
                                        int i52 = operations.pushedIntMask;
                                        int i53 = ensureGroupStarted.ints;
                                        int access$createExpectedArgMask2 = Operations.access$createExpectedArgMask(operations, i53);
                                        int i54 = ensureGroupStarted.objects;
                                        if (i52 != access$createExpectedArgMask2 || operations.pushedObjectMask != Operations.access$createExpectedArgMask(operations, i54)) {
                                            int i55 = 1;
                                            StringBuilder sb = new StringBuilder();
                                            int i56 = 0;
                                            int i57 = 0;
                                            while (i56 < i53) {
                                                if (((i55 << i56) & operations.pushedIntMask) != 0) {
                                                    if (i57 > 0) {
                                                        sb.append(", ");
                                                    }
                                                    sb.append(ensureGroupStarted.mo239intParamNamew8GmfQM(i56));
                                                    i57++;
                                                }
                                                i56++;
                                                i55 = 1;
                                            }
                                            String sb2 = sb.toString();
                                            StringBuilder m = Scale$$ExternalSyntheticOutline0.m(sb2, "StringBuilder().apply(builderAction).toString()");
                                            int i58 = 0;
                                            int i59 = 0;
                                            while (i58 < i54) {
                                                int i60 = i54;
                                                if (((1 << i58) & operations.pushedObjectMask) != 0) {
                                                    if (i57 > 0) {
                                                        m.append(", ");
                                                    }
                                                    m.append(ensureGroupStarted.mo240objectParamName31yXWZQ(i58));
                                                    i59++;
                                                }
                                                i58++;
                                                i54 = i60;
                                            }
                                            String sb3 = m.toString();
                                            Intrinsics.checkNotNullExpressionValue(sb3, "StringBuilder().apply(builderAction).toString()");
                                            StringBuilder sb4 = new StringBuilder("Error while pushing ");
                                            sb4.append(ensureGroupStarted);
                                            sb4.append(". Not all arguments were provided. Missing ");
                                            Scale$$ExternalSyntheticOutline0.m(sb4, i57, " int arguments (", sb2, ") and ");
                                            Scale$$ExternalSyntheticOutline0.m$1(sb4, i59, " object arguments (", sb3, ").");
                                            throw null;
                                        }
                                        composerChangeListWriter.startedGroup = true;
                                    }
                                }
                            }
                            ChangeList changeList3 = composerChangeListWriter.changeList;
                            changeList3.getClass();
                            Operation.TrimParentValues trimParentValues = Operation.TrimParentValues.INSTANCE;
                            Operations operations2 = changeList3.operations;
                            operations2.pushOp(trimParentValues);
                            Trace.m644setIntA6tL2VI(operations2, 0, i49);
                            int i61 = operations2.pushedIntMask;
                            int i62 = trimParentValues.ints;
                            int access$createExpectedArgMask3 = Operations.access$createExpectedArgMask(operations2, i62);
                            int i63 = trimParentValues.objects;
                            if (i61 != access$createExpectedArgMask3 || operations2.pushedObjectMask != Operations.access$createExpectedArgMask(operations2, i63)) {
                                StringBuilder sb5 = new StringBuilder();
                                int i64 = 0;
                                for (int i65 = 0; i65 < i62; i65++) {
                                    if (((1 << i65) & operations2.pushedIntMask) != 0) {
                                        if (i64 > 0) {
                                            sb5.append(", ");
                                        }
                                        sb5.append(trimParentValues.mo239intParamNamew8GmfQM(i65));
                                        i64++;
                                    }
                                }
                                String sb6 = sb5.toString();
                                StringBuilder m2 = Scale$$ExternalSyntheticOutline0.m(sb6, "StringBuilder().apply(builderAction).toString()");
                                int i66 = 0;
                                int i67 = 0;
                                while (i66 < i63) {
                                    int i68 = i63;
                                    if (((1 << i66) & operations2.pushedObjectMask) != 0) {
                                        if (i64 > 0) {
                                            m2.append(", ");
                                        }
                                        m2.append(trimParentValues.mo240objectParamName31yXWZQ(i66));
                                        i67++;
                                    }
                                    i66++;
                                    i63 = i68;
                                }
                                String sb7 = m2.toString();
                                Intrinsics.checkNotNullExpressionValue(sb7, "StringBuilder().apply(builderAction).toString()");
                                StringBuilder sb8 = new StringBuilder("Error while pushing ");
                                sb8.append(trimParentValues);
                                sb8.append(". Not all arguments were provided. Missing ");
                                Scale$$ExternalSyntheticOutline0.m(sb8, i64, " int arguments (", sb6, ") and ");
                                Scale$$ExternalSyntheticOutline0.m$1(sb8, i67, " object arguments (", sb7, ").");
                                throw null;
                            }
                        } else {
                            composerChangeListWriter.getClass();
                        }
                    }
                    int i69 = composerChangeListWriter.composer.reader.parent;
                    IntStack intStack5 = composerChangeListWriter.startedGroups;
                    int i70 = intStack5.tos;
                    if ((i70 > 0 ? intStack5.slots[i70 - 1] : -1) > i69) {
                        AnchoredGroupPath.composeImmediateRuntimeError("Missed recording an endGroup");
                        throw null;
                    }
                    if ((i70 > 0 ? intStack5.slots[i70 - 1] : -1) == i69) {
                        composerChangeListWriter.realizeOperationLocation(false);
                        intStack5.pop();
                        ChangeList changeList4 = composerChangeListWriter.changeList;
                        changeList4.getClass();
                        changeList4.operations.push(Operation.EndCurrentGroup.INSTANCE);
                    }
                    composerImpl = this;
                    int i71 = composerImpl.reader.parent;
                    int i72 = i;
                    if (i72 != composerImpl.updatedNodeCount(i71)) {
                        composerImpl.updateNodeCountOverrides(i71, i72);
                    }
                    i3 = z ? 1 : i72;
                    composerImpl.reader.endGroup();
                    composerChangeListWriter.realizeNodeMovementOperations();
                } else {
                    if (z) {
                        FixupList fixupList2 = composerImpl2.insertFixups;
                        Operations operations3 = fixupList2.pendingOperations;
                        if (!operations3.isNotEmpty()) {
                            AnchoredGroupPath.composeImmediateRuntimeError("Cannot end node insertion, there are no pending operations that can be realized.");
                            throw null;
                        }
                        if (operations3.isEmpty()) {
                            throw new NoSuchElementException("Cannot pop(), because the stack is empty.");
                        }
                        Operation[] operationArr = operations3.opCodes;
                        int i73 = operations3.opCodesSize - 1;
                        operations3.opCodesSize = i73;
                        Operation operation = operationArr[i73];
                        Intrinsics.checkNotNull(operation);
                        operations3.opCodes[operations3.opCodesSize] = null;
                        Operations operations4 = fixupList2.operations;
                        operations4.pushOp(operation);
                        int i74 = operations3.objectArgsSize;
                        int i75 = operations4.objectArgsSize;
                        z3 = z2;
                        str = ").";
                        int i76 = 0;
                        while (true) {
                            i13 = operation.objects;
                            if (i76 >= i13) {
                                break;
                            }
                            i75--;
                            i74--;
                            Object[] objArr9 = operations4.objectArgs;
                            String str4 = str3;
                            Object[] objArr10 = operations3.objectArgs;
                            objArr9[i75] = objArr10[i74];
                            objArr10[i74] = null;
                            i76++;
                            str3 = str4;
                        }
                        str2 = str3;
                        int i77 = operations3.intArgsSize;
                        int i78 = operations4.intArgsSize;
                        int i79 = 0;
                        while (true) {
                            i14 = operation.ints;
                            if (i79 >= i14) {
                                break;
                            }
                            i78--;
                            i77--;
                            int[] iArr4 = operations4.intArgs;
                            Operations operations5 = operations4;
                            int[] iArr5 = operations3.intArgs;
                            iArr4[i78] = iArr5[i77];
                            iArr5[i77] = 0;
                            i79++;
                            operations4 = operations5;
                        }
                        operations3.objectArgsSize -= i13;
                        operations3.intArgsSize -= i14;
                        i4 = 1;
                    } else {
                        z3 = z2;
                        str = ").";
                        str2 = " object arguments (";
                        i4 = i;
                    }
                    SlotReader slotReader7 = composerImpl2.reader;
                    int i80 = slotReader7.emptyCount;
                    if (i80 <= 0) {
                        AnchoredGroupPath.throwIllegalArgumentException("Unbalanced begin/end empty");
                        throw null;
                    }
                    slotReader7.emptyCount = i80 - 1;
                    SlotWriter slotWriter4 = composerImpl2.writer;
                    int i81 = slotWriter4.parent;
                    slotWriter4.endGroup();
                    if (composerImpl2.reader.emptyCount > 0) {
                        composerImpl = composerImpl2;
                        i7 = i4;
                    } else {
                        int i82 = (-2) - i81;
                        composerImpl2.writer.endInsert();
                        composerImpl2.writer.close(true);
                        Anchor anchor2 = composerImpl2.insertAnchor;
                        if (composerImpl2.insertFixups.operations.isEmpty()) {
                            SlotTable slotTable2 = composerImpl2.insertTable;
                            composerChangeListWriter.pushPendingUpsAndDowns();
                            composerChangeListWriter.realizeOperationLocation(false);
                            SlotReader slotReader8 = composerChangeListWriter.composer.reader;
                            if (slotReader8.groupsSize > 0) {
                                int i83 = slotReader8.parent;
                                IntStack intStack6 = composerChangeListWriter.startedGroups;
                                int i84 = intStack6.tos;
                                i5 = i4;
                                if ((i84 > 0 ? intStack6.slots[i84 - 1] : -2) != i83) {
                                    if (!composerChangeListWriter.startedGroup && composerChangeListWriter.implicitRootStart) {
                                        composerChangeListWriter.realizeOperationLocation(false);
                                        ChangeList changeList5 = composerChangeListWriter.changeList;
                                        changeList5.getClass();
                                        changeList5.operations.push(Operation.EnsureRootGroupStarted.INSTANCE);
                                        composerChangeListWriter.startedGroup = true;
                                    }
                                    if (i83 > 0) {
                                        Anchor anchor3 = slotReader8.anchor(i83);
                                        intStack6.push(i83);
                                        composerChangeListWriter.realizeOperationLocation(false);
                                        ChangeList changeList6 = composerChangeListWriter.changeList;
                                        changeList6.getClass();
                                        Operation.EnsureGroupStarted ensureGroupStarted2 = Operation.EnsureGroupStarted.INSTANCE;
                                        Operations operations6 = changeList6.operations;
                                        operations6.pushOp(ensureGroupStarted2);
                                        Trace.m645setObjectDKhxnng(operations6, 0, anchor3);
                                        int i85 = operations6.pushedIntMask;
                                        int i86 = ensureGroupStarted2.ints;
                                        int access$createExpectedArgMask4 = Operations.access$createExpectedArgMask(operations6, i86);
                                        i6 = i82;
                                        int i87 = ensureGroupStarted2.objects;
                                        if (i85 != access$createExpectedArgMask4 || operations6.pushedObjectMask != Operations.access$createExpectedArgMask(operations6, i87)) {
                                            int i88 = 1;
                                            StringBuilder sb9 = new StringBuilder();
                                            int i89 = 0;
                                            int i90 = 0;
                                            while (i89 < i86) {
                                                if ((operations6.pushedIntMask & (i88 << i89)) != 0) {
                                                    if (i90 > 0) {
                                                        sb9.append(", ");
                                                    }
                                                    sb9.append(ensureGroupStarted2.mo239intParamNamew8GmfQM(i89));
                                                    i90++;
                                                }
                                                i89++;
                                                i88 = 1;
                                            }
                                            String sb10 = sb9.toString();
                                            StringBuilder m3 = Scale$$ExternalSyntheticOutline0.m(sb10, "StringBuilder().apply(builderAction).toString()");
                                            int i91 = 0;
                                            for (int i92 = 0; i92 < i87; i92++) {
                                                if ((operations6.pushedObjectMask & (1 << i92)) != 0) {
                                                    if (i90 > 0) {
                                                        m3.append(", ");
                                                    }
                                                    m3.append(ensureGroupStarted2.mo240objectParamName31yXWZQ(i92));
                                                    i91++;
                                                }
                                            }
                                            String sb11 = m3.toString();
                                            Intrinsics.checkNotNullExpressionValue(sb11, "StringBuilder().apply(builderAction).toString()");
                                            StringBuilder sb12 = new StringBuilder("Error while pushing ");
                                            sb12.append(ensureGroupStarted2);
                                            sb12.append(". Not all arguments were provided. Missing ");
                                            Scale$$ExternalSyntheticOutline0.m(sb12, i90, " int arguments (", sb10, ") and ");
                                            Scale$$ExternalSyntheticOutline0.m$1(sb12, i91, str2, sb11, str);
                                            throw null;
                                        }
                                        composerChangeListWriter.startedGroup = true;
                                        String str5 = str;
                                        String str6 = str2;
                                        composerChangeListWriter.realizeNodeMovementOperations();
                                        ChangeList changeList7 = composerChangeListWriter.changeList;
                                        changeList7.getClass();
                                        insertSlots = Operation.InsertSlots.INSTANCE;
                                        Operations operations7 = changeList7.operations;
                                        operations7.pushOp(insertSlots);
                                        Trace.m645setObjectDKhxnng(operations7, 0, anchor2);
                                        Trace.m645setObjectDKhxnng(operations7, 1, slotTable2);
                                        i8 = operations7.pushedIntMask;
                                        i9 = insertSlots.ints;
                                        access$createExpectedArgMask = Operations.access$createExpectedArgMask(operations7, i9);
                                        i10 = insertSlots.objects;
                                        if (i8 == access$createExpectedArgMask || operations7.pushedObjectMask != Operations.access$createExpectedArgMask(operations7, i10)) {
                                            StringBuilder sb13 = new StringBuilder();
                                            int i93 = 0;
                                            for (i11 = 0; i11 < i9; i11++) {
                                                if (((1 << i11) & operations7.pushedIntMask) != 0) {
                                                    if (i93 > 0) {
                                                        sb13.append(", ");
                                                    }
                                                    sb13.append(insertSlots.mo239intParamNamew8GmfQM(i11));
                                                    i93++;
                                                }
                                            }
                                            String sb14 = sb13.toString();
                                            StringBuilder m4 = Scale$$ExternalSyntheticOutline0.m(sb14, "StringBuilder().apply(builderAction).toString()");
                                            i12 = 0;
                                            int i94 = 0;
                                            while (i12 < i10) {
                                                int i95 = i10;
                                                if (((1 << i12) & operations7.pushedObjectMask) != 0) {
                                                    if (i93 > 0) {
                                                        m4.append(", ");
                                                    }
                                                    m4.append(insertSlots.mo240objectParamName31yXWZQ(i12));
                                                    i94++;
                                                }
                                                i12++;
                                                i10 = i95;
                                            }
                                            String sb15 = m4.toString();
                                            Intrinsics.checkNotNullExpressionValue(sb15, "StringBuilder().apply(builderAction).toString()");
                                            StringBuilder sb16 = new StringBuilder("Error while pushing ");
                                            sb16.append(insertSlots);
                                            sb16.append(". Not all arguments were provided. Missing ");
                                            Scale$$ExternalSyntheticOutline0.m(sb16, i93, " int arguments (", sb14, ") and ");
                                            Scale$$ExternalSyntheticOutline0.m$1(sb16, i94, str6, sb15, str5);
                                            throw null;
                                        }
                                        composerImpl = composerImpl2;
                                    }
                                }
                            } else {
                                i5 = i4;
                            }
                            i6 = i82;
                            String str52 = str;
                            String str62 = str2;
                            composerChangeListWriter.realizeNodeMovementOperations();
                            ChangeList changeList72 = composerChangeListWriter.changeList;
                            changeList72.getClass();
                            insertSlots = Operation.InsertSlots.INSTANCE;
                            Operations operations72 = changeList72.operations;
                            operations72.pushOp(insertSlots);
                            Trace.m645setObjectDKhxnng(operations72, 0, anchor2);
                            Trace.m645setObjectDKhxnng(operations72, 1, slotTable2);
                            i8 = operations72.pushedIntMask;
                            i9 = insertSlots.ints;
                            access$createExpectedArgMask = Operations.access$createExpectedArgMask(operations72, i9);
                            i10 = insertSlots.objects;
                            if (i8 == access$createExpectedArgMask) {
                            }
                            StringBuilder sb132 = new StringBuilder();
                            int i932 = 0;
                            while (i11 < i9) {
                            }
                            String sb142 = sb132.toString();
                            StringBuilder m42 = Scale$$ExternalSyntheticOutline0.m(sb142, "StringBuilder().apply(builderAction).toString()");
                            i12 = 0;
                            int i942 = 0;
                            while (i12 < i10) {
                            }
                            String sb152 = m42.toString();
                            Intrinsics.checkNotNullExpressionValue(sb152, "StringBuilder().apply(builderAction).toString()");
                            StringBuilder sb162 = new StringBuilder("Error while pushing ");
                            sb162.append(insertSlots);
                            sb162.append(". Not all arguments were provided. Missing ");
                            Scale$$ExternalSyntheticOutline0.m(sb162, i932, " int arguments (", sb142, ") and ");
                            Scale$$ExternalSyntheticOutline0.m$1(sb162, i942, str62, sb152, str52);
                            throw null;
                        }
                        i5 = i4;
                        i6 = i82;
                        String str7 = str;
                        String str8 = str2;
                        SlotTable slotTable3 = composerImpl2.insertTable;
                        FixupList fixupList3 = composerImpl2.insertFixups;
                        composerChangeListWriter.pushPendingUpsAndDowns();
                        composerChangeListWriter.realizeOperationLocation(false);
                        SlotReader slotReader9 = composerChangeListWriter.composer.reader;
                        if (slotReader9.groupsSize > 0) {
                            int i96 = slotReader9.parent;
                            IntStack intStack7 = composerChangeListWriter.startedGroups;
                            int i97 = intStack7.tos;
                            fixupList = fixupList3;
                            if ((i97 > 0 ? intStack7.slots[i97 - 1] : -2) != i96) {
                                if (!composerChangeListWriter.startedGroup && composerChangeListWriter.implicitRootStart) {
                                    composerChangeListWriter.realizeOperationLocation(false);
                                    ChangeList changeList8 = composerChangeListWriter.changeList;
                                    changeList8.getClass();
                                    changeList8.operations.push(Operation.EnsureRootGroupStarted.INSTANCE);
                                    composerChangeListWriter.startedGroup = true;
                                }
                                if (i96 > 0) {
                                    Anchor anchor4 = slotReader9.anchor(i96);
                                    intStack7.push(i96);
                                    composerChangeListWriter.realizeOperationLocation(false);
                                    ChangeList changeList9 = composerChangeListWriter.changeList;
                                    changeList9.getClass();
                                    Operation.EnsureGroupStarted ensureGroupStarted3 = Operation.EnsureGroupStarted.INSTANCE;
                                    Operations operations8 = changeList9.operations;
                                    operations8.pushOp(ensureGroupStarted3);
                                    Trace.m645setObjectDKhxnng(operations8, 0, anchor4);
                                    int i98 = operations8.pushedIntMask;
                                    int i99 = ensureGroupStarted3.ints;
                                    int access$createExpectedArgMask5 = Operations.access$createExpectedArgMask(operations8, i99);
                                    slotTable = slotTable3;
                                    int i100 = ensureGroupStarted3.objects;
                                    if (i98 != access$createExpectedArgMask5 || operations8.pushedObjectMask != Operations.access$createExpectedArgMask(operations8, i100)) {
                                        int i101 = 1;
                                        StringBuilder sb17 = new StringBuilder();
                                        int i102 = 0;
                                        int i103 = 0;
                                        while (i102 < i99) {
                                            if (((i101 << i102) & operations8.pushedIntMask) != 0) {
                                                if (i103 > 0) {
                                                    sb17.append(", ");
                                                }
                                                sb17.append(ensureGroupStarted3.mo239intParamNamew8GmfQM(i102));
                                                i103++;
                                            }
                                            i102++;
                                            i101 = 1;
                                        }
                                        String sb18 = sb17.toString();
                                        StringBuilder m5 = Scale$$ExternalSyntheticOutline0.m(sb18, "StringBuilder().apply(builderAction).toString()");
                                        int i104 = 0;
                                        int i105 = 0;
                                        while (i104 < i100) {
                                            int i106 = i100;
                                            if (((1 << i104) & operations8.pushedObjectMask) != 0) {
                                                if (i103 > 0) {
                                                    m5.append(", ");
                                                }
                                                m5.append(ensureGroupStarted3.mo240objectParamName31yXWZQ(i104));
                                                i105++;
                                            }
                                            i104++;
                                            i100 = i106;
                                        }
                                        String sb19 = m5.toString();
                                        Intrinsics.checkNotNullExpressionValue(sb19, "StringBuilder().apply(builderAction).toString()");
                                        StringBuilder sb20 = new StringBuilder("Error while pushing ");
                                        sb20.append(ensureGroupStarted3);
                                        sb20.append(". Not all arguments were provided. Missing ");
                                        Scale$$ExternalSyntheticOutline0.m(sb20, i103, " int arguments (", sb18, ") and ");
                                        Scale$$ExternalSyntheticOutline0.m$1(sb20, i105, str8, sb19, str7);
                                        throw null;
                                    }
                                    composerChangeListWriter.startedGroup = true;
                                }
                            }
                            slotTable = slotTable3;
                        } else {
                            slotTable = slotTable3;
                            fixupList = fixupList3;
                        }
                        composerChangeListWriter.realizeNodeMovementOperations();
                        ChangeList changeList10 = composerChangeListWriter.changeList;
                        changeList10.getClass();
                        Operation.InsertSlotsWithFixups insertSlotsWithFixups = Operation.InsertSlotsWithFixups.INSTANCE;
                        Operations operations9 = changeList10.operations;
                        operations9.pushOp(insertSlotsWithFixups);
                        Trace.m645setObjectDKhxnng(operations9, 0, anchor2);
                        Trace.m645setObjectDKhxnng(operations9, 1, slotTable);
                        Trace.m645setObjectDKhxnng(operations9, 2, fixupList);
                        int i107 = operations9.pushedIntMask;
                        int i108 = insertSlotsWithFixups.ints;
                        int access$createExpectedArgMask6 = Operations.access$createExpectedArgMask(operations9, i108);
                        int i109 = insertSlotsWithFixups.objects;
                        if (i107 != access$createExpectedArgMask6 || operations9.pushedObjectMask != Operations.access$createExpectedArgMask(operations9, i109)) {
                            StringBuilder sb21 = new StringBuilder();
                            int i110 = 0;
                            for (int i111 = 0; i111 < i108; i111++) {
                                if (((1 << i111) & operations9.pushedIntMask) != 0) {
                                    if (i110 > 0) {
                                        sb21.append(", ");
                                    }
                                    sb21.append(insertSlotsWithFixups.mo239intParamNamew8GmfQM(i111));
                                    i110++;
                                }
                            }
                            String sb22 = sb21.toString();
                            StringBuilder m6 = Scale$$ExternalSyntheticOutline0.m(sb22, "StringBuilder().apply(builderAction).toString()");
                            int i112 = 0;
                            int i113 = 0;
                            while (i112 < i109) {
                                int i114 = i109;
                                if (((1 << i112) & operations9.pushedObjectMask) != 0) {
                                    if (i110 > 0) {
                                        m6.append(", ");
                                    }
                                    m6.append(insertSlotsWithFixups.mo240objectParamName31yXWZQ(i112));
                                    i113++;
                                }
                                i112++;
                                i109 = i114;
                            }
                            String sb23 = m6.toString();
                            Intrinsics.checkNotNullExpressionValue(sb23, "StringBuilder().apply(builderAction).toString()");
                            StringBuilder sb24 = new StringBuilder("Error while pushing ");
                            sb24.append(insertSlotsWithFixups);
                            sb24.append(". Not all arguments were provided. Missing ");
                            Scale$$ExternalSyntheticOutline0.m(sb24, i110, " int arguments (", sb22, ") and ");
                            Scale$$ExternalSyntheticOutline0.m$1(sb24, i113, str8, sb23, str7);
                            throw null;
                        }
                        composerImpl = this;
                        composerImpl.insertFixups = new FixupList();
                        composerImpl.inserting = false;
                        if (composerImpl.slotTable.groupsSize == 0) {
                            i7 = i5;
                        } else {
                            int i115 = i6;
                            composerImpl.updateNodeCount(i115, 0);
                            i7 = i5;
                            composerImpl.updateNodeCountOverrides(i115, i7);
                        }
                    }
                    i3 = i7;
                }
                ArrayList arrayList9 = composerImpl.pendingStack.backing;
                pending = (Pending) arrayList9.remove(arrayList9.size() - 1);
                if (pending != null && !z3) {
                    pending.groupIndex++;
                }
                composerImpl.pending = pending;
                composerImpl.nodeIndex = intStack.pop() + i3;
                composerImpl.rGroupIndex = intStack.pop();
                composerImpl.groupNodeCount = intStack.pop() + i3;
            }
        }
        intStack = intStack3;
        i = i28;
        arrayList = arrayList5;
        composerChangeListWriter = composerChangeListWriter3;
        i2 = composerImpl2.nodeIndex;
        while (true) {
            slotReader = composerImpl2.reader;
            if (slotReader.emptyCount > 0) {
                break;
            }
            ComposerImpl composerImpl32 = composerImpl2;
            recordDelete();
            composerChangeListWriter.removeNode(i2, composerImpl32.reader.skipGroup());
            ArrayList arrayList82 = arrayList;
            AnchoredGroupPath.access$removeRange(arrayList82, i15, composerImpl32.reader.currentGroup);
            composerImpl2 = composerImpl32;
            i = i;
            arrayList = arrayList82;
        }
        z2 = composerImpl2.inserting;
        String str32 = " object arguments (";
        if (z2) {
        }
        ArrayList arrayList92 = composerImpl.pendingStack.backing;
        pending = (Pending) arrayList92.remove(arrayList92.size() - 1);
        if (pending != null) {
            pending.groupIndex++;
        }
        composerImpl.pending = pending;
        composerImpl.nodeIndex = intStack.pop() + i3;
        composerImpl.rGroupIndex = intStack.pop();
        composerImpl.groupNodeCount = intStack.pop() + i3;
    }

    public final void endDefaults() {
        end(false);
        RecomposeScopeImpl currentRecomposeScope$runtime_release = getCurrentRecomposeScope$runtime_release();
        if (currentRecomposeScope$runtime_release != null) {
            int i = currentRecomposeScope$runtime_release.flags;
            if ((i & 1) != 0) {
                currentRecomposeScope$runtime_release.flags = i | 2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final RecomposeScopeImpl endRestartGroup() {
        RecomposeScopeImpl recomposeScopeImpl;
        Anchor anchor;
        RecomposeScopeImpl$end$1$2 recomposeScopeImpl$end$1$2;
        Stack stack = this.invalidateStack;
        if (stack.backing.isEmpty()) {
            recomposeScopeImpl = null;
        } else {
            ArrayList arrayList = stack.backing;
            recomposeScopeImpl = (RecomposeScopeImpl) arrayList.remove(arrayList.size() - 1);
        }
        if (recomposeScopeImpl != null) {
            recomposeScopeImpl.flags &= -9;
        }
        if (recomposeScopeImpl != null) {
            int i = this.compositionToken;
            MutableObjectIntMap mutableObjectIntMap = recomposeScopeImpl.trackedInstances;
            if (mutableObjectIntMap != null && (recomposeScopeImpl.flags & 16) == 0) {
                Object[] objArr = mutableObjectIntMap.keys;
                int[] iArr = mutableObjectIntMap.values;
                long[] jArr = mutableObjectIntMap.metadata;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    loop0: while (true) {
                        long j = jArr[i2];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((j & 255) < 128) {
                                    int i5 = (i2 << 3) + i4;
                                    Object obj = objArr[i5];
                                    if (iArr[i5] != i) {
                                        recomposeScopeImpl$end$1$2 = new RecomposeScopeImpl$end$1$2(recomposeScopeImpl, i, mutableObjectIntMap, 0);
                                        break loop0;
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
                        }
                        i2++;
                    }
                    if (recomposeScopeImpl$end$1$2 != null) {
                        ChangeList changeList = this.changeListWriter.changeList;
                        changeList.getClass();
                        Operation.EndCompositionScope endCompositionScope = Operation.EndCompositionScope.INSTANCE;
                        Operations operations = changeList.operations;
                        operations.pushOp(endCompositionScope);
                        Trace.m645setObjectDKhxnng(operations, 0, recomposeScopeImpl$end$1$2);
                        Trace.m645setObjectDKhxnng(operations, 1, this.composition);
                        int i6 = operations.pushedIntMask;
                        int i7 = endCompositionScope.ints;
                        int access$createExpectedArgMask = Operations.access$createExpectedArgMask(operations, i7);
                        int i8 = endCompositionScope.objects;
                        if (i6 != access$createExpectedArgMask || operations.pushedObjectMask != Operations.access$createExpectedArgMask(operations, i8)) {
                            StringBuilder sb = new StringBuilder();
                            int i9 = 0;
                            for (int i10 = 0; i10 < i7; i10++) {
                                if ((operations.pushedIntMask & (1 << i10)) != 0) {
                                    if (i9 > 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(endCompositionScope.mo239intParamNamew8GmfQM(i10));
                                    i9++;
                                }
                            }
                            String sb2 = sb.toString();
                            StringBuilder m = Scale$$ExternalSyntheticOutline0.m(sb2, "StringBuilder().apply(builderAction).toString()");
                            int i11 = 0;
                            for (int i12 = 0; i12 < i8; i12++) {
                                if ((operations.pushedObjectMask & (1 << i12)) != 0) {
                                    if (i9 > 0) {
                                        m.append(", ");
                                    }
                                    m.append(endCompositionScope.mo240objectParamName31yXWZQ(i12));
                                    i11++;
                                }
                            }
                            String sb3 = m.toString();
                            Intrinsics.checkNotNullExpressionValue(sb3, "StringBuilder().apply(builderAction).toString()");
                            StringBuilder sb4 = new StringBuilder("Error while pushing ");
                            sb4.append(endCompositionScope);
                            sb4.append(". Not all arguments were provided. Missing ");
                            Scale$$ExternalSyntheticOutline0.m(sb4, i9, " int arguments (", sb2, ") and ");
                            Scale$$ExternalSyntheticOutline0.m$1(sb4, i11, " object arguments (", sb3, ").");
                            throw null;
                        }
                    }
                }
            }
            recomposeScopeImpl$end$1$2 = null;
            if (recomposeScopeImpl$end$1$2 != null) {
            }
        }
        RecomposeScopeImpl recomposeScopeImpl2 = null;
        if (recomposeScopeImpl != null) {
            int i13 = recomposeScopeImpl.flags;
            if ((i13 & 16) == 0 && ((i13 & 1) != 0 || this.forceRecomposeScopes)) {
                if (recomposeScopeImpl.anchor == null) {
                    if (this.inserting) {
                        SlotWriter slotWriter = this.writer;
                        anchor = slotWriter.anchor(slotWriter.parent);
                    } else {
                        SlotReader slotReader = this.reader;
                        anchor = slotReader.anchor(slotReader.parent);
                    }
                    recomposeScopeImpl.anchor = anchor;
                }
                recomposeScopeImpl.flags &= -5;
                recomposeScopeImpl2 = recomposeScopeImpl;
            }
        }
        end(false);
        return recomposeScopeImpl2;
    }

    public final void endRoot() {
        end(false);
        this.parentContext.doneComposing$runtime_release();
        end(false);
        ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
        if (composerChangeListWriter.startedGroup) {
            composerChangeListWriter.realizeOperationLocation(false);
            composerChangeListWriter.realizeOperationLocation(false);
            ChangeList changeList = composerChangeListWriter.changeList;
            changeList.getClass();
            changeList.operations.push(Operation.EndCurrentGroup.INSTANCE);
            composerChangeListWriter.startedGroup = false;
        }
        composerChangeListWriter.pushPendingUpsAndDowns();
        if (!(composerChangeListWriter.startedGroups.tos == 0)) {
            AnchoredGroupPath.composeImmediateRuntimeError("Missed recording an endGroup()");
            throw null;
        }
        if (!this.pendingStack.backing.isEmpty()) {
            AnchoredGroupPath.composeImmediateRuntimeError("Start/end imbalance");
            throw null;
        }
        cleanUpCompose();
        this.reader.close();
        this.providersInvalid = this.providersInvalidStack.pop() != 0;
    }

    public final void enterGroup(boolean z, Pending pending) {
        this.pendingStack.backing.add(this.pending);
        this.pending = pending;
        int i = this.groupNodeCount;
        IntStack intStack = this.parentStateStack;
        intStack.push(i);
        intStack.push(this.rGroupIndex);
        intStack.push(this.nodeIndex);
        if (z) {
            this.nodeIndex = 0;
        }
        this.groupNodeCount = 0;
        this.rGroupIndex = 0;
    }

    public final void forceFreshInsertTable() {
        SlotTable slotTable = new SlotTable();
        if (this.sourceMarkersEnabled) {
            slotTable.collectSourceInformation();
        }
        if (this.parentContext.getCollectingCallByInformation$runtime_release()) {
            slotTable.calledByMap = new MutableIntObjectMap();
        }
        this.insertTable = slotTable;
        SlotWriter openWriter = slotTable.openWriter();
        openWriter.close(true);
        this.writer = openWriter;
    }

    public final RecomposeScopeImpl getCurrentRecomposeScope$runtime_release() {
        if (this.childrenComposing == 0) {
            Stack stack = this.invalidateStack;
            if (!stack.backing.isEmpty()) {
                return (RecomposeScopeImpl) stack.backing.get(r1.size() - 1);
            }
        }
        return null;
    }

    public final boolean getDefaultsInvalid() {
        RecomposeScopeImpl currentRecomposeScope$runtime_release;
        return (getSkipping() && !this.providersInvalid && ((currentRecomposeScope$runtime_release = getCurrentRecomposeScope$runtime_release()) == null || (currentRecomposeScope$runtime_release.flags & 4) == 0)) ? false : true;
    }

    public final boolean getSkipping() {
        RecomposeScopeImpl currentRecomposeScope$runtime_release;
        return (this.inserting || this.reusing || this.providersInvalid || (currentRecomposeScope$runtime_release = getCurrentRecomposeScope$runtime_release()) == null || (currentRecomposeScope$runtime_release.flags & 8) != 0) ? false : true;
    }

    public final void insertMovableContentGuarded(ArrayList arrayList) {
        ChangeList changeList = this.lateChanges;
        ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
        ChangeList changeList2 = composerChangeListWriter.changeList;
        try {
            composerChangeListWriter.changeList = changeList;
            changeList.operations.push(Operation.ResetSlots.INSTANCE);
            if (arrayList.size() > 0) {
                Pair pair = (Pair) arrayList.get(0);
                MovableContentStateReference movableContentStateReference = (MovableContentStateReference) pair.first;
                movableContentStateReference.getClass();
                throw null;
            }
            ChangeList changeList3 = composerChangeListWriter.changeList;
            changeList3.getClass();
            changeList3.operations.push(Operation.EndMovableContentPlacement.INSTANCE);
            composerChangeListWriter.writersReaderDelta = 0;
        } finally {
            composerChangeListWriter.changeList = changeList2;
        }
    }

    public final Object nextSlot() {
        boolean z = this.inserting;
        NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
        if (!z) {
            Object next = this.reader.next();
            return (!this.reusing || (next instanceof CompositionContextHolder)) ? next : neverEqualPolicy;
        }
        if (!this.nodeExpected) {
            return neverEqualPolicy;
        }
        AnchoredGroupPath.composeImmediateRuntimeError("A call to createNode(), emitNode() or useNode() expected");
        throw null;
    }

    public final int rGroupIndexOf(int i) {
        int access$parentAnchor = AnchoredGroupPath.access$parentAnchor(this.reader.groups, i) + 1;
        int i2 = 0;
        while (access$parentAnchor < i) {
            if (!AnchoredGroupPath.access$hasObjectKey(this.reader.groups, access$parentAnchor)) {
                i2++;
            }
            access$parentAnchor += AnchoredGroupPath.access$groupSize(this.reader.groups, access$parentAnchor);
        }
        return i2;
    }

    public final boolean recompose$runtime_release(ViewModelProvider viewModelProvider) {
        Operations operations = this.changes.operations;
        if (!operations.isEmpty()) {
            AnchoredGroupPath.composeImmediateRuntimeError("Expected applyChanges() to have been called");
            throw null;
        }
        if (((MutableScatterMap) viewModelProvider.impl)._size <= 0 && this.invalidations.isEmpty()) {
            return false;
        }
        doCompose(viewModelProvider, null);
        return operations.isNotEmpty();
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0037, code lost:
    
        if (r3.location < r5) goto L11;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0212  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void recomposeToGroupEnd() {
        Invalidation invalidation;
        boolean z;
        RecomposeScopeImpl recomposeScopeImpl;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z2;
        Object[] objArr;
        Object[] objArr2;
        Stack stack;
        boolean z3;
        int i6;
        boolean z4;
        MutableObjectIntMap mutableObjectIntMap;
        long[] jArr;
        long[] jArr2;
        int findLocation;
        int i7;
        Unit unit;
        boolean z5 = this.isComposing;
        this.isComposing = true;
        SlotReader slotReader = this.reader;
        int i8 = slotReader.parent;
        int i9 = (i8 * 5) + 3;
        int i10 = slotReader.groups[i9] + i8;
        int i11 = this.nodeIndex;
        int i12 = this.compoundKeyHash;
        int i13 = this.groupNodeCount;
        int i14 = this.rGroupIndex;
        ArrayList arrayList = this.invalidations;
        int findLocation2 = AnchoredGroupPath.findLocation(slotReader.currentGroup, arrayList);
        if (findLocation2 < 0) {
            findLocation2 = -(findLocation2 + 1);
        }
        if (findLocation2 < arrayList.size()) {
            invalidation = (Invalidation) arrayList.get(findLocation2);
        }
        invalidation = null;
        int i15 = i8;
        boolean z6 = false;
        while (invalidation != null) {
            int i16 = invalidation.location;
            int findLocation3 = AnchoredGroupPath.findLocation(i16, arrayList);
            if (findLocation3 >= 0) {
            }
            Object obj = invalidation.instances;
            RecomposeScopeImpl recomposeScopeImpl2 = invalidation.scope;
            if (obj == null) {
                recomposeScopeImpl2.getClass();
            } else {
                MutableScatterMap mutableScatterMap = recomposeScopeImpl2.trackedDependencies;
                if (mutableScatterMap != null) {
                    z = z5;
                    if (obj instanceof DerivedSnapshotState) {
                        z2 = RecomposeScopeImpl.checkDerivedStateChanged((DerivedSnapshotState) obj, mutableScatterMap);
                        recomposeScopeImpl = recomposeScopeImpl2;
                        i = i10;
                        i2 = i9;
                        i3 = i11;
                        i4 = i13;
                        i5 = i14;
                    } else {
                        if (obj instanceof MutableScatterSet) {
                            MutableScatterSet mutableScatterSet = (MutableScatterSet) obj;
                            if (mutableScatterSet.isNotEmpty()) {
                                Object[] objArr3 = mutableScatterSet.elements;
                                long[] jArr3 = mutableScatterSet.metadata;
                                i5 = i14;
                                int length = jArr3.length - 2;
                                if (length >= 0) {
                                    i = i10;
                                    i2 = i9;
                                    i4 = i13;
                                    int i17 = 0;
                                    while (true) {
                                        long j = jArr3[i17];
                                        long[] jArr4 = jArr3;
                                        recomposeScopeImpl = recomposeScopeImpl2;
                                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i18 = 8 - ((~(i17 - length)) >>> 31);
                                            int i19 = 0;
                                            while (i19 < i18) {
                                                if ((j & 255) < 128) {
                                                    i3 = i11;
                                                    Object obj2 = objArr3[(i17 << 3) + i19];
                                                    objArr2 = objArr3;
                                                    if (!(obj2 instanceof DerivedSnapshotState)) {
                                                        break;
                                                    } else if (RecomposeScopeImpl.checkDerivedStateChanged((DerivedSnapshotState) obj2, mutableScatterMap)) {
                                                        break;
                                                    }
                                                } else {
                                                    objArr2 = objArr3;
                                                    i3 = i11;
                                                }
                                                j >>= 8;
                                                i19++;
                                                objArr3 = objArr2;
                                                i11 = i3;
                                            }
                                            objArr = objArr3;
                                            i3 = i11;
                                            if (i18 != 8) {
                                                break;
                                            }
                                        } else {
                                            objArr = objArr3;
                                            i3 = i11;
                                        }
                                        if (i17 == length) {
                                            break;
                                        }
                                        i17++;
                                        recomposeScopeImpl2 = recomposeScopeImpl;
                                        jArr3 = jArr4;
                                        objArr3 = objArr;
                                        i11 = i3;
                                    }
                                } else {
                                    recomposeScopeImpl = recomposeScopeImpl2;
                                    i = i10;
                                    i2 = i9;
                                    i3 = i11;
                                    i4 = i13;
                                }
                            } else {
                                recomposeScopeImpl = recomposeScopeImpl2;
                                i = i10;
                                i2 = i9;
                                i3 = i11;
                                i4 = i13;
                                i5 = i14;
                            }
                            z2 = false;
                        }
                        recomposeScopeImpl = recomposeScopeImpl2;
                        i = i10;
                        i2 = i9;
                        i3 = i11;
                        i4 = i13;
                        i5 = i14;
                        z2 = true;
                    }
                    if (z2) {
                        RecomposeScopeImpl recomposeScopeImpl3 = recomposeScopeImpl;
                        Stack stack2 = this.invalidateStack;
                        stack2.backing.add(recomposeScopeImpl3);
                        CompositionImpl compositionImpl = recomposeScopeImpl3.owner;
                        if (compositionImpl == null || (mutableObjectIntMap = recomposeScopeImpl3.trackedInstances) == null) {
                            stack = stack2;
                            z3 = z6;
                            i6 = i15;
                        } else {
                            recomposeScopeImpl3.setRereading(true);
                            try {
                                Object[] objArr4 = mutableObjectIntMap.keys;
                                int[] iArr = mutableObjectIntMap.values;
                                long[] jArr5 = mutableObjectIntMap.metadata;
                                int length2 = jArr5.length - 2;
                                stack = stack2;
                                if (length2 >= 0) {
                                    int i20 = 0;
                                    while (true) {
                                        long j2 = jArr5[i20];
                                        z3 = z6;
                                        i6 = i15;
                                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i21 = 8 - ((~(i20 - length2)) >>> 31);
                                            int i22 = 0;
                                            while (i22 < i21) {
                                                if ((j2 & 255) < 128) {
                                                    int i23 = (i20 << 3) + i22;
                                                    jArr2 = jArr5;
                                                    Object obj3 = objArr4[i23];
                                                    int i24 = iArr[i23];
                                                    compositionImpl.recordReadOf(obj3);
                                                } else {
                                                    jArr2 = jArr5;
                                                }
                                                j2 >>= 8;
                                                i22++;
                                                jArr5 = jArr2;
                                            }
                                            jArr = jArr5;
                                            if (i21 != 8) {
                                                break;
                                            }
                                        } else {
                                            jArr = jArr5;
                                        }
                                        if (i20 == length2) {
                                            break;
                                        }
                                        i20++;
                                        z6 = z3;
                                        i15 = i6;
                                        jArr5 = jArr;
                                    }
                                } else {
                                    z3 = z6;
                                    i6 = i15;
                                }
                                recomposeScopeImpl3.setRereading(false);
                            } catch (Throwable th) {
                                recomposeScopeImpl3.setRereading(false);
                                throw th;
                            }
                        }
                        ArrayList arrayList2 = stack.backing;
                        z4 = true;
                        arrayList2.remove(arrayList2.size() - 1);
                        z6 = z3;
                        i15 = i6;
                    } else {
                        this.reader.reposition(i16);
                        int i25 = this.reader.currentGroup;
                        recordUpsAndDowns(i15, i25, i8);
                        int i26 = (i25 * 5) + 2;
                        int i27 = this.reader.groups[i26];
                        while (i27 != i8 && !AnchoredGroupPath.access$isNode(this.reader.groups, i27)) {
                            i27 = this.reader.groups[(i27 * 5) + 2];
                        }
                        int i28 = AnchoredGroupPath.access$isNode(this.reader.groups, i27) ? 0 : i3;
                        if (i27 != i25) {
                            int updatedNodeCount = (updatedNodeCount(i27) - AnchoredGroupPath.access$nodeCount(this.reader.groups, i25)) + i28;
                            while (i28 < updatedNodeCount && i27 != i16) {
                                i27++;
                                while (i27 < i16) {
                                    int[] iArr2 = this.reader.groups;
                                    int i29 = iArr2[(i27 * 5) + 3] + i27;
                                    if (i16 >= i29) {
                                        i28 += AnchoredGroupPath.access$isNode(iArr2, i27) ? 1 : updatedNodeCount(i27);
                                        i27 = i29;
                                    }
                                }
                                break;
                            }
                        }
                        this.nodeIndex = i28;
                        this.rGroupIndex = rGroupIndexOf(i25);
                        int i30 = this.reader.groups[i26];
                        this.compoundKeyHash = compoundKeyOf(i30, rGroupIndexOf(i30), i8, i12);
                        this.providerCache = null;
                        Function2 function2 = recomposeScopeImpl.block;
                        if (function2 != null) {
                            function2.invoke(this, 1);
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        if (unit == null) {
                            throw new IllegalStateException("Invalid restart scope");
                        }
                        this.providerCache = null;
                        SlotReader slotReader2 = this.reader;
                        int i31 = slotReader2.groups[i2] + i8;
                        int i32 = slotReader2.currentGroup;
                        if (!(i32 >= i8 && i32 <= i31)) {
                            AnchoredGroupPath.composeImmediateRuntimeError("Index " + i8 + " is not a parent of " + i32);
                            throw null;
                        }
                        slotReader2.parent = i8;
                        slotReader2.currentEnd = i31;
                        slotReader2.currentSlot = 0;
                        slotReader2.currentSlotEnd = 0;
                        i15 = i25;
                        z4 = true;
                        z6 = true;
                    }
                    findLocation = AnchoredGroupPath.findLocation(this.reader.currentGroup, arrayList);
                    if (findLocation < 0) {
                        findLocation = -(findLocation + 1);
                    }
                    if (findLocation >= arrayList.size()) {
                        Invalidation invalidation2 = (Invalidation) arrayList.get(findLocation);
                        i7 = i;
                        if (invalidation2.location < i7) {
                            invalidation = invalidation2;
                            i10 = i7;
                            z5 = z;
                            i14 = i5;
                            i13 = i4;
                            i9 = i2;
                            i11 = i3;
                        }
                    } else {
                        i7 = i;
                    }
                    invalidation = null;
                    i10 = i7;
                    z5 = z;
                    i14 = i5;
                    i13 = i4;
                    i9 = i2;
                    i11 = i3;
                }
            }
            z = z5;
            recomposeScopeImpl = recomposeScopeImpl2;
            i = i10;
            i2 = i9;
            i3 = i11;
            i4 = i13;
            i5 = i14;
            z2 = true;
            if (z2) {
            }
            findLocation = AnchoredGroupPath.findLocation(this.reader.currentGroup, arrayList);
            if (findLocation < 0) {
            }
            if (findLocation >= arrayList.size()) {
            }
            invalidation = null;
            i10 = i7;
            z5 = z;
            i14 = i5;
            i13 = i4;
            i9 = i2;
            i11 = i3;
        }
        boolean z7 = z5;
        int i33 = i11;
        int i34 = i13;
        int i35 = i14;
        int i36 = i15;
        if (z6) {
            recordUpsAndDowns(i36, i8, i8);
            this.reader.skipToGroupEnd();
            int updatedNodeCount2 = updatedNodeCount(i8);
            this.nodeIndex = i33 + updatedNodeCount2;
            this.groupNodeCount = i34 + updatedNodeCount2;
            this.rGroupIndex = i35;
        } else {
            skipReaderToGroupEnd();
        }
        this.compoundKeyHash = i12;
        this.isComposing = z7;
    }

    public final void recordDelete() {
        reportFreeMovableContent$reportGroup(this, this.reader.currentGroup, false, 0);
        ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
        composerChangeListWriter.realizeNodeMovementOperations();
        composerChangeListWriter.realizeOperationLocation(false);
        ComposerImpl composerImpl = composerChangeListWriter.composer;
        SlotReader slotReader = composerImpl.reader;
        if (slotReader.groupsSize > 0) {
            int i = slotReader.parent;
            IntStack intStack = composerChangeListWriter.startedGroups;
            int i2 = intStack.tos;
            if ((i2 > 0 ? intStack.slots[i2 - 1] : -2) != i) {
                if (!composerChangeListWriter.startedGroup && composerChangeListWriter.implicitRootStart) {
                    composerChangeListWriter.realizeOperationLocation(false);
                    ChangeList changeList = composerChangeListWriter.changeList;
                    changeList.getClass();
                    changeList.operations.push(Operation.EnsureRootGroupStarted.INSTANCE);
                    composerChangeListWriter.startedGroup = true;
                }
                if (i > 0) {
                    Anchor anchor = slotReader.anchor(i);
                    intStack.push(i);
                    composerChangeListWriter.realizeOperationLocation(false);
                    ChangeList changeList2 = composerChangeListWriter.changeList;
                    changeList2.getClass();
                    Operation.EnsureGroupStarted ensureGroupStarted = Operation.EnsureGroupStarted.INSTANCE;
                    Operations operations = changeList2.operations;
                    operations.pushOp(ensureGroupStarted);
                    Trace.m645setObjectDKhxnng(operations, 0, anchor);
                    int i3 = operations.pushedIntMask;
                    int i4 = ensureGroupStarted.ints;
                    int access$createExpectedArgMask = Operations.access$createExpectedArgMask(operations, i4);
                    int i5 = ensureGroupStarted.objects;
                    if (i3 != access$createExpectedArgMask || operations.pushedObjectMask != Operations.access$createExpectedArgMask(operations, i5)) {
                        StringBuilder sb = new StringBuilder();
                        int i6 = 0;
                        for (int i7 = 0; i7 < i4; i7++) {
                            if (((1 << i7) & operations.pushedIntMask) != 0) {
                                if (i6 > 0) {
                                    sb.append(", ");
                                }
                                sb.append(ensureGroupStarted.mo239intParamNamew8GmfQM(i7));
                                i6++;
                            }
                        }
                        String sb2 = sb.toString();
                        StringBuilder m = Scale$$ExternalSyntheticOutline0.m(sb2, "StringBuilder().apply(builderAction).toString()");
                        int i8 = 0;
                        for (int i9 = 0; i9 < i5; i9++) {
                            if (((1 << i9) & operations.pushedObjectMask) != 0) {
                                if (i6 > 0) {
                                    m.append(", ");
                                }
                                m.append(ensureGroupStarted.mo240objectParamName31yXWZQ(i9));
                                i8++;
                            }
                        }
                        String sb3 = m.toString();
                        Intrinsics.checkNotNullExpressionValue(sb3, "StringBuilder().apply(builderAction).toString()");
                        StringBuilder sb4 = new StringBuilder("Error while pushing ");
                        sb4.append(ensureGroupStarted);
                        sb4.append(". Not all arguments were provided. Missing ");
                        Scale$$ExternalSyntheticOutline0.m(sb4, i6, " int arguments (", sb2, ") and ");
                        Scale$$ExternalSyntheticOutline0.m$1(sb4, i8, " object arguments (", sb3, ").");
                        throw null;
                    }
                    composerChangeListWriter.startedGroup = true;
                }
            }
        }
        ChangeList changeList3 = composerChangeListWriter.changeList;
        changeList3.getClass();
        changeList3.operations.push(Operation.RemoveCurrentGroup.INSTANCE);
        int i10 = composerChangeListWriter.writersReaderDelta;
        SlotReader slotReader2 = composerImpl.reader;
        composerChangeListWriter.writersReaderDelta = slotReader2.groups[(slotReader2.currentGroup * 5) + 3] + i10;
    }

    public final void recordProviderUpdate(PersistentCompositionLocalMap persistentCompositionLocalMap) {
        DrawResult drawResult = this.providerUpdates;
        if (drawResult == null) {
            drawResult = new DrawResult(11);
            this.providerUpdates = drawResult;
        }
        ((SparseArray) drawResult.block).put(this.reader.currentGroup, persistentCompositionLocalMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void recordUpsAndDowns(int i, int i2, int i3) {
        int[] iArr;
        SlotReader slotReader = this.reader;
        if (i != i2) {
            if (i != i3 && i2 != i3) {
                int[] iArr2 = slotReader.groups;
                int i4 = iArr2[(i * 5) + 2];
                if (i4 == i2) {
                    i3 = i2;
                } else {
                    int i5 = iArr2[(i2 * 5) + 2];
                    if (i5 != i) {
                        if (i4 == i5) {
                            i3 = i4;
                        } else {
                            int i6 = i;
                            int i7 = 0;
                            while (true) {
                                iArr = slotReader.groups;
                                if (i6 <= 0 || i6 == i3) {
                                    break;
                                }
                                i6 = AnchoredGroupPath.access$parentAnchor(iArr, i6);
                                i7++;
                            }
                            int i8 = i2;
                            int i9 = 0;
                            while (i8 > 0 && i8 != i3) {
                                i8 = AnchoredGroupPath.access$parentAnchor(iArr, i8);
                                i9++;
                            }
                            int i10 = i7 - i9;
                            int i11 = i;
                            for (int i12 = 0; i12 < i10; i12++) {
                                i11 = iArr2[(i11 * 5) + 2];
                            }
                            int i13 = i9 - i7;
                            int i14 = i2;
                            for (int i15 = 0; i15 < i13; i15++) {
                                i14 = iArr2[(i14 * 5) + 2];
                            }
                            i3 = i11;
                            for (int i16 = i14; i3 != i16; i16 = iArr2[(i16 * 5) + 2]) {
                                i3 = iArr2[(i3 * 5) + 2];
                            }
                        }
                    }
                }
            }
            while (i > 0 && i != i3) {
                if (!AnchoredGroupPath.access$isNode(slotReader.groups, i)) {
                    this.changeListWriter.moveUp();
                }
                i = slotReader.groups[(i * 5) + 2];
            }
            doRecordDownsFor(i2, i3);
        }
        i3 = i;
        while (i > 0) {
            if (!AnchoredGroupPath.access$isNode(slotReader.groups, i)) {
            }
            i = slotReader.groups[(i * 5) + 2];
        }
        doRecordDownsFor(i2, i3);
    }

    public final Object rememberedValue() {
        boolean z = this.inserting;
        NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
        if (!z) {
            Object next = this.reader.next();
            return (!this.reusing || (next instanceof CompositionContextHolder)) ? next instanceof RememberObserverHolder ? ((RememberObserverHolder) next).wrapped : next : neverEqualPolicy;
        }
        if (!this.nodeExpected) {
            return neverEqualPolicy;
        }
        AnchoredGroupPath.composeImmediateRuntimeError("A call to createNode(), emitNode() or useNode() expected");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void skipCurrentGroup() {
        int rotateLeft;
        int hashCode;
        if (this.invalidations.isEmpty()) {
            this.groupNodeCount = this.reader.skipGroup() + this.groupNodeCount;
            return;
        }
        SlotReader slotReader = this.reader;
        int groupKey = slotReader.getGroupKey();
        int i = slotReader.currentGroup;
        int i2 = slotReader.currentEnd;
        int[] iArr = slotReader.groups;
        Object objectKey = i < i2 ? slotReader.objectKey(iArr, i) : null;
        Object groupAux = slotReader.getGroupAux();
        int i3 = this.rGroupIndex;
        NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
        if (objectKey != null) {
            rotateLeft = Integer.rotateLeft((objectKey instanceof Enum ? ((Enum) objectKey).ordinal() : objectKey.hashCode()) ^ Integer.rotateLeft(this.compoundKeyHash, 3), 3);
        } else {
            if (groupAux != null && groupKey == 207 && !groupAux.equals(neverEqualPolicy)) {
                this.compoundKeyHash = Integer.rotateLeft(groupAux.hashCode() ^ Integer.rotateLeft(this.compoundKeyHash, 3), 3) ^ i3;
                startReaderGroup(null, AnchoredGroupPath.access$isNode(iArr, slotReader.currentGroup));
                recomposeToGroupEnd();
                slotReader.endGroup();
                if (objectKey == null) {
                    hashCode = Integer.hashCode(objectKey instanceof Enum ? ((Enum) objectKey).ordinal() : objectKey.hashCode()) ^ Integer.rotateRight(this.compoundKeyHash, 3);
                } else {
                    if (groupAux != null && groupKey == 207 && !groupAux.equals(neverEqualPolicy)) {
                        this.compoundKeyHash = Integer.rotateRight(Integer.hashCode(groupAux.hashCode()) ^ Integer.rotateRight(this.compoundKeyHash ^ i3, 3), 3);
                        return;
                    }
                    hashCode = Integer.rotateRight(this.compoundKeyHash ^ i3, 3) ^ Integer.hashCode(groupKey);
                }
                this.compoundKeyHash = Integer.rotateRight(hashCode, 3);
            }
            rotateLeft = Integer.rotateLeft(Integer.rotateLeft(this.compoundKeyHash, 3) ^ groupKey, 3) ^ i3;
        }
        this.compoundKeyHash = rotateLeft;
        startReaderGroup(null, AnchoredGroupPath.access$isNode(iArr, slotReader.currentGroup));
        recomposeToGroupEnd();
        slotReader.endGroup();
        if (objectKey == null) {
        }
        this.compoundKeyHash = Integer.rotateRight(hashCode, 3);
    }

    public final void skipReaderToGroupEnd() {
        SlotReader slotReader = this.reader;
        int i = slotReader.parent;
        this.groupNodeCount = i >= 0 ? AnchoredGroupPath.access$nodeCount(slotReader.groups, i) : 0;
        this.reader.skipToGroupEnd();
    }

    public final void skipToGroupEnd() {
        if (this.groupNodeCount != 0) {
            AnchoredGroupPath.composeImmediateRuntimeError("No nodes can be emitted before calling skipAndEndGroup");
            throw null;
        }
        RecomposeScopeImpl currentRecomposeScope$runtime_release = getCurrentRecomposeScope$runtime_release();
        if (currentRecomposeScope$runtime_release != null) {
            currentRecomposeScope$runtime_release.flags |= 16;
        }
        if (this.invalidations.isEmpty()) {
            skipReaderToGroupEnd();
        } else {
            recomposeToGroupEnd();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ba  */
    /* renamed from: start-BaiHCIY, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m238startBaiHCIY(Object obj, int i, Object obj2, int i2) {
        int rotateLeft;
        Pending pending;
        Object obj3;
        int i3;
        int i4;
        int i5;
        ComposerImpl composerImpl = this;
        Object obj4 = obj;
        if (composerImpl.nodeExpected) {
            AnchoredGroupPath.composeImmediateRuntimeError("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        int i6 = composerImpl.rGroupIndex;
        NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
        if (obj4 != null) {
            rotateLeft = Integer.rotateLeft((obj4 instanceof Enum ? ((Enum) obj4).ordinal() : obj.hashCode()) ^ Integer.rotateLeft(composerImpl.compoundKeyHash, 3), 3);
        } else {
            if (obj2 != null && i == 207 && !obj2.equals(neverEqualPolicy)) {
                composerImpl.compoundKeyHash = i6 ^ Integer.rotateLeft(obj2.hashCode() ^ Integer.rotateLeft(composerImpl.compoundKeyHash, 3), 3);
                if (obj4 == null) {
                    composerImpl.rGroupIndex++;
                }
                boolean z = i2 == 0;
                if (!composerImpl.inserting) {
                    composerImpl.reader.emptyCount++;
                    SlotWriter slotWriter = composerImpl.writer;
                    int i7 = slotWriter.currentGroup;
                    if (z) {
                        slotWriter.startGroup(i, neverEqualPolicy, neverEqualPolicy, true);
                    } else if (obj2 != null) {
                        if (obj4 == null) {
                            obj4 = neverEqualPolicy;
                        }
                        slotWriter.startGroup(i, obj4, obj2, false);
                    } else {
                        if (obj4 == null) {
                            obj4 = neverEqualPolicy;
                        }
                        slotWriter.startGroup(i, obj4, neverEqualPolicy, false);
                    }
                    Pending pending2 = composerImpl.pending;
                    if (pending2 != null) {
                        int i8 = (-2) - i7;
                        KeyInfo keyInfo = new KeyInfo(-1, i, i8, -1);
                        pending2.groupInfos.set(i8, new GroupInfo(-1, composerImpl.nodeIndex - pending2.startIndex, 0));
                        pending2.usedKeys.add(keyInfo);
                    }
                    composerImpl.enterGroup(z, null);
                    return;
                }
                boolean z2 = i2 == 1 && composerImpl.reusing;
                if (composerImpl.pending == null) {
                    int groupKey = composerImpl.reader.getGroupKey();
                    if (!z2 && groupKey == i) {
                        SlotReader slotReader = composerImpl.reader;
                        int i9 = slotReader.currentGroup;
                        if (Intrinsics.areEqual(obj4, i9 < slotReader.currentEnd ? slotReader.objectKey(slotReader.groups, i9) : null)) {
                            composerImpl.startReaderGroup(obj2, z);
                        }
                    }
                    SlotReader slotReader2 = composerImpl.reader;
                    slotReader2.getClass();
                    ArrayList arrayList = new ArrayList();
                    if (slotReader2.emptyCount <= 0) {
                        int i10 = slotReader2.currentGroup;
                        while (i10 < slotReader2.currentEnd) {
                            int i11 = i10 * 5;
                            int[] iArr = slotReader2.groups;
                            arrayList.add(new KeyInfo(slotReader2.objectKey(iArr, i10), iArr[i11], i10, AnchoredGroupPath.access$isNode(iArr, i10) ? 1 : AnchoredGroupPath.access$nodeCount(iArr, i10)));
                            i10 += iArr[i11 + 3];
                        }
                    }
                    composerImpl.pending = new Pending(composerImpl.nodeIndex, arrayList);
                }
                Pending pending3 = composerImpl.pending;
                if (pending3 != null) {
                    Object joinedKey = obj4 != null ? new JoinedKey(Integer.valueOf(i), obj4) : Integer.valueOf(i);
                    MutableScatterMap mutableScatterMap = ((MutableScatterMultiMap) pending3.keyMap$delegate.getValue()).map;
                    Object obj5 = mutableScatterMap.get(joinedKey);
                    if (obj5 != null) {
                        if (!(obj5 instanceof List) || ((obj5 instanceof KMappedMarker) && !(obj5 instanceof KMutableList))) {
                            mutableScatterMap.remove(joinedKey);
                            obj3 = obj5;
                        } else {
                            List asMutableList = TypeIntrinsics.asMutableList(obj5);
                            obj3 = asMutableList.remove(0);
                            if (asMutableList.isEmpty()) {
                                mutableScatterMap.remove(joinedKey);
                            }
                        }
                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type V of androidx.compose.runtime.MutableScatterMultiMap.pop_impl$lambda$1");
                    } else {
                        obj3 = null;
                    }
                    KeyInfo keyInfo2 = (KeyInfo) obj3;
                    ArrayList arrayList2 = pending3.usedKeys;
                    MutableIntObjectMap mutableIntObjectMap = pending3.groupInfos;
                    int i12 = pending3.startIndex;
                    if (z2 || keyInfo2 == null) {
                        composerImpl.reader.emptyCount++;
                        composerImpl.inserting = true;
                        composerImpl.providerCache = null;
                        if (composerImpl.writer.closed) {
                            SlotWriter openWriter = composerImpl.insertTable.openWriter();
                            composerImpl.writer = openWriter;
                            openWriter.skipToGroupEnd();
                            composerImpl.writerHasAProvider = false;
                            composerImpl.providerCache = null;
                        }
                        composerImpl.writer.beginInsert();
                        SlotWriter slotWriter2 = composerImpl.writer;
                        int i13 = slotWriter2.currentGroup;
                        if (z) {
                            slotWriter2.startGroup(i, neverEqualPolicy, neverEqualPolicy, true);
                        } else if (obj2 != null) {
                            if (obj4 == null) {
                                obj4 = neverEqualPolicy;
                            }
                            slotWriter2.startGroup(i, obj4, obj2, false);
                        } else {
                            if (obj4 == null) {
                                obj4 = neverEqualPolicy;
                            }
                            slotWriter2.startGroup(i, obj4, neverEqualPolicy, false);
                        }
                        composerImpl.insertAnchor = composerImpl.writer.anchor(i13);
                        int i14 = (-2) - i13;
                        KeyInfo keyInfo3 = new KeyInfo(-1, i, i14, -1);
                        mutableIntObjectMap.set(i14, new GroupInfo(-1, composerImpl.nodeIndex - i12, 0));
                        arrayList2.add(keyInfo3);
                        pending = new Pending(z ? 0 : composerImpl.nodeIndex, new ArrayList());
                        composerImpl.enterGroup(z, pending);
                        return;
                    }
                    arrayList2.add(keyInfo2);
                    int i15 = keyInfo2.location;
                    GroupInfo groupInfo = (GroupInfo) mutableIntObjectMap.get(i15);
                    composerImpl.nodeIndex = (groupInfo != null ? groupInfo.nodeIndex : -1) + i12;
                    GroupInfo groupInfo2 = (GroupInfo) mutableIntObjectMap.get(i15);
                    int i16 = groupInfo2 != null ? groupInfo2.slotIndex : -1;
                    int i17 = pending3.groupIndex;
                    int i18 = i16 - i17;
                    char c = 7;
                    int i19 = 8;
                    if (i16 > i17) {
                        Object[] objArr = mutableIntObjectMap.values;
                        long[] jArr = mutableIntObjectMap.metadata;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i20 = 0;
                            while (true) {
                                long j = jArr[i20];
                                i3 = i18;
                                if ((((~j) << c) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i21 = 8 - ((~(i20 - length)) >>> 31);
                                    for (int i22 = 0; i22 < i21; i22++) {
                                        if ((j & 255) < 128) {
                                            GroupInfo groupInfo3 = (GroupInfo) objArr[(i20 << 3) + i22];
                                            int i23 = groupInfo3.slotIndex;
                                            if (i23 == i16) {
                                                groupInfo3.slotIndex = i17;
                                            } else if (i17 <= i23 && i23 < i16) {
                                                groupInfo3.slotIndex = i23 + 1;
                                            }
                                        }
                                        j >>= 8;
                                    }
                                    if (i21 != 8) {
                                        break;
                                    }
                                }
                                if (i20 == length) {
                                    break;
                                }
                                i20++;
                                i18 = i3;
                                c = 7;
                            }
                        } else {
                            i3 = i18;
                        }
                    } else {
                        i3 = i18;
                        if (i17 > i16) {
                            Object[] objArr2 = mutableIntObjectMap.values;
                            long[] jArr2 = mutableIntObjectMap.metadata;
                            int length2 = jArr2.length - 2;
                            if (length2 >= 0) {
                                int i24 = 0;
                                while (true) {
                                    long j2 = jArr2[i24];
                                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i25 = 8 - ((~(i24 - length2)) >>> 31);
                                        int i26 = 0;
                                        while (i26 < i25) {
                                            if ((j2 & 255) < 128) {
                                                GroupInfo groupInfo4 = (GroupInfo) objArr2[(i24 << 3) + i26];
                                                int i27 = groupInfo4.slotIndex;
                                                if (i27 == i16) {
                                                    groupInfo4.slotIndex = i17;
                                                } else if (i16 + 1 <= i27 && i27 < i17) {
                                                    groupInfo4.slotIndex = i27 - 1;
                                                }
                                                i5 = 8;
                                            } else {
                                                i5 = i19;
                                            }
                                            j2 >>= i5;
                                            i26++;
                                            i19 = i5;
                                        }
                                        i4 = i19;
                                        if (i25 != i4) {
                                            break;
                                        }
                                    } else {
                                        i4 = i19;
                                    }
                                    if (i24 == length2) {
                                        break;
                                    }
                                    i24++;
                                    i19 = i4;
                                }
                            }
                        }
                    }
                    ComposerChangeListWriter composerChangeListWriter = composerImpl.changeListWriter;
                    int i28 = composerChangeListWriter.writersReaderDelta;
                    ComposerImpl composerImpl2 = composerChangeListWriter.composer;
                    composerChangeListWriter.writersReaderDelta = (i15 - composerImpl2.reader.currentGroup) + i28;
                    composerImpl.reader.reposition(i15);
                    if (i3 > 0) {
                        composerChangeListWriter.realizeOperationLocation(false);
                        SlotReader slotReader3 = composerImpl2.reader;
                        if (slotReader3.groupsSize > 0) {
                            int i29 = slotReader3.parent;
                            IntStack intStack = composerChangeListWriter.startedGroups;
                            int i30 = intStack.tos;
                            if ((i30 > 0 ? intStack.slots[i30 - 1] : -2) != i29) {
                                if (!composerChangeListWriter.startedGroup && composerChangeListWriter.implicitRootStart) {
                                    composerChangeListWriter.realizeOperationLocation(false);
                                    ChangeList changeList = composerChangeListWriter.changeList;
                                    changeList.getClass();
                                    changeList.operations.push(Operation.EnsureRootGroupStarted.INSTANCE);
                                    composerChangeListWriter.startedGroup = true;
                                }
                                if (i29 > 0) {
                                    Anchor anchor = slotReader3.anchor(i29);
                                    intStack.push(i29);
                                    composerChangeListWriter.realizeOperationLocation(false);
                                    ChangeList changeList2 = composerChangeListWriter.changeList;
                                    changeList2.getClass();
                                    Operation.EnsureGroupStarted ensureGroupStarted = Operation.EnsureGroupStarted.INSTANCE;
                                    Operations operations = changeList2.operations;
                                    operations.pushOp(ensureGroupStarted);
                                    Trace.m645setObjectDKhxnng(operations, 0, anchor);
                                    int i31 = operations.pushedIntMask;
                                    int i32 = ensureGroupStarted.ints;
                                    int access$createExpectedArgMask = Operations.access$createExpectedArgMask(operations, i32);
                                    int i33 = ensureGroupStarted.objects;
                                    if (i31 != access$createExpectedArgMask || operations.pushedObjectMask != Operations.access$createExpectedArgMask(operations, i33)) {
                                        int i34 = 1;
                                        StringBuilder sb = new StringBuilder();
                                        int i35 = 0;
                                        int i36 = 0;
                                        while (i35 < i32) {
                                            if (((i34 << i35) & operations.pushedIntMask) != 0) {
                                                if (i36 > 0) {
                                                    sb.append(", ");
                                                }
                                                sb.append(ensureGroupStarted.mo239intParamNamew8GmfQM(i35));
                                                i36++;
                                            }
                                            i35++;
                                            i34 = 1;
                                        }
                                        String sb2 = sb.toString();
                                        StringBuilder m = Scale$$ExternalSyntheticOutline0.m(sb2, "StringBuilder().apply(builderAction).toString()");
                                        int i37 = 0;
                                        int i38 = 0;
                                        while (i37 < i33) {
                                            int i39 = i33;
                                            if (((1 << i37) & operations.pushedObjectMask) != 0) {
                                                if (i36 > 0) {
                                                    m.append(", ");
                                                }
                                                m.append(ensureGroupStarted.mo240objectParamName31yXWZQ(i37));
                                                i38++;
                                            }
                                            i37++;
                                            i33 = i39;
                                        }
                                        String sb3 = m.toString();
                                        Intrinsics.checkNotNullExpressionValue(sb3, "StringBuilder().apply(builderAction).toString()");
                                        StringBuilder sb4 = new StringBuilder("Error while pushing ");
                                        sb4.append(ensureGroupStarted);
                                        sb4.append(". Not all arguments were provided. Missing ");
                                        Scale$$ExternalSyntheticOutline0.m(sb4, i36, " int arguments (", sb2, ") and ");
                                        Scale$$ExternalSyntheticOutline0.m$1(sb4, i38, " object arguments (", sb3, ").");
                                        throw null;
                                    }
                                    composerChangeListWriter.startedGroup = true;
                                }
                            }
                        }
                        ChangeList changeList3 = composerChangeListWriter.changeList;
                        changeList3.getClass();
                        Operation.MoveCurrentGroup moveCurrentGroup = Operation.MoveCurrentGroup.INSTANCE;
                        Operations operations2 = changeList3.operations;
                        operations2.pushOp(moveCurrentGroup);
                        Trace.m644setIntA6tL2VI(operations2, 0, i3);
                        int i40 = operations2.pushedIntMask;
                        int i41 = moveCurrentGroup.ints;
                        int access$createExpectedArgMask2 = Operations.access$createExpectedArgMask(operations2, i41);
                        int i42 = moveCurrentGroup.objects;
                        if (i40 != access$createExpectedArgMask2 || operations2.pushedObjectMask != Operations.access$createExpectedArgMask(operations2, i42)) {
                            StringBuilder sb5 = new StringBuilder();
                            int i43 = 0;
                            for (int i44 = 0; i44 < i41; i44++) {
                                if (((1 << i44) & operations2.pushedIntMask) != 0) {
                                    if (i43 > 0) {
                                        sb5.append(", ");
                                    }
                                    sb5.append(moveCurrentGroup.mo239intParamNamew8GmfQM(i44));
                                    i43++;
                                }
                            }
                            String sb6 = sb5.toString();
                            StringBuilder m2 = Scale$$ExternalSyntheticOutline0.m(sb6, "StringBuilder().apply(builderAction).toString()");
                            int i45 = 0;
                            int i46 = 0;
                            while (i45 < i42) {
                                int i47 = i42;
                                if (((1 << i45) & operations2.pushedObjectMask) != 0) {
                                    if (i43 > 0) {
                                        m2.append(", ");
                                    }
                                    m2.append(moveCurrentGroup.mo240objectParamName31yXWZQ(i45));
                                    i46++;
                                }
                                i45++;
                                i42 = i47;
                            }
                            String sb7 = m2.toString();
                            Intrinsics.checkNotNullExpressionValue(sb7, "StringBuilder().apply(builderAction).toString()");
                            StringBuilder sb8 = new StringBuilder("Error while pushing ");
                            sb8.append(moveCurrentGroup);
                            sb8.append(". Not all arguments were provided. Missing ");
                            Scale$$ExternalSyntheticOutline0.m(sb8, i43, " int arguments (", sb6, ") and ");
                            Scale$$ExternalSyntheticOutline0.m$1(sb8, i46, " object arguments (", sb7, ").");
                            throw null;
                        }
                    }
                    composerImpl = this;
                    composerImpl.startReaderGroup(obj2, z);
                }
                pending = null;
                composerImpl.enterGroup(z, pending);
                return;
            }
            rotateLeft = i6 ^ Integer.rotateLeft(Integer.rotateLeft(composerImpl.compoundKeyHash, 3) ^ i, 3);
        }
        composerImpl.compoundKeyHash = rotateLeft;
        if (obj4 == null) {
        }
        if (i2 == 0) {
        }
        if (!composerImpl.inserting) {
        }
    }

    public final void startDefaults() {
        m238startBaiHCIY(null, -127, null, 0);
    }

    public final void startGroup(int i, OpaqueKey opaqueKey) {
        m238startBaiHCIY(opaqueKey, i, null, 0);
    }

    public final void startMovableGroup(int i, Object obj) {
        m238startBaiHCIY(obj, i, null, 0);
    }

    public final void startReaderGroup(Object obj, boolean z) {
        if (z) {
            SlotReader slotReader = this.reader;
            if (slotReader.emptyCount <= 0) {
                if (AnchoredGroupPath.access$isNode(slotReader.groups, slotReader.currentGroup)) {
                    slotReader.startGroup();
                    return;
                } else {
                    AnchoredGroupPath.throwIllegalArgumentException("Expected a node group");
                    throw null;
                }
            }
            return;
        }
        if (obj != null && this.reader.getGroupAux() != obj) {
            ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
            composerChangeListWriter.getClass();
            composerChangeListWriter.realizeOperationLocation(false);
            ChangeList changeList = composerChangeListWriter.changeList;
            changeList.getClass();
            Operation.UpdateAuxData updateAuxData = Operation.UpdateAuxData.INSTANCE;
            Operations operations = changeList.operations;
            operations.pushOp(updateAuxData);
            Trace.m645setObjectDKhxnng(operations, 0, obj);
            int i = operations.pushedIntMask;
            int i2 = updateAuxData.ints;
            int access$createExpectedArgMask = Operations.access$createExpectedArgMask(operations, i2);
            int i3 = updateAuxData.objects;
            if (i != access$createExpectedArgMask || operations.pushedObjectMask != Operations.access$createExpectedArgMask(operations, i3)) {
                StringBuilder sb = new StringBuilder();
                int i4 = 0;
                for (int i5 = 0; i5 < i2; i5++) {
                    if (((1 << i5) & operations.pushedIntMask) != 0) {
                        if (i4 > 0) {
                            sb.append(", ");
                        }
                        sb.append(updateAuxData.mo239intParamNamew8GmfQM(i5));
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
                        m.append(updateAuxData.mo240objectParamName31yXWZQ(i7));
                        i6++;
                    }
                }
                String sb3 = m.toString();
                Intrinsics.checkNotNullExpressionValue(sb3, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb4 = new StringBuilder("Error while pushing ");
                sb4.append(updateAuxData);
                sb4.append(". Not all arguments were provided. Missing ");
                Scale$$ExternalSyntheticOutline0.m(sb4, i4, " int arguments (", sb2, ") and ");
                Scale$$ExternalSyntheticOutline0.m$1(sb4, i6, " object arguments (", sb3, ").");
                throw null;
            }
        }
        this.reader.startGroup();
    }

    public final void startReplaceGroup(int i) {
        int i2;
        int i3;
        if (this.pending != null) {
            m238startBaiHCIY(null, i, null, 0);
            return;
        }
        if (this.nodeExpected) {
            AnchoredGroupPath.composeImmediateRuntimeError("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        this.compoundKeyHash = this.rGroupIndex ^ Integer.rotateLeft(Integer.rotateLeft(this.compoundKeyHash, 3) ^ i, 3);
        this.rGroupIndex++;
        SlotReader slotReader = this.reader;
        boolean z = this.inserting;
        NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
        if (z) {
            slotReader.emptyCount++;
            this.writer.startGroup(i, neverEqualPolicy, neverEqualPolicy, false);
            enterGroup(false, null);
            return;
        }
        if (slotReader.getGroupKey() == i && ((i3 = slotReader.currentGroup) >= slotReader.currentEnd || !AnchoredGroupPath.access$hasObjectKey(slotReader.groups, i3))) {
            slotReader.startGroup();
            enterGroup(false, null);
            return;
        }
        if (slotReader.emptyCount <= 0 && (i2 = slotReader.currentGroup) != slotReader.currentEnd) {
            int i4 = this.nodeIndex;
            recordDelete();
            this.changeListWriter.removeNode(i4, slotReader.skipGroup());
            AnchoredGroupPath.access$removeRange(this.invalidations, i2, slotReader.currentGroup);
        }
        slotReader.emptyCount++;
        this.inserting = true;
        this.providerCache = null;
        if (this.writer.closed) {
            SlotWriter openWriter = this.insertTable.openWriter();
            this.writer = openWriter;
            openWriter.skipToGroupEnd();
            this.writerHasAProvider = false;
            this.providerCache = null;
        }
        SlotWriter slotWriter = this.writer;
        slotWriter.beginInsert();
        int i5 = slotWriter.currentGroup;
        slotWriter.startGroup(i, neverEqualPolicy, neverEqualPolicy, false);
        this.insertAnchor = slotWriter.anchor(i5);
        enterGroup(false, null);
    }

    public final void startReplaceableGroup(int i) {
        m238startBaiHCIY(null, i, null, 0);
    }

    public final ComposerImpl startRestartGroup(int i) {
        RecomposeScopeImpl recomposeScopeImpl;
        startReplaceGroup(i);
        boolean z = this.inserting;
        CompositionImpl compositionImpl = this.composition;
        Stack stack = this.invalidateStack;
        if (z) {
            RecomposeScopeImpl recomposeScopeImpl2 = new RecomposeScopeImpl(compositionImpl);
            stack.backing.add(recomposeScopeImpl2);
            updateValue(recomposeScopeImpl2);
            recomposeScopeImpl2.currentToken = this.compositionToken;
            recomposeScopeImpl2.flags &= -17;
        } else {
            ArrayList arrayList = this.invalidations;
            int findLocation = AnchoredGroupPath.findLocation(this.reader.parent, arrayList);
            Invalidation invalidation = findLocation >= 0 ? (Invalidation) arrayList.remove(findLocation) : null;
            Object next = this.reader.next();
            if (Intrinsics.areEqual(next, Composer$Companion.Empty)) {
                recomposeScopeImpl = new RecomposeScopeImpl(compositionImpl);
                updateValue(recomposeScopeImpl);
            } else {
                Intrinsics.checkNotNull(next, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
                recomposeScopeImpl = (RecomposeScopeImpl) next;
            }
            if (invalidation == null) {
                int i2 = recomposeScopeImpl.flags;
                boolean z2 = (i2 & 64) != 0;
                if (z2) {
                    recomposeScopeImpl.flags = i2 & (-65);
                }
                if (!z2) {
                    recomposeScopeImpl.flags &= -9;
                    stack.backing.add(recomposeScopeImpl);
                    recomposeScopeImpl.currentToken = this.compositionToken;
                    recomposeScopeImpl.flags &= -17;
                }
            }
            recomposeScopeImpl.flags |= 8;
            stack.backing.add(recomposeScopeImpl);
            recomposeScopeImpl.currentToken = this.compositionToken;
            recomposeScopeImpl.flags &= -17;
        }
        return this;
    }

    public final void startReusableGroup(Object obj) {
        if (!this.inserting && this.reader.getGroupKey() == 207 && !Intrinsics.areEqual(this.reader.getGroupAux(), obj) && this.reusingGroup < 0) {
            this.reusingGroup = this.reader.currentGroup;
            this.reusing = true;
        }
        m238startBaiHCIY(null, 207, obj, 0);
    }

    public final void startReusableNode() {
        m238startBaiHCIY(null, 125, null, 2);
        this.nodeExpected = true;
    }

    public final void startRoot() {
        this.rGroupIndex = 0;
        SlotTable slotTable = this.slotTable;
        this.reader = slotTable.openReader();
        m238startBaiHCIY(null, 100, null, 0);
        CompositionContext compositionContext = this.parentContext;
        compositionContext.startComposing$runtime_release();
        this.parentProvider = compositionContext.getCompositionLocalScope$runtime_release();
        this.providersInvalidStack.push(this.providersInvalid ? 1 : 0);
        this.providersInvalid = changed(this.parentProvider);
        this.providerCache = null;
        if (!this.forceRecomposeScopes) {
            this.forceRecomposeScopes = compositionContext.getCollectingParameterInformation$runtime_release();
        }
        if (!this.sourceMarkersEnabled) {
            this.sourceMarkersEnabled = compositionContext.getCollectingSourceInformation$runtime_release();
        }
        Set set = (Set) AnchoredGroupPath.read(this.parentProvider, InspectionTablesKt.LocalInspectionTables);
        if (set != null) {
            set.add(slotTable);
            compositionContext.recordInspectionTable$runtime_release(set);
        }
        m238startBaiHCIY(null, compositionContext.getCompoundHashKey$runtime_release(), null, 0);
    }

    public final boolean tryImminentInvalidation$runtime_release(RecomposeScopeImpl recomposeScopeImpl, Object obj) {
        Anchor anchor = recomposeScopeImpl.anchor;
        if (anchor == null) {
            return false;
        }
        int anchorIndex = this.reader.table.anchorIndex(anchor);
        if (!this.isComposing || anchorIndex < this.reader.currentGroup) {
            return false;
        }
        ArrayList arrayList = this.invalidations;
        int findLocation = AnchoredGroupPath.findLocation(anchorIndex, arrayList);
        if (findLocation < 0) {
            int i = -(findLocation + 1);
            if (!(obj instanceof DerivedSnapshotState)) {
                obj = null;
            }
            arrayList.add(i, new Invalidation(recomposeScopeImpl, anchorIndex, obj));
        } else {
            Invalidation invalidation = (Invalidation) arrayList.get(findLocation);
            if (obj instanceof DerivedSnapshotState) {
                Object obj2 = invalidation.instances;
                if (obj2 == null) {
                    invalidation.instances = obj;
                } else if (obj2 instanceof MutableScatterSet) {
                    ((MutableScatterSet) obj2).add(obj);
                } else {
                    int i2 = ScatterSetKt.$r8$clinit;
                    MutableScatterSet mutableScatterSet = new MutableScatterSet(2);
                    mutableScatterSet.elements[mutableScatterSet.findAbsoluteInsertIndex(obj2)] = obj2;
                    mutableScatterSet.elements[mutableScatterSet.findAbsoluteInsertIndex(obj)] = obj;
                    invalidation.instances = mutableScatterSet;
                }
            } else {
                invalidation.instances = null;
            }
        }
        return true;
    }

    public final void updateNodeCount(int i, int i2) {
        if (updatedNodeCount(i) != i2) {
            if (i < 0) {
                MutableIntIntMap mutableIntIntMap = this.nodeCountVirtualOverrides;
                if (mutableIntIntMap == null) {
                    mutableIntIntMap = new MutableIntIntMap();
                    this.nodeCountVirtualOverrides = mutableIntIntMap;
                }
                mutableIntIntMap.set(i, i2);
                return;
            }
            int[] iArr = this.nodeCountOverrides;
            if (iArr == null) {
                int i3 = this.reader.groupsSize;
                int[] iArr2 = new int[i3];
                Arrays.fill(iArr2, 0, i3, -1);
                this.nodeCountOverrides = iArr2;
                iArr = iArr2;
            }
            iArr[i] = i2;
        }
    }

    public final void updateNodeCountOverrides(int i, int i2) {
        int updatedNodeCount = updatedNodeCount(i);
        if (updatedNodeCount != i2) {
            int i3 = i2 - updatedNodeCount;
            Stack stack = this.pendingStack;
            int size = stack.backing.size() - 1;
            while (i != -1) {
                int updatedNodeCount2 = updatedNodeCount(i) + i3;
                updateNodeCount(i, updatedNodeCount2);
                int i4 = size;
                while (true) {
                    if (-1 < i4) {
                        Pending pending = (Pending) stack.backing.get(i4);
                        if (pending != null && pending.updateNodeCount(i, updatedNodeCount2)) {
                            size = i4 - 1;
                            break;
                        }
                        i4--;
                    } else {
                        break;
                    }
                }
                if (i < 0) {
                    i = this.reader.parent;
                } else if (AnchoredGroupPath.access$isNode(this.reader.groups, i)) {
                    return;
                } else {
                    i = AnchoredGroupPath.access$parentAnchor(this.reader.groups, i);
                }
            }
        }
    }

    public final PersistentCompositionLocalHashMap updateProviderMapGroup(PersistentCompositionLocalMap persistentCompositionLocalMap, PersistentCompositionLocalHashMap persistentCompositionLocalHashMap) {
        PersistentCompositionLocalHashMap persistentCompositionLocalHashMap2 = (PersistentCompositionLocalHashMap) persistentCompositionLocalMap;
        persistentCompositionLocalHashMap2.getClass();
        PersistentCompositionLocalHashMap.Builder builder = new PersistentCompositionLocalHashMap.Builder(persistentCompositionLocalHashMap2);
        builder.map = persistentCompositionLocalHashMap2;
        builder.putAll(persistentCompositionLocalHashMap);
        PersistentCompositionLocalHashMap build = builder.build();
        startGroup(204, AnchoredGroupPath.providerMaps);
        nextSlot();
        updateValue(build);
        nextSlot();
        updateValue(persistentCompositionLocalHashMap);
        end(false);
        return build;
    }

    public final void updateRememberedValue(Object obj) {
        int i;
        SlotReader slotReader;
        int i2;
        SlotWriter slotWriter;
        if (obj instanceof RememberObserver) {
            Anchor anchor = null;
            if (this.inserting) {
                ChangeList changeList = this.changeListWriter.changeList;
                changeList.getClass();
                Operation.Remember remember = Operation.Remember.INSTANCE;
                Operations operations = changeList.operations;
                operations.pushOp(remember);
                Trace.m645setObjectDKhxnng(operations, 0, (RememberObserver) obj);
                int i3 = operations.pushedIntMask;
                int i4 = remember.ints;
                int access$createExpectedArgMask = Operations.access$createExpectedArgMask(operations, i4);
                int i5 = remember.objects;
                if (i3 != access$createExpectedArgMask || operations.pushedObjectMask != Operations.access$createExpectedArgMask(operations, i5)) {
                    StringBuilder sb = new StringBuilder();
                    int i6 = 0;
                    for (int i7 = 0; i7 < i4; i7++) {
                        if (((1 << i7) & operations.pushedIntMask) != 0) {
                            if (i6 > 0) {
                                sb.append(", ");
                            }
                            sb.append(remember.mo239intParamNamew8GmfQM(i7));
                            i6++;
                        }
                    }
                    String sb2 = sb.toString();
                    StringBuilder m = Scale$$ExternalSyntheticOutline0.m(sb2, "StringBuilder().apply(builderAction).toString()");
                    int i8 = 0;
                    for (int i9 = 0; i9 < i5; i9++) {
                        if (((1 << i9) & operations.pushedObjectMask) != 0) {
                            if (i6 > 0) {
                                m.append(", ");
                            }
                            m.append(remember.mo240objectParamName31yXWZQ(i9));
                            i8++;
                        }
                    }
                    String sb3 = m.toString();
                    Intrinsics.checkNotNullExpressionValue(sb3, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb4 = new StringBuilder("Error while pushing ");
                    sb4.append(remember);
                    sb4.append(". Not all arguments were provided. Missing ");
                    Scale$$ExternalSyntheticOutline0.m(sb4, i6, " int arguments (", sb2, ") and ");
                    Scale$$ExternalSyntheticOutline0.m$1(sb4, i8, " object arguments (", sb3, ").");
                    throw null;
                }
            }
            this.abandonSet.add(obj);
            RememberObserver rememberObserver = (RememberObserver) obj;
            if (this.inserting) {
                SlotWriter slotWriter2 = this.writer;
                int i10 = slotWriter2.currentGroup;
                if (i10 > slotWriter2.parent + 1) {
                    int i11 = i10 - 1;
                    int parent = slotWriter2.parent(slotWriter2.groups, i11);
                    while (true) {
                        i2 = i11;
                        i11 = parent;
                        slotWriter = this.writer;
                        if (i11 == slotWriter.parent || i11 < 0) {
                            break;
                        } else {
                            parent = slotWriter.parent(slotWriter.groups, i11);
                        }
                    }
                    anchor = slotWriter.anchor(i2);
                }
            } else {
                SlotReader slotReader2 = this.reader;
                int i12 = slotReader2.currentGroup;
                if (i12 > slotReader2.parent + 1) {
                    int i13 = i12 - 1;
                    int i14 = slotReader2.groups[(i13 * 5) + 2];
                    while (true) {
                        i = i13;
                        i13 = i14;
                        slotReader = this.reader;
                        if (i13 == slotReader.parent || i13 < 0) {
                            break;
                        } else {
                            i14 = slotReader.groups[(i13 * 5) + 2];
                        }
                    }
                    anchor = slotReader.anchor(i);
                }
            }
            RememberObserverHolder rememberObserverHolder = new RememberObserverHolder();
            rememberObserverHolder.wrapped = rememberObserver;
            rememberObserverHolder.after = anchor;
            obj = rememberObserverHolder;
        }
        updateValue(obj);
    }

    public final void updateValue(Object obj) {
        int i;
        int i2;
        if (this.inserting) {
            SlotWriter slotWriter = this.writer;
            if (slotWriter.insertCount <= 0 || slotWriter.currentSlot == slotWriter.slotsGapStart) {
                slotWriter.rawUpdate(obj);
                return;
            }
            MutableIntObjectMap mutableIntObjectMap = slotWriter.deferredSlotWrites;
            if (mutableIntObjectMap == null) {
                mutableIntObjectMap = new MutableIntObjectMap();
            }
            slotWriter.deferredSlotWrites = mutableIntObjectMap;
            int i3 = slotWriter.parent;
            Object obj2 = mutableIntObjectMap.get(i3);
            if (obj2 == null) {
                obj2 = new MutableObjectList();
                mutableIntObjectMap.set(i3, obj2);
            }
            ((MutableObjectList) obj2).add(obj);
            return;
        }
        SlotReader slotReader = this.reader;
        boolean z = slotReader.hadNext;
        int i4 = 1;
        ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
        int i5 = 0;
        if (!z) {
            Anchor anchor = slotReader.anchor(slotReader.parent);
            ChangeList changeList = composerChangeListWriter.changeList;
            changeList.getClass();
            Operation.AppendValue appendValue = Operation.AppendValue.INSTANCE;
            Operations operations = changeList.operations;
            operations.pushOp(appendValue);
            Trace.m645setObjectDKhxnng(operations, 0, anchor);
            Trace.m645setObjectDKhxnng(operations, 1, obj);
            int i6 = operations.pushedIntMask;
            int i7 = appendValue.ints;
            int access$createExpectedArgMask = Operations.access$createExpectedArgMask(operations, i7);
            int i8 = appendValue.objects;
            if (i6 == access$createExpectedArgMask && operations.pushedObjectMask == Operations.access$createExpectedArgMask(operations, i8)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int i9 = 0;
            while (i9 < i7) {
                if (((i4 << i9) & operations.pushedIntMask) != 0) {
                    if (i5 > 0) {
                        sb.append(", ");
                    }
                    sb.append(appendValue.mo239intParamNamew8GmfQM(i9));
                    i5++;
                }
                i9++;
                i4 = 1;
            }
            String sb2 = sb.toString();
            StringBuilder m = Scale$$ExternalSyntheticOutline0.m(sb2, "StringBuilder().apply(builderAction).toString()");
            int i10 = 0;
            int i11 = 0;
            while (i10 < i8) {
                int i12 = i8;
                if (((1 << i10) & operations.pushedObjectMask) != 0) {
                    if (i5 > 0) {
                        m.append(", ");
                    }
                    m.append(appendValue.mo240objectParamName31yXWZQ(i10));
                    i11++;
                }
                i10++;
                i8 = i12;
            }
            String sb3 = m.toString();
            Intrinsics.checkNotNullExpressionValue(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(appendValue);
            sb4.append(". Not all arguments were provided. Missing ");
            Scale$$ExternalSyntheticOutline0.m(sb4, i5, " int arguments (", sb2, ") and ");
            Scale$$ExternalSyntheticOutline0.m$1(sb4, i11, " object arguments (", sb3, ").");
            throw null;
        }
        int access$slotAnchor = (slotReader.currentSlot - AnchoredGroupPath.access$slotAnchor(slotReader.groups, slotReader.parent)) - 1;
        if (composerChangeListWriter.composer.reader.parent - composerChangeListWriter.writersReaderDelta >= 0) {
            composerChangeListWriter.realizeOperationLocation(true);
            ChangeList changeList2 = composerChangeListWriter.changeList;
            Operation.UpdateValue updateValue = Operation.UpdateValue.INSTANCE;
            Operations operations2 = changeList2.operations;
            operations2.pushOp(updateValue);
            Trace.m645setObjectDKhxnng(operations2, 0, obj);
            Trace.m644setIntA6tL2VI(operations2, 0, access$slotAnchor);
            if (operations2.pushedIntMask == Operations.access$createExpectedArgMask(operations2, 1) && operations2.pushedObjectMask == Operations.access$createExpectedArgMask(operations2, 1)) {
                return;
            }
            StringBuilder sb5 = new StringBuilder();
            if ((operations2.pushedIntMask & 1) != 0) {
                sb5.append(updateValue.mo239intParamNamew8GmfQM(0));
                i = 1;
            } else {
                i = 0;
            }
            String sb6 = sb5.toString();
            StringBuilder m2 = Scale$$ExternalSyntheticOutline0.m(sb6, "StringBuilder().apply(builderAction).toString()");
            if ((operations2.pushedObjectMask & 1) != 0) {
                if (i > 0) {
                    m2.append(", ");
                }
                m2.append(updateValue.mo240objectParamName31yXWZQ(0));
            } else {
                i4 = 0;
            }
            String sb7 = m2.toString();
            Intrinsics.checkNotNullExpressionValue(sb7, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb8 = new StringBuilder("Error while pushing ");
            sb8.append(updateValue);
            sb8.append(". Not all arguments were provided. Missing ");
            Scale$$ExternalSyntheticOutline0.m(sb8, i, " int arguments (", sb6, ") and ");
            Scale$$ExternalSyntheticOutline0.m$1(sb8, i4, " object arguments (", sb7, ").");
            throw null;
        }
        SlotReader slotReader2 = this.reader;
        Anchor anchor2 = slotReader2.anchor(slotReader2.parent);
        ChangeList changeList3 = composerChangeListWriter.changeList;
        Operation.UpdateValue updateValue2 = Operation.UpdateValue.INSTANCE$3;
        Operations operations3 = changeList3.operations;
        operations3.pushOp(updateValue2);
        Trace.m645setObjectDKhxnng(operations3, 0, obj);
        Trace.m645setObjectDKhxnng(operations3, 1, anchor2);
        Trace.m644setIntA6tL2VI(operations3, 0, access$slotAnchor);
        if (operations3.pushedIntMask == Operations.access$createExpectedArgMask(operations3, 1) && operations3.pushedObjectMask == Operations.access$createExpectedArgMask(operations3, 2)) {
            return;
        }
        StringBuilder sb9 = new StringBuilder();
        if ((operations3.pushedIntMask & 1) != 0) {
            sb9.append(updateValue2.mo239intParamNamew8GmfQM(0));
            i2 = 1;
        } else {
            i2 = 0;
        }
        String sb10 = sb9.toString();
        StringBuilder m3 = Scale$$ExternalSyntheticOutline0.m(sb10, "StringBuilder().apply(builderAction).toString()");
        int i13 = 0;
        for (int i14 = 2; i5 < i14; i14 = 2) {
            if (((1 << i5) & operations3.pushedObjectMask) != 0) {
                if (i2 > 0) {
                    m3.append(", ");
                }
                m3.append(updateValue2.mo240objectParamName31yXWZQ(i5));
                i13++;
            }
            i5++;
        }
        String sb11 = m3.toString();
        Intrinsics.checkNotNullExpressionValue(sb11, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb12 = new StringBuilder("Error while pushing ");
        sb12.append(updateValue2);
        sb12.append(". Not all arguments were provided. Missing ");
        Scale$$ExternalSyntheticOutline0.m(sb12, i2, " int arguments (", sb10, ") and ");
        Scale$$ExternalSyntheticOutline0.m$1(sb12, i13, " object arguments (", sb11, ").");
        throw null;
    }

    public final int updatedNodeCount(int i) {
        int i2;
        if (i >= 0) {
            int[] iArr = this.nodeCountOverrides;
            return (iArr == null || (i2 = iArr[i]) < 0) ? AnchoredGroupPath.access$nodeCount(this.reader.groups, i) : i2;
        }
        MutableIntIntMap mutableIntIntMap = this.nodeCountVirtualOverrides;
        if (mutableIntIntMap == null || mutableIntIntMap.findKeyIndex(i) < 0) {
            return 0;
        }
        return mutableIntIntMap.get(i);
    }

    public final void useNode() {
        if (!this.nodeExpected) {
            AnchoredGroupPath.composeImmediateRuntimeError("A call to createNode(), emitNode() or useNode() expected was not expected");
            throw null;
        }
        this.nodeExpected = false;
        if (this.inserting) {
            AnchoredGroupPath.composeImmediateRuntimeError("useNode() called while inserting");
            throw null;
        }
        SlotReader slotReader = this.reader;
        Object node = slotReader.node(slotReader.parent);
        ComposerChangeListWriter composerChangeListWriter = this.changeListWriter;
        composerChangeListWriter.realizeNodeMovementOperations();
        composerChangeListWriter.pendingDownNodes.backing.add(node);
        if (this.reusing && (node instanceof ComposeNodeLifecycleCallback)) {
            composerChangeListWriter.pushPendingUpsAndDowns();
            ChangeList changeList = composerChangeListWriter.changeList;
            changeList.getClass();
            if (node instanceof ComposeNodeLifecycleCallback) {
                changeList.operations.push(Operation.UseCurrentNode.INSTANCE);
            }
        }
    }

    public final boolean changed(boolean z) {
        Object nextSlot = nextSlot();
        if ((nextSlot instanceof Boolean) && z == ((Boolean) nextSlot).booleanValue()) {
            return false;
        }
        updateValue(Boolean.valueOf(z));
        return true;
    }

    public final boolean changed(float f) {
        Object nextSlot = nextSlot();
        if ((nextSlot instanceof Float) && f == ((Number) nextSlot).floatValue()) {
            return false;
        }
        updateValue(Float.valueOf(f));
        return true;
    }

    public final boolean changed(long j) {
        Object nextSlot = nextSlot();
        if ((nextSlot instanceof Long) && j == ((Number) nextSlot).longValue()) {
            return false;
        }
        updateValue(Long.valueOf(j));
        return true;
    }

    public final boolean changed(double d) {
        Object nextSlot = nextSlot();
        if ((nextSlot instanceof Double) && d == ((Number) nextSlot).doubleValue()) {
            return false;
        }
        updateValue(Double.valueOf(d));
        return true;
    }

    public final boolean changed(int i) {
        Object nextSlot = nextSlot();
        if ((nextSlot instanceof Integer) && i == ((Number) nextSlot).intValue()) {
            return false;
        }
        updateValue(Integer.valueOf(i));
        return true;
    }
}
