package androidx.compose.foundation.text.selection;

import androidx.collection.LongObjectMapKt;
import androidx.collection.MutableLongObjectMap;
import androidx.compose.foundation.text.selection.SelectionManager;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.node.NodeCoordinator$drawBlock$1;
import androidx.loader.app.LoaderManagerImpl;
import com.sonora.player.drive.DriveAPI$$ExternalSyntheticLambda5;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SelectionRegistrarImpl implements SelectionRegistrar {
    public static final LoaderManagerImpl Saver;
    public final MutableLongObjectMap _selectableMap;
    public final ArrayList _selectables = new ArrayList();
    public SelectionManager.AnonymousClass1 afterSelectableUnsubscribe;
    public final AtomicLong incrementId;
    public SelectionManager.AnonymousClass1 onPositionChangeCallback;
    public SelectionManager.AnonymousClass1 onSelectableChangeCallback;
    public SelectionManager.AnonymousClass4 onSelectionUpdateCallback;
    public SelectionManager.AnonymousClass5 onSelectionUpdateEndCallback;
    public SelectionManager.AnonymousClass2 onSelectionUpdateStartCallback;
    public boolean sorted;
    public final ParcelableSnapshotMutableState subselections$delegate;

    static {
        SelectionRegistrarImpl$Companion$Saver$1 selectionRegistrarImpl$Companion$Saver$1 = SelectionRegistrarImpl$Companion$Saver$1.INSTANCE;
        SelectionRegistrarImpl$Companion$Saver$2 selectionRegistrarImpl$Companion$Saver$2 = SelectionRegistrarImpl$Companion$Saver$2.INSTANCE;
        LoaderManagerImpl loaderManagerImpl = SaverKt.AutoSaver;
        Saver = new LoaderManagerImpl(selectionRegistrarImpl$Companion$Saver$1, 6, selectionRegistrarImpl$Companion$Saver$2);
    }

    public SelectionRegistrarImpl(long j) {
        MutableLongObjectMap mutableLongObjectMap = LongObjectMapKt.EmptyLongObjectMap;
        this._selectableMap = new MutableLongObjectMap();
        this.incrementId = new AtomicLong(j);
        MutableLongObjectMap mutableLongObjectMap2 = LongObjectMapKt.EmptyLongObjectMap;
        Intrinsics.checkNotNull(mutableLongObjectMap2, "null cannot be cast to non-null type androidx.collection.LongObjectMap<V of androidx.collection.LongObjectMapKt.emptyLongObjectMap>");
        this.subselections$delegate = AnchoredGroupPath.mutableStateOf(mutableLongObjectMap2, NeverEqualPolicy.INSTANCE$3);
    }

    public final MutableLongObjectMap getSubselections() {
        return (MutableLongObjectMap) this.subselections$delegate.getValue();
    }

    /* renamed from: notifySelectionUpdate-njBpvok, reason: not valid java name */
    public final boolean m177notifySelectionUpdatenjBpvok(LayoutCoordinates layoutCoordinates, long j, long j2, SelectionAdjustment$Companion$$ExternalSyntheticLambda0 selectionAdjustment$Companion$$ExternalSyntheticLambda0, boolean z) {
        SelectionManager.AnonymousClass4 anonymousClass4 = this.onSelectionUpdateCallback;
        if (anonymousClass4 == null) {
            return true;
        }
        SelectionManager selectionManager = SelectionManager.this;
        long m174access$convertToContainerCoordinatesR5De75A = SelectionManager.m174access$convertToContainerCoordinatesR5De75A(selectionManager, layoutCoordinates, j);
        long m174access$convertToContainerCoordinatesR5De75A2 = SelectionManager.m174access$convertToContainerCoordinatesR5De75A(selectionManager, layoutCoordinates, j2);
        selectionManager.setInTouchMode(z);
        return selectionManager.m175updateSelectionjyLRC_s$foundation_release(m174access$convertToContainerCoordinatesR5De75A, m174access$convertToContainerCoordinatesR5De75A2, false, selectionAdjustment$Companion$$ExternalSyntheticLambda0);
    }

    public final ArrayList sort(LayoutCoordinates layoutCoordinates) {
        boolean z = this.sorted;
        ArrayList arrayList = this._selectables;
        if (!z) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new DriveAPI$$ExternalSyntheticLambda5(1, new NodeCoordinator$drawBlock$1(9, layoutCoordinates)));
            this.sorted = true;
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x007a, code lost:
    
        if (((r8 & ((~r8) << 6)) & (-9187201950435737472L)) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007c, code lost:
    
        r14 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void unsubscribe(MultiWidgetSelectionDelegate multiWidgetSelectionDelegate) {
        int i;
        long j = multiWidgetSelectionDelegate.selectableId;
        MutableLongObjectMap mutableLongObjectMap = this._selectableMap;
        if (mutableLongObjectMap.containsKey(j)) {
            this._selectables.remove(multiWidgetSelectionDelegate);
            long j2 = multiWidgetSelectionDelegate.selectableId;
            int hashCode = Long.hashCode(j2) * (-862048943);
            int i2 = hashCode ^ (hashCode << 16);
            int i3 = i2 & 127;
            int i4 = mutableLongObjectMap._capacity;
            int i5 = (i2 >>> 7) & i4;
            int i6 = 0;
            loop0: while (true) {
                long[] jArr = mutableLongObjectMap.metadata;
                int i7 = i5 >> 3;
                int i8 = (i5 & 7) << 3;
                long j3 = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
                long j4 = (i3 * 72340172838076673L) ^ j3;
                long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L);
                while (true) {
                    if (j5 == 0) {
                        break;
                    }
                    i = ((Long.numberOfTrailingZeros(j5) >> 3) + i5) & i4;
                    if (mutableLongObjectMap.keys[i] == j2) {
                        break loop0;
                    } else {
                        j5 &= j5 - 1;
                    }
                }
                i6 += 8;
                i5 = (i5 + i6) & i4;
            }
            if (i >= 0) {
                mutableLongObjectMap._size--;
                long[] jArr2 = mutableLongObjectMap.metadata;
                int i9 = mutableLongObjectMap._capacity;
                int i10 = i >> 3;
                int i11 = (i & 7) << 3;
                long j6 = (jArr2[i10] & (~(255 << i11))) | (254 << i11);
                jArr2[i10] = j6;
                jArr2[(((i - 7) & i9) + (i9 & 7)) >> 3] = j6;
                Object[] objArr = mutableLongObjectMap.values;
                Object obj = objArr[i];
                objArr[i] = null;
            }
            SelectionManager.AnonymousClass1 anonymousClass1 = this.afterSelectableUnsubscribe;
            if (anonymousClass1 != null) {
                anonymousClass1.invoke(Long.valueOf(j2));
            }
        }
    }
}
