package com.sonora.player.tags;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class MP4TagWriter$Children {
    public final ArrayList list;
    public int tailStart;

    public /* synthetic */ MP4TagWriter$Children(int i, ArrayList arrayList) {
        this.list = arrayList;
        this.tailStart = i;
    }

    public boolean hasNext() {
        return this.tailStart < this.list.size();
    }

    public MP4TagWriter$Children(ArrayList arrayList) {
        this.list = arrayList;
    }
}
