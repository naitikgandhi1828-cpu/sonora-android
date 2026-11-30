package com.sonora.player.ui.settings;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import coil.util.Collections;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class AppIconPickerViewKt$AppIconPickerView$2$1$image$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ int $pixelSide;
    public final /* synthetic */ int $res;
    public final /* synthetic */ Resources $resources;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppIconPickerViewKt$AppIconPickerView$2$1$image$1(Resources resources, int i, int i2, Continuation continuation) {
        super(2, continuation);
        this.$resources = resources;
        this.$res = i;
        this.$pixelSide = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AppIconPickerViewKt$AppIconPickerView$2$1$image$1(this.$resources, this.$res, this.$pixelSide, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AppIconPickerViewKt$AppIconPickerView$2$1$image$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object createFailure;
        ResultKt.throwOnFailure(obj);
        Resources resources = this.$resources;
        Intrinsics.checkNotNull(resources);
        int i = this.$res;
        float f = AppIconPickerViewKt.thumbnailSize;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inScaled = false;
            Bitmap decodeResource = BitmapFactory.decodeResource(resources, i, options);
            if (decodeResource == null) {
                createFailure = null;
            } else {
                int width = decodeResource.getWidth();
                int height = decodeResource.getHeight();
                int min = Math.min(width, height);
                int coerceIn = Collections.coerceIn(Math.round(Collections.coerceIn(0.6944444f, 0.01f, 1.0f) * min), 1, Math.max(1, min));
                int[] iArr = {(width - coerceIn) / 2, (height - coerceIn) / 2, coerceIn};
                int i2 = iArr[0];
                int i3 = iArr[1];
                int i4 = iArr[2];
                Bitmap createBitmap = Bitmap.createBitmap(decodeResource, i2, i3, i4, i4);
                Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
                if (createBitmap != decodeResource) {
                    decodeResource.recycle();
                }
                int i5 = this.$pixelSide;
                if (i5 < 1) {
                    i5 = 1;
                }
                Bitmap createScaledBitmap = i4 > i5 ? Bitmap.createScaledBitmap(createBitmap, i5, i5, true) : createBitmap;
                Intrinsics.checkNotNull(createScaledBitmap);
                if (createScaledBitmap != createBitmap) {
                    createBitmap.recycle();
                }
                createFailure = new AndroidImageBitmap(createScaledBitmap);
            }
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        return (AndroidImageBitmap) (createFailure instanceof Result.Failure ? null : createFailure);
    }
}
