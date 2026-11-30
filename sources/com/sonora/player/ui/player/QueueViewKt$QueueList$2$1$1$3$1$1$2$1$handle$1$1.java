package com.sonora.player.ui.player;

import androidx.compose.ui.geometry.Offset;
import com.sonora.player.ui.common.Haptics;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class QueueViewKt$QueueList$2$1$1$3$1$1$2$1$handle$1$1 implements Function1 {
    public static final QueueViewKt$QueueList$2$1$1$3$1$1$2$1$handle$1$1 INSTANCE = new QueueViewKt$QueueList$2$1$1$3$1$1$2$1$handle$1$1();

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j = ((Offset) obj).packedValue;
        Haptics.perform(1);
        return Unit.INSTANCE;
    }
}
