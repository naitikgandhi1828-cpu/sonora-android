package com.sonora.player.ui.browse;

import androidx.compose.runtime.ComposerImpl;
import coil.ImageLoaders;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.Playlist;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class BrowseViewsKt$PlaylistsView$2$2$1$2$2$3 implements Function2 {
    public final /* synthetic */ Playlist $playlist;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ BrowseViewsKt$PlaylistsView$2$2$1$2$2$3(Playlist playlist, int i) {
        this.$r8$classId = i;
        this.$playlist = playlist;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ComposerImpl composerImpl = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    ImageLoaders.RowSymbol(this.$playlist.importedFrom == null ? "music.note.list" : "doc.text", composerImpl, 0);
                }
                break;
            default:
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    Playlist playlist = this.$playlist;
                    ImageLoaders.TrackListView(playlist.name, playlist.trackIds, false, playlist.id, false, composerImpl2, 0, 20);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
