package com.google.common.collect;

import java.util.Map;

/* loaded from: classes.dex */
public final class MultimapBuilder$1 extends Maps {
    @Override // com.google.common.collect.Maps
    public final Map createMap() {
        return CompactHashMap.createWithExpectedSize(8);
    }
}
