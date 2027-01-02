package com.sonora.player.library;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList;
import coil.decode.BitmapFactoryDecoder$$ExternalSyntheticLambda0;
import coil.disk.DiskLruCache$$ExternalSyntheticLambda0;
import coil.util.Contexts;
import com.sonora.player.library.MetadataReader;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class MediaLibrary$indexFilesNow$read$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ File $base;
    public final /* synthetic */ AbstractPersistentList $knownTracks;
    public final /* synthetic */ double $minimumSeconds;
    public final /* synthetic */ List $relativePaths;
    public final /* synthetic */ String $rootId;
    public final /* synthetic */ MediaLibrary this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrary$indexFilesNow$read$1(List list, File file, MediaLibrary mediaLibrary, String str, double d, AbstractPersistentList abstractPersistentList, Continuation continuation) {
        super(2, continuation);
        this.$relativePaths = list;
        this.$base = file;
        this.this$0 = mediaLibrary;
        this.$rootId = str;
        this.$minimumSeconds = d;
        this.$knownTracks = abstractPersistentList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaLibrary$indexFilesNow$read$1(this.$relativePaths, this.$base, this.this$0, this.$rootId, this.$minimumSeconds, this.$knownTracks, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaLibrary$indexFilesNow$read$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        SynchronizedLazyImpl lazy = ResultKt.lazy(new BitmapFactoryDecoder$$ExternalSyntheticLambda0(8, this.$knownTracks));
        for (String str3 : this.$relativePaths) {
            if (hashSet.add(str3)) {
                File file = new File(this.$base, str3);
                Set set = AudioFormats.supported;
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (AudioFormats.isPlayable(AudioFormats.extensionOf(name)) && file.isFile()) {
                    MediaLibrary mediaLibrary = this.this$0;
                    MetadataReader.FileInfo readKeeping = Contexts.readKeeping(mediaLibrary.env.reader, file, this.$rootId, str3, new DiskLruCache$$ExternalSyntheticLambda0(8, hashMap));
                    if (readKeeping != null) {
                        Track track = readKeeping.track;
                        double d = track.duration;
                        if (d <= 0.0d || d >= this.$minimumSeconds) {
                            String albumKey = track.getAlbumKey();
                            String str4 = (String) hashMap.get(albumKey);
                            if (str4 == null) {
                                byte[] bArr = readKeeping.artwork;
                                if (bArr == null || (str2 = mediaLibrary.artwork.store(albumKey, bArr)) == null) {
                                    str2 = (String) ((HashMap) lazy.getValue()).get(albumKey);
                                }
                                if (str2 != null) {
                                    hashMap.put(albumKey, str2);
                                }
                                str = str2;
                            } else {
                                str = str4;
                            }
                            if (str != null) {
                                track = Track.copy$default(track, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, 0, str, false, -1, 11);
                            }
                            arrayList.add(track);
                        }
                    }
                }
            }
        }
        return arrayList;
    }
}
