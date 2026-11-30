package com.sonora.player.drive;

import androidx.compose.material3.internal.AnchoredDraggableState;
import androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$2$2;
import androidx.compose.material3.internal.AnchoredDraggableState$draggableState$1$drag$2;
import androidx.compose.material3.internal.AnchoredDraggableState$targetValue$2;
import androidx.compose.material3.internal.Strings_androidKt;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.signin.zaa;
import com.sonora.player.App$$ExternalSyntheticLambda0;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* loaded from: classes.dex */
public final class GoogleDriveManager$moveToBin$2$1 extends SuspendLambda implements Function1 {
    public Object $fileID;
    public final /* synthetic */ int $r8$classId;
    public int label;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDriveManager$moveToBin$2$1(GoogleDriveManager googleDriveManager, Continuation continuation) {
        super(1, continuation);
        this.$r8$classId = 3;
        this.this$0 = googleDriveManager;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return new GoogleDriveManager$moveToBin$2$1((GoogleDriveManager) this.this$0, (String) this.$fileID, continuation, 0).invokeSuspend(Unit.INSTANCE);
            case 1:
                return new GoogleDriveManager$moveToBin$2$1((AnchoredDraggableState) this.this$0, (AnchoredDraggableState$draggableState$1$drag$2) this.$fileID, continuation, 1).invokeSuspend(Unit.INSTANCE);
            case 2:
                return new GoogleDriveManager$moveToBin$2$1((GoogleDriveManager) this.this$0, (DriveFolderRef) this.$fileID, continuation, 2).invokeSuspend(Unit.INSTANCE);
            default:
                return new GoogleDriveManager$moveToBin$2$1((GoogleDriveManager) this.this$0, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        File file;
        Unit unit = Unit.INSTANCE;
        Object obj2 = this.this$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = 1;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                int i2 = this.label;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return unit;
                }
                ResultKt.throwOnFailure(obj);
                DriveAPI driveAPI = ((GoogleDriveManager) obj2).api;
                this.label = 1;
                driveAPI.getClass();
                Object withToken = driveAPI.withToken(new DriveAPI$moveToBin$2(driveAPI.url("/files/".concat(Collections.encode((String) this.$fileID)), new App$$ExternalSyntheticLambda0(10)), driveAPI, null), this);
                if (withToken != coroutineSingletons) {
                    withToken = unit;
                }
                return withToken == coroutineSingletons ? coroutineSingletons : unit;
            case 1:
                int i3 = this.label;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return unit;
                }
                ResultKt.throwOnFailure(obj);
                AnchoredDraggableState anchoredDraggableState = (AnchoredDraggableState) obj2;
                AnchoredDraggableState$targetValue$2 anchoredDraggableState$targetValue$2 = new AnchoredDraggableState$targetValue$2(anchoredDraggableState, i);
                AnchoredDraggableState$anchoredDrag$2$2 anchoredDraggableState$anchoredDrag$2$2 = new AnchoredDraggableState$anchoredDrag$2$2((AnchoredDraggableState$draggableState$1$drag$2) this.$fileID, anchoredDraggableState, null);
                this.label = 1;
                return Strings_androidKt.access$restartable(anchoredDraggableState$targetValue$2, anchoredDraggableState$anchoredDrag$2$2, this) == coroutineSingletons ? coroutineSingletons : unit;
            case 2:
                int i4 = this.label;
                if (i4 == 0) {
                    ResultKt.throwOnFailure(obj);
                    DriveAPI driveAPI2 = ((GoogleDriveManager) obj2).api;
                    this.label = 1;
                    obj = driveAPI2.list((DriveFolderRef) this.$fileID, this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return obj;
            default:
                int i5 = this.label;
                GoogleDriveManager googleDriveManager = (GoogleDriveManager) obj2;
                if (i5 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!googleDriveManager.platform.canSeeStorage()) {
                        return unit;
                    }
                    googleDriveManager.platform.getClass();
                    File driveDir = zaa.getDriveDir();
                    Map map = googleDriveManager.index.files;
                    this.$fileID = driveDir;
                    this.label = 1;
                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                    Object withContext = JobKt.withContext(DefaultIoScheduler.INSTANCE, new DriveLocalFolder$audit$2(map, driveDir, null), this);
                    if (withContext == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    obj = withContext;
                    file = driveDir;
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    file = (File) this.$fileID;
                    ResultKt.throwOnFailure(obj);
                }
                DriveAudit driveAudit = (DriveAudit) obj;
                googleDriveManager.storageBytes$delegate.setLongValue(driveAudit.bytes);
                List list = driveAudit.missing;
                if (list.isEmpty()) {
                    return unit;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list) {
                    if (!googleDriveManager.getActiveJobs().containsKey((String) obj3)) {
                        arrayList.add(obj3);
                    }
                }
                DriveIndex driveIndex = googleDriveManager.index;
                driveIndex.getClass();
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (((DriveIndexEntry) driveIndex.files.get((String) next)) != null && (!new File(file, r6.relativePath).exists())) {
                        arrayList2.add(next);
                    }
                }
                if (arrayList2.isEmpty()) {
                    return unit;
                }
                Map map2 = driveIndex.files;
                Set set = CollectionsKt.toSet(arrayList2);
                Intrinsics.checkNotNullParameter(map2, "<this>");
                LinkedHashMap mutableMap = MapsKt__MapsKt.toMutableMap(map2);
                Set keySet = mutableMap.keySet();
                Intrinsics.checkNotNullParameter(keySet, "<this>");
                keySet.removeAll(CollectionsKt__MutableCollectionsKt.convertToListIfNotCollection(set));
                driveIndex.files = MapsKt__MapsKt.optimizeReadOnlyMap(mutableMap);
                driveIndex.journalForgotten(arrayList2);
                driveIndex.save();
                googleDriveManager.publishIndex();
                return unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ GoogleDriveManager$moveToBin$2$1(Object obj, Object obj2, Continuation continuation, int i) {
        super(1, continuation);
        this.$r8$classId = i;
        this.this$0 = obj;
        this.$fileID = obj2;
    }
}
