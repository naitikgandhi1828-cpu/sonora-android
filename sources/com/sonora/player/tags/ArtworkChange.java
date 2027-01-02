package com.sonora.player.tags;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class ArtworkChange {

    public final class Keep extends ArtworkChange {
        public static final Keep INSTANCE = new Keep();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Keep);
        }

        public final int hashCode() {
            return 1408165388;
        }

        public final String toString() {
            return "Keep";
        }
    }

    public final class Remove extends ArtworkChange {
        public static final Remove INSTANCE = new Remove();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Remove);
        }

        public final int hashCode() {
            return 532884811;
        }

        public final String toString() {
            return "Remove";
        }
    }

    public final class Replace extends ArtworkChange {
        public final byte[] data;

        public Replace(byte[] data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }
    }
}
