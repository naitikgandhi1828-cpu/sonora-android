package com.sonora.player.audio;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda0;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.MediaItem;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.ExoPlayer$Builder$$ExternalSyntheticLambda0;
import androidx.media3.exoplayer.ExoPlayerImpl;
import androidx.media3.exoplayer.PlaybackInfo;
import androidx.media3.exoplayer.PlaylistTimeline;
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory;
import androidx.media3.exoplayer.source.MediaSource$MediaPeriodId;
import androidx.media3.exoplayer.source.ShuffleOrder;
import androidx.media3.extractor.DefaultExtractorsFactory;
import coil.disk.DiskLruCache$$ExternalSyntheticLambda0;
import coil.request.RequestService;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.PlaybackEngine;
import com.sonora.player.audio.dsp.DspParams;
import com.sonora.player.audio.dsp.EqResponse;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.ui.browse.RootViewKt$$ExternalSyntheticLambda4;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okhttp3.ConnectionPool;

/* loaded from: classes.dex */
public final class PlaybackEngine {
    public int aheadCount;
    public final double[] aheadSamples;
    public int armedIndex;
    public final AudioAttributes audioAttributes;
    public final Context context;
    public Crossfade crossfade;
    public double currentGainDb;
    public Fade fade;
    public double fallbackDuration;
    public final PlaybackEngine$$ExternalSyntheticLambda2 fireCrossfade;
    public final Handler handler;
    public long heardBeforeMs;
    public long heardSince;
    public boolean isForeground;
    public long lastKnownDurationMs;
    public boolean lastPublishedPlaying;
    public PlayerController$$ExternalSyntheticLambda0 meterHandler;
    public Double nextGainDb;
    public PlayerController$$ExternalSyntheticLambda19 onAdvanced;
    public PlayerController$$ExternalSyntheticLambda0 onEnded;
    public RootViewKt$$ExternalSyntheticLambda4 onFinished;
    public PlayerController$$ExternalSyntheticLambda0 onPlayStateChanged;
    public PlayerController$$ExternalSyntheticLambda0 onRanOutEarly;
    public PlayerController$$ExternalSyntheticLambda19 onTick;
    public PlayerController$$ExternalSyntheticLambda25 onUnplayable;
    public boolean pausePending;
    public CrossfadeTiming$Plan plan;
    public final ExoPlayerImpl player;
    public boolean previousWasSilent;
    public final SonoraAudioProcessor processor;
    public RootViewKt$$ExternalSyntheticLambda4 provideNextIndex;
    public long rampMs;
    public long rampStart;
    public long rollStart;
    public long segmentStartMs;
    public final AppSettings settings;
    public int songGeneration;
    public long startLatencyMs;
    public String startLatencyRoute;
    public double startedLateMs;
    public float swapFromVolume;
    public long swapStart;
    public Tail tail;
    public double tailGainDb;
    public final PlaybackEngine$$ExternalSyntheticLambda2 tickRunnable;
    public Double tickerInterval;

    /* renamed from: com.sonora.player.audio.PlaybackEngine$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public int label;

        /* renamed from: com.sonora.player.audio.PlaybackEngine$1$2, reason: invalid class name */
        public final class AnonymousClass2 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public final /* synthetic */ PlaybackEngine this$0;

            public /* synthetic */ AnonymousClass2(PlaybackEngine playbackEngine, int i) {
                this.$r8$classId = i;
                this.this$0 = playbackEngine;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                ExoPlayerImpl exoPlayerImpl;
                switch (this.$r8$classId) {
                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                        this.this$0.pushDsp();
                        Object delay = JobKt.delay(16L, continuation);
                        if (delay != CoroutineSingletons.COROUTINE_SUSPENDED) {
                            break;
                        }
                        break;
                    default:
                        PlaybackParameters playbackParameters = (PlaybackParameters) obj;
                        PlaybackEngine playbackEngine = this.this$0;
                        ExoPlayerImpl exoPlayerImpl2 = playbackEngine.player;
                        if (!Intrinsics.areEqual(exoPlayerImpl2.getPlaybackParameters(), playbackParameters)) {
                            exoPlayerImpl2.setPlaybackParameters(playbackParameters);
                        }
                        if (playbackEngine.crossfade != Crossfade.idle) {
                            try {
                                Tail tail = playbackEngine.tail;
                                if (tail != null && (exoPlayerImpl = tail.player) != null) {
                                    exoPlayerImpl.setPlaybackParameters(playbackParameters);
                                }
                            } catch (Throwable th) {
                                ResultKt.createFailure(th);
                            }
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return PlaybackEngine.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PlaybackEngine playbackEngine = PlaybackEngine.this;
                Flow buffer$default = FlowKt.buffer$default(AnchoredGroupPath.snapshotFlow(new PlaybackEngine$$ExternalSyntheticLambda0(playbackEngine, 1)), -1);
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(playbackEngine, 0);
                this.label = 1;
                if (buffer$default.collect(anonymousClass2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.sonora.player.audio.PlaybackEngine$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        public int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return PlaybackEngine.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PlaybackEngine playbackEngine = PlaybackEngine.this;
                ConnectionPool snapshotFlow = AnchoredGroupPath.snapshotFlow(new PlaybackEngine$$ExternalSyntheticLambda0(playbackEngine, 2));
                AnonymousClass1.AnonymousClass2 anonymousClass2 = new AnonymousClass1.AnonymousClass2(playbackEngine, 1);
                this.label = 1;
                if (snapshotFlow.collect(anonymousClass2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public final class Crossfade {
        public static final /* synthetic */ Crossfade[] $VALUES;
        public static final Crossfade armed;
        public static final Crossfade fading;
        public static final Crossfade idle;
        public static final Crossfade rolling;
        public static final Crossfade swapping;

        static {
            Crossfade crossfade = new Crossfade("idle", 0);
            idle = crossfade;
            Crossfade crossfade2 = new Crossfade("armed", 1);
            armed = crossfade2;
            Crossfade crossfade3 = new Crossfade("rolling", 2);
            rolling = crossfade3;
            Crossfade crossfade4 = new Crossfade("swapping", 3);
            swapping = crossfade4;
            Crossfade crossfade5 = new Crossfade("fading", 4);
            fading = crossfade5;
            $VALUES = new Crossfade[]{crossfade, crossfade2, crossfade3, crossfade4, crossfade5};
        }

        public static Crossfade valueOf(String str) {
            return (Crossfade) Enum.valueOf(Crossfade.class, str);
        }

        public static Crossfade[] values() {
            return (Crossfade[]) $VALUES.clone();
        }
    }

    public final class Fade {
        public final Function0 completion;
        public final long durationMs;
        public final float from;
        public final long start;
        public final float to;

        public Fade(float f, float f2, long j, long j2, Function0 function0) {
            this.from = f;
            this.to = f2;
            this.start = j;
            this.durationMs = j2;
            this.completion = function0;
        }
    }

    public final class Listener implements Player.Listener {
        public Listener() {
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onMediaItemTransition(int i, MediaItem mediaItem) {
            if (i == 1 || i == 0) {
                PlaybackEngine playbackEngine = PlaybackEngine.this;
                Crossfade crossfade = playbackEngine.crossfade;
                if (crossfade == Crossfade.armed || crossfade == Crossfade.rolling || crossfade == Crossfade.swapping) {
                    playbackEngine.cancelCrossfade(true);
                }
                boolean z = playbackEngine.previousWasSilent;
                playbackEngine.previousWasSilent = false;
                playbackEngine.songGeneration++;
                PlayerController$$ExternalSyntheticLambda19 playerController$$ExternalSyntheticLambda19 = playbackEngine.onAdvanced;
                if (playerController$$ExternalSyntheticLambda19 != null) {
                    playerController$$ExternalSyntheticLambda19.invoke(Integer.valueOf(playbackEngine.player.getCurrentMediaItemIndex()), Boolean.valueOf(z));
                }
            }
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onPlayWhenReadyChanged(int i, boolean z) {
            RootViewKt$$ExternalSyntheticLambda4 rootViewKt$$ExternalSyntheticLambda4;
            PlaybackEngine playbackEngine = PlaybackEngine.this;
            if (!z && i != 1) {
                playbackEngine.fade = null;
                playbackEngine.pausePending = false;
            }
            playbackEngine.publishPlayState();
            if (z || i != 5 || (rootViewKt$$ExternalSyntheticLambda4 = playbackEngine.onFinished) == null) {
                return;
            }
            rootViewKt$$ExternalSyntheticLambda4.invoke();
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onPlaybackStateChanged(int i) {
            PlaybackEngine playbackEngine = PlaybackEngine.this;
            if (i == 3) {
                long duration = playbackEngine.player.getDuration();
                if (duration != -9223372036854775807L && duration > 0) {
                    playbackEngine.lastKnownDurationMs = duration;
                }
            }
            if (i != 4) {
                playbackEngine.publishPlayState();
                return;
            }
            playbackEngine.cancelCrossfade(true);
            playbackEngine.fade = null;
            playbackEngine.pausePending = false;
            long j = playbackEngine.lastKnownDurationMs;
            boolean z = (j != -9223372036854775807L ? j - playbackEngine.segmentStartMs : 0L) > 3000 && playbackEngine.heardMs() < 1000;
            playbackEngine.publishPlayState();
            PlayerController$$ExternalSyntheticLambda0 playerController$$ExternalSyntheticLambda0 = playbackEngine.onEnded;
            if (playerController$$ExternalSyntheticLambda0 != null) {
                playerController$$ExternalSyntheticLambda0.invoke(Boolean.valueOf(z));
            }
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onPlaybackSuppressionReasonChanged(int i) {
            PlaybackEngine.this.publishPlayState();
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
        @Override // androidx.media3.common.Player.Listener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void onPlayerError(PlaybackException error) {
            int currentMediaItemIndex;
            PlayerController$$ExternalSyntheticLambda25 playerController$$ExternalSyntheticLambda25;
            MediaSource$MediaPeriodId mediaSource$MediaPeriodId;
            Intrinsics.checkNotNullParameter(error, "error");
            PlaybackEngine playbackEngine = PlaybackEngine.this;
            playbackEngine.cancelCrossfade(true);
            playbackEngine.fade = null;
            ExoPlayerImpl exoPlayerImpl = playbackEngine.player;
            boolean z = exoPlayerImpl.getPlayWhenReady() && !playbackEngine.pausePending;
            playbackEngine.pausePending = false;
            try {
                ExoPlaybackException exoPlaybackException = error instanceof ExoPlaybackException ? (ExoPlaybackException) error : null;
                mediaSource$MediaPeriodId = exoPlaybackException != null ? exoPlaybackException.mediaPeriodId : null;
            } catch (Throwable th) {
                ResultKt.createFailure(th);
            }
            if (mediaSource$MediaPeriodId != null) {
                Timeline currentTimeline = exoPlayerImpl.getCurrentTimeline();
                Intrinsics.checkNotNullExpressionValue(currentTimeline, "getCurrentTimeline(...)");
                int indexOfPeriod = currentTimeline.getIndexOfPeriod(mediaSource$MediaPeriodId.periodUid);
                if (indexOfPeriod != -1) {
                    currentMediaItemIndex = currentTimeline.getPeriod(indexOfPeriod, new Timeline.Period(), false).windowIndex;
                    exoPlayerImpl.pause();
                    playbackEngine.publishPlayState();
                    playerController$$ExternalSyntheticLambda25 = playbackEngine.onUnplayable;
                    if (playerController$$ExternalSyntheticLambda25 == null) {
                        playerController$$ExternalSyntheticLambda25.invoke(Integer.valueOf(currentMediaItemIndex), error, Boolean.valueOf(z));
                        return;
                    }
                    return;
                }
            }
            currentMediaItemIndex = exoPlayerImpl.getCurrentMediaItemIndex();
            exoPlayerImpl.pause();
            playbackEngine.publishPlayState();
            playerController$$ExternalSyntheticLambda25 = playbackEngine.onUnplayable;
            if (playerController$$ExternalSyntheticLambda25 == null) {
            }
        }

        @Override // androidx.media3.common.Player.Listener
        public final void onPositionDiscontinuity(int i, Player.PositionInfo oldPosition, Player.PositionInfo newPosition) {
            Intrinsics.checkNotNullParameter(oldPosition, "oldPosition");
            Intrinsics.checkNotNullParameter(newPosition, "newPosition");
            if (i != 0) {
                return;
            }
            PlaybackEngine playbackEngine = PlaybackEngine.this;
            long j = playbackEngine.lastKnownDurationMs;
            playbackEngine.previousWasSilent = ((j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1)) != 0 ? j - playbackEngine.segmentStartMs : 0L) > 3000 && playbackEngine.heardMs() < 1000;
            playbackEngine.beginStretch(0L);
        }
    }

    public final class Tail {
        public final ExoPlayerImpl player;
        public final SonoraAudioProcessor processor;

        public Tail(PlaybackEngine playbackEngine) {
            SonoraAudioProcessor sonoraAudioProcessor = new SonoraAudioProcessor(new RequestService(7), null);
            this.processor = sonoraAudioProcessor;
            Context context = playbackEngine.context;
            ExoPlayer.Builder builder = new ExoPlayer.Builder(context, new SonoraRenderersFactory(context, sonoraAudioProcessor, false));
            DefaultMediaSourceFactory mediaSourceFactory = playbackEngine.mediaSourceFactory();
            Log.checkState(!builder.buildCalled);
            builder.mediaSourceFactorySupplier = new ExoPlayer$Builder$$ExternalSyntheticLambda0(0, mediaSourceFactory);
            Log.checkState(!builder.buildCalled);
            AudioAttributes audioAttributes = playbackEngine.audioAttributes;
            audioAttributes.getClass();
            builder.audioAttributes = audioAttributes;
            builder.handleAudioFocus = false;
            Log.checkState(!builder.buildCalled);
            builder.handleAudioBecomingNoisy = false;
            Log.checkState(!builder.buildCalled);
            builder.buildCalled = true;
            int i = Util.SDK_INT;
            this.player = new ExoPlayerImpl(builder);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11, types: [com.sonora.player.audio.PlaybackEngine$$ExternalSyntheticLambda2] */
    /* JADX WARN: Type inference failed for: r2v8, types: [com.sonora.player.audio.PlaybackEngine$$ExternalSyntheticLambda2] */
    public PlaybackEngine(Context context, AppSettings settings, CoroutineScope scope) {
        final int i = 1;
        Object[] objArr = 0;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.context = context;
        this.settings = settings;
        this.handler = new Handler(Looper.getMainLooper());
        SonoraAudioProcessor sonoraAudioProcessor = new SonoraAudioProcessor(new RequestService(7), new DiskLruCache$$ExternalSyntheticLambda0(2, this));
        this.processor = sonoraAudioProcessor;
        AudioAttributes audioAttributes = new AudioAttributes(2, 0, 1, 1, 0);
        this.audioAttributes = audioAttributes;
        ExoPlayer.Builder builder = new ExoPlayer.Builder(context, new SonoraRenderersFactory(context, sonoraAudioProcessor, true));
        DefaultMediaSourceFactory mediaSourceFactory = mediaSourceFactory();
        Log.checkState(!builder.buildCalled);
        builder.mediaSourceFactorySupplier = new ExoPlayer$Builder$$ExternalSyntheticLambda0(0 == true ? 1 : 0, mediaSourceFactory);
        Log.checkState(!builder.buildCalled);
        builder.audioAttributes = audioAttributes;
        builder.handleAudioFocus = true;
        boolean pauseOnDisconnect = settings.getPauseOnDisconnect();
        Log.checkState(!builder.buildCalled);
        builder.handleAudioBecomingNoisy = pauseOnDisconnect;
        int i2 = context.checkSelfPermission("android.permission.WAKE_LOCK") == 0 ? 1 : 0;
        Log.checkState(!builder.buildCalled);
        builder.wakeMode = i2;
        Log.checkState(!builder.buildCalled);
        builder.buildCalled = true;
        int i3 = Util.SDK_INT;
        ExoPlayerImpl exoPlayerImpl = new ExoPlayerImpl(builder);
        this.player = exoPlayerImpl;
        this.lastKnownDurationMs = -9223372036854775807L;
        this.crossfade = Crossfade.idle;
        this.armedIndex = -1;
        this.swapFromVolume = 1.0f;
        final Object[] objArr2 = objArr == true ? 1 : 0;
        this.fireCrossfade = new Runnable(this) { // from class: com.sonora.player.audio.PlaybackEngine$$ExternalSyntheticLambda2
            public final /* synthetic */ PlaybackEngine f$0;

            {
                this.f$0 = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:153:0x03fa, code lost:
            
                if (r0 == null) goto L238;
             */
            /* JADX WARN: Removed duplicated region for block: B:125:0x03de  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x047c  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x0495  */
            /* JADX WARN: Removed duplicated region for block: B:43:0x04ca  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                PlaybackEngine playbackEngine;
                PlaybackEngine.Crossfade crossfade;
                boolean z;
                Object createFailure;
                Object createFailure2;
                MediaItem currentMediaItem;
                String str;
                AppSettings appSettings;
                long j;
                CrossfadeTiming$Plan crossfadeTiming$Plan;
                Object createFailure3;
                Object createFailure4;
                PlayerController$$ExternalSyntheticLambda19 playerController$$ExternalSyntheticLambda19;
                PlaybackEngine.Crossfade crossfade2;
                long j2;
                boolean z2;
                boolean z3;
                PlaybackEngine.Tail tail;
                Double valueOf;
                ExoPlayerImpl exoPlayerImpl2;
                switch (objArr2) {
                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                        PlaybackEngine playbackEngine2 = this.f$0;
                        if (playbackEngine2.crossfade == PlaybackEngine.Crossfade.armed) {
                            PlaybackEngine.Tail tail2 = playbackEngine2.tail;
                            CrossfadeTiming$Plan crossfadeTiming$Plan2 = playbackEngine2.plan;
                            if (tail2 != null && crossfadeTiming$Plan2 != null && playbackEngine2.crossfadeStillWanted()) {
                                long currentPosition = playbackEngine2.player.getCurrentPosition();
                                float currentSpeed = playbackEngine2.currentSpeed();
                                if (currentPosition >= crossfadeTiming$Plan2.rollAt - ((long) (15 * currentSpeed))) {
                                    if (!crossfadeTiming$Plan2.alongside) {
                                        playbackEngine2.handOver(tail2, currentPosition, false);
                                        break;
                                    } else {
                                        playbackEngine2.startedLateMs = Math.max(0.0d, (currentPosition - r9) / currentSpeed);
                                        playbackEngine2.rollStart = SystemClock.elapsedRealtime();
                                        playbackEngine2.aheadCount = 0;
                                        ExoPlayerImpl exoPlayerImpl3 = tail2.player;
                                        try {
                                            exoPlayerImpl3.setVolume(0.0f);
                                            exoPlayerImpl3.play();
                                        } catch (Throwable th) {
                                            ResultKt.createFailure(th);
                                        }
                                        playbackEngine2.crossfade = PlaybackEngine.Crossfade.rolling;
                                        playbackEngine2.updateTicker();
                                        break;
                                    }
                                } else {
                                    playbackEngine2.handler.postDelayed(playbackEngine2.fireCrossfade, Math.max(1L, (long) ((r9 - currentPosition) / currentSpeed)));
                                    break;
                                }
                            } else {
                                playbackEngine2.cancelCrossfade(true);
                                break;
                            }
                        }
                        break;
                    default:
                        PlaybackEngine playbackEngine3 = this.f$0;
                        playbackEngine3.getClass();
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        PlaybackEngine.Fade fade = playbackEngine3.fade;
                        if (fade != null) {
                            float min = Math.min(1.0f, (elapsedRealtime - fade.start) / fade.durationMs);
                            ExoPlayerImpl exoPlayerImpl4 = playbackEngine3.player;
                            float f = fade.to;
                            float f2 = fade.from;
                            exoPlayerImpl4.setVolume(((f - f2) * min) + f2);
                            if (min >= 1.0f) {
                                playbackEngine3.fade = null;
                                Function0 function0 = fade.completion;
                                if (function0 != null) {
                                    function0.invoke();
                                }
                            }
                        }
                        int ordinal = playbackEngine3.crossfade.ordinal();
                        double[] samples = playbackEngine3.aheadSamples;
                        ExoPlayerImpl exoPlayerImpl5 = playbackEngine3.player;
                        PlaybackEngine.Crossfade crossfade3 = PlaybackEngine.Crossfade.swapping;
                        if (ordinal != 2) {
                            if (ordinal == 3) {
                                PlaybackEngine.Tail tail3 = playbackEngine3.tail;
                                if (tail3 == null || !playbackEngine3.crossfadeStillWanted()) {
                                    playbackEngine3.cancelCrossfade(true);
                                } else {
                                    float min2 = Math.min(1.0f, (elapsedRealtime - playbackEngine3.swapStart) / 60);
                                    try {
                                        tail3.player.setVolume(min2);
                                    } catch (Throwable th2) {
                                        ResultKt.createFailure(th2);
                                    }
                                    exoPlayerImpl5.setVolume((1.0f - min2) * playbackEngine3.swapFromVolume);
                                    if (min2 >= 1.0f) {
                                        if (playbackEngine3.swapStart - playbackEngine3.rollStart >= 800) {
                                            int i4 = playbackEngine3.aheadCount;
                                            Intrinsics.checkNotNullParameter(samples, "samples");
                                            if (i4 < 3) {
                                                valueOf = null;
                                            } else {
                                                double[] copyOf = Arrays.copyOf(samples, i4);
                                                Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
                                                if (copyOf.length > 1) {
                                                    Arrays.sort(copyOf);
                                                }
                                                valueOf = Double.valueOf(copyOf[i4 / 2]);
                                            }
                                            if (valueOf != null) {
                                                double doubleValue = valueOf.doubleValue();
                                                long j3 = playbackEngine3.startLatencyMs;
                                                double d = playbackEngine3.startedLateMs;
                                                if (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue) || Double.isInfinite(d) || Double.isNaN(d)) {
                                                    tail = tail3;
                                                } else {
                                                    tail = tail3;
                                                    j3 = Collections.coerceIn((long) ((j3 - doubleValue) - Math.max(0.0d, d)), 0L, 600L);
                                                }
                                                playbackEngine3.startLatencyMs = j3;
                                                playbackEngine3.handOver(tail, exoPlayerImpl5.getCurrentPosition(), true);
                                            }
                                        }
                                        tail = tail3;
                                        playbackEngine3.handOver(tail, exoPlayerImpl5.getCurrentPosition(), true);
                                    }
                                }
                            } else if (ordinal == 4) {
                                double min3 = Math.min(1.0d, (elapsedRealtime - playbackEngine3.rampStart) / Math.max(1L, playbackEngine3.rampMs));
                                try {
                                    PlaybackEngine.Tail tail4 = playbackEngine3.tail;
                                    if (tail4 != null && (exoPlayerImpl2 = tail4.player) != null) {
                                        exoPlayerImpl2.setVolume((float) Math.cos((min3 * 3.141592653589793d) / 2));
                                    }
                                } catch (Throwable th3) {
                                    ResultKt.createFailure(th3);
                                }
                                exoPlayerImpl5.setVolume((float) Math.sin((3.141592653589793d * min3) / 2));
                                if (min3 >= 1.0d) {
                                    playbackEngine3.cancelCrossfade(true);
                                }
                            }
                            playbackEngine = playbackEngine3;
                            crossfade = crossfade3;
                        } else {
                            PlaybackEngine.Tail tail5 = playbackEngine3.tail;
                            CrossfadeTiming$Plan crossfadeTiming$Plan3 = playbackEngine3.plan;
                            if (tail5 != null) {
                                ExoPlayerImpl exoPlayerImpl6 = tail5.player;
                                if (crossfadeTiming$Plan3 != null) {
                                    if (playbackEngine3.crossfadeStillWanted()) {
                                        float currentSpeed2 = playbackEngine3.currentSpeed();
                                        long currentPosition2 = exoPlayerImpl5.getCurrentPosition();
                                        try {
                                            createFailure = Boolean.valueOf(exoPlayerImpl6.isPlaying());
                                        } catch (Throwable th4) {
                                            createFailure = ResultKt.createFailure(th4);
                                        }
                                        Object obj = Boolean.FALSE;
                                        if (createFailure instanceof Result.Failure) {
                                            createFailure = obj;
                                        }
                                        boolean booleanValue = ((Boolean) createFailure).booleanValue();
                                        if (booleanValue) {
                                            try {
                                                createFailure2 = Long.valueOf(exoPlayerImpl6.getCurrentPosition());
                                            } catch (Throwable th5) {
                                                createFailure2 = ResultKt.createFailure(th5);
                                            }
                                            Object valueOf2 = Long.valueOf(currentPosition2);
                                            if (createFailure2 instanceof Result.Failure) {
                                                createFailure2 = valueOf2;
                                            }
                                            crossfade = crossfade3;
                                            double longValue = (((Number) createFailure2).longValue() - currentPosition2) / currentSpeed2;
                                            playbackEngine = playbackEngine3;
                                            if (playbackEngine.aheadCount == samples.length) {
                                                System.arraycopy(samples, 1, samples, 0, samples.length - 1);
                                                playbackEngine.aheadCount--;
                                            }
                                            int i5 = playbackEngine.aheadCount;
                                            playbackEngine.aheadCount = i5 + 1;
                                            samples[i5] = longValue;
                                        } else {
                                            playbackEngine = playbackEngine3;
                                            crossfade = crossfade3;
                                        }
                                        if (currentPosition2 >= crossfadeTiming$Plan3.swapAt - ((long) (16 * currentSpeed2))) {
                                            if (booleanValue) {
                                                RootViewKt$$ExternalSyntheticLambda4 rootViewKt$$ExternalSyntheticLambda4 = playbackEngine.provideNextIndex;
                                                if ((rootViewKt$$ExternalSyntheticLambda4 != null ? (Integer) rootViewKt$$ExternalSyntheticLambda4.invoke() : null) == null) {
                                                    playbackEngine.cancelCrossfade(true);
                                                } else {
                                                    playbackEngine.fade = null;
                                                    exoPlayerImpl5.verifyApplicationThread();
                                                    playbackEngine.swapFromVolume = exoPlayerImpl5.volume;
                                                    playbackEngine.swapStart = elapsedRealtime;
                                                    playbackEngine.crossfade = crossfade;
                                                }
                                            } else {
                                                playbackEngine.handOver(tail5, currentPosition2, false);
                                            }
                                        }
                                    } else {
                                        z = true;
                                        playbackEngine = playbackEngine3;
                                        crossfade = crossfade3;
                                        playbackEngine.cancelCrossfade(z);
                                    }
                                }
                            }
                            playbackEngine = playbackEngine3;
                            crossfade = crossfade3;
                            z = true;
                            playbackEngine.cancelCrossfade(z);
                        }
                        if (playbackEngine.player.getMediaItemCount() > 0) {
                            long duration = playbackEngine.player.getDuration();
                            if (duration != -9223372036854775807L && duration > 0) {
                                playbackEngine.lastKnownDurationMs = duration;
                            }
                            if (playbackEngine.crossfade == PlaybackEngine.Crossfade.idle) {
                                AppSettings appSettings2 = playbackEngine.settings;
                                if (appSettings2.getCrossfadeEnabled() && !appSettings2.getCrossfadeOnManualSkipOnly() && playbackEngine.lastPublishedPlaying && !playbackEngine.pausePending) {
                                    ExoPlayerImpl exoPlayerImpl7 = playbackEngine.player;
                                    if (exoPlayerImpl7.getPlaybackState() == 3) {
                                        long duration2 = exoPlayerImpl7.getDuration();
                                        if (duration2 != -9223372036854775807L && duration2 > 0) {
                                            long currentPosition3 = exoPlayerImpl7.getCurrentPosition();
                                            float currentSpeed3 = playbackEngine.currentSpeed();
                                            double d2 = ((duration2 - currentPosition3) / currentSpeed3) / 1000.0d;
                                            AppSettings appSettings3 = playbackEngine.settings;
                                            appSettings3.getClass();
                                            double doubleValue2 = ((Number) appSettings3.crossfadeSeconds$delegate.getValue(AppSettings.$$delegatedProperties[2])).doubleValue();
                                            double d3 = 0.2d;
                                            if (!Double.isInfinite(doubleValue2) && !Double.isNaN(doubleValue2)) {
                                                d3 = Math.max(0.2d, doubleValue2);
                                            }
                                            double d4 = 3.0d + d3;
                                            Double d5 = playbackEngine.tickerInterval;
                                            if (d2 <= d4 + (d5 != null ? d5.doubleValue() : 0.0d) && d2 > 0.05d && (currentMediaItem = exoPlayerImpl7.getCurrentMediaItem()) != null) {
                                                RootViewKt$$ExternalSyntheticLambda4 rootViewKt$$ExternalSyntheticLambda42 = playbackEngine.provideNextIndex;
                                                if ((rootViewKt$$ExternalSyntheticLambda42 != null ? (Integer) rootViewKt$$ExternalSyntheticLambda42.invoke() : null) != null) {
                                                    ParcelableSnapshotMutableState parcelableSnapshotMutableState = AudioSessionManager.currentRouteName$delegate;
                                                    OutputRoute currentRoute = AudioSessionManager.getCurrentRoute();
                                                    if (currentRoute == null || (str = currentRoute.key) == null) {
                                                        str = "";
                                                    }
                                                    if (!str.equals(playbackEngine.startLatencyRoute)) {
                                                        playbackEngine.startLatencyRoute = str;
                                                        double doubleValue3 = AudioSessionManager.outputLatency$delegate.getDoubleValue();
                                                        playbackEngine.startLatencyMs = (Double.isInfinite(doubleValue3) || Double.isNaN(doubleValue3) || doubleValue3 <= 0.0d) ? 80L : Collections.coerceIn((long) (doubleValue3 * 1000), 20L, 400L);
                                                    }
                                                    long j4 = playbackEngine.startLatencyMs;
                                                    if (duration2 <= 0 || currentPosition3 < 0 || currentPosition3 >= duration2) {
                                                        appSettings = appSettings2;
                                                    } else {
                                                        float coerceIn = (Float.isInfinite(currentSpeed3) || Float.isNaN(currentSpeed3)) ? 1.0f : Collections.coerceIn(currentSpeed3, 0.25f, 4.0f);
                                                        double max = (Double.isInfinite(d3) || Double.isNaN(d3)) ? 0.0d : Math.max(0.0d, d3);
                                                        long j5 = currentPosition3 + ((long) (300 * coerceIn));
                                                        appSettings = appSettings2;
                                                        long j6 = duration2 - 50;
                                                        long min4 = Math.min(Math.max(j5, (duration2 - ((long) (coerceIn * (max * 1000)))) - ((long) (60 * coerceIn))), j6);
                                                        if (min4 > currentPosition3) {
                                                            j = elapsedRealtime;
                                                            long max2 = Math.max(j5, min4 - ((long) (1000 * coerceIn)));
                                                            crossfadeTiming$Plan = ((long) (((float) (min4 - max2)) / coerceIn)) < 250 ? new CrossfadeTiming$Plan(min4, min4, min4, false) : new CrossfadeTiming$Plan(max2, Math.max(0L, Math.min(max2 + ((long) (Collections.coerceIn(j4, 0L, 600L) * coerceIn)), j6)), min4, true);
                                                            if (crossfadeTiming$Plan != null) {
                                                                PlaybackEngine.Tail tail6 = playbackEngine.tail;
                                                                if (tail6 == null) {
                                                                    try {
                                                                        createFailure3 = new PlaybackEngine.Tail(playbackEngine);
                                                                    } catch (Throwable th6) {
                                                                        createFailure3 = ResultKt.createFailure(th6);
                                                                    }
                                                                    if (createFailure3 instanceof Result.Failure) {
                                                                        createFailure3 = null;
                                                                    }
                                                                    tail6 = (PlaybackEngine.Tail) createFailure3;
                                                                    if (tail6 == null) {
                                                                        tail6 = null;
                                                                        break;
                                                                    } else {
                                                                        playbackEngine.tail = tail6;
                                                                        break;
                                                                    }
                                                                }
                                                                PlaybackEngine.Tail tail7 = tail6;
                                                                try {
                                                                    SonoraAudioProcessor sonoraAudioProcessor2 = tail7.processor;
                                                                    SynchronizedLazyImpl synchronizedLazyImpl = DspParams.flatBands$delegate;
                                                                    sonoraAudioProcessor2.setParams(EqResponse.from(appSettings, playbackEngine.currentGainDb), null, 0);
                                                                    tail7.player.setPlaybackParameters(exoPlayerImpl7.getPlaybackParameters());
                                                                    tail7.player.setVolume(crossfadeTiming$Plan.alongside ? 0.0f : 1.0f);
                                                                    tail7.player.setPlayWhenReady(false);
                                                                    tail7.player.setMediaItem(currentMediaItem, crossfadeTiming$Plan.cueAt);
                                                                    tail7.player.prepare();
                                                                    createFailure4 = Unit.INSTANCE;
                                                                } catch (Throwable th7) {
                                                                    createFailure4 = ResultKt.createFailure(th7);
                                                                }
                                                                if (Result.m708exceptionOrNullimpl(createFailure4) != null) {
                                                                    try {
                                                                        tail7.player.stop();
                                                                    } catch (Throwable th8) {
                                                                        ResultKt.createFailure(th8);
                                                                    }
                                                                } else {
                                                                    playbackEngine.tailGainDb = playbackEngine.currentGainDb;
                                                                    playbackEngine.plan = crossfadeTiming$Plan;
                                                                    playbackEngine.crossfade = PlaybackEngine.Crossfade.armed;
                                                                    playbackEngine.armedIndex = exoPlayerImpl7.getCurrentMediaItemIndex();
                                                                    Handler handler = playbackEngine.handler;
                                                                    PlaybackEngine$$ExternalSyntheticLambda2 playbackEngine$$ExternalSyntheticLambda2 = playbackEngine.fireCrossfade;
                                                                    handler.removeCallbacks(playbackEngine$$ExternalSyntheticLambda2);
                                                                    handler.postDelayed(playbackEngine$$ExternalSyntheticLambda2, Math.max(1L, (long) ((crossfadeTiming$Plan.rollAt - currentPosition3) / currentSpeed3)));
                                                                }
                                                            }
                                                            playerController$$ExternalSyntheticLambda19 = playbackEngine.onTick;
                                                            if (playerController$$ExternalSyntheticLambda19 != null) {
                                                                playerController$$ExternalSyntheticLambda19.invoke(Double.valueOf(playbackEngine.getCurrentTime()), Double.valueOf(playbackEngine.getCurrentDuration()));
                                                            }
                                                            if (playbackEngine.processor.finalEndQueued && playbackEngine.lastPublishedPlaying && !playbackEngine.pausePending && (crossfade2 = playbackEngine.crossfade) != crossfade && crossfade2 != PlaybackEngine.Crossfade.fading && playbackEngine.player.getPlaybackState() == 3) {
                                                                j2 = j - playbackEngine.processor.finalEndQueuedAtMs;
                                                                if (j2 >= ((long) (playbackEngine.processor.ringOutSeconds * 1000)) + 2000) {
                                                                    long duration3 = playbackEngine.player.getDuration();
                                                                    if (duration3 != -9223372036854775807L && duration3 > 0) {
                                                                        float currentSpeed4 = playbackEngine.currentSpeed();
                                                                        if ((duration3 - playbackEngine.player.getCurrentPosition()) / currentSpeed4 >= 3000.0f) {
                                                                            long j7 = duration3 - playbackEngine.segmentStartMs;
                                                                            long heardMs = playbackEngine.heardMs() - ((long) (j2 * currentSpeed4));
                                                                            if (j7 <= 3000 || heardMs >= 1000) {
                                                                                z2 = true;
                                                                                z3 = false;
                                                                            } else {
                                                                                z2 = true;
                                                                                z3 = true;
                                                                            }
                                                                            playbackEngine.cancelCrossfade(z2);
                                                                            PlayerController$$ExternalSyntheticLambda0 playerController$$ExternalSyntheticLambda0 = playbackEngine.onRanOutEarly;
                                                                            if (playerController$$ExternalSyntheticLambda0 != null) {
                                                                                playerController$$ExternalSyntheticLambda0.invoke(Boolean.valueOf(z3));
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    j = elapsedRealtime;
                                                    crossfadeTiming$Plan = null;
                                                    if (crossfadeTiming$Plan != null) {
                                                    }
                                                    playerController$$ExternalSyntheticLambda19 = playbackEngine.onTick;
                                                    if (playerController$$ExternalSyntheticLambda19 != null) {
                                                    }
                                                    if (playbackEngine.processor.finalEndQueued) {
                                                        j2 = j - playbackEngine.processor.finalEndQueuedAtMs;
                                                        if (j2 >= ((long) (playbackEngine.processor.ringOutSeconds * 1000)) + 2000) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            j = elapsedRealtime;
                            playerController$$ExternalSyntheticLambda19 = playbackEngine.onTick;
                            if (playerController$$ExternalSyntheticLambda19 != null) {
                            }
                            if (playbackEngine.processor.finalEndQueued) {
                            }
                        }
                        playbackEngine.handler.removeCallbacks(playbackEngine.tickRunnable);
                        Double desiredTickInterval = playbackEngine.desiredTickInterval();
                        playbackEngine.tickerInterval = desiredTickInterval;
                        if (desiredTickInterval != null) {
                            playbackEngine.handler.postDelayed(playbackEngine.tickRunnable, (long) (desiredTickInterval.doubleValue() * 1000));
                            break;
                        }
                        break;
                }
            }
        };
        this.aheadSamples = new double[12];
        this.startLatencyMs = 80L;
        this.tickRunnable = new Runnable(this) { // from class: com.sonora.player.audio.PlaybackEngine$$ExternalSyntheticLambda2
            public final /* synthetic */ PlaybackEngine f$0;

            {
                this.f$0 = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:153:0x03fa, code lost:
            
                if (r0 == null) goto L238;
             */
            /* JADX WARN: Removed duplicated region for block: B:125:0x03de  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x047c  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x0495  */
            /* JADX WARN: Removed duplicated region for block: B:43:0x04ca  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                PlaybackEngine playbackEngine;
                PlaybackEngine.Crossfade crossfade;
                boolean z;
                Object createFailure;
                Object createFailure2;
                MediaItem currentMediaItem;
                String str;
                AppSettings appSettings;
                long j;
                CrossfadeTiming$Plan crossfadeTiming$Plan;
                Object createFailure3;
                Object createFailure4;
                PlayerController$$ExternalSyntheticLambda19 playerController$$ExternalSyntheticLambda19;
                PlaybackEngine.Crossfade crossfade2;
                long j2;
                boolean z2;
                boolean z3;
                PlaybackEngine.Tail tail;
                Double valueOf;
                ExoPlayerImpl exoPlayerImpl2;
                switch (i) {
                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                        PlaybackEngine playbackEngine2 = this.f$0;
                        if (playbackEngine2.crossfade == PlaybackEngine.Crossfade.armed) {
                            PlaybackEngine.Tail tail2 = playbackEngine2.tail;
                            CrossfadeTiming$Plan crossfadeTiming$Plan2 = playbackEngine2.plan;
                            if (tail2 != null && crossfadeTiming$Plan2 != null && playbackEngine2.crossfadeStillWanted()) {
                                long currentPosition = playbackEngine2.player.getCurrentPosition();
                                float currentSpeed = playbackEngine2.currentSpeed();
                                if (currentPosition >= crossfadeTiming$Plan2.rollAt - ((long) (15 * currentSpeed))) {
                                    if (!crossfadeTiming$Plan2.alongside) {
                                        playbackEngine2.handOver(tail2, currentPosition, false);
                                        break;
                                    } else {
                                        playbackEngine2.startedLateMs = Math.max(0.0d, (currentPosition - r9) / currentSpeed);
                                        playbackEngine2.rollStart = SystemClock.elapsedRealtime();
                                        playbackEngine2.aheadCount = 0;
                                        ExoPlayerImpl exoPlayerImpl3 = tail2.player;
                                        try {
                                            exoPlayerImpl3.setVolume(0.0f);
                                            exoPlayerImpl3.play();
                                        } catch (Throwable th) {
                                            ResultKt.createFailure(th);
                                        }
                                        playbackEngine2.crossfade = PlaybackEngine.Crossfade.rolling;
                                        playbackEngine2.updateTicker();
                                        break;
                                    }
                                } else {
                                    playbackEngine2.handler.postDelayed(playbackEngine2.fireCrossfade, Math.max(1L, (long) ((r9 - currentPosition) / currentSpeed)));
                                    break;
                                }
                            } else {
                                playbackEngine2.cancelCrossfade(true);
                                break;
                            }
                        }
                        break;
                    default:
                        PlaybackEngine playbackEngine3 = this.f$0;
                        playbackEngine3.getClass();
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        PlaybackEngine.Fade fade = playbackEngine3.fade;
                        if (fade != null) {
                            float min = Math.min(1.0f, (elapsedRealtime - fade.start) / fade.durationMs);
                            ExoPlayerImpl exoPlayerImpl4 = playbackEngine3.player;
                            float f = fade.to;
                            float f2 = fade.from;
                            exoPlayerImpl4.setVolume(((f - f2) * min) + f2);
                            if (min >= 1.0f) {
                                playbackEngine3.fade = null;
                                Function0 function0 = fade.completion;
                                if (function0 != null) {
                                    function0.invoke();
                                }
                            }
                        }
                        int ordinal = playbackEngine3.crossfade.ordinal();
                        double[] samples = playbackEngine3.aheadSamples;
                        ExoPlayerImpl exoPlayerImpl5 = playbackEngine3.player;
                        PlaybackEngine.Crossfade crossfade3 = PlaybackEngine.Crossfade.swapping;
                        if (ordinal != 2) {
                            if (ordinal == 3) {
                                PlaybackEngine.Tail tail3 = playbackEngine3.tail;
                                if (tail3 == null || !playbackEngine3.crossfadeStillWanted()) {
                                    playbackEngine3.cancelCrossfade(true);
                                } else {
                                    float min2 = Math.min(1.0f, (elapsedRealtime - playbackEngine3.swapStart) / 60);
                                    try {
                                        tail3.player.setVolume(min2);
                                    } catch (Throwable th2) {
                                        ResultKt.createFailure(th2);
                                    }
                                    exoPlayerImpl5.setVolume((1.0f - min2) * playbackEngine3.swapFromVolume);
                                    if (min2 >= 1.0f) {
                                        if (playbackEngine3.swapStart - playbackEngine3.rollStart >= 800) {
                                            int i4 = playbackEngine3.aheadCount;
                                            Intrinsics.checkNotNullParameter(samples, "samples");
                                            if (i4 < 3) {
                                                valueOf = null;
                                            } else {
                                                double[] copyOf = Arrays.copyOf(samples, i4);
                                                Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
                                                if (copyOf.length > 1) {
                                                    Arrays.sort(copyOf);
                                                }
                                                valueOf = Double.valueOf(copyOf[i4 / 2]);
                                            }
                                            if (valueOf != null) {
                                                double doubleValue = valueOf.doubleValue();
                                                long j3 = playbackEngine3.startLatencyMs;
                                                double d = playbackEngine3.startedLateMs;
                                                if (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue) || Double.isInfinite(d) || Double.isNaN(d)) {
                                                    tail = tail3;
                                                } else {
                                                    tail = tail3;
                                                    j3 = Collections.coerceIn((long) ((j3 - doubleValue) - Math.max(0.0d, d)), 0L, 600L);
                                                }
                                                playbackEngine3.startLatencyMs = j3;
                                                playbackEngine3.handOver(tail, exoPlayerImpl5.getCurrentPosition(), true);
                                            }
                                        }
                                        tail = tail3;
                                        playbackEngine3.handOver(tail, exoPlayerImpl5.getCurrentPosition(), true);
                                    }
                                }
                            } else if (ordinal == 4) {
                                double min3 = Math.min(1.0d, (elapsedRealtime - playbackEngine3.rampStart) / Math.max(1L, playbackEngine3.rampMs));
                                try {
                                    PlaybackEngine.Tail tail4 = playbackEngine3.tail;
                                    if (tail4 != null && (exoPlayerImpl2 = tail4.player) != null) {
                                        exoPlayerImpl2.setVolume((float) Math.cos((min3 * 3.141592653589793d) / 2));
                                    }
                                } catch (Throwable th3) {
                                    ResultKt.createFailure(th3);
                                }
                                exoPlayerImpl5.setVolume((float) Math.sin((3.141592653589793d * min3) / 2));
                                if (min3 >= 1.0d) {
                                    playbackEngine3.cancelCrossfade(true);
                                }
                            }
                            playbackEngine = playbackEngine3;
                            crossfade = crossfade3;
                        } else {
                            PlaybackEngine.Tail tail5 = playbackEngine3.tail;
                            CrossfadeTiming$Plan crossfadeTiming$Plan3 = playbackEngine3.plan;
                            if (tail5 != null) {
                                ExoPlayerImpl exoPlayerImpl6 = tail5.player;
                                if (crossfadeTiming$Plan3 != null) {
                                    if (playbackEngine3.crossfadeStillWanted()) {
                                        float currentSpeed2 = playbackEngine3.currentSpeed();
                                        long currentPosition2 = exoPlayerImpl5.getCurrentPosition();
                                        try {
                                            createFailure = Boolean.valueOf(exoPlayerImpl6.isPlaying());
                                        } catch (Throwable th4) {
                                            createFailure = ResultKt.createFailure(th4);
                                        }
                                        Object obj = Boolean.FALSE;
                                        if (createFailure instanceof Result.Failure) {
                                            createFailure = obj;
                                        }
                                        boolean booleanValue = ((Boolean) createFailure).booleanValue();
                                        if (booleanValue) {
                                            try {
                                                createFailure2 = Long.valueOf(exoPlayerImpl6.getCurrentPosition());
                                            } catch (Throwable th5) {
                                                createFailure2 = ResultKt.createFailure(th5);
                                            }
                                            Object valueOf2 = Long.valueOf(currentPosition2);
                                            if (createFailure2 instanceof Result.Failure) {
                                                createFailure2 = valueOf2;
                                            }
                                            crossfade = crossfade3;
                                            double longValue = (((Number) createFailure2).longValue() - currentPosition2) / currentSpeed2;
                                            playbackEngine = playbackEngine3;
                                            if (playbackEngine.aheadCount == samples.length) {
                                                System.arraycopy(samples, 1, samples, 0, samples.length - 1);
                                                playbackEngine.aheadCount--;
                                            }
                                            int i5 = playbackEngine.aheadCount;
                                            playbackEngine.aheadCount = i5 + 1;
                                            samples[i5] = longValue;
                                        } else {
                                            playbackEngine = playbackEngine3;
                                            crossfade = crossfade3;
                                        }
                                        if (currentPosition2 >= crossfadeTiming$Plan3.swapAt - ((long) (16 * currentSpeed2))) {
                                            if (booleanValue) {
                                                RootViewKt$$ExternalSyntheticLambda4 rootViewKt$$ExternalSyntheticLambda4 = playbackEngine.provideNextIndex;
                                                if ((rootViewKt$$ExternalSyntheticLambda4 != null ? (Integer) rootViewKt$$ExternalSyntheticLambda4.invoke() : null) == null) {
                                                    playbackEngine.cancelCrossfade(true);
                                                } else {
                                                    playbackEngine.fade = null;
                                                    exoPlayerImpl5.verifyApplicationThread();
                                                    playbackEngine.swapFromVolume = exoPlayerImpl5.volume;
                                                    playbackEngine.swapStart = elapsedRealtime;
                                                    playbackEngine.crossfade = crossfade;
                                                }
                                            } else {
                                                playbackEngine.handOver(tail5, currentPosition2, false);
                                            }
                                        }
                                    } else {
                                        z = true;
                                        playbackEngine = playbackEngine3;
                                        crossfade = crossfade3;
                                        playbackEngine.cancelCrossfade(z);
                                    }
                                }
                            }
                            playbackEngine = playbackEngine3;
                            crossfade = crossfade3;
                            z = true;
                            playbackEngine.cancelCrossfade(z);
                        }
                        if (playbackEngine.player.getMediaItemCount() > 0) {
                            long duration = playbackEngine.player.getDuration();
                            if (duration != -9223372036854775807L && duration > 0) {
                                playbackEngine.lastKnownDurationMs = duration;
                            }
                            if (playbackEngine.crossfade == PlaybackEngine.Crossfade.idle) {
                                AppSettings appSettings2 = playbackEngine.settings;
                                if (appSettings2.getCrossfadeEnabled() && !appSettings2.getCrossfadeOnManualSkipOnly() && playbackEngine.lastPublishedPlaying && !playbackEngine.pausePending) {
                                    ExoPlayerImpl exoPlayerImpl7 = playbackEngine.player;
                                    if (exoPlayerImpl7.getPlaybackState() == 3) {
                                        long duration2 = exoPlayerImpl7.getDuration();
                                        if (duration2 != -9223372036854775807L && duration2 > 0) {
                                            long currentPosition3 = exoPlayerImpl7.getCurrentPosition();
                                            float currentSpeed3 = playbackEngine.currentSpeed();
                                            double d2 = ((duration2 - currentPosition3) / currentSpeed3) / 1000.0d;
                                            AppSettings appSettings3 = playbackEngine.settings;
                                            appSettings3.getClass();
                                            double doubleValue2 = ((Number) appSettings3.crossfadeSeconds$delegate.getValue(AppSettings.$$delegatedProperties[2])).doubleValue();
                                            double d3 = 0.2d;
                                            if (!Double.isInfinite(doubleValue2) && !Double.isNaN(doubleValue2)) {
                                                d3 = Math.max(0.2d, doubleValue2);
                                            }
                                            double d4 = 3.0d + d3;
                                            Double d5 = playbackEngine.tickerInterval;
                                            if (d2 <= d4 + (d5 != null ? d5.doubleValue() : 0.0d) && d2 > 0.05d && (currentMediaItem = exoPlayerImpl7.getCurrentMediaItem()) != null) {
                                                RootViewKt$$ExternalSyntheticLambda4 rootViewKt$$ExternalSyntheticLambda42 = playbackEngine.provideNextIndex;
                                                if ((rootViewKt$$ExternalSyntheticLambda42 != null ? (Integer) rootViewKt$$ExternalSyntheticLambda42.invoke() : null) != null) {
                                                    ParcelableSnapshotMutableState parcelableSnapshotMutableState = AudioSessionManager.currentRouteName$delegate;
                                                    OutputRoute currentRoute = AudioSessionManager.getCurrentRoute();
                                                    if (currentRoute == null || (str = currentRoute.key) == null) {
                                                        str = "";
                                                    }
                                                    if (!str.equals(playbackEngine.startLatencyRoute)) {
                                                        playbackEngine.startLatencyRoute = str;
                                                        double doubleValue3 = AudioSessionManager.outputLatency$delegate.getDoubleValue();
                                                        playbackEngine.startLatencyMs = (Double.isInfinite(doubleValue3) || Double.isNaN(doubleValue3) || doubleValue3 <= 0.0d) ? 80L : Collections.coerceIn((long) (doubleValue3 * 1000), 20L, 400L);
                                                    }
                                                    long j4 = playbackEngine.startLatencyMs;
                                                    if (duration2 <= 0 || currentPosition3 < 0 || currentPosition3 >= duration2) {
                                                        appSettings = appSettings2;
                                                    } else {
                                                        float coerceIn = (Float.isInfinite(currentSpeed3) || Float.isNaN(currentSpeed3)) ? 1.0f : Collections.coerceIn(currentSpeed3, 0.25f, 4.0f);
                                                        double max = (Double.isInfinite(d3) || Double.isNaN(d3)) ? 0.0d : Math.max(0.0d, d3);
                                                        long j5 = currentPosition3 + ((long) (300 * coerceIn));
                                                        appSettings = appSettings2;
                                                        long j6 = duration2 - 50;
                                                        long min4 = Math.min(Math.max(j5, (duration2 - ((long) (coerceIn * (max * 1000)))) - ((long) (60 * coerceIn))), j6);
                                                        if (min4 > currentPosition3) {
                                                            j = elapsedRealtime;
                                                            long max2 = Math.max(j5, min4 - ((long) (1000 * coerceIn)));
                                                            crossfadeTiming$Plan = ((long) (((float) (min4 - max2)) / coerceIn)) < 250 ? new CrossfadeTiming$Plan(min4, min4, min4, false) : new CrossfadeTiming$Plan(max2, Math.max(0L, Math.min(max2 + ((long) (Collections.coerceIn(j4, 0L, 600L) * coerceIn)), j6)), min4, true);
                                                            if (crossfadeTiming$Plan != null) {
                                                                PlaybackEngine.Tail tail6 = playbackEngine.tail;
                                                                if (tail6 == null) {
                                                                    try {
                                                                        createFailure3 = new PlaybackEngine.Tail(playbackEngine);
                                                                    } catch (Throwable th6) {
                                                                        createFailure3 = ResultKt.createFailure(th6);
                                                                    }
                                                                    if (createFailure3 instanceof Result.Failure) {
                                                                        createFailure3 = null;
                                                                    }
                                                                    tail6 = (PlaybackEngine.Tail) createFailure3;
                                                                    if (tail6 == null) {
                                                                        tail6 = null;
                                                                        break;
                                                                    } else {
                                                                        playbackEngine.tail = tail6;
                                                                        break;
                                                                    }
                                                                }
                                                                PlaybackEngine.Tail tail7 = tail6;
                                                                try {
                                                                    SonoraAudioProcessor sonoraAudioProcessor2 = tail7.processor;
                                                                    SynchronizedLazyImpl synchronizedLazyImpl = DspParams.flatBands$delegate;
                                                                    sonoraAudioProcessor2.setParams(EqResponse.from(appSettings, playbackEngine.currentGainDb), null, 0);
                                                                    tail7.player.setPlaybackParameters(exoPlayerImpl7.getPlaybackParameters());
                                                                    tail7.player.setVolume(crossfadeTiming$Plan.alongside ? 0.0f : 1.0f);
                                                                    tail7.player.setPlayWhenReady(false);
                                                                    tail7.player.setMediaItem(currentMediaItem, crossfadeTiming$Plan.cueAt);
                                                                    tail7.player.prepare();
                                                                    createFailure4 = Unit.INSTANCE;
                                                                } catch (Throwable th7) {
                                                                    createFailure4 = ResultKt.createFailure(th7);
                                                                }
                                                                if (Result.m708exceptionOrNullimpl(createFailure4) != null) {
                                                                    try {
                                                                        tail7.player.stop();
                                                                    } catch (Throwable th8) {
                                                                        ResultKt.createFailure(th8);
                                                                    }
                                                                } else {
                                                                    playbackEngine.tailGainDb = playbackEngine.currentGainDb;
                                                                    playbackEngine.plan = crossfadeTiming$Plan;
                                                                    playbackEngine.crossfade = PlaybackEngine.Crossfade.armed;
                                                                    playbackEngine.armedIndex = exoPlayerImpl7.getCurrentMediaItemIndex();
                                                                    Handler handler = playbackEngine.handler;
                                                                    PlaybackEngine$$ExternalSyntheticLambda2 playbackEngine$$ExternalSyntheticLambda2 = playbackEngine.fireCrossfade;
                                                                    handler.removeCallbacks(playbackEngine$$ExternalSyntheticLambda2);
                                                                    handler.postDelayed(playbackEngine$$ExternalSyntheticLambda2, Math.max(1L, (long) ((crossfadeTiming$Plan.rollAt - currentPosition3) / currentSpeed3)));
                                                                }
                                                            }
                                                            playerController$$ExternalSyntheticLambda19 = playbackEngine.onTick;
                                                            if (playerController$$ExternalSyntheticLambda19 != null) {
                                                                playerController$$ExternalSyntheticLambda19.invoke(Double.valueOf(playbackEngine.getCurrentTime()), Double.valueOf(playbackEngine.getCurrentDuration()));
                                                            }
                                                            if (playbackEngine.processor.finalEndQueued && playbackEngine.lastPublishedPlaying && !playbackEngine.pausePending && (crossfade2 = playbackEngine.crossfade) != crossfade && crossfade2 != PlaybackEngine.Crossfade.fading && playbackEngine.player.getPlaybackState() == 3) {
                                                                j2 = j - playbackEngine.processor.finalEndQueuedAtMs;
                                                                if (j2 >= ((long) (playbackEngine.processor.ringOutSeconds * 1000)) + 2000) {
                                                                    long duration3 = playbackEngine.player.getDuration();
                                                                    if (duration3 != -9223372036854775807L && duration3 > 0) {
                                                                        float currentSpeed4 = playbackEngine.currentSpeed();
                                                                        if ((duration3 - playbackEngine.player.getCurrentPosition()) / currentSpeed4 >= 3000.0f) {
                                                                            long j7 = duration3 - playbackEngine.segmentStartMs;
                                                                            long heardMs = playbackEngine.heardMs() - ((long) (j2 * currentSpeed4));
                                                                            if (j7 <= 3000 || heardMs >= 1000) {
                                                                                z2 = true;
                                                                                z3 = false;
                                                                            } else {
                                                                                z2 = true;
                                                                                z3 = true;
                                                                            }
                                                                            playbackEngine.cancelCrossfade(z2);
                                                                            PlayerController$$ExternalSyntheticLambda0 playerController$$ExternalSyntheticLambda0 = playbackEngine.onRanOutEarly;
                                                                            if (playerController$$ExternalSyntheticLambda0 != null) {
                                                                                playerController$$ExternalSyntheticLambda0.invoke(Boolean.valueOf(z3));
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    j = elapsedRealtime;
                                                    crossfadeTiming$Plan = null;
                                                    if (crossfadeTiming$Plan != null) {
                                                    }
                                                    playerController$$ExternalSyntheticLambda19 = playbackEngine.onTick;
                                                    if (playerController$$ExternalSyntheticLambda19 != null) {
                                                    }
                                                    if (playbackEngine.processor.finalEndQueued) {
                                                        j2 = j - playbackEngine.processor.finalEndQueuedAtMs;
                                                        if (j2 >= ((long) (playbackEngine.processor.ringOutSeconds * 1000)) + 2000) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            j = elapsedRealtime;
                            playerController$$ExternalSyntheticLambda19 = playbackEngine.onTick;
                            if (playerController$$ExternalSyntheticLambda19 != null) {
                            }
                            if (playbackEngine.processor.finalEndQueued) {
                            }
                        }
                        playbackEngine.handler.removeCallbacks(playbackEngine.tickRunnable);
                        Double desiredTickInterval = playbackEngine.desiredTickInterval();
                        playbackEngine.tickerInterval = desiredTickInterval;
                        if (desiredTickInterval != null) {
                            playbackEngine.handler.postDelayed(playbackEngine.tickRunnable, (long) (desiredTickInterval.doubleValue() * 1000));
                            break;
                        }
                        break;
                }
            }
        };
        ShuffleOrder.UnshuffledShuffleOrder unshuffledShuffleOrder = new ShuffleOrder.UnshuffledShuffleOrder(0);
        exoPlayerImpl.verifyApplicationThread();
        Log.checkArgument(exoPlayerImpl.mediaSourceHolderSnapshots.size() == 0);
        exoPlayerImpl.shuffleOrder = unshuffledShuffleOrder;
        PlaylistTimeline createMaskingTimeline = exoPlayerImpl.createMaskingTimeline();
        PlaybackInfo maskTimelineAndPosition = exoPlayerImpl.maskTimelineAndPosition(exoPlayerImpl.playbackInfo, createMaskingTimeline, exoPlayerImpl.maskWindowPositionMsOrGetPeriodPositionUs(createMaskingTimeline, exoPlayerImpl.getCurrentMediaItemIndex(), exoPlayerImpl.getCurrentPosition()));
        exoPlayerImpl.pendingOperationAcks++;
        exoPlayerImpl.internalPlayer.handler.obtainMessage(21, unshuffledShuffleOrder).sendToTarget();
        exoPlayerImpl.updatePlaybackInfo(maskTimelineAndPosition, 0, false, 5, -9223372036854775807L, -1, false);
        exoPlayerImpl.listeners.add(new Listener());
        JobKt.launch$default(scope, null, null, new AnonymousClass1(null), 3);
        JobKt.launch$default(scope, null, null, new AnonymousClass2(null), 3);
    }

    public static long seconds(double d) {
        if (Double.isInfinite(d) || Double.isNaN(d) || d <= 0.0d) {
            return 0L;
        }
        return (long) (d * 1000);
    }

    public final void beginStretch(long j) {
        this.segmentStartMs = j;
        this.lastKnownDurationMs = -9223372036854775807L;
        this.heardBeforeMs = 0L;
        if (this.heardSince != 0) {
            this.heardSince = SystemClock.elapsedRealtime();
        }
    }

    public final void cancelCrossfade(boolean z) {
        ExoPlayerImpl exoPlayerImpl;
        this.handler.removeCallbacks(this.fireCrossfade);
        Crossfade crossfade = this.crossfade;
        Crossfade crossfade2 = Crossfade.idle;
        if (crossfade == crossfade2) {
            return;
        }
        boolean z2 = crossfade == Crossfade.swapping || crossfade == Crossfade.fading;
        this.crossfade = crossfade2;
        this.plan = null;
        try {
            Tail tail = this.tail;
            if (tail != null && (exoPlayerImpl = tail.player) != null) {
                exoPlayerImpl.stop();
                exoPlayerImpl.clearMediaItems();
            }
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
        if (z2 && z && this.fade == null) {
            this.player.setVolume(1.0f);
        }
        updateTicker();
    }

    public final boolean crossfadeStillWanted() {
        if (this.tail != null && this.lastPublishedPlaying && !this.pausePending && this.player.getCurrentMediaItemIndex() == this.armedIndex) {
            AppSettings appSettings = this.settings;
            if (appSettings.getCrossfadeEnabled() && !appSettings.getCrossfadeOnManualSkipOnly()) {
                return true;
            }
        }
        return false;
    }

    public final float currentSpeed() {
        return Math.max(0.25f, this.player.getPlaybackParameters().speed);
    }

    public final Double desiredTickInterval() {
        Crossfade crossfade;
        if (this.fade != null || (crossfade = this.crossfade) == Crossfade.rolling || crossfade == Crossfade.swapping || crossfade == Crossfade.fading) {
            return Double.valueOf(0.03333333333333333d);
        }
        if (this.lastPublishedPlaying) {
            return this.isForeground ? Double.valueOf(0.25d) : Double.valueOf(1.0d);
        }
        return null;
    }

    public final boolean effectivelyPlaying() {
        ExoPlayerImpl exoPlayerImpl = this.player;
        int playbackState = exoPlayerImpl.getPlaybackState();
        return (!exoPlayerImpl.getPlayWhenReady() || this.pausePending || playbackState == 1 || playbackState == 4 || exoPlayerImpl.getPlaybackSuppressionReason() != 0) ? false : true;
    }

    public final double getCurrentDuration() {
        long duration = this.player.getDuration();
        return (duration == -9223372036854775807L || duration <= 0) ? this.fallbackDuration : duration / 1000.0d;
    }

    public final double getCurrentTime() {
        if (this.player.getMediaItemCount() == 0) {
            return 0.0d;
        }
        double max = Math.max(0.0d, r0.getCurrentPosition() / 1000.0d);
        double currentDuration = getCurrentDuration();
        return currentDuration > 0.0d ? Math.min(max, currentDuration) : max;
    }

    public final void handOver(Tail tail, long j, boolean z) {
        RootViewKt$$ExternalSyntheticLambda4 rootViewKt$$ExternalSyntheticLambda4 = this.provideNextIndex;
        Integer num = rootViewKt$$ExternalSyntheticLambda4 != null ? (Integer) rootViewKt$$ExternalSyntheticLambda4.invoke() : null;
        if (num != null) {
            ExoPlayerImpl exoPlayerImpl = this.player;
            if (Collections.until(0, exoPlayerImpl.getMediaItemCount()).contains(num.intValue())) {
                if (!z) {
                    try {
                        CrossfadeTiming$Plan crossfadeTiming$Plan = this.plan;
                        long j2 = crossfadeTiming$Plan != null ? crossfadeTiming$Plan.cueAt : j;
                        if (this.crossfade == Crossfade.armed) {
                            if (Math.abs(j - j2) > 80) {
                            }
                            tail.player.setVolume(1.0f);
                            tail.player.play();
                        }
                        ExoPlayerImpl exoPlayerImpl2 = tail.player;
                        exoPlayerImpl2.getClass();
                        exoPlayerImpl2.seekTo(exoPlayerImpl2.getCurrentMediaItemIndex(), j, false);
                        tail.player.setVolume(1.0f);
                        tail.player.play();
                    } catch (Throwable th) {
                        ResultKt.createFailure(th);
                    }
                }
                this.fade = null;
                exoPlayerImpl.setVolume(0.0f);
                beginStretch(0L);
                exoPlayerImpl.seekTo(num.intValue(), 0L, false);
                this.crossfade = Crossfade.fading;
                this.rampStart = SystemClock.elapsedRealtime();
                AppSettings appSettings = this.settings;
                appSettings.getClass();
                double doubleValue = ((Number) appSettings.crossfadeSeconds$delegate.getValue(AppSettings.$$delegatedProperties[2])).doubleValue();
                double d = 0.2d;
                if (!Double.isInfinite(doubleValue) && !Double.isNaN(doubleValue)) {
                    d = Math.max(0.2d, doubleValue);
                }
                this.rampMs = (long) (d * 1000);
                updateTicker();
                this.songGeneration++;
                PlayerController$$ExternalSyntheticLambda19 playerController$$ExternalSyntheticLambda19 = this.onAdvanced;
                if (playerController$$ExternalSyntheticLambda19 != null) {
                    playerController$$ExternalSyntheticLambda19.invoke(num, Boolean.FALSE);
                    return;
                }
                return;
            }
        }
        cancelCrossfade(true);
    }

    public final long heardMs() {
        long j;
        if (this.heardSince != 0) {
            j = (long) (currentSpeed() * (SystemClock.elapsedRealtime() - this.heardSince));
        } else {
            j = 0;
        }
        return Math.max(0L, j) + this.heardBeforeMs;
    }

    public final void jump(int i, boolean z) {
        if (i >= 0) {
            ExoPlayerImpl exoPlayerImpl = this.player;
            if (i < exoPlayerImpl.getMediaItemCount()) {
                cancelCrossfade(true);
                beginStretch(seconds(0.0d));
                exoPlayerImpl.seekTo(i, this.segmentStartMs, false);
                if (exoPlayerImpl.getPlaybackState() == 1) {
                    exoPlayerImpl.prepare();
                }
                if (z) {
                    startPlayback(true);
                } else {
                    pauseNow();
                }
                PlayerController$$ExternalSyntheticLambda19 playerController$$ExternalSyntheticLambda19 = this.onTick;
                if (playerController$$ExternalSyntheticLambda19 != null) {
                    playerController$$ExternalSyntheticLambda19.invoke(Double.valueOf(getCurrentTime()), Double.valueOf(getCurrentDuration()));
                }
            }
        }
    }

    public final void load(ArrayList arrayList, int i, double d, boolean z) {
        if (arrayList.isEmpty()) {
            return;
        }
        cancelCrossfade(true);
        this.fade = null;
        this.pausePending = false;
        beginStretch(seconds(d));
        int coerceIn = Collections.coerceIn(i, 0, arrayList.size() - 1);
        long j = this.segmentStartMs;
        ExoPlayerImpl exoPlayerImpl = this.player;
        exoPlayerImpl.setMediaItems(arrayList, coerceIn, j);
        exoPlayerImpl.prepare();
        if (z) {
            startPlayback(true);
        } else {
            pauseNow();
        }
        PlayerController$$ExternalSyntheticLambda19 playerController$$ExternalSyntheticLambda19 = this.onTick;
        if (playerController$$ExternalSyntheticLambda19 != null) {
            playerController$$ExternalSyntheticLambda19.invoke(Double.valueOf(getCurrentTime()), Double.valueOf(getCurrentDuration()));
        }
    }

    public final DefaultMediaSourceFactory mediaSourceFactory() {
        LoaderManagerImpl loaderManagerImpl = new LoaderManagerImpl(new LoaderManagerImpl(this.context, 23), 25, new Snapshot$Companion$$ExternalSyntheticLambda0(26, this));
        DefaultExtractorsFactory defaultExtractorsFactory = new DefaultExtractorsFactory();
        synchronized (defaultExtractorsFactory) {
            defaultExtractorsFactory.constantBitrateSeekingEnabled = true;
        }
        return new DefaultMediaSourceFactory(loaderManagerImpl, defaultExtractorsFactory);
    }

    public final void pauseNow() {
        this.fade = null;
        this.pausePending = false;
        this.player.pause();
        publishPlayState();
    }

    public final boolean playlistMatches(List ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        ExoPlayerImpl exoPlayerImpl = this.player;
        if (exoPlayerImpl.getMediaItemCount() != ids.size()) {
            return false;
        }
        int size = ids.size();
        for (int i = 0; i < size; i++) {
            if (!Intrinsics.areEqual(exoPlayerImpl.getMediaItemAt(i).mediaId, ids.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final void publishPlayState() {
        Crossfade crossfade;
        boolean effectivelyPlaying = effectivelyPlaying();
        if (effectivelyPlaying == this.lastPublishedPlaying) {
            updateTicker();
            return;
        }
        this.lastPublishedPlaying = effectivelyPlaying;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!effectivelyPlaying) {
            if (this.heardSince != 0) {
                this.heardBeforeMs = Math.max(0L, (long) (currentSpeed() * (elapsedRealtime - r5))) + this.heardBeforeMs;
                this.heardSince = 0L;
            }
        } else if (this.heardSince == 0) {
            this.heardSince = Math.max(1L, elapsedRealtime);
        }
        if (!effectivelyPlaying) {
            cancelCrossfade(!this.pausePending);
        } else if (this.fade == null && (crossfade = this.crossfade) != Crossfade.swapping && crossfade != Crossfade.fading) {
            ExoPlayerImpl exoPlayerImpl = this.player;
            exoPlayerImpl.verifyApplicationThread();
            if (exoPlayerImpl.volume < 1.0f) {
                exoPlayerImpl.setVolume(1.0f);
            }
        }
        updateTicker();
        PlayerController$$ExternalSyntheticLambda0 playerController$$ExternalSyntheticLambda0 = this.onPlayStateChanged;
        if (playerController$$ExternalSyntheticLambda0 != null) {
            playerController$$ExternalSyntheticLambda0.invoke(Boolean.valueOf(effectivelyPlaying));
        }
    }

    public final void pushDsp() {
        SonoraAudioProcessor sonoraAudioProcessor;
        SynchronizedLazyImpl synchronizedLazyImpl = DspParams.flatBands$delegate;
        double d = this.currentGainDb;
        AppSettings appSettings = this.settings;
        DspParams from = EqResponse.from(appSettings, d);
        Double d2 = this.nextGainDb;
        this.processor.setParams(from, d2 != null ? EqResponse.from(appSettings, d2.doubleValue()) : null, this.songGeneration);
        if (this.crossfade != Crossfade.idle) {
            try {
                Tail tail = this.tail;
                if (tail == null || (sonoraAudioProcessor = tail.processor) == null) {
                    return;
                }
                sonoraAudioProcessor.setParams(EqResponse.from(appSettings, this.tailGainDb), null, 0);
            } catch (Throwable th) {
                ResultKt.createFailure(th);
            }
        }
    }

    public final boolean rangeMatches(int i, int i2, List list) {
        if (i2 - i != list.size()) {
            return false;
        }
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (!Intrinsics.areEqual(this.player.getMediaItemAt(i + i3), list.get(i3))) {
                return false;
            }
        }
        return true;
    }

    public final void rearm(int i) {
        cancelCrossfade(true);
        this.fade = null;
        this.pausePending = false;
        ExoPlayerImpl exoPlayerImpl = this.player;
        exoPlayerImpl.pause();
        if (i >= 0 && i < exoPlayerImpl.getMediaItemCount()) {
            beginStretch(0L);
            exoPlayerImpl.seekTo(i, 0L, false);
        }
        publishPlayState();
    }

    public final void startFade(float f, double d, Function0 function0) {
        long j = 10;
        if (!Double.isInfinite(d) && !Double.isNaN(d)) {
            j = Math.max(10L, (long) (d * 1000));
        }
        ExoPlayerImpl exoPlayerImpl = this.player;
        exoPlayerImpl.verifyApplicationThread();
        this.fade = new Fade(exoPlayerImpl.volume, f, SystemClock.elapsedRealtime(), j, function0);
        updateTicker();
    }

    public final void startPlayback(boolean z) {
        boolean z2 = this.pausePending;
        this.pausePending = false;
        ExoPlayerImpl exoPlayerImpl = this.player;
        if (exoPlayerImpl.getPlaybackState() == 1) {
            exoPlayerImpl.prepare();
        }
        if (exoPlayerImpl.getPlaybackState() == 4) {
            exoPlayerImpl.seekTo(exoPlayerImpl.getCurrentMediaItemIndex(), 0L, false);
        }
        Crossfade crossfade = this.crossfade;
        if (crossfade != Crossfade.swapping && crossfade != Crossfade.fading) {
            AppSettings appSettings = this.settings;
            if (z2) {
                appSettings.getClass();
                startFade(1.0f, ((Number) appSettings.pauseFadeMS$delegate.getValue(AppSettings.$$delegatedProperties[5])).doubleValue() / 1000, null);
            } else if (z) {
                appSettings.getClass();
                KProperty[] kPropertyArr = AppSettings.$$delegatedProperties;
                if (((Boolean) appSettings.fadeOnPauseResume$delegate.getValue(kPropertyArr[4])).booleanValue()) {
                    exoPlayerImpl.setVolume(0.0f);
                    startFade(1.0f, ((Number) appSettings.pauseFadeMS$delegate.getValue(kPropertyArr[5])).doubleValue() / 1000, null);
                } else {
                    this.fade = null;
                    exoPlayerImpl.setVolume(1.0f);
                }
            }
        }
        exoPlayerImpl.play();
        publishPlayState();
    }

    public final boolean syncAroundCurrent(int i, ArrayList arrayList) {
        ExoPlayerImpl exoPlayerImpl = this.player;
        int mediaItemCount = exoPlayerImpl.getMediaItemCount();
        int currentMediaItemIndex = exoPlayerImpl.getCurrentMediaItemIndex();
        if (mediaItemCount == 0 || i < 0 || i >= arrayList.size() || currentMediaItemIndex < 0 || currentMediaItemIndex >= mediaItemCount || !Intrinsics.areEqual(exoPlayerImpl.getMediaItemAt(currentMediaItemIndex).mediaId, ((MediaItem) arrayList.get(i)).mediaId)) {
            return false;
        }
        List subList = arrayList.subList(i + 1, arrayList.size());
        int i2 = currentMediaItemIndex + 1;
        if (!rangeMatches(i2, mediaItemCount, subList)) {
            exoPlayerImpl.replaceMediaItems(i2, mediaItemCount, subList);
        }
        List subList2 = arrayList.subList(0, i);
        if (rangeMatches(0, currentMediaItemIndex, subList2)) {
            return true;
        }
        exoPlayerImpl.replaceMediaItems(0, currentMediaItemIndex, subList2);
        return true;
    }

    public final void updateTicker() {
        Double desiredTickInterval = desiredTickInterval();
        Double d = this.tickerInterval;
        if (desiredTickInterval == null) {
            if (d == null) {
                return;
            }
        } else if (d != null && desiredTickInterval.doubleValue() == d.doubleValue()) {
            return;
        }
        Handler handler = this.handler;
        PlaybackEngine$$ExternalSyntheticLambda2 playbackEngine$$ExternalSyntheticLambda2 = this.tickRunnable;
        handler.removeCallbacks(playbackEngine$$ExternalSyntheticLambda2);
        this.tickerInterval = desiredTickInterval;
        if (desiredTickInterval != null) {
            handler.postDelayed(playbackEngine$$ExternalSyntheticLambda2, (long) (desiredTickInterval.doubleValue() * 1000));
        }
    }
}
