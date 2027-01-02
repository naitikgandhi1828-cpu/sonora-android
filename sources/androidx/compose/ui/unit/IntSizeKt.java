package androidx.compose.ui.unit;

import android.content.Context;
import android.content.ContextWrapper;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.PlaybackSession;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.view.View;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcherOwner;
import androidx.activity.SystemBarStyle$Companion$auto$1;
import androidx.activity.compose.BackHandlerKt$BackHandler$3;
import androidx.activity.compose.BackHandlerKt$BackHandler$backCallback$1$1;
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.SplineBasedFloatDecayAnimationSpec_androidKt;
import androidx.compose.animation.core.DecayAnimationSpecImpl;
import androidx.compose.foundation.gestures.DefaultFlingBehavior;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.selection.ToggleableNode;
import androidx.compose.material3.AppBarKt$settleAppBar$2;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Stack;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.modifier.ProvidableModifierLocal;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.emoji2.text.MetadataRepo;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.lifecycle.LifecycleOwner;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.exoplayer.ExoPlayerImpl;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import androidx.media3.exoplayer.analytics.MediaMetricsListener;
import androidx.media3.exoplayer.analytics.MediaMetricsListener$$ExternalSyntheticApiModelOutline1;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.versionedparcelable.ParcelImpl;
import androidx.versionedparcelable.VersionedParcelable;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public abstract class IntSizeKt {
    public static ImageVector _addCircle;
    public static ImageVector _autoAwesome;
    public static ImageVector _check;
    public static ImageVector _circle;
    public static ImageVector _directionsCar;
    public static ImageVector _filterList;
    public static ImageVector _headphones;
    public static ImageVector _helpOutline;
    public static ImageVector _libraryMusic;
    public static ImageVector _notificationsNone;
    public static ImageVector _pending;
    public static ImageVector _questionMark;
    public static ImageVector _queueMusic;
    public static ImageVector _saveAlt;
    public static ImageVector _smartphone;
    public static ImageVector _sync;
    public static ImageVector _wbSunny;

    public static final void BackHandler(final boolean z, Function0 function0, ComposerImpl composerImpl, int i) {
        int i2;
        int i3 = 1;
        composerImpl.startRestartGroup(-361453782);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(function0) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            final MutableState rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(function0, composerImpl);
            composerImpl.startReplaceableGroup(-971159753);
            Object rememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
            if (rememberedValue == neverEqualPolicy) {
                rememberedValue = new OnBackPressedCallback(z) { // from class: androidx.activity.compose.BackHandlerKt$BackHandler$backCallback$1$1
                    @Override // androidx.activity.OnBackPressedCallback
                    public final void handleOnBackPressed() {
                        ((Function0) MutableState.this.getValue()).invoke();
                    }
                };
                composerImpl.updateRememberedValue(rememberedValue);
            }
            BackHandlerKt$BackHandler$backCallback$1$1 backHandlerKt$BackHandler$backCallback$1$1 = (BackHandlerKt$BackHandler$backCallback$1$1) rememberedValue;
            composerImpl.end(false);
            composerImpl.startReplaceableGroup(-971159481);
            boolean changed = composerImpl.changed(backHandlerKt$BackHandler$backCallback$1$1) | composerImpl.changed(z);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changed || rememberedValue2 == neverEqualPolicy) {
                rememberedValue2 = new ToggleableNode.AnonymousClass1(i3, backHandlerKt$BackHandler$backCallback$1$1, z);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            AnchoredGroupPath.SideEffect((Function0) rememberedValue2, composerImpl);
            DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = LocalOnBackPressedDispatcherOwner.LocalOnBackPressedDispatcherOwner;
            composerImpl.startReplaceableGroup(-2068013981);
            OnBackPressedDispatcherOwner onBackPressedDispatcherOwner = (OnBackPressedDispatcherOwner) composerImpl.consume(LocalOnBackPressedDispatcherOwner.LocalOnBackPressedDispatcherOwner);
            composerImpl.startReplaceableGroup(1680121597);
            if (onBackPressedDispatcherOwner == null) {
                View view = (View) composerImpl.consume(AndroidCompositionLocals_androidKt.LocalView);
                Intrinsics.checkNotNullParameter(view, "<this>");
                onBackPressedDispatcherOwner = (OnBackPressedDispatcherOwner) SequencesKt.firstOrNull(SequencesKt.mapNotNull(SequencesKt.generateSequence(view, SystemBarStyle$Companion$auto$1.INSTANCE$1), SystemBarStyle$Companion$auto$1.INSTANCE$2));
            }
            composerImpl.end(false);
            if (onBackPressedDispatcherOwner == null) {
                Object obj = (Context) composerImpl.consume(AndroidCompositionLocals_androidKt.LocalContext);
                while (true) {
                    if (!(obj instanceof ContextWrapper)) {
                        obj = null;
                        break;
                    } else if (obj instanceof OnBackPressedDispatcherOwner) {
                        break;
                    } else {
                        obj = ((ContextWrapper) obj).getBaseContext();
                    }
                }
                onBackPressedDispatcherOwner = (OnBackPressedDispatcherOwner) obj;
            }
            composerImpl.end(false);
            if (onBackPressedDispatcherOwner == null) {
                throw new IllegalStateException("No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner");
            }
            OnBackPressedDispatcher onBackPressedDispatcher = onBackPressedDispatcherOwner.getOnBackPressedDispatcher();
            LifecycleOwner lifecycleOwner = (LifecycleOwner) composerImpl.consume(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            composerImpl.startReplaceableGroup(-971159120);
            boolean changed2 = composerImpl.changed(onBackPressedDispatcher) | composerImpl.changed(lifecycleOwner) | composerImpl.changed(backHandlerKt$BackHandler$backCallback$1$1);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changed2 || rememberedValue3 == neverEqualPolicy) {
                rememberedValue3 = new AppBarKt$settleAppBar$2(onBackPressedDispatcher, lifecycleOwner, backHandlerKt$BackHandler$backCallback$1$1, i3);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            composerImpl.end(false);
            AnchoredGroupPath.DisposableEffect(lifecycleOwner, onBackPressedDispatcher, (Function1) rememberedValue3, composerImpl);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new BackHandlerKt$BackHandler$3(z, function0, i);
        }
    }

    public static final long IntSize(int i, int i2) {
        return (i2 & 4294967295L) | (i << 32);
    }

    public static final void LazyColumn(Modifier modifier, LazyListState lazyListState, PaddingValues paddingValues, boolean z, Arrangement.Vertical vertical, Alignment.Horizontal horizontal, DefaultFlingBehavior defaultFlingBehavior, boolean z2, Function1 function1, ComposerImpl composerImpl, int i) {
        int i2;
        int i3;
        Alignment.Horizontal horizontal2;
        boolean z3;
        DefaultFlingBehavior defaultFlingBehavior2;
        boolean z4;
        boolean z5;
        Alignment.Horizontal horizontal3;
        DefaultFlingBehavior defaultFlingBehavior3;
        boolean z6;
        composerImpl.startRestartGroup(-740714857);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(lazyListState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(paddingValues) ? 256 : 128;
        }
        int i4 = i2 | 3072;
        if ((i & 24576) == 0) {
            i4 |= composerImpl.changed(vertical) ? 16384 : 8192;
        }
        int i5 = 196608 | i4;
        if ((1572864 & i) == 0) {
            i5 = 720896 | i4;
        }
        int i6 = 12582912 | i5;
        if ((100663296 & i) == 0) {
            i6 |= composerImpl.changedInstance(function1) ? 67108864 : 33554432;
        }
        if ((38347923 & i6) == 38347922 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            z5 = z;
            horizontal3 = horizontal;
            defaultFlingBehavior3 = defaultFlingBehavior;
            z6 = z2;
        } else {
            composerImpl.startDefaults();
            if ((i & 1) == 0 || composerImpl.getDefaultsInvalid()) {
                BiasAlignment.Horizontal horizontal4 = Alignment.Companion.Start;
                DecayAnimationSpecImpl rememberSplineBasedDecay = SplineBasedFloatDecayAnimationSpec_androidKt.rememberSplineBasedDecay(composerImpl);
                boolean changed = composerImpl.changed(rememberSplineBasedDecay);
                Object rememberedValue = composerImpl.rememberedValue();
                if (changed || rememberedValue == Composer$Companion.Empty) {
                    rememberedValue = new DefaultFlingBehavior(rememberSplineBasedDecay);
                    composerImpl.updateRememberedValue(rememberedValue);
                }
                i3 = i6 & (-3670017);
                horizontal2 = horizontal4;
                z3 = true;
                defaultFlingBehavior2 = (DefaultFlingBehavior) rememberedValue;
                z4 = false;
            } else {
                composerImpl.skipToGroupEnd();
                i3 = i6 & (-3670017);
                z4 = z;
                horizontal2 = horizontal;
                defaultFlingBehavior2 = defaultFlingBehavior;
                z3 = z2;
            }
            composerImpl.endDefaults();
            TextUnitKt.LazyList(modifier, lazyListState, paddingValues, z4, true, defaultFlingBehavior2, z3, 0, horizontal2, vertical, null, null, function1, composerImpl, (i3 & 14) | 24576 | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 3) & 3670016) | ((i3 << 9) & 234881024) | ((i3 << 15) & 1879048192), (i3 >> 18) & 896, 3200);
            z5 = z4;
            horizontal3 = horizontal2;
            defaultFlingBehavior3 = defaultFlingBehavior2;
            z6 = z3;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new LazyDslKt$LazyRow$1(modifier, lazyListState, paddingValues, z5, vertical, horizontal3, defaultFlingBehavior3, z6, function1, i, 1);
        }
    }

    public static final void LazyRow(Modifier modifier, LazyListState lazyListState, PaddingValues paddingValues, boolean z, Arrangement.Horizontal horizontal, BiasAlignment.Vertical vertical, DefaultFlingBehavior defaultFlingBehavior, boolean z2, Function1 function1, ComposerImpl composerImpl, int i) {
        int i2;
        Modifier modifier2;
        boolean z3;
        LazyListState lazyListState2;
        boolean z4;
        BiasAlignment.Vertical vertical2;
        PaddingValues paddingValues2;
        DefaultFlingBehavior defaultFlingBehavior2;
        Modifier modifier3;
        LazyListState lazyListState3;
        PaddingValues paddingValues3;
        boolean z5;
        BiasAlignment.Vertical vertical3;
        DefaultFlingBehavior defaultFlingBehavior3;
        boolean z6;
        composerImpl.startRestartGroup(-1724297413);
        int i3 = i | 6;
        if ((i & 48) == 0) {
            i3 = i | 22;
        }
        int i4 = i3 | 3456;
        if ((i & 24576) == 0) {
            i4 |= composerImpl.changed(horizontal) ? 16384 : 8192;
        }
        int i5 = 196608 | i4;
        if ((1572864 & i) == 0) {
            i5 = 720896 | i4;
        }
        int i6 = 12582912 | i5;
        if ((100663296 & i) == 0) {
            i6 |= composerImpl.changedInstance(function1) ? 67108864 : 33554432;
        }
        if ((38347923 & i6) == 38347922 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            modifier3 = modifier;
            lazyListState3 = lazyListState;
            paddingValues3 = paddingValues;
            z5 = z;
            vertical3 = vertical;
            defaultFlingBehavior3 = defaultFlingBehavior;
            z6 = z2;
        } else {
            composerImpl.startDefaults();
            if ((i & 1) == 0 || composerImpl.getDefaultsInvalid()) {
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                LazyListState rememberLazyListState = LazyListStateKt.rememberLazyListState(composerImpl);
                float f = 0;
                PaddingValuesImpl paddingValuesImpl = new PaddingValuesImpl(f, f, f, f);
                BiasAlignment.Vertical vertical4 = Alignment.Companion.Top;
                DecayAnimationSpecImpl rememberSplineBasedDecay = SplineBasedFloatDecayAnimationSpec_androidKt.rememberSplineBasedDecay(composerImpl);
                boolean changed = composerImpl.changed(rememberSplineBasedDecay);
                Object rememberedValue = composerImpl.rememberedValue();
                if (changed || rememberedValue == Composer$Companion.Empty) {
                    rememberedValue = new DefaultFlingBehavior(rememberSplineBasedDecay);
                    composerImpl.updateRememberedValue(rememberedValue);
                }
                i2 = i6 & (-3670129);
                modifier2 = companion;
                z3 = true;
                lazyListState2 = rememberLazyListState;
                z4 = false;
                vertical2 = vertical4;
                paddingValues2 = paddingValuesImpl;
                defaultFlingBehavior2 = (DefaultFlingBehavior) rememberedValue;
            } else {
                composerImpl.skipToGroupEnd();
                i2 = i6 & (-3670129);
                modifier2 = modifier;
                lazyListState2 = lazyListState;
                paddingValues2 = paddingValues;
                z4 = z;
                vertical2 = vertical;
                defaultFlingBehavior2 = defaultFlingBehavior;
                z3 = z2;
            }
            composerImpl.endDefaults();
            TextUnitKt.LazyList(modifier2, lazyListState2, paddingValues2, z4, false, defaultFlingBehavior2, z3, 0, null, null, vertical2, horizontal, function1, composerImpl, (i2 & 14) | 24576 | (i2 & 896) | (i2 & 7168) | ((i2 >> 3) & 3670016), ((i2 >> 15) & 14) | ((i2 >> 9) & 112) | ((i2 >> 18) & 896), 896);
            modifier3 = modifier2;
            lazyListState3 = lazyListState2;
            paddingValues3 = paddingValues2;
            z5 = z4;
            vertical3 = vertical2;
            defaultFlingBehavior3 = defaultFlingBehavior2;
            z6 = z3;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new LazyDslKt$LazyRow$1(modifier3, lazyListState3, paddingValues3, z5, horizontal, vertical3, defaultFlingBehavior3, z6, function1, i, 0);
        }
    }

    /* renamed from: Rect-0a9Yr6o, reason: not valid java name */
    public static final Rect m584Rect0a9Yr6o(long j, long j2) {
        return new Rect(Offset.m281getXimpl(j), Offset.m282getYimpl(j), Offset.m281getXimpl(j2), Offset.m282getYimpl(j2));
    }

    /* renamed from: Rect-tz77jQw, reason: not valid java name */
    public static final Rect m585Recttz77jQw(long j, long j2) {
        return new Rect(Offset.m281getXimpl(j), Offset.m282getYimpl(j), Size.m294getWidthimpl(j2) + Offset.m281getXimpl(j), Size.m292getHeightimpl(j2) + Offset.m282getYimpl(j));
    }

    public static boolean checkFileType(DefaultExtractorInput defaultExtractorInput) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(8);
        int i = Loader.LoadErrorAction.peek(defaultExtractorInput, parsableByteArray).type;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        defaultExtractorInput.peekFully(parsableByteArray.data, 0, 4, false);
        parsableByteArray.setPosition(0);
        int readInt = parsableByteArray.readInt();
        if (readInt == 1463899717) {
            return true;
        }
        Log.e("WavHeaderReader", "Unsupported form type: " + readInt);
        return false;
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m586equalsimpl0(int i, int i2) {
        return i == i2;
    }

    public static final ImageVector getCircle() {
        ImageVector imageVector = _circle;
        if (imageVector != null) {
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Outlined.Circle", 24.0f, 24.0f, 24.0f, 24.0f, false, 96);
        int i = VectorKt.$r8$clinit;
        SolidColor solidColor = new SolidColor(Color.Black);
        Stack m = Scale$$ExternalSyntheticOutline0.m(12.0f, 2.0f);
        m.curveTo(6.47f, 2.0f, 2.0f, 6.47f, 2.0f, 12.0f);
        m.curveToRelative(0.0f, 5.53f, 4.47f, 10.0f, 10.0f, 10.0f);
        m.reflectiveCurveToRelative(10.0f, -4.47f, 10.0f, -10.0f);
        m.curveTo(22.0f, 6.47f, 17.53f, 2.0f, 12.0f, 2.0f);
        m.close();
        m.moveTo(12.0f, 20.0f);
        m.curveToRelative(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
        m.curveToRelative(0.0f, -4.42f, 3.58f, -8.0f, 8.0f, -8.0f);
        m.reflectiveCurveToRelative(8.0f, 3.58f, 8.0f, 8.0f);
        m.curveTo(20.0f, 16.42f, 16.42f, 20.0f, 12.0f, 20.0f);
        m.close();
        ImageVector.Builder.m397addPathoIyEayM$default(builder, m.backing, solidColor);
        ImageVector build = builder.build();
        _circle = build;
        return build;
    }

    public static final ImageVector getHeadphones() {
        ImageVector imageVector = _headphones;
        if (imageVector != null) {
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Rounded.Headphones", 24.0f, 24.0f, 24.0f, 24.0f, false, 96);
        int i = VectorKt.$r8$clinit;
        SolidColor solidColor = new SolidColor(Color.Black);
        Stack stack = new Stack(1);
        stack.moveTo(3.0f, 12.0f);
        stack.verticalLineToRelative(7.0f);
        stack.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        stack.horizontalLineToRelative(2.0f);
        stack.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        stack.verticalLineToRelative(-4.0f);
        stack.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        stack.horizontalLineTo(5.0f);
        stack.verticalLineToRelative(-1.0f);
        stack.curveToRelative(0.0f, -3.87f, 3.13f, -7.0f, 7.0f, -7.0f);
        stack.reflectiveCurveToRelative(7.0f, 3.13f, 7.0f, 7.0f);
        stack.verticalLineToRelative(1.0f);
        stack.horizontalLineToRelative(-2.0f);
        stack.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        stack.verticalLineToRelative(4.0f);
        stack.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        stack.horizontalLineToRelative(2.0f);
        stack.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        stack.verticalLineToRelative(-7.0f);
        stack.curveToRelative(0.0f, -4.97f, -4.03f, -9.0f, -9.0f, -9.0f);
        stack.reflectiveCurveTo(3.0f, 7.03f, 3.0f, 12.0f);
        stack.close();
        ImageVector.Builder.m397addPathoIyEayM$default(builder, stack.backing, solidColor);
        ImageVector build = builder.build();
        _headphones = build;
        return build;
    }

    public static VersionedParcelable getVersionedParcelable(Bundle bundle) {
        try {
            Bundle bundle2 = (Bundle) bundle.getParcelable("android.support.v4.media.session.SESSION_TOKEN2");
            if (bundle2 == null) {
                return null;
            }
            bundle2.setClassLoader(IntSizeKt.class.getClassLoader());
            Parcelable parcelable = bundle2.getParcelable("a");
            if (parcelable instanceof ParcelImpl) {
                return ((ParcelImpl) parcelable).mParcel;
            }
            throw new IllegalArgumentException("Invalid parcel");
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public static final int indexSegment(int i, int i2) {
        return (i >> i2) & 31;
    }

    public static boolean isPunctuation$ui_text_release(int i) {
        int type = Character.getType(i);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static MappedByteBuffer mmap(Context context, Uri uri) {
        try {
            ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
            if (openFileDescriptor == null) {
                if (openFileDescriptor != null) {
                    openFileDescriptor.close();
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(openFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    openFileDescriptor.close();
                    return map;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public static PlayerId registerMediaMetricsListener(Context context, ExoPlayerImpl exoPlayerImpl, boolean z, String str) {
        PlaybackSession createPlaybackSession;
        MediaMetricsListener mediaMetricsListener;
        LogSessionId sessionId;
        LogSessionId logSessionId;
        MediaMetricsManager m = MediaMetricsListener$$ExternalSyntheticApiModelOutline1.m(context.getSystemService("media_metrics"));
        if (m == null) {
            mediaMetricsListener = null;
        } else {
            createPlaybackSession = m.createPlaybackSession();
            mediaMetricsListener = new MediaMetricsListener(context, createPlaybackSession);
        }
        if (mediaMetricsListener == null) {
            Log.w("ExoPlayerImpl", "MediaMetricsService unavailable.");
            logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
            return new PlayerId(logSessionId, str);
        }
        if (z) {
            exoPlayerImpl.getClass();
            DefaultAnalyticsCollector defaultAnalyticsCollector = exoPlayerImpl.analyticsCollector;
            defaultAnalyticsCollector.getClass();
            defaultAnalyticsCollector.listeners.add(mediaMetricsListener);
        }
        sessionId = mediaMetricsListener.playbackSession.getSessionId();
        return new PlayerId(sessionId, str);
    }

    public static Loader.LoadErrorAction skipToChunk(int i, DefaultExtractorInput defaultExtractorInput, ParsableByteArray parsableByteArray) {
        Loader.LoadErrorAction peek = Loader.LoadErrorAction.peek(defaultExtractorInput, parsableByteArray);
        while (true) {
            int i2 = peek.type;
            if (i2 == i) {
                return peek;
            }
            ErrorCode$EnumUnboxingLocalUtility.m(i2, "Ignoring unknown WAV chunk: ", "WavHeaderReader");
            long j = peek.retryDelayMillis;
            long j2 = 8 + j;
            if (j % 2 != 0) {
                j2 = 9 + j;
            }
            if (j2 > 2147483647L) {
                throw ParserException.createForUnsupportedContainerFeature("Chunk is too large (~2GB+) to skip; id: " + i2);
            }
            defaultExtractorInput.skipFully((int) j2);
            peek = Loader.LoadErrorAction.peek(defaultExtractorInput, parsableByteArray);
        }
    }

    /* renamed from: toSize-ozmzZPI, reason: not valid java name */
    public static final long m587toSizeozmzZPI(long j) {
        return FragmentManager$FragmentIntentSenderContract.Size((int) (j >> 32), (int) (j & 4294967295L));
    }

    public abstract boolean contains$ui_release(ProvidableModifierLocal providableModifierLocal);

    public abstract Object get$ui_release(ProvidableModifierLocal providableModifierLocal);

    public abstract void onFailed(Throwable th);

    public abstract void onLoaded(MetadataRepo metadataRepo);
}
