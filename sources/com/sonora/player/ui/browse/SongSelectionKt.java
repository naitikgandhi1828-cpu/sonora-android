package com.sonora.player.ui.browse;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$Center$1;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.IntSizeKt;
import coil.ImageLoaders;
import coil.size.Dimension;
import coil.util.Bitmaps;
import coil.util.Contexts;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.signin.zaa;
import com.sonora.player.App;
import com.sonora.player.MainActivity$$ExternalSyntheticLambda1;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.SongsDeleteInfo;
import com.sonora.player.library.Track;
import com.sonora.player.tags.MP4TagWriter$$ExternalSyntheticLambda0;
import com.sonora.player.ui.common.AlertButton;
import com.sonora.player.ui.common.ButtonRole;
import com.sonora.player.ui.common.ComponentsKt$$ExternalSyntheticLambda2;
import com.sonora.player.ui.common.DialogsKt;
import com.sonora.player.ui.common.DialogsKt$$ExternalSyntheticLambda8;
import com.sonora.player.ui.common.ListsKt$$ExternalSyntheticLambda14;
import com.sonora.player.ui.common.ListsKt$$ExternalSyntheticLambda16;
import com.sonora.player.ui.common.MenusKt$$ExternalSyntheticLambda3;
import com.sonora.player.ui.common.SheetsKt$$ExternalSyntheticLambda1;
import com.sonora.player.ui.common.SonoraThemeKt;
import com.sonora.player.ui.common.Theme;
import com.sonora.player.ui.dsp.DSPHomeViewKt$$ExternalSyntheticLambda22;
import com.sonora.player.ui.tags.LyricsViewKt$$ExternalSyntheticLambda1;
import com.sonora.player.ui.tags.TagsEntryKt$$ExternalSyntheticLambda0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;
import sh.calvin.reorderable.DraggableKt$draggable$3;

/* loaded from: classes.dex */
public abstract class SongSelectionKt {
    public static final float SelectionBarHeight = 64;

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00af, code lost:
    
        if ((r26 & 8) != 0) goto L63;
     */
    /* renamed from: BarButton-FHprtrg, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m683BarButtonFHprtrg(String str, String str2, boolean z, long j, Function0 function0, ComposerImpl composerImpl, int i, int i2) {
        int i3;
        long j2;
        long j3;
        int i4;
        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
        composerImpl.startRestartGroup(44742473);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(rowScopeInstance) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerImpl.changed(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerImpl.changed(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 8) == 0) {
                j2 = j;
                if (composerImpl.changed(j2)) {
                    i4 = 16384;
                    i3 |= i4;
                }
            } else {
                j2 = j;
            }
            i4 = 8192;
            i3 |= i4;
        } else {
            j2 = j;
        }
        if ((196608 & i) == 0) {
            i3 |= composerImpl.changedInstance(function0) ? 131072 : 65536;
        }
        if ((74899 & i3) == 74898 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            j3 = j2;
        } else {
            composerImpl.startDefaults();
            if ((i & 1) == 0 || composerImpl.getDefaultsInvalid()) {
                if ((i2 & 8) != 0) {
                    j2 = ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).accent;
                    i3 &= -57345;
                }
                long j4 = j2;
                composerImpl.endDefaults();
                DurationKt.PlainButton(function0, SizeKt.m97height3ABfNKs(rowScopeInstance.weight(Modifier.Companion.$$INSTANCE, 1.0f, true), SelectionBarHeight), z, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(10), ThreadMap_jvmKt.rememberComposableLambda(-1147077185, new SongSelectionKt$BarButton$1(str, str2, z, j4), composerImpl), composerImpl, ((i3 >> 15) & 14) | 24576 | ((i3 >> 3) & 896), 0);
                j3 = j4;
            } else {
                composerImpl.skipToGroupEnd();
            }
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MenusKt$$ExternalSyntheticLambda3(str, str2, z, j3, function0, i, i2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0084, code lost:
    
        if ((r38 & 8) != 0) goto L48;
     */
    /* renamed from: BarLabel-ww6aTOc, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m684BarLabelww6aTOc(final String str, final String str2, final boolean z, long j, ComposerImpl composerImpl, final int i, final int i2) {
        int i3;
        long j2;
        long Color;
        long j3;
        final long j4;
        int i4;
        composerImpl.startRestartGroup(-139136411);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerImpl.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                j2 = j;
                if (composerImpl.changed(j2)) {
                    i4 = 2048;
                    i3 |= i4;
                }
            } else {
                j2 = j;
            }
            i4 = 1024;
            i3 |= i4;
        } else {
            j2 = j;
        }
        if ((i3 & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            j4 = j2;
        } else {
            composerImpl.startDefaults();
            if ((i & 1) == 0 || composerImpl.getDefaultsInvalid()) {
                if ((i2 & 8) != 0) {
                    j2 = ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).accent;
                    i3 &= -7169;
                }
                int i5 = i3;
                long j5 = j2;
                composerImpl.endDefaults();
                composerImpl.startReplaceGroup(42132877);
                if (z) {
                    j3 = j5;
                } else {
                    Color = ColorKt.Color(Color.m319getRedimpl(r5), Color.m318getGreenimpl(r5), Color.m316getBlueimpl(r5), 0.4f, Color.m317getColorSpaceimpl(((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).textSecondary));
                    j3 = Color;
                }
                composerImpl.end(false);
                BiasAlignment.Horizontal horizontal = Alignment.Companion.CenterHorizontally;
                Arrangement$Center$1 arrangement$Center$1 = Arrangement.Center;
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                Modifier m92paddingVpY3zN4$default = OffsetKt.m92paddingVpY3zN4$default(companion, 2, 0.0f, 2);
                ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement$Center$1, horizontal, composerImpl, 54);
                int i6 = composerImpl.compoundKeyHash;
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
                AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i6))) {
                    Scale$$ExternalSyntheticOutline0.m(i6, composerImpl, i6, composeUiNode$Companion$SetModifier$1);
                }
                AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
                Dimension.m657SFIcon_UE9MAk(str2, null, 22, j3, null, composerImpl, ((i5 >> 3) & 14) | 384, 18);
                OffsetKt.Spacer(composerImpl, SizeKt.m97height3ABfNKs(companion, 3));
                TextKt.m227Text4IGK_g(str, null, j3, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 2, false, 2, 0, null, ImageLoaders.system(Double.valueOf(10.5d), FontWeight.Medium, false, composerImpl, 4), composerImpl, i5 & 14, 3120, 54778);
                composerImpl.end(true);
                j4 = j5;
            } else {
                composerImpl.skipToGroupEnd();
            }
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.browse.SongSelectionKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    String str3 = str;
                    String str4 = str2;
                    long j6 = j4;
                    SongSelectionKt.m684BarLabelww6aTOc(str3, str4, z, j6, (ComposerImpl) obj, updateChangedFlags, i2);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void SelectAllButton(SongSelection songSelection, Function0 function0, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(759239847);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(songSelection) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(function0) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            composerImpl.startReplaceGroup(1197530043);
            Object rememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
            if (rememberedValue == neverEqualPolicy) {
                rememberedValue = AnchoredGroupPath.derivedStateOf(new SongSelectionKt$$ExternalSyntheticLambda18(function0, songSelection));
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            if (((Boolean) ((State) rememberedValue).getValue()).booleanValue()) {
                composerImpl.startReplaceGroup(-1531092235);
                composerImpl.startReplaceGroup(1197537584);
                boolean z = (i2 & 14) == 4;
                Object rememberedValue2 = composerImpl.rememberedValue();
                if (z || rememberedValue2 == neverEqualPolicy) {
                    rememberedValue2 = new SongSelectionKt$$ExternalSyntheticLambda0(songSelection, 1);
                    composerImpl.updateRememberedValue(rememberedValue2);
                }
                composerImpl.end(false);
                DurationKt.m738ToolbarTextButtonV9fs2A("Deselect All", (Function0) rememberedValue2, null, false, false, 0L, composerImpl, 6, 60);
                composerImpl.end(false);
            } else {
                composerImpl.startReplaceGroup(-1530998739);
                composerImpl.startReplaceGroup(1197540538);
                boolean z2 = ((i2 & 14) == 4) | ((i2 & 112) == 32);
                Object rememberedValue3 = composerImpl.rememberedValue();
                if (z2 || rememberedValue3 == neverEqualPolicy) {
                    rememberedValue3 = new SongSelectionKt$$ExternalSyntheticLambda18(songSelection, function0);
                    composerImpl.updateRememberedValue(rememberedValue3);
                }
                composerImpl.end(false);
                DurationKt.m738ToolbarTextButtonV9fs2A("Select All", (Function0) rememberedValue3, null, false, false, 0L, composerImpl, 6, 60);
                composerImpl.end(false);
            }
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new TagsEntryKt$$ExternalSyntheticLambda0(songSelection, function0, i, 5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x017d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0199 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SelectableScaffold(String title, final SongSelection selection, Function0 visibleIds, String sourceName, boolean z, final boolean z2, Function2 function2, Function3 function3, Function3 function32, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i, int i2) {
        int i3;
        boolean z3;
        int i4;
        Function2 function22;
        int i5;
        Function3 function33;
        int i6;
        int i7;
        final boolean booleanValue;
        Object rememberedValue;
        NeverEqualPolicy neverEqualPolicy;
        boolean z4;
        Object rememberedValue2;
        Function2 function23;
        Function3 function34;
        Function3 function35;
        RecomposeScopeImpl endRestartGroup;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(selection, "selection");
        Intrinsics.checkNotNullParameter(visibleIds, "visibleIds");
        Intrinsics.checkNotNullParameter(sourceName, "sourceName");
        composerImpl.startRestartGroup(-843894867);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(title) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changed(selection) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerImpl.changedInstance(visibleIds) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerImpl.changed(sourceName) ? 2048 : 1024;
        }
        int i8 = i2 & 16;
        if (i8 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            z3 = z;
            i3 |= composerImpl.changed(z3) ? 16384 : 8192;
            if ((196608 & i) == 0) {
                i3 |= composerImpl.changed(z2) ? 131072 : 65536;
            }
            i4 = i2 & 64;
            if (i4 == 0) {
                i3 |= 1572864;
            } else if ((1572864 & i) == 0) {
                function22 = function2;
                i3 |= composerImpl.changedInstance(function22) ? 1048576 : 524288;
                i5 = i2 & 128;
                if (i5 != 0) {
                    i3 |= 12582912;
                } else if ((12582912 & i) == 0) {
                    function33 = function3;
                    i3 |= composerImpl.changedInstance(function33) ? 8388608 : 4194304;
                    i6 = i2 & 256;
                    if (i6 == 0) {
                        i3 |= 100663296;
                    } else if ((i & 100663296) == 0) {
                        i3 |= composerImpl.changedInstance(function32) ? 67108864 : 33554432;
                    }
                    if ((i & 805306368) == 0) {
                        i3 |= composerImpl.changedInstance(composableLambdaImpl) ? 536870912 : 268435456;
                    }
                    i7 = i3;
                    if ((i7 & 306783379) == 306783378 || !composerImpl.getSkipping()) {
                        boolean z5 = i8 == 0 ? false : z3;
                        ComposableLambdaImpl composableLambdaImpl2 = null;
                        Function2 function24 = i4 == 0 ? null : function22;
                        Function3 function36 = i5 == 0 ? ComposableSingletons$SongSelectionKt.f24lambda1 : function33;
                        Function3 function37 = i6 == 0 ? null : function32;
                        booleanValue = ((Boolean) selection.active$delegate.getValue()).booleanValue();
                        final MutableState rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(visibleIds, composerImpl);
                        composerImpl.startReplaceGroup(305934669);
                        rememberedValue = composerImpl.rememberedValue();
                        neverEqualPolicy = Composer$Companion.Empty;
                        if (rememberedValue == neverEqualPolicy) {
                            rememberedValue = new SelectionDialogs();
                            composerImpl.updateRememberedValue(rememberedValue);
                        }
                        SelectionDialogs selectionDialogs = (SelectionDialogs) rememberedValue;
                        composerImpl.end(false);
                        composerImpl.startReplaceGroup(305936769);
                        z4 = (i7 & 112) != 32;
                        rememberedValue2 = composerImpl.rememberedValue();
                        if (!z4 || rememberedValue2 == neverEqualPolicy) {
                            rememberedValue2 = new SongSelectionKt$$ExternalSyntheticLambda0(selection, 0);
                            composerImpl.updateRememberedValue(rememberedValue2);
                        }
                        composerImpl.end(false);
                        IntSizeKt.BackHandler(booleanValue, (Function0) rememberedValue2, composerImpl, 0);
                        String str = !booleanValue ? null : title;
                        boolean z6 = (z5 || booleanValue) ? false : true;
                        composerImpl.startReplaceGroup(305944069);
                        if (booleanValue) {
                            final int i9 = 0;
                            composableLambdaImpl2 = ThreadMap_jvmKt.rememberComposableLambda(1186120853, new Function2() { // from class: com.sonora.player.ui.browse.SongSelectionKt$SelectableScaffold$2
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    switch (i9) {
                                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                            ComposerImpl composerImpl2 = (ComposerImpl) obj;
                                            if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                                                composerImpl2.skipToGroupEnd();
                                            } else {
                                                SongSelectionKt.SelectionCount(selection, composerImpl2, 0);
                                            }
                                            break;
                                        default:
                                            ComposerImpl composerImpl3 = (ComposerImpl) obj;
                                            if ((((Number) obj2).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                                                composerImpl3.skipToGroupEnd();
                                            } else {
                                                composerImpl3.startReplaceGroup(-1491233824);
                                                SongSelection songSelection = selection;
                                                boolean changed = composerImpl3.changed(songSelection);
                                                Object rememberedValue3 = composerImpl3.rememberedValue();
                                                if (changed || rememberedValue3 == Composer$Companion.Empty) {
                                                    rememberedValue3 = new SongSelectionKt$$ExternalSyntheticLambda0(songSelection, 3);
                                                    composerImpl3.updateRememberedValue(rememberedValue3);
                                                }
                                                composerImpl3.end(false);
                                                DurationKt.m738ToolbarTextButtonV9fs2A("Cancel", (Function0) rememberedValue3, null, false, false, 0L, composerImpl3, 6, 60);
                                            }
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            }, composerImpl);
                        }
                        ComposableLambdaImpl composableLambdaImpl3 = composableLambdaImpl2;
                        composerImpl.end(false);
                        composerImpl.startReplaceGroup(305946736);
                        if (booleanValue) {
                            function23 = function24;
                        } else {
                            final int i10 = 1;
                            function23 = ThreadMap_jvmKt.rememberComposableLambda(-1659961952, new Function2() { // from class: com.sonora.player.ui.browse.SongSelectionKt$SelectableScaffold$2
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    switch (i10) {
                                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                            ComposerImpl composerImpl2 = (ComposerImpl) obj;
                                            if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                                                composerImpl2.skipToGroupEnd();
                                            } else {
                                                SongSelectionKt.SelectionCount(selection, composerImpl2, 0);
                                            }
                                            break;
                                        default:
                                            ComposerImpl composerImpl3 = (ComposerImpl) obj;
                                            if ((((Number) obj2).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                                                composerImpl3.skipToGroupEnd();
                                            } else {
                                                composerImpl3.startReplaceGroup(-1491233824);
                                                SongSelection songSelection = selection;
                                                boolean changed = composerImpl3.changed(songSelection);
                                                Object rememberedValue3 = composerImpl3.rememberedValue();
                                                if (changed || rememberedValue3 == Composer$Companion.Empty) {
                                                    rememberedValue3 = new SongSelectionKt$$ExternalSyntheticLambda0(songSelection, 3);
                                                    composerImpl3.updateRememberedValue(rememberedValue3);
                                                }
                                                composerImpl3.end(false);
                                                DurationKt.m738ToolbarTextButtonV9fs2A("Cancel", (Function0) rememberedValue3, null, false, false, 0L, composerImpl3, 6, 60);
                                            }
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            }, composerImpl);
                        }
                        composerImpl.end(false);
                        final Function3 function38 = function36;
                        int i11 = i7 >> 3;
                        Bitmaps.m661ThemedScaffoldFItCLgY(str, null, z6, null, function23, composableLambdaImpl3, ThreadMap_jvmKt.rememberComposableLambda(-355801159, new Function3() { // from class: com.sonora.player.ui.browse.SongSelectionKt$SelectableScaffold$4
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                Object ThemedScaffold = (RowScope) obj;
                                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                                int intValue = ((Number) obj3).intValue();
                                Intrinsics.checkNotNullParameter(ThemedScaffold, "$this$ThemedScaffold");
                                if ((intValue & 6) == 0) {
                                    intValue |= composerImpl2.changed(ThemedScaffold) ? 4 : 2;
                                }
                                if ((intValue & 19) == 18 && composerImpl2.getSkipping()) {
                                    composerImpl2.skipToGroupEnd();
                                } else {
                                    Object obj4 = Composer$Companion.Empty;
                                    boolean z7 = booleanValue;
                                    SongSelection songSelection = selection;
                                    if (z7) {
                                        composerImpl2.startReplaceGroup(1016482854);
                                        composerImpl2.startReplaceGroup(-1491229503);
                                        MutableState mutableState = rememberUpdatedState;
                                        boolean changed = composerImpl2.changed(mutableState);
                                        Object rememberedValue3 = composerImpl2.rememberedValue();
                                        if (changed || rememberedValue3 == obj4) {
                                            rememberedValue3 = new ListsKt$$ExternalSyntheticLambda14(mutableState, 25);
                                            composerImpl2.updateRememberedValue(rememberedValue3);
                                        }
                                        composerImpl2.end(false);
                                        SongSelectionKt.SelectAllButton(songSelection, (Function0) rememberedValue3, composerImpl2, 0);
                                        composerImpl2.end(false);
                                    } else {
                                        composerImpl2.startReplaceGroup(1016568848);
                                        composerImpl2.startReplaceGroup(-1491227592);
                                        if (z2) {
                                            composerImpl2.startReplaceGroup(-1491225950);
                                            boolean changed2 = composerImpl2.changed(songSelection);
                                            Object rememberedValue4 = composerImpl2.rememberedValue();
                                            if (changed2 || rememberedValue4 == obj4) {
                                                rememberedValue4 = new SongSelectionKt$$ExternalSyntheticLambda0(songSelection, 4);
                                                composerImpl2.updateRememberedValue(rememberedValue4);
                                            }
                                            composerImpl2.end(false);
                                            DurationKt.m738ToolbarTextButtonV9fs2A("Select", (Function0) rememberedValue4, null, false, false, 0L, composerImpl2, 6, 60);
                                        }
                                        composerImpl2.end(false);
                                        function38.invoke(ThemedScaffold, composerImpl2, Integer.valueOf(intValue & 14));
                                        composerImpl2.end(false);
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        }, composerImpl), function37, 0L, ThreadMap_jvmKt.rememberComposableLambda(-308305301, new DraggableKt$draggable$3(booleanValue, selection, selectionDialogs, rememberUpdatedState, sourceName, composableLambdaImpl, 1), composerImpl), composerImpl, (29360128 & i11) | 806879232, 266);
                        SelectionDialogsHost(selection, selectionDialogs, composerImpl, (i11 & 14) | 48);
                        z3 = z5;
                        function22 = function24;
                        function34 = function36;
                        function35 = function37;
                    } else {
                        composerImpl.skipToGroupEnd();
                        function34 = function33;
                        function35 = function32;
                    }
                    endRestartGroup = composerImpl.endRestartGroup();
                    if (endRestartGroup == null) {
                        endRestartGroup.block = new ListsKt$$ExternalSyntheticLambda16(title, selection, visibleIds, sourceName, z3, z2, function22, function34, function35, composableLambdaImpl, i, i2);
                        return;
                    }
                    return;
                }
                function33 = function3;
                i6 = i2 & 256;
                if (i6 == 0) {
                }
                if ((i & 805306368) == 0) {
                }
                i7 = i3;
                if ((i7 & 306783379) == 306783378) {
                }
                if (i8 == 0) {
                }
                ComposableLambdaImpl composableLambdaImpl22 = null;
                if (i4 == 0) {
                }
                if (i5 == 0) {
                }
                if (i6 == 0) {
                }
                booleanValue = ((Boolean) selection.active$delegate.getValue()).booleanValue();
                final MutableState rememberUpdatedState2 = AnchoredGroupPath.rememberUpdatedState(visibleIds, composerImpl);
                composerImpl.startReplaceGroup(305934669);
                rememberedValue = composerImpl.rememberedValue();
                neverEqualPolicy = Composer$Companion.Empty;
                if (rememberedValue == neverEqualPolicy) {
                }
                SelectionDialogs selectionDialogs2 = (SelectionDialogs) rememberedValue;
                composerImpl.end(false);
                composerImpl.startReplaceGroup(305936769);
                if ((i7 & 112) != 32) {
                }
                rememberedValue2 = composerImpl.rememberedValue();
                if (!z4) {
                }
                rememberedValue2 = new SongSelectionKt$$ExternalSyntheticLambda0(selection, 0);
                composerImpl.updateRememberedValue(rememberedValue2);
                composerImpl.end(false);
                IntSizeKt.BackHandler(booleanValue, (Function0) rememberedValue2, composerImpl, 0);
                if (!booleanValue) {
                }
                if (z5) {
                }
                composerImpl.startReplaceGroup(305944069);
                if (booleanValue) {
                }
                ComposableLambdaImpl composableLambdaImpl32 = composableLambdaImpl22;
                composerImpl.end(false);
                composerImpl.startReplaceGroup(305946736);
                if (booleanValue) {
                }
                composerImpl.end(false);
                final Function3 function382 = function36;
                int i112 = i7 >> 3;
                Bitmaps.m661ThemedScaffoldFItCLgY(str, null, z6, null, function23, composableLambdaImpl32, ThreadMap_jvmKt.rememberComposableLambda(-355801159, new Function3() { // from class: com.sonora.player.ui.browse.SongSelectionKt$SelectableScaffold$4
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Object ThemedScaffold = (RowScope) obj;
                        ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                        int intValue = ((Number) obj3).intValue();
                        Intrinsics.checkNotNullParameter(ThemedScaffold, "$this$ThemedScaffold");
                        if ((intValue & 6) == 0) {
                            intValue |= composerImpl2.changed(ThemedScaffold) ? 4 : 2;
                        }
                        if ((intValue & 19) == 18 && composerImpl2.getSkipping()) {
                            composerImpl2.skipToGroupEnd();
                        } else {
                            Object obj4 = Composer$Companion.Empty;
                            boolean z7 = booleanValue;
                            SongSelection songSelection = selection;
                            if (z7) {
                                composerImpl2.startReplaceGroup(1016482854);
                                composerImpl2.startReplaceGroup(-1491229503);
                                MutableState mutableState = rememberUpdatedState2;
                                boolean changed = composerImpl2.changed(mutableState);
                                Object rememberedValue3 = composerImpl2.rememberedValue();
                                if (changed || rememberedValue3 == obj4) {
                                    rememberedValue3 = new ListsKt$$ExternalSyntheticLambda14(mutableState, 25);
                                    composerImpl2.updateRememberedValue(rememberedValue3);
                                }
                                composerImpl2.end(false);
                                SongSelectionKt.SelectAllButton(songSelection, (Function0) rememberedValue3, composerImpl2, 0);
                                composerImpl2.end(false);
                            } else {
                                composerImpl2.startReplaceGroup(1016568848);
                                composerImpl2.startReplaceGroup(-1491227592);
                                if (z2) {
                                    composerImpl2.startReplaceGroup(-1491225950);
                                    boolean changed2 = composerImpl2.changed(songSelection);
                                    Object rememberedValue4 = composerImpl2.rememberedValue();
                                    if (changed2 || rememberedValue4 == obj4) {
                                        rememberedValue4 = new SongSelectionKt$$ExternalSyntheticLambda0(songSelection, 4);
                                        composerImpl2.updateRememberedValue(rememberedValue4);
                                    }
                                    composerImpl2.end(false);
                                    DurationKt.m738ToolbarTextButtonV9fs2A("Select", (Function0) rememberedValue4, null, false, false, 0L, composerImpl2, 6, 60);
                                }
                                composerImpl2.end(false);
                                function382.invoke(ThemedScaffold, composerImpl2, Integer.valueOf(intValue & 14));
                                composerImpl2.end(false);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }, composerImpl), function37, 0L, ThreadMap_jvmKt.rememberComposableLambda(-308305301, new DraggableKt$draggable$3(booleanValue, selection, selectionDialogs2, rememberUpdatedState2, sourceName, composableLambdaImpl, 1), composerImpl), composerImpl, (29360128 & i112) | 806879232, 266);
                SelectionDialogsHost(selection, selectionDialogs2, composerImpl, (i112 & 14) | 48);
                z3 = z5;
                function22 = function24;
                function34 = function36;
                function35 = function37;
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            function22 = function2;
            i5 = i2 & 128;
            if (i5 != 0) {
            }
            function33 = function3;
            i6 = i2 & 256;
            if (i6 == 0) {
            }
            if ((i & 805306368) == 0) {
            }
            i7 = i3;
            if ((i7 & 306783379) == 306783378) {
            }
            if (i8 == 0) {
            }
            ComposableLambdaImpl composableLambdaImpl222 = null;
            if (i4 == 0) {
            }
            if (i5 == 0) {
            }
            if (i6 == 0) {
            }
            booleanValue = ((Boolean) selection.active$delegate.getValue()).booleanValue();
            final MutableState rememberUpdatedState22 = AnchoredGroupPath.rememberUpdatedState(visibleIds, composerImpl);
            composerImpl.startReplaceGroup(305934669);
            rememberedValue = composerImpl.rememberedValue();
            neverEqualPolicy = Composer$Companion.Empty;
            if (rememberedValue == neverEqualPolicy) {
            }
            SelectionDialogs selectionDialogs22 = (SelectionDialogs) rememberedValue;
            composerImpl.end(false);
            composerImpl.startReplaceGroup(305936769);
            if ((i7 & 112) != 32) {
            }
            rememberedValue2 = composerImpl.rememberedValue();
            if (!z4) {
            }
            rememberedValue2 = new SongSelectionKt$$ExternalSyntheticLambda0(selection, 0);
            composerImpl.updateRememberedValue(rememberedValue2);
            composerImpl.end(false);
            IntSizeKt.BackHandler(booleanValue, (Function0) rememberedValue2, composerImpl, 0);
            if (!booleanValue) {
            }
            if (z5) {
            }
            composerImpl.startReplaceGroup(305944069);
            if (booleanValue) {
            }
            ComposableLambdaImpl composableLambdaImpl322 = composableLambdaImpl222;
            composerImpl.end(false);
            composerImpl.startReplaceGroup(305946736);
            if (booleanValue) {
            }
            composerImpl.end(false);
            final Function3 function3822 = function36;
            int i1122 = i7 >> 3;
            Bitmaps.m661ThemedScaffoldFItCLgY(str, null, z6, null, function23, composableLambdaImpl322, ThreadMap_jvmKt.rememberComposableLambda(-355801159, new Function3() { // from class: com.sonora.player.ui.browse.SongSelectionKt$SelectableScaffold$4
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Object ThemedScaffold = (RowScope) obj;
                    ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                    int intValue = ((Number) obj3).intValue();
                    Intrinsics.checkNotNullParameter(ThemedScaffold, "$this$ThemedScaffold");
                    if ((intValue & 6) == 0) {
                        intValue |= composerImpl2.changed(ThemedScaffold) ? 4 : 2;
                    }
                    if ((intValue & 19) == 18 && composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    } else {
                        Object obj4 = Composer$Companion.Empty;
                        boolean z7 = booleanValue;
                        SongSelection songSelection = selection;
                        if (z7) {
                            composerImpl2.startReplaceGroup(1016482854);
                            composerImpl2.startReplaceGroup(-1491229503);
                            MutableState mutableState = rememberUpdatedState22;
                            boolean changed = composerImpl2.changed(mutableState);
                            Object rememberedValue3 = composerImpl2.rememberedValue();
                            if (changed || rememberedValue3 == obj4) {
                                rememberedValue3 = new ListsKt$$ExternalSyntheticLambda14(mutableState, 25);
                                composerImpl2.updateRememberedValue(rememberedValue3);
                            }
                            composerImpl2.end(false);
                            SongSelectionKt.SelectAllButton(songSelection, (Function0) rememberedValue3, composerImpl2, 0);
                            composerImpl2.end(false);
                        } else {
                            composerImpl2.startReplaceGroup(1016568848);
                            composerImpl2.startReplaceGroup(-1491227592);
                            if (z2) {
                                composerImpl2.startReplaceGroup(-1491225950);
                                boolean changed2 = composerImpl2.changed(songSelection);
                                Object rememberedValue4 = composerImpl2.rememberedValue();
                                if (changed2 || rememberedValue4 == obj4) {
                                    rememberedValue4 = new SongSelectionKt$$ExternalSyntheticLambda0(songSelection, 4);
                                    composerImpl2.updateRememberedValue(rememberedValue4);
                                }
                                composerImpl2.end(false);
                                DurationKt.m738ToolbarTextButtonV9fs2A("Select", (Function0) rememberedValue4, null, false, false, 0L, composerImpl2, 6, 60);
                            }
                            composerImpl2.end(false);
                            function3822.invoke(ThemedScaffold, composerImpl2, Integer.valueOf(intValue & 14));
                            composerImpl2.end(false);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, composerImpl), function37, 0L, ThreadMap_jvmKt.rememberComposableLambda(-308305301, new DraggableKt$draggable$3(booleanValue, selection, selectionDialogs22, rememberUpdatedState22, sourceName, composableLambdaImpl, 1), composerImpl), composerImpl, (29360128 & i1122) | 806879232, 266);
            SelectionDialogsHost(selection, selectionDialogs22, composerImpl, (i1122 & 14) | 48);
            z3 = z5;
            function22 = function24;
            function34 = function36;
            function35 = function37;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        z3 = z;
        if ((196608 & i) == 0) {
        }
        i4 = i2 & 64;
        if (i4 == 0) {
        }
        function22 = function2;
        i5 = i2 & 128;
        if (i5 != 0) {
        }
        function33 = function3;
        i6 = i2 & 256;
        if (i6 == 0) {
        }
        if ((i & 805306368) == 0) {
        }
        i7 = i3;
        if ((i7 & 306783379) == 306783378) {
        }
        if (i8 == 0) {
        }
        ComposableLambdaImpl composableLambdaImpl2222 = null;
        if (i4 == 0) {
        }
        if (i5 == 0) {
        }
        if (i6 == 0) {
        }
        booleanValue = ((Boolean) selection.active$delegate.getValue()).booleanValue();
        final MutableState rememberUpdatedState222 = AnchoredGroupPath.rememberUpdatedState(visibleIds, composerImpl);
        composerImpl.startReplaceGroup(305934669);
        rememberedValue = composerImpl.rememberedValue();
        neverEqualPolicy = Composer$Companion.Empty;
        if (rememberedValue == neverEqualPolicy) {
        }
        SelectionDialogs selectionDialogs222 = (SelectionDialogs) rememberedValue;
        composerImpl.end(false);
        composerImpl.startReplaceGroup(305936769);
        if ((i7 & 112) != 32) {
        }
        rememberedValue2 = composerImpl.rememberedValue();
        if (!z4) {
        }
        rememberedValue2 = new SongSelectionKt$$ExternalSyntheticLambda0(selection, 0);
        composerImpl.updateRememberedValue(rememberedValue2);
        composerImpl.end(false);
        IntSizeKt.BackHandler(booleanValue, (Function0) rememberedValue2, composerImpl, 0);
        if (!booleanValue) {
        }
        if (z5) {
        }
        composerImpl.startReplaceGroup(305944069);
        if (booleanValue) {
        }
        ComposableLambdaImpl composableLambdaImpl3222 = composableLambdaImpl2222;
        composerImpl.end(false);
        composerImpl.startReplaceGroup(305946736);
        if (booleanValue) {
        }
        composerImpl.end(false);
        final Function3 function38222 = function36;
        int i11222 = i7 >> 3;
        Bitmaps.m661ThemedScaffoldFItCLgY(str, null, z6, null, function23, composableLambdaImpl3222, ThreadMap_jvmKt.rememberComposableLambda(-355801159, new Function3() { // from class: com.sonora.player.ui.browse.SongSelectionKt$SelectableScaffold$4
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Object ThemedScaffold = (RowScope) obj;
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                int intValue = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedScaffold, "$this$ThemedScaffold");
                if ((intValue & 6) == 0) {
                    intValue |= composerImpl2.changed(ThemedScaffold) ? 4 : 2;
                }
                if ((intValue & 19) == 18 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    Object obj4 = Composer$Companion.Empty;
                    boolean z7 = booleanValue;
                    SongSelection songSelection = selection;
                    if (z7) {
                        composerImpl2.startReplaceGroup(1016482854);
                        composerImpl2.startReplaceGroup(-1491229503);
                        MutableState mutableState = rememberUpdatedState222;
                        boolean changed = composerImpl2.changed(mutableState);
                        Object rememberedValue3 = composerImpl2.rememberedValue();
                        if (changed || rememberedValue3 == obj4) {
                            rememberedValue3 = new ListsKt$$ExternalSyntheticLambda14(mutableState, 25);
                            composerImpl2.updateRememberedValue(rememberedValue3);
                        }
                        composerImpl2.end(false);
                        SongSelectionKt.SelectAllButton(songSelection, (Function0) rememberedValue3, composerImpl2, 0);
                        composerImpl2.end(false);
                    } else {
                        composerImpl2.startReplaceGroup(1016568848);
                        composerImpl2.startReplaceGroup(-1491227592);
                        if (z2) {
                            composerImpl2.startReplaceGroup(-1491225950);
                            boolean changed2 = composerImpl2.changed(songSelection);
                            Object rememberedValue4 = composerImpl2.rememberedValue();
                            if (changed2 || rememberedValue4 == obj4) {
                                rememberedValue4 = new SongSelectionKt$$ExternalSyntheticLambda0(songSelection, 4);
                                composerImpl2.updateRememberedValue(rememberedValue4);
                            }
                            composerImpl2.end(false);
                            DurationKt.m738ToolbarTextButtonV9fs2A("Select", (Function0) rememberedValue4, null, false, false, 0L, composerImpl2, 6, 60);
                        }
                        composerImpl2.end(false);
                        function38222.invoke(ThemedScaffold, composerImpl2, Integer.valueOf(intValue & 14));
                        composerImpl2.end(false);
                    }
                }
                return Unit.INSTANCE;
            }
        }, composerImpl), function37, 0L, ThreadMap_jvmKt.rememberComposableLambda(-308305301, new DraggableKt$draggable$3(booleanValue, selection, selectionDialogs222, rememberUpdatedState222, sourceName, composableLambdaImpl, 1), composerImpl), composerImpl, (29360128 & i11222) | 806879232, 266);
        SelectionDialogsHost(selection, selectionDialogs222, composerImpl, (i11222 & 14) | 48);
        z3 = z5;
        function22 = function24;
        function34 = function36;
        function35 = function37;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SelectionBar(SongSelection songSelection, SelectionDialogs selectionDialogs, Function0 function0, String str, Modifier modifier, ComposerImpl composerImpl, int i) {
        int i2;
        PlayerController playerController;
        MediaLibrary mediaLibrary;
        NeverEqualPolicy neverEqualPolicy;
        Theme theme;
        int i3;
        float f;
        NeverEqualPolicy neverEqualPolicy2;
        int i4;
        int i5;
        boolean z;
        int i6;
        ComposerImpl composerImpl2;
        boolean z2;
        Object rememberedValue;
        SelectionDialogs selectionDialogs2;
        boolean z3;
        Object rememberedValue2;
        composerImpl.startRestartGroup(415322546);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(songSelection) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(selectionDialogs) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changed(str) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImpl.changed(modifier) ? 16384 : 8192;
        }
        int i7 = i2;
        if ((i7 & 9363) == 9362 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme2 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            MediaLibrary library = App.getLibrary();
            PlayerController player = App.getPlayer();
            int size = songSelection.getSelected().size();
            FillElement fillElement = SizeKt.FillWholeMaxWidth;
            Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(modifier.then(fillElement), theme2.surfaceElevated, ColorKt.RectangleShape);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl, 0);
            int i8 = composerImpl.compoundKeyHash;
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
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$12);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i8))) {
                Scale$$ExternalSyntheticOutline0.m(i8, composerImpl, i8, composeUiNode$Companion$SetModifier$13);
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetModifier;
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, composeUiNode$Companion$SetModifier$14);
            DurationKt.m732ThemedDividerrAjV9yQ(null, 0.0f, composerImpl, 0, 3);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            float f2 = SelectionBarHeight;
            Modifier m92paddingVpY3zN4$default = OffsetKt.m92paddingVpY3zN4$default(SizeKt.m97height3ABfNKs(fillElement, f2), 4, 0.0f, 2);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
            int i9 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, m92paddingVpY3zN4$default);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$12);
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i9))) {
                Scale$$ExternalSyntheticOutline0.m(i9, composerImpl, i9, composeUiNode$Companion$SetModifier$13);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, composeUiNode$Companion$SetModifier$14);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            boolean z4 = size > 0;
            composerImpl.startReplaceGroup(-23281641);
            int i10 = i7 & 14;
            int i11 = i7 & 896;
            boolean changedInstance = (i10 == 4) | (i11 == 256) | composerImpl.changedInstance(player) | ((i7 & 7168) == 2048);
            Object rememberedValue3 = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy3 = Composer$Companion.Empty;
            if (changedInstance || rememberedValue3 == neverEqualPolicy3) {
                playerController = player;
                mediaLibrary = library;
                neverEqualPolicy = neverEqualPolicy3;
                theme = theme2;
                i3 = i7;
                f = f2;
                SheetsKt$$ExternalSyntheticLambda1 sheetsKt$$ExternalSyntheticLambda1 = new SheetsKt$$ExternalSyntheticLambda1(playerController, str, songSelection, function0, 2);
                composerImpl.updateRememberedValue(sheetsKt$$ExternalSyntheticLambda1);
                rememberedValue3 = sheetsKt$$ExternalSyntheticLambda1;
            } else {
                playerController = player;
                neverEqualPolicy = neverEqualPolicy3;
                mediaLibrary = library;
                theme = theme2;
                f = f2;
                i3 = i7;
            }
            composerImpl.end(false);
            m683BarButtonFHprtrg("Play", "play.fill", z4, 0L, (Function0) rememberedValue3, composerImpl, 438, 8);
            boolean z5 = size > 0;
            composerImpl.startReplaceGroup(-23271480);
            PlayerController playerController2 = playerController;
            boolean changedInstance2 = (i11 == 256) | (i10 == 4) | composerImpl.changedInstance(playerController2);
            Object rememberedValue4 = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy4 = neverEqualPolicy;
            if (changedInstance2 || rememberedValue4 == neverEqualPolicy4) {
                rememberedValue4 = new LyricsViewKt$$ExternalSyntheticLambda1(playerController2, songSelection, function0, 4);
                composerImpl.updateRememberedValue(rememberedValue4);
            }
            composerImpl.end(false);
            m683BarButtonFHprtrg("Add to Queue", "text.append", z5, 0L, (Function0) rememberedValue4, composerImpl, 438, 8);
            ComposableLambdaImpl rememberComposableLambda = ThreadMap_jvmKt.rememberComposableLambda(143657434, new RootViewKt$RootView$6$1$2$1$1$1$1(size, 1), composerImpl);
            Modifier m97height3ABfNKs = SizeKt.m97height3ABfNKs(rowScopeInstance.weight(companion, 1.0f, true), f);
            boolean z6 = size > 0;
            composerImpl.startReplaceGroup(-23253025);
            MediaLibrary mediaLibrary2 = mediaLibrary;
            int i12 = i3 & 112;
            boolean changedInstance3 = composerImpl.changedInstance(mediaLibrary2) | (i10 == 4) | (i11 == 256) | (i12 == 32);
            Object rememberedValue5 = composerImpl.rememberedValue();
            if (changedInstance3) {
                neverEqualPolicy2 = neverEqualPolicy4;
            } else {
                neverEqualPolicy2 = neverEqualPolicy4;
                if (rememberedValue5 != neverEqualPolicy2) {
                    i4 = size;
                    i6 = i10;
                    composerImpl2 = composerImpl;
                    i5 = i12;
                    z = false;
                    composerImpl2.end(z);
                    ComposerImpl composerImpl3 = composerImpl2;
                    boolean z7 = z;
                    int i13 = i5;
                    CloseableKt.MenuButton(6, 0, composerImpl, rememberComposableLambda, m97height3ABfNKs, (Function1) rememberedValue5, z6);
                    boolean z8 = i4 < 2 ? true : z7;
                    composerImpl3.startReplaceGroup(-23232809);
                    int i14 = i6;
                    z2 = (i11 != 256 ? true : z7) | (i14 != 4 ? true : z7) | (i13 != 32 ? true : z7);
                    rememberedValue = composerImpl.rememberedValue();
                    if (!z2 || rememberedValue == neverEqualPolicy2) {
                        selectionDialogs2 = selectionDialogs;
                        rememberedValue = new SongSelectionKt$$ExternalSyntheticLambda15(selectionDialogs2, songSelection, function0, 0);
                        composerImpl3.updateRememberedValue(rememberedValue);
                    } else {
                        selectionDialogs2 = selectionDialogs;
                    }
                    composerImpl3.end(z7);
                    SelectionDialogs selectionDialogs3 = selectionDialogs2;
                    m683BarButtonFHprtrg("Merge", "arrow.triangle.merge", z8, 0L, (Function0) rememberedValue, composerImpl, 438, 8);
                    boolean z9 = i4 <= 0;
                    long destructive = Contexts.getDestructive(theme);
                    composerImpl3.startReplaceGroup(-23226254);
                    z3 = (i14 != 4) | (i11 != 256) | (i13 != 32);
                    rememberedValue2 = composerImpl.rememberedValue();
                    if (!z3 || rememberedValue2 == neverEqualPolicy2) {
                        rememberedValue2 = new SongSelectionKt$$ExternalSyntheticLambda15(selectionDialogs3, songSelection, function0, 1);
                        composerImpl3.updateRememberedValue(rememberedValue2);
                    }
                    composerImpl3.end(false);
                    m683BarButtonFHprtrg("Delete", "trash", z9, destructive, (Function0) rememberedValue2, composerImpl, 438, 0);
                    composerImpl3.end(true);
                    composerImpl3.end(true);
                }
            }
            i4 = size;
            i5 = i12;
            z = false;
            i6 = i10;
            composerImpl2 = composerImpl;
            rememberedValue5 = new MP4TagWriter$$ExternalSyntheticLambda0(mediaLibrary2, songSelection, function0, selectionDialogs, 4);
            composerImpl2.updateRememberedValue(rememberedValue5);
            composerImpl2.end(z);
            ComposerImpl composerImpl32 = composerImpl2;
            boolean z72 = z;
            int i132 = i5;
            CloseableKt.MenuButton(6, 0, composerImpl, rememberComposableLambda, m97height3ABfNKs, (Function1) rememberedValue5, z6);
            if (i4 < 2) {
            }
            composerImpl32.startReplaceGroup(-23232809);
            int i142 = i6;
            if (i142 != 4) {
            }
            z2 = (i11 != 256 ? true : z72) | (i142 != 4 ? true : z72) | (i132 != 32 ? true : z72);
            rememberedValue = composerImpl.rememberedValue();
            if (z2) {
            }
            selectionDialogs2 = selectionDialogs;
            rememberedValue = new SongSelectionKt$$ExternalSyntheticLambda15(selectionDialogs2, songSelection, function0, 0);
            composerImpl32.updateRememberedValue(rememberedValue);
            composerImpl32.end(z72);
            SelectionDialogs selectionDialogs32 = selectionDialogs2;
            m683BarButtonFHprtrg("Merge", "arrow.triangle.merge", z8, 0L, (Function0) rememberedValue, composerImpl, 438, 8);
            if (i4 <= 0) {
            }
            long destructive2 = Contexts.getDestructive(theme);
            composerImpl32.startReplaceGroup(-23226254);
            z3 = (i142 != 4) | (i11 != 256) | (i132 != 32);
            rememberedValue2 = composerImpl.rememberedValue();
            if (!z3) {
            }
            rememberedValue2 = new SongSelectionKt$$ExternalSyntheticLambda15(selectionDialogs32, songSelection, function0, 1);
            composerImpl32.updateRememberedValue(rememberedValue2);
            composerImpl32.end(false);
            m683BarButtonFHprtrg("Delete", "trash", z9, destructive2, (Function0) rememberedValue2, composerImpl, 438, 0);
            composerImpl32.end(true);
            composerImpl32.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new ComponentsKt$$ExternalSyntheticLambda2(songSelection, selectionDialogs, function0, str, modifier, i);
        }
    }

    public static final ArrayList SelectionBar$chosen(SongSelection songSelection, Function0 function0) {
        List list = (List) function0.invoke();
        Set selected = songSelection.getSelected();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (selected.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() == selected.size()) {
            return arrayList;
        }
        HashSet hashSet = CollectionsKt.toHashSet(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : selected) {
            String str = (String) obj2;
            if (!hashSet.contains(str) && App.getLibrary().track(str) != null) {
                arrayList2.add(obj2);
            }
        }
        return CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList2);
    }

    public static final void SelectionCheck(int i, ComposerImpl composerImpl, boolean z) {
        int i2;
        composerImpl.startRestartGroup(55733409);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            Modifier m103size3ABfNKs = SizeKt.m103size3ABfNKs(OffsetKt.m94paddingqDBjuR0$default(Modifier.Companion.$$INSTANCE, 8, 0.0f, 0.0f, 0.0f, 14), 28);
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
            Dimension.m657SFIcon_UE9MAk(z ? "checkmark.circle.fill" : "circle", null, 24, z ? theme.accent : ColorKt.Color(Color.m319getRedimpl(r0), Color.m318getGreenimpl(r0), Color.m316getBlueimpl(r0), 0.6f, Color.m317getColorSpaceimpl(theme.textSecondary)), z ? "Selected" : "Not selected", composerImpl, 384, 2);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DSPHomeViewKt$$ExternalSyntheticLambda22(i, 1, z);
        }
    }

    public static final void SelectionCount(SongSelection songSelection, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(1396905163);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(songSelection) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            int size = songSelection.getSelected().size();
            TextKt.m227Text4IGK_g(size == 0 ? "Select Songs" : ErrorCode$EnumUnboxingLocalUtility.m(" selected", size), null, ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).textPrimary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(17, FontWeight.SemiBold, false, composerImpl, 4), composerImpl, 0, 3120, 55290);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MainActivity$$ExternalSyntheticLambda1(i, 4, songSelection);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v15 */
    public static final void SelectionDialogsHost(SongSelection songSelection, final SelectionDialogs selectionDialogs, ComposerImpl composerImpl, int i) {
        int i2;
        boolean z;
        Throwable th;
        boolean z2;
        HashSet hashSet;
        int i3;
        String str;
        String joinToString$default;
        String str2;
        NeverEqualPolicy neverEqualPolicy;
        MediaLibrary mediaLibrary;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        int i6;
        boolean z5;
        MediaLibrary mediaLibrary2;
        ComposerImpl composerImpl2;
        SongSelection songSelection2;
        SongSelection songSelection3;
        composerImpl.startRestartGroup(-2134840956);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(songSelection) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(selectionDialogs) ? 32 : 16;
        }
        int i7 = i2;
        if ((i7 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            songSelection3 = songSelection;
            i5 = i;
        } else {
            MediaLibrary library = App.getLibrary();
            List list = (List) selectionDialogs.confirmMerge$delegate.getValue();
            composerImpl.startReplaceGroup(1054360751);
            NeverEqualPolicy neverEqualPolicy2 = Composer$Companion.Empty;
            if (list == null) {
                th = null;
                z2 = false;
                z = true;
            } else {
                String m = Scale$$ExternalSyntheticOutline0.m(list.size(), "Merge ", " songs into one?");
                AlertButton alertButton = new AlertButton("Cancel", ButtonRole.cancel, null, 12);
                composerImpl.startReplaceGroup(-755171223);
                boolean changedInstance = composerImpl.changedInstance(library) | composerImpl.changedInstance(list) | ((i7 & 14) == 4);
                Object rememberedValue = composerImpl.rememberedValue();
                Object obj = rememberedValue;
                if (changedInstance || rememberedValue == neverEqualPolicy2) {
                    LyricsViewKt$$ExternalSyntheticLambda1 lyricsViewKt$$ExternalSyntheticLambda1 = new LyricsViewKt$$ExternalSyntheticLambda1(library, list, songSelection, 5);
                    composerImpl.updateRememberedValue(lyricsViewKt$$ExternalSyntheticLambda1);
                    obj = lyricsViewKt$$ExternalSyntheticLambda1;
                }
                composerImpl.end(false);
                List listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new AlertButton[]{alertButton, new AlertButton("Merge", null, (Function0) obj, 6)});
                composerImpl.startReplaceGroup(-755157721);
                boolean z6 = (i7 & 112) == 32;
                Object rememberedValue2 = composerImpl.rememberedValue();
                Object obj2 = rememberedValue2;
                if (z6 || rememberedValue2 == neverEqualPolicy2) {
                    final int i8 = 0;
                    Function0 function0 = new Function0() { // from class: com.sonora.player.ui.browse.SongSelectionKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (i8) {
                                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                    selectionDialogs.confirmMerge$delegate.setValue(null);
                                    break;
                                case 1:
                                    selectionDialogs.deleteMany$delegate.setValue(null);
                                    break;
                                case 2:
                                    selectionDialogs.deleteOne$delegate.setValue(null);
                                    break;
                                default:
                                    selectionDialogs.newPlaylistFor$delegate.setValue(null);
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    composerImpl.updateRememberedValue(function0);
                    obj2 = function0;
                }
                composerImpl.end(false);
                z = true;
                th = null;
                z2 = false;
                DialogsKt.ThemedAlert(m, "Sonora keeps the best-quality copy in your lists; the other files stay on your phone (you can delete them in Settings › Duplicates).", listOf, (Function0) obj2, composerImpl, 48, 0);
            }
            composerImpl.end(z2);
            List list2 = (List) selectionDialogs.deleteMany$delegate.getValue();
            composerImpl.startReplaceGroup(1054385349);
            if (list2 == null) {
                i5 = i;
                z4 = z;
                composerImpl2 = composerImpl;
                i6 = 32;
                z5 = z2;
                mediaLibrary2 = library;
            } else {
                composerImpl.startReplaceGroup(-755154319);
                boolean changed = composerImpl.changed(list2);
                Object rememberedValue3 = composerImpl.rememberedValue();
                Object obj3 = rememberedValue3;
                if (changed || rememberedValue3 == neverEqualPolicy2) {
                    HashSet hashSet2 = new HashSet();
                    HashSet hashSet3 = new HashSet();
                    Iterator it = list2.iterator();
                    boolean z7 = z2;
                    int i9 = z7 ? 1 : 0;
                    int i10 = i9;
                    int i11 = i10;
                    int i12 = z7;
                    while (it.hasNext()) {
                        ArrayList mergedCopies = library.mergedCopies((String) it.next());
                        Track track = (Track) CollectionsKt.firstOrNull(mergedCopies);
                        if (track != null && hashSet2.add(track.id)) {
                            i11++;
                            ArrayList arrayList = new ArrayList();
                            Iterator it2 = mergedCopies.iterator();
                            while (it2.hasNext()) {
                                Object next = it2.next();
                                HashSet hashSet4 = hashSet2;
                                Track track2 = (Track) next;
                                if (!track2.isCueTrack() && hashSet3.add(track2.id)) {
                                    arrayList.add(next);
                                }
                                hashSet2 = hashSet4;
                            }
                            hashSet = hashSet2;
                            if (!mergedCopies.isEmpty()) {
                                Iterator it3 = mergedCopies.iterator();
                                while (it3.hasNext()) {
                                    if (!((Track) it3.next()).isCueTrack()) {
                                        break;
                                    }
                                }
                            }
                            i10++;
                            i12 += arrayList.size();
                            if (arrayList.isEmpty()) {
                                i3 = 0;
                            } else {
                                Iterator it4 = arrayList.iterator();
                                i3 = 0;
                                while (it4.hasNext()) {
                                    if (library.isDriveTrack((Track) it4.next()) && (i3 = i3 + 1) < 0) {
                                        CollectionsKt__CollectionsKt.throwCountOverflow();
                                        throw th;
                                    }
                                }
                            }
                            i9 += i3;
                        } else {
                            hashSet = hashSet2;
                        }
                        hashSet2 = hashSet;
                        i12 = i12;
                    }
                    SongsDeleteInfo songsDeleteInfo = new SongsDeleteInfo(i11, i12, i9, i10);
                    composerImpl.updateRememberedValue(songsDeleteInfo);
                    obj3 = songsDeleteInfo;
                }
                SongsDeleteInfo info = (SongsDeleteInfo) obj3;
                composerImpl.end(false);
                boolean deleteAllowed = App.getDrive().signIn.getDeleteAllowed();
                Intrinsics.checkNotNullParameter(info, "info");
                int i13 = info.songCount;
                String str3 = "Delete " + i13 + " song" + (i13 == 1 ? "" : "s") + " from your phone?";
                ArrayList arrayList2 = new ArrayList();
                int i14 = info.driveCount;
                int i15 = info.fileCount;
                if (i15 == 0) {
                    joinToString$default = "These songs are parts of longer files that they share with the rest of their albums, so they can't be deleted on their own.";
                    str = str3;
                } else {
                    arrayList2.add("The music files are deleted for good. This can't be undone.");
                    int i16 = info.cueOnlyCount;
                    int i17 = i15 - (i13 - i16);
                    if (i17 > 0) {
                        arrayList2.add((i17 == 1 ? "1 merged duplicate copy is" : ErrorCode$EnumUnboxingLocalUtility.m(" merged duplicate copies are", i17)) + " deleted too.");
                    }
                    if (i14 > 0) {
                        arrayList2.add(BrowseLogic.driveSentence(i14, deleteAllowed, false));
                    }
                    if (i16 > 0) {
                        String str4 = i16 == 1 ? "" : "s";
                        String str5 = i16 == 1 ? "is" : "are";
                        if (i16 == 1) {
                            str = str3;
                            str2 = "is";
                        } else {
                            str2 = "are";
                            str = str3;
                        }
                        arrayList2.add(i16 + " song" + str4 + " that " + str5 + " part of a longer file " + str2 + " left alone.");
                    } else {
                        str = str3;
                    }
                    joinToString$default = CollectionsKt.joinToString$default(arrayList2, "\n\n", null, null, null, 62);
                }
                String str6 = i15 == 0 ? "OK" : "Delete";
                boolean z8 = i14 > 0 && deleteAllowed;
                composerImpl.startReplaceGroup(-755140935);
                boolean changed2 = composerImpl.changed(info) | ((i7 & 14) == 4) | composerImpl.changedInstance(library) | composerImpl.changedInstance(list2);
                Object rememberedValue4 = composerImpl.rememberedValue();
                if (changed2 || rememberedValue4 == neverEqualPolicy2) {
                    neverEqualPolicy = neverEqualPolicy2;
                    mediaLibrary = library;
                    z3 = false;
                    i4 = i;
                    z4 = true;
                    MP4TagWriter$$ExternalSyntheticLambda0 mP4TagWriter$$ExternalSyntheticLambda0 = new MP4TagWriter$$ExternalSyntheticLambda0(info, songSelection, library, list2, 5);
                    composerImpl.updateRememberedValue(mP4TagWriter$$ExternalSyntheticLambda0);
                    rememberedValue4 = mP4TagWriter$$ExternalSyntheticLambda0;
                } else {
                    i4 = i;
                    neverEqualPolicy = neverEqualPolicy2;
                    mediaLibrary = library;
                    z3 = false;
                    z4 = true;
                }
                Function1 function1 = (Function1) rememberedValue4;
                composerImpl.end(z3);
                composerImpl.startReplaceGroup(-755132379);
                boolean z9 = (i7 & 112) == 32 ? z4 : z3;
                Object rememberedValue5 = composerImpl.rememberedValue();
                Object obj4 = rememberedValue5;
                if (z9 || rememberedValue5 == neverEqualPolicy) {
                    final int i18 = 1;
                    Function0 function02 = new Function0() { // from class: com.sonora.player.ui.browse.SongSelectionKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (i18) {
                                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                    selectionDialogs.confirmMerge$delegate.setValue(null);
                                    break;
                                case 1:
                                    selectionDialogs.deleteMany$delegate.setValue(null);
                                    break;
                                case 2:
                                    selectionDialogs.deleteOne$delegate.setValue(null);
                                    break;
                                default:
                                    selectionDialogs.newPlaylistFor$delegate.setValue(null);
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    composerImpl.updateRememberedValue(function02);
                    obj4 = function02;
                }
                composerImpl.end(z3);
                i5 = i4;
                i6 = 32;
                z5 = z3;
                mediaLibrary2 = mediaLibrary;
                neverEqualPolicy2 = neverEqualPolicy;
                composerImpl2 = composerImpl;
                CloseableKt.DeleteFilesDialog(str, joinToString$default, str6, z8, function1, (Function0) obj4, composerImpl, 0);
            }
            composerImpl2.end(z5);
            SongDeleteRequest songDeleteRequest = (SongDeleteRequest) selectionDialogs.deleteOne$delegate.getValue();
            composerImpl2.startReplaceGroup(1054412453);
            int i19 = i7 & 112;
            boolean z10 = i19 == i6 ? z4 : z5;
            Object rememberedValue6 = composerImpl.rememberedValue();
            if (z10 || rememberedValue6 == neverEqualPolicy2) {
                final int i20 = 2;
                rememberedValue6 = new Function0() { // from class: com.sonora.player.ui.browse.SongSelectionKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i20) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                selectionDialogs.confirmMerge$delegate.setValue(null);
                                break;
                            case 1:
                                selectionDialogs.deleteMany$delegate.setValue(null);
                                break;
                            case 2:
                                selectionDialogs.deleteOne$delegate.setValue(null);
                                break;
                            default:
                                selectionDialogs.newPlaylistFor$delegate.setValue(null);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                };
                composerImpl2.updateRememberedValue(rememberedValue6);
            }
            Function0 function03 = (Function0) rememberedValue6;
            composerImpl2.end(z5);
            composerImpl2.startReplaceGroup(1054413788);
            int i21 = i7 & 14;
            boolean z11 = i21 == 4 ? z4 : z5;
            Object rememberedValue7 = composerImpl.rememberedValue();
            if (z11 || rememberedValue7 == neverEqualPolicy2) {
                songSelection2 = songSelection;
                rememberedValue7 = new SongSelectionKt$$ExternalSyntheticLambda0(songSelection2, 2);
                composerImpl2.updateRememberedValue(rememberedValue7);
            } else {
                songSelection2 = songSelection;
            }
            Function0 function04 = (Function0) rememberedValue7;
            composerImpl2.end(z5);
            ComposerImpl composerImpl3 = composerImpl2;
            NeverEqualPolicy neverEqualPolicy3 = neverEqualPolicy2;
            MediaLibrary mediaLibrary3 = mediaLibrary2;
            int i22 = i6;
            zaa.DeleteSongDialog(songDeleteRequest, function03, function04, composerImpl, 0, 0);
            List list3 = (List) selectionDialogs.newPlaylistFor$delegate.getValue();
            if (list3 == null) {
                songSelection3 = songSelection2;
            } else {
                composerImpl3.startReplaceGroup(-755118807);
                boolean changedInstance2 = composerImpl3.changedInstance(mediaLibrary3) | composerImpl3.changedInstance(list3) | (i21 == 4 ? z4 : false);
                Object rememberedValue8 = composerImpl.rememberedValue();
                if (changedInstance2 || rememberedValue8 == neverEqualPolicy3) {
                    rememberedValue8 = new DialogsKt$$ExternalSyntheticLambda8(mediaLibrary3, list3, songSelection2, 10);
                    composerImpl3.updateRememberedValue(rememberedValue8);
                }
                Function1 function12 = (Function1) rememberedValue8;
                composerImpl3.end(false);
                composerImpl3.startReplaceGroup(-755106775);
                boolean z12 = i19 == i22 ? z4 : false;
                Object rememberedValue9 = composerImpl.rememberedValue();
                if (z12 || rememberedValue9 == neverEqualPolicy3) {
                    final int i23 = 3;
                    rememberedValue9 = new Function0() { // from class: com.sonora.player.ui.browse.SongSelectionKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (i23) {
                                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                    selectionDialogs.confirmMerge$delegate.setValue(null);
                                    break;
                                case 1:
                                    selectionDialogs.deleteMany$delegate.setValue(null);
                                    break;
                                case 2:
                                    selectionDialogs.deleteOne$delegate.setValue(null);
                                    break;
                                default:
                                    selectionDialogs.newPlaylistFor$delegate.setValue(null);
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    composerImpl3.updateRememberedValue(rememberedValue9);
                }
                Function0 function05 = (Function0) rememberedValue9;
                composerImpl3.end(false);
                songSelection3 = songSelection2;
                DialogsKt.m689TextPromptDialogP0npkNc("New Playlist", null, null, "Name", "Create", null, false, 0, 0, function12, function05, composerImpl, 27654, 0, 486);
            }
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new TagsEntryKt$$ExternalSyntheticLambda0(songSelection3, selectionDialogs, i5, 4);
        }
    }

    public static final SongSelection rememberSongSelection(ComposerImpl composerImpl) {
        composerImpl.startReplaceGroup(-2074865640);
        composerImpl.startReplaceGroup(1198958084);
        Object rememberedValue = composerImpl.rememberedValue();
        if (rememberedValue == Composer$Companion.Empty) {
            rememberedValue = new SongSelection();
            composerImpl.updateRememberedValue(rememberedValue);
        }
        SongSelection songSelection = (SongSelection) rememberedValue;
        composerImpl.end(false);
        composerImpl.end(false);
        return songSelection;
    }
}
