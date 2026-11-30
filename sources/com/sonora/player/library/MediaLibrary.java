package com.sonora.player.library;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableDoubleState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList;
import androidx.compose.runtime.snapshots.MutableSnapshot;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.media3.common.util.Util$$ExternalSyntheticLambda5;
import coil.decode.BitmapFactoryDecoder$$ExternalSyntheticLambda0;
import coil.disk.DiskLruCache$$ExternalSyntheticLambda0;
import coil.network.HttpException;
import coil.request.RequestService;
import coil.size.Dimension;
import coil.util.Bitmaps;
import coil.util.Collections;
import coil.util.Lifecycles;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.App$$ExternalSyntheticLambda0;
import com.sonora.player.App$$ExternalSyntheticLambda3;
import com.sonora.player.core.JsonStore;
import com.sonora.player.drive.DriveError;
import com.sonora.player.drive.DriveIndex;
import com.sonora.player.drive.GoogleDriveAuth$accessToken$2;
import com.sonora.player.drive.GoogleDriveManager;
import com.sonora.player.library.DuplicateFinder;
import com.sonora.player.library.FileRemover$Outcome;
import com.sonora.player.library.LibraryEnvironment;
import com.sonora.player.library.LibraryIndexer;
import com.sonora.player.library.MetadataReader;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.tags.ArtworkChange;
import com.sonora.player.tags.TagSet;
import com.sonora.player.tags.TagSet$$serializer;
import com.sonora.player.ui.dsp.DSPHomeViewKt$$ExternalSyntheticLambda21;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.collections.EmptySet;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.time.DurationKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonImpl;
import okio.Okio;
import okio.internal.ZipFilesKt$buildIndex$$inlined$sortedBy$1;

/* loaded from: classes.dex */
public final class MediaLibrary {
    public static final ExecutorService saveQueue;
    public final SnapshotStateList _albums;
    public final SnapshotStateList _artists;
    public final SnapshotStateList _genres;
    public final SnapshotStateList _playlists;
    public final SnapshotStateList _tracks;
    public final SnapshotStateList albums;
    public volatile Object albumsById;
    public final SnapshotStateList artists;
    public final ArtworkStore artwork;
    public final HashMap artworkOverrideMap;
    public int batchDepth;
    public volatile boolean cancelRequested;
    public GoogleDriveManager drive;
    public final ParcelableSnapshotMutableState duplicateMemory$delegate;
    public final ParcelableSnapshotMutableState duplicateQuestions$delegate;
    public final File duplicatesFile;
    public final LibraryEnvironment env;
    public final SnapshotStateList genres;
    public StandaloneCoroutine groupJob;
    public volatile Object hiddenIndex;
    public volatile List hiddenTracks;
    public final LibraryIndexer indexer;
    public final ParcelableSnapshotMutableState isScanning$delegate;
    public volatile Object keeperOfHidden;
    public IdentityHashMap keysOfLastLook;
    public final ParcelableSnapshotMutableState lastScanSkipped$delegate;
    public final ParcelableSnapshotMutableState mergedGroups$delegate;
    public App$$ExternalSyntheticLambda3 onLibraryWiped;
    public App$$ExternalSyntheticLambda0 onTracksEdited;
    public App$$ExternalSyntheticLambda3 onTracksForgotten;
    public App$$ExternalSyntheticLambda0 onTracksWillBeDeleted;
    public final File overridesFile;
    public final AtomicReference pendingDuplicates;
    public final AtomicReference pendingLibrary;
    public final AtomicReference pendingOverrides;
    public final SnapshotStateList playlists;
    public final ParcelableSnapshotMutableState recentlyPlayedIds$delegate;
    public boolean regroupWanted;
    public final ParcelableSnapshotMutableState roots$delegate;
    public StandaloneCoroutine saveJob;
    public final MutexImpl scanLock;
    public final ParcelableSnapshotMutableDoubleState scanProgress$delegate;
    public final ParcelableSnapshotMutableState scanStatus$delegate;
    public int scanToken;
    public final ContextScope scope;
    public final HashMap songKeyCache;
    public final File storeFile;
    public final HashMap tagOverrideMap;
    public volatile Object trackIndex;
    public final SnapshotStateList tracks;

    /* renamed from: com.sonora.player.library.MediaLibrary$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ Long $wait;
        public int label;
        public final /* synthetic */ MediaLibrary this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Long l, MediaLibrary mediaLibrary, Continuation continuation) {
            super(2, continuation);
            this.$wait = l;
            this.this$0 = mediaLibrary;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$wait, this.this$0, continuation);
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
                long longValue = this.$wait.longValue();
                this.label = 1;
                if (JobKt.delay(longValue, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            this.label = 2;
            if (this.this$0.startupMaintenance$app_release(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            return Unit.INSTANCE;
        }
    }

    public final class ImportFilesResult {
        public final int added;
        public final int failed;

        public ImportFilesResult(int i, int i2) {
            this.added = i;
            this.failed = i2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ImportFilesResult)) {
                return false;
            }
            ImportFilesResult importFilesResult = (ImportFilesResult) obj;
            return this.added == importFilesResult.added && this.failed == importFilesResult.failed;
        }

        public final int hashCode() {
            return Integer.hashCode(this.failed) + (Integer.hashCode(this.added) * 31);
        }

        public final String toString() {
            return "ImportFilesResult(added=" + this.added + ", failed=" + this.failed + ")";
        }
    }

    public final class OverrideSnapshot {
        public final Map artwork;
        public final Map tags;
        public static final Companion Companion = new Companion();
        public static final KSerializer[] $childSerializers = {new LinkedHashMapSerializer(TagSet$$serializer.INSTANCE), new LinkedHashMapSerializer(StringSerializer.INSTANCE)};

        public final class Companion {
            public final KSerializer serializer() {
                return MediaLibrary$OverrideSnapshot$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ OverrideSnapshot(int i, Map map, Map map2) {
            int i2 = i & 1;
            EmptyMap emptyMap = EmptyMap.INSTANCE;
            if (i2 == 0) {
                this.tags = emptyMap;
            } else {
                this.tags = map;
            }
            if ((i & 2) == 0) {
                this.artwork = emptyMap;
            } else {
                this.artwork = map2;
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OverrideSnapshot)) {
                return false;
            }
            OverrideSnapshot overrideSnapshot = (OverrideSnapshot) obj;
            return Intrinsics.areEqual(this.tags, overrideSnapshot.tags) && Intrinsics.areEqual(this.artwork, overrideSnapshot.artwork);
        }

        public final int hashCode() {
            return this.artwork.hashCode() + (this.tags.hashCode() * 31);
        }

        public final String toString() {
            return "OverrideSnapshot(tags=" + this.tags + ", artwork=" + this.artwork + ")";
        }

        public OverrideSnapshot(HashMap hashMap, HashMap hashMap2) {
            this.tags = hashMap;
            this.artwork = hashMap2;
        }
    }

    public final class SonoraFolderResult {
        public final int added;
        public final boolean reachable;
        public final int removed;
        public final int total;

        public /* synthetic */ SonoraFolderResult(int i, int i2) {
            this(0, 0, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0);
        }

        public static SonoraFolderResult copy$default(SonoraFolderResult sonoraFolderResult, int i, int i2, int i3) {
            if ((i3 & 1) != 0) {
                i = sonoraFolderResult.added;
            }
            if ((i3 & 2) != 0) {
                i2 = sonoraFolderResult.removed;
            }
            int i4 = sonoraFolderResult.total;
            boolean z = sonoraFolderResult.reachable;
            sonoraFolderResult.getClass();
            return new SonoraFolderResult(i, i2, i4, z);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SonoraFolderResult)) {
                return false;
            }
            SonoraFolderResult sonoraFolderResult = (SonoraFolderResult) obj;
            return this.added == sonoraFolderResult.added && this.removed == sonoraFolderResult.removed && this.total == sonoraFolderResult.total && this.reachable == sonoraFolderResult.reachable;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.reachable) + Transition$$ExternalSyntheticOutline0.m(this.total, Transition$$ExternalSyntheticOutline0.m(this.removed, Integer.hashCode(this.added) * 31, 31), 31);
        }

        public final String toString() {
            return "SonoraFolderResult(added=" + this.added + ", removed=" + this.removed + ", total=" + this.total + ", reachable=" + this.reachable + ")";
        }

        public SonoraFolderResult(int i, int i2, int i3, boolean z) {
            this.added = i;
            this.removed = i2;
            this.total = i3;
            this.reachable = z;
        }
    }

    public final class TagWriteJob {
        public final File file;
        public final String key;
        public final String name;
        public final TagSet tags;
        public final String trackId;

        public TagWriteJob(String trackId, String key, String str, File file, TagSet tags) {
            Intrinsics.checkNotNullParameter(trackId, "trackId");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(tags, "tags");
            this.trackId = trackId;
            this.key = key;
            this.name = str;
            this.file = file;
            this.tags = tags;
        }
    }

    static {
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new Util$$ExternalSyntheticLambda5(3));
        Intrinsics.checkNotNullExpressionValue(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
        saveQueue = newSingleThreadExecutor;
    }

    public MediaLibrary(Application application, AppSettings appSettings, ArtworkStore artworkStore) {
        boolean contains;
        int i = 6;
        Context applicationContext = application.getApplicationContext();
        applicationContext = applicationContext == null ? application : applicationContext;
        SynchronizedLazyImpl lazy = ResultKt.lazy(new BitmapFactoryDecoder$$ExternalSyntheticLambda0(i, applicationContext));
        File filesDir = applicationContext.getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
        App$$ExternalSyntheticLambda3 app$$ExternalSyntheticLambda3 = new App$$ExternalSyntheticLambda3(14);
        App$$ExternalSyntheticLambda3 app$$ExternalSyntheticLambda32 = new App$$ExternalSyntheticLambda3(15);
        DSPHomeViewKt$$ExternalSyntheticLambda21 dSPHomeViewKt$$ExternalSyntheticLambda21 = new DSPHomeViewKt$$ExternalSyntheticLambda21(appSettings, 4);
        DSPHomeViewKt$$ExternalSyntheticLambda21 dSPHomeViewKt$$ExternalSyntheticLambda212 = new DSPHomeViewKt$$ExternalSyntheticLambda21(appSettings, 5);
        DSPHomeViewKt$$ExternalSyntheticLambda21 dSPHomeViewKt$$ExternalSyntheticLambda213 = new DSPHomeViewKt$$ExternalSyntheticLambda21(appSettings, i);
        MetadataReader metadataReader = MetadataReader.INSTANCE;
        LibraryEnvironment$Companion$android$6 libraryEnvironment$Companion$android$6 = new LibraryEnvironment$Companion$android$6();
        LibraryEnvironment$Companion$$ExternalSyntheticLambda6 libraryEnvironment$Companion$$ExternalSyntheticLambda6 = new LibraryEnvironment$Companion$$ExternalSyntheticLambda6();
        RequestService requestService = new RequestService(lazy);
        DiskLruCache$$ExternalSyntheticLambda0 diskLruCache$$ExternalSyntheticLambda0 = new DiskLruCache$$ExternalSyntheticLambda0(7, applicationContext);
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        HandlerContext handlerContext = MainDispatcherLoader.dispatcher.immediate;
        this.env = new LibraryEnvironment(filesDir, app$$ExternalSyntheticLambda3, app$$ExternalSyntheticLambda32, dSPHomeViewKt$$ExternalSyntheticLambda21, dSPHomeViewKt$$ExternalSyntheticLambda212, dSPHomeViewKt$$ExternalSyntheticLambda213, libraryEnvironment$Companion$android$6, libraryEnvironment$Companion$$ExternalSyntheticLambda6, requestService, diskLruCache$$ExternalSyntheticLambda0, handlerContext, DefaultIoScheduler.INSTANCE, Dispatchers.Default);
        this.artwork = artworkStore;
        SnapshotStateList snapshotStateList = new SnapshotStateList();
        this._tracks = snapshotStateList;
        SnapshotStateList snapshotStateList2 = new SnapshotStateList();
        this._playlists = snapshotStateList2;
        SnapshotStateList snapshotStateList3 = new SnapshotStateList();
        this._albums = snapshotStateList3;
        SnapshotStateList snapshotStateList4 = new SnapshotStateList();
        this._artists = snapshotStateList4;
        SnapshotStateList snapshotStateList5 = new SnapshotStateList();
        this._genres = snapshotStateList5;
        this.tracks = snapshotStateList;
        this.playlists = snapshotStateList2;
        this.albums = snapshotStateList3;
        this.artists = snapshotStateList4;
        this.genres = snapshotStateList5;
        EmptyList emptyList = EmptyList.INSTANCE;
        NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
        this.roots$delegate = AnchoredGroupPath.mutableStateOf(emptyList, neverEqualPolicy);
        this.isScanning$delegate = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, neverEqualPolicy);
        this.scanProgress$delegate = AnchoredGroupPath.mutableDoubleStateOf(0.0d);
        this.scanStatus$delegate = AnchoredGroupPath.mutableStateOf("", neverEqualPolicy);
        this.lastScanSkipped$delegate = AnchoredGroupPath.mutableStateOf(emptyList, neverEqualPolicy);
        this.recentlyPlayedIds$delegate = AnchoredGroupPath.mutableStateOf(emptyList, neverEqualPolicy);
        this.duplicateQuestions$delegate = AnchoredGroupPath.mutableStateOf(emptyList, neverEqualPolicy);
        this.mergedGroups$delegate = AnchoredGroupPath.mutableStateOf(emptyList, neverEqualPolicy);
        this.duplicateMemory$delegate = AnchoredGroupPath.mutableStateOf(new DuplicateMemory(), neverEqualPolicy);
        this.hiddenTracks = emptyList;
        EmptyMap emptyMap = EmptyMap.INSTANCE;
        this.trackIndex = emptyMap;
        this.hiddenIndex = emptyMap;
        this.keeperOfHidden = emptyMap;
        this.songKeyCache = new HashMap();
        this.albumsById = emptyMap;
        this.indexer = new LibraryIndexer(libraryEnvironment$Companion$android$6, artworkStore);
        this.scope = JobKt.CoroutineScope(Lifecycles.plus(JobKt.SupervisorJob$default(), handlerContext));
        this.scanLock = MutexKt.Mutex$default();
        this.tagOverrideMap = new HashMap();
        this.artworkOverrideMap = new HashMap();
        this.keysOfLastLook = new IdentityHashMap();
        File file = new File(filesDir, "SonoraLibrary.json");
        this.storeFile = file;
        this.pendingLibrary = new AtomicReference(null);
        this.overridesFile = new File(filesDir, "SonoraTagOverrides.json");
        this.pendingOverrides = new AtomicReference(null);
        this.duplicatesFile = new File(filesDir, "SonoraDuplicates.json");
        this.pendingDuplicates = new AtomicReference(null);
        JsonImpl jsonImpl = JsonStore.json;
        LibrarySnapshot librarySnapshot = (LibrarySnapshot) JsonStore.load(file, LibrarySnapshot.Companion.serializer());
        if (librarySnapshot == null) {
            try {
                if (file.isFile() && file.length() > 0) {
                    FilesKt.copyTo$default(file, new File(file.getParentFile(), file.getName() + ".unreadable"));
                }
            } catch (Throwable th) {
                ResultKt.createFailure(th);
            }
            rebuildIndex();
        } else {
            setRoots(librarySnapshot.roots);
            replaceContents(snapshotStateList, librarySnapshot.tracks);
            replaceContents(snapshotStateList2, librarySnapshot.playlists);
            setRecentlyPlayedIds(librarySnapshot.recentlyPlayed);
            rebuildIndex();
        }
        JsonImpl jsonImpl2 = JsonStore.json;
        OverrideSnapshot overrideSnapshot = (OverrideSnapshot) JsonStore.load(this.overridesFile, OverrideSnapshot.Companion.serializer());
        if (overrideSnapshot != null) {
            HashMap hashMap = this.tagOverrideMap;
            hashMap.clear();
            hashMap.putAll(overrideSnapshot.tags);
            HashMap hashMap2 = this.artworkOverrideMap;
            hashMap2.clear();
            hashMap2.putAll(overrideSnapshot.artwork);
        }
        DuplicateSnapshot duplicateSnapshot = (DuplicateSnapshot) JsonStore.load(this.duplicatesFile, DuplicateSnapshot.Companion.serializer());
        if (duplicateSnapshot != null) {
            setDuplicateMemory(duplicateSnapshot.memory);
            List roots = getRoots();
            HashSet hashSet = new HashSet();
            Iterator it = roots.iterator();
            while (it.hasNext()) {
                hashSet.add(((FolderRoot) it.next()).id);
            }
            AbstractPersistentList abstractPersistentList = this._tracks.getReadable$runtime_release().list;
            HashSet hashSet2 = new HashSet();
            Iterator<E> it2 = abstractPersistentList.iterator();
            while (it2.hasNext()) {
                hashSet2.add(((Track) it2.next()).id);
            }
            List list = duplicateSnapshot.hidden;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                Track track = (Track) obj;
                if (hashSet2.contains(track.id)) {
                    contains = false;
                } else {
                    String str = track.rootId;
                    contains = str != null ? hashSet.contains(str) : true;
                }
                if (contains) {
                    arrayList.add(obj);
                }
            }
            this.hiddenTracks = arrayList;
            rebuildIndex();
        }
        regroup();
        Long l = this.env.startupDelayMillis;
        if (l != null) {
            JobKt.launch$default(this.scope, null, null, new AnonymousClass1(l, this, null), 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$addRootNow(MediaLibrary mediaLibrary, String str, ContinuationImpl continuationImpl) {
        MediaLibrary$addRootNow$1 mediaLibrary$addRootNow$1;
        int i;
        File file;
        Object withContext;
        Object createFailure;
        mediaLibrary.getClass();
        if (continuationImpl instanceof MediaLibrary$addRootNow$1) {
            mediaLibrary$addRootNow$1 = (MediaLibrary$addRootNow$1) continuationImpl;
            int i2 = mediaLibrary$addRootNow$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mediaLibrary$addRootNow$1.label = i2 - Integer.MIN_VALUE;
                Object obj = mediaLibrary$addRootNow$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = mediaLibrary$addRootNow$1.label;
                Unit unit = Unit.INSTANCE;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    file = new File(PathTextKt.standardizedPath(str));
                    if (!((Boolean) mediaLibrary.env.hasStorageAccess.invoke()).booleanValue()) {
                        mediaLibrary.setScanStatus("Sonora needs “All files access” to read that folder.");
                        return unit;
                    }
                    DefaultIoScheduler defaultIoScheduler = mediaLibrary.env.io;
                    MediaLibrary$addRootNow$reachable$1 mediaLibrary$addRootNow$reachable$1 = new MediaLibrary$addRootNow$reachable$1(file, null);
                    mediaLibrary$addRootNow$1.L$0 = mediaLibrary;
                    mediaLibrary$addRootNow$1.L$1 = file;
                    mediaLibrary$addRootNow$1.label = 1;
                    withContext = JobKt.withContext(defaultIoScheduler, mediaLibrary$addRootNow$reachable$1, mediaLibrary$addRootNow$1);
                    if (withContext == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        mediaLibrary = mediaLibrary$addRootNow$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        mediaLibrary.save();
                        return unit;
                    }
                    File file2 = mediaLibrary$addRootNow$1.L$1;
                    MediaLibrary mediaLibrary2 = mediaLibrary$addRootNow$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    file = file2;
                    mediaLibrary = mediaLibrary2;
                    withContext = obj;
                }
                if (((Boolean) withContext).booleanValue()) {
                    mediaLibrary.setScanStatus("Could not keep access to that folder.");
                } else {
                    List roots = mediaLibrary.getRoots();
                    if (roots == null || !roots.isEmpty()) {
                        Iterator it = roots.iterator();
                        while (it.hasNext()) {
                            if (samePath(mediaLibrary.folder((FolderRoot) it.next()), file)) {
                                mediaLibrary.setScanStatus("That folder is already in your library.");
                                break;
                            }
                        }
                    }
                    File file3 = (File) mediaLibrary.env.sonoraDir.invoke();
                    String str2 = samePath(file, file3) ? "" : samePath(file, new File(file3, "Google Drive")) ? "Google Drive" : null;
                    String path = file.getPath();
                    Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                    String standardizedPath = PathTextKt.standardizedPath(path);
                    try {
                        File externalStorageDirectory = Environment.getExternalStorageDirectory();
                        Intrinsics.checkNotNullExpressionValue(externalStorageDirectory, "getExternalStorageDirectory(...)");
                        String path2 = externalStorageDirectory.getPath();
                        Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
                        createFailure = PathTextKt.standardizedPath(path2);
                    } catch (Throwable th) {
                        createFailure = ResultKt.createFailure(th);
                    }
                    if (createFailure instanceof Result.Failure) {
                        createFailure = null;
                    }
                    String str3 = (String) createFailure;
                    if (str3 == null || !Intrinsics.areEqual(standardizedPath, str3)) {
                        String lastPathComponent = PathTextKt.lastPathComponent(standardizedPath);
                        if (lastPathComponent.length() != 0) {
                            standardizedPath = lastPathComponent;
                        }
                    } else {
                        standardizedPath = "Internal storage";
                    }
                    String path3 = file.getPath();
                    Intrinsics.checkNotNullExpressionValue(path3, "getPath(...)");
                    FolderRoot folderRoot = new FolderRoot(standardizedPath, path3, str2);
                    mediaLibrary.setRoots(CollectionsKt.plus(folderRoot, mediaLibrary.getRoots()));
                    mediaLibrary.adoptTracksInside(folderRoot);
                    mediaLibrary.cancelRequested = false;
                    String str4 = folderRoot.id;
                    mediaLibrary$addRootNow$1.L$0 = mediaLibrary;
                    mediaLibrary$addRootNow$1.L$1 = null;
                    mediaLibrary$addRootNow$1.label = 2;
                    if (mediaLibrary.rescan(str4, mediaLibrary$addRootNow$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    mediaLibrary.save();
                }
                return unit;
            }
        }
        mediaLibrary$addRootNow$1 = new MediaLibrary$addRootNow$1(mediaLibrary, continuationImpl);
        Object obj2 = mediaLibrary$addRootNow$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = mediaLibrary$addRootNow$1.label;
        Unit unit2 = Unit.INSTANCE;
        if (i != 0) {
        }
        if (((Boolean) withContext).booleanValue()) {
        }
        return unit2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x040f, code lost:
    
        r12 = r3.env.io;
        r13 = new com.sonora.player.library.MediaLibrary$applyTagEditNow$target$1(r3, r10, null);
        r4.L$0 = r3;
        r4.L$1 = r11;
        r4.L$2 = r9;
        r4.L$3 = r8;
        r4.L$4 = r7;
        r4.L$5 = r0;
        r4.L$6 = r5;
        r4.L$7 = r2;
        r4.L$8 = r6;
        r4.L$9 = r10;
        r4.Z$0 = r1;
        r4.label = 2;
        r12 = kotlinx.coroutines.JobKt.withContext(r12, r13, r4);
        r13 = r59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0438, code lost:
    
        if (r12 != r13) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x043d, code lost:
    
        r100 = r2;
        r2 = r1;
        r1 = r10;
        r10 = r11;
        r11 = r100;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x03f8 A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:13:0x004b, B:14:0x04d8, B:15:0x04df, B:17:0x04e5, B:19:0x04f3, B:21:0x04fe, B:24:0x051b, B:26:0x0530, B:28:0x0534, B:30:0x0538, B:32:0x0596, B:34:0x059a, B:37:0x05f8, B:38:0x05fd, B:44:0x0601, B:46:0x060b, B:47:0x060e, B:56:0x0444, B:58:0x044a, B:61:0x03f2, B:63:0x03f8, B:65:0x0405, B:68:0x040f, B:74:0x0487, B:76:0x0491, B:78:0x0499, B:79:0x04a5, B:83:0x0459, B:86:0x0474), top: B:7:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0491 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.sonora.player.library.MediaLibrary$applyTagEditNow$1, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x043d -> B:49:0x0444). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$applyTagEditNow(MediaLibrary mediaLibrary, List list, TagSet tagSet, ArtworkChange artworkChange, boolean z, ContinuationImpl continuationImpl) {
        MediaLibrary mediaLibrary2;
        int i;
        Ref$IntRef ref$IntRef;
        Ref$IntRef ref$IntRef2;
        ArrayList arrayList;
        List list2;
        boolean z2;
        MediaLibrary mediaLibrary3;
        TagSet tagSet2;
        String str;
        ArrayList arrayList2;
        Iterator it;
        CoroutineSingletons coroutineSingletons;
        ArrayList arrayList3;
        ArrayList arrayList4;
        HashSet hashSet;
        ArtworkChange artworkChange2;
        Iterator it2;
        MediaLibrary mediaLibrary4;
        MediaLibrary$applyTagEditNow$1 mediaLibrary$applyTagEditNow$1;
        boolean z3;
        CoroutineSingletons coroutineSingletons2;
        Iterator it3;
        ArrayList arrayList5;
        boolean z4;
        Track track;
        Track track2;
        Track copy$default;
        HashSet hashSet2;
        ArrayList arrayList6;
        Ref$IntRef ref$IntRef3;
        Ref$IntRef ref$IntRef4;
        ArrayList<TagWriteJob> arrayList7;
        TagEditResult applyTagEditNow$result;
        ArtworkChange artworkChange3 = artworkChange;
        mediaLibrary.getClass();
        try {
            if (continuationImpl instanceof MediaLibrary$applyTagEditNow$1) {
                MediaLibrary$applyTagEditNow$1 mediaLibrary$applyTagEditNow$12 = (MediaLibrary$applyTagEditNow$1) continuationImpl;
                int i2 = mediaLibrary$applyTagEditNow$12.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    mediaLibrary$applyTagEditNow$12.label = i2 - Integer.MIN_VALUE;
                    mediaLibrary2 = mediaLibrary$applyTagEditNow$12;
                    Object obj = mediaLibrary2.result;
                    CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    i = mediaLibrary2.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        ref$IntRef = new Ref$IntRef();
                        ref$IntRef2 = new Ref$IntRef();
                        arrayList = new ArrayList();
                        ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        Iterator it4 = list.iterator();
                        while (it4.hasNext()) {
                            String str2 = (String) it4.next();
                            String str3 = (String) mediaLibrary.keeperOfHidden.get(str2);
                            if (str3 != null) {
                                str2 = str3;
                            }
                            arrayList8.add(str2);
                        }
                        list2 = CollectionsKt.toList(CollectionsKt.toMutableSet(arrayList8));
                        if (list2.isEmpty() || (tagSet.isEmpty() && (artworkChange3 instanceof ArtworkChange.Keep))) {
                            return applyTagEditNow$result(ref$IntRef, ref$IntRef2, arrayList);
                        }
                        if (!(artworkChange3 instanceof ArtworkChange.Replace)) {
                            z2 = z;
                            mediaLibrary3 = mediaLibrary;
                            tagSet2 = tagSet;
                            str = null;
                            long currentTimeMillis = System.currentTimeMillis();
                            ArrayList arrayList9 = new ArrayList(mediaLibrary3._tracks.getReadable$runtime_release().list);
                            arrayList2 = new ArrayList();
                            it = list2.iterator();
                            MediaLibrary$applyTagEditNow$1 mediaLibrary$applyTagEditNow$13 = mediaLibrary2;
                            while (it.hasNext()) {
                                Integer liveIndex = mediaLibrary3.liveIndex((String) it.next());
                                if (liveIndex != null) {
                                    int intValue = liveIndex.intValue();
                                    MediaLibrary$applyTagEditNow$1 mediaLibrary$applyTagEditNow$14 = mediaLibrary$applyTagEditNow$13;
                                    if (intValue < 0 || intValue >= arrayList9.size()) {
                                        coroutineSingletons2 = coroutineSingletons3;
                                        it3 = it;
                                        arrayList5 = arrayList;
                                        z4 = z2;
                                    } else {
                                        Track track3 = (Track) arrayList9.get(intValue);
                                        Intrinsics.checkNotNull(track3);
                                        it3 = it;
                                        String tagOverrideKey = Okio.tagOverrideKey(track3);
                                        if (tagSet2.isEmpty()) {
                                            coroutineSingletons2 = coroutineSingletons3;
                                            arrayList5 = arrayList;
                                            z4 = z2;
                                            track = track3;
                                        } else {
                                            Track apply = Okio.apply(tagSet2, track3);
                                            HashMap hashMap = mediaLibrary3.tagOverrideMap;
                                            TagSet tagSet3 = (TagSet) hashMap.get(tagOverrideKey);
                                            if (tagSet3 == null) {
                                                tagSet3 = new TagSet(null, null, null, null, null, null, null, null, 4095);
                                            }
                                            coroutineSingletons2 = coroutineSingletons3;
                                            z4 = z2;
                                            TagSet tagSet4 = tagSet3;
                                            arrayList5 = arrayList;
                                            String str4 = tagSet2.title;
                                            if (str4 == null) {
                                                str4 = tagSet4.title;
                                            }
                                            String str5 = str4;
                                            String str6 = tagSet2.artist;
                                            if (str6 == null) {
                                                str6 = tagSet4.artist;
                                            }
                                            String str7 = str6;
                                            String str8 = tagSet2.albumArtist;
                                            if (str8 == null) {
                                                str8 = tagSet4.albumArtist;
                                            }
                                            String str9 = str8;
                                            String str10 = tagSet2.album;
                                            if (str10 == null) {
                                                str10 = tagSet4.album;
                                            }
                                            String str11 = str10;
                                            String str12 = tagSet2.genre;
                                            if (str12 == null) {
                                                str12 = tagSet4.genre;
                                            }
                                            String str13 = str12;
                                            String str14 = tagSet2.composer;
                                            if (str14 == null) {
                                                str14 = tagSet4.composer;
                                            }
                                            String str15 = str14;
                                            Integer num = tagSet2.year;
                                            if (num == null) {
                                                num = tagSet4.year;
                                            }
                                            Integer num2 = num;
                                            Integer num3 = tagSet2.trackNumber;
                                            if (num3 == null) {
                                                num3 = tagSet4.trackNumber;
                                            }
                                            Integer num4 = num3;
                                            Integer num5 = tagSet2.trackTotal;
                                            if (num5 == null) {
                                                num5 = tagSet4.trackTotal;
                                            }
                                            Integer num6 = num5;
                                            Integer num7 = tagSet2.discNumber;
                                            if (num7 == null) {
                                                num7 = tagSet4.discNumber;
                                            }
                                            Integer num8 = num7;
                                            String str16 = tagSet2.comment;
                                            if (str16 == null) {
                                                str16 = tagSet4.comment;
                                            }
                                            String str17 = str16;
                                            String str18 = tagSet2.lyrics;
                                            if (str18 == null) {
                                                str18 = tagSet4.lyrics;
                                            }
                                            hashMap.put(tagOverrideKey, new TagSet(str5, str7, str9, str11, str13, str15, num2, num4, num6, num8, str17, str18));
                                            track = apply;
                                        }
                                        if (!(artworkChange3 instanceof ArtworkChange.Keep)) {
                                            if (!(artworkChange3 instanceof ArtworkChange.Replace)) {
                                                if (!(artworkChange3 instanceof ArtworkChange.Remove)) {
                                                    throw new HttpException();
                                                }
                                                copy$default = Track.copy$default(track, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, 0, null, false, -1, 11);
                                                mediaLibrary3.artworkOverrideMap.put(tagOverrideKey, "");
                                            } else if (str != null) {
                                                copy$default = Track.copy$default(track, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, 0, str, false, -1, 11);
                                                mediaLibrary3.artworkOverrideMap.put(tagOverrideKey, str);
                                            }
                                            track2 = copy$default;
                                            Track copy$default2 = Track.copy$default(track2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, currentTimeMillis, 0, null, 0, null, false, -1073741825, 15);
                                            arrayList9.set(intValue, copy$default2);
                                            arrayList2.add(copy$default2);
                                        }
                                        track2 = track;
                                        Track copy$default22 = Track.copy$default(track2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, currentTimeMillis, 0, null, 0, null, false, -1073741825, 15);
                                        arrayList9.set(intValue, copy$default22);
                                        arrayList2.add(copy$default22);
                                    }
                                    it = it3;
                                    z2 = z4;
                                    arrayList = arrayList5;
                                    mediaLibrary$applyTagEditNow$13 = mediaLibrary$applyTagEditNow$14;
                                    coroutineSingletons3 = coroutineSingletons2;
                                }
                                mediaLibrary$applyTagEditNow$13 = mediaLibrary$applyTagEditNow$13;
                            }
                            MediaLibrary$applyTagEditNow$1 mediaLibrary$applyTagEditNow$15 = mediaLibrary$applyTagEditNow$13;
                            coroutineSingletons = coroutineSingletons3;
                            ArrayList arrayList10 = arrayList;
                            boolean z5 = z2;
                            if (arrayList2.isEmpty()) {
                                return applyTagEditNow$result(ref$IntRef, ref$IntRef2, arrayList10);
                            }
                            arrayList3 = arrayList10;
                            mediaLibrary3.batchDepth++;
                            try {
                                mediaLibrary3.assignTracks(arrayList9);
                                mediaLibrary3.rebuildIndex();
                                int i3 = mediaLibrary3.batchDepth - 1;
                                mediaLibrary3.batchDepth = i3;
                                if (i3 == 0 && mediaLibrary3.regroupWanted) {
                                    mediaLibrary3.regroupWanted = false;
                                    mediaLibrary3.regroup();
                                }
                                mediaLibrary3.saveOverrides();
                                mediaLibrary3.save();
                                HashSet hashSet3 = new HashSet();
                                Iterator it5 = arrayList2.iterator();
                                while (it5.hasNext()) {
                                    hashSet3.add(((Track) it5.next()).id);
                                }
                                try {
                                    App$$ExternalSyntheticLambda0 app$$ExternalSyntheticLambda0 = mediaLibrary3.onTracksEdited;
                                    if (app$$ExternalSyntheticLambda0 != null) {
                                        app$$ExternalSyntheticLambda0.invoke(hashSet3);
                                    }
                                    arrayList4 = new ArrayList();
                                    Iterator it6 = arrayList2.iterator();
                                    Intrinsics.checkNotNullExpressionValue(it6, "iterator(...)");
                                    hashSet = hashSet3;
                                    artworkChange2 = artworkChange3;
                                    it2 = it6;
                                    mediaLibrary4 = mediaLibrary3;
                                    mediaLibrary$applyTagEditNow$1 = mediaLibrary$applyTagEditNow$15;
                                    z3 = z5;
                                    while (true) {
                                        if (!it2.hasNext()) {
                                        }
                                        ref$IntRef2.element++;
                                        coroutineSingletons = r13;
                                    }
                                    return r13;
                                } catch (Throwable th) {
                                    th = th;
                                    mediaLibrary2 = mediaLibrary3;
                                    mediaLibrary2.reconcileDuplicates();
                                    mediaLibrary2.save();
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                int i4 = mediaLibrary3.batchDepth - 1;
                                mediaLibrary3.batchDepth = i4;
                                if (i4 == 0 && mediaLibrary3.regroupWanted) {
                                    mediaLibrary3.regroupWanted = false;
                                    mediaLibrary3.regroup();
                                }
                                throw th2;
                            }
                        }
                        String concat = "tag-edit|".concat(Lifecycles.newId());
                        DefaultIoScheduler defaultIoScheduler = mediaLibrary.env.io;
                        MediaLibrary$applyTagEditNow$2 mediaLibrary$applyTagEditNow$2 = new MediaLibrary$applyTagEditNow$2(mediaLibrary, artworkChange3, concat, null);
                        mediaLibrary2.L$0 = mediaLibrary;
                        mediaLibrary2.L$1 = tagSet;
                        mediaLibrary2.L$2 = ref$IntRef;
                        mediaLibrary2.L$3 = ref$IntRef2;
                        mediaLibrary2.L$4 = arrayList;
                        mediaLibrary2.L$5 = list2;
                        mediaLibrary2.L$6 = artworkChange3;
                        z2 = z;
                        mediaLibrary2.Z$0 = z2;
                        mediaLibrary2.label = 1;
                        Object withContext = JobKt.withContext(defaultIoScheduler, mediaLibrary$applyTagEditNow$2, mediaLibrary2);
                        if (withContext == coroutineSingletons3) {
                            return coroutineSingletons3;
                        }
                        mediaLibrary3 = mediaLibrary;
                        tagSet2 = tagSet;
                        obj = withContext;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                artworkChange2 = (ArtworkChange) mediaLibrary2.L$6;
                                arrayList7 = (ArrayList) mediaLibrary2.L$5;
                                hashSet2 = (HashSet) mediaLibrary2.L$4;
                                arrayList6 = (ArrayList) mediaLibrary2.L$3;
                                ref$IntRef3 = mediaLibrary2.L$2;
                                ref$IntRef4 = (Ref$IntRef) mediaLibrary2.L$1;
                                mediaLibrary4 = mediaLibrary2.L$0;
                                ResultKt.throwOnFailure(obj);
                                List list3 = (List) obj;
                                int i5 = 0;
                                for (TagWriteJob tagWriteJob : arrayList7) {
                                    int i6 = i5 + 1;
                                    String str19 = i5 < list3.size() ? (String) list3.get(i5) : "The write didn't finish.";
                                    if (str19 != null) {
                                        arrayList6.add(new Pair(tagWriteJob.name, str19 + " The changes are saved in Sonora's library."));
                                    } else {
                                        ref$IntRef4.element++;
                                        mediaLibrary4.tagOverrideMap.remove(tagWriteJob.key);
                                        Integer liveIndex2 = mediaLibrary4.liveIndex(tagWriteJob.trackId);
                                        if (liveIndex2 != null && !(artworkChange2 instanceof ArtworkChange.Keep)) {
                                            if (artworkChange2 instanceof ArtworkChange.Replace) {
                                                mediaLibrary4._tracks.set(liveIndex2.intValue(), Track.copy$default((Track) mediaLibrary4._tracks.get(liveIndex2.intValue()), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, 0, null, true, -1, 7));
                                            } else {
                                                if (!(artworkChange2 instanceof ArtworkChange.Remove)) {
                                                    throw new HttpException();
                                                }
                                                mediaLibrary4._tracks.set(liveIndex2.intValue(), Track.copy$default((Track) mediaLibrary4._tracks.get(liveIndex2.intValue()), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, 0, null, false, -1, 7));
                                            }
                                        }
                                    }
                                    i5 = i6;
                                }
                                mediaLibrary4.saveOverrides();
                                mediaLibrary4.save();
                                App$$ExternalSyntheticLambda0 app$$ExternalSyntheticLambda02 = mediaLibrary4.onTracksEdited;
                                if (app$$ExternalSyntheticLambda02 != null) {
                                    app$$ExternalSyntheticLambda02.invoke(hashSet2);
                                }
                                applyTagEditNow$result = applyTagEditNow$result(ref$IntRef4, ref$IntRef3, arrayList6);
                                mediaLibrary4.reconcileDuplicates();
                                mediaLibrary4.save();
                                return applyTagEditNow$result;
                            }
                            boolean z6 = mediaLibrary2.Z$0;
                            Track track4 = mediaLibrary2.L$9;
                            Iterator it7 = mediaLibrary2.L$8;
                            ArrayList arrayList11 = mediaLibrary2.L$7;
                            HashSet hashSet4 = (HashSet) mediaLibrary2.L$6;
                            ArtworkChange artworkChange4 = (ArtworkChange) mediaLibrary2.L$5;
                            ArrayList arrayList12 = (ArrayList) mediaLibrary2.L$4;
                            Ref$IntRef ref$IntRef5 = (Ref$IntRef) mediaLibrary2.L$3;
                            Ref$IntRef ref$IntRef6 = mediaLibrary2.L$2;
                            TagSet tagSet5 = (TagSet) mediaLibrary2.L$1;
                            MediaLibrary mediaLibrary5 = mediaLibrary2.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                it2 = it7;
                                TagSet tagSet6 = tagSet5;
                                hashSet = hashSet4;
                                ref$IntRef2 = ref$IntRef5;
                                Object withContext2 = obj;
                                boolean z7 = z6;
                                artworkChange2 = artworkChange4;
                                CoroutineSingletons coroutineSingletons4 = coroutineSingletons3;
                                mediaLibrary$applyTagEditNow$1 = mediaLibrary2;
                                mediaLibrary4 = mediaLibrary5;
                                ref$IntRef = ref$IntRef6;
                                arrayList3 = arrayList12;
                                File file = (File) withContext2;
                                if (file == null) {
                                    arrayList3.add(new Pair(track4.getFileName(), "Sonora can't reach this file right now. The changes are saved in Sonora's library."));
                                } else {
                                    String tagOverrideKey2 = Okio.tagOverrideKey(track4);
                                    String str20 = track4.id;
                                    String fileName = track4.getFileName();
                                    TagSet tagSet7 = (TagSet) mediaLibrary4.tagOverrideMap.get(tagOverrideKey2);
                                    arrayList11.add(new TagWriteJob(str20, tagOverrideKey2, fileName, file, tagSet7 == null ? tagSet6 : tagSet7));
                                }
                                z3 = z7;
                                arrayList4 = arrayList11;
                                coroutineSingletons = coroutineSingletons4;
                                tagSet2 = tagSet6;
                                while (true) {
                                    if (!it2.hasNext()) {
                                        Object next = it2.next();
                                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                        Track track5 = (Track) next;
                                        if (z3 && Okio.canWriteTags(track5)) {
                                            break;
                                        }
                                        CoroutineSingletons coroutineSingletons5 = coroutineSingletons;
                                        ref$IntRef2.element++;
                                        coroutineSingletons = coroutineSingletons5;
                                    } else {
                                        coroutineSingletons4 = coroutineSingletons;
                                        if (arrayList4.isEmpty()) {
                                            applyTagEditNow$result = applyTagEditNow$result(ref$IntRef, ref$IntRef2, arrayList3);
                                        } else {
                                            DefaultIoScheduler defaultIoScheduler2 = mediaLibrary4.env.io;
                                            MediaLibrary$applyTagEditNow$outcomes$1 mediaLibrary$applyTagEditNow$outcomes$1 = new MediaLibrary$applyTagEditNow$outcomes$1(arrayList4, mediaLibrary4, artworkChange2, null);
                                            mediaLibrary$applyTagEditNow$1.L$0 = mediaLibrary4;
                                            mediaLibrary$applyTagEditNow$1.L$1 = ref$IntRef;
                                            mediaLibrary$applyTagEditNow$1.L$2 = ref$IntRef2;
                                            mediaLibrary$applyTagEditNow$1.L$3 = arrayList3;
                                            mediaLibrary$applyTagEditNow$1.L$4 = hashSet;
                                            mediaLibrary$applyTagEditNow$1.L$5 = arrayList4;
                                            mediaLibrary$applyTagEditNow$1.L$6 = artworkChange2;
                                            mediaLibrary$applyTagEditNow$1.L$7 = null;
                                            mediaLibrary$applyTagEditNow$1.L$8 = null;
                                            mediaLibrary$applyTagEditNow$1.L$9 = null;
                                            mediaLibrary$applyTagEditNow$1.label = 3;
                                            Object withContext3 = JobKt.withContext(defaultIoScheduler2, mediaLibrary$applyTagEditNow$outcomes$1, mediaLibrary$applyTagEditNow$1);
                                            if (withContext3 != coroutineSingletons4) {
                                                hashSet2 = hashSet;
                                                arrayList6 = arrayList3;
                                                ref$IntRef3 = ref$IntRef2;
                                                ref$IntRef4 = ref$IntRef;
                                                ArrayList arrayList13 = arrayList4;
                                                obj = withContext3;
                                                arrayList7 = arrayList13;
                                            }
                                        }
                                    }
                                }
                                return coroutineSingletons4;
                            } catch (Throwable th3) {
                                th = th3;
                                mediaLibrary2 = mediaLibrary5;
                                mediaLibrary2.reconcileDuplicates();
                                mediaLibrary2.save();
                                throw th;
                            }
                        }
                        boolean z8 = mediaLibrary2.Z$0;
                        artworkChange3 = (ArtworkChange) mediaLibrary2.L$6;
                        list2 = (List) mediaLibrary2.L$5;
                        arrayList = (ArrayList) mediaLibrary2.L$4;
                        ref$IntRef2 = (Ref$IntRef) mediaLibrary2.L$3;
                        ref$IntRef = mediaLibrary2.L$2;
                        tagSet2 = (TagSet) mediaLibrary2.L$1;
                        mediaLibrary3 = mediaLibrary2.L$0;
                        ResultKt.throwOnFailure(obj);
                        z2 = z8;
                    }
                    str = (String) obj;
                    if (str == null) {
                        arrayList.add(new Pair("Cover", "The picture couldn't be read, so the cover was left as it was."));
                        artworkChange3 = ArtworkChange.Keep.INSTANCE;
                    }
                    long currentTimeMillis2 = System.currentTimeMillis();
                    ArrayList arrayList92 = new ArrayList(mediaLibrary3._tracks.getReadable$runtime_release().list);
                    arrayList2 = new ArrayList();
                    it = list2.iterator();
                    MediaLibrary$applyTagEditNow$1 mediaLibrary$applyTagEditNow$132 = mediaLibrary2;
                    while (it.hasNext()) {
                    }
                    MediaLibrary$applyTagEditNow$1 mediaLibrary$applyTagEditNow$152 = mediaLibrary$applyTagEditNow$132;
                    coroutineSingletons = coroutineSingletons3;
                    ArrayList arrayList102 = arrayList;
                    boolean z52 = z2;
                    if (arrayList2.isEmpty()) {
                    }
                }
            }
            if (i != 0) {
            }
            str = (String) obj;
            if (str == null) {
            }
            long currentTimeMillis22 = System.currentTimeMillis();
            ArrayList arrayList922 = new ArrayList(mediaLibrary3._tracks.getReadable$runtime_release().list);
            arrayList2 = new ArrayList();
            it = list2.iterator();
            MediaLibrary$applyTagEditNow$1 mediaLibrary$applyTagEditNow$1322 = mediaLibrary2;
            while (it.hasNext()) {
            }
            MediaLibrary$applyTagEditNow$1 mediaLibrary$applyTagEditNow$1522 = mediaLibrary$applyTagEditNow$1322;
            coroutineSingletons = coroutineSingletons3;
            ArrayList arrayList1022 = arrayList;
            boolean z522 = z2;
            if (arrayList2.isEmpty()) {
            }
        } catch (Throwable th4) {
            th = th4;
        }
        mediaLibrary2 = new MediaLibrary$applyTagEditNow$1(mediaLibrary, continuationImpl);
        Object obj2 = mediaLibrary2.result;
        CoroutineSingletons coroutineSingletons32 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = mediaLibrary2.label;
    }

    public static final Object access$deleteSongsNow(MediaLibrary mediaLibrary, List list, boolean z, Function2 function2, SuspendLambda suspendLambda) {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Iterator it2 = mediaLibrary.mergedCopies((String) it.next()).iterator();
            while (it2.hasNext()) {
                Track track = (Track) it2.next();
                if (hashSet.add(track.id)) {
                    arrayList.add(track);
                }
            }
        }
        return mediaLibrary.deleteTracksNow(arrayList, z, function2, suspendLambda);
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$importDocumentsFolderNow(MediaLibrary mediaLibrary, ContinuationImpl continuationImpl) {
        MediaLibrary$importDocumentsFolderNow$1 mediaLibrary$importDocumentsFolderNow$1;
        int i;
        HashSet hashSet;
        MediaLibrary mediaLibrary2;
        File file;
        List list;
        SonoraFolderResult sonoraFolderResult;
        String ensureAppFolderRoot;
        HashSet hashSet2;
        Ref$BooleanRef ref$BooleanRef;
        MediaLibrary mediaLibrary3;
        SonoraFolderResult sonoraFolderResult2;
        String str;
        HashSet hashSet3;
        Ref$BooleanRef ref$BooleanRef2;
        boolean z;
        ArrayList arrayList;
        Iterator it;
        mediaLibrary.getClass();
        if (continuationImpl instanceof MediaLibrary$importDocumentsFolderNow$1) {
            mediaLibrary$importDocumentsFolderNow$1 = (MediaLibrary$importDocumentsFolderNow$1) continuationImpl;
            int i2 = mediaLibrary$importDocumentsFolderNow$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mediaLibrary$importDocumentsFolderNow$1.label = i2 - Integer.MIN_VALUE;
                Object obj = mediaLibrary$importDocumentsFolderNow$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = mediaLibrary$importDocumentsFolderNow$1.label;
                int i3 = 7;
                int i4 = 0;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!((Boolean) mediaLibrary.env.hasStorageAccess.invoke()).booleanValue()) {
                        return new SonoraFolderResult(i4, i3);
                    }
                    File file2 = (File) mediaLibrary.env.sonoraDir.invoke();
                    FolderRoot appFolderRoot = mediaLibrary.appFolderRoot("");
                    if (appFolderRoot != null) {
                        hashSet = mediaLibrary.nestedFolders(appFolderRoot);
                    } else {
                        String absolutePath = file2.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        String standardizedPath = PathTextKt.standardizedPath(absolutePath);
                        HashSet hashSet4 = new HashSet();
                        hashSet4.add("Google Drive");
                        Iterator it2 = mediaLibrary.getRoots().iterator();
                        while (it2.hasNext()) {
                            String absolutePath2 = mediaLibrary.folder((FolderRoot) it2.next()).getAbsolutePath();
                            Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                            String standardizedPath2 = PathTextKt.standardizedPath(absolutePath2);
                            if (!Intrinsics.areEqual(standardizedPath2, standardizedPath) && PathTextKt.isPathInside(standardizedPath2, standardizedPath)) {
                                hashSet4.add(PathTextKt.relativePathOf(standardizedPath2, standardizedPath));
                            }
                        }
                        hashSet = hashSet4;
                    }
                    DefaultIoScheduler defaultIoScheduler = mediaLibrary.env.io;
                    MediaLibrary$importDocumentsFolderNow$found$1 mediaLibrary$importDocumentsFolderNow$found$1 = new MediaLibrary$importDocumentsFolderNow$found$1(file2, hashSet, null);
                    mediaLibrary$importDocumentsFolderNow$1.L$0 = mediaLibrary;
                    mediaLibrary$importDocumentsFolderNow$1.L$1 = file2;
                    mediaLibrary$importDocumentsFolderNow$1.label = 1;
                    Object withContext = JobKt.withContext(defaultIoScheduler, mediaLibrary$importDocumentsFolderNow$found$1, mediaLibrary$importDocumentsFolderNow$1);
                    if (withContext == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    mediaLibrary2 = mediaLibrary;
                    file = file2;
                    obj = withContext;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        sonoraFolderResult2 = mediaLibrary$importDocumentsFolderNow$1.L$4;
                        ref$BooleanRef2 = mediaLibrary$importDocumentsFolderNow$1.L$3;
                        hashSet3 = mediaLibrary$importDocumentsFolderNow$1.L$2;
                        str = (String) mediaLibrary$importDocumentsFolderNow$1.L$1;
                        mediaLibrary3 = mediaLibrary$importDocumentsFolderNow$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                        } catch (Throwable th) {
                            th = th;
                            z = false;
                            mediaLibrary3.setScanning(z);
                            mediaLibrary3.setScanStatus("");
                            throw th;
                        }
                        try {
                            SonoraFolderResult copy$default = SonoraFolderResult.copy$default(sonoraFolderResult2, ((Number) obj).intValue(), 0, 14);
                            mediaLibrary3.setScanning(false);
                            mediaLibrary3.setScanStatus("");
                            ref$BooleanRef = ref$BooleanRef2;
                            hashSet2 = hashSet3;
                            ensureAppFolderRoot = str;
                            sonoraFolderResult = copy$default;
                            mediaLibrary2 = mediaLibrary3;
                            ArrayList plus = CollectionsKt.plus((Collection) mediaLibrary2._tracks.getReadable$runtime_release().list, (Iterable) mediaLibrary2.hiddenTracks);
                            arrayList = new ArrayList();
                            it = plus.iterator();
                            while (it.hasNext()) {
                                Object next = it.next();
                                Track track = (Track) next;
                                if (Intrinsics.areEqual(track.rootId, ensureAppFolderRoot) && !hashSet2.contains(track.relativePath)) {
                                    arrayList.add(next);
                                }
                            }
                            if (arrayList.isEmpty()) {
                                SonoraFolderResult copy$default2 = SonoraFolderResult.copy$default(sonoraFolderResult, 0, arrayList.size(), 13);
                                mediaLibrary2.forget(arrayList);
                                return copy$default2;
                            }
                            if (ref$BooleanRef.element) {
                                mediaLibrary2.refreshTrackCounts();
                                mediaLibrary2.reconcileDuplicates();
                                mediaLibrary2.save();
                            }
                            return sonoraFolderResult;
                        } catch (Throwable th2) {
                            th = th2;
                            z = false;
                            mediaLibrary3.setScanning(z);
                            mediaLibrary3.setScanStatus("");
                            throw th;
                        }
                    }
                    file = (File) mediaLibrary$importDocumentsFolderNow$1.L$1;
                    mediaLibrary2 = mediaLibrary$importDocumentsFolderNow$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                list = (List) obj;
                if (list != null) {
                    return new SonoraFolderResult(i4, i3);
                }
                sonoraFolderResult = new SonoraFolderResult(list.size(), 11);
                FolderRoot appFolderRoot2 = mediaLibrary2.appFolderRoot("");
                if (appFolderRoot2 != null || !list.isEmpty()) {
                    if (appFolderRoot2 == null || (ensureAppFolderRoot = appFolderRoot2.id) == null) {
                        ensureAppFolderRoot = mediaLibrary2.ensureAppFolderRoot("", "Sonora Folder");
                    }
                    hashSet2 = CollectionsKt.toHashSet(list);
                    String absolutePath3 = file.getAbsolutePath();
                    ref$BooleanRef = new Ref$BooleanRef();
                    AbstractPersistentList<Track> abstractPersistentList = mediaLibrary2._tracks.getReadable$runtime_release().list;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(abstractPersistentList, 10));
                    for (Track track2 : abstractPersistentList) {
                        Track importDocumentsFolderNow$adopted$57 = importDocumentsFolderNow$adopted$57(absolutePath3, hashSet2, ensureAppFolderRoot, track2);
                        if (importDocumentsFolderNow$adopted$57 != null) {
                            ref$BooleanRef.element = true;
                            track2 = importDocumentsFolderNow$adopted$57;
                        }
                        arrayList2.add(track2);
                    }
                    List<Track> list2 = mediaLibrary2.hiddenTracks;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    for (Track track3 : list2) {
                        Track importDocumentsFolderNow$adopted$572 = importDocumentsFolderNow$adopted$57(absolutePath3, hashSet2, ensureAppFolderRoot, track3);
                        if (importDocumentsFolderNow$adopted$572 != null) {
                            ref$BooleanRef.element = true;
                            track3 = importDocumentsFolderNow$adopted$572;
                        }
                        arrayList3.add(track3);
                    }
                    if (ref$BooleanRef.element) {
                        mediaLibrary2.hiddenTracks = arrayList3;
                        mediaLibrary2.assignTracks(arrayList2);
                        mediaLibrary2.rebuildIndex();
                    }
                    ArrayList plus2 = CollectionsKt.plus((Collection) mediaLibrary2._tracks.getReadable$runtime_release().list, (Iterable) mediaLibrary2.hiddenTracks);
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it3 = plus2.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        if (Intrinsics.areEqual(((Track) next2).rootId, ensureAppFolderRoot)) {
                            arrayList4.add(next2);
                        }
                    }
                    HashSet hashSet5 = new HashSet();
                    Iterator it4 = arrayList4.iterator();
                    while (it4.hasNext()) {
                        hashSet5.add(((Track) it4.next()).relativePath);
                    }
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj2 : list) {
                        if (!hashSet5.contains((String) obj2)) {
                            arrayList5.add(obj2);
                        }
                    }
                    if (!arrayList5.isEmpty()) {
                        mediaLibrary2.setScanning(true);
                        mediaLibrary2.setScanProgress(0.0d);
                        mediaLibrary2.setScanStatus(arrayList5.size() == 1 ? "Reading 1 new song…" : Scale$$ExternalSyntheticOutline0.m(arrayList5.size(), "Reading ", " new songs…"));
                        try {
                            mediaLibrary$importDocumentsFolderNow$1.L$0 = mediaLibrary2;
                            mediaLibrary$importDocumentsFolderNow$1.L$1 = ensureAppFolderRoot;
                            mediaLibrary$importDocumentsFolderNow$1.L$2 = hashSet2;
                            mediaLibrary$importDocumentsFolderNow$1.L$3 = ref$BooleanRef;
                            mediaLibrary$importDocumentsFolderNow$1.L$4 = sonoraFolderResult;
                            mediaLibrary$importDocumentsFolderNow$1.label = 2;
                            obj = mediaLibrary2.indexFilesNow(ensureAppFolderRoot, arrayList5, mediaLibrary$importDocumentsFolderNow$1);
                            if (obj == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            mediaLibrary3 = mediaLibrary2;
                            sonoraFolderResult2 = sonoraFolderResult;
                            str = ensureAppFolderRoot;
                            hashSet3 = hashSet2;
                            ref$BooleanRef2 = ref$BooleanRef;
                            SonoraFolderResult copy$default3 = SonoraFolderResult.copy$default(sonoraFolderResult2, ((Number) obj).intValue(), 0, 14);
                            mediaLibrary3.setScanning(false);
                            mediaLibrary3.setScanStatus("");
                            ref$BooleanRef = ref$BooleanRef2;
                            hashSet2 = hashSet3;
                            ensureAppFolderRoot = str;
                            sonoraFolderResult = copy$default3;
                            mediaLibrary2 = mediaLibrary3;
                        } catch (Throwable th3) {
                            th = th3;
                            mediaLibrary3 = mediaLibrary2;
                            z = false;
                            mediaLibrary3.setScanning(z);
                            mediaLibrary3.setScanStatus("");
                            throw th;
                        }
                    }
                    ArrayList plus3 = CollectionsKt.plus((Collection) mediaLibrary2._tracks.getReadable$runtime_release().list, (Iterable) mediaLibrary2.hiddenTracks);
                    arrayList = new ArrayList();
                    it = plus3.iterator();
                    while (it.hasNext()) {
                    }
                    if (arrayList.isEmpty()) {
                    }
                }
                return sonoraFolderResult;
            }
        }
        mediaLibrary$importDocumentsFolderNow$1 = new MediaLibrary$importDocumentsFolderNow$1(mediaLibrary, continuationImpl);
        Object obj3 = mediaLibrary$importDocumentsFolderNow$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = mediaLibrary$importDocumentsFolderNow$1.label;
        int i32 = 7;
        int i42 = 0;
        if (i != 0) {
        }
        list = (List) obj3;
        if (list != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:163:0x0366, code lost:
    
        r58 = r0;
        r10 = r1;
        r12 = r2;
        r59 = r3;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0256 A[Catch: all -> 0x0188, TryCatch #2 {all -> 0x0188, blocks: (B:20:0x03c1, B:22:0x03c7, B:28:0x040f, B:29:0x0412, B:42:0x0297, B:50:0x0307, B:57:0x00f6, B:59:0x00fc, B:61:0x0116, B:65:0x0129, B:67:0x0139, B:69:0x0144, B:73:0x0175, B:80:0x01ad, B:89:0x0206, B:91:0x020c, B:93:0x0214, B:94:0x021c, B:96:0x0229, B:100:0x0252, B:102:0x0256, B:103:0x0261, B:105:0x0267, B:120:0x0392, B:125:0x03a5, B:127:0x03ac, B:129:0x03b0, B:130:0x03b6, B:133:0x0428, B:135:0x0430, B:137:0x0434, B:138:0x043a, B:189:0x00e6, B:122:0x0398, B:124:0x039f, B:131:0x03a2), top: B:188:0x00e6, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0261 A[Catch: all -> 0x0188, TryCatch #2 {all -> 0x0188, blocks: (B:20:0x03c1, B:22:0x03c7, B:28:0x040f, B:29:0x0412, B:42:0x0297, B:50:0x0307, B:57:0x00f6, B:59:0x00fc, B:61:0x0116, B:65:0x0129, B:67:0x0139, B:69:0x0144, B:73:0x0175, B:80:0x01ad, B:89:0x0206, B:91:0x020c, B:93:0x0214, B:94:0x021c, B:96:0x0229, B:100:0x0252, B:102:0x0256, B:103:0x0261, B:105:0x0267, B:120:0x0392, B:125:0x03a5, B:127:0x03ac, B:129:0x03b0, B:130:0x03b6, B:133:0x0428, B:135:0x0430, B:137:0x0434, B:138:0x043a, B:189:0x00e6, B:122:0x0398, B:124:0x039f, B:131:0x03a2), top: B:188:0x00e6, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x039f A[Catch: all -> 0x0427, TryCatch #1 {all -> 0x0427, blocks: (B:122:0x0398, B:124:0x039f, B:131:0x03a2), top: B:121:0x0398, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03ac A[Catch: all -> 0x0188, TryCatch #2 {all -> 0x0188, blocks: (B:20:0x03c1, B:22:0x03c7, B:28:0x040f, B:29:0x0412, B:42:0x0297, B:50:0x0307, B:57:0x00f6, B:59:0x00fc, B:61:0x0116, B:65:0x0129, B:67:0x0139, B:69:0x0144, B:73:0x0175, B:80:0x01ad, B:89:0x0206, B:91:0x020c, B:93:0x0214, B:94:0x021c, B:96:0x0229, B:100:0x0252, B:102:0x0256, B:103:0x0261, B:105:0x0267, B:120:0x0392, B:125:0x03a5, B:127:0x03ac, B:129:0x03b0, B:130:0x03b6, B:133:0x0428, B:135:0x0430, B:137:0x0434, B:138:0x043a, B:189:0x00e6, B:122:0x0398, B:124:0x039f, B:131:0x03a2), top: B:188:0x00e6, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03a2 A[Catch: all -> 0x0427, TRY_LEAVE, TryCatch #1 {all -> 0x0427, blocks: (B:122:0x0398, B:124:0x039f, B:131:0x03a2), top: B:121:0x0398, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x031f A[Catch: all -> 0x0362, TRY_LEAVE, TryCatch #0 {all -> 0x0362, blocks: (B:45:0x02f9, B:141:0x0315, B:142:0x0319, B:144:0x031f, B:148:0x032d, B:150:0x0333), top: B:44:0x02f9 }] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x03c7 A[Catch: all -> 0x0188, TRY_LEAVE, TryCatch #2 {all -> 0x0188, blocks: (B:20:0x03c1, B:22:0x03c7, B:28:0x040f, B:29:0x0412, B:42:0x0297, B:50:0x0307, B:57:0x00f6, B:59:0x00fc, B:61:0x0116, B:65:0x0129, B:67:0x0139, B:69:0x0144, B:73:0x0175, B:80:0x01ad, B:89:0x0206, B:91:0x020c, B:93:0x0214, B:94:0x021c, B:96:0x0229, B:100:0x0252, B:102:0x0256, B:103:0x0261, B:105:0x0267, B:120:0x0392, B:125:0x03a5, B:127:0x03ac, B:129:0x03b0, B:130:0x03b6, B:133:0x0428, B:135:0x0430, B:137:0x0434, B:138:0x043a, B:189:0x00e6, B:122:0x0398, B:124:0x039f, B:131:0x03a2), top: B:188:0x00e6, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0307 A[Catch: all -> 0x0188, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0188, blocks: (B:20:0x03c1, B:22:0x03c7, B:28:0x040f, B:29:0x0412, B:42:0x0297, B:50:0x0307, B:57:0x00f6, B:59:0x00fc, B:61:0x0116, B:65:0x0129, B:67:0x0139, B:69:0x0144, B:73:0x0175, B:80:0x01ad, B:89:0x0206, B:91:0x020c, B:93:0x0214, B:94:0x021c, B:96:0x0229, B:100:0x0252, B:102:0x0256, B:103:0x0261, B:105:0x0267, B:120:0x0392, B:125:0x03a5, B:127:0x03ac, B:129:0x03b0, B:130:0x03b6, B:133:0x0428, B:135:0x0430, B:137:0x0434, B:138:0x043a, B:189:0x00e6, B:122:0x0398, B:124:0x039f, B:131:0x03a2), top: B:188:0x00e6, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00fc A[Catch: all -> 0x0188, TRY_LEAVE, TryCatch #2 {all -> 0x0188, blocks: (B:20:0x03c1, B:22:0x03c7, B:28:0x040f, B:29:0x0412, B:42:0x0297, B:50:0x0307, B:57:0x00f6, B:59:0x00fc, B:61:0x0116, B:65:0x0129, B:67:0x0139, B:69:0x0144, B:73:0x0175, B:80:0x01ad, B:89:0x0206, B:91:0x020c, B:93:0x0214, B:94:0x021c, B:96:0x0229, B:100:0x0252, B:102:0x0256, B:103:0x0261, B:105:0x0267, B:120:0x0392, B:125:0x03a5, B:127:0x03ac, B:129:0x03b0, B:130:0x03b6, B:133:0x0428, B:135:0x0430, B:137:0x0434, B:138:0x043a, B:189:0x00e6, B:122:0x0398, B:124:0x039f, B:131:0x03a2), top: B:188:0x00e6, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x020c A[Catch: all -> 0x0188, TryCatch #2 {all -> 0x0188, blocks: (B:20:0x03c1, B:22:0x03c7, B:28:0x040f, B:29:0x0412, B:42:0x0297, B:50:0x0307, B:57:0x00f6, B:59:0x00fc, B:61:0x0116, B:65:0x0129, B:67:0x0139, B:69:0x0144, B:73:0x0175, B:80:0x01ad, B:89:0x0206, B:91:0x020c, B:93:0x0214, B:94:0x021c, B:96:0x0229, B:100:0x0252, B:102:0x0256, B:103:0x0261, B:105:0x0267, B:120:0x0392, B:125:0x03a5, B:127:0x03ac, B:129:0x03b0, B:130:0x03b6, B:133:0x0428, B:135:0x0430, B:137:0x0434, B:138:0x043a, B:189:0x00e6, B:122:0x0398, B:124:0x039f, B:131:0x03a2), top: B:188:0x00e6, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0229 A[Catch: all -> 0x0188, TryCatch #2 {all -> 0x0188, blocks: (B:20:0x03c1, B:22:0x03c7, B:28:0x040f, B:29:0x0412, B:42:0x0297, B:50:0x0307, B:57:0x00f6, B:59:0x00fc, B:61:0x0116, B:65:0x0129, B:67:0x0139, B:69:0x0144, B:73:0x0175, B:80:0x01ad, B:89:0x0206, B:91:0x020c, B:93:0x0214, B:94:0x021c, B:96:0x0229, B:100:0x0252, B:102:0x0256, B:103:0x0261, B:105:0x0267, B:120:0x0392, B:125:0x03a5, B:127:0x03ac, B:129:0x03b0, B:130:0x03b6, B:133:0x0428, B:135:0x0430, B:137:0x0434, B:138:0x043a, B:189:0x00e6, B:122:0x0398, B:124:0x039f, B:131:0x03a2), top: B:188:0x00e6, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x0290 -> B:42:0x0297). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x02f1 -> B:44:0x02f9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x03f4 -> B:17:0x03fc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x01f1 -> B:56:0x00f6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:99:0x0256 -> B:56:0x00f6). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$importSourcesNow(MediaLibrary mediaLibrary, List list, ContinuationImpl continuationImpl) {
        MediaLibrary$importSourcesNow$1 mediaLibrary$importSourcesNow$1;
        int i;
        LinkedHashMap linkedHashMap;
        Iterator it;
        int i2;
        int i3;
        int i4;
        List list2;
        MediaLibrary$importSourcesNow$1 mediaLibrary$importSourcesNow$12;
        LibraryEnvironment.ImportSource importSource;
        boolean z;
        File file;
        List list3;
        boolean z2;
        int i5;
        int i6;
        int i7;
        int i8;
        MetadataReader.FileInfo fileInfo;
        Track track;
        List list4;
        int i9;
        File file2;
        Pair rootContaining;
        File file3;
        MediaLibrary mediaLibrary2;
        List list5;
        LinkedHashMap linkedHashMap2;
        Iterator it2;
        int i10;
        int i11;
        int i12;
        int i13;
        Iterator it3;
        int i14;
        MediaLibrary$importSourcesNow$1 mediaLibrary$importSourcesNow$13;
        SnapshotStateList snapshotStateList;
        List list6;
        MediaLibrary mediaLibrary3;
        int i15;
        MediaLibrary$importSourcesNow$1 mediaLibrary$importSourcesNow$14;
        MediaLibrary mediaLibrary4 = mediaLibrary;
        int i16 = 1;
        mediaLibrary.getClass();
        try {
            try {
                if (continuationImpl instanceof MediaLibrary$importSourcesNow$1) {
                    mediaLibrary$importSourcesNow$1 = (MediaLibrary$importSourcesNow$1) continuationImpl;
                    int i17 = mediaLibrary$importSourcesNow$1.label;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        mediaLibrary$importSourcesNow$1.label = i17 - Integer.MIN_VALUE;
                        Object obj = mediaLibrary$importSourcesNow$1.result;
                        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                        i = mediaLibrary$importSourcesNow$1.label;
                        ?? r10 = 4;
                        Continuation continuation = null;
                        if (i != 0) {
                            ResultKt.throwOnFailure(obj);
                            mediaLibrary4.setScanning(true);
                            try {
                                linkedHashMap = new LinkedHashMap();
                                it = list.iterator();
                                i2 = 0;
                                i3 = 0;
                                i4 = 0;
                                list2 = list;
                                while (it.hasNext()) {
                                }
                                MediaLibrary$importSourcesNow$1 mediaLibrary$importSourcesNow$15 = mediaLibrary$importSourcesNow$1;
                                mediaLibrary4.batchDepth++;
                                mediaLibrary4.rebuildIndex();
                                if (mediaLibrary4.batchDepth > 0) {
                                }
                                i13 = mediaLibrary4.batchDepth - 1;
                                mediaLibrary4.batchDepth = i13;
                                if (i13 == 0) {
                                }
                                it3 = linkedHashMap.entrySet().iterator();
                                i14 = i4;
                                mediaLibrary$importSourcesNow$13 = mediaLibrary$importSourcesNow$15;
                                if (it3.hasNext()) {
                                }
                                return obj2;
                            } catch (Throwable th) {
                                th = th;
                                mediaLibrary4.setScanning(false);
                                mediaLibrary4.setScanProgress(0.0d);
                                mediaLibrary4.setScanStatus("");
                                throw th;
                            }
                        }
                        if (i == 1) {
                            boolean z3 = mediaLibrary$importSourcesNow$1.Z$0;
                            i2 = mediaLibrary$importSourcesNow$1.I$2;
                            i6 = mediaLibrary$importSourcesNow$1.I$1;
                            i5 = mediaLibrary$importSourcesNow$1.I$0;
                            file = mediaLibrary$importSourcesNow$1.L$5;
                            importSource = (LibraryEnvironment.ImportSource) mediaLibrary$importSourcesNow$1.L$4;
                            it = mediaLibrary$importSourcesNow$1.L$3;
                            linkedHashMap = mediaLibrary$importSourcesNow$1.L$2;
                            list3 = (List) mediaLibrary$importSourcesNow$1.L$1;
                            MediaLibrary mediaLibrary5 = mediaLibrary$importSourcesNow$1.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                MediaLibrary$importSourcesNow$1 mediaLibrary$importSourcesNow$16 = mediaLibrary$importSourcesNow$1;
                                z = z3;
                                mediaLibrary4 = mediaLibrary5;
                                mediaLibrary$importSourcesNow$12 = mediaLibrary$importSourcesNow$16;
                                if (((Boolean) obj).booleanValue()) {
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                mediaLibrary4 = mediaLibrary5;
                                mediaLibrary4.setScanning(false);
                                mediaLibrary4.setScanProgress(0.0d);
                                mediaLibrary4.setScanStatus("");
                                throw th;
                            }
                        } else if (i == 2) {
                            i12 = mediaLibrary$importSourcesNow$1.I$2;
                            i11 = mediaLibrary$importSourcesNow$1.I$1;
                            i10 = mediaLibrary$importSourcesNow$1.I$0;
                            it2 = mediaLibrary$importSourcesNow$1.L$3;
                            linkedHashMap2 = mediaLibrary$importSourcesNow$1.L$2;
                            list5 = (List) mediaLibrary$importSourcesNow$1.L$1;
                            mediaLibrary2 = mediaLibrary$importSourcesNow$1.L$0;
                            ResultKt.throwOnFailure(obj);
                            mediaLibrary$importSourcesNow$12 = mediaLibrary$importSourcesNow$1;
                            file3 = (File) obj;
                            linkedHashMap = linkedHashMap2;
                            list2 = list5;
                            int i18 = i11;
                            i2 = i12;
                            mediaLibrary4 = mediaLibrary2;
                            it = it2;
                            i5 = i10;
                            i6 = i18;
                            if (file3 == null) {
                            }
                        } else if (i == 3) {
                            int i19 = mediaLibrary$importSourcesNow$1.I$2;
                            i7 = mediaLibrary$importSourcesNow$1.I$1;
                            i3 = mediaLibrary$importSourcesNow$1.I$0;
                            Iterator it4 = mediaLibrary$importSourcesNow$1.L$3;
                            LinkedHashMap linkedHashMap3 = mediaLibrary$importSourcesNow$1.L$2;
                            List list7 = (List) mediaLibrary$importSourcesNow$1.L$1;
                            MediaLibrary mediaLibrary6 = mediaLibrary$importSourcesNow$1.L$0;
                            ResultKt.throwOnFailure(obj);
                            i8 = i19;
                            linkedHashMap = linkedHashMap3;
                            mediaLibrary4 = mediaLibrary6;
                            it = it4;
                            mediaLibrary$importSourcesNow$12 = mediaLibrary$importSourcesNow$1;
                            list3 = list7;
                            fileInfo = (MetadataReader.FileInfo) obj;
                            if (fileInfo != null) {
                            }
                        } else {
                            if (i != 4) {
                                if (i != 5) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                int i20 = mediaLibrary$importSourcesNow$1.I$1;
                                int i21 = mediaLibrary$importSourcesNow$1.I$0;
                                Iterator it5 = (Iterator) mediaLibrary$importSourcesNow$1.L$1;
                                MediaLibrary mediaLibrary7 = mediaLibrary$importSourcesNow$1.L$0;
                                ResultKt.throwOnFailure(obj);
                                Iterator it6 = it5;
                                MediaLibrary$importSourcesNow$1 mediaLibrary$importSourcesNow$17 = mediaLibrary$importSourcesNow$1;
                                int i22 = i21;
                                MediaLibrary mediaLibrary8 = mediaLibrary7;
                                try {
                                    int intValue = ((Number) obj).intValue() + i20;
                                    mediaLibrary4 = mediaLibrary8;
                                    i14 = i22;
                                    mediaLibrary$importSourcesNow$13 = mediaLibrary$importSourcesNow$17;
                                    it3 = it6;
                                    i3 = intValue;
                                    if (it3.hasNext()) {
                                        Map.Entry entry = (Map.Entry) it3.next();
                                        String str = (String) entry.getKey();
                                        List list8 = (List) entry.getValue();
                                        mediaLibrary$importSourcesNow$13.L$0 = mediaLibrary4;
                                        mediaLibrary$importSourcesNow$13.L$1 = it3;
                                        mediaLibrary$importSourcesNow$13.L$2 = null;
                                        mediaLibrary$importSourcesNow$13.L$3 = null;
                                        mediaLibrary$importSourcesNow$13.L$4 = null;
                                        mediaLibrary$importSourcesNow$13.L$5 = null;
                                        mediaLibrary$importSourcesNow$13.I$0 = i14;
                                        mediaLibrary$importSourcesNow$13.I$1 = i3;
                                        mediaLibrary$importSourcesNow$13.label = 5;
                                        obj = mediaLibrary4.indexFilesNow(str, list8, mediaLibrary$importSourcesNow$13);
                                        if (obj != obj2) {
                                            int i23 = i14;
                                            mediaLibrary8 = mediaLibrary4;
                                            i20 = i3;
                                            it6 = it3;
                                            mediaLibrary$importSourcesNow$17 = mediaLibrary$importSourcesNow$13;
                                            i22 = i23;
                                            int intValue2 = ((Number) obj).intValue() + i20;
                                            mediaLibrary4 = mediaLibrary8;
                                            i14 = i22;
                                            mediaLibrary$importSourcesNow$13 = mediaLibrary$importSourcesNow$17;
                                            it3 = it6;
                                            i3 = intValue2;
                                            if (it3.hasNext()) {
                                                if (i3 > 0) {
                                                    mediaLibrary4.reconcileDuplicates();
                                                }
                                                mediaLibrary4.save();
                                                obj2 = new ImportFilesResult(i3, i14);
                                                mediaLibrary4.setScanning(false);
                                                mediaLibrary4.setScanProgress(0.0d);
                                                mediaLibrary4.setScanStatus("");
                                            }
                                        }
                                    }
                                    return obj2;
                                } catch (Throwable th3) {
                                    th = th3;
                                    mediaLibrary4 = mediaLibrary8;
                                    mediaLibrary4.setScanning(false);
                                    mediaLibrary4.setScanProgress(0.0d);
                                    mediaLibrary4.setScanStatus("");
                                    throw th;
                                }
                            }
                            int i24 = mediaLibrary$importSourcesNow$1.I$2;
                            i7 = mediaLibrary$importSourcesNow$1.I$1;
                            int i25 = mediaLibrary$importSourcesNow$1.I$0;
                            Track track2 = (Track) mediaLibrary$importSourcesNow$1.L$4;
                            Iterator it7 = mediaLibrary$importSourcesNow$1.L$3;
                            LinkedHashMap linkedHashMap4 = mediaLibrary$importSourcesNow$1.L$2;
                            List list9 = (List) mediaLibrary$importSourcesNow$1.L$1;
                            MediaLibrary mediaLibrary9 = mediaLibrary$importSourcesNow$1.L$0;
                            ResultKt.throwOnFailure(obj);
                            i8 = i24;
                            Track track3 = track2;
                            mediaLibrary4 = mediaLibrary9;
                            try {
                                try {
                                    Track applyOverrides = mediaLibrary4.applyOverrides(track);
                                    AbstractPersistentList<Track> abstractPersistentList = snapshotStateList.getReadable$runtime_release().list;
                                    try {
                                        if (abstractPersistentList != null || !abstractPersistentList.isEmpty()) {
                                            for (Track track4 : abstractPersistentList) {
                                                if (track4.rootId == null) {
                                                    if (Intrinsics.areEqual(track4.path, applyOverrides.path)) {
                                                        break;
                                                    }
                                                    if (track4.getFileName().equals(applyOverrides.getFileName())) {
                                                        list6 = list4;
                                                        mediaLibrary3 = mediaLibrary4;
                                                        double d = track4.duration;
                                                        i15 = i9;
                                                        mediaLibrary$importSourcesNow$14 = mediaLibrary$importSourcesNow$1;
                                                        if (Math.abs(d - applyOverrides.duration) < 0.5d) {
                                                            break;
                                                        }
                                                        list4 = list6;
                                                        mediaLibrary$importSourcesNow$1 = mediaLibrary$importSourcesNow$14;
                                                        mediaLibrary4 = mediaLibrary3;
                                                        i9 = i15;
                                                    }
                                                    list2 = list6;
                                                    mediaLibrary$importSourcesNow$1 = mediaLibrary$importSourcesNow$14;
                                                    mediaLibrary4 = mediaLibrary3;
                                                    i4 = i15;
                                                    i16 = 1;
                                                    continuation = null;
                                                    while (it.hasNext()) {
                                                        int i26 = i2 + 1;
                                                        importSource = (LibraryEnvironment.ImportSource) it.next();
                                                        MediaLibrary$importSourcesNow$1 mediaLibrary$importSourcesNow$18 = mediaLibrary$importSourcesNow$1;
                                                        mediaLibrary4.setScanProgress(i2 / Math.max(i16, list2.size()));
                                                        LibraryEnvironment libraryEnvironment = mediaLibrary4.env;
                                                        mediaLibrary4.setScanStatus(importSource.displayName);
                                                        Set set = AudioFormats.supported;
                                                        if (AudioFormats.isPlayable(AudioFormats.extensionOf(importSource.displayName))) {
                                                            z = ((Boolean) libraryEnvironment.hasStorageAccess.invoke()).booleanValue();
                                                            String str2 = importSource.realPath;
                                                            if (str2 != null) {
                                                                File file4 = new File(PathTextKt.standardizedPath(str2));
                                                                if (z) {
                                                                    DefaultIoScheduler defaultIoScheduler = libraryEnvironment.io;
                                                                    MediaLibrary$importSourcesNow$file$2$1 mediaLibrary$importSourcesNow$file$2$1 = new MediaLibrary$importSourcesNow$file$2$1(file4, continuation);
                                                                    mediaLibrary$importSourcesNow$12 = mediaLibrary$importSourcesNow$18;
                                                                    mediaLibrary$importSourcesNow$12.L$0 = mediaLibrary4;
                                                                    mediaLibrary$importSourcesNow$12.L$1 = list2;
                                                                    mediaLibrary$importSourcesNow$12.L$2 = linkedHashMap;
                                                                    mediaLibrary$importSourcesNow$12.L$3 = it;
                                                                    mediaLibrary$importSourcesNow$12.L$4 = importSource;
                                                                    mediaLibrary$importSourcesNow$12.L$5 = file4;
                                                                    mediaLibrary$importSourcesNow$12.I$0 = i3;
                                                                    mediaLibrary$importSourcesNow$12.I$1 = i4;
                                                                    mediaLibrary$importSourcesNow$12.I$2 = i26;
                                                                    mediaLibrary$importSourcesNow$12.Z$0 = z;
                                                                    mediaLibrary$importSourcesNow$12.label = 1;
                                                                    Object withContext = JobKt.withContext(defaultIoScheduler, mediaLibrary$importSourcesNow$file$2$1, mediaLibrary$importSourcesNow$12);
                                                                    if (withContext == obj2) {
                                                                        return obj2;
                                                                    }
                                                                    i2 = i26;
                                                                    file = file4;
                                                                    list3 = list2;
                                                                    obj = withContext;
                                                                    int i27 = i4;
                                                                    i5 = i3;
                                                                    i6 = i27;
                                                                    if (((Boolean) obj).booleanValue()) {
                                                                        list2 = list3;
                                                                        file4 = file;
                                                                        i26 = i2;
                                                                        int i28 = i5;
                                                                        i4 = i6;
                                                                        i3 = i28;
                                                                        i2 = i26;
                                                                        file = file4;
                                                                        list3 = list2;
                                                                        z2 = false;
                                                                        int i29 = i4;
                                                                        i5 = i3;
                                                                        i6 = i29;
                                                                        if (z2) {
                                                                        }
                                                                        if (file2 != null) {
                                                                        }
                                                                    } else {
                                                                        z2 = true;
                                                                        if (z2) {
                                                                            file2 = file;
                                                                            linkedHashMap2 = linkedHashMap;
                                                                        } else {
                                                                            linkedHashMap2 = linkedHashMap;
                                                                            file2 = null;
                                                                        }
                                                                        if (file2 != null) {
                                                                            linkedHashMap = linkedHashMap2;
                                                                            int i30 = i5;
                                                                            i4 = i6;
                                                                            i3 = i30;
                                                                            rootContaining = mediaLibrary4.rootContaining(file2);
                                                                            if (rootContaining == null) {
                                                                                DefaultIoScheduler defaultIoScheduler2 = mediaLibrary4.env.io;
                                                                                MediaLibrary$importSourcesNow$info$1 mediaLibrary$importSourcesNow$info$1 = new MediaLibrary$importSourcesNow$info$1(mediaLibrary4, file2, null);
                                                                                mediaLibrary$importSourcesNow$12.L$0 = mediaLibrary4;
                                                                                mediaLibrary$importSourcesNow$12.L$1 = list3;
                                                                                mediaLibrary$importSourcesNow$12.L$2 = linkedHashMap;
                                                                                mediaLibrary$importSourcesNow$12.L$3 = it;
                                                                                mediaLibrary$importSourcesNow$12.L$4 = null;
                                                                                mediaLibrary$importSourcesNow$12.L$5 = null;
                                                                                mediaLibrary$importSourcesNow$12.I$0 = i3;
                                                                                mediaLibrary$importSourcesNow$12.I$1 = i4;
                                                                                mediaLibrary$importSourcesNow$12.I$2 = i2;
                                                                                mediaLibrary$importSourcesNow$12.label = 3;
                                                                                obj = JobKt.withContext(defaultIoScheduler2, mediaLibrary$importSourcesNow$info$1, mediaLibrary$importSourcesNow$12);
                                                                                if (obj == obj2) {
                                                                                    return obj2;
                                                                                }
                                                                                i8 = i2;
                                                                                i7 = i4;
                                                                                fileInfo = (MetadataReader.FileInfo) obj;
                                                                                if (fileInfo != null) {
                                                                                    int i31 = i7 + 1;
                                                                                    i2 = i8;
                                                                                    i16 = 1;
                                                                                    mediaLibrary$importSourcesNow$1 = mediaLibrary$importSourcesNow$12;
                                                                                    continuation = null;
                                                                                    i4 = i31;
                                                                                    list2 = list3;
                                                                                    while (it.hasNext()) {
                                                                                    }
                                                                                } else {
                                                                                    track = fileInfo.track;
                                                                                    byte[] bArr = fileInfo.artwork;
                                                                                    if (bArr != null) {
                                                                                        String albumKey = track.getAlbumKey();
                                                                                        DefaultIoScheduler defaultIoScheduler3 = mediaLibrary4.env.io;
                                                                                        MediaLibrary$importSourcesNow$key$1 mediaLibrary$importSourcesNow$key$1 = new MediaLibrary$importSourcesNow$key$1(mediaLibrary4, bArr, albumKey, null);
                                                                                        mediaLibrary$importSourcesNow$12.L$0 = mediaLibrary4;
                                                                                        mediaLibrary$importSourcesNow$12.L$1 = list3;
                                                                                        mediaLibrary$importSourcesNow$12.L$2 = linkedHashMap;
                                                                                        mediaLibrary$importSourcesNow$12.L$3 = it;
                                                                                        mediaLibrary$importSourcesNow$12.L$4 = track;
                                                                                        mediaLibrary$importSourcesNow$12.I$0 = i3;
                                                                                        mediaLibrary$importSourcesNow$12.I$1 = i7;
                                                                                        mediaLibrary$importSourcesNow$12.I$2 = i8;
                                                                                        mediaLibrary$importSourcesNow$12.label = 4;
                                                                                        obj = JobKt.withContext(defaultIoScheduler3, mediaLibrary$importSourcesNow$key$1, mediaLibrary$importSourcesNow$12);
                                                                                        if (obj == obj2) {
                                                                                            return obj2;
                                                                                        }
                                                                                        track3 = track;
                                                                                        mediaLibrary$importSourcesNow$1 = mediaLibrary$importSourcesNow$12;
                                                                                        it7 = it;
                                                                                        linkedHashMap4 = linkedHashMap;
                                                                                        i25 = i3;
                                                                                        list9 = list3;
                                                                                        i3 = i25;
                                                                                        linkedHashMap = linkedHashMap4;
                                                                                        Iterator it8 = it7;
                                                                                        track = Track.copy$default(track3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, 0, (String) obj, false, -1, 11);
                                                                                        list4 = list9;
                                                                                        it = it8;
                                                                                        int i32 = i7;
                                                                                        i2 = i8;
                                                                                        i9 = i32;
                                                                                        Track applyOverrides2 = mediaLibrary4.applyOverrides(track);
                                                                                        snapshotStateList = mediaLibrary4._tracks;
                                                                                        AbstractPersistentList<Track> abstractPersistentList2 = snapshotStateList.getReadable$runtime_release().list;
                                                                                        if (abstractPersistentList2 != null) {
                                                                                        }
                                                                                        while (r11.hasNext()) {
                                                                                        }
                                                                                    } else {
                                                                                        list4 = list3;
                                                                                        mediaLibrary$importSourcesNow$1 = mediaLibrary$importSourcesNow$12;
                                                                                        int i33 = i7;
                                                                                        i2 = i8;
                                                                                        i9 = i33;
                                                                                        Track applyOverrides22 = mediaLibrary4.applyOverrides(track);
                                                                                        snapshotStateList = mediaLibrary4._tracks;
                                                                                        AbstractPersistentList<Track> abstractPersistentList22 = snapshotStateList.getReadable$runtime_release().list;
                                                                                        if (abstractPersistentList22 != null) {
                                                                                        }
                                                                                        while (r11.hasNext()) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                Object obj3 = rootContaining.first;
                                                                                Object obj4 = linkedHashMap.get(obj3);
                                                                                if (obj4 == null) {
                                                                                    obj4 = new ArrayList();
                                                                                    linkedHashMap.put(obj3, obj4);
                                                                                }
                                                                                ((List) obj4).add(rootContaining.second);
                                                                                list2 = list3;
                                                                                mediaLibrary$importSourcesNow$1 = mediaLibrary$importSourcesNow$12;
                                                                                i16 = 1;
                                                                                continuation = null;
                                                                                while (it.hasNext()) {
                                                                                }
                                                                            }
                                                                        } else {
                                                                            if (z) {
                                                                                DefaultIoScheduler defaultIoScheduler4 = mediaLibrary4.env.io;
                                                                                MediaLibrary$importSourcesNow$2 mediaLibrary$importSourcesNow$2 = new MediaLibrary$importSourcesNow$2(mediaLibrary4, importSource, null);
                                                                                mediaLibrary$importSourcesNow$12.L$0 = mediaLibrary4;
                                                                                mediaLibrary$importSourcesNow$12.L$1 = list3;
                                                                                mediaLibrary$importSourcesNow$12.L$2 = linkedHashMap2;
                                                                                mediaLibrary$importSourcesNow$12.L$3 = it;
                                                                                mediaLibrary$importSourcesNow$12.L$4 = null;
                                                                                mediaLibrary$importSourcesNow$12.L$5 = null;
                                                                                mediaLibrary$importSourcesNow$12.I$0 = i5;
                                                                                mediaLibrary$importSourcesNow$12.I$1 = i6;
                                                                                mediaLibrary$importSourcesNow$12.I$2 = i2;
                                                                                mediaLibrary$importSourcesNow$12.label = 2;
                                                                                obj = JobKt.withContext(defaultIoScheduler4, mediaLibrary$importSourcesNow$2, mediaLibrary$importSourcesNow$12);
                                                                                if (obj != obj2) {
                                                                                    list5 = list3;
                                                                                    Iterator it9 = it;
                                                                                    mediaLibrary2 = mediaLibrary4;
                                                                                    i12 = i2;
                                                                                    i11 = i6;
                                                                                    i10 = i5;
                                                                                    it2 = it9;
                                                                                    file3 = (File) obj;
                                                                                    linkedHashMap = linkedHashMap2;
                                                                                    list2 = list5;
                                                                                    int i182 = i11;
                                                                                    i2 = i12;
                                                                                    mediaLibrary4 = mediaLibrary2;
                                                                                    it = it2;
                                                                                    i5 = i10;
                                                                                    i6 = i182;
                                                                                    if (file3 == null) {
                                                                                        int i34 = i6 + 1;
                                                                                        i3 = i5;
                                                                                        mediaLibrary$importSourcesNow$1 = mediaLibrary$importSourcesNow$12;
                                                                                        continuation = null;
                                                                                        i4 = i34;
                                                                                        i16 = 1;
                                                                                        while (it.hasNext()) {
                                                                                        }
                                                                                    } else {
                                                                                        list3 = list2;
                                                                                        file2 = file3;
                                                                                        int i302 = i5;
                                                                                        i4 = i6;
                                                                                        i3 = i302;
                                                                                        rootContaining = mediaLibrary4.rootContaining(file2);
                                                                                        if (rootContaining == null) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                                return obj2;
                                                                            }
                                                                            linkedHashMap = linkedHashMap2;
                                                                            list2 = list3;
                                                                            file3 = null;
                                                                            if (file3 == null) {
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    mediaLibrary$importSourcesNow$12 = mediaLibrary$importSourcesNow$18;
                                                                    i2 = i26;
                                                                    file = file4;
                                                                    list3 = list2;
                                                                    z2 = false;
                                                                    int i292 = i4;
                                                                    i5 = i3;
                                                                    i6 = i292;
                                                                    if (z2) {
                                                                    }
                                                                    if (file2 != null) {
                                                                    }
                                                                }
                                                            } else {
                                                                mediaLibrary$importSourcesNow$12 = mediaLibrary$importSourcesNow$18;
                                                                list3 = list2;
                                                                i2 = i26;
                                                                linkedHashMap2 = linkedHashMap;
                                                                file2 = null;
                                                                int i35 = i4;
                                                                i5 = i3;
                                                                i6 = i35;
                                                                if (file2 != null) {
                                                                }
                                                            }
                                                        } else {
                                                            i2 = i26;
                                                            mediaLibrary$importSourcesNow$1 = mediaLibrary$importSourcesNow$18;
                                                            i16 = 1;
                                                        }
                                                    }
                                                    MediaLibrary$importSourcesNow$1 mediaLibrary$importSourcesNow$152 = mediaLibrary$importSourcesNow$1;
                                                    mediaLibrary4.batchDepth++;
                                                    mediaLibrary4.rebuildIndex();
                                                    if (mediaLibrary4.batchDepth > 0) {
                                                        mediaLibrary4.regroupWanted = true;
                                                    } else {
                                                        mediaLibrary4.regroup();
                                                    }
                                                    i13 = mediaLibrary4.batchDepth - 1;
                                                    mediaLibrary4.batchDepth = i13;
                                                    if (i13 == 0 && mediaLibrary4.regroupWanted) {
                                                        mediaLibrary4.regroupWanted = false;
                                                        mediaLibrary4.regroup();
                                                    }
                                                    it3 = linkedHashMap.entrySet().iterator();
                                                    i14 = i4;
                                                    mediaLibrary$importSourcesNow$13 = mediaLibrary$importSourcesNow$152;
                                                    if (it3.hasNext()) {
                                                    }
                                                    return obj2;
                                                }
                                                list6 = list4;
                                                mediaLibrary3 = mediaLibrary4;
                                                i15 = i9;
                                                mediaLibrary$importSourcesNow$14 = mediaLibrary$importSourcesNow$1;
                                                list4 = list6;
                                                mediaLibrary$importSourcesNow$1 = mediaLibrary$importSourcesNow$14;
                                                mediaLibrary4 = mediaLibrary3;
                                                i9 = i15;
                                            }
                                        }
                                        mediaLibrary4.rebuildIndex();
                                        if (mediaLibrary4.batchDepth > 0) {
                                        }
                                        i13 = mediaLibrary4.batchDepth - 1;
                                        mediaLibrary4.batchDepth = i13;
                                        if (i13 == 0) {
                                            mediaLibrary4.regroupWanted = false;
                                            mediaLibrary4.regroup();
                                        }
                                        it3 = linkedHashMap.entrySet().iterator();
                                        i14 = i4;
                                        mediaLibrary$importSourcesNow$13 = mediaLibrary$importSourcesNow$152;
                                        if (it3.hasNext()) {
                                        }
                                        return obj2;
                                    } catch (Throwable th4) {
                                        int i36 = mediaLibrary4.batchDepth - 1;
                                        mediaLibrary4.batchDepth = i36;
                                        if (i36 == 0 && mediaLibrary4.regroupWanted) {
                                            mediaLibrary4.regroupWanted = false;
                                            mediaLibrary4.regroup();
                                        }
                                        throw th4;
                                    }
                                    List list10 = list4;
                                    MediaLibrary mediaLibrary10 = mediaLibrary4;
                                    int i37 = i9;
                                    MediaLibrary$importSourcesNow$1 mediaLibrary$importSourcesNow$19 = mediaLibrary$importSourcesNow$1;
                                    snapshotStateList.add(applyOverrides22);
                                    i3++;
                                    list2 = list10;
                                    mediaLibrary$importSourcesNow$1 = mediaLibrary$importSourcesNow$19;
                                    i16 = 1;
                                    mediaLibrary4 = mediaLibrary10;
                                    i4 = i37;
                                    continuation = null;
                                    while (it.hasNext()) {
                                    }
                                    MediaLibrary$importSourcesNow$1 mediaLibrary$importSourcesNow$1522 = mediaLibrary$importSourcesNow$1;
                                    mediaLibrary4.batchDepth++;
                                } catch (Throwable th5) {
                                    th = th5;
                                    mediaLibrary4.setScanning(false);
                                    mediaLibrary4.setScanProgress(0.0d);
                                    mediaLibrary4.setScanStatus("");
                                    throw th;
                                }
                                i3 = i25;
                                linkedHashMap = linkedHashMap4;
                                Iterator it82 = it7;
                                track = Track.copy$default(track3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, 0, (String) obj, false, -1, 11);
                                list4 = list9;
                                it = it82;
                                int i322 = i7;
                                i2 = i8;
                                i9 = i322;
                            } catch (Throwable th6) {
                                th = th6;
                                r10 = mediaLibrary4;
                                mediaLibrary4 = r10;
                                mediaLibrary4.setScanning(false);
                                mediaLibrary4.setScanProgress(0.0d);
                                mediaLibrary4.setScanStatus("");
                                throw th;
                            }
                            snapshotStateList = mediaLibrary4._tracks;
                        }
                    }
                }
                if (i != 0) {
                }
            } catch (Throwable th7) {
                th = th7;
                mediaLibrary4 = mediaLibrary2;
            }
        } catch (Throwable th8) {
            th = th8;
        }
        mediaLibrary$importSourcesNow$1 = new MediaLibrary$importSourcesNow$1(mediaLibrary4, continuationImpl);
        Object obj5 = mediaLibrary$importSourcesNow$1.result;
        Object obj22 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = mediaLibrary$importSourcesNow$1.label;
        ?? r102 = 4;
        Continuation continuation2 = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x021a A[Catch: all -> 0x0217, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x0217, blocks: (B:60:0x01f5, B:62:0x021a), top: B:57:0x01f2 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0252 A[Catch: all -> 0x0245, TryCatch #3 {all -> 0x0245, blocks: (B:66:0x0234, B:68:0x023a, B:71:0x0564, B:75:0x0248, B:76:0x024c, B:78:0x0252, B:81:0x0260, B:177:0x04fa, B:179:0x0502, B:181:0x0506, B:182:0x050c, B:184:0x0512, B:185:0x0549, B:186:0x051d, B:189:0x0528, B:195:0x0551, B:197:0x0559, B:199:0x055d, B:200:0x0563, B:83:0x0265, B:84:0x027c, B:87:0x0284, B:90:0x0292, B:95:0x02db, B:96:0x02f5, B:98:0x02fb, B:100:0x0323, B:102:0x0392, B:108:0x03ab, B:109:0x03bf, B:111:0x03c5, B:113:0x03d3, B:114:0x03de, B:116:0x03e4, B:118:0x03f3, B:121:0x03fb, B:127:0x03ff, B:128:0x040a, B:130:0x0410, B:132:0x041f, B:135:0x0427, B:141:0x042b, B:142:0x0445, B:144:0x044b, B:145:0x0462, B:147:0x0468, B:151:0x0479, B:155:0x047d, B:157:0x048f, B:158:0x0498, B:160:0x049e, B:162:0x04aa, B:163:0x04bb, B:165:0x04c1, B:167:0x04cc, B:170:0x04d4, B:176:0x04d8), top: B:65:0x0234, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0037  */
    /* JADX WARN: Type inference failed for: r11v36, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r2v23, types: [java.util.HashSet] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$rescanNow(MediaLibrary mediaLibrary, String str, ContinuationImpl continuationImpl) {
        MediaLibrary$rescanNow$1 mediaLibrary$rescanNow$1;
        int i;
        FolderRoot folderRoot;
        FolderRoot folderRoot2;
        Object withContext;
        File file;
        MediaLibrary mediaLibrary2;
        MediaLibrary mediaLibrary3;
        boolean z;
        String str2;
        int i2;
        FolderRoot folderRoot3;
        IndexResult indexResult;
        int i3;
        boolean z2;
        Unit unit;
        String str3;
        FolderRoot folderRoot4;
        IndexResult indexResult2;
        List roots;
        Iterator it;
        String str4;
        ?? r2;
        boolean z3;
        IndexResult indexResult3;
        AbstractPersistentList abstractPersistentList;
        Iterator it2;
        String str5;
        MediaLibrary mediaLibrary4;
        IndexResult indexResult4;
        int i4;
        File file2;
        EmptySet of;
        MediaLibrary mediaLibrary5 = mediaLibrary;
        String str6 = str;
        mediaLibrary.getClass();
        if (continuationImpl instanceof MediaLibrary$rescanNow$1) {
            mediaLibrary$rescanNow$1 = (MediaLibrary$rescanNow$1) continuationImpl;
            int i5 = mediaLibrary$rescanNow$1.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                mediaLibrary$rescanNow$1.label = i5 - Integer.MIN_VALUE;
                Object obj = mediaLibrary$rescanNow$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = mediaLibrary$rescanNow$1.label;
                EmptySet emptySet = EmptySet.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
                String str7 = "";
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Iterator it3 = mediaLibrary.getRoots().iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            folderRoot = 0;
                            break;
                        }
                        folderRoot = it3.next();
                        if (Intrinsics.areEqual(((FolderRoot) folderRoot).id, str6)) {
                            break;
                        }
                    }
                    folderRoot2 = folderRoot;
                    if (folderRoot2 == null) {
                        file = null;
                        String str8 = str6;
                        mediaLibrary2 = mediaLibrary5;
                        if (folderRoot2 != null || file == null) {
                            unit = unit2;
                            if (folderRoot2 != null || (r0 = folderRoot2.displayName) == null) {
                                String str9 = "folder";
                            }
                            mediaLibrary2.setScanStatus("Cannot reach ".concat(str9));
                            return unit;
                        }
                        if (!mediaLibrary2.cancelRequested) {
                            mediaLibrary2.setScanning(true);
                            mediaLibrary2.setScanProgress(0.0d);
                            mediaLibrary2.setScanStatus("Scanning " + folderRoot2.displayName + "…");
                            mediaLibrary2.indexer.cancelled = false;
                            int i6 = mediaLibrary2.scanToken;
                            try {
                                boolean booleanValue = ((Boolean) mediaLibrary2.env.parseCueSheets.invoke()).booleanValue();
                                boolean booleanValue2 = ((Boolean) mediaLibrary2.env.importM3U.invoke()).booleanValue();
                                double doubleValue = ((Number) mediaLibrary2.env.minimumTrackSeconds.invoke()).doubleValue();
                                if (Intrinsics.areEqual(folderRoot2.appRelativePath, "")) {
                                    try {
                                        of = Collections.setOf("Google Drive");
                                    } catch (Throwable th) {
                                        th = th;
                                        mediaLibrary3 = mediaLibrary2;
                                        z = false;
                                        mediaLibrary3.setScanning(z);
                                        throw th;
                                    }
                                } else {
                                    of = emptySet;
                                }
                                LibraryIndexer.IndexSettings indexSettings = new LibraryIndexer.IndexSettings(booleanValue, booleanValue2, doubleValue, of, mediaLibrary2.nestedFolders(folderRoot2));
                                AtomicReference atomicReference = new AtomicReference(null);
                                DefaultIoScheduler defaultIoScheduler = mediaLibrary2.env.io;
                                MediaLibrary$rescanNow$result$1 mediaLibrary$rescanNow$result$1 = new MediaLibrary$rescanNow$result$1(mediaLibrary2, folderRoot2, file, indexSettings, atomicReference, i6, null);
                                mediaLibrary$rescanNow$1.L$0 = mediaLibrary2;
                                mediaLibrary$rescanNow$1.L$1 = str8;
                                mediaLibrary$rescanNow$1.L$2 = folderRoot2;
                                mediaLibrary$rescanNow$1.L$3 = file;
                                mediaLibrary$rescanNow$1.label = 2;
                                Object withContext2 = JobKt.withContext(defaultIoScheduler, mediaLibrary$rescanNow$result$1, mediaLibrary$rescanNow$1);
                                if (withContext2 == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                str2 = str8;
                                file2 = file;
                                folderRoot3 = folderRoot2;
                                obj = withContext2;
                                indexResult = (IndexResult) obj;
                                mediaLibrary2.scanToken++;
                                if (!indexResult.cancelled) {
                                    i2 = 0;
                                    if (indexResult.reachable) {
                                    }
                                    i3 = i2;
                                    z2 = false;
                                    IndexResult indexResult5 = indexResult;
                                    MediaLibrary mediaLibrary6 = mediaLibrary2;
                                    indexResult2 = indexResult5;
                                    if (!z2) {
                                    }
                                }
                                i2 = 1;
                                if (indexResult.reachable) {
                                }
                                i3 = i2;
                                z2 = false;
                                IndexResult indexResult52 = indexResult;
                                MediaLibrary mediaLibrary62 = mediaLibrary2;
                                indexResult2 = indexResult52;
                                if (!z2) {
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                mediaLibrary3 = mediaLibrary2;
                                z = false;
                                mediaLibrary3.setScanning(z);
                                throw th;
                            }
                        }
                        return unit2;
                    }
                    DefaultIoScheduler defaultIoScheduler2 = mediaLibrary5.env.io;
                    MediaLibrary$rescanNow$dir$1 mediaLibrary$rescanNow$dir$1 = new MediaLibrary$rescanNow$dir$1(mediaLibrary5, folderRoot2, null);
                    mediaLibrary$rescanNow$1.L$0 = mediaLibrary5;
                    mediaLibrary$rescanNow$1.L$1 = str6;
                    mediaLibrary$rescanNow$1.L$2 = folderRoot2;
                    mediaLibrary$rescanNow$1.label = 1;
                    withContext = JobKt.withContext(defaultIoScheduler2, mediaLibrary$rescanNow$dir$1, mediaLibrary$rescanNow$1);
                    if (withContext == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else if (i != 1) {
                    try {
                        if (i == 2) {
                            file2 = (File) mediaLibrary$rescanNow$1.L$3;
                            FolderRoot folderRoot5 = mediaLibrary$rescanNow$1.L$2;
                            String str10 = mediaLibrary$rescanNow$1.L$1;
                            MediaLibrary mediaLibrary7 = mediaLibrary$rescanNow$1.L$0;
                            ResultKt.throwOnFailure(obj);
                            str2 = str10;
                            folderRoot3 = folderRoot5;
                            mediaLibrary2 = mediaLibrary7;
                            indexResult = (IndexResult) obj;
                            mediaLibrary2.scanToken++;
                            if (!indexResult.cancelled && !mediaLibrary2.cancelRequested) {
                                i2 = 0;
                                if (indexResult.reachable) {
                                    if (i2 == 0) {
                                        DefaultIoScheduler defaultIoScheduler3 = mediaLibrary2.env.io;
                                        MediaLibrary$rescanNow$stillThere$1 mediaLibrary$rescanNow$stillThere$1 = new MediaLibrary$rescanNow$stillThere$1(file2, null);
                                        mediaLibrary$rescanNow$1.L$0 = mediaLibrary2;
                                        mediaLibrary$rescanNow$1.L$1 = str2;
                                        mediaLibrary$rescanNow$1.L$2 = folderRoot3;
                                        mediaLibrary$rescanNow$1.L$3 = indexResult;
                                        mediaLibrary$rescanNow$1.I$0 = i2;
                                        mediaLibrary$rescanNow$1.label = 3;
                                        Object withContext3 = JobKt.withContext(defaultIoScheduler3, mediaLibrary$rescanNow$stillThere$1, mediaLibrary$rescanNow$1);
                                        if (withContext3 == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                        mediaLibrary4 = mediaLibrary2;
                                        indexResult4 = indexResult;
                                        obj = withContext3;
                                        i4 = i2;
                                        i2 = i4;
                                        if (!((Boolean) obj).booleanValue()) {
                                        }
                                    }
                                    i3 = i2;
                                    z2 = true;
                                    IndexResult indexResult522 = indexResult;
                                    MediaLibrary mediaLibrary622 = mediaLibrary2;
                                    indexResult2 = indexResult522;
                                    if (!z2) {
                                    }
                                }
                                i3 = i2;
                                z2 = false;
                                IndexResult indexResult5222 = indexResult;
                                MediaLibrary mediaLibrary6222 = mediaLibrary2;
                                indexResult2 = indexResult5222;
                                if (!z2) {
                                }
                            }
                            i2 = 1;
                            if (indexResult.reachable) {
                            }
                            i3 = i2;
                            z2 = false;
                            IndexResult indexResult52222 = indexResult;
                            MediaLibrary mediaLibrary62222 = mediaLibrary2;
                            indexResult2 = indexResult52222;
                            if (!z2) {
                            }
                        } else {
                            if (i != 3) {
                                if (i != 4) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                i3 = mediaLibrary$rescanNow$1.I$0;
                                indexResult2 = (IndexResult) mediaLibrary$rescanNow$1.L$3;
                                folderRoot4 = mediaLibrary$rescanNow$1.L$2;
                                str3 = mediaLibrary$rescanNow$1.L$1;
                                mediaLibrary3 = mediaLibrary$rescanNow$1.L$0;
                                try {
                                    ResultKt.throwOnFailure(obj);
                                } catch (Throwable th3) {
                                    th = th3;
                                    z = false;
                                    mediaLibrary3.setScanning(z);
                                    throw th;
                                }
                                try {
                                    roots = mediaLibrary3.getRoots();
                                    if (roots != null || !roots.isEmpty()) {
                                        it = roots.iterator();
                                        while (it.hasNext()) {
                                            if (Intrinsics.areEqual(((FolderRoot) it.next()).id, str3)) {
                                                mediaLibrary3.batchDepth++;
                                                try {
                                                    AbstractPersistentList abstractPersistentList2 = mediaLibrary3._tracks.getReadable$runtime_release().list;
                                                    HashMap hashMap = new HashMap();
                                                    Iterator it4 = CollectionsKt.plus((Collection) abstractPersistentList2, (Iterable) mediaLibrary3.hiddenTracks).iterator();
                                                    while (true) {
                                                        str4 = "|";
                                                        if (!it4.hasNext()) {
                                                            break;
                                                        }
                                                        Track track = (Track) it4.next();
                                                        if (Intrinsics.areEqual(track.rootId, str3)) {
                                                            hashMap.put(track.relativePath + "|" + Okio.cueKey$app_release(track.cueStart), new ScanStats(track.playCount, track.lastPlayed, track.rating, track.id, track.dateAdded));
                                                            it4 = it4;
                                                            emptySet = emptySet;
                                                            unit2 = unit2;
                                                        }
                                                    }
                                                    EmptySet emptySet2 = emptySet;
                                                    unit = unit2;
                                                    HashMap hashMap2 = new HashMap();
                                                    List list = indexResult2.tracks;
                                                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                                                    Iterator it5 = list.iterator();
                                                    while (it5.hasNext()) {
                                                        Track track2 = (Track) it5.next();
                                                        ScanStats scanStats = (ScanStats) hashMap.remove(track2.relativePath + str4 + Okio.cueKey$app_release(track2.cueStart));
                                                        if (scanStats != null) {
                                                            hashMap2.put(track2.id, scanStats.id);
                                                            it2 = it5;
                                                            str5 = str4;
                                                            indexResult3 = indexResult2;
                                                            abstractPersistentList = abstractPersistentList2;
                                                            track2 = Track.copy$default(track2, scanStats.id, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, scanStats.dateAdded, 0L, scanStats.playCount, scanStats.lastPlayed, scanStats.rating, null, false, 1610612734, 12);
                                                        } else {
                                                            indexResult3 = indexResult2;
                                                            abstractPersistentList = abstractPersistentList2;
                                                            it2 = it5;
                                                            str5 = str4;
                                                        }
                                                        arrayList.add(mediaLibrary3.applyOverrides(track2));
                                                        it5 = it2;
                                                        str4 = str5;
                                                        indexResult2 = indexResult3;
                                                        abstractPersistentList2 = abstractPersistentList;
                                                    }
                                                    IndexResult indexResult6 = indexResult2;
                                                    AbstractPersistentList abstractPersistentList3 = abstractPersistentList2;
                                                    if (i3 != 0) {
                                                        Collection values = hashMap.values();
                                                        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
                                                        r2 = new HashSet();
                                                        Iterator it6 = values.iterator();
                                                        while (it6.hasNext()) {
                                                            r2.add(((ScanStats) it6.next()).id);
                                                        }
                                                    } else {
                                                        r2 = emptySet2;
                                                    }
                                                    List list2 = mediaLibrary3.hiddenTracks;
                                                    ArrayList arrayList2 = new ArrayList();
                                                    for (Object obj2 : list2) {
                                                        Track track3 = (Track) obj2;
                                                        if (!Intrinsics.areEqual(track3.rootId, str3) || r2.contains(track3.id)) {
                                                            arrayList2.add(obj2);
                                                        }
                                                    }
                                                    mediaLibrary3.hiddenTracks = arrayList2;
                                                    ArrayList arrayList3 = new ArrayList();
                                                    for (Object obj3 : abstractPersistentList3) {
                                                        Track track4 = (Track) obj3;
                                                        if (!Intrinsics.areEqual(track4.rootId, str3) || r2.contains(track4.id)) {
                                                            arrayList3.add(obj3);
                                                        }
                                                    }
                                                    mediaLibrary3.assignTracks(CollectionsKt.plus((Collection) arrayList3, (Iterable) arrayList));
                                                    List<Playlist> list3 = indexResult6.playlists;
                                                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                                                    for (Playlist playlist : list3) {
                                                        List<String> list4 = playlist.trackIds;
                                                        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                                                        for (String str11 : list4) {
                                                            String str12 = (String) hashMap2.get(str11);
                                                            if (str12 != null) {
                                                                str11 = str12;
                                                            }
                                                            arrayList5.add(str11);
                                                        }
                                                        arrayList4.add(Playlist.copy$default(playlist, null, arrayList5, 0L, 59));
                                                    }
                                                    HashSet hashSet = new HashSet();
                                                    Iterator it7 = arrayList4.iterator();
                                                    while (it7.hasNext()) {
                                                        hashSet.add(((Playlist) it7.next()).name);
                                                    }
                                                    AbstractPersistentList abstractPersistentList4 = mediaLibrary3._playlists.getReadable$runtime_release().list;
                                                    ArrayList arrayList6 = new ArrayList();
                                                    for (Object obj4 : abstractPersistentList4) {
                                                        Playlist playlist2 = (Playlist) obj4;
                                                        if (playlist2.importedFrom == null || !hashSet.contains(playlist2.name)) {
                                                            arrayList6.add(obj4);
                                                        }
                                                    }
                                                    replaceContents(mediaLibrary3._playlists, CollectionsKt.plus((Collection) arrayList6, (Iterable) arrayList4));
                                                    int size = arrayList.size() + r2.size();
                                                    mediaLibrary3.setTrackCount(str3, size);
                                                    mediaLibrary3.lastScanSkipped$delegate.setValue(indexResult6.skipped);
                                                    mediaLibrary3.rebuildIndex();
                                                    mediaLibrary3.reconcileDuplicates();
                                                    int i7 = mediaLibrary3.batchDepth - 1;
                                                    mediaLibrary3.batchDepth = i7;
                                                    if (i7 == 0 && mediaLibrary3.regroupWanted) {
                                                        mediaLibrary3.regroupWanted = false;
                                                        mediaLibrary3.regroup();
                                                    }
                                                    mediaLibrary3.setScanning(false);
                                                    if (i3 != 0) {
                                                        mediaLibrary3.setScanProgress(0.0d);
                                                        mediaLibrary3.setScanStatus("Scan cancelled");
                                                    } else {
                                                        mediaLibrary3.setScanProgress(1.0d);
                                                        if (size != 1) {
                                                            str7 = "s";
                                                        }
                                                        mediaLibrary3.setScanStatus(size + " track" + str7 + " in " + folderRoot4.displayName);
                                                    }
                                                    mediaLibrary3.save();
                                                    z3 = false;
                                                    mediaLibrary3.setScanning(z3);
                                                    return unit;
                                                } catch (Throwable th4) {
                                                    int i8 = mediaLibrary3.batchDepth - 1;
                                                    mediaLibrary3.batchDepth = i8;
                                                    if (i8 == 0 && mediaLibrary3.regroupWanted) {
                                                        mediaLibrary3.regroupWanted = false;
                                                        mediaLibrary3.regroup();
                                                    }
                                                    throw th4;
                                                }
                                            }
                                        }
                                    }
                                    unit = unit2;
                                    z3 = false;
                                    mediaLibrary3.setScanning(false);
                                    mediaLibrary3.setScanProgress(0.0d);
                                    mediaLibrary3.setScanStatus("");
                                    mediaLibrary3.setScanning(z3);
                                    return unit;
                                } catch (Throwable th5) {
                                    th = th5;
                                    z = false;
                                    mediaLibrary3.setScanning(z);
                                    throw th;
                                }
                            }
                            i4 = mediaLibrary$rescanNow$1.I$0;
                            indexResult4 = (IndexResult) mediaLibrary$rescanNow$1.L$3;
                            folderRoot3 = mediaLibrary$rescanNow$1.L$2;
                            str2 = mediaLibrary$rescanNow$1.L$1;
                            mediaLibrary4 = mediaLibrary$rescanNow$1.L$0;
                            ResultKt.throwOnFailure(obj);
                            try {
                                i2 = i4;
                                if (!((Boolean) obj).booleanValue()) {
                                    indexResult = indexResult4;
                                    mediaLibrary2 = mediaLibrary4;
                                    i3 = i2;
                                    z2 = true;
                                    IndexResult indexResult522222 = indexResult;
                                    MediaLibrary mediaLibrary622222 = mediaLibrary2;
                                    indexResult2 = indexResult522222;
                                    try {
                                        if (!z2) {
                                            mediaLibrary622222.setScanning(false);
                                            mediaLibrary622222.setScanProgress(0.0d);
                                            mediaLibrary622222.setScanStatus("Cannot reach " + folderRoot3.displayName);
                                            mediaLibrary622222.setScanning(false);
                                            return unit2;
                                        }
                                        List list5 = indexResult2.tracks;
                                        mediaLibrary$rescanNow$1.L$0 = mediaLibrary622222;
                                        mediaLibrary$rescanNow$1.L$1 = str2;
                                        mediaLibrary$rescanNow$1.L$2 = folderRoot3;
                                        mediaLibrary$rescanNow$1.L$3 = indexResult2;
                                        mediaLibrary$rescanNow$1.I$0 = i3;
                                        mediaLibrary$rescanNow$1.label = 4;
                                        if (mediaLibrary622222.warmSongKeys(list5, mediaLibrary$rescanNow$1) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                        mediaLibrary3 = mediaLibrary622222;
                                        folderRoot4 = folderRoot3;
                                        str3 = str2;
                                        roots = mediaLibrary3.getRoots();
                                        if (roots != null) {
                                        }
                                        it = roots.iterator();
                                        while (it.hasNext()) {
                                        }
                                        unit = unit2;
                                        z3 = false;
                                        mediaLibrary3.setScanning(false);
                                        mediaLibrary3.setScanProgress(0.0d);
                                        mediaLibrary3.setScanStatus("");
                                        mediaLibrary3.setScanning(z3);
                                        return unit;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        mediaLibrary3 = mediaLibrary622222;
                                        z = false;
                                        mediaLibrary3.setScanning(z);
                                        throw th;
                                    }
                                }
                                indexResult = indexResult4;
                                mediaLibrary2 = mediaLibrary4;
                                i3 = i2;
                                z2 = false;
                                IndexResult indexResult5222222 = indexResult;
                                MediaLibrary mediaLibrary6222222 = mediaLibrary2;
                                indexResult2 = indexResult5222222;
                                if (!z2) {
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                mediaLibrary3 = mediaLibrary4;
                                z = false;
                                mediaLibrary3.setScanning(z);
                                throw th;
                            }
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        mediaLibrary3 = 2;
                    }
                } else {
                    FolderRoot folderRoot6 = mediaLibrary$rescanNow$1.L$2;
                    str6 = mediaLibrary$rescanNow$1.L$1;
                    MediaLibrary mediaLibrary8 = mediaLibrary$rescanNow$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    folderRoot2 = folderRoot6;
                    mediaLibrary5 = mediaLibrary8;
                    withContext = obj;
                }
                file = (File) withContext;
                String str82 = str6;
                mediaLibrary2 = mediaLibrary5;
                if (folderRoot2 != null) {
                }
                unit = unit2;
                if (folderRoot2 != null) {
                }
                String str92 = "folder";
                mediaLibrary2.setScanStatus("Cannot reach ".concat(str92));
                return unit;
            }
        }
        mediaLibrary$rescanNow$1 = new MediaLibrary$rescanNow$1(mediaLibrary5, continuationImpl);
        Object obj5 = mediaLibrary$rescanNow$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = mediaLibrary$rescanNow$1.label;
        EmptySet emptySet3 = EmptySet.INSTANCE;
        Unit unit22 = Unit.INSTANCE;
        String str72 = "";
        if (i != 0) {
        }
        file = (File) withContext;
        String str822 = str6;
        mediaLibrary2 = mediaLibrary5;
        if (folderRoot2 != null) {
        }
        unit = unit22;
        if (folderRoot2 != null) {
        }
        String str922 = "folder";
        mediaLibrary2.setScanStatus("Cannot reach ".concat(str922));
        return unit;
    }

    public static final File access$resolve(MediaLibrary mediaLibrary, FolderRoot folderRoot) {
        Object createFailure;
        if (!((Boolean) mediaLibrary.env.hasStorageAccess.invoke()).booleanValue()) {
            return null;
        }
        File folder = mediaLibrary.folder(folderRoot);
        try {
            createFailure = Boolean.valueOf(folder.isDirectory() && folder.canRead());
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        Object obj = Boolean.FALSE;
        if (createFailure instanceof Result.Failure) {
            createFailure = obj;
        }
        if (((Boolean) createFailure).booleanValue()) {
            return folder;
        }
        return null;
    }

    public static final Track adoptTracksInside$adopted(HashMap hashMap, String str, FolderRoot folderRoot, ArrayList arrayList, Track track) {
        String standardizedPath;
        String str2 = track.rootId;
        if (str2 == null) {
            String str3 = track.path;
            if (str3.length() == 0) {
                return null;
            }
            standardizedPath = PathTextKt.standardizedPath(str3);
        } else {
            String str4 = (String) hashMap.get(str2);
            if (str4 == null) {
                return null;
            }
            standardizedPath = PathTextKt.standardizedPath(str4 + "/" + track.relativePath);
        }
        if (Intrinsics.areEqual(standardizedPath, str) || !PathTextKt.isPathInside(standardizedPath, str)) {
            return null;
        }
        String relativePathOf = PathTextKt.relativePathOf(standardizedPath, str);
        if (Intrinsics.areEqual(folderRoot.appRelativePath, "") && StringsKt__StringsJVMKt.startsWith(relativePathOf, "Google Drive/", false)) {
            return null;
        }
        Track copy$default = Track.copy$default(track, null, folderRoot.id, relativePathOf, null, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, 0, null, false, -7, 15);
        arrayList.add(new Pair(Okio.tagOverrideKey(track), Okio.tagOverrideKey(copy$default)));
        return copy$default;
    }

    public static final TagEditResult applyTagEditNow$result(Ref$IntRef ref$IntRef, Ref$IntRef ref$IntRef2, ArrayList arrayList) {
        return new TagEditResult(ref$IntRef.element, ref$IntRef2.element, CollectionsKt.toList(arrayList));
    }

    public static final Track importDocumentsFolderNow$adopted$57(String str, HashSet hashSet, String str2, Track track) {
        if (track.rootId != null) {
            return null;
        }
        String str3 = track.path;
        if (str3.length() == 0) {
            return null;
        }
        Intrinsics.checkNotNull(str);
        if (!PathTextKt.isPathInside(str3, str)) {
            return null;
        }
        String relativePathOf = PathTextKt.relativePathOf(str3, str);
        if (hashSet.contains(relativePathOf)) {
            return Track.copy$default(track, null, str2, relativePathOf, null, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, 0, null, false, -7, 15);
        }
        return null;
    }

    public static boolean replaceContents(SnapshotStateList snapshotStateList, List list) {
        MutableSnapshot takeNestedMutableSnapshot;
        Snapshot makeCurrent;
        AbstractPersistentList abstractPersistentList = snapshotStateList.getReadable$runtime_release().list;
        if (abstractPersistentList.getSize() == list.size()) {
            int size = list.size();
            ArrayList arrayList = null;
            for (int i = 0; i < size; i++) {
                Object obj = abstractPersistentList.get(i);
                Object obj2 = list.get(i);
                if (obj != obj2 && !Intrinsics.areEqual(obj, obj2)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(Integer.valueOf(i));
                }
            }
            if (arrayList == null) {
                return false;
            }
            if (arrayList.size() <= 48) {
                Snapshot currentSnapshot = SnapshotKt.currentSnapshot();
                MutableSnapshot mutableSnapshot = currentSnapshot instanceof MutableSnapshot ? (MutableSnapshot) currentSnapshot : null;
                if (mutableSnapshot == null || (takeNestedMutableSnapshot = mutableSnapshot.takeNestedMutableSnapshot(null, null)) == null) {
                    throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                }
                try {
                    makeCurrent = takeNestedMutableSnapshot.makeCurrent();
                    try {
                        Iterator it = arrayList.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        while (it.hasNext()) {
                            Object next = it.next();
                            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                            int intValue = ((Number) next).intValue();
                            snapshotStateList.set(intValue, list.get(intValue));
                        }
                        Snapshot.restoreCurrent(makeCurrent);
                        takeNestedMutableSnapshot.apply().check();
                        return true;
                    } finally {
                    }
                } finally {
                }
            }
        }
        Snapshot currentSnapshot2 = SnapshotKt.currentSnapshot();
        MutableSnapshot mutableSnapshot2 = currentSnapshot2 instanceof MutableSnapshot ? (MutableSnapshot) currentSnapshot2 : null;
        if (mutableSnapshot2 == null || (takeNestedMutableSnapshot = mutableSnapshot2.takeNestedMutableSnapshot(null, null)) == null) {
            throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
        }
        try {
            makeCurrent = takeNestedMutableSnapshot.makeCurrent();
            try {
                snapshotStateList.clear();
                snapshotStateList.addAll(list);
                Snapshot.restoreCurrent(makeCurrent);
                takeNestedMutableSnapshot.apply().check();
                return true;
            } finally {
            }
        } finally {
        }
    }

    public static boolean sameContent(File file, File file2) {
        Object createFailure;
        FileInputStream fileInputStream;
        if (file.length() != file2.length()) {
            return false;
        }
        try {
            fileInputStream = new FileInputStream(file);
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        try {
            fileInputStream = new FileInputStream(file2);
            try {
                byte[] bArr = new byte[65536];
                byte[] bArr2 = new byte[65536];
                boolean z = true;
                while (z) {
                    int i = 0;
                    while (i < 65536) {
                        int read = fileInputStream.read(bArr, i, 65536 - i);
                        if (read < 0) {
                            break;
                        }
                        i += read;
                    }
                    int i2 = 0;
                    while (i2 < 65536) {
                        int read2 = fileInputStream.read(bArr2, i2, 65536 - i2);
                        if (read2 < 0) {
                            break;
                        }
                        i2 += read2;
                    }
                    if (i == i2) {
                        if (i == 0) {
                            break;
                        }
                        for (int i3 = 0; i3 < i; i3++) {
                            if (bArr[i3] == bArr2[i3]) {
                            }
                        }
                    }
                    z = false;
                }
                CloseableKt.closeFinally(fileInputStream, null);
                CloseableKt.closeFinally(fileInputStream, null);
                createFailure = Boolean.valueOf(z);
                Object obj = Boolean.FALSE;
                if (createFailure instanceof Result.Failure) {
                    createFailure = obj;
                }
                return ((Boolean) createFailure).booleanValue();
            } finally {
            }
        } finally {
        }
    }

    public static boolean samePath(File file, File file2) {
        String path = file.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        String standardizedPath = PathTextKt.standardizedPath(path);
        String path2 = file2.getPath();
        Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
        return Intrinsics.areEqual(standardizedPath, PathTextKt.standardizedPath(path2));
    }

    public static final int withUserChoices$find(int[] iArr, int i) {
        int i2 = i;
        while (true) {
            int i3 = iArr[i2];
            if (i3 == i2) {
                break;
            }
            i2 = i3;
        }
        while (true) {
            int i4 = iArr[i];
            if (i4 == i2) {
                return i2;
            }
            iArr[i] = i2;
            i = i4;
        }
    }

    public static DuplicateMemory withoutFiles(DuplicateMemory duplicateMemory, Set set) {
        if (set.isEmpty()) {
            return duplicateMemory;
        }
        List<List> list = duplicateMemory.manualGroups;
        List list2 = duplicateMemory.preferredKeepers;
        if (list == null || !list.isEmpty()) {
            loop5: for (List list3 : list) {
                if (list3 == null || !list3.isEmpty()) {
                    Iterator it = list3.iterator();
                    while (it.hasNext()) {
                        if (set.contains((String) it.next())) {
                            break loop5;
                        }
                    }
                }
            }
        }
        if (list2 != null && list2.isEmpty()) {
            return duplicateMemory;
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            if (set.contains((String) it2.next())) {
                List<List> list4 = duplicateMemory.manualGroups;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                for (List list5 : list4) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : list5) {
                        if (!set.contains((String) obj)) {
                            arrayList2.add(obj);
                        }
                    }
                    arrayList.add(arrayList2);
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    Object next = it3.next();
                    if (((List) next).size() >= 2) {
                        arrayList3.add(next);
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : list2) {
                    if (!set.contains((String) obj2)) {
                        arrayList4.add(obj2);
                    }
                }
                return DuplicateMemory.copy$default(duplicateMemory, false, null, null, arrayList3, arrayList4, 7);
            }
        }
        return duplicateMemory;
    }

    public final void addToPlaylist(String playlistId, List list) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        SnapshotStateList snapshotStateList = this._playlists;
        ListIterator listIterator = snapshotStateList.listIterator();
        int i = 0;
        while (true) {
            ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
            if (!itr.hasNext()) {
                i = -1;
                break;
            } else if (Intrinsics.areEqual(((Playlist) itr.next()).id, playlistId)) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            return;
        }
        Playlist playlist = (Playlist) snapshotStateList.get(i);
        snapshotStateList.set(i, Playlist.copy$default(playlist, null, CollectionsKt.plus((Collection) playlist.trackIds, (Iterable) list), System.currentTimeMillis(), 43));
        save();
    }

    public final void adoptTracksInside(FolderRoot folderRoot) {
        String absolutePath = folder(folderRoot).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        String standardizedPath = PathTextKt.standardizedPath(absolutePath);
        HashMap hashMap = new HashMap();
        for (FolderRoot folderRoot2 : getRoots()) {
            if (!Intrinsics.areEqual(folderRoot2.id, folderRoot.id)) {
                String absolutePath2 = folder(folderRoot2).getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                String standardizedPath2 = PathTextKt.standardizedPath(absolutePath2);
                if (!Intrinsics.areEqual(standardizedPath2, standardizedPath) && PathTextKt.isPathInside(standardizedPath, standardizedPath2)) {
                    hashMap.put(folderRoot2.id, standardizedPath2);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        AbstractPersistentList<Track> abstractPersistentList = this._tracks.getReadable$runtime_release().list;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(abstractPersistentList, 10));
        for (Track track : abstractPersistentList) {
            Track adoptTracksInside$adopted = adoptTracksInside$adopted(hashMap, standardizedPath, folderRoot, arrayList, track);
            if (adoptTracksInside$adopted != null) {
                track = adoptTracksInside$adopted;
            }
            arrayList2.add(track);
        }
        List<Track> list = this.hiddenTracks;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (Track track2 : list) {
            Track adoptTracksInside$adopted2 = adoptTracksInside$adopted(hashMap, standardizedPath, folderRoot, arrayList, track2);
            if (adoptTracksInside$adopted2 != null) {
                track2 = adoptTracksInside$adopted2;
            }
            arrayList3.add(track2);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        boolean z = false;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Pair pair = (Pair) next;
            String str = (String) pair.first;
            String str2 = (String) pair.second;
            TagSet tagSet = (TagSet) this.tagOverrideMap.remove(str);
            if (tagSet != null) {
                this.tagOverrideMap.put(str2, tagSet);
                z = true;
            }
            String str3 = (String) this.artworkOverrideMap.remove(str);
            if (str3 != null) {
                this.artworkOverrideMap.put(str2, str3);
                z = true;
            }
        }
        if (z) {
            saveOverrides();
        }
        this.batchDepth++;
        try {
            this.hiddenTracks = arrayList3;
            assignTracks(arrayList2);
            rebuildIndex();
            refreshTrackCounts();
        } finally {
            int i = this.batchDepth - 1;
            this.batchDepth = i;
            if (i == 0 && this.regroupWanted) {
                this.regroupWanted = false;
                regroup();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.Map] */
    public final AlbumGroup album(Track containing) {
        Intrinsics.checkNotNullParameter(containing, "containing");
        this._albums.size();
        Track track = (Track) CollectionsKt.firstOrNull(mergedCopies(containing.id));
        if (track == null) {
            track = containing;
        }
        AlbumGroup albumGroup = (AlbumGroup) this.albumsById.get(track.getAlbumKey());
        return albumGroup == null ? (AlbumGroup) this.albumsById.get(containing.getAlbumKey()) : albumGroup;
    }

    public final FolderRoot appFolderRoot(String str) {
        Object obj;
        Iterator it = getRoots().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((FolderRoot) obj).appRelativePath, str)) {
                break;
            }
        }
        return (FolderRoot) obj;
    }

    public final void applyGroups(LibraryGrouping$Groups libraryGrouping$Groups) {
        replaceContents(this._albums, libraryGrouping$Groups.albums);
        replaceContents(this._artists, libraryGrouping$Groups.artists);
        replaceContents(this._genres, libraryGrouping$Groups.genres);
        ArrayList arrayList = libraryGrouping$Groups.albums;
        int mapCapacity = MapsKt__MapsKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        if (mapCapacity < 16) {
            mapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(mapCapacity);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            linkedHashMap.put(((AlbumGroup) next).id, next);
        }
        this.albumsById = linkedHashMap;
    }

    public final Track applyOverrides(Track track) {
        String tagOverrideKey = Okio.tagOverrideKey(track);
        TagSet tagSet = (TagSet) this.tagOverrideMap.get(tagOverrideKey);
        Track track2 = track;
        if (tagSet != null) {
            track2 = Okio.apply(tagSet, track2);
        }
        HashMap hashMap = this.artworkOverrideMap;
        String str = (String) hashMap.get(tagOverrideKey);
        if (str == null) {
            return track2;
        }
        if (str.length() == 0) {
            return Track.copy$default(track2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, 0, null, false, -1, 11);
        }
        ArtworkStore artworkStore = this.artwork;
        artworkStore.getClass();
        if (str.length() == 0 ? false : artworkStore.fullFile(str).isFile()) {
            return Track.copy$default(track2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, 0, str, false, -1, 11);
        }
        hashMap.remove(tagOverrideKey);
        saveOverrides();
        return track2;
    }

    public final void assignTracks(ArrayList arrayList) {
        if (replaceContents(this._tracks, arrayList)) {
            rebuildIndex();
            if (this.batchDepth > 0) {
                this.regroupWanted = true;
            } else {
                regroup();
            }
        }
    }

    public final void cancelScan() {
        this.cancelRequested = true;
        this.indexer.cancelled = true;
        setScanning(false);
        setScanStatus("Scan cancelled");
    }

    public final Playlist createPlaylist(String named, List trackIds) {
        Intrinsics.checkNotNullParameter(named, "named");
        Intrinsics.checkNotNullParameter(trackIds, "trackIds");
        Playlist playlist = new Playlist(57, named, null, CollectionsKt.toList(trackIds));
        this._playlists.add(playlist);
        save();
        return playlist;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:138:0x05bb  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x05d9  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x08bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:321:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x03ec A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x04e4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x04e5  */
    /* JADX WARN: Type inference failed for: r11v76, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v61, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x0407 -> B:35:0x0223). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x04e5 -> B:26:0x04fa). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object deleteTracksNow(ArrayList arrayList, boolean z, Function2 function2, ContinuationImpl continuationImpl) {
        MediaLibrary$deleteTracksNow$1 mediaLibrary$deleteTracksNow$1;
        int i;
        ArrayList arrayList2;
        Ref$IntRef ref$IntRef;
        ArrayList arrayList3;
        ArrayList arrayList4;
        Iterator it;
        int i2;
        boolean z2;
        MediaLibrary$deleteTracksNow$1 mediaLibrary$deleteTracksNow$12;
        Ref$LongRef ref$LongRef;
        Function2 function22;
        Ref$IntRef ref$IntRef2;
        MediaLibrary mediaLibrary;
        int i3;
        MediaLibrary mediaLibrary2;
        Function2 function23;
        Ref$IntRef ref$IntRef3;
        Ref$LongRef ref$LongRef2;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        Iterator it2;
        String str;
        GoogleDriveManager googleDriveManager;
        boolean z3;
        MediaLibrary$deleteTracksNow$1 mediaLibrary$deleteTracksNow$13;
        CoroutineSingletons coroutineSingletons;
        int i4;
        Throwable th;
        int i5;
        int i6;
        boolean z4;
        CoroutineSingletons coroutineSingletons2;
        Iterator it3;
        Ref$LongRef ref$LongRef3;
        ArrayList arrayList8;
        Ref$IntRef ref$IntRef4;
        ArrayList arrayList9;
        Track track;
        File file;
        boolean z5;
        Ref$IntRef ref$IntRef5;
        GoogleDriveManager googleDriveManager2;
        Function2 function24;
        ArrayList arrayList10;
        Object obj;
        String str2;
        MediaLibrary mediaLibrary3;
        MediaLibrary mediaLibrary4;
        Object withContext;
        boolean z6;
        CoroutineSingletons coroutineSingletons3;
        GoogleDriveManager googleDriveManager3;
        int i7;
        String str3;
        MediaLibrary$deleteTracksNow$1 mediaLibrary$deleteTracksNow$14;
        Iterator it4;
        MediaLibrary mediaLibrary5;
        Object obj2;
        ArrayList arrayList11;
        ArrayList arrayList12;
        File file2;
        boolean z7;
        CoroutineSingletons coroutineSingletons4;
        ArrayList arrayList13;
        Iterator it5;
        int i8;
        Track track2;
        Ref$LongRef ref$LongRef4;
        Ref$IntRef ref$IntRef6;
        Ref$IntRef ref$IntRef7;
        CoroutineSingletons coroutineSingletons5;
        Ref$IntRef ref$IntRef8;
        ArrayList arrayList14;
        int i9;
        boolean z8;
        CoroutineSingletons coroutineSingletons6;
        Ref$IntRef ref$IntRef9;
        Ref$IntRef ref$IntRef10;
        Ref$IntRef ref$IntRef11;
        ArrayList arrayList15;
        Ref$LongRef ref$LongRef5;
        Ref$IntRef ref$IntRef12;
        GoogleDriveManager googleDriveManager4;
        CoroutineSingletons coroutineSingletons7;
        Ref$IntRef ref$IntRef13;
        HashSet hashSet;
        CoroutineSingletons coroutineSingletons8;
        Ref$IntRef ref$IntRef14;
        Iterator it6;
        Track track3;
        Object obj3;
        Comparable comparable;
        int i10;
        boolean z9;
        boolean z10;
        Iterator it7;
        CoroutineSingletons coroutineSingletons9;
        boolean z11;
        Iterator it8;
        String str4;
        int i11;
        Ref$IntRef ref$IntRef15;
        if (continuationImpl instanceof MediaLibrary$deleteTracksNow$1) {
            mediaLibrary$deleteTracksNow$1 = (MediaLibrary$deleteTracksNow$1) continuationImpl;
            int i12 = mediaLibrary$deleteTracksNow$1.label;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                mediaLibrary$deleteTracksNow$1.label = i12 - Integer.MIN_VALUE;
                Object obj4 = mediaLibrary$deleteTracksNow$1.result;
                CoroutineSingletons coroutineSingletons10 = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = mediaLibrary$deleteTracksNow$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj4);
                    Ref$IntRef ref$IntRef16 = new Ref$IntRef();
                    Ref$IntRef ref$IntRef17 = new Ref$IntRef();
                    Ref$LongRef ref$LongRef6 = new Ref$LongRef();
                    arrayList2 = new ArrayList();
                    ArrayList arrayList16 = new ArrayList();
                    Iterator it9 = arrayList.iterator();
                    while (it9.hasNext()) {
                        Object next = it9.next();
                        if (!((Track) next).isCueTrack()) {
                            arrayList16.add(next);
                        }
                    }
                    if (arrayList16.size() < arrayList.size()) {
                        arrayList2.add("A song that is one part of a longer file can't be deleted on its own.");
                    }
                    if (arrayList16.isEmpty()) {
                        return new SongDeleteReport(ref$IntRef16.element, ref$IntRef17.element, CollectionsKt.toList(arrayList2), ref$LongRef6.element);
                    }
                    App$$ExternalSyntheticLambda0 app$$ExternalSyntheticLambda0 = this.onTracksWillBeDeleted;
                    if (app$$ExternalSyntheticLambda0 != null) {
                        HashSet hashSet2 = new HashSet();
                        Iterator it10 = arrayList16.iterator();
                        while (it10.hasNext()) {
                            hashSet2.add(((Track) it10.next()).id);
                        }
                        app$$ExternalSyntheticLambda0.invoke(hashSet2);
                    }
                    ref$IntRef = ref$IntRef17;
                    arrayList3 = arrayList16;
                    arrayList4 = new ArrayList();
                    it = arrayList16.iterator();
                    i2 = 0;
                    z2 = z;
                    mediaLibrary$deleteTracksNow$12 = mediaLibrary$deleteTracksNow$1;
                    ref$LongRef = ref$LongRef6;
                    function22 = function2;
                    ref$IntRef2 = ref$IntRef16;
                    mediaLibrary = this;
                    i3 = 0;
                    while (it.hasNext()) {
                    }
                    if (function22 != null) {
                    }
                    mediaLibrary.getClass();
                    if (arrayList4.isEmpty()) {
                    }
                    coroutineSingletons6 = coroutineSingletons10;
                    ref$IntRef9 = ref$IntRef2;
                    mediaLibrary.forget(arrayList4);
                    if (i2 != 0) {
                    }
                    ref$IntRef13 = ref$IntRef9;
                    return new SongDeleteReport(ref$IntRef13.element, ref$IntRef.element, CollectionsKt.toList(arrayList2), ref$LongRef.element);
                }
                if (i == 1) {
                    boolean z12 = mediaLibrary$deleteTracksNow$1.Z$1;
                    int i13 = mediaLibrary$deleteTracksNow$1.I$1;
                    i9 = mediaLibrary$deleteTracksNow$1.I$0;
                    z3 = mediaLibrary$deleteTracksNow$1.Z$0;
                    googleDriveManager = mediaLibrary$deleteTracksNow$1.L$11;
                    str = mediaLibrary$deleteTracksNow$1.L$10;
                    track2 = mediaLibrary$deleteTracksNow$1.L$9;
                    it2 = mediaLibrary$deleteTracksNow$1.L$8;
                    arrayList7 = mediaLibrary$deleteTracksNow$1.L$7;
                    ?? r12 = mediaLibrary$deleteTracksNow$1.L$6;
                    arrayList5 = mediaLibrary$deleteTracksNow$1.L$5;
                    ref$LongRef2 = mediaLibrary$deleteTracksNow$1.L$4;
                    ref$IntRef3 = (Ref$IntRef) mediaLibrary$deleteTracksNow$1.L$3;
                    ref$IntRef8 = (Ref$IntRef) mediaLibrary$deleteTracksNow$1.L$2;
                    function23 = (Function2) mediaLibrary$deleteTracksNow$1.L$1;
                    mediaLibrary2 = (MediaLibrary) mediaLibrary$deleteTracksNow$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj4);
                        i4 = i13;
                        coroutineSingletons = coroutineSingletons10;
                        z8 = z12;
                        arrayList14 = r12;
                    } catch (Throwable th2) {
                        th = th2;
                        i4 = i13;
                        coroutineSingletons = coroutineSingletons10;
                        i2 = i9;
                        ref$IntRef2 = ref$IntRef8;
                        mediaLibrary$deleteTracksNow$13 = mediaLibrary$deleteTracksNow$1;
                        arrayList6 = r12;
                        function22 = function23;
                        ArrayList arrayList17 = arrayList7;
                        it = it2;
                        ref$IntRef = ref$IntRef3;
                        ArrayList arrayList18 = arrayList6;
                        arrayList4 = arrayList17;
                        googleDriveManager.getClass();
                        int i14 = DriveError.$r8$clinit;
                        arrayList5.add(str + " wasn't deleted: Google Drive said no. " + Bitmaps.message(th));
                        i3 = i4;
                        mediaLibrary$deleteTracksNow$12 = mediaLibrary$deleteTracksNow$13;
                        ref$LongRef = ref$LongRef2;
                        mediaLibrary = mediaLibrary2;
                        coroutineSingletons10 = coroutineSingletons;
                        z2 = z3;
                        arrayList2 = arrayList5;
                        arrayList3 = arrayList18;
                        while (it.hasNext()) {
                        }
                        if (function22 != null) {
                        }
                        mediaLibrary.getClass();
                        if (arrayList4.isEmpty()) {
                        }
                        coroutineSingletons6 = coroutineSingletons10;
                        ref$IntRef9 = ref$IntRef2;
                        mediaLibrary.forget(arrayList4);
                        if (i2 != 0) {
                        }
                        ref$IntRef13 = ref$IntRef9;
                        return new SongDeleteReport(ref$IntRef13.element, ref$IntRef.element, CollectionsKt.toList(arrayList2), ref$LongRef.element);
                    }
                    ref$IntRef3.element++;
                    coroutineSingletons4 = coroutineSingletons;
                    ref$LongRef4 = ref$LongRef2;
                    arrayList13 = arrayList5;
                    arrayList3 = arrayList14;
                    arrayList4 = arrayList7;
                    it5 = it2;
                    i8 = i9;
                    function24 = function23;
                    i6 = i4;
                    ref$IntRef6 = ref$IntRef3;
                    googleDriveManager3 = googleDriveManager;
                    mediaLibrary$deleteTracksNow$12 = mediaLibrary$deleteTracksNow$1;
                    mediaLibrary5 = mediaLibrary2;
                    Ref$IntRef ref$IntRef18 = ref$IntRef8;
                    z7 = z8;
                    ref$IntRef7 = ref$IntRef18;
                    DefaultIoScheduler defaultIoScheduler = mediaLibrary5.env.io;
                    int i15 = i8;
                    MediaLibrary$deleteTracksNow$target$1 mediaLibrary$deleteTracksNow$target$1 = new MediaLibrary$deleteTracksNow$target$1(mediaLibrary5, track2, null);
                    mediaLibrary$deleteTracksNow$12.L$0 = mediaLibrary5;
                    mediaLibrary$deleteTracksNow$12.L$1 = function24;
                    mediaLibrary$deleteTracksNow$12.L$2 = ref$IntRef7;
                    mediaLibrary$deleteTracksNow$12.L$3 = ref$IntRef6;
                    mediaLibrary$deleteTracksNow$12.L$4 = ref$LongRef4;
                    mediaLibrary$deleteTracksNow$12.L$5 = arrayList13;
                    mediaLibrary$deleteTracksNow$12.L$6 = arrayList3;
                    mediaLibrary$deleteTracksNow$12.L$7 = arrayList4;
                    mediaLibrary$deleteTracksNow$12.L$8 = it5;
                    mediaLibrary$deleteTracksNow$12.L$9 = track2;
                    mediaLibrary$deleteTracksNow$12.L$10 = str;
                    mediaLibrary$deleteTracksNow$12.L$11 = googleDriveManager3;
                    mediaLibrary$deleteTracksNow$12.Z$0 = z3;
                    mediaLibrary$deleteTracksNow$12.I$0 = i15;
                    Ref$IntRef ref$IntRef19 = ref$IntRef7;
                    mediaLibrary$deleteTracksNow$12.I$1 = i6;
                    boolean z13 = z7;
                    mediaLibrary$deleteTracksNow$12.Z$1 = z13;
                    Ref$LongRef ref$LongRef7 = ref$LongRef4;
                    mediaLibrary$deleteTracksNow$12.label = 2;
                    obj2 = JobKt.withContext(defaultIoScheduler, mediaLibrary$deleteTracksNow$target$1, mediaLibrary$deleteTracksNow$12);
                    coroutineSingletons5 = coroutineSingletons4;
                    if (obj2 == coroutineSingletons5) {
                    }
                } else if (i == 2) {
                    boolean z14 = mediaLibrary$deleteTracksNow$1.Z$1;
                    int i16 = mediaLibrary$deleteTracksNow$1.I$1;
                    int i17 = mediaLibrary$deleteTracksNow$1.I$0;
                    z3 = mediaLibrary$deleteTracksNow$1.Z$0;
                    GoogleDriveManager googleDriveManager5 = mediaLibrary$deleteTracksNow$1.L$11;
                    String str5 = mediaLibrary$deleteTracksNow$1.L$10;
                    Track track4 = mediaLibrary$deleteTracksNow$1.L$9;
                    Iterator it11 = mediaLibrary$deleteTracksNow$1.L$8;
                    ArrayList arrayList19 = mediaLibrary$deleteTracksNow$1.L$7;
                    ?? r122 = mediaLibrary$deleteTracksNow$1.L$6;
                    arrayList8 = mediaLibrary$deleteTracksNow$1.L$5;
                    ref$LongRef3 = mediaLibrary$deleteTracksNow$1.L$4;
                    Ref$IntRef ref$IntRef20 = (Ref$IntRef) mediaLibrary$deleteTracksNow$1.L$3;
                    Ref$IntRef ref$IntRef21 = (Ref$IntRef) mediaLibrary$deleteTracksNow$1.L$2;
                    Function2 function25 = (Function2) mediaLibrary$deleteTracksNow$1.L$1;
                    MediaLibrary mediaLibrary6 = (MediaLibrary) mediaLibrary$deleteTracksNow$1.L$0;
                    ResultKt.throwOnFailure(obj4);
                    i6 = i16;
                    z6 = z14;
                    obj2 = obj4;
                    coroutineSingletons3 = coroutineSingletons10;
                    it4 = it11;
                    arrayList11 = arrayList19;
                    i7 = i17;
                    track = track4;
                    function24 = function25;
                    str3 = str5;
                    mediaLibrary$deleteTracksNow$14 = mediaLibrary$deleteTracksNow$1;
                    mediaLibrary5 = mediaLibrary6;
                    arrayList12 = r122;
                    ref$IntRef4 = ref$IntRef20;
                    googleDriveManager3 = googleDriveManager5;
                    ref$IntRef5 = ref$IntRef21;
                    file2 = (File) obj2;
                    if (file2 != null) {
                    }
                } else {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            arrayList15 = (ArrayList) mediaLibrary$deleteTracksNow$1.L$3;
                            ref$LongRef5 = (Ref$LongRef) mediaLibrary$deleteTracksNow$1.L$2;
                            ref$IntRef12 = (Ref$IntRef) mediaLibrary$deleteTracksNow$1.L$1;
                            ref$IntRef11 = (Ref$IntRef) mediaLibrary$deleteTracksNow$1.L$0;
                            try {
                                ResultKt.throwOnFailure(obj4);
                            } catch (Throwable th3) {
                                th = th3;
                                ResultKt.createFailure(th);
                                arrayList2 = arrayList15;
                                ref$LongRef = ref$LongRef5;
                                ref$IntRef = ref$IntRef12;
                                ref$IntRef13 = ref$IntRef11;
                                return new SongDeleteReport(ref$IntRef13.element, ref$IntRef.element, CollectionsKt.toList(arrayList2), ref$LongRef.element);
                            }
                            arrayList2 = arrayList15;
                            ref$LongRef = ref$LongRef5;
                            ref$IntRef = ref$IntRef12;
                            ref$IntRef13 = ref$IntRef11;
                            return new SongDeleteReport(ref$IntRef13.element, ref$IntRef.element, CollectionsKt.toList(arrayList2), ref$LongRef.element);
                        }
                        long j = mediaLibrary$deleteTracksNow$1.J$0;
                        boolean z15 = mediaLibrary$deleteTracksNow$1.Z$1;
                        int i18 = mediaLibrary$deleteTracksNow$1.I$1;
                        int i19 = mediaLibrary$deleteTracksNow$1.I$0;
                        boolean z16 = mediaLibrary$deleteTracksNow$1.Z$0;
                        googleDriveManager2 = mediaLibrary$deleteTracksNow$1.L$11;
                        String str6 = mediaLibrary$deleteTracksNow$1.L$10;
                        Track track5 = mediaLibrary$deleteTracksNow$1.L$9;
                        Iterator it12 = mediaLibrary$deleteTracksNow$1.L$8;
                        ArrayList arrayList20 = mediaLibrary$deleteTracksNow$1.L$7;
                        ?? r11 = mediaLibrary$deleteTracksNow$1.L$6;
                        ArrayList arrayList21 = mediaLibrary$deleteTracksNow$1.L$5;
                        Ref$LongRef ref$LongRef8 = mediaLibrary$deleteTracksNow$1.L$4;
                        Ref$IntRef ref$IntRef22 = (Ref$IntRef) mediaLibrary$deleteTracksNow$1.L$3;
                        Ref$IntRef ref$IntRef23 = (Ref$IntRef) mediaLibrary$deleteTracksNow$1.L$2;
                        Function2 function26 = (Function2) mediaLibrary$deleteTracksNow$1.L$1;
                        MediaLibrary mediaLibrary7 = (MediaLibrary) mediaLibrary$deleteTracksNow$1.L$0;
                        ResultKt.throwOnFailure(obj4);
                        mediaLibrary4 = mediaLibrary7;
                        ArrayList arrayList22 = r11;
                        boolean z17 = z15;
                        String str7 = str6;
                        Function2 function27 = function26;
                        track = track5;
                        long j2 = j;
                        ref$IntRef4 = ref$IntRef22;
                        ref$IntRef5 = ref$IntRef23;
                        arrayList8 = arrayList21;
                        z2 = z16;
                        it3 = it12;
                        MediaLibrary$deleteTracksNow$1 mediaLibrary$deleteTracksNow$15 = mediaLibrary$deleteTracksNow$1;
                        ArrayList arrayList23 = arrayList20;
                        i2 = i19;
                        ref$LongRef3 = ref$LongRef8;
                        FileRemover$Outcome fileRemover$Outcome = (FileRemover$Outcome) obj4;
                        int i20 = i18;
                        boolean z18 = fileRemover$Outcome instanceof FileRemover$Outcome.Removed;
                        MediaLibrary$deleteTracksNow$1 mediaLibrary$deleteTracksNow$16 = mediaLibrary$deleteTracksNow$15;
                        if (!z18 || (fileRemover$Outcome instanceof FileRemover$Outcome.AlreadyGone)) {
                            arrayList23.add(track);
                            ref$IntRef5.element++;
                            ref$IntRef15 = ref$IntRef5;
                            if (z18) {
                                ref$LongRef3.element += j2;
                            }
                            if (z17) {
                                if (googleDriveManager2 != null) {
                                    String localPath = track.relativePath;
                                    Intrinsics.checkNotNullParameter(localPath, "localPath");
                                    DriveIndex driveIndex = googleDriveManager2.index;
                                    driveIndex.getClass();
                                    List driveFileIDs = driveIndex.driveFileIDs(localPath);
                                    if (!driveFileIDs.isEmpty()) {
                                        Map map = driveIndex.files;
                                        Set set = CollectionsKt.toSet(driveFileIDs);
                                        Intrinsics.checkNotNullParameter(map, "<this>");
                                        LinkedHashMap mutableMap = MapsKt__MapsKt.toMutableMap(map);
                                        Set keySet = mutableMap.keySet();
                                        Intrinsics.checkNotNullParameter(keySet, "<this>");
                                        keySet.removeAll(CollectionsKt__MutableCollectionsKt.convertToListIfNotCollection(set));
                                        driveIndex.files = MapsKt__MapsKt.optimizeReadOnlyMap(mutableMap);
                                        if (!z2) {
                                            driveIndex.ignoredIDs = SetsKt.plus(driveIndex.ignoredIDs, driveFileIDs);
                                        }
                                        driveIndex.journalForgotten(driveFileIDs);
                                        driveIndex.save();
                                        googleDriveManager2.publishIndex();
                                    }
                                }
                                i3 = i20;
                                mediaLibrary$deleteTracksNow$12 = mediaLibrary$deleteTracksNow$16;
                                ref$IntRef2 = ref$IntRef15;
                                ref$IntRef = ref$IntRef4;
                                arrayList2 = arrayList8;
                                ref$LongRef = ref$LongRef3;
                                it = it3;
                                arrayList3 = arrayList22;
                                mediaLibrary = mediaLibrary4;
                                i2 = 1;
                                arrayList4 = arrayList23;
                                function22 = function27;
                                while (it.hasNext()) {
                                    int i21 = i3 + 1;
                                    Track track6 = (Track) it.next();
                                    CoroutineSingletons coroutineSingletons11 = coroutineSingletons10;
                                    if (function22 != null) {
                                        i10 = i21;
                                        function22.invoke(new Integer(i3), new Integer(arrayList3.size()));
                                    } else {
                                        i10 = i21;
                                    }
                                    String m = Scale$$ExternalSyntheticOutline0.m("“", track6.getDisplayTitle(), "”");
                                    boolean isDriveTrack = mediaLibrary.isDriveTrack(track6);
                                    googleDriveManager3 = mediaLibrary.drive;
                                    if (isDriveTrack && z2) {
                                        z9 = isDriveTrack;
                                        if (googleDriveManager3 != null) {
                                            String forLocalPath = track6.relativePath;
                                            int i22 = i2;
                                            Intrinsics.checkNotNullParameter(forLocalPath, "forLocalPath");
                                            if (googleDriveManager3.index.driveFileIDs(forLocalPath).isEmpty()) {
                                                z10 = z2;
                                                it7 = it;
                                                coroutineSingletons9 = coroutineSingletons11;
                                                i2 = i22;
                                            } else {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            mediaLibrary$deleteTracksNow$12.L$0 = mediaLibrary;
                                                                            mediaLibrary$deleteTracksNow$12.L$1 = function22;
                                                                            mediaLibrary$deleteTracksNow$12.L$2 = ref$IntRef2;
                                                                            mediaLibrary$deleteTracksNow$12.L$3 = ref$IntRef;
                                                                            mediaLibrary$deleteTracksNow$12.L$4 = ref$LongRef;
                                                                            mediaLibrary$deleteTracksNow$12.L$5 = arrayList2;
                                                                            mediaLibrary$deleteTracksNow$12.L$6 = arrayList3;
                                                                            mediaLibrary$deleteTracksNow$12.L$7 = arrayList4;
                                                                            mediaLibrary$deleteTracksNow$12.L$8 = it;
                                                                            mediaLibrary$deleteTracksNow$12.L$9 = track6;
                                                                            mediaLibrary$deleteTracksNow$12.L$10 = m;
                                                                            mediaLibrary$deleteTracksNow$12.L$11 = googleDriveManager3;
                                                                            mediaLibrary$deleteTracksNow$12.Z$0 = z2;
                                                                            mediaLibrary$deleteTracksNow$12.I$0 = i2;
                                                                            mediaLibrary$deleteTracksNow$12.I$1 = i11;
                                                                            Object onMain = googleDriveManager3.onMain(new GoogleDriveAuth$accessToken$2(googleDriveManager3, str4, null), mediaLibrary$deleteTracksNow$12);
                                                                            coroutineSingletons = coroutineSingletons11;
                                                                            if (onMain != coroutineSingletons) {
                                                                                try {
                                                                                    onMain = Unit.INSTANCE;
                                                                                } catch (Throwable th4) {
                                                                                    th = th4;
                                                                                    it = it8;
                                                                                    MediaLibrary mediaLibrary8 = mediaLibrary;
                                                                                    Ref$LongRef ref$LongRef9 = ref$LongRef;
                                                                                    int i23 = i10;
                                                                                    MediaLibrary$deleteTracksNow$1 mediaLibrary$deleteTracksNow$17 = mediaLibrary$deleteTracksNow$12;
                                                                                    ArrayList arrayList24 = arrayList3;
                                                                                    ArrayList arrayList25 = arrayList2;
                                                                                    boolean z19 = z11;
                                                                                    googleDriveManager3.getClass();
                                                                                    int i24 = DriveError.$r8$clinit;
                                                                                    arrayList25.add(m + " wasn't deleted: Google Drive said no. " + Bitmaps.message(th));
                                                                                    i3 = i23;
                                                                                    mediaLibrary$deleteTracksNow$12 = mediaLibrary$deleteTracksNow$17;
                                                                                    ref$LongRef = ref$LongRef9;
                                                                                    mediaLibrary = mediaLibrary8;
                                                                                    coroutineSingletons10 = coroutineSingletons;
                                                                                    z2 = z19;
                                                                                    arrayList2 = arrayList25;
                                                                                    arrayList3 = arrayList24;
                                                                                }
                                                                            }
                                                                            if (onMain == coroutineSingletons) {
                                                                                return coroutineSingletons;
                                                                            }
                                                                            z8 = z9;
                                                                            mediaLibrary2 = mediaLibrary;
                                                                            function23 = function22;
                                                                            ref$IntRef8 = ref$IntRef2;
                                                                            mediaLibrary$deleteTracksNow$1 = mediaLibrary$deleteTracksNow$12;
                                                                            i9 = i2;
                                                                            arrayList7 = arrayList4;
                                                                            arrayList14 = arrayList3;
                                                                            track2 = track6;
                                                                            googleDriveManager = googleDriveManager3;
                                                                            i4 = i10;
                                                                            arrayList5 = arrayList2;
                                                                            ref$LongRef2 = ref$LongRef;
                                                                            ref$IntRef3 = ref$IntRef;
                                                                            z3 = z11;
                                                                            it2 = it8;
                                                                            str = m;
                                                                            try {
                                                                            } catch (Throwable th5) {
                                                                                th = th5;
                                                                                mediaLibrary$deleteTracksNow$13 = mediaLibrary$deleteTracksNow$1;
                                                                                i2 = i9;
                                                                                ref$IntRef2 = ref$IntRef8;
                                                                                arrayList6 = arrayList14;
                                                                                function22 = function23;
                                                                                ArrayList arrayList172 = arrayList7;
                                                                                it = it2;
                                                                                ref$IntRef = ref$IntRef3;
                                                                                ArrayList arrayList182 = arrayList6;
                                                                                arrayList4 = arrayList172;
                                                                                googleDriveManager.getClass();
                                                                                int i142 = DriveError.$r8$clinit;
                                                                                arrayList5.add(str + " wasn't deleted: Google Drive said no. " + Bitmaps.message(th));
                                                                                i3 = i4;
                                                                                mediaLibrary$deleteTracksNow$12 = mediaLibrary$deleteTracksNow$13;
                                                                                ref$LongRef = ref$LongRef2;
                                                                                mediaLibrary = mediaLibrary2;
                                                                                coroutineSingletons10 = coroutineSingletons;
                                                                                z2 = z3;
                                                                                arrayList2 = arrayList5;
                                                                                arrayList3 = arrayList182;
                                                                                while (it.hasNext()) {
                                                                                }
                                                                                if (function22 != null) {
                                                                                }
                                                                                mediaLibrary.getClass();
                                                                                if (arrayList4.isEmpty()) {
                                                                                }
                                                                                coroutineSingletons6 = coroutineSingletons10;
                                                                                ref$IntRef9 = ref$IntRef2;
                                                                                mediaLibrary.forget(arrayList4);
                                                                                if (i2 != 0) {
                                                                                }
                                                                                ref$IntRef13 = ref$IntRef9;
                                                                                return new SongDeleteReport(ref$IntRef13.element, ref$IntRef.element, CollectionsKt.toList(arrayList2), ref$LongRef.element);
                                                                            }
                                                                            ref$IntRef3.element++;
                                                                            coroutineSingletons4 = coroutineSingletons;
                                                                            ref$LongRef4 = ref$LongRef2;
                                                                            arrayList13 = arrayList5;
                                                                            arrayList3 = arrayList14;
                                                                            arrayList4 = arrayList7;
                                                                            it5 = it2;
                                                                            i8 = i9;
                                                                            function24 = function23;
                                                                            i6 = i4;
                                                                            ref$IntRef6 = ref$IntRef3;
                                                                            googleDriveManager3 = googleDriveManager;
                                                                            mediaLibrary$deleteTracksNow$12 = mediaLibrary$deleteTracksNow$1;
                                                                            mediaLibrary5 = mediaLibrary2;
                                                                            Ref$IntRef ref$IntRef182 = ref$IntRef8;
                                                                            z7 = z8;
                                                                            ref$IntRef7 = ref$IntRef182;
                                                                            DefaultIoScheduler defaultIoScheduler2 = mediaLibrary5.env.io;
                                                                            int i152 = i8;
                                                                            MediaLibrary$deleteTracksNow$target$1 mediaLibrary$deleteTracksNow$target$12 = new MediaLibrary$deleteTracksNow$target$1(mediaLibrary5, track2, null);
                                                                            mediaLibrary$deleteTracksNow$12.L$0 = mediaLibrary5;
                                                                            mediaLibrary$deleteTracksNow$12.L$1 = function24;
                                                                            mediaLibrary$deleteTracksNow$12.L$2 = ref$IntRef7;
                                                                            mediaLibrary$deleteTracksNow$12.L$3 = ref$IntRef6;
                                                                            mediaLibrary$deleteTracksNow$12.L$4 = ref$LongRef4;
                                                                            mediaLibrary$deleteTracksNow$12.L$5 = arrayList13;
                                                                            mediaLibrary$deleteTracksNow$12.L$6 = arrayList3;
                                                                            mediaLibrary$deleteTracksNow$12.L$7 = arrayList4;
                                                                            mediaLibrary$deleteTracksNow$12.L$8 = it5;
                                                                            mediaLibrary$deleteTracksNow$12.L$9 = track2;
                                                                            mediaLibrary$deleteTracksNow$12.L$10 = str;
                                                                            mediaLibrary$deleteTracksNow$12.L$11 = googleDriveManager3;
                                                                            mediaLibrary$deleteTracksNow$12.Z$0 = z3;
                                                                            mediaLibrary$deleteTracksNow$12.I$0 = i152;
                                                                            Ref$IntRef ref$IntRef192 = ref$IntRef7;
                                                                            mediaLibrary$deleteTracksNow$12.I$1 = i6;
                                                                            boolean z132 = z7;
                                                                            mediaLibrary$deleteTracksNow$12.Z$1 = z132;
                                                                            Ref$LongRef ref$LongRef72 = ref$LongRef4;
                                                                            mediaLibrary$deleteTracksNow$12.label = 2;
                                                                            obj2 = JobKt.withContext(defaultIoScheduler2, mediaLibrary$deleteTracksNow$target$12, mediaLibrary$deleteTracksNow$12);
                                                                            coroutineSingletons5 = coroutineSingletons4;
                                                                            if (obj2 == coroutineSingletons5) {
                                                                                return coroutineSingletons5;
                                                                            }
                                                                            coroutineSingletons3 = coroutineSingletons5;
                                                                            it4 = it5;
                                                                            i7 = i152;
                                                                            track = track2;
                                                                            str3 = str;
                                                                            mediaLibrary$deleteTracksNow$14 = mediaLibrary$deleteTracksNow$12;
                                                                            ref$IntRef5 = ref$IntRef192;
                                                                            z6 = z132;
                                                                            arrayList12 = arrayList3;
                                                                            arrayList8 = arrayList13;
                                                                            ref$LongRef3 = ref$LongRef72;
                                                                            ArrayList arrayList26 = arrayList4;
                                                                            ref$IntRef4 = ref$IntRef6;
                                                                            arrayList11 = arrayList26;
                                                                            file2 = (File) obj2;
                                                                            if (file2 != null) {
                                                                                arrayList8.add(str3 + ": Sonora can't reach this file right now.");
                                                                                z2 = z3;
                                                                                i2 = i7;
                                                                                ref$IntRef = ref$IntRef4;
                                                                                arrayList2 = arrayList8;
                                                                                arrayList3 = arrayList12;
                                                                                arrayList4 = arrayList11;
                                                                                mediaLibrary = mediaLibrary5;
                                                                                it = it4;
                                                                                function22 = function24;
                                                                                ref$IntRef2 = ref$IntRef5;
                                                                                mediaLibrary$deleteTracksNow$12 = mediaLibrary$deleteTracksNow$14;
                                                                                ref$LongRef = ref$LongRef3;
                                                                                coroutineSingletons10 = coroutineSingletons3;
                                                                                i3 = i6;
                                                                                while (it.hasNext()) {
                                                                                }
                                                                            } else {
                                                                                int i25 = i7;
                                                                                DefaultIoScheduler defaultIoScheduler3 = mediaLibrary5.env.io;
                                                                                boolean z20 = z3;
                                                                                MediaLibrary$deleteTracksNow$size$1 mediaLibrary$deleteTracksNow$size$1 = new MediaLibrary$deleteTracksNow$size$1(file2, null);
                                                                                mediaLibrary$deleteTracksNow$14.L$0 = mediaLibrary5;
                                                                                mediaLibrary$deleteTracksNow$14.L$1 = function24;
                                                                                mediaLibrary$deleteTracksNow$14.L$2 = ref$IntRef5;
                                                                                mediaLibrary$deleteTracksNow$14.L$3 = ref$IntRef4;
                                                                                mediaLibrary$deleteTracksNow$14.L$4 = ref$LongRef3;
                                                                                mediaLibrary$deleteTracksNow$14.L$5 = arrayList8;
                                                                                mediaLibrary$deleteTracksNow$14.L$6 = arrayList12;
                                                                                mediaLibrary$deleteTracksNow$14.L$7 = arrayList11;
                                                                                mediaLibrary$deleteTracksNow$14.L$8 = it4;
                                                                                mediaLibrary$deleteTracksNow$14.L$9 = track;
                                                                                mediaLibrary$deleteTracksNow$14.L$10 = str3;
                                                                                mediaLibrary$deleteTracksNow$14.L$11 = googleDriveManager3;
                                                                                mediaLibrary$deleteTracksNow$14.L$12 = file2;
                                                                                mediaLibrary$deleteTracksNow$14.Z$0 = z20;
                                                                                ArrayList arrayList27 = arrayList12;
                                                                                mediaLibrary$deleteTracksNow$14.I$0 = i25;
                                                                                mediaLibrary$deleteTracksNow$14.I$1 = i6;
                                                                                boolean z21 = z6;
                                                                                mediaLibrary$deleteTracksNow$14.Z$1 = z21;
                                                                                mediaLibrary$deleteTracksNow$14.label = 3;
                                                                                obj = JobKt.withContext(defaultIoScheduler3, mediaLibrary$deleteTracksNow$size$1, mediaLibrary$deleteTracksNow$14);
                                                                                CoroutineSingletons coroutineSingletons12 = coroutineSingletons3;
                                                                                if (obj == coroutineSingletons12) {
                                                                                    return coroutineSingletons12;
                                                                                }
                                                                                z4 = z21;
                                                                                mediaLibrary3 = mediaLibrary5;
                                                                                mediaLibrary$deleteTracksNow$1 = mediaLibrary$deleteTracksNow$14;
                                                                                coroutineSingletons2 = coroutineSingletons12;
                                                                                i5 = i25;
                                                                                arrayList9 = arrayList11;
                                                                                z5 = z20;
                                                                                str2 = str3;
                                                                                googleDriveManager2 = googleDriveManager3;
                                                                                file = file2;
                                                                                it3 = it4;
                                                                                arrayList10 = arrayList27;
                                                                                String str8 = str2;
                                                                                long longValue = ((Number) obj).longValue();
                                                                                DefaultIoScheduler defaultIoScheduler4 = mediaLibrary3.env.io;
                                                                                MediaLibrary$deleteTracksNow$outcome$1 mediaLibrary$deleteTracksNow$outcome$1 = new MediaLibrary$deleteTracksNow$outcome$1(file, null);
                                                                                mediaLibrary$deleteTracksNow$1.L$0 = mediaLibrary3;
                                                                                mediaLibrary$deleteTracksNow$1.L$1 = function24;
                                                                                mediaLibrary$deleteTracksNow$1.L$2 = ref$IntRef5;
                                                                                mediaLibrary$deleteTracksNow$1.L$3 = ref$IntRef4;
                                                                                mediaLibrary$deleteTracksNow$1.L$4 = ref$LongRef3;
                                                                                mediaLibrary$deleteTracksNow$1.L$5 = arrayList8;
                                                                                mediaLibrary$deleteTracksNow$1.L$6 = arrayList10;
                                                                                mediaLibrary$deleteTracksNow$1.L$7 = arrayList9;
                                                                                mediaLibrary$deleteTracksNow$1.L$8 = it3;
                                                                                mediaLibrary$deleteTracksNow$1.L$9 = track;
                                                                                mediaLibrary$deleteTracksNow$1.L$10 = str8;
                                                                                mediaLibrary$deleteTracksNow$1.L$11 = googleDriveManager2;
                                                                                mediaLibrary$deleteTracksNow$1.L$12 = null;
                                                                                mediaLibrary$deleteTracksNow$1.Z$0 = z5;
                                                                                int i26 = i5;
                                                                                mediaLibrary$deleteTracksNow$1.I$0 = i26;
                                                                                mediaLibrary4 = mediaLibrary3;
                                                                                mediaLibrary$deleteTracksNow$1.I$1 = i6;
                                                                                boolean z22 = z4;
                                                                                mediaLibrary$deleteTracksNow$1.Z$1 = z22;
                                                                                mediaLibrary$deleteTracksNow$1.J$0 = longValue;
                                                                                ArrayList arrayList28 = arrayList10;
                                                                                mediaLibrary$deleteTracksNow$1.label = 4;
                                                                                withContext = JobKt.withContext(defaultIoScheduler4, mediaLibrary$deleteTracksNow$outcome$1, mediaLibrary$deleteTracksNow$1);
                                                                                coroutineSingletons10 = coroutineSingletons2;
                                                                                if (withContext != coroutineSingletons10) {
                                                                                    return coroutineSingletons10;
                                                                                }
                                                                                int i27 = i6;
                                                                                arrayList22 = arrayList28;
                                                                                function27 = function24;
                                                                                i18 = i27;
                                                                                obj4 = withContext;
                                                                                z2 = z5;
                                                                                z17 = z22;
                                                                                mediaLibrary$deleteTracksNow$15 = mediaLibrary$deleteTracksNow$1;
                                                                                arrayList23 = arrayList9;
                                                                                str7 = str8;
                                                                                i2 = i26;
                                                                                j2 = longValue;
                                                                                FileRemover$Outcome fileRemover$Outcome2 = (FileRemover$Outcome) obj4;
                                                                                int i202 = i18;
                                                                                boolean z182 = fileRemover$Outcome2 instanceof FileRemover$Outcome.Removed;
                                                                                MediaLibrary$deleteTracksNow$1 mediaLibrary$deleteTracksNow$162 = mediaLibrary$deleteTracksNow$15;
                                                                                if (z182) {
                                                                                }
                                                                                arrayList23.add(track);
                                                                                ref$IntRef5.element++;
                                                                                ref$IntRef15 = ref$IntRef5;
                                                                                if (z182) {
                                                                                }
                                                                                if (z17) {
                                                                                }
                                                                            }
                                                                        } catch (Throwable th6) {
                                                                            th = th6;
                                                                            it8 = it;
                                                                        }
                                                                        mediaLibrary$deleteTracksNow$12.Z$1 = z9;
                                                                        mediaLibrary$deleteTracksNow$12.label = 1;
                                                                    } catch (Throwable th7) {
                                                                        th = th7;
                                                                        z11 = z2;
                                                                        coroutineSingletons = coroutineSingletons11;
                                                                        i2 = i22;
                                                                    }
                                                                    str4 = track6.relativePath;
                                                                } catch (Throwable th8) {
                                                                    th = th8;
                                                                    coroutineSingletons = coroutineSingletons11;
                                                                    MediaLibrary mediaLibrary82 = mediaLibrary;
                                                                    Ref$LongRef ref$LongRef92 = ref$LongRef;
                                                                    int i232 = i10;
                                                                    MediaLibrary$deleteTracksNow$1 mediaLibrary$deleteTracksNow$172 = mediaLibrary$deleteTracksNow$12;
                                                                    ArrayList arrayList242 = arrayList3;
                                                                    ArrayList arrayList252 = arrayList2;
                                                                    boolean z192 = z11;
                                                                    googleDriveManager3.getClass();
                                                                    int i242 = DriveError.$r8$clinit;
                                                                    arrayList252.add(m + " wasn't deleted: Google Drive said no. " + Bitmaps.message(th));
                                                                    i3 = i232;
                                                                    mediaLibrary$deleteTracksNow$12 = mediaLibrary$deleteTracksNow$172;
                                                                    ref$LongRef = ref$LongRef92;
                                                                    mediaLibrary = mediaLibrary82;
                                                                    coroutineSingletons10 = coroutineSingletons;
                                                                    z2 = z192;
                                                                    arrayList2 = arrayList252;
                                                                    arrayList3 = arrayList242;
                                                                }
                                                                i10 = i11;
                                                            } catch (Throwable th9) {
                                                                th = th9;
                                                                i10 = i11;
                                                            }
                                                            z11 = z2;
                                                            i11 = i10;
                                                        } catch (Throwable th10) {
                                                            th = th10;
                                                            z11 = z2;
                                                            it8 = it;
                                                            coroutineSingletons = coroutineSingletons11;
                                                            i2 = i22;
                                                        }
                                                    } catch (Throwable th11) {
                                                        th = th11;
                                                        coroutineSingletons = coroutineSingletons11;
                                                        it = it8;
                                                        MediaLibrary mediaLibrary822 = mediaLibrary;
                                                        Ref$LongRef ref$LongRef922 = ref$LongRef;
                                                        int i2322 = i10;
                                                        MediaLibrary$deleteTracksNow$1 mediaLibrary$deleteTracksNow$1722 = mediaLibrary$deleteTracksNow$12;
                                                        ArrayList arrayList2422 = arrayList3;
                                                        ArrayList arrayList2522 = arrayList2;
                                                        boolean z1922 = z11;
                                                        googleDriveManager3.getClass();
                                                        int i2422 = DriveError.$r8$clinit;
                                                        arrayList2522.add(m + " wasn't deleted: Google Drive said no. " + Bitmaps.message(th));
                                                        i3 = i2322;
                                                        mediaLibrary$deleteTracksNow$12 = mediaLibrary$deleteTracksNow$1722;
                                                        ref$LongRef = ref$LongRef922;
                                                        mediaLibrary = mediaLibrary822;
                                                        coroutineSingletons10 = coroutineSingletons;
                                                        z2 = z1922;
                                                        arrayList2 = arrayList2522;
                                                        arrayList3 = arrayList2422;
                                                    }
                                                    it8 = it;
                                                } catch (Throwable th12) {
                                                    th = th12;
                                                    z11 = z2;
                                                }
                                                i2 = i22;
                                            }
                                        } else {
                                            z10 = z2;
                                            it7 = it;
                                            coroutineSingletons9 = coroutineSingletons11;
                                        }
                                        arrayList2.add(m + ": Sonora no longer knows which Google Drive file this was, so it is still in Drive.");
                                    } else {
                                        z9 = isDriveTrack;
                                        z10 = z2;
                                        it7 = it;
                                        coroutineSingletons9 = coroutineSingletons11;
                                    }
                                    i6 = i10;
                                    z7 = z9;
                                    it5 = it7;
                                    coroutineSingletons4 = coroutineSingletons9;
                                    ref$IntRef7 = ref$IntRef2;
                                    ref$LongRef4 = ref$LongRef;
                                    function24 = function22;
                                    str = m;
                                    mediaLibrary5 = mediaLibrary;
                                    ref$IntRef6 = ref$IntRef;
                                    i8 = i2;
                                    track2 = track6;
                                    arrayList13 = arrayList2;
                                    z3 = z10;
                                    DefaultIoScheduler defaultIoScheduler22 = mediaLibrary5.env.io;
                                    int i1522 = i8;
                                    MediaLibrary$deleteTracksNow$target$1 mediaLibrary$deleteTracksNow$target$122 = new MediaLibrary$deleteTracksNow$target$1(mediaLibrary5, track2, null);
                                    mediaLibrary$deleteTracksNow$12.L$0 = mediaLibrary5;
                                    mediaLibrary$deleteTracksNow$12.L$1 = function24;
                                    mediaLibrary$deleteTracksNow$12.L$2 = ref$IntRef7;
                                    mediaLibrary$deleteTracksNow$12.L$3 = ref$IntRef6;
                                    mediaLibrary$deleteTracksNow$12.L$4 = ref$LongRef4;
                                    mediaLibrary$deleteTracksNow$12.L$5 = arrayList13;
                                    mediaLibrary$deleteTracksNow$12.L$6 = arrayList3;
                                    mediaLibrary$deleteTracksNow$12.L$7 = arrayList4;
                                    mediaLibrary$deleteTracksNow$12.L$8 = it5;
                                    mediaLibrary$deleteTracksNow$12.L$9 = track2;
                                    mediaLibrary$deleteTracksNow$12.L$10 = str;
                                    mediaLibrary$deleteTracksNow$12.L$11 = googleDriveManager3;
                                    mediaLibrary$deleteTracksNow$12.Z$0 = z3;
                                    mediaLibrary$deleteTracksNow$12.I$0 = i1522;
                                    Ref$IntRef ref$IntRef1922 = ref$IntRef7;
                                    mediaLibrary$deleteTracksNow$12.I$1 = i6;
                                    boolean z1322 = z7;
                                    mediaLibrary$deleteTracksNow$12.Z$1 = z1322;
                                    Ref$LongRef ref$LongRef722 = ref$LongRef4;
                                    mediaLibrary$deleteTracksNow$12.label = 2;
                                    obj2 = JobKt.withContext(defaultIoScheduler22, mediaLibrary$deleteTracksNow$target$122, mediaLibrary$deleteTracksNow$12);
                                    coroutineSingletons5 = coroutineSingletons4;
                                    if (obj2 == coroutineSingletons5) {
                                    }
                                }
                                if (function22 != null) {
                                    function22.invoke(new Integer(arrayList3.size()), new Integer(arrayList3.size()));
                                }
                                mediaLibrary.getClass();
                                if (!arrayList4.isEmpty() || mediaLibrary.getMergedGroups().isEmpty()) {
                                    coroutineSingletons6 = coroutineSingletons10;
                                    ref$IntRef9 = ref$IntRef2;
                                } else {
                                    HashSet hashSet3 = new HashSet();
                                    Iterator it13 = arrayList4.iterator();
                                    while (it13.hasNext()) {
                                        hashSet3.add(((Track) it13.next()).id);
                                    }
                                    HashMap hashMap = new HashMap();
                                    List<Track> list = mediaLibrary.hiddenTracks;
                                    Iterator it14 = mediaLibrary.getMergedGroups().iterator();
                                    while (it14.hasNext()) {
                                        MergedSongGroup mergedSongGroup = (MergedSongGroup) it14.next();
                                        if (!hashSet3.contains(mergedSongGroup.keeper) || (track3 = mediaLibrary.track(mergedSongGroup.keeper)) == null) {
                                            hashSet = hashSet3;
                                            coroutineSingletons8 = coroutineSingletons10;
                                            ref$IntRef14 = ref$IntRef2;
                                            it6 = it14;
                                        } else {
                                            ArrayList arrayList29 = mergedSongGroup.copies;
                                            ArrayList arrayList30 = new ArrayList();
                                            Iterator it15 = arrayList29.iterator();
                                            while (it15.hasNext()) {
                                                Iterator it16 = it14;
                                                Object next2 = it15.next();
                                                Iterator it17 = it15;
                                                if (!hashSet3.contains((String) next2)) {
                                                    arrayList30.add(next2);
                                                }
                                                it14 = it16;
                                                it15 = it17;
                                            }
                                            it6 = it14;
                                            ArrayList arrayList31 = new ArrayList();
                                            Iterator it18 = arrayList30.iterator();
                                            while (it18.hasNext()) {
                                                Track track7 = mediaLibrary.track((String) it18.next());
                                                if (track7 != null) {
                                                    arrayList31.add(track7);
                                                }
                                            }
                                            if (arrayList31.isEmpty()) {
                                                hashSet = hashSet3;
                                                coroutineSingletons8 = coroutineSingletons10;
                                                ref$IntRef14 = ref$IntRef2;
                                            } else {
                                                Object obj5 = arrayList31.get(0);
                                                Iterator it19 = CollectionsKt.drop(1, arrayList31).iterator();
                                                while (it19.hasNext()) {
                                                    HashSet hashSet4 = hashSet3;
                                                    Track track8 = (Track) it19.next();
                                                    Pattern pattern = DuplicateFinder.featInBrackets;
                                                    Iterator it20 = it19;
                                                    if (DuplicateFinder.isBetter(track8, (Track) obj5)) {
                                                        it19 = it20;
                                                        obj5 = track8;
                                                        hashSet3 = hashSet4;
                                                    } else {
                                                        hashSet3 = hashSet4;
                                                        it19 = it20;
                                                    }
                                                }
                                                HashSet hashSet5 = hashSet3;
                                                HashSet hashSet6 = CollectionsKt.toHashSet(mediaLibrary.getDuplicateMemory().preferredKeepers);
                                                Iterator it21 = arrayList31.iterator();
                                                while (true) {
                                                    if (!it21.hasNext()) {
                                                        obj3 = null;
                                                        break;
                                                    }
                                                    Object next3 = it21.next();
                                                    Iterator it22 = it21;
                                                    if (hashSet6.contains(Okio.tagOverrideKey((Track) next3))) {
                                                        obj3 = next3;
                                                        break;
                                                    }
                                                    it21 = it22;
                                                }
                                                Track track9 = (Track) obj3;
                                                if (track9 != null) {
                                                    obj5 = track9;
                                                }
                                                Track track10 = (Track) obj5;
                                                Iterator it23 = ArraysKt.filterNotNull(new Long[]{track3.lastPlayed, track10.lastPlayed}).iterator();
                                                if (it23.hasNext()) {
                                                    comparable = (Comparable) it23.next();
                                                    while (it23.hasNext()) {
                                                        Comparable comparable2 = (Comparable) it23.next();
                                                        if (comparable.compareTo(comparable2) < 0) {
                                                            comparable = comparable2;
                                                        }
                                                    }
                                                } else {
                                                    comparable = null;
                                                }
                                                coroutineSingletons8 = coroutineSingletons10;
                                                ref$IntRef14 = ref$IntRef2;
                                                Track copy$default = Track.copy$default(track10, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, Math.max(track10.dateAdded, track3.dateAdded), 0L, track10.playCount + track3.playCount, (Long) comparable, Math.max(track10.rating, track3.rating), null, false, 1610612735, 12);
                                                ArrayList arrayList32 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                                                for (Track track11 : list) {
                                                    if (Intrinsics.areEqual(track11.id, copy$default.id)) {
                                                        track11 = copy$default;
                                                    }
                                                    arrayList32.add(track11);
                                                }
                                                hashMap.put(track3.id, copy$default.id);
                                                it14 = it6;
                                                hashSet3 = hashSet5;
                                                list = arrayList32;
                                                coroutineSingletons10 = coroutineSingletons8;
                                                ref$IntRef2 = ref$IntRef14;
                                            }
                                        }
                                        it14 = it6;
                                        hashSet3 = hashSet;
                                        coroutineSingletons10 = coroutineSingletons8;
                                        ref$IntRef2 = ref$IntRef14;
                                    }
                                    coroutineSingletons6 = coroutineSingletons10;
                                    ref$IntRef9 = ref$IntRef2;
                                    if (!hashMap.isEmpty()) {
                                        mediaLibrary.hiddenTracks = list;
                                        mediaLibrary.rebuildIndex();
                                        int size = mediaLibrary._playlists.size();
                                        for (int i28 = 0; i28 < size; i28++) {
                                            Playlist playlist = (Playlist) mediaLibrary._playlists.get(i28);
                                            List list2 = playlist.trackIds;
                                            if (list2 == null || !list2.isEmpty()) {
                                                Iterator it24 = list2.iterator();
                                                while (it24.hasNext()) {
                                                    if (hashMap.containsKey((String) it24.next())) {
                                                        SnapshotStateList snapshotStateList = mediaLibrary._playlists;
                                                        List<String> list3 = playlist.trackIds;
                                                        ArrayList arrayList33 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                                                        for (String str9 : list3) {
                                                            String str10 = (String) hashMap.get(str9);
                                                            if (str10 != null) {
                                                                str9 = str10;
                                                            }
                                                            arrayList33.add(str9);
                                                        }
                                                        snapshotStateList.set(i28, Playlist.copy$default(playlist, null, arrayList33, 0L, 59));
                                                    }
                                                }
                                            }
                                        }
                                        List recentlyPlayedIds = mediaLibrary.getRecentlyPlayedIds();
                                        if (recentlyPlayedIds == null || !recentlyPlayedIds.isEmpty()) {
                                            Iterator it25 = recentlyPlayedIds.iterator();
                                            while (true) {
                                                if (!it25.hasNext()) {
                                                    break;
                                                }
                                                if (hashMap.containsKey((String) it25.next())) {
                                                    HashSet hashSet7 = new HashSet();
                                                    List<String> recentlyPlayedIds2 = mediaLibrary.getRecentlyPlayedIds();
                                                    ArrayList arrayList34 = new ArrayList();
                                                    for (String str11 : recentlyPlayedIds2) {
                                                        String str12 = (String) hashMap.get(str11);
                                                        if (str12 == null) {
                                                            str12 = str11;
                                                        }
                                                        if (!hashSet7.add(str12)) {
                                                            str12 = null;
                                                        }
                                                        if (str12 != null) {
                                                            arrayList34.add(str12);
                                                        }
                                                    }
                                                    mediaLibrary.setRecentlyPlayedIds(arrayList34);
                                                }
                                            }
                                        }
                                    }
                                }
                                mediaLibrary.forget(arrayList4);
                                if (i2 != 0) {
                                    try {
                                        googleDriveManager4 = mediaLibrary.drive;
                                    } catch (Throwable th13) {
                                        th = th13;
                                        ref$IntRef10 = ref$IntRef9;
                                    }
                                    if (googleDriveManager4 != null) {
                                        ref$IntRef10 = ref$IntRef9;
                                        try {
                                            mediaLibrary$deleteTracksNow$12.L$0 = ref$IntRef10;
                                            mediaLibrary$deleteTracksNow$12.L$1 = ref$IntRef;
                                            mediaLibrary$deleteTracksNow$12.L$2 = ref$LongRef;
                                            mediaLibrary$deleteTracksNow$12.L$3 = arrayList2;
                                            mediaLibrary$deleteTracksNow$12.L$4 = null;
                                            mediaLibrary$deleteTracksNow$12.L$5 = null;
                                            mediaLibrary$deleteTracksNow$12.L$6 = null;
                                            mediaLibrary$deleteTracksNow$12.L$7 = null;
                                            mediaLibrary$deleteTracksNow$12.L$8 = null;
                                            mediaLibrary$deleteTracksNow$12.L$9 = null;
                                            mediaLibrary$deleteTracksNow$12.L$10 = null;
                                            mediaLibrary$deleteTracksNow$12.L$11 = null;
                                            mediaLibrary$deleteTracksNow$12.label = 5;
                                            coroutineSingletons7 = coroutineSingletons6;
                                        } catch (Throwable th14) {
                                            th = th14;
                                            ref$IntRef11 = ref$IntRef10;
                                            arrayList15 = arrayList2;
                                            ref$LongRef5 = ref$LongRef;
                                            ref$IntRef12 = ref$IntRef;
                                            ResultKt.createFailure(th);
                                            arrayList2 = arrayList15;
                                            ref$LongRef = ref$LongRef5;
                                            ref$IntRef = ref$IntRef12;
                                            ref$IntRef13 = ref$IntRef11;
                                            return new SongDeleteReport(ref$IntRef13.element, ref$IntRef.element, CollectionsKt.toList(arrayList2), ref$LongRef.element);
                                        }
                                        if (googleDriveManager4.refreshStorage(mediaLibrary$deleteTracksNow$12) == coroutineSingletons7) {
                                            return coroutineSingletons7;
                                        }
                                        ref$IntRef11 = ref$IntRef10;
                                        arrayList15 = arrayList2;
                                        ref$LongRef5 = ref$LongRef;
                                        ref$IntRef12 = ref$IntRef;
                                        arrayList2 = arrayList15;
                                        ref$LongRef = ref$LongRef5;
                                        ref$IntRef = ref$IntRef12;
                                        ref$IntRef13 = ref$IntRef11;
                                        return new SongDeleteReport(ref$IntRef13.element, ref$IntRef.element, CollectionsKt.toList(arrayList2), ref$LongRef.element);
                                    }
                                }
                                ref$IntRef13 = ref$IntRef9;
                                return new SongDeleteReport(ref$IntRef13.element, ref$IntRef.element, CollectionsKt.toList(arrayList2), ref$LongRef.element);
                            }
                        } else {
                            if (!(fileRemover$Outcome2 instanceof FileRemover$Outcome.Failed)) {
                                throw new HttpException();
                            }
                            arrayList8.add(str7 + ": " + ((FileRemover$Outcome.Failed) fileRemover$Outcome2).message);
                            ref$IntRef15 = ref$IntRef5;
                        }
                        i3 = i202;
                        mediaLibrary$deleteTracksNow$12 = mediaLibrary$deleteTracksNow$162;
                        ref$IntRef2 = ref$IntRef15;
                        ref$IntRef = ref$IntRef4;
                        arrayList2 = arrayList8;
                        ref$LongRef = ref$LongRef3;
                        it = it3;
                        arrayList3 = arrayList22;
                        mediaLibrary = mediaLibrary4;
                        arrayList4 = arrayList23;
                        function22 = function27;
                        while (it.hasNext()) {
                        }
                        if (function22 != null) {
                        }
                        mediaLibrary.getClass();
                        if (arrayList4.isEmpty()) {
                        }
                        coroutineSingletons6 = coroutineSingletons10;
                        ref$IntRef9 = ref$IntRef2;
                        mediaLibrary.forget(arrayList4);
                        if (i2 != 0) {
                        }
                        ref$IntRef13 = ref$IntRef9;
                        return new SongDeleteReport(ref$IntRef13.element, ref$IntRef.element, CollectionsKt.toList(arrayList2), ref$LongRef.element);
                    }
                    boolean z23 = mediaLibrary$deleteTracksNow$1.Z$1;
                    int i29 = mediaLibrary$deleteTracksNow$1.I$1;
                    int i30 = mediaLibrary$deleteTracksNow$1.I$0;
                    boolean z24 = mediaLibrary$deleteTracksNow$1.Z$0;
                    File file3 = mediaLibrary$deleteTracksNow$1.L$12;
                    GoogleDriveManager googleDriveManager6 = mediaLibrary$deleteTracksNow$1.L$11;
                    String str13 = mediaLibrary$deleteTracksNow$1.L$10;
                    track = mediaLibrary$deleteTracksNow$1.L$9;
                    Iterator it26 = mediaLibrary$deleteTracksNow$1.L$8;
                    ArrayList arrayList35 = mediaLibrary$deleteTracksNow$1.L$7;
                    ?? r13 = mediaLibrary$deleteTracksNow$1.L$6;
                    ArrayList arrayList36 = mediaLibrary$deleteTracksNow$1.L$5;
                    Ref$LongRef ref$LongRef10 = mediaLibrary$deleteTracksNow$1.L$4;
                    Ref$IntRef ref$IntRef24 = (Ref$IntRef) mediaLibrary$deleteTracksNow$1.L$3;
                    Ref$IntRef ref$IntRef25 = (Ref$IntRef) mediaLibrary$deleteTracksNow$1.L$2;
                    Function2 function28 = (Function2) mediaLibrary$deleteTracksNow$1.L$1;
                    mediaLibrary3 = (MediaLibrary) mediaLibrary$deleteTracksNow$1.L$0;
                    ResultKt.throwOnFailure(obj4);
                    i6 = i29;
                    i5 = i30;
                    z4 = z23;
                    function24 = function28;
                    obj = obj4;
                    coroutineSingletons2 = coroutineSingletons10;
                    str2 = str13;
                    arrayList10 = r13;
                    arrayList8 = arrayList36;
                    ref$LongRef3 = ref$LongRef10;
                    file = file3;
                    it3 = it26;
                    arrayList9 = arrayList35;
                    ref$IntRef4 = ref$IntRef24;
                    ref$IntRef5 = ref$IntRef25;
                    z5 = z24;
                    googleDriveManager2 = googleDriveManager6;
                    String str82 = str2;
                    long longValue2 = ((Number) obj).longValue();
                    DefaultIoScheduler defaultIoScheduler42 = mediaLibrary3.env.io;
                    MediaLibrary$deleteTracksNow$outcome$1 mediaLibrary$deleteTracksNow$outcome$12 = new MediaLibrary$deleteTracksNow$outcome$1(file, null);
                    mediaLibrary$deleteTracksNow$1.L$0 = mediaLibrary3;
                    mediaLibrary$deleteTracksNow$1.L$1 = function24;
                    mediaLibrary$deleteTracksNow$1.L$2 = ref$IntRef5;
                    mediaLibrary$deleteTracksNow$1.L$3 = ref$IntRef4;
                    mediaLibrary$deleteTracksNow$1.L$4 = ref$LongRef3;
                    mediaLibrary$deleteTracksNow$1.L$5 = arrayList8;
                    mediaLibrary$deleteTracksNow$1.L$6 = arrayList10;
                    mediaLibrary$deleteTracksNow$1.L$7 = arrayList9;
                    mediaLibrary$deleteTracksNow$1.L$8 = it3;
                    mediaLibrary$deleteTracksNow$1.L$9 = track;
                    mediaLibrary$deleteTracksNow$1.L$10 = str82;
                    mediaLibrary$deleteTracksNow$1.L$11 = googleDriveManager2;
                    mediaLibrary$deleteTracksNow$1.L$12 = null;
                    mediaLibrary$deleteTracksNow$1.Z$0 = z5;
                    int i262 = i5;
                    mediaLibrary$deleteTracksNow$1.I$0 = i262;
                    mediaLibrary4 = mediaLibrary3;
                    mediaLibrary$deleteTracksNow$1.I$1 = i6;
                    boolean z222 = z4;
                    mediaLibrary$deleteTracksNow$1.Z$1 = z222;
                    mediaLibrary$deleteTracksNow$1.J$0 = longValue2;
                    ArrayList arrayList282 = arrayList10;
                    mediaLibrary$deleteTracksNow$1.label = 4;
                    withContext = JobKt.withContext(defaultIoScheduler42, mediaLibrary$deleteTracksNow$outcome$12, mediaLibrary$deleteTracksNow$1);
                    coroutineSingletons10 = coroutineSingletons2;
                    if (withContext != coroutineSingletons10) {
                    }
                }
            }
        }
        mediaLibrary$deleteTracksNow$1 = new MediaLibrary$deleteTracksNow$1(this, continuationImpl);
        Object obj42 = mediaLibrary$deleteTracksNow$1.result;
        CoroutineSingletons coroutineSingletons102 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = mediaLibrary$deleteTracksNow$1.label;
        if (i != 0) {
        }
    }

    public final DuplicateCopiesSummary duplicateCopiesSummary(List list) {
        HashSet hashSet = list != null ? CollectionsKt.toHashSet(list) : null;
        int i = 0;
        long j = 0;
        int i2 = 0;
        for (MergedSongGroup mergedSongGroup : getMergedGroups()) {
            if (hashSet == null || hashSet.contains(mergedSongGroup.keeper)) {
                Iterator it = mergedSongGroup.copies.iterator();
                while (it.hasNext()) {
                    Track track = track((String) it.next());
                    if (track != null) {
                        i++;
                        j += Math.max(0L, track.fileSize);
                        if (isDriveTrack(track)) {
                            i2++;
                        }
                    }
                }
            }
        }
        return new DuplicateCopiesSummary(i, i2, j);
    }

    public final String ensureAppFolderRoot(String str, String str2) {
        Object obj;
        Iterator it = getRoots().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((FolderRoot) obj).appRelativePath, str)) {
                break;
            }
        }
        FolderRoot folderRoot = (FolderRoot) obj;
        if (folderRoot != null) {
            return folderRoot.id;
        }
        File file = (File) this.env.sonoraDir.invoke();
        if (str.length() != 0) {
            file = new File(file, str);
        }
        try {
            file.mkdirs();
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
        Iterator it2 = getRoots().iterator();
        int i = 0;
        while (true) {
            if (!it2.hasNext()) {
                i = -1;
                break;
            }
            FolderRoot folderRoot2 = (FolderRoot) it2.next();
            if (folderRoot2.appRelativePath == null && samePath(new File(folderRoot2.path), file)) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            FolderRoot copy$default = FolderRoot.copy$default((FolderRoot) getRoots().get(i), 0, str, 31);
            ArrayList mutableList = CollectionsKt.toMutableList((Collection) getRoots());
            mutableList.set(i, copy$default);
            setRoots(mutableList);
            save();
            return copy$default.id;
        }
        String path = file.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        FolderRoot folderRoot3 = new FolderRoot(str2, path, str);
        setRoots(CollectionsKt.plus(folderRoot3, getRoots()));
        adoptTracksInside(folderRoot3);
        save();
        return folderRoot3.id;
    }

    public final File file(Track track) {
        Object createFailure;
        Intrinsics.checkNotNullParameter(track, "track");
        File location = location(track);
        if (location != null) {
            try {
                createFailure = Boolean.valueOf(location.isFile());
            } catch (Throwable th) {
                createFailure = ResultKt.createFailure(th);
            }
            Object obj = Boolean.FALSE;
            if (createFailure instanceof Result.Failure) {
                createFailure = obj;
            }
            if (((Boolean) createFailure).booleanValue()) {
                return location;
            }
        }
        return null;
    }

    public final int fileCount(String str) {
        int i;
        AbstractPersistentList abstractPersistentList = this._tracks.getReadable$runtime_release().list;
        int i2 = 0;
        if (abstractPersistentList == null || !abstractPersistentList.isEmpty()) {
            Iterator<E> it = abstractPersistentList.iterator();
            i = 0;
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((Track) it.next()).rootId, str) && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                    throw null;
                }
            }
        } else {
            i = 0;
        }
        List list = this.hiddenTracks;
        if (list == null || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(((Track) it2.next()).rootId, str) && (i2 = i2 + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                    throw null;
                }
            }
        }
        return i + i2;
    }

    public final File folder(FolderRoot root) {
        File file = (File) this.env.sonoraDir.invoke();
        Intrinsics.checkNotNullParameter(root, "root");
        String str = root.appRelativePath;
        return str != null ? str.length() == 0 ? file : new File(file, str) : new File(root.path);
    }

    public final FolderNode folderTree() {
        ArrayList arrayList;
        List roots = getRoots();
        ArrayList plus = CollectionsKt.plus((Collection) this._tracks.getReadable$runtime_release().list, (Iterable) this.hiddenTracks);
        Intrinsics.checkNotNullParameter(roots, "roots");
        FolderNode folderNode = new FolderNode("__root__", "Library", null, "");
        HashMap hashMap = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = plus.iterator();
        while (it.hasNext()) {
            Track track = (Track) it.next();
            String str = track.rootId;
            if (str == null) {
                arrayList2.add(track);
            } else {
                Object obj = hashMap.get(str);
                if (obj == null) {
                    obj = new ArrayList();
                    hashMap.put(str, obj);
                }
                ((List) obj).add(track);
            }
        }
        Iterator it2 = roots.iterator();
        while (true) {
            boolean hasNext = it2.hasNext();
            arrayList = folderNode.children;
            if (!hasNext) {
                break;
            }
            FolderRoot folderRoot = (FolderRoot) it2.next();
            String str2 = folderRoot.id;
            FolderNode folderNode2 = new FolderNode(str2, folderRoot.displayName, str2, "");
            arrayList.add(folderNode2);
            HashMap hashMap2 = new HashMap();
            hashMap2.put("", folderNode2);
            String str3 = folderRoot.id;
            Iterable<Track> iterable = (List) hashMap.get(str3);
            if (iterable == null) {
                iterable = EmptyList.INSTANCE;
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
            for (Track track2 : iterable) {
                String lowerCase = track2.relativePath.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                arrayList3.add(new Pair(lowerCase, track2));
            }
            Iterator it3 = CollectionsKt.sortedWith(arrayList3, new ZipFilesKt$buildIndex$$inlined$sortedBy$1(6)).iterator();
            while (it3.hasNext()) {
                Track track3 = (Track) ((Pair) it3.next()).second;
                Collections.ensureNode(StringsKt.substringBeforeLast(track3.relativePath, '/', ""), str3, hashMap2).trackIds.add(track3.id);
            }
        }
        if (!arrayList2.isEmpty()) {
            FolderNode folderNode3 = new FolderNode("__imported__", "Imported Files", null, "");
            ArrayList arrayList4 = folderNode3.trackIds;
            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                arrayList5.add(((Track) it4.next()).id);
            }
            arrayList4.addAll(arrayList5);
            arrayList.add(folderNode3);
        }
        return folderNode;
    }

    public final void forget(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            hashSet.add(((Track) it.next()).id);
        }
        this.batchDepth++;
        try {
            AbstractPersistentList abstractPersistentList = this._tracks.getReadable$runtime_release().list;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : abstractPersistentList) {
                if (!hashSet.contains(((Track) obj).id)) {
                    arrayList2.add(obj);
                }
            }
            assignTracks(arrayList2);
            List list = this.hiddenTracks;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                if (!hashSet.contains(((Track) obj2).id)) {
                    arrayList3.add(obj2);
                }
            }
            this.hiddenTracks = arrayList3;
            int size = this._playlists.size();
            for (int i = 0; i < size; i++) {
                Playlist playlist = (Playlist) this._playlists.get(i);
                List list2 = playlist.trackIds;
                if (list2 == null || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (hashSet.contains((String) it2.next())) {
                            SnapshotStateList snapshotStateList = this._playlists;
                            List list3 = playlist.trackIds;
                            ArrayList arrayList4 = new ArrayList();
                            for (Object obj3 : list3) {
                                if (!hashSet.contains((String) obj3)) {
                                    arrayList4.add(obj3);
                                }
                            }
                            snapshotStateList.set(i, Playlist.copy$default(playlist, null, arrayList4, 0L, 59));
                        }
                    }
                }
            }
            List recentlyPlayedIds = getRecentlyPlayedIds();
            if (recentlyPlayedIds == null || !recentlyPlayedIds.isEmpty()) {
                Iterator it3 = recentlyPlayedIds.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    if (hashSet.contains((String) it3.next())) {
                        List recentlyPlayedIds2 = getRecentlyPlayedIds();
                        ArrayList arrayList5 = new ArrayList();
                        for (Object obj4 : recentlyPlayedIds2) {
                            if (!hashSet.contains((String) obj4)) {
                                arrayList5.add(obj4);
                            }
                        }
                        setRecentlyPlayedIds(arrayList5);
                    }
                }
            }
            Iterator it4 = arrayList.iterator();
            boolean z = false;
            while (it4.hasNext()) {
                String tagOverrideKey = Okio.tagOverrideKey((Track) it4.next());
                if (this.tagOverrideMap.remove(tagOverrideKey) != null) {
                    z = true;
                }
                if (this.artworkOverrideMap.remove(tagOverrideKey) != null) {
                    z = true;
                }
            }
            if (z) {
                saveOverrides();
            }
            DuplicateMemory duplicateMemory = getDuplicateMemory();
            HashSet hashSet2 = new HashSet();
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                hashSet2.add(Okio.tagOverrideKey((Track) it5.next()));
            }
            setDuplicateMemory(withoutFiles(duplicateMemory, hashSet2));
            rebuildIndex();
            refreshTrackCounts();
            reconcileDuplicates();
            saveDuplicates();
            save();
            int i2 = this.batchDepth - 1;
            this.batchDepth = i2;
            if (i2 == 0 && this.regroupWanted) {
                this.regroupWanted = false;
                regroup();
            }
            App$$ExternalSyntheticLambda3 app$$ExternalSyntheticLambda3 = this.onTracksForgotten;
            if (app$$ExternalSyntheticLambda3 != null) {
                app$$ExternalSyntheticLambda3.invoke();
            }
        } catch (Throwable th) {
            int i3 = this.batchDepth - 1;
            this.batchDepth = i3;
            if (i3 == 0 && this.regroupWanted) {
                this.regroupWanted = false;
                regroup();
            }
            throw th;
        }
    }

    public final DuplicateMemory getDuplicateMemory() {
        return (DuplicateMemory) this.duplicateMemory$delegate.getValue();
    }

    public final List getDuplicateQuestions() {
        return (List) this.duplicateQuestions$delegate.getValue();
    }

    public final List getMergedGroups() {
        return (List) this.mergedGroups$delegate.getValue();
    }

    public final List getRecentlyPlayedIds() {
        return (List) this.recentlyPlayedIds$delegate.getValue();
    }

    public final List getRoots() {
        return (List) this.roots$delegate.getValue();
    }

    public final double getTotalDuration() {
        Iterator<E> it = this._tracks.getReadable$runtime_release().list.iterator();
        double d = 0.0d;
        while (it.hasNext()) {
            d += ((Track) it.next()).duration;
        }
        return d;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ad A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object importFiles(List list, ContinuationImpl continuationImpl) {
        MediaLibrary$importFiles$1 mediaLibrary$importFiles$1;
        Object obj;
        CoroutineSingletons coroutineSingletons;
        int i;
        List list2;
        Iterator it;
        int i2;
        if (continuationImpl instanceof MediaLibrary$importFiles$1) {
            mediaLibrary$importFiles$1 = (MediaLibrary$importFiles$1) continuationImpl;
            int i3 = mediaLibrary$importFiles$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                mediaLibrary$importFiles$1.label = i3 - Integer.MIN_VALUE;
                obj = mediaLibrary$importFiles$1.result;
                coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = mediaLibrary$importFiles$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    DefaultIoScheduler defaultIoScheduler = this.env.io;
                    MediaLibrary$importFiles$sources$1 mediaLibrary$importFiles$sources$1 = new MediaLibrary$importFiles$sources$1(list, this, null);
                    mediaLibrary$importFiles$1.L$0 = this;
                    mediaLibrary$importFiles$1.label = 1;
                    obj = JobKt.withContext(defaultIoScheduler, mediaLibrary$importFiles$sources$1, mediaLibrary$importFiles$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i2 = mediaLibrary$importFiles$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        ImportFilesResult importFilesResult = (ImportFilesResult) obj;
                        return new ImportFilesResult(importFilesResult.added, importFilesResult.failed + i2);
                    }
                    this = mediaLibrary$importFiles$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                list2 = (List) obj;
                int i4 = 0;
                if (list2 != null || !list2.isEmpty()) {
                    it = list2.iterator();
                    while (it.hasNext()) {
                        if (((LibraryEnvironment.ImportSource) it.next()) == null && (i4 = i4 + 1) < 0) {
                            CollectionsKt__CollectionsKt.throwCountOverflow();
                            throw null;
                        }
                    }
                }
                Intrinsics.checkNotNullParameter(list2, "<this>");
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list2) {
                    if (obj2 != null) {
                        arrayList.add(obj2);
                    }
                }
                mediaLibrary$importFiles$1.L$0 = null;
                mediaLibrary$importFiles$1.I$0 = i4;
                mediaLibrary$importFiles$1.label = 2;
                obj = JobKt.withContext(this.env.main, new MediaLibrary$importSources$2(this, arrayList, null), mediaLibrary$importFiles$1);
                if (obj != coroutineSingletons) {
                    return coroutineSingletons;
                }
                i2 = i4;
                ImportFilesResult importFilesResult2 = (ImportFilesResult) obj;
                return new ImportFilesResult(importFilesResult2.added, importFilesResult2.failed + i2);
            }
        }
        mediaLibrary$importFiles$1 = new MediaLibrary$importFiles$1(this, continuationImpl);
        obj = mediaLibrary$importFiles$1.result;
        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = mediaLibrary$importFiles$1.label;
        if (i != 0) {
        }
        list2 = (List) obj;
        int i42 = 0;
        if (list2 != null) {
        }
        it = list2.iterator();
        while (it.hasNext()) {
        }
        Intrinsics.checkNotNullParameter(list2, "<this>");
        ArrayList arrayList2 = new ArrayList();
        while (r8.hasNext()) {
        }
        mediaLibrary$importFiles$1.L$0 = null;
        mediaLibrary$importFiles$1.I$0 = i42;
        mediaLibrary$importFiles$1.label = 2;
        obj = JobKt.withContext(this.env.main, new MediaLibrary$importSources$2(this, arrayList2, null), mediaLibrary$importFiles$1);
        if (obj != coroutineSingletons) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object indexFilesNow(String str, List list, ContinuationImpl continuationImpl) {
        MediaLibrary$indexFilesNow$1 mediaLibrary$indexFilesNow$1;
        int i;
        Object obj;
        List list2;
        File file;
        MediaLibrary mediaLibrary;
        String str2;
        ArrayList arrayList;
        List roots;
        Iterator it;
        MediaLibrary mediaLibrary2 = this;
        String str3 = str;
        if (continuationImpl instanceof MediaLibrary$indexFilesNow$1) {
            mediaLibrary$indexFilesNow$1 = (MediaLibrary$indexFilesNow$1) continuationImpl;
            int i2 = mediaLibrary$indexFilesNow$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mediaLibrary$indexFilesNow$1.label = i2 - Integer.MIN_VALUE;
                Object obj2 = mediaLibrary$indexFilesNow$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = mediaLibrary$indexFilesNow$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    Iterator it2 = getRoots().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it2.next();
                        if (Intrinsics.areEqual(((FolderRoot) obj).id, str3)) {
                            break;
                        }
                    }
                    FolderRoot folderRoot = (FolderRoot) obj;
                    if (folderRoot == null) {
                        return new Integer(0);
                    }
                    DefaultIoScheduler defaultIoScheduler = mediaLibrary2.env.io;
                    MediaLibrary$indexFilesNow$base$1 mediaLibrary$indexFilesNow$base$1 = new MediaLibrary$indexFilesNow$base$1(mediaLibrary2, folderRoot, null);
                    mediaLibrary$indexFilesNow$1.L$0 = mediaLibrary2;
                    mediaLibrary$indexFilesNow$1.L$1 = str3;
                    mediaLibrary$indexFilesNow$1.L$2 = list;
                    mediaLibrary$indexFilesNow$1.label = 1;
                    obj2 = JobKt.withContext(defaultIoScheduler, mediaLibrary$indexFilesNow$base$1, mediaLibrary$indexFilesNow$1);
                    if (obj2 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    list2 = list;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str2 = mediaLibrary$indexFilesNow$1.L$1;
                        mediaLibrary = mediaLibrary$indexFilesNow$1.L$0;
                        ResultKt.throwOnFailure(obj2);
                        arrayList = (ArrayList) obj2;
                        if (!arrayList.isEmpty() && ((roots = mediaLibrary.getRoots()) == null || !roots.isEmpty())) {
                            it = roots.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.areEqual(((FolderRoot) it.next()).id, str2)) {
                                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                                    Iterator it3 = arrayList.iterator();
                                    while (it3.hasNext()) {
                                        arrayList2.add(mediaLibrary.applyOverrides((Track) it3.next()));
                                    }
                                    mediaLibrary.batchDepth++;
                                    try {
                                        ArrayList arrayList3 = new ArrayList(mediaLibrary._tracks.getReadable$runtime_release().list);
                                        HashMap hashMap = new HashMap();
                                        Iterator it4 = arrayList3.iterator();
                                        int i3 = 0;
                                        while (it4.hasNext()) {
                                            int i4 = i3 + 1;
                                            Track track = (Track) it4.next();
                                            if (Intrinsics.areEqual(track.rootId, str2) && !track.isCueTrack()) {
                                                hashMap.putIfAbsent(track.relativePath, new Integer(i3));
                                            }
                                            i3 = i4;
                                        }
                                        Iterator it5 = arrayList2.iterator();
                                        int i5 = 0;
                                        while (it5.hasNext()) {
                                            Track track2 = (Track) it5.next();
                                            Integer num = (Integer) hashMap.get(track2.relativePath);
                                            if (num != null) {
                                                Track track3 = (Track) arrayList3.get(num.intValue());
                                                arrayList3.set(num.intValue(), Track.copy$default(track2, track3.id, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, track3.dateAdded, 0L, track3.playCount, track3.lastPlayed, track3.rating, null, false, 1610612734, 12));
                                            } else {
                                                hashMap.put(track2.relativePath, new Integer(arrayList3.size()));
                                                arrayList3.add(track2);
                                                i5++;
                                            }
                                        }
                                        mediaLibrary.assignTracks(arrayList3);
                                        mediaLibrary.setTrackCount(str2, mediaLibrary.fileCount(str2));
                                        mediaLibrary.rebuildIndex();
                                        mediaLibrary.reconcileDuplicates();
                                        mediaLibrary.save();
                                        int i6 = mediaLibrary.batchDepth - 1;
                                        mediaLibrary.batchDepth = i6;
                                        if (i6 == 0 && mediaLibrary.regroupWanted) {
                                            mediaLibrary.regroupWanted = false;
                                            mediaLibrary.regroup();
                                        }
                                        return new Integer(i5);
                                    } catch (Throwable th) {
                                        int i7 = mediaLibrary.batchDepth - 1;
                                        mediaLibrary.batchDepth = i7;
                                        if (i7 == 0 && mediaLibrary.regroupWanted) {
                                            mediaLibrary.regroupWanted = false;
                                            mediaLibrary.regroup();
                                        }
                                        throw th;
                                    }
                                }
                            }
                        }
                        return new Integer(0);
                    }
                    List list3 = mediaLibrary$indexFilesNow$1.L$2;
                    str3 = mediaLibrary$indexFilesNow$1.L$1;
                    MediaLibrary mediaLibrary3 = mediaLibrary$indexFilesNow$1.L$0;
                    ResultKt.throwOnFailure(obj2);
                    list2 = list3;
                    mediaLibrary2 = mediaLibrary3;
                }
                file = (File) obj2;
                if (file != null) {
                    return new Integer(0);
                }
                double doubleValue = ((Number) mediaLibrary2.env.minimumTrackSeconds.invoke()).doubleValue();
                AbstractPersistentList abstractPersistentList = mediaLibrary2._tracks.getReadable$runtime_release().list;
                DefaultIoScheduler defaultIoScheduler2 = mediaLibrary2.env.io;
                MediaLibrary$indexFilesNow$read$1 mediaLibrary$indexFilesNow$read$1 = new MediaLibrary$indexFilesNow$read$1(list2, file, mediaLibrary2, str3, doubleValue, abstractPersistentList, null);
                mediaLibrary$indexFilesNow$1.L$0 = mediaLibrary2;
                mediaLibrary$indexFilesNow$1.L$1 = str3;
                mediaLibrary$indexFilesNow$1.L$2 = null;
                mediaLibrary$indexFilesNow$1.label = 2;
                obj2 = JobKt.withContext(defaultIoScheduler2, mediaLibrary$indexFilesNow$read$1, mediaLibrary$indexFilesNow$1);
                if (obj2 == coroutineSingletons) {
                    return coroutineSingletons;
                }
                String str4 = str3;
                mediaLibrary = mediaLibrary2;
                str2 = str4;
                arrayList = (ArrayList) obj2;
                if (!arrayList.isEmpty()) {
                    it = roots.iterator();
                    while (it.hasNext()) {
                    }
                }
                return new Integer(0);
            }
        }
        mediaLibrary$indexFilesNow$1 = new MediaLibrary$indexFilesNow$1(mediaLibrary2, continuationImpl);
        Object obj22 = mediaLibrary$indexFilesNow$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = mediaLibrary$indexFilesNow$1.label;
        if (i != 0) {
        }
        file = (File) obj22;
        if (file != null) {
        }
    }

    public final boolean isDriveTrack(Track track) {
        FolderRoot appFolderRoot;
        Intrinsics.checkNotNullParameter(track, "track");
        String str = track.rootId;
        if (str == null || (appFolderRoot = appFolderRoot("Google Drive")) == null) {
            return false;
        }
        return str.equals(appFolderRoot.id);
    }

    public final boolean isScanning() {
        return ((Boolean) this.isScanning$delegate.getValue()).booleanValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    public final Integer liveIndex(String str) {
        Track track;
        Integer num = (Integer) this.trackIndex.get(str);
        if (num == null || (track = (Track) CollectionsKt.getOrNull(num.intValue(), this._tracks)) == null || !Intrinsics.areEqual(track.id, str)) {
            return null;
        }
        return num;
    }

    public final File location(Track track) {
        Object obj;
        Intrinsics.checkNotNullParameter(track, "track");
        String str = track.rootId;
        if (str == null) {
            String str2 = track.path;
            if (str2.length() <= 0) {
                str2 = null;
            }
            if (str2 != null) {
                return new File(str2);
            }
            return null;
        }
        Iterator it = getRoots().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((FolderRoot) obj).id, str)) {
                break;
            }
        }
        FolderRoot folderRoot = (FolderRoot) obj;
        if (folderRoot == null) {
            return null;
        }
        return new File(folder(folderRoot), track.relativePath);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.Map] */
    public final void markPlayed(String str) {
        String str2 = (String) this.keeperOfHidden.get(str);
        if (str2 == null) {
            str2 = str;
        }
        Integer liveIndex = liveIndex(str2);
        if (liveIndex != null) {
            int intValue = liveIndex.intValue();
            Track track = (Track) this._tracks.get(intValue);
            this._tracks.set(intValue, Track.copy$default(track, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, track.playCount + 1, Long.valueOf(System.currentTimeMillis()), 0, null, false, Integer.MAX_VALUE, 14));
            List listOf = Dimension.listOf(str2);
            List recentlyPlayedIds = getRecentlyPlayedIds();
            ArrayList arrayList = new ArrayList();
            for (Object obj : recentlyPlayedIds) {
                if (!Intrinsics.areEqual((String) obj, str2)) {
                    arrayList.add(obj);
                }
            }
            setRecentlyPlayedIds(CollectionsKt.take(CollectionsKt.plus((Collection) listOf, (Iterable) arrayList), 100));
            scheduleSave();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    public final ArrayList mergedCopies(String id) {
        Object obj;
        Track track;
        Intrinsics.checkNotNullParameter(id, "id");
        String str = (String) this.keeperOfHidden.get(id);
        if (str == null) {
            str = id;
        }
        ArrayList arrayList = new ArrayList();
        Track track2 = track(str);
        if (track2 != null) {
            arrayList.add(track2);
        }
        Iterator it = getMergedGroups().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((MergedSongGroup) obj).keeper, str)) {
                break;
            }
        }
        MergedSongGroup mergedSongGroup = (MergedSongGroup) obj;
        if (mergedSongGroup != null) {
            ArrayList arrayList2 = mergedSongGroup.copies;
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Track track3 = track((String) it2.next());
                if (track3 != null) {
                    arrayList3.add(track3);
                }
            }
            arrayList.addAll(arrayList3);
        }
        if (arrayList.isEmpty() && (track = track(id)) != null) {
            arrayList.add(track);
        }
        return arrayList;
    }

    public final HashSet nestedFolders(FolderRoot folderRoot) {
        String absolutePath = folder(folderRoot).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        String standardizedPath = PathTextKt.standardizedPath(absolutePath);
        HashSet hashSet = new HashSet();
        if (Intrinsics.areEqual(folderRoot.appRelativePath, "")) {
            hashSet.add("Google Drive");
        }
        for (FolderRoot folderRoot2 : getRoots()) {
            if (!Intrinsics.areEqual(folderRoot2.id, folderRoot.id)) {
                String absolutePath2 = folder(folderRoot2).getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                String standardizedPath2 = PathTextKt.standardizedPath(absolutePath2);
                if (!Intrinsics.areEqual(standardizedPath2, standardizedPath) && PathTextKt.isPathInside(standardizedPath2, standardizedPath)) {
                    hashSet.add(PathTextKt.relativePathOf(standardizedPath2, standardizedPath));
                }
            }
        }
        return hashSet;
    }

    public final void pointPlaylistsAtKeepers(HashMap hashMap) {
        if (hashMap.isEmpty()) {
            return;
        }
        SnapshotStateList snapshotStateList = this._playlists;
        int size = snapshotStateList.size();
        for (int i = 0; i < size; i++) {
            Playlist playlist = (Playlist) snapshotStateList.get(i);
            List list = playlist.trackIds;
            if (list == null || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (hashMap.get((String) it.next()) != null) {
                        HashSet hashSet = new HashSet();
                        List<String> list2 = playlist.trackIds;
                        for (Object obj : list2) {
                            if (hashMap.get((String) obj) == null) {
                                hashSet.add(obj);
                            }
                        }
                        ArrayList arrayList = new ArrayList(list2.size());
                        for (String str : list2) {
                            String str2 = (String) hashMap.get(str);
                            if (str2 == null) {
                                arrayList.add(str);
                            } else if (hashSet.add(str2)) {
                                arrayList.add(str2);
                            }
                        }
                        snapshotStateList.set(i, Playlist.copy$default(playlist, null, arrayList, 0L, 59));
                    }
                }
            }
        }
        List recentlyPlayedIds = getRecentlyPlayedIds();
        if (recentlyPlayedIds == null || !recentlyPlayedIds.isEmpty()) {
            Iterator it2 = recentlyPlayedIds.iterator();
            while (it2.hasNext()) {
                if (hashMap.get((String) it2.next()) != null) {
                    HashSet hashSet2 = new HashSet();
                    List<String> recentlyPlayedIds2 = getRecentlyPlayedIds();
                    ArrayList arrayList2 = new ArrayList();
                    for (String str3 : recentlyPlayedIds2) {
                        String str4 = (String) hashMap.get(str3);
                        if (str4 != null) {
                            str3 = str4;
                        }
                        if (!hashSet2.add(str3)) {
                            str3 = null;
                        }
                        if (str3 != null) {
                            arrayList2.add(str3);
                        }
                    }
                    setRecentlyPlayedIds(arrayList2);
                    return;
                }
            }
        }
    }

    public final void rebuildIndex() {
        AbstractPersistentList abstractPersistentList = this._tracks.getReadable$runtime_release().list;
        HashMap hashMap = new HashMap(Math.max(16, abstractPersistentList.getSize() * 2));
        Iterator<E> it = abstractPersistentList.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            hashMap.put(((Track) it.next()).id, Integer.valueOf(i2));
            i2++;
        }
        this.trackIndex = hashMap;
        List list = this.hiddenTracks;
        HashMap hashMap2 = new HashMap(Math.max(16, list.size() * 2));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            hashMap2.put(((Track) it2.next()).id, Integer.valueOf(i));
            i++;
        }
        this.hiddenIndex = hashMap2;
    }

    public final ArrayList recentlyAddedIds(int i) {
        List take = CollectionsKt.take(CollectionsKt.sortedWith(this._tracks.getReadable$runtime_release().list, TrackSort.dateAdded.comparator(false)), Math.max(0, i));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(take, 10));
        Iterator it = take.iterator();
        while (it.hasNext()) {
            arrayList.add(((Track) it.next()).id);
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x02ab, code lost:
    
        if (r1.equals(r0) != false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0358, code lost:
    
        if (r0 != r1.intValue()) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:445:0x086b, code lost:
    
        if (r8 == null) goto L357;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03ea  */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v38, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v23, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void reconcileDuplicates() {
        HashSet hashSet;
        HashMap hashMap;
        ArrayList arrayList;
        DuplicateMemory duplicateMemory;
        String str;
        EmptyList<List> emptyList;
        HashSet hashSet2;
        HashMap hashMap2;
        HashSet hashSet3;
        HashMap hashMap3;
        String str2;
        final int i;
        Object obj;
        int i2;
        int withUserChoices$find;
        int withUserChoices$find2;
        DuplicateFinder.Result result;
        int i3;
        HashMap hashMap4;
        ArrayList arrayList2;
        List list;
        String str3;
        int[] iArr;
        int i4;
        DurationKt durationKt;
        DurationKt durationKt2;
        boolean z;
        int[] iArr2;
        int i5;
        DuplicateMemory duplicateMemory2;
        Integer num;
        Integer num2;
        int i6 = 1;
        AbstractPersistentList abstractPersistentList = this._tracks.getReadable$runtime_release().list;
        List<Track> list2 = this.hiddenTracks;
        final ArrayList arrayList3 = new ArrayList(list2.size() + abstractPersistentList.getSize());
        arrayList3.addAll(abstractPersistentList);
        if (!list2.isEmpty()) {
            List roots = getRoots();
            HashSet hashSet4 = new HashSet();
            Iterator it = roots.iterator();
            while (it.hasNext()) {
                hashSet4.add(((FolderRoot) it.next()).id);
            }
            HashSet hashSet5 = new HashSet(list2.size() * 2);
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                hashSet5.add(((Track) it2.next()).relativePath);
            }
            HashSet hashSet6 = new HashSet();
            ListIterator listIterator = abstractPersistentList.listIterator(0);
            while (listIterator.hasNext()) {
                Track track = (Track) listIterator.next();
                if (hashSet5.contains(track.relativePath)) {
                    hashSet6.add(Okio.tagOverrideKey(track));
                }
            }
            for (Track track2 : list2) {
                String str4 = track2.rootId;
                if (str4 == null || hashSet4.contains(str4)) {
                    if (!hashSet6.contains(Okio.tagOverrideKey(track2))) {
                        arrayList3.add(track2);
                    }
                }
            }
        }
        HashSet hashSet7 = new HashSet();
        HashMap hashMap5 = new HashMap();
        ArrayList arrayList4 = new ArrayList();
        EmptyList emptyList2 = EmptyList.INSTANCE;
        DuplicateMemory duplicateMemory3 = getDuplicateMemory();
        String str5 = "next(...)";
        if (!duplicateMemory3.enabled || arrayList3.size() <= 1) {
            hashSet = hashSet7;
            hashMap = hashMap5;
            arrayList = arrayList4;
            duplicateMemory = duplicateMemory3;
            str = "next(...)";
            emptyList = emptyList2;
        } else {
            IdentityHashMap identityHashMap = this.keysOfLastLook;
            IdentityHashMap identityHashMap2 = new IdentityHashMap(Math.max(16, arrayList3.size() * 2));
            ArrayList arrayList5 = new ArrayList(arrayList3.size());
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                Track track3 = (Track) it3.next();
                SongKey songKey = (SongKey) identityHashMap.get(track3);
                if (songKey == null) {
                    songKey = songKey(track3);
                }
                SongKey songKey2 = songKey;
                identityHashMap2.put(track3, songKey2);
                arrayList5.add(songKey2);
            }
            this.keysOfLastLook = identityHashMap2;
            Pattern pattern = DuplicateFinder.featInBrackets;
            if (duplicateMemory3.enabled && arrayList3.size() > 1 && arrayList3.size() == arrayList5.size()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int size = arrayList3.size();
                int i7 = 0;
                while (i7 < size) {
                    Track track4 = (Track) arrayList3.get(i7);
                    HashSet hashSet8 = hashSet7;
                    if (!track4.isCueTrack()) {
                        double d = track4.duration;
                        if (!Double.isInfinite(d) && !Double.isNaN(d) && d > 0.0d && ((SongKey) arrayList5.get(i7)).looseTitle.length() != 0) {
                            String str6 = ((SongKey) arrayList5.get(i7)).looseTitle;
                            Object obj2 = linkedHashMap.get(str6);
                            if (obj2 == null) {
                                obj2 = new ArrayList();
                                linkedHashMap.put(str6, obj2);
                            }
                            ((List) obj2).add(Integer.valueOf(i7));
                        }
                    }
                    i6 = 1;
                    i7++;
                    hashSet7 = hashSet8;
                }
                hashSet = hashSet7;
                int size2 = arrayList3.size();
                int[] iArr3 = new int[size2];
                for (int i8 = 0; i8 < size2; i8 += i6) {
                    iArr3[i8] = i8;
                }
                HashMap hashMap6 = new HashMap();
                ArrayList arrayList6 = new ArrayList();
                Iterator it4 = linkedHashMap.values().iterator();
                while (it4.hasNext()) {
                    Object next = it4.next();
                    Intrinsics.checkNotNullExpressionValue(next, str5);
                    List list3 = (List) next;
                    final int i9 = 1;
                    if (list3.size() > 1) {
                        List sortedWith = CollectionsKt.sortedWith(list3, new Comparator() { // from class: com.sonora.player.library.DuplicateFinder$analyse$$inlined$sortBy$1
                            @Override // java.util.Comparator
                            public final int compare(Object obj3, Object obj4) {
                                switch (i9) {
                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                        int intValue = ((Number) ((List) obj3).get(0)).intValue();
                                        ArrayList arrayList7 = arrayList3;
                                        String displayTitle = ((Track) arrayList7.get(intValue)).getDisplayTitle();
                                        Locale locale = Locale.ROOT;
                                        String lowerCase = displayTitle.toLowerCase(locale);
                                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                        String lowerCase2 = ((Track) arrayList7.get(((Number) ((List) obj4).get(0)).intValue())).getDisplayTitle().toLowerCase(locale);
                                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                                        return Okio.compareValues(lowerCase, lowerCase2);
                                    case 1:
                                        int intValue2 = ((Number) obj3).intValue();
                                        ArrayList arrayList8 = arrayList3;
                                        return Okio.compareValues(Double.valueOf(((Track) arrayList8.get(intValue2)).duration), Double.valueOf(((Track) arrayList8.get(((Number) obj4).intValue())).duration));
                                    default:
                                        int intValue3 = ((Number) ((List) obj3).get(0)).intValue();
                                        ArrayList arrayList9 = arrayList3;
                                        String displayTitle2 = ((Track) arrayList9.get(intValue3)).getDisplayTitle();
                                        Locale locale2 = Locale.ROOT;
                                        String lowerCase3 = displayTitle2.toLowerCase(locale2);
                                        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                                        String lowerCase4 = ((Track) arrayList9.get(((Number) ((List) obj4).get(0)).intValue())).getDisplayTitle().toLowerCase(locale2);
                                        Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                                        return Okio.compareValues(lowerCase3, lowerCase4);
                                }
                            }
                        });
                        int size3 = sortedWith.size();
                        int i10 = 0;
                        while (i10 < size3) {
                            Iterator it5 = it4;
                            int intValue = ((Number) sortedWith.get(i10)).intValue();
                            int i11 = i10 + 1;
                            int i12 = size3;
                            int i13 = i11;
                            while (true) {
                                if (i13 >= sortedWith.size()) {
                                    hashMap4 = hashMap5;
                                    arrayList2 = arrayList4;
                                    list = sortedWith;
                                    str3 = str5;
                                    iArr = iArr3;
                                    break;
                                }
                                hashMap4 = hashMap5;
                                arrayList2 = arrayList4;
                                str3 = str5;
                                if (((Track) arrayList3.get(((Number) sortedWith.get(i13)).intValue())).duration - ((Track) arrayList3.get(intValue)).duration > 8.0d) {
                                    iArr = iArr3;
                                    list = sortedWith;
                                    break;
                                }
                                int intValue2 = ((Number) sortedWith.get(i13)).intValue();
                                int i14 = i13 + 1;
                                Track track5 = (Track) arrayList3.get(intValue);
                                SongKey songKey3 = (SongKey) arrayList5.get(intValue);
                                Track track6 = (Track) arrayList3.get(intValue2);
                                SongKey songKey4 = (SongKey) arrayList5.get(intValue2);
                                ArrayList arrayList7 = arrayList6;
                                int[] iArr4 = iArr3;
                                List list4 = sortedWith;
                                DuplicateMemory duplicateMemory4 = duplicateMemory3;
                                double abs = Math.abs(track5.duration - track6.duration);
                                boolean isInfinite = Double.isInfinite(abs);
                                DurationKt durationKt3 = DuplicateFinder$Verdict$Different.INSTANCE;
                                if (isInfinite || Double.isNaN(abs) || abs > 8.0d) {
                                    i4 = intValue;
                                    durationKt = durationKt3;
                                } else {
                                    durationKt = durationKt3;
                                    long j = track5.fileSize;
                                    DurationKt durationKt4 = DuplicateFinder$Verdict$Same.INSTANCE;
                                    if (j > 0) {
                                        i4 = intValue;
                                        if (j == track6.fileSize && abs < 0.05d) {
                                            Locale locale = Locale.ROOT;
                                            String lowerCase = track5.fileExtension.toLowerCase(locale);
                                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                            String lowerCase2 = track6.fileExtension.toLowerCase(locale);
                                            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                                        }
                                    } else {
                                        i4 = intValue;
                                    }
                                    boolean equals = songKey3.title.equals(songKey4.title);
                                    boolean z2 = songKey4.hasArtist;
                                    boolean z3 = songKey3.hasArtist;
                                    if (z3 && z2) {
                                        if (songKey3.primaryArtist.equals(songKey4.primaryArtist)) {
                                            if (equals) {
                                                if (abs > 2.0d) {
                                                    durationKt2 = new DuplicateFinder$Verdict$Unsure(DuplicateDoubt.differentLength);
                                                } else if (songKey3.artist.equals(songKey4.artist)) {
                                                    String str7 = songKey3.album;
                                                    String str8 = songKey4.album;
                                                    if (str7.equals(str8) || str7.length() == 0 || str8.length() == 0) {
                                                        if (str7.length() > 0 && str7.equals(str8) && (num = track5.trackNumber) != null && (num2 = track6.trackNumber) != null) {
                                                            if (num.equals(num2)) {
                                                                Integer num3 = track5.discNumber;
                                                                int intValue3 = num3 != null ? num3.intValue() : 1;
                                                                Integer num4 = track6.discNumber;
                                                                if (num4 == null) {
                                                                    num4 = 1;
                                                                }
                                                            }
                                                            durationKt2 = new DuplicateFinder$Verdict$Unsure(DuplicateDoubt.sameAlbumTwice);
                                                        }
                                                        durationKt2 = durationKt4;
                                                    } else {
                                                        durationKt2 = new DuplicateFinder$Verdict$Unsure(DuplicateDoubt.differentAlbum);
                                                    }
                                                } else {
                                                    durationKt2 = new DuplicateFinder$Verdict$Unsure(DuplicateDoubt.artistSpelling);
                                                }
                                            } else if (abs <= 3.0d) {
                                                durationKt2 = new DuplicateFinder$Verdict$Unsure(DuplicateDoubt.versionLabel);
                                            }
                                        }
                                    } else if (z3 != z2) {
                                        if (abs <= 2.0d) {
                                            durationKt2 = new DuplicateFinder$Verdict$Unsure(DuplicateDoubt.missingArtist);
                                        }
                                    } else if (equals && abs <= 1.0d) {
                                        durationKt2 = new DuplicateFinder$Verdict$Unsure(DuplicateDoubt.missingArtist);
                                    }
                                    z = durationKt2 instanceof DuplicateFinder$Verdict$Different;
                                    if (z) {
                                        i5 = i4;
                                        String pairKey = DuplicateFinder.pairKey(DuplicateFinder.analyse$signatureOf(hashMap6, arrayList5, arrayList3, i5), DuplicateFinder.analyse$signatureOf(hashMap6, arrayList5, arrayList3, intValue2));
                                        duplicateMemory2 = duplicateMemory4;
                                        DuplicateAnswer duplicateAnswer = (DuplicateAnswer) duplicateMemory2.pairs.get(pairKey);
                                        if (duplicateAnswer == null) {
                                            iArr2 = iArr4;
                                            if (durationKt2 instanceof DuplicateFinder$Verdict$Same) {
                                                DuplicateFinder.analyse$union(iArr2, i5, intValue2);
                                            } else if (durationKt2 instanceof DuplicateFinder$Verdict$Unsure) {
                                                DuplicateDoubt duplicateDoubt = ((DuplicateFinder$Verdict$Unsure) durationKt2).doubt;
                                                DuplicateAnswer duplicateAnswer2 = (DuplicateAnswer) duplicateMemory2.rules.get(duplicateDoubt.name());
                                                if (duplicateAnswer2 == null) {
                                                    DuplicateFinder$analyse$Open duplicateFinder$analyse$Open = new DuplicateFinder$analyse$Open(i5, intValue2, duplicateDoubt, pairKey);
                                                    arrayList6 = arrayList7;
                                                    arrayList6.add(duplicateFinder$analyse$Open);
                                                } else if (duplicateAnswer2 == DuplicateAnswer.merge) {
                                                    DuplicateFinder.analyse$union(iArr2, i5, intValue2);
                                                }
                                            } else {
                                                arrayList6 = arrayList7;
                                                if (!z) {
                                                    throw new HttpException();
                                                }
                                            }
                                        } else if (duplicateAnswer == DuplicateAnswer.merge) {
                                            iArr2 = iArr4;
                                            DuplicateFinder.analyse$union(iArr2, i5, intValue2);
                                        } else {
                                            iArr2 = iArr4;
                                        }
                                        arrayList6 = arrayList7;
                                    } else {
                                        iArr2 = iArr4;
                                        i5 = i4;
                                        arrayList6 = arrayList7;
                                        duplicateMemory2 = duplicateMemory4;
                                    }
                                    intValue = i5;
                                    duplicateMemory3 = duplicateMemory2;
                                    iArr3 = iArr2;
                                    i13 = i14;
                                    hashMap5 = hashMap4;
                                    arrayList4 = arrayList2;
                                    str5 = str3;
                                    sortedWith = list4;
                                }
                                durationKt2 = durationKt;
                                z = durationKt2 instanceof DuplicateFinder$Verdict$Different;
                                if (z) {
                                }
                                intValue = i5;
                                duplicateMemory3 = duplicateMemory2;
                                iArr3 = iArr2;
                                i13 = i14;
                                hashMap5 = hashMap4;
                                arrayList4 = arrayList2;
                                str5 = str3;
                                sortedWith = list4;
                            }
                            duplicateMemory3 = duplicateMemory3;
                            iArr3 = iArr;
                            i10 = i11;
                            it4 = it5;
                            size3 = i12;
                            hashMap5 = hashMap4;
                            arrayList4 = arrayList2;
                            str5 = str3;
                            sortedWith = list;
                        }
                    }
                }
                hashMap = hashMap5;
                arrayList = arrayList4;
                String str9 = str5;
                int[] iArr5 = iArr3;
                duplicateMemory = duplicateMemory3;
                int[] iArr6 = new int[arrayList3.size()];
                int size4 = arrayList3.size();
                for (int i15 = 0; i15 < size4; i15++) {
                    int analyse$find = DuplicateFinder.analyse$find(iArr5, i15);
                    iArr6[analyse$find] = iArr6[analyse$find] + 1;
                }
                int i16 = 1;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                int size5 = arrayList3.size();
                int i17 = 0;
                while (i17 < size5) {
                    int analyse$find2 = DuplicateFinder.analyse$find(iArr5, i17);
                    if (iArr6[analyse$find2] > i16) {
                        Integer valueOf = Integer.valueOf(analyse$find2);
                        Object obj3 = linkedHashMap2.get(valueOf);
                        if (obj3 == null) {
                            obj3 = new ArrayList();
                            linkedHashMap2.put(valueOf, obj3);
                        }
                        ((List) obj3).add(Integer.valueOf(i17));
                        i3 = 1;
                    } else {
                        i3 = i16;
                    }
                    i17 += i3;
                    i16 = i3;
                }
                ArrayList arrayList8 = new ArrayList();
                for (Object obj4 : linkedHashMap2.values()) {
                    String str10 = str9;
                    Intrinsics.checkNotNullExpressionValue(obj4, str10);
                    List list5 = (List) obj4;
                    if (list5.size() > 1) {
                        arrayList8.add(DuplicateFinder.bestFirst$app_release(arrayList3, list5));
                    }
                    str9 = str10;
                }
                str = str9;
                if (arrayList8.size() > 1) {
                    final int i18 = 0;
                    CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList8, new Comparator() { // from class: com.sonora.player.library.DuplicateFinder$analyse$$inlined$sortBy$1
                        @Override // java.util.Comparator
                        public final int compare(Object obj32, Object obj42) {
                            switch (i18) {
                                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                    int intValue4 = ((Number) ((List) obj32).get(0)).intValue();
                                    ArrayList arrayList72 = arrayList3;
                                    String displayTitle = ((Track) arrayList72.get(intValue4)).getDisplayTitle();
                                    Locale locale2 = Locale.ROOT;
                                    String lowerCase3 = displayTitle.toLowerCase(locale2);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                                    String lowerCase22 = ((Track) arrayList72.get(((Number) ((List) obj42).get(0)).intValue())).getDisplayTitle().toLowerCase(locale2);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase22, "toLowerCase(...)");
                                    return Okio.compareValues(lowerCase3, lowerCase22);
                                case 1:
                                    int intValue22 = ((Number) obj32).intValue();
                                    ArrayList arrayList82 = arrayList3;
                                    return Okio.compareValues(Double.valueOf(((Track) arrayList82.get(intValue22)).duration), Double.valueOf(((Track) arrayList82.get(((Number) obj42).intValue())).duration));
                                default:
                                    int intValue32 = ((Number) ((List) obj32).get(0)).intValue();
                                    ArrayList arrayList9 = arrayList3;
                                    String displayTitle2 = ((Track) arrayList9.get(intValue32)).getDisplayTitle();
                                    Locale locale22 = Locale.ROOT;
                                    String lowerCase32 = displayTitle2.toLowerCase(locale22);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase32, "toLowerCase(...)");
                                    String lowerCase4 = ((Track) arrayList9.get(((Number) ((List) obj42).get(0)).intValue())).getDisplayTitle().toLowerCase(locale22);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                                    return Okio.compareValues(lowerCase32, lowerCase4);
                            }
                        }
                    });
                }
                HashSet hashSet9 = new HashSet();
                HashSet hashSet10 = new HashSet();
                ArrayList arrayList9 = new ArrayList();
                Iterator it6 = arrayList6.iterator();
                Intrinsics.checkNotNullExpressionValue(it6, "iterator(...)");
                while (it6.hasNext()) {
                    Object next2 = it6.next();
                    Intrinsics.checkNotNullExpressionValue(next2, str);
                    DuplicateFinder$analyse$Open duplicateFinder$analyse$Open2 = (DuplicateFinder$analyse$Open) next2;
                    int i19 = duplicateFinder$analyse$Open2.i;
                    int analyse$find3 = DuplicateFinder.analyse$find(iArr5, i19);
                    int i20 = duplicateFinder$analyse$Open2.j;
                    int analyse$find4 = DuplicateFinder.analyse$find(iArr5, i20);
                    if (analyse$find3 != analyse$find4) {
                        Iterator it7 = it6;
                        if (hashSet9.add(Math.min(analyse$find3, analyse$find4) + "-" + Math.max(analyse$find3, analyse$find4))) {
                            String str11 = duplicateFinder$analyse$Open2.pair;
                            if (hashSet10.add(str11)) {
                                arrayList9.add(new DuplicateQuestion(str11, duplicateFinder$analyse$Open2.doubt, ((Track) arrayList3.get(i19)).id, ((Track) arrayList3.get(i20)).id));
                            }
                        }
                        it6 = it7;
                    }
                }
                if (arrayList9.size() > 1) {
                    CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList9, new ZipFilesKt$buildIndex$$inlined$sortedBy$1(2));
                }
                result = new DuplicateFinder.Result(arrayList8, arrayList9);
            } else {
                hashSet = hashSet7;
                hashMap = hashMap5;
                arrayList = arrayList4;
                duplicateMemory = duplicateMemory3;
                str = "next(...)";
                result = new DuplicateFinder.Result(emptyList2, emptyList2);
            }
            ?? r9 = result.groups;
            emptyList2 = result.questions;
            emptyList = r9;
        }
        if (arrayList3.size() > 1 && (!duplicateMemory.manualGroups.isEmpty() || !duplicateMemory.preferredKeepers.isEmpty())) {
            int size6 = arrayList3.size();
            int[] iArr7 = new int[size6];
            for (int i21 = 0; i21 < size6; i21++) {
                iArr7[i21] = i21;
            }
            int i22 = 1;
            for (List list6 : emptyList) {
                Iterator it8 = CollectionsKt.drop(i22, list6).iterator();
                while (it8.hasNext()) {
                    int intValue4 = ((Number) it8.next()).intValue();
                    if (intValue4 >= 0 && intValue4 < arrayList3.size()) {
                        int size7 = arrayList3.size();
                        int intValue5 = ((Number) list6.get(0)).intValue();
                        if (intValue5 >= 0 && intValue5 < size7 && (withUserChoices$find = withUserChoices$find(iArr7, ((Number) list6.get(0)).intValue())) != (withUserChoices$find2 = withUserChoices$find(iArr7, intValue4))) {
                            iArr7[Math.max(withUserChoices$find, withUserChoices$find2)] = Math.min(withUserChoices$find, withUserChoices$find2);
                        }
                    }
                }
                i22 = 1;
            }
            HashMap hashMap7 = new HashMap(arrayList3.size() * 2);
            Iterator it9 = arrayList3.iterator();
            int i23 = 0;
            while (it9.hasNext()) {
                hashMap7.putIfAbsent(Okio.tagOverrideKey((Track) it9.next()), Integer.valueOf(i23));
                i23++;
            }
            for (List list7 : duplicateMemory.manualGroups) {
                ArrayList arrayList10 = new ArrayList();
                Iterator it10 = list7.iterator();
                while (it10.hasNext()) {
                    Integer num5 = (Integer) hashMap7.get((String) it10.next());
                    if (num5 != null) {
                        arrayList10.add(num5);
                    }
                }
                Iterator it11 = CollectionsKt.drop(1, arrayList10).iterator();
                while (it11.hasNext()) {
                    int intValue6 = ((Number) it11.next()).intValue();
                    int withUserChoices$find3 = withUserChoices$find(iArr7, ((Number) arrayList10.get(0)).intValue());
                    int withUserChoices$find4 = withUserChoices$find(iArr7, intValue6);
                    if (withUserChoices$find3 != withUserChoices$find4) {
                        iArr7[Math.max(withUserChoices$find3, withUserChoices$find4)] = Math.min(withUserChoices$find3, withUserChoices$find4);
                    }
                }
            }
            HashSet hashSet11 = new HashSet();
            Iterator it12 = duplicateMemory.preferredKeepers.iterator();
            while (it12.hasNext()) {
                Integer num6 = (Integer) hashMap7.get((String) it12.next());
                if (num6 != null) {
                    hashSet11.add(num6);
                }
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            int size8 = arrayList3.size();
            int i24 = 0;
            while (i24 < size8) {
                Integer valueOf2 = Integer.valueOf(withUserChoices$find(iArr7, i24));
                Object obj5 = linkedHashMap3.get(valueOf2);
                if (obj5 == null) {
                    i2 = 1;
                    obj5 = new ArrayList(1);
                    linkedHashMap3.put(valueOf2, obj5);
                } else {
                    i2 = 1;
                }
                ((List) obj5).add(Integer.valueOf(i24));
                i24 += i2;
            }
            ?? arrayList11 = new ArrayList();
            for (Object obj6 : linkedHashMap3.values()) {
                Intrinsics.checkNotNullExpressionValue(obj6, str);
                List list8 = (List) obj6;
                if (list8.size() >= 2) {
                    ArrayList bestFirst$app_release = DuplicateFinder.bestFirst$app_release(arrayList3, list8);
                    Iterator it13 = bestFirst$app_release.iterator();
                    while (true) {
                        if (it13.hasNext()) {
                            obj = it13.next();
                            if (hashSet11.contains(Integer.valueOf(((Number) obj).intValue()))) {
                                break;
                            }
                        } else {
                            obj = null;
                            break;
                        }
                    }
                    Integer num7 = (Integer) obj;
                    if (num7 != null) {
                        List listOf = Dimension.listOf(num7);
                        ArrayList arrayList12 = new ArrayList();
                        Iterator it14 = bestFirst$app_release.iterator();
                        while (it14.hasNext()) {
                            Object next3 = it14.next();
                            if (((Number) next3).intValue() != num7.intValue()) {
                                arrayList12.add(next3);
                            }
                        }
                        bestFirst$app_release = CollectionsKt.plus((Collection) listOf, (Iterable) arrayList12);
                    }
                    arrayList11.add(bestFirst$app_release);
                }
            }
            if (arrayList11.size() > 1) {
                i = 2;
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList11, new Comparator() { // from class: com.sonora.player.library.DuplicateFinder$analyse$$inlined$sortBy$1
                    @Override // java.util.Comparator
                    public final int compare(Object obj32, Object obj42) {
                        switch (i) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                int intValue42 = ((Number) ((List) obj32).get(0)).intValue();
                                ArrayList arrayList72 = arrayList3;
                                String displayTitle = ((Track) arrayList72.get(intValue42)).getDisplayTitle();
                                Locale locale2 = Locale.ROOT;
                                String lowerCase3 = displayTitle.toLowerCase(locale2);
                                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                                String lowerCase22 = ((Track) arrayList72.get(((Number) ((List) obj42).get(0)).intValue())).getDisplayTitle().toLowerCase(locale2);
                                Intrinsics.checkNotNullExpressionValue(lowerCase22, "toLowerCase(...)");
                                return Okio.compareValues(lowerCase3, lowerCase22);
                            case 1:
                                int intValue22 = ((Number) obj32).intValue();
                                ArrayList arrayList82 = arrayList3;
                                return Okio.compareValues(Double.valueOf(((Track) arrayList82.get(intValue22)).duration), Double.valueOf(((Track) arrayList82.get(((Number) obj42).intValue())).duration));
                            default:
                                int intValue32 = ((Number) ((List) obj32).get(0)).intValue();
                                ArrayList arrayList92 = arrayList3;
                                String displayTitle2 = ((Track) arrayList92.get(intValue32)).getDisplayTitle();
                                Locale locale22 = Locale.ROOT;
                                String lowerCase32 = displayTitle2.toLowerCase(locale22);
                                Intrinsics.checkNotNullExpressionValue(lowerCase32, "toLowerCase(...)");
                                String lowerCase4 = ((Track) arrayList92.get(((Number) ((List) obj42).get(0)).intValue())).getDisplayTitle().toLowerCase(locale22);
                                Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                                return Okio.compareValues(lowerCase32, lowerCase4);
                        }
                    }
                });
            } else {
                i = 2;
            }
            HashMap hashMap8 = new HashMap(arrayList3.size() * i);
            Iterator it15 = arrayList3.iterator();
            int i25 = 0;
            while (it15.hasNext()) {
                hashMap8.put(((Track) it15.next()).id, Integer.valueOf(i25));
                i25++;
            }
            if (!emptyList2.isEmpty()) {
                ?? arrayList13 = new ArrayList();
                for (Object obj7 : emptyList2) {
                    DuplicateQuestion duplicateQuestion = (DuplicateQuestion) obj7;
                    String a = duplicateQuestion.first;
                    String b = duplicateQuestion.second;
                    Intrinsics.checkNotNullParameter(a, "a");
                    Intrinsics.checkNotNullParameter(b, "b");
                    Integer num8 = (Integer) hashMap8.get(a);
                    Integer num9 = (Integer) hashMap8.get(b);
                    if (!((num8 == null || num9 == null || withUserChoices$find(iArr7, num8.intValue()) != withUserChoices$find(iArr7, num9.intValue())) ? false : true)) {
                        arrayList13.add(obj7);
                    }
                }
                emptyList2 = arrayList13;
            }
            emptyList = arrayList11;
        }
        for (List list9 : emptyList) {
            Integer num10 = (Integer) CollectionsKt.firstOrNull(list9);
            if (num10 != null) {
                int intValue7 = num10.intValue();
                if (intValue7 < 0 || intValue7 >= arrayList3.size()) {
                    hashSet2 = hashSet;
                    hashMap2 = hashMap;
                    arrayList = arrayList;
                } else {
                    ArrayList arrayList14 = new ArrayList();
                    Iterator it16 = CollectionsKt.drop(1, list9).iterator();
                    while (it16.hasNext()) {
                        int intValue8 = ((Number) it16.next()).intValue();
                        if (intValue8 < 0 || intValue8 >= arrayList3.size()) {
                            hashSet3 = hashSet;
                            hashMap3 = hashMap;
                        } else {
                            Object obj8 = arrayList3.get(intValue7);
                            Intrinsics.checkNotNullExpressionValue(obj8, "get(...)");
                            Track track7 = (Track) obj8;
                            Object obj9 = arrayList3.get(intValue8);
                            Intrinsics.checkNotNullExpressionValue(obj9, "get(...)");
                            Track track8 = (Track) obj9;
                            Long l = track8.lastPlayed;
                            if (l != null) {
                                long longValue = l.longValue();
                                Long l2 = track7.lastPlayed;
                                if (longValue <= (l2 != null ? l2.longValue() : Long.MIN_VALUE)) {
                                    l = null;
                                }
                            }
                            l = track7.lastPlayed;
                            Long l3 = l;
                            int i26 = track7.playCount + track8.playCount;
                            int max = Math.max(track7.rating, track8.rating);
                            long max2 = Math.max(track7.dateAdded, track8.dateAdded);
                            String str12 = track7.lyrics;
                            String str13 = ((str12 != null && str12.length() != 0) || (str2 = track8.lyrics) == null || str2.length() == 0) ? track7.lyrics : track8.lyrics;
                            String str14 = track7.artworkKey;
                            if (str14 == null) {
                                str14 = track8.artworkKey;
                            }
                            Track copy$default = Track.copy$default(track7, null, null, null, null, null, null, null, null, null, null, null, null, null, null, str13, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, max2, 0L, i26, l3, max, str14, false, 1610579967, 8);
                            if (!copy$default.equals(track7)) {
                                arrayList3.set(intValue7, copy$default);
                            }
                            if (track8.playCount != 0) {
                                arrayList3.set(intValue8, Track.copy$default(track8, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, 0, null, false, Integer.MAX_VALUE, 15));
                            }
                            hashSet3 = hashSet;
                            hashSet3.add(Integer.valueOf(intValue8));
                            hashMap3 = hashMap;
                            hashMap3.put(track8.id, track7.id);
                            arrayList14.add(track8.id);
                        }
                        hashSet = hashSet3;
                        hashMap = hashMap3;
                    }
                    hashSet2 = hashSet;
                    hashMap2 = hashMap;
                    if (!arrayList14.isEmpty()) {
                        arrayList.add(new MergedSongGroup(((Track) arrayList3.get(intValue7)).id, arrayList14));
                    }
                }
                hashSet = hashSet2;
                hashMap = hashMap2;
            }
        }
        HashSet hashSet12 = hashSet;
        HashMap hashMap9 = hashMap;
        ArrayList arrayList15 = arrayList;
        ArrayList arrayList16 = new ArrayList(arrayList3.size());
        ArrayList arrayList17 = new ArrayList();
        Iterator it17 = arrayList3.iterator();
        int i27 = 0;
        while (it17.hasNext()) {
            int i28 = i27 + 1;
            Track track9 = (Track) it17.next();
            if (hashSet12.contains(Integer.valueOf(i27))) {
                arrayList17.add(track9);
            } else {
                arrayList16.add(track9);
            }
            i27 = i28;
        }
        this.batchDepth++;
        try {
            assignTracks(arrayList16);
            boolean equals2 = arrayList17.equals(list2);
            if (!equals2) {
                this.hiddenTracks = arrayList17;
            }
            rebuildIndex();
            this.keeperOfHidden = hashMap9;
            if (!arrayList15.equals(getMergedGroups())) {
                this.mergedGroups$delegate.setValue(arrayList15);
            }
            if (!Intrinsics.areEqual(emptyList2, getDuplicateQuestions())) {
                this.duplicateQuestions$delegate.setValue(emptyList2);
            }
            pointPlaylistsAtKeepers(hashMap9);
            if (!equals2) {
                saveDuplicates();
            }
            int i29 = this.batchDepth - 1;
            this.batchDepth = i29;
            if (i29 == 0 && this.regroupWanted) {
                this.regroupWanted = false;
                regroup();
            }
        } catch (Throwable th) {
            int i30 = this.batchDepth - 1;
            this.batchDepth = i30;
            if (i30 == 0 && this.regroupWanted) {
                this.regroupWanted = false;
                regroup();
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object refreshAddedDatesOnce(ContinuationImpl continuationImpl) {
        MediaLibrary$refreshAddedDatesOnce$1 mediaLibrary$refreshAddedDatesOnce$1;
        int i;
        MediaLibrary mediaLibrary;
        String key;
        boolean z;
        if (continuationImpl instanceof MediaLibrary$refreshAddedDatesOnce$1) {
            mediaLibrary$refreshAddedDatesOnce$1 = (MediaLibrary$refreshAddedDatesOnce$1) continuationImpl;
            int i2 = mediaLibrary$refreshAddedDatesOnce$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mediaLibrary$refreshAddedDatesOnce$1.label = i2 - Integer.MIN_VALUE;
                Object obj = mediaLibrary$refreshAddedDatesOnce$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = mediaLibrary$refreshAddedDatesOnce$1.label;
                Unit unit = Unit.INSTANCE;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (((SharedPreferences) ((SynchronizedLazyImpl) this.env.flags.systemCallbacks).getValue()).getBoolean("library.addedDatesFromFiles.v1", false) || isScanning()) {
                        return unit;
                    }
                    ArrayList plus = CollectionsKt.plus((Collection) this._tracks.getReadable$runtime_release().list, (Iterable) this.hiddenTracks);
                    if (!plus.isEmpty() && !((Boolean) this.env.hasStorageAccess.invoke()).booleanValue()) {
                        return unit;
                    }
                    ArrayList arrayList = new ArrayList();
                    Iterator it = plus.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Track track = (Track) it.next();
                        File location = location(track);
                        Pair pair = location != null ? new Pair(track.id, location) : null;
                        if (pair != null) {
                            arrayList.add(pair);
                        }
                    }
                    DefaultIoScheduler defaultIoScheduler = this.env.io;
                    MediaLibrary$refreshAddedDatesOnce$dates$1 mediaLibrary$refreshAddedDatesOnce$dates$1 = new MediaLibrary$refreshAddedDatesOnce$dates$1(arrayList, null);
                    mediaLibrary$refreshAddedDatesOnce$1.L$0 = this;
                    mediaLibrary$refreshAddedDatesOnce$1.L$1 = "library.addedDatesFromFiles.v1";
                    mediaLibrary$refreshAddedDatesOnce$1.label = 1;
                    obj = JobKt.withContext(defaultIoScheduler, mediaLibrary$refreshAddedDatesOnce$dates$1, mediaLibrary$refreshAddedDatesOnce$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    mediaLibrary = this;
                    key = "library.addedDatesFromFiles.v1";
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    key = mediaLibrary$refreshAddedDatesOnce$1.L$1;
                    mediaLibrary = mediaLibrary$refreshAddedDatesOnce$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                HashMap hashMap = (HashMap) obj;
                AbstractPersistentList<Track> abstractPersistentList = mediaLibrary._tracks.getReadable$runtime_release().list;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(abstractPersistentList, 10));
                z = false;
                for (Track track2 : abstractPersistentList) {
                    Long l = (Long) hashMap.get(track2.id);
                    if (l != null && track2.dateAdded != l.longValue()) {
                        track2 = Track.copy$default(track2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, l.longValue(), 0L, 0, null, 0, null, false, -536870913, 15);
                        z = true;
                    }
                    arrayList2.add(track2);
                }
                List<Track> list = mediaLibrary.hiddenTracks;
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (Track track3 : list) {
                    Long l2 = (Long) hashMap.get(track3.id);
                    if (l2 != null && track3.dateAdded != l2.longValue()) {
                        track3 = Track.copy$default(track3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, l2.longValue(), 0L, 0, null, 0, null, false, -536870913, 15);
                        z = true;
                    }
                    arrayList3.add(track3);
                }
                if (z) {
                    mediaLibrary.batchDepth++;
                    try {
                        mediaLibrary.hiddenTracks = arrayList3;
                        mediaLibrary.assignTracks(arrayList2);
                        mediaLibrary.rebuildIndex();
                        mediaLibrary.reconcileDuplicates();
                        mediaLibrary.saveDuplicates();
                        mediaLibrary.save();
                    } finally {
                        int i3 = mediaLibrary.batchDepth - 1;
                        mediaLibrary.batchDepth = i3;
                        if (i3 == 0 && mediaLibrary.regroupWanted) {
                            mediaLibrary.regroupWanted = false;
                            mediaLibrary.regroup();
                        }
                    }
                }
                RequestService requestService = mediaLibrary.env.flags;
                Intrinsics.checkNotNullParameter(key, "key");
                ((SharedPreferences) ((SynchronizedLazyImpl) requestService.systemCallbacks).getValue()).edit().putBoolean(key, true).apply();
                return unit;
            }
        }
        mediaLibrary$refreshAddedDatesOnce$1 = new MediaLibrary$refreshAddedDatesOnce$1(this, continuationImpl);
        Object obj2 = mediaLibrary$refreshAddedDatesOnce$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = mediaLibrary$refreshAddedDatesOnce$1.label;
        Unit unit2 = Unit.INSTANCE;
        if (i != 0) {
        }
        HashMap hashMap2 = (HashMap) obj2;
        AbstractPersistentList<Track> abstractPersistentList2 = mediaLibrary._tracks.getReadable$runtime_release().list;
        ArrayList arrayList22 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(abstractPersistentList2, 10));
        z = false;
        while (r3.hasNext()) {
        }
        List<Track> list2 = mediaLibrary.hiddenTracks;
        ArrayList arrayList32 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        while (r3.hasNext()) {
        }
        if (z) {
        }
        RequestService requestService2 = mediaLibrary.env.flags;
        Intrinsics.checkNotNullParameter(key, "key");
        ((SharedPreferences) ((SynchronizedLazyImpl) requestService2.systemCallbacks).getValue()).edit().putBoolean(key, true).apply();
        return unit2;
    }

    public final void refreshTrackCounts() {
        HashMap hashMap = new HashMap();
        ListIterator listIterator = this._tracks.getReadable$runtime_release().list.listIterator(0);
        while (listIterator.hasNext()) {
            String str = ((Track) listIterator.next()).rootId;
            if (str != null) {
                Integer num = (Integer) hashMap.get(str);
                hashMap.put(str, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
            }
        }
        Iterator it = this.hiddenTracks.iterator();
        while (it.hasNext()) {
            String str2 = ((Track) it.next()).rootId;
            if (str2 != null) {
                Integer num2 = (Integer) hashMap.get(str2);
                hashMap.put(str2, Integer.valueOf((num2 != null ? num2.intValue() : 0) + 1));
            }
        }
        List<FolderRoot> roots = getRoots();
        if (roots == null || !roots.isEmpty()) {
            for (FolderRoot folderRoot : roots) {
                int i = folderRoot.trackCount;
                Integer num3 = (Integer) hashMap.get(folderRoot.id);
                if (num3 == null) {
                    num3 = 0;
                }
                if (i != num3.intValue()) {
                    List<FolderRoot> roots2 = getRoots();
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(roots2, 10));
                    for (FolderRoot folderRoot2 : roots2) {
                        Integer num4 = (Integer) hashMap.get(folderRoot2.id);
                        int intValue = num4 != null ? num4.intValue() : 0;
                        if (folderRoot2.trackCount != intValue) {
                            folderRoot2 = FolderRoot.copy$default(folderRoot2, intValue, null, 47);
                        }
                        arrayList.add(folderRoot2);
                    }
                    setRoots(arrayList);
                    return;
                }
            }
        }
    }

    public final void regroup() {
        AbstractPersistentList abstractPersistentList = this._tracks.getReadable$runtime_release().list;
        StandaloneCoroutine standaloneCoroutine = this.groupJob;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        this.groupJob = null;
        if (abstractPersistentList.getSize() <= this.env.groupOffMainAbove) {
            applyGroups(Collections.build(abstractPersistentList));
        } else {
            this.groupJob = JobKt.launch$default(this.scope, null, null, new MediaLibrary$regroup$1(this, abstractPersistentList, null), 3);
        }
    }

    public final void removeRoot(FolderRoot folderRoot) {
        this.batchDepth++;
        try {
            AbstractPersistentList abstractPersistentList = this._tracks.getReadable$runtime_release().list;
            ArrayList arrayList = new ArrayList();
            for (Object obj : abstractPersistentList) {
                if (Intrinsics.areEqual(((Track) obj).rootId, folderRoot.id)) {
                    arrayList.add(obj);
                }
            }
            HashSet hashSet = new HashSet();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                hashSet.add(((Track) it.next()).id);
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : abstractPersistentList) {
                if (!Intrinsics.areEqual(((Track) obj2).rootId, folderRoot.id)) {
                    arrayList2.add(obj2);
                }
            }
            assignTracks(arrayList2);
            List list = this.hiddenTracks;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : list) {
                if (!Intrinsics.areEqual(((Track) obj3).rootId, folderRoot.id)) {
                    arrayList3.add(obj3);
                }
            }
            this.hiddenTracks = arrayList3;
            List roots = getRoots();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj4 : roots) {
                if (!Intrinsics.areEqual(((FolderRoot) obj4).id, folderRoot.id)) {
                    arrayList4.add(obj4);
                }
            }
            setRoots(arrayList4);
            AbstractPersistentList<Playlist> abstractPersistentList2 = this._playlists.getReadable$runtime_release().list;
            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(abstractPersistentList2, 10));
            for (Playlist playlist : abstractPersistentList2) {
                List list2 = playlist.trackIds;
                if (list2 == null || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (hashSet.contains((String) it2.next())) {
                            List list3 = playlist.trackIds;
                            ArrayList arrayList6 = new ArrayList();
                            for (Object obj5 : list3) {
                                if (!hashSet.contains((String) obj5)) {
                                    arrayList6.add(obj5);
                                }
                            }
                            playlist = Playlist.copy$default(playlist, null, arrayList6, 0L, 59);
                        }
                    }
                }
                arrayList5.add(playlist);
            }
            ArrayList arrayList7 = new ArrayList();
            Iterator it3 = arrayList5.iterator();
            while (it3.hasNext()) {
                Object next = it3.next();
                Playlist playlist2 = (Playlist) next;
                if (!playlist2.trackIds.isEmpty() || playlist2.importedFrom == null) {
                    arrayList7.add(next);
                }
            }
            replaceContents(this._playlists, arrayList7);
            List recentlyPlayedIds = getRecentlyPlayedIds();
            if (recentlyPlayedIds == null || !recentlyPlayedIds.isEmpty()) {
                Iterator it4 = recentlyPlayedIds.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        break;
                    }
                    if (hashSet.contains((String) it4.next())) {
                        List recentlyPlayedIds2 = getRecentlyPlayedIds();
                        ArrayList arrayList8 = new ArrayList();
                        for (Object obj6 : recentlyPlayedIds2) {
                            if (!hashSet.contains((String) obj6)) {
                                arrayList8.add(obj6);
                            }
                        }
                        setRecentlyPlayedIds(arrayList8);
                    }
                }
            }
            String str = folderRoot.id + "|";
            Set keySet = this.tagOverrideMap.keySet();
            Intrinsics.checkNotNullExpressionValue(keySet, "<get-keys>(...)");
            Set<String> set = keySet;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                for (String str2 : set) {
                    Intrinsics.checkNotNull(str2);
                    if (StringsKt__StringsJVMKt.startsWith(str2, str, false)) {
                        break;
                    }
                }
            }
            Set keySet2 = this.artworkOverrideMap.keySet();
            Intrinsics.checkNotNullExpressionValue(keySet2, "<get-keys>(...)");
            Set<String> set2 = keySet2;
            if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                for (String str3 : set2) {
                    Intrinsics.checkNotNull(str3);
                    if (StringsKt__StringsJVMKt.startsWith(str3, str, false)) {
                        Set keySet3 = this.tagOverrideMap.keySet();
                        Intrinsics.checkNotNullExpressionValue(keySet3, "<get-keys>(...)");
                        Iterator it5 = keySet3.iterator();
                        while (it5.hasNext()) {
                            String it6 = (String) it5.next();
                            Intrinsics.checkNotNullParameter(it6, "it");
                            if (StringsKt__StringsJVMKt.startsWith(it6, str, false)) {
                                it5.remove();
                            }
                        }
                        Set keySet4 = this.artworkOverrideMap.keySet();
                        Intrinsics.checkNotNullExpressionValue(keySet4, "<get-keys>(...)");
                        Iterator it7 = keySet4.iterator();
                        while (it7.hasNext()) {
                            String it8 = (String) it7.next();
                            Intrinsics.checkNotNullParameter(it8, "it");
                            if (StringsKt__StringsJVMKt.startsWith(it8, str, false)) {
                                it7.remove();
                            }
                        }
                        saveOverrides();
                    }
                }
            }
            rebuildIndex();
            reconcileDuplicates();
            save();
            int i = this.batchDepth - 1;
            this.batchDepth = i;
            if (i == 0 && this.regroupWanted) {
                this.regroupWanted = false;
                regroup();
            }
        } catch (Throwable th) {
            int i2 = this.batchDepth - 1;
            this.batchDepth = i2;
            if (i2 == 0 && this.regroupWanted) {
                this.regroupWanted = false;
                regroup();
            }
            throw th;
        }
    }

    public final Object rescan(String str, ContinuationImpl continuationImpl) {
        Object withContext = JobKt.withContext(this.env.main, new MediaLibrary$rescan$2(this, str, null), continuationImpl);
        return withContext == CoroutineSingletons.COROUTINE_SUSPENDED ? withContext : Unit.INSTANCE;
    }

    public final FolderRoot root(String str) {
        Object obj = null;
        if (str == null) {
            return null;
        }
        Iterator it = getRoots().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((FolderRoot) next).id, str)) {
                obj = next;
                break;
            }
        }
        return (FolderRoot) obj;
    }

    public final Pair rootContaining(File file) {
        String absolutePath = file.getAbsolutePath();
        String absolutePath2 = ((File) this.env.sonoraDir.invoke()).getAbsolutePath();
        if (appFolderRoot("") == null) {
            Intrinsics.checkNotNull(absolutePath);
            Intrinsics.checkNotNull(absolutePath2);
            if (PathTextKt.isPathInside(absolutePath, absolutePath2) && !StringsKt__StringsJVMKt.startsWith(PathTextKt.relativePathOf(absolutePath, absolutePath2), "Google Drive/", false)) {
                ensureAppFolderRoot("", "Sonora Folder");
            }
        }
        int i = -1;
        FolderRoot folderRoot = null;
        for (FolderRoot folderRoot2 : getRoots()) {
            String absolutePath3 = folder(folderRoot2).getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath3, "getAbsolutePath(...)");
            String standardizedPath = PathTextKt.standardizedPath(absolutePath3);
            Intrinsics.checkNotNull(absolutePath);
            if (PathTextKt.isPathInside(absolutePath, standardizedPath) && standardizedPath.length() > i) {
                i = standardizedPath.length();
                folderRoot = folderRoot2;
            }
        }
        if (folderRoot == null) {
            return null;
        }
        Intrinsics.checkNotNull(absolutePath);
        String absolutePath4 = folder(folderRoot).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath4, "getAbsolutePath(...)");
        String relativePathOf = PathTextKt.relativePathOf(absolutePath, absolutePath4);
        if (Intrinsics.areEqual(folderRoot.appRelativePath, "") && StringsKt__StringsJVMKt.startsWith(relativePathOf, "Google Drive/", false)) {
            return null;
        }
        return new Pair(folderRoot.id, relativePathOf);
    }

    public final void save() {
        StandaloneCoroutine standaloneCoroutine = this.saveJob;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        this.saveJob = null;
        LibrarySnapshot librarySnapshot = new LibrarySnapshot(getRoots(), this._tracks.getReadable$runtime_release().list, this._playlists.getReadable$runtime_release().list, getRecentlyPlayedIds());
        File file = this.storeFile;
        if (this.pendingLibrary.getAndSet(librarySnapshot) == null) {
            saveQueue.execute(new MediaLibrary$$ExternalSyntheticLambda1(this, file, 2));
        }
    }

    public final void saveDuplicates() {
        DuplicateSnapshot duplicateSnapshot = new DuplicateSnapshot(getDuplicateMemory(), this.hiddenTracks);
        File file = this.duplicatesFile;
        if (this.pendingDuplicates.getAndSet(duplicateSnapshot) == null) {
            saveQueue.execute(new MediaLibrary$$ExternalSyntheticLambda1(this, file, 0));
        }
    }

    public final void saveOverrides() {
        OverrideSnapshot overrideSnapshot = new OverrideSnapshot(new HashMap(this.tagOverrideMap), new HashMap(this.artworkOverrideMap));
        File file = this.overridesFile;
        if (this.pendingOverrides.getAndSet(overrideSnapshot) == null) {
            saveQueue.execute(new MediaLibrary$$ExternalSyntheticLambda1(this, file, 1));
        }
    }

    public final void scheduleSave() {
        StandaloneCoroutine standaloneCoroutine = this.saveJob;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        this.saveJob = JobKt.launch$default(this.scope, null, null, new MediaLibrary$scheduleSave$1(this, null), 3);
    }

    public final void setDuplicateMemory(DuplicateMemory duplicateMemory) {
        this.duplicateMemory$delegate.setValue(duplicateMemory);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.Map] */
    public final void setRating(String str, int i) {
        String id = str;
        Intrinsics.checkNotNullParameter(id, "id");
        String str2 = (String) this.keeperOfHidden.get(id);
        if (str2 != null) {
            id = str2;
        }
        Integer liveIndex = liveIndex(id);
        if (liveIndex != null) {
            int intValue = liveIndex.intValue();
            SnapshotStateList snapshotStateList = this._tracks;
            snapshotStateList.set(intValue, Track.copy$default((Track) snapshotStateList.get(intValue), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, Collections.coerceIn(i, 0, 5), null, false, -1, 13));
            scheduleSave();
        }
    }

    public final void setRecentlyPlayedIds(List list) {
        this.recentlyPlayedIds$delegate.setValue(list);
    }

    public final void setRoots(List list) {
        this.roots$delegate.setValue(list);
    }

    public final void setScanProgress(double d) {
        this.scanProgress$delegate.setDoubleValue(d);
    }

    public final void setScanStatus(String str) {
        this.scanStatus$delegate.setValue(str);
    }

    public final void setScanning(boolean z) {
        this.isScanning$delegate.setValue(Boolean.valueOf(z));
    }

    public final void setTrackCount(String str, int i) {
        Iterator it = getRoots().iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (Intrinsics.areEqual(((FolderRoot) it.next()).id, str)) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0 || ((FolderRoot) getRoots().get(i2)).trackCount == i) {
            return;
        }
        ArrayList mutableList = CollectionsKt.toMutableList((Collection) getRoots());
        mutableList.set(i2, FolderRoot.copy$default((FolderRoot) mutableList.get(i2), i, null, 47));
        setRoots(mutableList);
    }

    public final SongKey songKey(Track track) {
        Pattern pattern = DuplicateFinder.featInBrackets;
        Intrinsics.checkNotNullParameter(track, "track");
        DuplicateFinder.RawTags rawTags = new DuplicateFinder.RawTags(track.title, track.artist, track.albumArtist, track.album, track.getFileName());
        HashMap hashMap = this.songKeyCache;
        SongKey songKey = (SongKey) hashMap.get(rawTags);
        if (songKey != null) {
            return songKey;
        }
        if (hashMap.size() > 60000) {
            hashMap.clear();
        }
        SongKey key = DuplicateFinder.key(rawTags);
        hashMap.put(rawTags, key);
        return key;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object startupMaintenance$app_release(ContinuationImpl continuationImpl) {
        MediaLibrary$startupMaintenance$1 mediaLibrary$startupMaintenance$1;
        int i;
        if (continuationImpl instanceof MediaLibrary$startupMaintenance$1) {
            mediaLibrary$startupMaintenance$1 = (MediaLibrary$startupMaintenance$1) continuationImpl;
            int i2 = mediaLibrary$startupMaintenance$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mediaLibrary$startupMaintenance$1.label = i2 - Integer.MIN_VALUE;
                Object obj = mediaLibrary$startupMaintenance$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = mediaLibrary$startupMaintenance$1.label;
                Unit unit = Unit.INSTANCE;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ArrayList plus = CollectionsKt.plus((Collection) this._tracks.getReadable$runtime_release().list, (Iterable) this.hiddenTracks);
                    mediaLibrary$startupMaintenance$1.L$0 = this;
                    mediaLibrary$startupMaintenance$1.label = 1;
                    if (warmSongKeys(plus, mediaLibrary$startupMaintenance$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            ResultKt.throwOnFailure(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    this = mediaLibrary$startupMaintenance$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                if (!this.isScanning()) {
                    return unit;
                }
                this.reconcileDuplicates();
                this.save();
                mediaLibrary$startupMaintenance$1.L$0 = null;
                mediaLibrary$startupMaintenance$1.label = 2;
                return this.refreshAddedDatesOnce(mediaLibrary$startupMaintenance$1) == coroutineSingletons ? coroutineSingletons : unit;
            }
        }
        mediaLibrary$startupMaintenance$1 = new MediaLibrary$startupMaintenance$1(this, continuationImpl);
        Object obj2 = mediaLibrary$startupMaintenance$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = mediaLibrary$startupMaintenance$1.label;
        Unit unit2 = Unit.INSTANCE;
        if (i != 0) {
        }
        if (!this.isScanning()) {
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, java.util.Map] */
    public final Track track(String id) {
        Track track;
        Object obj;
        Track track2;
        Intrinsics.checkNotNullParameter(id, "id");
        SnapshotStateList snapshotStateList = this._tracks;
        int size = snapshotStateList.size();
        Integer num = (Integer) this.trackIndex.get(id);
        if (num != null) {
            if (num.intValue() < size && (track2 = (Track) CollectionsKt.getOrNull(num.intValue(), snapshotStateList)) != null && Intrinsics.areEqual(track2.id, id)) {
                return track2;
            }
            Iterator<E> it = snapshotStateList.getReadable$runtime_release().list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((Track) obj).id, id)) {
                    break;
                }
            }
            Track track3 = (Track) obj;
            if (track3 != null) {
                return track3;
            }
        }
        List list = this.hiddenTracks;
        Integer num2 = (Integer) this.hiddenIndex.get(id);
        if (num2 == null || (track = (Track) CollectionsKt.getOrNull(num2.intValue(), list)) == null || !Intrinsics.areEqual(track.id, id)) {
            return null;
        }
        return track;
    }

    public final ArrayList tracks(List ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        ArrayList arrayList = new ArrayList();
        Iterator it = ids.iterator();
        while (it.hasNext()) {
            Track track = track((String) it.next());
            if (track != null) {
                arrayList.add(track);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b3 A[LOOP:0: B:14:0x00ad->B:16:0x00b3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object warmSongKeys(List list, ContinuationImpl continuationImpl) {
        MediaLibrary$warmSongKeys$1 mediaLibrary$warmSongKeys$1;
        int i;
        int size;
        if (continuationImpl instanceof MediaLibrary$warmSongKeys$1) {
            mediaLibrary$warmSongKeys$1 = (MediaLibrary$warmSongKeys$1) continuationImpl;
            int i2 = mediaLibrary$warmSongKeys$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mediaLibrary$warmSongKeys$1.label = i2 - Integer.MIN_VALUE;
                Object obj = mediaLibrary$warmSongKeys$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = mediaLibrary$warmSongKeys$1.label;
                Unit unit = Unit.INSTANCE;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    HashSet hashSet = new HashSet();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        Track track = (Track) it.next();
                        Pattern pattern = DuplicateFinder.featInBrackets;
                        Intrinsics.checkNotNullParameter(track, "track");
                        DuplicateFinder.RawTags rawTags = new DuplicateFinder.RawTags(track.title, track.artist, track.albumArtist, track.album, track.getFileName());
                        if (!this.songKeyCache.containsKey(rawTags)) {
                            hashSet.add(rawTags);
                        }
                    }
                    if (hashSet.size() <= 300) {
                        return unit;
                    }
                    DefaultScheduler defaultScheduler = this.env.background;
                    MediaLibrary$warmSongKeys$made$1 mediaLibrary$warmSongKeys$made$1 = new MediaLibrary$warmSongKeys$made$1(hashSet, null);
                    mediaLibrary$warmSongKeys$1.L$0 = this;
                    mediaLibrary$warmSongKeys$1.label = 1;
                    obj = JobKt.withContext(defaultScheduler, mediaLibrary$warmSongKeys$made$1, mediaLibrary$warmSongKeys$1);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    this = mediaLibrary$warmSongKeys$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                HashMap hashMap = (HashMap) obj;
                size = hashMap.size() + this.songKeyCache.size();
                HashMap hashMap2 = this.songKeyCache;
                if (size > 60000) {
                    hashMap2.clear();
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    hashMap2.putIfAbsent((DuplicateFinder.RawTags) entry.getKey(), (SongKey) entry.getValue());
                }
                return unit;
            }
        }
        mediaLibrary$warmSongKeys$1 = new MediaLibrary$warmSongKeys$1(this, continuationImpl);
        Object obj2 = mediaLibrary$warmSongKeys$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = mediaLibrary$warmSongKeys$1.label;
        Unit unit2 = Unit.INSTANCE;
        if (i != 0) {
        }
        HashMap hashMap3 = (HashMap) obj2;
        size = hashMap3.size() + this.songKeyCache.size();
        HashMap hashMap22 = this.songKeyCache;
        if (size > 60000) {
        }
        while (r13.hasNext()) {
        }
        return unit2;
    }

    public final class DuplicateSnapshot {
        public final List hidden;
        public final DuplicateMemory memory;
        public static final Companion Companion = new Companion();
        public static final KSerializer[] $childSerializers = {null, new ArrayListSerializer(Track$$serializer.INSTANCE)};

        public final class Companion {
            public final KSerializer serializer() {
                return MediaLibrary$DuplicateSnapshot$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ DuplicateSnapshot(int i, DuplicateMemory duplicateMemory, List list) {
            this.memory = (i & 1) == 0 ? new DuplicateMemory() : duplicateMemory;
            if ((i & 2) == 0) {
                this.hidden = EmptyList.INSTANCE;
            } else {
                this.hidden = list;
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DuplicateSnapshot)) {
                return false;
            }
            DuplicateSnapshot duplicateSnapshot = (DuplicateSnapshot) obj;
            return Intrinsics.areEqual(this.memory, duplicateSnapshot.memory) && Intrinsics.areEqual(this.hidden, duplicateSnapshot.hidden);
        }

        public final int hashCode() {
            return this.hidden.hashCode() + (this.memory.hashCode() * 31);
        }

        public final String toString() {
            return "DuplicateSnapshot(memory=" + this.memory + ", hidden=" + this.hidden + ")";
        }

        public DuplicateSnapshot(DuplicateMemory memory, List hidden) {
            Intrinsics.checkNotNullParameter(memory, "memory");
            Intrinsics.checkNotNullParameter(hidden, "hidden");
            this.memory = memory;
            this.hidden = hidden;
        }
    }

    public final class LibrarySnapshot {
        public final List playlists;
        public final List recentlyPlayed;
        public final List roots;
        public final List tracks;
        public final int version;
        public static final Companion Companion = new Companion();
        public static final KSerializer[] $childSerializers = {new ArrayListSerializer(FolderRoot$$serializer.INSTANCE), new ArrayListSerializer(Track$$serializer.INSTANCE), new ArrayListSerializer(Playlist$$serializer.INSTANCE), new ArrayListSerializer(StringSerializer.INSTANCE), null};

        public final class Companion {
            public final KSerializer serializer() {
                return MediaLibrary$LibrarySnapshot$$serializer.INSTANCE;
            }
        }

        public LibrarySnapshot(List roots, AbstractPersistentList tracks, AbstractPersistentList playlists, List recentlyPlayed) {
            Intrinsics.checkNotNullParameter(roots, "roots");
            Intrinsics.checkNotNullParameter(tracks, "tracks");
            Intrinsics.checkNotNullParameter(playlists, "playlists");
            Intrinsics.checkNotNullParameter(recentlyPlayed, "recentlyPlayed");
            this.roots = roots;
            this.tracks = tracks;
            this.playlists = playlists;
            this.recentlyPlayed = recentlyPlayed;
            this.version = 1;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LibrarySnapshot)) {
                return false;
            }
            LibrarySnapshot librarySnapshot = (LibrarySnapshot) obj;
            return Intrinsics.areEqual(this.roots, librarySnapshot.roots) && Intrinsics.areEqual(this.tracks, librarySnapshot.tracks) && Intrinsics.areEqual(this.playlists, librarySnapshot.playlists) && Intrinsics.areEqual(this.recentlyPlayed, librarySnapshot.recentlyPlayed) && this.version == librarySnapshot.version;
        }

        public final int hashCode() {
            return Integer.hashCode(this.version) + ((this.recentlyPlayed.hashCode() + ((this.playlists.hashCode() + ((this.tracks.hashCode() + (this.roots.hashCode() * 31)) * 31)) * 31)) * 31);
        }

        public final String toString() {
            return "LibrarySnapshot(roots=" + this.roots + ", tracks=" + this.tracks + ", playlists=" + this.playlists + ", recentlyPlayed=" + this.recentlyPlayed + ", version=" + this.version + ")";
        }

        public /* synthetic */ LibrarySnapshot(int i, List list, List list2, List list3, List list4, int i2) {
            int i3 = i & 1;
            EmptyList emptyList = EmptyList.INSTANCE;
            if (i3 == 0) {
                this.roots = emptyList;
            } else {
                this.roots = list;
            }
            if ((i & 2) == 0) {
                this.tracks = emptyList;
            } else {
                this.tracks = list2;
            }
            if ((i & 4) == 0) {
                this.playlists = emptyList;
            } else {
                this.playlists = list3;
            }
            if ((i & 8) == 0) {
                this.recentlyPlayed = emptyList;
            } else {
                this.recentlyPlayed = list4;
            }
            if ((i & 16) == 0) {
                this.version = 1;
            } else {
                this.version = i2;
            }
        }
    }
}
