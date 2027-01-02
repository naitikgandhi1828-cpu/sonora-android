package com.sonora.player.ui.browse;

import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.library.FolderRoot;
import com.sonora.player.library.MediaLibrary;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class BrowseViewsKt$$ExternalSyntheticLambda12 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MediaLibrary f$0;
    public final /* synthetic */ FolderRoot f$1;
    public final /* synthetic */ PlayerController f$2;

    public /* synthetic */ BrowseViewsKt$$ExternalSyntheticLambda12(MediaLibrary mediaLibrary, FolderRoot folderRoot, PlayerController playerController, int i) {
        this.$r8$classId = i;
        this.f$0 = mediaLibrary;
        this.f$1 = folderRoot;
        this.f$2 = playerController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.f$0.removeRoot(this.f$1);
                this.f$2.pruneQueue();
                break;
            default:
                this.f$0.removeRoot(this.f$1);
                this.f$2.pruneQueue();
                break;
        }
        return Unit.INSTANCE;
    }
}
