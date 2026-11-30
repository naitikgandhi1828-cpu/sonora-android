package com.sonora.player.tags;

import java.util.Set;
import kotlin.collections.SetsKt;

/* loaded from: classes.dex */
public abstract class Atoms {
    public static final Set metaChildTypes = SetsKt.setOf((Object[]) new String[]{"hdlr", "ilst", "free", "skip", "keys", "mhdr", "xml ", "bxml", "ID32"});

    public static Atom find(BinFile binFile, long j, long j2, String str, boolean z) {
        Atom atom = null;
        while (j < j2) {
            binFile.seek(j);
            Atom next = next(binFile, j2, z);
            if (next == null) {
                break;
            }
            boolean equals = next.type.equals(str);
            if (equals) {
                atom = next;
            }
            if (equals) {
                break;
            }
            j = next.getEnd();
        }
        return atom;
    }

    public static long metaChildrenStart(ByteSrc byteSrc, Atom atom) {
        long bodyStart = atom.getBodyStart();
        if (atom.getEnd() - bodyStart < 8) {
            return Math.min(bodyStart + 4, atom.getEnd());
        }
        byteSrc.seek(bodyStart);
        byte[] read = byteSrc.read(8);
        long u32be = BytesKt.u32be(0, read);
        return (!metaChildTypes.contains(BytesKt.fourCC(4, read)) || u32be < 8 || u32be > atom.getEnd() - bodyStart) ? bodyStart + 4 : bodyStart;
    }

    public static Atom next(ByteSrc byteSrc, long j, boolean z) {
        int i;
        long j2;
        long position = byteSrc.getPosition();
        long j3 = j - position;
        if (j3 < 8) {
            return null;
        }
        byte[] read = byteSrc.read(8);
        long u32be = BytesKt.u32be(0, read);
        String fourCC = BytesKt.fourCC(4, read);
        if (u32be == 1) {
            if (j3 < 16) {
                return null;
            }
            j2 = BytesKt.u64be(0, byteSrc.read(8));
            if (j2 < 0) {
                return null;
            }
            i = 16;
        } else if (u32be != 0) {
            i = 8;
            j2 = u32be;
        } else {
            if (!z) {
                return null;
            }
            j2 = j3;
            i = 8;
        }
        if (j2 < i || j2 > j3) {
            return null;
        }
        return new Atom(fourCC, position, i, j2);
    }
}
