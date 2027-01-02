package com.google.common.collect;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class NaturalOrdering extends Ordering implements Serializable {
    public static final NaturalOrdering INSTANCE = new NaturalOrdering();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        comparable.getClass();
        comparable2.getClass();
        return comparable.compareTo(comparable2);
    }

    @Override // com.google.common.collect.Ordering
    public final Ordering reverse() {
        return ReverseNaturalOrdering.INSTANCE;
    }

    public final String toString() {
        return "Ordering.natural()";
    }
}
