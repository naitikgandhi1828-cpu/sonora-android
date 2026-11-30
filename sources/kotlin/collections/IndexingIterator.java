package kotlin.collections;

import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.DropSequence;

/* loaded from: classes.dex */
public final class IndexingIterator implements Iterator, KMappedMarker {
    public final /* synthetic */ int $r8$classId = 0;
    public int index;
    public final Iterator iterator;

    public IndexingIterator(Iterator iterator) {
        Intrinsics.checkNotNullParameter(iterator, "iterator");
        this.iterator = iterator;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Iterator it;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return this.iterator.hasNext();
        }
        while (true) {
            int i = this.index;
            it = this.iterator;
            if (i > 0 && it.hasNext()) {
                it.next();
                this.index--;
            }
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Iterator it;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                int i = this.index;
                this.index = i + 1;
                if (i >= 0) {
                    return new IndexedValue(i, this.iterator.next());
                }
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
        }
        while (true) {
            int i2 = this.index;
            it = this.iterator;
            if (i2 > 0 && it.hasNext()) {
                it.next();
                this.index--;
            }
        }
        return it.next();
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

    public IndexingIterator(DropSequence dropSequence) {
        this.iterator = dropSequence.sequence.iterator();
        this.index = dropSequence.count;
    }
}
