package com.sonora.player.ui.browse;

import androidx.compose.ui.geometry.Offset;
import com.sonora.player.ui.common.Haptics;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class BrowseViewsKt$TrackListView$4$1$1$5$1$handle$1$1 implements Function1 {
    public static final BrowseViewsKt$TrackListView$4$1$1$5$1$handle$1$1 INSTANCE = new BrowseViewsKt$TrackListView$4$1$1$5$1$handle$1$1();

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j = ((Offset) obj).packedValue;
        Haptics.perform(1);
        return Unit.INSTANCE;
    }
}
