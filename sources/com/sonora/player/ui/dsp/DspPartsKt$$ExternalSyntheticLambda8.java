package com.sonora.player.ui.dsp;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Modifier;
import coil.ImageLoaders;
import coil.util.Bitmaps;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.Track;
import com.sonora.player.ui.common.ComponentsKt;
import com.sonora.player.ui.player.NowPlayingMenuActions;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationKt;

/* loaded from: classes.dex */
public final /* synthetic */ class DspPartsKt$$ExternalSyntheticLambda8 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ boolean f$1;
    public final /* synthetic */ Object f$2;
    public final /* synthetic */ Object f$3;
    public final /* synthetic */ int f$4;

    public /* synthetic */ DspPartsKt$$ExternalSyntheticLambda8(Track track, String str, boolean z, Function0 function0, int i) {
        this.$r8$classId = 2;
        this.f$2 = track;
        this.f$0 = str;
        this.f$1 = z;
        this.f$3 = function0;
        this.f$4 = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Integer) obj2).getClass();
                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(this.f$4 | 1);
                String str = (String) this.f$0;
                Function1 function1 = (Function1) this.f$2;
                Modifier modifier = (Modifier) this.f$3;
                DspEntryKt.DspToggle(str, this.f$1, function1, modifier, (ComposerImpl) obj, updateChangedFlags);
                break;
            case 1:
                ((Integer) obj2).getClass();
                DurationKt.BigButton((String) this.f$0, (String) this.f$2, this.f$1, (Function0) this.f$3, (ComposerImpl) obj, AnchoredGroupPath.updateChangedFlags(this.f$4 | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                DurationKt.CopyLine((Track) this.f$2, (String) this.f$0, this.f$1, (Function0) this.f$3, (ComposerImpl) obj, AnchoredGroupPath.updateChangedFlags(this.f$4 | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(this.f$4 | 1);
                Modifier modifier2 = (Modifier) this.f$3;
                Function0 function0 = (Function0) this.f$2;
                ComponentsKt.Chip((String) this.f$0, this.f$1, modifier2, function0, (ComposerImpl) obj, updateChangedFlags2);
                break;
            case 4:
                ((Integer) obj2).getClass();
                int updateChangedFlags3 = AnchoredGroupPath.updateChangedFlags(this.f$4 | 1);
                ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) this.f$2;
                DurationKt.PullToRefresh(this.f$1, (Function0) this.f$0, (Modifier) this.f$3, composableLambdaImpl, (ComposerImpl) obj, updateChangedFlags3);
                break;
            case OffsetKt.Right /* 5 */:
                ((Integer) obj2).intValue();
                Bitmaps.Header((Track) this.f$0, this.f$1, (NowPlayingMenuActions) this.f$2, (Function0) this.f$3, (ComposerImpl) obj, AnchoredGroupPath.updateChangedFlags(this.f$4 | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                ImageLoaders.FoldersSection(this.f$1, (Function0) this.f$0, (Function0) this.f$3, (Function1) this.f$2, (ComposerImpl) obj, AnchoredGroupPath.updateChangedFlags(this.f$4 | 1));
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ DspPartsKt$$ExternalSyntheticLambda8(Object obj, boolean z, Object obj2, Object obj3, int i, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = z;
        this.f$2 = obj2;
        this.f$3 = obj3;
        this.f$4 = i;
    }

    public /* synthetic */ DspPartsKt$$ExternalSyntheticLambda8(String str, String str2, boolean z, Function0 function0, int i) {
        this.$r8$classId = 1;
        this.f$0 = str;
        this.f$2 = str2;
        this.f$1 = z;
        this.f$3 = function0;
        this.f$4 = i;
    }

    public /* synthetic */ DspPartsKt$$ExternalSyntheticLambda8(String str, boolean z, Modifier modifier, Function0 function0, int i) {
        this.$r8$classId = 3;
        this.f$0 = str;
        this.f$1 = z;
        this.f$3 = modifier;
        this.f$2 = function0;
        this.f$4 = i;
    }

    public /* synthetic */ DspPartsKt$$ExternalSyntheticLambda8(boolean z, Function0 function0, Object obj, Function function, int i, int i2) {
        this.$r8$classId = i2;
        this.f$1 = z;
        this.f$0 = function0;
        this.f$3 = obj;
        this.f$2 = function;
        this.f$4 = i;
    }
}
