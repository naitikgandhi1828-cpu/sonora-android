package coil.util;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.media3.exoplayer.ExoPlayer$Builder$$ExternalSyntheticLambda4;
import coil.ImageLoaders;
import coil.size.Dimension;
import coil.util.Contexts;
import com.google.android.gms.internal.auth.zzdj;
import com.google.android.gms.internal.auth.zzdk;
import com.google.android.gms.internal.auth.zzdm;
import com.google.android.gms.signin.zaa;
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers$MemoizingSupplier;
import com.google.common.base.Suppliers$NonSerializableMemoizingSupplier;
import com.sonora.player.App;
import com.sonora.player.App$$ExternalSyntheticLambda3;
import com.sonora.player.MainActivityKt$$ExternalSyntheticLambda0;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.library.LibraryEnvironment$Companion$android$6;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.MetadataReader;
import com.sonora.player.ui.browse.BrowseLogic;
import com.sonora.player.ui.browse.SearchResults;
import com.sonora.player.ui.browse.SearchScope;
import com.sonora.player.ui.browse.SearchViewKt$SearchView$1$1;
import com.sonora.player.ui.browse.SearchViewKt$SearchView$3;
import com.sonora.player.ui.browse.SearchViewKt$SearchView$4;
import com.sonora.player.ui.browse.SongSelection;
import com.sonora.player.ui.browse.SongSelectionKt;
import com.sonora.player.ui.browse.TrackActions;
import com.sonora.player.ui.common.MenuBuilder$$ExternalSyntheticLambda0;
import com.sonora.player.ui.common.SFSymbols$$ExternalSyntheticLambda10;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.dsp.DspEntryKt$$ExternalSyntheticLambda0;
import com.sonora.player.ui.nav.Navigator;
import com.sonora.player.ui.nav.NavigatorKt;
import com.sonora.player.ui.tags.TagEditTarget;
import com.sonora.player.ui.tags.TagsEntryKt$$ExternalSyntheticLambda0;
import java.io.File;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.AbstractMutableList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.reflect.KClass;
import kotlin.sequences.SequenceBuilderIterator;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.time.DurationKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.SerialDescriptorForNullable;
import okhttp3.Headers;
import okhttp3.internal.Util;
import okio.Okio;
import okio.internal.ZipFilesKt;

/* renamed from: coil.util.-Contexts, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class Contexts {
    public static final void LyricsSheet(Function0 onDismiss, ComposerImpl composerImpl, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        composerImpl.startRestartGroup(359434923);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(onDismiss) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Dimension.LyricsView(onDismiss, composerImpl, i2 & 14);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DspEntryKt$$ExternalSyntheticLambda0(onDismiss, i, 8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00f5, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r34.rememberedValue(), java.lang.Integer.valueOf(r2)) == false) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d2  */
    /* renamed from: PlayerIconButton-MVUSPp8, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m664PlayerIconButtonMVUSPp8(final String str, final float f, final long j, Modifier modifier, float f2, final String str2, final Function0 onClick, ComposerImpl composerImpl, final int i, final int i2) {
        int i3;
        float f3;
        int i4;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1;
        int i5;
        final float f4;
        final Modifier modifier2;
        RecomposeScopeImpl endRestartGroup;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        composerImpl.startRestartGroup(-903438969);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changed(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerImpl.changed(j) ? 256 : 128;
        }
        int i6 = i3 | 3072;
        int i7 = i2 & 16;
        if (i7 != 0) {
            i6 = i3 | 27648;
        } else if ((i & 24576) == 0) {
            f3 = f2;
            i6 |= composerImpl.changed(f3) ? 16384 : 8192;
            if ((196608 & i) == 0) {
                i6 |= composerImpl.changed(str2) ? 131072 : 65536;
            }
            if ((1572864 & i) == 0) {
                i6 |= composerImpl.changedInstance(onClick) ? 1048576 : 524288;
            }
            i4 = i6;
            if ((599187 & i4) == 599186 || !composerImpl.getSkipping()) {
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                if (i7 != 0) {
                    f3 = 44;
                }
                float f5 = f3;
                Modifier m103size3ABfNKs = SizeKt.m103size3ABfNKs(companion, f);
                BiasAlignment biasAlignment = Alignment.Companion.Center;
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                int i8 = composerImpl.compoundKeyHash;
                PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m103size3ABfNKs);
                ComposeUiNode.Companion.getClass();
                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                composerImpl.startReusableNode();
                if (composerImpl.inserting) {
                    composerImpl.useNode();
                } else {
                    composerImpl.createNode(layoutNode$Companion$Constructor$1);
                }
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetMeasurePolicy;
                AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$12);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$13);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetCompositeKeyHash;
                if (composerImpl.inserting) {
                    composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$12;
                } else {
                    composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$12;
                }
                Scale$$ExternalSyntheticOutline0.m(i8, composerImpl, i8, composeUiNode$Companion$SetModifier$14);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15 = ComposeUiNode.Companion.SetModifier;
                AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, composeUiNode$Companion$SetModifier$15);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$16 = composeUiNode$Companion$SetModifier$1;
                Modifier m38clickableXHw0xAI$default = ImageKt.m38clickableXHw0xAI$default(ClipKt.clip(SizeKt.m100requiredSize3ABfNKs(companion, Math.max(f5, f)), RoundedCornerShapeKt.CircleShape), false, null, new Role(0), onClick, 3);
                MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                i5 = composerImpl.compoundKeyHash;
                PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
                Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, m38clickableXHw0xAI$default);
                composerImpl.startReusableNode();
                if (composerImpl.inserting) {
                    composerImpl.useNode();
                } else {
                    composerImpl.createNode(layoutNode$Companion$Constructor$1);
                }
                AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy2, composeUiNode$Companion$SetModifier$16);
                AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$13);
                if (!composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i5))) {
                    Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$14);
                }
                AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, composeUiNode$Companion$SetModifier$15);
                int i9 = i4 << 3;
                Dimension.m657SFIcon_UE9MAk(str, null, f, j, str2, composerImpl, (i4 & 14) | (i9 & 896) | (i9 & 7168) | (57344 & (i4 >> 3)), 2);
                composerImpl.end(true);
                composerImpl.end(true);
                f4 = f5;
                modifier2 = companion;
            } else {
                composerImpl.skipToGroupEnd();
                modifier2 = modifier;
                f4 = f3;
            }
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.player.PlayerSupportKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                        String str3 = str;
                        Function0 function0 = onClick;
                        Contexts.m664PlayerIconButtonMVUSPp8(str3, f, j, modifier2, f4, str2, function0, (ComposerImpl) obj, updateChangedFlags, i2);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        f3 = f2;
        if ((196608 & i) == 0) {
        }
        if ((1572864 & i) == 0) {
        }
        i4 = i6;
        if ((599187 & i4) == 599186) {
        }
        Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
        if (i7 != 0) {
        }
        float f52 = f3;
        Modifier m103size3ABfNKs2 = SizeKt.m103size3ABfNKs(companion2, f);
        BiasAlignment biasAlignment2 = Alignment.Companion.Center;
        MeasurePolicy maybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment2, false);
        int i82 = composerImpl.compoundKeyHash;
        PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
        Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl, m103size3ABfNKs2);
        ComposeUiNode.Companion.getClass();
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
        composerImpl.startReusableNode();
        if (composerImpl.inserting) {
        }
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$122 = ComposeUiNode.Companion.SetMeasurePolicy;
        AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy3, composeUiNode$Companion$SetModifier$122);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$132 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$132);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$142 = ComposeUiNode.Companion.SetCompositeKeyHash;
        if (composerImpl.inserting) {
        }
        Scale$$ExternalSyntheticOutline0.m(i82, composerImpl, i82, composeUiNode$Companion$SetModifier$142);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$152 = ComposeUiNode.Companion.SetModifier;
        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier3, composeUiNode$Companion$SetModifier$152);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$162 = composeUiNode$Companion$SetModifier$1;
        Modifier m38clickableXHw0xAI$default2 = ImageKt.m38clickableXHw0xAI$default(ClipKt.clip(SizeKt.m100requiredSize3ABfNKs(companion2, Math.max(f52, f)), RoundedCornerShapeKt.CircleShape), false, null, new Role(0), onClick, 3);
        MeasurePolicy maybeCachedBoxMeasurePolicy22 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment2, false);
        i5 = composerImpl.compoundKeyHash;
        PersistentCompositionLocalMap currentCompositionLocalScope22 = composerImpl.currentCompositionLocalScope();
        Modifier materializeModifier22 = Actual_jvmKt.materializeModifier(composerImpl, m38clickableXHw0xAI$default2);
        composerImpl.startReusableNode();
        if (composerImpl.inserting) {
        }
        AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy22, composeUiNode$Companion$SetModifier$162);
        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope22, composeUiNode$Companion$SetModifier$132);
        if (!composerImpl.inserting) {
        }
        Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$142);
        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier22, composeUiNode$Companion$SetModifier$152);
        int i92 = i4 << 3;
        Dimension.m657SFIcon_UE9MAk(str, null, f, j, str2, composerImpl, (i4 & 14) | (i92 & 896) | (i92 & 7168) | (57344 & (i4 >> 3)), 2);
        composerImpl.end(true);
        composerImpl.end(true);
        f4 = f52;
        modifier2 = companion2;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void SearchView(int i, ComposerImpl composerImpl) {
        composerImpl.startRestartGroup(-1638793396);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            MediaLibrary library = App.getLibrary();
            PlayerController player = App.getPlayer();
            Navigator navigator = (Navigator) composerImpl.consume(NavigatorKt.LocalNavigator);
            SongSelection rememberSongSelection = SongSelectionKt.rememberSongSelection(composerImpl);
            TrackActions rememberTrackActions = Lifecycles.rememberTrackActions(rememberSongSelection, composerImpl);
            Object[] objArr = new Object[0];
            composerImpl.startReplaceGroup(-444530395);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (rememberedValue == obj) {
                rememberedValue = new App$$ExternalSyntheticLambda3(29);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            MutableState mutableState = (MutableState) MathHelpersKt.rememberSaveable(objArr, null, (Function0) rememberedValue, composerImpl, 3072, 6);
            Object[] objArr2 = new Object[0];
            composerImpl.startReplaceGroup(-444528558);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (rememberedValue2 == obj) {
                rememberedValue2 = new SFSymbols$$ExternalSyntheticLambda10(1);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            MutableState mutableState2 = (MutableState) MathHelpersKt.rememberSaveable(objArr2, null, (Function0) rememberedValue2, composerImpl, 3072, 6);
            composerImpl.startReplaceGroup(-444517955);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (rememberedValue3 == obj) {
                rememberedValue3 = AnchoredGroupPath.mutableStateOf(BrowseLogic.search((String) mutableState.getValue(), CollectionsKt.toList(library.tracks), CollectionsKt.toList(library.albums), CollectionsKt.toList(library.artists)), NeverEqualPolicy.INSTANCE$3);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            MutableState mutableState3 = (MutableState) rememberedValue3;
            composerImpl.end(false);
            Unit unit = Unit.INSTANCE;
            composerImpl.startReplaceGroup(-444512405);
            boolean changed = composerImpl.changed(mutableState) | composerImpl.changedInstance(library);
            Object rememberedValue4 = composerImpl.rememberedValue();
            if (changed || rememberedValue4 == obj) {
                rememberedValue4 = new SearchViewKt$SearchView$1$1(library, mutableState, mutableState3, null);
                composerImpl.updateRememberedValue(rememberedValue4);
            }
            composerImpl.end(false);
            AnchoredGroupPath.LaunchedEffect(composerImpl, unit, (Function2) rememberedValue4);
            String str = ((SearchResults) mutableState3.getValue()).query;
            List list = ((SearchResults) mutableState3.getValue()).tracks;
            List list2 = ((SearchResults) mutableState3.getValue()).albums;
            List list3 = ((SearchResults) mutableState3.getValue()).artists;
            boolean z = str.length() == 0 || ((SearchScope) mutableState2.getValue()) == SearchScope.all || ((SearchScope) mutableState2.getValue()) == SearchScope.tracks;
            String str2 = ((SearchResults) mutableState3.getValue()).query.length() == 0 ? "All Songs" : "Search";
            boolean z2 = z && !list.isEmpty();
            composerImpl.startReplaceGroup(-444488817);
            boolean changed2 = composerImpl.changed(z);
            Object rememberedValue5 = composerImpl.rememberedValue();
            if (changed2 || rememberedValue5 == obj) {
                rememberedValue5 = new MenuBuilder$$ExternalSyntheticLambda0(z, mutableState3, 2);
                composerImpl.updateRememberedValue(rememberedValue5);
            }
            composerImpl.end(false);
            SongSelectionKt.SelectableScaffold("Search", rememberSongSelection, (Function0) rememberedValue5, str2, true, z2, null, null, ThreadMap_jvmKt.rememberComposableLambda(1829945565, new SearchViewKt$SearchView$3(mutableState, mutableState2, 0), composerImpl), ThreadMap_jvmKt.rememberComposableLambda(-571741531, new SearchViewKt$SearchView$4(mutableState2, player, rememberTrackActions, navigator, str, list, list2, list3), composerImpl), composerImpl, 905994246, 192);
            Lifecycles.TrackActionsHost(rememberTrackActions, composerImpl, 0);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MainActivityKt$$ExternalSyntheticLambda0(i, 18);
        }
    }

    public static final void TagEditorSheet(TagEditTarget tagEditTarget, Function0 onDismiss, ComposerImpl composerImpl, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        composerImpl.startRestartGroup(739124089);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(tagEditTarget) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(onDismiss) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Collections.TagEditorView(tagEditTarget.trackIds, onDismiss, composerImpl, i2 & 112);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new TagsEntryKt$$ExternalSyntheticLambda0(tagEditTarget, onDismiss, i, 0);
        }
    }

    public static final boolean access$subarrayContentEquals(Object[] objArr, int i, int i2, List list) {
        if (i2 != list.size()) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (!Intrinsics.areEqual(objArr[i + i3], list.get(i3))) {
                return false;
            }
        }
        return true;
    }

    public static final String access$subarrayContentToString(Object[] objArr, int i, int i2, AbstractMutableList abstractMutableList) {
        StringBuilder sb = new StringBuilder((i2 * 3) + 2);
        sb.append("[");
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i + i3];
            if (obj == abstractMutableList) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    public static float amount(float f, float f2) {
        return Math.min(1.6667f, Math.max(0.0f, ((lim01(f2) * (lim01(f) / 0.6f)) - 0.08f) / 0.92f));
    }

    public static final boolean arrayRangeEquals(int i, int i2, int i3, byte[] a, byte[] b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        for (int i4 = 0; i4 < i3; i4++) {
            if (a[i4 + i] != b[i4 + i2]) {
                return false;
            }
        }
        return true;
    }

    public static void checkName(String str) {
        if (str.length() <= 0) {
            throw new IllegalArgumentException("name is empty");
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if ('!' > charAt || charAt >= 127) {
                throw new IllegalArgumentException(Util.format("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i), str).toString());
            }
        }
    }

    public static final void checkOffsetAndCount(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException("size=" + j + " offset=" + j2 + " byteCount=" + j3);
        }
    }

    public static void checkValue(String str, String str2) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && (' ' > charAt || charAt >= 127)) {
                StringBuilder sb = new StringBuilder();
                sb.append(Util.format("Unexpected char %#04x at %d in %s value", Integer.valueOf(charAt), Integer.valueOf(i), str2));
                sb.append(Util.isSensitiveHeader(str2) ? "" : ": ".concat(str));
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }
    }

    public static final Color fromHex(String hex) {
        int i = Color.$r8$clinit;
        Intrinsics.checkNotNullParameter(hex, "hex");
        String obj = StringsKt.trim(hex).toString();
        if (StringsKt__StringsJVMKt.startsWith(obj, "#", false)) {
            obj = obj.substring(1);
            Intrinsics.checkNotNullExpressionValue(obj, "substring(...)");
        }
        if (obj.length() != 6) {
            return null;
        }
        for (int i2 = 0; i2 < obj.length(); i2++) {
            char charAt = obj.charAt(i2);
            if (('0' > charAt || charAt >= ':') && (('a' > charAt || charAt >= 'g') && ('A' > charAt || charAt >= 'G'))) {
                return null;
            }
        }
        Okio.checkRadix(16);
        int parseInt = Integer.parseInt(obj, 16);
        return new Color(ColorKt.Color((parseInt >> 16) & 255, (parseInt >> 8) & 255, parseInt & 255, 255));
    }

    public static final KClass getCapturedKClass(SerialDescriptor serialDescriptor) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "<this>");
        if (serialDescriptor instanceof SerialDescriptorForNullable) {
            return getCapturedKClass(((SerialDescriptorForNullable) serialDescriptor).original);
        }
        return null;
    }

    /* renamed from: getContentOnTop-8_81llA, reason: not valid java name */
    public static final long m665getContentOnTop8_81llA(long j) {
        if (m667isLight8_81llA(j)) {
            int i = Color.$r8$clinit;
            return Color.Black;
        }
        int i2 = Color.$r8$clinit;
        return Color.White;
    }

    public static final long getDestructive(Theme theme) {
        Intrinsics.checkNotNullParameter(theme, "<this>");
        return ColorKt.Color(theme.isDark ? 4294919482L : 4294916912L);
    }

    /* renamed from: getHexString-8_81llA, reason: not valid java name */
    public static final String m666getHexString8_81llA(long j) {
        return String.format("#%02X%02X%02X", Arrays.copyOf(new Object[]{Integer.valueOf(getHexString_8_81llA$byte(Color.m319getRedimpl(j))), Integer.valueOf(getHexString_8_81llA$byte(Color.m318getGreenimpl(j))), Integer.valueOf(getHexString_8_81llA$byte(Color.m316getBlueimpl(j)))}, 3));
    }

    public static final int getHexString_8_81llA$byte(float f) {
        return MathKt.roundToInt(Math.min(1.0f, Math.max(0.0f, f)) * 255.0f);
    }

    public static final long getOrange(Theme theme) {
        Intrinsics.checkNotNullParameter(theme, "<this>");
        return ColorKt.Color(theme.isDark ? 4294942474L : 4294939904L);
    }

    public static long hsb$default(float f, float f2, float f3) {
        float[] fArr;
        float[] fArr2;
        int i = Color.$r8$clinit;
        float coerceIn = Collections.coerceIn(f2, 0.0f, 1.0f);
        float coerceIn2 = Collections.coerceIn(f3, 0.0f, 1.0f);
        float f4 = (Float.isInfinite(f) || Float.isNaN(f)) ? 0.0f : f % 1.0f;
        if (f4 < 0.0f) {
            f4 += 1.0f;
        }
        float f5 = f4 * 6.0f;
        int i2 = (int) f5;
        int i3 = i2 % 6;
        float f6 = f5 - i2;
        float f7 = (1.0f - coerceIn) * coerceIn2;
        float f8 = (1.0f - (coerceIn * f6)) * coerceIn2;
        float f9 = (1.0f - ((1.0f - f6) * coerceIn)) * coerceIn2;
        if (i3 != 0) {
            if (i3 == 1) {
                fArr2 = new float[]{f8, coerceIn2, f7};
            } else if (i3 == 2) {
                fArr = new float[]{f7, coerceIn2, f9};
            } else if (i3 == 3) {
                fArr2 = new float[]{f7, f8, coerceIn2};
            } else if (i3 != 4) {
                fArr2 = new float[]{coerceIn2, f7, f8};
            } else {
                fArr = new float[]{f9, f7, coerceIn2};
            }
            return ColorKt.Color$default(Collections.coerceIn(fArr2[0], 0.0f, 1.0f), Collections.coerceIn(fArr2[1], 0.0f, 1.0f), Collections.coerceIn(fArr2[2], 0.0f, 1.0f), Collections.coerceIn(1.0f, 0.0f, 1.0f), 16);
        }
        fArr = new float[]{coerceIn2, f9, f7};
        fArr2 = fArr;
        return ColorKt.Color$default(Collections.coerceIn(fArr2[0], 0.0f, 1.0f), Collections.coerceIn(fArr2[1], 0.0f, 1.0f), Collections.coerceIn(fArr2[2], 0.0f, 1.0f), Collections.coerceIn(1.0f, 0.0f, 1.0f), 16);
    }

    /* renamed from: isLight-8_81llA, reason: not valid java name */
    public static final boolean m667isLight8_81llA(long j) {
        return (Color.m316getBlueimpl(j) * 0.114f) + ((Color.m318getGreenimpl(j) * 0.587f) + (Color.m319getRedimpl(j) * 0.299f)) > 0.72f;
    }

    public static SequenceBuilderIterator iterator(Function2 function2) {
        SequenceBuilderIterator sequenceBuilderIterator = new SequenceBuilderIterator();
        sequenceBuilderIterator.nextStep = ImageLoaders.createCoroutineUnintercepted(sequenceBuilderIterator, sequenceBuilderIterator, function2);
        return sequenceBuilderIterator;
    }

    public static float lim01(float f) {
        float f2 = 0.0f;
        if (f >= 0.0f) {
            f2 = 1.0f;
            if (f <= 1.0f) {
                return f;
            }
        }
        return f2;
    }

    public static Supplier memoize(final Supplier supplier) {
        return ((supplier instanceof Suppliers$NonSerializableMemoizingSupplier) || (supplier instanceof Suppliers$MemoizingSupplier)) ? supplier : supplier instanceof Serializable ? new Suppliers$MemoizingSupplier(supplier) : new Supplier(supplier) { // from class: com.google.common.base.Suppliers$NonSerializableMemoizingSupplier
            public static final ExoPlayer$Builder$$ExternalSyntheticLambda4 SUCCESSFULLY_COMPUTED = new ExoPlayer$Builder$$ExternalSyntheticLambda4(4);
            public volatile Supplier delegate;
            public final Object lock = new Object();
            public Object value;

            {
                this.delegate = supplier;
            }

            @Override // com.google.common.base.Supplier
            public final Object get() {
                Supplier supplier2 = this.delegate;
                ExoPlayer$Builder$$ExternalSyntheticLambda4 exoPlayer$Builder$$ExternalSyntheticLambda4 = SUCCESSFULLY_COMPUTED;
                if (supplier2 != exoPlayer$Builder$$ExternalSyntheticLambda4) {
                    synchronized (this.lock) {
                        try {
                            if (this.delegate != exoPlayer$Builder$$ExternalSyntheticLambda4) {
                                Object obj = this.delegate.get();
                                this.value = obj;
                                this.delegate = exoPlayer$Builder$$ExternalSyntheticLambda4;
                                return obj;
                            }
                        } finally {
                        }
                    }
                }
                return this.value;
            }

            public final String toString() {
                Object obj = this.delegate;
                StringBuilder sb = new StringBuilder("Suppliers.memoize(");
                if (obj == SUCCESSFULLY_COMPUTED) {
                    obj = "<supplier that returned " + this.value + ">";
                }
                sb.append(obj);
                sb.append(")");
                return sb.toString();
            }
        };
    }

    public static Headers of(String... strArr) {
        if (strArr.length % 2 != 0) {
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
        String[] strArr2 = (String[]) strArr.clone();
        int length = strArr2.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            String str = strArr2[i2];
            if (str == null) {
                throw new IllegalArgumentException("Headers cannot be null");
            }
            strArr2[i2] = StringsKt.trim(str).toString();
        }
        int progressionLastElement = zaa.getProgressionLastElement(0, strArr2.length - 1, 2);
        if (progressionLastElement >= 0) {
            while (true) {
                String str2 = strArr2[i];
                String str3 = strArr2[i + 1];
                checkName(str2);
                checkValue(str3, str2);
                if (i == progressionLastElement) {
                    break;
                }
                i += 2;
            }
        }
        return new Headers(strArr2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final MetadataReader.FileInfo readKeeping(LibraryEnvironment$Companion$android$6 libraryEnvironment$Companion$android$6, File file, String str, String relativePath, Function1 function1) {
        MetadataReader.FileInfo fileInfo;
        Object createFailure;
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        try {
            MetadataReader metadataReader = MetadataReader.INSTANCE;
        } catch (Throwable unused) {
        }
        if (file.isFile()) {
            try {
                fileInfo = MetadataReader.readNow(file, str, relativePath, function1);
            } catch (Throwable unused2) {
                fileInfo = new MetadataReader.FileInfo(MetadataReader.basicTrack(file, str, relativePath), null);
            }
            if (fileInfo == null) {
                return fileInfo;
            }
            try {
                createFailure = Boolean.valueOf(file.isFile());
            } catch (Throwable th) {
                createFailure = ResultKt.createFailure(th);
            }
            Object obj = Boolean.FALSE;
            if (createFailure instanceof Result.Failure) {
                createFailure = obj;
            }
            if (!((Boolean) createFailure).booleanValue()) {
                return null;
            }
            MetadataReader metadataReader2 = MetadataReader.INSTANCE;
            return new MetadataReader.FileInfo(MetadataReader.basicTrack(file, str, relativePath), null);
        }
        fileInfo = null;
        if (fileInfo == null) {
        }
    }

    public static final void resetRange(Object[] objArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        while (i < i2) {
            objArr[i] = null;
            i++;
        }
    }

    public static final SpringSpec swiftSpring(double d, double d2, Float f) {
        float f2 = (float) d2;
        if (Double.isInfinite(d) || Double.isNaN(d) || d <= 0.01d) {
            d = 0.01d;
        }
        double d3 = 6.283185307179586d / d;
        return new SpringSpec(f2, (float) (d3 * d3), f);
    }

    public static void targets(float[] fArr, int i, float f, float f2) {
        float max = Math.max(0.0f, f);
        float min = Math.min(1.0f, max);
        fArr[i] = max > 0.001f ? 1.0f : 0.0f;
        double d = 10.0f;
        float f3 = 20;
        fArr[i + 1] = (float) Math.pow(d, ((-1.5f) * max) / f3);
        fArr[i + 2] = Math.min(0.85f, max * 0.6f);
        fArr[i + 3] = (float) Math.pow(d, (((-3.0f) - (10 * ((float) Math.log10(Math.max(1.0f, f2 / 4.0f))))) * min) / f3);
        fArr[i + 4] = min;
        fArr[i + 5] = min;
    }

    public static final String toHexString(int i) {
        int i2 = 0;
        if (i == 0) {
            return "0";
        }
        char[] cArr = ZipFilesKt.HEX_DIGIT_CHARS;
        char[] cArr2 = {cArr[(i >> 28) & 15], cArr[(i >> 24) & 15], cArr[(i >> 20) & 15], cArr[(i >> 16) & 15], cArr[(i >> 12) & 15], cArr[(i >> 8) & 15], cArr[(i >> 4) & 15], cArr[i & 15]};
        while (i2 < 8 && cArr2[i2] == '0') {
            i2++;
        }
        DurationKt.checkBoundsIndexes$kotlin_stdlib(i2, 8, 8);
        return new String(cArr2, i2, 8 - i2);
    }

    /* renamed from: toHsb-8_81llA, reason: not valid java name */
    public static final float[] m668toHsb8_81llA(long j) {
        float m319getRedimpl = Color.m319getRedimpl(j);
        float m318getGreenimpl = Color.m318getGreenimpl(j);
        float m316getBlueimpl = Color.m316getBlueimpl(j);
        float max = Math.max(m319getRedimpl, Math.max(m318getGreenimpl, m316getBlueimpl));
        float min = max - Math.min(m319getRedimpl, Math.min(m318getGreenimpl, m316getBlueimpl));
        float f = 0.0f;
        float f2 = max <= 0.0f ? 0.0f : min / max;
        if (min > 1.0E-6f) {
            float f3 = (max == m319getRedimpl ? ((m318getGreenimpl - m316getBlueimpl) / min) % 6.0f : max == m318getGreenimpl ? ((m316getBlueimpl - m319getRedimpl) / min) + 2.0f : ((m319getRedimpl - m318getGreenimpl) / min) + 4.0f) / 6.0f;
            f = f3 < 0.0f ? f3 + 1.0f : f3;
        }
        return new float[]{f, f2, max};
    }

    public static zzdj zza(zzdj zzdjVar) {
        if ((zzdjVar instanceof zzdm) || (zzdjVar instanceof zzdk)) {
            return zzdjVar;
        }
        if (zzdjVar instanceof Serializable) {
            return new zzdk(zzdjVar);
        }
        zzdm zzdmVar = new zzdm();
        zzdmVar.zzb = zzdjVar;
        return zzdmVar;
    }
}
