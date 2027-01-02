package com.sonora.player.tags;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TagWriteError$Malformed extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TagWriteError$Malformed(String why, int i) {
        super("The file's existing tags look damaged: ".concat(why));
        switch (i) {
            case 2:
                super(Scale$$ExternalSyntheticOutline0.m("Sonora can't write tags into .", why, " files. The changes are saved in Sonora's library instead."));
                break;
            default:
                Intrinsics.checkNotNullParameter(why, "why");
                break;
        }
    }
}
