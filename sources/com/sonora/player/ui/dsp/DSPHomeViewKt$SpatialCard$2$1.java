package com.sonora.player.ui.dsp;

import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.settings.ReverbPreset;
import com.sonora.player.settings.SpatialPreset;
import com.sonora.player.ui.browse.BrowseViewsKt$$ExternalSyntheticLambda16;
import com.sonora.player.ui.common.ListsKt;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda0;
import kotlin.UIntArray;
import kotlin.Unit;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DSPHomeViewKt$SpatialCard$2$1 implements Function2 {
    public final /* synthetic */ boolean $enabled;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $settings;

    public /* synthetic */ DSPHomeViewKt$SpatialCard$2$1(int i, AppSettings appSettings, boolean z) {
        this.$r8$classId = i;
        this.$settings = appSettings;
        this.$enabled = z;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ComposerImpl composerImpl = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    EnumEntriesList enumEntriesList = SpatialPreset.$ENTRIES;
                    enumEntriesList.getClass();
                    UIntArray.Iterator iterator = new UIntArray.Iterator(4, enumEntriesList);
                    while (iterator.hasNext()) {
                        SpatialPreset spatialPreset = (SpatialPreset) iterator.next();
                        String str = spatialPreset.label;
                        composerImpl.startReplaceGroup(-356674586);
                        Object obj3 = (AppSettings) this.$settings;
                        boolean changedInstance = composerImpl.changedInstance(obj3) | composerImpl.changed(spatialPreset);
                        Object rememberedValue = composerImpl.rememberedValue();
                        if (changedInstance || rememberedValue == Composer$Companion.Empty) {
                            rememberedValue = new MenusKt$$ExternalSyntheticLambda0(obj3, 26, spatialPreset);
                            composerImpl.updateRememberedValue(rememberedValue);
                        }
                        composerImpl.end(false);
                        DspEntryKt.m703PresetButton4EFweAY(str, false, (Function0) rememberedValue, null, this.$enabled, null, 0.0f, 0.0f, composerImpl, 48);
                    }
                }
                break;
            case 1:
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    for (ReverbPreset reverbPreset : ReverbPreset.all) {
                        String str2 = reverbPreset.name;
                        AppSettings appSettings = (AppSettings) this.$settings;
                        boolean areEqual = Intrinsics.areEqual(appSettings.getReverbPresetName(), reverbPreset.name);
                        composerImpl2.startReplaceGroup(-27360159);
                        boolean changedInstance2 = composerImpl2.changedInstance(appSettings) | composerImpl2.changed(reverbPreset);
                        Object rememberedValue2 = composerImpl2.rememberedValue();
                        if (changedInstance2 || rememberedValue2 == Composer$Companion.Empty) {
                            rememberedValue2 = new MenusKt$$ExternalSyntheticLambda0(appSettings, 24, reverbPreset);
                            composerImpl2.updateRememberedValue(rememberedValue2);
                        }
                        composerImpl2.end(false);
                        DspEntryKt.m703PresetButton4EFweAY(str2, areEqual, (Function0) rememberedValue2, null, this.$enabled, null, 0.0f, 0.0f, composerImpl2, 0);
                    }
                }
                break;
            default:
                ComposerImpl composerImpl3 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    composerImpl3.startReplaceGroup(-2141014033);
                    MediaLibrary mediaLibrary = (MediaLibrary) this.$settings;
                    boolean changedInstance3 = composerImpl3.changedInstance(mediaLibrary);
                    Object rememberedValue3 = composerImpl3.rememberedValue();
                    if (changedInstance3 || rememberedValue3 == Composer$Companion.Empty) {
                        rememberedValue3 = new BrowseViewsKt$$ExternalSyntheticLambda16(mediaLibrary, 2);
                        composerImpl3.updateRememberedValue(rememberedValue3);
                    }
                    composerImpl3.end(false);
                    ListsKt.ToggleRow("Merge duplicate songs", this.$enabled, (Function1) rememberedValue3, null, null, null, false, composerImpl3, 6, 120);
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public DSPHomeViewKt$SpatialCard$2$1(boolean z, MediaLibrary mediaLibrary) {
        this.$r8$classId = 2;
        this.$enabled = z;
        this.$settings = mediaLibrary;
    }
}
