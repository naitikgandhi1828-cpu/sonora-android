package com.sonora.player.ui.common;

import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class ListsKt$sectionItems$$inlined$itemsIndexed$2 extends Lambda implements Function1 {
    public final /* synthetic */ List $items;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ListsKt$sectionItems$$inlined$itemsIndexed$2(int i, List list) {
        super(1);
        this.$r8$classId = i;
        this.$items = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.$items.get(((Number) obj).intValue());
                return "sectionRow";
            case 1:
                return "playlistRow";
            case 2:
                this.$items.get(((Number) obj).intValue());
                return "plainRow";
            case 3:
                return "track";
            default:
                this.$items.get(((Number) obj).intValue());
                return null;
        }
    }
}
