package com.sonora.player.ui.player;

import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.App;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.ui.common.Haptics;
import com.sonora.player.ui.settings.SettingsEntryKt$SettingsView$4$1$1;
import java.text.DateFormat;
import java.util.Date;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final /* synthetic */ class QueueViewKt$$ExternalSyntheticLambda9 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ PlayerController f$0;
    public final /* synthetic */ MediaLibrary f$1;

    public /* synthetic */ QueueViewKt$$ExternalSyntheticLambda9(PlayerController playerController, MediaLibrary mediaLibrary, int i) {
        this.$r8$classId = i;
        this.f$0 = playerController;
        this.f$1 = mediaLibrary;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                List queue = this.f$0.getQueue();
                String format = DateFormat.getDateTimeInstance(2, 3).format(new Date(System.currentTimeMillis()));
                Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                this.f$1.createPlaylist("Queue ".concat(format), queue);
                Haptics.success();
                break;
            case 1:
                PlayerController.play$default(2, this.f$0, "Recently Added", this.f$1.recentlyAddedIds(100));
                Haptics.perform(1);
                break;
            default:
                JobKt.launch$default(App.scope, null, null, new SettingsEntryKt$SettingsView$4$1$1(this.f$1, this.f$0, null), 3);
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ QueueViewKt$$ExternalSyntheticLambda9(MediaLibrary mediaLibrary, PlayerController playerController) {
        this.$r8$classId = 2;
        this.f$1 = mediaLibrary;
        this.f$0 = playerController;
    }
}
