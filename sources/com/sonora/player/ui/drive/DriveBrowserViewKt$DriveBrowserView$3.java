package com.sonora.player.ui.drive;

import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.drive.DriveFolderRef;
import com.sonora.player.drive.GoogleDriveAuth$connect$2;
import com.sonora.player.drive.GoogleDriveManager;
import com.sonora.player.ui.browse.RootViewKt$RootView$6$1$1;
import com.sonora.player.ui.common.ListsKt;
import com.sonora.player.ui.common.SheetsKt$ThemedSheet$1;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.dsp.DSPHomeViewKt$SleepPresetGrid$1;
import com.sonora.player.ui.nav.Navigator;
import com.sonora.player.ui.player.NowPlayingViewKt$TitleBlock$2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationKt;
import kotlinx.coroutines.CoroutineContextKt$$ExternalSyntheticLambda0;
import kotlinx.coroutines.internal.ContextScope;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class DriveBrowserViewKt$DriveBrowserView$3 implements Function3 {
    public final /* synthetic */ MutableState $confirmDownloadFolder$delegate;
    public final /* synthetic */ GoogleDriveManager $drive;
    public final /* synthetic */ DriveFolderRef $folder;
    public final /* synthetic */ boolean $isRealFolder;
    public final /* synthetic */ Navigator $nav;
    public final /* synthetic */ int $r8$classId = 0;
    public final /* synthetic */ ContextScope $scope;
    public final /* synthetic */ List $songs;
    public final /* synthetic */ DriveBrowserState $state;
    public final /* synthetic */ List $subfolders;
    public final /* synthetic */ Theme $theme;

    public DriveBrowserViewKt$DriveBrowserView$3(DriveBrowserState driveBrowserState, boolean z, DriveFolderRef driveFolderRef, GoogleDriveManager googleDriveManager, Theme theme, ContextScope contextScope, List list, Navigator navigator, List list2, MutableState mutableState) {
        this.$state = driveBrowserState;
        this.$isRealFolder = z;
        this.$folder = driveFolderRef;
        this.$drive = googleDriveManager;
        this.$theme = theme;
        this.$scope = contextScope;
        this.$subfolders = list;
        this.$nav = navigator;
        this.$songs = list2;
        this.$confirmDownloadFolder$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                BoxScope ThemedScaffold = (BoxScope) obj;
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                int intValue = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedScaffold, "$this$ThemedScaffold");
                if ((intValue & 17) == 16 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    composerImpl.startReplaceGroup(-1891674268);
                    DriveBrowserState driveBrowserState = this.$state;
                    boolean changedInstance = composerImpl.changedInstance(driveBrowserState);
                    Object rememberedValue = composerImpl.rememberedValue();
                    if (changedInstance || rememberedValue == Composer$Companion.Empty) {
                        rememberedValue = new GoogleDriveAuth$connect$2(driveBrowserState, null, 2);
                        composerImpl.updateRememberedValue(rememberedValue);
                    }
                    composerImpl.end(false);
                    DurationKt.PullToRefresh((Function1) rememberedValue, SizeKt.FillWholeMaxSize, ThreadMap_jvmKt.rememberComposableLambda(2028874766, new DriveBrowserViewKt$DriveBrowserView$3(this.$isRealFolder, this.$folder, this.$drive, driveBrowserState, this.$theme, this.$scope, this.$subfolders, this.$nav, this.$songs, this.$confirmDownloadFolder$delegate), composerImpl), composerImpl, 432);
                }
                break;
            default:
                BoxScope PullToRefresh = (BoxScope) obj;
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                int intValue2 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(PullToRefresh, "$this$PullToRefresh");
                if ((intValue2 & 17) == 16 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    composerImpl2.startReplaceGroup(-1722839678);
                    boolean changed = composerImpl2.changed(this.$isRealFolder) | composerImpl2.changedInstance(this.$folder);
                    final GoogleDriveManager googleDriveManager = this.$drive;
                    boolean changedInstance2 = changed | composerImpl2.changedInstance(googleDriveManager);
                    final DriveBrowserState driveBrowserState2 = this.$state;
                    boolean changedInstance3 = changedInstance2 | composerImpl2.changedInstance(driveBrowserState2) | composerImpl2.changed(this.$theme);
                    final ContextScope contextScope = this.$scope;
                    boolean changedInstance4 = changedInstance3 | composerImpl2.changedInstance(contextScope) | composerImpl2.changedInstance(this.$subfolders) | composerImpl2.changedInstance(this.$nav) | composerImpl2.changedInstance(this.$songs);
                    Object rememberedValue2 = composerImpl2.rememberedValue();
                    if (changedInstance4 || rememberedValue2 == Composer$Companion.Empty) {
                        final MutableState mutableState = this.$confirmDownloadFolder$delegate;
                        final boolean z = this.$isRealFolder;
                        final DriveFolderRef driveFolderRef = this.$folder;
                        final List list = this.$subfolders;
                        final List list2 = this.$songs;
                        final Theme theme = this.$theme;
                        final Navigator navigator = this.$nav;
                        rememberedValue2 = new Function1() { // from class: com.sonora.player.ui.drive.DriveBrowserViewKt$DriveBrowserView$3$2$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                Theme theme2;
                                DriveBrowserState driveBrowserState3;
                                LazyListIntervalContent ThemedList = (LazyListIntervalContent) obj4;
                                Intrinsics.checkNotNullParameter(ThemedList, "$this$ThemedList");
                                boolean z2 = z;
                                DriveFolderRef driveFolderRef2 = driveFolderRef;
                                if (z2) {
                                    ListsKt.section$default(ThemedList, null, driveFolderRef2.getDisplayPath(), "actions", new ComposableLambdaImpl(542465406, new DSPHomeViewKt$SleepPresetGrid$1(googleDriveManager, driveFolderRef2, mutableState, 2), true), 9);
                                }
                                DriveBrowserState driveBrowserState4 = driveBrowserState2;
                                String str = (String) driveBrowserState4.loadError$delegate.getValue();
                                Theme theme3 = theme;
                                if (str != null) {
                                    theme2 = theme3;
                                    driveBrowserState3 = driveBrowserState4;
                                    ListsKt.section$default(ThemedList, null, null, "error", new ComposableLambdaImpl(180193845, new RootViewKt$RootView$6$1$1(contextScope, driveBrowserState4, theme3, str, 2), true), 11);
                                } else {
                                    theme2 = theme3;
                                    driveBrowserState3 = driveBrowserState4;
                                }
                                boolean booleanValue = ((Boolean) driveBrowserState3.isLoading$delegate.getValue()).booleanValue();
                                ParcelableSnapshotMutableState parcelableSnapshotMutableState = driveBrowserState3.hasLoaded$delegate;
                                if (booleanValue && !((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue()) {
                                    ListsKt.section$default(ThemedList, null, null, "loading", new ComposableLambdaImpl(-1276219210, new SheetsKt$ThemedSheet$1(theme2, 2), true), 11);
                                }
                                ListsKt.sectionItems(ThemedList, list, "Folders", null, new CoroutineContextKt$$ExternalSyntheticLambda0(20), new ComposableLambdaImpl(-1554177425, new DriveBrowserViewKt$DriveBrowserView$3$2$1$1$5(navigator, 0, driveFolderRef2), true));
                                List list3 = list2;
                                ListsKt.sectionItems(ThemedList, list3, list3.size() == 1 ? "1 Song" : ErrorCode$EnumUnboxingLocalUtility.m(" Songs", list3.size()), "Tap a song to download it. A tick means it is already on your phone.", new CoroutineContextKt$$ExternalSyntheticLambda0(21), new ComposableLambdaImpl(-353904922, new NowPlayingViewKt$TitleBlock$2(1, driveFolderRef2), true));
                                if (((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue() && ((List) driveBrowserState3.items$delegate.getValue()).isEmpty() && str == null) {
                                    ListsKt.section$default(ThemedList, null, null, "empty", new ComposableLambdaImpl(1562335031, new SheetsKt$ThemedSheet$1(theme2, 3), true), 11);
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        composerImpl2.updateRememberedValue(rememberedValue2);
                    }
                    composerImpl2.end(false);
                    ListsKt.ThemedList(null, null, null, false, null, (Function1) rememberedValue2, composerImpl2, 0, 31);
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public DriveBrowserViewKt$DriveBrowserView$3(boolean z, DriveFolderRef driveFolderRef, GoogleDriveManager googleDriveManager, DriveBrowserState driveBrowserState, Theme theme, ContextScope contextScope, List list, Navigator navigator, List list2, MutableState mutableState) {
        this.$isRealFolder = z;
        this.$folder = driveFolderRef;
        this.$drive = googleDriveManager;
        this.$state = driveBrowserState;
        this.$theme = theme;
        this.$scope = contextScope;
        this.$subfolders = list;
        this.$nav = navigator;
        this.$songs = list2;
        this.$confirmDownloadFolder$delegate = mutableState;
    }
}
