package com.sonora.player;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import coil.ImageLoaders;
import coil.size.Dimension;
import coil.util.Collections;
import coil.util.Lifecycles;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.drive.DriveFolderRef;
import com.sonora.player.drive.GoogleDriveAuth;
import com.sonora.player.library.AlbumGroup;
import com.sonora.player.library.FolderNode;
import com.sonora.player.ui.browse.SongSelection;
import com.sonora.player.ui.browse.SongSelectionKt;
import com.sonora.player.ui.browse.TrackActions;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.settings.ThemePickerViewKt;
import com.sonora.player.ui.tags.TagEditorModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import okio.Okio;

/* loaded from: classes.dex */
public final /* synthetic */ class MainActivity$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ int f$1;

    public /* synthetic */ MainActivity$$ExternalSyntheticLambda1(int i, int i2, Object obj) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Unit unit = Unit.INSTANCE;
        Object obj3 = this.f$0;
        int i = this.f$1;
        int i2 = this.$r8$classId;
        ComposerImpl composerImpl = (ComposerImpl) obj;
        ((Integer) obj2).intValue();
        switch (i2) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                int i3 = MainActivity.$r8$clinit;
                ((MainActivity) obj3).KeepScreenAwake(AnchoredGroupPath.updateChangedFlags(i | 1), composerImpl);
                break;
            case 1:
                Dimension.DriveAuthHost((GoogleDriveAuth) obj3, composerImpl, AnchoredGroupPath.updateChangedFlags(i | 1));
                break;
            case 2:
                ImageLoaders.FolderBrowserView((FolderNode) obj3, composerImpl, AnchoredGroupPath.updateChangedFlags(i | 1));
                break;
            case 3:
                ImageLoaders.AlbumDetailView((AlbumGroup) obj3, composerImpl, AnchoredGroupPath.updateChangedFlags(i | 1));
                break;
            case 4:
                SongSelectionKt.SelectionCount((SongSelection) obj3, composerImpl, AnchoredGroupPath.updateChangedFlags(i | 1));
                break;
            case OffsetKt.Right /* 5 */:
                Lifecycles.TrackActionsHost((TrackActions) obj3, composerImpl, AnchoredGroupPath.updateChangedFlags(i | 1));
                break;
            case OffsetKt.End /* 6 */:
                Okio.DriveBrowserView((DriveFolderRef) obj3, composerImpl, AnchoredGroupPath.updateChangedFlags(i | 1));
                break;
            case 7:
                ThemePickerViewKt.ThemeChoiceRow((Theme) obj3, composerImpl, AnchoredGroupPath.updateChangedFlags(i | 1));
                break;
            default:
                Collections.TrackNumberRow((TagEditorModel) obj3, composerImpl, AnchoredGroupPath.updateChangedFlags(i | 1));
                break;
        }
        return unit;
    }
}
