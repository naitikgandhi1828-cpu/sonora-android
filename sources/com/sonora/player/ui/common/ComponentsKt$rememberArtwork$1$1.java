package com.sonora.player.ui.common;

import android.graphics.Bitmap;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import com.sonora.player.library.ArtworkStore;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* loaded from: classes.dex */
public final class ComponentsKt$rememberArtwork$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ MutableState $image$delegate;
    public final /* synthetic */ String $key;
    public final /* synthetic */ ArtworkStore $store;
    public final /* synthetic */ boolean $useThumbnail;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComponentsKt$rememberArtwork$1$1(String str, ArtworkStore artworkStore, boolean z, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$key = str;
        this.$store = artworkStore;
        this.$useThumbnail = z;
        this.$image$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ComponentsKt$rememberArtwork$1$1(this.$key, this.$store, this.$useThumbnail, this.$image$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ComponentsKt$rememberArtwork$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ArtworkStore artworkStore;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        MutableState mutableState = this.$image$delegate;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.$key;
            if (str == null || (artworkStore = this.$store) == null) {
                PaddingValuesImpl paddingValuesImpl = ComponentsKt.TrackRowPadding;
                mutableState.setValue(null);
                return unit;
            }
            boolean z = this.$useThumbnail;
            if (z) {
                Bitmap bitmap = str.length() == 0 ? null : (Bitmap) artworkStore.thumbMemory.get(str);
                if (bitmap != null) {
                    PaddingValuesImpl paddingValuesImpl2 = ComponentsKt.TrackRowPadding;
                    AndroidImageBitmap androidImageBitmap = (AndroidImageBitmap) mutableState.getValue();
                    if ((androidImageBitmap != null ? androidImageBitmap.bitmap : null) != bitmap) {
                        mutableState.setValue(new AndroidImageBitmap(bitmap));
                    }
                    return unit;
                }
            }
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
            ComponentsKt$rememberArtwork$1$1$loaded$1 componentsKt$rememberArtwork$1$1$loaded$1 = new ComponentsKt$rememberArtwork$1$1$loaded$1(z, artworkStore, str, null);
            this.label = 1;
            obj = JobKt.withContext(defaultIoScheduler, componentsKt$rememberArtwork$1$1$loaded$1, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap2 = (Bitmap) obj;
        Object androidImageBitmap2 = bitmap2 != null ? new AndroidImageBitmap(bitmap2) : null;
        PaddingValuesImpl paddingValuesImpl3 = ComponentsKt.TrackRowPadding;
        mutableState.setValue(androidImageBitmap2);
        return unit;
    }
}
