package kotlin.io;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.AspectRatioElement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.MenuDefaults;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.window.DialogProperties;
import androidx.media3.extractor.ts.TsUtil;
import androidx.tracing.Trace;
import coil.ImageLoaders;
import coil.disk.DiskLruCache$$ExternalSyntheticLambda0;
import coil.network.HttpException;
import coil.size.Dimension;
import coil.util.Collections;
import coil.util.Contexts;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.App$$ExternalSyntheticLambda3;
import com.sonora.player.MainActivityKt$$ExternalSyntheticLambda0;
import com.sonora.player.audio.QueueModel$$ExternalSyntheticLambda2;
import com.sonora.player.drive.DriveAPI;
import com.sonora.player.drive.DriveError;
import com.sonora.player.drive.ErrorEnvelope;
import com.sonora.player.tags.online.CoverCandidate;
import com.sonora.player.ui.browse.ComposableSingletons$FileDeletionKt;
import com.sonora.player.ui.browse.FileDeletion;
import com.sonora.player.ui.common.ComponentsKt$$ExternalSyntheticLambda2;
import com.sonora.player.ui.common.ComposableSingletons$MenusKt;
import com.sonora.player.ui.common.ControlsKt$$ExternalSyntheticLambda8;
import com.sonora.player.ui.common.DialogsKt;
import com.sonora.player.ui.common.DialogsKt$$ExternalSyntheticLambda14;
import com.sonora.player.ui.common.DialogsKt$ThemedAlert$2;
import com.sonora.player.ui.common.ListsKt$$ExternalSyntheticLambda14;
import com.sonora.player.ui.common.ListsKt$ChoiceDialog$2;
import com.sonora.player.ui.common.ListsKt$ChoiceDialog$3;
import com.sonora.player.ui.common.MenuBuilder;
import com.sonora.player.ui.common.MenuDivider;
import com.sonora.player.ui.common.MenuEntry;
import com.sonora.player.ui.common.MenuItem;
import com.sonora.player.ui.common.MenuSection;
import com.sonora.player.ui.common.MenuSubmenu;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda10;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda2;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda3;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda4;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda6;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda8;
import com.sonora.player.ui.common.MenusKt$MenuEntries$1$1;
import com.sonora.player.ui.common.MenusKt$PressableBox$pressable$4$1;
import com.sonora.player.ui.common.MenusKt$ThemedMenu$1;
import com.sonora.player.ui.common.PressAnchor;
import com.sonora.player.ui.common.SonoraThemeKt;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.dsp.EqualizerViewKt$BandDetail$2;
import com.sonora.player.ui.tags.AutoTagViewKt$$ExternalSyntheticLambda1;
import com.sonora.player.ui.tags.AutoTagViewKt$$ExternalSyntheticLambda2;
import com.sonora.player.ui.tags.CoverPickerModel;
import com.sonora.player.ui.tags.CoverPickerViewKt$CoverPickerView$1$1;
import java.io.Closeable;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.internal.ContextScope;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import okio.Okio;

/* loaded from: classes.dex */
public abstract class CloseableKt {
    public static final void CoverPickerView(String artist, String album, String fallbackTerm, Function1 onPick, Function0 onDismiss, ComposerImpl composerImpl, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(artist, "artist");
        Intrinsics.checkNotNullParameter(album, "album");
        Intrinsics.checkNotNullParameter(fallbackTerm, "fallbackTerm");
        Intrinsics.checkNotNullParameter(onPick, "onPick");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        composerImpl.startRestartGroup(1599392113);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(artist) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(album) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(fallbackTerm) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changedInstance(onPick) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImpl.changedInstance(onDismiss) ? 16384 : 8192;
        }
        int i3 = i2;
        if ((i3 & 9363) == 9362 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            composerImpl.startReplaceGroup(-803037007);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (rememberedValue == obj) {
                rememberedValue = new CoverPickerModel(artist, album, fallbackTerm);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            CoverPickerModel coverPickerModel = (CoverPickerModel) rememberedValue;
            composerImpl.end(false);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (rememberedValue2 == obj) {
                rememberedValue2 = Transition$$ExternalSyntheticOutline0.m(AnchoredGroupPath.createCompositionCoroutineScope(composerImpl), composerImpl);
            }
            ContextScope contextScope = ((CompositionScopedCoroutineScopeCanceller) rememberedValue2).coroutineScope;
            Unit unit = Unit.INSTANCE;
            composerImpl.startReplaceGroup(-803030721);
            boolean changedInstance = composerImpl.changedInstance(coverPickerModel) | composerImpl.changedInstance(contextScope);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue3 == obj) {
                rememberedValue3 = new CoverPickerViewKt$CoverPickerView$1$1(coverPickerModel, contextScope, null);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            composerImpl.end(false);
            AnchoredGroupPath.LaunchedEffect(composerImpl, unit, (Function2) rememberedValue3);
            Collections.ThemedSheet(onDismiss, null, null, false, "Choose a Cover", null, null, null, false, false, null, ThreadMap_jvmKt.rememberComposableLambda(-237275566, new MenusKt$MenuEntries$1$1(8, coverPickerModel), composerImpl), null, false, false, ThreadMap_jvmKt.rememberComposableLambda(-841832866, new EqualizerViewKt$BandDetail$2(coverPickerModel, album, fallbackTerm, artist, contextScope, onPick), composerImpl), composerImpl, ((i3 >> 12) & 14) | 24576, 196656, 30702);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new ComponentsKt$$ExternalSyntheticLambda2(artist, album, fallbackTerm, onPick, onDismiss, i);
        }
    }

    public static final void CoverTile(CoverCandidate coverCandidate, boolean z, boolean z2, Function0 function0, ComposerImpl composerImpl, int i) {
        Modifier then;
        String str;
        long Color;
        composerImpl.startRestartGroup(-1195558010);
        int i2 = (i & 6) == 0 ? (composerImpl.changed(coverCandidate) ? 4 : 2) | i : i;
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
            FillElement fillElement = SizeKt.FillWholeMaxWidth;
            float f = 10;
            Modifier m38clickableXHw0xAI$default = ImageKt.m38clickableXHw0xAI$default(ClipKt.clip(fillElement, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(f)), z2, null, new Role(0), function0, 2);
            Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
            float f2 = 4;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(f2), Alignment.Companion.Start, composerImpl, 6);
            int i3 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m38clickableXHw0xAI$default);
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
            then = fillElement.then(new AspectRatioElement(false));
            Modifier clip = ClipKt.clip(then, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(f));
            BiasAlignment biasAlignment = Alignment.Companion.Center;
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
            int i4 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, clip);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$12);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i4))) {
                Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$13);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, composeUiNode$Companion$SetModifier$14);
            FillElement fillElement2 = SizeKt.FillWholeMaxSize;
            Okio.m760RemoteImagejIwJxvA(26, 0.12f, 224688, 0, composerImpl, fillElement2, coverCandidate.thumbnailURL, "photo", true);
            composerImpl.startReplaceGroup(-1972306450);
            if (z) {
                Color = ColorKt.Color(Color.m319getRedimpl(r3), Color.m318getGreenimpl(r3), Color.m316getBlueimpl(r3), 0.35f, Color.m317getColorSpaceimpl(Color.Black));
                Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(fillElement2, Color, ColorKt.RectangleShape);
                MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                int i5 = composerImpl.compoundKeyHash;
                PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
                Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl, m34backgroundbw27NRU);
                composerImpl.startReusableNode();
                if (composerImpl.inserting) {
                    composerImpl.createNode(layoutNode$Companion$Constructor$1);
                } else {
                    composerImpl.useNode();
                }
                AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
                AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$12);
                if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i5))) {
                    Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$13);
                }
                AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier3, composeUiNode$Companion$SetModifier$14);
                DurationKt.m735ThemedSpinnerFNF3uiM(null, false, Color.White, composerImpl, 384, 3);
                composerImpl.end(true);
            }
            composerImpl.end(false);
            composerImpl.end(true);
            String str2 = coverCandidate.album;
            if (str2.length() == 0) {
                str2 = "Untitled";
            }
            TextKt.m227Text4IGK_g(str2, null, theme.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(12, FontWeight.SemiBold, false, composerImpl, 4), composerImpl, 0, 3120, 55290);
            String artist = coverCandidate.artist;
            Intrinsics.checkNotNullParameter(artist, "artist");
            Integer num = coverCandidate.year;
            if (num == null || (str = num.toString()) == null) {
                str = "";
            }
            List listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{artist, str});
            ArrayList arrayList = new ArrayList();
            for (Object obj : listOf) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            TextKt.m227Text4IGK_g(CollectionsKt.joinToString$default(arrayList, " · ", null, null, null, 62), null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(11, null, false, composerImpl, 6), composerImpl, 0, 3120, 55290);
            Arrangement$End$1 arrangement$End$12 = Arrangement.Start;
            Arrangement.SpacedAligned spacedAligned = new Arrangement.SpacedAligned(f2);
            BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(spacedAligned, vertical, composerImpl, 54);
            int i6 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope4 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier4 = Actual_jvmKt.materializeModifier(composerImpl, companion);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$12);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope4, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i6))) {
                Scale$$ExternalSyntheticOutline0.m(i6, composerImpl, i6, composeUiNode$Companion$SetModifier$15);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier4, ComposeUiNode.Companion.SetModifier);
            DurationKt.SourceBadge(coverCandidate.source, false, null, composerImpl, 0, 6);
            TextKt.m227Text4IGK_g(coverCandidate.sizeNote, null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(9, null, false, composerImpl, 6), composerImpl, 0, 3072, 57338);
            composerImpl.end(true);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new AutoTagViewKt$$ExternalSyntheticLambda1(coverCandidate, z, z2, function0, i, 1);
        }
    }

    public static final void DeleteFilesDialog(String title, String str, final String confirmLabel, final boolean z, final Function1 onConfirm, final Function0 onDismissRequest, ComposerImpl composerImpl, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(confirmLabel, "confirmLabel");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        Intrinsics.checkNotNullParameter(onDismissRequest, "onDismissRequest");
        composerImpl.startRestartGroup(-547913110);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(title) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(confirmLabel) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changed(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImpl.changedInstance(onConfirm) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImpl.changedInstance(onDismissRequest) ? 131072 : 65536;
        }
        int i3 = i2;
        if ((i3 & 74899) == 74898 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            final Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            composerImpl.startReplaceGroup(-1974436044);
            Object rememberedValue = composerImpl.rememberedValue();
            if (rememberedValue == Composer$Companion.Empty) {
                rememberedValue = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, NeverEqualPolicy.INSTANCE$3);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            composerImpl.end(false);
            DividerKt.m206AlertDialogOix01E0(onDismissRequest, ThreadMap_jvmKt.rememberComposableLambda(-1533792590, new Function2() { // from class: com.sonora.player.ui.browse.FileDeletionKt$DeleteFilesDialog$1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ComposerImpl composerImpl2 = (ComposerImpl) obj;
                    if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    } else {
                        composerImpl2.startReplaceGroup(2117319831);
                        Function0 function0 = onDismissRequest;
                        boolean changed = composerImpl2.changed(function0);
                        Function1 function1 = onConfirm;
                        boolean changed2 = changed | composerImpl2.changed(function1);
                        boolean z2 = z;
                        boolean changed3 = changed2 | composerImpl2.changed(z2);
                        Object rememberedValue2 = composerImpl2.rememberedValue();
                        if (changed3 || rememberedValue2 == Composer$Companion.Empty) {
                            rememberedValue2 = new DialogsKt$$ExternalSyntheticLambda14(function0, function1, z2, mutableState);
                            composerImpl2.updateRememberedValue(rememberedValue2);
                        }
                        composerImpl2.end(false);
                        long destructive = Contexts.getDestructive(theme);
                        DurationKt.m738ToolbarTextButtonV9fs2A(confirmLabel, (Function0) rememberedValue2, null, false, false, destructive, composerImpl2, 0, 28);
                    }
                    return Unit.INSTANCE;
                }
            }, composerImpl), null, ThreadMap_jvmKt.rememberComposableLambda(397333044, new ListsKt$ChoiceDialog$2(onDismissRequest, 2), composerImpl), null, ThreadMap_jvmKt.rememberComposableLambda(-1966508618, new ListsKt$ChoiceDialog$3(title, 1), composerImpl), ThreadMap_jvmKt.rememberComposableLambda(-1000945801, new DialogsKt$ThemedAlert$2(str, z, mutableState, theme, 2), composerImpl), RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(20), theme.surfaceElevated, 0L, theme.textPrimary, theme.textSecondary, 0, null, composerImpl, ((i3 >> 15) & 14) | 1772592, 384, 8724);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new ControlsKt$$ExternalSyntheticLambda8(title, str, confirmLabel, z, onConfirm, onDismissRequest, i);
        }
    }

    public static final void FileDeletionHost(int i, ComposerImpl composerImpl) {
        NeverEqualPolicy neverEqualPolicy;
        boolean z;
        ComposerImpl composerImpl2;
        composerImpl.startRestartGroup(1439710794);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            final FileDeletion.Progress progress = (FileDeletion.Progress) FileDeletion.running$delegate.getValue();
            composerImpl.startReplaceGroup(294656287);
            NeverEqualPolicy neverEqualPolicy2 = Composer$Companion.Empty;
            if (progress == null || progress.total < 5) {
                neverEqualPolicy = neverEqualPolicy2;
                z = false;
                composerImpl2 = composerImpl;
            } else {
                composerImpl.startReplaceGroup(294658422);
                Object rememberedValue = composerImpl.rememberedValue();
                if (rememberedValue == neverEqualPolicy2) {
                    rememberedValue = new App$$ExternalSyntheticLambda3(24);
                    composerImpl.updateRememberedValue(rememberedValue);
                }
                Function0 function0 = (Function0) rememberedValue;
                composerImpl.end(false);
                ComposableLambdaImpl composableLambdaImpl = ComposableSingletons$FileDeletionKt.f17lambda1;
                final int i2 = 0;
                ComposableLambdaImpl rememberComposableLambda = ThreadMap_jvmKt.rememberComposableLambda(-1769085671, new Function2() { // from class: com.sonora.player.ui.browse.FileDeletionKt$FileDeletionHost$2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit unit = Unit.INSTANCE;
                        FileDeletion.Progress progress2 = progress;
                        switch (i2) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                ComposerImpl composerImpl3 = (ComposerImpl) obj;
                                if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl3.getSkipping()) {
                                    TextKt.m227Text4IGK_g(progress2.title, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(18, FontWeight.SemiBold, false, composerImpl3, 4), composerImpl3, 0, 0, 65534);
                                    break;
                                } else {
                                    composerImpl3.skipToGroupEnd();
                                    break;
                                }
                            default:
                                ComposerImpl composerImpl4 = (ComposerImpl) obj;
                                if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl4.getSkipping()) {
                                    Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
                                    Arrangement.SpacedAligned spacedAligned = new Arrangement.SpacedAligned(10);
                                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(spacedAligned, Alignment.Companion.Start, composerImpl4, 6);
                                    int i3 = composerImpl4.compoundKeyHash;
                                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl4.currentCompositionLocalScope();
                                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl4, companion);
                                    ComposeUiNode.Companion.getClass();
                                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                                    composerImpl4.startReusableNode();
                                    if (composerImpl4.inserting) {
                                        composerImpl4.createNode(layoutNode$Companion$Constructor$1);
                                    } else {
                                        composerImpl4.useNode();
                                    }
                                    AnchoredGroupPath.m237setimpl(composerImpl4, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                    AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                    if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl4.rememberedValue(), Integer.valueOf(i3))) {
                                        Scale$$ExternalSyntheticOutline0.m(i3, composerImpl4, i3, composeUiNode$Companion$SetModifier$1);
                                    }
                                    AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier, ComposeUiNode.Companion.SetModifier);
                                    int i4 = progress2.done;
                                    int i5 = progress2.total;
                                    TextKt.m227Text4IGK_g("Deleting " + Math.min(i4 + 1, i5) + " of " + i5 + "…", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(14, null, false, composerImpl4, 6), composerImpl4, 0, 0, 65534);
                                    double d = (double) i4;
                                    if (i5 < 1) {
                                        i5 = 1;
                                    }
                                    DurationKt.m733ThemedProgressBarEfRbmQ0(d / i5, null, 0.0f, 0L, composerImpl4, 0);
                                    composerImpl4.end(true);
                                    break;
                                } else {
                                    composerImpl4.skipToGroupEnd();
                                    break;
                                }
                                break;
                        }
                        return unit;
                    }
                }, composerImpl);
                final int i3 = 1;
                DialogProperties dialogProperties = new DialogProperties(4, false, false);
                neverEqualPolicy = neverEqualPolicy2;
                DividerKt.m206AlertDialogOix01E0(function0, composableLambdaImpl, null, null, null, rememberComposableLambda, ThreadMap_jvmKt.rememberComposableLambda(1539298936, new Function2() { // from class: com.sonora.player.ui.browse.FileDeletionKt$FileDeletionHost$2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit unit = Unit.INSTANCE;
                        FileDeletion.Progress progress2 = progress;
                        switch (i3) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                ComposerImpl composerImpl3 = (ComposerImpl) obj;
                                if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl3.getSkipping()) {
                                    TextKt.m227Text4IGK_g(progress2.title, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(18, FontWeight.SemiBold, false, composerImpl3, 4), composerImpl3, 0, 0, 65534);
                                    break;
                                } else {
                                    composerImpl3.skipToGroupEnd();
                                    break;
                                }
                            default:
                                ComposerImpl composerImpl4 = (ComposerImpl) obj;
                                if ((((Number) obj2).intValue() & 3) != 2 || !composerImpl4.getSkipping()) {
                                    Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
                                    Arrangement.SpacedAligned spacedAligned = new Arrangement.SpacedAligned(10);
                                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(spacedAligned, Alignment.Companion.Start, composerImpl4, 6);
                                    int i32 = composerImpl4.compoundKeyHash;
                                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl4.currentCompositionLocalScope();
                                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl4, companion);
                                    ComposeUiNode.Companion.getClass();
                                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                                    composerImpl4.startReusableNode();
                                    if (composerImpl4.inserting) {
                                        composerImpl4.createNode(layoutNode$Companion$Constructor$1);
                                    } else {
                                        composerImpl4.useNode();
                                    }
                                    AnchoredGroupPath.m237setimpl(composerImpl4, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                    AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                    if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl4.rememberedValue(), Integer.valueOf(i32))) {
                                        Scale$$ExternalSyntheticOutline0.m(i32, composerImpl4, i32, composeUiNode$Companion$SetModifier$1);
                                    }
                                    AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier, ComposeUiNode.Companion.SetModifier);
                                    int i4 = progress2.done;
                                    int i5 = progress2.total;
                                    TextKt.m227Text4IGK_g("Deleting " + Math.min(i4 + 1, i5) + " of " + i5 + "…", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(14, null, false, composerImpl4, 6), composerImpl4, 0, 0, 65534);
                                    double d = (double) i4;
                                    if (i5 < 1) {
                                        i5 = 1;
                                    }
                                    DurationKt.m733ThemedProgressBarEfRbmQ0(d / i5, null, 0.0f, 0L, composerImpl4, 0);
                                    composerImpl4.end(true);
                                    break;
                                } else {
                                    composerImpl4.skipToGroupEnd();
                                    break;
                                }
                                break;
                        }
                        return unit;
                    }
                }, composerImpl), RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(20), theme.surfaceElevated, 0L, theme.textPrimary, theme.textSecondary, 0, dialogProperties, composerImpl, 1769526, 3456, 540);
                composerImpl2 = composerImpl;
                z = false;
            }
            composerImpl2.end(z);
            Pair pair = (Pair) FileDeletion.result$delegate.getValue();
            if (pair != null) {
                String str = (String) pair.first;
                String str2 = (String) pair.second;
                composerImpl2.startReplaceGroup(619303345);
                Object rememberedValue2 = composerImpl.rememberedValue();
                if (rememberedValue2 == neverEqualPolicy) {
                    rememberedValue2 = new App$$ExternalSyntheticLambda3(26);
                    composerImpl2.updateRememberedValue(rememberedValue2);
                }
                composerImpl2.end(z);
                DialogsKt.ThemedAlert(str, str2, null, (Function0) rememberedValue2, composerImpl, 3072, 4);
            }
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MainActivityKt$$ExternalSyntheticLambda0(i, 9);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void MenuButton(int i, int i2, ComposerImpl composerImpl, ComposableLambdaImpl composableLambdaImpl, Modifier modifier, Function1 content, boolean z) {
        int i3;
        boolean z2;
        boolean z3;
        Object rememberedValue;
        NeverEqualPolicy neverEqualPolicy;
        Object rememberedValue2;
        int i4;
        Object rememberedValue3;
        RecomposeScopeImpl endRestartGroup;
        Intrinsics.checkNotNullParameter(content, "content");
        composerImpl.startRestartGroup(374283941);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changedInstance(composableLambdaImpl) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changed(modifier) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            z2 = z;
            i3 |= composerImpl.changed(z2) ? 256 : 128;
            if ((i & 3072) == 0) {
                i3 |= composerImpl.changedInstance(content) ? 2048 : 1024;
            }
            if ((i3 & 1171) == 1170 || !composerImpl.getSkipping()) {
                z3 = i5 == 0 ? true : z2;
                composerImpl.startReplaceGroup(-206805868);
                rememberedValue = composerImpl.rememberedValue();
                neverEqualPolicy = Composer$Companion.Empty;
                if (rememberedValue == neverEqualPolicy) {
                    rememberedValue = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, NeverEqualPolicy.INSTANCE$3);
                    composerImpl.updateRememberedValue(rememberedValue);
                }
                MutableState mutableState = (MutableState) rememberedValue;
                composerImpl.end(false);
                Role role = new Role(0);
                composerImpl.startReplaceGroup(-206802015);
                rememberedValue2 = composerImpl.rememberedValue();
                if (rememberedValue2 == neverEqualPolicy) {
                    rememberedValue2 = new MenusKt$$ExternalSyntheticLambda4(mutableState, 0);
                    composerImpl.updateRememberedValue(rememberedValue2);
                }
                composerImpl.end(false);
                Modifier m38clickableXHw0xAI$default = ImageKt.m38clickableXHw0xAI$default(modifier, z3, null, role, (Function0) rememberedValue2, 2);
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                i4 = composerImpl.compoundKeyHash;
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
                if (!composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i4))) {
                    Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$1);
                }
                AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
                composableLambdaImpl.invoke(composerImpl, Integer.valueOf(i3 & 14));
                boolean booleanValue = ((Boolean) mutableState.getValue()).booleanValue();
                composerImpl.startReplaceGroup(-1692480447);
                rememberedValue3 = composerImpl.rememberedValue();
                if (rememberedValue3 == neverEqualPolicy) {
                    rememberedValue3 = new MenusKt$$ExternalSyntheticLambda4(mutableState, 1);
                    composerImpl.updateRememberedValue(rememberedValue3);
                }
                composerImpl.end(false);
                m711ThemedMenuIBZrmw(booleanValue, (Function0) rememberedValue3, null, 0L, content, composerImpl, ((i3 << 3) & 57344) | 48, 12);
                composerImpl.end(true);
            } else {
                composerImpl.skipToGroupEnd();
                z3 = z2;
            }
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.block = new MenusKt$$ExternalSyntheticLambda6(composableLambdaImpl, modifier, z3, content, i, i2);
                return;
            }
            return;
        }
        z2 = z;
        if ((i & 3072) == 0) {
        }
        if ((i3 & 1171) == 1170) {
        }
        if (i5 == 0) {
        }
        composerImpl.startReplaceGroup(-206805868);
        rememberedValue = composerImpl.rememberedValue();
        neverEqualPolicy = Composer$Companion.Empty;
        if (rememberedValue == neverEqualPolicy) {
        }
        MutableState mutableState2 = (MutableState) rememberedValue;
        composerImpl.end(false);
        Role role2 = new Role(0);
        composerImpl.startReplaceGroup(-206802015);
        rememberedValue2 = composerImpl.rememberedValue();
        if (rememberedValue2 == neverEqualPolicy) {
        }
        composerImpl.end(false);
        Modifier m38clickableXHw0xAI$default2 = ImageKt.m38clickableXHw0xAI$default(modifier, z3, null, role2, (Function0) rememberedValue2, 2);
        MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
        i4 = composerImpl.compoundKeyHash;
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
        Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$12);
        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, ComposeUiNode.Companion.SetModifier);
        composableLambdaImpl.invoke(composerImpl, Integer.valueOf(i3 & 14));
        boolean booleanValue2 = ((Boolean) mutableState2.getValue()).booleanValue();
        composerImpl.startReplaceGroup(-1692480447);
        rememberedValue3 = composerImpl.rememberedValue();
        if (rememberedValue3 == neverEqualPolicy) {
        }
        composerImpl.end(false);
        m711ThemedMenuIBZrmw(booleanValue2, (Function0) rememberedValue3, null, 0L, content, composerImpl, ((i3 << 3) & 57344) | 48, 12);
        composerImpl.end(true);
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0032  */
    /* renamed from: MenuButton-T042LqI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m710MenuButtonT042LqI(Modifier modifier, String str, long j, boolean z, Function1 content, ComposerImpl composerImpl, int i, int i2) {
        String str2;
        int i3;
        int i4;
        final String str3;
        final boolean z2;
        Modifier modifier2;
        final long j2;
        Modifier modifier3;
        long j3;
        boolean z3;
        RecomposeScopeImpl endRestartGroup;
        Intrinsics.checkNotNullParameter(content, "content");
        composerImpl.startRestartGroup(354517618);
        int i5 = i | 6;
        int i6 = i2 & 2;
        if (i6 != 0) {
            i5 = i | 54;
        } else if ((i & 48) == 0) {
            str2 = str;
            i5 |= composerImpl.changed(str2) ? 32 : 16;
            if ((i & 384) == 0) {
                i5 |= 128;
            }
            i3 = i5 | 3072;
            if ((i & 24576) == 0) {
                i3 |= composerImpl.changedInstance(content) ? 16384 : 8192;
            }
            if ((i3 & 9363) == 9362 || !composerImpl.getSkipping()) {
                composerImpl.startDefaults();
                if ((i & 1) != 0 || composerImpl.getDefaultsInvalid()) {
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    i4 = i3 & (-897);
                    str3 = i6 == 0 ? "ellipsis.circle" : str2;
                    z2 = true;
                    modifier2 = companion;
                    j2 = ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).accent;
                } else {
                    composerImpl.skipToGroupEnd();
                    i4 = i3 & (-897);
                    modifier2 = modifier;
                    j2 = j;
                    z2 = z;
                    str3 = str2;
                }
                composerImpl.endDefaults();
                int i7 = i4 >> 3;
                MenuButton((i7 & 7168) | (i7 & 896) | 6, 0, composerImpl, ThreadMap_jvmKt.rememberComposableLambda(868654832, new Function2() { // from class: com.sonora.player.ui.common.MenusKt$MenuButton$1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        long Color;
                        long j4;
                        ComposerImpl composerImpl2 = (ComposerImpl) obj;
                        if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                            composerImpl2.skipToGroupEnd();
                        } else {
                            boolean z4 = z2;
                            long j5 = j2;
                            if (z4) {
                                j4 = j5;
                            } else {
                                Color = ColorKt.Color(Color.m319getRedimpl(j5), Color.m318getGreenimpl(j5), Color.m316getBlueimpl(j5), 0.4f, Color.m317getColorSpaceimpl(j5));
                                j4 = Color;
                            }
                            Dimension.m657SFIcon_UE9MAk(str3, null, 0.0f, j4, null, composerImpl2, 0, 22);
                        }
                        return Unit.INSTANCE;
                    }
                }, composerImpl), ClipKt.clip(SizeKt.m103size3ABfNKs(modifier2, 44), RoundedCornerShapeKt.CircleShape), content, z2);
                modifier3 = modifier2;
                str2 = str3;
                j3 = j2;
                z3 = z2;
            } else {
                composerImpl.skipToGroupEnd();
                modifier3 = modifier;
                j3 = j;
                z3 = z;
            }
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.block = new MenusKt$$ExternalSyntheticLambda3(modifier3, str2, j3, z3, content, i, i2);
                return;
            }
            return;
        }
        str2 = str;
        if ((i & 384) == 0) {
        }
        i3 = i5 | 3072;
        if ((i & 24576) == 0) {
        }
        if ((i3 & 9363) == 9362) {
        }
        composerImpl.startDefaults();
        if ((i & 1) != 0) {
        }
        Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
        i4 = i3 & (-897);
        str3 = i6 == 0 ? "ellipsis.circle" : str2;
        z2 = true;
        modifier2 = companion2;
        j2 = ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).accent;
        composerImpl.endDefaults();
        int i72 = i4 >> 3;
        MenuButton((i72 & 7168) | (i72 & 896) | 6, 0, composerImpl, ThreadMap_jvmKt.rememberComposableLambda(868654832, new Function2() { // from class: com.sonora.player.ui.common.MenusKt$MenuButton$1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                long Color;
                long j4;
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    boolean z4 = z2;
                    long j5 = j2;
                    if (z4) {
                        j4 = j5;
                    } else {
                        Color = ColorKt.Color(Color.m319getRedimpl(j5), Color.m318getGreenimpl(j5), Color.m316getBlueimpl(j5), 0.4f, Color.m317getColorSpaceimpl(j5));
                        j4 = Color;
                    }
                    Dimension.m657SFIcon_UE9MAk(str3, null, 0.0f, j4, null, composerImpl2, 0, 22);
                }
                return Unit.INSTANCE;
            }
        }, composerImpl), ClipKt.clip(SizeKt.m103size3ABfNKs(modifier2, 44), RoundedCornerShapeKt.CircleShape), content, z2);
        modifier3 = modifier2;
        str2 = str3;
        j3 = j2;
        z3 = z2;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x027d  */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [int] */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void MenuEntries(List list, Function0 function0, QueueModel$$ExternalSyntheticLambda2 queueModel$$ExternalSyntheticLambda2, ComposerImpl composerImpl, int i) {
        int i2;
        Theme theme;
        boolean z;
        int i3;
        char c;
        List list2;
        boolean z2;
        int i4;
        ?? r1;
        List list3;
        MenuEntry menuEntry;
        int i5;
        MenuSection menuSection;
        String str;
        MenuSection menuSection2;
        int i6;
        char c2;
        int i7;
        boolean z3;
        long Color;
        long Color2;
        long Color3;
        Object obj = list;
        Object obj2 = function0;
        ?? r14 = 0;
        composerImpl.startRestartGroup(-600348365);
        int i8 = (i & 6) == 0 ? (composerImpl.changedInstance(obj) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i8 |= composerImpl.changedInstance(obj2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i8 |= composerImpl.changedInstance(queueModel$$ExternalSyntheticLambda2) ? 256 : 128;
        }
        int i9 = i8;
        if ((i9 & 147) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme2 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            int i10 = 0;
            for (Object obj3 : list) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                MenuEntry menuEntry2 = (MenuEntry) obj3;
                boolean z4 = menuEntry2 instanceof MenuItem;
                NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
                if (z4) {
                    composerImpl.startReplaceGroup(-2134785942);
                    MenuItem menuItem = (MenuItem) menuEntry2;
                    long destructive = menuItem.destructive ? Contexts.getDestructive(theme2) : theme2.textPrimary;
                    String str2 = menuItem.icon;
                    if (str2 == null || str2.length() <= 0) {
                        str2 = null;
                    }
                    MenuItem menuItem2 = (MenuItem) menuEntry2;
                    ComposableLambdaImpl rememberComposableLambda = ThreadMap_jvmKt.rememberComposableLambda(-330179265, new MenusKt$MenuEntries$1$1(r14, menuItem2), composerImpl);
                    composerImpl.startReplaceGroup(-1454328083);
                    boolean changed = composerImpl.changed(menuEntry2) | ((i9 & 112) == 32);
                    Object rememberedValue = composerImpl.rememberedValue();
                    if (changed || rememberedValue == neverEqualPolicy) {
                        z3 = false;
                        rememberedValue = new MenusKt$$ExternalSyntheticLambda0(obj2, 0 == true ? 1 : 0, menuItem2);
                        composerImpl.updateRememberedValue(rememberedValue);
                    } else {
                        z3 = false;
                    }
                    Function0 function02 = (Function0) rememberedValue;
                    composerImpl.end(z3);
                    composerImpl.startReplaceGroup(-1454325931);
                    ComposableLambdaImpl rememberComposableLambda2 = str2 != null ? ThreadMap_jvmKt.rememberComposableLambda(-1012580383, new ListsKt$ChoiceDialog$3(str2, 6), composerImpl) : null;
                    composerImpl.end(z3);
                    ComposableLambdaImpl composableLambdaImpl = menuItem.checked ? ComposableSingletons$MenusKt.f27lambda2 : null;
                    PaddingValuesImpl paddingValuesImpl = MenuDefaults.DropdownMenuItemContentPadding;
                    long j = menuItem.destructive ? destructive : theme2.textSecondary;
                    long j2 = theme2.accent;
                    long j3 = theme2.textSecondary;
                    Color = ColorKt.Color(Color.m319getRedimpl(j3), Color.m318getGreenimpl(j3), Color.m316getBlueimpl(j3), 0.7f, Color.m317getColorSpaceimpl(j3));
                    Color2 = ColorKt.Color(Color.m319getRedimpl(j3), Color.m318getGreenimpl(j3), Color.m316getBlueimpl(j3), 0.5f, Color.m317getColorSpaceimpl(j3));
                    Color3 = ColorKt.Color(Color.m319getRedimpl(j3), Color.m318getGreenimpl(j3), Color.m316getBlueimpl(j3), 0.5f, Color.m317getColorSpaceimpl(j3));
                    long j4 = destructive;
                    i2 = i9;
                    theme = theme2;
                    i3 = i11;
                    c = 6;
                    z = false;
                    AndroidMenu_androidKt.DropdownMenuItem(rememberComposableLambda, function02, null, rememberComposableLambda2, composableLambdaImpl, menuItem.enabled, MenuDefaults.m211itemColors5tl4gsc(j4, j, j2, Color, Color2, Color3, composerImpl, 0), null, null, composerImpl, 6, 388);
                    composerImpl.end(false);
                } else {
                    i2 = i9;
                    theme = theme2;
                    z = r14;
                    i3 = i11;
                    c = 6;
                    MenuDivider menuDivider = MenuDivider.INSTANCE;
                    if (Intrinsics.areEqual(menuEntry2, menuDivider)) {
                        composerImpl.startReplaceGroup(-1454299463);
                        DividerKt.m207HorizontalDivider9IZ8Weo(null, 0.0f, theme.separator, composerImpl, 0);
                        composerImpl.end(z);
                    } else {
                        if (menuEntry2 instanceof MenuSection) {
                            composerImpl.startReplaceGroup(-2133517701);
                            composerImpl.startReplaceGroup(-1454296499);
                            z2 = true;
                            if (i10 > 0) {
                                list3 = list;
                                if (!Intrinsics.areEqual(list3.get(i10 - 1), menuDivider)) {
                                    menuEntry = menuEntry2;
                                    i5 = i10;
                                    DividerKt.m207HorizontalDivider9IZ8Weo(null, 0.0f, theme.separator, composerImpl, 0);
                                    composerImpl.end(z);
                                    composerImpl.startReplaceGroup(-1454292678);
                                    menuSection = (MenuSection) menuEntry;
                                    str = menuSection.title;
                                    if (str != null || str.length() == 0) {
                                        menuSection2 = menuSection;
                                        i6 = i5;
                                        c2 = 4;
                                    } else {
                                        String upperCase = menuSection.title.toUpperCase(Locale.ROOT);
                                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                        TextStyle system = ImageLoaders.system(11, FontWeight.SemiBold, z, composerImpl, 4);
                                        float f = 14;
                                        c2 = 4;
                                        i6 = i5;
                                        menuSection2 = menuSection;
                                        TextKt.m227Text4IGK_g(upperCase, OffsetKt.m93paddingqDBjuR0(Modifier.Companion.$$INSTANCE, f, 8, f, 2), theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, system, composerImpl, 0, 3120, 55288);
                                    }
                                    composerImpl.end(false);
                                    MenuEntries(menuSection2.items, function0, queueModel$$ExternalSyntheticLambda2, composerImpl, i2 & 1008);
                                    if (i6 >= CollectionsKt__CollectionsKt.getLastIndex(list)) {
                                        list2 = list;
                                        i7 = i3;
                                        if (!Intrinsics.areEqual(list2.get(i7), menuDivider)) {
                                            DividerKt.m207HorizontalDivider9IZ8Weo(null, 0.0f, theme.separator, composerImpl, 0);
                                        }
                                    } else {
                                        list2 = list;
                                        i7 = i3;
                                    }
                                    composerImpl.end(false);
                                    i4 = i7;
                                    r1 = 0;
                                }
                            } else {
                                list3 = list;
                            }
                            menuEntry = menuEntry2;
                            i5 = i10;
                            composerImpl.end(z);
                            composerImpl.startReplaceGroup(-1454292678);
                            menuSection = (MenuSection) menuEntry;
                            str = menuSection.title;
                            if (str != null) {
                            }
                            menuSection2 = menuSection;
                            i6 = i5;
                            c2 = 4;
                            composerImpl.end(false);
                            MenuEntries(menuSection2.items, function0, queueModel$$ExternalSyntheticLambda2, composerImpl, i2 & 1008);
                            if (i6 >= CollectionsKt__CollectionsKt.getLastIndex(list)) {
                            }
                            composerImpl.end(false);
                            i4 = i7;
                            r1 = 0;
                        } else {
                            list2 = list;
                            z2 = true;
                            if (!(menuEntry2 instanceof MenuSubmenu)) {
                                composerImpl.startReplaceGroup(-1454337150);
                                composerImpl.end(false);
                                throw new HttpException();
                            }
                            composerImpl.startReplaceGroup(-2132796455);
                            String str3 = ((MenuSubmenu) menuEntry2).icon;
                            if (str3 == null || str3.length() <= 0) {
                                str3 = null;
                            }
                            MenuSubmenu menuSubmenu = (MenuSubmenu) menuEntry2;
                            ComposableLambdaImpl rememberComposableLambda3 = ThreadMap_jvmKt.rememberComposableLambda(1555160632, new MenusKt$MenuEntries$1$1(2, menuSubmenu), composerImpl);
                            composerImpl.startReplaceGroup(-1454266389);
                            boolean changed2 = ((i2 & 896) == 256) | composerImpl.changed(menuEntry2);
                            Object rememberedValue2 = composerImpl.rememberedValue();
                            if (changed2 || rememberedValue2 == neverEqualPolicy) {
                                rememberedValue2 = new MenusKt$$ExternalSyntheticLambda0(queueModel$$ExternalSyntheticLambda2, 19, menuSubmenu);
                                composerImpl.updateRememberedValue(rememberedValue2);
                            }
                            Function0 function03 = (Function0) rememberedValue2;
                            composerImpl.end(false);
                            composerImpl.startReplaceGroup(-1454264299);
                            ComposableLambdaImpl rememberComposableLambda4 = str3 != null ? ThreadMap_jvmKt.rememberComposableLambda(-1397284774, new ListsKt$ChoiceDialog$3(str3, 7), composerImpl) : null;
                            composerImpl.end(false);
                            ComposableLambdaImpl composableLambdaImpl2 = ComposableSingletons$MenusKt.f28lambda3;
                            PaddingValuesImpl paddingValuesImpl2 = MenuDefaults.DropdownMenuItemContentPadding;
                            long j5 = theme.textPrimary;
                            long j6 = theme.textSecondary;
                            i4 = i3;
                            AndroidMenu_androidKt.DropdownMenuItem(rememberComposableLambda3, function03, null, rememberComposableLambda4, composableLambdaImpl2, false, MenuDefaults.m211itemColors5tl4gsc(j5, j6, j6, 0L, 0L, 0L, composerImpl, 56), null, null, composerImpl, 24582, 420);
                            r1 = 0;
                            composerImpl.end(false);
                        }
                        r14 = r1;
                        i9 = i2;
                        theme2 = theme;
                        obj = list2;
                        i10 = i4;
                        obj2 = function0;
                    }
                }
                z2 = true;
                r1 = z;
                i4 = i3;
                list2 = list;
                r14 = r1;
                i9 = i2;
                theme2 = theme;
                obj = list2;
                i10 = i4;
                obj2 = function0;
            }
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MenusKt$$ExternalSyntheticLambda2(i, 0, list, function0, queueModel$$ExternalSyntheticLambda2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void PressableBox(Modifier modifier, boolean z, Function0 function0, Function0 function02, Function1 function1, Alignment alignment, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i, int i2) {
        int i3;
        boolean z2;
        int i4;
        Function0 function03;
        int i5;
        Alignment alignment2;
        boolean z3;
        Modifier modifier2;
        Function0 function04;
        Alignment alignment3;
        boolean z4;
        Modifier modifier3;
        Function0 function05;
        composerImpl.startRestartGroup(296780180);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            z2 = z;
            i3 |= composerImpl.changed(z2) ? 32 : 16;
            if ((i & 384) == 0) {
                i3 |= composerImpl.changedInstance(function0) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                function03 = function02;
                i3 |= composerImpl.changedInstance(function03) ? 2048 : 1024;
                if ((i & 24576) == 0) {
                    i3 |= composerImpl.changedInstance(function1) ? 16384 : 8192;
                }
                i5 = i2 & 32;
                if (i5 != 0) {
                    i3 |= 196608;
                } else if ((196608 & i) == 0) {
                    alignment2 = alignment;
                    i3 |= composerImpl.changed(alignment2) ? 131072 : 65536;
                    if ((1572864 & i) == 0) {
                        i3 |= composerImpl.changedInstance(composableLambdaImpl) ? 1048576 : 524288;
                    }
                    if ((599187 & i3) == 599186 || !composerImpl.getSkipping()) {
                        boolean z5 = i6 == 0 ? true : z2;
                        if (i4 != 0) {
                            function03 = null;
                        }
                        if (i5 != 0) {
                            alignment2 = Alignment.Companion.TopStart;
                        }
                        composerImpl.startReplaceGroup(437164349);
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        Object obj = Composer$Companion.Empty;
                        if (function1 != null) {
                            composerImpl.startReplaceGroup(437165602);
                            if (!z5 || (function0 == null && function03 == null)) {
                                modifier3 = modifier;
                            } else {
                                composerImpl.startReplaceGroup(437171484);
                                if (function03 == null) {
                                    function05 = null;
                                } else {
                                    composerImpl.startReplaceGroup(-966219127);
                                    boolean changed = composerImpl.changed(function03);
                                    Object rememberedValue = composerImpl.rememberedValue();
                                    if (changed || rememberedValue == obj) {
                                        rememberedValue = new MenusKt$$ExternalSyntheticLambda8(function03, 0);
                                        composerImpl.updateRememberedValue(rememberedValue);
                                    }
                                    function05 = (Function0) rememberedValue;
                                    composerImpl.end(false);
                                }
                                composerImpl.end(false);
                                composerImpl.startReplaceGroup(437169348);
                                boolean z6 = (i3 & 896) == 256;
                                Object rememberedValue2 = composerImpl.rememberedValue();
                                if (z6 || rememberedValue2 == obj) {
                                    rememberedValue2 = new MenusKt$$ExternalSyntheticLambda8(function0, 3);
                                    composerImpl.updateRememberedValue(rememberedValue2);
                                }
                                composerImpl.end(false);
                                modifier3 = ImageKt.m39combinedClickablecJG_KMw$default(modifier, function05, (Function0) rememberedValue2);
                            }
                            composerImpl.end(false);
                            int i7 = ((i3 >> 9) & 7168) | ((i3 >> 12) & 112);
                            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(alignment2, false);
                            int i8 = composerImpl.compoundKeyHash;
                            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, modifier3);
                            ComposeUiNode.Companion.getClass();
                            Function0 function06 = ComposeUiNode.Companion.Constructor;
                            composerImpl.startReusableNode();
                            if (composerImpl.inserting) {
                                composerImpl.createNode(function06);
                            } else {
                                composerImpl.useNode();
                            }
                            AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i8))) {
                                Scale$$ExternalSyntheticOutline0.m(i8, composerImpl, i8, composeUiNode$Companion$SetModifier$1);
                            }
                            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
                            composableLambdaImpl.invoke(boxScopeInstance, composerImpl, Integer.valueOf(((i7 >> 6) & 112) | 6));
                            composerImpl.end(true);
                            composerImpl.end(false);
                            RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
                            if (endRestartGroup != null) {
                                endRestartGroup.block = new MenusKt$$ExternalSyntheticLambda10(modifier, z5, function0, function03, function1, alignment2, composableLambdaImpl, i, i2, 0);
                                return;
                            }
                            return;
                        }
                        Object m = ErrorCode$EnumUnboxingLocalUtility.m(437178289, composerImpl, false);
                        if (m == obj) {
                            m = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, NeverEqualPolicy.INSTANCE$3);
                            composerImpl.updateRememberedValue(m);
                        }
                        MutableState mutableState = (MutableState) m;
                        Object m2 = ErrorCode$EnumUnboxingLocalUtility.m(437179945, composerImpl, false);
                        Object obj2 = m2;
                        if (m2 == obj) {
                            PressAnchor pressAnchor = new PressAnchor();
                            pressAnchor.position = 0L;
                            composerImpl.updateRememberedValue(pressAnchor);
                            obj2 = pressAnchor;
                        }
                        PressAnchor pressAnchor2 = (PressAnchor) obj2;
                        composerImpl.end(false);
                        composerImpl.startReplaceGroup(437182128);
                        if (z5) {
                            composerImpl.startReplaceGroup(437183340);
                            boolean changedInstance = composerImpl.changedInstance(pressAnchor2);
                            Object rememberedValue3 = composerImpl.rememberedValue();
                            if (changedInstance || rememberedValue3 == obj) {
                                rememberedValue3 = new DiskLruCache$$ExternalSyntheticLambda0(15, pressAnchor2);
                                composerImpl.updateRememberedValue(rememberedValue3);
                            }
                            composerImpl.end(false);
                            Modifier onSizeChanged = LayoutIdKt.onSizeChanged(modifier, (Function1) rememberedValue3);
                            Unit unit = Unit.INSTANCE;
                            composerImpl.startReplaceGroup(437188145);
                            boolean changedInstance2 = composerImpl.changedInstance(pressAnchor2);
                            Object rememberedValue4 = composerImpl.rememberedValue();
                            if (changedInstance2 || rememberedValue4 == obj) {
                                rememberedValue4 = new MenusKt$PressableBox$pressable$4$1(pressAnchor2, null);
                                composerImpl.updateRememberedValue(rememberedValue4);
                            }
                            composerImpl.end(false);
                            Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(onSizeChanged, unit, (Function2) rememberedValue4);
                            composerImpl.startReplaceGroup(437198864);
                            boolean z7 = (i3 & 7168) == 2048;
                            Object rememberedValue5 = composerImpl.rememberedValue();
                            if (z7 || rememberedValue5 == obj) {
                                rememberedValue5 = new MenusKt$$ExternalSyntheticLambda0(function03, 18, mutableState);
                                composerImpl.updateRememberedValue(rememberedValue5);
                            }
                            Function0 function07 = (Function0) rememberedValue5;
                            composerImpl.end(false);
                            composerImpl.startReplaceGroup(437197060);
                            boolean z8 = (i3 & 896) == 256;
                            Object rememberedValue6 = composerImpl.rememberedValue();
                            if (z8 || rememberedValue6 == obj) {
                                rememberedValue6 = new MenusKt$$ExternalSyntheticLambda8(function0, 2);
                                composerImpl.updateRememberedValue(rememberedValue6);
                            }
                            z3 = false;
                            composerImpl.end(false);
                            modifier2 = ImageKt.m39combinedClickablecJG_KMw$default(pointerInput, function07, (Function0) rememberedValue6);
                        } else {
                            z3 = false;
                            modifier2 = modifier;
                        }
                        composerImpl.end(z3);
                        MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(alignment2, z3);
                        int i9 = composerImpl.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
                        Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, modifier2);
                        ComposeUiNode.Companion.getClass();
                        Function0 function08 = ComposeUiNode.Companion.Constructor;
                        composerImpl.startReusableNode();
                        if (composerImpl.inserting) {
                            composerImpl.createNode(function08);
                        } else {
                            composerImpl.useNode();
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
                        if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i9))) {
                            Scale$$ExternalSyntheticOutline0.m(i9, composerImpl, i9, composeUiNode$Companion$SetModifier$12);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, ComposeUiNode.Companion.SetModifier);
                        composableLambdaImpl.invoke(boxScopeInstance, composerImpl, Integer.valueOf(((i3 >> 15) & 112) | 6));
                        Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
                        long m639DpOffsetYgX7TsA = Trace.m639DpOffsetYgX7TsA(density.mo55toDpu2uoSUM(Offset.m281getXimpl(pressAnchor2.position)), density.mo55toDpu2uoSUM(Offset.m282getYimpl(pressAnchor2.position) - pressAnchor2.height));
                        boolean booleanValue = ((Boolean) mutableState.getValue()).booleanValue();
                        composerImpl.startReplaceGroup(-966173602);
                        Object rememberedValue7 = composerImpl.rememberedValue();
                        if (rememberedValue7 == obj) {
                            rememberedValue7 = new ListsKt$$ExternalSyntheticLambda14(mutableState, 29);
                            composerImpl.updateRememberedValue(rememberedValue7);
                        }
                        composerImpl.end(false);
                        m711ThemedMenuIBZrmw(booleanValue, (Function0) rememberedValue7, null, m639DpOffsetYgX7TsA, function1, composerImpl, (i3 & 57344) | 48, 4);
                        composerImpl.end(true);
                        function04 = function03;
                        alignment3 = alignment2;
                        z4 = z5;
                    } else {
                        composerImpl.skipToGroupEnd();
                        z4 = z2;
                        function04 = function03;
                        alignment3 = alignment2;
                    }
                    RecomposeScopeImpl endRestartGroup2 = composerImpl.endRestartGroup();
                    if (endRestartGroup2 != null) {
                        endRestartGroup2.block = new MenusKt$$ExternalSyntheticLambda10(modifier, z4, function0, function04, function1, alignment3, composableLambdaImpl, i, i2, 1);
                        return;
                    }
                    return;
                }
                alignment2 = alignment;
                if ((1572864 & i) == 0) {
                }
                if ((599187 & i3) == 599186) {
                }
                if (i6 == 0) {
                }
                if (i4 != 0) {
                }
                if (i5 != 0) {
                }
                composerImpl.startReplaceGroup(437164349);
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                Object obj3 = Composer$Companion.Empty;
                if (function1 != null) {
                }
            }
            function03 = function02;
            if ((i & 24576) == 0) {
            }
            i5 = i2 & 32;
            if (i5 != 0) {
            }
            alignment2 = alignment;
            if ((1572864 & i) == 0) {
            }
            if ((599187 & i3) == 599186) {
            }
            if (i6 == 0) {
            }
            if (i4 != 0) {
            }
            if (i5 != 0) {
            }
            composerImpl.startReplaceGroup(437164349);
            BoxScopeInstance boxScopeInstance22 = BoxScopeInstance.INSTANCE;
            Object obj32 = Composer$Companion.Empty;
            if (function1 != null) {
            }
        }
        z2 = z;
        if ((i & 384) == 0) {
        }
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        function03 = function02;
        if ((i & 24576) == 0) {
        }
        i5 = i2 & 32;
        if (i5 != 0) {
        }
        alignment2 = alignment;
        if ((1572864 & i) == 0) {
        }
        if ((599187 & i3) == 599186) {
        }
        if (i6 == 0) {
        }
        if (i4 != 0) {
        }
        if (i5 != 0) {
        }
        composerImpl.startReplaceGroup(437164349);
        BoxScopeInstance boxScopeInstance222 = BoxScopeInstance.INSTANCE;
        Object obj322 = Composer$Companion.Empty;
        if (function1 != null) {
        }
    }

    /* renamed from: ThemedMenu-IBZr-mw, reason: not valid java name */
    public static final void m711ThemedMenuIBZrmw(boolean z, Function0 onDismissRequest, Modifier modifier, long j, Function1 content, ComposerImpl composerImpl, int i, int i2) {
        int i3;
        long j2;
        long j3;
        Modifier modifier2;
        long j4;
        Modifier modifier3;
        int i4;
        Intrinsics.checkNotNullParameter(onDismissRequest, "onDismissRequest");
        Intrinsics.checkNotNullParameter(content, "content");
        composerImpl.startRestartGroup(-1983681786);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changedInstance(onDismissRequest) ? 32 : 16;
        }
        int i5 = i3 | 384;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                j2 = j;
                if (composerImpl.changed(j2)) {
                    i4 = 2048;
                    i5 |= i4;
                }
            } else {
                j2 = j;
            }
            i4 = 1024;
            i5 |= i4;
        } else {
            j2 = j;
        }
        if ((i & 24576) == 0) {
            i5 |= composerImpl.changedInstance(content) ? 16384 : 8192;
        }
        if ((i5 & 9363) == 9362 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            modifier3 = modifier;
            j4 = j2;
        } else {
            composerImpl.startDefaults();
            if ((i & 1) == 0 || composerImpl.getDefaultsInvalid()) {
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                if ((i2 & 8) != 0) {
                    i5 &= -7169;
                    j2 = 0;
                }
                j3 = j2;
                modifier2 = companion;
            } else {
                composerImpl.skipToGroupEnd();
                if ((i2 & 8) != 0) {
                    i5 &= -7169;
                }
                modifier2 = modifier;
                j3 = j2;
            }
            composerImpl.endDefaults();
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            AndroidMenu_androidKt.m198DropdownMenuIlH_yew(z, onDismissRequest, SizeKt.m108widthInVpY3zN4(modifier2, 196, 300), j3, null, null, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(14), theme.surfaceElevated, 0, 8, ThreadMap_jvmKt.rememberComposableLambda(278732907, new MenusKt$ThemedMenu$1(content, theme, onDismissRequest, 0), composerImpl), composerImpl, (i5 & 14) | 905969664 | (i5 & 112) | (i5 & 7168), 48);
            j4 = j3;
            modifier3 = modifier2;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MenusKt$$ExternalSyntheticLambda3(z, onDismissRequest, modifier3, j4, content, i, i2);
        }
    }

    public static final void WarningLine(int i, int i2, ComposerImpl composerImpl, String str) {
        int i3;
        composerImpl.startRestartGroup(622273357);
        if ((i2 & 6) == 0) {
            i3 = (composerImpl.changed(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerImpl.changed(i) ? 32 : 16;
        }
        int i4 = i3;
        if ((i4 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, vertical, composerImpl, 48);
            int i5 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, companion);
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
            Dimension.m657SFIcon_UE9MAk("exclamationmark.triangle", null, i + 5, theme.textSecondary, null, composerImpl, 6, 18);
            OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(8));
            TextKt.m227Text4IGK_g(str, null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(Integer.valueOf(i), null, false, composerImpl, 6), composerImpl, i4 & 14, 0, 65530);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new AutoTagViewKt$$ExternalSyntheticLambda2(str, i, i2, 2);
        }
    }

    public static final void access$log(Task task, TaskQueue taskQueue, String str) {
        TaskRunner.Companion.getClass();
        TaskRunner.logger.fine(taskQueue.name + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + task.name);
    }

    public static Long added(File file, long j) {
        Object createFailure;
        Long valueOf;
        FileTime lastModifiedTime;
        FileTime creationTime;
        Intrinsics.checkNotNullParameter(file, "file");
        try {
            createFailure = Files.readAttributes(file.toPath(), (Class<Object>) BasicFileAttributes.class, new LinkOption[0]);
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        if (createFailure instanceof Result.Failure) {
            createFailure = null;
        }
        BasicFileAttributes basicFileAttributes = (BasicFileAttributes) createFailure;
        Long valueOf2 = (basicFileAttributes == null || (creationTime = basicFileAttributes.creationTime()) == null) ? null : Long.valueOf(creationTime.toMillis());
        if (basicFileAttributes == null || (lastModifiedTime = basicFileAttributes.lastModifiedTime()) == null) {
            long lastModified = file.lastModified();
            valueOf = Long.valueOf(lastModified);
            if (lastModified <= 0) {
                valueOf = null;
            }
        } else {
            valueOf = Long.valueOf(lastModifiedTime.toMillis());
        }
        long j2 = j + 60000;
        for (Long l : CollectionsKt__CollectionsKt.listOf((Object[]) new Long[]{valueOf2, valueOf})) {
            if (l != null && l.longValue() > 978307200000L && l.longValue() <= j2) {
                return l;
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0054, code lost:
    
        if (r1.equals("rateLimitExceeded") == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d1, code lost:
    
        return new com.sonora.player.drive.DriveError.Api("Google Drive's download limit was reached. Wait a little, then try again.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0070, code lost:
    
        if (r1.equals("cannotDownloadFile") == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0084, code lost:
    
        return new com.sonora.player.drive.DriveError.Api("Google Drive doesn't allow this file to be downloaded.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007a, code lost:
    
        if (r1.equals("fileNotDownloadable") == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x009a, code lost:
    
        if (r1.equals("insufficientFilePermissions") == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0139, code lost:
    
        return new com.sonora.player.drive.DriveError.Api("Sonora wasn't given permission for this. Disconnect, then connect again and allow access to Google Drive.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00a3, code lost:
    
        if (r1.equals("insufficientPermissions") == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ac, code lost:
    
        if (r1.equals("userRateLimitExceeded") == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00b5, code lost:
    
        if (r1.equals("dailyLimitExceeded") == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00be, code lost:
    
        if (r1.equals("sharingRateLimitExceeded") == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00c7, code lost:
    
        if (r1.equals("quotaExceeded") == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00d8, code lost:
    
        if (r1.equals("appNotAuthorizedToFile") == false) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static DriveError apiError(int i, byte[] bArr) {
        ErrorEnvelope.Body body;
        ErrorEnvelope.Body body2;
        List list;
        ErrorEnvelope.Detail detail;
        if (i != 401) {
            ErrorEnvelope decodeError = decodeError(bArr);
            String str = null;
            String str2 = (decodeError == null || (body2 = decodeError.error) == null || (list = body2.errors) == null || (detail = (ErrorEnvelope.Detail) CollectionsKt.firstOrNull(list)) == null) ? null : detail.reason;
            if (str2 == null) {
                str2 = "";
            }
            if (decodeError != null && (body = decodeError.error) != null) {
                str = body.message;
            }
            String str3 = str != null ? str : "";
            switch (str2.hashCode()) {
                case -1819779804:
                    break;
                case -1263493653:
                    break;
                case -1089066574:
                    break;
                case -1071482219:
                    break;
                case -688551261:
                    break;
                case -304436095:
                    break;
                case 272569061:
                    break;
                case 409842285:
                    if (str2.equals("accessNotConfigured")) {
                        return new DriveError.Api("The Google Drive API isn't switched on for your Google Cloud project. Enable “Google Drive API” in the Cloud Console, wait a minute, then try again.");
                    }
                    return i != 404 ? new DriveError.Api("This file is no longer in Google Drive.") : (i == 403 && (StringsKt.contains(str3, "has not been used in project", false) || StringsKt.contains(str3, "is disabled", false))) ? new DriveError.Api("The Google Drive API isn't switched on for your Google Cloud project. Enable “Google Drive API” in the Cloud Console, wait a minute, then try again.") : (i == 429 || i >= 500) ? new DriveError.Api("Google Drive is busy right now. Try again in a moment.") : str3.length() > 0 ? new DriveError.Api("Google Drive: ".concat(str3)) : new DriveError.Api(Scale$$ExternalSyntheticOutline0.m(i, "Google Drive answered with error ", "."));
                case 1195298617:
                    break;
                case 1814425287:
                    break;
                case 1825382979:
                    if (str2.equals("downloadQuotaExceeded")) {
                        return new DriveError.Api("This file has been downloaded too many times lately. Google will allow it again later.");
                    }
                    if (i != 404) {
                    }
                    break;
                case 1868990254:
                    break;
                case 2008403818:
                    if (str2.equals("cannotDownloadAbusiveFile")) {
                        return new DriveError.Api("Google flagged this file as unsafe and won't let apps download it.");
                    }
                    if (i != 404) {
                    }
                    break;
                default:
                    if (i != 404) {
                    }
                    break;
            }
        } else {
            return DriveError.Unauthorized.INSTANCE;
        }
    }

    public static final List buildMenu(Function1 content) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(content, "content");
        MenuBuilder menuBuilder = new MenuBuilder();
        content.invoke(menuBuilder);
        while (true) {
            arrayList = menuBuilder.entries;
            if (arrayList.isEmpty() || !Intrinsics.areEqual(CollectionsKt.last(arrayList), MenuDivider.INSTANCE)) {
                break;
            }
            arrayList.remove(arrayList.size() - 1);
        }
        return CollectionsKt.toList(arrayList);
    }

    public static final void closeFinally(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                ResultKt.addSuppressed(th, th2);
            }
        }
    }

    public static Headers combineHeaders(Headers headers, Headers headers2) {
        Headers.Builder builder = new Headers.Builder(0);
        int size = headers.size();
        for (int i = 0; i < size; i++) {
            String name = headers.name(i);
            String value = headers.value(i);
            if ((!"Warning".equalsIgnoreCase(name) || !StringsKt__StringsJVMKt.startsWith(value, "1", false)) && ("Content-Length".equalsIgnoreCase(name) || "Content-Encoding".equalsIgnoreCase(name) || "Content-Type".equalsIgnoreCase(name) || !isEndToEnd(name) || headers2.get(name) == null)) {
                builder.addUnsafeNonAscii(name, value);
            }
        }
        int size2 = headers2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            String name2 = headers2.name(i2);
            if (!"Content-Length".equalsIgnoreCase(name2) && !"Content-Encoding".equalsIgnoreCase(name2) && !"Content-Type".equalsIgnoreCase(name2) && isEndToEnd(name2)) {
                builder.addUnsafeNonAscii(name2, headers2.value(i2));
            }
        }
        return builder.build();
    }

    public static final double convertDurationUnit(double d, DurationUnit durationUnit, DurationUnit targetUnit) {
        Intrinsics.checkNotNullParameter(targetUnit, "targetUnit");
        long convert = targetUnit.timeUnit.convert(1L, durationUnit.timeUnit);
        return convert > 0 ? d * convert : d / r8.convert(1L, r9);
    }

    public static final void copyOfRangeToIndexCheck(int i, int i2) {
        if (i <= i2) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i + ") is greater than size (" + i2 + ").");
    }

    public static Bundle createBundle(Parcel parcel, int i) {
        int readSize = readSize(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (readSize == 0) {
            return null;
        }
        Bundle readBundle = parcel.readBundle();
        parcel.setDataPosition(dataPosition + readSize);
        return readBundle;
    }

    public static Parcelable createParcelable(Parcel parcel, int i, Parcelable.Creator creator) {
        int readSize = readSize(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (readSize == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(dataPosition + readSize);
        return parcelable;
    }

    public static String createString(Parcel parcel, int i) {
        int readSize = readSize(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (readSize == 0) {
            return null;
        }
        String readString = parcel.readString();
        parcel.setDataPosition(dataPosition + readSize);
        return readString;
    }

    public static Object[] createTypedArray(Parcel parcel, int i, Parcelable.Creator creator) {
        int readSize = readSize(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (readSize == 0) {
            return null;
        }
        Object[] createTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(dataPosition + readSize);
        return createTypedArray;
    }

    public static ArrayList createTypedList(Parcel parcel, int i, Parcelable.Creator creator) {
        int readSize = readSize(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (readSize == 0) {
            return null;
        }
        ArrayList createTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(dataPosition + readSize);
        return createTypedArrayList;
    }

    public static ErrorEnvelope decodeError(byte[] bArr) {
        Object createFailure;
        try {
            createFailure = (ErrorEnvelope) DriveAPI.json.decodeFromString(new String(bArr, Charsets.UTF_8), ErrorEnvelope.Companion.serializer());
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        if (createFailure instanceof Result.Failure) {
            createFailure = null;
        }
        return (ErrorEnvelope) createFailure;
    }

    public static void ensureAtEnd(Parcel parcel, int i) {
        if (parcel.dataPosition() != i) {
            throw new HttpException(Scale$$ExternalSyntheticOutline0.m("Overread allowed size end=", i), parcel);
        }
    }

    public static boolean equalsIgnoreCase(String str, String str2) {
        char c;
        int length = str.length();
        if (str == str2) {
            return true;
        }
        if (length != str2.length()) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (str.charAt(i) != str2.charAt(i) && ((c = (char) ((r4 | ' ') - 97)) >= 26 || c != ((char) ((r5 | ' ') - 97)))) {
                return false;
            }
        }
        return true;
    }

    public static final ArrayList flattened(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MenuEntry menuEntry = (MenuEntry) it.next();
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, menuEntry instanceof MenuSection ? flattened(((MenuSection) menuEntry).items) : Dimension.listOf(menuEntry));
        }
        return arrayList;
    }

    public static final String formatDuration(long j) {
        String str;
        if (j <= -999500000) {
            str = ((j - 500000000) / 1000000000) + " s ";
        } else if (j <= -999500) {
            str = ((j - 500000) / 1000000) + " ms";
        } else if (j <= 0) {
            str = ((j - 500) / 1000) + " µs";
        } else if (j < 999500) {
            str = ((j + 500) / 1000) + " µs";
        } else if (j < 999500000) {
            str = ((j + 500000) / 1000000) + " ms";
        } else {
            str = ((j + 500000000) / 1000000000) + " s ";
        }
        return String.format("%6s", Arrays.copyOf(new Object[]{str}, 1));
    }

    public static final long fromAxis(Orientation orientation, int i) {
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        int ordinal = orientation.ordinal();
        if (ordinal == 0) {
            return TsUtil.IntOffset(0, i);
        }
        if (ordinal == 1) {
            return TsUtil.IntOffset(i, 0);
        }
        throw new HttpException();
    }

    public static void gaussian(int[] iArr) {
        if (iArr.length < 4096) {
            return;
        }
        double d = (Double.isInfinite(5.0d) || Double.isNaN(5.0d)) ? 0.01d : 5.0d;
        int max = Math.max(1, (int) Math.ceil(3 * d));
        int i = (max * 2) + 1;
        float[] fArr = new float[i];
        int i2 = -max;
        double d2 = 0.0d;
        if (i2 <= max) {
            while (true) {
                double exp = Math.exp((-(i2 * i2)) / ((2 * d) * d));
                fArr[i2 + max] = (float) exp;
                d2 += exp;
                if (i2 == max) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        for (int i3 = 0; i3 < i; i3++) {
            fArr[i3] = (float) (fArr[i3] / d2);
        }
        int i4 = i / 2;
        float[][] fArr2 = new float[3][];
        int i5 = 0;
        for (int i6 = 3; i5 < i6; i6 = 3) {
            float[] fArr3 = new float[4096];
            int i7 = 0;
            for (int i8 = 4096; i7 < i8; i8 = 4096) {
                fArr3[i7] = (iArr[i7] >> (16 - (i5 * 8))) & 255;
                i7++;
            }
            fArr2[i5] = fArr3;
            i5++;
        }
        float[] fArr4 = new float[4096];
        int i9 = 0;
        for (int i10 = 3; i9 < i10; i10 = 3) {
            float[] fArr5 = fArr2[i9];
            for (int i11 = 0; i11 < 64; i11++) {
                int i12 = i11 * 64;
                for (int i13 = 0; i13 < 64; i13++) {
                    int i14 = -i4;
                    float f = 0.0f;
                    if (i14 <= i4) {
                        while (true) {
                            f = (fArr5[Math.min(63, Math.max(0, i13 + i14)) + i12] * fArr[i14 + i4]) + f;
                            if (i14 != i4) {
                                i14++;
                            }
                        }
                    }
                    fArr4[i12 + i13] = f;
                }
            }
            for (int i15 = 0; i15 < 64; i15++) {
                for (int i16 = 0; i16 < 64; i16++) {
                    int i17 = -i4;
                    float f2 = 0.0f;
                    if (i17 <= i4) {
                        while (true) {
                            f2 += fArr4[(Math.min(63, Math.max(0, i16 + i17)) * 64) + i15] * fArr[i17 + i4];
                            if (i17 != i4) {
                                i17++;
                            }
                        }
                    }
                    fArr5[(i16 * 64) + i15] = f2;
                }
            }
            i9++;
        }
        for (int i18 = 0; i18 < 4096; i18++) {
            iArr[i18] = (Collections.coerceIn(MathKt.roundToInt(fArr2[0][i18]), 0, 255) << 16) | (-16777216) | (Collections.coerceIn(MathKt.roundToInt(fArr2[1][i18]), 0, 255) << 8) | Collections.coerceIn(MathKt.roundToInt(fArr2[2][i18]), 0, 255);
        }
    }

    /* renamed from: getAxis-3MmeM6k, reason: not valid java name */
    public static final float m712getAxis3MmeM6k(long j, Orientation orientation) {
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        int ordinal = orientation.ordinal();
        if (ordinal == 0) {
            return Offset.m282getYimpl(j);
        }
        if (ordinal == 1) {
            return Offset.m281getXimpl(j);
        }
        throw new HttpException();
    }

    public static int hashCode(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static boolean isEndToEnd(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static CacheControl parse(Headers headers) {
        int i;
        int i2;
        int i3;
        boolean z;
        String str;
        int i4;
        Headers headers2 = headers;
        Intrinsics.checkNotNullParameter(headers2, "headers");
        int size = headers.size();
        int i5 = 0;
        boolean z2 = true;
        String str2 = null;
        boolean z3 = false;
        boolean z4 = false;
        int i6 = -1;
        int i7 = -1;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        int i8 = -1;
        int i9 = -1;
        boolean z8 = false;
        boolean z9 = false;
        boolean z10 = false;
        while (i5 < size) {
            String name = headers2.name(i5);
            String value = headers2.value(i5);
            if (StringsKt__StringsJVMKt.equals(name, "Cache-Control")) {
                if (str2 == null) {
                    str2 = value;
                    i2 = 0;
                    while (i2 < value.length()) {
                        int length = value.length();
                        int i10 = i2;
                        while (true) {
                            if (i10 >= length) {
                                i3 = size;
                                i10 = value.length();
                                break;
                            }
                            i3 = size;
                            if (StringsKt.contains$default("=,;", value.charAt(i10))) {
                                break;
                            }
                            i10++;
                            size = i3;
                        }
                        String substring = value.substring(i2, i10);
                        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                        String obj = StringsKt.trim(substring).toString();
                        if (i10 == value.length() || value.charAt(i10) == ',' || value.charAt(i10) == ';') {
                            z = z2;
                            i2 = i10 + 1;
                            str = null;
                        } else {
                            int i11 = i10 + 1;
                            byte[] bArr = Util.EMPTY_BYTE_ARRAY;
                            int length2 = value.length();
                            while (true) {
                                if (i11 >= length2) {
                                    i4 = 1;
                                    i11 = value.length();
                                    break;
                                }
                                char charAt = value.charAt(i11);
                                int i12 = length2;
                                if (charAt != ' ' && charAt != '\t') {
                                    i4 = 1;
                                    break;
                                }
                                i11++;
                                length2 = i12;
                            }
                            if (i11 < value.length()) {
                                z = z2;
                                if (value.charAt(i11) == '\"') {
                                    int i13 = i11 + i4;
                                    int indexOf$default = StringsKt.indexOf$default((CharSequence) value, '\"', i13, false, 4);
                                    str = value.substring(i13, indexOf$default);
                                    Intrinsics.checkNotNullExpressionValue(str, "this as java.lang.String…ing(startIndex, endIndex)");
                                    i2 = indexOf$default + 1;
                                }
                            } else {
                                z = z2;
                            }
                            int length3 = value.length();
                            int i14 = i11;
                            while (true) {
                                if (i14 >= length3) {
                                    i14 = value.length();
                                    break;
                                }
                                int i15 = length3;
                                if (StringsKt.contains$default(",;", value.charAt(i14))) {
                                    break;
                                }
                                i14++;
                                length3 = i15;
                            }
                            String substring2 = value.substring(i11, i14);
                            Intrinsics.checkNotNullExpressionValue(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                            str = StringsKt.trim(substring2).toString();
                            i2 = i14;
                        }
                        if ("no-cache".equalsIgnoreCase(obj)) {
                            size = i3;
                            z2 = z;
                            z3 = true;
                        } else if ("no-store".equalsIgnoreCase(obj)) {
                            size = i3;
                            z2 = z;
                            z4 = true;
                        } else {
                            if ("max-age".equalsIgnoreCase(obj)) {
                                i6 = Util.toNonNegativeInt(str, -1);
                            } else if ("s-maxage".equalsIgnoreCase(obj)) {
                                i7 = Util.toNonNegativeInt(str, -1);
                            } else if ("private".equalsIgnoreCase(obj)) {
                                size = i3;
                                z2 = z;
                                z5 = true;
                            } else if ("public".equalsIgnoreCase(obj)) {
                                size = i3;
                                z2 = z;
                                z6 = true;
                            } else if ("must-revalidate".equalsIgnoreCase(obj)) {
                                size = i3;
                                z2 = z;
                                z7 = true;
                            } else if ("max-stale".equalsIgnoreCase(obj)) {
                                i8 = Util.toNonNegativeInt(str, Integer.MAX_VALUE);
                            } else if ("min-fresh".equalsIgnoreCase(obj)) {
                                i9 = Util.toNonNegativeInt(str, -1);
                            } else if ("only-if-cached".equalsIgnoreCase(obj)) {
                                size = i3;
                                z2 = z;
                                z8 = true;
                            } else if ("no-transform".equalsIgnoreCase(obj)) {
                                size = i3;
                                z2 = z;
                                z9 = true;
                            } else if ("immutable".equalsIgnoreCase(obj)) {
                                size = i3;
                                z2 = z;
                                z10 = true;
                            }
                            size = i3;
                            z2 = z;
                        }
                    }
                    i = size;
                    i5++;
                    headers2 = headers;
                    size = i;
                }
            } else if (!StringsKt__StringsJVMKt.equals(name, "Pragma")) {
                i = size;
                i5++;
                headers2 = headers;
                size = i;
            }
            z2 = false;
            i2 = 0;
            while (i2 < value.length()) {
            }
            i = size;
            i5++;
            headers2 = headers;
            size = i;
        }
        return new CacheControl(z3, z4, i6, i7, z5, z6, z7, i8, i9, z8, z9, z10, !z2 ? null : str2);
    }

    public static boolean readBoolean(Parcel parcel, int i) {
        zzb(parcel, i, 4);
        return parcel.readInt() != 0;
    }

    public static int readInt(Parcel parcel, int i) {
        zzb(parcel, i, 4);
        return parcel.readInt();
    }

    public static int readSize(Parcel parcel, int i) {
        return (i & (-65536)) != -65536 ? (char) (i >> 16) : parcel.readInt();
    }

    /* renamed from: reverseAxis-3MmeM6k, reason: not valid java name */
    public static final long m713reverseAxis3MmeM6k(long j, Orientation orientation) {
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        int ordinal = orientation.ordinal();
        if (ordinal == 0) {
            return TsUtil.Offset(Offset.m281getXimpl(j), -Offset.m282getYimpl(j));
        }
        if (ordinal == 1) {
            return TsUtil.Offset(-Offset.m281getXimpl(j), Offset.m282getYimpl(j));
        }
        throw new HttpException();
    }

    public static void skipUnknownField(Parcel parcel, int i) {
        parcel.setDataPosition(parcel.dataPosition() + readSize(parcel, i));
    }

    public static String toLowerCase(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            char charAt = str.charAt(i);
            if (charAt >= 'A' && charAt <= 'Z') {
                char[] charArray = str.toCharArray();
                while (i < length) {
                    char c = charArray[i];
                    if (c >= 'A' && c <= 'Z') {
                        charArray[i] = (char) (c ^ ' ');
                    }
                    i++;
                }
                return String.valueOf(charArray);
            }
            i++;
        }
        return str;
    }

    public static String toUpperCase(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            char charAt = str.charAt(i);
            if (charAt >= 'a' && charAt <= 'z') {
                char[] charArray = str.toCharArray();
                while (i < length) {
                    char c = charArray[i];
                    if (c >= 'a' && c <= 'z') {
                        charArray[i] = (char) (c ^ ' ');
                    }
                    i++;
                }
                return String.valueOf(charArray);
            }
            i++;
        }
        return str;
    }

    public static int validateObjectHeader(Parcel parcel) {
        int readInt = parcel.readInt();
        int readSize = readSize(parcel, readInt);
        char c = (char) readInt;
        int dataPosition = parcel.dataPosition();
        if (c != 20293) {
            throw new HttpException("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(readInt))), parcel);
        }
        int i = readSize + dataPosition;
        if (i < dataPosition || i > parcel.dataSize()) {
            throw new HttpException(Scale$$ExternalSyntheticOutline0.m(dataPosition, i, "Size read is invalid start=", " end="), parcel);
        }
        return i;
    }

    public static void zzb(Parcel parcel, int i, int i2) {
        int readSize = readSize(parcel, i);
        if (readSize == i2) {
            return;
        }
        String hexString = Integer.toHexString(readSize);
        StringBuilder sb = new StringBuilder("Expected size ");
        sb.append(i2);
        sb.append(" got ");
        sb.append(readSize);
        sb.append(" (0x");
        throw new HttpException(Scale$$ExternalSyntheticOutline0.m(sb, hexString, ")"), parcel);
    }
}
