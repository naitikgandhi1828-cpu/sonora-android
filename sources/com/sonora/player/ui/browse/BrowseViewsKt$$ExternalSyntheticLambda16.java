package com.sonora.player.ui.browse;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.DuplicateMemory;
import com.sonora.player.library.MediaLibrary;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes.dex */
public final /* synthetic */ class BrowseViewsKt$$ExternalSyntheticLambda16 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MediaLibrary f$0;

    public /* synthetic */ BrowseViewsKt$$ExternalSyntheticLambda16(MediaLibrary mediaLibrary, int i) {
        this.$r8$classId = i;
        this.f$0 = mediaLibrary;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit unit = Unit.INSTANCE;
        MediaLibrary mediaLibrary = this.f$0;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                String typed = (String) obj;
                Intrinsics.checkNotNullParameter(typed, "typed");
                String obj2 = StringsKt.trim(typed).toString();
                if (obj2.length() > 0) {
                    ExecutorService executorService = MediaLibrary.saveQueue;
                    mediaLibrary.createPlaylist(obj2, EmptyList.INSTANCE);
                    break;
                }
                break;
            case 1:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = FileDeletion.running$delegate;
                FileDeletion.start("Delete Duplicate Copies", false, new DuplicatesViewKt$DuplicateSettingsView$5$1$1(mediaLibrary, booleanValue, null));
                break;
            default:
                boolean booleanValue2 = ((Boolean) obj).booleanValue();
                if (mediaLibrary.getDuplicateMemory().enabled != booleanValue2) {
                    mediaLibrary.setDuplicateMemory(DuplicateMemory.copy$default(mediaLibrary.getDuplicateMemory(), booleanValue2, null, null, null, null, 30));
                    mediaLibrary.saveDuplicates();
                    mediaLibrary.reconcileDuplicates();
                    mediaLibrary.save();
                    break;
                }
                break;
        }
        return unit;
    }
}
