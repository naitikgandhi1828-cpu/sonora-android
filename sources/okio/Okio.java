package okio;

import android.content.Context;
import android.media.MediaFormat;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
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
import androidx.compose.foundation.lazy.LazyListMeasureResult;
import androidx.compose.foundation.lazy.LazyListMeasuredItem;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListState$scrollToItem$2;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt;
import androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.Latch$await$2$2;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableDoubleState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.ContentScale$Companion$Fit$1;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Density;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.media3.extractor.Ac4Util$SyncFrameInfo;
import androidx.media3.extractor.ts.TsUtil;
import coil.Coil;
import coil.ImageLoaders;
import coil.RealImageLoader;
import coil.compose.AsyncImageKt;
import coil.compose.AsyncImagePainter;
import coil.compose.AsyncImageState;
import coil.compose.EqualityDelegateKt$DefaultModelEqualityDelegate$1;
import coil.compose.LocalImageLoaderKt;
import coil.network.HttpException;
import coil.size.Dimension;
import coil.util.Bitmaps;
import coil.util.Collections;
import coil.util.Contexts;
import coil.util.Lifecycles;
import com.google.android.gms.internal.auth.zzdt;
import com.google.android.gms.internal.auth.zzec;
import com.google.android.gms.internal.auth.zzev;
import com.google.android.gms.internal.auth.zzez;
import com.google.android.gms.internal.auth.zzfb;
import com.google.android.gms.internal.auth.zzga;
import com.google.android.gms.internal.auth.zzgi;
import com.google.android.gms.internal.auth.zzha;
import com.sonora.player.App;
import com.sonora.player.App$$ExternalSyntheticLambda0;
import com.sonora.player.MainActivity$$ExternalSyntheticLambda1;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.drive.DriveFolderRef;
import com.sonora.player.drive.DriveItem;
import com.sonora.player.drive.DriveItemState$Downloaded;
import com.sonora.player.drive.DriveItemState$Downloading;
import com.sonora.player.drive.DriveItemState$NotDownloaded;
import com.sonora.player.drive.DriveItemState$Queued;
import com.sonora.player.drive.GoogleDriveManager;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.Track;
import com.sonora.player.tags.BytesKt;
import com.sonora.player.tags.TagSet;
import com.sonora.player.ui.browse.RootViewKt$$ExternalSyntheticLambda12;
import com.sonora.player.ui.common.AlertButton;
import com.sonora.player.ui.common.ButtonRole;
import com.sonora.player.ui.common.ComponentsKt;
import com.sonora.player.ui.common.ComponentsKt$$ExternalSyntheticLambda3;
import com.sonora.player.ui.common.DialogsKt;
import com.sonora.player.ui.common.ListsKt;
import com.sonora.player.ui.common.ListsKt$sectionItems$$inlined$itemsIndexed$2;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda4;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda8;
import com.sonora.player.ui.common.MenusKt$ThemedMenu$1;
import com.sonora.player.ui.common.SheetDetents;
import com.sonora.player.ui.common.SheetsKt$$ExternalSyntheticLambda1;
import com.sonora.player.ui.common.SonoraThemeKt;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.drive.ComposableSingletons$DriveBrowserViewKt;
import com.sonora.player.ui.drive.DriveBrowserState;
import com.sonora.player.ui.drive.DriveBrowserViewKt$$ExternalSyntheticLambda4;
import com.sonora.player.ui.drive.DriveBrowserViewKt$DriveBrowserView$1$1;
import com.sonora.player.ui.drive.DriveBrowserViewKt$DriveBrowserView$3;
import com.sonora.player.ui.dsp.DspEntryKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.nav.Navigator;
import com.sonora.player.ui.nav.NavigatorKt;
import com.sonora.player.ui.player.ComposableSingletons$QueueViewKt;
import com.sonora.player.ui.player.QueueSlot;
import com.sonora.player.ui.player.QueueSlots;
import com.sonora.player.ui.player.QueueViewKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.player.QueueViewKt$$ExternalSyntheticLambda5;
import com.sonora.player.ui.player.QueueViewKt$QueueList$1$1;
import com.sonora.player.ui.player.QueueViewKt$QueueList$reorder$1$1;
import com.sonora.player.ui.player.QueueViewKt$QueueSheet$1;
import com.sonora.player.ui.player.QueueViewKt$QueueTab$1;
import com.sonora.player.ui.player.QueueViewKt$QueueTab$2;
import com.sonora.player.ui.tags.TagsEntryKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.tags.TagsUiSupportKt$$ExternalSyntheticLambda0;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.time.DurationKt;
import kotlinx.coroutines.CoroutineContextKt$$ExternalSyntheticLambda0;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorImpl;
import kotlinx.serialization.descriptors.StructureKind;
import okhttp3.MediaType;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import okio.Okio;
import sh.calvin.reorderable.DraggableKt$draggable$3;
import sh.calvin.reorderable.ReorderableCollectionItemScopeImpl;
import sh.calvin.reorderable.ReorderableLazyListState;

/* loaded from: classes.dex */
public abstract class Okio {
    public static final void DriveBrowserView(DriveFolderRef folder, ComposerImpl composerImpl, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(folder, "folder");
        composerImpl.startRestartGroup(380228821);
        if ((((i & 6) == 0 ? (composerImpl.changedInstance(folder) ? 4 : 2) | i : i) & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            i2 = i;
        } else {
            GoogleDriveManager drive = App.getDrive();
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            Navigator navigator = (Navigator) composerImpl.consume(NavigatorKt.LocalNavigator);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (rememberedValue == obj) {
                rememberedValue = Transition$$ExternalSyntheticOutline0.m(AnchoredGroupPath.createCompositionCoroutineScope(composerImpl), composerImpl);
            }
            ContextScope contextScope = ((CompositionScopedCoroutineScopeCanceller) rememberedValue).coroutineScope;
            composerImpl.startReplaceGroup(-1002122271);
            boolean changed = composerImpl.changed(folder.id);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changed || rememberedValue2 == obj) {
                rememberedValue2 = new DriveBrowserState(folder, drive);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            DriveBrowserState driveBrowserState = (DriveBrowserState) rememberedValue2;
            Object m = ErrorCode$EnumUnboxingLocalUtility.m(-1002119413, composerImpl, false);
            if (m == obj) {
                m = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, NeverEqualPolicy.INSTANCE$3);
                composerImpl.updateRememberedValue(m);
            }
            MutableState mutableState = (MutableState) m;
            composerImpl.end(false);
            Object obj2 = (List) driveBrowserState.items$delegate.getValue();
            composerImpl.startReplaceGroup(-1002117563);
            boolean changed2 = composerImpl.changed(obj2);
            Object rememberedValue3 = composerImpl.rememberedValue();
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = driveBrowserState.items$delegate;
            Object obj3 = rememberedValue3;
            if (changed2 || rememberedValue3 == obj) {
                List list = (List) parcelableSnapshotMutableState.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : list) {
                    if (((DriveItem) obj4).isFolder) {
                        arrayList.add(obj4);
                    }
                }
                composerImpl.updateRememberedValue(arrayList);
                obj3 = arrayList;
            }
            List list2 = (List) obj3;
            composerImpl.end(false);
            Object obj5 = (List) parcelableSnapshotMutableState.getValue();
            composerImpl.startReplaceGroup(-1002115098);
            boolean changed3 = composerImpl.changed(obj5);
            Object rememberedValue4 = composerImpl.rememberedValue();
            Object obj6 = rememberedValue4;
            if (changed3 || rememberedValue4 == obj) {
                List list3 = (List) parcelableSnapshotMutableState.getValue();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj7 : list3) {
                    if (!((DriveItem) obj7).isFolder) {
                        arrayList2.add(obj7);
                    }
                }
                composerImpl.updateRememberedValue(arrayList2);
                obj6 = arrayList2;
            }
            List list4 = (List) obj6;
            composerImpl.end(false);
            boolean z = folder.kind == DriveFolderRef.Kind.folder;
            composerImpl.startReplaceGroup(-1002105946);
            boolean changedInstance = composerImpl.changedInstance(driveBrowserState);
            Object rememberedValue5 = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue5 == obj) {
                rememberedValue5 = new DriveBrowserViewKt$DriveBrowserView$1$1(driveBrowserState, null);
                composerImpl.updateRememberedValue(rememberedValue5);
            }
            composerImpl.end(false);
            AnchoredGroupPath.LaunchedEffect(composerImpl, driveBrowserState, (Function2) rememberedValue5);
            ComposableLambdaImpl rememberComposableLambda = ThreadMap_jvmKt.rememberComposableLambda(536717897, new DraggableKt$draggable$3(z, drive, folder, contextScope, driveBrowserState, mutableState, 2), composerImpl);
            ComposableLambdaImpl composableLambdaImpl = ComposableSingletons$DriveBrowserViewKt.f30lambda1;
            ComposableLambdaImpl rememberComposableLambda2 = ThreadMap_jvmKt.rememberComposableLambda(2094118871, new DriveBrowserViewKt$DriveBrowserView$3(driveBrowserState, z, folder, drive, theme, contextScope, list2, navigator, list4, mutableState), composerImpl);
            i2 = i;
            Bitmaps.m661ThemedScaffoldFItCLgY(folder.name, null, false, null, null, null, rememberComposableLambda, composableLambdaImpl, 0L, rememberComposableLambda2, composerImpl, 819462144, 318);
            if (((Boolean) mutableState.getValue()).booleanValue()) {
                String str = "Download “" + folder.name + "”?";
                composerImpl.startReplaceGroup(-1001960817);
                boolean changedInstance2 = composerImpl.changedInstance(drive) | composerImpl.changedInstance(folder);
                Object rememberedValue6 = composerImpl.rememberedValue();
                if (changedInstance2 || rememberedValue6 == obj) {
                    rememberedValue6 = new DriveBrowserViewKt$$ExternalSyntheticLambda4(drive, folder, 0);
                    composerImpl.updateRememberedValue(rememberedValue6);
                }
                composerImpl.end(false);
                List listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new AlertButton[]{new AlertButton("Download All Songs", null, (Function0) rememberedValue6, 6), new AlertButton("Cancel", ButtonRole.cancel, null, 12)});
                composerImpl.startReplaceGroup(-1001954230);
                Object rememberedValue7 = composerImpl.rememberedValue();
                if (rememberedValue7 == obj) {
                    rememberedValue7 = new MenusKt$$ExternalSyntheticLambda4(mutableState, 2);
                    composerImpl.updateRememberedValue(rememberedValue7);
                }
                composerImpl.end(false);
                DialogsKt.ThemedConfirmationDialog(str, "Sonora downloads every song in this folder and in the folders inside it. Songs you already have are skipped. Keep Sonora open until it finishes.", listOf, (Function0) rememberedValue7, composerImpl, 3120);
            }
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MainActivity$$ExternalSyntheticLambda1(i2, 6, folder);
        }
    }

    public static final void DriveSongRow(DriveItem item, DriveFolderRef driveFolderRef, ComposerImpl composerImpl, int i) {
        int i2;
        Object obj;
        int i3;
        composerImpl.startRestartGroup(430982302);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(item) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(driveFolderRef) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            i3 = i;
        } else {
            GoogleDriveManager drive = App.getDrive();
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            Intrinsics.checkNotNullParameter(item, "item");
            Map activeBytes = drive.getActiveBytes();
            String str = item.id;
            if (((Long) activeBytes.get(str)) != null) {
                Long l = item.size;
                obj = (l == null || l.longValue() <= 0) ? new DriveItemState$Downloading(null) : new DriveItemState$Downloading(Double.valueOf(Math.min(1.0d, r3.longValue() / l.longValue())));
            } else {
                obj = drive.getQueuedIDs().contains(str) ? DriveItemState$Queued.INSTANCE : ((Map) drive.downloaded$delegate.getValue()).containsKey(str) ? DriveItemState$Downloaded.INSTANCE : DriveItemState$NotDownloaded.INSTANCE;
            }
            Object obj2 = obj;
            composerImpl.startReplaceGroup(-967576886);
            boolean changed = ((i2 & 14) == 4) | composerImpl.changed(obj2) | composerImpl.changedInstance(drive) | composerImpl.changedInstance(driveFolderRef);
            Object rememberedValue = composerImpl.rememberedValue();
            if (changed || rememberedValue == Composer$Companion.Empty) {
                Object sheetsKt$$ExternalSyntheticLambda1 = new SheetsKt$$ExternalSyntheticLambda1(obj2, drive, item, driveFolderRef, 5);
                composerImpl.updateRememberedValue(sheetsKt$$ExternalSyntheticLambda1);
                rememberedValue = sheetsKt$$ExternalSyntheticLambda1;
            }
            composerImpl.end(false);
            i3 = i;
            ListsKt.ThemedRow(null, false, (Function0) rememberedValue, null, null, null, ThreadMap_jvmKt.rememberComposableLambda(745685848, new MenusKt$ThemedMenu$1(obj2, theme, item, 2), composerImpl), composerImpl, 1572864, 59);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new TagsEntryKt$$ExternalSyntheticLambda0(item, driveFolderRef, i3, 7);
        }
    }

    public static final void DriveStateIcon(Contexts contexts, Modifier modifier, ComposerImpl composerImpl, int i) {
        int i2;
        Modifier modifier2;
        composerImpl.startRestartGroup(96122898);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(contexts) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (((i2 | 48) & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            modifier2 = Modifier.Companion.$$INSTANCE;
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            Modifier m103size3ABfNKs = SizeKt.m103size3ABfNKs(modifier2, 28);
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
            int i3 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m103size3ABfNKs);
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
            if (contexts.equals(DriveItemState$NotDownloaded.INSTANCE)) {
                composerImpl.startReplaceGroup(1970322564);
                Dimension.m657SFIcon_UE9MAk("arrow.down.circle", null, 24, theme.accent, "Download", composerImpl, 24966, 2);
                composerImpl.end(false);
            } else if (contexts.equals(DriveItemState$Queued.INSTANCE)) {
                composerImpl.startReplaceGroup(1970327326);
                Dimension.m657SFIcon_UE9MAk("clock", null, 24, theme.textSecondary, "Waiting", composerImpl, 24966, 2);
                composerImpl.end(false);
            } else if (contexts instanceof DriveItemState$Downloading) {
                composerImpl.startReplaceGroup(950771682);
                final Double d = ((DriveItemState$Downloading) contexts).fraction;
                if (d != null) {
                    composerImpl.startReplaceGroup(950851631);
                    final long j = theme.separator;
                    Modifier m103size3ABfNKs2 = SizeKt.m103size3ABfNKs(modifier2, 18);
                    composerImpl.startReplaceGroup(1970339760);
                    boolean changed = composerImpl.changed(j) | composerImpl.changed(d);
                    final long j2 = theme.accent;
                    boolean changed2 = composerImpl.changed(j2) | changed;
                    Object rememberedValue = composerImpl.rememberedValue();
                    if (changed2 || rememberedValue == Composer$Companion.Empty) {
                        rememberedValue = new Function1() { // from class: com.sonora.player.ui.drive.DriveBrowserViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                DrawScope Canvas = (DrawScope) obj;
                                Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
                                float mo59toPx0680j_4 = Canvas.mo59toPx0680j_4((float) 2.5d);
                                float f = mo59toPx0680j_4 / 2;
                                long Size = FragmentManager$FragmentIntentSenderContract.Size(Size.m294getWidthimpl(Canvas.mo391getSizeNHjbRc()) - mo59toPx0680j_4, Size.m292getHeightimpl(Canvas.mo391getSizeNHjbRc()) - mo59toPx0680j_4);
                                Canvas.mo366drawArcyD3GUKo(j, 0.0f, 360.0f, TsUtil.Offset(f, f), Size, (r25 & 64) != 0 ? 1.0f : 0.0f, new Stroke(mo59toPx0680j_4, 0.0f, 0, 0, null, 30), null, 3);
                                Canvas.mo366drawArcyD3GUKo(j2, -90.0f, ((float) Math.max(0.03d, Math.min(1.0d, d.doubleValue()))) * 360.0f, TsUtil.Offset(f, f), Size, (r25 & 64) != 0 ? 1.0f : 0.0f, new Stroke(mo59toPx0680j_4, 0.0f, 1, 0, null, 26), null, 3);
                                return Unit.INSTANCE;
                            }
                        };
                        composerImpl.updateRememberedValue(rememberedValue);
                    }
                    composerImpl.end(false);
                    ImageKt.Canvas(m103size3ABfNKs2, (Function1) rememberedValue, composerImpl, 6);
                    composerImpl.end(false);
                } else {
                    composerImpl.startReplaceGroup(951795674);
                    DurationKt.m735ThemedSpinnerFNF3uiM(null, true, 0L, composerImpl, 48, 5);
                    composerImpl.end(false);
                }
                composerImpl.end(false);
            } else {
                if (!contexts.equals(DriveItemState$Downloaded.INSTANCE)) {
                    composerImpl.startReplaceGroup(1970321747);
                    composerImpl.end(false);
                    throw new HttpException();
                }
                composerImpl.startReplaceGroup(1970370221);
                Dimension.m657SFIcon_UE9MAk("checkmark.circle.fill", null, 24, theme.accent, "On this phone", composerImpl, 24966, 2);
                composerImpl.end(false);
            }
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new TagsEntryKt$$ExternalSyntheticLambda0(contexts, modifier2, i, 8);
        }
    }

    public static final void QueueHeader(int i, ComposerImpl composerImpl) {
        composerImpl.startRestartGroup(-1312621173);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            PlayerController player = App.getPlayer();
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(ImageKt.m34backgroundbw27NRU(SizeKt.FillWholeMaxWidth, theme.background, ColorKt.RectangleShape), ListsKt.ListHorizontalInset, 7);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
            int i2 = composerImpl.compoundKeyHash;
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
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i2))) {
                Scale$$ExternalSyntheticOutline0.m(i2, composerImpl, i2, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            String str = (String) player.queueSourceName$delegate.getValue();
            if (str.length() == 0) {
                str = "Up Next";
            }
            TextKt.m227Text4IGK_g(str, rowScopeInstance.weight(companion, 1.0f, true), theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(13, FontWeight.SemiBold, false, composerImpl, 4), composerImpl, 0, 3120, 55288);
            OffsetKt.Spacer(composerImpl, SizeKt.m103size3ABfNKs(companion, 8));
            QueueTimeLeft(0, composerImpl);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new QueueViewKt$$ExternalSyntheticLambda0(i, 7);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x02a3, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r46.rememberedValue(), java.lang.Integer.valueOf(r3)) == false) goto L93;
     */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.Collection, java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void QueueList(final boolean z, final boolean z2, ComposerImpl composerImpl, int i) {
        boolean z3;
        int i2;
        QueueSlot queueSlot;
        boolean z4;
        int i3;
        Iterator it;
        Object obj;
        int i4;
        int i5;
        boolean z5;
        boolean z6;
        Object obj2;
        Theme theme;
        Function0 function0;
        LazyListState lazyListState;
        Object obj3;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1;
        BoxScopeInstance boxScopeInstance;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13;
        Function0 function02;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14;
        Theme theme2;
        Modifier.Companion companion;
        final int i6;
        ComposerImpl composerImpl2;
        boolean z7;
        boolean z8;
        Unit unit;
        final boolean z9 = z2;
        composerImpl.startRestartGroup(-185840410);
        int i7 = (i & 6) == 0 ? (composerImpl.changed(z) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i7 |= composerImpl.changed(z9) ? 32 : 16;
        }
        if ((i7 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            i6 = i;
        } else {
            final PlayerController player = App.getPlayer();
            final MediaLibrary library = App.getLibrary();
            Theme theme3 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            List<String> queue = player.getQueue();
            int intValue = player.currentIndex$delegate.getIntValue();
            boolean playingState = player.getPlayingState();
            composerImpl.startReplaceGroup(-498812931);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj4 = Composer$Companion.Empty;
            Object obj5 = rememberedValue;
            if (rememberedValue == obj4) {
                QueueSlots queueSlots = new QueueSlots();
                queueSlots.nextKey = 1L;
                queueSlots.slots = EmptyList.INSTANCE;
                composerImpl.updateRememberedValue(queueSlots);
                obj5 = queueSlots;
            }
            QueueSlots queueSlots2 = (QueueSlots) obj5;
            composerImpl.end(false);
            composerImpl.startReplaceGroup(-498811569);
            boolean changed = composerImpl.changed(queue);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changed || rememberedValue2 == obj4) {
                queueSlots2.getClass();
                Intrinsics.checkNotNullParameter(queue, "queue");
                ?? r2 = queueSlots2.slots;
                if (r2.size() == queue.size()) {
                    Iterable indices = CollectionsKt__CollectionsKt.getIndices(r2);
                    if (!(indices instanceof Collection) || !((Collection) indices).isEmpty()) {
                        IntProgressionIterator it2 = indices.iterator();
                        while (it2.hasNext) {
                            int nextInt = it2.nextInt();
                            if (!Intrinsics.areEqual(((QueueSlot) r2.get(nextInt)).id, queue.get(nextInt))) {
                            }
                        }
                    }
                    rememberedValue2 = r2;
                    z3 = playingState;
                    i2 = intValue;
                    composerImpl.updateRememberedValue(rememberedValue2);
                }
                HashMap hashMap = new HashMap();
                Iterator it3 = r2.iterator();
                while (it3.hasNext()) {
                    QueueSlot queueSlot2 = (QueueSlot) it3.next();
                    String str = queueSlot2.id;
                    Object obj6 = hashMap.get(str);
                    if (obj6 == null) {
                        it = it3;
                        ArrayDeque arrayDeque = new ArrayDeque();
                        hashMap.put(str, arrayDeque);
                        obj6 = arrayDeque;
                    } else {
                        it = it3;
                    }
                    ((ArrayDeque) obj6).addLast(queueSlot2);
                    it3 = it;
                }
                ArrayList arrayList = new ArrayList(queue.size());
                for (String str2 : queue) {
                    ArrayDeque arrayDeque2 = (ArrayDeque) hashMap.get(str2);
                    if (arrayDeque2 == null || (queueSlot = (QueueSlot) arrayDeque2.removeFirstOrNull()) == null) {
                        z4 = playingState;
                        i3 = intValue;
                        long j = queueSlots2.nextKey;
                        queueSlots2.nextKey = j + 1;
                        queueSlot = new QueueSlot(j, str2);
                    } else {
                        z4 = playingState;
                        i3 = intValue;
                    }
                    arrayList.add(queueSlot);
                    intValue = i3;
                    playingState = z4;
                }
                z3 = playingState;
                i2 = intValue;
                queueSlots2.slots = arrayList;
                rememberedValue2 = arrayList;
                composerImpl.updateRememberedValue(rememberedValue2);
            } else {
                z3 = playingState;
                i2 = intValue;
            }
            final List list = (List) rememberedValue2;
            composerImpl.end(false);
            LazyListState rememberLazyListState = LazyListStateKt.rememberLazyListState(composerImpl);
            composerImpl.startReplaceGroup(-498806465);
            boolean changedInstance = composerImpl.changedInstance(queueSlots2) | composerImpl.changedInstance(player);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue3 == obj4) {
                rememberedValue3 = new QueueViewKt$QueueList$reorder$1$1(queueSlots2, player, null);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            composerImpl.end(false);
            final ReorderableLazyListState m741rememberReorderableLazyListStateTN_CM5M = DurationKt.m741rememberReorderableLazyListStateTN_CM5M(rememberLazyListState, null, (Function4) rememberedValue3, composerImpl, 14);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (rememberedValue4 == obj4) {
                rememberedValue4 = Transition$$ExternalSyntheticOutline0.m(AnchoredGroupPath.createCompositionCoroutineScope(composerImpl), composerImpl);
            }
            Object obj7 = ((CompositionScopedCoroutineScopeCanceller) rememberedValue4).coroutineScope;
            int mo53roundToPx0680j_4 = ((Density) composerImpl.consume(CompositionLocalsKt.LocalDensity)).mo53roundToPx0680j_4(59);
            int i8 = i7 & 14;
            MutableState rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(Boolean.valueOf(z), composerImpl);
            composerImpl.startReplaceGroup(-498789602);
            if (z2) {
                Unit unit2 = Unit.INSTANCE;
                composerImpl.startReplaceGroup(-498788244);
                boolean changed2 = composerImpl.changed(rememberLazyListState) | composerImpl.changed(mo53roundToPx0680j_4) | composerImpl.changedInstance(player) | composerImpl.changed(rememberUpdatedState);
                Object rememberedValue5 = composerImpl.rememberedValue();
                if (changed2 || rememberedValue5 == obj4) {
                    unit = unit2;
                    obj = obj4;
                    z5 = z3;
                    i4 = mo53roundToPx0680j_4;
                    i5 = i2;
                    obj2 = obj7;
                    theme = theme3;
                    Object queueViewKt$QueueList$1$1 = new QueueViewKt$QueueList$1$1(rememberLazyListState, mo53roundToPx0680j_4, player, rememberUpdatedState, null);
                    composerImpl.updateRememberedValue(queueViewKt$QueueList$1$1);
                    rememberedValue5 = queueViewKt$QueueList$1$1;
                } else {
                    obj = obj4;
                    unit = unit2;
                    z5 = z3;
                    i4 = mo53roundToPx0680j_4;
                    i5 = i2;
                    obj2 = obj7;
                    theme = theme3;
                }
                z6 = false;
                composerImpl.end(false);
                AnchoredGroupPath.LaunchedEffect(composerImpl, unit, (Function2) rememberedValue5);
            } else {
                obj = obj4;
                i4 = mo53roundToPx0680j_4;
                i5 = i2;
                z5 = z3;
                z6 = false;
                obj2 = obj7;
                theme = theme3;
            }
            composerImpl.end(z6);
            Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
            FillElement fillElement = SizeKt.FillWholeMaxSize;
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, z6);
            int i9 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, fillElement);
            ComposeUiNode.Companion.getClass();
            Function0 function03 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(function03);
            } else {
                composerImpl.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15 = ComposeUiNode.Companion.SetMeasurePolicy;
            AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$15);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$16 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$16);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$17 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting) {
                function0 = function03;
            } else {
                function0 = function03;
            }
            Scale$$ExternalSyntheticOutline0.m(i9, composerImpl, i9, composeUiNode$Companion$SetModifier$17);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$18 = ComposeUiNode.Companion.SetModifier;
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, composeUiNode$Companion$SetModifier$18);
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            PaddingValuesImpl m86PaddingValuesa9UjIt4$default = OffsetKt.m86PaddingValuesa9UjIt4$default(0.0f, z2 ? 76 : 24, 7);
            boolean z10 = !z2;
            composerImpl.startReplaceGroup(49193618);
            boolean changedInstance2 = ((i7 & 112) == 32) | composerImpl.changedInstance(list) | composerImpl.changed(m741rememberReorderableLazyListStateTN_CM5M) | composerImpl.changedInstance(library) | composerImpl.changed(i5) | composerImpl.changed(theme) | composerImpl.changedInstance(player);
            boolean z11 = i8 == 4;
            final boolean z12 = z5;
            boolean changed3 = changedInstance2 | z11 | composerImpl.changed(z12);
            Object rememberedValue6 = composerImpl.rememberedValue();
            Object obj8 = obj;
            if (changed3 || rememberedValue6 == obj8) {
                lazyListState = rememberLazyListState;
                z9 = z2;
                obj3 = obj8;
                composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$16;
                boxScopeInstance = boxScopeInstance2;
                final int i10 = i5;
                composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$17;
                final Theme theme4 = theme;
                composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$18;
                function02 = function0;
                composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$15;
                theme2 = theme;
                companion = companion2;
                Object obj9 = new Function1() { // from class: com.sonora.player.ui.player.QueueViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj10) {
                        LazyListIntervalContent ThemedList = (LazyListIntervalContent) obj10;
                        Intrinsics.checkNotNullParameter(ThemedList, "$this$ThemedList");
                        if (z2) {
                            ComposableLambdaImpl composableLambdaImpl = ComposableSingletons$QueueViewKt.f44lambda2;
                            ArrayList arrayList2 = ThemedList._headerIndexes;
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                ThemedList._headerIndexes = arrayList2;
                            }
                            arrayList2.add(Integer.valueOf(ThemedList.intervals.limit));
                            ThemedList.item("header", "header", composableLambdaImpl);
                        }
                        CoroutineContextKt$$ExternalSyntheticLambda0 coroutineContextKt$$ExternalSyntheticLambda0 = new CoroutineContextKt$$ExternalSyntheticLambda0(22);
                        final List list2 = list;
                        int size = list2.size();
                        Latch$await$2$2 latch$await$2$2 = new Latch$await$2$2(coroutineContextKt$$ExternalSyntheticLambda0, 22, list2);
                        ListsKt$sectionItems$$inlined$itemsIndexed$2 listsKt$sectionItems$$inlined$itemsIndexed$2 = new ListsKt$sectionItems$$inlined$itemsIndexed$2(3, list2);
                        final MediaLibrary mediaLibrary = library;
                        final PlayerController playerController = player;
                        final boolean z13 = z;
                        final boolean z14 = z12;
                        final ReorderableLazyListState reorderableLazyListState = m741rememberReorderableLazyListStateTN_CM5M;
                        final int i11 = i10;
                        final Theme theme5 = theme4;
                        ThemedList.items(size, latch$await$2$2, listsKt$sectionItems$$inlined$itemsIndexed$2, new ComposableLambdaImpl(-1091073711, new Function4() { // from class: com.sonora.player.ui.player.QueueViewKt$QueueList$lambda$31$lambda$27$lambda$26$$inlined$itemsIndexed$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(4);
                            }

                            @Override // kotlin.jvm.functions.Function4
                            public final Object invoke(Object obj11, Object obj12, Object obj13, Object obj14) {
                                int i12;
                                LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj11;
                                final int intValue2 = ((Number) obj12).intValue();
                                ComposerImpl composerImpl3 = (ComposerImpl) obj13;
                                int intValue3 = ((Number) obj14).intValue();
                                if ((intValue3 & 6) == 0) {
                                    i12 = (composerImpl3.changed(lazyItemScopeImpl) ? 4 : 2) | intValue3;
                                } else {
                                    i12 = intValue3;
                                }
                                if ((intValue3 & 48) == 0) {
                                    i12 |= composerImpl3.changed(intValue2) ? 32 : 16;
                                }
                                if ((i12 & 147) == 146 && composerImpl3.getSkipping()) {
                                    composerImpl3.skipToGroupEnd();
                                } else {
                                    final QueueSlot queueSlot3 = (QueueSlot) list2.get(intValue2);
                                    composerImpl3.startReplaceGroup(-1997200591);
                                    Long valueOf = Long.valueOf(queueSlot3.key);
                                    final PlayerController playerController2 = playerController;
                                    final MediaLibrary mediaLibrary2 = mediaLibrary;
                                    final boolean z15 = z13;
                                    final boolean z16 = z14;
                                    final int i13 = i11;
                                    final Theme theme6 = theme5;
                                    DurationKt.ReorderableItem(lazyItemScopeImpl, reorderableLazyListState, valueOf, null, false, null, ThreadMap_jvmKt.rememberComposableLambda(248025793, new Function4() { // from class: com.sonora.player.ui.player.QueueViewKt$QueueList$2$1$1$3$1
                                        @Override // kotlin.jvm.functions.Function4
                                        public final Object invoke(Object obj15, Object obj16, Object obj17, Object obj18) {
                                            int i14;
                                            final ReorderableCollectionItemScopeImpl ReorderableItem = (ReorderableCollectionItemScopeImpl) obj15;
                                            boolean booleanValue = ((Boolean) obj16).booleanValue();
                                            ComposerImpl composerImpl4 = (ComposerImpl) obj17;
                                            int intValue4 = ((Number) obj18).intValue();
                                            Intrinsics.checkNotNullParameter(ReorderableItem, "$this$ReorderableItem");
                                            if ((intValue4 & 6) == 0) {
                                                i14 = (composerImpl4.changed(ReorderableItem) ? 4 : 2) | intValue4;
                                            } else {
                                                i14 = intValue4;
                                            }
                                            if ((intValue4 & 48) == 0) {
                                                i14 |= composerImpl4.changed(booleanValue) ? 32 : 16;
                                            }
                                            if ((i14 & 147) == 146 && composerImpl4.getSkipping()) {
                                                composerImpl4.skipToGroupEnd();
                                            } else {
                                                final Track track = MediaLibrary.this.track(queueSlot3.id);
                                                if (track != null) {
                                                    final boolean z17 = intValue2 == i13;
                                                    Theme theme7 = theme6;
                                                    long Color = booleanValue ? theme7.surfaceElevated : z17 ? ColorKt.Color(Color.m319getRedimpl(r2), Color.m318getGreenimpl(r2), Color.m316getBlueimpl(r2), 0.14f, Color.m317getColorSpaceimpl(theme7.accent)) : Color.Transparent;
                                                    Modifier m245shadows4CzXII$default = ClipKt.m245shadows4CzXII$default(SizeKt.FillWholeMaxWidth, booleanValue ? 8 : 0, null, 30);
                                                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl4, 0);
                                                    int i15 = composerImpl4.compoundKeyHash;
                                                    PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl4.currentCompositionLocalScope();
                                                    Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl4, m245shadows4CzXII$default);
                                                    ComposeUiNode.Companion.getClass();
                                                    Function0 function04 = ComposeUiNode.Companion.Constructor;
                                                    composerImpl4.startReusableNode();
                                                    if (composerImpl4.inserting) {
                                                        composerImpl4.createNode(function04);
                                                    } else {
                                                        composerImpl4.useNode();
                                                    }
                                                    AnchoredGroupPath.m237setimpl(composerImpl4, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                                    AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$19 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                                    if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl4.rememberedValue(), Integer.valueOf(i15))) {
                                                        Scale$$ExternalSyntheticOutline0.m(i15, composerImpl4, i15, composeUiNode$Companion$SetModifier$19);
                                                    }
                                                    AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier2, ComposeUiNode.Companion.SetModifier);
                                                    composerImpl4.startReplaceGroup(-792033);
                                                    final PlayerController playerController3 = playerController2;
                                                    boolean changedInstance3 = composerImpl4.changedInstance(playerController3);
                                                    final int i16 = intValue2;
                                                    boolean changed4 = changedInstance3 | composerImpl4.changed(i16);
                                                    Object rememberedValue7 = composerImpl4.rememberedValue();
                                                    if (changed4 || rememberedValue7 == Composer$Companion.Empty) {
                                                        rememberedValue7 = new QueueViewKt$QueueList$2$1$1$3$1$1$1$1(playerController3, i16, 0);
                                                        composerImpl4.updateRememberedValue(rememberedValue7);
                                                    }
                                                    composerImpl4.end(false);
                                                    final boolean z18 = z15;
                                                    final boolean z19 = z16;
                                                    final Theme theme8 = theme6;
                                                    final long j2 = Color;
                                                    DurationKt.m731SwipeToDeleteRowcd68TDI((Function0) rememberedValue7, null, !z18, null, null, 0L, ThreadMap_jvmKt.rememberComposableLambda(529302043, new Function3() { // from class: com.sonora.player.ui.player.QueueViewKt$QueueList$2$1$1$3$1$1$2
                                                        @Override // kotlin.jvm.functions.Function3
                                                        public final Object invoke(Object obj19, Object obj20, Object obj21) {
                                                            PlayerController playerController4;
                                                            boolean z20;
                                                            Object obj22;
                                                            PaddingValuesImpl paddingValuesImpl;
                                                            RowScope SwipeToDeleteRow = (RowScope) obj19;
                                                            ComposerImpl composerImpl5 = (ComposerImpl) obj20;
                                                            int intValue5 = ((Number) obj21).intValue();
                                                            Intrinsics.checkNotNullParameter(SwipeToDeleteRow, "$this$SwipeToDeleteRow");
                                                            if ((intValue5 & 6) == 0) {
                                                                intValue5 |= composerImpl5.changed(SwipeToDeleteRow) ? 4 : 2;
                                                            }
                                                            if ((intValue5 & 19) == 18 && composerImpl5.getSkipping()) {
                                                                composerImpl5.skipToGroupEnd();
                                                            } else {
                                                                Modifier.Companion companion3 = Modifier.Companion.$$INSTANCE;
                                                                Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(SwipeToDeleteRow.weight(companion3, 1.0f, true), j2, ColorKt.RectangleShape);
                                                                RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl5, 48);
                                                                int i17 = composerImpl5.compoundKeyHash;
                                                                PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl5.currentCompositionLocalScope();
                                                                Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl5, m34backgroundbw27NRU);
                                                                ComposeUiNode.Companion.getClass();
                                                                Function0 function05 = ComposeUiNode.Companion.Constructor;
                                                                composerImpl5.startReusableNode();
                                                                if (composerImpl5.inserting) {
                                                                    composerImpl5.createNode(function05);
                                                                } else {
                                                                    composerImpl5.useNode();
                                                                }
                                                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$110 = ComposeUiNode.Companion.SetMeasurePolicy;
                                                                AnchoredGroupPath.m237setimpl(composerImpl5, rowMeasurePolicy, composeUiNode$Companion$SetModifier$110);
                                                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$111 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                                                                AnchoredGroupPath.m237setimpl(composerImpl5, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$111);
                                                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$112 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                                                if (composerImpl5.inserting || !Intrinsics.areEqual(composerImpl5.rememberedValue(), Integer.valueOf(i17))) {
                                                                    Scale$$ExternalSyntheticOutline0.m(i17, composerImpl5, i17, composeUiNode$Companion$SetModifier$112);
                                                                }
                                                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$113 = ComposeUiNode.Companion.SetModifier;
                                                                AnchoredGroupPath.m237setimpl(composerImpl5, materializeModifier3, composeUiNode$Companion$SetModifier$113);
                                                                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                                                composerImpl5.startReplaceGroup(784585072);
                                                                Object obj23 = Composer$Companion.Empty;
                                                                PlayerController playerController5 = playerController3;
                                                                boolean z21 = z18;
                                                                int i18 = i16;
                                                                Theme theme9 = theme8;
                                                                if (z21) {
                                                                    z20 = z21;
                                                                    Modifier clip = ClipKt.clip(SizeKt.m103size3ABfNKs(OffsetKt.m94paddingqDBjuR0$default(companion3, 6, 0.0f, 0.0f, 0.0f, 14), 40), RoundedCornerShapeKt.CircleShape);
                                                                    Role role = new Role(0);
                                                                    composerImpl5.startReplaceGroup(784591229);
                                                                    boolean changedInstance4 = composerImpl5.changedInstance(playerController5) | composerImpl5.changed(i18);
                                                                    Object rememberedValue8 = composerImpl5.rememberedValue();
                                                                    if (changedInstance4 || rememberedValue8 == obj23) {
                                                                        rememberedValue8 = new QueueViewKt$QueueList$2$1$1$3$1$1$1$1(playerController5, i18, 1);
                                                                        composerImpl5.updateRememberedValue(rememberedValue8);
                                                                    }
                                                                    composerImpl5.end(false);
                                                                    Modifier m38clickableXHw0xAI$default = ImageKt.m38clickableXHw0xAI$default(clip, false, null, role, (Function0) rememberedValue8, 3);
                                                                    MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                                                                    int i19 = composerImpl5.compoundKeyHash;
                                                                    PersistentCompositionLocalMap currentCompositionLocalScope4 = composerImpl5.currentCompositionLocalScope();
                                                                    Modifier materializeModifier4 = Actual_jvmKt.materializeModifier(composerImpl5, m38clickableXHw0xAI$default);
                                                                    composerImpl5.startReusableNode();
                                                                    if (composerImpl5.inserting) {
                                                                        composerImpl5.createNode(function05);
                                                                    } else {
                                                                        composerImpl5.useNode();
                                                                    }
                                                                    AnchoredGroupPath.m237setimpl(composerImpl5, maybeCachedBoxMeasurePolicy2, composeUiNode$Companion$SetModifier$110);
                                                                    AnchoredGroupPath.m237setimpl(composerImpl5, currentCompositionLocalScope4, composeUiNode$Companion$SetModifier$111);
                                                                    if (composerImpl5.inserting || !Intrinsics.areEqual(composerImpl5.rememberedValue(), Integer.valueOf(i19))) {
                                                                        Scale$$ExternalSyntheticOutline0.m(i19, composerImpl5, i19, composeUiNode$Companion$SetModifier$112);
                                                                    }
                                                                    AnchoredGroupPath.m237setimpl(composerImpl5, materializeModifier4, composeUiNode$Companion$SetModifier$113);
                                                                    obj22 = obj23;
                                                                    playerController4 = playerController5;
                                                                    Dimension.m657SFIcon_UE9MAk("minus.circle", null, 22, Contexts.getDestructive(theme9), "Remove", composerImpl5, 24966, 2);
                                                                    composerImpl5.end(true);
                                                                } else {
                                                                    playerController4 = playerController5;
                                                                    z20 = z21;
                                                                    obj22 = obj23;
                                                                }
                                                                Object m = ErrorCode$EnumUnboxingLocalUtility.m(784606477, composerImpl5, false);
                                                                if (m == obj22) {
                                                                    m = QueueViewKt$QueueList$2$1$1$3$1$1$2$1$handle$1$1.INSTANCE;
                                                                    composerImpl5.updateRememberedValue(m);
                                                                }
                                                                composerImpl5.end(false);
                                                                Modifier draggableHandle$default = ImageLoaders.draggableHandle$default(ReorderableItem, (Function1) m);
                                                                Modifier weight = rowScopeInstance.weight(companion3, 1.0f, true);
                                                                boolean z22 = z17;
                                                                boolean z23 = z22 && z19;
                                                                if (z20) {
                                                                    float f = 5;
                                                                    paddingValuesImpl = new PaddingValuesImpl(6, f, 4, f);
                                                                } else {
                                                                    float f2 = 16;
                                                                    float f3 = 5;
                                                                    paddingValuesImpl = new PaddingValuesImpl(f2, f3, f2, f3);
                                                                }
                                                                composerImpl5.startReplaceGroup(784627348);
                                                                ComposableLambdaImpl rememberComposableLambda = z20 ? ThreadMap_jvmKt.rememberComposableLambda(-395136386, new QueueViewKt$QueueList$2$1$1$3$1$1$2$1$3(draggableHandle$default, theme9, 0), composerImpl5) : null;
                                                                composerImpl5.end(false);
                                                                composerImpl5.startReplaceGroup(784648646);
                                                                PlayerController playerController6 = playerController4;
                                                                boolean changedInstance5 = composerImpl5.changedInstance(playerController6) | composerImpl5.changed(i18);
                                                                Object rememberedValue9 = composerImpl5.rememberedValue();
                                                                if (changedInstance5 || rememberedValue9 == obj22) {
                                                                    rememberedValue9 = new QueueViewKt$QueueList$2$1$1$3$1$1$1$1(playerController6, i18, 2);
                                                                    composerImpl5.updateRememberedValue(rememberedValue9);
                                                                }
                                                                composerImpl5.end(false);
                                                                ComponentsKt.TrackRow(track, weight, false, false, z22, z23, false, paddingValuesImpl, rememberComposableLambda, null, null, (Function0) rememberedValue9, composerImpl5, 0, 0, 1612);
                                                                composerImpl5.end(true);
                                                            }
                                                            return Unit.INSTANCE;
                                                        }
                                                    }, composerImpl4), composerImpl4, 1572864, 58);
                                                    DurationKt.m732ThemedDividerrAjV9yQ(null, ListsKt.ListHorizontalInset, composerImpl4, 48, 1);
                                                    composerImpl4.end(true);
                                                }
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }, composerImpl3), composerImpl3, (i12 & 14) | 1572864);
                                    composerImpl3.end(false);
                                }
                                return Unit.INSTANCE;
                            }
                        }, true));
                        return Unit.INSTANCE;
                    }
                };
                composerImpl.updateRememberedValue(obj9);
                rememberedValue6 = obj9;
            } else {
                z9 = z2;
                obj3 = obj8;
                composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$18;
                composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$15;
                lazyListState = rememberLazyListState;
                theme2 = theme;
                companion = companion2;
                composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$16;
                function02 = function0;
                boxScopeInstance = boxScopeInstance2;
                composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$17;
            }
            composerImpl.end(false);
            ListsKt.ThemedList(null, lazyListState, m86PaddingValuesa9UjIt4$default, z10, null, (Function1) rememberedValue6, composerImpl, 0, 17);
            composerImpl.startReplaceGroup(49305353);
            if (!z9 || i5 < 0) {
                i6 = i;
                composerImpl2 = composerImpl;
                z7 = true;
                z8 = false;
            } else {
                RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.CircleShape;
                Theme theme5 = theme2;
                Modifier m35borderxT4_qwU = ImageKt.m35borderxT4_qwU(ImageKt.m34backgroundbw27NRU(ClipKt.clip(ClipKt.m245shadows4CzXII$default(OffsetKt.m90padding3ABfNKs(boxScopeInstance.align(companion, Alignment.Companion.BottomEnd), 16), 4, roundedCornerShape, 28), roundedCornerShape), theme5.surfaceElevated, ColorKt.RectangleShape), (float) 0.5d, theme5.separator, roundedCornerShape);
                Role role = new Role(0);
                composerImpl.startReplaceGroup(49317128);
                Object obj10 = obj2;
                Object obj11 = lazyListState;
                int i11 = i4;
                boolean changedInstance3 = composerImpl.changedInstance(obj10) | composerImpl.changed(obj11) | composerImpl.changed(i11);
                Object rememberedValue7 = composerImpl.rememberedValue();
                if (changedInstance3 || rememberedValue7 == obj3) {
                    rememberedValue7 = new QueueViewKt$$ExternalSyntheticLambda5(obj10, obj11, i11, 0);
                    composerImpl.updateRememberedValue(rememberedValue7);
                }
                z8 = false;
                composerImpl.end(false);
                Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(ImageKt.m38clickableXHw0xAI$default(m35borderxT4_qwU, false, null, role, (Function0) rememberedValue7, 3), 12, 8);
                RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
                int i12 = composerImpl.compoundKeyHash;
                PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
                Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, m91paddingVpY3zN4);
                composerImpl.startReusableNode();
                if (composerImpl.inserting) {
                    composerImpl.createNode(function02);
                } else {
                    composerImpl.useNode();
                }
                AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, composeUiNode$Companion$SetModifier$14);
                AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$1);
                if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i12))) {
                    Scale$$ExternalSyntheticOutline0.m(i12, composerImpl, i12, composeUiNode$Companion$SetModifier$12);
                }
                AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, composeUiNode$Companion$SetModifier$13);
                i6 = i;
                composerImpl2 = composerImpl;
                DurationKt.m729IconLabelWMdw5o4("Now Playing", "scope", null, 13, FontWeight.SemiBold, theme5.accent, 0L, composerImpl, 27702, 68);
                z7 = true;
                composerImpl2.end(true);
            }
            composerImpl2.end(z8);
            composerImpl2.end(z7);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.player.QueueViewKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj12, Object obj13) {
                    ((Integer) obj13).getClass();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i6 | 1);
                    Okio.QueueList(z, z9, (ComposerImpl) obj12, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v8 ??, still in use, count: 1, list:
          (r0v8 ?? I:java.lang.Object) from 0x0052: INVOKE (r12v0 ?? I:androidx.compose.runtime.ComposerImpl), (r0v8 ?? I:java.lang.Object) VIRTUAL call: androidx.compose.runtime.ComposerImpl.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public static final void QueueMenu(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v8 ??, still in use, count: 1, list:
          (r0v8 ?? I:java.lang.Object) from 0x0052: INVOKE (r12v0 ?? I:androidx.compose.runtime.ComposerImpl), (r0v8 ?? I:java.lang.Object) VIRTUAL call: androidx.compose.runtime.ComposerImpl.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r11v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:238)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:223)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:168)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:401)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    public static final void QueueSheet(Function0 onDismiss, ComposerImpl composerImpl, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        composerImpl.startRestartGroup(427892887);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(onDismiss) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            PlayerController player = App.getPlayer();
            composerImpl.startReplaceGroup(-708936357);
            Object rememberedValue = composerImpl.rememberedValue();
            if (rememberedValue == Composer$Companion.Empty) {
                rememberedValue = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, NeverEqualPolicy.INSTANCE$3);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            MutableState mutableState = (MutableState) rememberedValue;
            composerImpl.end(false);
            Collections.ThemedSheet(onDismiss, null, SheetDetents.mediumLarge, false, "Play Queue", null, null, null, false, false, null, ComposableSingletons$QueueViewKt.f43lambda1, ThreadMap_jvmKt.rememberComposableLambda(-307868009, new QueueViewKt$QueueSheet$1(mutableState, 0), composerImpl), false, false, ThreadMap_jvmKt.rememberComposableLambda(143142532, new QueueViewKt$QueueTab$2(player, mutableState, 1), composerImpl), composerImpl, (i2 & 14) | 24960, 197040, 26602);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DspEntryKt$$ExternalSyntheticLambda0(onDismiss, i, 5);
        }
    }

    public static final void QueueTab(int i, ComposerImpl composerImpl) {
        composerImpl.startRestartGroup(-1228719763);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            PlayerController player = App.getPlayer();
            composerImpl.startReplaceGroup(1930803761);
            Object rememberedValue = composerImpl.rememberedValue();
            if (rememberedValue == Composer$Companion.Empty) {
                rememberedValue = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, NeverEqualPolicy.INSTANCE$3);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            MutableState mutableState = (MutableState) rememberedValue;
            composerImpl.end(false);
            Bitmaps.m661ThemedScaffoldFItCLgY("Queue", null, false, null, null, null, ThreadMap_jvmKt.rememberComposableLambda(-1095629599, new QueueViewKt$QueueTab$1(mutableState, 0), composerImpl), null, 0L, ThreadMap_jvmKt.rememberComposableLambda(1469469551, new QueueViewKt$QueueTab$2(player, mutableState, 0), composerImpl), composerImpl, 806879238, 446);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new QueueViewKt$$ExternalSyntheticLambda0(i, 0);
        }
    }

    public static final void QueueTimeLeft(int i, ComposerImpl composerImpl) {
        composerImpl.startRestartGroup(-705331790);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            final PlayerController player = App.getPlayer();
            MediaLibrary library = App.getLibrary();
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            List queue = player.getQueue();
            final int intValue = player.currentIndex$delegate.getIntValue();
            composerImpl.startReplaceGroup(1009148236);
            boolean changed = composerImpl.changed(queue) | composerImpl.changed(intValue);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (changed || rememberedValue == obj) {
                double d = 0.0d;
                if (intValue >= 0) {
                    Iterator it = CollectionsKt.drop(intValue, queue).iterator();
                    double d2 = 0.0d;
                    while (it.hasNext()) {
                        Track track = library.track((String) it.next());
                        d2 += track != null ? track.duration : 0.0d;
                    }
                    d = d2;
                }
                rememberedValue = Double.valueOf(d);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            final double doubleValue = ((Number) rememberedValue).doubleValue();
            composerImpl.end(false);
            composerImpl.startReplaceGroup(1009153498);
            boolean changed2 = composerImpl.changed(doubleValue) | composerImpl.changed(intValue);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changed2 || rememberedValue2 == obj) {
                rememberedValue2 = AnchoredGroupPath.derivedStateOf(new Function0() { // from class: com.sonora.player.ui.player.QueueViewKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        if (intValue < 0) {
                            return "";
                        }
                        PlayerController playerController = player;
                        return ErrorCode$EnumUnboxingLocalUtility.m$1(Lifecycles.getLongFormat(doubleValue - playerController.elapsed(((ParcelableSnapshotMutableDoubleState) playerController.clock.weakMemoryCache).getDoubleValue())), " left");
                    }
                });
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            TextKt.m227Text4IGK_g((String) ((State) rememberedValue2).getValue(), null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(13, null, false, composerImpl, 6), composerImpl, 0, 3072, 57338);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new QueueViewKt$$ExternalSyntheticLambda0(i, 5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01fb  */
    /* renamed from: RemoteImage-jIwJxvA, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m760RemoteImagejIwJxvA(float f, float f2, int i, int i2, ComposerImpl composerImpl, Modifier modifier, String str, String str2, boolean z) {
        int i3;
        String str3;
        int i4;
        float f3;
        int i5;
        float f4;
        int i6;
        boolean z2;
        boolean z3;
        Object rememberedValue;
        MutableState mutableState;
        boolean z4;
        Object rememberedValue2;
        long Color;
        int i7;
        BiasAlignment biasAlignment;
        MutableState mutableState2;
        boolean z5;
        float f5;
        boolean z6;
        float f6;
        boolean z7;
        float f7;
        RecomposeScopeImpl endRestartGroup;
        composerImpl.startRestartGroup(-1637194185);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changed(modifier) ? 32 : 16;
        }
        int i8 = i2 & 4;
        if (i8 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            str3 = str2;
            i3 |= composerImpl.changed(str3) ? 256 : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                f3 = f;
                i3 |= composerImpl.changed(f3) ? 2048 : 1024;
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    f4 = f2;
                    i3 |= composerImpl.changed(f4) ? 16384 : 8192;
                    i6 = i2 & 32;
                    if (i6 == 0) {
                        i3 |= 196608;
                    } else if ((196608 & i) == 0) {
                        z2 = z;
                        i3 |= composerImpl.changed(z2) ? 131072 : 65536;
                        if ((74899 & i3) == 74898 || !composerImpl.getSkipping()) {
                            String str4 = i8 != 0 ? "music.note" : str3;
                            float f8 = i4 != 0 ? 22 : f3;
                            float f9 = i5 != 0 ? 0.15f : f4;
                            boolean z8 = i6 != 0 ? false : z2;
                            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                            composerImpl.startReplaceGroup(730729129);
                            int i9 = i3 & 14;
                            z3 = i9 == 4;
                            rememberedValue = composerImpl.rememberedValue();
                            if (!z3 || rememberedValue == Composer$Companion.Empty) {
                                rememberedValue = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, NeverEqualPolicy.INSTANCE$3);
                                composerImpl.updateRememberedValue(rememberedValue);
                            }
                            mutableState = (MutableState) rememberedValue;
                            composerImpl.end(false);
                            composerImpl.startReplaceGroup(730730991);
                            z4 = i9 == 4;
                            rememberedValue2 = composerImpl.rememberedValue();
                            if (!z4 || rememberedValue2 == Composer$Companion.Empty) {
                                rememberedValue2 = AnchoredGroupPath.mutableStateOf(Boolean.valueOf(str == null), NeverEqualPolicy.INSTANCE$3);
                                composerImpl.updateRememberedValue(rememberedValue2);
                            }
                            MutableState mutableState3 = (MutableState) rememberedValue2;
                            composerImpl.end(false);
                            Color = ColorKt.Color(Color.m319getRedimpl(r4), Color.m318getGreenimpl(r4), Color.m316getBlueimpl(r4), f9, Color.m317getColorSpaceimpl(theme.textSecondary));
                            Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(modifier, Color, ColorKt.RectangleShape);
                            BiasAlignment biasAlignment2 = Alignment.Companion.Center;
                            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment2, false);
                            i7 = composerImpl.compoundKeyHash;
                            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m34backgroundbw27NRU);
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
                            if (!composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i7))) {
                                Scale$$ExternalSyntheticOutline0.m(i7, composerImpl, i7, composeUiNode$Companion$SetModifier$1);
                            }
                            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
                            composerImpl.startReplaceGroup(2048498065);
                            if (((Boolean) mutableState.getValue()).booleanValue()) {
                                biasAlignment = biasAlignment2;
                            } else if (!z8 || ((Boolean) mutableState3.getValue()).booleanValue()) {
                                biasAlignment = biasAlignment2;
                                composerImpl.startReplaceGroup(2048502302);
                                mutableState2 = mutableState3;
                                Dimension.m657SFIcon_UE9MAk(str4, null, f8, theme.textSecondary, null, composerImpl, ((i3 >> 6) & 14) | ((i3 >> 3) & 896), 18);
                                z5 = false;
                                composerImpl.end(false);
                                composerImpl.end(z5);
                                composerImpl.startReplaceGroup(2048505378);
                                if (str == null) {
                                    ContentScale$Companion$Fit$1 contentScale$Companion$Fit$1 = ContentScale.Companion.Crop;
                                    FillElement fillElement = SizeKt.FillWholeMaxSize;
                                    composerImpl.startReplaceGroup(2048512855);
                                    boolean changed = composerImpl.changed(mutableState) | composerImpl.changed(mutableState2);
                                    Object rememberedValue3 = composerImpl.rememberedValue();
                                    if (changed || rememberedValue3 == Composer$Companion.Empty) {
                                        rememberedValue3 = new TagsUiSupportKt$$ExternalSyntheticLambda0(mutableState, mutableState2, 0);
                                        composerImpl.updateRememberedValue(rememberedValue3);
                                    }
                                    Function1 function1 = (Function1) rememberedValue3;
                                    composerImpl.end(false);
                                    composerImpl.startReplaceableGroup(1451072229);
                                    App$$ExternalSyntheticLambda0 app$$ExternalSyntheticLambda0 = AsyncImagePainter.DefaultTransform;
                                    EqualityDelegateKt$DefaultModelEqualityDelegate$1 equalityDelegateKt$DefaultModelEqualityDelegate$1 = AsyncImageKt.DefaultModelEqualityDelegate;
                                    RealImageLoader realImageLoader = (RealImageLoader) composerImpl.consume(LocalImageLoaderKt.LocalImageLoader);
                                    if (realImageLoader == null) {
                                        Context context = (Context) composerImpl.consume(AndroidCompositionLocals_androidKt.LocalContext);
                                        RealImageLoader realImageLoader2 = Coil.imageLoader;
                                        if (realImageLoader2 == null) {
                                            synchronized (Coil.INSTANCE) {
                                                realImageLoader2 = Coil.imageLoader;
                                                if (realImageLoader2 == null) {
                                                    context.getApplicationContext();
                                                    realImageLoader2 = ImageLoaders.create(context);
                                                    Coil.imageLoader = realImageLoader2;
                                                }
                                            }
                                        }
                                        realImageLoader = realImageLoader2;
                                    }
                                    composerImpl.startReplaceableGroup(2032051394);
                                    f5 = f9;
                                    AsyncImageKt.m653AsyncImage76YX9Dk(new AsyncImageState(str, equalityDelegateKt$DefaultModelEqualityDelegate$1, realImageLoader), fillElement, app$$ExternalSyntheticLambda0, function1, biasAlignment, contentScale$Companion$Fit$1, 1.0f, null, 1, true, composerImpl, 1573296, 0);
                                    z6 = false;
                                    composerImpl.end(false);
                                    composerImpl.end(false);
                                } else {
                                    f5 = f9;
                                    z6 = false;
                                }
                                composerImpl.end(z6);
                                composerImpl.end(true);
                                str3 = str4;
                                f6 = f8;
                                z7 = z8;
                                f7 = f5;
                            } else {
                                composerImpl.startReplaceGroup(2048499929);
                                biasAlignment = biasAlignment2;
                                DurationKt.m735ThemedSpinnerFNF3uiM(null, true, theme.textSecondary, composerImpl, 48, 1);
                                composerImpl.end(false);
                            }
                            mutableState2 = mutableState3;
                            z5 = false;
                            composerImpl.end(z5);
                            composerImpl.startReplaceGroup(2048505378);
                            if (str == null) {
                            }
                            composerImpl.end(z6);
                            composerImpl.end(true);
                            str3 = str4;
                            f6 = f8;
                            z7 = z8;
                            f7 = f5;
                        } else {
                            composerImpl.skipToGroupEnd();
                            f6 = f3;
                            f7 = f4;
                            z7 = z2;
                        }
                        endRestartGroup = composerImpl.endRestartGroup();
                        if (endRestartGroup != null) {
                            endRestartGroup.block = new ComponentsKt$$ExternalSyntheticLambda3(str, modifier, str3, f6, f7, z7, i, i2);
                            return;
                        }
                        return;
                    }
                    z2 = z;
                    if ((74899 & i3) == 74898) {
                    }
                    if (i8 != 0) {
                    }
                    if (i4 != 0) {
                    }
                    if (i5 != 0) {
                    }
                    if (i6 != 0) {
                    }
                    Theme theme2 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                    composerImpl.startReplaceGroup(730729129);
                    int i92 = i3 & 14;
                    if (i92 == 4) {
                    }
                    rememberedValue = composerImpl.rememberedValue();
                    if (!z3) {
                    }
                    rememberedValue = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, NeverEqualPolicy.INSTANCE$3);
                    composerImpl.updateRememberedValue(rememberedValue);
                    mutableState = (MutableState) rememberedValue;
                    composerImpl.end(false);
                    composerImpl.startReplaceGroup(730730991);
                    if (i92 == 4) {
                    }
                    rememberedValue2 = composerImpl.rememberedValue();
                    if (!z4) {
                    }
                    rememberedValue2 = AnchoredGroupPath.mutableStateOf(Boolean.valueOf(str == null), NeverEqualPolicy.INSTANCE$3);
                    composerImpl.updateRememberedValue(rememberedValue2);
                    MutableState mutableState32 = (MutableState) rememberedValue2;
                    composerImpl.end(false);
                    Color = ColorKt.Color(Color.m319getRedimpl(r4), Color.m318getGreenimpl(r4), Color.m316getBlueimpl(r4), f9, Color.m317getColorSpaceimpl(theme2.textSecondary));
                    Modifier m34backgroundbw27NRU2 = ImageKt.m34backgroundbw27NRU(modifier, Color, ColorKt.RectangleShape);
                    BiasAlignment biasAlignment22 = Alignment.Companion.Center;
                    MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment22, false);
                    i7 = composerImpl.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
                    Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, m34backgroundbw27NRU2);
                    ComposeUiNode.Companion.getClass();
                    Function0 function02 = ComposeUiNode.Companion.Constructor;
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (!composerImpl.inserting) {
                    }
                    Scale$$ExternalSyntheticOutline0.m(i7, composerImpl, i7, composeUiNode$Companion$SetModifier$12);
                    AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, ComposeUiNode.Companion.SetModifier);
                    composerImpl.startReplaceGroup(2048498065);
                    if (((Boolean) mutableState.getValue()).booleanValue()) {
                    }
                    mutableState2 = mutableState32;
                    z5 = false;
                    composerImpl.end(z5);
                    composerImpl.startReplaceGroup(2048505378);
                    if (str == null) {
                    }
                    composerImpl.end(z6);
                    composerImpl.end(true);
                    str3 = str4;
                    f6 = f8;
                    z7 = z8;
                    f7 = f5;
                    endRestartGroup = composerImpl.endRestartGroup();
                    if (endRestartGroup != null) {
                    }
                }
                f4 = f2;
                i6 = i2 & 32;
                if (i6 == 0) {
                }
                z2 = z;
                if ((74899 & i3) == 74898) {
                }
                if (i8 != 0) {
                }
                if (i4 != 0) {
                }
                if (i5 != 0) {
                }
                if (i6 != 0) {
                }
                Theme theme22 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                composerImpl.startReplaceGroup(730729129);
                int i922 = i3 & 14;
                if (i922 == 4) {
                }
                rememberedValue = composerImpl.rememberedValue();
                if (!z3) {
                }
                rememberedValue = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, NeverEqualPolicy.INSTANCE$3);
                composerImpl.updateRememberedValue(rememberedValue);
                mutableState = (MutableState) rememberedValue;
                composerImpl.end(false);
                composerImpl.startReplaceGroup(730730991);
                if (i922 == 4) {
                }
                rememberedValue2 = composerImpl.rememberedValue();
                if (!z4) {
                }
                rememberedValue2 = AnchoredGroupPath.mutableStateOf(Boolean.valueOf(str == null), NeverEqualPolicy.INSTANCE$3);
                composerImpl.updateRememberedValue(rememberedValue2);
                MutableState mutableState322 = (MutableState) rememberedValue2;
                composerImpl.end(false);
                Color = ColorKt.Color(Color.m319getRedimpl(r4), Color.m318getGreenimpl(r4), Color.m316getBlueimpl(r4), f9, Color.m317getColorSpaceimpl(theme22.textSecondary));
                Modifier m34backgroundbw27NRU22 = ImageKt.m34backgroundbw27NRU(modifier, Color, ColorKt.RectangleShape);
                BiasAlignment biasAlignment222 = Alignment.Companion.Center;
                MeasurePolicy maybeCachedBoxMeasurePolicy22 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment222, false);
                i7 = composerImpl.compoundKeyHash;
                PersistentCompositionLocalMap currentCompositionLocalScope22 = composerImpl.currentCompositionLocalScope();
                Modifier materializeModifier22 = Actual_jvmKt.materializeModifier(composerImpl, m34backgroundbw27NRU22);
                ComposeUiNode.Companion.getClass();
                Function0 function022 = ComposeUiNode.Companion.Constructor;
                composerImpl.startReusableNode();
                if (composerImpl.inserting) {
                }
                AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy22, ComposeUiNode.Companion.SetMeasurePolicy);
                AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope22, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$122 = ComposeUiNode.Companion.SetCompositeKeyHash;
                if (!composerImpl.inserting) {
                }
                Scale$$ExternalSyntheticOutline0.m(i7, composerImpl, i7, composeUiNode$Companion$SetModifier$122);
                AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier22, ComposeUiNode.Companion.SetModifier);
                composerImpl.startReplaceGroup(2048498065);
                if (((Boolean) mutableState.getValue()).booleanValue()) {
                }
                mutableState2 = mutableState322;
                z5 = false;
                composerImpl.end(z5);
                composerImpl.startReplaceGroup(2048505378);
                if (str == null) {
                }
                composerImpl.end(z6);
                composerImpl.end(true);
                str3 = str4;
                f6 = f8;
                z7 = z8;
                f7 = f5;
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            f3 = f;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            f4 = f2;
            i6 = i2 & 32;
            if (i6 == 0) {
            }
            z2 = z;
            if ((74899 & i3) == 74898) {
            }
            if (i8 != 0) {
            }
            if (i4 != 0) {
            }
            if (i5 != 0) {
            }
            if (i6 != 0) {
            }
            Theme theme222 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            composerImpl.startReplaceGroup(730729129);
            int i9222 = i3 & 14;
            if (i9222 == 4) {
            }
            rememberedValue = composerImpl.rememberedValue();
            if (!z3) {
            }
            rememberedValue = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, NeverEqualPolicy.INSTANCE$3);
            composerImpl.updateRememberedValue(rememberedValue);
            mutableState = (MutableState) rememberedValue;
            composerImpl.end(false);
            composerImpl.startReplaceGroup(730730991);
            if (i9222 == 4) {
            }
            rememberedValue2 = composerImpl.rememberedValue();
            if (!z4) {
            }
            rememberedValue2 = AnchoredGroupPath.mutableStateOf(Boolean.valueOf(str == null), NeverEqualPolicy.INSTANCE$3);
            composerImpl.updateRememberedValue(rememberedValue2);
            MutableState mutableState3222 = (MutableState) rememberedValue2;
            composerImpl.end(false);
            Color = ColorKt.Color(Color.m319getRedimpl(r4), Color.m318getGreenimpl(r4), Color.m316getBlueimpl(r4), f9, Color.m317getColorSpaceimpl(theme222.textSecondary));
            Modifier m34backgroundbw27NRU222 = ImageKt.m34backgroundbw27NRU(modifier, Color, ColorKt.RectangleShape);
            BiasAlignment biasAlignment2222 = Alignment.Companion.Center;
            MeasurePolicy maybeCachedBoxMeasurePolicy222 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment2222, false);
            i7 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope222 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier222 = Actual_jvmKt.materializeModifier(composerImpl, m34backgroundbw27NRU222);
            ComposeUiNode.Companion.getClass();
            Function0 function0222 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
            }
            AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy222, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope222, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1222 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (!composerImpl.inserting) {
            }
            Scale$$ExternalSyntheticOutline0.m(i7, composerImpl, i7, composeUiNode$Companion$SetModifier$1222);
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier222, ComposeUiNode.Companion.SetModifier);
            composerImpl.startReplaceGroup(2048498065);
            if (((Boolean) mutableState.getValue()).booleanValue()) {
            }
            mutableState2 = mutableState3222;
            z5 = false;
            composerImpl.end(z5);
            composerImpl.startReplaceGroup(2048505378);
            if (str == null) {
            }
            composerImpl.end(z6);
            composerImpl.end(true);
            str3 = str4;
            f6 = f8;
            z7 = z8;
            f7 = f5;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        str3 = str2;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        f3 = f;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        f4 = f2;
        i6 = i2 & 32;
        if (i6 == 0) {
        }
        z2 = z;
        if ((74899 & i3) == 74898) {
        }
        if (i8 != 0) {
        }
        if (i4 != 0) {
        }
        if (i5 != 0) {
        }
        if (i6 != 0) {
        }
        Theme theme2222 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
        composerImpl.startReplaceGroup(730729129);
        int i92222 = i3 & 14;
        if (i92222 == 4) {
        }
        rememberedValue = composerImpl.rememberedValue();
        if (!z3) {
        }
        rememberedValue = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, NeverEqualPolicy.INSTANCE$3);
        composerImpl.updateRememberedValue(rememberedValue);
        mutableState = (MutableState) rememberedValue;
        composerImpl.end(false);
        composerImpl.startReplaceGroup(730730991);
        if (i92222 == 4) {
        }
        rememberedValue2 = composerImpl.rememberedValue();
        if (!z4) {
        }
        rememberedValue2 = AnchoredGroupPath.mutableStateOf(Boolean.valueOf(str == null), NeverEqualPolicy.INSTANCE$3);
        composerImpl.updateRememberedValue(rememberedValue2);
        MutableState mutableState32222 = (MutableState) rememberedValue2;
        composerImpl.end(false);
        Color = ColorKt.Color(Color.m319getRedimpl(r4), Color.m318getGreenimpl(r4), Color.m316getBlueimpl(r4), f9, Color.m317getColorSpaceimpl(theme2222.textSecondary));
        Modifier m34backgroundbw27NRU2222 = ImageKt.m34backgroundbw27NRU(modifier, Color, ColorKt.RectangleShape);
        BiasAlignment biasAlignment22222 = Alignment.Companion.Center;
        MeasurePolicy maybeCachedBoxMeasurePolicy2222 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment22222, false);
        i7 = composerImpl.compoundKeyHash;
        PersistentCompositionLocalMap currentCompositionLocalScope2222 = composerImpl.currentCompositionLocalScope();
        Modifier materializeModifier2222 = Actual_jvmKt.materializeModifier(composerImpl, m34backgroundbw27NRU2222);
        ComposeUiNode.Companion.getClass();
        Function0 function02222 = ComposeUiNode.Companion.Constructor;
        composerImpl.startReusableNode();
        if (composerImpl.inserting) {
        }
        AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy2222, ComposeUiNode.Companion.SetMeasurePolicy);
        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2222, ComposeUiNode.Companion.SetResolvedCompositionLocals);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12222 = ComposeUiNode.Companion.SetCompositeKeyHash;
        if (!composerImpl.inserting) {
        }
        Scale$$ExternalSyntheticOutline0.m(i7, composerImpl, i7, composeUiNode$Companion$SetModifier$12222);
        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2222, ComposeUiNode.Companion.SetModifier);
        composerImpl.startReplaceGroup(2048498065);
        if (((Boolean) mutableState.getValue()).booleanValue()) {
        }
        mutableState2 = mutableState32222;
        z5 = false;
        composerImpl.end(z5);
        composerImpl.startReplaceGroup(2048505378);
        if (str == null) {
        }
        composerImpl.end(z6);
        composerImpl.end(true);
        str3 = str4;
        f6 = f8;
        z7 = z8;
        f7 = f5;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    public static final void StorageAccessAlert(Function0 openSettings, Function0 onDismissRequest, ComposerImpl composerImpl, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(openSettings, "openSettings");
        Intrinsics.checkNotNullParameter(onDismissRequest, "onDismissRequest");
        composerImpl.startRestartGroup(1431563253);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(openSettings) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(onDismissRequest) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            AlertButton alertButton = new AlertButton("Not Now", ButtonRole.cancel, null, 12);
            composerImpl.startReplaceGroup(-1350307887);
            boolean z = (i2 & 14) == 4;
            Object rememberedValue = composerImpl.rememberedValue();
            if (z || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new MenusKt$$ExternalSyntheticLambda8(openSettings, 1);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            DialogsKt.ThemedAlert("Sonora can't reach your music yet", "Android calls this “All files access”. Sonora uses it to read your music wherever it is on the phone, to save tags and covers into the files when you edit them, and to delete a song when you ask it to.\n\nOn the next page, switch on “Allow access to manage all files”, then come back to Sonora.", CollectionsKt__CollectionsKt.listOf((Object[]) new AlertButton[]{alertButton, new AlertButton("Allow Access", null, (Function0) rememberedValue, 6)}), onDismissRequest, composerImpl, ((i2 << 6) & 7168) | 54, 0);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new TagsEntryKt$$ExternalSyntheticLambda0(openSettings, onDismissRequest, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void StorageAccessCard(Function0 openSettings, Modifier modifier, ComposerImpl composerImpl, int i, int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        int i5;
        int i6;
        RecomposeScopeImpl endRestartGroup;
        Intrinsics.checkNotNullParameter(openSettings, "openSettings");
        composerImpl.startRestartGroup(-558286198);
        if ((i & 6) == 0) {
            i3 = i | (composerImpl.changedInstance(openSettings) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= composerImpl.changed(modifier2) ? 32 : 16;
            i4 = i3;
            if ((i4 & 19) == 18 || !composerImpl.getSkipping()) {
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                Modifier modifier3 = i7 == 0 ? companion : modifier2;
                Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                FillElement fillElement = SizeKt.FillWholeMaxWidth;
                Modifier m90padding3ABfNKs = OffsetKt.m90padding3ABfNKs(DurationKt.m740cardBackgroundwH6b6FI$default(modifier3.then(fillElement), theme), 14);
                ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl, 0);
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
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
                AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$12);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetCompositeKeyHash;
                if (!composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i5))) {
                    Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$13);
                }
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetModifier;
                AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, composeUiNode$Companion$SetModifier$14);
                RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
                i6 = composerImpl.compoundKeyHash;
                PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
                Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, companion);
                composerImpl.startReusableNode();
                if (composerImpl.inserting) {
                    composerImpl.useNode();
                } else {
                    composerImpl.createNode(layoutNode$Companion$Constructor$1);
                }
                AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$12);
                if (!composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i6))) {
                    Scale$$ExternalSyntheticOutline0.m(i6, composerImpl, i6, composeUiNode$Companion$SetModifier$13);
                }
                AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, composeUiNode$Companion$SetModifier$14);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                Dimension.m657SFIcon_UE9MAk("folder.badge.plus", null, 24, theme.accent, null, composerImpl, 390, 18);
                OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(10));
                TextKt.m227Text4IGK_g("Let Sonora reach your music", rowScopeInstance.weight(companion, 1.0f, true), theme.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(16, FontWeight.SemiBold, false, composerImpl, 4), composerImpl, 6, 0, 65528);
                composerImpl.end(true);
                OffsetKt.Spacer(composerImpl, SizeKt.m97height3ABfNKs(companion, 8));
                TextKt.m227Text4IGK_g("Android calls this “All files access”. Sonora uses it to read your music wherever it is on the phone, to save tags and covers into the files when you edit them, and to delete a song when you ask it to.", null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(13, null, false, composerImpl, 6), composerImpl, 6, 0, 65530);
                OffsetKt.Spacer(composerImpl, SizeKt.m97height3ABfNKs(companion, 6));
                TextKt.m227Text4IGK_g("On the next page, switch on “Allow access to manage all files”, then come back to Sonora.", null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(13, null, false, composerImpl, 6), composerImpl, 6, 0, 65530);
                OffsetKt.Spacer(composerImpl, SizeKt.m97height3ABfNKs(companion, 12));
                DurationKt.ThemedButton("Allow Access", openSettings, fillElement, "gearshape", null, false, false, false, composerImpl, ((i4 << 3) & 112) | 3462, 240);
                composerImpl.end(true);
                modifier2 = modifier3;
            } else {
                composerImpl.skipToGroupEnd();
            }
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.block = new RootViewKt$$ExternalSyntheticLambda12(openSettings, modifier2, i, i2, 1);
                return;
            }
            return;
        }
        modifier2 = modifier;
        i4 = i3;
        if ((i4 & 19) == 18) {
        }
        Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
        if (i7 == 0) {
        }
        Theme theme2 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
        FillElement fillElement2 = SizeKt.FillWholeMaxWidth;
        Modifier m90padding3ABfNKs2 = OffsetKt.m90padding3ABfNKs(DurationKt.m740cardBackgroundwH6b6FI$default(modifier3.then(fillElement2), theme2), 14);
        ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl, 0);
        i5 = composerImpl.compoundKeyHash;
        PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
        Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl, m90padding3ABfNKs2);
        ComposeUiNode.Companion.getClass();
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
        composerImpl.startReusableNode();
        if (composerImpl.inserting) {
        }
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15 = ComposeUiNode.Companion.SetMeasurePolicy;
        AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$15);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$122 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$122);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$132 = ComposeUiNode.Companion.SetCompositeKeyHash;
        if (!composerImpl.inserting) {
        }
        Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$132);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$142 = ComposeUiNode.Companion.SetModifier;
        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier3, composeUiNode$Companion$SetModifier$142);
        RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
        i6 = composerImpl.compoundKeyHash;
        PersistentCompositionLocalMap currentCompositionLocalScope22 = composerImpl.currentCompositionLocalScope();
        Modifier materializeModifier22 = Actual_jvmKt.materializeModifier(composerImpl, companion2);
        composerImpl.startReusableNode();
        if (composerImpl.inserting) {
        }
        AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$15);
        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope22, composeUiNode$Companion$SetModifier$122);
        if (!composerImpl.inserting) {
        }
        Scale$$ExternalSyntheticOutline0.m(i6, composerImpl, i6, composeUiNode$Companion$SetModifier$132);
        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier22, composeUiNode$Companion$SetModifier$142);
        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
        Dimension.m657SFIcon_UE9MAk("folder.badge.plus", null, 24, theme2.accent, null, composerImpl, 390, 18);
        OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(10));
        TextKt.m227Text4IGK_g("Let Sonora reach your music", rowScopeInstance2.weight(companion2, 1.0f, true), theme2.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(16, FontWeight.SemiBold, false, composerImpl, 4), composerImpl, 6, 0, 65528);
        composerImpl.end(true);
        OffsetKt.Spacer(composerImpl, SizeKt.m97height3ABfNKs(companion2, 8));
        TextKt.m227Text4IGK_g("Android calls this “All files access”. Sonora uses it to read your music wherever it is on the phone, to save tags and covers into the files when you edit them, and to delete a song when you ask it to.", null, theme2.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(13, null, false, composerImpl, 6), composerImpl, 6, 0, 65530);
        OffsetKt.Spacer(composerImpl, SizeKt.m97height3ABfNKs(companion2, 6));
        TextKt.m227Text4IGK_g("On the next page, switch on “Allow access to manage all files”, then come back to Sonora.", null, theme2.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(13, null, false, composerImpl, 6), composerImpl, 6, 0, 65530);
        OffsetKt.Spacer(composerImpl, SizeKt.m97height3ABfNKs(companion2, 12));
        DurationKt.ThemedButton("Allow Access", openSettings, fillElement2, "gearshape", null, false, false, false, composerImpl, ((i4 << 3) & 112) | 3462, 240);
        composerImpl.end(true);
        modifier2 = modifier3;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Iterable, java.lang.Object] */
    public static final Object access$scrollToCurrent(LazyListState lazyListState, int i, boolean z, Continuation continuation) {
        Object obj;
        Object scroll;
        PlayerController player = App.getPlayer();
        int intValue = player.currentIndex$delegate.getIntValue();
        Unit unit = Unit.INSTANCE;
        if (intValue < 0 || intValue >= player.getQueue().size()) {
            return unit;
        }
        LazyListMeasureResult layoutInfo = lazyListState.getLayoutInfo();
        int i2 = layoutInfo.viewportEndOffset - layoutInfo.viewportStartOffset;
        Iterator it = layoutInfo.visibleItemsInfo.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            LazyListMeasuredItem lazyListMeasuredItem = (LazyListMeasuredItem) obj;
            if (lazyListMeasuredItem.index >= 1 && lazyListMeasuredItem.size > 0) {
                break;
            }
        }
        int i3 = -Math.max(0, MathKt.roundToInt((i2 * 0.25f) - ((((LazyListMeasuredItem) obj) != null ? r6.size : i) / 2.0f)));
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        MutatePriority mutatePriority = MutatePriority.Default;
        if (z) {
            int i4 = intValue + 1;
            Density density = ((LazyListMeasureResult) lazyListState.layoutInfoState.getValue()).density;
            float f = LazyAnimateScrollKt.TargetDistance;
            LazyListAnimateScrollScope lazyListAnimateScrollScope = lazyListState.animateScrollScope;
            scroll = lazyListAnimateScrollScope.state.scroll(mutatePriority, new LazyAnimateScrollKt$animateScrollToItem$2(i4, density, lazyListAnimateScrollScope, i3, null), continuation);
            if (scroll != coroutineSingletons) {
                scroll = unit;
            }
            if (scroll != coroutineSingletons) {
                scroll = unit;
            }
            if (scroll != coroutineSingletons) {
                scroll = unit;
            }
            if (scroll != coroutineSingletons) {
                return unit;
            }
        } else {
            scroll = lazyListState.scroll(mutatePriority, new LazyListState$scrollToItem$2(lazyListState, intValue + 1, i3, null), continuation);
            if (scroll != coroutineSingletons) {
                scroll = unit;
            }
            if (scroll != coroutineSingletons) {
                return unit;
            }
        }
        return scroll;
    }

    public static Track apply(TagSet tagSet, Track track) {
        Track track2 = track;
        Intrinsics.checkNotNullParameter(track2, "track");
        String str = tagSet.title;
        if (str != null) {
            track2 = Track.copy$default(track, null, null, null, str, null, null, null, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, 0, null, false, -17, 15);
        }
        String str2 = tagSet.artist;
        if (str2 != null) {
            track2 = Track.copy$default(track2, null, null, null, null, str2, null, null, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, 0, null, false, -33, 15);
        }
        Track track3 = track2;
        String str3 = tagSet.albumArtist;
        if (str3 != null) {
            track3 = Track.copy$default(track3, null, null, null, null, null, str3, null, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, 0, null, false, -65, 15);
        }
        Track track4 = track3;
        String str4 = tagSet.album;
        if (str4 != null) {
            track4 = Track.copy$default(track4, null, null, null, null, null, null, str4, null, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, 0, null, false, -129, 15);
        }
        Track track5 = track4;
        String str5 = tagSet.genre;
        if (str5 != null) {
            track5 = Track.copy$default(track5, null, null, null, null, null, null, null, str5, null, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, 0, null, false, -257, 15);
        }
        Track track6 = track5;
        String str6 = tagSet.composer;
        if (str6 != null) {
            track6 = Track.copy$default(track6, null, null, null, null, null, null, null, null, str6, null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, 0, null, false, -513, 15);
        }
        Track track7 = track6;
        String str7 = tagSet.comment;
        if (str7 != null) {
            track7 = Track.copy$default(track7, null, null, null, null, null, null, null, null, null, null, null, null, null, str7, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, 0, null, false, -16385, 15);
        }
        Track track8 = track7;
        String str8 = tagSet.lyrics;
        if (str8 != null) {
            track8 = Track.copy$default(track8, null, null, null, null, null, null, null, null, null, null, null, null, null, null, StringsKt.isBlank(str8) ? null : str8, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, 0, null, false, -32769, 15);
        }
        Track track9 = track8;
        Integer num = tagSet.year;
        if (num != null) {
            int intValue = num.intValue();
            track9 = Track.copy$default(track9, null, null, null, null, null, null, null, null, null, intValue > 0 ? Integer.valueOf(intValue) : null, null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, 0, null, false, -1025, 15);
        }
        Track track10 = track9;
        Integer num2 = tagSet.trackNumber;
        if (num2 != null) {
            int intValue2 = num2.intValue();
            track10 = Track.copy$default(track10, null, null, null, null, null, null, null, null, null, null, intValue2 > 0 ? Integer.valueOf(intValue2) : null, null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, 0, null, false, -2049, 15);
        }
        Track track11 = track10;
        Integer num3 = tagSet.trackTotal;
        if (num3 != null) {
            int intValue3 = num3.intValue();
            track11 = Track.copy$default(track11, null, null, null, null, null, null, null, null, null, null, null, intValue3 > 0 ? Integer.valueOf(intValue3) : null, null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, 0, null, false, -4097, 15);
        }
        Track track12 = track11;
        Integer num4 = tagSet.discNumber;
        if (num4 == null) {
            return track12;
        }
        int intValue4 = num4.intValue();
        return Track.copy$default(track12, null, null, null, null, null, null, null, null, null, null, null, null, intValue4 > 0 ? Integer.valueOf(intValue4) : null, null, null, 0.0d, 0.0d, 0, null, null, null, null, null, null, null, null, 0L, 0L, 0, null, 0, null, false, -8193, 15);
    }

    public static float attack(float f) {
        return 1 - ((float) Math.exp((-1) / (0.01f * f)));
    }

    public static final RealBufferedSink buffer(Sink sink) {
        Intrinsics.checkNotNullParameter(sink, "<this>");
        return new RealBufferedSink(sink);
    }

    public static final SerialDescriptorImpl buildSerialDescriptor(String serialName, Lifecycles lifecycles, SerialDescriptor[] serialDescriptorArr, Function1 builder) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (StringsKt.isBlank(serialName)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        if (lifecycles.equals(StructureKind.MAP.INSTANCE$1)) {
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
        }
        ClassSerialDescriptorBuilder classSerialDescriptorBuilder = new ClassSerialDescriptorBuilder(serialName);
        builder.invoke(classSerialDescriptorBuilder);
        return new SerialDescriptorImpl(serialName, lifecycles, classSerialDescriptorBuilder.elementNames.size(), ArraysKt.toList(serialDescriptorArr), classSerialDescriptorBuilder);
    }

    public static boolean canWriteTags(Track track) {
        Intrinsics.checkNotNullParameter(track, "track");
        return !track.isCueTrack() && BytesKt.canWrite(track.fileExtension);
    }

    public static void checkRadix(int i) {
        if (2 > i || i >= 37) {
            StringBuilder m16m = Scale$$ExternalSyntheticOutline0.m16m(i, "radix ", " was not in valid range ");
            m16m.append(new IntRange(2, 36, 1));
            throw new IllegalArgumentException(m16m.toString());
        }
    }

    public static int compareValues(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static String cueKey$app_release(Double d) {
        if (d == null) {
            return "-1";
        }
        double doubleValue = d.doubleValue();
        return (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue) || Math.abs(d.doubleValue()) >= 1.0E12d) ? "x" : String.valueOf((long) d.doubleValue());
    }

    public static final void deleteContents(FileSystem fileSystem, Path path) {
        try {
            IOException iOException = null;
            for (Path path2 : fileSystem.list(path)) {
                try {
                    if (fileSystem.metadata(path2).isDirectory) {
                        deleteContents(fileSystem, path2);
                    }
                    fileSystem.delete(path2);
                } catch (IOException e) {
                    if (iOException == null) {
                        iOException = e;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    public static float duckFloor(float f) {
        return (float) Math.pow(10.0f, (-Math.max(0.0f, f)) / 20);
    }

    public static final boolean equals(char c, char c2, boolean z) {
        if (c == c2) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c);
        char upperCase2 = Character.toUpperCase(c2);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static MediaType get(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Matcher matcher = MediaType.TYPE_SUBTYPE.matcher(str);
        if (!matcher.lookingAt()) {
            throw new IllegalArgumentException(("No subtype found for: \"" + str + '\"').toString());
        }
        String group = matcher.group(1);
        Intrinsics.checkNotNullExpressionValue(group, "typeSubtype.group(1)");
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        Intrinsics.checkNotNullExpressionValue(group.toLowerCase(US), "this as java.lang.String).toLowerCase(locale)");
        String group2 = matcher.group(2);
        Intrinsics.checkNotNullExpressionValue(group2, "typeSubtype.group(2)");
        Intrinsics.checkNotNullExpressionValue(group2.toLowerCase(US), "this as java.lang.String).toLowerCase(locale)");
        ArrayList arrayList = new ArrayList();
        Matcher matcher2 = MediaType.PARAMETER.matcher(str);
        int end = matcher.end();
        while (end < str.length()) {
            matcher2.region(end, str.length());
            if (!matcher2.lookingAt()) {
                StringBuilder sb = new StringBuilder("Parameter is not formatted correctly: \"");
                String substring = str.substring(end);
                Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String).substring(startIndex)");
                sb.append(substring);
                sb.append("\" for: \"");
                sb.append(str);
                sb.append('\"');
                throw new IllegalArgumentException(sb.toString().toString());
            }
            String group3 = matcher2.group(1);
            if (group3 == null) {
                end = matcher2.end();
            } else {
                String group4 = matcher2.group(2);
                if (group4 == null) {
                    group4 = matcher2.group(3);
                } else if (StringsKt__StringsJVMKt.startsWith(group4, "'", false) && StringsKt__StringsJVMKt.endsWith(group4, "'", false) && group4.length() > 2) {
                    group4 = group4.substring(1, group4.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(group4, "this as java.lang.String…ing(startIndex, endIndex)");
                }
                arrayList.add(group3);
                arrayList.add(group4);
                end = matcher2.end();
            }
        }
        return new MediaType(str, (String[]) arrayList.toArray(new String[0]));
    }

    public static long getSignificand(double d) {
        Bitmaps.checkArgument("not a normal value", isFinite(d));
        int exponent = Math.getExponent(d);
        long doubleToRawLongBits = Double.doubleToRawLongBits(d) & 4503599627370495L;
        return exponent == -1023 ? doubleToRawLongBits << 1 : doubleToRawLongBits | 4503599627370496L;
    }

    public static float headroom(float f) {
        return (float) Math.pow(10.0f, (-Math.min(1.0f, Math.max(0.0f, f) * 0.6f)) / 20);
    }

    public static int intOr(MediaFormat mediaFormat, String str, int i) {
        Object createFailure;
        if (!mediaFormat.containsKey(str)) {
            return i;
        }
        try {
            createFailure = Integer.valueOf(mediaFormat.getInteger(str));
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        Object valueOf = Integer.valueOf(i);
        if (createFailure instanceof Result.Failure) {
            createFailure = valueOf;
        }
        return ((Number) createFailure).intValue();
    }

    public static final boolean isAndroidGetsocknameError(AssertionError assertionError) {
        Logger logger = Okio__JvmOkioKt.logger;
        if (assertionError.getCause() == null) {
            return false;
        }
        String message = assertionError.getMessage();
        return message != null ? StringsKt.contains(message, "getsockname failed", false) : false;
    }

    public static boolean isFinite(double d) {
        return Math.getExponent(d) <= 1023;
    }

    public static boolean isWhitespace(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }

    public static Ac4Util$SyncFrameInfo of(MediaFormat mediaFormat) {
        int intOr = intOr(mediaFormat, "sample-rate", 44100);
        if (intOr < 1) {
            intOr = 1;
        }
        int intOr2 = intOr(mediaFormat, "channel-count", 2);
        return new Ac4Util$SyncFrameInfo(intOr, intOr2 >= 1 ? intOr2 : 1, intOr(mediaFormat, "pcm-encoding", 2));
    }

    public static float release(float f) {
        return 1 - ((float) Math.exp((-1) / (0.25f * f)));
    }

    public static void sendTargets(float[] fArr, int i, float f, float f2, float f3, boolean z, float f4) {
        float f5;
        float f6;
        int i2;
        float f7 = f >= 0.0f ? f <= 1.0f ? f : 1.0f : 0.0f;
        float f8 = f2 >= 0.0f ? f2 <= 1.0f ? f2 : 1.0f : 0.0f;
        fArr[i] = z ? 0.35f * f7 : 0.0f;
        float min = Math.min(400.0f, Math.min(1.25f, f7 / 0.6f) * ((f8 * 150.0f) + 150.0f));
        int i3 = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
        float f9 = i3 >= 0 ? f4 <= 1.0f ? f4 : 1.0f : 0.0f;
        if (min > 50.0f && f9 != 0.0f) {
            min *= (float) Math.pow(50.0f / min, (float) Math.sqrt(f9));
        }
        if (min < 25.0f) {
            fArr[i + 1] = 1.0f;
            fArr[i + 2] = 0.0f;
            fArr[i + 3] = 0.0f;
            fArr[i + 4] = 0.0f;
            fArr[i + 5] = 0.0f;
            f6 = f7;
            f5 = f8;
            i2 = i3;
        } else {
            f5 = f8;
            f6 = f7;
            double d = f3;
            i2 = i3;
            double min2 = (Math.min(min, d * 0.45d) * 6.283185307179586d) / d;
            double cos = Math.cos(min2);
            double d2 = 2;
            double sin = Math.sin(min2) / (0.7071d * d2);
            double d3 = 1;
            double d4 = d3 + sin;
            double d5 = d3 + cos;
            float f10 = (float) ((d5 / d2) / d4);
            fArr[i + 1] = f10;
            fArr[i + 2] = (float) ((-d5) / d4);
            fArr[i + 3] = f10;
            fArr[i + 4] = (float) (((-2) * cos) / d4);
            fArr[i + 5] = (float) ((d3 - sin) / d4);
        }
        float f11 = ((i2 >= 0 ? f4 <= 1.0f ? f4 : 1.0f : 0.0f) * 3.0f) + (f6 * 5.0f);
        if (f11 < 0.05f) {
            fArr[i + 6] = 1.0f;
            fArr[i + 7] = 0.0f;
            fArr[i + 8] = 0.0f;
            fArr[i + 9] = 0.0f;
            fArr[i + 10] = 0.0f;
            return;
        }
        double d6 = f3;
        double min3 = (Math.min((f5 * 100.0f) + 300.0f, 0.45d * d6) * 6.283185307179586d) / d6;
        double cos2 = Math.cos(min3);
        double sin2 = Math.sin(min3) / (2 * 0.8d);
        double pow = Math.pow(10.0d, (-f11) / 40);
        double d7 = 1;
        double d8 = sin2 / pow;
        double d9 = d7 + d8;
        double d10 = sin2 * pow;
        fArr[i + 6] = (float) ((d7 + d10) / d9);
        float f12 = (float) (((-2) * cos2) / d9);
        fArr[i + 7] = f12;
        fArr[i + 8] = (float) ((d7 - d10) / d9);
        fArr[i + 9] = f12;
        fArr[i + 10] = (float) ((d7 - d8) / d9);
    }

    public static final OutputStreamSink sink(Socket socket) {
        Logger logger = Okio__JvmOkioKt.logger;
        SocketAsyncTimeout socketAsyncTimeout = new SocketAsyncTimeout(socket);
        OutputStream outputStream = socket.getOutputStream();
        Intrinsics.checkNotNullExpressionValue(outputStream, "getOutputStream(...)");
        return new OutputStreamSink(socketAsyncTimeout, 1, new OutputStreamSink(outputStream, 0, socketAsyncTimeout));
    }

    public static final InputStreamSource source(InputStream inputStream) {
        Logger logger = Okio__JvmOkioKt.logger;
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        return new InputStreamSource(inputStream, new Timeout());
    }

    public static String tagOverrideKey(Track track) {
        Intrinsics.checkNotNullParameter(track, "track");
        String str = track.rootId;
        if (str == null) {
            str = "file";
        }
        return str + "|" + track.relativePath + "|" + cueKey$app_release(track.cueStart);
    }

    public static int zza(byte[] bArr, int i, zzdt zzdtVar) {
        int zzh = zzh(bArr, i, zzdtVar);
        int i2 = zzdtVar.zza;
        if (i2 < 0) {
            throw zzfb.zzc();
        }
        if (i2 > bArr.length - zzh) {
            throw zzfb.zzf();
        }
        if (i2 == 0) {
            zzdtVar.zzc = zzec.zzb;
            return zzh;
        }
        zzdtVar.zzc = zzec.zzk(bArr, zzh, i2);
        return zzh + i2;
    }

    public static int zzb(int i, byte[] bArr) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    public static int zzc(zzgi zzgiVar, byte[] bArr, int i, int i2, int i3, zzdt zzdtVar) {
        zzev zzd = zzgiVar.zzd();
        int zzl = zzl(zzd, zzgiVar, bArr, i, i2, i3, zzdtVar);
        zzgiVar.zze(zzd);
        zzdtVar.zzc = zzd;
        return zzl;
    }

    public static int zze(zzgi zzgiVar, int i, byte[] bArr, int i2, int i3, zzez zzezVar, zzdt zzdtVar) {
        zzev zzd = zzgiVar.zzd();
        int zzm = zzm(zzd, zzgiVar, bArr, i2, i3, zzdtVar);
        zzgiVar.zze(zzd);
        zzdtVar.zzc = zzd;
        zzezVar.add(zzd);
        while (zzm < i3) {
            int zzh = zzh(bArr, zzm, zzdtVar);
            if (i != zzdtVar.zza) {
                break;
            }
            zzev zzd2 = zzgiVar.zzd();
            int zzm2 = zzm(zzd2, zzgiVar, bArr, zzh, i3, zzdtVar);
            zzgiVar.zze(zzd2);
            zzdtVar.zzc = zzd2;
            zzezVar.add(zzd2);
            zzm = zzm2;
        }
        return zzm;
    }

    public static int zzf(byte[] bArr, int i, zzez zzezVar, zzdt zzdtVar) {
        if (zzezVar != null) {
            throw new ClassCastException();
        }
        int zzh = zzh(bArr, i, zzdtVar);
        int i2 = zzdtVar.zza + zzh;
        if (zzh < i2) {
            zzh(bArr, zzh, zzdtVar);
            throw null;
        }
        if (zzh == i2) {
            return zzh;
        }
        throw zzfb.zzf();
    }

    public static int zzg(int i, byte[] bArr, int i2, int i3, zzha zzhaVar, zzdt zzdtVar) {
        if ((i >>> 3) == 0) {
            throw new zzfb("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int zzk = zzk(bArr, i2, zzdtVar);
            zzhaVar.zzh(i, Long.valueOf(zzdtVar.zzb));
            return zzk;
        }
        if (i4 == 1) {
            zzhaVar.zzh(i, Long.valueOf(zzn(i2, bArr)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int zzh = zzh(bArr, i2, zzdtVar);
            int i5 = zzdtVar.zza;
            if (i5 < 0) {
                throw zzfb.zzc();
            }
            if (i5 > bArr.length - zzh) {
                throw zzfb.zzf();
            }
            if (i5 == 0) {
                zzhaVar.zzh(i, zzec.zzb);
            } else {
                zzhaVar.zzh(i, zzec.zzk(bArr, zzh, i5));
            }
            return zzh + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw new zzfb("Protocol message contained an invalid tag (zero).");
            }
            zzhaVar.zzh(i, Integer.valueOf(zzb(i2, bArr)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        zzha zzd = zzha.zzd();
        int i7 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int zzh2 = zzh(bArr, i2, zzdtVar);
            int i8 = zzdtVar.zza;
            i7 = i8;
            if (i8 == i6) {
                i2 = zzh2;
                break;
            }
            int zzg = zzg(i7, bArr, zzh2, i3, zzd, zzdtVar);
            i7 = i8;
            i2 = zzg;
        }
        if (i2 > i3 || i7 != i6) {
            throw zzfb.zzd();
        }
        zzhaVar.zzh(i, zzd);
        return i2;
    }

    public static int zzh(byte[] bArr, int i, zzdt zzdtVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return zzi(b, bArr, i2, zzdtVar);
        }
        zzdtVar.zza = b;
        return i2;
    }

    public static int zzi(int i, byte[] bArr, int i2, zzdt zzdtVar) {
        byte b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b >= 0) {
            zzdtVar.zza = i4 | (b << 7);
            return i3;
        }
        int i5 = i4 | ((b & Byte.MAX_VALUE) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            zzdtVar.zza = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & Byte.MAX_VALUE) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            zzdtVar.zza = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & Byte.MAX_VALUE) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            zzdtVar.zza = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                zzdtVar.zza = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static void zzj(byte[] bArr, int i, zzez zzezVar, zzdt zzdtVar) {
        if (zzezVar != null) {
            throw new ClassCastException();
        }
        zzh(bArr, i, zzdtVar);
        throw null;
    }

    public static int zzk(byte[] bArr, int i, zzdt zzdtVar) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            zzdtVar.zzb = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | ((b & Byte.MAX_VALUE) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            i4 += 7;
            j2 |= (r10 & Byte.MAX_VALUE) << i4;
            b = bArr[i3];
            i3 = i5;
        }
        zzdtVar.zzb = j2;
        return i3;
    }

    public static int zzl(Object obj, zzgi zzgiVar, byte[] bArr, int i, int i2, int i3, zzdt zzdtVar) {
        int zzb = ((zzga) zzgiVar).zzb(obj, bArr, i, i2, i3, zzdtVar);
        zzdtVar.zzc = obj;
        return zzb;
    }

    public static int zzm(Object obj, zzgi zzgiVar, byte[] bArr, int i, int i2, zzdt zzdtVar) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = zzi(i4, bArr, i3, zzdtVar);
            i4 = zzdtVar.zza;
        }
        int i5 = i3;
        if (i4 < 0 || i4 > i2 - i5) {
            throw zzfb.zzf();
        }
        int i6 = i4 + i5;
        zzgiVar.zzg(obj, bArr, i5, i6, zzdtVar);
        zzdtVar.zzc = obj;
        return i6;
    }

    public static long zzn(int i, byte[] bArr) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | ((bArr[i + 7] & 255) << 56);
    }

    public static final RealBufferedSource buffer(Source source) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        return new RealBufferedSource(source);
    }

    public static final InputStreamSource source(Socket socket) {
        Logger logger = Okio__JvmOkioKt.logger;
        SocketAsyncTimeout socketAsyncTimeout = new SocketAsyncTimeout(socket);
        InputStream inputStream = socket.getInputStream();
        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
        return new InputStreamSource(socketAsyncTimeout, new InputStreamSource(inputStream, socketAsyncTimeout));
    }
}
