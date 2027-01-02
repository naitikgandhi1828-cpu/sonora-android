package com.google.android.gms.signin;

import android.content.Context;
import android.os.Bundle;
import android.os.Environment;
import android.os.Looper;
import androidx.collection.internal.Lock;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableDoubleState;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.media3.extractor.ts.TsUtil;
import androidx.tracing.Trace;
import coil.ImageLoader$Builder;
import coil.ImageLoaders;
import coil.network.HttpException;
import coil.size.Dimension;
import coil.size.Scale;
import coil.util.Bitmaps;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.zbe;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.api.Api$Client;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.internal.zabq;
import com.google.android.gms.common.internal.TelemetryLoggingOptions;
import com.google.android.gms.common.internal.service.zap;
import com.google.android.gms.internal.auth.zzfb;
import com.google.android.gms.internal.auth.zzi;
import com.google.android.gms.internal.p000authapi.zbd;
import com.google.android.gms.internal.p000authapi.zbf;
import com.google.android.gms.signin.internal.SignInClientImpl;
import com.google.android.gms.signin.zaa;
import com.sonora.player.App;
import com.sonora.player.App$$ExternalSyntheticLambda3;
import com.sonora.player.library.FolderRoot;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.PathTextKt;
import com.sonora.player.library.SongDeleteInfo;
import com.sonora.player.library.Track;
import com.sonora.player.settings.ArtworkShape;
import com.sonora.player.settings.VisualizerStyle;
import com.sonora.player.ui.browse.SongDeleteRequest;
import com.sonora.player.ui.common.AlertButton;
import com.sonora.player.ui.common.ArtworkAnchor;
import com.sonora.player.ui.common.ButtonRole;
import com.sonora.player.ui.common.ControlsKt$$ExternalSyntheticLambda2;
import com.sonora.player.ui.common.DialogsKt;
import com.sonora.player.ui.common.DialogsKt$$ExternalSyntheticLambda11;
import com.sonora.player.ui.common.ListsKt$$ExternalSyntheticLambda14;
import com.sonora.player.ui.common.ListsKt$$ExternalSyntheticLambda5;
import com.sonora.player.ui.common.SonoraThemeKt;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.common.ThemeManager;
import com.sonora.player.ui.dsp.DSPHomeViewKt$GainCard$1;
import com.sonora.player.ui.dsp.DspPartsKt$$ExternalSyntheticLambda7;
import com.sonora.player.ui.player.ArtworkPagerKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.player.ArtworkPagerKt$ArtworkPager$3$1;
import com.sonora.player.ui.player.PagerGestureState;
import com.sonora.player.ui.player.QueueViewKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.player.TrackInfoViewKt$$ExternalSyntheticLambda2;
import com.sonora.player.ui.settings.AppIconPickerViewKt$$ExternalSyntheticLambda4;
import com.sonora.player.ui.visual.SeekBarRange;
import com.sonora.player.ui.visual.WaveformBars;
import com.sonora.player.ui.visual.WaveformSeekBarKt$WaveformSeekBar$5$1;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.json.internal.StreamingJsonDecoder;
import kotlinx.serialization.json.internal.StreamingJsonEncoder;
import okhttp3.Request;
import okhttp3.TlsVersion;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import okio.Okio;
import sh.calvin.reorderable.ReorderableCollectionItemScopeImpl;
import sh.calvin.reorderable.ReorderableLazyCollectionKt$ReorderableCollectionItem$3$1;
import sh.calvin.reorderable.ReorderableLazyListState;

/* loaded from: classes.dex */
public final class zaa {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ zaa(int i) {
        this.$r8$classId = i;
    }

    /* renamed from: ArtworkPager-lPRrM5A, reason: not valid java name */
    public static final void m669ArtworkPagerlPRrM5A(final String str, final String str2, final String str3, final int i, final float f, final boolean z, final boolean z2, final Function0 onPrevious, final Function0 onNext, final Modifier modifier, final Function0 function0, final ArtworkShape artworkShape, final boolean z3, final long j, final Color color, final ArtworkAnchor artworkAnchor, ComposerImpl composerImpl, final int i2, final int i3) {
        int i4;
        int i5;
        MutableState mutableState;
        float min;
        float f2;
        float f3;
        ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState;
        NeverEqualPolicy neverEqualPolicy;
        ComposerImpl composerImpl2;
        ComposerImpl composerImpl3 = composerImpl;
        Intrinsics.checkNotNullParameter(onPrevious, "onPrevious");
        Intrinsics.checkNotNullParameter(onNext, "onNext");
        composerImpl3.startRestartGroup(884945632);
        if ((i2 & 6) == 0) {
            i4 = (composerImpl3.changed(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerImpl3.changed(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerImpl3.changed(str3) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= composerImpl3.changed(i) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= composerImpl3.changed(f) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= composerImpl3.changed(z) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= composerImpl3.changed(z2) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= composerImpl3.changedInstance(onPrevious) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= composerImpl3.changedInstance(onNext) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= composerImpl3.changed(modifier) ? 536870912 : 268435456;
        }
        int i6 = i4;
        if ((i3 & 6) == 0) {
            i5 = i3 | (composerImpl3.changedInstance(function0) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= composerImpl3.changed(artworkShape) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= composerImpl3.changed(z3) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= composerImpl3.changed(j) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= composerImpl3.changed(color) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            i5 |= composerImpl3.changedInstance(artworkAnchor) ? 131072 : 65536;
        }
        int i7 = i5;
        if ((i6 & 306783379) == 306783378 && (i7 & 74899) == 74898 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            NeverEqualPolicy neverEqualPolicy2 = Composer$Companion.Empty;
            final float density = ((Density) composerImpl3.consume(CompositionLocalsKt.LocalDensity)).getDensity();
            float max = Math.max(18.0f, f * 0.08f) + f;
            composerImpl3.startReplaceGroup(1689791998);
            Object rememberedValue = composerImpl.rememberedValue();
            if (rememberedValue == neverEqualPolicy2) {
                rememberedValue = AnchoredGroupPath.mutableFloatStateOf(0.0f);
                composerImpl3.updateRememberedValue(rememberedValue);
            }
            final ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState2 = (ParcelableSnapshotMutableFloatState) rememberedValue;
            Object m = ErrorCode$EnumUnboxingLocalUtility.m(1689796350, composerImpl3, false);
            if (m == neverEqualPolicy2) {
                m = AnchoredGroupPath.mutableFloatStateOf(0.0f);
                composerImpl3.updateRememberedValue(m);
            }
            ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState3 = (ParcelableSnapshotMutableFloatState) m;
            Object m2 = ErrorCode$EnumUnboxingLocalUtility.m(1689798106, composerImpl3, false);
            if (m2 == neverEqualPolicy2) {
                m2 = new PagerGestureState();
                composerImpl3.updateRememberedValue(m2);
            }
            PagerGestureState pagerGestureState = (PagerGestureState) m2;
            composerImpl3.end(false);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (rememberedValue2 == neverEqualPolicy2) {
                rememberedValue2 = Transition$$ExternalSyntheticOutline0.m(AnchoredGroupPath.createCompositionCoroutineScope(composerImpl), composerImpl3);
            }
            ContextScope contextScope = ((CompositionScopedCoroutineScopeCanceller) rememberedValue2).coroutineScope;
            MutableState rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(Boolean.valueOf(z2), composerImpl3);
            MutableState rememberUpdatedState2 = AnchoredGroupPath.rememberUpdatedState(Boolean.valueOf(z), composerImpl3);
            MutableState rememberUpdatedState3 = AnchoredGroupPath.rememberUpdatedState(onNext, composerImpl3);
            MutableState rememberUpdatedState4 = AnchoredGroupPath.rememberUpdatedState(onPrevious, composerImpl3);
            MutableState rememberUpdatedState5 = AnchoredGroupPath.rememberUpdatedState(function0, composerImpl3);
            MutableState rememberUpdatedState6 = AnchoredGroupPath.rememberUpdatedState(Float.valueOf(f), composerImpl3);
            MutableState rememberUpdatedState7 = AnchoredGroupPath.rememberUpdatedState(Float.valueOf(max), composerImpl3);
            float floatValue = parcelableSnapshotMutableFloatState2.getFloatValue();
            float f4 = 1.0f;
            if (max <= 0.0f) {
                mutableState = rememberUpdatedState7;
                min = 0.0f;
            } else {
                mutableState = rememberUpdatedState7;
                min = Math.min(1.0f, Math.abs(floatValue) / (0.5f * max));
            }
            float floatValue2 = parcelableSnapshotMutableFloatState2.getFloatValue();
            if (max <= 0.0f) {
                f2 = min;
            } else {
                f2 = min;
                f4 = 1.0f - (Math.min(1.0f, Math.abs(floatValue2) / max) * 0.3f);
            }
            Modifier m103size3ABfNKs = SizeKt.m103size3ABfNKs(modifier, f);
            composerImpl3.startReplaceGroup(1689827060);
            boolean changed = composerImpl3.changed(density);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changed || rememberedValue3 == neverEqualPolicy2) {
                rememberedValue3 = new ArtworkPagerKt$$ExternalSyntheticLambda0(density, parcelableSnapshotMutableFloatState3);
                composerImpl3.updateRememberedValue(rememberedValue3);
            }
            composerImpl3.end(false);
            Modifier graphicsLayer = ColorKt.graphicsLayer(m103size3ABfNKs, (Function1) rememberedValue3);
            Unit unit = Unit.INSTANCE;
            composerImpl3.startReplaceGroup(1689839069);
            float f5 = f4;
            MutableState mutableState2 = mutableState;
            float f6 = max;
            boolean changedInstance = composerImpl3.changedInstance(pagerGestureState) | composerImpl3.changed(density) | composerImpl3.changed(rememberUpdatedState) | composerImpl3.changed(rememberUpdatedState2) | composerImpl3.changed(rememberUpdatedState5) | composerImpl3.changedInstance(contextScope) | composerImpl3.changed(rememberUpdatedState6) | composerImpl3.changed(mutableState2) | composerImpl3.changed(rememberUpdatedState3) | composerImpl3.changed(rememberUpdatedState4);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue4 == neverEqualPolicy2) {
                rememberedValue4 = new ArtworkPagerKt$ArtworkPager$3$1(pagerGestureState, density, contextScope, parcelableSnapshotMutableFloatState3, rememberUpdatedState, rememberUpdatedState2, parcelableSnapshotMutableFloatState2, rememberUpdatedState5, rememberUpdatedState6, mutableState2, rememberUpdatedState3, rememberUpdatedState4, null);
                composerImpl3.updateRememberedValue(rememberedValue4);
            }
            composerImpl3.end(false);
            Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(graphicsLayer, unit, (Function2) rememberedValue4);
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int i8 = composerImpl3.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl3, pointerInput);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl3.inserting) {
                composerImpl3.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl3, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl3.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i8))) {
                Scale$$ExternalSyntheticOutline0.m(i8, composerImpl3, i8, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier, ComposeUiNode.Companion.SetModifier);
            composerImpl3.startReplaceGroup(-1546716352);
            int i9 = -1;
            final int i10 = -1;
            while (i10 < 2) {
                composerImpl3.startReplaceGroup(-703545512);
                if (i10 == 0 || f2 > 0.0f) {
                    composerImpl3.startMovableGroup(-1546710441, Integer.valueOf(i + i10));
                    String str4 = i10 != i9 ? i10 != 0 ? str3 : str2 : str;
                    composerImpl3.startReplaceGroup(-1546700503);
                    final float f7 = f6;
                    boolean changed2 = composerImpl3.changed(i10) | composerImpl3.changed(f7) | composerImpl3.changed(density);
                    Object rememberedValue5 = composerImpl.rememberedValue();
                    if (changed2 || rememberedValue5 == neverEqualPolicy2) {
                        rememberedValue5 = new Function1() { // from class: com.sonora.player.ui.player.ArtworkPagerKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Density offset = (Density) obj;
                                Intrinsics.checkNotNullParameter(offset, "$this$offset");
                                return new IntOffset(TsUtil.IntOffset(MathKt.roundToInt((parcelableSnapshotMutableFloatState2.getFloatValue() + (i10 * f7)) * density), 0));
                            }
                        };
                        composerImpl3.updateRememberedValue(rememberedValue5);
                    }
                    composerImpl3.end(false);
                    int i11 = i7 << 9;
                    f3 = density;
                    String str5 = str4;
                    parcelableSnapshotMutableFloatState = parcelableSnapshotMutableFloatState2;
                    f6 = f7;
                    neverEqualPolicy = neverEqualPolicy2;
                    composerImpl2 = composerImpl3;
                    ImageLoaders.m651CoverArtView2XFa4VY(str5, f, OffsetKt.offset((Function1) rememberedValue5), artworkShape, i10 == 0, z3, j, color, i10 == 0 ? f5 : f2, i10 == 0 ? artworkAnchor : null, composerImpl, ((i6 >> 9) & 112) | ((i7 << 6) & 7168) | (i11 & 458752) | (i11 & 3670016) | (i11 & 29360128));
                    composerImpl2.end(false);
                    composerImpl2.end(false);
                } else {
                    composerImpl3.end(false);
                    f3 = density;
                    parcelableSnapshotMutableFloatState = parcelableSnapshotMutableFloatState2;
                    neverEqualPolicy = neverEqualPolicy2;
                    composerImpl2 = composerImpl3;
                }
                i10++;
                composerImpl3 = composerImpl2;
                parcelableSnapshotMutableFloatState2 = parcelableSnapshotMutableFloatState;
                density = f3;
                neverEqualPolicy2 = neverEqualPolicy;
                i9 = -1;
            }
            ComposerImpl composerImpl4 = composerImpl3;
            composerImpl4.end(false);
            composerImpl4.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.player.ArtworkPagerKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i2 | 1);
                    int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(i3);
                    Color color2 = color;
                    ArtworkAnchor artworkAnchor2 = artworkAnchor;
                    zaa.m669ArtworkPagerlPRrM5A(str, str2, str3, i, f, z, z2, onPrevious, onNext, modifier, function0, artworkShape, z3, j, color2, artworkAnchor2, (ComposerImpl) obj, updateChangedFlags, updateChangedFlags2);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0303  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void DeleteSongDialog(SongDeleteRequest songDeleteRequest, Function0 onDismiss, Function0 function0, ComposerImpl composerImpl, int i, int i2) {
        int i3;
        Object obj;
        Object obj2;
        Object obj3;
        Object rememberedValue;
        Object obj4;
        boolean z;
        String str;
        Object obj5;
        Object obj6;
        String lastPathComponent;
        int i4;
        int i5;
        List listOf;
        List list;
        String joinToString$default;
        RecomposeScopeImpl endRestartGroup;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        composerImpl.startRestartGroup(-1006779591);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(songDeleteRequest) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changedInstance(onDismiss) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            obj = function0;
            i3 |= composerImpl.changedInstance(obj) ? 256 : 128;
            if ((i3 & 147) == 146 || !composerImpl.getSkipping()) {
                obj2 = Composer$Companion.Empty;
                if (i6 == 0) {
                    composerImpl.startReplaceGroup(2094607116);
                    Object rememberedValue2 = composerImpl.rememberedValue();
                    if (rememberedValue2 == obj2) {
                        rememberedValue2 = new App$$ExternalSyntheticLambda3(24);
                        composerImpl.updateRememberedValue(rememberedValue2);
                    }
                    composerImpl.end(false);
                    obj3 = (Function0) rememberedValue2;
                } else {
                    obj3 = obj;
                }
                final MediaLibrary library = App.getLibrary();
                composerImpl.startReplaceGroup(2094609044);
                rememberedValue = composerImpl.rememberedValue();
                if (rememberedValue == obj2) {
                    rememberedValue = AnchoredGroupPath.mutableStateOf(null, NeverEqualPolicy.INSTANCE$3);
                    composerImpl.updateRememberedValue(rememberedValue);
                }
                final MutableState mutableState = (MutableState) rememberedValue;
                composerImpl.end(false);
                final MutableState rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(obj3, composerImpl);
                composerImpl.startReplaceGroup(2094630674);
                if (songDeleteRequest == null) {
                    composerImpl.startReplaceGroup(2094633851);
                    boolean z2 = (i3 & 14) == 4;
                    Object rememberedValue3 = composerImpl.rememberedValue();
                    final String id = songDeleteRequest.trackId;
                    if (z2 || rememberedValue3 == obj2) {
                        Intrinsics.checkNotNullParameter(id, "id");
                        ArrayList mergedCopies = library.mergedCopies(id);
                        Track track = (Track) CollectionsKt.firstOrNull(mergedCopies);
                        if (track == null) {
                            rememberedValue3 = null;
                        } else {
                            ArrayList arrayList = new ArrayList();
                            Iterator it = mergedCopies.iterator();
                            while (it.hasNext()) {
                                Object next = it.next();
                                if (!((Track) next).isCueTrack()) {
                                    arrayList.add(next);
                                }
                            }
                            String str2 = track.rootId;
                            FolderRoot root = library.root(str2);
                            if (root == null || (lastPathComponent = root.displayName) == null) {
                                lastPathComponent = PathTextKt.lastPathComponent(PathTextKt.deletingLastPathComponent(track.path));
                                if (str2 != null || lastPathComponent.length() <= 0 || lastPathComponent.equals("/")) {
                                    lastPathComponent = null;
                                }
                                if (lastPathComponent == null) {
                                    lastPathComponent = "Files";
                                }
                            }
                            String str3 = lastPathComponent;
                            String displayTitle = track.getDisplayTitle();
                            String fileName = track.getFileName();
                            int size = arrayList.size();
                            if (arrayList.isEmpty()) {
                                i4 = 0;
                            } else {
                                Iterator it2 = arrayList.iterator();
                                int i7 = 0;
                                while (it2.hasNext()) {
                                    if (library.isDriveTrack((Track) it2.next()) && (i7 = i7 + 1) < 0) {
                                        CollectionsKt__CollectionsKt.throwCountOverflow();
                                        throw null;
                                    }
                                }
                                i4 = i7;
                            }
                            rememberedValue3 = new SongDeleteInfo(size, i4, displayTitle, fileName, str3, arrayList.isEmpty());
                        }
                        composerImpl.updateRememberedValue(rememberedValue3);
                    }
                    SongDeleteInfo songDeleteInfo = (SongDeleteInfo) rememberedValue3;
                    composerImpl.end(false);
                    boolean deleteAllowed = App.getDrive().signIn.getDeleteAllowed();
                    ButtonRole buttonRole = ButtonRole.cancel;
                    if (songDeleteInfo == null || songDeleteInfo.isCueOnly) {
                        i5 = i3;
                        obj4 = obj3;
                        composerImpl.startReplaceGroup(2094639670);
                        composerImpl.end(false);
                        listOf = Dimension.listOf(new AlertButton("OK", buttonRole, null, 12));
                    } else {
                        int i8 = songDeleteInfo.driveCount;
                        ButtonRole buttonRole2 = ButtonRole.destructive;
                        if (i8 > 0) {
                            composerImpl.startReplaceGroup(509410728);
                            ListBuilder listBuilder = new ListBuilder(10);
                            composerImpl.startReplaceGroup(2094643256);
                            if (deleteAllowed) {
                                composerImpl.startReplaceGroup(500631918);
                                boolean changedInstance = composerImpl.changedInstance(library) | composerImpl.changed(rememberUpdatedState) | composerImpl.changed(id);
                                obj4 = obj3;
                                Object rememberedValue4 = composerImpl.rememberedValue();
                                if (changedInstance || rememberedValue4 == obj2) {
                                    final int i9 = 0;
                                    rememberedValue4 = new Function0() { // from class: com.sonora.player.ui.browse.DeleteSongDialogKt$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            switch (i9) {
                                                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                    JobKt.launch$default(App.scope, null, null, new DeleteSongDialogKt$DeleteSongDialog$delete$1(library, id, true, mutableState, rememberUpdatedState, null), 3);
                                                    break;
                                                case 1:
                                                    JobKt.launch$default(App.scope, null, null, new DeleteSongDialogKt$DeleteSongDialog$delete$1(library, id, false, mutableState, rememberUpdatedState, null), 3);
                                                    break;
                                                default:
                                                    JobKt.launch$default(App.scope, null, null, new DeleteSongDialogKt$DeleteSongDialog$delete$1(library, id, false, mutableState, rememberUpdatedState, null), 3);
                                                    break;
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    };
                                    composerImpl.updateRememberedValue(rememberedValue4);
                                }
                                composerImpl.end(false);
                                i5 = i3;
                                listBuilder.add(new AlertButton("Delete from Phone and Google Drive", buttonRole2, (Function0) rememberedValue4, 4));
                            } else {
                                i5 = i3;
                                obj4 = obj3;
                            }
                            composerImpl.end(false);
                            composerImpl.startReplaceGroup(500636367);
                            boolean changedInstance2 = composerImpl.changedInstance(library) | composerImpl.changed(rememberUpdatedState) | composerImpl.changed(id);
                            Object rememberedValue5 = composerImpl.rememberedValue();
                            if (changedInstance2 || rememberedValue5 == obj2) {
                                final int i10 = 1;
                                rememberedValue5 = new Function0() { // from class: com.sonora.player.ui.browse.DeleteSongDialogKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        switch (i10) {
                                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                JobKt.launch$default(App.scope, null, null, new DeleteSongDialogKt$DeleteSongDialog$delete$1(library, id, true, mutableState, rememberUpdatedState, null), 3);
                                                break;
                                            case 1:
                                                JobKt.launch$default(App.scope, null, null, new DeleteSongDialogKt$DeleteSongDialog$delete$1(library, id, false, mutableState, rememberUpdatedState, null), 3);
                                                break;
                                            default:
                                                JobKt.launch$default(App.scope, null, null, new DeleteSongDialogKt$DeleteSongDialog$delete$1(library, id, false, mutableState, rememberUpdatedState, null), 3);
                                                break;
                                        }
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerImpl.updateRememberedValue(rememberedValue5);
                            }
                            composerImpl.end(false);
                            listBuilder.add(new AlertButton("Delete from Phone Only", buttonRole2, (Function0) rememberedValue5, 4));
                            listBuilder.add(new AlertButton("Cancel", buttonRole, null, 12));
                            listBuilder.checkIsMutable$1();
                            listBuilder.isReadOnly = true;
                            if (listBuilder.length <= 0) {
                                listBuilder = ListBuilder.Empty;
                            }
                            composerImpl.end(false);
                            list = listBuilder;
                            String m = songDeleteInfo != null ? "Delete Song" : Scale$$ExternalSyntheticOutline0.m(new StringBuilder("Delete “"), songDeleteInfo.title, "”?");
                            if (songDeleteInfo != null) {
                                joinToString$default = "This song is no longer in your library.";
                            } else if (songDeleteInfo.isCueOnly) {
                                joinToString$default = "This song is one part of a longer file that it shares with the rest of the album, so it can't be deleted on its own.";
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                int i11 = songDeleteInfo.fileCount;
                                int i12 = songDeleteInfo.driveCount;
                                if (i12 > 0) {
                                    if (deleteAllowed) {
                                        arrayList2.add("The download is deleted from this phone. In Google Drive the song goes to the Bin, where Google keeps it for 30 days.");
                                        arrayList2.add("“Phone Only” leaves it in Google Drive, and sync will not download it again.");
                                    } else {
                                        arrayList2.add("The download is deleted from this phone. The song stays in Google Drive, and sync will not download it again.");
                                        arrayList2.add("To delete it from Google Drive too, first switch on “Allow deleting from Drive” in Settings › Google Drive.");
                                    }
                                    int i13 = i11 - i12;
                                    if (i13 > 0) {
                                        arrayList2.add((i13 == 1 ? "A merged copy" : ErrorCode$EnumUnboxingLocalUtility.m(" merged copies", i13)) + " in your other folders " + (i13 == 1 ? "is" : "are") + " deleted for good as well.");
                                    }
                                } else {
                                    arrayList2.add("“" + songDeleteInfo.fileName + "” is deleted from “" + songDeleteInfo.folderName + "” for good. This can't be undone.");
                                    if (i11 > 1) {
                                        int i14 = i11 - 1;
                                        arrayList2.add("Its " + (i14 == 1 ? "merged duplicate copy is" : ErrorCode$EnumUnboxingLocalUtility.m(" merged duplicate copies are", i14)) + " deleted too.");
                                    }
                                }
                                joinToString$default = CollectionsKt.joinToString$default(arrayList2, "\n\n", null, null, null, 62);
                            }
                            DialogsKt.ThemedConfirmationDialog(m, joinToString$default, list, onDismiss, composerImpl, (i5 << 6) & 7168);
                            z = false;
                        } else {
                            i5 = i3;
                            obj4 = obj3;
                            composerImpl.startReplaceGroup(2094655934);
                            int i15 = songDeleteInfo.fileCount;
                            String m2 = i15 > 1 ? Scale$$ExternalSyntheticOutline0.m(i15, "Delete ", " Files") : "Delete File";
                            composerImpl.startReplaceGroup(2094660976);
                            boolean changedInstance3 = composerImpl.changedInstance(library) | composerImpl.changed(rememberUpdatedState) | composerImpl.changed(id);
                            Object rememberedValue6 = composerImpl.rememberedValue();
                            if (changedInstance3 || rememberedValue6 == obj2) {
                                final int i16 = 2;
                                rememberedValue6 = new Function0() { // from class: com.sonora.player.ui.browse.DeleteSongDialogKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        switch (i16) {
                                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                JobKt.launch$default(App.scope, null, null, new DeleteSongDialogKt$DeleteSongDialog$delete$1(library, id, true, mutableState, rememberUpdatedState, null), 3);
                                                break;
                                            case 1:
                                                JobKt.launch$default(App.scope, null, null, new DeleteSongDialogKt$DeleteSongDialog$delete$1(library, id, false, mutableState, rememberUpdatedState, null), 3);
                                                break;
                                            default:
                                                JobKt.launch$default(App.scope, null, null, new DeleteSongDialogKt$DeleteSongDialog$delete$1(library, id, false, mutableState, rememberUpdatedState, null), 3);
                                                break;
                                        }
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerImpl.updateRememberedValue(rememberedValue6);
                            }
                            composerImpl.end(false);
                            listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new AlertButton[]{new AlertButton(m2, buttonRole2, (Function0) rememberedValue6, 4), new AlertButton("Cancel", buttonRole, null, 12)});
                            composerImpl.end(false);
                        }
                    }
                    list = listOf;
                    String m3 = songDeleteInfo != null ? "Delete Song" : Scale$$ExternalSyntheticOutline0.m(new StringBuilder("Delete “"), songDeleteInfo.title, "”?");
                    if (songDeleteInfo != null) {
                    }
                    DialogsKt.ThemedConfirmationDialog(m3, joinToString$default, list, onDismiss, composerImpl, (i5 << 6) & 7168);
                    z = false;
                } else {
                    obj4 = obj3;
                    z = false;
                }
                composerImpl.end(z);
                str = (String) mutableState.getValue();
                if (str != null) {
                    obj5 = obj4;
                } else {
                    composerImpl.startReplaceGroup(500661183);
                    Object rememberedValue7 = composerImpl.rememberedValue();
                    if (rememberedValue7 == obj2) {
                        rememberedValue7 = new ListsKt$$ExternalSyntheticLambda14(mutableState, 8);
                        composerImpl.updateRememberedValue(rememberedValue7);
                    }
                    composerImpl.end(false);
                    obj5 = obj4;
                    DialogsKt.ThemedAlert("Delete Song", str, null, (Function0) rememberedValue7, composerImpl, 3078, 4);
                }
                obj6 = obj5;
            } else {
                composerImpl.skipToGroupEnd();
                obj6 = obj;
            }
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.block = new DspPartsKt$$ExternalSyntheticLambda7(songDeleteRequest, onDismiss, obj6, i, i2, 1);
                return;
            }
            return;
        }
        obj = function0;
        if ((i3 & 147) == 146) {
        }
        obj2 = Composer$Companion.Empty;
        if (i6 == 0) {
        }
        final MediaLibrary library2 = App.getLibrary();
        composerImpl.startReplaceGroup(2094609044);
        rememberedValue = composerImpl.rememberedValue();
        if (rememberedValue == obj2) {
        }
        final MutableState mutableState2 = (MutableState) rememberedValue;
        composerImpl.end(false);
        final MutableState rememberUpdatedState2 = AnchoredGroupPath.rememberUpdatedState(obj3, composerImpl);
        composerImpl.startReplaceGroup(2094630674);
        if (songDeleteRequest == null) {
        }
        composerImpl.end(z);
        str = (String) mutableState2.getValue();
        if (str != null) {
        }
        obj6 = obj5;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void ReorderableCollectionItem(ReorderableLazyListState state, Long l, Modifier modifier, boolean z, boolean z2, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        composerImpl.startRestartGroup(-2028092838);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(l) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changed(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImpl.changed(z2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImpl.changedInstance(composableLambdaImpl) ? 131072 : 65536;
        }
        if ((74899 & i2) == 74898 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            composerImpl.startReplaceGroup(-1931627059);
            Object rememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
            if (rememberedValue == neverEqualPolicy) {
                rememberedValue = AnchoredGroupPath.mutableStateOf(new Offset(0L), NeverEqualPolicy.INSTANCE$3);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            MutableState mutableState = (MutableState) rememberedValue;
            Object m = ErrorCode$EnumUnboxingLocalUtility.m(-1931624193, composerImpl, false);
            if (m == neverEqualPolicy) {
                m = new DialogsKt$$ExternalSyntheticLambda11(mutableState, 16);
                composerImpl.updateRememberedValue(m);
            }
            composerImpl.end(false);
            Modifier onGloballyPositioned = LayoutIdKt.onGloballyPositioned(modifier, (Function1) m);
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int i3 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, onGloballyPositioned);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i3))) {
                Scale$$ExternalSyntheticOutline0.m(i3, composerImpl, i3, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            composerImpl.startReplaceGroup(871989134);
            int i4 = i2 & 14;
            boolean changed = (i4 == 4) | composerImpl.changed(l);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changed || rememberedValue2 == neverEqualPolicy) {
                rememberedValue2 = new ReorderableCollectionItemScopeImpl(state, l, new TrackInfoViewKt$$ExternalSyntheticLambda2(mutableState, 14));
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            composableLambdaImpl.invoke((ReorderableCollectionItemScopeImpl) rememberedValue2, Boolean.valueOf(z2), composerImpl, Integer.valueOf((i2 >> 9) & 1008));
            composerImpl.end(true);
            HashSet hashSet = state.reorderableKeys;
            Boolean valueOf = Boolean.valueOf(z);
            composerImpl.startReplaceGroup(-1931610665);
            boolean changedInstance = ((i2 & 7168) == 2048) | (i4 == 4) | composerImpl.changedInstance(l);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue3 == neverEqualPolicy) {
                rememberedValue3 = new ReorderableLazyCollectionKt$ReorderableCollectionItem$3$1(z, state, l, null);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            composerImpl.end(false);
            AnchoredGroupPath.LaunchedEffect(hashSet, valueOf, (Function2) rememberedValue3, composerImpl);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new AppIconPickerViewKt$$ExternalSyntheticLambda4(state, l, modifier, z, z2, composableLambdaImpl, i);
        }
    }

    /* renamed from: SlimProgressBar-942rkJo, reason: not valid java name */
    public static final void m670SlimProgressBar942rkJo(final double d, Modifier modifier, float f, final boolean z, ComposerImpl composerImpl, final int i) {
        int i2;
        long Color;
        Modifier modifier2;
        final Modifier modifier3;
        final float f2;
        composerImpl.startRestartGroup(-1998577141);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(d) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 432;
        if ((i & 3072) == 0) {
            i3 |= composerImpl.changed(z) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            modifier3 = modifier;
            f2 = f;
        } else {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            float f3 = 2;
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            composerImpl.startReplaceGroup(1458684010);
            long m698getPlayerAccent0d7_KjU = z ? ((ThemeManager) composerImpl.consume(SonoraThemeKt.LocalThemeManager)).m698getPlayerAccent0d7_KjU() : theme.accent;
            composerImpl.end(false);
            Color = ColorKt.Color(Color.m319getRedimpl(r7), Color.m318getGreenimpl(r7), Color.m316getBlueimpl(r7), 0.2f, Color.m317getColorSpaceimpl(theme.textSecondary));
            Modifier m97height3ABfNKs = SizeKt.m97height3ABfNKs(SizeKt.FillWholeMaxWidth, f3);
            composerImpl.startReplaceGroup(1458690035);
            boolean changed = ((i3 & 14) == 4) | composerImpl.changed(Color) | composerImpl.changed(m698getPlayerAccent0d7_KjU);
            Object rememberedValue = composerImpl.rememberedValue();
            if (changed || rememberedValue == Composer$Companion.Empty) {
                modifier2 = m97height3ABfNKs;
                rememberedValue = new ControlsKt$$ExternalSyntheticLambda2(d, Color, m698getPlayerAccent0d7_KjU, 1);
                composerImpl.updateRememberedValue(rememberedValue);
            } else {
                modifier2 = m97height3ABfNKs;
            }
            composerImpl.end(false);
            ImageKt.Canvas(modifier2, (Function1) rememberedValue, composerImpl, 0);
            modifier3 = companion;
            f2 = f3;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.visual.WaveformSeekBarKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    float f4 = f2;
                    boolean z2 = z;
                    zaa.m670SlimProgressBar942rkJo(d, modifier3, f4, z2, (ComposerImpl) obj, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* renamed from: SpectrumView-ww6aTOc, reason: not valid java name */
    public static final void m671SpectrumViewww6aTOc(final Function0 levels, Modifier modifier, final VisualizerStyle visualizerStyle, final long j, ComposerImpl composerImpl, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(levels, "levels");
        composerImpl.startRestartGroup(-1672672915);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(levels) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(visualizerStyle) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changed(j) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            composerImpl.startDefaults();
            if ((i & 1) != 0 && !composerImpl.getDefaultsInvalid()) {
                composerImpl.skipToGroupEnd();
            }
            composerImpl.endDefaults();
            composerImpl.startReplaceGroup(2147439813);
            boolean z = true;
            boolean z2 = ((i2 & 14) == 4) | ((i2 & 896) == 256);
            if ((((i2 & 7168) ^ 3072) <= 2048 || !composerImpl.changed(j)) && (i2 & 3072) != 2048) {
                z = false;
            }
            boolean z3 = z2 | z;
            Object rememberedValue = composerImpl.rememberedValue();
            if (z3 || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new Function1() { // from class: com.sonora.player.ui.visual.WaveformSeekBarKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        long Color;
                        long Color2;
                        DrawScope Canvas = (DrawScope) obj;
                        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
                        float[] fArr = (float[]) Function0.this.invoke();
                        if (Size.m294getWidthimpl(Canvas.mo391getSizeNHjbRc()) > 0.0f && Size.m292getHeightimpl(Canvas.mo391getSizeNHjbRc()) > 0.0f) {
                            int max = Math.max(1, fArr.length);
                            int length = fArr.length;
                            float[] fArr2 = new float[length];
                            for (int i3 = 0; i3 < length; i3++) {
                                float f = fArr[i3];
                                fArr2[i3] = (float) Math.pow((Float.isInfinite(f) || Float.isNaN(f)) ? 0.0f : Math.min(1.0f, Math.max(0.0f, f)), 0.6f);
                            }
                            float f2 = 2;
                            float mo59toPx0680j_4 = Canvas.mo59toPx0680j_4(f2);
                            int ordinal = visualizerStyle.ordinal();
                            long j2 = j;
                            if (ordinal == 0) {
                                float m294getWidthimpl = Size.m294getWidthimpl(Canvas.mo391getSizeNHjbRc()) / max;
                                float f3 = m294getWidthimpl * 0.7f;
                                int i4 = 0;
                                while (i4 < length) {
                                    float max2 = Math.max(mo59toPx0680j_4, Size.m292getHeightimpl(Canvas.mo391getSizeNHjbRc()) * fArr2[i4]);
                                    long Offset = TsUtil.Offset(((m294getWidthimpl - f3) / f2) + (i4 * m294getWidthimpl), Size.m292getHeightimpl(Canvas.mo391getSizeNHjbRc()) - max2);
                                    long Size = FragmentManager$FragmentIntentSenderContract.Size(f3, max2);
                                    float f4 = f3 / f2;
                                    Canvas.mo376drawRoundRectuAw5IA(j2, (r26 & 2) != 0 ? 0L : Offset, Size, Trace.CornerRadius(f4, f4), (r26 & 16) != 0 ? Fill.INSTANCE : null, (r26 & 32) != 0 ? 1.0f : (fArr2[i4] * 0.65f) + 0.35f, null, 3);
                                    i4++;
                                    f3 = f3;
                                }
                            } else if (ordinal == 1) {
                                float m294getWidthimpl2 = Size.m294getWidthimpl(Canvas.mo391getSizeNHjbRc()) / max;
                                float f5 = m294getWidthimpl2 * 0.62f;
                                float m292getHeightimpl = Size.m292getHeightimpl(Canvas.mo391getSizeNHjbRc()) / f2;
                                int i5 = 0;
                                while (i5 < length) {
                                    float max3 = Math.max(mo59toPx0680j_4, Size.m292getHeightimpl(Canvas.mo391getSizeNHjbRc()) * fArr2[i5]);
                                    long Offset2 = TsUtil.Offset(((m294getWidthimpl2 - f5) / f2) + (i5 * m294getWidthimpl2), m292getHeightimpl - (max3 / f2));
                                    long Size2 = FragmentManager$FragmentIntentSenderContract.Size(f5, max3);
                                    float f6 = f5 / f2;
                                    Canvas.mo376drawRoundRectuAw5IA(j2, (r26 & 2) != 0 ? 0L : Offset2, Size2, Trace.CornerRadius(f6, f6), (r26 & 16) != 0 ? Fill.INSTANCE : null, (r26 & 32) != 0 ? 1.0f : (fArr2[i5] * 0.65f) + 0.35f, null, 3);
                                    i5++;
                                    mo59toPx0680j_4 = mo59toPx0680j_4;
                                    j2 = j2;
                                    f2 = f2;
                                    f5 = f5;
                                }
                            } else {
                                if (ordinal != 2) {
                                    throw new HttpException();
                                }
                                if (length > 1) {
                                    float m294getWidthimpl3 = Size.m294getWidthimpl(Canvas.mo391getSizeNHjbRc()) / (length - 1);
                                    AndroidPath Path = ColorKt.Path();
                                    Path.moveTo(0.0f, zaa.SpectrumView_ww6aTOc$lambda$31$lambda$30$y(Canvas, mo59toPx0680j_4, fArr2, 0));
                                    for (int i6 = 1; i6 < length; i6++) {
                                        int i7 = i6 - 1;
                                        float f7 = i6 * m294getWidthimpl3;
                                        float f8 = ((i7 * m294getWidthimpl3) + f7) / f2;
                                        Path.internalPath.cubicTo(f8, zaa.SpectrumView_ww6aTOc$lambda$31$lambda$30$y(Canvas, mo59toPx0680j_4, fArr2, i7), f8, zaa.SpectrumView_ww6aTOc$lambda$31$lambda$30$y(Canvas, mo59toPx0680j_4, fArr2, i6), f7, zaa.SpectrumView_ww6aTOc$lambda$31$lambda$30$y(Canvas, mo59toPx0680j_4, fArr2, i6));
                                    }
                                    AndroidPath Path2 = ColorKt.Path();
                                    Path2.internalPath.addPath(Path.internalPath, Offset.m281getXimpl(0L), Offset.m282getYimpl(0L));
                                    Path2.lineTo(Size.m294getWidthimpl(Canvas.mo391getSizeNHjbRc()), Size.m292getHeightimpl(Canvas.mo391getSizeNHjbRc()));
                                    Path2.lineTo(0.0f, Size.m292getHeightimpl(Canvas.mo391getSizeNHjbRc()));
                                    Path2.internalPath.close();
                                    Color = ColorKt.Color(Color.m319getRedimpl(j2), Color.m318getGreenimpl(j2), Color.m316getBlueimpl(j2), Color.m315getAlphaimpl(j2) * 0.45f, Color.m317getColorSpaceimpl(j2));
                                    Color color = new Color(Color);
                                    Color2 = ColorKt.Color(Color.m319getRedimpl(j2), Color.m318getGreenimpl(j2), Color.m316getBlueimpl(j2), 0.0f, Color.m317getColorSpaceimpl(j2));
                                    DrawScope.m383drawPathGBMwjPU$default(Canvas, Path2, Lock.m9verticalGradient8A3gB4$default(CollectionsKt__CollectionsKt.listOf((Object[]) new Color[]{color, new Color(Color2)}), 0.0f, Size.m292getHeightimpl(Canvas.mo391getSizeNHjbRc()), 8), 0.0f, null, 60);
                                    DrawScope.m384drawPathLG529CI$default(Canvas, Path, j2, 0.0f, new Stroke(Canvas.mo59toPx0680j_4((float) 2.5d), 0.0f, 1, 1, null, 18), 52);
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            ImageKt.Canvas(modifier, (Function1) rememberedValue, composerImpl, (i2 >> 3) & 14);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new ListsKt$$ExternalSyntheticLambda5(levels, modifier, visualizerStyle, j, i, 2);
        }
    }

    public static final float SpectrumView_ww6aTOc$lambda$31$lambda$30$y(DrawScope drawScope, float f, float[] fArr, int i) {
        return Size.m292getHeightimpl(drawScope.mo391getSizeNHjbRc()) - Math.max(f, (Size.m292getHeightimpl(drawScope.mo391getSizeNHjbRc()) * fArr[i]) * 0.92f);
    }

    public static final void VisualEffectsView(int i, ComposerImpl composerImpl) {
        composerImpl.startRestartGroup(-1438486651);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Bitmaps.m661ThemedScaffoldFItCLgY("Visual Effects", null, false, null, null, null, null, null, 0L, ThreadMap_jvmKt.rememberComposableLambda(-107429309, new DSPHomeViewKt$GainCard$1(App.getSettings(), 8), composerImpl), composerImpl, 805306374, 510);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new QueueViewKt$$ExternalSyntheticLambda0(i, 23);
        }
    }

    /* renamed from: WaveformSeekBar-HpvrbLA, reason: not valid java name */
    public static final void m672WaveformSeekBarHpvrbLA(final float[] fArr, final double d, final double d2, final Modifier modifier, final float[] fArr2, final double d3, final Double d4, long j, long j2, long j3, final Function0 function0, final Function1 function1, final Function1 function12, ComposerImpl composerImpl, final int i, final int i2) {
        int i3;
        int i4;
        long Color;
        long j4;
        long j5;
        long j6;
        NeverEqualPolicy neverEqualPolicy;
        double min;
        float f;
        MutableState mutableState;
        MutableState mutableState2;
        MutableState mutableState3;
        MutableState mutableState4;
        Object obj;
        float f2;
        final long j7;
        final long j8;
        final long j9;
        float[] fArr3 = fArr;
        float[] fArr4 = fArr2;
        composerImpl.startRestartGroup(-1636401548);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changedInstance(fArr3) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changed(d) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerImpl.changed(d2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerImpl.changed(modifier) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerImpl.changedInstance(fArr4) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= composerImpl.changed(d3) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= composerImpl.changed(d4) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (composerImpl.changedInstance(function0) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerImpl.changedInstance(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerImpl.changedInstance(function12) ? 256 : 128;
        }
        int i5 = i4;
        if ((i3 & 306783379) == 306783378 && (i5 & 147) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            j7 = j;
            j9 = j2;
            j8 = j3;
        } else {
            composerImpl.startDefaults();
            int i6 = i & 1;
            Object obj2 = Composer$Companion.Empty;
            if (i6 == 0 || composerImpl.getDefaultsInvalid()) {
                long m698getPlayerAccent0d7_KjU = ((ThemeManager) composerImpl.consume(SonoraThemeKt.LocalThemeManager)).m698getPlayerAccent0d7_KjU();
                ProvidableCompositionLocal providableCompositionLocal = SonoraThemeKt.LocalTheme;
                Color = ColorKt.Color(Color.m319getRedimpl(r8), Color.m318getGreenimpl(r8), Color.m316getBlueimpl(r8), 0.3f, Color.m317getColorSpaceimpl(((Theme) composerImpl.consume(providableCompositionLocal)).textSecondary));
                j4 = Color;
                j5 = ((Theme) composerImpl.consume(providableCompositionLocal)).textPrimary;
                j6 = m698getPlayerAccent0d7_KjU;
            } else {
                composerImpl.skipToGroupEnd();
                j6 = j;
                j4 = j2;
                j5 = j3;
            }
            composerImpl.endDefaults();
            SeekBarRange seekBarRange = new SeekBarRange(d3, d4, d2);
            MutableState rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(seekBarRange, composerImpl);
            MutableState rememberUpdatedState2 = AnchoredGroupPath.rememberUpdatedState(function0, composerImpl);
            MutableState rememberUpdatedState3 = AnchoredGroupPath.rememberUpdatedState(function1, composerImpl);
            MutableState rememberUpdatedState4 = AnchoredGroupPath.rememberUpdatedState(function12, composerImpl);
            final long j10 = j6;
            composerImpl.startReplaceGroup(1670651508);
            Object rememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy2 = NeverEqualPolicy.INSTANCE$3;
            if (rememberedValue == obj2) {
                rememberedValue = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, neverEqualPolicy2);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState5 = (MutableState) rememberedValue;
            final long j11 = j4;
            Object m = ErrorCode$EnumUnboxingLocalUtility.m(1670653432, composerImpl, false);
            if (m == obj2) {
                m = AnchoredGroupPath.mutableDoubleStateOf(0.0d);
                composerImpl.updateRememberedValue(m);
            }
            ParcelableSnapshotMutableDoubleState parcelableSnapshotMutableDoubleState = (ParcelableSnapshotMutableDoubleState) m;
            composerImpl.end(false);
            if (((Boolean) mutableState5.getValue()).booleanValue()) {
                min = parcelableSnapshotMutableDoubleState.getDoubleValue();
                neverEqualPolicy = neverEqualPolicy2;
            } else {
                neverEqualPolicy = neverEqualPolicy2;
                double d5 = seekBarRange.lowerBound;
                double d6 = (d - d5) / (seekBarRange.upperBound - d5);
                min = (Double.isInfinite(d6) || Double.isNaN(d6)) ? 0.0d : Math.min(1.0d, Math.max(0.0d, d6));
            }
            float f3 = (float) min;
            composerImpl.startReplaceGroup(1670664571);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (rememberedValue2 == obj2) {
                rememberedValue2 = AnchoredGroupPath.mutableStateOf(new IntSize(0L), neverEqualPolicy);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            MutableState mutableState6 = (MutableState) rememberedValue2;
            composerImpl.end(false);
            float density = ((Density) composerImpl.consume(CompositionLocalsKt.LocalDensity)).getDensity();
            long j12 = ((IntSize) mutableState6.getValue()).packedValue;
            composerImpl.startReplaceGroup(1670668119);
            boolean changed = composerImpl.changed(j12) | composerImpl.changed(fArr3) | composerImpl.changed(fArr4) | composerImpl.changed(density);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changed || rememberedValue3 == obj2) {
                if (fArr3 == null || fArr3.length == 0 || ((int) (((IntSize) mutableState6.getValue()).packedValue >> 32)) <= 0 || ((int) (((IntSize) mutableState6.getValue()).packedValue & 4294967295L)) <= 0) {
                    f = f3;
                    mutableState = rememberUpdatedState;
                    mutableState2 = rememberUpdatedState4;
                    mutableState3 = rememberUpdatedState2;
                    mutableState4 = rememberUpdatedState3;
                    rememberedValue3 = null;
                } else {
                    float f4 = (int) (((IntSize) mutableState6.getValue()).packedValue >> 32);
                    mutableState = rememberUpdatedState;
                    float f5 = (int) (((IntSize) mutableState6.getValue()).packedValue & 4294967295L);
                    int length = fArr3.length;
                    if (fArr4 != null) {
                        length = Math.min(length, fArr4.length);
                    }
                    if (length <= 0 || f4 <= 0.0f || f5 <= 0.0f) {
                        f = f3;
                        mutableState2 = rememberUpdatedState4;
                        mutableState3 = rememberUpdatedState2;
                        mutableState4 = rememberUpdatedState3;
                        obj = null;
                    } else {
                        float f6 = f4 / length;
                        float max = Math.max(density * 1.0f, 0.62f * f6);
                        f = f3;
                        float f7 = 2;
                        float f8 = max / f7;
                        long CornerRadius = Trace.CornerRadius(f8, f8);
                        float f9 = f5 / f7;
                        mutableState2 = rememberUpdatedState4;
                        AndroidPath Path = ColorKt.Path();
                        mutableState4 = rememberUpdatedState3;
                        AndroidPath Path2 = ColorKt.Path();
                        mutableState3 = rememberUpdatedState2;
                        int i7 = 0;
                        while (i7 < length) {
                            int i8 = length;
                            float f10 = i7 * f6;
                            float f11 = f6;
                            float f12 = fArr3[i7];
                            Float valueOf = fArr4 != null ? Float.valueOf(fArr4[i7]) : null;
                            float f13 = f5 - (4.0f * density);
                            float min2 = (Float.isInfinite(f12) || Float.isNaN(f12)) ? 0.0f : Math.min(1.0f, Math.max(0.0f, f12));
                            if (valueOf != null) {
                                float floatValue = valueOf.floatValue();
                                f2 = (Float.isInfinite(floatValue) || Float.isNaN(floatValue)) ? 0.0f : Math.min(1.0f, Math.max(0.0f, floatValue));
                            } else {
                                f2 = 0.6f * min2;
                            }
                            float f14 = density;
                            float[] fArr5 = {Math.max(density * 2.0f, min2 * f13), Math.max(1.5f * density, f2 * f13)};
                            float f15 = fArr5[0] / f7;
                            float f16 = f10 + max;
                            long CornerRadius2 = Trace.CornerRadius(CornerRadius.m275getXimpl(CornerRadius), CornerRadius.m276getYimpl(CornerRadius));
                            Path.addRoundRect$default(Path, new RoundRect(f10, f9 - f15, f16, f15 + f9, CornerRadius2, CornerRadius2, CornerRadius2, CornerRadius2));
                            float f17 = fArr5[1] / f7;
                            long CornerRadius3 = Trace.CornerRadius(CornerRadius.m275getXimpl(CornerRadius), CornerRadius.m276getYimpl(CornerRadius));
                            Path.addRoundRect$default(Path2, new RoundRect(f10, f9 - f17, f16, f17 + f9, CornerRadius3, CornerRadius3, CornerRadius3, CornerRadius3));
                            i7++;
                            fArr3 = fArr;
                            fArr4 = fArr2;
                            length = i8;
                            f6 = f11;
                            density = f14;
                        }
                        obj = new WaveformBars(Path, Path2);
                    }
                    rememberedValue3 = obj;
                }
                composerImpl.updateRememberedValue(rememberedValue3);
            } else {
                f = f3;
                mutableState = rememberUpdatedState;
                mutableState2 = rememberUpdatedState4;
                mutableState3 = rememberUpdatedState2;
                mutableState4 = rememberUpdatedState3;
            }
            final WaveformBars waveformBars = (WaveformBars) rememberedValue3;
            composerImpl.end(false);
            final State animateFloatAsState = AnimateAsStateKt.animateFloatAsState(waveformBars != null ? 1.0f : 0.0f, AnimatableKt.tween$default(350, 0, EasingKt.LinearOutSlowInEasing, 2), "waveformReveal", composerImpl, 3072, 20);
            Modifier m97height3ABfNKs = SizeKt.m97height3ABfNKs(modifier.then(SizeKt.FillWholeMaxWidth), 52);
            composerImpl.startReplaceGroup(1670689157);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (rememberedValue4 == obj2) {
                rememberedValue4 = new DialogsKt$$ExternalSyntheticLambda11(mutableState6, 15);
                composerImpl.updateRememberedValue(rememberedValue4);
            }
            composerImpl.end(false);
            Modifier onSizeChanged = LayoutIdKt.onSizeChanged(m97height3ABfNKs, (Function1) rememberedValue4);
            Unit unit = Unit.INSTANCE;
            composerImpl.startReplaceGroup(1670692461);
            MutableState mutableState7 = mutableState3;
            MutableState mutableState8 = mutableState4;
            MutableState mutableState9 = mutableState;
            MutableState mutableState10 = mutableState2;
            boolean changed2 = composerImpl.changed(mutableState7) | composerImpl.changed(mutableState8) | composerImpl.changed(mutableState9) | composerImpl.changed(mutableState10);
            Object rememberedValue5 = composerImpl.rememberedValue();
            if (changed2 || rememberedValue5 == obj2) {
                rememberedValue5 = new WaveformSeekBarKt$WaveformSeekBar$5$1(mutableState5, mutableState7, parcelableSnapshotMutableDoubleState, mutableState8, mutableState9, mutableState10, null);
                composerImpl.updateRememberedValue(rememberedValue5);
            }
            composerImpl.end(false);
            Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(onSizeChanged, unit, (Function2) rememberedValue5);
            composerImpl.startReplaceGroup(1670746004);
            final float f18 = f;
            final long j13 = j5;
            boolean changed3 = composerImpl.changed(animateFloatAsState) | composerImpl.changedInstance(waveformBars) | composerImpl.changed(j11) | composerImpl.changed(f18) | composerImpl.changed(j10) | composerImpl.changed(j13);
            Object rememberedValue6 = composerImpl.rememberedValue();
            if (changed3 || rememberedValue6 == obj2) {
                rememberedValue6 = new Function1() { // from class: com.sonora.player.ui.visual.WaveformSeekBarKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        long j14;
                        float f19;
                        float f20;
                        float f21;
                        int i9;
                        long j15;
                        ImageLoader$Builder imageLoader$Builder;
                        DrawScope Canvas = (DrawScope) obj3;
                        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
                        float m294getWidthimpl = Size.m294getWidthimpl(Canvas.mo391getSizeNHjbRc());
                        float m292getHeightimpl = Size.m292getHeightimpl(Canvas.mo391getSizeNHjbRc());
                        if (m294getWidthimpl > 0.0f && m292getHeightimpl > 0.0f) {
                            float floatValue2 = ((Number) State.this.getValue()).floatValue();
                            WaveformBars waveformBars2 = waveformBars;
                            long j16 = j11;
                            float f22 = f18;
                            long j17 = j10;
                            if (waveformBars2 == null || floatValue2 <= 0.0f) {
                                j14 = j17;
                                f19 = f22;
                            } else {
                                float f23 = floatValue2 * 0.55f;
                                AndroidPath androidPath = waveformBars2.outer;
                                j14 = j17;
                                f19 = f22;
                                DrawScope.m384drawPathLG529CI$default(Canvas, androidPath, j16, f23, null, 56);
                                AndroidPath androidPath2 = waveformBars2.inner;
                                DrawScope.m384drawPathLG529CI$default(Canvas, androidPath2, j16, floatValue2, null, 56);
                                float max2 = Math.max(0.0f, m294getWidthimpl * f19);
                                float m292getHeightimpl2 = Size.m292getHeightimpl(Canvas.mo391getSizeNHjbRc());
                                ImageLoader$Builder drawContext = Canvas.getDrawContext();
                                long m649getSizeNHjbRc = drawContext.m649getSizeNHjbRc();
                                drawContext.getCanvas().save();
                                try {
                                    try {
                                        ((DrawResult) drawContext.applicationContext).m246clipRectN_I0leg(0.0f, 0.0f, max2, m292getHeightimpl2, 1);
                                        imageLoader$Builder = drawContext;
                                        try {
                                            DrawScope.m384drawPathLG529CI$default(Canvas, androidPath, j14, f23, null, 56);
                                            DrawScope.m384drawPathLG529CI$default(Canvas, androidPath2, j14, floatValue2, null, 56);
                                            Scale$$ExternalSyntheticOutline0.m(imageLoader$Builder, m649getSizeNHjbRc);
                                        } catch (Throwable th) {
                                            th = th;
                                            j15 = m649getSizeNHjbRc;
                                            Scale$$ExternalSyntheticOutline0.m(imageLoader$Builder, j15);
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        imageLoader$Builder = drawContext;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    j15 = m649getSizeNHjbRc;
                                    imageLoader$Builder = drawContext;
                                }
                            }
                            if (floatValue2 < 1.0f) {
                                float f24 = 1.0f - floatValue2;
                                float mo59toPx0680j_4 = Canvas.mo59toPx0680j_4(5);
                                float f25 = 2;
                                float f26 = (m292getHeightimpl - mo59toPx0680j_4) / f25;
                                float f27 = mo59toPx0680j_4 / f25;
                                long CornerRadius4 = Trace.CornerRadius(f27, f27);
                                f20 = m292getHeightimpl;
                                f21 = 0.0f;
                                Canvas.mo376drawRoundRectuAw5IA(j16, (r26 & 2) != 0 ? 0L : TsUtil.Offset(0.0f, f26), FragmentManager$FragmentIntentSenderContract.Size(m294getWidthimpl, mo59toPx0680j_4), CornerRadius4, (r26 & 16) != 0 ? Fill.INSTANCE : null, (r26 & 32) != 0 ? 1.0f : f24 * 0.73f, null, 3);
                                float f28 = m294getWidthimpl * f19;
                                if (f28 > 0.0f) {
                                    Canvas.mo376drawRoundRectuAw5IA(j14, (r26 & 2) != 0 ? 0L : TsUtil.Offset(0.0f, f26), FragmentManager$FragmentIntentSenderContract.Size(f28, mo59toPx0680j_4), CornerRadius4, (r26 & 16) != 0 ? Fill.INSTANCE : null, (r26 & 32) != 0 ? 1.0f : f24, null, 3);
                                }
                                i9 = 2;
                            } else {
                                f20 = m292getHeightimpl;
                                f21 = 0.0f;
                                i9 = 2;
                            }
                            float f29 = i9;
                            float mo59toPx0680j_42 = Canvas.mo59toPx0680j_4(f29);
                            float max3 = Math.max(f21, Math.min(m294getWidthimpl - mo59toPx0680j_42, m294getWidthimpl * f19));
                            float f30 = ((Boolean) mutableState5.getValue()).booleanValue() ? 1.0f : 0.75f;
                            float mo59toPx0680j_43 = Canvas.mo59toPx0680j_4((float) 1.5d);
                            float f31 = f20;
                            DrawScope.m386drawRectnJ9OG0$default(Canvas, Color.Black, TsUtil.Offset(max3 - mo59toPx0680j_43, f21), FragmentManager$FragmentIntentSenderContract.Size((f29 * mo59toPx0680j_43) + mo59toPx0680j_42, f31), f30 * 0.16f, 112);
                            DrawScope.m386drawRectnJ9OG0$default(Canvas, j13, TsUtil.Offset(max3, f21), FragmentManager$FragmentIntentSenderContract.Size(mo59toPx0680j_42, f31), f30, 112);
                        }
                        return Unit.INSTANCE;
                    }
                };
                composerImpl.updateRememberedValue(rememberedValue6);
            }
            composerImpl.end(false);
            ImageKt.Canvas(pointerInput, (Function1) rememberedValue6, composerImpl, 0);
            j7 = j10;
            j8 = j13;
            j9 = j11;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.visual.WaveformSeekBarKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(i2);
                    Function1 function13 = function1;
                    Function1 function14 = function12;
                    zaa.m672WaveformSeekBarHpvrbLA(fArr, d, d2, modifier, fArr2, d3, d4, j7, j9, j8, function0, function13, function14, (ComposerImpl) obj3, updateChangedFlags, updateChangedFlags2);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void access$verify(StreamingJsonEncoder streamingJsonEncoder) {
        Intrinsics.checkNotNullParameter(streamingJsonEncoder, "<this>");
        if ((streamingJsonEncoder instanceof StreamingJsonEncoder ? streamingJsonEncoder : null) != null) {
            return;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got " + Reflection.getOrCreateKotlinClass(streamingJsonEncoder.getClass()));
    }

    public static final StreamingJsonDecoder asJsonDecoder(Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "<this>");
        StreamingJsonDecoder streamingJsonDecoder = decoder instanceof StreamingJsonDecoder ? (StreamingJsonDecoder) decoder : null;
        if (streamingJsonDecoder != null) {
            return streamingJsonDecoder;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got " + Reflection.getOrCreateKotlinClass(decoder.getClass()));
    }

    public static int[] average(int[] iArr, int i, int i2, int i3, int i4) {
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        for (int i5 = i2; i5 < i4; i5++) {
            int i6 = i5 * 48;
            int i7 = i;
            while (i7 < i3) {
                int i8 = (iArr[i6 + i7] >>> 24) & 255;
                j2 += (((r15 >> 16) & 255) * i8) / 255;
                j3 += (((r15 >> 8) & 255) * i8) / 255;
                j4 += ((r15 & 255) * i8) / 255;
                j++;
                i7++;
                i6 = i6;
            }
        }
        if (j == 0) {
            return null;
        }
        double d = j;
        return new int[]{MathKt.roundToInt(j2 / d), MathKt.roundToInt(j3 / d), MathKt.roundToInt(j4 / d)};
    }

    public static void checkNonNegative(long j, String str) {
        if (j >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " (" + j + ") must be >= 0");
    }

    public static final double computeSizeMultiplier(int i, int i2, int i3, int i4, Scale scale) {
        double d = i3 / i;
        double d2 = i4 / i2;
        int ordinal = scale.ordinal();
        if (ordinal == 0) {
            return Math.max(d, d2);
        }
        if (ordinal == 1) {
            return Math.min(d, d2);
        }
        throw new HttpException();
    }

    public static String firstQuoted(String str) {
        int i;
        int indexOf$default;
        int indexOf$default2 = StringsKt.indexOf$default((CharSequence) str, '\"', 0, false, 6);
        if (indexOf$default2 < 0 || (indexOf$default = StringsKt.indexOf$default((CharSequence) str, '\"', (i = indexOf$default2 + 1), false, 4)) < 0) {
            return null;
        }
        String substring = str.substring(i, indexOf$default);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static TlsVersion forJavaName(String javaName) {
        Intrinsics.checkNotNullParameter(javaName, "javaName");
        int hashCode = javaName.hashCode();
        if (hashCode != 79201641) {
            if (hashCode != 79923350) {
                switch (hashCode) {
                    case -503070503:
                        if (javaName.equals("TLSv1.1")) {
                            return TlsVersion.TLS_1_1;
                        }
                        break;
                    case -503070502:
                        if (javaName.equals("TLSv1.2")) {
                            return TlsVersion.TLS_1_2;
                        }
                        break;
                    case -503070501:
                        if (javaName.equals("TLSv1.3")) {
                            return TlsVersion.TLS_1_3;
                        }
                        break;
                }
            } else if (javaName.equals("TLSv1")) {
                return TlsVersion.TLS_1_0;
            }
        } else if (javaName.equals("SSLv3")) {
            return TlsVersion.SSL_3_0;
        }
        throw new IllegalArgumentException("Unexpected TLS version: ".concat(javaName));
    }

    public static File getDriveDir() {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        Intrinsics.checkNotNullExpressionValue(externalStorageDirectory, "getExternalStorageDirectory(...)");
        return new File(new File(externalStorageDirectory, "Music/Sonora"), "Google Drive");
    }

    public static final int getProgressionLastElement(int i, int i2, int i3) {
        if (i3 > 0) {
            if (i >= i2) {
                return i2;
            }
            int i4 = i2 % i3;
            if (i4 < 0) {
                i4 += i3;
            }
            int i5 = i % i3;
            if (i5 < 0) {
                i5 += i3;
            }
            int i6 = (i4 - i5) % i3;
            if (i6 < 0) {
                i6 += i3;
            }
            return i2 - i6;
        }
        if (i3 >= 0) {
            throw new IllegalArgumentException("Step is zero.");
        }
        if (i <= i2) {
            return i2;
        }
        int i7 = -i3;
        int i8 = i % i7;
        if (i8 < 0) {
            i8 += i7;
        }
        int i9 = i2 % i7;
        if (i9 < 0) {
            i9 += i7;
        }
        int i10 = (i8 - i9) % i7;
        if (i10 < 0) {
            i10 += i7;
        }
        return i2 + i10;
    }

    public static List quadrantColours(int[] iArr) {
        if (iArr.length < 2304) {
            return EmptyList.INSTANCE;
        }
        ArrayList filterNotNull = ArraysKt.filterNotNull(new int[][]{average(iArr, 0, 0, 24, 24), average(iArr, 24, 0, 48, 24), average(iArr, 0, 24, 24, 48), average(iArr, 24, 24, 48, 48)});
        ArrayList arrayList = new ArrayList();
        Iterator it = filterNotNull.iterator();
        while (it.hasNext()) {
            int[] iArr2 = (int[]) it.next();
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    int[] iArr3 = (int[]) it2.next();
                    if ((Math.abs(iArr3[2] - iArr2[2]) + (Math.abs(iArr3[1] - iArr2[1]) + Math.abs(iArr3[0] - iArr2[0]))) / 255.0d < 0.12d) {
                        break;
                    }
                }
            }
            arrayList.add(iArr2);
        }
        return CollectionsKt.take(arrayList, 3);
    }

    public static String readText(File file) {
        Object createFailure;
        Object createFailure2;
        try {
            createFailure = FilesKt.readBytes(file);
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        if (createFailure instanceof Result.Failure) {
            createFailure = null;
        }
        byte[] bArr = (byte[]) createFailure;
        if (bArr == null) {
            return null;
        }
        if (bArr.length >= 2) {
            int i = bArr[0] & 255;
            int i2 = bArr[1] & 255;
            if ((i == 255 && i2 == 254) || (i == 254 && i2 == 255)) {
                return StringsKt.removePrefix(new String(bArr, Charsets.UTF_16), "\ufeff");
            }
        }
        CharsetDecoder newDecoder = Charsets.UTF_8.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        try {
            createFailure2 = newDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).decode(ByteBuffer.wrap(bArr)).toString();
        } catch (Throwable th2) {
            createFailure2 = ResultKt.createFailure(th2);
        }
        String str = (String) (createFailure2 instanceof Result.Failure ? null : createFailure2);
        return str != null ? StringsKt.removePrefix(str, "\ufeff") : new String(bArr, Charsets.ISO_8859_1);
    }

    public static final UInt toUIntOrNull(String str) {
        int i;
        Okio.checkRadix(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char charAt = str.charAt(0);
        if (Intrinsics.compare(charAt, 48) < 0) {
            i = 1;
            if (length == 1 || charAt != '+') {
                return null;
            }
        } else {
            i = 0;
        }
        int i3 = 119304647;
        while (i < length) {
            int digit = Character.digit((int) str.charAt(i), 10);
            if (digit < 0) {
                return null;
            }
            if (Integer.compareUnsigned(i2, i3) > 0) {
                if (i3 == 119304647) {
                    i3 = Integer.divideUnsigned(-1, 10);
                    if (Integer.compareUnsigned(i2, i3) > 0) {
                    }
                }
                return null;
            }
            int i4 = i2 * 10;
            int i5 = digit + i4;
            if (Integer.compareUnsigned(i5, i4) < 0) {
                return null;
            }
            i++;
            i2 = i5;
        }
        return new UInt(i2);
    }

    public static final ULong toULongOrNull(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Okio.checkRadix(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i = 0;
        char charAt = str.charAt(0);
        if (Intrinsics.compare(charAt, 48) < 0) {
            i = 1;
            if (length == 1 || charAt != '+') {
                return null;
            }
        }
        long j = 10;
        long j2 = 0;
        long j3 = 512409557603043100L;
        while (i < length) {
            int digit = Character.digit((int) str.charAt(i), 10);
            if (digit < 0) {
                return null;
            }
            if (Long.compareUnsigned(j2, j3) > 0) {
                if (j3 != 512409557603043100L) {
                    return null;
                }
                j3 = Long.divideUnsigned(-1L, j);
                if (Long.compareUnsigned(j2, j3) > 0) {
                    return null;
                }
            }
            long j4 = j2 * j;
            long j5 = (digit & 4294967295L) + j4;
            if (Long.compareUnsigned(j5, j4) < 0) {
                return null;
            }
            i++;
            j2 = j5;
        }
        return new ULong(j2);
    }

    public static /* bridge */ /* synthetic */ void zza(byte b, byte b2, byte b3, byte b4, char[] cArr, int i) {
        if (!zze(b2)) {
            if ((((b2 + 112) + (b << 28)) >> 30) == 0 && !zze(b3) && !zze(b4)) {
                int i2 = ((b & 7) << 18) | ((b2 & 63) << 12) | ((b3 & 63) << 6) | (b4 & 63);
                cArr[i] = (char) ((i2 >>> 10) + 55232);
                cArr[i + 1] = (char) ((i2 & 1023) + 56320);
                return;
            }
        }
        throw zzfb.zzb();
    }

    public static /* bridge */ /* synthetic */ void zzb(byte b, byte b2, byte b3, char[] cArr, int i) {
        if (!zze(b2)) {
            if (b == -32) {
                if (b2 >= -96) {
                    b = -32;
                }
            }
            if (b == -19) {
                if (b2 < -96) {
                    b = -19;
                }
            }
            if (!zze(b3)) {
                cArr[i] = (char) (((b & 15) << 12) | ((b2 & 63) << 6) | (b3 & 63));
                return;
            }
        }
        throw zzfb.zzb();
    }

    public static /* bridge */ /* synthetic */ void zzc(byte b, byte b2, char[] cArr, int i) {
        if (b < -62 || zze(b2)) {
            throw zzfb.zzb();
        }
        cArr[i] = (char) (((b & 31) << 6) | (b2 & 63));
    }

    public static /* bridge */ /* synthetic */ boolean zzd(byte b) {
        return b >= 0;
    }

    public static boolean zze(byte b) {
        return b > -65;
    }

    public Api$Client buildClient(Context context, Looper looper, Request request, Object obj, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                request.getClass();
                Integer num = (Integer) request.lazyCacheControl;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new SignInClientImpl(context, looper, request, bundle, connectionCallbacks, onConnectionFailedListener);
            case 1:
                return new zbd(context, looper, request, (com.google.android.gms.auth.api.zbd) obj, (zabq) connectionCallbacks, (zabq) onConnectionFailedListener);
            case 2:
                return new zbe(context, looper, request, (GoogleSignInOptions) obj, (zabq) connectionCallbacks, (zabq) onConnectionFailedListener);
            case 3:
            case 4:
            case OffsetKt.Right /* 5 */:
            default:
                zabq zabqVar = (zabq) connectionCallbacks;
                zabq zabqVar2 = (zabq) onConnectionFailedListener;
                switch (this.$r8$classId) {
                    case 3:
                        return new zap(context, looper, request, (TelemetryLoggingOptions) obj, zabqVar, zabqVar2);
                    case 4:
                        return new zbf(context, looper, request, zabqVar, zabqVar2);
                    case OffsetKt.Right /* 5 */:
                        return new zzi(context, looper, 224, request, zabqVar, zabqVar2);
                    default:
                        throw new UnsupportedOperationException("buildClient must be implemented");
                }
            case OffsetKt.End /* 6 */:
                throw Transition$$ExternalSyntheticOutline0.m(obj);
        }
    }
}
