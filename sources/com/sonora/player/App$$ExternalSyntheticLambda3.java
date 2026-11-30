package com.sonora.player;

import android.os.Environment;
import android.os.SystemClock;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.AudioSessionManager;
import com.sonora.player.drive.DriveFolderRef;
import com.sonora.player.drive.DriveJournalRecord;
import com.sonora.player.library.DuplicateAnswer;
import com.sonora.player.library.DuplicateDoubt;
import com.sonora.player.library.TrackSort;
import com.sonora.player.settings.EQBandType;
import com.sonora.player.settings.EQPreset;
import com.sonora.player.tags.online.OkHttpLookupFetcher;
import com.sonora.player.ui.browse.FileDeletion;
import java.io.File;
import java.util.Timer;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.JobKt;
import kotlinx.serialization.internal.EnumsKt;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient;
import okhttp3.internal.Util;

/* loaded from: classes.dex */
public final /* synthetic */ class App$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ App$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object createFailure;
        boolean isExternalStorageManager;
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                App.getPlayer().pruneQueue();
                return unit;
            case 1:
                return new OkHttpClient();
            case 2:
                return null;
            case 3:
                JobKt.launch$default(App.scope, null, null, new App$start$6$1(2, null), 3);
                return unit;
            case 4:
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = AudioSessionManager.currentRouteName$delegate;
                return AudioSessionManager.getCurrentRoute();
            case OffsetKt.Right /* 5 */:
                return Long.valueOf(SystemClock.elapsedRealtime());
            case OffsetKt.End /* 6 */:
                EQPreset.Companion.getClass();
                return EQPreset.Companion.flatBands();
            case 7:
                return new Timer("sonora.drive.awake", true);
            case 8:
                OkHttpClient.Builder builder = new OkHttpClient.Builder();
                TimeUnit unit2 = TimeUnit.SECONDS;
                Intrinsics.checkNotNullParameter(unit2, "unit");
                builder.connectTimeout = Util.checkDuration(30L, unit2);
                builder.readTimeout = Util.checkDuration(30L, unit2);
                builder.writeTimeout = Util.checkDuration(30L, unit2);
                Dispatcher dispatcher = new Dispatcher();
                dispatcher.setMaxRequestsPerHost(4);
                builder.dispatcher = dispatcher;
                return new OkHttpClient(builder);
            case OffsetKt.Start /* 9 */:
                return EnumsKt.createSimpleEnumSerializer("com.sonora.player.drive.DriveFolderRef.Kind", DriveFolderRef.Kind.values());
            case OffsetKt.Left /* 10 */:
                return EnumsKt.createSimpleEnumSerializer("com.sonora.player.drive.DriveJournalRecord.Kind", DriveJournalRecord.Kind.values());
            case 11:
                return EnumsKt.createSimpleEnumSerializer("com.sonora.player.library.DuplicateAnswer", DuplicateAnswer.values());
            case 12:
                return EnumsKt.createSimpleEnumSerializer("com.sonora.player.library.DuplicateDoubt", DuplicateDoubt.values());
            case 13:
                return Boolean.FALSE;
            case 14:
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                Intrinsics.checkNotNullExpressionValue(externalStorageDirectory, "getExternalStorageDirectory(...)");
                return new File(externalStorageDirectory, "Music/Sonora");
            case OffsetKt.Horizontal /* 15 */:
                try {
                    isExternalStorageManager = Environment.isExternalStorageManager();
                    createFailure = Boolean.valueOf(isExternalStorageManager);
                } catch (Throwable th) {
                    createFailure = ResultKt.createFailure(th);
                }
                Object obj = Boolean.FALSE;
                if (createFailure instanceof Result.Failure) {
                    createFailure = obj;
                }
                return (Boolean) createFailure;
            case 16:
                return EnumsKt.createSimpleEnumSerializer("com.sonora.player.library.TrackSort", TrackSort.values());
            case 17:
                return EnumsKt.createSimpleEnumSerializer("com.sonora.player.settings.EQBandType", EQBandType.values());
            case 18:
                return new OkHttpLookupFetcher();
            case 19:
                return Long.valueOf(System.nanoTime() / 1000000);
            case 20:
                return AnchoredGroupPath.mutableStateOf("", NeverEqualPolicy.INSTANCE$3);
            case 21:
                return AnchoredGroupPath.mutableStateOf("", NeverEqualPolicy.INSTANCE$3);
            case 22:
                return AnchoredGroupPath.mutableStateOf(Boolean.TRUE, NeverEqualPolicy.INSTANCE$3);
            case 23:
                return AnchoredGroupPath.mutableStateOf("", NeverEqualPolicy.INSTANCE$3);
            case 24:
                return unit;
            case 25:
                return AnchoredGroupPath.mutableStateOf(Boolean.FALSE, NeverEqualPolicy.INSTANCE$3);
            case 26:
                FileDeletion.result$delegate.setValue(null);
                return unit;
            case 27:
                return AnchoredGroupPath.mutableIntStateOf(0);
            case 28:
                return AnchoredGroupPath.mutableStateOf(Boolean.FALSE, NeverEqualPolicy.INSTANCE$3);
            default:
                return AnchoredGroupPath.mutableStateOf("", NeverEqualPolicy.INSTANCE$3);
        }
    }
}
