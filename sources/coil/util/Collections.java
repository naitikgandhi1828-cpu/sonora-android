package coil.util;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.collection.internal.Lock;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.FlowMeasurePolicy$maxMainAxisIntrinsicItemSize$1;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.ModalBottomSheetProperties;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.MutableState;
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
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.media3.extractor.ts.TsUtil;
import coil.ImageLoaders;
import coil.network.HttpException;
import coil.size.Dimension;
import coil.util.Collections;
import com.google.android.gms.signin.zaa;
import com.sonora.player.App;
import com.sonora.player.App$$ExternalSyntheticLambda0;
import com.sonora.player.MainActivity$$ExternalSyntheticLambda1;
import com.sonora.player.MainActivityKt$$ExternalSyntheticLambda0;
import com.sonora.player.MainActivityKt$AskForNotificationsOnce$2$1;
import com.sonora.player.audio.QueueModel$$ExternalSyntheticLambda2;
import com.sonora.player.drive.DriveNameOrder;
import com.sonora.player.library.AlbumGroup;
import com.sonora.player.library.ArtistGroup;
import com.sonora.player.library.FolderNode;
import com.sonora.player.library.GenreGroup;
import com.sonora.player.library.LibraryGrouping$AlbumBucket;
import com.sonora.player.library.LibraryGrouping$ArtistBucket;
import com.sonora.player.library.LibraryGrouping$GenreBucket;
import com.sonora.player.library.LibraryGrouping$Groups;
import com.sonora.player.library.LibraryGrouping$albums$Sortable;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.PathTextKt;
import com.sonora.player.library.Track;
import com.sonora.player.tags.ArtworkChange;
import com.sonora.player.ui.browse.BrowseViewsKt$AlbumsView$3;
import com.sonora.player.ui.browse.RootViewKt$$ExternalSyntheticLambda14;
import com.sonora.player.ui.common.ComponentsKt;
import com.sonora.player.ui.common.DialogsKt$$ExternalSyntheticLambda8;
import com.sonora.player.ui.common.DialogsKt$TextPromptDialog$1;
import com.sonora.player.ui.common.DialogsKt$ThemedAlert$2;
import com.sonora.player.ui.common.ListsKt;
import com.sonora.player.ui.common.ListsKt$ThemedRow$1;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda2;
import com.sonora.player.ui.common.MenusKt$ThemedMenu$1;
import com.sonora.player.ui.common.SheetDetents;
import com.sonora.player.ui.common.SheetsKt$$ExternalSyntheticLambda1;
import com.sonora.player.ui.common.SheetsKt$$ExternalSyntheticLambda3;
import com.sonora.player.ui.common.SheetsKt$ThemedSheet$1;
import com.sonora.player.ui.common.SonoraThemeKt;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.dsp.DSPHomeViewKt$SleepPresetGrid$1;
import com.sonora.player.ui.dsp.DspEntryKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.player.MiniPlayerViewKt;
import com.sonora.player.ui.player.PlayerEntryKt$$ExternalSyntheticLambda2;
import com.sonora.player.ui.player.PlayerEntryKt$$ExternalSyntheticLambda3;
import com.sonora.player.ui.player.QueueViewKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.tags.LyricsViewKt$$ExternalSyntheticLambda3;
import com.sonora.player.ui.tags.TagEditorField;
import com.sonora.player.ui.tags.TagEditorLogic;
import com.sonora.player.ui.tags.TagEditorModel;
import com.sonora.player.ui.tags.TagEditorViewKt$$ExternalSyntheticLambda1;
import com.sonora.player.ui.tags.TagEditorViewKt$$ExternalSyntheticLambda6;
import com.sonora.player.ui.tags.TagEditorViewKt$SavingOverlay$1$1;
import com.sonora.player.ui.tags.TagEditorViewKt$TagEditorView$1;
import com.sonora.player.ui.tags.TagsEntryKt$$ExternalSyntheticLambda0;
import java.io.IOException;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedDoubleRange;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.time.DurationKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.NullableSerializer;
import kotlinx.serialization.internal.StringSerializer;
import okhttp3.CipherSuite;
import okhttp3.Handshake;
import okhttp3.Handshake$peerCertificates$2;
import okhttp3.TlsVersion;
import okhttp3.internal.Util;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import okio.Okio;
import okio.internal.ZipFilesKt$buildIndex$$inlined$sortedBy$1;
import sh.calvin.reorderable.ScrollerKt$$ExternalSyntheticLambda0;

/* renamed from: coil.util.-Collections, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class Collections {
    public static Boolean zze;
    public static Boolean zzf;
    public static Boolean zzh;
    public static Boolean zzj;

    public static final void AskForNotificationsOnce(int i, ComposerImpl composerImpl) {
        composerImpl.startRestartGroup(-302230761);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            if (Build.VERSION.SDK_INT < 33) {
                RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.block = new MainActivityKt$$ExternalSyntheticLambda0(i, 0);
                    return;
                }
                return;
            }
            Context context = (Context) composerImpl.consume(AndroidCompositionLocals_androidKt.LocalContext);
            FragmentManager$FragmentIntentSenderContract fragmentManager$FragmentIntentSenderContract = new FragmentManager$FragmentIntentSenderContract(5);
            composerImpl.startReplaceGroup(-22950940);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (rememberedValue == obj) {
                rememberedValue = new App$$ExternalSyntheticLambda0(6);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            ManagedActivityResultLauncher rememberLauncherForActivityResult = TsUtil.rememberLauncherForActivityResult(fragmentManager$FragmentIntentSenderContract, (Function1) rememberedValue, composerImpl, 48);
            boolean playingState = App.getPlayer().getPlayingState();
            Boolean valueOf = Boolean.valueOf(playingState);
            composerImpl.startReplaceGroup(-22948015);
            boolean changed = composerImpl.changed(playingState) | composerImpl.changedInstance(context) | composerImpl.changedInstance(rememberLauncherForActivityResult);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changed || rememberedValue2 == obj) {
                rememberedValue2 = new MainActivityKt$AskForNotificationsOnce$2$1(playingState, context, rememberLauncherForActivityResult, null);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            AnchoredGroupPath.LaunchedEffect(composerImpl, valueOf, (Function2) rememberedValue2);
        }
        RecomposeScopeImpl endRestartGroup2 = composerImpl.endRestartGroup();
        if (endRestartGroup2 != null) {
            endRestartGroup2.block = new MainActivityKt$$ExternalSyntheticLambda0(i, 1);
        }
    }

    public static final void CoverPreview(TagEditorModel tagEditorModel, List list, ComposerImpl composerImpl, int i) {
        int i2;
        String str;
        composerImpl.startRestartGroup(-551317690);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(tagEditorModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(list) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            ArtworkChange artwork = tagEditorModel.getArtwork();
            if (artwork instanceof ArtworkChange.Replace) {
                composerImpl.startReplaceGroup(-969134351);
                AndroidImageBitmap androidImageBitmap = (AndroidImageBitmap) tagEditorModel.artworkPreview$delegate.getValue();
                if (androidImageBitmap != null) {
                    composerImpl.startReplaceGroup(-585449242);
                    ComponentsKt.m685ArtworkImagevz2T9sI(androidImageBitmap, null, 160, 12, null, composerImpl, 3456, 18);
                    composerImpl.end(false);
                } else {
                    composerImpl.startReplaceGroup(-585446591);
                    PlaceholderCover("New cover", composerImpl, 6);
                    composerImpl.end(false);
                }
                composerImpl.end(false);
            } else if (artwork instanceof ArtworkChange.Remove) {
                composerImpl.startReplaceGroup(-585444179);
                PlaceholderCover("Cover will be removed", composerImpl, 6);
                composerImpl.end(false);
            } else {
                if (!(artwork instanceof ArtworkChange.Keep)) {
                    composerImpl.startReplaceGroup(-585453203);
                    composerImpl.end(false);
                    throw new HttpException();
                }
                composerImpl.startReplaceGroup(-968819918);
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str = null;
                        break;
                    }
                    String str2 = ((Track) it.next()).artworkKey;
                    if (str2 != null) {
                        str = str2;
                        break;
                    }
                }
                if (str != null) {
                    composerImpl.startReplaceGroup(-585438571);
                    ComponentsKt.m686ArtworkView1yyLQnY(160, 12, 28032, 34, composerImpl, null, str, null, false);
                    composerImpl.end(false);
                } else {
                    composerImpl.startReplaceGroup(-585435456);
                    PlaceholderCover("No cover", composerImpl, 6);
                    composerImpl.end(false);
                }
                composerImpl.end(false);
            }
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new TagEditorViewKt$$ExternalSyntheticLambda6(tagEditorModel, list, i, 1);
        }
    }

    public static final ArrayListSerializer ListSerializer(KSerializer elementSerializer) {
        Intrinsics.checkNotNullParameter(elementSerializer, "elementSerializer");
        return new ArrayListSerializer(elementSerializer);
    }

    public static final LinkedHashMapSerializer MapSerializer(KSerializer valueSerializer) {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        Intrinsics.checkNotNullParameter(valueSerializer, "valueSerializer");
        return new LinkedHashMapSerializer(valueSerializer);
    }

    public static final void MiniPlayerView(Modifier modifier, Function0 onOpen, ComposerImpl composerImpl, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(onOpen, "onOpen");
        composerImpl.startRestartGroup(289756680);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(onOpen) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            MiniPlayerViewKt.MiniPlayerBar(modifier, onOpen, composerImpl, i2 & 126);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new PlayerEntryKt$$ExternalSyntheticLambda2(modifier, onOpen, i, 0);
        }
    }

    public static final void NowPlayingView(Function0 onDismiss, ComposerImpl composerImpl, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        composerImpl.startRestartGroup(-1833319763);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(onDismiss) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Bitmaps.NowPlayingScreen(onDismiss, composerImpl, i2 & 14);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DspEntryKt$$ExternalSyntheticLambda0(onDismiss, i, 4);
        }
    }

    public static final void NumberField(TagEditorModel tagEditorModel, TagEditorField tagEditorField, String str, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(1507569952);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(tagEditorModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(tagEditorField) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(str) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            String value = tagEditorModel.value(tagEditorField);
            composerImpl.startReplaceGroup(1980585434);
            boolean changedInstance = ((i2 & 112) == 32) | composerImpl.changedInstance(tagEditorModel);
            Object rememberedValue = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new TagEditorViewKt$$ExternalSyntheticLambda1(tagEditorModel, tagEditorField, 0);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            composerImpl.end(false);
            DurationKt.m736ThemedTextFieldO6l1KIo(value, function1, SizeKt.m107width3ABfNKs(70), ((Set) tagEditorModel.mixed$delegate.getValue()).contains(tagEditorField) ? "Mixed" : str, false, 0, 0, !tagEditorModel.isSaving(), 3, ImageLoaders.system(15, null, false, composerImpl, 6), 3, 0, false, 6, null, null, composerImpl, 384, 3510, 49264);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MenusKt$$ExternalSyntheticLambda2(i, 9, tagEditorModel, tagEditorField, str);
        }
    }

    public static final void PlaceholderCover(String str, ComposerImpl composerImpl, int i) {
        int i2;
        long Color;
        composerImpl.startRestartGroup(379055166);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier clip = ClipKt.clip(SizeKt.m103size3ABfNKs(companion, 160), RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(12));
            Color = ColorKt.Color(Color.m319getRedimpl(r2), Color.m318getGreenimpl(r2), Color.m316getBlueimpl(r2), 0.15f, Color.m317getColorSpaceimpl(theme.textSecondary));
            Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(clip, Color, ColorKt.RectangleShape);
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
            int i3 = composerImpl.compoundKeyHash;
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
            BiasAlignment.Horizontal horizontal = Alignment.Companion.CenterHorizontally;
            Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(6), horizontal, composerImpl, 54);
            int i4 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, companion);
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
            Dimension.m657SFIcon_UE9MAk("music.note", null, 44, theme.textSecondary, null, composerImpl, 390, 18);
            TextKt.m227Text4IGK_g(str, OffsetKt.m92paddingVpY3zN4$default(companion, 8, 0.0f, 2), theme.textSecondary, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 0, false, 2, 0, null, ImageLoaders.getCaption(composerImpl), composerImpl, (i2 & 14) | 48, 3072, 56824);
            composerImpl.end(true);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new LyricsViewKt$$ExternalSyntheticLambda3(i, 3, str);
        }
    }

    public static final void QueueView(int i, ComposerImpl composerImpl) {
        composerImpl.startRestartGroup(-1155565240);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Okio.QueueTab(0, composerImpl);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new QueueViewKt$$ExternalSyntheticLambda0(i, 4);
        }
    }

    public static final void SavingOverlay(TagEditorModel tagEditorModel, List list, ComposerImpl composerImpl, int i) {
        int i2;
        long Color;
        composerImpl.startRestartGroup(-1896225891);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(tagEditorModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(list) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            FillElement fillElement = SizeKt.FillWholeMaxSize;
            Color = ColorKt.Color(Color.m319getRedimpl(r4), Color.m318getGreenimpl(r4), Color.m316getBlueimpl(r4), 0.25f, Color.m317getColorSpaceimpl(Color.Black));
            Lock lock = ColorKt.RectangleShape;
            Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(fillElement, Color, lock);
            Unit unit = Unit.INSTANCE;
            composerImpl.startReplaceGroup(-215186747);
            Object rememberedValue = composerImpl.rememberedValue();
            if (rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new TagEditorViewKt$SavingOverlay$1$1(2, null);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(m34backgroundbw27NRU, unit, (Function2) rememberedValue);
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
            int i3 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, pointerInput);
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
            Modifier m90padding3ABfNKs = OffsetKt.m90padding3ABfNKs(ImageKt.m34backgroundbw27NRU(ClipKt.clip(companion, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(14)), theme.surfaceElevated, lock), 24);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.CenterHorizontally, composerImpl, 48);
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
            DurationKt.m735ThemedSpinnerFNF3uiM(null, false, 0L, composerImpl, 0, 7);
            OffsetKt.Spacer(composerImpl, SizeKt.m97height3ABfNKs(companion, 12));
            TextKt.m227Text4IGK_g((!((Boolean) tagEditorModel.writeToFiles$delegate.getValue()).booleanValue() || TagEditorLogic.writableCount(list) <= 0) ? "Saving…" : "Saving into files…", null, theme.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.getSubheadline(composerImpl), composerImpl, 0, 0, 65530);
            composerImpl.end(true);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new TagEditorViewKt$$ExternalSyntheticLambda6(tagEditorModel, list, i, 0);
        }
    }

    public static final void SheetTitleBar(String str, Modifier modifier, Function2 function2, Function2 function22, ComposerImpl composerImpl, int i) {
        int i2;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14;
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1;
        int i3;
        Modifier.Companion companion;
        BoxScopeInstance boxScopeInstance;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$16;
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$17;
        Modifier.Companion companion2;
        BoxScopeInstance boxScopeInstance2;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$18;
        int i4;
        Modifier modifier2;
        composerImpl.startRestartGroup(2025350155);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i5 = i2 | 48;
        if ((i & 384) == 0) {
            i5 |= composerImpl.changedInstance(function2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i5 |= composerImpl.changedInstance(function22) ? 2048 : 1024;
        }
        int i6 = i5;
        if ((i6 & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            Modifier.Companion companion3 = Modifier.Companion.$$INSTANCE;
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            FillElement fillElement = SizeKt.FillWholeMaxWidth;
            Modifier m92paddingVpY3zN4$default = OffsetKt.m92paddingVpY3zN4$default(SizeKt.m97height3ABfNKs(fillElement, 48), 6, 0.0f, 2);
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int i7 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m92paddingVpY3zN4$default);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$13 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$13);
            } else {
                composerImpl.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$19 = ComposeUiNode.Companion.SetMeasurePolicy;
            AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$19);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$110 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$110);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$111 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i7))) {
                Scale$$ExternalSyntheticOutline0.m(i7, composerImpl, i7, composeUiNode$Companion$SetModifier$111);
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$112 = ComposeUiNode.Companion.SetModifier;
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, composeUiNode$Companion$SetModifier$112);
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
            composerImpl.startReplaceGroup(31211809);
            if (str != null) {
                composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$19;
                composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$111;
                layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$13;
                composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$110;
                i3 = i6;
                companion = companion3;
                boxScopeInstance = boxScopeInstance3;
                composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$112;
                TextKt.m227Text4IGK_g(str, OffsetKt.m92paddingVpY3zN4$default(boxScopeInstance3.align(companion3, Alignment.Companion.Center).then(fillElement), 84, 0.0f, 2), theme.textPrimary, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 2, false, 1, 0, null, ImageLoaders.system(17, FontWeight.SemiBold, false, composerImpl, 4), composerImpl, i6 & 14, 3120, 54776);
            } else {
                composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$112;
                composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$19;
                composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$111;
                composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$110;
                layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$13;
                i3 = i6;
                companion = companion3;
                boxScopeInstance = boxScopeInstance3;
            }
            composerImpl.end(false);
            composerImpl.startReplaceGroup(31224429);
            BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
            if (function2 != null) {
                companion2 = companion;
                boxScopeInstance2 = boxScopeInstance;
                Modifier align = boxScopeInstance2.align(companion2, Alignment.Companion.CenterStart);
                i4 = 48;
                RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, vertical, composerImpl, 48);
                int i8 = composerImpl.compoundKeyHash;
                PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
                Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, align);
                composerImpl.startReusableNode();
                if (composerImpl.inserting) {
                    layoutNode$Companion$Constructor$12 = layoutNode$Companion$Constructor$1;
                    composerImpl.createNode(layoutNode$Companion$Constructor$12);
                } else {
                    layoutNode$Companion$Constructor$12 = layoutNode$Companion$Constructor$1;
                    composerImpl.useNode();
                }
                composeUiNode$Companion$SetModifier$15 = composeUiNode$Companion$SetModifier$12;
                AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, composeUiNode$Companion$SetModifier$15);
                composeUiNode$Companion$SetModifier$17 = composeUiNode$Companion$SetModifier$14;
                AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$17);
                if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i8))) {
                    composeUiNode$Companion$SetModifier$16 = composeUiNode$Companion$SetModifier$13;
                    Scale$$ExternalSyntheticOutline0.m(i8, composerImpl, i8, composeUiNode$Companion$SetModifier$16);
                } else {
                    composeUiNode$Companion$SetModifier$16 = composeUiNode$Companion$SetModifier$13;
                }
                composeUiNode$Companion$SetModifier$18 = composeUiNode$Companion$SetModifier$1;
                AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, composeUiNode$Companion$SetModifier$18);
                function2.invoke(composerImpl, Integer.valueOf((i3 >> 6) & 14));
                composerImpl.end(true);
            } else {
                composeUiNode$Companion$SetModifier$15 = composeUiNode$Companion$SetModifier$12;
                composeUiNode$Companion$SetModifier$16 = composeUiNode$Companion$SetModifier$13;
                layoutNode$Companion$Constructor$12 = layoutNode$Companion$Constructor$1;
                composeUiNode$Companion$SetModifier$17 = composeUiNode$Companion$SetModifier$14;
                companion2 = companion;
                boxScopeInstance2 = boxScopeInstance;
                composeUiNode$Companion$SetModifier$18 = composeUiNode$Companion$SetModifier$1;
                i4 = 48;
            }
            composerImpl.end(false);
            composerImpl.startReplaceGroup(31229485);
            if (function22 != null) {
                Modifier align2 = boxScopeInstance2.align(companion2, Alignment.Companion.CenterEnd);
                RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.Start, vertical, composerImpl, i4);
                int i9 = composerImpl.compoundKeyHash;
                PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
                Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl, align2);
                composerImpl.startReusableNode();
                if (composerImpl.inserting) {
                    composerImpl.createNode(layoutNode$Companion$Constructor$12);
                } else {
                    composerImpl.useNode();
                }
                AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$15);
                AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$17);
                if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i9))) {
                    Scale$$ExternalSyntheticOutline0.m(i9, composerImpl, i9, composeUiNode$Companion$SetModifier$16);
                }
                AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier3, composeUiNode$Companion$SetModifier$18);
                function22.invoke(composerImpl, Integer.valueOf((i3 >> 9) & 14));
                composerImpl.end(true);
            }
            composerImpl.end(false);
            composerImpl.end(true);
            modifier2 = companion2;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new SheetsKt$$ExternalSyntheticLambda3(str, modifier2, function2, function22, i, 0);
        }
    }

    public static final void TagEditorForm(final TagEditorModel tagEditorModel, final List list, final ContextScope contextScope, final Function0 function0, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-792902514);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(tagEditorModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changedInstance(contextScope) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changedInstance(function0) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            final Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            composerImpl.startReplaceGroup(1367856334);
            boolean changedInstance = composerImpl.changedInstance(list) | composerImpl.changed(theme);
            final boolean z = tagEditorModel.isBatch;
            boolean changed = ((i2 & 7168) == 2048) | changedInstance | composerImpl.changed(z) | composerImpl.changedInstance(tagEditorModel) | composerImpl.changedInstance(contextScope);
            Object rememberedValue = composerImpl.rememberedValue();
            if (changed || rememberedValue == Composer$Companion.Empty) {
                Object obj = new Function1() { // from class: com.sonora.player.ui.tags.TagEditorViewKt$$ExternalSyntheticLambda7
                    /* JADX WARN: Removed duplicated region for block: B:14:0x00dd  */
                    /* JADX WARN: Removed duplicated region for block: B:22:0x0109  */
                    @Override // kotlin.jvm.functions.Function1
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object invoke(Object obj2) {
                        String str;
                        int writableCount;
                        String str2;
                        String str3;
                        LazyListIntervalContent ThemedList = (LazyListIntervalContent) obj2;
                        Intrinsics.checkNotNullParameter(ThemedList, "$this$ThemedList");
                        List list2 = list;
                        boolean isEmpty = list2.isEmpty();
                        Theme theme2 = theme;
                        if (isEmpty) {
                            ListsKt.section$default(ThemedList, null, null, "gone", new ComposableLambdaImpl(-437591554, new SheetsKt$ThemedSheet$1(theme2, 4), true), 11);
                        } else {
                            TagEditorModel tagEditorModel2 = tagEditorModel;
                            boolean z2 = z;
                            ListsKt.section$default(ThemedList, null, null, "header", new ComposableLambdaImpl(770361251, new DialogsKt$ThemedAlert$2(tagEditorModel2, z2, list2, theme2, 5), true), 11);
                            LazyListIntervalContent.item$default(ThemedList, "artwork-preview", null, new ComposableLambdaImpl(-1481626834, new ListsKt$ThemedRow$1(tagEditorModel2, 15, list2), true), 2);
                            String str4 = (String) tagEditorModel2.coverMessage$delegate.getValue();
                            if (str4 == null) {
                                if (z2) {
                                    str4 = "A new cover is applied to every selected song.";
                                } else {
                                    str = null;
                                    ListsKt.section$default(ThemedList, null, str, "artwork", new ComposableLambdaImpl(-2029105702, new DSPHomeViewKt$SleepPresetGrid$1((Object) list2, function0, (Object) tagEditorModel2, 6), true), 9);
                                    ListsKt.section$default(ThemedList, "Song", null, "song", new ComposableLambdaImpl(1857837979, new TagEditorViewKt$TagEditorView$1(tagEditorModel2, 1), true), 10);
                                    ListsKt.section$default(ThemedList, "Album", null, "album", new ComposableLambdaImpl(1449814364, new TagEditorViewKt$TagEditorView$1(tagEditorModel2, 2), true), 10);
                                    ListsKt.section$default(ThemedList, "Comment", null, "comment", new ComposableLambdaImpl(1041790749, new TagEditorViewKt$TagEditorView$1(tagEditorModel2, 3), true), 10);
                                    if (tagEditorModel2.getShowsPerSongFields()) {
                                        String str5 = (String) tagEditorModel2.lyricsMessage$delegate.getValue();
                                        if (str5 == null) {
                                            if (z2) {
                                                str3 = null;
                                                ListsKt.section$default(ThemedList, "Lyrics", str3, "lyrics", new ComposableLambdaImpl(1064385909, new DialogsKt$TextPromptDialog$1(tagEditorModel2, z2, contextScope), true), 8);
                                            } else {
                                                str5 = "Looks the song up on LRCLIB, a free lyrics database. Only the title, artist, album and length are sent.";
                                            }
                                        }
                                        str3 = str5;
                                        ListsKt.section$default(ThemedList, "Lyrics", str3, "lyrics", new ComposableLambdaImpl(1064385909, new DialogsKt$TextPromptDialog$1(tagEditorModel2, z2, contextScope), true), 8);
                                    }
                                    if (z2) {
                                        ListsKt.section$default(ThemedList, null, "These usually differ from song to song, so they're left as they are unless you turn this on. Fields showing “Multiple values” are kept unless you type something.", "per-song", new ComposableLambdaImpl(656362294, new TagEditorViewKt$TagEditorView$1(tagEditorModel2, 4), true), 9);
                                    }
                                    writableCount = TagEditorLogic.writableCount(list2);
                                    Track track = (Track) CollectionsKt.firstOrNull(list2);
                                    if (!z2 || track == null) {
                                        str2 = writableCount + " of " + list2.size() + " selected files support this. MP3, FLAC and M4A files can be updated directly. Other formats and cue-sheet tracks are saved in Sonora only.";
                                    } else {
                                        String str6 = track.fileExtension;
                                        if (writableCount > 0) {
                                            String upperCase = str6.toUpperCase(Locale.ROOT);
                                            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                            str2 = "Sonora writes the tags into the " + upperCase + " file itself, so other apps see them too. Turn this off to change them in Sonora only.";
                                        } else if (track.isCueTrack()) {
                                            str2 = "This song comes from a cue sheet and shares its file with other songs, so the changes are saved in Sonora only.";
                                        } else {
                                            String lowerCase = str6.toLowerCase(Locale.ROOT);
                                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                            str2 = "." + lowerCase + " files can't be tagged by Sonora, so the changes are saved in Sonora only.";
                                        }
                                    }
                                    ListsKt.section$default(ThemedList, null, str2, "save-options", new ComposableLambdaImpl(633767134, new MenusKt$ThemedMenu$1.AnonymousClass1(tagEditorModel2, 12, list2), true), 9);
                                }
                            }
                            str = str4;
                            ListsKt.section$default(ThemedList, null, str, "artwork", new ComposableLambdaImpl(-2029105702, new DSPHomeViewKt$SleepPresetGrid$1((Object) list2, function0, (Object) tagEditorModel2, 6), true), 9);
                            ListsKt.section$default(ThemedList, "Song", null, "song", new ComposableLambdaImpl(1857837979, new TagEditorViewKt$TagEditorView$1(tagEditorModel2, 1), true), 10);
                            ListsKt.section$default(ThemedList, "Album", null, "album", new ComposableLambdaImpl(1449814364, new TagEditorViewKt$TagEditorView$1(tagEditorModel2, 2), true), 10);
                            ListsKt.section$default(ThemedList, "Comment", null, "comment", new ComposableLambdaImpl(1041790749, new TagEditorViewKt$TagEditorView$1(tagEditorModel2, 3), true), 10);
                            if (tagEditorModel2.getShowsPerSongFields()) {
                            }
                            if (z2) {
                            }
                            writableCount = TagEditorLogic.writableCount(list2);
                            Track track2 = (Track) CollectionsKt.firstOrNull(list2);
                            if (z2) {
                            }
                            str2 = writableCount + " of " + list2.size() + " selected files support this. MP3, FLAC and M4A files can be updated directly. Other formats and cue-sheet tracks are saved in Sonora only.";
                            ListsKt.section$default(ThemedList, null, str2, "save-options", new ComposableLambdaImpl(633767134, new MenusKt$ThemedMenu$1.AnonymousClass1(tagEditorModel2, 12, list2), true), 9);
                        }
                        return Unit.INSTANCE;
                    }
                };
                composerImpl.updateRememberedValue(obj);
                rememberedValue = obj;
            }
            composerImpl.end(false);
            ListsKt.ThemedList(null, null, null, false, null, (Function1) rememberedValue, composerImpl, 3072, 23);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new SheetsKt$$ExternalSyntheticLambda3(tagEditorModel, list, contextScope, function0, i, 4);
        }
    }

    public static final void TagEditorView(List list, Function0 onDismiss, ComposerImpl composerImpl, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        composerImpl.startRestartGroup(-2086048495);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(onDismiss) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            MediaLibrary library = App.getLibrary();
            composerImpl.startReplaceGroup(1819866376);
            boolean changed = composerImpl.changed(list);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (changed || rememberedValue == obj) {
                rememberedValue = new TagEditorModel(list);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            TagEditorModel tagEditorModel = (TagEditorModel) rememberedValue;
            composerImpl.end(false);
            composerImpl.startReplaceGroup(1819872507);
            boolean changed2 = composerImpl.changed(list);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changed2 || rememberedValue2 == obj) {
                rememberedValue2 = AnchoredGroupPath.derivedStateOf(new ScrollerKt$$ExternalSyntheticLambda0(library, 7, list));
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            State state = (State) rememberedValue2;
            composerImpl.end(false);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (rememberedValue3 == obj) {
                rememberedValue3 = Transition$$ExternalSyntheticOutline0.m(AnchoredGroupPath.createCompositionCoroutineScope(composerImpl), composerImpl);
            }
            ContextScope contextScope = ((CompositionScopedCoroutineScopeCanceller) rememberedValue3).coroutineScope;
            Object applicationContext = ((Context) composerImpl.consume(AndroidCompositionLocals_androidKt.LocalContext)).getApplicationContext();
            FragmentManager$FragmentIntentSenderContract fragmentManager$FragmentIntentSenderContract = new FragmentManager$FragmentIntentSenderContract(3);
            composerImpl.startReplaceGroup(1819880933);
            boolean changedInstance = composerImpl.changedInstance(tagEditorModel) | composerImpl.changedInstance(contextScope) | composerImpl.changedInstance(applicationContext);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue4 == obj) {
                rememberedValue4 = new DialogsKt$$ExternalSyntheticLambda8((Object) tagEditorModel, contextScope, applicationContext, 13);
                composerImpl.updateRememberedValue(rememberedValue4);
            }
            composerImpl.end(false);
            ThemedSheet(onDismiss, null, null, false, tagEditorModel.isBatch ? Scale$$ExternalSyntheticOutline0.m(((List) state.getValue()).size(), "Edit ", " Songs") : "Edit Tags", null, null, null, false, false, null, ThreadMap_jvmKt.rememberComposableLambda(-2139412046, new TagEditorViewKt$TagEditorView$1(tagEditorModel, 0), composerImpl), ThreadMap_jvmKt.rememberComposableLambda(1168972561, new MenusKt$ThemedMenu$1.AnonymousClass1(tagEditorModel, 13, state), composerImpl), !tagEditorModel.isSaving(), false, ThreadMap_jvmKt.rememberComposableLambda(180205246, new BrowseViewsKt$AlbumsView$3(tagEditorModel, contextScope, TsUtil.rememberLauncherForActivityResult(fragmentManager$FragmentIntentSenderContract, (Function1) rememberedValue4, composerImpl, 0), state, 10), composerImpl), composerImpl, (i2 >> 3) & 14, 197040, 18414);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new TagsEntryKt$$ExternalSyntheticLambda0(list, onDismiss, i, 15);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0064  */
    /* renamed from: TextRow-p667fCs, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m663TextRowp667fCs(final TagEditorModel tagEditorModel, final TagEditorField tagEditorField, int i, ComposerImpl composerImpl, final int i2, final int i3) {
        int i4;
        int i5;
        boolean changedInstance;
        Object rememberedValue;
        final int i6;
        RecomposeScopeImpl endRestartGroup;
        composerImpl.startRestartGroup(-1943819578);
        if ((i2 & 6) == 0) {
            i4 = (composerImpl.changedInstance(tagEditorModel) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerImpl.changed(tagEditorField) ? 32 : 16;
        }
        int i7 = i3 & 4;
        if (i7 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i5 = i;
            i4 |= composerImpl.changed(i5) ? 256 : 128;
            if ((i4 & 147) == 146 || !composerImpl.getSkipping()) {
                int i8 = i7 == 0 ? 6 : i5;
                String label = tagEditorField.getLabel();
                String value = tagEditorModel.value(tagEditorField);
                composerImpl.startReplaceGroup(1199880566);
                changedInstance = ((i4 & 112) != 32) | composerImpl.changedInstance(tagEditorModel);
                rememberedValue = composerImpl.rememberedValue();
                if (!changedInstance || rememberedValue == Composer$Companion.Empty) {
                    rememberedValue = new TagEditorViewKt$$ExternalSyntheticLambda1(tagEditorModel, tagEditorField, 1);
                    composerImpl.updateRememberedValue(rememberedValue);
                }
                Function1 function1 = (Function1) rememberedValue;
                composerImpl.end(false);
                ListsKt.m694TextFieldRowalLd7nY(label, value, function1, null, !((Set) tagEditorModel.mixed$delegate.getValue()).contains(tagEditorField) ? "Multiple values — leave empty to keep" : tagEditorField.getLabel(), 0.0f, false, 0, 0, !tagEditorModel.isSaving(), !tagEditorField.isNumeric() ? 3 : 1, !tagEditorField.isNumeric() ? 0 : 2, false, i8, null, composerImpl, 0, ((i4 << 3) & 7168) | 384, 16872);
                i6 = i8;
            } else {
                composerImpl.skipToGroupEnd();
                i6 = i5;
            }
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.tags.TagEditorViewKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i2 | 1);
                        int i9 = i6;
                        Collections.m663TextRowp667fCs(TagEditorModel.this, tagEditorField, i9, (ComposerImpl) obj, updateChangedFlags, i3);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        i5 = i;
        if ((i4 & 147) == 146) {
        }
        if (i7 == 0) {
        }
        String label2 = tagEditorField.getLabel();
        String value2 = tagEditorModel.value(tagEditorField);
        composerImpl.startReplaceGroup(1199880566);
        changedInstance = ((i4 & 112) != 32) | composerImpl.changedInstance(tagEditorModel);
        rememberedValue = composerImpl.rememberedValue();
        if (!changedInstance) {
        }
        rememberedValue = new TagEditorViewKt$$ExternalSyntheticLambda1(tagEditorModel, tagEditorField, 1);
        composerImpl.updateRememberedValue(rememberedValue);
        Function1 function12 = (Function1) rememberedValue;
        composerImpl.end(false);
        if (!tagEditorField.isNumeric()) {
        }
        ListsKt.m694TextFieldRowalLd7nY(label2, value2, function12, null, !((Set) tagEditorModel.mixed$delegate.getValue()).contains(tagEditorField) ? "Multiple values — leave empty to keep" : tagEditorField.getLabel(), 0.0f, false, 0, 0, !tagEditorModel.isSaving(), !tagEditorField.isNumeric() ? 3 : 1, !tagEditorField.isNumeric() ? 0 : 2, false, i8, null, composerImpl, 0, ((i4 << 3) & 7168) | 384, 16872);
        i6 = i8;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x021b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x017c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ThemedSheet(final Function0 onDismissRequest, Modifier modifier, SheetDetents sheetDetents, boolean z, String str, String str2, Function0 function0, String str3, boolean z2, boolean z3, Function0 function02, Function2 function2, Function2 function22, boolean z4, boolean z5, final ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        String str4;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        SheetDetents sheetDetents2;
        Function2 function23;
        String str5;
        String str6;
        Function2 function24;
        Function0 function03;
        boolean z6;
        boolean z7;
        Function0 function04;
        boolean z8;
        boolean z9;
        Modifier modifier2;
        boolean z10;
        String str7;
        Object rememberedValue;
        Object obj;
        Object rememberedValue2;
        boolean z11;
        Object obj2;
        boolean[] zArr;
        Object m;
        boolean changed;
        Object rememberedValue3;
        ComposableLambdaImpl composableLambdaImpl2;
        boolean z12;
        ComposableLambdaImpl composableLambdaImpl3;
        final SheetDetents sheetDetents3;
        final String str8;
        final String str9;
        final boolean z13;
        final boolean z14;
        final Function0 function05;
        final Function2 function25;
        final Function2 function26;
        final boolean z15;
        final boolean z16;
        final boolean z17;
        final Function0 function06;
        final String str10;
        final Modifier modifier3;
        RecomposeScopeImpl endRestartGroup;
        Intrinsics.checkNotNullParameter(onDismissRequest, "onDismissRequest");
        composerImpl.startRestartGroup(1297878011);
        if ((i & 6) == 0) {
            i4 = (composerImpl.changedInstance(onDismissRequest) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        int i12 = i4 | 48;
        int i13 = i3 & 4;
        if (i13 != 0) {
            i12 = i4 | 432;
        } else if ((i & 384) == 0) {
            i12 |= composerImpl.changed(sheetDetents) ? 256 : 128;
            if ((i & 3072) == 0) {
                i12 |= 1024;
            }
            i5 = i3 & 16;
            if (i5 == 0) {
                i12 |= 24576;
            } else if ((i & 24576) == 0) {
                str4 = str;
                i12 |= composerImpl.changed(str4) ? 16384 : 8192;
                int i14 = 1769472 | i12;
                i6 = i3 & 128;
                if (i6 != 0) {
                    i14 = 14352384 | i12;
                } else if ((i & 12582912) == 0) {
                    i14 |= composerImpl.changed(str3) ? 8388608 : 4194304;
                    i7 = i14 | 905969664;
                    int i15 = i2 | 6;
                    i8 = i3 & 2048;
                    if (i8 == 0) {
                        i15 = i2 | 54;
                    } else if ((i2 & 48) == 0) {
                        i15 |= composerImpl.changedInstance(function2) ? 32 : 16;
                    }
                    i9 = i3 & 4096;
                    if (i9 == 0) {
                        i15 |= 384;
                    } else if ((i2 & 384) == 0) {
                        i15 |= composerImpl.changedInstance(function22) ? 256 : 128;
                        i10 = i3 & 8192;
                        if (i10 != 0) {
                            i15 |= 3072;
                        } else if ((i2 & 3072) == 0) {
                            i15 |= composerImpl.changed(z4) ? 2048 : 1024;
                            int i16 = i15 | 24576;
                            if ((i2 & 196608) == 0) {
                                i16 |= composerImpl.changedInstance(composableLambdaImpl) ? 131072 : 65536;
                            }
                            if ((i7 & 306783379) != 306783378 && (74899 & i16) == 74898 && composerImpl.getSkipping()) {
                                composerImpl.skipToGroupEnd();
                                modifier3 = modifier;
                                sheetDetents3 = sheetDetents;
                                z16 = z;
                                str10 = str2;
                                function06 = function0;
                                str9 = str3;
                                z13 = z2;
                                function05 = function02;
                                function25 = function2;
                                function26 = function22;
                                z17 = z4;
                                z15 = z5;
                                str8 = str4;
                                z14 = z3;
                            } else {
                                composerImpl.startDefaults();
                                if ((i & 1) != 0 || composerImpl.getDefaultsInvalid()) {
                                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                    SheetDetents sheetDetents4 = i13 == 0 ? SheetDetents.large : sheetDetents;
                                    boolean z18 = sheetDetents4 == SheetDetents.mediumLarge;
                                    i11 = i7 & (-7169);
                                    if (i5 != 0) {
                                        str4 = null;
                                    }
                                    String str11 = i6 == 0 ? null : str3;
                                    Function2 function27 = i8 == 0 ? null : function2;
                                    sheetDetents2 = sheetDetents4;
                                    function23 = i9 == 0 ? null : function22;
                                    str5 = str11;
                                    str6 = str4;
                                    function24 = function27;
                                    function03 = null;
                                    z6 = true;
                                    z7 = true;
                                    function04 = null;
                                    z8 = true;
                                    z9 = i10 == 0 ? true : z4;
                                    modifier2 = companion;
                                    z10 = z18;
                                    str7 = null;
                                } else {
                                    composerImpl.skipToGroupEnd();
                                    modifier2 = modifier;
                                    sheetDetents2 = sheetDetents;
                                    z10 = z;
                                    function03 = function0;
                                    str5 = str3;
                                    z6 = z2;
                                    z7 = z3;
                                    function04 = function02;
                                    function24 = function2;
                                    function23 = function22;
                                    z9 = z4;
                                    z8 = z5;
                                    i11 = i7 & (-7169);
                                    str6 = str4;
                                    str7 = str2;
                                }
                                composerImpl.endDefaults();
                                final Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                                rememberedValue = composerImpl.rememberedValue();
                                obj = Composer$Companion.Empty;
                                if (rememberedValue == obj) {
                                    rememberedValue = Transition$$ExternalSyntheticOutline0.m(AnchoredGroupPath.createCompositionCoroutineScope(composerImpl), composerImpl);
                                }
                                ContextScope contextScope = ((CompositionScopedCoroutineScopeCanceller) rememberedValue).coroutineScope;
                                MutableState rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(Boolean.valueOf(z9), composerImpl);
                                int i17 = i11 & 14;
                                MutableState rememberUpdatedState2 = AnchoredGroupPath.rememberUpdatedState(onDismissRequest, composerImpl);
                                composerImpl.startReplaceGroup(-1205663579);
                                rememberedValue2 = composerImpl.rememberedValue();
                                if (rememberedValue2 != obj) {
                                    z11 = false;
                                    boolean[] zArr2 = {false};
                                    composerImpl.updateRememberedValue(zArr2);
                                    obj2 = zArr2;
                                } else {
                                    z11 = false;
                                    obj2 = rememberedValue2;
                                }
                                zArr = (boolean[]) obj2;
                                m = ErrorCode$EnumUnboxingLocalUtility.m(-1205658427, composerImpl, z11);
                                if (m == obj) {
                                    m = new QueueModel$$ExternalSyntheticLambda2(zArr, 10, rememberUpdatedState);
                                    composerImpl.updateRememberedValue(m);
                                }
                                composerImpl.end(false);
                                SheetState rememberModalBottomSheetState = ModalBottomSheetKt.rememberModalBottomSheetState(48, 0, composerImpl, (Function1) m, z10);
                                composerImpl.startReplaceGroup(-1205649061);
                                changed = composerImpl.changed(rememberModalBottomSheetState);
                                rememberedValue3 = composerImpl.rememberedValue();
                                if (!changed || rememberedValue3 == obj) {
                                    rememberedValue3 = new SheetsKt$$ExternalSyntheticLambda1(zArr, contextScope, rememberModalBottomSheetState, rememberUpdatedState2, 0);
                                    composerImpl.updateRememberedValue(rememberedValue3);
                                }
                                final Function0 function07 = (Function0) rememberedValue3;
                                composerImpl.end(false);
                                composerImpl.startReplaceGroup(-1205635707);
                                ComposableLambdaImpl rememberComposableLambda = str7 == null ? ThreadMap_jvmKt.rememberComposableLambda(123273028, new DSPHomeViewKt$SleepPresetGrid$1((Object) str7, function03, (Object) function07, 1), composerImpl) : null;
                                composerImpl.end(false);
                                composerImpl.startReplaceGroup(-1205629820);
                                if (str5 == null) {
                                    final String str12 = str5;
                                    final Function0 function08 = function04;
                                    final boolean z19 = z7;
                                    final boolean z20 = z6;
                                    composableLambdaImpl2 = ThreadMap_jvmKt.rememberComposableLambda(31623578, new Function2() { // from class: com.sonora.player.ui.common.SheetsKt$ThemedSheet$confirmSlot$1
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj3, Object obj4) {
                                            ComposerImpl composerImpl2 = (ComposerImpl) obj3;
                                            if ((((Number) obj4).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                                                composerImpl2.skipToGroupEnd();
                                            } else {
                                                composerImpl2.startReplaceGroup(-670010939);
                                                Function0 function09 = function08;
                                                boolean changed2 = composerImpl2.changed(function09);
                                                boolean z21 = z19;
                                                boolean changed3 = changed2 | composerImpl2.changed(z21);
                                                Function0 function010 = function07;
                                                boolean changed4 = changed3 | composerImpl2.changed(function010);
                                                Object rememberedValue4 = composerImpl2.rememberedValue();
                                                if (changed4 || rememberedValue4 == Composer$Companion.Empty) {
                                                    rememberedValue4 = new RootViewKt$$ExternalSyntheticLambda14(function09, function010, z21);
                                                    composerImpl2.updateRememberedValue(rememberedValue4);
                                                }
                                                composerImpl2.end(false);
                                                DurationKt.m738ToolbarTextButtonV9fs2A(str12, (Function0) rememberedValue4, null, true, z20, 0L, composerImpl2, 3072, 36);
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }, composerImpl);
                                } else {
                                    composableLambdaImpl2 = null;
                                }
                                composerImpl.end(false);
                                boolean z21 = z10;
                                Modifier composed = Actual_jvmKt.composed(modifier2, new FlowMeasurePolicy$maxMainAxisIntrinsicItemSize$1(3, 5));
                                float f = 18;
                                Modifier modifier4 = modifier2;
                                RoundedCornerShape m130RoundedCornerShapea9UjIt4$default = RoundedCornerShapeKt.m130RoundedCornerShapea9UjIt4$default(f, f, 0.0f, 0.0f, 12);
                                long j = theme.background;
                                float f2 = 0;
                                composerImpl.startReplaceGroup(-1205607162);
                                if (z8) {
                                    z12 = false;
                                    composableLambdaImpl3 = null;
                                } else {
                                    composableLambdaImpl3 = ThreadMap_jvmKt.rememberComposableLambda(2062053059, new SheetsKt$ThemedSheet$1(theme, 0), composerImpl);
                                    z12 = false;
                                }
                                composerImpl.end(z12);
                                final SheetDetents sheetDetents5 = sheetDetents2;
                                final String str13 = str6;
                                final String str14 = str7;
                                final String str15 = str5;
                                final Function2 function28 = function24;
                                final Function2 function29 = function23;
                                final ComposableLambdaImpl composableLambdaImpl4 = rememberComposableLambda;
                                final ComposableLambdaImpl composableLambdaImpl5 = composableLambdaImpl2;
                                boolean z22 = z9;
                                ModalBottomSheetKt.m213ModalBottomSheetdYc4hso(onDismissRequest, composed, rememberModalBottomSheetState, 0.0f, m130RoundedCornerShapea9UjIt4$default, j, theme.textPrimary, f2, 0L, composableLambdaImpl3, null, new ModalBottomSheetProperties(z9), ThreadMap_jvmKt.rememberComposableLambda(-1970095362, new Function3() { // from class: com.sonora.player.ui.common.SheetsKt$ThemedSheet$2
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                        ColumnScopeInstance ModalBottomSheet = (ColumnScopeInstance) obj3;
                                        ComposerImpl composerImpl2 = (ComposerImpl) obj4;
                                        int intValue = ((Number) obj5).intValue();
                                        Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
                                        if ((intValue & 17) == 16 && composerImpl2.getSkipping()) {
                                            composerImpl2.skipToGroupEnd();
                                        } else {
                                            ProvidedValue[] providedValueArr = {SonoraThemeKt.LocalDismiss.defaultProvidedValue$runtime_release(Function0.this), SonoraThemeKt.LocalBackAction.defaultProvidedValue$runtime_release(null), SonoraThemeKt.LocalMiniPlayerClearance.defaultProvidedValue$runtime_release(new Dp(0)), ContentColorKt.LocalContentColor.defaultProvidedValue$runtime_release(new Color(theme.textPrimary))};
                                            final ComposableLambdaImpl composableLambdaImpl6 = composableLambdaImpl;
                                            final SheetDetents sheetDetents6 = sheetDetents5;
                                            final String str16 = str13;
                                            final String str17 = str14;
                                            final String str18 = str15;
                                            final Function2 function210 = function28;
                                            final Function2 function211 = function29;
                                            final ComposableLambdaImpl composableLambdaImpl7 = composableLambdaImpl4;
                                            final ComposableLambdaImpl composableLambdaImpl8 = composableLambdaImpl5;
                                            AnchoredGroupPath.CompositionLocalProvider(providedValueArr, ThreadMap_jvmKt.rememberComposableLambda(288923582, new Function2() { // from class: com.sonora.player.ui.common.SheetsKt$ThemedSheet$2.1
                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj6, Object obj7) {
                                                    Modifier fillMaxHeight;
                                                    ComposerImpl composerImpl3 = (ComposerImpl) obj6;
                                                    if ((((Number) obj7).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                                                        composerImpl3.skipToGroupEnd();
                                                    } else {
                                                        int ordinal = SheetDetents.this.ordinal();
                                                        if (ordinal == 0 || ordinal == 1) {
                                                            fillMaxHeight = SizeKt.fillMaxHeight(SizeKt.FillWholeMaxWidth, 1.0f);
                                                        } else if (ordinal == 2) {
                                                            fillMaxHeight = SizeKt.fillMaxHeight(SizeKt.FillWholeMaxWidth, 0.5f);
                                                        } else {
                                                            if (ordinal != 3) {
                                                                throw new HttpException();
                                                            }
                                                            fillMaxHeight = SizeKt.FillWholeMaxWidth;
                                                        }
                                                        ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl3, 0);
                                                        int i18 = composerImpl3.compoundKeyHash;
                                                        PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl3.currentCompositionLocalScope();
                                                        Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl3, fillMaxHeight);
                                                        ComposeUiNode.Companion.getClass();
                                                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                                                        composerImpl3.startReusableNode();
                                                        if (composerImpl3.inserting) {
                                                            composerImpl3.createNode(layoutNode$Companion$Constructor$1);
                                                        } else {
                                                            composerImpl3.useNode();
                                                        }
                                                        AnchoredGroupPath.m237setimpl(composerImpl3, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                                        AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                                        if (composerImpl3.inserting || !Intrinsics.areEqual(composerImpl3.rememberedValue(), Integer.valueOf(i18))) {
                                                            Scale$$ExternalSyntheticOutline0.m(i18, composerImpl3, i18, composeUiNode$Companion$SetModifier$1);
                                                        }
                                                        AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier, ComposeUiNode.Companion.SetModifier);
                                                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                                        String str19 = str16;
                                                        Function2 function212 = function210;
                                                        Function2 function213 = function211;
                                                        boolean z23 = (str19 == null && str17 == null && str18 == null && function212 == null && function213 == null) ? false : true;
                                                        composerImpl3.startReplaceGroup(-1386551755);
                                                        if (z23) {
                                                            if (function212 == null) {
                                                                function212 = composableLambdaImpl7;
                                                            }
                                                            Collections.SheetTitleBar(str19, null, function212, function213 == null ? composableLambdaImpl8 : function213, composerImpl3, 0);
                                                        }
                                                        composerImpl3.end(false);
                                                        composableLambdaImpl6.invoke((Object) columnScopeInstance, (Object) composerImpl3, (Object) 6);
                                                        composerImpl3.end(true);
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            }, composerImpl2), composerImpl2, 56);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }, composerImpl), composerImpl, i17 | 12582912, 384, 1288);
                                sheetDetents3 = sheetDetents2;
                                str8 = str6;
                                str9 = str5;
                                z13 = z6;
                                z14 = z7;
                                function05 = function04;
                                function25 = function24;
                                function26 = function23;
                                z15 = z8;
                                z16 = z21;
                                z17 = z22;
                                function06 = function03;
                                str10 = str7;
                                modifier3 = modifier4;
                            }
                            endRestartGroup = composerImpl.endRestartGroup();
                            if (endRestartGroup == null) {
                                endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.common.SheetsKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj3, Object obj4) {
                                        ((Integer) obj4).getClass();
                                        int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                                        int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(i2);
                                        ComposableLambdaImpl composableLambdaImpl6 = composableLambdaImpl;
                                        int i18 = i3;
                                        Collections.ThemedSheet(Function0.this, modifier3, sheetDetents3, z16, str8, str10, function06, str9, z13, z14, function05, function25, function26, z17, z15, composableLambdaImpl6, (ComposerImpl) obj3, updateChangedFlags, updateChangedFlags2, i18);
                                        return Unit.INSTANCE;
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        int i162 = i15 | 24576;
                        if ((i2 & 196608) == 0) {
                        }
                        if ((i7 & 306783379) != 306783378) {
                        }
                        composerImpl.startDefaults();
                        if ((i & 1) != 0) {
                        }
                        Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                        if (i13 == 0) {
                        }
                        if (sheetDetents4 == SheetDetents.mediumLarge) {
                        }
                        i11 = i7 & (-7169);
                        if (i5 != 0) {
                        }
                        if (i6 == 0) {
                        }
                        if (i8 == 0) {
                        }
                        if (i9 == 0) {
                        }
                        sheetDetents2 = sheetDetents4;
                        function23 = i9 == 0 ? null : function22;
                        str5 = str11;
                        str6 = str4;
                        function24 = function27;
                        function03 = null;
                        z6 = true;
                        z7 = true;
                        function04 = null;
                        z8 = true;
                        z9 = i10 == 0 ? true : z4;
                        modifier2 = companion2;
                        z10 = z18;
                        str7 = null;
                        composerImpl.endDefaults();
                        final Theme theme2 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                        rememberedValue = composerImpl.rememberedValue();
                        obj = Composer$Companion.Empty;
                        if (rememberedValue == obj) {
                        }
                        ContextScope contextScope2 = ((CompositionScopedCoroutineScopeCanceller) rememberedValue).coroutineScope;
                        MutableState rememberUpdatedState3 = AnchoredGroupPath.rememberUpdatedState(Boolean.valueOf(z9), composerImpl);
                        int i172 = i11 & 14;
                        MutableState rememberUpdatedState22 = AnchoredGroupPath.rememberUpdatedState(onDismissRequest, composerImpl);
                        composerImpl.startReplaceGroup(-1205663579);
                        rememberedValue2 = composerImpl.rememberedValue();
                        if (rememberedValue2 != obj) {
                        }
                        zArr = (boolean[]) obj2;
                        m = ErrorCode$EnumUnboxingLocalUtility.m(-1205658427, composerImpl, z11);
                        if (m == obj) {
                        }
                        composerImpl.end(false);
                        SheetState rememberModalBottomSheetState2 = ModalBottomSheetKt.rememberModalBottomSheetState(48, 0, composerImpl, (Function1) m, z10);
                        composerImpl.startReplaceGroup(-1205649061);
                        changed = composerImpl.changed(rememberModalBottomSheetState2);
                        rememberedValue3 = composerImpl.rememberedValue();
                        if (!changed) {
                        }
                        rememberedValue3 = new SheetsKt$$ExternalSyntheticLambda1(zArr, contextScope2, rememberModalBottomSheetState2, rememberUpdatedState22, 0);
                        composerImpl.updateRememberedValue(rememberedValue3);
                        final Function0 function072 = (Function0) rememberedValue3;
                        composerImpl.end(false);
                        composerImpl.startReplaceGroup(-1205635707);
                        if (str7 == null) {
                        }
                        composerImpl.end(false);
                        composerImpl.startReplaceGroup(-1205629820);
                        if (str5 == null) {
                        }
                        composerImpl.end(false);
                        boolean z212 = z10;
                        Modifier composed2 = Actual_jvmKt.composed(modifier2, new FlowMeasurePolicy$maxMainAxisIntrinsicItemSize$1(3, 5));
                        float f3 = 18;
                        Modifier modifier42 = modifier2;
                        RoundedCornerShape m130RoundedCornerShapea9UjIt4$default2 = RoundedCornerShapeKt.m130RoundedCornerShapea9UjIt4$default(f3, f3, 0.0f, 0.0f, 12);
                        long j2 = theme2.background;
                        float f22 = 0;
                        composerImpl.startReplaceGroup(-1205607162);
                        if (z8) {
                        }
                        composerImpl.end(z12);
                        final SheetDetents sheetDetents52 = sheetDetents2;
                        final String str132 = str6;
                        final String str142 = str7;
                        final String str152 = str5;
                        final Function2 function282 = function24;
                        final Function2 function292 = function23;
                        final ComposableLambdaImpl composableLambdaImpl42 = rememberComposableLambda;
                        final ComposableLambdaImpl composableLambdaImpl52 = composableLambdaImpl2;
                        boolean z222 = z9;
                        ModalBottomSheetKt.m213ModalBottomSheetdYc4hso(onDismissRequest, composed2, rememberModalBottomSheetState2, 0.0f, m130RoundedCornerShapea9UjIt4$default2, j2, theme2.textPrimary, f22, 0L, composableLambdaImpl3, null, new ModalBottomSheetProperties(z9), ThreadMap_jvmKt.rememberComposableLambda(-1970095362, new Function3() { // from class: com.sonora.player.ui.common.SheetsKt$ThemedSheet$2
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                ColumnScopeInstance ModalBottomSheet = (ColumnScopeInstance) obj3;
                                ComposerImpl composerImpl2 = (ComposerImpl) obj4;
                                int intValue = ((Number) obj5).intValue();
                                Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
                                if ((intValue & 17) == 16 && composerImpl2.getSkipping()) {
                                    composerImpl2.skipToGroupEnd();
                                } else {
                                    ProvidedValue[] providedValueArr = {SonoraThemeKt.LocalDismiss.defaultProvidedValue$runtime_release(Function0.this), SonoraThemeKt.LocalBackAction.defaultProvidedValue$runtime_release(null), SonoraThemeKt.LocalMiniPlayerClearance.defaultProvidedValue$runtime_release(new Dp(0)), ContentColorKt.LocalContentColor.defaultProvidedValue$runtime_release(new Color(theme2.textPrimary))};
                                    final ComposableLambdaImpl composableLambdaImpl6 = composableLambdaImpl;
                                    final SheetDetents sheetDetents6 = sheetDetents52;
                                    final String str16 = str132;
                                    final String str17 = str142;
                                    final String str18 = str152;
                                    final Function2 function210 = function282;
                                    final Function2 function211 = function292;
                                    final ComposableLambdaImpl composableLambdaImpl7 = composableLambdaImpl42;
                                    final ComposableLambdaImpl composableLambdaImpl8 = composableLambdaImpl52;
                                    AnchoredGroupPath.CompositionLocalProvider(providedValueArr, ThreadMap_jvmKt.rememberComposableLambda(288923582, new Function2() { // from class: com.sonora.player.ui.common.SheetsKt$ThemedSheet$2.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj6, Object obj7) {
                                            Modifier fillMaxHeight;
                                            ComposerImpl composerImpl3 = (ComposerImpl) obj6;
                                            if ((((Number) obj7).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                                                composerImpl3.skipToGroupEnd();
                                            } else {
                                                int ordinal = SheetDetents.this.ordinal();
                                                if (ordinal == 0 || ordinal == 1) {
                                                    fillMaxHeight = SizeKt.fillMaxHeight(SizeKt.FillWholeMaxWidth, 1.0f);
                                                } else if (ordinal == 2) {
                                                    fillMaxHeight = SizeKt.fillMaxHeight(SizeKt.FillWholeMaxWidth, 0.5f);
                                                } else {
                                                    if (ordinal != 3) {
                                                        throw new HttpException();
                                                    }
                                                    fillMaxHeight = SizeKt.FillWholeMaxWidth;
                                                }
                                                ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl3, 0);
                                                int i18 = composerImpl3.compoundKeyHash;
                                                PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl3.currentCompositionLocalScope();
                                                Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl3, fillMaxHeight);
                                                ComposeUiNode.Companion.getClass();
                                                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                                                composerImpl3.startReusableNode();
                                                if (composerImpl3.inserting) {
                                                    composerImpl3.createNode(layoutNode$Companion$Constructor$1);
                                                } else {
                                                    composerImpl3.useNode();
                                                }
                                                AnchoredGroupPath.m237setimpl(composerImpl3, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                                AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                                if (composerImpl3.inserting || !Intrinsics.areEqual(composerImpl3.rememberedValue(), Integer.valueOf(i18))) {
                                                    Scale$$ExternalSyntheticOutline0.m(i18, composerImpl3, i18, composeUiNode$Companion$SetModifier$1);
                                                }
                                                AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier, ComposeUiNode.Companion.SetModifier);
                                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                                String str19 = str16;
                                                Function2 function212 = function210;
                                                Function2 function213 = function211;
                                                boolean z23 = (str19 == null && str17 == null && str18 == null && function212 == null && function213 == null) ? false : true;
                                                composerImpl3.startReplaceGroup(-1386551755);
                                                if (z23) {
                                                    if (function212 == null) {
                                                        function212 = composableLambdaImpl7;
                                                    }
                                                    Collections.SheetTitleBar(str19, null, function212, function213 == null ? composableLambdaImpl8 : function213, composerImpl3, 0);
                                                }
                                                composerImpl3.end(false);
                                                composableLambdaImpl6.invoke((Object) columnScopeInstance, (Object) composerImpl3, (Object) 6);
                                                composerImpl3.end(true);
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }, composerImpl2), composerImpl2, 56);
                                }
                                return Unit.INSTANCE;
                            }
                        }, composerImpl), composerImpl, i172 | 12582912, 384, 1288);
                        sheetDetents3 = sheetDetents2;
                        str8 = str6;
                        str9 = str5;
                        z13 = z6;
                        z14 = z7;
                        function05 = function04;
                        function25 = function24;
                        function26 = function23;
                        z15 = z8;
                        z16 = z212;
                        z17 = z222;
                        function06 = function03;
                        str10 = str7;
                        modifier3 = modifier42;
                        endRestartGroup = composerImpl.endRestartGroup();
                        if (endRestartGroup == null) {
                        }
                    }
                    i10 = i3 & 8192;
                    if (i10 != 0) {
                    }
                    int i1622 = i15 | 24576;
                    if ((i2 & 196608) == 0) {
                    }
                    if ((i7 & 306783379) != 306783378) {
                    }
                    composerImpl.startDefaults();
                    if ((i & 1) != 0) {
                    }
                    Modifier.Companion companion22 = Modifier.Companion.$$INSTANCE;
                    if (i13 == 0) {
                    }
                    if (sheetDetents4 == SheetDetents.mediumLarge) {
                    }
                    i11 = i7 & (-7169);
                    if (i5 != 0) {
                    }
                    if (i6 == 0) {
                    }
                    if (i8 == 0) {
                    }
                    if (i9 == 0) {
                    }
                    sheetDetents2 = sheetDetents4;
                    function23 = i9 == 0 ? null : function22;
                    str5 = str11;
                    str6 = str4;
                    function24 = function27;
                    function03 = null;
                    z6 = true;
                    z7 = true;
                    function04 = null;
                    z8 = true;
                    z9 = i10 == 0 ? true : z4;
                    modifier2 = companion22;
                    z10 = z18;
                    str7 = null;
                    composerImpl.endDefaults();
                    final Theme theme22 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                    rememberedValue = composerImpl.rememberedValue();
                    obj = Composer$Companion.Empty;
                    if (rememberedValue == obj) {
                    }
                    ContextScope contextScope22 = ((CompositionScopedCoroutineScopeCanceller) rememberedValue).coroutineScope;
                    MutableState rememberUpdatedState32 = AnchoredGroupPath.rememberUpdatedState(Boolean.valueOf(z9), composerImpl);
                    int i1722 = i11 & 14;
                    MutableState rememberUpdatedState222 = AnchoredGroupPath.rememberUpdatedState(onDismissRequest, composerImpl);
                    composerImpl.startReplaceGroup(-1205663579);
                    rememberedValue2 = composerImpl.rememberedValue();
                    if (rememberedValue2 != obj) {
                    }
                    zArr = (boolean[]) obj2;
                    m = ErrorCode$EnumUnboxingLocalUtility.m(-1205658427, composerImpl, z11);
                    if (m == obj) {
                    }
                    composerImpl.end(false);
                    SheetState rememberModalBottomSheetState22 = ModalBottomSheetKt.rememberModalBottomSheetState(48, 0, composerImpl, (Function1) m, z10);
                    composerImpl.startReplaceGroup(-1205649061);
                    changed = composerImpl.changed(rememberModalBottomSheetState22);
                    rememberedValue3 = composerImpl.rememberedValue();
                    if (!changed) {
                    }
                    rememberedValue3 = new SheetsKt$$ExternalSyntheticLambda1(zArr, contextScope22, rememberModalBottomSheetState22, rememberUpdatedState222, 0);
                    composerImpl.updateRememberedValue(rememberedValue3);
                    final Function0 function0722 = (Function0) rememberedValue3;
                    composerImpl.end(false);
                    composerImpl.startReplaceGroup(-1205635707);
                    if (str7 == null) {
                    }
                    composerImpl.end(false);
                    composerImpl.startReplaceGroup(-1205629820);
                    if (str5 == null) {
                    }
                    composerImpl.end(false);
                    boolean z2122 = z10;
                    Modifier composed22 = Actual_jvmKt.composed(modifier2, new FlowMeasurePolicy$maxMainAxisIntrinsicItemSize$1(3, 5));
                    float f32 = 18;
                    Modifier modifier422 = modifier2;
                    RoundedCornerShape m130RoundedCornerShapea9UjIt4$default22 = RoundedCornerShapeKt.m130RoundedCornerShapea9UjIt4$default(f32, f32, 0.0f, 0.0f, 12);
                    long j22 = theme22.background;
                    float f222 = 0;
                    composerImpl.startReplaceGroup(-1205607162);
                    if (z8) {
                    }
                    composerImpl.end(z12);
                    final SheetDetents sheetDetents522 = sheetDetents2;
                    final String str1322 = str6;
                    final String str1422 = str7;
                    final String str1522 = str5;
                    final Function2 function2822 = function24;
                    final Function2 function2922 = function23;
                    final ComposableLambdaImpl composableLambdaImpl422 = rememberComposableLambda;
                    final ComposableLambdaImpl composableLambdaImpl522 = composableLambdaImpl2;
                    boolean z2222 = z9;
                    ModalBottomSheetKt.m213ModalBottomSheetdYc4hso(onDismissRequest, composed22, rememberModalBottomSheetState22, 0.0f, m130RoundedCornerShapea9UjIt4$default22, j22, theme22.textPrimary, f222, 0L, composableLambdaImpl3, null, new ModalBottomSheetProperties(z9), ThreadMap_jvmKt.rememberComposableLambda(-1970095362, new Function3() { // from class: com.sonora.player.ui.common.SheetsKt$ThemedSheet$2
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            ColumnScopeInstance ModalBottomSheet = (ColumnScopeInstance) obj3;
                            ComposerImpl composerImpl2 = (ComposerImpl) obj4;
                            int intValue = ((Number) obj5).intValue();
                            Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
                            if ((intValue & 17) == 16 && composerImpl2.getSkipping()) {
                                composerImpl2.skipToGroupEnd();
                            } else {
                                ProvidedValue[] providedValueArr = {SonoraThemeKt.LocalDismiss.defaultProvidedValue$runtime_release(Function0.this), SonoraThemeKt.LocalBackAction.defaultProvidedValue$runtime_release(null), SonoraThemeKt.LocalMiniPlayerClearance.defaultProvidedValue$runtime_release(new Dp(0)), ContentColorKt.LocalContentColor.defaultProvidedValue$runtime_release(new Color(theme22.textPrimary))};
                                final ComposableLambdaImpl composableLambdaImpl6 = composableLambdaImpl;
                                final SheetDetents sheetDetents6 = sheetDetents522;
                                final String str16 = str1322;
                                final String str17 = str1422;
                                final String str18 = str1522;
                                final Function2 function210 = function2822;
                                final Function2 function211 = function2922;
                                final ComposableLambdaImpl composableLambdaImpl7 = composableLambdaImpl422;
                                final ComposableLambdaImpl composableLambdaImpl8 = composableLambdaImpl522;
                                AnchoredGroupPath.CompositionLocalProvider(providedValueArr, ThreadMap_jvmKt.rememberComposableLambda(288923582, new Function2() { // from class: com.sonora.player.ui.common.SheetsKt$ThemedSheet$2.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj6, Object obj7) {
                                        Modifier fillMaxHeight;
                                        ComposerImpl composerImpl3 = (ComposerImpl) obj6;
                                        if ((((Number) obj7).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                                            composerImpl3.skipToGroupEnd();
                                        } else {
                                            int ordinal = SheetDetents.this.ordinal();
                                            if (ordinal == 0 || ordinal == 1) {
                                                fillMaxHeight = SizeKt.fillMaxHeight(SizeKt.FillWholeMaxWidth, 1.0f);
                                            } else if (ordinal == 2) {
                                                fillMaxHeight = SizeKt.fillMaxHeight(SizeKt.FillWholeMaxWidth, 0.5f);
                                            } else {
                                                if (ordinal != 3) {
                                                    throw new HttpException();
                                                }
                                                fillMaxHeight = SizeKt.FillWholeMaxWidth;
                                            }
                                            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl3, 0);
                                            int i18 = composerImpl3.compoundKeyHash;
                                            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl3.currentCompositionLocalScope();
                                            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl3, fillMaxHeight);
                                            ComposeUiNode.Companion.getClass();
                                            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                                            composerImpl3.startReusableNode();
                                            if (composerImpl3.inserting) {
                                                composerImpl3.createNode(layoutNode$Companion$Constructor$1);
                                            } else {
                                                composerImpl3.useNode();
                                            }
                                            AnchoredGroupPath.m237setimpl(composerImpl3, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                            AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                            if (composerImpl3.inserting || !Intrinsics.areEqual(composerImpl3.rememberedValue(), Integer.valueOf(i18))) {
                                                Scale$$ExternalSyntheticOutline0.m(i18, composerImpl3, i18, composeUiNode$Companion$SetModifier$1);
                                            }
                                            AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier, ComposeUiNode.Companion.SetModifier);
                                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                            String str19 = str16;
                                            Function2 function212 = function210;
                                            Function2 function213 = function211;
                                            boolean z23 = (str19 == null && str17 == null && str18 == null && function212 == null && function213 == null) ? false : true;
                                            composerImpl3.startReplaceGroup(-1386551755);
                                            if (z23) {
                                                if (function212 == null) {
                                                    function212 = composableLambdaImpl7;
                                                }
                                                Collections.SheetTitleBar(str19, null, function212, function213 == null ? composableLambdaImpl8 : function213, composerImpl3, 0);
                                            }
                                            composerImpl3.end(false);
                                            composableLambdaImpl6.invoke((Object) columnScopeInstance, (Object) composerImpl3, (Object) 6);
                                            composerImpl3.end(true);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }, composerImpl2), composerImpl2, 56);
                            }
                            return Unit.INSTANCE;
                        }
                    }, composerImpl), composerImpl, i1722 | 12582912, 384, 1288);
                    sheetDetents3 = sheetDetents2;
                    str8 = str6;
                    str9 = str5;
                    z13 = z6;
                    z14 = z7;
                    function05 = function04;
                    function25 = function24;
                    function26 = function23;
                    z15 = z8;
                    z16 = z2122;
                    z17 = z2222;
                    function06 = function03;
                    str10 = str7;
                    modifier3 = modifier422;
                    endRestartGroup = composerImpl.endRestartGroup();
                    if (endRestartGroup == null) {
                    }
                }
                i7 = i14 | 905969664;
                int i152 = i2 | 6;
                i8 = i3 & 2048;
                if (i8 == 0) {
                }
                i9 = i3 & 4096;
                if (i9 == 0) {
                }
                i10 = i3 & 8192;
                if (i10 != 0) {
                }
                int i16222 = i152 | 24576;
                if ((i2 & 196608) == 0) {
                }
                if ((i7 & 306783379) != 306783378) {
                }
                composerImpl.startDefaults();
                if ((i & 1) != 0) {
                }
                Modifier.Companion companion222 = Modifier.Companion.$$INSTANCE;
                if (i13 == 0) {
                }
                if (sheetDetents4 == SheetDetents.mediumLarge) {
                }
                i11 = i7 & (-7169);
                if (i5 != 0) {
                }
                if (i6 == 0) {
                }
                if (i8 == 0) {
                }
                if (i9 == 0) {
                }
                sheetDetents2 = sheetDetents4;
                function23 = i9 == 0 ? null : function22;
                str5 = str11;
                str6 = str4;
                function24 = function27;
                function03 = null;
                z6 = true;
                z7 = true;
                function04 = null;
                z8 = true;
                z9 = i10 == 0 ? true : z4;
                modifier2 = companion222;
                z10 = z18;
                str7 = null;
                composerImpl.endDefaults();
                final Theme theme222 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                rememberedValue = composerImpl.rememberedValue();
                obj = Composer$Companion.Empty;
                if (rememberedValue == obj) {
                }
                ContextScope contextScope222 = ((CompositionScopedCoroutineScopeCanceller) rememberedValue).coroutineScope;
                MutableState rememberUpdatedState322 = AnchoredGroupPath.rememberUpdatedState(Boolean.valueOf(z9), composerImpl);
                int i17222 = i11 & 14;
                MutableState rememberUpdatedState2222 = AnchoredGroupPath.rememberUpdatedState(onDismissRequest, composerImpl);
                composerImpl.startReplaceGroup(-1205663579);
                rememberedValue2 = composerImpl.rememberedValue();
                if (rememberedValue2 != obj) {
                }
                zArr = (boolean[]) obj2;
                m = ErrorCode$EnumUnboxingLocalUtility.m(-1205658427, composerImpl, z11);
                if (m == obj) {
                }
                composerImpl.end(false);
                SheetState rememberModalBottomSheetState222 = ModalBottomSheetKt.rememberModalBottomSheetState(48, 0, composerImpl, (Function1) m, z10);
                composerImpl.startReplaceGroup(-1205649061);
                changed = composerImpl.changed(rememberModalBottomSheetState222);
                rememberedValue3 = composerImpl.rememberedValue();
                if (!changed) {
                }
                rememberedValue3 = new SheetsKt$$ExternalSyntheticLambda1(zArr, contextScope222, rememberModalBottomSheetState222, rememberUpdatedState2222, 0);
                composerImpl.updateRememberedValue(rememberedValue3);
                final Function0 function07222 = (Function0) rememberedValue3;
                composerImpl.end(false);
                composerImpl.startReplaceGroup(-1205635707);
                if (str7 == null) {
                }
                composerImpl.end(false);
                composerImpl.startReplaceGroup(-1205629820);
                if (str5 == null) {
                }
                composerImpl.end(false);
                boolean z21222 = z10;
                Modifier composed222 = Actual_jvmKt.composed(modifier2, new FlowMeasurePolicy$maxMainAxisIntrinsicItemSize$1(3, 5));
                float f322 = 18;
                Modifier modifier4222 = modifier2;
                RoundedCornerShape m130RoundedCornerShapea9UjIt4$default222 = RoundedCornerShapeKt.m130RoundedCornerShapea9UjIt4$default(f322, f322, 0.0f, 0.0f, 12);
                long j222 = theme222.background;
                float f2222 = 0;
                composerImpl.startReplaceGroup(-1205607162);
                if (z8) {
                }
                composerImpl.end(z12);
                final SheetDetents sheetDetents5222 = sheetDetents2;
                final String str13222 = str6;
                final String str14222 = str7;
                final String str15222 = str5;
                final Function2 function28222 = function24;
                final Function2 function29222 = function23;
                final ComposableLambdaImpl composableLambdaImpl4222 = rememberComposableLambda;
                final ComposableLambdaImpl composableLambdaImpl5222 = composableLambdaImpl2;
                boolean z22222 = z9;
                ModalBottomSheetKt.m213ModalBottomSheetdYc4hso(onDismissRequest, composed222, rememberModalBottomSheetState222, 0.0f, m130RoundedCornerShapea9UjIt4$default222, j222, theme222.textPrimary, f2222, 0L, composableLambdaImpl3, null, new ModalBottomSheetProperties(z9), ThreadMap_jvmKt.rememberComposableLambda(-1970095362, new Function3() { // from class: com.sonora.player.ui.common.SheetsKt$ThemedSheet$2
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj3, Object obj4, Object obj5) {
                        ColumnScopeInstance ModalBottomSheet = (ColumnScopeInstance) obj3;
                        ComposerImpl composerImpl2 = (ComposerImpl) obj4;
                        int intValue = ((Number) obj5).intValue();
                        Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
                        if ((intValue & 17) == 16 && composerImpl2.getSkipping()) {
                            composerImpl2.skipToGroupEnd();
                        } else {
                            ProvidedValue[] providedValueArr = {SonoraThemeKt.LocalDismiss.defaultProvidedValue$runtime_release(Function0.this), SonoraThemeKt.LocalBackAction.defaultProvidedValue$runtime_release(null), SonoraThemeKt.LocalMiniPlayerClearance.defaultProvidedValue$runtime_release(new Dp(0)), ContentColorKt.LocalContentColor.defaultProvidedValue$runtime_release(new Color(theme222.textPrimary))};
                            final ComposableLambdaImpl composableLambdaImpl6 = composableLambdaImpl;
                            final SheetDetents sheetDetents6 = sheetDetents5222;
                            final String str16 = str13222;
                            final String str17 = str14222;
                            final String str18 = str15222;
                            final Function2 function210 = function28222;
                            final Function2 function211 = function29222;
                            final ComposableLambdaImpl composableLambdaImpl7 = composableLambdaImpl4222;
                            final ComposableLambdaImpl composableLambdaImpl8 = composableLambdaImpl5222;
                            AnchoredGroupPath.CompositionLocalProvider(providedValueArr, ThreadMap_jvmKt.rememberComposableLambda(288923582, new Function2() { // from class: com.sonora.player.ui.common.SheetsKt$ThemedSheet$2.1
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj6, Object obj7) {
                                    Modifier fillMaxHeight;
                                    ComposerImpl composerImpl3 = (ComposerImpl) obj6;
                                    if ((((Number) obj7).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                                        composerImpl3.skipToGroupEnd();
                                    } else {
                                        int ordinal = SheetDetents.this.ordinal();
                                        if (ordinal == 0 || ordinal == 1) {
                                            fillMaxHeight = SizeKt.fillMaxHeight(SizeKt.FillWholeMaxWidth, 1.0f);
                                        } else if (ordinal == 2) {
                                            fillMaxHeight = SizeKt.fillMaxHeight(SizeKt.FillWholeMaxWidth, 0.5f);
                                        } else {
                                            if (ordinal != 3) {
                                                throw new HttpException();
                                            }
                                            fillMaxHeight = SizeKt.FillWholeMaxWidth;
                                        }
                                        ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl3, 0);
                                        int i18 = composerImpl3.compoundKeyHash;
                                        PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl3.currentCompositionLocalScope();
                                        Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl3, fillMaxHeight);
                                        ComposeUiNode.Companion.getClass();
                                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                                        composerImpl3.startReusableNode();
                                        if (composerImpl3.inserting) {
                                            composerImpl3.createNode(layoutNode$Companion$Constructor$1);
                                        } else {
                                            composerImpl3.useNode();
                                        }
                                        AnchoredGroupPath.m237setimpl(composerImpl3, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                        AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                        if (composerImpl3.inserting || !Intrinsics.areEqual(composerImpl3.rememberedValue(), Integer.valueOf(i18))) {
                                            Scale$$ExternalSyntheticOutline0.m(i18, composerImpl3, i18, composeUiNode$Companion$SetModifier$1);
                                        }
                                        AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier, ComposeUiNode.Companion.SetModifier);
                                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                        String str19 = str16;
                                        Function2 function212 = function210;
                                        Function2 function213 = function211;
                                        boolean z23 = (str19 == null && str17 == null && str18 == null && function212 == null && function213 == null) ? false : true;
                                        composerImpl3.startReplaceGroup(-1386551755);
                                        if (z23) {
                                            if (function212 == null) {
                                                function212 = composableLambdaImpl7;
                                            }
                                            Collections.SheetTitleBar(str19, null, function212, function213 == null ? composableLambdaImpl8 : function213, composerImpl3, 0);
                                        }
                                        composerImpl3.end(false);
                                        composableLambdaImpl6.invoke((Object) columnScopeInstance, (Object) composerImpl3, (Object) 6);
                                        composerImpl3.end(true);
                                    }
                                    return Unit.INSTANCE;
                                }
                            }, composerImpl2), composerImpl2, 56);
                        }
                        return Unit.INSTANCE;
                    }
                }, composerImpl), composerImpl, i17222 | 12582912, 384, 1288);
                sheetDetents3 = sheetDetents2;
                str8 = str6;
                str9 = str5;
                z13 = z6;
                z14 = z7;
                function05 = function04;
                function25 = function24;
                function26 = function23;
                z15 = z8;
                z16 = z21222;
                z17 = z22222;
                function06 = function03;
                str10 = str7;
                modifier3 = modifier4222;
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            str4 = str;
            int i142 = 1769472 | i12;
            i6 = i3 & 128;
            if (i6 != 0) {
            }
            i7 = i142 | 905969664;
            int i1522 = i2 | 6;
            i8 = i3 & 2048;
            if (i8 == 0) {
            }
            i9 = i3 & 4096;
            if (i9 == 0) {
            }
            i10 = i3 & 8192;
            if (i10 != 0) {
            }
            int i162222 = i1522 | 24576;
            if ((i2 & 196608) == 0) {
            }
            if ((i7 & 306783379) != 306783378) {
            }
            composerImpl.startDefaults();
            if ((i & 1) != 0) {
            }
            Modifier.Companion companion2222 = Modifier.Companion.$$INSTANCE;
            if (i13 == 0) {
            }
            if (sheetDetents4 == SheetDetents.mediumLarge) {
            }
            i11 = i7 & (-7169);
            if (i5 != 0) {
            }
            if (i6 == 0) {
            }
            if (i8 == 0) {
            }
            if (i9 == 0) {
            }
            sheetDetents2 = sheetDetents4;
            function23 = i9 == 0 ? null : function22;
            str5 = str11;
            str6 = str4;
            function24 = function27;
            function03 = null;
            z6 = true;
            z7 = true;
            function04 = null;
            z8 = true;
            z9 = i10 == 0 ? true : z4;
            modifier2 = companion2222;
            z10 = z18;
            str7 = null;
            composerImpl.endDefaults();
            final Theme theme2222 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            rememberedValue = composerImpl.rememberedValue();
            obj = Composer$Companion.Empty;
            if (rememberedValue == obj) {
            }
            ContextScope contextScope2222 = ((CompositionScopedCoroutineScopeCanceller) rememberedValue).coroutineScope;
            MutableState rememberUpdatedState3222 = AnchoredGroupPath.rememberUpdatedState(Boolean.valueOf(z9), composerImpl);
            int i172222 = i11 & 14;
            MutableState rememberUpdatedState22222 = AnchoredGroupPath.rememberUpdatedState(onDismissRequest, composerImpl);
            composerImpl.startReplaceGroup(-1205663579);
            rememberedValue2 = composerImpl.rememberedValue();
            if (rememberedValue2 != obj) {
            }
            zArr = (boolean[]) obj2;
            m = ErrorCode$EnumUnboxingLocalUtility.m(-1205658427, composerImpl, z11);
            if (m == obj) {
            }
            composerImpl.end(false);
            SheetState rememberModalBottomSheetState2222 = ModalBottomSheetKt.rememberModalBottomSheetState(48, 0, composerImpl, (Function1) m, z10);
            composerImpl.startReplaceGroup(-1205649061);
            changed = composerImpl.changed(rememberModalBottomSheetState2222);
            rememberedValue3 = composerImpl.rememberedValue();
            if (!changed) {
            }
            rememberedValue3 = new SheetsKt$$ExternalSyntheticLambda1(zArr, contextScope2222, rememberModalBottomSheetState2222, rememberUpdatedState22222, 0);
            composerImpl.updateRememberedValue(rememberedValue3);
            final Function0 function072222 = (Function0) rememberedValue3;
            composerImpl.end(false);
            composerImpl.startReplaceGroup(-1205635707);
            if (str7 == null) {
            }
            composerImpl.end(false);
            composerImpl.startReplaceGroup(-1205629820);
            if (str5 == null) {
            }
            composerImpl.end(false);
            boolean z212222 = z10;
            Modifier composed2222 = Actual_jvmKt.composed(modifier2, new FlowMeasurePolicy$maxMainAxisIntrinsicItemSize$1(3, 5));
            float f3222 = 18;
            Modifier modifier42222 = modifier2;
            RoundedCornerShape m130RoundedCornerShapea9UjIt4$default2222 = RoundedCornerShapeKt.m130RoundedCornerShapea9UjIt4$default(f3222, f3222, 0.0f, 0.0f, 12);
            long j2222 = theme2222.background;
            float f22222 = 0;
            composerImpl.startReplaceGroup(-1205607162);
            if (z8) {
            }
            composerImpl.end(z12);
            final SheetDetents sheetDetents52222 = sheetDetents2;
            final String str132222 = str6;
            final String str142222 = str7;
            final String str152222 = str5;
            final Function2 function282222 = function24;
            final Function2 function292222 = function23;
            final ComposableLambdaImpl composableLambdaImpl42222 = rememberComposableLambda;
            final ComposableLambdaImpl composableLambdaImpl52222 = composableLambdaImpl2;
            boolean z222222 = z9;
            ModalBottomSheetKt.m213ModalBottomSheetdYc4hso(onDismissRequest, composed2222, rememberModalBottomSheetState2222, 0.0f, m130RoundedCornerShapea9UjIt4$default2222, j2222, theme2222.textPrimary, f22222, 0L, composableLambdaImpl3, null, new ModalBottomSheetProperties(z9), ThreadMap_jvmKt.rememberComposableLambda(-1970095362, new Function3() { // from class: com.sonora.player.ui.common.SheetsKt$ThemedSheet$2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj3, Object obj4, Object obj5) {
                    ColumnScopeInstance ModalBottomSheet = (ColumnScopeInstance) obj3;
                    ComposerImpl composerImpl2 = (ComposerImpl) obj4;
                    int intValue = ((Number) obj5).intValue();
                    Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
                    if ((intValue & 17) == 16 && composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    } else {
                        ProvidedValue[] providedValueArr = {SonoraThemeKt.LocalDismiss.defaultProvidedValue$runtime_release(Function0.this), SonoraThemeKt.LocalBackAction.defaultProvidedValue$runtime_release(null), SonoraThemeKt.LocalMiniPlayerClearance.defaultProvidedValue$runtime_release(new Dp(0)), ContentColorKt.LocalContentColor.defaultProvidedValue$runtime_release(new Color(theme2222.textPrimary))};
                        final ComposableLambdaImpl composableLambdaImpl6 = composableLambdaImpl;
                        final SheetDetents sheetDetents6 = sheetDetents52222;
                        final String str16 = str132222;
                        final String str17 = str142222;
                        final String str18 = str152222;
                        final Function2 function210 = function282222;
                        final Function2 function211 = function292222;
                        final ComposableLambdaImpl composableLambdaImpl7 = composableLambdaImpl42222;
                        final ComposableLambdaImpl composableLambdaImpl8 = composableLambdaImpl52222;
                        AnchoredGroupPath.CompositionLocalProvider(providedValueArr, ThreadMap_jvmKt.rememberComposableLambda(288923582, new Function2() { // from class: com.sonora.player.ui.common.SheetsKt$ThemedSheet$2.1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj6, Object obj7) {
                                Modifier fillMaxHeight;
                                ComposerImpl composerImpl3 = (ComposerImpl) obj6;
                                if ((((Number) obj7).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                                    composerImpl3.skipToGroupEnd();
                                } else {
                                    int ordinal = SheetDetents.this.ordinal();
                                    if (ordinal == 0 || ordinal == 1) {
                                        fillMaxHeight = SizeKt.fillMaxHeight(SizeKt.FillWholeMaxWidth, 1.0f);
                                    } else if (ordinal == 2) {
                                        fillMaxHeight = SizeKt.fillMaxHeight(SizeKt.FillWholeMaxWidth, 0.5f);
                                    } else {
                                        if (ordinal != 3) {
                                            throw new HttpException();
                                        }
                                        fillMaxHeight = SizeKt.FillWholeMaxWidth;
                                    }
                                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl3, 0);
                                    int i18 = composerImpl3.compoundKeyHash;
                                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl3.currentCompositionLocalScope();
                                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl3, fillMaxHeight);
                                    ComposeUiNode.Companion.getClass();
                                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                                    composerImpl3.startReusableNode();
                                    if (composerImpl3.inserting) {
                                        composerImpl3.createNode(layoutNode$Companion$Constructor$1);
                                    } else {
                                        composerImpl3.useNode();
                                    }
                                    AnchoredGroupPath.m237setimpl(composerImpl3, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                    AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                    if (composerImpl3.inserting || !Intrinsics.areEqual(composerImpl3.rememberedValue(), Integer.valueOf(i18))) {
                                        Scale$$ExternalSyntheticOutline0.m(i18, composerImpl3, i18, composeUiNode$Companion$SetModifier$1);
                                    }
                                    AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier, ComposeUiNode.Companion.SetModifier);
                                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                    String str19 = str16;
                                    Function2 function212 = function210;
                                    Function2 function213 = function211;
                                    boolean z23 = (str19 == null && str17 == null && str18 == null && function212 == null && function213 == null) ? false : true;
                                    composerImpl3.startReplaceGroup(-1386551755);
                                    if (z23) {
                                        if (function212 == null) {
                                            function212 = composableLambdaImpl7;
                                        }
                                        Collections.SheetTitleBar(str19, null, function212, function213 == null ? composableLambdaImpl8 : function213, composerImpl3, 0);
                                    }
                                    composerImpl3.end(false);
                                    composableLambdaImpl6.invoke((Object) columnScopeInstance, (Object) composerImpl3, (Object) 6);
                                    composerImpl3.end(true);
                                }
                                return Unit.INSTANCE;
                            }
                        }, composerImpl2), composerImpl2, 56);
                    }
                    return Unit.INSTANCE;
                }
            }, composerImpl), composerImpl, i172222 | 12582912, 384, 1288);
            sheetDetents3 = sheetDetents2;
            str8 = str6;
            str9 = str5;
            z13 = z6;
            z14 = z7;
            function05 = function04;
            function25 = function24;
            function26 = function23;
            z15 = z8;
            z16 = z212222;
            z17 = z222222;
            function06 = function03;
            str10 = str7;
            modifier3 = modifier42222;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        if ((i & 3072) == 0) {
        }
        i5 = i3 & 16;
        if (i5 == 0) {
        }
        str4 = str;
        int i1422 = 1769472 | i12;
        i6 = i3 & 128;
        if (i6 != 0) {
        }
        i7 = i1422 | 905969664;
        int i15222 = i2 | 6;
        i8 = i3 & 2048;
        if (i8 == 0) {
        }
        i9 = i3 & 4096;
        if (i9 == 0) {
        }
        i10 = i3 & 8192;
        if (i10 != 0) {
        }
        int i1622222 = i15222 | 24576;
        if ((i2 & 196608) == 0) {
        }
        if ((i7 & 306783379) != 306783378) {
        }
        composerImpl.startDefaults();
        if ((i & 1) != 0) {
        }
        Modifier.Companion companion22222 = Modifier.Companion.$$INSTANCE;
        if (i13 == 0) {
        }
        if (sheetDetents4 == SheetDetents.mediumLarge) {
        }
        i11 = i7 & (-7169);
        if (i5 != 0) {
        }
        if (i6 == 0) {
        }
        if (i8 == 0) {
        }
        if (i9 == 0) {
        }
        sheetDetents2 = sheetDetents4;
        function23 = i9 == 0 ? null : function22;
        str5 = str11;
        str6 = str4;
        function24 = function27;
        function03 = null;
        z6 = true;
        z7 = true;
        function04 = null;
        z8 = true;
        z9 = i10 == 0 ? true : z4;
        modifier2 = companion22222;
        z10 = z18;
        str7 = null;
        composerImpl.endDefaults();
        final Theme theme22222 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
        rememberedValue = composerImpl.rememberedValue();
        obj = Composer$Companion.Empty;
        if (rememberedValue == obj) {
        }
        ContextScope contextScope22222 = ((CompositionScopedCoroutineScopeCanceller) rememberedValue).coroutineScope;
        MutableState rememberUpdatedState32222 = AnchoredGroupPath.rememberUpdatedState(Boolean.valueOf(z9), composerImpl);
        int i1722222 = i11 & 14;
        MutableState rememberUpdatedState222222 = AnchoredGroupPath.rememberUpdatedState(onDismissRequest, composerImpl);
        composerImpl.startReplaceGroup(-1205663579);
        rememberedValue2 = composerImpl.rememberedValue();
        if (rememberedValue2 != obj) {
        }
        zArr = (boolean[]) obj2;
        m = ErrorCode$EnumUnboxingLocalUtility.m(-1205658427, composerImpl, z11);
        if (m == obj) {
        }
        composerImpl.end(false);
        SheetState rememberModalBottomSheetState22222 = ModalBottomSheetKt.rememberModalBottomSheetState(48, 0, composerImpl, (Function1) m, z10);
        composerImpl.startReplaceGroup(-1205649061);
        changed = composerImpl.changed(rememberModalBottomSheetState22222);
        rememberedValue3 = composerImpl.rememberedValue();
        if (!changed) {
        }
        rememberedValue3 = new SheetsKt$$ExternalSyntheticLambda1(zArr, contextScope22222, rememberModalBottomSheetState22222, rememberUpdatedState222222, 0);
        composerImpl.updateRememberedValue(rememberedValue3);
        final Function0 function0722222 = (Function0) rememberedValue3;
        composerImpl.end(false);
        composerImpl.startReplaceGroup(-1205635707);
        if (str7 == null) {
        }
        composerImpl.end(false);
        composerImpl.startReplaceGroup(-1205629820);
        if (str5 == null) {
        }
        composerImpl.end(false);
        boolean z2122222 = z10;
        Modifier composed22222 = Actual_jvmKt.composed(modifier2, new FlowMeasurePolicy$maxMainAxisIntrinsicItemSize$1(3, 5));
        float f32222 = 18;
        Modifier modifier422222 = modifier2;
        RoundedCornerShape m130RoundedCornerShapea9UjIt4$default22222 = RoundedCornerShapeKt.m130RoundedCornerShapea9UjIt4$default(f32222, f32222, 0.0f, 0.0f, 12);
        long j22222 = theme22222.background;
        float f222222 = 0;
        composerImpl.startReplaceGroup(-1205607162);
        if (z8) {
        }
        composerImpl.end(z12);
        final SheetDetents sheetDetents522222 = sheetDetents2;
        final String str1322222 = str6;
        final String str1422222 = str7;
        final String str1522222 = str5;
        final Function2 function2822222 = function24;
        final Function2 function2922222 = function23;
        final ComposableLambdaImpl composableLambdaImpl422222 = rememberComposableLambda;
        final ComposableLambdaImpl composableLambdaImpl522222 = composableLambdaImpl2;
        boolean z2222222 = z9;
        ModalBottomSheetKt.m213ModalBottomSheetdYc4hso(onDismissRequest, composed22222, rememberModalBottomSheetState22222, 0.0f, m130RoundedCornerShapea9UjIt4$default22222, j22222, theme22222.textPrimary, f222222, 0L, composableLambdaImpl3, null, new ModalBottomSheetProperties(z9), ThreadMap_jvmKt.rememberComposableLambda(-1970095362, new Function3() { // from class: com.sonora.player.ui.common.SheetsKt$ThemedSheet$2
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                ColumnScopeInstance ModalBottomSheet = (ColumnScopeInstance) obj3;
                ComposerImpl composerImpl2 = (ComposerImpl) obj4;
                int intValue = ((Number) obj5).intValue();
                Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
                if ((intValue & 17) == 16 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    ProvidedValue[] providedValueArr = {SonoraThemeKt.LocalDismiss.defaultProvidedValue$runtime_release(Function0.this), SonoraThemeKt.LocalBackAction.defaultProvidedValue$runtime_release(null), SonoraThemeKt.LocalMiniPlayerClearance.defaultProvidedValue$runtime_release(new Dp(0)), ContentColorKt.LocalContentColor.defaultProvidedValue$runtime_release(new Color(theme22222.textPrimary))};
                    final ComposableLambdaImpl composableLambdaImpl6 = composableLambdaImpl;
                    final SheetDetents sheetDetents6 = sheetDetents522222;
                    final String str16 = str1322222;
                    final String str17 = str1422222;
                    final String str18 = str1522222;
                    final Function2 function210 = function2822222;
                    final Function2 function211 = function2922222;
                    final ComposableLambdaImpl composableLambdaImpl7 = composableLambdaImpl422222;
                    final ComposableLambdaImpl composableLambdaImpl8 = composableLambdaImpl522222;
                    AnchoredGroupPath.CompositionLocalProvider(providedValueArr, ThreadMap_jvmKt.rememberComposableLambda(288923582, new Function2() { // from class: com.sonora.player.ui.common.SheetsKt$ThemedSheet$2.1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj6, Object obj7) {
                            Modifier fillMaxHeight;
                            ComposerImpl composerImpl3 = (ComposerImpl) obj6;
                            if ((((Number) obj7).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                                composerImpl3.skipToGroupEnd();
                            } else {
                                int ordinal = SheetDetents.this.ordinal();
                                if (ordinal == 0 || ordinal == 1) {
                                    fillMaxHeight = SizeKt.fillMaxHeight(SizeKt.FillWholeMaxWidth, 1.0f);
                                } else if (ordinal == 2) {
                                    fillMaxHeight = SizeKt.fillMaxHeight(SizeKt.FillWholeMaxWidth, 0.5f);
                                } else {
                                    if (ordinal != 3) {
                                        throw new HttpException();
                                    }
                                    fillMaxHeight = SizeKt.FillWholeMaxWidth;
                                }
                                ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl3, 0);
                                int i18 = composerImpl3.compoundKeyHash;
                                PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl3.currentCompositionLocalScope();
                                Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl3, fillMaxHeight);
                                ComposeUiNode.Companion.getClass();
                                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                                composerImpl3.startReusableNode();
                                if (composerImpl3.inserting) {
                                    composerImpl3.createNode(layoutNode$Companion$Constructor$1);
                                } else {
                                    composerImpl3.useNode();
                                }
                                AnchoredGroupPath.m237setimpl(composerImpl3, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                if (composerImpl3.inserting || !Intrinsics.areEqual(composerImpl3.rememberedValue(), Integer.valueOf(i18))) {
                                    Scale$$ExternalSyntheticOutline0.m(i18, composerImpl3, i18, composeUiNode$Companion$SetModifier$1);
                                }
                                AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier, ComposeUiNode.Companion.SetModifier);
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                String str19 = str16;
                                Function2 function212 = function210;
                                Function2 function213 = function211;
                                boolean z23 = (str19 == null && str17 == null && str18 == null && function212 == null && function213 == null) ? false : true;
                                composerImpl3.startReplaceGroup(-1386551755);
                                if (z23) {
                                    if (function212 == null) {
                                        function212 = composableLambdaImpl7;
                                    }
                                    Collections.SheetTitleBar(str19, null, function212, function213 == null ? composableLambdaImpl8 : function213, composerImpl3, 0);
                                }
                                composerImpl3.end(false);
                                composableLambdaImpl6.invoke((Object) columnScopeInstance, (Object) composerImpl3, (Object) 6);
                                composerImpl3.end(true);
                            }
                            return Unit.INSTANCE;
                        }
                    }, composerImpl2), composerImpl2, 56);
                }
                return Unit.INSTANCE;
            }
        }, composerImpl), composerImpl, i1722222 | 12582912, 384, 1288);
        sheetDetents3 = sheetDetents2;
        str8 = str6;
        str9 = str5;
        z13 = z6;
        z14 = z7;
        function05 = function04;
        function25 = function24;
        function26 = function23;
        z15 = z8;
        z16 = z2122222;
        z17 = z2222222;
        function06 = function03;
        str10 = str7;
        modifier3 = modifier422222;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void TrackInfoSheet(Track track, Function0 onDismiss, ComposerImpl composerImpl, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        composerImpl.startRestartGroup(-376779227);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(track) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(onDismiss) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            MathHelpersKt.TrackInfoSheetContent(track, onDismiss, composerImpl, i2 & 126);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new PlayerEntryKt$$ExternalSyntheticLambda3(track, onDismiss, i, 0);
        }
    }

    public static final void TrackNumberRow(TagEditorModel tagEditorModel, ComposerImpl composerImpl, int i) {
        int i2;
        ComposerImpl composerImpl2;
        composerImpl.startRestartGroup(-1224027665);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(tagEditorModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(SizeKt.m99heightInVpY3zN4$default(SizeKt.FillWholeMaxWidth, 44, 0.0f, 2), 16, 10);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
            int i3 = composerImpl.compoundKeyHash;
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
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i3))) {
                Scale$$ExternalSyntheticOutline0.m(i3, composerImpl, i3, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            TextKt.m227Text4IGK_g("Track", SizeKt.m107width3ABfNKs(104), theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(15, null, false, composerImpl, 6), composerImpl, 54, 3072, 57336);
            float f = 8;
            OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(f));
            composerImpl.startReplaceGroup(-1125452966);
            if (tagEditorModel.getShowsPerSongFields()) {
                NumberField(tagEditorModel, TagEditorField.trackNumber, "#", composerImpl, (i2 & 14) | 432);
                OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(f));
                TextKt.m227Text4IGK_g("of", null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(15, null, false, composerImpl, 6), composerImpl, 6, 3072, 57338);
                composerImpl2 = composerImpl;
                OffsetKt.Spacer(composerImpl2, SizeKt.m107width3ABfNKs(f));
            } else {
                composerImpl2 = composerImpl;
            }
            composerImpl2.end(false);
            NumberField(tagEditorModel, TagEditorField.trackTotal, "Total", composerImpl2, (i2 & 14) | 432);
            OffsetKt.Spacer(composerImpl2, rowScopeInstance.weight(companion, 1.0f, true));
            composerImpl2.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MainActivity$$ExternalSyntheticLambda1(i, 8, tagEditorModel);
        }
    }

    public static LibraryGrouping$Groups build(List tracks) {
        Intrinsics.checkNotNullParameter(tracks, "tracks");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = tracks.iterator();
        while (it.hasNext()) {
            Track track = (Track) it.next();
            String albumKey = track.getAlbumKey();
            LibraryGrouping$AlbumBucket libraryGrouping$AlbumBucket = (LibraryGrouping$AlbumBucket) linkedHashMap.get(albumKey);
            String str = track.id;
            if (libraryGrouping$AlbumBucket != null) {
                libraryGrouping$AlbumBucket.trackIds.add(str);
                libraryGrouping$AlbumBucket.totalDuration += track.duration;
                if (libraryGrouping$AlbumBucket.artworkKey == null) {
                    libraryGrouping$AlbumBucket.artworkKey = track.artworkKey;
                }
                if (libraryGrouping$AlbumBucket.year == null) {
                    libraryGrouping$AlbumBucket.year = track.year;
                }
                if (!libraryGrouping$AlbumBucket.isCompilation) {
                    if (!Intrinsics.areEqual(libraryGrouping$AlbumBucket.artist, track.getDisplayArtist())) {
                        libraryGrouping$AlbumBucket.isCompilation = true;
                    }
                }
            } else {
                LibraryGrouping$AlbumBucket libraryGrouping$AlbumBucket2 = new LibraryGrouping$AlbumBucket(albumKey, track.getDisplayAlbum(), track.getEffectiveAlbumArtist(), track.year, track.artworkKey, track.duration);
                libraryGrouping$AlbumBucket2.trackIds.add(str);
                linkedHashMap.put(albumKey, libraryGrouping$AlbumBucket2);
            }
        }
        Collection values = linkedHashMap.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        Collection collection = values;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10));
        for (Iterator it2 = collection.iterator(); it2.hasNext(); it2 = it2) {
            LibraryGrouping$AlbumBucket libraryGrouping$AlbumBucket3 = (LibraryGrouping$AlbumBucket) it2.next();
            String str2 = libraryGrouping$AlbumBucket3.artist;
            Locale locale = Locale.ROOT;
            String lowerCase = str2.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Integer num = libraryGrouping$AlbumBucket3.year;
            int intValue = num != null ? num.intValue() : 0;
            String str3 = libraryGrouping$AlbumBucket3.title;
            String lowerCase2 = str3.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            arrayList.add(new LibraryGrouping$albums$Sortable(lowerCase, intValue, lowerCase2, new AlbumGroup(libraryGrouping$AlbumBucket3.key, str3, libraryGrouping$AlbumBucket3.artist, libraryGrouping$AlbumBucket3.year, libraryGrouping$AlbumBucket3.artworkKey, libraryGrouping$AlbumBucket3.trackIds, libraryGrouping$AlbumBucket3.totalDuration, libraryGrouping$AlbumBucket3.isCompilation)));
        }
        List sortedWith = CollectionsKt.sortedWith(arrayList, new DriveNameOrder(5, new DriveNameOrder(4, new ZipFilesKt$buildIndex$$inlined$sortedBy$1(4))));
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sortedWith, 10));
        Iterator it3 = sortedWith.iterator();
        while (it3.hasNext()) {
            arrayList2.add(((LibraryGrouping$albums$Sortable) it3.next()).group);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator it4 = tracks.iterator();
        while (it4.hasNext()) {
            Track track2 = (Track) it4.next();
            String effectiveAlbumArtist = track2.getEffectiveAlbumArtist();
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = effectiveAlbumArtist.toLowerCase(locale2);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            Object obj = linkedHashMap2.get(lowerCase3);
            if (obj == null) {
                obj = new LibraryGrouping$ArtistBucket(effectiveAlbumArtist);
                linkedHashMap2.put(lowerCase3, obj);
            }
            LibraryGrouping$ArtistBucket libraryGrouping$ArtistBucket = (LibraryGrouping$ArtistBucket) obj;
            libraryGrouping$ArtistBucket.ids.add(track2.id);
            HashSet hashSet = libraryGrouping$ArtistBucket.albums;
            String lowerCase4 = track2.getDisplayAlbum().toLowerCase(locale2);
            Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
            hashSet.add(lowerCase4);
            if (libraryGrouping$ArtistBucket.art == null) {
                libraryGrouping$ArtistBucket.art = track2.artworkKey;
            }
        }
        Set entrySet = linkedHashMap2.entrySet();
        Intrinsics.checkNotNullExpressionValue(entrySet, "<get-entries>(...)");
        List<Map.Entry> sortedWith2 = CollectionsKt.sortedWith(entrySet, new ZipFilesKt$buildIndex$$inlined$sortedBy$1(5));
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sortedWith2, 10));
        for (Map.Entry entry : sortedWith2) {
            Intrinsics.checkNotNull(entry);
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
            LibraryGrouping$ArtistBucket libraryGrouping$ArtistBucket2 = (LibraryGrouping$ArtistBucket) value;
            arrayList3.add(new ArtistGroup((String) key, libraryGrouping$ArtistBucket2.name, libraryGrouping$ArtistBucket2.albums.size(), libraryGrouping$ArtistBucket2.ids, libraryGrouping$ArtistBucket2.art));
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        Iterator it5 = tracks.iterator();
        while (it5.hasNext()) {
            Track track3 = (Track) it5.next();
            String str4 = track3.genre;
            if (str4.length() == 0) {
                str4 = "Unknown Genre";
            }
            String lowerCase5 = str4.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
            Object obj2 = linkedHashMap3.get(lowerCase5);
            if (obj2 == null) {
                obj2 = new LibraryGrouping$GenreBucket(str4);
                linkedHashMap3.put(lowerCase5, obj2);
            }
            LibraryGrouping$GenreBucket libraryGrouping$GenreBucket = (LibraryGrouping$GenreBucket) obj2;
            libraryGrouping$GenreBucket.ids.add(track3.id);
            if (libraryGrouping$GenreBucket.art == null) {
                libraryGrouping$GenreBucket.art = track3.artworkKey;
            }
        }
        Set entrySet2 = linkedHashMap3.entrySet();
        Intrinsics.checkNotNullExpressionValue(entrySet2, "<get-entries>(...)");
        List<Map.Entry> sortedWith3 = CollectionsKt.sortedWith(entrySet2, new ZipFilesKt$buildIndex$$inlined$sortedBy$1(7));
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sortedWith3, 10));
        for (Map.Entry entry2 : sortedWith3) {
            Intrinsics.checkNotNull(entry2);
            Object key2 = entry2.getKey();
            Intrinsics.checkNotNullExpressionValue(key2, "component1(...)");
            Object value2 = entry2.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "component2(...)");
            LibraryGrouping$GenreBucket libraryGrouping$GenreBucket2 = (LibraryGrouping$GenreBucket) value2;
            arrayList4.add(new GenreGroup((String) key2, libraryGrouping$GenreBucket2.name, libraryGrouping$GenreBucket2.art, libraryGrouping$GenreBucket2.ids));
        }
        return new LibraryGrouping$Groups(arrayList2, arrayList3, arrayList4);
    }

    public static long coerceAtLeast(long j, long j2) {
        return j < j2 ? j2 : j;
    }

    public static long coerceAtMost(long j, long j2) {
        return j > j2 ? j2 : j;
    }

    public static int coerceIn(int i, int i2, int i3) {
        if (i2 <= i3) {
            return i < i2 ? i2 : i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static String encode(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        StringBuilder sb = new StringBuilder(text.length());
        byte[] bytes = text.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        for (byte b : bytes) {
            int i = b & 255;
            if (i < 128) {
                char c = (char) i;
                if (StringsKt.indexOf$default((CharSequence) "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-._~", c, 0, false, 6) >= 0) {
                    sb.append(c);
                }
            }
            sb.append('%');
            sb.append("0123456789ABCDEF".charAt(i >> 4));
            sb.append("0123456789ABCDEF".charAt(b & 15));
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    public static FolderNode ensureNode(String str, String str2, HashMap hashMap) {
        FolderNode folderNode = (FolderNode) hashMap.get(str);
        if (folderNode != null) {
            return folderNode;
        }
        String deletingLastPathComponent = PathTextKt.deletingLastPathComponent(str);
        if (deletingLastPathComponent.equals("/")) {
            deletingLastPathComponent = "";
        }
        FolderNode ensureNode = deletingLastPathComponent.equals(str) ? (FolderNode) MapsKt__MapsKt.getValue("", hashMap) : ensureNode(deletingLastPathComponent, str2, hashMap);
        FolderNode folderNode2 = new FolderNode(ErrorCode$EnumUnboxingLocalUtility.m(str2, "/", str), PathTextKt.lastPathComponent(str), str2, str);
        ensureNode.children.add(folderNode2);
        hashMap.put(str, folderNode2);
        return folderNode2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Handshake get(SSLSession sSLSession) {
        List list;
        Certificate[] localCertificates;
        Certificate[] peerCertificates;
        List list2 = EmptyList.INSTANCE;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        }
        if (cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") ? true : cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
            throw new IOException("cipherSuite == ".concat(cipherSuite));
        }
        CipherSuite forJavaName = CipherSuite.Companion.forJavaName(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            throw new IllegalStateException("tlsVersion == null");
        }
        if ("NONE".equals(protocol)) {
            throw new IOException("tlsVersion == NONE");
        }
        TlsVersion forJavaName2 = zaa.forJavaName(protocol);
        try {
            peerCertificates = sSLSession.getPeerCertificates();
        } catch (SSLPeerUnverifiedException unused) {
        }
        if (peerCertificates != null) {
            list = Util.immutableListOf(Arrays.copyOf(peerCertificates, peerCertificates.length));
            localCertificates = sSLSession.getLocalCertificates();
            if (localCertificates != null) {
                list2 = Util.immutableListOf(Arrays.copyOf(localCertificates, localCertificates.length));
            }
            return new Handshake(forJavaName2, forJavaName, list2, new Handshake$peerCertificates$2(18, list));
        }
        list = list2;
        localCertificates = sSLSession.getLocalCertificates();
        if (localCertificates != null) {
        }
        return new Handshake(forJavaName2, forJavaName, list2, new Handshake$peerCertificates$2(18, list));
    }

    public static final KSerializer getNullable(KSerializer kSerializer) {
        Intrinsics.checkNotNullParameter(kSerializer, "<this>");
        return kSerializer.getDescriptor().isNullable() ? kSerializer : new NullableSerializer(kSerializer);
    }

    public static boolean isWearableWithoutPlayStore(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (zze == null) {
            zze = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        zze.booleanValue();
        if (zzf == null) {
            zzf = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return zzf.booleanValue() && Build.VERSION.SDK_INT >= 30;
    }

    public static String lenientFormat(String str, Object... objArr) {
        int indexOf;
        String str2;
        int i = 0;
        for (int i2 = 0; i2 < objArr.length; i2++) {
            Object obj = objArr[i2];
            if (obj == null) {
                str2 = "null";
            } else {
                try {
                    str2 = obj.toString();
                } catch (Exception e) {
                    String str3 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for " + str3, (Throwable) e);
                    str2 = "<" + str3 + " threw " + e.getClass().getName() + ">";
                }
            }
            objArr[i2] = str2;
        }
        StringBuilder sb = new StringBuilder((objArr.length * 16) + str.length());
        int i3 = 0;
        while (i < objArr.length && (indexOf = str.indexOf("%s", i3)) != -1) {
            sb.append((CharSequence) str, i3, indexOf);
            sb.append(objArr[i]);
            i3 = indexOf + 2;
            i++;
        }
        sb.append((CharSequence) str, i3, str.length());
        if (i < objArr.length) {
            sb.append(" [");
            sb.append(objArr[i]);
            for (int i4 = i + 1; i4 < objArr.length; i4++) {
                sb.append(", ");
                sb.append(objArr[i4]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static float lerp(float f, float f2, float f3) {
        return Scale$$ExternalSyntheticOutline0.m(f2, f, f3, f);
    }

    public static ClosedDoubleRange rangeTo() {
        return new ClosedDoubleRange(0.0d, 1.0d);
    }

    public static List search(int i, String query, List tracks) {
        Intrinsics.checkNotNullParameter(tracks, "tracks");
        Intrinsics.checkNotNullParameter(query, "query");
        String lowerCase = PathTextKt.trimSpaces(query).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        List split$default = StringsKt.split$default(lowerCase, new char[]{' '});
        ArrayList arrayList = new ArrayList();
        for (Object obj : split$default) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = tracks.iterator();
        while (it.hasNext()) {
            Track track = (Track) it.next();
            Intrinsics.checkNotNullParameter(track, "track");
            String displayTitle = track.getDisplayTitle();
            Locale locale = Locale.ROOT;
            String lowerCase2 = displayTitle.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            String lowerCase3 = track.getDisplayArtist().toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            String lowerCase4 = track.getDisplayAlbum().toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
            String lowerCase5 = track.genre.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
            String lowerCase6 = track.getFileName().toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase6, "toLowerCase(...)");
            String[] strArr = {lowerCase2, lowerCase3, lowerCase4, lowerCase5, lowerCase6};
            Iterator it2 = arrayList.iterator();
            int i2 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                String str = (String) it2.next();
                int i3 = 0;
                for (int i4 = 0; i4 < 5; i4++) {
                    String str2 = strArr[i4];
                    int i5 = Intrinsics.areEqual(str2, str) ? 100 - (i4 * 5) : StringsKt__StringsJVMKt.startsWith(str2, str, false) ? 70 - (i4 * 5) : StringsKt.contains(str2, str, false) ? 40 - (i4 * 5) : 0;
                    if (i5 > i3) {
                        i3 = i5;
                    }
                }
                if (i3 == 0) {
                    i2 = 0;
                    break;
                }
                i2 += i3;
            }
            if (i2 > 0) {
                arrayList2.add(new Pair(track, Integer.valueOf(i2)));
            }
        }
        if (arrayList2.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList2, new ZipFilesKt$buildIndex$$inlined$sortedBy$1(8));
        }
        List take = CollectionsKt.take(arrayList2, Math.max(0, i));
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(take, 10));
        Iterator it3 = take.iterator();
        while (it3.hasNext()) {
            arrayList3.add((Track) ((Pair) it3.next()).first);
        }
        return arrayList3;
    }

    public static Set setOf(Object obj) {
        Set singleton = java.util.Collections.singleton(obj);
        Intrinsics.checkNotNullExpressionValue(singleton, "singleton(...)");
        return singleton;
    }

    public static IntProgression step(IntRange intRange, int i) {
        Intrinsics.checkNotNullParameter(intRange, "<this>");
        boolean z = i > 0;
        Integer valueOf = Integer.valueOf(i);
        if (z) {
            if (intRange.step <= 0) {
                i = -i;
            }
            return new IntProgression(intRange.first, intRange.last, i);
        }
        throw new IllegalArgumentException("Step must be positive, was: " + valueOf + '.');
    }

    public static final List toImmutableList(ArrayList arrayList) {
        int size = arrayList.size();
        return size != 0 ? size != 1 ? java.util.Collections.unmodifiableList(new ArrayList(arrayList)) : java.util.Collections.singletonList(CollectionsKt.first((List) arrayList)) : EmptyList.INSTANCE;
    }

    public static final Map toImmutableMap(Map map) {
        int size = map.size();
        if (size == 0) {
            return EmptyMap.INSTANCE;
        }
        if (size != 1) {
            return java.util.Collections.unmodifiableMap(new LinkedHashMap(map));
        }
        Map.Entry entry = (Map.Entry) CollectionsKt.first(map.entrySet());
        return java.util.Collections.singletonMap(entry.getKey(), entry.getValue());
    }

    public static IntRange until(int i, int i2) {
        if (i2 > Integer.MIN_VALUE) {
            return new IntRange(i, i2 - 1, 1);
        }
        IntRange intRange = IntRange.EMPTY;
        return IntRange.EMPTY;
    }

    public abstract List clean(String str, List list);

    public static float coerceAtLeast(float f, float f2) {
        return f < f2 ? f2 : f;
    }

    public static float coerceAtMost(float f, float f2) {
        return f > f2 ? f2 : f;
    }

    public static long coerceIn(long j, long j2, long j3) {
        if (j2 <= j3) {
            return j < j2 ? j2 : j > j3 ? j3 : j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j3 + " is less than minimum " + j2 + '.');
    }

    public static float coerceIn(float f, float f2, float f3) {
        if (f2 <= f3) {
            return f < f2 ? f2 : f > f3 ? f3 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f3 + " is less than minimum " + f2 + '.');
    }

    public static double coerceIn(double d, double d2, double d3) {
        if (d2 <= d3) {
            return d < d2 ? d2 : d > d3 ? d3 : d;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d3 + " is less than minimum " + d2 + '.');
    }
}
