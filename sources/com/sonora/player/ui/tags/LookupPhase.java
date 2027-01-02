package com.sonora.player.ui.tags;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class LookupPhase {

    public final class Failed extends LookupPhase {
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

    public final class Idle extends LookupPhase {
        public static final Idle INSTANCE = new Idle();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Idle);
        }

        public final int hashCode() {
            return -1329694540;
        }

        public final String toString() {
            return "Idle";
        }
    }

    public final class Loaded extends LookupPhase {
        public static final Loaded INSTANCE = new Loaded();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Loaded);
        }

        public final int hashCode() {
            return -2135445275;
        }

        public final String toString() {
            return "Loaded";
        }
    }

    public final class Searching extends LookupPhase {
        public static final Searching INSTANCE = new Searching();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Searching);
        }

        public final int hashCode() {
            return 389071962;
        }

        public final String toString() {
            return "Searching";
        }
    }
}
