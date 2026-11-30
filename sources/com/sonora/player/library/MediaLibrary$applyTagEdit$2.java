package com.sonora.player.library;

import com.sonora.player.tags.ArtworkChange;
import com.sonora.player.tags.TagSet;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class MediaLibrary$applyTagEdit$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ ArtworkChange $artwork;
    public final /* synthetic */ TagSet $tags;
    public final /* synthetic */ List $trackIds;
    public final /* synthetic */ boolean $writeToFiles;
    public int label;
    public final /* synthetic */ MediaLibrary this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrary$applyTagEdit$2(MediaLibrary mediaLibrary, List list, TagSet tagSet, ArtworkChange artworkChange, boolean z, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaLibrary;
        this.$trackIds = list;
        this.$tags = tagSet;
        this.$artwork = artworkChange;
        this.$writeToFiles = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaLibrary$applyTagEdit$2(this.this$0, this.$trackIds, this.$tags, this.$artwork, this.$writeToFiles, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaLibrary$applyTagEdit$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = MediaLibrary.access$applyTagEditNow(this.this$0, this.$trackIds, this.$tags, this.$artwork, this.$writeToFiles, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
