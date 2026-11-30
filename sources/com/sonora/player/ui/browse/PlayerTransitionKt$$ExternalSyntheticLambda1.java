package com.sonora.player.ui.browse;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.common.ArtworkAnchor;
import com.sonora.player.ui.common.ArtworkAnchors;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class PlayerTransitionKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ PlayerTransition f$0;

    public /* synthetic */ PlayerTransitionKt$$ExternalSyntheticLambda1(PlayerTransition playerTransition, int i) {
        this.$r8$classId = i;
        this.f$0 = playerTransition;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02c3  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        int i;
        float f6;
        int i2;
        float f7;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                DisposableEffectScope DisposableEffect = (DisposableEffectScope) obj;
                Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
                break;
            case 1:
                LayoutCoordinates it = (LayoutCoordinates) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                this.f$0.overlayCoords = it;
                break;
            case 2:
                DrawScope drawBehind = (DrawScope) obj;
                Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
                PlayerTransition playerTransition = this.f$0;
                Flight flight = (Flight) playerTransition.flight$delegate.getValue();
                if (flight != null) {
                    float coerceIn = Collections.coerceIn(((Number) playerTransition.progress.getValue()).floatValue(), 0.0f, 1.0f);
                    LayoutCoordinates layoutCoordinates = playerTransition.overlayCoords;
                    LayoutCoordinates layoutCoordinates2 = playerTransition.contentCoords;
                    float[] fArr = flight.smallBox;
                    ArtworkAnchor artworkAnchor = flight.small;
                    if (layoutCoordinates != null && artworkAnchor != null) {
                        artworkAnchor.readBounds(layoutCoordinates, fArr);
                    }
                    ArtworkAnchors artworkAnchors = playerTransition.anchors;
                    float[] fArr2 = flight.bigBox;
                    ArtworkAnchor artworkAnchor2 = artworkAnchors.player;
                    if (layoutCoordinates2 != null) {
                        float[] fArr3 = playerTransition.scratch;
                        if (artworkAnchor2.readBounds(layoutCoordinates2, fArr3)) {
                            ArraysKt.copyInto$default(0, 14, fArr3, fArr2);
                        }
                    }
                    if (artworkAnchor == null) {
                        playerTransition.fallbackInto(fArr2, fArr);
                    }
                    float lerp = Collections.lerp(fArr[0], fArr2[0], coerceIn);
                    float lerp2 = Collections.lerp(fArr[1], fArr2[1], coerceIn);
                    float lerp3 = Collections.lerp(fArr[2], fArr2[2], coerceIn);
                    float lerp4 = Collections.lerp(fArr[3], fArr2[3], coerceIn);
                    float f8 = lerp4 - lerp2;
                    if (lerp3 - lerp > 0.5f && f8 > 0.5f) {
                        float f9 = fArr[2] - fArr[0];
                        float f10 = fArr2[2] - fArr2[0];
                        float coerceIn2 = Collections.coerceIn(coerceIn, 0.0f, 1.0f);
                        float lerp5 = Collections.lerp(f9, f10, coerceIn2);
                        float lerp6 = Collections.lerp(f9 * flight.smallCorner, f10 * flight.bigCorner, coerceIn2);
                        float f11 = 2;
                        float coerceIn3 = Collections.coerceIn(lerp6, 0.0f, Math.max(0.0f, lerp5 / f11));
                        if (artworkAnchor == null) {
                            float coerceIn4 = Collections.coerceIn((coerceIn - 0.05f) / 0.55f, 0.0f, 1.0f);
                            f = (3.0f - (coerceIn4 * 2.0f)) * coerceIn4 * coerceIn4;
                        } else {
                            f = 1.0f;
                        }
                        if (f > 0.003f) {
                            boolean z = flight.vinyl;
                            if (z) {
                                float f12 = ((artworkAnchor2.rotation % 360.0f) + 360.0f) % 360.0f;
                                if (f12 > 180.0f) {
                                    f12 -= 360.0f;
                                }
                                float f13 = f12;
                                f2 = 0.0f;
                                f3 = 1.0f;
                                f4 = f13 * Collections.coerceIn(coerceIn, 0.0f, 1.0f);
                            } else {
                                f2 = 0.0f;
                                f3 = 1.0f;
                                f4 = 0.0f;
                            }
                            float lerp7 = Collections.lerp(flight.smallScrim, f2, Collections.coerceIn(coerceIn, f2, f3));
                            Bitmap bitmap = (Bitmap) playerTransition.artwork.invoke();
                            if (bitmap == null || bitmap.isRecycled() || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
                                bitmap = null;
                            }
                            Canvas nativeCanvas = AndroidCanvas_androidKt.getNativeCanvas(drawBehind.getDrawContext().getCanvas());
                            Path path = playerTransition.path;
                            path.rewind();
                            float f14 = f4;
                            path.addRoundRect(lerp, lerp2, lerp3, lerp4, coerceIn3, coerceIn3, Path.Direction.CW);
                            int save = nativeCanvas.save();
                            if (f14 == 0.0f) {
                                f5 = lerp3;
                            } else {
                                f5 = lerp3;
                                nativeCanvas.rotate(f14, (lerp + f5) / f11, (lerp2 + lerp4) / f11);
                            }
                            if (!z) {
                                float f15 = 0.45f * coerceIn * f;
                                if (f15 > 0.01f) {
                                    int coerceIn5 = Collections.coerceIn((int) (f15 * 255), 0, 255);
                                    Paint paint = playerTransition.shadowPaint;
                                    i = save;
                                    paint.setShadowLayer(drawBehind.getDensity() * Collections.lerp(3.0f, 26.0f, coerceIn), 0.0f, drawBehind.getDensity() * Collections.lerp(1.0f, 14.0f, coerceIn), coerceIn5 << 24);
                                    nativeCanvas.drawPath(path, paint);
                                    nativeCanvas.clipPath(path);
                                    Paint paint2 = playerTransition.fillPaint;
                                    if (bitmap == null) {
                                        int min = Math.min(bitmap.getWidth(), bitmap.getHeight());
                                        int width = (bitmap.getWidth() - min) / 2;
                                        int height = (bitmap.getHeight() - min) / 2;
                                        Rect rect = playerTransition.src;
                                        rect.set(width, height, width + min, min + height);
                                        RectF rectF = playerTransition.dst;
                                        rectF.set(lerp, lerp2, f5, lerp4);
                                        Paint paint3 = playerTransition.bitmapPaint;
                                        paint3.setAlpha(Collections.coerceIn((int) (255 * f), 0, 255));
                                        nativeCanvas.drawBitmap(bitmap, rect, rectF, paint3);
                                        f6 = f5;
                                        i2 = i;
                                    } else {
                                        paint2.setColor(playerTransition.placeholderArgb);
                                        paint2.setAlpha(Collections.coerceIn((int) ((playerTransition.placeholderArgb >>> 24) * f), 0, 255));
                                        f6 = f5;
                                        i2 = i;
                                        nativeCanvas.drawRect(lerp, lerp2, f6, lerp4, paint2);
                                    }
                                    if (lerp7 > 0.003f) {
                                        paint2.setColor(-16777216);
                                        paint2.setAlpha(Collections.coerceIn((int) (lerp7 * f * 255), 0, 255));
                                        nativeCanvas.drawRect(lerp, lerp2, f6, lerp4, paint2);
                                    }
                                    nativeCanvas.restoreToCount(i2);
                                }
                            }
                            i = save;
                            nativeCanvas.clipPath(path);
                            Paint paint22 = playerTransition.fillPaint;
                            if (bitmap == null) {
                            }
                            if (lerp7 > 0.003f) {
                            }
                            nativeCanvas.restoreToCount(i2);
                        }
                    }
                }
                break;
            case 3:
                ReusableGraphicsLayerScope graphicsLayer = (ReusableGraphicsLayerScope) obj;
                Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
                PlayerTransition playerTransition2 = this.f$0;
                float floatValue = ((Number) playerTransition2.progress.getValue()).floatValue();
                PlayerTransitionMath$Style style = playerTransition2.style;
                Intrinsics.checkNotNullParameter(style, "style");
                int[] iArr = PlayerTransitionMath$WhenMappings.$EnumSwitchMapping$0;
                if (iArr[style.ordinal()] == 1) {
                    f7 = Collections.coerceIn(floatValue, 0.0f, 1.0f);
                } else {
                    float coerceIn6 = Collections.coerceIn((floatValue - 0.3f) / 0.65f, 0.0f, 1.0f);
                    f7 = (3.0f - (coerceIn6 * 2.0f)) * coerceIn6 * coerceIn6;
                }
                graphicsLayer.setAlpha(f7);
                float coerceIn7 = iArr[style.ordinal()] == 2 ? (Collections.coerceIn(floatValue, 0.0f, 1.0f) * 0.100000024f) + 0.9f : 1.0f;
                graphicsLayer.setScaleX(coerceIn7);
                graphicsLayer.setScaleY(coerceIn7);
                Flight flight2 = (Flight) playerTransition2.flight$delegate.getValue();
                graphicsLayer.m352setTransformOrigin__ExYCQ(flight2 != null ? flight2.origin : TransformOrigin.Center);
                break;
            case 4:
                LayoutCoordinates it2 = (LayoutCoordinates) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                this.f$0.contentCoords = it2;
                break;
            case OffsetKt.Right /* 5 */:
                LayoutCoordinates it3 = (LayoutCoordinates) obj;
                Intrinsics.checkNotNullParameter(it3, "it");
                this.f$0.miniBarCoords = it3;
                break;
            default:
                ReusableGraphicsLayerScope graphicsLayer2 = (ReusableGraphicsLayerScope) obj;
                Intrinsics.checkNotNullParameter(graphicsLayer2, "$this$graphicsLayer");
                PlayerTransition playerTransition3 = this.f$0;
                float floatValue2 = ((Number) playerTransition3.miniAlpha.getValue()).floatValue();
                graphicsLayer2.setAlpha(floatValue2);
                graphicsLayer2.setTranslationY(playerTransition3.miniRises ? graphicsLayer2.graphicsDensity.getDensity() * (1.0f - Collections.coerceIn(floatValue2, 0.0f, 1.0f)) * 14.0f : 0.0f);
                break;
        }
        return Unit.INSTANCE;
    }
}
