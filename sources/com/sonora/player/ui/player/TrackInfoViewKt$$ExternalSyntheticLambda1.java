package com.sonora.player.ui.player;

import androidx.compose.foundation.interaction.DragInteraction$Start;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.geometry.Offset;
import coil.ImageLoaders;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.drive.DriveFolderRef;
import com.sonora.player.drive.GoogleDriveManager;
import com.sonora.player.library.AlbumGroup;
import com.sonora.player.library.Track;
import com.sonora.player.ui.common.ListsKt;
import com.sonora.player.ui.common.MenuBuilder;
import com.sonora.player.ui.common.MenuBuilder$$ExternalSyntheticLambda1;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda4;
import com.sonora.player.ui.common.MenusKt$MenuEntries$1$1;
import com.sonora.player.ui.common.MenusKt$ThemedMenu$1;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.drive.ComposableSingletons$GoogleDriveViewKt;
import com.sonora.player.ui.drive.DriveBrowserState;
import com.sonora.player.ui.drive.DriveBrowserViewKt$$ExternalSyntheticLambda4;
import com.sonora.player.ui.drive.DriveBrowserViewKt$DriveBrowserView$2$$ExternalSyntheticLambda2;
import com.sonora.player.ui.dsp.DSPHomeViewKt$SleepPresetGrid$1;
import com.sonora.player.ui.nav.Navigator;
import com.sonora.player.ui.nav.NavigatorKt$NavigatorHost$2$2$2$1;
import java.util.List;
import java.util.Map;
import kotlin.UIntArray;
import kotlin.Unit;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.internal.ContextScope;
import sh.calvin.reorderable.DraggableKt$draggable$3$2$1$1$1$1;
import sh.calvin.reorderable.ReorderableCollectionItemScopeImpl;
import sh.calvin.reorderable.ReorderableCollectionItemScopeImpl$draggableHandle$1$2$1$1;

/* loaded from: classes.dex */
public final /* synthetic */ class TrackInfoViewKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;
    public final /* synthetic */ Object f$3;
    public final /* synthetic */ Object f$4;

    public /* synthetic */ TrackInfoViewKt$$ExternalSyntheticLambda1(GoogleDriveManager googleDriveManager, Navigator navigator, State state, MutableState mutableState, MutableState mutableState2) {
        this.$r8$classId = 3;
        this.f$0 = googleDriveManager;
        this.f$4 = navigator;
        this.f$1 = state;
        this.f$2 = mutableState;
        this.f$3 = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                LazyListIntervalContent ThemedList = (LazyListIntervalContent) obj;
                Intrinsics.checkNotNullParameter(ThemedList, "$this$ThemedList");
                ListsKt.section$default(ThemedList, null, null, null, new ComposableLambdaImpl(-1604558755, new MenusKt$ThemedMenu$1.AnonymousClass1((Track) this.f$1, 9, (Theme) this.f$2), true), 15);
                int i = 0;
                for (InfoSection infoSection : (List) this.f$0) {
                    ListsKt.section$default(ThemedList, infoSection.title, null, null, new ComposableLambdaImpl(-1979916219, new NavigatorKt$NavigatorHost$2$2$2$1(infoSection, i, (AlbumGroup) this.f$3, (Navigator) this.f$4), true), 14);
                    i++;
                }
                break;
            case 1:
                MenuBuilder ThemedMenu = (MenuBuilder) obj;
                Intrinsics.checkNotNullParameter(ThemedMenu, "$this$ThemedMenu");
                EnumEntriesList enumEntriesList = (EnumEntriesList) this.f$0;
                enumEntriesList.getClass();
                UIntArray.Iterator iterator = new UIntArray.Iterator(4, enumEntriesList);
                while (iterator.hasNext()) {
                    Object next = iterator.next();
                    MenuBuilder.item$default(ThemedMenu, (String) ((Function1) this.f$1).invoke(next), (String) ((Function1) this.f$2).invoke(next), false, false, Intrinsics.areEqual(next, (Enum) this.f$3), new MenuBuilder$$ExternalSyntheticLambda1((Function1) this.f$4, next, 1), 12);
                }
                break;
            case 2:
                MenuBuilder MenuButton = (MenuBuilder) obj;
                Intrinsics.checkNotNullParameter(MenuButton, "$this$MenuButton");
                MenuBuilder.item$default(MenuButton, "Download This Folder", "arrow.down.circle", false, false, false, new MenusKt$$ExternalSyntheticLambda4((MutableState) this.f$2, 3), 28);
                GoogleDriveManager googleDriveManager = (GoogleDriveManager) this.f$0;
                DriveFolderRef driveFolderRef = (DriveFolderRef) this.f$1;
                MenuBuilder.item$default(MenuButton, googleDriveManager.isSynced(driveFolderRef) ? "Stop Syncing This Folder" : "Keep This Folder Synced", "arrow.triangle.2.circlepath", false, false, false, new DriveBrowserViewKt$$ExternalSyntheticLambda4(googleDriveManager, driveFolderRef, 1), 28);
                MenuBuilder.item$default(MenuButton, "Refresh", "arrow.clockwise", false, false, false, new DriveBrowserViewKt$DriveBrowserView$2$$ExternalSyntheticLambda2((ContextScope) this.f$3, (DriveBrowserState) this.f$4, 0), 28);
                break;
            case 3:
                LazyListIntervalContent ThemedList2 = (LazyListIntervalContent) obj;
                Intrinsics.checkNotNullParameter(ThemedList2, "$this$ThemedList");
                GoogleDriveManager googleDriveManager2 = (GoogleDriveManager) this.f$0;
                final boolean z = googleDriveManager2.getActivity() != GoogleDriveManager.Activity.idle;
                if (googleDriveManager2.isConnected()) {
                    ListsKt.section$default(ThemedList2, "Account", googleDriveManager2.signIn.getDeleteAllowed() ? "“Delete Song” can now move a song to the Bin in Google Drive, where Google keeps it for 30 days. Sonora never deletes anything in Drive by itself." : "Off: Sonora can only read your Drive. Switch this on if you want “Delete Song” to remove a song from Google Drive too. Google will ask you to allow it.", "account", ComposableSingletons$GoogleDriveViewKt.f32lambda2, 8);
                    ListsKt.section$default(ThemedList2, "Browse Drive", "Open a folder, then tap a song to download it, or download the whole folder. Downloaded songs appear in your library and play without internet.\n\nVideos (.mp4, .m4v, .mov, .webm, .mkv, .3gp) are saved as audio: Sonora downloads the video, keeps only its sound and removes the video from your phone. The video in Google Drive is never changed.", "browse", new ComposableLambdaImpl(1565782256, new MenusKt$MenuEntries$1$1(3, (Navigator) this.f$4), true), 8);
                    ListsKt.section$default(ThemedList2, "Synced Folders", "Sync looks in these folders and downloads songs that are new or have changed. Songs you delete from Drive stay on your phone. Swipe a folder left to stop syncing it — its music is kept.", "synced", new ComposableLambdaImpl(-1238616335, new Function2() { // from class: com.sonora.player.ui.drive.GoogleDriveViewKt$GoogleDriveScreen$3$1$1$2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            ComposerImpl composerImpl = (ComposerImpl) obj2;
                            if ((((Number) obj3).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                                composerImpl.skipToGroupEnd();
                            } else {
                                ImageLoaders.SyncedRows(0, composerImpl, z);
                            }
                            return Unit.INSTANCE;
                        }
                    }, true), 8);
                } else {
                    if (googleDriveManager2.getAuthState() == GoogleDriveManager.AuthState.notSetUp) {
                        ListsKt.section$default(ThemedList2, "One-time set-up", "Nothing has to be copied back into Sonora. After creating the client, wait a few minutes, then tap Connect Google Drive.\n\nWhile the consent screen says “Testing”, Google ends the sign-in every 7 days and you connect again. Set it to “In production” to stop that.\n\nGoogle may warn that the app isn't verified. That is normal for a personal app: tap Advanced, then “Go to” your app's name.", "setup", ComposableSingletons$GoogleDriveViewKt.f35lambda5, 8);
                    }
                    ListsKt.section$default(ThemedList2, "Google Account", "Sonora signs in with a Google account that is on this phone. It only asks to read your Drive. It can delete a song there only if you later switch on “Allow deleting from Drive”.", "connect", ComposableSingletons$GoogleDriveViewKt.f36lambda6, 8);
                }
                if (!googleDriveManager2.getFailures().isEmpty()) {
                    ListsKt.section$default(ThemedList2, "Problems", "Songs that failed are simply tried again the next time you download or sync.", "problems", ComposableSingletons$GoogleDriveViewKt.f37lambda7, 8);
                }
                if (googleDriveManager2.isConnected() || !((Map) googleDriveManager2.downloaded$delegate.getValue()).isEmpty() || googleDriveManager2.storageBytes$delegate.getLongValue() > 0) {
                    ListsKt.section$default(ThemedList2, "Storage", "The songs are kept in the “Google Drive” folder inside Sonora's folder (Music/Sonora) in the file manager.", "storage", new ComposableLambdaImpl(704086577, new DSPHomeViewKt$SleepPresetGrid$1(googleDriveManager2, (State) this.f$1, (MutableState) this.f$2, 3), true), 8);
                }
                if (googleDriveManager2.isConnected()) {
                    ListsKt.section$default(ThemedList2, null, null, "disconnect", new ComposableLambdaImpl(-1301404302, new QueueViewKt$QueueSheet$1((MutableState) this.f$3, 1), true), 11);
                }
                break;
            case 4:
                DisposableEffectScope DisposableEffect = (DisposableEffectScope) obj;
                Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
                final Function0 function0 = (Function0) this.f$0;
                final ContextScope contextScope = (ContextScope) this.f$3;
                final MutableInteractionSourceImpl mutableInteractionSourceImpl = (MutableInteractionSourceImpl) this.f$4;
                final MutableState mutableState = (MutableState) this.f$1;
                final MutableState mutableState2 = (MutableState) this.f$2;
                break;
            case OffsetKt.Right /* 5 */:
                ((MutableState) this.f$1).setValue(Boolean.TRUE);
                DragInteraction$Start dragInteraction$Start = new DragInteraction$Start();
                JobKt.launch$default((ContextScope) this.f$2, null, null, new DraggableKt$draggable$3$2$1$1$1$1((MutableInteractionSourceImpl) this.f$3, dragInteraction$Start, null), 3);
                ((MutableState) this.f$4).setValue(dragInteraction$Start);
                ((Function1) this.f$0).invoke((Offset) obj);
                break;
            default:
                JobKt.launch$default((ContextScope) this.f$0, null, null, new ReorderableCollectionItemScopeImpl$draggableHandle$1$2$1$1((ReorderableCollectionItemScopeImpl) this.f$2, (MutableState) this.f$3, (MutableState) this.f$4, null), 3);
                ((Function1) this.f$1).invoke((Offset) obj);
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ TrackInfoViewKt$$ExternalSyntheticLambda1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.$r8$classId = i;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = obj3;
        this.f$3 = obj4;
        this.f$4 = obj5;
    }
}
