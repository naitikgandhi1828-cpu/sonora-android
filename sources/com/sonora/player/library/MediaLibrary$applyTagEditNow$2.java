package com.sonora.player.library;

import com.sonora.player.tags.ArtworkChange;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class MediaLibrary$applyTagEditNow$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ ArtworkChange $requestedArtwork;
    public final /* synthetic */ String $storeKey;
    public final /* synthetic */ MediaLibrary this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaLibrary$applyTagEditNow$2(MediaLibrary mediaLibrary, ArtworkChange artworkChange, String str, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaLibrary;
        this.$requestedArtwork = artworkChange;
        this.$storeKey = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaLibrary$applyTagEditNow$2(this.this$0, this.$requestedArtwork, this.$storeKey, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaLibrary$applyTagEditNow$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        return this.this$0.artwork.store(this.$storeKey, ((ArtworkChange.Replace) this.$requestedArtwork).data);
    }
}
