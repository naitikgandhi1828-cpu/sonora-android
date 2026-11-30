package com.sonora.player.tags.online;

import com.sonora.player.tags.TagFields;
import com.sonora.player.tags.TagReader;
import java.io.File;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class ArtworkFinder$localArtwork$data$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ File $candidate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArtworkFinder$localArtwork$data$1(File file, Continuation continuation) {
        super(2, continuation);
        this.$candidate = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ArtworkFinder$localArtwork$data$1(this.$candidate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ArtworkFinder$localArtwork$data$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ResultKt.throwOnFailure(obj);
        Set set = TagReader.mp4FirstAtoms;
        File file = this.$candidate;
        Intrinsics.checkNotNullParameter(file, "file");
        TagFields parse = TagReader.parse(file, true);
        if (parse != null) {
            return parse.artwork;
        }
        return null;
    }
}
