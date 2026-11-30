package com.sonora.player.ui.common;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.enums.EnumEntriesList;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MenuBuilder {
    public final ArrayList entries = new ArrayList();

    public static void item$default(MenuBuilder menuBuilder, String label, String str, boolean z, boolean z2, boolean z3, Function0 onClick, int i) {
        if ((i & 2) != 0) {
            str = null;
        }
        String str2 = str;
        boolean z4 = (i & 4) != 0 ? false : z;
        if ((i & 8) != 0) {
            z2 = true;
        }
        boolean z5 = z2;
        boolean z6 = (i & 16) != 0 ? false : z3;
        menuBuilder.getClass();
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        menuBuilder.entries.add(new MenuItem(label, str2, z4, z5, z6, onClick));
    }

    public static void submenu$default(MenuBuilder menuBuilder, String str, Function1 function1) {
        menuBuilder.getClass();
        menuBuilder.entries.add(new MenuSubmenu(str, null, CloseableKt.buildMenu(function1)));
    }

    public static void toggle$default(MenuBuilder menuBuilder, String str, boolean z, Function1 function1) {
        menuBuilder.getClass();
        menuBuilder.entries.add(new MenuItem(str, null, z, new MenuBuilder$$ExternalSyntheticLambda0(0, function1, z), 12));
    }

    public final void divider() {
        ArrayList arrayList = this.entries;
        if (arrayList.isEmpty()) {
            return;
        }
        Object last = CollectionsKt.last(arrayList);
        MenuDivider menuDivider = MenuDivider.INSTANCE;
        if (Intrinsics.areEqual(last, menuDivider)) {
            return;
        }
        arrayList.add(menuDivider);
    }

    public final void picker(String str, EnumEntriesList options, Enum r17, boolean z, String str2, Function1 optionIcon, Function1 optionLabel, Function1 function1) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(optionIcon, "optionIcon");
        Intrinsics.checkNotNullParameter(optionLabel, "optionLabel");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(options, 10));
        for (Object obj : options) {
            arrayList.add(new MenuItem((String) optionLabel.invoke(obj), (String) optionIcon.invoke(obj), Intrinsics.areEqual(obj, r17), new MenuBuilder$$ExternalSyntheticLambda1(function1, obj, 0), 12));
        }
        this.entries.add(z ? new MenuSubmenu(str, str2, arrayList) : new MenuSection(str.length() == 0 ? null : str, arrayList));
    }
}
