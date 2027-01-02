package kotlin.collections;

import androidx.compose.runtime.snapshots.SnapshotIdSetKt;
import androidx.compose.runtime.snapshots.SubList;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.ListIterator;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.markers.KMappedMarker;

/* loaded from: classes.dex */
public final class ReversedList$listIterator$1 implements ListIterator, KMappedMarker {
    public final /* synthetic */ int $r8$classId = 0;
    public final Object delegateIterator;
    public final /* synthetic */ Object this$0;

    public ReversedList$listIterator$1(ReversedList reversedList, int i) {
        this.this$0 = reversedList;
        this.delegateIterator = reversedList.delegate.listIterator(CollectionsKt.access$reversePositionIndex(reversedList, i));
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ListIterator listIterator = (ListIterator) this.delegateIterator;
                listIterator.add(obj);
                listIterator.previous();
                return;
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return ((ListIterator) this.delegateIterator).hasPrevious();
            default:
                return ((Ref$IntRef) this.delegateIterator).element < ((SubList) this.this$0).size - 1;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return ((ListIterator) this.delegateIterator).hasNext();
            default:
                return ((Ref$IntRef) this.delegateIterator).element >= 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return ((ListIterator) this.delegateIterator).previous();
            default:
                Ref$IntRef ref$IntRef = (Ref$IntRef) this.delegateIterator;
                int i = ref$IntRef.element + 1;
                SubList subList = (SubList) this.this$0;
                SnapshotIdSetKt.access$validateRange(i, subList.size);
                ref$IntRef.element = i;
                return subList.get(i);
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return CollectionsKt__CollectionsKt.getLastIndex((ReversedList) this.this$0) - ((ListIterator) this.delegateIterator).previousIndex();
            default:
                return ((Ref$IntRef) this.delegateIterator).element + 1;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return ((ListIterator) this.delegateIterator).next();
            default:
                Ref$IntRef ref$IntRef = (Ref$IntRef) this.delegateIterator;
                int i = ref$IntRef.element;
                SubList subList = (SubList) this.this$0;
                SnapshotIdSetKt.access$validateRange(i, subList.size);
                ref$IntRef.element = i - 1;
                return subList.get(i);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return CollectionsKt__CollectionsKt.getLastIndex((ReversedList) this.this$0) - ((ListIterator) this.delegateIterator).nextIndex();
            default:
                return ((Ref$IntRef) this.delegateIterator).element;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((ListIterator) this.delegateIterator).remove();
                return;
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((ListIterator) this.delegateIterator).set(obj);
                return;
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    public ReversedList$listIterator$1(Ref$IntRef ref$IntRef, SubList subList) {
        this.delegateIterator = ref$IntRef;
        this.this$0 = subList;
    }
}
