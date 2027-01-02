package com.sonora.player.ui.player;

import coil.size.Dimension;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.ui.common.Haptics;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class QueueViewKt$QueueList$2$1$1$3$1$1$1$1 implements Function0 {
    public final /* synthetic */ int $index;
    public final /* synthetic */ PlayerController $player;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ QueueViewKt$QueueList$2$1$1$3$1$1$1$1(PlayerController playerController, int i, int i2) {
        this.$r8$classId = i2;
        this.$player = playerController;
        this.$index = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.$player.removeFromQueue(Dimension.listOf(Integer.valueOf(this.$index)));
                break;
            case 1:
                this.$player.removeFromQueue(Dimension.listOf(Integer.valueOf(this.$index)));
                break;
            default:
                this.$player.jump(this.$index);
                Haptics.perform(1);
                break;
        }
        return Unit.INSTANCE;
    }
}
