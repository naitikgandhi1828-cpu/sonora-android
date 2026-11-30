package com.sonora.player.ui.visual;

import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.CacheDrawScope$onDrawBehind$1;
import androidx.compose.ui.geometry.Size;
import coil.ImageLoaders;
import com.sonora.player.ui.common.DialogsKt$$ExternalSyntheticLambda18;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class CoverArtViewKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ long f$0;
    public final /* synthetic */ float f$1;
    public final /* synthetic */ float f$2;
    public final /* synthetic */ float f$3;

    public /* synthetic */ CoverArtViewKt$$ExternalSyntheticLambda0(long j, float f, float f2, float f3) {
        this.f$0 = j;
        this.f$1 = f;
        this.f$2 = f2;
        this.f$3 = f3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CacheDrawScope drawWithCache = (CacheDrawScope) obj;
        Intrinsics.checkNotNullParameter(drawWithCache, "$this$drawWithCache");
        return drawWithCache.onDrawWithContent(new CacheDrawScope$onDrawBehind$1(0, new DialogsKt$$ExternalSyntheticLambda18(ImageLoaders.m652shadowPaintek8zF_U(drawWithCache.getDensity() * this.f$1, drawWithCache.getDensity() * this.f$2, this.f$0), Math.min(drawWithCache.getDensity() * this.f$3, Size.m293getMinDimensionimpl(drawWithCache.cacheParams.mo244getSizeNHjbRc()) / 2), 1)));
    }
}
