package com.sonora.player.ui.nav;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Navigator {
    public int nextId = 1;
    public final SnapshotStateList stack = new SnapshotStateList();

    public final class Entry {
        public final Function2 content;
        public final int id;

        public Entry(int i, Function2 content) {
            Intrinsics.checkNotNullParameter(content, "content");
            this.id = i;
            this.content = content;
        }
    }

    public final void push(Function2 content) {
        Intrinsics.checkNotNullParameter(content, "content");
        int i = this.nextId;
        this.nextId = i + 1;
        this.stack.add(new Entry(i, content));
    }
}
