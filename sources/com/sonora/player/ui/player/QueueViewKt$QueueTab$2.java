package com.sonora.player.ui.player;

import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.ui.common.ComponentsKt;
import com.sonora.player.ui.common.SonoraThemeKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import okio.Okio;

/* loaded from: classes.dex */
public final class QueueViewKt$QueueTab$2 implements Function3 {
    public final /* synthetic */ MutableState $editing$delegate;
    public final /* synthetic */ PlayerController $player;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ QueueViewKt$QueueTab$2(PlayerController playerController, MutableState mutableState, int i) {
        this.$r8$classId = i;
        this.$player = playerController;
        this.$editing$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                BoxScope ThemedScaffold = (BoxScope) obj;
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                int intValue = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedScaffold, "$this$ThemedScaffold");
                if ((intValue & 17) == 16 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else if (this.$player.getQueue().isEmpty()) {
                    composerImpl.startReplaceGroup(-509896265);
                    ComponentsKt.EmptyStateView("list.bullet", "Queue is empty", "Play an album, folder or playlist and it will show up here.", SonoraThemeKt.miniPlayerClearance(composerImpl, Modifier.Companion.$$INSTANCE), null, null, composerImpl, 438, 48);
                    composerImpl.end(false);
                } else {
                    composerImpl.startReplaceGroup(-509614289);
                    Okio.QueueList(((Boolean) this.$editing$delegate.getValue()).booleanValue(), false, composerImpl, 48);
                    composerImpl.end(false);
                }
                break;
            default:
                ColumnScopeInstance ThemedSheet = (ColumnScopeInstance) obj;
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                int intValue2 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedSheet, "$this$ThemedSheet");
                if ((intValue2 & 17) == 16 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else if (this.$player.getQueue().isEmpty()) {
                    composerImpl2.startReplaceGroup(-42466694);
                    ComponentsKt.EmptyStateView("list.bullet", "Queue is empty", "Play an album, folder or playlist to fill the queue.", null, null, null, composerImpl2, 438, 56);
                    composerImpl2.end(false);
                } else {
                    composerImpl2.startReplaceGroup(-42258746);
                    Okio.QueueList(((Boolean) this.$editing$delegate.getValue()).booleanValue(), true, composerImpl2, 48);
                    composerImpl2.end(false);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
