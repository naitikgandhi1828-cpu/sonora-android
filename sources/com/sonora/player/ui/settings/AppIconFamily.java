package com.sonora.player.ui.settings;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import com.sonora.player.core.AppIcons;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes.dex */
public final class AppIconFamily {
    public static final List all;
    public final ArrayList choices;
    public final String id;
    public final String title;

    public final class Companion {
        public static final AppIconFamily access$family(Companion companion, String str, String str2, String... strArr) {
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str3 : strArr) {
                arrayList.add(AppIcons.named(str3));
            }
            return new AppIconFamily(str, str2, arrayList);
        }
    }

    static {
        Companion companion = new Companion();
        all = CollectionsKt__CollectionsKt.listOf((Object[]) new AppIconFamily[]{Companion.access$family(companion, "chamber", "Chamber", "03", "C1", "C2", "C3", "C4", "C5", "C6"), Companion.access$family(companion, "first", "First Ideas", "01", "02", "04", "05", "06"), Companion.access$family(companion, "more", "More Ideas", "07", "08", "09", "10", "11", "12"), Companion.access$family(companion, "new", "New Directions", "13", "14", "15", "16", "17", "18")});
    }

    public AppIconFamily(String str, String str2, ArrayList arrayList) {
        this.id = str;
        this.title = str2;
        this.choices = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppIconFamily)) {
            return false;
        }
        AppIconFamily appIconFamily = (AppIconFamily) obj;
        return this.id.equals(appIconFamily.id) && this.title.equals(appIconFamily.title) && this.choices.equals(appIconFamily.choices);
    }

    public final int hashCode() {
        return this.choices.hashCode() + Scale$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.title);
    }

    public final String toString() {
        return "AppIconFamily(id=" + this.id + ", title=" + this.title + ", choices=" + this.choices + ")";
    }
}
