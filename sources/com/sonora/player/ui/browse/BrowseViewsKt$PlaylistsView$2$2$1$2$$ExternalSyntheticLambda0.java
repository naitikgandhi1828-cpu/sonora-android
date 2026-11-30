package com.sonora.player.ui.browse;

import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.Playlist;
import com.sonora.player.tags.ID3TagWriter$$ExternalSyntheticLambda8;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class BrowseViewsKt$PlaylistsView$2$2$1$2$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MediaLibrary f$0;
    public final /* synthetic */ Playlist f$1;

    public /* synthetic */ BrowseViewsKt$PlaylistsView$2$2$1$2$$ExternalSyntheticLambda0(MediaLibrary mediaLibrary, Playlist playlist, int i) {
        this.$r8$classId = i;
        this.f$0 = mediaLibrary;
        this.f$1 = playlist;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                String id = this.f$1.id;
                MediaLibrary mediaLibrary = this.f$0;
                Intrinsics.checkNotNullParameter(id, "id");
                if (CollectionsKt__MutableCollectionsKt.removeAll(mediaLibrary._playlists, new ID3TagWriter$$ExternalSyntheticLambda8(id, 2))) {
                    mediaLibrary.save();
                }
                break;
            default:
                String id2 = this.f$1.id;
                MediaLibrary mediaLibrary2 = this.f$0;
                Intrinsics.checkNotNullParameter(id2, "id");
                if (CollectionsKt__MutableCollectionsKt.removeAll(mediaLibrary2._playlists, new ID3TagWriter$$ExternalSyntheticLambda8(id2, 2))) {
                    mediaLibrary2.save();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
