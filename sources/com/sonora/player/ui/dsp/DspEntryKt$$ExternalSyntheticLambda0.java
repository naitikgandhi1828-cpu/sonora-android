package com.sonora.player.ui.dsp;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import coil.ImageLoaders;
import coil.size.Dimension;
import coil.util.Bitmaps;
import coil.util.Collections;
import coil.util.Contexts;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationKt;
import okio.Okio;

/* loaded from: classes.dex */
public final /* synthetic */ class DspEntryKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Function0 f$0;
    public final /* synthetic */ int f$1;

    public /* synthetic */ DspEntryKt$$ExternalSyntheticLambda0(Function0 function0, int i, int i2) {
        this.$r8$classId = i2;
        this.f$0 = function0;
        this.f$1 = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        ComposerImpl composerImpl = (ComposerImpl) obj;
        ((Integer) obj2).intValue();
        switch (i) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                DspEntryKt.SleepTimerSheet(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
            case 1:
                DurationKt.DuplicateReviewSheet(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
            case 2:
                DspEntryKt.DSPSheet(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
            case 3:
                Bitmaps.NowPlayingScreen(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
            case 4:
                Collections.NowPlayingView(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
            case OffsetKt.Right /* 5 */:
                Okio.QueueSheet(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
            case OffsetKt.End /* 6 */:
                ImageLoaders.StorageSection(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
            case 7:
                Dimension.LyricsView(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
            default:
                Contexts.LyricsSheet(this.f$0, composerImpl, AnchoredGroupPath.updateChangedFlags(this.f$1 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
