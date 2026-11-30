package com.sonora.player.library;

import com.sonora.player.library.MediaLibrary;
import com.sonora.player.tags.ArtworkChange;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class MediaLibrary$applyTagEditNow$outcomes$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ ArtworkChange $change;
    public final /* synthetic */ ArrayList $jobs;
    public final /* synthetic */ MediaLibrary this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrary$applyTagEditNow$outcomes$1(ArrayList arrayList, MediaLibrary mediaLibrary, ArtworkChange artworkChange, Continuation continuation) {
        super(2, continuation);
        this.$jobs = arrayList;
        this.this$0 = mediaLibrary;
        this.$change = artworkChange;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaLibrary$applyTagEditNow$outcomes$1(this.$jobs, this.this$0, this.$change, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaLibrary$applyTagEditNow$outcomes$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        MediaLibrary mediaLibrary = this.this$0;
        ArtworkChange artworkChange = this.$change;
        ArrayList<MediaLibrary.TagWriteJob> arrayList = this.$jobs;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        for (MediaLibrary.TagWriteJob tagWriteJob : arrayList) {
            try {
                mediaLibrary.env.writeTags.invoke(tagWriteJob.tags, artworkChange, tagWriteJob.file);
            } catch (Throwable th) {
                String message = th.getMessage();
                if (message != null) {
                    r3 = StringsKt.isBlank(message) ? null : message;
                    if (r3 != null) {
                    }
                }
                r3 = "The write didn't finish.";
            }
            arrayList2.add(r3);
        }
        return arrayList2;
    }
}
