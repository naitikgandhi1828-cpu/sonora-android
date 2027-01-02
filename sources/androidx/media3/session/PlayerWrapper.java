package androidx.media3.session;

import android.media.VolumeProvider;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Surface;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.BasePlayer;
import androidx.media3.common.DeviceInfo;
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
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.session.PlayerWrapper;
import androidx.media3.session.PlayerWrapper$1$$ExternalSyntheticLambda0;
import androidx.media3.session.legacy.PlaybackStateCompat;
import com.google.android.gms.common.api.internal.zacv;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class PlayerWrapper extends BasePlayer {
    public Player.Commands availablePlayerCommands;
    public SessionCommands availableSessionCommands;
    public ImmutableList customLayout;
    public zacv legacyError;
    public Bundle legacyExtras;
    public RegularImmutableList mediaButtonPreferences;

    /* renamed from: androidx.media3.session.PlayerWrapper$1, reason: invalid class name */
    public final class AnonymousClass1 {
        public final String mControlId;
        public final int mControlType;
        public int mCurrentVolume;
        public final int mMaxVolume;
        public VolumeProvider mVolumeProviderFwk;
        public final /* synthetic */ Handler val$handler;

        public AnonymousClass1(int i, int i2, int i3, String str, Handler handler) {
            this.val$handler = handler;
            this.mControlType = i;
            this.mMaxVolume = i2;
            this.mCurrentVolume = i3;
            this.mControlId = str;
        }

        public final VolumeProvider getVolumeProvider() {
            if (this.mVolumeProviderFwk == null) {
                if (Build.VERSION.SDK_INT >= 30) {
                    final int i = this.mCurrentVolume;
                    final int i2 = this.mControlType;
                    final int i3 = this.mMaxVolume;
                    final String str = this.mControlId;
                    this.mVolumeProviderFwk = new VolumeProvider(i2, i3, i, str) { // from class: androidx.media3.session.legacy.VolumeProviderCompat$1
                        @Override // android.media.VolumeProvider
                        public final void onAdjustVolume(int i4) {
                            PlayerWrapper.AnonymousClass1 anonymousClass1 = PlayerWrapper.AnonymousClass1.this;
                            anonymousClass1.getClass();
                            Util.postOrRun(anonymousClass1.val$handler, new PlayerWrapper$1$$ExternalSyntheticLambda0(anonymousClass1, i4, 1));
                        }

                        @Override // android.media.VolumeProvider
                        public final void onSetVolumeTo(int i4) {
                            PlayerWrapper.AnonymousClass1 anonymousClass1 = PlayerWrapper.AnonymousClass1.this;
                            anonymousClass1.getClass();
                            Util.postOrRun(anonymousClass1.val$handler, new PlayerWrapper$1$$ExternalSyntheticLambda0(anonymousClass1, i4, 0));
                        }
                    };
                } else {
                    final int i4 = this.mCurrentVolume;
                    final int i5 = this.mControlType;
                    final int i6 = this.mMaxVolume;
                    this.mVolumeProviderFwk = new VolumeProvider(i5, i6, i4) { // from class: androidx.media3.session.legacy.VolumeProviderCompat$2
                        @Override // android.media.VolumeProvider
                        public final void onAdjustVolume(int i7) {
                            PlayerWrapper.AnonymousClass1 anonymousClass1 = PlayerWrapper.AnonymousClass1.this;
                            anonymousClass1.getClass();
                            Util.postOrRun(anonymousClass1.val$handler, new PlayerWrapper$1$$ExternalSyntheticLambda0(anonymousClass1, i7, 1));
                        }

                        @Override // android.media.VolumeProvider
                        public final void onSetVolumeTo(int i7) {
                            PlayerWrapper.AnonymousClass1 anonymousClass1 = PlayerWrapper.AnonymousClass1.this;
                            anonymousClass1.getClass();
                            Util.postOrRun(anonymousClass1.val$handler, new PlayerWrapper$1$$ExternalSyntheticLambda0(anonymousClass1, i7, 0));
                        }
                    };
                }
            }
            return this.mVolumeProviderFwk;
        }
    }

    public final class CurrentMediaItemOnlyTimeline extends Timeline {
        public static final Object UID = new Object();
        public final long durationUs;
        public final boolean isDynamic;
        public final boolean isSeekable;
        public final MediaItem.LiveConfiguration liveConfiguration;
        public final MediaItem mediaItem;

        public CurrentMediaItemOnlyTimeline(PlayerWrapper playerWrapper) {
            this.mediaItem = playerWrapper.getCurrentMediaItem();
            this.isSeekable = playerWrapper.isCurrentMediaItemSeekable();
            this.isDynamic = playerWrapper.isCurrentMediaItemDynamic();
            this.liveConfiguration = playerWrapper.isCurrentMediaItemLive() ? MediaItem.LiveConfiguration.UNSET : null;
            this.durationUs = Util.msToUs(playerWrapper.getContentDuration());
        }

        @Override // androidx.media3.common.Timeline
        public final int getIndexOfPeriod(Object obj) {
            return UID.equals(obj) ? 0 : -1;
        }

        @Override // androidx.media3.common.Timeline
        public final Timeline.Period getPeriod(int i, Timeline.Period period, boolean z) {
            Object obj = UID;
            period.getClass();
            period.set(obj, obj, 0, this.durationUs, 0L, AdPlaybackState.NONE, false);
            return period;
        }

        @Override // androidx.media3.common.Timeline
        public final int getPeriodCount() {
            return 1;
        }

        @Override // androidx.media3.common.Timeline
        public final Object getUidOfPeriod(int i) {
            return UID;
        }

        @Override // androidx.media3.common.Timeline
        public final Timeline.Window getWindow(int i, Timeline.Window window, long j) {
            window.set(UID, this.mediaItem, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.isSeekable, this.isDynamic, this.liveConfiguration, 0L, this.durationUs, 0, 0, 0L);
            return window;
        }

        @Override // androidx.media3.common.Timeline
        public final int getWindowCount() {
            return 1;
        }
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void addListener(Player.Listener listener) {
        verifyApplicationThread$1();
        super.addListener(listener);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void addMediaItems(List list) {
        verifyApplicationThread$1();
        super.addMediaItems(list);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void clearMediaItems() {
        verifyApplicationThread$1();
        ((Player) this.window).clearMediaItems();
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x01c6, code lost:
    
        throw new java.lang.IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01ce, code lost:
    
        throw new java.lang.IllegalArgumentException("You must specify a name to build a CustomAction");
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01d6, code lost:
    
        throw new java.lang.IllegalArgumentException("You must specify an action to build a CustomAction");
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x018e, code lost:
    
        if (r1.contains(r7) != false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0184, code lost:
    
        if (r7.commands.contains(r13) == false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0190, code lost:
    
        r1 = r12.icon;
        r7 = r13.customExtras;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0194, code lost:
    
        if (r1 == 0) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0196, code lost:
    
        r6 = new android.os.Bundle(r7);
        r6.putInt("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_COMPAT", r1);
        r7 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01a1, code lost:
    
        r1 = r13.customAction;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01a7, code lost:
    
        if (android.text.TextUtils.isEmpty(r1) != false) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01a9, code lost:
    
        r6 = r12.displayName;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01af, code lost:
    
        if (android.text.TextUtils.isEmpty(r6) != false) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01b1, code lost:
    
        r12 = r12.iconResId;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01b3, code lost:
    
        if (r12 == 0) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01b5, code lost:
    
        r3.add(new androidx.media3.session.legacy.PlaybackStateCompat.CustomAction(r1, r6, r12, r7));
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00dc A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final PlaybackStateCompat createPlaybackStateCompat() {
        int i;
        int i2;
        Player.Commands intersect;
        long j;
        int i3;
        long j2;
        long j3;
        String str;
        int i4;
        int i5 = 1;
        zacv zacvVar = this.legacyError;
        Bundle bundle = this.legacyExtras;
        if (zacvVar != null && zacvVar.zab) {
            new Bundle((Bundle) zacvVar.zaa).putAll(bundle);
            ArrayList arrayList = new ArrayList();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            String str2 = (String) zacvVar.zaa$1;
            str2.getClass();
            return new PlaybackStateCompat(7, -1L, 0L, 0.0f, 0L, zacvVar.zac, str2, elapsedRealtime, arrayList, -1L, (Bundle) zacvVar.zaa);
        }
        PlaybackException playerError = getPlayerError();
        int i6 = LegacyConversions.$r8$clinit;
        if (getPlayerError() != null) {
            i2 = 7;
        } else {
            int playbackState = getPlaybackState();
            boolean shouldShowPlayButton = Util.shouldShowPlayButton(this, true);
            if (playbackState == 1) {
                i = 0;
            } else if (playbackState == 2) {
                if (!shouldShowPlayButton) {
                    i2 = 6;
                }
                i2 = 2;
            } else if (playbackState == 3) {
                if (!shouldShowPlayButton) {
                    i2 = 3;
                }
                i2 = 2;
            } else {
                if (playbackState != 4) {
                    throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m("Unrecognized State: ", playbackState));
                }
                i = 1;
            }
            intersect = MediaUtils.intersect(this.availablePlayerCommands, getAvailableCommands());
            j = 128;
            i3 = 0;
            while (true) {
                if (i3 < intersect.flags.flags.size()) {
                    int i7 = -1;
                    if (isCommandAvailable(17)) {
                        int currentMediaItemIndex = getCurrentMediaItemIndex();
                        j3 = currentMediaItemIndex == -1 ? -1L : currentMediaItemIndex;
                    } else {
                        j3 = -1;
                    }
                    float f = getPlaybackParameters().speed;
                    float f2 = isPlaying() ? f : 0.0f;
                    Bundle bundle2 = zacvVar != null ? new Bundle((Bundle) zacvVar.zaa) : new Bundle();
                    bundle2.putAll(bundle);
                    bundle2.putFloat("EXO_SPEED", f);
                    MediaItem currentMediaItemWithCommandCheck = getCurrentMediaItemWithCommandCheck();
                    if (currentMediaItemWithCommandCheck != null) {
                        String str3 = currentMediaItemWithCommandCheck.mediaId;
                        if (!"".equals(str3)) {
                            bundle2.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str3);
                        }
                    }
                    boolean isCommandAvailable = isCommandAvailable(16);
                    long currentPosition = isCommandAvailable ? getCurrentPosition() : -1L;
                    long bufferedPosition = isCommandAvailable ? getBufferedPosition() : 0L;
                    ArrayList arrayList2 = new ArrayList();
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    List list = this.mediaButtonPreferences.isEmpty() ? this.customLayout : this.mediaButtonPreferences;
                    int i8 = 0;
                    while (i8 < list.size()) {
                        CommandButton commandButton = (CommandButton) list.get(i8);
                        SessionCommand sessionCommand = commandButton.sessionCommand;
                        if (sessionCommand != null && commandButton.isEnabled && sessionCommand.commandCode == 0) {
                            SessionCommands sessionCommands = this.availableSessionCommands;
                            Player.Commands commands = this.availablePlayerCommands;
                            if (sessionCommand != null) {
                                sessionCommands.getClass();
                            }
                            int i9 = commandButton.playerCommand;
                            if (i9 != i7) {
                            }
                            i5 = 1;
                        }
                        i8 += i5;
                        i7 = -1;
                    }
                    if (playerError != null) {
                        i4 = LegacyConversions.convertToLegacyErrorCode(playerError.errorCode);
                        str = playerError.getMessage();
                    } else if (zacvVar != null) {
                        i4 = zacvVar.zac;
                        str = (String) zacvVar.zaa$1;
                    } else {
                        str = null;
                        i4 = 0;
                    }
                    return new PlaybackStateCompat(i, currentPosition, bufferedPosition, f2, j, i4, str, elapsedRealtime2, arrayList2, j3, bundle2);
                }
                int i10 = intersect.flags.get(i3);
                if (i10 == 1) {
                    j2 = 518;
                } else if (i10 == 2) {
                    j2 = 16384;
                } else if (i10 == 3) {
                    j2 = 1;
                } else if (i10 != 31) {
                    switch (i10) {
                        case OffsetKt.Right /* 5 */:
                            j2 = 256;
                            break;
                        case OffsetKt.End /* 6 */:
                        case 7:
                            j2 = 16;
                            break;
                        case 8:
                        case OffsetKt.Start /* 9 */:
                            j2 = 32;
                            break;
                        case OffsetKt.Left /* 10 */:
                            j2 = 4096;
                            break;
                        case 11:
                            j2 = 8;
                            break;
                        case 12:
                            j2 = 64;
                            break;
                        case 13:
                            j2 = 4194304;
                            break;
                        case 14:
                            j2 = 2621440;
                            break;
                        case OffsetKt.Horizontal /* 15 */:
                            j2 = 262144;
                            break;
                    }
                } else {
                    j2 = 240640;
                }
                j |= j2;
                i3++;
            }
        }
        i = i2;
        intersect = MediaUtils.intersect(this.availablePlayerCommands, getAvailableCommands());
        j = 128;
        i3 = 0;
        while (true) {
            if (i3 < intersect.flags.flags.size()) {
            }
            j |= j2;
            i3++;
        }
    }

    public final PlayerInfo createPlayerInfoForBundling() {
        return new PlayerInfo(getPlayerError(), 0, createSessionPositionInfoForBundling(), createPositionInfoForBundling(), createPositionInfoForBundling(), 0, getPlaybackParameters(), getRepeatMode(), getShuffleModeEnabled(), getVideoSize(), getCurrentTimelineWithCommandCheck(), 0, isCommandAvailable(18) ? getPlaylistMetadata() : MediaMetadata.EMPTY, isCommandAvailable(22) ? getVolume() : 0.0f, isCommandAvailable(21) ? getAudioAttributes() : AudioAttributes.DEFAULT, isCommandAvailable(28) ? getCurrentCues() : CueGroup.EMPTY_TIME_ZERO, getDeviceInfo(), isCommandAvailable(23) ? getDeviceVolume() : 0, isDeviceMutedWithCommandCheck(), getPlayWhenReady(), 1, getPlaybackSuppressionReason(), getPlaybackState(), isPlaying(), isLoading(), getMediaMetadataWithCommandCheck(), getSeekBackIncrement(), getSeekForwardIncrement(), getMaxSeekToPreviousPosition(), isCommandAvailable(30) ? getCurrentTracks() : Tracks.EMPTY, getTrackSelectionParameters());
    }

    public final Player.PositionInfo createPositionInfoForBundling() {
        boolean isCommandAvailable = isCommandAvailable(16);
        boolean isCommandAvailable2 = isCommandAvailable(17);
        return new Player.PositionInfo(null, isCommandAvailable2 ? getCurrentMediaItemIndex() : 0, isCommandAvailable ? getCurrentMediaItem() : null, null, isCommandAvailable2 ? getCurrentPeriodIndex() : 0, isCommandAvailable ? getCurrentPosition() : 0L, isCommandAvailable ? getContentPosition() : 0L, isCommandAvailable ? getCurrentAdGroupIndex() : -1, isCommandAvailable ? getCurrentAdIndexInAdGroup() : -1);
    }

    public final SessionPositionInfo createSessionPositionInfoForBundling() {
        boolean isCommandAvailable = isCommandAvailable(16);
        return new SessionPositionInfo(createPositionInfoForBundling(), isCommandAvailable && isPlayingAd(), SystemClock.elapsedRealtime(), isCommandAvailable ? getDuration() : -9223372036854775807L, isCommandAvailable ? getBufferedPosition() : 0L, isCommandAvailable ? getBufferedPercentage() : 0, isCommandAvailable ? getTotalBufferedDuration() : 0L, isCommandAvailable ? getCurrentLiveOffset() : -9223372036854775807L, isCommandAvailable ? getContentDuration() : -9223372036854775807L, isCommandAvailable ? getContentBufferedPosition() : 0L);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void decreaseDeviceVolume() {
        verifyApplicationThread$1();
        super.decreaseDeviceVolume();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final AudioAttributes getAudioAttributes() {
        verifyApplicationThread$1();
        return ((Player) this.window).getAudioAttributes();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final Player.Commands getAvailableCommands() {
        verifyApplicationThread$1();
        return ((Player) this.window).getAvailableCommands();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final int getBufferedPercentage() {
        verifyApplicationThread$1();
        return ((Player) this.window).getBufferedPercentage();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final long getBufferedPosition() {
        verifyApplicationThread$1();
        return ((Player) this.window).getBufferedPosition();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final long getContentBufferedPosition() {
        verifyApplicationThread$1();
        return ((Player) this.window).getContentBufferedPosition();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final long getContentDuration() {
        verifyApplicationThread$1();
        return ((Player) this.window).getContentDuration();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final long getContentPosition() {
        verifyApplicationThread$1();
        return super.getContentPosition();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final int getCurrentAdGroupIndex() {
        verifyApplicationThread$1();
        return super.getCurrentAdGroupIndex();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final int getCurrentAdIndexInAdGroup() {
        verifyApplicationThread$1();
        return super.getCurrentAdIndexInAdGroup();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final CueGroup getCurrentCues() {
        verifyApplicationThread$1();
        return super.getCurrentCues();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final long getCurrentLiveOffset() {
        verifyApplicationThread$1();
        return ((Player) this.window).getCurrentLiveOffset();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final MediaItem getCurrentMediaItem() {
        verifyApplicationThread$1();
        return ((Player) this.window).getCurrentMediaItem();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final int getCurrentMediaItemIndex() {
        verifyApplicationThread$1();
        return super.getCurrentMediaItemIndex();
    }

    public final MediaItem getCurrentMediaItemWithCommandCheck() {
        if (isCommandAvailable(16)) {
            return getCurrentMediaItem();
        }
        return null;
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final int getCurrentPeriodIndex() {
        verifyApplicationThread$1();
        return super.getCurrentPeriodIndex();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final long getCurrentPosition() {
        verifyApplicationThread$1();
        return super.getCurrentPosition();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final Timeline getCurrentTimeline() {
        verifyApplicationThread$1();
        return super.getCurrentTimeline();
    }

    public final Timeline getCurrentTimelineWithCommandCheck() {
        return isCommandAvailable(17) ? getCurrentTimeline() : isCommandAvailable(16) ? new CurrentMediaItemOnlyTimeline(this) : Timeline.EMPTY;
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final Tracks getCurrentTracks() {
        verifyApplicationThread$1();
        return super.getCurrentTracks();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final DeviceInfo getDeviceInfo() {
        verifyApplicationThread$1();
        return ((Player) this.window).getDeviceInfo();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final int getDeviceVolume() {
        verifyApplicationThread$1();
        return ((Player) this.window).getDeviceVolume();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final long getDuration() {
        verifyApplicationThread$1();
        return ((Player) this.window).getDuration();
    }

    @Override // androidx.media3.common.Player
    public final long getMaxSeekToPreviousPosition() {
        verifyApplicationThread$1();
        return ((Player) this.window).getMaxSeekToPreviousPosition();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final MediaMetadata getMediaMetadata() {
        verifyApplicationThread$1();
        return ((Player) this.window).getMediaMetadata();
    }

    public final MediaMetadata getMediaMetadataWithCommandCheck() {
        return isCommandAvailable(18) ? getMediaMetadata() : MediaMetadata.EMPTY;
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final boolean getPlayWhenReady() {
        verifyApplicationThread$1();
        return super.getPlayWhenReady();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final PlaybackParameters getPlaybackParameters() {
        verifyApplicationThread$1();
        return super.getPlaybackParameters();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final int getPlaybackState() {
        verifyApplicationThread$1();
        return super.getPlaybackState();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final int getPlaybackSuppressionReason() {
        verifyApplicationThread$1();
        return super.getPlaybackSuppressionReason();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final PlaybackException getPlayerError() {
        verifyApplicationThread$1();
        return super.getPlayerError();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final MediaMetadata getPlaylistMetadata() {
        verifyApplicationThread$1();
        return ((Player) this.window).getPlaylistMetadata();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final int getRepeatMode() {
        verifyApplicationThread$1();
        return super.getRepeatMode();
    }

    @Override // androidx.media3.common.Player
    public final long getSeekBackIncrement() {
        verifyApplicationThread$1();
        return ((Player) this.window).getSeekBackIncrement();
    }

    @Override // androidx.media3.common.Player
    public final long getSeekForwardIncrement() {
        verifyApplicationThread$1();
        return ((Player) this.window).getSeekForwardIncrement();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final boolean getShuffleModeEnabled() {
        verifyApplicationThread$1();
        return super.getShuffleModeEnabled();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final long getTotalBufferedDuration() {
        verifyApplicationThread$1();
        return super.getTotalBufferedDuration();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final TrackSelectionParameters getTrackSelectionParameters() {
        verifyApplicationThread$1();
        return super.getTrackSelectionParameters();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final VideoSize getVideoSize() {
        verifyApplicationThread$1();
        return super.getVideoSize();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final float getVolume() {
        verifyApplicationThread$1();
        return super.getVolume();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final boolean hasNextMediaItem() {
        verifyApplicationThread$1();
        return super.hasNextMediaItem();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final boolean hasPreviousMediaItem() {
        verifyApplicationThread$1();
        return super.hasPreviousMediaItem();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void increaseDeviceVolume() {
        verifyApplicationThread$1();
        super.increaseDeviceVolume();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final boolean isCommandAvailable(int i) {
        verifyApplicationThread$1();
        return ((Player) this.window).isCommandAvailable(i);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final boolean isCurrentMediaItemDynamic() {
        verifyApplicationThread$1();
        return ((Player) this.window).isCurrentMediaItemDynamic();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final boolean isCurrentMediaItemLive() {
        verifyApplicationThread$1();
        return ((Player) this.window).isCurrentMediaItemLive();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final boolean isCurrentMediaItemSeekable() {
        verifyApplicationThread$1();
        return ((Player) this.window).isCurrentMediaItemSeekable();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final boolean isDeviceMuted() {
        verifyApplicationThread$1();
        return super.isDeviceMuted();
    }

    public final boolean isDeviceMutedWithCommandCheck() {
        return isCommandAvailable(23) && isDeviceMuted();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final boolean isLoading() {
        verifyApplicationThread$1();
        return ((Player) this.window).isLoading();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final boolean isPlaying() {
        verifyApplicationThread$1();
        return super.isPlaying();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final boolean isPlayingAd() {
        verifyApplicationThread$1();
        return super.isPlayingAd();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void moveMediaItem(int i, int i2) {
        verifyApplicationThread$1();
        ((Player) this.window).moveMediaItem(i, i2);
    }

    @Override // androidx.media3.common.Player
    public final void moveMediaItems(int i, int i2, int i3) {
        verifyApplicationThread$1();
        ((Player) this.window).moveMediaItems(i, i2, i3);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void pause() {
        verifyApplicationThread$1();
        ((Player) this.window).pause();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void play() {
        verifyApplicationThread$1();
        ((Player) this.window).play();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void prepare() {
        verifyApplicationThread$1();
        super.prepare();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void removeListener(Player.Listener listener) {
        verifyApplicationThread$1();
        super.removeListener(listener);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void removeMediaItem(int i) {
        verifyApplicationThread$1();
        ((Player) this.window).removeMediaItem(i);
    }

    @Override // androidx.media3.common.Player
    public final void removeMediaItems(int i, int i2) {
        verifyApplicationThread$1();
        ((Player) this.window).removeMediaItems(i, i2);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void replaceMediaItem(int i, MediaItem mediaItem) {
        verifyApplicationThread$1();
        super.replaceMediaItem(i, mediaItem);
    }

    @Override // androidx.media3.common.Player
    public final void replaceMediaItems(int i, int i2, List list) {
        verifyApplicationThread$1();
        ((Player) this.window).replaceMediaItems(i, i2, list);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void seekBack() {
        verifyApplicationThread$1();
        super.seekBack();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void seekForward() {
        verifyApplicationThread$1();
        super.seekForward();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void seekTo(long j) {
        verifyApplicationThread$1();
        ((Player) this.window).seekTo(j);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void seekToDefaultPosition(int i) {
        verifyApplicationThread$1();
        super.seekToDefaultPosition(i);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void seekToNext() {
        verifyApplicationThread$1();
        super.seekToNext();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void seekToNextMediaItem() {
        verifyApplicationThread$1();
        super.seekToNextMediaItem();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void seekToPrevious() {
        verifyApplicationThread$1();
        super.seekToPrevious();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void seekToPreviousMediaItem() {
        verifyApplicationThread$1();
        super.seekToPreviousMediaItem();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void setDeviceMuted(boolean z) {
        verifyApplicationThread$1();
        super.setDeviceMuted(z);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void setDeviceVolume(int i) {
        verifyApplicationThread$1();
        super.setDeviceVolume(i);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void setMediaItem(MediaItem mediaItem, long j) {
        verifyApplicationThread$1();
        ((Player) this.window).setMediaItem(mediaItem, j);
    }

    @Override // androidx.media3.common.Player
    public final void setMediaItems(List list) {
        verifyApplicationThread$1();
        ((Player) this.window).setMediaItems(list);
    }

    @Override // androidx.media3.common.Player
    public final void setPlayWhenReady(boolean z) {
        verifyApplicationThread$1();
        ((Player) this.window).setPlayWhenReady(z);
    }

    @Override // androidx.media3.common.Player
    public final void setPlaybackParameters(PlaybackParameters playbackParameters) {
        verifyApplicationThread$1();
        ((Player) this.window).setPlaybackParameters(playbackParameters);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void setPlaybackSpeed(float f) {
        verifyApplicationThread$1();
        super.setPlaybackSpeed(f);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void setPlaylistMetadata(MediaMetadata mediaMetadata) {
        verifyApplicationThread$1();
        super.setPlaylistMetadata(mediaMetadata);
    }

    @Override // androidx.media3.common.Player
    public final void setRepeatMode(int i) {
        verifyApplicationThread$1();
        ((Player) this.window).setRepeatMode(i);
    }

    @Override // androidx.media3.common.Player
    public final void setShuffleModeEnabled(boolean z) {
        verifyApplicationThread$1();
        ((Player) this.window).setShuffleModeEnabled(z);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void setTrackSelectionParameters(TrackSelectionParameters trackSelectionParameters) {
        verifyApplicationThread$1();
        super.setTrackSelectionParameters(trackSelectionParameters);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void setVideoSurface(Surface surface) {
        verifyApplicationThread$1();
        super.setVideoSurface(surface);
    }

    @Override // androidx.media3.common.Player
    public final void setVolume(float f) {
        verifyApplicationThread$1();
        ((Player) this.window).setVolume(f);
    }

    @Override // androidx.media3.common.Player
    public final void stop() {
        verifyApplicationThread$1();
        ((Player) this.window).stop();
    }

    public final void verifyApplicationThread$1() {
        Log.checkState(Looper.myLooper() == ((Player) this.window).getApplicationLooper());
    }

    @Override // androidx.media3.common.Player
    public final void addMediaItems(int i, List list) {
        verifyApplicationThread$1();
        ((Player) this.window).addMediaItems(i, list);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void decreaseDeviceVolume(int i) {
        verifyApplicationThread$1();
        super.decreaseDeviceVolume(i);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void increaseDeviceVolume(int i) {
        verifyApplicationThread$1();
        super.increaseDeviceVolume(i);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void seekTo(long j, int i) {
        verifyApplicationThread$1();
        ((Player) this.window).seekTo(j, i);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void seekToDefaultPosition() {
        verifyApplicationThread$1();
        super.seekToDefaultPosition();
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void setDeviceMuted(int i, boolean z) {
        verifyApplicationThread$1();
        super.setDeviceMuted(i, z);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void setDeviceVolume(int i, int i2) {
        verifyApplicationThread$1();
        super.setDeviceVolume(i, i2);
    }

    @Override // androidx.media3.common.BasePlayer, androidx.media3.common.Player
    public final void setMediaItem(MediaItem mediaItem) {
        verifyApplicationThread$1();
        super.setMediaItem(mediaItem);
    }

    @Override // androidx.media3.common.Player
    public final void setMediaItems(List list, int i, long j) {
        verifyApplicationThread$1();
        ((Player) this.window).setMediaItems(list, i, j);
    }
}
