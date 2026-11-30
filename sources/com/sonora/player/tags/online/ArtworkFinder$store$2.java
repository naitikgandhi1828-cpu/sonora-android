package com.sonora.player.tags.online;

import com.sonora.player.App;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import okio.Path;

/* loaded from: classes.dex */
public final class ArtworkFinder$store$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $albumKey;
    public final /* synthetic */ byte[] $data;
    public final /* synthetic */ ArtworkFinder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArtworkFinder$store$2(ArtworkFinder artworkFinder, byte[] bArr, String str, Continuation continuation) {
        super(2, continuation);
        this.this$0 = artworkFinder;
        this.$data = bArr;
        this.$albumKey = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ArtworkFinder$store$2(this.this$0, this.$data, this.$albumKey, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ArtworkFinder$store$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        Path.Companion companion = this.this$0.host;
        byte[] bArr = this.$data;
        String forAlbumKey = this.$albumKey;
        Intrinsics.checkNotNullParameter(forAlbumKey, "forAlbumKey");
        return App.getArtwork().store(forAlbumKey, bArr);
    }
}
