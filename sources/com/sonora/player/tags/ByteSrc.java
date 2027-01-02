package com.sonora.player.tags;

/* loaded from: classes.dex */
public interface ByteSrc extends ForwardSrc {
    long getLimit();

    long getPosition();

    long getRemaining();

    void seek(long j);
}
