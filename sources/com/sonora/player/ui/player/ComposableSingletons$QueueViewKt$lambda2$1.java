package com.sonora.player.ui.player;

import androidx.compose.foundation.lazy.LazyItemScopeImpl;
import androidx.compose.runtime.ComposerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import okio.Okio;

/* renamed from: com.sonora.player.ui.player.ComposableSingletons$QueueViewKt$lambda-2$1, reason: invalid class name */
/* loaded from: classes.dex */
public final class ComposableSingletons$QueueViewKt$lambda2$1 implements Function3 {
    public static final ComposableSingletons$QueueViewKt$lambda2$1 INSTANCE = new ComposableSingletons$QueueViewKt$lambda2$1();

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        LazyItemScopeImpl stickyHeader = (LazyItemScopeImpl) obj;
        ComposerImpl composerImpl = (ComposerImpl) obj2;
        int intValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(stickyHeader, "$this$stickyHeader");
        if ((intValue & 17) == 16 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Okio.QueueHeader(0, composerImpl);
        }
        return Unit.INSTANCE;
    }
}
