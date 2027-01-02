package coil.util;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.Scale;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.SplineBasedFloatDecayAnimationSpec_androidKt;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.DecayAnimationSpecImpl;
import androidx.compose.animation.core.EasingFunctionsKt;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt$scroll$2;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.Arrangement$Top$1;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.LimitInsets;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1;
import androidx.compose.material3.NavigationBarItemColors;
import androidx.compose.material3.NavigationBarKt;
import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarColors;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.material3.TopAppBarState;
import androidx.compose.material3.tokens.TopAppBarSmallTokens;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.input.nestedscroll.NestedScrollElement;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.loader.app.LoaderManagerImpl;
import coil.ImageLoaders;
import coil.network.HttpException;
import coil.size.Dimension;
import coil.util.Bitmaps;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.zzah;
import com.google.android.gms.signin.zaa;
import com.google.common.base.Splitter;
import com.sonora.player.App;
import com.sonora.player.MainActivityKt$$ExternalSyntheticLambda0;
import com.sonora.player.audio.AudioSessionManager;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.audio.PlayerController$$ExternalSyntheticLambda0;
import com.sonora.player.audio.QueueModel;
import com.sonora.player.audio.SleepTimer;
import com.sonora.player.audio.dsp.DspParams;
import com.sonora.player.drive.DriveAPI$$ExternalSyntheticLambda4;
import com.sonora.player.drive.DriveDiskError;
import com.sonora.player.drive.DriveError;
import com.sonora.player.drive.DriveNameOrder;
import com.sonora.player.drive.DriveNetworkProblem;
import com.sonora.player.drive.DriveNoWifiException;
import com.sonora.player.library.AlbumGroup;
import com.sonora.player.library.FolderWalker$Entry;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.Track;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.settings.ArtworkShape;
import com.sonora.player.settings.RepeatMode;
import com.sonora.player.settings.ReplayGainMode;
import com.sonora.player.settings.ReverbEngine;
import com.sonora.player.settings.ShuffleMode;
import com.sonora.player.settings.VisualizerStyle;
import com.sonora.player.ui.browse.BrowseViewsKt$LinkRow$1;
import com.sonora.player.ui.browse.LibraryHomeViewKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.browse.PlayerTransition;
import com.sonora.player.ui.browse.PlayerTransitionKt$$ExternalSyntheticLambda1;
import com.sonora.player.ui.browse.RootViewKt$$ExternalSyntheticLambda4;
import com.sonora.player.ui.browse.RootViewKt$RootView$6$1$2$1$1;
import com.sonora.player.ui.browse.SongDeleteRequest;
import com.sonora.player.ui.common.AlertButton;
import com.sonora.player.ui.common.ArtworkAnchor;
import com.sonora.player.ui.common.ArtworkAnchors;
import com.sonora.player.ui.common.ArtworkAnchorsKt;
import com.sonora.player.ui.common.ButtonRole;
import com.sonora.player.ui.common.ComposableSingletons$ScaffoldKt;
import com.sonora.player.ui.common.DialogsKt;
import com.sonora.player.ui.common.DialogsKt$$ExternalSyntheticLambda11;
import com.sonora.player.ui.common.ListsKt$$ExternalSyntheticLambda10;
import com.sonora.player.ui.common.ListsKt$$ExternalSyntheticLambda11;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda2;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda4;
import com.sonora.player.ui.common.MenusKt$ThemedMenu$1;
import com.sonora.player.ui.common.SonoraThemeKt;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.common.ThemeManager;
import com.sonora.player.ui.common.Toasts$$ExternalSyntheticLambda0;
import com.sonora.player.ui.dsp.DspEntryKt;
import com.sonora.player.ui.dsp.DspEntryKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.dsp.DspPartsKt$$ExternalSyntheticLambda7;
import com.sonora.player.ui.dsp.DspPartsKt$$ExternalSyntheticLambda8;
import com.sonora.player.ui.dsp.EqualizerViewKt$$ExternalSyntheticLambda17;
import com.sonora.player.ui.player.NowPlayingMenuActions;
import com.sonora.player.ui.player.NowPlayingViewKt$$ExternalSyntheticLambda40;
import com.sonora.player.ui.player.NowPlayingViewKt$$ExternalSyntheticLambda42;
import com.sonora.player.ui.player.NowPlayingViewKt$$ExternalSyntheticLambda45;
import com.sonora.player.ui.player.NowPlayingViewKt$ArtworkArea$2$1;
import com.sonora.player.ui.player.NowPlayingViewKt$NowPlayingScreen$1$1;
import com.sonora.player.ui.player.NowPlayingViewKt$NowPlayingScreen$12$1;
import com.sonora.player.ui.player.NowPlayingViewKt$TitleBlock$2;
import com.sonora.player.ui.player.PullToDismiss;
import com.sonora.player.ui.player.QueueViewKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.player.QueueViewKt$$ExternalSyntheticLambda8;
import com.sonora.player.ui.player.SeekSectionKt$$ExternalSyntheticLambda6;
import com.sonora.player.ui.player.SeekSectionKt$$ExternalSyntheticLambda8;
import com.sonora.player.ui.player.StatusNote;
import com.sonora.player.ui.tags.TagEditTarget;
import com.sonora.player.ui.tags.TagsEntryKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.visual.CoverArtViewKt$$ExternalSyntheticLambda0;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ClassBasedDeclarationContainer;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.time.DurationKt;
import kotlinx.coroutines.CompletedExceptionally;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.internal.ScopeCoroutine;
import kotlinx.serialization.json.JsonObject$$ExternalSyntheticLambda0;
import okhttp3.Cookie;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.internal.Util;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import okio.Okio;
import okio.internal.ZipFilesKt$buildIndex$$inlined$sortedBy$1;

/* renamed from: coil.util.-Bitmaps, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class Bitmaps {
    /* renamed from: ArtworkArea-kHDZbjc, reason: not valid java name */
    public static final void m658ArtworkAreakHDZbjc(float f, final Function0 function0, ComposerImpl composerImpl, final int i) {
        int i2;
        String str;
        String str2;
        boolean z;
        List list;
        long j;
        Color color;
        final float f2;
        float f3;
        composerImpl.startRestartGroup(-1998075035);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(function0) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            f2 = f;
        } else {
            PlayerController player = App.getPlayer();
            AppSettings settings = App.getSettings();
            ThemeManager themeManager = (ThemeManager) composerImpl.consume(SonoraThemeKt.LocalThemeManager);
            Track currentTrack = player.getCurrentTrack();
            boolean playingState = player.getPlayingState();
            long m698getPlayerAccent0d7_KjU = themeManager.m698getPlayerAccent0d7_KjU();
            State animateFloatAsState = AnimateAsStateKt.animateFloatAsState((!((Boolean) settings.breathingArtwork$delegate.getValue(AppSettings.$$delegatedProperties[95])).booleanValue() || currentTrack == null || playingState) ? 1.0f : 0.92f, Contexts.swiftSpring(0.5d, 0.72d, null), "breathing", composerImpl, 3072, 20);
            ArtworkShape artworkShape = settings.getArtworkShape();
            ArtworkAnchors artworkAnchors = (ArtworkAnchors) composerImpl.consume(ArtworkAnchorsKt.LocalArtworkAnchors);
            ArtworkAnchor artworkAnchor = artworkAnchors != null ? artworkAnchors.player : null;
            if (artworkAnchor != null) {
                int ordinal = artworkShape.ordinal();
                if (ordinal == 0) {
                    f3 = 0.055f;
                } else if (ordinal != 1) {
                    if (ordinal != 2 && ordinal != 3) {
                        throw new HttpException();
                    }
                    f3 = 0.5f;
                } else {
                    f3 = f > 0.0f ? 2.0f / f : 0.0f;
                }
                artworkAnchor.cornerFraction = f3;
                ArtworkShape artworkShape2 = ArtworkShape.vinyl;
                artworkAnchor.insetFraction = artworkShape == artworkShape2 ? 0.66f : 1.0f;
                artworkAnchor.scrim = 0.0f;
                if (artworkShape != artworkShape2) {
                    artworkAnchor.rotation = 0.0f;
                }
            }
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier m103size3ABfNKs = SizeKt.m103size3ABfNKs(companion, f);
            Unit unit = Unit.INSTANCE;
            composerImpl.startReplaceGroup(1165566522);
            boolean changedInstance = composerImpl.changedInstance(player);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (changedInstance || rememberedValue == obj) {
                rememberedValue = new NowPlayingViewKt$ArtworkArea$2$1(player, null);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(m103size3ABfNKs, unit, (Function2) rememberedValue);
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
            int i4 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, pointerInput);
            ComposeUiNode.Companion.getClass();
            Function0 function02 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(function02);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i4))) {
                Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            List queue = player.getQueue();
            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = player.currentIndex$delegate;
            String str3 = (String) CollectionsKt.getOrNull(parcelableSnapshotMutableIntState.getIntValue() - 1, queue);
            MediaLibrary mediaLibrary = player.library;
            if (str3 == null) {
                str = null;
            } else {
                Track track = mediaLibrary.track(str3);
                str = track != null ? track.artworkKey : null;
            }
            String str4 = currentTrack != null ? currentTrack.artworkKey : null;
            String str5 = (String) CollectionsKt.getOrNull(parcelableSnapshotMutableIntState.getIntValue() + 1, player.getQueue());
            if (str5 == null) {
                str2 = null;
            } else {
                Track track2 = mediaLibrary.track(str5);
                str2 = track2 != null ? track2.artworkKey : null;
            }
            int intValue = parcelableSnapshotMutableIntState.getIntValue();
            Track currentTrack2 = player.getCurrentTrack();
            String str6 = currentTrack2 != null ? currentTrack2.id : null;
            AppSettings appSettings = player.settings;
            ShuffleMode shuffle = appSettings.getShuffleMode();
            RepeatMode repeat = appSettings.getRepeatMode();
            QueueModel queueModel = player.model;
            queueModel.getClass();
            String str7 = str2;
            Intrinsics.checkNotNullParameter(shuffle, "shuffle");
            Intrinsics.checkNotNullParameter(repeat, "repeat");
            String str8 = str4;
            if (queueModel.queue.isEmpty()) {
                z = false;
            } else {
                if (shuffle != ShuffleMode.off && ((list = queueModel.shuffleHistory) == null || !list.isEmpty())) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (!Intrinsics.areEqual((String) it.next(), str6)) {
                            z = true;
                            break;
                        }
                    }
                }
                z = queueModel.currentIndex > 0 || repeat == RepeatMode.all;
            }
            RepeatMode repeat2 = appSettings.getRepeatMode();
            Intrinsics.checkNotNullParameter(repeat2, "repeat");
            boolean z2 = queueModel.indexAfter(queueModel.currentIndex, repeat2, true) != null;
            composerImpl.startReplaceGroup(1998173998);
            boolean changed = composerImpl.changed(animateFloatAsState);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changed || rememberedValue2 == obj) {
                rememberedValue2 = new NowPlayingViewKt$$ExternalSyntheticLambda45(animateFloatAsState, 0);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            ArtworkAnchor artworkAnchor2 = artworkAnchor;
            Modifier artworkAnchor3 = ArtworkAnchorsKt.artworkAnchor(ColorKt.graphicsLayer(companion, (Function1) rememberedValue2), artworkAnchor, artworkShape != ArtworkShape.vinyl, composerImpl, 64, 0);
            if (((Boolean) settings.artworkGlow$delegate.getValue(AppSettings.$$delegatedProperties[96])).booleanValue()) {
                j = m698getPlayerAccent0d7_KjU;
                color = new Color(j);
            } else {
                j = m698getPlayerAccent0d7_KjU;
                color = null;
            }
            composerImpl.startReplaceGroup(1998169150);
            boolean changedInstance2 = composerImpl.changedInstance(player);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changedInstance2 || rememberedValue3 == obj) {
                rememberedValue3 = new RootViewKt$$ExternalSyntheticLambda4(player, 28);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            Function0 function03 = (Function0) rememberedValue3;
            composerImpl.end(false);
            composerImpl.startReplaceGroup(1998171194);
            boolean changedInstance3 = composerImpl.changedInstance(player);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (changedInstance3 || rememberedValue4 == obj) {
                rememberedValue4 = new RootViewKt$$ExternalSyntheticLambda4(player, 29);
                composerImpl.updateRememberedValue(rememberedValue4);
            }
            composerImpl.end(false);
            zaa.m669ArtworkPagerlPRrM5A(str, str8, str7, intValue, f, z, z2, function03, (Function0) rememberedValue4, artworkAnchor3, function0, artworkShape, playingState, j, color, artworkAnchor2, composerImpl, (i3 << 12) & 57344, ((i3 >> 3) & 14) | 262144);
            composerImpl.startReplaceGroup(1998188015);
            if (settings.getShowVisualizer() && !settings.getBatterySaverActive() && playingState) {
                f2 = f;
                m660SpectrumOverlayziNgDLE(f2, composerImpl, ((i3 << 3) & 112) | 6);
            } else {
                f2 = f;
            }
            composerImpl.end(false);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.player.NowPlayingViewKt$$ExternalSyntheticLambda48
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).intValue();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    Bitmaps.m658ArtworkAreakHDZbjc(f2, function0, (ComposerImpl) obj2, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void BackdropGradients(int i, ComposerImpl composerImpl) {
        composerImpl.startRestartGroup(-1380346687);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            ThemeManager themeManager = (ThemeManager) composerImpl.consume(SonoraThemeKt.LocalThemeManager);
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            State m17animateColorAsStateeuL9pac = SingleValueAnimationKt.m17animateColorAsStateeuL9pac(themeManager.m698getPlayerAccent0d7_KjU(), AnimatableKt.tween$default(450, 0, EasingFunctionsKt.EaseInOut, 2), "tint", composerImpl, 384, 8);
            float f = theme.isDark ? 0.22f : 0.14f;
            FillElement fillElement = SizeKt.FillWholeMaxSize;
            composerImpl.startReplaceGroup(570994265);
            boolean changed = composerImpl.changed(m17animateColorAsStateeuL9pac) | composerImpl.changed(f);
            long j = theme.background;
            boolean changed2 = composerImpl.changed(j) | changed;
            Object rememberedValue = composerImpl.rememberedValue();
            if (changed2 || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new ListsKt$$ExternalSyntheticLambda10(m17animateColorAsStateeuL9pac, f, j);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            ImageKt.Canvas(fillElement, (Function1) rememberedValue, composerImpl, 6);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new QueueViewKt$$ExternalSyntheticLambda0(i, 2);
        }
    }

    public static final void BottomBar(int i, ComposerImpl composerImpl) {
        long Color;
        composerImpl.startRestartGroup(1999962694);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            PlayerController player = App.getPlayer();
            AppSettings settings = App.getSettings();
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            SleepTimer sleepTimer = player.sleepTimer;
            String formattedRemaining = ((Boolean) sleepTimer.isActive$delegate.getValue()).booleanValue() ? sleepTimer.getFormattedRemaining() : null;
            double playbackRate = settings.getPlaybackRate();
            String selectedPresetName = settings.getEqEnabled() ? settings.getSelectedPresetName() : null;
            String studioPresetName = settings.getReverbEnabled() ? settings.getReverbEngine() == ReverbEngine.studio ? settings.getStudioPresetName() : settings.getReverbPresetName() : null;
            boolean spatialEnabled = settings.getSpatialEnabled();
            boolean z = settings.getReplayGainMode() != ReplayGainMode.off;
            ArrayList arrayList = new ArrayList();
            if (formattedRemaining != null) {
                arrayList.add(new StatusNote(formattedRemaining, "moon.zzz.fill"));
            }
            if (Math.abs(playbackRate - 1) > 0.01d) {
                arrayList.add(new StatusNote(String.format(Locale.US, "%.2fx", Arrays.copyOf(new Object[]{Double.valueOf(playbackRate)}, 1)), "speedometer"));
            }
            if (selectedPresetName != null) {
                arrayList.add(new StatusNote(selectedPresetName, "waveform"));
            }
            if (studioPresetName != null) {
                arrayList.add(new StatusNote(studioPresetName, "square.stack.3d.down.right"));
            }
            if (spatialEnabled) {
                arrayList.add(new StatusNote("Spatial", "airpodspro"));
            }
            if (z) {
                arrayList.add(new StatusNote("RG", "speaker.wave.2.circle"));
            }
            Color = ColorKt.Color(Color.m319getRedimpl(r1), Color.m318getGreenimpl(r1), Color.m316getBlueimpl(r1), 0.85f, Color.m317getColorSpaceimpl(theme.textSecondary));
            Modifier composed = Actual_jvmKt.composed(SizeKt.m97height3ABfNKs(Modifier.Companion.$$INSTANCE, 16), new ScrollKt$scroll$2(ImageKt.rememberScrollState(composerImpl), false, null, true, false));
            Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
            int i2 = 10;
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(new Arrangement.SpacedAligned(10), Alignment.Companion.CenterVertically, composerImpl, 54);
            int i3 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, composed);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i3))) {
                Scale$$ExternalSyntheticOutline0.m(i3, composerImpl, i3, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            composerImpl.startReplaceGroup(-572159552);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                StatusNote statusNote = (StatusNote) it.next();
                DurationKt.m729IconLabelWMdw5o4(statusNote.text, statusNote.symbol, null, Integer.valueOf(i2), FontWeight.Medium, Color, 0L, composerImpl, 27648, 68);
                i2 = i2;
            }
            composerImpl.end(false);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new QueueViewKt$$ExternalSyntheticLambda0(i, 3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e3, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r74.rememberedValue(), java.lang.Integer.valueOf(r14)) == false) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Header(Track track, boolean z, NowPlayingMenuActions nowPlayingMenuActions, Function0 function0, ComposerImpl composerImpl, int i) {
        int i2;
        final long Color;
        MediaLibrary mediaLibrary;
        String upperCase;
        Theme theme;
        Modifier.Companion companion;
        long Color2;
        composerImpl.startRestartGroup(-558543368);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(track) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(nowPlayingMenuActions) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changedInstance(function0) ? 2048 : 1024;
        }
        int i3 = i2;
        if ((i3 & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            PlayerController player = App.getPlayer();
            MediaLibrary library = App.getLibrary();
            AppSettings settings = App.getSettings();
            Theme theme2 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            Color = ColorKt.Color(Color.m319getRedimpl(r11), Color.m318getGreenimpl(r11), Color.m316getBlueimpl(r11), 0.7f, Color.m317getColorSpaceimpl(theme2.surface));
            Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
            Modifier m94paddingqDBjuR0$default = OffsetKt.m94paddingqDBjuR0$default(SizeKt.FillWholeMaxWidth, 0.0f, 6, 0.0f, 0.0f, 13);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
            int i4 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m94paddingqDBjuR0$default);
            ComposeUiNode.Companion.getClass();
            Function0 function02 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(function02);
            } else {
                composerImpl.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
            AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$12);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting) {
                mediaLibrary = library;
            } else {
                mediaLibrary = library;
            }
            Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$13);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetModifier;
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, composeUiNode$Companion$SetModifier$14);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            float f = 36;
            Modifier m103size3ABfNKs = SizeKt.m103size3ABfNKs(companion2, f);
            BiasAlignment biasAlignment = Alignment.Companion.Center;
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
            int i5 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, m103size3ABfNKs);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(function02);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$12);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i5))) {
                Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$13);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, composeUiNode$Companion$SetModifier$14);
            float f2 = 44;
            Modifier m100requiredSize3ABfNKs = SizeKt.m100requiredSize3ABfNKs(companion2, f2);
            RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.CircleShape;
            Modifier m38clickableXHw0xAI$default = ImageKt.m38clickableXHw0xAI$default(ClipKt.clip(m100requiredSize3ABfNKs, roundedCornerShape), false, null, new Role(0), function0, 3);
            MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
            int i6 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl, m38clickableXHw0xAI$default);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(function02);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$12);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i6))) {
                Scale$$ExternalSyntheticOutline0.m(i6, composerImpl, i6, composeUiNode$Companion$SetModifier$13);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier3, composeUiNode$Companion$SetModifier$14);
            Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(SizeKt.m103size3ABfNKs(companion2, f), Color, roundedCornerShape);
            MeasurePolicy maybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
            int i7 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope4 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier4 = Actual_jvmKt.materializeModifier(composerImpl, m34backgroundbw27NRU);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(function02);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy3, composeUiNode$Companion$SetModifier$1);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope4, composeUiNode$Companion$SetModifier$12);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i7))) {
                Scale$$ExternalSyntheticOutline0.m(i7, composerImpl, i7, composeUiNode$Companion$SetModifier$13);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier4, composeUiNode$Companion$SetModifier$14);
            MediaLibrary mediaLibrary2 = mediaLibrary;
            Dimension.m657SFIcon_UE9MAk("chevron.down", null, 21, theme2.textPrimary, "Close", composerImpl, 24966, 2);
            composerImpl.end(true);
            composerImpl.end(true);
            composerImpl.end(true);
            Modifier m92paddingVpY3zN4$default = OffsetKt.m92paddingVpY3zN4$default(rowScopeInstance.weight(companion2, 1.0f, true), 8, 0.0f, 2);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.CenterHorizontally, composerImpl, 48);
            int i8 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope5 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier5 = Actual_jvmKt.materializeModifier(composerImpl, m92paddingVpY3zN4$default);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(function02);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope5, composeUiNode$Companion$SetModifier$12);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i8))) {
                Scale$$ExternalSyntheticOutline0.m(i8, composerImpl, i8, composeUiNode$Companion$SetModifier$13);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier5, composeUiNode$Companion$SetModifier$14);
            String queueSourceName = (String) player.queueSourceName$delegate.getValue();
            Intrinsics.checkNotNullParameter(queueSourceName, "queueSourceName");
            if (queueSourceName.length() == 0) {
                upperCase = "Now Playing";
            } else {
                upperCase = queueSourceName.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            }
            TextKt.m227Text4IGK_g(upperCase, null, theme2.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, TextStyle.m530copyp1EtxEg$default(ImageLoaders.system(10, FontWeight.Bold, false, composerImpl, 4), 0L, 0L, null, null, null, TextUnitKt.getSp(1.4d), 0, 0L, null, null, 16777087), composerImpl, 0, 3120, 55290);
            List queue = player.getQueue();
            composerImpl.startReplaceGroup(357480287);
            if (queue.isEmpty()) {
                theme = theme2;
                companion = companion2;
            } else {
                OffsetKt.Spacer(composerImpl, SizeKt.m97height3ABfNKs(companion2, 1));
                String str = (player.currentIndex$delegate.getIntValue() + 1) + " of " + queue.size();
                TextStyle system = ImageLoaders.system(11, null, false, composerImpl, 6);
                Color2 = ColorKt.Color(Color.m319getRedimpl(r1), Color.m318getGreenimpl(r1), Color.m316getBlueimpl(r1), 0.75f, Color.m317getColorSpaceimpl(theme2.textSecondary));
                theme = theme2;
                companion = companion2;
                TextKt.m227Text4IGK_g(str, null, Color2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, system, composerImpl, 0, 3072, 57338);
            }
            composerImpl.end(false);
            composerImpl.end(true);
            Modifier.Companion companion3 = companion;
            Modifier m103size3ABfNKs2 = SizeKt.m103size3ABfNKs(companion3, f);
            MeasurePolicy maybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
            int i9 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope6 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier6 = Actual_jvmKt.materializeModifier(composerImpl, m103size3ABfNKs2);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(function02);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy4, composeUiNode$Companion$SetModifier$1);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope6, composeUiNode$Companion$SetModifier$12);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i9))) {
                Scale$$ExternalSyntheticOutline0.m(i9, composerImpl, i9, composeUiNode$Companion$SetModifier$13);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier6, composeUiNode$Companion$SetModifier$14);
            final Theme theme3 = theme;
            ComposableLambdaImpl rememberComposableLambda = ThreadMap_jvmKt.rememberComposableLambda(1512085689, new Function2() { // from class: com.sonora.player.ui.player.NowPlayingViewKt$Header$1$3$1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ComposerImpl composerImpl2 = (ComposerImpl) obj;
                    if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    } else {
                        Modifier m34backgroundbw27NRU2 = ImageKt.m34backgroundbw27NRU(SizeKt.m103size3ABfNKs(Modifier.Companion.$$INSTANCE, 36), Color, RoundedCornerShapeKt.CircleShape);
                        MeasurePolicy maybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                        int i10 = composerImpl2.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope7 = composerImpl2.currentCompositionLocalScope();
                        Modifier materializeModifier7 = Actual_jvmKt.materializeModifier(composerImpl2, m34backgroundbw27NRU2);
                        ComposeUiNode.Companion.getClass();
                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                        composerImpl2.startReusableNode();
                        if (composerImpl2.inserting) {
                            composerImpl2.createNode(layoutNode$Companion$Constructor$1);
                        } else {
                            composerImpl2.useNode();
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl2, maybeCachedBoxMeasurePolicy5, ComposeUiNode.Companion.SetMeasurePolicy);
                        AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope7, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15 = ComposeUiNode.Companion.SetCompositeKeyHash;
                        if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i10))) {
                            Scale$$ExternalSyntheticOutline0.m(i10, composerImpl2, i10, composeUiNode$Companion$SetModifier$15);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier7, ComposeUiNode.Companion.SetModifier);
                        Dimension.m657SFIcon_UE9MAk("ellipsis", null, 21, theme3.textPrimary, "More", composerImpl2, 24966, 2);
                        composerImpl2.end(true);
                    }
                    return Unit.INSTANCE;
                }
            }, composerImpl);
            Modifier clip = ClipKt.clip(SizeKt.m100requiredSize3ABfNKs(companion3, f2), roundedCornerShape);
            composerImpl.startReplaceGroup(357504539);
            boolean changedInstance = ((i3 & 896) == 256) | ((i3 & 14) == 4) | composerImpl.changedInstance(mediaLibrary2) | ((i3 & 112) == 32) | composerImpl.changedInstance(settings);
            Object rememberedValue = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue == Composer$Companion.Empty) {
                Object nowPlayingViewKt$$ExternalSyntheticLambda40 = new NowPlayingViewKt$$ExternalSyntheticLambda40(track, z, settings, nowPlayingMenuActions, mediaLibrary2);
                composerImpl.updateRememberedValue(nowPlayingViewKt$$ExternalSyntheticLambda40);
                rememberedValue = nowPlayingViewKt$$ExternalSyntheticLambda40;
            }
            composerImpl.end(false);
            CloseableKt.MenuButton(6, 4, composerImpl, rememberComposableLambda, clip, (Function1) rememberedValue, false);
            composerImpl.end(true);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DspPartsKt$$ExternalSyntheticLambda8(track, z, nowPlayingMenuActions, function0, i, 5);
        }
    }

    public static final void NowPlayingBackground(int i, ComposerImpl composerImpl) {
        long Color;
        composerImpl.startRestartGroup(-1910708212);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            PlayerController player = App.getPlayer();
            AppSettings settings = App.getSettings();
            ThemeManager themeManager = (ThemeManager) composerImpl.consume(SonoraThemeKt.LocalThemeManager);
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            Bitmap bitmap = (Bitmap) player.currentArtwork$delegate.getValue();
            FillElement fillElement = SizeKt.FillWholeMaxSize;
            Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(fillElement, theme.background, ColorKt.RectangleShape);
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int i2 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m34backgroundbw27NRU);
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
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i2))) {
                Scale$$ExternalSyntheticOutline0.m(i2, composerImpl, i2, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            composerImpl.startReplaceGroup(1543891848);
            if (settings.getBlurredArtBackground()) {
                Track currentTrack = player.getCurrentTrack();
                String str = currentTrack != null ? currentTrack.artworkKey : null;
                Color = ColorKt.Color(Color.m319getRedimpl(r3), Color.m318getGreenimpl(r3), Color.m316getBlueimpl(r3), theme.isDark ? 0.58f : 0.74f, Color.m317getColorSpaceimpl(theme.background));
                Dimension.m656ArtBackdropcf5BqRc(str, bitmap, Color, fillElement, composerImpl, 3072);
            }
            composerImpl.end(false);
            float f = (!settings.getBlurredArtBackground() || bitmap == null) ? 1.0f : 0.8f;
            CubicBezierEasing cubicBezierEasing = EasingFunctionsKt.EaseInOut;
            Scale.AnimatedVisibility(settings.getAmbientBackground(), null, EnterExitTransitionKt.fadeIn$default(AnimatableKt.tween$default(450, 0, cubicBezierEasing, 2), 2), EnterExitTransitionKt.fadeOut$default(AnimatableKt.tween$default(450, 0, cubicBezierEasing, 2), 2), null, ThreadMap_jvmKt.rememberComposableLambda(-194631958, new BrowseViewsKt$LinkRow$1(themeManager, player, settings, theme, AnimateAsStateKt.animateFloatAsState(f, AnimatableKt.tween$default(450, 0, cubicBezierEasing, 2), "glowAlpha", composerImpl, 3072, 20)), composerImpl), composerImpl, 196608, 18);
            BackdropGradients(0, composerImpl);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MainActivityKt$$ExternalSyntheticLambda0(i, 29);
        }
    }

    public static final void NowPlayingScreen(Function0 function0, ComposerImpl composerImpl, int i) {
        int i2;
        Theme theme;
        PlayerController playerController;
        boolean z;
        MutableState mutableState;
        MutableState mutableState2;
        MutableState mutableState3;
        MutableState mutableState4;
        MutableState mutableState5;
        MutableState mutableState6;
        Object obj;
        Object obj2;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        MutableState mutableState7;
        Function0 onDismiss = function0;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        composerImpl.startRestartGroup(-164160742);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(onDismiss) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            PlayerController player = App.getPlayer();
            MediaLibrary library = App.getLibrary();
            Theme theme2 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            Object[] objArr = new Object[0];
            composerImpl.startReplaceGroup(-626027704);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj3 = Composer$Companion.Empty;
            if (rememberedValue == obj3) {
                rememberedValue = new Toasts$$ExternalSyntheticLambda0(20);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            MutableState mutableState8 = (MutableState) MathHelpersKt.rememberSaveable(objArr, null, (Function0) rememberedValue, composerImpl, 3072, 6);
            Object[] objArr2 = new Object[0];
            composerImpl.startReplaceGroup(-626025720);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (rememberedValue2 == obj3) {
                rememberedValue2 = new Toasts$$ExternalSyntheticLambda0(21);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            MutableState mutableState9 = (MutableState) MathHelpersKt.rememberSaveable(objArr2, null, (Function0) rememberedValue2, composerImpl, 3072, 6);
            Object[] objArr3 = new Object[0];
            composerImpl.startReplaceGroup(-626023672);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (rememberedValue3 == obj3) {
                rememberedValue3 = new Toasts$$ExternalSyntheticLambda0(22);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            composerImpl.end(false);
            MutableState mutableState10 = (MutableState) MathHelpersKt.rememberSaveable(objArr3, null, (Function0) rememberedValue3, composerImpl, 3072, 6);
            Object[] objArr4 = new Object[0];
            composerImpl.startReplaceGroup(-626021656);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (rememberedValue4 == obj3) {
                rememberedValue4 = new Toasts$$ExternalSyntheticLambda0(23);
                composerImpl.updateRememberedValue(rememberedValue4);
            }
            composerImpl.end(false);
            MutableState mutableState11 = (MutableState) MathHelpersKt.rememberSaveable(objArr4, null, (Function0) rememberedValue4, composerImpl, 3072, 6);
            Object[] objArr5 = new Object[0];
            composerImpl.startReplaceGroup(-626019576);
            Object rememberedValue5 = composerImpl.rememberedValue();
            if (rememberedValue5 == obj3) {
                rememberedValue5 = new Toasts$$ExternalSyntheticLambda0(24);
                composerImpl.updateRememberedValue(rememberedValue5);
            }
            composerImpl.end(false);
            MutableState mutableState12 = (MutableState) MathHelpersKt.rememberSaveable(objArr5, null, (Function0) rememberedValue5, composerImpl, 3072, 6);
            composerImpl.startReplaceGroup(-626017903);
            Object rememberedValue6 = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
            if (rememberedValue6 == obj3) {
                rememberedValue6 = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, neverEqualPolicy);
                composerImpl.updateRememberedValue(rememberedValue6);
            }
            MutableState mutableState13 = (MutableState) rememberedValue6;
            Object m = ErrorCode$EnumUnboxingLocalUtility.m(-626016064, composerImpl, false);
            if (m == obj3) {
                m = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
                composerImpl.updateRememberedValue(m);
            }
            MutableState mutableState14 = (MutableState) m;
            Object m2 = ErrorCode$EnumUnboxingLocalUtility.m(-626013660, composerImpl, false);
            if (m2 == obj3) {
                m2 = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
                composerImpl.updateRememberedValue(m2);
            }
            MutableState mutableState15 = (MutableState) m2;
            Object m3 = ErrorCode$EnumUnboxingLocalUtility.m(-626009027, composerImpl, false);
            if (m3 == obj3) {
                m3 = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
                composerImpl.updateRememberedValue(m3);
            }
            MutableState mutableState16 = (MutableState) m3;
            composerImpl.end(false);
            Track currentTrack = player.getCurrentTrack();
            String str = currentTrack != null ? currentTrack.lyrics : null;
            boolean z9 = !(str == null || StringsKt.isBlank(str));
            int i3 = i2 & 14;
            MutableState rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(function0, composerImpl);
            float density = ((Density) composerImpl.consume(CompositionLocalsKt.LocalDensity)).getDensity();
            PlayerTransition playerTransition = (PlayerTransition) composerImpl.consume(ArtworkAnchorsKt.LocalPlayerTransitionHost);
            composerImpl.startReplaceGroup(-625992073);
            Object rememberedValue7 = composerImpl.rememberedValue();
            if (rememberedValue7 == obj3) {
                playerController = player;
                theme = theme2;
                rememberedValue7 = new PullToDismiss(density, playerTransition != null, new MenusKt$$ExternalSyntheticLambda4(rememberUpdatedState, 20));
                composerImpl.updateRememberedValue(rememberedValue7);
            } else {
                theme = theme2;
                playerController = player;
            }
            PullToDismiss pullToDismiss = (PullToDismiss) rememberedValue7;
            composerImpl.end(false);
            composerImpl.startReplaceGroup(-625989444);
            if (playerTransition != null) {
                composerImpl.startReplaceGroup(-625987931);
                boolean changedInstance = composerImpl.changedInstance(playerTransition) | composerImpl.changedInstance(pullToDismiss);
                Object rememberedValue8 = composerImpl.rememberedValue();
                if (changedInstance || rememberedValue8 == obj3) {
                    rememberedValue8 = new NowPlayingViewKt$NowPlayingScreen$1$1(playerTransition, pullToDismiss, null);
                    composerImpl.updateRememberedValue(rememberedValue8);
                }
                z = false;
                composerImpl.end(false);
                AnchoredGroupPath.LaunchedEffect(composerImpl, playerTransition, (Function2) rememberedValue8);
            } else {
                z = false;
            }
            Object m4 = ErrorCode$EnumUnboxingLocalUtility.m(-625980658, composerImpl, z);
            if (m4 == obj3) {
                mutableState6 = mutableState14;
                mutableState = mutableState12;
                mutableState3 = mutableState16;
                mutableState5 = mutableState11;
                obj = obj3;
                mutableState4 = mutableState9;
                mutableState2 = mutableState8;
                m4 = new NowPlayingMenuActions(new MenusKt$$ExternalSyntheticLambda4(mutableState11, 21), new LibraryHomeViewKt$$ExternalSyntheticLambda0(library, mutableState16, 2), new DialogsKt$$ExternalSyntheticLambda11(mutableState14, 11), new MenusKt$$ExternalSyntheticLambda4(mutableState12, 22), new MenusKt$$ExternalSyntheticLambda4(mutableState8, 19), new MenusKt$$ExternalSyntheticLambda4(mutableState9, 23), new MenusKt$$ExternalSyntheticLambda4(mutableState10, 24), new JsonObject$$ExternalSyntheticLambda0(3), new DriveAPI$$ExternalSyntheticLambda4(3, library), new DialogsKt$$ExternalSyntheticLambda11(mutableState15, 13));
                composerImpl.updateRememberedValue(m4);
            } else {
                mutableState = mutableState12;
                mutableState2 = mutableState8;
                mutableState3 = mutableState16;
                mutableState4 = mutableState9;
                mutableState5 = mutableState11;
                mutableState6 = mutableState14;
                obj = obj3;
            }
            composerImpl.end(false);
            MutableState mutableState17 = mutableState6;
            AnchoredGroupPath.CompositionLocalProvider(new ProvidedValue[]{SonoraThemeKt.LocalDismiss.defaultProvidedValue$runtime_release(onDismiss), ContentColorKt.LocalContentColor.defaultProvidedValue$runtime_release(new Color(theme.textPrimary))}, ThreadMap_jvmKt.rememberComposableLambda(1417789018, new RootViewKt$RootView$6$1$2$1$1(pullToDismiss, mutableState2, currentTrack, z9, (NowPlayingMenuActions) m4, function0, mutableState4, mutableState10), composerImpl), composerImpl, 56);
            composerImpl.startReplaceGroup(-625840405);
            if (((Boolean) mutableState2.getValue()).booleanValue()) {
                composerImpl.startReplaceGroup(-625839228);
                MutableState mutableState18 = mutableState2;
                boolean changed = composerImpl.changed(mutableState18);
                Object rememberedValue9 = composerImpl.rememberedValue();
                obj2 = obj;
                if (changed || rememberedValue9 == obj2) {
                    rememberedValue9 = new MenusKt$$ExternalSyntheticLambda4(mutableState18, 25);
                    composerImpl.updateRememberedValue(rememberedValue9);
                }
                z2 = false;
                composerImpl.end(false);
                Okio.QueueSheet((Function0) rememberedValue9, composerImpl, 0);
            } else {
                obj2 = obj;
                z2 = false;
            }
            composerImpl.end(z2);
            composerImpl.startReplaceGroup(-625838331);
            if (((Boolean) mutableState4.getValue()).booleanValue()) {
                composerImpl.startReplaceGroup(-625837278);
                MutableState mutableState19 = mutableState4;
                boolean changed2 = composerImpl.changed(mutableState19);
                Object rememberedValue10 = composerImpl.rememberedValue();
                if (changed2 || rememberedValue10 == obj2) {
                    rememberedValue10 = new MenusKt$$ExternalSyntheticLambda4(mutableState19, 26);
                    composerImpl.updateRememberedValue(rememberedValue10);
                }
                z3 = false;
                composerImpl.end(false);
                DspEntryKt.DSPSheet((Function0) rememberedValue10, composerImpl, 0);
            } else {
                z3 = false;
            }
            composerImpl.end(z3);
            composerImpl.startReplaceGroup(-625836432);
            if (((Boolean) mutableState10.getValue()).booleanValue()) {
                composerImpl.startReplaceGroup(-625835100);
                boolean changed3 = composerImpl.changed(mutableState10);
                Object rememberedValue11 = composerImpl.rememberedValue();
                if (changed3 || rememberedValue11 == obj2) {
                    rememberedValue11 = new MenusKt$$ExternalSyntheticLambda4(mutableState10, 27);
                    composerImpl.updateRememberedValue(rememberedValue11);
                }
                z4 = false;
                composerImpl.end(false);
                DspEntryKt.SleepTimerSheet((Function0) rememberedValue11, composerImpl, 0);
            } else {
                z4 = false;
            }
            composerImpl.end(z4);
            composerImpl.startReplaceGroup(-625834156);
            if (!((Boolean) mutableState5.getValue()).booleanValue() || currentTrack == null) {
                z5 = false;
            } else {
                composerImpl.startReplaceGroup(-625831677);
                MutableState mutableState20 = mutableState5;
                boolean changed4 = composerImpl.changed(mutableState20);
                Object rememberedValue12 = composerImpl.rememberedValue();
                if (changed4 || rememberedValue12 == obj2) {
                    rememberedValue12 = new MenusKt$$ExternalSyntheticLambda4(mutableState20, 13);
                    composerImpl.updateRememberedValue(rememberedValue12);
                }
                z5 = false;
                composerImpl.end(false);
                MathHelpersKt.TrackInfoSheetContent(currentTrack, (Function0) rememberedValue12, composerImpl, 0);
            }
            composerImpl.end(z5);
            TagEditTarget tagEditTarget = (TagEditTarget) mutableState17.getValue();
            composerImpl.startReplaceGroup(-625830397);
            if (tagEditTarget == null) {
                z6 = false;
            } else {
                composerImpl.startReplaceGroup(1848099011);
                Object rememberedValue13 = composerImpl.rememberedValue();
                if (rememberedValue13 == obj2) {
                    rememberedValue13 = new MenusKt$$ExternalSyntheticLambda4(mutableState17, 14);
                    composerImpl.updateRememberedValue(rememberedValue13);
                }
                z6 = false;
                composerImpl.end(false);
                Contexts.TagEditorSheet(tagEditTarget, (Function0) rememberedValue13, composerImpl, 56);
            }
            composerImpl.end(z6);
            composerImpl.startReplaceGroup(-625827570);
            if (((Boolean) mutableState.getValue()).booleanValue()) {
                composerImpl.startReplaceGroup(-625826331);
                MutableState mutableState21 = mutableState;
                boolean changed5 = composerImpl.changed(mutableState21);
                Object rememberedValue14 = composerImpl.rememberedValue();
                if (changed5 || rememberedValue14 == obj2) {
                    rememberedValue14 = new MenusKt$$ExternalSyntheticLambda4(mutableState21, 15);
                    composerImpl.updateRememberedValue(rememberedValue14);
                }
                z7 = false;
                composerImpl.end(false);
                Contexts.LyricsSheet((Function0) rememberedValue14, composerImpl, 0);
            } else {
                z7 = false;
            }
            composerImpl.end(z7);
            SongDeleteRequest songDeleteRequest = (SongDeleteRequest) mutableState15.getValue();
            composerImpl.startReplaceGroup(-625823161);
            Object rememberedValue15 = composerImpl.rememberedValue();
            if (rememberedValue15 == obj2) {
                rememberedValue15 = new MenusKt$$ExternalSyntheticLambda4(mutableState15, 16);
                composerImpl.updateRememberedValue(rememberedValue15);
            }
            Function0 function02 = (Function0) rememberedValue15;
            composerImpl.end(false);
            composerImpl.startReplaceGroup(-625818721);
            PlayerController playerController2 = playerController;
            boolean changedInstance2 = composerImpl.changedInstance(playerController2) | (i3 == 4);
            Object rememberedValue16 = composerImpl.rememberedValue();
            if (changedInstance2 || rememberedValue16 == obj2) {
                onDismiss = function0;
                rememberedValue16 = new QueueViewKt$$ExternalSyntheticLambda8(playerController2, onDismiss, 1);
                composerImpl.updateRememberedValue(rememberedValue16);
            } else {
                onDismiss = function0;
            }
            composerImpl.end(false);
            zaa.DeleteSongDialog(songDeleteRequest, function02, (Function0) rememberedValue16, composerImpl, 48, 0);
            AlbumGroup albumGroup = (AlbumGroup) mutableState3.getValue();
            composerImpl.startReplaceGroup(-625816355);
            if (albumGroup == null) {
                z8 = false;
            } else {
                composerImpl.startReplaceGroup(1848112836);
                Object rememberedValue17 = composerImpl.rememberedValue();
                if (rememberedValue17 == obj2) {
                    rememberedValue17 = new MenusKt$$ExternalSyntheticLambda4(mutableState3, 17);
                    composerImpl.updateRememberedValue(rememberedValue17);
                }
                z8 = false;
                composerImpl.end(false);
                ImageLoaders.AlbumSheet(albumGroup, (Function0) rememberedValue17, composerImpl, 56);
            }
            composerImpl.end(z8);
            Unit unit = Unit.INSTANCE;
            composerImpl.startReplaceGroup(-625809512);
            boolean changedInstance3 = composerImpl.changedInstance(playerController2);
            Object rememberedValue18 = composerImpl.rememberedValue();
            if (changedInstance3 || rememberedValue18 == obj2) {
                mutableState7 = mutableState13;
                rememberedValue18 = new NowPlayingViewKt$NowPlayingScreen$12$1(playerController2, mutableState7, null);
                composerImpl.updateRememberedValue(rememberedValue18);
            } else {
                mutableState7 = mutableState13;
            }
            composerImpl.end(false);
            AnchoredGroupPath.LaunchedEffect(composerImpl, unit, (Function2) rememberedValue18);
            if (((Boolean) mutableState7.getValue()).booleanValue()) {
                String str2 = (String) playerController2.errorMessage$delegate.getValue();
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = str2;
                ButtonRole buttonRole = ButtonRole.cancel;
                composerImpl.startReplaceGroup(-625794776);
                boolean changedInstance4 = composerImpl.changedInstance(playerController2);
                Object rememberedValue19 = composerImpl.rememberedValue();
                if (changedInstance4 || rememberedValue19 == obj2) {
                    rememberedValue19 = new RootViewKt$$ExternalSyntheticLambda4(playerController2, 20);
                    composerImpl.updateRememberedValue(rememberedValue19);
                }
                composerImpl.end(false);
                List listOf = Dimension.listOf(new AlertButton("OK", buttonRole, (Function0) rememberedValue19, 4));
                composerImpl.startReplaceGroup(-625792887);
                Object rememberedValue20 = composerImpl.rememberedValue();
                if (rememberedValue20 == obj2) {
                    rememberedValue20 = new MenusKt$$ExternalSyntheticLambda4(mutableState7, 18);
                    composerImpl.updateRememberedValue(rememberedValue20);
                }
                composerImpl.end(false);
                DialogsKt.ThemedAlert("Playback problem", str3, listOf, (Function0) rememberedValue20, composerImpl, 3078, 0);
            }
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DspEntryKt$$ExternalSyntheticLambda0(onDismiss, i, 3);
        }
    }

    public static final void PlayerTransitionOverlay(PlayerTransition playerTransition, Modifier modifier, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-1829220857);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(playerTransition) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (((i2 | 48) & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            modifier = Modifier.Companion.$$INSTANCE;
            composerImpl.startReplaceGroup(-1283155787);
            boolean changedInstance = composerImpl.changedInstance(playerTransition);
            Object rememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
            if (changedInstance || rememberedValue == neverEqualPolicy) {
                rememberedValue = new PlayerTransitionKt$$ExternalSyntheticLambda1(playerTransition, 0);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            AnchoredGroupPath.DisposableEffect(playerTransition, (Function1) rememberedValue, composerImpl);
            FillElement fillElement = SizeKt.FillWholeMaxSize;
            composerImpl.startReplaceGroup(-1283149767);
            boolean changedInstance2 = composerImpl.changedInstance(playerTransition);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changedInstance2 || rememberedValue2 == neverEqualPolicy) {
                rememberedValue2 = new PlayerTransitionKt$$ExternalSyntheticLambda1(playerTransition, 1);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            Modifier onPlaced = LayoutIdKt.onPlaced(fillElement, (Function1) rememberedValue2);
            composerImpl.startReplaceGroup(-1283147907);
            boolean changedInstance3 = composerImpl.changedInstance(playerTransition);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changedInstance3 || rememberedValue3 == neverEqualPolicy) {
                rememberedValue3 = new PlayerTransitionKt$$ExternalSyntheticLambda1(playerTransition, 2);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            composerImpl.end(false);
            OffsetKt.Spacer(composerImpl, ClipKt.drawBehind(onPlaced, (Function1) rememberedValue3));
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new TagsEntryKt$$ExternalSyntheticLambda0(playerTransition, modifier, i, 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SecondaryRow(Function0 function0, Function0 function02, Function0 function03, ComposerImpl composerImpl, int i) {
        int i2;
        boolean z;
        int i3;
        long Color;
        Modifier m34backgroundbw27NRU;
        long Color2;
        int i4;
        boolean changedInstance;
        Object rememberedValue;
        boolean changedInstance2;
        Object rememberedValue2;
        composerImpl.startRestartGroup(-1581628044);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(function02) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changedInstance(function03) ? 256 : 128;
        }
        int i5 = i2;
        if ((i5 & 147) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            PlayerController player = App.getPlayer();
            AppSettings settings = App.getSettings();
            ThemeManager themeManager = (ThemeManager) composerImpl.consume(SonoraThemeKt.LocalThemeManager);
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            long m698getPlayerAccent0d7_KjU = themeManager.m698getPlayerAccent0d7_KjU();
            long j = theme.textSecondary;
            SynchronizedLazyImpl synchronizedLazyImpl = DspParams.flatBands$delegate;
            if (!settings.getEqEnabled() && !settings.getToneEnabled() && !settings.getReverbEnabled() && !settings.getSpatialEnabled()) {
                double d = 1;
                if (Math.abs(settings.getPlaybackRate() - d) <= 0.001d && Math.abs(settings.getPitchCents()) <= 0.5d && Math.abs(settings.getStereoWidth() - d) <= 0.01d && Math.abs(settings.getBalance()) <= 0.01d && !settings.getMonoDownmix() && Math.abs(settings.getMasterPreampDB()) <= 0.01d) {
                    z = false;
                    boolean booleanValue = ((Boolean) player.sleepTimer.isActive$delegate.getValue()).booleanValue();
                    BiasAlignment biasAlignment = Alignment.Companion.Center;
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                    i3 = composerImpl.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, companion);
                    ComposeUiNode.Companion.getClass();
                    Function0 function04 = ComposeUiNode.Companion.Constructor;
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.useNode();
                    } else {
                        composerImpl.createNode(function04);
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
                    AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$12);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (!composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i3))) {
                        Scale$$ExternalSyntheticOutline0.m(i3, composerImpl, i3, composeUiNode$Companion$SetModifier$13);
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetModifier;
                    AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, composeUiNode$Companion$SetModifier$14);
                    Modifier matchParentSize = BoxScopeInstance.INSTANCE.matchParentSize();
                    if (settings.getGlassControls()) {
                        Color = ColorKt.Color(Color.m319getRedimpl(r11), Color.m318getGreenimpl(r11), Color.m316getBlueimpl(r11), 0.55f, Color.m317getColorSpaceimpl(theme.surface));
                        m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(companion, Color, RoundedCornerShapeKt.CircleShape);
                    } else {
                        m34backgroundbw27NRU = DurationKt.glassPanel(companion, theme, RoundedCornerShapeKt.CircleShape);
                    }
                    Color2 = ColorKt.Color(Color.m319getRedimpl(r12), Color.m318getGreenimpl(r12), Color.m316getBlueimpl(r12), 0.5f, Color.m317getColorSpaceimpl(theme.separator));
                    BoxKt.Box(ImageKt.m35borderxT4_qwU(matchParentSize.then(m34backgroundbw27NRU), (float) 0.5d, Color2, RoundedCornerShapeKt.CircleShape), composerImpl, 0);
                    Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(companion, 20, 10);
                    Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(new Arrangement.SpacedAligned(26), Alignment.Companion.CenterVertically, composerImpl, 54);
                    i4 = composerImpl.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
                    Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, m91paddingVpY3zN4);
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.useNode();
                    } else {
                        composerImpl.createNode(function04);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$12);
                    if (!composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i4))) {
                        Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$13);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, composeUiNode$Companion$SetModifier$14);
                    float f = 23;
                    String str = "Back " + String.format("%.0f", Arrays.copyOf(new Object[]{Double.valueOf(settings.getSeekStepSeconds())}, 1)) + " seconds";
                    composerImpl.startReplaceGroup(-1213604237);
                    changedInstance = composerImpl.changedInstance(player);
                    rememberedValue = composerImpl.rememberedValue();
                    Object obj = Composer$Companion.Empty;
                    if (!changedInstance || rememberedValue == obj) {
                        rememberedValue = new RootViewKt$$ExternalSyntheticLambda4(player, 26);
                        composerImpl.updateRememberedValue(rememberedValue);
                    }
                    composerImpl.end(false);
                    Contexts.m664PlayerIconButtonMVUSPp8("gobackward", f, j, null, 0.0f, str, (Function0) rememberedValue, composerImpl, 54, 24);
                    Contexts.m664PlayerIconButtonMVUSPp8("slider.horizontal.3", f, !z ? m698getPlayerAccent0d7_KjU : j, null, 0.0f, "Equalizer & DSP", function0, composerImpl, ((i5 << 18) & 3670016) | 196662, 24);
                    Contexts.m664PlayerIconButtonMVUSPp8(!booleanValue ? "moon.zzz.fill" : "moon.zzz", f, !booleanValue ? m698getPlayerAccent0d7_KjU : j, null, 0.0f, "Sleep Timer", function02, composerImpl, ((i5 << 15) & 3670016) | 196656, 24);
                    Contexts.m664PlayerIconButtonMVUSPp8("list.bullet", f, j, null, 0.0f, "Play Queue", function03, composerImpl, ((i5 << 12) & 3670016) | 196662, 24);
                    String str2 = "Forward " + String.format("%.0f", Arrays.copyOf(new Object[]{Double.valueOf(settings.getSeekStepSeconds())}, 1)) + " seconds";
                    composerImpl.startReplaceGroup(-1213576334);
                    changedInstance2 = composerImpl.changedInstance(player);
                    rememberedValue2 = composerImpl.rememberedValue();
                    if (!changedInstance2 || rememberedValue2 == obj) {
                        rememberedValue2 = new RootViewKt$$ExternalSyntheticLambda4(player, 27);
                        composerImpl.updateRememberedValue(rememberedValue2);
                    }
                    composerImpl.end(false);
                    Contexts.m664PlayerIconButtonMVUSPp8("goforward", f, j, null, 0.0f, str2, (Function0) rememberedValue2, composerImpl, 54, 24);
                    composerImpl.end(true);
                    composerImpl.end(true);
                }
            }
            z = true;
            boolean booleanValue2 = ((Boolean) player.sleepTimer.isActive$delegate.getValue()).booleanValue();
            BiasAlignment biasAlignment2 = Alignment.Companion.Center;
            Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
            MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment2, false);
            i3 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl, companion2);
            ComposeUiNode.Companion.getClass();
            Function0 function042 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15 = ComposeUiNode.Companion.SetMeasurePolicy;
            AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy2, composeUiNode$Companion$SetModifier$15);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$122 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$122);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$132 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (!composerImpl.inserting) {
            }
            Scale$$ExternalSyntheticOutline0.m(i3, composerImpl, i3, composeUiNode$Companion$SetModifier$132);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$142 = ComposeUiNode.Companion.SetModifier;
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier3, composeUiNode$Companion$SetModifier$142);
            Modifier matchParentSize2 = BoxScopeInstance.INSTANCE.matchParentSize();
            if (settings.getGlassControls()) {
            }
            Color2 = ColorKt.Color(Color.m319getRedimpl(r12), Color.m318getGreenimpl(r12), Color.m316getBlueimpl(r12), 0.5f, Color.m317getColorSpaceimpl(theme.separator));
            BoxKt.Box(ImageKt.m35borderxT4_qwU(matchParentSize2.then(m34backgroundbw27NRU), (float) 0.5d, Color2, RoundedCornerShapeKt.CircleShape), composerImpl, 0);
            Modifier m91paddingVpY3zN42 = OffsetKt.m91paddingVpY3zN4(companion2, 20, 10);
            Arrangement$End$1 arrangement$End$12 = Arrangement.Start;
            RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(new Arrangement.SpacedAligned(26), Alignment.Companion.CenterVertically, composerImpl, 54);
            i4 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope22 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier22 = Actual_jvmKt.materializeModifier(composerImpl, m91paddingVpY3zN42);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
            }
            AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$15);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope22, composeUiNode$Companion$SetModifier$122);
            if (!composerImpl.inserting) {
            }
            Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$132);
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier22, composeUiNode$Companion$SetModifier$142);
            float f2 = 23;
            String str3 = "Back " + String.format("%.0f", Arrays.copyOf(new Object[]{Double.valueOf(settings.getSeekStepSeconds())}, 1)) + " seconds";
            composerImpl.startReplaceGroup(-1213604237);
            changedInstance = composerImpl.changedInstance(player);
            rememberedValue = composerImpl.rememberedValue();
            Object obj2 = Composer$Companion.Empty;
            if (!changedInstance) {
            }
            rememberedValue = new RootViewKt$$ExternalSyntheticLambda4(player, 26);
            composerImpl.updateRememberedValue(rememberedValue);
            composerImpl.end(false);
            Contexts.m664PlayerIconButtonMVUSPp8("gobackward", f2, j, null, 0.0f, str3, (Function0) rememberedValue, composerImpl, 54, 24);
            Contexts.m664PlayerIconButtonMVUSPp8("slider.horizontal.3", f2, !z ? m698getPlayerAccent0d7_KjU : j, null, 0.0f, "Equalizer & DSP", function0, composerImpl, ((i5 << 18) & 3670016) | 196662, 24);
            Contexts.m664PlayerIconButtonMVUSPp8(!booleanValue2 ? "moon.zzz.fill" : "moon.zzz", f2, !booleanValue2 ? m698getPlayerAccent0d7_KjU : j, null, 0.0f, "Sleep Timer", function02, composerImpl, ((i5 << 15) & 3670016) | 196656, 24);
            Contexts.m664PlayerIconButtonMVUSPp8("list.bullet", f2, j, null, 0.0f, "Play Queue", function03, composerImpl, ((i5 << 12) & 3670016) | 196662, 24);
            String str22 = "Forward " + String.format("%.0f", Arrays.copyOf(new Object[]{Double.valueOf(settings.getSeekStepSeconds())}, 1)) + " seconds";
            composerImpl.startReplaceGroup(-1213576334);
            changedInstance2 = composerImpl.changedInstance(player);
            rememberedValue2 = composerImpl.rememberedValue();
            if (!changedInstance2) {
            }
            rememberedValue2 = new RootViewKt$$ExternalSyntheticLambda4(player, 27);
            composerImpl.updateRememberedValue(rememberedValue2);
            composerImpl.end(false);
            Contexts.m664PlayerIconButtonMVUSPp8("goforward", f2, j, null, 0.0f, str22, (Function0) rememberedValue2, composerImpl, 54, 24);
            composerImpl.end(true);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MenusKt$$ExternalSyntheticLambda2(function0, function02, function03, i);
        }
    }

    /* renamed from: ShrinkToFitText-fWhpE4E, reason: not valid java name */
    public static final void m659ShrinkToFitTextfWhpE4E(String str, FontWeight fontWeight, long j, float f, ComposerImpl composerImpl, int i) {
        int i2;
        float f2;
        composerImpl.startRestartGroup(-351929928);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(22.0f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(fontWeight) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changed(j) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImpl.changed(2) ? 16384 : 8192;
        }
        int i3 = i2 | 196608;
        if ((74899 & i3) == 74898 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            f2 = f;
        } else {
            composerImpl.startReplaceGroup(1734751193);
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (z || rememberedValue == obj) {
                rememberedValue = AnchoredGroupPath.mutableFloatStateOf(1.0f);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            final ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = (ParcelableSnapshotMutableFloatState) rememberedValue;
            composerImpl.end(false);
            composerImpl.startReplaceGroup(1734755991);
            boolean z2 = i4 == 4;
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (z2 || rememberedValue2 == obj) {
                rememberedValue2 = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, NeverEqualPolicy.INSTANCE$3);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            final MutableState mutableState = (MutableState) rememberedValue2;
            composerImpl.end(false);
            int i5 = i3 >> 3;
            TextStyle system = ImageLoaders.system(Float.valueOf(parcelableSnapshotMutableFloatState.getFloatValue() * 22.0f), fontWeight, false, composerImpl, 4);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            composerImpl.startReplaceGroup(1734773677);
            boolean changed = composerImpl.changed(mutableState);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changed || rememberedValue3 == obj) {
                rememberedValue3 = new DialogsKt$$ExternalSyntheticLambda11(mutableState, 12);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            composerImpl.end(false);
            Modifier drawWithContent = ClipKt.drawWithContent(companion, (Function1) rememberedValue3);
            TextAlign textAlign = new TextAlign(3);
            composerImpl.startReplaceGroup(1734764952);
            boolean changed2 = ((i3 & 458752) == 131072) | composerImpl.changed(parcelableSnapshotMutableFloatState) | composerImpl.changed(mutableState);
            Object rememberedValue4 = composerImpl.rememberedValue();
            final float f3 = 0.7f;
            if (changed2 || rememberedValue4 == obj) {
                rememberedValue4 = new Function1() { // from class: com.sonora.player.ui.player.NowPlayingViewKt$$ExternalSyntheticLambda68
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        TextLayoutResult result = (TextLayoutResult) obj2;
                        Intrinsics.checkNotNullParameter(result, "result");
                        if (result.getHasVisualOverflow()) {
                            ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState2 = parcelableSnapshotMutableFloatState;
                            float floatValue = parcelableSnapshotMutableFloatState2.getFloatValue();
                            float f4 = f3;
                            if (floatValue > 0.001f + f4) {
                                parcelableSnapshotMutableFloatState2.setFloatValue(Math.max(f4, parcelableSnapshotMutableFloatState2.getFloatValue() - 0.06f));
                                return Unit.INSTANCE;
                            }
                        }
                        mutableState.setValue(Boolean.TRUE);
                        return Unit.INSTANCE;
                    }
                };
                composerImpl.updateRememberedValue(rememberedValue4);
            }
            composerImpl.end(false);
            TextKt.m227Text4IGK_g(str, drawWithContent, j, 0L, null, null, null, 0L, null, textAlign, 0L, 2, false, 2, 0, (Function1) rememberedValue4, system, composerImpl, i4 | (i5 & 896), (i5 & 7168) | 48, 22008);
            f2 = 0.7f;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new ListsKt$$ExternalSyntheticLambda11(str, fontWeight, j, f2, i);
        }
    }

    /* renamed from: SpectrumOverlay-ziNgDLE, reason: not valid java name */
    public static final void m660SpectrumOverlayziNgDLE(final float f, ComposerImpl composerImpl, final int i) {
        int i2;
        long Color;
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
        composerImpl.startRestartGroup(677610372);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(boxScopeInstance) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(f) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            PlayerController player = App.getPlayer();
            AppSettings settings = App.getSettings();
            ThemeManager themeManager = (ThemeManager) composerImpl.consume(SonoraThemeKt.LocalThemeManager);
            Unit unit = Unit.INSTANCE;
            composerImpl.startReplaceGroup(1163211422);
            boolean changedInstance = composerImpl.changedInstance(player);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (changedInstance || rememberedValue == obj) {
                rememberedValue = new PlayerController$$ExternalSyntheticLambda0(player, 13);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            AnchoredGroupPath.DisposableEffect(unit, (Function1) rememberedValue, composerImpl);
            composerImpl.startReplaceGroup(1163218572);
            boolean changedInstance2 = composerImpl.changedInstance(player);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changedInstance2 || rememberedValue2 == obj) {
                rememberedValue2 = new SeekSectionKt$$ExternalSyntheticLambda8(player, 1);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            Modifier m97height3ABfNKs = SizeKt.m97height3ABfNKs(OffsetKt.m92paddingVpY3zN4$default(OffsetKt.m94paddingqDBjuR0$default(boxScopeInstance.align(Modifier.Companion.$$INSTANCE, Alignment.Companion.BottomCenter), 0.0f, 0.0f, 0.0f, f * 0.06f, 7), 0.08f * f, 0.0f, 2).then(SizeKt.FillWholeMaxWidth), 0.16f * f);
            VisualizerStyle visualizerStyle = (VisualizerStyle) settings.visualizerStyle$delegate.getValue(AppSettings.$$delegatedProperties[97]);
            Color = ColorKt.Color(Color.m319getRedimpl(r5), Color.m318getGreenimpl(r5), Color.m316getBlueimpl(r5), 0.85f, Color.m317getColorSpaceimpl(themeManager.m698getPlayerAccent0d7_KjU()));
            zaa.m671SpectrumViewww6aTOc((Function0) rememberedValue2, m97height3ABfNKs, visualizerStyle, Color, composerImpl, 0);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.player.NowPlayingViewKt$$ExternalSyntheticLambda53
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    Bitmaps.m660SpectrumOverlayziNgDLE(f, (ComposerImpl) obj2, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0153 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0161 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0082  */
    /* renamed from: ThemedScaffold-FItCLgY, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m661ThemedScaffoldFItCLgY(final String str, Modifier modifier, boolean z, Function0 function0, Function2 function2, Function2 function22, Function3 function3, Function3 function32, long j, final ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, final int i, final int i2) {
        int i3;
        final boolean z2;
        int i4;
        Function2 function23;
        int i5;
        Function2 function24;
        int i6;
        Function3 function33;
        int i7;
        Function3 function34;
        Function0 function02;
        boolean z3;
        Modifier modifier2;
        Function3 function35;
        Function2 function25;
        Function2 function26;
        long j2;
        final boolean z4;
        final Request.Builder builder;
        final Modifier modifier3;
        final Function0 function03;
        final Function2 function27;
        final Function2 function28;
        final Function3 function36;
        final Function3 function37;
        final long j3;
        RecomposeScopeImpl endRestartGroup;
        composerImpl.startRestartGroup(-516076261);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i8 = i3 | 48;
        int i9 = 4 & i2;
        if (i9 != 0) {
            i8 = i3 | 432;
        } else if ((i & 384) == 0) {
            z2 = z;
            i8 |= composerImpl.changed(z2) ? 256 : 128;
            if ((i & 3072) == 0) {
                i8 |= 1024;
            }
            i4 = i2 & 16;
            if (i4 == 0) {
                i8 |= 24576;
            } else if ((i & 24576) == 0) {
                function23 = function2;
                i8 |= composerImpl.changedInstance(function23) ? 16384 : 8192;
                i5 = i2 & 32;
                if (i5 != 0) {
                    i8 |= 196608;
                } else if ((196608 & i) == 0) {
                    function24 = function22;
                    i8 |= composerImpl.changedInstance(function24) ? 131072 : 65536;
                    i6 = i2 & 64;
                    if (i6 == 0) {
                        i8 |= 1572864;
                    } else if ((1572864 & i) == 0) {
                        function33 = function3;
                        i8 |= composerImpl.changedInstance(function33) ? 1048576 : 524288;
                        i7 = 128 & i2;
                        if (i7 != 0) {
                            i8 |= 12582912;
                        } else if ((12582912 & i) == 0) {
                            function34 = function32;
                            i8 |= composerImpl.changedInstance(function34) ? 8388608 : 4194304;
                            if ((i & 100663296) == 0) {
                                i8 |= 33554432;
                            }
                            if ((i & 805306368) == 0) {
                                i8 |= composerImpl.changedInstance(composableLambdaImpl) ? 536870912 : 268435456;
                            }
                            if ((i8 & 306783379) == 306783378 || !composerImpl.getSkipping()) {
                                composerImpl.startDefaults();
                                if ((i & 1) != 0 || composerImpl.getDefaultsInvalid()) {
                                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                    if (i9 != 0) {
                                        z2 = false;
                                    }
                                    Function0 function04 = (Function0) composerImpl.consume(SonoraThemeKt.LocalBackAction);
                                    if (i4 != 0) {
                                        function23 = null;
                                    }
                                    if (i5 != 0) {
                                        function24 = null;
                                    }
                                    Function3 function38 = i6 == 0 ? ComposableSingletons$ScaffoldKt.f29lambda1 : function33;
                                    if (i7 != 0) {
                                        function34 = null;
                                    }
                                    function02 = function04;
                                    z3 = z2;
                                    modifier2 = companion;
                                    function35 = function38;
                                    function25 = function23;
                                    function26 = function24;
                                    j2 = ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).background;
                                } else {
                                    composerImpl.skipToGroupEnd();
                                    modifier2 = modifier;
                                    function02 = function0;
                                    j2 = j;
                                    z3 = z2;
                                    function25 = function23;
                                    function26 = function24;
                                    function35 = function33;
                                }
                                final Function3 function39 = function34;
                                composerImpl.endDefaults();
                                Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                                z4 = str == null || function26 != null;
                                composerImpl.startReplaceGroup(-1331659854);
                                if (z4 || !z3) {
                                    builder = null;
                                } else {
                                    float f = TopAppBarDefaults.TopAppBarExpandedHeight;
                                    CubicBezierEasing cubicBezierEasing = AppBarKt.TopTitleAlphaEasing;
                                    Object[] objArr = new Object[0];
                                    LoaderManagerImpl loaderManagerImpl = TopAppBarState.Saver;
                                    final float f2 = -3.4028235E38f;
                                    final float f3 = 0.0f;
                                    boolean changed = composerImpl.changed(-3.4028235E38f) | composerImpl.changed(0.0f) | composerImpl.changed(0.0f);
                                    Object rememberedValue = composerImpl.rememberedValue();
                                    if (changed || rememberedValue == Composer$Companion.Empty) {
                                        rememberedValue = new Function0() { // from class: androidx.compose.material3.AppBarKt$rememberTopAppBarState$1$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(0);
                                            }

                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return new TopAppBarState(f2, f3, f3);
                                            }
                                        };
                                        composerImpl.updateRememberedValue(rememberedValue);
                                    }
                                    TopAppBarState topAppBarState = (TopAppBarState) MathHelpersKt.rememberSaveable(objArr, loaderManagerImpl, (Function0) rememberedValue, composerImpl, 0, 4);
                                    ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ShapesKt$LocalShapes$1.INSTANCE$12;
                                    SpringSpec spring$default = AnimatableKt.spring$default(0.0f, 400.0f, null, 5);
                                    DecayAnimationSpecImpl rememberSplineBasedDecay = SplineBasedFloatDecayAnimationSpec_androidKt.rememberSplineBasedDecay(composerImpl);
                                    Request.Builder builder2 = new Request.Builder();
                                    builder2.url = topAppBarState;
                                    builder2.method = spring$default;
                                    builder2.headers = rememberSplineBasedDecay;
                                    builder2.body = shapesKt$LocalShapes$1;
                                    builder2.tags = new ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1(builder2);
                                    builder = builder2;
                                }
                                composerImpl.end(false);
                                ProvidedValue defaultProvidedValue$runtime_release = ContentColorKt.LocalContentColor.defaultProvidedValue$runtime_release(new Color(theme.textPrimary));
                                final Modifier modifier4 = modifier2;
                                final long j4 = j2;
                                final boolean z5 = z3;
                                final Function0 function05 = function02;
                                final Function2 function29 = function25;
                                final Function2 function210 = function26;
                                final Function3 function310 = function35;
                                AnchoredGroupPath.CompositionLocalProvider(defaultProvidedValue$runtime_release, ThreadMap_jvmKt.rememberComposableLambda(-1549836197, new Function2() { // from class: com.sonora.player.ui.common.ScaffoldKt$ThemedScaffold$1
                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX WARN: Type inference failed for: r13v1 */
                                    /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
                                    /* JADX WARN: Type inference failed for: r13v7 */
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        ColumnScopeInstance columnScopeInstance;
                                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1;
                                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12;
                                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13;
                                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14;
                                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1;
                                        Modifier.Companion companion2;
                                        ?? r13;
                                        ColumnScopeInstance columnScopeInstance2;
                                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15;
                                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12;
                                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$16;
                                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$17;
                                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$18;
                                        ComposerImpl composerImpl2 = (ComposerImpl) obj;
                                        if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                                            composerImpl2.skipToGroupEnd();
                                        } else {
                                            Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(Modifier.this.then(SizeKt.FillWholeMaxSize), j4, ColorKt.RectangleShape);
                                            Modifier.Companion companion3 = Modifier.Companion.$$INSTANCE;
                                            Request.Builder builder3 = builder;
                                            Modifier then = m34backgroundbw27NRU.then(builder3 != null ? companion3.then(new NestedScrollElement((ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1) builder3.tags, null)) : companion3);
                                            Arrangement$Top$1 arrangement$Top$1 = Arrangement.Top;
                                            BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
                                            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement$Top$1, horizontal, composerImpl2, 0);
                                            int i10 = composerImpl2.compoundKeyHash;
                                            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
                                            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl2, then);
                                            ComposeUiNode.Companion.getClass();
                                            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$13 = ComposeUiNode.Companion.Constructor;
                                            composerImpl2.startReusableNode();
                                            if (composerImpl2.inserting) {
                                                composerImpl2.createNode(layoutNode$Companion$Constructor$13);
                                            } else {
                                                composerImpl2.useNode();
                                            }
                                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$19 = ComposeUiNode.Companion.SetMeasurePolicy;
                                            AnchoredGroupPath.m237setimpl(composerImpl2, columnMeasurePolicy, composeUiNode$Companion$SetModifier$19);
                                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$110 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                                            AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$110);
                                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$111 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                            if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i10))) {
                                                Scale$$ExternalSyntheticOutline0.m(i10, composerImpl2, i10, composeUiNode$Companion$SetModifier$111);
                                            }
                                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$112 = ComposeUiNode.Companion.SetModifier;
                                            AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier, composeUiNode$Companion$SetModifier$112);
                                            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                                            if (z4) {
                                                composerImpl2.startReplaceGroup(1784833956);
                                                String str2 = str;
                                                if (str2 == null) {
                                                    str2 = "";
                                                }
                                                columnScopeInstance = columnScopeInstance3;
                                                companion2 = companion3;
                                                composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$111;
                                                composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$19;
                                                composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$112;
                                                composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$110;
                                                layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$13;
                                                r13 = 0;
                                                Bitmaps.m662TopBarImplRFMEUTM(str2, z5, function05, function29, function210, function310, j4, builder, composerImpl2, 0);
                                                composerImpl2.end(false);
                                            } else {
                                                columnScopeInstance = columnScopeInstance3;
                                                composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$112;
                                                composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$110;
                                                composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$111;
                                                composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$19;
                                                layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$13;
                                                companion2 = companion3;
                                                r13 = 0;
                                                composerImpl2.startReplaceGroup(1784982477);
                                                FillElement fillElement = SizeKt.FillWholeMaxWidth;
                                                WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
                                                BoxKt.Box(WindowInsetsPaddingKt.windowInsetsPadding(fillElement, new LimitInsets(Arrangement$End$1.current(composerImpl2).safeDrawing, 16)), composerImpl2, 0);
                                                composerImpl2.end(false);
                                            }
                                            composerImpl2.startReplaceGroup(1304512835);
                                            int i11 = OffsetKt.Horizontal;
                                            Function3 function311 = function39;
                                            if (function311 != null) {
                                                FillElement fillElement2 = SizeKt.FillWholeMaxWidth;
                                                WeakHashMap weakHashMap2 = WindowInsetsHolder.viewMap;
                                                Modifier windowInsetsPadding = WindowInsetsPaddingKt.windowInsetsPadding(fillElement2, new LimitInsets(Arrangement$End$1.current(composerImpl2).safeDrawing, i11));
                                                ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement$Top$1, horizontal, composerImpl2, r13);
                                                int i12 = composerImpl2.compoundKeyHash;
                                                PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl2.currentCompositionLocalScope();
                                                Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl2, windowInsetsPadding);
                                                composerImpl2.startReusableNode();
                                                if (composerImpl2.inserting) {
                                                    layoutNode$Companion$Constructor$12 = layoutNode$Companion$Constructor$1;
                                                    composerImpl2.createNode(layoutNode$Companion$Constructor$12);
                                                } else {
                                                    layoutNode$Companion$Constructor$12 = layoutNode$Companion$Constructor$1;
                                                    composerImpl2.useNode();
                                                }
                                                composeUiNode$Companion$SetModifier$17 = composeUiNode$Companion$SetModifier$14;
                                                AnchoredGroupPath.m237setimpl(composerImpl2, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$17);
                                                composeUiNode$Companion$SetModifier$18 = composeUiNode$Companion$SetModifier$12;
                                                AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$18);
                                                if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i12))) {
                                                    composeUiNode$Companion$SetModifier$16 = composeUiNode$Companion$SetModifier$13;
                                                    Scale$$ExternalSyntheticOutline0.m(i12, composerImpl2, i12, composeUiNode$Companion$SetModifier$16);
                                                    composeUiNode$Companion$SetModifier$15 = composeUiNode$Companion$SetModifier$1;
                                                } else {
                                                    composeUiNode$Companion$SetModifier$15 = composeUiNode$Companion$SetModifier$1;
                                                    composeUiNode$Companion$SetModifier$16 = composeUiNode$Companion$SetModifier$13;
                                                }
                                                AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier2, composeUiNode$Companion$SetModifier$15);
                                                columnScopeInstance2 = columnScopeInstance;
                                                function311.invoke(columnScopeInstance2, composerImpl2, 6);
                                                composerImpl2.end(true);
                                            } else {
                                                columnScopeInstance2 = columnScopeInstance;
                                                composeUiNode$Companion$SetModifier$15 = composeUiNode$Companion$SetModifier$1;
                                                layoutNode$Companion$Constructor$12 = layoutNode$Companion$Constructor$1;
                                                composeUiNode$Companion$SetModifier$16 = composeUiNode$Companion$SetModifier$13;
                                                composeUiNode$Companion$SetModifier$17 = composeUiNode$Companion$SetModifier$14;
                                                composeUiNode$Companion$SetModifier$18 = composeUiNode$Companion$SetModifier$12;
                                            }
                                            composerImpl2.end(r13);
                                            Modifier then2 = columnScopeInstance2.weight(companion2, true).then(SizeKt.FillWholeMaxWidth);
                                            WeakHashMap weakHashMap3 = WindowInsetsHolder.viewMap;
                                            Modifier windowInsetsPadding2 = WindowInsetsPaddingKt.windowInsetsPadding(then2, new LimitInsets(Arrangement$End$1.current(composerImpl2).safeDrawing, i11 | 32));
                                            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, r13);
                                            int i13 = composerImpl2.compoundKeyHash;
                                            PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl2.currentCompositionLocalScope();
                                            Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl2, windowInsetsPadding2);
                                            composerImpl2.startReusableNode();
                                            if (composerImpl2.inserting) {
                                                composerImpl2.createNode(layoutNode$Companion$Constructor$12);
                                            } else {
                                                composerImpl2.useNode();
                                            }
                                            AnchoredGroupPath.m237setimpl(composerImpl2, maybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$17);
                                            AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$18);
                                            if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i13))) {
                                                Scale$$ExternalSyntheticOutline0.m(i13, composerImpl2, i13, composeUiNode$Companion$SetModifier$16);
                                            }
                                            AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier3, composeUiNode$Companion$SetModifier$15);
                                            composableLambdaImpl.invoke(BoxScopeInstance.INSTANCE, (Object) composerImpl2, (Object) 6);
                                            composerImpl2.end(true);
                                            composerImpl2.end(true);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }, composerImpl), composerImpl, 56);
                                modifier3 = modifier2;
                                z2 = z3;
                                function03 = function02;
                                function27 = function25;
                                function28 = function26;
                                function36 = function35;
                                function37 = function39;
                                j3 = j2;
                            } else {
                                composerImpl.skipToGroupEnd();
                                modifier3 = modifier;
                                function03 = function0;
                                function27 = function23;
                                function28 = function24;
                                function36 = function33;
                                function37 = function34;
                                j3 = j;
                            }
                            endRestartGroup = composerImpl.endRestartGroup();
                            if (endRestartGroup == null) {
                                endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.common.ScaffoldKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                                        ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImpl;
                                        int i10 = i2;
                                        Bitmaps.m661ThemedScaffoldFItCLgY(str, modifier3, z2, function03, function27, function28, function36, function37, j3, composableLambdaImpl2, (ComposerImpl) obj, updateChangedFlags, i10);
                                        return Unit.INSTANCE;
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        function34 = function32;
                        if ((i & 100663296) == 0) {
                        }
                        if ((i & 805306368) == 0) {
                        }
                        if ((i8 & 306783379) == 306783378) {
                        }
                        composerImpl.startDefaults();
                        if ((i & 1) != 0) {
                        }
                        Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                        if (i9 != 0) {
                        }
                        Function0 function042 = (Function0) composerImpl.consume(SonoraThemeKt.LocalBackAction);
                        if (i4 != 0) {
                        }
                        if (i5 != 0) {
                        }
                        if (i6 == 0) {
                        }
                        if (i7 != 0) {
                        }
                        function02 = function042;
                        z3 = z2;
                        modifier2 = companion2;
                        function35 = function38;
                        function25 = function23;
                        function26 = function24;
                        j2 = ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).background;
                        final Function3 function392 = function34;
                        composerImpl.endDefaults();
                        Theme theme2 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                        if (str == null) {
                        }
                        composerImpl.startReplaceGroup(-1331659854);
                        if (z4) {
                        }
                        builder = null;
                        composerImpl.end(false);
                        ProvidedValue defaultProvidedValue$runtime_release2 = ContentColorKt.LocalContentColor.defaultProvidedValue$runtime_release(new Color(theme2.textPrimary));
                        final Modifier modifier42 = modifier2;
                        final long j42 = j2;
                        final boolean z52 = z3;
                        final Function0 function052 = function02;
                        final Function2 function292 = function25;
                        final Function2 function2102 = function26;
                        final Function3 function3102 = function35;
                        AnchoredGroupPath.CompositionLocalProvider(defaultProvidedValue$runtime_release2, ThreadMap_jvmKt.rememberComposableLambda(-1549836197, new Function2() { // from class: com.sonora.player.ui.common.ScaffoldKt$ThemedScaffold$1
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r13v1 */
                            /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
                            /* JADX WARN: Type inference failed for: r13v7 */
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ColumnScopeInstance columnScopeInstance;
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1;
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12;
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13;
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14;
                                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1;
                                Modifier.Companion companion22;
                                ?? r13;
                                ColumnScopeInstance columnScopeInstance2;
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15;
                                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12;
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$16;
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$17;
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$18;
                                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                                    composerImpl2.skipToGroupEnd();
                                } else {
                                    Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(Modifier.this.then(SizeKt.FillWholeMaxSize), j42, ColorKt.RectangleShape);
                                    Modifier.Companion companion3 = Modifier.Companion.$$INSTANCE;
                                    Request.Builder builder3 = builder;
                                    Modifier then = m34backgroundbw27NRU.then(builder3 != null ? companion3.then(new NestedScrollElement((ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1) builder3.tags, null)) : companion3);
                                    Arrangement$Top$1 arrangement$Top$1 = Arrangement.Top;
                                    BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
                                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement$Top$1, horizontal, composerImpl2, 0);
                                    int i10 = composerImpl2.compoundKeyHash;
                                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
                                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl2, then);
                                    ComposeUiNode.Companion.getClass();
                                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$13 = ComposeUiNode.Companion.Constructor;
                                    composerImpl2.startReusableNode();
                                    if (composerImpl2.inserting) {
                                        composerImpl2.createNode(layoutNode$Companion$Constructor$13);
                                    } else {
                                        composerImpl2.useNode();
                                    }
                                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$19 = ComposeUiNode.Companion.SetMeasurePolicy;
                                    AnchoredGroupPath.m237setimpl(composerImpl2, columnMeasurePolicy, composeUiNode$Companion$SetModifier$19);
                                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$110 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                                    AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$110);
                                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$111 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                    if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i10))) {
                                        Scale$$ExternalSyntheticOutline0.m(i10, composerImpl2, i10, composeUiNode$Companion$SetModifier$111);
                                    }
                                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$112 = ComposeUiNode.Companion.SetModifier;
                                    AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier, composeUiNode$Companion$SetModifier$112);
                                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                                    if (z4) {
                                        composerImpl2.startReplaceGroup(1784833956);
                                        String str2 = str;
                                        if (str2 == null) {
                                            str2 = "";
                                        }
                                        columnScopeInstance = columnScopeInstance3;
                                        companion22 = companion3;
                                        composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$111;
                                        composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$19;
                                        composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$112;
                                        composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$110;
                                        layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$13;
                                        r13 = 0;
                                        Bitmaps.m662TopBarImplRFMEUTM(str2, z52, function052, function292, function2102, function3102, j42, builder, composerImpl2, 0);
                                        composerImpl2.end(false);
                                    } else {
                                        columnScopeInstance = columnScopeInstance3;
                                        composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$112;
                                        composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$110;
                                        composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$111;
                                        composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$19;
                                        layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$13;
                                        companion22 = companion3;
                                        r13 = 0;
                                        composerImpl2.startReplaceGroup(1784982477);
                                        FillElement fillElement = SizeKt.FillWholeMaxWidth;
                                        WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
                                        BoxKt.Box(WindowInsetsPaddingKt.windowInsetsPadding(fillElement, new LimitInsets(Arrangement$End$1.current(composerImpl2).safeDrawing, 16)), composerImpl2, 0);
                                        composerImpl2.end(false);
                                    }
                                    composerImpl2.startReplaceGroup(1304512835);
                                    int i11 = OffsetKt.Horizontal;
                                    Function3 function311 = function392;
                                    if (function311 != null) {
                                        FillElement fillElement2 = SizeKt.FillWholeMaxWidth;
                                        WeakHashMap weakHashMap2 = WindowInsetsHolder.viewMap;
                                        Modifier windowInsetsPadding = WindowInsetsPaddingKt.windowInsetsPadding(fillElement2, new LimitInsets(Arrangement$End$1.current(composerImpl2).safeDrawing, i11));
                                        ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement$Top$1, horizontal, composerImpl2, r13);
                                        int i12 = composerImpl2.compoundKeyHash;
                                        PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl2.currentCompositionLocalScope();
                                        Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl2, windowInsetsPadding);
                                        composerImpl2.startReusableNode();
                                        if (composerImpl2.inserting) {
                                            layoutNode$Companion$Constructor$12 = layoutNode$Companion$Constructor$1;
                                            composerImpl2.createNode(layoutNode$Companion$Constructor$12);
                                        } else {
                                            layoutNode$Companion$Constructor$12 = layoutNode$Companion$Constructor$1;
                                            composerImpl2.useNode();
                                        }
                                        composeUiNode$Companion$SetModifier$17 = composeUiNode$Companion$SetModifier$14;
                                        AnchoredGroupPath.m237setimpl(composerImpl2, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$17);
                                        composeUiNode$Companion$SetModifier$18 = composeUiNode$Companion$SetModifier$12;
                                        AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$18);
                                        if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i12))) {
                                            composeUiNode$Companion$SetModifier$16 = composeUiNode$Companion$SetModifier$13;
                                            Scale$$ExternalSyntheticOutline0.m(i12, composerImpl2, i12, composeUiNode$Companion$SetModifier$16);
                                            composeUiNode$Companion$SetModifier$15 = composeUiNode$Companion$SetModifier$1;
                                        } else {
                                            composeUiNode$Companion$SetModifier$15 = composeUiNode$Companion$SetModifier$1;
                                            composeUiNode$Companion$SetModifier$16 = composeUiNode$Companion$SetModifier$13;
                                        }
                                        AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier2, composeUiNode$Companion$SetModifier$15);
                                        columnScopeInstance2 = columnScopeInstance;
                                        function311.invoke(columnScopeInstance2, composerImpl2, 6);
                                        composerImpl2.end(true);
                                    } else {
                                        columnScopeInstance2 = columnScopeInstance;
                                        composeUiNode$Companion$SetModifier$15 = composeUiNode$Companion$SetModifier$1;
                                        layoutNode$Companion$Constructor$12 = layoutNode$Companion$Constructor$1;
                                        composeUiNode$Companion$SetModifier$16 = composeUiNode$Companion$SetModifier$13;
                                        composeUiNode$Companion$SetModifier$17 = composeUiNode$Companion$SetModifier$14;
                                        composeUiNode$Companion$SetModifier$18 = composeUiNode$Companion$SetModifier$12;
                                    }
                                    composerImpl2.end(r13);
                                    Modifier then2 = columnScopeInstance2.weight(companion22, true).then(SizeKt.FillWholeMaxWidth);
                                    WeakHashMap weakHashMap3 = WindowInsetsHolder.viewMap;
                                    Modifier windowInsetsPadding2 = WindowInsetsPaddingKt.windowInsetsPadding(then2, new LimitInsets(Arrangement$End$1.current(composerImpl2).safeDrawing, i11 | 32));
                                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, r13);
                                    int i13 = composerImpl2.compoundKeyHash;
                                    PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl2.currentCompositionLocalScope();
                                    Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl2, windowInsetsPadding2);
                                    composerImpl2.startReusableNode();
                                    if (composerImpl2.inserting) {
                                        composerImpl2.createNode(layoutNode$Companion$Constructor$12);
                                    } else {
                                        composerImpl2.useNode();
                                    }
                                    AnchoredGroupPath.m237setimpl(composerImpl2, maybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$17);
                                    AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$18);
                                    if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i13))) {
                                        Scale$$ExternalSyntheticOutline0.m(i13, composerImpl2, i13, composeUiNode$Companion$SetModifier$16);
                                    }
                                    AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier3, composeUiNode$Companion$SetModifier$15);
                                    composableLambdaImpl.invoke(BoxScopeInstance.INSTANCE, (Object) composerImpl2, (Object) 6);
                                    composerImpl2.end(true);
                                    composerImpl2.end(true);
                                }
                                return Unit.INSTANCE;
                            }
                        }, composerImpl), composerImpl, 56);
                        modifier3 = modifier2;
                        z2 = z3;
                        function03 = function02;
                        function27 = function25;
                        function28 = function26;
                        function36 = function35;
                        function37 = function392;
                        j3 = j2;
                        endRestartGroup = composerImpl.endRestartGroup();
                        if (endRestartGroup == null) {
                        }
                    }
                    function33 = function3;
                    i7 = 128 & i2;
                    if (i7 != 0) {
                    }
                    function34 = function32;
                    if ((i & 100663296) == 0) {
                    }
                    if ((i & 805306368) == 0) {
                    }
                    if ((i8 & 306783379) == 306783378) {
                    }
                    composerImpl.startDefaults();
                    if ((i & 1) != 0) {
                    }
                    Modifier.Companion companion22 = Modifier.Companion.$$INSTANCE;
                    if (i9 != 0) {
                    }
                    Function0 function0422 = (Function0) composerImpl.consume(SonoraThemeKt.LocalBackAction);
                    if (i4 != 0) {
                    }
                    if (i5 != 0) {
                    }
                    if (i6 == 0) {
                    }
                    if (i7 != 0) {
                    }
                    function02 = function0422;
                    z3 = z2;
                    modifier2 = companion22;
                    function35 = function38;
                    function25 = function23;
                    function26 = function24;
                    j2 = ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).background;
                    final Function3 function3922 = function34;
                    composerImpl.endDefaults();
                    Theme theme22 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                    if (str == null) {
                    }
                    composerImpl.startReplaceGroup(-1331659854);
                    if (z4) {
                    }
                    builder = null;
                    composerImpl.end(false);
                    ProvidedValue defaultProvidedValue$runtime_release22 = ContentColorKt.LocalContentColor.defaultProvidedValue$runtime_release(new Color(theme22.textPrimary));
                    final Modifier modifier422 = modifier2;
                    final long j422 = j2;
                    final boolean z522 = z3;
                    final Function0 function0522 = function02;
                    final Function2 function2922 = function25;
                    final Function2 function21022 = function26;
                    final Function3 function31022 = function35;
                    AnchoredGroupPath.CompositionLocalProvider(defaultProvidedValue$runtime_release22, ThreadMap_jvmKt.rememberComposableLambda(-1549836197, new Function2() { // from class: com.sonora.player.ui.common.ScaffoldKt$ThemedScaffold$1
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r13v1 */
                        /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
                        /* JADX WARN: Type inference failed for: r13v7 */
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ColumnScopeInstance columnScopeInstance;
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1;
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12;
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13;
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14;
                            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1;
                            Modifier.Companion companion222;
                            ?? r13;
                            ColumnScopeInstance columnScopeInstance2;
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15;
                            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12;
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$16;
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$17;
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$18;
                            ComposerImpl composerImpl2 = (ComposerImpl) obj;
                            if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                                composerImpl2.skipToGroupEnd();
                            } else {
                                Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(Modifier.this.then(SizeKt.FillWholeMaxSize), j422, ColorKt.RectangleShape);
                                Modifier.Companion companion3 = Modifier.Companion.$$INSTANCE;
                                Request.Builder builder3 = builder;
                                Modifier then = m34backgroundbw27NRU.then(builder3 != null ? companion3.then(new NestedScrollElement((ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1) builder3.tags, null)) : companion3);
                                Arrangement$Top$1 arrangement$Top$1 = Arrangement.Top;
                                BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
                                ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement$Top$1, horizontal, composerImpl2, 0);
                                int i10 = composerImpl2.compoundKeyHash;
                                PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
                                Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl2, then);
                                ComposeUiNode.Companion.getClass();
                                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$13 = ComposeUiNode.Companion.Constructor;
                                composerImpl2.startReusableNode();
                                if (composerImpl2.inserting) {
                                    composerImpl2.createNode(layoutNode$Companion$Constructor$13);
                                } else {
                                    composerImpl2.useNode();
                                }
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$19 = ComposeUiNode.Companion.SetMeasurePolicy;
                                AnchoredGroupPath.m237setimpl(composerImpl2, columnMeasurePolicy, composeUiNode$Companion$SetModifier$19);
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$110 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                                AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$110);
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$111 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i10))) {
                                    Scale$$ExternalSyntheticOutline0.m(i10, composerImpl2, i10, composeUiNode$Companion$SetModifier$111);
                                }
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$112 = ComposeUiNode.Companion.SetModifier;
                                AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier, composeUiNode$Companion$SetModifier$112);
                                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                                if (z4) {
                                    composerImpl2.startReplaceGroup(1784833956);
                                    String str2 = str;
                                    if (str2 == null) {
                                        str2 = "";
                                    }
                                    columnScopeInstance = columnScopeInstance3;
                                    companion222 = companion3;
                                    composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$111;
                                    composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$19;
                                    composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$112;
                                    composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$110;
                                    layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$13;
                                    r13 = 0;
                                    Bitmaps.m662TopBarImplRFMEUTM(str2, z522, function0522, function2922, function21022, function31022, j422, builder, composerImpl2, 0);
                                    composerImpl2.end(false);
                                } else {
                                    columnScopeInstance = columnScopeInstance3;
                                    composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$112;
                                    composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$110;
                                    composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$111;
                                    composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$19;
                                    layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$13;
                                    companion222 = companion3;
                                    r13 = 0;
                                    composerImpl2.startReplaceGroup(1784982477);
                                    FillElement fillElement = SizeKt.FillWholeMaxWidth;
                                    WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
                                    BoxKt.Box(WindowInsetsPaddingKt.windowInsetsPadding(fillElement, new LimitInsets(Arrangement$End$1.current(composerImpl2).safeDrawing, 16)), composerImpl2, 0);
                                    composerImpl2.end(false);
                                }
                                composerImpl2.startReplaceGroup(1304512835);
                                int i11 = OffsetKt.Horizontal;
                                Function3 function311 = function3922;
                                if (function311 != null) {
                                    FillElement fillElement2 = SizeKt.FillWholeMaxWidth;
                                    WeakHashMap weakHashMap2 = WindowInsetsHolder.viewMap;
                                    Modifier windowInsetsPadding = WindowInsetsPaddingKt.windowInsetsPadding(fillElement2, new LimitInsets(Arrangement$End$1.current(composerImpl2).safeDrawing, i11));
                                    ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement$Top$1, horizontal, composerImpl2, r13);
                                    int i12 = composerImpl2.compoundKeyHash;
                                    PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl2.currentCompositionLocalScope();
                                    Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl2, windowInsetsPadding);
                                    composerImpl2.startReusableNode();
                                    if (composerImpl2.inserting) {
                                        layoutNode$Companion$Constructor$12 = layoutNode$Companion$Constructor$1;
                                        composerImpl2.createNode(layoutNode$Companion$Constructor$12);
                                    } else {
                                        layoutNode$Companion$Constructor$12 = layoutNode$Companion$Constructor$1;
                                        composerImpl2.useNode();
                                    }
                                    composeUiNode$Companion$SetModifier$17 = composeUiNode$Companion$SetModifier$14;
                                    AnchoredGroupPath.m237setimpl(composerImpl2, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$17);
                                    composeUiNode$Companion$SetModifier$18 = composeUiNode$Companion$SetModifier$12;
                                    AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$18);
                                    if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i12))) {
                                        composeUiNode$Companion$SetModifier$16 = composeUiNode$Companion$SetModifier$13;
                                        Scale$$ExternalSyntheticOutline0.m(i12, composerImpl2, i12, composeUiNode$Companion$SetModifier$16);
                                        composeUiNode$Companion$SetModifier$15 = composeUiNode$Companion$SetModifier$1;
                                    } else {
                                        composeUiNode$Companion$SetModifier$15 = composeUiNode$Companion$SetModifier$1;
                                        composeUiNode$Companion$SetModifier$16 = composeUiNode$Companion$SetModifier$13;
                                    }
                                    AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier2, composeUiNode$Companion$SetModifier$15);
                                    columnScopeInstance2 = columnScopeInstance;
                                    function311.invoke(columnScopeInstance2, composerImpl2, 6);
                                    composerImpl2.end(true);
                                } else {
                                    columnScopeInstance2 = columnScopeInstance;
                                    composeUiNode$Companion$SetModifier$15 = composeUiNode$Companion$SetModifier$1;
                                    layoutNode$Companion$Constructor$12 = layoutNode$Companion$Constructor$1;
                                    composeUiNode$Companion$SetModifier$16 = composeUiNode$Companion$SetModifier$13;
                                    composeUiNode$Companion$SetModifier$17 = composeUiNode$Companion$SetModifier$14;
                                    composeUiNode$Companion$SetModifier$18 = composeUiNode$Companion$SetModifier$12;
                                }
                                composerImpl2.end(r13);
                                Modifier then2 = columnScopeInstance2.weight(companion222, true).then(SizeKt.FillWholeMaxWidth);
                                WeakHashMap weakHashMap3 = WindowInsetsHolder.viewMap;
                                Modifier windowInsetsPadding2 = WindowInsetsPaddingKt.windowInsetsPadding(then2, new LimitInsets(Arrangement$End$1.current(composerImpl2).safeDrawing, i11 | 32));
                                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, r13);
                                int i13 = composerImpl2.compoundKeyHash;
                                PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl2.currentCompositionLocalScope();
                                Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl2, windowInsetsPadding2);
                                composerImpl2.startReusableNode();
                                if (composerImpl2.inserting) {
                                    composerImpl2.createNode(layoutNode$Companion$Constructor$12);
                                } else {
                                    composerImpl2.useNode();
                                }
                                AnchoredGroupPath.m237setimpl(composerImpl2, maybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$17);
                                AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$18);
                                if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i13))) {
                                    Scale$$ExternalSyntheticOutline0.m(i13, composerImpl2, i13, composeUiNode$Companion$SetModifier$16);
                                }
                                AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier3, composeUiNode$Companion$SetModifier$15);
                                composableLambdaImpl.invoke(BoxScopeInstance.INSTANCE, (Object) composerImpl2, (Object) 6);
                                composerImpl2.end(true);
                                composerImpl2.end(true);
                            }
                            return Unit.INSTANCE;
                        }
                    }, composerImpl), composerImpl, 56);
                    modifier3 = modifier2;
                    z2 = z3;
                    function03 = function02;
                    function27 = function25;
                    function28 = function26;
                    function36 = function35;
                    function37 = function3922;
                    j3 = j2;
                    endRestartGroup = composerImpl.endRestartGroup();
                    if (endRestartGroup == null) {
                    }
                }
                function24 = function22;
                i6 = i2 & 64;
                if (i6 == 0) {
                }
                function33 = function3;
                i7 = 128 & i2;
                if (i7 != 0) {
                }
                function34 = function32;
                if ((i & 100663296) == 0) {
                }
                if ((i & 805306368) == 0) {
                }
                if ((i8 & 306783379) == 306783378) {
                }
                composerImpl.startDefaults();
                if ((i & 1) != 0) {
                }
                Modifier.Companion companion222 = Modifier.Companion.$$INSTANCE;
                if (i9 != 0) {
                }
                Function0 function04222 = (Function0) composerImpl.consume(SonoraThemeKt.LocalBackAction);
                if (i4 != 0) {
                }
                if (i5 != 0) {
                }
                if (i6 == 0) {
                }
                if (i7 != 0) {
                }
                function02 = function04222;
                z3 = z2;
                modifier2 = companion222;
                function35 = function38;
                function25 = function23;
                function26 = function24;
                j2 = ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).background;
                final Function3 function39222 = function34;
                composerImpl.endDefaults();
                Theme theme222 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                if (str == null) {
                }
                composerImpl.startReplaceGroup(-1331659854);
                if (z4) {
                }
                builder = null;
                composerImpl.end(false);
                ProvidedValue defaultProvidedValue$runtime_release222 = ContentColorKt.LocalContentColor.defaultProvidedValue$runtime_release(new Color(theme222.textPrimary));
                final Modifier modifier4222 = modifier2;
                final long j4222 = j2;
                final boolean z5222 = z3;
                final Function0 function05222 = function02;
                final Function2 function29222 = function25;
                final Function2 function210222 = function26;
                final Function3 function310222 = function35;
                AnchoredGroupPath.CompositionLocalProvider(defaultProvidedValue$runtime_release222, ThreadMap_jvmKt.rememberComposableLambda(-1549836197, new Function2() { // from class: com.sonora.player.ui.common.ScaffoldKt$ThemedScaffold$1
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r13v1 */
                    /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
                    /* JADX WARN: Type inference failed for: r13v7 */
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ColumnScopeInstance columnScopeInstance;
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1;
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12;
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13;
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14;
                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1;
                        Modifier.Companion companion2222;
                        ?? r13;
                        ColumnScopeInstance columnScopeInstance2;
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15;
                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12;
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$16;
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$17;
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$18;
                        ComposerImpl composerImpl2 = (ComposerImpl) obj;
                        if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                            composerImpl2.skipToGroupEnd();
                        } else {
                            Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(Modifier.this.then(SizeKt.FillWholeMaxSize), j4222, ColorKt.RectangleShape);
                            Modifier.Companion companion3 = Modifier.Companion.$$INSTANCE;
                            Request.Builder builder3 = builder;
                            Modifier then = m34backgroundbw27NRU.then(builder3 != null ? companion3.then(new NestedScrollElement((ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1) builder3.tags, null)) : companion3);
                            Arrangement$Top$1 arrangement$Top$1 = Arrangement.Top;
                            BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
                            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement$Top$1, horizontal, composerImpl2, 0);
                            int i10 = composerImpl2.compoundKeyHash;
                            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
                            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl2, then);
                            ComposeUiNode.Companion.getClass();
                            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$13 = ComposeUiNode.Companion.Constructor;
                            composerImpl2.startReusableNode();
                            if (composerImpl2.inserting) {
                                composerImpl2.createNode(layoutNode$Companion$Constructor$13);
                            } else {
                                composerImpl2.useNode();
                            }
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$19 = ComposeUiNode.Companion.SetMeasurePolicy;
                            AnchoredGroupPath.m237setimpl(composerImpl2, columnMeasurePolicy, composeUiNode$Companion$SetModifier$19);
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$110 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                            AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$110);
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$111 = ComposeUiNode.Companion.SetCompositeKeyHash;
                            if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i10))) {
                                Scale$$ExternalSyntheticOutline0.m(i10, composerImpl2, i10, composeUiNode$Companion$SetModifier$111);
                            }
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$112 = ComposeUiNode.Companion.SetModifier;
                            AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier, composeUiNode$Companion$SetModifier$112);
                            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                            if (z4) {
                                composerImpl2.startReplaceGroup(1784833956);
                                String str2 = str;
                                if (str2 == null) {
                                    str2 = "";
                                }
                                columnScopeInstance = columnScopeInstance3;
                                companion2222 = companion3;
                                composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$111;
                                composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$19;
                                composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$112;
                                composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$110;
                                layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$13;
                                r13 = 0;
                                Bitmaps.m662TopBarImplRFMEUTM(str2, z5222, function05222, function29222, function210222, function310222, j4222, builder, composerImpl2, 0);
                                composerImpl2.end(false);
                            } else {
                                columnScopeInstance = columnScopeInstance3;
                                composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$112;
                                composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$110;
                                composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$111;
                                composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$19;
                                layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$13;
                                companion2222 = companion3;
                                r13 = 0;
                                composerImpl2.startReplaceGroup(1784982477);
                                FillElement fillElement = SizeKt.FillWholeMaxWidth;
                                WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
                                BoxKt.Box(WindowInsetsPaddingKt.windowInsetsPadding(fillElement, new LimitInsets(Arrangement$End$1.current(composerImpl2).safeDrawing, 16)), composerImpl2, 0);
                                composerImpl2.end(false);
                            }
                            composerImpl2.startReplaceGroup(1304512835);
                            int i11 = OffsetKt.Horizontal;
                            Function3 function311 = function39222;
                            if (function311 != null) {
                                FillElement fillElement2 = SizeKt.FillWholeMaxWidth;
                                WeakHashMap weakHashMap2 = WindowInsetsHolder.viewMap;
                                Modifier windowInsetsPadding = WindowInsetsPaddingKt.windowInsetsPadding(fillElement2, new LimitInsets(Arrangement$End$1.current(composerImpl2).safeDrawing, i11));
                                ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement$Top$1, horizontal, composerImpl2, r13);
                                int i12 = composerImpl2.compoundKeyHash;
                                PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl2.currentCompositionLocalScope();
                                Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl2, windowInsetsPadding);
                                composerImpl2.startReusableNode();
                                if (composerImpl2.inserting) {
                                    layoutNode$Companion$Constructor$12 = layoutNode$Companion$Constructor$1;
                                    composerImpl2.createNode(layoutNode$Companion$Constructor$12);
                                } else {
                                    layoutNode$Companion$Constructor$12 = layoutNode$Companion$Constructor$1;
                                    composerImpl2.useNode();
                                }
                                composeUiNode$Companion$SetModifier$17 = composeUiNode$Companion$SetModifier$14;
                                AnchoredGroupPath.m237setimpl(composerImpl2, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$17);
                                composeUiNode$Companion$SetModifier$18 = composeUiNode$Companion$SetModifier$12;
                                AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$18);
                                if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i12))) {
                                    composeUiNode$Companion$SetModifier$16 = composeUiNode$Companion$SetModifier$13;
                                    Scale$$ExternalSyntheticOutline0.m(i12, composerImpl2, i12, composeUiNode$Companion$SetModifier$16);
                                    composeUiNode$Companion$SetModifier$15 = composeUiNode$Companion$SetModifier$1;
                                } else {
                                    composeUiNode$Companion$SetModifier$15 = composeUiNode$Companion$SetModifier$1;
                                    composeUiNode$Companion$SetModifier$16 = composeUiNode$Companion$SetModifier$13;
                                }
                                AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier2, composeUiNode$Companion$SetModifier$15);
                                columnScopeInstance2 = columnScopeInstance;
                                function311.invoke(columnScopeInstance2, composerImpl2, 6);
                                composerImpl2.end(true);
                            } else {
                                columnScopeInstance2 = columnScopeInstance;
                                composeUiNode$Companion$SetModifier$15 = composeUiNode$Companion$SetModifier$1;
                                layoutNode$Companion$Constructor$12 = layoutNode$Companion$Constructor$1;
                                composeUiNode$Companion$SetModifier$16 = composeUiNode$Companion$SetModifier$13;
                                composeUiNode$Companion$SetModifier$17 = composeUiNode$Companion$SetModifier$14;
                                composeUiNode$Companion$SetModifier$18 = composeUiNode$Companion$SetModifier$12;
                            }
                            composerImpl2.end(r13);
                            Modifier then2 = columnScopeInstance2.weight(companion2222, true).then(SizeKt.FillWholeMaxWidth);
                            WeakHashMap weakHashMap3 = WindowInsetsHolder.viewMap;
                            Modifier windowInsetsPadding2 = WindowInsetsPaddingKt.windowInsetsPadding(then2, new LimitInsets(Arrangement$End$1.current(composerImpl2).safeDrawing, i11 | 32));
                            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, r13);
                            int i13 = composerImpl2.compoundKeyHash;
                            PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl2.currentCompositionLocalScope();
                            Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl2, windowInsetsPadding2);
                            composerImpl2.startReusableNode();
                            if (composerImpl2.inserting) {
                                composerImpl2.createNode(layoutNode$Companion$Constructor$12);
                            } else {
                                composerImpl2.useNode();
                            }
                            AnchoredGroupPath.m237setimpl(composerImpl2, maybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$17);
                            AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$18);
                            if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i13))) {
                                Scale$$ExternalSyntheticOutline0.m(i13, composerImpl2, i13, composeUiNode$Companion$SetModifier$16);
                            }
                            AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier3, composeUiNode$Companion$SetModifier$15);
                            composableLambdaImpl.invoke(BoxScopeInstance.INSTANCE, (Object) composerImpl2, (Object) 6);
                            composerImpl2.end(true);
                            composerImpl2.end(true);
                        }
                        return Unit.INSTANCE;
                    }
                }, composerImpl), composerImpl, 56);
                modifier3 = modifier2;
                z2 = z3;
                function03 = function02;
                function27 = function25;
                function28 = function26;
                function36 = function35;
                function37 = function39222;
                j3 = j2;
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            function23 = function2;
            i5 = i2 & 32;
            if (i5 != 0) {
            }
            function24 = function22;
            i6 = i2 & 64;
            if (i6 == 0) {
            }
            function33 = function3;
            i7 = 128 & i2;
            if (i7 != 0) {
            }
            function34 = function32;
            if ((i & 100663296) == 0) {
            }
            if ((i & 805306368) == 0) {
            }
            if ((i8 & 306783379) == 306783378) {
            }
            composerImpl.startDefaults();
            if ((i & 1) != 0) {
            }
            Modifier.Companion companion2222 = Modifier.Companion.$$INSTANCE;
            if (i9 != 0) {
            }
            Function0 function042222 = (Function0) composerImpl.consume(SonoraThemeKt.LocalBackAction);
            if (i4 != 0) {
            }
            if (i5 != 0) {
            }
            if (i6 == 0) {
            }
            if (i7 != 0) {
            }
            function02 = function042222;
            z3 = z2;
            modifier2 = companion2222;
            function35 = function38;
            function25 = function23;
            function26 = function24;
            j2 = ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).background;
            final Function3 function392222 = function34;
            composerImpl.endDefaults();
            Theme theme2222 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            if (str == null) {
            }
            composerImpl.startReplaceGroup(-1331659854);
            if (z4) {
            }
            builder = null;
            composerImpl.end(false);
            ProvidedValue defaultProvidedValue$runtime_release2222 = ContentColorKt.LocalContentColor.defaultProvidedValue$runtime_release(new Color(theme2222.textPrimary));
            final Modifier modifier42222 = modifier2;
            final long j42222 = j2;
            final boolean z52222 = z3;
            final Function0 function052222 = function02;
            final Function2 function292222 = function25;
            final Function2 function2102222 = function26;
            final Function3 function3102222 = function35;
            AnchoredGroupPath.CompositionLocalProvider(defaultProvidedValue$runtime_release2222, ThreadMap_jvmKt.rememberComposableLambda(-1549836197, new Function2() { // from class: com.sonora.player.ui.common.ScaffoldKt$ThemedScaffold$1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r13v1 */
                /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
                /* JADX WARN: Type inference failed for: r13v7 */
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ColumnScopeInstance columnScopeInstance;
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1;
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12;
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13;
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14;
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1;
                    Modifier.Companion companion22222;
                    ?? r13;
                    ColumnScopeInstance columnScopeInstance2;
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15;
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12;
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$16;
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$17;
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$18;
                    ComposerImpl composerImpl2 = (ComposerImpl) obj;
                    if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    } else {
                        Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(Modifier.this.then(SizeKt.FillWholeMaxSize), j42222, ColorKt.RectangleShape);
                        Modifier.Companion companion3 = Modifier.Companion.$$INSTANCE;
                        Request.Builder builder3 = builder;
                        Modifier then = m34backgroundbw27NRU.then(builder3 != null ? companion3.then(new NestedScrollElement((ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1) builder3.tags, null)) : companion3);
                        Arrangement$Top$1 arrangement$Top$1 = Arrangement.Top;
                        BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
                        ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement$Top$1, horizontal, composerImpl2, 0);
                        int i10 = composerImpl2.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
                        Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl2, then);
                        ComposeUiNode.Companion.getClass();
                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$13 = ComposeUiNode.Companion.Constructor;
                        composerImpl2.startReusableNode();
                        if (composerImpl2.inserting) {
                            composerImpl2.createNode(layoutNode$Companion$Constructor$13);
                        } else {
                            composerImpl2.useNode();
                        }
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$19 = ComposeUiNode.Companion.SetMeasurePolicy;
                        AnchoredGroupPath.m237setimpl(composerImpl2, columnMeasurePolicy, composeUiNode$Companion$SetModifier$19);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$110 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                        AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$110);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$111 = ComposeUiNode.Companion.SetCompositeKeyHash;
                        if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i10))) {
                            Scale$$ExternalSyntheticOutline0.m(i10, composerImpl2, i10, composeUiNode$Companion$SetModifier$111);
                        }
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$112 = ComposeUiNode.Companion.SetModifier;
                        AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier, composeUiNode$Companion$SetModifier$112);
                        ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                        if (z4) {
                            composerImpl2.startReplaceGroup(1784833956);
                            String str2 = str;
                            if (str2 == null) {
                                str2 = "";
                            }
                            columnScopeInstance = columnScopeInstance3;
                            companion22222 = companion3;
                            composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$111;
                            composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$19;
                            composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$112;
                            composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$110;
                            layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$13;
                            r13 = 0;
                            Bitmaps.m662TopBarImplRFMEUTM(str2, z52222, function052222, function292222, function2102222, function3102222, j42222, builder, composerImpl2, 0);
                            composerImpl2.end(false);
                        } else {
                            columnScopeInstance = columnScopeInstance3;
                            composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$112;
                            composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$110;
                            composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$111;
                            composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$19;
                            layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$13;
                            companion22222 = companion3;
                            r13 = 0;
                            composerImpl2.startReplaceGroup(1784982477);
                            FillElement fillElement = SizeKt.FillWholeMaxWidth;
                            WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
                            BoxKt.Box(WindowInsetsPaddingKt.windowInsetsPadding(fillElement, new LimitInsets(Arrangement$End$1.current(composerImpl2).safeDrawing, 16)), composerImpl2, 0);
                            composerImpl2.end(false);
                        }
                        composerImpl2.startReplaceGroup(1304512835);
                        int i11 = OffsetKt.Horizontal;
                        Function3 function311 = function392222;
                        if (function311 != null) {
                            FillElement fillElement2 = SizeKt.FillWholeMaxWidth;
                            WeakHashMap weakHashMap2 = WindowInsetsHolder.viewMap;
                            Modifier windowInsetsPadding = WindowInsetsPaddingKt.windowInsetsPadding(fillElement2, new LimitInsets(Arrangement$End$1.current(composerImpl2).safeDrawing, i11));
                            ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement$Top$1, horizontal, composerImpl2, r13);
                            int i12 = composerImpl2.compoundKeyHash;
                            PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl2.currentCompositionLocalScope();
                            Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl2, windowInsetsPadding);
                            composerImpl2.startReusableNode();
                            if (composerImpl2.inserting) {
                                layoutNode$Companion$Constructor$12 = layoutNode$Companion$Constructor$1;
                                composerImpl2.createNode(layoutNode$Companion$Constructor$12);
                            } else {
                                layoutNode$Companion$Constructor$12 = layoutNode$Companion$Constructor$1;
                                composerImpl2.useNode();
                            }
                            composeUiNode$Companion$SetModifier$17 = composeUiNode$Companion$SetModifier$14;
                            AnchoredGroupPath.m237setimpl(composerImpl2, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$17);
                            composeUiNode$Companion$SetModifier$18 = composeUiNode$Companion$SetModifier$12;
                            AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$18);
                            if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i12))) {
                                composeUiNode$Companion$SetModifier$16 = composeUiNode$Companion$SetModifier$13;
                                Scale$$ExternalSyntheticOutline0.m(i12, composerImpl2, i12, composeUiNode$Companion$SetModifier$16);
                                composeUiNode$Companion$SetModifier$15 = composeUiNode$Companion$SetModifier$1;
                            } else {
                                composeUiNode$Companion$SetModifier$15 = composeUiNode$Companion$SetModifier$1;
                                composeUiNode$Companion$SetModifier$16 = composeUiNode$Companion$SetModifier$13;
                            }
                            AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier2, composeUiNode$Companion$SetModifier$15);
                            columnScopeInstance2 = columnScopeInstance;
                            function311.invoke(columnScopeInstance2, composerImpl2, 6);
                            composerImpl2.end(true);
                        } else {
                            columnScopeInstance2 = columnScopeInstance;
                            composeUiNode$Companion$SetModifier$15 = composeUiNode$Companion$SetModifier$1;
                            layoutNode$Companion$Constructor$12 = layoutNode$Companion$Constructor$1;
                            composeUiNode$Companion$SetModifier$16 = composeUiNode$Companion$SetModifier$13;
                            composeUiNode$Companion$SetModifier$17 = composeUiNode$Companion$SetModifier$14;
                            composeUiNode$Companion$SetModifier$18 = composeUiNode$Companion$SetModifier$12;
                        }
                        composerImpl2.end(r13);
                        Modifier then2 = columnScopeInstance2.weight(companion22222, true).then(SizeKt.FillWholeMaxWidth);
                        WeakHashMap weakHashMap3 = WindowInsetsHolder.viewMap;
                        Modifier windowInsetsPadding2 = WindowInsetsPaddingKt.windowInsetsPadding(then2, new LimitInsets(Arrangement$End$1.current(composerImpl2).safeDrawing, i11 | 32));
                        MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, r13);
                        int i13 = composerImpl2.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl2.currentCompositionLocalScope();
                        Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl2, windowInsetsPadding2);
                        composerImpl2.startReusableNode();
                        if (composerImpl2.inserting) {
                            composerImpl2.createNode(layoutNode$Companion$Constructor$12);
                        } else {
                            composerImpl2.useNode();
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl2, maybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$17);
                        AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$18);
                        if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i13))) {
                            Scale$$ExternalSyntheticOutline0.m(i13, composerImpl2, i13, composeUiNode$Companion$SetModifier$16);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier3, composeUiNode$Companion$SetModifier$15);
                        composableLambdaImpl.invoke(BoxScopeInstance.INSTANCE, (Object) composerImpl2, (Object) 6);
                        composerImpl2.end(true);
                        composerImpl2.end(true);
                    }
                    return Unit.INSTANCE;
                }
            }, composerImpl), composerImpl, 56);
            modifier3 = modifier2;
            z2 = z3;
            function03 = function02;
            function27 = function25;
            function28 = function26;
            function36 = function35;
            function37 = function392222;
            j3 = j2;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        z2 = z;
        if ((i & 3072) == 0) {
        }
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        function23 = function2;
        i5 = i2 & 32;
        if (i5 != 0) {
        }
        function24 = function22;
        i6 = i2 & 64;
        if (i6 == 0) {
        }
        function33 = function3;
        i7 = 128 & i2;
        if (i7 != 0) {
        }
        function34 = function32;
        if ((i & 100663296) == 0) {
        }
        if ((i & 805306368) == 0) {
        }
        if ((i8 & 306783379) == 306783378) {
        }
        composerImpl.startDefaults();
        if ((i & 1) != 0) {
        }
        Modifier.Companion companion22222 = Modifier.Companion.$$INSTANCE;
        if (i9 != 0) {
        }
        Function0 function0422222 = (Function0) composerImpl.consume(SonoraThemeKt.LocalBackAction);
        if (i4 != 0) {
        }
        if (i5 != 0) {
        }
        if (i6 == 0) {
        }
        if (i7 != 0) {
        }
        function02 = function0422222;
        z3 = z2;
        modifier2 = companion22222;
        function35 = function38;
        function25 = function23;
        function26 = function24;
        j2 = ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).background;
        final Function3 function3922222 = function34;
        composerImpl.endDefaults();
        Theme theme22222 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
        if (str == null) {
        }
        composerImpl.startReplaceGroup(-1331659854);
        if (z4) {
        }
        builder = null;
        composerImpl.end(false);
        ProvidedValue defaultProvidedValue$runtime_release22222 = ContentColorKt.LocalContentColor.defaultProvidedValue$runtime_release(new Color(theme22222.textPrimary));
        final Modifier modifier422222 = modifier2;
        final long j422222 = j2;
        final boolean z522222 = z3;
        final Function0 function0522222 = function02;
        final Function2 function2922222 = function25;
        final Function2 function21022222 = function26;
        final Function3 function31022222 = function35;
        AnchoredGroupPath.CompositionLocalProvider(defaultProvidedValue$runtime_release22222, ThreadMap_jvmKt.rememberComposableLambda(-1549836197, new Function2() { // from class: com.sonora.player.ui.common.ScaffoldKt$ThemedScaffold$1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r13v1 */
            /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r13v7 */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ColumnScopeInstance columnScopeInstance;
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1;
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12;
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13;
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14;
                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1;
                Modifier.Companion companion222222;
                ?? r13;
                ColumnScopeInstance columnScopeInstance2;
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15;
                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12;
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$16;
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$17;
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$18;
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(Modifier.this.then(SizeKt.FillWholeMaxSize), j422222, ColorKt.RectangleShape);
                    Modifier.Companion companion3 = Modifier.Companion.$$INSTANCE;
                    Request.Builder builder3 = builder;
                    Modifier then = m34backgroundbw27NRU.then(builder3 != null ? companion3.then(new NestedScrollElement((ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1) builder3.tags, null)) : companion3);
                    Arrangement$Top$1 arrangement$Top$1 = Arrangement.Top;
                    BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement$Top$1, horizontal, composerImpl2, 0);
                    int i10 = composerImpl2.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl2.currentCompositionLocalScope();
                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl2, then);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$13 = ComposeUiNode.Companion.Constructor;
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$13);
                    } else {
                        composerImpl2.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$19 = ComposeUiNode.Companion.SetMeasurePolicy;
                    AnchoredGroupPath.m237setimpl(composerImpl2, columnMeasurePolicy, composeUiNode$Companion$SetModifier$19);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$110 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$110);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$111 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i10))) {
                        Scale$$ExternalSyntheticOutline0.m(i10, composerImpl2, i10, composeUiNode$Companion$SetModifier$111);
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$112 = ComposeUiNode.Companion.SetModifier;
                    AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier, composeUiNode$Companion$SetModifier$112);
                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                    if (z4) {
                        composerImpl2.startReplaceGroup(1784833956);
                        String str2 = str;
                        if (str2 == null) {
                            str2 = "";
                        }
                        columnScopeInstance = columnScopeInstance3;
                        companion222222 = companion3;
                        composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$111;
                        composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$19;
                        composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$112;
                        composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$110;
                        layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$13;
                        r13 = 0;
                        Bitmaps.m662TopBarImplRFMEUTM(str2, z522222, function0522222, function2922222, function21022222, function31022222, j422222, builder, composerImpl2, 0);
                        composerImpl2.end(false);
                    } else {
                        columnScopeInstance = columnScopeInstance3;
                        composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$112;
                        composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$110;
                        composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$111;
                        composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$19;
                        layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$13;
                        companion222222 = companion3;
                        r13 = 0;
                        composerImpl2.startReplaceGroup(1784982477);
                        FillElement fillElement = SizeKt.FillWholeMaxWidth;
                        WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
                        BoxKt.Box(WindowInsetsPaddingKt.windowInsetsPadding(fillElement, new LimitInsets(Arrangement$End$1.current(composerImpl2).safeDrawing, 16)), composerImpl2, 0);
                        composerImpl2.end(false);
                    }
                    composerImpl2.startReplaceGroup(1304512835);
                    int i11 = OffsetKt.Horizontal;
                    Function3 function311 = function3922222;
                    if (function311 != null) {
                        FillElement fillElement2 = SizeKt.FillWholeMaxWidth;
                        WeakHashMap weakHashMap2 = WindowInsetsHolder.viewMap;
                        Modifier windowInsetsPadding = WindowInsetsPaddingKt.windowInsetsPadding(fillElement2, new LimitInsets(Arrangement$End$1.current(composerImpl2).safeDrawing, i11));
                        ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement$Top$1, horizontal, composerImpl2, r13);
                        int i12 = composerImpl2.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl2.currentCompositionLocalScope();
                        Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl2, windowInsetsPadding);
                        composerImpl2.startReusableNode();
                        if (composerImpl2.inserting) {
                            layoutNode$Companion$Constructor$12 = layoutNode$Companion$Constructor$1;
                            composerImpl2.createNode(layoutNode$Companion$Constructor$12);
                        } else {
                            layoutNode$Companion$Constructor$12 = layoutNode$Companion$Constructor$1;
                            composerImpl2.useNode();
                        }
                        composeUiNode$Companion$SetModifier$17 = composeUiNode$Companion$SetModifier$14;
                        AnchoredGroupPath.m237setimpl(composerImpl2, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$17);
                        composeUiNode$Companion$SetModifier$18 = composeUiNode$Companion$SetModifier$12;
                        AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$18);
                        if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i12))) {
                            composeUiNode$Companion$SetModifier$16 = composeUiNode$Companion$SetModifier$13;
                            Scale$$ExternalSyntheticOutline0.m(i12, composerImpl2, i12, composeUiNode$Companion$SetModifier$16);
                            composeUiNode$Companion$SetModifier$15 = composeUiNode$Companion$SetModifier$1;
                        } else {
                            composeUiNode$Companion$SetModifier$15 = composeUiNode$Companion$SetModifier$1;
                            composeUiNode$Companion$SetModifier$16 = composeUiNode$Companion$SetModifier$13;
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier2, composeUiNode$Companion$SetModifier$15);
                        columnScopeInstance2 = columnScopeInstance;
                        function311.invoke(columnScopeInstance2, composerImpl2, 6);
                        composerImpl2.end(true);
                    } else {
                        columnScopeInstance2 = columnScopeInstance;
                        composeUiNode$Companion$SetModifier$15 = composeUiNode$Companion$SetModifier$1;
                        layoutNode$Companion$Constructor$12 = layoutNode$Companion$Constructor$1;
                        composeUiNode$Companion$SetModifier$16 = composeUiNode$Companion$SetModifier$13;
                        composeUiNode$Companion$SetModifier$17 = composeUiNode$Companion$SetModifier$14;
                        composeUiNode$Companion$SetModifier$18 = composeUiNode$Companion$SetModifier$12;
                    }
                    composerImpl2.end(r13);
                    Modifier then2 = columnScopeInstance2.weight(companion222222, true).then(SizeKt.FillWholeMaxWidth);
                    WeakHashMap weakHashMap3 = WindowInsetsHolder.viewMap;
                    Modifier windowInsetsPadding2 = WindowInsetsPaddingKt.windowInsetsPadding(then2, new LimitInsets(Arrangement$End$1.current(composerImpl2).safeDrawing, i11 | 32));
                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, r13);
                    int i13 = composerImpl2.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl2.currentCompositionLocalScope();
                    Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl2, windowInsetsPadding2);
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(layoutNode$Companion$Constructor$12);
                    } else {
                        composerImpl2.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl2, maybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$17);
                    AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$18);
                    if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i13))) {
                        Scale$$ExternalSyntheticOutline0.m(i13, composerImpl2, i13, composeUiNode$Companion$SetModifier$16);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier3, composeUiNode$Companion$SetModifier$15);
                    composableLambdaImpl.invoke(BoxScopeInstance.INSTANCE, (Object) composerImpl2, (Object) 6);
                    composerImpl2.end(true);
                    composerImpl2.end(true);
                }
                return Unit.INSTANCE;
            }
        }, composerImpl), composerImpl, 56);
        modifier3 = modifier2;
        z2 = z3;
        function03 = function02;
        function27 = function25;
        function28 = function26;
        function36 = function35;
        function37 = function3922222;
        j3 = j2;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void ThemedTabBar(final List tabs, final int i, final Function1 onSelect, Modifier modifier, ComposerImpl composerImpl, int i2) {
        int i3;
        Modifier modifier2;
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        Intrinsics.checkNotNullParameter(onSelect, "onSelect");
        composerImpl.startRestartGroup(-940028215);
        if ((i2 & 6) == 0) {
            i3 = (composerImpl.changedInstance(tabs) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerImpl.changed(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerImpl.changedInstance(onSelect) ? 256 : 128;
        }
        if (((i3 | 3072) & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            final Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            FillElement fillElement = SizeKt.FillWholeMaxWidth;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl, 0);
            int i4 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, fillElement);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i4))) {
                Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            DurationKt.m732ThemedDividerrAjV9yQ(null, 0.0f, composerImpl, 0, 3);
            NavigationBarKt.m216NavigationBarHsRjFd4(null, theme.surface, theme.textSecondary, 0, null, ThreadMap_jvmKt.rememberComposableLambda(329842636, new Function3() { // from class: com.sonora.player.ui.common.ScaffoldKt$ThemedTabBar$1$1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    long Color;
                    RowScope rowScope;
                    long j;
                    RowScope NavigationBar = (RowScope) obj;
                    ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                    int intValue = ((Number) obj3).intValue();
                    Intrinsics.checkNotNullParameter(NavigationBar, "$this$NavigationBar");
                    if ((intValue & 6) == 0) {
                        intValue |= composerImpl2.changed(NavigationBar) ? 4 : 2;
                    }
                    int i5 = intValue;
                    if ((i5 & 19) == 18 && composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    } else {
                        boolean z = false;
                        int i6 = 0;
                        for (Object obj4 : tabs) {
                            int i7 = i6 + 1;
                            if (i6 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                                throw null;
                            }
                            final TabItem tabItem = (TabItem) obj4;
                            boolean z2 = i6 == i ? true : z;
                            composerImpl2.startReplaceGroup(-385926198);
                            Function1 function1 = onSelect;
                            boolean changed = composerImpl2.changed(function1) | composerImpl2.changed(i6);
                            Object rememberedValue = composerImpl2.rememberedValue();
                            if (changed || rememberedValue == Composer$Companion.Empty) {
                                rememberedValue = new EqualizerViewKt$$ExternalSyntheticLambda17(i6, 1, function1);
                                composerImpl2.updateRememberedValue(rememberedValue);
                            }
                            Function0 function0 = (Function0) rememberedValue;
                            composerImpl2.end(z);
                            final int i8 = 0;
                            ComposableLambdaImpl rememberComposableLambda = ThreadMap_jvmKt.rememberComposableLambda(-489351534, new Function2() { // from class: com.sonora.player.ui.common.ScaffoldKt$ThemedTabBar$1$1$1$2
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj5, Object obj6) {
                                    switch (i8) {
                                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                            ComposerImpl composerImpl3 = (ComposerImpl) obj5;
                                            if ((((Number) obj6).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                                                composerImpl3.skipToGroupEnd();
                                            } else {
                                                Dimension.m657SFIcon_UE9MAk(tabItem.icon, null, 0.0f, 0L, null, composerImpl3, 0, 30);
                                            }
                                            break;
                                        default:
                                            ComposerImpl composerImpl4 = (ComposerImpl) obj5;
                                            if ((((Number) obj6).intValue() & 3) == 2 && composerImpl4.getSkipping()) {
                                                composerImpl4.skipToGroupEnd();
                                            } else {
                                                TextKt.m227Text4IGK_g(tabItem.title, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(11, FontWeight.Medium, false, composerImpl4, 4), composerImpl4, 0, 3072, 57342);
                                            }
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            }, composerImpl2);
                            final int i9 = 1;
                            ComposableLambdaImpl rememberComposableLambda2 = ThreadMap_jvmKt.rememberComposableLambda(-1905343761, new Function2() { // from class: com.sonora.player.ui.common.ScaffoldKt$ThemedTabBar$1$1$1$2
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj5, Object obj6) {
                                    switch (i9) {
                                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                            ComposerImpl composerImpl3 = (ComposerImpl) obj5;
                                            if ((((Number) obj6).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                                                composerImpl3.skipToGroupEnd();
                                            } else {
                                                Dimension.m657SFIcon_UE9MAk(tabItem.icon, null, 0.0f, 0L, null, composerImpl3, 0, 30);
                                            }
                                            break;
                                        default:
                                            ComposerImpl composerImpl4 = (ComposerImpl) obj5;
                                            if ((((Number) obj6).intValue() & 3) == 2 && composerImpl4.getSkipping()) {
                                                composerImpl4.skipToGroupEnd();
                                            } else {
                                                TextKt.m227Text4IGK_g(tabItem.title, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(11, FontWeight.Medium, false, composerImpl4, 4), composerImpl4, 0, 3072, 57342);
                                            }
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            }, composerImpl2);
                            Theme theme2 = theme;
                            long j2 = theme2.accent;
                            Color = ColorKt.Color(Color.m319getRedimpl(j2), Color.m318getGreenimpl(j2), Color.m316getBlueimpl(j2), 0.14f, Color.m317getColorSpaceimpl(j2));
                            long j3 = Color.Unspecified;
                            NavigationBarItemColors defaultNavigationBarItemColors$material3_release = DividerKt.getDefaultNavigationBarItemColors$material3_release((ColorScheme) composerImpl2.consume(ColorSchemeKt.LocalColorScheme));
                            if (j2 != 16) {
                                j = j2;
                                rowScope = NavigationBar;
                            } else {
                                rowScope = NavigationBar;
                                j = defaultNavigationBarItemColors$material3_release.selectedIconColor;
                            }
                            if (j2 == 16) {
                                j2 = defaultNavigationBarItemColors$material3_release.selectedTextColor;
                            }
                            long j4 = j2;
                            if (Color == 16) {
                                Color = defaultNavigationBarItemColors$material3_release.selectedIndicatorColor;
                            }
                            long j5 = Color;
                            long j6 = theme2.textSecondary;
                            long j7 = j6 != 16 ? j6 : defaultNavigationBarItemColors$material3_release.unselectedIconColor;
                            if (j6 == 16) {
                                j6 = defaultNavigationBarItemColors$material3_release.unselectedTextColor;
                            }
                            NavigationBarKt.NavigationBarItem(rowScope, z2, function0, rememberComposableLambda, null, false, rememberComposableLambda2, false, new NavigationBarItemColors(j, j4, j5, j7, j6, j3 != 16 ? j3 : defaultNavigationBarItemColors$material3_release.disabledIconColor, j3 != 16 ? j3 : defaultNavigationBarItemColors$material3_release.disabledTextColor), null, composerImpl2, (i5 & 14) | 1575936);
                            z = false;
                            i6 = i7;
                            NavigationBar = rowScope;
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, composerImpl), composerImpl, 199680);
            composerImpl.end(true);
            modifier2 = companion;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DspPartsKt$$ExternalSyntheticLambda7(tabs, i, onSelect, modifier2, i2);
        }
    }

    public static final void TitleBlock(Track track, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(1839401950);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(track) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            int mo53roundToPx0680j_4 = ((Density) composerImpl.consume(CompositionLocalsKt.LocalDensity)).mo53roundToPx0680j_4(6);
            MutableState rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(track, composerImpl);
            String str = track != null ? track.id : null;
            FillElement fillElement = SizeKt.FillWholeMaxWidth;
            composerImpl.startReplaceGroup(-1876793030);
            boolean changed = composerImpl.changed(mo53roundToPx0680j_4);
            Object rememberedValue = composerImpl.rememberedValue();
            if (changed || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new NowPlayingViewKt$$ExternalSyntheticLambda42(mo53roundToPx0680j_4, 0);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            Scale.AnimatedContent(str, fillElement, (Function1) rememberedValue, Alignment.Companion.Center, "title", null, ThreadMap_jvmKt.rememberComposableLambda(1777411956, new NowPlayingViewKt$TitleBlock$2(0, rememberUpdatedState), composerImpl), composerImpl, 1600560, 32);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new SeekSectionKt$$ExternalSyntheticLambda6(track, i, 1);
        }
    }

    public static final void TitleContent(Track track, ComposerImpl composerImpl, int i) {
        int i2;
        String str;
        ComposerImpl composerImpl2;
        boolean z;
        boolean z2;
        long Color;
        composerImpl.startRestartGroup(-1856464054);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(track) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier m94paddingqDBjuR0$default = OffsetKt.m94paddingqDBjuR0$default(SizeKt.FillWholeMaxWidth, 0.0f, 14, 0.0f, 10, 5);
            BiasAlignment.Horizontal horizontal = Alignment.Companion.CenterHorizontally;
            Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
            float f = 6;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(f), horizontal, composerImpl, 54);
            int i3 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m94paddingqDBjuR0$default);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$12);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i3))) {
                Scale$$ExternalSyntheticOutline0.m(i3, composerImpl, i3, composeUiNode$Companion$SetModifier$13);
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetModifier;
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, composeUiNode$Companion$SetModifier$14);
            m659ShrinkToFitTextfWhpE4E(track != null ? track.getDisplayTitle() : "Nothing playing", FontWeight.Bold, theme.textPrimary, 0.0f, composerImpl, 25008);
            if (track == null || (str = ErrorCode$EnumUnboxingLocalUtility.m(track.getDisplayArtist(), " — ", track.getDisplayAlbum())) == null) {
                str = "Pick something from your library";
            }
            TextKt.m227Text4IGK_g(str, null, theme.textSecondary, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 2, false, 1, 0, null, ImageLoaders.system(14, null, false, composerImpl, 6), composerImpl, 0, 3120, 54778);
            composerImpl.startReplaceGroup(-1347626868);
            if (track != null) {
                Color = ColorKt.Color(Color.m319getRedimpl(r1), Color.m318getGreenimpl(r1), Color.m316getBlueimpl(r1), 0.8f, Color.m317getColorSpaceimpl(theme.textSecondary));
                TextStyle m530copyp1EtxEg$default = TextStyle.m530copyp1EtxEg$default(ImageLoaders.system(10, FontWeight.SemiBold, false, composerImpl, 4), 0L, 0L, null, null, null, TextUnitKt.getSp(0.6d), 0, 0L, null, null, 16777087);
                Modifier m94paddingqDBjuR0$default2 = OffsetKt.m94paddingqDBjuR0$default(companion, 0.0f, 1, 0.0f, 0.0f, 13);
                RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(new Arrangement.SpacedAligned(f), Alignment.Companion.CenterVertically, composerImpl, 54);
                int i4 = composerImpl.compoundKeyHash;
                PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
                Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, m94paddingqDBjuR0$default2);
                composerImpl.startReusableNode();
                if (composerImpl.inserting) {
                    composerImpl.createNode(layoutNode$Companion$Constructor$1);
                } else {
                    composerImpl.useNode();
                }
                AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$12);
                if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i4))) {
                    Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$13);
                }
                AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, composeUiNode$Companion$SetModifier$14);
                String qualityBadge = track.getQualityBadge();
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                TextKt.m227Text4IGK_g(qualityBadge, new LayoutWeightElement(Collections.coerceAtMost(1.0f, Float.MAX_VALUE), false), Color, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, m530copyp1EtxEg$default, composerImpl, 0, 3120, 55288);
                composerImpl.startReplaceGroup(471778399);
                if (track.isCueTrack()) {
                    TextKt.m227Text4IGK_g("CUE", null, Color, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, m530copyp1EtxEg$default, composerImpl, 6, 3072, 57338);
                }
                composerImpl2 = composerImpl;
                z2 = false;
                composerImpl2.end(false);
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = AudioSessionManager.currentRouteName$delegate;
                Dimension.m657SFIcon_UE9MAk(AudioSessionManager.getRouteSymbol(), null, 13, Color, null, composerImpl, 384, 18);
                z = true;
                composerImpl2.end(true);
            } else {
                composerImpl2 = composerImpl;
                z = true;
                z2 = false;
            }
            composerImpl2.end(z2);
            composerImpl2.end(z);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new SeekSectionKt$$ExternalSyntheticLambda6(track, i, 2);
        }
    }

    /* renamed from: TopBarImpl-RFMEUTM, reason: not valid java name */
    public static final void m662TopBarImplRFMEUTM(final String str, final boolean z, final Function0 function0, final Function2 function2, final Function2 function22, final Function3 function3, final long j, final Request.Builder builder, ComposerImpl composerImpl, final int i) {
        int i2;
        long j2 = j;
        composerImpl.startRestartGroup(-536502439);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changedInstance(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImpl.changedInstance(function22) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImpl.changedInstance(function3) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerImpl.changed(j2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerImpl.changed(builder) ? 8388608 : 4194304;
        }
        if ((4793491 & i2) == 4793490 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            float f = TopAppBarDefaults.TopAppBarExpandedHeight;
            long j3 = theme.accent;
            ColorScheme colorScheme = (ColorScheme) composerImpl.consume(ColorSchemeKt.LocalColorScheme);
            TopAppBarColors topAppBarColors = colorScheme.defaultTopAppBarColorsCached;
            if (topAppBarColors == null) {
                float f2 = TopAppBarSmallTokens.ContainerHeight;
                topAppBarColors = new TopAppBarColors(ColorSchemeKt.fromToken(colorScheme, 35), ColorSchemeKt.fromToken(colorScheme, TopAppBarSmallTokens.OnScrollContainerColor), ColorSchemeKt.fromToken(colorScheme, TopAppBarSmallTokens.LeadingIconColor), ColorSchemeKt.fromToken(colorScheme, TopAppBarSmallTokens.HeadlineColor), ColorSchemeKt.fromToken(colorScheme, TopAppBarSmallTokens.TrailingIconColor));
                colorScheme.defaultTopAppBarColorsCached = topAppBarColors;
            }
            if (j2 == 16) {
                j2 = topAppBarColors.containerColor;
            }
            long j4 = j2;
            long j5 = j2 != 16 ? j : topAppBarColors.scrolledContainerColor;
            long j6 = j3 != 16 ? j3 : topAppBarColors.navigationIconContentColor;
            long j7 = theme.textPrimary;
            if (j7 == 16) {
                j7 = topAppBarColors.titleContentColor;
            }
            long j8 = j7;
            if (j3 == 16) {
                j3 = topAppBarColors.actionIconContentColor;
            }
            TopAppBarColors topAppBarColors2 = new TopAppBarColors(j4, j5, j6, j8, j3);
            ComposableLambdaImpl rememberComposableLambda = ThreadMap_jvmKt.rememberComposableLambda(901929639, new MenusKt$ThemedMenu$1.AnonymousClass1(function2, 2, function0), composerImpl);
            WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
            LimitInsets limitInsets = new LimitInsets(Arrangement$End$1.current(composerImpl).safeDrawing, OffsetKt.Horizontal | 16);
            if (z) {
                composerImpl.startReplaceGroup(-1588459439);
                final int i3 = 0;
                AppBarKt.m200LargeTopAppBaroKE7A98(ThreadMap_jvmKt.rememberComposableLambda(-462029779, new Function2() { // from class: com.sonora.player.ui.common.ScaffoldKt$TopBarImpl$1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (i3) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                                    composerImpl2.skipToGroupEnd();
                                } else {
                                    Function2 function23 = function22;
                                    if (function23 != null) {
                                        composerImpl2.startReplaceGroup(-2013768020);
                                        function23.invoke(composerImpl2, 0);
                                        composerImpl2.end(false);
                                    } else {
                                        composerImpl2.startReplaceGroup(1997738859);
                                        TextKt.m227Text4IGK_g(str, null, 0L, 0L, null, FontWeight.Bold, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, composerImpl2, 196608, 3120, 120798);
                                        composerImpl2.end(false);
                                    }
                                }
                                break;
                            default:
                                ComposerImpl composerImpl3 = (ComposerImpl) obj;
                                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                                    composerImpl3.skipToGroupEnd();
                                } else {
                                    Function2 function24 = function22;
                                    if (function24 != null) {
                                        composerImpl3.startReplaceGroup(-2013751636);
                                        function24.invoke(composerImpl3, 0);
                                        composerImpl3.end(false);
                                    } else {
                                        composerImpl3.startReplaceGroup(1998247352);
                                        TextKt.m227Text4IGK_g(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(17, FontWeight.SemiBold, false, composerImpl3, 4), composerImpl3, 0, 3120, 55294);
                                        composerImpl3.end(false);
                                    }
                                }
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }, composerImpl), null, rememberComposableLambda, function3, 56, 124, limitInsets, topAppBarColors2, builder, composerImpl, ((i2 >> 6) & 7168) | 221574 | ((i2 << 3) & 234881024));
                composerImpl.end(false);
            } else {
                composerImpl.startReplaceGroup(-1587959812);
                final int i4 = 1;
                AppBarKt.m199CenterAlignedTopAppBarGHTll3U(ThreadMap_jvmKt.rememberComposableLambda(-1363697182, new Function2() { // from class: com.sonora.player.ui.common.ScaffoldKt$TopBarImpl$1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (i4) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                                    composerImpl2.skipToGroupEnd();
                                } else {
                                    Function2 function23 = function22;
                                    if (function23 != null) {
                                        composerImpl2.startReplaceGroup(-2013768020);
                                        function23.invoke(composerImpl2, 0);
                                        composerImpl2.end(false);
                                    } else {
                                        composerImpl2.startReplaceGroup(1997738859);
                                        TextKt.m227Text4IGK_g(str, null, 0L, 0L, null, FontWeight.Bold, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, composerImpl2, 196608, 3120, 120798);
                                        composerImpl2.end(false);
                                    }
                                }
                                break;
                            default:
                                ComposerImpl composerImpl3 = (ComposerImpl) obj;
                                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                                    composerImpl3.skipToGroupEnd();
                                } else {
                                    Function2 function24 = function22;
                                    if (function24 != null) {
                                        composerImpl3.startReplaceGroup(-2013751636);
                                        function24.invoke(composerImpl3, 0);
                                        composerImpl3.end(false);
                                    } else {
                                        composerImpl3.startReplaceGroup(1998247352);
                                        TextKt.m227Text4IGK_g(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(17, FontWeight.SemiBold, false, composerImpl3, 4), composerImpl3, 0, 3120, 55294);
                                        composerImpl3.end(false);
                                    }
                                }
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }, composerImpl), null, rememberComposableLambda, function3, 56, limitInsets, topAppBarColors2, builder, composerImpl, ((i2 >> 6) & 7168) | 24966 | (i2 & 29360128));
                composerImpl.end(false);
            }
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.common.ScaffoldKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    Bitmaps.m662TopBarImplRFMEUTM(str, z, function0, function2, function22, function3, j, builder, (ComposerImpl) obj, AnchoredGroupPath.updateChangedFlags(i | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x009d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r40.rememberedValue(), java.lang.Integer.valueOf(r10)) == false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TransportRow(int i, ComposerImpl composerImpl) {
        RepeatMode repeatMode;
        boolean z;
        long Color;
        String str;
        composerImpl.startRestartGroup(545818561);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            PlayerController player = App.getPlayer();
            AppSettings settings = App.getSettings();
            ThemeManager themeManager = (ThemeManager) composerImpl.consume(SonoraThemeKt.LocalThemeManager);
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            long m698getPlayerAccent0d7_KjU = themeManager.m698getPlayerAccent0d7_KjU();
            boolean glassControls = settings.getGlassControls();
            boolean playingState = player.getPlayingState();
            ShuffleMode shuffleMode = settings.getShuffleMode();
            RepeatMode repeatMode2 = settings.getRepeatMode();
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            FillElement fillElement = SizeKt.FillWholeMaxWidth;
            Modifier m92paddingVpY3zN4$default = OffsetKt.m92paddingVpY3zN4$default(fillElement, 0.0f, glassControls ? 6 : 0, 1);
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int i2 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m92paddingVpY3zN4$default);
            ComposeUiNode.Companion.getClass();
            Function0 function0 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(function0);
            } else {
                composerImpl.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
            AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$12);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting) {
                repeatMode = repeatMode2;
            } else {
                repeatMode = repeatMode2;
            }
            Scale$$ExternalSyntheticOutline0.m(i2, composerImpl, i2, composeUiNode$Companion$SetModifier$13);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetModifier;
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, composeUiNode$Companion$SetModifier$14);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            composerImpl.startReplaceGroup(-250874925);
            if (glassControls) {
                z = false;
                BoxKt.Box(DurationKt.glassPanel(boxScopeInstance.matchParentSize(), theme, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(30)), composerImpl, 0);
            } else {
                z = false;
            }
            composerImpl.end(z);
            Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(fillElement, glassControls ? 16 : 0, glassControls ? 10 : 14);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.SpaceBetween, Alignment.Companion.CenterVertically, composerImpl, 54);
            int i3 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, m91paddingVpY3zN4);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(function0);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$12);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i3))) {
                Scale$$ExternalSyntheticOutline0.m(i3, composerImpl, i3, composeUiNode$Companion$SetModifier$13);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, composeUiNode$Companion$SetModifier$14);
            String str2 = shuffleMode == ShuffleMode.albums ? "shuffle.circle" : "shuffle";
            float f = 22;
            long j = shuffleMode == ShuffleMode.off ? theme.textSecondary : m698getPlayerAccent0d7_KjU;
            String str3 = shuffleMode.label;
            composerImpl.startReplaceGroup(1344873413);
            boolean changedInstance = composerImpl.changedInstance(player);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (changedInstance || rememberedValue == obj) {
                rememberedValue = new RootViewKt$$ExternalSyntheticLambda4(player, 21);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            RepeatMode repeatMode3 = repeatMode;
            Contexts.m664PlayerIconButtonMVUSPp8(str2, f, j, null, 0.0f, str3, (Function0) rememberedValue, composerImpl, 48, 24);
            float f2 = 34;
            long j2 = theme.textPrimary;
            float f3 = 56;
            composerImpl.startReplaceGroup(1344880318);
            boolean changedInstance2 = composerImpl.changedInstance(player);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changedInstance2 || rememberedValue2 == obj) {
                rememberedValue2 = new RootViewKt$$ExternalSyntheticLambda4(player, 22);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            Contexts.m664PlayerIconButtonMVUSPp8("backward.fill", f2, j2, null, f3, "Previous", (Function0) rememberedValue2, composerImpl, 221238, 8);
            Modifier softShadow = SizeKt.m103size3ABfNKs(companion, 68);
            Color = ColorKt.Color(Color.m319getRedimpl(m698getPlayerAccent0d7_KjU), Color.m318getGreenimpl(m698getPlayerAccent0d7_KjU), Color.m316getBlueimpl(m698getPlayerAccent0d7_KjU), 0.4f, Color.m317getColorSpaceimpl(m698getPlayerAccent0d7_KjU));
            Intrinsics.checkNotNullParameter(softShadow, "$this$softShadow");
            Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(ClipKt.clip(ClipKt.drawWithCache(softShadow, new CoverArtViewKt$$ExternalSyntheticLambda0(Color, 14, 6, f2)), RoundedCornerShapeKt.CircleShape), m698getPlayerAccent0d7_KjU, ColorKt.RectangleShape);
            Role role = new Role(0);
            composerImpl.startReplaceGroup(1344891397);
            boolean changedInstance3 = composerImpl.changedInstance(player);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changedInstance3 || rememberedValue3 == obj) {
                rememberedValue3 = new RootViewKt$$ExternalSyntheticLambda4(player, 23);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            composerImpl.end(false);
            Modifier m38clickableXHw0xAI$default = ImageKt.m38clickableXHw0xAI$default(m34backgroundbw27NRU, false, null, role, (Function0) rememberedValue3, 3);
            MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
            int i4 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl, m38clickableXHw0xAI$default);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(function0);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$12);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i4))) {
                Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$13);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier3, composeUiNode$Companion$SetModifier$14);
            Dimension.m657SFIcon_UE9MAk(playingState ? "pause.fill" : "play.fill", OffsetKt.m89offsetVpY3zN4$default(playingState ? 0 : 2), 36, Contexts.m667isLight8_81llA(m698getPlayerAccent0d7_KjU) ? ColorKt.Color(Color.m319getRedimpl(r4), Color.m318getGreenimpl(r4), Color.m316getBlueimpl(r4), 0.85f, Color.m317getColorSpaceimpl(Color.Black)) : Color.White, playingState ? "Pause" : "Play", composerImpl, 384, 0);
            composerImpl.end(true);
            composerImpl.startReplaceGroup(1344920750);
            boolean changedInstance4 = composerImpl.changedInstance(player);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (changedInstance4 || rememberedValue4 == obj) {
                rememberedValue4 = new RootViewKt$$ExternalSyntheticLambda4(player, 24);
                composerImpl.updateRememberedValue(rememberedValue4);
            }
            composerImpl.end(false);
            Contexts.m664PlayerIconButtonMVUSPp8("forward.fill", f2, theme.textPrimary, null, f3, "Next", (Function0) rememberedValue4, composerImpl, 221238, 8);
            Intrinsics.checkNotNullParameter(repeatMode3, "<this>");
            int ordinal = repeatMode3.ordinal();
            if (ordinal == 0 || ordinal == 1) {
                str = "repeat";
            } else if (ordinal == 2) {
                str = "repeat.1";
            } else {
                if (ordinal != 3) {
                    throw new HttpException();
                }
                str = "stop.circle";
            }
            long j3 = repeatMode3 == RepeatMode.off ? theme.textSecondary : m698getPlayerAccent0d7_KjU;
            composerImpl.startReplaceGroup(1344930564);
            boolean changedInstance5 = composerImpl.changedInstance(player);
            Object rememberedValue5 = composerImpl.rememberedValue();
            if (changedInstance5 || rememberedValue5 == obj) {
                rememberedValue5 = new RootViewKt$$ExternalSyntheticLambda4(player, 25);
                composerImpl.updateRememberedValue(rememberedValue5);
            }
            composerImpl.end(false);
            Contexts.m664PlayerIconButtonMVUSPp8(str, f, j3, null, 0.0f, repeatMode3.label, (Function0) rememberedValue5, composerImpl, 48, 24);
            composerImpl.end(true);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new QueueViewKt$$ExternalSyntheticLambda0(i, 1);
        }
    }

    public static String badPositionIndex(int i, int i2, String str) {
        if (i < 0) {
            return Collections.lenientFormat("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return Collections.lenientFormat("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m("negative size: ", i2));
    }

    public static void checkArgument(String str, boolean z) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void checkElementIndex(int i, int i2) {
        String lenientFormat;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                lenientFormat = Collections.lenientFormat("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m("negative size: ", i2));
                }
                lenientFormat = Collections.lenientFormat("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(lenientFormat);
        }
    }

    public static void checkNotNull(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void checkPositionIndex(int i, int i2) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(badPositionIndex(i, i2, "index"));
        }
    }

    public static void checkPositionIndexes(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException((i < 0 || i > i3) ? badPositionIndex(i, i3, "start index") : (i2 < 0 || i2 > i3) ? badPositionIndex(i2, i3, "end index") : Collections.lenientFormat("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    public static void checkState(String str, boolean z) {
        if (!z) {
            throw new IllegalStateException(str);
        }
    }

    public static int dateCharacterOffset(String str, int i, int i2, boolean z) {
        while (i < i2) {
            char charAt = str.charAt(i);
            if (((charAt < ' ' && charAt != '\t') || charAt >= 127 || ('0' <= charAt && charAt < ':') || (('a' <= charAt && charAt < '{') || (('A' <= charAt && charAt < '[') || charAt == ':'))) == (!z)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static SafeParcelable deserializeFromIntentExtra(Intent intent, String str, Parcelable.Creator creator) {
        byte[] byteArrayExtra = intent.getByteArrayExtra(str);
        if (byteArrayExtra == null) {
            return null;
        }
        zzah.checkNotNull(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(byteArrayExtra, 0, byteArrayExtra.length);
        obtain.setDataPosition(0);
        SafeParcelable safeParcelable = (SafeParcelable) creator.createFromParcel(obtain);
        obtain.recycle();
        return safeParcelable;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0024, code lost:
    
        if (r2 == null) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static DriveError.Network fromNetworkError(IOException iOException) {
        int ordinal = networkProblem(iOException).ordinal();
        if (ordinal == 0) {
            return new DriveError.Network("No internet connection.");
        }
        if (ordinal == 1) {
            return new DriveError.Network("Google Drive took too long to answer.");
        }
        if (ordinal == 2) {
            return new DriveError.Network("The connection dropped. Try again.");
        }
        if (ordinal == 3) {
            return new DriveError.Network("Couldn't reach Google. Check your connection.");
        }
        if (ordinal != 4) {
            throw new HttpException();
        }
        String localizedMessage = iOException.getLocalizedMessage();
        if (localizedMessage != null) {
            if (StringsKt.isBlank(localizedMessage)) {
                localizedMessage = null;
            }
        }
        localizedMessage = "Network problem.";
        return new DriveError.Network(localizedMessage);
    }

    public static final int getAllocationByteCountCompat(Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (Exception unused) {
                int height = bitmap.getHeight() * bitmap.getWidth();
                Bitmap.Config config = bitmap.getConfig();
                return (config == Bitmap.Config.ALPHA_8 ? 1 : (config == Bitmap.Config.RGB_565 || config == Bitmap.Config.ARGB_4444) ? 2 : config == Bitmap.Config.RGBA_F16 ? 8 : 4) * height;
            }
        }
        throw new IllegalStateException(("Cannot obtain size for recycled bitmap: " + bitmap + " [" + bitmap.getWidth() + " x " + bitmap.getHeight() + "] + " + bitmap.getConfig()).toString());
    }

    public static Object getDone(Future future) {
        Object obj;
        if (!future.isDone()) {
            throw new IllegalStateException(Collections.lenientFormat("Future was expected to be done: %s", future));
        }
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static final Class getJavaClass(ClassReference classReference) {
        Class jClass = classReference.getJClass();
        Intrinsics.checkNotNull(jClass, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return jClass;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final Class getJavaObjectType(KClass kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        Class jClass = ((ClassBasedDeclarationContainer) kClass).getJClass();
        if (!jClass.isPrimitive()) {
            return jClass;
        }
        String name = jClass.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (!name.equals("double")) {
                }
                break;
            case 104431:
                if (!name.equals("int")) {
                }
                break;
            case 3039496:
                if (!name.equals("byte")) {
                }
                break;
            case 3052374:
                if (!name.equals("char")) {
                }
                break;
            case 3327612:
                if (!name.equals("long")) {
                }
                break;
            case 3625364:
                if (!name.equals("void")) {
                }
                break;
            case 64711720:
                if (!name.equals("boolean")) {
                }
                break;
            case 97526364:
                if (!name.equals("float")) {
                }
                break;
            case 109413500:
                if (!name.equals("short")) {
                }
                break;
        }
        return jClass;
    }

    public static boolean isCancellation(Exception exc) {
        return (exc instanceof CancellationException) || exc.equals(DriveError.Cancelled.INSTANCE);
    }

    public static List list(File file) {
        Object createFailure;
        try {
            createFailure = file.listFiles();
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        if (createFailure instanceof Result.Failure) {
            createFailure = null;
        }
        File[] fileArr = (File[]) createFailure;
        if (fileArr == null) {
            return null;
        }
        return ArraysKt.sortedWith(fileArr, new DriveNameOrder(3, new ZipFilesKt$buildIndex$$inlined$sortedBy$1(3)));
    }

    public static String message(Throwable th) {
        if (th instanceof DriveError) {
            return ((DriveError) th).getErrorDescription();
        }
        if (th instanceof CancellationException) {
            return "Cancelled.";
        }
        Throwable th2 = th;
        for (int i = 0; th2 != null && i < 6; i++) {
            String message = th2.getMessage();
            if (message == null) {
                message = "";
            }
            if (StringsKt.contains(message, "ENOSPC", false) || StringsKt.contains(message, "No space left", true)) {
                return "This phone is out of free space.";
            }
            th2 = th2.getCause();
        }
        if (th instanceof DriveDiskError) {
            String message2 = th.getMessage();
            return message2 == null ? "Couldn't save the file on this phone." : message2;
        }
        if (th instanceof IOException) {
            return fromNetworkError((IOException) th).getErrorDescription();
        }
        String localizedMessage = th.getLocalizedMessage();
        if (localizedMessage != null) {
            if (StringsKt.isBlank(localizedMessage)) {
                localizedMessage = null;
            }
            if (localizedMessage != null) {
                return localizedMessage;
            }
        }
        return "Something went wrong.";
    }

    public static DriveNetworkProblem networkProblem(IOException iOException) {
        boolean z = iOException instanceof DriveNoWifiException;
        DriveNetworkProblem driveNetworkProblem = DriveNetworkProblem.offline;
        if (z || (iOException instanceof UnknownHostException)) {
            return driveNetworkProblem;
        }
        if (iOException instanceof InterruptedIOException) {
            return DriveNetworkProblem.timedOut;
        }
        boolean z2 = iOException instanceof ConnectException;
        DriveNetworkProblem driveNetworkProblem2 = DriveNetworkProblem.cannotReach;
        if (z2 || (iOException instanceof NoRouteToHostException)) {
            String message = iOException.getMessage();
            if (message == null) {
                message = "";
            }
            if (StringsKt.contains(message, "ENETUNREACH", false) || StringsKt.contains(message, "Network is unreachable", true)) {
                return driveNetworkProblem;
            }
        } else if (!(iOException instanceof SSLHandshakeException) && !(iOException instanceof SSLPeerUnverifiedException)) {
            boolean z3 = iOException instanceof SocketException;
            DriveNetworkProblem driveNetworkProblem3 = DriveNetworkProblem.connectionLost;
            return (z3 || (iOException instanceof EOFException) || (iOException instanceof ProtocolException) || (iOException instanceof SSLException) || StringsKt__StringsJVMKt.startsWith(iOException.getClass().getName(), "okhttp3.internal.http2", false)) ? driveNetworkProblem3 : DriveNetworkProblem.other;
        }
        return driveNetworkProblem2;
    }

    public static Splitter parse(String statusLine) {
        int i;
        String str;
        Intrinsics.checkNotNullParameter(statusLine, "statusLine");
        boolean startsWith = StringsKt__StringsJVMKt.startsWith(statusLine, "HTTP/1.", false);
        Protocol protocol = Protocol.HTTP_1_0;
        if (startsWith) {
            i = 9;
            if (statusLine.length() < 9 || statusLine.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(statusLine));
            }
            int charAt = statusLine.charAt(7) - '0';
            if (charAt != 0) {
                if (charAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(statusLine));
                }
                protocol = Protocol.HTTP_1_1;
            }
        } else {
            if (!StringsKt__StringsJVMKt.startsWith(statusLine, "ICY ", false)) {
                throw new ProtocolException("Unexpected status line: ".concat(statusLine));
            }
            i = 4;
        }
        int i2 = i + 3;
        if (statusLine.length() < i2) {
            throw new ProtocolException("Unexpected status line: ".concat(statusLine));
        }
        try {
            String substring = statusLine.substring(i, i2);
            Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            int parseInt = Integer.parseInt(substring);
            if (statusLine.length() <= i2) {
                str = "";
            } else {
                if (statusLine.charAt(i2) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(statusLine));
                }
                str = statusLine.substring(i + 4);
                Intrinsics.checkNotNullExpressionValue(str, "this as java.lang.String).substring(startIndex)");
            }
            return new Splitter(protocol, parseInt, str, 17);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: ".concat(statusLine));
        }
    }

    public static long parseExpires(String str, int i) {
        int dateCharacterOffset = dateCharacterOffset(str, 0, i, false);
        Matcher matcher = Cookie.TIME_PATTERN.matcher(str);
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        while (dateCharacterOffset < i) {
            int dateCharacterOffset2 = dateCharacterOffset(str, dateCharacterOffset + 1, i, true);
            matcher.region(dateCharacterOffset, dateCharacterOffset2);
            if (i3 == -1 && matcher.usePattern(Cookie.TIME_PATTERN).matches()) {
                String group = matcher.group(1);
                Intrinsics.checkNotNullExpressionValue(group, "matcher.group(1)");
                i3 = Integer.parseInt(group);
                String group2 = matcher.group(2);
                Intrinsics.checkNotNullExpressionValue(group2, "matcher.group(2)");
                i6 = Integer.parseInt(group2);
                String group3 = matcher.group(3);
                Intrinsics.checkNotNullExpressionValue(group3, "matcher.group(3)");
                i7 = Integer.parseInt(group3);
            } else if (i4 == -1 && matcher.usePattern(Cookie.DAY_OF_MONTH_PATTERN).matches()) {
                String group4 = matcher.group(1);
                Intrinsics.checkNotNullExpressionValue(group4, "matcher.group(1)");
                i4 = Integer.parseInt(group4);
            } else {
                if (i5 == -1) {
                    Pattern pattern = Cookie.MONTH_PATTERN;
                    if (matcher.usePattern(pattern).matches()) {
                        String group5 = matcher.group(1);
                        Intrinsics.checkNotNullExpressionValue(group5, "matcher.group(1)");
                        Locale US = Locale.US;
                        Intrinsics.checkNotNullExpressionValue(US, "US");
                        String lowerCase = group5.toLowerCase(US);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                        String pattern2 = pattern.pattern();
                        Intrinsics.checkNotNullExpressionValue(pattern2, "MONTH_PATTERN.pattern()");
                        i5 = StringsKt.indexOf$default((CharSequence) pattern2, lowerCase, 0, false, 6) / 4;
                    }
                }
                if (i2 == -1 && matcher.usePattern(Cookie.YEAR_PATTERN).matches()) {
                    String group6 = matcher.group(1);
                    Intrinsics.checkNotNullExpressionValue(group6, "matcher.group(1)");
                    i2 = Integer.parseInt(group6);
                }
            }
            dateCharacterOffset = dateCharacterOffset(str, dateCharacterOffset2 + 1, i, false);
        }
        if (70 <= i2 && i2 < 100) {
            i2 += 1900;
        }
        if (i2 >= 0 && i2 < 70) {
            i2 += 2000;
        }
        if (i2 < 1601) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i5 == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (1 > i4 || i4 >= 32) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i3 < 0 || i3 >= 24) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i6 < 0 || i6 >= 60) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i7 < 0 || i7 >= 60) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(Util.UTC);
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i2);
        gregorianCalendar.set(2, i5 - 1);
        gregorianCalendar.set(5, i4);
        gregorianCalendar.set(11, i3);
        gregorianCalendar.set(12, i6);
        gregorianCalendar.set(13, i7);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }

    public static final Object startUndispatchedOrReturn(ScopeCoroutine scopeCoroutine, ScopeCoroutine scopeCoroutine2, Function2 function2) {
        Object completedExceptionally;
        Object makeCompletingOnce$kotlinx_coroutines_core;
        try {
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(2, function2);
            completedExceptionally = function2.invoke(scopeCoroutine2, scopeCoroutine);
        } catch (Throwable th) {
            completedExceptionally = new CompletedExceptionally(th, false);
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (completedExceptionally == coroutineSingletons || (makeCompletingOnce$kotlinx_coroutines_core = scopeCoroutine.makeCompletingOnce$kotlinx_coroutines_core(completedExceptionally)) == JobKt.COMPLETING_WAITING_CHILDREN) {
            return coroutineSingletons;
        }
        if (makeCompletingOnce$kotlinx_coroutines_core instanceof CompletedExceptionally) {
            throw ((CompletedExceptionally) makeCompletingOnce$kotlinx_coroutines_core).cause;
        }
        return JobKt.unboxState(makeCompletingOnce$kotlinx_coroutines_core);
    }

    public static void visit(List list, String str, int i, Set set, Function0 function0, ArrayList arrayList) {
        List list2;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            if (((Boolean) function0.invoke()).booleanValue()) {
                return;
            }
            String name = file.getName();
            Intrinsics.checkNotNull(name);
            if (!StringsKt__StringsJVMKt.startsWith(name, ".", false)) {
                if (str.length() != 0) {
                    name = ErrorCode$EnumUnboxingLocalUtility.m(str, "/", name);
                }
                String str2 = name;
                if (!file.isDirectory()) {
                    Intrinsics.checkNotNull(str2);
                    arrayList.add(new FolderWalker$Entry(file, str2));
                } else if (!set.contains(str2) && i < 48 && (list2 = list(file)) != null) {
                    Intrinsics.checkNotNull(str2);
                    visit(list2, str2, i + 1, set, function0, arrayList);
                }
            }
        }
    }

    public static ArrayList walk(File root, Set skipFolders, Function0 isCancelled) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(skipFolders, "skipFolders");
        Intrinsics.checkNotNullParameter(isCancelled, "isCancelled");
        List list = list(root);
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        visit(list, "", 0, skipFolders, isCancelled, arrayList);
        return arrayList;
    }

    public static void checkArgument(long j, String str, boolean z) {
        if (!z) {
            throw new IllegalArgumentException(Collections.lenientFormat(str, Long.valueOf(j)));
        }
    }
}
