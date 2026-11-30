package com.sonora.player.ui.browse;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutIdKt;
import coil.network.HttpException;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.tags.ID3TagWriter$$ExternalSyntheticLambda3;
import com.sonora.player.ui.common.ArtworkAnchor;
import com.sonora.player.ui.common.ArtworkAnchors;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class PlayerTransition {
    public final ArtworkAnchors anchors;
    public boolean animationsOff;
    public Function0 artwork;
    public final Paint bitmapPaint;
    public LayoutCoordinates contentCoords;
    public final RectF dst;
    public final Paint fillPaint;
    public final ParcelableSnapshotMutableState flight$delegate;
    public boolean hasTrack;
    public final ParcelableSnapshotMutableState isPresent$delegate;
    public final ParcelableSnapshotMutableState isShown$delegate;
    public StandaloneCoroutine job;
    public final Animatable miniAlpha;
    public LayoutCoordinates miniBarCoords;
    public boolean miniRises;
    public boolean miniUsable;
    public LayoutCoordinates overlayCoords;
    public final Path path;
    public int placeholderArgb;
    public final Animatable progress;
    public ContextScope scope;
    public final float[] scratch;
    public final Paint shadowPaint;
    public final Rect src;
    public PlayerTransitionMath$Style style;

    public PlayerTransition(boolean z, ArtworkAnchors artworkAnchors) {
        this.anchors = artworkAnchors;
        Boolean valueOf = Boolean.valueOf(z);
        NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
        this.isShown$delegate = AnchoredGroupPath.mutableStateOf(valueOf, neverEqualPolicy);
        this.isPresent$delegate = AnchoredGroupPath.mutableStateOf(Boolean.valueOf(z), neverEqualPolicy);
        this.progress = AnimatableKt.Animatable$default(z ? 1.0f : 0.0f);
        this.miniAlpha = AnimatableKt.Animatable$default(z ? 0.0f : 1.0f);
        this.flight$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        this.style = PlayerTransitionMath$Style.fly;
        this.artwork = PlayerTransition$artwork$1.INSTANCE;
        this.placeholderArgb = -13421773;
        this.scratch = new float[4];
        this.path = new Path();
        this.src = new Rect();
        this.dst = new RectF();
        this.bitmapPaint = new Paint(3);
        this.fillPaint = new Paint(1);
        Paint paint = new Paint(1);
        paint.setColor(0);
        this.shadowPaint = paint;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0039  */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v19, types: [androidx.compose.animation.core.Easing, com.sonora.player.ui.browse.PlayerTransition] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$run(PlayerTransition playerTransition, float f, ContinuationImpl continuationImpl) {
        PlayerTransition$run$1 playerTransition$run$1;
        int i;
        int i2;
        PlayerTransitionMath$Style playerTransitionMath$Style;
        PlayerTransitionMath$Style playerTransitionMath$Style2;
        CoroutineSingletons coroutineSingletons;
        Unit unit;
        PlayerTransition playerTransition2;
        int i3;
        PlayerTransition playerTransition3;
        LayoutCoordinates layoutCoordinates;
        LayoutCoordinates layoutCoordinates2;
        float[] fArr;
        ArtworkAnchor artworkAnchor;
        LayoutCoordinates layoutCoordinates3;
        Float f2;
        float f3;
        int i4;
        PlayerTransitionMath$Style playerTransitionMath$Style3;
        long j;
        Flight flight;
        int i5;
        int i6;
        ArrayList arrayList;
        float f4;
        Object createFailure;
        androidx.compose.ui.geometry.Rect rect;
        Object createFailure2;
        int i7;
        Float f5;
        int max;
        TweenSpec tween$default;
        ?? r1;
        PlayerTransition playerTransition4;
        int i8;
        PlayerTransition playerTransition5;
        PlayerTransition playerTransition6 = playerTransition;
        float f6 = f;
        playerTransition.getClass();
        if (continuationImpl instanceof PlayerTransition$run$1) {
            playerTransition$run$1 = (PlayerTransition$run$1) continuationImpl;
            int i9 = playerTransition$run$1.label;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                playerTransition$run$1.label = i9 - Integer.MIN_VALUE;
                Object obj = playerTransition$run$1.result;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = playerTransition$run$1.label;
                Unit unit2 = Unit.INSTANCE;
                PlayerTransitionMath$Style playerTransitionMath$Style4 = PlayerTransitionMath$Style.fade;
                switch (i) {
                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                        ResultKt.throwOnFailure(obj);
                        i2 = f6 == 1.0f ? 1 : 0;
                        boolean z = playerTransition6.animationsOff;
                        PlayerTransitionMath$Style playerTransitionMath$Style5 = PlayerTransitionMath$Style.instant;
                        playerTransitionMath$Style = z ? playerTransitionMath$Style5 : PlayerTransitionMath$Style.fly;
                        Animatable animatable = playerTransition6.progress;
                        if (playerTransitionMath$Style == playerTransitionMath$Style5) {
                            playerTransition.endFlight();
                            playerTransition6.style = playerTransitionMath$Style5;
                            Float f7 = new Float(f6);
                            playerTransition$run$1.L$0 = playerTransition6;
                            playerTransition$run$1.F$0 = f6;
                            playerTransition$run$1.label = 1;
                            if (animatable.snapTo(f7, playerTransition$run$1) == coroutineSingletons2) {
                                return coroutineSingletons2;
                            }
                            playerTransition6.finishAt(f6);
                            return unit2;
                        }
                        float floatValue = ((Number) animatable.getValue()).floatValue();
                        boolean z2 = floatValue <= 1.0E-4f || floatValue >= 0.9999f;
                        if (playerTransitionMath$Style == playerTransitionMath$Style4) {
                            playerTransition.endFlight();
                        } else if (((Flight) playerTransition6.flight$delegate.getValue()) == null) {
                            if (i2 != 0 && z2) {
                                playerTransition$run$1.L$0 = playerTransition6;
                                playerTransition$run$1.L$1 = playerTransitionMath$Style;
                                playerTransition$run$1.F$0 = f6;
                                playerTransition$run$1.I$0 = i2;
                                playerTransition$run$1.label = 2;
                                if (playerTransition6.awaitPlayerCover(playerTransition$run$1) == coroutineSingletons2) {
                                    return coroutineSingletons2;
                                }
                            }
                            PlayerTransitionMath$Style playerTransitionMath$Style6 = playerTransitionMath$Style;
                            int i10 = i2;
                            float f8 = f6;
                            playerTransition3 = playerTransition6;
                            layoutCoordinates = playerTransition3.overlayCoords;
                            if (layoutCoordinates != null && (layoutCoordinates2 = playerTransition3.contentCoords) != null && playerTransition3.hasTrack && layoutCoordinates.isAttached()) {
                                fArr = new float[4];
                                ArtworkAnchors artworkAnchors = playerTransition3.anchors;
                                artworkAnchor = artworkAnchors.player;
                                if (artworkAnchor.readBounds(layoutCoordinates2, fArr)) {
                                    LayoutCoordinates layoutCoordinates4 = playerTransition3.miniBarCoords;
                                    if (playerTransition3.miniUsable && layoutCoordinates4 != null && layoutCoordinates4.isAttached()) {
                                        layoutCoordinates3 = layoutCoordinates2;
                                        try {
                                            createFailure2 = Float.valueOf(Offset.m282getYimpl(layoutCoordinates.mo421localPositionOfR5De75A(layoutCoordinates4, 0L)));
                                        } catch (Throwable th) {
                                            createFailure2 = ResultKt.createFailure(th);
                                        }
                                        if (createFailure2 instanceof Result.Failure) {
                                            createFailure2 = null;
                                        }
                                        f2 = (Float) createFailure2;
                                    } else {
                                        layoutCoordinates3 = layoutCoordinates2;
                                        f2 = null;
                                    }
                                    ArrayList arrayList2 = artworkAnchors.rows;
                                    ArrayList arrayList3 = new ArrayList(arrayList2.size());
                                    f3 = f8;
                                    ArrayList arrayList4 = new ArrayList(arrayList2.size());
                                    Iterator it = arrayList2.iterator();
                                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                    while (it.hasNext()) {
                                        Object next = it.next();
                                        Iterator it2 = it;
                                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                        ArtworkAnchor artworkAnchor2 = (ArtworkAnchor) next;
                                        int i11 = i10;
                                        float[] fArr2 = new float[4];
                                        ArrayList arrayList5 = arrayList4;
                                        if (artworkAnchor2.readBounds(layoutCoordinates, fArr2)) {
                                            arrayList3.add(artworkAnchor2);
                                            PlayerTransitionMath$Style playerTransitionMath$Style7 = playerTransitionMath$Style6;
                                            Unit unit3 = unit2;
                                            PlayerTransitionMath$Style playerTransitionMath$Style8 = playerTransitionMath$Style4;
                                            CoroutineSingletons coroutineSingletons3 = coroutineSingletons2;
                                            androidx.compose.ui.geometry.Rect rect2 = new androidx.compose.ui.geometry.Rect(fArr2[0], fArr2[1], fArr2[2], fArr2[3]);
                                            LayoutCoordinates layoutCoordinates5 = artworkAnchor2.coordinates;
                                            if (layoutCoordinates5 != null && layoutCoordinates5.isAttached() && layoutCoordinates.isAttached() && LayoutIdKt.findRootCoordinates(layoutCoordinates5).equals(LayoutIdKt.findRootCoordinates(layoutCoordinates))) {
                                                try {
                                                    createFailure = layoutCoordinates.localBoundingBoxOf(layoutCoordinates5, true);
                                                } catch (Throwable th2) {
                                                    createFailure = ResultKt.createFailure(th2);
                                                }
                                                if (createFailure instanceof Result.Failure) {
                                                    createFailure = null;
                                                }
                                                rect = (androidx.compose.ui.geometry.Rect) createFailure;
                                            } else {
                                                rect = null;
                                            }
                                            arrayList5.add(new PlayerTransitionMath$RowCandidate(rect2, rect));
                                            i10 = i11;
                                            arrayList4 = arrayList5;
                                            it = it2;
                                            playerTransitionMath$Style6 = playerTransitionMath$Style7;
                                            unit2 = unit3;
                                            playerTransitionMath$Style4 = playerTransitionMath$Style8;
                                            coroutineSingletons2 = coroutineSingletons3;
                                        } else {
                                            i10 = i11;
                                            arrayList4 = arrayList5;
                                            it = it2;
                                        }
                                    }
                                    i4 = i10;
                                    playerTransitionMath$Style2 = playerTransitionMath$Style4;
                                    playerTransitionMath$Style3 = playerTransitionMath$Style6;
                                    coroutineSingletons = coroutineSingletons2;
                                    unit = unit2;
                                    ArrayList arrayList6 = arrayList4;
                                    int size = arrayList6.size();
                                    int i12 = -1;
                                    float f9 = 0.0f;
                                    int i13 = 0;
                                    while (i13 < size) {
                                        androidx.compose.ui.geometry.Rect rect3 = ((PlayerTransitionMath$RowCandidate) arrayList6.get(i13)).full;
                                        androidx.compose.ui.geometry.Rect rect4 = ((PlayerTransitionMath$RowCandidate) arrayList6.get(i13)).visible;
                                        if (rect4 == null || rect3.getWidth() <= 0.0f || rect3.getHeight() <= 0.0f) {
                                            i6 = size;
                                            arrayList = arrayList6;
                                        } else {
                                            float f10 = rect4.bottom;
                                            i6 = size;
                                            if (f2 != null) {
                                                f10 = Math.min(f10, f2.floatValue());
                                            }
                                            arrayList = arrayList6;
                                            float f11 = rect4.right - rect4.left;
                                            float f12 = f10 - rect4.top;
                                            if (f11 > 0.0f && f12 > 0.0f) {
                                                f4 = Collections.coerceIn((f11 * f12) / (rect3.getHeight() * rect3.getWidth()), 0.0f, 1.0f);
                                                if (f4 >= 0.6f && f4 > f9) {
                                                    f9 = f4;
                                                    i12 = i13;
                                                }
                                                i13++;
                                                size = i6;
                                                arrayList6 = arrayList;
                                            }
                                        }
                                        f4 = 0.0f;
                                        if (f4 >= 0.6f) {
                                            f9 = f4;
                                            i12 = i13;
                                        }
                                        i13++;
                                        size = i6;
                                        arrayList6 = arrayList;
                                    }
                                    float[] fArr3 = new float[4];
                                    boolean z3 = playerTransition3.miniUsable;
                                    ArtworkAnchor artworkAnchor3 = artworkAnchors.mini;
                                    float[] fArr4 = new float[4];
                                    int ordinal = (i12 >= 0 ? PlayerTransitionMath$Small.row : z3 && artworkAnchor3.readBounds(layoutCoordinates, fArr3) ? PlayerTransitionMath$Small.mini : PlayerTransitionMath$Small.none).ordinal();
                                    if (ordinal == 0) {
                                        artworkAnchor3 = (ArtworkAnchor) arrayList3.get(i12);
                                        artworkAnchor3.readBounds(layoutCoordinates, fArr4);
                                    } else if (ordinal == 1) {
                                        ArraysKt.copyInto$default(0, 14, fArr3, fArr4);
                                    } else {
                                        if (ordinal != 2) {
                                            throw new HttpException();
                                        }
                                        playerTransition3.fallbackInto(fArr, fArr4);
                                        artworkAnchor3 = null;
                                    }
                                    long mo420getSizeYbymL2g = layoutCoordinates3.mo420getSizeYbymL2g();
                                    int i14 = (int) (mo420getSizeYbymL2g >> 32);
                                    if (i14 <= 0 || (i5 = (int) (mo420getSizeYbymL2g & 4294967295L)) <= 0) {
                                        j = TransformOrigin.Center;
                                    } else {
                                        float f13 = 2;
                                        j = ColorKt.TransformOrigin(((fArr[0] + fArr[2]) / f13) / i14, ((fArr[1] + fArr[3]) / f13) / i5);
                                    }
                                    flight = new Flight(artworkAnchor3, fArr4, fArr, artworkAnchor3 != null ? artworkAnchor3.cornerFraction : artworkAnchor.cornerFraction, artworkAnchor3 != null ? artworkAnchor3.scrim : 0.0f, artworkAnchor.cornerFraction, artworkAnchor.insetFraction < 1.0f, j);
                                    if (artworkAnchor3 != null) {
                                        artworkAnchor3.setHidden(true);
                                    }
                                    artworkAnchor.setHidden(true);
                                    playerTransition3.flight$delegate.setValue(flight);
                                    i2 = i4;
                                    playerTransition6 = playerTransition3;
                                    playerTransitionMath$Style = playerTransitionMath$Style3;
                                    f6 = f3;
                                    playerTransition6.style = playerTransitionMath$Style;
                                    if (i2 == 0) {
                                        Float f14 = new Float(0.0f);
                                        playerTransition$run$1.L$0 = playerTransition6;
                                        playerTransition$run$1.L$1 = playerTransitionMath$Style;
                                        playerTransition$run$1.F$0 = f6;
                                        playerTransition$run$1.I$0 = i2;
                                        playerTransition$run$1.label = 3;
                                        coroutineSingletons2 = coroutineSingletons;
                                        if (playerTransition6.miniAlpha.snapTo(f14, playerTransition$run$1) == coroutineSingletons2) {
                                            return coroutineSingletons2;
                                        }
                                        playerTransition2 = playerTransition6;
                                        i3 = i2;
                                        i2 = i3;
                                        playerTransition6 = playerTransition2;
                                        float floatValue2 = ((Number) playerTransition6.progress.getValue()).floatValue();
                                        i7 = playerTransitionMath$Style == playerTransitionMath$Style2 ? 220 : i2 != 0 ? 460 : 520;
                                        CubicBezierEasing cubicBezierEasing = (floatValue2 > 1.0E-4f || floatValue2 >= 0.9999f) ? EasingKt.FastOutSlowInEasing : EasingKt.LinearOutSlowInEasing;
                                        f5 = new Float(f6);
                                        max = Math.max(140, MathKt.roundToInt(i7 * Collections.coerceIn(Math.abs(f6 - floatValue2), 0.0f, 1.0f)));
                                        if (max <= i7) {
                                            i7 = max;
                                        }
                                        tween$default = AnimatableKt.tween$default(i7, 0, cubicBezierEasing, 2);
                                        playerTransition$run$1.L$0 = playerTransition6;
                                        r1 = 0;
                                        playerTransition$run$1.L$1 = null;
                                        playerTransition$run$1.I$0 = i2;
                                        playerTransition$run$1.label = 4;
                                        if (Animatable.animateTo$default(playerTransition6.progress, f5, tween$default, null, playerTransition$run$1, 12) == coroutineSingletons2) {
                                            return coroutineSingletons2;
                                        }
                                        int i15 = i2;
                                        playerTransition4 = playerTransition6;
                                        i8 = i15;
                                        if (i8 == 0) {
                                            playerTransition4.endFlight();
                                        } else {
                                            playerTransition4.isPresent$delegate.setValue(Boolean.FALSE);
                                            Flight flight2 = (Flight) playerTransition4.flight$delegate.getValue();
                                            if ((flight2 != null ? flight2.small : r1) == playerTransition4.anchors.mini) {
                                                playerTransition4.miniRises = false;
                                                Float f15 = new Float(1.0f);
                                                TweenSpec tween$default2 = AnimatableKt.tween$default(200, 0, r1, 6);
                                                playerTransition$run$1.L$0 = playerTransition4;
                                                playerTransition$run$1.label = 5;
                                                if (Animatable.animateTo$default(playerTransition4.miniAlpha, f15, tween$default2, null, playerTransition$run$1, 12) == coroutineSingletons2) {
                                                    return coroutineSingletons2;
                                                }
                                                playerTransition5 = playerTransition4;
                                                playerTransition5.endFlight();
                                            } else {
                                                playerTransition4.endFlight();
                                                playerTransition4.miniRises = true;
                                                Float f16 = new Float(1.0f);
                                                TweenSpec tween$default3 = AnimatableKt.tween$default(200, 0, EasingKt.LinearOutSlowInEasing, 2);
                                                playerTransition$run$1.L$0 = r1;
                                                playerTransition$run$1.label = 6;
                                                if (Animatable.animateTo$default(playerTransition4.miniAlpha, f16, tween$default3, null, playerTransition$run$1, 12) == coroutineSingletons2) {
                                                    return coroutineSingletons2;
                                                }
                                            }
                                        }
                                        return unit;
                                    }
                                    coroutineSingletons2 = coroutineSingletons;
                                    float floatValue22 = ((Number) playerTransition6.progress.getValue()).floatValue();
                                    if (playerTransitionMath$Style == playerTransitionMath$Style2) {
                                    }
                                    if (floatValue22 > 1.0E-4f) {
                                    }
                                    f5 = new Float(f6);
                                    max = Math.max(140, MathKt.roundToInt(i7 * Collections.coerceIn(Math.abs(f6 - floatValue22), 0.0f, 1.0f)));
                                    if (max <= i7) {
                                    }
                                    tween$default = AnimatableKt.tween$default(i7, 0, cubicBezierEasing, 2);
                                    playerTransition$run$1.L$0 = playerTransition6;
                                    r1 = 0;
                                    playerTransition$run$1.L$1 = null;
                                    playerTransition$run$1.I$0 = i2;
                                    playerTransition$run$1.label = 4;
                                    if (Animatable.animateTo$default(playerTransition6.progress, f5, tween$default, null, playerTransition$run$1, 12) == coroutineSingletons2) {
                                    }
                                }
                            }
                            f3 = f8;
                            i4 = i10;
                            playerTransitionMath$Style2 = playerTransitionMath$Style4;
                            playerTransitionMath$Style3 = playerTransitionMath$Style6;
                            coroutineSingletons = coroutineSingletons2;
                            unit = unit2;
                            flight = null;
                            playerTransition3.flight$delegate.setValue(flight);
                            i2 = i4;
                            playerTransition6 = playerTransition3;
                            playerTransitionMath$Style = playerTransitionMath$Style3;
                            f6 = f3;
                            playerTransition6.style = playerTransitionMath$Style;
                            if (i2 == 0) {
                            }
                        }
                        playerTransitionMath$Style2 = playerTransitionMath$Style4;
                        coroutineSingletons = coroutineSingletons2;
                        unit = unit2;
                        playerTransition6.style = playerTransitionMath$Style;
                        if (i2 == 0) {
                        }
                        break;
                    case 1:
                        float f17 = playerTransition$run$1.F$0;
                        PlayerTransition playerTransition7 = playerTransition$run$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        f6 = f17;
                        playerTransition6 = playerTransition7;
                        playerTransition6.finishAt(f6);
                        return unit2;
                    case 2:
                        int i16 = playerTransition$run$1.I$0;
                        f6 = playerTransition$run$1.F$0;
                        playerTransitionMath$Style = playerTransition$run$1.L$1;
                        PlayerTransition playerTransition8 = playerTransition$run$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        i2 = i16;
                        playerTransition6 = playerTransition8;
                        PlayerTransitionMath$Style playerTransitionMath$Style62 = playerTransitionMath$Style;
                        int i102 = i2;
                        float f82 = f6;
                        playerTransition3 = playerTransition6;
                        layoutCoordinates = playerTransition3.overlayCoords;
                        if (layoutCoordinates != null) {
                            fArr = new float[4];
                            ArtworkAnchors artworkAnchors2 = playerTransition3.anchors;
                            artworkAnchor = artworkAnchors2.player;
                            if (artworkAnchor.readBounds(layoutCoordinates2, fArr)) {
                            }
                            break;
                        }
                        f3 = f82;
                        i4 = i102;
                        playerTransitionMath$Style2 = playerTransitionMath$Style4;
                        playerTransitionMath$Style3 = playerTransitionMath$Style62;
                        coroutineSingletons = coroutineSingletons2;
                        unit = unit2;
                        flight = null;
                        playerTransition3.flight$delegate.setValue(flight);
                        i2 = i4;
                        playerTransition6 = playerTransition3;
                        playerTransitionMath$Style = playerTransitionMath$Style3;
                        f6 = f3;
                        playerTransition6.style = playerTransitionMath$Style;
                        if (i2 == 0) {
                        }
                        break;
                    case 3:
                        i3 = playerTransition$run$1.I$0;
                        f6 = playerTransition$run$1.F$0;
                        playerTransitionMath$Style = playerTransition$run$1.L$1;
                        playerTransition2 = playerTransition$run$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        playerTransitionMath$Style2 = playerTransitionMath$Style4;
                        unit = unit2;
                        i2 = i3;
                        playerTransition6 = playerTransition2;
                        float floatValue222 = ((Number) playerTransition6.progress.getValue()).floatValue();
                        if (playerTransitionMath$Style == playerTransitionMath$Style2) {
                        }
                        if (floatValue222 > 1.0E-4f) {
                        }
                        f5 = new Float(f6);
                        max = Math.max(140, MathKt.roundToInt(i7 * Collections.coerceIn(Math.abs(f6 - floatValue222), 0.0f, 1.0f)));
                        if (max <= i7) {
                        }
                        tween$default = AnimatableKt.tween$default(i7, 0, cubicBezierEasing, 2);
                        playerTransition$run$1.L$0 = playerTransition6;
                        r1 = 0;
                        playerTransition$run$1.L$1 = null;
                        playerTransition$run$1.I$0 = i2;
                        playerTransition$run$1.label = 4;
                        if (Animatable.animateTo$default(playerTransition6.progress, f5, tween$default, null, playerTransition$run$1, 12) == coroutineSingletons2) {
                        }
                        break;
                    case 4:
                        i8 = playerTransition$run$1.I$0;
                        PlayerTransition playerTransition9 = playerTransition$run$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        playerTransition4 = playerTransition9;
                        unit = unit2;
                        r1 = 0;
                        if (i8 == 0) {
                        }
                        return unit;
                    case OffsetKt.Right /* 5 */:
                        playerTransition5 = playerTransition$run$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        unit = unit2;
                        playerTransition5.endFlight();
                        return unit;
                    case OffsetKt.End /* 6 */:
                        ResultKt.throwOnFailure(obj);
                        unit = unit2;
                        return unit;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        playerTransition$run$1 = new PlayerTransition$run$1(playerTransition6, continuationImpl);
        Object obj2 = playerTransition$run$1.result;
        CoroutineSingletons coroutineSingletons22 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = playerTransition$run$1.label;
        Unit unit22 = Unit.INSTANCE;
        PlayerTransitionMath$Style playerTransitionMath$Style42 = PlayerTransitionMath$Style.fade;
        switch (i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0076 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0071 -> B:10:0x0074). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object awaitPlayerCover(ContinuationImpl continuationImpl) {
        PlayerTransition$awaitPlayerCover$1 playerTransition$awaitPlayerCover$1;
        int i;
        PlayerTransition playerTransition;
        int i2;
        int i3;
        if (continuationImpl instanceof PlayerTransition$awaitPlayerCover$1) {
            playerTransition$awaitPlayerCover$1 = (PlayerTransition$awaitPlayerCover$1) continuationImpl;
            int i4 = playerTransition$awaitPlayerCover$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                playerTransition$awaitPlayerCover$1.label = i4 - Integer.MIN_VALUE;
                Object obj = playerTransition$awaitPlayerCover$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = playerTransition$awaitPlayerCover$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    playerTransition = this;
                    i2 = 0;
                    i3 = 8;
                    Unit unit = Unit.INSTANCE;
                    if (i2 >= i3) {
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = playerTransition$awaitPlayerCover$1.I$1;
                    i3 = playerTransition$awaitPlayerCover$1.I$0;
                    PlayerTransition playerTransition2 = playerTransition$awaitPlayerCover$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    playerTransition = playerTransition2;
                    i2++;
                    Unit unit2 = Unit.INSTANCE;
                    if (i2 >= i3) {
                        return unit2;
                    }
                    LayoutCoordinates layoutCoordinates = playerTransition.contentCoords;
                    if (layoutCoordinates != null) {
                        if (playerTransition.anchors.player.readBounds(layoutCoordinates, playerTransition.scratch)) {
                            return unit2;
                        }
                    }
                    ID3TagWriter$$ExternalSyntheticLambda3 iD3TagWriter$$ExternalSyntheticLambda3 = new ID3TagWriter$$ExternalSyntheticLambda3(20);
                    playerTransition$awaitPlayerCover$1.L$0 = playerTransition;
                    playerTransition$awaitPlayerCover$1.I$0 = i3;
                    playerTransition$awaitPlayerCover$1.I$1 = i2;
                    playerTransition$awaitPlayerCover$1.label = 1;
                    CoroutineContext coroutineContext = playerTransition$awaitPlayerCover$1._context;
                    Intrinsics.checkNotNull(coroutineContext);
                    if (AnchoredGroupPath.getMonotonicFrameClock(coroutineContext).withFrameNanos(iD3TagWriter$$ExternalSyntheticLambda3, playerTransition$awaitPlayerCover$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    i2++;
                    Unit unit22 = Unit.INSTANCE;
                    if (i2 >= i3) {
                    }
                }
            }
        }
        playerTransition$awaitPlayerCover$1 = new PlayerTransition$awaitPlayerCover$1(this, continuationImpl);
        Object obj2 = playerTransition$awaitPlayerCover$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = playerTransition$awaitPlayerCover$1.label;
        if (i != 0) {
        }
    }

    public final void endFlight() {
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.flight$delegate;
        Flight flight = (Flight) parcelableSnapshotMutableState.getValue();
        if (flight == null) {
            return;
        }
        ArtworkAnchor artworkAnchor = flight.small;
        if (artworkAnchor != null) {
            artworkAnchor.setHidden(false);
        }
        this.anchors.player.setHidden(false);
        parcelableSnapshotMutableState.setValue(null);
    }

    public final void fallbackInto(float[] fArr, float[] fArr2) {
        LayoutCoordinates layoutCoordinates = this.overlayCoords;
        float mo420getSizeYbymL2g = layoutCoordinates != null ? (int) (layoutCoordinates.mo420getSizeYbymL2g() >> 32) : 0.0f;
        float mo420getSizeYbymL2g2 = layoutCoordinates != null ? (int) (layoutCoordinates.mo420getSizeYbymL2g() & 4294967295L) : 0.0f;
        float max = Math.max(1.0f, (fArr[2] - fArr[0]) * 0.35f);
        if (mo420getSizeYbymL2g <= 0.0f) {
            mo420getSizeYbymL2g = fArr[0] + fArr[2];
        }
        float f = mo420getSizeYbymL2g / 2;
        if (mo420getSizeYbymL2g2 <= 0.0f) {
            mo420getSizeYbymL2g2 = fArr[3] + max;
        }
        float f2 = max / 2;
        fArr2[0] = f - f2;
        fArr2[1] = mo420getSizeYbymL2g2 - max;
        fArr2[2] = f + f2;
        fArr2[3] = mo420getSizeYbymL2g2;
    }

    public final void finishAt(float f) {
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.isPresent$delegate;
        if (f == 1.0f) {
            parcelableSnapshotMutableState.setValue(Boolean.TRUE);
        } else {
            parcelableSnapshotMutableState.setValue(Boolean.FALSE);
        }
        ContextScope contextScope = this.scope;
        if (contextScope != null) {
            JobKt.launch$default(contextScope, null, null, new PlayerTransition$finishAt$1(this, f, null), 3);
        }
    }

    public final boolean isShown() {
        return ((Boolean) this.isShown$delegate.getValue()).booleanValue();
    }

    public final void start(float f) {
        ContextScope contextScope = this.scope;
        StandaloneCoroutine standaloneCoroutine = this.job;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        if (contextScope != null) {
            this.job = JobKt.launch$default(contextScope, null, null, new PlayerTransition$start$1(this, f, null), 3);
        } else {
            endFlight();
            finishAt(f);
        }
    }
}
