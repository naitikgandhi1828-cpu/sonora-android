package com.sonora.player.drive;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import coil.network.HttpException;
import coil.size.Dimension;
import com.sonora.player.audio.LoudnessAnalyzer$measure$2$$ExternalSyntheticLambda0;
import com.sonora.player.drive.VideoAudioExtractor$Failure;
import java.io.File;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* loaded from: classes.dex */
public final class VideoAudioExtractor$extractAudio$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ File $destination;
    public final /* synthetic */ File $video;
    public final /* synthetic */ File $workFolder;
    public /* synthetic */ Object L$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoAudioExtractor$extractAudio$2(File file, File file2, File file3, Continuation continuation) {
        super(2, continuation);
        this.$video = file;
        this.$destination = file2;
        this.$workFolder = file3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        VideoAudioExtractor$extractAudio$2 videoAudioExtractor$extractAudio$2 = new VideoAudioExtractor$extractAudio$2(this.$video, this.$destination, this.$workFolder, continuation);
        videoAudioExtractor$extractAudio$2.L$0 = obj;
        return videoAudioExtractor$extractAudio$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VideoAudioExtractor$extractAudio$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object createFailure;
        File file = this.$video;
        ResultKt.throwOnFailure(obj);
        LoudnessAnalyzer$measure$2$$ExternalSyntheticLambda0 loudnessAnalyzer$measure$2$$ExternalSyntheticLambda0 = new LoudnessAnalyzer$measure$2$$ExternalSyntheticLambda0(2, (Job) ((CoroutineScope) this.L$0).getCoroutineContext().get(Job.Key.$$INSTANCE));
        MediaExtractor mediaExtractor = new MediaExtractor();
        try {
            try {
                mediaExtractor.setDataSource(file.getPath());
                Integer firstSoundTrack = DriveNetwork.firstSoundTrack(mediaExtractor);
                if (firstSoundTrack == null) {
                    throw VideoAudioExtractor$Failure.NoSound.INSTANCE;
                }
                MediaFormat trackFormat = mediaExtractor.getTrackFormat(firstSoundTrack.intValue());
                Intrinsics.checkNotNullExpressionValue(trackFormat, "getTrackFormat(...)");
                boolean canCopy = DriveNetwork.canCopy(trackFormat);
                File file2 = this.$destination;
                File parentFile = file2.getAbsoluteFile().getParentFile();
                if (parentFile == null) {
                    throw new VideoAudioExtractor$Failure.CannotSave("");
                }
                parentFile.mkdirs();
                File file3 = this.$workFolder;
                if (file3 != null) {
                    try {
                        file3.mkdirs();
                        createFailure = Boolean.valueOf(file3.isDirectory());
                    } catch (Throwable th) {
                        createFailure = ResultKt.createFailure(th);
                    }
                    Object obj2 = Boolean.FALSE;
                    if (createFailure instanceof Result.Failure) {
                        createFailure = obj2;
                    }
                    if (!((Boolean) createFailure).booleanValue()) {
                        file3 = null;
                    }
                    if (file3 != null) {
                        parentFile = file3;
                    }
                }
                File file4 = new File(parentFile, "." + UUID.randomUUID() + ".m4a");
                VideoAudioExtractor$Method videoAudioExtractor$Method = VideoAudioExtractor$Method.converted;
                try {
                    while (true) {
                        String str = "";
                        for (VideoAudioExtractor$Method videoAudioExtractor$Method2 : canCopy ? CollectionsKt__CollectionsKt.listOf((Object[]) new VideoAudioExtractor$Method[]{VideoAudioExtractor$Method.copied, videoAudioExtractor$Method}) : Dimension.listOf(videoAudioExtractor$Method)) {
                            loudnessAnalyzer$measure$2$$ExternalSyntheticLambda0.invoke();
                            file4.delete();
                            try {
                                int ordinal = videoAudioExtractor$Method2.ordinal();
                                if (ordinal == 0) {
                                    DriveNetwork.access$copySound(file, file4, loudnessAnalyzer$measure$2$$ExternalSyntheticLambda0);
                                } else {
                                    if (ordinal != 1) {
                                        throw new HttpException();
                                    }
                                    DriveNetwork.access$convertSound(file, file4, loudnessAnalyzer$measure$2$$ExternalSyntheticLambda0);
                                }
                                if (file4.length() > 0) {
                                    loudnessAnalyzer$measure$2$$ExternalSyntheticLambda0.invoke();
                                    DriveNetwork.access$carryTags(file, file4);
                                    if (file4.length() > 0) {
                                        if (file2.exists() && !file4.renameTo(file2)) {
                                            file2.delete();
                                        }
                                        if (file4.exists() && !file4.renameTo(file2)) {
                                            throw new VideoAudioExtractor$Failure.CannotSave("The file couldn't be put in Sonora's folder.");
                                        }
                                        return videoAudioExtractor$Method2;
                                    }
                                } else {
                                    continue;
                                }
                            } catch (VideoAudioExtractor$Failure e) {
                                if (e instanceof VideoAudioExtractor$Failure.NoSound) {
                                    throw e;
                                }
                                VideoAudioExtractor$Failure.CannotSave cannotSave = e instanceof VideoAudioExtractor$Failure.CannotSave ? (VideoAudioExtractor$Failure.CannotSave) e : null;
                                str = cannotSave != null ? cannotSave.detail : null;
                                if (str == null) {
                                }
                            } catch (CancellationException e2) {
                                throw e2;
                            } catch (Exception unused) {
                            }
                        }
                        throw new VideoAudioExtractor$Failure.CannotSave(str);
                    }
                } finally {
                    file4.delete();
                }
            } finally {
                try {
                    mediaExtractor.release();
                } catch (Throwable th2) {
                    ResultKt.createFailure(th2);
                }
            }
        } catch (Exception unused2) {
            throw new VideoAudioExtractor$Failure.CannotSave("Android couldn't open the video.");
        }
    }
}
