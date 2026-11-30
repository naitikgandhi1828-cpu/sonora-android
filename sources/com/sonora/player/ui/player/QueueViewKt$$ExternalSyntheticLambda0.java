package com.sonora.player.ui.player;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import coil.ImageLoaders;
import coil.util.Bitmaps;
import coil.util.Collections;
import coil.util.Lifecycles;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.signin.zaa;
import com.sonora.player.ui.settings.AppIconPickerViewKt;
import com.sonora.player.ui.settings.ThemePickerViewKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import okio.Okio;

/* loaded from: classes.dex */
public final /* synthetic */ class QueueViewKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ int f$0;

    public /* synthetic */ QueueViewKt$$ExternalSyntheticLambda0(int i, int i2) {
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
                Okio.QueueTab(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 1:
                Bitmaps.TransportRow(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 2:
                Bitmaps.BackdropGradients(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 3:
                Bitmaps.BottomBar(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 4:
                Collections.QueueView(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case OffsetKt.Right /* 5 */:
                Okio.QueueTimeLeft(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case OffsetKt.End /* 6 */:
                Okio.QueueMenu(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 7:
                Okio.QueueHeader(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 8:
                Lifecycles.TimeLabels(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case OffsetKt.Start /* 9 */:
                Lifecycles.SliderSeek(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case OffsetKt.Left /* 10 */:
                AppIconPickerViewKt.AppIconPickerView(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 11:
                ImageLoaders.DriveSection(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 12:
                ImageLoaders.ArtworkSection(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 13:
                ImageLoaders.DuplicatesSection(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 14:
                ImageLoaders.AboutSection(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case OffsetKt.Horizontal /* 15 */:
                ImageLoaders.SoundSection(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 16:
                ImageLoaders.BatterySection(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 17:
                ImageLoaders.AppearanceSection(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 18:
                ImageLoaders.PlaybackSection(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 19:
                ImageLoaders.LibrarySection(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 20:
                ImageLoaders.ScanProgressRow(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 21:
                ImageLoaders.SettingsView(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            case 22:
                ThemePickerViewKt.ThemePickerView(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
            default:
                zaa.VisualEffectsView(AnchoredGroupPath.updateChangedFlags(this.f$0 | 1), composerImpl);
                break;
        }
        return Unit.INSTANCE;
    }
}
