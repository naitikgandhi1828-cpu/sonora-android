package com.sonora.player.audio;

import coil.size.Dimension;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.Track;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class PlayerController$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ PlayerController f$0;
    public final /* synthetic */ Track f$1;

    public /* synthetic */ PlayerController$$ExternalSyntheticLambda1(PlayerController playerController, Track track, int i) {
        this.$r8$classId = i;
        this.f$0 = playerController;
        this.f$1 = track;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String albumKey;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                QueueModel queueModel = this.f$0.model;
                String albumKey2 = this.f$1.getAlbumKey();
                queueModel.getClass();
                Intrinsics.checkNotNullParameter(albumKey2, "albumKey");
                List list = queueModel.albumCacheFor;
                List list2 = queueModel.queue;
                boolean z = true;
                boolean z2 = false;
                if (list != list2) {
                    queueModel.albumCacheFor = list2;
                    queueModel.albumCacheKey = null;
                    queueModel.albumCacheMixed = false;
                    Iterator it = list2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Track track = (Track) queueModel.track.invoke((String) it.next());
                            if (track != null && (albumKey = track.getAlbumKey()) != null) {
                                String str = queueModel.albumCacheKey;
                                if (str == null) {
                                    queueModel.albumCacheKey = albumKey;
                                } else if (!str.equals(albumKey)) {
                                    queueModel.albumCacheMixed = true;
                                }
                            }
                        }
                    }
                }
                if (!queueModel.albumCacheMixed) {
                    String str2 = queueModel.albumCacheKey;
                    if (str2 != null && !str2.equals(albumKey2)) {
                        z = false;
                    }
                    z2 = z;
                }
                return Boolean.valueOf(z2);
            case 1:
                this.f$0.enqueue(Dimension.listOf(this.f$1.id), true);
                return Unit.INSTANCE;
            case 2:
                this.f$0.enqueue(Dimension.listOf(this.f$1.id), false);
                return Unit.INSTANCE;
            case 3:
                Track currentTrack = this.f$0.getCurrentTrack();
                return Boolean.valueOf(Intrinsics.areEqual(currentTrack != null ? currentTrack.id : null, this.f$1.id));
            default:
                PlayerController playerController = this.f$0;
                Track currentTrack2 = playerController.getCurrentTrack();
                return Boolean.valueOf(Intrinsics.areEqual(currentTrack2 != null ? currentTrack2.id : null, this.f$1.id) && playerController.getPlayingState());
        }
    }
}
