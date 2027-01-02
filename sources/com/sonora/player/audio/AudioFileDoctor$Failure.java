package com.sonora.player.audio;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AudioFileDoctor$Failure {
    public final String message;
    public final AudioFileDoctor$Problem problem;

    public AudioFileDoctor$Failure(AudioFileDoctor$Problem audioFileDoctor$Problem, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.problem = audioFileDoctor$Problem;
        this.message = message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioFileDoctor$Failure)) {
            return false;
        }
        AudioFileDoctor$Failure audioFileDoctor$Failure = (AudioFileDoctor$Failure) obj;
        return this.problem == audioFileDoctor$Failure.problem && Intrinsics.areEqual(this.message, audioFileDoctor$Failure.message);
    }

    public final int hashCode() {
        return this.message.hashCode() + (this.problem.hashCode() * 31);
    }

    public final String toString() {
        return "Failure(problem=" + this.problem + ", message=" + this.message + ")";
    }
}
