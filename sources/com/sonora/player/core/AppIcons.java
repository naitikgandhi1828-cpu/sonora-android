package com.sonora.player.core;

import android.content.ComponentName;
import android.content.Context;
import com.sonora.player.R;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class AppIcons {
    public static final List all = CollectionsKt__CollectionsKt.listOf((Object[]) new AppIcon[]{new AppIcon(R.drawable.appicon_01_light, R.drawable.appicon_01_dark, "01", "Echo S"), new AppIcon(R.drawable.appicon_02_light, R.drawable.appicon_02_dark, "02", "Vinyl"), new AppIcon(R.drawable.appicon_03_light, R.drawable.appicon_03_dark, "03", "Chamber"), new AppIcon(R.drawable.appicon_04_light, R.drawable.appicon_04_dark, "04", "Ripple"), new AppIcon(R.drawable.appicon_05_light, R.drawable.appicon_05_dark, "05", "Pulse Ring"), new AppIcon(R.drawable.appicon_06_light, R.drawable.appicon_06_dark, "06", "Layers"), new AppIcon(R.drawable.appicon_07_light, R.drawable.appicon_07_dark, "07", "Sound Box"), new AppIcon(R.drawable.appicon_08_light, R.drawable.appicon_08_dark, "08", "Sunset EQ"), new AppIcon(R.drawable.appicon_09_light, R.drawable.appicon_09_dark, "09", "Sunrise"), new AppIcon(R.drawable.appicon_10_light, R.drawable.appicon_10_dark, "10", "Dot Wave"), new AppIcon(R.drawable.appicon_11_light, R.drawable.appicon_11_dark, "11", "Woofer"), new AppIcon(R.drawable.appicon_12_light, R.drawable.appicon_12_dark, "12", "Tonearm"), new AppIcon(R.drawable.appicon_c1_light, R.drawable.appicon_c1_dark, "C1", "Double Arch"), new AppIcon(R.drawable.appicon_c2_light, R.drawable.appicon_c2_dark, "C2", "Solid Room"), new AppIcon(R.drawable.appicon_c3_light, R.drawable.appicon_c3_dark, "C3", "Five Bars"), new AppIcon(R.drawable.appicon_c4_light, R.drawable.appicon_c4_dark, "C4", "Note in the Room"), new AppIcon(R.drawable.appicon_c5_light, R.drawable.appicon_c5_dark, "C5", "Doorway Wave"), new AppIcon(R.drawable.appicon_c6_light, R.drawable.appicon_c6_dark, "C6", "Colour Swap"), new AppIcon(R.drawable.appicon_13_light, R.drawable.appicon_13_dark, "13", "Orbit"), new AppIcon(R.drawable.appicon_14_light, R.drawable.appicon_14_dark, "14", "Tuning Fork"), new AppIcon(R.drawable.appicon_15_light, R.drawable.appicon_15_dark, "15", "Echo Hills"), new AppIcon(R.drawable.appicon_16_light, R.drawable.appicon_16_dark, "16", "Music Folder"), new AppIcon(R.drawable.appicon_17_light, R.drawable.appicon_17_dark, "17", "Dial"), new AppIcon(R.drawable.appicon_18_light, R.drawable.appicon_18_dark, "18", "Headphone Arch")});

    public static ComponentName component(Context context, String str, boolean z) {
        return new ComponentName(context.getPackageName(), "com.sonora.player.Launcher_" + str + "_" + (z ? "dark" : "light"));
    }

    public static AppIcon named(String id) {
        Object obj;
        Intrinsics.checkNotNullParameter(id, "id");
        List<AppIcon> list = all;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((AppIcon) obj).id.equals(id)) {
                break;
            }
        }
        r2 = (AppIcon) obj;
        if (r2 == null) {
            for (AppIcon appIcon : list) {
                if (appIcon.id.equals("03")) {
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        return appIcon;
    }
}
