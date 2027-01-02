package com.sonora.player.tags;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes.dex */
public abstract class TagParsingKt {
    public static final Regex plainInteger = new Regex("[+-]?[0-9]+");

    public static final Integer toSwiftInt(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (plainInteger.matches(str)) {
            return StringsKt__StringsJVMKt.toIntOrNull(str);
        }
        return null;
    }

    public static final String trimSpaces(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            char charAt = str.charAt(!z ? i : length);
            boolean z2 = charAt == '\t' || Character.getType(charAt) == 12;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i, length + 1).toString();
    }
}
