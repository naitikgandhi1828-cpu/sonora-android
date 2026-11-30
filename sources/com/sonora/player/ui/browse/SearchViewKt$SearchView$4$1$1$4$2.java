package com.sonora.player.ui.browse;

import androidx.compose.runtime.ComposerImpl;
import coil.ImageLoaders;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.AlbumGroup;
import com.sonora.player.ui.common.ComponentsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class SearchViewKt$SearchView$4$1$1$4$2 implements Function2 {
    public final /* synthetic */ AlbumGroup $album;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ SearchViewKt$SearchView$4$1$1$4$2(AlbumGroup albumGroup, int i) {
        this.$r8$classId = i;
        this.$album = albumGroup;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ComposerImpl composerImpl = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    ComponentsKt.m686ArtworkView1yyLQnY(42, 6, 3456, 50, composerImpl, null, this.$album.artworkKey, null, false);
                }
                break;
            case 1:
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    ImageLoaders.AlbumDetailView(this.$album, composerImpl2, 8);
                }
                break;
            case 2:
                ComposerImpl composerImpl3 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    ImageLoaders.AlbumDetailView(this.$album, composerImpl3, 8);
                }
                break;
            case 3:
                ComposerImpl composerImpl4 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl4.getSkipping()) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    ComponentsKt.m686ArtworkView1yyLQnY(52, 7, 3456, 50, composerImpl4, null, this.$album.artworkKey, null, false);
                }
                break;
            case 4:
                ComposerImpl composerImpl5 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl5.getSkipping()) {
                    composerImpl5.skipToGroupEnd();
                } else {
                    ImageLoaders.AlbumDetailView(this.$album, composerImpl5, 0);
                }
                break;
            default:
                ComposerImpl composerImpl6 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl6.getSkipping()) {
                    composerImpl6.skipToGroupEnd();
                } else {
                    ImageLoaders.AlbumDetailView(this.$album, composerImpl6, 0);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
