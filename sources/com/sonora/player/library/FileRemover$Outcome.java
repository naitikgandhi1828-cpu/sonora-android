package com.sonora.player.library;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class FileRemover$Outcome {

    public final class AlreadyGone extends FileRemover$Outcome {
        public static final AlreadyGone INSTANCE = new AlreadyGone();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AlreadyGone);
        }

        public final int hashCode() {
            return 409424308;
        }

        public final String toString() {
            return "AlreadyGone";
        }
    }

    public final class Failed extends FileRemover$Outcome {
        public final String message;

        public Failed(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Failed) && Intrinsics.areEqual(this.message, ((Failed) obj).message);
        }

        public final int hashCode() {
            return this.message.hashCode();
        }

        public final String toString() {
            return Scale$$ExternalSyntheticOutline0.m(new StringBuilder("Failed(message="), this.message, ")");
        }
    }

    public final class Removed extends FileRemover$Outcome {
        public static final Removed INSTANCE = new Removed();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Removed);
        }

        public final int hashCode() {
            return -1307408515;
        }

        public final String toString() {
            return "Removed";
        }
    }
}
