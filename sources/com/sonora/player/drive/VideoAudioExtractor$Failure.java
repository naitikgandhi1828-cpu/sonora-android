package com.sonora.player.drive;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class VideoAudioExtractor$Failure extends Exception {

    public final class CannotSave extends VideoAudioExtractor$Failure {
        public final String detail;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CannotSave(String detail) {
            super(detail.length() == 0 ? "The sound of this video couldn't be saved as audio." : "The sound of this video couldn't be saved as audio. ".concat(detail));
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.detail = detail;
        }
    }

    public final class NoSound extends VideoAudioExtractor$Failure {
        public static final NoSound INSTANCE = new NoSound("This video has no sound track, so there is nothing to save as audio.");

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof NoSound);
        }

        public final int hashCode() {
            return -1698728343;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "NoSound";
        }
    }
}
