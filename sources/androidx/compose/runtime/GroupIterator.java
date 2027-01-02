package androidx.compose.runtime;

import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* loaded from: classes.dex */
public final class GroupIterator implements Iterator, KMappedMarker {
    public final /* synthetic */ int $r8$classId = 0;
    public final int end;
    public int index;
    public final SlotTable table;
    public int version;

    public GroupIterator(SlotTable slotTable, int i, int i2) {
        this.table = slotTable;
        this.end = i2;
        this.index = i;
        this.version = slotTable.version;
        if (slotTable.writer) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return this.index < this.end;
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                SlotTable slotTable = this.table;
                int i = slotTable.version;
                int i2 = this.version;
                if (i != i2) {
                    throw new ConcurrentModificationException();
                }
                int i3 = this.index;
                this.index = AnchoredGroupPath.access$groupSize(slotTable.groups, i3) + i3;
                return new SlotTableGroup(slotTable, i3, i2);
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public GroupIterator(SlotTable slotTable, int i, GroupSourceInformation groupSourceInformation, AnchoredGroupPath anchoredGroupPath) {
        this.table = slotTable;
        this.end = i;
        this.index = slotTable.version;
    }
}
