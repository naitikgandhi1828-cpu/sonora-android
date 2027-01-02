package androidx.compose.ui.text.platform;

import androidx.compose.ui.draw.DrawResult;
import androidx.emoji2.text.EmojiCompat;

/* loaded from: classes.dex */
public final class EmojiCompatStatus {
    public static final DrawResult delegate;

    static {
        DrawResult drawResult = new DrawResult();
        drawResult.block = EmojiCompat.isConfigured() ? drawResult.getFontLoadState() : null;
        delegate = drawResult;
    }
}
