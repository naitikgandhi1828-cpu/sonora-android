package com.sonora.player.audio;

import android.content.Context;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.SystemClock;
import androidx.activity.ComponentActivity$$ExternalSyntheticLambda5;
import androidx.compose.animation.core.Transition$animateTo$1$1$invoke$$inlined$onDispose$1;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.SheetValue;
import androidx.compose.material3.SwipeToDismissBoxValue;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.graphics.Color;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.media3.common.util.NetworkTypeObserver;
import androidx.tracing.Trace;
import coil.size.Dimension;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.tasks.zzi;
import com.sonora.player.App;
import com.sonora.player.drive.DriveAuthHostKt$DriveAuthHost$lambda$6$lambda$5$$inlined$onDispose$1;
import com.sonora.player.drive.DriveFolderRef;
import com.sonora.player.drive.GoogleDriveAuth;
import com.sonora.player.drive.GoogleDriveManager;
import com.sonora.player.library.FolderNode;
import com.sonora.player.library.FolderRoot;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.Playlist;
import com.sonora.player.library.Track;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.settings.EQBand;
import com.sonora.player.settings.EQPreset;
import com.sonora.player.tags.BytesKt;
import com.sonora.player.tags.TagWriteError$Malformed;
import com.sonora.player.ui.browse.BrowseViewsKt$FolderBrowserView$3$$ExternalSyntheticLambda1;
import com.sonora.player.ui.browse.DuplicatesViewKt$DuplicateSettingsView$7$1$1$1;
import com.sonora.player.ui.browse.FileDeletion;
import com.sonora.player.ui.browse.SongSelection;
import com.sonora.player.ui.browse.TrackActions;
import com.sonora.player.ui.browse.TrackActionsKt$$ExternalSyntheticLambda15;
import com.sonora.player.ui.browse.TrackActionsKt$$ExternalSyntheticLambda8;
import com.sonora.player.ui.common.ArtworkAnchor;
import com.sonora.player.ui.common.Haptics;
import com.sonora.player.ui.common.MenuBuilder;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.common.ThemeManager;
import com.sonora.player.ui.settings.SettingsEntryKt$$ExternalSyntheticLambda50;
import com.sonora.player.ui.settings.ThemePickerViewKt;
import com.sonora.player.ui.tags.TagEditTarget;
import com.sonora.player.ui.tags.TagEditorModel;
import com.sonora.player.ui.tags.TagEditorModel$coverPicked$1;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.sync.MutexImpl;

/* loaded from: classes.dex */
public final /* synthetic */ class QueueModel$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ QueueModel$$ExternalSyntheticLambda2(Object obj, int i, Object obj2) {
        this.$r8$classId = i;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object obj2;
        int i = 4;
        Color color = null;
        final int i2 = 2;
        final int i3 = 0;
        r8 = false;
        r8 = false;
        boolean z = false;
        int i4 = 0;
        i3 = 0;
        final int i5 = 1;
        Unit unit = Unit.INSTANCE;
        Object obj3 = this.f$0;
        Object obj4 = this.f$1;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                List subList = ((QueueModel) obj3).queue.subList(0, ((Integer) obj).intValue());
                if (subList == null || !subList.isEmpty()) {
                    Iterator it = subList.iterator();
                    while (it.hasNext()) {
                        if (!((Set) obj4).contains((String) it.next()) && (i3 = i3 + 1) < 0) {
                            CollectionsKt__CollectionsKt.throwCountOverflow();
                            throw null;
                        }
                    }
                }
                return Integer.valueOf(i3);
            case 1:
                Intrinsics.checkNotNullParameter((DisposableEffectScope) obj, "$this$DisposableEffect");
                GoogleDriveAuth googleDriveAuth = (GoogleDriveAuth) obj3;
                googleDriveAuth.hostCount++;
                Lifecycle lifecycle = ((LifecycleOwner) obj4).getLifecycle();
                ComponentActivity$$ExternalSyntheticLambda5 componentActivity$$ExternalSyntheticLambda5 = new ComponentActivity$$ExternalSyntheticLambda5(googleDriveAuth, i2, lifecycle);
                lifecycle.addObserver(componentActivity$$ExternalSyntheticLambda5);
                return new DriveAuthHostKt$DriveAuthHost$lambda$6$lambda$5$$inlined$onDispose$1(lifecycle, componentActivity$$ExternalSyntheticLambda5, googleDriveAuth, i3);
            case 2:
                ByteArrayOutputStream bytesOf = (ByteArrayOutputStream) obj;
                Intrinsics.checkNotNullParameter(bytesOf, "$this$bytesOf");
                BytesKt.u32le(bytesOf, r11.length);
                bytesOf.write((byte[]) obj3);
                BytesKt.u32le(bytesOf, r12.size());
                Iterator it2 = ((ArrayList) obj4).iterator();
                while (it2.hasNext()) {
                    byte[] bArr = (byte[]) it2.next();
                    if (bArr.length > 16777215) {
                        throw new TagWriteError$Malformed("Couldn't save the file: ".concat("tags too large"));
                    }
                    BytesKt.u32le(bytesOf, bArr.length);
                    bytesOf.write(bArr);
                }
                return unit;
            case 3:
                String typed = (String) obj;
                Intrinsics.checkNotNullParameter(typed, "typed");
                String obj5 = StringsKt.trim(typed).toString();
                if (obj5.length() > 0) {
                    MediaLibrary mediaLibrary = (MediaLibrary) obj3;
                    String id = ((Playlist) obj4).id;
                    Intrinsics.checkNotNullParameter(id, "id");
                    SnapshotStateList snapshotStateList = mediaLibrary._playlists;
                    ListIterator listIterator = snapshotStateList.listIterator();
                    while (true) {
                        ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
                        if (!itr.hasNext()) {
                            i4 = -1;
                        } else if (!Intrinsics.areEqual(((Playlist) itr.next()).id, id)) {
                            i4++;
                        }
                    }
                    if (i4 >= 0) {
                        snapshotStateList.set(i4, Playlist.copy$default((Playlist) snapshotStateList.get(i4), obj5, null, System.currentTimeMillis(), 45));
                        mediaLibrary.save();
                    }
                }
                return unit;
            case 4:
                MenuBuilder MenuButton = (MenuBuilder) obj;
                Intrinsics.checkNotNullParameter(MenuButton, "$this$MenuButton");
                MenuBuilder.item$default(MenuButton, "Edit Album Tags…", "tag", false, !((List) r11.getValue()).isEmpty(), false, new MenusKt$$ExternalSyntheticLambda0((State) obj3, i, (MutableState) obj4), 20);
                return unit;
            case OffsetKt.Right /* 5 */:
                MenuBuilder MenuButton2 = (MenuBuilder) obj;
                Intrinsics.checkNotNullParameter(MenuButton2, "$this$MenuButton");
                PlayerController playerController = (PlayerController) obj3;
                FolderNode folderNode = (FolderNode) obj4;
                MenuBuilder.item$default(MenuButton2, "Play All", "play.fill", false, false, false, new BrowseViewsKt$FolderBrowserView$3$$ExternalSyntheticLambda1(playerController, folderNode, i3), 28);
                MenuBuilder.item$default(MenuButton2, "Shuffle All", "shuffle", false, false, false, new BrowseViewsKt$FolderBrowserView$3$$ExternalSyntheticLambda1(playerController, folderNode, i5), 28);
                MenuBuilder.item$default(MenuButton2, "Add to Queue", "text.append", false, false, false, new BrowseViewsKt$FolderBrowserView$3$$ExternalSyntheticLambda1(playerController, folderNode, i2), 28);
                return unit;
            case OffsetKt.End /* 6 */:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = FileDeletion.running$delegate;
                FileDeletion.start("Delete Copies", true, new DuplicatesViewKt$DuplicateSettingsView$7$1$1$1((MediaLibrary) obj3, (String) obj4, booleanValue, null));
                return unit;
            case 7:
                MenuBuilder TrackRow = (MenuBuilder) obj;
                Intrinsics.checkNotNullParameter(TrackRow, "$this$TrackRow");
                final Track track = (Track) obj3;
                Intrinsics.checkNotNullParameter(track, "track");
                final TrackActions actions = (TrackActions) obj4;
                Intrinsics.checkNotNullParameter(actions, "actions");
                MediaLibrary library = App.getLibrary();
                PlayerController player = App.getPlayer();
                MenuBuilder.item$default(TrackRow, "Play Next", "text.insert", false, false, false, new PlayerController$$ExternalSyntheticLambda1(player, track, i5), 28);
                MenuBuilder.item$default(TrackRow, "Add to Queue", "text.append", false, false, false, new PlayerController$$ExternalSyntheticLambda1(player, track, i2), 28);
                MenuBuilder.submenu$default(TrackRow, "Add to Playlist", new TrackActionsKt$$ExternalSyntheticLambda15(i3, library, track));
                MenuBuilder.submenu$default(TrackRow, "Rate", new TrackActionsKt$$ExternalSyntheticLambda15(i2, library, track));
                TrackRow.divider();
                MenuBuilder.item$default(TrackRow, "Track Info", "info.circle", false, false, false, new Function0() { // from class: com.sonora.player.ui.browse.TrackActionsKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i3) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                actions.infoTrack$delegate.setValue(track);
                                break;
                            case 1:
                                actions.editTarget$delegate.setValue(new TagEditTarget(Dimension.listOf(track.id)));
                                break;
                            default:
                                actions.deleteRequest$delegate.setValue(new SongDeleteRequest(track.id));
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }, 28);
                MenuBuilder.item$default(TrackRow, "Edit Tags…", "tag", false, false, false, new Function0() { // from class: com.sonora.player.ui.browse.TrackActionsKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i5) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                actions.infoTrack$delegate.setValue(track);
                                break;
                            case 1:
                                actions.editTarget$delegate.setValue(new TagEditTarget(Dimension.listOf(track.id)));
                                break;
                            default:
                                actions.deleteRequest$delegate.setValue(new SongDeleteRequest(track.id));
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }, 28);
                SongSelection songSelection = actions.selection;
                if (songSelection != null) {
                    MenuBuilder.item$default(TrackRow, "Select", "checkmark.circle", false, false, false, new TrackActionsKt$$ExternalSyntheticLambda8(songSelection, track, i5), 28);
                }
                TrackRow.divider();
                MenuBuilder.item$default(TrackRow, "Delete Song…", "trash", true, false, false, new Function0() { // from class: com.sonora.player.ui.browse.TrackActionsKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i2) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                actions.infoTrack$delegate.setValue(track);
                                break;
                            case 1:
                                actions.editTarget$delegate.setValue(new TagEditTarget(Dimension.listOf(track.id)));
                                break;
                            default:
                                actions.deleteRequest$delegate.setValue(new SongDeleteRequest(track.id));
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }, 24);
                return unit;
            case 8:
                SwipeToDismissBoxValue target = (SwipeToDismissBoxValue) obj;
                Intrinsics.checkNotNullParameter(target, "target");
                if (target == SwipeToDismissBoxValue.EndToStart) {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    long[] jArr = (long[]) obj3;
                    if (uptimeMillis - jArr[0] > 700) {
                        jArr[0] = uptimeMillis;
                        Haptics.perform(1);
                        ((Function0) ((MutableState) obj4).getValue()).invoke();
                    }
                }
                return Boolean.valueOf(target == SwipeToDismissBoxValue.Settled);
            case OffsetKt.Start /* 9 */:
                String label = (String) obj;
                Intrinsics.checkNotNullParameter(label, "label");
                MutableState mutableState = (MutableState) obj4;
                mutableState.setValue(CollectionsKt.plus(label, CollectionsKt.take((List) mutableState.getValue(), ((Ref$IntRef) obj3).element)));
                return unit;
            case OffsetKt.Left /* 10 */:
                SheetValue target2 = (SheetValue) obj;
                Intrinsics.checkNotNullParameter(target2, "target");
                return Boolean.valueOf(target2 != SheetValue.Hidden || ((Boolean) ((MutableState) obj4).getValue()).booleanValue() || ((boolean[]) obj3)[0]);
            case 11:
                if (!((SheetState) obj3).isVisible()) {
                    ((Function0) ((MutableState) obj4).getValue()).invoke();
                }
                return unit;
            case 12:
                ((GoogleDriveManager) obj3).setSynced((DriveFolderRef) obj4, ((Boolean) obj).booleanValue());
                return unit;
            case 13:
                boolean booleanValue2 = ((Boolean) obj).booleanValue();
                int intValue = ((Integer) obj4).intValue();
                AppSettings appSettings = (AppSettings) obj3;
                List eqBands = appSettings.getEqBands();
                if (intValue >= 0 && intValue < eqBands.size()) {
                    EQBand it3 = (EQBand) eqBands.get(intValue);
                    Intrinsics.checkNotNullParameter(it3, "it");
                    EQBand copy$default = EQBand.copy$default(it3, 0.0f, 0.0f, 0.0f, null, booleanValue2, 31);
                    if (!copy$default.equals(eqBands.get(intValue))) {
                        ArrayList mutableList = CollectionsKt.toMutableList((Collection) eqBands);
                        mutableList.set(intValue, copy$default);
                        appSettings.setEqBands(mutableList);
                    }
                }
                return unit;
            case 14:
                MenuBuilder menuBuilder = (MenuBuilder) obj;
                Intrinsics.checkNotNullParameter(menuBuilder, "<this>");
                MenuBuilder.item$default(menuBuilder, "Delete", "trash", true, false, false, new MenusKt$$ExternalSyntheticLambda0((AppSettings) obj3, 27, (EQPreset) obj4), 24);
                return unit;
            case OffsetKt.Horizontal /* 15 */:
                final Context context = (Context) obj4;
                final DisposableEffectScope DisposableEffect = (DisposableEffectScope) obj;
                Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
                MutableState mutableState2 = (MutableState) obj3;
                final NetworkTypeObserver.Receiver receiver = new NetworkTypeObserver.Receiver(3, mutableState2);
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
                intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
                try {
                    obj2 = Trace.registerReceiver(context, receiver, intentFilter, 4);
                } catch (Throwable th) {
                    obj2 = ResultKt.createFailure(th);
                }
                final boolean z2 = !(obj2 instanceof Result.Failure);
                Context context2 = PcmDecoder.appContext;
                if (context2 != null) {
                    Object systemService = context2.getSystemService("batterymanager");
                    BatteryManager batteryManager = systemService instanceof BatteryManager ? (BatteryManager) systemService : null;
                    if (batteryManager != null && batteryManager.isCharging()) {
                        z = true;
                    }
                }
                mutableState2.setValue(Boolean.valueOf(z));
                return new DisposableEffectResult(z2, DisposableEffect, context, receiver) { // from class: com.sonora.player.ui.player.SeekSectionKt$rememberIsCharging$lambda$35$lambda$34$$inlined$onDispose$1
                    public final /* synthetic */ Context $context$inlined;
                    public final /* synthetic */ NetworkTypeObserver.Receiver $receiver$inlined;
                    public final /* synthetic */ boolean $registered$inlined;

                    {
                        this.$context$inlined = context;
                        this.$receiver$inlined = receiver;
                    }

                    @Override // androidx.compose.runtime.DisposableEffectResult
                    public final void dispose() {
                        if (this.$registered$inlined) {
                            try {
                                this.$context$inlined.unregisterReceiver(this.$receiver$inlined);
                            } catch (Throwable th2) {
                                ResultKt.createFailure(th2);
                            }
                        }
                    }
                };
            case 16:
                MenuBuilder ThemedRow = (MenuBuilder) obj;
                Intrinsics.checkNotNullParameter(ThemedRow, "$this$ThemedRow");
                MenuBuilder.item$default(ThemedRow, "Remove from Library", "trash", true, false, false, new SettingsEntryKt$$ExternalSyntheticLambda50((Function1) obj3, (FolderRoot) obj4, 1), 24);
                return unit;
            case 17:
                if (((Boolean) obj).booleanValue()) {
                    List list = ThemePickerViewKt.accentPicks;
                    color = new Color(((Color) ((MutableState) obj4).getValue()).value);
                }
                ((ThemeManager) obj3).m700setCustomAccentY2TPw74(color);
                return unit;
            case 18:
                byte[] data = (byte[]) obj;
                Intrinsics.checkNotNullParameter(data, "data");
                JobKt.launch$default((ContextScope) obj4, null, null, new TagEditorModel$coverPicked$1(data, (TagEditorModel) obj3, null), 3);
                return unit;
            case 19:
                Intrinsics.checkNotNullParameter((DisposableEffectScope) obj, "$this$DisposableEffect");
                ((ArtworkAnchor) obj3).rotation = ((ParcelableSnapshotMutableFloatState) obj4).getFloatValue();
                return new Transition$animateTo$1$1$invoke$$inlined$onDispose$1(2);
            case 20:
                ((HandlerContext) obj3).handler.removeCallbacks((zzi) obj4);
                return unit;
            default:
                ((MutexImpl) obj3).unlock(((MutexImpl.CancellableContinuationWithOwner) obj4).owner);
                return unit;
        }
    }
}
