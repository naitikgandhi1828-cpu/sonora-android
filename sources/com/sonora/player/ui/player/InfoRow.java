package com.sonora.player.ui.player;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class InfoRow {
    public final String label;
    public final String value;

    public InfoRow(String str, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.label = str;
        this.value = value;
    }
}
