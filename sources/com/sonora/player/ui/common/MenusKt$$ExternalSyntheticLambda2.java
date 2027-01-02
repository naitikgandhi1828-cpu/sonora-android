package com.sonora.player.ui.common;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Modifier;
import coil.size.Dimension;
import coil.util.Bitmaps;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.QueueModel$$ExternalSyntheticLambda2;
import com.sonora.player.library.Track;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.tags.online.OnlineLyrics;
import com.sonora.player.ui.dsp.DspEntryKt;
import com.sonora.player.ui.tags.LyricsModel;
import com.sonora.player.ui.tags.TagEditorField;
import com.sonora.player.ui.tags.TagEditorModel;
import java.util.List;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationKt;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final /* synthetic */ class MenusKt$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;
    public final /* synthetic */ int f$3;

    public /* synthetic */ MenusKt$$ExternalSyntheticLambda2(int i, int i2, Object obj, Object obj2, Object obj3) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = obj3;
        this.f$3 = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ComposerImpl composerImpl = (ComposerImpl) obj;
        Integer num = (Integer) obj2;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                num.getClass();
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.f$3 | 1);
                CloseableKt.MenuEntries((List) this.f$0, (Function0) this.f$1, (QueueModel$$ExternalSyntheticLambda2) this.f$2, composerImpl, updateChangedFlags);
                break;
            case 1:
                num.intValue();
                DurationKt.SongCopyCard((Track) this.f$0, (String) this.f$2, (Function0) this.f$1, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$3 | 1));
                break;
            case 2:
                num.getClass();
                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.f$3 | 1);
                DurationKt.PullToRefresh((Function1) this.f$0, (Modifier) this.f$1, (ComposableLambdaImpl) this.f$2, composerImpl, updateChangedFlags2);
                break;
            case 3:
                num.getClass();
                DspEntryKt.MenuPickerLabel((String) this.f$0, (Modifier) this.f$1, (Function1) this.f$2, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$3 | 1));
                break;
            case 4:
                num.intValue();
                DspEntryKt.BandSliders((AppSettings) this.f$0, (Integer) this.f$1, (Function1) this.f$2, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$3 | 1));
                break;
            case OffsetKt.Right /* 5 */:
                num.intValue();
                DspEntryKt.PresetSection((AppSettings) this.f$0, (Function0) this.f$1, (Function0) this.f$2, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$3 | 1));
                break;
            case OffsetKt.End /* 6 */:
                num.intValue();
                Bitmaps.SecondaryRow((Function0) this.f$1, (Function0) this.f$0, (Function0) this.f$2, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$3 | 1));
                break;
            case 7:
                num.getClass();
                int updateChangedFlags3 = AnchoredGroupPath.updateChangedFlags(this.f$3 | 1);
                Dimension.EmptyState((LyricsModel) this.f$0, (ContextScope) this.f$1, (Track) this.f$2, composerImpl, updateChangedFlags3);
                break;
            case 8:
                num.intValue();
                Dimension.FoundLyrics((LyricsModel) this.f$0, (OnlineLyrics) this.f$1, (Track) this.f$2, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$3 | 1));
                break;
            default:
                num.intValue();
                Collections.NumberField((TagEditorModel) this.f$0, (TagEditorField) this.f$1, (String) this.f$2, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$3 | 1));
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ MenusKt$$ExternalSyntheticLambda2(Track track, String str, Function0 function0, int i) {
        this.$r8$classId = 1;
        this.f$0 = track;
        this.f$2 = str;
        this.f$1 = function0;
        this.f$3 = i;
    }

    public /* synthetic */ MenusKt$$ExternalSyntheticLambda2(Function0 function0, Function0 function02, Function0 function03, int i) {
        this.$r8$classId = 6;
        this.f$1 = function0;
        this.f$0 = function02;
        this.f$2 = function03;
        this.f$3 = i;
    }
}
