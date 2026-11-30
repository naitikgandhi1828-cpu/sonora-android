package com.sonora.player.ui.player;

import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.audio.QueueModel;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class QueueViewKt$$ExternalSyntheticLambda8 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ PlayerController f$0;
    public final /* synthetic */ Function0 f$1;

    public /* synthetic */ QueueViewKt$$ExternalSyntheticLambda8(PlayerController playerController, Function0 function0, int i) {
        this.$r8$classId = i;
        this.f$0 = playerController;
        this.f$1 = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                PlayerController playerController = this.f$0;
                playerController.stop();
                EmptyList emptyList = EmptyList.INSTANCE;
                QueueModel queueModel = playerController.model;
                queueModel.queue = emptyList;
                queueModel.unshuffledQueue = emptyList;
                queueModel.queueSourceName = "";
                queueModel.currentIndex = -1;
                playerController.publishQueue();
                this.f$1.invoke();
                break;
            default:
                if (this.f$0.getCurrentTrack() == null) {
                    this.f$1.invoke();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
