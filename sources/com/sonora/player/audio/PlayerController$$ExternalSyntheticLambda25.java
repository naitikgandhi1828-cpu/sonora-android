package com.sonora.player.audio;

import android.os.Environment;
import androidx.media3.common.PlaybackException;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.Track;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.sync.SemaphoreAndMutexImpl;

/* loaded from: classes.dex */
public final /* synthetic */ class PlayerController$$ExternalSyntheticLambda25 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ PlayerController$$ExternalSyntheticLambda25(int i, Object obj) {
        this.$r8$classId = i;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        File file;
        Object createFailure;
        boolean isExternalStorageManager;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                int intValue = ((Integer) obj).intValue();
                PlaybackException error = (PlaybackException) obj2;
                boolean booleanValue = ((Boolean) obj3).booleanValue();
                Intrinsics.checkNotNullParameter(error, "error");
                PlayerController playerController = (PlayerController) this.f$0;
                playerController.setPlaying(false);
                int i = playerController.loadGeneration + 1;
                playerController.loadGeneration = i;
                QueueModel queueModel = playerController.model;
                if (intValue >= 0 && intValue < playerController.getQueue().size() && intValue != queueModel.currentIndex) {
                    queueModel.currentIndex = intValue;
                    playerController.publishQueue();
                    playerController.setCurrent((String) playerController.getQueue().get(intValue));
                    playerController.setPosition(playerController.getTrackStart());
                    playerController.positionAtLoad = playerController.getTrackStart();
                }
                playerController.refreshNowPlaying();
                String str = (String) CollectionsKt.getOrNull(queueModel.currentIndex, playerController.getQueue());
                MediaLibrary mediaLibrary = playerController.library;
                Track track = str != null ? mediaLibrary.track(str) : null;
                if (track != null) {
                    File location = mediaLibrary.location(track);
                    if (location == null) {
                        String str2 = track.path;
                        location = new File(str2);
                        if (str2.length() <= 0) {
                            location = null;
                        }
                    }
                    file = location;
                } else {
                    file = null;
                }
                String fileName = track != null ? PlayerController.fileName(track) : "";
                int i2 = error.errorCode;
                boolean z = (str == null || file == null || playerController.rescueTried.contains(str) || (i2 != 3003 && i2 != 3001)) ? false : true;
                try {
                    isExternalStorageManager = Environment.isExternalStorageManager();
                    createFailure = Boolean.valueOf(isExternalStorageManager);
                } catch (Throwable th) {
                    createFailure = ResultKt.createFailure(th);
                }
                Object obj4 = Boolean.TRUE;
                if (createFailure instanceof Result.Failure) {
                    createFailure = obj4;
                }
                JobKt.launch$default(playerController.scope, null, null, new PlayerController$handleEngineError$1(i, playerController, booleanValue, fileName, str, file, i2, ((Boolean) createFailure).booleanValue(), z, null), 3);
                break;
            case 1:
                ((QueueModel$$ExternalSyntheticLambda2) this.f$0).invoke((Throwable) obj);
                break;
            default:
                ((SemaphoreAndMutexImpl) this.f$0).release();
                break;
        }
        return Unit.INSTANCE;
    }
}
