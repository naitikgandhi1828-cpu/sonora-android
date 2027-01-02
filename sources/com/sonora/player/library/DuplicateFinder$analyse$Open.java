package com.sonora.player.library;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DuplicateFinder$analyse$Open {
    public final DuplicateDoubt doubt;
    public final int i;
    public final int j;
    public final String pair;

    public DuplicateFinder$analyse$Open(int i, int i2, DuplicateDoubt duplicateDoubt, String pair) {
        Intrinsics.checkNotNullParameter(pair, "pair");
        this.i = i;
        this.j = i2;
        this.doubt = duplicateDoubt;
        this.pair = pair;
    }
}
