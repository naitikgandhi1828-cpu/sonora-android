package com.sonora.player.ui.browse;

import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.ui.common.ListsKt;
import com.sonora.player.ui.common.MenuBuilder;
import com.sonora.player.ui.common.SheetsKt$$ExternalSyntheticLambda1;
import com.sonora.player.ui.nav.Navigator;
import com.sonora.player.ui.nav.NavigatorKt$$ExternalSyntheticLambda1;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineContextKt$$ExternalSyntheticLambda0;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final /* synthetic */ class SearchViewKt$SearchView$4$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId = 1;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;
    public final /* synthetic */ Object f$3;
    public final /* synthetic */ MutableState f$4;
    public final /* synthetic */ Navigator f$5;
    public final /* synthetic */ Object f$6;
    public final /* synthetic */ Object f$7;

    public /* synthetic */ SearchViewKt$SearchView$4$$ExternalSyntheticLambda0(ManagedActivityResultLauncher managedActivityResultLauncher, ManagedActivityResultLauncher managedActivityResultLauncher2, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MediaLibrary mediaLibrary, Navigator navigator, ContextScope contextScope) {
        this.f$0 = mediaLibrary;
        this.f$1 = managedActivityResultLauncher;
        this.f$4 = mutableState;
        this.f$3 = mutableState2;
        this.f$2 = managedActivityResultLauncher2;
        this.f$5 = navigator;
        this.f$6 = contextScope;
        this.f$7 = mutableState3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                LazyListIntervalContent ThemedList = (LazyListIntervalContent) obj;
                Intrinsics.checkNotNullParameter(ThemedList, "$this$ThemedList");
                MutableState mutableState = this.f$4;
                SearchScope searchScope = (SearchScope) mutableState.getValue();
                SearchScope searchScope2 = SearchScope.all;
                Navigator navigator = this.f$5;
                if (searchScope == searchScope2 || ((SearchScope) mutableState.getValue()) == SearchScope.artists) {
                    List list = (List) this.f$0;
                    if (!list.isEmpty()) {
                        ListsKt.plainHeader$default(ThemedList, "Artists", "header:artists");
                        ListsKt.m696plainItems2lqI77k$default(ThemedList, CollectionsKt.take(list, ((SearchScope) mutableState.getValue()) == searchScope2 ? 4 : 100), new CoroutineContextKt$$ExternalSyntheticLambda0(17), new ComposableLambdaImpl(1875029702, new SearchViewKt$SearchView$4$1$1$2(navigator, 0), true));
                    }
                }
                if (((SearchScope) mutableState.getValue()) == searchScope2 || ((SearchScope) mutableState.getValue()) == SearchScope.albums) {
                    List list2 = (List) this.f$1;
                    if (!list2.isEmpty()) {
                        ListsKt.plainHeader$default(ThemedList, "Albums", "header:albums");
                        ListsKt.m696plainItems2lqI77k$default(ThemedList, CollectionsKt.take(list2, ((SearchScope) mutableState.getValue()) != searchScope2 ? 200 : 4), new CoroutineContextKt$$ExternalSyntheticLambda0(18), new ComposableLambdaImpl(-680227273, new SearchViewKt$SearchView$4$1$1$2(navigator, 4), true));
                    }
                }
                String str = (String) this.f$2;
                if (str.length() == 0 || ((SearchScope) mutableState.getValue()) == searchScope2 || ((SearchScope) mutableState.getValue()) == SearchScope.tracks) {
                    List list3 = (List) this.f$3;
                    if (!list3.isEmpty()) {
                        ListsKt.plainHeader$default(ThemedList, str.length() == 0 ? Scale$$ExternalSyntheticOutline0.m(list3.size(), "All Songs (", ")") : "Tracks", "header:tracks");
                        ListsKt.m696plainItems2lqI77k$default(ThemedList, list3, new CoroutineContextKt$$ExternalSyntheticLambda0(19), new ComposableLambdaImpl(-1924859423, new SearchViewKt$SearchView$4$1$1$6((TrackActions) this.f$6, (PlayerController) this.f$7, list3, str, 0), true));
                    }
                }
                break;
            default:
                MenuBuilder MenuButton = (MenuBuilder) obj;
                Intrinsics.checkNotNullParameter(MenuButton, "$this$MenuButton");
                ManagedActivityResultLauncher managedActivityResultLauncher = (ManagedActivityResultLauncher) this.f$1;
                MutableState mutableState2 = this.f$4;
                MutableState mutableState3 = (MutableState) this.f$3;
                MenuBuilder.item$default(MenuButton, "Add Folder…", "folder.badge.plus", false, false, false, new LibraryHomeViewKt$LibraryHomeView$1$$ExternalSyntheticLambda1(managedActivityResultLauncher, mutableState2, mutableState3, 0), 28);
                MenuBuilder.item$default(MenuButton, "Add Files…", "doc.badge.plus", false, false, false, new LibraryHomeViewKt$LibraryHomeView$1$$ExternalSyntheticLambda1((ManagedActivityResultLauncher) this.f$2, mutableState2, mutableState3, 1), 28);
                MenuBuilder.item$default(MenuButton, "Add from Google Drive", "icloud.and.arrow.down", false, false, false, new NavigatorKt$$ExternalSyntheticLambda1(this.f$5, 7), 28);
                MenuButton.divider();
                MediaLibrary mediaLibrary = (MediaLibrary) this.f$0;
                MenuBuilder.item$default(MenuButton, "Rescan Everything", "arrow.clockwise", false, (mediaLibrary.getRoots().isEmpty() || mediaLibrary.isScanning()) ? false : true, false, new BrowseViewsKt$$ExternalSyntheticLambda28(mediaLibrary, mutableState3, 2), 20);
                MenuBuilder.item$default(MenuButton, "Import from Sonora Folder", "square.and.arrow.down", false, !mediaLibrary.isScanning(), false, new SheetsKt$$ExternalSyntheticLambda1((ContextScope) this.f$6, mediaLibrary, (MutableState) this.f$7, mutableState3), 20);
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ SearchViewKt$SearchView$4$$ExternalSyntheticLambda0(MutableState mutableState, PlayerController playerController, TrackActions trackActions, Navigator navigator, String str, List list, List list2, List list3) {
        this.f$0 = list;
        this.f$1 = list2;
        this.f$2 = str;
        this.f$3 = list3;
        this.f$4 = mutableState;
        this.f$5 = navigator;
        this.f$6 = trackActions;
        this.f$7 = playerController;
    }
}
