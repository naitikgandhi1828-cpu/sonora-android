package com.sonora.player.ui.browse;

import android.graphics.Bitmap;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import com.google.android.gms.signin.zaa;
import com.sonora.player.ui.common.ThemeManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes.dex */
public final class RootViewKt$RootView$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Bitmap $currentArtwork;
    public final /* synthetic */ ThemeManager $themes;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RootViewKt$RootView$1$1(ThemeManager themeManager, Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.$themes = themeManager;
        this.$currentArtwork = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new RootViewKt$RootView$1$1(this.$themes, this.$currentArtwork, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        RootViewKt$RootView$1$1 rootViewKt$RootView$1$1 = (RootViewKt$RootView$1$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        rootViewKt$RootView$1$1.invokeSuspend(unit);
        return unit;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ee  */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object createFailure;
        Pair pair;
        ?? r0;
        Bitmap bitmap;
        ResultKt.throwOnFailure(obj);
        EmptyList emptyList = EmptyList.INSTANCE;
        ThemeManager themeManager = this.$themes;
        Bitmap bitmap2 = this.$currentArtwork;
        if (bitmap2 == null) {
            themeManager.lastArtwork = new WeakReference(null);
            themeManager.hasArtwork = false;
            themeManager.lastAverage = null;
            themeManager.lastQuadrants = emptyList;
        } else if (themeManager.lastArtwork.get() != bitmap2 || !themeManager.hasArtwork) {
            themeManager.lastArtwork = new WeakReference(bitmap2);
            themeManager.hasArtwork = true;
            try {
            } catch (Throwable th) {
                createFailure = ResultKt.createFailure(th);
            }
            if (!bitmap2.isRecycled() && bitmap2.getWidth() > 0 && bitmap2.getHeight() > 0) {
                if (bitmap2.getConfig() == Bitmap.Config.HARDWARE) {
                    bitmap = bitmap2.copy(Bitmap.Config.ARGB_8888, false);
                    if (bitmap == null) {
                        createFailure = null;
                        if (createFailure instanceof Result.Failure) {
                            createFailure = null;
                        }
                        pair = (Pair) createFailure;
                        themeManager.lastAverage = pair != null ? (Color) pair.first : null;
                        if (pair != null && (r0 = (List) pair.second) != 0) {
                            emptyList = r0;
                        }
                        themeManager.lastQuadrants = emptyList;
                    }
                } else {
                    bitmap = bitmap2;
                }
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, 48, 48, true);
                Intrinsics.checkNotNullExpressionValue(createScaledBitmap, "createScaledBitmap(...)");
                int[] iArr = new int[2304];
                createScaledBitmap.getPixels(iArr, 0, 48, 0, 0, 48, 48);
                if (createScaledBitmap != bitmap) {
                    createScaledBitmap.recycle();
                }
                if (bitmap != bitmap2) {
                    bitmap.recycle();
                }
                int[] average = zaa.average(iArr, 0, 0, 48, 48);
                Color color = average != null ? new Color(ColorKt.Color(average[0], average[1], average[2], 255)) : null;
                List<int[]> quadrantColours = zaa.quadrantColours(iArr);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(quadrantColours, 10));
                for (int[] iArr2 : quadrantColours) {
                    arrayList.add(new Color(ColorKt.Color(iArr2[0], iArr2[1], iArr2[2], 255)));
                }
                createFailure = new Pair(color, arrayList);
                if (createFailure instanceof Result.Failure) {
                }
                pair = (Pair) createFailure;
                themeManager.lastAverage = pair != null ? (Color) pair.first : null;
                if (pair != null) {
                    emptyList = r0;
                }
                themeManager.lastQuadrants = emptyList;
            }
            createFailure = null;
            if (createFailure instanceof Result.Failure) {
            }
            pair = (Pair) createFailure;
            themeManager.lastAverage = pair != null ? (Color) pair.first : null;
            if (pair != null) {
            }
            themeManager.lastQuadrants = emptyList;
        }
        themeManager.recomputeArtworkColours();
        return Unit.INSTANCE;
    }
}
