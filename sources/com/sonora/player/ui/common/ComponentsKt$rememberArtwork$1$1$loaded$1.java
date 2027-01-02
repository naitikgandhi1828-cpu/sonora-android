package com.sonora.player.ui.common;

import android.graphics.Bitmap;
import com.sonora.player.library.ArtworkStore;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class ComponentsKt$rememberArtwork$1$1$loaded$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ String $key;
    public final /* synthetic */ ArtworkStore $store;
    public final /* synthetic */ boolean $useThumbnail;
    public /* synthetic */ Object L$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComponentsKt$rememberArtwork$1$1$loaded$1(boolean z, ArtworkStore artworkStore, String str, Continuation continuation) {
        super(2, continuation);
        this.$useThumbnail = z;
        this.$store = artworkStore;
        this.$key = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ComponentsKt$rememberArtwork$1$1$loaded$1 componentsKt$rememberArtwork$1$1$loaded$1 = new ComponentsKt$rememberArtwork$1$1$loaded$1(this.$useThumbnail, this.$store, this.$key, continuation);
        componentsKt$rememberArtwork$1$1$loaded$1.L$0 = obj;
        return componentsKt$rememberArtwork$1$1$loaded$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ComponentsKt$rememberArtwork$1$1$loaded$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object createFailure;
        ResultKt.throwOnFailure(obj);
        boolean z = this.$useThumbnail;
        ArtworkStore artworkStore = this.$store;
        String str = this.$key;
        try {
            if (z) {
                artworkStore.getClass();
                if (str != null && str.length() != 0) {
                    ArtworkStore.SizedCache sizedCache = artworkStore.thumbMemory;
                    createFailure = (Bitmap) sizedCache.get(str);
                    if (createFailure == null) {
                        createFailure = ArtworkStore.decode(new File((File) artworkStore.directory$delegate.getValue(), str.concat("_t.jpg")), 200, false);
                        if (createFailure == null) {
                            Bitmap decode = ArtworkStore.decode(artworkStore.fullFile(str), 200, false);
                            if (decode != null) {
                                createFailure = decode;
                            }
                        }
                        sizedCache.put(str, createFailure);
                    }
                }
                createFailure = null;
            } else {
                createFailure = ArtworkStore.image$default(artworkStore, str);
            }
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        if (createFailure instanceof Result.Failure) {
            return null;
        }
        return createFailure;
    }
}
