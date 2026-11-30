package com.sonora.player.drive;

import android.app.Application;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import coil.disk.DiskLruCache$$ExternalSyntheticLambda0;
import coil.memory.RealStrongMemoryCache;
import coil.network.HttpException;
import coil.size.Dimension;
import coil.util.Bitmaps;
import coil.util.Lifecycles;
import com.google.android.gms.signin.zaa;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.drive.DriveError;
import com.sonora.player.drive.DriveFolderRef;
import com.sonora.player.drive.DriveJournalRecord;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.MediaLibrary$indexFiles$2;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.ui.common.Haptics;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.collections.EmptySet;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.SupervisorJobImpl;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.coroutines.sync.MutexKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final class GoogleDriveManager {
    public final ParcelableSnapshotMutableState activeBytes$delegate;
    public final ParcelableSnapshotMutableState activeJobs$delegate;
    public final ParcelableSnapshotMutableState activity$delegate;
    public final DriveAPI api;
    public final ParcelableSnapshotMutableLongState bytesFinished$delegate;
    public final ParcelableSnapshotMutableLongState bytesPlanned$delegate;
    public boolean cancelRequested;
    public boolean didCheckAccount;
    public final ParcelableSnapshotMutableState downloaded$delegate;
    public final ParcelableSnapshotMutableState failures$delegate;
    public StandaloneCoroutine finishJob;
    public final ParcelableSnapshotMutableIntState finishedCount$delegate;
    public final ParcelableSnapshotMutableIntState foundSoFar$delegate;
    public final DriveIndex index;
    public boolean isFinishing;
    public int lanes;
    public CoroutineScope lanesScope;
    public final RealStrongMemoryCache library;
    public final HashMap listingCache;
    public final LinkedHashMap lookTasks;
    public int networkFailuresInARow;
    public final ParcelableSnapshotMutableState notice$delegate;
    public Object pendingPaths;
    public final MutexImpl planLock;
    public final AndroidDrivePlatform platform;
    public final ArrayDeque queue;
    public final ParcelableSnapshotMutableState queuedIDs$delegate;
    public boolean quietSession;
    public final MutexImpl reconcileLock;
    public final HashSet reconcileTried;
    public final MutexImpl recoverLock;
    public boolean recovered;
    public JobImpl runner;
    public final ContextScope scope;
    public int sessionAdded;
    public int sessionAlready;
    public final GoogleDriveAuth signIn;
    public final StandaloneCoroutine startUp;
    public final ParcelableSnapshotMutableLongState storageBytes$delegate;
    public final ParcelableSnapshotMutableState syncedFolders$delegate;
    public final ParcelableSnapshotMutableIntState totalCount$delegate;
    public boolean unsettled;

    /* renamed from: com.sonora.player.drive.GoogleDriveManager$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public /* synthetic */ Object L$0;
        public int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = GoogleDriveManager.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    GoogleDriveManager googleDriveManager = GoogleDriveManager.this;
                    this.label = 1;
                    if (googleDriveManager.ensureRecovered(this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Throwable th) {
                ResultKt.createFailure(th);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public final class Activity {
        public static final /* synthetic */ Activity[] $VALUES;
        public static final Activity downloading;
        public static final Activity finishing;
        public static final Activity idle;
        public static final Activity looking;

        static {
            Activity activity = new Activity("idle", 0);
            idle = activity;
            Activity activity2 = new Activity("looking", 1);
            looking = activity2;
            Activity activity3 = new Activity("downloading", 2);
            downloading = activity3;
            Activity activity4 = new Activity("finishing", 3);
            finishing = activity4;
            $VALUES = new Activity[]{activity, activity2, activity3, activity4};
        }

        public static Activity valueOf(String str) {
            return (Activity) Enum.valueOf(Activity.class, str);
        }

        public static Activity[] values() {
            return (Activity[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public final class AuthState {
        public static final /* synthetic */ AuthState[] $VALUES;
        public static final AuthState connected;
        public static final AuthState connecting;
        public static final AuthState expired;
        public static final AuthState notSetUp;
        public static final AuthState signedOut;

        static {
            AuthState authState = new AuthState("notSetUp", 0);
            notSetUp = authState;
            AuthState authState2 = new AuthState("signedOut", 1);
            signedOut = authState2;
            AuthState authState3 = new AuthState("connecting", 2);
            connecting = authState3;
            AuthState authState4 = new AuthState("connected", 3);
            connected = authState4;
            AuthState authState5 = new AuthState("expired", 4);
            expired = authState5;
            $VALUES = new AuthState[]{authState, authState2, authState3, authState4, authState5};
        }

        public static AuthState valueOf(String str) {
            return (AuthState) Enum.valueOf(AuthState.class, str);
        }

        public static AuthState[] values() {
            return (AuthState[]) $VALUES.clone();
        }
    }

    public abstract class Outcome {

        public final class Failure extends Outcome {
            public final Exception error;

            public Failure(Exception exc) {
                this.error = exc;
            }
        }

        public final class Success extends Outcome {
            public final long size;

            public Success(long j) {
                this.size = j;
            }
        }
    }

    public GoogleDriveManager(Application application, AppSettings appSettings, MediaLibrary mediaLibrary, PlayerController playerController) {
        GoogleDriveAuth googleDriveAuth = new GoogleDriveAuth(application, appSettings);
        DriveAPI driveAPI = new DriveAPI(googleDriveAuth, new File(zaa.getDriveDir(), ".staging"), new DiskLruCache$$ExternalSyntheticLambda0(6, application));
        File filesDir = application.getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
        DriveIndex driveIndex = new DriveIndex(new RealStrongMemoryCache(filesDir));
        RealStrongMemoryCache realStrongMemoryCache = new RealStrongMemoryCache(mediaLibrary, playerController);
        AndroidDrivePlatform androidDrivePlatform = new AndroidDrivePlatform(application, appSettings);
        this.signIn = googleDriveAuth;
        this.api = driveAPI;
        this.index = driveIndex;
        this.library = realStrongMemoryCache;
        this.platform = androidDrivePlatform;
        Map map = driveIndex.files;
        NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$1;
        this.downloaded$delegate = AnchoredGroupPath.mutableStateOf(map, neverEqualPolicy);
        this.syncedFolders$delegate = AnchoredGroupPath.mutableStateOf(driveIndex.syncedFolders, neverEqualPolicy);
        this.storageBytes$delegate = AnchoredGroupPath.mutableLongStateOf(0L);
        Activity activity = Activity.idle;
        NeverEqualPolicy neverEqualPolicy2 = NeverEqualPolicy.INSTANCE$3;
        this.activity$delegate = AnchoredGroupPath.mutableStateOf(activity, neverEqualPolicy2);
        this.foundSoFar$delegate = AnchoredGroupPath.mutableIntStateOf(0);
        this.totalCount$delegate = AnchoredGroupPath.mutableIntStateOf(0);
        this.finishedCount$delegate = AnchoredGroupPath.mutableIntStateOf(0);
        EmptyMap emptyMap = EmptyMap.INSTANCE;
        this.activeBytes$delegate = AnchoredGroupPath.mutableStateOf(emptyMap, neverEqualPolicy2);
        this.queuedIDs$delegate = AnchoredGroupPath.mutableStateOf(EmptySet.INSTANCE, neverEqualPolicy2);
        EmptyList emptyList = EmptyList.INSTANCE;
        this.failures$delegate = AnchoredGroupPath.mutableStateOf(emptyList, neverEqualPolicy2);
        this.notice$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy2);
        SupervisorJobImpl SupervisorJob$default = JobKt.SupervisorJob$default();
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        ContextScope CoroutineScope = JobKt.CoroutineScope(Lifecycles.plus(SupervisorJob$default, MainDispatcherLoader.dispatcher.immediate));
        this.scope = CoroutineScope;
        this.listingCache = new HashMap();
        this.queue = new ArrayDeque();
        this.activeJobs$delegate = AnchoredGroupPath.mutableStateOf(emptyMap, neverEqualPolicy2);
        this.lookTasks = new LinkedHashMap();
        this.bytesPlanned$delegate = AnchoredGroupPath.mutableLongStateOf(0L);
        this.bytesFinished$delegate = AnchoredGroupPath.mutableLongStateOf(0L);
        this.pendingPaths = emptyList;
        this.planLock = MutexKt.Mutex$default();
        this.recoverLock = MutexKt.Mutex$default();
        this.reconcileLock = MutexKt.Mutex$default();
        this.reconcileTried = new HashSet();
        this.startUp = JobKt.launch$default(CoroutineScope, null, null, new AnonymousClass1(null), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0135 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00c3 -> B:13:0x00c9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x013f -> B:23:0x007b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable access$collect(GoogleDriveManager googleDriveManager, DriveFolderRef driveFolderRef, ContinuationImpl continuationImpl) {
        GoogleDriveManager$collect$1 googleDriveManager$collect$1;
        int i;
        ArrayDeque arrayDeque;
        DriveFolderRef driveFolderRef2;
        HashSet hashSet;
        ArrayList arrayList;
        Exception e;
        ArrayList arrayList2;
        ArrayDeque arrayDeque2;
        GoogleDriveManager$collect$1 googleDriveManager$collect$12;
        DriveFolderRef driveFolderRef3;
        DriveFolderRef driveFolderRef4;
        ArrayList arrayList3;
        googleDriveManager.getClass();
        if (continuationImpl instanceof GoogleDriveManager$collect$1) {
            googleDriveManager$collect$1 = (GoogleDriveManager$collect$1) continuationImpl;
            int i2 = googleDriveManager$collect$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                googleDriveManager$collect$1.label = i2 - Integer.MIN_VALUE;
                Object obj = googleDriveManager$collect$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = googleDriveManager$collect$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ArrayList arrayList4 = new ArrayList();
                    List listOf = Dimension.listOf(driveFolderRef);
                    arrayDeque = new ArrayDeque();
                    Object[] array = listOf.toArray(new Object[0]);
                    arrayDeque.elementData = array;
                    arrayDeque.size = array.length;
                    if (array.length == 0) {
                        arrayDeque.elementData = ArrayDeque.emptyElementData;
                    }
                    driveFolderRef2 = driveFolderRef;
                    hashSet = new HashSet();
                    arrayList = arrayList4;
                    while (!arrayDeque.isEmpty()) {
                    }
                    return arrayList;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                DriveFolderRef driveFolderRef5 = googleDriveManager$collect$1.L$5;
                hashSet = googleDriveManager$collect$1.L$4;
                ArrayDeque arrayDeque3 = googleDriveManager$collect$1.L$3;
                ArrayList arrayList5 = googleDriveManager$collect$1.L$2;
                DriveFolderRef driveFolderRef6 = googleDriveManager$collect$1.L$1;
                GoogleDriveManager googleDriveManager2 = googleDriveManager$collect$1.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    driveFolderRef4 = driveFolderRef5;
                    googleDriveManager = googleDriveManager2;
                    arrayList3 = arrayList5;
                    arrayDeque2 = arrayDeque3;
                    googleDriveManager$collect$12 = googleDriveManager$collect$1;
                    driveFolderRef3 = driveFolderRef6;
                } catch (Exception e2) {
                    e = e2;
                    googleDriveManager$collect$12 = googleDriveManager$collect$1;
                    driveFolderRef3 = driveFolderRef6;
                    arrayList2 = arrayList5;
                    arrayDeque2 = arrayDeque3;
                    boolean equals = e.equals(DriveError.SignInExpired.INSTANCE);
                    if (!Intrinsics.areEqual(driveFolderRef5.id, driveFolderRef3.id) && !equals) {
                        int i3 = DriveError.$r8$clinit;
                        if (!Bitmaps.isCancellation(e)) {
                            googleDriveManager2.noteFailure(driveFolderRef5.name, ErrorCode$EnumUnboxingLocalUtility.m("Couldn't open this folder. ", Bitmaps.message(e)));
                            driveFolderRef2 = driveFolderRef3;
                            googleDriveManager$collect$1 = googleDriveManager$collect$12;
                            arrayDeque = arrayDeque2;
                            arrayList = arrayList2;
                            googleDriveManager = googleDriveManager2;
                            while (!arrayDeque.isEmpty()) {
                            }
                            return arrayList;
                        }
                    }
                    throw e;
                }
                try {
                } catch (Exception e3) {
                    e = e3;
                    ArrayList arrayList6 = arrayList3;
                    googleDriveManager2 = googleDriveManager;
                    driveFolderRef5 = driveFolderRef4;
                    arrayList2 = arrayList6;
                    boolean equals2 = e.equals(DriveError.SignInExpired.INSTANCE);
                    if (!Intrinsics.areEqual(driveFolderRef5.id, driveFolderRef3.id)) {
                        int i32 = DriveError.$r8$clinit;
                        if (!Bitmaps.isCancellation(e)) {
                        }
                    }
                    throw e;
                }
                for (DriveItem driveItem : (List) obj) {
                    if (driveItem.isFolder) {
                        driveFolderRef4.getClass();
                        DriveFolderRef.Kind kind = DriveFolderRef.Kind.folder;
                        List list = driveFolderRef4.pathComponents;
                        String str = driveItem.name;
                        arrayDeque2.addLast(new DriveFolderRef(kind, driveItem.id, str, CollectionsKt.plus(str, list)));
                    } else {
                        arrayList3.add(new DriveCandidate(driveItem, driveFolderRef4.pathComponents));
                        googleDriveManager.foundSoFar$delegate.setIntValue(googleDriveManager.foundSoFar$delegate.getIntValue() + 1);
                    }
                }
                driveFolderRef2 = driveFolderRef3;
                googleDriveManager$collect$1 = googleDriveManager$collect$12;
                arrayDeque = arrayDeque2;
                arrayList = arrayList3;
                while (!arrayDeque.isEmpty()) {
                    driveFolderRef4 = (DriveFolderRef) arrayDeque.removeFirst();
                    CoroutineContext coroutineContext = googleDriveManager$collect$1._context;
                    Intrinsics.checkNotNull(coroutineContext);
                    JobKt.ensureActive(coroutineContext);
                    googleDriveManager.platform.keepAwake();
                    if (hashSet.add(driveFolderRef4.id) && driveFolderRef4.pathComponents.size() <= 40) {
                        try {
                        } catch (Exception e4) {
                            googleDriveManager2 = googleDriveManager;
                            driveFolderRef5 = driveFolderRef4;
                            arrayList2 = arrayList;
                            arrayDeque2 = arrayDeque;
                            googleDriveManager$collect$12 = googleDriveManager$collect$1;
                            driveFolderRef3 = driveFolderRef2;
                            e = e4;
                            boolean equals22 = e.equals(DriveError.SignInExpired.INSTANCE);
                            if (!Intrinsics.areEqual(driveFolderRef5.id, driveFolderRef3.id)) {
                            }
                            throw e;
                        }
                        googleDriveManager$collect$1.L$0 = googleDriveManager;
                        googleDriveManager$collect$1.L$1 = driveFolderRef2;
                        googleDriveManager$collect$1.L$2 = arrayList;
                        googleDriveManager$collect$1.L$3 = arrayDeque;
                        googleDriveManager$collect$1.L$4 = hashSet;
                        googleDriveManager$collect$1.L$5 = driveFolderRef4;
                        googleDriveManager$collect$1.label = 1;
                        Object onMain = googleDriveManager.onMain(new GoogleDriveManager$listing$2(true, googleDriveManager, driveFolderRef4, null), googleDriveManager$collect$1);
                        if (onMain == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        GoogleDriveManager$collect$1 googleDriveManager$collect$13 = googleDriveManager$collect$1;
                        driveFolderRef3 = driveFolderRef2;
                        obj = onMain;
                        arrayList3 = arrayList;
                        arrayDeque2 = arrayDeque;
                        googleDriveManager$collect$12 = googleDriveManager$collect$13;
                        while (r15.hasNext()) {
                        }
                        driveFolderRef2 = driveFolderRef3;
                        googleDriveManager$collect$1 = googleDriveManager$collect$12;
                        arrayDeque = arrayDeque2;
                        arrayList = arrayList3;
                        while (!arrayDeque.isEmpty()) {
                        }
                    }
                }
                return arrayList;
            }
        }
        googleDriveManager$collect$1 = new GoogleDriveManager$collect$1(googleDriveManager, continuationImpl);
        Object obj2 = googleDriveManager$collect$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = googleDriveManager$collect$1.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0200 A[Catch: all -> 0x0046, TryCatch #2 {all -> 0x0046, blocks: (B:13:0x003c, B:15:0x01e3, B:17:0x01f3, B:19:0x01f8, B:21:0x0200, B:22:0x0211, B:23:0x021c, B:25:0x0222, B:28:0x0235, B:31:0x0241, B:37:0x0245, B:43:0x0252, B:44:0x0259, B:46:0x025f, B:48:0x0269, B:50:0x026f, B:54:0x0271, B:56:0x027c, B:58:0x0282, B:74:0x0297, B:77:0x029c, B:63:0x02a2, B:65:0x02ae, B:66:0x02c1, B:67:0x02dc, B:69:0x02e2, B:71:0x02ee, B:80:0x0293, B:73:0x0289), top: B:12:0x003c, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0222 A[Catch: all -> 0x0046, TryCatch #2 {all -> 0x0046, blocks: (B:13:0x003c, B:15:0x01e3, B:17:0x01f3, B:19:0x01f8, B:21:0x0200, B:22:0x0211, B:23:0x021c, B:25:0x0222, B:28:0x0235, B:31:0x0241, B:37:0x0245, B:43:0x0252, B:44:0x0259, B:46:0x025f, B:48:0x0269, B:50:0x026f, B:54:0x0271, B:56:0x027c, B:58:0x0282, B:74:0x0297, B:77:0x029c, B:63:0x02a2, B:65:0x02ae, B:66:0x02c1, B:67:0x02dc, B:69:0x02e2, B:71:0x02ee, B:80:0x0293, B:73:0x0289), top: B:12:0x003c, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0252 A[Catch: all -> 0x0046, TRY_ENTER, TryCatch #2 {all -> 0x0046, blocks: (B:13:0x003c, B:15:0x01e3, B:17:0x01f3, B:19:0x01f8, B:21:0x0200, B:22:0x0211, B:23:0x021c, B:25:0x0222, B:28:0x0235, B:31:0x0241, B:37:0x0245, B:43:0x0252, B:44:0x0259, B:46:0x025f, B:48:0x0269, B:50:0x026f, B:54:0x0271, B:56:0x027c, B:58:0x0282, B:74:0x0297, B:77:0x029c, B:63:0x02a2, B:65:0x02ae, B:66:0x02c1, B:67:0x02dc, B:69:0x02e2, B:71:0x02ee, B:80:0x0293, B:73:0x0289), top: B:12:0x003c, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00a4  */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object, java.util.Collection] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$enqueue(GoogleDriveManager googleDriveManager, List list, boolean z, boolean z2, ContinuationImpl continuationImpl) {
        GoogleDriveManager$enqueue$1 googleDriveManager$enqueue$1;
        int i;
        List list2;
        boolean z3;
        GoogleDriveManager googleDriveManager2;
        boolean z4;
        Ref$ObjectRef ref$ObjectRef;
        boolean z5;
        Ref$ObjectRef ref$ObjectRef2;
        Mutex mutex;
        GoogleDriveManager googleDriveManager3;
        LinkedHashSet linkedHashSet;
        Set set;
        Mutex mutex2;
        LinkedHashMap linkedHashMap;
        ArrayList arrayList;
        Iterator it;
        Object createFailure;
        Long l;
        googleDriveManager.getClass();
        if (continuationImpl instanceof GoogleDriveManager$enqueue$1) {
            googleDriveManager$enqueue$1 = (GoogleDriveManager$enqueue$1) continuationImpl;
            int i2 = googleDriveManager$enqueue$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                googleDriveManager$enqueue$1.label = i2 - Integer.MIN_VALUE;
                Object obj = googleDriveManager$enqueue$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = googleDriveManager$enqueue$1.label;
                Unit unit = Unit.INSTANCE;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    googleDriveManager$enqueue$1.L$0 = googleDriveManager;
                    list2 = list;
                    googleDriveManager$enqueue$1.L$1 = list2;
                    z3 = z;
                    googleDriveManager$enqueue$1.Z$0 = z3;
                    googleDriveManager$enqueue$1.Z$1 = z2;
                    googleDriveManager$enqueue$1.label = 1;
                    if (googleDriveManager.ensureRecovered(googleDriveManager$enqueue$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    googleDriveManager2 = googleDriveManager;
                    z4 = z2;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            boolean z6 = googleDriveManager$enqueue$1.Z$0;
                            mutex = googleDriveManager$enqueue$1.L$2;
                            ref$ObjectRef2 = (Ref$ObjectRef) googleDriveManager$enqueue$1.L$1;
                            GoogleDriveManager googleDriveManager4 = googleDriveManager$enqueue$1.L$0;
                            ResultKt.throwOnFailure(obj);
                            z5 = z6;
                            googleDriveManager3 = googleDriveManager4;
                            try {
                                ArrayList plus = CollectionsKt.plus((Collection) CollectionsKt.toList(googleDriveManager3.queue), (Iterable) googleDriveManager3.getActiveJobs().values());
                                LinkedHashSet plus2 = SetsKt.plus(googleDriveManager3.getQueuedIDs(), googleDriveManager3.getActiveJobs().keySet());
                                List list3 = (List) ref$ObjectRef2.element;
                                Map map = googleDriveManager3.index.files;
                                googleDriveManager3.platform.getClass();
                                File driveDir = zaa.getDriveDir();
                                googleDriveManager$enqueue$1.L$0 = googleDriveManager3;
                                googleDriveManager$enqueue$1.L$1 = mutex;
                                googleDriveManager$enqueue$1.L$2 = null;
                                googleDriveManager$enqueue$1.label = 3;
                                DefaultScheduler defaultScheduler = Dispatchers.Default;
                                obj = JobKt.withContext(DefaultIoScheduler.INSTANCE, new DrivePlanner$plan$2(list3, map, plus2, z5, driveDir, plus, null), googleDriveManager$enqueue$1);
                                if (obj != coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                mutex2 = mutex;
                                Object obj2 = obj;
                                GoogleDriveManager googleDriveManager5 = googleDriveManager3;
                                DrivePlan drivePlan = (DrivePlan) obj2;
                                CoroutineContext coroutineContext = googleDriveManager$enqueue$1._context;
                                Intrinsics.checkNotNull(coroutineContext);
                                JobKt.ensureActive(coroutineContext);
                                int i3 = googleDriveManager5.sessionAlready;
                                ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState = googleDriveManager5.bytesPlanned$delegate;
                                ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = googleDriveManager5.totalCount$delegate;
                                int i4 = drivePlan.alreadyHave;
                                linkedHashMap = drivePlan.adopted;
                                googleDriveManager5.sessionAlready = i3 + i4;
                                if (!linkedHashMap.isEmpty()) {
                                }
                                ArrayList arrayList2 = drivePlan.jobs;
                                arrayList = new ArrayList();
                                it = arrayList2.iterator();
                                while (it.hasNext()) {
                                }
                                if (!arrayList.isEmpty()) {
                                }
                                ((MutexImpl) mutex2).unlock(null);
                                return unit;
                            } catch (Throwable th) {
                                th = th;
                                mutex2 = mutex;
                                ((MutexImpl) mutex2).unlock(null);
                                throw th;
                            }
                        }
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        mutex2 = (Mutex) googleDriveManager$enqueue$1.L$1;
                        googleDriveManager3 = googleDriveManager$enqueue$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            Object obj22 = obj;
                            GoogleDriveManager googleDriveManager52 = googleDriveManager3;
                            DrivePlan drivePlan2 = (DrivePlan) obj22;
                            CoroutineContext coroutineContext2 = googleDriveManager$enqueue$1._context;
                            Intrinsics.checkNotNull(coroutineContext2);
                            JobKt.ensureActive(coroutineContext2);
                            int i32 = googleDriveManager52.sessionAlready;
                            ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState2 = googleDriveManager52.bytesPlanned$delegate;
                            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState2 = googleDriveManager52.totalCount$delegate;
                            int i42 = drivePlan2.alreadyHave;
                            linkedHashMap = drivePlan2.adopted;
                            googleDriveManager52.sessionAlready = i32 + i42;
                            if (!linkedHashMap.isEmpty()) {
                                googleDriveManager52.pendingPaths = CollectionsKt.plus((Collection) googleDriveManager52.pendingPaths, (Iterable) googleDriveManager52.index.adopt(linkedHashMap));
                                googleDriveManager52.publishIndex();
                            }
                            ArrayList arrayList22 = drivePlan2.jobs;
                            arrayList = new ArrayList();
                            it = arrayList22.iterator();
                            while (it.hasNext()) {
                                Object next = it.next();
                                DriveJob driveJob = (DriveJob) next;
                                if (!googleDriveManager52.getQueuedIDs().contains(driveJob.id) && !googleDriveManager52.getActiveJobs().containsKey(driveJob.id)) {
                                    arrayList.add(next);
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                Iterator it2 = arrayList.iterator();
                                long j = 0;
                                while (it2.hasNext()) {
                                    Long l2 = ((DriveJob) it2.next()).expectedSize;
                                    j += l2 != null ? l2.longValue() : 0L;
                                }
                                googleDriveManager52.platform.getClass();
                                File driveDir2 = zaa.getDriveDir();
                                while (driveDir2 != null && !driveDir2.exists()) {
                                    driveDir2 = driveDir2.getParentFile();
                                }
                                if (driveDir2 != null) {
                                    try {
                                        createFailure = Long.valueOf(driveDir2.getUsableSpace());
                                    } catch (Throwable th2) {
                                        createFailure = ResultKt.createFailure(th2);
                                    }
                                    if (createFailure instanceof Result.Failure) {
                                        createFailure = null;
                                    }
                                    l = (Long) createFailure;
                                } else {
                                    l = null;
                                }
                                if (l == null || 314572800 + j <= l.longValue()) {
                                    googleDriveManager52.cancelRequested = false;
                                    googleDriveManager52.networkFailuresInARow = 0;
                                    googleDriveManager52.queue.addAll(arrayList);
                                    Set queuedIDs = googleDriveManager52.getQueuedIDs();
                                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                                    Iterator it3 = arrayList.iterator();
                                    while (it3.hasNext()) {
                                        arrayList3.add(((DriveJob) it3.next()).id);
                                    }
                                    googleDriveManager52.queuedIDs$delegate.setValue(SetsKt.plus(queuedIDs, arrayList3));
                                    parcelableSnapshotMutableIntState2.setIntValue(parcelableSnapshotMutableIntState2.getIntValue() + arrayList.size());
                                    parcelableSnapshotMutableLongState2.setLongValue(parcelableSnapshotMutableLongState2.getLongValue() + j);
                                    googleDriveManager52.startRunnerIfNeeded();
                                } else {
                                    googleDriveManager52.noteFailure("Not enough space", new DriveError.NotEnoughSpace(j, l.longValue()).getErrorDescription());
                                }
                            }
                            ((MutexImpl) mutex2).unlock(null);
                            return unit;
                        } catch (Throwable th3) {
                            th = th3;
                            ((MutexImpl) mutex2).unlock(null);
                            throw th;
                        }
                    }
                    z4 = googleDriveManager$enqueue$1.Z$1;
                    z3 = googleDriveManager$enqueue$1.Z$0;
                    List list4 = (List) googleDriveManager$enqueue$1.L$1;
                    googleDriveManager2 = googleDriveManager$enqueue$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    list2 = list4;
                }
                ref$ObjectRef = new Ref$ObjectRef();
                ref$ObjectRef.element = list2;
                if (!googleDriveManager2.index.ignoredIDs.isEmpty()) {
                    DriveIndex driveIndex = googleDriveManager2.index;
                    if (z4) {
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj3 : list2) {
                            String fileID = ((DriveCandidate) obj3).item.id;
                            driveIndex.getClass();
                            Intrinsics.checkNotNullParameter(fileID, "fileID");
                            if (!driveIndex.ignoredIDs.contains(fileID)) {
                                arrayList4.add(obj3);
                            }
                        }
                        ref$ObjectRef.element = arrayList4;
                    } else {
                        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                        Iterator it4 = list2.iterator();
                        while (it4.hasNext()) {
                            arrayList5.add(((DriveCandidate) it4.next()).item.id);
                        }
                        driveIndex.getClass();
                        if (!driveIndex.ignoredIDs.isEmpty()) {
                            Set set2 = driveIndex.ignoredIDs;
                            Set set3 = CollectionsKt.toSet(arrayList5);
                            Intrinsics.checkNotNullParameter(set2, "<this>");
                            Collection<?> convertToListIfNotCollection = CollectionsKt__MutableCollectionsKt.convertToListIfNotCollection(set3);
                            if (convertToListIfNotCollection.isEmpty()) {
                                set = CollectionsKt.toSet(set2);
                            } else {
                                if (convertToListIfNotCollection instanceof Set) {
                                    linkedHashSet = new LinkedHashSet();
                                    for (Object obj4 : set2) {
                                        if (!convertToListIfNotCollection.contains(obj4)) {
                                            linkedHashSet.add(obj4);
                                        }
                                    }
                                } else {
                                    linkedHashSet = new LinkedHashSet(set2);
                                    linkedHashSet.removeAll(convertToListIfNotCollection);
                                }
                                set = linkedHashSet;
                            }
                            if (set.size() != driveIndex.ignoredIDs.size()) {
                                driveIndex.ignoredIDs = set;
                                driveIndex.save();
                            }
                        }
                    }
                }
                if (!((List) ref$ObjectRef.element).isEmpty()) {
                    googleDriveManager$enqueue$1.L$0 = googleDriveManager2;
                    googleDriveManager$enqueue$1.L$1 = ref$ObjectRef;
                    MutexImpl mutexImpl = googleDriveManager2.planLock;
                    googleDriveManager$enqueue$1.L$2 = mutexImpl;
                    googleDriveManager$enqueue$1.Z$0 = z3;
                    googleDriveManager$enqueue$1.label = 2;
                    if (mutexImpl.lock(null, googleDriveManager$enqueue$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    z5 = z3;
                    ref$ObjectRef2 = ref$ObjectRef;
                    mutex = mutexImpl;
                    googleDriveManager3 = googleDriveManager2;
                    ArrayList plus3 = CollectionsKt.plus((Collection) CollectionsKt.toList(googleDriveManager3.queue), (Iterable) googleDriveManager3.getActiveJobs().values());
                    LinkedHashSet plus22 = SetsKt.plus(googleDriveManager3.getQueuedIDs(), googleDriveManager3.getActiveJobs().keySet());
                    List list32 = (List) ref$ObjectRef2.element;
                    Map map2 = googleDriveManager3.index.files;
                    googleDriveManager3.platform.getClass();
                    File driveDir3 = zaa.getDriveDir();
                    googleDriveManager$enqueue$1.L$0 = googleDriveManager3;
                    googleDriveManager$enqueue$1.L$1 = mutex;
                    googleDriveManager$enqueue$1.L$2 = null;
                    googleDriveManager$enqueue$1.label = 3;
                    DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                    obj = JobKt.withContext(DefaultIoScheduler.INSTANCE, new DrivePlanner$plan$2(list32, map2, plus22, z5, driveDir3, plus3, null), googleDriveManager$enqueue$1);
                    if (obj != coroutineSingletons) {
                    }
                }
                return unit;
            }
        }
        googleDriveManager$enqueue$1 = new GoogleDriveManager$enqueue$1(googleDriveManager, continuationImpl);
        Object obj5 = googleDriveManager$enqueue$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = googleDriveManager$enqueue$1.label;
        Unit unit2 = Unit.INSTANCE;
        if (i != 0) {
        }
        ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = list2;
        if (!googleDriveManager2.index.ignoredIDs.isEmpty()) {
        }
        if (!((List) ref$ObjectRef.element).isEmpty()) {
        }
        return unit2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:(2:3|(7:5|6|7|(1:(1:(1:(6:12|13|14|15|(1:64)(2:19|(1:21)(7:24|(1:28)|29|(7:39|(2:(1:42)(1:44)|43)|45|(1:47)(2:56|(3:59|(1:61)(1:63)|62))|(2:(1:50)(1:52)|51)|53|(1:55))|35|(1:37)|38))|22)(2:65|66))(3:67|68|69))(2:71|72))(3:76|77|(2:79|22))|73|(2:75|22)|69))|7|(0)(0)|73|(0)|69) */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0072, code lost:
    
        if (r13.bringMissingIntoLibrary(r0) == r1) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0079, code lost:
    
        r13.unsettled = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* JADX WARN: Type inference failed for: r14v6, types: [java.lang.Object, java.util.Collection] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$finishSession(GoogleDriveManager googleDriveManager, ContinuationImpl continuationImpl) {
        GoogleDriveManager$finishSession$1 googleDriveManager$finishSession$1;
        Object obj;
        int i;
        googleDriveManager.getClass();
        try {
            if (continuationImpl instanceof GoogleDriveManager$finishSession$1) {
                googleDriveManager$finishSession$1 = (GoogleDriveManager$finishSession$1) continuationImpl;
                int i2 = googleDriveManager$finishSession$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    googleDriveManager$finishSession$1.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = googleDriveManager$finishSession$1.result;
                    obj = CoroutineSingletons.COROUTINE_SUSPENDED;
                    i = googleDriveManager$finishSession$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj2);
                        googleDriveManager.index.save();
                        googleDriveManager$finishSession$1.L$0 = googleDriveManager;
                        googleDriveManager$finishSession$1.label = 1;
                        if (googleDriveManager.addPendingToLibrary(googleDriveManager$finishSession$1) == obj) {
                            return obj;
                        }
                    } else if (i == 1) {
                        googleDriveManager = googleDriveManager$finishSession$1.L$0;
                        ResultKt.throwOnFailure(obj2);
                    } else {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            googleDriveManager = googleDriveManager$finishSession$1.L$0;
                            ResultKt.throwOnFailure(obj2);
                            JobImpl jobImpl = googleDriveManager.runner;
                            obj = Unit.INSTANCE;
                            if (jobImpl != null || !googleDriveManager.lookTasks.isEmpty()) {
                                googleDriveManager.updateActivity();
                            } else if (googleDriveManager.pendingPaths.isEmpty()) {
                                if (googleDriveManager.recovered && !googleDriveManager.unsettled) {
                                    googleDriveManager.index.settle();
                                }
                                String str = null;
                                if (!googleDriveManager.quietSession || googleDriveManager.sessionAdded != 0 || !googleDriveManager.getFailures().isEmpty()) {
                                    int size = googleDriveManager.getFailures().size();
                                    ArrayList arrayList = new ArrayList();
                                    int i3 = googleDriveManager.sessionAdded;
                                    if (i3 > 0) {
                                        arrayList.add("Added " + (i3 == 1 ? "1 song" : ErrorCode$EnumUnboxingLocalUtility.m(" songs", i3)) + " to your library.");
                                    }
                                    if (googleDriveManager.cancelRequested) {
                                        arrayList.add(0, "Stopped.");
                                    } else if (googleDriveManager.sessionAdded == 0 && size == 0) {
                                        arrayList.add(googleDriveManager.sessionAlready > 0 ? "Everything is already on your phone." : "No songs found there.");
                                    }
                                    if (size > 0) {
                                        arrayList.add((size == 1 ? "1 problem." : ErrorCode$EnumUnboxingLocalUtility.m(" problems.", size)) + " Details are on the Google Drive screen.");
                                    }
                                    if (!arrayList.isEmpty()) {
                                        str = CollectionsKt.joinToString$default(arrayList, " ", null, null, null, 62);
                                    }
                                }
                                googleDriveManager.notice$delegate.setValue(str);
                                if (googleDriveManager.sessionAdded > 0) {
                                    googleDriveManager.platform.getClass();
                                    Haptics.success();
                                }
                                googleDriveManager.quietSession = false;
                                googleDriveManager.totalCount$delegate.setIntValue(0);
                                googleDriveManager.finishedCount$delegate.setIntValue(0);
                                googleDriveManager.bytesPlanned$delegate.setLongValue(0L);
                                googleDriveManager.bytesFinished$delegate.setLongValue(0L);
                                googleDriveManager.sessionAdded = 0;
                                googleDriveManager.sessionAlready = 0;
                                googleDriveManager.foundSoFar$delegate.setIntValue(0);
                                googleDriveManager.cancelRequested = false;
                                googleDriveManager.updateActivity();
                            } else {
                                googleDriveManager.settleIfDone();
                            }
                            return obj;
                        }
                        googleDriveManager = googleDriveManager$finishSession$1.L$0;
                        ResultKt.throwOnFailure(obj2);
                        googleDriveManager$finishSession$1.L$0 = googleDriveManager;
                        googleDriveManager$finishSession$1.label = 3;
                    }
                    googleDriveManager$finishSession$1.L$0 = googleDriveManager;
                    googleDriveManager$finishSession$1.label = 2;
                    if (googleDriveManager.refreshStorage(googleDriveManager$finishSession$1) == obj) {
                        return obj;
                    }
                    googleDriveManager$finishSession$1.L$0 = googleDriveManager;
                    googleDriveManager$finishSession$1.label = 3;
                }
            }
            if (i != 0) {
            }
            googleDriveManager$finishSession$1.L$0 = googleDriveManager;
            googleDriveManager$finishSession$1.label = 2;
            if (googleDriveManager.refreshStorage(googleDriveManager$finishSession$1) == obj) {
            }
            googleDriveManager$finishSession$1.L$0 = googleDriveManager;
            googleDriveManager$finishSession$1.label = 3;
        } finally {
            googleDriveManager.isFinishing = false;
        }
        googleDriveManager$finishSession$1 = new GoogleDriveManager$finishSession$1(googleDriveManager, continuationImpl);
        Object obj22 = googleDriveManager$finishSession$1.result;
        obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = googleDriveManager$finishSession$1.label;
    }

    public static final void access$noteSynced(GoogleDriveManager googleDriveManager, String folderID) {
        googleDriveManager.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        DriveIndex driveIndex = googleDriveManager.index;
        driveIndex.getClass();
        Intrinsics.checkNotNullParameter(folderID, "folderID");
        if (driveIndex.isSynced(folderID)) {
            List<DriveSyncedFolder> list = driveIndex.syncedFolders;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (DriveSyncedFolder driveSyncedFolder : list) {
                if (Intrinsics.areEqual(driveSyncedFolder.id, folderID)) {
                    driveSyncedFolder = DriveSyncedFolder.copy$default(driveSyncedFolder, Long.valueOf(currentTimeMillis));
                }
                arrayList.add(driveSyncedFolder);
            }
            driveIndex.syncedFolders = arrayList;
            driveIndex.save();
        }
        googleDriveManager.publishIndex();
    }

    public static final void access$runnerFinished(GoogleDriveManager googleDriveManager) {
        googleDriveManager.runner = null;
        if (googleDriveManager.queue.isEmpty()) {
            googleDriveManager.settleIfDone();
        } else {
            googleDriveManager.startRunnerIfNeeded();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0070 -> B:13:0x0074). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$worker(GoogleDriveManager googleDriveManager, ContinuationImpl continuationImpl) {
        GoogleDriveManager$worker$1 googleDriveManager$worker$1;
        int i;
        Throwable th;
        CoroutineContext coroutineContext;
        googleDriveManager.getClass();
        if (continuationImpl instanceof GoogleDriveManager$worker$1) {
            googleDriveManager$worker$1 = (GoogleDriveManager$worker$1) continuationImpl;
            int i2 = googleDriveManager$worker$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                googleDriveManager$worker$1.label = i2 - Integer.MIN_VALUE;
                Object obj = googleDriveManager$worker$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = googleDriveManager$worker$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    coroutineContext = googleDriveManager$worker$1._context;
                    Intrinsics.checkNotNull(coroutineContext);
                    if (JobKt.isActive(coroutineContext)) {
                    }
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                DriveJob driveJob = googleDriveManager$worker$1.L$1;
                GoogleDriveManager googleDriveManager2 = googleDriveManager$worker$1.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    DriveJob driveJob2 = driveJob;
                    googleDriveManager = googleDriveManager2;
                    if (googleDriveManager.getActiveJobs().containsKey(driveJob2.id)) {
                        Map activeJobs = googleDriveManager.getActiveJobs();
                        String str = driveJob2.id;
                        googleDriveManager.activeJobs$delegate.setValue(MapsKt__MapsKt.minus(str, activeJobs));
                        googleDriveManager.setActiveBytes(MapsKt__MapsKt.minus(str, googleDriveManager.getActiveBytes()));
                        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = googleDriveManager.finishedCount$delegate;
                        parcelableSnapshotMutableIntState.setIntValue(parcelableSnapshotMutableIntState.getIntValue() + 1);
                        ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState = googleDriveManager.bytesFinished$delegate;
                        long longValue = parcelableSnapshotMutableLongState.getLongValue();
                        Long l = driveJob2.expectedSize;
                        parcelableSnapshotMutableLongState.setLongValue(longValue + (l != null ? l.longValue() : 0L));
                    }
                    coroutineContext = googleDriveManager$worker$1._context;
                    Intrinsics.checkNotNull(coroutineContext);
                    if (JobKt.isActive(coroutineContext) || (driveJob2 = (DriveJob) googleDriveManager.queue.removeFirstOrNull()) == null) {
                        return Unit.INSTANCE;
                    }
                    googleDriveManager.queuedIDs$delegate.setValue(SetsKt.minus(googleDriveManager.getQueuedIDs(), driveJob2.id));
                    try {
                        googleDriveManager$worker$1.L$0 = googleDriveManager;
                        googleDriveManager$worker$1.L$1 = driveJob2;
                        googleDriveManager$worker$1.label = 1;
                        if (googleDriveManager.run(driveJob2, googleDriveManager$worker$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        if (googleDriveManager.getActiveJobs().containsKey(driveJob2.id)) {
                        }
                        coroutineContext = googleDriveManager$worker$1._context;
                        Intrinsics.checkNotNull(coroutineContext);
                        if (JobKt.isActive(coroutineContext)) {
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        googleDriveManager2 = googleDriveManager;
                        driveJob = driveJob2;
                        th = th2;
                        if (googleDriveManager2.getActiveJobs().containsKey(driveJob.id)) {
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (googleDriveManager2.getActiveJobs().containsKey(driveJob.id)) {
                        Map activeJobs2 = googleDriveManager2.getActiveJobs();
                        String str2 = driveJob.id;
                        googleDriveManager2.activeJobs$delegate.setValue(MapsKt__MapsKt.minus(str2, activeJobs2));
                        googleDriveManager2.setActiveBytes(MapsKt__MapsKt.minus(str2, googleDriveManager2.getActiveBytes()));
                        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState2 = googleDriveManager2.finishedCount$delegate;
                        parcelableSnapshotMutableIntState2.setIntValue(parcelableSnapshotMutableIntState2.getIntValue() + 1);
                        ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState2 = googleDriveManager2.bytesFinished$delegate;
                        long longValue2 = parcelableSnapshotMutableLongState2.getLongValue();
                        Long l2 = driveJob.expectedSize;
                        parcelableSnapshotMutableLongState2.setLongValue(longValue2 + (l2 != null ? l2.longValue() : 0L));
                    }
                    throw th;
                }
            }
        }
        googleDriveManager$worker$1 = new GoogleDriveManager$worker$1(googleDriveManager, continuationImpl);
        Object obj2 = googleDriveManager$worker$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = googleDriveManager$worker$1.label;
        if (i != 0) {
        }
    }

    public final void addLanes() {
        CoroutineScope coroutineScope = this.lanesScope;
        if (coroutineScope == null) {
            return;
        }
        int min = Math.min(3, this.queue.size + getActiveJobs().size());
        while (true) {
            int i = this.lanes;
            if (i >= min) {
                return;
            }
            this.lanes = i + 1;
            JobKt.launch$default(coroutineScope, null, null, new GoogleDriveManager$addLanes$1(this, null), 3);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Collection, java.util.List] */
    public final Object addPendingToLibrary(GoogleDriveManager$finishSession$1 googleDriveManager$finishSession$1) {
        Object createFailure;
        ?? r0 = this.pendingPaths;
        this.pendingPaths = EmptyList.INSTANCE;
        RealStrongMemoryCache realStrongMemoryCache = this.library;
        boolean z = ((MediaLibrary) realStrongMemoryCache.weakMemoryCache).appFolderRoot("Google Drive") != null;
        boolean isEmpty = r0.isEmpty();
        Unit unit = Unit.INSTANCE;
        if (isEmpty && (z || this.index.files.isEmpty())) {
            return unit;
        }
        AndroidDrivePlatform androidDrivePlatform = this.platform;
        androidDrivePlatform.getClass();
        File driveDir = zaa.getDriveDir();
        try {
            driveDir.mkdirs();
            createFailure = Boolean.valueOf(driveDir.isDirectory());
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        Object obj = Boolean.FALSE;
        if (createFailure instanceof Result.Failure) {
            createFailure = obj;
        }
        if (!r0.isEmpty()) {
            androidDrivePlatform.getClass();
            if (!zaa.getDriveDir().isDirectory() || !androidDrivePlatform.canSeeStorage()) {
                this.unsettled = true;
            }
        }
        String ensureAppFolderRoot = ((MediaLibrary) realStrongMemoryCache.weakMemoryCache).ensureAppFolderRoot("Google Drive", "Google Drive");
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (!z) {
            Object rescan = ((MediaLibrary) realStrongMemoryCache.weakMemoryCache).rescan(ensureAppFolderRoot, googleDriveManager$finishSession$1);
            if (rescan != coroutineSingletons) {
                rescan = unit;
            }
            return rescan == coroutineSingletons ? rescan : unit;
        }
        MediaLibrary mediaLibrary = (MediaLibrary) realStrongMemoryCache.weakMemoryCache;
        Object withContext = JobKt.withContext(mediaLibrary.env.main, new MediaLibrary$indexFiles$2(mediaLibrary, ensureAppFolderRoot, r0, null), googleDriveManager$finishSession$1);
        if (withContext != coroutineSingletons) {
            withContext = unit;
        }
        return withContext == coroutineSingletons ? withContext : unit;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|7|(1:(1:(3:11|12|14)(2:16|17))(2:18|19))(2:20|(2:22|(1:24)(1:19))(4:25|(1:27)|12|14))|28|29|30))|31|6|7|(0)(0)|28|29|30|(1:(0))) */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object attempt(DriveJob driveJob, File file, ContinuationImpl continuationImpl) {
        GoogleDriveManager$attempt$1 googleDriveManager$attempt$1;
        int i;
        if (continuationImpl instanceof GoogleDriveManager$attempt$1) {
            googleDriveManager$attempt$1 = (GoogleDriveManager$attempt$1) continuationImpl;
            int i2 = googleDriveManager$attempt$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                googleDriveManager$attempt$1.label = i2 - Integer.MIN_VALUE;
                Object obj = googleDriveManager$attempt$1.result;
                Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = googleDriveManager$attempt$1.label;
                if (i == 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    }
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return new Outcome.Success(((Number) obj).longValue());
                }
                ResultKt.throwOnFailure(obj);
                String str = driveJob.id;
                if (driveJob.isVideo) {
                    googleDriveManager$attempt$1.label = 1;
                    obj = attemptVideo(driveJob, file, googleDriveManager$attempt$1);
                    return obj == obj2 ? obj2 : obj;
                }
                Function1 googleDriveManager$attempt$size$1 = new GoogleDriveManager$attempt$size$1(this, str, file, driveJob, null, 0);
                googleDriveManager$attempt$1.label = 2;
                obj = withDrive(googleDriveManager$attempt$size$1, googleDriveManager$attempt$1);
                if (obj == obj2) {
                    return obj2;
                }
                return new Outcome.Success(((Number) obj).longValue());
                return new Outcome.Failure(e);
            }
        }
        googleDriveManager$attempt$1 = new GoogleDriveManager$attempt$1(this, continuationImpl);
        Object obj3 = googleDriveManager$attempt$1.result;
        Object obj22 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = googleDriveManager$attempt$1.label;
        if (i == 0) {
        }
        return new Outcome.Failure(e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x010b A[Catch: all -> 0x003d, Exception -> 0x0041, TryCatch #6 {all -> 0x003d, blocks: (B:13:0x0036, B:15:0x00fe, B:17:0x010b, B:19:0x0117, B:20:0x011b, B:62:0x012e, B:33:0x0056), top: B:8:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0117 A[Catch: all -> 0x003d, Exception -> 0x0041, TryCatch #6 {all -> 0x003d, blocks: (B:13:0x0036, B:15:0x00fe, B:17:0x010b, B:19:0x0117, B:20:0x011b, B:62:0x012e, B:33:0x0056), top: B:8:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x005e  */
    /* JADX WARN: Type inference failed for: r2v26, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v32 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object attemptVideo(DriveJob driveJob, File file, ContinuationImpl continuationImpl) {
        GoogleDriveManager$attemptVideo$1 googleDriveManager$attemptVideo$1;
        GoogleDriveManager$attemptVideo$1 googleDriveManager$attemptVideo$12;
        CoroutineSingletons coroutineSingletons;
        File file2;
        Throwable th;
        File file3;
        File file4;
        File file5;
        Object withDrive;
        DriveJob driveJob2;
        Long l;
        AndroidDrivePlatform androidDrivePlatform;
        File file6;
        Long l2;
        GoogleDriveManager googleDriveManager = this;
        try {
            try {
                if (continuationImpl instanceof GoogleDriveManager$attemptVideo$1) {
                    googleDriveManager$attemptVideo$1 = (GoogleDriveManager$attemptVideo$1) continuationImpl;
                    int i = googleDriveManager$attemptVideo$1.label;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        googleDriveManager$attemptVideo$1.label = i - Integer.MIN_VALUE;
                        googleDriveManager$attemptVideo$12 = googleDriveManager$attemptVideo$1;
                        Object obj = googleDriveManager$attemptVideo$12.result;
                        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        file2 = googleDriveManager$attemptVideo$12.label;
                        if (file2 != 0) {
                            ResultKt.throwOnFailure(obj);
                            String str = driveJob.id;
                            Object obj2 = DriveFileNames.mimeExtensions;
                            String lowerCase = DriveFileNames.pathExtension(driveJob.name).toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            if (lowerCase.length() == 0) {
                                lowerCase = "mp4";
                            }
                            File file7 = new File(googleDriveManager.api.stagingFolder, ErrorCode$EnumUnboxingLocalUtility.m(Lifecycles.newId(), ".", lowerCase));
                            try {
                                file4 = file7;
                            } catch (Exception e) {
                                e = e;
                                file4 = file7;
                            } catch (Throwable th2) {
                                th = th2;
                                file4 = file7;
                            }
                            try {
                                GoogleDriveManager$attempt$size$1 googleDriveManager$attempt$size$1 = new GoogleDriveManager$attempt$size$1(this, str, file7, driveJob, null, 1);
                                googleDriveManager$attemptVideo$12.L$0 = googleDriveManager;
                                googleDriveManager$attemptVideo$12.L$1 = driveJob;
                                file5 = file;
                                googleDriveManager$attemptVideo$12.L$2 = file5;
                                googleDriveManager$attemptVideo$12.L$3 = file4;
                                googleDriveManager$attemptVideo$12.label = 1;
                                withDrive = googleDriveManager.withDrive(googleDriveManager$attempt$size$1, googleDriveManager$attemptVideo$12);
                                if (withDrive == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                driveJob2 = driveJob;
                            } catch (Exception e2) {
                                e = e2;
                                file2 = file4;
                                Outcome.Failure failure = new Outcome.Failure(e);
                                try {
                                    file2.delete();
                                } catch (Throwable th3) {
                                    ResultKt.createFailure(th3);
                                }
                                return failure;
                            } catch (Throwable th4) {
                                th = th4;
                                th = th;
                                file3 = file4;
                                try {
                                    file3.delete();
                                    throw th;
                                } catch (Throwable th5) {
                                    ResultKt.createFailure(th5);
                                    throw th;
                                }
                            }
                        } else {
                            if (file2 != 1) {
                                if (file2 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                File file8 = googleDriveManager$attemptVideo$12.L$2;
                                File file9 = (File) googleDriveManager$attemptVideo$12.L$1;
                                ResultKt.throwOnFailure(obj);
                                file5 = file9;
                                l2 = null;
                                file2 = file8;
                                Intrinsics.checkNotNullParameter(file5, "file");
                                Long valueOf = !file5.isFile() ? Long.valueOf(file5.length()) : l2;
                                Outcome.Success success = new Outcome.Success(valueOf != null ? valueOf.longValue() : 0L);
                                try {
                                    file2.delete();
                                } catch (Throwable th6) {
                                    ResultKt.createFailure(th6);
                                }
                                return success;
                            }
                            File file10 = googleDriveManager$attemptVideo$12.L$3;
                            File file11 = googleDriveManager$attemptVideo$12.L$2;
                            driveJob2 = (DriveJob) googleDriveManager$attemptVideo$12.L$1;
                            GoogleDriveManager googleDriveManager2 = googleDriveManager$attemptVideo$12.L$0;
                            ResultKt.throwOnFailure(obj);
                            file4 = file10;
                            withDrive = obj;
                            file5 = file11;
                            googleDriveManager = googleDriveManager2;
                        }
                        long longValue = ((Number) withDrive).longValue();
                        l = driveJob2.expectedSize;
                        if (l != null && l.longValue() > 0 && longValue != l.longValue()) {
                            throw new DriveError.Api("The download was incomplete. Try again.");
                        }
                        androidDrivePlatform = googleDriveManager.platform;
                        file6 = googleDriveManager.api.stagingFolder;
                        googleDriveManager$attemptVideo$12.L$0 = googleDriveManager;
                        googleDriveManager$attemptVideo$12.L$1 = file5;
                        googleDriveManager$attemptVideo$12.L$2 = file4;
                        l2 = null;
                        googleDriveManager$attemptVideo$12.L$3 = null;
                        googleDriveManager$attemptVideo$12.label = 2;
                        if (androidDrivePlatform.extractAudio(file4, file5, file6, googleDriveManager$attemptVideo$12) != coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        file2 = file4;
                        Intrinsics.checkNotNullParameter(file5, "file");
                        if (!file5.isFile()) {
                        }
                        Outcome.Success success2 = new Outcome.Success(valueOf != null ? valueOf.longValue() : 0L);
                        file2.delete();
                        return success2;
                    }
                }
                if (file2 != 0) {
                }
                long longValue2 = ((Number) withDrive).longValue();
                l = driveJob2.expectedSize;
                if (l != null) {
                    throw new DriveError.Api("The download was incomplete. Try again.");
                }
                androidDrivePlatform = googleDriveManager.platform;
                file6 = googleDriveManager.api.stagingFolder;
                googleDriveManager$attemptVideo$12.L$0 = googleDriveManager;
                googleDriveManager$attemptVideo$12.L$1 = file5;
                googleDriveManager$attemptVideo$12.L$2 = file4;
                l2 = null;
                googleDriveManager$attemptVideo$12.L$3 = null;
                googleDriveManager$attemptVideo$12.label = 2;
                if (androidDrivePlatform.extractAudio(file4, file5, file6, googleDriveManager$attemptVideo$12) != coroutineSingletons) {
                }
            } catch (Throwable th7) {
                th = th7;
                file3 = file2;
            }
        } catch (Exception e3) {
            e = e3;
        }
        googleDriveManager$attemptVideo$1 = new GoogleDriveManager$attemptVideo$1(googleDriveManager, continuationImpl);
        googleDriveManager$attemptVideo$12 = googleDriveManager$attemptVideo$1;
        Object obj3 = googleDriveManager$attemptVideo$12.result;
        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        file2 = googleDriveManager$attemptVideo$12.label;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object bringMissingIntoLibrary(ContinuationImpl continuationImpl) {
        GoogleDriveManager$bringMissingIntoLibrary$1 googleDriveManager$bringMissingIntoLibrary$1;
        CoroutineSingletons coroutineSingletons;
        int i;
        MutexImpl mutexImpl;
        Throwable th;
        Mutex mutex;
        Object bringMissingNow;
        try {
            if (continuationImpl instanceof GoogleDriveManager$bringMissingIntoLibrary$1) {
                googleDriveManager$bringMissingIntoLibrary$1 = (GoogleDriveManager$bringMissingIntoLibrary$1) continuationImpl;
                int i2 = googleDriveManager$bringMissingIntoLibrary$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    googleDriveManager$bringMissingIntoLibrary$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = googleDriveManager$bringMissingIntoLibrary$1.result;
                    coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    i = googleDriveManager$bringMissingIntoLibrary$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        googleDriveManager$bringMissingIntoLibrary$1.L$0 = this;
                        mutexImpl = this.reconcileLock;
                        googleDriveManager$bringMissingIntoLibrary$1.L$1 = mutexImpl;
                        googleDriveManager$bringMissingIntoLibrary$1.label = 1;
                        if (mutexImpl.lock(null, googleDriveManager$bringMissingIntoLibrary$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            mutex = (Mutex) googleDriveManager$bringMissingIntoLibrary$1.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                ((MutexImpl) mutex).unlock(null);
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                ((MutexImpl) mutex).unlock(null);
                                throw th;
                            }
                        }
                        MutexImpl mutexImpl2 = googleDriveManager$bringMissingIntoLibrary$1.L$1;
                        GoogleDriveManager googleDriveManager = (GoogleDriveManager) googleDriveManager$bringMissingIntoLibrary$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        mutexImpl = mutexImpl2;
                        this = googleDriveManager;
                    }
                    googleDriveManager$bringMissingIntoLibrary$1.L$0 = mutexImpl;
                    googleDriveManager$bringMissingIntoLibrary$1.L$1 = null;
                    googleDriveManager$bringMissingIntoLibrary$1.label = 2;
                    bringMissingNow = this.bringMissingNow(googleDriveManager$bringMissingIntoLibrary$1);
                    if (bringMissingNow != coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    MutexImpl mutexImpl3 = mutexImpl;
                    obj = bringMissingNow;
                    mutex = mutexImpl3;
                    ((MutexImpl) mutex).unlock(null);
                    return obj;
                }
            }
            googleDriveManager$bringMissingIntoLibrary$1.L$0 = mutexImpl;
            googleDriveManager$bringMissingIntoLibrary$1.L$1 = null;
            googleDriveManager$bringMissingIntoLibrary$1.label = 2;
            bringMissingNow = this.bringMissingNow(googleDriveManager$bringMissingIntoLibrary$1);
            if (bringMissingNow != coroutineSingletons) {
            }
        } catch (Throwable th3) {
            MutexImpl mutexImpl4 = mutexImpl;
            th = th3;
            mutex = mutexImpl4;
            ((MutexImpl) mutex).unlock(null);
            throw th;
        }
        googleDriveManager$bringMissingIntoLibrary$1 = new GoogleDriveManager$bringMissingIntoLibrary$1(this, continuationImpl);
        Object obj2 = googleDriveManager$bringMissingIntoLibrary$1.result;
        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = googleDriveManager$bringMissingIntoLibrary$1.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, java.util.Set] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Object, java.util.Set] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object, java.util.Set] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object, java.util.Set] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object bringMissingNow(ContinuationImpl continuationImpl) {
        GoogleDriveManager$bringMissingNow$1 googleDriveManager$bringMissingNow$1;
        int i;
        List list;
        GoogleDriveManager googleDriveManager;
        List list2;
        if (continuationImpl instanceof GoogleDriveManager$bringMissingNow$1) {
            googleDriveManager$bringMissingNow$1 = (GoogleDriveManager$bringMissingNow$1) continuationImpl;
            int i2 = googleDriveManager$bringMissingNow$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                googleDriveManager$bringMissingNow$1.label = i2 - Integer.MIN_VALUE;
                Object obj = googleDriveManager$bringMissingNow$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = googleDriveManager$bringMissingNow$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    AndroidDrivePlatform androidDrivePlatform = this.platform;
                    if (!androidDrivePlatform.canSeeStorage()) {
                        return new Integer(0);
                    }
                    DriveLibraryPaths knownPaths = this.library.knownPaths();
                    Collection values = this.index.files.values();
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(values, 10));
                    Iterator it = values.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((DriveIndexEntry) it.next()).relativePath);
                    }
                    List list3 = CollectionsKt.toList(CollectionsKt.toMutableSet(arrayList));
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : list3) {
                        String str = (String) obj2;
                        if (!knownPaths.listed.contains(str) && !knownPaths.merged.contains(str) && !this.reconcileTried.contains(str)) {
                            arrayList2.add(obj2);
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        return new Integer(0);
                    }
                    androidDrivePlatform.getClass();
                    File driveDir = zaa.getDriveDir();
                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                    DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
                    GoogleDriveManager$bringMissingNow$onDisk$1 googleDriveManager$bringMissingNow$onDisk$1 = new GoogleDriveManager$bringMissingNow$onDisk$1(arrayList2, driveDir, null);
                    googleDriveManager$bringMissingNow$1.L$0 = this;
                    googleDriveManager$bringMissingNow$1.label = 1;
                    obj = JobKt.withContext(defaultIoScheduler, googleDriveManager$bringMissingNow$onDisk$1, googleDriveManager$bringMissingNow$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2 && i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        list2 = googleDriveManager$bringMissingNow$1.L$1;
                        googleDriveManager = googleDriveManager$bringMissingNow$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        DriveLibraryPaths knownPaths2 = googleDriveManager.library.knownPaths();
                        HashSet hashSet = googleDriveManager.reconcileTried;
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj3 : list2) {
                            String str2 = (String) obj3;
                            if (!knownPaths2.listed.contains(str2) && !knownPaths2.merged.contains(str2)) {
                                arrayList3.add(obj3);
                            }
                        }
                        CollectionsKt__MutableCollectionsKt.addAll(hashSet, arrayList3);
                        return new Integer(list2.size());
                    }
                    this = googleDriveManager$bringMissingNow$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                list = (List) obj;
                if (!list.isEmpty()) {
                    return new Integer(0);
                }
                boolean z = ((MediaLibrary) this.library.weakMemoryCache).appFolderRoot("Google Drive") != null;
                Object obj4 = Unit.INSTANCE;
                RealStrongMemoryCache realStrongMemoryCache = this.library;
                if (z) {
                    String ensureAppFolderRoot = ((MediaLibrary) realStrongMemoryCache.weakMemoryCache).ensureAppFolderRoot("Google Drive", "Google Drive");
                    googleDriveManager$bringMissingNow$1.L$0 = this;
                    googleDriveManager$bringMissingNow$1.L$1 = list;
                    googleDriveManager$bringMissingNow$1.label = 3;
                    MediaLibrary mediaLibrary = (MediaLibrary) realStrongMemoryCache.weakMemoryCache;
                    Object withContext = JobKt.withContext(mediaLibrary.env.main, new MediaLibrary$indexFiles$2(mediaLibrary, ensureAppFolderRoot, list, null), googleDriveManager$bringMissingNow$1);
                    if (withContext == coroutineSingletons) {
                        obj4 = withContext;
                    }
                    if (obj4 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    String ensureAppFolderRoot2 = ((MediaLibrary) realStrongMemoryCache.weakMemoryCache).ensureAppFolderRoot("Google Drive", "Google Drive");
                    googleDriveManager$bringMissingNow$1.L$0 = this;
                    googleDriveManager$bringMissingNow$1.L$1 = list;
                    googleDriveManager$bringMissingNow$1.label = 2;
                    Object rescan = ((MediaLibrary) realStrongMemoryCache.weakMemoryCache).rescan(ensureAppFolderRoot2, googleDriveManager$bringMissingNow$1);
                    if (rescan == coroutineSingletons) {
                        obj4 = rescan;
                    }
                    if (obj4 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                googleDriveManager = this;
                list2 = list;
                DriveLibraryPaths knownPaths22 = googleDriveManager.library.knownPaths();
                HashSet hashSet2 = googleDriveManager.reconcileTried;
                ArrayList arrayList32 = new ArrayList();
                while (r2.hasNext()) {
                }
                CollectionsKt__MutableCollectionsKt.addAll(hashSet2, arrayList32);
                return new Integer(list2.size());
            }
        }
        googleDriveManager$bringMissingNow$1 = new GoogleDriveManager$bringMissingNow$1(this, continuationImpl);
        Object obj5 = googleDriveManager$bringMissingNow$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = googleDriveManager$bringMissingNow$1.label;
        if (i != 0) {
        }
        list = (List) obj5;
        if (!list.isEmpty()) {
        }
    }

    public final void cancelAll() {
        if (getActivity() == Activity.looking || getActivity() == Activity.downloading) {
            this.cancelRequested = true;
            Collection values = this.lookTasks.values();
            Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
            for (Object obj : CollectionsKt.toList(values)) {
                Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                ((Job) obj).cancel(null);
            }
            dropQueue();
            JobImpl jobImpl = this.runner;
            if (jobImpl != null) {
                jobImpl.cancel(null);
            }
        }
    }

    public final void dropQueue() {
        this.queue.clear();
        if (!getQueuedIDs().isEmpty()) {
            this.queuedIDs$delegate.setValue(EmptySet.INSTANCE);
        }
        this.totalCount$delegate.setIntValue(getActiveJobs().size() + this.finishedCount$delegate.getIntValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00b4 A[Catch: all -> 0x0031, TRY_ENTER, TryCatch #0 {all -> 0x0031, blocks: (B:12:0x002d, B:13:0x0089, B:18:0x00b4, B:20:0x00c4), top: B:11:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0084 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Type inference failed for: r10v11, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object, java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ensureRecovered(ContinuationImpl continuationImpl) {
        GoogleDriveManager$ensureRecovered$1 googleDriveManager$ensureRecovered$1;
        CoroutineSingletons coroutineSingletons;
        int i;
        MutexImpl mutexImpl;
        Throwable th;
        Mutex mutex;
        Object withContext;
        GoogleDriveManager googleDriveManager;
        List list;
        try {
            if (continuationImpl instanceof GoogleDriveManager$ensureRecovered$1) {
                googleDriveManager$ensureRecovered$1 = (GoogleDriveManager$ensureRecovered$1) continuationImpl;
                int i2 = googleDriveManager$ensureRecovered$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    googleDriveManager$ensureRecovered$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = googleDriveManager$ensureRecovered$1.result;
                    coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    i = googleDriveManager$ensureRecovered$1.label;
                    Unit unit = Unit.INSTANCE;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        if (this.recovered) {
                            return unit;
                        }
                        googleDriveManager$ensureRecovered$1.L$0 = this;
                        mutexImpl = this.recoverLock;
                        googleDriveManager$ensureRecovered$1.L$1 = mutexImpl;
                        googleDriveManager$ensureRecovered$1.label = 1;
                        if (mutexImpl.lock(null, googleDriveManager$ensureRecovered$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            mutex = googleDriveManager$ensureRecovered$1.L$1;
                            googleDriveManager = googleDriveManager$ensureRecovered$1.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                DriveIndex driveIndex = googleDriveManager.index;
                                List list2 = driveIndex.unsettledPaths;
                                driveIndex.unsettledPaths = EmptyList.INSTANCE;
                                list = CollectionsKt.toList(CollectionsKt.toMutableSet(CollectionsKt.plus((Collection) list2, (Iterable) driveIndex.recover((Map) obj))));
                                googleDriveManager.recovered = true;
                                googleDriveManager.publishIndex();
                                if (!list.isEmpty()) {
                                    ((MutexImpl) mutex).unlock(null);
                                    return unit;
                                }
                                googleDriveManager.pendingPaths = CollectionsKt.plus((Collection) googleDriveManager.pendingPaths, (Iterable) list);
                                if (googleDriveManager.getActivity() == Activity.idle) {
                                    googleDriveManager.quietSession = true;
                                    googleDriveManager.sessionAdded += list.size();
                                    googleDriveManager.settleIfDone();
                                }
                                ((MutexImpl) mutex).unlock(null);
                                return unit;
                            } catch (Throwable th2) {
                                th = th2;
                                ((MutexImpl) mutex).unlock(null);
                                throw th;
                            }
                        }
                        ?? r10 = googleDriveManager$ensureRecovered$1.L$1;
                        GoogleDriveManager googleDriveManager2 = googleDriveManager$ensureRecovered$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        mutexImpl = r10;
                        this = googleDriveManager2;
                    }
                    if (!this.recovered && this.platform.canSeeStorage()) {
                        ?? r2 = this.index.interrupted;
                        DefaultScheduler defaultScheduler = Dispatchers.Default;
                        DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
                        GoogleDriveManager$ensureRecovered$2$landed$1 googleDriveManager$ensureRecovered$2$landed$1 = new GoogleDriveManager$ensureRecovered$2$landed$1(this, r2, null);
                        googleDriveManager$ensureRecovered$1.L$0 = this;
                        googleDriveManager$ensureRecovered$1.L$1 = mutexImpl;
                        googleDriveManager$ensureRecovered$1.label = 2;
                        withContext = JobKt.withContext(defaultIoScheduler, googleDriveManager$ensureRecovered$2$landed$1, googleDriveManager$ensureRecovered$1);
                        if (withContext != coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        googleDriveManager = this;
                        mutex = mutexImpl;
                        obj = withContext;
                        DriveIndex driveIndex2 = googleDriveManager.index;
                        List list22 = driveIndex2.unsettledPaths;
                        driveIndex2.unsettledPaths = EmptyList.INSTANCE;
                        list = CollectionsKt.toList(CollectionsKt.toMutableSet(CollectionsKt.plus((Collection) list22, (Iterable) driveIndex2.recover((Map) obj))));
                        googleDriveManager.recovered = true;
                        googleDriveManager.publishIndex();
                        if (!list.isEmpty()) {
                        }
                    }
                    mutexImpl.unlock(null);
                    return unit;
                }
            }
            if (!this.recovered) {
                ?? r22 = this.index.interrupted;
                DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                DefaultIoScheduler defaultIoScheduler2 = DefaultIoScheduler.INSTANCE;
                GoogleDriveManager$ensureRecovered$2$landed$1 googleDriveManager$ensureRecovered$2$landed$12 = new GoogleDriveManager$ensureRecovered$2$landed$1(this, r22, null);
                googleDriveManager$ensureRecovered$1.L$0 = this;
                googleDriveManager$ensureRecovered$1.L$1 = mutexImpl;
                googleDriveManager$ensureRecovered$1.label = 2;
                withContext = JobKt.withContext(defaultIoScheduler2, googleDriveManager$ensureRecovered$2$landed$12, googleDriveManager$ensureRecovered$1);
                if (withContext != coroutineSingletons) {
                }
            }
            mutexImpl.unlock(null);
            return unit;
        } catch (Throwable th3) {
            MutexImpl mutexImpl2 = mutexImpl;
            th = th3;
            mutex = mutexImpl2;
            ((MutexImpl) mutex).unlock(null);
            throw th;
        }
        googleDriveManager$ensureRecovered$1 = new GoogleDriveManager$ensureRecovered$1(this, continuationImpl);
        Object obj2 = googleDriveManager$ensureRecovered$1.result;
        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = googleDriveManager$ensureRecovered$1.label;
        Unit unit2 = Unit.INSTANCE;
        if (i != 0) {
        }
    }

    public final Map getActiveBytes() {
        return (Map) this.activeBytes$delegate.getValue();
    }

    public final Map getActiveJobs() {
        return (Map) this.activeJobs$delegate.getValue();
    }

    public final Activity getActivity() {
        return (Activity) this.activity$delegate.getValue();
    }

    public final AuthState getAuthState() {
        GoogleDriveAuth googleDriveAuth = this.signIn;
        return ((Boolean) googleDriveAuth.isConnecting$delegate.getValue()).booleanValue() ? AuthState.connecting : googleDriveAuth.isSignedIn() ? AuthState.connected : googleDriveAuth.getNeedsSignIn() ? AuthState.expired : ((Boolean) googleDriveAuth.needsSetUp$delegate.getValue()).booleanValue() ? AuthState.notSetUp : AuthState.signedOut;
    }

    public final List getFailures() {
        return (List) this.failures$delegate.getValue();
    }

    public final double getOverallFraction() {
        Long l;
        if (this.bytesPlanned$delegate.getLongValue() <= 0) {
            if (this.totalCount$delegate.getIntValue() <= 0) {
                return 0.0d;
            }
            return Math.max(0.0d, Math.min(1.0d, this.finishedCount$delegate.getIntValue() / r0.getIntValue()));
        }
        long longValue = this.bytesFinished$delegate.getLongValue();
        for (Map.Entry entry : getActiveBytes().entrySet()) {
            String str = (String) entry.getKey();
            long longValue2 = ((Number) entry.getValue()).longValue();
            DriveJob driveJob = (DriveJob) getActiveJobs().get(str);
            longValue += Math.min(longValue2, (driveJob == null || (l = driveJob.expectedSize) == null) ? longValue2 : l.longValue());
        }
        return Math.max(0.0d, Math.min(1.0d, longValue / r0.getLongValue()));
    }

    public final Set getQueuedIDs() {
        return (Set) this.queuedIDs$delegate.getValue();
    }

    public final List getSyncedFolders() {
        return (List) this.syncedFolders$delegate.getValue();
    }

    public final boolean isConnected() {
        return getAuthState() == AuthState.connected;
    }

    public final boolean isSynced(DriveFolderRef folder) {
        Intrinsics.checkNotNullParameter(folder, "folder");
        List syncedFolders = getSyncedFolders();
        if (syncedFolders != null && syncedFolders.isEmpty()) {
            return false;
        }
        Iterator it = syncedFolders.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((DriveSyncedFolder) it.next()).id, folder.id)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, java.util.Set] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object, java.util.Set] */
    public final DriveLibraryStatus libraryStatus() {
        Collection values = ((Map) this.downloaded$delegate.getValue()).values();
        HashSet hashSet = new HashSet();
        Iterator it = values.iterator();
        while (it.hasNext()) {
            hashSet.add(((DriveIndexEntry) it.next()).relativePath);
        }
        if (hashSet.isEmpty()) {
            return null;
        }
        DriveLibraryPaths knownPaths = this.library.knownPaths();
        Iterator it2 = hashSet.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        int i = 0;
        int i2 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String str = (String) next;
            if (knownPaths.listed.contains(str)) {
                i++;
            } else if (knownPaths.merged.contains(str)) {
                i2++;
            }
        }
        return new DriveLibraryStatus(hashSet.size(), i, i2, (hashSet.size() - i) - i2);
    }

    public final void look(Function2 function2) {
        String newId = Lifecycles.newId();
        ContextScope contextScope = this.scope;
        JobImpl jobImpl = new JobImpl((Job) contextScope.coroutineContext.get(Job.Key.$$INSTANCE));
        this.lookTasks.put(newId, jobImpl);
        JobKt.launch(contextScope, jobImpl, CoroutineStart.ATOMIC, new GoogleDriveManager$look$1(function2, this, newId, jobImpl, null));
        updateActivity();
    }

    public final void noteFailure(String str, String str2) {
        this.failures$delegate.setValue(CollectionsKt.plus(new DriveFailure(str, str2), getFailures()));
    }

    public final Object onMain(Function1 function1, Continuation continuation) {
        this.platform.getClass();
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        return JobKt.withContext(MainDispatcherLoader.dispatcher.immediate, new GoogleDriveManager$onMain$2(function1, null), continuation);
    }

    public final void prepareForNewAction() {
        if (getActivity() != Activity.idle) {
            return;
        }
        this.notice$delegate.setValue(null);
        this.failures$delegate.setValue(EmptyList.INSTANCE);
        this.cancelRequested = false;
        this.quietSession = false;
        this.networkFailuresInARow = 0;
        this.foundSoFar$delegate.setIntValue(0);
    }

    public final void publishIndex() {
        DriveIndex driveIndex = this.index;
        this.downloaded$delegate.setValue(driveIndex.files);
        this.syncedFolders$delegate.setValue(driveIndex.syncedFolders);
    }

    public final Object refreshStorage(ContinuationImpl continuationImpl) {
        Object onMain = onMain(new GoogleDriveManager$moveToBin$2$1(this, null), continuationImpl);
        return onMain == CoroutineSingletons.COROUTINE_SUSPENDED ? onMain : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x012a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01b4  */
    /* JADX WARN: Type inference failed for: r0v31, types: [java.lang.Object, java.util.Collection] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object run(DriveJob driveJob, ContinuationImpl continuationImpl) {
        GoogleDriveManager$run$1 googleDriveManager$run$1;
        Object obj;
        CoroutineSingletons coroutineSingletons;
        int i;
        File file;
        DriveJob driveJob2;
        File file2;
        Outcome outcome;
        GoogleDriveManager googleDriveManager;
        GoogleDriveManager googleDriveManager2;
        Outcome outcome2;
        File file3;
        DriveJob driveJob3;
        boolean z;
        GoogleDriveManager googleDriveManager3 = this;
        DriveJob driveJob4 = driveJob;
        if (continuationImpl instanceof GoogleDriveManager$run$1) {
            googleDriveManager$run$1 = (GoogleDriveManager$run$1) continuationImpl;
            int i2 = googleDriveManager$run$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                googleDriveManager$run$1.label = i2 - Integer.MIN_VALUE;
                obj = googleDriveManager$run$1.result;
                coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = googleDriveManager$run$1.label;
                CoroutineContext coroutineContext = googleDriveManager$run$1._context;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    googleDriveManager3.activeJobs$delegate.setValue(MapsKt__MapsKt.plus(getActiveJobs(), new Pair(driveJob4.id, driveJob4)));
                    Map activeBytes = getActiveBytes();
                    Long l = new Long(0L);
                    String str = driveJob4.id;
                    googleDriveManager3.setActiveBytes(MapsKt__MapsKt.plus(activeBytes, new Pair(str, l)));
                    AndroidDrivePlatform androidDrivePlatform = googleDriveManager3.platform;
                    androidDrivePlatform.keepAwake();
                    androidDrivePlatform.getClass();
                    file = new File(zaa.getDriveDir(), driveJob4.relativePath);
                    DriveIndex driveIndex = googleDriveManager3.index;
                    driveIndex.getClass();
                    DriveJournalRecord.Kind kind = DriveJournalRecord.Kind.begin;
                    Long l2 = driveJob4.expectedSize;
                    driveIndex.journal(new DriveJournalRecord(kind, driveJob4.id, new DriveIndexEntry(driveJob4.relativePath, l2 != null ? l2.longValue() : 0L, driveJob4.md5, driveJob4.modifiedTime), driveIndex.files.get(str) == null, driveJob4.isVideo, driveJob4.expectedSize));
                    try {
                        DefaultScheduler defaultScheduler = Dispatchers.Default;
                        DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
                        GoogleDriveManager$run$2 googleDriveManager$run$2 = new GoogleDriveManager$run$2(googleDriveManager3, null);
                        googleDriveManager$run$1.L$0 = googleDriveManager3;
                        googleDriveManager$run$1.L$1 = driveJob4;
                        googleDriveManager$run$1.L$2 = file;
                        googleDriveManager$run$1.label = 1;
                        if (JobKt.withContext(defaultIoScheduler, googleDriveManager$run$2, googleDriveManager$run$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } catch (CancellationException unused) {
                    }
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            File file4 = googleDriveManager$run$1.L$2;
                            DriveJob driveJob5 = googleDriveManager$run$1.L$1;
                            GoogleDriveManager googleDriveManager4 = googleDriveManager$run$1.L$0;
                            ResultKt.throwOnFailure(obj);
                            file2 = file4;
                            googleDriveManager3 = googleDriveManager4;
                            driveJob2 = driveJob5;
                            outcome = (Outcome) obj;
                            if (outcome instanceof Outcome.Failure) {
                                Exception exc = ((Outcome.Failure) outcome).error;
                                if (exc instanceof IOException) {
                                    int i3 = DriveError.$r8$clinit;
                                    DriveNetworkProblem networkProblem = Bitmaps.networkProblem((IOException) exc);
                                    if (networkProblem == DriveNetworkProblem.connectionLost || networkProblem == DriveNetworkProblem.timedOut) {
                                        Intrinsics.checkNotNull(coroutineContext);
                                        if (JobKt.isActive(coroutineContext)) {
                                            try {
                                                googleDriveManager3.platform.getClass();
                                                googleDriveManager$run$1.L$0 = googleDriveManager3;
                                                googleDriveManager$run$1.L$1 = driveJob2;
                                                googleDriveManager$run$1.L$2 = file2;
                                                googleDriveManager$run$1.L$3 = (Outcome.Failure) outcome;
                                                googleDriveManager$run$1.label = 3;
                                                if (JobKt.delay(1500L, googleDriveManager$run$1) == coroutineSingletons) {
                                                    return coroutineSingletons;
                                                }
                                            } catch (CancellationException unused2) {
                                            }
                                            googleDriveManager2 = googleDriveManager3;
                                            outcome2 = outcome;
                                            outcome = outcome2;
                                            file3 = file2;
                                            driveJob3 = driveJob2;
                                            Intrinsics.checkNotNull(coroutineContext);
                                            if (JobKt.isActive(coroutineContext)) {
                                            }
                                        }
                                    }
                                }
                            }
                            googleDriveManager = googleDriveManager3;
                            googleDriveManager.activeJobs$delegate.setValue(MapsKt__MapsKt.minus(driveJob2.id, googleDriveManager.getActiveJobs()));
                            Map activeBytes2 = googleDriveManager.getActiveBytes();
                            String fileID = driveJob2.id;
                            googleDriveManager.setActiveBytes(MapsKt__MapsKt.minus(fileID, activeBytes2));
                            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = googleDriveManager.finishedCount$delegate;
                            parcelableSnapshotMutableIntState.setIntValue(parcelableSnapshotMutableIntState.getIntValue() + 1);
                            ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState = googleDriveManager.bytesFinished$delegate;
                            long longValue = parcelableSnapshotMutableLongState.getLongValue();
                            Long l3 = driveJob2.expectedSize;
                            parcelableSnapshotMutableLongState.setLongValue(longValue + (l3 != null ? l3.longValue() : 0L));
                            z = outcome instanceof Outcome.Success;
                            DriveIndex driveIndex2 = googleDriveManager.index;
                            String str2 = driveJob2.name;
                            if (z) {
                            }
                            return Unit.INSTANCE;
                        }
                        if (i == 3) {
                            outcome2 = googleDriveManager$run$1.L$3;
                            file2 = googleDriveManager$run$1.L$2;
                            driveJob2 = googleDriveManager$run$1.L$1;
                            googleDriveManager2 = googleDriveManager$run$1.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                            } catch (CancellationException unused3) {
                            }
                            outcome = outcome2;
                            file3 = file2;
                            driveJob3 = driveJob2;
                            Intrinsics.checkNotNull(coroutineContext);
                            if (JobKt.isActive(coroutineContext)) {
                                driveJob2 = driveJob3;
                                googleDriveManager = googleDriveManager2;
                                file2 = file3;
                                googleDriveManager.activeJobs$delegate.setValue(MapsKt__MapsKt.minus(driveJob2.id, googleDriveManager.getActiveJobs()));
                                Map activeBytes22 = googleDriveManager.getActiveBytes();
                                String fileID2 = driveJob2.id;
                                googleDriveManager.setActiveBytes(MapsKt__MapsKt.minus(fileID2, activeBytes22));
                                ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState2 = googleDriveManager.finishedCount$delegate;
                                parcelableSnapshotMutableIntState2.setIntValue(parcelableSnapshotMutableIntState2.getIntValue() + 1);
                                ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState2 = googleDriveManager.bytesFinished$delegate;
                                long longValue2 = parcelableSnapshotMutableLongState2.getLongValue();
                                Long l32 = driveJob2.expectedSize;
                                parcelableSnapshotMutableLongState2.setLongValue(longValue2 + (l32 != null ? l32.longValue() : 0L));
                                z = outcome instanceof Outcome.Success;
                                DriveIndex driveIndex22 = googleDriveManager.index;
                                String str22 = driveJob2.name;
                                if (z) {
                                }
                                return Unit.INSTANCE;
                            }
                            googleDriveManager2.setActiveBytes(MapsKt__MapsKt.plus(googleDriveManager2.getActiveBytes(), new Pair(driveJob3.id, new Long(0L))));
                            googleDriveManager$run$1.L$0 = googleDriveManager2;
                            googleDriveManager$run$1.L$1 = driveJob3;
                            googleDriveManager$run$1.L$2 = file3;
                            googleDriveManager$run$1.L$3 = null;
                            googleDriveManager$run$1.label = 4;
                            obj = googleDriveManager2.attempt(driveJob3, file3, googleDriveManager$run$1);
                            if (obj == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            googleDriveManager = googleDriveManager2;
                            outcome = (Outcome) obj;
                            driveJob2 = driveJob3;
                            file2 = file3;
                            googleDriveManager.activeJobs$delegate.setValue(MapsKt__MapsKt.minus(driveJob2.id, googleDriveManager.getActiveJobs()));
                            Map activeBytes222 = googleDriveManager.getActiveBytes();
                            String fileID22 = driveJob2.id;
                            googleDriveManager.setActiveBytes(MapsKt__MapsKt.minus(fileID22, activeBytes222));
                            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState22 = googleDriveManager.finishedCount$delegate;
                            parcelableSnapshotMutableIntState22.setIntValue(parcelableSnapshotMutableIntState22.getIntValue() + 1);
                            ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState22 = googleDriveManager.bytesFinished$delegate;
                            long longValue22 = parcelableSnapshotMutableLongState22.getLongValue();
                            Long l322 = driveJob2.expectedSize;
                            parcelableSnapshotMutableLongState22.setLongValue(longValue22 + (l322 != null ? l322.longValue() : 0L));
                            z = outcome instanceof Outcome.Success;
                            DriveIndex driveIndex222 = googleDriveManager.index;
                            String str222 = driveJob2.name;
                            if (z) {
                            }
                            return Unit.INSTANCE;
                        }
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        file3 = googleDriveManager$run$1.L$2;
                        driveJob3 = googleDriveManager$run$1.L$1;
                        googleDriveManager = googleDriveManager$run$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        outcome = (Outcome) obj;
                        driveJob2 = driveJob3;
                        file2 = file3;
                        googleDriveManager.activeJobs$delegate.setValue(MapsKt__MapsKt.minus(driveJob2.id, googleDriveManager.getActiveJobs()));
                        Map activeBytes2222 = googleDriveManager.getActiveBytes();
                        String fileID222 = driveJob2.id;
                        googleDriveManager.setActiveBytes(MapsKt__MapsKt.minus(fileID222, activeBytes2222));
                        ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState222 = googleDriveManager.finishedCount$delegate;
                        parcelableSnapshotMutableIntState222.setIntValue(parcelableSnapshotMutableIntState222.getIntValue() + 1);
                        ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState222 = googleDriveManager.bytesFinished$delegate;
                        long longValue222 = parcelableSnapshotMutableLongState222.getLongValue();
                        Long l3222 = driveJob2.expectedSize;
                        parcelableSnapshotMutableLongState222.setLongValue(longValue222 + (l3222 != null ? l3222.longValue() : 0L));
                        z = outcome instanceof Outcome.Success;
                        DriveIndex driveIndex2222 = googleDriveManager.index;
                        String str2222 = driveJob2.name;
                        if (z) {
                            long j = ((Outcome.Success) outcome).size;
                            boolean z2 = driveJob2.isVideo;
                            if (z2 || l3222 == null || l3222.longValue() <= 0 || j == l3222.longValue()) {
                                if (z2 && l3222 != null) {
                                    j = l3222.longValue();
                                }
                                DriveIndexEntry driveIndexEntry = new DriveIndexEntry(driveJob2.relativePath, j, driveJob2.md5, driveJob2.modifiedTime);
                                driveIndex2222.getClass();
                                Intrinsics.checkNotNullParameter(fileID222, "fileID");
                                driveIndex2222.setEntry(fileID222, driveIndexEntry);
                                driveIndex2222.journal(new DriveJournalRecord(DriveJournalRecord.Kind.done, fileID222, driveIndexEntry, 56));
                                int i4 = driveIndex2222.unsavedChanges + 1;
                                driveIndex2222.unsavedChanges = i4;
                                if (i4 >= 10) {
                                    driveIndex2222.save();
                                }
                                googleDriveManager.pendingPaths = CollectionsKt.plus(driveJob2.relativePath, (Collection) googleDriveManager.pendingPaths);
                                googleDriveManager.sessionAdded++;
                            } else {
                                try {
                                    file2.delete();
                                } catch (Throwable th) {
                                    ResultKt.createFailure(th);
                                }
                                driveIndex2222.failDownload(fileID222, true);
                                googleDriveManager.noteFailure(str2222, "The download was incomplete. Try again.");
                            }
                            googleDriveManager.networkFailuresInARow = 0;
                            googleDriveManager.publishIndex();
                        } else {
                            if (!(outcome instanceof Outcome.Failure)) {
                                throw new HttpException();
                            }
                            Exception exc2 = ((Outcome.Failure) outcome).error;
                            driveIndex2222.failDownload(fileID222, false);
                            int i5 = DriveError.$r8$clinit;
                            if (!Bitmaps.isCancellation(exc2)) {
                                Intrinsics.checkNotNull(coroutineContext);
                                if (JobKt.isActive(coroutineContext)) {
                                    if (exc2.equals(DriveError.SignInExpired.INSTANCE)) {
                                        List failures = googleDriveManager.getFailures();
                                        if (failures == null || !failures.isEmpty()) {
                                            Iterator it = failures.iterator();
                                            while (it.hasNext()) {
                                                if (Intrinsics.areEqual(((DriveFailure) it.next()).name, "Google Drive")) {
                                                    break;
                                                }
                                            }
                                        }
                                        int i6 = DriveError.$r8$clinit;
                                        googleDriveManager.noteFailure("Google Drive", Bitmaps.message(exc2));
                                    } else {
                                        googleDriveManager.noteFailure(str2222, Bitmaps.message(exc2));
                                        if ((exc2 instanceof IOException) || (exc2 instanceof DriveError.Network)) {
                                            int i7 = googleDriveManager.networkFailuresInARow + 1;
                                            googleDriveManager.networkFailuresInARow = i7;
                                            if (i7 >= 4) {
                                                ArrayDeque arrayDeque = googleDriveManager.queue;
                                                if (!arrayDeque.isEmpty()) {
                                                    int i8 = arrayDeque.size;
                                                    googleDriveManager.dropQueue();
                                                    googleDriveManager.noteFailure("Connection lost", i8 + " more song" + (i8 == 1 ? " was" : "s were") + " not downloaded. Try again when the connection is back.");
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    File file5 = googleDriveManager$run$1.L$2;
                    driveJob4 = googleDriveManager$run$1.L$1;
                    GoogleDriveManager googleDriveManager5 = googleDriveManager$run$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (CancellationException unused4) {
                    }
                    file = file5;
                    googleDriveManager3 = googleDriveManager5;
                }
                googleDriveManager$run$1.L$0 = googleDriveManager3;
                googleDriveManager$run$1.L$1 = driveJob4;
                googleDriveManager$run$1.L$2 = file;
                googleDriveManager$run$1.label = 2;
                obj = googleDriveManager3.attempt(driveJob4, file, googleDriveManager$run$1);
                if (obj != coroutineSingletons) {
                    return coroutineSingletons;
                }
                File file6 = file;
                driveJob2 = driveJob4;
                file2 = file6;
                outcome = (Outcome) obj;
                if (outcome instanceof Outcome.Failure) {
                }
                googleDriveManager = googleDriveManager3;
                googleDriveManager.activeJobs$delegate.setValue(MapsKt__MapsKt.minus(driveJob2.id, googleDriveManager.getActiveJobs()));
                Map activeBytes22222 = googleDriveManager.getActiveBytes();
                String fileID2222 = driveJob2.id;
                googleDriveManager.setActiveBytes(MapsKt__MapsKt.minus(fileID2222, activeBytes22222));
                ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState2222 = googleDriveManager.finishedCount$delegate;
                parcelableSnapshotMutableIntState2222.setIntValue(parcelableSnapshotMutableIntState2222.getIntValue() + 1);
                ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState2222 = googleDriveManager.bytesFinished$delegate;
                long longValue2222 = parcelableSnapshotMutableLongState2222.getLongValue();
                Long l32222 = driveJob2.expectedSize;
                parcelableSnapshotMutableLongState2222.setLongValue(longValue2222 + (l32222 != null ? l32222.longValue() : 0L));
                z = outcome instanceof Outcome.Success;
                DriveIndex driveIndex22222 = googleDriveManager.index;
                String str22222 = driveJob2.name;
                if (z) {
                }
                return Unit.INSTANCE;
            }
        }
        googleDriveManager$run$1 = new GoogleDriveManager$run$1(googleDriveManager3, continuationImpl);
        obj = googleDriveManager$run$1.result;
        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = googleDriveManager$run$1.label;
        CoroutineContext coroutineContext2 = googleDriveManager$run$1._context;
        if (i != 0) {
        }
        googleDriveManager$run$1.L$0 = googleDriveManager3;
        googleDriveManager$run$1.L$1 = driveJob4;
        googleDriveManager$run$1.L$2 = file;
        googleDriveManager$run$1.label = 2;
        obj = googleDriveManager3.attempt(driveJob4, file, googleDriveManager$run$1);
        if (obj != coroutineSingletons) {
        }
    }

    public final void setActiveBytes(Map map) {
        this.activeBytes$delegate.setValue(map);
    }

    public final void setSynced(DriveFolderRef folder, boolean z) {
        Intrinsics.checkNotNullParameter(folder, "folder");
        DriveFolderRef.Kind kind = DriveFolderRef.Kind.folder;
        DriveFolderRef.Kind kind2 = folder.kind;
        if (kind2 != kind) {
            return;
        }
        DriveIndex driveIndex = this.index;
        String folderID = folder.id;
        if (z) {
            driveIndex.getClass();
            if (kind2 != kind || driveIndex.isSynced(folderID)) {
                return;
            }
            driveIndex.syncedFolders = CollectionsKt.plus(new DriveSyncedFolder(folder.id, folder.name, folder.pathComponents, folder.getDisplayPath(), null), driveIndex.syncedFolders);
            driveIndex.save();
            publishIndex();
            prepareForNewAction();
            look(new GoogleDriveManager$startLooking$1(Dimension.listOf(folder), this, false, true, null));
            return;
        }
        driveIndex.getClass();
        Intrinsics.checkNotNullParameter(folderID, "folderID");
        if (driveIndex.isSynced(folderID)) {
            List list = driveIndex.syncedFolders;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!Intrinsics.areEqual(((DriveSyncedFolder) obj).id, folderID)) {
                    arrayList.add(obj);
                }
            }
            driveIndex.syncedFolders = arrayList;
            driveIndex.save();
            publishIndex();
        }
    }

    public final void settleIfDone() {
        updateActivity();
        if (this.runner == null && this.lookTasks.isEmpty() && !this.isFinishing) {
            this.isFinishing = true;
            updateActivity();
            this.finishJob = JobKt.launch$default(this.scope, null, null, new GoogleDriveManager$settleIfDone$1(this, null), 3);
        }
    }

    public final void startRunnerIfNeeded() {
        Object createFailure;
        if (this.queue.isEmpty()) {
            return;
        }
        if (this.runner != null) {
            addLanes();
            return;
        }
        this.platform.getClass();
        File driveDir = zaa.getDriveDir();
        try {
            driveDir.mkdirs();
            createFailure = Boolean.valueOf(driveDir.isDirectory());
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        Object obj = Boolean.FALSE;
        if (createFailure instanceof Result.Failure) {
            createFailure = obj;
        }
        ContextScope contextScope = this.scope;
        JobImpl jobImpl = new JobImpl((Job) contextScope.coroutineContext.get(Job.Key.$$INSTANCE));
        this.runner = jobImpl;
        JobKt.launch(contextScope, jobImpl, CoroutineStart.ATOMIC, new GoogleDriveManager$startRunnerIfNeeded$1(this, jobImpl, null));
        updateActivity();
    }

    public final void syncNow(boolean z, boolean z2) {
        if (!isConnected() || getSyncedFolders().isEmpty()) {
            return;
        }
        boolean z3 = getActivity() == Activity.idle;
        prepareForNewAction();
        if (z3) {
            this.quietSession = z2;
        }
        List<DriveSyncedFolder> syncedFolders = getSyncedFolders();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(syncedFolders, 10));
        for (DriveSyncedFolder driveSyncedFolder : syncedFolders) {
            driveSyncedFolder.getClass();
            arrayList.add(new DriveFolderRef(DriveFolderRef.Kind.folder, driveSyncedFolder.id, driveSyncedFolder.name, driveSyncedFolder.pathComponents));
        }
        look(new GoogleDriveManager$startLooking$1(arrayList, this, z, true, null));
    }

    public final void updateActivity() {
        JobImpl jobImpl = this.runner;
        Activity activity = Activity.idle;
        Activity activity2 = jobImpl != null ? Activity.downloading : !this.lookTasks.isEmpty() ? Activity.looking : this.isFinishing ? Activity.finishing : activity;
        if (activity2 != getActivity()) {
            this.activity$delegate.setValue(activity2);
        }
        AndroidDrivePlatform androidDrivePlatform = this.platform;
        if (activity2 == activity) {
            androidDrivePlatform.letSleep();
        } else {
            androidDrivePlatform.keepAwake();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object withDrive(Function1 function1, ContinuationImpl continuationImpl) {
        GoogleDriveManager$withDrive$1 googleDriveManager$withDrive$1;
        int i;
        try {
            if (continuationImpl instanceof GoogleDriveManager$withDrive$1) {
                googleDriveManager$withDrive$1 = (GoogleDriveManager$withDrive$1) continuationImpl;
                int i2 = googleDriveManager$withDrive$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    googleDriveManager$withDrive$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = googleDriveManager$withDrive$1.result;
                    Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    i = googleDriveManager$withDrive$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        int ordinal = getAuthState().ordinal();
                        if (ordinal != 3) {
                            if (ordinal != 4) {
                                throw DriveError.NotConnected.INSTANCE;
                            }
                            throw DriveError.SignInExpired.INSTANCE;
                        }
                        googleDriveManager$withDrive$1.L$0 = this;
                        googleDriveManager$withDrive$1.label = 1;
                        obj = function1.invoke(googleDriveManager$withDrive$1);
                        if (obj == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        this = googleDriveManager$withDrive$1.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    return obj;
                }
            }
            if (i != 0) {
            }
            return obj;
        } catch (DriveError.NotConnected e) {
            if (!this.signIn.isSignedIn()) {
                this.dropQueue();
                throw e;
            }
            GoogleDriveAuth googleDriveAuth = this.signIn;
            if (!googleDriveAuth.getNeedsSignIn()) {
                googleDriveAuth.accessToken = null;
                googleDriveAuth.accessExpiry = 0L;
                googleDriveAuth.rememberSignedIn(false);
                googleDriveAuth.rememberNeedsSignIn(true);
                googleDriveAuth.setErrorText(DriveError.SignInExpired.INSTANCE.getErrorDescription());
            }
            this.dropQueue();
            throw DriveError.SignInExpired.INSTANCE;
        } catch (DriveError.SignInExpired e2) {
            GoogleDriveAuth googleDriveAuth2 = this.signIn;
            if (!googleDriveAuth2.getNeedsSignIn()) {
                googleDriveAuth2.accessToken = null;
                googleDriveAuth2.accessExpiry = 0L;
                googleDriveAuth2.rememberSignedIn(false);
                googleDriveAuth2.rememberNeedsSignIn(true);
                googleDriveAuth2.setErrorText(DriveError.SignInExpired.INSTANCE.getErrorDescription());
            }
            this.dropQueue();
            throw e2;
        }
        googleDriveManager$withDrive$1 = new GoogleDriveManager$withDrive$1(this, continuationImpl);
        Object obj3 = googleDriveManager$withDrive$1.result;
        Object obj22 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = googleDriveManager$withDrive$1.label;
    }
}
