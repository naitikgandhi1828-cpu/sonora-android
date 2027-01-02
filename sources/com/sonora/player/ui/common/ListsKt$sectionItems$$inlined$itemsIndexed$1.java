package com.sonora.player.ui.common;

import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class ListsKt$sectionItems$$inlined$itemsIndexed$1 extends Lambda implements Function1 {
    public final /* synthetic */ List $items;
    public final /* synthetic */ Function2 $key;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ListsKt$sectionItems$$inlined$itemsIndexed$1(Function2 function2, List list, int i) {
        super(1);
        this.$r8$classId = i;
        this.$key = function2;
        this.$items = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                int intValue = ((Number) obj).intValue();
                return this.$key.invoke(Integer.valueOf(intValue), this.$items.get(intValue));
            default:
                int intValue2 = ((Number) obj).intValue();
                return this.$key.invoke(Integer.valueOf(intValue2), this.$items.get(intValue2));
        }
    }
}
