package androidx.compose.ui.input.pointer;

import androidx.collection.ArraySetKt;
import androidx.collection.LongSparseArray;
import androidx.collection.MutableObjectList;
import androidx.collection.internal.RuntimeHelpersKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.PointerInputModifierNode;
import androidx.compose.ui.node.Snake;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.common.util.LongArray;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Node extends DrawResult {
    public NodeCoordinator coordinates;
    public boolean hasExited;
    public boolean isIn;
    public final Modifier.Node modifierNode;
    public PointerEvent pointerEvent;
    public final LongArray pointerIds;
    public final LongSparseArray relevantChanges;
    public boolean wasIn;

    public Node(Modifier.Node node) {
        super(14);
        this.modifierNode = node;
        LongArray longArray = new LongArray();
        longArray.values = new long[2];
        this.pointerIds = longArray;
        this.relevantChanges = new LongSparseArray(2);
        this.isIn = true;
        this.hasExited = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v50, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v51 */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    @Override // androidx.compose.ui.draw.DrawResult
    public final boolean buildCache(LongSparseArray longSparseArray, LayoutCoordinates layoutCoordinates, LoaderManagerImpl loaderManagerImpl, boolean z) {
        LongSparseArray longSparseArray2;
        LongArray longArray;
        Object obj;
        boolean z2;
        boolean z3;
        boolean z4;
        PointerEvent pointerEvent;
        boolean z5;
        int i;
        int i2;
        int i3;
        long j;
        List list;
        boolean buildCache = super.buildCache(longSparseArray, layoutCoordinates, loaderManagerImpl, z);
        DelegatingNode delegatingNode = this.modifierNode;
        if (!delegatingNode.isAttached) {
            return true;
        }
        ?? r8 = 0;
        while (delegatingNode != 0) {
            if (delegatingNode instanceof PointerInputModifierNode) {
                this.coordinates = Snake.m483requireCoordinator64DMado((PointerInputModifierNode) delegatingNode, 16);
            } else if ((delegatingNode.kindSet & 16) != 0 && (delegatingNode instanceof DelegatingNode)) {
                Modifier.Node node = delegatingNode.delegate;
                int i4 = 0;
                delegatingNode = delegatingNode;
                r8 = r8;
                while (node != null) {
                    if ((node.kindSet & 16) != 0) {
                        i4++;
                        r8 = r8;
                        if (i4 == 1) {
                            delegatingNode = node;
                        } else {
                            if (r8 == 0) {
                                r8 = new MutableVector(new Modifier.Node[16]);
                            }
                            if (delegatingNode != 0) {
                                r8.add(delegatingNode);
                                delegatingNode = 0;
                            }
                            r8.add(node);
                        }
                    }
                    node = node.child;
                    delegatingNode = delegatingNode;
                    r8 = r8;
                }
                if (i4 == 1) {
                }
            }
            delegatingNode = Snake.access$pop(r8);
        }
        int size = longSparseArray.size();
        int i5 = 0;
        while (true) {
            longSparseArray2 = this.relevantChanges;
            longArray = this.pointerIds;
            if (i5 >= size) {
                break;
            }
            long keyAt = longSparseArray.keyAt(i5);
            PointerInputChange pointerInputChange = (PointerInputChange) longSparseArray.valueAt(i5);
            if (longArray.contains(keyAt)) {
                long j2 = pointerInputChange.previousPosition;
                if (Offset.m283isValidimpl(j2)) {
                    long j3 = pointerInputChange.position;
                    if (Offset.m283isValidimpl(j3)) {
                        List list2 = pointerInputChange._historical;
                        List list3 = EmptyList.INSTANCE;
                        if (list2 == null) {
                            list2 = list3;
                        }
                        ArrayList arrayList = new ArrayList(list2.size());
                        List list4 = pointerInputChange._historical;
                        i = size;
                        if (list4 == null) {
                            list4 = list3;
                        }
                        int size2 = list4.size();
                        z5 = buildCache;
                        int i6 = 0;
                        while (i6 < size2) {
                            int i7 = size2;
                            HistoricalChange historicalChange = (HistoricalChange) list4.get(i6);
                            long j4 = keyAt;
                            long j5 = historicalChange.position;
                            if (Offset.m283isValidimpl(j5)) {
                                list = list4;
                                NodeCoordinator nodeCoordinator = this.coordinates;
                                Intrinsics.checkNotNull(nodeCoordinator);
                                long m466localPositionOfS_NoaFU = nodeCoordinator.m466localPositionOfS_NoaFU(layoutCoordinates, j5);
                                i3 = i5;
                                j = j3;
                                arrayList.add(new HistoricalChange(historicalChange.uptimeMillis, m466localPositionOfS_NoaFU, historicalChange.originalEventPosition));
                            } else {
                                i3 = i5;
                                j = j3;
                                list = list4;
                            }
                            i6++;
                            i5 = i3;
                            list4 = list;
                            size2 = i7;
                            j3 = j;
                            keyAt = j4;
                        }
                        i2 = i5;
                        NodeCoordinator nodeCoordinator2 = this.coordinates;
                        Intrinsics.checkNotNull(nodeCoordinator2);
                        long m466localPositionOfS_NoaFU2 = nodeCoordinator2.m466localPositionOfS_NoaFU(layoutCoordinates, j2);
                        NodeCoordinator nodeCoordinator3 = this.coordinates;
                        Intrinsics.checkNotNull(nodeCoordinator3);
                        PointerInputChange pointerInputChange2 = new PointerInputChange(pointerInputChange.id, pointerInputChange.uptimeMillis, nodeCoordinator3.m466localPositionOfS_NoaFU(layoutCoordinates, j3), pointerInputChange.pressed, pointerInputChange.pressure, pointerInputChange.previousUptimeMillis, m466localPositionOfS_NoaFU2, pointerInputChange.previousPressed, pointerInputChange.type, arrayList, pointerInputChange.scrollDelta, pointerInputChange.originalEventPosition);
                        pointerInputChange2.consumed = pointerInputChange.consumed;
                        longSparseArray2.put(keyAt, pointerInputChange2);
                        i5 = i2 + 1;
                        size = i;
                        buildCache = z5;
                    }
                }
            }
            z5 = buildCache;
            i = size;
            i2 = i5;
            i5 = i2 + 1;
            size = i;
            buildCache = z5;
        }
        boolean z6 = buildCache;
        if (longSparseArray2.size() == 0) {
            longArray.size = 0;
            ((MutableVector) this.block).clear();
            return true;
        }
        for (int i8 = longArray.size - 1; -1 < i8; i8--) {
            long j6 = longArray.values[i8];
            if (longSparseArray.garbage) {
                int i9 = longSparseArray.size;
                long[] jArr = longSparseArray.keys;
                Object[] objArr = longSparseArray.values;
                int i10 = 0;
                for (int i11 = 0; i11 < i9; i11++) {
                    Object obj2 = objArr[i11];
                    if (obj2 != ArraySetKt.DELETED) {
                        if (i11 != i10) {
                            jArr[i10] = jArr[i11];
                            objArr[i10] = obj2;
                            objArr[i11] = null;
                        }
                        i10++;
                    }
                }
                longSparseArray.garbage = false;
                longSparseArray.size = i10;
            }
            if (RuntimeHelpersKt.binarySearch(longSparseArray.keys, longSparseArray.size, j6) < 0) {
                longArray.removeAt(i8);
            }
        }
        ArrayList arrayList2 = new ArrayList(longSparseArray2.size());
        int size3 = longSparseArray2.size();
        for (int i12 = 0; i12 < size3; i12++) {
            arrayList2.add(longSparseArray2.valueAt(i12));
        }
        PointerEvent pointerEvent2 = new PointerEvent(arrayList2, loaderManagerImpl);
        int size4 = arrayList2.size();
        int i13 = 0;
        while (true) {
            if (i13 >= size4) {
                obj = null;
                break;
            }
            obj = arrayList2.get(i13);
            if (loaderManagerImpl.m617activeHoverEvent0FcD4WY(((PointerInputChange) obj).id)) {
                break;
            }
            i13++;
        }
        PointerInputChange pointerInputChange3 = (PointerInputChange) obj;
        if (pointerInputChange3 != null) {
            boolean z7 = pointerInputChange3.pressed;
            if (z) {
                z2 = false;
                if (!this.isIn && (z7 || pointerInputChange3.previousPressed)) {
                    NodeCoordinator nodeCoordinator4 = this.coordinates;
                    Intrinsics.checkNotNull(nodeCoordinator4);
                    boolean m409isOutOfBoundsO0kMr_c = PointerType.m409isOutOfBoundsO0kMr_c(pointerInputChange3, nodeCoordinator4.measuredSize);
                    z3 = true;
                    this.isIn = !m409isOutOfBoundsO0kMr_c;
                    if (this.isIn == this.wasIn && (PointerType.m407equalsimpl0(pointerEvent2.type, 3) || PointerType.m407equalsimpl0(pointerEvent2.type, 4) || PointerType.m407equalsimpl0(pointerEvent2.type, 5))) {
                        pointerEvent2.type = this.isIn ? 4 : 5;
                    } else if (!PointerType.m407equalsimpl0(pointerEvent2.type, 4) && this.wasIn && !this.hasExited) {
                        pointerEvent2.type = 3;
                    } else if (PointerType.m407equalsimpl0(pointerEvent2.type, 5) && this.isIn && z7) {
                        pointerEvent2.type = 3;
                    }
                }
            } else {
                z2 = false;
                this.isIn = false;
            }
            z3 = true;
            if (this.isIn == this.wasIn) {
            }
            if (!PointerType.m407equalsimpl0(pointerEvent2.type, 4)) {
            }
            if (PointerType.m407equalsimpl0(pointerEvent2.type, 5)) {
                pointerEvent2.type = 3;
            }
        } else {
            z2 = false;
            z3 = true;
        }
        if (!z6 && PointerType.m407equalsimpl0(pointerEvent2.type, 3) && (pointerEvent = this.pointerEvent) != null) {
            ?? r1 = pointerEvent.changes;
            int size5 = r1.size();
            ?? r5 = pointerEvent2.changes;
            if (size5 == r5.size()) {
                int size6 = r5.size();
                for (?? r7 = z2; r7 < size6; r7++) {
                    if (Offset.m279equalsimpl0(((PointerInputChange) r1.get(r7)).position, ((PointerInputChange) r5.get(r7)).position)) {
                    }
                }
                z4 = z2;
                this.pointerEvent = pointerEvent2;
                return z4;
            }
        }
        z4 = z3;
        this.pointerEvent = pointerEvent2;
        return z4;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // androidx.compose.ui.draw.DrawResult
    public final void cleanUpHits(LoaderManagerImpl loaderManagerImpl) {
        super.cleanUpHits(loaderManagerImpl);
        PointerEvent pointerEvent = this.pointerEvent;
        if (pointerEvent == null) {
            return;
        }
        this.wasIn = this.isIn;
        ?? r1 = pointerEvent.changes;
        int size = r1.size();
        for (int i = 0; i < size; i++) {
            PointerInputChange pointerInputChange = (PointerInputChange) r1.get(i);
            boolean z = pointerInputChange.pressed;
            long j = pointerInputChange.id;
            boolean m617activeHoverEvent0FcD4WY = loaderManagerImpl.m617activeHoverEvent0FcD4WY(j);
            boolean z2 = this.isIn;
            if ((!z && !m617activeHoverEvent0FcD4WY) || (!z && !z2)) {
                LongArray longArray = this.pointerIds;
                int i2 = longArray.size;
                int i3 = 0;
                while (true) {
                    if (i3 >= i2) {
                        break;
                    }
                    if (j == longArray.values[i3]) {
                        longArray.removeAt(i3);
                        break;
                    }
                    i3++;
                }
            }
        }
        this.isIn = false;
        this.hasExited = PointerType.m407equalsimpl0(pointerEvent.type, 5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r8v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void dispatchCancel() {
        MutableVector mutableVector = (MutableVector) this.block;
        int i = mutableVector.size;
        if (i > 0) {
            Object[] objArr = mutableVector.content;
            int i2 = 0;
            do {
                ((Node) objArr[i2]).dispatchCancel();
                i2++;
            } while (i2 < i);
        }
        DelegatingNode delegatingNode = this.modifierNode;
        ?? r1 = 0;
        while (delegatingNode != 0) {
            if (delegatingNode instanceof PointerInputModifierNode) {
                ((PointerInputModifierNode) delegatingNode).onCancelPointerInput();
            } else if ((delegatingNode.kindSet & 16) != 0 && (delegatingNode instanceof DelegatingNode)) {
                Modifier.Node node = delegatingNode.delegate;
                int i3 = 0;
                r1 = r1;
                delegatingNode = delegatingNode;
                while (node != null) {
                    if ((node.kindSet & 16) != 0) {
                        i3++;
                        r1 = r1;
                        if (i3 == 1) {
                            delegatingNode = node;
                        } else {
                            if (r1 == 0) {
                                r1 = new MutableVector(new Modifier.Node[16]);
                            }
                            if (delegatingNode != 0) {
                                r1.add(delegatingNode);
                                delegatingNode = 0;
                            }
                            r1.add(node);
                        }
                    }
                    node = node.child;
                    r1 = r1;
                    delegatingNode = delegatingNode;
                }
                if (i3 == 1) {
                }
            }
            delegatingNode = Snake.access$pop(r1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0094 A[LOOP:0: B:8:0x0092->B:9:0x0094, LOOP_END] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchFinalEventPass(LoaderManagerImpl loaderManagerImpl) {
        MutableVector mutableVector;
        int i;
        int i2;
        int i3;
        LongSparseArray longSparseArray = this.relevantChanges;
        boolean z = true;
        if (!(longSparseArray.size() == 0)) {
            Modifier.Node node = this.modifierNode;
            if (node.isAttached) {
                PointerEvent pointerEvent = this.pointerEvent;
                Intrinsics.checkNotNull(pointerEvent);
                NodeCoordinator nodeCoordinator = this.coordinates;
                Intrinsics.checkNotNull(nodeCoordinator);
                long j = nodeCoordinator.measuredSize;
                DelegatingNode delegatingNode = node;
                ?? r9 = 0;
                while (delegatingNode != 0) {
                    if (delegatingNode instanceof PointerInputModifierNode) {
                        ((PointerInputModifierNode) delegatingNode).mo21onPointerEventH0pRuoY(pointerEvent, PointerEventPass.Final, j);
                    } else if ((delegatingNode.kindSet & 16) != 0 && (delegatingNode instanceof DelegatingNode)) {
                        Modifier.Node node2 = delegatingNode.delegate;
                        int i4 = 0;
                        delegatingNode = delegatingNode;
                        r9 = r9;
                        while (node2 != null) {
                            if ((node2.kindSet & 16) != 0) {
                                i4++;
                                r9 = r9;
                                if (i4 == 1) {
                                    delegatingNode = node2;
                                } else {
                                    if (r9 == 0) {
                                        r9 = new MutableVector(new Modifier.Node[16]);
                                    }
                                    if (delegatingNode != 0) {
                                        r9.add(delegatingNode);
                                        delegatingNode = 0;
                                    }
                                    r9.add(node2);
                                }
                            }
                            node2 = node2.child;
                            delegatingNode = delegatingNode;
                            r9 = r9;
                        }
                        if (i4 == 1) {
                        }
                    }
                    delegatingNode = Snake.access$pop(r9);
                }
                if (node.isAttached && (i = (mutableVector = (MutableVector) this.block).size) > 0) {
                    Object[] objArr = mutableVector.content;
                    int i5 = 0;
                    do {
                        ((Node) objArr[i5]).dispatchFinalEventPass(loaderManagerImpl);
                        i5++;
                    } while (i5 < i);
                }
                cleanUpHits(loaderManagerImpl);
                i2 = longSparseArray.size;
                Object[] objArr2 = longSparseArray.values;
                for (i3 = 0; i3 < i2; i3++) {
                    objArr2[i3] = null;
                }
                longSparseArray.size = 0;
                longSparseArray.garbage = false;
                this.coordinates = null;
                return z;
            }
        }
        z = false;
        cleanUpHits(loaderManagerImpl);
        i2 = longSparseArray.size;
        Object[] objArr22 = longSparseArray.values;
        while (i3 < i2) {
        }
        longSparseArray.size = 0;
        longSparseArray.garbage = false;
        this.coordinates = null;
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v5, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final boolean dispatchMainEventPass(LoaderManagerImpl loaderManagerImpl, boolean z) {
        MutableVector mutableVector;
        int i;
        if (this.relevantChanges.size() == 0) {
            return false;
        }
        DelegatingNode delegatingNode = this.modifierNode;
        if (!delegatingNode.isAttached) {
            return false;
        }
        PointerEvent pointerEvent = this.pointerEvent;
        Intrinsics.checkNotNull(pointerEvent);
        NodeCoordinator nodeCoordinator = this.coordinates;
        Intrinsics.checkNotNull(nodeCoordinator);
        long j = nodeCoordinator.measuredSize;
        DelegatingNode delegatingNode2 = delegatingNode;
        ?? r8 = 0;
        while (delegatingNode2 != 0) {
            if (delegatingNode2 instanceof PointerInputModifierNode) {
                ((PointerInputModifierNode) delegatingNode2).mo21onPointerEventH0pRuoY(pointerEvent, PointerEventPass.Initial, j);
            } else if ((delegatingNode2.kindSet & 16) != 0 && (delegatingNode2 instanceof DelegatingNode)) {
                Modifier.Node node = delegatingNode2.delegate;
                int i2 = 0;
                delegatingNode2 = delegatingNode2;
                r8 = r8;
                while (node != null) {
                    if ((node.kindSet & 16) != 0) {
                        i2++;
                        r8 = r8;
                        if (i2 == 1) {
                            delegatingNode2 = node;
                        } else {
                            if (r8 == 0) {
                                r8 = new MutableVector(new Modifier.Node[16]);
                            }
                            if (delegatingNode2 != 0) {
                                r8.add(delegatingNode2);
                                delegatingNode2 = 0;
                            }
                            r8.add(node);
                        }
                    }
                    node = node.child;
                    delegatingNode2 = delegatingNode2;
                    r8 = r8;
                }
                if (i2 == 1) {
                }
            }
            delegatingNode2 = Snake.access$pop(r8);
        }
        if (delegatingNode.isAttached && (i = (mutableVector = (MutableVector) this.block).size) > 0) {
            Object[] objArr = mutableVector.content;
            int i3 = 0;
            do {
                Node node2 = (Node) objArr[i3];
                Intrinsics.checkNotNull(this.coordinates);
                node2.dispatchMainEventPass(loaderManagerImpl, z);
                i3++;
            } while (i3 < i);
        }
        if (delegatingNode.isAttached) {
            ?? r13 = 0;
            while (delegatingNode != 0) {
                if (delegatingNode instanceof PointerInputModifierNode) {
                    ((PointerInputModifierNode) delegatingNode).mo21onPointerEventH0pRuoY(pointerEvent, PointerEventPass.Main, j);
                } else if ((delegatingNode.kindSet & 16) != 0 && (delegatingNode instanceof DelegatingNode)) {
                    Modifier.Node node3 = delegatingNode.delegate;
                    int i4 = 0;
                    delegatingNode = delegatingNode;
                    r13 = r13;
                    while (node3 != null) {
                        if ((node3.kindSet & 16) != 0) {
                            i4++;
                            r13 = r13;
                            if (i4 == 1) {
                                delegatingNode = node3;
                            } else {
                                if (r13 == 0) {
                                    r13 = new MutableVector(new Modifier.Node[16]);
                                }
                                if (delegatingNode != 0) {
                                    r13.add(delegatingNode);
                                    delegatingNode = 0;
                                }
                                r13.add(node3);
                            }
                        }
                        node3 = node3.child;
                        delegatingNode = delegatingNode;
                        r13 = r13;
                    }
                    if (i4 == 1) {
                    }
                }
                delegatingNode = Snake.access$pop(r13);
            }
        }
        return true;
    }

    public final void removeInvalidPointerIdsAndChanges(long j, MutableObjectList mutableObjectList) {
        LongArray longArray = this.pointerIds;
        int i = 0;
        if (longArray.contains(j)) {
            Object[] objArr = mutableObjectList.content;
            int i2 = mutableObjectList._size;
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    i3 = -1;
                    break;
                } else if (equals(objArr[i3])) {
                    break;
                } else {
                    i3++;
                }
            }
            if (!(i3 >= 0)) {
                int i4 = longArray.size;
                int i5 = 0;
                while (true) {
                    if (i5 >= i4) {
                        break;
                    }
                    if (j == longArray.values[i5]) {
                        longArray.removeAt(i5);
                        break;
                    }
                    i5++;
                }
                this.relevantChanges.remove(j);
            }
        }
        MutableVector mutableVector = (MutableVector) this.block;
        int i6 = mutableVector.size;
        if (i6 > 0) {
            Object[] objArr2 = mutableVector.content;
            do {
                ((Node) objArr2[i]).removeInvalidPointerIdsAndChanges(j, mutableObjectList);
                i++;
            } while (i < i6);
        }
    }

    public final String toString() {
        return "Node(pointerInputFilter=" + this.modifierNode + ", children=" + ((MutableVector) this.block) + ", pointerIds=" + this.pointerIds + ')';
    }
}
