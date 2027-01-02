package com.sonora.player.audio;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class OutputRoute {
    public static final OutputRoute androidAuto = new OutputRoute(OutputKind.car, "Android Auto", "AndroidAuto|Android Auto", "Android Auto");
    public final String key;
    public final OutputKind kind;
    public final String label;
    public final String name;

    public OutputRoute(OutputKind outputKind, String name, String key, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(key, "key");
        this.kind = outputKind;
        this.name = name;
        this.key = key;
        this.label = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OutputRoute)) {
            return false;
        }
        OutputRoute outputRoute = (OutputRoute) obj;
        return this.kind == outputRoute.kind && Intrinsics.areEqual(this.name, outputRoute.name) && Intrinsics.areEqual(this.key, outputRoute.key) && Intrinsics.areEqual(this.label, outputRoute.label);
    }

    public final int hashCode() {
        return this.label.hashCode() + Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(this.kind.hashCode() * 31, 31, this.name), 31, this.key);
    }

    public final String toString() {
        return "OutputRoute(kind=" + this.kind + ", name=" + this.name + ", key=" + this.key + ", label=" + this.label + ")";
    }
}
