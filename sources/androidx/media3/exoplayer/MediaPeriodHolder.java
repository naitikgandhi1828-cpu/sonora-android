package androidx.media3.exoplayer;

import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import androidx.collection.internal.Lock;
import androidx.compose.runtime.ComposerKt$$ExternalSyntheticLambda1;
import androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda0;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.TrackSelectionOverride;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.container.ReorderingSeiMessageQueue;
import androidx.media3.exoplayer.MediaSourceList;
import androidx.media3.exoplayer.source.ClippingMediaPeriod;
import androidx.media3.exoplayer.source.MaskingMediaPeriod;
import androidx.media3.exoplayer.source.MediaSource$MediaPeriodId;
import androidx.media3.exoplayer.source.SampleStream;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.trackselection.AdaptiveTrackSelection$AdaptationCheckpoint;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector$SpatializerWrapperV32$1;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.trackselection.FixedTrackSelection;
import androidx.media3.exoplayer.trackselection.MappingTrackSelector;
import androidx.media3.exoplayer.trackselection.TrackSelectorResult;
import androidx.media3.exoplayer.upstream.DefaultAllocator;
import androidx.media3.session.MediaNotificationManager$$ExternalSyntheticLambda0;
import androidx.media3.session.MediaSessionStub$$ExternalSyntheticLambda1;
import coil.disk.DiskLruCache;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimaps$CustomListMultimap;
import com.google.common.collect.NaturalOrdering;
import com.google.common.collect.Ordering;
import com.google.common.collect.RegularImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import kotlin.time.DurationKt;
import okio.Path;

/* loaded from: classes.dex */
public final class MediaPeriodHolder {
    public boolean allRenderersInCorrectState;
    public boolean hasEnabledTracks;
    public MediaPeriodInfo info;
    public final boolean[] mayRetainStreamFlags;
    public final Object mediaPeriod;
    public final MediaSourceList mediaSourceList;
    public MediaPeriodHolder next;
    public boolean prepareCalled;
    public boolean prepared;
    public final BaseRenderer[] rendererCapabilities;
    public long rendererPositionOffsetUs;
    public final SampleStream[] sampleStreams;
    public TrackGroupArray trackGroups;
    public final MappingTrackSelector trackSelector;
    public TrackSelectorResult trackSelectorResult;
    public final Object uid;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v8, types: [androidx.media3.exoplayer.source.ClippingMediaPeriod] */
    public MediaPeriodHolder(BaseRenderer[] baseRendererArr, long j, MappingTrackSelector mappingTrackSelector, DefaultAllocator defaultAllocator, MediaSourceList mediaSourceList, MediaPeriodInfo mediaPeriodInfo, TrackSelectorResult trackSelectorResult) {
        this.rendererCapabilities = baseRendererArr;
        this.rendererPositionOffsetUs = j;
        this.trackSelector = mappingTrackSelector;
        this.mediaSourceList = mediaSourceList;
        MediaSource$MediaPeriodId mediaSource$MediaPeriodId = mediaPeriodInfo.id;
        this.uid = mediaSource$MediaPeriodId.periodUid;
        this.info = mediaPeriodInfo;
        this.trackGroups = TrackGroupArray.EMPTY;
        this.trackSelectorResult = trackSelectorResult;
        this.sampleStreams = new SampleStream[baseRendererArr.length];
        this.mayRetainStreamFlags = new boolean[baseRendererArr.length];
        mediaSourceList.getClass();
        int i = PlaylistTimeline.$r8$clinit;
        Pair pair = (Pair) mediaSource$MediaPeriodId.periodUid;
        Object obj = pair.first;
        MediaSource$MediaPeriodId copyWithPeriodUid = mediaSource$MediaPeriodId.copyWithPeriodUid(pair.second);
        MediaSourceList.MediaSourceHolder mediaSourceHolder = (MediaSourceList.MediaSourceHolder) mediaSourceList.mediaSourceByUid.get(obj);
        mediaSourceHolder.getClass();
        mediaSourceList.enabledMediaSourceHolders.add(mediaSourceHolder);
        MediaSourceList.MediaSourceAndListener mediaSourceAndListener = (MediaSourceList.MediaSourceAndListener) mediaSourceList.childSources.get(mediaSourceHolder);
        if (mediaSourceAndListener != null) {
            mediaSourceAndListener.mediaSource.enable(mediaSourceAndListener.caller);
        }
        mediaSourceHolder.activeMediaPeriodIds.add(copyWithPeriodUid);
        MaskingMediaPeriod createPeriod = mediaSourceHolder.mediaSource.createPeriod(copyWithPeriodUid, defaultAllocator, mediaPeriodInfo.startPositionUs);
        mediaSourceList.mediaSourceByMediaPeriod.put(createPeriod, mediaSourceHolder);
        mediaSourceList.disableUnusedMediaSources();
        long j2 = mediaPeriodInfo.endPositionUs;
        this.mediaPeriod = j2 != -9223372036854775807L ? new ClippingMediaPeriod(createPeriod, true, 0L, j2) : createPeriod;
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [androidx.media3.exoplayer.source.MediaPeriod, java.lang.Object] */
    public final long applyTrackSelection(TrackSelectorResult trackSelectorResult, long j, boolean z, boolean[] zArr) {
        BaseRenderer[] baseRendererArr;
        SampleStream[] sampleStreamArr;
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= trackSelectorResult.length) {
                break;
            }
            if (z || !trackSelectorResult.isEquivalent(this.trackSelectorResult, i)) {
                z2 = false;
            }
            this.mayRetainStreamFlags[i] = z2;
            i++;
        }
        int i2 = 0;
        while (true) {
            baseRendererArr = this.rendererCapabilities;
            int length = baseRendererArr.length;
            sampleStreamArr = this.sampleStreams;
            if (i2 >= length) {
                break;
            }
            if (baseRendererArr[i2].trackType == -2) {
                sampleStreamArr[i2] = null;
            }
            i2++;
        }
        disableTrackSelectionsInResult();
        this.trackSelectorResult = trackSelectorResult;
        enableTrackSelectionsInResult();
        long selectTracks = this.mediaPeriod.selectTracks(trackSelectorResult.selections, this.mayRetainStreamFlags, this.sampleStreams, zArr, j);
        for (int i3 = 0; i3 < baseRendererArr.length; i3++) {
            if (baseRendererArr[i3].trackType == -2 && this.trackSelectorResult.isRendererEnabled(i3)) {
                sampleStreamArr[i3] = new Lock(29, false);
            }
        }
        this.hasEnabledTracks = false;
        for (int i4 = 0; i4 < sampleStreamArr.length; i4++) {
            if (sampleStreamArr[i4] != null) {
                Log.checkState(trackSelectorResult.isRendererEnabled(i4));
                if (baseRendererArr[i4].trackType != -2) {
                    this.hasEnabledTracks = true;
                }
            } else {
                Log.checkState(trackSelectorResult.selections[i4] == null);
            }
        }
        return selectTracks;
    }

    public final void disableTrackSelectionsInResult() {
        if (this.next != null) {
            return;
        }
        int i = 0;
        while (true) {
            TrackSelectorResult trackSelectorResult = this.trackSelectorResult;
            if (i >= trackSelectorResult.length) {
                return;
            }
            boolean isRendererEnabled = trackSelectorResult.isRendererEnabled(i);
            ExoTrackSelection exoTrackSelection = this.trackSelectorResult.selections[i];
            if (isRendererEnabled && exoTrackSelection != null) {
                exoTrackSelection.disable();
            }
            i++;
        }
    }

    public final void enableTrackSelectionsInResult() {
        if (this.next != null) {
            return;
        }
        int i = 0;
        while (true) {
            TrackSelectorResult trackSelectorResult = this.trackSelectorResult;
            if (i >= trackSelectorResult.length) {
                return;
            }
            boolean isRendererEnabled = trackSelectorResult.isRendererEnabled(i);
            ExoTrackSelection exoTrackSelection = this.trackSelectorResult.selections[i];
            if (isRendererEnabled && exoTrackSelection != null) {
                exoTrackSelection.enable();
            }
            i++;
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.media3.exoplayer.source.SequenceableLoader, java.lang.Object] */
    public final long getBufferedPositionUs() {
        if (!this.prepared) {
            return this.info.startPositionUs;
        }
        long bufferedPositionUs = this.hasEnabledTracks ? this.mediaPeriod.getBufferedPositionUs() : Long.MIN_VALUE;
        return bufferedPositionUs == Long.MIN_VALUE ? this.info.durationUs : bufferedPositionUs;
    }

    public final long getStartPositionRendererTime() {
        return this.info.startPositionUs + this.rendererPositionOffsetUs;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.media3.exoplayer.source.MediaPeriod, java.lang.Object] */
    public final void handlePrepared(float f, Timeline timeline, boolean z) {
        this.prepared = true;
        this.trackGroups = this.mediaPeriod.getTrackGroups();
        TrackSelectorResult selectTracks = selectTracks(f, timeline, z);
        MediaPeriodInfo mediaPeriodInfo = this.info;
        long j = mediaPeriodInfo.durationUs;
        long j2 = mediaPeriodInfo.startPositionUs;
        if (j != -9223372036854775807L && j2 >= j) {
            j2 = Math.max(0L, j - 1);
        }
        long applyTrackSelection = applyTrackSelection(selectTracks, j2, false, new boolean[this.rendererCapabilities.length]);
        long j3 = this.rendererPositionOffsetUs;
        MediaPeriodInfo mediaPeriodInfo2 = this.info;
        this.rendererPositionOffsetUs = (mediaPeriodInfo2.startPositionUs - applyTrackSelection) + j3;
        this.info = mediaPeriodInfo2.copyWithStartPositionUs(applyTrackSelection);
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.media3.exoplayer.source.SequenceableLoader, java.lang.Object] */
    public final boolean isFullyBuffered() {
        return this.prepared && (!this.hasEnabledTracks || this.mediaPeriod.getBufferedPositionUs() == Long.MIN_VALUE);
    }

    public final boolean isFullyPreloaded() {
        return this.prepared && (isFullyBuffered() || getBufferedPositionUs() - this.info.startPositionUs >= -9223372036854775807L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.media3.exoplayer.source.MediaPeriod, java.lang.Object] */
    public final void release() {
        disableTrackSelectionsInResult();
        ?? r0 = this.mediaPeriod;
        try {
            boolean z = r0 instanceof ClippingMediaPeriod;
            MediaSourceList mediaSourceList = this.mediaSourceList;
            if (z) {
                mediaSourceList.releasePeriod(((ClippingMediaPeriod) r0).mediaPeriod);
            } else {
                mediaSourceList.releasePeriod(r0);
            }
        } catch (RuntimeException e) {
            Log.e("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x02bf, code lost:
    
        if (com.google.common.collect.ComparisonChain.ACTIVE.compareFalseFirst(r13.isWithinRendererCapabilities, r7.isWithinRendererCapabilities).compareFalseFirst(r13.isDefault, r7.isDefault).result() > 0) goto L128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TrackSelectorResult selectTracks(float f, Timeline timeline, boolean z) {
        final DefaultTrackSelector.Parameters parameters;
        TrackGroupArray[] trackGroupArrayArr;
        int[] iArr;
        int i;
        final boolean z2;
        String str;
        TrackGroupArray[] trackGroupArrayArr2;
        boolean z3;
        int i2;
        boolean z4;
        int i3;
        RegularImmutableList regularImmutableList;
        int i4;
        FixedTrackSelection fixedTrackSelection;
        int i5;
        ReorderingSeiMessageQueue reorderingSeiMessageQueue;
        int i6;
        long j;
        int i7;
        int i8;
        ExoTrackSelection.Definition definition;
        TrackGroupArray[] trackGroupArrayArr3;
        TrackSelectionParameters.AudioOffloadPreferences audioOffloadPreferences;
        int[] iArr2;
        int i9;
        ExoTrackSelection.Definition definition2;
        TrackGroup trackGroup;
        TrackGroup trackGroup2;
        DiskLruCache.Editor editor;
        int[] iArr3;
        int i10 = 5;
        int i11 = 1;
        MappingTrackSelector mappingTrackSelector = this.trackSelector;
        BaseRenderer[] baseRendererArr = this.rendererCapabilities;
        TrackGroupArray trackGroupArray = this.trackGroups;
        mappingTrackSelector.getClass();
        int[] iArr4 = new int[baseRendererArr.length + 1];
        int length = baseRendererArr.length + 1;
        TrackGroup[][] trackGroupArr = new TrackGroup[length][];
        int[][][] iArr5 = new int[baseRendererArr.length + 1][][];
        for (int i12 = 0; i12 < length; i12++) {
            int i13 = trackGroupArray.length;
            trackGroupArr[i12] = new TrackGroup[i13];
            iArr5[i12] = new int[i13][];
        }
        int length2 = baseRendererArr.length;
        int[] iArr6 = new int[length2];
        for (int i14 = 0; i14 < length2; i14++) {
            iArr6[i14] = baseRendererArr[i14].supportsMixedMimeTypeAdaptation();
        }
        int i15 = 0;
        while (i15 < trackGroupArray.length) {
            TrackGroup trackGroup3 = trackGroupArray.get(i15);
            int i16 = trackGroup3.type == i10 ? i11 : 0;
            int length3 = baseRendererArr.length;
            int i17 = i11;
            int i18 = 0;
            int i19 = 0;
            while (i19 < baseRendererArr.length) {
                BaseRenderer baseRenderer = baseRendererArr[i19];
                TrackGroupArray trackGroupArray2 = trackGroupArray;
                int[] iArr7 = iArr6;
                int i20 = 0;
                for (int i21 = 0; i21 < trackGroup3.length; i21++) {
                    i20 = Math.max(i20, baseRenderer.supportsFormat(trackGroup3.formats[i21]) & 7);
                }
                int i22 = iArr4[i19] == 0 ? 1 : 0;
                if (i20 > i18 || (i20 == i18 && i16 != 0 && i17 == 0 && i22 != 0)) {
                    i17 = i22;
                    length3 = i19;
                    i18 = i20;
                }
                i19++;
                trackGroupArray = trackGroupArray2;
                iArr6 = iArr7;
            }
            TrackGroupArray trackGroupArray3 = trackGroupArray;
            int[] iArr8 = iArr6;
            if (length3 == baseRendererArr.length) {
                iArr3 = new int[trackGroup3.length];
                i11 = 1;
            } else {
                BaseRenderer baseRenderer2 = baseRendererArr[length3];
                int[] iArr9 = new int[trackGroup3.length];
                for (int i23 = 0; i23 < trackGroup3.length; i23++) {
                    iArr9[i23] = baseRenderer2.supportsFormat(trackGroup3.formats[i23]);
                }
                i11 = 1;
                iArr3 = iArr9;
            }
            int i24 = iArr4[length3];
            trackGroupArr[length3][i24] = trackGroup3;
            iArr5[length3][i24] = iArr3;
            iArr4[length3] = i24 + i11;
            i15 += i11;
            trackGroupArray = trackGroupArray3;
            iArr6 = iArr8;
            i10 = 5;
        }
        final int[] iArr10 = iArr6;
        TrackGroupArray[] trackGroupArrayArr4 = new TrackGroupArray[baseRendererArr.length];
        String[] strArr = new String[baseRendererArr.length];
        int[] iArr11 = new int[baseRendererArr.length];
        for (int i25 = 0; i25 < baseRendererArr.length; i25++) {
            int i26 = iArr4[i25];
            trackGroupArrayArr4[i25] = new TrackGroupArray((TrackGroup[]) Util.nullSafeArrayCopy(i26, trackGroupArr[i25]));
            iArr5[i25] = (int[][]) Util.nullSafeArrayCopy(i26, iArr5[i25]);
            strArr[i25] = baseRendererArr[i25].getName();
            iArr11[i25] = baseRendererArr[i25].trackType;
        }
        ReorderingSeiMessageQueue reorderingSeiMessageQueue2 = new ReorderingSeiMessageQueue(iArr11, trackGroupArrayArr4, iArr10, iArr5, new TrackGroupArray((TrackGroup[]) Util.nullSafeArrayCopy(iArr4[baseRendererArr.length], trackGroupArr[baseRendererArr.length])));
        final DefaultTrackSelector defaultTrackSelector = (DefaultTrackSelector) mappingTrackSelector;
        synchronized (defaultTrackSelector.lock) {
            try {
                parameters = defaultTrackSelector.parameters;
                if (parameters.constrainAudioChannelCountToDeviceCapabilities && Util.SDK_INT >= 32 && (editor = defaultTrackSelector.spatializer) != null) {
                    Looper myLooper = Looper.myLooper();
                    Log.checkStateNotNull(myLooper);
                    if (((DefaultTrackSelector$SpatializerWrapperV32$1) editor.this$0) == null && ((Handler) editor.written) == null) {
                        editor.this$0 = new Spatializer$OnSpatializerStateChangedListener() { // from class: androidx.media3.exoplayer.trackselection.DefaultTrackSelector$SpatializerWrapperV32$1
                            public final void onSpatializerAvailableChanged(Spatializer spatializer, boolean z5) {
                                DefaultTrackSelector defaultTrackSelector2 = DefaultTrackSelector.this;
                                Ordering ordering = DefaultTrackSelector.FORMAT_VALUE_ORDERING;
                                defaultTrackSelector2.maybeInvalidateForAudioChannelCountConstraints();
                            }

                            public final void onSpatializerEnabledChanged(Spatializer spatializer, boolean z5) {
                                DefaultTrackSelector defaultTrackSelector2 = DefaultTrackSelector.this;
                                Ordering ordering = DefaultTrackSelector.FORMAT_VALUE_ORDERING;
                                defaultTrackSelector2.maybeInvalidateForAudioChannelCountConstraints();
                            }
                        };
                        Handler handler = new Handler(myLooper);
                        editor.written = handler;
                        ((Spatializer) editor.entry).addOnSpatializerStateChangedListener(new MediaNotificationManager$$ExternalSyntheticLambda0(handler, 1), (DefaultTrackSelector$SpatializerWrapperV32$1) editor.this$0);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int i27 = reorderingSeiMessageQueue2.reorderingQueueSize;
        ExoTrackSelection.Definition[] definitionArr = new ExoTrackSelection.Definition[i27];
        int i28 = 2;
        Pair selectTracksForType = parameters.audioOffloadPreferences.audioOffloadMode == 2 ? null : DefaultTrackSelector.selectTracksForType(2, reorderingSeiMessageQueue2, iArr5, new MediaSessionStub$$ExternalSyntheticLambda1(parameters, 5, iArr10), new ComposerKt$$ExternalSyntheticLambda1(9));
        boolean z5 = parameters.isPrioritizeImageOverVideoEnabled;
        TrackSelectionParameters.AudioOffloadPreferences audioOffloadPreferences2 = parameters.audioOffloadPreferences;
        int i29 = 4;
        Pair selectTracksForType2 = ((z5 || selectTracksForType == null) && audioOffloadPreferences2.audioOffloadMode != 2) ? DefaultTrackSelector.selectTracksForType(4, reorderingSeiMessageQueue2, iArr5, new Snapshot$Companion$$ExternalSyntheticLambda0(12, parameters), new ComposerKt$$ExternalSyntheticLambda1(7)) : null;
        if (selectTracksForType2 != null) {
            definitionArr[((Integer) selectTracksForType2.second).intValue()] = (ExoTrackSelection.Definition) selectTracksForType2.first;
        } else if (selectTracksForType != null) {
            definitionArr[((Integer) selectTracksForType.second).intValue()] = (ExoTrackSelection.Definition) selectTracksForType.first;
        }
        int i30 = 0;
        while (true) {
            trackGroupArrayArr = (TrackGroupArray[]) reorderingSeiMessageQueue2.unusedParsableByteArrays;
            iArr = (int[]) reorderingSeiMessageQueue2.seiConsumer;
            if (i30 >= reorderingSeiMessageQueue2.reorderingQueueSize) {
                i = 1;
                z2 = false;
                break;
            }
            if (2 == iArr[i30] && trackGroupArrayArr[i30].length > 0) {
                z2 = true;
                i = 1;
                break;
            }
            i30++;
        }
        Pair selectTracksForType3 = DefaultTrackSelector.selectTracksForType(i, reorderingSeiMessageQueue2, iArr5, new DefaultTrackSelector.TrackInfo.Factory() { // from class: androidx.media3.exoplayer.trackselection.DefaultTrackSelector$$ExternalSyntheticLambda3
            @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo.Factory
            public final RegularImmutableList create(int i31, TrackGroup trackGroup4, int[] iArr12) {
                DefaultTrackSelector defaultTrackSelector2 = DefaultTrackSelector.this;
                defaultTrackSelector2.getClass();
                DefaultTrackSelector$$ExternalSyntheticLambda9 defaultTrackSelector$$ExternalSyntheticLambda9 = new DefaultTrackSelector$$ExternalSyntheticLambda9(defaultTrackSelector2);
                int i32 = iArr10[i31];
                ImmutableList.Builder builder = ImmutableList.builder();
                for (int i33 = 0; i33 < trackGroup4.length; i33++) {
                    builder.add(new DefaultTrackSelector.AudioTrackInfo(i31, trackGroup4, i33, parameters, iArr12[i33], z2, defaultTrackSelector$$ExternalSyntheticLambda9, i32));
                }
                return builder.build();
            }
        }, new ComposerKt$$ExternalSyntheticLambda1(8));
        if (selectTracksForType3 != null) {
            definitionArr[((Integer) selectTracksForType3.second).intValue()] = (ExoTrackSelection.Definition) selectTracksForType3.first;
        }
        if (selectTracksForType3 == null) {
            str = null;
        } else {
            ExoTrackSelection.Definition definition3 = (ExoTrackSelection.Definition) selectTracksForType3.first;
            str = definition3.group.formats[definition3.tracks[0]].language;
        }
        int i31 = 3;
        Pair selectTracksForType4 = audioOffloadPreferences2.audioOffloadMode == 2 ? null : DefaultTrackSelector.selectTracksForType(3, reorderingSeiMessageQueue2, iArr5, new MediaSessionStub$$ExternalSyntheticLambda1(parameters, 6, str), new ComposerKt$$ExternalSyntheticLambda1(10));
        if (selectTracksForType4 != null) {
            definitionArr[((Integer) selectTracksForType4.second).intValue()] = (ExoTrackSelection.Definition) selectTracksForType4.first;
        }
        int i32 = 0;
        while (i32 < i27) {
            int i33 = iArr[i32];
            if (i33 != i28) {
                if (i33 == 1) {
                    trackGroupArrayArr3 = trackGroupArrayArr;
                    audioOffloadPreferences = audioOffloadPreferences2;
                    iArr2 = iArr;
                    i9 = 1;
                    i32 += i9;
                    trackGroupArrayArr = trackGroupArrayArr3;
                    audioOffloadPreferences2 = audioOffloadPreferences;
                    iArr = iArr2;
                    i28 = 2;
                    i29 = 4;
                    i31 = 3;
                } else if (i33 != i31 && i33 != i29) {
                    TrackGroupArray trackGroupArray4 = trackGroupArrayArr[i32];
                    int[][] iArr12 = iArr5[i32];
                    if (audioOffloadPreferences2.audioOffloadMode == i28) {
                        trackGroupArrayArr3 = trackGroupArrayArr;
                        audioOffloadPreferences = audioOffloadPreferences2;
                        iArr2 = iArr;
                    } else {
                        int i34 = 0;
                        TrackGroup trackGroup4 = null;
                        DefaultTrackSelector.OtherTrackScore otherTrackScore = null;
                        int i35 = 0;
                        while (i34 < trackGroupArray4.length) {
                            int[] iArr13 = iArr12[i34];
                            TrackGroupArray[] trackGroupArrayArr5 = trackGroupArrayArr;
                            TrackSelectionParameters.AudioOffloadPreferences audioOffloadPreferences3 = audioOffloadPreferences2;
                            int i36 = 0;
                            DefaultTrackSelector.OtherTrackScore otherTrackScore2 = otherTrackScore;
                            TrackGroupArray trackGroupArray5 = trackGroupArray4;
                            DefaultTrackSelector.OtherTrackScore otherTrackScore3 = otherTrackScore2;
                            for (TrackGroup trackGroup5 = trackGroupArray4.get(i34); i36 < trackGroup5.length; trackGroup5 = trackGroup) {
                                int[] iArr14 = iArr;
                                if (BaseRenderer.isFormatSupported(iArr13[i36], parameters.exceedRendererCapabilitiesIfNecessary)) {
                                    trackGroup = trackGroup5;
                                    DefaultTrackSelector.OtherTrackScore otherTrackScore4 = new DefaultTrackSelector.OtherTrackScore(trackGroup5.formats[i36], iArr13[i36]);
                                    if (otherTrackScore3 != null) {
                                        trackGroup2 = trackGroup4;
                                    }
                                    i35 = i36;
                                    otherTrackScore3 = otherTrackScore4;
                                    trackGroup4 = trackGroup;
                                    i36++;
                                    iArr = iArr14;
                                } else {
                                    trackGroup = trackGroup5;
                                    trackGroup2 = trackGroup4;
                                }
                                trackGroup4 = trackGroup2;
                                i36++;
                                iArr = iArr14;
                            }
                            i34++;
                            trackGroupArrayArr = trackGroupArrayArr5;
                            audioOffloadPreferences2 = audioOffloadPreferences3;
                            otherTrackScore = otherTrackScore3;
                            trackGroupArray4 = trackGroupArray5;
                        }
                        trackGroupArrayArr3 = trackGroupArrayArr;
                        audioOffloadPreferences = audioOffloadPreferences2;
                        iArr2 = iArr;
                        if (trackGroup4 != null) {
                            definition2 = new ExoTrackSelection.Definition(trackGroup4, new int[]{i35});
                            definitionArr[i32] = definition2;
                            i9 = 1;
                            i32 += i9;
                            trackGroupArrayArr = trackGroupArrayArr3;
                            audioOffloadPreferences2 = audioOffloadPreferences;
                            iArr = iArr2;
                            i28 = 2;
                            i29 = 4;
                            i31 = 3;
                        }
                    }
                    definition2 = null;
                    definitionArr[i32] = definition2;
                    i9 = 1;
                    i32 += i9;
                    trackGroupArrayArr = trackGroupArrayArr3;
                    audioOffloadPreferences2 = audioOffloadPreferences;
                    iArr = iArr2;
                    i28 = 2;
                    i29 = 4;
                    i31 = 3;
                }
            }
            trackGroupArrayArr3 = trackGroupArrayArr;
            audioOffloadPreferences = audioOffloadPreferences2;
            iArr2 = iArr;
            i9 = 1;
            i32 += i9;
            trackGroupArrayArr = trackGroupArrayArr3;
            audioOffloadPreferences2 = audioOffloadPreferences;
            iArr = iArr2;
            i28 = 2;
            i29 = 4;
            i31 = 3;
        }
        int i37 = reorderingSeiMessageQueue2.reorderingQueueSize;
        HashMap hashMap = new HashMap();
        int i38 = 0;
        while (true) {
            trackGroupArrayArr2 = (TrackGroupArray[]) reorderingSeiMessageQueue2.unusedParsableByteArrays;
            if (i38 >= i37) {
                break;
            }
            DefaultTrackSelector.collectTrackSelectionOverrides(trackGroupArrayArr2[i38], parameters, hashMap);
            i38++;
        }
        DefaultTrackSelector.collectTrackSelectionOverrides((TrackGroupArray) reorderingSeiMessageQueue2.lastQueuedMessage, parameters, hashMap);
        for (int i39 = 0; i39 < i37; i39++) {
            TrackSelectionOverride trackSelectionOverride = (TrackSelectionOverride) hashMap.get(Integer.valueOf(((int[]) reorderingSeiMessageQueue2.seiConsumer)[i39]));
            if (trackSelectionOverride != null) {
                ImmutableList immutableList = trackSelectionOverride.trackIndices;
                if (!immutableList.isEmpty()) {
                    TrackGroupArray trackGroupArray6 = trackGroupArrayArr2[i39];
                    TrackGroup trackGroup6 = trackSelectionOverride.mediaTrackGroup;
                    int indexOf = trackGroupArray6.trackGroups.indexOf(trackGroup6);
                    if (indexOf < 0) {
                        indexOf = -1;
                    }
                    if (indexOf != -1) {
                        definition = new ExoTrackSelection.Definition(trackGroup6, DurationKt.toArray(immutableList));
                        definitionArr[i39] = definition;
                    }
                }
                definition = null;
                definitionArr[i39] = definition;
            }
        }
        int i40 = reorderingSeiMessageQueue2.reorderingQueueSize;
        for (int i41 = 0; i41 < i40; i41++) {
            TrackGroupArray trackGroupArray7 = ((TrackGroupArray[]) reorderingSeiMessageQueue2.unusedParsableByteArrays)[i41];
            Map map = (Map) parameters.selectionOverrides.get(i41);
            if (map != null && map.containsKey(trackGroupArray7)) {
                Map map2 = (Map) parameters.selectionOverrides.get(i41);
                if (map2 != null && map2.get(trackGroupArray7) != null) {
                    throw new ClassCastException();
                }
                definitionArr[i41] = null;
            }
        }
        for (int i42 = 0; i42 < i27; i42++) {
            int i43 = ((int[]) reorderingSeiMessageQueue2.seiConsumer)[i42];
            if (parameters.rendererDisabledFlags.get(i42) || parameters.disabledTrackTypes.contains(Integer.valueOf(i43))) {
                definitionArr[i42] = null;
            }
        }
        Path.Companion companion = defaultTrackSelector.trackSelectionFactory;
        Log.checkStateNotNull(defaultTrackSelector.bandwidthMeter);
        companion.getClass();
        ArrayList arrayList = new ArrayList();
        for (int i44 = 0; i44 < definitionArr.length; i44 += i8) {
            ExoTrackSelection.Definition definition4 = definitionArr[i44];
            if (definition4 != null) {
                i8 = 1;
                if (definition4.tracks.length > 1) {
                    ImmutableList.Builder builder = ImmutableList.builder();
                    builder.add$1((Object) new AdaptiveTrackSelection$AdaptationCheckpoint(0L, 0L));
                    arrayList.add(builder);
                }
            } else {
                i8 = 1;
            }
            arrayList.add(null);
        }
        int length4 = definitionArr.length;
        long[][] jArr = new long[length4][];
        int i45 = 0;
        while (i45 < definitionArr.length) {
            ExoTrackSelection.Definition definition5 = definitionArr[i45];
            if (definition5 == null) {
                jArr[i45] = new long[0];
                i7 = 1;
            } else {
                int[] iArr15 = definition5.tracks;
                jArr[i45] = new long[iArr15.length];
                for (int i46 = 0; i46 < iArr15.length; i46++) {
                    long j2 = definition5.group.formats[iArr15[i46]].bitrate;
                    long[] jArr2 = jArr[i45];
                    if (j2 == -1) {
                        j2 = 0;
                    }
                    jArr2[i46] = j2;
                }
                i7 = 1;
                Arrays.sort(jArr[i45]);
            }
            i45 += i7;
        }
        int[] iArr16 = new int[length4];
        long[] jArr3 = new long[length4];
        for (int i47 = 0; i47 < length4; i47++) {
            long[] jArr4 = jArr[i47];
            jArr3[i47] = jArr4.length == 0 ? 0L : jArr4[0];
        }
        FixedTrackSelection.addCheckpoint(arrayList, jArr3);
        final NaturalOrdering naturalOrdering = NaturalOrdering.INSTANCE;
        naturalOrdering.getClass();
        Multimaps$CustomListMultimap build = new Maps() { // from class: com.google.common.collect.MultimapBuilder$3
            {
                super(7);
            }

            @Override // com.google.common.collect.Maps
            public final Map createMap() {
                return new TreeMap(naturalOrdering);
            }
        }.arrayListValues().build();
        int i48 = 0;
        while (i48 < length4) {
            long[] jArr5 = jArr[i48];
            if (jArr5.length <= 1) {
                reorderingSeiMessageQueue = reorderingSeiMessageQueue2;
                i5 = length4;
                i6 = 1;
                j = -1;
            } else {
                int length5 = jArr5.length;
                double[] dArr = new double[length5];
                i5 = length4;
                int i49 = 0;
                while (true) {
                    long[] jArr6 = jArr[i48];
                    double d = 0.0d;
                    if (i49 >= jArr6.length) {
                        break;
                    }
                    ReorderingSeiMessageQueue reorderingSeiMessageQueue3 = reorderingSeiMessageQueue2;
                    long j3 = jArr6[i49];
                    if (j3 != -1) {
                        d = Math.log(j3);
                    }
                    dArr[i49] = d;
                    i49++;
                    reorderingSeiMessageQueue2 = reorderingSeiMessageQueue3;
                }
                reorderingSeiMessageQueue = reorderingSeiMessageQueue2;
                i6 = 1;
                j = -1;
                int i50 = length5 - 1;
                double d2 = dArr[i50] - dArr[0];
                int i51 = 0;
                while (i51 < i50) {
                    double d3 = dArr[i51];
                    i51 += i6;
                    build.put(Double.valueOf(d2 == 0.0d ? 1.0d : (((d3 + dArr[i51]) * 0.5d) - dArr[0]) / d2), Integer.valueOf(i48));
                    i6 = 1;
                }
            }
            i48 += i6;
            length4 = i5;
            reorderingSeiMessageQueue2 = reorderingSeiMessageQueue;
        }
        ReorderingSeiMessageQueue reorderingSeiMessageQueue4 = reorderingSeiMessageQueue2;
        int i52 = 1;
        Maps.Values values = build.values;
        if (values == null) {
            values = new Maps.Values(i52, build);
            build.values = values;
        }
        ImmutableList copyOf = ImmutableList.copyOf((Collection) values);
        for (int i53 = 0; i53 < copyOf.size(); i53++) {
            int intValue = ((Integer) copyOf.get(i53)).intValue();
            int i54 = iArr16[intValue] + 1;
            iArr16[intValue] = i54;
            jArr3[intValue] = jArr[intValue][i54];
            FixedTrackSelection.addCheckpoint(arrayList, jArr3);
        }
        for (int i55 = 0; i55 < definitionArr.length; i55++) {
            if (arrayList.get(i55) != null) {
                jArr3[i55] = jArr3[i55] * 2;
            }
        }
        FixedTrackSelection.addCheckpoint(arrayList, jArr3);
        ImmutableList.Builder builder2 = ImmutableList.builder();
        for (int i56 = 0; i56 < arrayList.size(); i56++) {
            ImmutableList.Builder builder3 = (ImmutableList.Builder) arrayList.get(i56);
            builder2.add$1((Object) (builder3 == null ? ImmutableList.of() : builder3.build()));
        }
        RegularImmutableList build2 = builder2.build();
        ExoTrackSelection[] exoTrackSelectionArr = new ExoTrackSelection[definitionArr.length];
        for (int i57 = 0; i57 < definitionArr.length; i57++) {
            ExoTrackSelection.Definition definition6 = definitionArr[i57];
            if (definition6 != null) {
                int[] iArr17 = definition6.tracks;
                if (iArr17.length != 0) {
                    int length6 = iArr17.length;
                    TrackGroup trackGroup7 = definition6.group;
                    if (length6 == 1) {
                        fixedTrackSelection = new FixedTrackSelection(trackGroup7, iArr17[0]);
                    } else {
                        ImmutableList immutableList2 = (ImmutableList) build2.get(i57);
                        long j4 = 10000;
                        long j5 = 25000;
                        FixedTrackSelection fixedTrackSelection2 = new FixedTrackSelection(trackGroup7, iArr17);
                        if (j5 < j4) {
                            Log.w("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
                        }
                        ImmutableList.copyOf((Collection) immutableList2);
                        fixedTrackSelection = fixedTrackSelection2;
                    }
                    exoTrackSelectionArr[i57] = fixedTrackSelection;
                }
            }
        }
        RendererConfiguration[] rendererConfigurationArr = new RendererConfiguration[i27];
        int i58 = 0;
        while (i58 < i27) {
            ReorderingSeiMessageQueue reorderingSeiMessageQueue5 = reorderingSeiMessageQueue4;
            rendererConfigurationArr[i58] = (parameters.rendererDisabledFlags.get(i58) || parameters.disabledTrackTypes.contains(Integer.valueOf(((int[]) reorderingSeiMessageQueue5.seiConsumer)[i58])) || (((int[]) reorderingSeiMessageQueue5.seiConsumer)[i58] != -2 && exoTrackSelectionArr[i58] == null)) ? null : RendererConfiguration.DEFAULT;
            i58++;
            reorderingSeiMessageQueue4 = reorderingSeiMessageQueue5;
        }
        ReorderingSeiMessageQueue reorderingSeiMessageQueue6 = reorderingSeiMessageQueue4;
        if (parameters.audioOffloadPreferences.audioOffloadMode != 0) {
            int i59 = 0;
            int i60 = -1;
            int i61 = 0;
            while (true) {
                if (i61 < reorderingSeiMessageQueue6.reorderingQueueSize) {
                    int i62 = ((int[]) reorderingSeiMessageQueue6.seiConsumer)[i61];
                    ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i61];
                    if (i62 != 1 && exoTrackSelection != null) {
                        break;
                    }
                    if (i62 == 1 && exoTrackSelection != null && exoTrackSelection.length() == 1) {
                        int indexOf2 = ((TrackGroupArray[]) reorderingSeiMessageQueue6.unusedParsableByteArrays)[i61].trackGroups.indexOf(exoTrackSelection.getTrackGroup());
                        if (indexOf2 < 0) {
                            indexOf2 = -1;
                        }
                        if (DefaultTrackSelector.rendererSupportsOffload(parameters, iArr5[i61][indexOf2][exoTrackSelection.getIndexInTrackGroup(0)], exoTrackSelection.getSelectedFormat())) {
                            i4 = 1;
                            i59++;
                            i60 = i61;
                        } else {
                            i4 = 1;
                        }
                    } else {
                        i4 = 1;
                    }
                    i61 += i4;
                } else if (i59 == 1) {
                    int i63 = parameters.audioOffloadPreferences.isGaplessSupportRequired ? 1 : 2;
                    RendererConfiguration rendererConfiguration = rendererConfigurationArr[i60];
                    rendererConfigurationArr[i60] = new RendererConfiguration(i63, rendererConfiguration != null && rendererConfiguration.tunneling);
                }
            }
        }
        Pair create = Pair.create(rendererConfigurationArr, exoTrackSelectionArr);
        ExoTrackSelection[] exoTrackSelectionArr2 = (ExoTrackSelection[]) create.second;
        List[] listArr = new List[exoTrackSelectionArr2.length];
        for (int i64 = 0; i64 < exoTrackSelectionArr2.length; i64++) {
            ExoTrackSelection exoTrackSelection2 = exoTrackSelectionArr2[i64];
            if (exoTrackSelection2 != null) {
                regularImmutableList = ImmutableList.of((Object) exoTrackSelection2);
            } else {
                ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
                regularImmutableList = RegularImmutableList.EMPTY;
            }
            listArr[i64] = regularImmutableList;
        }
        ImmutableList.Builder builder4 = new ImmutableList.Builder(4);
        for (int i65 = 0; i65 < reorderingSeiMessageQueue6.reorderingQueueSize; i65++) {
            TrackGroupArray[] trackGroupArrayArr6 = (TrackGroupArray[]) reorderingSeiMessageQueue6.unusedParsableByteArrays;
            TrackGroupArray trackGroupArray8 = trackGroupArrayArr6[i65];
            List list = listArr[i65];
            int i66 = 0;
            while (i66 < trackGroupArray8.length) {
                TrackGroup trackGroup8 = trackGroupArray8.get(i66);
                int i67 = trackGroupArrayArr6[i65].get(i66).length;
                int[] iArr18 = new int[i67];
                int i68 = 0;
                int i69 = 0;
                while (i68 < i67) {
                    if ((((int[][][]) reorderingSeiMessageQueue6.pendingSeiMessages)[i65][i66][i68] & 7) != 4) {
                        i3 = 1;
                    } else {
                        i3 = 1;
                        iArr18[i69] = i68;
                        i69++;
                    }
                    i68 += i3;
                }
                int[] copyOf2 = Arrays.copyOf(iArr18, i69);
                int i70 = 16;
                String str2 = null;
                int i71 = 0;
                boolean z6 = false;
                int i72 = 0;
                while (i71 < copyOf2.length) {
                    List[] listArr2 = listArr;
                    String str3 = trackGroupArrayArr6[i65].get(i66).formats[copyOf2[i71]].sampleMimeType;
                    int i73 = i72 + 1;
                    if (i72 == 0) {
                        str2 = str3;
                    } else {
                        z6 = (!Objects.equals(str2, str3)) | z6;
                    }
                    i70 = Math.min(i70, ((int[][][]) reorderingSeiMessageQueue6.pendingSeiMessages)[i65][i66][i71] & 24);
                    i71++;
                    listArr = listArr2;
                    i72 = i73;
                }
                List[] listArr3 = listArr;
                if (z6) {
                    i70 = Math.min(i70, ((int[]) reorderingSeiMessageQueue6.unusedSampleSeiMessages)[i65]);
                }
                boolean z7 = i70 != 0;
                int i74 = trackGroup8.length;
                int[] iArr19 = new int[i74];
                boolean[] zArr = new boolean[i74];
                int i75 = 0;
                while (i75 < trackGroup8.length) {
                    iArr19[i75] = ((int[][][]) reorderingSeiMessageQueue6.pendingSeiMessages)[i65][i66][i75] & 7;
                    int i76 = 0;
                    while (true) {
                        if (i76 >= list.size()) {
                            i2 = 1;
                            z4 = false;
                            break;
                        }
                        ExoTrackSelection exoTrackSelection3 = (ExoTrackSelection) list.get(i76);
                        if (exoTrackSelection3.getTrackGroup().equals(trackGroup8) && exoTrackSelection3.indexOf(i75) != -1) {
                            i2 = 1;
                            z4 = true;
                            break;
                        }
                        i76++;
                    }
                    zArr[i75] = z4;
                    i75 += i2;
                }
                builder4.add(new Tracks.Group(trackGroup8, z7, iArr19, zArr));
                i66++;
                listArr = listArr3;
            }
        }
        int i77 = 0;
        while (true) {
            TrackGroupArray trackGroupArray9 = (TrackGroupArray) reorderingSeiMessageQueue6.lastQueuedMessage;
            if (i77 >= trackGroupArray9.length) {
                break;
            }
            TrackGroup trackGroup9 = trackGroupArray9.get(i77);
            int[] iArr20 = new int[trackGroup9.length];
            Arrays.fill(iArr20, 0);
            builder4.add(new Tracks.Group(trackGroup9, false, iArr20, new boolean[trackGroup9.length]));
            i77++;
        }
        TrackSelectorResult trackSelectorResult = new TrackSelectorResult((RendererConfiguration[]) create.first, (ExoTrackSelection[]) create.second, new Tracks(builder4.build()), reorderingSeiMessageQueue6);
        for (int i78 = 0; i78 < trackSelectorResult.length; i78++) {
            if (trackSelectorResult.isRendererEnabled(i78)) {
                if (trackSelectorResult.selections[i78] == null && this.rendererCapabilities[i78].trackType != -2) {
                    z3 = false;
                    Log.checkState(z3);
                }
                z3 = true;
                Log.checkState(z3);
            } else {
                Log.checkState(trackSelectorResult.selections[i78] == null);
            }
        }
        for (ExoTrackSelection exoTrackSelection4 : trackSelectorResult.selections) {
            if (exoTrackSelection4 != null) {
                exoTrackSelection4.onPlaybackSpeed(f);
                exoTrackSelection4.onPlayWhenReadyChanged(z);
            }
        }
        return trackSelectorResult;
    }

    public final void updateClipping() {
        Object obj = this.mediaPeriod;
        if (obj instanceof ClippingMediaPeriod) {
            long j = this.info.endPositionUs;
            if (j == -9223372036854775807L) {
                j = Long.MIN_VALUE;
            }
            ClippingMediaPeriod clippingMediaPeriod = (ClippingMediaPeriod) obj;
            clippingMediaPeriod.startUs = 0L;
            clippingMediaPeriod.endUs = j;
        }
    }
}
