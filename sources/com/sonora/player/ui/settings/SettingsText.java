package com.sonora.player.ui.settings;

import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SettingsText {
    public static final SettingsText INSTANCE = new SettingsText();

    public final class DuplicateSummary {
        public final boolean needsAttention;
        public final String text;

        public DuplicateSummary(String text, boolean z) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.needsAttention = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DuplicateSummary)) {
                return false;
            }
            DuplicateSummary duplicateSummary = (DuplicateSummary) obj;
            return Intrinsics.areEqual(this.text, duplicateSummary.text) && this.needsAttention == duplicateSummary.needsAttention;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.needsAttention) + (this.text.hashCode() * 31);
        }

        public final String toString() {
            return "DuplicateSummary(text=" + this.text + ", needsAttention=" + this.needsAttention + ")";
        }
    }

    public static String wholeSeconds(double d) {
        return String.format(Locale.US, "%.0f s", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
    }
}
