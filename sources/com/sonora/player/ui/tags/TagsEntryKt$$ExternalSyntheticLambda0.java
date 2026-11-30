package com.sonora.player.ui.tags;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Modifier;
import coil.ImageLoaders;
import coil.util.Bitmaps;
import coil.util.Collections;
import coil.util.Contexts;
import coil.util.Lifecycles;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.drive.DriveFolderRef;
import com.sonora.player.drive.DriveItem;
import com.sonora.player.library.AlbumGroup;
import com.sonora.player.library.Track;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.ui.browse.PlayerTransition;
import com.sonora.player.ui.browse.SelectionDialogs;
import com.sonora.player.ui.browse.SongSelection;
import com.sonora.player.ui.browse.SongSelectionKt;
import com.sonora.player.ui.dsp.DspEntryKt;
import com.sonora.player.ui.dsp.StudioReverbViewKt;
import com.sonora.player.ui.player.Waveform;
import com.sonora.player.ui.settings.AppIconPickerViewKt;
import com.sonora.player.ui.settings.ThemePickerViewKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okio.Okio;

/* loaded from: classes.dex */
public final /* synthetic */ class TagsEntryKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ int f$2;

    public /* synthetic */ TagsEntryKt$$ExternalSyntheticLambda0(Object obj, Object obj2, int i, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ComposerImpl composerImpl = (ComposerImpl) obj;
        Integer num = (Integer) obj2;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                num.intValue();
                Contexts.TagEditorSheet((TagEditTarget) this.f$0, (Function0) this.f$1, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$2 | 1));
                break;
            case 1:
                num.intValue();
                ImageLoaders.AlbumSheet((AlbumGroup) this.f$0, (Function0) this.f$1, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$2 | 1));
                break;
            case 2:
                num.getClass();
                ImageLoaders.AlbumDetailScreen((AlbumGroup) this.f$0, (ComposableLambdaImpl) this.f$1, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$2 | 1));
                break;
            case 3:
                num.getClass();
                Bitmaps.PlayerTransitionOverlay((PlayerTransition) this.f$0, (Modifier) this.f$1, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$2 | 1));
                break;
            case 4:
                num.intValue();
                SongSelectionKt.SelectionDialogsHost((SongSelection) this.f$0, (SelectionDialogs) this.f$1, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$2 | 1));
                break;
            case OffsetKt.Right /* 5 */:
                num.intValue();
                SongSelectionKt.SelectAllButton((SongSelection) this.f$0, (Function0) this.f$1, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$2 | 1));
                break;
            case OffsetKt.End /* 6 */:
                num.intValue();
                Okio.StorageAccessAlert((Function0) this.f$1, (Function0) this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$2 | 1));
                break;
            case 7:
                num.intValue();
                Okio.DriveSongRow((DriveItem) this.f$0, (DriveFolderRef) this.f$1, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$2 | 1));
                break;
            case 8:
                num.getClass();
                Okio.DriveStateIcon((Contexts) this.f$0, (Modifier) this.f$1, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$2 | 1));
                break;
            case OffsetKt.Start /* 9 */:
                num.intValue();
                DspEntryKt.ResponseCurve((AppSettings) this.f$0, (Integer) this.f$1, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$2 | 1));
                break;
            case OffsetKt.Left /* 10 */:
                num.getClass();
                StudioReverbViewKt.StudioSection((String) this.f$0, (ComposableLambdaImpl) this.f$1, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$2 | 1));
                break;
            case 11:
                num.getClass();
                Lifecycles.SeekSection((Track) this.f$0, (Modifier) this.f$1, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$2 | 1));
                break;
            case 12:
                num.intValue();
                Lifecycles.WaveformBar((Track) this.f$0, (Waveform) this.f$1, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$2 | 1));
                break;
            case 13:
                num.getClass();
                AppIconPickerViewKt.IconGrid((ArrayList) this.f$0, (ComposableLambdaImpl) this.f$1, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$2 | 1));
                break;
            case 14:
                num.intValue();
                ThemePickerViewKt.SwatchRow((String) this.f$0, (Function1) this.f$1, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$2 | 1));
                break;
            default:
                num.intValue();
                Collections.TagEditorView((List) this.f$0, (Function0) this.f$1, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ TagsEntryKt$$ExternalSyntheticLambda0(Function0 function0, Function0 function02, int i) {
        this.$r8$classId = 6;
        this.f$1 = function0;
        this.f$0 = function02;
        this.f$2 = i;
    }
}
