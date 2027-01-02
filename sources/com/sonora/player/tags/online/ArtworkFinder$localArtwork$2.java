package com.sonora.player.tags.online;

import com.sonora.player.App;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import okio.Path;

/* loaded from: classes.dex */
public final class ArtworkFinder$localArtwork$2 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $albumKey;
    public final /* synthetic */ File $folder;
    public final /* synthetic */ ArtworkFinder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArtworkFinder$localArtwork$2(ArtworkFinder artworkFinder, File file, String str, Continuation continuation) {
        super(2, continuation);
        this.this$0 = artworkFinder;
        this.$folder = file;
        this.$albumKey = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ArtworkFinder$localArtwork$2(this.this$0, this.$folder, this.$albumKey, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ArtworkFinder$localArtwork$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        Path.Companion companion = this.this$0.host;
        File file = this.$folder;
        String albumKey = this.$albumKey;
        Intrinsics.checkNotNullParameter(albumKey, "albumKey");
        return App.getArtwork().importSidecarArtwork(file, albumKey);
    }
}
