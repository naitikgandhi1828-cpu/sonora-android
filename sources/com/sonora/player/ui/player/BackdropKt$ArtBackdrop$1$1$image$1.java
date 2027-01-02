package com.sonora.player.ui.player;

import android.graphics.Bitmap;
import android.util.LruCache;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class BackdropKt$ArtBackdrop$1$1$image$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Bitmap $art;
    public final /* synthetic */ String $artKey;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackdropKt$ArtBackdrop$1$1$image$1(Bitmap bitmap, String str, Continuation continuation) {
        super(2, continuation);
        this.$art = bitmap;
        this.$artKey = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BackdropKt$ArtBackdrop$1$1$image$1(this.$art, this.$artKey, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BackdropKt$ArtBackdrop$1$1$image$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Result.Failure failure;
        Bitmap bitmap;
        Bitmap bitmap2;
        ResultKt.throwOnFailure(obj);
        LruCache lruCache = Backdrop.cache;
        Bitmap from = this.$art;
        Intrinsics.checkNotNullParameter(from, "from");
        LruCache lruCache2 = Backdrop.cache;
        String str = this.$artKey;
        if (str != null && (bitmap2 = (Bitmap) lruCache2.get(str)) != null) {
            return bitmap2;
        }
        try {
        } catch (Throwable th) {
            failure = ResultKt.createFailure(th);
        }
        if (!from.isRecycled() && from.getWidth() > 0 && from.getHeight() > 0) {
            if (from.getConfig() == Bitmap.Config.HARDWARE) {
                bitmap = from.copy(Bitmap.Config.ARGB_8888, false);
                if (bitmap == null) {
                    return null;
                }
            } else {
                bitmap = from;
            }
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, 64, 64, true);
            Intrinsics.checkNotNullExpressionValue(createScaledBitmap, "createScaledBitmap(...)");
            int[] iArr = new int[4096];
            createScaledBitmap.getPixels(iArr, 0, 64, 0, 0, 64, 64);
            if (createScaledBitmap != bitmap) {
                createScaledBitmap.recycle();
            }
            if (bitmap != from) {
                bitmap.recycle();
            }
            CloseableKt.gaussian(iArr);
            Bitmap createBitmap = Bitmap.createBitmap(64, 64, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
            createBitmap.setPixels(iArr, 0, 64, 0, 0, 64, 64);
            failure = createBitmap;
            boolean z = failure instanceof Result.Failure;
            Object obj2 = failure;
            if (z) {
                obj2 = null;
            }
            Bitmap bitmap3 = (Bitmap) obj2;
            if (bitmap3 == null) {
                return null;
            }
            if (str != null) {
                lruCache2.put(str, bitmap3);
            }
            return bitmap3;
        }
        return null;
    }
}
