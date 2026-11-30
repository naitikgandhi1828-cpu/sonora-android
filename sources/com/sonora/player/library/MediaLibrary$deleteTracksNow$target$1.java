package com.sonora.player.library;

import java.io.File;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class MediaLibrary$deleteTracksNow$target$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Track $track;
    public final /* synthetic */ MediaLibrary this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrary$deleteTracksNow$target$1(MediaLibrary mediaLibrary, Track track, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaLibrary;
        this.$track = track;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaLibrary$deleteTracksNow$target$1(this.this$0, this.$track, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaLibrary$deleteTracksNow$target$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        File parentFile;
        Object createFailure;
        Object obj2;
        Object createFailure2;
        ResultKt.throwOnFailure(obj);
        MediaLibrary mediaLibrary = this.this$0;
        if (!((Boolean) mediaLibrary.env.hasStorageAccess.invoke()).booleanValue()) {
            return null;
        }
        Track track = this.$track;
        String str = track.rootId;
        boolean z = false;
        if (str == null) {
            File location = mediaLibrary.location(track);
            if (location == null || (parentFile = location.getParentFile()) == null) {
                return null;
            }
            try {
                if (parentFile.isDirectory() && parentFile.canRead()) {
                    z = true;
                }
                createFailure = Boolean.valueOf(z);
            } catch (Throwable th) {
                createFailure = ResultKt.createFailure(th);
            }
            Object obj3 = Boolean.FALSE;
            if (createFailure instanceof Result.Failure) {
                createFailure = obj3;
            }
            if (((Boolean) createFailure).booleanValue()) {
                return location;
            }
            return null;
        }
        Iterator it = mediaLibrary.getRoots().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            if (Intrinsics.areEqual(((FolderRoot) obj2).id, str)) {
                break;
            }
        }
        FolderRoot folderRoot = (FolderRoot) obj2;
        if (folderRoot == null) {
            return null;
        }
        File folder = mediaLibrary.folder(folderRoot);
        try {
            if (folder.isDirectory() && folder.canRead()) {
                z = true;
            }
            createFailure2 = Boolean.valueOf(z);
        } catch (Throwable th2) {
            createFailure2 = ResultKt.createFailure(th2);
        }
        Object obj4 = Boolean.FALSE;
        if (createFailure2 instanceof Result.Failure) {
            createFailure2 = obj4;
        }
        if (((Boolean) createFailure2).booleanValue()) {
            return new File(folder, track.relativePath);
        }
        return null;
    }
}
