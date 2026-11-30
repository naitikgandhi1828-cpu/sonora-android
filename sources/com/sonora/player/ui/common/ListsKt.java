package com.sonora.player.ui.common;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt$scroll$2;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValues;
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
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.SliderKt$SliderImpl$2$1;
import androidx.compose.material3.SwitchColors;
import androidx.compose.material3.SwitchKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.tokens.SwitchTokens;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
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
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import coil.ImageLoaders;
import coil.size.Dimension;
import coil.util.Contexts;
import com.sonora.player.ui.dsp.DspPartsKt$$ExternalSyntheticLambda1;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.enums.EnumEntriesList;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedDoubleRange;
import kotlin.time.DurationKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public abstract class ListsKt {
    public static final float ListHorizontalInset = 16;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ButtonRow(final String str, Modifier modifier, String str2, ButtonRole buttonRole, boolean z, boolean z2, String str3, final Function0 onClick, ComposerImpl composerImpl, final int i, final int i2) {
        int i3;
        String str4;
        int i4;
        final ButtonRole buttonRole2;
        int i5;
        boolean z3;
        int i6;
        boolean z4;
        int i7;
        final Modifier modifier2;
        final String str5;
        final String str6;
        final boolean z5;
        final boolean z6;
        RecomposeScopeImpl endRestartGroup;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        composerImpl.startRestartGroup(1803450072);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i8 = i3 | 48;
        int i9 = i2 & 4;
        if (i9 != 0) {
            i8 = i3 | 432;
        } else if ((i & 384) == 0) {
            str4 = str2;
            i8 |= composerImpl.changed(str4) ? 256 : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i8 |= 3072;
            } else if ((i & 3072) == 0) {
                buttonRole2 = buttonRole;
                i8 |= composerImpl.changed(buttonRole2) ? 2048 : 1024;
                i5 = i2 & 16;
                if (i5 != 0) {
                    i8 |= 24576;
                } else if ((i & 24576) == 0) {
                    z3 = z;
                    i8 |= composerImpl.changed(z3) ? 16384 : 8192;
                    i6 = i2 & 32;
                    if (i6 == 0) {
                        i8 |= 196608;
                    } else if ((196608 & i) == 0) {
                        z4 = z2;
                        i8 |= composerImpl.changed(z4) ? 131072 : 65536;
                        i7 = i8 | 1572864;
                        if ((12582912 & i) == 0) {
                            i7 |= composerImpl.changedInstance(onClick) ? 8388608 : 4194304;
                        }
                        if ((4793491 & i7) == 4793490 || !composerImpl.getSkipping()) {
                            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                            String str7 = i9 != 0 ? null : str4;
                            if (i4 != 0) {
                                buttonRole2 = ButtonRole.normal;
                            }
                            boolean z7 = i5 != 0 ? true : z3;
                            boolean z8 = i6 != 0 ? false : z4;
                            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                            long destructive = buttonRole2 == ButtonRole.destructive ? Contexts.getDestructive(theme) : theme.accent;
                            m695ThemedRowRioW2k(str, companion, null, str7, destructive, destructive, null, 0L, false, z7, onClick, null, null, null, z8 ? ComposableSingletons$ListsKt.f25lambda1 : null, composerImpl, (i7 & 126) | ((i7 << 3) & 7168) | (3670016 & i7) | ((i7 << 15) & 1879048192), (i7 >> 21) & 14, 14724);
                            modifier2 = companion;
                            str5 = null;
                            str6 = str7;
                            z5 = z7;
                            z6 = z8;
                            buttonRole2 = buttonRole2;
                        } else {
                            composerImpl.skipToGroupEnd();
                            modifier2 = modifier;
                            str6 = str4;
                            z5 = z3;
                            z6 = z4;
                            str5 = str3;
                        }
                        endRestartGroup = composerImpl.endRestartGroup();
                        if (endRestartGroup != null) {
                            endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.common.ListsKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                                    String str8 = str;
                                    Function0 function0 = onClick;
                                    ListsKt.ButtonRow(str8, modifier2, str6, buttonRole2, z5, z6, str5, function0, (ComposerImpl) obj, updateChangedFlags, i2);
                                    return Unit.INSTANCE;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    z4 = z2;
                    i7 = i8 | 1572864;
                    if ((12582912 & i) == 0) {
                    }
                    if ((4793491 & i7) == 4793490) {
                    }
                    Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                    if (i9 != 0) {
                    }
                    if (i4 != 0) {
                    }
                    if (i5 != 0) {
                    }
                    if (i6 != 0) {
                    }
                    Theme theme2 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                    long destructive2 = buttonRole2 == ButtonRole.destructive ? Contexts.getDestructive(theme2) : theme2.accent;
                    m695ThemedRowRioW2k(str, companion2, null, str7, destructive2, destructive2, null, 0L, false, z7, onClick, null, null, null, z8 ? ComposableSingletons$ListsKt.f25lambda1 : null, composerImpl, (i7 & 126) | ((i7 << 3) & 7168) | (3670016 & i7) | ((i7 << 15) & 1879048192), (i7 >> 21) & 14, 14724);
                    modifier2 = companion2;
                    str5 = null;
                    str6 = str7;
                    z5 = z7;
                    z6 = z8;
                    buttonRole2 = buttonRole2;
                    endRestartGroup = composerImpl.endRestartGroup();
                    if (endRestartGroup != null) {
                    }
                }
                z3 = z;
                i6 = i2 & 32;
                if (i6 == 0) {
                }
                z4 = z2;
                i7 = i8 | 1572864;
                if ((12582912 & i) == 0) {
                }
                if ((4793491 & i7) == 4793490) {
                }
                Modifier.Companion companion22 = Modifier.Companion.$$INSTANCE;
                if (i9 != 0) {
                }
                if (i4 != 0) {
                }
                if (i5 != 0) {
                }
                if (i6 != 0) {
                }
                Theme theme22 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                long destructive22 = buttonRole2 == ButtonRole.destructive ? Contexts.getDestructive(theme22) : theme22.accent;
                m695ThemedRowRioW2k(str, companion22, null, str7, destructive22, destructive22, null, 0L, false, z7, onClick, null, null, null, z8 ? ComposableSingletons$ListsKt.f25lambda1 : null, composerImpl, (i7 & 126) | ((i7 << 3) & 7168) | (3670016 & i7) | ((i7 << 15) & 1879048192), (i7 >> 21) & 14, 14724);
                modifier2 = companion22;
                str5 = null;
                str6 = str7;
                z5 = z7;
                z6 = z8;
                buttonRole2 = buttonRole2;
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            buttonRole2 = buttonRole;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            z3 = z;
            i6 = i2 & 32;
            if (i6 == 0) {
            }
            z4 = z2;
            i7 = i8 | 1572864;
            if ((12582912 & i) == 0) {
            }
            if ((4793491 & i7) == 4793490) {
            }
            Modifier.Companion companion222 = Modifier.Companion.$$INSTANCE;
            if (i9 != 0) {
            }
            if (i4 != 0) {
            }
            if (i5 != 0) {
            }
            if (i6 != 0) {
            }
            Theme theme222 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            long destructive222 = buttonRole2 == ButtonRole.destructive ? Contexts.getDestructive(theme222) : theme222.accent;
            m695ThemedRowRioW2k(str, companion222, null, str7, destructive222, destructive222, null, 0L, false, z7, onClick, null, null, null, z8 ? ComposableSingletons$ListsKt.f25lambda1 : null, composerImpl, (i7 & 126) | ((i7 << 3) & 7168) | (3670016 & i7) | ((i7 << 15) & 1879048192), (i7 >> 21) & 14, 14724);
            modifier2 = companion222;
            str5 = null;
            str6 = str7;
            z5 = z7;
            z6 = z8;
            buttonRole2 = buttonRole2;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        str4 = str2;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        buttonRole2 = buttonRole;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        z3 = z;
        i6 = i2 & 32;
        if (i6 == 0) {
        }
        z4 = z2;
        i7 = i8 | 1572864;
        if ((12582912 & i) == 0) {
        }
        if ((4793491 & i7) == 4793490) {
        }
        Modifier.Companion companion2222 = Modifier.Companion.$$INSTANCE;
        if (i9 != 0) {
        }
        if (i4 != 0) {
        }
        if (i5 != 0) {
        }
        if (i6 != 0) {
        }
        Theme theme2222 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
        long destructive2222 = buttonRole2 == ButtonRole.destructive ? Contexts.getDestructive(theme2222) : theme2222.accent;
        m695ThemedRowRioW2k(str, companion2222, null, str7, destructive2222, destructive2222, null, 0L, false, z7, onClick, null, null, null, z8 ? ComposableSingletons$ListsKt.f25lambda1 : null, composerImpl, (i7 & 126) | ((i7 << 3) & 7168) | (3670016 & i7) | ((i7 << 15) & 1879048192), (i7 >> 21) & 14, 14724);
        modifier2 = companion2222;
        str5 = null;
        str6 = str7;
        z5 = z7;
        z6 = z8;
        buttonRole2 = buttonRole2;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    public static final void ChoiceDialog(final String str, final EnumEntriesList options, final Enum r36, final Function1 onSelect, final Function0 onDismissRequest, final Function1 function1, ComposerImpl composerImpl, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(onSelect, "onSelect");
        Intrinsics.checkNotNullParameter(onDismissRequest, "onDismissRequest");
        composerImpl.startRestartGroup(-1127189032);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(options) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? composerImpl.changed(r36) : composerImpl.changedInstance(r36) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changedInstance(onSelect) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImpl.changedInstance(onDismissRequest) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImpl.changedInstance(function1) ? 131072 : 65536;
        }
        int i3 = i2;
        if ((74899 & i3) == 74898 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            long j = theme.textPrimary;
            DividerKt.m206AlertDialogOix01E0(onDismissRequest, ThreadMap_jvmKt.rememberComposableLambda(-2113564528, new ListsKt$ChoiceDialog$2(onDismissRequest, 0), composerImpl), null, null, null, ThreadMap_jvmKt.rememberComposableLambda(-763244276, new ListsKt$ChoiceDialog$3(str, 0), composerImpl), ThreadMap_jvmKt.rememberComposableLambda(1721819435, new ListsKt$ChoiceDialog$4(options, onSelect, onDismissRequest, function1, theme, r36), composerImpl), null, theme.surfaceElevated, 0L, j, j, 0, null, composerImpl, ((i3 >> 12) & 14) | 1769520, 384, 8860);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.common.ListsKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    String str2 = str;
                    Function0 function0 = onDismissRequest;
                    Function1 function12 = function1;
                    ListsKt.ChoiceDialog(str2, options, r36, onSelect, function0, function12, (ComposerImpl) obj, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0054  */
    /* renamed from: ColorSwatch-eYu-_1M, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m690ColorSwatcheYu_1M(final long j, Modifier modifier, final float f, boolean z, Function0 function0, ComposerImpl composerImpl, final int i, final int i2) {
        int i3;
        boolean z2;
        int i4;
        Function0 function02;
        final Function0 function03;
        Modifier.Companion companion;
        RoundedCornerShape roundedCornerShape;
        long j2;
        int i5;
        Modifier modifier2;
        final Modifier modifier3;
        final boolean z3;
        RecomposeScopeImpl endRestartGroup;
        composerImpl.startRestartGroup(852514181);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(j) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i3 | 48;
        if ((i & 384) == 0) {
            i6 |= composerImpl.changed(f) ? 256 : 128;
        }
        int i7 = i2 & 8;
        if (i7 != 0) {
            i6 |= 3072;
        } else if ((i & 3072) == 0) {
            z2 = z;
            i6 |= composerImpl.changed(z2) ? 2048 : 1024;
            i4 = i2 & 16;
            if (i4 == 0) {
                i6 |= 24576;
            } else if ((i & 24576) == 0) {
                function02 = function0;
                i6 |= composerImpl.changedInstance(function02) ? 16384 : 8192;
                if ((i6 & 9363) == 9362 || !composerImpl.getSkipping()) {
                    Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                    if (i7 != 0) {
                        z2 = false;
                    }
                    function03 = i4 != 0 ? null : function02;
                    composerImpl.startReplaceGroup(418653300);
                    long Color = z2 ? ColorKt.Color(Color.m319getRedimpl(r9), Color.m318getGreenimpl(r9), Color.m316getBlueimpl(r9), 0.9f, Color.m317getColorSpaceimpl(((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).textPrimary)) : Color.Transparent;
                    composerImpl.end(false);
                    Modifier m103size3ABfNKs = SizeKt.m103size3ABfNKs(companion2, f);
                    RoundedCornerShape roundedCornerShape2 = RoundedCornerShapeKt.CircleShape;
                    Modifier clip = ClipKt.clip(m103size3ABfNKs, roundedCornerShape2);
                    if (function03 != null) {
                        roundedCornerShape = roundedCornerShape2;
                        j2 = Color;
                        companion = companion2;
                        i5 = 0;
                        modifier2 = ImageKt.m38clickableXHw0xAI$default(companion2, false, null, new Role(0), function03, 3);
                    } else {
                        companion = companion2;
                        roundedCornerShape = roundedCornerShape2;
                        j2 = Color;
                        i5 = 0;
                        modifier2 = companion;
                    }
                    BoxKt.Box(ImageKt.m35borderxT4_qwU(ImageKt.m34backgroundbw27NRU(clip.then(modifier2), j, roundedCornerShape), 2, j2, roundedCornerShape), composerImpl, i5);
                    modifier3 = companion;
                    z3 = z2;
                } else {
                    composerImpl.skipToGroupEnd();
                    modifier3 = modifier;
                    z3 = z2;
                    function03 = function02;
                }
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.common.ListsKt$$ExternalSyntheticLambda22
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                            Function0 function04 = function03;
                            ListsKt.m690ColorSwatcheYu_1M(j, modifier3, f, z3, function04, (ComposerImpl) obj, updateChangedFlags, i2);
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            function02 = function0;
            if ((i6 & 9363) == 9362) {
            }
            Modifier.Companion companion22 = Modifier.Companion.$$INSTANCE;
            if (i7 != 0) {
            }
            if (i4 != 0) {
            }
            composerImpl.startReplaceGroup(418653300);
            long Color2 = z2 ? ColorKt.Color(Color.m319getRedimpl(r9), Color.m318getGreenimpl(r9), Color.m316getBlueimpl(r9), 0.9f, Color.m317getColorSpaceimpl(((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).textPrimary)) : Color.Transparent;
            composerImpl.end(false);
            Modifier m103size3ABfNKs2 = SizeKt.m103size3ABfNKs(companion22, f);
            RoundedCornerShape roundedCornerShape22 = RoundedCornerShapeKt.CircleShape;
            Modifier clip2 = ClipKt.clip(m103size3ABfNKs2, roundedCornerShape22);
            if (function03 != null) {
            }
            BoxKt.Box(ImageKt.m35borderxT4_qwU(ImageKt.m34backgroundbw27NRU(clip2.then(modifier2), j, roundedCornerShape), 2, j2, roundedCornerShape), composerImpl, i5);
            modifier3 = companion;
            z3 = z2;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        z2 = z;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        function02 = function0;
        if ((i6 & 9363) == 9362) {
        }
        Modifier.Companion companion222 = Modifier.Companion.$$INSTANCE;
        if (i7 != 0) {
        }
        if (i4 != 0) {
        }
        composerImpl.startReplaceGroup(418653300);
        long Color22 = z2 ? ColorKt.Color(Color.m319getRedimpl(r9), Color.m318getGreenimpl(r9), Color.m316getBlueimpl(r9), 0.9f, Color.m317getColorSpaceimpl(((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).textPrimary)) : Color.Transparent;
        composerImpl.end(false);
        Modifier m103size3ABfNKs22 = SizeKt.m103size3ABfNKs(companion222, f);
        RoundedCornerShape roundedCornerShape222 = RoundedCornerShapeKt.CircleShape;
        Modifier clip22 = ClipKt.clip(m103size3ABfNKs22, roundedCornerShape222);
        if (function03 != null) {
        }
        BoxKt.Box(ImageKt.m35borderxT4_qwU(ImageKt.m34backgroundbw27NRU(clip22.then(modifier2), j, roundedCornerShape), 2, j2, roundedCornerShape), composerImpl, i5);
        modifier3 = companion;
        z3 = z2;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x004e  */
    /* renamed from: NavigationRow-Ccamzx0, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m691NavigationRowCcamzx0(final String title, Modifier modifier, String str, String str2, String str3, long j, boolean z, Function2 function2, final Function0 onClick, ComposerImpl composerImpl, final int i, final int i2) {
        int i3;
        String str4;
        int i4;
        String str5;
        long j2;
        int i5;
        String str6;
        boolean z2;
        String str7;
        long j3;
        Modifier modifier2;
        String str8;
        Function2 function22;
        final Modifier modifier3;
        final String str9;
        final String str10;
        final String str11;
        final long j4;
        final boolean z3;
        final Function2 function23;
        RecomposeScopeImpl endRestartGroup;
        int i6;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        composerImpl.startRestartGroup(1716372565);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(title) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i3 | 432;
        int i8 = i2 & 8;
        if (i8 != 0) {
            i7 = i3 | 3504;
        } else if ((i & 3072) == 0) {
            str4 = str2;
            i7 |= composerImpl.changed(str4) ? 2048 : 1024;
            i4 = i2 & 16;
            if (i4 == 0) {
                i7 |= 24576;
            } else if ((i & 24576) == 0) {
                str5 = str3;
                i7 |= composerImpl.changed(str5) ? 16384 : 8192;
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
                i5 = i7 | 14155776;
                if ((i & 100663296) == 0) {
                    i5 |= composerImpl.changedInstance(onClick) ? 67108864 : 33554432;
                }
                if ((38347923 & i5) == 38347922 || !composerImpl.getSkipping()) {
                    composerImpl.startDefaults();
                    if ((i & 1) != 0 || composerImpl.getDefaultsInvalid()) {
                        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                        if (i8 != 0) {
                            str4 = null;
                        }
                        if (i4 != 0) {
                            str5 = null;
                        }
                        if ((i2 & 32) != 0) {
                            i5 &= -458753;
                            j2 = ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).textSecondary;
                        }
                        str6 = str4;
                        z2 = true;
                        str7 = str5;
                        j3 = j2;
                        modifier2 = companion;
                        str8 = null;
                        function22 = null;
                    } else {
                        composerImpl.skipToGroupEnd();
                        if ((i2 & 32) != 0) {
                            i5 &= -458753;
                        }
                        modifier2 = modifier;
                        str8 = str;
                        z2 = z;
                        function22 = function2;
                        str6 = str4;
                        str7 = str5;
                        j3 = j2;
                    }
                    composerImpl.endDefaults();
                    int i9 = i5 << 6;
                    m695ThemedRowRioW2k(title, modifier2, str8, str6, 0L, 0L, str7, j3, true, z2, onClick, null, null, function22, null, composerImpl, (i5 & 14) | 100663296 | (i5 & 112) | (i5 & 896) | (i5 & 7168) | (3670016 & i9) | (i9 & 29360128) | ((i5 << 9) & 1879048192), ((i5 >> 24) & 14) | ((i5 >> 12) & 7168), 22576);
                    modifier3 = modifier2;
                    str9 = str8;
                    str10 = str6;
                    str11 = str7;
                    j4 = j3;
                    z3 = z2;
                    function23 = function22;
                } else {
                    composerImpl.skipToGroupEnd();
                    modifier3 = modifier;
                    str9 = str;
                    z3 = z;
                    function23 = function2;
                    j4 = j2;
                    str11 = str5;
                    str10 = str4;
                }
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.common.ListsKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                            Function0 function0 = onClick;
                            ListsKt.m691NavigationRowCcamzx0(title, modifier3, str9, str10, str11, j4, z3, function23, function0, (ComposerImpl) obj, updateChangedFlags, i2);
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            str5 = str3;
            if ((196608 & i) == 0) {
            }
            i5 = i7 | 14155776;
            if ((i & 100663296) == 0) {
            }
            if ((38347923 & i5) == 38347922) {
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
            str6 = str4;
            z2 = true;
            str7 = str5;
            j3 = j2;
            modifier2 = companion2;
            str8 = null;
            function22 = null;
            composerImpl.endDefaults();
            int i92 = i5 << 6;
            m695ThemedRowRioW2k(title, modifier2, str8, str6, 0L, 0L, str7, j3, true, z2, onClick, null, null, function22, null, composerImpl, (i5 & 14) | 100663296 | (i5 & 112) | (i5 & 896) | (i5 & 7168) | (3670016 & i92) | (i92 & 29360128) | ((i5 << 9) & 1879048192), ((i5 >> 24) & 14) | ((i5 >> 12) & 7168), 22576);
            modifier3 = modifier2;
            str9 = str8;
            str10 = str6;
            str11 = str7;
            j4 = j3;
            z3 = z2;
            function23 = function22;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        str4 = str2;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        str5 = str3;
        if ((196608 & i) == 0) {
        }
        i5 = i7 | 14155776;
        if ((i & 100663296) == 0) {
        }
        if ((38347923 & i5) == 38347922) {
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
        str6 = str4;
        z2 = true;
        str7 = str5;
        j3 = j2;
        modifier2 = companion22;
        str8 = null;
        function22 = null;
        composerImpl.endDefaults();
        int i922 = i5 << 6;
        m695ThemedRowRioW2k(title, modifier2, str8, str6, 0L, 0L, str7, j3, true, z2, onClick, null, null, function22, null, composerImpl, (i5 & 14) | 100663296 | (i5 & 112) | (i5 & 896) | (i5 & 7168) | (3670016 & i922) | (i922 & 29360128) | ((i5 << 9) & 1879048192), ((i5 >> 24) & 14) | ((i5 >> 12) & 7168), 22576);
        modifier3 = modifier2;
        str9 = str8;
        str10 = str6;
        str11 = str7;
        j4 = j3;
        z3 = z2;
        function23 = function22;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* renamed from: NoticeRow-ww6aTOc, reason: not valid java name */
    public static final void m692NoticeRowww6aTOc(String str, Modifier modifier, String str2, long j, ComposerImpl composerImpl, int i) {
        int i2;
        int i3;
        long j2;
        Modifier modifier2;
        RowScopeInstance rowScopeInstance;
        Modifier modifier3;
        long j3;
        composerImpl.startRestartGroup(1200599608);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i4 = i2 | 48;
        if ((i & 384) == 0) {
            i4 |= composerImpl.changed(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= 1024;
        }
        if ((i4 & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            modifier3 = modifier;
            j3 = j;
        } else {
            composerImpl.startDefaults();
            int i5 = i & 1;
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            if (i5 == 0 || composerImpl.getDefaultsInvalid()) {
                i3 = i4 & (-7169);
                j2 = ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).accent;
                modifier2 = companion;
            } else {
                composerImpl.skipToGroupEnd();
                modifier2 = modifier;
                j2 = j;
                i3 = i4 & (-7169);
            }
            composerImpl.endDefaults();
            Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(modifier2.then(SizeKt.FillWholeMaxWidth), 16, 10);
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
            int i6 = composerImpl.compoundKeyHash;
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
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i6))) {
                Scale$$ExternalSyntheticOutline0.m(i6, composerImpl, i6, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            composerImpl.startReplaceGroup(-864185637);
            if (str2 != null) {
                rowScopeInstance = rowScopeInstance2;
                Dimension.m657SFIcon_UE9MAk(str2, null, 18, j2, null, composerImpl, ((i3 >> 6) & 14) | 384, 18);
                OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(8));
            } else {
                rowScopeInstance = rowScopeInstance2;
            }
            composerImpl.end(false);
            TextKt.m227Text4IGK_g(str, rowScopeInstance.weight(companion, 1.0f, true), j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(13, null, false, composerImpl, 6), composerImpl, i3 & 14, 0, 65528);
            composerImpl.end(true);
            modifier3 = modifier2;
            j3 = j2;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new ListsKt$$ExternalSyntheticLambda5(str, modifier3, str2, j3, i, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void PickerRow(String str, EnumEntriesList options, Enum r42, Function1 onSelect, Modifier modifier, String str2, boolean z, boolean z2, Function1 function1, Function1 function12, ComposerImpl composerImpl, int i, int i2) {
        int i3;
        Function1 function13;
        int i4;
        NeverEqualPolicy neverEqualPolicy;
        Function1 function14;
        Function1 function15;
        String str3;
        Modifier modifier2;
        boolean z3;
        boolean z4;
        int i5;
        Object rememberedValue;
        Object m;
        int i6;
        int i7;
        int i8;
        Modifier modifier3;
        String str4;
        boolean z5;
        Function1 function16;
        Object rememberedValue2;
        RecomposeScopeImpl endRestartGroup;
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(onSelect, "onSelect");
        composerImpl.startRestartGroup(-1824049858);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changedInstance(options) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? composerImpl.changed(r42) : composerImpl.changedInstance(r42) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerImpl.changedInstance(onSelect) ? 2048 : 1024;
        }
        int i9 = 1794048 | i3;
        if ((12582912 & i) == 0) {
            i9 = 5988352 | i3;
        }
        int i10 = i2 & 256;
        if (i10 != 0) {
            i9 |= 100663296;
        } else if ((100663296 & i) == 0) {
            function13 = function1;
            i9 |= composerImpl.changedInstance(function13) ? 67108864 : 33554432;
            if ((805306368 & i) == 0) {
                i9 |= composerImpl.changedInstance(function12) ? 536870912 : 268435456;
            }
            if ((306783379 & i9) == 306783378 || !composerImpl.getSkipping()) {
                composerImpl.startDefaults();
                i4 = i & 1;
                neverEqualPolicy = Composer$Companion.Empty;
                if (i4 != 0 || composerImpl.getDefaultsInvalid()) {
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    boolean z6 = options.getSize() <= 8;
                    int i11 = i9 & (-29360129);
                    if (i10 == 0) {
                        composerImpl.startReplaceGroup(1307894259);
                        Object rememberedValue3 = composerImpl.rememberedValue();
                        if (rememberedValue3 == neverEqualPolicy) {
                            rememberedValue3 = MenuBuilder$picker$1.INSTANCE$1;
                            composerImpl.updateRememberedValue(rememberedValue3);
                        }
                        function14 = (Function1) rememberedValue3;
                        composerImpl.end(false);
                    } else {
                        function14 = function13;
                    }
                    function15 = function14;
                    str3 = null;
                    modifier2 = companion;
                    z3 = z6;
                    z4 = true;
                    i5 = i11;
                } else {
                    composerImpl.skipToGroupEnd();
                    modifier2 = modifier;
                    str3 = str2;
                    z4 = z;
                    z3 = z2;
                    i5 = i9 & (-29360129);
                    function15 = function13;
                }
                composerImpl.endDefaults();
                Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                composerImpl.startReplaceGroup(1307898029);
                rememberedValue = composerImpl.rememberedValue();
                if (rememberedValue == neverEqualPolicy) {
                    rememberedValue = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, NeverEqualPolicy.INSTANCE$3);
                    composerImpl.updateRememberedValue(rememberedValue);
                }
                MutableState mutableState = (MutableState) rememberedValue;
                m = ErrorCode$EnumUnboxingLocalUtility.m(1307902074, composerImpl, false);
                if (m == neverEqualPolicy) {
                    m = new ListsKt$$ExternalSyntheticLambda14(mutableState, 0);
                    composerImpl.updateRememberedValue(m);
                }
                composerImpl.end(false);
                i6 = i5;
                i7 = i6 & 14;
                i8 = i6 >> 6;
                m695ThemedRowRioW2k(str, modifier2, null, str3, 0L, 0L, null, 0L, false, z4, (Function0) m, null, null, null, ThreadMap_jvmKt.rememberComposableLambda(-789086979, new ListsKt$PickerRow$4(z3, options, function12, function15, r42, onSelect, theme, mutableState), composerImpl), composerImpl, ((i6 >> 9) & 112) | i7 | (i8 & 7168) | ((i6 << 9) & 1879048192), 24582, 14836);
                if (z3 && ((Boolean) mutableState.getValue()).booleanValue()) {
                    composerImpl.startReplaceGroup(1307936699);
                    rememberedValue2 = composerImpl.rememberedValue();
                    if (rememberedValue2 == neverEqualPolicy) {
                        rememberedValue2 = new ListsKt$$ExternalSyntheticLambda14(mutableState, 27);
                        composerImpl.updateRememberedValue(rememberedValue2);
                    }
                    composerImpl.end(false);
                    ChoiceDialog(str, options, r42, onSelect, (Function0) rememberedValue2, function12, composerImpl, i7 | 24576 | (i6 & 112) | ((i8 & 8) << 6) | (i6 & 896) | (i6 & 7168) | ((i6 >> 12) & 458752));
                }
                modifier3 = modifier2;
                str4 = str3;
                z5 = z4;
                function16 = function15;
            } else {
                composerImpl.skipToGroupEnd();
                modifier3 = modifier;
                str4 = str2;
                z5 = z;
                z3 = z2;
                function16 = function13;
            }
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.block = new ListsKt$$ExternalSyntheticLambda16(str, options, r42, onSelect, modifier3, str4, z5, z3, function16, function12, i, i2);
                return;
            }
            return;
        }
        function13 = function1;
        if ((805306368 & i) == 0) {
        }
        if ((306783379 & i9) == 306783378) {
        }
        composerImpl.startDefaults();
        i4 = i & 1;
        neverEqualPolicy = Composer$Companion.Empty;
        if (i4 != 0) {
        }
        Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
        if (options.getSize() <= 8) {
        }
        int i112 = i9 & (-29360129);
        if (i10 == 0) {
        }
        function15 = function14;
        str3 = null;
        modifier2 = companion2;
        z3 = z6;
        z4 = true;
        i5 = i112;
        composerImpl.endDefaults();
        Theme theme2 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
        composerImpl.startReplaceGroup(1307898029);
        rememberedValue = composerImpl.rememberedValue();
        if (rememberedValue == neverEqualPolicy) {
        }
        MutableState mutableState2 = (MutableState) rememberedValue;
        m = ErrorCode$EnumUnboxingLocalUtility.m(1307902074, composerImpl, false);
        if (m == neverEqualPolicy) {
        }
        composerImpl.end(false);
        i6 = i5;
        i7 = i6 & 14;
        i8 = i6 >> 6;
        m695ThemedRowRioW2k(str, modifier2, null, str3, 0L, 0L, null, 0L, false, z4, (Function0) m, null, null, null, ThreadMap_jvmKt.rememberComposableLambda(-789086979, new ListsKt$PickerRow$4(z3, options, function12, function15, r42, onSelect, theme2, mutableState2), composerImpl), composerImpl, ((i6 >> 9) & 112) | i7 | (i8 & 7168) | ((i6 << 9) & 1879048192), 24582, 14836);
        if (z3) {
            composerImpl.startReplaceGroup(1307936699);
            rememberedValue2 = composerImpl.rememberedValue();
            if (rememberedValue2 == neverEqualPolicy) {
            }
            composerImpl.end(false);
            ChoiceDialog(str, options, r42, onSelect, (Function0) rememberedValue2, function12, composerImpl, i7 | 24576 | (i6 & 112) | ((i8 & 8) << 6) | (i6 & 896) | (i6 & 7168) | ((i6 >> 12) & 458752));
        }
        modifier3 = modifier2;
        str4 = str3;
        z5 = z4;
        function16 = function15;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0110 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01cb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ProgressRow(String str, Double d, Modifier modifier, String str2, String str3, Function0 function0, ComposerImpl composerImpl, int i, int i2) {
        int i3;
        String str4;
        int i4;
        Function0 function02;
        int i5;
        Modifier.Companion companion;
        String str5;
        Theme theme;
        int i6;
        int i7;
        Theme theme2;
        Modifier.Companion companion2;
        ComposerImpl composerImpl2;
        boolean z;
        int i8;
        Modifier.Companion companion3;
        Modifier.Companion companion4;
        Modifier modifier2;
        String str6;
        Function0 function03;
        RecomposeScopeImpl endRestartGroup;
        composerImpl.startRestartGroup(1805079170);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changed(d) ? 32 : 16;
        }
        int i9 = i3 | 384;
        if ((i & 3072) == 0) {
            i9 |= composerImpl.changed(str2) ? 2048 : 1024;
        }
        int i10 = i2 & 16;
        if (i10 != 0) {
            i9 |= 24576;
        } else if ((i & 24576) == 0) {
            str4 = str3;
            i9 |= composerImpl.changed(str4) ? 16384 : 8192;
            i4 = i2 & 32;
            if (i4 == 0) {
                i9 |= 196608;
            } else if ((196608 & i) == 0) {
                function02 = function0;
                i9 |= composerImpl.changedInstance(function02) ? 131072 : 65536;
                i5 = i9;
                if ((i5 & 74899) == 74898 || !composerImpl.getSkipping()) {
                    companion = Modifier.Companion.$$INSTANCE;
                    str5 = i10 != 0 ? null : str4;
                    Function0 function04 = i4 != 0 ? null : function02;
                    theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                    Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(SizeKt.FillWholeMaxWidth, 16, 10);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl, 0);
                    i6 = composerImpl.compoundKeyHash;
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
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetMeasurePolicy;
                    AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$12);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (!composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i6))) {
                        Scale$$ExternalSyntheticOutline0.m(i6, composerImpl, i6, composeUiNode$Companion$SetModifier$13);
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetModifier;
                    AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, composeUiNode$Companion$SetModifier$14);
                    composerImpl.startReplaceGroup(-237384422);
                    if (str == null || str5 != null) {
                        RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
                        i7 = composerImpl.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
                        Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, companion);
                        composerImpl.startReusableNode();
                        if (composerImpl.inserting) {
                            composerImpl.createNode(layoutNode$Companion$Constructor$1);
                        } else {
                            composerImpl.useNode();
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, composeUiNode$Companion$SetModifier$1);
                        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$12);
                        if (!composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i7))) {
                            Scale$$ExternalSyntheticOutline0.m(i7, composerImpl, i7, composeUiNode$Companion$SetModifier$13);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, composeUiNode$Companion$SetModifier$14);
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        composerImpl.startReplaceGroup(853362068);
                        composerImpl.end(false);
                        String str7 = str == null ? "" : str;
                        TextKt.m227Text4IGK_g(str7, rowScopeInstance.weight(companion, 1.0f, true), theme.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(13, FontWeight.SemiBold, false, composerImpl, 4), composerImpl, 0, 3120, 55288);
                        composerImpl.startReplaceGroup(853374039);
                        if (str5 != null || function04 == null) {
                            theme2 = theme;
                            companion2 = companion;
                        } else {
                            float f = 6;
                            companion2 = companion;
                            theme2 = theme;
                            TextKt.m227Text4IGK_g(str5, OffsetKt.m91paddingVpY3zN4(ImageKt.m38clickableXHw0xAI$default(ClipKt.clip(companion, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(f)), false, null, new Role(0), function04, 3), 8, f), theme.accent, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(12, null, false, composerImpl, 6), composerImpl, (i5 >> 12) & 14, 3072, 57336);
                        }
                        composerImpl2 = composerImpl;
                        z = false;
                        composerImpl2.end(false);
                        composerImpl2.end(true);
                        i8 = 6;
                        companion3 = companion2;
                        OffsetKt.Spacer(composerImpl2, SizeKt.m97height3ABfNKs(companion3, 6));
                    } else {
                        composerImpl2 = composerImpl;
                        z = false;
                        theme2 = theme;
                        i8 = 6;
                        companion3 = companion;
                    }
                    composerImpl2.end(z);
                    composerImpl2.startReplaceGroup(-237353860);
                    DurationKt.m733ThemedProgressBarEfRbmQ0(d.doubleValue(), null, 0.0f, 0L, composerImpl, (i5 >> 3) & 14);
                    composerImpl2.end(z);
                    composerImpl2.startReplaceGroup(-237351824);
                    if (str2 != null || str2.length() == 0) {
                        companion4 = companion3;
                    } else {
                        OffsetKt.Spacer(composerImpl2, SizeKt.m97height3ABfNKs(companion3, 4));
                        int i11 = (i5 >> 9) & 14;
                        companion4 = companion3;
                        TextKt.m227Text4IGK_g(str2, null, theme2.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(11, null, z, composerImpl2, i8), composerImpl, i11, 3120, 55290);
                    }
                    composerImpl.end(false);
                    composerImpl.end(true);
                    modifier2 = companion4;
                    str6 = str5;
                    function03 = function04;
                } else {
                    composerImpl.skipToGroupEnd();
                    modifier2 = modifier;
                    str6 = str4;
                    function03 = function02;
                }
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.block = new ListsKt$$ExternalSyntheticLambda9(str, d, modifier2, str2, str6, function03, i, i2);
                    return;
                }
                return;
            }
            function02 = function0;
            i5 = i9;
            if ((i5 & 74899) == 74898) {
            }
            companion = Modifier.Companion.$$INSTANCE;
            if (i10 != 0) {
            }
            if (i4 != 0) {
            }
            theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            Modifier m91paddingVpY3zN42 = OffsetKt.m91paddingVpY3zN4(SizeKt.FillWholeMaxWidth, 16, 10);
            ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl, 0);
            i6 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl, m91paddingVpY3zN42);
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
            Scale$$ExternalSyntheticOutline0.m(i6, composerImpl, i6, composeUiNode$Companion$SetModifier$132);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$142 = ComposeUiNode.Companion.SetModifier;
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier3, composeUiNode$Companion$SetModifier$142);
            composerImpl.startReplaceGroup(-237384422);
            if (str == null) {
            }
            RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
            i7 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope22 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier22 = Actual_jvmKt.materializeModifier(composerImpl, companion);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
            }
            AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$15);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope22, composeUiNode$Companion$SetModifier$122);
            if (!composerImpl.inserting) {
            }
            Scale$$ExternalSyntheticOutline0.m(i7, composerImpl, i7, composeUiNode$Companion$SetModifier$132);
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier22, composeUiNode$Companion$SetModifier$142);
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            composerImpl.startReplaceGroup(853362068);
            composerImpl.end(false);
            if (str == null) {
            }
            TextKt.m227Text4IGK_g(str7, rowScopeInstance2.weight(companion, 1.0f, true), theme.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(13, FontWeight.SemiBold, false, composerImpl, 4), composerImpl, 0, 3120, 55288);
            composerImpl.startReplaceGroup(853374039);
            if (str5 != null) {
            }
            theme2 = theme;
            companion2 = companion;
            composerImpl2 = composerImpl;
            z = false;
            composerImpl2.end(false);
            composerImpl2.end(true);
            i8 = 6;
            companion3 = companion2;
            OffsetKt.Spacer(composerImpl2, SizeKt.m97height3ABfNKs(companion3, 6));
            composerImpl2.end(z);
            composerImpl2.startReplaceGroup(-237353860);
            DurationKt.m733ThemedProgressBarEfRbmQ0(d.doubleValue(), null, 0.0f, 0L, composerImpl, (i5 >> 3) & 14);
            composerImpl2.end(z);
            composerImpl2.startReplaceGroup(-237351824);
            if (str2 != null) {
            }
            companion4 = companion3;
            composerImpl.end(false);
            composerImpl.end(true);
            modifier2 = companion4;
            str6 = str5;
            function03 = function04;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        str4 = str3;
        i4 = i2 & 32;
        if (i4 == 0) {
        }
        function02 = function0;
        i5 = i9;
        if ((i5 & 74899) == 74898) {
        }
        companion = Modifier.Companion.$$INSTANCE;
        if (i10 != 0) {
        }
        if (i4 != 0) {
        }
        theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
        Modifier m91paddingVpY3zN422 = OffsetKt.m91paddingVpY3zN4(SizeKt.FillWholeMaxWidth, 16, 10);
        ColumnMeasurePolicy columnMeasurePolicy22 = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl, 0);
        i6 = composerImpl.compoundKeyHash;
        PersistentCompositionLocalMap currentCompositionLocalScope32 = composerImpl.currentCompositionLocalScope();
        Modifier materializeModifier32 = Actual_jvmKt.materializeModifier(composerImpl, m91paddingVpY3zN422);
        ComposeUiNode.Companion.getClass();
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$122 = ComposeUiNode.Companion.Constructor;
        composerImpl.startReusableNode();
        if (composerImpl.inserting) {
        }
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$152 = ComposeUiNode.Companion.SetMeasurePolicy;
        AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy22, composeUiNode$Companion$SetModifier$152);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1222 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope32, composeUiNode$Companion$SetModifier$1222);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1322 = ComposeUiNode.Companion.SetCompositeKeyHash;
        if (!composerImpl.inserting) {
        }
        Scale$$ExternalSyntheticOutline0.m(i6, composerImpl, i6, composeUiNode$Companion$SetModifier$1322);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1422 = ComposeUiNode.Companion.SetModifier;
        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier32, composeUiNode$Companion$SetModifier$1422);
        composerImpl.startReplaceGroup(-237384422);
        if (str == null) {
        }
        RowMeasurePolicy rowMeasurePolicy22 = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
        i7 = composerImpl.compoundKeyHash;
        PersistentCompositionLocalMap currentCompositionLocalScope222 = composerImpl.currentCompositionLocalScope();
        Modifier materializeModifier222 = Actual_jvmKt.materializeModifier(composerImpl, companion);
        composerImpl.startReusableNode();
        if (composerImpl.inserting) {
        }
        AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy22, composeUiNode$Companion$SetModifier$152);
        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope222, composeUiNode$Companion$SetModifier$1222);
        if (!composerImpl.inserting) {
        }
        Scale$$ExternalSyntheticOutline0.m(i7, composerImpl, i7, composeUiNode$Companion$SetModifier$1322);
        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier222, composeUiNode$Companion$SetModifier$1422);
        RowScopeInstance rowScopeInstance22 = RowScopeInstance.INSTANCE;
        composerImpl.startReplaceGroup(853362068);
        composerImpl.end(false);
        if (str == null) {
        }
        TextKt.m227Text4IGK_g(str7, rowScopeInstance22.weight(companion, 1.0f, true), theme.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(13, FontWeight.SemiBold, false, composerImpl, 4), composerImpl, 0, 3120, 55288);
        composerImpl.startReplaceGroup(853374039);
        if (str5 != null) {
        }
        theme2 = theme;
        companion2 = companion;
        composerImpl2 = composerImpl;
        z = false;
        composerImpl2.end(false);
        composerImpl2.end(true);
        i8 = 6;
        companion3 = companion2;
        OffsetKt.Spacer(composerImpl2, SizeKt.m97height3ABfNKs(companion3, 6));
        composerImpl2.end(z);
        composerImpl2.startReplaceGroup(-237353860);
        DurationKt.m733ThemedProgressBarEfRbmQ0(d.doubleValue(), null, 0.0f, 0L, composerImpl, (i5 >> 3) & 14);
        composerImpl2.end(z);
        composerImpl2.startReplaceGroup(-237351824);
        if (str2 != null) {
        }
        companion4 = companion3;
        composerImpl.end(false);
        composerImpl.end(true);
        modifier2 = companion4;
        str6 = str5;
        function03 = function04;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SectionFooterText(String text, Modifier modifier, ComposerImpl composerImpl, int i, int i2) {
        int i3;
        Modifier modifier2;
        Modifier modifier3;
        RecomposeScopeImpl endRestartGroup;
        Intrinsics.checkNotNullParameter(text, "text");
        composerImpl.startRestartGroup(693023301);
        if ((i & 6) == 0) {
            i3 = i | (composerImpl.changed(text) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= composerImpl.changed(modifier2) ? 32 : 16;
            if ((i3 & 19) == 18 || !composerImpl.getSkipping()) {
                Modifier modifier4 = i4 == 0 ? Modifier.Companion.$$INSTANCE : modifier2;
                float f = 16;
                TextKt.m227Text4IGK_g(text, OffsetKt.m93paddingqDBjuR0(modifier4, f, 7, f, 2), ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(Double.valueOf(12.5d), null, false, composerImpl, 6), composerImpl, i3 & 14, 0, 65528);
                modifier3 = modifier4;
            } else {
                composerImpl.skipToGroupEnd();
                modifier3 = modifier2;
            }
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.block = new ListsKt$$ExternalSyntheticLambda8(text, modifier3, i, i2, 0);
                return;
            }
            return;
        }
        modifier2 = modifier;
        if ((i3 & 19) == 18) {
        }
        if (i4 == 0) {
        }
        float f2 = 16;
        TextKt.m227Text4IGK_g(text, OffsetKt.m93paddingqDBjuR0(modifier4, f2, 7, f2, 2), ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(Double.valueOf(12.5d), null, false, composerImpl, 6), composerImpl, i3 & 14, 0, 65528);
        modifier3 = modifier4;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SectionHeaderText(String text, Modifier modifier, ComposerImpl composerImpl, int i, int i2) {
        int i3;
        Modifier modifier2;
        Modifier modifier3;
        RecomposeScopeImpl endRestartGroup;
        Intrinsics.checkNotNullParameter(text, "text");
        composerImpl.startRestartGroup(460194067);
        if ((i & 6) == 0) {
            i3 = i | (composerImpl.changed(text) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= composerImpl.changed(modifier2) ? 32 : 16;
            if ((i3 & 19) == 18 || !composerImpl.getSkipping()) {
                if (i4 != 0) {
                    modifier2 = Modifier.Companion.$$INSTANCE;
                }
                String upperCase = text.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                float f = 16;
                TextKt.m227Text4IGK_g(upperCase, OffsetKt.m93paddingqDBjuR0(modifier2, f, 6, f, 7), ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(Double.valueOf(12.5d), null, false, composerImpl, 6), composerImpl, 0, 0, 65528);
                modifier3 = modifier2;
            } else {
                composerImpl.skipToGroupEnd();
                modifier3 = modifier2;
            }
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.block = new ListsKt$$ExternalSyntheticLambda8(text, modifier3, i, i2, 1);
                return;
            }
            return;
        }
        modifier2 = modifier;
        if ((i3 & 19) == 18) {
        }
        if (i4 != 0) {
        }
        String upperCase2 = text.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        float f2 = 16;
        TextKt.m227Text4IGK_g(upperCase2, OffsetKt.m93paddingqDBjuR0(modifier2, f2, 6, f2, 7), ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ImageLoaders.system(Double.valueOf(12.5d), null, false, composerImpl, 6), composerImpl, 0, 0, 65528);
        modifier3 = modifier2;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* renamed from: SeparatedColumn-BazWgJc, reason: not valid java name */
    public static final void m693SeparatedColumnBazWgJc(Modifier modifier, long j, float f, Function2 function2, ComposerImpl composerImpl, int i) {
        int i2;
        float f2;
        composerImpl.startRestartGroup(2049103876);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(j) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if ((i & 3072) == 0) {
            i3 |= composerImpl.changedInstance(function2) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            f2 = f;
        } else {
            float f3 = 16;
            composerImpl.startReplaceGroup(872422622);
            Object rememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
            if (rememberedValue == neverEqualPolicy) {
                rememberedValue = AnchoredGroupPath.mutableStateOf(new int[0], NeverEqualPolicy.INSTANCE$3);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            MutableState mutableState = (MutableState) rememberedValue;
            composerImpl.end(false);
            composerImpl.startReplaceGroup(872426854);
            boolean z = ((i3 & 112) == 32) | ((i3 & 896) == 256);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (z || rememberedValue2 == neverEqualPolicy) {
                rememberedValue2 = new ListsKt$$ExternalSyntheticLambda10(f3, j, mutableState);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            composerImpl.end(false);
            Modifier drawWithContent = ClipKt.drawWithContent(modifier, (Function1) rememberedValue2);
            composerImpl.startReplaceGroup(872437598);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (rememberedValue3 == neverEqualPolicy) {
                rememberedValue3 = new SliderKt$SliderImpl$2$1(1, mutableState);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) rememberedValue3;
            composerImpl.end(false);
            int i4 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, drawWithContent);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            int i5 = (((((i3 >> 9) & 14) | 384) << 6) & 896) | 6;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, measurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i4))) {
                Scale$$ExternalSyntheticOutline0.m(i4, composerImpl, i4, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            function2.invoke(composerImpl, Integer.valueOf((i5 >> 6) & 14));
            composerImpl.end(true);
            f2 = f3;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new ListsKt$$ExternalSyntheticLambda11(modifier, j, f2, function2, i);
        }
    }

    public static final void SliderRow(final String str, final double d, final Function1 onValueChange, final ClosedDoubleRange closedDoubleRange, Modifier modifier, final double d2, boolean z, final Function1 function1, Function0 function0, ComposerImpl composerImpl, final int i) {
        int i2;
        final boolean z2;
        final Function0 function02;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        composerImpl.startRestartGroup(-971224848);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(d) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changedInstance(onValueChange) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changed(closedDoubleRange) ? 2048 : 1024;
        }
        int i3 = i2 | 24576;
        if ((196608 & i) == 0) {
            i3 |= composerImpl.changed(d2) ? 131072 : 65536;
        }
        int i4 = i3 | 1572864;
        if ((12582912 & i) == 0) {
            i4 |= composerImpl.changedInstance(function1) ? 8388608 : 4194304;
        }
        int i5 = i4 | 100663296;
        if ((38347923 & i5) == 38347922 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            modifier2 = modifier;
            z2 = z;
            function02 = function0;
        } else {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            float f = 16;
            ComponentsKt.LabeledSlider(str, d, onValueChange, closedDoubleRange, OffsetKt.m93paddingqDBjuR0(companion, f, 10, f, 2), d2, true, function1, null, composerImpl, i5 & 268378110, 0);
            z2 = true;
            function02 = null;
            modifier2 = companion;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.common.ListsKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    String str2 = str;
                    ClosedDoubleRange closedDoubleRange2 = closedDoubleRange;
                    Function1 function12 = function1;
                    Function0 function03 = function02;
                    ListsKt.SliderRow(str2, d, onValueChange, closedDoubleRange2, modifier2, d2, z2, function12, function03, (ComposerImpl) obj, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x024c  */
    /* renamed from: TextFieldRow-alLd7nY, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m694TextFieldRowalLd7nY(final String str, final String str2, final Function1 onValueChange, Modifier modifier, final String str3, float f, boolean z, int i, int i2, final boolean z2, int i3, int i4, boolean z3, int i5, Function0 function0, ComposerImpl composerImpl, final int i6, final int i7, final int i8) {
        int i9;
        int i10;
        final int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        Modifier.Companion companion;
        int i18;
        int i19;
        boolean z4;
        int i20;
        int i21;
        int i22;
        float f2;
        Modifier modifier2;
        int i23;
        int i24;
        int i25;
        Function0 function02;
        boolean z5;
        int i26;
        ComposerImpl composerImpl2;
        Modifier modifier3;
        Modifier.Companion companion2;
        RowScopeInstance rowScopeInstance;
        boolean z6;
        final float f3;
        final boolean z7;
        final int i27;
        final int i28;
        final int i29;
        final boolean z8;
        final int i30;
        final Function0 function03;
        final Modifier modifier4;
        RecomposeScopeImpl endRestartGroup;
        int i31;
        int i32;
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        composerImpl.startRestartGroup(738290441);
        if ((i6 & 6) == 0) {
            i9 = (composerImpl.changed(str) ? 4 : 2) | i6;
        } else {
            i9 = i6;
        }
        if ((i6 & 48) == 0) {
            i9 |= composerImpl.changed(str2) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i9 |= composerImpl.changedInstance(onValueChange) ? 256 : 128;
        }
        int i33 = i9 | 3072;
        if ((i6 & 24576) == 0) {
            i33 |= composerImpl.changed(str3) ? 16384 : 8192;
        }
        int i34 = 196608 | i33;
        int i35 = i8 & 64;
        if (i35 != 0) {
            i34 = 1769472 | i33;
        } else if ((1572864 & i6) == 0) {
            i34 |= composerImpl.changed(z) ? 1048576 : 524288;
            i10 = i8 & 128;
            if (i10 == 0) {
                i34 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                i34 |= composerImpl.changed(i) ? 8388608 : 4194304;
            }
            if ((i6 & 100663296) != 0) {
                if ((i8 & 256) == 0) {
                    i11 = i2;
                    if (composerImpl.changed(i11)) {
                        i32 = 67108864;
                        i34 |= i32;
                    }
                } else {
                    i11 = i2;
                }
                i32 = 33554432;
                i34 |= i32;
            } else {
                i11 = i2;
            }
            if ((i6 & 805306368) == 0) {
                i34 |= composerImpl.changed(z2) ? 536870912 : 268435456;
            }
            i12 = i8 & 1024;
            if (i12 == 0) {
                i13 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                i13 = i7 | (composerImpl.changed(i3) ? 4 : 2);
            } else {
                i13 = i7;
            }
            i14 = i8 & 2048;
            if (i14 == 0) {
                i13 |= 48;
            } else if ((i7 & 48) == 0) {
                i13 |= composerImpl.changed(i4) ? 32 : 16;
            }
            int i36 = i13;
            i15 = i8 & 4096;
            if (i15 == 0) {
                i36 |= 384;
            } else if ((i7 & 384) == 0) {
                i36 |= composerImpl.changed(z3) ? 256 : 128;
                if ((i7 & 3072) == 0) {
                    if ((i8 & 8192) == 0 && composerImpl.changed(i5)) {
                        i31 = 2048;
                        i36 |= i31;
                    }
                    i31 = 1024;
                    i36 |= i31;
                }
                i16 = i36 | 24576;
                if ((i34 & 306783379) != 306783378 && (i16 & 9363) == 9362 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                    modifier4 = modifier;
                    f3 = f;
                    z7 = z;
                    i27 = i;
                    i28 = i3;
                    i29 = i4;
                    z8 = z3;
                    i30 = i5;
                    function03 = function0;
                } else {
                    composerImpl.startDefaults();
                    i17 = i6 & 1;
                    companion = Modifier.Companion.$$INSTANCE;
                    if (i17 != 0 || composerImpl.getDefaultsInvalid()) {
                        float f4 = 104;
                        boolean z9 = i35 != 0 ? true : z;
                        int i37 = i10 != 0 ? 1 : i;
                        if ((i8 & 256) != 0) {
                            i11 = z9 ? 1 : 6;
                            i34 &= -234881025;
                        }
                        int i38 = i12 != 0 ? 1 : i3;
                        int i39 = i14 != 0 ? 3 : i4;
                        boolean z10 = i15 != 0 ? true : z3;
                        if ((i8 & 8192) != 0) {
                            i18 = z9 ? 6 : 1;
                            i16 &= -7169;
                        } else {
                            i18 = i5;
                        }
                        i19 = i16;
                        z4 = z10;
                        i20 = i37;
                        i21 = i39;
                        i22 = i34;
                        f2 = f4;
                        modifier2 = companion;
                        i23 = i11;
                        i24 = i38;
                        i25 = i18;
                        function02 = null;
                        z5 = z9;
                    } else {
                        composerImpl.skipToGroupEnd();
                        if ((i8 & 256) != 0) {
                            i34 &= -234881025;
                        }
                        if ((i8 & 8192) != 0) {
                            i16 &= -7169;
                        }
                        modifier2 = modifier;
                        f2 = f;
                        z5 = z;
                        i20 = i;
                        i24 = i3;
                        i21 = i4;
                        z4 = z3;
                        i25 = i5;
                        function02 = function0;
                        i19 = i16;
                        i22 = i34;
                        i23 = i11;
                    }
                    composerImpl.endDefaults();
                    Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                    Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(SizeKt.m99heightInVpY3zN4$default(modifier2.then(SizeKt.FillWholeMaxWidth), 44, 0.0f, 2), 16, 10);
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, z5 ? Alignment.Companion.CenterVertically : Alignment.Companion.Top, composerImpl, 0);
                    i26 = composerImpl.compoundKeyHash;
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
                    if (!composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i26))) {
                        Scale$$ExternalSyntheticOutline0.m(i26, composerImpl, i26, composeUiNode$Companion$SetModifier$1);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    composerImpl.startReplaceGroup(2014130029);
                    if (str != null) {
                        companion2 = companion;
                        rowScopeInstance = rowScopeInstance2;
                        modifier3 = modifier2;
                        TextKt.m227Text4IGK_g(str, SizeKt.m107width3ABfNKs(f2), theme.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(15, null, false, composerImpl, 6), composerImpl, i22 & 14, 3120, 55288);
                        composerImpl2 = composerImpl;
                        OffsetKt.Spacer(composerImpl2, SizeKt.m107width3ABfNKs(8));
                        z6 = false;
                    } else {
                        composerImpl2 = composerImpl;
                        modifier3 = modifier2;
                        companion2 = companion;
                        rowScopeInstance = rowScopeInstance2;
                        z6 = false;
                    }
                    composerImpl2.end(z6);
                    int i40 = i22 >> 6;
                    DurationKt.m736ThemedTextFieldO6l1KIo(str2, onValueChange, rowScopeInstance.weight(companion2, 1.0f, true), str3, z5, i20, i23, z2, 0, ImageLoaders.system(15, null, z6, composerImpl2, 6), i24, i21, z4, i25, function02, null, composerImpl, ((i22 >> 3) & 7294) | (57344 & i40) | (458752 & i40) | (3670016 & i40) | (i40 & 29360128), i19 & 65534, 33024);
                    composerImpl.end(true);
                    f3 = f2;
                    z7 = z5;
                    i27 = i20;
                    i11 = i23;
                    i28 = i24;
                    i29 = i21;
                    z8 = z4;
                    i30 = i25;
                    function03 = function02;
                    modifier4 = modifier3;
                }
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.common.ListsKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i6 | 1);
                            int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(i7);
                            String str4 = str2;
                            Function0 function04 = function03;
                            int i41 = i8;
                            ListsKt.m694TextFieldRowalLd7nY(str, str4, onValueChange, modifier4, str3, f3, z7, i27, i11, z2, i28, i29, z8, i30, function04, (ComposerImpl) obj, updateChangedFlags, updateChangedFlags2, i41);
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            if ((i7 & 3072) == 0) {
            }
            i16 = i36 | 24576;
            if ((i34 & 306783379) != 306783378) {
            }
            composerImpl.startDefaults();
            i17 = i6 & 1;
            companion = Modifier.Companion.$$INSTANCE;
            if (i17 != 0) {
            }
            float f42 = 104;
            if (i35 != 0) {
            }
            if (i10 != 0) {
            }
            if ((i8 & 256) != 0) {
            }
            if (i12 != 0) {
            }
            if (i14 != 0) {
            }
            if (i15 != 0) {
            }
            if ((i8 & 8192) != 0) {
            }
            i19 = i16;
            z4 = z10;
            i20 = i37;
            i21 = i39;
            i22 = i34;
            f2 = f42;
            modifier2 = companion;
            i23 = i11;
            i24 = i38;
            i25 = i18;
            function02 = null;
            z5 = z9;
            composerImpl.endDefaults();
            Theme theme2 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            Modifier m91paddingVpY3zN42 = OffsetKt.m91paddingVpY3zN4(SizeKt.m99heightInVpY3zN4$default(modifier2.then(SizeKt.FillWholeMaxWidth), 44, 0.0f, 2), 16, 10);
            RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.Start, z5 ? Alignment.Companion.CenterVertically : Alignment.Companion.Top, composerImpl, 0);
            i26 = composerImpl.compoundKeyHash;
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
            Scale$$ExternalSyntheticOutline0.m(i26, composerImpl, i26, composeUiNode$Companion$SetModifier$12);
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, ComposeUiNode.Companion.SetModifier);
            RowScopeInstance rowScopeInstance22 = RowScopeInstance.INSTANCE;
            composerImpl.startReplaceGroup(2014130029);
            if (str != null) {
            }
            composerImpl2.end(z6);
            int i402 = i22 >> 6;
            DurationKt.m736ThemedTextFieldO6l1KIo(str2, onValueChange, rowScopeInstance.weight(companion2, 1.0f, true), str3, z5, i20, i23, z2, 0, ImageLoaders.system(15, null, z6, composerImpl2, 6), i24, i21, z4, i25, function02, null, composerImpl, ((i22 >> 3) & 7294) | (57344 & i402) | (458752 & i402) | (3670016 & i402) | (i402 & 29360128), i19 & 65534, 33024);
            composerImpl.end(true);
            f3 = f2;
            z7 = z5;
            i27 = i20;
            i11 = i23;
            i28 = i24;
            i29 = i21;
            z8 = z4;
            i30 = i25;
            function03 = function02;
            modifier4 = modifier3;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        i10 = i8 & 128;
        if (i10 == 0) {
        }
        if ((i6 & 100663296) != 0) {
        }
        if ((i6 & 805306368) == 0) {
        }
        i12 = i8 & 1024;
        if (i12 == 0) {
        }
        i14 = i8 & 2048;
        if (i14 == 0) {
        }
        int i362 = i13;
        i15 = i8 & 4096;
        if (i15 == 0) {
        }
        if ((i7 & 3072) == 0) {
        }
        i16 = i362 | 24576;
        if ((i34 & 306783379) != 306783378) {
        }
        composerImpl.startDefaults();
        i17 = i6 & 1;
        companion = Modifier.Companion.$$INSTANCE;
        if (i17 != 0) {
        }
        float f422 = 104;
        if (i35 != 0) {
        }
        if (i10 != 0) {
        }
        if ((i8 & 256) != 0) {
        }
        if (i12 != 0) {
        }
        if (i14 != 0) {
        }
        if (i15 != 0) {
        }
        if ((i8 & 8192) != 0) {
        }
        i19 = i16;
        z4 = z10;
        i20 = i37;
        i21 = i39;
        i22 = i34;
        f2 = f422;
        modifier2 = companion;
        i23 = i11;
        i24 = i38;
        i25 = i18;
        function02 = null;
        z5 = z9;
        composerImpl.endDefaults();
        Theme theme22 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
        Modifier m91paddingVpY3zN422 = OffsetKt.m91paddingVpY3zN4(SizeKt.m99heightInVpY3zN4$default(modifier2.then(SizeKt.FillWholeMaxWidth), 44, 0.0f, 2), 16, 10);
        RowMeasurePolicy rowMeasurePolicy22 = RowKt.rowMeasurePolicy(Arrangement.Start, z5 ? Alignment.Companion.CenterVertically : Alignment.Companion.Top, composerImpl, 0);
        i26 = composerImpl.compoundKeyHash;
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
        Scale$$ExternalSyntheticOutline0.m(i26, composerImpl, i26, composeUiNode$Companion$SetModifier$122);
        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier22, ComposeUiNode.Companion.SetModifier);
        RowScopeInstance rowScopeInstance222 = RowScopeInstance.INSTANCE;
        composerImpl.startReplaceGroup(2014130029);
        if (str != null) {
        }
        composerImpl2.end(z6);
        int i4022 = i22 >> 6;
        DurationKt.m736ThemedTextFieldO6l1KIo(str2, onValueChange, rowScopeInstance.weight(companion2, 1.0f, true), str3, z5, i20, i23, z2, 0, ImageLoaders.system(15, null, z6, composerImpl2, 6), i24, i21, z4, i25, function02, null, composerImpl, ((i22 >> 3) & 7294) | (57344 & i4022) | (458752 & i4022) | (3670016 & i4022) | (i4022 & 29360128), i19 & 65534, 33024);
        composerImpl.end(true);
        f3 = f2;
        z7 = z5;
        i27 = i20;
        i11 = i23;
        i28 = i24;
        i29 = i21;
        z8 = z4;
        i30 = i25;
        function03 = function02;
        modifier4 = modifier3;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ThemedList(Modifier modifier, LazyListState lazyListState, PaddingValues paddingValues, boolean z, Arrangement.Vertical vertical, Function1 content, ComposerImpl composerImpl, int i, int i2) {
        Modifier modifier2;
        int i3;
        LazyListState lazyListState2;
        PaddingValues paddingValues2;
        int i4;
        boolean z2;
        int i5;
        LazyListState lazyListState3;
        Modifier modifier3;
        LazyListState lazyListState4;
        PaddingValues paddingValues3;
        Arrangement.Vertical vertical2;
        LazyListState lazyListState5;
        boolean z3;
        Arrangement.Vertical vertical3;
        PaddingValues paddingValues4;
        RecomposeScopeImpl endRestartGroup;
        int i6;
        Intrinsics.checkNotNullParameter(content, "content");
        composerImpl.startRestartGroup(964142797);
        int i7 = i2 & 1;
        if (i7 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerImpl.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                lazyListState2 = lazyListState;
                if (composerImpl.changed(lazyListState2)) {
                    i6 = 32;
                    i3 |= i6;
                }
            } else {
                lazyListState2 = lazyListState;
            }
            i6 = 16;
            i3 |= i6;
        } else {
            lazyListState2 = lazyListState;
        }
        int i8 = i2 & 4;
        if (i8 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            paddingValues2 = paddingValues;
            i3 |= composerImpl.changed(paddingValues2) ? 256 : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                z2 = z;
                i3 |= composerImpl.changed(z2) ? 2048 : 1024;
                i5 = i3 | 24576;
                if ((196608 & i) == 0) {
                    i5 |= composerImpl.changedInstance(content) ? 131072 : 65536;
                }
                if ((74899 & i5) == 74898 || !composerImpl.getSkipping()) {
                    composerImpl.startDefaults();
                    if ((i & 1) != 0 || composerImpl.getDefaultsInvalid()) {
                        Modifier modifier4 = i7 != 0 ? Modifier.Companion.$$INSTANCE : modifier2;
                        if ((i2 & 2) != 0) {
                            lazyListState3 = LazyListStateKt.rememberLazyListState(composerImpl);
                            i5 &= -113;
                        } else {
                            lazyListState3 = lazyListState2;
                        }
                        PaddingValues m86PaddingValuesa9UjIt4$default = i8 != 0 ? OffsetKt.m86PaddingValuesa9UjIt4$default(8, 24, 5) : paddingValues2;
                        if (i4 != 0) {
                            z2 = true;
                        }
                        modifier3 = modifier4;
                        lazyListState4 = lazyListState3;
                        paddingValues3 = m86PaddingValuesa9UjIt4$default;
                        vertical2 = Arrangement.Top;
                    } else {
                        composerImpl.skipToGroupEnd();
                        if ((i2 & 2) != 0) {
                            i5 &= -113;
                        }
                        vertical2 = vertical;
                        modifier3 = modifier2;
                        lazyListState4 = lazyListState2;
                        paddingValues3 = paddingValues2;
                    }
                    boolean z4 = z2;
                    composerImpl.endDefaults();
                    Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                    composerImpl.startReplaceGroup(454940765);
                    float f = z4 ? ((Dp) composerImpl.consume(SonoraThemeKt.LocalMiniPlayerClearance)).value : 0;
                    composerImpl.end(false);
                    LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
                    IntSizeKt.LazyColumn(ImageKt.m34backgroundbw27NRU(modifier3.then(SizeKt.FillWholeMaxSize), theme.background, ColorKt.RectangleShape), lazyListState4, new PaddingValuesImpl(OffsetKt.calculateStartPadding(paddingValues3, layoutDirection), paddingValues3.mo85calculateTopPaddingD9Ej5fM(), OffsetKt.calculateEndPadding(paddingValues3, layoutDirection), paddingValues3.mo82calculateBottomPaddingD9Ej5fM() + f), false, vertical2, null, null, false, content, composerImpl, (57456 & i5) | ((i5 << 9) & 234881024));
                    modifier2 = modifier3;
                    lazyListState5 = lazyListState4;
                    z3 = z4;
                    vertical3 = vertical2;
                    paddingValues4 = paddingValues3;
                } else {
                    composerImpl.skipToGroupEnd();
                    lazyListState5 = lazyListState2;
                    paddingValues4 = paddingValues2;
                    z3 = z2;
                    vertical3 = vertical;
                }
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.block = new ListsKt$$ExternalSyntheticLambda1(modifier2, lazyListState5, paddingValues4, z3, vertical3, content, i, i2);
                    return;
                }
                return;
            }
            z2 = z;
            i5 = i3 | 24576;
            if ((196608 & i) == 0) {
            }
            if ((74899 & i5) == 74898) {
            }
            composerImpl.startDefaults();
            if ((i & 1) != 0) {
            }
            if (i7 != 0) {
            }
            if ((i2 & 2) != 0) {
            }
            if (i8 != 0) {
            }
            if (i4 != 0) {
            }
            modifier3 = modifier4;
            lazyListState4 = lazyListState3;
            paddingValues3 = m86PaddingValuesa9UjIt4$default;
            vertical2 = Arrangement.Top;
            boolean z42 = z2;
            composerImpl.endDefaults();
            Theme theme2 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            composerImpl.startReplaceGroup(454940765);
            if (z42) {
            }
            composerImpl.end(false);
            LayoutDirection layoutDirection2 = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
            IntSizeKt.LazyColumn(ImageKt.m34backgroundbw27NRU(modifier3.then(SizeKt.FillWholeMaxSize), theme2.background, ColorKt.RectangleShape), lazyListState4, new PaddingValuesImpl(OffsetKt.calculateStartPadding(paddingValues3, layoutDirection2), paddingValues3.mo85calculateTopPaddingD9Ej5fM(), OffsetKt.calculateEndPadding(paddingValues3, layoutDirection2), paddingValues3.mo82calculateBottomPaddingD9Ej5fM() + f), false, vertical2, null, null, false, content, composerImpl, (57456 & i5) | ((i5 << 9) & 234881024));
            modifier2 = modifier3;
            lazyListState5 = lazyListState4;
            z3 = z42;
            vertical3 = vertical2;
            paddingValues4 = paddingValues3;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        paddingValues2 = paddingValues;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        z2 = z;
        i5 = i3 | 24576;
        if ((196608 & i) == 0) {
        }
        if ((74899 & i5) == 74898) {
        }
        composerImpl.startDefaults();
        if ((i & 1) != 0) {
        }
        if (i7 != 0) {
        }
        if ((i2 & 2) != 0) {
        }
        if (i8 != 0) {
        }
        if (i4 != 0) {
        }
        modifier3 = modifier4;
        lazyListState4 = lazyListState3;
        paddingValues3 = m86PaddingValuesa9UjIt4$default;
        vertical2 = Arrangement.Top;
        boolean z422 = z2;
        composerImpl.endDefaults();
        Theme theme22 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
        composerImpl.startReplaceGroup(454940765);
        if (z422) {
        }
        composerImpl.end(false);
        LayoutDirection layoutDirection22 = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
        IntSizeKt.LazyColumn(ImageKt.m34backgroundbw27NRU(modifier3.then(SizeKt.FillWholeMaxSize), theme22.background, ColorKt.RectangleShape), lazyListState4, new PaddingValuesImpl(OffsetKt.calculateStartPadding(paddingValues3, layoutDirection22), paddingValues3.mo85calculateTopPaddingD9Ej5fM(), OffsetKt.calculateEndPadding(paddingValues3, layoutDirection22), paddingValues3.mo82calculateBottomPaddingD9Ej5fM() + f), false, vertical2, null, null, false, content, composerImpl, (57456 & i5) | ((i5 << 9) & 234881024));
        modifier2 = modifier3;
        lazyListState5 = lazyListState4;
        z3 = z422;
        vertical3 = vertical2;
        paddingValues4 = paddingValues3;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ThemedRow(Modifier modifier, boolean z, Function0 function0, Function0 function02, Function1 function1, BiasAlignment.Vertical vertical, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i, int i2) {
        int i3;
        int i4;
        Function0 function03;
        int i5;
        Function0 function04;
        int i6;
        Function1 function12;
        int i7;
        BiasAlignment.Vertical vertical2;
        Modifier modifier2;
        boolean z2;
        Function0 function05;
        Function1 function13;
        Function0 function06;
        RecomposeScopeImpl endRestartGroup;
        composerImpl.startRestartGroup(117804187);
        int i8 = i2 & 1;
        if (i8 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerImpl.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerImpl.changed(z) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                function03 = function0;
                i3 |= composerImpl.changedInstance(function03) ? 256 : 128;
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else if ((i & 3072) == 0) {
                    function04 = function02;
                    i3 |= composerImpl.changedInstance(function04) ? 2048 : 1024;
                    i6 = i2 & 16;
                    if (i6 == 0) {
                        i3 |= 24576;
                    } else if ((i & 24576) == 0) {
                        function12 = function1;
                        i3 |= composerImpl.changedInstance(function12) ? 16384 : 8192;
                        i7 = i2 & 32;
                        if (i7 != 0) {
                            i3 |= 196608;
                        } else if ((196608 & i) == 0) {
                            vertical2 = vertical;
                            i3 |= composerImpl.changed(vertical2) ? 131072 : 65536;
                            if ((i & 1572864) == 0) {
                                i3 |= composerImpl.changedInstance(composableLambdaImpl) ? 1048576 : 524288;
                            }
                            if ((i3 & 599187) == 599186 || !composerImpl.getSkipping()) {
                                modifier2 = i8 == 0 ? Modifier.Companion.$$INSTANCE : modifier;
                                z2 = i9 == 0 ? true : z;
                                Function0 function07 = i4 == 0 ? null : function03;
                                Function0 function08 = i5 == 0 ? null : function04;
                                Function1 function14 = i6 == 0 ? function12 : null;
                                if (i7 != 0) {
                                    vertical2 = Alignment.Companion.CenterVertically;
                                }
                                CloseableKt.PressableBox(modifier2.then(SizeKt.FillWholeMaxWidth), z2, function07, function08, function14, null, ThreadMap_jvmKt.rememberComposableLambda(1127867779, new ListsKt$ThemedRow$1(vertical2, 0, composableLambdaImpl), composerImpl), composerImpl, (i3 & 112) | 1572864 | (i3 & 896) | (i3 & 7168) | (i3 & 57344), 32);
                                vertical2 = vertical2;
                                function05 = function07;
                                function13 = function14;
                                function06 = function08;
                            } else {
                                composerImpl.skipToGroupEnd();
                                modifier2 = modifier;
                                z2 = z;
                                function05 = function03;
                                function06 = function04;
                                function13 = function12;
                            }
                            endRestartGroup = composerImpl.endRestartGroup();
                            if (endRestartGroup == null) {
                                endRestartGroup.block = new MenusKt$$ExternalSyntheticLambda10(modifier2, z2, function05, function06, function13, vertical2, composableLambdaImpl, i, i2, 2);
                                return;
                            }
                            return;
                        }
                        vertical2 = vertical;
                        if ((i & 1572864) == 0) {
                        }
                        if ((i3 & 599187) == 599186) {
                        }
                        if (i8 == 0) {
                        }
                        if (i9 == 0) {
                        }
                        if (i4 == 0) {
                        }
                        if (i5 == 0) {
                        }
                        if (i6 == 0) {
                        }
                        if (i7 != 0) {
                        }
                        CloseableKt.PressableBox(modifier2.then(SizeKt.FillWholeMaxWidth), z2, function07, function08, function14, null, ThreadMap_jvmKt.rememberComposableLambda(1127867779, new ListsKt$ThemedRow$1(vertical2, 0, composableLambdaImpl), composerImpl), composerImpl, (i3 & 112) | 1572864 | (i3 & 896) | (i3 & 7168) | (i3 & 57344), 32);
                        vertical2 = vertical2;
                        function05 = function07;
                        function13 = function14;
                        function06 = function08;
                        endRestartGroup = composerImpl.endRestartGroup();
                        if (endRestartGroup == null) {
                        }
                    }
                    function12 = function1;
                    i7 = i2 & 32;
                    if (i7 != 0) {
                    }
                    vertical2 = vertical;
                    if ((i & 1572864) == 0) {
                    }
                    if ((i3 & 599187) == 599186) {
                    }
                    if (i8 == 0) {
                    }
                    if (i9 == 0) {
                    }
                    if (i4 == 0) {
                    }
                    if (i5 == 0) {
                    }
                    if (i6 == 0) {
                    }
                    if (i7 != 0) {
                    }
                    CloseableKt.PressableBox(modifier2.then(SizeKt.FillWholeMaxWidth), z2, function07, function08, function14, null, ThreadMap_jvmKt.rememberComposableLambda(1127867779, new ListsKt$ThemedRow$1(vertical2, 0, composableLambdaImpl), composerImpl), composerImpl, (i3 & 112) | 1572864 | (i3 & 896) | (i3 & 7168) | (i3 & 57344), 32);
                    vertical2 = vertical2;
                    function05 = function07;
                    function13 = function14;
                    function06 = function08;
                    endRestartGroup = composerImpl.endRestartGroup();
                    if (endRestartGroup == null) {
                    }
                }
                function04 = function02;
                i6 = i2 & 16;
                if (i6 == 0) {
                }
                function12 = function1;
                i7 = i2 & 32;
                if (i7 != 0) {
                }
                vertical2 = vertical;
                if ((i & 1572864) == 0) {
                }
                if ((i3 & 599187) == 599186) {
                }
                if (i8 == 0) {
                }
                if (i9 == 0) {
                }
                if (i4 == 0) {
                }
                if (i5 == 0) {
                }
                if (i6 == 0) {
                }
                if (i7 != 0) {
                }
                CloseableKt.PressableBox(modifier2.then(SizeKt.FillWholeMaxWidth), z2, function07, function08, function14, null, ThreadMap_jvmKt.rememberComposableLambda(1127867779, new ListsKt$ThemedRow$1(vertical2, 0, composableLambdaImpl), composerImpl), composerImpl, (i3 & 112) | 1572864 | (i3 & 896) | (i3 & 7168) | (i3 & 57344), 32);
                vertical2 = vertical2;
                function05 = function07;
                function13 = function14;
                function06 = function08;
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            function03 = function0;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            function04 = function02;
            i6 = i2 & 16;
            if (i6 == 0) {
            }
            function12 = function1;
            i7 = i2 & 32;
            if (i7 != 0) {
            }
            vertical2 = vertical;
            if ((i & 1572864) == 0) {
            }
            if ((i3 & 599187) == 599186) {
            }
            if (i8 == 0) {
            }
            if (i9 == 0) {
            }
            if (i4 == 0) {
            }
            if (i5 == 0) {
            }
            if (i6 == 0) {
            }
            if (i7 != 0) {
            }
            CloseableKt.PressableBox(modifier2.then(SizeKt.FillWholeMaxWidth), z2, function07, function08, function14, null, ThreadMap_jvmKt.rememberComposableLambda(1127867779, new ListsKt$ThemedRow$1(vertical2, 0, composableLambdaImpl), composerImpl), composerImpl, (i3 & 112) | 1572864 | (i3 & 896) | (i3 & 7168) | (i3 & 57344), 32);
            vertical2 = vertical2;
            function05 = function07;
            function13 = function14;
            function06 = function08;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        function03 = function0;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        function04 = function02;
        i6 = i2 & 16;
        if (i6 == 0) {
        }
        function12 = function1;
        i7 = i2 & 32;
        if (i7 != 0) {
        }
        vertical2 = vertical;
        if ((i & 1572864) == 0) {
        }
        if ((i3 & 599187) == 599186) {
        }
        if (i8 == 0) {
        }
        if (i9 == 0) {
        }
        if (i4 == 0) {
        }
        if (i5 == 0) {
        }
        if (i6 == 0) {
        }
        if (i7 != 0) {
        }
        CloseableKt.PressableBox(modifier2.then(SizeKt.FillWholeMaxWidth), z2, function07, function08, function14, null, ThreadMap_jvmKt.rememberComposableLambda(1127867779, new ListsKt$ThemedRow$1(vertical2, 0, composableLambdaImpl), composerImpl), composerImpl, (i3 & 112) | 1572864 | (i3 & 896) | (i3 & 7168) | (i3 & 57344), 32);
        vertical2 = vertical2;
        function05 = function07;
        function13 = function14;
        function06 = function08;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02e7  */
    /* renamed from: ThemedRow-Ri-oW2k, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m695ThemedRowRioW2k(final String title, Modifier modifier, String str, String str2, long j, long j2, String str3, long j3, boolean z, boolean z2, Function0 function0, Function0 function02, Function1 function1, Function2 function2, Function3 function3, ComposerImpl composerImpl, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        Function0 function03;
        Modifier modifier2;
        String str4;
        long j4;
        long j5;
        long j6;
        String str5;
        long j7;
        final long j8;
        long j9;
        Function3 function32;
        int i18;
        boolean z3;
        Function0 function04;
        Function1 function12;
        Function2 function22;
        String str6;
        long j10;
        String str7;
        boolean z4;
        Modifier modifier3;
        final long j11;
        final long j12;
        final String str8;
        final boolean z5;
        final Function0 function05;
        final Function1 function13;
        final Function2 function23;
        final boolean z6;
        final String str9;
        final String str10;
        final Modifier modifier4;
        RecomposeScopeImpl endRestartGroup;
        int i19;
        Intrinsics.checkNotNullParameter(title, "title");
        composerImpl.startRestartGroup(946447335);
        if ((i & 6) == 0) {
            i4 = (composerImpl.changed(title) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        int i20 = i3 & 2;
        if (i20 != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            i4 |= composerImpl.changed(modifier) ? 32 : 16;
            i5 = i3 & 4;
            if (i5 == 0) {
                i4 |= 384;
            } else if ((i & 384) == 0) {
                i4 |= composerImpl.changed(str) ? 256 : 128;
                i6 = i3 & 8;
                if (i6 != 0) {
                    i4 |= 3072;
                } else if ((i & 3072) == 0) {
                    i4 |= composerImpl.changed(str2) ? 2048 : 1024;
                    if ((i & 24576) == 0) {
                        i4 |= ((i3 & 16) == 0 && composerImpl.changed(j)) ? 16384 : 8192;
                    }
                    if ((i & 196608) != 0) {
                        if ((i3 & 32) == 0) {
                            i7 = i20;
                            if (composerImpl.changed(j2)) {
                                i19 = 131072;
                                i4 |= i19;
                            }
                        } else {
                            i7 = i20;
                        }
                        i19 = 65536;
                        i4 |= i19;
                    } else {
                        i7 = i20;
                    }
                    i8 = i3 & 64;
                    if (i8 == 0) {
                        i4 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        i4 |= composerImpl.changed(str3) ? 1048576 : 524288;
                    }
                    if ((i & 12582912) == 0) {
                        i4 |= ((i3 & 128) == 0 && composerImpl.changed(j3)) ? 8388608 : 4194304;
                    }
                    i9 = i3 & 256;
                    if (i9 == 0) {
                        i4 |= 100663296;
                    } else if ((100663296 & i) == 0) {
                        i4 |= composerImpl.changed(z) ? 67108864 : 33554432;
                        i10 = i3 & 512;
                        if (i10 != 0) {
                            i4 |= 805306368;
                        } else if ((805306368 & i) == 0) {
                            i4 |= composerImpl.changed(z2) ? 536870912 : 268435456;
                            i11 = i3 & 1024;
                            if (i11 == 0) {
                                i13 = i2 | 6;
                            } else if ((i2 & 6) == 0) {
                                i13 = i2 | (composerImpl.changedInstance(function0) ? 4 : 2);
                            } else {
                                i12 = i2;
                                int i21 = i12 | 48;
                                i14 = i3 & 4096;
                                if (i14 != 0) {
                                    i15 = i12 | 432;
                                } else {
                                    if ((i2 & 384) == 0) {
                                        i21 |= composerImpl.changedInstance(function1) ? 256 : 128;
                                    }
                                    i15 = i21;
                                }
                                i16 = i3 & 8192;
                                if (i16 != 0) {
                                    i15 |= 3072;
                                } else if ((i2 & 3072) == 0) {
                                    i15 |= composerImpl.changedInstance(function2) ? 2048 : 1024;
                                    i17 = i3 & 16384;
                                    if (i17 == 0) {
                                        i15 |= 24576;
                                    } else if ((i2 & 24576) == 0) {
                                        i15 |= composerImpl.changedInstance(function3) ? 16384 : 8192;
                                        if ((i4 & 306783379) != 306783378 && (i15 & 9363) == 9362 && composerImpl.getSkipping()) {
                                            composerImpl.skipToGroupEnd();
                                            modifier4 = modifier;
                                            str10 = str;
                                            str9 = str2;
                                            j11 = j;
                                            j12 = j2;
                                            str8 = str3;
                                            j8 = j3;
                                            z6 = z;
                                            z5 = z2;
                                            function05 = function0;
                                            function03 = function02;
                                            function13 = function1;
                                            function23 = function2;
                                            function32 = function3;
                                        } else {
                                            composerImpl.startDefaults();
                                            if ((i & 1) != 0 || composerImpl.getDefaultsInvalid()) {
                                                Modifier modifier5 = i7 != 0 ? Modifier.Companion.$$INSTANCE : modifier;
                                                function03 = null;
                                                String str11 = i5 != 0 ? null : str;
                                                String str12 = i6 != 0 ? null : str2;
                                                if ((i3 & 16) != 0) {
                                                    modifier2 = modifier5;
                                                    str4 = str12;
                                                    j4 = ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).accent;
                                                    i4 &= -57345;
                                                } else {
                                                    modifier2 = modifier5;
                                                    str4 = str12;
                                                    j4 = j;
                                                }
                                                if ((i3 & 32) != 0) {
                                                    j5 = j4;
                                                    j6 = ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).textPrimary;
                                                    i4 &= -458753;
                                                } else {
                                                    j5 = j4;
                                                    j6 = j2;
                                                }
                                                str5 = i8 != 0 ? null : str3;
                                                String str13 = str11;
                                                if ((i3 & 128) != 0) {
                                                    j7 = j6;
                                                    j8 = ((Theme) composerImpl.consume(SonoraThemeKt.LocalTheme)).textSecondary;
                                                    i4 &= -29360129;
                                                } else {
                                                    j7 = j6;
                                                    j8 = j3;
                                                }
                                                boolean z7 = i9 != 0 ? false : z;
                                                boolean z8 = i10 != 0 ? true : z2;
                                                Function0 function06 = i11 != 0 ? null : function0;
                                                Function1 function14 = i14 != 0 ? null : function1;
                                                Function2 function24 = i16 != 0 ? null : function2;
                                                if (i17 != 0) {
                                                    j9 = j7;
                                                    i18 = i4;
                                                    z3 = z8;
                                                    function04 = function06;
                                                    function12 = function14;
                                                    function22 = function24;
                                                    function32 = null;
                                                } else {
                                                    j9 = j7;
                                                    function32 = function3;
                                                    i18 = i4;
                                                    z3 = z8;
                                                    function04 = function06;
                                                    function12 = function14;
                                                    function22 = function24;
                                                }
                                                str6 = str4;
                                                j10 = j5;
                                                str7 = str13;
                                                z4 = z7;
                                                modifier3 = modifier2;
                                            } else {
                                                composerImpl.skipToGroupEnd();
                                                if ((i3 & 16) != 0) {
                                                    i4 &= -57345;
                                                }
                                                if ((i3 & 32) != 0) {
                                                    i4 &= -458753;
                                                }
                                                if ((i3 & 128) != 0) {
                                                    i4 &= -29360129;
                                                }
                                                modifier3 = modifier;
                                                str6 = str2;
                                                j10 = j;
                                                j9 = j2;
                                                str5 = str3;
                                                j8 = j3;
                                                z4 = z;
                                                z3 = z2;
                                                function04 = function0;
                                                function03 = function02;
                                                function12 = function1;
                                                function22 = function2;
                                                function32 = function3;
                                                i18 = i4;
                                                str7 = str;
                                            }
                                            composerImpl.endDefaults();
                                            final Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                                            final Function2 function25 = function22;
                                            final String str14 = str6;
                                            final String str15 = str5;
                                            final long j13 = j8;
                                            final float f = z3 ? 1.0f : 0.4f;
                                            final Function3 function33 = function32;
                                            final boolean z9 = z4;
                                            final long j14 = j10;
                                            final long j15 = j9;
                                            final String str16 = str7;
                                            int i22 = i15 << 6;
                                            ThemedRow(modifier3, z3, function04, function03, function12, null, ThreadMap_jvmKt.rememberComposableLambda(-979126291, new Function3() { // from class: com.sonora.player.ui.common.ListsKt$ThemedRow$3
                                                /* JADX WARN: Type inference failed for: r13v0 */
                                                /* JADX WARN: Type inference failed for: r13v1 */
                                                /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
                                                /* JADX WARN: Type inference failed for: r13v8 */
                                                @Override // kotlin.jvm.functions.Function3
                                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                                    ?? r13;
                                                    Theme theme2;
                                                    ComposerImpl composerImpl2;
                                                    Modifier.Companion companion;
                                                    float f2;
                                                    float f3;
                                                    boolean z10;
                                                    ComposerImpl composerImpl3;
                                                    long Color;
                                                    long Color2;
                                                    RowScope ThemedRow = (RowScope) obj;
                                                    ComposerImpl composerImpl4 = (ComposerImpl) obj2;
                                                    int intValue = ((Number) obj3).intValue();
                                                    Intrinsics.checkNotNullParameter(ThemedRow, "$this$ThemedRow");
                                                    if ((intValue & 6) == 0) {
                                                        intValue |= composerImpl4.changed(ThemedRow) ? 4 : 2;
                                                    }
                                                    int i23 = intValue;
                                                    if ((i23 & 19) == 18 && composerImpl4.getSkipping()) {
                                                        composerImpl4.skipToGroupEnd();
                                                    } else {
                                                        float f4 = f;
                                                        Function2 function26 = Function2.this;
                                                        if (function26 != null) {
                                                            composerImpl4.startReplaceGroup(-184745190);
                                                            function26.invoke(composerImpl4, 0);
                                                            OffsetKt.Spacer(composerImpl4, SizeKt.m107width3ABfNKs(12));
                                                            composerImpl4.end(false);
                                                            r13 = 0;
                                                        } else if (str14 != null) {
                                                            composerImpl4.startReplaceGroup(-184641836);
                                                            Modifier m107width3ABfNKs = SizeKt.m107width3ABfNKs(26);
                                                            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                                                            int i24 = composerImpl4.compoundKeyHash;
                                                            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl4.currentCompositionLocalScope();
                                                            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl4, m107width3ABfNKs);
                                                            ComposeUiNode.Companion.getClass();
                                                            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                                                            composerImpl4.startReusableNode();
                                                            if (composerImpl4.inserting) {
                                                                composerImpl4.createNode(layoutNode$Companion$Constructor$1);
                                                            } else {
                                                                composerImpl4.useNode();
                                                            }
                                                            AnchoredGroupPath.m237setimpl(composerImpl4, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                                            AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                                            if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl4.rememberedValue(), Integer.valueOf(i24))) {
                                                                Scale$$ExternalSyntheticOutline0.m(i24, composerImpl4, i24, composeUiNode$Companion$SetModifier$1);
                                                            }
                                                            AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier, ComposeUiNode.Companion.SetModifier);
                                                            long j16 = j14;
                                                            r13 = 0;
                                                            Dimension.m657SFIcon_UE9MAk(str14, null, 22, Scale$$ExternalSyntheticOutline0.m(f4, j16, j16), null, composerImpl4, 384, 18);
                                                            composerImpl4.end(true);
                                                            OffsetKt.Spacer(composerImpl4, SizeKt.m107width3ABfNKs(12));
                                                            composerImpl4.end(false);
                                                        } else {
                                                            r13 = 0;
                                                            composerImpl4.startReplaceGroup(-184410235);
                                                            composerImpl4.end(false);
                                                        }
                                                        Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                                                        Modifier weight = ThemedRow.weight(companion2, 1.0f, true);
                                                        ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl4, r13);
                                                        int i25 = composerImpl4.compoundKeyHash;
                                                        PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl4.currentCompositionLocalScope();
                                                        Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl4, weight);
                                                        ComposeUiNode.Companion.getClass();
                                                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
                                                        composerImpl4.startReusableNode();
                                                        if (composerImpl4.inserting) {
                                                            composerImpl4.createNode(layoutNode$Companion$Constructor$12);
                                                        } else {
                                                            composerImpl4.useNode();
                                                        }
                                                        AnchoredGroupPath.m237setimpl(composerImpl4, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                                        AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                                        if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl4.rememberedValue(), Integer.valueOf(i25))) {
                                                            Scale$$ExternalSyntheticOutline0.m(i25, composerImpl4, i25, composeUiNode$Companion$SetModifier$12);
                                                        }
                                                        AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier2, ComposeUiNode.Companion.SetModifier);
                                                        TextStyle system = ImageLoaders.system(15, null, r13, composerImpl4, 6);
                                                        long j17 = j15;
                                                        TextKt.m227Text4IGK_g(title, null, Scale$$ExternalSyntheticOutline0.m(f4, j17, j17), 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, system, composerImpl4, 0, 3120, 55290);
                                                        composerImpl4.startReplaceGroup(750227786);
                                                        Theme theme3 = theme;
                                                        String str17 = str16;
                                                        if (str17 == null || str17.length() == 0) {
                                                            theme2 = theme3;
                                                            composerImpl2 = composerImpl4;
                                                            companion = companion2;
                                                            f2 = f4;
                                                        } else {
                                                            OffsetKt.Spacer(composerImpl4, SizeKt.m97height3ABfNKs(companion2, 2));
                                                            TextStyle system2 = ImageLoaders.system(Double.valueOf(11.5d), null, false, composerImpl4, 6);
                                                            Color2 = ColorKt.Color(Color.m319getRedimpl(r3), Color.m318getGreenimpl(r3), Color.m316getBlueimpl(r3), f4, Color.m317getColorSpaceimpl(theme3.textSecondary));
                                                            f2 = f4;
                                                            companion = companion2;
                                                            composerImpl2 = composerImpl4;
                                                            theme2 = theme3;
                                                            TextKt.m227Text4IGK_g(str17, null, Color2, 0L, null, null, null, 0L, null, null, 0L, 2, false, 3, 0, null, system2, composerImpl2, 0, 3120, 55290);
                                                        }
                                                        ComposerImpl composerImpl5 = composerImpl2;
                                                        composerImpl5.end(false);
                                                        composerImpl5.end(true);
                                                        composerImpl5.startReplaceGroup(-1807046869);
                                                        if (str15 != null) {
                                                            OffsetKt.Spacer(composerImpl5, SizeKt.m107width3ABfNKs(12));
                                                            TextStyle system3 = ImageLoaders.system(14, null, false, composerImpl5, 6);
                                                            long j18 = j13;
                                                            float f5 = f2;
                                                            f3 = f5;
                                                            TextKt.m227Text4IGK_g(str15, SizeKt.m108widthInVpY3zN4(companion, Float.NaN, 200), Scale$$ExternalSyntheticOutline0.m(f5, j18, j18), 0L, null, null, null, 0L, null, new TextAlign(6), 0L, 2, false, 2, 0, null, system3, composerImpl5, 48, 3120, 54776);
                                                            composerImpl3 = composerImpl5;
                                                            z10 = false;
                                                        } else {
                                                            f3 = f2;
                                                            z10 = false;
                                                            composerImpl3 = composerImpl5;
                                                        }
                                                        composerImpl3.end(z10);
                                                        composerImpl3.startReplaceGroup(-1807036130);
                                                        Function3 function34 = function33;
                                                        if (function34 != null) {
                                                            OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(8));
                                                            function34.invoke(ThemedRow, composerImpl3, Integer.valueOf(i23 & 14));
                                                        }
                                                        composerImpl3.end(z10);
                                                        if (z9) {
                                                            OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(4));
                                                            Color = ColorKt.Color(Color.m319getRedimpl(r0), Color.m318getGreenimpl(r0), Color.m316getBlueimpl(r0), f3 * 0.6f, Color.m317getColorSpaceimpl(theme2.textSecondary));
                                                            Dimension.m657SFIcon_UE9MAk("chevron.right", null, 20, Color, null, composerImpl3, 390, 18);
                                                        }
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            }, composerImpl), composerImpl, (i22 & 896) | ((i18 >> 3) & 14) | 1572864 | ((i18 >> 24) & 112) | (i22 & 7168) | (i22 & 57344), 32);
                                            j11 = j10;
                                            j12 = j9;
                                            str8 = str5;
                                            z5 = z3;
                                            function05 = function04;
                                            function13 = function12;
                                            function23 = function22;
                                            z6 = z4;
                                            str9 = str6;
                                            str10 = str7;
                                            modifier4 = modifier3;
                                        }
                                        endRestartGroup = composerImpl.endRestartGroup();
                                        if (endRestartGroup != null) {
                                            final Function0 function07 = function03;
                                            final Function3 function34 = function32;
                                            endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.common.ListsKt$$ExternalSyntheticLambda13
                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj, Object obj2) {
                                                    ((Integer) obj2).getClass();
                                                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                                                    int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(i2);
                                                    Function3 function35 = function34;
                                                    int i23 = i3;
                                                    ListsKt.m695ThemedRowRioW2k(title, modifier4, str10, str9, j11, j12, str8, j8, z6, z5, function05, function07, function13, function23, function35, (ComposerImpl) obj, updateChangedFlags, updateChangedFlags2, i23);
                                                    return Unit.INSTANCE;
                                                }
                                            };
                                            return;
                                        }
                                        return;
                                    }
                                    if ((i4 & 306783379) != 306783378) {
                                    }
                                    composerImpl.startDefaults();
                                    if ((i & 1) != 0) {
                                    }
                                    if (i7 != 0) {
                                    }
                                    function03 = null;
                                    if (i5 != 0) {
                                    }
                                    if (i6 != 0) {
                                    }
                                    if ((i3 & 16) != 0) {
                                    }
                                    if ((i3 & 32) != 0) {
                                    }
                                    if (i8 != 0) {
                                    }
                                    String str132 = str11;
                                    if ((i3 & 128) != 0) {
                                    }
                                    if (i9 != 0) {
                                    }
                                    if (i10 != 0) {
                                    }
                                    if (i11 != 0) {
                                    }
                                    if (i14 != 0) {
                                    }
                                    if (i16 != 0) {
                                    }
                                    if (i17 != 0) {
                                    }
                                    str6 = str4;
                                    j10 = j5;
                                    str7 = str132;
                                    z4 = z7;
                                    modifier3 = modifier2;
                                    composerImpl.endDefaults();
                                    final Theme theme2 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                                    final Function2 function252 = function22;
                                    final String str142 = str6;
                                    final String str152 = str5;
                                    final long j132 = j8;
                                    final float f2 = z3 ? 1.0f : 0.4f;
                                    final Function3 function332 = function32;
                                    final boolean z92 = z4;
                                    final long j142 = j10;
                                    final long j152 = j9;
                                    final String str162 = str7;
                                    int i222 = i15 << 6;
                                    ThemedRow(modifier3, z3, function04, function03, function12, null, ThreadMap_jvmKt.rememberComposableLambda(-979126291, new Function3() { // from class: com.sonora.player.ui.common.ListsKt$ThemedRow$3
                                        /* JADX WARN: Type inference failed for: r13v0 */
                                        /* JADX WARN: Type inference failed for: r13v1 */
                                        /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
                                        /* JADX WARN: Type inference failed for: r13v8 */
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                                            ?? r13;
                                            Theme theme22;
                                            ComposerImpl composerImpl2;
                                            Modifier.Companion companion;
                                            float f22;
                                            float f3;
                                            boolean z10;
                                            ComposerImpl composerImpl3;
                                            long Color;
                                            long Color2;
                                            RowScope ThemedRow = (RowScope) obj;
                                            ComposerImpl composerImpl4 = (ComposerImpl) obj2;
                                            int intValue = ((Number) obj3).intValue();
                                            Intrinsics.checkNotNullParameter(ThemedRow, "$this$ThemedRow");
                                            if ((intValue & 6) == 0) {
                                                intValue |= composerImpl4.changed(ThemedRow) ? 4 : 2;
                                            }
                                            int i23 = intValue;
                                            if ((i23 & 19) == 18 && composerImpl4.getSkipping()) {
                                                composerImpl4.skipToGroupEnd();
                                            } else {
                                                float f4 = f2;
                                                Function2 function26 = Function2.this;
                                                if (function26 != null) {
                                                    composerImpl4.startReplaceGroup(-184745190);
                                                    function26.invoke(composerImpl4, 0);
                                                    OffsetKt.Spacer(composerImpl4, SizeKt.m107width3ABfNKs(12));
                                                    composerImpl4.end(false);
                                                    r13 = 0;
                                                } else if (str142 != null) {
                                                    composerImpl4.startReplaceGroup(-184641836);
                                                    Modifier m107width3ABfNKs = SizeKt.m107width3ABfNKs(26);
                                                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                                                    int i24 = composerImpl4.compoundKeyHash;
                                                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl4.currentCompositionLocalScope();
                                                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl4, m107width3ABfNKs);
                                                    ComposeUiNode.Companion.getClass();
                                                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                                                    composerImpl4.startReusableNode();
                                                    if (composerImpl4.inserting) {
                                                        composerImpl4.createNode(layoutNode$Companion$Constructor$1);
                                                    } else {
                                                        composerImpl4.useNode();
                                                    }
                                                    AnchoredGroupPath.m237setimpl(composerImpl4, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                                    AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                                    if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl4.rememberedValue(), Integer.valueOf(i24))) {
                                                        Scale$$ExternalSyntheticOutline0.m(i24, composerImpl4, i24, composeUiNode$Companion$SetModifier$1);
                                                    }
                                                    AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier, ComposeUiNode.Companion.SetModifier);
                                                    long j16 = j142;
                                                    r13 = 0;
                                                    Dimension.m657SFIcon_UE9MAk(str142, null, 22, Scale$$ExternalSyntheticOutline0.m(f4, j16, j16), null, composerImpl4, 384, 18);
                                                    composerImpl4.end(true);
                                                    OffsetKt.Spacer(composerImpl4, SizeKt.m107width3ABfNKs(12));
                                                    composerImpl4.end(false);
                                                } else {
                                                    r13 = 0;
                                                    composerImpl4.startReplaceGroup(-184410235);
                                                    composerImpl4.end(false);
                                                }
                                                Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                                                Modifier weight = ThemedRow.weight(companion2, 1.0f, true);
                                                ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl4, r13);
                                                int i25 = composerImpl4.compoundKeyHash;
                                                PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl4.currentCompositionLocalScope();
                                                Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl4, weight);
                                                ComposeUiNode.Companion.getClass();
                                                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
                                                composerImpl4.startReusableNode();
                                                if (composerImpl4.inserting) {
                                                    composerImpl4.createNode(layoutNode$Companion$Constructor$12);
                                                } else {
                                                    composerImpl4.useNode();
                                                }
                                                AnchoredGroupPath.m237setimpl(composerImpl4, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                                AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                                if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl4.rememberedValue(), Integer.valueOf(i25))) {
                                                    Scale$$ExternalSyntheticOutline0.m(i25, composerImpl4, i25, composeUiNode$Companion$SetModifier$12);
                                                }
                                                AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier2, ComposeUiNode.Companion.SetModifier);
                                                TextStyle system = ImageLoaders.system(15, null, r13, composerImpl4, 6);
                                                long j17 = j152;
                                                TextKt.m227Text4IGK_g(title, null, Scale$$ExternalSyntheticOutline0.m(f4, j17, j17), 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, system, composerImpl4, 0, 3120, 55290);
                                                composerImpl4.startReplaceGroup(750227786);
                                                Theme theme3 = theme2;
                                                String str17 = str162;
                                                if (str17 == null || str17.length() == 0) {
                                                    theme22 = theme3;
                                                    composerImpl2 = composerImpl4;
                                                    companion = companion2;
                                                    f22 = f4;
                                                } else {
                                                    OffsetKt.Spacer(composerImpl4, SizeKt.m97height3ABfNKs(companion2, 2));
                                                    TextStyle system2 = ImageLoaders.system(Double.valueOf(11.5d), null, false, composerImpl4, 6);
                                                    Color2 = ColorKt.Color(Color.m319getRedimpl(r3), Color.m318getGreenimpl(r3), Color.m316getBlueimpl(r3), f4, Color.m317getColorSpaceimpl(theme3.textSecondary));
                                                    f22 = f4;
                                                    companion = companion2;
                                                    composerImpl2 = composerImpl4;
                                                    theme22 = theme3;
                                                    TextKt.m227Text4IGK_g(str17, null, Color2, 0L, null, null, null, 0L, null, null, 0L, 2, false, 3, 0, null, system2, composerImpl2, 0, 3120, 55290);
                                                }
                                                ComposerImpl composerImpl5 = composerImpl2;
                                                composerImpl5.end(false);
                                                composerImpl5.end(true);
                                                composerImpl5.startReplaceGroup(-1807046869);
                                                if (str152 != null) {
                                                    OffsetKt.Spacer(composerImpl5, SizeKt.m107width3ABfNKs(12));
                                                    TextStyle system3 = ImageLoaders.system(14, null, false, composerImpl5, 6);
                                                    long j18 = j132;
                                                    float f5 = f22;
                                                    f3 = f5;
                                                    TextKt.m227Text4IGK_g(str152, SizeKt.m108widthInVpY3zN4(companion, Float.NaN, 200), Scale$$ExternalSyntheticOutline0.m(f5, j18, j18), 0L, null, null, null, 0L, null, new TextAlign(6), 0L, 2, false, 2, 0, null, system3, composerImpl5, 48, 3120, 54776);
                                                    composerImpl3 = composerImpl5;
                                                    z10 = false;
                                                } else {
                                                    f3 = f22;
                                                    z10 = false;
                                                    composerImpl3 = composerImpl5;
                                                }
                                                composerImpl3.end(z10);
                                                composerImpl3.startReplaceGroup(-1807036130);
                                                Function3 function342 = function332;
                                                if (function342 != null) {
                                                    OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(8));
                                                    function342.invoke(ThemedRow, composerImpl3, Integer.valueOf(i23 & 14));
                                                }
                                                composerImpl3.end(z10);
                                                if (z92) {
                                                    OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(4));
                                                    Color = ColorKt.Color(Color.m319getRedimpl(r0), Color.m318getGreenimpl(r0), Color.m316getBlueimpl(r0), f3 * 0.6f, Color.m317getColorSpaceimpl(theme22.textSecondary));
                                                    Dimension.m657SFIcon_UE9MAk("chevron.right", null, 20, Color, null, composerImpl3, 390, 18);
                                                }
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }, composerImpl), composerImpl, (i222 & 896) | ((i18 >> 3) & 14) | 1572864 | ((i18 >> 24) & 112) | (i222 & 7168) | (i222 & 57344), 32);
                                    j11 = j10;
                                    j12 = j9;
                                    str8 = str5;
                                    z5 = z3;
                                    function05 = function04;
                                    function13 = function12;
                                    function23 = function22;
                                    z6 = z4;
                                    str9 = str6;
                                    str10 = str7;
                                    modifier4 = modifier3;
                                    endRestartGroup = composerImpl.endRestartGroup();
                                    if (endRestartGroup != null) {
                                    }
                                }
                                i17 = i3 & 16384;
                                if (i17 == 0) {
                                }
                                if ((i4 & 306783379) != 306783378) {
                                }
                                composerImpl.startDefaults();
                                if ((i & 1) != 0) {
                                }
                                if (i7 != 0) {
                                }
                                function03 = null;
                                if (i5 != 0) {
                                }
                                if (i6 != 0) {
                                }
                                if ((i3 & 16) != 0) {
                                }
                                if ((i3 & 32) != 0) {
                                }
                                if (i8 != 0) {
                                }
                                String str1322 = str11;
                                if ((i3 & 128) != 0) {
                                }
                                if (i9 != 0) {
                                }
                                if (i10 != 0) {
                                }
                                if (i11 != 0) {
                                }
                                if (i14 != 0) {
                                }
                                if (i16 != 0) {
                                }
                                if (i17 != 0) {
                                }
                                str6 = str4;
                                j10 = j5;
                                str7 = str1322;
                                z4 = z7;
                                modifier3 = modifier2;
                                composerImpl.endDefaults();
                                final Theme theme22 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                                final Function2 function2522 = function22;
                                final String str1422 = str6;
                                final String str1522 = str5;
                                final long j1322 = j8;
                                final float f22 = z3 ? 1.0f : 0.4f;
                                final Function3 function3322 = function32;
                                final boolean z922 = z4;
                                final long j1422 = j10;
                                final long j1522 = j9;
                                final String str1622 = str7;
                                int i2222 = i15 << 6;
                                ThemedRow(modifier3, z3, function04, function03, function12, null, ThreadMap_jvmKt.rememberComposableLambda(-979126291, new Function3() { // from class: com.sonora.player.ui.common.ListsKt$ThemedRow$3
                                    /* JADX WARN: Type inference failed for: r13v0 */
                                    /* JADX WARN: Type inference failed for: r13v1 */
                                    /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
                                    /* JADX WARN: Type inference failed for: r13v8 */
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        ?? r13;
                                        Theme theme222;
                                        ComposerImpl composerImpl2;
                                        Modifier.Companion companion;
                                        float f222;
                                        float f3;
                                        boolean z10;
                                        ComposerImpl composerImpl3;
                                        long Color;
                                        long Color2;
                                        RowScope ThemedRow = (RowScope) obj;
                                        ComposerImpl composerImpl4 = (ComposerImpl) obj2;
                                        int intValue = ((Number) obj3).intValue();
                                        Intrinsics.checkNotNullParameter(ThemedRow, "$this$ThemedRow");
                                        if ((intValue & 6) == 0) {
                                            intValue |= composerImpl4.changed(ThemedRow) ? 4 : 2;
                                        }
                                        int i23 = intValue;
                                        if ((i23 & 19) == 18 && composerImpl4.getSkipping()) {
                                            composerImpl4.skipToGroupEnd();
                                        } else {
                                            float f4 = f22;
                                            Function2 function26 = Function2.this;
                                            if (function26 != null) {
                                                composerImpl4.startReplaceGroup(-184745190);
                                                function26.invoke(composerImpl4, 0);
                                                OffsetKt.Spacer(composerImpl4, SizeKt.m107width3ABfNKs(12));
                                                composerImpl4.end(false);
                                                r13 = 0;
                                            } else if (str1422 != null) {
                                                composerImpl4.startReplaceGroup(-184641836);
                                                Modifier m107width3ABfNKs = SizeKt.m107width3ABfNKs(26);
                                                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                                                int i24 = composerImpl4.compoundKeyHash;
                                                PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl4.currentCompositionLocalScope();
                                                Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl4, m107width3ABfNKs);
                                                ComposeUiNode.Companion.getClass();
                                                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                                                composerImpl4.startReusableNode();
                                                if (composerImpl4.inserting) {
                                                    composerImpl4.createNode(layoutNode$Companion$Constructor$1);
                                                } else {
                                                    composerImpl4.useNode();
                                                }
                                                AnchoredGroupPath.m237setimpl(composerImpl4, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                                AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                                if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl4.rememberedValue(), Integer.valueOf(i24))) {
                                                    Scale$$ExternalSyntheticOutline0.m(i24, composerImpl4, i24, composeUiNode$Companion$SetModifier$1);
                                                }
                                                AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier, ComposeUiNode.Companion.SetModifier);
                                                long j16 = j1422;
                                                r13 = 0;
                                                Dimension.m657SFIcon_UE9MAk(str1422, null, 22, Scale$$ExternalSyntheticOutline0.m(f4, j16, j16), null, composerImpl4, 384, 18);
                                                composerImpl4.end(true);
                                                OffsetKt.Spacer(composerImpl4, SizeKt.m107width3ABfNKs(12));
                                                composerImpl4.end(false);
                                            } else {
                                                r13 = 0;
                                                composerImpl4.startReplaceGroup(-184410235);
                                                composerImpl4.end(false);
                                            }
                                            Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                                            Modifier weight = ThemedRow.weight(companion2, 1.0f, true);
                                            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl4, r13);
                                            int i25 = composerImpl4.compoundKeyHash;
                                            PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl4.currentCompositionLocalScope();
                                            Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl4, weight);
                                            ComposeUiNode.Companion.getClass();
                                            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
                                            composerImpl4.startReusableNode();
                                            if (composerImpl4.inserting) {
                                                composerImpl4.createNode(layoutNode$Companion$Constructor$12);
                                            } else {
                                                composerImpl4.useNode();
                                            }
                                            AnchoredGroupPath.m237setimpl(composerImpl4, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                            AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                            if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl4.rememberedValue(), Integer.valueOf(i25))) {
                                                Scale$$ExternalSyntheticOutline0.m(i25, composerImpl4, i25, composeUiNode$Companion$SetModifier$12);
                                            }
                                            AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier2, ComposeUiNode.Companion.SetModifier);
                                            TextStyle system = ImageLoaders.system(15, null, r13, composerImpl4, 6);
                                            long j17 = j1522;
                                            TextKt.m227Text4IGK_g(title, null, Scale$$ExternalSyntheticOutline0.m(f4, j17, j17), 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, system, composerImpl4, 0, 3120, 55290);
                                            composerImpl4.startReplaceGroup(750227786);
                                            Theme theme3 = theme22;
                                            String str17 = str1622;
                                            if (str17 == null || str17.length() == 0) {
                                                theme222 = theme3;
                                                composerImpl2 = composerImpl4;
                                                companion = companion2;
                                                f222 = f4;
                                            } else {
                                                OffsetKt.Spacer(composerImpl4, SizeKt.m97height3ABfNKs(companion2, 2));
                                                TextStyle system2 = ImageLoaders.system(Double.valueOf(11.5d), null, false, composerImpl4, 6);
                                                Color2 = ColorKt.Color(Color.m319getRedimpl(r3), Color.m318getGreenimpl(r3), Color.m316getBlueimpl(r3), f4, Color.m317getColorSpaceimpl(theme3.textSecondary));
                                                f222 = f4;
                                                companion = companion2;
                                                composerImpl2 = composerImpl4;
                                                theme222 = theme3;
                                                TextKt.m227Text4IGK_g(str17, null, Color2, 0L, null, null, null, 0L, null, null, 0L, 2, false, 3, 0, null, system2, composerImpl2, 0, 3120, 55290);
                                            }
                                            ComposerImpl composerImpl5 = composerImpl2;
                                            composerImpl5.end(false);
                                            composerImpl5.end(true);
                                            composerImpl5.startReplaceGroup(-1807046869);
                                            if (str1522 != null) {
                                                OffsetKt.Spacer(composerImpl5, SizeKt.m107width3ABfNKs(12));
                                                TextStyle system3 = ImageLoaders.system(14, null, false, composerImpl5, 6);
                                                long j18 = j1322;
                                                float f5 = f222;
                                                f3 = f5;
                                                TextKt.m227Text4IGK_g(str1522, SizeKt.m108widthInVpY3zN4(companion, Float.NaN, 200), Scale$$ExternalSyntheticOutline0.m(f5, j18, j18), 0L, null, null, null, 0L, null, new TextAlign(6), 0L, 2, false, 2, 0, null, system3, composerImpl5, 48, 3120, 54776);
                                                composerImpl3 = composerImpl5;
                                                z10 = false;
                                            } else {
                                                f3 = f222;
                                                z10 = false;
                                                composerImpl3 = composerImpl5;
                                            }
                                            composerImpl3.end(z10);
                                            composerImpl3.startReplaceGroup(-1807036130);
                                            Function3 function342 = function3322;
                                            if (function342 != null) {
                                                OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(8));
                                                function342.invoke(ThemedRow, composerImpl3, Integer.valueOf(i23 & 14));
                                            }
                                            composerImpl3.end(z10);
                                            if (z922) {
                                                OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(4));
                                                Color = ColorKt.Color(Color.m319getRedimpl(r0), Color.m318getGreenimpl(r0), Color.m316getBlueimpl(r0), f3 * 0.6f, Color.m317getColorSpaceimpl(theme222.textSecondary));
                                                Dimension.m657SFIcon_UE9MAk("chevron.right", null, 20, Color, null, composerImpl3, 390, 18);
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }, composerImpl), composerImpl, (i2222 & 896) | ((i18 >> 3) & 14) | 1572864 | ((i18 >> 24) & 112) | (i2222 & 7168) | (i2222 & 57344), 32);
                                j11 = j10;
                                j12 = j9;
                                str8 = str5;
                                z5 = z3;
                                function05 = function04;
                                function13 = function12;
                                function23 = function22;
                                z6 = z4;
                                str9 = str6;
                                str10 = str7;
                                modifier4 = modifier3;
                                endRestartGroup = composerImpl.endRestartGroup();
                                if (endRestartGroup != null) {
                                }
                            }
                            i12 = i13;
                            int i212 = i12 | 48;
                            i14 = i3 & 4096;
                            if (i14 != 0) {
                            }
                            i16 = i3 & 8192;
                            if (i16 != 0) {
                            }
                            i17 = i3 & 16384;
                            if (i17 == 0) {
                            }
                            if ((i4 & 306783379) != 306783378) {
                            }
                            composerImpl.startDefaults();
                            if ((i & 1) != 0) {
                            }
                            if (i7 != 0) {
                            }
                            function03 = null;
                            if (i5 != 0) {
                            }
                            if (i6 != 0) {
                            }
                            if ((i3 & 16) != 0) {
                            }
                            if ((i3 & 32) != 0) {
                            }
                            if (i8 != 0) {
                            }
                            String str13222 = str11;
                            if ((i3 & 128) != 0) {
                            }
                            if (i9 != 0) {
                            }
                            if (i10 != 0) {
                            }
                            if (i11 != 0) {
                            }
                            if (i14 != 0) {
                            }
                            if (i16 != 0) {
                            }
                            if (i17 != 0) {
                            }
                            str6 = str4;
                            j10 = j5;
                            str7 = str13222;
                            z4 = z7;
                            modifier3 = modifier2;
                            composerImpl.endDefaults();
                            final Theme theme222 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                            final Function2 function25222 = function22;
                            final String str14222 = str6;
                            final String str15222 = str5;
                            final long j13222 = j8;
                            final float f222 = z3 ? 1.0f : 0.4f;
                            final Function3 function33222 = function32;
                            final boolean z9222 = z4;
                            final long j14222 = j10;
                            final long j15222 = j9;
                            final String str16222 = str7;
                            int i22222 = i15 << 6;
                            ThemedRow(modifier3, z3, function04, function03, function12, null, ThreadMap_jvmKt.rememberComposableLambda(-979126291, new Function3() { // from class: com.sonora.player.ui.common.ListsKt$ThemedRow$3
                                /* JADX WARN: Type inference failed for: r13v0 */
                                /* JADX WARN: Type inference failed for: r13v1 */
                                /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
                                /* JADX WARN: Type inference failed for: r13v8 */
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    ?? r13;
                                    Theme theme2222;
                                    ComposerImpl composerImpl2;
                                    Modifier.Companion companion;
                                    float f2222;
                                    float f3;
                                    boolean z10;
                                    ComposerImpl composerImpl3;
                                    long Color;
                                    long Color2;
                                    RowScope ThemedRow = (RowScope) obj;
                                    ComposerImpl composerImpl4 = (ComposerImpl) obj2;
                                    int intValue = ((Number) obj3).intValue();
                                    Intrinsics.checkNotNullParameter(ThemedRow, "$this$ThemedRow");
                                    if ((intValue & 6) == 0) {
                                        intValue |= composerImpl4.changed(ThemedRow) ? 4 : 2;
                                    }
                                    int i23 = intValue;
                                    if ((i23 & 19) == 18 && composerImpl4.getSkipping()) {
                                        composerImpl4.skipToGroupEnd();
                                    } else {
                                        float f4 = f222;
                                        Function2 function26 = Function2.this;
                                        if (function26 != null) {
                                            composerImpl4.startReplaceGroup(-184745190);
                                            function26.invoke(composerImpl4, 0);
                                            OffsetKt.Spacer(composerImpl4, SizeKt.m107width3ABfNKs(12));
                                            composerImpl4.end(false);
                                            r13 = 0;
                                        } else if (str14222 != null) {
                                            composerImpl4.startReplaceGroup(-184641836);
                                            Modifier m107width3ABfNKs = SizeKt.m107width3ABfNKs(26);
                                            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                                            int i24 = composerImpl4.compoundKeyHash;
                                            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl4.currentCompositionLocalScope();
                                            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl4, m107width3ABfNKs);
                                            ComposeUiNode.Companion.getClass();
                                            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                                            composerImpl4.startReusableNode();
                                            if (composerImpl4.inserting) {
                                                composerImpl4.createNode(layoutNode$Companion$Constructor$1);
                                            } else {
                                                composerImpl4.useNode();
                                            }
                                            AnchoredGroupPath.m237setimpl(composerImpl4, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                            AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                            if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl4.rememberedValue(), Integer.valueOf(i24))) {
                                                Scale$$ExternalSyntheticOutline0.m(i24, composerImpl4, i24, composeUiNode$Companion$SetModifier$1);
                                            }
                                            AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier, ComposeUiNode.Companion.SetModifier);
                                            long j16 = j14222;
                                            r13 = 0;
                                            Dimension.m657SFIcon_UE9MAk(str14222, null, 22, Scale$$ExternalSyntheticOutline0.m(f4, j16, j16), null, composerImpl4, 384, 18);
                                            composerImpl4.end(true);
                                            OffsetKt.Spacer(composerImpl4, SizeKt.m107width3ABfNKs(12));
                                            composerImpl4.end(false);
                                        } else {
                                            r13 = 0;
                                            composerImpl4.startReplaceGroup(-184410235);
                                            composerImpl4.end(false);
                                        }
                                        Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                                        Modifier weight = ThemedRow.weight(companion2, 1.0f, true);
                                        ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl4, r13);
                                        int i25 = composerImpl4.compoundKeyHash;
                                        PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl4.currentCompositionLocalScope();
                                        Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl4, weight);
                                        ComposeUiNode.Companion.getClass();
                                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
                                        composerImpl4.startReusableNode();
                                        if (composerImpl4.inserting) {
                                            composerImpl4.createNode(layoutNode$Companion$Constructor$12);
                                        } else {
                                            composerImpl4.useNode();
                                        }
                                        AnchoredGroupPath.m237setimpl(composerImpl4, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                        AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                        if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl4.rememberedValue(), Integer.valueOf(i25))) {
                                            Scale$$ExternalSyntheticOutline0.m(i25, composerImpl4, i25, composeUiNode$Companion$SetModifier$12);
                                        }
                                        AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier2, ComposeUiNode.Companion.SetModifier);
                                        TextStyle system = ImageLoaders.system(15, null, r13, composerImpl4, 6);
                                        long j17 = j15222;
                                        TextKt.m227Text4IGK_g(title, null, Scale$$ExternalSyntheticOutline0.m(f4, j17, j17), 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, system, composerImpl4, 0, 3120, 55290);
                                        composerImpl4.startReplaceGroup(750227786);
                                        Theme theme3 = theme222;
                                        String str17 = str16222;
                                        if (str17 == null || str17.length() == 0) {
                                            theme2222 = theme3;
                                            composerImpl2 = composerImpl4;
                                            companion = companion2;
                                            f2222 = f4;
                                        } else {
                                            OffsetKt.Spacer(composerImpl4, SizeKt.m97height3ABfNKs(companion2, 2));
                                            TextStyle system2 = ImageLoaders.system(Double.valueOf(11.5d), null, false, composerImpl4, 6);
                                            Color2 = ColorKt.Color(Color.m319getRedimpl(r3), Color.m318getGreenimpl(r3), Color.m316getBlueimpl(r3), f4, Color.m317getColorSpaceimpl(theme3.textSecondary));
                                            f2222 = f4;
                                            companion = companion2;
                                            composerImpl2 = composerImpl4;
                                            theme2222 = theme3;
                                            TextKt.m227Text4IGK_g(str17, null, Color2, 0L, null, null, null, 0L, null, null, 0L, 2, false, 3, 0, null, system2, composerImpl2, 0, 3120, 55290);
                                        }
                                        ComposerImpl composerImpl5 = composerImpl2;
                                        composerImpl5.end(false);
                                        composerImpl5.end(true);
                                        composerImpl5.startReplaceGroup(-1807046869);
                                        if (str15222 != null) {
                                            OffsetKt.Spacer(composerImpl5, SizeKt.m107width3ABfNKs(12));
                                            TextStyle system3 = ImageLoaders.system(14, null, false, composerImpl5, 6);
                                            long j18 = j13222;
                                            float f5 = f2222;
                                            f3 = f5;
                                            TextKt.m227Text4IGK_g(str15222, SizeKt.m108widthInVpY3zN4(companion, Float.NaN, 200), Scale$$ExternalSyntheticOutline0.m(f5, j18, j18), 0L, null, null, null, 0L, null, new TextAlign(6), 0L, 2, false, 2, 0, null, system3, composerImpl5, 48, 3120, 54776);
                                            composerImpl3 = composerImpl5;
                                            z10 = false;
                                        } else {
                                            f3 = f2222;
                                            z10 = false;
                                            composerImpl3 = composerImpl5;
                                        }
                                        composerImpl3.end(z10);
                                        composerImpl3.startReplaceGroup(-1807036130);
                                        Function3 function342 = function33222;
                                        if (function342 != null) {
                                            OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(8));
                                            function342.invoke(ThemedRow, composerImpl3, Integer.valueOf(i23 & 14));
                                        }
                                        composerImpl3.end(z10);
                                        if (z9222) {
                                            OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(4));
                                            Color = ColorKt.Color(Color.m319getRedimpl(r0), Color.m318getGreenimpl(r0), Color.m316getBlueimpl(r0), f3 * 0.6f, Color.m317getColorSpaceimpl(theme2222.textSecondary));
                                            Dimension.m657SFIcon_UE9MAk("chevron.right", null, 20, Color, null, composerImpl3, 390, 18);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                }
                            }, composerImpl), composerImpl, (i22222 & 896) | ((i18 >> 3) & 14) | 1572864 | ((i18 >> 24) & 112) | (i22222 & 7168) | (i22222 & 57344), 32);
                            j11 = j10;
                            j12 = j9;
                            str8 = str5;
                            z5 = z3;
                            function05 = function04;
                            function13 = function12;
                            function23 = function22;
                            z6 = z4;
                            str9 = str6;
                            str10 = str7;
                            modifier4 = modifier3;
                            endRestartGroup = composerImpl.endRestartGroup();
                            if (endRestartGroup != null) {
                            }
                        }
                        i11 = i3 & 1024;
                        if (i11 == 0) {
                        }
                        i12 = i13;
                        int i2122 = i12 | 48;
                        i14 = i3 & 4096;
                        if (i14 != 0) {
                        }
                        i16 = i3 & 8192;
                        if (i16 != 0) {
                        }
                        i17 = i3 & 16384;
                        if (i17 == 0) {
                        }
                        if ((i4 & 306783379) != 306783378) {
                        }
                        composerImpl.startDefaults();
                        if ((i & 1) != 0) {
                        }
                        if (i7 != 0) {
                        }
                        function03 = null;
                        if (i5 != 0) {
                        }
                        if (i6 != 0) {
                        }
                        if ((i3 & 16) != 0) {
                        }
                        if ((i3 & 32) != 0) {
                        }
                        if (i8 != 0) {
                        }
                        String str132222 = str11;
                        if ((i3 & 128) != 0) {
                        }
                        if (i9 != 0) {
                        }
                        if (i10 != 0) {
                        }
                        if (i11 != 0) {
                        }
                        if (i14 != 0) {
                        }
                        if (i16 != 0) {
                        }
                        if (i17 != 0) {
                        }
                        str6 = str4;
                        j10 = j5;
                        str7 = str132222;
                        z4 = z7;
                        modifier3 = modifier2;
                        composerImpl.endDefaults();
                        final Theme theme2222 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                        final Function2 function252222 = function22;
                        final String str142222 = str6;
                        final String str152222 = str5;
                        final long j132222 = j8;
                        final float f2222 = z3 ? 1.0f : 0.4f;
                        final Function3 function332222 = function32;
                        final boolean z92222 = z4;
                        final long j142222 = j10;
                        final long j152222 = j9;
                        final String str162222 = str7;
                        int i222222 = i15 << 6;
                        ThemedRow(modifier3, z3, function04, function03, function12, null, ThreadMap_jvmKt.rememberComposableLambda(-979126291, new Function3() { // from class: com.sonora.player.ui.common.ListsKt$ThemedRow$3
                            /* JADX WARN: Type inference failed for: r13v0 */
                            /* JADX WARN: Type inference failed for: r13v1 */
                            /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
                            /* JADX WARN: Type inference failed for: r13v8 */
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                ?? r13;
                                Theme theme22222;
                                ComposerImpl composerImpl2;
                                Modifier.Companion companion;
                                float f22222;
                                float f3;
                                boolean z10;
                                ComposerImpl composerImpl3;
                                long Color;
                                long Color2;
                                RowScope ThemedRow = (RowScope) obj;
                                ComposerImpl composerImpl4 = (ComposerImpl) obj2;
                                int intValue = ((Number) obj3).intValue();
                                Intrinsics.checkNotNullParameter(ThemedRow, "$this$ThemedRow");
                                if ((intValue & 6) == 0) {
                                    intValue |= composerImpl4.changed(ThemedRow) ? 4 : 2;
                                }
                                int i23 = intValue;
                                if ((i23 & 19) == 18 && composerImpl4.getSkipping()) {
                                    composerImpl4.skipToGroupEnd();
                                } else {
                                    float f4 = f2222;
                                    Function2 function26 = Function2.this;
                                    if (function26 != null) {
                                        composerImpl4.startReplaceGroup(-184745190);
                                        function26.invoke(composerImpl4, 0);
                                        OffsetKt.Spacer(composerImpl4, SizeKt.m107width3ABfNKs(12));
                                        composerImpl4.end(false);
                                        r13 = 0;
                                    } else if (str142222 != null) {
                                        composerImpl4.startReplaceGroup(-184641836);
                                        Modifier m107width3ABfNKs = SizeKt.m107width3ABfNKs(26);
                                        MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                                        int i24 = composerImpl4.compoundKeyHash;
                                        PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl4.currentCompositionLocalScope();
                                        Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl4, m107width3ABfNKs);
                                        ComposeUiNode.Companion.getClass();
                                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                                        composerImpl4.startReusableNode();
                                        if (composerImpl4.inserting) {
                                            composerImpl4.createNode(layoutNode$Companion$Constructor$1);
                                        } else {
                                            composerImpl4.useNode();
                                        }
                                        AnchoredGroupPath.m237setimpl(composerImpl4, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                        AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                        if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl4.rememberedValue(), Integer.valueOf(i24))) {
                                            Scale$$ExternalSyntheticOutline0.m(i24, composerImpl4, i24, composeUiNode$Companion$SetModifier$1);
                                        }
                                        AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier, ComposeUiNode.Companion.SetModifier);
                                        long j16 = j142222;
                                        r13 = 0;
                                        Dimension.m657SFIcon_UE9MAk(str142222, null, 22, Scale$$ExternalSyntheticOutline0.m(f4, j16, j16), null, composerImpl4, 384, 18);
                                        composerImpl4.end(true);
                                        OffsetKt.Spacer(composerImpl4, SizeKt.m107width3ABfNKs(12));
                                        composerImpl4.end(false);
                                    } else {
                                        r13 = 0;
                                        composerImpl4.startReplaceGroup(-184410235);
                                        composerImpl4.end(false);
                                    }
                                    Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                                    Modifier weight = ThemedRow.weight(companion2, 1.0f, true);
                                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl4, r13);
                                    int i25 = composerImpl4.compoundKeyHash;
                                    PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl4.currentCompositionLocalScope();
                                    Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl4, weight);
                                    ComposeUiNode.Companion.getClass();
                                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
                                    composerImpl4.startReusableNode();
                                    if (composerImpl4.inserting) {
                                        composerImpl4.createNode(layoutNode$Companion$Constructor$12);
                                    } else {
                                        composerImpl4.useNode();
                                    }
                                    AnchoredGroupPath.m237setimpl(composerImpl4, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                    AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                    if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl4.rememberedValue(), Integer.valueOf(i25))) {
                                        Scale$$ExternalSyntheticOutline0.m(i25, composerImpl4, i25, composeUiNode$Companion$SetModifier$12);
                                    }
                                    AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier2, ComposeUiNode.Companion.SetModifier);
                                    TextStyle system = ImageLoaders.system(15, null, r13, composerImpl4, 6);
                                    long j17 = j152222;
                                    TextKt.m227Text4IGK_g(title, null, Scale$$ExternalSyntheticOutline0.m(f4, j17, j17), 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, system, composerImpl4, 0, 3120, 55290);
                                    composerImpl4.startReplaceGroup(750227786);
                                    Theme theme3 = theme2222;
                                    String str17 = str162222;
                                    if (str17 == null || str17.length() == 0) {
                                        theme22222 = theme3;
                                        composerImpl2 = composerImpl4;
                                        companion = companion2;
                                        f22222 = f4;
                                    } else {
                                        OffsetKt.Spacer(composerImpl4, SizeKt.m97height3ABfNKs(companion2, 2));
                                        TextStyle system2 = ImageLoaders.system(Double.valueOf(11.5d), null, false, composerImpl4, 6);
                                        Color2 = ColorKt.Color(Color.m319getRedimpl(r3), Color.m318getGreenimpl(r3), Color.m316getBlueimpl(r3), f4, Color.m317getColorSpaceimpl(theme3.textSecondary));
                                        f22222 = f4;
                                        companion = companion2;
                                        composerImpl2 = composerImpl4;
                                        theme22222 = theme3;
                                        TextKt.m227Text4IGK_g(str17, null, Color2, 0L, null, null, null, 0L, null, null, 0L, 2, false, 3, 0, null, system2, composerImpl2, 0, 3120, 55290);
                                    }
                                    ComposerImpl composerImpl5 = composerImpl2;
                                    composerImpl5.end(false);
                                    composerImpl5.end(true);
                                    composerImpl5.startReplaceGroup(-1807046869);
                                    if (str152222 != null) {
                                        OffsetKt.Spacer(composerImpl5, SizeKt.m107width3ABfNKs(12));
                                        TextStyle system3 = ImageLoaders.system(14, null, false, composerImpl5, 6);
                                        long j18 = j132222;
                                        float f5 = f22222;
                                        f3 = f5;
                                        TextKt.m227Text4IGK_g(str152222, SizeKt.m108widthInVpY3zN4(companion, Float.NaN, 200), Scale$$ExternalSyntheticOutline0.m(f5, j18, j18), 0L, null, null, null, 0L, null, new TextAlign(6), 0L, 2, false, 2, 0, null, system3, composerImpl5, 48, 3120, 54776);
                                        composerImpl3 = composerImpl5;
                                        z10 = false;
                                    } else {
                                        f3 = f22222;
                                        z10 = false;
                                        composerImpl3 = composerImpl5;
                                    }
                                    composerImpl3.end(z10);
                                    composerImpl3.startReplaceGroup(-1807036130);
                                    Function3 function342 = function332222;
                                    if (function342 != null) {
                                        OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(8));
                                        function342.invoke(ThemedRow, composerImpl3, Integer.valueOf(i23 & 14));
                                    }
                                    composerImpl3.end(z10);
                                    if (z92222) {
                                        OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(4));
                                        Color = ColorKt.Color(Color.m319getRedimpl(r0), Color.m318getGreenimpl(r0), Color.m316getBlueimpl(r0), f3 * 0.6f, Color.m317getColorSpaceimpl(theme22222.textSecondary));
                                        Dimension.m657SFIcon_UE9MAk("chevron.right", null, 20, Color, null, composerImpl3, 390, 18);
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        }, composerImpl), composerImpl, (i222222 & 896) | ((i18 >> 3) & 14) | 1572864 | ((i18 >> 24) & 112) | (i222222 & 7168) | (i222222 & 57344), 32);
                        j11 = j10;
                        j12 = j9;
                        str8 = str5;
                        z5 = z3;
                        function05 = function04;
                        function13 = function12;
                        function23 = function22;
                        z6 = z4;
                        str9 = str6;
                        str10 = str7;
                        modifier4 = modifier3;
                        endRestartGroup = composerImpl.endRestartGroup();
                        if (endRestartGroup != null) {
                        }
                    }
                    i10 = i3 & 512;
                    if (i10 != 0) {
                    }
                    i11 = i3 & 1024;
                    if (i11 == 0) {
                    }
                    i12 = i13;
                    int i21222 = i12 | 48;
                    i14 = i3 & 4096;
                    if (i14 != 0) {
                    }
                    i16 = i3 & 8192;
                    if (i16 != 0) {
                    }
                    i17 = i3 & 16384;
                    if (i17 == 0) {
                    }
                    if ((i4 & 306783379) != 306783378) {
                    }
                    composerImpl.startDefaults();
                    if ((i & 1) != 0) {
                    }
                    if (i7 != 0) {
                    }
                    function03 = null;
                    if (i5 != 0) {
                    }
                    if (i6 != 0) {
                    }
                    if ((i3 & 16) != 0) {
                    }
                    if ((i3 & 32) != 0) {
                    }
                    if (i8 != 0) {
                    }
                    String str1322222 = str11;
                    if ((i3 & 128) != 0) {
                    }
                    if (i9 != 0) {
                    }
                    if (i10 != 0) {
                    }
                    if (i11 != 0) {
                    }
                    if (i14 != 0) {
                    }
                    if (i16 != 0) {
                    }
                    if (i17 != 0) {
                    }
                    str6 = str4;
                    j10 = j5;
                    str7 = str1322222;
                    z4 = z7;
                    modifier3 = modifier2;
                    composerImpl.endDefaults();
                    final Theme theme22222 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                    final Function2 function2522222 = function22;
                    final String str1422222 = str6;
                    final String str1522222 = str5;
                    final long j1322222 = j8;
                    final float f22222 = z3 ? 1.0f : 0.4f;
                    final Function3 function3322222 = function32;
                    final boolean z922222 = z4;
                    final long j1422222 = j10;
                    final long j1522222 = j9;
                    final String str1622222 = str7;
                    int i2222222 = i15 << 6;
                    ThemedRow(modifier3, z3, function04, function03, function12, null, ThreadMap_jvmKt.rememberComposableLambda(-979126291, new Function3() { // from class: com.sonora.player.ui.common.ListsKt$ThemedRow$3
                        /* JADX WARN: Type inference failed for: r13v0 */
                        /* JADX WARN: Type inference failed for: r13v1 */
                        /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
                        /* JADX WARN: Type inference failed for: r13v8 */
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            ?? r13;
                            Theme theme222222;
                            ComposerImpl composerImpl2;
                            Modifier.Companion companion;
                            float f222222;
                            float f3;
                            boolean z10;
                            ComposerImpl composerImpl3;
                            long Color;
                            long Color2;
                            RowScope ThemedRow = (RowScope) obj;
                            ComposerImpl composerImpl4 = (ComposerImpl) obj2;
                            int intValue = ((Number) obj3).intValue();
                            Intrinsics.checkNotNullParameter(ThemedRow, "$this$ThemedRow");
                            if ((intValue & 6) == 0) {
                                intValue |= composerImpl4.changed(ThemedRow) ? 4 : 2;
                            }
                            int i23 = intValue;
                            if ((i23 & 19) == 18 && composerImpl4.getSkipping()) {
                                composerImpl4.skipToGroupEnd();
                            } else {
                                float f4 = f22222;
                                Function2 function26 = Function2.this;
                                if (function26 != null) {
                                    composerImpl4.startReplaceGroup(-184745190);
                                    function26.invoke(composerImpl4, 0);
                                    OffsetKt.Spacer(composerImpl4, SizeKt.m107width3ABfNKs(12));
                                    composerImpl4.end(false);
                                    r13 = 0;
                                } else if (str1422222 != null) {
                                    composerImpl4.startReplaceGroup(-184641836);
                                    Modifier m107width3ABfNKs = SizeKt.m107width3ABfNKs(26);
                                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                                    int i24 = composerImpl4.compoundKeyHash;
                                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl4.currentCompositionLocalScope();
                                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl4, m107width3ABfNKs);
                                    ComposeUiNode.Companion.getClass();
                                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                                    composerImpl4.startReusableNode();
                                    if (composerImpl4.inserting) {
                                        composerImpl4.createNode(layoutNode$Companion$Constructor$1);
                                    } else {
                                        composerImpl4.useNode();
                                    }
                                    AnchoredGroupPath.m237setimpl(composerImpl4, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                    AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                    if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl4.rememberedValue(), Integer.valueOf(i24))) {
                                        Scale$$ExternalSyntheticOutline0.m(i24, composerImpl4, i24, composeUiNode$Companion$SetModifier$1);
                                    }
                                    AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier, ComposeUiNode.Companion.SetModifier);
                                    long j16 = j1422222;
                                    r13 = 0;
                                    Dimension.m657SFIcon_UE9MAk(str1422222, null, 22, Scale$$ExternalSyntheticOutline0.m(f4, j16, j16), null, composerImpl4, 384, 18);
                                    composerImpl4.end(true);
                                    OffsetKt.Spacer(composerImpl4, SizeKt.m107width3ABfNKs(12));
                                    composerImpl4.end(false);
                                } else {
                                    r13 = 0;
                                    composerImpl4.startReplaceGroup(-184410235);
                                    composerImpl4.end(false);
                                }
                                Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                                Modifier weight = ThemedRow.weight(companion2, 1.0f, true);
                                ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl4, r13);
                                int i25 = composerImpl4.compoundKeyHash;
                                PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl4.currentCompositionLocalScope();
                                Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl4, weight);
                                ComposeUiNode.Companion.getClass();
                                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
                                composerImpl4.startReusableNode();
                                if (composerImpl4.inserting) {
                                    composerImpl4.createNode(layoutNode$Companion$Constructor$12);
                                } else {
                                    composerImpl4.useNode();
                                }
                                AnchoredGroupPath.m237setimpl(composerImpl4, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl4.rememberedValue(), Integer.valueOf(i25))) {
                                    Scale$$ExternalSyntheticOutline0.m(i25, composerImpl4, i25, composeUiNode$Companion$SetModifier$12);
                                }
                                AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier2, ComposeUiNode.Companion.SetModifier);
                                TextStyle system = ImageLoaders.system(15, null, r13, composerImpl4, 6);
                                long j17 = j1522222;
                                TextKt.m227Text4IGK_g(title, null, Scale$$ExternalSyntheticOutline0.m(f4, j17, j17), 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, system, composerImpl4, 0, 3120, 55290);
                                composerImpl4.startReplaceGroup(750227786);
                                Theme theme3 = theme22222;
                                String str17 = str1622222;
                                if (str17 == null || str17.length() == 0) {
                                    theme222222 = theme3;
                                    composerImpl2 = composerImpl4;
                                    companion = companion2;
                                    f222222 = f4;
                                } else {
                                    OffsetKt.Spacer(composerImpl4, SizeKt.m97height3ABfNKs(companion2, 2));
                                    TextStyle system2 = ImageLoaders.system(Double.valueOf(11.5d), null, false, composerImpl4, 6);
                                    Color2 = ColorKt.Color(Color.m319getRedimpl(r3), Color.m318getGreenimpl(r3), Color.m316getBlueimpl(r3), f4, Color.m317getColorSpaceimpl(theme3.textSecondary));
                                    f222222 = f4;
                                    companion = companion2;
                                    composerImpl2 = composerImpl4;
                                    theme222222 = theme3;
                                    TextKt.m227Text4IGK_g(str17, null, Color2, 0L, null, null, null, 0L, null, null, 0L, 2, false, 3, 0, null, system2, composerImpl2, 0, 3120, 55290);
                                }
                                ComposerImpl composerImpl5 = composerImpl2;
                                composerImpl5.end(false);
                                composerImpl5.end(true);
                                composerImpl5.startReplaceGroup(-1807046869);
                                if (str1522222 != null) {
                                    OffsetKt.Spacer(composerImpl5, SizeKt.m107width3ABfNKs(12));
                                    TextStyle system3 = ImageLoaders.system(14, null, false, composerImpl5, 6);
                                    long j18 = j1322222;
                                    float f5 = f222222;
                                    f3 = f5;
                                    TextKt.m227Text4IGK_g(str1522222, SizeKt.m108widthInVpY3zN4(companion, Float.NaN, 200), Scale$$ExternalSyntheticOutline0.m(f5, j18, j18), 0L, null, null, null, 0L, null, new TextAlign(6), 0L, 2, false, 2, 0, null, system3, composerImpl5, 48, 3120, 54776);
                                    composerImpl3 = composerImpl5;
                                    z10 = false;
                                } else {
                                    f3 = f222222;
                                    z10 = false;
                                    composerImpl3 = composerImpl5;
                                }
                                composerImpl3.end(z10);
                                composerImpl3.startReplaceGroup(-1807036130);
                                Function3 function342 = function3322222;
                                if (function342 != null) {
                                    OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(8));
                                    function342.invoke(ThemedRow, composerImpl3, Integer.valueOf(i23 & 14));
                                }
                                composerImpl3.end(z10);
                                if (z922222) {
                                    OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(4));
                                    Color = ColorKt.Color(Color.m319getRedimpl(r0), Color.m318getGreenimpl(r0), Color.m316getBlueimpl(r0), f3 * 0.6f, Color.m317getColorSpaceimpl(theme222222.textSecondary));
                                    Dimension.m657SFIcon_UE9MAk("chevron.right", null, 20, Color, null, composerImpl3, 390, 18);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }, composerImpl), composerImpl, (i2222222 & 896) | ((i18 >> 3) & 14) | 1572864 | ((i18 >> 24) & 112) | (i2222222 & 7168) | (i2222222 & 57344), 32);
                    j11 = j10;
                    j12 = j9;
                    str8 = str5;
                    z5 = z3;
                    function05 = function04;
                    function13 = function12;
                    function23 = function22;
                    z6 = z4;
                    str9 = str6;
                    str10 = str7;
                    modifier4 = modifier3;
                    endRestartGroup = composerImpl.endRestartGroup();
                    if (endRestartGroup != null) {
                    }
                }
                if ((i & 24576) == 0) {
                }
                if ((i & 196608) != 0) {
                }
                i8 = i3 & 64;
                if (i8 == 0) {
                }
                if ((i & 12582912) == 0) {
                }
                i9 = i3 & 256;
                if (i9 == 0) {
                }
                i10 = i3 & 512;
                if (i10 != 0) {
                }
                i11 = i3 & 1024;
                if (i11 == 0) {
                }
                i12 = i13;
                int i212222 = i12 | 48;
                i14 = i3 & 4096;
                if (i14 != 0) {
                }
                i16 = i3 & 8192;
                if (i16 != 0) {
                }
                i17 = i3 & 16384;
                if (i17 == 0) {
                }
                if ((i4 & 306783379) != 306783378) {
                }
                composerImpl.startDefaults();
                if ((i & 1) != 0) {
                }
                if (i7 != 0) {
                }
                function03 = null;
                if (i5 != 0) {
                }
                if (i6 != 0) {
                }
                if ((i3 & 16) != 0) {
                }
                if ((i3 & 32) != 0) {
                }
                if (i8 != 0) {
                }
                String str13222222 = str11;
                if ((i3 & 128) != 0) {
                }
                if (i9 != 0) {
                }
                if (i10 != 0) {
                }
                if (i11 != 0) {
                }
                if (i14 != 0) {
                }
                if (i16 != 0) {
                }
                if (i17 != 0) {
                }
                str6 = str4;
                j10 = j5;
                str7 = str13222222;
                z4 = z7;
                modifier3 = modifier2;
                composerImpl.endDefaults();
                final Theme theme222222 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                final Function2 function25222222 = function22;
                final String str14222222 = str6;
                final String str15222222 = str5;
                final long j13222222 = j8;
                final float f222222 = z3 ? 1.0f : 0.4f;
                final Function3 function33222222 = function32;
                final boolean z9222222 = z4;
                final long j14222222 = j10;
                final long j15222222 = j9;
                final String str16222222 = str7;
                int i22222222 = i15 << 6;
                ThemedRow(modifier3, z3, function04, function03, function12, null, ThreadMap_jvmKt.rememberComposableLambda(-979126291, new Function3() { // from class: com.sonora.player.ui.common.ListsKt$ThemedRow$3
                    /* JADX WARN: Type inference failed for: r13v0 */
                    /* JADX WARN: Type inference failed for: r13v1 */
                    /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
                    /* JADX WARN: Type inference failed for: r13v8 */
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        ?? r13;
                        Theme theme2222222;
                        ComposerImpl composerImpl2;
                        Modifier.Companion companion;
                        float f2222222;
                        float f3;
                        boolean z10;
                        ComposerImpl composerImpl3;
                        long Color;
                        long Color2;
                        RowScope ThemedRow = (RowScope) obj;
                        ComposerImpl composerImpl4 = (ComposerImpl) obj2;
                        int intValue = ((Number) obj3).intValue();
                        Intrinsics.checkNotNullParameter(ThemedRow, "$this$ThemedRow");
                        if ((intValue & 6) == 0) {
                            intValue |= composerImpl4.changed(ThemedRow) ? 4 : 2;
                        }
                        int i23 = intValue;
                        if ((i23 & 19) == 18 && composerImpl4.getSkipping()) {
                            composerImpl4.skipToGroupEnd();
                        } else {
                            float f4 = f222222;
                            Function2 function26 = Function2.this;
                            if (function26 != null) {
                                composerImpl4.startReplaceGroup(-184745190);
                                function26.invoke(composerImpl4, 0);
                                OffsetKt.Spacer(composerImpl4, SizeKt.m107width3ABfNKs(12));
                                composerImpl4.end(false);
                                r13 = 0;
                            } else if (str14222222 != null) {
                                composerImpl4.startReplaceGroup(-184641836);
                                Modifier m107width3ABfNKs = SizeKt.m107width3ABfNKs(26);
                                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                                int i24 = composerImpl4.compoundKeyHash;
                                PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl4.currentCompositionLocalScope();
                                Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl4, m107width3ABfNKs);
                                ComposeUiNode.Companion.getClass();
                                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                                composerImpl4.startReusableNode();
                                if (composerImpl4.inserting) {
                                    composerImpl4.createNode(layoutNode$Companion$Constructor$1);
                                } else {
                                    composerImpl4.useNode();
                                }
                                AnchoredGroupPath.m237setimpl(composerImpl4, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl4.rememberedValue(), Integer.valueOf(i24))) {
                                    Scale$$ExternalSyntheticOutline0.m(i24, composerImpl4, i24, composeUiNode$Companion$SetModifier$1);
                                }
                                AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier, ComposeUiNode.Companion.SetModifier);
                                long j16 = j14222222;
                                r13 = 0;
                                Dimension.m657SFIcon_UE9MAk(str14222222, null, 22, Scale$$ExternalSyntheticOutline0.m(f4, j16, j16), null, composerImpl4, 384, 18);
                                composerImpl4.end(true);
                                OffsetKt.Spacer(composerImpl4, SizeKt.m107width3ABfNKs(12));
                                composerImpl4.end(false);
                            } else {
                                r13 = 0;
                                composerImpl4.startReplaceGroup(-184410235);
                                composerImpl4.end(false);
                            }
                            Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                            Modifier weight = ThemedRow.weight(companion2, 1.0f, true);
                            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl4, r13);
                            int i25 = composerImpl4.compoundKeyHash;
                            PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl4.currentCompositionLocalScope();
                            Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl4, weight);
                            ComposeUiNode.Companion.getClass();
                            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
                            composerImpl4.startReusableNode();
                            if (composerImpl4.inserting) {
                                composerImpl4.createNode(layoutNode$Companion$Constructor$12);
                            } else {
                                composerImpl4.useNode();
                            }
                            AnchoredGroupPath.m237setimpl(composerImpl4, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                            AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
                            if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl4.rememberedValue(), Integer.valueOf(i25))) {
                                Scale$$ExternalSyntheticOutline0.m(i25, composerImpl4, i25, composeUiNode$Companion$SetModifier$12);
                            }
                            AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier2, ComposeUiNode.Companion.SetModifier);
                            TextStyle system = ImageLoaders.system(15, null, r13, composerImpl4, 6);
                            long j17 = j15222222;
                            TextKt.m227Text4IGK_g(title, null, Scale$$ExternalSyntheticOutline0.m(f4, j17, j17), 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, system, composerImpl4, 0, 3120, 55290);
                            composerImpl4.startReplaceGroup(750227786);
                            Theme theme3 = theme222222;
                            String str17 = str16222222;
                            if (str17 == null || str17.length() == 0) {
                                theme2222222 = theme3;
                                composerImpl2 = composerImpl4;
                                companion = companion2;
                                f2222222 = f4;
                            } else {
                                OffsetKt.Spacer(composerImpl4, SizeKt.m97height3ABfNKs(companion2, 2));
                                TextStyle system2 = ImageLoaders.system(Double.valueOf(11.5d), null, false, composerImpl4, 6);
                                Color2 = ColorKt.Color(Color.m319getRedimpl(r3), Color.m318getGreenimpl(r3), Color.m316getBlueimpl(r3), f4, Color.m317getColorSpaceimpl(theme3.textSecondary));
                                f2222222 = f4;
                                companion = companion2;
                                composerImpl2 = composerImpl4;
                                theme2222222 = theme3;
                                TextKt.m227Text4IGK_g(str17, null, Color2, 0L, null, null, null, 0L, null, null, 0L, 2, false, 3, 0, null, system2, composerImpl2, 0, 3120, 55290);
                            }
                            ComposerImpl composerImpl5 = composerImpl2;
                            composerImpl5.end(false);
                            composerImpl5.end(true);
                            composerImpl5.startReplaceGroup(-1807046869);
                            if (str15222222 != null) {
                                OffsetKt.Spacer(composerImpl5, SizeKt.m107width3ABfNKs(12));
                                TextStyle system3 = ImageLoaders.system(14, null, false, composerImpl5, 6);
                                long j18 = j13222222;
                                float f5 = f2222222;
                                f3 = f5;
                                TextKt.m227Text4IGK_g(str15222222, SizeKt.m108widthInVpY3zN4(companion, Float.NaN, 200), Scale$$ExternalSyntheticOutline0.m(f5, j18, j18), 0L, null, null, null, 0L, null, new TextAlign(6), 0L, 2, false, 2, 0, null, system3, composerImpl5, 48, 3120, 54776);
                                composerImpl3 = composerImpl5;
                                z10 = false;
                            } else {
                                f3 = f2222222;
                                z10 = false;
                                composerImpl3 = composerImpl5;
                            }
                            composerImpl3.end(z10);
                            composerImpl3.startReplaceGroup(-1807036130);
                            Function3 function342 = function33222222;
                            if (function342 != null) {
                                OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(8));
                                function342.invoke(ThemedRow, composerImpl3, Integer.valueOf(i23 & 14));
                            }
                            composerImpl3.end(z10);
                            if (z9222222) {
                                OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(4));
                                Color = ColorKt.Color(Color.m319getRedimpl(r0), Color.m318getGreenimpl(r0), Color.m316getBlueimpl(r0), f3 * 0.6f, Color.m317getColorSpaceimpl(theme2222222.textSecondary));
                                Dimension.m657SFIcon_UE9MAk("chevron.right", null, 20, Color, null, composerImpl3, 390, 18);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }, composerImpl), composerImpl, (i22222222 & 896) | ((i18 >> 3) & 14) | 1572864 | ((i18 >> 24) & 112) | (i22222222 & 7168) | (i22222222 & 57344), 32);
                j11 = j10;
                j12 = j9;
                str8 = str5;
                z5 = z3;
                function05 = function04;
                function13 = function12;
                function23 = function22;
                z6 = z4;
                str9 = str6;
                str10 = str7;
                modifier4 = modifier3;
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            i6 = i3 & 8;
            if (i6 != 0) {
            }
            if ((i & 24576) == 0) {
            }
            if ((i & 196608) != 0) {
            }
            i8 = i3 & 64;
            if (i8 == 0) {
            }
            if ((i & 12582912) == 0) {
            }
            i9 = i3 & 256;
            if (i9 == 0) {
            }
            i10 = i3 & 512;
            if (i10 != 0) {
            }
            i11 = i3 & 1024;
            if (i11 == 0) {
            }
            i12 = i13;
            int i2122222 = i12 | 48;
            i14 = i3 & 4096;
            if (i14 != 0) {
            }
            i16 = i3 & 8192;
            if (i16 != 0) {
            }
            i17 = i3 & 16384;
            if (i17 == 0) {
            }
            if ((i4 & 306783379) != 306783378) {
            }
            composerImpl.startDefaults();
            if ((i & 1) != 0) {
            }
            if (i7 != 0) {
            }
            function03 = null;
            if (i5 != 0) {
            }
            if (i6 != 0) {
            }
            if ((i3 & 16) != 0) {
            }
            if ((i3 & 32) != 0) {
            }
            if (i8 != 0) {
            }
            String str132222222 = str11;
            if ((i3 & 128) != 0) {
            }
            if (i9 != 0) {
            }
            if (i10 != 0) {
            }
            if (i11 != 0) {
            }
            if (i14 != 0) {
            }
            if (i16 != 0) {
            }
            if (i17 != 0) {
            }
            str6 = str4;
            j10 = j5;
            str7 = str132222222;
            z4 = z7;
            modifier3 = modifier2;
            composerImpl.endDefaults();
            final Theme theme2222222 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            final Function2 function252222222 = function22;
            final String str142222222 = str6;
            final String str152222222 = str5;
            final long j132222222 = j8;
            final float f2222222 = z3 ? 1.0f : 0.4f;
            final Function3 function332222222 = function32;
            final boolean z92222222 = z4;
            final long j142222222 = j10;
            final long j152222222 = j9;
            final String str162222222 = str7;
            int i222222222 = i15 << 6;
            ThemedRow(modifier3, z3, function04, function03, function12, null, ThreadMap_jvmKt.rememberComposableLambda(-979126291, new Function3() { // from class: com.sonora.player.ui.common.ListsKt$ThemedRow$3
                /* JADX WARN: Type inference failed for: r13v0 */
                /* JADX WARN: Type inference failed for: r13v1 */
                /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
                /* JADX WARN: Type inference failed for: r13v8 */
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    ?? r13;
                    Theme theme22222222;
                    ComposerImpl composerImpl2;
                    Modifier.Companion companion;
                    float f22222222;
                    float f3;
                    boolean z10;
                    ComposerImpl composerImpl3;
                    long Color;
                    long Color2;
                    RowScope ThemedRow = (RowScope) obj;
                    ComposerImpl composerImpl4 = (ComposerImpl) obj2;
                    int intValue = ((Number) obj3).intValue();
                    Intrinsics.checkNotNullParameter(ThemedRow, "$this$ThemedRow");
                    if ((intValue & 6) == 0) {
                        intValue |= composerImpl4.changed(ThemedRow) ? 4 : 2;
                    }
                    int i23 = intValue;
                    if ((i23 & 19) == 18 && composerImpl4.getSkipping()) {
                        composerImpl4.skipToGroupEnd();
                    } else {
                        float f4 = f2222222;
                        Function2 function26 = Function2.this;
                        if (function26 != null) {
                            composerImpl4.startReplaceGroup(-184745190);
                            function26.invoke(composerImpl4, 0);
                            OffsetKt.Spacer(composerImpl4, SizeKt.m107width3ABfNKs(12));
                            composerImpl4.end(false);
                            r13 = 0;
                        } else if (str142222222 != null) {
                            composerImpl4.startReplaceGroup(-184641836);
                            Modifier m107width3ABfNKs = SizeKt.m107width3ABfNKs(26);
                            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                            int i24 = composerImpl4.compoundKeyHash;
                            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl4.currentCompositionLocalScope();
                            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl4, m107width3ABfNKs);
                            ComposeUiNode.Companion.getClass();
                            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                            composerImpl4.startReusableNode();
                            if (composerImpl4.inserting) {
                                composerImpl4.createNode(layoutNode$Companion$Constructor$1);
                            } else {
                                composerImpl4.useNode();
                            }
                            AnchoredGroupPath.m237setimpl(composerImpl4, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                            AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                            if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl4.rememberedValue(), Integer.valueOf(i24))) {
                                Scale$$ExternalSyntheticOutline0.m(i24, composerImpl4, i24, composeUiNode$Companion$SetModifier$1);
                            }
                            AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier, ComposeUiNode.Companion.SetModifier);
                            long j16 = j142222222;
                            r13 = 0;
                            Dimension.m657SFIcon_UE9MAk(str142222222, null, 22, Scale$$ExternalSyntheticOutline0.m(f4, j16, j16), null, composerImpl4, 384, 18);
                            composerImpl4.end(true);
                            OffsetKt.Spacer(composerImpl4, SizeKt.m107width3ABfNKs(12));
                            composerImpl4.end(false);
                        } else {
                            r13 = 0;
                            composerImpl4.startReplaceGroup(-184410235);
                            composerImpl4.end(false);
                        }
                        Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                        Modifier weight = ThemedRow.weight(companion2, 1.0f, true);
                        ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl4, r13);
                        int i25 = composerImpl4.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl4.currentCompositionLocalScope();
                        Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl4, weight);
                        ComposeUiNode.Companion.getClass();
                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
                        composerImpl4.startReusableNode();
                        if (composerImpl4.inserting) {
                            composerImpl4.createNode(layoutNode$Companion$Constructor$12);
                        } else {
                            composerImpl4.useNode();
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl4, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                        AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
                        if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl4.rememberedValue(), Integer.valueOf(i25))) {
                            Scale$$ExternalSyntheticOutline0.m(i25, composerImpl4, i25, composeUiNode$Companion$SetModifier$12);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier2, ComposeUiNode.Companion.SetModifier);
                        TextStyle system = ImageLoaders.system(15, null, r13, composerImpl4, 6);
                        long j17 = j152222222;
                        TextKt.m227Text4IGK_g(title, null, Scale$$ExternalSyntheticOutline0.m(f4, j17, j17), 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, system, composerImpl4, 0, 3120, 55290);
                        composerImpl4.startReplaceGroup(750227786);
                        Theme theme3 = theme2222222;
                        String str17 = str162222222;
                        if (str17 == null || str17.length() == 0) {
                            theme22222222 = theme3;
                            composerImpl2 = composerImpl4;
                            companion = companion2;
                            f22222222 = f4;
                        } else {
                            OffsetKt.Spacer(composerImpl4, SizeKt.m97height3ABfNKs(companion2, 2));
                            TextStyle system2 = ImageLoaders.system(Double.valueOf(11.5d), null, false, composerImpl4, 6);
                            Color2 = ColorKt.Color(Color.m319getRedimpl(r3), Color.m318getGreenimpl(r3), Color.m316getBlueimpl(r3), f4, Color.m317getColorSpaceimpl(theme3.textSecondary));
                            f22222222 = f4;
                            companion = companion2;
                            composerImpl2 = composerImpl4;
                            theme22222222 = theme3;
                            TextKt.m227Text4IGK_g(str17, null, Color2, 0L, null, null, null, 0L, null, null, 0L, 2, false, 3, 0, null, system2, composerImpl2, 0, 3120, 55290);
                        }
                        ComposerImpl composerImpl5 = composerImpl2;
                        composerImpl5.end(false);
                        composerImpl5.end(true);
                        composerImpl5.startReplaceGroup(-1807046869);
                        if (str152222222 != null) {
                            OffsetKt.Spacer(composerImpl5, SizeKt.m107width3ABfNKs(12));
                            TextStyle system3 = ImageLoaders.system(14, null, false, composerImpl5, 6);
                            long j18 = j132222222;
                            float f5 = f22222222;
                            f3 = f5;
                            TextKt.m227Text4IGK_g(str152222222, SizeKt.m108widthInVpY3zN4(companion, Float.NaN, 200), Scale$$ExternalSyntheticOutline0.m(f5, j18, j18), 0L, null, null, null, 0L, null, new TextAlign(6), 0L, 2, false, 2, 0, null, system3, composerImpl5, 48, 3120, 54776);
                            composerImpl3 = composerImpl5;
                            z10 = false;
                        } else {
                            f3 = f22222222;
                            z10 = false;
                            composerImpl3 = composerImpl5;
                        }
                        composerImpl3.end(z10);
                        composerImpl3.startReplaceGroup(-1807036130);
                        Function3 function342 = function332222222;
                        if (function342 != null) {
                            OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(8));
                            function342.invoke(ThemedRow, composerImpl3, Integer.valueOf(i23 & 14));
                        }
                        composerImpl3.end(z10);
                        if (z92222222) {
                            OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(4));
                            Color = ColorKt.Color(Color.m319getRedimpl(r0), Color.m318getGreenimpl(r0), Color.m316getBlueimpl(r0), f3 * 0.6f, Color.m317getColorSpaceimpl(theme22222222.textSecondary));
                            Dimension.m657SFIcon_UE9MAk("chevron.right", null, 20, Color, null, composerImpl3, 390, 18);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, composerImpl), composerImpl, (i222222222 & 896) | ((i18 >> 3) & 14) | 1572864 | ((i18 >> 24) & 112) | (i222222222 & 7168) | (i222222222 & 57344), 32);
            j11 = j10;
            j12 = j9;
            str8 = str5;
            z5 = z3;
            function05 = function04;
            function13 = function12;
            function23 = function22;
            z6 = z4;
            str9 = str6;
            str10 = str7;
            modifier4 = modifier3;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        i5 = i3 & 4;
        if (i5 == 0) {
        }
        i6 = i3 & 8;
        if (i6 != 0) {
        }
        if ((i & 24576) == 0) {
        }
        if ((i & 196608) != 0) {
        }
        i8 = i3 & 64;
        if (i8 == 0) {
        }
        if ((i & 12582912) == 0) {
        }
        i9 = i3 & 256;
        if (i9 == 0) {
        }
        i10 = i3 & 512;
        if (i10 != 0) {
        }
        i11 = i3 & 1024;
        if (i11 == 0) {
        }
        i12 = i13;
        int i21222222 = i12 | 48;
        i14 = i3 & 4096;
        if (i14 != 0) {
        }
        i16 = i3 & 8192;
        if (i16 != 0) {
        }
        i17 = i3 & 16384;
        if (i17 == 0) {
        }
        if ((i4 & 306783379) != 306783378) {
        }
        composerImpl.startDefaults();
        if ((i & 1) != 0) {
        }
        if (i7 != 0) {
        }
        function03 = null;
        if (i5 != 0) {
        }
        if (i6 != 0) {
        }
        if ((i3 & 16) != 0) {
        }
        if ((i3 & 32) != 0) {
        }
        if (i8 != 0) {
        }
        String str1322222222 = str11;
        if ((i3 & 128) != 0) {
        }
        if (i9 != 0) {
        }
        if (i10 != 0) {
        }
        if (i11 != 0) {
        }
        if (i14 != 0) {
        }
        if (i16 != 0) {
        }
        if (i17 != 0) {
        }
        str6 = str4;
        j10 = j5;
        str7 = str1322222222;
        z4 = z7;
        modifier3 = modifier2;
        composerImpl.endDefaults();
        final Theme theme22222222 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
        final Function2 function2522222222 = function22;
        final String str1422222222 = str6;
        final String str1522222222 = str5;
        final long j1322222222 = j8;
        final float f22222222 = z3 ? 1.0f : 0.4f;
        final Function3 function3322222222 = function32;
        final boolean z922222222 = z4;
        final long j1422222222 = j10;
        final long j1522222222 = j9;
        final String str1622222222 = str7;
        int i2222222222 = i15 << 6;
        ThemedRow(modifier3, z3, function04, function03, function12, null, ThreadMap_jvmKt.rememberComposableLambda(-979126291, new Function3() { // from class: com.sonora.player.ui.common.ListsKt$ThemedRow$3
            /* JADX WARN: Type inference failed for: r13v0 */
            /* JADX WARN: Type inference failed for: r13v1 */
            /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r13v8 */
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                ?? r13;
                Theme theme222222222;
                ComposerImpl composerImpl2;
                Modifier.Companion companion;
                float f222222222;
                float f3;
                boolean z10;
                ComposerImpl composerImpl3;
                long Color;
                long Color2;
                RowScope ThemedRow = (RowScope) obj;
                ComposerImpl composerImpl4 = (ComposerImpl) obj2;
                int intValue = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedRow, "$this$ThemedRow");
                if ((intValue & 6) == 0) {
                    intValue |= composerImpl4.changed(ThemedRow) ? 4 : 2;
                }
                int i23 = intValue;
                if ((i23 & 19) == 18 && composerImpl4.getSkipping()) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    float f4 = f22222222;
                    Function2 function26 = Function2.this;
                    if (function26 != null) {
                        composerImpl4.startReplaceGroup(-184745190);
                        function26.invoke(composerImpl4, 0);
                        OffsetKt.Spacer(composerImpl4, SizeKt.m107width3ABfNKs(12));
                        composerImpl4.end(false);
                        r13 = 0;
                    } else if (str1422222222 != null) {
                        composerImpl4.startReplaceGroup(-184641836);
                        Modifier m107width3ABfNKs = SizeKt.m107width3ABfNKs(26);
                        MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                        int i24 = composerImpl4.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl4.currentCompositionLocalScope();
                        Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl4, m107width3ABfNKs);
                        ComposeUiNode.Companion.getClass();
                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                        composerImpl4.startReusableNode();
                        if (composerImpl4.inserting) {
                            composerImpl4.createNode(layoutNode$Companion$Constructor$1);
                        } else {
                            composerImpl4.useNode();
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl4, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                        AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                        if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl4.rememberedValue(), Integer.valueOf(i24))) {
                            Scale$$ExternalSyntheticOutline0.m(i24, composerImpl4, i24, composeUiNode$Companion$SetModifier$1);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier, ComposeUiNode.Companion.SetModifier);
                        long j16 = j1422222222;
                        r13 = 0;
                        Dimension.m657SFIcon_UE9MAk(str1422222222, null, 22, Scale$$ExternalSyntheticOutline0.m(f4, j16, j16), null, composerImpl4, 384, 18);
                        composerImpl4.end(true);
                        OffsetKt.Spacer(composerImpl4, SizeKt.m107width3ABfNKs(12));
                        composerImpl4.end(false);
                    } else {
                        r13 = 0;
                        composerImpl4.startReplaceGroup(-184410235);
                        composerImpl4.end(false);
                    }
                    Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                    Modifier weight = ThemedRow.weight(companion2, 1.0f, true);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl4, r13);
                    int i25 = composerImpl4.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl4.currentCompositionLocalScope();
                    Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl4, weight);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
                    composerImpl4.startReusableNode();
                    if (composerImpl4.inserting) {
                        composerImpl4.createNode(layoutNode$Companion$Constructor$12);
                    } else {
                        composerImpl4.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl4, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl4.rememberedValue(), Integer.valueOf(i25))) {
                        Scale$$ExternalSyntheticOutline0.m(i25, composerImpl4, i25, composeUiNode$Companion$SetModifier$12);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier2, ComposeUiNode.Companion.SetModifier);
                    TextStyle system = ImageLoaders.system(15, null, r13, composerImpl4, 6);
                    long j17 = j1522222222;
                    TextKt.m227Text4IGK_g(title, null, Scale$$ExternalSyntheticOutline0.m(f4, j17, j17), 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, system, composerImpl4, 0, 3120, 55290);
                    composerImpl4.startReplaceGroup(750227786);
                    Theme theme3 = theme22222222;
                    String str17 = str1622222222;
                    if (str17 == null || str17.length() == 0) {
                        theme222222222 = theme3;
                        composerImpl2 = composerImpl4;
                        companion = companion2;
                        f222222222 = f4;
                    } else {
                        OffsetKt.Spacer(composerImpl4, SizeKt.m97height3ABfNKs(companion2, 2));
                        TextStyle system2 = ImageLoaders.system(Double.valueOf(11.5d), null, false, composerImpl4, 6);
                        Color2 = ColorKt.Color(Color.m319getRedimpl(r3), Color.m318getGreenimpl(r3), Color.m316getBlueimpl(r3), f4, Color.m317getColorSpaceimpl(theme3.textSecondary));
                        f222222222 = f4;
                        companion = companion2;
                        composerImpl2 = composerImpl4;
                        theme222222222 = theme3;
                        TextKt.m227Text4IGK_g(str17, null, Color2, 0L, null, null, null, 0L, null, null, 0L, 2, false, 3, 0, null, system2, composerImpl2, 0, 3120, 55290);
                    }
                    ComposerImpl composerImpl5 = composerImpl2;
                    composerImpl5.end(false);
                    composerImpl5.end(true);
                    composerImpl5.startReplaceGroup(-1807046869);
                    if (str1522222222 != null) {
                        OffsetKt.Spacer(composerImpl5, SizeKt.m107width3ABfNKs(12));
                        TextStyle system3 = ImageLoaders.system(14, null, false, composerImpl5, 6);
                        long j18 = j1322222222;
                        float f5 = f222222222;
                        f3 = f5;
                        TextKt.m227Text4IGK_g(str1522222222, SizeKt.m108widthInVpY3zN4(companion, Float.NaN, 200), Scale$$ExternalSyntheticOutline0.m(f5, j18, j18), 0L, null, null, null, 0L, null, new TextAlign(6), 0L, 2, false, 2, 0, null, system3, composerImpl5, 48, 3120, 54776);
                        composerImpl3 = composerImpl5;
                        z10 = false;
                    } else {
                        f3 = f222222222;
                        z10 = false;
                        composerImpl3 = composerImpl5;
                    }
                    composerImpl3.end(z10);
                    composerImpl3.startReplaceGroup(-1807036130);
                    Function3 function342 = function3322222222;
                    if (function342 != null) {
                        OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(8));
                        function342.invoke(ThemedRow, composerImpl3, Integer.valueOf(i23 & 14));
                    }
                    composerImpl3.end(z10);
                    if (z922222222) {
                        OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(4));
                        Color = ColorKt.Color(Color.m319getRedimpl(r0), Color.m318getGreenimpl(r0), Color.m316getBlueimpl(r0), f3 * 0.6f, Color.m317getColorSpaceimpl(theme222222222.textSecondary));
                        Dimension.m657SFIcon_UE9MAk("chevron.right", null, 20, Color, null, composerImpl3, 390, 18);
                    }
                }
                return Unit.INSTANCE;
            }
        }, composerImpl), composerImpl, (i2222222222 & 896) | ((i18 >> 3) & 14) | 1572864 | ((i18 >> 24) & 112) | (i2222222222 & 7168) | (i2222222222 & 57344), 32);
        j11 = j10;
        j12 = j9;
        str8 = str5;
        z5 = z3;
        function05 = function04;
        function13 = function12;
        function23 = function22;
        z6 = z4;
        str9 = str6;
        str10 = str7;
        modifier4 = modifier3;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ThemedScrollColumn(Modifier modifier, PaddingValues paddingValues, boolean z, Arrangement.Vertical vertical, Alignment.Horizontal horizontal, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i, int i2) {
        Modifier modifier2;
        int i3;
        PaddingValues paddingValues2;
        int i4;
        boolean z2;
        int i5;
        Modifier modifier3;
        Alignment.Horizontal horizontal2;
        Modifier composed;
        int i6;
        RecomposeScopeImpl endRestartGroup;
        composerImpl.startRestartGroup(-835360342);
        int i7 = i2 & 1;
        if (i7 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerImpl.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            paddingValues2 = paddingValues;
            i3 |= composerImpl.changed(paddingValues2) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                z2 = z;
                i3 |= composerImpl.changed(z2) ? 256 : 128;
                if ((i & 3072) == 0) {
                    i3 |= composerImpl.changed(vertical) ? 2048 : 1024;
                }
                i5 = i3 | 24576;
                if ((196608 & i) == 0) {
                    i5 |= composerImpl.changedInstance(composableLambdaImpl) ? 131072 : 65536;
                }
                if ((74899 & i5) == 74898 || !composerImpl.getSkipping()) {
                    modifier3 = i7 != 0 ? Modifier.Companion.$$INSTANCE : modifier2;
                    if (i8 != 0) {
                        float f = 18;
                        float f2 = 14;
                        paddingValues2 = new PaddingValuesImpl(f, f2, f, f2);
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    horizontal2 = Alignment.Companion.Start;
                    Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                    composerImpl.startReplaceGroup(-231464446);
                    float f3 = z2 ? ((Dp) composerImpl.consume(SonoraThemeKt.LocalMiniPlayerClearance)).value : 0;
                    composerImpl.end(false);
                    composed = Actual_jvmKt.composed(ImageKt.m34backgroundbw27NRU(modifier3.then(SizeKt.FillWholeMaxSize), theme.background, ColorKt.RectangleShape), new ScrollKt$scroll$2(ImageKt.rememberScrollState(composerImpl), false, null, true, true));
                    Modifier m94paddingqDBjuR0$default = OffsetKt.m94paddingqDBjuR0$default(OffsetKt.padding(composed, paddingValues2), 0.0f, 0.0f, 0.0f, f3, 7);
                    int i9 = (i5 >> 6) & 8176;
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(vertical, horizontal2, composerImpl, (i9 >> 3) & 126);
                    i6 = composerImpl.compoundKeyHash;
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
                    if (!composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i6))) {
                        Scale$$ExternalSyntheticOutline0.m(i6, composerImpl, i6, composeUiNode$Companion$SetModifier$1);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
                    composableLambdaImpl.invoke(ColumnScopeInstance.INSTANCE, composerImpl, Integer.valueOf(((i9 >> 6) & 112) | 6));
                    composerImpl.end(true);
                } else {
                    composerImpl.skipToGroupEnd();
                    horizontal2 = horizontal;
                    modifier3 = modifier2;
                }
                PaddingValues paddingValues3 = paddingValues2;
                boolean z3 = z2;
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.block = new ListsKt$$ExternalSyntheticLambda1(modifier3, paddingValues3, z3, vertical, horizontal2, composableLambdaImpl, i, i2);
                    return;
                }
                return;
            }
            z2 = z;
            if ((i & 3072) == 0) {
            }
            i5 = i3 | 24576;
            if ((196608 & i) == 0) {
            }
            if ((74899 & i5) == 74898) {
            }
            if (i7 != 0) {
            }
            if (i8 != 0) {
            }
            if (i4 != 0) {
            }
            horizontal2 = Alignment.Companion.Start;
            Theme theme2 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            composerImpl.startReplaceGroup(-231464446);
            float f32 = z2 ? ((Dp) composerImpl.consume(SonoraThemeKt.LocalMiniPlayerClearance)).value : 0;
            composerImpl.end(false);
            composed = Actual_jvmKt.composed(ImageKt.m34backgroundbw27NRU(modifier3.then(SizeKt.FillWholeMaxSize), theme2.background, ColorKt.RectangleShape), new ScrollKt$scroll$2(ImageKt.rememberScrollState(composerImpl), false, null, true, true));
            Modifier m94paddingqDBjuR0$default2 = OffsetKt.m94paddingqDBjuR0$default(OffsetKt.padding(composed, paddingValues2), 0.0f, 0.0f, 0.0f, f32, 7);
            int i92 = (i5 >> 6) & 8176;
            ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(vertical, horizontal2, composerImpl, (i92 >> 3) & 126);
            i6 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, m94paddingqDBjuR0$default2);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
            }
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (!composerImpl.inserting) {
            }
            Scale$$ExternalSyntheticOutline0.m(i6, composerImpl, i6, composeUiNode$Companion$SetModifier$12);
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, ComposeUiNode.Companion.SetModifier);
            composableLambdaImpl.invoke(ColumnScopeInstance.INSTANCE, composerImpl, Integer.valueOf(((i92 >> 6) & 112) | 6));
            composerImpl.end(true);
            PaddingValues paddingValues32 = paddingValues2;
            boolean z32 = z2;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        paddingValues2 = paddingValues;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        z2 = z;
        if ((i & 3072) == 0) {
        }
        i5 = i3 | 24576;
        if ((196608 & i) == 0) {
        }
        if ((74899 & i5) == 74898) {
        }
        if (i7 != 0) {
        }
        if (i8 != 0) {
        }
        if (i4 != 0) {
        }
        horizontal2 = Alignment.Companion.Start;
        Theme theme22 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
        composerImpl.startReplaceGroup(-231464446);
        float f322 = z2 ? ((Dp) composerImpl.consume(SonoraThemeKt.LocalMiniPlayerClearance)).value : 0;
        composerImpl.end(false);
        composed = Actual_jvmKt.composed(ImageKt.m34backgroundbw27NRU(modifier3.then(SizeKt.FillWholeMaxSize), theme22.background, ColorKt.RectangleShape), new ScrollKt$scroll$2(ImageKt.rememberScrollState(composerImpl), false, null, true, true));
        Modifier m94paddingqDBjuR0$default22 = OffsetKt.m94paddingqDBjuR0$default(OffsetKt.padding(composed, paddingValues2), 0.0f, 0.0f, 0.0f, f322, 7);
        int i922 = (i5 >> 6) & 8176;
        ColumnMeasurePolicy columnMeasurePolicy22 = ColumnKt.columnMeasurePolicy(vertical, horizontal2, composerImpl, (i922 >> 3) & 126);
        i6 = composerImpl.compoundKeyHash;
        PersistentCompositionLocalMap currentCompositionLocalScope22 = composerImpl.currentCompositionLocalScope();
        Modifier materializeModifier22 = Actual_jvmKt.materializeModifier(composerImpl, m94paddingqDBjuR0$default22);
        ComposeUiNode.Companion.getClass();
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$122 = ComposeUiNode.Companion.Constructor;
        composerImpl.startReusableNode();
        if (composerImpl.inserting) {
        }
        AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy22, ComposeUiNode.Companion.SetMeasurePolicy);
        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope22, ComposeUiNode.Companion.SetResolvedCompositionLocals);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$122 = ComposeUiNode.Companion.SetCompositeKeyHash;
        if (!composerImpl.inserting) {
        }
        Scale$$ExternalSyntheticOutline0.m(i6, composerImpl, i6, composeUiNode$Companion$SetModifier$122);
        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier22, ComposeUiNode.Companion.SetModifier);
        composableLambdaImpl.invoke(ColumnScopeInstance.INSTANCE, composerImpl, Integer.valueOf(((i922 >> 6) & 112) | 6));
        composerImpl.end(true);
        PaddingValues paddingValues322 = paddingValues2;
        boolean z322 = z2;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    public static final void ThemedSection(Modifier modifier, String str, String str2, boolean z, Function2 content, ComposerImpl composerImpl, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(content, "content");
        composerImpl.startRestartGroup(1917585776);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changed(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerImpl.changedInstance(content) ? 16384 : 8192;
        }
        int i3 = i2;
        if ((i3 & 9363) == 9362 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            Modifier modifier2 = SizeKt.FillWholeMaxWidth;
            Modifier then = modifier.then(modifier2);
            ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl, 0);
            int i4 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, then);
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
            composerImpl.startReplaceGroup(84424629);
            if (str != null) {
                SectionHeaderText(str, null, composerImpl, (i3 >> 3) & 14, 2);
            }
            composerImpl.end(false);
            if (z) {
                modifier2 = DurationKt.m739cardBackgroundwH6b6FI(modifier2, theme, 12);
            }
            m693SeparatedColumnBazWgJc(modifier2, theme.separator, 0.0f, content, composerImpl, (i3 >> 3) & 7168);
            composerImpl.startReplaceGroup(84433493);
            if (str2 != null) {
                SectionFooterText(str2, null, composerImpl, (i3 >> 6) & 14, 2);
            }
            composerImpl.end(false);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new ListsKt$$ExternalSyntheticLambda2(modifier, str, str2, z, content, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ThemedSwitch(final boolean z, Modifier modifier, boolean z2, ComposerImpl composerImpl, final int i, final int i2) {
        int i3;
        boolean z3;
        long Color;
        long Color2;
        long Color3;
        long Color4;
        long Color5;
        long Color6;
        long Color7;
        long Color8;
        final Modifier modifier2;
        final boolean z4;
        RecomposeScopeImpl endRestartGroup;
        composerImpl.startRestartGroup(1139397081);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changedInstance(null) ? 32 : 16;
        }
        int i4 = i3 | 384;
        int i5 = i2 & 8;
        if (i5 != 0) {
            i4 = i3 | 3456;
        } else if ((i & 3072) == 0) {
            z3 = z2;
            i4 |= composerImpl.changed(z3) ? 2048 : 1024;
            if ((i4 & 1171) == 1170 || !composerImpl.getSkipping()) {
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                if (i5 != 0) {
                    z3 = true;
                }
                boolean z5 = z3;
                Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                long j = Color.White;
                long j2 = theme.accent;
                long j3 = Color.Transparent;
                Color = ColorKt.Color(Color.m319getRedimpl(r4), Color.m318getGreenimpl(r4), Color.m316getBlueimpl(r4), 0.35f, Color.m317getColorSpaceimpl(theme.textSecondary));
                float f = SwitchTokens.PressedHandleWidth;
                long value = ColorSchemeKt.getValue(11, composerImpl);
                long value2 = ColorSchemeKt.getValue(39, composerImpl);
                Color2 = ColorKt.Color(Color.m319getRedimpl(r4), Color.m318getGreenimpl(r4), Color.m316getBlueimpl(r4), 1.0f, Color.m317getColorSpaceimpl(ColorSchemeKt.getValue(35, composerImpl)));
                StaticProvidableCompositionLocal staticProvidableCompositionLocal = ColorSchemeKt.LocalColorScheme;
                long m323compositeOverOWjLjI = ColorKt.m323compositeOverOWjLjI(Color2, ((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal)).surface);
                Color3 = ColorKt.Color(Color.m319getRedimpl(r13), Color.m318getGreenimpl(r13), Color.m316getBlueimpl(r13), 0.12f, Color.m317getColorSpaceimpl(ColorSchemeKt.getValue(18, composerImpl)));
                int i6 = i4;
                long m323compositeOverOWjLjI2 = ColorKt.m323compositeOverOWjLjI(Color3, ((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal)).surface);
                Color4 = ColorKt.Color(Color.m319getRedimpl(r0), Color.m318getGreenimpl(r0), Color.m316getBlueimpl(r0), 0.38f, Color.m317getColorSpaceimpl(ColorSchemeKt.getValue(18, composerImpl)));
                long m323compositeOverOWjLjI3 = ColorKt.m323compositeOverOWjLjI(Color4, ((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal)).surface);
                Color5 = ColorKt.Color(Color.m319getRedimpl(r0), Color.m318getGreenimpl(r0), Color.m316getBlueimpl(r0), 0.38f, Color.m317getColorSpaceimpl(ColorSchemeKt.getValue(18, composerImpl)));
                long m323compositeOverOWjLjI4 = ColorKt.m323compositeOverOWjLjI(Color5, ((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal)).surface);
                Color6 = ColorKt.Color(Color.m319getRedimpl(r13), Color.m318getGreenimpl(r13), Color.m316getBlueimpl(r13), 0.12f, Color.m317getColorSpaceimpl(ColorSchemeKt.getValue(39, composerImpl)));
                long m323compositeOverOWjLjI5 = ColorKt.m323compositeOverOWjLjI(Color6, ((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal)).surface);
                Color7 = ColorKt.Color(Color.m319getRedimpl(r0), Color.m318getGreenimpl(r0), Color.m316getBlueimpl(r0), 0.12f, Color.m317getColorSpaceimpl(ColorSchemeKt.getValue(18, composerImpl)));
                long m323compositeOverOWjLjI6 = ColorKt.m323compositeOverOWjLjI(Color7, ((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal)).surface);
                Color8 = ColorKt.Color(Color.m319getRedimpl(r0), Color.m318getGreenimpl(r0), Color.m316getBlueimpl(r0), 0.38f, Color.m317getColorSpaceimpl(ColorSchemeKt.getValue(39, composerImpl)));
                SwitchKt.Switch(z, companion, null, z5, new SwitchColors(j, j2, j3, value, j, Color, j3, value2, m323compositeOverOWjLjI, m323compositeOverOWjLjI2, j3, m323compositeOverOWjLjI3, m323compositeOverOWjLjI4, m323compositeOverOWjLjI5, m323compositeOverOWjLjI6, ColorKt.m323compositeOverOWjLjI(Color8, ((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal)).surface)), null, composerImpl, (i6 & 1022) | ((i6 << 3) & 57344));
                modifier2 = companion;
                z4 = z5;
            } else {
                composerImpl.skipToGroupEnd();
                modifier2 = modifier;
                z4 = z3;
            }
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.common.ListsKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                        boolean z6 = z4;
                        ListsKt.ThemedSwitch(z, modifier2, z6, (ComposerImpl) obj, updateChangedFlags, i2);
                        return Unit.INSTANCE;
                    }
                };
                return;
            }
            return;
        }
        z3 = z2;
        if ((i4 & 1171) == 1170) {
        }
        Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
        if (i5 != 0) {
        }
        boolean z52 = z3;
        Theme theme2 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
        long j4 = Color.White;
        long j22 = theme2.accent;
        long j32 = Color.Transparent;
        Color = ColorKt.Color(Color.m319getRedimpl(r4), Color.m318getGreenimpl(r4), Color.m316getBlueimpl(r4), 0.35f, Color.m317getColorSpaceimpl(theme2.textSecondary));
        float f2 = SwitchTokens.PressedHandleWidth;
        long value3 = ColorSchemeKt.getValue(11, composerImpl);
        long value22 = ColorSchemeKt.getValue(39, composerImpl);
        Color2 = ColorKt.Color(Color.m319getRedimpl(r4), Color.m318getGreenimpl(r4), Color.m316getBlueimpl(r4), 1.0f, Color.m317getColorSpaceimpl(ColorSchemeKt.getValue(35, composerImpl)));
        StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = ColorSchemeKt.LocalColorScheme;
        long m323compositeOverOWjLjI7 = ColorKt.m323compositeOverOWjLjI(Color2, ((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal2)).surface);
        Color3 = ColorKt.Color(Color.m319getRedimpl(r13), Color.m318getGreenimpl(r13), Color.m316getBlueimpl(r13), 0.12f, Color.m317getColorSpaceimpl(ColorSchemeKt.getValue(18, composerImpl)));
        int i62 = i4;
        long m323compositeOverOWjLjI22 = ColorKt.m323compositeOverOWjLjI(Color3, ((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal2)).surface);
        Color4 = ColorKt.Color(Color.m319getRedimpl(r0), Color.m318getGreenimpl(r0), Color.m316getBlueimpl(r0), 0.38f, Color.m317getColorSpaceimpl(ColorSchemeKt.getValue(18, composerImpl)));
        long m323compositeOverOWjLjI32 = ColorKt.m323compositeOverOWjLjI(Color4, ((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal2)).surface);
        Color5 = ColorKt.Color(Color.m319getRedimpl(r0), Color.m318getGreenimpl(r0), Color.m316getBlueimpl(r0), 0.38f, Color.m317getColorSpaceimpl(ColorSchemeKt.getValue(18, composerImpl)));
        long m323compositeOverOWjLjI42 = ColorKt.m323compositeOverOWjLjI(Color5, ((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal2)).surface);
        Color6 = ColorKt.Color(Color.m319getRedimpl(r13), Color.m318getGreenimpl(r13), Color.m316getBlueimpl(r13), 0.12f, Color.m317getColorSpaceimpl(ColorSchemeKt.getValue(39, composerImpl)));
        long m323compositeOverOWjLjI52 = ColorKt.m323compositeOverOWjLjI(Color6, ((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal2)).surface);
        Color7 = ColorKt.Color(Color.m319getRedimpl(r0), Color.m318getGreenimpl(r0), Color.m316getBlueimpl(r0), 0.12f, Color.m317getColorSpaceimpl(ColorSchemeKt.getValue(18, composerImpl)));
        long m323compositeOverOWjLjI62 = ColorKt.m323compositeOverOWjLjI(Color7, ((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal2)).surface);
        Color8 = ColorKt.Color(Color.m319getRedimpl(r0), Color.m318getGreenimpl(r0), Color.m316getBlueimpl(r0), 0.38f, Color.m317getColorSpaceimpl(ColorSchemeKt.getValue(39, composerImpl)));
        SwitchKt.Switch(z, companion2, null, z52, new SwitchColors(j4, j22, j32, value3, j4, Color, j32, value22, m323compositeOverOWjLjI7, m323compositeOverOWjLjI22, j32, m323compositeOverOWjLjI32, m323compositeOverOWjLjI42, m323compositeOverOWjLjI52, m323compositeOverOWjLjI62, ColorKt.m323compositeOverOWjLjI(Color8, ((ColorScheme) composerImpl.consume(staticProvidableCompositionLocal2)).surface)), null, composerImpl, (i62 & 1022) | ((i62 << 3) & 57344));
        modifier2 = companion2;
        z4 = z52;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ToggleRow(String str, boolean z, Function1 onCheckedChange, Modifier modifier, String str2, String str3, boolean z2, ComposerImpl composerImpl, int i, int i2) {
        int i3;
        String str4;
        int i4;
        boolean z3;
        String str5;
        boolean z4;
        Object rememberedValue;
        int i5;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1;
        float f;
        Theme theme;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12;
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13;
        Modifier.Companion companion;
        boolean z5;
        boolean z6;
        int i6;
        int i7;
        long Color;
        String str6;
        Modifier modifier2;
        boolean z7;
        String str7;
        long Color2;
        RecomposeScopeImpl endRestartGroup;
        Intrinsics.checkNotNullParameter(onCheckedChange, "onCheckedChange");
        composerImpl.startRestartGroup(-835318887);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerImpl.changedInstance(onCheckedChange) ? 256 : 128;
        }
        int i8 = i3 | 27648;
        int i9 = i2 & 32;
        if (i9 != 0) {
            i8 = 224256 | i3;
        } else if ((196608 & i) == 0) {
            str4 = str3;
            i8 |= composerImpl.changed(str4) ? 131072 : 65536;
            i4 = i2 & 64;
            if (i4 == 0) {
                i8 |= 1572864;
            } else if ((1572864 & i) == 0) {
                z3 = z2;
                i8 |= composerImpl.changed(z3) ? 1048576 : 524288;
                if ((599187 & i8) == 599186 || !composerImpl.getSkipping()) {
                    Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
                    str5 = i9 != 0 ? null : str4;
                    boolean z8 = i4 != 0 ? true : z3;
                    Theme theme2 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                    float f2 = z8 ? 1.0f : 0.4f;
                    FillElement fillElement = SizeKt.FillWholeMaxWidth;
                    Role role = new Role(2);
                    composerImpl.startReplaceGroup(1760082542);
                    z4 = (i8 & 896) == 256;
                    rememberedValue = composerImpl.rememberedValue();
                    if (!z4 || rememberedValue == Composer$Companion.Empty) {
                        rememberedValue = new DspPartsKt$$ExternalSyntheticLambda1(2, onCheckedChange);
                        composerImpl.updateRememberedValue(rememberedValue);
                    }
                    composerImpl.end(false);
                    Modifier m91paddingVpY3zN4 = OffsetKt.m91paddingVpY3zN4(SizeKt.m99heightInVpY3zN4$default(Actual_jvmKt.composed(fillElement, new ToggleableKt$toggleable$2(z, z8, role, (Function1) rememberedValue)), 44, 0.0f, 2), 16, 6);
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
                    i5 = composerImpl.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m91paddingVpY3zN4);
                    ComposeUiNode.Companion.getClass();
                    boolean z9 = z8;
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(layoutNode$Companion$Constructor$12);
                    } else {
                        composerImpl.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetMeasurePolicy;
                    AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, composeUiNode$Companion$SetModifier$14);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$15);
                    composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (!composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i5))) {
                        Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$1);
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$16 = ComposeUiNode.Companion.SetModifier;
                    AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, composeUiNode$Companion$SetModifier$16);
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    composerImpl.startReplaceGroup(1368758234);
                    if (str5 != null) {
                        Modifier m107width3ABfNKs = SizeKt.m107width3ABfNKs(26);
                        MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                        int i10 = composerImpl.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
                        Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, m107width3ABfNKs);
                        composerImpl.startReusableNode();
                        if (composerImpl.inserting) {
                            composerImpl.createNode(layoutNode$Companion$Constructor$12);
                        } else {
                            composerImpl.useNode();
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$14);
                        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$15);
                        if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i10))) {
                            Scale$$ExternalSyntheticOutline0.m(i10, composerImpl, i10, composeUiNode$Companion$SetModifier$1);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, composeUiNode$Companion$SetModifier$16);
                        Color2 = ColorKt.Color(Color.m319getRedimpl(r6), Color.m318getGreenimpl(r6), Color.m316getBlueimpl(r6), f2, Color.m317getColorSpaceimpl(theme2.accent));
                        f = f2;
                        theme = theme2;
                        composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$1;
                        layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$12;
                        z5 = z9;
                        composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$14;
                        companion = companion2;
                        Dimension.m657SFIcon_UE9MAk(str5, null, 22, Color2, null, composerImpl, ((i8 >> 15) & 14) | 384, 18);
                        z6 = true;
                        composerImpl.end(true);
                        i6 = 12;
                        OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(12));
                    } else {
                        f = f2;
                        theme = theme2;
                        composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$1;
                        layoutNode$Companion$Constructor$1 = layoutNode$Companion$Constructor$12;
                        composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$14;
                        companion = companion2;
                        z5 = z9;
                        z6 = true;
                        i6 = 12;
                    }
                    composerImpl.end(false);
                    Modifier.Companion companion3 = companion;
                    Modifier weight = rowScopeInstance.weight(companion3, 1.0f, z6);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl, 0);
                    i7 = composerImpl.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
                    Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl, weight);
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, composeUiNode$Companion$SetModifier$13);
                    AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$15);
                    if (!composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i7))) {
                        Scale$$ExternalSyntheticOutline0.m(i7, composerImpl, i7, composeUiNode$Companion$SetModifier$12);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier3, composeUiNode$Companion$SetModifier$16);
                    TextStyle system = ImageLoaders.system(15, null, false, composerImpl, 6);
                    Color = ColorKt.Color(Color.m319getRedimpl(r0), Color.m318getGreenimpl(r0), Color.m316getBlueimpl(r0), f, Color.m317getColorSpaceimpl(theme.textPrimary));
                    TextKt.m227Text4IGK_g(str, null, Color, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, system, composerImpl, i8 & 14, 3120, 55290);
                    composerImpl.startReplaceGroup(909102732);
                    composerImpl.end(false);
                    composerImpl.end(true);
                    OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(i6));
                    ThemedSwitch(z, null, z5, composerImpl, ((i8 >> 3) & 14) | 48 | ((i8 >> 9) & 7168), 4);
                    composerImpl.end(true);
                    str6 = null;
                    modifier2 = companion3;
                    z7 = z5;
                    str7 = str5;
                } else {
                    composerImpl.skipToGroupEnd();
                    modifier2 = modifier;
                    str7 = str4;
                    z7 = z3;
                    str6 = str2;
                }
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.block = new ListsKt$$ExternalSyntheticLambda19(str, z, onCheckedChange, modifier2, str6, str7, z7, i, i2);
                    return;
                }
                return;
            }
            z3 = z2;
            if ((599187 & i8) == 599186) {
            }
            Modifier.Companion companion22 = Modifier.Companion.$$INSTANCE;
            if (i9 != 0) {
            }
            if (i4 != 0) {
            }
            Theme theme22 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            if (z8) {
            }
            FillElement fillElement2 = SizeKt.FillWholeMaxWidth;
            Role role2 = new Role(2);
            composerImpl.startReplaceGroup(1760082542);
            if ((i8 & 896) == 256) {
            }
            rememberedValue = composerImpl.rememberedValue();
            if (!z4) {
            }
            rememberedValue = new DspPartsKt$$ExternalSyntheticLambda1(2, onCheckedChange);
            composerImpl.updateRememberedValue(rememberedValue);
            composerImpl.end(false);
            Modifier m91paddingVpY3zN42 = OffsetKt.m91paddingVpY3zN4(SizeKt.m99heightInVpY3zN4$default(Actual_jvmKt.composed(fillElement2, new ToggleableKt$toggleable$2(z, z8, role2, (Function1) rememberedValue)), 44, 0.0f, 2), 16, 6);
            RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
            i5 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope4 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier4 = Actual_jvmKt.materializeModifier(composerImpl, m91paddingVpY3zN42);
            ComposeUiNode.Companion.getClass();
            boolean z92 = z8;
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$122 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$142 = ComposeUiNode.Companion.SetMeasurePolicy;
            AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$142);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$152 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope4, composeUiNode$Companion$SetModifier$152);
            composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (!composerImpl.inserting) {
            }
            Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$162 = ComposeUiNode.Companion.SetModifier;
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier4, composeUiNode$Companion$SetModifier$162);
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            composerImpl.startReplaceGroup(1368758234);
            if (str5 != null) {
            }
            composerImpl.end(false);
            Modifier.Companion companion32 = companion;
            Modifier weight2 = rowScopeInstance2.weight(companion32, 1.0f, z6);
            ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl, 0);
            i7 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope32 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier32 = Actual_jvmKt.materializeModifier(composerImpl, weight2);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
            }
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$13);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope32, composeUiNode$Companion$SetModifier$152);
            if (!composerImpl.inserting) {
            }
            Scale$$ExternalSyntheticOutline0.m(i7, composerImpl, i7, composeUiNode$Companion$SetModifier$12);
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier32, composeUiNode$Companion$SetModifier$162);
            TextStyle system2 = ImageLoaders.system(15, null, false, composerImpl, 6);
            Color = ColorKt.Color(Color.m319getRedimpl(r0), Color.m318getGreenimpl(r0), Color.m316getBlueimpl(r0), f, Color.m317getColorSpaceimpl(theme.textPrimary));
            TextKt.m227Text4IGK_g(str, null, Color, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, system2, composerImpl, i8 & 14, 3120, 55290);
            composerImpl.startReplaceGroup(909102732);
            composerImpl.end(false);
            composerImpl.end(true);
            OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(i6));
            ThemedSwitch(z, null, z5, composerImpl, ((i8 >> 3) & 14) | 48 | ((i8 >> 9) & 7168), 4);
            composerImpl.end(true);
            str6 = null;
            modifier2 = companion32;
            z7 = z5;
            str7 = str5;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        str4 = str3;
        i4 = i2 & 64;
        if (i4 == 0) {
        }
        z3 = z2;
        if ((599187 & i8) == 599186) {
        }
        Modifier.Companion companion222 = Modifier.Companion.$$INSTANCE;
        if (i9 != 0) {
        }
        if (i4 != 0) {
        }
        Theme theme222 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
        if (z8) {
        }
        FillElement fillElement22 = SizeKt.FillWholeMaxWidth;
        Role role22 = new Role(2);
        composerImpl.startReplaceGroup(1760082542);
        if ((i8 & 896) == 256) {
        }
        rememberedValue = composerImpl.rememberedValue();
        if (!z4) {
        }
        rememberedValue = new DspPartsKt$$ExternalSyntheticLambda1(2, onCheckedChange);
        composerImpl.updateRememberedValue(rememberedValue);
        composerImpl.end(false);
        Modifier m91paddingVpY3zN422 = OffsetKt.m91paddingVpY3zN4(SizeKt.m99heightInVpY3zN4$default(Actual_jvmKt.composed(fillElement22, new ToggleableKt$toggleable$2(z, z8, role22, (Function1) rememberedValue)), 44, 0.0f, 2), 16, 6);
        RowMeasurePolicy rowMeasurePolicy22 = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
        i5 = composerImpl.compoundKeyHash;
        PersistentCompositionLocalMap currentCompositionLocalScope42 = composerImpl.currentCompositionLocalScope();
        Modifier materializeModifier42 = Actual_jvmKt.materializeModifier(composerImpl, m91paddingVpY3zN422);
        ComposeUiNode.Companion.getClass();
        boolean z922 = z8;
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1222 = ComposeUiNode.Companion.Constructor;
        composerImpl.startReusableNode();
        if (composerImpl.inserting) {
        }
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1422 = ComposeUiNode.Companion.SetMeasurePolicy;
        AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy22, composeUiNode$Companion$SetModifier$1422);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1522 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope42, composeUiNode$Companion$SetModifier$1522);
        composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
        if (!composerImpl.inserting) {
        }
        Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$1);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1622 = ComposeUiNode.Companion.SetModifier;
        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier42, composeUiNode$Companion$SetModifier$1622);
        RowScopeInstance rowScopeInstance22 = RowScopeInstance.INSTANCE;
        composerImpl.startReplaceGroup(1368758234);
        if (str5 != null) {
        }
        composerImpl.end(false);
        Modifier.Companion companion322 = companion;
        Modifier weight22 = rowScopeInstance22.weight(companion322, 1.0f, z6);
        ColumnMeasurePolicy columnMeasurePolicy22 = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl, 0);
        i7 = composerImpl.compoundKeyHash;
        PersistentCompositionLocalMap currentCompositionLocalScope322 = composerImpl.currentCompositionLocalScope();
        Modifier materializeModifier322 = Actual_jvmKt.materializeModifier(composerImpl, weight22);
        composerImpl.startReusableNode();
        if (composerImpl.inserting) {
        }
        AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy22, composeUiNode$Companion$SetModifier$13);
        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope322, composeUiNode$Companion$SetModifier$1522);
        if (!composerImpl.inserting) {
        }
        Scale$$ExternalSyntheticOutline0.m(i7, composerImpl, i7, composeUiNode$Companion$SetModifier$12);
        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier322, composeUiNode$Companion$SetModifier$1622);
        TextStyle system22 = ImageLoaders.system(15, null, false, composerImpl, 6);
        Color = ColorKt.Color(Color.m319getRedimpl(r0), Color.m318getGreenimpl(r0), Color.m316getBlueimpl(r0), f, Color.m317getColorSpaceimpl(theme.textPrimary));
        TextKt.m227Text4IGK_g(str, null, Color, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, system22, composerImpl, i8 & 14, 3120, 55290);
        composerImpl.startReplaceGroup(909102732);
        composerImpl.end(false);
        composerImpl.end(true);
        OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(i6));
        ThemedSwitch(z, null, z5, composerImpl, ((i8 >> 3) & 14) | 48 | ((i8 >> 9) & 7168), 4);
        composerImpl.end(true);
        str6 = null;
        modifier2 = companion322;
        z7 = z5;
        str7 = str5;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    public static void plainHeader$default(LazyListIntervalContent lazyListIntervalContent, String title, String str) {
        Intrinsics.checkNotNullParameter(lazyListIntervalContent, "<this>");
        Intrinsics.checkNotNullParameter(title, "title");
        ComposableLambdaImpl composableLambdaImpl = new ComposableLambdaImpl(847335785, new ListsKt$ThemedRow$1(title, 7, null), true);
        ArrayList arrayList = lazyListIntervalContent._headerIndexes;
        if (arrayList == null) {
            arrayList = new ArrayList();
            lazyListIntervalContent._headerIndexes = arrayList;
        }
        arrayList.add(Integer.valueOf(lazyListIntervalContent.intervals.limit));
        lazyListIntervalContent.item(str, "plainHeader", composableLambdaImpl);
    }

    /* renamed from: plainItems-2lqI77k$default, reason: not valid java name */
    public static void m696plainItems2lqI77k$default(LazyListIntervalContent plainItems, final List items, Function2 function2, final ComposableLambdaImpl composableLambdaImpl) {
        Intrinsics.checkNotNullParameter(plainItems, "$this$plainItems");
        Intrinsics.checkNotNullParameter(items, "items");
        int size = items.size();
        ListsKt$sectionItems$$inlined$itemsIndexed$1 listsKt$sectionItems$$inlined$itemsIndexed$1 = new ListsKt$sectionItems$$inlined$itemsIndexed$1(function2, items, 1);
        ListsKt$sectionItems$$inlined$itemsIndexed$2 listsKt$sectionItems$$inlined$itemsIndexed$2 = new ListsKt$sectionItems$$inlined$itemsIndexed$2(2, items);
        final float f = ListHorizontalInset;
        plainItems.items(size, listsKt$sectionItems$$inlined$itemsIndexed$1, listsKt$sectionItems$$inlined$itemsIndexed$2, new ComposableLambdaImpl(-1091073711, new Function4() { // from class: com.sonora.player.ui.common.ListsKt$plainItems-2lqI77k$$inlined$itemsIndexed$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                int i;
                LazyItemScopeImpl lazyItemScopeImpl = (LazyItemScopeImpl) obj;
                int intValue = ((Number) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) obj3;
                int intValue2 = ((Number) obj4).intValue();
                if ((intValue2 & 6) == 0) {
                    i = (composerImpl.changed(lazyItemScopeImpl) ? 4 : 2) | intValue2;
                } else {
                    i = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i |= composerImpl.changed(intValue) ? 32 : 16;
                }
                if ((i & 147) == 146 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    Object obj5 = items.get(intValue);
                    int i2 = i & 126;
                    composerImpl.startReplaceGroup(1226749222);
                    FillElement fillElement = SizeKt.FillWholeMaxWidth;
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl, 0);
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
                    AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i3))) {
                        Scale$$ExternalSyntheticOutline0.m(i3, composerImpl, i3, composeUiNode$Companion$SetModifier$1);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
                    composableLambdaImpl.invoke(Integer.valueOf(intValue), obj5, composerImpl, Integer.valueOf((i2 >> 3) & 14));
                    DurationKt.m732ThemedDividerrAjV9yQ(null, f, composerImpl, 0, 1);
                    composerImpl.end(true);
                    composerImpl.end(false);
                }
                return Unit.INSTANCE;
            }
        }, true));
    }

    public static void section$default(LazyListIntervalContent lazyListIntervalContent, String str, String str2, String str3, Function2 content, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        Intrinsics.checkNotNullParameter(lazyListIntervalContent, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        lazyListIntervalContent.item(str3, "section", new ComposableLambdaImpl(1442531363, new ListsKt$section$1(true, str, str2, content), true));
    }

    public static final void sectionItems(LazyListIntervalContent lazyListIntervalContent, List items, String str, String str2, Function2 function2, ComposableLambdaImpl composableLambdaImpl) {
        Intrinsics.checkNotNullParameter(lazyListIntervalContent, "<this>");
        Intrinsics.checkNotNullParameter(items, "items");
        if (items.isEmpty()) {
            return;
        }
        if (str != null) {
            LazyListIntervalContent.item$default(lazyListIntervalContent, null, "sectionHeader", new ComposableLambdaImpl(-1598617733, new ListsKt$sectionItems$1(str, 0), true), 1);
        }
        lazyListIntervalContent.items(items.size(), function2 != null ? new ListsKt$sectionItems$$inlined$itemsIndexed$1(function2, items, 0) : null, new ListsKt$sectionItems$$inlined$itemsIndexed$2(0, items), new ComposableLambdaImpl(-1091073711, new ListsKt$sectionItems$$inlined$itemsIndexed$3(items, items, composableLambdaImpl, 0), true));
        LazyListIntervalContent.item$default(lazyListIntervalContent, null, "sectionFooter", new ComposableLambdaImpl(1669531277, new ListsKt$sectionItems$1(str2, 1), true), 1);
    }
}
