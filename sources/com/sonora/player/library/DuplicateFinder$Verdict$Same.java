package com.sonora.player.library;

import kotlin.time.DurationKt;

/* loaded from: classes.dex */
public final class DuplicateFinder$Verdict$Same extends DurationKt {
    public static final DuplicateFinder$Verdict$Same INSTANCE = new DuplicateFinder$Verdict$Same();

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof DuplicateFinder$Verdict$Same);
    }

    public final int hashCode() {
        return -195341469;
    }

    public final String toString() {
        return "Same";
    }
}
