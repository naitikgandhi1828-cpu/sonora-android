package com.sonora.player.ui.player;

import androidx.compose.runtime.State;
import coil.disk.DiskLruCache$$ExternalSyntheticLambda0;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.EQRouteMemory$$ExternalSyntheticLambda0;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.Track;
import com.sonora.player.library.TrackSort;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.settings.ArtworkShape;
import com.sonora.player.tags.ID3TagWriter$$ExternalSyntheticLambda3;
import com.sonora.player.ui.common.ControlsKt$$ExternalSyntheticLambda15;
import com.sonora.player.ui.common.MenuBuilder;
import com.sonora.player.ui.common.MenuBuilder$picker$1;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlinx.serialization.json.JsonObject$$ExternalSyntheticLambda0;

/* loaded from: classes.dex */
public final /* synthetic */ class NowPlayingViewKt$$ExternalSyntheticLambda40 implements Function1 {
    public final /* synthetic */ int $r8$classId = 1;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ boolean f$1;
    public final /* synthetic */ AppSettings f$2;
    public final /* synthetic */ Object f$3;
    public final /* synthetic */ Object f$4;

    public /* synthetic */ NowPlayingViewKt$$ExternalSyntheticLambda40(State state, PlayerController playerController, AppSettings appSettings, String str, boolean z) {
        this.f$1 = z;
        this.f$2 = appSettings;
        this.f$0 = playerController;
        this.f$3 = str;
        this.f$4 = state;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i;
        MenuBuilder MenuButton = (MenuBuilder) obj;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Intrinsics.checkNotNullParameter(MenuButton, "$this$MenuButton");
                final Track track = (Track) this.f$0;
                if (track != null) {
                    Track track2 = ((MediaLibrary) this.f$4).track(track.id);
                    i = track2 != null ? track2.rating : track.rating;
                } else {
                    i = 0;
                }
                int i2 = i;
                ArtworkShape artworkShape = this.f$2.getArtworkShape();
                Intrinsics.checkNotNullParameter(artworkShape, "artworkShape");
                final NowPlayingMenuActions actions = (NowPlayingMenuActions) this.f$3;
                Intrinsics.checkNotNullParameter(actions, "actions");
                final int i3 = 0;
                MenuBuilder.item$default(MenuButton, "Track Info", "info.circle", false, false, false, new Function0() { // from class: com.sonora.player.ui.player.NowPlayingViewKt$$ExternalSyntheticLambda54
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i3) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                actions.showInfo.invoke();
                                break;
                            case 1:
                                actions.showLyrics.invoke();
                                break;
                            case 2:
                                actions.showQueue.invoke();
                                break;
                            case 3:
                                actions.showDSP.invoke();
                                break;
                            default:
                                actions.showSleep.invoke();
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }, 28);
                if (track != null) {
                    final int i4 = 1;
                    MenuBuilder.item$default(MenuButton, "Album: ".concat(track.getDisplayAlbum()), "square.stack", false, false, false, new Function0() { // from class: com.sonora.player.ui.player.NowPlayingViewKt$$ExternalSyntheticLambda56
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (i4) {
                                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                    actions.delete.invoke(track);
                                    break;
                                case 1:
                                    actions.showAlbum.invoke(track);
                                    break;
                                default:
                                    actions.editTags.invoke(track);
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    }, 28);
                    final int i5 = 2;
                    MenuBuilder.item$default(MenuButton, "Edit Tags", "tag", false, false, false, new Function0() { // from class: com.sonora.player.ui.player.NowPlayingViewKt$$ExternalSyntheticLambda56
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (i5) {
                                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                    actions.delete.invoke(track);
                                    break;
                                case 1:
                                    actions.showAlbum.invoke(track);
                                    break;
                                default:
                                    actions.editTags.invoke(track);
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    }, 28);
                }
                if (this.f$1) {
                    final int i6 = 1;
                    MenuBuilder.item$default(MenuButton, "Lyrics", "quote.bubble", false, false, false, new Function0() { // from class: com.sonora.player.ui.player.NowPlayingViewKt$$ExternalSyntheticLambda54
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (i6) {
                                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                    actions.showInfo.invoke();
                                    break;
                                case 1:
                                    actions.showLyrics.invoke();
                                    break;
                                case 2:
                                    actions.showQueue.invoke();
                                    break;
                                case 3:
                                    actions.showDSP.invoke();
                                    break;
                                default:
                                    actions.showSleep.invoke();
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    }, 28);
                }
                final int i7 = 2;
                MenuBuilder.item$default(MenuButton, "Play Queue", "list.bullet", false, false, false, new Function0() { // from class: com.sonora.player.ui.player.NowPlayingViewKt$$ExternalSyntheticLambda54
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i7) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                actions.showInfo.invoke();
                                break;
                            case 1:
                                actions.showLyrics.invoke();
                                break;
                            case 2:
                                actions.showQueue.invoke();
                                break;
                            case 3:
                                actions.showDSP.invoke();
                                break;
                            default:
                                actions.showSleep.invoke();
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }, 28);
                final int i8 = 3;
                MenuBuilder.item$default(MenuButton, "Equalizer & DSP", "slider.horizontal.3", false, false, false, new Function0() { // from class: com.sonora.player.ui.player.NowPlayingViewKt$$ExternalSyntheticLambda54
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i8) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                actions.showInfo.invoke();
                                break;
                            case 1:
                                actions.showLyrics.invoke();
                                break;
                            case 2:
                                actions.showQueue.invoke();
                                break;
                            case 3:
                                actions.showDSP.invoke();
                                break;
                            default:
                                actions.showSleep.invoke();
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }, 28);
                final int i9 = 4;
                MenuBuilder.item$default(MenuButton, "Sleep Timer", "moon.zzz", false, false, false, new Function0() { // from class: com.sonora.player.ui.player.NowPlayingViewKt$$ExternalSyntheticLambda54
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i9) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                actions.showInfo.invoke();
                                break;
                            case 1:
                                actions.showLyrics.invoke();
                                break;
                            case 2:
                                actions.showQueue.invoke();
                                break;
                            case 3:
                                actions.showDSP.invoke();
                                break;
                            default:
                                actions.showSleep.invoke();
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }, 28);
                MenuButton.picker("Artwork Style", ArtworkShape.$ENTRIES, artworkShape, true, "photo.artframe", new JsonObject$$ExternalSyntheticLambda0(4), new JsonObject$$ExternalSyntheticLambda0(5), new DiskLruCache$$ExternalSyntheticLambda0(19, actions));
                MenuButton.divider();
                if (track != null) {
                    MenuBuilder.submenu$default(MenuButton, "Rate", new ControlsKt$$ExternalSyntheticLambda15(actions, i2, track, 3));
                    MenuButton.divider();
                    final int i10 = 0;
                    MenuBuilder.item$default(MenuButton, "Delete Song…", "trash", true, false, false, new Function0() { // from class: com.sonora.player.ui.player.NowPlayingViewKt$$ExternalSyntheticLambda56
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (i10) {
                                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                    actions.delete.invoke(track);
                                    break;
                                case 1:
                                    actions.showAlbum.invoke(track);
                                    break;
                                default:
                                    actions.editTags.invoke(track);
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    }, 24);
                }
                break;
            default:
                Intrinsics.checkNotNullParameter(MenuButton, "$this$MenuButton");
                final PlayerController playerController = (PlayerController) this.f$0;
                final State state = (State) this.f$4;
                final String str = (String) this.f$3;
                final int i11 = 0;
                MenuBuilder.item$default(MenuButton, "Play All", "play.fill", false, false, false, new Function0() { // from class: com.sonora.player.ui.browse.BrowseViewsKt$TrackListView$2$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i11) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                List list = (List) state.getValue();
                                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(((TrackEntry) it.next()).track.id);
                                }
                                PlayerController.play$default(2, playerController, str, arrayList);
                                break;
                            default:
                                List list2 = (List) state.getValue();
                                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                                Iterator it2 = list2.iterator();
                                while (it2.hasNext()) {
                                    arrayList2.add(((TrackEntry) it2.next()).track.id);
                                }
                                List mutableList = CollectionsKt.toMutableList((Iterable) arrayList2);
                                Collections.shuffle(mutableList);
                                PlayerController.play$default(2, playerController, str, mutableList);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }, 28);
                final int i12 = 1;
                MenuBuilder.item$default(MenuButton, "Shuffle All", "shuffle", false, false, false, new Function0() { // from class: com.sonora.player.ui.browse.BrowseViewsKt$TrackListView$2$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i12) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                List list = (List) state.getValue();
                                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(((TrackEntry) it.next()).track.id);
                                }
                                PlayerController.play$default(2, playerController, str, arrayList);
                                break;
                            default:
                                List list2 = (List) state.getValue();
                                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                                Iterator it2 = list2.iterator();
                                while (it2.hasNext()) {
                                    arrayList2.add(((TrackEntry) it2.next()).track.id);
                                }
                                List mutableList = CollectionsKt.toMutableList((Iterable) arrayList2);
                                Collections.shuffle(mutableList);
                                PlayerController.play$default(2, playerController, str, mutableList);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }, 28);
                MenuBuilder.item$default(MenuButton, "Add to Queue", "text.append", false, false, false, new MenusKt$$ExternalSyntheticLambda0(playerController, 11, state), 28);
                if (this.f$1) {
                    MenuButton.divider();
                    EnumEntriesList enumEntriesList = TrackSort.$ENTRIES;
                    AppSettings appSettings = this.f$2;
                    KProperty[] kPropertyArr = AppSettings.$$delegatedProperties;
                    MenuButton.picker("Sort", enumEntriesList, (TrackSort) appSettings.trackSort$delegate.getValue(kPropertyArr[79]), false, null, MenuBuilder$picker$1.INSTANCE, new ID3TagWriter$$ExternalSyntheticLambda3(17), new EQRouteMemory$$ExternalSyntheticLambda0(appSettings, 2));
                    MenuBuilder.toggle$default(MenuButton, "Ascending", ((Boolean) appSettings.trackSortAscending$delegate.getValue(kPropertyArr[80])).booleanValue(), new EQRouteMemory$$ExternalSyntheticLambda0(appSettings, 3));
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ NowPlayingViewKt$$ExternalSyntheticLambda40(Track track, boolean z, AppSettings appSettings, NowPlayingMenuActions nowPlayingMenuActions, MediaLibrary mediaLibrary) {
        this.f$0 = track;
        this.f$1 = z;
        this.f$2 = appSettings;
        this.f$3 = nowPlayingMenuActions;
        this.f$4 = mediaLibrary;
    }
}
