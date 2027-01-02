package com.sonora.player.ui.browse;

import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import coil.ImageLoaders;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.AlbumGroup;
import com.sonora.player.library.ArtistGroup;
import com.sonora.player.library.GenreGroup;
import com.sonora.player.ui.browse.SearchViewKt$SearchView$4$1$1$2;
import com.sonora.player.ui.common.ComponentsKt;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.nav.Navigator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class SearchViewKt$SearchView$4$1$1$2 implements Function4 {
    public final /* synthetic */ Navigator $nav;
    public final /* synthetic */ int $r8$classId;

    /* renamed from: com.sonora.player.ui.browse.SearchViewKt$SearchView$4$1$1$2$2, reason: invalid class name */
    public final class AnonymousClass2 implements Function2 {
        public final /* synthetic */ ArtistGroup $artist;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass2(ArtistGroup artistGroup, int i) {
            this.$r8$classId = i;
            this.$artist = artistGroup;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    ComposerImpl composerImpl = (ComposerImpl) obj;
                    if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                    } else {
                        ComponentsKt.m686ArtworkView1yyLQnY(42, 21, 3456, 50, composerImpl, null, this.$artist.artworkKey, null, false);
                    }
                    break;
                case 1:
                    ComposerImpl composerImpl2 = (ComposerImpl) obj;
                    if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    } else {
                        ArtistGroup artistGroup = this.$artist;
                        ImageLoaders.TrackListView(artistGroup.name, artistGroup.trackIds, true, null, false, composerImpl2, 384, 24);
                    }
                    break;
                case 2:
                    ComposerImpl composerImpl3 = (ComposerImpl) obj;
                    if ((((Number) obj2).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                        composerImpl3.skipToGroupEnd();
                    } else {
                        ComponentsKt.m686ArtworkView1yyLQnY(46, 23, 3456, 50, composerImpl3, null, this.$artist.artworkKey, null, false);
                    }
                    break;
                default:
                    ComposerImpl composerImpl4 = (ComposerImpl) obj;
                    if ((((Number) obj2).intValue() & 3) == 2 && composerImpl4.getSkipping()) {
                        composerImpl4.skipToGroupEnd();
                    } else {
                        ArtistGroup artistGroup2 = this.$artist;
                        ImageLoaders.TrackListView(artistGroup2.name, artistGroup2.trackIds, true, null, false, composerImpl4, 384, 24);
                    }
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    public /* synthetic */ SearchViewKt$SearchView$4$1$1$2(Navigator navigator, int i) {
        this.$r8$classId = i;
        this.$nav = navigator;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Number) obj).intValue();
                final ArtistGroup artist = (ArtistGroup) obj2;
                ComposerImpl composerImpl = (ComposerImpl) obj3;
                ((Number) obj4).intValue();
                Intrinsics.checkNotNullParameter(artist, "artist");
                composerImpl.startReplaceGroup(1170357903);
                final Navigator navigator = this.$nav;
                boolean changedInstance = composerImpl.changedInstance(navigator) | composerImpl.changedInstance(artist);
                Object rememberedValue = composerImpl.rememberedValue();
                if (changedInstance || rememberedValue == Composer$Companion.Empty) {
                    final int i = 0;
                    rememberedValue = new Function0() { // from class: com.sonora.player.ui.browse.SearchViewKt$SearchView$4$1$1$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (i) {
                                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                    navigator.push(new ComposableLambdaImpl(1268519858, new SearchViewKt$SearchView$4$1$1$2.AnonymousClass2(artist, 3), true));
                                    break;
                                default:
                                    navigator.push(new ComposableLambdaImpl(1460614659, new SearchViewKt$SearchView$4$1$1$2.AnonymousClass2(artist, 1), true));
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    composerImpl.updateRememberedValue(rememberedValue);
                }
                composerImpl.end(false);
                ImageLoaders.LinkRow(artist.name, null, (Function0) rememberedValue, null, null, null, ThreadMap_jvmKt.rememberComposableLambda(-1190322603, new AnonymousClass2(artist, 0), composerImpl), composerImpl, 1572912, 56);
                break;
            case 1:
                ((Number) obj).intValue();
                AlbumGroup album = (AlbumGroup) obj2;
                ComposerImpl composerImpl2 = (ComposerImpl) obj3;
                int intValue = ((Number) obj4).intValue();
                Intrinsics.checkNotNullParameter(album, "album");
                if ((intValue & 48) == 0) {
                    intValue |= (intValue & 64) == 0 ? composerImpl2.changed(album) : composerImpl2.changedInstance(album) ? 32 : 16;
                }
                if ((intValue & 145) == 144 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    String str = album.artist + " · " + album.trackIds.size() + " tracks";
                    composerImpl2.startReplaceGroup(518230414);
                    Navigator navigator2 = this.$nav;
                    boolean changedInstance2 = ((intValue & 112) == 32 || ((intValue & 64) != 0 && composerImpl2.changedInstance(album))) | composerImpl2.changedInstance(navigator2);
                    Object rememberedValue2 = composerImpl2.rememberedValue();
                    if (changedInstance2 || rememberedValue2 == Composer$Companion.Empty) {
                        rememberedValue2 = new SearchViewKt$SearchView$4$1$1$4$$ExternalSyntheticLambda0(navigator2, album, 1);
                        composerImpl2.updateRememberedValue(rememberedValue2);
                    }
                    composerImpl2.end(false);
                    ImageLoaders.LinkRow(album.title, str, (Function0) rememberedValue2, null, null, null, ThreadMap_jvmKt.rememberComposableLambda(-804125190, new SearchViewKt$SearchView$4$1$1$4$2(album, 3), composerImpl2), composerImpl2, 1572864, 56);
                }
                break;
            case 2:
                ((Number) obj).intValue();
                final ArtistGroup artist2 = (ArtistGroup) obj2;
                ComposerImpl composerImpl3 = (ComposerImpl) obj3;
                int intValue2 = ((Number) obj4).intValue();
                Intrinsics.checkNotNullParameter(artist2, "artist");
                if ((intValue2 & 48) == 0) {
                    intValue2 |= (intValue2 & 64) == 0 ? composerImpl3.changed(artist2) : composerImpl3.changedInstance(artist2) ? 32 : 16;
                }
                if ((intValue2 & 145) == 144 && composerImpl3.getSkipping()) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    boolean z = true;
                    int i2 = artist2.albumCount;
                    String str2 = i2 == 1 ? "" : "s";
                    String str3 = i2 + " album" + str2 + " · " + artist2.trackIds.size() + " tracks";
                    composerImpl3.startReplaceGroup(-1967820561);
                    final Navigator navigator3 = this.$nav;
                    boolean changedInstance3 = composerImpl3.changedInstance(navigator3);
                    if ((intValue2 & 112) != 32 && ((intValue2 & 64) == 0 || !composerImpl3.changedInstance(artist2))) {
                        z = false;
                    }
                    boolean z2 = changedInstance3 | z;
                    Object rememberedValue3 = composerImpl3.rememberedValue();
                    if (z2 || rememberedValue3 == Composer$Companion.Empty) {
                        final int i3 = 1;
                        rememberedValue3 = new Function0() { // from class: com.sonora.player.ui.browse.SearchViewKt$SearchView$4$1$1$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                switch (i3) {
                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                        navigator3.push(new ComposableLambdaImpl(1268519858, new SearchViewKt$SearchView$4$1$1$2.AnonymousClass2(artist2, 3), true));
                                        break;
                                    default:
                                        navigator3.push(new ComposableLambdaImpl(1460614659, new SearchViewKt$SearchView$4$1$1$2.AnonymousClass2(artist2, 1), true));
                                        break;
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        composerImpl3.updateRememberedValue(rememberedValue3);
                    }
                    composerImpl3.end(false);
                    ImageLoaders.LinkRow(artist2.name, str3, (Function0) rememberedValue3, null, null, null, ThreadMap_jvmKt.rememberComposableLambda(983019558, new AnonymousClass2(artist2, 2), composerImpl3), composerImpl3, 1572864, 56);
                }
                break;
            case 3:
                ((Number) obj).intValue();
                GenreGroup genre = (GenreGroup) obj2;
                ComposerImpl composerImpl4 = (ComposerImpl) obj3;
                int intValue3 = ((Number) obj4).intValue();
                Intrinsics.checkNotNullParameter(genre, "genre");
                if ((intValue3 & 48) == 0) {
                    intValue3 |= (intValue3 & 64) == 0 ? composerImpl4.changed(genre) : composerImpl4.changedInstance(genre) ? 32 : 16;
                }
                if ((intValue3 & 145) == 144 && composerImpl4.getSkipping()) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    String m = ErrorCode$EnumUnboxingLocalUtility.m(" tracks", genre.trackIds.size());
                    composerImpl4.startReplaceGroup(-290230304);
                    Navigator navigator4 = this.$nav;
                    boolean changedInstance4 = ((intValue3 & 112) == 32 || ((intValue3 & 64) != 0 && composerImpl4.changedInstance(genre))) | composerImpl4.changedInstance(navigator4);
                    Object rememberedValue4 = composerImpl4.rememberedValue();
                    if (changedInstance4 || rememberedValue4 == Composer$Companion.Empty) {
                        rememberedValue4 = new MenusKt$$ExternalSyntheticLambda0(navigator4, 8, genre);
                        composerImpl4.updateRememberedValue(rememberedValue4);
                    }
                    composerImpl4.end(false);
                    ImageLoaders.LinkRow(genre.name, m, (Function0) rememberedValue4, null, null, null, ThreadMap_jvmKt.rememberComposableLambda(-701086250, new BrowseViewsKt$GenresView$1$1$1$2$2(genre, 0), composerImpl4), composerImpl4, 1572864, 56);
                }
                break;
            default:
                ((Number) obj).intValue();
                AlbumGroup album2 = (AlbumGroup) obj2;
                ComposerImpl composerImpl5 = (ComposerImpl) obj3;
                ((Number) obj4).intValue();
                Intrinsics.checkNotNullParameter(album2, "album");
                composerImpl5.startReplaceGroup(1170382578);
                Navigator navigator5 = this.$nav;
                boolean changedInstance5 = composerImpl5.changedInstance(navigator5) | composerImpl5.changedInstance(album2);
                Object rememberedValue5 = composerImpl5.rememberedValue();
                if (changedInstance5 || rememberedValue5 == Composer$Companion.Empty) {
                    rememberedValue5 = new SearchViewKt$SearchView$4$1$1$4$$ExternalSyntheticLambda0(navigator5, album2, 0);
                    composerImpl5.updateRememberedValue(rememberedValue5);
                }
                composerImpl5.end(false);
                ImageLoaders.LinkRow(album2.title, album2.artist, (Function0) rememberedValue5, null, null, null, ThreadMap_jvmKt.rememberComposableLambda(-1216868216, new SearchViewKt$SearchView$4$1$1$4$2(album2, 0), composerImpl5), composerImpl5, 1572864, 56);
                break;
        }
        return Unit.INSTANCE;
    }
}
