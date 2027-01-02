package com.sonora.player.ui.browse;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SongDeleteRequest {
    public final String trackId;

    public SongDeleteRequest(String trackId) {
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        this.trackId = trackId;
    }
}
