package com.sonora.player.tags;

import android.os.SystemClock;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class FLACTagWriter$Parsed {
    public Serializable blocks;
    public long audioStart = -9223372036854775807L;
    public long fileLength = -9223372036854775807L;

    public void throwExceptionIfDeadlineIsReached(Exception exc) {
        boolean z;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.blocks) == null) {
            this.blocks = exc;
        }
        if (this.audioStart == -9223372036854775807L) {
            synchronized (DefaultAudioSink.releaseExecutorLock) {
                z = DefaultAudioSink.pendingReleaseCount > 0;
            }
            if (!z) {
                this.audioStart = 200 + elapsedRealtime;
            }
        }
        long j = this.audioStart;
        if (j == -9223372036854775807L || elapsedRealtime < j) {
            this.fileLength = elapsedRealtime + 50;
            return;
        }
        Exception exc2 = (Exception) this.blocks;
        if (exc2 != exc) {
            exc2.addSuppressed(exc);
        }
        Exception exc3 = (Exception) this.blocks;
        this.blocks = null;
        this.audioStart = -9223372036854775807L;
        this.fileLength = -9223372036854775807L;
        throw exc3;
    }
}
