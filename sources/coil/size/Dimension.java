package coil.size;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.EasingFunctionsKt;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.selection.SimpleLayoutKt;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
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
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.VectorGroup;
import androidx.compose.ui.graphics.vector.VectorNode;
import androidx.compose.ui.graphics.vector.VectorPath;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.media3.extractor.ts.TsUtil;
import coil.ImageLoaders;
import coil.decode.BitmapFactoryDecoder$$ExternalSyntheticLambda0;
import coil.disk.DiskLruCache$$ExternalSyntheticLambda0;
import coil.network.HttpException;
import coil.size.Dimension;
import coil.util.Bitmaps;
import coil.util.Collections;
import coil.util.Contexts;
import coil.util.Lifecycles;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.common.util.concurrent.AbstractFuture;
import com.sonora.player.App;
import com.sonora.player.App$$ExternalSyntheticLambda3;
import com.sonora.player.MainActivity$$ExternalSyntheticLambda1;
import com.sonora.player.MainActivityKt$$ExternalSyntheticLambda0;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.audio.QueueModel$$ExternalSyntheticLambda2;
import com.sonora.player.drive.DriveAuthHostKt$DriveAuthHost$2$1;
import com.sonora.player.drive.DriveConsentRequest;
import com.sonora.player.drive.GoogleDriveAuth;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.MergedSongGroup;
import com.sonora.player.library.Track;
import com.sonora.player.tags.ID3TagWriter$$ExternalSyntheticLambda3;
import com.sonora.player.tags.online.OnlineLyrics;
import com.sonora.player.ui.browse.BrowseViewsKt$$ExternalSyntheticLambda7;
import com.sonora.player.ui.browse.DuplicatesViewKt$Ask$6$3;
import com.sonora.player.ui.browse.LibraryHomeViewKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.browse.SearchViewKt$SearchView$4;
import com.sonora.player.ui.browse.StorageGate;
import com.sonora.player.ui.common.ComponentsKt;
import com.sonora.player.ui.common.ControlsKt$SwipeToDeleteRow$1;
import com.sonora.player.ui.common.DialogsKt;
import com.sonora.player.ui.common.DialogsKt$$ExternalSyntheticLambda8;
import com.sonora.player.ui.common.ListsKt$$ExternalSyntheticLambda14;
import com.sonora.player.ui.common.ListsKt$$ExternalSyntheticLambda5;
import com.sonora.player.ui.common.ListsKt$$ExternalSyntheticLambda9;
import com.sonora.player.ui.common.ListsKt$ChoiceDialog$3;
import com.sonora.player.ui.common.ListsKt$PickerRow$4;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda2;
import com.sonora.player.ui.common.MenusKt$ThemedMenu$1;
import com.sonora.player.ui.common.SFSymbols;
import com.sonora.player.ui.common.SheetDetents;
import com.sonora.player.ui.common.SheetsKt$$ExternalSyntheticLambda3;
import com.sonora.player.ui.common.SonoraThemeKt;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.common.ThemedButtonStyle;
import com.sonora.player.ui.dsp.DspEntryKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.dsp.EqualizerViewKt$BandDetail$2;
import com.sonora.player.ui.nav.Navigator;
import com.sonora.player.ui.nav.NavigatorKt;
import com.sonora.player.ui.nav.NavigatorKt$$ExternalSyntheticLambda1;
import com.sonora.player.ui.player.BackdropKt$ArtBackdrop$1$1;
import com.sonora.player.ui.player.BackdropKt$ArtBackdrop$2;
import com.sonora.player.ui.player.QueueViewKt$$ExternalSyntheticLambda9;
import com.sonora.player.ui.tags.LyricsModel;
import com.sonora.player.ui.tags.LyricsViewKt$$ExternalSyntheticLambda1;
import com.sonora.player.ui.tags.LyricsViewKt$$ExternalSyntheticLambda3;
import com.sonora.player.ui.tags.LyricsViewKt$LyricsView$1$1;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.HexExtensionsKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.time.DurationKt;
import kotlinx.coroutines.internal.ContextScope;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import okio.Base64;
import okio.ByteString;
import okio.Okio;

/* loaded from: classes.dex */
public abstract class Dimension {

    public final class Pixels extends Dimension {
        public final int px;

        public Pixels(int i) {
            this.px = i;
            if (i <= 0) {
                throw new IllegalArgumentException("px must be > 0.");
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Pixels) {
                if (this.px == ((Pixels) obj).px) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return this.px;
        }

        public final String toString() {
            return String.valueOf(this.px);
        }
    }

    public final class Undefined extends Dimension {
        public static final Undefined INSTANCE = new Undefined();

        public final String toString() {
            return "Dimension.Undefined";
        }
    }

    public static final void ActionButton(String str, String str2, Modifier modifier, Function0 function0, ComposerImpl composerImpl, int i) {
        int i2;
        long Color;
        composerImpl.startRestartGroup(823448718);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changedInstance(function0) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            RoundedCornerShape m129RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(12);
            Color = ColorKt.Color(Color.m319getRedimpl(r8), Color.m318getGreenimpl(r8), Color.m316getBlueimpl(r8), 0.16f, Color.m317getColorSpaceimpl(theme.accent));
            DurationKt.PlainButton(function0, ImageKt.m34backgroundbw27NRU(modifier, Color, m129RoundedCornerShape0680j_4), false, m129RoundedCornerShape0680j_4, ThreadMap_jvmKt.rememberComposableLambda(-1378004648, new ControlsKt$SwipeToDeleteRow$1(str2, theme, str), composerImpl), composerImpl, ((i2 >> 9) & 14) | 24576, 4);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new SheetsKt$$ExternalSyntheticLambda3(str, str2, modifier, function0, i);
        }
    }

    /* renamed from: ArtBackdrop-cf5BqRc, reason: not valid java name */
    public static final void m656ArtBackdropcf5BqRc(String str, Bitmap bitmap, long j, Modifier modifier, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-424923650);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(bitmap) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changed(modifier) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            composerImpl.startReplaceGroup(-1140359267);
            Object rememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
            if (rememberedValue == neverEqualPolicy) {
                rememberedValue = AnchoredGroupPath.mutableStateOf(null, NeverEqualPolicy.INSTANCE$3);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            MutableState mutableState = (MutableState) rememberedValue;
            composerImpl.end(false);
            composerImpl.startReplaceGroup(-1140356170);
            boolean changedInstance = ((i2 & 14) == 4) | composerImpl.changedInstance(bitmap);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue2 == neverEqualPolicy) {
                rememberedValue2 = new BackdropKt$ArtBackdrop$1$1(bitmap, str, mutableState, null);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            AnchoredGroupPath.LaunchedEffect(str, bitmap, (Function2) rememberedValue2, composerImpl);
            androidx.compose.animation.Scale.Crossfade((AndroidImageBitmap) mutableState.getValue(), modifier, AnimatableKt.tween$default(450, 0, EasingFunctionsKt.EaseInOut, 2), "backdrop", ThreadMap_jvmKt.rememberComposableLambda(-1349892323, new BackdropKt$ArtBackdrop$2(j, 0), composerImpl), composerImpl, ((i2 >> 6) & 112) | 27648, 0);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new ListsKt$$ExternalSyntheticLambda5(str, bitmap, j, modifier, i);
        }
    }

    public static final void BrowseGrid(int i, ComposerImpl composerImpl) {
        boolean z;
        Object obj;
        int i2 = 10;
        composerImpl.startRestartGroup(2121120121);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            final MediaLibrary library = App.getLibrary();
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            final Navigator navigator = (Navigator) composerImpl.consume(NavigatorKt.LocalNavigator);
            composerImpl.startReplaceGroup(-101019803);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj2 = Composer$Companion.Empty;
            Object obj3 = rememberedValue;
            if (rememberedValue == obj2) {
                Object derivedStateOf = AnchoredGroupPath.derivedStateOf(new BrowseViewsKt$$ExternalSyntheticLambda7(library, 15));
                composerImpl.updateRememberedValue(derivedStateOf);
                obj3 = derivedStateOf;
            }
            State state = (State) obj3;
            Object m = ErrorCode$EnumUnboxingLocalUtility.m(-101017402, composerImpl, false);
            Object obj4 = m;
            if (m == obj2) {
                Object derivedStateOf2 = AnchoredGroupPath.derivedStateOf(new BrowseViewsKt$$ExternalSyntheticLambda7(library, 7));
                composerImpl.updateRememberedValue(derivedStateOf2);
                obj4 = derivedStateOf2;
            }
            State state2 = (State) obj4;
            Object m2 = ErrorCode$EnumUnboxingLocalUtility.m(-101015003, composerImpl, false);
            Object obj5 = m2;
            if (m2 == obj2) {
                Object derivedStateOf3 = AnchoredGroupPath.derivedStateOf(new BrowseViewsKt$$ExternalSyntheticLambda7(library, 8));
                composerImpl.updateRememberedValue(derivedStateOf3);
                obj5 = derivedStateOf3;
            }
            State state3 = (State) obj5;
            Object m3 = ErrorCode$EnumUnboxingLocalUtility.m(-101012635, composerImpl, false);
            Object obj6 = m3;
            if (m3 == obj2) {
                Object derivedStateOf4 = AnchoredGroupPath.derivedStateOf(new BrowseViewsKt$$ExternalSyntheticLambda7(library, 9));
                composerImpl.updateRememberedValue(derivedStateOf4);
                obj6 = derivedStateOf4;
            }
            State state4 = (State) obj6;
            Object m4 = ErrorCode$EnumUnboxingLocalUtility.m(-101010168, composerImpl, false);
            Object obj7 = m4;
            if (m4 == obj2) {
                Object derivedStateOf5 = AnchoredGroupPath.derivedStateOf(new BrowseViewsKt$$ExternalSyntheticLambda7(library, i2));
                composerImpl.updateRememberedValue(derivedStateOf5);
                obj7 = derivedStateOf5;
            }
            State state5 = (State) obj7;
            composerImpl.end(false);
            int size = library.getRoots().size();
            Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
            Arrangement.SpacedAligned spacedAligned = new Arrangement.SpacedAligned(10);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(spacedAligned, horizontal, composerImpl, 6);
            int i3 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, companion);
            ComposeUiNode.Companion.getClass();
            Function0 function0 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(function0);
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
            ComponentsKt.SectionHeader("Browse", null, null, null, null, composerImpl, 6);
            Modifier m740cardBackgroundwH6b6FI$default = DurationKt.m740cardBackgroundwH6b6FI$default(SizeKt.FillWholeMaxWidth, theme);
            ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.Top, horizontal, composerImpl, 0);
            int i4 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, m740cardBackgroundwH6b6FI$default);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(function0);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$12);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i4))) {
                Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$13);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, composeUiNode$Companion$SetModifier$14);
            String str = size + " root" + (size == 1 ? "" : "s");
            composerImpl.startReplaceGroup(1544645058);
            boolean changedInstance = composerImpl.changedInstance(navigator);
            Object rememberedValue2 = composerImpl.rememberedValue();
            Object obj8 = rememberedValue2;
            if (changedInstance || rememberedValue2 == obj2) {
                Object navigatorKt$$ExternalSyntheticLambda1 = new NavigatorKt$$ExternalSyntheticLambda1(navigator, 2);
                composerImpl.updateRememberedValue(navigatorKt$$ExternalSyntheticLambda1);
                obj8 = navigatorKt$$ExternalSyntheticLambda1;
            }
            composerImpl.end(false);
            NavRow("Folders", "folder", str, null, null, (Function0) obj8, composerImpl, 54, 24);
            float f = 52;
            DurationKt.m732ThemedDividerrAjV9yQ(null, f, composerImpl, 48, 1);
            String valueOf = String.valueOf(((Number) state.getValue()).intValue());
            composerImpl.startReplaceGroup(1544652045);
            boolean changedInstance2 = composerImpl.changedInstance(navigator);
            Object rememberedValue3 = composerImpl.rememberedValue();
            Object obj9 = rememberedValue3;
            if (changedInstance2 || rememberedValue3 == obj2) {
                Object navigatorKt$$ExternalSyntheticLambda12 = new NavigatorKt$$ExternalSyntheticLambda1(navigator, 3);
                composerImpl.updateRememberedValue(navigatorKt$$ExternalSyntheticLambda12);
                obj9 = navigatorKt$$ExternalSyntheticLambda12;
            }
            composerImpl.end(false);
            NavRow("Albums", "square.stack", valueOf, null, null, (Function0) obj9, composerImpl, 54, 24);
            DurationKt.m732ThemedDividerrAjV9yQ(null, f, composerImpl, 48, 1);
            String valueOf2 = String.valueOf(((Number) state2.getValue()).intValue());
            composerImpl.startReplaceGroup(1544656366);
            boolean changedInstance3 = composerImpl.changedInstance(navigator);
            Object rememberedValue4 = composerImpl.rememberedValue();
            Object obj10 = rememberedValue4;
            if (changedInstance3 || rememberedValue4 == obj2) {
                Object navigatorKt$$ExternalSyntheticLambda13 = new NavigatorKt$$ExternalSyntheticLambda1(navigator, 4);
                composerImpl.updateRememberedValue(navigatorKt$$ExternalSyntheticLambda13);
                obj10 = navigatorKt$$ExternalSyntheticLambda13;
            }
            composerImpl.end(false);
            NavRow("Artists", "music.mic", valueOf2, null, null, (Function0) obj10, composerImpl, 54, 24);
            DurationKt.m732ThemedDividerrAjV9yQ(null, f, composerImpl, 48, 1);
            String valueOf3 = String.valueOf(((Number) state3.getValue()).intValue());
            composerImpl.startReplaceGroup(1544660589);
            boolean changedInstance4 = composerImpl.changedInstance(navigator);
            Object rememberedValue5 = composerImpl.rememberedValue();
            Object obj11 = rememberedValue5;
            if (changedInstance4 || rememberedValue5 == obj2) {
                Object navigatorKt$$ExternalSyntheticLambda14 = new NavigatorKt$$ExternalSyntheticLambda1(navigator, 5);
                composerImpl.updateRememberedValue(navigatorKt$$ExternalSyntheticLambda14);
                obj11 = navigatorKt$$ExternalSyntheticLambda14;
            }
            composerImpl.end(false);
            NavRow("Genres", "guitars", valueOf3, null, null, (Function0) obj11, composerImpl, 54, 24);
            DurationKt.m732ThemedDividerrAjV9yQ(null, f, composerImpl, 48, 1);
            Iterator it = library.getMergedGroups().iterator();
            int i5 = 0;
            while (it.hasNext()) {
                i5 += ((MergedSongGroup) it.next()).copies.size();
            }
            String m5 = i5 > 0 ? ErrorCode$EnumUnboxingLocalUtility.m(" ·", ((Number) state4.getValue()).intValue()) : String.valueOf(((Number) state4.getValue()).intValue());
            String m6 = i5 > 0 ? ErrorCode$EnumUnboxingLocalUtility.m(" merged", i5) : null;
            composerImpl.startReplaceGroup(1544674680);
            boolean changedInstance5 = composerImpl.changedInstance(navigator);
            Object rememberedValue6 = composerImpl.rememberedValue();
            Object obj12 = rememberedValue6;
            if (changedInstance5 || rememberedValue6 == obj2) {
                Object navigatorKt$$ExternalSyntheticLambda15 = new NavigatorKt$$ExternalSyntheticLambda1(navigator, 6);
                composerImpl.updateRememberedValue(navigatorKt$$ExternalSyntheticLambda15);
                obj12 = navigatorKt$$ExternalSyntheticLambda15;
            }
            Function0 function02 = (Function0) obj12;
            composerImpl.end(false);
            composerImpl.startReplaceGroup(1544676135);
            boolean changedInstance6 = composerImpl.changedInstance(library) | composerImpl.changedInstance(navigator);
            Object rememberedValue7 = composerImpl.rememberedValue();
            if (changedInstance6 || rememberedValue7 == obj2) {
                z = false;
                final boolean z2 = false ? 1 : 0;
                Object obj13 = new Function0() { // from class: com.sonora.player.ui.browse.LibraryHomeViewKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit = Unit.INSTANCE;
                        Navigator navigator2 = navigator;
                        MediaLibrary mediaLibrary = library;
                        final int i6 = 1;
                        switch (z2) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                SnapshotStateList snapshotStateList = mediaLibrary.tracks;
                                final ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(snapshotStateList, 10));
                                ListIterator listIterator = snapshotStateList.listIterator();
                                while (true) {
                                    ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
                                    if (!itr.hasNext()) {
                                        final int i7 = 0;
                                        navigator2.push(new ComposableLambdaImpl(-890544509, new Function2() { // from class: com.sonora.player.ui.browse.LibraryHomeViewKt$BrowseGrid$1$1$6$1$1
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj14, Object obj15) {
                                                switch (i7) {
                                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                        ComposerImpl composerImpl2 = (ComposerImpl) obj14;
                                                        if ((((Number) obj15).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                                                            composerImpl2.skipToGroupEnd();
                                                        } else {
                                                            ImageLoaders.TrackListView("All Tracks", arrayList, false, null, false, composerImpl2, 6, 28);
                                                        }
                                                        break;
                                                    default:
                                                        ComposerImpl composerImpl3 = (ComposerImpl) obj14;
                                                        if ((((Number) obj15).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                                                            composerImpl3.skipToGroupEnd();
                                                        } else {
                                                            ImageLoaders.TrackListView("Recently Added", arrayList, false, null, true, composerImpl3, 24582, 12);
                                                        }
                                                        break;
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        }, true));
                                        break;
                                    } else {
                                        arrayList.add(((Track) itr.next()).id);
                                    }
                                }
                            default:
                                ExecutorService executorService = MediaLibrary.saveQueue;
                                final ArrayList recentlyAddedIds = mediaLibrary.recentlyAddedIds(200);
                                navigator2.push(new ComposableLambdaImpl(-1564611294, new Function2() { // from class: com.sonora.player.ui.browse.LibraryHomeViewKt$BrowseGrid$1$1$6$1$1
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj14, Object obj15) {
                                        switch (i6) {
                                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                ComposerImpl composerImpl2 = (ComposerImpl) obj14;
                                                if ((((Number) obj15).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                                                    composerImpl2.skipToGroupEnd();
                                                } else {
                                                    ImageLoaders.TrackListView("All Tracks", recentlyAddedIds, false, null, false, composerImpl2, 6, 28);
                                                }
                                                break;
                                            default:
                                                ComposerImpl composerImpl3 = (ComposerImpl) obj14;
                                                if ((((Number) obj15).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                                                    composerImpl3.skipToGroupEnd();
                                                } else {
                                                    ImageLoaders.TrackListView("Recently Added", recentlyAddedIds, false, null, true, composerImpl3, 24582, 12);
                                                }
                                                break;
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }, true));
                                break;
                        }
                        return unit;
                    }
                };
                composerImpl.updateRememberedValue(obj13);
                obj = obj13;
            } else {
                z = false;
                obj = rememberedValue7;
            }
            composerImpl.end(z);
            NavRow("All Tracks", "music.note.list", m5, m6, function02, (Function0) obj, composerImpl, 54, 0);
            DurationKt.m732ThemedDividerrAjV9yQ(null, f, composerImpl, 48, 1);
            composerImpl.startReplaceGroup(1544685025);
            boolean changedInstance7 = composerImpl.changedInstance(library) | composerImpl.changedInstance(navigator);
            Object rememberedValue8 = composerImpl.rememberedValue();
            Object obj14 = rememberedValue8;
            if (changedInstance7 || rememberedValue8 == obj2) {
                final int i6 = 1;
                Object obj15 = new Function0() { // from class: com.sonora.player.ui.browse.LibraryHomeViewKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit = Unit.INSTANCE;
                        Navigator navigator2 = navigator;
                        MediaLibrary mediaLibrary = library;
                        final int i62 = 1;
                        switch (i6) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                SnapshotStateList snapshotStateList = mediaLibrary.tracks;
                                final ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(snapshotStateList, 10));
                                ListIterator listIterator = snapshotStateList.listIterator();
                                while (true) {
                                    ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
                                    if (!itr.hasNext()) {
                                        final int i7 = 0;
                                        navigator2.push(new ComposableLambdaImpl(-890544509, new Function2() { // from class: com.sonora.player.ui.browse.LibraryHomeViewKt$BrowseGrid$1$1$6$1$1
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj142, Object obj152) {
                                                switch (i7) {
                                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                        ComposerImpl composerImpl2 = (ComposerImpl) obj142;
                                                        if ((((Number) obj152).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                                                            composerImpl2.skipToGroupEnd();
                                                        } else {
                                                            ImageLoaders.TrackListView("All Tracks", arrayList, false, null, false, composerImpl2, 6, 28);
                                                        }
                                                        break;
                                                    default:
                                                        ComposerImpl composerImpl3 = (ComposerImpl) obj142;
                                                        if ((((Number) obj152).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                                                            composerImpl3.skipToGroupEnd();
                                                        } else {
                                                            ImageLoaders.TrackListView("Recently Added", arrayList, false, null, true, composerImpl3, 24582, 12);
                                                        }
                                                        break;
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        }, true));
                                        break;
                                    } else {
                                        arrayList.add(((Track) itr.next()).id);
                                    }
                                }
                            default:
                                ExecutorService executorService = MediaLibrary.saveQueue;
                                final ArrayList recentlyAddedIds = mediaLibrary.recentlyAddedIds(200);
                                navigator2.push(new ComposableLambdaImpl(-1564611294, new Function2() { // from class: com.sonora.player.ui.browse.LibraryHomeViewKt$BrowseGrid$1$1$6$1$1
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj142, Object obj152) {
                                        switch (i62) {
                                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                ComposerImpl composerImpl2 = (ComposerImpl) obj142;
                                                if ((((Number) obj152).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                                                    composerImpl2.skipToGroupEnd();
                                                } else {
                                                    ImageLoaders.TrackListView("All Tracks", recentlyAddedIds, false, null, false, composerImpl2, 6, 28);
                                                }
                                                break;
                                            default:
                                                ComposerImpl composerImpl3 = (ComposerImpl) obj142;
                                                if ((((Number) obj152).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                                                    composerImpl3.skipToGroupEnd();
                                                } else {
                                                    ImageLoaders.TrackListView("Recently Added", recentlyAddedIds, false, null, true, composerImpl3, 24582, 12);
                                                }
                                                break;
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }, true));
                                break;
                        }
                        return unit;
                    }
                };
                composerImpl.updateRememberedValue(obj15);
                obj14 = obj15;
            }
            composerImpl.end(false);
            NavRow("Recently Added", "clock.arrow.circlepath", "Newest first", null, null, (Function0) obj14, composerImpl, 438, 24);
            DurationKt.m732ThemedDividerrAjV9yQ(null, f, composerImpl, 48, 1);
            String valueOf4 = String.valueOf(((Number) state5.getValue()).intValue());
            composerImpl.startReplaceGroup(1544694256);
            boolean changedInstance8 = composerImpl.changedInstance(navigator);
            Object rememberedValue9 = composerImpl.rememberedValue();
            Object obj16 = rememberedValue9;
            if (changedInstance8 || rememberedValue9 == obj2) {
                Object navigatorKt$$ExternalSyntheticLambda16 = new NavigatorKt$$ExternalSyntheticLambda1(navigator, 1);
                composerImpl.updateRememberedValue(navigatorKt$$ExternalSyntheticLambda16);
                obj16 = navigatorKt$$ExternalSyntheticLambda16;
            }
            composerImpl.end(false);
            NavRow("Playlists", "text.badge.plus", valueOf4, null, null, (Function0) obj16, composerImpl, 54, 24);
            composerImpl.end(true);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MainActivityKt$$ExternalSyntheticLambda0(i, 10);
        }
    }

    public static final void BusyButton(final String str, final boolean z, final String str2, final boolean z2, final Function0 function0, ComposerImpl composerImpl, final int i) {
        int i2;
        long Color;
        long Color2;
        int i3;
        boolean z3;
        composerImpl.startRestartGroup(585030861);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changed(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImpl.changedInstance(function0) ? 16384 : 8192;
        }
        int i4 = i2;
        if ((i4 & 9363) == 9362 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            float f = z2 ? 1.0f : 0.4f;
            Color = ColorKt.Color(Color.m319getRedimpl(r5), Color.m318getGreenimpl(r5), Color.m316getBlueimpl(r5), f, Color.m317getColorSpaceimpl(Contexts.m665getContentOnTop8_81llA(theme.accent)));
            Modifier clip = ClipKt.clip(Modifier.Companion.$$INSTANCE, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(10));
            Color2 = ColorKt.Color(Color.m319getRedimpl(r6), Color.m318getGreenimpl(r6), Color.m316getBlueimpl(r6), f, Color.m317getColorSpaceimpl(theme.accent));
            Modifier m38clickableXHw0xAI$default = ImageKt.m38clickableXHw0xAI$default(ImageKt.m34backgroundbw27NRU(clip, Color2, ColorKt.RectangleShape), z2, null, new Role(0), function0, 2);
            float f2 = 18;
            Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(m38clickableXHw0xAI$default, f2, 11);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
            int i5 = composerImpl.compoundKeyHash;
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
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i5))) {
                Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            if (z) {
                composerImpl.startReplaceGroup(-131958347);
                DurationKt.m735ThemedSpinnerFNF3uiM(null, true, Color, composerImpl, 48, 1);
                OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(8));
                composerImpl.end(false);
                i3 = i4;
                z3 = false;
            } else if (str2 != null) {
                composerImpl.startReplaceGroup(-131823497);
                i3 = i4;
                m657SFIcon_UE9MAk(str2, null, f2, Color, null, composerImpl, ((i4 >> 6) & 14) | 384, 18);
                OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(8));
                z3 = false;
                composerImpl.end(false);
            } else {
                i3 = i4;
                z3 = false;
                composerImpl.startReplaceGroup(-131717787);
                composerImpl.end(false);
            }
            TextKt.m227Text4IGK_g(str, null, Color, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(14, FontWeight.SemiBold, z3, composerImpl, 4), composerImpl, i3 & 14, 3072, 57338);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.tags.LyricsViewKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    Dimension.BusyButton(str, z, str2, z2, function0, (ComposerImpl) obj, AnchoredGroupPath.updateChangedFlags(i | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void DriveAuthHost(GoogleDriveAuth googleDriveAuth, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-1370423151);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(googleDriveAuth) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            FragmentManager$FragmentIntentSenderContract fragmentManager$FragmentIntentSenderContract = new FragmentManager$FragmentIntentSenderContract(7);
            composerImpl.startReplaceGroup(713297324);
            boolean changedInstance = composerImpl.changedInstance(googleDriveAuth);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (changedInstance || rememberedValue == obj) {
                rememberedValue = new DiskLruCache$$ExternalSyntheticLambda0(5, googleDriveAuth);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            ManagedActivityResultLauncher rememberLauncherForActivityResult = TsUtil.rememberLauncherForActivityResult(fragmentManager$FragmentIntentSenderContract, (Function1) rememberedValue, composerImpl, 0);
            Object obj2 = (LifecycleOwner) composerImpl.consume(LocalLifecycleOwnerKt.LocalLifecycleOwner);
            composerImpl.startReplaceGroup(713303642);
            boolean changedInstance2 = composerImpl.changedInstance(googleDriveAuth) | composerImpl.changedInstance(obj2);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changedInstance2 || rememberedValue2 == obj) {
                rememberedValue2 = new QueueModel$$ExternalSyntheticLambda2(googleDriveAuth, 1, obj2);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            AnchoredGroupPath.DisposableEffect(googleDriveAuth, obj2, (Function1) rememberedValue2, composerImpl);
            DriveConsentRequest pendingConsent = googleDriveAuth.getPendingConsent();
            composerImpl.startReplaceGroup(713329801);
            boolean changedInstance3 = composerImpl.changedInstance(pendingConsent) | composerImpl.changedInstance(googleDriveAuth) | composerImpl.changedInstance(rememberLauncherForActivityResult);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changedInstance3 || rememberedValue3 == obj) {
                rememberedValue3 = new DriveAuthHostKt$DriveAuthHost$2$1(pendingConsent, googleDriveAuth, rememberLauncherForActivityResult, null);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            composerImpl.end(false);
            AnchoredGroupPath.LaunchedEffect(composerImpl, pendingConsent, (Function2) rememberedValue3);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MainActivity$$ExternalSyntheticLambda1(i, 1, googleDriveAuth);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void EmptyState(LyricsModel lyricsModel, ContextScope contextScope, Track track, ComposerImpl composerImpl, int i) {
        int i2;
        Theme theme;
        boolean z;
        composerImpl.startRestartGroup(1221090988);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(lyricsModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(contextScope) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(track) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 147) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme2 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
            Arrangement.SpacedAligned spacedAligned = new Arrangement.SpacedAligned(14);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(spacedAligned, Alignment.Companion.Start, composerImpl, 6);
            int i4 = composerImpl.compoundKeyHash;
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
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i4))) {
                Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            TextKt.m227Text4IGK_g("This song has no lyrics. You can add them with Edit Tags, or look them up online.", null, theme2.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.getBody(composerImpl), composerImpl, 6, 0, 65530);
            composerImpl.startReplaceGroup(20038108);
            if (track != null) {
                String str = ((Boolean) lyricsModel.isSearching$delegate.getValue()).booleanValue() ? "Searching…" : "Search Online";
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = lyricsModel.isSearching$delegate;
                boolean booleanValue = ((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue();
                boolean z2 = !((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue();
                composerImpl.startReplaceGroup(20045940);
                boolean changedInstance = ((i3 & 896) == 256) | composerImpl.changedInstance(lyricsModel) | composerImpl.changedInstance(contextScope);
                Object rememberedValue = composerImpl.rememberedValue();
                if (changedInstance || rememberedValue == Composer$Companion.Empty) {
                    z = false;
                    rememberedValue = new LyricsViewKt$$ExternalSyntheticLambda1(lyricsModel, contextScope, track, 0 == true ? 1 : 0);
                    composerImpl.updateRememberedValue(rememberedValue);
                } else {
                    z = false;
                }
                composerImpl.end(z);
                BusyButton(str, booleanValue, "text.magnifyingglass", z2, (Function0) rememberedValue, composerImpl, 384);
            }
            composerImpl.end(false);
            String str2 = (String) lyricsModel.message$delegate.getValue();
            composerImpl.startReplaceGroup(20048061);
            if (str2 == null) {
                theme = theme2;
            } else {
                theme = theme2;
                TextKt.m227Text4IGK_g(str2, null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.getFootnote(composerImpl), composerImpl, 0, 0, 65530);
            }
            composerImpl.end(false);
            TextKt.m227Text4IGK_g("Searches LRCLIB, a free lyrics database. Only the title, artist, album and length are sent.", null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.getCaption(composerImpl), composerImpl, 6, 0, 65530);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MenusKt$$ExternalSyntheticLambda2(i, 7, lyricsModel, contextScope, track);
        }
    }

    public static final void FoundLyrics(LyricsModel lyricsModel, OnlineLyrics onlineLyrics, Track track, ComposerImpl composerImpl, int i) {
        composerImpl.startRestartGroup(1895940289);
        int i2 = (i & 6) == 0 ? (composerImpl.changedInstance(lyricsModel) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(onlineLyrics) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(track) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 147) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
            Arrangement.SpacedAligned spacedAligned = new Arrangement.SpacedAligned(14);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            BiasAlignment.Horizontal horizontal = Alignment.Companion.Start;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(spacedAligned, horizontal, composerImpl, 6);
            int i4 = composerImpl.compoundKeyHash;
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
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$12);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i4))) {
                Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$13);
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetModifier;
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, composeUiNode$Companion$SetModifier$14);
            ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(2), horizontal, composerImpl, 6);
            int i5 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, companion);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$1);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$12);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i5))) {
                Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$13);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, composeUiNode$Companion$SetModifier$14);
            DurationKt.m729IconLabelWMdw5o4("Found on LRCLIB", "checkmark.seal", null, 13, FontWeight.SemiBold, theme.accent, 0L, composerImpl, 27696, 68);
            String trackName = onlineLyrics.trackName;
            Intrinsics.checkNotNullParameter(trackName, "trackName");
            String artistName = onlineLyrics.artistName;
            Intrinsics.checkNotNullParameter(artistName, "artistName");
            String albumName = onlineLyrics.albumName;
            Intrinsics.checkNotNullParameter(albumName, "albumName");
            List listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{trackName, artistName, albumName});
            ArrayList arrayList = new ArrayList();
            for (Object obj : listOf) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            ArrayList mutableList = CollectionsKt.toMutableList((Collection) arrayList);
            Double d = onlineLyrics.duration;
            if (d != null && d.doubleValue() > 0.0d) {
                mutableList.add(Lifecycles.getTimecode(d.doubleValue()));
            }
            TextKt.m227Text4IGK_g(CollectionsKt.joinToString$default(mutableList, " · ", null, null, null, 62), null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.getCaption(composerImpl), composerImpl, 0, 0, 65530);
            TextKt.m227Text4IGK_g("Check they're right before saving.", null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.getCaption(composerImpl), composerImpl, 6, 0, 65530);
            composerImpl.end(true);
            Arrangement$End$1 arrangement$End$12 = Arrangement.Start;
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(new Arrangement.SpacedAligned(10), Alignment.Companion.CenterVertically, composerImpl, 54);
            int i6 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl, companion);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$12);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope3, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i6))) {
                Scale$$ExternalSyntheticOutline0.m(i6, composerImpl, i6, composeUiNode$Companion$SetModifier$15);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier3, ComposeUiNode.Companion.SetModifier);
            String str = lyricsModel.isSaving() ? "Saving…" : "Save to Song";
            boolean isSaving = lyricsModel.isSaving();
            boolean z = !lyricsModel.isSaving();
            composerImpl.startReplaceGroup(942934978);
            boolean changedInstance = composerImpl.changedInstance(lyricsModel) | ((i3 & 112) == 32) | ((i3 & 896) == 256);
            Object rememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
            if (changedInstance || rememberedValue == neverEqualPolicy) {
                rememberedValue = new LyricsViewKt$$ExternalSyntheticLambda1(lyricsModel, onlineLyrics, track, 13);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            BusyButton(str, isSaving, null, z, (Function0) rememberedValue, composerImpl, 384);
            composerImpl.startReplaceGroup(942937556);
            boolean changedInstance2 = composerImpl.changedInstance(lyricsModel);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changedInstance2 || rememberedValue2 == neverEqualPolicy) {
                rememberedValue2 = new BitmapFactoryDecoder$$ExternalSyntheticLambda0(13, lyricsModel);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            DurationKt.ThemedButton("Discard", (Function0) rememberedValue2, null, null, ThemedButtonStyle.tinted, false, !lyricsModel.isSaving(), false, composerImpl, 24582, 172);
            composerImpl.end(true);
            String str2 = (String) lyricsModel.message$delegate.getValue();
            composerImpl.startReplaceGroup(-765089623);
            if (str2 != null) {
                TextKt.m227Text4IGK_g(str2, null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.getFootnote(composerImpl), composerImpl, 0, 0, 65530);
            }
            composerImpl.end(false);
            LyricsText(onlineLyrics.text, composerImpl, 0);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MenusKt$$ExternalSyntheticLambda2(i, 8, lyricsModel, onlineLyrics, track);
        }
    }

    public static final void LibraryHomeView(int i, ComposerImpl composerImpl) {
        boolean z;
        composerImpl.startRestartGroup(968494508);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            MediaLibrary library = App.getLibrary();
            Navigator navigator = (Navigator) composerImpl.consume(NavigatorKt.LocalNavigator);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (rememberedValue == obj) {
                rememberedValue = Transition$$ExternalSyntheticOutline0.m(AnchoredGroupPath.createCompositionCoroutineScope(composerImpl), composerImpl);
            }
            ContextScope contextScope = ((CompositionScopedCoroutineScopeCanceller) rememberedValue).coroutineScope;
            composerImpl.startReplaceGroup(-2023267617);
            Object rememberedValue2 = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
            if (rememberedValue2 == obj) {
                rememberedValue2 = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, neverEqualPolicy);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            MutableState mutableState = (MutableState) rememberedValue2;
            Object m = ErrorCode$EnumUnboxingLocalUtility.m(-2023265689, composerImpl, false);
            if (m == obj) {
                m = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
                composerImpl.updateRememberedValue(m);
            }
            MutableState mutableState2 = (MutableState) m;
            Object m2 = ErrorCode$EnumUnboxingLocalUtility.m(-2023261195, composerImpl, false);
            if (m2 == obj) {
                m2 = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
                composerImpl.updateRememberedValue(m2);
            }
            MutableState mutableState3 = (MutableState) m2;
            Object m3 = ErrorCode$EnumUnboxingLocalUtility.m(-2023255905, composerImpl, false);
            if (m3 == obj) {
                m3 = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, neverEqualPolicy);
                composerImpl.updateRememberedValue(m3);
            }
            MutableState mutableState4 = (MutableState) m3;
            composerImpl.end(false);
            composerImpl.startReplaceGroup(-582508660);
            Object obj2 = (Context) composerImpl.consume(AndroidCompositionLocals_androidKt.LocalContext);
            FragmentManager$FragmentIntentSenderContract fragmentManager$FragmentIntentSenderContract = new FragmentManager$FragmentIntentSenderContract(6);
            composerImpl.startReplaceGroup(1277205355);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (rememberedValue3 == obj) {
                rememberedValue3 = new ID3TagWriter$$ExternalSyntheticLambda3(23);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            composerImpl.end(false);
            Object rememberLauncherForActivityResult = TsUtil.rememberLauncherForActivityResult(fragmentManager$FragmentIntentSenderContract, (Function1) rememberedValue3, composerImpl, 48);
            composerImpl.startReplaceGroup(1277207387);
            boolean changedInstance = composerImpl.changedInstance(rememberLauncherForActivityResult) | composerImpl.changedInstance(obj2);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue4 == obj) {
                rememberedValue4 = new MenusKt$$ExternalSyntheticLambda0(rememberLauncherForActivityResult, 15, obj2);
                composerImpl.updateRememberedValue(rememberedValue4);
            }
            Function0 function0 = (Function0) rememberedValue4;
            composerImpl.end(false);
            composerImpl.end(false);
            FragmentManager$FragmentIntentSenderContract fragmentManager$FragmentIntentSenderContract2 = new FragmentManager$FragmentIntentSenderContract(1);
            composerImpl.startReplaceGroup(-2023242550);
            boolean changedInstance2 = composerImpl.changedInstance(library);
            Object rememberedValue5 = composerImpl.rememberedValue();
            if (changedInstance2 || rememberedValue5 == obj) {
                rememberedValue5 = new LibraryHomeViewKt$$ExternalSyntheticLambda0(mutableState3, library, 0);
                composerImpl.updateRememberedValue(rememberedValue5);
            }
            composerImpl.end(false);
            ManagedActivityResultLauncher rememberLauncherForActivityResult2 = TsUtil.rememberLauncherForActivityResult(fragmentManager$FragmentIntentSenderContract2, (Function1) rememberedValue5, composerImpl, 0);
            FragmentManager$FragmentIntentSenderContract fragmentManager$FragmentIntentSenderContract3 = new FragmentManager$FragmentIntentSenderContract(2);
            composerImpl.startReplaceGroup(-2023208522);
            boolean changedInstance3 = composerImpl.changedInstance(library);
            Object rememberedValue6 = composerImpl.rememberedValue();
            if (changedInstance3 || rememberedValue6 == obj) {
                rememberedValue6 = new LibraryHomeViewKt$$ExternalSyntheticLambda0(library, mutableState3, 1);
                composerImpl.updateRememberedValue(rememberedValue6);
            }
            composerImpl.end(false);
            ManagedActivityResultLauncher rememberLauncherForActivityResult3 = TsUtil.rememberLauncherForActivityResult(fragmentManager$FragmentIntentSenderContract3, (Function1) rememberedValue6, composerImpl, 0);
            composerImpl.startReplaceGroup(-2023162443);
            Object rememberedValue7 = composerImpl.rememberedValue();
            if (rememberedValue7 == obj) {
                rememberedValue7 = AnchoredGroupPath.derivedStateOf(new BrowseViewsKt$$ExternalSyntheticLambda7(library, 14));
                composerImpl.updateRememberedValue(rememberedValue7);
            }
            composerImpl.end(false);
            Bitmaps.m661ThemedScaffoldFItCLgY("Library", null, true, null, null, null, ThreadMap_jvmKt.rememberComposableLambda(1005354680, new SearchViewKt$SearchView$4(rememberLauncherForActivityResult2, rememberLauncherForActivityResult3, mutableState3, mutableState4, mutableState2, library, navigator, contextScope), composerImpl), null, 0L, ThreadMap_jvmKt.rememberComposableLambda(301778666, new ListsKt$PickerRow$4(library.isScanning(), (State) rememberedValue7, rememberLauncherForActivityResult2, mutableState3, mutableState4, function0, library, mutableState), composerImpl), composerImpl, 806879622, 442);
            composerImpl.startReplaceGroup(-2023056713);
            if (((Boolean) mutableState.getValue()).booleanValue()) {
                composerImpl.startReplaceGroup(-2023054916);
                Object rememberedValue8 = composerImpl.rememberedValue();
                if (rememberedValue8 == obj) {
                    rememberedValue8 = new ListsKt$$ExternalSyntheticLambda14(mutableState, 18);
                    composerImpl.updateRememberedValue(rememberedValue8);
                }
                z = false;
                composerImpl.end(false);
                DurationKt.DuplicateReviewSheet((Function0) rememberedValue8, composerImpl, 6);
            } else {
                z = false;
            }
            composerImpl.end(z);
            String str = (String) mutableState2.getValue();
            composerImpl.startReplaceGroup(-2023053152);
            if (str != null) {
                composerImpl.startReplaceGroup(-1086258380);
                Object rememberedValue9 = composerImpl.rememberedValue();
                if (rememberedValue9 == obj) {
                    rememberedValue9 = new ListsKt$$ExternalSyntheticLambda14(mutableState2, 19);
                    composerImpl.updateRememberedValue(rememberedValue9);
                }
                composerImpl.end(z);
                DialogsKt.ThemedAlert("Sonora Folder", str, null, (Function0) rememberedValue9, composerImpl, 3078, 4);
            }
            composerImpl.end(z);
            Pair pair = (Pair) mutableState3.getValue();
            composerImpl.startReplaceGroup(-2023048321);
            if (pair != null) {
                String str2 = (String) pair.first;
                String str3 = (String) pair.second;
                composerImpl.startReplaceGroup(-1086253580);
                Object rememberedValue10 = composerImpl.rememberedValue();
                if (rememberedValue10 == obj) {
                    rememberedValue10 = new ListsKt$$ExternalSyntheticLambda14(mutableState3, 20);
                    composerImpl.updateRememberedValue(rememberedValue10);
                }
                composerImpl.end(z);
                DialogsKt.ThemedAlert(str2, str3, null, (Function0) rememberedValue10, composerImpl, 3072, 4);
            }
            composerImpl.end(z);
            if (((Boolean) mutableState4.getValue()).booleanValue()) {
                composerImpl.startReplaceGroup(-2023041191);
                Object rememberedValue11 = composerImpl.rememberedValue();
                if (rememberedValue11 == obj) {
                    rememberedValue11 = new ListsKt$$ExternalSyntheticLambda14(mutableState4, 21);
                    composerImpl.updateRememberedValue(rememberedValue11);
                }
                composerImpl.end(z);
                Okio.StorageAccessAlert(function0, (Function0) rememberedValue11, composerImpl, 48);
            }
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MainActivityKt$$ExternalSyntheticLambda0(i, 16);
        }
    }

    public static final void LibraryHomeView$lambda$11(MutableState mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    public static final void LyricsText(String str, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-1600885138);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            SimpleLayoutKt.SelectionContainer(null, ThreadMap_jvmKt.rememberComposableLambda(1795557329, new ListsKt$ChoiceDialog$3(str, 8), composerImpl), composerImpl, 48, 1);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new LyricsViewKt$$ExternalSyntheticLambda3(i, 0, str);
        }
    }

    public static final void LyricsView(Function0 onDismiss, ComposerImpl composerImpl, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        composerImpl.startRestartGroup(-1112959781);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(onDismiss) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            PlayerController player = App.getPlayer();
            composerImpl.startReplaceGroup(1227631494);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (rememberedValue == obj) {
                rememberedValue = new LyricsModel();
                composerImpl.updateRememberedValue(rememberedValue);
            }
            LyricsModel lyricsModel = (LyricsModel) rememberedValue;
            composerImpl.end(false);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (rememberedValue2 == obj) {
                rememberedValue2 = Transition$$ExternalSyntheticOutline0.m(AnchoredGroupPath.createCompositionCoroutineScope(composerImpl), composerImpl);
            }
            ContextScope contextScope = ((CompositionScopedCoroutineScopeCanceller) rememberedValue2).coroutineScope;
            Track currentTrack = player.getCurrentTrack();
            composerImpl.startReplaceGroup(1227637746);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (rememberedValue3 == obj) {
                rememberedValue3 = AnchoredGroupPath.mutableStateOf(currentTrack != null ? currentTrack.id : null, NeverEqualPolicy.INSTANCE$3);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            MutableState mutableState = (MutableState) rememberedValue3;
            composerImpl.end(false);
            String str = currentTrack != null ? currentTrack.id : null;
            composerImpl.startReplaceGroup(1227640044);
            boolean changed = composerImpl.changed(currentTrack) | composerImpl.changedInstance(lyricsModel);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (changed || rememberedValue4 == obj) {
                rememberedValue4 = new LyricsViewKt$LyricsView$1$1(currentTrack, lyricsModel, mutableState, null);
                composerImpl.updateRememberedValue(rememberedValue4);
            }
            composerImpl.end(false);
            AnchoredGroupPath.LaunchedEffect(composerImpl, str, (Function2) rememberedValue4);
            Collections.ThemedSheet(onDismiss, null, SheetDetents.mediumLarge, false, "Lyrics", null, null, "Done", false, false, null, null, null, false, false, ThreadMap_jvmKt.rememberComposableLambda(1371706702, new MenusKt$ThemedMenu$1(currentTrack, lyricsModel, contextScope, 8), composerImpl), composerImpl, (i2 & 14) | 12607872, 196608, 32618);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DspEntryKt$$ExternalSyntheticLambda0(onDismiss, i, 7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void NavRow(String str, String str2, String str3, String str4, Function0 function0, Function0 function02, ComposerImpl composerImpl, int i, int i2) {
        int i3;
        String str5;
        int i4;
        Function0 function03;
        Function0 function04;
        String str6;
        Function0 function05;
        RecomposeScopeImpl endRestartGroup;
        composerImpl.startRestartGroup(1143618914);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerImpl.changed(str3) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            str5 = str4;
            i3 |= composerImpl.changed(str5) ? 2048 : 1024;
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                function03 = function0;
                i3 |= composerImpl.changedInstance(function03) ? 16384 : 8192;
                if ((196608 & i) == 0) {
                    i3 |= composerImpl.changedInstance(function02) ? 131072 : 65536;
                }
                if ((74899 & i3) == 74898 || !composerImpl.getSkipping()) {
                    String str7 = i5 != 0 ? null : str5;
                    if (i4 != 0) {
                        composerImpl.startReplaceGroup(-1400920421);
                        Object rememberedValue = composerImpl.rememberedValue();
                        if (rememberedValue == Composer$Companion.Empty) {
                            rememberedValue = new App$$ExternalSyntheticLambda3(24);
                            composerImpl.updateRememberedValue(rememberedValue);
                        }
                        composerImpl.end(false);
                        function04 = (Function0) rememberedValue;
                    } else {
                        function04 = function03;
                    }
                    DurationKt.PlainButton(function02, SizeKt.FillWholeMaxWidth, false, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(0), ThreadMap_jvmKt.rememberComposableLambda(-48200744, new EqualizerViewKt$BandDetail$2((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme), str, str3, str7, function04, str2), composerImpl), composerImpl, ((i3 >> 15) & 14) | 24624, 4);
                    str6 = str7;
                    function05 = function04;
                } else {
                    composerImpl.skipToGroupEnd();
                    function05 = function03;
                    str6 = str5;
                }
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.block = new ListsKt$$ExternalSyntheticLambda9(str, str2, str3, str6, function05, function02, i, i2);
                    return;
                }
                return;
            }
            function03 = function0;
            if ((196608 & i) == 0) {
            }
            if ((74899 & i3) == 74898) {
            }
            if (i5 != 0) {
            }
            if (i4 != 0) {
            }
            DurationKt.PlainButton(function02, SizeKt.FillWholeMaxWidth, false, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(0), ThreadMap_jvmKt.rememberComposableLambda(-48200744, new EqualizerViewKt$BandDetail$2((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme), str, str3, str7, function04, str2), composerImpl), composerImpl, ((i3 >> 15) & 14) | 24624, 4);
            str6 = str7;
            function05 = function04;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        str5 = str4;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        function03 = function0;
        if ((196608 & i) == 0) {
        }
        if ((74899 & i3) == 74898) {
        }
        if (i5 != 0) {
        }
        if (i4 != 0) {
        }
        DurationKt.PlainButton(function02, SizeKt.FillWholeMaxWidth, false, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(0), ThreadMap_jvmKt.rememberComposableLambda(-48200744, new EqualizerViewKt$BandDetail$2((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme), str, str3, str7, function04, str2), composerImpl), composerImpl, ((i3 >> 15) & 14) | 24624, 4);
        str6 = str7;
        function05 = function04;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    public static final void QuickActions(int i, ComposerImpl composerImpl) {
        int i2 = 1;
        composerImpl.startRestartGroup(512783193);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            MediaLibrary library = App.getLibrary();
            PlayerController player = App.getPlayer();
            Object settings = App.getSettings();
            Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
            Arrangement.SpacedAligned spacedAligned = new Arrangement.SpacedAligned(10);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(spacedAligned, Alignment.Companion.Top, composerImpl, 6);
            int i3 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, companion);
            ComposeUiNode.Companion.getClass();
            Function0 function0 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(function0);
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
            Modifier weight = rowScopeInstance.weight(companion, 1.0f, true);
            composerImpl.startReplaceGroup(1172226147);
            boolean changedInstance = composerImpl.changedInstance(library) | composerImpl.changedInstance(settings) | composerImpl.changedInstance(player);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (changedInstance || rememberedValue == obj) {
                rememberedValue = new LyricsViewKt$$ExternalSyntheticLambda1(library, settings, player, 3);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            ActionButton("Shuffle All", "shuffle", weight, (Function0) rememberedValue, composerImpl, 54);
            Modifier weight2 = rowScopeInstance.weight(companion, 1.0f, true);
            composerImpl.startReplaceGroup(1172235572);
            boolean changedInstance2 = composerImpl.changedInstance(player) | composerImpl.changedInstance(library);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changedInstance2 || rememberedValue2 == obj) {
                rememberedValue2 = new QueueViewKt$$ExternalSyntheticLambda9(player, library, i2);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            ActionButton("Recently Added", "clock.arrow.circlepath", weight2, (Function0) rememberedValue2, composerImpl, 54);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MainActivityKt$$ExternalSyntheticLambda0(i, 15);
        }
    }

    public static final void RecentSection(int i, ComposerImpl composerImpl) {
        int i2 = 12;
        int i3 = 11;
        composerImpl.startRestartGroup(-116825353);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            MediaLibrary library = App.getLibrary();
            PlayerController player = App.getPlayer();
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            composerImpl.startReplaceGroup(1780995643);
            Object rememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
            if (rememberedValue == neverEqualPolicy) {
                rememberedValue = AnchoredGroupPath.derivedStateOf(new BrowseViewsKt$$ExternalSyntheticLambda7(library, i3));
                composerImpl.updateRememberedValue(rememberedValue);
            }
            State state = (State) rememberedValue;
            composerImpl.end(false);
            if (((List) state.getValue()).isEmpty()) {
                RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.block = new MainActivityKt$$ExternalSyntheticLambda0(i, i3);
                    return;
                }
                return;
            }
            Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
            Arrangement.SpacedAligned spacedAligned = new Arrangement.SpacedAligned(10);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(spacedAligned, Alignment.Companion.Start, composerImpl, 6);
            int i4 = composerImpl.compoundKeyHash;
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
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i4))) {
                Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            ComponentsKt.SectionHeader("Recently Played", null, null, null, null, composerImpl, 6);
            Arrangement.SpacedAligned spacedAligned2 = new Arrangement.SpacedAligned(12);
            composerImpl.startReplaceGroup(1431140823);
            boolean changedInstance = composerImpl.changedInstance(player) | composerImpl.changed(theme);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue2 == neverEqualPolicy) {
                rememberedValue2 = new DialogsKt$$ExternalSyntheticLambda8(state, player, theme, 8);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            IntSizeKt.LazyRow(null, null, null, false, spacedAligned2, null, null, false, (Function1) rememberedValue2, composerImpl, 24576);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup2 = composerImpl.endRestartGroup();
        if (endRestartGroup2 != null) {
            endRestartGroup2.block = new MainActivityKt$$ExternalSyntheticLambda0(i, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0045  */
    /* renamed from: SFIcon-_UE9MAk, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m657SFIcon_UE9MAk(final String name, Modifier modifier, float f, long j, String str, ComposerImpl composerImpl, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        float f2;
        long j2;
        int i5;
        String str2;
        Modifier modifier3;
        long j3;
        String str3;
        float f3;
        ImageVector imageVector;
        final Modifier modifier4;
        final float f4;
        final String str4;
        final long j4;
        RecomposeScopeImpl endRestartGroup;
        int i6;
        Intrinsics.checkNotNullParameter(name, "name");
        composerImpl.startRestartGroup(-714893079);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(name) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= composerImpl.changed(modifier2) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                f2 = f;
                i3 |= composerImpl.changed(f2) ? 256 : 128;
                if ((i & 3072) == 0) {
                    if ((i2 & 8) == 0) {
                        j2 = j;
                        if (composerImpl.changed(j2)) {
                            i6 = 2048;
                            i3 |= i6;
                        }
                    } else {
                        j2 = j;
                    }
                    i6 = 1024;
                    i3 |= i6;
                } else {
                    j2 = j;
                }
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    str2 = str;
                    i3 |= composerImpl.changed(str2) ? 16384 : 8192;
                    if ((i3 & 9363) == 9362 || !composerImpl.getSkipping()) {
                        composerImpl.startDefaults();
                        if ((i & 1) != 0 || composerImpl.getDefaultsInvalid()) {
                            Modifier modifier5 = i7 == 0 ? Modifier.Companion.$$INSTANCE : modifier2;
                            float f5 = i4 == 0 ? 24 : f2;
                            if ((i2 & 8) != 0) {
                                i3 &= -7169;
                                j2 = ((Color) composerImpl.consume(ContentColorKt.LocalContentColor)).value;
                            }
                            if (i5 == 0) {
                                modifier3 = modifier5;
                                f3 = f5;
                                j3 = j2;
                                str3 = null;
                            } else {
                                modifier3 = modifier5;
                                j3 = j2;
                                str3 = str2;
                                f3 = f5;
                            }
                        } else {
                            composerImpl.skipToGroupEnd();
                            if ((i2 & 8) != 0) {
                                i3 &= -7169;
                            }
                            modifier3 = modifier2;
                            j3 = j2;
                            str3 = str2;
                            f3 = f2;
                        }
                        composerImpl.endDefaults();
                        if (name.length() != 0) {
                            imageVector = (ImageVector) SFSymbols.blank$delegate.getValue();
                        } else {
                            Function0 function0 = (Function0) ((Map) SFSymbols.byName$delegate.getValue()).get(name);
                            imageVector = function0 != null ? (ImageVector) function0.invoke() : null;
                            if (imageVector == null) {
                                imageVector = IntSizeKt.getCircle();
                            }
                        }
                        IconKt.m209Iconww6aTOc(imageVector, str3, SizeKt.m103size3ABfNKs(modifier3, f3), j3, composerImpl, ((i3 >> 9) & 112) | (i3 & 7168));
                        modifier4 = modifier3;
                        f4 = f3;
                        str4 = str3;
                        j4 = j3;
                    } else {
                        composerImpl.skipToGroupEnd();
                        modifier4 = modifier2;
                        f4 = f2;
                        j4 = j2;
                        str4 = str2;
                    }
                    endRestartGroup = composerImpl.endRestartGroup();
                    if (endRestartGroup == null) {
                        endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.common.SFSymbolsKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                                String str5 = str4;
                                Dimension.m657SFIcon_UE9MAk(name, modifier4, f4, j4, str5, (ComposerImpl) obj, updateChangedFlags, i2);
                                return Unit.INSTANCE;
                            }
                        };
                        return;
                    }
                    return;
                }
                str2 = str;
                if ((i3 & 9363) == 9362) {
                }
                composerImpl.startDefaults();
                if ((i & 1) != 0) {
                }
                if (i7 == 0) {
                }
                if (i4 == 0) {
                }
                if ((i2 & 8) != 0) {
                }
                if (i5 == 0) {
                }
                composerImpl.endDefaults();
                if (name.length() != 0) {
                }
                IconKt.m209Iconww6aTOc(imageVector, str3, SizeKt.m103size3ABfNKs(modifier3, f3), j3, composerImpl, ((i3 >> 9) & 112) | (i3 & 7168));
                modifier4 = modifier3;
                f4 = f3;
                str4 = str3;
                j4 = j3;
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            f2 = f;
            if ((i & 3072) == 0) {
            }
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            str2 = str;
            if ((i3 & 9363) == 9362) {
            }
            composerImpl.startDefaults();
            if ((i & 1) != 0) {
            }
            if (i7 == 0) {
            }
            if (i4 == 0) {
            }
            if ((i2 & 8) != 0) {
            }
            if (i5 == 0) {
            }
            composerImpl.endDefaults();
            if (name.length() != 0) {
            }
            IconKt.m209Iconww6aTOc(imageVector, str3, SizeKt.m103size3ABfNKs(modifier3, f3), j3, composerImpl, ((i3 >> 9) & 112) | (i3 & 7168));
            modifier4 = modifier3;
            f4 = f3;
            str4 = str3;
            j4 = j3;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        f2 = f;
        if ((i & 3072) == 0) {
        }
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        str2 = str;
        if ((i3 & 9363) == 9362) {
        }
        composerImpl.startDefaults();
        if ((i & 1) != 0) {
        }
        if (i7 == 0) {
        }
        if (i4 == 0) {
        }
        if ((i2 & 8) != 0) {
        }
        if (i5 == 0) {
        }
        composerImpl.endDefaults();
        if (name.length() != 0) {
        }
        IconKt.m209Iconww6aTOc(imageVector, str3, SizeKt.m103size3ABfNKs(modifier3, f3), j3, composerImpl, ((i3 >> 9) & 112) | (i3 & 7168));
        modifier4 = modifier3;
        f4 = f3;
        str4 = str3;
        j4 = j3;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void ScanBanner(int i, ComposerImpl composerImpl) {
        composerImpl.startRestartGroup(741520082);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            MediaLibrary library = App.getLibrary();
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Modifier m90padding3ABfNKs = OffsetKt.m90padding3ABfNKs(DurationKt.m740cardBackgroundwH6b6FI$default(SizeKt.FillWholeMaxWidth, theme), 12);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl, 0);
            int i2 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m90padding3ABfNKs);
            ComposeUiNode.Companion.getClass();
            Function0 function0 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(function0);
            } else {
                composerImpl.useNode();
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$12);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i2))) {
                Scale$$ExternalSyntheticOutline0.m(i2, composerImpl, i2, composeUiNode$Companion$SetModifier$13);
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetModifier;
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, composeUiNode$Companion$SetModifier$14);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
            int i3 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, companion);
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
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            DurationKt.m735ThemedSpinnerFNF3uiM(null, true, 0L, composerImpl, 48, 5);
            OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(8));
            TextKt.m227Text4IGK_g("Scanning…", rowScopeInstance.weight(companion, 1.0f, true), theme.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(13, FontWeight.SemiBold, false, composerImpl, 4), composerImpl, 6, 0, 65528);
            composerImpl.startReplaceGroup(-1198101055);
            boolean changedInstance = composerImpl.changedInstance(library);
            Object rememberedValue = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new BrowseViewsKt$$ExternalSyntheticLambda7(library, 12);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            DurationKt.PlainButton((Function0) rememberedValue, null, false, null, ThreadMap_jvmKt.rememberComposableLambda(395394434, new DuplicatesViewKt$Ask$6$3(theme, 2), composerImpl), composerImpl, 24576, 14);
            composerImpl.end(true);
            float f = 6;
            OffsetKt.Spacer(composerImpl, SizeKt.m97height3ABfNKs(companion, f));
            DurationKt.m733ThemedProgressBarEfRbmQ0(library.scanProgress$delegate.getDoubleValue(), null, 0.0f, 0L, composerImpl, 0);
            OffsetKt.Spacer(composerImpl, SizeKt.m97height3ABfNKs(companion, f));
            TextKt.m227Text4IGK_g((String) library.scanStatus$delegate.getValue(), null, theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(11, null, false, composerImpl, 6), composerImpl, 0, 3120, 55290);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MainActivityKt$$ExternalSyntheticLambda0(i, 13);
        }
    }

    public static final void StatsFooter(int i, ComposerImpl composerImpl) {
        composerImpl.startRestartGroup(1890095751);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            MediaLibrary library = App.getLibrary();
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            composerImpl.startReplaceGroup(-731068487);
            Object rememberedValue = composerImpl.rememberedValue();
            if (rememberedValue == Composer$Companion.Empty) {
                rememberedValue = AnchoredGroupPath.derivedStateOf(new BrowseViewsKt$$ExternalSyntheticLambda7(library, 13));
                composerImpl.updateRememberedValue(rememberedValue);
            }
            State state = (State) rememberedValue;
            composerImpl.end(false);
            int size = ((List) library.lastScanSkipped$delegate.getValue()).size();
            Modifier m94paddingqDBjuR0$default = OffsetKt.m94paddingqDBjuR0$default(SizeKt.FillWholeMaxWidth, 0.0f, 6, 0.0f, 0.0f, 13);
            BiasAlignment.Horizontal horizontal = Alignment.Companion.CenterHorizontally;
            Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(new Arrangement.SpacedAligned(3), horizontal, composerImpl, 54);
            int i2 = composerImpl.compoundKeyHash;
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
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i2))) {
                Scale$$ExternalSyntheticOutline0.m(i2, composerImpl, i2, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            TextKt.m227Text4IGK_g((String) state.getValue(), null, theme.textSecondary, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 0, false, 0, 0, null, ImageLoaders.system(11, null, false, composerImpl, 6), composerImpl, 0, 0, 65018);
            composerImpl.startReplaceGroup(764093066);
            if (size > 0) {
                TextKt.m227Text4IGK_g(ErrorCode$EnumUnboxingLocalUtility.m(" file(s) skipped — format not supported by Android", size), null, theme.textSecondary, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 0, false, 0, 0, null, ImageLoaders.system(11, null, false, composerImpl, 6), composerImpl, 0, 0, 65018);
            }
            composerImpl.end(false);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MainActivityKt$$ExternalSyntheticLambda0(i, 14);
        }
    }

    public static final void access$LibraryHomeView$showFolderPicker(ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, MutableState mutableState2) {
        StorageGate storageGate = StorageGate.INSTANCE;
        StorageGate.refresh();
        if (!StorageGate.getGranted()) {
            LibraryHomeView$lambda$11(mutableState2, true);
            return;
        }
        Object obj = Unit.INSTANCE;
        try {
            managedActivityResultLauncher.launch(null);
        } catch (Throwable th) {
            obj = ResultKt.createFailure(th);
        }
        if (obj instanceof Result.Failure) {
            mutableState.setValue(new Pair("Add Folder", "This phone has no file manager that can pick a folder."));
        }
    }

    public static final void access$checkHyphenAt(String str, int i) {
        if (str.charAt(i) == '-') {
            return;
        }
        throw new IllegalArgumentException(("Expected '-' (hyphen) at index 8, but was " + str.charAt(i)).toString());
    }

    public static final void access$formatBytesInto(long j, byte[] bArr, int i, int i2) {
        int i3 = (i2 * 2) + i;
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = HexExtensionsKt.BYTE_TO_LOWER_CASE_HEX_DIGITS[(int) (255 & j)];
            bArr[i3 - 1] = (byte) i5;
            i3 -= 2;
            bArr[i3] = (byte) (i5 >> 8);
            j >>= 8;
        }
    }

    public static final void copyChildren(VectorGroup vectorGroup, ImageVector.Builder builder) {
        Iterator it;
        ImageVector.Builder builder2 = builder;
        vectorGroup.getClass();
        Iterator it2 = vectorGroup.children.iterator();
        while (it2.hasNext()) {
            VectorNode vectorNode = (VectorNode) it2.next();
            boolean z = vectorNode instanceof VectorPath;
            ArrayList arrayList = builder2.nodes;
            if (z) {
                VectorPath vectorPath = (VectorPath) vectorNode;
                ArrayList arrayList2 = vectorPath.pathData;
                if (builder2.isConsumed) {
                    TsUtil.throwIllegalStateException("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                    throw null;
                }
                it = it2;
                ((ImageVector.Builder.GroupParams) arrayList.get(arrayList.size() - 1)).children.add(new VectorPath(vectorPath.name, arrayList2, vectorPath.pathFillType, vectorPath.fill, vectorPath.fillAlpha, vectorPath.stroke, vectorPath.strokeAlpha, vectorPath.strokeLineWidth, vectorPath.strokeLineCap, vectorPath.strokeLineJoin, vectorPath.strokeLineMiter, vectorPath.trimPathStart, vectorPath.trimPathEnd, vectorPath.trimPathOffset));
                builder2 = builder;
            } else {
                it = it2;
                if (!(vectorNode instanceof VectorGroup)) {
                    throw new HttpException();
                }
                VectorGroup vectorGroup2 = (VectorGroup) vectorNode;
                String str = vectorGroup2.name;
                builder2 = builder;
                if (builder2.isConsumed) {
                    TsUtil.throwIllegalStateException("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                    throw null;
                }
                arrayList.add(new ImageVector.Builder.GroupParams(str, vectorGroup2.rotation, vectorGroup2.pivotX, vectorGroup2.pivotY, vectorGroup2.scaleX, vectorGroup2.scaleY, vectorGroup2.translationX, vectorGroup2.translationY, vectorGroup2.clipPathData, 512));
                copyChildren(vectorGroup2, builder2);
                builder.clearGroup();
            }
            it2 = it;
        }
    }

    public static boolean equal(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static List listOf(Object obj) {
        List singletonList = java.util.Collections.singletonList(obj);
        Intrinsics.checkNotNullExpressionValue(singletonList, "singletonList(...)");
        return singletonList;
    }

    public static String pathFromDocumentId$app_release(String str, String str2, String str3) {
        if (!Intrinsics.areEqual(str, "com.android.externalstorage.documents")) {
            if (Intrinsics.areEqual(str, "com.android.providers.downloads.documents") && StringsKt__StringsJVMKt.startsWith(str2, "raw:/", false)) {
                return StringsKt.removePrefix(str2, "raw:");
            }
            return null;
        }
        String substringBefore$default = StringsKt.substringBefore$default(str2, ':');
        String substringAfter = StringsKt.substringAfter(str2, ':', "");
        if (substringBefore$default.length() == 0 || StringsKt.contains$default(substringBefore$default, '/')) {
            return null;
        }
        if (!substringBefore$default.equalsIgnoreCase("primary")) {
            str3 = "/storage/".concat(substringBefore$default);
        }
        return substringAfter.length() == 0 ? str3 : ErrorCode$EnumUnboxingLocalUtility.m(str3, "/", substringAfter);
    }

    public static final boolean permitsRequestBody(String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        return (method.equals("GET") || method.equals("HEAD")) ? false : true;
    }

    public static String pin(X509Certificate x509Certificate) {
        StringBuilder sb = new StringBuilder("sha256/");
        ByteString byteString = ByteString.EMPTY;
        byte[] encoded = x509Certificate.getPublicKey().getEncoded();
        Intrinsics.checkNotNullExpressionValue(encoded, "publicKey.encoded");
        int length = encoded.length;
        int i = 0;
        Contexts.checkOffsetAndCount(encoded.length, 0, length);
        ByteString digest$okio = new ByteString(ArraysKt.copyOfRange(encoded, 0, length)).digest$okio("SHA-256");
        byte[] map = Base64.BASE64;
        byte[] bArr = digest$okio.data;
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        byte[] bArr2 = new byte[((bArr.length + 2) / 3) * 4];
        int length2 = bArr.length - (bArr.length % 3);
        int i2 = 0;
        while (i < length2) {
            byte b = bArr[i];
            int i3 = i + 2;
            byte b2 = bArr[i + 1];
            i += 3;
            byte b3 = bArr[i3];
            bArr2[i2] = map[(b & 255) >> 2];
            bArr2[i2 + 1] = map[((b & 3) << 4) | ((b2 & 255) >> 4)];
            int i4 = i2 + 3;
            bArr2[i2 + 2] = map[((b2 & 15) << 2) | ((b3 & 255) >> 6)];
            i2 += 4;
            bArr2[i4] = map[b3 & 63];
        }
        int length3 = bArr.length - length2;
        if (length3 == 1) {
            byte b4 = bArr[i];
            bArr2[i2] = map[(b4 & 255) >> 2];
            bArr2[1 + i2] = map[(b4 & 3) << 4];
            bArr2[2 + i2] = 61;
            bArr2[i2 + 3] = 61;
        } else if (length3 == 2) {
            int i5 = i + 1;
            byte b5 = bArr[i];
            byte b6 = bArr[i5];
            bArr2[i2] = map[(b5 & 255) >> 2];
            bArr2[1 + i2] = map[((b5 & 3) << 4) | ((b6 & 255) >> 4)];
            bArr2[i2 + 2] = map[(b6 & 15) << 2];
            bArr2[i2 + 3] = 61;
        }
        sb.append(new String(bArr2, Charsets.UTF_8));
        return sb.toString();
    }

    public static void terminateCollectionToArray(int i, Object[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        if (i < array.length) {
            array[i] = null;
        }
    }

    public static void writeBundle(Parcel parcel, int i, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int zza = zza(parcel, i);
        parcel.writeBundle(bundle);
        zzb(parcel, zza);
    }

    public static void writeParcelable(Parcel parcel, int i, Parcelable parcelable, int i2) {
        if (parcelable == null) {
            return;
        }
        int zza = zza(parcel, i);
        parcelable.writeToParcel(parcel, i2);
        zzb(parcel, zza);
    }

    public static void writeString(Parcel parcel, int i, String str) {
        if (str == null) {
            return;
        }
        int zza = zza(parcel, i);
        parcel.writeString(str);
        zzb(parcel, zza);
    }

    public static void writeTypedArray(Parcel parcel, int i, Parcelable[] parcelableArr, int i2) {
        if (parcelableArr == null) {
            return;
        }
        int zza = zza(parcel, i);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int dataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int dataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i2);
                int dataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(dataPosition);
                parcel.writeInt(dataPosition3 - dataPosition2);
                parcel.setDataPosition(dataPosition3);
            }
        }
        zzb(parcel, zza);
    }

    public static void writeTypedList(Parcel parcel, int i, List list) {
        if (list == null) {
            return;
        }
        int zza = zza(parcel, i);
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            Parcelable parcelable = (Parcelable) list.get(i2);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int dataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int dataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, 0);
                int dataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(dataPosition);
                parcel.writeInt(dataPosition3 - dataPosition2);
                parcel.setDataPosition(dataPosition3);
            }
        }
        zzb(parcel, zza);
    }

    public static int zza(Parcel parcel, int i) {
        parcel.writeInt(i | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static void zzb(Parcel parcel, int i) {
        int dataPosition = parcel.dataPosition();
        parcel.setDataPosition(i - 4);
        parcel.writeInt(dataPosition - i);
        parcel.setDataPosition(dataPosition);
    }

    public static void zzc(Parcel parcel, int i, int i2) {
        parcel.writeInt(i | (i2 << 16));
    }

    public abstract boolean casListeners(AbstractFuture abstractFuture, AbstractFuture.Listener listener, AbstractFuture.Listener listener2);

    public abstract boolean casValue(AbstractFuture abstractFuture, Object obj, Object obj2);

    public abstract boolean casWaiters(AbstractFuture abstractFuture, AbstractFuture.Waiter waiter, AbstractFuture.Waiter waiter2);

    public abstract AbstractFuture.Listener gasListeners(AbstractFuture abstractFuture);

    public abstract AbstractFuture.Waiter gasWaiters(AbstractFuture abstractFuture);

    public abstract void putNext(AbstractFuture.Waiter waiter, AbstractFuture.Waiter waiter2);

    public abstract void putThread(AbstractFuture.Waiter waiter, Thread thread);
}
