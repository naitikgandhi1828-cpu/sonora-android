package com.sonora.player.audio;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public abstract class SnapshotPump {
    public static final AtomicBoolean started = new AtomicBoolean(false);
    public static final AtomicBoolean scheduled = new AtomicBoolean(false);
}
