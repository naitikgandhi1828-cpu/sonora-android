package androidx.compose.runtime.snapshots;

import android.media.session.MediaSession;
import android.os.Looper;
import android.os.RemoteException;
import android.view.Surface;
import androidx.activity.result.ActivityResultCallback;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.MutableState;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.Player;
import androidx.media3.common.Rating;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.container.ReorderingSeiMessageQueue;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.ExoPlayerImpl;
import androidx.media3.exoplayer.analytics.AnalyticsListener$EventTime;
import androidx.media3.exoplayer.analytics.MediaMetricsListener;
import androidx.media3.exoplayer.mediacodec.MediaCodecInfo;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.BinarySearchSeeker$SeekTimestampConverter;
import androidx.media3.extractor.FlacStreamMetadata;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.SubtitleExtractor;
import androidx.media3.session.CommandButton;
import androidx.media3.session.ConnectionState;
import androidx.media3.session.IMediaSession;
import androidx.media3.session.MediaController;
import androidx.media3.session.MediaControllerHolder;
import androidx.media3.session.MediaControllerImplBase;
import androidx.media3.session.MediaControllerStub;
import androidx.media3.session.MediaLibraryService$LibraryParams;
import androidx.media3.session.MediaLibraryService$MediaLibrarySession;
import androidx.media3.session.MediaLibrarySessionImpl;
import androidx.media3.session.MediaSession$ControllerCb;
import androidx.media3.session.MediaSession$ControllerInfo;
import androidx.media3.session.MediaSessionImpl$RemoteControllerTask;
import androidx.media3.session.MediaSessionStub;
import androidx.media3.session.MediaUtils;
import androidx.media3.session.PlayerWrapper;
import androidx.media3.session.SessionCommand;
import androidx.media3.session.SessionPositionInfo;
import androidx.media3.session.SessionResult;
import androidx.media3.session.SessionToken;
import coil.ImageLoader$Builder;
import coil.request.RequestService;
import coil.util.Collections;
import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import com.google.common.util.concurrent.ImmediateFuture;
import com.sonora.player.App;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.library.Track;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import okio.Path;

/* loaded from: classes.dex */
public final /* synthetic */ class Snapshot$Companion$$ExternalSyntheticLambda0 implements ActivityResultCallback, ListenerSet.Event, MediaCodecUtil.ScoreProvider, DefaultTrackSelector.TrackInfo.Factory, BinarySearchSeeker$SeekTimestampConverter, Consumer, ReorderingSeiMessageQueue.SeiConsumer, MediaControllerStub.ControllerTask, MediaSessionImpl$RemoteControllerTask, MediaSessionStub.SessionTask, MediaSessionStub.ControllerPlayerTask {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ Snapshot$Companion$$ExternalSyntheticLambda0(int i, Object obj) {
        this.$r8$classId = i;
        this.f$0 = obj;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        switch (this.$r8$classId) {
            case 14:
                CuesWithTiming cuesWithTiming = (CuesWithTiming) obj;
                SubtitleExtractor subtitleExtractor = (SubtitleExtractor) this.f$0;
                subtitleExtractor.getClass();
                SubtitleExtractor.Sample sample = new SubtitleExtractor.Sample(cuesWithTiming.startTimeUs, Path.Companion.encode(cuesWithTiming.cues, cuesWithTiming.durationUs));
                subtitleExtractor.samples.add(sample);
                long j = subtitleExtractor.seekTimeUs;
                if (j == -9223372036854775807L || cuesWithTiming.startTimeUs >= j) {
                    subtitleExtractor.writeToOutput(sample);
                    break;
                }
                break;
            case OffsetKt.Horizontal /* 15 */:
                ((ImmutableList.Builder) this.f$0).add((CuesWithTiming) obj);
                break;
            default:
                ((PlayerWrapper) obj).setVideoSurface((Surface) this.f$0);
                break;
        }
    }

    @Override // androidx.media3.container.ReorderingSeiMessageQueue.SeiConsumer
    public void consume(long j, ParsableByteArray parsableByteArray) {
        AacUtil.consume(j, parsableByteArray, (TrackOutput[]) ((ImageLoader$Builder) this.f$0).defaults);
    }

    @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo.Factory
    public RegularImmutableList create(int i, TrackGroup trackGroup, int[] iArr) {
        ImmutableList.Builder builder = ImmutableList.builder();
        for (int i2 = 0; i2 < trackGroup.length; i2++) {
            int i3 = i2;
            builder.add(new DefaultTrackSelector.ImageTrackInfo(i, trackGroup, i3, (DefaultTrackSelector.Parameters) this.f$0, iArr[i2]));
        }
        return builder.build();
    }

    public void dispose() {
        Lambda lambda = (Lambda) this.f$0;
        synchronized (SnapshotKt.lock) {
            try {
                List list = (List) SnapshotKt.applyObservers;
                Intrinsics.checkNotNullParameter(list, "<this>");
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                boolean z = false;
                for (Object obj : list) {
                    boolean z2 = true;
                    if (!z && Intrinsics.areEqual(obj, lambda)) {
                        z = true;
                        z2 = false;
                    }
                    if (z2) {
                        arrayList.add(obj);
                    }
                }
                SnapshotKt.applyObservers = arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.ScoreProvider
    public int getScore(Object obj) {
        MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) obj;
        mediaCodecInfo.getClass();
        Format format = (Format) this.f$0;
        String str = format.sampleMimeType;
        String str2 = mediaCodecInfo.mimeType;
        return ((str2.equals(str) || str2.equals(MediaCodecUtil.getAlternativeCodecMimeType(format))) && mediaCodecInfo.isCodecProfileAndLevelSupported(format, false)) ? 1 : 0;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        switch (this.$r8$classId) {
            case 2:
                ((Player.Listener) obj).onCues((CueGroup) this.f$0);
                break;
            case 3:
                ((Player.Listener) obj).onMediaMetadataChanged(ExoPlayerImpl.this.mediaMetadata);
                break;
            case 4:
                ((Player.Listener) obj).onMetadata((Metadata) this.f$0);
                break;
            case OffsetKt.Right /* 5 */:
                ((Player.Listener) obj).onCues((List) this.f$0);
                break;
            case OffsetKt.End /* 6 */:
            default:
                ((MediaMetricsListener) obj).getClass();
                break;
            case 7:
                MediaMetricsListener mediaMetricsListener = (MediaMetricsListener) obj;
                int i = mediaMetricsListener.droppedFrames;
                DecoderCounters decoderCounters = (DecoderCounters) this.f$0;
                mediaMetricsListener.droppedFrames = i + decoderCounters.droppedBufferCount;
                mediaMetricsListener.playedFrames += decoderCounters.renderedOutputBufferCount;
                break;
        }
    }

    @Override // androidx.activity.result.ActivityResultCallback
    public void onActivityResult(Object obj) {
        ((Function1) ((MutableState) this.f$0).getValue()).invoke(obj);
    }

    @Override // androidx.media3.session.MediaControllerStub.ControllerTask
    public void run(MediaControllerImplBase mediaControllerImplBase) {
        switch (this.$r8$classId) {
            case 18:
                if (mediaControllerImplBase.isConnected() && mediaControllerImplBase.pendingMaskingSequencedFutureNumbers.isEmpty()) {
                    SessionPositionInfo sessionPositionInfo = mediaControllerImplBase.playerInfo.sessionPositionInfo;
                    long j = sessionPositionInfo.eventTimeMs;
                    SessionPositionInfo sessionPositionInfo2 = (SessionPositionInfo) this.f$0;
                    if (j < sessionPositionInfo2.eventTimeMs && MediaUtils.areSessionPositionInfosInSamePeriodOrAd(sessionPositionInfo2, sessionPositionInfo)) {
                        mediaControllerImplBase.playerInfo = mediaControllerImplBase.playerInfo.copyWithSessionPositionInfo(sessionPositionInfo2);
                        break;
                    }
                }
                break;
            default:
                ConnectionState connectionState = (ConnectionState) this.f$0;
                IMediaSession iMediaSession = mediaControllerImplBase.iSession;
                MediaController mediaController = mediaControllerImplBase.instance;
                if (iMediaSession != null) {
                    Log.e("MCImplBase", "Cannot be notified about the connection result many times. Probably a bug or malicious app.");
                    mediaController.release();
                    break;
                } else {
                    mediaControllerImplBase.iSession = connectionState.sessionBinder;
                    mediaControllerImplBase.sessionCommands = connectionState.sessionCommands;
                    Player.Commands commands = connectionState.playerCommandsFromSession;
                    mediaControllerImplBase.playerCommandsFromSession = commands;
                    Player.Commands commands2 = connectionState.playerCommandsFromPlayer;
                    mediaControllerImplBase.playerCommandsFromPlayer = commands2;
                    Player.Commands createIntersectedCommandsEnsuringCommandReleaseAvailable = MediaControllerImplBase.createIntersectedCommandsEnsuringCommandReleaseAvailable(commands, commands2);
                    mediaControllerImplBase.intersectedPlayerCommands = createIntersectedCommandsEnsuringCommandReleaseAvailable;
                    ImmutableList immutableList = connectionState.customLayout;
                    mediaControllerImplBase.customLayoutOriginal = immutableList;
                    ImmutableList immutableList2 = connectionState.mediaButtonPreferences;
                    mediaControllerImplBase.mediaButtonPreferencesOriginal = immutableList2;
                    mediaControllerImplBase.resolvedMediaButtonPreferences = MediaControllerImplBase.resolveMediaButtonPreferences(immutableList2, immutableList, mediaControllerImplBase.sessionCommands, createIntersectedCommandsEnsuringCommandReleaseAvailable);
                    Splitter splitter = new Splitter(13, (byte) 0);
                    int i = 0;
                    while (true) {
                        RegularImmutableList regularImmutableList = connectionState.commandButtonsForMediaItems;
                        if (i < regularImmutableList.size()) {
                            CommandButton commandButton = (CommandButton) regularImmutableList.get(i);
                            SessionCommand sessionCommand = commandButton.sessionCommand;
                            if (sessionCommand != null && sessionCommand.commandCode == 0) {
                                splitter.put(sessionCommand.customAction, commandButton);
                            }
                            i++;
                        } else {
                            splitter.buildOrThrow();
                            mediaControllerImplBase.playerInfo = connectionState.playerInfo;
                            SessionToken sessionToken = mediaControllerImplBase.token;
                            MediaSession.Token token = connectionState.platformToken;
                            if (token == null) {
                                token = sessionToken.impl.platformToken;
                            }
                            MediaSession.Token token2 = token;
                            if (token2 != null) {
                                mediaControllerImplBase.platformController = new android.media.session.MediaController(mediaControllerImplBase.context, token2);
                            }
                            try {
                                connectionState.sessionBinder.asBinder().linkToDeath(mediaControllerImplBase.deathRecipient, 0);
                                mediaControllerImplBase.connectedToken = new SessionToken(sessionToken.impl.uid, connectionState.libraryVersion, connectionState.sessionInterfaceVersion, sessionToken.impl.packageName, connectionState.sessionBinder, connectionState.tokenExtras, token2);
                                mediaController.getClass();
                                Log.checkState(Looper.myLooper() == mediaController.applicationHandler.getLooper());
                                Log.checkState(!mediaController.connectionNotified);
                                mediaController.connectionNotified = true;
                                MediaControllerHolder mediaControllerHolder = mediaController.connectionCallback;
                                mediaControllerHolder.accepted = true;
                                MediaController mediaController2 = mediaControllerHolder.controller;
                                if (mediaController2 != null) {
                                    mediaControllerHolder.set(mediaController2);
                                    break;
                                }
                            } catch (RemoteException unused) {
                                mediaController.release();
                            }
                        }
                    }
                }
                break;
        }
    }

    @Override // androidx.media3.extractor.BinarySearchSeeker$SeekTimestampConverter
    public long timeUsToTargetTime(long j) {
        return Util.constrainValue((j * r8.sampleRate) / 1000000, 0L, ((FlacStreamMetadata) this.f$0).totalSamples - 1);
    }

    public /* synthetic */ Snapshot$Companion$$ExternalSyntheticLambda0(AnalyticsListener$EventTime analyticsListener$EventTime, DecoderCounters decoderCounters) {
        this.$r8$classId = 7;
        this.f$0 = decoderCounters;
    }

    public /* synthetic */ Snapshot$Companion$$ExternalSyntheticLambda0(AnalyticsListener$EventTime analyticsListener$EventTime, Object obj, long j) {
        this.$r8$classId = 8;
        this.f$0 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ Snapshot$Companion$$ExternalSyntheticLambda0(Function2 function2) {
        this.$r8$classId = 0;
        this.f$0 = (Lambda) function2;
    }

    @Override // androidx.media3.session.MediaSessionStub.ControllerPlayerTask
    public void run(PlayerWrapper playerWrapper, MediaSession$ControllerInfo mediaSession$ControllerInfo) {
        ((Consumer) this.f$0).accept(playerWrapper);
    }

    @Override // androidx.media3.session.MediaSessionImpl$RemoteControllerTask
    public void run(MediaSession$ControllerCb mediaSession$ControllerCb, int i) {
        mediaSession$ControllerCb.setCustomLayout(i, (ImmutableList) this.f$0);
    }

    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public Object run(MediaLibrarySessionImpl mediaLibrarySessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        String str;
        Object obj = this.f$0;
        switch (this.$r8$classId) {
            case 22:
                return mediaLibrarySessionImpl.onGetLibraryRootOnHandler(mediaSession$ControllerInfo, (MediaLibraryService$LibraryParams) obj);
            case 23:
                ImmediateFuture immediateFuture = ImmediateFuture.NULL;
                if (!mediaLibrarySessionImpl.isReleased()) {
                    ((MediaSessionStub.ControllerPlayerTask) obj).run(mediaLibrarySessionImpl.playerWrapper, mediaSession$ControllerInfo);
                    MediaSessionStub.sendSessionResult(mediaSession$ControllerInfo, i, new SessionResult(0));
                }
                return ImmediateFuture.NULL;
            default:
                MediaSession$ControllerInfo controller = mediaLibrarySessionImpl.resolveControllerInfoForCallback(mediaSession$ControllerInfo);
                mediaLibrarySessionImpl.callback$1.getClass();
                MediaLibraryService$MediaLibrarySession session = mediaLibrarySessionImpl.instance$1;
                Intrinsics.checkNotNullParameter(session, "session");
                Intrinsics.checkNotNullParameter(controller, "controller");
                PlayerController player = App.getPlayer();
                int stars = RequestService.stars((Rating) obj);
                Track currentTrack = player.getCurrentTrack();
                if (currentTrack != null && (str = currentTrack.id) != null) {
                    player.library.setRating(str, Collections.coerceIn(stars, 0, 5));
                    player.refreshCurrentTrackFromLibrary();
                }
                return new ImmediateFuture(new SessionResult(0));
        }
    }
}
