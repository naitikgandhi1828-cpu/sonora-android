package com.sonora.player.drive;

import coil.memory.RealStrongMemoryCache;
import com.google.android.gms.signin.zaa;
import com.sonora.player.drive.GoogleDriveManager;
import com.sonora.player.library.FolderRoot;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.ui.browse.RootViewKt$$ExternalSyntheticLambda4;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.collections.EmptySet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* loaded from: classes.dex */
public final class GoogleDriveManager$removeAllDownloads$2 extends SuspendLambda implements Function1 {
    public int I$0;
    public int label;
    public final /* synthetic */ GoogleDriveManager this$0;

    /* renamed from: com.sonora.player.drive.GoogleDriveManager$removeAllDownloads$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ File $folder;
        public final /* synthetic */ File $staging;
        public /* synthetic */ Object L$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(File file, File file2, Continuation continuation) {
            super(2, continuation);
            this.$folder = file;
            this.$staging = file2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$folder, this.$staging, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object createFailure;
            ResultKt.throwOnFailure(obj);
            try {
                FilesKt.deleteRecursively(this.$folder);
            } catch (Throwable th) {
                ResultKt.createFailure(th);
            }
            try {
                createFailure = Boolean.valueOf(FilesKt.deleteRecursively(this.$staging));
            } catch (Throwable th2) {
                createFailure = ResultKt.createFailure(th2);
            }
            return new Result(createFailure);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDriveManager$removeAllDownloads$2(GoogleDriveManager googleDriveManager, Continuation continuation) {
        super(1, continuation);
        this.this$0 = googleDriveManager;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return new GoogleDriveManager$removeAllDownloads$2(this.this$0, (Continuation) obj).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068 A[LOOP:0: B:24:0x0061->B:26:0x0068, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00cd  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0041 -> B:15:0x0044). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i;
        Iterator it;
        DefaultIoScheduler defaultIoScheduler;
        AnonymousClass1 anonymousClass1;
        FolderRoot appFolderRoot;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        EmptyList emptyList = EmptyList.INSTANCE;
        GoogleDriveManager googleDriveManager = this.this$0;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            googleDriveManager.cancelAll();
            i = 0;
            if (googleDriveManager.getActivity() != GoogleDriveManager.Activity.idle) {
            }
            EmptyMap emptyMap = EmptyMap.INSTANCE;
            DriveIndex driveIndex = googleDriveManager.index;
            driveIndex.files = emptyMap;
            driveIndex.ignoredIDs = EmptySet.INSTANCE;
            List list = driveIndex.syncedFolders;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            it = list.iterator();
            while (it.hasNext()) {
            }
            driveIndex.syncedFolders = arrayList;
            driveIndex.interrupted = emptyList;
            driveIndex.unsettledPaths = emptyList;
            driveIndex.save();
            driveIndex.journalOpen = true;
            driveIndex.settle();
            googleDriveManager.pendingPaths = emptyList;
            googleDriveManager.unsettled = false;
            googleDriveManager.reconcileTried.clear();
            AndroidDrivePlatform androidDrivePlatform = googleDriveManager.platform;
            androidDrivePlatform.settings.driveSyncOnLaunch$delegate.setValue(AppSettings.$$delegatedProperties[83], Boolean.FALSE);
            googleDriveManager.publishIndex();
            androidDrivePlatform.getClass();
            File driveDir = zaa.getDriveDir();
            File file = googleDriveManager.api.stagingFolder;
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            defaultIoScheduler = DefaultIoScheduler.INSTANCE;
            anonymousClass1 = new AnonymousClass1(driveDir, file, null);
            this.label = 2;
            if (JobKt.withContext(defaultIoScheduler, anonymousClass1, this) == coroutineSingletons) {
            }
            RealStrongMemoryCache realStrongMemoryCache = googleDriveManager.library;
            MediaLibrary mediaLibrary = (MediaLibrary) realStrongMemoryCache.weakMemoryCache;
            appFolderRoot = mediaLibrary.appFolderRoot("Google Drive");
            if (appFolderRoot != null) {
            }
            googleDriveManager.storageBytes$delegate.setLongValue(0L);
            googleDriveManager.failures$delegate.setValue(emptyList);
            googleDriveManager.notice$delegate.setValue("Removed the music downloaded from Google Drive.");
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            RealStrongMemoryCache realStrongMemoryCache2 = googleDriveManager.library;
            MediaLibrary mediaLibrary2 = (MediaLibrary) realStrongMemoryCache2.weakMemoryCache;
            appFolderRoot = mediaLibrary2.appFolderRoot("Google Drive");
            if (appFolderRoot != null) {
                mediaLibrary2.removeRoot(appFolderRoot);
                ((RootViewKt$$ExternalSyntheticLambda4) realStrongMemoryCache2.cache).invoke();
            }
            googleDriveManager.storageBytes$delegate.setLongValue(0L);
            googleDriveManager.failures$delegate.setValue(emptyList);
            googleDriveManager.notice$delegate.setValue("Removed the music downloaded from Google Drive.");
            return Unit.INSTANCE;
        }
        i = this.I$0;
        ResultKt.throwOnFailure(obj);
        i++;
        if (googleDriveManager.getActivity() != GoogleDriveManager.Activity.idle || i >= 300) {
            EmptyMap emptyMap2 = EmptyMap.INSTANCE;
            DriveIndex driveIndex2 = googleDriveManager.index;
            driveIndex2.files = emptyMap2;
            driveIndex2.ignoredIDs = EmptySet.INSTANCE;
            List list2 = driveIndex2.syncedFolders;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(DriveSyncedFolder.copy$default((DriveSyncedFolder) it.next(), null));
            }
            driveIndex2.syncedFolders = arrayList2;
            driveIndex2.interrupted = emptyList;
            driveIndex2.unsettledPaths = emptyList;
            driveIndex2.save();
            driveIndex2.journalOpen = true;
            driveIndex2.settle();
            googleDriveManager.pendingPaths = emptyList;
            googleDriveManager.unsettled = false;
            googleDriveManager.reconcileTried.clear();
            AndroidDrivePlatform androidDrivePlatform2 = googleDriveManager.platform;
            androidDrivePlatform2.settings.driveSyncOnLaunch$delegate.setValue(AppSettings.$$delegatedProperties[83], Boolean.FALSE);
            googleDriveManager.publishIndex();
            androidDrivePlatform2.getClass();
            File driveDir2 = zaa.getDriveDir();
            File file2 = googleDriveManager.api.stagingFolder;
            DefaultScheduler defaultScheduler2 = Dispatchers.Default;
            defaultIoScheduler = DefaultIoScheduler.INSTANCE;
            anonymousClass1 = new AnonymousClass1(driveDir2, file2, null);
            this.label = 2;
            if (JobKt.withContext(defaultIoScheduler, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            RealStrongMemoryCache realStrongMemoryCache22 = googleDriveManager.library;
            MediaLibrary mediaLibrary22 = (MediaLibrary) realStrongMemoryCache22.weakMemoryCache;
            appFolderRoot = mediaLibrary22.appFolderRoot("Google Drive");
            if (appFolderRoot != null) {
            }
            googleDriveManager.storageBytes$delegate.setLongValue(0L);
            googleDriveManager.failures$delegate.setValue(emptyList);
            googleDriveManager.notice$delegate.setValue("Removed the music downloaded from Google Drive.");
            return Unit.INSTANCE;
        }
        this.I$0 = i;
        this.label = 1;
        if (JobKt.delay(100L, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        i++;
        if (googleDriveManager.getActivity() != GoogleDriveManager.Activity.idle) {
        }
        EmptyMap emptyMap22 = EmptyMap.INSTANCE;
        DriveIndex driveIndex22 = googleDriveManager.index;
        driveIndex22.files = emptyMap22;
        driveIndex22.ignoredIDs = EmptySet.INSTANCE;
        List list22 = driveIndex22.syncedFolders;
        ArrayList arrayList22 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list22, 10));
        it = list22.iterator();
        while (it.hasNext()) {
        }
        driveIndex22.syncedFolders = arrayList22;
        driveIndex22.interrupted = emptyList;
        driveIndex22.unsettledPaths = emptyList;
        driveIndex22.save();
        driveIndex22.journalOpen = true;
        driveIndex22.settle();
        googleDriveManager.pendingPaths = emptyList;
        googleDriveManager.unsettled = false;
        googleDriveManager.reconcileTried.clear();
        AndroidDrivePlatform androidDrivePlatform22 = googleDriveManager.platform;
        androidDrivePlatform22.settings.driveSyncOnLaunch$delegate.setValue(AppSettings.$$delegatedProperties[83], Boolean.FALSE);
        googleDriveManager.publishIndex();
        androidDrivePlatform22.getClass();
        File driveDir22 = zaa.getDriveDir();
        File file22 = googleDriveManager.api.stagingFolder;
        DefaultScheduler defaultScheduler22 = Dispatchers.Default;
        defaultIoScheduler = DefaultIoScheduler.INSTANCE;
        anonymousClass1 = new AnonymousClass1(driveDir22, file22, null);
        this.label = 2;
        if (JobKt.withContext(defaultIoScheduler, anonymousClass1, this) == coroutineSingletons) {
        }
        RealStrongMemoryCache realStrongMemoryCache222 = googleDriveManager.library;
        MediaLibrary mediaLibrary222 = (MediaLibrary) realStrongMemoryCache222.weakMemoryCache;
        appFolderRoot = mediaLibrary222.appFolderRoot("Google Drive");
        if (appFolderRoot != null) {
        }
        googleDriveManager.storageBytes$delegate.setLongValue(0L);
        googleDriveManager.failures$delegate.setValue(emptyList);
        googleDriveManager.notice$delegate.setValue("Removed the music downloaded from Google Drive.");
        return Unit.INSTANCE;
    }
}
