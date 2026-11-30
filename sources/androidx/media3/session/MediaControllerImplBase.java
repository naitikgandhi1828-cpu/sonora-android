package androidx.media3.session;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.view.Surface;
import androidx.activity.ComponentDialog$$ExternalSyntheticLambda1;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.ui.node.NodeChain;
import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.FlagSet;
import androidx.media3.common.IllegalSeekPositionException;
import androidx.media3.common.MediaItem;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.ListenerSet$$ExternalSyntheticLambda1;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.SystemClock;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.session.PlayerInfo;
import coil.memory.RealStrongMemoryCache;
import com.google.android.gms.auth.zzh;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import com.google.common.util.concurrent.DirectExecutor;
import com.google.common.util.concurrent.ImmediateFuture;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public class MediaControllerImplBase {
    public SessionToken connectedToken;
    public final Bundle connectionHints;
    public final Context context;
    public final MediaControllerStub controllerStub;
    public long currentPositionMs;
    public ImmutableList customLayoutOriginal;
    public final MediaControllerImplBase$$ExternalSyntheticLambda28 deathRecipient;
    public final RealStrongMemoryCache flushCommandQueueHandler;
    public IMediaSession iSession;
    public final MediaController instance;
    public Player.Commands intersectedPlayerCommands;
    public long lastSetPlayWhenReadyCalledTimeMs;
    public final ListenerSet listeners;
    public ImmutableList mediaButtonPreferencesOriginal;
    public PlayerInfo.BundlingExclusions pendingBundlingExclusions;
    public final ArraySet pendingMaskingSequencedFutureNumbers;
    public PlayerInfo pendingPlayerInfo;
    public android.media.session.MediaController platformController;
    public Player.Commands playerCommandsFromPlayer;
    public Player.Commands playerCommandsFromSession;
    public boolean released;
    public RegularImmutableList resolvedMediaButtonPreferences;
    public final NodeChain.Differ sequencedFutureManager;
    public final SessionToken token;
    public Surface videoSurface;
    public PlayerInfo playerInfo = PlayerInfo.DEFAULT;
    public Size surfaceSize = Size.UNKNOWN;
    public SessionCommands sessionCommands = SessionCommands.EMPTY;

    public interface RemoteSessionTask {
        void run(IMediaSession iMediaSession, int i);
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [androidx.media3.session.MediaControllerImplBase$$ExternalSyntheticLambda28] */
    public MediaControllerImplBase(Context context, MediaController mediaController, SessionToken sessionToken, Bundle bundle, Looper looper) {
        RegularImmutableList regularImmutableList = RegularImmutableList.EMPTY;
        this.customLayoutOriginal = regularImmutableList;
        this.mediaButtonPreferencesOriginal = regularImmutableList;
        this.resolvedMediaButtonPreferences = regularImmutableList;
        Player.Commands commands = Player.Commands.EMPTY;
        this.playerCommandsFromSession = commands;
        this.playerCommandsFromPlayer = commands;
        this.intersectedPlayerCommands = createIntersectedCommandsEnsuringCommandReleaseAvailable(commands, commands);
        this.listeners = new ListenerSet(looper, SystemClock.DEFAULT, new MediaControllerImplBase$$ExternalSyntheticLambda1(this, 5));
        this.instance = mediaController;
        Log.checkNotNull(context, "context must not be null");
        Log.checkNotNull(sessionToken, "token must not be null");
        this.context = context;
        this.sequencedFutureManager = new NodeChain.Differ();
        this.controllerStub = new MediaControllerStub(this);
        this.pendingMaskingSequencedFutureNumbers = new ArraySet(null);
        this.token = sessionToken;
        this.connectionHints = bundle;
        this.deathRecipient = new IBinder.DeathRecipient() { // from class: androidx.media3.session.MediaControllerImplBase$$ExternalSyntheticLambda28
            @Override // android.os.IBinder.DeathRecipient
            public final void binderDied() {
                MediaController mediaController2 = MediaControllerImplBase.this.instance;
                Objects.requireNonNull(mediaController2);
                mediaController2.runOnApplicationLooper(new ComponentDialog$$ExternalSyntheticLambda1(16, mediaController2));
            }
        };
        Bundle bundle2 = Bundle.EMPTY;
        sessionToken.impl.getClass();
        this.flushCommandQueueHandler = new RealStrongMemoryCache(this, looper);
        this.currentPositionMs = -9223372036854775807L;
        this.lastSetPlayWhenReadyCalledTimeMs = -9223372036854775807L;
    }

    public static Player.Commands createIntersectedCommandsEnsuringCommandReleaseAvailable(Player.Commands commands, Player.Commands commands2) {
        Player.Commands intersect = MediaUtils.intersect(commands, commands2);
        if (intersect.contains(32)) {
            return intersect;
        }
        FlagSet.Builder builder = new FlagSet.Builder();
        builder.addAll(intersect.flags);
        builder.add(32);
        return new Player.Commands(builder.build());
    }

    public static Timeline.RemotableTimeline createMaskingTimeline(ArrayList arrayList, ArrayList arrayList2) {
        ImmutableList.Builder builder = new ImmutableList.Builder(4);
        builder.addAll(arrayList);
        RegularImmutableList build = builder.build();
        ImmutableList.Builder builder2 = new ImmutableList.Builder(4);
        builder2.addAll(arrayList2);
        RegularImmutableList build2 = builder2.build();
        int size = arrayList.size();
        zzh zzhVar = MediaUtils.defaultBrowserRoot;
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = i;
        }
        return new Timeline.RemotableTimeline(build, build2, iArr);
    }

    public static int getCurrentMediaItemIndexInternal(PlayerInfo playerInfo) {
        int i = playerInfo.sessionPositionInfo.positionInfo.mediaItemIndex;
        if (i == -1) {
            return 0;
        }
        return i;
    }

    public static PlayerInfo maskPlayerInfoForAddedItems(PlayerInfo playerInfo, int i, List list, long j, long j2) {
        int i2;
        int i3;
        Timeline timeline = playerInfo.timeline;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i4 = 0; i4 < timeline.getWindowCount(); i4++) {
            arrayList.add(timeline.getWindow(i4, new Timeline.Window(), 0L));
        }
        for (int i5 = 0; i5 < list.size(); i5++) {
            MediaItem mediaItem = (MediaItem) list.get(i5);
            Timeline.Window window = new Timeline.Window();
            window.set(0, mediaItem, 0L, 0L, 0L, true, false, null, 0L, -9223372036854775807L, -1, -1, 0L);
            arrayList.add(i5 + i, window);
        }
        rebuildPeriods(timeline, arrayList, arrayList2);
        Timeline.RemotableTimeline createMaskingTimeline = createMaskingTimeline(arrayList, arrayList2);
        if (playerInfo.timeline.isEmpty()) {
            i3 = 0;
            i2 = 0;
        } else {
            SessionPositionInfo sessionPositionInfo = playerInfo.sessionPositionInfo;
            i2 = sessionPositionInfo.positionInfo.mediaItemIndex;
            if (i2 >= i) {
                i2 += list.size();
            }
            i3 = sessionPositionInfo.positionInfo.periodIndex;
            if (i3 >= i) {
                i3 += list.size();
            }
        }
        return maskTimelineAndPositionInfo(playerInfo, createMaskingTimeline, i2, i3, j, j2, 5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0074, code lost:
    
        r8 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static PlayerInfo maskPlayerInfoForRemovedItems(PlayerInfo playerInfo, int i, int i2, boolean z, long j, long j2) {
        int i3;
        int i4;
        boolean z2;
        PlayerInfo maskTimelineAndPositionInfo;
        Timeline timeline = playerInfo.timeline;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i5 = 0;
        for (int i6 = 0; i6 < timeline.getWindowCount(); i6++) {
            if (i6 < i || i6 >= i2) {
                arrayList.add(timeline.getWindow(i6, new Timeline.Window(), 0L));
            }
        }
        rebuildPeriods(timeline, arrayList, arrayList2);
        Timeline.RemotableTimeline createMaskingTimeline = createMaskingTimeline(arrayList, arrayList2);
        int currentMediaItemIndexInternal = getCurrentMediaItemIndexInternal(playerInfo);
        int i7 = playerInfo.sessionPositionInfo.positionInfo.periodIndex;
        Timeline.Window window = new Timeline.Window();
        boolean z3 = currentMediaItemIndexInternal >= i && currentMediaItemIndexInternal < i2;
        if (createMaskingTimeline.isEmpty()) {
            i3 = 0;
            i4 = -1;
        } else if (z3) {
            int windowCount = timeline.getWindowCount();
            i4 = currentMediaItemIndexInternal;
            while (true) {
                z2 = playerInfo.shuffleModeEnabled;
                if (i5 >= windowCount || (i4 = timeline.getNextWindowIndex(i4, playerInfo.repeatMode, z2)) == -1) {
                    break;
                }
                if (i4 < i || i4 >= i2) {
                    break;
                }
                i5++;
            }
            if (i4 == -1) {
                i4 = createMaskingTimeline.getFirstWindowIndex(z2);
            } else if (i4 >= i2) {
                i4 -= i2 - i;
            }
            createMaskingTimeline.getWindow(i4, window, 0L);
            i3 = window.firstPeriodIndex;
        } else if (currentMediaItemIndexInternal >= i2) {
            int i8 = currentMediaItemIndexInternal - (i2 - i);
            if (i7 != -1) {
                for (int i9 = i; i9 < i2; i9++) {
                    Timeline.Window window2 = new Timeline.Window();
                    timeline.getWindow(i9, window2);
                    i7 -= (window2.lastPeriodIndex - window2.firstPeriodIndex) + 1;
                }
            }
            i3 = i7;
            i4 = i8;
        } else {
            i3 = i7;
            i4 = currentMediaItemIndexInternal;
        }
        if (!z3) {
            maskTimelineAndPositionInfo = maskTimelineAndPositionInfo(playerInfo, createMaskingTimeline, i4, i3, j, j2, 4);
        } else if (i4 == -1) {
            maskTimelineAndPositionInfo = maskTimelineAndPositionInfo(playerInfo, createMaskingTimeline, SessionPositionInfo.DEFAULT_POSITION_INFO, SessionPositionInfo.DEFAULT, 4);
        } else if (z) {
            maskTimelineAndPositionInfo = maskTimelineAndPositionInfo(playerInfo, createMaskingTimeline, i4, i3, j, j2, 4);
        } else {
            Timeline.Window window3 = new Timeline.Window();
            createMaskingTimeline.getWindow(i4, window3, 0L);
            long usToMs = Util.usToMs(window3.defaultPositionUs);
            long usToMs2 = Util.usToMs(window3.durationUs);
            Player.PositionInfo positionInfo = new Player.PositionInfo(null, i4, window3.mediaItem, null, i3, usToMs, usToMs, -1, -1);
            maskTimelineAndPositionInfo = maskTimelineAndPositionInfo(playerInfo, createMaskingTimeline, positionInfo, new SessionPositionInfo(positionInfo, false, android.os.SystemClock.elapsedRealtime(), usToMs2, usToMs, MediaUtils.calculateBufferedPercentage(usToMs, usToMs2), 0L, -9223372036854775807L, usToMs2, usToMs), 4);
        }
        int i10 = maskTimelineAndPositionInfo.playbackState;
        return (i10 == 1 || i10 == 4 || i >= i2 || i2 != timeline.getWindowCount() || currentMediaItemIndexInternal < i) ? maskTimelineAndPositionInfo : maskTimelineAndPositionInfo.copyWithPlaybackState(4, null);
    }

    public static PlayerInfo maskTimelineAndPositionInfo(PlayerInfo playerInfo, Timeline timeline, Player.PositionInfo positionInfo, SessionPositionInfo sessionPositionInfo, int i) {
        PlaybackException playbackException = playerInfo.playerError;
        Player.PositionInfo positionInfo2 = playerInfo.sessionPositionInfo.positionInfo;
        Log.checkState(timeline.isEmpty() || sessionPositionInfo.positionInfo.mediaItemIndex < timeline.getWindowCount());
        return new PlayerInfo(playbackException, playerInfo.mediaItemTransitionReason, sessionPositionInfo, positionInfo2, positionInfo, i, playerInfo.playbackParameters, playerInfo.repeatMode, playerInfo.shuffleModeEnabled, playerInfo.videoSize, timeline, playerInfo.timelineChangeReason, playerInfo.playlistMetadata, playerInfo.volume, playerInfo.audioAttributes, playerInfo.cueGroup, playerInfo.deviceInfo, playerInfo.deviceVolume, playerInfo.deviceMuted, playerInfo.playWhenReady, playerInfo.playWhenReadyChangeReason, playerInfo.playbackSuppressionReason, playerInfo.playbackState, playerInfo.isPlaying, playerInfo.isLoading, playerInfo.mediaMetadata, playerInfo.seekBackIncrementMs, playerInfo.seekForwardIncrementMs, playerInfo.maxSeekToPreviousPositionMs, playerInfo.currentTracks, playerInfo.trackSelectionParameters);
    }

    public static void rebuildPeriods(Timeline timeline, ArrayList arrayList, ArrayList arrayList2) {
        for (int i = 0; i < arrayList.size(); i++) {
            Timeline.Window window = (Timeline.Window) arrayList.get(i);
            int i2 = window.firstPeriodIndex;
            int i3 = window.lastPeriodIndex;
            if (i2 == -1 || i3 == -1) {
                window.firstPeriodIndex = arrayList2.size();
                window.lastPeriodIndex = arrayList2.size();
                Timeline.Period period = new Timeline.Period();
                period.set(null, null, i, -9223372036854775807L, 0L, AdPlaybackState.NONE, true);
                arrayList2.add(period);
            } else {
                window.firstPeriodIndex = arrayList2.size();
                window.lastPeriodIndex = (i3 - i2) + arrayList2.size();
                while (i2 <= i3) {
                    Timeline.Period period2 = new Timeline.Period();
                    timeline.getPeriod(i2, period2, false);
                    period2.windowIndex = i;
                    arrayList2.add(period2);
                    i2++;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0042, code lost:
    
        if (r20.contains(r6) != false) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static RegularImmutableList resolveMediaButtonPreferences(List list, List list2, SessionCommands sessionCommands, Player.Commands commands) {
        List list3 = list.isEmpty() ? list2 : list;
        String str = CommandButton.FIELD_SESSION_COMMAND;
        ImmutableList.Builder builder = new ImmutableList.Builder(4);
        for (int i = 0; i < list3.size(); i++) {
            CommandButton commandButton = (CommandButton) list3.get(i);
            SessionCommand sessionCommand = commandButton.sessionCommand;
            if (sessionCommand != null) {
                sessionCommands.getClass();
                if (sessionCommands.commands.contains(sessionCommand)) {
                    builder.add(commandButton);
                }
            }
            int i2 = commandButton.playerCommand;
            if (i2 == -1) {
            }
            if (commandButton.isEnabled) {
                commandButton = new CommandButton(commandButton.sessionCommand, commandButton.playerCommand, commandButton.icon, commandButton.iconResId, commandButton.iconUri, commandButton.displayName, new Bundle(commandButton.extras), false, commandButton.slots);
            }
            builder.add(commandButton);
        }
        return builder.build();
    }

    public final void addMediaItemsInternal(int i, List list) {
        if (list.isEmpty()) {
            return;
        }
        if (this.playerInfo.timeline.isEmpty()) {
            setMediaItemsInternal(list, -1, -9223372036854775807L, false);
        } else {
            updatePlayerInfo(maskPlayerInfoForAddedItems(this.playerInfo, Math.min(i, this.playerInfo.timeline.getWindowCount()), list, getCurrentPosition(), getContentPosition()), 0, null, null, this.playerInfo.timeline.isEmpty() ? 3 : null);
        }
    }

    public final ListenableFuture dispatchRemoteSessionTask(IMediaSession iMediaSession, RemoteSessionTask remoteSessionTask, boolean z) {
        int obtainNextSequenceNumber;
        SequencedFutureManager$SequencedFuture sequencedFutureManager$SequencedFuture;
        if (iMediaSession == null) {
            return new ImmediateFuture(new SessionResult(-4));
        }
        NodeChain.Differ differ = this.sequencedFutureManager;
        SessionResult sessionResult = new SessionResult(1);
        synchronized (differ.node) {
            try {
                obtainNextSequenceNumber = differ.obtainNextSequenceNumber();
                sequencedFutureManager$SequencedFuture = new SequencedFutureManager$SequencedFuture(obtainNextSequenceNumber, sessionResult);
                if (differ.shouldAttachOnInsert) {
                    sequencedFutureManager$SequencedFuture.setWithTheValueOfResultWhenClosed();
                } else {
                    ((ArrayMap) differ.before).put(Integer.valueOf(obtainNextSequenceNumber), sequencedFutureManager$SequencedFuture);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            this.pendingMaskingSequencedFutureNumbers.add(Integer.valueOf(obtainNextSequenceNumber));
        }
        try {
            remoteSessionTask.run(iMediaSession, obtainNextSequenceNumber);
        } catch (RemoteException e) {
            Log.w("MCImplBase", "Cannot connect to the service or the session is gone", e);
            this.pendingMaskingSequencedFutureNumbers.remove(Integer.valueOf(obtainNextSequenceNumber));
            this.sequencedFutureManager.setFutureResult(obtainNextSequenceNumber, new SessionResult(-100));
        }
        return sequencedFutureManager$SequencedFuture;
    }

    public final void dispatchRemoteSessionTaskWithPlayerCommand(RemoteSessionTask remoteSessionTask) {
        RealStrongMemoryCache realStrongMemoryCache = this.flushCommandQueueHandler;
        if (((MediaControllerImplBase) realStrongMemoryCache.cache).iSession != null) {
            Handler handler = (Handler) realStrongMemoryCache.weakMemoryCache;
            if (!handler.hasMessages(1)) {
                handler.sendEmptyMessage(1);
            }
        }
        dispatchRemoteSessionTask(this.iSession, remoteSessionTask, true);
    }

    public final long getContentPosition() {
        SessionPositionInfo sessionPositionInfo = this.playerInfo.sessionPositionInfo;
        return !sessionPositionInfo.isPlayingAd ? getCurrentPosition() : sessionPositionInfo.positionInfo.contentPositionMs;
    }

    public final long getCurrentPosition() {
        long updatedCurrentPositionMs = MediaUtils.getUpdatedCurrentPositionMs(this.playerInfo, this.currentPositionMs, this.lastSetPlayWhenReadyCalledTimeMs, this.instance.timeDiffMs);
        this.currentPositionMs = updatedCurrentPositionMs;
        return updatedCurrentPositionMs;
    }

    public final int getNextMediaItemIndex() {
        if (this.playerInfo.timeline.isEmpty()) {
            return -1;
        }
        PlayerInfo playerInfo = this.playerInfo;
        Timeline timeline = playerInfo.timeline;
        int currentMediaItemIndexInternal = getCurrentMediaItemIndexInternal(playerInfo);
        PlayerInfo playerInfo2 = this.playerInfo;
        int i = playerInfo2.repeatMode;
        if (i == 1) {
            i = 0;
        }
        return timeline.getNextWindowIndex(currentMediaItemIndexInternal, i, playerInfo2.shuffleModeEnabled);
    }

    public final Loader.LoadErrorAction getPeriodInfo(Timeline timeline, int i, long j) {
        if (timeline.isEmpty()) {
            return null;
        }
        Timeline.Window window = new Timeline.Window();
        Timeline.Period period = new Timeline.Period();
        if (i == -1 || i >= timeline.getWindowCount()) {
            i = timeline.getFirstWindowIndex(this.playerInfo.shuffleModeEnabled);
            j = Util.usToMs(timeline.getWindow(i, window, 0L).defaultPositionUs);
        }
        long msToUs = Util.msToUs(j);
        Log.checkIndex(i, timeline.getWindowCount());
        timeline.getWindow(i, window);
        if (msToUs == -9223372036854775807L) {
            msToUs = window.defaultPositionUs;
            if (msToUs == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = window.firstPeriodIndex;
        timeline.getPeriod(i2, period, false);
        while (i2 < window.lastPeriodIndex && period.positionInWindowUs != msToUs) {
            int i3 = i2 + 1;
            if (timeline.getPeriod(i3, period, false).positionInWindowUs > msToUs) {
                break;
            }
            i2 = i3;
        }
        timeline.getPeriod(i2, period, false);
        return new Loader.LoadErrorAction(msToUs - period.positionInWindowUs, i2);
    }

    public final int getPreviousMediaItemIndex() {
        if (this.playerInfo.timeline.isEmpty()) {
            return -1;
        }
        PlayerInfo playerInfo = this.playerInfo;
        Timeline timeline = playerInfo.timeline;
        int currentMediaItemIndexInternal = getCurrentMediaItemIndexInternal(playerInfo);
        PlayerInfo playerInfo2 = this.playerInfo;
        int i = playerInfo2.repeatMode;
        if (i == 1) {
            i = 0;
        }
        return timeline.getPreviousWindowIndex(currentMediaItemIndexInternal, i, playerInfo2.shuffleModeEnabled);
    }

    public final boolean isConnected() {
        return this.iSession != null;
    }

    public final boolean isPlayerCommandAvailable(int i) {
        if (this.intersectedPlayerCommands.contains(i)) {
            return true;
        }
        ErrorCode$EnumUnboxingLocalUtility.m(i, "Controller isn't allowed to call command= ", "MCImplBase");
        return false;
    }

    public final void moveMediaItemsInternal(int i, int i2, int i3) {
        int i4;
        int i5;
        Timeline timeline = this.playerInfo.timeline;
        int windowCount = timeline.getWindowCount();
        int min = Math.min(i2, windowCount);
        int i6 = min - i;
        int min2 = Math.min(i3, windowCount - i6);
        if (i >= windowCount || i == min || i == min2) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i7 = 0; i7 < windowCount; i7++) {
            arrayList.add(timeline.getWindow(i7, new Timeline.Window(), 0L));
        }
        Util.moveItems(arrayList, i, min, min2);
        rebuildPeriods(timeline, arrayList, arrayList2);
        Timeline.RemotableTimeline createMaskingTimeline = createMaskingTimeline(arrayList, arrayList2);
        if (createMaskingTimeline.isEmpty()) {
            return;
        }
        int currentMediaItemIndexInternal = getCurrentMediaItemIndexInternal(this.playerInfo);
        if (currentMediaItemIndexInternal >= i && currentMediaItemIndexInternal < min) {
            i5 = (currentMediaItemIndexInternal - i) + min2;
        } else {
            if (min > currentMediaItemIndexInternal || min2 <= currentMediaItemIndexInternal) {
                i4 = (min <= currentMediaItemIndexInternal || min2 > currentMediaItemIndexInternal) ? currentMediaItemIndexInternal : i6 + currentMediaItemIndexInternal;
                Timeline.Window window = new Timeline.Window();
                int i8 = this.playerInfo.sessionPositionInfo.positionInfo.periodIndex - timeline.getWindow(currentMediaItemIndexInternal, window, 0L).firstPeriodIndex;
                createMaskingTimeline.getWindow(i4, window, 0L);
                updatePlayerInfo(maskTimelineAndPositionInfo(this.playerInfo, createMaskingTimeline, i4, window.firstPeriodIndex + i8, getCurrentPosition(), getContentPosition(), 5), 0, null, null, null);
            }
            i5 = currentMediaItemIndexInternal - i6;
        }
        i4 = i5;
        Timeline.Window window2 = new Timeline.Window();
        int i82 = this.playerInfo.sessionPositionInfo.positionInfo.periodIndex - timeline.getWindow(currentMediaItemIndexInternal, window2, 0L).firstPeriodIndex;
        createMaskingTimeline.getWindow(i4, window2, 0L);
        updatePlayerInfo(maskTimelineAndPositionInfo(this.playerInfo, createMaskingTimeline, i4, window2.firstPeriodIndex + i82, getCurrentPosition(), getContentPosition(), 5), 0, null, null, null);
    }

    public final void notifyPlayerInfoListenersWithReasons(PlayerInfo playerInfo, final PlayerInfo playerInfo2, final Integer num, final Integer num2, final Integer num3, Integer num4) {
        ListenerSet listenerSet = this.listeners;
        if (num != null) {
            final int i = 0;
            listenerSet.queueEvent(0, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplBase$$ExternalSyntheticLambda60
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    Player.Listener listener = (Player.Listener) obj;
                    switch (i) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            PlayerInfo playerInfo3 = playerInfo2;
                            listener.onTimelineChanged(playerInfo3.timeline, num.intValue());
                            break;
                        case 1:
                            PlayerInfo playerInfo4 = playerInfo2;
                            listener.onPositionDiscontinuity(num.intValue(), playerInfo4.oldPositionInfo, playerInfo4.newPositionInfo);
                            break;
                        default:
                            listener.onPlayWhenReadyChanged(num.intValue(), playerInfo2.playWhenReady);
                            break;
                    }
                }
            });
        }
        if (num3 != null) {
            final int i2 = 1;
            listenerSet.queueEvent(11, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplBase$$ExternalSyntheticLambda60
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    Player.Listener listener = (Player.Listener) obj;
                    switch (i2) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            PlayerInfo playerInfo3 = playerInfo2;
                            listener.onTimelineChanged(playerInfo3.timeline, num3.intValue());
                            break;
                        case 1:
                            PlayerInfo playerInfo4 = playerInfo2;
                            listener.onPositionDiscontinuity(num3.intValue(), playerInfo4.oldPositionInfo, playerInfo4.newPositionInfo);
                            break;
                        default:
                            listener.onPlayWhenReadyChanged(num3.intValue(), playerInfo2.playWhenReady);
                            break;
                    }
                }
            });
        }
        MediaItem currentMediaItem = playerInfo2.getCurrentMediaItem();
        if (num4 != null) {
            listenerSet.queueEvent(1, new MediaSessionStub$$ExternalSyntheticLambda1(currentMediaItem, 10, num4));
        }
        PlaybackException playbackException = playerInfo.playerError;
        PlaybackException playbackException2 = playerInfo2.playerError;
        if (playbackException != playbackException2 && (playbackException == null || !playbackException.errorInfoEquals(playbackException2))) {
            listenerSet.queueEvent(10, new MediaControllerImplBase$$ExternalSyntheticLambda80(0, playbackException2));
            if (playbackException2 != null) {
                listenerSet.queueEvent(10, new MediaControllerImplBase$$ExternalSyntheticLambda80(2, playbackException2));
            }
        }
        if (!playerInfo.currentTracks.equals(playerInfo2.currentTracks)) {
            final int i3 = 17;
            listenerSet.queueEvent(2, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplBase$$ExternalSyntheticLambda61
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    Player.Listener listener = (Player.Listener) obj;
                    switch (i3) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            listener.onPlaybackSuppressionReasonChanged(playerInfo2.playbackSuppressionReason);
                            break;
                        case 1:
                            listener.onIsPlayingChanged(playerInfo2.isPlaying);
                            break;
                        case 2:
                            listener.onPlaybackParametersChanged(playerInfo2.playbackParameters);
                            break;
                        case 3:
                            listener.onRepeatModeChanged(playerInfo2.repeatMode);
                            break;
                        case 4:
                            listener.onShuffleModeEnabledChanged(playerInfo2.shuffleModeEnabled);
                            break;
                        case OffsetKt.Right /* 5 */:
                            listener.onPlaylistMetadataChanged(playerInfo2.playlistMetadata);
                            break;
                        case OffsetKt.End /* 6 */:
                            listener.onVolumeChanged(playerInfo2.volume);
                            break;
                        case 7:
                            listener.onAudioAttributesChanged(playerInfo2.audioAttributes);
                            break;
                        case 8:
                            listener.onCues(playerInfo2.cueGroup.cues);
                            break;
                        case OffsetKt.Start /* 9 */:
                            listener.onCues(playerInfo2.cueGroup);
                            break;
                        case OffsetKt.Left /* 10 */:
                            listener.onDeviceInfoChanged(playerInfo2.deviceInfo);
                            break;
                        case 11:
                            PlayerInfo playerInfo3 = playerInfo2;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 12:
                            listener.onVideoSizeChanged(playerInfo2.videoSize);
                            break;
                        case 13:
                            listener.onSeekBackIncrementChanged(playerInfo2.seekBackIncrementMs);
                            break;
                        case 14:
                            listener.onSeekForwardIncrementChanged(playerInfo2.seekForwardIncrementMs);
                            break;
                        case OffsetKt.Horizontal /* 15 */:
                            listener.onMaxSeekToPreviousPositionChanged(playerInfo2.maxSeekToPreviousPositionMs);
                            break;
                        case 16:
                            listener.onTrackSelectionParametersChanged(playerInfo2.trackSelectionParameters);
                            break;
                        case 17:
                            listener.onTracksChanged(playerInfo2.currentTracks);
                            break;
                        case 18:
                            listener.onMediaMetadataChanged(playerInfo2.mediaMetadata);
                            break;
                        case 19:
                            listener.onIsLoadingChanged(playerInfo2.isLoading);
                            break;
                        default:
                            listener.onPlaybackStateChanged(playerInfo2.playbackState);
                            break;
                    }
                }
            });
        }
        if (!playerInfo.mediaMetadata.equals(playerInfo2.mediaMetadata)) {
            final int i4 = 18;
            listenerSet.queueEvent(14, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplBase$$ExternalSyntheticLambda61
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    Player.Listener listener = (Player.Listener) obj;
                    switch (i4) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            listener.onPlaybackSuppressionReasonChanged(playerInfo2.playbackSuppressionReason);
                            break;
                        case 1:
                            listener.onIsPlayingChanged(playerInfo2.isPlaying);
                            break;
                        case 2:
                            listener.onPlaybackParametersChanged(playerInfo2.playbackParameters);
                            break;
                        case 3:
                            listener.onRepeatModeChanged(playerInfo2.repeatMode);
                            break;
                        case 4:
                            listener.onShuffleModeEnabledChanged(playerInfo2.shuffleModeEnabled);
                            break;
                        case OffsetKt.Right /* 5 */:
                            listener.onPlaylistMetadataChanged(playerInfo2.playlistMetadata);
                            break;
                        case OffsetKt.End /* 6 */:
                            listener.onVolumeChanged(playerInfo2.volume);
                            break;
                        case 7:
                            listener.onAudioAttributesChanged(playerInfo2.audioAttributes);
                            break;
                        case 8:
                            listener.onCues(playerInfo2.cueGroup.cues);
                            break;
                        case OffsetKt.Start /* 9 */:
                            listener.onCues(playerInfo2.cueGroup);
                            break;
                        case OffsetKt.Left /* 10 */:
                            listener.onDeviceInfoChanged(playerInfo2.deviceInfo);
                            break;
                        case 11:
                            PlayerInfo playerInfo3 = playerInfo2;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 12:
                            listener.onVideoSizeChanged(playerInfo2.videoSize);
                            break;
                        case 13:
                            listener.onSeekBackIncrementChanged(playerInfo2.seekBackIncrementMs);
                            break;
                        case 14:
                            listener.onSeekForwardIncrementChanged(playerInfo2.seekForwardIncrementMs);
                            break;
                        case OffsetKt.Horizontal /* 15 */:
                            listener.onMaxSeekToPreviousPositionChanged(playerInfo2.maxSeekToPreviousPositionMs);
                            break;
                        case 16:
                            listener.onTrackSelectionParametersChanged(playerInfo2.trackSelectionParameters);
                            break;
                        case 17:
                            listener.onTracksChanged(playerInfo2.currentTracks);
                            break;
                        case 18:
                            listener.onMediaMetadataChanged(playerInfo2.mediaMetadata);
                            break;
                        case 19:
                            listener.onIsLoadingChanged(playerInfo2.isLoading);
                            break;
                        default:
                            listener.onPlaybackStateChanged(playerInfo2.playbackState);
                            break;
                    }
                }
            });
        }
        if (playerInfo.isLoading != playerInfo2.isLoading) {
            final int i5 = 19;
            listenerSet.queueEvent(3, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplBase$$ExternalSyntheticLambda61
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    Player.Listener listener = (Player.Listener) obj;
                    switch (i5) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            listener.onPlaybackSuppressionReasonChanged(playerInfo2.playbackSuppressionReason);
                            break;
                        case 1:
                            listener.onIsPlayingChanged(playerInfo2.isPlaying);
                            break;
                        case 2:
                            listener.onPlaybackParametersChanged(playerInfo2.playbackParameters);
                            break;
                        case 3:
                            listener.onRepeatModeChanged(playerInfo2.repeatMode);
                            break;
                        case 4:
                            listener.onShuffleModeEnabledChanged(playerInfo2.shuffleModeEnabled);
                            break;
                        case OffsetKt.Right /* 5 */:
                            listener.onPlaylistMetadataChanged(playerInfo2.playlistMetadata);
                            break;
                        case OffsetKt.End /* 6 */:
                            listener.onVolumeChanged(playerInfo2.volume);
                            break;
                        case 7:
                            listener.onAudioAttributesChanged(playerInfo2.audioAttributes);
                            break;
                        case 8:
                            listener.onCues(playerInfo2.cueGroup.cues);
                            break;
                        case OffsetKt.Start /* 9 */:
                            listener.onCues(playerInfo2.cueGroup);
                            break;
                        case OffsetKt.Left /* 10 */:
                            listener.onDeviceInfoChanged(playerInfo2.deviceInfo);
                            break;
                        case 11:
                            PlayerInfo playerInfo3 = playerInfo2;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 12:
                            listener.onVideoSizeChanged(playerInfo2.videoSize);
                            break;
                        case 13:
                            listener.onSeekBackIncrementChanged(playerInfo2.seekBackIncrementMs);
                            break;
                        case 14:
                            listener.onSeekForwardIncrementChanged(playerInfo2.seekForwardIncrementMs);
                            break;
                        case OffsetKt.Horizontal /* 15 */:
                            listener.onMaxSeekToPreviousPositionChanged(playerInfo2.maxSeekToPreviousPositionMs);
                            break;
                        case 16:
                            listener.onTrackSelectionParametersChanged(playerInfo2.trackSelectionParameters);
                            break;
                        case 17:
                            listener.onTracksChanged(playerInfo2.currentTracks);
                            break;
                        case 18:
                            listener.onMediaMetadataChanged(playerInfo2.mediaMetadata);
                            break;
                        case 19:
                            listener.onIsLoadingChanged(playerInfo2.isLoading);
                            break;
                        default:
                            listener.onPlaybackStateChanged(playerInfo2.playbackState);
                            break;
                    }
                }
            });
        }
        if (playerInfo.playbackState != playerInfo2.playbackState) {
            final int i6 = 20;
            listenerSet.queueEvent(4, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplBase$$ExternalSyntheticLambda61
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    Player.Listener listener = (Player.Listener) obj;
                    switch (i6) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            listener.onPlaybackSuppressionReasonChanged(playerInfo2.playbackSuppressionReason);
                            break;
                        case 1:
                            listener.onIsPlayingChanged(playerInfo2.isPlaying);
                            break;
                        case 2:
                            listener.onPlaybackParametersChanged(playerInfo2.playbackParameters);
                            break;
                        case 3:
                            listener.onRepeatModeChanged(playerInfo2.repeatMode);
                            break;
                        case 4:
                            listener.onShuffleModeEnabledChanged(playerInfo2.shuffleModeEnabled);
                            break;
                        case OffsetKt.Right /* 5 */:
                            listener.onPlaylistMetadataChanged(playerInfo2.playlistMetadata);
                            break;
                        case OffsetKt.End /* 6 */:
                            listener.onVolumeChanged(playerInfo2.volume);
                            break;
                        case 7:
                            listener.onAudioAttributesChanged(playerInfo2.audioAttributes);
                            break;
                        case 8:
                            listener.onCues(playerInfo2.cueGroup.cues);
                            break;
                        case OffsetKt.Start /* 9 */:
                            listener.onCues(playerInfo2.cueGroup);
                            break;
                        case OffsetKt.Left /* 10 */:
                            listener.onDeviceInfoChanged(playerInfo2.deviceInfo);
                            break;
                        case 11:
                            PlayerInfo playerInfo3 = playerInfo2;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 12:
                            listener.onVideoSizeChanged(playerInfo2.videoSize);
                            break;
                        case 13:
                            listener.onSeekBackIncrementChanged(playerInfo2.seekBackIncrementMs);
                            break;
                        case 14:
                            listener.onSeekForwardIncrementChanged(playerInfo2.seekForwardIncrementMs);
                            break;
                        case OffsetKt.Horizontal /* 15 */:
                            listener.onMaxSeekToPreviousPositionChanged(playerInfo2.maxSeekToPreviousPositionMs);
                            break;
                        case 16:
                            listener.onTrackSelectionParametersChanged(playerInfo2.trackSelectionParameters);
                            break;
                        case 17:
                            listener.onTracksChanged(playerInfo2.currentTracks);
                            break;
                        case 18:
                            listener.onMediaMetadataChanged(playerInfo2.mediaMetadata);
                            break;
                        case 19:
                            listener.onIsLoadingChanged(playerInfo2.isLoading);
                            break;
                        default:
                            listener.onPlaybackStateChanged(playerInfo2.playbackState);
                            break;
                    }
                }
            });
        }
        if (num2 != null) {
            final int i7 = 2;
            listenerSet.queueEvent(5, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplBase$$ExternalSyntheticLambda60
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    Player.Listener listener = (Player.Listener) obj;
                    switch (i7) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            PlayerInfo playerInfo3 = playerInfo2;
                            listener.onTimelineChanged(playerInfo3.timeline, num2.intValue());
                            break;
                        case 1:
                            PlayerInfo playerInfo4 = playerInfo2;
                            listener.onPositionDiscontinuity(num2.intValue(), playerInfo4.oldPositionInfo, playerInfo4.newPositionInfo);
                            break;
                        default:
                            listener.onPlayWhenReadyChanged(num2.intValue(), playerInfo2.playWhenReady);
                            break;
                    }
                }
            });
        }
        if (playerInfo.playbackSuppressionReason != playerInfo2.playbackSuppressionReason) {
            final int i8 = 0;
            listenerSet.queueEvent(6, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplBase$$ExternalSyntheticLambda61
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    Player.Listener listener = (Player.Listener) obj;
                    switch (i8) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            listener.onPlaybackSuppressionReasonChanged(playerInfo2.playbackSuppressionReason);
                            break;
                        case 1:
                            listener.onIsPlayingChanged(playerInfo2.isPlaying);
                            break;
                        case 2:
                            listener.onPlaybackParametersChanged(playerInfo2.playbackParameters);
                            break;
                        case 3:
                            listener.onRepeatModeChanged(playerInfo2.repeatMode);
                            break;
                        case 4:
                            listener.onShuffleModeEnabledChanged(playerInfo2.shuffleModeEnabled);
                            break;
                        case OffsetKt.Right /* 5 */:
                            listener.onPlaylistMetadataChanged(playerInfo2.playlistMetadata);
                            break;
                        case OffsetKt.End /* 6 */:
                            listener.onVolumeChanged(playerInfo2.volume);
                            break;
                        case 7:
                            listener.onAudioAttributesChanged(playerInfo2.audioAttributes);
                            break;
                        case 8:
                            listener.onCues(playerInfo2.cueGroup.cues);
                            break;
                        case OffsetKt.Start /* 9 */:
                            listener.onCues(playerInfo2.cueGroup);
                            break;
                        case OffsetKt.Left /* 10 */:
                            listener.onDeviceInfoChanged(playerInfo2.deviceInfo);
                            break;
                        case 11:
                            PlayerInfo playerInfo3 = playerInfo2;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 12:
                            listener.onVideoSizeChanged(playerInfo2.videoSize);
                            break;
                        case 13:
                            listener.onSeekBackIncrementChanged(playerInfo2.seekBackIncrementMs);
                            break;
                        case 14:
                            listener.onSeekForwardIncrementChanged(playerInfo2.seekForwardIncrementMs);
                            break;
                        case OffsetKt.Horizontal /* 15 */:
                            listener.onMaxSeekToPreviousPositionChanged(playerInfo2.maxSeekToPreviousPositionMs);
                            break;
                        case 16:
                            listener.onTrackSelectionParametersChanged(playerInfo2.trackSelectionParameters);
                            break;
                        case 17:
                            listener.onTracksChanged(playerInfo2.currentTracks);
                            break;
                        case 18:
                            listener.onMediaMetadataChanged(playerInfo2.mediaMetadata);
                            break;
                        case 19:
                            listener.onIsLoadingChanged(playerInfo2.isLoading);
                            break;
                        default:
                            listener.onPlaybackStateChanged(playerInfo2.playbackState);
                            break;
                    }
                }
            });
        }
        if (playerInfo.isPlaying != playerInfo2.isPlaying) {
            final int i9 = 1;
            listenerSet.queueEvent(7, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplBase$$ExternalSyntheticLambda61
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    Player.Listener listener = (Player.Listener) obj;
                    switch (i9) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            listener.onPlaybackSuppressionReasonChanged(playerInfo2.playbackSuppressionReason);
                            break;
                        case 1:
                            listener.onIsPlayingChanged(playerInfo2.isPlaying);
                            break;
                        case 2:
                            listener.onPlaybackParametersChanged(playerInfo2.playbackParameters);
                            break;
                        case 3:
                            listener.onRepeatModeChanged(playerInfo2.repeatMode);
                            break;
                        case 4:
                            listener.onShuffleModeEnabledChanged(playerInfo2.shuffleModeEnabled);
                            break;
                        case OffsetKt.Right /* 5 */:
                            listener.onPlaylistMetadataChanged(playerInfo2.playlistMetadata);
                            break;
                        case OffsetKt.End /* 6 */:
                            listener.onVolumeChanged(playerInfo2.volume);
                            break;
                        case 7:
                            listener.onAudioAttributesChanged(playerInfo2.audioAttributes);
                            break;
                        case 8:
                            listener.onCues(playerInfo2.cueGroup.cues);
                            break;
                        case OffsetKt.Start /* 9 */:
                            listener.onCues(playerInfo2.cueGroup);
                            break;
                        case OffsetKt.Left /* 10 */:
                            listener.onDeviceInfoChanged(playerInfo2.deviceInfo);
                            break;
                        case 11:
                            PlayerInfo playerInfo3 = playerInfo2;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 12:
                            listener.onVideoSizeChanged(playerInfo2.videoSize);
                            break;
                        case 13:
                            listener.onSeekBackIncrementChanged(playerInfo2.seekBackIncrementMs);
                            break;
                        case 14:
                            listener.onSeekForwardIncrementChanged(playerInfo2.seekForwardIncrementMs);
                            break;
                        case OffsetKt.Horizontal /* 15 */:
                            listener.onMaxSeekToPreviousPositionChanged(playerInfo2.maxSeekToPreviousPositionMs);
                            break;
                        case 16:
                            listener.onTrackSelectionParametersChanged(playerInfo2.trackSelectionParameters);
                            break;
                        case 17:
                            listener.onTracksChanged(playerInfo2.currentTracks);
                            break;
                        case 18:
                            listener.onMediaMetadataChanged(playerInfo2.mediaMetadata);
                            break;
                        case 19:
                            listener.onIsLoadingChanged(playerInfo2.isLoading);
                            break;
                        default:
                            listener.onPlaybackStateChanged(playerInfo2.playbackState);
                            break;
                    }
                }
            });
        }
        if (!playerInfo.playbackParameters.equals(playerInfo2.playbackParameters)) {
            final int i10 = 2;
            listenerSet.queueEvent(12, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplBase$$ExternalSyntheticLambda61
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    Player.Listener listener = (Player.Listener) obj;
                    switch (i10) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            listener.onPlaybackSuppressionReasonChanged(playerInfo2.playbackSuppressionReason);
                            break;
                        case 1:
                            listener.onIsPlayingChanged(playerInfo2.isPlaying);
                            break;
                        case 2:
                            listener.onPlaybackParametersChanged(playerInfo2.playbackParameters);
                            break;
                        case 3:
                            listener.onRepeatModeChanged(playerInfo2.repeatMode);
                            break;
                        case 4:
                            listener.onShuffleModeEnabledChanged(playerInfo2.shuffleModeEnabled);
                            break;
                        case OffsetKt.Right /* 5 */:
                            listener.onPlaylistMetadataChanged(playerInfo2.playlistMetadata);
                            break;
                        case OffsetKt.End /* 6 */:
                            listener.onVolumeChanged(playerInfo2.volume);
                            break;
                        case 7:
                            listener.onAudioAttributesChanged(playerInfo2.audioAttributes);
                            break;
                        case 8:
                            listener.onCues(playerInfo2.cueGroup.cues);
                            break;
                        case OffsetKt.Start /* 9 */:
                            listener.onCues(playerInfo2.cueGroup);
                            break;
                        case OffsetKt.Left /* 10 */:
                            listener.onDeviceInfoChanged(playerInfo2.deviceInfo);
                            break;
                        case 11:
                            PlayerInfo playerInfo3 = playerInfo2;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 12:
                            listener.onVideoSizeChanged(playerInfo2.videoSize);
                            break;
                        case 13:
                            listener.onSeekBackIncrementChanged(playerInfo2.seekBackIncrementMs);
                            break;
                        case 14:
                            listener.onSeekForwardIncrementChanged(playerInfo2.seekForwardIncrementMs);
                            break;
                        case OffsetKt.Horizontal /* 15 */:
                            listener.onMaxSeekToPreviousPositionChanged(playerInfo2.maxSeekToPreviousPositionMs);
                            break;
                        case 16:
                            listener.onTrackSelectionParametersChanged(playerInfo2.trackSelectionParameters);
                            break;
                        case 17:
                            listener.onTracksChanged(playerInfo2.currentTracks);
                            break;
                        case 18:
                            listener.onMediaMetadataChanged(playerInfo2.mediaMetadata);
                            break;
                        case 19:
                            listener.onIsLoadingChanged(playerInfo2.isLoading);
                            break;
                        default:
                            listener.onPlaybackStateChanged(playerInfo2.playbackState);
                            break;
                    }
                }
            });
        }
        if (playerInfo.repeatMode != playerInfo2.repeatMode) {
            final int i11 = 3;
            listenerSet.queueEvent(8, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplBase$$ExternalSyntheticLambda61
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    Player.Listener listener = (Player.Listener) obj;
                    switch (i11) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            listener.onPlaybackSuppressionReasonChanged(playerInfo2.playbackSuppressionReason);
                            break;
                        case 1:
                            listener.onIsPlayingChanged(playerInfo2.isPlaying);
                            break;
                        case 2:
                            listener.onPlaybackParametersChanged(playerInfo2.playbackParameters);
                            break;
                        case 3:
                            listener.onRepeatModeChanged(playerInfo2.repeatMode);
                            break;
                        case 4:
                            listener.onShuffleModeEnabledChanged(playerInfo2.shuffleModeEnabled);
                            break;
                        case OffsetKt.Right /* 5 */:
                            listener.onPlaylistMetadataChanged(playerInfo2.playlistMetadata);
                            break;
                        case OffsetKt.End /* 6 */:
                            listener.onVolumeChanged(playerInfo2.volume);
                            break;
                        case 7:
                            listener.onAudioAttributesChanged(playerInfo2.audioAttributes);
                            break;
                        case 8:
                            listener.onCues(playerInfo2.cueGroup.cues);
                            break;
                        case OffsetKt.Start /* 9 */:
                            listener.onCues(playerInfo2.cueGroup);
                            break;
                        case OffsetKt.Left /* 10 */:
                            listener.onDeviceInfoChanged(playerInfo2.deviceInfo);
                            break;
                        case 11:
                            PlayerInfo playerInfo3 = playerInfo2;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 12:
                            listener.onVideoSizeChanged(playerInfo2.videoSize);
                            break;
                        case 13:
                            listener.onSeekBackIncrementChanged(playerInfo2.seekBackIncrementMs);
                            break;
                        case 14:
                            listener.onSeekForwardIncrementChanged(playerInfo2.seekForwardIncrementMs);
                            break;
                        case OffsetKt.Horizontal /* 15 */:
                            listener.onMaxSeekToPreviousPositionChanged(playerInfo2.maxSeekToPreviousPositionMs);
                            break;
                        case 16:
                            listener.onTrackSelectionParametersChanged(playerInfo2.trackSelectionParameters);
                            break;
                        case 17:
                            listener.onTracksChanged(playerInfo2.currentTracks);
                            break;
                        case 18:
                            listener.onMediaMetadataChanged(playerInfo2.mediaMetadata);
                            break;
                        case 19:
                            listener.onIsLoadingChanged(playerInfo2.isLoading);
                            break;
                        default:
                            listener.onPlaybackStateChanged(playerInfo2.playbackState);
                            break;
                    }
                }
            });
        }
        if (playerInfo.shuffleModeEnabled != playerInfo2.shuffleModeEnabled) {
            final int i12 = 4;
            listenerSet.queueEvent(9, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplBase$$ExternalSyntheticLambda61
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    Player.Listener listener = (Player.Listener) obj;
                    switch (i12) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            listener.onPlaybackSuppressionReasonChanged(playerInfo2.playbackSuppressionReason);
                            break;
                        case 1:
                            listener.onIsPlayingChanged(playerInfo2.isPlaying);
                            break;
                        case 2:
                            listener.onPlaybackParametersChanged(playerInfo2.playbackParameters);
                            break;
                        case 3:
                            listener.onRepeatModeChanged(playerInfo2.repeatMode);
                            break;
                        case 4:
                            listener.onShuffleModeEnabledChanged(playerInfo2.shuffleModeEnabled);
                            break;
                        case OffsetKt.Right /* 5 */:
                            listener.onPlaylistMetadataChanged(playerInfo2.playlistMetadata);
                            break;
                        case OffsetKt.End /* 6 */:
                            listener.onVolumeChanged(playerInfo2.volume);
                            break;
                        case 7:
                            listener.onAudioAttributesChanged(playerInfo2.audioAttributes);
                            break;
                        case 8:
                            listener.onCues(playerInfo2.cueGroup.cues);
                            break;
                        case OffsetKt.Start /* 9 */:
                            listener.onCues(playerInfo2.cueGroup);
                            break;
                        case OffsetKt.Left /* 10 */:
                            listener.onDeviceInfoChanged(playerInfo2.deviceInfo);
                            break;
                        case 11:
                            PlayerInfo playerInfo3 = playerInfo2;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 12:
                            listener.onVideoSizeChanged(playerInfo2.videoSize);
                            break;
                        case 13:
                            listener.onSeekBackIncrementChanged(playerInfo2.seekBackIncrementMs);
                            break;
                        case 14:
                            listener.onSeekForwardIncrementChanged(playerInfo2.seekForwardIncrementMs);
                            break;
                        case OffsetKt.Horizontal /* 15 */:
                            listener.onMaxSeekToPreviousPositionChanged(playerInfo2.maxSeekToPreviousPositionMs);
                            break;
                        case 16:
                            listener.onTrackSelectionParametersChanged(playerInfo2.trackSelectionParameters);
                            break;
                        case 17:
                            listener.onTracksChanged(playerInfo2.currentTracks);
                            break;
                        case 18:
                            listener.onMediaMetadataChanged(playerInfo2.mediaMetadata);
                            break;
                        case 19:
                            listener.onIsLoadingChanged(playerInfo2.isLoading);
                            break;
                        default:
                            listener.onPlaybackStateChanged(playerInfo2.playbackState);
                            break;
                    }
                }
            });
        }
        if (!playerInfo.playlistMetadata.equals(playerInfo2.playlistMetadata)) {
            final int i13 = 5;
            listenerSet.queueEvent(15, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplBase$$ExternalSyntheticLambda61
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    Player.Listener listener = (Player.Listener) obj;
                    switch (i13) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            listener.onPlaybackSuppressionReasonChanged(playerInfo2.playbackSuppressionReason);
                            break;
                        case 1:
                            listener.onIsPlayingChanged(playerInfo2.isPlaying);
                            break;
                        case 2:
                            listener.onPlaybackParametersChanged(playerInfo2.playbackParameters);
                            break;
                        case 3:
                            listener.onRepeatModeChanged(playerInfo2.repeatMode);
                            break;
                        case 4:
                            listener.onShuffleModeEnabledChanged(playerInfo2.shuffleModeEnabled);
                            break;
                        case OffsetKt.Right /* 5 */:
                            listener.onPlaylistMetadataChanged(playerInfo2.playlistMetadata);
                            break;
                        case OffsetKt.End /* 6 */:
                            listener.onVolumeChanged(playerInfo2.volume);
                            break;
                        case 7:
                            listener.onAudioAttributesChanged(playerInfo2.audioAttributes);
                            break;
                        case 8:
                            listener.onCues(playerInfo2.cueGroup.cues);
                            break;
                        case OffsetKt.Start /* 9 */:
                            listener.onCues(playerInfo2.cueGroup);
                            break;
                        case OffsetKt.Left /* 10 */:
                            listener.onDeviceInfoChanged(playerInfo2.deviceInfo);
                            break;
                        case 11:
                            PlayerInfo playerInfo3 = playerInfo2;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 12:
                            listener.onVideoSizeChanged(playerInfo2.videoSize);
                            break;
                        case 13:
                            listener.onSeekBackIncrementChanged(playerInfo2.seekBackIncrementMs);
                            break;
                        case 14:
                            listener.onSeekForwardIncrementChanged(playerInfo2.seekForwardIncrementMs);
                            break;
                        case OffsetKt.Horizontal /* 15 */:
                            listener.onMaxSeekToPreviousPositionChanged(playerInfo2.maxSeekToPreviousPositionMs);
                            break;
                        case 16:
                            listener.onTrackSelectionParametersChanged(playerInfo2.trackSelectionParameters);
                            break;
                        case 17:
                            listener.onTracksChanged(playerInfo2.currentTracks);
                            break;
                        case 18:
                            listener.onMediaMetadataChanged(playerInfo2.mediaMetadata);
                            break;
                        case 19:
                            listener.onIsLoadingChanged(playerInfo2.isLoading);
                            break;
                        default:
                            listener.onPlaybackStateChanged(playerInfo2.playbackState);
                            break;
                    }
                }
            });
        }
        if (playerInfo.volume != playerInfo2.volume) {
            final int i14 = 6;
            listenerSet.queueEvent(22, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplBase$$ExternalSyntheticLambda61
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    Player.Listener listener = (Player.Listener) obj;
                    switch (i14) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            listener.onPlaybackSuppressionReasonChanged(playerInfo2.playbackSuppressionReason);
                            break;
                        case 1:
                            listener.onIsPlayingChanged(playerInfo2.isPlaying);
                            break;
                        case 2:
                            listener.onPlaybackParametersChanged(playerInfo2.playbackParameters);
                            break;
                        case 3:
                            listener.onRepeatModeChanged(playerInfo2.repeatMode);
                            break;
                        case 4:
                            listener.onShuffleModeEnabledChanged(playerInfo2.shuffleModeEnabled);
                            break;
                        case OffsetKt.Right /* 5 */:
                            listener.onPlaylistMetadataChanged(playerInfo2.playlistMetadata);
                            break;
                        case OffsetKt.End /* 6 */:
                            listener.onVolumeChanged(playerInfo2.volume);
                            break;
                        case 7:
                            listener.onAudioAttributesChanged(playerInfo2.audioAttributes);
                            break;
                        case 8:
                            listener.onCues(playerInfo2.cueGroup.cues);
                            break;
                        case OffsetKt.Start /* 9 */:
                            listener.onCues(playerInfo2.cueGroup);
                            break;
                        case OffsetKt.Left /* 10 */:
                            listener.onDeviceInfoChanged(playerInfo2.deviceInfo);
                            break;
                        case 11:
                            PlayerInfo playerInfo3 = playerInfo2;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 12:
                            listener.onVideoSizeChanged(playerInfo2.videoSize);
                            break;
                        case 13:
                            listener.onSeekBackIncrementChanged(playerInfo2.seekBackIncrementMs);
                            break;
                        case 14:
                            listener.onSeekForwardIncrementChanged(playerInfo2.seekForwardIncrementMs);
                            break;
                        case OffsetKt.Horizontal /* 15 */:
                            listener.onMaxSeekToPreviousPositionChanged(playerInfo2.maxSeekToPreviousPositionMs);
                            break;
                        case 16:
                            listener.onTrackSelectionParametersChanged(playerInfo2.trackSelectionParameters);
                            break;
                        case 17:
                            listener.onTracksChanged(playerInfo2.currentTracks);
                            break;
                        case 18:
                            listener.onMediaMetadataChanged(playerInfo2.mediaMetadata);
                            break;
                        case 19:
                            listener.onIsLoadingChanged(playerInfo2.isLoading);
                            break;
                        default:
                            listener.onPlaybackStateChanged(playerInfo2.playbackState);
                            break;
                    }
                }
            });
        }
        if (!playerInfo.audioAttributes.equals(playerInfo2.audioAttributes)) {
            final int i15 = 7;
            listenerSet.queueEvent(20, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplBase$$ExternalSyntheticLambda61
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    Player.Listener listener = (Player.Listener) obj;
                    switch (i15) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            listener.onPlaybackSuppressionReasonChanged(playerInfo2.playbackSuppressionReason);
                            break;
                        case 1:
                            listener.onIsPlayingChanged(playerInfo2.isPlaying);
                            break;
                        case 2:
                            listener.onPlaybackParametersChanged(playerInfo2.playbackParameters);
                            break;
                        case 3:
                            listener.onRepeatModeChanged(playerInfo2.repeatMode);
                            break;
                        case 4:
                            listener.onShuffleModeEnabledChanged(playerInfo2.shuffleModeEnabled);
                            break;
                        case OffsetKt.Right /* 5 */:
                            listener.onPlaylistMetadataChanged(playerInfo2.playlistMetadata);
                            break;
                        case OffsetKt.End /* 6 */:
                            listener.onVolumeChanged(playerInfo2.volume);
                            break;
                        case 7:
                            listener.onAudioAttributesChanged(playerInfo2.audioAttributes);
                            break;
                        case 8:
                            listener.onCues(playerInfo2.cueGroup.cues);
                            break;
                        case OffsetKt.Start /* 9 */:
                            listener.onCues(playerInfo2.cueGroup);
                            break;
                        case OffsetKt.Left /* 10 */:
                            listener.onDeviceInfoChanged(playerInfo2.deviceInfo);
                            break;
                        case 11:
                            PlayerInfo playerInfo3 = playerInfo2;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 12:
                            listener.onVideoSizeChanged(playerInfo2.videoSize);
                            break;
                        case 13:
                            listener.onSeekBackIncrementChanged(playerInfo2.seekBackIncrementMs);
                            break;
                        case 14:
                            listener.onSeekForwardIncrementChanged(playerInfo2.seekForwardIncrementMs);
                            break;
                        case OffsetKt.Horizontal /* 15 */:
                            listener.onMaxSeekToPreviousPositionChanged(playerInfo2.maxSeekToPreviousPositionMs);
                            break;
                        case 16:
                            listener.onTrackSelectionParametersChanged(playerInfo2.trackSelectionParameters);
                            break;
                        case 17:
                            listener.onTracksChanged(playerInfo2.currentTracks);
                            break;
                        case 18:
                            listener.onMediaMetadataChanged(playerInfo2.mediaMetadata);
                            break;
                        case 19:
                            listener.onIsLoadingChanged(playerInfo2.isLoading);
                            break;
                        default:
                            listener.onPlaybackStateChanged(playerInfo2.playbackState);
                            break;
                    }
                }
            });
        }
        if (!playerInfo.cueGroup.cues.equals(playerInfo2.cueGroup.cues)) {
            final int i16 = 8;
            listenerSet.queueEvent(27, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplBase$$ExternalSyntheticLambda61
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    Player.Listener listener = (Player.Listener) obj;
                    switch (i16) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            listener.onPlaybackSuppressionReasonChanged(playerInfo2.playbackSuppressionReason);
                            break;
                        case 1:
                            listener.onIsPlayingChanged(playerInfo2.isPlaying);
                            break;
                        case 2:
                            listener.onPlaybackParametersChanged(playerInfo2.playbackParameters);
                            break;
                        case 3:
                            listener.onRepeatModeChanged(playerInfo2.repeatMode);
                            break;
                        case 4:
                            listener.onShuffleModeEnabledChanged(playerInfo2.shuffleModeEnabled);
                            break;
                        case OffsetKt.Right /* 5 */:
                            listener.onPlaylistMetadataChanged(playerInfo2.playlistMetadata);
                            break;
                        case OffsetKt.End /* 6 */:
                            listener.onVolumeChanged(playerInfo2.volume);
                            break;
                        case 7:
                            listener.onAudioAttributesChanged(playerInfo2.audioAttributes);
                            break;
                        case 8:
                            listener.onCues(playerInfo2.cueGroup.cues);
                            break;
                        case OffsetKt.Start /* 9 */:
                            listener.onCues(playerInfo2.cueGroup);
                            break;
                        case OffsetKt.Left /* 10 */:
                            listener.onDeviceInfoChanged(playerInfo2.deviceInfo);
                            break;
                        case 11:
                            PlayerInfo playerInfo3 = playerInfo2;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 12:
                            listener.onVideoSizeChanged(playerInfo2.videoSize);
                            break;
                        case 13:
                            listener.onSeekBackIncrementChanged(playerInfo2.seekBackIncrementMs);
                            break;
                        case 14:
                            listener.onSeekForwardIncrementChanged(playerInfo2.seekForwardIncrementMs);
                            break;
                        case OffsetKt.Horizontal /* 15 */:
                            listener.onMaxSeekToPreviousPositionChanged(playerInfo2.maxSeekToPreviousPositionMs);
                            break;
                        case 16:
                            listener.onTrackSelectionParametersChanged(playerInfo2.trackSelectionParameters);
                            break;
                        case 17:
                            listener.onTracksChanged(playerInfo2.currentTracks);
                            break;
                        case 18:
                            listener.onMediaMetadataChanged(playerInfo2.mediaMetadata);
                            break;
                        case 19:
                            listener.onIsLoadingChanged(playerInfo2.isLoading);
                            break;
                        default:
                            listener.onPlaybackStateChanged(playerInfo2.playbackState);
                            break;
                    }
                }
            });
            final int i17 = 9;
            listenerSet.queueEvent(27, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplBase$$ExternalSyntheticLambda61
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    Player.Listener listener = (Player.Listener) obj;
                    switch (i17) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            listener.onPlaybackSuppressionReasonChanged(playerInfo2.playbackSuppressionReason);
                            break;
                        case 1:
                            listener.onIsPlayingChanged(playerInfo2.isPlaying);
                            break;
                        case 2:
                            listener.onPlaybackParametersChanged(playerInfo2.playbackParameters);
                            break;
                        case 3:
                            listener.onRepeatModeChanged(playerInfo2.repeatMode);
                            break;
                        case 4:
                            listener.onShuffleModeEnabledChanged(playerInfo2.shuffleModeEnabled);
                            break;
                        case OffsetKt.Right /* 5 */:
                            listener.onPlaylistMetadataChanged(playerInfo2.playlistMetadata);
                            break;
                        case OffsetKt.End /* 6 */:
                            listener.onVolumeChanged(playerInfo2.volume);
                            break;
                        case 7:
                            listener.onAudioAttributesChanged(playerInfo2.audioAttributes);
                            break;
                        case 8:
                            listener.onCues(playerInfo2.cueGroup.cues);
                            break;
                        case OffsetKt.Start /* 9 */:
                            listener.onCues(playerInfo2.cueGroup);
                            break;
                        case OffsetKt.Left /* 10 */:
                            listener.onDeviceInfoChanged(playerInfo2.deviceInfo);
                            break;
                        case 11:
                            PlayerInfo playerInfo3 = playerInfo2;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 12:
                            listener.onVideoSizeChanged(playerInfo2.videoSize);
                            break;
                        case 13:
                            listener.onSeekBackIncrementChanged(playerInfo2.seekBackIncrementMs);
                            break;
                        case 14:
                            listener.onSeekForwardIncrementChanged(playerInfo2.seekForwardIncrementMs);
                            break;
                        case OffsetKt.Horizontal /* 15 */:
                            listener.onMaxSeekToPreviousPositionChanged(playerInfo2.maxSeekToPreviousPositionMs);
                            break;
                        case 16:
                            listener.onTrackSelectionParametersChanged(playerInfo2.trackSelectionParameters);
                            break;
                        case 17:
                            listener.onTracksChanged(playerInfo2.currentTracks);
                            break;
                        case 18:
                            listener.onMediaMetadataChanged(playerInfo2.mediaMetadata);
                            break;
                        case 19:
                            listener.onIsLoadingChanged(playerInfo2.isLoading);
                            break;
                        default:
                            listener.onPlaybackStateChanged(playerInfo2.playbackState);
                            break;
                    }
                }
            });
        }
        if (!playerInfo.deviceInfo.equals(playerInfo2.deviceInfo)) {
            final int i18 = 10;
            listenerSet.queueEvent(29, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplBase$$ExternalSyntheticLambda61
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    Player.Listener listener = (Player.Listener) obj;
                    switch (i18) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            listener.onPlaybackSuppressionReasonChanged(playerInfo2.playbackSuppressionReason);
                            break;
                        case 1:
                            listener.onIsPlayingChanged(playerInfo2.isPlaying);
                            break;
                        case 2:
                            listener.onPlaybackParametersChanged(playerInfo2.playbackParameters);
                            break;
                        case 3:
                            listener.onRepeatModeChanged(playerInfo2.repeatMode);
                            break;
                        case 4:
                            listener.onShuffleModeEnabledChanged(playerInfo2.shuffleModeEnabled);
                            break;
                        case OffsetKt.Right /* 5 */:
                            listener.onPlaylistMetadataChanged(playerInfo2.playlistMetadata);
                            break;
                        case OffsetKt.End /* 6 */:
                            listener.onVolumeChanged(playerInfo2.volume);
                            break;
                        case 7:
                            listener.onAudioAttributesChanged(playerInfo2.audioAttributes);
                            break;
                        case 8:
                            listener.onCues(playerInfo2.cueGroup.cues);
                            break;
                        case OffsetKt.Start /* 9 */:
                            listener.onCues(playerInfo2.cueGroup);
                            break;
                        case OffsetKt.Left /* 10 */:
                            listener.onDeviceInfoChanged(playerInfo2.deviceInfo);
                            break;
                        case 11:
                            PlayerInfo playerInfo3 = playerInfo2;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 12:
                            listener.onVideoSizeChanged(playerInfo2.videoSize);
                            break;
                        case 13:
                            listener.onSeekBackIncrementChanged(playerInfo2.seekBackIncrementMs);
                            break;
                        case 14:
                            listener.onSeekForwardIncrementChanged(playerInfo2.seekForwardIncrementMs);
                            break;
                        case OffsetKt.Horizontal /* 15 */:
                            listener.onMaxSeekToPreviousPositionChanged(playerInfo2.maxSeekToPreviousPositionMs);
                            break;
                        case 16:
                            listener.onTrackSelectionParametersChanged(playerInfo2.trackSelectionParameters);
                            break;
                        case 17:
                            listener.onTracksChanged(playerInfo2.currentTracks);
                            break;
                        case 18:
                            listener.onMediaMetadataChanged(playerInfo2.mediaMetadata);
                            break;
                        case 19:
                            listener.onIsLoadingChanged(playerInfo2.isLoading);
                            break;
                        default:
                            listener.onPlaybackStateChanged(playerInfo2.playbackState);
                            break;
                    }
                }
            });
        }
        if (playerInfo.deviceVolume != playerInfo2.deviceVolume || playerInfo.deviceMuted != playerInfo2.deviceMuted) {
            final int i19 = 11;
            listenerSet.queueEvent(30, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplBase$$ExternalSyntheticLambda61
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    Player.Listener listener = (Player.Listener) obj;
                    switch (i19) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            listener.onPlaybackSuppressionReasonChanged(playerInfo2.playbackSuppressionReason);
                            break;
                        case 1:
                            listener.onIsPlayingChanged(playerInfo2.isPlaying);
                            break;
                        case 2:
                            listener.onPlaybackParametersChanged(playerInfo2.playbackParameters);
                            break;
                        case 3:
                            listener.onRepeatModeChanged(playerInfo2.repeatMode);
                            break;
                        case 4:
                            listener.onShuffleModeEnabledChanged(playerInfo2.shuffleModeEnabled);
                            break;
                        case OffsetKt.Right /* 5 */:
                            listener.onPlaylistMetadataChanged(playerInfo2.playlistMetadata);
                            break;
                        case OffsetKt.End /* 6 */:
                            listener.onVolumeChanged(playerInfo2.volume);
                            break;
                        case 7:
                            listener.onAudioAttributesChanged(playerInfo2.audioAttributes);
                            break;
                        case 8:
                            listener.onCues(playerInfo2.cueGroup.cues);
                            break;
                        case OffsetKt.Start /* 9 */:
                            listener.onCues(playerInfo2.cueGroup);
                            break;
                        case OffsetKt.Left /* 10 */:
                            listener.onDeviceInfoChanged(playerInfo2.deviceInfo);
                            break;
                        case 11:
                            PlayerInfo playerInfo3 = playerInfo2;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 12:
                            listener.onVideoSizeChanged(playerInfo2.videoSize);
                            break;
                        case 13:
                            listener.onSeekBackIncrementChanged(playerInfo2.seekBackIncrementMs);
                            break;
                        case 14:
                            listener.onSeekForwardIncrementChanged(playerInfo2.seekForwardIncrementMs);
                            break;
                        case OffsetKt.Horizontal /* 15 */:
                            listener.onMaxSeekToPreviousPositionChanged(playerInfo2.maxSeekToPreviousPositionMs);
                            break;
                        case 16:
                            listener.onTrackSelectionParametersChanged(playerInfo2.trackSelectionParameters);
                            break;
                        case 17:
                            listener.onTracksChanged(playerInfo2.currentTracks);
                            break;
                        case 18:
                            listener.onMediaMetadataChanged(playerInfo2.mediaMetadata);
                            break;
                        case 19:
                            listener.onIsLoadingChanged(playerInfo2.isLoading);
                            break;
                        default:
                            listener.onPlaybackStateChanged(playerInfo2.playbackState);
                            break;
                    }
                }
            });
        }
        if (!playerInfo.videoSize.equals(playerInfo2.videoSize)) {
            final int i20 = 12;
            listenerSet.queueEvent(25, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplBase$$ExternalSyntheticLambda61
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    Player.Listener listener = (Player.Listener) obj;
                    switch (i20) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            listener.onPlaybackSuppressionReasonChanged(playerInfo2.playbackSuppressionReason);
                            break;
                        case 1:
                            listener.onIsPlayingChanged(playerInfo2.isPlaying);
                            break;
                        case 2:
                            listener.onPlaybackParametersChanged(playerInfo2.playbackParameters);
                            break;
                        case 3:
                            listener.onRepeatModeChanged(playerInfo2.repeatMode);
                            break;
                        case 4:
                            listener.onShuffleModeEnabledChanged(playerInfo2.shuffleModeEnabled);
                            break;
                        case OffsetKt.Right /* 5 */:
                            listener.onPlaylistMetadataChanged(playerInfo2.playlistMetadata);
                            break;
                        case OffsetKt.End /* 6 */:
                            listener.onVolumeChanged(playerInfo2.volume);
                            break;
                        case 7:
                            listener.onAudioAttributesChanged(playerInfo2.audioAttributes);
                            break;
                        case 8:
                            listener.onCues(playerInfo2.cueGroup.cues);
                            break;
                        case OffsetKt.Start /* 9 */:
                            listener.onCues(playerInfo2.cueGroup);
                            break;
                        case OffsetKt.Left /* 10 */:
                            listener.onDeviceInfoChanged(playerInfo2.deviceInfo);
                            break;
                        case 11:
                            PlayerInfo playerInfo3 = playerInfo2;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 12:
                            listener.onVideoSizeChanged(playerInfo2.videoSize);
                            break;
                        case 13:
                            listener.onSeekBackIncrementChanged(playerInfo2.seekBackIncrementMs);
                            break;
                        case 14:
                            listener.onSeekForwardIncrementChanged(playerInfo2.seekForwardIncrementMs);
                            break;
                        case OffsetKt.Horizontal /* 15 */:
                            listener.onMaxSeekToPreviousPositionChanged(playerInfo2.maxSeekToPreviousPositionMs);
                            break;
                        case 16:
                            listener.onTrackSelectionParametersChanged(playerInfo2.trackSelectionParameters);
                            break;
                        case 17:
                            listener.onTracksChanged(playerInfo2.currentTracks);
                            break;
                        case 18:
                            listener.onMediaMetadataChanged(playerInfo2.mediaMetadata);
                            break;
                        case 19:
                            listener.onIsLoadingChanged(playerInfo2.isLoading);
                            break;
                        default:
                            listener.onPlaybackStateChanged(playerInfo2.playbackState);
                            break;
                    }
                }
            });
        }
        if (playerInfo.seekBackIncrementMs != playerInfo2.seekBackIncrementMs) {
            final int i21 = 13;
            listenerSet.queueEvent(16, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplBase$$ExternalSyntheticLambda61
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    Player.Listener listener = (Player.Listener) obj;
                    switch (i21) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            listener.onPlaybackSuppressionReasonChanged(playerInfo2.playbackSuppressionReason);
                            break;
                        case 1:
                            listener.onIsPlayingChanged(playerInfo2.isPlaying);
                            break;
                        case 2:
                            listener.onPlaybackParametersChanged(playerInfo2.playbackParameters);
                            break;
                        case 3:
                            listener.onRepeatModeChanged(playerInfo2.repeatMode);
                            break;
                        case 4:
                            listener.onShuffleModeEnabledChanged(playerInfo2.shuffleModeEnabled);
                            break;
                        case OffsetKt.Right /* 5 */:
                            listener.onPlaylistMetadataChanged(playerInfo2.playlistMetadata);
                            break;
                        case OffsetKt.End /* 6 */:
                            listener.onVolumeChanged(playerInfo2.volume);
                            break;
                        case 7:
                            listener.onAudioAttributesChanged(playerInfo2.audioAttributes);
                            break;
                        case 8:
                            listener.onCues(playerInfo2.cueGroup.cues);
                            break;
                        case OffsetKt.Start /* 9 */:
                            listener.onCues(playerInfo2.cueGroup);
                            break;
                        case OffsetKt.Left /* 10 */:
                            listener.onDeviceInfoChanged(playerInfo2.deviceInfo);
                            break;
                        case 11:
                            PlayerInfo playerInfo3 = playerInfo2;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 12:
                            listener.onVideoSizeChanged(playerInfo2.videoSize);
                            break;
                        case 13:
                            listener.onSeekBackIncrementChanged(playerInfo2.seekBackIncrementMs);
                            break;
                        case 14:
                            listener.onSeekForwardIncrementChanged(playerInfo2.seekForwardIncrementMs);
                            break;
                        case OffsetKt.Horizontal /* 15 */:
                            listener.onMaxSeekToPreviousPositionChanged(playerInfo2.maxSeekToPreviousPositionMs);
                            break;
                        case 16:
                            listener.onTrackSelectionParametersChanged(playerInfo2.trackSelectionParameters);
                            break;
                        case 17:
                            listener.onTracksChanged(playerInfo2.currentTracks);
                            break;
                        case 18:
                            listener.onMediaMetadataChanged(playerInfo2.mediaMetadata);
                            break;
                        case 19:
                            listener.onIsLoadingChanged(playerInfo2.isLoading);
                            break;
                        default:
                            listener.onPlaybackStateChanged(playerInfo2.playbackState);
                            break;
                    }
                }
            });
        }
        if (playerInfo.seekForwardIncrementMs != playerInfo2.seekForwardIncrementMs) {
            final int i22 = 14;
            listenerSet.queueEvent(17, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplBase$$ExternalSyntheticLambda61
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    Player.Listener listener = (Player.Listener) obj;
                    switch (i22) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            listener.onPlaybackSuppressionReasonChanged(playerInfo2.playbackSuppressionReason);
                            break;
                        case 1:
                            listener.onIsPlayingChanged(playerInfo2.isPlaying);
                            break;
                        case 2:
                            listener.onPlaybackParametersChanged(playerInfo2.playbackParameters);
                            break;
                        case 3:
                            listener.onRepeatModeChanged(playerInfo2.repeatMode);
                            break;
                        case 4:
                            listener.onShuffleModeEnabledChanged(playerInfo2.shuffleModeEnabled);
                            break;
                        case OffsetKt.Right /* 5 */:
                            listener.onPlaylistMetadataChanged(playerInfo2.playlistMetadata);
                            break;
                        case OffsetKt.End /* 6 */:
                            listener.onVolumeChanged(playerInfo2.volume);
                            break;
                        case 7:
                            listener.onAudioAttributesChanged(playerInfo2.audioAttributes);
                            break;
                        case 8:
                            listener.onCues(playerInfo2.cueGroup.cues);
                            break;
                        case OffsetKt.Start /* 9 */:
                            listener.onCues(playerInfo2.cueGroup);
                            break;
                        case OffsetKt.Left /* 10 */:
                            listener.onDeviceInfoChanged(playerInfo2.deviceInfo);
                            break;
                        case 11:
                            PlayerInfo playerInfo3 = playerInfo2;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 12:
                            listener.onVideoSizeChanged(playerInfo2.videoSize);
                            break;
                        case 13:
                            listener.onSeekBackIncrementChanged(playerInfo2.seekBackIncrementMs);
                            break;
                        case 14:
                            listener.onSeekForwardIncrementChanged(playerInfo2.seekForwardIncrementMs);
                            break;
                        case OffsetKt.Horizontal /* 15 */:
                            listener.onMaxSeekToPreviousPositionChanged(playerInfo2.maxSeekToPreviousPositionMs);
                            break;
                        case 16:
                            listener.onTrackSelectionParametersChanged(playerInfo2.trackSelectionParameters);
                            break;
                        case 17:
                            listener.onTracksChanged(playerInfo2.currentTracks);
                            break;
                        case 18:
                            listener.onMediaMetadataChanged(playerInfo2.mediaMetadata);
                            break;
                        case 19:
                            listener.onIsLoadingChanged(playerInfo2.isLoading);
                            break;
                        default:
                            listener.onPlaybackStateChanged(playerInfo2.playbackState);
                            break;
                    }
                }
            });
        }
        if (playerInfo.maxSeekToPreviousPositionMs != playerInfo2.maxSeekToPreviousPositionMs) {
            final int i23 = 15;
            listenerSet.queueEvent(18, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplBase$$ExternalSyntheticLambda61
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    Player.Listener listener = (Player.Listener) obj;
                    switch (i23) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            listener.onPlaybackSuppressionReasonChanged(playerInfo2.playbackSuppressionReason);
                            break;
                        case 1:
                            listener.onIsPlayingChanged(playerInfo2.isPlaying);
                            break;
                        case 2:
                            listener.onPlaybackParametersChanged(playerInfo2.playbackParameters);
                            break;
                        case 3:
                            listener.onRepeatModeChanged(playerInfo2.repeatMode);
                            break;
                        case 4:
                            listener.onShuffleModeEnabledChanged(playerInfo2.shuffleModeEnabled);
                            break;
                        case OffsetKt.Right /* 5 */:
                            listener.onPlaylistMetadataChanged(playerInfo2.playlistMetadata);
                            break;
                        case OffsetKt.End /* 6 */:
                            listener.onVolumeChanged(playerInfo2.volume);
                            break;
                        case 7:
                            listener.onAudioAttributesChanged(playerInfo2.audioAttributes);
                            break;
                        case 8:
                            listener.onCues(playerInfo2.cueGroup.cues);
                            break;
                        case OffsetKt.Start /* 9 */:
                            listener.onCues(playerInfo2.cueGroup);
                            break;
                        case OffsetKt.Left /* 10 */:
                            listener.onDeviceInfoChanged(playerInfo2.deviceInfo);
                            break;
                        case 11:
                            PlayerInfo playerInfo3 = playerInfo2;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 12:
                            listener.onVideoSizeChanged(playerInfo2.videoSize);
                            break;
                        case 13:
                            listener.onSeekBackIncrementChanged(playerInfo2.seekBackIncrementMs);
                            break;
                        case 14:
                            listener.onSeekForwardIncrementChanged(playerInfo2.seekForwardIncrementMs);
                            break;
                        case OffsetKt.Horizontal /* 15 */:
                            listener.onMaxSeekToPreviousPositionChanged(playerInfo2.maxSeekToPreviousPositionMs);
                            break;
                        case 16:
                            listener.onTrackSelectionParametersChanged(playerInfo2.trackSelectionParameters);
                            break;
                        case 17:
                            listener.onTracksChanged(playerInfo2.currentTracks);
                            break;
                        case 18:
                            listener.onMediaMetadataChanged(playerInfo2.mediaMetadata);
                            break;
                        case 19:
                            listener.onIsLoadingChanged(playerInfo2.isLoading);
                            break;
                        default:
                            listener.onPlaybackStateChanged(playerInfo2.playbackState);
                            break;
                    }
                }
            });
        }
        if (!playerInfo.trackSelectionParameters.equals(playerInfo2.trackSelectionParameters)) {
            final int i24 = 16;
            listenerSet.queueEvent(19, new ListenerSet.Event() { // from class: androidx.media3.session.MediaControllerImplBase$$ExternalSyntheticLambda61
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    Player.Listener listener = (Player.Listener) obj;
                    switch (i24) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            listener.onPlaybackSuppressionReasonChanged(playerInfo2.playbackSuppressionReason);
                            break;
                        case 1:
                            listener.onIsPlayingChanged(playerInfo2.isPlaying);
                            break;
                        case 2:
                            listener.onPlaybackParametersChanged(playerInfo2.playbackParameters);
                            break;
                        case 3:
                            listener.onRepeatModeChanged(playerInfo2.repeatMode);
                            break;
                        case 4:
                            listener.onShuffleModeEnabledChanged(playerInfo2.shuffleModeEnabled);
                            break;
                        case OffsetKt.Right /* 5 */:
                            listener.onPlaylistMetadataChanged(playerInfo2.playlistMetadata);
                            break;
                        case OffsetKt.End /* 6 */:
                            listener.onVolumeChanged(playerInfo2.volume);
                            break;
                        case 7:
                            listener.onAudioAttributesChanged(playerInfo2.audioAttributes);
                            break;
                        case 8:
                            listener.onCues(playerInfo2.cueGroup.cues);
                            break;
                        case OffsetKt.Start /* 9 */:
                            listener.onCues(playerInfo2.cueGroup);
                            break;
                        case OffsetKt.Left /* 10 */:
                            listener.onDeviceInfoChanged(playerInfo2.deviceInfo);
                            break;
                        case 11:
                            PlayerInfo playerInfo3 = playerInfo2;
                            listener.onDeviceVolumeChanged(playerInfo3.deviceVolume, playerInfo3.deviceMuted);
                            break;
                        case 12:
                            listener.onVideoSizeChanged(playerInfo2.videoSize);
                            break;
                        case 13:
                            listener.onSeekBackIncrementChanged(playerInfo2.seekBackIncrementMs);
                            break;
                        case 14:
                            listener.onSeekForwardIncrementChanged(playerInfo2.seekForwardIncrementMs);
                            break;
                        case OffsetKt.Horizontal /* 15 */:
                            listener.onMaxSeekToPreviousPositionChanged(playerInfo2.maxSeekToPreviousPositionMs);
                            break;
                        case 16:
                            listener.onTrackSelectionParametersChanged(playerInfo2.trackSelectionParameters);
                            break;
                        case 17:
                            listener.onTracksChanged(playerInfo2.currentTracks);
                            break;
                        case 18:
                            listener.onMediaMetadataChanged(playerInfo2.mediaMetadata);
                            break;
                        case 19:
                            listener.onIsLoadingChanged(playerInfo2.isLoading);
                            break;
                        default:
                            listener.onPlaybackStateChanged(playerInfo2.playbackState);
                            break;
                    }
                }
            });
        }
        listenerSet.flushEvents();
    }

    public final void release() {
        IMediaSession iMediaSession = this.iSession;
        if (this.released) {
            return;
        }
        this.released = true;
        this.connectedToken = null;
        RealStrongMemoryCache realStrongMemoryCache = this.flushCommandQueueHandler;
        Handler handler = (Handler) realStrongMemoryCache.weakMemoryCache;
        if (handler.hasMessages(1)) {
            try {
                MediaControllerImplBase mediaControllerImplBase = (MediaControllerImplBase) realStrongMemoryCache.cache;
                mediaControllerImplBase.iSession.flushCommandQueue(mediaControllerImplBase.controllerStub);
            } catch (RemoteException unused) {
                Log.w("MCImplBase", "Error in sending flushCommandQueue");
            }
        }
        handler.removeCallbacksAndMessages(null);
        this.iSession = null;
        if (iMediaSession != null) {
            int obtainNextSequenceNumber = this.sequencedFutureManager.obtainNextSequenceNumber();
            try {
                iMediaSession.asBinder().unlinkToDeath(this.deathRecipient, 0);
                iMediaSession.release(this.controllerStub, obtainNextSequenceNumber);
            } catch (RemoteException unused2) {
            }
        }
        this.listeners.release();
        NodeChain.Differ differ = this.sequencedFutureManager;
        ComponentDialog$$ExternalSyntheticLambda1 componentDialog$$ExternalSyntheticLambda1 = new ComponentDialog$$ExternalSyntheticLambda1(17, this);
        synchronized (differ.node) {
            try {
                Handler createHandlerForCurrentLooper = Util.createHandlerForCurrentLooper(null);
                differ.this$0 = createHandlerForCurrentLooper;
                differ.after = componentDialog$$ExternalSyntheticLambda1;
                if (((ArrayMap) differ.before).isEmpty()) {
                    differ.release();
                } else {
                    createHandlerForCurrentLooper.postDelayed(new ComponentDialog$$ExternalSyntheticLambda1(18, differ), 30000L);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void removeMediaItemsInternal(int i, int i2) {
        int windowCount = this.playerInfo.timeline.getWindowCount();
        int min = Math.min(i2, windowCount);
        if (i >= windowCount || i == min || windowCount == 0) {
            return;
        }
        boolean z = getCurrentMediaItemIndexInternal(this.playerInfo) >= i && getCurrentMediaItemIndexInternal(this.playerInfo) < min;
        PlayerInfo maskPlayerInfoForRemovedItems = maskPlayerInfoForRemovedItems(this.playerInfo, i, min, false, getCurrentPosition(), getContentPosition());
        int i3 = this.playerInfo.sessionPositionInfo.positionInfo.mediaItemIndex;
        updatePlayerInfo(maskPlayerInfoForRemovedItems, 0, null, z ? 4 : null, i3 >= i && i3 < min ? 3 : null);
    }

    public final void replaceMediaItemsInternal(int i, int i2, List list) {
        int windowCount = this.playerInfo.timeline.getWindowCount();
        if (i > windowCount) {
            return;
        }
        if (this.playerInfo.timeline.isEmpty()) {
            setMediaItemsInternal(list, -1, -9223372036854775807L, false);
            return;
        }
        int min = Math.min(i2, windowCount);
        PlayerInfo maskPlayerInfoForRemovedItems = maskPlayerInfoForRemovedItems(maskPlayerInfoForAddedItems(this.playerInfo, min, list, getCurrentPosition(), getContentPosition()), i, min, true, getCurrentPosition(), getContentPosition());
        int i3 = this.playerInfo.sessionPositionInfo.positionInfo.mediaItemIndex;
        boolean z = i3 >= i && i3 < min;
        updatePlayerInfo(maskPlayerInfoForRemovedItems, 0, null, z ? 4 : null, z ? 3 : null);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x022c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void seekToInternal(long j, int i) {
        boolean z;
        PlayerInfo copyWithSessionPositionInfo;
        boolean z2;
        Timeline timeline = this.playerInfo.timeline;
        if (timeline.isEmpty() || i < timeline.getWindowCount()) {
            PlayerInfo playerInfo = this.playerInfo;
            if (playerInfo.sessionPositionInfo.isPlayingAd) {
                return;
            }
            PlayerInfo copyWithPlaybackState = playerInfo.copyWithPlaybackState(playerInfo.playbackState == 1 ? 1 : 2, playerInfo.playerError);
            Loader.LoadErrorAction periodInfo = getPeriodInfo(timeline, i, j);
            if (periodInfo == null) {
                Player.PositionInfo positionInfo = new Player.PositionInfo(null, i, null, null, i, j == -9223372036854775807L ? 0L : j, j == -9223372036854775807L ? 0L : j, -1, -1);
                PlayerInfo playerInfo2 = this.playerInfo;
                Timeline timeline2 = playerInfo2.timeline;
                boolean z3 = this.playerInfo.sessionPositionInfo.isPlayingAd;
                long elapsedRealtime = android.os.SystemClock.elapsedRealtime();
                SessionPositionInfo sessionPositionInfo = this.playerInfo.sessionPositionInfo;
                copyWithPlaybackState = maskTimelineAndPositionInfo(playerInfo2, timeline2, positionInfo, new SessionPositionInfo(positionInfo, z3, elapsedRealtime, sessionPositionInfo.durationMs, j == -9223372036854775807L ? 0L : j, 0, 0L, sessionPositionInfo.currentLiveOffsetMs, sessionPositionInfo.contentDurationMs, j == -9223372036854775807L ? 0L : j), 1);
            } else {
                SessionPositionInfo sessionPositionInfo2 = copyWithPlaybackState.sessionPositionInfo;
                int i2 = sessionPositionInfo2.positionInfo.periodIndex;
                Timeline.Period period = new Timeline.Period();
                timeline.getPeriod(i2, period, false);
                Timeline.Period period2 = new Timeline.Period();
                int i3 = periodInfo.type;
                timeline.getPeriod(i3, period2, false);
                boolean z4 = i2 != i3;
                long msToUs = Util.msToUs(getCurrentPosition()) - period.positionInWindowUs;
                long j2 = periodInfo.retryDelayMillis;
                if (z4 || j2 != msToUs) {
                    Player.PositionInfo positionInfo2 = sessionPositionInfo2.positionInfo;
                    Log.checkState(positionInfo2.adGroupIndex == -1);
                    boolean z5 = z4;
                    Player.PositionInfo positionInfo3 = new Player.PositionInfo(null, period.windowIndex, positionInfo2.mediaItem, null, i2, Util.usToMs(period.positionInWindowUs + msToUs), Util.usToMs(period.positionInWindowUs + msToUs), -1, -1);
                    z = false;
                    timeline.getPeriod(i3, period2, false);
                    Timeline.Window window = new Timeline.Window();
                    timeline.getWindow(period2.windowIndex, window);
                    Player.PositionInfo positionInfo4 = new Player.PositionInfo(null, period2.windowIndex, window.mediaItem, null, i3, Util.usToMs(period2.positionInWindowUs + j2), Util.usToMs(period2.positionInWindowUs + j2), -1, -1);
                    PlayerInfo copyWithPositionInfos = copyWithPlaybackState.copyWithPositionInfos(1, positionInfo3, positionInfo4);
                    if (z5 || j2 < msToUs) {
                        copyWithSessionPositionInfo = copyWithPositionInfos.copyWithSessionPositionInfo(new SessionPositionInfo(positionInfo4, false, android.os.SystemClock.elapsedRealtime(), Util.usToMs(window.durationUs), Util.usToMs(period2.positionInWindowUs + j2), MediaUtils.calculateBufferedPercentage(Util.usToMs(period2.positionInWindowUs + j2), Util.usToMs(window.durationUs)), 0L, -9223372036854775807L, -9223372036854775807L, Util.usToMs(period2.positionInWindowUs + j2)));
                    } else {
                        long max = Math.max(0L, Util.msToUs(copyWithPositionInfos.sessionPositionInfo.totalBufferedDurationMs) - (j2 - msToUs));
                        long j3 = j2 + max;
                        copyWithSessionPositionInfo = copyWithPositionInfos.copyWithSessionPositionInfo(new SessionPositionInfo(positionInfo4, false, android.os.SystemClock.elapsedRealtime(), Util.usToMs(window.durationUs), Util.usToMs(j3), MediaUtils.calculateBufferedPercentage(Util.usToMs(j3), Util.usToMs(window.durationUs)), Util.usToMs(max), -9223372036854775807L, -9223372036854775807L, Util.usToMs(j3)));
                    }
                    copyWithPlaybackState = copyWithSessionPositionInfo;
                    boolean isEmpty = this.playerInfo.timeline.isEmpty();
                    SessionPositionInfo sessionPositionInfo3 = copyWithPlaybackState.sessionPositionInfo;
                    z2 = (!isEmpty || sessionPositionInfo3.positionInfo.mediaItemIndex == this.playerInfo.sessionPositionInfo.positionInfo.mediaItemIndex) ? z : true;
                    if (z2 && sessionPositionInfo3.positionInfo.positionMs == this.playerInfo.sessionPositionInfo.positionInfo.positionMs) {
                        return;
                    }
                    updatePlayerInfo(copyWithPlaybackState, null, null, 1, !z2 ? 2 : null);
                }
            }
            z = false;
            boolean isEmpty2 = this.playerInfo.timeline.isEmpty();
            SessionPositionInfo sessionPositionInfo32 = copyWithPlaybackState.sessionPositionInfo;
            if (isEmpty2) {
            }
            if (z2) {
            }
            updatePlayerInfo(copyWithPlaybackState, null, null, 1, !z2 ? 2 : null);
        }
    }

    public final void seekToInternalByOffset(long j) {
        long currentPosition = getCurrentPosition() + j;
        long j2 = this.playerInfo.sessionPositionInfo.durationMs;
        if (j2 != -9223372036854775807L) {
            currentPosition = Math.min(currentPosition, j2);
        }
        seekToInternal(Math.max(currentPosition, 0L), getCurrentMediaItemIndexInternal(this.playerInfo));
    }

    public final void sendControllerResultWhenReady(int i, ImmediateFuture immediateFuture) {
        immediateFuture.addListener(new ListenerSet$$ExternalSyntheticLambda1(this, immediateFuture, i, 5), DirectExecutor.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setMediaItemsInternal(List list, int i, long j, boolean z) {
        long j2;
        boolean z2;
        Loader.LoadErrorAction periodInfo;
        SessionPositionInfo sessionPositionInfo;
        Player.PositionInfo positionInfo;
        int i2;
        int i3 = i;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i4 = 0;
        while (i4 < list.size()) {
            MediaItem mediaItem = (MediaItem) list.get(i4);
            int i5 = LegacyConversions.$r8$clinit;
            Timeline.Window window = new Timeline.Window();
            int i6 = i4;
            window.set(0, mediaItem, 0L, 0L, 0L, true, false, null, 0L, -9223372036854775807L, i6, i6, 0L);
            arrayList.add(window);
            Timeline.Period period = new Timeline.Period();
            period.set(null, null, i6, -9223372036854775807L, 0L, AdPlaybackState.NONE, true);
            arrayList2.add(period);
            i4 = i6 + 1;
        }
        Timeline.RemotableTimeline createMaskingTimeline = createMaskingTimeline(arrayList, arrayList2);
        boolean isEmpty = createMaskingTimeline.isEmpty();
        RegularImmutableList regularImmutableList = createMaskingTimeline.windows;
        if (!isEmpty && i3 >= regularImmutableList.size) {
            throw new IllegalSeekPositionException();
        }
        if (z) {
            i3 = createMaskingTimeline.getFirstWindowIndex(this.playerInfo.shuffleModeEnabled);
            j2 = -9223372036854775807L;
        } else if (i3 == -1) {
            Player.PositionInfo positionInfo2 = this.playerInfo.sessionPositionInfo.positionInfo;
            int i7 = positionInfo2.mediaItemIndex;
            if (!createMaskingTimeline.isEmpty() && i7 >= regularImmutableList.size) {
                i3 = createMaskingTimeline.getFirstWindowIndex(this.playerInfo.shuffleModeEnabled);
                z2 = true;
                j2 = -9223372036854775807L;
                periodInfo = getPeriodInfo(createMaskingTimeline, i3, j2);
                if (periodInfo != null) {
                    positionInfo = new Player.PositionInfo(null, i3, null, null, i3, j2 == -9223372036854775807L ? 0L : j2, j2 == -9223372036854775807L ? 0L : j2, -1, -1);
                    sessionPositionInfo = new SessionPositionInfo(positionInfo, false, android.os.SystemClock.elapsedRealtime(), -9223372036854775807L, j2 == -9223372036854775807L ? 0L : j2, 0, 0L, -9223372036854775807L, -9223372036854775807L, j2 == -9223372036854775807L ? 0L : j2);
                } else {
                    MediaItem mediaItem2 = (MediaItem) list.get(i3);
                    long j3 = periodInfo.retryDelayMillis;
                    Player.PositionInfo positionInfo3 = new Player.PositionInfo(null, i3, mediaItem2, null, periodInfo.type, Util.usToMs(j3), Util.usToMs(j3), -1, -1);
                    sessionPositionInfo = new SessionPositionInfo(positionInfo3, false, android.os.SystemClock.elapsedRealtime(), -9223372036854775807L, Util.usToMs(j3), 0, 0L, -9223372036854775807L, -9223372036854775807L, Util.usToMs(j3));
                    positionInfo = positionInfo3;
                }
                PlayerInfo maskTimelineAndPositionInfo = maskTimelineAndPositionInfo(this.playerInfo, createMaskingTimeline, positionInfo, sessionPositionInfo, 4);
                i2 = maskTimelineAndPositionInfo.playbackState;
                if (i3 != -1 && i2 != 1) {
                    i2 = (!createMaskingTimeline.isEmpty() || z2) ? 4 : 2;
                }
                PlayerInfo copyWithPlaybackState = maskTimelineAndPositionInfo.copyWithPlaybackState(i2, this.playerInfo.playerError);
                updatePlayerInfo(copyWithPlaybackState, 0, null, this.playerInfo.timeline.isEmpty() ? 4 : null, (this.playerInfo.timeline.isEmpty() || !copyWithPlaybackState.timeline.isEmpty()) ? 3 : null);
            }
            j2 = positionInfo2.positionMs;
            i3 = i7;
        } else {
            j2 = j;
        }
        z2 = false;
        periodInfo = getPeriodInfo(createMaskingTimeline, i3, j2);
        if (periodInfo != null) {
        }
        PlayerInfo maskTimelineAndPositionInfo2 = maskTimelineAndPositionInfo(this.playerInfo, createMaskingTimeline, positionInfo, sessionPositionInfo, 4);
        i2 = maskTimelineAndPositionInfo2.playbackState;
        if (i3 != -1) {
            if (createMaskingTimeline.isEmpty()) {
            }
        }
        PlayerInfo copyWithPlaybackState2 = maskTimelineAndPositionInfo2.copyWithPlaybackState(i2, this.playerInfo.playerError);
        updatePlayerInfo(copyWithPlaybackState2, 0, null, this.playerInfo.timeline.isEmpty() ? 4 : null, (this.playerInfo.timeline.isEmpty() || !copyWithPlaybackState2.timeline.isEmpty()) ? 3 : null);
    }

    public final void setPlayWhenReady(boolean z) {
        PlayerInfo playerInfo = this.playerInfo;
        int i = playerInfo.playbackSuppressionReason;
        int i2 = i == 1 ? 0 : i;
        if (playerInfo.playWhenReady == z && i == i2) {
            return;
        }
        this.currentPositionMs = MediaUtils.getUpdatedCurrentPositionMs(playerInfo, this.currentPositionMs, this.lastSetPlayWhenReadyCalledTimeMs, this.instance.timeDiffMs);
        this.lastSetPlayWhenReadyCalledTimeMs = android.os.SystemClock.elapsedRealtime();
        updatePlayerInfo(this.playerInfo.copyWithPlayWhenReady(1, i2, z), null, 1, null, null);
    }

    public final void updatePlayerInfo(PlayerInfo playerInfo, Integer num, Integer num2, Integer num3, Integer num4) {
        PlayerInfo playerInfo2 = this.playerInfo;
        this.playerInfo = playerInfo;
        notifyPlayerInfoListenersWithReasons(playerInfo2, playerInfo, num, num2, num3, num4);
    }

    public static PlayerInfo maskTimelineAndPositionInfo(PlayerInfo playerInfo, Timeline.RemotableTimeline remotableTimeline, int i, int i2, long j, long j2, int i3) {
        Timeline.Window window = new Timeline.Window();
        remotableTimeline.getWindow(i, window, 0L);
        MediaItem mediaItem = window.mediaItem;
        Player.PositionInfo positionInfo = playerInfo.sessionPositionInfo.positionInfo;
        Player.PositionInfo positionInfo2 = new Player.PositionInfo(null, i, mediaItem, null, i2, j, j2, positionInfo.adGroupIndex, positionInfo.adIndexInAdGroup);
        SessionPositionInfo sessionPositionInfo = playerInfo.sessionPositionInfo;
        return maskTimelineAndPositionInfo(playerInfo, remotableTimeline, positionInfo2, new SessionPositionInfo(positionInfo2, sessionPositionInfo.isPlayingAd, android.os.SystemClock.elapsedRealtime(), sessionPositionInfo.durationMs, sessionPositionInfo.bufferedPositionMs, sessionPositionInfo.bufferedPercentage, sessionPositionInfo.totalBufferedDurationMs, sessionPositionInfo.currentLiveOffsetMs, sessionPositionInfo.contentDurationMs, sessionPositionInfo.contentBufferedPositionMs), i3);
    }
}
