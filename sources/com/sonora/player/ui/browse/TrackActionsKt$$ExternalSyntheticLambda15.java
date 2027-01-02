package com.sonora.player.ui.browse;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.Playlist;
import com.sonora.player.library.Track;
import com.sonora.player.ui.common.MenuBuilder;
import com.sonora.player.ui.common.MenuItem;
import com.sonora.player.ui.player.QueueViewKt$$ExternalSyntheticLambda5;
import com.sonora.player.ui.tags.LyricsViewKt$$ExternalSyntheticLambda1;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes.dex */
public final /* synthetic */ class TrackActionsKt$$ExternalSyntheticLambda15 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MediaLibrary f$0;
    public final /* synthetic */ Track f$1;

    public /* synthetic */ TrackActionsKt$$ExternalSyntheticLambda15(int i, MediaLibrary mediaLibrary, Track track) {
        this.$r8$classId = i;
        this.f$0 = mediaLibrary;
        this.f$1 = track;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit unit = Unit.INSTANCE;
        Track track = this.f$1;
        MediaLibrary mediaLibrary = this.f$0;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                MenuBuilder submenu = (MenuBuilder) obj;
                Intrinsics.checkNotNullParameter(submenu, "$this$submenu");
                SnapshotStateList snapshotStateList = mediaLibrary.playlists;
                for (Playlist playlist : CollectionsKt.toList(snapshotStateList)) {
                    MenuBuilder.item$default(submenu, playlist.name, null, false, false, false, new LyricsViewKt$$ExternalSyntheticLambda1(mediaLibrary, playlist, track, 6), 30);
                }
                if (snapshotStateList.isEmpty()) {
                    submenu.entries.add(new MenuItem("No playlists yet", null, false, null, 54));
                    break;
                }
                break;
            case 1:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = FileDeletion.running$delegate;
                FileDeletion.start("Delete Copy", true, new DuplicatesViewKt$DuplicateSettingsView$8$1$1$1(mediaLibrary, track, booleanValue, null));
                break;
            default:
                MenuBuilder submenu2 = (MenuBuilder) obj;
                Intrinsics.checkNotNullParameter(submenu2, "$this$submenu");
                int i = 5;
                while (-1 < i) {
                    MenuBuilder.item$default(submenu2, i == 0 ? "No rating" : StringsKt__StringsJVMKt.repeat("★", i), null, false, false, false, new QueueViewKt$$ExternalSyntheticLambda5(i, mediaLibrary, track), 30);
                    i--;
                }
                break;
        }
        return unit;
    }
}
