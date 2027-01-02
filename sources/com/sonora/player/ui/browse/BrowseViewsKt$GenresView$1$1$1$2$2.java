package com.sonora.player.ui.browse;

import androidx.compose.runtime.ComposerImpl;
import coil.ImageLoaders;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.GenreGroup;
import com.sonora.player.ui.common.ComponentsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class BrowseViewsKt$GenresView$1$1$1$2$2 implements Function2 {
    public final /* synthetic */ GenreGroup $genre;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ BrowseViewsKt$GenresView$1$1$1$2$2(GenreGroup genreGroup, int i) {
        this.$r8$classId = i;
        this.$genre = genreGroup;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ComposerImpl composerImpl = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    ComponentsKt.m686ArtworkView1yyLQnY(46, 8, 3456, 50, composerImpl, null, this.$genre.artworkKey, null, false);
                }
                break;
            default:
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    GenreGroup genreGroup = this.$genre;
                    ImageLoaders.TrackListView(genreGroup.name, genreGroup.trackIds, false, null, false, composerImpl2, 0, 28);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
