package com.sonora.player.ui.player;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.settings.ArtworkShape;
import com.sonora.player.settings.FontStyle;
import com.sonora.player.settings.PowerMode;
import com.sonora.player.settings.RepeatMode;
import com.sonora.player.settings.ShuffleMode;
import com.sonora.player.settings.VisualizerStyle;
import com.sonora.player.ui.common.ListsKt;
import com.sonora.player.ui.dsp.StudioReverbViewKt;
import com.sonora.player.ui.player.QueueViewKt$$ExternalSyntheticLambda11;
import kotlin.Unit;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.time.DurationKt;
import kotlinx.serialization.json.JsonObject$$ExternalSyntheticLambda0;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final /* synthetic */ class QueueViewKt$$ExternalSyntheticLambda11 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ AppSettings f$0;

    public /* synthetic */ QueueViewKt$$ExternalSyntheticLambda11(AppSettings appSettings, int i) {
        this.$r8$classId = i;
        this.f$0 = appSettings;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ShuffleMode it = (ShuffleMode) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                this.f$0.setShuffleMode(it);
                break;
            case 1:
                Double d = (Double) obj;
                d.doubleValue();
                AppSettings appSettings = this.f$0;
                appSettings.studioBassDecay$delegate.setValue(AppSettings.$$delegatedProperties[51], d);
                StudioReverbViewKt.access$markCustom(appSettings);
                break;
            case 2:
                Double d2 = (Double) obj;
                d2.doubleValue();
                AppSettings appSettings2 = this.f$0;
                appSettings2.studioTrebleDecay$delegate.setValue(AppSettings.$$delegatedProperties[52], d2);
                StudioReverbViewKt.access$markCustom(appSettings2);
                break;
            case 3:
                Double d3 = (Double) obj;
                d3.doubleValue();
                AppSettings appSettings3 = this.f$0;
                appSettings3.studioLowCut$delegate.setValue(AppSettings.$$delegatedProperties[53], d3);
                StudioReverbViewKt.access$markCustom(appSettings3);
                break;
            case 4:
                Double d4 = (Double) obj;
                d4.doubleValue();
                AppSettings appSettings4 = this.f$0;
                appSettings4.studioHighCut$delegate.setValue(AppSettings.$$delegatedProperties[54], d4);
                StudioReverbViewKt.access$markCustom(appSettings4);
                break;
            case OffsetKt.Right /* 5 */:
                RepeatMode it2 = (RepeatMode) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                this.f$0.setRepeatMode(it2);
                break;
            case OffsetKt.End /* 6 */:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                AppSettings appSettings5 = this.f$0;
                appSettings5.downloadMissingArtwork$delegate.setValue(AppSettings.$$delegatedProperties[82], bool);
                break;
            case 7:
                PowerMode it3 = (PowerMode) obj;
                Intrinsics.checkNotNullParameter(it3, "it");
                AppSettings appSettings6 = this.f$0;
                appSettings6.powerMode$delegate.setValue(AppSettings.$$delegatedProperties[100], it3);
                break;
            case 8:
                FontStyle it4 = (FontStyle) obj;
                Intrinsics.checkNotNullParameter(it4, "it");
                AppSettings appSettings7 = this.f$0;
                appSettings7.fontStyle$delegate.setValue(AppSettings.$$delegatedProperties[98], it4);
                break;
            case OffsetKt.Start /* 9 */:
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                AppSettings appSettings8 = this.f$0;
                appSettings8.useAlbumArtColors$delegate.setValue(AppSettings.$$delegatedProperties[85], bool2);
                break;
            case OffsetKt.Left /* 10 */:
                Boolean bool3 = (Boolean) obj;
                bool3.getClass();
                AppSettings appSettings9 = this.f$0;
                appSettings9.showWaveformSeekBar$delegate.setValue(AppSettings.$$delegatedProperties[86], bool3);
                break;
            case 11:
                Boolean bool4 = (Boolean) obj;
                bool4.getClass();
                AppSettings appSettings10 = this.f$0;
                appSettings10.keepScreenAwake$delegate.setValue(AppSettings.$$delegatedProperties[89], bool4);
                break;
            case 12:
                Boolean bool5 = (Boolean) obj;
                bool5.getClass();
                AppSettings appSettings11 = this.f$0;
                appSettings11.gaplessEnabled$delegate.setValue(AppSettings.$$delegatedProperties[0], bool5);
                break;
            case 13:
                Double d5 = (Double) obj;
                d5.getClass();
                AppSettings appSettings12 = this.f$0;
                appSettings12.rewindOnPrevSeconds$delegate.setValue(AppSettings.$$delegatedProperties[9], d5);
                break;
            case 14:
                Boolean bool6 = (Boolean) obj;
                bool6.getClass();
                AppSettings appSettings13 = this.f$0;
                appSettings13.crossfadeEnabled$delegate.setValue(AppSettings.$$delegatedProperties[1], bool6);
                break;
            case OffsetKt.Horizontal /* 15 */:
                Double d6 = (Double) obj;
                d6.getClass();
                AppSettings appSettings14 = this.f$0;
                appSettings14.crossfadeSeconds$delegate.setValue(AppSettings.$$delegatedProperties[2], d6);
                break;
            case 16:
                Boolean bool7 = (Boolean) obj;
                bool7.getClass();
                AppSettings appSettings15 = this.f$0;
                appSettings15.crossfadeOnManualSkipOnly$delegate.setValue(AppSettings.$$delegatedProperties[3], bool7);
                break;
            case 17:
                Boolean bool8 = (Boolean) obj;
                bool8.getClass();
                AppSettings appSettings16 = this.f$0;
                appSettings16.fadeOnPauseResume$delegate.setValue(AppSettings.$$delegatedProperties[4], bool8);
                break;
            case 18:
                Boolean bool9 = (Boolean) obj;
                bool9.getClass();
                AppSettings appSettings17 = this.f$0;
                appSettings17.pauseOnDisconnect$delegate.setValue(AppSettings.$$delegatedProperties[7], bool9);
                break;
            case 19:
                Boolean bool10 = (Boolean) obj;
                bool10.getClass();
                AppSettings appSettings18 = this.f$0;
                appSettings18.resumeOnHeadphones$delegate.setValue(AppSettings.$$delegatedProperties[6], bool10);
                break;
            case 20:
                Boolean bool11 = (Boolean) obj;
                bool11.getClass();
                AppSettings appSettings19 = this.f$0;
                appSettings19.resumeOnLaunch$delegate.setValue(AppSettings.$$delegatedProperties[12], bool11);
                break;
            case 21:
                Boolean bool12 = (Boolean) obj;
                bool12.getClass();
                AppSettings appSettings20 = this.f$0;
                appSettings20.lockScreenSkipButtons$delegate.setValue(AppSettings.$$delegatedProperties[13], bool12);
                break;
            case 22:
                Double d7 = (Double) obj;
                d7.getClass();
                AppSettings appSettings21 = this.f$0;
                appSettings21.seekStepSeconds$delegate.setValue(AppSettings.$$delegatedProperties[8], d7);
                break;
            case 23:
                Boolean bool13 = (Boolean) obj;
                bool13.getClass();
                AppSettings appSettings22 = this.f$0;
                appSettings22.parseCueSheets$delegate.setValue(AppSettings.$$delegatedProperties[76], bool13);
                break;
            case 24:
                Boolean bool14 = (Boolean) obj;
                bool14.getClass();
                AppSettings appSettings23 = this.f$0;
                appSettings23.importM3U$delegate.setValue(AppSettings.$$delegatedProperties[77], bool14);
                break;
            case 25:
                Double d8 = (Double) obj;
                d8.getClass();
                AppSettings appSettings24 = this.f$0;
                appSettings24.minimumTrackSeconds$delegate.setValue(AppSettings.$$delegatedProperties[81], d8);
                break;
            case 26:
                LazyListIntervalContent ThemedList = (LazyListIntervalContent) obj;
                Intrinsics.checkNotNullParameter(ThemedList, "$this$ThemedList");
                final AppSettings appSettings25 = this.f$0;
                final int i = 0;
                ListsKt.section$default(ThemedList, "Now Playing Artwork", "Breathing shrinks the cover slightly when paused. Glow swaps the dark shadow for one in the album's colour.", "artwork", new ComposableLambdaImpl(896037070, new Function2() { // from class: com.sonora.player.ui.settings.VisualEffectsViewKt$VisualEffectsView$1$1$1$1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        switch (i) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                ComposerImpl composerImpl = (ComposerImpl) obj2;
                                if ((((Number) obj3).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                                    composerImpl.skipToGroupEnd();
                                } else {
                                    EnumEntriesList enumEntriesList = ArtworkShape.$ENTRIES;
                                    AppSettings appSettings26 = appSettings25;
                                    ArtworkShape artworkShape = appSettings26.getArtworkShape();
                                    composerImpl.startReplaceGroup(922719320);
                                    boolean changedInstance = composerImpl.changedInstance(appSettings26);
                                    Object rememberedValue = composerImpl.rememberedValue();
                                    Object obj4 = Composer$Companion.Empty;
                                    if (changedInstance || rememberedValue == obj4) {
                                        rememberedValue = new QueueViewKt$$ExternalSyntheticLambda11(appSettings26, 27);
                                        composerImpl.updateRememberedValue(rememberedValue);
                                    }
                                    Function1 function1 = (Function1) rememberedValue;
                                    Object m = ErrorCode$EnumUnboxingLocalUtility.m(922721575, composerImpl, false);
                                    if (m == obj4) {
                                        m = new JsonObject$$ExternalSyntheticLambda0(11);
                                        composerImpl.updateRememberedValue(m);
                                    }
                                    Function1 function12 = (Function1) m;
                                    Object m2 = ErrorCode$EnumUnboxingLocalUtility.m(922722054, composerImpl, false);
                                    if (m2 == obj4) {
                                        m2 = new JsonObject$$ExternalSyntheticLambda0(12);
                                        composerImpl.updateRememberedValue(m2);
                                    }
                                    composerImpl.end(false);
                                    ListsKt.PickerRow("Shape", enumEntriesList, artworkShape, function1, null, null, false, false, function12, (Function1) m2, composerImpl, 905969670, 240);
                                    KProperty[] kPropertyArr = AppSettings.$$delegatedProperties;
                                    boolean booleanValue = ((Boolean) appSettings26.breathingArtwork$delegate.getValue(kPropertyArr[95])).booleanValue();
                                    composerImpl.startReplaceGroup(922724860);
                                    boolean changedInstance2 = composerImpl.changedInstance(appSettings26);
                                    Object rememberedValue2 = composerImpl.rememberedValue();
                                    if (changedInstance2 || rememberedValue2 == obj4) {
                                        rememberedValue2 = new QueueViewKt$$ExternalSyntheticLambda11(appSettings26, 28);
                                        composerImpl.updateRememberedValue(rememberedValue2);
                                    }
                                    composerImpl.end(false);
                                    ListsKt.ToggleRow("Breathing artwork", booleanValue, (Function1) rememberedValue2, null, null, null, false, composerImpl, 6, 120);
                                    boolean booleanValue2 = ((Boolean) appSettings26.artworkGlow$delegate.getValue(kPropertyArr[96])).booleanValue();
                                    composerImpl.startReplaceGroup(922728087);
                                    boolean changedInstance3 = composerImpl.changedInstance(appSettings26);
                                    Object rememberedValue3 = composerImpl.rememberedValue();
                                    if (changedInstance3 || rememberedValue3 == obj4) {
                                        rememberedValue3 = new QueueViewKt$$ExternalSyntheticLambda11(appSettings26, 29);
                                        composerImpl.updateRememberedValue(rememberedValue3);
                                    }
                                    composerImpl.end(false);
                                    ListsKt.ToggleRow("Coloured glow", booleanValue2, (Function1) rememberedValue3, null, null, null, false, composerImpl, 6, 120);
                                }
                                break;
                            case 1:
                                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                                if ((((Number) obj3).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                                    composerImpl2.skipToGroupEnd();
                                } else {
                                    final AppSettings appSettings27 = appSettings25;
                                    boolean blurredArtBackground = appSettings27.getBlurredArtBackground();
                                    composerImpl2.startReplaceGroup(922741824);
                                    boolean changedInstance4 = composerImpl2.changedInstance(appSettings27);
                                    Object rememberedValue4 = composerImpl2.rememberedValue();
                                    NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
                                    if (changedInstance4 || rememberedValue4 == neverEqualPolicy) {
                                        final int i2 = 0;
                                        rememberedValue4 = new Function1() { // from class: com.sonora.player.ui.settings.VisualEffectsViewKt$VisualEffectsView$1$1$1$2$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj5) {
                                                switch (i2) {
                                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                        Boolean bool15 = (Boolean) obj5;
                                                        bool15.getClass();
                                                        AppSettings appSettings28 = appSettings27;
                                                        appSettings28.blurredArtBackground$delegate.setValue(AppSettings.$$delegatedProperties[88], bool15);
                                                        break;
                                                    case 1:
                                                        Boolean bool16 = (Boolean) obj5;
                                                        bool16.getClass();
                                                        AppSettings appSettings29 = appSettings27;
                                                        appSettings29.ambientBackground$delegate.setValue(AppSettings.$$delegatedProperties[94], bool16);
                                                        break;
                                                    case 2:
                                                        Boolean bool17 = (Boolean) obj5;
                                                        bool17.getClass();
                                                        AppSettings appSettings30 = appSettings27;
                                                        appSettings30.showVisualizer$delegate.setValue(AppSettings.$$delegatedProperties[87], bool17);
                                                        break;
                                                    case 3:
                                                        VisualizerStyle it5 = (VisualizerStyle) obj5;
                                                        Intrinsics.checkNotNullParameter(it5, "it");
                                                        AppSettings appSettings31 = appSettings27;
                                                        appSettings31.visualizerStyle$delegate.setValue(AppSettings.$$delegatedProperties[97], it5);
                                                        break;
                                                    default:
                                                        Boolean bool18 = (Boolean) obj5;
                                                        bool18.getClass();
                                                        AppSettings appSettings32 = appSettings27;
                                                        appSettings32.glassControls$delegate.setValue(AppSettings.$$delegatedProperties[99], bool18);
                                                        break;
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        };
                                        composerImpl2.updateRememberedValue(rememberedValue4);
                                    }
                                    composerImpl2.end(false);
                                    ListsKt.ToggleRow("Blurred art background", blurredArtBackground, (Function1) rememberedValue4, null, null, null, false, composerImpl2, 6, 120);
                                    boolean ambientBackground = appSettings27.getAmbientBackground();
                                    composerImpl2.startReplaceGroup(922745565);
                                    boolean changedInstance5 = composerImpl2.changedInstance(appSettings27);
                                    Object rememberedValue5 = composerImpl2.rememberedValue();
                                    if (changedInstance5 || rememberedValue5 == neverEqualPolicy) {
                                        final int i3 = 1;
                                        rememberedValue5 = new Function1() { // from class: com.sonora.player.ui.settings.VisualEffectsViewKt$VisualEffectsView$1$1$1$2$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj5) {
                                                switch (i3) {
                                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                        Boolean bool15 = (Boolean) obj5;
                                                        bool15.getClass();
                                                        AppSettings appSettings28 = appSettings27;
                                                        appSettings28.blurredArtBackground$delegate.setValue(AppSettings.$$delegatedProperties[88], bool15);
                                                        break;
                                                    case 1:
                                                        Boolean bool16 = (Boolean) obj5;
                                                        bool16.getClass();
                                                        AppSettings appSettings29 = appSettings27;
                                                        appSettings29.ambientBackground$delegate.setValue(AppSettings.$$delegatedProperties[94], bool16);
                                                        break;
                                                    case 2:
                                                        Boolean bool17 = (Boolean) obj5;
                                                        bool17.getClass();
                                                        AppSettings appSettings30 = appSettings27;
                                                        appSettings30.showVisualizer$delegate.setValue(AppSettings.$$delegatedProperties[87], bool17);
                                                        break;
                                                    case 3:
                                                        VisualizerStyle it5 = (VisualizerStyle) obj5;
                                                        Intrinsics.checkNotNullParameter(it5, "it");
                                                        AppSettings appSettings31 = appSettings27;
                                                        appSettings31.visualizerStyle$delegate.setValue(AppSettings.$$delegatedProperties[97], it5);
                                                        break;
                                                    default:
                                                        Boolean bool18 = (Boolean) obj5;
                                                        bool18.getClass();
                                                        AppSettings appSettings32 = appSettings27;
                                                        appSettings32.glassControls$delegate.setValue(AppSettings.$$delegatedProperties[99], bool18);
                                                        break;
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        };
                                        composerImpl2.updateRememberedValue(rememberedValue5);
                                    }
                                    composerImpl2.end(false);
                                    ListsKt.ToggleRow("Ambient colour glow", ambientBackground, (Function1) rememberedValue5, null, null, null, false, composerImpl2, 6, 120);
                                    if (appSettings27.getAmbientBackground() && appSettings27.getBatterySaverActive()) {
                                        ListsKt.m692NoticeRowww6aTOc("Battery Saver is on — the glow stays still", null, "battery.100percent.bolt", 0L, composerImpl2, 390);
                                    }
                                }
                                break;
                            case 2:
                                ComposerImpl composerImpl3 = (ComposerImpl) obj2;
                                if ((((Number) obj3).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                                    composerImpl3.skipToGroupEnd();
                                } else {
                                    final AppSettings appSettings28 = appSettings25;
                                    boolean showVisualizer = appSettings28.getShowVisualizer();
                                    composerImpl3.startReplaceGroup(922763866);
                                    boolean changedInstance6 = composerImpl3.changedInstance(appSettings28);
                                    Object rememberedValue6 = composerImpl3.rememberedValue();
                                    Object obj5 = Composer$Companion.Empty;
                                    if (changedInstance6 || rememberedValue6 == obj5) {
                                        final int i4 = 2;
                                        rememberedValue6 = new Function1() { // from class: com.sonora.player.ui.settings.VisualEffectsViewKt$VisualEffectsView$1$1$1$2$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj52) {
                                                switch (i4) {
                                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                        Boolean bool15 = (Boolean) obj52;
                                                        bool15.getClass();
                                                        AppSettings appSettings282 = appSettings28;
                                                        appSettings282.blurredArtBackground$delegate.setValue(AppSettings.$$delegatedProperties[88], bool15);
                                                        break;
                                                    case 1:
                                                        Boolean bool16 = (Boolean) obj52;
                                                        bool16.getClass();
                                                        AppSettings appSettings29 = appSettings28;
                                                        appSettings29.ambientBackground$delegate.setValue(AppSettings.$$delegatedProperties[94], bool16);
                                                        break;
                                                    case 2:
                                                        Boolean bool17 = (Boolean) obj52;
                                                        bool17.getClass();
                                                        AppSettings appSettings30 = appSettings28;
                                                        appSettings30.showVisualizer$delegate.setValue(AppSettings.$$delegatedProperties[87], bool17);
                                                        break;
                                                    case 3:
                                                        VisualizerStyle it5 = (VisualizerStyle) obj52;
                                                        Intrinsics.checkNotNullParameter(it5, "it");
                                                        AppSettings appSettings31 = appSettings28;
                                                        appSettings31.visualizerStyle$delegate.setValue(AppSettings.$$delegatedProperties[97], it5);
                                                        break;
                                                    default:
                                                        Boolean bool18 = (Boolean) obj52;
                                                        bool18.getClass();
                                                        AppSettings appSettings32 = appSettings28;
                                                        appSettings32.glassControls$delegate.setValue(AppSettings.$$delegatedProperties[99], bool18);
                                                        break;
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        };
                                        composerImpl3.updateRememberedValue(rememberedValue6);
                                    }
                                    composerImpl3.end(false);
                                    ListsKt.ToggleRow("Spectrum visualizer", showVisualizer, (Function1) rememberedValue6, null, null, null, false, composerImpl3, 6, 120);
                                    if (appSettings28.getShowVisualizer()) {
                                        Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(SizeKt.FillWholeMaxWidth, 16, 8);
                                        MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                                        int i5 = composerImpl3.compoundKeyHash;
                                        PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl3.currentCompositionLocalScope();
                                        Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl3, m91paddingVpY3zN4);
                                        ComposeUiNode.Companion.getClass();
                                        Function0 function0 = ComposeUiNode.Companion.Constructor;
                                        composerImpl3.startReusableNode();
                                        if (composerImpl3.inserting) {
                                            composerImpl3.createNode(function0);
                                        } else {
                                            composerImpl3.useNode();
                                        }
                                        AnchoredGroupPath.m237setimpl(composerImpl3, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                        AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                        if (composerImpl3.inserting || !Intrinsics.areEqual(composerImpl3.rememberedValue(), Integer.valueOf(i5))) {
                                            Scale$$ExternalSyntheticOutline0.m(i5, composerImpl3, i5, composeUiNode$Companion$SetModifier$1);
                                        }
                                        AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier, ComposeUiNode.Companion.SetModifier);
                                        EnumEntriesList enumEntriesList2 = VisualizerStyle.$ENTRIES;
                                        VisualizerStyle visualizerStyle = (VisualizerStyle) appSettings28.visualizerStyle$delegate.getValue(AppSettings.$$delegatedProperties[97]);
                                        composerImpl3.startReplaceGroup(-1407818790);
                                        boolean changedInstance7 = composerImpl3.changedInstance(appSettings28);
                                        Object rememberedValue7 = composerImpl3.rememberedValue();
                                        if (changedInstance7 || rememberedValue7 == obj5) {
                                            final int i6 = 3;
                                            rememberedValue7 = new Function1() { // from class: com.sonora.player.ui.settings.VisualEffectsViewKt$VisualEffectsView$1$1$1$2$$ExternalSyntheticLambda0
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj52) {
                                                    switch (i6) {
                                                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                            Boolean bool15 = (Boolean) obj52;
                                                            bool15.getClass();
                                                            AppSettings appSettings282 = appSettings28;
                                                            appSettings282.blurredArtBackground$delegate.setValue(AppSettings.$$delegatedProperties[88], bool15);
                                                            break;
                                                        case 1:
                                                            Boolean bool16 = (Boolean) obj52;
                                                            bool16.getClass();
                                                            AppSettings appSettings29 = appSettings28;
                                                            appSettings29.ambientBackground$delegate.setValue(AppSettings.$$delegatedProperties[94], bool16);
                                                            break;
                                                        case 2:
                                                            Boolean bool17 = (Boolean) obj52;
                                                            bool17.getClass();
                                                            AppSettings appSettings30 = appSettings28;
                                                            appSettings30.showVisualizer$delegate.setValue(AppSettings.$$delegatedProperties[87], bool17);
                                                            break;
                                                        case 3:
                                                            VisualizerStyle it5 = (VisualizerStyle) obj52;
                                                            Intrinsics.checkNotNullParameter(it5, "it");
                                                            AppSettings appSettings31 = appSettings28;
                                                            appSettings31.visualizerStyle$delegate.setValue(AppSettings.$$delegatedProperties[97], it5);
                                                            break;
                                                        default:
                                                            Boolean bool18 = (Boolean) obj52;
                                                            bool18.getClass();
                                                            AppSettings appSettings32 = appSettings28;
                                                            appSettings32.glassControls$delegate.setValue(AppSettings.$$delegatedProperties[99], bool18);
                                                            break;
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            };
                                            composerImpl3.updateRememberedValue(rememberedValue7);
                                        }
                                        Function1 function13 = (Function1) rememberedValue7;
                                        Object m3 = ErrorCode$EnumUnboxingLocalUtility.m(-1407817691, composerImpl3, false);
                                        if (m3 == obj5) {
                                            m3 = new JsonObject$$ExternalSyntheticLambda0(13);
                                            composerImpl3.updateRememberedValue(m3);
                                        }
                                        composerImpl3.end(false);
                                        DurationKt.SegmentedPicker(enumEntriesList2, visualizerStyle, function13, null, false, (Function1) m3, composerImpl3, 196608, 24);
                                        composerImpl3.end(true);
                                    }
                                }
                                break;
                            default:
                                ComposerImpl composerImpl4 = (ComposerImpl) obj2;
                                if ((((Number) obj3).intValue() & 3) == 2 && composerImpl4.getSkipping()) {
                                    composerImpl4.skipToGroupEnd();
                                } else {
                                    final AppSettings appSettings29 = appSettings25;
                                    boolean glassControls = appSettings29.getGlassControls();
                                    composerImpl4.startReplaceGroup(922788057);
                                    boolean changedInstance8 = composerImpl4.changedInstance(appSettings29);
                                    Object rememberedValue8 = composerImpl4.rememberedValue();
                                    if (changedInstance8 || rememberedValue8 == Composer$Companion.Empty) {
                                        final int i7 = 4;
                                        rememberedValue8 = new Function1() { // from class: com.sonora.player.ui.settings.VisualEffectsViewKt$VisualEffectsView$1$1$1$2$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj52) {
                                                switch (i7) {
                                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                        Boolean bool15 = (Boolean) obj52;
                                                        bool15.getClass();
                                                        AppSettings appSettings282 = appSettings29;
                                                        appSettings282.blurredArtBackground$delegate.setValue(AppSettings.$$delegatedProperties[88], bool15);
                                                        break;
                                                    case 1:
                                                        Boolean bool16 = (Boolean) obj52;
                                                        bool16.getClass();
                                                        AppSettings appSettings292 = appSettings29;
                                                        appSettings292.ambientBackground$delegate.setValue(AppSettings.$$delegatedProperties[94], bool16);
                                                        break;
                                                    case 2:
                                                        Boolean bool17 = (Boolean) obj52;
                                                        bool17.getClass();
                                                        AppSettings appSettings30 = appSettings29;
                                                        appSettings30.showVisualizer$delegate.setValue(AppSettings.$$delegatedProperties[87], bool17);
                                                        break;
                                                    case 3:
                                                        VisualizerStyle it5 = (VisualizerStyle) obj52;
                                                        Intrinsics.checkNotNullParameter(it5, "it");
                                                        AppSettings appSettings31 = appSettings29;
                                                        appSettings31.visualizerStyle$delegate.setValue(AppSettings.$$delegatedProperties[97], it5);
                                                        break;
                                                    default:
                                                        Boolean bool18 = (Boolean) obj52;
                                                        bool18.getClass();
                                                        AppSettings appSettings32 = appSettings29;
                                                        appSettings32.glassControls$delegate.setValue(AppSettings.$$delegatedProperties[99], bool18);
                                                        break;
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        };
                                        composerImpl4.updateRememberedValue(rememberedValue8);
                                    }
                                    composerImpl4.end(false);
                                    ListsKt.ToggleRow("Glass controls", glassControls, (Function1) rememberedValue8, null, null, null, false, composerImpl4, 6, 120);
                                }
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }, true), 8);
                final int i2 = 1;
                ListsKt.section$default(ThemedList, "Background", "Ambient glow slowly drifts soft album colours behind the player while music plays. It stops moving when paused or under Battery Saver.", "background", new ComposableLambdaImpl(-2133293449, new Function2() { // from class: com.sonora.player.ui.settings.VisualEffectsViewKt$VisualEffectsView$1$1$1$1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        switch (i2) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                ComposerImpl composerImpl = (ComposerImpl) obj2;
                                if ((((Number) obj3).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                                    composerImpl.skipToGroupEnd();
                                } else {
                                    EnumEntriesList enumEntriesList = ArtworkShape.$ENTRIES;
                                    AppSettings appSettings26 = appSettings25;
                                    ArtworkShape artworkShape = appSettings26.getArtworkShape();
                                    composerImpl.startReplaceGroup(922719320);
                                    boolean changedInstance = composerImpl.changedInstance(appSettings26);
                                    Object rememberedValue = composerImpl.rememberedValue();
                                    Object obj4 = Composer$Companion.Empty;
                                    if (changedInstance || rememberedValue == obj4) {
                                        rememberedValue = new QueueViewKt$$ExternalSyntheticLambda11(appSettings26, 27);
                                        composerImpl.updateRememberedValue(rememberedValue);
                                    }
                                    Function1 function1 = (Function1) rememberedValue;
                                    Object m = ErrorCode$EnumUnboxingLocalUtility.m(922721575, composerImpl, false);
                                    if (m == obj4) {
                                        m = new JsonObject$$ExternalSyntheticLambda0(11);
                                        composerImpl.updateRememberedValue(m);
                                    }
                                    Function1 function12 = (Function1) m;
                                    Object m2 = ErrorCode$EnumUnboxingLocalUtility.m(922722054, composerImpl, false);
                                    if (m2 == obj4) {
                                        m2 = new JsonObject$$ExternalSyntheticLambda0(12);
                                        composerImpl.updateRememberedValue(m2);
                                    }
                                    composerImpl.end(false);
                                    ListsKt.PickerRow("Shape", enumEntriesList, artworkShape, function1, null, null, false, false, function12, (Function1) m2, composerImpl, 905969670, 240);
                                    KProperty[] kPropertyArr = AppSettings.$$delegatedProperties;
                                    boolean booleanValue = ((Boolean) appSettings26.breathingArtwork$delegate.getValue(kPropertyArr[95])).booleanValue();
                                    composerImpl.startReplaceGroup(922724860);
                                    boolean changedInstance2 = composerImpl.changedInstance(appSettings26);
                                    Object rememberedValue2 = composerImpl.rememberedValue();
                                    if (changedInstance2 || rememberedValue2 == obj4) {
                                        rememberedValue2 = new QueueViewKt$$ExternalSyntheticLambda11(appSettings26, 28);
                                        composerImpl.updateRememberedValue(rememberedValue2);
                                    }
                                    composerImpl.end(false);
                                    ListsKt.ToggleRow("Breathing artwork", booleanValue, (Function1) rememberedValue2, null, null, null, false, composerImpl, 6, 120);
                                    boolean booleanValue2 = ((Boolean) appSettings26.artworkGlow$delegate.getValue(kPropertyArr[96])).booleanValue();
                                    composerImpl.startReplaceGroup(922728087);
                                    boolean changedInstance3 = composerImpl.changedInstance(appSettings26);
                                    Object rememberedValue3 = composerImpl.rememberedValue();
                                    if (changedInstance3 || rememberedValue3 == obj4) {
                                        rememberedValue3 = new QueueViewKt$$ExternalSyntheticLambda11(appSettings26, 29);
                                        composerImpl.updateRememberedValue(rememberedValue3);
                                    }
                                    composerImpl.end(false);
                                    ListsKt.ToggleRow("Coloured glow", booleanValue2, (Function1) rememberedValue3, null, null, null, false, composerImpl, 6, 120);
                                }
                                break;
                            case 1:
                                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                                if ((((Number) obj3).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                                    composerImpl2.skipToGroupEnd();
                                } else {
                                    final AppSettings appSettings27 = appSettings25;
                                    boolean blurredArtBackground = appSettings27.getBlurredArtBackground();
                                    composerImpl2.startReplaceGroup(922741824);
                                    boolean changedInstance4 = composerImpl2.changedInstance(appSettings27);
                                    Object rememberedValue4 = composerImpl2.rememberedValue();
                                    NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
                                    if (changedInstance4 || rememberedValue4 == neverEqualPolicy) {
                                        final int i22 = 0;
                                        rememberedValue4 = new Function1() { // from class: com.sonora.player.ui.settings.VisualEffectsViewKt$VisualEffectsView$1$1$1$2$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj52) {
                                                switch (i22) {
                                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                        Boolean bool15 = (Boolean) obj52;
                                                        bool15.getClass();
                                                        AppSettings appSettings282 = appSettings27;
                                                        appSettings282.blurredArtBackground$delegate.setValue(AppSettings.$$delegatedProperties[88], bool15);
                                                        break;
                                                    case 1:
                                                        Boolean bool16 = (Boolean) obj52;
                                                        bool16.getClass();
                                                        AppSettings appSettings292 = appSettings27;
                                                        appSettings292.ambientBackground$delegate.setValue(AppSettings.$$delegatedProperties[94], bool16);
                                                        break;
                                                    case 2:
                                                        Boolean bool17 = (Boolean) obj52;
                                                        bool17.getClass();
                                                        AppSettings appSettings30 = appSettings27;
                                                        appSettings30.showVisualizer$delegate.setValue(AppSettings.$$delegatedProperties[87], bool17);
                                                        break;
                                                    case 3:
                                                        VisualizerStyle it5 = (VisualizerStyle) obj52;
                                                        Intrinsics.checkNotNullParameter(it5, "it");
                                                        AppSettings appSettings31 = appSettings27;
                                                        appSettings31.visualizerStyle$delegate.setValue(AppSettings.$$delegatedProperties[97], it5);
                                                        break;
                                                    default:
                                                        Boolean bool18 = (Boolean) obj52;
                                                        bool18.getClass();
                                                        AppSettings appSettings32 = appSettings27;
                                                        appSettings32.glassControls$delegate.setValue(AppSettings.$$delegatedProperties[99], bool18);
                                                        break;
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        };
                                        composerImpl2.updateRememberedValue(rememberedValue4);
                                    }
                                    composerImpl2.end(false);
                                    ListsKt.ToggleRow("Blurred art background", blurredArtBackground, (Function1) rememberedValue4, null, null, null, false, composerImpl2, 6, 120);
                                    boolean ambientBackground = appSettings27.getAmbientBackground();
                                    composerImpl2.startReplaceGroup(922745565);
                                    boolean changedInstance5 = composerImpl2.changedInstance(appSettings27);
                                    Object rememberedValue5 = composerImpl2.rememberedValue();
                                    if (changedInstance5 || rememberedValue5 == neverEqualPolicy) {
                                        final int i3 = 1;
                                        rememberedValue5 = new Function1() { // from class: com.sonora.player.ui.settings.VisualEffectsViewKt$VisualEffectsView$1$1$1$2$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj52) {
                                                switch (i3) {
                                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                        Boolean bool15 = (Boolean) obj52;
                                                        bool15.getClass();
                                                        AppSettings appSettings282 = appSettings27;
                                                        appSettings282.blurredArtBackground$delegate.setValue(AppSettings.$$delegatedProperties[88], bool15);
                                                        break;
                                                    case 1:
                                                        Boolean bool16 = (Boolean) obj52;
                                                        bool16.getClass();
                                                        AppSettings appSettings292 = appSettings27;
                                                        appSettings292.ambientBackground$delegate.setValue(AppSettings.$$delegatedProperties[94], bool16);
                                                        break;
                                                    case 2:
                                                        Boolean bool17 = (Boolean) obj52;
                                                        bool17.getClass();
                                                        AppSettings appSettings30 = appSettings27;
                                                        appSettings30.showVisualizer$delegate.setValue(AppSettings.$$delegatedProperties[87], bool17);
                                                        break;
                                                    case 3:
                                                        VisualizerStyle it5 = (VisualizerStyle) obj52;
                                                        Intrinsics.checkNotNullParameter(it5, "it");
                                                        AppSettings appSettings31 = appSettings27;
                                                        appSettings31.visualizerStyle$delegate.setValue(AppSettings.$$delegatedProperties[97], it5);
                                                        break;
                                                    default:
                                                        Boolean bool18 = (Boolean) obj52;
                                                        bool18.getClass();
                                                        AppSettings appSettings32 = appSettings27;
                                                        appSettings32.glassControls$delegate.setValue(AppSettings.$$delegatedProperties[99], bool18);
                                                        break;
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        };
                                        composerImpl2.updateRememberedValue(rememberedValue5);
                                    }
                                    composerImpl2.end(false);
                                    ListsKt.ToggleRow("Ambient colour glow", ambientBackground, (Function1) rememberedValue5, null, null, null, false, composerImpl2, 6, 120);
                                    if (appSettings27.getAmbientBackground() && appSettings27.getBatterySaverActive()) {
                                        ListsKt.m692NoticeRowww6aTOc("Battery Saver is on — the glow stays still", null, "battery.100percent.bolt", 0L, composerImpl2, 390);
                                    }
                                }
                                break;
                            case 2:
                                ComposerImpl composerImpl3 = (ComposerImpl) obj2;
                                if ((((Number) obj3).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                                    composerImpl3.skipToGroupEnd();
                                } else {
                                    final AppSettings appSettings28 = appSettings25;
                                    boolean showVisualizer = appSettings28.getShowVisualizer();
                                    composerImpl3.startReplaceGroup(922763866);
                                    boolean changedInstance6 = composerImpl3.changedInstance(appSettings28);
                                    Object rememberedValue6 = composerImpl3.rememberedValue();
                                    Object obj5 = Composer$Companion.Empty;
                                    if (changedInstance6 || rememberedValue6 == obj5) {
                                        final int i4 = 2;
                                        rememberedValue6 = new Function1() { // from class: com.sonora.player.ui.settings.VisualEffectsViewKt$VisualEffectsView$1$1$1$2$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj52) {
                                                switch (i4) {
                                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                        Boolean bool15 = (Boolean) obj52;
                                                        bool15.getClass();
                                                        AppSettings appSettings282 = appSettings28;
                                                        appSettings282.blurredArtBackground$delegate.setValue(AppSettings.$$delegatedProperties[88], bool15);
                                                        break;
                                                    case 1:
                                                        Boolean bool16 = (Boolean) obj52;
                                                        bool16.getClass();
                                                        AppSettings appSettings292 = appSettings28;
                                                        appSettings292.ambientBackground$delegate.setValue(AppSettings.$$delegatedProperties[94], bool16);
                                                        break;
                                                    case 2:
                                                        Boolean bool17 = (Boolean) obj52;
                                                        bool17.getClass();
                                                        AppSettings appSettings30 = appSettings28;
                                                        appSettings30.showVisualizer$delegate.setValue(AppSettings.$$delegatedProperties[87], bool17);
                                                        break;
                                                    case 3:
                                                        VisualizerStyle it5 = (VisualizerStyle) obj52;
                                                        Intrinsics.checkNotNullParameter(it5, "it");
                                                        AppSettings appSettings31 = appSettings28;
                                                        appSettings31.visualizerStyle$delegate.setValue(AppSettings.$$delegatedProperties[97], it5);
                                                        break;
                                                    default:
                                                        Boolean bool18 = (Boolean) obj52;
                                                        bool18.getClass();
                                                        AppSettings appSettings32 = appSettings28;
                                                        appSettings32.glassControls$delegate.setValue(AppSettings.$$delegatedProperties[99], bool18);
                                                        break;
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        };
                                        composerImpl3.updateRememberedValue(rememberedValue6);
                                    }
                                    composerImpl3.end(false);
                                    ListsKt.ToggleRow("Spectrum visualizer", showVisualizer, (Function1) rememberedValue6, null, null, null, false, composerImpl3, 6, 120);
                                    if (appSettings28.getShowVisualizer()) {
                                        Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(SizeKt.FillWholeMaxWidth, 16, 8);
                                        MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                                        int i5 = composerImpl3.compoundKeyHash;
                                        PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl3.currentCompositionLocalScope();
                                        Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl3, m91paddingVpY3zN4);
                                        ComposeUiNode.Companion.getClass();
                                        Function0 function0 = ComposeUiNode.Companion.Constructor;
                                        composerImpl3.startReusableNode();
                                        if (composerImpl3.inserting) {
                                            composerImpl3.createNode(function0);
                                        } else {
                                            composerImpl3.useNode();
                                        }
                                        AnchoredGroupPath.m237setimpl(composerImpl3, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                        AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                        if (composerImpl3.inserting || !Intrinsics.areEqual(composerImpl3.rememberedValue(), Integer.valueOf(i5))) {
                                            Scale$$ExternalSyntheticOutline0.m(i5, composerImpl3, i5, composeUiNode$Companion$SetModifier$1);
                                        }
                                        AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier, ComposeUiNode.Companion.SetModifier);
                                        EnumEntriesList enumEntriesList2 = VisualizerStyle.$ENTRIES;
                                        VisualizerStyle visualizerStyle = (VisualizerStyle) appSettings28.visualizerStyle$delegate.getValue(AppSettings.$$delegatedProperties[97]);
                                        composerImpl3.startReplaceGroup(-1407818790);
                                        boolean changedInstance7 = composerImpl3.changedInstance(appSettings28);
                                        Object rememberedValue7 = composerImpl3.rememberedValue();
                                        if (changedInstance7 || rememberedValue7 == obj5) {
                                            final int i6 = 3;
                                            rememberedValue7 = new Function1() { // from class: com.sonora.player.ui.settings.VisualEffectsViewKt$VisualEffectsView$1$1$1$2$$ExternalSyntheticLambda0
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj52) {
                                                    switch (i6) {
                                                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                            Boolean bool15 = (Boolean) obj52;
                                                            bool15.getClass();
                                                            AppSettings appSettings282 = appSettings28;
                                                            appSettings282.blurredArtBackground$delegate.setValue(AppSettings.$$delegatedProperties[88], bool15);
                                                            break;
                                                        case 1:
                                                            Boolean bool16 = (Boolean) obj52;
                                                            bool16.getClass();
                                                            AppSettings appSettings292 = appSettings28;
                                                            appSettings292.ambientBackground$delegate.setValue(AppSettings.$$delegatedProperties[94], bool16);
                                                            break;
                                                        case 2:
                                                            Boolean bool17 = (Boolean) obj52;
                                                            bool17.getClass();
                                                            AppSettings appSettings30 = appSettings28;
                                                            appSettings30.showVisualizer$delegate.setValue(AppSettings.$$delegatedProperties[87], bool17);
                                                            break;
                                                        case 3:
                                                            VisualizerStyle it5 = (VisualizerStyle) obj52;
                                                            Intrinsics.checkNotNullParameter(it5, "it");
                                                            AppSettings appSettings31 = appSettings28;
                                                            appSettings31.visualizerStyle$delegate.setValue(AppSettings.$$delegatedProperties[97], it5);
                                                            break;
                                                        default:
                                                            Boolean bool18 = (Boolean) obj52;
                                                            bool18.getClass();
                                                            AppSettings appSettings32 = appSettings28;
                                                            appSettings32.glassControls$delegate.setValue(AppSettings.$$delegatedProperties[99], bool18);
                                                            break;
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            };
                                            composerImpl3.updateRememberedValue(rememberedValue7);
                                        }
                                        Function1 function13 = (Function1) rememberedValue7;
                                        Object m3 = ErrorCode$EnumUnboxingLocalUtility.m(-1407817691, composerImpl3, false);
                                        if (m3 == obj5) {
                                            m3 = new JsonObject$$ExternalSyntheticLambda0(13);
                                            composerImpl3.updateRememberedValue(m3);
                                        }
                                        composerImpl3.end(false);
                                        DurationKt.SegmentedPicker(enumEntriesList2, visualizerStyle, function13, null, false, (Function1) m3, composerImpl3, 196608, 24);
                                        composerImpl3.end(true);
                                    }
                                }
                                break;
                            default:
                                ComposerImpl composerImpl4 = (ComposerImpl) obj2;
                                if ((((Number) obj3).intValue() & 3) == 2 && composerImpl4.getSkipping()) {
                                    composerImpl4.skipToGroupEnd();
                                } else {
                                    final AppSettings appSettings29 = appSettings25;
                                    boolean glassControls = appSettings29.getGlassControls();
                                    composerImpl4.startReplaceGroup(922788057);
                                    boolean changedInstance8 = composerImpl4.changedInstance(appSettings29);
                                    Object rememberedValue8 = composerImpl4.rememberedValue();
                                    if (changedInstance8 || rememberedValue8 == Composer$Companion.Empty) {
                                        final int i7 = 4;
                                        rememberedValue8 = new Function1() { // from class: com.sonora.player.ui.settings.VisualEffectsViewKt$VisualEffectsView$1$1$1$2$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj52) {
                                                switch (i7) {
                                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                        Boolean bool15 = (Boolean) obj52;
                                                        bool15.getClass();
                                                        AppSettings appSettings282 = appSettings29;
                                                        appSettings282.blurredArtBackground$delegate.setValue(AppSettings.$$delegatedProperties[88], bool15);
                                                        break;
                                                    case 1:
                                                        Boolean bool16 = (Boolean) obj52;
                                                        bool16.getClass();
                                                        AppSettings appSettings292 = appSettings29;
                                                        appSettings292.ambientBackground$delegate.setValue(AppSettings.$$delegatedProperties[94], bool16);
                                                        break;
                                                    case 2:
                                                        Boolean bool17 = (Boolean) obj52;
                                                        bool17.getClass();
                                                        AppSettings appSettings30 = appSettings29;
                                                        appSettings30.showVisualizer$delegate.setValue(AppSettings.$$delegatedProperties[87], bool17);
                                                        break;
                                                    case 3:
                                                        VisualizerStyle it5 = (VisualizerStyle) obj52;
                                                        Intrinsics.checkNotNullParameter(it5, "it");
                                                        AppSettings appSettings31 = appSettings29;
                                                        appSettings31.visualizerStyle$delegate.setValue(AppSettings.$$delegatedProperties[97], it5);
                                                        break;
                                                    default:
                                                        Boolean bool18 = (Boolean) obj52;
                                                        bool18.getClass();
                                                        AppSettings appSettings32 = appSettings29;
                                                        appSettings32.glassControls$delegate.setValue(AppSettings.$$delegatedProperties[99], bool18);
                                                        break;
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        };
                                        composerImpl4.updateRememberedValue(rememberedValue8);
                                    }
                                    composerImpl4.end(false);
                                    ListsKt.ToggleRow("Glass controls", glassControls, (Function1) rememberedValue8, null, null, null, false, composerImpl4, 6, 120);
                                }
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }, true), 8);
                final int i3 = 2;
                ListsKt.section$default(ThemedList, "Visualizer", "Bars, bars mirrored from the centre, or a smooth wave. Hidden automatically under Battery Saver.", "visualizer", new ComposableLambdaImpl(1727710166, new Function2() { // from class: com.sonora.player.ui.settings.VisualEffectsViewKt$VisualEffectsView$1$1$1$1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        switch (i3) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                ComposerImpl composerImpl = (ComposerImpl) obj2;
                                if ((((Number) obj3).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                                    composerImpl.skipToGroupEnd();
                                } else {
                                    EnumEntriesList enumEntriesList = ArtworkShape.$ENTRIES;
                                    AppSettings appSettings26 = appSettings25;
                                    ArtworkShape artworkShape = appSettings26.getArtworkShape();
                                    composerImpl.startReplaceGroup(922719320);
                                    boolean changedInstance = composerImpl.changedInstance(appSettings26);
                                    Object rememberedValue = composerImpl.rememberedValue();
                                    Object obj4 = Composer$Companion.Empty;
                                    if (changedInstance || rememberedValue == obj4) {
                                        rememberedValue = new QueueViewKt$$ExternalSyntheticLambda11(appSettings26, 27);
                                        composerImpl.updateRememberedValue(rememberedValue);
                                    }
                                    Function1 function1 = (Function1) rememberedValue;
                                    Object m = ErrorCode$EnumUnboxingLocalUtility.m(922721575, composerImpl, false);
                                    if (m == obj4) {
                                        m = new JsonObject$$ExternalSyntheticLambda0(11);
                                        composerImpl.updateRememberedValue(m);
                                    }
                                    Function1 function12 = (Function1) m;
                                    Object m2 = ErrorCode$EnumUnboxingLocalUtility.m(922722054, composerImpl, false);
                                    if (m2 == obj4) {
                                        m2 = new JsonObject$$ExternalSyntheticLambda0(12);
                                        composerImpl.updateRememberedValue(m2);
                                    }
                                    composerImpl.end(false);
                                    ListsKt.PickerRow("Shape", enumEntriesList, artworkShape, function1, null, null, false, false, function12, (Function1) m2, composerImpl, 905969670, 240);
                                    KProperty[] kPropertyArr = AppSettings.$$delegatedProperties;
                                    boolean booleanValue = ((Boolean) appSettings26.breathingArtwork$delegate.getValue(kPropertyArr[95])).booleanValue();
                                    composerImpl.startReplaceGroup(922724860);
                                    boolean changedInstance2 = composerImpl.changedInstance(appSettings26);
                                    Object rememberedValue2 = composerImpl.rememberedValue();
                                    if (changedInstance2 || rememberedValue2 == obj4) {
                                        rememberedValue2 = new QueueViewKt$$ExternalSyntheticLambda11(appSettings26, 28);
                                        composerImpl.updateRememberedValue(rememberedValue2);
                                    }
                                    composerImpl.end(false);
                                    ListsKt.ToggleRow("Breathing artwork", booleanValue, (Function1) rememberedValue2, null, null, null, false, composerImpl, 6, 120);
                                    boolean booleanValue2 = ((Boolean) appSettings26.artworkGlow$delegate.getValue(kPropertyArr[96])).booleanValue();
                                    composerImpl.startReplaceGroup(922728087);
                                    boolean changedInstance3 = composerImpl.changedInstance(appSettings26);
                                    Object rememberedValue3 = composerImpl.rememberedValue();
                                    if (changedInstance3 || rememberedValue3 == obj4) {
                                        rememberedValue3 = new QueueViewKt$$ExternalSyntheticLambda11(appSettings26, 29);
                                        composerImpl.updateRememberedValue(rememberedValue3);
                                    }
                                    composerImpl.end(false);
                                    ListsKt.ToggleRow("Coloured glow", booleanValue2, (Function1) rememberedValue3, null, null, null, false, composerImpl, 6, 120);
                                }
                                break;
                            case 1:
                                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                                if ((((Number) obj3).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                                    composerImpl2.skipToGroupEnd();
                                } else {
                                    final AppSettings appSettings27 = appSettings25;
                                    boolean blurredArtBackground = appSettings27.getBlurredArtBackground();
                                    composerImpl2.startReplaceGroup(922741824);
                                    boolean changedInstance4 = composerImpl2.changedInstance(appSettings27);
                                    Object rememberedValue4 = composerImpl2.rememberedValue();
                                    NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
                                    if (changedInstance4 || rememberedValue4 == neverEqualPolicy) {
                                        final int i22 = 0;
                                        rememberedValue4 = new Function1() { // from class: com.sonora.player.ui.settings.VisualEffectsViewKt$VisualEffectsView$1$1$1$2$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj52) {
                                                switch (i22) {
                                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                        Boolean bool15 = (Boolean) obj52;
                                                        bool15.getClass();
                                                        AppSettings appSettings282 = appSettings27;
                                                        appSettings282.blurredArtBackground$delegate.setValue(AppSettings.$$delegatedProperties[88], bool15);
                                                        break;
                                                    case 1:
                                                        Boolean bool16 = (Boolean) obj52;
                                                        bool16.getClass();
                                                        AppSettings appSettings292 = appSettings27;
                                                        appSettings292.ambientBackground$delegate.setValue(AppSettings.$$delegatedProperties[94], bool16);
                                                        break;
                                                    case 2:
                                                        Boolean bool17 = (Boolean) obj52;
                                                        bool17.getClass();
                                                        AppSettings appSettings30 = appSettings27;
                                                        appSettings30.showVisualizer$delegate.setValue(AppSettings.$$delegatedProperties[87], bool17);
                                                        break;
                                                    case 3:
                                                        VisualizerStyle it5 = (VisualizerStyle) obj52;
                                                        Intrinsics.checkNotNullParameter(it5, "it");
                                                        AppSettings appSettings31 = appSettings27;
                                                        appSettings31.visualizerStyle$delegate.setValue(AppSettings.$$delegatedProperties[97], it5);
                                                        break;
                                                    default:
                                                        Boolean bool18 = (Boolean) obj52;
                                                        bool18.getClass();
                                                        AppSettings appSettings32 = appSettings27;
                                                        appSettings32.glassControls$delegate.setValue(AppSettings.$$delegatedProperties[99], bool18);
                                                        break;
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        };
                                        composerImpl2.updateRememberedValue(rememberedValue4);
                                    }
                                    composerImpl2.end(false);
                                    ListsKt.ToggleRow("Blurred art background", blurredArtBackground, (Function1) rememberedValue4, null, null, null, false, composerImpl2, 6, 120);
                                    boolean ambientBackground = appSettings27.getAmbientBackground();
                                    composerImpl2.startReplaceGroup(922745565);
                                    boolean changedInstance5 = composerImpl2.changedInstance(appSettings27);
                                    Object rememberedValue5 = composerImpl2.rememberedValue();
                                    if (changedInstance5 || rememberedValue5 == neverEqualPolicy) {
                                        final int i32 = 1;
                                        rememberedValue5 = new Function1() { // from class: com.sonora.player.ui.settings.VisualEffectsViewKt$VisualEffectsView$1$1$1$2$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj52) {
                                                switch (i32) {
                                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                        Boolean bool15 = (Boolean) obj52;
                                                        bool15.getClass();
                                                        AppSettings appSettings282 = appSettings27;
                                                        appSettings282.blurredArtBackground$delegate.setValue(AppSettings.$$delegatedProperties[88], bool15);
                                                        break;
                                                    case 1:
                                                        Boolean bool16 = (Boolean) obj52;
                                                        bool16.getClass();
                                                        AppSettings appSettings292 = appSettings27;
                                                        appSettings292.ambientBackground$delegate.setValue(AppSettings.$$delegatedProperties[94], bool16);
                                                        break;
                                                    case 2:
                                                        Boolean bool17 = (Boolean) obj52;
                                                        bool17.getClass();
                                                        AppSettings appSettings30 = appSettings27;
                                                        appSettings30.showVisualizer$delegate.setValue(AppSettings.$$delegatedProperties[87], bool17);
                                                        break;
                                                    case 3:
                                                        VisualizerStyle it5 = (VisualizerStyle) obj52;
                                                        Intrinsics.checkNotNullParameter(it5, "it");
                                                        AppSettings appSettings31 = appSettings27;
                                                        appSettings31.visualizerStyle$delegate.setValue(AppSettings.$$delegatedProperties[97], it5);
                                                        break;
                                                    default:
                                                        Boolean bool18 = (Boolean) obj52;
                                                        bool18.getClass();
                                                        AppSettings appSettings32 = appSettings27;
                                                        appSettings32.glassControls$delegate.setValue(AppSettings.$$delegatedProperties[99], bool18);
                                                        break;
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        };
                                        composerImpl2.updateRememberedValue(rememberedValue5);
                                    }
                                    composerImpl2.end(false);
                                    ListsKt.ToggleRow("Ambient colour glow", ambientBackground, (Function1) rememberedValue5, null, null, null, false, composerImpl2, 6, 120);
                                    if (appSettings27.getAmbientBackground() && appSettings27.getBatterySaverActive()) {
                                        ListsKt.m692NoticeRowww6aTOc("Battery Saver is on — the glow stays still", null, "battery.100percent.bolt", 0L, composerImpl2, 390);
                                    }
                                }
                                break;
                            case 2:
                                ComposerImpl composerImpl3 = (ComposerImpl) obj2;
                                if ((((Number) obj3).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                                    composerImpl3.skipToGroupEnd();
                                } else {
                                    final AppSettings appSettings28 = appSettings25;
                                    boolean showVisualizer = appSettings28.getShowVisualizer();
                                    composerImpl3.startReplaceGroup(922763866);
                                    boolean changedInstance6 = composerImpl3.changedInstance(appSettings28);
                                    Object rememberedValue6 = composerImpl3.rememberedValue();
                                    Object obj5 = Composer$Companion.Empty;
                                    if (changedInstance6 || rememberedValue6 == obj5) {
                                        final int i4 = 2;
                                        rememberedValue6 = new Function1() { // from class: com.sonora.player.ui.settings.VisualEffectsViewKt$VisualEffectsView$1$1$1$2$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj52) {
                                                switch (i4) {
                                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                        Boolean bool15 = (Boolean) obj52;
                                                        bool15.getClass();
                                                        AppSettings appSettings282 = appSettings28;
                                                        appSettings282.blurredArtBackground$delegate.setValue(AppSettings.$$delegatedProperties[88], bool15);
                                                        break;
                                                    case 1:
                                                        Boolean bool16 = (Boolean) obj52;
                                                        bool16.getClass();
                                                        AppSettings appSettings292 = appSettings28;
                                                        appSettings292.ambientBackground$delegate.setValue(AppSettings.$$delegatedProperties[94], bool16);
                                                        break;
                                                    case 2:
                                                        Boolean bool17 = (Boolean) obj52;
                                                        bool17.getClass();
                                                        AppSettings appSettings30 = appSettings28;
                                                        appSettings30.showVisualizer$delegate.setValue(AppSettings.$$delegatedProperties[87], bool17);
                                                        break;
                                                    case 3:
                                                        VisualizerStyle it5 = (VisualizerStyle) obj52;
                                                        Intrinsics.checkNotNullParameter(it5, "it");
                                                        AppSettings appSettings31 = appSettings28;
                                                        appSettings31.visualizerStyle$delegate.setValue(AppSettings.$$delegatedProperties[97], it5);
                                                        break;
                                                    default:
                                                        Boolean bool18 = (Boolean) obj52;
                                                        bool18.getClass();
                                                        AppSettings appSettings32 = appSettings28;
                                                        appSettings32.glassControls$delegate.setValue(AppSettings.$$delegatedProperties[99], bool18);
                                                        break;
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        };
                                        composerImpl3.updateRememberedValue(rememberedValue6);
                                    }
                                    composerImpl3.end(false);
                                    ListsKt.ToggleRow("Spectrum visualizer", showVisualizer, (Function1) rememberedValue6, null, null, null, false, composerImpl3, 6, 120);
                                    if (appSettings28.getShowVisualizer()) {
                                        Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(SizeKt.FillWholeMaxWidth, 16, 8);
                                        MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                                        int i5 = composerImpl3.compoundKeyHash;
                                        PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl3.currentCompositionLocalScope();
                                        Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl3, m91paddingVpY3zN4);
                                        ComposeUiNode.Companion.getClass();
                                        Function0 function0 = ComposeUiNode.Companion.Constructor;
                                        composerImpl3.startReusableNode();
                                        if (composerImpl3.inserting) {
                                            composerImpl3.createNode(function0);
                                        } else {
                                            composerImpl3.useNode();
                                        }
                                        AnchoredGroupPath.m237setimpl(composerImpl3, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                        AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                        if (composerImpl3.inserting || !Intrinsics.areEqual(composerImpl3.rememberedValue(), Integer.valueOf(i5))) {
                                            Scale$$ExternalSyntheticOutline0.m(i5, composerImpl3, i5, composeUiNode$Companion$SetModifier$1);
                                        }
                                        AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier, ComposeUiNode.Companion.SetModifier);
                                        EnumEntriesList enumEntriesList2 = VisualizerStyle.$ENTRIES;
                                        VisualizerStyle visualizerStyle = (VisualizerStyle) appSettings28.visualizerStyle$delegate.getValue(AppSettings.$$delegatedProperties[97]);
                                        composerImpl3.startReplaceGroup(-1407818790);
                                        boolean changedInstance7 = composerImpl3.changedInstance(appSettings28);
                                        Object rememberedValue7 = composerImpl3.rememberedValue();
                                        if (changedInstance7 || rememberedValue7 == obj5) {
                                            final int i6 = 3;
                                            rememberedValue7 = new Function1() { // from class: com.sonora.player.ui.settings.VisualEffectsViewKt$VisualEffectsView$1$1$1$2$$ExternalSyntheticLambda0
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj52) {
                                                    switch (i6) {
                                                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                            Boolean bool15 = (Boolean) obj52;
                                                            bool15.getClass();
                                                            AppSettings appSettings282 = appSettings28;
                                                            appSettings282.blurredArtBackground$delegate.setValue(AppSettings.$$delegatedProperties[88], bool15);
                                                            break;
                                                        case 1:
                                                            Boolean bool16 = (Boolean) obj52;
                                                            bool16.getClass();
                                                            AppSettings appSettings292 = appSettings28;
                                                            appSettings292.ambientBackground$delegate.setValue(AppSettings.$$delegatedProperties[94], bool16);
                                                            break;
                                                        case 2:
                                                            Boolean bool17 = (Boolean) obj52;
                                                            bool17.getClass();
                                                            AppSettings appSettings30 = appSettings28;
                                                            appSettings30.showVisualizer$delegate.setValue(AppSettings.$$delegatedProperties[87], bool17);
                                                            break;
                                                        case 3:
                                                            VisualizerStyle it5 = (VisualizerStyle) obj52;
                                                            Intrinsics.checkNotNullParameter(it5, "it");
                                                            AppSettings appSettings31 = appSettings28;
                                                            appSettings31.visualizerStyle$delegate.setValue(AppSettings.$$delegatedProperties[97], it5);
                                                            break;
                                                        default:
                                                            Boolean bool18 = (Boolean) obj52;
                                                            bool18.getClass();
                                                            AppSettings appSettings32 = appSettings28;
                                                            appSettings32.glassControls$delegate.setValue(AppSettings.$$delegatedProperties[99], bool18);
                                                            break;
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            };
                                            composerImpl3.updateRememberedValue(rememberedValue7);
                                        }
                                        Function1 function13 = (Function1) rememberedValue7;
                                        Object m3 = ErrorCode$EnumUnboxingLocalUtility.m(-1407817691, composerImpl3, false);
                                        if (m3 == obj5) {
                                            m3 = new JsonObject$$ExternalSyntheticLambda0(13);
                                            composerImpl3.updateRememberedValue(m3);
                                        }
                                        composerImpl3.end(false);
                                        DurationKt.SegmentedPicker(enumEntriesList2, visualizerStyle, function13, null, false, (Function1) m3, composerImpl3, 196608, 24);
                                        composerImpl3.end(true);
                                    }
                                }
                                break;
                            default:
                                ComposerImpl composerImpl4 = (ComposerImpl) obj2;
                                if ((((Number) obj3).intValue() & 3) == 2 && composerImpl4.getSkipping()) {
                                    composerImpl4.skipToGroupEnd();
                                } else {
                                    final AppSettings appSettings29 = appSettings25;
                                    boolean glassControls = appSettings29.getGlassControls();
                                    composerImpl4.startReplaceGroup(922788057);
                                    boolean changedInstance8 = composerImpl4.changedInstance(appSettings29);
                                    Object rememberedValue8 = composerImpl4.rememberedValue();
                                    if (changedInstance8 || rememberedValue8 == Composer$Companion.Empty) {
                                        final int i7 = 4;
                                        rememberedValue8 = new Function1() { // from class: com.sonora.player.ui.settings.VisualEffectsViewKt$VisualEffectsView$1$1$1$2$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj52) {
                                                switch (i7) {
                                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                        Boolean bool15 = (Boolean) obj52;
                                                        bool15.getClass();
                                                        AppSettings appSettings282 = appSettings29;
                                                        appSettings282.blurredArtBackground$delegate.setValue(AppSettings.$$delegatedProperties[88], bool15);
                                                        break;
                                                    case 1:
                                                        Boolean bool16 = (Boolean) obj52;
                                                        bool16.getClass();
                                                        AppSettings appSettings292 = appSettings29;
                                                        appSettings292.ambientBackground$delegate.setValue(AppSettings.$$delegatedProperties[94], bool16);
                                                        break;
                                                    case 2:
                                                        Boolean bool17 = (Boolean) obj52;
                                                        bool17.getClass();
                                                        AppSettings appSettings30 = appSettings29;
                                                        appSettings30.showVisualizer$delegate.setValue(AppSettings.$$delegatedProperties[87], bool17);
                                                        break;
                                                    case 3:
                                                        VisualizerStyle it5 = (VisualizerStyle) obj52;
                                                        Intrinsics.checkNotNullParameter(it5, "it");
                                                        AppSettings appSettings31 = appSettings29;
                                                        appSettings31.visualizerStyle$delegate.setValue(AppSettings.$$delegatedProperties[97], it5);
                                                        break;
                                                    default:
                                                        Boolean bool18 = (Boolean) obj52;
                                                        bool18.getClass();
                                                        AppSettings appSettings32 = appSettings29;
                                                        appSettings32.glassControls$delegate.setValue(AppSettings.$$delegatedProperties[99], bool18);
                                                        break;
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        };
                                        composerImpl4.updateRememberedValue(rememberedValue8);
                                    }
                                    composerImpl4.end(false);
                                    ListsKt.ToggleRow("Glass controls", glassControls, (Function1) rememberedValue8, null, null, null, false, composerImpl4, 6, 120);
                                }
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }, true), 8);
                final int i4 = 3;
                ListsKt.section$default(ThemedList, "Controls", "Frosted-glass panels behind the player buttons and the mini player. Uses a little more battery than the plain look.", "controls", new ComposableLambdaImpl(1293746485, new Function2() { // from class: com.sonora.player.ui.settings.VisualEffectsViewKt$VisualEffectsView$1$1$1$1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        switch (i4) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                ComposerImpl composerImpl = (ComposerImpl) obj2;
                                if ((((Number) obj3).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                                    composerImpl.skipToGroupEnd();
                                } else {
                                    EnumEntriesList enumEntriesList = ArtworkShape.$ENTRIES;
                                    AppSettings appSettings26 = appSettings25;
                                    ArtworkShape artworkShape = appSettings26.getArtworkShape();
                                    composerImpl.startReplaceGroup(922719320);
                                    boolean changedInstance = composerImpl.changedInstance(appSettings26);
                                    Object rememberedValue = composerImpl.rememberedValue();
                                    Object obj4 = Composer$Companion.Empty;
                                    if (changedInstance || rememberedValue == obj4) {
                                        rememberedValue = new QueueViewKt$$ExternalSyntheticLambda11(appSettings26, 27);
                                        composerImpl.updateRememberedValue(rememberedValue);
                                    }
                                    Function1 function1 = (Function1) rememberedValue;
                                    Object m = ErrorCode$EnumUnboxingLocalUtility.m(922721575, composerImpl, false);
                                    if (m == obj4) {
                                        m = new JsonObject$$ExternalSyntheticLambda0(11);
                                        composerImpl.updateRememberedValue(m);
                                    }
                                    Function1 function12 = (Function1) m;
                                    Object m2 = ErrorCode$EnumUnboxingLocalUtility.m(922722054, composerImpl, false);
                                    if (m2 == obj4) {
                                        m2 = new JsonObject$$ExternalSyntheticLambda0(12);
                                        composerImpl.updateRememberedValue(m2);
                                    }
                                    composerImpl.end(false);
                                    ListsKt.PickerRow("Shape", enumEntriesList, artworkShape, function1, null, null, false, false, function12, (Function1) m2, composerImpl, 905969670, 240);
                                    KProperty[] kPropertyArr = AppSettings.$$delegatedProperties;
                                    boolean booleanValue = ((Boolean) appSettings26.breathingArtwork$delegate.getValue(kPropertyArr[95])).booleanValue();
                                    composerImpl.startReplaceGroup(922724860);
                                    boolean changedInstance2 = composerImpl.changedInstance(appSettings26);
                                    Object rememberedValue2 = composerImpl.rememberedValue();
                                    if (changedInstance2 || rememberedValue2 == obj4) {
                                        rememberedValue2 = new QueueViewKt$$ExternalSyntheticLambda11(appSettings26, 28);
                                        composerImpl.updateRememberedValue(rememberedValue2);
                                    }
                                    composerImpl.end(false);
                                    ListsKt.ToggleRow("Breathing artwork", booleanValue, (Function1) rememberedValue2, null, null, null, false, composerImpl, 6, 120);
                                    boolean booleanValue2 = ((Boolean) appSettings26.artworkGlow$delegate.getValue(kPropertyArr[96])).booleanValue();
                                    composerImpl.startReplaceGroup(922728087);
                                    boolean changedInstance3 = composerImpl.changedInstance(appSettings26);
                                    Object rememberedValue3 = composerImpl.rememberedValue();
                                    if (changedInstance3 || rememberedValue3 == obj4) {
                                        rememberedValue3 = new QueueViewKt$$ExternalSyntheticLambda11(appSettings26, 29);
                                        composerImpl.updateRememberedValue(rememberedValue3);
                                    }
                                    composerImpl.end(false);
                                    ListsKt.ToggleRow("Coloured glow", booleanValue2, (Function1) rememberedValue3, null, null, null, false, composerImpl, 6, 120);
                                }
                                break;
                            case 1:
                                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                                if ((((Number) obj3).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                                    composerImpl2.skipToGroupEnd();
                                } else {
                                    final AppSettings appSettings27 = appSettings25;
                                    boolean blurredArtBackground = appSettings27.getBlurredArtBackground();
                                    composerImpl2.startReplaceGroup(922741824);
                                    boolean changedInstance4 = composerImpl2.changedInstance(appSettings27);
                                    Object rememberedValue4 = composerImpl2.rememberedValue();
                                    NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
                                    if (changedInstance4 || rememberedValue4 == neverEqualPolicy) {
                                        final int i22 = 0;
                                        rememberedValue4 = new Function1() { // from class: com.sonora.player.ui.settings.VisualEffectsViewKt$VisualEffectsView$1$1$1$2$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj52) {
                                                switch (i22) {
                                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                        Boolean bool15 = (Boolean) obj52;
                                                        bool15.getClass();
                                                        AppSettings appSettings282 = appSettings27;
                                                        appSettings282.blurredArtBackground$delegate.setValue(AppSettings.$$delegatedProperties[88], bool15);
                                                        break;
                                                    case 1:
                                                        Boolean bool16 = (Boolean) obj52;
                                                        bool16.getClass();
                                                        AppSettings appSettings292 = appSettings27;
                                                        appSettings292.ambientBackground$delegate.setValue(AppSettings.$$delegatedProperties[94], bool16);
                                                        break;
                                                    case 2:
                                                        Boolean bool17 = (Boolean) obj52;
                                                        bool17.getClass();
                                                        AppSettings appSettings30 = appSettings27;
                                                        appSettings30.showVisualizer$delegate.setValue(AppSettings.$$delegatedProperties[87], bool17);
                                                        break;
                                                    case 3:
                                                        VisualizerStyle it5 = (VisualizerStyle) obj52;
                                                        Intrinsics.checkNotNullParameter(it5, "it");
                                                        AppSettings appSettings31 = appSettings27;
                                                        appSettings31.visualizerStyle$delegate.setValue(AppSettings.$$delegatedProperties[97], it5);
                                                        break;
                                                    default:
                                                        Boolean bool18 = (Boolean) obj52;
                                                        bool18.getClass();
                                                        AppSettings appSettings32 = appSettings27;
                                                        appSettings32.glassControls$delegate.setValue(AppSettings.$$delegatedProperties[99], bool18);
                                                        break;
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        };
                                        composerImpl2.updateRememberedValue(rememberedValue4);
                                    }
                                    composerImpl2.end(false);
                                    ListsKt.ToggleRow("Blurred art background", blurredArtBackground, (Function1) rememberedValue4, null, null, null, false, composerImpl2, 6, 120);
                                    boolean ambientBackground = appSettings27.getAmbientBackground();
                                    composerImpl2.startReplaceGroup(922745565);
                                    boolean changedInstance5 = composerImpl2.changedInstance(appSettings27);
                                    Object rememberedValue5 = composerImpl2.rememberedValue();
                                    if (changedInstance5 || rememberedValue5 == neverEqualPolicy) {
                                        final int i32 = 1;
                                        rememberedValue5 = new Function1() { // from class: com.sonora.player.ui.settings.VisualEffectsViewKt$VisualEffectsView$1$1$1$2$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj52) {
                                                switch (i32) {
                                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                        Boolean bool15 = (Boolean) obj52;
                                                        bool15.getClass();
                                                        AppSettings appSettings282 = appSettings27;
                                                        appSettings282.blurredArtBackground$delegate.setValue(AppSettings.$$delegatedProperties[88], bool15);
                                                        break;
                                                    case 1:
                                                        Boolean bool16 = (Boolean) obj52;
                                                        bool16.getClass();
                                                        AppSettings appSettings292 = appSettings27;
                                                        appSettings292.ambientBackground$delegate.setValue(AppSettings.$$delegatedProperties[94], bool16);
                                                        break;
                                                    case 2:
                                                        Boolean bool17 = (Boolean) obj52;
                                                        bool17.getClass();
                                                        AppSettings appSettings30 = appSettings27;
                                                        appSettings30.showVisualizer$delegate.setValue(AppSettings.$$delegatedProperties[87], bool17);
                                                        break;
                                                    case 3:
                                                        VisualizerStyle it5 = (VisualizerStyle) obj52;
                                                        Intrinsics.checkNotNullParameter(it5, "it");
                                                        AppSettings appSettings31 = appSettings27;
                                                        appSettings31.visualizerStyle$delegate.setValue(AppSettings.$$delegatedProperties[97], it5);
                                                        break;
                                                    default:
                                                        Boolean bool18 = (Boolean) obj52;
                                                        bool18.getClass();
                                                        AppSettings appSettings32 = appSettings27;
                                                        appSettings32.glassControls$delegate.setValue(AppSettings.$$delegatedProperties[99], bool18);
                                                        break;
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        };
                                        composerImpl2.updateRememberedValue(rememberedValue5);
                                    }
                                    composerImpl2.end(false);
                                    ListsKt.ToggleRow("Ambient colour glow", ambientBackground, (Function1) rememberedValue5, null, null, null, false, composerImpl2, 6, 120);
                                    if (appSettings27.getAmbientBackground() && appSettings27.getBatterySaverActive()) {
                                        ListsKt.m692NoticeRowww6aTOc("Battery Saver is on — the glow stays still", null, "battery.100percent.bolt", 0L, composerImpl2, 390);
                                    }
                                }
                                break;
                            case 2:
                                ComposerImpl composerImpl3 = (ComposerImpl) obj2;
                                if ((((Number) obj3).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                                    composerImpl3.skipToGroupEnd();
                                } else {
                                    final AppSettings appSettings28 = appSettings25;
                                    boolean showVisualizer = appSettings28.getShowVisualizer();
                                    composerImpl3.startReplaceGroup(922763866);
                                    boolean changedInstance6 = composerImpl3.changedInstance(appSettings28);
                                    Object rememberedValue6 = composerImpl3.rememberedValue();
                                    Object obj5 = Composer$Companion.Empty;
                                    if (changedInstance6 || rememberedValue6 == obj5) {
                                        final int i42 = 2;
                                        rememberedValue6 = new Function1() { // from class: com.sonora.player.ui.settings.VisualEffectsViewKt$VisualEffectsView$1$1$1$2$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj52) {
                                                switch (i42) {
                                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                        Boolean bool15 = (Boolean) obj52;
                                                        bool15.getClass();
                                                        AppSettings appSettings282 = appSettings28;
                                                        appSettings282.blurredArtBackground$delegate.setValue(AppSettings.$$delegatedProperties[88], bool15);
                                                        break;
                                                    case 1:
                                                        Boolean bool16 = (Boolean) obj52;
                                                        bool16.getClass();
                                                        AppSettings appSettings292 = appSettings28;
                                                        appSettings292.ambientBackground$delegate.setValue(AppSettings.$$delegatedProperties[94], bool16);
                                                        break;
                                                    case 2:
                                                        Boolean bool17 = (Boolean) obj52;
                                                        bool17.getClass();
                                                        AppSettings appSettings30 = appSettings28;
                                                        appSettings30.showVisualizer$delegate.setValue(AppSettings.$$delegatedProperties[87], bool17);
                                                        break;
                                                    case 3:
                                                        VisualizerStyle it5 = (VisualizerStyle) obj52;
                                                        Intrinsics.checkNotNullParameter(it5, "it");
                                                        AppSettings appSettings31 = appSettings28;
                                                        appSettings31.visualizerStyle$delegate.setValue(AppSettings.$$delegatedProperties[97], it5);
                                                        break;
                                                    default:
                                                        Boolean bool18 = (Boolean) obj52;
                                                        bool18.getClass();
                                                        AppSettings appSettings32 = appSettings28;
                                                        appSettings32.glassControls$delegate.setValue(AppSettings.$$delegatedProperties[99], bool18);
                                                        break;
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        };
                                        composerImpl3.updateRememberedValue(rememberedValue6);
                                    }
                                    composerImpl3.end(false);
                                    ListsKt.ToggleRow("Spectrum visualizer", showVisualizer, (Function1) rememberedValue6, null, null, null, false, composerImpl3, 6, 120);
                                    if (appSettings28.getShowVisualizer()) {
                                        Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(SizeKt.FillWholeMaxWidth, 16, 8);
                                        MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                                        int i5 = composerImpl3.compoundKeyHash;
                                        PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl3.currentCompositionLocalScope();
                                        Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl3, m91paddingVpY3zN4);
                                        ComposeUiNode.Companion.getClass();
                                        Function0 function0 = ComposeUiNode.Companion.Constructor;
                                        composerImpl3.startReusableNode();
                                        if (composerImpl3.inserting) {
                                            composerImpl3.createNode(function0);
                                        } else {
                                            composerImpl3.useNode();
                                        }
                                        AnchoredGroupPath.m237setimpl(composerImpl3, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                        AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                        if (composerImpl3.inserting || !Intrinsics.areEqual(composerImpl3.rememberedValue(), Integer.valueOf(i5))) {
                                            Scale$$ExternalSyntheticOutline0.m(i5, composerImpl3, i5, composeUiNode$Companion$SetModifier$1);
                                        }
                                        AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier, ComposeUiNode.Companion.SetModifier);
                                        EnumEntriesList enumEntriesList2 = VisualizerStyle.$ENTRIES;
                                        VisualizerStyle visualizerStyle = (VisualizerStyle) appSettings28.visualizerStyle$delegate.getValue(AppSettings.$$delegatedProperties[97]);
                                        composerImpl3.startReplaceGroup(-1407818790);
                                        boolean changedInstance7 = composerImpl3.changedInstance(appSettings28);
                                        Object rememberedValue7 = composerImpl3.rememberedValue();
                                        if (changedInstance7 || rememberedValue7 == obj5) {
                                            final int i6 = 3;
                                            rememberedValue7 = new Function1() { // from class: com.sonora.player.ui.settings.VisualEffectsViewKt$VisualEffectsView$1$1$1$2$$ExternalSyntheticLambda0
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj52) {
                                                    switch (i6) {
                                                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                            Boolean bool15 = (Boolean) obj52;
                                                            bool15.getClass();
                                                            AppSettings appSettings282 = appSettings28;
                                                            appSettings282.blurredArtBackground$delegate.setValue(AppSettings.$$delegatedProperties[88], bool15);
                                                            break;
                                                        case 1:
                                                            Boolean bool16 = (Boolean) obj52;
                                                            bool16.getClass();
                                                            AppSettings appSettings292 = appSettings28;
                                                            appSettings292.ambientBackground$delegate.setValue(AppSettings.$$delegatedProperties[94], bool16);
                                                            break;
                                                        case 2:
                                                            Boolean bool17 = (Boolean) obj52;
                                                            bool17.getClass();
                                                            AppSettings appSettings30 = appSettings28;
                                                            appSettings30.showVisualizer$delegate.setValue(AppSettings.$$delegatedProperties[87], bool17);
                                                            break;
                                                        case 3:
                                                            VisualizerStyle it5 = (VisualizerStyle) obj52;
                                                            Intrinsics.checkNotNullParameter(it5, "it");
                                                            AppSettings appSettings31 = appSettings28;
                                                            appSettings31.visualizerStyle$delegate.setValue(AppSettings.$$delegatedProperties[97], it5);
                                                            break;
                                                        default:
                                                            Boolean bool18 = (Boolean) obj52;
                                                            bool18.getClass();
                                                            AppSettings appSettings32 = appSettings28;
                                                            appSettings32.glassControls$delegate.setValue(AppSettings.$$delegatedProperties[99], bool18);
                                                            break;
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            };
                                            composerImpl3.updateRememberedValue(rememberedValue7);
                                        }
                                        Function1 function13 = (Function1) rememberedValue7;
                                        Object m3 = ErrorCode$EnumUnboxingLocalUtility.m(-1407817691, composerImpl3, false);
                                        if (m3 == obj5) {
                                            m3 = new JsonObject$$ExternalSyntheticLambda0(13);
                                            composerImpl3.updateRememberedValue(m3);
                                        }
                                        composerImpl3.end(false);
                                        DurationKt.SegmentedPicker(enumEntriesList2, visualizerStyle, function13, null, false, (Function1) m3, composerImpl3, 196608, 24);
                                        composerImpl3.end(true);
                                    }
                                }
                                break;
                            default:
                                ComposerImpl composerImpl4 = (ComposerImpl) obj2;
                                if ((((Number) obj3).intValue() & 3) == 2 && composerImpl4.getSkipping()) {
                                    composerImpl4.skipToGroupEnd();
                                } else {
                                    final AppSettings appSettings29 = appSettings25;
                                    boolean glassControls = appSettings29.getGlassControls();
                                    composerImpl4.startReplaceGroup(922788057);
                                    boolean changedInstance8 = composerImpl4.changedInstance(appSettings29);
                                    Object rememberedValue8 = composerImpl4.rememberedValue();
                                    if (changedInstance8 || rememberedValue8 == Composer$Companion.Empty) {
                                        final int i7 = 4;
                                        rememberedValue8 = new Function1() { // from class: com.sonora.player.ui.settings.VisualEffectsViewKt$VisualEffectsView$1$1$1$2$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj52) {
                                                switch (i7) {
                                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                        Boolean bool15 = (Boolean) obj52;
                                                        bool15.getClass();
                                                        AppSettings appSettings282 = appSettings29;
                                                        appSettings282.blurredArtBackground$delegate.setValue(AppSettings.$$delegatedProperties[88], bool15);
                                                        break;
                                                    case 1:
                                                        Boolean bool16 = (Boolean) obj52;
                                                        bool16.getClass();
                                                        AppSettings appSettings292 = appSettings29;
                                                        appSettings292.ambientBackground$delegate.setValue(AppSettings.$$delegatedProperties[94], bool16);
                                                        break;
                                                    case 2:
                                                        Boolean bool17 = (Boolean) obj52;
                                                        bool17.getClass();
                                                        AppSettings appSettings30 = appSettings29;
                                                        appSettings30.showVisualizer$delegate.setValue(AppSettings.$$delegatedProperties[87], bool17);
                                                        break;
                                                    case 3:
                                                        VisualizerStyle it5 = (VisualizerStyle) obj52;
                                                        Intrinsics.checkNotNullParameter(it5, "it");
                                                        AppSettings appSettings31 = appSettings29;
                                                        appSettings31.visualizerStyle$delegate.setValue(AppSettings.$$delegatedProperties[97], it5);
                                                        break;
                                                    default:
                                                        Boolean bool18 = (Boolean) obj52;
                                                        bool18.getClass();
                                                        AppSettings appSettings32 = appSettings29;
                                                        appSettings32.glassControls$delegate.setValue(AppSettings.$$delegatedProperties[99], bool18);
                                                        break;
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        };
                                        composerImpl4.updateRememberedValue(rememberedValue8);
                                    }
                                    composerImpl4.end(false);
                                    ListsKt.ToggleRow("Glass controls", glassControls, (Function1) rememberedValue8, null, null, null, false, composerImpl4, 6, 120);
                                }
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }, true), 8);
                break;
            case 27:
                ArtworkShape it5 = (ArtworkShape) obj;
                Intrinsics.checkNotNullParameter(it5, "it");
                AppSettings appSettings26 = this.f$0;
                appSettings26.artworkShape$delegate.setValue(AppSettings.$$delegatedProperties[91], it5);
                break;
            case 28:
                Boolean bool15 = (Boolean) obj;
                bool15.getClass();
                AppSettings appSettings27 = this.f$0;
                appSettings27.breathingArtwork$delegate.setValue(AppSettings.$$delegatedProperties[95], bool15);
                break;
            default:
                Boolean bool16 = (Boolean) obj;
                bool16.getClass();
                AppSettings appSettings28 = this.f$0;
                appSettings28.artworkGlow$delegate.setValue(AppSettings.$$delegatedProperties[96], bool16);
                break;
        }
        return Unit.INSTANCE;
    }
}
