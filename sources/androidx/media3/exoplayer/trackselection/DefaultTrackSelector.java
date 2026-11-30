package androidx.media3.exoplayer.trackselection;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.AudioManager;
import android.media.Spatializer;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.Display;
import android.view.WindowManager;
import android.view.accessibility.CaptioningManager;
import androidx.compose.runtime.ComposerKt$$ExternalSyntheticLambda1;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.Format;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.TrackSelectionOverride;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.container.ReorderingSeiMessageQueue;
import androidx.media3.exoplayer.BaseRenderer;
import androidx.media3.exoplayer.ExoPlayerImplInternal;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.session.DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0;
import coil.disk.DiskLruCache;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.collect.ComparatorOrdering;
import com.google.common.collect.ComparisonChain;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.NaturalOrdering;
import com.google.common.collect.Ordering;
import com.google.common.collect.RegularImmutableList;
import com.google.common.collect.ReverseNaturalOrdering;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.RandomAccess;
import kotlin.time.DurationKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import okio.Path;

/* loaded from: classes.dex */
public final class DefaultTrackSelector extends MappingTrackSelector {
    public static final Ordering FORMAT_VALUE_ORDERING = new ComparatorOrdering(new ComposerKt$$ExternalSyntheticLambda1(6));
    public AudioAttributes audioAttributes;
    public final Context context;
    public final boolean deviceIsTV;
    public final Object lock;
    public Parameters parameters;
    public final DiskLruCache.Editor spatializer;
    public final Path.Companion trackSelectionFactory;

    public final class AudioTrackInfo extends TrackInfo implements Comparable {
        public final boolean allowMixedMimeTypes;
        public final int bitrate;
        public final int channelCount;
        public final boolean hasMainOrNoRoleFlag;
        public final boolean isDefaultSelectionFlag;
        public final boolean isObjectBasedAudio;
        public final boolean isWithinConstraints;
        public final boolean isWithinRendererCapabilities;
        public final String language;
        public final int localeLanguageMatchIndex;
        public final int localeLanguageScore;
        public final Parameters parameters;
        public final int preferredLanguageIndex;
        public final int preferredLanguageScore;
        public final int preferredMimeTypeMatchIndex;
        public final int preferredRoleFlagsScore;
        public final int sampleRate;
        public final int selectionEligibility;
        public final boolean usesHardwareAcceleration;
        public final boolean usesPrimaryDecoder;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00cf  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00eb  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x0109  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x0116  */
        /* JADX WARN: Removed duplicated region for block: B:80:0x0118  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x010b  */
        /* JADX WARN: Removed duplicated region for block: B:85:0x00ff A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:86:0x00dc A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public AudioTrackInfo(int i, TrackGroup trackGroup, int i2, Parameters parameters, int i3, boolean z, DefaultTrackSelector$$ExternalSyntheticLambda9 defaultTrackSelector$$ExternalSyntheticLambda9, int i4) {
            super(i, trackGroup, i2);
            int i5;
            int i6;
            boolean z2;
            boolean z3;
            String[] systemLanguageCodes;
            int i7;
            int i8;
            int i9;
            RegularImmutableList regularImmutableList;
            Parameters parameters2;
            boolean z4;
            int i10;
            Format format;
            int i11 = 0;
            this.parameters = parameters;
            int i12 = parameters.allowAudioNonSeamlessAdaptiveness ? 24 : 16;
            this.allowMixedMimeTypes = false;
            this.language = DefaultTrackSelector.normalizeUndeterminedLanguageToNull(this.format.language);
            this.isWithinRendererCapabilities = BaseRenderer.isFormatSupported(i3, false);
            int i13 = 0;
            while (true) {
                RegularImmutableList regularImmutableList2 = parameters.preferredAudioLanguages;
                i5 = Integer.MAX_VALUE;
                if (i13 >= regularImmutableList2.size()) {
                    i6 = 0;
                    i13 = Integer.MAX_VALUE;
                    break;
                } else {
                    i6 = DefaultTrackSelector.getFormatLanguageScore(this.format, (String) regularImmutableList2.get(i13), false);
                    if (i6 > 0) {
                        break;
                    } else {
                        i13++;
                    }
                }
            }
            this.preferredLanguageIndex = i13;
            this.preferredLanguageScore = i6;
            this.preferredRoleFlagsScore = DefaultTrackSelector.access$4200(this.format.roleFlags, parameters.preferredAudioRoleFlags);
            Format format2 = this.format;
            int i14 = format2.roleFlags;
            this.hasMainOrNoRoleFlag = i14 == 0 || (i14 & 1) != 0;
            this.isDefaultSelectionFlag = (format2.selectionFlags & 1) != 0;
            String str = format2.sampleMimeType;
            if (str != null) {
                switch (str.hashCode()) {
                    case -2123537834:
                        if (str.equals("audio/eac3-joc")) {
                            z2 = false;
                            break;
                        }
                        z2 = -1;
                        break;
                    case 187078297:
                        if (str.equals("audio/ac4")) {
                            z2 = true;
                            break;
                        }
                        z2 = -1;
                        break;
                    case 1504698186:
                        if (str.equals("audio/iamf")) {
                            z2 = 2;
                            break;
                        }
                        z2 = -1;
                        break;
                    default:
                        z2 = -1;
                        break;
                }
                switch (z2) {
                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    case true:
                    case true:
                        z3 = true;
                        break;
                }
                this.isObjectBasedAudio = z3;
                Format format3 = this.format;
                int i15 = format3.channelCount;
                this.channelCount = i15;
                this.sampleRate = format3.sampleRate;
                int i16 = format3.bitrate;
                this.bitrate = i16;
                this.isWithinConstraints = (i16 != -1 || i16 <= parameters.maxAudioBitrate) && (i15 == -1 || i15 <= parameters.maxAudioChannelCount) && defaultTrackSelector$$ExternalSyntheticLambda9.apply(format3);
                systemLanguageCodes = Util.getSystemLanguageCodes();
                i7 = 0;
                while (true) {
                    if (i7 >= systemLanguageCodes.length) {
                        i8 = DefaultTrackSelector.getFormatLanguageScore(this.format, systemLanguageCodes[i7], false);
                        if (i8 <= 0) {
                            i7++;
                        }
                    } else {
                        i8 = 0;
                        i7 = Integer.MAX_VALUE;
                    }
                }
                this.localeLanguageMatchIndex = i7;
                this.localeLanguageScore = i8;
                i9 = 0;
                while (true) {
                    regularImmutableList = parameters.preferredAudioMimeTypes;
                    if (i9 < regularImmutableList.size()) {
                        String str2 = this.format.sampleMimeType;
                        if (str2 == null || !str2.equals(regularImmutableList.get(i9))) {
                            i9++;
                        } else {
                            i5 = i9;
                        }
                    }
                }
                this.preferredMimeTypeMatchIndex = i5;
                this.usesPrimaryDecoder = BaseRenderer.getDecoderSupport(i3) != 128;
                this.usesHardwareAcceleration = BaseRenderer.getHardwareAccelerationSupport(i3) != 64;
                parameters2 = this.parameters;
                if (BaseRenderer.isFormatSupported(i3, parameters2.exceedRendererCapabilitiesIfNecessary) && ((z4 = this.isWithinConstraints) || parameters2.exceedAudioConstraintsIfNecessary)) {
                    TrackSelectionParameters.AudioOffloadPreferences audioOffloadPreferences = parameters2.audioOffloadPreferences;
                    i10 = audioOffloadPreferences.audioOffloadMode;
                    format = this.format;
                    if (i10 == 2 || DefaultTrackSelector.rendererSupportsOffload(parameters2, i3, format)) {
                        i11 = (BaseRenderer.isFormatSupported(i3, false) || !z4 || format.bitrate == -1 || parameters2.forceHighestSupportedBitrate || parameters2.forceLowestBitrate || (!parameters2.allowMultipleAdaptiveSelections && z) || audioOffloadPreferences.audioOffloadMode == 2 || (i12 & i3) == 0) ? 1 : 2;
                    }
                }
                this.selectionEligibility = i11;
            }
            z3 = false;
            this.isObjectBasedAudio = z3;
            Format format32 = this.format;
            int i152 = format32.channelCount;
            this.channelCount = i152;
            this.sampleRate = format32.sampleRate;
            int i162 = format32.bitrate;
            this.bitrate = i162;
            this.isWithinConstraints = (i162 != -1 || i162 <= parameters.maxAudioBitrate) && (i152 == -1 || i152 <= parameters.maxAudioChannelCount) && defaultTrackSelector$$ExternalSyntheticLambda9.apply(format32);
            systemLanguageCodes = Util.getSystemLanguageCodes();
            i7 = 0;
            while (true) {
                if (i7 >= systemLanguageCodes.length) {
                }
                i7++;
            }
            this.localeLanguageMatchIndex = i7;
            this.localeLanguageScore = i8;
            i9 = 0;
            while (true) {
                regularImmutableList = parameters.preferredAudioMimeTypes;
                if (i9 < regularImmutableList.size()) {
                }
                i9++;
            }
            this.preferredMimeTypeMatchIndex = i5;
            this.usesPrimaryDecoder = BaseRenderer.getDecoderSupport(i3) != 128;
            this.usesHardwareAcceleration = BaseRenderer.getHardwareAccelerationSupport(i3) != 64;
            parameters2 = this.parameters;
            if (BaseRenderer.isFormatSupported(i3, parameters2.exceedRendererCapabilitiesIfNecessary)) {
                TrackSelectionParameters.AudioOffloadPreferences audioOffloadPreferences2 = parameters2.audioOffloadPreferences;
                i10 = audioOffloadPreferences2.audioOffloadMode;
                format = this.format;
                if (i10 == 2) {
                }
                i11 = (BaseRenderer.isFormatSupported(i3, false) || !z4 || format.bitrate == -1 || parameters2.forceHighestSupportedBitrate || parameters2.forceLowestBitrate || (!parameters2.allowMultipleAdaptiveSelections && z) || audioOffloadPreferences2.audioOffloadMode == 2 || (i12 & i3) == 0) ? 1 : 2;
            }
            this.selectionEligibility = i11;
        }

        @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo
        public final int getSelectionEligibility() {
            return this.selectionEligibility;
        }

        @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo
        public final boolean isCompatibleForAdaptationWith(TrackInfo trackInfo) {
            int i;
            String str;
            AudioTrackInfo audioTrackInfo = (AudioTrackInfo) trackInfo;
            this.parameters.getClass();
            Format format = this.format;
            int i2 = format.channelCount;
            if (i2 != -1) {
                Format format2 = audioTrackInfo.format;
                if (i2 == format2.channelCount && ((this.allowMixedMimeTypes || ((str = format.sampleMimeType) != null && TextUtils.equals(str, format2.sampleMimeType))) && (i = format.sampleRate) != -1 && i == format2.sampleRate)) {
                    if (this.usesPrimaryDecoder == audioTrackInfo.usesPrimaryDecoder && this.usesHardwareAcceleration == audioTrackInfo.usesHardwareAcceleration) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // java.lang.Comparable
        public final int compareTo(AudioTrackInfo audioTrackInfo) {
            boolean z = this.isWithinRendererCapabilities;
            boolean z2 = this.isWithinConstraints;
            Ordering reverse = (z2 && z) ? DefaultTrackSelector.FORMAT_VALUE_ORDERING : DefaultTrackSelector.FORMAT_VALUE_ORDERING.reverse();
            ComparisonChain compareFalseFirst = ComparisonChain.ACTIVE.compareFalseFirst(z, audioTrackInfo.isWithinRendererCapabilities);
            Integer valueOf = Integer.valueOf(this.preferredLanguageIndex);
            Integer valueOf2 = Integer.valueOf(audioTrackInfo.preferredLanguageIndex);
            NaturalOrdering.INSTANCE.getClass();
            ReverseNaturalOrdering reverseNaturalOrdering = ReverseNaturalOrdering.INSTANCE;
            ComparisonChain compare = compareFalseFirst.compare(valueOf, valueOf2, reverseNaturalOrdering).compare(this.preferredLanguageScore, audioTrackInfo.preferredLanguageScore).compare(this.preferredRoleFlagsScore, audioTrackInfo.preferredRoleFlagsScore).compareFalseFirst(this.isDefaultSelectionFlag, audioTrackInfo.isDefaultSelectionFlag).compareFalseFirst(this.hasMainOrNoRoleFlag, audioTrackInfo.hasMainOrNoRoleFlag).compare(Integer.valueOf(this.localeLanguageMatchIndex), Integer.valueOf(audioTrackInfo.localeLanguageMatchIndex), reverseNaturalOrdering).compare(this.localeLanguageScore, audioTrackInfo.localeLanguageScore).compareFalseFirst(z2, audioTrackInfo.isWithinConstraints).compare(Integer.valueOf(this.preferredMimeTypeMatchIndex), Integer.valueOf(audioTrackInfo.preferredMimeTypeMatchIndex), reverseNaturalOrdering);
            boolean z3 = this.parameters.forceLowestBitrate;
            int i = this.bitrate;
            int i2 = audioTrackInfo.bitrate;
            if (z3) {
                compare = compare.compare(Integer.valueOf(i), Integer.valueOf(i2), DefaultTrackSelector.FORMAT_VALUE_ORDERING.reverse());
            }
            ComparisonChain compare2 = compare.compareFalseFirst(this.usesPrimaryDecoder, audioTrackInfo.usesPrimaryDecoder).compareFalseFirst(this.usesHardwareAcceleration, audioTrackInfo.usesHardwareAcceleration).compareFalseFirst(this.isObjectBasedAudio, audioTrackInfo.isObjectBasedAudio).compare(Integer.valueOf(this.channelCount), Integer.valueOf(audioTrackInfo.channelCount), reverse).compare(Integer.valueOf(this.sampleRate), Integer.valueOf(audioTrackInfo.sampleRate), reverse);
            int i3 = Util.SDK_INT;
            if (Objects.equals(this.language, audioTrackInfo.language)) {
                compare2 = compare2.compare(Integer.valueOf(i), Integer.valueOf(i2), reverse);
            }
            return compare2.result();
        }
    }

    public final class ImageTrackInfo extends TrackInfo implements Comparable {
        public final int pixelCount;
        public final int selectionEligibility;

        public ImageTrackInfo(int i, TrackGroup trackGroup, int i2, Parameters parameters, int i3) {
            super(i, trackGroup, i2);
            this.selectionEligibility = BaseRenderer.isFormatSupported(i3, parameters.exceedRendererCapabilitiesIfNecessary) ? 1 : 0;
            this.pixelCount = this.format.getPixelCount();
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return Integer.compare(this.pixelCount, ((ImageTrackInfo) obj).pixelCount);
        }

        @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo
        public final int getSelectionEligibility() {
            return this.selectionEligibility;
        }

        @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo
        public final /* bridge */ /* synthetic */ boolean isCompatibleForAdaptationWith(TrackInfo trackInfo) {
            return false;
        }
    }

    public final class OtherTrackScore implements Comparable {
        public final boolean isDefault;
        public final boolean isWithinRendererCapabilities;

        public OtherTrackScore(Format format, int i) {
            this.isDefault = (format.selectionFlags & 1) != 0;
            this.isWithinRendererCapabilities = BaseRenderer.isFormatSupported(i, false);
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            OtherTrackScore otherTrackScore = (OtherTrackScore) obj;
            return ComparisonChain.ACTIVE.compareFalseFirst(this.isWithinRendererCapabilities, otherTrackScore.isWithinRendererCapabilities).compareFalseFirst(this.isDefault, otherTrackScore.isDefault).result();
        }
    }

    public final class TextTrackInfo extends TrackInfo implements Comparable {
        public final boolean hasCaptionRoleFlags;
        public final boolean isDefault;
        public final boolean isForced;
        public final boolean isWithinRendererCapabilities;
        public final int preferredLanguageIndex;
        public final int preferredLanguageScore;
        public final int preferredRoleFlagsScore;
        public final int selectedAudioLanguageScore;
        public final int selectionEligibility;

        public TextTrackInfo(int i, TrackGroup trackGroup, int i2, Parameters parameters, int i3, String str) {
            super(i, trackGroup, i2);
            int i4;
            int i5 = 0;
            this.isWithinRendererCapabilities = BaseRenderer.isFormatSupported(i3, false);
            int i6 = this.format.selectionFlags & (~parameters.ignoredTextSelectionFlags);
            this.isDefault = (i6 & 1) != 0;
            this.isForced = (i6 & 2) != 0;
            RegularImmutableList regularImmutableList = parameters.preferredTextLanguages;
            RegularImmutableList of = regularImmutableList.isEmpty() ? ImmutableList.of((Object) "") : regularImmutableList;
            int i7 = 0;
            while (true) {
                if (i7 >= of.size()) {
                    i7 = Integer.MAX_VALUE;
                    i4 = 0;
                    break;
                } else {
                    i4 = DefaultTrackSelector.getFormatLanguageScore(this.format, (String) of.get(i7), parameters.selectUndeterminedTextLanguage);
                    if (i4 > 0) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            this.preferredLanguageIndex = i7;
            this.preferredLanguageScore = i4;
            int access$4200 = DefaultTrackSelector.access$4200(this.format.roleFlags, parameters.preferredTextRoleFlags);
            this.preferredRoleFlagsScore = access$4200;
            this.hasCaptionRoleFlags = (this.format.roleFlags & 1088) != 0;
            int formatLanguageScore = DefaultTrackSelector.getFormatLanguageScore(this.format, str, DefaultTrackSelector.normalizeUndeterminedLanguageToNull(str) == null);
            this.selectedAudioLanguageScore = formatLanguageScore;
            boolean z = i4 > 0 || (regularImmutableList.isEmpty() && access$4200 > 0) || this.isDefault || (this.isForced && formatLanguageScore > 0);
            if (BaseRenderer.isFormatSupported(i3, parameters.exceedRendererCapabilitiesIfNecessary) && z) {
                i5 = 1;
            }
            this.selectionEligibility = i5;
        }

        @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo
        public final int getSelectionEligibility() {
            return this.selectionEligibility;
        }

        @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo
        public final /* bridge */ /* synthetic */ boolean isCompatibleForAdaptationWith(TrackInfo trackInfo) {
            return false;
        }

        @Override // java.lang.Comparable
        public final int compareTo(TextTrackInfo textTrackInfo) {
            ComparisonChain compareFalseFirst = ComparisonChain.ACTIVE.compareFalseFirst(this.isWithinRendererCapabilities, textTrackInfo.isWithinRendererCapabilities);
            Integer valueOf = Integer.valueOf(this.preferredLanguageIndex);
            Integer valueOf2 = Integer.valueOf(textTrackInfo.preferredLanguageIndex);
            Comparator comparator = NaturalOrdering.INSTANCE;
            comparator.getClass();
            ReverseNaturalOrdering reverseNaturalOrdering = ReverseNaturalOrdering.INSTANCE;
            ComparisonChain compare = compareFalseFirst.compare(valueOf, valueOf2, reverseNaturalOrdering);
            int i = this.preferredLanguageScore;
            ComparisonChain compare2 = compare.compare(i, textTrackInfo.preferredLanguageScore);
            int i2 = this.preferredRoleFlagsScore;
            ComparisonChain compareFalseFirst2 = compare2.compare(i2, textTrackInfo.preferredRoleFlagsScore).compareFalseFirst(this.isDefault, textTrackInfo.isDefault);
            Boolean valueOf3 = Boolean.valueOf(this.isForced);
            Boolean valueOf4 = Boolean.valueOf(textTrackInfo.isForced);
            if (i != 0) {
                comparator = reverseNaturalOrdering;
            }
            ComparisonChain compare3 = compareFalseFirst2.compare(valueOf3, valueOf4, comparator).compare(this.selectedAudioLanguageScore, textTrackInfo.selectedAudioLanguageScore);
            if (i2 == 0) {
                compare3 = compare3.compareTrueFirst(this.hasCaptionRoleFlags, textTrackInfo.hasCaptionRoleFlags);
            }
            return compare3.result();
        }
    }

    public abstract class TrackInfo {
        public final Format format;
        public final int rendererIndex;
        public final TrackGroup trackGroup;
        public final int trackIndex;

        public interface Factory {
            RegularImmutableList create(int i, TrackGroup trackGroup, int[] iArr);
        }

        public TrackInfo(int i, TrackGroup trackGroup, int i2) {
            this.rendererIndex = i;
            this.trackGroup = trackGroup;
            this.trackIndex = i2;
            this.format = trackGroup.formats[i2];
        }

        public abstract int getSelectionEligibility();

        public abstract boolean isCompatibleForAdaptationWith(TrackInfo trackInfo);
    }

    public final class VideoTrackInfo extends TrackInfo {
        public final boolean allowMixedMimeTypes;
        public final int bitrate;
        public final int codecPreferenceScore;
        public final boolean hasMainOrNoRoleFlag;
        public final boolean hasReasonableFrameRate;
        public final boolean isWithinMaxConstraints;
        public final boolean isWithinMinConstraints;
        public final boolean isWithinRendererCapabilities;
        public final Parameters parameters;
        public final int pixelCount;
        public final int preferredMimeTypeMatchIndex;
        public final int preferredRoleFlagsScore;
        public final int selectionEligibility;
        public final boolean usesHardwareAcceleration;
        public final boolean usesPrimaryDecoder;

        public static int $r8$lambda$mN6XX8i7M4d49ufL_31PyFTAA68(VideoTrackInfo videoTrackInfo, VideoTrackInfo videoTrackInfo2) {
            ComparisonChain compareFalseFirst = ComparisonChain.ACTIVE.compareFalseFirst(videoTrackInfo.isWithinRendererCapabilities, videoTrackInfo2.isWithinRendererCapabilities).compare(videoTrackInfo.preferredRoleFlagsScore, videoTrackInfo2.preferredRoleFlagsScore).compareFalseFirst(videoTrackInfo.hasMainOrNoRoleFlag, videoTrackInfo2.hasMainOrNoRoleFlag).compareFalseFirst(videoTrackInfo.hasReasonableFrameRate, videoTrackInfo2.hasReasonableFrameRate).compareFalseFirst(videoTrackInfo.isWithinMaxConstraints, videoTrackInfo2.isWithinMaxConstraints).compareFalseFirst(videoTrackInfo.isWithinMinConstraints, videoTrackInfo2.isWithinMinConstraints);
            Integer valueOf = Integer.valueOf(videoTrackInfo.preferredMimeTypeMatchIndex);
            Integer valueOf2 = Integer.valueOf(videoTrackInfo2.preferredMimeTypeMatchIndex);
            NaturalOrdering.INSTANCE.getClass();
            ComparisonChain compare = compareFalseFirst.compare(valueOf, valueOf2, ReverseNaturalOrdering.INSTANCE);
            boolean z = videoTrackInfo2.usesPrimaryDecoder;
            boolean z2 = videoTrackInfo.usesPrimaryDecoder;
            ComparisonChain compareFalseFirst2 = compare.compareFalseFirst(z2, z);
            boolean z3 = videoTrackInfo2.usesHardwareAcceleration;
            boolean z4 = videoTrackInfo.usesHardwareAcceleration;
            ComparisonChain compareFalseFirst3 = compareFalseFirst2.compareFalseFirst(z4, z3);
            if (z2 && z4) {
                compareFalseFirst3 = compareFalseFirst3.compare(videoTrackInfo.codecPreferenceScore, videoTrackInfo2.codecPreferenceScore);
            }
            return compareFalseFirst3.result();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:118:0x00ea  */
        /* JADX WARN: Removed duplicated region for block: B:119:0x00dd  */
        /* JADX WARN: Removed duplicated region for block: B:123:0x00ce A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:44:0x0082  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x00a9  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x00bb  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x00db  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x00e8  */
        /* JADX WARN: Removed duplicated region for block: B:71:0x014b  */
        /* JADX WARN: Removed duplicated region for block: B:95:0x00f6  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public VideoTrackInfo(int i, TrackGroup trackGroup, int i2, Parameters parameters, int i3, int i4, boolean z) {
            super(i, trackGroup, i2);
            boolean z2;
            boolean z3;
            int i5;
            RegularImmutableList regularImmutableList;
            String str;
            boolean z4;
            Format format;
            boolean z5;
            Format format2;
            int i6;
            int i7;
            float f;
            int i8;
            Format format3;
            int i9;
            int i10;
            int i11;
            int i12 = 4;
            int i13 = 0;
            this.parameters = parameters;
            int i14 = parameters.allowVideoNonSeamlessAdaptiveness ? 24 : 16;
            this.allowMixedMimeTypes = false;
            if (z && (((i9 = (format3 = this.format).width) == -1 || i9 <= parameters.maxVideoWidth) && ((i10 = format3.height) == -1 || i10 <= parameters.maxVideoHeight))) {
                float f2 = format3.frameRate;
                if ((f2 == -1.0f || f2 <= parameters.maxVideoFrameRate) && ((i11 = format3.bitrate) == -1 || i11 <= parameters.maxVideoBitrate)) {
                    z2 = true;
                    this.isWithinMaxConstraints = z2;
                    if (z && (((i6 = (format2 = this.format).width) == -1 || i6 >= parameters.minVideoWidth) && ((i7 = format2.height) == -1 || i7 >= parameters.minVideoHeight))) {
                        f = format2.frameRate;
                        if ((f != -1.0f || f >= parameters.minVideoFrameRate) && ((i8 = format2.bitrate) == -1 || i8 >= parameters.minVideoBitrate)) {
                            z3 = true;
                            this.isWithinMinConstraints = z3;
                            this.isWithinRendererCapabilities = BaseRenderer.isFormatSupported(i3, false);
                            Format format4 = this.format;
                            float f3 = format4.frameRate;
                            this.hasReasonableFrameRate = f3 == -1.0f && f3 >= 10.0f;
                            this.bitrate = format4.bitrate;
                            this.pixelCount = format4.getPixelCount();
                            this.preferredRoleFlagsScore = DefaultTrackSelector.access$4200(this.format.roleFlags, parameters.preferredVideoRoleFlags);
                            int i15 = this.format.roleFlags;
                            this.hasMainOrNoRoleFlag = (i15 == 0 && (i15 & 1) == 0) ? false : true;
                            i5 = 0;
                            while (true) {
                                regularImmutableList = parameters.preferredVideoMimeTypes;
                                if (i5 < regularImmutableList.size()) {
                                    i5 = Integer.MAX_VALUE;
                                    break;
                                }
                                String str2 = this.format.sampleMimeType;
                                if (str2 != null && str2.equals(regularImmutableList.get(i5))) {
                                    break;
                                } else {
                                    i5++;
                                }
                            }
                            this.preferredMimeTypeMatchIndex = i5;
                            this.usesPrimaryDecoder = BaseRenderer.getDecoderSupport(i3) != 128;
                            this.usesHardwareAcceleration = BaseRenderer.getHardwareAccelerationSupport(i3) != 64;
                            str = this.format.sampleMimeType;
                            if (str != null) {
                                switch (str.hashCode()) {
                                    case -1851077871:
                                        if (str.equals("video/dolby-vision")) {
                                            z4 = false;
                                            break;
                                        }
                                        z4 = -1;
                                        break;
                                    case -1662735862:
                                        if (str.equals("video/av01")) {
                                            z4 = true;
                                            break;
                                        }
                                        z4 = -1;
                                        break;
                                    case -1662541442:
                                        if (str.equals("video/hevc")) {
                                            z4 = 2;
                                            break;
                                        }
                                        z4 = -1;
                                        break;
                                    case 1331836730:
                                        if (str.equals("video/avc")) {
                                            z4 = 3;
                                            break;
                                        }
                                        z4 = -1;
                                        break;
                                    case 1599127257:
                                        if (str.equals("video/x-vnd.on2.vp9")) {
                                            z4 = 4;
                                            break;
                                        }
                                        z4 = -1;
                                        break;
                                    default:
                                        z4 = -1;
                                        break;
                                }
                                switch (z4) {
                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                        i12 = 5;
                                        break;
                                    case true:
                                        i12 = 3;
                                        break;
                                    case true:
                                        i12 = 1;
                                        break;
                                    case true:
                                        i12 = 2;
                                        break;
                                }
                                this.codecPreferenceScore = i12;
                                format = this.format;
                                if ((format.roleFlags & 16384) == 0) {
                                    Parameters parameters2 = this.parameters;
                                    if (BaseRenderer.isFormatSupported(i3, parameters2.exceedRendererCapabilitiesIfNecessary) && ((z5 = this.isWithinMaxConstraints) || parameters2.exceedVideoConstraintsIfNecessary)) {
                                        i13 = (!BaseRenderer.isFormatSupported(i3, false) || !this.isWithinMinConstraints || !z5 || format.bitrate == -1 || parameters2.forceHighestSupportedBitrate || parameters2.forceLowestBitrate || (i14 & i3) == 0) ? 1 : 2;
                                    }
                                }
                                this.selectionEligibility = i13;
                            }
                            i12 = 0;
                            this.codecPreferenceScore = i12;
                            format = this.format;
                            if ((format.roleFlags & 16384) == 0) {
                            }
                            this.selectionEligibility = i13;
                        }
                    }
                    z3 = false;
                    this.isWithinMinConstraints = z3;
                    this.isWithinRendererCapabilities = BaseRenderer.isFormatSupported(i3, false);
                    Format format42 = this.format;
                    float f32 = format42.frameRate;
                    this.hasReasonableFrameRate = f32 == -1.0f && f32 >= 10.0f;
                    this.bitrate = format42.bitrate;
                    this.pixelCount = format42.getPixelCount();
                    this.preferredRoleFlagsScore = DefaultTrackSelector.access$4200(this.format.roleFlags, parameters.preferredVideoRoleFlags);
                    int i152 = this.format.roleFlags;
                    this.hasMainOrNoRoleFlag = (i152 == 0 && (i152 & 1) == 0) ? false : true;
                    i5 = 0;
                    while (true) {
                        regularImmutableList = parameters.preferredVideoMimeTypes;
                        if (i5 < regularImmutableList.size()) {
                        }
                        i5++;
                    }
                    this.preferredMimeTypeMatchIndex = i5;
                    this.usesPrimaryDecoder = BaseRenderer.getDecoderSupport(i3) != 128;
                    this.usesHardwareAcceleration = BaseRenderer.getHardwareAccelerationSupport(i3) != 64;
                    str = this.format.sampleMimeType;
                    if (str != null) {
                    }
                    i12 = 0;
                    this.codecPreferenceScore = i12;
                    format = this.format;
                    if ((format.roleFlags & 16384) == 0) {
                    }
                    this.selectionEligibility = i13;
                }
            }
            z2 = false;
            this.isWithinMaxConstraints = z2;
            if (z) {
                f = format2.frameRate;
                if (f != -1.0f) {
                }
                z3 = true;
                this.isWithinMinConstraints = z3;
                this.isWithinRendererCapabilities = BaseRenderer.isFormatSupported(i3, false);
                Format format422 = this.format;
                float f322 = format422.frameRate;
                this.hasReasonableFrameRate = f322 == -1.0f && f322 >= 10.0f;
                this.bitrate = format422.bitrate;
                this.pixelCount = format422.getPixelCount();
                this.preferredRoleFlagsScore = DefaultTrackSelector.access$4200(this.format.roleFlags, parameters.preferredVideoRoleFlags);
                int i1522 = this.format.roleFlags;
                this.hasMainOrNoRoleFlag = (i1522 == 0 && (i1522 & 1) == 0) ? false : true;
                i5 = 0;
                while (true) {
                    regularImmutableList = parameters.preferredVideoMimeTypes;
                    if (i5 < regularImmutableList.size()) {
                    }
                    i5++;
                }
                this.preferredMimeTypeMatchIndex = i5;
                this.usesPrimaryDecoder = BaseRenderer.getDecoderSupport(i3) != 128;
                this.usesHardwareAcceleration = BaseRenderer.getHardwareAccelerationSupport(i3) != 64;
                str = this.format.sampleMimeType;
                if (str != null) {
                }
                i12 = 0;
                this.codecPreferenceScore = i12;
                format = this.format;
                if ((format.roleFlags & 16384) == 0) {
                }
                this.selectionEligibility = i13;
            }
            z3 = false;
            this.isWithinMinConstraints = z3;
            this.isWithinRendererCapabilities = BaseRenderer.isFormatSupported(i3, false);
            Format format4222 = this.format;
            float f3222 = format4222.frameRate;
            this.hasReasonableFrameRate = f3222 == -1.0f && f3222 >= 10.0f;
            this.bitrate = format4222.bitrate;
            this.pixelCount = format4222.getPixelCount();
            this.preferredRoleFlagsScore = DefaultTrackSelector.access$4200(this.format.roleFlags, parameters.preferredVideoRoleFlags);
            int i15222 = this.format.roleFlags;
            this.hasMainOrNoRoleFlag = (i15222 == 0 && (i15222 & 1) == 0) ? false : true;
            i5 = 0;
            while (true) {
                regularImmutableList = parameters.preferredVideoMimeTypes;
                if (i5 < regularImmutableList.size()) {
                }
                i5++;
            }
            this.preferredMimeTypeMatchIndex = i5;
            this.usesPrimaryDecoder = BaseRenderer.getDecoderSupport(i3) != 128;
            this.usesHardwareAcceleration = BaseRenderer.getHardwareAccelerationSupport(i3) != 64;
            str = this.format.sampleMimeType;
            if (str != null) {
            }
            i12 = 0;
            this.codecPreferenceScore = i12;
            format = this.format;
            if ((format.roleFlags & 16384) == 0) {
            }
            this.selectionEligibility = i13;
        }

        @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo
        public final int getSelectionEligibility() {
            return this.selectionEligibility;
        }

        @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo
        public final boolean isCompatibleForAdaptationWith(TrackInfo trackInfo) {
            VideoTrackInfo videoTrackInfo = (VideoTrackInfo) trackInfo;
            if (this.allowMixedMimeTypes || Objects.equals(this.format.sampleMimeType, videoTrackInfo.format.sampleMimeType)) {
                this.parameters.getClass();
                if (this.usesPrimaryDecoder == videoTrackInfo.usesPrimaryDecoder && this.usesHardwareAcceleration == videoTrackInfo.usesHardwareAcceleration) {
                    return true;
                }
            }
            return false;
        }
    }

    public DefaultTrackSelector(Context context) {
        Spatializer spatializer;
        DiskLruCache.Editor editor;
        Path.Companion companion = new Path.Companion(1);
        String str = Parameters.FIELD_EXCEED_VIDEO_CONSTRAINTS_IF_NECESSARY;
        Parameters parameters = new Parameters(new Parameters.Builder(context));
        this.lock = new Object();
        this.context = context.getApplicationContext();
        this.trackSelectionFactory = companion;
        this.parameters = parameters;
        this.audioAttributes = AudioAttributes.DEFAULT;
        boolean isTv = Util.isTv(context);
        this.deviceIsTV = isTv;
        if (!isTv && Util.SDK_INT >= 32) {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager == null) {
                editor = null;
            } else {
                spatializer = audioManager.getSpatializer();
                editor = new DiskLruCache.Editor(spatializer);
            }
            this.spatializer = editor;
        }
        boolean z = this.parameters.constrainAudioChannelCountToDeviceCapabilities;
    }

    public static int access$4200(int i, int i2) {
        if (i == 0 || i != i2) {
            return Integer.bitCount(i & i2);
        }
        return Integer.MAX_VALUE;
    }

    public static void collectTrackSelectionOverrides(TrackGroupArray trackGroupArray, Parameters parameters, HashMap hashMap) {
        for (int i = 0; i < trackGroupArray.length; i++) {
            TrackSelectionOverride trackSelectionOverride = (TrackSelectionOverride) parameters.overrides.get(trackGroupArray.get(i));
            if (trackSelectionOverride != null) {
                TrackGroup trackGroup = trackSelectionOverride.mediaTrackGroup;
                TrackSelectionOverride trackSelectionOverride2 = (TrackSelectionOverride) hashMap.get(Integer.valueOf(trackGroup.type));
                if (trackSelectionOverride2 == null || (trackSelectionOverride2.trackIndices.isEmpty() && !trackSelectionOverride.trackIndices.isEmpty())) {
                    hashMap.put(Integer.valueOf(trackGroup.type), trackSelectionOverride);
                }
            }
        }
    }

    public static int getFormatLanguageScore(Format format, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(format.language)) {
            return 4;
        }
        String normalizeUndeterminedLanguageToNull = normalizeUndeterminedLanguageToNull(str);
        String normalizeUndeterminedLanguageToNull2 = normalizeUndeterminedLanguageToNull(format.language);
        if (normalizeUndeterminedLanguageToNull2 == null || normalizeUndeterminedLanguageToNull == null) {
            return (z && normalizeUndeterminedLanguageToNull2 == null) ? 1 : 0;
        }
        if (normalizeUndeterminedLanguageToNull2.startsWith(normalizeUndeterminedLanguageToNull) || normalizeUndeterminedLanguageToNull.startsWith(normalizeUndeterminedLanguageToNull2)) {
            return 3;
        }
        int i = Util.SDK_INT;
        return normalizeUndeterminedLanguageToNull2.split("-", 2)[0].equals(normalizeUndeterminedLanguageToNull.split("-", 2)[0]) ? 2 : 0;
    }

    public static String normalizeUndeterminedLanguageToNull(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    public static boolean rendererSupportsOffload(Parameters parameters, int i, Format format) {
        if ((i & 3584) == 0) {
            return false;
        }
        TrackSelectionParameters.AudioOffloadPreferences audioOffloadPreferences = parameters.audioOffloadPreferences;
        if (audioOffloadPreferences.isSpeedChangeSupportRequired && (i & 2048) == 0) {
            return false;
        }
        if (audioOffloadPreferences.isGaplessSupportRequired) {
            return !(format.encoderDelay != 0 || format.encoderPadding != 0) || ((i & 1024) != 0);
        }
        return true;
    }

    public static Pair selectTracksForType(int i, ReorderingSeiMessageQueue reorderingSeiMessageQueue, int[][][] iArr, TrackInfo.Factory factory, Comparator comparator) {
        RandomAccess randomAccess;
        boolean z;
        ReorderingSeiMessageQueue reorderingSeiMessageQueue2 = reorderingSeiMessageQueue;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < reorderingSeiMessageQueue2.reorderingQueueSize) {
            if (i == ((int[]) reorderingSeiMessageQueue2.seiConsumer)[i2]) {
                TrackGroupArray trackGroupArray = ((TrackGroupArray[]) reorderingSeiMessageQueue2.unusedParsableByteArrays)[i2];
                for (int i3 = 0; i3 < trackGroupArray.length; i3++) {
                    TrackGroup trackGroup = trackGroupArray.get(i3);
                    RegularImmutableList create = factory.create(i2, trackGroup, iArr[i2][i3]);
                    int i4 = trackGroup.length;
                    boolean[] zArr = new boolean[i4];
                    for (int i5 = 0; i5 < i4; i5++) {
                        TrackInfo trackInfo = (TrackInfo) create.get(i5);
                        int selectionEligibility = trackInfo.getSelectionEligibility();
                        if (!zArr[i5] && selectionEligibility != 0) {
                            if (selectionEligibility == 1) {
                                randomAccess = ImmutableList.of((Object) trackInfo);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(trackInfo);
                                for (int i6 = i5 + 1; i6 < i4; i6++) {
                                    TrackInfo trackInfo2 = (TrackInfo) create.get(i6);
                                    if (trackInfo2.getSelectionEligibility() == 2 && trackInfo.isCompatibleForAdaptationWith(trackInfo2)) {
                                        arrayList2.add(trackInfo2);
                                        z = true;
                                        zArr[i6] = true;
                                    } else {
                                        z = true;
                                    }
                                }
                                randomAccess = arrayList2;
                            }
                            arrayList.add(randomAccess);
                        }
                    }
                }
            }
            i2++;
            reorderingSeiMessageQueue2 = reorderingSeiMessageQueue;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i7 = 0; i7 < list.size(); i7++) {
            iArr2[i7] = ((TrackInfo) list.get(i7)).trackIndex;
        }
        TrackInfo trackInfo3 = (TrackInfo) list.get(0);
        return Pair.create(new ExoTrackSelection.Definition(trackInfo3.trackGroup, iArr2), Integer.valueOf(trackInfo3.rendererIndex));
    }

    public final Parameters getParameters() {
        Parameters parameters;
        synchronized (this.lock) {
            parameters = this.parameters;
        }
        return parameters;
    }

    public final void maybeInvalidateForAudioChannelCountConstraints() {
        boolean z;
        ExoPlayerImplInternal exoPlayerImplInternal;
        DiskLruCache.Editor editor;
        synchronized (this.lock) {
            try {
                z = this.parameters.constrainAudioChannelCountToDeviceCapabilities && !this.deviceIsTV && Util.SDK_INT >= 32 && (editor = this.spatializer) != null && editor.closed;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z || (exoPlayerImplInternal = this.listener) == null) {
            return;
        }
        exoPlayerImplInternal.handler.sendEmptyMessage(10);
    }

    @Override // androidx.media3.exoplayer.trackselection.MappingTrackSelector
    public final void setAudioAttributes(AudioAttributes audioAttributes) {
        boolean equals;
        synchronized (this.lock) {
            equals = this.audioAttributes.equals(audioAttributes);
            this.audioAttributes = audioAttributes;
        }
        if (equals) {
            return;
        }
        maybeInvalidateForAudioChannelCountConstraints();
    }

    public final void setParametersInternal(Parameters parameters) {
        boolean equals;
        parameters.getClass();
        synchronized (this.lock) {
            equals = this.parameters.equals(parameters);
            this.parameters = parameters;
        }
        if (equals) {
            return;
        }
        if (parameters.constrainAudioChannelCountToDeviceCapabilities && this.context == null) {
            Log.w("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        ExoPlayerImplInternal exoPlayerImplInternal = this.listener;
        if (exoPlayerImplInternal != null) {
            exoPlayerImplInternal.handler.sendEmptyMessage(10);
        }
    }

    public final class Parameters extends TrackSelectionParameters {
        public static final String FIELD_ALLOW_AUDIO_MIXED_CHANNEL_COUNT_ADAPTIVENESS;
        public static final String FIELD_ALLOW_AUDIO_MIXED_DECODER_SUPPORT_ADAPTIVENESS;
        public static final String FIELD_ALLOW_AUDIO_MIXED_MIME_TYPE_ADAPTIVENESS;
        public static final String FIELD_ALLOW_AUDIO_MIXED_SAMPLE_RATE_ADAPTIVENESS;
        public static final String FIELD_ALLOW_AUDIO_NON_SEAMLESS_ADAPTIVENESS;
        public static final String FIELD_ALLOW_INVALIDATE_SELECTIONS_ON_RENDERER_CAPABILITIES_CHANGE;
        public static final String FIELD_ALLOW_MULTIPLE_ADAPTIVE_SELECTIONS;
        public static final String FIELD_ALLOW_VIDEO_MIXED_DECODER_SUPPORT_ADAPTIVENESS;
        public static final String FIELD_ALLOW_VIDEO_MIXED_MIME_TYPE_ADAPTIVENESS;
        public static final String FIELD_ALLOW_VIDEO_NON_SEAMLESS_ADAPTIVENESS;
        public static final String FIELD_CONSTRAIN_AUDIO_CHANNEL_COUNT_TO_DEVICE_CAPABILITIES;
        public static final String FIELD_EXCEED_AUDIO_CONSTRAINTS_IF_NECESSARY;
        public static final String FIELD_EXCEED_RENDERER_CAPABILITIES_IF_NECESSARY;
        public static final String FIELD_EXCEED_VIDEO_CONSTRAINTS_IF_NECESSARY;
        public static final String FIELD_RENDERER_DISABLED_INDICES;
        public static final String FIELD_SELECTION_OVERRIDES;
        public static final String FIELD_SELECTION_OVERRIDES_RENDERER_INDICES;
        public static final String FIELD_SELECTION_OVERRIDES_TRACK_GROUP_ARRAYS;
        public static final String FIELD_TUNNELING_ENABLED;
        public final boolean allowAudioNonSeamlessAdaptiveness;
        public final boolean allowMultipleAdaptiveSelections;
        public final boolean allowVideoNonSeamlessAdaptiveness;
        public final boolean constrainAudioChannelCountToDeviceCapabilities;
        public final boolean exceedAudioConstraintsIfNecessary;
        public final boolean exceedRendererCapabilitiesIfNecessary;
        public final boolean exceedVideoConstraintsIfNecessary;
        public final SparseBooleanArray rendererDisabledFlags;
        public final SparseArray selectionOverrides;

        static {
            new Parameters(new Builder());
            int i = Util.SDK_INT;
            FIELD_EXCEED_VIDEO_CONSTRAINTS_IF_NECESSARY = Integer.toString(1000, 36);
            FIELD_ALLOW_VIDEO_MIXED_MIME_TYPE_ADAPTIVENESS = Integer.toString(1001, 36);
            FIELD_ALLOW_VIDEO_NON_SEAMLESS_ADAPTIVENESS = Integer.toString(1002, 36);
            FIELD_EXCEED_AUDIO_CONSTRAINTS_IF_NECESSARY = Integer.toString(1003, 36);
            FIELD_ALLOW_AUDIO_MIXED_MIME_TYPE_ADAPTIVENESS = Integer.toString(1004, 36);
            FIELD_ALLOW_AUDIO_MIXED_SAMPLE_RATE_ADAPTIVENESS = Integer.toString(1005, 36);
            FIELD_ALLOW_AUDIO_MIXED_CHANNEL_COUNT_ADAPTIVENESS = Integer.toString(1006, 36);
            FIELD_EXCEED_RENDERER_CAPABILITIES_IF_NECESSARY = Integer.toString(1007, 36);
            FIELD_TUNNELING_ENABLED = Integer.toString(1008, 36);
            FIELD_ALLOW_MULTIPLE_ADAPTIVE_SELECTIONS = Integer.toString(1009, 36);
            FIELD_SELECTION_OVERRIDES_RENDERER_INDICES = Integer.toString(1010, 36);
            FIELD_SELECTION_OVERRIDES_TRACK_GROUP_ARRAYS = Integer.toString(1011, 36);
            FIELD_SELECTION_OVERRIDES = Integer.toString(1012, 36);
            FIELD_RENDERER_DISABLED_INDICES = Integer.toString(1013, 36);
            FIELD_ALLOW_VIDEO_MIXED_DECODER_SUPPORT_ADAPTIVENESS = Integer.toString(1014, 36);
            FIELD_ALLOW_AUDIO_MIXED_DECODER_SUPPORT_ADAPTIVENESS = Integer.toString(1015, 36);
            FIELD_CONSTRAIN_AUDIO_CHANNEL_COUNT_TO_DEVICE_CAPABILITIES = Integer.toString(1016, 36);
            FIELD_ALLOW_INVALIDATE_SELECTIONS_ON_RENDERER_CAPABILITIES_CHANGE = Integer.toString(1017, 36);
            FIELD_ALLOW_AUDIO_NON_SEAMLESS_ADAPTIVENESS = Integer.toString(1018, 36);
        }

        public Parameters(Builder builder) {
            super(builder);
            this.exceedVideoConstraintsIfNecessary = builder.exceedVideoConstraintsIfNecessary;
            this.allowVideoNonSeamlessAdaptiveness = builder.allowVideoNonSeamlessAdaptiveness;
            this.exceedAudioConstraintsIfNecessary = builder.exceedAudioConstraintsIfNecessary;
            this.allowAudioNonSeamlessAdaptiveness = builder.allowAudioNonSeamlessAdaptiveness;
            this.constrainAudioChannelCountToDeviceCapabilities = builder.constrainAudioChannelCountToDeviceCapabilities;
            this.exceedRendererCapabilitiesIfNecessary = builder.exceedRendererCapabilitiesIfNecessary;
            this.allowMultipleAdaptiveSelections = builder.allowMultipleAdaptiveSelections;
            this.selectionOverrides = builder.selectionOverrides;
            this.rendererDisabledFlags = builder.rendererDisabledFlags;
        }

        @Override // androidx.media3.common.TrackSelectionParameters
        public final TrackSelectionParameters.Builder buildUpon() {
            return new Builder(this);
        }

        @Override // androidx.media3.common.TrackSelectionParameters
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || Parameters.class != obj.getClass()) {
                return false;
            }
            Parameters parameters = (Parameters) obj;
            if (super.equals(parameters) && this.exceedVideoConstraintsIfNecessary == parameters.exceedVideoConstraintsIfNecessary && this.allowVideoNonSeamlessAdaptiveness == parameters.allowVideoNonSeamlessAdaptiveness && this.exceedAudioConstraintsIfNecessary == parameters.exceedAudioConstraintsIfNecessary && this.allowAudioNonSeamlessAdaptiveness == parameters.allowAudioNonSeamlessAdaptiveness && this.constrainAudioChannelCountToDeviceCapabilities == parameters.constrainAudioChannelCountToDeviceCapabilities && this.exceedRendererCapabilitiesIfNecessary == parameters.exceedRendererCapabilitiesIfNecessary && this.allowMultipleAdaptiveSelections == parameters.allowMultipleAdaptiveSelections) {
                SparseBooleanArray sparseBooleanArray = this.rendererDisabledFlags;
                int size = sparseBooleanArray.size();
                SparseBooleanArray sparseBooleanArray2 = parameters.rendererDisabledFlags;
                if (sparseBooleanArray2.size() == size) {
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            SparseArray sparseArray = this.selectionOverrides;
                            int size2 = sparseArray.size();
                            SparseArray sparseArray2 = parameters.selectionOverrides;
                            if (sparseArray2.size() == size2) {
                                for (int i2 = 0; i2 < size2; i2++) {
                                    int indexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i2));
                                    if (indexOfKey >= 0) {
                                        Map map = (Map) sparseArray.valueAt(i2);
                                        Map map2 = (Map) sparseArray2.valueAt(indexOfKey);
                                        if (map2.size() == map.size()) {
                                            for (Map.Entry entry : map.entrySet()) {
                                                TrackGroupArray trackGroupArray = (TrackGroupArray) entry.getKey();
                                                if (map2.containsKey(trackGroupArray)) {
                                                    Object value = entry.getValue();
                                                    Object obj2 = map2.get(trackGroupArray);
                                                    int i3 = Util.SDK_INT;
                                                    if (!Objects.equals(value, obj2)) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                return true;
                            }
                        } else {
                            if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i)) < 0) {
                                break;
                            }
                            i++;
                        }
                    }
                }
            }
            return false;
        }

        @Override // androidx.media3.common.TrackSelectionParameters
        public final int hashCode() {
            return (((((((((((((((super.hashCode() + 31) * 31) + (this.exceedVideoConstraintsIfNecessary ? 1 : 0)) * 961) + (this.allowVideoNonSeamlessAdaptiveness ? 1 : 0)) * 961) + (this.exceedAudioConstraintsIfNecessary ? 1 : 0)) * 28629151) + (this.allowAudioNonSeamlessAdaptiveness ? 1 : 0)) * 31) + (this.constrainAudioChannelCountToDeviceCapabilities ? 1 : 0)) * 31) + (this.exceedRendererCapabilitiesIfNecessary ? 1 : 0)) * 961) + (this.allowMultipleAdaptiveSelections ? 1 : 0)) * 31;
        }

        @Override // androidx.media3.common.TrackSelectionParameters
        public final Bundle toBundle() {
            Bundle bundle = super.toBundle();
            bundle.putBoolean(FIELD_EXCEED_VIDEO_CONSTRAINTS_IF_NECESSARY, this.exceedVideoConstraintsIfNecessary);
            bundle.putBoolean(FIELD_ALLOW_VIDEO_MIXED_MIME_TYPE_ADAPTIVENESS, false);
            bundle.putBoolean(FIELD_ALLOW_VIDEO_NON_SEAMLESS_ADAPTIVENESS, this.allowVideoNonSeamlessAdaptiveness);
            bundle.putBoolean(FIELD_ALLOW_VIDEO_MIXED_DECODER_SUPPORT_ADAPTIVENESS, false);
            bundle.putBoolean(FIELD_EXCEED_AUDIO_CONSTRAINTS_IF_NECESSARY, this.exceedAudioConstraintsIfNecessary);
            bundle.putBoolean(FIELD_ALLOW_AUDIO_MIXED_MIME_TYPE_ADAPTIVENESS, false);
            bundle.putBoolean(FIELD_ALLOW_AUDIO_MIXED_SAMPLE_RATE_ADAPTIVENESS, false);
            bundle.putBoolean(FIELD_ALLOW_AUDIO_MIXED_CHANNEL_COUNT_ADAPTIVENESS, false);
            bundle.putBoolean(FIELD_ALLOW_AUDIO_MIXED_DECODER_SUPPORT_ADAPTIVENESS, false);
            bundle.putBoolean(FIELD_ALLOW_AUDIO_NON_SEAMLESS_ADAPTIVENESS, this.allowAudioNonSeamlessAdaptiveness);
            bundle.putBoolean(FIELD_CONSTRAIN_AUDIO_CHANNEL_COUNT_TO_DEVICE_CAPABILITIES, this.constrainAudioChannelCountToDeviceCapabilities);
            bundle.putBoolean(FIELD_EXCEED_RENDERER_CAPABILITIES_IF_NECESSARY, this.exceedRendererCapabilitiesIfNecessary);
            bundle.putBoolean(FIELD_TUNNELING_ENABLED, false);
            bundle.putBoolean(FIELD_ALLOW_MULTIPLE_ADAPTIVE_SELECTIONS, this.allowMultipleAdaptiveSelections);
            bundle.putBoolean(FIELD_ALLOW_INVALIDATE_SELECTIONS_ON_RENDERER_CAPABILITIES_CHANGE, false);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray = new SparseArray();
            int i = 0;
            while (true) {
                SparseArray sparseArray2 = this.selectionOverrides;
                if (i >= sparseArray2.size()) {
                    SparseBooleanArray sparseBooleanArray = this.rendererDisabledFlags;
                    int[] iArr = new int[sparseBooleanArray.size()];
                    for (int i2 = 0; i2 < sparseBooleanArray.size(); i2++) {
                        iArr[i2] = sparseBooleanArray.keyAt(i2);
                    }
                    bundle.putIntArray(FIELD_RENDERER_DISABLED_INDICES, iArr);
                    return bundle;
                }
                int keyAt = sparseArray2.keyAt(i);
                for (Map.Entry entry : ((Map) sparseArray2.valueAt(i)).entrySet()) {
                    if (entry.getValue() != null) {
                        throw new ClassCastException();
                    }
                    arrayList2.add((TrackGroupArray) entry.getKey());
                    arrayList.add(Integer.valueOf(keyAt));
                }
                bundle.putIntArray(FIELD_SELECTION_OVERRIDES_RENDERER_INDICES, DurationKt.toArray(arrayList));
                bundle.putParcelableArrayList(FIELD_SELECTION_OVERRIDES_TRACK_GROUP_ARRAYS, Log.toBundleArrayList(arrayList2, new DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0(1)));
                SparseArray<? extends Parcelable> sparseArray3 = new SparseArray<>(sparseArray.size());
                if (sparseArray.size() > 0) {
                    sparseArray.keyAt(0);
                    ErrorCode$EnumUnboxingLocalUtility.m(sparseArray.valueAt(0));
                    throw null;
                }
                bundle.putSparseParcelableArray(FIELD_SELECTION_OVERRIDES, sparseArray3);
                i++;
            }
        }

        public final class Builder extends TrackSelectionParameters.Builder {
            public boolean allowAudioNonSeamlessAdaptiveness;
            public boolean allowMultipleAdaptiveSelections;
            public boolean allowVideoNonSeamlessAdaptiveness;
            public boolean constrainAudioChannelCountToDeviceCapabilities;
            public boolean exceedAudioConstraintsIfNecessary;
            public boolean exceedRendererCapabilitiesIfNecessary;
            public boolean exceedVideoConstraintsIfNecessary;
            public final SparseBooleanArray rendererDisabledFlags;
            public final SparseArray selectionOverrides;

            public Builder(Context context) {
                CaptioningManager captioningManager;
                Point point;
                String[] split;
                int i = Util.SDK_INT;
                if ((i >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled()) {
                    this.preferredTextRoleFlags = 1088;
                    Locale locale = captioningManager.getLocale();
                    if (locale != null) {
                        this.preferredTextLanguages = ImmutableList.of((Object) locale.toLanguageTag());
                    }
                }
                DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
                Display display = displayManager != null ? displayManager.getDisplay(0) : null;
                if (display == null) {
                    WindowManager windowManager = (WindowManager) context.getSystemService("window");
                    windowManager.getClass();
                    display = windowManager.getDefaultDisplay();
                }
                if (display.getDisplayId() == 0 && Util.isTv(context)) {
                    String systemProperty = i < 28 ? Util.getSystemProperty("sys.display-size") : Util.getSystemProperty("vendor.display-size");
                    if (!TextUtils.isEmpty(systemProperty)) {
                        try {
                            split = systemProperty.trim().split("x", -1);
                        } catch (NumberFormatException unused) {
                        }
                        if (split.length == 2) {
                            int parseInt = Integer.parseInt(split[0]);
                            int parseInt2 = Integer.parseInt(split[1]);
                            if (parseInt > 0 && parseInt2 > 0) {
                                point = new Point(parseInt, parseInt2);
                                setViewportSize(point.x, point.y);
                                this.selectionOverrides = new SparseArray();
                                this.rendererDisabledFlags = new SparseBooleanArray();
                                init();
                            }
                        }
                        Log.e("Util", "Invalid display size: " + systemProperty);
                    }
                    if ("Sony".equals(Util.MANUFACTURER) && Util.MODEL.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                        point = new Point(3840, 2160);
                        setViewportSize(point.x, point.y);
                        this.selectionOverrides = new SparseArray();
                        this.rendererDisabledFlags = new SparseBooleanArray();
                        init();
                    }
                }
                point = new Point();
                if (i >= 23) {
                    Display.Mode mode = display.getMode();
                    point.x = mode.getPhysicalWidth();
                    point.y = mode.getPhysicalHeight();
                } else {
                    display.getRealSize(point);
                }
                setViewportSize(point.x, point.y);
                this.selectionOverrides = new SparseArray();
                this.rendererDisabledFlags = new SparseBooleanArray();
                init();
            }

            @Override // androidx.media3.common.TrackSelectionParameters.Builder
            public final void addOverride(TrackSelectionOverride trackSelectionOverride) {
                this.overrides.put(trackSelectionOverride.mediaTrackGroup, trackSelectionOverride);
            }

            @Override // androidx.media3.common.TrackSelectionParameters.Builder
            public final TrackSelectionParameters build() {
                return new Parameters(this);
            }

            @Override // androidx.media3.common.TrackSelectionParameters.Builder
            public final TrackSelectionParameters.Builder clearOverrides() {
                super.clearOverrides();
                return this;
            }

            public final void init() {
                this.exceedVideoConstraintsIfNecessary = true;
                this.allowVideoNonSeamlessAdaptiveness = true;
                this.exceedAudioConstraintsIfNecessary = true;
                this.allowAudioNonSeamlessAdaptiveness = true;
                this.constrainAudioChannelCountToDeviceCapabilities = true;
                this.exceedRendererCapabilitiesIfNecessary = true;
                this.allowMultipleAdaptiveSelections = true;
            }

            @Override // androidx.media3.common.TrackSelectionParameters.Builder
            public final TrackSelectionParameters.Builder setViewportSize(int i, int i2) {
                super.setViewportSize(i, i2);
                return this;
            }

            public Builder(Parameters parameters) {
                init(parameters);
                this.exceedVideoConstraintsIfNecessary = parameters.exceedVideoConstraintsIfNecessary;
                this.allowVideoNonSeamlessAdaptiveness = parameters.allowVideoNonSeamlessAdaptiveness;
                this.exceedAudioConstraintsIfNecessary = parameters.exceedAudioConstraintsIfNecessary;
                this.allowAudioNonSeamlessAdaptiveness = parameters.allowAudioNonSeamlessAdaptiveness;
                this.constrainAudioChannelCountToDeviceCapabilities = parameters.constrainAudioChannelCountToDeviceCapabilities;
                this.exceedRendererCapabilitiesIfNecessary = parameters.exceedRendererCapabilitiesIfNecessary;
                this.allowMultipleAdaptiveSelections = parameters.allowMultipleAdaptiveSelections;
                SparseArray sparseArray = new SparseArray();
                int i = 0;
                while (true) {
                    SparseArray sparseArray2 = parameters.selectionOverrides;
                    if (i < sparseArray2.size()) {
                        sparseArray.put(sparseArray2.keyAt(i), new HashMap((Map) sparseArray2.valueAt(i)));
                        i++;
                    } else {
                        this.selectionOverrides = sparseArray;
                        this.rendererDisabledFlags = parameters.rendererDisabledFlags.clone();
                        return;
                    }
                }
            }

            public Builder() {
                this.selectionOverrides = new SparseArray();
                this.rendererDisabledFlags = new SparseBooleanArray();
                init();
            }
        }
    }
}
