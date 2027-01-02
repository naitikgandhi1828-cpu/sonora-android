package com.sonora.player.ui.nav;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.App;
import com.sonora.player.library.FolderNode;
import com.sonora.player.ui.browse.ComposableSingletons$LibraryHomeViewKt;
import com.sonora.player.ui.browse.FolderTrees;
import com.sonora.player.ui.browse.LibraryHomeViewKt$BrowseGrid$1$1$1$1$1;
import com.sonora.player.ui.drive.ComposableSingletons$GoogleDriveViewKt;
import com.sonora.player.ui.settings.ComposableSingletons$SettingsEntryKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class NavigatorKt$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Navigator f$0;

    public /* synthetic */ NavigatorKt$$ExternalSyntheticLambda1(Navigator navigator, int i) {
        this.$r8$classId = i;
        this.f$0 = navigator;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                SnapshotStateList snapshotStateList = this.f$0.stack;
                if (!snapshotStateList.isEmpty()) {
                    snapshotStateList.remove(CollectionsKt__CollectionsKt.getLastIndex(snapshotStateList));
                }
                break;
            case 1:
                this.f$0.push(ComposableSingletons$LibraryHomeViewKt.f23lambda6);
                break;
            case 2:
                FolderTrees.refresh();
                FolderNode folderNode = FolderTrees.master;
                if (folderNode == null) {
                    folderNode = App.getLibrary().folderTree();
                }
                this.f$0.push(new ComposableLambdaImpl(-1741295171, new LibraryHomeViewKt$BrowseGrid$1$1$1$1$1(folderNode, 0), true));
                break;
            case 3:
                this.f$0.push(ComposableSingletons$LibraryHomeViewKt.f19lambda2);
                break;
            case 4:
                this.f$0.push(ComposableSingletons$LibraryHomeViewKt.f20lambda3);
                break;
            case OffsetKt.Right /* 5 */:
                this.f$0.push(ComposableSingletons$LibraryHomeViewKt.f21lambda4);
                break;
            case OffsetKt.End /* 6 */:
                this.f$0.push(ComposableSingletons$LibraryHomeViewKt.f22lambda5);
                break;
            case 7:
                this.f$0.push(ComposableSingletons$LibraryHomeViewKt.f18lambda1);
                break;
            case 8:
                this.f$0.push(ComposableSingletons$GoogleDriveViewKt.f33lambda3);
                break;
            case OffsetKt.Start /* 9 */:
                this.f$0.push(ComposableSingletons$GoogleDriveViewKt.f34lambda4);
                break;
            case OffsetKt.Left /* 10 */:
                SnapshotStateList snapshotStateList2 = this.f$0.stack;
                if (!snapshotStateList2.isEmpty()) {
                    snapshotStateList2.remove(CollectionsKt__CollectionsKt.getLastIndex(snapshotStateList2));
                }
                break;
            case 11:
                this.f$0.push(ComposableSingletons$SettingsEntryKt.f46lambda10);
                break;
            case 12:
                this.f$0.push(ComposableSingletons$SettingsEntryKt.f47lambda11);
                break;
            case 13:
                this.f$0.push(ComposableSingletons$SettingsEntryKt.f48lambda12);
                break;
            case 14:
                this.f$0.push(ComposableSingletons$SettingsEntryKt.f49lambda13);
                break;
            case OffsetKt.Horizontal /* 15 */:
                this.f$0.push(ComposableSingletons$SettingsEntryKt.f50lambda14);
                break;
            default:
                this.f$0.push(ComposableSingletons$SettingsEntryKt.f51lambda15);
                break;
        }
        return Unit.INSTANCE;
    }
}
