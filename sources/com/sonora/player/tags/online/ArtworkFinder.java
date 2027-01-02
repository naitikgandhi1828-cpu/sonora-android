package com.sonora.player.tags.online;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableDoubleState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList;
import coil.size.Dimension;
import com.sonora.player.App;
import com.sonora.player.App$$ExternalSyntheticLambda0;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.Track;
import com.sonora.player.settings.AppSettings;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.ExecutorService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okio.Okio;
import okio.Path;

/* loaded from: classes.dex */
public final class ArtworkFinder {
    public static final DeezerLookup Companion = new DeezerLookup(2);
    public final HashSet attempted;
    public boolean cancelled;
    public final CoroutineContext home;
    public final Path.Companion host;
    public final ParcelableSnapshotMutableState isRunning$delegate;
    public final ParcelableSnapshotMutableIntState lastFoundCount$delegate;
    public App$$ExternalSyntheticLambda0 onArtworkFound;
    public final ParcelableSnapshotMutableDoubleState progress$delegate;
    public final ContextScope scope;
    public final ParcelableSnapshotMutableState status$delegate;

    public ArtworkFinder(Path.Companion companion, ContextScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.host = companion;
        this.scope = scope;
        Boolean bool = Boolean.FALSE;
        NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
        this.isRunning$delegate = AnchoredGroupPath.mutableStateOf(bool, neverEqualPolicy);
        this.progress$delegate = AnchoredGroupPath.mutableDoubleStateOf(0.0d);
        this.status$delegate = AnchoredGroupPath.mutableStateOf("", neverEqualPolicy);
        this.lastFoundCount$delegate = AnchoredGroupPath.mutableIntStateOf(0);
        this.attempted = new HashSet();
        CoroutineContext coroutineContext = (ContinuationInterceptor) scope.coroutineContext.get(ContinuationInterceptor.Key.$$INSTANCE);
        this.home = coroutineContext == null ? EmptyCoroutineContext.INSTANCE : coroutineContext;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0181 A[Catch: all -> 0x00b3, TRY_ENTER, TryCatch #0 {all -> 0x00b3, blocks: (B:15:0x00f6, B:19:0x0100, B:21:0x010a, B:26:0x016f, B:29:0x0181, B:30:0x01d2, B:34:0x01a0, B:37:0x01b0, B:51:0x0068, B:52:0x0077, B:54:0x0080, B:57:0x008a, B:62:0x00a1, B:65:0x00ab, B:73:0x00b6, B:75:0x00cb, B:77:0x00d9), top: B:50:0x0068 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01a0 A[Catch: all -> 0x00b3, TryCatch #0 {all -> 0x00b3, blocks: (B:15:0x00f6, B:19:0x0100, B:21:0x010a, B:26:0x016f, B:29:0x0181, B:30:0x01d2, B:34:0x01a0, B:37:0x01b0, B:51:0x0068, B:52:0x0077, B:54:0x0080, B:57:0x008a, B:62:0x00a1, B:65:0x00ab, B:73:0x00b6, B:75:0x00cb, B:77:0x00d9), top: B:50:0x0068 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0158 -> B:12:0x015d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$sweep(ArtworkFinder artworkFinder, ContinuationImpl continuationImpl) {
        ArtworkFinder$sweep$1 artworkFinder$sweep$1;
        int i;
        int i2;
        Iterator it;
        List list;
        boolean z;
        int i3;
        String str;
        ArtworkFinder artworkFinder2 = artworkFinder;
        if (continuationImpl instanceof ArtworkFinder$sweep$1) {
            artworkFinder$sweep$1 = (ArtworkFinder$sweep$1) continuationImpl;
            int i4 = artworkFinder$sweep$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                artworkFinder$sweep$1.label = i4 - Integer.MIN_VALUE;
                Object obj = artworkFinder$sweep$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = artworkFinder$sweep$1.label;
                Unit unit = Unit.INSTANCE;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!artworkFinder.isRunning()) {
                        Boolean bool = Boolean.TRUE;
                        ParcelableSnapshotMutableState parcelableSnapshotMutableState = artworkFinder2.isRunning$delegate;
                        parcelableSnapshotMutableState.setValue(bool);
                        i2 = 0;
                        artworkFinder2.cancelled = false;
                        artworkFinder2.progress$delegate.setDoubleValue(0.0d);
                        artworkFinder2.lastFoundCount$delegate.setIntValue(0);
                        try {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            ListIterator listIterator = App.getLibrary().tracks.listIterator();
                            while (true) {
                                ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
                                if (!itr.hasNext()) {
                                    break;
                                }
                                Track track = (Track) itr.next();
                                if (track.artworkKey == null) {
                                    HashMap hashMap = App.getLibrary().artworkOverrideMap;
                                    ExecutorService executorService = MediaLibrary.saveQueue;
                                    if (!(hashMap.get(Okio.tagOverrideKey(track)) != null) && !linkedHashMap.containsKey(track.getAlbumKey())) {
                                        linkedHashMap.put(track.getAlbumKey(), track);
                                    }
                                }
                            }
                            Collection values = linkedHashMap.values();
                            Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
                            List list2 = CollectionsKt.toList(values);
                            if (list2.isEmpty()) {
                                artworkFinder2.status$delegate.setValue("Every album already has artwork.");
                                parcelableSnapshotMutableState.setValue(Boolean.FALSE);
                            } else {
                                boolean booleanValue = ((Boolean) App.getSettings().downloadMissingArtwork$delegate.getValue(AppSettings.$$delegatedProperties[82])).booleanValue();
                                it = list2.iterator();
                                list = list2;
                                z = booleanValue;
                                i3 = 0;
                                if (it.hasNext()) {
                                }
                                artworkFinder2.progress$delegate.setDoubleValue(1.0d);
                                artworkFinder2.lastFoundCount$delegate.setIntValue(i3);
                                if (artworkFinder2.cancelled) {
                                }
                                artworkFinder2.status$delegate.setValue(str);
                                artworkFinder2.isRunning$delegate.setValue(Boolean.FALSE);
                            }
                        } catch (Throwable th) {
                            th = th;
                            artworkFinder2.isRunning$delegate.setValue(Boolean.FALSE);
                            throw th;
                        }
                    }
                    return unit;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i5 = artworkFinder$sweep$1.I$1;
                i3 = artworkFinder$sweep$1.I$0;
                z = artworkFinder$sweep$1.Z$0;
                it = artworkFinder$sweep$1.L$2;
                list = artworkFinder$sweep$1.L$1;
                ArtworkFinder artworkFinder3 = artworkFinder$sweep$1.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    if (((Boolean) obj).booleanValue()) {
                        i2 = i5;
                        artworkFinder2 = artworkFinder3;
                    } else {
                        i3++;
                        i2 = i5;
                        artworkFinder2 = artworkFinder3;
                    }
                    if (it.hasNext()) {
                        int i6 = i2 + 1;
                        Track track2 = (Track) it.next();
                        if (!artworkFinder2.cancelled) {
                            artworkFinder2.status$delegate.setValue(track2.getDisplayAlbum() + " — " + i6 + " of " + list.size());
                            artworkFinder2.progress$delegate.setDoubleValue(((double) i2) / ((double) list.size()));
                            artworkFinder$sweep$1 = artworkFinder$sweep$1;
                            artworkFinder$sweep$1.L$0 = artworkFinder2;
                            artworkFinder$sweep$1.L$1 = list;
                            artworkFinder$sweep$1.L$2 = it;
                            artworkFinder$sweep$1.Z$0 = z;
                            artworkFinder$sweep$1.I$0 = i3;
                            artworkFinder$sweep$1.I$1 = i6;
                            artworkFinder$sweep$1.label = 1;
                            obj = artworkFinder2.find(track2, z, artworkFinder$sweep$1);
                            if (obj == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            artworkFinder3 = artworkFinder2;
                            i5 = i6;
                            if (((Boolean) obj).booleanValue()) {
                            }
                            if (it.hasNext()) {
                            }
                        }
                    }
                    artworkFinder2.progress$delegate.setDoubleValue(1.0d);
                    artworkFinder2.lastFoundCount$delegate.setIntValue(i3);
                    if (artworkFinder2.cancelled) {
                        str = "Found artwork for " + i3 + " of " + list.size() + " album" + (list.size() == 1 ? "" : "s") + ".";
                    } else {
                        str = "Stopped after " + i3 + " of " + list.size() + ".";
                    }
                    artworkFinder2.status$delegate.setValue(str);
                    artworkFinder2.isRunning$delegate.setValue(Boolean.FALSE);
                    return unit;
                } catch (Throwable th2) {
                    th = th2;
                    artworkFinder2 = artworkFinder3;
                    artworkFinder2.isRunning$delegate.setValue(Boolean.FALSE);
                    throw th;
                }
            }
        }
        artworkFinder$sweep$1 = new ArtworkFinder$sweep$1(artworkFinder2, continuationImpl);
        Object obj2 = artworkFinder$sweep$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = artworkFinder$sweep$1.label;
        Unit unit2 = Unit.INSTANCE;
        if (i != 0) {
        }
    }

    public final void adopt(String str, String forAlbumKey) {
        Intrinsics.checkNotNullParameter(forAlbumKey, "forAlbumKey");
        MediaLibrary library = App.getLibrary();
        AbstractPersistentList<Track> abstractPersistentList = library._tracks.getReadable$runtime_release().list;
        ArrayList arrayList = null;
        int i = 0;
        for (Track track : abstractPersistentList) {
            int i2 = i + 1;
            if (!Intrinsics.areEqual(track.artworkKey, str) && Intrinsics.areEqual(track.getAlbumKey(), forAlbumKey)) {
                HashMap hashMap = library.artworkOverrideMap;
                ExecutorService executorService = MediaLibrary.saveQueue;
                if (hashMap.get(Okio.tagOverrideKey(track)) == null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList(abstractPersistentList);
                    }
                    arrayList.set(i, Track.copy$default(track, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, 0, str, false, -1, 11));
                }
            }
            i = i2;
        }
        if (arrayList != null) {
            library.assignTracks(arrayList);
            library.scheduleSave();
        }
        App$$ExternalSyntheticLambda0 app$$ExternalSyntheticLambda0 = this.onArtworkFound;
        if (app$$ExternalSyntheticLambda0 != null) {
            app$$ExternalSyntheticLambda0.invoke(forAlbumKey);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|25|6|7|(0)(0)|11|12|13|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0027, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004a, code lost:
    
        throw r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0044, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object find(Track track, boolean z, ContinuationImpl continuationImpl) {
        ArtworkFinder$find$1 artworkFinder$find$1;
        int i;
        if (continuationImpl instanceof ArtworkFinder$find$1) {
            artworkFinder$find$1 = (ArtworkFinder$find$1) continuationImpl;
            int i2 = artworkFinder$find$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                artworkFinder$find$1.label = i2 - Integer.MIN_VALUE;
                Object obj = artworkFinder$find$1.result;
                Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = artworkFinder$find$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    artworkFinder$find$1.label = 1;
                    obj = findOrThrow(track, z, artworkFinder$find$1);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                boolean z2 = ((Boolean) obj).booleanValue();
                return Boolean.valueOf(z2);
            }
        }
        artworkFinder$find$1 = new ArtworkFinder$find$1(this, continuationImpl);
        Object obj3 = artworkFinder$find$1.result;
        Object obj22 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = artworkFinder$find$1.label;
        if (i != 0) {
        }
        boolean z22 = ((Boolean) obj3).booleanValue();
        return Boolean.valueOf(z22);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00f3 -> B:14:0x00f5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0113 -> B:12:0x0116). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object findOrThrow(Track track, boolean z, ContinuationImpl continuationImpl) {
        ArtworkFinder$findOrThrow$1 artworkFinder$findOrThrow$1;
        int i;
        String forAlbumKey;
        Object localArtwork;
        String str;
        Iterator it;
        ArtworkFinder$findOrThrow$1 artworkFinder$findOrThrow$12;
        String str2;
        byte[] bArr;
        if (continuationImpl instanceof ArtworkFinder$findOrThrow$1) {
            artworkFinder$findOrThrow$1 = (ArtworkFinder$findOrThrow$1) continuationImpl;
            int i2 = artworkFinder$findOrThrow$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                artworkFinder$findOrThrow$1.label = i2 - Integer.MIN_VALUE;
                Object obj = artworkFinder$findOrThrow$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = artworkFinder$findOrThrow$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    forAlbumKey = track.getAlbumKey();
                    Intrinsics.checkNotNullParameter(forAlbumKey, "forAlbumKey");
                    String hasArtwork = App.getArtwork().hasArtwork(forAlbumKey);
                    if (hasArtwork != null) {
                        adopt(hasArtwork, forAlbumKey);
                        return Boolean.TRUE;
                    }
                    artworkFinder$findOrThrow$1.L$0 = this;
                    artworkFinder$findOrThrow$1.L$1 = track;
                    artworkFinder$findOrThrow$1.L$2 = forAlbumKey;
                    artworkFinder$findOrThrow$1.Z$0 = z;
                    artworkFinder$findOrThrow$1.label = 1;
                    localArtwork = localArtwork(track, forAlbumKey, artworkFinder$findOrThrow$1);
                    if (localArtwork == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else if (i == 1) {
                    z = artworkFinder$findOrThrow$1.Z$0;
                    String str3 = artworkFinder$findOrThrow$1.L$2;
                    track = artworkFinder$findOrThrow$1.L$1;
                    ArtworkFinder artworkFinder = artworkFinder$findOrThrow$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    forAlbumKey = str3;
                    this = artworkFinder;
                    localArtwork = obj;
                } else if (i == 2) {
                    Iterator it2 = artworkFinder$findOrThrow$1.L$3;
                    String str4 = artworkFinder$findOrThrow$1.L$2;
                    Track track2 = artworkFinder$findOrThrow$1.L$1;
                    ArtworkFinder artworkFinder2 = artworkFinder$findOrThrow$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    it = it2;
                    this = artworkFinder2;
                    artworkFinder$findOrThrow$12 = artworkFinder$findOrThrow$1;
                    str2 = str4;
                    track = track2;
                    bArr = (byte[]) obj;
                    if (bArr != null) {
                    }
                    forAlbumKey = str2;
                    artworkFinder$findOrThrow$1 = artworkFinder$findOrThrow$12;
                    if (!it.hasNext()) {
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Iterator it3 = artworkFinder$findOrThrow$1.L$3;
                    String str5 = artworkFinder$findOrThrow$1.L$2;
                    Track track3 = artworkFinder$findOrThrow$1.L$1;
                    ArtworkFinder artworkFinder3 = artworkFinder$findOrThrow$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    it = it3;
                    this = artworkFinder3;
                    artworkFinder$findOrThrow$12 = artworkFinder$findOrThrow$1;
                    str2 = str5;
                    track = track3;
                    String str6 = (String) obj;
                    if (str6 != null) {
                        this.adopt(str6, str2);
                        return Boolean.TRUE;
                    }
                    forAlbumKey = str2;
                    artworkFinder$findOrThrow$1 = artworkFinder$findOrThrow$12;
                    if (!it.hasNext()) {
                        LookupSource lookupSource = (LookupSource) it.next();
                        CoroutineContext coroutineContext = artworkFinder$findOrThrow$1._context;
                        Intrinsics.checkNotNull(coroutineContext);
                        if (!JobKt.isActive(coroutineContext) || (this.isRunning() && this.cancelled)) {
                            return Boolean.FALSE;
                        }
                        DeezerLookup deezerLookup = Companion;
                        String effectiveAlbumArtist = track.getEffectiveAlbumArtist();
                        String displayAlbum = track.getDisplayAlbum();
                        artworkFinder$findOrThrow$1.L$0 = this;
                        artworkFinder$findOrThrow$1.L$1 = track;
                        artworkFinder$findOrThrow$1.L$2 = forAlbumKey;
                        artworkFinder$findOrThrow$1.L$3 = it;
                        artworkFinder$findOrThrow$1.label = 2;
                        Serializable downloadCover = deezerLookup.downloadCover(lookupSource, effectiveAlbumArtist, displayAlbum, artworkFinder$findOrThrow$1);
                        if (downloadCover == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        ArtworkFinder$findOrThrow$1 artworkFinder$findOrThrow$13 = artworkFinder$findOrThrow$1;
                        str2 = forAlbumKey;
                        obj = downloadCover;
                        artworkFinder$findOrThrow$12 = artworkFinder$findOrThrow$13;
                        bArr = (byte[]) obj;
                        if (bArr != null) {
                            artworkFinder$findOrThrow$12.L$0 = this;
                            artworkFinder$findOrThrow$12.L$1 = track;
                            artworkFinder$findOrThrow$12.L$2 = str2;
                            artworkFinder$findOrThrow$12.L$3 = it;
                            artworkFinder$findOrThrow$12.label = 3;
                            this.getClass();
                            DefaultScheduler defaultScheduler = Dispatchers.Default;
                            obj = JobKt.withContext(DefaultIoScheduler.INSTANCE, new ArtworkFinder$store$2(this, bArr, str2, null), artworkFinder$findOrThrow$12);
                            if (obj == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            String str62 = (String) obj;
                            if (str62 != null) {
                            }
                        }
                        forAlbumKey = str2;
                        artworkFinder$findOrThrow$1 = artworkFinder$findOrThrow$12;
                        if (!it.hasNext()) {
                            return Boolean.FALSE;
                        }
                    }
                }
                str = (String) localArtwork;
                if (str == null) {
                    this.adopt(str, forAlbumKey);
                    return Boolean.TRUE;
                }
                if (!z) {
                    return Boolean.FALSE;
                }
                LookupSource.Companion.getClass();
                it = DeezerLookup.getEnabledSources().iterator();
                if (!it.hasNext()) {
                }
            }
        }
        artworkFinder$findOrThrow$1 = new ArtworkFinder$findOrThrow$1(this, continuationImpl);
        Object obj2 = artworkFinder$findOrThrow$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = artworkFinder$findOrThrow$1.label;
        if (i != 0) {
        }
        str = (String) localArtwork;
        if (str == null) {
        }
    }

    public final boolean isRunning() {
        return ((Boolean) this.isRunning$delegate.getValue()).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0166 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0165 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0143 -> B:14:0x011b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x015e -> B:12:0x0161). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object localArtwork(Track track, String str, ContinuationImpl continuationImpl) {
        ArtworkFinder$localArtwork$1 artworkFinder$localArtwork$1;
        int i;
        File file;
        File parentFile;
        Object withContext;
        String str2;
        Iterator it;
        byte[] bArr;
        if (continuationImpl instanceof ArtworkFinder$localArtwork$1) {
            artworkFinder$localArtwork$1 = (ArtworkFinder$localArtwork$1) continuationImpl;
            int i2 = artworkFinder$localArtwork$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                artworkFinder$localArtwork$1.label = i2 - Integer.MIN_VALUE;
                Object obj = artworkFinder$localArtwork$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = artworkFinder$localArtwork$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Intrinsics.checkNotNullParameter(track, "track");
                    file = App.getLibrary().file(track);
                    if (file == null || (parentFile = file.getAbsoluteFile().getParentFile()) == null) {
                        return null;
                    }
                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                    DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
                    ArtworkFinder$localArtwork$2 artworkFinder$localArtwork$2 = new ArtworkFinder$localArtwork$2(this, parentFile, str, null);
                    artworkFinder$localArtwork$1.L$0 = this;
                    artworkFinder$localArtwork$1.L$1 = track;
                    artworkFinder$localArtwork$1.L$2 = str;
                    artworkFinder$localArtwork$1.L$3 = file;
                    artworkFinder$localArtwork$1.label = 1;
                    withContext = JobKt.withContext(defaultIoScheduler, artworkFinder$localArtwork$2, artworkFinder$localArtwork$1);
                    if (withContext == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else if (i == 1) {
                    File file2 = artworkFinder$localArtwork$1.L$3;
                    str = (String) artworkFinder$localArtwork$1.L$2;
                    track = (Track) artworkFinder$localArtwork$1.L$1;
                    ArtworkFinder artworkFinder = artworkFinder$localArtwork$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    file = file2;
                    this = artworkFinder;
                    withContext = obj;
                } else if (i == 2) {
                    Iterator it2 = (Iterator) artworkFinder$localArtwork$1.L$2;
                    String str3 = (String) artworkFinder$localArtwork$1.L$1;
                    ArtworkFinder artworkFinder2 = artworkFinder$localArtwork$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    it = it2;
                    this = artworkFinder2;
                    str = str3;
                    bArr = (byte[]) obj;
                    if (bArr != null) {
                    }
                    if (!it.hasNext()) {
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Iterator it3 = (Iterator) artworkFinder$localArtwork$1.L$2;
                    String str4 = (String) artworkFinder$localArtwork$1.L$1;
                    ArtworkFinder artworkFinder3 = artworkFinder$localArtwork$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    it = it3;
                    this = artworkFinder3;
                    str = str4;
                    String str5 = (String) obj;
                    if (str5 != null) {
                        return str5;
                    }
                    if (!it.hasNext()) {
                        File file3 = (File) it.next();
                        DefaultScheduler defaultScheduler2 = Dispatchers.Default;
                        DefaultIoScheduler defaultIoScheduler2 = DefaultIoScheduler.INSTANCE;
                        ArtworkFinder$localArtwork$data$1 artworkFinder$localArtwork$data$1 = new ArtworkFinder$localArtwork$data$1(file3, null);
                        artworkFinder$localArtwork$1.L$0 = this;
                        artworkFinder$localArtwork$1.L$1 = str;
                        artworkFinder$localArtwork$1.L$2 = it;
                        artworkFinder$localArtwork$1.L$3 = null;
                        artworkFinder$localArtwork$1.label = 2;
                        obj = JobKt.withContext(defaultIoScheduler2, artworkFinder$localArtwork$data$1, artworkFinder$localArtwork$1);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        bArr = (byte[]) obj;
                        if (bArr != null) {
                            artworkFinder$localArtwork$1.L$0 = this;
                            artworkFinder$localArtwork$1.L$1 = str;
                            artworkFinder$localArtwork$1.L$2 = it;
                            artworkFinder$localArtwork$1.label = 3;
                            this.getClass();
                            DefaultScheduler defaultScheduler3 = Dispatchers.Default;
                            obj = JobKt.withContext(DefaultIoScheduler.INSTANCE, new ArtworkFinder$store$2(this, bArr, str, null), artworkFinder$localArtwork$1);
                            if (obj == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            String str52 = (String) obj;
                            if (str52 != null) {
                            }
                        }
                        if (!it.hasNext()) {
                            return null;
                        }
                    }
                }
                str2 = (String) withContext;
                if (str2 == null) {
                    return str2;
                }
                Path.Companion companion = this.host;
                MediaLibrary library = App.getLibrary();
                ArrayList arrayList = new ArrayList();
                ListIterator listIterator = library.tracks.listIterator();
                while (true) {
                    ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
                    if (!itr.hasNext()) {
                        break;
                    }
                    Object next = itr.next();
                    Track track2 = (Track) next;
                    if (Intrinsics.areEqual(track2.getAlbumKey(), str)) {
                        if (!Intrinsics.areEqual(track2.id, track.id)) {
                            arrayList.add(next);
                        }
                    }
                }
                List<Track> take = CollectionsKt.take(arrayList, 8);
                ArrayList arrayList2 = new ArrayList();
                for (Track track3 : take) {
                    Intrinsics.checkNotNullParameter(track3, "track");
                    File file4 = App.getLibrary().file(track3);
                    if (file4 != null) {
                        arrayList2.add(file4);
                    }
                }
                it = CollectionsKt.plus((Collection) Dimension.listOf(file), (Iterable) arrayList2).iterator();
                if (!it.hasNext()) {
                }
            }
        }
        artworkFinder$localArtwork$1 = new ArtworkFinder$localArtwork$1(this, continuationImpl);
        Object obj2 = artworkFinder$localArtwork$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = artworkFinder$localArtwork$1.label;
        if (i != 0) {
        }
        str2 = (String) withContext;
        if (str2 == null) {
        }
    }
}
