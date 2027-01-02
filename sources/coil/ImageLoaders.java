package coil;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Environment;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.collection.internal.Lock;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.Arrangement$Top$1;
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
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.selection.ToggleableKt$toggleable$2;
import androidx.compose.foundation.text.selection.SimpleLayoutKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.Latch$await$2$2;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.DensityKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.lifecycle.Lifecycle;
import androidx.media3.extractor.ts.TsUtil;
import coil.ImageLoaders;
import coil.disk.DiskCache$Builder;
import coil.disk.RealDiskCache;
import coil.memory.RealMemoryCache;
import coil.memory.RealStrongMemoryCache;
import coil.memory.RealWeakMemoryCache;
import coil.network.HttpException;
import coil.request.DefaultRequestOptions;
import coil.size.Dimension;
import coil.size.Scale;
import coil.size.Size;
import coil.util.Bitmaps;
import coil.util.Collections;
import coil.util.Contexts;
import coil.util.ImageLoaderOptions;
import coil.util.Lifecycles;
import coil.util.Requests;
import coil.util.SingletonDiskCache;
import coil.util.Utils;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.internal.auth.zzec;
import com.google.android.gms.signin.zaa;
import com.google.common.math.LongMath$1;
import com.sonora.player.App;
import com.sonora.player.App$$ExternalSyntheticLambda3;
import com.sonora.player.MainActivity$$ExternalSyntheticLambda1;
import com.sonora.player.MainActivityKt$$ExternalSyntheticLambda0;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.audio.QueueModel$$ExternalSyntheticLambda2;
import com.sonora.player.auto.ArtworkProvider;
import com.sonora.player.drive.DriveFailure;
import com.sonora.player.drive.DriveJob;
import com.sonora.player.drive.DriveSyncedFolder;
import com.sonora.player.drive.GoogleDriveAuth;
import com.sonora.player.drive.GoogleDriveManager;
import com.sonora.player.library.AlbumGroup;
import com.sonora.player.library.ArtworkStore;
import com.sonora.player.library.FolderNode;
import com.sonora.player.library.FolderRoot;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.MergedSongGroup;
import com.sonora.player.library.Playlist;
import com.sonora.player.library.Track;
import com.sonora.player.library.TrackSort;
import com.sonora.player.settings.AppSettings;
import com.sonora.player.settings.ArtworkShape;
import com.sonora.player.settings.FontStyle;
import com.sonora.player.settings.PowerMode;
import com.sonora.player.tags.ID3TagWriter$$ExternalSyntheticLambda3;
import com.sonora.player.tags.online.ArtworkFinder;
import com.sonora.player.ui.browse.BrowseViewsKt$$ExternalSyntheticLambda12;
import com.sonora.player.ui.browse.BrowseViewsKt$$ExternalSyntheticLambda16;
import com.sonora.player.ui.browse.BrowseViewsKt$$ExternalSyntheticLambda28;
import com.sonora.player.ui.browse.BrowseViewsKt$$ExternalSyntheticLambda4;
import com.sonora.player.ui.browse.BrowseViewsKt$$ExternalSyntheticLambda7;
import com.sonora.player.ui.browse.BrowseViewsKt$AlbumDetailScreen$3;
import com.sonora.player.ui.browse.BrowseViewsKt$AlbumSheet$1;
import com.sonora.player.ui.browse.BrowseViewsKt$AlbumsView$3;
import com.sonora.player.ui.browse.BrowseViewsKt$FolderBrowserView$4;
import com.sonora.player.ui.browse.BrowseViewsKt$GenresView$1;
import com.sonora.player.ui.browse.BrowseViewsKt$LinkRow$1;
import com.sonora.player.ui.browse.BrowseViewsKt$TrackListView$reorderState$1$1;
import com.sonora.player.ui.browse.DuplicatesViewKt$Ask$6$3;
import com.sonora.player.ui.browse.DuplicatesViewKt$BigButton$1;
import com.sonora.player.ui.browse.FolderTrees;
import com.sonora.player.ui.browse.LibraryHomeViewKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.browse.LibraryHomeViewKt$NavRow$2$1$2;
import com.sonora.player.ui.browse.SlotKeys;
import com.sonora.player.ui.browse.SongSelection;
import com.sonora.player.ui.browse.SongSelectionKt;
import com.sonora.player.ui.browse.TrackActions;
import com.sonora.player.ui.browse.TrackEntry;
import com.sonora.player.ui.common.AlertButton;
import com.sonora.player.ui.common.ArtworkAnchor;
import com.sonora.player.ui.common.ButtonRole;
import com.sonora.player.ui.common.ComponentsKt;
import com.sonora.player.ui.common.DialogsKt;
import com.sonora.player.ui.common.Haptics;
import com.sonora.player.ui.common.ListsKt;
import com.sonora.player.ui.common.ListsKt$$ExternalSyntheticLambda14;
import com.sonora.player.ui.common.ListsKt$ChoiceDialog$4;
import com.sonora.player.ui.common.ListsKt$ThemedRow$1;
import com.sonora.player.ui.common.ListsKt$sectionItems$$inlined$itemsIndexed$2;
import com.sonora.player.ui.common.MenuBuilder$$ExternalSyntheticLambda0;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda4;
import com.sonora.player.ui.common.SonoraThemeKt;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.common.ThemeManager;
import com.sonora.player.ui.common.Toasts$$ExternalSyntheticLambda0;
import com.sonora.player.ui.drive.ComposableSingletons$GoogleDriveViewKt;
import com.sonora.player.ui.drive.GoogleDriveViewKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.drive.GoogleDriveViewKt$$ExternalSyntheticLambda8;
import com.sonora.player.ui.drive.GoogleDriveViewKt$GoogleDriveScreen$2$1;
import com.sonora.player.ui.drive.GoogleDriveViewKt$SetupRows$1$1;
import com.sonora.player.ui.dsp.DSPHomeViewKt$$ExternalSyntheticLambda22;
import com.sonora.player.ui.dsp.DSPHomeViewKt$$ExternalSyntheticLambda42;
import com.sonora.player.ui.dsp.DspEntryKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.dsp.DspPartsKt$$ExternalSyntheticLambda8;
import com.sonora.player.ui.dsp.DspPartsKt$DspToggle$1;
import com.sonora.player.ui.dsp.DspPartsKt$ToggleCard$1;
import com.sonora.player.ui.nav.Navigator;
import com.sonora.player.ui.nav.NavigatorKt;
import com.sonora.player.ui.nav.NavigatorKt$$ExternalSyntheticLambda1;
import com.sonora.player.ui.player.QueueViewKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.player.QueueViewKt$$ExternalSyntheticLambda11;
import com.sonora.player.ui.player.QueueViewKt$$ExternalSyntheticLambda9;
import com.sonora.player.ui.player.QueueViewKt$QueueSheet$1;
import com.sonora.player.ui.player.QueueViewKt$QueueTab$1;
import com.sonora.player.ui.player.TrackInfoViewKt$$ExternalSyntheticLambda2;
import com.sonora.player.ui.settings.SettingsEntryKt$$ExternalSyntheticLambda50;
import com.sonora.player.ui.settings.SettingsEntryKt$$ExternalSyntheticLambda6;
import com.sonora.player.ui.settings.SettingsEntryKt$StorageSection$1$1;
import com.sonora.player.ui.settings.SettingsText;
import com.sonora.player.ui.tags.AutoTagViewKt$$ExternalSyntheticLambda2;
import com.sonora.player.ui.tags.LyricsViewKt$$ExternalSyntheticLambda3;
import com.sonora.player.ui.tags.TagEditTarget;
import com.sonora.player.ui.tags.TagsEntryKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.visual.CoverArtViewKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.visual.VinylDiscViewKt;
import java.io.File;
import java.math.RoundingMode;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$1;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$2;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.RestrictedContinuationImpl;
import kotlin.enums.EnumEntriesList;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedDoubleRange;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlin.time.DurationKt;
import kotlinx.coroutines.CoroutineContextKt$$ExternalSyntheticLambda0;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.JobKt__JobKt$invokeOnCompletion$1;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.internal.PrimitiveArrayDescriptor;
import kotlinx.serialization.json.JsonObject$$ExternalSyntheticLambda0;
import okhttp3.ConnectionPool;
import okhttp3.MediaType;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import okio.FileSystem;
import okio.Path;
import okio.RealBufferedSink;
import sh.calvin.reorderable.ReorderableCollectionItemScopeImpl;
import sh.calvin.reorderable.ReorderableLazyListState;
import sh.calvin.reorderable.ScrollerKt$$ExternalSyntheticLambda0;

/* loaded from: classes.dex */
public abstract class ImageLoaders implements Decoder, CompositeDecoder {
    public static final void AboutSection(int i, ComposerImpl composerImpl) {
        boolean z;
        ComposerImpl composerImpl2;
        composerImpl.startRestartGroup(1504980842);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            MediaLibrary library = App.getLibrary();
            String str = StringsKt.isBlank("1.9") ? null : "1.9";
            if (str == null) {
                str = "—";
            }
            ListsKt.m695ThemedRowRioW2k("Version", null, null, null, 0L, 0L, str + " (" + ((Object) 10) + ")", 0L, false, false, null, null, null, null, null, composerImpl, 6, 0, 32702);
            ListsKt.m695ThemedRowRioW2k("Tracks", null, null, null, 0L, 0L, String.valueOf(library.tracks.size()), 0L, false, false, null, null, null, null, null, composerImpl, 6, 0, 32702);
            Iterator it = library.getMergedGroups().iterator();
            int i2 = 0;
            while (it.hasNext()) {
                i2 += ((MergedSongGroup) it.next()).copies.size();
            }
            composerImpl.startReplaceGroup(1473121034);
            if (i2 > 0) {
                ListsKt.m695ThemedRowRioW2k("Merged duplicates", null, null, null, 0L, 0L, String.valueOf(i2), 0L, false, false, null, null, null, null, null, composerImpl, 6, 0, 32702);
                composerImpl2 = composerImpl;
                z = false;
            } else {
                z = false;
                composerImpl2 = composerImpl;
            }
            composerImpl2.end(z);
            ListsKt.m695ThemedRowRioW2k("Total time", null, null, null, 0L, 0L, Lifecycles.getLongFormat(library.getTotalDuration()), 0L, false, false, null, null, null, null, null, composerImpl, 6, 0, 32702);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new QueueViewKt$$ExternalSyntheticLambda0(i, 14);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x007c, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r54.rememberedValue(), java.lang.Integer.valueOf(r3)) == false) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x032b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AccountRows(int i, ComposerImpl composerImpl) {
        Function0 function0;
        Function0 function02;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1;
        GoogleDriveAuth googleDriveAuth;
        Modifier.Companion companion;
        Theme theme;
        Function0 function03;
        FillElement fillElement;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13;
        int i2;
        long Color;
        String str;
        composerImpl.startRestartGroup(1463363870);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            GoogleDriveManager drive = App.getDrive();
            Theme theme2 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
            FillElement fillElement2 = SizeKt.FillWholeMaxWidth;
            float f = 16;
            float f2 = 10;
            Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(fillElement2, f, f2);
            BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
            Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement$End$1, vertical, composerImpl, 48);
            int i3 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m91paddingVpY3zN4);
            ComposeUiNode.Companion.getClass();
            Function0 function04 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(function04);
            } else {
                composerImpl.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetMeasurePolicy;
            AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, composeUiNode$Companion$SetModifier$14);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$15);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$16 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting) {
                function0 = function04;
            } else {
                function0 = function04;
            }
            Scale$$ExternalSyntheticOutline0.m(i3, composerImpl, i3, composeUiNode$Companion$SetModifier$16);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$17 = ComposeUiNode.Companion.SetModifier;
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, composeUiNode$Companion$SetModifier$17);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            Function0 function05 = function0;
            Dimension.m657SFIcon_UE9MAk("person.crop.circle.fill", null, 34, theme2.accent, null, composerImpl, 390, 18);
            float f3 = 12;
            OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(f3));
            Modifier weight = rowScopeInstance.weight(companion2, 1.0f, true);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl, 0);
            int i4 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, weight);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                function02 = function05;
                composerImpl.createNode(function02);
            } else {
                function02 = function05;
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, composeUiNode$Companion$SetModifier$14);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$15);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i4))) {
                composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$16;
                Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$1);
            } else {
                composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$16;
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, composeUiNode$Companion$SetModifier$17);
            GoogleDriveAuth googleDriveAuth2 = drive.signIn;
            String str2 = (String) googleDriveAuth2.accountName$delegate.getValue();
            if (str2 == null) {
                str2 = "Connected";
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$18 = composeUiNode$Companion$SetModifier$1;
            Function0 function06 = function02;
            TextKt.m227Text4IGK_g(str2, null, theme2.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, system(15, FontWeight.Medium, false, composerImpl, 4), composerImpl, 0, 3120, 55290);
            String str3 = (String) googleDriveAuth2.accountEmail$delegate.getValue();
            composerImpl.startReplaceGroup(-1350701496);
            if (str3 != null) {
                OffsetKt.Spacer(composerImpl, SizeKt.m97height3ABfNKs(companion2, 2));
                theme = theme2;
                companion = companion2;
                googleDriveAuth = googleDriveAuth2;
                TextKt.m227Text4IGK_g(str3, null, theme2.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, system(12, null, false, composerImpl, 6), composerImpl, 0, 3120, 55290);
            } else {
                googleDriveAuth = googleDriveAuth2;
                companion = companion2;
                theme = theme2;
            }
            composerImpl.end(false);
            composerImpl.end(true);
            float f4 = 8;
            OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(f4));
            Theme theme3 = theme;
            Dimension.m657SFIcon_UE9MAk("checkmark.circle.fill", null, 22, ColorKt.Color(theme3.isDark ? 4281389400L : 4281648985L), null, composerImpl, 390, 18);
            composerImpl.end(true);
            GoogleDriveAuth googleDriveAuth3 = googleDriveAuth;
            boolean booleanValue = ((Boolean) googleDriveAuth3.isChangingPermission$delegate.getValue()).booleanValue();
            boolean deleteAllowed = googleDriveAuth3.getDeleteAllowed();
            boolean z = !booleanValue;
            Role role = new Role(2);
            composerImpl.startReplaceGroup(1401379835);
            boolean changedInstance = composerImpl.changedInstance(drive);
            Object rememberedValue = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new GoogleDriveViewKt$$ExternalSyntheticLambda8(drive, 0);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            Modifier m91paddingVpY3zN42 = OffsetKt.m91paddingVpY3zN4(SizeKt.m99heightInVpY3zN4$default(Actual_jvmKt.composed(fillElement2, new ToggleableKt$toggleable$2(deleteAllowed, z, role, (Function1) rememberedValue)), 44, 0.0f, 2), f, 6);
            RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement$End$1, vertical, composerImpl, 48);
            int i5 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl, m91paddingVpY3zN42);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                function03 = function06;
                composerImpl.createNode(function03);
            } else {
                function03 = function06;
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$14);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$15);
            if (composerImpl.inserting) {
                fillElement = fillElement2;
            } else {
                fillElement = fillElement2;
                if (Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i5))) {
                    composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$17;
                    composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$18;
                    AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier3, composeUiNode$Companion$SetModifier$12);
                    Modifier.Companion companion3 = companion;
                    Modifier weight2 = rowScopeInstance.weight(companion3, 1.0f, true);
                    RowMeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(arrangement$End$1, vertical, composerImpl, 48);
                    i2 = composerImpl.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope4 = composerImpl.currentCompositionLocalScope();
                    Modifier materializeModifier4 = Actual_jvmKt.materializeModifier(composerImpl, weight2);
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.useNode();
                    } else {
                        composerImpl.createNode(function03);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy3, composeUiNode$Companion$SetModifier$14);
                    AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope4, composeUiNode$Companion$SetModifier$15);
                    if (!composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i2))) {
                        Scale$$ExternalSyntheticOutline0.m(i2, composerImpl, i2, composeUiNode$Companion$SetModifier$13);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier4, composeUiNode$Companion$SetModifier$12);
                    TextStyle system = system(15, null, false, composerImpl, 6);
                    Color = ColorKt.Color(Color.m319getRedimpl(r2), Color.m318getGreenimpl(r2), Color.m316getBlueimpl(r2), !booleanValue ? 0.4f : 1.0f, Color.m317getColorSpaceimpl(theme3.textPrimary));
                    FillElement fillElement3 = fillElement;
                    TextKt.m227Text4IGK_g("Allow deleting from Drive", rowScopeInstance.weight(companion3, 1.0f, false), Color, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, system, composerImpl, 6, 3120, 55288);
                    composerImpl.startReplaceGroup(-1350658188);
                    if (booleanValue) {
                        OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(f4));
                        DurationKt.m735ThemedSpinnerFNF3uiM(null, true, 0L, composerImpl, 48, 5);
                    }
                    composerImpl.end(false);
                    composerImpl.end(true);
                    OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(f3));
                    ListsKt.ThemedSwitch(deleteAllowed, null, z, composerImpl, 48, 4);
                    composerImpl.end(true);
                    str = (String) googleDriveAuth3.errorText$delegate.getValue();
                    if (str != null) {
                        TextKt.m227Text4IGK_g(str, OffsetKt.m91paddingVpY3zN4(fillElement3, f, f2), Contexts.getDestructive(theme3), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, system(13, null, false, composerImpl, 6), composerImpl, 48, 0, 65528);
                    }
                }
            }
            composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$18;
            Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$13);
            composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$17;
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier3, composeUiNode$Companion$SetModifier$12);
            Modifier.Companion companion32 = companion;
            Modifier weight22 = rowScopeInstance.weight(companion32, 1.0f, true);
            RowMeasurePolicy rowMeasurePolicy32 = RowKt.rowMeasurePolicy(arrangement$End$1, vertical, composerImpl, 48);
            i2 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope42 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier42 = Actual_jvmKt.materializeModifier(composerImpl, weight22);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
            }
            AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy32, composeUiNode$Companion$SetModifier$14);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope42, composeUiNode$Companion$SetModifier$15);
            if (!composerImpl.inserting) {
            }
            Scale$$ExternalSyntheticOutline0.m(i2, composerImpl, i2, composeUiNode$Companion$SetModifier$13);
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier42, composeUiNode$Companion$SetModifier$12);
            TextStyle system2 = system(15, null, false, composerImpl, 6);
            Color = ColorKt.Color(Color.m319getRedimpl(r2), Color.m318getGreenimpl(r2), Color.m316getBlueimpl(r2), !booleanValue ? 0.4f : 1.0f, Color.m317getColorSpaceimpl(theme3.textPrimary));
            FillElement fillElement32 = fillElement;
            TextKt.m227Text4IGK_g("Allow deleting from Drive", rowScopeInstance.weight(companion32, 1.0f, false), Color, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, system2, composerImpl, 6, 3120, 55288);
            composerImpl.startReplaceGroup(-1350658188);
            if (booleanValue) {
            }
            composerImpl.end(false);
            composerImpl.end(true);
            OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(f3));
            ListsKt.ThemedSwitch(deleteAllowed, null, z, composerImpl, 48, 4);
            composerImpl.end(true);
            str = (String) googleDriveAuth3.errorText$delegate.getValue();
            if (str != null) {
            }
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MainActivityKt$$ExternalSyntheticLambda0(i, 25);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public static final void AlbumDetailScreen(AlbumGroup albumGroup, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i) {
        int i2;
        String str;
        Integer num;
        String str2;
        int i3;
        ComposableLambdaImpl composableLambdaImpl2;
        ?? r2;
        composerImpl.startRestartGroup(290718437);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerImpl.changed(albumGroup) : composerImpl.changedInstance(albumGroup) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(composableLambdaImpl) ? 32 : 16;
        }
        int i4 = i2;
        if ((i4 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            i3 = i;
            composableLambdaImpl2 = composableLambdaImpl;
        } else {
            MediaLibrary library = App.getLibrary();
            PlayerController player = App.getPlayer();
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            SongSelection rememberSongSelection = SongSelectionKt.rememberSongSelection(composerImpl);
            TrackActions rememberTrackActions = Lifecycles.rememberTrackActions(rememberSongSelection, composerImpl);
            composerImpl.startReplaceGroup(1787991803);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (rememberedValue == obj) {
                rememberedValue = AnchoredGroupPath.mutableStateOf(null, NeverEqualPolicy.INSTANCE$3);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            MutableState mutableState = (MutableState) rememberedValue;
            composerImpl.end(false);
            composerImpl.startReplaceGroup(1787994284);
            boolean z = (i4 & 14) == 4 || ((i4 & 8) != 0 && composerImpl.changed(albumGroup));
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (z || rememberedValue2 == obj) {
                rememberedValue2 = AnchoredGroupPath.derivedStateOf(new MenusKt$$ExternalSyntheticLambda0(library, 3, albumGroup));
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            State state = (State) rememberedValue2;
            composerImpl.end(false);
            Track track = (Track) CollectionsKt.firstOrNull((List) state.getValue());
            String displayAlbum = track != null ? track.getDisplayAlbum() : albumGroup.title;
            Track track2 = (Track) CollectionsKt.firstOrNull((List) state.getValue());
            if (track2 == null || (str = track2.getEffectiveAlbumArtist()) == null) {
                str = albumGroup.artist;
            }
            String str3 = str;
            if (!((List) state.getValue()).isEmpty()) {
                Iterator it = ((List) state.getValue()).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        num = null;
                        break;
                    }
                    Integer num2 = ((Track) it.next()).year;
                    if (num2 != null) {
                        num = num2;
                        break;
                    }
                }
            } else {
                num = albumGroup.year;
            }
            if (!((List) state.getValue()).isEmpty()) {
                Iterator it2 = ((List) state.getValue()).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        str2 = null;
                        break;
                    } else {
                        str2 = ((Track) it2.next()).artworkKey;
                        if (str2 != null) {
                            break;
                        }
                    }
                }
            } else {
                str2 = albumGroup.artworkKey;
            }
            composerImpl.startReplaceGroup(1788024130);
            boolean changed = composerImpl.changed(state);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changed || rememberedValue3 == obj) {
                rememberedValue3 = new BrowseViewsKt$$ExternalSyntheticLambda4(state, 0);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            composerImpl.end(false);
            i3 = i;
            composableLambdaImpl2 = composableLambdaImpl;
            SongSelectionKt.SelectableScaffold(displayAlbum, rememberSongSelection, (Function0) rememberedValue3, albumGroup.title, false, !((List) state.getValue()).isEmpty(), composableLambdaImpl, ThreadMap_jvmKt.rememberComposableLambda(1830407821, new ListsKt$ThemedRow$1(state, 1, mutableState), composerImpl), null, ThreadMap_jvmKt.rememberComposableLambda(-1703173250, new BrowseViewsKt$AlbumDetailScreen$3(str2, theme, displayAlbum, str3, num, albumGroup, player, state, rememberTrackActions), composerImpl), composerImpl, ((i4 << 15) & 3670016) | 817889280, 272);
            TagEditTarget tagEditTarget = (TagEditTarget) mutableState.getValue();
            composerImpl.startReplaceGroup(1788112565);
            if (tagEditTarget == null) {
                r2 = 0;
            } else {
                composerImpl.startReplaceGroup(-1938421794);
                Object rememberedValue4 = composerImpl.rememberedValue();
                if (rememberedValue4 == obj) {
                    rememberedValue4 = new ListsKt$$ExternalSyntheticLambda14(mutableState, 4);
                    composerImpl.updateRememberedValue(rememberedValue4);
                }
                r2 = 0;
                composerImpl.end(false);
                Contexts.TagEditorSheet(tagEditTarget, (Function0) rememberedValue4, composerImpl, 56);
            }
            composerImpl.end(r2);
            Lifecycles.TrackActionsHost(rememberTrackActions, composerImpl, r2);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new TagsEntryKt$$ExternalSyntheticLambda0(albumGroup, composableLambdaImpl2, i3, 2);
        }
    }

    public static final void AlbumDetailView(AlbumGroup album, ComposerImpl composerImpl, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(album, "album");
        composerImpl.startRestartGroup(1642082365);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerImpl.changed(album) : composerImpl.changedInstance(album) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            AlbumDetailScreen(album, null, composerImpl, (i2 & 14) | 56);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MainActivity$$ExternalSyntheticLambda1(i, 3, album);
        }
    }

    public static final void AlbumSheet(AlbumGroup albumGroup, Function0 onDismiss, ComposerImpl composerImpl, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        composerImpl.startRestartGroup(-630996584);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerImpl.changed(albumGroup) : composerImpl.changedInstance(albumGroup) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(onDismiss) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Collections.ThemedSheet(onDismiss, null, null, false, null, null, null, null, false, false, null, null, null, false, false, ThreadMap_jvmKt.rememberComposableLambda(743275723, new BrowseViewsKt$AlbumSheet$1(0, albumGroup), composerImpl), composerImpl, (i2 >> 3) & 14, 196608, 32766);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new TagsEntryKt$$ExternalSyntheticLambda0(albumGroup, onDismiss, i, 1);
        }
    }

    public static final void AlbumsView(int i, ComposerImpl composerImpl) {
        composerImpl.startRestartGroup(-505214387);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            MediaLibrary library = App.getLibrary();
            Navigator navigator = (Navigator) composerImpl.consume(NavigatorKt.LocalNavigator);
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            Object[] objArr = new Object[0];
            composerImpl.startReplaceGroup(1930460897);
            Object rememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
            if (rememberedValue == neverEqualPolicy) {
                rememberedValue = new App$$ExternalSyntheticLambda3(21);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            MutableState mutableState = (MutableState) MathHelpersKt.rememberSaveable(objArr, null, (Function0) rememberedValue, composerImpl, 3072, 6);
            Object[] objArr2 = new Object[0];
            composerImpl.startReplaceGroup(1930462819);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (rememberedValue2 == neverEqualPolicy) {
                rememberedValue2 = new App$$ExternalSyntheticLambda3(22);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            MutableState mutableState2 = (MutableState) MathHelpersKt.rememberSaveable(objArr2, null, (Function0) rememberedValue2, composerImpl, 3072, 6);
            composerImpl.startReplaceGroup(1930468611);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (rememberedValue3 == neverEqualPolicy) {
                rememberedValue3 = AnchoredGroupPath.derivedStateOf(new BrowseViewsKt$$ExternalSyntheticLambda28(library, mutableState, 0));
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            composerImpl.end(false);
            Bitmaps.m661ThemedScaffoldFItCLgY("Albums", null, false, null, null, null, ThreadMap_jvmKt.rememberComposableLambda(1977023425, new QueueViewKt$QueueTab$1(mutableState2, 1), composerImpl), ThreadMap_jvmKt.rememberComposableLambda(1787868280, new QueueViewKt$QueueTab$1(mutableState, 2), composerImpl), 0L, ThreadMap_jvmKt.rememberComposableLambda(1337283407, new BrowseViewsKt$AlbumsView$3(navigator, theme, mutableState2, (State) rememberedValue3, 0), composerImpl), composerImpl, 819462150, 318);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MainActivityKt$$ExternalSyntheticLambda0(i, 3);
        }
    }

    public static final void AppearanceSection(int i, ComposerImpl composerImpl) {
        composerImpl.startRestartGroup(1343577943);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            AppSettings settings = App.getSettings();
            ThemeManager themeManager = (ThemeManager) composerImpl.consume(SonoraThemeKt.LocalThemeManager);
            Navigator navigator = (Navigator) composerImpl.consume(NavigatorKt.LocalNavigator);
            String str = themeManager.getTheme().name;
            composerImpl.startReplaceGroup(1432360730);
            boolean changedInstance = composerImpl.changedInstance(navigator);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (changedInstance || rememberedValue == obj) {
                rememberedValue = new NavigatorKt$$ExternalSyntheticLambda1(navigator, 14);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            ListsKt.m691NavigationRowCcamzx0("Theme", null, null, null, str, 0L, false, null, (Function0) rememberedValue, composerImpl, 6, 238);
            composerImpl.startReplaceGroup(1432363452);
            boolean changedInstance2 = composerImpl.changedInstance(navigator);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changedInstance2 || rememberedValue2 == obj) {
                rememberedValue2 = new NavigatorKt$$ExternalSyntheticLambda1(navigator, 15);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            ListsKt.m691NavigationRowCcamzx0("App Icon", null, null, "app.badge", null, 0L, false, null, (Function0) rememberedValue2, composerImpl, 3078, 246);
            composerImpl.startReplaceGroup(1432366396);
            boolean changedInstance3 = composerImpl.changedInstance(navigator);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changedInstance3 || rememberedValue3 == obj) {
                rememberedValue3 = new NavigatorKt$$ExternalSyntheticLambda1(navigator, 16);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            composerImpl.end(false);
            ListsKt.m691NavigationRowCcamzx0("Visual Effects", null, null, "sparkles", null, 0L, false, null, (Function0) rememberedValue3, composerImpl, 3078, 246);
            EnumEntriesList enumEntriesList = FontStyle.$ENTRIES;
            KProperty[] kPropertyArr = AppSettings.$$delegatedProperties;
            FontStyle fontStyle = (FontStyle) settings.fontStyle$delegate.getValue(kPropertyArr[98]);
            composerImpl.startReplaceGroup(1432369715);
            boolean changedInstance4 = composerImpl.changedInstance(settings);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (changedInstance4 || rememberedValue4 == obj) {
                rememberedValue4 = new QueueViewKt$$ExternalSyntheticLambda11(settings, 8);
                composerImpl.updateRememberedValue(rememberedValue4);
            }
            Function1 function1 = (Function1) rememberedValue4;
            Object m = ErrorCode$EnumUnboxingLocalUtility.m(1432370628, composerImpl, false);
            if (m == obj) {
                m = new JsonObject$$ExternalSyntheticLambda0(10);
                composerImpl.updateRememberedValue(m);
            }
            composerImpl.end(false);
            ListsKt.PickerRow("Font style", enumEntriesList, fontStyle, function1, null, null, false, false, null, (Function1) m, composerImpl, 805306374, 496);
            boolean useAlbumArtColors = settings.getUseAlbumArtColors();
            composerImpl.startReplaceGroup(1432373371);
            boolean changedInstance5 = composerImpl.changedInstance(settings);
            Object rememberedValue5 = composerImpl.rememberedValue();
            if (changedInstance5 || rememberedValue5 == obj) {
                rememberedValue5 = new QueueViewKt$$ExternalSyntheticLambda11(settings, 9);
                composerImpl.updateRememberedValue(rememberedValue5);
            }
            composerImpl.end(false);
            ListsKt.ToggleRow("Tint player from album art", useAlbumArtColors, (Function1) rememberedValue5, null, null, null, false, composerImpl, 6, 120);
            boolean booleanValue = ((Boolean) settings.showWaveformSeekBar$delegate.getValue(kPropertyArr[86])).booleanValue();
            composerImpl.startReplaceGroup(1432376637);
            boolean changedInstance6 = composerImpl.changedInstance(settings);
            Object rememberedValue6 = composerImpl.rememberedValue();
            if (changedInstance6 || rememberedValue6 == obj) {
                rememberedValue6 = new QueueViewKt$$ExternalSyntheticLambda11(settings, 10);
                composerImpl.updateRememberedValue(rememberedValue6);
            }
            composerImpl.end(false);
            ListsKt.ToggleRow("Waveform seek bar", booleanValue, (Function1) rememberedValue6, null, null, null, false, composerImpl, 6, 120);
            boolean keepScreenAwake = settings.getKeepScreenAwake();
            composerImpl.startReplaceGroup(1432380281);
            boolean changedInstance7 = composerImpl.changedInstance(settings);
            Object rememberedValue7 = composerImpl.rememberedValue();
            if (changedInstance7 || rememberedValue7 == obj) {
                rememberedValue7 = new QueueViewKt$$ExternalSyntheticLambda11(settings, 11);
                composerImpl.updateRememberedValue(rememberedValue7);
            }
            composerImpl.end(false);
            ListsKt.ToggleRow("Keep screen awake while playing", keepScreenAwake, (Function1) rememberedValue7, null, null, null, false, composerImpl, 6, 120);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new QueueViewKt$$ExternalSyntheticLambda0(i, 17);
        }
    }

    public static final void ArtistsView(int i, ComposerImpl composerImpl) {
        composerImpl.startRestartGroup(-1782283047);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            MediaLibrary library = App.getLibrary();
            Navigator navigator = (Navigator) composerImpl.consume(NavigatorKt.LocalNavigator);
            Object[] objArr = new Object[0];
            composerImpl.startReplaceGroup(-529518555);
            Object rememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
            if (rememberedValue == neverEqualPolicy) {
                rememberedValue = new App$$ExternalSyntheticLambda3(23);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            MutableState mutableState = (MutableState) MathHelpersKt.rememberSaveable(objArr, null, (Function0) rememberedValue, composerImpl, 3072, 6);
            composerImpl.startReplaceGroup(-529517143);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (rememberedValue2 == neverEqualPolicy) {
                rememberedValue2 = AnchoredGroupPath.derivedStateOf(new BrowseViewsKt$$ExternalSyntheticLambda28(library, mutableState, 1));
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            Bitmaps.m661ThemedScaffoldFItCLgY("Artists", null, false, null, null, null, null, ThreadMap_jvmKt.rememberComposableLambda(583802894, new QueueViewKt$QueueTab$1(mutableState, 3), composerImpl), 0L, ThreadMap_jvmKt.rememberComposableLambda(-499426281, new BrowseViewsKt$GenresView$1(1, (State) rememberedValue2, navigator), composerImpl), composerImpl, 817889286, 382);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MainActivityKt$$ExternalSyntheticLambda0(i, 4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x01ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ArtworkSection(int i, ComposerImpl composerImpl) {
        RecomposeScopeImpl endRestartGroup;
        composerImpl.startRestartGroup(-615987229);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            AppSettings settings = App.getSettings();
            MediaLibrary library = App.getLibrary();
            final ArtworkFinder artworkFinder = App.artworkFinder;
            if (artworkFinder == null) {
                Intrinsics.throwUninitializedPropertyAccessException("artworkFinder");
                throw null;
            }
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            boolean booleanValue = ((Boolean) settings.downloadMissingArtwork$delegate.getValue(AppSettings.$$delegatedProperties[82])).booleanValue();
            composerImpl.startReplaceGroup(1744700738);
            boolean changedInstance = composerImpl.changedInstance(settings);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (changedInstance || rememberedValue == obj) {
                rememberedValue = new QueueViewKt$$ExternalSyntheticLambda11(settings, 6);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            ListsKt.ToggleRow("Download missing artwork", booleanValue, (Function1) rememberedValue, null, null, null, false, composerImpl, 6, 120);
            boolean z = (artworkFinder.isRunning() || library.tracks.isEmpty()) ? false : true;
            boolean isRunning = artworkFinder.isRunning();
            composerImpl.startReplaceGroup(1744707674);
            boolean changedInstance2 = composerImpl.changedInstance(artworkFinder);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changedInstance2 || rememberedValue2 == obj) {
                final int i2 = 0;
                rememberedValue2 = new Function0() { // from class: com.sonora.player.ui.settings.SettingsEntryKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i2) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                JobKt.launch$default(App.scope, null, null, new SettingsEntryKt$ArtworkSection$2$1$1(artworkFinder, null), 3);
                                break;
                            default:
                                artworkFinder.cancelled = true;
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                };
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            ListsKt.ButtonRow("Find Missing Artwork", null, "photo.on.rectangle.angled", null, z, isRunning, null, (Function0) rememberedValue2, composerImpl, 390, 74);
            boolean isRunning2 = artworkFinder.isRunning();
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = artworkFinder.status$delegate;
            if (!isRunning2) {
                if (((String) parcelableSnapshotMutableState.getValue()).length() > 0) {
                    composerImpl.startReplaceGroup(-1748340375);
                    Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(SizeKt.FillWholeMaxWidth, 16, 10);
                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                    int i3 = composerImpl.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m91paddingVpY3zN4);
                    ComposeUiNode.Companion.getClass();
                    Function0 function0 = ComposeUiNode.Companion.Constructor;
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(function0);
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
                    TextKt.m227Text4IGK_g((String) parcelableSnapshotMutableState.getValue(), null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, system(12, null, false, composerImpl, 6), composerImpl, 0, 0, 65530);
                    composerImpl.end(true);
                    composerImpl.end(false);
                } else {
                    composerImpl.startReplaceGroup(-1748156824);
                    composerImpl.end(false);
                }
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup == null) {
                    endRestartGroup.block = new QueueViewKt$$ExternalSyntheticLambda0(i, 12);
                    return;
                }
                return;
            }
            composerImpl.startReplaceGroup(-1748542557);
            ListsKt.ProgressRow(null, Double.valueOf(artworkFinder.progress$delegate.getDoubleValue()), null, (String) parcelableSnapshotMutableState.getValue(), null, null, composerImpl, 6, 52);
            ButtonRole buttonRole = ButtonRole.cancel;
            composerImpl.startReplaceGroup(1744715053);
            boolean changedInstance3 = composerImpl.changedInstance(artworkFinder);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changedInstance3 || rememberedValue3 == obj) {
                final int i4 = 1;
                rememberedValue3 = new Function0() { // from class: com.sonora.player.ui.settings.SettingsEntryKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i4) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                JobKt.launch$default(App.scope, null, null, new SettingsEntryKt$ArtworkSection$2$1$1(artworkFinder, null), 3);
                                break;
                            default:
                                artworkFinder.cancelled = true;
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                };
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            composerImpl.end(false);
            ListsKt.ButtonRow("Stop", null, null, buttonRole, false, false, null, (Function0) rememberedValue3, composerImpl, 3078, 118);
            composerImpl.end(false);
        }
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void BatterySection(int i, ComposerImpl composerImpl) {
        composerImpl.startRestartGroup(1594204522);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            AppSettings settings = App.getSettings();
            EnumEntriesList enumEntriesList = PowerMode.$ENTRIES;
            PowerMode powerMode = (PowerMode) settings.powerMode$delegate.getValue(AppSettings.$$delegatedProperties[100]);
            composerImpl.startReplaceGroup(-1786338884);
            boolean changedInstance = composerImpl.changedInstance(settings);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (changedInstance || rememberedValue == obj) {
                rememberedValue = new QueueViewKt$$ExternalSyntheticLambda11(settings, 7);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            Object m = ErrorCode$EnumUnboxingLocalUtility.m(-1786337971, composerImpl, false);
            if (m == obj) {
                m = new JsonObject$$ExternalSyntheticLambda0(9);
                composerImpl.updateRememberedValue(m);
            }
            composerImpl.end(false);
            ListsKt.PickerRow("Battery Saver", enumEntriesList, powerMode, function1, null, null, false, false, null, (Function1) m, composerImpl, 805306374, 496);
            if (settings.getBatterySaverActive()) {
                ListsKt.m692NoticeRowww6aTOc("Battery Saver is on", null, "battery.100percent.bolt", 0L, composerImpl, 390);
            }
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new QueueViewKt$$ExternalSyntheticLambda0(i, 16);
        }
    }

    public static final void ConnectRows(int i, ComposerImpl composerImpl) {
        boolean z;
        boolean z2;
        Theme theme;
        GoogleDriveManager googleDriveManager;
        boolean z3;
        ComposerImpl composerImpl2 = composerImpl;
        composerImpl2.startRestartGroup(1241348609);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            GoogleDriveManager drive = App.getDrive();
            Theme theme2 = (Theme) composerImpl2.consume(SonoraThemeKt.LocalTheme);
            GoogleDriveManager.AuthState authState = drive.getAuthState();
            boolean z4 = authState == GoogleDriveManager.AuthState.connecting;
            boolean z5 = authState == GoogleDriveManager.AuthState.expired;
            composerImpl2.startReplaceGroup(1131811433);
            if (z5) {
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(SizeKt.FillWholeMaxWidth, 16, 11);
                RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl2, 48);
                int i2 = composerImpl2.compoundKeyHash;
                PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl2, m91paddingVpY3zN4);
                ComposeUiNode.Companion.getClass();
                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                composerImpl.startReusableNode();
                if (composerImpl2.inserting) {
                    composerImpl2.createNode(layoutNode$Companion$Constructor$1);
                } else {
                    composerImpl.useNode();
                }
                AnchoredGroupPath.m237setimpl(composerImpl2, rowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i2))) {
                    Scale$$ExternalSyntheticOutline0.m(i2, composerImpl2, i2, composeUiNode$Companion$SetModifier$1);
                }
                AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier, ComposeUiNode.Companion.SetModifier);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                z = z5;
                Dimension.m657SFIcon_UE9MAk("exclamationmark.triangle.fill", null, 19, Contexts.getOrange(theme2), null, composerImpl, 390, 18);
                OffsetKt.Spacer(composerImpl2, SizeKt.m107width3ABfNKs(8));
                z2 = z4;
                theme = theme2;
                googleDriveManager = drive;
                TextKt.m227Text4IGK_g("Google sign-in expired — connect again.", rowScopeInstance.weight(companion, 1.0f, true), Contexts.getOrange(theme2), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, system(14, FontWeight.Medium, false, composerImpl2, 4), composerImpl, 6, 0, 65528);
                composerImpl2 = composerImpl;
                composerImpl2.end(true);
                z3 = false;
            } else {
                z = z5;
                z2 = z4;
                theme = theme2;
                googleDriveManager = drive;
                z3 = false;
            }
            composerImpl2.end(z3);
            final boolean z6 = z2;
            boolean z7 = !z6;
            composerImpl2.startReplaceGroup(1131828961);
            GoogleDriveManager googleDriveManager2 = googleDriveManager;
            boolean changedInstance = composerImpl2.changedInstance(googleDriveManager2);
            Object rememberedValue = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new GoogleDriveViewKt$$ExternalSyntheticLambda0(googleDriveManager2, 7);
                composerImpl2.updateRememberedValue(rememberedValue);
            }
            composerImpl2.end(z3);
            final boolean z8 = z;
            final Theme theme3 = theme;
            ListsKt.ThemedRow(null, z7, (Function0) rememberedValue, null, null, null, ThreadMap_jvmKt.rememberComposableLambda(1337683259, new Function3() { // from class: com.sonora.player.ui.drive.GoogleDriveViewKt$ConnectRows$3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    long Color;
                    long Color2;
                    RowScope ThemedRow = (RowScope) obj;
                    ComposerImpl composerImpl3 = (ComposerImpl) obj2;
                    int intValue = ((Number) obj3).intValue();
                    Intrinsics.checkNotNullParameter(ThemedRow, "$this$ThemedRow");
                    if ((intValue & 6) == 0) {
                        intValue |= composerImpl3.changed(ThemedRow) ? 4 : 2;
                    }
                    if ((intValue & 19) == 18 && composerImpl3.getSkipping()) {
                        composerImpl3.skipToGroupEnd();
                    } else {
                        boolean z9 = z6;
                        float f = z9 ? 0.4f : 1.0f;
                        Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                        Modifier m107width3ABfNKs = SizeKt.m107width3ABfNKs(26);
                        MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                        int i3 = composerImpl3.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl3.currentCompositionLocalScope();
                        Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl3, m107width3ABfNKs);
                        ComposeUiNode.Companion.getClass();
                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
                        composerImpl3.startReusableNode();
                        if (composerImpl3.inserting) {
                            composerImpl3.createNode(layoutNode$Companion$Constructor$12);
                        } else {
                            composerImpl3.useNode();
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl3, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                        AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
                        if (composerImpl3.inserting || !Intrinsics.areEqual(composerImpl3.rememberedValue(), Integer.valueOf(i3))) {
                            Scale$$ExternalSyntheticOutline0.m(i3, composerImpl3, i3, composeUiNode$Companion$SetModifier$12);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier2, ComposeUiNode.Companion.SetModifier);
                        Theme theme4 = theme3;
                        Color = ColorKt.Color(Color.m319getRedimpl(r2), Color.m318getGreenimpl(r2), Color.m316getBlueimpl(r2), f, Color.m317getColorSpaceimpl(theme4.accent));
                        Dimension.m657SFIcon_UE9MAk("person.crop.circle.badge.checkmark", null, 22, Color, null, composerImpl3, 390, 18);
                        composerImpl3.end(true);
                        OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(12));
                        String str = z8 ? "Connect Again" : "Connect Google Drive";
                        TextStyle system = ImageLoaders.system(15, FontWeight.SemiBold, false, composerImpl3, 4);
                        Color2 = ColorKt.Color(Color.m319getRedimpl(r3), Color.m318getGreenimpl(r3), Color.m316getBlueimpl(r3), f, Color.m317getColorSpaceimpl(theme4.accent));
                        TextKt.m227Text4IGK_g(str, ThemedRow.weight(companion2, 1.0f, true), Color2, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, system, composerImpl3, 0, 3120, 55288);
                        if (z9) {
                            DurationKt.m735ThemedSpinnerFNF3uiM(null, false, 0L, composerImpl3, 0, 7);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, composerImpl2), composerImpl, 1572864, 57);
            String str = (String) googleDriveManager2.signIn.errorText$delegate.getValue();
            if (str != null && !z8) {
                TextKt.m227Text4IGK_g(str, OffsetKt.m91paddingVpY3zN4(SizeKt.FillWholeMaxWidth, 16, 10), Contexts.getDestructive(theme3), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, system(13, null, z3, composerImpl2, 6), composerImpl, 48, 0, 65528);
            }
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MainActivityKt$$ExternalSyntheticLambda0(i, 24);
        }
    }

    public static final void CopyableRow(String str, String str2, ComposerImpl composerImpl, int i) {
        int i2;
        String str3;
        String str4;
        composerImpl.startRestartGroup(65349231);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(str2) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            str4 = str;
            str3 = str2;
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            ClipboardManager clipboardManager = (ClipboardManager) composerImpl.consume(CompositionLocalsKt.LocalClipboardManager);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            float f = 44;
            float f2 = 6;
            float f3 = 8;
            Modifier m93paddingqDBjuR0 = OffsetKt.m93paddingqDBjuR0(SizeKt.m99heightInVpY3zN4$default(SizeKt.FillWholeMaxWidth, f, 0.0f, 2), 16, f3, f2, f3);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
            int i4 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m93paddingqDBjuR0);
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
            Modifier weight = RowScopeInstance.INSTANCE.weight(companion, 1.0f, true);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl, 0);
            int i5 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, weight);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$12);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i5))) {
                Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$13);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, composeUiNode$Companion$SetModifier$14);
            TextKt.m227Text4IGK_g(str, null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, system(12, null, false, composerImpl, 6), composerImpl, i3 & 14, 0, 65530);
            OffsetKt.Spacer(composerImpl, SizeKt.m97height3ABfNKs(companion, 2));
            str3 = str2;
            SimpleLayoutKt.SelectionContainer(null, ThreadMap_jvmKt.rememberComposableLambda(-1204278996, new DspPartsKt$DspToggle$1(1, theme, str3), composerImpl), composerImpl, 48, 1);
            composerImpl.end(true);
            OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(f2));
            composerImpl.startReplaceGroup(-1013354898);
            boolean changedInstance = composerImpl.changedInstance(clipboardManager) | ((i3 & 112) == 32);
            Object rememberedValue = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new MenusKt$$ExternalSyntheticLambda0(clipboardManager, 22, str3);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            str4 = str;
            DurationKt.PlainButton((Function0) rememberedValue, SizeKt.m103size3ABfNKs(companion, f), false, null, ThreadMap_jvmKt.rememberComposableLambda(825608521, new LibraryHomeViewKt$NavRow$2$1$2(1, theme, str4), composerImpl), composerImpl, 24624, 12);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DSPHomeViewKt$$ExternalSyntheticLambda42(i, 1, str4, str3);
        }
    }

    /* renamed from: CoverArtView-2XFa4VY, reason: not valid java name */
    public static final void m651CoverArtView2XFa4VY(final String str, final float f, final Modifier softShadow, final ArtworkShape artworkShape, final boolean z, final boolean z2, final long j, final Color color, final float f2, final ArtworkAnchor artworkAnchor, ComposerImpl composerImpl, final int i) {
        int i2;
        long j2;
        float f3;
        long Color;
        boolean z3;
        composerImpl.startRestartGroup(-728677652);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(softShadow) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changed(artworkShape) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImpl.changed(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImpl.changed(z2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerImpl.changed(j) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerImpl.changed(color) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= composerImpl.changed(f2) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= composerImpl.changedInstance(artworkAnchor) ? 536870912 : 268435456;
        }
        if ((i2 & 306783379) == 306783378 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            composerImpl.startDefaults();
            if ((i & 1) != 0 && !composerImpl.getDefaultsInvalid()) {
                composerImpl.skipToGroupEnd();
            }
            composerImpl.endDefaults();
            final float coerceIn = Collections.coerceIn(f2, 0.0f, 1.0f);
            if (color != null) {
                j2 = color.value;
                f3 = 0.6f;
            } else {
                j2 = Color.Black;
                f3 = 0.45f;
            }
            Color = ColorKt.Color(Color.m319getRedimpl(j2), Color.m318getGreenimpl(j2), Color.m316getBlueimpl(j2), f3, Color.m317getColorSpaceimpl(j2));
            long m = Scale$$ExternalSyntheticOutline0.m(coerceIn, Color, Color);
            float f4 = color == null ? 26 : 34;
            float f5 = color == null ? 14 : 8;
            int ordinal = artworkShape.ordinal();
            if (ordinal == 0 || ordinal == 1) {
                composerImpl.startReplaceGroup(341139618);
                float f6 = artworkShape == ArtworkShape.square ? 2 : 0.055f * f;
                Intrinsics.checkNotNullParameter(softShadow, "$this$softShadow");
                ComponentsKt.m686ArtworkView1yyLQnY(f, f6, (i2 & 14) | 221184 | ((i2 << 3) & 896), 0, composerImpl, ClipKt.alpha(ClipKt.drawWithCache(softShadow, new CoverArtViewKt$$ExternalSyntheticLambda0(m, f4, f5, f6)), coerceIn), str, "music.quarternote.3", false);
                composerImpl.end(false);
            } else if (ordinal == 2) {
                composerImpl.startReplaceGroup(288088621);
                float f7 = f / 2;
                Intrinsics.checkNotNullParameter(softShadow, "$this$softShadow");
                ComponentsKt.m686ArtworkView1yyLQnY(f, f7, (i2 & 14) | 221184 | ((i2 << 3) & 896), 0, composerImpl, ClipKt.alpha(ClipKt.drawWithCache(softShadow, new CoverArtViewKt$$ExternalSyntheticLambda0(m, f4, f5, f7)), coerceIn), str, "music.quarternote.3", false);
                composerImpl.end(false);
            } else {
                if (ordinal != 3) {
                    composerImpl.startReplaceGroup(288051279);
                    composerImpl.end(false);
                    throw new HttpException();
                }
                composerImpl.startReplaceGroup(339675023);
                Modifier m103size3ABfNKs = SizeKt.m103size3ABfNKs(softShadow, f);
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                int i3 = composerImpl.compoundKeyHash;
                PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m103size3ABfNKs);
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
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                composerImpl.startReplaceGroup(-1116037708);
                if (!z || color == null || coerceIn <= 0.0f) {
                    z3 = false;
                } else {
                    Modifier m100requiredSize3ABfNKs = SizeKt.m100requiredSize3ABfNKs(Modifier.Companion.$$INSTANCE, 1.32f * f);
                    composerImpl.startReplaceGroup(-1116034223);
                    boolean changed = ((i2 & 112) == 32) | ((29360128 & i2) == 8388608) | composerImpl.changed(coerceIn);
                    Object rememberedValue = composerImpl.rememberedValue();
                    if (changed || rememberedValue == Composer$Companion.Empty) {
                        rememberedValue = new Function1() { // from class: com.sonora.player.ui.visual.CoverArtViewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                long Color2;
                                long Color3;
                                long Color4;
                                DrawScope Canvas = (DrawScope) obj;
                                Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
                                float mo59toPx0680j_4 = Canvas.mo59toPx0680j_4(f) * 0.66f;
                                Float valueOf = Float.valueOf(0.0f);
                                Color color2 = color;
                                float f8 = coerceIn * 0.55f;
                                long j3 = color2.value;
                                Color2 = ColorKt.Color(Color.m319getRedimpl(j3), Color.m318getGreenimpl(j3), Color.m316getBlueimpl(j3), f8, Color.m317getColorSpaceimpl(j3));
                                Pair pair = new Pair(valueOf, new Color(Color2));
                                Float valueOf2 = Float.valueOf(0.54545456f);
                                Color3 = ColorKt.Color(Color.m319getRedimpl(j3), Color.m318getGreenimpl(j3), Color.m316getBlueimpl(j3), f8, Color.m317getColorSpaceimpl(j3));
                                Pair pair2 = new Pair(valueOf2, new Color(Color3));
                                Float valueOf3 = Float.valueOf(1.0f);
                                Color4 = ColorKt.Color(Color.m319getRedimpl(j3), Color.m318getGreenimpl(j3), Color.m316getBlueimpl(j3), 0.0f, Color.m317getColorSpaceimpl(j3));
                                DrawScope.m378drawCircleV9BoPsw$default(Canvas, Lock.m8radialGradientP_VxKs$default(new Pair[]{pair, pair2, new Pair(valueOf3, new Color(Color4))}, Canvas.mo390getCenterF1C5BW0(), mo59toPx0680j_4), mo59toPx0680j_4, Canvas.mo390getCenterF1C5BW0(), null, 120);
                                return Unit.INSTANCE;
                            }
                        };
                        composerImpl.updateRememberedValue(rememberedValue);
                    }
                    z3 = false;
                    composerImpl.end(false);
                    ImageKt.Canvas(m100requiredSize3ABfNKs, (Function1) rememberedValue, composerImpl, 0);
                }
                composerImpl.end(z3);
                boolean z4 = z && z2;
                Modifier matchParentSize = boxScopeInstance.matchParentSize();
                int i4 = i2 & 14;
                int i5 = i2 >> 12;
                VinylDiscViewKt.m707VinylDiscViewFU0evQE(str, z4, j, matchParentSize, coerceIn, artworkAnchor, composerImpl, i4 | (i5 & 896) | (i5 & 458752));
                composerImpl.end(true);
                composerImpl.end(false);
            }
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.visual.CoverArtViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    float f8 = f2;
                    ArtworkAnchor artworkAnchor2 = artworkAnchor;
                    ImageLoaders.m651CoverArtView2XFa4VY(str, f, softShadow, artworkShape, z, z2, j, color, f8, artworkAnchor2, (ComposerImpl) obj, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0094, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r45.rememberedValue(), java.lang.Integer.valueOf(r9)) == false) goto L21;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x051f  */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v24 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void DriveProgressBanner(int i, ComposerImpl composerImpl) {
        boolean z;
        ComposerImpl composerImpl2;
        RowScopeInstance rowScopeInstance;
        Modifier.Companion companion;
        Lock lock;
        boolean z2;
        String str;
        GoogleDriveManager googleDriveManager;
        boolean z3;
        Theme theme;
        Theme theme2;
        ?? r0;
        RecomposeScopeImpl endRestartGroup;
        ComposerImpl composerImpl3;
        ComposerImpl composerImpl4 = composerImpl;
        composerImpl4.startRestartGroup(713888257);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            composerImpl3 = composerImpl4;
        } else {
            GoogleDriveManager drive = App.getDrive();
            Theme theme3 = (Theme) composerImpl4.consume(SonoraThemeKt.LocalTheme);
            GoogleDriveManager.Activity activity = drive.getActivity();
            GoogleDriveManager.Activity activity2 = GoogleDriveManager.Activity.idle;
            Object obj = Composer$Companion.Empty;
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
            BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
            Lock lock2 = ColorKt.RectangleShape;
            Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
            if (activity == activity2) {
                composerImpl4.startReplaceGroup(1116298751);
                String str2 = (String) drive.notice$delegate.getValue();
                if (str2 != null) {
                    FillElement fillElement = SizeKt.FillWholeMaxWidth;
                    Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(fillElement, theme3.surfaceElevated, lock2);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, horizontal, composerImpl4, 0);
                    int i2 = composerImpl4.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl4, m34backgroundbw27NRU);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl.startReusableNode();
                    if (composerImpl4.inserting) {
                        composerImpl4.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
                    AnchoredGroupPath.m237setimpl(composerImpl4, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$12);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i2))) {
                        Scale$$ExternalSyntheticOutline0.m(i2, composerImpl4, i2, composeUiNode$Companion$SetModifier$13);
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetModifier;
                    AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier, composeUiNode$Companion$SetModifier$14);
                    float f = 8;
                    float f2 = 6;
                    Modifier m93paddingqDBjuR0 = OffsetKt.m93paddingqDBjuR0(fillElement, 16, f2, f, f2);
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, vertical, composerImpl4, 48);
                    int i3 = composerImpl4.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
                    Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl4, m93paddingqDBjuR0);
                    composerImpl.startReusableNode();
                    if (composerImpl4.inserting) {
                        composerImpl4.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl4, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$12);
                    if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i3))) {
                        Scale$$ExternalSyntheticOutline0.m(i3, composerImpl4, i3, composeUiNode$Companion$SetModifier$13);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier2, composeUiNode$Companion$SetModifier$14);
                    Dimension.m657SFIcon_UE9MAk(drive.getFailures().isEmpty() ? "checkmark.circle" : "exclamationmark.circle", null, 20, theme3.accent, null, composerImpl, 384, 18);
                    OffsetKt.Spacer(composerImpl4, SizeKt.m107width3ABfNKs(f));
                    TextKt.m227Text4IGK_g(str2, rowScopeInstance2.weight(companion2, 1.0f, true), theme3.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, system(13, null, false, composerImpl4, 6), composerImpl, 0, 0, 65528);
                    composerImpl2 = composerImpl;
                    OffsetKt.Spacer(composerImpl2, SizeKt.m107width3ABfNKs(f));
                    composerImpl2.startReplaceGroup(1127464978);
                    boolean changedInstance = composerImpl2.changedInstance(drive);
                    Object rememberedValue = composerImpl.rememberedValue();
                    if (changedInstance || rememberedValue == obj) {
                        rememberedValue = new GoogleDriveViewKt$$ExternalSyntheticLambda0(drive, 3);
                        composerImpl2.updateRememberedValue(rememberedValue);
                    }
                    composerImpl2.end(false);
                    DurationKt.PlainButton((Function0) rememberedValue, SizeKt.m103size3ABfNKs(companion2, 36), false, null, ThreadMap_jvmKt.rememberComposableLambda(1731370706, new DuplicatesViewKt$Ask$6$3(theme3, 4), composerImpl2), composerImpl, 24624, 12);
                    composerImpl2.end(true);
                    z = false;
                    BoxKt.Box(ImageKt.m34backgroundbw27NRU(SizeKt.m97height3ABfNKs(fillElement, (float) 0.5d), theme3.separator, lock2), composerImpl2, 0);
                    composerImpl2.end(true);
                } else {
                    z = false;
                    composerImpl2 = composerImpl4;
                }
                composerImpl2.end(z);
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup == null) {
                    endRestartGroup.block = new MainActivityKt$$ExternalSyntheticLambda0(i, 22);
                    return;
                }
                return;
            }
            composerImpl4.startReplaceGroup(1114309016);
            FillElement fillElement2 = SizeKt.FillWholeMaxWidth;
            Modifier m34backgroundbw27NRU2 = ImageKt.m34backgroundbw27NRU(fillElement2, theme3.surfaceElevated, lock2);
            Arrangement$Top$1 arrangement$Top$1 = Arrangement.Top;
            ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement$Top$1, horizontal, composerImpl4, 0);
            int i4 = composerImpl4.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl4, m34backgroundbw27NRU2);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl4.inserting) {
                composerImpl4.createNode(layoutNode$Companion$Constructor$12);
            } else {
                composerImpl.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15 = ComposeUiNode.Companion.SetMeasurePolicy;
            AnchoredGroupPath.m237setimpl(composerImpl4, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$15);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$16 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$16);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$17 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl4.inserting) {
                rowScopeInstance = rowScopeInstance2;
            } else {
                rowScopeInstance = rowScopeInstance2;
            }
            Scale$$ExternalSyntheticOutline0.m(i4, composerImpl4, i4, composeUiNode$Companion$SetModifier$17);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$18 = ComposeUiNode.Companion.SetModifier;
            AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier3, composeUiNode$Companion$SetModifier$18);
            Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(fillElement2, 16, 10);
            ColumnMeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(arrangement$Top$1, horizontal, composerImpl4, 0);
            int i5 = composerImpl4.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope4 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier4 = Actual_jvmKt.materializeModifier(composerImpl4, m91paddingVpY3zN4);
            composerImpl.startReusableNode();
            if (composerImpl4.inserting) {
                composerImpl4.createNode(layoutNode$Companion$Constructor$12);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl4, columnMeasurePolicy3, composeUiNode$Companion$SetModifier$15);
            AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope4, composeUiNode$Companion$SetModifier$16);
            if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i5))) {
                Scale$$ExternalSyntheticOutline0.m(i5, composerImpl4, i5, composeUiNode$Companion$SetModifier$17);
            }
            AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier4, composeUiNode$Companion$SetModifier$18);
            RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.Start, vertical, composerImpl4, 48);
            int i6 = composerImpl4.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope5 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier5 = Actual_jvmKt.materializeModifier(composerImpl4, companion2);
            composerImpl.startReusableNode();
            if (composerImpl4.inserting) {
                composerImpl4.createNode(layoutNode$Companion$Constructor$12);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl4, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$15);
            AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope5, composeUiNode$Companion$SetModifier$16);
            if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i6))) {
                Scale$$ExternalSyntheticOutline0.m(i6, composerImpl4, i6, composeUiNode$Companion$SetModifier$17);
            }
            AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier5, composeUiNode$Companion$SetModifier$18);
            composerImpl4.startReplaceGroup(1408537843);
            GoogleDriveManager.Activity activity3 = GoogleDriveManager.Activity.downloading;
            if (activity != activity3) {
                z2 = true;
                companion = companion2;
                lock = lock2;
                DurationKt.m735ThemedSpinnerFNF3uiM(null, true, 0L, composerImpl, 48, 5);
                OffsetKt.Spacer(composerImpl4, SizeKt.m107width3ABfNKs(8));
            } else {
                companion = companion2;
                lock = lock2;
                z2 = true;
            }
            composerImpl4.end(false);
            int ordinal = activity.ordinal();
            if (ordinal == 0) {
                str = "";
            } else if (ordinal == z2) {
                int intValue = drive.foundSoFar$delegate.getIntValue();
                if (intValue > 0) {
                    str = "Looking through folders… " + intValue + " song" + (intValue != z2 ? "s" : "") + " found";
                } else {
                    str = "Looking in Google Drive…";
                }
            } else if (ordinal == 2) {
                int roundToInt = MathKt.roundToInt(drive.getOverallFraction() * 100);
                int intValue2 = drive.finishedCount$delegate.getIntValue();
                ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = drive.totalCount$delegate;
                str = ErrorCode$EnumUnboxingLocalUtility.m("Downloading ", Math.min(intValue2, parcelableSnapshotMutableIntState.getIntValue()) + " of " + parcelableSnapshotMutableIntState.getIntValue() + " · " + roundToInt + "%");
            } else {
                if (ordinal != 3) {
                    throw new HttpException();
                }
                str = "Adding songs to your library…";
            }
            Modifier.Companion companion3 = companion;
            TextKt.m227Text4IGK_g(str, rowScopeInstance.weight(companion, 1.0f, z2), theme3.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, system(13, FontWeight.SemiBold, false, composerImpl4, 4), composerImpl, 0, 3120, 55288);
            composerImpl.startReplaceGroup(1408553230);
            if (activity == GoogleDriveManager.Activity.looking || activity == activity3) {
                OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(8));
                composerImpl.startReplaceGroup(1408560845);
                googleDriveManager = drive;
                boolean changedInstance2 = composerImpl.changedInstance(googleDriveManager);
                Object rememberedValue2 = composerImpl.rememberedValue();
                if (changedInstance2 || rememberedValue2 == obj) {
                    rememberedValue2 = new GoogleDriveViewKt$$ExternalSyntheticLambda0(googleDriveManager, 2);
                    composerImpl.updateRememberedValue(rememberedValue2);
                }
                z3 = false;
                composerImpl.end(false);
                theme = theme3;
                DurationKt.PlainButton((Function0) rememberedValue2, null, false, null, ThreadMap_jvmKt.rememberComposableLambda(-956127698, new DuplicatesViewKt$Ask$6$3(theme, 3), composerImpl), composerImpl, 24576, 14);
            } else {
                theme = theme3;
                googleDriveManager = drive;
                z3 = false;
            }
            composerImpl.end(z3);
            composerImpl.end(true);
            composerImpl.startReplaceGroup(1127420424);
            if (activity == activity3) {
                float f3 = 6;
                OffsetKt.Spacer(composerImpl, SizeKt.m97height3ABfNKs(companion3, f3));
                DurationKt.m733ThemedProgressBarEfRbmQ0(googleDriveManager.getOverallFraction(), null, 0.0f, 0L, composerImpl, 0);
                Collection values = googleDriveManager.getActiveJobs().values();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(values, 10));
                Iterator it = values.iterator();
                while (it.hasNext()) {
                    arrayList.add(((DriveJob) it.next()).name);
                }
                String str3 = (String) CollectionsKt.minOrNull(arrayList);
                if (str3 != null) {
                    OffsetKt.Spacer(composerImpl, SizeKt.m97height3ABfNKs(companion3, f3));
                    theme2 = theme;
                    r0 = z3;
                    TextKt.m227Text4IGK_g(str3, null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, system(11, null, z3, composerImpl, 6), composerImpl, 0, 3120, 55290);
                    ComposerImpl composerImpl5 = composerImpl;
                    composerImpl5.end(r0);
                    composerImpl5.end(true);
                    BoxKt.Box(ImageKt.m34backgroundbw27NRU(SizeKt.m97height3ABfNKs(SizeKt.FillWholeMaxWidth, (float) 0.5d), theme2.separator, lock), composerImpl5, r0);
                    composerImpl5.end(true);
                    composerImpl5.end(r0);
                    composerImpl3 = composerImpl5;
                }
            }
            theme2 = theme;
            r0 = z3;
            ComposerImpl composerImpl52 = composerImpl;
            composerImpl52.end(r0);
            composerImpl52.end(true);
            BoxKt.Box(ImageKt.m34backgroundbw27NRU(SizeKt.m97height3ABfNKs(SizeKt.FillWholeMaxWidth, (float) 0.5d), theme2.separator, lock), composerImpl52, r0);
            composerImpl52.end(true);
            composerImpl52.end(r0);
            composerImpl3 = composerImpl52;
        }
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void DriveSection(int i, ComposerImpl composerImpl) {
        composerImpl.startRestartGroup(-1710532723);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Navigator navigator = (Navigator) composerImpl.consume(NavigatorKt.LocalNavigator);
            composerImpl.startReplaceGroup(-66995738);
            boolean changedInstance = composerImpl.changedInstance(navigator);
            Object rememberedValue = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new NavigatorKt$$ExternalSyntheticLambda1(navigator, 11);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            ListsKt.m691NavigationRowCcamzx0("Google Drive", null, null, "icloud.and.arrow.down", null, 0L, false, null, (Function0) rememberedValue, composerImpl, 3078, 246);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new QueueViewKt$$ExternalSyntheticLambda0(i, 11);
        }
    }

    public static final void DuplicatesSection(int i, ComposerImpl composerImpl) {
        composerImpl.startRestartGroup(-1301772941);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Navigator navigator = (Navigator) composerImpl.consume(NavigatorKt.LocalNavigator);
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            MediaLibrary library = App.getLibrary();
            int size = library.getDuplicateQuestions().size();
            int size2 = library.getMergedGroups().size();
            SettingsText.DuplicateSummary duplicateSummary = size > 0 ? new SettingsText.DuplicateSummary(ErrorCode$EnumUnboxingLocalUtility.m(" to review", size), true) : size2 > 0 ? new SettingsText.DuplicateSummary(ErrorCode$EnumUnboxingLocalUtility.m(" merged", size2), false) : null;
            String str = duplicateSummary != null ? duplicateSummary.text : null;
            long j = (duplicateSummary == null || !duplicateSummary.needsAttention) ? theme.textSecondary : theme.accent;
            composerImpl.startReplaceGroup(117998236);
            boolean changedInstance = composerImpl.changedInstance(navigator);
            Object rememberedValue = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new NavigatorKt$$ExternalSyntheticLambda1(navigator, 12);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            ListsKt.m691NavigationRowCcamzx0("Duplicate Songs", null, null, "square.on.square", str, j, false, null, (Function0) rememberedValue, composerImpl, 3078, 198);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new QueueViewKt$$ExternalSyntheticLambda0(i, 13);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x01ea, code lost:
    
        if (r7 == r5) goto L49;
     */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.Object, java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void FolderBrowserView(FolderNode node, ComposerImpl composerImpl, int i) {
        int i2;
        Object obj;
        int i3 = 1;
        int i4 = 3;
        Intrinsics.checkNotNullParameter(node, "node");
        composerImpl.startRestartGroup(-1522808137);
        int i5 = 2;
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerImpl.changed(node) : composerImpl.changedInstance(node) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            MediaLibrary library = App.getLibrary();
            PlayerController player = App.getPlayer();
            Navigator navigator = (Navigator) composerImpl.consume(NavigatorKt.LocalNavigator);
            SongSelection rememberSongSelection = SongSelectionKt.rememberSongSelection(composerImpl);
            TrackActions rememberTrackActions = Lifecycles.rememberTrackActions(rememberSongSelection, composerImpl);
            composerImpl.startReplaceGroup(-899341941);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj2 = Composer$Companion.Empty;
            if (rememberedValue == obj2) {
                rememberedValue = AnchoredGroupPath.mutableStateOf(null, NeverEqualPolicy.INSTANCE$3);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            MutableState mutableState = (MutableState) rememberedValue;
            composerImpl.end(false);
            Object roots = library.getRoots();
            boolean isScanning = library.isScanning();
            composerImpl.startReplaceGroup(-899332688);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (rememberedValue2 == obj2) {
                rememberedValue2 = AnchoredGroupPath.derivedStateOf(new BrowseViewsKt$$ExternalSyntheticLambda7(library, i4));
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            int intValue = ((Number) ((State) rememberedValue2).getValue()).intValue();
            composerImpl.startReplaceGroup(-899330001);
            Object id = node.id;
            boolean changed = composerImpl.changed(id) | composerImpl.changed(roots) | composerImpl.changed(intValue) | composerImpl.changed(isScanning);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changed || rememberedValue3 == obj2) {
                List list = FolderTrees.roots;
                Intrinsics.checkNotNullParameter(id, "id");
                FolderTrees.refresh();
                Object pair = new Pair((FolderNode) FolderTrees.index.get(id), Integer.valueOf(FolderTrees.generation));
                composerImpl.updateRememberedValue(pair);
                rememberedValue3 = pair;
            }
            Pair pair2 = (Pair) rememberedValue3;
            composerImpl.end(false);
            FolderNode folderNode = (FolderNode) pair2.first;
            int intValue2 = ((Number) pair2.second).intValue();
            if (folderNode == null) {
                folderNode = node;
            }
            composerImpl.startReplaceGroup(-899319825);
            boolean changed2 = composerImpl.changed(id) | composerImpl.changed(intValue2);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (changed2 || rememberedValue4 == obj2) {
                rememberedValue4 = AnchoredGroupPath.derivedStateOf(new MenusKt$$ExternalSyntheticLambda0(library, i5, folderNode));
                composerImpl.updateRememberedValue(rememberedValue4);
            }
            State state = (State) rememberedValue4;
            composerImpl.end(false);
            composerImpl.startReplaceGroup(-899304619);
            boolean changed3 = composerImpl.changed(state);
            Object rememberedValue5 = composerImpl.rememberedValue();
            if (changed3 || rememberedValue5 == obj2) {
                rememberedValue5 = new BrowseViewsKt$$ExternalSyntheticLambda4(state, i3);
                composerImpl.updateRememberedValue(rememberedValue5);
            }
            composerImpl.end(false);
            boolean z = !((List) state.getValue()).isEmpty();
            ComposableLambdaImpl rememberComposableLambda = ThreadMap_jvmKt.rememberComposableLambda(-2071070113, new ListsKt$ThemedRow$1(player, 3, folderNode), composerImpl);
            ComposableLambdaImpl rememberComposableLambda2 = ThreadMap_jvmKt.rememberComposableLambda(2022502864, new BrowseViewsKt$FolderBrowserView$4(intValue2, mutableState, state, player, folderNode, library, rememberTrackActions, navigator), composerImpl);
            String str = folderNode.name;
            int i6 = 0;
            SongSelectionKt.SelectableScaffold(str, rememberSongSelection, (Function0) rememberedValue5, str, false, z, null, rememberComposableLambda, null, rememberComposableLambda2, composerImpl, 817889280, 336);
            FolderRoot folderRoot = (FolderRoot) mutableState.getValue();
            composerImpl.startReplaceGroup(-899226120);
            if (folderRoot != null) {
                String m = Scale$$ExternalSyntheticOutline0.m(new StringBuilder("Remove “"), folderRoot.displayName, "” from Sonora?");
                ButtonRole buttonRole = ButtonRole.destructive;
                composerImpl.startReplaceGroup(438545028);
                boolean changedInstance = composerImpl.changedInstance(library) | composerImpl.changed(folderRoot) | composerImpl.changedInstance(player);
                Object rememberedValue6 = composerImpl.rememberedValue();
                if (changedInstance) {
                    obj = obj2;
                } else {
                    obj = obj2;
                }
                rememberedValue6 = new BrowseViewsKt$$ExternalSyntheticLambda12(library, folderRoot, player, i6);
                composerImpl.updateRememberedValue(rememberedValue6);
                composerImpl.end(false);
                List listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new AlertButton[]{new AlertButton("Remove Folder", buttonRole, (Function0) rememberedValue6, 4), new AlertButton("Cancel", ButtonRole.cancel, null, 12)});
                composerImpl.startReplaceGroup(438551669);
                Object rememberedValue7 = composerImpl.rememberedValue();
                if (rememberedValue7 == obj) {
                    rememberedValue7 = new ListsKt$$ExternalSyntheticLambda14(mutableState, 1);
                    composerImpl.updateRememberedValue(rememberedValue7);
                }
                composerImpl.end(false);
                DialogsKt.ThemedConfirmationDialog(m, "Your music files stay where they are. You can add the folder again from Settings.", listOf, (Function0) rememberedValue7, composerImpl, 3120);
            }
            composerImpl.end(false);
            Lifecycles.TrackActionsHost(rememberTrackActions, composerImpl, 0);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MainActivity$$ExternalSyntheticLambda1(i, 2, node);
        }
    }

    public static final void FoldersSection(boolean z, Function0 function0, Function0 function02, Function1 function1, ComposerImpl composerImpl, int i) {
        composerImpl.startRestartGroup(1896805657);
        int i2 = 2;
        int i3 = (i & 6) == 0 ? (composerImpl.changed(z) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= composerImpl.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerImpl.changedInstance(function02) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerImpl.changedInstance(function1) ? 2048 : 1024;
        }
        int i4 = i3;
        if ((i4 & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            MediaLibrary library = App.getLibrary();
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            composerImpl.startReplaceGroup(1425347461);
            for (FolderRoot folderRoot : library.getRoots()) {
                composerImpl.startMovableGroup(1425348633, folderRoot.id);
                composerImpl.startReplaceGroup(1425348847);
                int i5 = folderRoot.trackCount;
                boolean changed = composerImpl.changed(i5);
                long j = folderRoot.dateAdded;
                boolean changed2 = changed | composerImpl.changed(j);
                Object rememberedValue = composerImpl.rememberedValue();
                Object obj = Composer$Companion.Empty;
                if (changed2 || rememberedValue == obj) {
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullParameter(locale, "locale");
                    rememberedValue = i5 + " tracks · added " + DateFormat.getDateInstance(i2, locale).format(new Date(j));
                    composerImpl.updateRememberedValue(rememberedValue);
                }
                String str = (String) rememberedValue;
                composerImpl.end(false);
                composerImpl.startReplaceGroup(1425359515);
                boolean changed3 = ((i4 & 7168) == 2048) | composerImpl.changed(folderRoot);
                Object rememberedValue2 = composerImpl.rememberedValue();
                if (changed3 || rememberedValue2 == obj) {
                    rememberedValue2 = new SettingsEntryKt$$ExternalSyntheticLambda50(function1, folderRoot, 0);
                    composerImpl.updateRememberedValue(rememberedValue2);
                }
                composerImpl.end(false);
                DurationKt.m731SwipeToDeleteRowcd68TDI((Function0) rememberedValue2, null, false, "Remove", null, theme.surface, ThreadMap_jvmKt.rememberComposableLambda(908214009, new BrowseViewsKt$AlbumsView$3(folderRoot, str, function1, library, 6), composerImpl), composerImpl, 1575936, 22);
                composerImpl.end(false);
                i2 = i2;
                theme = theme;
                i4 = i4;
            }
            Theme theme2 = theme;
            int i6 = i4;
            composerImpl.end(false);
            composerImpl.startReplaceGroup(1425388242);
            if (library.isScanning()) {
                ScanProgressRow(0, composerImpl);
            }
            composerImpl.end(false);
            ListsKt.ButtonRow("Add Folder…", null, "folder.badge.plus", null, false, false, null, function0, composerImpl, ((i6 << 18) & 29360128) | 390, 122);
            ListsKt.m695ThemedRowRioW2k("All files access", null, null, "folder", 0L, 0L, z ? "Allowed" : "Not allowed", z ? theme2.textSecondary : Contexts.getOrange(theme2), true, false, function02, null, null, null, null, composerImpl, 100666374, (i6 >> 6) & 14, 31286);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DspPartsKt$$ExternalSyntheticLambda8(z, function0, function02, function1, i, 6);
        }
    }

    public static final void GenresView(int i, ComposerImpl composerImpl) {
        composerImpl.startRestartGroup(-1474270023);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            MediaLibrary library = App.getLibrary();
            Navigator navigator = (Navigator) composerImpl.consume(NavigatorKt.LocalNavigator);
            composerImpl.startReplaceGroup(110660782);
            Object rememberedValue = composerImpl.rememberedValue();
            if (rememberedValue == Composer$Companion.Empty) {
                rememberedValue = AnchoredGroupPath.derivedStateOf(new BrowseViewsKt$$ExternalSyntheticLambda7(library, 0));
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            Bitmaps.m661ThemedScaffoldFItCLgY("Genres", null, false, null, null, null, null, null, 0L, ThreadMap_jvmKt.rememberComposableLambda(368227771, new BrowseViewsKt$GenresView$1(0, (State) rememberedValue, navigator), composerImpl), composerImpl, 805306374, 510);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MainActivityKt$$ExternalSyntheticLambda0(i, 5);
        }
    }

    public static final void GoogleDriveScreen(int i, ComposerImpl composerImpl) {
        Object obj;
        boolean z;
        Function0 function0;
        composerImpl.startRestartGroup(-832638713);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            GoogleDriveManager drive = App.getDrive();
            Navigator navigator = (Navigator) composerImpl.consume(NavigatorKt.LocalNavigator);
            composerImpl.startReplaceGroup(12911481);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj2 = Composer$Companion.Empty;
            NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
            if (rememberedValue == obj2) {
                rememberedValue = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, neverEqualPolicy);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            MutableState mutableState = (MutableState) rememberedValue;
            Object m = ErrorCode$EnumUnboxingLocalUtility.m(12913561, composerImpl, false);
            if (m == obj2) {
                m = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, neverEqualPolicy);
                composerImpl.updateRememberedValue(m);
            }
            MutableState mutableState2 = (MutableState) m;
            composerImpl.end(false);
            GoogleDriveAuth googleDriveAuth = drive.signIn;
            if (googleDriveAuth == null) {
                googleDriveAuth = null;
            }
            composerImpl.startReplaceGroup(12920144);
            if (googleDriveAuth != null) {
                Dimension.DriveAuthHost(googleDriveAuth, composerImpl, 0);
            }
            composerImpl.end(false);
            Unit unit = Unit.INSTANCE;
            composerImpl.startReplaceGroup(12922048);
            boolean changedInstance = composerImpl.changedInstance(drive);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue2 == obj2) {
                rememberedValue2 = new GoogleDriveViewKt$GoogleDriveScreen$2$1(drive, null);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            AnchoredGroupPath.LaunchedEffect(composerImpl, unit, (Function2) rememberedValue2);
            composerImpl.startReplaceGroup(12933612);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (rememberedValue3 == obj2) {
                rememberedValue3 = AnchoredGroupPath.derivedStateOf(new GoogleDriveViewKt$$ExternalSyntheticLambda0(drive, 0));
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            composerImpl.end(false);
            Bitmaps.m661ThemedScaffoldFItCLgY("Google Drive", null, false, null, null, null, null, ComposableSingletons$GoogleDriveViewKt.f31lambda1, 0L, ThreadMap_jvmKt.rememberComposableLambda(-25993335, new BrowseViewsKt$LinkRow$1(drive, navigator, (State) rememberedValue3, mutableState2, mutableState, 2), composerImpl), composerImpl, 817889286, 382);
            composerImpl.startReplaceGroup(13087425);
            boolean booleanValue = ((Boolean) mutableState.getValue()).booleanValue();
            ButtonRole buttonRole = ButtonRole.cancel;
            ButtonRole buttonRole2 = ButtonRole.destructive;
            if (booleanValue) {
                composerImpl.startReplaceGroup(13100386);
                boolean changedInstance2 = composerImpl.changedInstance(drive);
                Object rememberedValue4 = composerImpl.rememberedValue();
                obj = obj2;
                if (changedInstance2 || rememberedValue4 == obj) {
                    rememberedValue4 = new GoogleDriveViewKt$$ExternalSyntheticLambda0(drive, 5);
                    composerImpl.updateRememberedValue(rememberedValue4);
                }
                z = false;
                composerImpl.end(false);
                function0 = null;
                List listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new AlertButton[]{new AlertButton("Disconnect", buttonRole2, (Function0) rememberedValue4, 4), new AlertButton("Cancel", buttonRole, null, 12)});
                composerImpl.startReplaceGroup(13105140);
                Object rememberedValue5 = composerImpl.rememberedValue();
                if (rememberedValue5 == obj) {
                    rememberedValue5 = new MenusKt$$ExternalSyntheticLambda4(mutableState, 5);
                    composerImpl.updateRememberedValue(rememberedValue5);
                }
                composerImpl.end(false);
                DialogsKt.ThemedConfirmationDialog("Disconnect Google Drive?", "Sonora will forget this Google account. Music you already downloaded stays on your phone and keeps playing.", listOf, (Function0) rememberedValue5, composerImpl, 3126);
            } else {
                obj = obj2;
                z = false;
                function0 = null;
            }
            composerImpl.end(z);
            if (((Boolean) mutableState2.getValue()).booleanValue()) {
                composerImpl.startReplaceGroup(13119370);
                boolean changedInstance3 = composerImpl.changedInstance(drive);
                Object rememberedValue6 = composerImpl.rememberedValue();
                if (changedInstance3 || rememberedValue6 == obj) {
                    rememberedValue6 = new GoogleDriveViewKt$$ExternalSyntheticLambda0(drive, 6);
                    composerImpl.updateRememberedValue(rememberedValue6);
                }
                composerImpl.end(z);
                List listOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new AlertButton[]{new AlertButton("Remove Music", buttonRole2, (Function0) rememberedValue6, 4), new AlertButton("Cancel", buttonRole, function0, 12)});
                composerImpl.startReplaceGroup(13124373);
                Object rememberedValue7 = composerImpl.rememberedValue();
                if (rememberedValue7 == obj) {
                    rememberedValue7 = new MenusKt$$ExternalSyntheticLambda4(mutableState2, 6);
                    composerImpl.updateRememberedValue(rememberedValue7);
                }
                composerImpl.end(z);
                DialogsKt.ThemedConfirmationDialog("Remove downloaded Drive music?", "This deletes the songs Sonora downloaded from Google Drive and frees the space. Nothing in your Drive is touched, and you can download them again any time.", listOf2, (Function0) rememberedValue7, composerImpl, 3126);
            }
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MainActivityKt$$ExternalSyntheticLambda0(i, 23);
        }
    }

    public static final void LibrarySection(int i, ComposerImpl composerImpl) {
        composerImpl.startRestartGroup(506107772);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            AppSettings settings = App.getSettings();
            MediaLibrary library = App.getLibrary();
            KProperty[] kPropertyArr = AppSettings.$$delegatedProperties;
            boolean booleanValue = ((Boolean) settings.parseCueSheets$delegate.getValue(kPropertyArr[76])).booleanValue();
            composerImpl.startReplaceGroup(1454459283);
            boolean changedInstance = composerImpl.changedInstance(settings);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (changedInstance || rememberedValue == obj) {
                rememberedValue = new QueueViewKt$$ExternalSyntheticLambda11(settings, 23);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            ListsKt.ToggleRow("Parse .cue sheets", booleanValue, (Function1) rememberedValue, null, null, null, false, composerImpl, 6, 120);
            boolean booleanValue2 = ((Boolean) settings.importM3U$delegate.getValue(kPropertyArr[77])).booleanValue();
            composerImpl.startReplaceGroup(1454462254);
            boolean changedInstance2 = composerImpl.changedInstance(settings);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changedInstance2 || rememberedValue2 == obj) {
                rememberedValue2 = new QueueViewKt$$ExternalSyntheticLambda11(settings, 24);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            ListsKt.ToggleRow("Import .m3u playlists", booleanValue2, (Function1) rememberedValue2, null, null, null, false, composerImpl, 6, 120);
            double doubleValue = ((Number) settings.minimumTrackSeconds$delegate.getValue(kPropertyArr[81])).doubleValue();
            composerImpl.startReplaceGroup(1454465560);
            boolean changedInstance3 = composerImpl.changedInstance(settings);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changedInstance3 || rememberedValue3 == obj) {
                rememberedValue3 = new QueueViewKt$$ExternalSyntheticLambda11(settings, 25);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            Function1 function1 = (Function1) rememberedValue3;
            composerImpl.end(false);
            ClosedDoubleRange closedDoubleRange = new ClosedDoubleRange(0.0d, 60.0d);
            SettingsText settingsText = SettingsText.INSTANCE;
            composerImpl.startReplaceGroup(1454468270);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (rememberedValue4 == obj) {
                rememberedValue4 = new JobKt__JobKt$invokeOnCompletion$1(1, settingsText, SettingsText.class, "shortestTrack", "shortestTrack(D)Ljava/lang/String;", 0, 20);
                composerImpl.updateRememberedValue(rememberedValue4);
            }
            composerImpl.end(false);
            ListsKt.SliderRow("Ignore tracks shorter than", doubleValue, function1, closedDoubleRange, null, 1.0d, false, (Function1) ((FunctionReferenceImpl) rememberedValue4), null, composerImpl, 196614);
            boolean z = (library.getRoots().isEmpty() || library.isScanning()) ? false : true;
            composerImpl.startReplaceGroup(1454473611);
            boolean changedInstance4 = composerImpl.changedInstance(library);
            Object rememberedValue5 = composerImpl.rememberedValue();
            if (changedInstance4 || rememberedValue5 == obj) {
                rememberedValue5 = new BrowseViewsKt$$ExternalSyntheticLambda7(library, 16);
                composerImpl.updateRememberedValue(rememberedValue5);
            }
            composerImpl.end(false);
            ListsKt.ButtonRow("Rescan All Folders", null, "arrow.clockwise", null, z, false, null, (Function0) rememberedValue5, composerImpl, 390, 106);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new QueueViewKt$$ExternalSyntheticLambda0(i, 19);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void LinkRow(final String title, final String str, final Function0 onClick, Modifier modifier, Number number, Function1 function1, final ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        Number number2;
        int i5;
        final Function1 function12;
        int i6;
        final Modifier modifier3;
        final Number number3;
        RecomposeScopeImpl endRestartGroup;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        composerImpl.startRestartGroup(-2023042882);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(title) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerImpl.changedInstance(onClick) ? 256 : 128;
        }
        int i7 = i2 & 8;
        if (i7 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            modifier2 = modifier;
            i3 |= composerImpl.changed(modifier2) ? 2048 : 1024;
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                number2 = number;
                i3 |= composerImpl.changedInstance(number2) ? 16384 : 8192;
                i5 = i2 & 32;
                if (i5 != 0) {
                    i3 |= 196608;
                } else if ((196608 & i) == 0) {
                    function12 = function1;
                    i3 |= composerImpl.changedInstance(function12) ? 131072 : 65536;
                    if ((i & 1572864) == 0) {
                        i3 |= composerImpl.changedInstance(composableLambdaImpl) ? 1048576 : 524288;
                    }
                    i6 = i3;
                    if ((599187 & i6) == 599186 || !composerImpl.getSkipping()) {
                        Modifier modifier4 = i7 == 0 ? Modifier.Companion.$$INSTANCE : modifier2;
                        Number valueOf = i4 == 0 ? Double.valueOf(11.5d) : number2;
                        Function1 function13 = i5 == 0 ? null : function12;
                        ListsKt.ThemedRow(modifier4, false, onClick, null, function13, null, ThreadMap_jvmKt.rememberComposableLambda(-646612360, new BrowseViewsKt$LinkRow$1(composableLambdaImpl, (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme), title, str, valueOf, 0), composerImpl), composerImpl, ((i6 >> 9) & 14) | 1572864 | (i6 & 896) | ((i6 >> 3) & 57344), 42);
                        modifier3 = modifier4;
                        number3 = valueOf;
                        function12 = function13;
                    } else {
                        composerImpl.skipToGroupEnd();
                        number3 = number2;
                        modifier3 = modifier2;
                    }
                    endRestartGroup = composerImpl.endRestartGroup();
                    if (endRestartGroup == null) {
                        endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.browse.BrowseViewsKt$$ExternalSyntheticLambda34
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                                ComposableLambdaImpl composableLambdaImpl2 = composableLambdaImpl;
                                ImageLoaders.LinkRow(title, str, onClick, modifier3, number3, function12, composableLambdaImpl2, (ComposerImpl) obj, updateChangedFlags, i2);
                                return Unit.INSTANCE;
                            }
                        };
                        return;
                    }
                    return;
                }
                function12 = function1;
                if ((i & 1572864) == 0) {
                }
                i6 = i3;
                if ((599187 & i6) == 599186) {
                }
                if (i7 == 0) {
                }
                if (i4 == 0) {
                }
                if (i5 == 0) {
                }
                ListsKt.ThemedRow(modifier4, false, onClick, null, function13, null, ThreadMap_jvmKt.rememberComposableLambda(-646612360, new BrowseViewsKt$LinkRow$1(composableLambdaImpl, (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme), title, str, valueOf, 0), composerImpl), composerImpl, ((i6 >> 9) & 14) | 1572864 | (i6 & 896) | ((i6 >> 3) & 57344), 42);
                modifier3 = modifier4;
                number3 = valueOf;
                function12 = function13;
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            number2 = number;
            i5 = i2 & 32;
            if (i5 != 0) {
            }
            function12 = function1;
            if ((i & 1572864) == 0) {
            }
            i6 = i3;
            if ((599187 & i6) == 599186) {
            }
            if (i7 == 0) {
            }
            if (i4 == 0) {
            }
            if (i5 == 0) {
            }
            ListsKt.ThemedRow(modifier4, false, onClick, null, function13, null, ThreadMap_jvmKt.rememberComposableLambda(-646612360, new BrowseViewsKt$LinkRow$1(composableLambdaImpl, (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme), title, str, valueOf, 0), composerImpl), composerImpl, ((i6 >> 9) & 14) | 1572864 | (i6 & 896) | ((i6 >> 3) & 57344), 42);
            modifier3 = modifier4;
            number3 = valueOf;
            function12 = function13;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        number2 = number;
        i5 = i2 & 32;
        if (i5 != 0) {
        }
        function12 = function1;
        if ((i & 1572864) == 0) {
        }
        i6 = i3;
        if ((599187 & i6) == 599186) {
        }
        if (i7 == 0) {
        }
        if (i4 == 0) {
        }
        if (i5 == 0) {
        }
        ListsKt.ThemedRow(modifier4, false, onClick, null, function13, null, ThreadMap_jvmKt.rememberComposableLambda(-646612360, new BrowseViewsKt$LinkRow$1(composableLambdaImpl, (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme), title, str, valueOf, 0), composerImpl), composerImpl, ((i6 >> 9) & 14) | 1572864 | (i6 & 896) | ((i6 >> 3) & 57344), 42);
        modifier3 = modifier4;
        number3 = valueOf;
        function12 = function13;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void PlaybackSection(int i, ComposerImpl composerImpl) {
        boolean z;
        Object obj;
        composerImpl.startRestartGroup(1234482304);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            AppSettings settings = App.getSettings();
            KProperty[] kPropertyArr = AppSettings.$$delegatedProperties;
            boolean booleanValue = ((Boolean) settings.gaplessEnabled$delegate.getValue(kPropertyArr[0])).booleanValue();
            composerImpl.startReplaceGroup(-1306409471);
            boolean changedInstance = composerImpl.changedInstance(settings);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj2 = Composer$Companion.Empty;
            if (changedInstance || rememberedValue == obj2) {
                rememberedValue = new QueueViewKt$$ExternalSyntheticLambda11(settings, 12);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            ListsKt.ToggleRow("Gapless playback", booleanValue, (Function1) rememberedValue, null, null, null, false, composerImpl, 6, 120);
            boolean crossfadeEnabled = settings.getCrossfadeEnabled();
            composerImpl.startReplaceGroup(-1306406653);
            boolean changedInstance2 = composerImpl.changedInstance(settings);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changedInstance2 || rememberedValue2 == obj2) {
                rememberedValue2 = new QueueViewKt$$ExternalSyntheticLambda11(settings, 14);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            ListsKt.ToggleRow("Crossfade", crossfadeEnabled, (Function1) rememberedValue2, null, null, null, false, composerImpl, 6, 120);
            composerImpl.startReplaceGroup(-1306405039);
            boolean crossfadeEnabled2 = settings.getCrossfadeEnabled();
            SettingsText settingsText = SettingsText.INSTANCE;
            if (crossfadeEnabled2) {
                double doubleValue = ((Number) settings.crossfadeSeconds$delegate.getValue(kPropertyArr[2])).doubleValue();
                composerImpl.startReplaceGroup(-1306402237);
                boolean changedInstance3 = composerImpl.changedInstance(settings);
                Object rememberedValue3 = composerImpl.rememberedValue();
                if (changedInstance3 || rememberedValue3 == obj2) {
                    rememberedValue3 = new QueueViewKt$$ExternalSyntheticLambda11(settings, 15);
                    composerImpl.updateRememberedValue(rememberedValue3);
                }
                Function1 function1 = (Function1) rememberedValue3;
                composerImpl.end(false);
                ClosedDoubleRange closedDoubleRange = new ClosedDoubleRange(1.0d, 12.0d);
                composerImpl.startReplaceGroup(-1306399490);
                Object rememberedValue4 = composerImpl.rememberedValue();
                if (rememberedValue4 == obj2) {
                    Object jobKt__JobKt$invokeOnCompletion$1 = new JobKt__JobKt$invokeOnCompletion$1(1, settingsText, SettingsText.class, "crossfadeLength", "crossfadeLength(D)Ljava/lang/String;", 0, 23);
                    composerImpl.updateRememberedValue(jobKt__JobKt$invokeOnCompletion$1);
                    rememberedValue4 = jobKt__JobKt$invokeOnCompletion$1;
                }
                composerImpl.end(false);
                z = false;
                ListsKt.SliderRow("Crossfade length", doubleValue, function1, closedDoubleRange, null, 0.5d, false, (Function1) ((FunctionReferenceImpl) rememberedValue4), null, composerImpl, 196614);
                boolean crossfadeOnManualSkipOnly = settings.getCrossfadeOnManualSkipOnly();
                composerImpl.startReplaceGroup(-1306395188);
                boolean changedInstance4 = composerImpl.changedInstance(settings);
                Object rememberedValue5 = composerImpl.rememberedValue();
                obj = obj2;
                if (changedInstance4 || rememberedValue5 == obj) {
                    rememberedValue5 = new QueueViewKt$$ExternalSyntheticLambda11(settings, 16);
                    composerImpl.updateRememberedValue(rememberedValue5);
                }
                composerImpl.end(false);
                ListsKt.ToggleRow("Only when skipping manually", crossfadeOnManualSkipOnly, (Function1) rememberedValue5, null, null, null, false, composerImpl, 6, 120);
            } else {
                z = false;
                obj = obj2;
            }
            composerImpl.end(z);
            boolean booleanValue2 = ((Boolean) settings.fadeOnPauseResume$delegate.getValue(kPropertyArr[4])).booleanValue();
            composerImpl.startReplaceGroup(-1306391324);
            boolean changedInstance5 = composerImpl.changedInstance(settings);
            Object rememberedValue6 = composerImpl.rememberedValue();
            if (changedInstance5 || rememberedValue6 == obj) {
                rememberedValue6 = new QueueViewKt$$ExternalSyntheticLambda11(settings, 17);
                composerImpl.updateRememberedValue(rememberedValue6);
            }
            composerImpl.end(z);
            ListsKt.ToggleRow("Fade on pause and resume", booleanValue2, (Function1) rememberedValue6, null, null, null, false, composerImpl, 6, 120);
            boolean pauseOnDisconnect = settings.getPauseOnDisconnect();
            composerImpl.startReplaceGroup(-1306387644);
            boolean changedInstance6 = composerImpl.changedInstance(settings);
            Object rememberedValue7 = composerImpl.rememberedValue();
            if (changedInstance6 || rememberedValue7 == obj) {
                rememberedValue7 = new QueueViewKt$$ExternalSyntheticLambda11(settings, 18);
                composerImpl.updateRememberedValue(rememberedValue7);
            }
            composerImpl.end(z);
            ListsKt.ToggleRow("Pause when headphones disconnect", pauseOnDisconnect, (Function1) rememberedValue7, null, null, null, false, composerImpl, 6, 120);
            boolean booleanValue3 = ((Boolean) settings.resumeOnHeadphones$delegate.getValue(kPropertyArr[6])).booleanValue();
            composerImpl.startReplaceGroup(-1306383995);
            boolean changedInstance7 = composerImpl.changedInstance(settings);
            Object rememberedValue8 = composerImpl.rememberedValue();
            if (changedInstance7 || rememberedValue8 == obj) {
                rememberedValue8 = new QueueViewKt$$ExternalSyntheticLambda11(settings, 19);
                composerImpl.updateRememberedValue(rememberedValue8);
            }
            composerImpl.end(z);
            ListsKt.ToggleRow("Resume when headphones connect", booleanValue3, (Function1) rememberedValue8, null, null, null, false, composerImpl, 6, 120);
            boolean booleanValue4 = ((Boolean) settings.resumeOnLaunch$delegate.getValue(kPropertyArr[12])).booleanValue();
            composerImpl.startReplaceGroup(-1306380511);
            boolean changedInstance8 = composerImpl.changedInstance(settings);
            Object rememberedValue9 = composerImpl.rememberedValue();
            if (changedInstance8 || rememberedValue9 == obj) {
                rememberedValue9 = new QueueViewKt$$ExternalSyntheticLambda11(settings, 20);
                composerImpl.updateRememberedValue(rememberedValue9);
            }
            composerImpl.end(z);
            ListsKt.ToggleRow("Restore last track on launch", booleanValue4, (Function1) rememberedValue9, null, null, null, false, composerImpl, 6, 120);
            boolean booleanValue5 = ((Boolean) settings.lockScreenSkipButtons$delegate.getValue(kPropertyArr[13])).booleanValue();
            composerImpl.startReplaceGroup(-1306376216);
            boolean changedInstance9 = composerImpl.changedInstance(settings);
            Object rememberedValue10 = composerImpl.rememberedValue();
            if (changedInstance9 || rememberedValue10 == obj) {
                rememberedValue10 = new QueueViewKt$$ExternalSyntheticLambda11(settings, 21);
                composerImpl.updateRememberedValue(rememberedValue10);
            }
            composerImpl.end(z);
            ListsKt.ToggleRow("Lock screen skips seconds, not songs", booleanValue5, (Function1) rememberedValue10, null, null, null, false, composerImpl, 6, 120);
            double seekStepSeconds = settings.getSeekStepSeconds();
            composerImpl.startReplaceGroup(-1306373214);
            boolean changedInstance10 = composerImpl.changedInstance(settings);
            Object rememberedValue11 = composerImpl.rememberedValue();
            if (changedInstance10 || rememberedValue11 == obj) {
                rememberedValue11 = new QueueViewKt$$ExternalSyntheticLambda11(settings, 22);
                composerImpl.updateRememberedValue(rememberedValue11);
            }
            Function1 function12 = (Function1) rememberedValue11;
            composerImpl.end(z);
            ClosedDoubleRange closedDoubleRange2 = new ClosedDoubleRange(5.0d, 60.0d);
            composerImpl.startReplaceGroup(-1306370629);
            Object rememberedValue12 = composerImpl.rememberedValue();
            if (rememberedValue12 == obj) {
                Object jobKt__JobKt$invokeOnCompletion$12 = new JobKt__JobKt$invokeOnCompletion$1(1, settingsText, SettingsText.class, "wholeSeconds", "wholeSeconds(D)Ljava/lang/String;", 0, 21);
                composerImpl.updateRememberedValue(jobKt__JobKt$invokeOnCompletion$12);
                rememberedValue12 = jobKt__JobKt$invokeOnCompletion$12;
            }
            composerImpl.end(false);
            Object obj3 = obj;
            ListsKt.SliderRow("Skip step", seekStepSeconds, function12, closedDoubleRange2, null, 5.0d, false, (Function1) ((FunctionReferenceImpl) rememberedValue12), null, composerImpl, 196614);
            double rewindOnPrevSeconds = settings.getRewindOnPrevSeconds();
            composerImpl.startReplaceGroup(-1306367258);
            boolean changedInstance11 = composerImpl.changedInstance(settings);
            Object rememberedValue13 = composerImpl.rememberedValue();
            if (changedInstance11 || rememberedValue13 == obj3) {
                rememberedValue13 = new QueueViewKt$$ExternalSyntheticLambda11(settings, 13);
                composerImpl.updateRememberedValue(rememberedValue13);
            }
            Function1 function13 = (Function1) rememberedValue13;
            composerImpl.end(false);
            ClosedDoubleRange closedDoubleRange3 = new ClosedDoubleRange(0.0d, 20.0d);
            composerImpl.startReplaceGroup(-1306364540);
            Object rememberedValue14 = composerImpl.rememberedValue();
            if (rememberedValue14 == obj3) {
                rememberedValue14 = new JobKt__JobKt$invokeOnCompletion$1(1, settingsText, SettingsText.class, "previousRestartsAfter", "previousRestartsAfter(D)Ljava/lang/String;", 0, 22);
                composerImpl.updateRememberedValue(rememberedValue14);
            }
            composerImpl.end(false);
            ListsKt.SliderRow("Previous restarts track after", rewindOnPrevSeconds, function13, closedDoubleRange3, null, 1.0d, false, (Function1) ((FunctionReferenceImpl) rememberedValue14), null, composerImpl, 196614);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new QueueViewKt$$ExternalSyntheticLambda0(i, 18);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0151, code lost:
    
        if (r5 == r4) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void PlaylistsView(int i, ComposerImpl composerImpl) {
        MediaLibrary mediaLibrary;
        ComposerImpl composerImpl2;
        Object obj;
        Object obj2;
        composerImpl.startRestartGroup(-915898258);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            MediaLibrary library = App.getLibrary();
            Navigator navigator = (Navigator) composerImpl.consume(NavigatorKt.LocalNavigator);
            composerImpl.startReplaceGroup(-1319299802);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj3 = Composer$Companion.Empty;
            NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
            if (rememberedValue == obj3) {
                rememberedValue = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, neverEqualPolicy);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            MutableState mutableState = (MutableState) rememberedValue;
            Object m = ErrorCode$EnumUnboxingLocalUtility.m(-1319297776, composerImpl, false);
            if (m == obj3) {
                m = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
                composerImpl.updateRememberedValue(m);
            }
            MutableState mutableState2 = (MutableState) m;
            Object m2 = ErrorCode$EnumUnboxingLocalUtility.m(-1319295650, composerImpl, false);
            if (m2 == obj3) {
                m2 = AnchoredGroupPath.derivedStateOf(new BrowseViewsKt$$ExternalSyntheticLambda7(library, 2));
                composerImpl.updateRememberedValue(m2);
            }
            composerImpl.end(false);
            Bitmaps.m661ThemedScaffoldFItCLgY("Playlists", null, false, null, null, null, ThreadMap_jvmKt.rememberComposableLambda(978823802, new QueueViewKt$QueueTab$1(mutableState, 4), composerImpl), null, 0L, ThreadMap_jvmKt.rememberComposableLambda(-746160084, new BrowseViewsKt$LinkRow$1(library, navigator, (State) m2, mutableState, mutableState2, 1), composerImpl), composerImpl, 806879238, 446);
            composerImpl.startReplaceGroup(-1319227519);
            if (((Boolean) mutableState.getValue()).booleanValue()) {
                composerImpl.startReplaceGroup(-1319222256);
                boolean changedInstance = composerImpl.changedInstance(library);
                Object rememberedValue2 = composerImpl.rememberedValue();
                if (changedInstance || rememberedValue2 == obj3) {
                    rememberedValue2 = new BrowseViewsKt$$ExternalSyntheticLambda16(library, 0);
                    composerImpl.updateRememberedValue(rememberedValue2);
                }
                Function1 function1 = (Function1) rememberedValue2;
                Object m3 = ErrorCode$EnumUnboxingLocalUtility.m(-1319216841, composerImpl, false);
                if (m3 == obj3) {
                    m3 = new ListsKt$$ExternalSyntheticLambda14(mutableState, 2);
                    composerImpl.updateRememberedValue(m3);
                }
                composerImpl.end(false);
                obj = obj3;
                mediaLibrary = library;
                composerImpl2 = composerImpl;
                DialogsKt.m689TextPromptDialogP0npkNc("New Playlist", null, null, "Name", "Create", null, false, 0, 0, function1, (Function0) m3, composerImpl, 27654, 6, 486);
            } else {
                mediaLibrary = library;
                composerImpl2 = composerImpl;
                obj = obj3;
            }
            composerImpl2.end(false);
            Playlist playlist = (Playlist) mutableState2.getValue();
            if (playlist != null) {
                composerImpl2.startReplaceGroup(-1955944327);
                MediaLibrary mediaLibrary2 = mediaLibrary;
                boolean changedInstance2 = composerImpl2.changedInstance(mediaLibrary2) | composerImpl2.changedInstance(playlist);
                Object rememberedValue3 = composerImpl.rememberedValue();
                if (changedInstance2) {
                    obj2 = obj;
                } else {
                    obj2 = obj;
                }
                rememberedValue3 = new QueueModel$$ExternalSyntheticLambda2(mediaLibrary2, 3, playlist);
                composerImpl2.updateRememberedValue(rememberedValue3);
                Function1 function12 = (Function1) rememberedValue3;
                Object m4 = ErrorCode$EnumUnboxingLocalUtility.m(-1955938594, composerImpl2, false);
                if (m4 == obj2) {
                    m4 = new ListsKt$$ExternalSyntheticLambda14(mutableState2, 3);
                    composerImpl2.updateRememberedValue(m4);
                }
                composerImpl2.end(false);
                DialogsKt.m689TextPromptDialogP0npkNc("Rename Playlist", null, playlist.name, "Name", "Rename", null, false, 0, 0, function12, (Function0) m4, composerImpl, 27654, 6, 482);
            }
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MainActivityKt$$ExternalSyntheticLambda0(i, 2);
        }
    }

    public static final void ProblemRows(int i, ComposerImpl composerImpl) {
        ComposerImpl composerImpl2;
        ComposerImpl composerImpl3 = composerImpl;
        composerImpl3.startRestartGroup(-1852731668);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            GoogleDriveManager drive = App.getDrive();
            Theme theme = (Theme) composerImpl3.consume(SonoraThemeKt.LocalTheme);
            List failures = drive.getFailures();
            composerImpl3.startReplaceGroup(67041512);
            for (DriveFailure driveFailure : CollectionsKt.take(failures, 25)) {
                composerImpl3.startMovableGroup(67042901, driveFailure.id);
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(SizeKt.FillWholeMaxWidth, 16, 9);
                ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl3, 0);
                int i2 = composerImpl3.compoundKeyHash;
                PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl3, m91paddingVpY3zN4);
                ComposeUiNode.Companion.getClass();
                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                composerImpl.startReusableNode();
                if (composerImpl3.inserting) {
                    composerImpl3.createNode(layoutNode$Companion$Constructor$1);
                } else {
                    composerImpl.useNode();
                }
                AnchoredGroupPath.m237setimpl(composerImpl3, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                if (composerImpl3.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i2))) {
                    Scale$$ExternalSyntheticOutline0.m(i2, composerImpl3, i2, composeUiNode$Companion$SetModifier$1);
                }
                AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier, ComposeUiNode.Companion.SetModifier);
                Theme theme2 = theme;
                TextKt.m227Text4IGK_g(driveFailure.name, null, theme.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, system(14, FontWeight.Medium, false, composerImpl3, 4), composerImpl, 0, 3120, 55290);
                OffsetKt.Spacer(composerImpl, SizeKt.m97height3ABfNKs(companion, 2));
                TextKt.m227Text4IGK_g(driveFailure.message, null, theme2.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, system(12, null, false, composerImpl, 6), composerImpl, 0, 0, 65530);
                composerImpl.end(true);
                composerImpl.end(false);
                composerImpl3 = composerImpl;
                failures = failures;
                drive = drive;
                theme = theme2;
            }
            GoogleDriveManager googleDriveManager = drive;
            boolean z = false;
            Theme theme3 = theme;
            List list = failures;
            ComposerImpl composerImpl4 = composerImpl3;
            composerImpl4.end(false);
            composerImpl4.startReplaceGroup(67057465);
            if (list.size() > 25) {
                TextKt.m227Text4IGK_g(Scale$$ExternalSyntheticOutline0.m(list.size() - 25, "…and ", " more"), OffsetKt.m91paddingVpY3zN4(SizeKt.FillWholeMaxWidth, 16, 10), theme3.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, system(12, null, false, composerImpl4, 6), composerImpl, 48, 0, 65528);
                composerImpl2 = composerImpl;
                z = false;
            } else {
                composerImpl2 = composerImpl;
            }
            composerImpl2.end(z);
            composerImpl2.startReplaceGroup(67065579);
            boolean changedInstance = composerImpl2.changedInstance(googleDriveManager);
            Object rememberedValue = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new GoogleDriveViewKt$$ExternalSyntheticLambda0(googleDriveManager, 1);
                composerImpl2.updateRememberedValue(rememberedValue);
            }
            composerImpl2.end(z);
            ListsKt.ButtonRow("Clear List", null, null, null, false, false, null, (Function0) rememberedValue, composerImpl, 6, 126);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MainActivityKt$$ExternalSyntheticLambda0(i, 20);
        }
    }

    public static final void RowSymbol(String str, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-1775268023);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Modifier m107width3ABfNKs = SizeKt.m107width3ABfNKs(24);
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
            int i3 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m107width3ABfNKs);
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
            Dimension.m657SFIcon_UE9MAk(str, null, 22, ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).accent, null, composerImpl, (i2 & 14) | 384, 18);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new LyricsViewKt$$ExternalSyntheticLambda3(i, 1, str);
        }
    }

    public static final void ScanProgressRow(int i, ComposerImpl composerImpl) {
        composerImpl.startRestartGroup(1604321126);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            MediaLibrary library = App.getLibrary();
            Double valueOf = Double.valueOf(library.scanProgress$delegate.getDoubleValue());
            String str = (String) library.scanStatus$delegate.getValue();
            composerImpl.startReplaceGroup(676506175);
            boolean changedInstance = composerImpl.changedInstance(library);
            Object rememberedValue = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new BrowseViewsKt$$ExternalSyntheticLambda7(library, 17);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            ListsKt.ProgressRow("Scanning…", valueOf, null, str, "Stop", (Function0) rememberedValue, composerImpl, 24582, 4);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new QueueViewKt$$ExternalSyntheticLambda0(i, 20);
        }
    }

    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [com.sonora.player.ui.common.ButtonRole, kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r8v7 */
    public static final void SettingsView(int i, ComposerImpl composerImpl) {
        PlayerController playerController;
        Object obj;
        boolean z;
        Function0 function0;
        ?? r8;
        MutableState mutableState;
        boolean isExternalStorageManager;
        composerImpl.startRestartGroup(1487698490);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            MediaLibrary library = App.getLibrary();
            PlayerController player = App.getPlayer();
            final Context context = (Context) composerImpl.consume(AndroidCompositionLocals_androidKt.LocalContext);
            composerImpl.startReplaceGroup(-1518663105);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj2 = Composer$Companion.Empty;
            NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
            if (rememberedValue == obj2) {
                rememberedValue = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState2 = (MutableState) rememberedValue;
            Object m = ErrorCode$EnumUnboxingLocalUtility.m(-1518660877, composerImpl, false);
            if (m == obj2) {
                m = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, neverEqualPolicy);
                composerImpl.updateRememberedValue(m);
            }
            final MutableState mutableState3 = (MutableState) m;
            Object m2 = ErrorCode$EnumUnboxingLocalUtility.m(-1518656333, composerImpl, false);
            if (m2 == obj2) {
                m2 = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, neverEqualPolicy);
                composerImpl.updateRememberedValue(m2);
            }
            final MutableState mutableState4 = (MutableState) m2;
            Object m3 = ErrorCode$EnumUnboxingLocalUtility.m(-1518651461, composerImpl, false);
            if (m3 == obj2) {
                m3 = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
                composerImpl.updateRememberedValue(m3);
            }
            final MutableState mutableState5 = (MutableState) m3;
            Object m4 = ErrorCode$EnumUnboxingLocalUtility.m(-1518649245, composerImpl, false);
            if (m4 == obj2) {
                isExternalStorageManager = Environment.isExternalStorageManager();
                m4 = AnchoredGroupPath.mutableStateOf(Boolean.valueOf(isExternalStorageManager), neverEqualPolicy);
                composerImpl.updateRememberedValue(m4);
            }
            final MutableState mutableState6 = (MutableState) m4;
            composerImpl.end(false);
            Lifecycle.Event event = Lifecycle.Event.ON_RESUME;
            composerImpl.startReplaceGroup(-1518641638);
            boolean changedInstance = composerImpl.changedInstance(library);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue2 == obj2) {
                rememberedValue2 = new BrowseViewsKt$$ExternalSyntheticLambda28(mutableState6, library);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            DensityKt.LifecycleEventEffect(event, null, (Function0) rememberedValue2, composerImpl, 6);
            FragmentManager$FragmentIntentSenderContract fragmentManager$FragmentIntentSenderContract = new FragmentManager$FragmentIntentSenderContract(1);
            composerImpl.startReplaceGroup(-1518594009);
            boolean changedInstance2 = composerImpl.changedInstance(library);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changedInstance2 || rememberedValue3 == obj2) {
                rememberedValue3 = new LibraryHomeViewKt$$ExternalSyntheticLambda0(mutableState5, library, 3);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            composerImpl.end(false);
            final ManagedActivityResultLauncher rememberLauncherForActivityResult = TsUtil.rememberLauncherForActivityResult(fragmentManager$FragmentIntentSenderContract, (Function1) rememberedValue3, composerImpl, 0);
            Bitmaps.m661ThemedScaffoldFItCLgY("Settings", null, true, null, null, null, null, null, 0L, ThreadMap_jvmKt.rememberComposableLambda(-1313834564, new Function3() { // from class: com.sonora.player.ui.settings.SettingsEntryKt$SettingsView$2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj3, Object obj4, Object obj5) {
                    BoxScope ThemedScaffold = (BoxScope) obj3;
                    ComposerImpl composerImpl2 = (ComposerImpl) obj4;
                    int intValue = ((Number) obj5).intValue();
                    Intrinsics.checkNotNullParameter(ThemedScaffold, "$this$ThemedScaffold");
                    if ((intValue & 17) == 16 && composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    } else {
                        composerImpl2.startReplaceGroup(322551827);
                        boolean changedInstance3 = composerImpl2.changedInstance(ManagedActivityResultLauncher.this) | composerImpl2.changedInstance(context);
                        Object rememberedValue4 = composerImpl2.rememberedValue();
                        if (changedInstance3 || rememberedValue4 == Composer$Companion.Empty) {
                            final MutableState mutableState7 = mutableState4;
                            final MutableState mutableState8 = mutableState5;
                            final ManagedActivityResultLauncher managedActivityResultLauncher = ManagedActivityResultLauncher.this;
                            final Context context2 = context;
                            final MutableState mutableState9 = mutableState6;
                            final MutableState mutableState10 = mutableState2;
                            final MutableState mutableState11 = mutableState3;
                            rememberedValue4 = new Function1() { // from class: com.sonora.player.ui.settings.SettingsEntryKt$SettingsView$2$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj6) {
                                    LazyListIntervalContent ThemedList = (LazyListIntervalContent) obj6;
                                    Intrinsics.checkNotNullParameter(ThemedList, "$this$ThemedList");
                                    ListsKt.section$default(ThemedList, "Music Folders", "Sonora reads files in place. Tap ••• on a folder to rescan or remove it. Removing a folder only takes it out of Sonora — your music files are never deleted. You can also copy music into the Sonora folder with a file manager: it is “Music/Sonora” on the phone's storage.", "folders", new ComposableLambdaImpl(-1620626735, new ListsKt$ChoiceDialog$4(ManagedActivityResultLauncher.this, context2, mutableState9, mutableState7, mutableState8, mutableState10), true), 8);
                                    ListsKt.section$default(ThemedList, "Cloud Music", "Connect Google Drive to download songs from it. They are saved on your phone, show up in your library and play without internet.", "drive", ComposableSingletons$SettingsEntryKt.f45lambda1, 8);
                                    ListsKt.section$default(ThemedList, null, "The same song stored twice is shown once. Sonora asks when it is not sure, and remembers your answer.", "duplicates", ComposableSingletons$SettingsEntryKt.f52lambda2, 9);
                                    ListsKt.section$default(ThemedList, "Battery", "Battery Saver hides the spectrum visualizer, lets the screen sleep, stops the \"now playing\" bars from animating, and only builds waveforms or measures loudness while charging. The music itself sounds the same.", "battery", ComposableSingletons$SettingsEntryKt.f53lambda3, 8);
                                    ListsKt.section$default(ThemedList, null, null, "sound", ComposableSingletons$SettingsEntryKt.f54lambda4, 11);
                                    ListsKt.section$default(ThemedList, "Playback", null, "playback", ComposableSingletons$SettingsEntryKt.f55lambda5, 10);
                                    ListsKt.section$default(ThemedList, "Appearance", "The theme colours the whole app. \"Tint player from album art\" only recolours the Now Playing screen and mini player to match the cover.", "appearance", ComposableSingletons$SettingsEntryKt.f56lambda6, 8);
                                    ListsKt.section$default(ThemedList, "Library", null, "library", ComposableSingletons$SettingsEntryKt.f57lambda7, 10);
                                    ListsKt.section$default(ThemedList, "Album Art", "Sonora first looks for a cover image beside your files and for artwork tagged into another track of the same album. Only when that fails, and only with the switch above on, does it ask Apple's public iTunes Search catalogue — sending the artist and album name and nothing else. Turn it off to keep Sonora entirely offline.", "artwork", ComposableSingletons$SettingsEntryKt.f58lambda8, 8);
                                    ListsKt.section$default(ThemedList, "Storage", null, "storage", new ComposableLambdaImpl(1902168336, new QueueViewKt$QueueSheet$1(mutableState11, 2), true), 10);
                                    ListsKt.section$default(ThemedList, "About", "Sonora plays the formats Android can decode natively: MP3, AAC/M4A, FLAC, WAV, Ogg Vorbis and Opus. Formats like WMA, APE and DSD need a decoder Android does not have, so Sonora skips those files.", "about", ComposableSingletons$SettingsEntryKt.f59lambda9, 8);
                                    return Unit.INSTANCE;
                                }
                            };
                            composerImpl2.updateRememberedValue(rememberedValue4);
                        }
                        composerImpl2.end(false);
                        ListsKt.ThemedList(null, null, null, false, null, (Function1) rememberedValue4, composerImpl2, 0, 31);
                    }
                    return Unit.INSTANCE;
                }
            }, composerImpl), composerImpl, 805306758, 506);
            FolderRoot folderRoot = (FolderRoot) mutableState2.getValue();
            composerImpl.startReplaceGroup(-1518530555);
            ButtonRole buttonRole = ButtonRole.destructive;
            ButtonRole buttonRole2 = ButtonRole.cancel;
            if (folderRoot == null) {
                obj = obj2;
                playerController = player;
                function0 = null;
                z = false;
            } else {
                String displayName = folderRoot.displayName;
                Intrinsics.checkNotNullParameter(displayName, "displayName");
                String str = "Remove “" + displayName + "” from Sonora?";
                String str2 = "Its " + folderRoot.trackCount + " tracks leave your library and playlists. The files themselves stay where they are, and you can add the folder again any time.";
                composerImpl.startReplaceGroup(322605848);
                playerController = player;
                boolean changedInstance3 = composerImpl.changedInstance(library) | composerImpl.changed(folderRoot) | composerImpl.changedInstance(playerController);
                Object rememberedValue4 = composerImpl.rememberedValue();
                obj = obj2;
                if (changedInstance3 || rememberedValue4 == obj) {
                    rememberedValue4 = new BrowseViewsKt$$ExternalSyntheticLambda12(library, folderRoot, playerController, 1);
                    composerImpl.updateRememberedValue(rememberedValue4);
                }
                z = false;
                composerImpl.end(false);
                List listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new AlertButton[]{new AlertButton("Remove Folder", buttonRole, (Function0) rememberedValue4, 4), new AlertButton("Cancel", buttonRole2, null, 12)});
                composerImpl.startReplaceGroup(322612489);
                Object rememberedValue5 = composerImpl.rememberedValue();
                if (rememberedValue5 == obj) {
                    rememberedValue5 = new TrackInfoViewKt$$ExternalSyntheticLambda2(mutableState2, 7);
                    composerImpl.updateRememberedValue(rememberedValue5);
                }
                composerImpl.end(false);
                function0 = null;
                DialogsKt.ThemedConfirmationDialog(str, str2, listOf, (Function0) rememberedValue5, composerImpl, 3072);
            }
            composerImpl.end(z);
            composerImpl.startReplaceGroup(-1518512870);
            if (((Boolean) mutableState3.getValue()).booleanValue()) {
                AlertButton alertButton = new AlertButton("Cancel", buttonRole2, function0, 12);
                composerImpl.startReplaceGroup(-1518504423);
                boolean changedInstance4 = composerImpl.changedInstance(library) | composerImpl.changedInstance(playerController);
                Object rememberedValue6 = composerImpl.rememberedValue();
                if (changedInstance4 || rememberedValue6 == obj) {
                    rememberedValue6 = new QueueViewKt$$ExternalSyntheticLambda9(library, playerController);
                    composerImpl.updateRememberedValue(rememberedValue6);
                }
                composerImpl.end(z);
                List listOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new AlertButton[]{alertButton, new AlertButton("Erase", buttonRole, (Function0) rememberedValue6, 4)});
                composerImpl.startReplaceGroup(-1518482776);
                Object rememberedValue7 = composerImpl.rememberedValue();
                if (rememberedValue7 == obj) {
                    rememberedValue7 = new TrackInfoViewKt$$ExternalSyntheticLambda2(mutableState3, 8);
                    composerImpl.updateRememberedValue(rememberedValue7);
                }
                composerImpl.end(z);
                r8 = function0;
                DialogsKt.ThemedAlert("Erase library?", "This removes Sonora's index, artwork cache and playlists. Your audio files are never touched.", listOf2, (Function0) rememberedValue7, composerImpl, 3126, 0);
            } else {
                r8 = function0;
            }
            composerImpl.end(z);
            composerImpl.startReplaceGroup(-1518481266);
            if (((Boolean) mutableState4.getValue()).booleanValue()) {
                AlertButton alertButton2 = new AlertButton("Cancel", buttonRole2, r8, 12);
                composerImpl.startReplaceGroup(-1518472855);
                boolean changedInstance5 = composerImpl.changedInstance(context);
                Object rememberedValue8 = composerImpl.rememberedValue();
                if (changedInstance5 || rememberedValue8 == obj) {
                    mutableState = mutableState5;
                    rememberedValue8 = new SettingsEntryKt$$ExternalSyntheticLambda6(context, mutableState, 0);
                    composerImpl.updateRememberedValue(rememberedValue8);
                } else {
                    mutableState = mutableState5;
                }
                composerImpl.end(z);
                List listOf3 = CollectionsKt__CollectionsKt.listOf((Object[]) new AlertButton[]{alertButton2, new AlertButton("Open Settings", r8, (Function0) rememberedValue8, 6)});
                composerImpl.startReplaceGroup(-1518470547);
                Object rememberedValue9 = composerImpl.rememberedValue();
                if (rememberedValue9 == obj) {
                    rememberedValue9 = new TrackInfoViewKt$$ExternalSyntheticLambda2(mutableState4, 9);
                    composerImpl.updateRememberedValue(rememberedValue9);
                }
                composerImpl.end(z);
                DialogsKt.ThemedAlert("All files access", "Sonora reads your music straight from the phone's storage. To add a folder, allow “All files access” for Sonora in Android's settings, then come back and tap Add Folder again.", listOf3, (Function0) rememberedValue9, composerImpl, 3126, 0);
            } else {
                mutableState = mutableState5;
            }
            composerImpl.end(z);
            String str3 = (String) mutableState.getValue();
            if (str3 != null) {
                composerImpl.startReplaceGroup(322661992);
                Object rememberedValue10 = composerImpl.rememberedValue();
                if (rememberedValue10 == obj) {
                    rememberedValue10 = new TrackInfoViewKt$$ExternalSyntheticLambda2(mutableState, 10);
                    composerImpl.updateRememberedValue(rememberedValue10);
                }
                composerImpl.end(z);
                DialogsKt.ThemedAlert("Music Folders", str3, null, (Function0) rememberedValue10, composerImpl, 3078, 4);
            }
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new QueueViewKt$$ExternalSyntheticLambda0(i, 21);
        }
    }

    public static final void SettingsView$openAccessSettings(Context context, MutableState mutableState) {
        Object createFailure;
        Object obj = Unit.INSTANCE;
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            context.startActivity(new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION", Uri.parse("package:" + context.getPackageName())));
            createFailure = obj;
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        if (createFailure instanceof Result.Failure) {
            try {
                context.startActivity(new Intent("android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION"));
            } catch (Throwable th2) {
                obj = ResultKt.createFailure(th2);
            }
            if (obj instanceof Result.Failure) {
                mutableState.setValue("Android's “All files access” page could not be opened. Look for it in the phone's Settings under Apps › Special app access.");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0283  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SetupRows(int i, ComposerImpl composerImpl) {
        RecomposeScopeImpl endRestartGroup;
        ComposerImpl composerImpl2 = composerImpl;
        composerImpl2.startRestartGroup(1225217614);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme = (Theme) composerImpl2.consume(SonoraThemeKt.LocalTheme);
            composerImpl2.startReplaceGroup(1876217402);
            Object rememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
            NeverEqualPolicy neverEqualPolicy2 = NeverEqualPolicy.INSTANCE$3;
            if (rememberedValue == neverEqualPolicy) {
                rememberedValue = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy2);
                composerImpl2.updateRememberedValue(rememberedValue);
            }
            MutableState mutableState = (MutableState) rememberedValue;
            Object m = ErrorCode$EnumUnboxingLocalUtility.m(1876219346, composerImpl2, false);
            if (m == neverEqualPolicy) {
                m = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, neverEqualPolicy2);
                composerImpl2.updateRememberedValue(m);
            }
            MutableState mutableState2 = (MutableState) m;
            composerImpl2.end(false);
            Unit unit = Unit.INSTANCE;
            composerImpl2.startReplaceGroup(1876221341);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (rememberedValue2 == neverEqualPolicy) {
                rememberedValue2 = new GoogleDriveViewKt$SetupRows$1$1(mutableState, mutableState2, null);
                composerImpl2.updateRememberedValue(rememberedValue2);
            }
            composerImpl2.end(false);
            AnchoredGroupPath.LaunchedEffect(composerImpl2, unit, (Function2) rememberedValue2);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            FillElement fillElement = SizeKt.FillWholeMaxWidth;
            float f = 16;
            Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(fillElement, f, 12);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl2, 0);
            int i2 = composerImpl2.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl2, m91paddingVpY3zN4);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl2.inserting) {
                composerImpl2.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
            AnchoredGroupPath.m237setimpl(composerImpl2, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$12);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i2))) {
                Scale$$ExternalSyntheticOutline0.m(i2, composerImpl2, i2, composeUiNode$Companion$SetModifier$13);
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetModifier;
            AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier, composeUiNode$Companion$SetModifier$14);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl2, 48);
            int i3 = composerImpl2.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl2, companion);
            composerImpl.startReusableNode();
            if (composerImpl2.inserting) {
                composerImpl2.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl2, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$12);
            if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i3))) {
                Scale$$ExternalSyntheticOutline0.m(i3, composerImpl2, i3, composeUiNode$Companion$SetModifier$13);
            }
            AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier2, composeUiNode$Companion$SetModifier$14);
            Dimension.m657SFIcon_UE9MAk("list.number", null, 22, theme.accent, null, composerImpl, 390, 18);
            float f2 = 10;
            OffsetKt.Spacer(composerImpl2, SizeKt.m107width3ABfNKs(f2));
            TextKt.m227Text4IGK_g("Google doesn't know this app yet", null, theme.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, system(15, FontWeight.Medium, false, composerImpl2, 4), composerImpl, 6, 0, 65530);
            composerImpl.end(true);
            OffsetKt.Spacer(composerImpl, SizeKt.m97height3ABfNKs(companion, 4));
            TextKt.m227Text4IGK_g("Do this once, on a computer, with your own Google account:", null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, system(13, null, false, composerImpl, 6), composerImpl, 6, 0, 65530);
            composerImpl2 = composerImpl;
            OffsetKt.Spacer(composerImpl2, SizeKt.m97height3ABfNKs(companion, 8));
            SetupStep(1, 54, composerImpl2, "Open console.cloud.google.com and create a project (or open one you already have). Go to APIs & Services → Library, find “Google Drive API” and press Enable.");
            SetupStep(2, 54, composerImpl2, "Go to OAuth consent screen. Choose External, and add your own Gmail address as a test user.");
            SetupStep(3, 54, composerImpl2, "Go to Credentials → Create credentials → OAuth client ID. Choose the type Android and type in the package name and the SHA-1 below, exactly as shown. Press Create.");
            composerImpl2.end(true);
            CopyableRow("Package name", "com.sonora.player", composerImpl2, 54);
            String str = (String) mutableState.getValue();
            if (str == null) {
                if (((Boolean) mutableState2.getValue()).booleanValue()) {
                    composerImpl2.startReplaceGroup(-1965265390);
                    TextKt.m227Text4IGK_g("Sonora couldn't read its own SHA-1 on this phone. Use the SHA-1 of the key the app was signed with.", OffsetKt.m91paddingVpY3zN4(fillElement, f, f2), theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, system(13, null, false, composerImpl2, 6), composerImpl, 54, 0, 65528);
                    composerImpl.end(false);
                } else {
                    composerImpl2.startReplaceGroup(-1964988622);
                    composerImpl2.end(false);
                }
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup == null) {
                    endRestartGroup.block = new MainActivityKt$$ExternalSyntheticLambda0(i, 21);
                    return;
                }
                return;
            }
            composerImpl2.startReplaceGroup(-1965339263);
            CopyableRow("SHA-1", str, composerImpl2, 6);
            composerImpl2.end(false);
        }
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void SetupStep(int i, int i2, ComposerImpl composerImpl, String str) {
        int i3;
        composerImpl.startRestartGroup(-742869591);
        if ((i2 & 6) == 0) {
            i3 = (composerImpl.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerImpl.changed(str) ? 32 : 16;
        }
        int i4 = i3;
        if ((i4 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier m92paddingVpY3zN4$default = OffsetKt.m92paddingVpY3zN4$default(SizeKt.FillWholeMaxWidth, 0.0f, 3, 1);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.Top, composerImpl, 48);
            int i5 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m92paddingVpY3zN4$default);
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
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i5))) {
                Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            TextKt.m227Text4IGK_g(ErrorCode$EnumUnboxingLocalUtility.m(".", i), SizeKt.m107width3ABfNKs(20), theme.accent, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, system(14, FontWeight.SemiBold, false, composerImpl, 4), composerImpl, 48, 0, 65528);
            OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(10));
            TextKt.m227Text4IGK_g(str, rowScopeInstance.weight(companion, 1.0f, true), theme.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, system(14, null, false, composerImpl, 6), composerImpl, (i4 >> 3) & 14, 0, 65528);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new AutoTagViewKt$$ExternalSyntheticLambda2((Object) str, i, i2, 1);
        }
    }

    public static final void SoundSection(int i, ComposerImpl composerImpl) {
        composerImpl.startRestartGroup(-1698120920);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Navigator navigator = (Navigator) composerImpl.consume(NavigatorKt.LocalNavigator);
            composerImpl.startReplaceGroup(761051165);
            boolean changedInstance = composerImpl.changedInstance(navigator);
            Object rememberedValue = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new NavigatorKt$$ExternalSyntheticLambda1(navigator, 13);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            ListsKt.m691NavigationRowCcamzx0("Sound", null, null, "slider.horizontal.3", null, 0L, false, null, (Function0) rememberedValue, composerImpl, 3078, 246);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new QueueViewKt$$ExternalSyntheticLambda0(i, 15);
        }
    }

    public static final void StorageSection(Function0 function0, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-1369370204);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            ArtworkStore artwork = App.getArtwork();
            composerImpl.startReplaceGroup(1523542326);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (rememberedValue == obj) {
                rememberedValue = AnchoredGroupPath.mutableLongStateOf(0L);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState = (ParcelableSnapshotMutableLongState) rememberedValue;
            Object m = ErrorCode$EnumUnboxingLocalUtility.m(1523544117, composerImpl, false);
            if (m == obj) {
                m = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, NeverEqualPolicy.INSTANCE$3);
                composerImpl.updateRememberedValue(m);
            }
            MutableState mutableState = (MutableState) m;
            composerImpl.end(false);
            Integer valueOf = Integer.valueOf(artwork.revision$delegate.getIntValue());
            composerImpl.startReplaceGroup(1523554080);
            boolean changedInstance = composerImpl.changedInstance(artwork);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue2 == obj) {
                rememberedValue2 = new SettingsEntryKt$StorageSection$1$1(mutableState, artwork, parcelableSnapshotMutableLongState, null);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            AnchoredGroupPath.LaunchedEffect(composerImpl, valueOf, (Function2) rememberedValue2);
            ListsKt.m695ThemedRowRioW2k("Artwork cache", null, null, null, 0L, 0L, Lifecycles.getByteSize(parcelableSnapshotMutableLongState.getLongValue()), 0L, false, false, null, null, null, null, null, composerImpl, 6, 0, 32702);
            composerImpl.startReplaceGroup(1523562076);
            boolean changedInstance2 = composerImpl.changedInstance(artwork);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changedInstance2 || rememberedValue3 == obj) {
                rememberedValue3 = new ScrollerKt$$ExternalSyntheticLambda0(parcelableSnapshotMutableLongState, 1, artwork);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            composerImpl.end(false);
            ListsKt.ButtonRow("Clear Artwork Cache", null, null, null, false, false, null, (Function0) rememberedValue3, composerImpl, 6, 126);
            composerImpl.startReplaceGroup(1523568629);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (rememberedValue4 == obj) {
                rememberedValue4 = new Toasts$$ExternalSyntheticLambda0(25);
                composerImpl.updateRememberedValue(rememberedValue4);
            }
            composerImpl.end(false);
            ListsKt.ButtonRow("Clear Waveform Cache", null, null, null, false, false, null, (Function0) rememberedValue4, composerImpl, 12582918, 126);
            ListsKt.ButtonRow("Erase Library Index", null, null, ButtonRole.destructive, false, false, null, function0, composerImpl, ((i2 << 21) & 29360128) | 3078, 118);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DspEntryKt$$ExternalSyntheticLambda0(function0, i, 6);
        }
    }

    public static final void SyncedRows(int i, ComposerImpl composerImpl, boolean z) {
        boolean z2;
        ComposerImpl composerImpl2;
        boolean z3;
        GoogleDriveManager googleDriveManager;
        composerImpl.startRestartGroup(1292074287);
        if ((((i & 6) == 0 ? (composerImpl.changed(z) ? 4 : 2) | i : i) & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            z3 = z;
        } else {
            GoogleDriveManager drive = App.getDrive();
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            List<DriveSyncedFolder> syncedFolders = drive.getSyncedFolders();
            boolean isEmpty = syncedFolders.isEmpty();
            NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
            if (isEmpty) {
                composerImpl.startReplaceGroup(-1916477515);
                TextKt.m227Text4IGK_g("No synced folders yet. Open a folder in Browse and switch on “Keep this folder synced”.", OffsetKt.m91paddingVpY3zN4(SizeKt.FillWholeMaxWidth, 16, 12), theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, system(13, null, false, composerImpl, 6), composerImpl, 54, 0, 65528);
                composerImpl2 = composerImpl;
                z2 = false;
                composerImpl2.end(false);
                z3 = z;
                googleDriveManager = drive;
                neverEqualPolicy = neverEqualPolicy;
            } else {
                GoogleDriveManager googleDriveManager2 = drive;
                z2 = false;
                composerImpl2 = composerImpl;
                composerImpl2.startReplaceGroup(-1916149256);
                composerImpl2.startReplaceGroup(353832297);
                boolean changed = composerImpl2.changed(syncedFolders);
                Object rememberedValue = composerImpl.rememberedValue();
                if (changed || rememberedValue == neverEqualPolicy) {
                    rememberedValue = Long.valueOf(System.currentTimeMillis());
                    composerImpl2.updateRememberedValue(rememberedValue);
                }
                long longValue = ((Number) rememberedValue).longValue();
                composerImpl2.end(false);
                composerImpl2.startReplaceGroup(353835604);
                for (DriveSyncedFolder driveSyncedFolder : syncedFolders) {
                    composerImpl2.startMovableGroup(353836772, driveSyncedFolder.id);
                    composerImpl2.startReplaceGroup(353838205);
                    GoogleDriveManager googleDriveManager3 = googleDriveManager2;
                    boolean changedInstance = composerImpl2.changedInstance(googleDriveManager3) | composerImpl2.changedInstance(driveSyncedFolder);
                    Object rememberedValue2 = composerImpl.rememberedValue();
                    if (changedInstance || rememberedValue2 == neverEqualPolicy) {
                        rememberedValue2 = new MenusKt$$ExternalSyntheticLambda0(googleDriveManager3, 23, driveSyncedFolder);
                        composerImpl2.updateRememberedValue(rememberedValue2);
                    }
                    composerImpl2.end(false);
                    DurationKt.m731SwipeToDeleteRowcd68TDI((Function0) rememberedValue2, null, false, null, null, theme.surface, ThreadMap_jvmKt.rememberComposableLambda(-831046357, new DuplicatesViewKt$BigButton$1(theme, driveSyncedFolder, longValue), composerImpl2), composerImpl, 1572864, 30);
                    composerImpl2.end(false);
                    longValue = longValue;
                    googleDriveManager2 = googleDriveManager3;
                }
                GoogleDriveManager googleDriveManager4 = googleDriveManager2;
                composerImpl2.end(false);
                z3 = z;
                boolean z4 = !z3;
                composerImpl2.startReplaceGroup(353885594);
                boolean changedInstance2 = composerImpl2.changedInstance(googleDriveManager4);
                Object rememberedValue3 = composerImpl.rememberedValue();
                if (changedInstance2 || rememberedValue3 == neverEqualPolicy) {
                    rememberedValue3 = new GoogleDriveViewKt$$ExternalSyntheticLambda0(googleDriveManager4, 4);
                    composerImpl2.updateRememberedValue(rememberedValue3);
                }
                composerImpl2.end(false);
                ListsKt.ButtonRow("Sync Now", null, "arrow.clockwise", null, z4, false, null, (Function0) rememberedValue3, composerImpl, 390, 106);
                composerImpl2.end(false);
                googleDriveManager = googleDriveManager4;
            }
            boolean booleanValue = ((Boolean) googleDriveManager.platform.settings.driveSyncOnLaunch$delegate.getValue(AppSettings.$$delegatedProperties[83])).booleanValue();
            composerImpl2.startReplaceGroup(353892348);
            boolean changedInstance3 = composerImpl2.changedInstance(googleDriveManager);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (changedInstance3 || rememberedValue4 == neverEqualPolicy) {
                rememberedValue4 = new GoogleDriveViewKt$$ExternalSyntheticLambda8(googleDriveManager, 1);
                composerImpl2.updateRememberedValue(rememberedValue4);
            }
            composerImpl2.end(z2);
            ListsKt.ToggleRow("Sync when Sonora opens (Wi-Fi only)", booleanValue, (Function1) rememberedValue4, null, null, null, false, composerImpl, 6, 120);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DSPHomeViewKt$$ExternalSyntheticLambda22(i, 4, z3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0129 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0161 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01af A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x020c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x023e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TrackListView(final String title, final List trackIds, boolean z, String str, boolean z2, ComposerImpl composerImpl, final int i, final int i2) {
        int i3;
        boolean z3;
        int i4;
        final String str2;
        int i5;
        boolean z4;
        int i6;
        boolean z5;
        String str3;
        final MediaLibrary library;
        Object rememberedValue;
        Object obj;
        MutableState mutableState;
        final boolean z6;
        int i7;
        boolean z7;
        Object rememberedValue2;
        SlotKeys slotKeys;
        SlotKeys slotKeys2;
        boolean changed;
        Object rememberedValue3;
        final SlotKeys slotKeys3;
        int i8;
        boolean z8;
        final MutableState mutableState2;
        MediaLibrary mediaLibrary;
        boolean z9;
        boolean z10;
        Object rememberedValue4;
        boolean changed2;
        Object rememberedValue5;
        boolean changed3;
        Object rememberedValue6;
        final boolean z11;
        final boolean z12;
        RecomposeScopeImpl endRestartGroup;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(trackIds, "trackIds");
        composerImpl.startRestartGroup(1747748658);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(title) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changedInstance(trackIds) ? 32 : 16;
        }
        int i9 = i2 & 4;
        if (i9 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            z3 = z;
            i3 |= composerImpl.changed(z3) ? 256 : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                str2 = str;
                i3 |= composerImpl.changed(str2) ? 2048 : 1024;
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    z4 = z2;
                    i3 |= composerImpl.changed(z4) ? 16384 : 8192;
                    i6 = i3;
                    if ((i6 & 9363) == 9362 || !composerImpl.getSkipping()) {
                        z5 = i9 == 0 ? false : z3;
                        str3 = i4 == 0 ? null : str2;
                        boolean z13 = i5 == 0 ? false : z4;
                        library = App.getLibrary();
                        final PlayerController player = App.getPlayer();
                        final AppSettings settings = App.getSettings();
                        final Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                        final SongSelection rememberSongSelection = SongSelectionKt.rememberSongSelection(composerImpl);
                        final TrackActions rememberTrackActions = Lifecycles.rememberTrackActions(rememberSongSelection, composerImpl);
                        Object[] objArr = new Object[0];
                        composerImpl.startReplaceGroup(2078114306);
                        rememberedValue = composerImpl.rememberedValue();
                        obj = Composer$Companion.Empty;
                        if (rememberedValue == obj) {
                            rememberedValue = new App$$ExternalSyntheticLambda3(20);
                            composerImpl.updateRememberedValue(rememberedValue);
                        }
                        composerImpl.end(false);
                        mutableState = (MutableState) MathHelpersKt.rememberSaveable(objArr, null, (Function0) rememberedValue, composerImpl, 3072, 6);
                        z6 = (str3 == null || z13) ? false : true;
                        composerImpl.startReplaceGroup(2078117585);
                        i7 = i6 & 7168;
                        z7 = i7 != 2048;
                        rememberedValue2 = composerImpl.rememberedValue();
                        if (!z7 || rememberedValue2 == obj) {
                            if (str3 == null) {
                                slotKeys = new SlotKeys();
                                EmptyList emptyList = EmptyList.INSTANCE;
                                slotKeys.ids = emptyList;
                                slotKeys.keys = emptyList;
                            } else {
                                slotKeys = null;
                            }
                            composerImpl.updateRememberedValue(slotKeys);
                            rememberedValue2 = slotKeys;
                        }
                        slotKeys2 = (SlotKeys) rememberedValue2;
                        composerImpl.end(false);
                        composerImpl.startReplaceGroup(2078125875);
                        changed = composerImpl.changed(trackIds) | (i7 != 2048) | composerImpl.changed(z6);
                        rememberedValue3 = composerImpl.rememberedValue();
                        if (!changed || rememberedValue3 == obj) {
                            final String str4 = str3;
                            slotKeys3 = slotKeys2;
                            i8 = i7;
                            z8 = z6;
                            mutableState2 = mutableState;
                            mediaLibrary = library;
                            z9 = z5;
                            rememberedValue3 = AnchoredGroupPath.derivedStateOf(new Function0() { // from class: com.sonora.player.ui.browse.BrowseViewsKt$$ExternalSyntheticLambda22
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object, java.util.Map] */
                                /* JADX WARN: Type inference failed for: r11v20, types: [java.lang.Object, java.util.List] */
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    ArrayList arrayList;
                                    Track track;
                                    Long l;
                                    long j;
                                    Long l2;
                                    Object obj2;
                                    String str5 = str4;
                                    List ids = trackIds;
                                    SlotKeys slotKeys4 = slotKeys3;
                                    boolean z14 = z6;
                                    AppSettings appSettings = settings;
                                    MediaLibrary mediaLibrary2 = library;
                                    MutableState mutableState3 = mutableState2;
                                    if (str5 != null) {
                                        ListIterator listIterator = mediaLibrary2.playlists.listIterator();
                                        while (true) {
                                            ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
                                            if (!itr.hasNext()) {
                                                obj2 = null;
                                                break;
                                            }
                                            obj2 = itr.next();
                                            if (Intrinsics.areEqual(((Playlist) obj2).id, str5)) {
                                                break;
                                            }
                                        }
                                        Playlist playlist = (Playlist) obj2;
                                        List list = playlist != null ? playlist.trackIds : null;
                                        if (list != null) {
                                            ids = list;
                                        }
                                    }
                                    HashSet hashSet = str5 == null ? new HashSet() : null;
                                    if (slotKeys4 != null) {
                                        synchronized (slotKeys4) {
                                            Intrinsics.checkNotNullParameter(ids, "live");
                                            if (ids.size() == slotKeys4.ids.size() && ids.equals(slotKeys4.ids)) {
                                                arrayList = slotKeys4.keys;
                                            } else {
                                                HashMap hashMap = new HashMap();
                                                int size = slotKeys4.ids.size();
                                                for (int i10 = 0; i10 < size; i10++) {
                                                    Object obj3 = slotKeys4.ids.get(i10);
                                                    Object obj4 = hashMap.get(obj3);
                                                    if (obj4 == null) {
                                                        obj4 = new ArrayDeque();
                                                        hashMap.put(obj3, obj4);
                                                    }
                                                    ((ArrayDeque) obj4).addLast(slotKeys4.keys.get(i10));
                                                }
                                                ArrayList arrayList2 = new ArrayList(ids.size());
                                                Iterator it = ids.iterator();
                                                while (it.hasNext()) {
                                                    ArrayDeque arrayDeque = (ArrayDeque) hashMap.get((String) it.next());
                                                    if (arrayDeque == null || (l2 = (Long) arrayDeque.removeFirstOrNull()) == null) {
                                                        j = slotKeys4.next;
                                                        slotKeys4.next = 1 + j;
                                                    } else {
                                                        j = l2.longValue();
                                                    }
                                                    arrayList2.add(Long.valueOf(j));
                                                }
                                                slotKeys4.ids = CollectionsKt.toList(ids);
                                                slotKeys4.keys = arrayList2;
                                                arrayList = arrayList2;
                                            }
                                        }
                                    } else {
                                        arrayList = null;
                                    }
                                    String query = (String) mutableState3.getValue();
                                    TrackSort trackSort = z14 ? (TrackSort) appSettings.trackSort$delegate.getValue(AppSettings.$$delegatedProperties[79]) : null;
                                    boolean booleanValue = ((Boolean) appSettings.trackSortAscending$delegate.getValue(AppSettings.$$delegatedProperties[80])).booleanValue();
                                    Intrinsics.checkNotNullParameter(ids, "ids");
                                    Intrinsics.checkNotNullParameter(query, "query");
                                    ArrayList arrayList3 = new ArrayList(ids.size());
                                    int size2 = ids.size();
                                    for (int i11 = 0; i11 < size2; i11++) {
                                        String id = (String) ids.get(i11);
                                        Intrinsics.checkNotNullParameter(id, "id");
                                        if (hashSet == null) {
                                            track = mediaLibrary2.track(id);
                                        } else {
                                            String str6 = (String) mediaLibrary2.keeperOfHidden.get(id);
                                            if (str6 != null) {
                                                id = str6;
                                            }
                                            track = mediaLibrary2.track(id);
                                            if (track == null || !hashSet.add(track.id)) {
                                                track = null;
                                            }
                                        }
                                        if (track != null) {
                                            arrayList3.add(new TrackEntry(i11, (arrayList == null || (l = (Long) CollectionsKt.getOrNull(i11, arrayList)) == null) ? i11 : l.longValue(), track));
                                        }
                                    }
                                    if (query.length() > 0) {
                                        ArrayList arrayList4 = new ArrayList();
                                        Iterator it2 = arrayList3.iterator();
                                        while (it2.hasNext()) {
                                            Object next = it2.next();
                                            Track track2 = ((TrackEntry) next).track;
                                            if (StringsKt.contains(track2.getDisplayTitle(), query, true) || StringsKt.contains(track2.getDisplayArtist(), query, true) || StringsKt.contains(track2.getDisplayAlbum(), query, true)) {
                                                arrayList4.add(next);
                                            }
                                        }
                                        arrayList3 = arrayList4;
                                    }
                                    return trackSort != null ? BrowseLogic.sorted(arrayList3, trackSort, booleanValue, new ID3TagWriter$$ExternalSyntheticLambda3(13)) : arrayList3;
                                }
                            });
                            composerImpl.updateRememberedValue(rememberedValue3);
                        } else {
                            slotKeys3 = slotKeys2;
                            i8 = i7;
                            z8 = z6;
                            mutableState2 = mutableState;
                            mediaLibrary = library;
                            z9 = z5;
                        }
                        final State state = (State) rememberedValue3;
                        composerImpl.end(false);
                        composerImpl.startReplaceGroup(2078158636);
                        z10 = (i6 & 896) != 256;
                        rememberedValue4 = composerImpl.rememberedValue();
                        if (!z10 || rememberedValue4 == obj) {
                            rememberedValue4 = AnchoredGroupPath.derivedStateOf(new MenuBuilder$$ExternalSyntheticLambda0(z9, state, 1));
                            composerImpl.updateRememberedValue(rememberedValue4);
                        }
                        final State state2 = (State) rememberedValue4;
                        composerImpl.end(false);
                        final LazyListState rememberLazyListState = LazyListStateKt.rememberLazyListState(composerImpl);
                        MutableState rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState((List) state.getValue(), composerImpl);
                        PaddingValuesImpl m86PaddingValuesa9UjIt4$default = OffsetKt.m86PaddingValuesa9UjIt4$default(0.0f, ((Dp) composerImpl.consume(SonoraThemeKt.LocalMiniPlayerClearance)).value, 7);
                        composerImpl.startReplaceGroup(2078177384);
                        SlotKeys slotKeys4 = slotKeys3;
                        final MediaLibrary mediaLibrary2 = mediaLibrary;
                        changed2 = (i8 != 2048) | composerImpl.changed(rememberUpdatedState) | composerImpl.changedInstance(slotKeys4) | composerImpl.changedInstance(mediaLibrary2);
                        rememberedValue5 = composerImpl.rememberedValue();
                        if (!changed2 || rememberedValue5 == obj) {
                            rememberedValue5 = new BrowseViewsKt$TrackListView$reorderState$1$1(str3, slotKeys4, mediaLibrary2, rememberUpdatedState, null);
                            composerImpl.updateRememberedValue(rememberedValue5);
                        }
                        composerImpl.end(false);
                        final ReorderableLazyListState m741rememberReorderableLazyListStateTN_CM5M = DurationKt.m741rememberReorderableLazyListStateTN_CM5M(rememberLazyListState, m86PaddingValuesa9UjIt4$default, (Function4) rememberedValue5, composerImpl, 12);
                        composerImpl.startReplaceGroup(2078199371);
                        changed3 = composerImpl.changed(state);
                        rememberedValue6 = composerImpl.rememberedValue();
                        if (!changed3 || rememberedValue6 == obj) {
                            rememberedValue6 = new BrowseViewsKt$$ExternalSyntheticLambda4(state, 2);
                            composerImpl.updateRememberedValue(rememberedValue6);
                        }
                        composerImpl.end(false);
                        final boolean z14 = z9;
                        final String str5 = str3;
                        SongSelectionKt.SelectableScaffold(title, rememberSongSelection, (Function0) rememberedValue6, title, false, !((List) state.getValue()).isEmpty(), null, ThreadMap_jvmKt.rememberComposableLambda(-1007529254, new DspPartsKt$ToggleCard$1(state, player, settings, title, z8), composerImpl), ThreadMap_jvmKt.rememberComposableLambda(-1159687165, new QueueViewKt$QueueTab$1(mutableState2, 5), composerImpl), ThreadMap_jvmKt.rememberComposableLambda(-246143029, new Function3() { // from class: com.sonora.player.ui.browse.BrowseViewsKt$TrackListView$4
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                BoxScope SelectableScaffold = (BoxScope) obj2;
                                ComposerImpl composerImpl2 = (ComposerImpl) obj3;
                                int intValue = ((Number) obj4).intValue();
                                Intrinsics.checkNotNullParameter(SelectableScaffold, "$this$SelectableScaffold");
                                if ((intValue & 17) == 16 && composerImpl2.getSkipping()) {
                                    composerImpl2.skipToGroupEnd();
                                } else {
                                    composerImpl2.startReplaceGroup(-1268881916);
                                    boolean changed4 = composerImpl2.changed(z14) | composerImpl2.changed(state2) | composerImpl2.changed(rememberTrackActions);
                                    final PlayerController playerController = player;
                                    boolean changedInstance = changed4 | composerImpl2.changedInstance(playerController) | composerImpl2.changed(title) | composerImpl2.changed(str5);
                                    final State state3 = state;
                                    boolean changed5 = changedInstance | composerImpl2.changed(state3) | composerImpl2.changed(m741rememberReorderableLazyListStateTN_CM5M) | composerImpl2.changed(theme);
                                    final MediaLibrary mediaLibrary3 = mediaLibrary2;
                                    boolean changedInstance2 = changed5 | composerImpl2.changedInstance(mediaLibrary3) | composerImpl2.changed(rememberSongSelection);
                                    Object rememberedValue7 = composerImpl2.rememberedValue();
                                    if (changedInstance2 || rememberedValue7 == Composer$Companion.Empty) {
                                        final ReorderableLazyListState reorderableLazyListState = m741rememberReorderableLazyListStateTN_CM5M;
                                        final Theme theme2 = theme;
                                        final boolean z15 = z14;
                                        final String str6 = str5;
                                        final State state4 = state2;
                                        final TrackActions trackActions = rememberTrackActions;
                                        final String str7 = title;
                                        final SongSelection songSelection = rememberSongSelection;
                                        rememberedValue7 = new Function1() { // from class: com.sonora.player.ui.browse.BrowseViewsKt$TrackListView$4$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj5) {
                                                LazyListIntervalContent ThemedList = (LazyListIntervalContent) obj5;
                                                Intrinsics.checkNotNullParameter(ThemedList, "$this$ThemedList");
                                                final PlayerController playerController2 = playerController;
                                                boolean z16 = z15;
                                                final TrackActions trackActions2 = trackActions;
                                                final String str8 = str7;
                                                if (z16) {
                                                    for (AlbumSection albumSection : (List) state4.getValue()) {
                                                        ListsKt.plainHeader$default(ThemedList, albumSection.title, "album:" + albumSection.albumKey);
                                                        ListsKt.m696plainItems2lqI77k$default(ThemedList, albumSection.entries, new CoroutineContextKt$$ExternalSyntheticLambda0(12), new ComposableLambdaImpl(-871905459, new SearchViewKt$SearchView$4$1$1$6(trackActions2, playerController2, str8, (Object) albumSection, 3), true));
                                                    }
                                                } else {
                                                    final State state5 = state3;
                                                    final String str9 = str6;
                                                    if (str9 != null) {
                                                        final List list = (List) state5.getValue();
                                                        CoroutineContextKt$$ExternalSyntheticLambda0 coroutineContextKt$$ExternalSyntheticLambda0 = new CoroutineContextKt$$ExternalSyntheticLambda0(13);
                                                        int size = list.size();
                                                        Latch$await$2$2 latch$await$2$2 = new Latch$await$2$2(coroutineContextKt$$ExternalSyntheticLambda0, 19, list);
                                                        ListsKt$sectionItems$$inlined$itemsIndexed$2 listsKt$sectionItems$$inlined$itemsIndexed$2 = new ListsKt$sectionItems$$inlined$itemsIndexed$2(1, list);
                                                        final MediaLibrary mediaLibrary4 = mediaLibrary3;
                                                        final SongSelection songSelection2 = songSelection;
                                                        final ReorderableLazyListState reorderableLazyListState2 = reorderableLazyListState;
                                                        final Theme theme3 = theme2;
                                                        ThemedList.items(size, latch$await$2$2, listsKt$sectionItems$$inlined$itemsIndexed$2, new ComposableLambdaImpl(-1091073711, new Function4() { // from class: com.sonora.player.ui.browse.BrowseViewsKt$TrackListView$4$invoke$lambda$6$lambda$5$$inlined$itemsIndexed$3
                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            {
                                                                super(4);
                                                            }

                                                            @Override // kotlin.jvm.functions.Function4
                                                            public final Object invoke(Object obj6, Object obj7, Object obj8, Object obj9) {
                                                                int i10;
                                                                LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj6;
                                                                final int intValue2 = ((Number) obj7).intValue();
                                                                ComposerImpl composerImpl3 = (ComposerImpl) obj8;
                                                                int intValue3 = ((Number) obj9).intValue();
                                                                if ((intValue3 & 6) == 0) {
                                                                    i10 = (composerImpl3.changed(lazyItemScopeImpl) ? 4 : 2) | intValue3;
                                                                } else {
                                                                    i10 = intValue3;
                                                                }
                                                                if ((intValue3 & 48) == 0) {
                                                                    i10 |= composerImpl3.changed(intValue2) ? 32 : 16;
                                                                }
                                                                int i11 = i10;
                                                                if ((i11 & 147) == 146 && composerImpl3.getSkipping()) {
                                                                    composerImpl3.skipToGroupEnd();
                                                                } else {
                                                                    final TrackEntry trackEntry = (TrackEntry) list.get(intValue2);
                                                                    composerImpl3.startReplaceGroup(1140478504);
                                                                    Long valueOf = Long.valueOf(trackEntry.key);
                                                                    final PlayerController playerController3 = playerController2;
                                                                    final MediaLibrary mediaLibrary5 = mediaLibrary4;
                                                                    final State state6 = state5;
                                                                    final Theme theme4 = theme3;
                                                                    final String str10 = str9;
                                                                    final SongSelection songSelection3 = songSelection2;
                                                                    final TrackActions trackActions3 = trackActions2;
                                                                    final String str11 = str8;
                                                                    DurationKt.ReorderableItem(lazyItemScopeImpl, reorderableLazyListState2, valueOf, null, false, null, ThreadMap_jvmKt.rememberComposableLambda(-1162365786, new Function4() { // from class: com.sonora.player.ui.browse.BrowseViewsKt$TrackListView$4$1$1$5$1
                                                                        @Override // kotlin.jvm.functions.Function4
                                                                        public final Object invoke(Object obj10, Object obj11, Object obj12, Object obj13) {
                                                                            int i12;
                                                                            ReorderableCollectionItemScopeImpl ReorderableItem = (ReorderableCollectionItemScopeImpl) obj10;
                                                                            boolean booleanValue = ((Boolean) obj11).booleanValue();
                                                                            ComposerImpl composerImpl4 = (ComposerImpl) obj12;
                                                                            int intValue4 = ((Number) obj13).intValue();
                                                                            Intrinsics.checkNotNullParameter(ReorderableItem, "$this$ReorderableItem");
                                                                            if ((intValue4 & 6) == 0) {
                                                                                i12 = (composerImpl4.changed(ReorderableItem) ? 4 : 2) | intValue4;
                                                                            } else {
                                                                                i12 = intValue4;
                                                                            }
                                                                            if ((intValue4 & 48) == 0) {
                                                                                i12 |= composerImpl4.changed(booleanValue) ? 32 : 16;
                                                                            }
                                                                            int i13 = i12 & 147;
                                                                            Unit unit = Unit.INSTANCE;
                                                                            if (i13 == 146 && composerImpl4.getSkipping()) {
                                                                                composerImpl4.skipToGroupEnd();
                                                                                return unit;
                                                                            }
                                                                            Theme theme5 = Theme.this;
                                                                            long j = booleanValue ? theme5.surfaceElevated : theme5.background;
                                                                            composerImpl4.startReplaceGroup(-2090474472);
                                                                            Object rememberedValue8 = composerImpl4.rememberedValue();
                                                                            Object obj14 = Composer$Companion.Empty;
                                                                            if (rememberedValue8 == obj14) {
                                                                                rememberedValue8 = BrowseViewsKt$TrackListView$4$1$1$5$1$handle$1$1.INSTANCE;
                                                                                composerImpl4.updateRememberedValue(rememberedValue8);
                                                                            }
                                                                            composerImpl4.end(false);
                                                                            Modifier draggableHandle$default = ImageLoaders.draggableHandle$default(ReorderableItem, (Function1) rememberedValue8);
                                                                            composerImpl4.startReplaceGroup(-2090472209);
                                                                            Object rememberedValue9 = composerImpl4.rememberedValue();
                                                                            if (rememberedValue9 == obj14) {
                                                                                rememberedValue9 = new BrowseViewsKt$TrackListView$4$1$1$5$1$handle$2$1(2, null);
                                                                                composerImpl4.updateRememberedValue(rememberedValue9);
                                                                            }
                                                                            composerImpl4.end(false);
                                                                            Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(draggableHandle$default, unit, (Function2) rememberedValue9);
                                                                            Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(SizeKt.FillWholeMaxWidth, j, ColorKt.RectangleShape);
                                                                            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl4, 0);
                                                                            int i14 = composerImpl4.compoundKeyHash;
                                                                            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl4.currentCompositionLocalScope();
                                                                            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl4, m34backgroundbw27NRU);
                                                                            ComposeUiNode.Companion.getClass();
                                                                            Function0 function0 = ComposeUiNode.Companion.Constructor;
                                                                            composerImpl4.startReusableNode();
                                                                            if (composerImpl4.inserting) {
                                                                                composerImpl4.createNode(function0);
                                                                            } else {
                                                                                composerImpl4.useNode();
                                                                            }
                                                                            AnchoredGroupPath.m237setimpl(composerImpl4, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                                                            AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                                                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                                                            if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl4.rememberedValue(), Integer.valueOf(i14))) {
                                                                                Scale$$ExternalSyntheticOutline0.m(i14, composerImpl4, i14, composeUiNode$Companion$SetModifier$1);
                                                                            }
                                                                            AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier, ComposeUiNode.Companion.SetModifier);
                                                                            composerImpl4.startReplaceGroup(1189569124);
                                                                            final MediaLibrary mediaLibrary6 = mediaLibrary5;
                                                                            boolean changedInstance3 = composerImpl4.changedInstance(mediaLibrary6);
                                                                            final String str12 = str10;
                                                                            boolean changed6 = changedInstance3 | composerImpl4.changed(str12);
                                                                            final TrackEntry trackEntry2 = trackEntry;
                                                                            boolean changed7 = changed6 | composerImpl4.changed(trackEntry2);
                                                                            Object rememberedValue10 = composerImpl4.rememberedValue();
                                                                            if (changed7 || rememberedValue10 == obj14) {
                                                                                rememberedValue10 = new Function0() { // from class: com.sonora.player.ui.browse.BrowseViewsKt$TrackListView$4$1$1$5$1$1$1$1
                                                                                    @Override // kotlin.jvm.functions.Function0
                                                                                    public final Object invoke() {
                                                                                        List list2;
                                                                                        List listOf = Dimension.listOf(Integer.valueOf(trackEntry2.slot));
                                                                                        MediaLibrary mediaLibrary7 = MediaLibrary.this;
                                                                                        String playlistId = str12;
                                                                                        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
                                                                                        SnapshotStateList snapshotStateList = mediaLibrary7._playlists;
                                                                                        ListIterator listIterator = snapshotStateList.listIterator();
                                                                                        int i15 = 0;
                                                                                        int i16 = 0;
                                                                                        while (true) {
                                                                                            ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
                                                                                            if (!itr.hasNext()) {
                                                                                                i16 = -1;
                                                                                                break;
                                                                                            }
                                                                                            if (Intrinsics.areEqual(((Playlist) itr.next()).id, playlistId)) {
                                                                                                break;
                                                                                            }
                                                                                            i16++;
                                                                                        }
                                                                                        if (i16 >= 0) {
                                                                                            Playlist playlist = (Playlist) snapshotStateList.get(i16);
                                                                                            List list3 = playlist.trackIds;
                                                                                            Intrinsics.checkNotNullParameter(list3, "list");
                                                                                            ArrayList arrayList = new ArrayList();
                                                                                            for (Object obj15 : listOf) {
                                                                                                int intValue5 = ((Number) obj15).intValue();
                                                                                                if (intValue5 >= 0 && intValue5 < list3.size()) {
                                                                                                    arrayList.add(obj15);
                                                                                                }
                                                                                            }
                                                                                            Set set = CollectionsKt.toSet(arrayList);
                                                                                            if (set.isEmpty()) {
                                                                                                list2 = list3;
                                                                                            } else {
                                                                                                ArrayList arrayList2 = new ArrayList();
                                                                                                for (Object obj16 : list3) {
                                                                                                    int i17 = i15 + 1;
                                                                                                    if (i15 < 0) {
                                                                                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                                                                                        throw null;
                                                                                                    }
                                                                                                    if (!set.contains(Integer.valueOf(i15))) {
                                                                                                        arrayList2.add(obj16);
                                                                                                    }
                                                                                                    i15 = i17;
                                                                                                }
                                                                                                list2 = arrayList2;
                                                                                            }
                                                                                            if (list2.size() != playlist.trackIds.size()) {
                                                                                                snapshotStateList.set(i16, Playlist.copy$default(playlist, null, list2, System.currentTimeMillis(), 43));
                                                                                                mediaLibrary7.save();
                                                                                            }
                                                                                        }
                                                                                        return Unit.INSTANCE;
                                                                                    }
                                                                                };
                                                                                composerImpl4.updateRememberedValue(rememberedValue10);
                                                                            }
                                                                            composerImpl4.end(false);
                                                                            DurationKt.m731SwipeToDeleteRowcd68TDI((Function0) rememberedValue10, null, !((Boolean) songSelection3.active$delegate.getValue()).booleanValue(), null, null, j, ThreadMap_jvmKt.rememberComposableLambda(1687515505, new BrowseViewsKt$FolderBrowserView$4(trackEntry2, trackActions3, playerController3, str11, state6, intValue2, pointerInput, Theme.this), composerImpl4), composerImpl4, 1572864, 26);
                                                                            DurationKt.m732ThemedDividerrAjV9yQ(null, 16, composerImpl4, 48, 1);
                                                                            composerImpl4.end(true);
                                                                            return unit;
                                                                        }
                                                                    }, composerImpl3), composerImpl3, (i11 & 14) | 1572864);
                                                                    composerImpl3.end(false);
                                                                }
                                                                return Unit.INSTANCE;
                                                            }
                                                        }, true));
                                                    } else {
                                                        ListsKt.m696plainItems2lqI77k$default(ThemedList, (List) state5.getValue(), new CoroutineContextKt$$ExternalSyntheticLambda0(14), new ComposableLambdaImpl(950807046, new SearchViewKt$SearchView$4$1$1$6(trackActions2, playerController2, str8, (Object) state5, 4), true));
                                                    }
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        };
                                        composerImpl2.updateRememberedValue(rememberedValue7);
                                    }
                                    composerImpl2.end(false);
                                    ListsKt.ThemedList(null, LazyListState.this, null, false, null, (Function1) rememberedValue7, composerImpl2, 0, 29);
                                }
                                return Unit.INSTANCE;
                            }
                        }, composerImpl), composerImpl, (i6 & 14) | 918552576 | ((i6 << 9) & 7168), 80);
                        Lifecycles.TrackActionsHost(rememberTrackActions, composerImpl, 0);
                        z11 = z9;
                        str2 = str3;
                        z12 = z13;
                    } else {
                        composerImpl.skipToGroupEnd();
                        z11 = z3;
                        z12 = z4;
                    }
                    endRestartGroup = composerImpl.endRestartGroup();
                    if (endRestartGroup == null) {
                        endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.browse.BrowseViewsKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                ((Integer) obj3).getClass();
                                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                                boolean z15 = z12;
                                ImageLoaders.TrackListView(title, trackIds, z11, str2, z15, (ComposerImpl) obj2, updateChangedFlags, i2);
                                return Unit.INSTANCE;
                            }
                        };
                        return;
                    }
                    return;
                }
                z4 = z2;
                i6 = i3;
                if ((i6 & 9363) == 9362) {
                }
                if (i9 == 0) {
                }
                if (i4 == 0) {
                }
                if (i5 == 0) {
                }
                library = App.getLibrary();
                final PlayerController player2 = App.getPlayer();
                final AppSettings settings2 = App.getSettings();
                final Theme theme2 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                final SongSelection rememberSongSelection2 = SongSelectionKt.rememberSongSelection(composerImpl);
                final TrackActions rememberTrackActions2 = Lifecycles.rememberTrackActions(rememberSongSelection2, composerImpl);
                Object[] objArr2 = new Object[0];
                composerImpl.startReplaceGroup(2078114306);
                rememberedValue = composerImpl.rememberedValue();
                obj = Composer$Companion.Empty;
                if (rememberedValue == obj) {
                }
                composerImpl.end(false);
                mutableState = (MutableState) MathHelpersKt.rememberSaveable(objArr2, null, (Function0) rememberedValue, composerImpl, 3072, 6);
                if (str3 == null) {
                }
                composerImpl.startReplaceGroup(2078117585);
                i7 = i6 & 7168;
                if (i7 != 2048) {
                }
                rememberedValue2 = composerImpl.rememberedValue();
                if (!z7) {
                }
                if (str3 == null) {
                }
                composerImpl.updateRememberedValue(slotKeys);
                rememberedValue2 = slotKeys;
                slotKeys2 = (SlotKeys) rememberedValue2;
                composerImpl.end(false);
                composerImpl.startReplaceGroup(2078125875);
                changed = composerImpl.changed(trackIds) | (i7 != 2048) | composerImpl.changed(z6);
                rememberedValue3 = composerImpl.rememberedValue();
                if (changed) {
                }
                final String str42 = str3;
                slotKeys3 = slotKeys2;
                i8 = i7;
                z8 = z6;
                mutableState2 = mutableState;
                mediaLibrary = library;
                z9 = z5;
                rememberedValue3 = AnchoredGroupPath.derivedStateOf(new Function0() { // from class: com.sonora.player.ui.browse.BrowseViewsKt$$ExternalSyntheticLambda22
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object, java.util.Map] */
                    /* JADX WARN: Type inference failed for: r11v20, types: [java.lang.Object, java.util.List] */
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        ArrayList arrayList;
                        Track track;
                        Long l;
                        long j;
                        Long l2;
                        Object obj2;
                        String str52 = str42;
                        List ids = trackIds;
                        SlotKeys slotKeys42 = slotKeys3;
                        boolean z142 = z6;
                        AppSettings appSettings = settings2;
                        MediaLibrary mediaLibrary22 = library;
                        MutableState mutableState3 = mutableState2;
                        if (str52 != null) {
                            ListIterator listIterator = mediaLibrary22.playlists.listIterator();
                            while (true) {
                                ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
                                if (!itr.hasNext()) {
                                    obj2 = null;
                                    break;
                                }
                                obj2 = itr.next();
                                if (Intrinsics.areEqual(((Playlist) obj2).id, str52)) {
                                    break;
                                }
                            }
                            Playlist playlist = (Playlist) obj2;
                            List list = playlist != null ? playlist.trackIds : null;
                            if (list != null) {
                                ids = list;
                            }
                        }
                        HashSet hashSet = str52 == null ? new HashSet() : null;
                        if (slotKeys42 != null) {
                            synchronized (slotKeys42) {
                                Intrinsics.checkNotNullParameter(ids, "live");
                                if (ids.size() == slotKeys42.ids.size() && ids.equals(slotKeys42.ids)) {
                                    arrayList = slotKeys42.keys;
                                } else {
                                    HashMap hashMap = new HashMap();
                                    int size = slotKeys42.ids.size();
                                    for (int i10 = 0; i10 < size; i10++) {
                                        Object obj3 = slotKeys42.ids.get(i10);
                                        Object obj4 = hashMap.get(obj3);
                                        if (obj4 == null) {
                                            obj4 = new ArrayDeque();
                                            hashMap.put(obj3, obj4);
                                        }
                                        ((ArrayDeque) obj4).addLast(slotKeys42.keys.get(i10));
                                    }
                                    ArrayList arrayList2 = new ArrayList(ids.size());
                                    Iterator it = ids.iterator();
                                    while (it.hasNext()) {
                                        ArrayDeque arrayDeque = (ArrayDeque) hashMap.get((String) it.next());
                                        if (arrayDeque == null || (l2 = (Long) arrayDeque.removeFirstOrNull()) == null) {
                                            j = slotKeys42.next;
                                            slotKeys42.next = 1 + j;
                                        } else {
                                            j = l2.longValue();
                                        }
                                        arrayList2.add(Long.valueOf(j));
                                    }
                                    slotKeys42.ids = CollectionsKt.toList(ids);
                                    slotKeys42.keys = arrayList2;
                                    arrayList = arrayList2;
                                }
                            }
                        } else {
                            arrayList = null;
                        }
                        String query = (String) mutableState3.getValue();
                        TrackSort trackSort = z142 ? (TrackSort) appSettings.trackSort$delegate.getValue(AppSettings.$$delegatedProperties[79]) : null;
                        boolean booleanValue = ((Boolean) appSettings.trackSortAscending$delegate.getValue(AppSettings.$$delegatedProperties[80])).booleanValue();
                        Intrinsics.checkNotNullParameter(ids, "ids");
                        Intrinsics.checkNotNullParameter(query, "query");
                        ArrayList arrayList3 = new ArrayList(ids.size());
                        int size2 = ids.size();
                        for (int i11 = 0; i11 < size2; i11++) {
                            String id = (String) ids.get(i11);
                            Intrinsics.checkNotNullParameter(id, "id");
                            if (hashSet == null) {
                                track = mediaLibrary22.track(id);
                            } else {
                                String str6 = (String) mediaLibrary22.keeperOfHidden.get(id);
                                if (str6 != null) {
                                    id = str6;
                                }
                                track = mediaLibrary22.track(id);
                                if (track == null || !hashSet.add(track.id)) {
                                    track = null;
                                }
                            }
                            if (track != null) {
                                arrayList3.add(new TrackEntry(i11, (arrayList == null || (l = (Long) CollectionsKt.getOrNull(i11, arrayList)) == null) ? i11 : l.longValue(), track));
                            }
                        }
                        if (query.length() > 0) {
                            ArrayList arrayList4 = new ArrayList();
                            Iterator it2 = arrayList3.iterator();
                            while (it2.hasNext()) {
                                Object next = it2.next();
                                Track track2 = ((TrackEntry) next).track;
                                if (StringsKt.contains(track2.getDisplayTitle(), query, true) || StringsKt.contains(track2.getDisplayArtist(), query, true) || StringsKt.contains(track2.getDisplayAlbum(), query, true)) {
                                    arrayList4.add(next);
                                }
                            }
                            arrayList3 = arrayList4;
                        }
                        return trackSort != null ? BrowseLogic.sorted(arrayList3, trackSort, booleanValue, new ID3TagWriter$$ExternalSyntheticLambda3(13)) : arrayList3;
                    }
                });
                composerImpl.updateRememberedValue(rememberedValue3);
                final State state3 = (State) rememberedValue3;
                composerImpl.end(false);
                composerImpl.startReplaceGroup(2078158636);
                if ((i6 & 896) != 256) {
                }
                rememberedValue4 = composerImpl.rememberedValue();
                if (!z10) {
                }
                rememberedValue4 = AnchoredGroupPath.derivedStateOf(new MenuBuilder$$ExternalSyntheticLambda0(z9, state3, 1));
                composerImpl.updateRememberedValue(rememberedValue4);
                final State state22 = (State) rememberedValue4;
                composerImpl.end(false);
                final LazyListState rememberLazyListState2 = LazyListStateKt.rememberLazyListState(composerImpl);
                MutableState rememberUpdatedState2 = AnchoredGroupPath.rememberUpdatedState((List) state3.getValue(), composerImpl);
                PaddingValuesImpl m86PaddingValuesa9UjIt4$default2 = OffsetKt.m86PaddingValuesa9UjIt4$default(0.0f, ((Dp) composerImpl.consume(SonoraThemeKt.LocalMiniPlayerClearance)).value, 7);
                composerImpl.startReplaceGroup(2078177384);
                SlotKeys slotKeys42 = slotKeys3;
                final MediaLibrary mediaLibrary22 = mediaLibrary;
                changed2 = (i8 != 2048) | composerImpl.changed(rememberUpdatedState2) | composerImpl.changedInstance(slotKeys42) | composerImpl.changedInstance(mediaLibrary22);
                rememberedValue5 = composerImpl.rememberedValue();
                if (!changed2) {
                }
                rememberedValue5 = new BrowseViewsKt$TrackListView$reorderState$1$1(str3, slotKeys42, mediaLibrary22, rememberUpdatedState2, null);
                composerImpl.updateRememberedValue(rememberedValue5);
                composerImpl.end(false);
                final ReorderableLazyListState m741rememberReorderableLazyListStateTN_CM5M2 = DurationKt.m741rememberReorderableLazyListStateTN_CM5M(rememberLazyListState2, m86PaddingValuesa9UjIt4$default2, (Function4) rememberedValue5, composerImpl, 12);
                composerImpl.startReplaceGroup(2078199371);
                changed3 = composerImpl.changed(state3);
                rememberedValue6 = composerImpl.rememberedValue();
                if (!changed3) {
                }
                rememberedValue6 = new BrowseViewsKt$$ExternalSyntheticLambda4(state3, 2);
                composerImpl.updateRememberedValue(rememberedValue6);
                composerImpl.end(false);
                final boolean z142 = z9;
                final String str52 = str3;
                SongSelectionKt.SelectableScaffold(title, rememberSongSelection2, (Function0) rememberedValue6, title, false, !((List) state3.getValue()).isEmpty(), null, ThreadMap_jvmKt.rememberComposableLambda(-1007529254, new DspPartsKt$ToggleCard$1(state3, player2, settings2, title, z8), composerImpl), ThreadMap_jvmKt.rememberComposableLambda(-1159687165, new QueueViewKt$QueueTab$1(mutableState2, 5), composerImpl), ThreadMap_jvmKt.rememberComposableLambda(-246143029, new Function3() { // from class: com.sonora.player.ui.browse.BrowseViewsKt$TrackListView$4
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        BoxScope SelectableScaffold = (BoxScope) obj2;
                        ComposerImpl composerImpl2 = (ComposerImpl) obj3;
                        int intValue = ((Number) obj4).intValue();
                        Intrinsics.checkNotNullParameter(SelectableScaffold, "$this$SelectableScaffold");
                        if ((intValue & 17) == 16 && composerImpl2.getSkipping()) {
                            composerImpl2.skipToGroupEnd();
                        } else {
                            composerImpl2.startReplaceGroup(-1268881916);
                            boolean changed4 = composerImpl2.changed(z142) | composerImpl2.changed(state22) | composerImpl2.changed(rememberTrackActions2);
                            final PlayerController playerController = player2;
                            boolean changedInstance = changed4 | composerImpl2.changedInstance(playerController) | composerImpl2.changed(title) | composerImpl2.changed(str52);
                            final State state32 = state3;
                            boolean changed5 = changedInstance | composerImpl2.changed(state32) | composerImpl2.changed(m741rememberReorderableLazyListStateTN_CM5M2) | composerImpl2.changed(theme2);
                            final MediaLibrary mediaLibrary3 = mediaLibrary22;
                            boolean changedInstance2 = changed5 | composerImpl2.changedInstance(mediaLibrary3) | composerImpl2.changed(rememberSongSelection2);
                            Object rememberedValue7 = composerImpl2.rememberedValue();
                            if (changedInstance2 || rememberedValue7 == Composer$Companion.Empty) {
                                final ReorderableLazyListState reorderableLazyListState = m741rememberReorderableLazyListStateTN_CM5M2;
                                final Theme theme22 = theme2;
                                final boolean z15 = z142;
                                final String str6 = str52;
                                final State state4 = state22;
                                final TrackActions trackActions = rememberTrackActions2;
                                final String str7 = title;
                                final SongSelection songSelection = rememberSongSelection2;
                                rememberedValue7 = new Function1() { // from class: com.sonora.player.ui.browse.BrowseViewsKt$TrackListView$4$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj5) {
                                        LazyListIntervalContent ThemedList = (LazyListIntervalContent) obj5;
                                        Intrinsics.checkNotNullParameter(ThemedList, "$this$ThemedList");
                                        final PlayerController playerController2 = playerController;
                                        boolean z16 = z15;
                                        final TrackActions trackActions2 = trackActions;
                                        final String str8 = str7;
                                        if (z16) {
                                            for (AlbumSection albumSection : (List) state4.getValue()) {
                                                ListsKt.plainHeader$default(ThemedList, albumSection.title, "album:" + albumSection.albumKey);
                                                ListsKt.m696plainItems2lqI77k$default(ThemedList, albumSection.entries, new CoroutineContextKt$$ExternalSyntheticLambda0(12), new ComposableLambdaImpl(-871905459, new SearchViewKt$SearchView$4$1$1$6(trackActions2, playerController2, str8, (Object) albumSection, 3), true));
                                            }
                                        } else {
                                            final State state5 = state32;
                                            final String str9 = str6;
                                            if (str9 != null) {
                                                final List list = (List) state5.getValue();
                                                CoroutineContextKt$$ExternalSyntheticLambda0 coroutineContextKt$$ExternalSyntheticLambda0 = new CoroutineContextKt$$ExternalSyntheticLambda0(13);
                                                int size = list.size();
                                                Latch$await$2$2 latch$await$2$2 = new Latch$await$2$2(coroutineContextKt$$ExternalSyntheticLambda0, 19, list);
                                                ListsKt$sectionItems$$inlined$itemsIndexed$2 listsKt$sectionItems$$inlined$itemsIndexed$2 = new ListsKt$sectionItems$$inlined$itemsIndexed$2(1, list);
                                                final MediaLibrary mediaLibrary4 = mediaLibrary3;
                                                final SongSelection songSelection2 = songSelection;
                                                final ReorderableLazyListState reorderableLazyListState2 = reorderableLazyListState;
                                                final Theme theme3 = theme22;
                                                ThemedList.items(size, latch$await$2$2, listsKt$sectionItems$$inlined$itemsIndexed$2, new ComposableLambdaImpl(-1091073711, new Function4() { // from class: com.sonora.player.ui.browse.BrowseViewsKt$TrackListView$4$invoke$lambda$6$lambda$5$$inlined$itemsIndexed$3
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(4);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function4
                                                    public final Object invoke(Object obj6, Object obj7, Object obj8, Object obj9) {
                                                        int i10;
                                                        LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj6;
                                                        final int intValue2 = ((Number) obj7).intValue();
                                                        ComposerImpl composerImpl3 = (ComposerImpl) obj8;
                                                        int intValue3 = ((Number) obj9).intValue();
                                                        if ((intValue3 & 6) == 0) {
                                                            i10 = (composerImpl3.changed(lazyItemScopeImpl) ? 4 : 2) | intValue3;
                                                        } else {
                                                            i10 = intValue3;
                                                        }
                                                        if ((intValue3 & 48) == 0) {
                                                            i10 |= composerImpl3.changed(intValue2) ? 32 : 16;
                                                        }
                                                        int i11 = i10;
                                                        if ((i11 & 147) == 146 && composerImpl3.getSkipping()) {
                                                            composerImpl3.skipToGroupEnd();
                                                        } else {
                                                            final TrackEntry trackEntry = (TrackEntry) list.get(intValue2);
                                                            composerImpl3.startReplaceGroup(1140478504);
                                                            Long valueOf = Long.valueOf(trackEntry.key);
                                                            final PlayerController playerController3 = playerController2;
                                                            final MediaLibrary mediaLibrary5 = mediaLibrary4;
                                                            final State state6 = state5;
                                                            final Theme theme4 = theme3;
                                                            final String str10 = str9;
                                                            final SongSelection songSelection3 = songSelection2;
                                                            final TrackActions trackActions3 = trackActions2;
                                                            final String str11 = str8;
                                                            DurationKt.ReorderableItem(lazyItemScopeImpl, reorderableLazyListState2, valueOf, null, false, null, ThreadMap_jvmKt.rememberComposableLambda(-1162365786, new Function4() { // from class: com.sonora.player.ui.browse.BrowseViewsKt$TrackListView$4$1$1$5$1
                                                                @Override // kotlin.jvm.functions.Function4
                                                                public final Object invoke(Object obj10, Object obj11, Object obj12, Object obj13) {
                                                                    int i12;
                                                                    ReorderableCollectionItemScopeImpl ReorderableItem = (ReorderableCollectionItemScopeImpl) obj10;
                                                                    boolean booleanValue = ((Boolean) obj11).booleanValue();
                                                                    ComposerImpl composerImpl4 = (ComposerImpl) obj12;
                                                                    int intValue4 = ((Number) obj13).intValue();
                                                                    Intrinsics.checkNotNullParameter(ReorderableItem, "$this$ReorderableItem");
                                                                    if ((intValue4 & 6) == 0) {
                                                                        i12 = (composerImpl4.changed(ReorderableItem) ? 4 : 2) | intValue4;
                                                                    } else {
                                                                        i12 = intValue4;
                                                                    }
                                                                    if ((intValue4 & 48) == 0) {
                                                                        i12 |= composerImpl4.changed(booleanValue) ? 32 : 16;
                                                                    }
                                                                    int i13 = i12 & 147;
                                                                    Unit unit = Unit.INSTANCE;
                                                                    if (i13 == 146 && composerImpl4.getSkipping()) {
                                                                        composerImpl4.skipToGroupEnd();
                                                                        return unit;
                                                                    }
                                                                    Theme theme5 = Theme.this;
                                                                    long j = booleanValue ? theme5.surfaceElevated : theme5.background;
                                                                    composerImpl4.startReplaceGroup(-2090474472);
                                                                    Object rememberedValue8 = composerImpl4.rememberedValue();
                                                                    Object obj14 = Composer$Companion.Empty;
                                                                    if (rememberedValue8 == obj14) {
                                                                        rememberedValue8 = BrowseViewsKt$TrackListView$4$1$1$5$1$handle$1$1.INSTANCE;
                                                                        composerImpl4.updateRememberedValue(rememberedValue8);
                                                                    }
                                                                    composerImpl4.end(false);
                                                                    Modifier draggableHandle$default = ImageLoaders.draggableHandle$default(ReorderableItem, (Function1) rememberedValue8);
                                                                    composerImpl4.startReplaceGroup(-2090472209);
                                                                    Object rememberedValue9 = composerImpl4.rememberedValue();
                                                                    if (rememberedValue9 == obj14) {
                                                                        rememberedValue9 = new BrowseViewsKt$TrackListView$4$1$1$5$1$handle$2$1(2, null);
                                                                        composerImpl4.updateRememberedValue(rememberedValue9);
                                                                    }
                                                                    composerImpl4.end(false);
                                                                    Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(draggableHandle$default, unit, (Function2) rememberedValue9);
                                                                    Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(SizeKt.FillWholeMaxWidth, j, ColorKt.RectangleShape);
                                                                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl4, 0);
                                                                    int i14 = composerImpl4.compoundKeyHash;
                                                                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl4.currentCompositionLocalScope();
                                                                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl4, m34backgroundbw27NRU);
                                                                    ComposeUiNode.Companion.getClass();
                                                                    Function0 function0 = ComposeUiNode.Companion.Constructor;
                                                                    composerImpl4.startReusableNode();
                                                                    if (composerImpl4.inserting) {
                                                                        composerImpl4.createNode(function0);
                                                                    } else {
                                                                        composerImpl4.useNode();
                                                                    }
                                                                    AnchoredGroupPath.m237setimpl(composerImpl4, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                                                    AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                                                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                                                    if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl4.rememberedValue(), Integer.valueOf(i14))) {
                                                                        Scale$$ExternalSyntheticOutline0.m(i14, composerImpl4, i14, composeUiNode$Companion$SetModifier$1);
                                                                    }
                                                                    AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier, ComposeUiNode.Companion.SetModifier);
                                                                    composerImpl4.startReplaceGroup(1189569124);
                                                                    final MediaLibrary mediaLibrary6 = mediaLibrary5;
                                                                    boolean changedInstance3 = composerImpl4.changedInstance(mediaLibrary6);
                                                                    final String str12 = str10;
                                                                    boolean changed6 = changedInstance3 | composerImpl4.changed(str12);
                                                                    final TrackEntry trackEntry2 = trackEntry;
                                                                    boolean changed7 = changed6 | composerImpl4.changed(trackEntry2);
                                                                    Object rememberedValue10 = composerImpl4.rememberedValue();
                                                                    if (changed7 || rememberedValue10 == obj14) {
                                                                        rememberedValue10 = new Function0() { // from class: com.sonora.player.ui.browse.BrowseViewsKt$TrackListView$4$1$1$5$1$1$1$1
                                                                            @Override // kotlin.jvm.functions.Function0
                                                                            public final Object invoke() {
                                                                                List list2;
                                                                                List listOf = Dimension.listOf(Integer.valueOf(trackEntry2.slot));
                                                                                MediaLibrary mediaLibrary7 = MediaLibrary.this;
                                                                                String playlistId = str12;
                                                                                Intrinsics.checkNotNullParameter(playlistId, "playlistId");
                                                                                SnapshotStateList snapshotStateList = mediaLibrary7._playlists;
                                                                                ListIterator listIterator = snapshotStateList.listIterator();
                                                                                int i15 = 0;
                                                                                int i16 = 0;
                                                                                while (true) {
                                                                                    ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
                                                                                    if (!itr.hasNext()) {
                                                                                        i16 = -1;
                                                                                        break;
                                                                                    }
                                                                                    if (Intrinsics.areEqual(((Playlist) itr.next()).id, playlistId)) {
                                                                                        break;
                                                                                    }
                                                                                    i16++;
                                                                                }
                                                                                if (i16 >= 0) {
                                                                                    Playlist playlist = (Playlist) snapshotStateList.get(i16);
                                                                                    List list3 = playlist.trackIds;
                                                                                    Intrinsics.checkNotNullParameter(list3, "list");
                                                                                    ArrayList arrayList = new ArrayList();
                                                                                    for (Object obj15 : listOf) {
                                                                                        int intValue5 = ((Number) obj15).intValue();
                                                                                        if (intValue5 >= 0 && intValue5 < list3.size()) {
                                                                                            arrayList.add(obj15);
                                                                                        }
                                                                                    }
                                                                                    Set set = CollectionsKt.toSet(arrayList);
                                                                                    if (set.isEmpty()) {
                                                                                        list2 = list3;
                                                                                    } else {
                                                                                        ArrayList arrayList2 = new ArrayList();
                                                                                        for (Object obj16 : list3) {
                                                                                            int i17 = i15 + 1;
                                                                                            if (i15 < 0) {
                                                                                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                                                                                                throw null;
                                                                                            }
                                                                                            if (!set.contains(Integer.valueOf(i15))) {
                                                                                                arrayList2.add(obj16);
                                                                                            }
                                                                                            i15 = i17;
                                                                                        }
                                                                                        list2 = arrayList2;
                                                                                    }
                                                                                    if (list2.size() != playlist.trackIds.size()) {
                                                                                        snapshotStateList.set(i16, Playlist.copy$default(playlist, null, list2, System.currentTimeMillis(), 43));
                                                                                        mediaLibrary7.save();
                                                                                    }
                                                                                }
                                                                                return Unit.INSTANCE;
                                                                            }
                                                                        };
                                                                        composerImpl4.updateRememberedValue(rememberedValue10);
                                                                    }
                                                                    composerImpl4.end(false);
                                                                    DurationKt.m731SwipeToDeleteRowcd68TDI((Function0) rememberedValue10, null, !((Boolean) songSelection3.active$delegate.getValue()).booleanValue(), null, null, j, ThreadMap_jvmKt.rememberComposableLambda(1687515505, new BrowseViewsKt$FolderBrowserView$4(trackEntry2, trackActions3, playerController3, str11, state6, intValue2, pointerInput, Theme.this), composerImpl4), composerImpl4, 1572864, 26);
                                                                    DurationKt.m732ThemedDividerrAjV9yQ(null, 16, composerImpl4, 48, 1);
                                                                    composerImpl4.end(true);
                                                                    return unit;
                                                                }
                                                            }, composerImpl3), composerImpl3, (i11 & 14) | 1572864);
                                                            composerImpl3.end(false);
                                                        }
                                                        return Unit.INSTANCE;
                                                    }
                                                }, true));
                                            } else {
                                                ListsKt.m696plainItems2lqI77k$default(ThemedList, (List) state5.getValue(), new CoroutineContextKt$$ExternalSyntheticLambda0(14), new ComposableLambdaImpl(950807046, new SearchViewKt$SearchView$4$1$1$6(trackActions2, playerController2, str8, (Object) state5, 4), true));
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerImpl2.updateRememberedValue(rememberedValue7);
                            }
                            composerImpl2.end(false);
                            ListsKt.ThemedList(null, LazyListState.this, null, false, null, (Function1) rememberedValue7, composerImpl2, 0, 29);
                        }
                        return Unit.INSTANCE;
                    }
                }, composerImpl), composerImpl, (i6 & 14) | 918552576 | ((i6 << 9) & 7168), 80);
                Lifecycles.TrackActionsHost(rememberTrackActions2, composerImpl, 0);
                z11 = z9;
                str2 = str3;
                z12 = z13;
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            str2 = str;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            z4 = z2;
            i6 = i3;
            if ((i6 & 9363) == 9362) {
            }
            if (i9 == 0) {
            }
            if (i4 == 0) {
            }
            if (i5 == 0) {
            }
            library = App.getLibrary();
            final PlayerController player22 = App.getPlayer();
            final AppSettings settings22 = App.getSettings();
            final Theme theme22 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            final SongSelection rememberSongSelection22 = SongSelectionKt.rememberSongSelection(composerImpl);
            final TrackActions rememberTrackActions22 = Lifecycles.rememberTrackActions(rememberSongSelection22, composerImpl);
            Object[] objArr22 = new Object[0];
            composerImpl.startReplaceGroup(2078114306);
            rememberedValue = composerImpl.rememberedValue();
            obj = Composer$Companion.Empty;
            if (rememberedValue == obj) {
            }
            composerImpl.end(false);
            mutableState = (MutableState) MathHelpersKt.rememberSaveable(objArr22, null, (Function0) rememberedValue, composerImpl, 3072, 6);
            if (str3 == null) {
            }
            composerImpl.startReplaceGroup(2078117585);
            i7 = i6 & 7168;
            if (i7 != 2048) {
            }
            rememberedValue2 = composerImpl.rememberedValue();
            if (!z7) {
            }
            if (str3 == null) {
            }
            composerImpl.updateRememberedValue(slotKeys);
            rememberedValue2 = slotKeys;
            slotKeys2 = (SlotKeys) rememberedValue2;
            composerImpl.end(false);
            composerImpl.startReplaceGroup(2078125875);
            changed = composerImpl.changed(trackIds) | (i7 != 2048) | composerImpl.changed(z6);
            rememberedValue3 = composerImpl.rememberedValue();
            if (changed) {
            }
            final String str422 = str3;
            slotKeys3 = slotKeys2;
            i8 = i7;
            z8 = z6;
            mutableState2 = mutableState;
            mediaLibrary = library;
            z9 = z5;
            rememberedValue3 = AnchoredGroupPath.derivedStateOf(new Function0() { // from class: com.sonora.player.ui.browse.BrowseViewsKt$$ExternalSyntheticLambda22
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object, java.util.Map] */
                /* JADX WARN: Type inference failed for: r11v20, types: [java.lang.Object, java.util.List] */
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    ArrayList arrayList;
                    Track track;
                    Long l;
                    long j;
                    Long l2;
                    Object obj2;
                    String str522 = str422;
                    List ids = trackIds;
                    SlotKeys slotKeys422 = slotKeys3;
                    boolean z1422 = z6;
                    AppSettings appSettings = settings22;
                    MediaLibrary mediaLibrary222 = library;
                    MutableState mutableState3 = mutableState2;
                    if (str522 != null) {
                        ListIterator listIterator = mediaLibrary222.playlists.listIterator();
                        while (true) {
                            ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
                            if (!itr.hasNext()) {
                                obj2 = null;
                                break;
                            }
                            obj2 = itr.next();
                            if (Intrinsics.areEqual(((Playlist) obj2).id, str522)) {
                                break;
                            }
                        }
                        Playlist playlist = (Playlist) obj2;
                        List list = playlist != null ? playlist.trackIds : null;
                        if (list != null) {
                            ids = list;
                        }
                    }
                    HashSet hashSet = str522 == null ? new HashSet() : null;
                    if (slotKeys422 != null) {
                        synchronized (slotKeys422) {
                            Intrinsics.checkNotNullParameter(ids, "live");
                            if (ids.size() == slotKeys422.ids.size() && ids.equals(slotKeys422.ids)) {
                                arrayList = slotKeys422.keys;
                            } else {
                                HashMap hashMap = new HashMap();
                                int size = slotKeys422.ids.size();
                                for (int i10 = 0; i10 < size; i10++) {
                                    Object obj3 = slotKeys422.ids.get(i10);
                                    Object obj4 = hashMap.get(obj3);
                                    if (obj4 == null) {
                                        obj4 = new ArrayDeque();
                                        hashMap.put(obj3, obj4);
                                    }
                                    ((ArrayDeque) obj4).addLast(slotKeys422.keys.get(i10));
                                }
                                ArrayList arrayList2 = new ArrayList(ids.size());
                                Iterator it = ids.iterator();
                                while (it.hasNext()) {
                                    ArrayDeque arrayDeque = (ArrayDeque) hashMap.get((String) it.next());
                                    if (arrayDeque == null || (l2 = (Long) arrayDeque.removeFirstOrNull()) == null) {
                                        j = slotKeys422.next;
                                        slotKeys422.next = 1 + j;
                                    } else {
                                        j = l2.longValue();
                                    }
                                    arrayList2.add(Long.valueOf(j));
                                }
                                slotKeys422.ids = CollectionsKt.toList(ids);
                                slotKeys422.keys = arrayList2;
                                arrayList = arrayList2;
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    String query = (String) mutableState3.getValue();
                    TrackSort trackSort = z1422 ? (TrackSort) appSettings.trackSort$delegate.getValue(AppSettings.$$delegatedProperties[79]) : null;
                    boolean booleanValue = ((Boolean) appSettings.trackSortAscending$delegate.getValue(AppSettings.$$delegatedProperties[80])).booleanValue();
                    Intrinsics.checkNotNullParameter(ids, "ids");
                    Intrinsics.checkNotNullParameter(query, "query");
                    ArrayList arrayList3 = new ArrayList(ids.size());
                    int size2 = ids.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        String id = (String) ids.get(i11);
                        Intrinsics.checkNotNullParameter(id, "id");
                        if (hashSet == null) {
                            track = mediaLibrary222.track(id);
                        } else {
                            String str6 = (String) mediaLibrary222.keeperOfHidden.get(id);
                            if (str6 != null) {
                                id = str6;
                            }
                            track = mediaLibrary222.track(id);
                            if (track == null || !hashSet.add(track.id)) {
                                track = null;
                            }
                        }
                        if (track != null) {
                            arrayList3.add(new TrackEntry(i11, (arrayList == null || (l = (Long) CollectionsKt.getOrNull(i11, arrayList)) == null) ? i11 : l.longValue(), track));
                        }
                    }
                    if (query.length() > 0) {
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            Track track2 = ((TrackEntry) next).track;
                            if (StringsKt.contains(track2.getDisplayTitle(), query, true) || StringsKt.contains(track2.getDisplayArtist(), query, true) || StringsKt.contains(track2.getDisplayAlbum(), query, true)) {
                                arrayList4.add(next);
                            }
                        }
                        arrayList3 = arrayList4;
                    }
                    return trackSort != null ? BrowseLogic.sorted(arrayList3, trackSort, booleanValue, new ID3TagWriter$$ExternalSyntheticLambda3(13)) : arrayList3;
                }
            });
            composerImpl.updateRememberedValue(rememberedValue3);
            final State state32 = (State) rememberedValue3;
            composerImpl.end(false);
            composerImpl.startReplaceGroup(2078158636);
            if ((i6 & 896) != 256) {
            }
            rememberedValue4 = composerImpl.rememberedValue();
            if (!z10) {
            }
            rememberedValue4 = AnchoredGroupPath.derivedStateOf(new MenuBuilder$$ExternalSyntheticLambda0(z9, state32, 1));
            composerImpl.updateRememberedValue(rememberedValue4);
            final State state222 = (State) rememberedValue4;
            composerImpl.end(false);
            final LazyListState rememberLazyListState22 = LazyListStateKt.rememberLazyListState(composerImpl);
            MutableState rememberUpdatedState22 = AnchoredGroupPath.rememberUpdatedState((List) state32.getValue(), composerImpl);
            PaddingValuesImpl m86PaddingValuesa9UjIt4$default22 = OffsetKt.m86PaddingValuesa9UjIt4$default(0.0f, ((Dp) composerImpl.consume(SonoraThemeKt.LocalMiniPlayerClearance)).value, 7);
            composerImpl.startReplaceGroup(2078177384);
            SlotKeys slotKeys422 = slotKeys3;
            final MediaLibrary mediaLibrary222 = mediaLibrary;
            changed2 = (i8 != 2048) | composerImpl.changed(rememberUpdatedState22) | composerImpl.changedInstance(slotKeys422) | composerImpl.changedInstance(mediaLibrary222);
            rememberedValue5 = composerImpl.rememberedValue();
            if (!changed2) {
            }
            rememberedValue5 = new BrowseViewsKt$TrackListView$reorderState$1$1(str3, slotKeys422, mediaLibrary222, rememberUpdatedState22, null);
            composerImpl.updateRememberedValue(rememberedValue5);
            composerImpl.end(false);
            final ReorderableLazyListState m741rememberReorderableLazyListStateTN_CM5M22 = DurationKt.m741rememberReorderableLazyListStateTN_CM5M(rememberLazyListState22, m86PaddingValuesa9UjIt4$default22, (Function4) rememberedValue5, composerImpl, 12);
            composerImpl.startReplaceGroup(2078199371);
            changed3 = composerImpl.changed(state32);
            rememberedValue6 = composerImpl.rememberedValue();
            if (!changed3) {
            }
            rememberedValue6 = new BrowseViewsKt$$ExternalSyntheticLambda4(state32, 2);
            composerImpl.updateRememberedValue(rememberedValue6);
            composerImpl.end(false);
            final boolean z1422 = z9;
            final String str522 = str3;
            SongSelectionKt.SelectableScaffold(title, rememberSongSelection22, (Function0) rememberedValue6, title, false, !((List) state32.getValue()).isEmpty(), null, ThreadMap_jvmKt.rememberComposableLambda(-1007529254, new DspPartsKt$ToggleCard$1(state32, player22, settings22, title, z8), composerImpl), ThreadMap_jvmKt.rememberComposableLambda(-1159687165, new QueueViewKt$QueueTab$1(mutableState2, 5), composerImpl), ThreadMap_jvmKt.rememberComposableLambda(-246143029, new Function3() { // from class: com.sonora.player.ui.browse.BrowseViewsKt$TrackListView$4
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    BoxScope SelectableScaffold = (BoxScope) obj2;
                    ComposerImpl composerImpl2 = (ComposerImpl) obj3;
                    int intValue = ((Number) obj4).intValue();
                    Intrinsics.checkNotNullParameter(SelectableScaffold, "$this$SelectableScaffold");
                    if ((intValue & 17) == 16 && composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    } else {
                        composerImpl2.startReplaceGroup(-1268881916);
                        boolean changed4 = composerImpl2.changed(z1422) | composerImpl2.changed(state222) | composerImpl2.changed(rememberTrackActions22);
                        final PlayerController playerController = player22;
                        boolean changedInstance = changed4 | composerImpl2.changedInstance(playerController) | composerImpl2.changed(title) | composerImpl2.changed(str522);
                        final State state322 = state32;
                        boolean changed5 = changedInstance | composerImpl2.changed(state322) | composerImpl2.changed(m741rememberReorderableLazyListStateTN_CM5M22) | composerImpl2.changed(theme22);
                        final MediaLibrary mediaLibrary3 = mediaLibrary222;
                        boolean changedInstance2 = changed5 | composerImpl2.changedInstance(mediaLibrary3) | composerImpl2.changed(rememberSongSelection22);
                        Object rememberedValue7 = composerImpl2.rememberedValue();
                        if (changedInstance2 || rememberedValue7 == Composer$Companion.Empty) {
                            final ReorderableLazyListState reorderableLazyListState = m741rememberReorderableLazyListStateTN_CM5M22;
                            final Theme theme222 = theme22;
                            final boolean z15 = z1422;
                            final String str6 = str522;
                            final State state4 = state222;
                            final TrackActions trackActions = rememberTrackActions22;
                            final String str7 = title;
                            final SongSelection songSelection = rememberSongSelection22;
                            rememberedValue7 = new Function1() { // from class: com.sonora.player.ui.browse.BrowseViewsKt$TrackListView$4$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj5) {
                                    LazyListIntervalContent ThemedList = (LazyListIntervalContent) obj5;
                                    Intrinsics.checkNotNullParameter(ThemedList, "$this$ThemedList");
                                    final PlayerController playerController2 = playerController;
                                    boolean z16 = z15;
                                    final TrackActions trackActions2 = trackActions;
                                    final String str8 = str7;
                                    if (z16) {
                                        for (AlbumSection albumSection : (List) state4.getValue()) {
                                            ListsKt.plainHeader$default(ThemedList, albumSection.title, "album:" + albumSection.albumKey);
                                            ListsKt.m696plainItems2lqI77k$default(ThemedList, albumSection.entries, new CoroutineContextKt$$ExternalSyntheticLambda0(12), new ComposableLambdaImpl(-871905459, new SearchViewKt$SearchView$4$1$1$6(trackActions2, playerController2, str8, (Object) albumSection, 3), true));
                                        }
                                    } else {
                                        final State state5 = state322;
                                        final String str9 = str6;
                                        if (str9 != null) {
                                            final List list = (List) state5.getValue();
                                            CoroutineContextKt$$ExternalSyntheticLambda0 coroutineContextKt$$ExternalSyntheticLambda0 = new CoroutineContextKt$$ExternalSyntheticLambda0(13);
                                            int size = list.size();
                                            Latch$await$2$2 latch$await$2$2 = new Latch$await$2$2(coroutineContextKt$$ExternalSyntheticLambda0, 19, list);
                                            ListsKt$sectionItems$$inlined$itemsIndexed$2 listsKt$sectionItems$$inlined$itemsIndexed$2 = new ListsKt$sectionItems$$inlined$itemsIndexed$2(1, list);
                                            final MediaLibrary mediaLibrary4 = mediaLibrary3;
                                            final SongSelection songSelection2 = songSelection;
                                            final ReorderableLazyListState reorderableLazyListState2 = reorderableLazyListState;
                                            final Theme theme3 = theme222;
                                            ThemedList.items(size, latch$await$2$2, listsKt$sectionItems$$inlined$itemsIndexed$2, new ComposableLambdaImpl(-1091073711, new Function4() { // from class: com.sonora.player.ui.browse.BrowseViewsKt$TrackListView$4$invoke$lambda$6$lambda$5$$inlined$itemsIndexed$3
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(4);
                                                }

                                                @Override // kotlin.jvm.functions.Function4
                                                public final Object invoke(Object obj6, Object obj7, Object obj8, Object obj9) {
                                                    int i10;
                                                    LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj6;
                                                    final int intValue2 = ((Number) obj7).intValue();
                                                    ComposerImpl composerImpl3 = (ComposerImpl) obj8;
                                                    int intValue3 = ((Number) obj9).intValue();
                                                    if ((intValue3 & 6) == 0) {
                                                        i10 = (composerImpl3.changed(lazyItemScopeImpl) ? 4 : 2) | intValue3;
                                                    } else {
                                                        i10 = intValue3;
                                                    }
                                                    if ((intValue3 & 48) == 0) {
                                                        i10 |= composerImpl3.changed(intValue2) ? 32 : 16;
                                                    }
                                                    int i11 = i10;
                                                    if ((i11 & 147) == 146 && composerImpl3.getSkipping()) {
                                                        composerImpl3.skipToGroupEnd();
                                                    } else {
                                                        final TrackEntry trackEntry = (TrackEntry) list.get(intValue2);
                                                        composerImpl3.startReplaceGroup(1140478504);
                                                        Long valueOf = Long.valueOf(trackEntry.key);
                                                        final PlayerController playerController3 = playerController2;
                                                        final MediaLibrary mediaLibrary5 = mediaLibrary4;
                                                        final State state6 = state5;
                                                        final Theme theme4 = theme3;
                                                        final String str10 = str9;
                                                        final SongSelection songSelection3 = songSelection2;
                                                        final TrackActions trackActions3 = trackActions2;
                                                        final String str11 = str8;
                                                        DurationKt.ReorderableItem(lazyItemScopeImpl, reorderableLazyListState2, valueOf, null, false, null, ThreadMap_jvmKt.rememberComposableLambda(-1162365786, new Function4() { // from class: com.sonora.player.ui.browse.BrowseViewsKt$TrackListView$4$1$1$5$1
                                                            @Override // kotlin.jvm.functions.Function4
                                                            public final Object invoke(Object obj10, Object obj11, Object obj12, Object obj13) {
                                                                int i12;
                                                                ReorderableCollectionItemScopeImpl ReorderableItem = (ReorderableCollectionItemScopeImpl) obj10;
                                                                boolean booleanValue = ((Boolean) obj11).booleanValue();
                                                                ComposerImpl composerImpl4 = (ComposerImpl) obj12;
                                                                int intValue4 = ((Number) obj13).intValue();
                                                                Intrinsics.checkNotNullParameter(ReorderableItem, "$this$ReorderableItem");
                                                                if ((intValue4 & 6) == 0) {
                                                                    i12 = (composerImpl4.changed(ReorderableItem) ? 4 : 2) | intValue4;
                                                                } else {
                                                                    i12 = intValue4;
                                                                }
                                                                if ((intValue4 & 48) == 0) {
                                                                    i12 |= composerImpl4.changed(booleanValue) ? 32 : 16;
                                                                }
                                                                int i13 = i12 & 147;
                                                                Unit unit = Unit.INSTANCE;
                                                                if (i13 == 146 && composerImpl4.getSkipping()) {
                                                                    composerImpl4.skipToGroupEnd();
                                                                    return unit;
                                                                }
                                                                Theme theme5 = Theme.this;
                                                                long j = booleanValue ? theme5.surfaceElevated : theme5.background;
                                                                composerImpl4.startReplaceGroup(-2090474472);
                                                                Object rememberedValue8 = composerImpl4.rememberedValue();
                                                                Object obj14 = Composer$Companion.Empty;
                                                                if (rememberedValue8 == obj14) {
                                                                    rememberedValue8 = BrowseViewsKt$TrackListView$4$1$1$5$1$handle$1$1.INSTANCE;
                                                                    composerImpl4.updateRememberedValue(rememberedValue8);
                                                                }
                                                                composerImpl4.end(false);
                                                                Modifier draggableHandle$default = ImageLoaders.draggableHandle$default(ReorderableItem, (Function1) rememberedValue8);
                                                                composerImpl4.startReplaceGroup(-2090472209);
                                                                Object rememberedValue9 = composerImpl4.rememberedValue();
                                                                if (rememberedValue9 == obj14) {
                                                                    rememberedValue9 = new BrowseViewsKt$TrackListView$4$1$1$5$1$handle$2$1(2, null);
                                                                    composerImpl4.updateRememberedValue(rememberedValue9);
                                                                }
                                                                composerImpl4.end(false);
                                                                Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(draggableHandle$default, unit, (Function2) rememberedValue9);
                                                                Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(SizeKt.FillWholeMaxWidth, j, ColorKt.RectangleShape);
                                                                ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl4, 0);
                                                                int i14 = composerImpl4.compoundKeyHash;
                                                                PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl4.currentCompositionLocalScope();
                                                                Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl4, m34backgroundbw27NRU);
                                                                ComposeUiNode.Companion.getClass();
                                                                Function0 function0 = ComposeUiNode.Companion.Constructor;
                                                                composerImpl4.startReusableNode();
                                                                if (composerImpl4.inserting) {
                                                                    composerImpl4.createNode(function0);
                                                                } else {
                                                                    composerImpl4.useNode();
                                                                }
                                                                AnchoredGroupPath.m237setimpl(composerImpl4, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                                                AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                                                if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl4.rememberedValue(), Integer.valueOf(i14))) {
                                                                    Scale$$ExternalSyntheticOutline0.m(i14, composerImpl4, i14, composeUiNode$Companion$SetModifier$1);
                                                                }
                                                                AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier, ComposeUiNode.Companion.SetModifier);
                                                                composerImpl4.startReplaceGroup(1189569124);
                                                                final MediaLibrary mediaLibrary6 = mediaLibrary5;
                                                                boolean changedInstance3 = composerImpl4.changedInstance(mediaLibrary6);
                                                                final String str12 = str10;
                                                                boolean changed6 = changedInstance3 | composerImpl4.changed(str12);
                                                                final TrackEntry trackEntry2 = trackEntry;
                                                                boolean changed7 = changed6 | composerImpl4.changed(trackEntry2);
                                                                Object rememberedValue10 = composerImpl4.rememberedValue();
                                                                if (changed7 || rememberedValue10 == obj14) {
                                                                    rememberedValue10 = new Function0() { // from class: com.sonora.player.ui.browse.BrowseViewsKt$TrackListView$4$1$1$5$1$1$1$1
                                                                        @Override // kotlin.jvm.functions.Function0
                                                                        public final Object invoke() {
                                                                            List list2;
                                                                            List listOf = Dimension.listOf(Integer.valueOf(trackEntry2.slot));
                                                                            MediaLibrary mediaLibrary7 = MediaLibrary.this;
                                                                            String playlistId = str12;
                                                                            Intrinsics.checkNotNullParameter(playlistId, "playlistId");
                                                                            SnapshotStateList snapshotStateList = mediaLibrary7._playlists;
                                                                            ListIterator listIterator = snapshotStateList.listIterator();
                                                                            int i15 = 0;
                                                                            int i16 = 0;
                                                                            while (true) {
                                                                                ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
                                                                                if (!itr.hasNext()) {
                                                                                    i16 = -1;
                                                                                    break;
                                                                                }
                                                                                if (Intrinsics.areEqual(((Playlist) itr.next()).id, playlistId)) {
                                                                                    break;
                                                                                }
                                                                                i16++;
                                                                            }
                                                                            if (i16 >= 0) {
                                                                                Playlist playlist = (Playlist) snapshotStateList.get(i16);
                                                                                List list3 = playlist.trackIds;
                                                                                Intrinsics.checkNotNullParameter(list3, "list");
                                                                                ArrayList arrayList = new ArrayList();
                                                                                for (Object obj15 : listOf) {
                                                                                    int intValue5 = ((Number) obj15).intValue();
                                                                                    if (intValue5 >= 0 && intValue5 < list3.size()) {
                                                                                        arrayList.add(obj15);
                                                                                    }
                                                                                }
                                                                                Set set = CollectionsKt.toSet(arrayList);
                                                                                if (set.isEmpty()) {
                                                                                    list2 = list3;
                                                                                } else {
                                                                                    ArrayList arrayList2 = new ArrayList();
                                                                                    for (Object obj16 : list3) {
                                                                                        int i17 = i15 + 1;
                                                                                        if (i15 < 0) {
                                                                                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                                                                                            throw null;
                                                                                        }
                                                                                        if (!set.contains(Integer.valueOf(i15))) {
                                                                                            arrayList2.add(obj16);
                                                                                        }
                                                                                        i15 = i17;
                                                                                    }
                                                                                    list2 = arrayList2;
                                                                                }
                                                                                if (list2.size() != playlist.trackIds.size()) {
                                                                                    snapshotStateList.set(i16, Playlist.copy$default(playlist, null, list2, System.currentTimeMillis(), 43));
                                                                                    mediaLibrary7.save();
                                                                                }
                                                                            }
                                                                            return Unit.INSTANCE;
                                                                        }
                                                                    };
                                                                    composerImpl4.updateRememberedValue(rememberedValue10);
                                                                }
                                                                composerImpl4.end(false);
                                                                DurationKt.m731SwipeToDeleteRowcd68TDI((Function0) rememberedValue10, null, !((Boolean) songSelection3.active$delegate.getValue()).booleanValue(), null, null, j, ThreadMap_jvmKt.rememberComposableLambda(1687515505, new BrowseViewsKt$FolderBrowserView$4(trackEntry2, trackActions3, playerController3, str11, state6, intValue2, pointerInput, Theme.this), composerImpl4), composerImpl4, 1572864, 26);
                                                                DurationKt.m732ThemedDividerrAjV9yQ(null, 16, composerImpl4, 48, 1);
                                                                composerImpl4.end(true);
                                                                return unit;
                                                            }
                                                        }, composerImpl3), composerImpl3, (i11 & 14) | 1572864);
                                                        composerImpl3.end(false);
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            }, true));
                                        } else {
                                            ListsKt.m696plainItems2lqI77k$default(ThemedList, (List) state5.getValue(), new CoroutineContextKt$$ExternalSyntheticLambda0(14), new ComposableLambdaImpl(950807046, new SearchViewKt$SearchView$4$1$1$6(trackActions2, playerController2, str8, (Object) state5, 4), true));
                                        }
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            composerImpl2.updateRememberedValue(rememberedValue7);
                        }
                        composerImpl2.end(false);
                        ListsKt.ThemedList(null, LazyListState.this, null, false, null, (Function1) rememberedValue7, composerImpl2, 0, 29);
                    }
                    return Unit.INSTANCE;
                }
            }, composerImpl), composerImpl, (i6 & 14) | 918552576 | ((i6 << 9) & 7168), 80);
            Lifecycles.TrackActionsHost(rememberTrackActions22, composerImpl, 0);
            z11 = z9;
            str2 = str3;
            z12 = z13;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        z3 = z;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        str2 = str;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        z4 = z2;
        i6 = i3;
        if ((i6 & 9363) == 9362) {
        }
        if (i9 == 0) {
        }
        if (i4 == 0) {
        }
        if (i5 == 0) {
        }
        library = App.getLibrary();
        final PlayerController player222 = App.getPlayer();
        final AppSettings settings222 = App.getSettings();
        final Theme theme222 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
        final SongSelection rememberSongSelection222 = SongSelectionKt.rememberSongSelection(composerImpl);
        final TrackActions rememberTrackActions222 = Lifecycles.rememberTrackActions(rememberSongSelection222, composerImpl);
        Object[] objArr222 = new Object[0];
        composerImpl.startReplaceGroup(2078114306);
        rememberedValue = composerImpl.rememberedValue();
        obj = Composer$Companion.Empty;
        if (rememberedValue == obj) {
        }
        composerImpl.end(false);
        mutableState = (MutableState) MathHelpersKt.rememberSaveable(objArr222, null, (Function0) rememberedValue, composerImpl, 3072, 6);
        if (str3 == null) {
        }
        composerImpl.startReplaceGroup(2078117585);
        i7 = i6 & 7168;
        if (i7 != 2048) {
        }
        rememberedValue2 = composerImpl.rememberedValue();
        if (!z7) {
        }
        if (str3 == null) {
        }
        composerImpl.updateRememberedValue(slotKeys);
        rememberedValue2 = slotKeys;
        slotKeys2 = (SlotKeys) rememberedValue2;
        composerImpl.end(false);
        composerImpl.startReplaceGroup(2078125875);
        changed = composerImpl.changed(trackIds) | (i7 != 2048) | composerImpl.changed(z6);
        rememberedValue3 = composerImpl.rememberedValue();
        if (changed) {
        }
        final String str4222 = str3;
        slotKeys3 = slotKeys2;
        i8 = i7;
        z8 = z6;
        mutableState2 = mutableState;
        mediaLibrary = library;
        z9 = z5;
        rememberedValue3 = AnchoredGroupPath.derivedStateOf(new Function0() { // from class: com.sonora.player.ui.browse.BrowseViewsKt$$ExternalSyntheticLambda22
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object, java.util.Map] */
            /* JADX WARN: Type inference failed for: r11v20, types: [java.lang.Object, java.util.List] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ArrayList arrayList;
                Track track;
                Long l;
                long j;
                Long l2;
                Object obj2;
                String str5222 = str4222;
                List ids = trackIds;
                SlotKeys slotKeys4222 = slotKeys3;
                boolean z14222 = z6;
                AppSettings appSettings = settings222;
                MediaLibrary mediaLibrary2222 = library;
                MutableState mutableState3 = mutableState2;
                if (str5222 != null) {
                    ListIterator listIterator = mediaLibrary2222.playlists.listIterator();
                    while (true) {
                        ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
                        if (!itr.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        obj2 = itr.next();
                        if (Intrinsics.areEqual(((Playlist) obj2).id, str5222)) {
                            break;
                        }
                    }
                    Playlist playlist = (Playlist) obj2;
                    List list = playlist != null ? playlist.trackIds : null;
                    if (list != null) {
                        ids = list;
                    }
                }
                HashSet hashSet = str5222 == null ? new HashSet() : null;
                if (slotKeys4222 != null) {
                    synchronized (slotKeys4222) {
                        Intrinsics.checkNotNullParameter(ids, "live");
                        if (ids.size() == slotKeys4222.ids.size() && ids.equals(slotKeys4222.ids)) {
                            arrayList = slotKeys4222.keys;
                        } else {
                            HashMap hashMap = new HashMap();
                            int size = slotKeys4222.ids.size();
                            for (int i10 = 0; i10 < size; i10++) {
                                Object obj3 = slotKeys4222.ids.get(i10);
                                Object obj4 = hashMap.get(obj3);
                                if (obj4 == null) {
                                    obj4 = new ArrayDeque();
                                    hashMap.put(obj3, obj4);
                                }
                                ((ArrayDeque) obj4).addLast(slotKeys4222.keys.get(i10));
                            }
                            ArrayList arrayList2 = new ArrayList(ids.size());
                            Iterator it = ids.iterator();
                            while (it.hasNext()) {
                                ArrayDeque arrayDeque = (ArrayDeque) hashMap.get((String) it.next());
                                if (arrayDeque == null || (l2 = (Long) arrayDeque.removeFirstOrNull()) == null) {
                                    j = slotKeys4222.next;
                                    slotKeys4222.next = 1 + j;
                                } else {
                                    j = l2.longValue();
                                }
                                arrayList2.add(Long.valueOf(j));
                            }
                            slotKeys4222.ids = CollectionsKt.toList(ids);
                            slotKeys4222.keys = arrayList2;
                            arrayList = arrayList2;
                        }
                    }
                } else {
                    arrayList = null;
                }
                String query = (String) mutableState3.getValue();
                TrackSort trackSort = z14222 ? (TrackSort) appSettings.trackSort$delegate.getValue(AppSettings.$$delegatedProperties[79]) : null;
                boolean booleanValue = ((Boolean) appSettings.trackSortAscending$delegate.getValue(AppSettings.$$delegatedProperties[80])).booleanValue();
                Intrinsics.checkNotNullParameter(ids, "ids");
                Intrinsics.checkNotNullParameter(query, "query");
                ArrayList arrayList3 = new ArrayList(ids.size());
                int size2 = ids.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    String id = (String) ids.get(i11);
                    Intrinsics.checkNotNullParameter(id, "id");
                    if (hashSet == null) {
                        track = mediaLibrary2222.track(id);
                    } else {
                        String str6 = (String) mediaLibrary2222.keeperOfHidden.get(id);
                        if (str6 != null) {
                            id = str6;
                        }
                        track = mediaLibrary2222.track(id);
                        if (track == null || !hashSet.add(track.id)) {
                            track = null;
                        }
                    }
                    if (track != null) {
                        arrayList3.add(new TrackEntry(i11, (arrayList == null || (l = (Long) CollectionsKt.getOrNull(i11, arrayList)) == null) ? i11 : l.longValue(), track));
                    }
                }
                if (query.length() > 0) {
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Track track2 = ((TrackEntry) next).track;
                        if (StringsKt.contains(track2.getDisplayTitle(), query, true) || StringsKt.contains(track2.getDisplayArtist(), query, true) || StringsKt.contains(track2.getDisplayAlbum(), query, true)) {
                            arrayList4.add(next);
                        }
                    }
                    arrayList3 = arrayList4;
                }
                return trackSort != null ? BrowseLogic.sorted(arrayList3, trackSort, booleanValue, new ID3TagWriter$$ExternalSyntheticLambda3(13)) : arrayList3;
            }
        });
        composerImpl.updateRememberedValue(rememberedValue3);
        final State state322 = (State) rememberedValue3;
        composerImpl.end(false);
        composerImpl.startReplaceGroup(2078158636);
        if ((i6 & 896) != 256) {
        }
        rememberedValue4 = composerImpl.rememberedValue();
        if (!z10) {
        }
        rememberedValue4 = AnchoredGroupPath.derivedStateOf(new MenuBuilder$$ExternalSyntheticLambda0(z9, state322, 1));
        composerImpl.updateRememberedValue(rememberedValue4);
        final State state2222 = (State) rememberedValue4;
        composerImpl.end(false);
        final LazyListState rememberLazyListState222 = LazyListStateKt.rememberLazyListState(composerImpl);
        MutableState rememberUpdatedState222 = AnchoredGroupPath.rememberUpdatedState((List) state322.getValue(), composerImpl);
        PaddingValuesImpl m86PaddingValuesa9UjIt4$default222 = OffsetKt.m86PaddingValuesa9UjIt4$default(0.0f, ((Dp) composerImpl.consume(SonoraThemeKt.LocalMiniPlayerClearance)).value, 7);
        composerImpl.startReplaceGroup(2078177384);
        SlotKeys slotKeys4222 = slotKeys3;
        final MediaLibrary mediaLibrary2222 = mediaLibrary;
        changed2 = (i8 != 2048) | composerImpl.changed(rememberUpdatedState222) | composerImpl.changedInstance(slotKeys4222) | composerImpl.changedInstance(mediaLibrary2222);
        rememberedValue5 = composerImpl.rememberedValue();
        if (!changed2) {
        }
        rememberedValue5 = new BrowseViewsKt$TrackListView$reorderState$1$1(str3, slotKeys4222, mediaLibrary2222, rememberUpdatedState222, null);
        composerImpl.updateRememberedValue(rememberedValue5);
        composerImpl.end(false);
        final ReorderableLazyListState m741rememberReorderableLazyListStateTN_CM5M222 = DurationKt.m741rememberReorderableLazyListStateTN_CM5M(rememberLazyListState222, m86PaddingValuesa9UjIt4$default222, (Function4) rememberedValue5, composerImpl, 12);
        composerImpl.startReplaceGroup(2078199371);
        changed3 = composerImpl.changed(state322);
        rememberedValue6 = composerImpl.rememberedValue();
        if (!changed3) {
        }
        rememberedValue6 = new BrowseViewsKt$$ExternalSyntheticLambda4(state322, 2);
        composerImpl.updateRememberedValue(rememberedValue6);
        composerImpl.end(false);
        final boolean z14222 = z9;
        final String str5222 = str3;
        SongSelectionKt.SelectableScaffold(title, rememberSongSelection222, (Function0) rememberedValue6, title, false, !((List) state322.getValue()).isEmpty(), null, ThreadMap_jvmKt.rememberComposableLambda(-1007529254, new DspPartsKt$ToggleCard$1(state322, player222, settings222, title, z8), composerImpl), ThreadMap_jvmKt.rememberComposableLambda(-1159687165, new QueueViewKt$QueueTab$1(mutableState2, 5), composerImpl), ThreadMap_jvmKt.rememberComposableLambda(-246143029, new Function3() { // from class: com.sonora.player.ui.browse.BrowseViewsKt$TrackListView$4
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                BoxScope SelectableScaffold = (BoxScope) obj2;
                ComposerImpl composerImpl2 = (ComposerImpl) obj3;
                int intValue = ((Number) obj4).intValue();
                Intrinsics.checkNotNullParameter(SelectableScaffold, "$this$SelectableScaffold");
                if ((intValue & 17) == 16 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    composerImpl2.startReplaceGroup(-1268881916);
                    boolean changed4 = composerImpl2.changed(z14222) | composerImpl2.changed(state2222) | composerImpl2.changed(rememberTrackActions222);
                    final PlayerController playerController = player222;
                    boolean changedInstance = changed4 | composerImpl2.changedInstance(playerController) | composerImpl2.changed(title) | composerImpl2.changed(str5222);
                    final State state3222 = state322;
                    boolean changed5 = changedInstance | composerImpl2.changed(state3222) | composerImpl2.changed(m741rememberReorderableLazyListStateTN_CM5M222) | composerImpl2.changed(theme222);
                    final MediaLibrary mediaLibrary3 = mediaLibrary2222;
                    boolean changedInstance2 = changed5 | composerImpl2.changedInstance(mediaLibrary3) | composerImpl2.changed(rememberSongSelection222);
                    Object rememberedValue7 = composerImpl2.rememberedValue();
                    if (changedInstance2 || rememberedValue7 == Composer$Companion.Empty) {
                        final ReorderableLazyListState reorderableLazyListState = m741rememberReorderableLazyListStateTN_CM5M222;
                        final Theme theme2222 = theme222;
                        final boolean z15 = z14222;
                        final String str6 = str5222;
                        final State state4 = state2222;
                        final TrackActions trackActions = rememberTrackActions222;
                        final String str7 = title;
                        final SongSelection songSelection = rememberSongSelection222;
                        rememberedValue7 = new Function1() { // from class: com.sonora.player.ui.browse.BrowseViewsKt$TrackListView$4$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                LazyListIntervalContent ThemedList = (LazyListIntervalContent) obj5;
                                Intrinsics.checkNotNullParameter(ThemedList, "$this$ThemedList");
                                final PlayerController playerController2 = playerController;
                                boolean z16 = z15;
                                final TrackActions trackActions2 = trackActions;
                                final String str8 = str7;
                                if (z16) {
                                    for (AlbumSection albumSection : (List) state4.getValue()) {
                                        ListsKt.plainHeader$default(ThemedList, albumSection.title, "album:" + albumSection.albumKey);
                                        ListsKt.m696plainItems2lqI77k$default(ThemedList, albumSection.entries, new CoroutineContextKt$$ExternalSyntheticLambda0(12), new ComposableLambdaImpl(-871905459, new SearchViewKt$SearchView$4$1$1$6(trackActions2, playerController2, str8, (Object) albumSection, 3), true));
                                    }
                                } else {
                                    final State state5 = state3222;
                                    final String str9 = str6;
                                    if (str9 != null) {
                                        final List list = (List) state5.getValue();
                                        CoroutineContextKt$$ExternalSyntheticLambda0 coroutineContextKt$$ExternalSyntheticLambda0 = new CoroutineContextKt$$ExternalSyntheticLambda0(13);
                                        int size = list.size();
                                        Latch$await$2$2 latch$await$2$2 = new Latch$await$2$2(coroutineContextKt$$ExternalSyntheticLambda0, 19, list);
                                        ListsKt$sectionItems$$inlined$itemsIndexed$2 listsKt$sectionItems$$inlined$itemsIndexed$2 = new ListsKt$sectionItems$$inlined$itemsIndexed$2(1, list);
                                        final MediaLibrary mediaLibrary4 = mediaLibrary3;
                                        final SongSelection songSelection2 = songSelection;
                                        final ReorderableLazyListState reorderableLazyListState2 = reorderableLazyListState;
                                        final Theme theme3 = theme2222;
                                        ThemedList.items(size, latch$await$2$2, listsKt$sectionItems$$inlined$itemsIndexed$2, new ComposableLambdaImpl(-1091073711, new Function4() { // from class: com.sonora.player.ui.browse.BrowseViewsKt$TrackListView$4$invoke$lambda$6$lambda$5$$inlined$itemsIndexed$3
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(4);
                                            }

                                            @Override // kotlin.jvm.functions.Function4
                                            public final Object invoke(Object obj6, Object obj7, Object obj8, Object obj9) {
                                                int i10;
                                                LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj6;
                                                final int intValue2 = ((Number) obj7).intValue();
                                                ComposerImpl composerImpl3 = (ComposerImpl) obj8;
                                                int intValue3 = ((Number) obj9).intValue();
                                                if ((intValue3 & 6) == 0) {
                                                    i10 = (composerImpl3.changed(lazyItemScopeImpl) ? 4 : 2) | intValue3;
                                                } else {
                                                    i10 = intValue3;
                                                }
                                                if ((intValue3 & 48) == 0) {
                                                    i10 |= composerImpl3.changed(intValue2) ? 32 : 16;
                                                }
                                                int i11 = i10;
                                                if ((i11 & 147) == 146 && composerImpl3.getSkipping()) {
                                                    composerImpl3.skipToGroupEnd();
                                                } else {
                                                    final TrackEntry trackEntry = (TrackEntry) list.get(intValue2);
                                                    composerImpl3.startReplaceGroup(1140478504);
                                                    Long valueOf = Long.valueOf(trackEntry.key);
                                                    final PlayerController playerController3 = playerController2;
                                                    final MediaLibrary mediaLibrary5 = mediaLibrary4;
                                                    final State state6 = state5;
                                                    final Theme theme4 = theme3;
                                                    final String str10 = str9;
                                                    final SongSelection songSelection3 = songSelection2;
                                                    final TrackActions trackActions3 = trackActions2;
                                                    final String str11 = str8;
                                                    DurationKt.ReorderableItem(lazyItemScopeImpl, reorderableLazyListState2, valueOf, null, false, null, ThreadMap_jvmKt.rememberComposableLambda(-1162365786, new Function4() { // from class: com.sonora.player.ui.browse.BrowseViewsKt$TrackListView$4$1$1$5$1
                                                        @Override // kotlin.jvm.functions.Function4
                                                        public final Object invoke(Object obj10, Object obj11, Object obj12, Object obj13) {
                                                            int i12;
                                                            ReorderableCollectionItemScopeImpl ReorderableItem = (ReorderableCollectionItemScopeImpl) obj10;
                                                            boolean booleanValue = ((Boolean) obj11).booleanValue();
                                                            ComposerImpl composerImpl4 = (ComposerImpl) obj12;
                                                            int intValue4 = ((Number) obj13).intValue();
                                                            Intrinsics.checkNotNullParameter(ReorderableItem, "$this$ReorderableItem");
                                                            if ((intValue4 & 6) == 0) {
                                                                i12 = (composerImpl4.changed(ReorderableItem) ? 4 : 2) | intValue4;
                                                            } else {
                                                                i12 = intValue4;
                                                            }
                                                            if ((intValue4 & 48) == 0) {
                                                                i12 |= composerImpl4.changed(booleanValue) ? 32 : 16;
                                                            }
                                                            int i13 = i12 & 147;
                                                            Unit unit = Unit.INSTANCE;
                                                            if (i13 == 146 && composerImpl4.getSkipping()) {
                                                                composerImpl4.skipToGroupEnd();
                                                                return unit;
                                                            }
                                                            Theme theme5 = Theme.this;
                                                            long j = booleanValue ? theme5.surfaceElevated : theme5.background;
                                                            composerImpl4.startReplaceGroup(-2090474472);
                                                            Object rememberedValue8 = composerImpl4.rememberedValue();
                                                            Object obj14 = Composer$Companion.Empty;
                                                            if (rememberedValue8 == obj14) {
                                                                rememberedValue8 = BrowseViewsKt$TrackListView$4$1$1$5$1$handle$1$1.INSTANCE;
                                                                composerImpl4.updateRememberedValue(rememberedValue8);
                                                            }
                                                            composerImpl4.end(false);
                                                            Modifier draggableHandle$default = ImageLoaders.draggableHandle$default(ReorderableItem, (Function1) rememberedValue8);
                                                            composerImpl4.startReplaceGroup(-2090472209);
                                                            Object rememberedValue9 = composerImpl4.rememberedValue();
                                                            if (rememberedValue9 == obj14) {
                                                                rememberedValue9 = new BrowseViewsKt$TrackListView$4$1$1$5$1$handle$2$1(2, null);
                                                                composerImpl4.updateRememberedValue(rememberedValue9);
                                                            }
                                                            composerImpl4.end(false);
                                                            Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(draggableHandle$default, unit, (Function2) rememberedValue9);
                                                            Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(SizeKt.FillWholeMaxWidth, j, ColorKt.RectangleShape);
                                                            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl4, 0);
                                                            int i14 = composerImpl4.compoundKeyHash;
                                                            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl4.currentCompositionLocalScope();
                                                            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl4, m34backgroundbw27NRU);
                                                            ComposeUiNode.Companion.getClass();
                                                            Function0 function0 = ComposeUiNode.Companion.Constructor;
                                                            composerImpl4.startReusableNode();
                                                            if (composerImpl4.inserting) {
                                                                composerImpl4.createNode(function0);
                                                            } else {
                                                                composerImpl4.useNode();
                                                            }
                                                            AnchoredGroupPath.m237setimpl(composerImpl4, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                                            AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                                            if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl4.rememberedValue(), Integer.valueOf(i14))) {
                                                                Scale$$ExternalSyntheticOutline0.m(i14, composerImpl4, i14, composeUiNode$Companion$SetModifier$1);
                                                            }
                                                            AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier, ComposeUiNode.Companion.SetModifier);
                                                            composerImpl4.startReplaceGroup(1189569124);
                                                            final MediaLibrary mediaLibrary6 = mediaLibrary5;
                                                            boolean changedInstance3 = composerImpl4.changedInstance(mediaLibrary6);
                                                            final String str12 = str10;
                                                            boolean changed6 = changedInstance3 | composerImpl4.changed(str12);
                                                            final TrackEntry trackEntry2 = trackEntry;
                                                            boolean changed7 = changed6 | composerImpl4.changed(trackEntry2);
                                                            Object rememberedValue10 = composerImpl4.rememberedValue();
                                                            if (changed7 || rememberedValue10 == obj14) {
                                                                rememberedValue10 = new Function0() { // from class: com.sonora.player.ui.browse.BrowseViewsKt$TrackListView$4$1$1$5$1$1$1$1
                                                                    @Override // kotlin.jvm.functions.Function0
                                                                    public final Object invoke() {
                                                                        List list2;
                                                                        List listOf = Dimension.listOf(Integer.valueOf(trackEntry2.slot));
                                                                        MediaLibrary mediaLibrary7 = MediaLibrary.this;
                                                                        String playlistId = str12;
                                                                        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
                                                                        SnapshotStateList snapshotStateList = mediaLibrary7._playlists;
                                                                        ListIterator listIterator = snapshotStateList.listIterator();
                                                                        int i15 = 0;
                                                                        int i16 = 0;
                                                                        while (true) {
                                                                            ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
                                                                            if (!itr.hasNext()) {
                                                                                i16 = -1;
                                                                                break;
                                                                            }
                                                                            if (Intrinsics.areEqual(((Playlist) itr.next()).id, playlistId)) {
                                                                                break;
                                                                            }
                                                                            i16++;
                                                                        }
                                                                        if (i16 >= 0) {
                                                                            Playlist playlist = (Playlist) snapshotStateList.get(i16);
                                                                            List list3 = playlist.trackIds;
                                                                            Intrinsics.checkNotNullParameter(list3, "list");
                                                                            ArrayList arrayList = new ArrayList();
                                                                            for (Object obj15 : listOf) {
                                                                                int intValue5 = ((Number) obj15).intValue();
                                                                                if (intValue5 >= 0 && intValue5 < list3.size()) {
                                                                                    arrayList.add(obj15);
                                                                                }
                                                                            }
                                                                            Set set = CollectionsKt.toSet(arrayList);
                                                                            if (set.isEmpty()) {
                                                                                list2 = list3;
                                                                            } else {
                                                                                ArrayList arrayList2 = new ArrayList();
                                                                                for (Object obj16 : list3) {
                                                                                    int i17 = i15 + 1;
                                                                                    if (i15 < 0) {
                                                                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                                                                        throw null;
                                                                                    }
                                                                                    if (!set.contains(Integer.valueOf(i15))) {
                                                                                        arrayList2.add(obj16);
                                                                                    }
                                                                                    i15 = i17;
                                                                                }
                                                                                list2 = arrayList2;
                                                                            }
                                                                            if (list2.size() != playlist.trackIds.size()) {
                                                                                snapshotStateList.set(i16, Playlist.copy$default(playlist, null, list2, System.currentTimeMillis(), 43));
                                                                                mediaLibrary7.save();
                                                                            }
                                                                        }
                                                                        return Unit.INSTANCE;
                                                                    }
                                                                };
                                                                composerImpl4.updateRememberedValue(rememberedValue10);
                                                            }
                                                            composerImpl4.end(false);
                                                            DurationKt.m731SwipeToDeleteRowcd68TDI((Function0) rememberedValue10, null, !((Boolean) songSelection3.active$delegate.getValue()).booleanValue(), null, null, j, ThreadMap_jvmKt.rememberComposableLambda(1687515505, new BrowseViewsKt$FolderBrowserView$4(trackEntry2, trackActions3, playerController3, str11, state6, intValue2, pointerInput, Theme.this), composerImpl4), composerImpl4, 1572864, 26);
                                                            DurationKt.m732ThemedDividerrAjV9yQ(null, 16, composerImpl4, 48, 1);
                                                            composerImpl4.end(true);
                                                            return unit;
                                                        }
                                                    }, composerImpl3), composerImpl3, (i11 & 14) | 1572864);
                                                    composerImpl3.end(false);
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        }, true));
                                    } else {
                                        ListsKt.m696plainItems2lqI77k$default(ThemedList, (List) state5.getValue(), new CoroutineContextKt$$ExternalSyntheticLambda0(14), new ComposableLambdaImpl(950807046, new SearchViewKt$SearchView$4$1$1$6(trackActions2, playerController2, str8, (Object) state5, 4), true));
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        composerImpl2.updateRememberedValue(rememberedValue7);
                    }
                    composerImpl2.end(false);
                    ListsKt.ThemedList(null, LazyListState.this, null, false, null, (Function1) rememberedValue7, composerImpl2, 0, 29);
                }
                return Unit.INSTANCE;
            }
        }, composerImpl), composerImpl, (i6 & 14) | 918552576 | ((i6 << 9) & 7168), 80);
        Lifecycles.TrackActionsHost(rememberTrackActions222, composerImpl, 0);
        z11 = z9;
        str2 = str3;
        z12 = z13;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void access$TrackListView$play(int i, PlayerController playerController, String str, List list) {
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((TrackEntry) it.next()).track.id);
        }
        playerController.play(i, str, arrayList);
        Haptics.perform(1);
    }

    public static void appendElement(StringBuilder sb, Object obj, Function1 function1) {
        if (function1 != null) {
            sb.append((CharSequence) function1.invoke(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) String.valueOf(obj));
        }
    }

    public static long checkedAdd(long j, long j2) {
        long j3 = j + j2;
        if (((j ^ j2) < 0) || ((j ^ j3) >= 0)) {
            return j3;
        }
        throw new ArithmeticException("overflow: checkedAdd(" + j + ", " + j2 + ")");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
    
        if (com.google.android.gms.signin.zaa.computeSizeMultiplier(r9, r1, kotlin.jvm.internal.Intrinsics.areEqual(r7, r2) ? r0.getWidth() : coil.util.Utils.toPx(r7.width, r8), kotlin.jvm.internal.Intrinsics.areEqual(r7, r2) ? r0.getHeight() : coil.util.Utils.toPx(r7.height, r8), r8) == 1.0d) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap convertToBitmap(Drawable drawable, Bitmap.Config config, Size size, Scale scale, boolean z) {
        Bitmap bitmap;
        Bitmap bitmap2;
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap3 = ((BitmapDrawable) drawable).getBitmap();
            if (bitmap3.getConfig() == ((config == null || config == Bitmap.Config.HARDWARE) ? Bitmap.Config.ARGB_8888 : config)) {
                if (!z) {
                    int width = bitmap3.getWidth();
                    int height = bitmap3.getHeight();
                    Size size2 = Size.ORIGINAL;
                }
                return bitmap3;
            }
        }
        Drawable mutate = drawable.mutate();
        Bitmap.Config config2 = Utils.DEFAULT_BITMAP_CONFIG;
        boolean z2 = mutate instanceof BitmapDrawable;
        BitmapDrawable bitmapDrawable = z2 ? (BitmapDrawable) mutate : null;
        int intrinsicWidth = (bitmapDrawable == null || (bitmap2 = bitmapDrawable.getBitmap()) == null) ? mutate.getIntrinsicWidth() : bitmap2.getWidth();
        if (intrinsicWidth <= 0) {
            intrinsicWidth = 512;
        }
        BitmapDrawable bitmapDrawable2 = z2 ? (BitmapDrawable) mutate : null;
        int intrinsicHeight = (bitmapDrawable2 == null || (bitmap = bitmapDrawable2.getBitmap()) == null) ? mutate.getIntrinsicHeight() : bitmap.getHeight();
        int i = intrinsicHeight > 0 ? intrinsicHeight : 512;
        Size size3 = Size.ORIGINAL;
        double computeSizeMultiplier = zaa.computeSizeMultiplier(intrinsicWidth, i, Intrinsics.areEqual(size, size3) ? intrinsicWidth : Utils.toPx(size.width, scale), Intrinsics.areEqual(size, size3) ? i : Utils.toPx(size.height, scale), scale);
        int roundToInt = MathKt.roundToInt(intrinsicWidth * computeSizeMultiplier);
        int roundToInt2 = MathKt.roundToInt(computeSizeMultiplier * i);
        if (config == null || config == Bitmap.Config.HARDWARE) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap createBitmap = Bitmap.createBitmap(roundToInt, roundToInt2, config);
        Rect bounds = mutate.getBounds();
        int i2 = bounds.left;
        int i3 = bounds.top;
        int i4 = bounds.right;
        int i5 = bounds.bottom;
        mutate.setBounds(0, 0, roundToInt, roundToInt2);
        mutate.draw(new Canvas(createBitmap));
        mutate.setBounds(i2, i3, i4, i5);
        return createBitmap;
    }

    public static final RealImageLoader create(Context context) {
        final ImageLoader$Builder imageLoader$Builder = new ImageLoader$Builder();
        imageLoader$Builder.applicationContext = context.getApplicationContext();
        imageLoader$Builder.defaults = Requests.DEFAULT_REQUEST_OPTIONS;
        imageLoader$Builder.options = new ImageLoaderOptions();
        final int i = 0;
        SynchronizedLazyImpl lazy = ResultKt.lazy(new Function0() { // from class: coil.ImageLoader$Builder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2;
                RealDiskCache realDiskCache;
                int i3 = 0;
                switch (i) {
                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                        Context context2 = (Context) imageLoader$Builder.applicationContext;
                        Bitmap.Config config = Utils.DEFAULT_BITMAP_CONFIG;
                        double d = 0.2d;
                        try {
                            Object systemService = context2.getSystemService((Class<Object>) ActivityManager.class);
                            Intrinsics.checkNotNull(systemService);
                            if (((ActivityManager) systemService).isLowRamDevice()) {
                                d = 0.15d;
                            }
                        } catch (Exception unused) {
                        }
                        RealWeakMemoryCache realWeakMemoryCache = new RealWeakMemoryCache(0);
                        if (d > 0.0d) {
                            Bitmap.Config config2 = Utils.DEFAULT_BITMAP_CONFIG;
                            try {
                                Object systemService2 = context2.getSystemService((Class<Object>) ActivityManager.class);
                                Intrinsics.checkNotNull(systemService2);
                                ActivityManager activityManager = (ActivityManager) systemService2;
                                i2 = (context2.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass();
                            } catch (Exception unused2) {
                                i2 = 256;
                            }
                            double d2 = 1024;
                            i3 = (int) (d * i2 * d2 * d2);
                        }
                        return new RealMemoryCache(i3 > 0 ? new RealStrongMemoryCache(i3, realWeakMemoryCache) : new ConnectionPool(3, realWeakMemoryCache), realWeakMemoryCache);
                    default:
                        ImageLoader$Builder imageLoader$Builder2 = imageLoader$Builder;
                        SingletonDiskCache singletonDiskCache = SingletonDiskCache.INSTANCE;
                        Context context3 = (Context) imageLoader$Builder2.applicationContext;
                        synchronized (singletonDiskCache) {
                            try {
                                realDiskCache = SingletonDiskCache.instance;
                                if (realDiskCache == null) {
                                    DiskCache$Builder diskCache$Builder = new DiskCache$Builder();
                                    diskCache$Builder.fileSystem = FileSystem.SYSTEM;
                                    diskCache$Builder.maxSizePercent = 0.02d;
                                    diskCache$Builder.minimumMaxSizeBytes = 10485760L;
                                    diskCache$Builder.maximumMaxSizeBytes = 262144000L;
                                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                                    diskCache$Builder.cleanupDispatcher = DefaultIoScheduler.INSTANCE;
                                    Bitmap.Config config3 = Utils.DEFAULT_BITMAP_CONFIG;
                                    File cacheDir = context3.getCacheDir();
                                    if (cacheDir == null) {
                                        throw new IllegalStateException("cacheDir == null");
                                    }
                                    cacheDir.mkdirs();
                                    File resolve = FilesKt.resolve(cacheDir);
                                    String str = Path.DIRECTORY_SEPARATOR;
                                    diskCache$Builder.directory = Path.Companion.get$default(resolve);
                                    realDiskCache = diskCache$Builder.build();
                                    SingletonDiskCache.instance = realDiskCache;
                                }
                            } finally {
                            }
                        }
                        return realDiskCache;
                }
            }
        });
        final int i2 = 1;
        SynchronizedLazyImpl lazy2 = ResultKt.lazy(new Function0() { // from class: coil.ImageLoader$Builder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i22;
                RealDiskCache realDiskCache;
                int i3 = 0;
                switch (i2) {
                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                        Context context2 = (Context) imageLoader$Builder.applicationContext;
                        Bitmap.Config config = Utils.DEFAULT_BITMAP_CONFIG;
                        double d = 0.2d;
                        try {
                            Object systemService = context2.getSystemService((Class<Object>) ActivityManager.class);
                            Intrinsics.checkNotNull(systemService);
                            if (((ActivityManager) systemService).isLowRamDevice()) {
                                d = 0.15d;
                            }
                        } catch (Exception unused) {
                        }
                        RealWeakMemoryCache realWeakMemoryCache = new RealWeakMemoryCache(0);
                        if (d > 0.0d) {
                            Bitmap.Config config2 = Utils.DEFAULT_BITMAP_CONFIG;
                            try {
                                Object systemService2 = context2.getSystemService((Class<Object>) ActivityManager.class);
                                Intrinsics.checkNotNull(systemService2);
                                ActivityManager activityManager = (ActivityManager) systemService2;
                                i22 = (context2.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass();
                            } catch (Exception unused2) {
                                i22 = 256;
                            }
                            double d2 = 1024;
                            i3 = (int) (d * i22 * d2 * d2);
                        }
                        return new RealMemoryCache(i3 > 0 ? new RealStrongMemoryCache(i3, realWeakMemoryCache) : new ConnectionPool(3, realWeakMemoryCache), realWeakMemoryCache);
                    default:
                        ImageLoader$Builder imageLoader$Builder2 = imageLoader$Builder;
                        SingletonDiskCache singletonDiskCache = SingletonDiskCache.INSTANCE;
                        Context context3 = (Context) imageLoader$Builder2.applicationContext;
                        synchronized (singletonDiskCache) {
                            try {
                                realDiskCache = SingletonDiskCache.instance;
                                if (realDiskCache == null) {
                                    DiskCache$Builder diskCache$Builder = new DiskCache$Builder();
                                    diskCache$Builder.fileSystem = FileSystem.SYSTEM;
                                    diskCache$Builder.maxSizePercent = 0.02d;
                                    diskCache$Builder.minimumMaxSizeBytes = 10485760L;
                                    diskCache$Builder.maximumMaxSizeBytes = 262144000L;
                                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                                    diskCache$Builder.cleanupDispatcher = DefaultIoScheduler.INSTANCE;
                                    Bitmap.Config config3 = Utils.DEFAULT_BITMAP_CONFIG;
                                    File cacheDir = context3.getCacheDir();
                                    if (cacheDir == null) {
                                        throw new IllegalStateException("cacheDir == null");
                                    }
                                    cacheDir.mkdirs();
                                    File resolve = FilesKt.resolve(cacheDir);
                                    String str = Path.DIRECTORY_SEPARATOR;
                                    diskCache$Builder.directory = Path.Companion.get$default(resolve);
                                    realDiskCache = diskCache$Builder.build();
                                    SingletonDiskCache.instance = realDiskCache;
                                }
                            } finally {
                            }
                        }
                        return realDiskCache;
                }
            }
        });
        SynchronizedLazyImpl lazy3 = ResultKt.lazy(new App$$ExternalSyntheticLambda3(1));
        EmptyList emptyList = EmptyList.INSTANCE;
        return new RealImageLoader((Context) imageLoader$Builder.applicationContext, (DefaultRequestOptions) imageLoader$Builder.defaults, lazy, lazy2, lazy3, new ComponentRegistry(emptyList, emptyList, emptyList, emptyList, emptyList), (ImageLoaderOptions) imageLoader$Builder.options);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Continuation createCoroutineUnintercepted(final Continuation continuation, final Continuation continuation2, final Function2 function2) {
        Intrinsics.checkNotNullParameter(function2, "<this>");
        if (function2 instanceof BaseContinuationImpl) {
            return ((BaseContinuationImpl) function2).create(continuation, continuation2);
        }
        final CoroutineContext context = continuation2.getContext();
        return context == EmptyCoroutineContext.INSTANCE ? new RestrictedContinuationImpl(continuation2) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$3
            public int label;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("This coroutine had already completed");
                    }
                    this.label = 2;
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                this.label = 1;
                ResultKt.throwOnFailure(obj);
                Function2 function22 = function2;
                Intrinsics.checkNotNull(function22, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(2, function22);
                return function22.invoke(continuation, this);
            }
        } : new ContinuationImpl(continuation2, context) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$4
            public int label;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("This coroutine had already completed");
                    }
                    this.label = 2;
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                this.label = 1;
                ResultKt.throwOnFailure(obj);
                Function2 function22 = function2;
                Intrinsics.checkNotNull(function22, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(2, function22);
                return function22.invoke(continuation, this);
            }
        };
    }

    public static long divide(long j, long j2, RoundingMode roundingMode) {
        roundingMode.getClass();
        long j3 = j / j2;
        long j4 = j - (j2 * j3);
        if (j4 == 0) {
            return j3;
        }
        int i = ((int) ((j ^ j2) >> 63)) | 1;
        switch (LongMath$1.$SwitchMap$java$math$RoundingMode[roundingMode.ordinal()]) {
            case 1:
                if (j4 == 0) {
                    return j3;
                }
                throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
            case 2:
                return j3;
            case 3:
                if (i >= 0) {
                    return j3;
                }
                break;
            case 4:
                break;
            case OffsetKt.Right /* 5 */:
                if (i <= 0) {
                    return j3;
                }
                break;
            case OffsetKt.End /* 6 */:
            case 7:
            case 8:
                long abs = Math.abs(j4);
                long abs2 = abs - (Math.abs(j2) - abs);
                if (abs2 == 0) {
                    if (roundingMode != RoundingMode.HALF_UP && (roundingMode != RoundingMode.HALF_EVEN || (1 & j3) == 0)) {
                        return j3;
                    }
                } else if (abs2 <= 0) {
                    return j3;
                }
                break;
            default:
                throw new AssertionError();
        }
        return j3 + i;
    }

    public static Modifier draggableHandle$default(ReorderableCollectionItemScopeImpl reorderableCollectionItemScopeImpl, Function1 onDragStarted) {
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        App$$ExternalSyntheticLambda3 app$$ExternalSyntheticLambda3 = new App$$ExternalSyntheticLambda3(24);
        reorderableCollectionItemScopeImpl.getClass();
        Intrinsics.checkNotNullParameter(onDragStarted, "onDragStarted");
        return Actual_jvmKt.composed(companion, new DspPartsKt$ToggleCard$1(reorderableCollectionItemScopeImpl, true, (MutableInteractionSourceImpl) null, onDragStarted, (Function0) app$$ExternalSyntheticLambda3));
    }

    public static long gcd(long j, long j2) {
        zaa.checkNonNegative(j, "a");
        zaa.checkNonNegative(j2, "b");
        if (j == 0) {
            return j2;
        }
        if (j2 == 0) {
            return j;
        }
        int numberOfTrailingZeros = Long.numberOfTrailingZeros(j);
        long j3 = j >> numberOfTrailingZeros;
        int numberOfTrailingZeros2 = Long.numberOfTrailingZeros(j2);
        long j4 = j2 >> numberOfTrailingZeros2;
        while (j3 != j4) {
            long j5 = j3 - j4;
            long j6 = (j5 >> 63) & j5;
            long j7 = (j5 - j6) - j6;
            j4 += j6;
            j3 = j7 >> Long.numberOfTrailingZeros(j7);
        }
        return j3 << Math.min(numberOfTrailingZeros, numberOfTrailingZeros2);
    }

    public static TextStyle getBody(ComposerImpl composerImpl) {
        return system(17, null, false, composerImpl, 6);
    }

    public static TextStyle getCaption(ComposerImpl composerImpl) {
        return system(12, null, false, composerImpl, 6);
    }

    public static TextStyle getFootnote(ComposerImpl composerImpl) {
        return system(13, null, false, composerImpl, 6);
    }

    public static TextStyle getSubheadline(ComposerImpl composerImpl) {
        return system(15, null, false, composerImpl, 6);
    }

    public static Continuation intercepted(Continuation continuation) {
        Intrinsics.checkNotNullParameter(continuation, "<this>");
        ContinuationImpl continuationImpl = continuation instanceof ContinuationImpl ? (ContinuationImpl) continuation : null;
        if (continuationImpl == null) {
            return continuation;
        }
        Continuation continuation2 = continuationImpl.intercepted;
        if (continuation2 != null) {
            return continuation2;
        }
        ContinuationInterceptor continuationInterceptor = (ContinuationInterceptor) continuationImpl.getContext().get(ContinuationInterceptor.Key.$$INSTANCE);
        Continuation dispatchedContinuation = continuationInterceptor != null ? new DispatchedContinuation((CoroutineDispatcher) continuationInterceptor, continuationImpl) : continuationImpl;
        continuationImpl.intercepted = dispatchedContinuation;
        return dispatchedContinuation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6, types: [kotlin.Result$Failure] */
    public static final Bitmap resized(Bitmap bitmap, int i) {
        Bitmap bitmap2;
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        int max = Math.max(bitmap.getWidth(), bitmap.getHeight());
        if (max <= i || max <= 0 || i <= 0) {
            return bitmap;
        }
        float f = i / max;
        try {
            bitmap2 = Bitmap.createScaledBitmap(bitmap, Math.max(1, MathKt.roundToInt(bitmap.getWidth() * f)), Math.max(1, MathKt.roundToInt(bitmap.getHeight() * f)), true);
        } catch (Throwable th) {
            bitmap2 = ResultKt.createFailure(th);
        }
        if (!(bitmap2 instanceof Result.Failure)) {
            bitmap = bitmap2;
        }
        return bitmap;
    }

    public static long saturatedMultiply(long j, long j2) {
        int numberOfLeadingZeros = Long.numberOfLeadingZeros(~j2) + Long.numberOfLeadingZeros(j2) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j);
        if (numberOfLeadingZeros > 65) {
            return j * j2;
        }
        long j3 = ((j ^ j2) >>> 63) + Long.MAX_VALUE;
        if ((numberOfLeadingZeros < 64) || ((j2 == Long.MIN_VALUE) & (j < 0))) {
            return j3;
        }
        long j4 = j * j2;
        return (j == 0 || j4 / j == j2) ? j4 : j3;
    }

    /* renamed from: shadowPaint-ek8zF_U, reason: not valid java name */
    public static final Paint m652shadowPaintek8zF_U(float f, float f2, long j) {
        long Color;
        if (Color.m315getAlphaimpl(j) <= 0.004f || f <= 0.0f) {
            return null;
        }
        Paint paint = new Paint(1);
        paint.setColor(0);
        Color = ColorKt.Color(Color.m319getRedimpl(j), Color.m318getGreenimpl(j), Color.m316getBlueimpl(j), Math.min(Color.m315getAlphaimpl(j), 0.99f), Color.m317getColorSpaceimpl(j));
        paint.setShadowLayer(f, 0.0f, f2, ColorKt.m336toArgb8_81llA(Color));
        return paint;
    }

    public static TextStyle system(Number size, FontWeight fontWeight, boolean z, ComposerImpl composerImpl, int i) {
        Intrinsics.checkNotNullParameter(size, "size");
        return new TextStyle(0L, TextUnitKt.pack(size.floatValue(), 4294967296L), (i & 2) != 0 ? FontWeight.Normal : fontWeight, (i & 4) != 0 ? false : z ? FontFamily.Monospace : (FontFamily) composerImpl.consume(SonoraThemeKt.LocalAppFontFamily), 0L, 0, 0L, 16777177);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003a, code lost:
    
        if (r4.isFile() != false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Uri uri(ArtworkStore artworkStore, String str) {
        File fullFile;
        if (str != null && str.length() != 0) {
            int intValue = artworkStore.revision$delegate.getIntValue();
            if (intValue != ArtworkProvider.knownRevision) {
                ArtworkProvider.known.clear();
                ArtworkProvider.knownRevision = intValue;
            }
            HashMap hashMap = ArtworkProvider.known;
            if (hashMap.containsKey(str)) {
                return (Uri) hashMap.get(str);
            }
            if (str.length() != 0) {
                fullFile = artworkStore.fullFile(str);
            }
            fullFile = null;
            r0 = fullFile != null ? new Uri.Builder().scheme("content").authority("com.sonora.player.artwork").appendPath(str).appendQueryParameter("v", String.valueOf(fullFile.lastModified())).build() : null;
            hashMap.put(str, r0);
        }
        return r0;
    }

    public static Object wrapWithContinuationImpl(Function2 function2, Object obj, Continuation continuation) {
        Intrinsics.checkNotNullParameter(function2, "<this>");
        CoroutineContext context = continuation.getContext();
        Object intrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$1 = context == EmptyCoroutineContext.INSTANCE ? new IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$1(continuation) : new IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$2(continuation, context);
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(2, function2);
        return function2.invoke(obj, intrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$1);
    }

    public static String zza(zzec zzecVar) {
        StringBuilder sb = new StringBuilder(zzecVar.zzd());
        for (int i = 0; i < zzecVar.zzd(); i++) {
            byte zza = zzecVar.zza(i);
            if (zza == 34) {
                sb.append("\\\"");
            } else if (zza == 39) {
                sb.append("\\'");
            } else if (zza != 92) {
                switch (zza) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case OffsetKt.Start /* 9 */:
                        sb.append("\\t");
                        break;
                    case OffsetKt.Left /* 10 */:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (zza < 32 || zza > 126) {
                            sb.append('\\');
                            sb.append((char) (((zza >>> 6) & 3) + 48));
                            sb.append((char) (((zza >>> 3) & 7) + 48));
                            sb.append((char) ((zza & 7) + 48));
                            break;
                        } else {
                            sb.append((char) zza);
                            break;
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public CompositeDecoder beginStructure(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this;
    }

    public abstract long contentLength();

    public abstract MediaType contentType();

    @Override // kotlinx.serialization.encoding.Decoder
    public boolean decodeBoolean() {
        decodeValue();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public boolean decodeBooleanElement(SerialDescriptor descriptor, int i) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return decodeBoolean();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public abstract byte decodeByte();

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public byte decodeByteElement(PrimitiveArrayDescriptor descriptor, int i) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return decodeByte();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public char decodeChar() {
        decodeValue();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public char decodeCharElement(PrimitiveArrayDescriptor descriptor, int i) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return decodeChar();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public double decodeDouble() {
        decodeValue();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public double decodeDoubleElement(SerialDescriptor descriptor, int i) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return decodeDouble();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public int decodeEnum(SerialDescriptor enumDescriptor) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        decodeValue();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public float decodeFloat() {
        decodeValue();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public float decodeFloatElement(SerialDescriptor descriptor, int i) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return decodeFloat();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public Decoder decodeInline(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this;
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public Decoder decodeInlineElement(PrimitiveArrayDescriptor descriptor, int i) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return decodeInline(descriptor.getElementDescriptor(i));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public abstract int decodeInt();

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public int decodeIntElement(SerialDescriptor descriptor, int i) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return decodeInt();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public abstract long decodeLong();

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public long decodeLongElement(SerialDescriptor descriptor, int i) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return decodeLong();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public boolean decodeNotNullMark() {
        return true;
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public Object decodeNullableSerializableElement(SerialDescriptor descriptor, int i, KSerializer deserializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        if (deserializer.getDescriptor().isNullable() || decodeNotNullMark()) {
            return decodeSerializableValue$1(deserializer);
        }
        return null;
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public Object decodeSerializableElement(SerialDescriptor descriptor, int i, KSerializer deserializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return decodeSerializableValue$1(deserializer);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public Object decodeSerializableValue$1(KSerializer deserializer) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return deserializer.deserialize(this);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public abstract short decodeShort();

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public short decodeShortElement(PrimitiveArrayDescriptor descriptor, int i) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return decodeShort();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public String decodeString() {
        decodeValue();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public String decodeStringElement(SerialDescriptor descriptor, int i) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return decodeString();
    }

    public void decodeValue() {
        throw new SerializationException(Reflection.getOrCreateKotlinClass(getClass()) + " can't retrieve untyped values");
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public void endStructure(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    public abstract void writeTo(RealBufferedSink realBufferedSink);
}
