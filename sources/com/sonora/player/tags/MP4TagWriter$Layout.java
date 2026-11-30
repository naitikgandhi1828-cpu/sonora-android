package com.sonora.player.tags;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class MP4TagWriter$Layout {
    public final long fileLength;
    public final long freeAfterMoov;
    public final Atom moov;
    public final byte[] moovBytes;
    public final ArrayList topLevel;

    public MP4TagWriter$Layout(long j, Atom atom, byte[] bArr, long j2, ArrayList arrayList) {
        this.fileLength = j;
        this.moov = atom;
        this.moovBytes = bArr;
        this.freeAfterMoov = j2;
        this.topLevel = arrayList;
    }
}
