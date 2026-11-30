package androidx.media3.common;

import android.os.Looper;
import android.os.SystemClock;
import android.view.Surface;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.ExoPlayerImpl;
import coil.ImageLoader$Builder;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.collect.ImmutableList;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes.dex */
public abstract class BasePlayer implements Player {
    public final /* synthetic */ int $r8$classId;
    public Object window;

    public /* synthetic */ BasePlayer(int i, Object obj) {
        this.$r8$classId = i;
        this.window = obj;
    }

    @Override // androidx.media3.common.Player
    public void addListener(Player.Listener listener) {
        ((Player) this.window).addListener(new ForwardingPlayer$ForwardingListener(this, listener));
    }

    @Override // androidx.media3.common.Player
    public void addMediaItems(List list) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((ExoPlayerImpl) this).addMediaItems(Integer.MAX_VALUE, list);
                break;
            default:
                ((Player) this.window).addMediaItems(list);
                break;
        }
    }

    public abstract void apply(ImageLoader$Builder imageLoader$Builder);

    @Override // androidx.media3.common.Player
    public boolean canAdvertiseSession() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return true;
            default:
                return ((Player) this.window).canAdvertiseSession();
        }
    }

    @Override // androidx.media3.common.Player
    public void clearMediaItems() {
        ((ExoPlayerImpl) this).removeMediaItems(0, Integer.MAX_VALUE);
    }

    @Override // androidx.media3.common.Player
    public void decreaseDeviceVolume() {
        ((Player) this.window).decreaseDeviceVolume();
    }

    @Override // androidx.media3.common.Player
    public Looper getApplicationLooper() {
        return ((Player) this.window).getApplicationLooper();
    }

    @Override // androidx.media3.common.Player
    public AudioAttributes getAudioAttributes() {
        return ((Player) this.window).getAudioAttributes();
    }

    @Override // androidx.media3.common.Player
    public Player.Commands getAvailableCommands() {
        return ((Player) this.window).getAvailableCommands();
    }

    @Override // androidx.media3.common.Player
    public int getBufferedPercentage() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ExoPlayerImpl exoPlayerImpl = (ExoPlayerImpl) this;
                long bufferedPosition = exoPlayerImpl.getBufferedPosition();
                long duration = exoPlayerImpl.getDuration();
                if (bufferedPosition == -9223372036854775807L || duration == -9223372036854775807L) {
                    return 0;
                }
                if (duration == 0) {
                    return 100;
                }
                return Util.constrainValue((int) ((bufferedPosition * 100) / duration), 0, 100);
            default:
                return ((Player) this.window).getBufferedPercentage();
        }
    }

    @Override // androidx.media3.common.Player
    public long getBufferedPosition() {
        return ((Player) this.window).getBufferedPosition();
    }

    public String getClassName() {
        return null;
    }

    @Override // androidx.media3.common.Player
    public long getContentBufferedPosition() {
        return ((Player) this.window).getContentBufferedPosition();
    }

    @Override // androidx.media3.common.Player
    public long getContentDuration() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ExoPlayerImpl exoPlayerImpl = (ExoPlayerImpl) this;
                Timeline currentTimeline = exoPlayerImpl.getCurrentTimeline();
                if (currentTimeline.isEmpty()) {
                    return -9223372036854775807L;
                }
                return Util.usToMs(currentTimeline.getWindow(exoPlayerImpl.getCurrentMediaItemIndex(), (Timeline.Window) this.window, 0L).durationUs);
            default:
                return ((Player) this.window).getContentDuration();
        }
    }

    @Override // androidx.media3.common.Player
    public long getContentPosition() {
        return ((Player) this.window).getContentPosition();
    }

    @Override // androidx.media3.common.Player
    public int getCurrentAdGroupIndex() {
        return ((Player) this.window).getCurrentAdGroupIndex();
    }

    @Override // androidx.media3.common.Player
    public int getCurrentAdIndexInAdGroup() {
        return ((Player) this.window).getCurrentAdIndexInAdGroup();
    }

    @Override // androidx.media3.common.Player
    public CueGroup getCurrentCues() {
        return ((Player) this.window).getCurrentCues();
    }

    @Override // androidx.media3.common.Player
    public long getCurrentLiveOffset() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ExoPlayerImpl exoPlayerImpl = (ExoPlayerImpl) this;
                Timeline currentTimeline = exoPlayerImpl.getCurrentTimeline();
                if (currentTimeline.isEmpty()) {
                    return -9223372036854775807L;
                }
                int currentMediaItemIndex = exoPlayerImpl.getCurrentMediaItemIndex();
                Timeline.Window window = (Timeline.Window) this.window;
                if (currentTimeline.getWindow(currentMediaItemIndex, window, 0L).windowStartTimeMs == -9223372036854775807L) {
                    return -9223372036854775807L;
                }
                long j = window.elapsedRealtimeEpochOffsetMs;
                return ((j == -9223372036854775807L ? System.currentTimeMillis() : j + SystemClock.elapsedRealtime()) - window.windowStartTimeMs) - exoPlayerImpl.getContentPosition();
            default:
                return ((Player) this.window).getCurrentLiveOffset();
        }
    }

    @Override // androidx.media3.common.Player
    public MediaItem getCurrentMediaItem() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ExoPlayerImpl exoPlayerImpl = (ExoPlayerImpl) this;
                Timeline currentTimeline = exoPlayerImpl.getCurrentTimeline();
                if (currentTimeline.isEmpty()) {
                    return null;
                }
                return currentTimeline.getWindow(exoPlayerImpl.getCurrentMediaItemIndex(), (Timeline.Window) this.window, 0L).mediaItem;
            default:
                return ((Player) this.window).getCurrentMediaItem();
        }
    }

    @Override // androidx.media3.common.Player
    public int getCurrentMediaItemIndex() {
        return ((Player) this.window).getCurrentMediaItemIndex();
    }

    @Override // androidx.media3.common.Player
    public int getCurrentPeriodIndex() {
        return ((Player) this.window).getCurrentPeriodIndex();
    }

    @Override // androidx.media3.common.Player
    public long getCurrentPosition() {
        return ((Player) this.window).getCurrentPosition();
    }

    @Override // androidx.media3.common.Player
    public Timeline getCurrentTimeline() {
        return ((Player) this.window).getCurrentTimeline();
    }

    @Override // androidx.media3.common.Player
    public Tracks getCurrentTracks() {
        return ((Player) this.window).getCurrentTracks();
    }

    @Override // androidx.media3.common.Player
    public DeviceInfo getDeviceInfo() {
        return ((Player) this.window).getDeviceInfo();
    }

    @Override // androidx.media3.common.Player
    public int getDeviceVolume() {
        return ((Player) this.window).getDeviceVolume();
    }

    @Override // androidx.media3.common.Player
    public long getDuration() {
        return ((Player) this.window).getDuration();
    }

    public MediaItem getMediaItemAt(int i) {
        return ((ExoPlayerImpl) this).getCurrentTimeline().getWindow(i, (Timeline.Window) this.window, 0L).mediaItem;
    }

    public int getMediaItemCount() {
        return ((ExoPlayerImpl) this).getCurrentTimeline().getWindowCount();
    }

    @Override // androidx.media3.common.Player
    public MediaMetadata getMediaMetadata() {
        return ((Player) this.window).getMediaMetadata();
    }

    @Override // androidx.media3.common.Player
    public boolean getPlayWhenReady() {
        return ((Player) this.window).getPlayWhenReady();
    }

    @Override // androidx.media3.common.Player
    public PlaybackParameters getPlaybackParameters() {
        return ((Player) this.window).getPlaybackParameters();
    }

    @Override // androidx.media3.common.Player
    public int getPlaybackState() {
        return ((Player) this.window).getPlaybackState();
    }

    @Override // androidx.media3.common.Player
    public int getPlaybackSuppressionReason() {
        return ((Player) this.window).getPlaybackSuppressionReason();
    }

    @Override // androidx.media3.common.Player
    public PlaybackException getPlayerError() {
        return ((Player) this.window).getPlayerError();
    }

    @Override // androidx.media3.common.Player
    public MediaMetadata getPlaylistMetadata() {
        return ((Player) this.window).getPlaylistMetadata();
    }

    @Override // androidx.media3.common.Player
    public int getRepeatMode() {
        return ((Player) this.window).getRepeatMode();
    }

    @Override // androidx.media3.common.Player
    public boolean getShuffleModeEnabled() {
        return ((Player) this.window).getShuffleModeEnabled();
    }

    @Override // androidx.media3.common.Player
    public long getTotalBufferedDuration() {
        return ((Player) this.window).getTotalBufferedDuration();
    }

    @Override // androidx.media3.common.Player
    public TrackSelectionParameters getTrackSelectionParameters() {
        return ((Player) this.window).getTrackSelectionParameters();
    }

    @Override // androidx.media3.common.Player
    public VideoSize getVideoSize() {
        return ((Player) this.window).getVideoSize();
    }

    @Override // androidx.media3.common.Player
    public float getVolume() {
        return ((Player) this.window).getVolume();
    }

    @Override // androidx.media3.common.Player
    public boolean hasNextMediaItem() {
        int nextWindowIndex;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ExoPlayerImpl exoPlayerImpl = (ExoPlayerImpl) this;
                Timeline currentTimeline = exoPlayerImpl.getCurrentTimeline();
                if (currentTimeline.isEmpty()) {
                    nextWindowIndex = -1;
                } else {
                    int currentMediaItemIndex = exoPlayerImpl.getCurrentMediaItemIndex();
                    exoPlayerImpl.verifyApplicationThread();
                    int i = exoPlayerImpl.repeatMode;
                    if (i == 1) {
                        i = 0;
                    }
                    exoPlayerImpl.verifyApplicationThread();
                    nextWindowIndex = currentTimeline.getNextWindowIndex(currentMediaItemIndex, i, exoPlayerImpl.shuffleModeEnabled);
                }
                return nextWindowIndex != -1;
            default:
                return ((Player) this.window).hasNextMediaItem();
        }
    }

    @Override // androidx.media3.common.Player
    public boolean hasPreviousMediaItem() {
        int previousWindowIndex;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ExoPlayerImpl exoPlayerImpl = (ExoPlayerImpl) this;
                Timeline currentTimeline = exoPlayerImpl.getCurrentTimeline();
                if (currentTimeline.isEmpty()) {
                    previousWindowIndex = -1;
                } else {
                    int currentMediaItemIndex = exoPlayerImpl.getCurrentMediaItemIndex();
                    exoPlayerImpl.verifyApplicationThread();
                    int i = exoPlayerImpl.repeatMode;
                    if (i == 1) {
                        i = 0;
                    }
                    exoPlayerImpl.verifyApplicationThread();
                    previousWindowIndex = currentTimeline.getPreviousWindowIndex(currentMediaItemIndex, i, exoPlayerImpl.shuffleModeEnabled);
                }
                return previousWindowIndex != -1;
            default:
                return ((Player) this.window).hasPreviousMediaItem();
        }
    }

    public void ignoreSeek() {
        ((ExoPlayerImpl) this).verifyApplicationThread();
    }

    @Override // androidx.media3.common.Player
    public void increaseDeviceVolume() {
        ((Player) this.window).increaseDeviceVolume();
    }

    @Override // androidx.media3.common.Player
    public boolean isCommandAvailable(int i) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ExoPlayerImpl exoPlayerImpl = (ExoPlayerImpl) this;
                exoPlayerImpl.verifyApplicationThread();
                return exoPlayerImpl.availableCommands.contains(i);
            default:
                return ((Player) this.window).isCommandAvailable(i);
        }
    }

    @Override // androidx.media3.common.Player
    public boolean isCurrentMediaItemDynamic() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ExoPlayerImpl exoPlayerImpl = (ExoPlayerImpl) this;
                Timeline currentTimeline = exoPlayerImpl.getCurrentTimeline();
                return !currentTimeline.isEmpty() && currentTimeline.getWindow(exoPlayerImpl.getCurrentMediaItemIndex(), (Timeline.Window) this.window, 0L).isDynamic;
            default:
                return ((Player) this.window).isCurrentMediaItemDynamic();
        }
    }

    @Override // androidx.media3.common.Player
    public boolean isCurrentMediaItemLive() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ExoPlayerImpl exoPlayerImpl = (ExoPlayerImpl) this;
                Timeline currentTimeline = exoPlayerImpl.getCurrentTimeline();
                return !currentTimeline.isEmpty() && currentTimeline.getWindow(exoPlayerImpl.getCurrentMediaItemIndex(), (Timeline.Window) this.window, 0L).isLive();
            default:
                return ((Player) this.window).isCurrentMediaItemLive();
        }
    }

    @Override // androidx.media3.common.Player
    public boolean isCurrentMediaItemSeekable() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ExoPlayerImpl exoPlayerImpl = (ExoPlayerImpl) this;
                Timeline currentTimeline = exoPlayerImpl.getCurrentTimeline();
                return !currentTimeline.isEmpty() && currentTimeline.getWindow(exoPlayerImpl.getCurrentMediaItemIndex(), (Timeline.Window) this.window, 0L).isSeekable;
            default:
                return ((Player) this.window).isCurrentMediaItemSeekable();
        }
    }

    @Override // androidx.media3.common.Player
    public boolean isDeviceMuted() {
        return ((Player) this.window).isDeviceMuted();
    }

    @Override // androidx.media3.common.Player
    public boolean isLoading() {
        return ((Player) this.window).isLoading();
    }

    @Override // androidx.media3.common.Player
    public boolean isPlaying() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ExoPlayerImpl exoPlayerImpl = (ExoPlayerImpl) this;
                return exoPlayerImpl.getPlaybackState() == 3 && exoPlayerImpl.getPlayWhenReady() && exoPlayerImpl.getPlaybackSuppressionReason() == 0;
            default:
                return ((Player) this.window).isPlaying();
        }
    }

    @Override // androidx.media3.common.Player
    public boolean isPlayingAd() {
        return ((Player) this.window).isPlayingAd();
    }

    @Override // androidx.media3.common.Player
    public void moveMediaItem(int i, int i2) {
        if (i != i2) {
            ((ExoPlayerImpl) this).moveMediaItems(i, i + 1, i2);
        }
    }

    @Override // androidx.media3.common.Player
    public void pause() {
        ((ExoPlayerImpl) this).setPlayWhenReady(false);
    }

    @Override // androidx.media3.common.Player
    public void play() {
        ((ExoPlayerImpl) this).setPlayWhenReady(true);
    }

    @Override // androidx.media3.common.Player
    public void prepare() {
        ((Player) this.window).prepare();
    }

    @Override // androidx.media3.common.Player
    public void removeListener(Player.Listener listener) {
        ((Player) this.window).removeListener(new ForwardingPlayer$ForwardingListener(this, listener));
    }

    @Override // androidx.media3.common.Player
    public void removeMediaItem(int i) {
        ((ExoPlayerImpl) this).removeMediaItems(i, i + 1);
    }

    @Override // androidx.media3.common.Player
    public void replaceMediaItem(int i, MediaItem mediaItem) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((ExoPlayerImpl) this).replaceMediaItems(i, i + 1, ImmutableList.of((Object) mediaItem));
                break;
            default:
                ((Player) this.window).replaceMediaItem(i, mediaItem);
                break;
        }
    }

    @Override // androidx.media3.common.Player
    public void seekBack() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ExoPlayerImpl exoPlayerImpl = (ExoPlayerImpl) this;
                exoPlayerImpl.verifyApplicationThread();
                seekToOffset(-exoPlayerImpl.seekBackIncrementMs, 11);
                break;
            default:
                ((Player) this.window).seekBack();
                break;
        }
    }

    @Override // androidx.media3.common.Player
    public void seekForward() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ExoPlayerImpl exoPlayerImpl = (ExoPlayerImpl) this;
                exoPlayerImpl.verifyApplicationThread();
                seekToOffset(exoPlayerImpl.seekForwardIncrementMs, 12);
                break;
            default:
                ((Player) this.window).seekForward();
                break;
        }
    }

    public abstract void seekTo(int i, long j, boolean z);

    @Override // androidx.media3.common.Player
    public void seekTo(long j, int i) {
        seekTo(i, j, false);
    }

    @Override // androidx.media3.common.Player
    public void seekToDefaultPosition() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                seekTo(((ExoPlayerImpl) this).getCurrentMediaItemIndex(), -9223372036854775807L, false);
                break;
            default:
                ((Player) this.window).seekToDefaultPosition();
                break;
        }
    }

    @Override // androidx.media3.common.Player
    public void seekToNext() {
        int nextWindowIndex;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ExoPlayerImpl exoPlayerImpl = (ExoPlayerImpl) this;
                if (!exoPlayerImpl.getCurrentTimeline().isEmpty() && !exoPlayerImpl.isPlayingAd()) {
                    if (!hasNextMediaItem()) {
                        if (!isCurrentMediaItemLive() || !isCurrentMediaItemDynamic()) {
                            ignoreSeek();
                            break;
                        } else {
                            seekTo(exoPlayerImpl.getCurrentMediaItemIndex(), -9223372036854775807L, false);
                            break;
                        }
                    } else {
                        Timeline currentTimeline = exoPlayerImpl.getCurrentTimeline();
                        if (currentTimeline.isEmpty()) {
                            nextWindowIndex = -1;
                        } else {
                            int currentMediaItemIndex = exoPlayerImpl.getCurrentMediaItemIndex();
                            exoPlayerImpl.verifyApplicationThread();
                            int i = exoPlayerImpl.repeatMode;
                            if (i == 1) {
                                i = 0;
                            }
                            exoPlayerImpl.verifyApplicationThread();
                            nextWindowIndex = currentTimeline.getNextWindowIndex(currentMediaItemIndex, i, exoPlayerImpl.shuffleModeEnabled);
                        }
                        if (nextWindowIndex != -1) {
                            if (nextWindowIndex != exoPlayerImpl.getCurrentMediaItemIndex()) {
                                seekTo(nextWindowIndex, -9223372036854775807L, false);
                                break;
                            } else {
                                seekTo(exoPlayerImpl.getCurrentMediaItemIndex(), -9223372036854775807L, true);
                                break;
                            }
                        } else {
                            ignoreSeek();
                            break;
                        }
                    }
                } else {
                    ignoreSeek();
                    break;
                }
                break;
            default:
                ((Player) this.window).seekToNext();
                break;
        }
    }

    @Override // androidx.media3.common.Player
    public void seekToNextMediaItem() {
        int nextWindowIndex;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ExoPlayerImpl exoPlayerImpl = (ExoPlayerImpl) this;
                Timeline currentTimeline = exoPlayerImpl.getCurrentTimeline();
                if (currentTimeline.isEmpty()) {
                    nextWindowIndex = -1;
                } else {
                    int currentMediaItemIndex = exoPlayerImpl.getCurrentMediaItemIndex();
                    exoPlayerImpl.verifyApplicationThread();
                    int i = exoPlayerImpl.repeatMode;
                    if (i == 1) {
                        i = 0;
                    }
                    exoPlayerImpl.verifyApplicationThread();
                    nextWindowIndex = currentTimeline.getNextWindowIndex(currentMediaItemIndex, i, exoPlayerImpl.shuffleModeEnabled);
                }
                if (nextWindowIndex != -1) {
                    if (nextWindowIndex != exoPlayerImpl.getCurrentMediaItemIndex()) {
                        seekTo(nextWindowIndex, -9223372036854775807L, false);
                        break;
                    } else {
                        seekTo(exoPlayerImpl.getCurrentMediaItemIndex(), -9223372036854775807L, true);
                        break;
                    }
                } else {
                    ignoreSeek();
                    break;
                }
            default:
                ((Player) this.window).seekToNextMediaItem();
                break;
        }
    }

    public void seekToOffset(long j, int i) {
        ExoPlayerImpl exoPlayerImpl = (ExoPlayerImpl) this;
        long currentPosition = exoPlayerImpl.getCurrentPosition() + j;
        long duration = exoPlayerImpl.getDuration();
        if (duration != -9223372036854775807L) {
            currentPosition = Math.min(currentPosition, duration);
        }
        seekTo(exoPlayerImpl.getCurrentMediaItemIndex(), Math.max(currentPosition, 0L), false);
    }

    @Override // androidx.media3.common.Player
    public void seekToPrevious() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ExoPlayerImpl exoPlayerImpl = (ExoPlayerImpl) this;
                if (!exoPlayerImpl.getCurrentTimeline().isEmpty() && !exoPlayerImpl.isPlayingAd()) {
                    boolean hasPreviousMediaItem = hasPreviousMediaItem();
                    if (isCurrentMediaItemLive() && !isCurrentMediaItemSeekable()) {
                        if (!hasPreviousMediaItem) {
                            ignoreSeek();
                            break;
                        } else {
                            seekToPreviousMediaItemInternal(7);
                            break;
                        }
                    } else {
                        if (hasPreviousMediaItem) {
                            long currentPosition = exoPlayerImpl.getCurrentPosition();
                            exoPlayerImpl.verifyApplicationThread();
                            if (currentPosition <= exoPlayerImpl.maxSeekToPreviousPositionMs) {
                                seekToPreviousMediaItemInternal(7);
                                break;
                            }
                        }
                        seekTo(exoPlayerImpl.getCurrentMediaItemIndex(), 0L, false);
                        break;
                    }
                } else {
                    ignoreSeek();
                    break;
                }
                break;
            default:
                ((Player) this.window).seekToPrevious();
                break;
        }
    }

    @Override // androidx.media3.common.Player
    public void seekToPreviousMediaItem() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                seekToPreviousMediaItemInternal(6);
                break;
            default:
                ((Player) this.window).seekToPreviousMediaItem();
                break;
        }
    }

    public void seekToPreviousMediaItemInternal(int i) {
        int previousWindowIndex;
        ExoPlayerImpl exoPlayerImpl = (ExoPlayerImpl) this;
        Timeline currentTimeline = exoPlayerImpl.getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            previousWindowIndex = -1;
        } else {
            int currentMediaItemIndex = exoPlayerImpl.getCurrentMediaItemIndex();
            exoPlayerImpl.verifyApplicationThread();
            int i2 = exoPlayerImpl.repeatMode;
            if (i2 == 1) {
                i2 = 0;
            }
            exoPlayerImpl.verifyApplicationThread();
            previousWindowIndex = currentTimeline.getPreviousWindowIndex(currentMediaItemIndex, i2, exoPlayerImpl.shuffleModeEnabled);
        }
        if (previousWindowIndex == -1) {
            ignoreSeek();
        } else if (previousWindowIndex == exoPlayerImpl.getCurrentMediaItemIndex()) {
            seekTo(exoPlayerImpl.getCurrentMediaItemIndex(), -9223372036854775807L, true);
        } else {
            seekTo(previousWindowIndex, -9223372036854775807L, false);
        }
    }

    @Override // androidx.media3.common.Player
    public void setAudioAttributes(AudioAttributes audioAttributes, boolean z) {
        ((Player) this.window).setAudioAttributes(audioAttributes, z);
    }

    @Override // androidx.media3.common.Player
    public void setDeviceMuted(boolean z) {
        ((Player) this.window).setDeviceMuted(z);
    }

    @Override // androidx.media3.common.Player
    public void setDeviceVolume(int i) {
        ((Player) this.window).setDeviceVolume(i);
    }

    @Override // androidx.media3.common.Player
    public void setMediaItem(MediaItem mediaItem, long j) {
        ((ExoPlayerImpl) this).setMediaItems(ImmutableList.of((Object) mediaItem), 0, j);
    }

    @Override // androidx.media3.common.Player
    public void setPlaybackSpeed(float f) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ExoPlayerImpl exoPlayerImpl = (ExoPlayerImpl) this;
                exoPlayerImpl.setPlaybackParameters(new PlaybackParameters(f, exoPlayerImpl.getPlaybackParameters().pitch));
                break;
            default:
                ((Player) this.window).setPlaybackSpeed(f);
                break;
        }
    }

    @Override // androidx.media3.common.Player
    public void setPlaylistMetadata(MediaMetadata mediaMetadata) {
        ((Player) this.window).setPlaylistMetadata(mediaMetadata);
    }

    @Override // androidx.media3.common.Player
    public void setTrackSelectionParameters(TrackSelectionParameters trackSelectionParameters) {
        ((Player) this.window).setTrackSelectionParameters(trackSelectionParameters);
    }

    @Override // androidx.media3.common.Player
    public void setVideoSurface(Surface surface) {
        ((Player) this.window).setVideoSurface(surface);
    }

    public BasePlayer(int i) {
        this.$r8$classId = i;
        switch (i) {
            case 1:
                break;
            case 2:
                this.window = new LinkedHashMap();
                break;
            default:
                this.window = new Timeline.Window();
                break;
        }
    }

    @Override // androidx.media3.common.Player
    public void decreaseDeviceVolume(int i) {
        ((Player) this.window).decreaseDeviceVolume(i);
    }

    @Override // androidx.media3.common.Player
    public void increaseDeviceVolume(int i) {
        ((Player) this.window).increaseDeviceVolume(i);
    }

    @Override // androidx.media3.common.Player
    public void seekTo(long j) {
        seekTo(((ExoPlayerImpl) this).getCurrentMediaItemIndex(), j, false);
    }

    @Override // androidx.media3.common.Player
    public void setDeviceMuted(int i, boolean z) {
        ((Player) this.window).setDeviceMuted(i, z);
    }

    @Override // androidx.media3.common.Player
    public void setDeviceVolume(int i, int i2) {
        ((Player) this.window).setDeviceVolume(i, i2);
    }

    @Override // androidx.media3.common.Player
    public void setMediaItem(MediaItem mediaItem) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((ExoPlayerImpl) this).setMediaItems(ImmutableList.of((Object) mediaItem));
                break;
            default:
                ((Player) this.window).setMediaItem(mediaItem);
                break;
        }
    }

    @Override // androidx.media3.common.Player
    public void seekToDefaultPosition(int i) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                seekTo(i, -9223372036854775807L, false);
                break;
            default:
                ((Player) this.window).seekToDefaultPosition(i);
                break;
        }
    }
}
