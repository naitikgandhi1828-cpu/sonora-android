package com.sonora.player;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import coil.ImageLoaders;
import coil.size.Dimension;
import coil.util.Bitmaps;
import coil.util.Collections;
import coil.util.Contexts;
import coil.util.Lifecycles;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.browse.RootViewKt;
import com.sonora.player.ui.dsp.DSPHomeViewKt;
import com.sonora.player.ui.dsp.DspEntryKt;
import com.sonora.player.ui.player.MiniPlayerViewKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationKt;

/* loaded from: classes.dex */
public final /* synthetic */ class MainActivityKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ int f$0;

    public /* synthetic */ MainActivityKt$$ExternalSyntheticLambda0(int i, int i2) {
        this.$r8$classId = i2;
        this.f$0 = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        ComposerImpl composerImpl = (ComposerImpl) obj;
        ((Integer) obj2).intValue();
        switch (i) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Collections.AskForNotificationsOnce(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 1:
                Collections.AskForNotificationsOnce(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 2:
                ImageLoaders.PlaylistsView(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 3:
                ImageLoaders.AlbumsView(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 4:
                ImageLoaders.ArtistsView(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case OffsetKt.Right /* 5 */:
                ImageLoaders.GenresView(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case OffsetKt.End /* 6 */:
                DurationKt.Finished(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 7:
                DurationKt.DuplicateSettingsView(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 8:
                DurationKt.DuplicateReviewView(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case OffsetKt.Start /* 9 */:
                CloseableKt.FileDeletionHost(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case OffsetKt.Left /* 10 */:
                Dimension.BrowseGrid(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 11:
                Dimension.RecentSection(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 12:
                Dimension.RecentSection(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 13:
                Dimension.ScanBanner(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 14:
                Dimension.StatsFooter(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case OffsetKt.Horizontal /* 15 */:
                Dimension.QuickActions(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 16:
                Dimension.LibraryHomeView(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 17:
                RootViewKt.RootView(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 18:
                Contexts.SearchView(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 19:
                Lifecycles.GoogleDriveView(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 20:
                ImageLoaders.ProblemRows(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 21:
                ImageLoaders.SetupRows(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 22:
                ImageLoaders.DriveProgressBanner(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 23:
                ImageLoaders.GoogleDriveScreen(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 24:
                ImageLoaders.ConnectRows(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 25:
                ImageLoaders.AccountRows(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 26:
                DSPHomeViewKt.RouteCard(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 27:
                DspEntryKt.DSPHomeView(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 28:
                MiniPlayerViewKt.MiniProgress(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            default:
                Bitmaps.NowPlayingBackground(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
        }
        return Unit.INSTANCE;
    }
}
