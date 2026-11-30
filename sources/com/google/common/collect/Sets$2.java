package com.google.common.collect;

import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.base.Predicate;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class Sets$2 extends AbstractSet {
    public final /* synthetic */ ImmutableSet val$set1;
    public final /* synthetic */ ImmutableSet val$set2;

    public Sets$2(ImmutableSet immutableSet, ImmutableSet immutableSet2) {
        this.val$set1 = immutableSet;
        this.val$set2 = immutableSet2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.val$set1.contains(obj) && this.val$set2.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        return this.val$set1.containsAll(collection) && this.val$set2.containsAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return Collections.disjoint(this.val$set2, this.val$set1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new AnonymousClass1(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        Iterator it = this.val$set1.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (this.val$set2.contains(it.next())) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: com.google.common.collect.Sets$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends UnmodifiableIterator {
        public final /* synthetic */ int $r8$classId;
        public final Iterator itr;
        public Object next;
        public int state;
        public final /* synthetic */ Object this$0;

        public AnonymousClass1() {
            this.state = 2;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // java.util.Iterator
        public final boolean hasNext() {
            Object next;
            int i = this.state;
            if (i == 4) {
                throw new IllegalStateException();
            }
            int ordinal = Transition$$ExternalSyntheticOutline0.ordinal(i);
            if (ordinal == 0) {
                return true;
            }
            if (ordinal == 2) {
                return false;
            }
            this.state = 4;
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    do {
                        Iterator it = this.itr;
                        if (!it.hasNext()) {
                            this.state = 3;
                            next = null;
                            break;
                        } else {
                            next = it.next();
                        }
                    } while (!((Sets$2) this.this$0).val$set2.contains(next));
                default:
                    do {
                        Iterator it2 = this.itr;
                        if (!it2.hasNext()) {
                            this.state = 3;
                            next = null;
                            break;
                        } else {
                            next = it2.next();
                        }
                    } while (!((Predicate) this.this$0).apply(next));
            }
            this.next = next;
            if (this.state == 3) {
                return false;
            }
            this.state = 1;
            return true;
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.state = 2;
            Object obj = this.next;
            this.next = null;
            return obj;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Iterator it, Predicate predicate) {
            this();
            this.$r8$classId = 1;
            this.itr = it;
            this.this$0 = predicate;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Sets$2 sets$2) {
            this();
            this.$r8$classId = 0;
            this.this$0 = sets$2;
            this.itr = sets$2.val$set1.iterator();
        }
    }
}
