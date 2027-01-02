package com.sonora.player.ui.player;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class QueueSlot {
    public final String id;
    public final long key;

    public QueueSlot(long j, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.key = j;
        this.id = id;
    }
}
