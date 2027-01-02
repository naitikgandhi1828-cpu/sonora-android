package com.google.common.collect;

import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.base.Function;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.AbstractSequentialList;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final class Lists$TransformingSequentialList extends AbstractSequentialList implements Serializable {
    public final AbstractCollection fromList;
    public final Function function;

    /* renamed from: com.google.common.collect.Lists$TransformingSequentialList$1, reason: invalid class name */
    public final class AnonymousClass1 extends TransformedIterator implements ListIterator {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ AbstractList this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(AbstractList abstractList, ListIterator listIterator, int i) {
            super(listIterator);
            this.$r8$classId = i;
            this.this$0 = abstractList;
        }

        @Override // java.util.ListIterator
        public final void add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return ((ListIterator) this.backingIterator).hasPrevious();
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return ((ListIterator) this.backingIterator).nextIndex();
        }

        @Override // java.util.ListIterator
        public final Object previous() {
            return transform(((ListIterator) this.backingIterator).previous());
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return ((ListIterator) this.backingIterator).previousIndex();
        }

        @Override // java.util.ListIterator
        public final void set(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.TransformedIterator
        public final Object transform(Object obj) {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    return ((Lists$TransformingSequentialList) this.this$0).function.apply(obj);
                default:
                    return ((Lists$TransformingRandomAccessList) this.this$0).function.apply(obj);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Lists$TransformingSequentialList(Function function, List list) {
        list.getClass();
        this.fromList = (AbstractCollection) list;
        this.function = function;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.AbstractCollection, java.util.List] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.fromList.isEmpty();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.AbstractCollection, java.util.List] */
    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        return new AnonymousClass1(this, this.fromList.listIterator(i), 0);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.AbstractCollection, java.util.List] */
    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        this.fromList.subList(i, i2).clear();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.AbstractCollection, java.util.List] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.fromList.size();
    }
}
