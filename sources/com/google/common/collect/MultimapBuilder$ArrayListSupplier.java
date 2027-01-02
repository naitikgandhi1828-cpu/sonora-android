package com.google.common.collect;

import com.google.common.base.Supplier;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class MultimapBuilder$ArrayListSupplier implements Supplier, Serializable {
    public final int expectedValuesPerKey;

    public MultimapBuilder$ArrayListSupplier() {
        Maps.checkNonnegative("expectedValuesPerKey", 2);
        this.expectedValuesPerKey = 2;
    }

    @Override // com.google.common.base.Supplier
    public final Object get() {
        return new ArrayList(this.expectedValuesPerKey);
    }
}
