package com.sonora.player.settings;

import android.app.Application;
import android.content.SharedPreferences;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import coil.memory.RealStrongMemoryCache;
import coil.network.HttpException;
import coil.util.Collections;
import com.sonora.player.App$$ExternalSyntheticLambda0;
import com.sonora.player.audio.EQRouteMemory$$ExternalSyntheticLambda0;
import com.sonora.player.library.TrackSort;
import com.sonora.player.settings.EQPreset;
import com.sonora.player.ui.common.DialogsKt$$ExternalSyntheticLambda8;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UIntArray;
import kotlin.collections.EmptyList;
import kotlin.enums.EnumEntriesList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.time.DurationKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.JsonImpl;

/* loaded from: classes.dex */
public final class AppSettings {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final int $stable;
    public final RealStrongMemoryCache ambientBackground$delegate;
    public final RealStrongMemoryCache appIconDark$delegate;
    public final RealStrongMemoryCache appIconId$delegate;
    public final RealStrongMemoryCache artworkGlow$delegate;
    public final RealStrongMemoryCache artworkShape$delegate;
    public final RealStrongMemoryCache autoAnalyzeGain$delegate;
    public final RealStrongMemoryCache balance$delegate;
    public final RealStrongMemoryCache bassDB$delegate;
    public final RealStrongMemoryCache bassFrequency$delegate;
    public final RealStrongMemoryCache blurredArtBackground$delegate;
    public final RealStrongMemoryCache breathingArtwork$delegate;
    public final RealStrongMemoryCache crossfadeEnabled$delegate;
    public final RealStrongMemoryCache crossfadeOnManualSkipOnly$delegate;
    public final RealStrongMemoryCache crossfadeSeconds$delegate;
    public final RealStrongMemoryCache customAccentHex$delegate;
    public final RealStrongMemoryCache downloadMissingArtwork$delegate;
    public final RealStrongMemoryCache driveSyncOnLaunch$delegate;
    public final RealStrongMemoryCache eqAutoPreamp$delegate;
    public final RealStrongMemoryCache eqBands$delegate;
    public final RealStrongMemoryCache eqEnabled$delegate;
    public final RealStrongMemoryCache eqPerDevice$delegate;
    public final RealStrongMemoryCache eqPreampDB$delegate;
    public final RealStrongMemoryCache fadeOnPauseResume$delegate;
    public final RealStrongMemoryCache fontStyle$delegate;
    public final RealStrongMemoryCache gaplessEnabled$delegate;
    public final RealStrongMemoryCache glassControls$delegate;
    public final RealStrongMemoryCache importM3U$delegate;
    public final JsonImpl jsonFormat;
    public final RealStrongMemoryCache keepScreenAwake$delegate;
    public final RealStrongMemoryCache limiterEnabled$delegate;
    public final RealStrongMemoryCache limiterReleaseMS$delegate;
    public final RealStrongMemoryCache limiterThresholdDB$delegate;
    public final RealStrongMemoryCache lockScreenSkipButtons$delegate;
    public final RealStrongMemoryCache masterPreampDB$delegate;
    public final RealStrongMemoryCache minimumTrackSeconds$delegate;
    public final RealStrongMemoryCache monoDownmix$delegate;
    public final RealStrongMemoryCache parseCueSheets$delegate;
    public final RealStrongMemoryCache pauseFadeMS$delegate;
    public final RealStrongMemoryCache pauseOnDisconnect$delegate;
    public final RealStrongMemoryCache pitchCents$delegate;
    public final RealStrongMemoryCache playbackRate$delegate;
    public final RealStrongMemoryCache powerMode$delegate;
    public final SharedPreferences prefs;
    public final RealStrongMemoryCache preventClipping$delegate;
    public final RealStrongMemoryCache repeatMode$delegate;
    public final RealStrongMemoryCache replayGainFallbackDB$delegate;
    public final RealStrongMemoryCache replayGainMode$delegate;
    public final RealStrongMemoryCache replayGainPreampDB$delegate;
    public final RealStrongMemoryCache resumeOnHeadphones$delegate;
    public final RealStrongMemoryCache resumeOnLaunch$delegate;
    public final RealStrongMemoryCache reverbBassDistance$delegate;
    public final RealStrongMemoryCache reverbClarity$delegate;
    public final RealStrongMemoryCache reverbDamp$delegate;
    public final RealStrongMemoryCache reverbEnabled$delegate;
    public final RealStrongMemoryCache reverbEngine$delegate;
    public final RealStrongMemoryCache reverbFade$delegate;
    public final RealStrongMemoryCache reverbFilter$delegate;
    public final RealStrongMemoryCache reverbMix$delegate;
    public final RealStrongMemoryCache reverbPreDelay$delegate;
    public final RealStrongMemoryCache reverbPreDelayMix$delegate;
    public final RealStrongMemoryCache reverbPresetName$delegate;
    public final RealStrongMemoryCache reverbSize$delegate;
    public final RealStrongMemoryCache reverbUseFreeverb$delegate;
    public final RealStrongMemoryCache rewindOnPrevSeconds$delegate;
    public final RealStrongMemoryCache seekStepSeconds$delegate;
    public final RealStrongMemoryCache selectedPresetName$delegate;
    public final RealStrongMemoryCache showVisualizer$delegate;
    public final RealStrongMemoryCache showWaveformSeekBar$delegate;
    public final RealStrongMemoryCache shuffleMode$delegate;
    public final RealStrongMemoryCache sleepFadeOut$delegate;
    public final RealStrongMemoryCache sleepFadeSeconds$delegate;
    public final RealStrongMemoryCache sleepFinishTrack$delegate;
    public final RealStrongMemoryCache spatialAmount$delegate;
    public final RealStrongMemoryCache spatialCrossfeed$delegate;
    public final RealStrongMemoryCache spatialDepth$delegate;
    public final RealStrongMemoryCache spatialElevation$delegate;
    public final RealStrongMemoryCache spatialEnabled$delegate;
    public final RealStrongMemoryCache spatialWidth$delegate;
    public final RealStrongMemoryCache stereoWidth$delegate;
    public final RealStrongMemoryCache studioBassDecay$delegate;
    public final RealStrongMemoryCache studioDecay$delegate;
    public final RealStrongMemoryCache studioDiffusion$delegate;
    public final RealStrongMemoryCache studioEarly$delegate;
    public final ParcelableSnapshotMutableState studioFreeze$delegate;
    public final RealStrongMemoryCache studioHighCut$delegate;
    public final RealStrongMemoryCache studioLowCut$delegate;
    public final RealStrongMemoryCache studioMix$delegate;
    public final RealStrongMemoryCache studioModulation$delegate;
    public final RealStrongMemoryCache studioPreDelayMS$delegate;
    public final RealStrongMemoryCache studioPresence$delegate;
    public final RealStrongMemoryCache studioPresetName$delegate;
    public final RealStrongMemoryCache studioSize$delegate;
    public final RealStrongMemoryCache studioTrebleDecay$delegate;
    public final RealStrongMemoryCache studioWidth$delegate;
    public final ParcelableSnapshotMutableState systemLowPowerMode$delegate;
    public final RealStrongMemoryCache tempoPitchLinked$delegate;
    public final RealStrongMemoryCache themeID$delegate;
    public final RealStrongMemoryCache toneEnabled$delegate;
    public final RealStrongMemoryCache trackSort$delegate;
    public final RealStrongMemoryCache trackSortAscending$delegate;
    public final RealStrongMemoryCache trebleDB$delegate;
    public final RealStrongMemoryCache trebleFrequency$delegate;
    public final RealStrongMemoryCache useAlbumArtColors$delegate;
    public final RealStrongMemoryCache userPresets$delegate;
    public final RealStrongMemoryCache visualizerStyle$delegate;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(AppSettings.class, "gaplessEnabled", "getGaplessEnabled()Z", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl, new MutablePropertyReference1Impl(AppSettings.class, "crossfadeEnabled", "getCrossfadeEnabled()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "crossfadeSeconds", "getCrossfadeSeconds()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "crossfadeOnManualSkipOnly", "getCrossfadeOnManualSkipOnly()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "fadeOnPauseResume", "getFadeOnPauseResume()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "pauseFadeMS", "getPauseFadeMS()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "resumeOnHeadphones", "getResumeOnHeadphones()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "pauseOnDisconnect", "getPauseOnDisconnect()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "seekStepSeconds", "getSeekStepSeconds()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "rewindOnPrevSeconds", "getRewindOnPrevSeconds()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "repeatMode", "getRepeatMode()Lcom/sonora/player/settings/RepeatMode;", 0), new MutablePropertyReference1Impl(AppSettings.class, "shuffleMode", "getShuffleMode()Lcom/sonora/player/settings/ShuffleMode;", 0), new MutablePropertyReference1Impl(AppSettings.class, "resumeOnLaunch", "getResumeOnLaunch()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "lockScreenSkipButtons", "getLockScreenSkipButtons()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "playbackRate", "getPlaybackRate()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "pitchCents", "getPitchCents()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "tempoPitchLinked", "getTempoPitchLinked()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "replayGainMode", "getReplayGainMode()Lcom/sonora/player/settings/ReplayGainMode;", 0), new MutablePropertyReference1Impl(AppSettings.class, "replayGainPreampDB", "getReplayGainPreampDB()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "replayGainFallbackDB", "getReplayGainFallbackDB()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "preventClipping", "getPreventClipping()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "autoAnalyzeGain", "getAutoAnalyzeGain()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "eqEnabled", "getEqEnabled()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "eqPreampDB", "getEqPreampDB()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "eqBands", "getEqBands()Ljava/util/List;", 0), new MutablePropertyReference1Impl(AppSettings.class, "selectedPresetName", "getSelectedPresetName()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(AppSettings.class, "eqPerDevice", "getEqPerDevice()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "eqAutoPreamp", "getEqAutoPreamp()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "userPresets", "getUserPresets()Ljava/util/List;", 0), new MutablePropertyReference1Impl(AppSettings.class, "toneEnabled", "getToneEnabled()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "bassDB", "getBassDB()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "trebleDB", "getTrebleDB()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "bassFrequency", "getBassFrequency()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "trebleFrequency", "getTrebleFrequency()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "reverbEnabled", "getReverbEnabled()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "reverbPresetName", "getReverbPresetName()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(AppSettings.class, "reverbDamp", "getReverbDamp()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "reverbFilter", "getReverbFilter()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "reverbFade", "getReverbFade()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "reverbPreDelay", "getReverbPreDelay()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "reverbPreDelayMix", "getReverbPreDelayMix()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "reverbSize", "getReverbSize()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "reverbMix", "getReverbMix()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "reverbUseAdvanced", "getReverbUseAdvanced()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "reverbUseFreeverb", "getReverbUseFreeverb()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "reverbEngine", "getReverbEngine()Lcom/sonora/player/settings/ReverbEngine;", 0), new MutablePropertyReference1Impl(AppSettings.class, "studioPresetName", "getStudioPresetName()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(AppSettings.class, "studioMix", "getStudioMix()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "studioDecay", "getStudioDecay()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "studioSize", "getStudioSize()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "studioPreDelayMS", "getStudioPreDelayMS()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "studioBassDecay", "getStudioBassDecay()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "studioTrebleDecay", "getStudioTrebleDecay()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "studioLowCut", "getStudioLowCut()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "studioHighCut", "getStudioHighCut()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "studioDiffusion", "getStudioDiffusion()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "studioModulation", "getStudioModulation()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "studioEarly", "getStudioEarly()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "studioWidth", "getStudioWidth()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "reverbClarity", "getReverbClarity()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "reverbBassDistance", "getReverbBassDistance()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "studioPresence", "getStudioPresence()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "spatialEnabled", "getSpatialEnabled()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "spatialAmount", "getSpatialAmount()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "spatialWidth", "getSpatialWidth()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "spatialCrossfeed", "getSpatialCrossfeed()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "spatialDepth", "getSpatialDepth()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "spatialElevation", "getSpatialElevation()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "stereoWidth", "getStereoWidth()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "balance", "getBalance()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "monoDownmix", "getMonoDownmix()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "limiterEnabled", "getLimiterEnabled()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "limiterThresholdDB", "getLimiterThresholdDB()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "limiterReleaseMS", "getLimiterReleaseMS()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "masterPreampDB", "getMasterPreampDB()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "showUnsupportedFiles", "getShowUnsupportedFiles()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "parseCueSheets", "getParseCueSheets()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "importM3U", "getImportM3U()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "groupCompilations", "getGroupCompilations()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "trackSort", "getTrackSort()Lcom/sonora/player/library/TrackSort;", 0), new MutablePropertyReference1Impl(AppSettings.class, "trackSortAscending", "getTrackSortAscending()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "minimumTrackSeconds", "getMinimumTrackSeconds()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "downloadMissingArtwork", "getDownloadMissingArtwork()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "driveSyncOnLaunch", "getDriveSyncOnLaunch()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "themeID", "getThemeID()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(AppSettings.class, "useAlbumArtColors", "getUseAlbumArtColors()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "showWaveformSeekBar", "getShowWaveformSeekBar()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "showVisualizer", "getShowVisualizer()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "blurredArtBackground", "getBlurredArtBackground()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "keepScreenAwake", "getKeepScreenAwake()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "customAccentHex", "getCustomAccentHex()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(AppSettings.class, "artworkShape", "getArtworkShape()Lcom/sonora/player/settings/ArtworkShape;", 0), new MutablePropertyReference1Impl(AppSettings.class, "appIconId", "getAppIconId()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(AppSettings.class, "appIconDark", "getAppIconDark()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "ambientBackground", "getAmbientBackground()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "breathingArtwork", "getBreathingArtwork()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "artworkGlow", "getArtworkGlow()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "visualizerStyle", "getVisualizerStyle()Lcom/sonora/player/settings/VisualizerStyle;", 0), new MutablePropertyReference1Impl(AppSettings.class, "fontStyle", "getFontStyle()Lcom/sonora/player/settings/FontStyle;", 0), new MutablePropertyReference1Impl(AppSettings.class, "glassControls", "getGlassControls()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "powerMode", "getPowerMode()Lcom/sonora/player/settings/PowerMode;", 0), new MutablePropertyReference1Impl(AppSettings.class, "sleepFadeOut", "getSleepFadeOut()Z", 0), new MutablePropertyReference1Impl(AppSettings.class, "sleepFadeSeconds", "getSleepFadeSeconds()D", 0), new MutablePropertyReference1Impl(AppSettings.class, "sleepFinishTrack", "getSleepFinishTrack()Z", 0)};
        $stable = 8;
    }

    public AppSettings(Application application) {
        Object obj;
        Object createFailure;
        SharedPreferences sharedPreferences = application.getApplicationContext().getSharedPreferences("sonora.settings", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.prefs = sharedPreferences;
        this.gaplessEnabled$delegate = bool("gapless", true);
        this.crossfadeEnabled$delegate = bool("crossfadeOn", false);
        this.crossfadeSeconds$delegate = double$default(this, "crossfadeSec", 4.0d);
        this.crossfadeOnManualSkipOnly$delegate = bool("crossfadeManual", false);
        this.fadeOnPauseResume$delegate = bool("fadePause", true);
        this.pauseFadeMS$delegate = double$default(this, "fadePauseMS", 180.0d);
        this.resumeOnHeadphones$delegate = bool("resumeHP", false);
        this.pauseOnDisconnect$delegate = bool("pauseDisc", true);
        this.seekStepSeconds$delegate = double$default(this, "seekStep", 10.0d);
        this.rewindOnPrevSeconds$delegate = double$default(this, "prevRewind", 5.0d);
        this.repeatMode$delegate = enumInt("repeatMode", RepeatMode.all, RepeatMode.$ENTRIES, new App$$ExternalSyntheticLambda0(14));
        this.shuffleMode$delegate = enumInt("shuffleMode", ShuffleMode.off, ShuffleMode.$ENTRIES, new App$$ExternalSyntheticLambda0(20));
        this.resumeOnLaunch$delegate = bool("resumeLaunch", true);
        this.lockScreenSkipButtons$delegate = bool("lockSkip", false);
        this.playbackRate$delegate = double$default(this, "rate", 1.0d);
        this.pitchCents$delegate = double$default(this, "pitch", 0.0d);
        this.tempoPitchLinked$delegate = bool("tempoLinked", false);
        this.replayGainMode$delegate = enumInt("rgMode", ReplayGainMode.off, ReplayGainMode.$ENTRIES, new App$$ExternalSyntheticLambda0(21));
        this.replayGainPreampDB$delegate = double$default(this, "rgPreamp", 0.0d);
        this.replayGainFallbackDB$delegate = double$default(this, "rgFallback", -6.0d);
        this.preventClipping$delegate = bool("rgClip", true);
        this.autoAnalyzeGain$delegate = bool("rgAuto", false);
        this.eqEnabled$delegate = bool("eqOn", false);
        this.eqPreampDB$delegate = double$default(this, "eqPreamp", 0.0d);
        EQPreset.Companion companion = EQPreset.Companion;
        companion.getClass();
        Object flatBands = EQPreset.Companion.flatBands();
        ArrayListSerializer ListSerializer = Collections.ListSerializer(EQBand.Companion.serializer());
        String str = "eqBands";
        Object obj2 = null;
        String string = sharedPreferences.getString("eqBands", null);
        if (string != null) {
            try {
                List it = (List) this.jsonFormat.decodeFromString(string, ListSerializer);
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.size() == 10) {
                    obj = it;
                } else {
                    EQPreset.Companion.getClass();
                    obj = EQPreset.Companion.flatBands();
                }
            } catch (Throwable th) {
                obj = ResultKt.createFailure(th);
            }
            Object obj3 = obj instanceof Result.Failure ? null : obj;
            if (obj3 != null) {
                flatBands = obj3;
            }
        }
        this.eqBands$delegate = new RealStrongMemoryCache(flatBands, new DialogsKt$$ExternalSyntheticLambda8(this, str, ListSerializer, 2));
        this.selectedPresetName$delegate = string("eqPresetName", "Flat");
        this.eqPerDevice$delegate = bool("eqPerDev", true);
        this.eqAutoPreamp$delegate = bool("eqAutoPre", true);
        Object obj4 = EmptyList.INSTANCE;
        ArrayListSerializer ListSerializer2 = Collections.ListSerializer(companion.serializer());
        String str2 = "eqUserPresets";
        String string2 = this.prefs.getString("eqUserPresets", null);
        if (string2 != null) {
            try {
                createFailure = this.jsonFormat.decodeFromString(string2, ListSerializer2);
            } catch (Throwable th2) {
                createFailure = ResultKt.createFailure(th2);
            }
            createFailure = createFailure instanceof Result.Failure ? null : createFailure;
            if (createFailure != null) {
                obj4 = createFailure;
            }
        }
        this.userPresets$delegate = new RealStrongMemoryCache(obj4, new DialogsKt$$ExternalSyntheticLambda8(this, str2, ListSerializer2, 2));
        this.toneEnabled$delegate = bool("toneOn", false);
        this.bassDB$delegate = double$default(this, "bass", 0.0d);
        this.trebleDB$delegate = double$default(this, "treble", 0.0d);
        this.bassFrequency$delegate = double$default(this, "bassFreq", 120.0d);
        this.trebleFrequency$delegate = double$default(this, "trebleFreq", 6000.0d);
        this.reverbEnabled$delegate = bool("revOn", false);
        ReverbPreset reverbPreset = ReverbPreset.scene;
        this.reverbPresetName$delegate = string("revPreset", reverbPreset.name);
        this.reverbDamp$delegate = double$default(this, "revDamp2", reverbPreset.damp);
        this.reverbFilter$delegate = double$default(this, "revFilter", reverbPreset.filter);
        this.reverbFade$delegate = double$default(this, "revFade", reverbPreset.fade);
        this.reverbPreDelay$delegate = double$default(this, "revPre2", reverbPreset.preDelay);
        this.reverbPreDelayMix$delegate = double$default(this, "revPreMix", reverbPreset.preDelayMix);
        this.reverbSize$delegate = double$default(this, "revSize", reverbPreset.size);
        this.reverbMix$delegate = double$default(this, "revMix2", reverbPreset.mix);
        bool("revAdv", true);
        this.reverbUseFreeverb$delegate = bool("revFv", true);
        this.reverbEngine$delegate = enumInt("revEngine", ReverbEngine.studio, ReverbEngine.$ENTRIES, new App$$ExternalSyntheticLambda0(22));
        StudioReverbPreset studioReverbPreset = StudioReverbPreset.chamber;
        this.studioPresetName$delegate = string("stPreset", studioReverbPreset.name);
        this.studioMix$delegate = double$default(this, "stMix", studioReverbPreset.mix);
        this.studioDecay$delegate = double$default(this, "stDecay", studioReverbPreset.decay);
        this.studioSize$delegate = double$default(this, "stSize", studioReverbPreset.size);
        this.studioPreDelayMS$delegate = double$default(this, "stPre", studioReverbPreset.preDelayMS);
        this.studioBassDecay$delegate = double$default(this, "stBass", studioReverbPreset.bassDecay);
        this.studioTrebleDecay$delegate = double$default(this, "stTreb", studioReverbPreset.trebleDecay);
        this.studioLowCut$delegate = double$default(this, "stLowCut", studioReverbPreset.lowCut);
        this.studioHighCut$delegate = double$default(this, "stHighCut", studioReverbPreset.highCut);
        this.studioDiffusion$delegate = double$default(this, "stDiff", studioReverbPreset.diffusion);
        this.studioModulation$delegate = double$default(this, "stMod", studioReverbPreset.modulation);
        this.studioEarly$delegate = double$default(this, "stEarly", studioReverbPreset.early);
        this.studioWidth$delegate = double$default(this, "stWidth", studioReverbPreset.width);
        this.reverbClarity$delegate = m681double("revClarity", 0.6d, new App$$ExternalSyntheticLambda0(23));
        this.reverbBassDistance$delegate = m681double("revBassDist", 0.6d, new App$$ExternalSyntheticLambda0(24));
        this.studioPresence$delegate = m681double("stPresence", studioReverbPreset.getPresence(), new App$$ExternalSyntheticLambda0(25));
        Boolean bool = Boolean.FALSE;
        NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
        this.studioFreeze$delegate = AnchoredGroupPath.mutableStateOf(bool, neverEqualPolicy);
        this.spatialEnabled$delegate = bool("spOn", false);
        this.spatialAmount$delegate = double$default(this, "spAmt", 60.0d);
        this.spatialWidth$delegate = double$default(this, "spWidth", 1.25d);
        this.spatialCrossfeed$delegate = double$default(this, "spXf", 45.0d);
        this.spatialDepth$delegate = double$default(this, "spDepth", 40.0d);
        this.spatialElevation$delegate = double$default(this, "spElev", 35.0d);
        this.stereoWidth$delegate = double$default(this, "width", 1.0d);
        this.balance$delegate = double$default(this, "balance", 0.0d);
        this.monoDownmix$delegate = bool("mono", false);
        this.limiterEnabled$delegate = bool("limOn", true);
        this.limiterThresholdDB$delegate = double$default(this, "limThr", -0.5d);
        this.limiterReleaseMS$delegate = double$default(this, "limRel", 120.0d);
        this.masterPreampDB$delegate = double$default(this, "masterPreamp", 0.0d);
        bool("showUnsup", false);
        this.parseCueSheets$delegate = bool("cue", true);
        this.importM3U$delegate = bool("m3u", true);
        bool("compil", true);
        Object obj5 = TrackSort.dateAdded;
        EnumEntriesList enumEntriesList = TrackSort.$ENTRIES;
        String string3 = this.prefs.getString("trackSort", "dateAdded");
        enumEntriesList.getClass();
        UIntArray.Iterator iterator = new UIntArray.Iterator(4, enumEntriesList);
        while (true) {
            if (!iterator.hasNext()) {
                break;
            }
            Object next = iterator.next();
            if (Intrinsics.areEqual(((Enum) next).name(), string3)) {
                obj2 = next;
                break;
            }
        }
        Object obj6 = (Enum) obj2;
        this.trackSort$delegate = new RealStrongMemoryCache(obj6 != null ? obj6 : obj5, new EQRouteMemory$$ExternalSyntheticLambda0(this, 1));
        this.trackSortAscending$delegate = bool("trackSortAsc", false);
        this.minimumTrackSeconds$delegate = double$default(this, "minTrackSec", 0.0d);
        this.downloadMissingArtwork$delegate = bool("artDownload", true);
        this.driveSyncOnLaunch$delegate = bool("drive.syncOnLaunch", false);
        this.themeID$delegate = string("themeID", "ember");
        this.useAlbumArtColors$delegate = bool("artColors", true);
        this.showWaveformSeekBar$delegate = bool("waveform", true);
        this.showVisualizer$delegate = bool("visualizer", true);
        this.blurredArtBackground$delegate = bool("blurBG", true);
        this.keepScreenAwake$delegate = bool("awake", false);
        this.customAccentHex$delegate = string("accentHex", "");
        this.artworkShape$delegate = enumInt("artShape", ArtworkShape.rounded, ArtworkShape.$ENTRIES, new App$$ExternalSyntheticLambda0(15));
        this.appIconId$delegate = string("appIcon", "03");
        this.appIconDark$delegate = bool("appIconDark", false);
        this.ambientBackground$delegate = bool("ambientBG", false);
        this.breathingArtwork$delegate = bool("breatheArt", true);
        this.artworkGlow$delegate = bool("artGlow", false);
        this.visualizerStyle$delegate = enumInt("vizStyle", VisualizerStyle.bars, VisualizerStyle.$ENTRIES, new App$$ExternalSyntheticLambda0(16));
        this.fontStyle$delegate = enumInt("fontStyle", FontStyle.standard, FontStyle.$ENTRIES, new App$$ExternalSyntheticLambda0(17));
        this.glassControls$delegate = bool("glassUI", false);
        this.powerMode$delegate = enumInt("powerMode", PowerMode.always, PowerMode.$ENTRIES, new App$$ExternalSyntheticLambda0(18));
        this.systemLowPowerMode$delegate = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, neverEqualPolicy);
        this.sleepFadeOut$delegate = bool("sleepFade", true);
        this.sleepFadeSeconds$delegate = double$default(this, "sleepFadeSec", 20.0d);
        this.sleepFinishTrack$delegate = bool("sleepFinish", false);
        this.jsonFormat = DurationKt.Json$default(new App$$ExternalSyntheticLambda0(19));
    }

    public static RealStrongMemoryCache double$default(AppSettings appSettings, String str, double d) {
        SharedPreferences sharedPreferences = appSettings.prefs;
        double longBitsToDouble = sharedPreferences.contains(str) ? Double.longBitsToDouble(sharedPreferences.getLong(str, Double.doubleToRawLongBits(d))) : d;
        if (!Double.isInfinite(longBitsToDouble) && !Double.isNaN(longBitsToDouble)) {
            d = longBitsToDouble;
        }
        return new RealStrongMemoryCache(Double.valueOf(d), new AppSettings$$ExternalSyntheticLambda12(appSettings, str, 1));
    }

    public final void apply(ReverbPreset preset) {
        Intrinsics.checkNotNullParameter(preset, "preset");
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.reverbDamp$delegate.setValue(kPropertyArr[36], Double.valueOf(preset.damp));
        this.reverbFilter$delegate.setValue(kPropertyArr[37], Double.valueOf(preset.filter));
        this.reverbFade$delegate.setValue(kPropertyArr[38], Double.valueOf(preset.fade));
        this.reverbPreDelay$delegate.setValue(kPropertyArr[39], Double.valueOf(preset.preDelay));
        this.reverbPreDelayMix$delegate.setValue(kPropertyArr[40], Double.valueOf(preset.preDelayMix));
        this.reverbSize$delegate.setValue(kPropertyArr[41], Double.valueOf(preset.size));
        this.reverbMix$delegate.setValue(kPropertyArr[42], Double.valueOf(preset.mix));
        String str = preset.name;
        this.reverbPresetName$delegate.setValue(kPropertyArr[35], str);
    }

    public final void applySpatialPreset(SpatialPreset spatialPreset) {
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.spatialAmount$delegate.setValue(kPropertyArr[63], Double.valueOf(spatialPreset.amount));
        this.spatialWidth$delegate.setValue(kPropertyArr[64], Double.valueOf(spatialPreset.width));
        this.spatialCrossfeed$delegate.setValue(kPropertyArr[65], Double.valueOf(spatialPreset.crossfeed));
        this.spatialDepth$delegate.setValue(kPropertyArr[66], Double.valueOf(spatialPreset.depth));
        this.spatialElevation$delegate.setValue(kPropertyArr[67], Double.valueOf(spatialPreset.elevation));
    }

    public final RealStrongMemoryCache bool(String str, boolean z) {
        return new RealStrongMemoryCache(Boolean.valueOf(this.prefs.getBoolean(str, z)), new AppSettings$$ExternalSyntheticLambda12(this, str, 0));
    }

    /* renamed from: double, reason: not valid java name */
    public final RealStrongMemoryCache m681double(String str, double d, Function1 function1) {
        SharedPreferences sharedPreferences = this.prefs;
        double longBitsToDouble = sharedPreferences.contains(str) ? Double.longBitsToDouble(sharedPreferences.getLong(str, Double.doubleToRawLongBits(d))) : d;
        if (!Double.isInfinite(longBitsToDouble) && !Double.isNaN(longBitsToDouble)) {
            d = ((Number) function1.invoke(Double.valueOf(longBitsToDouble))).doubleValue();
        }
        return new RealStrongMemoryCache(Double.valueOf(d), new AppSettings$$ExternalSyntheticLambda12(this, str, 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, kotlin.jvm.functions.Function1] */
    public final RealStrongMemoryCache enumInt(String str, Enum r5, EnumEntriesList enumEntriesList, Function1 function1) {
        ?? r1;
        int i = this.prefs.getInt(str, ((Number) function1.invoke(r5)).intValue());
        Iterator it = enumEntriesList.iterator();
        while (true) {
            if (!it.hasNext()) {
                r1 = 0;
                break;
            }
            r1 = it.next();
            if (((Number) function1.invoke(r1)).intValue() == i) {
                break;
            }
        }
        if (r1 != 0) {
            r5 = r1;
        }
        return new RealStrongMemoryCache(r5, new DialogsKt$$ExternalSyntheticLambda8(this, str, (Object) function1, 3));
    }

    public final boolean getAmbientBackground() {
        return ((Boolean) this.ambientBackground$delegate.getValue($$delegatedProperties[94])).booleanValue();
    }

    public final ArtworkShape getArtworkShape() {
        return (ArtworkShape) this.artworkShape$delegate.getValue($$delegatedProperties[91]);
    }

    public final double getBalance() {
        return ((Number) this.balance$delegate.getValue($$delegatedProperties[69])).doubleValue();
    }

    public final boolean getBatterySaverActive() {
        int ordinal = ((PowerMode) this.powerMode$delegate.getValue($$delegatedProperties[100])).ordinal();
        if (ordinal == 0) {
            return false;
        }
        if (ordinal == 1) {
            return ((Boolean) this.systemLowPowerMode$delegate.getValue()).booleanValue();
        }
        if (ordinal == 2) {
            return true;
        }
        throw new HttpException();
    }

    public final boolean getBlurredArtBackground() {
        return ((Boolean) this.blurredArtBackground$delegate.getValue($$delegatedProperties[88])).booleanValue();
    }

    public final boolean getCrossfadeEnabled() {
        return ((Boolean) this.crossfadeEnabled$delegate.getValue($$delegatedProperties[1])).booleanValue();
    }

    public final boolean getCrossfadeOnManualSkipOnly() {
        return ((Boolean) this.crossfadeOnManualSkipOnly$delegate.getValue($$delegatedProperties[3])).booleanValue();
    }

    public final String getCustomAccentHex() {
        return (String) this.customAccentHex$delegate.getValue($$delegatedProperties[90]);
    }

    public final boolean getEqAutoPreamp() {
        return ((Boolean) this.eqAutoPreamp$delegate.getValue($$delegatedProperties[27])).booleanValue();
    }

    public final List getEqBands() {
        return (List) this.eqBands$delegate.getValue($$delegatedProperties[24]);
    }

    public final boolean getEqEnabled() {
        return ((Boolean) this.eqEnabled$delegate.getValue($$delegatedProperties[22])).booleanValue();
    }

    public final boolean getEqPerDevice() {
        return ((Boolean) this.eqPerDevice$delegate.getValue($$delegatedProperties[26])).booleanValue();
    }

    public final double getEqPreampDB() {
        return ((Number) this.eqPreampDB$delegate.getValue($$delegatedProperties[23])).doubleValue();
    }

    public final boolean getGlassControls() {
        return ((Boolean) this.glassControls$delegate.getValue($$delegatedProperties[99])).booleanValue();
    }

    public final boolean getKeepScreenAwake() {
        return ((Boolean) this.keepScreenAwake$delegate.getValue($$delegatedProperties[89])).booleanValue();
    }

    public final double getMasterPreampDB() {
        return ((Number) this.masterPreampDB$delegate.getValue($$delegatedProperties[74])).doubleValue();
    }

    public final boolean getMonoDownmix() {
        return ((Boolean) this.monoDownmix$delegate.getValue($$delegatedProperties[70])).booleanValue();
    }

    public final boolean getPauseOnDisconnect() {
        return ((Boolean) this.pauseOnDisconnect$delegate.getValue($$delegatedProperties[7])).booleanValue();
    }

    public final double getPitchCents() {
        return ((Number) this.pitchCents$delegate.getValue($$delegatedProperties[15])).doubleValue();
    }

    public final double getPlaybackRate() {
        return ((Number) this.playbackRate$delegate.getValue($$delegatedProperties[14])).doubleValue();
    }

    public final boolean getPreventClipping() {
        return ((Boolean) this.preventClipping$delegate.getValue($$delegatedProperties[20])).booleanValue();
    }

    public final RepeatMode getRepeatMode() {
        return (RepeatMode) this.repeatMode$delegate.getValue($$delegatedProperties[10]);
    }

    public final double getReplayGainFallbackDB() {
        return ((Number) this.replayGainFallbackDB$delegate.getValue($$delegatedProperties[19])).doubleValue();
    }

    public final ReplayGainMode getReplayGainMode() {
        return (ReplayGainMode) this.replayGainMode$delegate.getValue($$delegatedProperties[17]);
    }

    public final double getReplayGainPreampDB() {
        return ((Number) this.replayGainPreampDB$delegate.getValue($$delegatedProperties[18])).doubleValue();
    }

    public final double getReverbBassDistance() {
        return ((Number) this.reverbBassDistance$delegate.getValue($$delegatedProperties[60])).doubleValue();
    }

    public final double getReverbClarity() {
        return ((Number) this.reverbClarity$delegate.getValue($$delegatedProperties[59])).doubleValue();
    }

    public final boolean getReverbEnabled() {
        return ((Boolean) this.reverbEnabled$delegate.getValue($$delegatedProperties[34])).booleanValue();
    }

    public final ReverbEngine getReverbEngine() {
        return (ReverbEngine) this.reverbEngine$delegate.getValue($$delegatedProperties[45]);
    }

    public final String getReverbPresetName() {
        return (String) this.reverbPresetName$delegate.getValue($$delegatedProperties[35]);
    }

    public final double getRewindOnPrevSeconds() {
        return ((Number) this.rewindOnPrevSeconds$delegate.getValue($$delegatedProperties[9])).doubleValue();
    }

    public final double getSeekStepSeconds() {
        return ((Number) this.seekStepSeconds$delegate.getValue($$delegatedProperties[8])).doubleValue();
    }

    public final String getSelectedPresetName() {
        return (String) this.selectedPresetName$delegate.getValue($$delegatedProperties[25]);
    }

    public final boolean getShowVisualizer() {
        return ((Boolean) this.showVisualizer$delegate.getValue($$delegatedProperties[87])).booleanValue();
    }

    public final ShuffleMode getShuffleMode() {
        return (ShuffleMode) this.shuffleMode$delegate.getValue($$delegatedProperties[11]);
    }

    public final boolean getSleepFadeOut() {
        return ((Boolean) this.sleepFadeOut$delegate.getValue($$delegatedProperties[101])).booleanValue();
    }

    public final boolean getSpatialEnabled() {
        return ((Boolean) this.spatialEnabled$delegate.getValue($$delegatedProperties[62])).booleanValue();
    }

    public final double getStereoWidth() {
        return ((Number) this.stereoWidth$delegate.getValue($$delegatedProperties[68])).doubleValue();
    }

    public final String getString(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "default");
        String string = this.prefs.getString(str, str2);
        return string == null ? str2 : string;
    }

    public final double getStudioBassDecay() {
        return ((Number) this.studioBassDecay$delegate.getValue($$delegatedProperties[51])).doubleValue();
    }

    public final double getStudioDecay() {
        return ((Number) this.studioDecay$delegate.getValue($$delegatedProperties[48])).doubleValue();
    }

    public final double getStudioEarly() {
        return ((Number) this.studioEarly$delegate.getValue($$delegatedProperties[57])).doubleValue();
    }

    public final double getStudioPreDelayMS() {
        return ((Number) this.studioPreDelayMS$delegate.getValue($$delegatedProperties[50])).doubleValue();
    }

    public final String getStudioPresetName() {
        return (String) this.studioPresetName$delegate.getValue($$delegatedProperties[46]);
    }

    public final double getStudioTrebleDecay() {
        return ((Number) this.studioTrebleDecay$delegate.getValue($$delegatedProperties[52])).doubleValue();
    }

    public final boolean getTempoPitchLinked() {
        return ((Boolean) this.tempoPitchLinked$delegate.getValue($$delegatedProperties[16])).booleanValue();
    }

    public final String getThemeID() {
        return (String) this.themeID$delegate.getValue($$delegatedProperties[84]);
    }

    public final boolean getToneEnabled() {
        return ((Boolean) this.toneEnabled$delegate.getValue($$delegatedProperties[29])).booleanValue();
    }

    public final boolean getUseAlbumArtColors() {
        return ((Boolean) this.useAlbumArtColors$delegate.getValue($$delegatedProperties[85])).booleanValue();
    }

    public final List getUserPresets() {
        return (List) this.userPresets$delegate.getValue($$delegatedProperties[28]);
    }

    public final void putBoolean(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.prefs.edit().putBoolean(key, z).apply();
    }

    public final void putString(String str, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.prefs.edit().putString(str, value).apply();
    }

    public final void setEqBands(List list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.eqBands$delegate.setValue($$delegatedProperties[24], list);
    }

    public final void setEqPreampDB(double d) {
        this.eqPreampDB$delegate.setValue($$delegatedProperties[23], Double.valueOf(d));
    }

    public final void setMasterPreampDB(double d) {
        this.masterPreampDB$delegate.setValue($$delegatedProperties[74], Double.valueOf(d));
    }

    public final void setPitchCents(double d) {
        this.pitchCents$delegate.setValue($$delegatedProperties[15], Double.valueOf(d));
    }

    public final void setPlaybackRate(double d) {
        this.playbackRate$delegate.setValue($$delegatedProperties[14], Double.valueOf(d));
    }

    public final void setRepeatMode(RepeatMode repeatMode) {
        Intrinsics.checkNotNullParameter(repeatMode, "<set-?>");
        this.repeatMode$delegate.setValue($$delegatedProperties[10], repeatMode);
    }

    public final void setReverbBassDistance(double d) {
        this.reverbBassDistance$delegate.setValue($$delegatedProperties[60], Double.valueOf(d));
    }

    public final void setReverbClarity(double d) {
        this.reverbClarity$delegate.setValue($$delegatedProperties[59], Double.valueOf(d));
    }

    public final void setReverbEnabled(boolean z) {
        this.reverbEnabled$delegate.setValue($$delegatedProperties[34], Boolean.valueOf(z));
    }

    public final void setSelectedPresetName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectedPresetName$delegate.setValue($$delegatedProperties[25], str);
    }

    public final void setShuffleMode(ShuffleMode shuffleMode) {
        Intrinsics.checkNotNullParameter(shuffleMode, "<set-?>");
        this.shuffleMode$delegate.setValue($$delegatedProperties[11], shuffleMode);
    }

    public final RealStrongMemoryCache string(String str, String str2) {
        String string = this.prefs.getString(str, str2);
        if (string != null) {
            str2 = string;
        }
        return new RealStrongMemoryCache(str2, new AppSettings$$ExternalSyntheticLambda12(this, str, 2));
    }

    public final void apply(StudioReverbPreset preset) {
        Intrinsics.checkNotNullParameter(preset, "preset");
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.studioDecay$delegate.setValue(kPropertyArr[48], Double.valueOf(preset.decay));
        this.studioSize$delegate.setValue(kPropertyArr[49], Double.valueOf(preset.size));
        this.studioPreDelayMS$delegate.setValue(kPropertyArr[50], Double.valueOf(preset.preDelayMS));
        this.studioBassDecay$delegate.setValue(kPropertyArr[51], Double.valueOf(preset.bassDecay));
        this.studioTrebleDecay$delegate.setValue(kPropertyArr[52], Double.valueOf(preset.trebleDecay));
        this.studioLowCut$delegate.setValue(kPropertyArr[53], Double.valueOf(preset.lowCut));
        this.studioHighCut$delegate.setValue(kPropertyArr[54], Double.valueOf(preset.highCut));
        this.studioDiffusion$delegate.setValue(kPropertyArr[55], Double.valueOf(preset.diffusion));
        this.studioModulation$delegate.setValue(kPropertyArr[56], Double.valueOf(preset.modulation));
        this.studioEarly$delegate.setValue(kPropertyArr[57], Double.valueOf(preset.early));
        this.studioWidth$delegate.setValue(kPropertyArr[58], Double.valueOf(preset.width));
        this.studioMix$delegate.setValue(kPropertyArr[47], Double.valueOf(preset.mix));
        double presence = preset.getPresence();
        this.studioPresence$delegate.setValue(kPropertyArr[61], Double.valueOf(presence));
        String str = preset.name;
        this.studioPresetName$delegate.setValue(kPropertyArr[46], str);
    }
}
