package com.sonora.player.ui.browse;

import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.library.FolderNode;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class BrowseViewsKt$FolderBrowserView$3$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ PlayerController f$0;
    public final /* synthetic */ FolderNode f$1;

    public /* synthetic */ BrowseViewsKt$FolderBrowserView$3$$ExternalSyntheticLambda1(PlayerController playerController, FolderNode folderNode, int i) {
        this.$r8$classId = i;
        this.f$0 = playerController;
        this.f$1 = folderNode;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                FolderNode folderNode = this.f$1;
                PlayerController.play$default(2, this.f$0, folderNode.name, folderNode.allTrackIds());
                break;
            case 1:
                FolderNode folderNode2 = this.f$1;
                List mutableList = CollectionsKt.toMutableList((Iterable) folderNode2.allTrackIds());
                Collections.shuffle(mutableList);
                PlayerController.play$default(2, this.f$0, folderNode2.name, mutableList);
                break;
            case 2:
                this.f$0.enqueue(this.f$1.allTrackIds(), false);
                break;
            case 3:
                FolderNode folderNode3 = this.f$1;
                PlayerController.play$default(2, this.f$0, folderNode3.name, folderNode3.allTrackIds());
                break;
            default:
                this.f$0.enqueue(this.f$1.allTrackIds(), false);
                break;
        }
        return Unit.INSTANCE;
    }
}
