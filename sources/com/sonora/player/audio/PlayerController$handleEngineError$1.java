package com.sonora.player.audio;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.media3.common.MediaItem;
import androidx.media3.exoplayer.ExoPlayerImpl;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* loaded from: classes.dex */
public final class PlayerController$handleEngineError$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ int $code;
    public final /* synthetic */ File $file;
    public final /* synthetic */ int $generation;
    public final /* synthetic */ boolean $hasAccess;
    public final /* synthetic */ String $id;
    public final /* synthetic */ String $name;
    public final /* synthetic */ boolean $tryRescue;
    public final /* synthetic */ boolean $wantedToPlay;
    public Ref$ObjectRef L$0;
    public Ref$ObjectRef L$1;
    public Ref$BooleanRef L$2;
    public int label;
    public final /* synthetic */ PlayerController this$0;

    /* renamed from: com.sonora.player.audio.PlayerController$handleEngineError$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ int $code;
        public final /* synthetic */ Ref$ObjectRef $failure;
        public final /* synthetic */ File $file;
        public final /* synthetic */ boolean $hasAccess;
        public final /* synthetic */ Ref$BooleanRef $locked;
        public final /* synthetic */ String $name;
        public final /* synthetic */ Ref$ObjectRef $rescue;
        public final /* synthetic */ boolean $tryRescue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref$BooleanRef ref$BooleanRef, boolean z, File file, boolean z2, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, String str, int i, Continuation continuation) {
            super(2, continuation);
            this.$locked = ref$BooleanRef;
            this.$hasAccess = z;
            this.$file = file;
            this.$tryRescue = z2;
            this.$rescue = ref$ObjectRef;
            this.$failure = ref$ObjectRef2;
            this.$name = str;
            this.$code = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$locked, this.$hasAccess, this.$file, this.$tryRescue, this.$rescue, this.$failure, this.$name, this.$code, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        /* JADX WARN: Code restructure failed: missing block: B:49:0x00d4, code lost:
        
            if (r7 > 0) goto L64;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object createFailure;
            Integer num;
            ResultKt.throwOnFailure(obj);
            boolean z = this.$hasAccess;
            File file = this.$file;
            boolean z2 = (z || file == null || file.canRead()) ? false : true;
            this.$locked.element = z2;
            Ref$ObjectRef ref$ObjectRef = this.$rescue;
            if (this.$tryRescue && file != null && !z2) {
                try {
                } catch (Throwable th) {
                    createFailure = ResultKt.createFailure(th);
                }
                if (file.isFile() && file.length() > 16) {
                    RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
                    try {
                        long length = randomAccessFile.length();
                        long id3TagEnd = PcmDecoder.id3TagEnd(randomAccessFile);
                        AudioFileDoctor$Kind sniff$app_release = PcmDecoder.sniff$app_release(PcmDecoder.readAt(randomAccessFile, 0L, 16));
                        AudioFileDoctor$Kind sniff$app_release2 = id3TagEnd > 0 ? PcmDecoder.sniff$app_release(PcmDecoder.readAt(randomAccessFile, id3TagEnd, 16)) : null;
                        AudioFileDoctor$Kind audioFileDoctor$Kind = AudioFileDoctor$Kind.mp3;
                        if (sniff$app_release2 == null || sniff$app_release2 == audioFileDoctor$Kind || !sniff$app_release2.androidCanPlay) {
                            AudioFileDoctor$Kind audioFileDoctor$Kind2 = AudioFileDoctor$Kind.unknown;
                            if (sniff$app_release == null) {
                                sniff$app_release = audioFileDoctor$Kind2;
                            }
                            if (sniff$app_release == audioFileDoctor$Kind || sniff$app_release == AudioFileDoctor$Kind.wav || sniff$app_release == audioFileDoctor$Kind2) {
                                long min = Math.min(length, 16842752L);
                                MappedByteBuffer map = randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, min);
                                if (id3TagEnd < min) {
                                    Intrinsics.checkNotNull(map);
                                    num = PcmDecoder.firstMPEGFrame$app_release(map, (int) id3TagEnd);
                                } else {
                                    num = null;
                                }
                                if (num == null || num.intValue() != id3TagEnd) {
                                    Intrinsics.checkNotNull(map);
                                    Integer firstMPEGFrame$app_release = PcmDecoder.firstMPEGFrame$app_release(map, 0);
                                    if (firstMPEGFrame$app_release != null) {
                                        num = firstMPEGFrame$app_release;
                                    }
                                }
                                if (num != null) {
                                    long intValue = num.intValue();
                                    createFailure = Long.valueOf(intValue);
                                }
                                createFailure = null;
                                CloseableKt.closeFinally(randomAccessFile, null);
                                r4 = (Long) (createFailure instanceof Result.Failure ? null : createFailure);
                            } else {
                                CloseableKt.closeFinally(randomAccessFile, null);
                            }
                        } else {
                            Object valueOf = Long.valueOf(id3TagEnd);
                            CloseableKt.closeFinally(randomAccessFile, null);
                            r4 = valueOf;
                        }
                    } finally {
                    }
                }
                ref$ObjectRef.element = r4;
            }
            if (ref$ObjectRef.element == null) {
                this.$failure.element = PcmDecoder.diagnose(file, this.$name, new Integer(this.$code), z);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerController$handleEngineError$1(int i, PlayerController playerController, boolean z, String str, String str2, File file, int i2, boolean z2, boolean z3, Continuation continuation) {
        super(2, continuation);
        this.$generation = i;
        this.this$0 = playerController;
        this.$wantedToPlay = z;
        this.$name = str;
        this.$id = str2;
        this.$file = file;
        this.$code = i2;
        this.$hasAccess = z2;
        this.$tryRescue = z3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PlayerController$handleEngineError$1(this.$generation, this.this$0, this.$wantedToPlay, this.$name, this.$id, this.$file, this.$code, this.$hasAccess, this.$tryRescue, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PlayerController$handleEngineError$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Ref$ObjectRef ref$ObjectRef;
        Ref$BooleanRef ref$BooleanRef;
        Ref$ObjectRef ref$ObjectRef2;
        String str;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        String str2 = this.$name;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef4 = new Ref$ObjectRef();
            Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(ref$BooleanRef2, this.$hasAccess, this.$file, this.$tryRescue, ref$ObjectRef3, ref$ObjectRef4, str2, this.$code, null);
            this.L$0 = ref$ObjectRef3;
            this.L$1 = ref$ObjectRef4;
            this.L$2 = ref$BooleanRef2;
            z = true;
            this.label = 1;
            if (JobKt.withContext(defaultIoScheduler, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            ref$ObjectRef = ref$ObjectRef3;
            ref$BooleanRef = ref$BooleanRef2;
            ref$ObjectRef2 = ref$ObjectRef4;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ref$BooleanRef = this.L$2;
            ref$ObjectRef2 = this.L$1;
            Ref$ObjectRef ref$ObjectRef5 = this.L$0;
            ResultKt.throwOnFailure(obj);
            ref$ObjectRef = ref$ObjectRef5;
            z = true;
        }
        PlayerController playerController = this.this$0;
        int i2 = playerController.loadGeneration;
        Unit unit = Unit.INSTANCE;
        if (this.$generation != i2) {
            return unit;
        }
        boolean z2 = ref$BooleanRef.element;
        boolean z3 = this.$wantedToPlay;
        if (z2) {
            playerController.setPlaying(false);
            playerController.refreshNowPlaying();
            if (z3) {
                AudioFileDoctor$Failure audioFileDoctor$Failure = (AudioFileDoctor$Failure) ref$ObjectRef2.element;
                if (audioFileDoctor$Failure == null) {
                    audioFileDoctor$Failure = new AudioFileDoctor$Failure(AudioFileDoctor$Problem.unreadable, Scale$$ExternalSyntheticOutline0.m("“", str2, "” could not be read. Check that Sonora still has “All files access” in the phone's settings."));
                }
                playerController.setErrorMessage(audioFileDoctor$Failure.message);
            }
            return unit;
        }
        Long l = (Long) ref$ObjectRef.element;
        if (l != null && (str = this.$id) != null) {
            List queue = playerController.getQueue();
            QueueModel queueModel = playerController.model;
            if (Intrinsics.areEqual(CollectionsKt.getOrNull(queueModel.currentIndex, queue), str)) {
                playerController.rescueTried.add(str);
                MediaItemFactory mediaItemFactory = playerController.items;
                mediaItemFactory.rescueOffsets.put(str, l);
                mediaItemFactory.getClass();
                mediaItemFactory.cache.remove(str);
                int i3 = queueModel.currentIndex;
                MediaItem item = mediaItemFactory.item(str);
                PlaybackEngine playbackEngine = playerController.engine;
                playbackEngine.getClass();
                if (i3 >= 0) {
                    ExoPlayerImpl exoPlayerImpl = playbackEngine.player;
                    if (i3 < exoPlayerImpl.getMediaItemCount()) {
                        exoPlayerImpl.replaceMediaItem(i3, item);
                    }
                }
                playbackEngine.jump(queueModel.currentIndex, z3);
                playerController.setPlaying((z3 && playbackEngine.effectivelyPlaying()) ? z : false);
                return unit;
            }
        }
        AudioFileDoctor$Failure audioFileDoctor$Failure2 = (AudioFileDoctor$Failure) ref$ObjectRef2.element;
        if (audioFileDoctor$Failure2 == null) {
            audioFileDoctor$Failure2 = PcmDecoder.diagnose(this.$file, str2, new Integer(this.$code), this.$hasAccess);
        }
        playerController.handleUnplayable(audioFileDoctor$Failure2, z3);
        return unit;
    }
}
