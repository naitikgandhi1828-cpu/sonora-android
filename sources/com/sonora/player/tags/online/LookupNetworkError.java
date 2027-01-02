package com.sonora.player.tags.online;

import java.io.IOException;

/* loaded from: classes.dex */
public final class LookupNetworkError extends IOException {
    public final Reason reason;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public final class Reason {
        public static final /* synthetic */ Reason[] $VALUES;
        public static final Reason offline;
        public static final Reason other;
        public static final Reason timedOut;

        static {
            Reason reason = new Reason("timedOut", 0);
            timedOut = reason;
            Reason reason2 = new Reason("offline", 1);
            offline = reason2;
            Reason reason3 = new Reason("other", 2);
            other = reason3;
            $VALUES = new Reason[]{reason, reason2, reason3};
        }

        public static Reason valueOf(String str) {
            return (Reason) Enum.valueOf(Reason.class, str);
        }

        public static Reason[] values() {
            return (Reason[]) $VALUES.clone();
        }
    }

    public LookupNetworkError(Reason reason, Exception exc) {
        super("network request failed: " + reason, exc);
        this.reason = reason;
    }
}
