package com.sonora.player.library;

import coil.util.Bitmaps;
import com.sonora.player.App$$ExternalSyntheticLambda3;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class MediaLibrary$importDocumentsFolderNow$found$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ File $docs;
    public final /* synthetic */ HashSet $skipping;
    public /* synthetic */ Object L$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrary$importDocumentsFolderNow$found$1(File file, HashSet hashSet, Continuation continuation) {
        super(2, continuation);
        this.$docs = file;
        this.$skipping = hashSet;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MediaLibrary$importDocumentsFolderNow$found$1 mediaLibrary$importDocumentsFolderNow$found$1 = new MediaLibrary$importDocumentsFolderNow$found$1(this.$docs, this.$skipping, continuation);
        mediaLibrary$importDocumentsFolderNow$found$1.L$0 = obj;
        return mediaLibrary$importDocumentsFolderNow$found$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaLibrary$importDocumentsFolderNow$found$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object createFailure;
        ArrayList walk;
        File folder = this.$docs;
        ResultKt.throwOnFailure(obj);
        try {
            folder.mkdirs();
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
        Intrinsics.checkNotNullParameter(folder, "folder");
        try {
            createFailure = Boolean.valueOf(folder.isDirectory() && folder.canRead());
        } catch (Throwable th2) {
            createFailure = ResultKt.createFailure(th2);
        }
        Object obj2 = Boolean.FALSE;
        if (createFailure instanceof Result.Failure) {
            createFailure = obj2;
        }
        ArrayList arrayList = null;
        if (((Boolean) createFailure).booleanValue() && (walk = Bitmaps.walk(folder, this.$skipping, new App$$ExternalSyntheticLambda3(13))) != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = walk.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                Set set = AudioFormats.supported;
                String name = ((FolderWalker$Entry) next).file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (AudioFormats.isPlayable(AudioFormats.extensionOf(name))) {
                    arrayList2.add(next);
                }
            }
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList.add(((FolderWalker$Entry) it2.next()).relativePath);
            }
        }
        return arrayList;
    }
}
