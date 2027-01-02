package com.google.android.gms.tasks;

import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.media.AudioDeviceInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import androidx.activity.ComponentActivity$$ExternalSyntheticLambda1;
import androidx.arch.core.internal.SafeIterableMap;
import androidx.arch.core.internal.SafeIterableMap.IteratorWithAdditions;
import androidx.collection.MutableScatterMap;
import androidx.collection.ScatterMapKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.focus.FocusTraversalKt;
import androidx.core.app.NotificationCompat$Builder;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.AuxEffectInfo;
import androidx.media3.common.Format;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.AudioBecomingNoisyManager$AudioBecomingNoisyReceiver;
import androidx.media3.exoplayer.ExoPlayerImpl;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.audio.AudioOffloadSupport;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import androidx.media3.extractor.ts.TsUtil;
import androidx.media3.session.MediaLibraryService$MediaLibrarySession;
import androidx.media3.session.MediaLibrarySessionImpl;
import androidx.media3.session.MediaNotificationManager;
import androidx.media3.session.MediaNotificationManager$$ExternalSyntheticLambda1;
import androidx.media3.session.MediaNotificationManager$$ExternalSyntheticLambda4;
import androidx.media3.session.MediaNotificationManager$$ExternalSyntheticLambda7;
import androidx.media3.session.MediaSession$ControllerInfo;
import androidx.media3.session.MediaSession$MediaItemsWithStartPosition;
import androidx.media3.session.MediaSessionLegacyStub;
import androidx.media3.session.MediaUtils;
import androidx.savedstate.Recreator;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryOwner;
import com.google.common.util.concurrent.FutureCallback;
import com.sonora.player.audio.SonoraAudioProcessor;
import com.sonora.player.library.MediaLibrary$$ExternalSyntheticLambda5;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class zzr implements FutureCallback, AudioSink {
    public final /* synthetic */ int $r8$classId;
    public final Object zza;
    public Object zzb;
    public boolean zzc;

    public zzr(int i) {
        this.$r8$classId = i;
        switch (i) {
            case 1:
                long[] jArr = ScatterMapKt.EmptyGroup;
                this.zza = new MutableScatterMap();
                this.zzb = new MutableVector(new Function0[16]);
                break;
            default:
                this.zza = new Object();
                break;
        }
    }

    public static final void access$cancelTransaction(zzr zzrVar) {
        ((MutableScatterMap) zzrVar.zza).clear();
        int i = 0;
        zzrVar.zzc = false;
        MutableVector mutableVector = (MutableVector) zzrVar.zzb;
        int i2 = mutableVector.size;
        if (i2 > 0) {
            Object[] objArr = mutableVector.content;
            do {
                ((Function0) objArr[i]).invoke();
                i++;
            } while (i < i2);
        }
        mutableVector.clear();
    }

    public static final void access$commitTransaction(zzr zzrVar) {
        MutableScatterMap mutableScatterMap = (MutableScatterMap) zzrVar.zza;
        Object[] objArr = mutableScatterMap.keys;
        long[] jArr = mutableScatterMap.metadata;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            FocusTargetNode focusTargetNode = (FocusTargetNode) objArr[(i << 3) + i3];
                            focusTargetNode.getClass();
                            FocusStateImpl focusStateImpl = (FocusStateImpl) ((MutableScatterMap) FocusTraversalKt.requireTransactionManager(focusTargetNode).zza).get(focusTargetNode);
                            if (focusStateImpl == null) {
                                TsUtil.throwIllegalStateExceptionForNullCheck("committing a node that was not updated in the current transaction");
                                throw null;
                            }
                            focusTargetNode.committedFocusState = focusStateImpl;
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                }
                if (i == length) {
                    break;
                } else {
                    i++;
                }
            }
        }
        mutableScatterMap.clear();
        zzrVar.zzc = false;
        ((MutableVector) zzrVar.zzb).clear();
    }

    private final void onFailure$androidx$media3$session$MediaSessionLegacyStub$1(Throwable th) {
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void configure(Format format, int[] iArr) {
        ((DefaultAudioSink) this.zza).configure(format, iArr);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void disableTunneling() {
        ((DefaultAudioSink) this.zza).disableTunneling();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void enableTunnelingV21() {
        ((DefaultAudioSink) this.zza).enableTunnelingV21();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void flush() {
        this.zzc = false;
        ((DefaultAudioSink) this.zza).flush();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public long getCurrentPositionUs(boolean z) {
        long currentPositionUs = ((DefaultAudioSink) this.zza).getCurrentPositionUs(z);
        if (currentPositionUs != Long.MIN_VALUE) {
            SonoraAudioProcessor sonoraAudioProcessor = (SonoraAudioProcessor) this.zzb;
            if (sonoraAudioProcessor.metersEnabled && sonoraAudioProcessor.ringCount != 0) {
                int i = -1;
                while (true) {
                    int i2 = sonoraAudioProcessor.ringCount;
                    if (i2 <= 0) {
                        break;
                    }
                    long[] jArr = sonoraAudioProcessor.ringTimes;
                    int i3 = sonoraAudioProcessor.ringHead;
                    if (jArr[i3] > currentPositionUs) {
                        break;
                    }
                    sonoraAudioProcessor.ringHead = (i3 + 1) % 64;
                    sonoraAudioProcessor.ringCount = i2 - 1;
                    i = i3;
                }
                if (i >= 0) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime - sonoraAudioProcessor.lastPublishMs >= 66) {
                        sonoraAudioProcessor.lastPublishMs = elapsedRealtime;
                        synchronized (sonoraAudioProcessor.publishLock) {
                            System.arraycopy(sonoraAudioProcessor.ringLevels, i * 24, sonoraAudioProcessor.published, 0, 24);
                        }
                        sonoraAudioProcessor.mainHandler.removeCallbacks(sonoraAudioProcessor.publishOnMain);
                        sonoraAudioProcessor.mainHandler.post(sonoraAudioProcessor.publishOnMain);
                    }
                }
            }
        }
        return currentPositionUs;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public AudioOffloadSupport getFormatOffloadSupport(Format format) {
        return ((DefaultAudioSink) this.zza).getFormatOffloadSupport(format);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public int getFormatSupport(Format format) {
        return ((DefaultAudioSink) this.zza).getFormatSupport(format);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public PlaybackParameters getPlaybackParameters() {
        return ((DefaultAudioSink) this.zza).playbackParameters;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public boolean handleBuffer(ByteBuffer buffer, long j, int i) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        ((SonoraAudioProcessor) this.zzb).inputTimeUs = j;
        this.zzc = true;
        return ((DefaultAudioSink) this.zza).handleBuffer(buffer, j, i);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void handleDiscontinuity() {
        ((DefaultAudioSink) this.zza).startMediaTimeUsNeedsSync = true;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public boolean hasPendingData() {
        return ((DefaultAudioSink) this.zza).hasPendingData();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public boolean isEnded() {
        return ((DefaultAudioSink) this.zza).isEnded();
    }

    @Override // com.google.common.util.concurrent.FutureCallback
    public void onFailure(Throwable th) {
        switch (this.$r8$classId) {
            case 3:
                if (!this.zzc) {
                    Log.w("NotificationProvider", "Failed to load bitmap: " + th.getMessage());
                    break;
                }
                break;
            case 4:
                if (th instanceof UnsupportedOperationException) {
                    Log.w("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    Log.e("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                MediaLibrarySessionImpl mediaLibrarySessionImpl = (MediaLibrarySessionImpl) this.zzb;
                Util.handlePlayButtonAction(mediaLibrarySessionImpl.playerWrapper);
                if (this.zzc) {
                    mediaLibrarySessionImpl.onPlayerInteractionFinishedOnHandler((MediaSession$ControllerInfo) this.zza);
                    break;
                }
                break;
        }
    }

    @Override // com.google.common.util.concurrent.FutureCallback
    public void onSuccess(Object obj) {
        switch (this.$r8$classId) {
            case 3:
                Bitmap bitmap = (Bitmap) obj;
                if (!this.zzc) {
                    NotificationCompat$Builder notificationCompat$Builder = (NotificationCompat$Builder) this.zza;
                    notificationCompat$Builder.setLargeIcon(bitmap);
                    ViewModelProvider viewModelProvider = new ViewModelProvider(notificationCompat$Builder.build());
                    MediaNotificationManager$$ExternalSyntheticLambda1 mediaNotificationManager$$ExternalSyntheticLambda1 = (MediaNotificationManager$$ExternalSyntheticLambda1) this.zzb;
                    MediaNotificationManager mediaNotificationManager = (MediaNotificationManager) mediaNotificationManager$$ExternalSyntheticLambda1.f$0;
                    mediaNotificationManager.mainExecutor.execute(new MediaNotificationManager$$ExternalSyntheticLambda7(mediaNotificationManager$$ExternalSyntheticLambda1.f$1, 0, mediaNotificationManager, (MediaLibraryService$MediaLibrarySession) mediaNotificationManager$$ExternalSyntheticLambda1.f$2, viewModelProvider));
                    break;
                }
                break;
            case 4:
                MediaLibrarySessionImpl mediaLibrarySessionImpl = (MediaLibrarySessionImpl) this.zzb;
                mediaLibrarySessionImpl.getClass();
                MediaUtils.setMediaItemsWithStartIndexAndPosition(mediaLibrarySessionImpl.playerWrapper, (MediaSession$MediaItemsWithStartPosition) obj);
                Util.handlePlayButtonAction(mediaLibrarySessionImpl.playerWrapper);
                if (this.zzc) {
                    mediaLibrarySessionImpl.onPlayerInteractionFinishedOnHandler((MediaSession$ControllerInfo) this.zza);
                    break;
                }
                break;
            default:
                MediaLibrarySessionImpl mediaLibrarySessionImpl2 = ((MediaSessionLegacyStub) this.zzb).sessionImpl;
                Handler handler = mediaLibrarySessionImpl2.applicationHandler;
                MediaSession$ControllerInfo mediaSession$ControllerInfo = (MediaSession$ControllerInfo) this.zza;
                Util.postOrRun(handler, new MediaLibrary$$ExternalSyntheticLambda5(mediaLibrarySessionImpl2, mediaSession$ControllerInfo, new MediaNotificationManager$$ExternalSyntheticLambda4(this, (MediaSession$MediaItemsWithStartPosition) obj, this.zzc, mediaSession$ControllerInfo)));
                break;
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void pause() {
        ((DefaultAudioSink) this.zza).pause();
    }

    public void performAttach() {
        SavedStateRegistryOwner savedStateRegistryOwner = (SavedStateRegistryOwner) this.zza;
        Lifecycle lifecycle = savedStateRegistryOwner.getLifecycle();
        if (lifecycle.getCurrentState() != Lifecycle.State.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        lifecycle.addObserver(new Recreator(0, savedStateRegistryOwner));
        SavedStateRegistry savedStateRegistry = (SavedStateRegistry) this.zzb;
        savedStateRegistry.getClass();
        if (savedStateRegistry.attached) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        lifecycle.addObserver(new ComponentActivity$$ExternalSyntheticLambda1(2, savedStateRegistry));
        savedStateRegistry.attached = true;
        this.zzc = true;
    }

    public void performRestore(Bundle bundle) {
        if (!this.zzc) {
            performAttach();
        }
        Lifecycle lifecycle = ((SavedStateRegistryOwner) this.zza).getLifecycle();
        if (lifecycle.getCurrentState().compareTo(Lifecycle.State.STARTED) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + lifecycle.getCurrentState()).toString());
        }
        SavedStateRegistry savedStateRegistry = (SavedStateRegistry) this.zzb;
        if (!savedStateRegistry.attached) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        if (savedStateRegistry.isRestored) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        savedStateRegistry.restoredState = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        savedStateRegistry.isRestored = true;
    }

    public void performSave(Bundle outBundle) {
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        SavedStateRegistry savedStateRegistry = (SavedStateRegistry) this.zzb;
        savedStateRegistry.getClass();
        Bundle bundle = new Bundle();
        Bundle bundle2 = savedStateRegistry.restoredState;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        SafeIterableMap safeIterableMap = savedStateRegistry.components;
        safeIterableMap.getClass();
        SafeIterableMap.IteratorWithAdditions iteratorWithAdditions = safeIterableMap.new IteratorWithAdditions();
        safeIterableMap.mIterators.put(iteratorWithAdditions, Boolean.FALSE);
        while (iteratorWithAdditions.hasNext()) {
            Map.Entry entry = (Map.Entry) iteratorWithAdditions.next();
            bundle.putBundle((String) entry.getKey(), ((SavedStateRegistry.SavedStateProvider) entry.getValue()).saveState());
        }
        if (bundle.isEmpty()) {
            return;
        }
        outBundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void play() {
        ((DefaultAudioSink) this.zza).play();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void playToEndOfStream() {
        SonoraAudioProcessor sonoraAudioProcessor = (SonoraAudioProcessor) this.zzb;
        sonoraAudioProcessor.finalEndOfStream = true;
        try {
            ((DefaultAudioSink) this.zza).playToEndOfStream();
        } finally {
            sonoraAudioProcessor.finalEndOfStream = false;
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void release() {
        ((DefaultAudioSink) this.zza).release();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void reset() {
        this.zzc = false;
        ((DefaultAudioSink) this.zza).reset();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void setAudioAttributes(AudioAttributes audioAttributes) {
        ((DefaultAudioSink) this.zza).setAudioAttributes(audioAttributes);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void setAudioSessionId(int i) {
        ((DefaultAudioSink) this.zza).setAudioSessionId(i);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void setAuxEffectInfo(AuxEffectInfo auxEffectInfo) {
        ((DefaultAudioSink) this.zza).setAuxEffectInfo(auxEffectInfo);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void setClock(androidx.media3.common.util.SystemClock systemClock) {
        ((DefaultAudioSink) this.zza).audioTrackPositionTracker.clock = systemClock;
    }

    public void setEnabled(boolean z) {
        AudioBecomingNoisyManager$AudioBecomingNoisyReceiver audioBecomingNoisyManager$AudioBecomingNoisyReceiver = (AudioBecomingNoisyManager$AudioBecomingNoisyReceiver) this.zzb;
        Context context = (Context) this.zza;
        if (z && !this.zzc) {
            context.registerReceiver(audioBecomingNoisyManager$AudioBecomingNoisyReceiver, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            this.zzc = true;
        } else {
            if (z || !this.zzc) {
                return;
            }
            context.unregisterReceiver(audioBecomingNoisyManager$AudioBecomingNoisyReceiver);
            this.zzc = false;
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void setListener(DrawResult drawResult) {
        ((DefaultAudioSink) this.zza).listener = drawResult;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void setOffloadDelayPadding(int i, int i2) {
        ((DefaultAudioSink) this.zza).setOffloadDelayPadding(i, i2);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void setOffloadMode(int i) {
        ((DefaultAudioSink) this.zza).setOffloadMode(i);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void setOutputStreamOffsetUs(long j) {
        if (this.zzc) {
            ((SonoraAudioProcessor) this.zzb).boundaryPending = true;
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void setPlaybackParameters(PlaybackParameters playbackParameters) {
        ((DefaultAudioSink) this.zza).setPlaybackParameters(playbackParameters);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void setPlayerId(PlayerId playerId) {
        ((DefaultAudioSink) this.zza).playerId = playerId;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void setPreferredDevice(AudioDeviceInfo audioDeviceInfo) {
        ((DefaultAudioSink) this.zza).setPreferredDevice(audioDeviceInfo);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void setSkipSilenceEnabled(boolean z) {
        ((DefaultAudioSink) this.zza).setSkipSilenceEnabled(z);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void setVolume(float f) {
        ((DefaultAudioSink) this.zza).setVolume(f);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public boolean supportsFormat(Format format) {
        return ((DefaultAudioSink) this.zza).supportsFormat(format);
    }

    public void zza(zzq zzqVar) {
        synchronized (this.zza) {
            try {
                if (((ArrayDeque) this.zzb) == null) {
                    this.zzb = new ArrayDeque();
                }
                ((ArrayDeque) this.zzb).add(zzqVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void zzb(zzw zzwVar) {
        zzq zzqVar;
        synchronized (this.zza) {
            if (((ArrayDeque) this.zzb) != null && !this.zzc) {
                this.zzc = true;
                while (true) {
                    synchronized (this.zza) {
                        try {
                            zzqVar = (zzq) ((ArrayDeque) this.zzb).poll();
                            if (zzqVar == null) {
                                this.zzc = false;
                                return;
                            }
                        } finally {
                        }
                    }
                    zzqVar.zzd(zzwVar);
                }
            }
        }
    }

    public zzr(SavedStateRegistryOwner savedStateRegistryOwner) {
        this.$r8$classId = 6;
        this.zza = savedStateRegistryOwner;
        this.zzb = new SavedStateRegistry();
    }

    public zzr(Context context, Handler handler, ExoPlayerImpl.ComponentListener componentListener) {
        this.$r8$classId = 2;
        this.zza = context.getApplicationContext();
        this.zzb = new AudioBecomingNoisyManager$AudioBecomingNoisyReceiver(this, handler, componentListener);
    }

    public zzr(LinkedHashMap linkedHashMap, LinkedHashSet linkedHashSet, boolean z) {
        this.$r8$classId = 8;
        this.zza = linkedHashMap;
        this.zzb = linkedHashSet;
        this.zzc = z;
    }

    public zzr(DefaultAudioSink defaultAudioSink, SonoraAudioProcessor processor) {
        this.$r8$classId = 7;
        Intrinsics.checkNotNullParameter(processor, "processor");
        this.$r8$classId = 7;
        this.zza = defaultAudioSink;
        this.zzb = processor;
    }

    public zzr(NotificationCompat$Builder notificationCompat$Builder, MediaNotificationManager$$ExternalSyntheticLambda1 mediaNotificationManager$$ExternalSyntheticLambda1) {
        this.$r8$classId = 3;
        this.zza = notificationCompat$Builder;
        this.zzb = mediaNotificationManager$$ExternalSyntheticLambda1;
    }

    public zzr(MediaSessionLegacyStub mediaSessionLegacyStub, MediaSession$ControllerInfo mediaSession$ControllerInfo, boolean z) {
        this.$r8$classId = 5;
        this.zzb = mediaSessionLegacyStub;
        this.zza = mediaSession$ControllerInfo;
        this.zzc = z;
    }

    public zzr(MediaLibrarySessionImpl mediaLibrarySessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, boolean z, Player.Commands commands) {
        this.$r8$classId = 4;
        this.zzb = mediaLibrarySessionImpl;
        this.zza = mediaSession$ControllerInfo;
        this.zzc = z;
    }
}
