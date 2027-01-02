package com.sonora.player.ui.browse;

import android.net.Uri;
import androidx.compose.runtime.MutableState;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.App;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.Track;
import com.sonora.player.ui.settings.SettingsEntryKt$SettingsView$addFolder$1;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationKt;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final /* synthetic */ class LibraryHomeViewKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MutableState f$0;
    public final /* synthetic */ MediaLibrary f$1;

    public /* synthetic */ LibraryHomeViewKt$$ExternalSyntheticLambda0(MutableState mutableState, MediaLibrary mediaLibrary, int i) {
        this.$r8$classId = i;
        this.f$0 = mutableState;
        this.f$1 = mediaLibrary;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Uri uri = (Uri) obj;
                if (uri != null) {
                    String pathFromTreeUri = DurationKt.pathFromTreeUri(uri);
                    MutableState mutableState = this.f$0;
                    if (pathFromTreeUri == null) {
                        mutableState.setValue(new Pair("Add Folder", "That place is not a folder on this phone, so Sonora cannot index it. Pick a folder from the phone's storage, an SD card or a USB drive. For music in Google Drive, use “Add from Google Drive”."));
                    } else {
                        JobKt.launch$default(App.scope, null, null, new LibraryHomeViewKt$LibraryHomeView$folderPicker$1$1$1(this.f$1, pathFromTreeUri, mutableState, null), 3);
                    }
                }
                break;
            case 1:
                List uris = (List) obj;
                Intrinsics.checkNotNullParameter(uris, "uris");
                if (!uris.isEmpty()) {
                    JobKt.launch$default(App.scope, null, null, new LibraryHomeViewKt$LibraryHomeView$filePicker$1$1$1(this.f$1, uris, this.f$0, null), 3);
                }
                break;
            case 2:
                Track it = (Track) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                this.f$0.setValue(this.f$1.album(it));
                break;
            default:
                Uri uri2 = (Uri) obj;
                if (uri2 != null) {
                    String pathFromTreeUri2 = DurationKt.pathFromTreeUri(uri2);
                    MutableState mutableState2 = this.f$0;
                    if (pathFromTreeUri2 == null) {
                        mutableState2.setValue("Could not keep access to that folder. Sonora can only read folders on the phone's own storage or an SD card.");
                    } else {
                        JobKt.launch$default(App.scope, null, null, new SettingsEntryKt$SettingsView$addFolder$1(this.f$1, pathFromTreeUri2, mutableState2, null), 3);
                    }
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ LibraryHomeViewKt$$ExternalSyntheticLambda0(MediaLibrary mediaLibrary, MutableState mutableState, int i) {
        this.$r8$classId = i;
        this.f$1 = mediaLibrary;
        this.f$0 = mutableState;
    }
}
