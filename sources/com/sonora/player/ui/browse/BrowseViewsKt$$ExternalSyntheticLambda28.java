package com.sonora.player.ui.browse;

import android.os.Environment;
import androidx.compose.runtime.MutableState;
import coil.size.Dimension;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.App;
import com.sonora.player.library.AlbumGroup;
import com.sonora.player.library.ArtistGroup;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.ui.settings.SettingsEntryKt$SettingsView$1$1$1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final /* synthetic */ class BrowseViewsKt$$ExternalSyntheticLambda28 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MediaLibrary f$0;
    public final /* synthetic */ MutableState f$1;

    public /* synthetic */ BrowseViewsKt$$ExternalSyntheticLambda28(MutableState mutableState, MediaLibrary mediaLibrary) {
        this.$r8$classId = 4;
        this.f$1 = mutableState;
        this.f$0 = mediaLibrary;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean isExternalStorageManager;
        Unit unit = Unit.INSTANCE;
        MediaLibrary mediaLibrary = this.f$0;
        MutableState mutableState = this.f$1;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                List list = CollectionsKt.toList(mediaLibrary.albums);
                String query = (String) mutableState.getValue();
                Intrinsics.checkNotNullParameter(query, "query");
                if (query.length() == 0) {
                    return list;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    AlbumGroup albumGroup = (AlbumGroup) obj;
                    if (StringsKt.contains(albumGroup.title, query, true) || StringsKt.contains(albumGroup.artist, query, true)) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            case 1:
                List list2 = CollectionsKt.toList(mediaLibrary.artists);
                String query2 = (String) mutableState.getValue();
                Intrinsics.checkNotNullParameter(query2, "query");
                if (query2.length() == 0) {
                    return list2;
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list2) {
                    if (StringsKt.contains(((ArtistGroup) obj2).name, query2, true)) {
                        arrayList2.add(obj2);
                    }
                }
                return arrayList2;
            case 2:
                StorageGate storageGate = StorageGate.INSTANCE;
                StorageGate.refresh();
                if (StorageGate.getGranted()) {
                    JobKt.launch$default(App.scope, null, null, new LibraryHomeViewKt$LibraryHomeView$1$1$1$4$1$1(mediaLibrary, null), 3);
                } else {
                    Dimension.LibraryHomeView$lambda$11(mutableState, true);
                }
                return unit;
            case 3:
                return new Triple((String) mutableState.getValue(), CollectionsKt.toList(mediaLibrary.tracks), new Pair(CollectionsKt.toList(mediaLibrary.albums), CollectionsKt.toList(mediaLibrary.artists)));
            default:
                isExternalStorageManager = Environment.isExternalStorageManager();
                if (isExternalStorageManager && !((Boolean) mutableState.getValue()).booleanValue()) {
                    JobKt.launch$default(App.scope, null, null, new SettingsEntryKt$SettingsView$1$1$1(mediaLibrary, null), 3);
                }
                mutableState.setValue(Boolean.valueOf(isExternalStorageManager));
                return unit;
        }
    }

    public /* synthetic */ BrowseViewsKt$$ExternalSyntheticLambda28(MediaLibrary mediaLibrary, MutableState mutableState, int i) {
        this.$r8$classId = i;
        this.f$0 = mediaLibrary;
        this.f$1 = mutableState;
    }
}
