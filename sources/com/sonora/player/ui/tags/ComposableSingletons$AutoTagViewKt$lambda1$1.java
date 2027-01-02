package com.sonora.player.ui.tags;

import androidx.compose.runtime.ComposerImpl;
import com.sonora.player.tags.online.LookupImages;
import com.sonora.player.tags.online.TagLookupError;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationKt;

/* renamed from: com.sonora.player.ui.tags.ComposableSingletons$AutoTagViewKt$lambda-1$1, reason: invalid class name */
/* loaded from: classes.dex */
public final class ComposableSingletons$AutoTagViewKt$lambda1$1 implements Function2 {
    public static final ComposableSingletons$AutoTagViewKt$lambda1$1 INSTANCE = new ComposableSingletons$AutoTagViewKt$lambda1$1();

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ComposerImpl composerImpl = (ComposerImpl) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            int i = TagLookupError.$r8$clinit;
            DurationKt.StatusText(LookupImages.getEmptyQuery().kind.errorDescription, composerImpl, 0);
        }
        return Unit.INSTANCE;
    }
}
