package com.sonora.player.library;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.util.LongSparseArray;
import androidx.activity.ComponentActivity;
import androidx.activity.ComponentActivity$$ExternalSyntheticLambda5;
import androidx.activity.OnBackPressedDispatcher;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda0;
import androidx.compose.ui.contentcapture.AndroidContentCaptureManager;
import androidx.compose.ui.draw.DrawResult;
import androidx.emoji2.text.MetadataRepo;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.NetworkTypeObserver;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.ExoPlayerImpl;
import androidx.media3.exoplayer.ExoPlayerImpl$ComponentListener$$ExternalSyntheticLambda5;
import androidx.media3.exoplayer.ExoPlayerImplInternal;
import androidx.media3.exoplayer.PlaybackInfo;
import androidx.media3.exoplayer.PlayerMessage;
import androidx.media3.exoplayer.PlaylistTimeline;
import androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector$$ExternalSyntheticLambda1;
import androidx.media3.exoplayer.audio.AudioRendererEventListener$EventDispatcher;
import androidx.media3.exoplayer.audio.AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0;
import androidx.media3.exoplayer.audio.MediaCodecAudioRenderer;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import androidx.media3.exoplayer.source.MediaSource$MediaPeriodId;
import androidx.media3.exoplayer.source.ProgressiveMediaPeriod;
import androidx.media3.exoplayer.upstream.DefaultBandwidthMeter$$ExternalSyntheticLambda0;
import androidx.media3.extractor.Ac4Util$Ac4Presentation;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.ts.NalUnitTargetBuffer;
import androidx.media3.session.IMediaController;
import androidx.media3.session.MediaController;
import androidx.media3.session.MediaControllerImplBase;
import androidx.media3.session.MediaControllerStub;
import androidx.media3.session.MediaLibraryService$MediaLibrarySession;
import androidx.media3.session.MediaLibrarySessionImpl;
import androidx.media3.session.MediaNotificationManager;
import androidx.media3.session.MediaSession$ControllerInfo;
import androidx.media3.session.MediaSessionLegacyStub;
import androidx.media3.session.MediaSessionStub;
import androidx.media3.session.PlayerWrapper;
import androidx.media3.session.SessionResult;
import androidx.media3.session.legacy.MediaBrowserServiceCompat;
import androidx.media3.session.legacy.MediaSessionCompat$MediaSessionImplApi29;
import androidx.media3.session.legacy.MediaSessionManager;
import androidx.profileinstaller.ProfileInstallerInitializer;
import androidx.profileinstaller.ProfileInstallerInitializer$$ExternalSyntheticLambda1;
import coil.ImageLoader$Builder;
import coil.util.Bitmaps;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.util.concurrent.AbstractFuture;
import com.google.common.util.concurrent.ImmediateFuture;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.audio.PlayerController$observeAppLifecycle$1;
import com.sonora.player.core.JsonStore;
import com.sonora.player.drive.DriveIndexSnapshot;
import com.sonora.player.drive.DriveJournalRecord;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.serialization.json.JsonImpl;

/* loaded from: classes.dex */
public final /* synthetic */ class MediaLibrary$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ Object f$2;

    public /* synthetic */ MediaLibrary$$ExternalSyntheticLambda5(AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher, Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
        this.$r8$classId = 6;
        this.f$1 = audioRendererEventListener$EventDispatcher;
        this.f$2 = format;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v30, types: [androidx.media3.common.Player$Listener, androidx.media3.session.MediaSessionImpl$PlayerListener] */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        SessionResult sessionResult;
        int i = 25;
        int i2 = 0;
        boolean z2 = true;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                File file = (File) this.f$1;
                File file2 = (File) this.f$2;
                try {
                    file.delete();
                } catch (Throwable th) {
                    ResultKt.createFailure(th);
                }
                try {
                    file2.delete();
                    return;
                } catch (Throwable th2) {
                    ResultKt.createFailure(th2);
                    return;
                }
            case 1:
                ComponentActivity componentActivity = (ComponentActivity) this.f$1;
                OnBackPressedDispatcher onBackPressedDispatcher = (OnBackPressedDispatcher) this.f$2;
                int i3 = ComponentActivity.$r8$clinit;
                componentActivity.lifecycleRegistry.addObserver(new ComponentActivity$$ExternalSyntheticLambda5(onBackPressedDispatcher, i2, componentActivity));
                return;
            case 2:
                AndroidContentCaptureManager.ViewTranslationHelperMethods.doTranslation((AndroidContentCaptureManager) this.f$1, (LongSparseArray) this.f$2);
                return;
            case 3:
                ((DefaultBandwidthMeter$$ExternalSyntheticLambda0) this.f$2).onNetworkTypeChanged(((NetworkTypeObserver) this.f$1).getNetworkType());
                return;
            case 4:
                ExoPlayerImpl exoPlayerImpl = (ExoPlayerImpl) this.f$1;
                NalUnitTargetBuffer nalUnitTargetBuffer = (NalUnitTargetBuffer) this.f$2;
                int i4 = exoPlayerImpl.pendingOperationAcks - nalUnitTargetBuffer.targetType;
                exoPlayerImpl.pendingOperationAcks = i4;
                if (nalUnitTargetBuffer.isCompleted) {
                    exoPlayerImpl.pendingDiscontinuityReason = nalUnitTargetBuffer.nalLength;
                    exoPlayerImpl.pendingDiscontinuity = true;
                }
                if (i4 == 0) {
                    Timeline timeline = ((PlaybackInfo) nalUnitTargetBuffer.nalData).timeline;
                    if (!exoPlayerImpl.playbackInfo.timeline.isEmpty() && timeline.isEmpty()) {
                        exoPlayerImpl.maskingWindowIndex = -1;
                        exoPlayerImpl.maskingWindowPositionMs = 0L;
                    }
                    if (!timeline.isEmpty()) {
                        List asList = Arrays.asList(((PlaylistTimeline) timeline).timelines);
                        Log.checkState(asList.size() == exoPlayerImpl.mediaSourceHolderSnapshots.size());
                        for (int i5 = 0; i5 < asList.size(); i5++) {
                            ((ExoPlayerImpl.MediaSourceHolderSnapshot) exoPlayerImpl.mediaSourceHolderSnapshots.get(i5)).timeline = (Timeline) asList.get(i5);
                        }
                    }
                    long j = -9223372036854775807L;
                    if (exoPlayerImpl.pendingDiscontinuity) {
                        if (((PlaybackInfo) nalUnitTargetBuffer.nalData).periodId.equals(exoPlayerImpl.playbackInfo.periodId) && ((PlaybackInfo) nalUnitTargetBuffer.nalData).discontinuityStartPositionUs == exoPlayerImpl.playbackInfo.positionUs) {
                            z2 = false;
                        }
                        if (z2) {
                            if (timeline.isEmpty() || ((PlaybackInfo) nalUnitTargetBuffer.nalData).periodId.isAd()) {
                                j = ((PlaybackInfo) nalUnitTargetBuffer.nalData).discontinuityStartPositionUs;
                            } else {
                                PlaybackInfo playbackInfo = (PlaybackInfo) nalUnitTargetBuffer.nalData;
                                MediaSource$MediaPeriodId mediaSource$MediaPeriodId = playbackInfo.periodId;
                                long j2 = playbackInfo.discontinuityStartPositionUs;
                                Object obj = mediaSource$MediaPeriodId.periodUid;
                                Timeline.Period period = exoPlayerImpl.period;
                                timeline.getPeriodByUid(obj, period);
                                j = j2 + period.positionInWindowUs;
                            }
                        }
                        z = z2;
                    } else {
                        z = false;
                    }
                    long j3 = j;
                    exoPlayerImpl.pendingDiscontinuity = false;
                    exoPlayerImpl.updatePlaybackInfo((PlaybackInfo) nalUnitTargetBuffer.nalData, 1, z, exoPlayerImpl.pendingDiscontinuityReason, j3, -1, false);
                    return;
                }
                return;
            case OffsetKt.Right /* 5 */:
                PlayerMessage playerMessage = (PlayerMessage) this.f$2;
                ((ExoPlayerImplInternal) this.f$1).getClass();
                try {
                    synchronized (playerMessage) {
                    }
                    try {
                        playerMessage.target.handleMessage(playerMessage.type, playerMessage.payload);
                        return;
                    } finally {
                        playerMessage.markAsProcessed(true);
                    }
                } catch (ExoPlaybackException e) {
                    Log.e("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    throw new RuntimeException(e);
                }
            case OffsetKt.End /* 6 */:
                AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher = (AudioRendererEventListener$EventDispatcher) this.f$1;
                audioRendererEventListener$EventDispatcher.getClass();
                int i6 = Util.SDK_INT;
                ExoPlayerImpl.ComponentListener componentListener = audioRendererEventListener$EventDispatcher.listener;
                Format format = (Format) this.f$2;
                ExoPlayerImpl exoPlayerImpl2 = ExoPlayerImpl.this;
                exoPlayerImpl2.audioFormat = format;
                DefaultAnalyticsCollector defaultAnalyticsCollector = exoPlayerImpl2.analyticsCollector;
                defaultAnalyticsCollector.sendEvent(defaultAnalyticsCollector.generateReadingMediaPeriodEventTime(), 1009, new DefaultAnalyticsCollector$$ExternalSyntheticLambda1(i));
                return;
            case 7:
                AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher2 = (AudioRendererEventListener$EventDispatcher) this.f$1;
                DecoderCounters decoderCounters = (DecoderCounters) this.f$2;
                audioRendererEventListener$EventDispatcher2.getClass();
                synchronized (decoderCounters) {
                }
                ExoPlayerImpl.ComponentListener componentListener2 = audioRendererEventListener$EventDispatcher2.listener;
                int i7 = Util.SDK_INT;
                ExoPlayerImpl exoPlayerImpl3 = ExoPlayerImpl.this;
                DefaultAnalyticsCollector defaultAnalyticsCollector2 = exoPlayerImpl3.analyticsCollector;
                defaultAnalyticsCollector2.sendEvent(defaultAnalyticsCollector2.generateEventTime((MediaSource$MediaPeriodId) defaultAnalyticsCollector2.mediaPeriodQueueTracker.tags), 1013, new DefaultAnalyticsCollector$$ExternalSyntheticLambda1(17));
                exoPlayerImpl3.audioFormat = null;
                return;
            case 8:
                Ac4Util$Ac4Presentation ac4Util$Ac4Presentation = (Ac4Util$Ac4Presentation) this.f$2;
                AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher3 = ((MediaCodecAudioRenderer) ((DrawResult) this.f$1).block).eventDispatcher;
                Handler handler = audioRendererEventListener$EventDispatcher3.handler;
                if (handler != null) {
                    handler.post(new AudioRendererEventListener$EventDispatcher$$ExternalSyntheticLambda0(audioRendererEventListener$EventDispatcher3, ac4Util$Ac4Presentation, 2));
                    return;
                }
                return;
            case OffsetKt.Start /* 9 */:
                DefaultDrmSessionManager.PreacquiredSessionReference preacquiredSessionReference = (DefaultDrmSessionManager.PreacquiredSessionReference) this.f$1;
                DefaultDrmSessionManager defaultDrmSessionManager = preacquiredSessionReference.this$0;
                if (defaultDrmSessionManager.prepareCallsCount == 0 || preacquiredSessionReference.isReleased) {
                    return;
                }
                Looper looper = defaultDrmSessionManager.playbackLooper;
                looper.getClass();
                preacquiredSessionReference.session = defaultDrmSessionManager.acquireSession(looper, preacquiredSessionReference.eventDispatcher, (Format) this.f$2, false);
                defaultDrmSessionManager.preacquiredSessionReferences.add(preacquiredSessionReference);
                return;
            case OffsetKt.Left /* 10 */:
                ((Consumer) this.f$1).accept(this.f$2);
                return;
            case 11:
                ((ProgressiveMediaPeriod) this.f$1).setSeekMap((SeekMap) this.f$2);
                return;
            case 12:
                AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher4 = (AudioRendererEventListener$EventDispatcher) this.f$1;
                audioRendererEventListener$EventDispatcher4.getClass();
                int i8 = Util.SDK_INT;
                ExoPlayerImpl exoPlayerImpl4 = ExoPlayerImpl.this;
                VideoSize videoSize = (VideoSize) this.f$2;
                exoPlayerImpl4.videoSize = videoSize;
                exoPlayerImpl4.listeners.sendEvent(25, new ExoPlayerImpl$ComponentListener$$ExternalSyntheticLambda5(videoSize));
                return;
            case 13:
                AudioRendererEventListener$EventDispatcher audioRendererEventListener$EventDispatcher5 = (AudioRendererEventListener$EventDispatcher) this.f$1;
                DecoderCounters decoderCounters2 = (DecoderCounters) this.f$2;
                audioRendererEventListener$EventDispatcher5.getClass();
                synchronized (decoderCounters2) {
                }
                ExoPlayerImpl.ComponentListener componentListener3 = audioRendererEventListener$EventDispatcher5.listener;
                int i9 = Util.SDK_INT;
                DefaultAnalyticsCollector defaultAnalyticsCollector3 = ExoPlayerImpl.this.analyticsCollector;
                AnalyticsListener$EventTime generateEventTime = defaultAnalyticsCollector3.generateEventTime((MediaSource$MediaPeriodId) defaultAnalyticsCollector3.mediaPeriodQueueTracker.tags);
                defaultAnalyticsCollector3.sendEvent(generateEventTime, 1020, new Snapshot$Companion$$ExternalSyntheticLambda0(generateEventTime, decoderCounters2));
                return;
            case 14:
                MediaControllerImplBase mediaControllerImplBase = (MediaControllerImplBase) this.f$1;
                if (mediaControllerImplBase.released) {
                    return;
                }
                ((MediaControllerStub.ControllerTask) this.f$2).run(mediaControllerImplBase);
                return;
            case OffsetKt.Horizontal /* 15 */:
                ImmediateFuture immediateFuture = (ImmediateFuture) this.f$1;
                MediaBrowserServiceCompat.AnonymousClass2 anonymousClass2 = (MediaBrowserServiceCompat.AnonymousClass2) this.f$2;
                try {
                    SessionResult sessionResult2 = (SessionResult) immediateFuture.value;
                    Log.checkNotNull(sessionResult2, "SessionResult must not be null");
                    anonymousClass2.sendResult(sessionResult2.extras);
                    return;
                } catch (InterruptedException | CancellationException | ExecutionException e2) {
                    Log.w("MLSLegacyStub", "Custom action failed", e2);
                    anonymousClass2.sendError();
                    return;
                }
            case 16:
                SettableFuture settableFuture = (SettableFuture) this.f$1;
                ArrayList arrayList = (ArrayList) this.f$2;
                if (settableFuture.value instanceof AbstractFuture.Cancellation) {
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        if (arrayList.get(i10) != null) {
                            ((ListenableFuture) arrayList.get(i10)).cancel(false);
                        }
                    }
                    return;
                }
                return;
            case 17:
                ((MediaLibrarySessionImpl) this.f$1).getClass();
                ((Runnable) this.f$2).run();
                return;
            case 18:
                final MediaLibrarySessionImpl mediaLibrarySessionImpl = (MediaLibrarySessionImpl) this.f$1;
                MediaSessionLegacyStub mediaSessionLegacyStub = mediaLibrarySessionImpl.sessionLegacyStub;
                final PlayerWrapper playerWrapper = (PlayerWrapper) this.f$2;
                mediaLibrarySessionImpl.playerWrapper = playerWrapper;
                ?? r2 = new Player.Listener(mediaLibrarySessionImpl, playerWrapper) { // from class: androidx.media3.session.MediaSessionImpl$PlayerListener
                    public final WeakReference player;
                    public final WeakReference session;

                    {
                        this.session = new WeakReference(mediaLibrarySessionImpl);
                        this.player = new WeakReference(playerWrapper);
                    }

                    public final MediaLibrarySessionImpl getSession() {
                        return (MediaLibrarySessionImpl) this.session.get();
                    }

                    @Override // androidx.media3.common.Player.Listener
                    public final void onAudioAttributesChanged(AudioAttributes audioAttributes) {
                        MediaLibrarySessionImpl session = getSession();
                        if (session == null) {
                            return;
                        }
                        session.verifyApplicationThread();
                        if (((PlayerWrapper) this.player.get()) == null) {
                            return;
                        }
                        session.playerInfo = session.playerInfo.copyWithAudioAttributes(audioAttributes);
                        session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                        try {
                            session.sessionLegacyStub.controllerLegacyCbForBroadcast.onAudioAttributesChanged(audioAttributes);
                        } catch (RemoteException e3) {
                            Log.e("MediaSessionImpl", "Exception in using media1 API", e3);
                        }
                    }

                    @Override // androidx.media3.common.Player.Listener
                    public final void onAvailableCommandsChanged(Player.Commands commands) {
                        MediaLibrarySessionImpl session = getSession();
                        if (session == null) {
                            return;
                        }
                        session.verifyApplicationThread();
                        if (((PlayerWrapper) this.player.get()) == null) {
                            return;
                        }
                        session.handleAvailablePlayerCommandsChanged(commands);
                    }

                    @Override // androidx.media3.common.Player.Listener
                    public final void onCues(CueGroup cueGroup) {
                        MediaLibrarySessionImpl session = getSession();
                        if (session == null) {
                            return;
                        }
                        session.verifyApplicationThread();
                        if (((PlayerWrapper) this.player.get()) == null) {
                            return;
                        }
                        PlayerInfo playerInfo = session.playerInfo;
                        PlaybackException playbackException = playerInfo.playerError;
                        Timeline timeline2 = playerInfo.timeline;
                        boolean isEmpty = timeline2.isEmpty();
                        SessionPositionInfo sessionPositionInfo = playerInfo.sessionPositionInfo;
                        Log.checkState(isEmpty || sessionPositionInfo.positionInfo.mediaItemIndex < timeline2.getWindowCount());
                        session.playerInfo = new PlayerInfo(playbackException, playerInfo.mediaItemTransitionReason, sessionPositionInfo, playerInfo.oldPositionInfo, playerInfo.newPositionInfo, playerInfo.discontinuityReason, playerInfo.playbackParameters, playerInfo.repeatMode, playerInfo.shuffleModeEnabled, playerInfo.videoSize, timeline2, playerInfo.timelineChangeReason, playerInfo.playlistMetadata, playerInfo.volume, playerInfo.audioAttributes, cueGroup, playerInfo.deviceInfo, playerInfo.deviceVolume, playerInfo.deviceMuted, playerInfo.playWhenReady, playerInfo.playWhenReadyChangeReason, playerInfo.playbackSuppressionReason, playerInfo.playbackState, playerInfo.isPlaying, playerInfo.isLoading, playerInfo.mediaMetadata, playerInfo.seekBackIncrementMs, playerInfo.seekForwardIncrementMs, playerInfo.maxSeekToPreviousPositionMs, playerInfo.currentTracks, playerInfo.trackSelectionParameters);
                        session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                    }

                    @Override // androidx.media3.common.Player.Listener
                    public final void onDeviceInfoChanged(DeviceInfo deviceInfo) {
                        MediaLibrarySessionImpl session = getSession();
                        if (session == null) {
                            return;
                        }
                        session.verifyApplicationThread();
                        if (((PlayerWrapper) this.player.get()) == null) {
                            return;
                        }
                        PlayerInfo playerInfo = session.playerInfo;
                        Timeline timeline2 = playerInfo.timeline;
                        boolean isEmpty = timeline2.isEmpty();
                        SessionPositionInfo sessionPositionInfo = playerInfo.sessionPositionInfo;
                        Log.checkState(isEmpty || sessionPositionInfo.positionInfo.mediaItemIndex < timeline2.getWindowCount());
                        session.playerInfo = new PlayerInfo(playerInfo.playerError, playerInfo.mediaItemTransitionReason, sessionPositionInfo, playerInfo.oldPositionInfo, playerInfo.newPositionInfo, playerInfo.discontinuityReason, playerInfo.playbackParameters, playerInfo.repeatMode, playerInfo.shuffleModeEnabled, playerInfo.videoSize, timeline2, playerInfo.timelineChangeReason, playerInfo.playlistMetadata, playerInfo.volume, playerInfo.audioAttributes, playerInfo.cueGroup, deviceInfo, playerInfo.deviceVolume, playerInfo.deviceMuted, playerInfo.playWhenReady, playerInfo.playWhenReadyChangeReason, playerInfo.playbackSuppressionReason, playerInfo.playbackState, playerInfo.isPlaying, playerInfo.isLoading, playerInfo.mediaMetadata, playerInfo.seekBackIncrementMs, playerInfo.seekForwardIncrementMs, playerInfo.maxSeekToPreviousPositionMs, playerInfo.currentTracks, playerInfo.trackSelectionParameters);
                        session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                        try {
                            session.sessionLegacyStub.controllerLegacyCbForBroadcast.onDeviceInfoChanged();
                        } catch (RemoteException e3) {
                            Log.e("MediaSessionImpl", "Exception in using media1 API", e3);
                        }
                    }

                    @Override // androidx.media3.common.Player.Listener
                    public final void onDeviceVolumeChanged(int i11, boolean z3) {
                        MediaLibrarySessionImpl session = getSession();
                        if (session == null) {
                            return;
                        }
                        session.verifyApplicationThread();
                        if (((PlayerWrapper) this.player.get()) == null) {
                            return;
                        }
                        session.playerInfo = session.playerInfo.copyWithDeviceVolume(i11, z3);
                        session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                        try {
                            PlayerWrapper.AnonymousClass1 anonymousClass1 = ((MediaSessionLegacyStub) session.sessionLegacyStub.controllerLegacyCbForBroadcast.this$0).volumeProviderCompat;
                            if (anonymousClass1 != null) {
                                if (z3) {
                                    i11 = 0;
                                }
                                anonymousClass1.mCurrentVolume = i11;
                                anonymousClass1.getVolumeProvider().setCurrentVolume(i11);
                            }
                        } catch (RemoteException e3) {
                            Log.e("MediaSessionImpl", "Exception in using media1 API", e3);
                        }
                    }

                    @Override // androidx.media3.common.Player.Listener
                    public final void onIsLoadingChanged(boolean z3) {
                        MediaLibrarySessionImpl session = getSession();
                        if (session == null) {
                            return;
                        }
                        session.verifyApplicationThread();
                        if (((PlayerWrapper) this.player.get()) == null) {
                            return;
                        }
                        PlayerInfo playerInfo = session.playerInfo;
                        Timeline timeline2 = playerInfo.timeline;
                        boolean isEmpty = timeline2.isEmpty();
                        SessionPositionInfo sessionPositionInfo = playerInfo.sessionPositionInfo;
                        Log.checkState(isEmpty || sessionPositionInfo.positionInfo.mediaItemIndex < timeline2.getWindowCount());
                        session.playerInfo = new PlayerInfo(playerInfo.playerError, playerInfo.mediaItemTransitionReason, sessionPositionInfo, playerInfo.oldPositionInfo, playerInfo.newPositionInfo, playerInfo.discontinuityReason, playerInfo.playbackParameters, playerInfo.repeatMode, playerInfo.shuffleModeEnabled, playerInfo.videoSize, timeline2, playerInfo.timelineChangeReason, playerInfo.playlistMetadata, playerInfo.volume, playerInfo.audioAttributes, playerInfo.cueGroup, playerInfo.deviceInfo, playerInfo.deviceVolume, playerInfo.deviceMuted, playerInfo.playWhenReady, playerInfo.playWhenReadyChangeReason, playerInfo.playbackSuppressionReason, playerInfo.playbackState, playerInfo.isPlaying, z3, playerInfo.mediaMetadata, playerInfo.seekBackIncrementMs, playerInfo.seekForwardIncrementMs, playerInfo.maxSeekToPreviousPositionMs, playerInfo.currentTracks, playerInfo.trackSelectionParameters);
                        session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                        try {
                            session.sessionLegacyStub.controllerLegacyCbForBroadcast.getClass();
                        } catch (RemoteException e3) {
                            Log.e("MediaSessionImpl", "Exception in using media1 API", e3);
                        }
                        session.schedulePeriodicSessionPositionInfoChanges();
                    }

                    @Override // androidx.media3.common.Player.Listener
                    public final void onIsPlayingChanged(boolean z3) {
                        MediaLibrarySessionImpl session = getSession();
                        if (session == null) {
                            return;
                        }
                        session.verifyApplicationThread();
                        if (((PlayerWrapper) this.player.get()) == null) {
                            return;
                        }
                        PlayerInfo playerInfo = session.playerInfo;
                        Timeline timeline2 = playerInfo.timeline;
                        boolean isEmpty = timeline2.isEmpty();
                        SessionPositionInfo sessionPositionInfo = playerInfo.sessionPositionInfo;
                        Log.checkState(isEmpty || sessionPositionInfo.positionInfo.mediaItemIndex < timeline2.getWindowCount());
                        session.playerInfo = new PlayerInfo(playerInfo.playerError, playerInfo.mediaItemTransitionReason, sessionPositionInfo, playerInfo.oldPositionInfo, playerInfo.newPositionInfo, playerInfo.discontinuityReason, playerInfo.playbackParameters, playerInfo.repeatMode, playerInfo.shuffleModeEnabled, playerInfo.videoSize, timeline2, playerInfo.timelineChangeReason, playerInfo.playlistMetadata, playerInfo.volume, playerInfo.audioAttributes, playerInfo.cueGroup, playerInfo.deviceInfo, playerInfo.deviceVolume, playerInfo.deviceMuted, playerInfo.playWhenReady, playerInfo.playWhenReadyChangeReason, playerInfo.playbackSuppressionReason, playerInfo.playbackState, z3, playerInfo.isLoading, playerInfo.mediaMetadata, playerInfo.seekBackIncrementMs, playerInfo.seekForwardIncrementMs, playerInfo.maxSeekToPreviousPositionMs, playerInfo.currentTracks, playerInfo.trackSelectionParameters);
                        session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                        try {
                            MediaSessionLegacyStub mediaSessionLegacyStub2 = (MediaSessionLegacyStub) session.sessionLegacyStub.controllerLegacyCbForBroadcast.this$0;
                            mediaSessionLegacyStub2.updateLegacySessionPlaybackState(mediaSessionLegacyStub2.sessionImpl.playerWrapper);
                        } catch (RemoteException e3) {
                            Log.e("MediaSessionImpl", "Exception in using media1 API", e3);
                        }
                        session.schedulePeriodicSessionPositionInfoChanges();
                    }

                    @Override // androidx.media3.common.Player.Listener
                    public final void onMaxSeekToPreviousPositionChanged(long j4) {
                        MediaLibrarySessionImpl session = getSession();
                        if (session == null) {
                            return;
                        }
                        session.verifyApplicationThread();
                        if (((PlayerWrapper) this.player.get()) == null) {
                            return;
                        }
                        PlayerInfo playerInfo = session.playerInfo;
                        Timeline timeline2 = playerInfo.timeline;
                        boolean isEmpty = timeline2.isEmpty();
                        SessionPositionInfo sessionPositionInfo = playerInfo.sessionPositionInfo;
                        Log.checkState(isEmpty || sessionPositionInfo.positionInfo.mediaItemIndex < timeline2.getWindowCount());
                        session.playerInfo = new PlayerInfo(playerInfo.playerError, playerInfo.mediaItemTransitionReason, sessionPositionInfo, playerInfo.oldPositionInfo, playerInfo.newPositionInfo, playerInfo.discontinuityReason, playerInfo.playbackParameters, playerInfo.repeatMode, playerInfo.shuffleModeEnabled, playerInfo.videoSize, timeline2, playerInfo.timelineChangeReason, playerInfo.playlistMetadata, playerInfo.volume, playerInfo.audioAttributes, playerInfo.cueGroup, playerInfo.deviceInfo, playerInfo.deviceVolume, playerInfo.deviceMuted, playerInfo.playWhenReady, playerInfo.playWhenReadyChangeReason, playerInfo.playbackSuppressionReason, playerInfo.playbackState, playerInfo.isPlaying, playerInfo.isLoading, playerInfo.mediaMetadata, playerInfo.seekBackIncrementMs, playerInfo.seekForwardIncrementMs, j4, playerInfo.currentTracks, playerInfo.trackSelectionParameters);
                        session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                    }

                    @Override // androidx.media3.common.Player.Listener
                    public final void onMediaItemTransition(int i11, MediaItem mediaItem) {
                        MediaLibrarySessionImpl session = getSession();
                        if (session == null) {
                            return;
                        }
                        session.verifyApplicationThread();
                        if (((PlayerWrapper) this.player.get()) == null) {
                            return;
                        }
                        PlayerInfo playerInfo = session.playerInfo;
                        Timeline timeline2 = playerInfo.timeline;
                        boolean isEmpty = timeline2.isEmpty();
                        SessionPositionInfo sessionPositionInfo = playerInfo.sessionPositionInfo;
                        Log.checkState(isEmpty || sessionPositionInfo.positionInfo.mediaItemIndex < timeline2.getWindowCount());
                        session.playerInfo = new PlayerInfo(playerInfo.playerError, i11, sessionPositionInfo, playerInfo.oldPositionInfo, playerInfo.newPositionInfo, playerInfo.discontinuityReason, playerInfo.playbackParameters, playerInfo.repeatMode, playerInfo.shuffleModeEnabled, playerInfo.videoSize, timeline2, playerInfo.timelineChangeReason, playerInfo.playlistMetadata, playerInfo.volume, playerInfo.audioAttributes, playerInfo.cueGroup, playerInfo.deviceInfo, playerInfo.deviceVolume, playerInfo.deviceMuted, playerInfo.playWhenReady, playerInfo.playWhenReadyChangeReason, playerInfo.playbackSuppressionReason, playerInfo.playbackState, playerInfo.isPlaying, playerInfo.isLoading, playerInfo.mediaMetadata, playerInfo.seekBackIncrementMs, playerInfo.seekForwardIncrementMs, playerInfo.maxSeekToPreviousPositionMs, playerInfo.currentTracks, playerInfo.trackSelectionParameters);
                        session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                        try {
                            session.sessionLegacyStub.controllerLegacyCbForBroadcast.onMediaItemTransition(mediaItem);
                        } catch (RemoteException e3) {
                            Log.e("MediaSessionImpl", "Exception in using media1 API", e3);
                        }
                    }

                    @Override // androidx.media3.common.Player.Listener
                    public final void onMediaMetadataChanged(MediaMetadata mediaMetadata) {
                        MediaLibrarySessionImpl session = getSession();
                        if (session == null) {
                            return;
                        }
                        session.verifyApplicationThread();
                        if (((PlayerWrapper) this.player.get()) == null) {
                            return;
                        }
                        PlayerInfo playerInfo = session.playerInfo;
                        Timeline timeline2 = playerInfo.timeline;
                        boolean isEmpty = timeline2.isEmpty();
                        SessionPositionInfo sessionPositionInfo = playerInfo.sessionPositionInfo;
                        Log.checkState(isEmpty || sessionPositionInfo.positionInfo.mediaItemIndex < timeline2.getWindowCount());
                        session.playerInfo = new PlayerInfo(playerInfo.playerError, playerInfo.mediaItemTransitionReason, sessionPositionInfo, playerInfo.oldPositionInfo, playerInfo.newPositionInfo, playerInfo.discontinuityReason, playerInfo.playbackParameters, playerInfo.repeatMode, playerInfo.shuffleModeEnabled, playerInfo.videoSize, timeline2, playerInfo.timelineChangeReason, playerInfo.playlistMetadata, playerInfo.volume, playerInfo.audioAttributes, playerInfo.cueGroup, playerInfo.deviceInfo, playerInfo.deviceVolume, playerInfo.deviceMuted, playerInfo.playWhenReady, playerInfo.playWhenReadyChangeReason, playerInfo.playbackSuppressionReason, playerInfo.playbackState, playerInfo.isPlaying, playerInfo.isLoading, mediaMetadata, playerInfo.seekBackIncrementMs, playerInfo.seekForwardIncrementMs, playerInfo.maxSeekToPreviousPositionMs, playerInfo.currentTracks, playerInfo.trackSelectionParameters);
                        session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                        try {
                            session.sessionLegacyStub.controllerLegacyCbForBroadcast.updateMetadataIfChanged();
                        } catch (RemoteException e3) {
                            Log.e("MediaSessionImpl", "Exception in using media1 API", e3);
                        }
                    }

                    @Override // androidx.media3.common.Player.Listener
                    public final void onPlayWhenReadyChanged(int i11, boolean z3) {
                        MediaLibrarySessionImpl session = getSession();
                        if (session == null) {
                            return;
                        }
                        session.verifyApplicationThread();
                        if (((PlayerWrapper) this.player.get()) == null) {
                            return;
                        }
                        PlayerInfo playerInfo = session.playerInfo;
                        session.playerInfo = playerInfo.copyWithPlayWhenReady(i11, playerInfo.playbackSuppressionReason, z3);
                        session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                        try {
                            MediaSessionLegacyStub mediaSessionLegacyStub2 = (MediaSessionLegacyStub) session.sessionLegacyStub.controllerLegacyCbForBroadcast.this$0;
                            mediaSessionLegacyStub2.updateLegacySessionPlaybackState(mediaSessionLegacyStub2.sessionImpl.playerWrapper);
                        } catch (RemoteException e3) {
                            Log.e("MediaSessionImpl", "Exception in using media1 API", e3);
                        }
                    }

                    @Override // androidx.media3.common.Player.Listener
                    public final void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
                        MediaLibrarySessionImpl session = getSession();
                        if (session == null) {
                            return;
                        }
                        session.verifyApplicationThread();
                        if (((PlayerWrapper) this.player.get()) == null) {
                            return;
                        }
                        session.playerInfo = session.playerInfo.copyWithPlaybackParameters(playbackParameters);
                        session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                        try {
                            MediaSessionLegacyStub mediaSessionLegacyStub2 = (MediaSessionLegacyStub) session.sessionLegacyStub.controllerLegacyCbForBroadcast.this$0;
                            mediaSessionLegacyStub2.updateLegacySessionPlaybackState(mediaSessionLegacyStub2.sessionImpl.playerWrapper);
                        } catch (RemoteException e3) {
                            Log.e("MediaSessionImpl", "Exception in using media1 API", e3);
                        }
                    }

                    @Override // androidx.media3.common.Player.Listener
                    public final void onPlaybackStateChanged(int i11) {
                        MediaLibrarySessionImpl session = getSession();
                        if (session == null) {
                            return;
                        }
                        session.verifyApplicationThread();
                        PlayerWrapper playerWrapper2 = (PlayerWrapper) this.player.get();
                        if (playerWrapper2 == null) {
                            return;
                        }
                        session.playerInfo = session.playerInfo.copyWithPlaybackState(i11, playerWrapper2.getPlayerError());
                        session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                        try {
                            MediaSessionLegacyStub.ControllerLegacyCbForBroadcast controllerLegacyCbForBroadcast = session.sessionLegacyStub.controllerLegacyCbForBroadcast;
                            playerWrapper2.getPlayerError();
                            MediaSessionLegacyStub mediaSessionLegacyStub2 = (MediaSessionLegacyStub) controllerLegacyCbForBroadcast.this$0;
                            mediaSessionLegacyStub2.updateLegacySessionPlaybackState(mediaSessionLegacyStub2.sessionImpl.playerWrapper);
                        } catch (RemoteException e3) {
                            Log.e("MediaSessionImpl", "Exception in using media1 API", e3);
                        }
                    }

                    @Override // androidx.media3.common.Player.Listener
                    public final void onPlaybackSuppressionReasonChanged(int i11) {
                        MediaLibrarySessionImpl session = getSession();
                        if (session == null) {
                            return;
                        }
                        session.verifyApplicationThread();
                        if (((PlayerWrapper) this.player.get()) == null) {
                            return;
                        }
                        PlayerInfo playerInfo = session.playerInfo;
                        session.playerInfo = playerInfo.copyWithPlayWhenReady(playerInfo.playWhenReadyChangeReason, i11, playerInfo.playWhenReady);
                        session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                        try {
                            MediaSessionLegacyStub mediaSessionLegacyStub2 = (MediaSessionLegacyStub) session.sessionLegacyStub.controllerLegacyCbForBroadcast.this$0;
                            mediaSessionLegacyStub2.updateLegacySessionPlaybackState(mediaSessionLegacyStub2.sessionImpl.playerWrapper);
                        } catch (RemoteException e3) {
                            Log.e("MediaSessionImpl", "Exception in using media1 API", e3);
                        }
                    }

                    @Override // androidx.media3.common.Player.Listener
                    public final void onPlayerError(PlaybackException playbackException) {
                        MediaLibrarySessionImpl session = getSession();
                        if (session == null) {
                            return;
                        }
                        session.verifyApplicationThread();
                        if (((PlayerWrapper) this.player.get()) == null) {
                            return;
                        }
                        PlayerInfo playerInfo = session.playerInfo;
                        Timeline timeline2 = playerInfo.timeline;
                        boolean isEmpty = timeline2.isEmpty();
                        SessionPositionInfo sessionPositionInfo = playerInfo.sessionPositionInfo;
                        Log.checkState(isEmpty || sessionPositionInfo.positionInfo.mediaItemIndex < timeline2.getWindowCount());
                        session.playerInfo = new PlayerInfo(playbackException, playerInfo.mediaItemTransitionReason, sessionPositionInfo, playerInfo.oldPositionInfo, playerInfo.newPositionInfo, playerInfo.discontinuityReason, playerInfo.playbackParameters, playerInfo.repeatMode, playerInfo.shuffleModeEnabled, playerInfo.videoSize, timeline2, playerInfo.timelineChangeReason, playerInfo.playlistMetadata, playerInfo.volume, playerInfo.audioAttributes, playerInfo.cueGroup, playerInfo.deviceInfo, playerInfo.deviceVolume, playerInfo.deviceMuted, playerInfo.playWhenReady, playerInfo.playWhenReadyChangeReason, playerInfo.playbackSuppressionReason, playerInfo.playbackState, playerInfo.isPlaying, playerInfo.isLoading, playerInfo.mediaMetadata, playerInfo.seekBackIncrementMs, playerInfo.seekForwardIncrementMs, playerInfo.maxSeekToPreviousPositionMs, playerInfo.currentTracks, playerInfo.trackSelectionParameters);
                        session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                        try {
                            MediaSessionLegacyStub mediaSessionLegacyStub2 = (MediaSessionLegacyStub) session.sessionLegacyStub.controllerLegacyCbForBroadcast.this$0;
                            mediaSessionLegacyStub2.updateLegacySessionPlaybackState(mediaSessionLegacyStub2.sessionImpl.playerWrapper);
                        } catch (RemoteException e3) {
                            Log.e("MediaSessionImpl", "Exception in using media1 API", e3);
                        }
                    }

                    @Override // androidx.media3.common.Player.Listener
                    public final void onPlaylistMetadataChanged(MediaMetadata mediaMetadata) {
                        MediaLibrarySessionImpl session = getSession();
                        if (session == null) {
                            return;
                        }
                        session.verifyApplicationThread();
                        session.playerInfo = session.playerInfo.copyWithPlaylistMetadata(mediaMetadata);
                        session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                        try {
                            session.sessionLegacyStub.controllerLegacyCbForBroadcast.onPlaylistMetadataChanged(mediaMetadata);
                        } catch (RemoteException e3) {
                            Log.e("MediaSessionImpl", "Exception in using media1 API", e3);
                        }
                    }

                    @Override // androidx.media3.common.Player.Listener
                    public final void onPositionDiscontinuity(int i11, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2) {
                        MediaLibrarySessionImpl session = getSession();
                        if (session == null) {
                            return;
                        }
                        session.verifyApplicationThread();
                        if (((PlayerWrapper) this.player.get()) == null) {
                            return;
                        }
                        session.playerInfo = session.playerInfo.copyWithPositionInfos(i11, positionInfo, positionInfo2);
                        session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                        try {
                            MediaSessionLegacyStub mediaSessionLegacyStub2 = (MediaSessionLegacyStub) session.sessionLegacyStub.controllerLegacyCbForBroadcast.this$0;
                            mediaSessionLegacyStub2.updateLegacySessionPlaybackState(mediaSessionLegacyStub2.sessionImpl.playerWrapper);
                        } catch (RemoteException e3) {
                            Log.e("MediaSessionImpl", "Exception in using media1 API", e3);
                        }
                    }

                    @Override // androidx.media3.common.Player.Listener
                    public final void onRenderedFirstFrame() {
                        MediaLibrarySessionImpl session = getSession();
                        if (session == null) {
                            return;
                        }
                        session.verifyApplicationThread();
                        session.dispatchRemoteControllerTaskWithoutReturn(new DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0(29));
                    }

                    @Override // androidx.media3.common.Player.Listener
                    public final void onRepeatModeChanged(int i11) {
                        MediaLibrarySessionImpl session = getSession();
                        if (session == null) {
                            return;
                        }
                        session.verifyApplicationThread();
                        if (((PlayerWrapper) this.player.get()) == null) {
                            return;
                        }
                        session.playerInfo = session.playerInfo.copyWithRepeatMode(i11);
                        session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                        try {
                            session.sessionLegacyStub.controllerLegacyCbForBroadcast.onRepeatModeChanged(i11);
                        } catch (RemoteException e3) {
                            Log.e("MediaSessionImpl", "Exception in using media1 API", e3);
                        }
                    }

                    @Override // androidx.media3.common.Player.Listener
                    public final void onSeekBackIncrementChanged(long j4) {
                        MediaLibrarySessionImpl session = getSession();
                        if (session == null) {
                            return;
                        }
                        session.verifyApplicationThread();
                        if (((PlayerWrapper) this.player.get()) == null) {
                            return;
                        }
                        PlayerInfo playerInfo = session.playerInfo;
                        Timeline timeline2 = playerInfo.timeline;
                        boolean isEmpty = timeline2.isEmpty();
                        SessionPositionInfo sessionPositionInfo = playerInfo.sessionPositionInfo;
                        Log.checkState(isEmpty || sessionPositionInfo.positionInfo.mediaItemIndex < timeline2.getWindowCount());
                        session.playerInfo = new PlayerInfo(playerInfo.playerError, playerInfo.mediaItemTransitionReason, sessionPositionInfo, playerInfo.oldPositionInfo, playerInfo.newPositionInfo, playerInfo.discontinuityReason, playerInfo.playbackParameters, playerInfo.repeatMode, playerInfo.shuffleModeEnabled, playerInfo.videoSize, timeline2, playerInfo.timelineChangeReason, playerInfo.playlistMetadata, playerInfo.volume, playerInfo.audioAttributes, playerInfo.cueGroup, playerInfo.deviceInfo, playerInfo.deviceVolume, playerInfo.deviceMuted, playerInfo.playWhenReady, playerInfo.playWhenReadyChangeReason, playerInfo.playbackSuppressionReason, playerInfo.playbackState, playerInfo.isPlaying, playerInfo.isLoading, playerInfo.mediaMetadata, j4, playerInfo.seekForwardIncrementMs, playerInfo.maxSeekToPreviousPositionMs, playerInfo.currentTracks, playerInfo.trackSelectionParameters);
                        session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                        try {
                            session.sessionLegacyStub.controllerLegacyCbForBroadcast.getClass();
                        } catch (RemoteException e3) {
                            Log.e("MediaSessionImpl", "Exception in using media1 API", e3);
                        }
                    }

                    @Override // androidx.media3.common.Player.Listener
                    public final void onSeekForwardIncrementChanged(long j4) {
                        MediaLibrarySessionImpl session = getSession();
                        if (session == null) {
                            return;
                        }
                        session.verifyApplicationThread();
                        if (((PlayerWrapper) this.player.get()) == null) {
                            return;
                        }
                        PlayerInfo playerInfo = session.playerInfo;
                        Timeline timeline2 = playerInfo.timeline;
                        boolean isEmpty = timeline2.isEmpty();
                        SessionPositionInfo sessionPositionInfo = playerInfo.sessionPositionInfo;
                        Log.checkState(isEmpty || sessionPositionInfo.positionInfo.mediaItemIndex < timeline2.getWindowCount());
                        session.playerInfo = new PlayerInfo(playerInfo.playerError, playerInfo.mediaItemTransitionReason, sessionPositionInfo, playerInfo.oldPositionInfo, playerInfo.newPositionInfo, playerInfo.discontinuityReason, playerInfo.playbackParameters, playerInfo.repeatMode, playerInfo.shuffleModeEnabled, playerInfo.videoSize, timeline2, playerInfo.timelineChangeReason, playerInfo.playlistMetadata, playerInfo.volume, playerInfo.audioAttributes, playerInfo.cueGroup, playerInfo.deviceInfo, playerInfo.deviceVolume, playerInfo.deviceMuted, playerInfo.playWhenReady, playerInfo.playWhenReadyChangeReason, playerInfo.playbackSuppressionReason, playerInfo.playbackState, playerInfo.isPlaying, playerInfo.isLoading, playerInfo.mediaMetadata, playerInfo.seekBackIncrementMs, j4, playerInfo.maxSeekToPreviousPositionMs, playerInfo.currentTracks, playerInfo.trackSelectionParameters);
                        session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                        try {
                            session.sessionLegacyStub.controllerLegacyCbForBroadcast.getClass();
                        } catch (RemoteException e3) {
                            Log.e("MediaSessionImpl", "Exception in using media1 API", e3);
                        }
                    }

                    @Override // androidx.media3.common.Player.Listener
                    public final void onShuffleModeEnabledChanged(boolean z3) {
                        MediaLibrarySessionImpl session = getSession();
                        if (session == null) {
                            return;
                        }
                        session.verifyApplicationThread();
                        if (((PlayerWrapper) this.player.get()) == null) {
                            return;
                        }
                        session.playerInfo = session.playerInfo.copyWithShuffleModeEnabled(z3);
                        session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                        try {
                            session.sessionLegacyStub.controllerLegacyCbForBroadcast.onShuffleModeEnabledChanged(z3);
                        } catch (RemoteException e3) {
                            Log.e("MediaSessionImpl", "Exception in using media1 API", e3);
                        }
                    }

                    @Override // androidx.media3.common.Player.Listener
                    public final void onTimelineChanged(Timeline timeline2, int i11) {
                        MediaLibrarySessionImpl session = getSession();
                        if (session == null) {
                            return;
                        }
                        session.verifyApplicationThread();
                        PlayerWrapper playerWrapper2 = (PlayerWrapper) this.player.get();
                        if (playerWrapper2 == null) {
                            return;
                        }
                        session.playerInfo = session.playerInfo.copyWithTimelineAndSessionPositionInfo(timeline2, playerWrapper2.createSessionPositionInfoForBundling(), i11);
                        session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(false, true);
                        try {
                            session.sessionLegacyStub.controllerLegacyCbForBroadcast.onTimelineChanged(timeline2);
                        } catch (RemoteException e3) {
                            Log.e("MediaSessionImpl", "Exception in using media1 API", e3);
                        }
                    }

                    @Override // androidx.media3.common.Player.Listener
                    public final void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters) {
                        MediaLibrarySessionImpl session = getSession();
                        if (session == null) {
                            return;
                        }
                        session.verifyApplicationThread();
                        if (((PlayerWrapper) this.player.get()) == null) {
                            return;
                        }
                        session.playerInfo = session.playerInfo.copyWithTrackSelectionParameters(trackSelectionParameters);
                        session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                        session.dispatchRemoteControllerTaskWithoutReturn(new DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0(27));
                    }

                    @Override // androidx.media3.common.Player.Listener
                    public final void onTracksChanged(Tracks tracks) {
                        MediaLibrarySessionImpl session = getSession();
                        if (session == null) {
                            return;
                        }
                        session.verifyApplicationThread();
                        if (((PlayerWrapper) this.player.get()) == null) {
                            return;
                        }
                        session.playerInfo = session.playerInfo.copyWithCurrentTracks(tracks);
                        session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, false);
                        session.dispatchRemoteControllerTaskWithoutReturn(new DefaultMediaNotificationProvider$Builder$$ExternalSyntheticLambda0(28));
                    }

                    @Override // androidx.media3.common.Player.Listener
                    public final void onVideoSizeChanged(VideoSize videoSize2) {
                        MediaLibrarySessionImpl session = getSession();
                        if (session == null) {
                            return;
                        }
                        session.verifyApplicationThread();
                        PlayerInfo playerInfo = session.playerInfo;
                        Timeline timeline2 = playerInfo.timeline;
                        boolean isEmpty = timeline2.isEmpty();
                        SessionPositionInfo sessionPositionInfo = playerInfo.sessionPositionInfo;
                        Log.checkState(isEmpty || sessionPositionInfo.positionInfo.mediaItemIndex < timeline2.getWindowCount());
                        session.playerInfo = new PlayerInfo(playerInfo.playerError, playerInfo.mediaItemTransitionReason, sessionPositionInfo, playerInfo.oldPositionInfo, playerInfo.newPositionInfo, playerInfo.discontinuityReason, playerInfo.playbackParameters, playerInfo.repeatMode, playerInfo.shuffleModeEnabled, videoSize2, timeline2, playerInfo.timelineChangeReason, playerInfo.playlistMetadata, playerInfo.volume, playerInfo.audioAttributes, playerInfo.cueGroup, playerInfo.deviceInfo, playerInfo.deviceVolume, playerInfo.deviceMuted, playerInfo.playWhenReady, playerInfo.playWhenReadyChangeReason, playerInfo.playbackSuppressionReason, playerInfo.playbackState, playerInfo.isPlaying, playerInfo.isLoading, playerInfo.mediaMetadata, playerInfo.seekBackIncrementMs, playerInfo.seekForwardIncrementMs, playerInfo.maxSeekToPreviousPositionMs, playerInfo.currentTracks, playerInfo.trackSelectionParameters);
                        session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                        try {
                            session.sessionLegacyStub.controllerLegacyCbForBroadcast.getClass();
                        } catch (RemoteException e3) {
                            Log.e("MediaSessionImpl", "Exception in using media1 API", e3);
                        }
                    }

                    @Override // androidx.media3.common.Player.Listener
                    public final void onVolumeChanged(float f) {
                        MediaLibrarySessionImpl session = getSession();
                        if (session == null) {
                            return;
                        }
                        session.verifyApplicationThread();
                        session.playerInfo = session.playerInfo.copyWithVolume(f);
                        session.onPlayerInfoChangedHandler.sendPlayerInfoChangedMessage(true, true);
                        try {
                            session.sessionLegacyStub.controllerLegacyCbForBroadcast.getClass();
                        } catch (RemoteException e3) {
                            Log.e("MediaSessionImpl", "Exception in using media1 API", e3);
                        }
                    }
                };
                playerWrapper.addListener(r2);
                mediaLibrarySessionImpl.playerListener = r2;
                try {
                    mediaSessionLegacyStub.controllerLegacyCbForBroadcast.onPlayerChanged(0, playerWrapper);
                } catch (RemoteException e3) {
                    Log.e("MediaSessionImpl", "Exception in using media1 API", e3);
                }
                ImageLoader$Builder imageLoader$Builder = mediaSessionLegacyStub.sessionCompat;
                ((MediaSessionCompat$MediaSessionImplApi29) imageLoader$Builder.applicationContext).mSessionFwk.setActive(true);
                Iterator it = ((ArrayList) imageLoader$Builder.options).iterator();
                if (it.hasNext()) {
                    it.next().getClass();
                    throw new ClassCastException();
                }
                mediaLibrarySessionImpl.playerInfo = playerWrapper.createPlayerInfoForBundling();
                mediaLibrarySessionImpl.handleAvailablePlayerCommandsChanged(playerWrapper.getAvailableCommands());
                return;
            case 19:
                ((SettableFuture) this.f$2).set(Boolean.valueOf(((MediaLibrarySessionImpl) this.f$1).onPlayRequested()));
                return;
            case 20:
                try {
                    sessionResult = (SessionResult) ((ImmediateFuture) this.f$1).value;
                    Log.checkNotNull(sessionResult, "SessionResult must not be null");
                } catch (InterruptedException | ExecutionException e4) {
                    Log.w("MediaSessionLegacyStub", "Custom command failed", e4);
                    sessionResult = new SessionResult(-1);
                } catch (CancellationException e5) {
                    Log.w("MediaSessionLegacyStub", "Custom command cancelled", e5);
                    sessionResult = new SessionResult(1);
                }
                ((ResultReceiver) this.f$2).send(sessionResult.resultCode, sessionResult.extras);
                return;
            case 21:
                MediaLibrarySessionImpl mediaLibrarySessionImpl2 = (MediaLibrarySessionImpl) this.f$1;
                MediaSession$ControllerInfo mediaNotificationControllerInfo = mediaLibrarySessionImpl2.getMediaNotificationControllerInfo();
                Intent intent = (Intent) this.f$2;
                if (mediaNotificationControllerInfo == null) {
                    ComponentName component = intent.getComponent();
                    mediaNotificationControllerInfo = new MediaSession$ControllerInfo(new MediaSessionManager.RemoteUserInfo(-1, -1, component != null ? component.getPackageName() : "androidx.media3.session.MediaSessionService"), 1005001300, 7, false, null, Bundle.EMPTY);
                }
                if (mediaLibrarySessionImpl2.onMediaButtonEvent(mediaNotificationControllerInfo, intent)) {
                    return;
                }
                Log.d("MSessionService", "Ignored unrecognized media button intent.");
                return;
            case 22:
                HashMap hashMap = ((MediaNotificationManager) this.f$1).controllerMap;
                MediaLibraryService$MediaLibrarySession mediaLibraryService$MediaLibrarySession = (MediaLibraryService$MediaLibrarySession) this.f$2;
                ListenableFuture listenableFuture = (ListenableFuture) hashMap.remove(mediaLibraryService$MediaLibrarySession);
                if (listenableFuture != null && !listenableFuture.cancel(false)) {
                    try {
                        ((MediaController) Bitmaps.getDone(listenableFuture)).release();
                    } catch (CancellationException | ExecutionException e6) {
                        Log.w("MediaController", "MediaController future failed (so we couldn't release it)", e6);
                    }
                }
                mediaLibraryService$MediaLibrarySession.impl.mediaSessionListener = null;
                return;
            case 23:
                MediaSessionStub mediaSessionStub = (MediaSessionStub) this.f$1;
                mediaSessionStub.getClass();
                IBinder asBinder = ((IMediaController) this.f$2).asBinder();
                MetadataRepo metadataRepo = mediaSessionStub.connectedControllersManager;
                MediaSession$ControllerInfo controller = metadataRepo.getController(asBinder);
                if (controller != null) {
                    metadataRepo.removeController(controller);
                    return;
                }
                return;
            case 24:
                ((MediaSessionStub) this.f$1).connectedControllersManager.flushCommandQueue((MediaSession$ControllerInfo) this.f$2);
                return;
            case 25:
                ((ProfileInstallerInitializer) this.f$1).getClass();
                ProfileInstallerInitializer.Handler28Impl.createAsync(Looper.getMainLooper()).postDelayed(new ProfileInstallerInitializer$$ExternalSyntheticLambda1((Context) this.f$2, i2), new Random().nextInt(Math.max(1000, 1)) + 5000);
                return;
            case 26:
                if (((PlayerController$observeAppLifecycle$1) this.f$1).started == 0) {
                    PlayerController playerController = (PlayerController) this.f$2;
                    PlayerController.access$setForeground(playerController, false);
                    playerController.persistNow();
                    return;
                }
                return;
            case 27:
                JsonImpl jsonImpl = JsonStore.json;
                JsonStore.save((File) this.f$1, DriveIndexSnapshot.Companion.serializer(), (DriveIndexSnapshot) this.f$2);
                return;
            default:
                File file3 = (File) this.f$1;
                DriveJournalRecord driveJournalRecord = (DriveJournalRecord) this.f$2;
                try {
                    File parentFile = file3.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    String str = "\n" + JsonStore.json.encodeToString(DriveJournalRecord.Companion.serializer(), driveJournalRecord) + "\n";
                    FileOutputStream fileOutputStream = new FileOutputStream(file3, true);
                    try {
                        byte[] bytes = str.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        fileOutputStream.write(bytes);
                        CloseableKt.closeFinally(fileOutputStream, null);
                        return;
                    } finally {
                    }
                } catch (Throwable th3) {
                    ResultKt.createFailure(th3);
                    return;
                }
        }
    }

    public /* synthetic */ MediaLibrary$$ExternalSyntheticLambda5(MediaLibrarySessionImpl mediaLibrarySessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, Runnable runnable) {
        this.$r8$classId = 17;
        this.f$1 = mediaLibrarySessionImpl;
        this.f$2 = runnable;
    }

    public /* synthetic */ MediaLibrary$$ExternalSyntheticLambda5(Object obj, int i, Object obj2) {
        this.$r8$classId = i;
        this.f$1 = obj;
        this.f$2 = obj2;
    }

    public /* synthetic */ MediaLibrary$$ExternalSyntheticLambda5(Object obj, File file, Object obj2, int i) {
        this.$r8$classId = i;
        this.f$1 = file;
        this.f$2 = obj2;
    }
}
