package androidx.compose.foundation;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.runtime.ComposerImpl;

/* loaded from: classes.dex */
public interface Indication {
    default IndicationInstance rememberUpdatedInstance(InteractionSource interactionSource, ComposerImpl composerImpl) {
        composerImpl.startReplaceGroup(1257603829);
        NoIndicationInstance noIndicationInstance = NoIndicationInstance.INSTANCE;
        composerImpl.end(false);
        return noIndicationInstance;
    }
}
