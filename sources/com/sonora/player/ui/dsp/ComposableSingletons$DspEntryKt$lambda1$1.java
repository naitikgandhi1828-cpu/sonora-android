package com.sonora.player.ui.dsp;

import androidx.compose.runtime.ComposerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: com.sonora.player.ui.dsp.ComposableSingletons$DspEntryKt$lambda-1$1, reason: invalid class name */
/* loaded from: classes.dex */
public final class ComposableSingletons$DspEntryKt$lambda1$1 implements Function2 {
    public static final ComposableSingletons$DspEntryKt$lambda1$1 INSTANCE = new ComposableSingletons$DspEntryKt$lambda1$1();

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ComposerImpl composerImpl = (ComposerImpl) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            DSPHomeViewKt.DSPHomeScreen(6, composerImpl, true);
        }
        return Unit.INSTANCE;
    }
}
