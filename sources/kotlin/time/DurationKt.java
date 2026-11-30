package kotlin.time;

import android.net.Uri;
import android.os.Environment;
import android.os.Looper;
import android.provider.DocumentsContract;
import androidx.collection.internal.Lock;
import androidx.compose.animation.Scale;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.VisibilityThresholdsKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScopeImpl;
import androidx.compose.foundation.lazy.LazyListAnimateScrollScope;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimateItemElement;
import androidx.compose.foundation.selection.ToggleableKt$toggleable$2;
import androidx.compose.foundation.shape.PercentCornerSize;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AppBarKt$settleAppBar$2;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SheetState$Companion$Saver$1;
import androidx.compose.material3.SheetState$anchoredDraggableState$1;
import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderDefaults;
import androidx.compose.material3.SliderKt;
import androidx.compose.material3.SwipeToDismissBoxKt;
import androidx.compose.material3.SwipeToDismissBoxState;
import androidx.compose.material3.SwipeToDismissBoxValue;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.pulltorefresh.PullToRefreshKt;
import androidx.compose.material3.pulltorefresh.PullToRefreshKt$rememberPullToRefreshState$1;
import androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.ZIndexElement;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusTraversalKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$2$1;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.extractor.ts.TsUtil;
import coil.ImageLoaders;
import coil.disk.DiskLruCache$$ExternalSyntheticLambda0;
import coil.network.HttpException;
import coil.request.RequestService;
import coil.size.Dimension;
import coil.util.Bitmaps;
import coil.util.Collections;
import coil.util.Contexts;
import coil.util.Lifecycles;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.internal.zzah;
import com.google.android.gms.signin.zaa;
import com.google.android.gms.tasks.TaskExecutors;
import com.google.android.gms.tasks.zzh;
import com.google.android.gms.tasks.zzl;
import com.google.android.gms.tasks.zzr;
import com.google.android.gms.tasks.zzt;
import com.google.android.gms.tasks.zzw;
import com.google.common.primitives.Ints$IntArrayAsList;
import com.google.common.primitives.Longs$AsciiDigits;
import com.sonora.player.App;
import com.sonora.player.App$$ExternalSyntheticLambda3;
import com.sonora.player.MainActivityKt$$ExternalSyntheticLambda0;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.audio.QueueModel$$ExternalSyntheticLambda2;
import com.sonora.player.library.DuplicateAnswer;
import com.sonora.player.library.DuplicateCopiesSummary;
import com.sonora.player.library.DuplicateDoubt;
import com.sonora.player.library.DuplicateFinder;
import com.sonora.player.library.DuplicateMemory;
import com.sonora.player.library.DuplicateQuestion;
import com.sonora.player.library.FolderRoot;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.MergedSongGroup;
import com.sonora.player.library.Track;
import com.sonora.player.tags.ID3TagWriter$$ExternalSyntheticLambda3;
import com.sonora.player.tags.online.LookupHint;
import com.sonora.player.tags.online.LookupSource;
import com.sonora.player.tags.online.TagLookupCandidate;
import com.sonora.player.ui.browse.BrowseLogic;
import com.sonora.player.ui.browse.BrowseViewsKt$$ExternalSyntheticLambda16;
import com.sonora.player.ui.browse.BrowseViewsKt$$ExternalSyntheticLambda7;
import com.sonora.player.ui.browse.BrowseViewsKt$AlbumSheet$1;
import com.sonora.player.ui.browse.BrowseViewsKt$AlbumsView$3;
import com.sonora.player.ui.browse.ComposableSingletons$DuplicatesViewKt;
import com.sonora.player.ui.browse.DuplicatesViewKt$Ask$6$3;
import com.sonora.player.ui.browse.DuplicatesViewKt$BigButton$1;
import com.sonora.player.ui.browse.DuplicatesViewKt$DuplicateBanner$1;
import com.sonora.player.ui.browse.FileDeletion;
import com.sonora.player.ui.browse.RootViewKt$$ExternalSyntheticLambda14;
import com.sonora.player.ui.browse.SearchViewKt$SearchView$4;
import com.sonora.player.ui.browse.TrackActionsKt$$ExternalSyntheticLambda15;
import com.sonora.player.ui.common.AlertButton;
import com.sonora.player.ui.common.ButtonRole;
import com.sonora.player.ui.common.ComponentsKt;
import com.sonora.player.ui.common.ControlsKt$$ExternalSyntheticLambda15;
import com.sonora.player.ui.common.ControlsKt$$ExternalSyntheticLambda2;
import com.sonora.player.ui.common.ControlsKt$$ExternalSyntheticLambda7;
import com.sonora.player.ui.common.ControlsKt$$ExternalSyntheticLambda8;
import com.sonora.player.ui.common.ControlsKt$PullToRefresh$3;
import com.sonora.player.ui.common.ControlsKt$SwipeToDeleteRow$1;
import com.sonora.player.ui.common.ControlsKt$SwipeToDeleteRow$2;
import com.sonora.player.ui.common.ControlsKt$ThemedSlider$1$4;
import com.sonora.player.ui.common.DialogsKt;
import com.sonora.player.ui.common.DialogsKt$ThemedAlert$2;
import com.sonora.player.ui.common.Haptics;
import com.sonora.player.ui.common.ListsKt;
import com.sonora.player.ui.common.ListsKt$$ExternalSyntheticLambda1;
import com.sonora.player.ui.common.ListsKt$$ExternalSyntheticLambda14;
import com.sonora.player.ui.common.ListsKt$$ExternalSyntheticLambda2;
import com.sonora.player.ui.common.ListsKt$section$1;
import com.sonora.player.ui.common.ListsKt$sectionItems$1;
import com.sonora.player.ui.common.MenuBuilder;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda2;
import com.sonora.player.ui.common.MenusKt$MenuEntries$1$1;
import com.sonora.player.ui.common.MenusKt$ThemedMenu$1;
import com.sonora.player.ui.common.SheetsKt$$ExternalSyntheticLambda3;
import com.sonora.player.ui.common.SheetsKt$ThemedSheet$1;
import com.sonora.player.ui.common.SonoraThemeKt;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.common.ThemedButtonStyle;
import com.sonora.player.ui.drive.DriveBrowserViewKt$DriveBrowserView$3$2$1$1$5;
import com.sonora.player.ui.dsp.DSPHomeViewKt$SpatialCard$2$1;
import com.sonora.player.ui.dsp.DspEntryKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.dsp.DspPartsKt$$ExternalSyntheticLambda1;
import com.sonora.player.ui.dsp.DspPartsKt$$ExternalSyntheticLambda8;
import com.sonora.player.ui.dsp.DspPartsKt$ToggleCard$1;
import com.sonora.player.ui.dsp.EqualizerViewKt$BandDetail$2;
import com.sonora.player.ui.player.ArtworkPagerMath$Outcome;
import com.sonora.player.ui.tags.AutoTagModel;
import com.sonora.player.ui.tags.AutoTagViewKt$$ExternalSyntheticLambda1;
import com.sonora.player.ui.tags.AutoTagViewKt$$ExternalSyntheticLambda2;
import com.sonora.player.ui.tags.AutoTagViewKt$AutoTagView$1$1;
import com.sonora.player.ui.tags.LyricsViewKt$$ExternalSyntheticLambda1;
import com.sonora.player.ui.tags.LyricsViewKt$$ExternalSyntheticLambda3;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.IDN;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UIntArray;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.enums.EnumEntriesList;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedDoubleRange;
import kotlin.ranges.ClosedFloatRange;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.time.DurationKt;
import kotlinx.coroutines.CoroutineContextKt$$ExternalSyntheticLambda0;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.serialization.json.ClassDiscriminatorMode;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.json.JsonImpl;
import okhttp3.internal.Util;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import okio.Buffer;
import okio.Okio;
import okio.Path;
import sh.calvin.reorderable.AbsolutePixelPadding;
import sh.calvin.reorderable.ReorderableLazyCollectionDefaults;
import sh.calvin.reorderable.ReorderableLazyListKt$$ExternalSyntheticLambda0;
import sh.calvin.reorderable.ReorderableLazyListKt$$ExternalSyntheticLambda4;
import sh.calvin.reorderable.ReorderableLazyListKt$$ExternalSyntheticLambda5;
import sh.calvin.reorderable.ReorderableLazyListState;
import sh.calvin.reorderable.Scroller;
import sh.calvin.reorderable.ScrollerKt$$ExternalSyntheticLambda0;

/* loaded from: classes.dex */
public abstract class DurationKt {
    /* JADX WARN: Code restructure failed: missing block: B:128:0x02cf, code lost:
    
        if (r11 == r15) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0172, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r57.rememberedValue(), java.lang.Integer.valueOf(r15)) == false) goto L96;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Ask(final DuplicateQuestion duplicateQuestion, final Track track, final Track track2, final int i, final boolean z, final Function1 function1, final Function1 function12, final Function1 function13, final Function0 function0, ComposerImpl composerImpl, final int i2) {
        int i3;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1;
        String str;
        String str2;
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1;
        NeverEqualPolicy neverEqualPolicy;
        Modifier composed;
        Function1 function14;
        composerImpl.startRestartGroup(-55111741);
        if ((i2 & 6) == 0) {
            i3 = i2 | (composerImpl.changed(duplicateQuestion) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerImpl.changed(track) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerImpl.changed(track2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= composerImpl.changed(i) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= composerImpl.changed(z) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= composerImpl.changedInstance(function1) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= composerImpl.changedInstance(function12) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= composerImpl.changedInstance(function13) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i3 |= composerImpl.changedInstance(function0) ? 67108864 : 33554432;
        }
        int i4 = i3;
        if ((i4 & 38347923) == 38347922 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            composerImpl.startReplaceGroup(2113375361);
            boolean z2 = ((i4 & 112) == 32) | ((i4 & 896) == 256);
            Object rememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy2 = Composer$Companion.Empty;
            if (z2 || rememberedValue == neverEqualPolicy2) {
                rememberedValue = Boolean.valueOf(DuplicateFinder.isBetter(track, track2));
                composerImpl.updateRememberedValue(rememberedValue);
            }
            boolean booleanValue = ((Boolean) rememberedValue).booleanValue();
            composerImpl.end(false);
            Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
            Arrangement.SpacedAligned spacedAligned = new Arrangement.SpacedAligned(4);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(spacedAligned, horizontal, composerImpl, 6);
            int i5 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, companion);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$12);
            } else {
                composerImpl.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetMeasurePolicy;
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, composeUiNode$Companion$SetModifier$12);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$13);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting) {
                composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$12;
            } else {
                composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$12;
            }
            Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$14);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15 = ComposeUiNode.Companion.SetModifier;
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, composeUiNode$Companion$SetModifier$15);
            TextKt.m227Text4IGK_g("Are these the same song?", null, theme.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(22, FontWeight.Bold, false, composerImpl, 4), composerImpl, 6, 0, 65530);
            DuplicateDoubt duplicateDoubt = duplicateQuestion.doubt;
            int ordinal = duplicateDoubt.ordinal();
            if (ordinal == 0) {
                str = "Same song on two albums";
            } else if (ordinal == 1) {
                str = "Same song, slightly different length";
            } else if (ordinal == 2) {
                str = "Same song with an extra label";
            } else if (ordinal == 3) {
                str = "Artist written differently";
            } else if (ordinal == 4) {
                str = "Artist missing";
            } else {
                if (ordinal != 5) {
                    throw new HttpException();
                }
                str = "Twice on the same album";
            }
            int ordinal2 = duplicateDoubt.ordinal();
            if (ordinal2 == 0) {
                str2 = "The title, artist and length match, but the album is different.";
            } else if (ordinal2 == 1) {
                str2 = "The title and artist match, but one file is a few seconds longer.";
            } else if (ordinal2 == 2) {
                str2 = "One title has an extra note, such as “Remastered” or “From …”.";
            } else if (ordinal2 == 3) {
                str2 = "The main artist matches, but the artist line is not written the same way.";
            } else if (ordinal2 == 4) {
                str2 = "The title and length match, but the artist is missing on at least one file.";
            } else {
                if (ordinal2 != 5) {
                    throw new HttpException();
                }
                str2 = "Both are on the same album, with different track numbers.";
            }
            TextKt.m227Text4IGK_g(ErrorCode$EnumUnboxingLocalUtility.m(str, ". ", str2), null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(14, null, false, composerImpl, 6), composerImpl, 0, 0, 65530);
            composerImpl.startReplaceGroup(-65966280);
            if (i > 1) {
                layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$12;
                TextKt.m227Text4IGK_g(ErrorCode$EnumUnboxingLocalUtility.m(" to review", i), null, theme.accent, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(12, FontWeight.Medium, false, composerImpl, 4), composerImpl, 0, 0, 65530);
            } else {
                layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$12;
            }
            composerImpl.end(false);
            composerImpl.end(true);
            String str3 = booleanValue ? "Better quality — this one is kept if you merge" : null;
            composerImpl.startReplaceGroup(2113397414);
            int i6 = 3670016 & i4;
            boolean z3 = i6 == 1048576;
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (z3) {
                neverEqualPolicy = neverEqualPolicy2;
            } else {
                neverEqualPolicy = neverEqualPolicy2;
            }
            rememberedValue2 = new ControlsKt$$ExternalSyntheticLambda7(1, function12);
            composerImpl.updateRememberedValue(rememberedValue2);
            composerImpl.end(false);
            SongCopyCard(track, str3, (Function0) rememberedValue2, composerImpl, (i4 >> 3) & 14);
            String str4 = booleanValue ? null : "Better quality — this one is kept if you merge";
            composerImpl.startReplaceGroup(2113400582);
            boolean z4 = i6 == 1048576;
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (z4 || rememberedValue3 == neverEqualPolicy) {
                rememberedValue3 = new ControlsKt$$ExternalSyntheticLambda7(2, function12);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            composerImpl.end(false);
            SongCopyCard(track2, str4, (Function0) rememberedValue3, composerImpl, (i4 >> 6) & 14);
            FillElement fillElement = SizeKt.FillWholeMaxWidth;
            Modifier m740cardBackgroundwH6b6FI$default = m740cardBackgroundwH6b6FI$default(fillElement, theme);
            Role role = new Role(2);
            composerImpl.startReplaceGroup(2113406589);
            boolean z5 = (458752 & i4) == 131072;
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (z5 || rememberedValue4 == neverEqualPolicy) {
                rememberedValue4 = new DspPartsKt$$ExternalSyntheticLambda1(1, function1);
                composerImpl.updateRememberedValue(rememberedValue4);
            }
            composerImpl.end(false);
            composed = Actual_jvmKt.composed(m740cardBackgroundwH6b6FI$default, new ToggleableKt$toggleable$2(z, true, role, (Function1) rememberedValue4));
            float f = 12;
            Modifier m90padding3ABfNKs = OffsetKt.m90padding3ABfNKs(composed, f);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
            int i7 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, m90padding3ABfNKs);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$16 = composeUiNode$Companion$SetModifier$1;
            AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, composeUiNode$Companion$SetModifier$16);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$13);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i7))) {
                Scale$$ExternalSyntheticOutline0.m(i7, composerImpl, i7, composeUiNode$Companion$SetModifier$14);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, composeUiNode$Companion$SetModifier$15);
            Modifier weight = RowScopeInstance.INSTANCE.weight(companion, 1.0f, true);
            float f2 = 2;
            ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(f2), horizontal, composerImpl, 6);
            int i8 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl, weight);
            composerImpl.startReusableNode();
            NeverEqualPolicy neverEqualPolicy3 = neverEqualPolicy;
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$16);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$13);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i8))) {
                Scale$$ExternalSyntheticOutline0.m(i8, composerImpl, i8, composeUiNode$Companion$SetModifier$14);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier3, composeUiNode$Companion$SetModifier$15);
            TextKt.m227Text4IGK_g("Remember for similar songs", null, theme.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(15, null, false, composerImpl, 6), composerImpl, 6, 0, 65530);
            TextKt.m227Text4IGK_g(Scale$$ExternalSyntheticOutline0.m("Give the same answer, without asking, for all ", duplicateDoubt.getSimilarCases(), "."), null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(12, null, false, composerImpl, 6), composerImpl, 0, 0, 65530);
            composerImpl.end(true);
            OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(f));
            ListsKt.ThemedSwitch(z, null, false, composerImpl, ((i4 >> 12) & 14) | 48, 12);
            composerImpl.end(true);
            ColumnMeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(10), Alignment.Companion.CenterHorizontally, composerImpl, 54);
            int i9 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope4 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier4 = Actual_jvmKt.materializeModifier(composerImpl, fillElement);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy3, composeUiNode$Companion$SetModifier$16);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope4, composeUiNode$Companion$SetModifier$13);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i9))) {
                Scale$$ExternalSyntheticOutline0.m(i9, composerImpl, i9, composeUiNode$Companion$SetModifier$14);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier4, composeUiNode$Companion$SetModifier$15);
            composerImpl.startReplaceGroup(-65922599);
            int i10 = i4 & 29360128;
            boolean z6 = i10 == 8388608;
            Object rememberedValue5 = composerImpl.rememberedValue();
            if (z6 || rememberedValue5 == neverEqualPolicy3) {
                function14 = function13;
                rememberedValue5 = new ControlsKt$$ExternalSyntheticLambda7(3, function14);
                composerImpl.updateRememberedValue(rememberedValue5);
            } else {
                function14 = function13;
            }
            composerImpl.end(false);
            BigButton("Same Song — Merge", "arrow.triangle.merge", true, (Function0) rememberedValue5, composerImpl, 438);
            composerImpl.startReplaceGroup(-65918724);
            boolean z7 = i10 == 8388608;
            Object rememberedValue6 = composerImpl.rememberedValue();
            if (z7 || rememberedValue6 == neverEqualPolicy3) {
                rememberedValue6 = new ControlsKt$$ExternalSyntheticLambda7(4, function14);
                composerImpl.updateRememberedValue(rememberedValue6);
            }
            composerImpl.end(false);
            BigButton("Different Songs — Keep Both", "square.split.2x1", false, (Function0) rememberedValue6, composerImpl, 438);
            PlainButton(function0, OffsetKt.m94paddingqDBjuR0$default(companion, 0.0f, f2, 0.0f, 0.0f, 13), false, null, ThreadMap_jvmKt.rememberComposableLambda(-1005200794, new DuplicatesViewKt$Ask$6$3(theme, 0), composerImpl), composerImpl, ((i4 >> 24) & 14) | 24624, 12);
            composerImpl.end(true);
            TextKt.m227Text4IGK_g("Merging never deletes a file. Sonora shows the song once, plays the better-quality copy and hides the other. Your answer is remembered, and you can separate merged songs again in Settings › Duplicate Songs.", null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(12, null, false, composerImpl, 6), composerImpl, 6, 0, 65530);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.browse.DuplicatesViewKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    DurationKt.Ask(DuplicateQuestion.this, track, track2, i, z, function1, function12, function13, function0, (ComposerImpl) obj, AnchoredGroupPath.updateChangedFlags(i2 | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void AutoTagView(String initialQuery, boolean z, LookupHint lookupHint, Function2 onPick, Function0 onDismiss, ComposerImpl composerImpl, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(initialQuery, "initialQuery");
        Intrinsics.checkNotNullParameter(onPick, "onPick");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        composerImpl.startRestartGroup(-819104115);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(initialQuery) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(lookupHint) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changedInstance(onPick) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImpl.changedInstance(onDismiss) ? 16384 : 8192;
        }
        if ((i2 & 9363) == 9362 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            composerImpl.startReplaceGroup(-967767085);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (rememberedValue == obj) {
                rememberedValue = new AutoTagModel(initialQuery, lookupHint);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            AutoTagModel autoTagModel = (AutoTagModel) rememberedValue;
            composerImpl.end(false);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (rememberedValue2 == obj) {
                rememberedValue2 = Transition$$ExternalSyntheticOutline0.m(AnchoredGroupPath.createCompositionCoroutineScope(composerImpl), composerImpl);
            }
            ContextScope contextScope = ((CompositionScopedCoroutineScopeCanceller) rememberedValue2).coroutineScope;
            Unit unit = Unit.INSTANCE;
            composerImpl.startReplaceGroup(-967760580);
            boolean changedInstance = composerImpl.changedInstance(autoTagModel) | composerImpl.changedInstance(contextScope);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue3 == obj) {
                rememberedValue3 = new AutoTagViewKt$AutoTagView$1$1(autoTagModel, contextScope, null);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            composerImpl.end(false);
            AnchoredGroupPath.LaunchedEffect(composerImpl, unit, (Function2) rememberedValue3);
            Collections.ThemedSheet(onDismiss, null, null, false, "Auto-fill", null, null, null, false, false, null, ThreadMap_jvmKt.rememberComposableLambda(1285283148, new MenusKt$MenuEntries$1$1(5, autoTagModel), composerImpl), ThreadMap_jvmKt.rememberComposableLambda(-162723699, new MenusKt$ThemedMenu$1.AnonymousClass1(autoTagModel, 10, contextScope), composerImpl), false, false, ThreadMap_jvmKt.rememberComposableLambda(-738883392, new ListsKt$section$1(autoTagModel, contextScope, z, onPick), composerImpl), composerImpl, ((i2 >> 12) & 14) | 24576, 197040, 26606);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new ListsKt$$ExternalSyntheticLambda2(initialQuery, z, lookupHint, onPick, onDismiss, i);
        }
    }

    public static final void BigButton(String str, String str2, boolean z, Function0 function0, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-1342852625);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changedInstance(function0) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            RoundedCornerShape m129RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(12);
            PlainButton(function0, ImageKt.m34backgroundbw27NRU(SizeKt.FillWholeMaxWidth, z ? theme.accent : ColorKt.Color(Color.m319getRedimpl(r8), Color.m318getGreenimpl(r8), Color.m316getBlueimpl(r8), 0.16f, Color.m317getColorSpaceimpl(theme.accent)), m129RoundedCornerShape0680j_4), false, m129RoundedCornerShape0680j_4, ThreadMap_jvmKt.rememberComposableLambda(-451879195, new DuplicatesViewKt$BigButton$1(z ? Contexts.m665getContentOnTop8_81llA(theme.accent) : theme.accent, str2, str), composerImpl), composerImpl, ((i2 >> 9) & 14) | 24576, 4);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DspPartsKt$$ExternalSyntheticLambda8(str, str2, z, function0, i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c7, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r38.rememberedValue(), java.lang.Integer.valueOf(r11)) == false) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void CopyLine(final Track track, String str, final boolean z, final Function0 function0, ComposerImpl composerImpl, int i) {
        int i2;
        MediaLibrary mediaLibrary;
        long Color;
        composerImpl.startRestartGroup(1816381706);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(track) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changedInstance(function0) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            MediaLibrary library = App.getLibrary();
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            float f = 2;
            Modifier m92paddingVpY3zN4$default = OffsetKt.m92paddingVpY3zN4$default(SizeKt.FillWholeMaxWidth, 0.0f, f, 1);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.Top, composerImpl, 48);
            int i3 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m92paddingVpY3zN4$default);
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
            Scale$$ExternalSyntheticOutline0.m(i3, composerImpl, i3, composeUiNode$Companion$SetModifier$13);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetModifier;
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, composeUiNode$Companion$SetModifier$14);
            Modifier weight = RowScopeInstance.INSTANCE.weight(companion, 1.0f, true);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(f), Alignment.Companion.Start, composerImpl, 6);
            int i4 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, weight);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(function02);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$12);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i4))) {
                Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$13);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, composeUiNode$Companion$SetModifier$14);
            final MediaLibrary mediaLibrary2 = mediaLibrary;
            int i5 = i2;
            TextKt.m227Text4IGK_g(str, null, z ? theme.accent : theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(11, FontWeight.SemiBold, false, composerImpl, 4), composerImpl, (i2 >> 3) & 14, 0, 65530);
            TextKt.m227Text4IGK_g(track.getFileName(), null, theme.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(13, null, false, composerImpl, 6), composerImpl, 0, 3120, 55290);
            TextKt.m227Text4IGK_g(placeOf(track), null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(11, null, false, composerImpl, 6), composerImpl, 0, 3120, 55290);
            ArrayList mutableListOf = CollectionsKt__CollectionsKt.mutableListOf(Lifecycles.getTimecode(track.duration), track.getQualityBadge());
            long j = track.fileSize;
            if (j > 0) {
                mutableListOf.add(Lifecycles.getByteSize(j));
            }
            String joinToString$default = CollectionsKt.joinToString$default(mutableListOf, " · ", null, null, null, 62);
            TextStyle system = ImageLoaders.system(11, null, false, composerImpl, 6);
            Color = ColorKt.Color(Color.m319getRedimpl(r6), Color.m318getGreenimpl(r6), Color.m316getBlueimpl(r6), 0.8f, Color.m317getColorSpaceimpl(theme.textSecondary));
            TextKt.m227Text4IGK_g(joinToString$default, null, Color, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, system, composerImpl, 0, 3120, 55290);
            composerImpl.end(true);
            OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(4));
            composerImpl.startReplaceGroup(-878587387);
            boolean changedInstance = ((i5 & 14) == 4) | ((i5 & 896) == 256) | composerImpl.changedInstance(mediaLibrary2) | ((i5 & 7168) == 2048);
            Object rememberedValue = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new Function1() { // from class: com.sonora.player.ui.browse.DuplicatesViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        MenuBuilder MenuButton = (MenuBuilder) obj;
                        Intrinsics.checkNotNullParameter(MenuButton, "$this$MenuButton");
                        if (!z) {
                            final MediaLibrary mediaLibrary3 = mediaLibrary2;
                            final Track track2 = track;
                            final int i6 = 0;
                            MenuBuilder.item$default(MenuButton, "Keep This One Instead", "checkmark.circle", false, false, false, new Function0() { // from class: com.sonora.player.ui.browse.DuplicatesViewKt$$ExternalSyntheticLambda6
                                /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Map] */
                                /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object, java.util.Map] */
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Track track3;
                                    Track track4;
                                    switch (i6) {
                                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                            MediaLibrary mediaLibrary4 = mediaLibrary3;
                                            String id = track2.id;
                                            Intrinsics.checkNotNullParameter(id, "id");
                                            String str2 = (String) mediaLibrary4.keeperOfHidden.get(id);
                                            if (str2 != null && (track3 = mediaLibrary4.track(id)) != null) {
                                                ArrayList mergedCopies = mediaLibrary4.mergedCopies(str2);
                                                HashSet hashSet = new HashSet();
                                                Iterator it = mergedCopies.iterator();
                                                while (true) {
                                                    boolean hasNext = it.hasNext();
                                                    ExecutorService executorService = MediaLibrary.saveQueue;
                                                    if (hasNext) {
                                                        hashSet.add(Okio.tagOverrideKey((Track) it.next()));
                                                    } else {
                                                        DuplicateMemory duplicateMemory = mediaLibrary4.getDuplicateMemory();
                                                        List list = duplicateMemory.preferredKeepers;
                                                        ArrayList arrayList = new ArrayList();
                                                        for (Object obj2 : list) {
                                                            if (!hashSet.contains((String) obj2)) {
                                                                arrayList.add(obj2);
                                                            }
                                                        }
                                                        mediaLibrary4.setDuplicateMemory(DuplicateMemory.copy$default(duplicateMemory, false, null, null, null, CollectionsKt.plus(Okio.tagOverrideKey(track3), arrayList), 15));
                                                        mediaLibrary4.saveDuplicates();
                                                        mediaLibrary4.reconcileDuplicates();
                                                        mediaLibrary4.save();
                                                    }
                                                }
                                            }
                                            Haptics.perform(4);
                                            break;
                                        default:
                                            MediaLibrary mediaLibrary5 = mediaLibrary3;
                                            String id2 = track2.id;
                                            Intrinsics.checkNotNullParameter(id2, "id");
                                            String str3 = (String) mediaLibrary5.keeperOfHidden.get(id2);
                                            if (str3 != null && (track4 = mediaLibrary5.track(id2)) != null) {
                                                Pattern pattern = DuplicateFinder.featInBrackets;
                                                String signature = DuplicateFinder.signature(mediaLibrary5.songKey(track4), track4.duration);
                                                HashMap hashMap = new HashMap(mediaLibrary5.getDuplicateMemory().pairs);
                                                Iterator it2 = mediaLibrary5.mergedCopies(str3).iterator();
                                                while (it2.hasNext()) {
                                                    Track track5 = (Track) it2.next();
                                                    if (!Intrinsics.areEqual(track5.id, id2)) {
                                                        Pattern pattern2 = DuplicateFinder.featInBrackets;
                                                        hashMap.put(DuplicateFinder.pairKey(signature, DuplicateFinder.signature(mediaLibrary5.songKey(track5), track5.duration)), DuplicateAnswer.separate);
                                                    }
                                                }
                                                DuplicateMemory copy$default = DuplicateMemory.copy$default(mediaLibrary5.getDuplicateMemory(), false, hashMap, null, null, null, 29);
                                                ExecutorService executorService2 = MediaLibrary.saveQueue;
                                                mediaLibrary5.setDuplicateMemory(MediaLibrary.withoutFiles(copy$default, Collections.setOf(Okio.tagOverrideKey(track4))));
                                                mediaLibrary5.saveDuplicates();
                                                mediaLibrary5.reconcileDuplicates();
                                                mediaLibrary5.save();
                                            }
                                            Haptics.perform(4);
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            }, 28);
                            final int i7 = 1;
                            MenuBuilder.item$default(MenuButton, "Not the Same Song", "square.split.2x1", false, false, false, new Function0() { // from class: com.sonora.player.ui.browse.DuplicatesViewKt$$ExternalSyntheticLambda6
                                /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Map] */
                                /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object, java.util.Map] */
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Track track3;
                                    Track track4;
                                    switch (i7) {
                                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                            MediaLibrary mediaLibrary4 = mediaLibrary3;
                                            String id = track2.id;
                                            Intrinsics.checkNotNullParameter(id, "id");
                                            String str2 = (String) mediaLibrary4.keeperOfHidden.get(id);
                                            if (str2 != null && (track3 = mediaLibrary4.track(id)) != null) {
                                                ArrayList mergedCopies = mediaLibrary4.mergedCopies(str2);
                                                HashSet hashSet = new HashSet();
                                                Iterator it = mergedCopies.iterator();
                                                while (true) {
                                                    boolean hasNext = it.hasNext();
                                                    ExecutorService executorService = MediaLibrary.saveQueue;
                                                    if (hasNext) {
                                                        hashSet.add(Okio.tagOverrideKey((Track) it.next()));
                                                    } else {
                                                        DuplicateMemory duplicateMemory = mediaLibrary4.getDuplicateMemory();
                                                        List list = duplicateMemory.preferredKeepers;
                                                        ArrayList arrayList = new ArrayList();
                                                        for (Object obj2 : list) {
                                                            if (!hashSet.contains((String) obj2)) {
                                                                arrayList.add(obj2);
                                                            }
                                                        }
                                                        mediaLibrary4.setDuplicateMemory(DuplicateMemory.copy$default(duplicateMemory, false, null, null, null, CollectionsKt.plus(Okio.tagOverrideKey(track3), arrayList), 15));
                                                        mediaLibrary4.saveDuplicates();
                                                        mediaLibrary4.reconcileDuplicates();
                                                        mediaLibrary4.save();
                                                    }
                                                }
                                            }
                                            Haptics.perform(4);
                                            break;
                                        default:
                                            MediaLibrary mediaLibrary5 = mediaLibrary3;
                                            String id2 = track2.id;
                                            Intrinsics.checkNotNullParameter(id2, "id");
                                            String str3 = (String) mediaLibrary5.keeperOfHidden.get(id2);
                                            if (str3 != null && (track4 = mediaLibrary5.track(id2)) != null) {
                                                Pattern pattern = DuplicateFinder.featInBrackets;
                                                String signature = DuplicateFinder.signature(mediaLibrary5.songKey(track4), track4.duration);
                                                HashMap hashMap = new HashMap(mediaLibrary5.getDuplicateMemory().pairs);
                                                Iterator it2 = mediaLibrary5.mergedCopies(str3).iterator();
                                                while (it2.hasNext()) {
                                                    Track track5 = (Track) it2.next();
                                                    if (!Intrinsics.areEqual(track5.id, id2)) {
                                                        Pattern pattern2 = DuplicateFinder.featInBrackets;
                                                        hashMap.put(DuplicateFinder.pairKey(signature, DuplicateFinder.signature(mediaLibrary5.songKey(track5), track5.duration)), DuplicateAnswer.separate);
                                                    }
                                                }
                                                DuplicateMemory copy$default = DuplicateMemory.copy$default(mediaLibrary5.getDuplicateMemory(), false, hashMap, null, null, null, 29);
                                                ExecutorService executorService2 = MediaLibrary.saveQueue;
                                                mediaLibrary5.setDuplicateMemory(MediaLibrary.withoutFiles(copy$default, Collections.setOf(Okio.tagOverrideKey(track4))));
                                                mediaLibrary5.saveDuplicates();
                                                mediaLibrary5.reconcileDuplicates();
                                                mediaLibrary5.save();
                                            }
                                            Haptics.perform(4);
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            }, 28);
                            MenuButton.divider();
                        }
                        MenuBuilder.item$default(MenuButton, "Delete This Copy…", "trash", true, false, false, function0, 24);
                        return Unit.INSTANCE;
                    }
                };
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            CloseableKt.m710MenuButtonT042LqI(null, "ellipsis.circle", 0L, false, (Function1) rememberedValue, composerImpl, 48, 13);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DspPartsKt$$ExternalSyntheticLambda8(track, str, z, function0, i);
        }
    }

    public static final void DuplicateBanner(int i, Function0 action, ComposerImpl composerImpl, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(action, "action");
        composerImpl.startRestartGroup(216135451);
        if ((i2 & 6) == 0) {
            i3 = (composerImpl.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerImpl.changedInstance(action) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            PlainButton(action, m740cardBackgroundwH6b6FI$default(SizeKt.FillWholeMaxWidth, theme), false, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(14), ThreadMap_jvmKt.rememberComposableLambda(2068866321, new DuplicatesViewKt$DuplicateBanner$1(theme, i, 0), composerImpl), composerImpl, ((i3 >> 3) & 14) | 24576, 4);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new AutoTagViewKt$$ExternalSyntheticLambda2(action, i, i2, 3);
        }
    }

    public static final void DuplicateReviewSheet(Function0 onDismiss, ComposerImpl composerImpl, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        composerImpl.startRestartGroup(143432153);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(onDismiss) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Collections.ThemedSheet(onDismiss, null, null, false, "Possible Duplicates", null, null, null, false, false, null, null, ComposableSingletons$DuplicatesViewKt.f15lambda1, false, false, ComposableSingletons$DuplicatesViewKt.f16lambda2, composerImpl, (i2 & 14) | 24576, 196992, 28654);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DspEntryKt$$ExternalSyntheticLambda0(onDismiss, i, 1);
        }
    }

    public static final void DuplicateReviewView(int i, ComposerImpl composerImpl) {
        composerImpl.startRestartGroup(-1620655859);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            MediaLibrary library = App.getLibrary();
            PlayerController player = App.getPlayer();
            composerImpl.startReplaceGroup(1747303957);
            Object rememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
            NeverEqualPolicy neverEqualPolicy2 = NeverEqualPolicy.INSTANCE$3;
            if (rememberedValue == neverEqualPolicy) {
                rememberedValue = AnchoredGroupPath.mutableStateOf(EmptySet.INSTANCE, neverEqualPolicy2);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            MutableState mutableState = (MutableState) rememberedValue;
            Object m = ErrorCode$EnumUnboxingLocalUtility.m(1747306184, composerImpl, false);
            if (m == neverEqualPolicy) {
                m = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, neverEqualPolicy2);
                composerImpl.updateRememberedValue(m);
            }
            MutableState mutableState2 = (MutableState) m;
            composerImpl.end(false);
            List duplicateQuestions = library.getDuplicateQuestions();
            ArrayList arrayList = new ArrayList();
            for (Object obj : duplicateQuestions) {
                if (!((Set) mutableState.getValue()).contains(((DuplicateQuestion) obj).id)) {
                    arrayList.add(obj);
                }
            }
            DuplicateQuestion duplicateQuestion = (DuplicateQuestion) CollectionsKt.firstOrNull(arrayList);
            Track track = duplicateQuestion != null ? library.track(duplicateQuestion.first) : null;
            Track track2 = duplicateQuestion != null ? library.track(duplicateQuestion.second) : null;
            if (duplicateQuestion == null || track == null || track2 == null) {
                composerImpl.startReplaceGroup(-1666723358);
                Finished(0, composerImpl);
                composerImpl.end(false);
            } else {
                composerImpl.startReplaceGroup(-1667383596);
                float f = 18;
                PaddingValuesImpl paddingValuesImpl = new PaddingValuesImpl(f, 10, f, 30);
                Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
                ListsKt.ThemedScrollColumn(null, paddingValuesImpl, false, new Arrangement.SpacedAligned(14), null, ThreadMap_jvmKt.rememberComposableLambda(644027474, new SearchViewKt$SearchView$4(duplicateQuestion, track, track2, arrayList, player, library, mutableState2, mutableState), composerImpl), composerImpl, 200064, 17);
                composerImpl.end(false);
            }
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MainActivityKt$$ExternalSyntheticLambda0(i, 8);
        }
    }

    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v5 */
    public static final void DuplicateSettingsView(int i, ComposerImpl composerImpl) {
        Object obj;
        boolean z;
        List list;
        String str;
        String str2;
        ?? r13;
        boolean z2;
        boolean z3;
        composerImpl.startRestartGroup(-1245302558);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            final MediaLibrary library = App.getLibrary();
            final Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            composerImpl.startReplaceGroup(-1724294029);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj2 = Composer$Companion.Empty;
            NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
            if (rememberedValue == obj2) {
                rememberedValue = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, neverEqualPolicy);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            Object m = ErrorCode$EnumUnboxingLocalUtility.m(-1724292109, composerImpl, false);
            if (m == obj2) {
                m = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, neverEqualPolicy);
                composerImpl.updateRememberedValue(m);
            }
            final MutableState mutableState2 = (MutableState) m;
            Object m2 = ErrorCode$EnumUnboxingLocalUtility.m(-1724288717, composerImpl, false);
            if (m2 == obj2) {
                m2 = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, neverEqualPolicy);
                composerImpl.updateRememberedValue(m2);
            }
            final MutableState mutableState3 = (MutableState) m2;
            Object m3 = ErrorCode$EnumUnboxingLocalUtility.m(-1724286822, composerImpl, false);
            if (m3 == obj2) {
                m3 = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
                composerImpl.updateRememberedValue(m3);
            }
            final MutableState mutableState4 = (MutableState) m3;
            Object m4 = ErrorCode$EnumUnboxingLocalUtility.m(-1724284708, composerImpl, false);
            if (m4 == obj2) {
                m4 = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
                composerImpl.updateRememberedValue(m4);
            }
            final MutableState mutableState5 = (MutableState) m4;
            composerImpl.end(false);
            DuplicateMemory duplicateMemory = library.getDuplicateMemory();
            final boolean z4 = duplicateMemory.enabled;
            final int size = library.getDuplicateQuestions().size();
            composerImpl.startReplaceGroup(-1724274422);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (rememberedValue2 == obj2) {
                rememberedValue2 = AnchoredGroupPath.derivedStateOf(new BrowseViewsKt$$ExternalSyntheticLambda7(library, 4));
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            final State state = (State) rememberedValue2;
            Object m5 = ErrorCode$EnumUnboxingLocalUtility.m(-1724266991, composerImpl, false);
            if (m5 == obj2) {
                m5 = AnchoredGroupPath.derivedStateOf(new BrowseViewsKt$$ExternalSyntheticLambda7(library, 5));
                composerImpl.updateRememberedValue(m5);
            }
            final State state2 = (State) m5;
            composerImpl.end(false);
            EnumEntriesList enumEntriesList = DuplicateDoubt.$ENTRIES;
            final ArrayList arrayList = new ArrayList();
            enumEntriesList.getClass();
            UIntArray.Iterator iterator = new UIntArray.Iterator(4, enumEntriesList);
            while (iterator.hasNext()) {
                DuplicateDoubt duplicateDoubt = (DuplicateDoubt) iterator.next();
                DuplicateAnswer duplicateAnswer = (DuplicateAnswer) duplicateMemory.rules.get(duplicateDoubt.name());
                Pair pair = duplicateAnswer != null ? new Pair(duplicateDoubt, duplicateAnswer) : null;
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            final int size2 = duplicateMemory.pairs.size();
            final int size3 = duplicateMemory.manualGroups.size();
            final boolean z5 = ((FileDeletion.Progress) FileDeletion.running$delegate.getValue()) != null;
            Bitmaps.m661ThemedScaffoldFItCLgY("Duplicate Songs", null, false, null, null, null, null, null, 0L, ThreadMap_jvmKt.rememberComposableLambda(-786723228, new Function3() { // from class: com.sonora.player.ui.browse.DuplicatesViewKt$DuplicateSettingsView$1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj3, Object obj4, Object obj5) {
                    BoxScope ThemedScaffold = (BoxScope) obj3;
                    ComposerImpl composerImpl2 = (ComposerImpl) obj4;
                    int intValue = ((Number) obj5).intValue();
                    Intrinsics.checkNotNullParameter(ThemedScaffold, "$this$ThemedScaffold");
                    if ((intValue & 17) == 16 && composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    } else {
                        composerImpl2.startReplaceGroup(345643844);
                        boolean changed = composerImpl2.changed(z4);
                        final MediaLibrary mediaLibrary = library;
                        boolean changedInstance = changed | composerImpl2.changedInstance(mediaLibrary) | composerImpl2.changed(z5) | composerImpl2.changed(size) | composerImpl2.changed(theme);
                        final ArrayList arrayList2 = arrayList;
                        boolean changedInstance2 = changedInstance | composerImpl2.changedInstance(arrayList2) | composerImpl2.changed(size2) | composerImpl2.changed(size3);
                        Object rememberedValue3 = composerImpl2.rememberedValue();
                        if (changedInstance2 || rememberedValue3 == Composer$Companion.Empty) {
                            final int i2 = size2;
                            final boolean z6 = z4;
                            final State state3 = state2;
                            final boolean z7 = z5;
                            final State state4 = state;
                            final MutableState mutableState6 = mutableState3;
                            final int i3 = size;
                            final Theme theme2 = theme;
                            final MutableState mutableState7 = mutableState;
                            final MutableState mutableState8 = mutableState4;
                            final MutableState mutableState9 = mutableState5;
                            final int i4 = size3;
                            final MutableState mutableState10 = mutableState2;
                            rememberedValue3 = new Function1() { // from class: com.sonora.player.ui.browse.DuplicatesViewKt$DuplicateSettingsView$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj6) {
                                    LazyListIntervalContent ThemedList = (LazyListIntervalContent) obj6;
                                    Intrinsics.checkNotNullParameter(ThemedList, "$this$ThemedList");
                                    final MediaLibrary mediaLibrary2 = mediaLibrary;
                                    boolean z8 = z6;
                                    ListsKt.section$default(ThemedList, null, "When the same song is in your library more than once, Sonora shows it once and plays the best-quality copy. No file is deleted. When Sonora is not sure two songs are the same, it asks you and remembers the answer.", null, new ComposableLambdaImpl(1185309305, new DSPHomeViewKt$SpatialCard$2$1(z8, mediaLibrary2), true), 13);
                                    State state5 = state3;
                                    int i5 = ((DuplicateCopiesSummary) state5.getValue()).count;
                                    State state6 = state4;
                                    if (i5 > 0) {
                                        ListsKt.section$default(ThemedList, "Hidden Copies", "The other copies of your merged songs are still files on your phone. Deleting them frees space; the copy shown in your library is never deleted. Copies downloaded from Google Drive are not downloaded again.", null, new ComposableLambdaImpl(-475800620, new DialogsKt$ThemedAlert$2(z7, state5, state6, mutableState6, 1), true), 12);
                                    }
                                    final Theme theme3 = theme2;
                                    if (z8) {
                                        final int i6 = i3;
                                        final MutableState mutableState11 = mutableState7;
                                        ListsKt.section$default(ThemedList, "Not Sure", null, null, new ComposableLambdaImpl(687669835, new Function2() { // from class: com.sonora.player.ui.browse.DuplicatesViewKt$DuplicateSettingsView$1$1$1$3
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj7, Object obj8) {
                                                ComposerImpl composerImpl3 = (ComposerImpl) obj7;
                                                if ((((Number) obj8).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                                                    composerImpl3.skipToGroupEnd();
                                                } else {
                                                    Theme theme4 = theme3;
                                                    int i7 = i6;
                                                    if (i7 == 0) {
                                                        composerImpl3.startReplaceGroup(-1945824864);
                                                        long j = theme4.textSecondary;
                                                        ListsKt.m695ThemedRowRioW2k("Nothing to review", null, null, "checkmark.circle", j, j, null, 0L, false, false, null, null, null, null, null, composerImpl3, 3078, 0, 32710);
                                                        composerImpl3.end(false);
                                                    } else {
                                                        composerImpl3.startReplaceGroup(-1945597293);
                                                        composerImpl3.startReplaceGroup(-2140970238);
                                                        Object rememberedValue4 = composerImpl3.rememberedValue();
                                                        if (rememberedValue4 == Composer$Companion.Empty) {
                                                            rememberedValue4 = new ListsKt$$ExternalSyntheticLambda14(mutableState11, 16);
                                                            composerImpl3.updateRememberedValue(rememberedValue4);
                                                        }
                                                        composerImpl3.end(false);
                                                        ListsKt.ThemedRow(null, false, (Function0) rememberedValue4, null, null, null, ThreadMap_jvmKt.rememberComposableLambda(1562983649, new DuplicatesViewKt$DuplicateBanner$1(theme4, i7, 1), composerImpl3), composerImpl3, 1573248, 59);
                                                        composerImpl3.end(false);
                                                    }
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        }, true), 14);
                                    }
                                    if (z8 || !((List) state6.getValue()).isEmpty()) {
                                        if (((List) state6.getValue()).isEmpty()) {
                                            ListsKt.section$default(ThemedList, "Merged Songs", null, null, new ComposableLambdaImpl(1126262247, new SheetsKt$ThemedSheet$1(theme3, 1), true), 14);
                                        } else {
                                            ListsKt.sectionItems(ThemedList, (List) state6.getValue(), Scale$$ExternalSyntheticOutline0.m(((List) state6.getValue()).size(), "Merged Songs (", ")"), "Tap a song to see its copies. “Keep this one instead” shows that copy in your lists. “Not the same song” shows a copy as its own song again; Sonora remembers that and will not merge it back. “Delete this copy” deletes that file from your phone.", new CoroutineContextKt$$ExternalSyntheticLambda0(15), new ComposableLambdaImpl(-572690042, new DriveBrowserViewKt$DriveBrowserView$3$2$1$1$5(mutableState8, 1, mutableState9), true));
                                        }
                                    }
                                    if (z8) {
                                        final ArrayList arrayList3 = arrayList2;
                                        final int i7 = i4;
                                        final MutableState mutableState12 = mutableState10;
                                        final int i8 = i2;
                                        ListsKt.section$default(ThemedList, "Remembered", "Answers are remembered by title, artist, album and length, so they still apply after a rescan or when a song is downloaded again.", null, new ComposableLambdaImpl(-587253811, new Function2() { // from class: com.sonora.player.ui.browse.DuplicatesViewKt$DuplicateSettingsView$1$1$1$7
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj7, Object obj8) {
                                                ComposerImpl composerImpl3;
                                                ArrayList arrayList4;
                                                int i9;
                                                int i10;
                                                Theme theme4;
                                                ComposerImpl composerImpl4;
                                                boolean z9;
                                                boolean z10;
                                                ComposerImpl composerImpl5;
                                                ComposerImpl composerImpl6 = (ComposerImpl) obj7;
                                                if ((((Number) obj8).intValue() & 3) == 2 && composerImpl6.getSkipping()) {
                                                    composerImpl6.skipToGroupEnd();
                                                } else {
                                                    composerImpl6.startReplaceGroup(-2140903318);
                                                    ArrayList arrayList5 = arrayList3;
                                                    boolean isEmpty = arrayList5.isEmpty();
                                                    Theme theme5 = theme3;
                                                    int i11 = i7;
                                                    int i12 = i8;
                                                    if (isEmpty && i12 == 0 && i11 == 0) {
                                                        i9 = i12;
                                                        i10 = i11;
                                                        theme4 = theme5;
                                                        composerImpl3 = composerImpl6;
                                                        arrayList4 = arrayList5;
                                                        ListsKt.m695ThemedRowRioW2k("No answers remembered yet.", null, null, null, 0L, theme5.textSecondary, null, 0L, false, false, null, null, null, null, null, composerImpl3, 6, 0, 32734);
                                                    } else {
                                                        composerImpl3 = composerImpl6;
                                                        arrayList4 = arrayList5;
                                                        i9 = i12;
                                                        i10 = i11;
                                                        theme4 = theme5;
                                                    }
                                                    ComposerImpl composerImpl7 = composerImpl3;
                                                    composerImpl7.end(false);
                                                    composerImpl7.startReplaceGroup(-2140896006);
                                                    Iterator it = arrayList4.iterator();
                                                    while (it.hasNext()) {
                                                        Pair pair2 = (Pair) it.next();
                                                        ListsKt.ThemedRow(null, false, null, null, null, Alignment.Companion.Top, ThreadMap_jvmKt.rememberComposableLambda(-1273644525, new BrowseViewsKt$AlbumsView$3(mediaLibrary2, (DuplicateDoubt) pair2.first, (DuplicateAnswer) pair2.second, theme4), composerImpl7), composerImpl7, 1769472, 31);
                                                    }
                                                    composerImpl7.end(false);
                                                    composerImpl7.startReplaceGroup(-2140870995);
                                                    if (i9 > 0) {
                                                        ListsKt.m695ThemedRowRioW2k("Answers about single pairs", null, null, null, 0L, 0L, String.valueOf(i9), 0L, false, false, null, null, null, null, null, composerImpl7, 6, 0, 32702);
                                                        composerImpl4 = composerImpl7;
                                                        z9 = false;
                                                    } else {
                                                        composerImpl4 = composerImpl7;
                                                        z9 = false;
                                                    }
                                                    composerImpl4.end(z9);
                                                    composerImpl4.startReplaceGroup(-2140866226);
                                                    if (i10 > 0) {
                                                        ComposerImpl composerImpl8 = composerImpl4;
                                                        ListsKt.m695ThemedRowRioW2k("Songs you merged yourself", null, null, null, 0L, 0L, String.valueOf(i10), 0L, false, false, null, null, null, null, null, composerImpl8, 6, 0, 32702);
                                                        composerImpl5 = composerImpl8;
                                                        z10 = false;
                                                    } else {
                                                        z10 = z9;
                                                        composerImpl5 = composerImpl4;
                                                    }
                                                    composerImpl5.end(z10);
                                                    if (!arrayList4.isEmpty() || i9 > 0) {
                                                        ButtonRole buttonRole = ButtonRole.destructive;
                                                        composerImpl5.startReplaceGroup(-2140857179);
                                                        Object rememberedValue4 = composerImpl5.rememberedValue();
                                                        if (rememberedValue4 == Composer$Companion.Empty) {
                                                            rememberedValue4 = new ListsKt$$ExternalSyntheticLambda14(mutableState12, 17);
                                                            composerImpl5.updateRememberedValue(rememberedValue4);
                                                        }
                                                        composerImpl5.end(z10);
                                                        ListsKt.ButtonRow("Forget All Answers", null, null, buttonRole, false, false, null, (Function0) rememberedValue4, composerImpl5, 12585990, 118);
                                                    }
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        }, true), 12);
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            composerImpl2.updateRememberedValue(rememberedValue3);
                        }
                        composerImpl2.end(false);
                        ListsKt.ThemedList(null, null, null, false, null, (Function1) rememberedValue3, composerImpl2, 0, 31);
                    }
                    return Unit.INSTANCE;
                }
            }, composerImpl), composerImpl, 805306374, 510);
            composerImpl.startReplaceGroup(-1724084647);
            if (((Boolean) mutableState.getValue()).booleanValue()) {
                composerImpl.startReplaceGroup(-1724083129);
                Object rememberedValue3 = composerImpl.rememberedValue();
                obj = obj2;
                if (rememberedValue3 == obj) {
                    rememberedValue3 = new ListsKt$$ExternalSyntheticLambda14(mutableState, 11);
                    composerImpl.updateRememberedValue(rememberedValue3);
                }
                z = false;
                composerImpl.end(false);
                DuplicateReviewSheet((Function0) rememberedValue3, composerImpl, 6);
            } else {
                obj = obj2;
                z = false;
            }
            composerImpl.end(z);
            composerImpl.startReplaceGroup(-1724081714);
            if (((Boolean) mutableState2.getValue()).booleanValue()) {
                ButtonRole buttonRole = ButtonRole.destructive;
                composerImpl.startReplaceGroup(-1724070795);
                boolean changedInstance = composerImpl.changedInstance(library);
                Object rememberedValue4 = composerImpl.rememberedValue();
                if (changedInstance || rememberedValue4 == obj) {
                    rememberedValue4 = new BrowseViewsKt$$ExternalSyntheticLambda7(library, 6);
                    composerImpl.updateRememberedValue(rememberedValue4);
                }
                composerImpl.end(z);
                list = null;
                List listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new AlertButton[]{new AlertButton("Forget Answers", buttonRole, (Function0) rememberedValue4, 4), new AlertButton("Cancel", ButtonRole.cancel, null, 12)});
                composerImpl.startReplaceGroup(-1724066262);
                Object rememberedValue5 = composerImpl.rememberedValue();
                if (rememberedValue5 == obj) {
                    rememberedValue5 = new ListsKt$$ExternalSyntheticLambda14(mutableState2, 12);
                    composerImpl.updateRememberedValue(rememberedValue5);
                }
                composerImpl.end(z);
                DialogsKt.ThemedConfirmationDialog("Forget every remembered answer?", "Clear duplicates stay merged. Every pair Sonora was not sure about will be asked again, including the ones you separated.", listOf, (Function0) rememberedValue5, composerImpl, 3126);
            } else {
                list = null;
            }
            composerImpl.end(z);
            boolean deleteAllowed = App.getDrive().signIn.getDeleteAllowed();
            composerImpl.startReplaceGroup(-1724062224);
            boolean booleanValue = ((Boolean) mutableState3.getValue()).booleanValue();
            BrowseLogic browseLogic = BrowseLogic.INSTANCE;
            if (booleanValue) {
                composerImpl.startReplaceGroup(-1724059138);
                Object rememberedValue6 = composerImpl.rememberedValue();
                if (rememberedValue6 == obj) {
                    rememberedValue6 = library.duplicateCopiesSummary(list);
                    composerImpl.updateRememberedValue(rememberedValue6);
                }
                DuplicateCopiesSummary duplicateCopiesSummary = (DuplicateCopiesSummary) rememberedValue6;
                composerImpl.end(z);
                int i2 = duplicateCopiesSummary.count;
                String str3 = "Delete " + i2 + " duplicate cop" + (i2 == 1 ? "y" : "ies") + "?";
                String deleteCopiesMessage = browseLogic.deleteCopiesMessage(duplicateCopiesSummary, deleteAllowed, true);
                int i3 = duplicateCopiesSummary.count;
                String str4 = "Delete " + i3 + " Cop" + (i3 == 1 ? "y" : "ies");
                boolean z6 = (duplicateCopiesSummary.driveCount <= 0 || !deleteAllowed) ? z : true;
                composerImpl.startReplaceGroup(-1724045159);
                boolean changedInstance2 = composerImpl.changedInstance(library);
                Object rememberedValue7 = composerImpl.rememberedValue();
                if (changedInstance2 || rememberedValue7 == obj) {
                    rememberedValue7 = new BrowseViewsKt$$ExternalSyntheticLambda16(library, 1);
                    composerImpl.updateRememberedValue(rememberedValue7);
                }
                Function1 function1 = (Function1) rememberedValue7;
                Object m6 = ErrorCode$EnumUnboxingLocalUtility.m(-1724036883, composerImpl, z);
                if (m6 == obj) {
                    m6 = new ListsKt$$ExternalSyntheticLambda14(mutableState3, 13);
                    composerImpl.updateRememberedValue(m6);
                }
                composerImpl.end(false);
                str2 = " Cop";
                r13 = 1;
                str = "Delete ";
                CloseableKt.DeleteFilesDialog(str3, deleteCopiesMessage, str4, z6, function1, (Function0) m6, composerImpl, 196608);
                z2 = false;
            } else {
                str = "Delete ";
                str2 = " Cop";
                r13 = 1;
                z2 = z;
            }
            composerImpl.end(z2);
            Object obj3 = (String) mutableState5.getValue();
            composerImpl.startReplaceGroup(-1724034045);
            if (obj3 != null) {
                composerImpl.startReplaceGroup(345859639);
                boolean changed = composerImpl.changed(obj3);
                Object rememberedValue8 = composerImpl.rememberedValue();
                if (changed || rememberedValue8 == obj) {
                    rememberedValue8 = library.duplicateCopiesSummary(Dimension.listOf(obj3));
                    composerImpl.updateRememberedValue(rememberedValue8);
                }
                DuplicateCopiesSummary duplicateCopiesSummary2 = (DuplicateCopiesSummary) rememberedValue8;
                composerImpl.end(false);
                String m7 = Scale$$ExternalSyntheticOutline0.m("Delete the hidden cop", duplicateCopiesSummary2.count == r13 ? "y" : "ies", "?");
                String deleteCopiesMessage2 = browseLogic.deleteCopiesMessage(duplicateCopiesSummary2, deleteAllowed, false);
                int i4 = duplicateCopiesSummary2.count;
                String str5 = str + i4 + str2 + (i4 == r13 ? "y" : "ies");
                boolean z7 = (duplicateCopiesSummary2.driveCount <= 0 || !deleteAllowed) ? false : r13;
                composerImpl.startReplaceGroup(345874257);
                boolean changedInstance3 = composerImpl.changedInstance(library) | composerImpl.changed(obj3);
                Object rememberedValue9 = composerImpl.rememberedValue();
                if (changedInstance3 || rememberedValue9 == obj) {
                    rememberedValue9 = new QueueModel$$ExternalSyntheticLambda2(library, 6, obj3);
                    composerImpl.updateRememberedValue(rememberedValue9);
                }
                Function1 function12 = (Function1) rememberedValue9;
                Object m8 = ErrorCode$EnumUnboxingLocalUtility.m(345883303, composerImpl, false);
                if (m8 == obj) {
                    m8 = new ListsKt$$ExternalSyntheticLambda14(mutableState5, 14);
                    composerImpl.updateRememberedValue(m8);
                }
                composerImpl.end(false);
                CloseableKt.DeleteFilesDialog(m7, deleteCopiesMessage2, str5, z7, function12, (Function0) m8, composerImpl, 196608);
            }
            composerImpl.end(false);
            Track track = (Track) mutableState4.getValue();
            if (track != null) {
                boolean isDriveTrack = library.isDriveTrack(track);
                List mergedGroups = library.getMergedGroups();
                if (mergedGroups == null || !mergedGroups.isEmpty()) {
                    Iterator it = mergedGroups.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(((MergedSongGroup) it.next()).keeper, track.id)) {
                            z3 = r13;
                            break;
                        }
                    }
                }
                z3 = false;
                String fileName = track.getFileName();
                String placeOf = placeOf(track);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add("“" + fileName + "” is deleted from “" + placeOf + "” for good. This can't be undone.");
                if (z3) {
                    arrayList2.add("This is the copy shown in your library. The best of the other copies takes its place, with its plays and rating.");
                }
                if (isDriveTrack) {
                    arrayList2.add(BrowseLogic.driveSentence(r13, deleteAllowed, r13));
                }
                String joinToString$default = CollectionsKt.joinToString$default(arrayList2, "\n\n", null, null, null, 62);
                boolean z8 = (isDriveTrack && deleteAllowed) ? r13 : false;
                composerImpl.startReplaceGroup(345899299);
                boolean changedInstance4 = composerImpl.changedInstance(library) | composerImpl.changed(track);
                Object rememberedValue10 = composerImpl.rememberedValue();
                if (changedInstance4 || rememberedValue10 == obj) {
                    rememberedValue10 = new TrackActionsKt$$ExternalSyntheticLambda15(1, library, track);
                    composerImpl.updateRememberedValue(rememberedValue10);
                }
                Function1 function13 = (Function1) rememberedValue10;
                Object m9 = ErrorCode$EnumUnboxingLocalUtility.m(345906919, composerImpl, false);
                if (m9 == obj) {
                    m9 = new ListsKt$$ExternalSyntheticLambda14(mutableState4, 9);
                    composerImpl.updateRememberedValue(m9);
                }
                composerImpl.end(false);
                CloseableKt.DeleteFilesDialog("Delete this copy?", joinToString$default, "Delete File", z8, function13, (Function0) m9, composerImpl, 196998);
            }
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MainActivityKt$$ExternalSyntheticLambda0(i, 7);
        }
    }

    public static final void Finished(int i, ComposerImpl composerImpl) {
        int i2;
        composerImpl.startRestartGroup(-451394105);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            i2 = 6;
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            Function0 function0 = (Function0) composerImpl.consume(SonoraThemeKt.LocalDismiss);
            int size = App.getLibrary().getDuplicateQuestions().size();
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            FillElement fillElement = SizeKt.FillWholeMaxSize;
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
            int i3 = composerImpl.compoundKeyHash;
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
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
            AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$12);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i3))) {
                Scale$$ExternalSyntheticOutline0.m(i3, composerImpl, i3, composeUiNode$Companion$SetModifier$13);
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetModifier;
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, composeUiNode$Companion$SetModifier$14);
            Modifier m90padding3ABfNKs = OffsetKt.m90padding3ABfNKs(companion, 30);
            BiasAlignment.Horizontal horizontal = Alignment.Companion.CenterHorizontally;
            Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(12), horizontal, composerImpl, 54);
            int i4 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, m90padding3ABfNKs);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$12);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i4))) {
                Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$13);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, composeUiNode$Companion$SetModifier$14);
            Dimension.m657SFIcon_UE9MAk("checkmark.circle", null, 52, theme.accent, null, composerImpl, 390, 18);
            TextKt.m227Text4IGK_g(size == 0 ? "Nothing left to review" : ErrorCode$EnumUnboxingLocalUtility.m(" left for later", size), null, theme.textPrimary, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 0, false, 0, 0, null, ImageLoaders.system(19, FontWeight.SemiBold, false, composerImpl, 4), composerImpl, 0, 0, 65018);
            TextKt.m227Text4IGK_g(size == 0 ? "Sonora will ask again only when it finds a new pair it is not sure about." : "You can come back to them from the Library screen or Settings › Duplicate Songs.", null, theme.textSecondary, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 0, false, 0, 0, null, ImageLoaders.system(14, null, false, composerImpl, 6), composerImpl, 0, 0, 65018);
            i2 = 6;
            ThemedButton("Done", function0, OffsetKt.m94paddingqDBjuR0$default(companion, 0.0f, 6, 0.0f, 0.0f, 13), null, null, false, false, false, composerImpl, 390, 248);
            composerImpl.end(true);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MainActivityKt$$ExternalSyntheticLambda0(i, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c2  */
    /* renamed from: IconLabel-WMdw5o4, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m729IconLabelWMdw5o4(final String str, final String str2, Modifier modifier, final Number number, final FontWeight fontWeight, final long j, long j2, ComposerImpl composerImpl, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        Modifier modifier3;
        long j3;
        int i5;
        RecomposeScopeImpl endRestartGroup;
        composerImpl.startRestartGroup(1795234995);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changed(str2) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= composerImpl.changed(modifier2) ? 256 : 128;
            if ((i & 3072) == 0) {
                i3 |= composerImpl.changedInstance(number) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                i3 |= composerImpl.changed(fontWeight) ? 16384 : 8192;
            }
            if ((196608 & i) == 0) {
                i3 |= composerImpl.changed(j) ? 131072 : 65536;
            }
            if ((1572864 & i) == 0) {
                i3 |= 524288;
            }
            if ((599187 & i3) == 599186 || !composerImpl.getSkipping()) {
                composerImpl.startDefaults();
                if ((i & 1) != 0 || composerImpl.getDefaultsInvalid()) {
                    i4 = i3 & (-3670017);
                    modifier3 = i6 == 0 ? Modifier.Companion.$$INSTANCE : modifier2;
                    j3 = j;
                } else {
                    composerImpl.skipToGroupEnd();
                    j3 = j2;
                    i4 = i3 & (-3670017);
                    modifier3 = modifier2;
                }
                composerImpl.endDefaults();
                RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
                i5 = composerImpl.compoundKeyHash;
                PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, modifier3);
                ComposeUiNode.Companion.getClass();
                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                composerImpl.startReusableNode();
                if (composerImpl.inserting) {
                    composerImpl.useNode();
                } else {
                    composerImpl.createNode(layoutNode$Companion$Constructor$1);
                }
                AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                if (!composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i5))) {
                    Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$1);
                }
                AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
                Dimension.m657SFIcon_UE9MAk(str2, null, number.floatValue() * 1.25f, j3, null, composerImpl, (i4 >> 3) & 14, 18);
                OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(number.floatValue() * 0.35f));
                TextKt.m227Text4IGK_g(str, null, j, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(number, fontWeight, false, composerImpl, 4), composerImpl, (i4 & 14) | ((i4 >> 9) & 896), 3120, 55290);
                composerImpl.end(true);
                modifier2 = modifier3;
            } else {
                composerImpl.skipToGroupEnd();
                j3 = j2;
            }
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
                final Modifier modifier4 = modifier2;
                final long j4 = j3;
                endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.common.ControlsKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                        String str3 = str;
                        String str4 = str2;
                        long j5 = j4;
                        DurationKt.m729IconLabelWMdw5o4(str3, str4, modifier4, number, fontWeight, j, j5, (ComposerImpl) obj, updateChangedFlags, i2);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        modifier2 = modifier;
        if ((i & 3072) == 0) {
        }
        if ((i & 24576) == 0) {
        }
        if ((196608 & i) == 0) {
        }
        if ((1572864 & i) == 0) {
        }
        if ((599187 & i3) == 599186) {
        }
        composerImpl.startDefaults();
        if ((i & 1) != 0) {
        }
        i4 = i3 & (-3670017);
        modifier3 = i6 == 0 ? Modifier.Companion.$$INSTANCE : modifier2;
        j3 = j;
        composerImpl.endDefaults();
        RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
        i5 = composerImpl.compoundKeyHash;
        PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
        Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, modifier3);
        ComposeUiNode.Companion.getClass();
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
        composerImpl.startReusableNode();
        if (composerImpl.inserting) {
        }
        AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
        if (!composerImpl.inserting) {
        }
        Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$12);
        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, ComposeUiNode.Companion.SetModifier);
        Dimension.m657SFIcon_UE9MAk(str2, null, number.floatValue() * 1.25f, j3, null, composerImpl, (i4 >> 3) & 14, 18);
        OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(number.floatValue() * 0.35f));
        TextKt.m227Text4IGK_g(str, null, j, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(number, fontWeight, false, composerImpl, 4), composerImpl, (i4 & 14) | ((i4 >> 9) & 896), 3120, 55290);
        composerImpl.end(true);
        modifier2 = modifier3;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static JsonImpl Json$default(Function1 function1) {
        Json.Default from = Json.Default;
        Intrinsics.checkNotNullParameter(from, "from");
        JsonBuilder jsonBuilder = new JsonBuilder();
        JsonConfiguration jsonConfiguration = from.configuration;
        jsonBuilder.encodeDefaults = jsonConfiguration.encodeDefaults;
        jsonBuilder.explicitNulls = jsonConfiguration.explicitNulls;
        jsonBuilder.ignoreUnknownKeys = jsonConfiguration.ignoreUnknownKeys;
        jsonBuilder.isLenient = jsonConfiguration.isLenient;
        boolean z = jsonConfiguration.prettyPrint;
        jsonBuilder.prettyPrint = z;
        String str = jsonConfiguration.prettyPrintIndent;
        jsonBuilder.prettyPrintIndent = str;
        jsonBuilder.coerceInputValues = jsonConfiguration.coerceInputValues;
        String str2 = jsonConfiguration.classDiscriminator;
        jsonBuilder.classDiscriminator = str2;
        ClassDiscriminatorMode classDiscriminatorMode = jsonConfiguration.classDiscriminatorMode;
        jsonBuilder.classDiscriminatorMode = classDiscriminatorMode;
        jsonBuilder.useAlternativeNames = jsonConfiguration.useAlternativeNames;
        jsonBuilder.decodeEnumsCaseInsensitive = jsonConfiguration.decodeEnumsCaseInsensitive;
        jsonBuilder.allowTrailingComma = jsonConfiguration.allowTrailingComma;
        jsonBuilder.allowComments = jsonConfiguration.allowComments;
        jsonBuilder.allowSpecialFloatingPointValues = jsonConfiguration.allowSpecialFloatingPointValues;
        jsonBuilder.allowStructuredMapKeys = jsonConfiguration.allowStructuredMapKeys;
        boolean z2 = jsonConfiguration.useArrayPolymorphism;
        jsonBuilder.useArrayPolymorphism = z2;
        jsonBuilder.serializersModule = from.serializersModule;
        function1.invoke(jsonBuilder);
        if (z2) {
            if (!Intrinsics.areEqual(str2, "type")) {
                throw new IllegalArgumentException("Class discriminator should not be specified when array polymorphism is specified");
            }
            if (classDiscriminatorMode != ClassDiscriminatorMode.POLYMORPHIC) {
                throw new IllegalArgumentException("useArrayPolymorphism option can only be used if classDiscriminatorMode in a default POLYMORPHIC state.");
            }
        }
        if (z) {
            if (!Intrinsics.areEqual(str, "    ")) {
                for (int i = 0; i < str.length(); i++) {
                    char charAt = str.charAt(i);
                    if (charAt != ' ' && charAt != '\t' && charAt != '\r' && charAt != '\n') {
                        throw new IllegalArgumentException("Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had ".concat(str).toString());
                    }
                }
            }
        } else if (!Intrinsics.areEqual(str, "    ")) {
            throw new IllegalArgumentException("Indent should not be specified when default printing mode is used");
        }
        JsonConfiguration jsonConfiguration2 = new JsonConfiguration(jsonBuilder.encodeDefaults, jsonBuilder.ignoreUnknownKeys, jsonBuilder.isLenient, jsonBuilder.allowStructuredMapKeys, jsonBuilder.prettyPrint, jsonBuilder.explicitNulls, jsonBuilder.prettyPrintIndent, jsonBuilder.coerceInputValues, jsonBuilder.useArrayPolymorphism, jsonBuilder.classDiscriminator, jsonBuilder.allowSpecialFloatingPointValues, jsonBuilder.useAlternativeNames, jsonBuilder.decodeEnumsCaseInsensitive, jsonBuilder.allowTrailingComma, jsonBuilder.allowComments, jsonBuilder.classDiscriminatorMode);
        Path.Companion module = jsonBuilder.serializersModule;
        Intrinsics.checkNotNullParameter(module, "module");
        return new JsonImpl(jsonConfiguration2, module);
    }

    public static final void MatchRow(TagLookupCandidate tagLookupCandidate, boolean z, boolean z2, Function0 function0, ComposerImpl composerImpl, int i) {
        int i2;
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1;
        int intValue;
        String m;
        boolean z3;
        composerImpl.startRestartGroup(1403204009);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(tagLookupCandidate) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changedInstance(function0) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            float f = 8;
            Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(ImageKt.m38clickableXHw0xAI$default(SizeKt.FillWholeMaxWidth, z2, null, new Role(0), function0, 2), 16, f);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
            int i3 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m91paddingVpY3zN4);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$12);
            } else {
                composerImpl.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetMeasurePolicy;
            AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, composeUiNode$Companion$SetModifier$12);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$13);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i3))) {
                Scale$$ExternalSyntheticOutline0.m(i3, composerImpl, i3, composeUiNode$Companion$SetModifier$14);
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15 = ComposeUiNode.Companion.SetModifier;
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, composeUiNode$Companion$SetModifier$15);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            Okio.m760RemoteImagejIwJxvA(0.0f, 0.0f, 0, 60, composerImpl, ClipKt.clip(SizeKt.m103size3ABfNKs(companion, 52), RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(7)), tagLookupCandidate.artworkURL100, null, false);
            OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(12));
            Modifier weight = rowScopeInstance.weight(companion, 1.0f, true);
            float f2 = 2;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(f2), Alignment.Companion.Start, composerImpl, 6);
            int i4 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, weight);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$12;
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$12;
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, composeUiNode$Companion$SetModifier$12);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$13);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i4))) {
                composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$14;
                Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$1);
            } else {
                composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$14;
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, composeUiNode$Companion$SetModifier$15);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$16 = composeUiNode$Companion$SetModifier$1;
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$13 = layoutNode$Companion$Constructor$1;
            TextKt.m227Text4IGK_g(tagLookupCandidate.title, null, theme.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, ImageLoaders.system(15, FontWeight.SemiBold, false, composerImpl, 4), composerImpl, 0, 3120, 55290);
            TextKt.m227Text4IGK_g(tagLookupCandidate.artist, null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(13, null, false, composerImpl, 6), composerImpl, 0, 3120, 55290);
            composerImpl.startReplaceGroup(-849646601);
            boolean changed = composerImpl.changed(tagLookupCandidate);
            Object rememberedValue = composerImpl.rememberedValue();
            if (changed || rememberedValue == Composer$Companion.Empty) {
                ArrayList arrayList = new ArrayList();
                String str = tagLookupCandidate.album;
                if (str.length() > 0) {
                    arrayList.add(str);
                }
                Integer num = tagLookupCandidate.year;
                if (num != null) {
                    arrayList.add(String.valueOf(num.intValue()));
                }
                String str2 = tagLookupCandidate.genre;
                if (str2.length() > 0) {
                    arrayList.add(str2);
                }
                Integer num2 = tagLookupCandidate.trackNumber;
                if (num2 != null) {
                    int intValue2 = num2.intValue();
                    Integer num3 = tagLookupCandidate.trackCount;
                    if (num3 == null || (m = Scale$$ExternalSyntheticOutline0.m(intValue2, num3.intValue(), "Track ", " of ")) == null) {
                        m = Scale$$ExternalSyntheticOutline0.m("Track ", intValue2);
                    }
                    arrayList.add(m);
                }
                Integer num4 = tagLookupCandidate.discNumber;
                if (num4 != null && (intValue = num4.intValue()) > 1) {
                    arrayList.add("Disc " + intValue);
                }
                Double d = tagLookupCandidate.duration;
                if (d != null) {
                    double doubleValue = d.doubleValue();
                    if (doubleValue > 0.0d) {
                        arrayList.add(Lifecycles.getTimecode(doubleValue));
                    }
                }
                rememberedValue = CollectionsKt.joinToString$default(arrayList, " · ", null, null, null, 62);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            String str3 = (String) rememberedValue;
            composerImpl.end(false);
            composerImpl.startReplaceGroup(-849644471);
            if (str3.length() > 0) {
                TextKt.m227Text4IGK_g(str3, null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, ImageLoaders.system(11, null, false, composerImpl, 6), composerImpl, 0, 3120, 55290);
                z3 = false;
            } else {
                z3 = false;
            }
            composerImpl.end(z3);
            Modifier m94paddingqDBjuR0$default = OffsetKt.m94paddingqDBjuR0$default(companion, 0.0f, f2, 0.0f, 0.0f, 13);
            float f3 = 4;
            RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(new Arrangement.SpacedAligned(f3), Alignment.Companion.Top, composerImpl, 6);
            int i5 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl, m94paddingqDBjuR0$default);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$13);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$12);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$13);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i5))) {
                Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$16);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier3, composeUiNode$Companion$SetModifier$15);
            SourceBadge(tagLookupCandidate.source, true, null, composerImpl, 48, 4);
            composerImpl.startReplaceGroup(-1496646518);
            Iterator it = tagLookupCandidate.alsoFoundIn.iterator();
            while (it.hasNext()) {
                SourceBadge((LookupSource) it.next(), false, null, composerImpl, 48, 4);
            }
            composerImpl.end(z3);
            composerImpl.end(true);
            composerImpl.end(true);
            if (z) {
                composerImpl.startReplaceGroup(-1773385345);
                OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(f));
                m735ThemedSpinnerFNF3uiM(null, true, 0L, composerImpl, 48, 5);
                composerImpl.end(z3);
            } else {
                composerImpl.startReplaceGroup(-1773289369);
                OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(f3));
                composerImpl.end(z3);
            }
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new AutoTagViewKt$$ExternalSyntheticLambda1(tagLookupCandidate, z, z2, function0, i, 0);
        }
    }

    public static final void MergedGroupRow(Track track, ArrayList arrayList, Function1 function1, Function0 function0, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-1096828054);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(track) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(arrayList) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changedInstance(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changedInstance(function0) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            MediaLibrary library = App.getLibrary();
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            Object[] objArr = {track.id};
            composerImpl.startReplaceGroup(697381826);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (rememberedValue == obj) {
                rememberedValue = new App$$ExternalSyntheticLambda3(25);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            MutableState mutableState = (MutableState) MathHelpersKt.rememberSaveable(objArr, null, (Function0) rememberedValue, composerImpl, 3072, 6);
            FillElement fillElement = SizeKt.FillWholeMaxWidth;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl, 0);
            int i3 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, fillElement);
            ComposeUiNode.Companion.getClass();
            Function0 function02 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(function02);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i3))) {
                Scale$$ExternalSyntheticOutline0.m(i3, composerImpl, i3, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            composerImpl.startReplaceGroup(893013308);
            boolean changed = composerImpl.changed(mutableState);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changed || rememberedValue2 == obj) {
                rememberedValue2 = new ListsKt$$ExternalSyntheticLambda14(mutableState, 10);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            ListsKt.ThemedRow(null, false, (Function0) rememberedValue2, null, null, null, ThreadMap_jvmKt.rememberComposableLambda(437842662, new BrowseViewsKt$AlbumsView$3(track, theme, arrayList, mutableState), composerImpl), composerImpl, 1572864, 59);
            Scale.AnimatedVisibility(((Boolean) mutableState.getValue()).booleanValue(), null, null, null, null, ThreadMap_jvmKt.rememberComposableLambda(333689528, new EqualizerViewKt$BandDetail$2(track, function1, arrayList, library, theme, function0), composerImpl), composerImpl, 1572870);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new SheetsKt$$ExternalSyntheticLambda3(track, arrayList, function1, function0, i, 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void PlainButton(final Function0 onClick, Modifier modifier, boolean z, Shape shape, final ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        int i4;
        boolean z2;
        Shape shape2;
        int i5;
        Modifier modifier3;
        Shape m129RoundedCornerShape0680j_4;
        boolean z3;
        int i6;
        final boolean z4;
        final Shape shape3;
        int i7;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        composerImpl.startRestartGroup(494438027);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changedInstance(onClick) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= composerImpl.changed(modifier2) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                z2 = z;
                i3 |= composerImpl.changed(z2) ? 256 : 128;
                if ((i & 3072) == 0) {
                    if ((i2 & 8) == 0) {
                        shape2 = shape;
                        if (composerImpl.changed(shape2)) {
                            i7 = 2048;
                            i3 |= i7;
                        }
                    } else {
                        shape2 = shape;
                    }
                    i7 = 1024;
                    i3 |= i7;
                } else {
                    shape2 = shape;
                }
                if ((i & 24576) == 0) {
                    i3 |= composerImpl.changedInstance(composableLambdaImpl) ? 16384 : 8192;
                }
                if ((i3 & 9363) == 9362 || !composerImpl.getSkipping()) {
                    composerImpl.startDefaults();
                    if ((i & 1) != 0 || composerImpl.getDefaultsInvalid()) {
                        Modifier modifier4 = i8 != 0 ? Modifier.Companion.$$INSTANCE : modifier2;
                        if (i4 != 0) {
                            z2 = true;
                        }
                        if ((i2 & 8) != 0) {
                            i5 = i3 & (-7169);
                            modifier3 = modifier4;
                            m129RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(8);
                            z3 = z2;
                            composerImpl.endDefaults();
                            Modifier m38clickableXHw0xAI$default = ImageKt.m38clickableXHw0xAI$default(ClipKt.clip(modifier3, m129RoundedCornerShape0680j_4), z3, null, new Role(0), onClick, 2);
                            int i9 = ((i5 >> 3) & 7168) | 48;
                            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                            i6 = composerImpl.compoundKeyHash;
                            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m38clickableXHw0xAI$default);
                            ComposeUiNode.Companion.getClass();
                            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                            composerImpl.startReusableNode();
                            if (composerImpl.inserting) {
                                composerImpl.useNode();
                            } else {
                                composerImpl.createNode(layoutNode$Companion$Constructor$1);
                            }
                            AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                            if (!composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i6))) {
                                Scale$$ExternalSyntheticOutline0.m(i6, composerImpl, i6, composeUiNode$Companion$SetModifier$1);
                            }
                            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
                            composableLambdaImpl.invoke(BoxScopeInstance.INSTANCE, composerImpl, Integer.valueOf(((i9 >> 6) & 112) | 6));
                            composerImpl.end(true);
                            modifier2 = modifier3;
                            z4 = z3;
                            shape3 = m129RoundedCornerShape0680j_4;
                        } else {
                            i5 = i3;
                            modifier3 = modifier4;
                        }
                    } else {
                        composerImpl.skipToGroupEnd();
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                        }
                        i5 = i3;
                        modifier3 = modifier2;
                    }
                    z3 = z2;
                    m129RoundedCornerShape0680j_4 = shape2;
                    composerImpl.endDefaults();
                    Modifier m38clickableXHw0xAI$default2 = ImageKt.m38clickableXHw0xAI$default(ClipKt.clip(modifier3, m129RoundedCornerShape0680j_4), z3, null, new Role(0), onClick, 2);
                    int i92 = ((i5 >> 3) & 7168) | 48;
                    MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                    i6 = composerImpl.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
                    Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, m38clickableXHw0xAI$default2);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (!composerImpl.inserting) {
                    }
                    Scale$$ExternalSyntheticOutline0.m(i6, composerImpl, i6, composeUiNode$Companion$SetModifier$12);
                    AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, ComposeUiNode.Companion.SetModifier);
                    composableLambdaImpl.invoke(BoxScopeInstance.INSTANCE, composerImpl, Integer.valueOf(((i92 >> 6) & 112) | 6));
                    composerImpl.end(true);
                    modifier2 = modifier3;
                    z4 = z3;
                    shape3 = m129RoundedCornerShape0680j_4;
                } else {
                    composerImpl.skipToGroupEnd();
                    z4 = z2;
                    shape3 = shape2;
                }
                RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.common.ControlsKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                            ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImpl;
                            DurationKt.PlainButton(Function0.this, modifier2, z4, shape3, composableLambdaImpl2, (ComposerImpl) obj, updateChangedFlags, i2);
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            z2 = z;
            if ((i & 3072) == 0) {
            }
            if ((i & 24576) == 0) {
            }
            if ((i3 & 9363) == 9362) {
            }
            composerImpl.startDefaults();
            if ((i & 1) != 0) {
            }
            if (i8 != 0) {
            }
            if (i4 != 0) {
            }
            if ((i2 & 8) != 0) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        z2 = z;
        if ((i & 3072) == 0) {
        }
        if ((i & 24576) == 0) {
        }
        if ((i3 & 9363) == 9362) {
        }
        composerImpl.startDefaults();
        if ((i & 1) != 0) {
        }
        if (i8 != 0) {
        }
        if (i4 != 0) {
        }
        if ((i2 & 8) != 0) {
        }
    }

    public static final void PullToRefresh(Function1 onRefresh, Modifier modifier, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(onRefresh, "onRefresh");
        composerImpl.startRestartGroup(645155137);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(onRefresh) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changedInstance(composableLambdaImpl) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (rememberedValue == obj) {
                rememberedValue = Transition$$ExternalSyntheticOutline0.m(AnchoredGroupPath.createCompositionCoroutineScope(composerImpl), composerImpl);
            }
            ContextScope contextScope = ((CompositionScopedCoroutineScopeCanceller) rememberedValue).coroutineScope;
            MutableState rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(onRefresh, composerImpl);
            composerImpl.startReplaceGroup(-613420516);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (rememberedValue2 == obj) {
                rememberedValue2 = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, NeverEqualPolicy.INSTANCE$3);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            MutableState mutableState = (MutableState) rememberedValue2;
            composerImpl.end(false);
            boolean booleanValue = ((Boolean) mutableState.getValue()).booleanValue();
            composerImpl.startReplaceGroup(-613416854);
            boolean changedInstance = composerImpl.changedInstance(contextScope) | composerImpl.changed(rememberUpdatedState);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue3 == obj) {
                rememberedValue3 = new LyricsViewKt$$ExternalSyntheticLambda1(contextScope, mutableState, rememberUpdatedState);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            composerImpl.end(false);
            PullToRefresh(booleanValue, (Function0) rememberedValue3, modifier, composableLambdaImpl, composerImpl, (i2 << 3) & 8064);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MenusKt$$ExternalSyntheticLambda2(i, 2, onRefresh, modifier, composableLambdaImpl);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void ReorderableItem(final LazyItemScopeImpl lazyItemScopeImpl, final ReorderableLazyListState state, final Long l, Modifier modifier, boolean z, Modifier modifier2, final ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, final int i) {
        int i2;
        int i3;
        boolean z2;
        Modifier lazyLayoutAnimateItemElement;
        Modifier modifier3;
        ReorderableLazyListState reorderableLazyListState;
        boolean z3;
        Modifier modifier4;
        boolean z4;
        boolean z5;
        Modifier graphicsLayer;
        final Modifier modifier5;
        final boolean z6;
        final Modifier modifier6;
        boolean z7;
        Modifier graphicsLayer2;
        Intrinsics.checkNotNullParameter(lazyItemScopeImpl, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        composerImpl.startRestartGroup(1460064126);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(lazyItemScopeImpl) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(state) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changedInstance(l) ? 256 : 128;
        }
        int i4 = i2 | 27648;
        if ((196608 & i) == 0) {
            i4 = 93184 | i2;
        }
        if ((1572864 & i) == 0) {
            i4 |= composerImpl.changedInstance(composableLambdaImpl) ? 1048576 : 524288;
        }
        if ((599187 & i4) == 599186 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            modifier5 = modifier;
            z6 = z;
            modifier6 = modifier2;
        } else {
            composerImpl.startDefaults();
            int i5 = i & 1;
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            if (i5 == 0 || composerImpl.getDefaultsInvalid()) {
                SpringSpec spring$default = AnimatableKt.spring$default(0.0f, 400.0f, null, 5);
                Object obj = VisibilityThresholdsKt.visibilityThresholdMap;
                i3 = i4 & (-458753);
                z2 = true;
                lazyLayoutAnimateItemElement = new LazyLayoutAnimateItemElement(spring$default, AnimatableKt.spring$default(0.0f, 400.0f, new IntOffset(TsUtil.IntOffset(1, 1)), 1), AnimatableKt.spring$default(0.0f, 400.0f, null, 5));
                modifier3 = companion;
            } else {
                composerImpl.skipToGroupEnd();
                i3 = i4 & (-458753);
                modifier3 = modifier;
                z2 = z;
                lazyLayoutAnimateItemElement = modifier2;
            }
            composerImpl.endDefaults();
            composerImpl.startReplaceGroup(-1662944964);
            int i6 = i3 & 112;
            boolean z8 = i6 == 32;
            Object rememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
            if (z8 || rememberedValue == neverEqualPolicy) {
                reorderableLazyListState = state;
                z3 = false;
                rememberedValue = new ReorderableLazyListKt$$ExternalSyntheticLambda4(reorderableLazyListState, 0 == true ? 1 : 0);
                composerImpl.updateRememberedValue(rememberedValue);
            } else {
                reorderableLazyListState = state;
                z3 = false;
            }
            composerImpl.end(z3);
            DerivedSnapshotState derivedStateOf = AnchoredGroupPath.derivedStateOf((Function0) rememberedValue);
            DerivedSnapshotState derivedStateOf2 = AnchoredGroupPath.derivedStateOf(new ScrollerKt$$ExternalSyntheticLambda0(l, 12, reorderableLazyListState));
            if (((Boolean) derivedStateOf2.getValue()).booleanValue()) {
                composerImpl.startReplaceGroup(-11568592);
                ZIndexElement zIndexElement = new ZIndexElement();
                int ordinal = ((Orientation) derivedStateOf.getValue()).ordinal();
                if (ordinal == 0) {
                    composerImpl.startReplaceGroup(-1662937274);
                    composerImpl.startReplaceGroup(-1662936840);
                    z4 = i6 == 32;
                    Object rememberedValue2 = composerImpl.rememberedValue();
                    if (z4 || rememberedValue2 == neverEqualPolicy) {
                        z7 = false;
                        rememberedValue2 = new ReorderableLazyListKt$$ExternalSyntheticLambda5(reorderableLazyListState, 0 == true ? 1 : 0);
                        composerImpl.updateRememberedValue(rememberedValue2);
                    } else {
                        z7 = false;
                    }
                    composerImpl.end(z7);
                    graphicsLayer2 = ColorKt.graphicsLayer(companion, (Function1) rememberedValue2);
                    composerImpl.end(z7);
                } else {
                    if (ordinal != 1) {
                        composerImpl.startReplaceGroup(-1662939282);
                        composerImpl.end(false);
                        throw new HttpException();
                    }
                    composerImpl.startReplaceGroup(-1662932538);
                    composerImpl.startReplaceGroup(-1662932104);
                    z4 = i6 == 32;
                    Object rememberedValue3 = composerImpl.rememberedValue();
                    if (z4 || rememberedValue3 == neverEqualPolicy) {
                        rememberedValue3 = new ReorderableLazyListKt$$ExternalSyntheticLambda5(reorderableLazyListState, 2);
                        composerImpl.updateRememberedValue(rememberedValue3);
                    }
                    z7 = false;
                    composerImpl.end(false);
                    graphicsLayer2 = ColorKt.graphicsLayer(companion, (Function1) rememberedValue3);
                    composerImpl.end(false);
                }
                modifier4 = zIndexElement.then(graphicsLayer2);
                composerImpl.end(z7);
            } else if (l.equals(reorderableLazyListState.previousDraggingItemKey$delegate.getValue())) {
                composerImpl.startReplaceGroup(-11128268);
                ZIndexElement zIndexElement2 = new ZIndexElement();
                int ordinal2 = ((Orientation) derivedStateOf.getValue()).ordinal();
                if (ordinal2 == 0) {
                    composerImpl.startReplaceGroup(-1662923084);
                    composerImpl.startReplaceGroup(-1662922650);
                    z4 = i6 == 32;
                    Object rememberedValue4 = composerImpl.rememberedValue();
                    if (z4 || rememberedValue4 == neverEqualPolicy) {
                        rememberedValue4 = new ReorderableLazyListKt$$ExternalSyntheticLambda5(reorderableLazyListState, 3);
                        composerImpl.updateRememberedValue(rememberedValue4);
                    }
                    z5 = false;
                    composerImpl.end(false);
                    graphicsLayer = ColorKt.graphicsLayer(companion, (Function1) rememberedValue4);
                    composerImpl.end(false);
                } else {
                    if (ordinal2 != 1) {
                        composerImpl.startReplaceGroup(-1662925078);
                        composerImpl.end(false);
                        throw new HttpException();
                    }
                    composerImpl.startReplaceGroup(-1662917900);
                    composerImpl.startReplaceGroup(-1662917466);
                    z4 = i6 == 32;
                    Object rememberedValue5 = composerImpl.rememberedValue();
                    if (z4 || rememberedValue5 == neverEqualPolicy) {
                        rememberedValue5 = new ReorderableLazyListKt$$ExternalSyntheticLambda5(reorderableLazyListState, 4);
                        composerImpl.updateRememberedValue(rememberedValue5);
                    }
                    z5 = false;
                    composerImpl.end(false);
                    graphicsLayer = ColorKt.graphicsLayer(companion, (Function1) rememberedValue5);
                    composerImpl.end(false);
                }
                modifier4 = zIndexElement2.then(graphicsLayer);
                composerImpl.end(z5);
            } else {
                composerImpl.startReplaceGroup(-10714728);
                composerImpl.end(false);
                modifier4 = lazyLayoutAnimateItemElement;
            }
            zaa.ReorderableCollectionItem(state, l, modifier3.then(modifier4), z2, ((Boolean) derivedStateOf2.getValue()).booleanValue(), composableLambdaImpl, composerImpl, (i3 >> 3) & 466046);
            modifier5 = modifier3;
            z6 = z2;
            modifier6 = lazyLayoutAnimateItemElement;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: sh.calvin.reorderable.ReorderableLazyListKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    Long l2 = l;
                    ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImpl;
                    DurationKt.ReorderableItem(LazyItemScopeImpl.this, state, l2, modifier5, z6, modifier6, composableLambdaImpl2, (ComposerImpl) obj2, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x01e9, code lost:
    
        if (r11 == r10) goto L110;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0194  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SegmentedPicker(List options, Object obj, Function1 function1, Modifier modifier, boolean z, Function1 function12, ComposerImpl composerImpl, int i, int i2) {
        Modifier modifier2;
        int i3;
        boolean z2;
        int i4;
        Function1 function13;
        boolean z3;
        long j;
        int i5;
        boolean z4;
        Function1 function14;
        Modifier modifier3;
        Theme theme;
        long j2;
        NeverEqualPolicy neverEqualPolicy;
        float f;
        Theme theme2;
        long Color;
        long Color2;
        RecomposeScopeImpl endRestartGroup;
        Object obj2 = obj;
        Function1 onSelect = function1;
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(onSelect, "onSelect");
        composerImpl.startRestartGroup(751240024);
        int i6 = (i & 6) == 0 ? (composerImpl.changedInstance(options) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i6 |= (i & 64) == 0 ? composerImpl.changed(obj2) : composerImpl.changedInstance(obj2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i6 |= composerImpl.changedInstance(onSelect) ? 256 : 128;
        }
        int i7 = i2 & 8;
        if (i7 != 0) {
            i6 |= 3072;
        } else if ((i & 3072) == 0) {
            modifier2 = modifier;
            i6 |= composerImpl.changed(modifier2) ? 2048 : 1024;
            i3 = i2 & 16;
            if (i3 == 0) {
                i6 |= 24576;
            } else if ((i & 24576) == 0) {
                z2 = z;
                i6 |= composerImpl.changed(z2) ? 16384 : 8192;
                i4 = i2 & 32;
                if (i4 != 0) {
                    i6 |= 196608;
                } else if ((196608 & i) == 0) {
                    function13 = function12;
                    i6 |= composerImpl.changedInstance(function13) ? 131072 : 65536;
                    if ((74899 & i6) == 74898 || !composerImpl.getSkipping()) {
                        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                        Modifier modifier4 = i7 == 0 ? companion : modifier2;
                        boolean z5 = i3 == 0 ? true : z2;
                        NeverEqualPolicy neverEqualPolicy2 = Composer$Companion.Empty;
                        if (i4 != 0) {
                            composerImpl.startReplaceGroup(-500331088);
                            Object rememberedValue = composerImpl.rememberedValue();
                            if (rememberedValue == neverEqualPolicy2) {
                                rememberedValue = new ID3TagWriter$$ExternalSyntheticLambda3(24);
                                composerImpl.updateRememberedValue(rememberedValue);
                            }
                            composerImpl.end(false);
                            function13 = (Function1) rememberedValue;
                        }
                        Theme theme3 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                        z3 = theme3.isDark;
                        NeverEqualPolicy neverEqualPolicy3 = neverEqualPolicy2;
                        long j3 = theme3.surfaceElevated;
                        if (z3) {
                            j = theme3.surface;
                        } else {
                            Color2 = ColorKt.Color(Color.m319getRedimpl(r7), Color.m318getGreenimpl(r7), Color.m316getBlueimpl(r7), 0.17f, Color.m317getColorSpaceimpl(Color.White));
                            j = ColorKt.m323compositeOverOWjLjI(Color2, j3);
                        }
                        long j4 = j;
                        Modifier clip = ClipKt.clip(SizeKt.m97height3ABfNKs(modifier4.then(SizeKt.FillWholeMaxWidth), 34), RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(9));
                        Lock lock = ColorKt.RectangleShape;
                        Modifier m90padding3ABfNKs = OffsetKt.m90padding3ABfNKs(ImageKt.m34backgroundbw27NRU(clip, j3, lock), 2);
                        RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
                        i5 = composerImpl.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                        Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m90padding3ABfNKs);
                        ComposeUiNode.Companion.getClass();
                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                        composerImpl.startReusableNode();
                        if (composerImpl.inserting) {
                            composerImpl.useNode();
                        } else {
                            composerImpl.createNode(layoutNode$Companion$Constructor$1);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                        if (!composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i5))) {
                            Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$1);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        composerImpl.startReplaceGroup(-568757474);
                        for (Object obj3 : options) {
                            boolean areEqual = Intrinsics.areEqual(obj3, obj2);
                            Modifier clip2 = ClipKt.clip(SizeKt.fillMaxHeight(rowScopeInstance.weight(companion, 1.0f, true), 1.0f), RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(7));
                            if (areEqual) {
                                theme = theme3;
                                j2 = j4;
                            } else {
                                theme = theme3;
                                j2 = Color.Transparent;
                            }
                            Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(clip2, j2, lock);
                            Role role = new Role(4);
                            composerImpl.startReplaceGroup(-568747089);
                            RowScopeInstance rowScopeInstance2 = rowScopeInstance;
                            boolean changed = composerImpl.changed(areEqual) | ((i6 & 896) == 256) | composerImpl.changedInstance(obj3);
                            Object rememberedValue2 = composerImpl.rememberedValue();
                            if (changed) {
                                neverEqualPolicy = neverEqualPolicy3;
                            } else {
                                neverEqualPolicy = neverEqualPolicy3;
                            }
                            rememberedValue2 = new RootViewKt$$ExternalSyntheticLambda14(areEqual, onSelect, obj3);
                            composerImpl.updateRememberedValue(rememberedValue2);
                            composerImpl.end(false);
                            Modifier m38clickableXHw0xAI$default = ImageKt.m38clickableXHw0xAI$default(m34backgroundbw27NRU, z5, null, role, (Function0) rememberedValue2, 2);
                            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                            int i8 = composerImpl.compoundKeyHash;
                            PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
                            Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, m38clickableXHw0xAI$default);
                            ComposeUiNode.Companion.getClass();
                            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
                            composerImpl.startReusableNode();
                            int i9 = i6;
                            if (composerImpl.inserting) {
                                composerImpl.createNode(layoutNode$Companion$Constructor$12);
                            } else {
                                composerImpl.useNode();
                            }
                            AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
                            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i8))) {
                                Scale$$ExternalSyntheticOutline0.m(i8, composerImpl, i8, composeUiNode$Companion$SetModifier$12);
                            }
                            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, ComposeUiNode.Companion.SetModifier);
                            String str = (String) function13.invoke(obj3);
                            TextStyle system = ImageLoaders.system(13, areEqual ? FontWeight.SemiBold : FontWeight.Normal, false, composerImpl, 4);
                            if (z5) {
                                theme2 = theme;
                                f = 1.0f;
                            } else {
                                f = 0.4f;
                                theme2 = theme;
                            }
                            Color = ColorKt.Color(Color.m319getRedimpl(r5), Color.m318getGreenimpl(r5), Color.m316getBlueimpl(r5), f, Color.m317getColorSpaceimpl(theme2.textPrimary));
                            Theme theme4 = theme2;
                            TextKt.m227Text4IGK_g(str, OffsetKt.m92paddingVpY3zN4$default(companion, 4, 0.0f, 2), Color, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, system, composerImpl, 48, 3120, 55288);
                            composerImpl.end(true);
                            obj2 = obj;
                            onSelect = function1;
                            rowScopeInstance = rowScopeInstance2;
                            i6 = i9;
                            neverEqualPolicy3 = neverEqualPolicy;
                            theme3 = theme4;
                            function13 = function13;
                            companion = companion;
                            modifier4 = modifier4;
                            lock = lock;
                        }
                        composerImpl.end(false);
                        composerImpl.end(true);
                        z4 = z5;
                        function14 = function13;
                        modifier3 = modifier4;
                    } else {
                        composerImpl.skipToGroupEnd();
                        modifier3 = modifier2;
                        z4 = z2;
                        function14 = function13;
                    }
                    endRestartGroup = composerImpl.endRestartGroup();
                    if (endRestartGroup == null) {
                        endRestartGroup.block = new ListsKt$$ExternalSyntheticLambda1(options, obj, function1, modifier3, z4, function14, i, i2);
                        return;
                    }
                    return;
                }
                function13 = function12;
                if ((74899 & i6) == 74898) {
                }
                Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                if (i7 == 0) {
                }
                if (i3 == 0) {
                }
                NeverEqualPolicy neverEqualPolicy22 = Composer$Companion.Empty;
                if (i4 != 0) {
                }
                Theme theme32 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                z3 = theme32.isDark;
                NeverEqualPolicy neverEqualPolicy32 = neverEqualPolicy22;
                long j32 = theme32.surfaceElevated;
                if (z3) {
                }
                long j42 = j;
                Modifier clip3 = ClipKt.clip(SizeKt.m97height3ABfNKs(modifier4.then(SizeKt.FillWholeMaxWidth), 34), RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(9));
                Lock lock2 = ColorKt.RectangleShape;
                Modifier m90padding3ABfNKs2 = OffsetKt.m90padding3ABfNKs(ImageKt.m34backgroundbw27NRU(clip3, j32, lock2), 2);
                RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
                i5 = composerImpl.compoundKeyHash;
                PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
                Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl, m90padding3ABfNKs2);
                ComposeUiNode.Companion.getClass();
                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$13 = ComposeUiNode.Companion.Constructor;
                composerImpl.startReusableNode();
                if (composerImpl.inserting) {
                }
                AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope3, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetCompositeKeyHash;
                if (!composerImpl.inserting) {
                }
                Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$13);
                AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier3, ComposeUiNode.Companion.SetModifier);
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                composerImpl.startReplaceGroup(-568757474);
                while (r32.hasNext()) {
                }
                composerImpl.end(false);
                composerImpl.end(true);
                z4 = z5;
                function14 = function13;
                modifier3 = modifier4;
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            z2 = z;
            i4 = i2 & 32;
            if (i4 != 0) {
            }
            function13 = function12;
            if ((74899 & i6) == 74898) {
            }
            Modifier.Companion companion22 = Modifier.Companion.$$INSTANCE;
            if (i7 == 0) {
            }
            if (i3 == 0) {
            }
            NeverEqualPolicy neverEqualPolicy222 = Composer$Companion.Empty;
            if (i4 != 0) {
            }
            Theme theme322 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            z3 = theme322.isDark;
            NeverEqualPolicy neverEqualPolicy322 = neverEqualPolicy222;
            long j322 = theme322.surfaceElevated;
            if (z3) {
            }
            long j422 = j;
            Modifier clip32 = ClipKt.clip(SizeKt.m97height3ABfNKs(modifier4.then(SizeKt.FillWholeMaxWidth), 34), RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(9));
            Lock lock22 = ColorKt.RectangleShape;
            Modifier m90padding3ABfNKs22 = OffsetKt.m90padding3ABfNKs(ImageKt.m34backgroundbw27NRU(clip32, j322, lock22), 2);
            RowMeasurePolicy rowMeasurePolicy22 = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
            i5 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope32 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier32 = Actual_jvmKt.materializeModifier(composerImpl, m90padding3ABfNKs22);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$132 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
            }
            AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy22, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope32, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$132 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (!composerImpl.inserting) {
            }
            Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$132);
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier32, ComposeUiNode.Companion.SetModifier);
            RowScopeInstance rowScopeInstance32 = RowScopeInstance.INSTANCE;
            composerImpl.startReplaceGroup(-568757474);
            while (r32.hasNext()) {
            }
            composerImpl.end(false);
            composerImpl.end(true);
            z4 = z5;
            function14 = function13;
            modifier3 = modifier4;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i3 = i2 & 16;
        if (i3 == 0) {
        }
        z2 = z;
        i4 = i2 & 32;
        if (i4 != 0) {
        }
        function13 = function12;
        if ((74899 & i6) == 74898) {
        }
        Modifier.Companion companion222 = Modifier.Companion.$$INSTANCE;
        if (i7 == 0) {
        }
        if (i3 == 0) {
        }
        NeverEqualPolicy neverEqualPolicy2222 = Composer$Companion.Empty;
        if (i4 != 0) {
        }
        Theme theme3222 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
        z3 = theme3222.isDark;
        NeverEqualPolicy neverEqualPolicy3222 = neverEqualPolicy2222;
        long j3222 = theme3222.surfaceElevated;
        if (z3) {
        }
        long j4222 = j;
        Modifier clip322 = ClipKt.clip(SizeKt.m97height3ABfNKs(modifier4.then(SizeKt.FillWholeMaxWidth), 34), RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(9));
        Lock lock222 = ColorKt.RectangleShape;
        Modifier m90padding3ABfNKs222 = OffsetKt.m90padding3ABfNKs(ImageKt.m34backgroundbw27NRU(clip322, j3222, lock222), 2);
        RowMeasurePolicy rowMeasurePolicy222 = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
        i5 = composerImpl.compoundKeyHash;
        PersistentCompositionLocalMap currentCompositionLocalScope322 = composerImpl.currentCompositionLocalScope();
        Modifier materializeModifier322 = Actual_jvmKt.materializeModifier(composerImpl, m90padding3ABfNKs222);
        ComposeUiNode.Companion.getClass();
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1322 = ComposeUiNode.Companion.Constructor;
        composerImpl.startReusableNode();
        if (composerImpl.inserting) {
        }
        AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy222, ComposeUiNode.Companion.SetMeasurePolicy);
        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope322, ComposeUiNode.Companion.SetResolvedCompositionLocals);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1322 = ComposeUiNode.Companion.SetCompositeKeyHash;
        if (!composerImpl.inserting) {
        }
        Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$1322);
        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier322, ComposeUiNode.Companion.SetModifier);
        RowScopeInstance rowScopeInstance322 = RowScopeInstance.INSTANCE;
        composerImpl.startReplaceGroup(-568757474);
        while (r32.hasNext()) {
        }
        composerImpl.end(false);
        composerImpl.end(true);
        z4 = z5;
        function14 = function13;
        modifier3 = modifier4;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x006a, code lost:
    
        if ((r20 & 2) != 0) goto L41;
     */
    /* renamed from: SmallTextButton-3IgeMak, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m730SmallTextButton3IgeMak(final String str, long j, final Function0 function0, ComposerImpl composerImpl, final int i, final int i2) {
        int i3;
        long j2;
        final long j3;
        int i4;
        composerImpl.startRestartGroup(1129359811);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                j2 = j;
                if (composerImpl.changed(j2)) {
                    i4 = 32;
                    i3 |= i4;
                }
            } else {
                j2 = j;
            }
            i4 = 16;
            i3 |= i4;
        } else {
            j2 = j;
        }
        if ((i & 384) == 0) {
            i3 |= composerImpl.changedInstance(function0) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            j3 = j2;
        } else {
            composerImpl.startDefaults();
            if ((i & 1) == 0 || composerImpl.getDefaultsInvalid()) {
                if ((i2 & 2) != 0) {
                    j2 = ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).accent;
                    i3 &= -113;
                }
                long j4 = j2;
                composerImpl.endDefaults();
                PlainButton(function0, null, false, null, ThreadMap_jvmKt.rememberComposableLambda(878678157, new ControlsKt$SwipeToDeleteRow$2(j4, str), composerImpl), composerImpl, ((i3 >> 6) & 14) | 24576, 14);
                j3 = j4;
            } else {
                composerImpl.skipToGroupEnd();
            }
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.browse.DuplicatesViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    Function0 function02 = function0;
                    DurationKt.m730SmallTextButton3IgeMak(str, j3, function02, (ComposerImpl) obj, updateChangedFlags, i2);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b4, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r53.rememberedValue(), java.lang.Integer.valueOf(r4)) == false) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SongCopyCard(Track track, String str, Function0 function0, ComposerImpl composerImpl, int i) {
        int i2;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1;
        long Color;
        long Color2;
        Theme theme;
        ComposerImpl composerImpl2;
        boolean z;
        Function0 function02;
        composerImpl.startRestartGroup(663411389);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(track) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changedInstance(function0) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 147) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            function02 = function0;
        } else {
            Theme theme2 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            float f = 12;
            Modifier m90padding3ABfNKs = OffsetKt.m90padding3ABfNKs(m740cardBackgroundwH6b6FI$default(SizeKt.FillWholeMaxWidth, theme2), f);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.Top, composerImpl, 48);
            int i4 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m90padding3ABfNKs);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetMeasurePolicy;
            AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, composeUiNode$Companion$SetModifier$12);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$13);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting) {
                composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$13;
            } else {
                composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$13;
            }
            Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$14);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15 = ComposeUiNode.Companion.SetModifier;
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, composeUiNode$Companion$SetModifier$15);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            float f2 = 8;
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$16 = composeUiNode$Companion$SetModifier$1;
            ComponentsKt.m686ArtworkView1yyLQnY(54, f2, 3456, 50, composerImpl, null, track.artworkKey, null, false);
            OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(f));
            Modifier weight = rowScopeInstance.weight(companion, 1.0f, true);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(3), Alignment.Companion.Start, composerImpl, 6);
            int i5 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, weight);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, composeUiNode$Companion$SetModifier$12);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$16);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i5))) {
                Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$14);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, composeUiNode$Companion$SetModifier$15);
            String displayTitle = track.getDisplayTitle();
            FontWeight fontWeight = FontWeight.SemiBold;
            TextKt.m227Text4IGK_g(displayTitle, null, theme2.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(15, fontWeight, false, composerImpl, 4), composerImpl, 0, 0, 65530);
            TextKt.m227Text4IGK_g(ErrorCode$EnumUnboxingLocalUtility.m(track.getDisplayArtist(), " — ", track.getDisplayAlbum()), null, theme2.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(13, null, false, composerImpl, 6), composerImpl, 0, 0, 65530);
            ArrayList mutableListOf = CollectionsKt__CollectionsKt.mutableListOf(Lifecycles.getTimecode(track.duration), track.getQualityBadge());
            long j = track.fileSize;
            if (j > 0) {
                mutableListOf.add(Lifecycles.getByteSize(j));
            }
            TextKt.m227Text4IGK_g(CollectionsKt.joinToString$default(mutableListOf, " · ", null, null, null, 62), null, theme2.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(12, null, false, composerImpl, 6), composerImpl, 0, 0, 65530);
            String placeOf = placeOf(track);
            TextStyle system = ImageLoaders.system(11, null, false, composerImpl, 6);
            long j2 = theme2.textSecondary;
            Color = ColorKt.Color(Color.m319getRedimpl(j2), Color.m318getGreenimpl(j2), Color.m316getBlueimpl(j2), 0.8f, Color.m317getColorSpaceimpl(j2));
            TextKt.m227Text4IGK_g(placeOf, null, Color, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, system, composerImpl, 0, 3120, 55290);
            String fileName = track.getFileName();
            TextStyle system2 = ImageLoaders.system(11, null, false, composerImpl, 6);
            Color2 = ColorKt.Color(Color.m319getRedimpl(j2), Color.m318getGreenimpl(j2), Color.m316getBlueimpl(j2), 0.8f, Color.m317getColorSpaceimpl(j2));
            TextKt.m227Text4IGK_g(fileName, null, Color2, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, system2, composerImpl, 0, 3120, 55290);
            composerImpl.startReplaceGroup(-1447976517);
            if (str != null) {
                theme = theme2;
                TextKt.m227Text4IGK_g(str, OffsetKt.m94paddingqDBjuR0$default(companion, 0.0f, 1, 0.0f, 0.0f, 13), theme2.accent, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(11, fontWeight, false, composerImpl, 4), composerImpl, ((i3 >> 3) & 14) | 48, 0, 65528);
                composerImpl2 = composerImpl;
                z = false;
            } else {
                theme = theme2;
                composerImpl2 = composerImpl;
                z = false;
            }
            composerImpl2.end(z);
            composerImpl2.end(true);
            composerImpl2.startReplaceGroup(-153613554);
            function02 = function0;
            if (function02 != null) {
                OffsetKt.Spacer(composerImpl2, SizeKt.m107width3ABfNKs(f2));
                PercentCornerSize percentCornerSize = new PercentCornerSize(50);
                PlainButton(function0, null, false, new RoundedCornerShape(percentCornerSize, percentCornerSize, percentCornerSize, percentCornerSize), ThreadMap_jvmKt.rememberComposableLambda(497701746, new DuplicatesViewKt$Ask$6$3(theme, 1), composerImpl2), composerImpl, ((i3 >> 6) & 14) | 24576, 6);
            }
            composerImpl2.end(z);
            composerImpl2.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MenusKt$$ExternalSyntheticLambda2(track, str, function02, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SourceBadge(final LookupSource source, boolean z, Modifier modifier, ComposerImpl composerImpl, final int i, final int i2) {
        int i3;
        boolean z2;
        int i4;
        long Color;
        boolean z3;
        Object rememberedValue;
        int i5;
        final boolean z4;
        final Modifier modifier2;
        RecomposeScopeImpl endRestartGroup;
        Intrinsics.checkNotNullParameter(source, "source");
        composerImpl.startRestartGroup(1487883453);
        if ((i & 6) == 0) {
            i3 = i | (composerImpl.changed(source) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            z2 = z;
            i3 |= composerImpl.changed(z2) ? 32 : 16;
            i4 = i3 | 384;
            if ((i4 & 147) == 146 || !composerImpl.getSkipping()) {
                boolean z5 = i6 == 0 ? true : z2;
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                long j = !z5 ? theme.accent : theme.textSecondary;
                Modifier clip = ClipKt.clip(companion, RoundedCornerShapeKt.CircleShape);
                Color = ColorKt.Color(Color.m319getRedimpl(j), Color.m318getGreenimpl(j), Color.m316getBlueimpl(j), 0.15f, Color.m317getColorSpaceimpl(j));
                Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(clip, Color, ColorKt.RectangleShape);
                composerImpl.startReplaceGroup(-1948035318);
                z3 = (i4 & 14) != 4;
                rememberedValue = composerImpl.rememberedValue();
                if (!z3 || rememberedValue == Composer$Companion.Empty) {
                    rememberedValue = new DiskLruCache$$ExternalSyntheticLambda0(20, source);
                    composerImpl.updateRememberedValue(rememberedValue);
                }
                composerImpl.end(false);
                Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(SemanticsModifierKt.semantics(m34backgroundbw27NRU, false, (Function1) rememberedValue), 5, 2);
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                i5 = composerImpl.compoundKeyHash;
                PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m91paddingVpY3zN4);
                ComposeUiNode.Companion.getClass();
                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                composerImpl.startReusableNode();
                if (composerImpl.inserting) {
                    composerImpl.useNode();
                } else {
                    composerImpl.createNode(layoutNode$Companion$Constructor$1);
                }
                AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                if (!composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i5))) {
                    Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$1);
                }
                AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
                String upperCase = source.getShortName().toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                TextKt.m227Text4IGK_g(upperCase, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(9, FontWeight.Bold, false, composerImpl, 4), composerImpl, 0, 3072, 57338);
                composerImpl.end(true);
                z4 = z5;
                modifier2 = companion;
            } else {
                composerImpl.skipToGroupEnd();
                modifier2 = modifier;
                z4 = z2;
            }
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.tags.AutoTagViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                        Modifier modifier3 = modifier2;
                        DurationKt.SourceBadge(LookupSource.this, z4, modifier3, (ComposerImpl) obj, updateChangedFlags, i2);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        z2 = z;
        i4 = i3 | 384;
        if ((i4 & 147) == 146) {
        }
        if (i6 == 0) {
        }
        Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
        Theme theme2 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
        long j2 = !z5 ? theme2.accent : theme2.textSecondary;
        Modifier clip2 = ClipKt.clip(companion2, RoundedCornerShapeKt.CircleShape);
        Color = ColorKt.Color(Color.m319getRedimpl(j2), Color.m318getGreenimpl(j2), Color.m316getBlueimpl(j2), 0.15f, Color.m317getColorSpaceimpl(j2));
        Modifier m34backgroundbw27NRU2 = ImageKt.m34backgroundbw27NRU(clip2, Color, ColorKt.RectangleShape);
        composerImpl.startReplaceGroup(-1948035318);
        if ((i4 & 14) != 4) {
        }
        rememberedValue = composerImpl.rememberedValue();
        if (!z3) {
        }
        rememberedValue = new DiskLruCache$$ExternalSyntheticLambda0(20, source);
        composerImpl.updateRememberedValue(rememberedValue);
        composerImpl.end(false);
        Modifier m91paddingVpY3zN42 = OffsetKt.m91paddingVpY3zN4(SemanticsModifierKt.semantics(m34backgroundbw27NRU2, false, (Function1) rememberedValue), 5, 2);
        MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
        i5 = composerImpl.compoundKeyHash;
        PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
        Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, m91paddingVpY3zN42);
        ComposeUiNode.Companion.getClass();
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
        composerImpl.startReusableNode();
        if (composerImpl.inserting) {
        }
        AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
        if (!composerImpl.inserting) {
        }
        Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$12);
        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, ComposeUiNode.Companion.SetModifier);
        String upperCase2 = source.getShortName().toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        TextKt.m227Text4IGK_g(upperCase2, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(9, FontWeight.Bold, false, composerImpl, 4), composerImpl, 0, 3072, 57338);
        composerImpl.end(true);
        z4 = z5;
        modifier2 = companion2;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void StatusText(String str, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-1990053323);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            ListsKt.ThemedRow(null, false, null, null, null, null, ThreadMap_jvmKt.rememberComposableLambda(-1893718673, new ListsKt$sectionItems$1(str, 2), composerImpl), composerImpl, 1572864, 63);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new LyricsViewKt$$ExternalSyntheticLambda3(i, 2, str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x012a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0158 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x004e  */
    /* renamed from: SwipeToDeleteRow-cd68TDI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m731SwipeToDeleteRowcd68TDI(final Function0 onDelete, Modifier modifier, boolean z, String str, String str2, long j, final ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, final int i, final int i2) {
        int i3;
        boolean z2;
        int i4;
        String str3;
        int i5;
        long j2;
        String str4;
        Modifier modifier2;
        String str5;
        Object rememberedValue;
        Object obj;
        boolean changedInstance;
        Object rememberedValue2;
        boolean changed;
        Object rememberedValue3;
        boolean z3;
        boolean changed2;
        Object rememberedValue4;
        final long j3;
        final String str6;
        final String str7;
        final Modifier modifier3;
        final boolean z4;
        RecomposeScopeImpl endRestartGroup;
        int i6;
        Intrinsics.checkNotNullParameter(onDelete, "onDelete");
        composerImpl.startRestartGroup(878404563);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changedInstance(onDelete) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i3 | 48;
        int i8 = i2 & 4;
        if (i8 != 0) {
            i7 = i3 | 432;
        } else if ((i & 384) == 0) {
            z2 = z;
            i7 |= composerImpl.changed(z2) ? 256 : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i7 |= 3072;
            } else if ((i & 3072) == 0) {
                str3 = str;
                i7 |= composerImpl.changed(str3) ? 2048 : 1024;
                i5 = i7 | 24576;
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        j2 = j;
                        if (composerImpl.changed(j2)) {
                            i6 = 131072;
                            i5 |= i6;
                        }
                    } else {
                        j2 = j;
                    }
                    i6 = 65536;
                    i5 |= i6;
                } else {
                    j2 = j;
                }
                if ((1572864 & i) == 0) {
                    i5 |= composerImpl.changedInstance(composableLambdaImpl) ? 1048576 : 524288;
                }
                if ((599187 & i5) == 599186 || !composerImpl.getSkipping()) {
                    composerImpl.startDefaults();
                    if ((i & 1) != 0 || composerImpl.getDefaultsInvalid()) {
                        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                        if (i8 != 0) {
                            z2 = true;
                        }
                        if (i4 != 0) {
                            str3 = "Delete";
                        }
                        if ((i2 & 32) != 0) {
                            j2 = ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).background;
                            i5 &= -458753;
                        }
                        str4 = str3;
                        modifier2 = companion;
                        str5 = "trash";
                    } else {
                        composerImpl.skipToGroupEnd();
                        if ((i2 & 32) != 0) {
                            i5 &= -458753;
                        }
                        modifier2 = modifier;
                        str5 = str2;
                        str4 = str3;
                    }
                    composerImpl.endDefaults();
                    Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                    Object rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(onDelete, composerImpl);
                    composerImpl.startReplaceGroup(1381586711);
                    rememberedValue = composerImpl.rememberedValue();
                    obj = Composer$Companion.Empty;
                    Object obj2 = rememberedValue;
                    if (rememberedValue == obj) {
                        long[] jArr = {0};
                        composerImpl.updateRememberedValue(jArr);
                        obj2 = jArr;
                    }
                    Object obj3 = (long[]) obj2;
                    composerImpl.end(false);
                    composerImpl.startReplaceGroup(1381590512);
                    changedInstance = composerImpl.changedInstance(obj3) | composerImpl.changed(rememberUpdatedState);
                    rememberedValue2 = composerImpl.rememberedValue();
                    if (!changedInstance || rememberedValue2 == obj) {
                        rememberedValue2 = new QueueModel$$ExternalSyntheticLambda2(obj3, 8, rememberUpdatedState);
                        composerImpl.updateRememberedValue(rememberedValue2);
                    }
                    Object obj4 = (Function1) rememberedValue2;
                    composerImpl.end(false);
                    float f = SwipeToDismissBoxKt.DismissVelocityThreshold;
                    Object obj5 = SwipeToDismissBoxValue.Settled;
                    composerImpl.startReplaceGroup(-1853326336);
                    ProvidableCompositionLocal providableCompositionLocal = CompositionLocalsKt.LocalDensity;
                    Density density = (Density) composerImpl.consume(providableCompositionLocal);
                    changed = composerImpl.changed(density);
                    rememberedValue3 = composerImpl.rememberedValue();
                    if (!changed || rememberedValue3 == obj) {
                        z3 = z2;
                        rememberedValue3 = new SheetState$anchoredDraggableState$1(density, 1);
                        composerImpl.updateRememberedValue(rememberedValue3);
                    } else {
                        z3 = z2;
                    }
                    Object obj6 = (Function1) rememberedValue3;
                    composerImpl.end(false);
                    Object obj7 = (Density) composerImpl.consume(providableCompositionLocal);
                    Object[] objArr = new Object[0];
                    SheetState$Companion$Saver$1 sheetState$Companion$Saver$1 = SheetState$Companion$Saver$1.INSTANCE$11;
                    Modifier modifier4 = modifier2;
                    int i9 = i5;
                    AppBarKt$settleAppBar$2 appBarKt$settleAppBar$2 = new AppBarKt$settleAppBar$2(obj7, obj4, obj6, 15);
                    LoaderManagerImpl loaderManagerImpl = SaverKt.AutoSaver;
                    LoaderManagerImpl loaderManagerImpl2 = new LoaderManagerImpl(sheetState$Companion$Saver$1, 6, appBarKt$settleAppBar$2);
                    changed2 = composerImpl.changed(obj5) | composerImpl.changed(obj7) | composerImpl.changed(obj4) | composerImpl.changed(obj6);
                    rememberedValue4 = composerImpl.rememberedValue();
                    if (!changed2 || rememberedValue4 == obj) {
                        rememberedValue4 = new AndroidDialog_androidKt$Dialog$2$1(obj5, obj7, obj4, obj6, 5);
                        composerImpl.updateRememberedValue(rememberedValue4);
                    }
                    SwipeToDismissBoxKt.SwipeToDismissBox((SwipeToDismissBoxState) MathHelpersKt.rememberSaveable(objArr, loaderManagerImpl2, (Function0) rememberedValue4, composerImpl, 0, 4), ThreadMap_jvmKt.rememberComposableLambda(1070878325, new ControlsKt$SwipeToDeleteRow$1(theme, str4, str5), composerImpl), modifier4, false, z3, false, ThreadMap_jvmKt.rememberComposableLambda(-1952141936, new ControlsKt$SwipeToDeleteRow$2(j2, composableLambdaImpl), composerImpl), composerImpl, ((i9 << 3) & 896) | 1575984 | (57344 & (i9 << 6)));
                    j3 = j2;
                    str6 = str5;
                    str7 = str4;
                    modifier3 = modifier4;
                    z4 = z3;
                } else {
                    composerImpl.skipToGroupEnd();
                    modifier3 = modifier;
                    str6 = str2;
                    z4 = z2;
                    str7 = str3;
                    j3 = j2;
                }
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.common.ControlsKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj8, Object obj9) {
                            ((Integer) obj9).getClass();
                            int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                            ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImpl;
                            DurationKt.m731SwipeToDeleteRowcd68TDI(Function0.this, modifier3, z4, str7, str6, j3, composableLambdaImpl2, (ComposerImpl) obj8, updateChangedFlags, i2);
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            str3 = str;
            i5 = i7 | 24576;
            if ((196608 & i) == 0) {
            }
            if ((1572864 & i) == 0) {
            }
            if ((599187 & i5) == 599186) {
            }
            composerImpl.startDefaults();
            if ((i & 1) != 0) {
            }
            Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
            if (i8 != 0) {
            }
            if (i4 != 0) {
            }
            if ((i2 & 32) != 0) {
            }
            str4 = str3;
            modifier2 = companion2;
            str5 = "trash";
            composerImpl.endDefaults();
            Theme theme2 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            Object rememberUpdatedState2 = AnchoredGroupPath.rememberUpdatedState(onDelete, composerImpl);
            composerImpl.startReplaceGroup(1381586711);
            rememberedValue = composerImpl.rememberedValue();
            obj = Composer$Companion.Empty;
            Object obj22 = rememberedValue;
            if (rememberedValue == obj) {
            }
            Object obj32 = (long[]) obj22;
            composerImpl.end(false);
            composerImpl.startReplaceGroup(1381590512);
            changedInstance = composerImpl.changedInstance(obj32) | composerImpl.changed(rememberUpdatedState2);
            rememberedValue2 = composerImpl.rememberedValue();
            if (!changedInstance) {
            }
            rememberedValue2 = new QueueModel$$ExternalSyntheticLambda2(obj32, 8, rememberUpdatedState2);
            composerImpl.updateRememberedValue(rememberedValue2);
            Object obj42 = (Function1) rememberedValue2;
            composerImpl.end(false);
            float f2 = SwipeToDismissBoxKt.DismissVelocityThreshold;
            Object obj52 = SwipeToDismissBoxValue.Settled;
            composerImpl.startReplaceGroup(-1853326336);
            ProvidableCompositionLocal providableCompositionLocal2 = CompositionLocalsKt.LocalDensity;
            Density density2 = (Density) composerImpl.consume(providableCompositionLocal2);
            changed = composerImpl.changed(density2);
            rememberedValue3 = composerImpl.rememberedValue();
            if (changed) {
            }
            z3 = z2;
            rememberedValue3 = new SheetState$anchoredDraggableState$1(density2, 1);
            composerImpl.updateRememberedValue(rememberedValue3);
            Object obj62 = (Function1) rememberedValue3;
            composerImpl.end(false);
            Object obj72 = (Density) composerImpl.consume(providableCompositionLocal2);
            Object[] objArr2 = new Object[0];
            SheetState$Companion$Saver$1 sheetState$Companion$Saver$12 = SheetState$Companion$Saver$1.INSTANCE$11;
            Modifier modifier42 = modifier2;
            int i92 = i5;
            AppBarKt$settleAppBar$2 appBarKt$settleAppBar$22 = new AppBarKt$settleAppBar$2(obj72, obj42, obj62, 15);
            LoaderManagerImpl loaderManagerImpl3 = SaverKt.AutoSaver;
            LoaderManagerImpl loaderManagerImpl22 = new LoaderManagerImpl(sheetState$Companion$Saver$12, 6, appBarKt$settleAppBar$22);
            changed2 = composerImpl.changed(obj52) | composerImpl.changed(obj72) | composerImpl.changed(obj42) | composerImpl.changed(obj62);
            rememberedValue4 = composerImpl.rememberedValue();
            if (!changed2) {
            }
            rememberedValue4 = new AndroidDialog_androidKt$Dialog$2$1(obj52, obj72, obj42, obj62, 5);
            composerImpl.updateRememberedValue(rememberedValue4);
            SwipeToDismissBoxKt.SwipeToDismissBox((SwipeToDismissBoxState) MathHelpersKt.rememberSaveable(objArr2, loaderManagerImpl22, (Function0) rememberedValue4, composerImpl, 0, 4), ThreadMap_jvmKt.rememberComposableLambda(1070878325, new ControlsKt$SwipeToDeleteRow$1(theme2, str4, str5), composerImpl), modifier42, false, z3, false, ThreadMap_jvmKt.rememberComposableLambda(-1952141936, new ControlsKt$SwipeToDeleteRow$2(j2, composableLambdaImpl), composerImpl), composerImpl, ((i92 << 3) & 896) | 1575984 | (57344 & (i92 << 6)));
            j3 = j2;
            str6 = str5;
            str7 = str4;
            modifier3 = modifier42;
            z4 = z3;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        z2 = z;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        str3 = str;
        i5 = i7 | 24576;
        if ((196608 & i) == 0) {
        }
        if ((1572864 & i) == 0) {
        }
        if ((599187 & i5) == 599186) {
        }
        composerImpl.startDefaults();
        if ((i & 1) != 0) {
        }
        Modifier.Companion companion22 = Modifier.Companion.$$INSTANCE;
        if (i8 != 0) {
        }
        if (i4 != 0) {
        }
        if ((i2 & 32) != 0) {
        }
        str4 = str3;
        modifier2 = companion22;
        str5 = "trash";
        composerImpl.endDefaults();
        Theme theme22 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
        Object rememberUpdatedState22 = AnchoredGroupPath.rememberUpdatedState(onDelete, composerImpl);
        composerImpl.startReplaceGroup(1381586711);
        rememberedValue = composerImpl.rememberedValue();
        obj = Composer$Companion.Empty;
        Object obj222 = rememberedValue;
        if (rememberedValue == obj) {
        }
        Object obj322 = (long[]) obj222;
        composerImpl.end(false);
        composerImpl.startReplaceGroup(1381590512);
        changedInstance = composerImpl.changedInstance(obj322) | composerImpl.changed(rememberUpdatedState22);
        rememberedValue2 = composerImpl.rememberedValue();
        if (!changedInstance) {
        }
        rememberedValue2 = new QueueModel$$ExternalSyntheticLambda2(obj322, 8, rememberUpdatedState22);
        composerImpl.updateRememberedValue(rememberedValue2);
        Object obj422 = (Function1) rememberedValue2;
        composerImpl.end(false);
        float f22 = SwipeToDismissBoxKt.DismissVelocityThreshold;
        Object obj522 = SwipeToDismissBoxValue.Settled;
        composerImpl.startReplaceGroup(-1853326336);
        ProvidableCompositionLocal providableCompositionLocal22 = CompositionLocalsKt.LocalDensity;
        Density density22 = (Density) composerImpl.consume(providableCompositionLocal22);
        changed = composerImpl.changed(density22);
        rememberedValue3 = composerImpl.rememberedValue();
        if (changed) {
        }
        z3 = z2;
        rememberedValue3 = new SheetState$anchoredDraggableState$1(density22, 1);
        composerImpl.updateRememberedValue(rememberedValue3);
        Object obj622 = (Function1) rememberedValue3;
        composerImpl.end(false);
        Object obj722 = (Density) composerImpl.consume(providableCompositionLocal22);
        Object[] objArr22 = new Object[0];
        SheetState$Companion$Saver$1 sheetState$Companion$Saver$122 = SheetState$Companion$Saver$1.INSTANCE$11;
        Modifier modifier422 = modifier2;
        int i922 = i5;
        AppBarKt$settleAppBar$2 appBarKt$settleAppBar$222 = new AppBarKt$settleAppBar$2(obj722, obj422, obj622, 15);
        LoaderManagerImpl loaderManagerImpl32 = SaverKt.AutoSaver;
        LoaderManagerImpl loaderManagerImpl222 = new LoaderManagerImpl(sheetState$Companion$Saver$122, 6, appBarKt$settleAppBar$222);
        changed2 = composerImpl.changed(obj522) | composerImpl.changed(obj722) | composerImpl.changed(obj422) | composerImpl.changed(obj622);
        rememberedValue4 = composerImpl.rememberedValue();
        if (!changed2) {
        }
        rememberedValue4 = new AndroidDialog_androidKt$Dialog$2$1(obj522, obj722, obj422, obj622, 5);
        composerImpl.updateRememberedValue(rememberedValue4);
        SwipeToDismissBoxKt.SwipeToDismissBox((SwipeToDismissBoxState) MathHelpersKt.rememberSaveable(objArr22, loaderManagerImpl222, (Function0) rememberedValue4, composerImpl, 0, 4), ThreadMap_jvmKt.rememberComposableLambda(1070878325, new ControlsKt$SwipeToDeleteRow$1(theme22, str4, str5), composerImpl), modifier422, false, z3, false, ThreadMap_jvmKt.rememberComposableLambda(-1952141936, new ControlsKt$SwipeToDeleteRow$2(j2, composableLambdaImpl), composerImpl), composerImpl, ((i922 << 3) & 896) | 1575984 | (57344 & (i922 << 6)));
        j3 = j2;
        str6 = str5;
        str7 = str4;
        modifier3 = modifier422;
        z4 = z3;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ThemedButton(final String str, final Function0 onClick, Modifier modifier, String str2, ThemedButtonStyle themedButtonStyle, boolean z, boolean z2, boolean z3, ComposerImpl composerImpl, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        String str3;
        int i5;
        ThemedButtonStyle themedButtonStyle2;
        int i6;
        boolean z4;
        int i7;
        String str4;
        ThemedButtonStyle themedButtonStyle3;
        ThemedButtonStyle themedButtonStyle4;
        int ordinal;
        long j;
        int i8;
        long j2;
        ThemedButtonStyle themedButtonStyle5;
        boolean z5;
        long Color;
        final String str5;
        final boolean z6;
        final Modifier modifier3;
        final boolean z7;
        final boolean z8;
        final ThemedButtonStyle themedButtonStyle6;
        long Color2;
        RecomposeScopeImpl endRestartGroup;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        composerImpl.startRestartGroup(-1502601467);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changedInstance(onClick) ? 32 : 16;
        }
        int i9 = i2 & 4;
        if (i9 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= composerImpl.changed(modifier2) ? 256 : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                str3 = str2;
                i3 |= composerImpl.changed(str3) ? 2048 : 1024;
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    themedButtonStyle2 = themedButtonStyle;
                    i3 |= composerImpl.changed(themedButtonStyle2) ? 16384 : 8192;
                    int i10 = 196608 | i3;
                    i6 = i2 & 64;
                    if (i6 == 0) {
                        i10 = 1769472 | i3;
                    } else if ((1572864 & i) == 0) {
                        z4 = z2;
                        i10 |= composerImpl.changed(z4) ? 1048576 : 524288;
                        i7 = 12582912 | i10;
                        if ((4793491 & i7) == 4793490 || !composerImpl.getSkipping()) {
                            Modifier modifier4 = i9 != 0 ? Modifier.Companion.$$INSTANCE : modifier2;
                            str4 = i4 != 0 ? null : str3;
                            themedButtonStyle3 = ThemedButtonStyle.filled;
                            themedButtonStyle4 = i5 != 0 ? themedButtonStyle3 : themedButtonStyle2;
                            boolean z9 = i6 != 0 ? true : z4;
                            long j3 = ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).accent;
                            ordinal = themedButtonStyle4.ordinal();
                            if (ordinal == 0) {
                                j = j3;
                            } else if (ordinal == 1) {
                                j = ColorKt.Color(Color.m319getRedimpl(j3), Color.m318getGreenimpl(j3), Color.m316getBlueimpl(j3), 0.16f, Color.m317getColorSpaceimpl(j3));
                            } else {
                                if (ordinal != 2) {
                                    throw new HttpException();
                                }
                                j = Color.Transparent;
                            }
                            if (themedButtonStyle4 == themedButtonStyle3) {
                                j3 = Contexts.m665getContentOnTop8_81llA(j3);
                            }
                            long j4 = j3;
                            float f = z9 ? 1.0f : 0.4f;
                            Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(ImageKt.m38clickableXHw0xAI$default(ImageKt.m34backgroundbw27NRU(ClipKt.clip(modifier4, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(10)), Scale$$ExternalSyntheticOutline0.m(f, j, j), ColorKt.RectangleShape), z9, null, new Role(0), onClick, 2), themedButtonStyle4 == ThemedButtonStyle.plain ? 8 : 18, 11);
                            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Center, Alignment.Companion.CenterVertically, composerImpl, 54);
                            i8 = composerImpl.compoundKeyHash;
                            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m91paddingVpY3zN4);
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
                            if (!composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i8))) {
                                Scale$$ExternalSyntheticOutline0.m(i8, composerImpl, i8, composeUiNode$Companion$SetModifier$1);
                            }
                            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
                            composerImpl.startReplaceGroup(-1155367711);
                            if (str4 != null) {
                                Color2 = ColorKt.Color(Color.m319getRedimpl(j4), Color.m318getGreenimpl(j4), Color.m316getBlueimpl(j4), f, Color.m317getColorSpaceimpl(j4));
                                z5 = false;
                                j2 = j4;
                                themedButtonStyle5 = themedButtonStyle4;
                                Dimension.m657SFIcon_UE9MAk(str4, null, 18, Color2, null, composerImpl, ((i7 >> 9) & 14) | 384, 18);
                                OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(7));
                            } else {
                                j2 = j4;
                                themedButtonStyle5 = themedButtonStyle4;
                                z5 = false;
                            }
                            composerImpl.end(z5);
                            TextStyle system = ImageLoaders.system(14, FontWeight.SemiBold, z5, composerImpl, 4);
                            Color = ColorKt.Color(Color.m319getRedimpl(r6), Color.m318getGreenimpl(r6), Color.m316getBlueimpl(r6), f, Color.m317getColorSpaceimpl(j2));
                            TextKt.m227Text4IGK_g(str, null, Color, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, system, composerImpl, i7 & 14, 3120, 55290);
                            composerImpl.end(true);
                            str5 = str4;
                            z6 = z9;
                            modifier3 = modifier4;
                            z7 = z5;
                            z8 = z7;
                            themedButtonStyle6 = themedButtonStyle5;
                        } else {
                            composerImpl.skipToGroupEnd();
                            z6 = z4;
                            modifier3 = modifier2;
                            str5 = str3;
                            themedButtonStyle6 = themedButtonStyle2;
                            z7 = z;
                            z8 = z3;
                        }
                        endRestartGroup = composerImpl.endRestartGroup();
                        if (endRestartGroup != null) {
                            endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.common.ControlsKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                                    String str6 = str;
                                    boolean z10 = z8;
                                    DurationKt.ThemedButton(str6, onClick, modifier3, str5, themedButtonStyle6, z7, z6, z10, (ComposerImpl) obj, updateChangedFlags, i2);
                                    return Unit.INSTANCE;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    z4 = z2;
                    i7 = 12582912 | i10;
                    if ((4793491 & i7) == 4793490) {
                    }
                    if (i9 != 0) {
                    }
                    if (i4 != 0) {
                    }
                    themedButtonStyle3 = ThemedButtonStyle.filled;
                    if (i5 != 0) {
                    }
                    if (i6 != 0) {
                    }
                    long j32 = ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).accent;
                    ordinal = themedButtonStyle4.ordinal();
                    if (ordinal == 0) {
                    }
                    if (themedButtonStyle4 == themedButtonStyle3) {
                    }
                    long j42 = j32;
                    float f2 = z9 ? 1.0f : 0.4f;
                    Modifier m91paddingVpY3zN42 = OffsetKt.m91paddingVpY3zN4(ImageKt.m38clickableXHw0xAI$default(ImageKt.m34backgroundbw27NRU(ClipKt.clip(modifier4, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(10)), Scale$$ExternalSyntheticOutline0.m(f2, j, j), ColorKt.RectangleShape), z9, null, new Role(0), onClick, 2), themedButtonStyle4 == ThemedButtonStyle.plain ? 8 : 18, 11);
                    RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.Center, Alignment.Companion.CenterVertically, composerImpl, 54);
                    i8 = composerImpl.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
                    Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, m91paddingVpY3zN42);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (!composerImpl.inserting) {
                    }
                    Scale$$ExternalSyntheticOutline0.m(i8, composerImpl, i8, composeUiNode$Companion$SetModifier$12);
                    AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, ComposeUiNode.Companion.SetModifier);
                    composerImpl.startReplaceGroup(-1155367711);
                    if (str4 != null) {
                    }
                    composerImpl.end(z5);
                    TextStyle system2 = ImageLoaders.system(14, FontWeight.SemiBold, z5, composerImpl, 4);
                    Color = ColorKt.Color(Color.m319getRedimpl(r6), Color.m318getGreenimpl(r6), Color.m316getBlueimpl(r6), f2, Color.m317getColorSpaceimpl(j2));
                    TextKt.m227Text4IGK_g(str, null, Color, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, system2, composerImpl, i7 & 14, 3120, 55290);
                    composerImpl.end(true);
                    str5 = str4;
                    z6 = z9;
                    modifier3 = modifier4;
                    z7 = z5;
                    z8 = z7;
                    themedButtonStyle6 = themedButtonStyle5;
                    endRestartGroup = composerImpl.endRestartGroup();
                    if (endRestartGroup != null) {
                    }
                }
                themedButtonStyle2 = themedButtonStyle;
                int i102 = 196608 | i3;
                i6 = i2 & 64;
                if (i6 == 0) {
                }
                z4 = z2;
                i7 = 12582912 | i102;
                if ((4793491 & i7) == 4793490) {
                }
                if (i9 != 0) {
                }
                if (i4 != 0) {
                }
                themedButtonStyle3 = ThemedButtonStyle.filled;
                if (i5 != 0) {
                }
                if (i6 != 0) {
                }
                long j322 = ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).accent;
                ordinal = themedButtonStyle4.ordinal();
                if (ordinal == 0) {
                }
                if (themedButtonStyle4 == themedButtonStyle3) {
                }
                long j422 = j322;
                float f22 = z9 ? 1.0f : 0.4f;
                Modifier m91paddingVpY3zN422 = OffsetKt.m91paddingVpY3zN4(ImageKt.m38clickableXHw0xAI$default(ImageKt.m34backgroundbw27NRU(ClipKt.clip(modifier4, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(10)), Scale$$ExternalSyntheticOutline0.m(f22, j, j), ColorKt.RectangleShape), z9, null, new Role(0), onClick, 2), themedButtonStyle4 == ThemedButtonStyle.plain ? 8 : 18, 11);
                RowMeasurePolicy rowMeasurePolicy22 = RowKt.rowMeasurePolicy(Arrangement.Center, Alignment.Companion.CenterVertically, composerImpl, 54);
                i8 = composerImpl.compoundKeyHash;
                PersistentCompositionLocalMap currentCompositionLocalScope22 = composerImpl.currentCompositionLocalScope();
                Modifier materializeModifier22 = Actual_jvmKt.materializeModifier(composerImpl, m91paddingVpY3zN422);
                ComposeUiNode.Companion.getClass();
                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$122 = ComposeUiNode.Companion.Constructor;
                composerImpl.startReusableNode();
                if (composerImpl.inserting) {
                }
                AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy22, ComposeUiNode.Companion.SetMeasurePolicy);
                AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope22, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$122 = ComposeUiNode.Companion.SetCompositeKeyHash;
                if (!composerImpl.inserting) {
                }
                Scale$$ExternalSyntheticOutline0.m(i8, composerImpl, i8, composeUiNode$Companion$SetModifier$122);
                AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier22, ComposeUiNode.Companion.SetModifier);
                composerImpl.startReplaceGroup(-1155367711);
                if (str4 != null) {
                }
                composerImpl.end(z5);
                TextStyle system22 = ImageLoaders.system(14, FontWeight.SemiBold, z5, composerImpl, 4);
                Color = ColorKt.Color(Color.m319getRedimpl(r6), Color.m318getGreenimpl(r6), Color.m316getBlueimpl(r6), f22, Color.m317getColorSpaceimpl(j2));
                TextKt.m227Text4IGK_g(str, null, Color, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, system22, composerImpl, i7 & 14, 3120, 55290);
                composerImpl.end(true);
                str5 = str4;
                z6 = z9;
                modifier3 = modifier4;
                z7 = z5;
                z8 = z7;
                themedButtonStyle6 = themedButtonStyle5;
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            str3 = str2;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            themedButtonStyle2 = themedButtonStyle;
            int i1022 = 196608 | i3;
            i6 = i2 & 64;
            if (i6 == 0) {
            }
            z4 = z2;
            i7 = 12582912 | i1022;
            if ((4793491 & i7) == 4793490) {
            }
            if (i9 != 0) {
            }
            if (i4 != 0) {
            }
            themedButtonStyle3 = ThemedButtonStyle.filled;
            if (i5 != 0) {
            }
            if (i6 != 0) {
            }
            long j3222 = ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).accent;
            ordinal = themedButtonStyle4.ordinal();
            if (ordinal == 0) {
            }
            if (themedButtonStyle4 == themedButtonStyle3) {
            }
            long j4222 = j3222;
            float f222 = z9 ? 1.0f : 0.4f;
            Modifier m91paddingVpY3zN4222 = OffsetKt.m91paddingVpY3zN4(ImageKt.m38clickableXHw0xAI$default(ImageKt.m34backgroundbw27NRU(ClipKt.clip(modifier4, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(10)), Scale$$ExternalSyntheticOutline0.m(f222, j, j), ColorKt.RectangleShape), z9, null, new Role(0), onClick, 2), themedButtonStyle4 == ThemedButtonStyle.plain ? 8 : 18, 11);
            RowMeasurePolicy rowMeasurePolicy222 = RowKt.rowMeasurePolicy(Arrangement.Center, Alignment.Companion.CenterVertically, composerImpl, 54);
            i8 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope222 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier222 = Actual_jvmKt.materializeModifier(composerImpl, m91paddingVpY3zN4222);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1222 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
            }
            AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy222, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope222, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1222 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (!composerImpl.inserting) {
            }
            Scale$$ExternalSyntheticOutline0.m(i8, composerImpl, i8, composeUiNode$Companion$SetModifier$1222);
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier222, ComposeUiNode.Companion.SetModifier);
            composerImpl.startReplaceGroup(-1155367711);
            if (str4 != null) {
            }
            composerImpl.end(z5);
            TextStyle system222 = ImageLoaders.system(14, FontWeight.SemiBold, z5, composerImpl, 4);
            Color = ColorKt.Color(Color.m319getRedimpl(r6), Color.m318getGreenimpl(r6), Color.m316getBlueimpl(r6), f222, Color.m317getColorSpaceimpl(j2));
            TextKt.m227Text4IGK_g(str, null, Color, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, system222, composerImpl, i7 & 14, 3120, 55290);
            composerImpl.end(true);
            str5 = str4;
            z6 = z9;
            modifier3 = modifier4;
            z7 = z5;
            z8 = z7;
            themedButtonStyle6 = themedButtonStyle5;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        str3 = str2;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        themedButtonStyle2 = themedButtonStyle;
        int i10222 = 196608 | i3;
        i6 = i2 & 64;
        if (i6 == 0) {
        }
        z4 = z2;
        i7 = 12582912 | i10222;
        if ((4793491 & i7) == 4793490) {
        }
        if (i9 != 0) {
        }
        if (i4 != 0) {
        }
        themedButtonStyle3 = ThemedButtonStyle.filled;
        if (i5 != 0) {
        }
        if (i6 != 0) {
        }
        long j32222 = ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).accent;
        ordinal = themedButtonStyle4.ordinal();
        if (ordinal == 0) {
        }
        if (themedButtonStyle4 == themedButtonStyle3) {
        }
        long j42222 = j32222;
        float f2222 = z9 ? 1.0f : 0.4f;
        Modifier m91paddingVpY3zN42222 = OffsetKt.m91paddingVpY3zN4(ImageKt.m38clickableXHw0xAI$default(ImageKt.m34backgroundbw27NRU(ClipKt.clip(modifier4, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(10)), Scale$$ExternalSyntheticOutline0.m(f2222, j, j), ColorKt.RectangleShape), z9, null, new Role(0), onClick, 2), themedButtonStyle4 == ThemedButtonStyle.plain ? 8 : 18, 11);
        RowMeasurePolicy rowMeasurePolicy2222 = RowKt.rowMeasurePolicy(Arrangement.Center, Alignment.Companion.CenterVertically, composerImpl, 54);
        i8 = composerImpl.compoundKeyHash;
        PersistentCompositionLocalMap currentCompositionLocalScope2222 = composerImpl.currentCompositionLocalScope();
        Modifier materializeModifier2222 = Actual_jvmKt.materializeModifier(composerImpl, m91paddingVpY3zN42222);
        ComposeUiNode.Companion.getClass();
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12222 = ComposeUiNode.Companion.Constructor;
        composerImpl.startReusableNode();
        if (composerImpl.inserting) {
        }
        AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy2222, ComposeUiNode.Companion.SetMeasurePolicy);
        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2222, ComposeUiNode.Companion.SetResolvedCompositionLocals);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12222 = ComposeUiNode.Companion.SetCompositeKeyHash;
        if (!composerImpl.inserting) {
        }
        Scale$$ExternalSyntheticOutline0.m(i8, composerImpl, i8, composeUiNode$Companion$SetModifier$12222);
        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2222, ComposeUiNode.Companion.SetModifier);
        composerImpl.startReplaceGroup(-1155367711);
        if (str4 != null) {
        }
        composerImpl.end(z5);
        TextStyle system2222 = ImageLoaders.system(14, FontWeight.SemiBold, z5, composerImpl, 4);
        Color = ColorKt.Color(Color.m319getRedimpl(r6), Color.m318getGreenimpl(r6), Color.m316getBlueimpl(r6), f2222, Color.m317getColorSpaceimpl(j2));
        TextKt.m227Text4IGK_g(str, null, Color, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, system2222, composerImpl, i7 & 14, 3120, 55290);
        composerImpl.end(true);
        str5 = str4;
        z6 = z9;
        modifier3 = modifier4;
        z7 = z5;
        z8 = z7;
        themedButtonStyle6 = themedButtonStyle5;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* renamed from: ThemedDivider-rAjV9yQ, reason: not valid java name */
    public static final void m732ThemedDividerrAjV9yQ(final Modifier modifier, final float f, ComposerImpl composerImpl, final int i, final int i2) {
        int i3;
        composerImpl.startRestartGroup(-1760755202);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerImpl.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerImpl.changed(f) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.Companion.$$INSTANCE;
            }
            if (i5 != 0) {
                f = 0;
            }
            BoxKt.Box(ImageKt.m34backgroundbw27NRU(SizeKt.m97height3ABfNKs(OffsetKt.m94paddingqDBjuR0$default(modifier.then(SizeKt.FillWholeMaxWidth), f, 0.0f, 0.0f, 0.0f, 14), (float) 0.5d), ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).separator, ColorKt.RectangleShape), composerImpl, 0);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.common.ControlsKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    float f2 = f;
                    int i6 = i2;
                    DurationKt.m732ThemedDividerrAjV9yQ(Modifier.this, f2, (ComposerImpl) obj, updateChangedFlags, i6);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* renamed from: ThemedProgressBar-EfRbmQ0, reason: not valid java name */
    public static final void m733ThemedProgressBarEfRbmQ0(final double d, Modifier modifier, float f, long j, ComposerImpl composerImpl, final int i) {
        int i2;
        Modifier modifier2;
        float f2;
        int i3;
        long j2;
        long Color;
        long j3;
        Modifier modifier3;
        Modifier modifier4;
        Modifier modifier5;
        composerImpl.startRestartGroup(457596829);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(d) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i4 = i2 | 432;
        if ((i & 3072) == 0) {
            i4 = i2 | 1456;
        }
        if ((i4 & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            modifier5 = modifier;
            f2 = f;
            j3 = j;
        } else {
            composerImpl.startDefaults();
            if ((i & 1) == 0 || composerImpl.getDefaultsInvalid()) {
                modifier2 = Modifier.Companion.$$INSTANCE;
                f2 = 4;
                i3 = i4 & (-7169);
                j2 = ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).accent;
            } else {
                composerImpl.skipToGroupEnd();
                f2 = f;
                j2 = j;
                i3 = i4 & (-7169);
                modifier2 = modifier;
            }
            composerImpl.endDefaults();
            Color = ColorKt.Color(Color.m319getRedimpl(r8), Color.m318getGreenimpl(r8), Color.m316getBlueimpl(r8), 0.2f, Color.m317getColorSpaceimpl(((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).textSecondary));
            Modifier m97height3ABfNKs = SizeKt.m97height3ABfNKs(modifier2.then(SizeKt.FillWholeMaxWidth), f2);
            composerImpl.startReplaceGroup(-1908154930);
            boolean changed = composerImpl.changed(Color) | ((i3 & 14) == 4) | composerImpl.changed(j2);
            Object rememberedValue = composerImpl.rememberedValue();
            if (changed || rememberedValue == Composer$Companion.Empty) {
                j3 = j2;
                modifier3 = modifier2;
                modifier4 = m97height3ABfNKs;
                rememberedValue = new ControlsKt$$ExternalSyntheticLambda2(d, Color, j2, 0);
                composerImpl.updateRememberedValue(rememberedValue);
            } else {
                modifier3 = modifier2;
                j3 = j2;
                modifier4 = m97height3ABfNKs;
            }
            composerImpl.end(false);
            ImageKt.Canvas(modifier4, (Function1) rememberedValue, composerImpl, 0);
            modifier5 = modifier3;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            final Modifier modifier6 = modifier5;
            final float f3 = f2;
            final long j4 = j3;
            endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.common.ControlsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    float f4 = f3;
                    long j5 = j4;
                    DurationKt.m733ThemedProgressBarEfRbmQ0(d, modifier6, f4, j5, (ComposerImpl) obj, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void ThemedSearchField(String query, Function1 onQueryChange, Modifier modifier, String str, boolean z, Function0 function0, ComposerImpl composerImpl, int i) {
        int i2;
        ComposerImpl composerImpl2;
        boolean z2;
        boolean z3;
        boolean z4;
        Function0 function02;
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(onQueryChange, "onQueryChange");
        composerImpl.startRestartGroup(141974388);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(query) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(onQueryChange) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changed(str) ? 2048 : 1024;
        }
        int i3 = i2 | 221184;
        if ((74899 & i3) == 74898 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            z4 = z;
            function02 = function0;
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            composerImpl.startReplaceGroup(2088150803);
            Object rememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
            if (rememberedValue == neverEqualPolicy) {
                rememberedValue = new FocusRequester();
                composerImpl.updateRememberedValue(rememberedValue);
            }
            FocusRequester focusRequester = (FocusRequester) rememberedValue;
            composerImpl.end(false);
            composerImpl.startReplaceGroup(2088151954);
            composerImpl.end(false);
            Modifier m94paddingqDBjuR0$default = OffsetKt.m94paddingqDBjuR0$default(ImageKt.m34backgroundbw27NRU(ClipKt.clip(SizeKt.m97height3ABfNKs(modifier.then(SizeKt.FillWholeMaxWidth), 40), RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(11)), theme.surfaceElevated, ColorKt.RectangleShape), 10, 0.0f, 4, 0.0f, 10);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
            int i4 = composerImpl.compoundKeyHash;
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
            AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$12);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i4))) {
                Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$13);
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetModifier;
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, composeUiNode$Companion$SetModifier$14);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            Dimension.m657SFIcon_UE9MAk("magnifyingglass", null, 20, theme.textSecondary, null, composerImpl, 390, 18);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            float f = 6;
            OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(f));
            Modifier weight = rowScopeInstance.weight(companion, 1.0f, true);
            int i5 = i3 & 112;
            m736ThemedTextFieldO6l1KIo(query, onQueryChange, weight, str, false, 0, 0, false, 0, null, 0, 0, false, 3, null, focusRequester, composerImpl, i3 & 7294, ((i3 >> 3) & 57344) | 200112, 2032);
            if (query.length() > 0) {
                composerImpl2 = composerImpl;
                composerImpl2.startReplaceGroup(-1720462627);
                Modifier clip = ClipKt.clip(SizeKt.m103size3ABfNKs(companion, 36), RoundedCornerShapeKt.CircleShape);
                z3 = false;
                Role role = new Role(0);
                composerImpl2.startReplaceGroup(-609684630);
                boolean z5 = i5 == 32;
                Object rememberedValue2 = composerImpl.rememberedValue();
                if (z5 || rememberedValue2 == neverEqualPolicy) {
                    rememberedValue2 = new ControlsKt$$ExternalSyntheticLambda7(0, onQueryChange);
                    composerImpl2.updateRememberedValue(rememberedValue2);
                }
                composerImpl2.end(false);
                Modifier m38clickableXHw0xAI$default = ImageKt.m38clickableXHw0xAI$default(clip, false, null, role, (Function0) rememberedValue2, 3);
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                int i6 = composerImpl2.compoundKeyHash;
                PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
                Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl2, m38clickableXHw0xAI$default);
                composerImpl.startReusableNode();
                if (composerImpl2.inserting) {
                    composerImpl2.createNode(layoutNode$Companion$Constructor$1);
                } else {
                    composerImpl.useNode();
                }
                AnchoredGroupPath.m237setimpl(composerImpl2, maybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$12);
                if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i6))) {
                    Scale$$ExternalSyntheticOutline0.m(i6, composerImpl2, i6, composeUiNode$Companion$SetModifier$13);
                }
                AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier2, composeUiNode$Companion$SetModifier$14);
                Dimension.m657SFIcon_UE9MAk("xmark.circle.fill", null, 18, theme.textSecondary, "Clear", composerImpl, 24966, 2);
                z2 = true;
                composerImpl2.end(true);
                composerImpl2.end(false);
            } else {
                composerImpl2 = composerImpl;
                z2 = true;
                z3 = false;
                composerImpl2.startReplaceGroup(-1720132167);
                OffsetKt.Spacer(composerImpl2, SizeKt.m107width3ABfNKs(f));
                composerImpl2.end(false);
            }
            composerImpl2.end(z2);
            z4 = z3;
            function02 = null;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new ControlsKt$$ExternalSyntheticLambda8(query, onQueryChange, modifier, str, z4, function02, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x025b  */
    /* renamed from: ThemedSlider-3csKH6Y, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m734ThemedSlider3csKH6Y(final double d, final Function1 onValueChange, final ClosedDoubleRange closedDoubleRange, Modifier modifier, double d2, boolean z, long j, Function1 function1, ComposerImpl composerImpl, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        final double d3;
        int i5;
        final boolean z2;
        int i6;
        Function1 function12;
        Modifier modifier3;
        long j2;
        int i7;
        double d4;
        boolean z3;
        Function1 function13;
        Modifier modifier4;
        long j3;
        final double doubleValue;
        double doubleValue2;
        Object rememberedValue;
        NeverEqualPolicy neverEqualPolicy;
        float f;
        MutableState mutableState;
        long j4;
        long Color;
        long j5;
        long Color2;
        long m323compositeOverOWjLjI;
        long Color3;
        Modifier modifier5;
        long Color4;
        long j6;
        long j7;
        SliderColors sliderColors;
        int i8;
        boolean changed;
        Object rememberedValue2;
        float f2;
        final double d5;
        Modifier modifier6;
        final MutableState mutableState2;
        double d6;
        long j8;
        SliderColors sliderColors2;
        int i9;
        boolean z4;
        Object rememberedValue3;
        final Modifier modifier7;
        final Function1 function14;
        final long j9;
        RecomposeScopeImpl endRestartGroup;
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        composerImpl.startRestartGroup(-1958599394);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(d) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changedInstance(onValueChange) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerImpl.changed(closedDoubleRange) ? 256 : 128;
        }
        int i10 = i2 & 8;
        if (i10 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            modifier2 = modifier;
            i3 |= composerImpl.changed(modifier2) ? 2048 : 1024;
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
                d3 = d2;
            } else {
                d3 = d2;
                if ((i & 24576) == 0) {
                    i3 |= composerImpl.changed(d3) ? 16384 : 8192;
                }
            }
            i5 = i2 & 32;
            if (i5 == 0) {
                i3 |= 196608;
                z2 = z;
            } else {
                z2 = z;
                if ((i & 196608) == 0) {
                    i3 |= composerImpl.changed(z2) ? 131072 : 65536;
                }
            }
            if ((i & 1572864) == 0) {
                i3 |= ((i2 & 64) == 0 && composerImpl.changed(j)) ? 1048576 : 524288;
            }
            i6 = 128 & i2;
            if (i6 == 0) {
                i3 |= 12582912;
                function12 = function1;
            } else {
                function12 = function1;
                if ((i & 12582912) == 0) {
                    i3 |= composerImpl.changedInstance(function12) ? 8388608 : 4194304;
                }
            }
            if ((i3 & 4793491) == 4793490 || !composerImpl.getSkipping()) {
                composerImpl.startDefaults();
                if ((i & 1) != 0 || composerImpl.getDefaultsInvalid()) {
                    if (i10 != 0) {
                        modifier2 = Modifier.Companion.$$INSTANCE;
                    }
                    double d7 = i4 == 0 ? 0.0d : d3;
                    if (i5 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 64) == 0) {
                        modifier3 = modifier2;
                        j2 = ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).accent;
                        i3 &= -3670017;
                    } else {
                        modifier3 = modifier2;
                        j2 = j;
                    }
                    if (i6 == 0) {
                        modifier4 = modifier3;
                        function13 = null;
                        i7 = i3;
                        d4 = d7;
                        z3 = z2;
                    } else {
                        i7 = i3;
                        d4 = d7;
                        z3 = z2;
                        function13 = function12;
                        modifier4 = modifier3;
                    }
                    j3 = j2;
                } else {
                    composerImpl.skipToGroupEnd();
                    if ((i2 & 64) != 0) {
                        i3 &= -3670017;
                    }
                    i7 = i3;
                    d4 = d3;
                    z3 = z2;
                    function13 = function12;
                    j3 = j;
                    modifier4 = modifier2;
                }
                composerImpl.endDefaults();
                Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                doubleValue = Double.valueOf(closedDoubleRange._start).doubleValue();
                double d8 = closedDoubleRange._endInclusive;
                doubleValue2 = Double.valueOf(d8).doubleValue() <= doubleValue ? Double.valueOf(d8).doubleValue() : 1.0E-6d + doubleValue;
                float coerceIn = (float) Collections.coerceIn((!Double.isInfinite(d) || Double.isNaN(d)) ? doubleValue : d, doubleValue, doubleValue2);
                composerImpl.startReplaceGroup(642752703);
                rememberedValue = composerImpl.rememberedValue();
                neverEqualPolicy = Composer$Companion.Empty;
                if (rememberedValue != neverEqualPolicy) {
                    f = coerceIn;
                    rememberedValue = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, NeverEqualPolicy.INSTANCE$3);
                    composerImpl.updateRememberedValue(rememberedValue);
                } else {
                    f = coerceIn;
                }
                mutableState = (MutableState) rememberedValue;
                composerImpl.end(false);
                SliderDefaults sliderDefaults = SliderDefaults.INSTANCE;
                j4 = Color.White;
                boolean z5 = z3;
                Color = ColorKt.Color(Color.m319getRedimpl(r13), Color.m318getGreenimpl(r13), Color.m316getBlueimpl(r13), 0.25f, Color.m317getColorSpaceimpl(theme.textSecondary));
                j5 = Color.Transparent;
                Color2 = ColorKt.Color(Color.m319getRedimpl(j4), Color.m318getGreenimpl(j4), Color.m316getBlueimpl(j4), 0.7f, Color.m317getColorSpaceimpl(j4));
                m323compositeOverOWjLjI = ColorKt.m323compositeOverOWjLjI(Color2, theme.surfaceElevated);
                Color3 = ColorKt.Color(Color.m319getRedimpl(j3), Color.m318getGreenimpl(j3), Color.m316getBlueimpl(j3), 0.35f, Color.m317getColorSpaceimpl(j3));
                final Function1 function15 = function13;
                modifier5 = modifier4;
                Color4 = ColorKt.Color(Color.m319getRedimpl(r9), Color.m318getGreenimpl(r9), Color.m316getBlueimpl(r9), 0.15f, Color.m317getColorSpaceimpl(theme.textSecondary));
                long j10 = Color.Unspecified;
                SliderColors defaultSliderColors$material3_release = SliderDefaults.getDefaultSliderColors$material3_release((ColorScheme) composerImpl.consume(ColorSchemeKt.LocalColorScheme));
                if (j4 == 16) {
                    j4 = defaultSliderColors$material3_release.thumbColor;
                }
                long j11 = j4;
                long j12 = j3 == 16 ? j3 : defaultSliderColors$material3_release.activeTrackColor;
                if (j5 == 16) {
                    j6 = j3;
                    j7 = j5;
                } else {
                    j6 = j3;
                    j7 = defaultSliderColors$material3_release.activeTickColor;
                }
                if (Color == 16) {
                    Color = defaultSliderColors$material3_release.inactiveTrackColor;
                }
                long j13 = Color;
                long j14 = j5 == 16 ? j5 : defaultSliderColors$material3_release.inactiveTickColor;
                if (m323compositeOverOWjLjI == 16) {
                    m323compositeOverOWjLjI = defaultSliderColors$material3_release.disabledThumbColor;
                }
                long j15 = m323compositeOverOWjLjI;
                if (Color3 == 16) {
                    Color3 = defaultSliderColors$material3_release.disabledActiveTrackColor;
                }
                long j16 = Color3;
                long j17 = j10 == 16 ? j10 : defaultSliderColors$material3_release.disabledActiveTickColor;
                if (Color4 == 16) {
                    Color4 = defaultSliderColors$material3_release.disabledInactiveTrackColor;
                }
                sliderColors = new SliderColors(j11, j12, j7, j13, j14, j15, j16, j17, Color4, j10 == 16 ? j10 : defaultSliderColors$material3_release.disabledInactiveTickColor);
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                i8 = composerImpl.compoundKeyHash;
                PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, modifier5);
                ComposeUiNode.Companion.getClass();
                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                composerImpl.startReusableNode();
                if (composerImpl.inserting) {
                    composerImpl.useNode();
                } else {
                    composerImpl.createNode(layoutNode$Companion$Constructor$1);
                }
                AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                if (!composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i8))) {
                    Scale$$ExternalSyntheticOutline0.m(i8, composerImpl, i8, composeUiNode$Companion$SetModifier$1);
                }
                AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
                composerImpl.startReplaceGroup(-54552939);
                int i11 = i7 & 29360128;
                changed = (i11 != 8388608) | ((i7 & 112) != 32) | composerImpl.changed(doubleValue) | composerImpl.changed(doubleValue2) | ((i7 & 57344) != 16384);
                rememberedValue2 = composerImpl.rememberedValue();
                if (!changed || rememberedValue2 == neverEqualPolicy) {
                    f2 = f;
                    d5 = doubleValue2;
                    modifier6 = modifier5;
                    mutableState2 = mutableState;
                    d6 = doubleValue;
                    j8 = j6;
                    final double d9 = d4;
                    function15 = function15;
                    sliderColors2 = sliderColors;
                    i9 = 16;
                    Function1 function16 = new Function1() { // from class: com.sonora.player.ui.common.ControlsKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            float floatValue = ((Float) obj).floatValue();
                            MutableState mutableState3 = mutableState2;
                            if (!((Boolean) mutableState3.getValue()).booleanValue()) {
                                Boolean bool = Boolean.TRUE;
                                mutableState3.setValue(bool);
                                Function1 function17 = Function1.this;
                                if (function17 != null) {
                                    function17.invoke(bool);
                                }
                            }
                            double d10 = floatValue;
                            boolean isInfinite = Double.isInfinite(d10);
                            double d11 = doubleValue;
                            if (!isInfinite && !Double.isNaN(d10)) {
                                double d12 = d5;
                                double coerceIn2 = Collections.coerceIn(d10, d11, d12);
                                double d13 = d9;
                                d11 = (d13 <= 0.0d || Double.isInfinite(d13) || Double.isNaN(d13)) ? coerceIn2 : Collections.coerceIn(MathKt.roundToLong(((MathKt.roundToLong((coerceIn2 - d11) / d13) * d13) + d11) * 1.0E9d) / 1.0E9d, d11, d12);
                            }
                            onValueChange.invoke(Double.valueOf(d11));
                            return Unit.INSTANCE;
                        }
                    };
                    composerImpl.updateRememberedValue(function16);
                    rememberedValue2 = function16;
                } else {
                    mutableState2 = mutableState;
                    d5 = doubleValue2;
                    d6 = doubleValue;
                    sliderColors2 = sliderColors;
                    modifier6 = modifier5;
                    f2 = f;
                    j8 = j6;
                    i9 = 16;
                }
                Function1 function17 = (Function1) rememberedValue2;
                composerImpl.end(false);
                FillElement fillElement = SizeKt.FillWholeMaxWidth;
                composerImpl.startReplaceGroup(-54542720);
                z4 = i11 != 8388608;
                rememberedValue3 = composerImpl.rememberedValue();
                if (!z4 || rememberedValue3 == neverEqualPolicy) {
                    rememberedValue3 = new MenusKt$$ExternalSyntheticLambda0(function15, i9, mutableState2);
                    composerImpl.updateRememberedValue(rememberedValue3);
                }
                composerImpl.end(false);
                SliderColors sliderColors3 = sliderColors2;
                z2 = z5;
                modifier7 = modifier6;
                SliderKt.Slider(f2, function17, fillElement, z2, (Function0) rememberedValue3, sliderColors3, null, 0, ThreadMap_jvmKt.rememberComposableLambda(-1845959268, new BrowseViewsKt$AlbumSheet$1(1, sliderColors3), composerImpl), ThreadMap_jvmKt.rememberComposableLambda(-1980541957, new ControlsKt$ThemedSlider$1$4(z2, sliderColors3), composerImpl), new ClosedFloatRange((float) d6, (float) d5), composerImpl, ((i7 >> 6) & 7168) | 918552960, 0);
                composerImpl.end(true);
                function14 = function15;
                d3 = d4;
                j9 = j8;
            } else {
                composerImpl.skipToGroupEnd();
                modifier7 = modifier2;
                function14 = function12;
                j9 = j;
            }
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.common.ControlsKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                        ClosedDoubleRange closedDoubleRange2 = closedDoubleRange;
                        Function1 function18 = function14;
                        int i12 = i2;
                        DurationKt.m734ThemedSlider3csKH6Y(d, onValueChange, closedDoubleRange2, modifier7, d3, z2, j9, function18, (ComposerImpl) obj, updateChangedFlags, i12);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        modifier2 = modifier;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        i5 = i2 & 32;
        if (i5 == 0) {
        }
        if ((i & 1572864) == 0) {
        }
        i6 = 128 & i2;
        if (i6 == 0) {
        }
        if ((i3 & 4793491) == 4793490) {
        }
        composerImpl.startDefaults();
        if ((i & 1) != 0) {
        }
        if (i10 != 0) {
        }
        if (i4 == 0) {
        }
        if (i5 != 0) {
        }
        if ((i2 & 64) == 0) {
        }
        if (i6 == 0) {
        }
        j3 = j2;
        composerImpl.endDefaults();
        Theme theme2 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
        doubleValue = Double.valueOf(closedDoubleRange._start).doubleValue();
        double d82 = closedDoubleRange._endInclusive;
        doubleValue2 = Double.valueOf(d82).doubleValue() <= doubleValue ? Double.valueOf(d82).doubleValue() : 1.0E-6d + doubleValue;
        float coerceIn2 = (float) Collections.coerceIn((!Double.isInfinite(d) || Double.isNaN(d)) ? doubleValue : d, doubleValue, doubleValue2);
        composerImpl.startReplaceGroup(642752703);
        rememberedValue = composerImpl.rememberedValue();
        neverEqualPolicy = Composer$Companion.Empty;
        if (rememberedValue != neverEqualPolicy) {
        }
        mutableState = (MutableState) rememberedValue;
        composerImpl.end(false);
        SliderDefaults sliderDefaults2 = SliderDefaults.INSTANCE;
        j4 = Color.White;
        boolean z52 = z3;
        Color = ColorKt.Color(Color.m319getRedimpl(r13), Color.m318getGreenimpl(r13), Color.m316getBlueimpl(r13), 0.25f, Color.m317getColorSpaceimpl(theme2.textSecondary));
        j5 = Color.Transparent;
        Color2 = ColorKt.Color(Color.m319getRedimpl(j4), Color.m318getGreenimpl(j4), Color.m316getBlueimpl(j4), 0.7f, Color.m317getColorSpaceimpl(j4));
        m323compositeOverOWjLjI = ColorKt.m323compositeOverOWjLjI(Color2, theme2.surfaceElevated);
        Color3 = ColorKt.Color(Color.m319getRedimpl(j3), Color.m318getGreenimpl(j3), Color.m316getBlueimpl(j3), 0.35f, Color.m317getColorSpaceimpl(j3));
        final Function1 function152 = function13;
        modifier5 = modifier4;
        Color4 = ColorKt.Color(Color.m319getRedimpl(r9), Color.m318getGreenimpl(r9), Color.m316getBlueimpl(r9), 0.15f, Color.m317getColorSpaceimpl(theme2.textSecondary));
        long j102 = Color.Unspecified;
        SliderColors defaultSliderColors$material3_release2 = SliderDefaults.getDefaultSliderColors$material3_release((ColorScheme) composerImpl.consume(ColorSchemeKt.LocalColorScheme));
        if (j4 == 16) {
        }
        long j112 = j4;
        if (j3 == 16) {
        }
        if (j5 == 16) {
        }
        if (Color == 16) {
        }
        long j132 = Color;
        if (j5 == 16) {
        }
        if (m323compositeOverOWjLjI == 16) {
        }
        long j152 = m323compositeOverOWjLjI;
        if (Color3 == 16) {
        }
        long j162 = Color3;
        if (j102 == 16) {
        }
        if (Color4 == 16) {
        }
        sliderColors = new SliderColors(j112, j12, j7, j132, j14, j152, j162, j17, Color4, j102 == 16 ? j102 : defaultSliderColors$material3_release2.disabledInactiveTickColor);
        MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
        i8 = composerImpl.compoundKeyHash;
        PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
        Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, modifier5);
        ComposeUiNode.Companion.getClass();
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
        composerImpl.startReusableNode();
        if (composerImpl.inserting) {
        }
        AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
        if (!composerImpl.inserting) {
        }
        Scale$$ExternalSyntheticOutline0.m(i8, composerImpl, i8, composeUiNode$Companion$SetModifier$12);
        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, ComposeUiNode.Companion.SetModifier);
        composerImpl.startReplaceGroup(-54552939);
        int i112 = i7 & 29360128;
        changed = (i112 != 8388608) | ((i7 & 112) != 32) | composerImpl.changed(doubleValue) | composerImpl.changed(doubleValue2) | ((i7 & 57344) != 16384);
        rememberedValue2 = composerImpl.rememberedValue();
        if (changed) {
        }
        f2 = f;
        d5 = doubleValue2;
        modifier6 = modifier5;
        mutableState2 = mutableState;
        d6 = doubleValue;
        j8 = j6;
        final double d92 = d4;
        function152 = function152;
        sliderColors2 = sliderColors;
        i9 = 16;
        Function1 function162 = new Function1() { // from class: com.sonora.player.ui.common.ControlsKt$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                float floatValue = ((Float) obj).floatValue();
                MutableState mutableState3 = mutableState2;
                if (!((Boolean) mutableState3.getValue()).booleanValue()) {
                    Boolean bool = Boolean.TRUE;
                    mutableState3.setValue(bool);
                    Function1 function172 = Function1.this;
                    if (function172 != null) {
                        function172.invoke(bool);
                    }
                }
                double d10 = floatValue;
                boolean isInfinite = Double.isInfinite(d10);
                double d11 = doubleValue;
                if (!isInfinite && !Double.isNaN(d10)) {
                    double d12 = d5;
                    double coerceIn22 = Collections.coerceIn(d10, d11, d12);
                    double d13 = d92;
                    d11 = (d13 <= 0.0d || Double.isInfinite(d13) || Double.isNaN(d13)) ? coerceIn22 : Collections.coerceIn(MathKt.roundToLong(((MathKt.roundToLong((coerceIn22 - d11) / d13) * d13) + d11) * 1.0E9d) / 1.0E9d, d11, d12);
                }
                onValueChange.invoke(Double.valueOf(d11));
                return Unit.INSTANCE;
            }
        };
        composerImpl.updateRememberedValue(function162);
        rememberedValue2 = function162;
        Function1 function172 = (Function1) rememberedValue2;
        composerImpl.end(false);
        FillElement fillElement2 = SizeKt.FillWholeMaxWidth;
        composerImpl.startReplaceGroup(-54542720);
        if (i112 != 8388608) {
        }
        rememberedValue3 = composerImpl.rememberedValue();
        if (!z4) {
        }
        rememberedValue3 = new MenusKt$$ExternalSyntheticLambda0(function152, i9, mutableState2);
        composerImpl.updateRememberedValue(rememberedValue3);
        composerImpl.end(false);
        SliderColors sliderColors32 = sliderColors2;
        z2 = z52;
        modifier7 = modifier6;
        SliderKt.Slider(f2, function172, fillElement2, z2, (Function0) rememberedValue3, sliderColors32, null, 0, ThreadMap_jvmKt.rememberComposableLambda(-1845959268, new BrowseViewsKt$AlbumSheet$1(1, sliderColors32), composerImpl), ThreadMap_jvmKt.rememberComposableLambda(-1980541957, new ControlsKt$ThemedSlider$1$4(z2, sliderColors32), composerImpl), new ClosedFloatRange((float) d6, (float) d5), composerImpl, ((i7 >> 6) & 7168) | 918552960, 0);
        composerImpl.end(true);
        function14 = function152;
        d3 = d4;
        j9 = j8;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x005e  */
    /* renamed from: ThemedSpinner-FNF3uiM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m735ThemedSpinnerFNF3uiM(Modifier modifier, boolean z, long j, ComposerImpl composerImpl, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        boolean z2;
        long j2;
        Modifier modifier3;
        boolean z3;
        long j3;
        final Modifier modifier4;
        final boolean z4;
        final long j4;
        int i4;
        composerImpl.startRestartGroup(481992919);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerImpl.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            z2 = z;
            i3 |= composerImpl.changed(z2) ? 32 : 16;
            if ((i & 384) != 0) {
                if ((i2 & 4) == 0) {
                    j2 = j;
                    if (composerImpl.changed(j2)) {
                        i4 = 256;
                        i3 |= i4;
                    }
                } else {
                    j2 = j;
                }
                i4 = 128;
                i3 |= i4;
            } else {
                j2 = j;
            }
            if ((i3 & 147) == 146 || !composerImpl.getSkipping()) {
                composerImpl.startDefaults();
                if ((i & 1) != 0 || composerImpl.getDefaultsInvalid()) {
                    Modifier modifier5 = i5 == 0 ? Modifier.Companion.$$INSTANCE : modifier2;
                    boolean z5 = i6 == 0 ? false : z2;
                    if ((i2 & 4) == 0) {
                        i3 &= -897;
                        modifier3 = modifier5;
                        z3 = z5;
                        j3 = ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).accent;
                        composerImpl.endDefaults();
                        ProgressIndicatorKt.m217CircularProgressIndicatorLxG7B9w(SizeKt.m103size3ABfNKs(modifier3, !z3 ? 16 : 22), j3, !z3 ? 2 : (float) 2.5d, Color.Transparent, 0, composerImpl, ((i3 >> 3) & 112) | 3072, 16);
                        modifier4 = modifier3;
                        z4 = z3;
                        j4 = j3;
                    } else {
                        modifier3 = modifier5;
                        z3 = z5;
                    }
                } else {
                    composerImpl.skipToGroupEnd();
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                    modifier3 = modifier2;
                    z3 = z2;
                }
                j3 = j2;
                composerImpl.endDefaults();
                ProgressIndicatorKt.m217CircularProgressIndicatorLxG7B9w(SizeKt.m103size3ABfNKs(modifier3, !z3 ? 16 : 22), j3, !z3 ? 2 : (float) 2.5d, Color.Transparent, 0, composerImpl, ((i3 >> 3) & 112) | 3072, 16);
                modifier4 = modifier3;
                z4 = z3;
                j4 = j3;
            } else {
                composerImpl.skipToGroupEnd();
                modifier4 = modifier2;
                z4 = z2;
                j4 = j2;
            }
            RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup != null) {
                endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.common.ControlsKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                        long j5 = j4;
                        DurationKt.m735ThemedSpinnerFNF3uiM(Modifier.this, z4, j5, (ComposerImpl) obj, updateChangedFlags, i2);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        z2 = z;
        if ((i & 384) != 0) {
        }
        if ((i3 & 147) == 146) {
        }
        composerImpl.startDefaults();
        if ((i & 1) != 0) {
        }
        if (i5 == 0) {
        }
        if (i6 == 0) {
        }
        if ((i2 & 4) == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /* renamed from: ThemedTextField-O6l1KIo, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m736ThemedTextFieldO6l1KIo(final String value, final Function1 onValueChange, final Modifier modifier, final String str, boolean z, int i, int i2, boolean z2, int i3, TextStyle textStyle, int i4, int i5, boolean z3, final int i6, Function0 function0, FocusRequester focusRequester, ComposerImpl composerImpl, final int i7, final int i8, final int i9) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean z4;
        TextStyle textStyle2;
        Function0 function02;
        boolean z5;
        TextStyle textStyle3;
        int i22;
        int i23;
        boolean z6;
        int i24;
        int i25;
        int i26;
        FocusRequester focusRequester2;
        long Color;
        boolean changed;
        Object rememberedValue;
        final boolean z7;
        final FocusRequester focusRequester3;
        final int i27;
        final int i28;
        final boolean z8;
        final Function0 function03;
        final int i29;
        final TextStyle textStyle4;
        final int i30;
        final int i31;
        final boolean z9;
        RecomposeScopeImpl endRestartGroup;
        int i32;
        int i33;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        composerImpl.startRestartGroup(1062863794);
        if ((i7 & 6) == 0) {
            i10 = (composerImpl.changed(value) ? 4 : 2) | i7;
        } else {
            i10 = i7;
        }
        if ((i7 & 48) == 0) {
            i10 |= composerImpl.changedInstance(onValueChange) ? 32 : 16;
        }
        if ((i7 & 384) == 0) {
            i10 |= composerImpl.changed(modifier) ? 256 : 128;
        }
        if ((i7 & 3072) == 0) {
            i10 |= composerImpl.changed(str) ? 2048 : 1024;
        }
        int i34 = i9 & 16;
        if (i34 != 0) {
            i10 |= 24576;
        } else if ((i7 & 24576) == 0) {
            i10 |= composerImpl.changed(z) ? 16384 : 8192;
            i11 = i9 & 32;
            if (i11 == 0) {
                i10 |= 196608;
            } else if ((i7 & 196608) == 0) {
                i10 |= composerImpl.changed(i) ? 131072 : 65536;
            }
            if ((i7 & 1572864) != 0) {
                i12 = i2;
                i10 |= ((i9 & 64) == 0 && composerImpl.changed(i12)) ? 1048576 : 524288;
            } else {
                i12 = i2;
            }
            i13 = i9 & 128;
            if (i13 == 0) {
                i10 |= 12582912;
            } else if ((i7 & 12582912) == 0) {
                i10 |= composerImpl.changed(z2) ? 8388608 : 4194304;
            }
            if ((i7 & 100663296) == 0) {
                if ((i9 & 256) == 0 && composerImpl.changed(i3)) {
                    i33 = 67108864;
                    i10 |= i33;
                }
                i33 = 33554432;
                i10 |= i33;
            }
            if ((i7 & 805306368) == 0) {
                if ((i9 & 512) == 0 && composerImpl.changed(textStyle)) {
                    i32 = 536870912;
                    i10 |= i32;
                }
                i32 = 268435456;
                i10 |= i32;
            }
            i14 = i9 & 1024;
            if (i14 == 0) {
                i15 = i8 | 6;
            } else if ((i8 & 6) == 0) {
                i15 = i8 | (composerImpl.changed(i4) ? 4 : 2);
            } else {
                i15 = i8;
            }
            i16 = i9 & 2048;
            if (i16 == 0) {
                i15 |= 48;
            } else if ((i8 & 48) == 0) {
                i15 |= composerImpl.changed(i5) ? 32 : 16;
            }
            i17 = i15;
            i18 = i9 & 4096;
            if (i18 == 0) {
                i17 |= 384;
            } else if ((i8 & 384) == 0) {
                i17 |= composerImpl.changed(z3) ? 256 : 128;
                if ((i8 & 3072) == 0) {
                    i17 |= composerImpl.changed(i6) ? 2048 : 1024;
                }
                i19 = i9 & 16384;
                if (i19 != 0) {
                    i17 |= 24576;
                } else if ((i8 & 24576) == 0) {
                    i17 |= composerImpl.changedInstance(function0) ? 16384 : 8192;
                    i20 = i9 & 32768;
                    if (i20 == 0) {
                        i17 |= 196608;
                    } else if ((i8 & 196608) == 0) {
                        i17 |= composerImpl.changed(focusRequester) ? 131072 : 65536;
                    }
                    if ((i10 & 306783379) != 306783378 && (74899 & i17) == 74898 && composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                        z7 = z;
                        i27 = i;
                        z8 = z2;
                        i29 = i3;
                        textStyle4 = textStyle;
                        i30 = i4;
                        i31 = i5;
                        z9 = z3;
                        focusRequester3 = focusRequester;
                        i28 = i12;
                        function03 = function0;
                    } else {
                        composerImpl.startDefaults();
                        boolean z10 = true;
                        if ((i7 & 1) != 0 || composerImpl.getDefaultsInvalid()) {
                            boolean z11 = i34 == 0 ? true : z;
                            int i35 = i11 == 0 ? 1 : i;
                            if ((i9 & 64) != 0) {
                                i12 = z11 ? 1 : Integer.MAX_VALUE;
                                i10 &= -3670017;
                            }
                            boolean z12 = i13 == 0 ? true : z2;
                            if ((i9 & 256) == 0) {
                                i10 &= -234881025;
                                i21 = 5;
                            } else {
                                i21 = i3;
                            }
                            boolean z13 = z12;
                            if ((i9 & 512) == 0) {
                                z4 = z11;
                                textStyle2 = ImageLoaders.system(16, null, false, composerImpl, 6);
                                i10 &= -1879048193;
                            } else {
                                z4 = z11;
                                textStyle2 = textStyle;
                            }
                            int i36 = i14 == 0 ? 1 : i4;
                            int i37 = i16 == 0 ? 3 : i5;
                            boolean z14 = i18 == 0 ? true : z3;
                            function02 = i19 == 0 ? null : function0;
                            z5 = z13;
                            textStyle3 = textStyle2;
                            i22 = i36;
                            i23 = i37;
                            z6 = z14;
                            i24 = i21;
                            i25 = i12;
                            i26 = i35;
                            focusRequester2 = i20 == 0 ? null : focusRequester;
                        } else {
                            composerImpl.skipToGroupEnd();
                            if ((i9 & 64) != 0) {
                                i10 &= -3670017;
                            }
                            if ((i9 & 256) != 0) {
                                i10 &= -234881025;
                            }
                            if ((i9 & 512) != 0) {
                                i10 &= -1879048193;
                            }
                            z4 = z;
                            i26 = i;
                            z5 = z2;
                            i24 = i3;
                            textStyle3 = textStyle;
                            i22 = i4;
                            i23 = i5;
                            z6 = z3;
                            function02 = function0;
                            focusRequester2 = focusRequester;
                            i25 = i12;
                        }
                        composerImpl.endDefaults();
                        Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                        Color = ColorKt.Color(Color.m319getRedimpl(r2), Color.m318getGreenimpl(r2), Color.m316getBlueimpl(r2), !z5 ? 1.0f : 0.5f, Color.m317getColorSpaceimpl(theme.textPrimary));
                        TextStyle m530copyp1EtxEg$default = TextStyle.m530copyp1EtxEg$default(textStyle3, Color, 0L, null, null, null, 0L, i24, 0L, null, null, 16744446);
                        SoftwareKeyboardController softwareKeyboardController = (SoftwareKeyboardController) composerImpl.consume(CompositionLocalsKt.LocalSoftwareKeyboardController);
                        Modifier focusRequester4 = focusRequester2 == null ? FocusTraversalKt.focusRequester(modifier, focusRequester2) : modifier;
                        KeyboardOptions keyboardOptions = new KeyboardOptions(i23, Boolean.valueOf(z6), i22, i6, 112);
                        composerImpl.startReplaceGroup(969232189);
                        boolean z15 = (57344 & i17) != 16384;
                        if ((((i17 & 7168) ^ 3072) > 2048 || !composerImpl.changed(i6)) && (i17 & 3072) != 2048) {
                            z10 = false;
                        }
                        changed = z15 | z10 | composerImpl.changed(softwareKeyboardController);
                        rememberedValue = composerImpl.rememberedValue();
                        if (!changed || rememberedValue == Composer$Companion.Empty) {
                            rememberedValue = new ControlsKt$$ExternalSyntheticLambda15(function02, i6, softwareKeyboardController);
                            composerImpl.updateRememberedValue(rememberedValue);
                        }
                        Function1 function1 = (Function1) rememberedValue;
                        composerImpl.end(false);
                        FocusRequester focusRequester5 = focusRequester2;
                        Function0 function04 = function02;
                        BasicTextFieldKt.BasicTextField(value, onValueChange, focusRequester4, z5, false, m530copyp1EtxEg$default, keyboardOptions, new KeyboardActions(function1, function1, function1, function1, function1, function1), z4, i25, i26, null, null, null, new SolidColor(theme.accent), ThreadMap_jvmKt.rememberComposableLambda(-1948692049, new DspPartsKt$ToggleCard$1(z4, value, str, m530copyp1EtxEg$default, theme), composerImpl), composerImpl, (i10 & 126) | ((i10 >> 12) & 7168) | ((i10 << 12) & 234881024) | ((i10 << 9) & 1879048192), ((i10 >> 15) & 14) | 196608);
                        z7 = z4;
                        focusRequester3 = focusRequester5;
                        i27 = i26;
                        i28 = i25;
                        z8 = z5;
                        function03 = function04;
                        i29 = i24;
                        textStyle4 = textStyle3;
                        i30 = i22;
                        i31 = i23;
                        z9 = z6;
                    }
                    endRestartGroup = composerImpl.endRestartGroup();
                    if (endRestartGroup == null) {
                        endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.common.ControlsKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i7 | 1);
                                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(i8);
                                FocusRequester focusRequester6 = focusRequester3;
                                int i38 = i9;
                                DurationKt.m736ThemedTextFieldO6l1KIo(value, onValueChange, modifier, str, z7, i27, i28, z8, i29, textStyle4, i30, i31, z9, i6, function03, focusRequester6, (ComposerImpl) obj, updateChangedFlags, updateChangedFlags2, i38);
                                return Unit.INSTANCE;
                            }
                        };
                        return;
                    }
                    return;
                }
                i20 = i9 & 32768;
                if (i20 == 0) {
                }
                if ((i10 & 306783379) != 306783378) {
                }
                composerImpl.startDefaults();
                boolean z102 = true;
                if ((i7 & 1) != 0) {
                }
                if (i34 == 0) {
                }
                if (i11 == 0) {
                }
                if ((i9 & 64) != 0) {
                }
                if (i13 == 0) {
                }
                if ((i9 & 256) == 0) {
                }
                boolean z132 = z12;
                if ((i9 & 512) == 0) {
                }
                if (i14 == 0) {
                }
                if (i16 == 0) {
                }
                if (i18 == 0) {
                }
                if (i19 == 0) {
                }
                z5 = z132;
                textStyle3 = textStyle2;
                i22 = i36;
                i23 = i37;
                z6 = z14;
                i24 = i21;
                i25 = i12;
                i26 = i35;
                if (i20 == 0) {
                }
                composerImpl.endDefaults();
                Theme theme2 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                Color = ColorKt.Color(Color.m319getRedimpl(r2), Color.m318getGreenimpl(r2), Color.m316getBlueimpl(r2), !z5 ? 1.0f : 0.5f, Color.m317getColorSpaceimpl(theme2.textPrimary));
                TextStyle m530copyp1EtxEg$default2 = TextStyle.m530copyp1EtxEg$default(textStyle3, Color, 0L, null, null, null, 0L, i24, 0L, null, null, 16744446);
                SoftwareKeyboardController softwareKeyboardController2 = (SoftwareKeyboardController) composerImpl.consume(CompositionLocalsKt.LocalSoftwareKeyboardController);
                if (focusRequester2 == null) {
                }
                KeyboardOptions keyboardOptions2 = new KeyboardOptions(i23, Boolean.valueOf(z6), i22, i6, 112);
                composerImpl.startReplaceGroup(969232189);
                if ((57344 & i17) != 16384) {
                }
                if (((i17 & 7168) ^ 3072) > 2048) {
                }
                z102 = false;
                changed = z15 | z102 | composerImpl.changed(softwareKeyboardController2);
                rememberedValue = composerImpl.rememberedValue();
                if (!changed) {
                }
                rememberedValue = new ControlsKt$$ExternalSyntheticLambda15(function02, i6, softwareKeyboardController2);
                composerImpl.updateRememberedValue(rememberedValue);
                Function1 function12 = (Function1) rememberedValue;
                composerImpl.end(false);
                FocusRequester focusRequester52 = focusRequester2;
                Function0 function042 = function02;
                BasicTextFieldKt.BasicTextField(value, onValueChange, focusRequester4, z5, false, m530copyp1EtxEg$default2, keyboardOptions2, new KeyboardActions(function12, function12, function12, function12, function12, function12), z4, i25, i26, null, null, null, new SolidColor(theme2.accent), ThreadMap_jvmKt.rememberComposableLambda(-1948692049, new DspPartsKt$ToggleCard$1(z4, value, str, m530copyp1EtxEg$default2, theme2), composerImpl), composerImpl, (i10 & 126) | ((i10 >> 12) & 7168) | ((i10 << 12) & 234881024) | ((i10 << 9) & 1879048192), ((i10 >> 15) & 14) | 196608);
                z7 = z4;
                focusRequester3 = focusRequester52;
                i27 = i26;
                i28 = i25;
                z8 = z5;
                function03 = function042;
                i29 = i24;
                textStyle4 = textStyle3;
                i30 = i22;
                i31 = i23;
                z9 = z6;
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            if ((i8 & 3072) == 0) {
            }
            i19 = i9 & 16384;
            if (i19 != 0) {
            }
            i20 = i9 & 32768;
            if (i20 == 0) {
            }
            if ((i10 & 306783379) != 306783378) {
            }
            composerImpl.startDefaults();
            boolean z1022 = true;
            if ((i7 & 1) != 0) {
            }
            if (i34 == 0) {
            }
            if (i11 == 0) {
            }
            if ((i9 & 64) != 0) {
            }
            if (i13 == 0) {
            }
            if ((i9 & 256) == 0) {
            }
            boolean z1322 = z12;
            if ((i9 & 512) == 0) {
            }
            if (i14 == 0) {
            }
            if (i16 == 0) {
            }
            if (i18 == 0) {
            }
            if (i19 == 0) {
            }
            z5 = z1322;
            textStyle3 = textStyle2;
            i22 = i36;
            i23 = i37;
            z6 = z14;
            i24 = i21;
            i25 = i12;
            i26 = i35;
            if (i20 == 0) {
            }
            composerImpl.endDefaults();
            Theme theme22 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            Color = ColorKt.Color(Color.m319getRedimpl(r2), Color.m318getGreenimpl(r2), Color.m316getBlueimpl(r2), !z5 ? 1.0f : 0.5f, Color.m317getColorSpaceimpl(theme22.textPrimary));
            TextStyle m530copyp1EtxEg$default22 = TextStyle.m530copyp1EtxEg$default(textStyle3, Color, 0L, null, null, null, 0L, i24, 0L, null, null, 16744446);
            SoftwareKeyboardController softwareKeyboardController22 = (SoftwareKeyboardController) composerImpl.consume(CompositionLocalsKt.LocalSoftwareKeyboardController);
            if (focusRequester2 == null) {
            }
            KeyboardOptions keyboardOptions22 = new KeyboardOptions(i23, Boolean.valueOf(z6), i22, i6, 112);
            composerImpl.startReplaceGroup(969232189);
            if ((57344 & i17) != 16384) {
            }
            if (((i17 & 7168) ^ 3072) > 2048) {
            }
            z1022 = false;
            changed = z15 | z1022 | composerImpl.changed(softwareKeyboardController22);
            rememberedValue = composerImpl.rememberedValue();
            if (!changed) {
            }
            rememberedValue = new ControlsKt$$ExternalSyntheticLambda15(function02, i6, softwareKeyboardController22);
            composerImpl.updateRememberedValue(rememberedValue);
            Function1 function122 = (Function1) rememberedValue;
            composerImpl.end(false);
            FocusRequester focusRequester522 = focusRequester2;
            Function0 function0422 = function02;
            BasicTextFieldKt.BasicTextField(value, onValueChange, focusRequester4, z5, false, m530copyp1EtxEg$default22, keyboardOptions22, new KeyboardActions(function122, function122, function122, function122, function122, function122), z4, i25, i26, null, null, null, new SolidColor(theme22.accent), ThreadMap_jvmKt.rememberComposableLambda(-1948692049, new DspPartsKt$ToggleCard$1(z4, value, str, m530copyp1EtxEg$default22, theme22), composerImpl), composerImpl, (i10 & 126) | ((i10 >> 12) & 7168) | ((i10 << 12) & 234881024) | ((i10 << 9) & 1879048192), ((i10 >> 15) & 14) | 196608);
            z7 = z4;
            focusRequester3 = focusRequester522;
            i27 = i26;
            i28 = i25;
            z8 = z5;
            function03 = function0422;
            i29 = i24;
            textStyle4 = textStyle3;
            i30 = i22;
            i31 = i23;
            z9 = z6;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        i11 = i9 & 32;
        if (i11 == 0) {
        }
        if ((i7 & 1572864) != 0) {
        }
        i13 = i9 & 128;
        if (i13 == 0) {
        }
        if ((i7 & 100663296) == 0) {
        }
        if ((i7 & 805306368) == 0) {
        }
        i14 = i9 & 1024;
        if (i14 == 0) {
        }
        i16 = i9 & 2048;
        if (i16 == 0) {
        }
        i17 = i15;
        i18 = i9 & 4096;
        if (i18 == 0) {
        }
        if ((i8 & 3072) == 0) {
        }
        i19 = i9 & 16384;
        if (i19 != 0) {
        }
        i20 = i9 & 32768;
        if (i20 == 0) {
        }
        if ((i10 & 306783379) != 306783378) {
        }
        composerImpl.startDefaults();
        boolean z10222 = true;
        if ((i7 & 1) != 0) {
        }
        if (i34 == 0) {
        }
        if (i11 == 0) {
        }
        if ((i9 & 64) != 0) {
        }
        if (i13 == 0) {
        }
        if ((i9 & 256) == 0) {
        }
        boolean z13222 = z12;
        if ((i9 & 512) == 0) {
        }
        if (i14 == 0) {
        }
        if (i16 == 0) {
        }
        if (i18 == 0) {
        }
        if (i19 == 0) {
        }
        z5 = z13222;
        textStyle3 = textStyle2;
        i22 = i36;
        i23 = i37;
        z6 = z14;
        i24 = i21;
        i25 = i12;
        i26 = i35;
        if (i20 == 0) {
        }
        composerImpl.endDefaults();
        Theme theme222 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
        Color = ColorKt.Color(Color.m319getRedimpl(r2), Color.m318getGreenimpl(r2), Color.m316getBlueimpl(r2), !z5 ? 1.0f : 0.5f, Color.m317getColorSpaceimpl(theme222.textPrimary));
        TextStyle m530copyp1EtxEg$default222 = TextStyle.m530copyp1EtxEg$default(textStyle3, Color, 0L, null, null, null, 0L, i24, 0L, null, null, 16744446);
        SoftwareKeyboardController softwareKeyboardController222 = (SoftwareKeyboardController) composerImpl.consume(CompositionLocalsKt.LocalSoftwareKeyboardController);
        if (focusRequester2 == null) {
        }
        KeyboardOptions keyboardOptions222 = new KeyboardOptions(i23, Boolean.valueOf(z6), i22, i6, 112);
        composerImpl.startReplaceGroup(969232189);
        if ((57344 & i17) != 16384) {
        }
        if (((i17 & 7168) ^ 3072) > 2048) {
        }
        z10222 = false;
        changed = z15 | z10222 | composerImpl.changed(softwareKeyboardController222);
        rememberedValue = composerImpl.rememberedValue();
        if (!changed) {
        }
        rememberedValue = new ControlsKt$$ExternalSyntheticLambda15(function02, i6, softwareKeyboardController222);
        composerImpl.updateRememberedValue(rememberedValue);
        Function1 function1222 = (Function1) rememberedValue;
        composerImpl.end(false);
        FocusRequester focusRequester5222 = focusRequester2;
        Function0 function04222 = function02;
        BasicTextFieldKt.BasicTextField(value, onValueChange, focusRequester4, z5, false, m530copyp1EtxEg$default222, keyboardOptions222, new KeyboardActions(function1222, function1222, function1222, function1222, function1222, function1222), z4, i25, i26, null, null, null, new SolidColor(theme222.accent), ThreadMap_jvmKt.rememberComposableLambda(-1948692049, new DspPartsKt$ToggleCard$1(z4, value, str, m530copyp1EtxEg$default222, theme222), composerImpl), composerImpl, (i10 & 126) | ((i10 >> 12) & 7168) | ((i10 << 12) & 234881024) | ((i10 << 9) & 1879048192), ((i10 >> 15) & 14) | 196608);
        z7 = z4;
        focusRequester3 = focusRequester5222;
        i27 = i26;
        i28 = i25;
        z8 = z5;
        function03 = function04222;
        i29 = i24;
        textStyle4 = textStyle3;
        i30 = i22;
        i31 = i23;
        z9 = z6;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00af  */
    /* renamed from: ToolbarButton-zkFDczg, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m737ToolbarButtonzkFDczg(final String str, final Function0 onClick, Modifier modifier, long j, boolean z, float f, String str2, ComposerImpl composerImpl, final int i, final int i2) {
        int i3;
        String str3;
        int i4;
        String str4;
        Modifier modifier2;
        long j2;
        float f2;
        boolean z2;
        int i5;
        long Color;
        long j3;
        final Modifier modifier3;
        final boolean z3;
        final float f3;
        final String str5;
        final long j4;
        RecomposeScopeImpl endRestartGroup;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        composerImpl.startRestartGroup(-1344921494);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changedInstance(onClick) ? 32 : 16;
        }
        int i6 = i3 | 384;
        if ((i & 3072) == 0) {
            i6 = i3 | 1408;
        }
        int i7 = 221184 | i6;
        int i8 = i2 & 64;
        if (i8 != 0) {
            i7 = 1794048 | i6;
        } else if ((1572864 & i) == 0) {
            str3 = str2;
            i7 |= composerImpl.changed(str3) ? 1048576 : 524288;
            if ((599187 & i7) == 599186 || !composerImpl.getSkipping()) {
                composerImpl.startDefaults();
                if ((i & 1) != 0 || composerImpl.getDefaultsInvalid()) {
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    long j5 = ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).accent;
                    i4 = i7 & (-7169);
                    float f4 = 24;
                    if (i8 != 0) {
                        str3 = null;
                    }
                    str4 = str3;
                    modifier2 = companion;
                    j2 = j5;
                    f2 = f4;
                    z2 = true;
                } else {
                    composerImpl.skipToGroupEnd();
                    i4 = i7 & (-7169);
                    modifier2 = modifier;
                    j2 = j;
                    z2 = z;
                    f2 = f;
                    str4 = str3;
                }
                composerImpl.endDefaults();
                Modifier m38clickableXHw0xAI$default = ImageKt.m38clickableXHw0xAI$default(ClipKt.clip(SizeKt.m103size3ABfNKs(modifier2, 44), RoundedCornerShapeKt.CircleShape), z2, null, new Role(0), onClick, 2);
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                i5 = composerImpl.compoundKeyHash;
                PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m38clickableXHw0xAI$default);
                ComposeUiNode.Companion.getClass();
                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                composerImpl.startReusableNode();
                if (composerImpl.inserting) {
                    composerImpl.useNode();
                } else {
                    composerImpl.createNode(layoutNode$Companion$Constructor$1);
                }
                AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                if (!composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i5))) {
                    Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$1);
                }
                AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
                if (z2) {
                    Color = ColorKt.Color(Color.m319getRedimpl(j2), Color.m318getGreenimpl(j2), Color.m316getBlueimpl(j2), 0.35f, Color.m317getColorSpaceimpl(j2));
                    j3 = Color;
                } else {
                    j3 = j2;
                }
                Dimension.m657SFIcon_UE9MAk(str, null, f2, j3, str4, composerImpl, (i4 & 14) | ((i4 >> 9) & 896) | ((i4 >> 6) & 57344), 2);
                composerImpl.end(true);
                modifier3 = modifier2;
                z3 = z2;
                f3 = f2;
                str5 = str4;
                j4 = j2;
            } else {
                composerImpl.skipToGroupEnd();
                modifier3 = modifier;
                z3 = z;
                f3 = f;
                str5 = str3;
                j4 = j;
            }
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.common.ControlsKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                        String str6 = str;
                        String str7 = str5;
                        DurationKt.m737ToolbarButtonzkFDczg(str6, onClick, modifier3, j4, z3, f3, str7, (ComposerImpl) obj, updateChangedFlags, i2);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        str3 = str2;
        if ((599187 & i7) == 599186) {
        }
        composerImpl.startDefaults();
        if ((i & 1) != 0) {
        }
        Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
        long j52 = ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).accent;
        i4 = i7 & (-7169);
        float f42 = 24;
        if (i8 != 0) {
        }
        str4 = str3;
        modifier2 = companion2;
        j2 = j52;
        f2 = f42;
        z2 = true;
        composerImpl.endDefaults();
        Modifier m38clickableXHw0xAI$default2 = ImageKt.m38clickableXHw0xAI$default(ClipKt.clip(SizeKt.m103size3ABfNKs(modifier2, 44), RoundedCornerShapeKt.CircleShape), z2, null, new Role(0), onClick, 2);
        MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
        i5 = composerImpl.compoundKeyHash;
        PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
        Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, m38clickableXHw0xAI$default2);
        ComposeUiNode.Companion.getClass();
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
        composerImpl.startReusableNode();
        if (composerImpl.inserting) {
        }
        AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
        if (!composerImpl.inserting) {
        }
        Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$12);
        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, ComposeUiNode.Companion.SetModifier);
        if (z2) {
        }
        Dimension.m657SFIcon_UE9MAk(str, null, f2, j3, str4, composerImpl, (i4 & 14) | ((i4 >> 9) & 896) | ((i4 >> 6) & 57344), 2);
        composerImpl.end(true);
        modifier3 = modifier2;
        z3 = z2;
        f3 = f2;
        str5 = str4;
        j4 = j2;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0060  */
    /* renamed from: ToolbarTextButton-V-9fs2A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m738ToolbarTextButtonV9fs2A(final String title, final Function0 onClick, Modifier modifier, boolean z, boolean z2, long j, ComposerImpl composerImpl, final int i, final int i2) {
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        long j2;
        boolean z5;
        boolean z6;
        Modifier modifier2;
        int i5;
        long Color;
        long j3;
        final boolean z7;
        final boolean z8;
        final long j4;
        final Modifier modifier3;
        RecomposeScopeImpl endRestartGroup;
        int i6;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        composerImpl.startRestartGroup(-1126704050);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(title) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changedInstance(onClick) ? 32 : 16;
        }
        int i7 = i3 | 384;
        int i8 = i2 & 8;
        if (i8 != 0) {
            i7 = i3 | 3456;
        } else if ((i & 3072) == 0) {
            z3 = z;
            i7 |= composerImpl.changed(z3) ? 2048 : 1024;
            i4 = i2 & 16;
            if (i4 == 0) {
                i7 |= 24576;
            } else if ((i & 24576) == 0) {
                z4 = z2;
                i7 |= composerImpl.changed(z4) ? 16384 : 8192;
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        j2 = j;
                        if (composerImpl.changed(j2)) {
                            i6 = 131072;
                            i7 |= i6;
                        }
                    } else {
                        j2 = j;
                    }
                    i6 = 65536;
                    i7 |= i6;
                } else {
                    j2 = j;
                }
                if ((74899 & i7) == 74898 || !composerImpl.getSkipping()) {
                    composerImpl.startDefaults();
                    if ((i & 1) != 0 || composerImpl.getDefaultsInvalid()) {
                        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                        if (i8 != 0) {
                            z3 = false;
                        }
                        boolean z9 = i4 != 0 ? true : z4;
                        if ((i2 & 32) != 0) {
                            i7 &= -458753;
                            z5 = z3;
                            z6 = z9;
                            j2 = ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).accent;
                        } else {
                            z5 = z3;
                            z6 = z9;
                        }
                        modifier2 = companion;
                        i5 = i7;
                    } else {
                        composerImpl.skipToGroupEnd();
                        if ((i2 & 32) != 0) {
                            i7 &= -458753;
                        }
                        modifier2 = modifier;
                        z5 = z3;
                        i5 = i7;
                        z6 = z4;
                    }
                    composerImpl.endDefaults();
                    TextStyle system = ImageLoaders.system(16, z5 ? FontWeight.SemiBold : FontWeight.Normal, false, composerImpl, 4);
                    if (z6) {
                        j3 = j2;
                    } else {
                        Color = ColorKt.Color(Color.m319getRedimpl(j2), Color.m318getGreenimpl(j2), Color.m316getBlueimpl(j2), 0.35f, Color.m317getColorSpaceimpl(j2));
                        j3 = Color;
                    }
                    float f = 10;
                    TextKt.m227Text4IGK_g(title, OffsetKt.m91paddingVpY3zN4(ImageKt.m38clickableXHw0xAI$default(ClipKt.clip(modifier2, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(8)), z6, null, new Role(0), onClick, 2), f, f), j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, system, composerImpl, i5 & 14, 3072, 57336);
                    z7 = z5;
                    z8 = z6;
                    j4 = j2;
                    modifier3 = modifier2;
                } else {
                    composerImpl.skipToGroupEnd();
                    modifier3 = modifier;
                    z7 = z3;
                    z8 = z4;
                    j4 = j2;
                }
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.common.ControlsKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                            long j5 = j4;
                            DurationKt.m738ToolbarTextButtonV9fs2A(title, onClick, modifier3, z7, z8, j5, (ComposerImpl) obj, updateChangedFlags, i2);
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            z4 = z2;
            if ((196608 & i) == 0) {
            }
            if ((74899 & i7) == 74898) {
            }
            composerImpl.startDefaults();
            if ((i & 1) != 0) {
            }
            Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
            if (i8 != 0) {
            }
            if (i4 != 0) {
            }
            if ((i2 & 32) != 0) {
            }
            modifier2 = companion2;
            i5 = i7;
            composerImpl.endDefaults();
            TextStyle system2 = ImageLoaders.system(16, z5 ? FontWeight.SemiBold : FontWeight.Normal, false, composerImpl, 4);
            if (z6) {
            }
            float f2 = 10;
            TextKt.m227Text4IGK_g(title, OffsetKt.m91paddingVpY3zN4(ImageKt.m38clickableXHw0xAI$default(ClipKt.clip(modifier2, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(8)), z6, null, new Role(0), onClick, 2), f2, f2), j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, system2, composerImpl, i5 & 14, 3072, 57336);
            z7 = z5;
            z8 = z6;
            j4 = j2;
            modifier3 = modifier2;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        z3 = z;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        z4 = z2;
        if ((196608 & i) == 0) {
        }
        if ((74899 & i7) == 74898) {
        }
        composerImpl.startDefaults();
        if ((i & 1) != 0) {
        }
        Modifier.Companion companion22 = Modifier.Companion.$$INSTANCE;
        if (i8 != 0) {
        }
        if (i4 != 0) {
        }
        if ((i2 & 32) != 0) {
        }
        modifier2 = companion22;
        i5 = i7;
        composerImpl.endDefaults();
        TextStyle system22 = ImageLoaders.system(16, z5 ? FontWeight.SemiBold : FontWeight.Normal, false, composerImpl, 4);
        if (z6) {
        }
        float f22 = 10;
        TextKt.m227Text4IGK_g(title, OffsetKt.m91paddingVpY3zN4(ImageKt.m38clickableXHw0xAI$default(ClipKt.clip(modifier2, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(8)), z6, null, new Role(0), onClick, 2), f22, f22), j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, system22, composerImpl, i5 & 14, 3072, 57336);
        z7 = z5;
        z8 = z6;
        j4 = j2;
        modifier3 = modifier2;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    public static final void WarningRow(final int i, int i2, ComposerImpl composerImpl, final String text) {
        int i3;
        Intrinsics.checkNotNullParameter(text, "text");
        composerImpl.startRestartGroup(1614148945);
        if ((i2 & 6) == 0) {
            i3 = (composerImpl.changed(text) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerImpl.changed(i) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            final Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            ListsKt.ThemedRow(null, false, null, null, null, null, ThreadMap_jvmKt.rememberComposableLambda(-1561085045, new Function3() { // from class: com.sonora.player.ui.tags.AutoTagViewKt$WarningRow$1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    RowScope ThemedRow = (RowScope) obj;
                    ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                    int intValue = ((Number) obj3).intValue();
                    Intrinsics.checkNotNullParameter(ThemedRow, "$this$ThemedRow");
                    if ((intValue & 6) == 0) {
                        intValue |= composerImpl2.changed(ThemedRow) ? 4 : 2;
                    }
                    if ((intValue & 19) == 18 && composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    } else {
                        int i4 = i;
                        Theme theme2 = theme;
                        Dimension.m657SFIcon_UE9MAk("exclamationmark.triangle", null, i4 + 5, theme2.textSecondary, null, composerImpl2, 6, 18);
                        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                        OffsetKt.Spacer(composerImpl2, SizeKt.m107width3ABfNKs(10));
                        TextKt.m227Text4IGK_g(text, ThemedRow.weight(companion, 1.0f, true), theme2.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(Integer.valueOf(i4), null, false, composerImpl2, 6), composerImpl2, 0, 0, 65528);
                    }
                    return Unit.INSTANCE;
                }
            }, composerImpl), composerImpl, 1572864, 63);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new AutoTagViewKt$$ExternalSyntheticLambda2(text, i, i2, 0);
        }
    }

    public static final long access$parseDuration(String str) {
        DurationUnit durationUnit;
        long durationOfMillisNormalized;
        char charAt;
        int length = str.length();
        if (length == 0) {
            throw new IllegalArgumentException("The string is empty");
        }
        int i = Duration.$r8$clinit;
        char charAt2 = str.charAt(0);
        int i2 = (charAt2 == '+' || charAt2 == '-') ? 1 : 0;
        boolean z = (i2 > 0) && StringsKt.startsWith$default(str, '-');
        if (length <= i2) {
            throw new IllegalArgumentException("No components");
        }
        if (str.charAt(i2) != 'P') {
            throw new IllegalArgumentException();
        }
        int i3 = i2 + 1;
        if (i3 == length) {
            throw new IllegalArgumentException();
        }
        DurationUnit durationUnit2 = null;
        long j = 0;
        boolean z2 = false;
        while (i3 < length) {
            if (str.charAt(i3) != 'T') {
                int i4 = i3;
                while (i4 < str.length() && (('0' <= (charAt = str.charAt(i4)) && charAt < ':') || StringsKt.contains$default("+-.", charAt))) {
                    i4++;
                }
                String substring = str.substring(i3, i4);
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                if (substring.length() == 0) {
                    throw new IllegalArgumentException();
                }
                int length2 = substring.length() + i3;
                if (length2 < 0 || length2 >= str.length()) {
                    throw new IllegalArgumentException("Missing unit for value ".concat(substring));
                }
                char charAt3 = str.charAt(length2);
                int i5 = length2 + 1;
                if (z2) {
                    if (charAt3 == 'H') {
                        durationUnit = DurationUnit.HOURS;
                    } else if (charAt3 == 'M') {
                        durationUnit = DurationUnit.MINUTES;
                    } else {
                        if (charAt3 != 'S') {
                            throw new IllegalArgumentException("Invalid duration ISO time unit: " + charAt3);
                        }
                        durationUnit = DurationUnit.SECONDS;
                    }
                } else {
                    if (charAt3 != 'D') {
                        throw new IllegalArgumentException("Invalid or unsupported duration ISO non-time unit: " + charAt3);
                    }
                    durationUnit = DurationUnit.DAYS;
                }
                if (durationUnit2 != null && durationUnit2.compareTo(durationUnit) <= 0) {
                    throw new IllegalArgumentException("Unexpected order of duration components");
                }
                int indexOf$default = StringsKt.indexOf$default((CharSequence) substring, '.', 0, false, 6);
                if (durationUnit != DurationUnit.SECONDS || indexOf$default <= 0) {
                    j = Duration.m727plusLRDsOJo(j, toDuration(parseOverLongIsoComponent(substring), durationUnit));
                } else {
                    String substring2 = substring.substring(0, indexOf$default);
                    Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                    long m727plusLRDsOJo = Duration.m727plusLRDsOJo(j, toDuration(parseOverLongIsoComponent(substring2), durationUnit));
                    String substring3 = substring.substring(indexOf$default);
                    Intrinsics.checkNotNullExpressionValue(substring3, "substring(...)");
                    double parseDouble = Double.parseDouble(substring3);
                    double convertDurationUnit = CloseableKt.convertDurationUnit(parseDouble, durationUnit, DurationUnit.NANOSECONDS);
                    if (Double.isNaN(convertDurationUnit)) {
                        throw new IllegalArgumentException("Duration value cannot be NaN.");
                    }
                    long roundToLong = MathKt.roundToLong(convertDurationUnit);
                    if (-4611686018426999999L > roundToLong || roundToLong >= 4611686018427000000L) {
                        durationOfMillisNormalized = durationOfMillisNormalized(MathKt.roundToLong(CloseableKt.convertDurationUnit(parseDouble, durationUnit, DurationUnit.MILLISECONDS)));
                    } else {
                        durationOfMillisNormalized = roundToLong << 1;
                        int i6 = Duration.$r8$clinit;
                        int i7 = DurationJvmKt.$r8$clinit;
                    }
                    j = Duration.m727plusLRDsOJo(m727plusLRDsOJo, durationOfMillisNormalized);
                }
                durationUnit2 = durationUnit;
                i3 = i5;
            } else {
                if (z2 || (i3 = i3 + 1) == length) {
                    throw new IllegalArgumentException();
                }
                z2 = true;
            }
        }
        if (!z) {
            return j;
        }
        long j2 = ((-(j >> 1)) << 1) + (((int) j) & 1);
        int i8 = DurationJvmKt.$r8$clinit;
        return j2;
    }

    public static List asList(int... iArr) {
        return iArr.length == 0 ? java.util.Collections.emptyList() : new Ints$IntArrayAsList(iArr, 0, iArr.length);
    }

    public static Object await(zzw zzwVar) {
        boolean z;
        String name;
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new IllegalStateException("Must not be called on the main application thread");
        }
        Looper myLooper = Looper.myLooper();
        if (myLooper != null && ((name = myLooper.getThread().getName()) == "GoogleApiHandler" || (name != null && name.equals("GoogleApiHandler")))) {
            throw new IllegalStateException("Must not be called on GoogleApiHandler thread.");
        }
        zzah.checkNotNull(zzwVar, "Task must not be null");
        synchronized (zzwVar.zza) {
            z = zzwVar.zzc;
        }
        if (z) {
            if (zzwVar.isSuccessful()) {
                return zzwVar.getResult();
            }
            throw new ExecutionException(zzwVar.getException());
        }
        RequestService requestService = new RequestService(5);
        zzt zztVar = TaskExecutors.zza;
        zzl zzlVar = new zzl(zztVar, requestService, 1);
        zzr zzrVar = (zzr) zzwVar.zzb;
        zzrVar.zza(zzlVar);
        zzwVar.zzi();
        zzrVar.zza(new zzl(zztVar, requestService, 0));
        zzwVar.zzi();
        zzrVar.zza(new zzh(zztVar, requestService));
        zzwVar.zzi();
        ((CountDownLatch) requestService.systemCallbacks).await();
        if (zzwVar.isSuccessful()) {
            return zzwVar.getResult();
        }
        throw new ExecutionException(zzwVar.getException());
    }

    /* renamed from: cardBackground-wH6b6FI, reason: not valid java name */
    public static final Modifier m739cardBackgroundwH6b6FI(Modifier cardBackground, Theme theme, float f) {
        Intrinsics.checkNotNullParameter(cardBackground, "$this$cardBackground");
        Intrinsics.checkNotNullParameter(theme, "theme");
        return ImageKt.m34backgroundbw27NRU(ClipKt.clip(cardBackground, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(f)), theme.surface, ColorKt.RectangleShape);
    }

    /* renamed from: cardBackground-wH6b6FI$default, reason: not valid java name */
    public static Modifier m740cardBackgroundwH6b6FI$default(Modifier modifier, Theme theme) {
        return m739cardBackgroundwH6b6FI(modifier, theme, 14);
    }

    public static void checkBoundsIndexes$kotlin_stdlib(int i, int i2, int i3) {
        if (i >= 0 && i2 <= i3) {
            if (i > i2) {
                throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m(i, i2, "startIndex: ", " > endIndex: "));
            }
            return;
        }
        throw new IndexOutOfBoundsException("startIndex: " + i + ", endIndex: " + i2 + ", size: " + i3);
    }

    public static void checkRangeIndexes$kotlin_stdlib(int i, int i2, int i3) {
        if (i >= 0 && i2 <= i3) {
            if (i > i2) {
                throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m(i, i2, "fromIndex: ", " > toIndex: "));
            }
            return;
        }
        throw new IndexOutOfBoundsException("fromIndex: " + i + ", toIndex: " + i2 + ", size: " + i3);
    }

    public static int checkedCast(long j) {
        int i = (int) j;
        Bitmaps.checkArgument(j, "Out of range: %s", ((long) i) == j);
        return i;
    }

    public static int constrainToRange(int i, int i2) {
        if (i2 <= 1073741823) {
            return Math.min(Math.max(i, i2), 1073741823);
        }
        throw new IllegalArgumentException(Collections.lenientFormat("min (%s) must be less than or equal to max (%s)", Integer.valueOf(i2), 1073741823));
    }

    public static final long copyTo(InputStream inputStream, OutputStream outputStream, int i) {
        byte[] bArr = new byte[i];
        int read = inputStream.read(bArr);
        long j = 0;
        while (read >= 0) {
            outputStream.write(bArr, 0, read);
            j += read;
            read = inputStream.read(bArr);
        }
        return j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d5, code lost:
    
        if (r7 == r0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00d7, code lost:
    
        if (r8 != (-1)) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d9, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00da, code lost:
    
        r1 = r7 - r8;
        java.lang.System.arraycopy(r3, r8, r3, 16 - r1, r1);
        java.util.Arrays.fill(r3, r8, (16 - r7) + r8, (byte) 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ec, code lost:
    
        return java.net.InetAddress.getByAddress(r3);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a7  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [int] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InetAddress decodeIpv6(int i, int i2, String str) {
        int i3;
        int i4;
        int i5;
        int i6 = 16;
        byte[] bArr = new byte[16];
        boolean z = false;
        int i7 = i;
        int i8 = 0;
        int i9 = -1;
        int i10 = -1;
        while (true) {
            if (i7 >= i2) {
                i3 = i6;
                break;
            }
            if (i8 != i6) {
                int i11 = i7 + 2;
                if (i11 <= i2 && StringsKt__StringsJVMKt.startsWith(i7, str, "::", z)) {
                    if (i9 == -1) {
                        i8 += 2;
                        if (i11 != i2) {
                            i9 = i8;
                            i10 = i11;
                            i7 = i10;
                            int i12 = 0;
                            while (i7 < i2) {
                            }
                            i5 = i7 - i10;
                            if (i5 == 0) {
                                break;
                            }
                            break;
                        }
                        i3 = i6;
                        i9 = i8;
                        break;
                    }
                    return null;
                }
                if (i8 != 0) {
                    if (!StringsKt__StringsJVMKt.startsWith(i7, str, ":", z)) {
                        if (StringsKt__StringsJVMKt.startsWith(i7, str, ".", z)) {
                            int i13 = i8 - 2;
                            int i14 = i13;
                            loop2: while (true) {
                                if (i10 < i2) {
                                    if (i14 == i6) {
                                        break;
                                    }
                                    if (i14 != i13) {
                                        if (str.charAt(i10) != '.') {
                                            break;
                                        }
                                        i10++;
                                    }
                                    ?? r14 = z;
                                    int i15 = i10;
                                    while (i15 < i2) {
                                        char charAt = str.charAt(i15);
                                        if (Intrinsics.compare(charAt, 48) < 0 || Intrinsics.compare(charAt, 57) > 0) {
                                            break;
                                        }
                                        if ((r14 == 0 && i10 != i15) || (i4 = ((r14 * 10) + charAt) - 48) > 255) {
                                            break loop2;
                                        }
                                        i15++;
                                        r14 = i4;
                                    }
                                    if (i15 - i10 == 0) {
                                        break;
                                    }
                                    bArr[i14] = (byte) r14;
                                    i14++;
                                    i10 = i15;
                                    i6 = 16;
                                    z = false;
                                } else if (i14 == i8 + 2) {
                                    i8 += 2;
                                    i3 = 16;
                                }
                            }
                        }
                        return null;
                    }
                    i7++;
                }
                i10 = i7;
                i7 = i10;
                int i122 = 0;
                while (i7 < i2) {
                    int parseHexDigit = Util.parseHexDigit(str.charAt(i7));
                    if (parseHexDigit == -1) {
                        break;
                    }
                    i122 = (i122 << 4) + parseHexDigit;
                    i7++;
                }
                i5 = i7 - i10;
                if (i5 == 0 || i5 > 4) {
                    break;
                }
                int i16 = i8 + 1;
                bArr[i8] = (byte) ((i122 >>> 8) & 255);
                i8 += 2;
                bArr[i16] = (byte) (i122 & 255);
                i6 = 16;
                z = false;
            } else {
                return null;
            }
        }
        return null;
    }

    public static final long durationOfMillis(long j) {
        long j2 = (j << 1) + 1;
        int i = Duration.$r8$clinit;
        int i2 = DurationJvmKt.$r8$clinit;
        return j2;
    }

    public static final long durationOfMillisNormalized(long j) {
        if (-4611686018426L > j || j >= 4611686018427L) {
            return durationOfMillis(Collections.coerceIn(j, -4611686018427387903L, 4611686018427387903L));
        }
        long j2 = (j * 1000000) << 1;
        int i = Duration.$r8$clinit;
        int i2 = DurationJvmKt.$r8$clinit;
        return j2;
    }

    public static int fromByteArray(byte[] bArr) {
        boolean z = bArr.length >= 4;
        int length = bArr.length;
        if (!z) {
            throw new IllegalArgumentException(Collections.lenientFormat("array too small: %s < %s", Integer.valueOf(length), 4));
        }
        return (bArr[3] & 255) | (bArr[0] << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8);
    }

    public static final Modifier glassPanel(Modifier modifier, Theme theme, RoundedCornerShape shape) {
        long Color;
        long Color2;
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(shape, "shape");
        Modifier clip = ClipKt.clip(modifier, shape);
        Color = ColorKt.Color(Color.m319getRedimpl(r1), Color.m318getGreenimpl(r1), Color.m316getBlueimpl(r1), theme.isDark ? 0.62f : 0.72f, Color.m317getColorSpaceimpl(theme.surface));
        Color2 = ColorKt.Color(Color.m319getRedimpl(r1), Color.m318getGreenimpl(r1), Color.m316getBlueimpl(r1), 0.08f, Color.m317getColorSpaceimpl(theme.textPrimary));
        return ImageKt.m35borderxT4_qwU(ImageKt.m34backgroundbw27NRU(clip, Color, ColorKt.RectangleShape), (float) 0.5d, Color2, shape);
    }

    public static ArtworkPagerMath$Outcome outcome(float f, float f2, float f3, boolean z, boolean z2) {
        float f4 = 0.26f * f3;
        boolean z3 = false;
        boolean z4 = z && (f < (-f4) || f2 < (-f3));
        if (z2 && (f > f4 || f2 > f3)) {
            z3 = true;
        }
        return z4 ? ArtworkPagerMath$Outcome.next : z3 ? ArtworkPagerMath$Outcome.previous : ArtworkPagerMath$Outcome.stay;
    }

    public static final long parseOverLongIsoComponent(String str) {
        int length = str.length();
        int i = (length <= 0 || !StringsKt.contains$default("+-", str.charAt(0))) ? 0 : 1;
        if (length - i > 16) {
            Iterable intRange = new IntRange(i, StringsKt.getLastIndex(str), 1);
            if (!(intRange instanceof Collection) || !((Collection) intRange).isEmpty()) {
                IntProgressionIterator it = intRange.iterator();
                while (it.hasNext) {
                    char charAt = str.charAt(it.nextInt());
                    if ('0' <= charAt && charAt < ':') {
                    }
                }
            }
            return str.charAt(0) == '-' ? Long.MIN_VALUE : Long.MAX_VALUE;
        }
        if (StringsKt__StringsJVMKt.startsWith(str, "+", false)) {
            str = StringsKt.drop(str, 1);
        }
        return Long.parseLong(str);
    }

    public static String pathFromTreeUri(Uri uri) {
        Object createFailure;
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (!Intrinsics.areEqual(uri.getAuthority(), "com.android.externalstorage.documents")) {
            return null;
        }
        try {
            createFailure = DocumentsContract.getTreeDocumentId(uri);
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        if (createFailure instanceof Result.Failure) {
            createFailure = null;
        }
        String str = (String) createFailure;
        if (str == null) {
            return null;
        }
        String substringBefore$default = StringsKt.substringBefore$default(str, ':');
        String substringAfter = StringsKt.substringAfter(str, ':', "");
        String path = substringBefore$default.equalsIgnoreCase("primary") ? Environment.getExternalStorageDirectory().getPath() : "/storage/".concat(substringBefore$default);
        return substringAfter.length() == 0 ? path : ErrorCode$EnumUnboxingLocalUtility.m(path, "/", substringAfter);
    }

    public static final String placeOf(Track track) {
        FolderRoot root = App.getLibrary().root(track.rootId);
        String str = root != null ? root.displayName : null;
        if (str == null) {
            str = "Imported Files";
        }
        ArrayList mutableListOf = CollectionsKt__CollectionsKt.mutableListOf(str);
        String str2 = track.relativePath;
        if (StringsKt.substringBeforeLast(str2, '/', "").length() > 0) {
            mutableListOf.add(StringsKt.substringBeforeLast(str2, '/', ""));
        }
        return CollectionsKt.joinToString$default(mutableListOf, " › ", null, null, null, 62);
    }

    /* renamed from: rememberReorderableLazyListState-TN_CM5M, reason: not valid java name */
    public static final ReorderableLazyListState m741rememberReorderableLazyListStateTN_CM5M(LazyListState lazyListState, PaddingValuesImpl paddingValuesImpl, Function4 onMove, ComposerImpl composerImpl, int i) {
        PaddingValuesImpl paddingValuesImpl2;
        Function2 function2;
        Intrinsics.checkNotNullParameter(lazyListState, "lazyListState");
        Intrinsics.checkNotNullParameter(onMove, "onMove");
        composerImpl.startReplaceGroup(-645045624);
        if ((i & 2) != 0) {
            float f = 0;
            paddingValuesImpl2 = new PaddingValuesImpl(f, f, f, f);
        } else {
            paddingValuesImpl2 = paddingValuesImpl;
        }
        float f2 = ReorderableLazyCollectionDefaults.ScrollThreshold;
        Object obj = Composer$Companion.Empty;
        composerImpl.startReplaceGroup(1347434050);
        boolean changed = composerImpl.changed(lazyListState);
        Object rememberedValue = composerImpl.rememberedValue();
        if (changed || rememberedValue == obj) {
            rememberedValue = new ReorderableLazyListKt$$ExternalSyntheticLambda0(lazyListState, 0);
            composerImpl.updateRememberedValue(rememberedValue);
        }
        Function0 pixelAmountProvider = (Function0) rememberedValue;
        composerImpl.end(false);
        Intrinsics.checkNotNullParameter(pixelAmountProvider, "pixelAmountProvider");
        composerImpl.startReplaceGroup(996643712);
        Object rememberedValue2 = composerImpl.rememberedValue();
        if (rememberedValue2 == obj) {
            rememberedValue2 = Transition$$ExternalSyntheticOutline0.m(AnchoredGroupPath.createCompositionCoroutineScope(composerImpl), composerImpl);
        }
        ContextScope contextScope = ((CompositionScopedCoroutineScopeCanceller) rememberedValue2).coroutineScope;
        MutableState rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(pixelAmountProvider, composerImpl);
        MutableState rememberUpdatedState2 = AnchoredGroupPath.rememberUpdatedState(100L, composerImpl);
        composerImpl.startReplaceGroup(1852585201);
        boolean changed2 = composerImpl.changed(100L) | composerImpl.changed(lazyListState) | composerImpl.changed(contextScope);
        Object rememberedValue3 = composerImpl.rememberedValue();
        if (changed2 || rememberedValue3 == obj) {
            rememberedValue3 = new Scroller(lazyListState, contextScope, new ScrollerKt$$ExternalSyntheticLambda0(rememberUpdatedState, 0, rememberUpdatedState2));
            composerImpl.updateRememberedValue(rememberedValue3);
        }
        Scroller scroller = (Scroller) rememberedValue3;
        composerImpl.end(false);
        composerImpl.end(false);
        Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
        float mo59toPx0680j_4 = density.mo59toPx0680j_4(f2);
        Object rememberedValue4 = composerImpl.rememberedValue();
        if (rememberedValue4 == obj) {
            rememberedValue4 = Transition$$ExternalSyntheticOutline0.m(AnchoredGroupPath.createCompositionCoroutineScope(composerImpl), composerImpl);
        }
        ContextScope contextScope2 = ((CompositionScopedCoroutineScopeCanceller) rememberedValue4).coroutineScope;
        MutableState rememberUpdatedState3 = AnchoredGroupPath.rememberUpdatedState(onMove, composerImpl);
        LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
        AbsolutePixelPadding absolutePixelPadding = new AbsolutePixelPadding(density.mo59toPx0680j_4(OffsetKt.calculateStartPadding(paddingValuesImpl2, layoutDirection)), density.mo59toPx0680j_4(OffsetKt.calculateEndPadding(paddingValuesImpl2, layoutDirection)), density.mo59toPx0680j_4(paddingValuesImpl2.top), density.mo59toPx0680j_4(paddingValuesImpl2.bottom));
        composerImpl.startReplaceGroup(1347465600);
        boolean changed3 = composerImpl.changed(lazyListState);
        Object rememberedValue5 = composerImpl.rememberedValue();
        if (changed3 || rememberedValue5 == obj) {
            rememberedValue5 = new ReorderableLazyListKt$$ExternalSyntheticLambda0(lazyListState, 2);
            composerImpl.updateRememberedValue(rememberedValue5);
        }
        composerImpl.end(false);
        DerivedSnapshotState derivedStateOf = AnchoredGroupPath.derivedStateOf((Function0) rememberedValue5);
        Object obj2 = (Orientation) derivedStateOf.getValue();
        composerImpl.startReplaceGroup(1347468268);
        boolean changed4 = composerImpl.changed(f2) | composerImpl.changed(contextScope2) | composerImpl.changed(lazyListState) | composerImpl.changed(paddingValuesImpl2) | composerImpl.changed(scroller) | composerImpl.changed(obj2);
        Object rememberedValue6 = composerImpl.rememberedValue();
        if (changed4 || rememberedValue6 == obj) {
            int ordinal = ((Orientation) derivedStateOf.getValue()).ordinal();
            if (ordinal == 0) {
                final int i2 = 0;
                function2 = new Function2() { // from class: sh.calvin.reorderable.ReorderableLazyListKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        Rect draggingItem = (Rect) obj3;
                        Rect item = (Rect) obj4;
                        switch (i2) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                Intrinsics.checkNotNullParameter(draggingItem, "draggingItem");
                                Intrinsics.checkNotNullParameter(item, "item");
                                float m282getYimpl = Offset.m282getYimpl(item.m289getCenterF1C5BW0());
                                return Boolean.valueOf(m282getYimpl >= draggingItem.top && m282getYimpl < draggingItem.bottom);
                            default:
                                Intrinsics.checkNotNullParameter(draggingItem, "draggingItem");
                                Intrinsics.checkNotNullParameter(item, "item");
                                float m281getXimpl = Offset.m281getXimpl(item.m289getCenterF1C5BW0());
                                return Boolean.valueOf(m281getXimpl >= draggingItem.left && m281getXimpl < draggingItem.right);
                        }
                    }
                };
            } else {
                if (ordinal != 1) {
                    throw new HttpException();
                }
                final int i3 = 1;
                function2 = new Function2() { // from class: sh.calvin.reorderable.ReorderableLazyListKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        Rect draggingItem = (Rect) obj3;
                        Rect item = (Rect) obj4;
                        switch (i3) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                Intrinsics.checkNotNullParameter(draggingItem, "draggingItem");
                                Intrinsics.checkNotNullParameter(item, "item");
                                float m282getYimpl = Offset.m282getYimpl(item.m289getCenterF1C5BW0());
                                return Boolean.valueOf(m282getYimpl >= draggingItem.top && m282getYimpl < draggingItem.bottom);
                            default:
                                Intrinsics.checkNotNullParameter(draggingItem, "draggingItem");
                                Intrinsics.checkNotNullParameter(item, "item");
                                float m281getXimpl = Offset.m281getXimpl(item.m289getCenterF1C5BW0());
                                return Boolean.valueOf(m281getXimpl >= draggingItem.left && m281getXimpl < draggingItem.right);
                        }
                    }
                };
            }
            Function2 function22 = function2;
            Intrinsics.checkNotNullParameter(scroller, "scroller");
            Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
            rememberedValue6 = new ReorderableLazyListState(new LazyListAnimateScrollScope(lazyListState), contextScope2, rememberUpdatedState3, mo59toPx0680j_4, absolutePixelPadding, scroller, layoutDirection, function22);
            composerImpl.updateRememberedValue(rememberedValue6);
        }
        ReorderableLazyListState reorderableLazyListState = (ReorderableLazyListState) rememberedValue6;
        composerImpl.end(false);
        composerImpl.end(false);
        return reorderableLazyListState;
    }

    public static int saturatedCast(long j) {
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j;
    }

    public static int[] toArray(Collection collection) {
        if (collection instanceof Ints$IntArrayAsList) {
            Ints$IntArrayAsList ints$IntArrayAsList = (Ints$IntArrayAsList) collection;
            return Arrays.copyOfRange(ints$IntArrayAsList.array, ints$IntArrayAsList.start, ints$IntArrayAsList.end);
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            Object obj = array[i];
            obj.getClass();
            iArr[i] = ((Number) obj).intValue();
        }
        return iArr;
    }

    public static final String toCanonicalHost(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int i = 0;
        int i2 = -1;
        if (!StringsKt.contains(str, ":", false)) {
            try {
                String ascii = IDN.toASCII(str);
                Intrinsics.checkNotNullExpressionValue(ascii, "toASCII(host)");
                Locale US = Locale.US;
                Intrinsics.checkNotNullExpressionValue(US, "US");
                String lowerCase = ascii.toLowerCase(US);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                if (lowerCase.length() == 0) {
                    return null;
                }
                int length = lowerCase.length();
                for (int i3 = 0; i3 < length; i3++) {
                    char charAt = lowerCase.charAt(i3);
                    if (Intrinsics.compare(charAt, 31) <= 0 || Intrinsics.compare(charAt, 127) >= 0 || StringsKt.indexOf$default((CharSequence) " #%/:?@[\\]", charAt, 0, false, 6) != -1) {
                        return null;
                    }
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress decodeIpv6 = (StringsKt__StringsJVMKt.startsWith(str, "[", false) && StringsKt__StringsJVMKt.endsWith(str, "]", false)) ? decodeIpv6(1, str.length() - 1, str) : decodeIpv6(0, str.length(), str);
        if (decodeIpv6 == null) {
            return null;
        }
        byte[] address = decodeIpv6.getAddress();
        if (address.length != 16) {
            if (address.length == 4) {
                return decodeIpv6.getHostAddress();
            }
            throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
        }
        int i4 = 0;
        int i5 = 0;
        while (i4 < address.length) {
            int i6 = i4;
            while (i6 < 16 && address[i6] == 0 && address[i6 + 1] == 0) {
                i6 += 2;
            }
            int i7 = i6 - i4;
            if (i7 > i5 && i7 >= 4) {
                i2 = i4;
                i5 = i7;
            }
            i4 = i6 + 2;
        }
        Buffer buffer = new Buffer();
        while (i < address.length) {
            if (i == i2) {
                buffer.m758writeByte(58);
                i += i5;
                if (i == 16) {
                    buffer.m758writeByte(58);
                }
            } else {
                if (i > 0) {
                    buffer.m758writeByte(58);
                }
                byte b = address[i];
                byte[] bArr = Util.EMPTY_BYTE_ARRAY;
                buffer.writeHexadecimalUnsignedLong(((b & 255) << 8) | (address[i + 1] & 255));
                i += 2;
            }
        }
        return buffer.readString(buffer.size, Charsets.UTF_8);
    }

    public static final long toDuration(long j, DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        DurationUnit sourceUnit = DurationUnit.NANOSECONDS;
        Intrinsics.checkNotNullParameter(sourceUnit, "sourceUnit");
        TimeUnit timeUnit = unit.timeUnit;
        TimeUnit timeUnit2 = sourceUnit.timeUnit;
        long convert = timeUnit.convert(4611686018426999999L, timeUnit2);
        if ((-convert) > j || j > convert) {
            DurationUnit targetUnit = DurationUnit.MILLISECONDS;
            Intrinsics.checkNotNullParameter(targetUnit, "targetUnit");
            return durationOfMillis(Collections.coerceIn(targetUnit.timeUnit.convert(j, timeUnit), -4611686018427387903L, 4611686018427387903L));
        }
        long convert2 = timeUnit2.convert(j, timeUnit) << 1;
        int i = Duration.$r8$clinit;
        int i2 = DurationJvmKt.$r8$clinit;
        return convert2;
    }

    public static Integer tryParse(String str) {
        byte b;
        Long valueOf;
        byte b2;
        str.getClass();
        if (!str.isEmpty()) {
            int i = str.charAt(0) == '-' ? 1 : 0;
            if (i != str.length()) {
                int i2 = i + 1;
                char charAt = str.charAt(i);
                if (charAt < 128) {
                    b = Longs$AsciiDigits.asciiDigits[charAt];
                } else {
                    byte[] bArr = Longs$AsciiDigits.asciiDigits;
                    b = -1;
                }
                if (b >= 0 && b < 10) {
                    long j = -b;
                    long j2 = 10;
                    long j3 = Long.MIN_VALUE / j2;
                    while (true) {
                        if (i2 < str.length()) {
                            int i3 = i2 + 1;
                            char charAt2 = str.charAt(i2);
                            if (charAt2 < 128) {
                                b2 = Longs$AsciiDigits.asciiDigits[charAt2];
                            } else {
                                byte[] bArr2 = Longs$AsciiDigits.asciiDigits;
                                b2 = -1;
                            }
                            if (b2 < 0 || b2 >= 10 || j < j3) {
                                break;
                            }
                            long j4 = j * j2;
                            long j5 = b2;
                            if (j4 < j5 - Long.MIN_VALUE) {
                                break;
                            }
                            j = j4 - j5;
                            i2 = i3;
                        } else if (i != 0) {
                            valueOf = Long.valueOf(j);
                        } else if (j != Long.MIN_VALUE) {
                            valueOf = Long.valueOf(-j);
                        }
                    }
                }
            }
        }
        valueOf = null;
        if (valueOf == null || valueOf.longValue() != valueOf.intValue()) {
            return null;
        }
        return Integer.valueOf(valueOf.intValue());
    }

    public static final void PullToRefresh(boolean z, Function0 onRefresh, Modifier modifier, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i) {
        int i2;
        int i3 = 0;
        Intrinsics.checkNotNullParameter(onRefresh, "onRefresh");
        composerImpl.startRestartGroup(-1816642593);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(onRefresh) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changedInstance(composableLambdaImpl) ? 2048 : 1024;
        }
        int i4 = i2;
        if ((i4 & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            float f = PullToRefreshKt.StrokeWidth;
            PullToRefreshStateImpl pullToRefreshStateImpl = (PullToRefreshStateImpl) MathHelpersKt.rememberSaveable(new Object[0], PullToRefreshStateImpl.Saver, PullToRefreshKt$rememberPullToRefreshState$1.INSTANCE, composerImpl, 3072, 4);
            PullToRefreshKt.PullToRefreshBox(z, onRefresh, modifier, pullToRefreshStateImpl, null, ThreadMap_jvmKt.rememberComposableLambda(-1537614042, new ControlsKt$PullToRefresh$3(i3, pullToRefreshStateImpl, theme, z), composerImpl), composableLambdaImpl, composerImpl, (i4 & 14) | 196608 | (i4 & 112) | (i4 & 896) | ((i4 << 9) & 3670016));
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DspPartsKt$$ExternalSyntheticLambda8(z, onRefresh, modifier, composableLambdaImpl, i, 4);
        }
    }
}
