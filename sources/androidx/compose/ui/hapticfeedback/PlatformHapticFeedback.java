package androidx.compose.ui.hapticfeedback;

import androidx.compose.ui.platform.AndroidComposeView;

/* loaded from: classes.dex */
public final class PlatformHapticFeedback implements HapticFeedback {
    public final AndroidComposeView view;

    public PlatformHapticFeedback(AndroidComposeView androidComposeView) {
        this.view = androidComposeView;
    }

    /* renamed from: performHapticFeedback-CdsT49E, reason: not valid java name */
    public final void m398performHapticFeedbackCdsT49E() {
        this.view.performHapticFeedback(9);
    }
}
