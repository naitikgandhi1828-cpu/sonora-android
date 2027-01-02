package com.sonora.player.library;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FolderNode {
    public final ArrayList children;
    public final String id;
    public final String name;
    public final String path;
    public final String rootId;
    public final ArrayList trackIds;

    public FolderNode(String id, String name, String str, String str2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = id;
        this.name = name;
        this.rootId = str;
        this.path = str2;
        this.children = new ArrayList();
        this.trackIds = new ArrayList();
    }

    public final ArrayList allTrackIds() {
        ArrayList arrayList = this.trackIds;
        ArrayList arrayList2 = this.children;
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList3, ((FolderNode) it.next()).allTrackIds());
        }
        return CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList3);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof FolderNode) && Intrinsics.areEqual(((FolderNode) obj).id, this.id);
    }

    public final int getTotalTrackCount() {
        int size = this.trackIds.size();
        Iterator it = this.children.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((FolderNode) it.next()).getTotalTrackCount();
        }
        return size + i;
    }

    public final int hashCode() {
        return this.id.hashCode();
    }
}
