package com.sonora.player.ui.common;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import coil.util.Collections;
import coil.util.Contexts;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public final class Theme {
    public static final Companion Companion;
    public static final List all;
    public static final Theme ember;
    public final long accent;
    public final long accentSecondary;
    public final long background;
    public final String id;
    public final boolean isDark;
    public final String name;
    public final long separator;
    public final long surface;
    public final long surfaceElevated;
    public final long textPrimary;
    public final long textSecondary;

    public final class Companion {
        public static final Theme access$resolve(String str, String str2) {
            Companion companion = Theme.Companion;
            Theme named = named(str);
            int i = Color.$r8$clinit;
            Color fromHex = Contexts.fromHex(str2);
            if (fromHex == null) {
                return named;
            }
            named.getClass();
            long j = fromHex.value;
            float[] m668toHsb8_81llA = Contexts.m668toHsb8_81llA(j);
            long hsb$default = Contexts.hsb$default((m668toHsb8_81llA[0] + 0.06f) % 1.0f, m668toHsb8_81llA[1], Math.max(0.25f, m668toHsb8_81llA[2] * 0.82f));
            return new Theme(named.id, named.name, j, hsb$default, named.background, named.surface, named.surfaceElevated, named.textPrimary, named.textSecondary, named.separator, named.isDark);
        }

        public static Theme named(String id) {
            Object obj;
            Intrinsics.checkNotNullParameter(id, "id");
            Iterator it = Theme.all.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((Theme) obj).id.equals(id)) {
                    break;
                }
            }
            Theme theme = (Theme) obj;
            return theme == null ? Theme.ember : theme;
        }

        /* renamed from: rgb-wmQWz5c$default, reason: not valid java name */
        public static long m697rgbwmQWz5c$default(Companion companion, int i, int i2, int i3) {
            return ColorKt.Color(Collections.coerceIn(i, 0, 255), Collections.coerceIn(i2, 0, 255), Collections.coerceIn(i3, 0, 255), MathKt.roundToInt(Collections.coerceIn(1.0d, 0.0d, 1.0d) * 255));
        }
    }

    static {
        Companion companion = new Companion();
        Companion = companion;
        Theme theme = new Theme("ember", "Ember", Companion.m697rgbwmQWz5c$default(companion, 255, 135, 76), Companion.m697rgbwmQWz5c$default(companion, 233, 69, 96), Companion.m697rgbwmQWz5c$default(companion, 13, 13, 17), Companion.m697rgbwmQWz5c$default(companion, 23, 23, 29), Companion.m697rgbwmQWz5c$default(companion, 33, 33, 41), Companion.m697rgbwmQWz5c$default(companion, 245, 245, 248), Companion.m697rgbwmQWz5c$default(companion, 150, 150, 162), Companion.m697rgbwmQWz5c$default(companion, 48, 48, 58), true);
        ember = theme;
        all = CollectionsKt__CollectionsKt.listOf((Object[]) new Theme[]{theme, new Theme("midnight", "Midnight", Companion.m697rgbwmQWz5c$default(companion, 94, 158, 255), Companion.m697rgbwmQWz5c$default(companion, 140, 108, 255), Companion.m697rgbwmQWz5c$default(companion, 10, 12, 20), Companion.m697rgbwmQWz5c$default(companion, 19, 22, 34), Companion.m697rgbwmQWz5c$default(companion, 29, 33, 48), Companion.m697rgbwmQWz5c$default(companion, 238, 242, 252), Companion.m697rgbwmQWz5c$default(companion, 138, 148, 172), Companion.m697rgbwmQWz5c$default(companion, 42, 48, 66), true), new Theme("forest", "Forest", Companion.m697rgbwmQWz5c$default(companion, 76, 217, 148), Companion.m697rgbwmQWz5c$default(companion, 46, 170, 190), Companion.m697rgbwmQWz5c$default(companion, 10, 17, 15), Companion.m697rgbwmQWz5c$default(companion, 18, 28, 25), Companion.m697rgbwmQWz5c$default(companion, 27, 40, 36), Companion.m697rgbwmQWz5c$default(companion, 236, 246, 241), Companion.m697rgbwmQWz5c$default(companion, 134, 158, 149), Companion.m697rgbwmQWz5c$default(companion, 40, 58, 52), true), new Theme("vinyl", "Vinyl", Companion.m697rgbwmQWz5c$default(companion, 214, 178, 106), Companion.m697rgbwmQWz5c$default(companion, 178, 122, 74), Companion.m697rgbwmQWz5c$default(companion, 18, 15, 13), Companion.m697rgbwmQWz5c$default(companion, 28, 24, 21), Companion.m697rgbwmQWz5c$default(companion, 40, 34, 29), Companion.m697rgbwmQWz5c$default(companion, 246, 240, 231), Companion.m697rgbwmQWz5c$default(companion, 158, 146, 130), Companion.m697rgbwmQWz5c$default(companion, 56, 48, 41), true), new Theme("neon", "Neon", Companion.m697rgbwmQWz5c$default(companion, 255, 68, 173), Companion.m697rgbwmQWz5c$default(companion, 74, 224, 255), Companion.m697rgbwmQWz5c$default(companion, 9, 8, 16), Companion.m697rgbwmQWz5c$default(companion, 19, 17, 32), Companion.m697rgbwmQWz5c$default(companion, 30, 26, 48), Companion.m697rgbwmQWz5c$default(companion, 244, 240, 255), Companion.m697rgbwmQWz5c$default(companion, 146, 138, 176), Companion.m697rgbwmQWz5c$default(companion, 48, 42, 72), true), new Theme("ocean", "Ocean", Companion.m697rgbwmQWz5c$default(companion, 38, 198, 218), Companion.m697rgbwmQWz5c$default(companion, 41, 121, 255), Companion.m697rgbwmQWz5c$default(companion, 7, 16, 22), Companion.m697rgbwmQWz5c$default(companion, 13, 27, 36), Companion.m697rgbwmQWz5c$default(companion, 21, 39, 51), Companion.m697rgbwmQWz5c$default(companion, 232, 246, 250), Companion.m697rgbwmQWz5c$default(companion, 128, 156, 168), Companion.m697rgbwmQWz5c$default(companion, 34, 56, 70), true), new Theme("sunset", "Sunset", Companion.m697rgbwmQWz5c$default(companion, 255, 112, 67), Companion.m697rgbwmQWz5c$default(companion, 171, 71, 188), Companion.m697rgbwmQWz5c$default(companion, 20, 11, 18), Companion.m697rgbwmQWz5c$default(companion, 32, 19, 29), Companion.m697rgbwmQWz5c$default(companion, 45, 28, 41), Companion.m697rgbwmQWz5c$default(companion, 252, 240, 244), Companion.m697rgbwmQWz5c$default(companion, 170, 140, 155), Companion.m697rgbwmQWz5c$default(companion, 62, 40, 55), true), new Theme("crimson", "Crimson", Companion.m697rgbwmQWz5c$default(companion, 239, 58, 72), Companion.m697rgbwmQWz5c$default(companion, 176, 30, 66), Companion.m697rgbwmQWz5c$default(companion, 14, 9, 10), Companion.m697rgbwmQWz5c$default(companion, 26, 17, 19), Companion.m697rgbwmQWz5c$default(companion, 38, 25, 28), Companion.m697rgbwmQWz5c$default(companion, 248, 238, 239), Companion.m697rgbwmQWz5c$default(companion, 160, 136, 140), Companion.m697rgbwmQWz5c$default(companion, 56, 38, 42), true), new Theme("aurora", "Aurora", Companion.m697rgbwmQWz5c$default(companion, 102, 230, 170), Companion.m697rgbwmQWz5c$default(companion, 150, 110, 255), Companion.m697rgbwmQWz5c$default(companion, 8, 12, 20), Companion.m697rgbwmQWz5c$default(companion, 16, 22, 34), Companion.m697rgbwmQWz5c$default(companion, 25, 33, 49), Companion.m697rgbwmQWz5c$default(companion, 236, 244, 250), Companion.m697rgbwmQWz5c$default(companion, 134, 150, 170), Companion.m697rgbwmQWz5c$default(companion, 38, 48, 68), true), new Theme("lavender", "Lavender", Companion.m697rgbwmQWz5c$default(companion, 178, 140, 255), Companion.m697rgbwmQWz5c$default(companion, 255, 128, 200), Companion.m697rgbwmQWz5c$default(companion, 15, 11, 22), Companion.m697rgbwmQWz5c$default(companion, 25, 20, 36), Companion.m697rgbwmQWz5c$default(companion, 36, 29, 51), Companion.m697rgbwmQWz5c$default(companion, 244, 238, 252), Companion.m697rgbwmQWz5c$default(companion, 152, 140, 176), Companion.m697rgbwmQWz5c$default(companion, 52, 43, 72), true), new Theme("gold", "Gold", Companion.m697rgbwmQWz5c$default(companion, 232, 190, 92), Companion.m697rgbwmQWz5c$default(companion, 196, 140, 52), Companion.m697rgbwmQWz5c$default(companion, 8, 8, 8), Companion.m697rgbwmQWz5c$default(companion, 20, 19, 17), Companion.m697rgbwmQWz5c$default(companion, 31, 29, 25), Companion.m697rgbwmQWz5c$default(companion, 246, 242, 232), Companion.m697rgbwmQWz5c$default(companion, 156, 148, 130), Companion.m697rgbwmQWz5c$default(companion, 48, 45, 38), true), new Theme("coffee", "Coffee", Companion.m697rgbwmQWz5c$default(companion, 200, 145, 100), Companion.m697rgbwmQWz5c$default(companion, 150, 95, 65), Companion.m697rgbwmQWz5c$default(companion, 22, 16, 13), Companion.m697rgbwmQWz5c$default(companion, 33, 25, 21), Companion.m697rgbwmQWz5c$default(companion, 46, 35, 29), Companion.m697rgbwmQWz5c$default(companion, 245, 236, 228), Companion.m697rgbwmQWz5c$default(companion, 164, 146, 132), Companion.m697rgbwmQWz5c$default(companion, 64, 50, 42), true), new Theme("oled", "OLED Black", Companion.m697rgbwmQWz5c$default(companion, 10, 132, 255), Companion.m697rgbwmQWz5c$default(companion, 94, 92, 230), Companion.m697rgbwmQWz5c$default(companion, 0, 0, 0), Companion.m697rgbwmQWz5c$default(companion, 14, 14, 16), Companion.m697rgbwmQWz5c$default(companion, 24, 24, 27), Companion.m697rgbwmQWz5c$default(companion, 255, 255, 255), Companion.m697rgbwmQWz5c$default(companion, 142, 142, 150), Companion.m697rgbwmQWz5c$default(companion, 38, 38, 42), true), new Theme("paper", "Paper", Companion.m697rgbwmQWz5c$default(companion, 200, 82, 54), Companion.m697rgbwmQWz5c$default(companion, 150, 96, 60), Companion.m697rgbwmQWz5c$default(companion, 248, 245, 240), Companion.m697rgbwmQWz5c$default(companion, 255, 253, 250), Companion.m697rgbwmQWz5c$default(companion, 240, 235, 227), Companion.m697rgbwmQWz5c$default(companion, 28, 26, 24), Companion.m697rgbwmQWz5c$default(companion, 112, 106, 98), Companion.m697rgbwmQWz5c$default(companion, 219, 212, 202), false), new Theme("slate", "Slate", Companion.m697rgbwmQWz5c$default(companion, 88, 110, 140), Companion.m697rgbwmQWz5c$default(companion, 120, 148, 176), Companion.m697rgbwmQWz5c$default(companion, 240, 242, 245), Companion.m697rgbwmQWz5c$default(companion, 252, 253, 255), Companion.m697rgbwmQWz5c$default(companion, 232, 236, 242), Companion.m697rgbwmQWz5c$default(companion, 24, 28, 34), Companion.m697rgbwmQWz5c$default(companion, 104, 114, 128), Companion.m697rgbwmQWz5c$default(companion, 212, 218, 226), false), new Theme("sakura", "Sakura", Companion.m697rgbwmQWz5c$default(companion, 214, 70, 128), Companion.m697rgbwmQWz5c$default(companion, 236, 120, 150), Companion.m697rgbwmQWz5c$default(companion, 253, 244, 247), Companion.m697rgbwmQWz5c$default(companion, 255, 251, 252), Companion.m697rgbwmQWz5c$default(companion, 246, 232, 238), Companion.m697rgbwmQWz5c$default(companion, 40, 22, 30), Companion.m697rgbwmQWz5c$default(companion, 128, 98, 110), Companion.m697rgbwmQWz5c$default(companion, 236, 214, 223), false), new Theme("mint", "Mint", Companion.m697rgbwmQWz5c$default(companion, 0, 150, 120), Companion.m697rgbwmQWz5c$default(companion, 40, 170, 180), Companion.m697rgbwmQWz5c$default(companion, 240, 249, 246), Companion.m697rgbwmQWz5c$default(companion, 251, 255, 253), Companion.m697rgbwmQWz5c$default(companion, 226, 241, 236), Companion.m697rgbwmQWz5c$default(companion, 18, 36, 31), Companion.m697rgbwmQWz5c$default(companion, 92, 118, 110), Companion.m697rgbwmQWz5c$default(companion, 204, 226, 219), false), new Theme("sky", "Sky", Companion.m697rgbwmQWz5c$default(companion, 30, 120, 220), Companion.m697rgbwmQWz5c$default(companion, 80, 170, 240), Companion.m697rgbwmQWz5c$default(companion, 240, 246, 253), Companion.m697rgbwmQWz5c$default(companion, 252, 254, 255), Companion.m697rgbwmQWz5c$default(companion, 226, 236, 248), Companion.m697rgbwmQWz5c$default(companion, 18, 28, 44), Companion.m697rgbwmQWz5c$default(companion, 96, 112, 136), Companion.m697rgbwmQWz5c$default(companion, 206, 220, 238), false), new Theme("sand", "Sand", Companion.m697rgbwmQWz5c$default(companion, 176, 120, 40), Companion.m697rgbwmQWz5c$default(companion, 200, 150, 80), Companion.m697rgbwmQWz5c$default(companion, 247, 241, 228), Companion.m697rgbwmQWz5c$default(companion, 253, 250, 242), Companion.m697rgbwmQWz5c$default(companion, 238, 229, 210), Companion.m697rgbwmQWz5c$default(companion, 40, 32, 20), Companion.m697rgbwmQWz5c$default(companion, 120, 108, 88), Companion.m697rgbwmQWz5c$default(companion, 224, 212, 188), false)});
    }

    public Theme(String str, String str2, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, boolean z) {
        this.id = str;
        this.name = str2;
        this.accent = j;
        this.accentSecondary = j2;
        this.background = j3;
        this.surface = j4;
        this.surfaceElevated = j5;
        this.textPrimary = j6;
        this.textSecondary = j7;
        this.separator = j8;
        this.isDark = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Theme)) {
            return false;
        }
        Theme theme = (Theme) obj;
        return Intrinsics.areEqual(this.id, theme.id) && Intrinsics.areEqual(this.name, theme.name) && Color.m314equalsimpl0(this.accent, theme.accent) && Color.m314equalsimpl0(this.accentSecondary, theme.accentSecondary) && Color.m314equalsimpl0(this.background, theme.background) && Color.m314equalsimpl0(this.surface, theme.surface) && Color.m314equalsimpl0(this.surfaceElevated, theme.surfaceElevated) && Color.m314equalsimpl0(this.textPrimary, theme.textPrimary) && Color.m314equalsimpl0(this.textSecondary, theme.textSecondary) && Color.m314equalsimpl0(this.separator, theme.separator) && this.isDark == theme.isDark;
    }

    public final int hashCode() {
        int m = Scale$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.name);
        int i = Color.$r8$clinit;
        return Boolean.hashCode(this.isDark) + Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(m, 31, this.accent), 31, this.accentSecondary), 31, this.background), 31, this.surface), 31, this.surfaceElevated), 31, this.textPrimary), 31, this.textSecondary), 31, this.separator);
    }

    public final String toString() {
        return "Theme(id=" + this.id + ", name=" + this.name + ", accent=" + Color.m320toStringimpl(this.accent) + ", accentSecondary=" + Color.m320toStringimpl(this.accentSecondary) + ", background=" + Color.m320toStringimpl(this.background) + ", surface=" + Color.m320toStringimpl(this.surface) + ", surfaceElevated=" + Color.m320toStringimpl(this.surfaceElevated) + ", textPrimary=" + Color.m320toStringimpl(this.textPrimary) + ", textSecondary=" + Color.m320toStringimpl(this.textSecondary) + ", separator=" + Color.m320toStringimpl(this.separator) + ", isDark=" + this.isDark + ")";
    }
}
