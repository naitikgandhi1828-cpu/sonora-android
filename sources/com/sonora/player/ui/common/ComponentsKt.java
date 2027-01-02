package com.sonora.player.ui.common;

import android.graphics.Bitmap;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.Arrangement$Top$1;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.LaunchedEffectImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableDoubleState;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.media3.extractor.ts.TsUtil;
import androidx.tracing.Trace;
import coil.ImageLoaders;
import coil.size.Dimension;
import coil.util.Contexts;
import coil.util.Lifecycles;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.App;
import com.sonora.player.library.ArtworkStore;
import com.sonora.player.library.Track;
import com.sonora.player.ui.browse.RootViewKt$TabLifecycle$lambda$53$lambda$52$$inlined$onDispose$1;
import com.sonora.player.ui.dsp.DspPartsKt$$ExternalSyntheticLambda5;
import com.sonora.player.ui.dsp.DspPartsKt$$ExternalSyntheticLambda8;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedDoubleRange;
import kotlin.time.DurationKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public abstract class ComponentsKt {
    public static final double[] PlayingIndicatorOffsets = {0.0d, 0.66d, 1.33d};
    public static final PaddingValuesImpl TrackRowPadding;

    static {
        float f = 16;
        float f2 = 5;
        TrackRowPadding = new PaddingValuesImpl(f, f2, f, f2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0065  */
    /* renamed from: ArtworkImage-vz2T9sI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m685ArtworkImagevz2T9sI(AndroidImageBitmap androidImageBitmap, Modifier modifier, float f, float f2, String str, ComposerImpl composerImpl, int i, int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        String str2;
        boolean z;
        Object rememberedValue;
        int i5;
        long Color;
        boolean z2;
        ComposerImpl composerImpl2;
        RecomposeScopeImpl endRestartGroup;
        composerImpl.startRestartGroup(1789090566);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changedInstance(androidImageBitmap) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= composerImpl.changed(modifier2) ? 32 : 16;
            if ((i & 384) == 0) {
                i3 |= composerImpl.changed(f) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i3 |= composerImpl.changed(f2) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                str2 = str;
                i3 |= composerImpl.changed(str2) ? 16384 : 8192;
                if ((i3 & 9363) == 9362 || !composerImpl.getSkipping()) {
                    Modifier modifier3 = i6 != 0 ? Modifier.Companion.$$INSTANCE : modifier2;
                    String str3 = i4 != 0 ? "music.note" : str2;
                    Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                    composerImpl.startReplaceGroup(657772067);
                    z = (i3 & 7168) == 2048;
                    rememberedValue = composerImpl.rememberedValue();
                    if (!z || rememberedValue == Composer$Companion.Empty) {
                        rememberedValue = RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(f2);
                        composerImpl.updateRememberedValue(rememberedValue);
                    }
                    RoundedCornerShape roundedCornerShape = (RoundedCornerShape) rememberedValue;
                    composerImpl.end(false);
                    Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(ClipKt.clip(!Float.isNaN(f) ? SizeKt.m103size3ABfNKs(modifier3, f) : modifier3, roundedCornerShape), theme.surfaceElevated, ColorKt.RectangleShape);
                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                    i5 = composerImpl.compoundKeyHash;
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
                    if (!composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i5))) {
                        Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$1);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
                    if (androidImageBitmap != null) {
                        composerImpl.startReplaceGroup(-579128612);
                        ImageKt.m33Image5hnEew(androidImageBitmap, SizeKt.FillWholeMaxSize, ContentScale.Companion.Crop, 0, composerImpl, (i3 & 14) | 25008, 232);
                        composerImpl.end(false);
                        z2 = true;
                        modifier2 = modifier3;
                        composerImpl2 = composerImpl;
                    } else {
                        composerImpl.startReplaceGroup(-578964715);
                        float f3 = !Float.isNaN(f) ? 0.42f * f : 40;
                        Color = ColorKt.Color(Color.m319getRedimpl(r3), Color.m318getGreenimpl(r3), Color.m316getBlueimpl(r3), 0.6f, Color.m317getColorSpaceimpl(theme.textSecondary));
                        z2 = true;
                        float f4 = f3;
                        modifier2 = modifier3;
                        composerImpl2 = composerImpl;
                        Dimension.m657SFIcon_UE9MAk(str3, null, f4, Color, null, composerImpl, (i3 >> 12) & 14, 18);
                        composerImpl2.end(false);
                    }
                    composerImpl2.end(z2);
                    str2 = str3;
                } else {
                    composerImpl.skipToGroupEnd();
                }
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.block = new DspPartsKt$$ExternalSyntheticLambda5(androidImageBitmap, modifier2, f, f2, str2, i, i2);
                    return;
                }
                return;
            }
            str2 = str;
            if ((i3 & 9363) == 9362) {
            }
            if (i6 != 0) {
            }
            if (i4 != 0) {
            }
            Theme theme2 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            composerImpl.startReplaceGroup(657772067);
            if ((i3 & 7168) == 2048) {
            }
            rememberedValue = composerImpl.rememberedValue();
            if (!z) {
            }
            rememberedValue = RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(f2);
            composerImpl.updateRememberedValue(rememberedValue);
            RoundedCornerShape roundedCornerShape2 = (RoundedCornerShape) rememberedValue;
            composerImpl.end(false);
            Modifier m34backgroundbw27NRU2 = ImageKt.m34backgroundbw27NRU(ClipKt.clip(!Float.isNaN(f) ? SizeKt.m103size3ABfNKs(modifier3, f) : modifier3, roundedCornerShape2), theme2.surfaceElevated, ColorKt.RectangleShape);
            MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
            i5 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, m34backgroundbw27NRU2);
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
            if (androidImageBitmap != null) {
            }
            composerImpl2.end(z2);
            str2 = str3;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        if ((i & 384) == 0) {
        }
        if ((i & 3072) == 0) {
        }
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        str2 = str;
        if ((i3 & 9363) == 9362) {
        }
        if (i6 != 0) {
        }
        if (i4 != 0) {
        }
        Theme theme22 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
        composerImpl.startReplaceGroup(657772067);
        if ((i3 & 7168) == 2048) {
        }
        rememberedValue = composerImpl.rememberedValue();
        if (!z) {
        }
        rememberedValue = RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(f2);
        composerImpl.updateRememberedValue(rememberedValue);
        RoundedCornerShape roundedCornerShape22 = (RoundedCornerShape) rememberedValue;
        composerImpl.end(false);
        Modifier m34backgroundbw27NRU22 = ImageKt.m34backgroundbw27NRU(ClipKt.clip(!Float.isNaN(f) ? SizeKt.m103size3ABfNKs(modifier3, f) : modifier3, roundedCornerShape22), theme22.surfaceElevated, ColorKt.RectangleShape);
        MeasurePolicy maybeCachedBoxMeasurePolicy22 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
        i5 = composerImpl.compoundKeyHash;
        PersistentCompositionLocalMap currentCompositionLocalScope22 = composerImpl.currentCompositionLocalScope();
        Modifier materializeModifier22 = Actual_jvmKt.materializeModifier(composerImpl, m34backgroundbw27NRU22);
        ComposeUiNode.Companion.getClass();
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$122 = ComposeUiNode.Companion.Constructor;
        composerImpl.startReusableNode();
        if (composerImpl.inserting) {
        }
        AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy22, ComposeUiNode.Companion.SetMeasurePolicy);
        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope22, ComposeUiNode.Companion.SetResolvedCompositionLocals);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$122 = ComposeUiNode.Companion.SetCompositeKeyHash;
        if (!composerImpl.inserting) {
        }
        Scale$$ExternalSyntheticOutline0.m(i5, composerImpl, i5, composeUiNode$Companion$SetModifier$122);
        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier22, ComposeUiNode.Companion.SetModifier);
        if (androidImageBitmap != null) {
        }
        composerImpl2.end(z2);
        str2 = str3;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0082  */
    /* renamed from: ArtworkView-1yyLQnY, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m686ArtworkView1yyLQnY(float f, float f2, int i, int i2, ComposerImpl composerImpl, Modifier modifier, String str, String str2, boolean z) {
        int i3;
        boolean z2;
        int i4;
        String str3;
        Modifier modifier2;
        String str4;
        RecomposeScopeImpl endRestartGroup;
        composerImpl.startRestartGroup(22834049);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerImpl.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerImpl.changed(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerImpl.changed(f2) ? 2048 : 1024;
        }
        int i6 = i2 & 16;
        if (i6 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            z2 = z;
            i3 |= composerImpl.changed(z2) ? 16384 : 8192;
            i4 = i2 & 32;
            if (i4 == 0) {
                i3 |= 196608;
            } else if ((196608 & i) == 0) {
                str3 = str2;
                i3 |= composerImpl.changed(str3) ? 131072 : 65536;
                if ((74899 & i3) == 74898 || !composerImpl.getSkipping()) {
                    Modifier modifier3 = i5 != 0 ? Modifier.Companion.$$INSTANCE : modifier;
                    boolean z3 = i6 != 0 ? true : z2;
                    String str5 = i4 != 0 ? "music.note" : str3;
                    m685ArtworkImagevz2T9sI(rememberArtwork(str, z3, composerImpl, (i3 & 14) | ((i3 >> 9) & 112)), modifier3, f, f2, str5, composerImpl, (i3 & 8176) | ((i3 >> 3) & 57344), 0);
                    modifier2 = modifier3;
                    z2 = z3;
                    str4 = str5;
                } else {
                    composerImpl.skipToGroupEnd();
                    modifier2 = modifier;
                    str4 = str3;
                }
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.block = new ComponentsKt$$ExternalSyntheticLambda3(str, modifier2, f, f2, z2, str4, i, i2);
                    return;
                }
                return;
            }
            str3 = str2;
            if ((74899 & i3) == 74898) {
            }
            if (i5 != 0) {
            }
            if (i6 != 0) {
            }
            if (i4 != 0) {
            }
            m685ArtworkImagevz2T9sI(rememberArtwork(str, z3, composerImpl, (i3 & 14) | ((i3 >> 9) & 112)), modifier3, f, f2, str5, composerImpl, (i3 & 8176) | ((i3 >> 3) & 57344), 0);
            modifier2 = modifier3;
            z2 = z3;
            str4 = str5;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        z2 = z;
        i4 = i2 & 32;
        if (i4 == 0) {
        }
        str3 = str2;
        if ((74899 & i3) == 74898) {
        }
        if (i5 != 0) {
        }
        if (i6 != 0) {
        }
        if (i4 != 0) {
        }
        m685ArtworkImagevz2T9sI(rememberArtwork(str, z3, composerImpl, (i3 & 14) | ((i3 >> 9) & 112)), modifier3, f, f2, str5, composerImpl, (i3 & 8176) | ((i3 >> 3) & 57344), 0);
        modifier2 = modifier3;
        z2 = z3;
        str4 = str5;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    public static final void Chip(String title, boolean z, Modifier modifier, Function0 action, ComposerImpl composerImpl, int i) {
        int i2;
        Modifier modifier2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(action, "action");
        composerImpl.startRestartGroup(228688809);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(title) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(z) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if ((i & 3072) == 0) {
            i3 |= composerImpl.changedInstance(action) ? 2048 : 1024;
        }
        int i4 = i3;
        if ((i4 & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            TextKt.m227Text4IGK_g(title, OffsetKt.m91paddingVpY3zN4(ImageKt.m38clickableXHw0xAI$default(ImageKt.m34backgroundbw27NRU(ClipKt.clip(companion, RoundedCornerShapeKt.CircleShape), z ? theme.accent : theme.surfaceElevated, ColorKt.RectangleShape), false, null, new Role(0), action, 3), 13, 7), z ? Contexts.m665getContentOnTop8_81llA(theme.accent) : theme.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(13, z ? FontWeight.SemiBold : FontWeight.Normal, false, composerImpl, 4), composerImpl, i4 & 14, 3072, 57336);
            modifier2 = companion;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new DspPartsKt$$ExternalSyntheticLambda8(title, z, modifier2, action, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x020f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void EmptyStateView(String str, String str2, String message, Modifier modifier, String str3, Function0 function0, ComposerImpl composerImpl, int i, int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        String str4;
        int i5;
        Function0 function02;
        int i6;
        Modifier.Companion companion;
        String str5;
        Function0 function03;
        Theme theme;
        int i7;
        long Color;
        FontWeight fontWeight;
        String str6;
        Modifier modifier3;
        RecomposeScopeImpl endRestartGroup;
        Intrinsics.checkNotNullParameter(message, "message");
        composerImpl.startRestartGroup(-76219747);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerImpl.changed(message) ? 256 : 128;
        }
        int i8 = i2 & 8;
        if (i8 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            modifier2 = modifier;
            i3 |= composerImpl.changed(modifier2) ? 2048 : 1024;
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                str4 = str3;
                i3 |= composerImpl.changed(str4) ? 16384 : 8192;
                i5 = i2 & 32;
                if (i5 != 0) {
                    i3 |= 196608;
                } else if ((196608 & i) == 0) {
                    function02 = function0;
                    i3 |= composerImpl.changedInstance(function02) ? 131072 : 65536;
                    i6 = i3;
                    if ((i6 & 74899) == 74898 || !composerImpl.getSkipping()) {
                        companion = Modifier.Companion.$$INSTANCE;
                        Modifier modifier4 = i8 == 0 ? companion : modifier2;
                        str5 = i4 == 0 ? null : str4;
                        function03 = i5 == 0 ? null : function02;
                        theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                        float f = 40;
                        Modifier m92paddingVpY3zN4$default = OffsetKt.m92paddingVpY3zN4$default(modifier4.then(SizeKt.FillWholeMaxSize), 0.0f, f, 1);
                        ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Center, Alignment.Companion.CenterHorizontally, composerImpl, 54);
                        i7 = composerImpl.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                        Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, m92paddingVpY3zN4$default);
                        ComposeUiNode.Companion.getClass();
                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                        composerImpl.startReusableNode();
                        if (composerImpl.inserting) {
                            composerImpl.useNode();
                        } else {
                            composerImpl.createNode(layoutNode$Companion$Constructor$1);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                        if (!composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i7))) {
                            Scale$$ExternalSyntheticOutline0.m(i7, composerImpl, i7, composeUiNode$Companion$SetModifier$1);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
                        Color = ColorKt.Color(Color.m319getRedimpl(r0), Color.m318getGreenimpl(r0), Color.m316getBlueimpl(r0), 0.7f, Color.m317getColorSpaceimpl(theme.accent));
                        Modifier modifier5 = modifier4;
                        Dimension.m657SFIcon_UE9MAk(str, null, 54, Color, null, composerImpl, (i6 & 14) | 384, 18);
                        float f2 = 14;
                        OffsetKt.Spacer(composerImpl, SizeKt.m97height3ABfNKs(companion, f2));
                        fontWeight = FontWeight.SemiBold;
                        TextKt.m227Text4IGK_g(str2, OffsetKt.m92paddingVpY3zN4$default(companion, 24, 0.0f, 2), theme.textPrimary, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 0, false, 0, 0, null, ImageLoaders.system(18, fontWeight, false, composerImpl, 4), composerImpl, ((i6 >> 3) & 14) | 48, 0, 65016);
                        OffsetKt.Spacer(composerImpl, SizeKt.m97height3ABfNKs(companion, f2));
                        TextKt.m227Text4IGK_g(message, OffsetKt.m92paddingVpY3zN4$default(companion, f, 0.0f, 2), theme.textSecondary, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 0, false, 0, 0, null, ImageLoaders.system(14, null, false, composerImpl, 6), composerImpl, ((i6 >> 6) & 14) | 48, 0, 65016);
                        composerImpl.startReplaceGroup(-155273770);
                        if (str5 != null && function03 != null) {
                            OffsetKt.Spacer(composerImpl, SizeKt.m97height3ABfNKs(companion, 18));
                            TextStyle system = ImageLoaders.system(15, fontWeight, false, composerImpl, 4);
                            long j = theme.accent;
                            TextKt.m227Text4IGK_g(str5, OffsetKt.m91paddingVpY3zN4(ImageKt.m38clickableXHw0xAI$default(ImageKt.m34backgroundbw27NRU(ClipKt.clip(companion, RoundedCornerShapeKt.CircleShape), j, ColorKt.RectangleShape), false, null, new Role(0), function03, 3), 22, 11), Contexts.m665getContentOnTop8_81llA(j), 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, system, composerImpl, (i6 >> 12) & 14, 3072, 57336);
                        }
                        composerImpl.end(false);
                        composerImpl.end(true);
                        str6 = str5;
                        function02 = function03;
                        modifier3 = modifier5;
                    } else {
                        composerImpl.skipToGroupEnd();
                        str6 = str4;
                        modifier3 = modifier2;
                    }
                    endRestartGroup = composerImpl.endRestartGroup();
                    if (endRestartGroup == null) {
                        endRestartGroup.block = new ListsKt$$ExternalSyntheticLambda9(str, str2, message, modifier3, str6, function02, i, i2);
                        return;
                    }
                    return;
                }
                function02 = function0;
                i6 = i3;
                if ((i6 & 74899) == 74898) {
                }
                companion = Modifier.Companion.$$INSTANCE;
                if (i8 == 0) {
                }
                if (i4 == 0) {
                }
                if (i5 == 0) {
                }
                theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                float f3 = 40;
                Modifier m92paddingVpY3zN4$default2 = OffsetKt.m92paddingVpY3zN4$default(modifier4.then(SizeKt.FillWholeMaxSize), 0.0f, f3, 1);
                ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.Center, Alignment.Companion.CenterHorizontally, composerImpl, 54);
                i7 = composerImpl.compoundKeyHash;
                PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
                Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, m92paddingVpY3zN4$default2);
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
                Scale$$ExternalSyntheticOutline0.m(i7, composerImpl, i7, composeUiNode$Companion$SetModifier$12);
                AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, ComposeUiNode.Companion.SetModifier);
                Color = ColorKt.Color(Color.m319getRedimpl(r0), Color.m318getGreenimpl(r0), Color.m316getBlueimpl(r0), 0.7f, Color.m317getColorSpaceimpl(theme.accent));
                Modifier modifier52 = modifier4;
                Dimension.m657SFIcon_UE9MAk(str, null, 54, Color, null, composerImpl, (i6 & 14) | 384, 18);
                float f22 = 14;
                OffsetKt.Spacer(composerImpl, SizeKt.m97height3ABfNKs(companion, f22));
                fontWeight = FontWeight.SemiBold;
                TextKt.m227Text4IGK_g(str2, OffsetKt.m92paddingVpY3zN4$default(companion, 24, 0.0f, 2), theme.textPrimary, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 0, false, 0, 0, null, ImageLoaders.system(18, fontWeight, false, composerImpl, 4), composerImpl, ((i6 >> 3) & 14) | 48, 0, 65016);
                OffsetKt.Spacer(composerImpl, SizeKt.m97height3ABfNKs(companion, f22));
                TextKt.m227Text4IGK_g(message, OffsetKt.m92paddingVpY3zN4$default(companion, f3, 0.0f, 2), theme.textSecondary, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 0, false, 0, 0, null, ImageLoaders.system(14, null, false, composerImpl, 6), composerImpl, ((i6 >> 6) & 14) | 48, 0, 65016);
                composerImpl.startReplaceGroup(-155273770);
                if (str5 != null) {
                    OffsetKt.Spacer(composerImpl, SizeKt.m97height3ABfNKs(companion, 18));
                    TextStyle system2 = ImageLoaders.system(15, fontWeight, false, composerImpl, 4);
                    long j2 = theme.accent;
                    TextKt.m227Text4IGK_g(str5, OffsetKt.m91paddingVpY3zN4(ImageKt.m38clickableXHw0xAI$default(ImageKt.m34backgroundbw27NRU(ClipKt.clip(companion, RoundedCornerShapeKt.CircleShape), j2, ColorKt.RectangleShape), false, null, new Role(0), function03, 3), 22, 11), Contexts.m665getContentOnTop8_81llA(j2), 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, system2, composerImpl, (i6 >> 12) & 14, 3072, 57336);
                }
                composerImpl.end(false);
                composerImpl.end(true);
                str6 = str5;
                function02 = function03;
                modifier3 = modifier52;
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            str4 = str3;
            i5 = i2 & 32;
            if (i5 != 0) {
            }
            function02 = function0;
            i6 = i3;
            if ((i6 & 74899) == 74898) {
            }
            companion = Modifier.Companion.$$INSTANCE;
            if (i8 == 0) {
            }
            if (i4 == 0) {
            }
            if (i5 == 0) {
            }
            theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            float f32 = 40;
            Modifier m92paddingVpY3zN4$default22 = OffsetKt.m92paddingVpY3zN4$default(modifier4.then(SizeKt.FillWholeMaxSize), 0.0f, f32, 1);
            ColumnMeasurePolicy columnMeasurePolicy22 = ColumnKt.columnMeasurePolicy(Arrangement.Center, Alignment.Companion.CenterHorizontally, composerImpl, 54);
            i7 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope22 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier22 = Actual_jvmKt.materializeModifier(composerImpl, m92paddingVpY3zN4$default22);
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
            Scale$$ExternalSyntheticOutline0.m(i7, composerImpl, i7, composeUiNode$Companion$SetModifier$122);
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier22, ComposeUiNode.Companion.SetModifier);
            Color = ColorKt.Color(Color.m319getRedimpl(r0), Color.m318getGreenimpl(r0), Color.m316getBlueimpl(r0), 0.7f, Color.m317getColorSpaceimpl(theme.accent));
            Modifier modifier522 = modifier4;
            Dimension.m657SFIcon_UE9MAk(str, null, 54, Color, null, composerImpl, (i6 & 14) | 384, 18);
            float f222 = 14;
            OffsetKt.Spacer(composerImpl, SizeKt.m97height3ABfNKs(companion, f222));
            fontWeight = FontWeight.SemiBold;
            TextKt.m227Text4IGK_g(str2, OffsetKt.m92paddingVpY3zN4$default(companion, 24, 0.0f, 2), theme.textPrimary, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 0, false, 0, 0, null, ImageLoaders.system(18, fontWeight, false, composerImpl, 4), composerImpl, ((i6 >> 3) & 14) | 48, 0, 65016);
            OffsetKt.Spacer(composerImpl, SizeKt.m97height3ABfNKs(companion, f222));
            TextKt.m227Text4IGK_g(message, OffsetKt.m92paddingVpY3zN4$default(companion, f32, 0.0f, 2), theme.textSecondary, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 0, false, 0, 0, null, ImageLoaders.system(14, null, false, composerImpl, 6), composerImpl, ((i6 >> 6) & 14) | 48, 0, 65016);
            composerImpl.startReplaceGroup(-155273770);
            if (str5 != null) {
            }
            composerImpl.end(false);
            composerImpl.end(true);
            str6 = str5;
            function02 = function03;
            modifier3 = modifier522;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        str4 = str3;
        i5 = i2 & 32;
        if (i5 != 0) {
        }
        function02 = function0;
        i6 = i3;
        if ((i6 & 74899) == 74898) {
        }
        companion = Modifier.Companion.$$INSTANCE;
        if (i8 == 0) {
        }
        if (i4 == 0) {
        }
        if (i5 == 0) {
        }
        theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
        float f322 = 40;
        Modifier m92paddingVpY3zN4$default222 = OffsetKt.m92paddingVpY3zN4$default(modifier4.then(SizeKt.FillWholeMaxSize), 0.0f, f322, 1);
        ColumnMeasurePolicy columnMeasurePolicy222 = ColumnKt.columnMeasurePolicy(Arrangement.Center, Alignment.Companion.CenterHorizontally, composerImpl, 54);
        i7 = composerImpl.compoundKeyHash;
        PersistentCompositionLocalMap currentCompositionLocalScope222 = composerImpl.currentCompositionLocalScope();
        Modifier materializeModifier222 = Actual_jvmKt.materializeModifier(composerImpl, m92paddingVpY3zN4$default222);
        ComposeUiNode.Companion.getClass();
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1222 = ComposeUiNode.Companion.Constructor;
        composerImpl.startReusableNode();
        if (composerImpl.inserting) {
        }
        AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy222, ComposeUiNode.Companion.SetMeasurePolicy);
        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope222, ComposeUiNode.Companion.SetResolvedCompositionLocals);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1222 = ComposeUiNode.Companion.SetCompositeKeyHash;
        if (!composerImpl.inserting) {
        }
        Scale$$ExternalSyntheticOutline0.m(i7, composerImpl, i7, composeUiNode$Companion$SetModifier$1222);
        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier222, ComposeUiNode.Companion.SetModifier);
        Color = ColorKt.Color(Color.m319getRedimpl(r0), Color.m318getGreenimpl(r0), Color.m316getBlueimpl(r0), 0.7f, Color.m317getColorSpaceimpl(theme.accent));
        Modifier modifier5222 = modifier4;
        Dimension.m657SFIcon_UE9MAk(str, null, 54, Color, null, composerImpl, (i6 & 14) | 384, 18);
        float f2222 = 14;
        OffsetKt.Spacer(composerImpl, SizeKt.m97height3ABfNKs(companion, f2222));
        fontWeight = FontWeight.SemiBold;
        TextKt.m227Text4IGK_g(str2, OffsetKt.m92paddingVpY3zN4$default(companion, 24, 0.0f, 2), theme.textPrimary, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 0, false, 0, 0, null, ImageLoaders.system(18, fontWeight, false, composerImpl, 4), composerImpl, ((i6 >> 3) & 14) | 48, 0, 65016);
        OffsetKt.Spacer(composerImpl, SizeKt.m97height3ABfNKs(companion, f2222));
        TextKt.m227Text4IGK_g(message, OffsetKt.m92paddingVpY3zN4$default(companion, f322, 0.0f, 2), theme.textSecondary, 0L, null, null, null, 0L, null, new TextAlign(3), 0L, 0, false, 0, 0, null, ImageLoaders.system(14, null, false, composerImpl, 6), composerImpl, ((i6 >> 6) & 14) | 48, 0, 65016);
        composerImpl.startReplaceGroup(-155273770);
        if (str5 != null) {
        }
        composerImpl.end(false);
        composerImpl.end(true);
        str6 = str5;
        function02 = function03;
        modifier3 = modifier5222;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x019a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void LabeledSlider(final String str, final double d, final Function1 onValueChange, final ClosedDoubleRange closedDoubleRange, Modifier modifier, double d2, boolean z, final Function1 function1, Function0 function0, ComposerImpl composerImpl, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        int i5;
        boolean z2;
        int i6;
        int i7;
        Function0 function02;
        int i8;
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1;
        int i9;
        boolean z3;
        Modifier modifier3;
        boolean z4;
        final Modifier modifier4;
        final double d3;
        final boolean z5;
        final Function0 function03;
        RecomposeScopeImpl endRestartGroup;
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        composerImpl.startRestartGroup(1737509176);
        if ((i & 6) == 0) {
            i3 = (composerImpl.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changed(d) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerImpl.changedInstance(onValueChange) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerImpl.changed(closedDoubleRange) ? 2048 : 1024;
        }
        int i10 = i2 & 16;
        if (i10 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            modifier2 = modifier;
            i3 |= composerImpl.changed(modifier2) ? 16384 : 8192;
            i4 = i2 & 32;
            if (i4 == 0) {
                i3 |= 196608;
            } else if ((196608 & i) == 0) {
                i3 |= composerImpl.changed(d2) ? 131072 : 65536;
            }
            i5 = i2 & 64;
            if (i5 == 0) {
                i3 |= 1572864;
                z2 = z;
            } else {
                z2 = z;
                if ((i & 1572864) == 0) {
                    i3 |= composerImpl.changed(z2) ? 1048576 : 524288;
                }
            }
            if ((i & 12582912) == 0) {
                i3 |= composerImpl.changedInstance(function1) ? 8388608 : 4194304;
            }
            i6 = i2 & 256;
            if (i6 == 0) {
                i3 |= 100663296;
            } else if ((100663296 & i) == 0) {
                i3 |= composerImpl.changedInstance(function0) ? 67108864 : 33554432;
                i7 = i3;
                if ((i7 & 38347923) == 38347922 || !composerImpl.getSkipping()) {
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    Modifier modifier5 = i10 != 0 ? companion : modifier2;
                    double d4 = i4 != 0 ? 0.0d : d2;
                    boolean z6 = i5 != 0 ? true : z2;
                    function02 = i6 != 0 ? null : function0;
                    Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                    Modifier then = modifier5.then(SizeKt.FillWholeMaxWidth);
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl, 0);
                    i8 = composerImpl.compoundKeyHash;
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
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetMeasurePolicy;
                    AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy, composeUiNode$Companion$SetModifier$12);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$13);
                    composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    Modifier modifier6 = modifier5;
                    if (!composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i8))) {
                        Scale$$ExternalSyntheticOutline0.m(i8, composerImpl, i8, composeUiNode$Companion$SetModifier$1);
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetModifier;
                    AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, composeUiNode$Companion$SetModifier$14);
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
                    i9 = composerImpl.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
                    Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl, companion);
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy, composeUiNode$Companion$SetModifier$12);
                    AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$13);
                    if (!composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i9))) {
                        Scale$$ExternalSyntheticOutline0.m(i9, composerImpl, i9, composeUiNode$Companion$SetModifier$1);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier2, composeUiNode$Companion$SetModifier$14);
                    TextKt.m227Text4IGK_g(str, RowScopeInstance.INSTANCE.weight(companion, 1.0f, true), theme.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(13, FontWeight.Medium, false, composerImpl, 4), composerImpl, i7 & 14, 3120, 55288);
                    OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(8));
                    TextKt.m227Text4IGK_g((String) function1.invoke(Double.valueOf(d)), null, theme.accent, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(12, null, true, composerImpl, 2), composerImpl, 0, 3072, 57338);
                    composerImpl.startReplaceGroup(-463227160);
                    if (function02 != null) {
                        Modifier m38clickableXHw0xAI$default = ImageKt.m38clickableXHw0xAI$default(ClipKt.clip(SizeKt.m103size3ABfNKs(OffsetKt.m94paddingqDBjuR0$default(companion, 4, 0.0f, 0.0f, 0.0f, 14), 28), RoundedCornerShapeKt.CircleShape), false, null, new Role(0), function02, 3);
                        MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                        int i11 = composerImpl.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl.currentCompositionLocalScope();
                        Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl, m38clickableXHw0xAI$default);
                        composerImpl.startReusableNode();
                        if (composerImpl.inserting) {
                            composerImpl.createNode(layoutNode$Companion$Constructor$1);
                        } else {
                            composerImpl.useNode();
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl, maybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$12);
                        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$13);
                        if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i11))) {
                            Scale$$ExternalSyntheticOutline0.m(i11, composerImpl, i11, composeUiNode$Companion$SetModifier$1);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier3, composeUiNode$Companion$SetModifier$14);
                        modifier3 = modifier6;
                        z3 = true;
                        z4 = false;
                        Dimension.m657SFIcon_UE9MAk("arrow.counterclockwise", null, 15, theme.textSecondary, null, composerImpl, 390, 18);
                        composerImpl.end(true);
                    } else {
                        z3 = true;
                        modifier3 = modifier6;
                        z4 = false;
                    }
                    composerImpl.end(z4);
                    composerImpl.end(z3);
                    DurationKt.m734ThemedSlider3csKH6Y(d, onValueChange, closedDoubleRange, null, d4, z6, 0L, null, composerImpl, (i7 >> 3) & 517118, 200);
                    composerImpl.end(true);
                    modifier4 = modifier3;
                    d3 = d4;
                    z5 = z6;
                    function03 = function02;
                } else {
                    composerImpl.skipToGroupEnd();
                    d3 = d2;
                    function03 = function0;
                    z5 = z2;
                    modifier4 = modifier2;
                }
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.common.ComponentsKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                            String str2 = str;
                            ClosedDoubleRange closedDoubleRange2 = closedDoubleRange;
                            Function0 function04 = function03;
                            int i12 = i2;
                            ComponentsKt.LabeledSlider(str2, d, onValueChange, closedDoubleRange2, modifier4, d3, z5, function1, function04, (ComposerImpl) obj, updateChangedFlags, i12);
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            i7 = i3;
            if ((i7 & 38347923) == 38347922) {
            }
            Modifier.Companion companion2 = Modifier.Companion.$$INSTANCE;
            if (i10 != 0) {
            }
            if (i4 != 0) {
            }
            if (i5 != 0) {
            }
            if (i6 != 0) {
            }
            Theme theme2 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            Modifier then2 = modifier5.then(SizeKt.FillWholeMaxWidth);
            ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl, 0);
            i8 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope4 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier4 = Actual_jvmKt.materializeModifier(composerImpl, then2);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
            }
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$122 = ComposeUiNode.Companion.SetMeasurePolicy;
            AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$122);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$132 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope4, composeUiNode$Companion$SetModifier$132);
            composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            Modifier modifier62 = modifier5;
            if (!composerImpl.inserting) {
            }
            Scale$$ExternalSyntheticOutline0.m(i8, composerImpl, i8, composeUiNode$Companion$SetModifier$1);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$142 = ComposeUiNode.Companion.SetModifier;
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier4, composeUiNode$Companion$SetModifier$142);
            RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
            i9 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope22 = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier22 = Actual_jvmKt.materializeModifier(composerImpl, companion2);
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
            }
            AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$122);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope22, composeUiNode$Companion$SetModifier$132);
            if (!composerImpl.inserting) {
            }
            Scale$$ExternalSyntheticOutline0.m(i9, composerImpl, i9, composeUiNode$Companion$SetModifier$1);
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier22, composeUiNode$Companion$SetModifier$142);
            TextKt.m227Text4IGK_g(str, RowScopeInstance.INSTANCE.weight(companion2, 1.0f, true), theme2.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(13, FontWeight.Medium, false, composerImpl, 4), composerImpl, i7 & 14, 3120, 55288);
            OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(8));
            TextKt.m227Text4IGK_g((String) function1.invoke(Double.valueOf(d)), null, theme2.accent, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(12, null, true, composerImpl, 2), composerImpl, 0, 3072, 57338);
            composerImpl.startReplaceGroup(-463227160);
            if (function02 != null) {
            }
            composerImpl.end(z4);
            composerImpl.end(z3);
            DurationKt.m734ThemedSlider3csKH6Y(d, onValueChange, closedDoubleRange, null, d4, z6, 0L, null, composerImpl, (i7 >> 3) & 517118, 200);
            composerImpl.end(true);
            modifier4 = modifier3;
            d3 = d4;
            z5 = z6;
            function03 = function02;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 32;
        if (i4 == 0) {
        }
        i5 = i2 & 64;
        if (i5 == 0) {
        }
        if ((i & 12582912) == 0) {
        }
        i6 = i2 & 256;
        if (i6 == 0) {
        }
        i7 = i3;
        if ((i7 & 38347923) == 38347922) {
        }
        Modifier.Companion companion22 = Modifier.Companion.$$INSTANCE;
        if (i10 != 0) {
        }
        if (i4 != 0) {
        }
        if (i5 != 0) {
        }
        if (i6 != 0) {
        }
        Theme theme22 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
        Modifier then22 = modifier5.then(SizeKt.FillWholeMaxWidth);
        ColumnMeasurePolicy columnMeasurePolicy22 = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl, 0);
        i8 = composerImpl.compoundKeyHash;
        PersistentCompositionLocalMap currentCompositionLocalScope42 = composerImpl.currentCompositionLocalScope();
        Modifier materializeModifier42 = Actual_jvmKt.materializeModifier(composerImpl, then22);
        ComposeUiNode.Companion.getClass();
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$122 = ComposeUiNode.Companion.Constructor;
        composerImpl.startReusableNode();
        if (composerImpl.inserting) {
        }
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1222 = ComposeUiNode.Companion.SetMeasurePolicy;
        AnchoredGroupPath.m237setimpl(composerImpl, columnMeasurePolicy22, composeUiNode$Companion$SetModifier$1222);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1322 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope42, composeUiNode$Companion$SetModifier$1322);
        composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
        Modifier modifier622 = modifier5;
        if (!composerImpl.inserting) {
        }
        Scale$$ExternalSyntheticOutline0.m(i8, composerImpl, i8, composeUiNode$Companion$SetModifier$1);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1422 = ComposeUiNode.Companion.SetModifier;
        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier42, composeUiNode$Companion$SetModifier$1422);
        RowMeasurePolicy rowMeasurePolicy22 = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
        i9 = composerImpl.compoundKeyHash;
        PersistentCompositionLocalMap currentCompositionLocalScope222 = composerImpl.currentCompositionLocalScope();
        Modifier materializeModifier222 = Actual_jvmKt.materializeModifier(composerImpl, companion22);
        composerImpl.startReusableNode();
        if (composerImpl.inserting) {
        }
        AnchoredGroupPath.m237setimpl(composerImpl, rowMeasurePolicy22, composeUiNode$Companion$SetModifier$1222);
        AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope222, composeUiNode$Companion$SetModifier$1322);
        if (!composerImpl.inserting) {
        }
        Scale$$ExternalSyntheticOutline0.m(i9, composerImpl, i9, composeUiNode$Companion$SetModifier$1);
        AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier222, composeUiNode$Companion$SetModifier$1422);
        TextKt.m227Text4IGK_g(str, RowScopeInstance.INSTANCE.weight(companion22, 1.0f, true), theme22.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(13, FontWeight.Medium, false, composerImpl, 4), composerImpl, i7 & 14, 3120, 55288);
        OffsetKt.Spacer(composerImpl, SizeKt.m107width3ABfNKs(8));
        TextKt.m227Text4IGK_g((String) function1.invoke(Double.valueOf(d)), null, theme22.accent, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(12, null, true, composerImpl, 2), composerImpl, 0, 3072, 57338);
        composerImpl.startReplaceGroup(-463227160);
        if (function02 != null) {
        }
        composerImpl.end(z4);
        composerImpl.end(z3);
        DurationKt.m734ThemedSlider3csKH6Y(d, onValueChange, closedDoubleRange, null, d4, z6, 0L, null, composerImpl, (i7 >> 3) & 517118, 200);
        composerImpl.end(true);
        modifier4 = modifier3;
        d3 = d4;
        z5 = z6;
        function03 = function02;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* renamed from: PlayingIndicator-3IgeMak, reason: not valid java name */
    public static final void m687PlayingIndicator3IgeMak(final boolean z, final long j, final Modifier modifier, ComposerImpl composerImpl, final int i) {
        int i2;
        composerImpl.startRestartGroup(2046824338);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(modifier) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 147) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            boolean z2 = z && !(App.isReady() && App.getSettings().getBatterySaverActive());
            composerImpl.startReplaceGroup(551630248);
            Object rememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
            if (rememberedValue == neverEqualPolicy) {
                rememberedValue = AnchoredGroupPath.mutableDoubleStateOf(0.8d);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            final ParcelableSnapshotMutableDoubleState parcelableSnapshotMutableDoubleState = (ParcelableSnapshotMutableDoubleState) rememberedValue;
            Object m = ErrorCode$EnumUnboxingLocalUtility.m(551640841, composerImpl, false);
            if (m == neverEqualPolicy) {
                m = new ComponentsKt$$ExternalSyntheticLambda9(parcelableSnapshotMutableDoubleState, 0);
                composerImpl.updateRememberedValue(m);
            }
            composerImpl.end(false);
            TickWhileVisible(12, 432, composerImpl, (Function1) m, z2);
            composerImpl.startReplaceGroup(551644990);
            boolean changed = composerImpl.changed(z2) | ((i3 & 14) == 4) | ((i3 & 112) == 32);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changed || rememberedValue2 == neverEqualPolicy) {
                final boolean z3 = z2;
                Function1 function1 = new Function1() { // from class: com.sonora.player.ui.common.ComponentsKt$$ExternalSyntheticLambda10
                    /* JADX WARN: Removed duplicated region for block: B:12:0x005c  */
                    @Override // kotlin.jvm.functions.Function1
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object invoke(Object obj) {
                        Double d;
                        double d2;
                        int i4;
                        float m294getWidthimpl;
                        int i5;
                        float m$1;
                        DrawScope Canvas = (DrawScope) obj;
                        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
                        if (z3) {
                            d2 = parcelableSnapshotMutableDoubleState.getDoubleValue();
                        } else {
                            if (!z) {
                                d = null;
                                Double d3 = d;
                                float m294getWidthimpl2 = Size.m294getWidthimpl(Canvas.mo391getSizeNHjbRc()) * 0.16f;
                                int i6 = 2;
                                float f = 2;
                                i4 = 3;
                                m294getWidthimpl = (Size.m294getWidthimpl(Canvas.mo391getSizeNHjbRc()) - (m294getWidthimpl2 * f)) / 3;
                                if (m294getWidthimpl > 0.0f && Size.m292getHeightimpl(Canvas.mo391getSizeNHjbRc()) > 0.0f) {
                                    i5 = 0;
                                    while (i5 < i4) {
                                        if (d3 == null) {
                                            m$1 = Size.m292getHeightimpl(Canvas.mo391getSizeNHjbRc()) * 0.35f;
                                        } else {
                                            m$1 = Scale$$ExternalSyntheticOutline0.m$1((float) ((Math.sin(d3.doubleValue() + ComponentsKt.PlayingIndicatorOffsets[i5]) + 1) / i6), 0.75f, 0.25f, Size.m292getHeightimpl(Canvas.mo391getSizeNHjbRc()));
                                        }
                                        long Offset = TsUtil.Offset((m294getWidthimpl + m294getWidthimpl2) * i5, Size.m292getHeightimpl(Canvas.mo391getSizeNHjbRc()) - m$1);
                                        long Size = FragmentManager$FragmentIntentSenderContract.Size(m294getWidthimpl, m$1);
                                        float f2 = m294getWidthimpl / f;
                                        Canvas.mo376drawRoundRectuAw5IA(j, (r26 & 2) != 0 ? 0L : Offset, Size, Trace.CornerRadius(f2, f2), (r26 & 16) != 0 ? Fill.INSTANCE : null, (r26 & 32) != 0 ? 1.0f : 0.0f, null, 3);
                                        i5++;
                                        i4 = i4;
                                        f = f;
                                        i6 = i6;
                                        m294getWidthimpl = m294getWidthimpl;
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                            d2 = 0.8d;
                        }
                        d = Double.valueOf(d2);
                        Double d32 = d;
                        float m294getWidthimpl22 = Size.m294getWidthimpl(Canvas.mo391getSizeNHjbRc()) * 0.16f;
                        int i62 = 2;
                        float f3 = 2;
                        i4 = 3;
                        m294getWidthimpl = (Size.m294getWidthimpl(Canvas.mo391getSizeNHjbRc()) - (m294getWidthimpl22 * f3)) / 3;
                        if (m294getWidthimpl > 0.0f) {
                            i5 = 0;
                            while (i5 < i4) {
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                composerImpl.updateRememberedValue(function1);
                rememberedValue2 = function1;
            }
            composerImpl.end(false);
            ImageKt.Canvas(modifier, (Function1) rememberedValue2, composerImpl, (i3 >> 6) & 14);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.common.ComponentsKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    long j2 = j;
                    Modifier modifier2 = modifier;
                    ComponentsKt.m687PlayingIndicator3IgeMak(z, j2, modifier2, (ComposerImpl) obj, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void SectionHeader(String str, Modifier modifier, String str2, String str3, Function0 function0, ComposerImpl composerImpl, int i) {
        int i2;
        String str4;
        Function0 function02;
        String str5;
        Modifier modifier2;
        composerImpl.startRestartGroup(1985477839);
        if ((i & 6) == 0) {
            i2 = i | (composerImpl.changed(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        int i3 = i2 | 28080;
        if ((i3 & 9363) == 9362 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            str4 = str2;
            str5 = str3;
            function02 = function0;
            modifier2 = modifier;
        } else {
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            FillElement fillElement = SizeKt.FillWholeMaxWidth;
            RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.CenterVertically, composerImpl, 48);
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
            TextKt.m227Text4IGK_g(str, null, theme.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(19, FontWeight.Bold, false, composerImpl, 4), composerImpl, i3 & 14, 3120, 55290);
            composerImpl.startReplaceGroup(1935301754);
            composerImpl.end(false);
            composerImpl.end(true);
            composerImpl.startReplaceGroup(-1307165971);
            composerImpl.end(false);
            composerImpl.end(true);
            str4 = null;
            function02 = null;
            str5 = "See All";
            modifier2 = companion;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new ComponentsKt$$ExternalSyntheticLambda2(str, modifier2, str4, str5, function02, i);
        }
    }

    public static final void TickWhileVisible(final int i, final int i2, ComposerImpl composerImpl, final Function1 onTick, final boolean z) {
        int i3;
        Intrinsics.checkNotNullParameter(onTick, "onTick");
        composerImpl.startRestartGroup(1898098641);
        if ((i2 & 6) == 0) {
            i3 = (composerImpl.changed(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerImpl.changed(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerImpl.changedInstance(onTick) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            if (!z) {
                RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup != null) {
                    final int i4 = 0;
                    endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.common.ComponentsKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i5 = i4;
                            ComposerImpl composerImpl2 = (ComposerImpl) obj;
                            ((Integer) obj2).getClass();
                            switch (i5) {
                                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                    ComponentsKt.TickWhileVisible(i, AnchoredGroupPath.updateChangedFlags(i2 | 1), composerImpl2, onTick, z);
                                    break;
                                default:
                                    ComponentsKt.TickWhileVisible(i, AnchoredGroupPath.updateChangedFlags(i2 | 1), composerImpl2, onTick, z);
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            MutableState rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(onTick, composerImpl);
            LifecycleOwner lifecycleOwner = (LifecycleOwner) composerImpl.consume(LocalLifecycleOwnerKt.LocalLifecycleOwner);
            Integer valueOf = Integer.valueOf(i);
            composerImpl.startReplaceGroup(-1257919251);
            boolean changedInstance = ((i3 & 112) == 32) | composerImpl.changedInstance(lifecycleOwner) | composerImpl.changed(rememberUpdatedState);
            Object rememberedValue = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new ComponentsKt$TickWhileVisible$2$1(i, lifecycleOwner, rememberUpdatedState, null);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            composerImpl.end(false);
            AnchoredGroupPath.LaunchedEffect(lifecycleOwner, valueOf, (Function2) rememberedValue, composerImpl);
        }
        RecomposeScopeImpl endRestartGroup2 = composerImpl.endRestartGroup();
        if (endRestartGroup2 != null) {
            final int i5 = 1;
            endRestartGroup2.block = new Function2() { // from class: com.sonora.player.ui.common.ComponentsKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i52 = i5;
                    ComposerImpl composerImpl2 = (ComposerImpl) obj;
                    ((Integer) obj2).getClass();
                    switch (i52) {
                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                            ComponentsKt.TickWhileVisible(i, AnchoredGroupPath.updateChangedFlags(i2 | 1), composerImpl2, onTick, z);
                            break;
                        default:
                            ComponentsKt.TickWhileVisible(i, AnchoredGroupPath.updateChangedFlags(i2 | 1), composerImpl2, onTick, z);
                            break;
                    }
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TrackRow(final Track track, final Modifier modifier, boolean z, boolean z2, final boolean z3, final boolean z4, boolean z5, PaddingValues paddingValues, final Function2 function2, Function1 function1, Function0 function0, final Function0 function02, ComposerImpl composerImpl, final int i, final int i2, final int i3) {
        int i4;
        boolean z6;
        int i5;
        PaddingValues paddingValues2;
        int i6;
        Function1 function12;
        int i7;
        int i8;
        Function0 function03;
        Function1 function13;
        final boolean z7;
        final PaddingValues paddingValues3;
        final boolean z8;
        final boolean z9;
        RecomposeScopeImpl endRestartGroup;
        Intrinsics.checkNotNullParameter(track, "track");
        composerImpl.startRestartGroup(1542227823);
        if ((i & 6) == 0) {
            i4 = (composerImpl.changed(track) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= composerImpl.changed(modifier) ? 32 : 16;
        }
        int i9 = i4 | 384;
        int i10 = i3 & 8;
        if (i10 != 0) {
            i9 = i4 | 3456;
        } else if ((i & 3072) == 0) {
            z6 = z2;
            i9 |= composerImpl.changed(z6) ? 2048 : 1024;
            if ((i & 24576) == 0) {
                i9 |= composerImpl.changed(z3) ? 16384 : 8192;
            }
            if ((196608 & i) == 0) {
                i9 |= composerImpl.changed(z4) ? 131072 : 65536;
            }
            int i11 = i9 | 1572864;
            i5 = i3 & 128;
            if (i5 == 0) {
                i11 = 14155776 | i9;
            } else if ((12582912 & i) == 0) {
                paddingValues2 = paddingValues;
                i11 |= composerImpl.changed(paddingValues2) ? 8388608 : 4194304;
                if ((100663296 & i) == 0) {
                    i11 |= composerImpl.changedInstance(function2) ? 67108864 : 33554432;
                }
                i6 = i3 & 512;
                if (i6 != 0) {
                    i11 |= 805306368;
                    function12 = function1;
                } else {
                    function12 = function1;
                    if ((i & 805306368) == 0) {
                        i11 |= composerImpl.changedInstance(function12) ? 536870912 : 268435456;
                    }
                }
                i7 = i11;
                int i12 = i2 | 6;
                if ((i2 & 48) == 0) {
                    i12 |= composerImpl.changedInstance(function02) ? 32 : 16;
                }
                i8 = i12;
                if ((i7 & 306783379) != 306783378 && (i8 & 19) == 18 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                    z8 = z;
                    z9 = z5;
                    function03 = function0;
                    z7 = z6;
                    paddingValues3 = paddingValues2;
                    function13 = function12;
                } else {
                    if (i10 != 0) {
                        z6 = false;
                    }
                    final boolean z10 = z6;
                    PaddingValues paddingValues4 = i5 != 0 ? TrackRowPadding : paddingValues2;
                    function03 = null;
                    function13 = i6 != 0 ? null : function12;
                    final Theme theme = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
                    final boolean z11 = true;
                    final boolean z12 = true;
                    final PaddingValues paddingValues5 = paddingValues4;
                    CloseableKt.PressableBox(modifier.then(SizeKt.FillWholeMaxWidth), false, function02, null, function13, null, ThreadMap_jvmKt.rememberComposableLambda(-2004885113, new Function3() { // from class: com.sonora.player.ui.common.ComponentsKt$TrackRow$1
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:100:0x070f  */
                        /* JADX WARN: Removed duplicated region for block: B:103:0x05fe  */
                        /* JADX WARN: Removed duplicated region for block: B:134:0x02b6  */
                        /* JADX WARN: Removed duplicated region for block: B:144:0x0327  */
                        /* JADX WARN: Removed duplicated region for block: B:159:0x03a4  */
                        /* JADX WARN: Removed duplicated region for block: B:162:0x02be  */
                        /* JADX WARN: Removed duplicated region for block: B:63:0x0567  */
                        /* JADX WARN: Removed duplicated region for block: B:67:0x05f6  */
                        /* JADX WARN: Removed duplicated region for block: B:76:0x0684  */
                        /* JADX WARN: Removed duplicated region for block: B:95:0x0723  */
                        /* JADX WARN: Type inference failed for: r2v2 */
                        /* JADX WARN: Type inference failed for: r2v3, types: [boolean, int] */
                        /* JADX WARN: Type inference failed for: r2v6 */
                        @Override // kotlin.jvm.functions.Function3
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            BiasAlignment.Vertical vertical;
                            RowScopeInstance rowScopeInstance;
                            boolean z13;
                            Arrangement$End$1 arrangement$End$1;
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1;
                            int i13;
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12;
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13;
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14;
                            Function0 function04;
                            Modifier graphicsLayer;
                            int i14;
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15;
                            boolean z14;
                            long Color;
                            ComposerImpl composerImpl2;
                            Function0 function05;
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$16;
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$17;
                            ComposerImpl composerImpl3;
                            int i15;
                            Function0 function06;
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$18;
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$19;
                            int i16;
                            ?? r2;
                            boolean z15;
                            Function2 function22;
                            long Color2;
                            boolean z16;
                            long Color3;
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$110;
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$111;
                            String str;
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$112;
                            Function0 function07;
                            boolean z17;
                            ComposerImpl composerImpl4;
                            BoxScope PressableBox = (BoxScope) obj;
                            ComposerImpl composerImpl5 = (ComposerImpl) obj2;
                            int intValue = ((Number) obj3).intValue();
                            Intrinsics.checkNotNullParameter(PressableBox, "$this$PressableBox");
                            if ((intValue & 17) == 16 && composerImpl5.getSkipping()) {
                                composerImpl5.skipToGroupEnd();
                            } else {
                                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                Modifier padding = OffsetKt.padding(SizeKt.FillWholeMaxWidth, PaddingValues.this);
                                BiasAlignment.Vertical vertical2 = Alignment.Companion.CenterVertically;
                                Arrangement$End$1 arrangement$End$12 = Arrangement.Start;
                                RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement$End$12, vertical2, composerImpl5, 48);
                                int i17 = composerImpl5.compoundKeyHash;
                                PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl5.currentCompositionLocalScope();
                                Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl5, padding);
                                ComposeUiNode.Companion.getClass();
                                Function0 function08 = ComposeUiNode.Companion.Constructor;
                                composerImpl5.startReusableNode();
                                if (composerImpl5.inserting) {
                                    composerImpl5.createNode(function08);
                                } else {
                                    composerImpl5.useNode();
                                }
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$113 = ComposeUiNode.Companion.SetMeasurePolicy;
                                AnchoredGroupPath.m237setimpl(composerImpl5, rowMeasurePolicy, composeUiNode$Companion$SetModifier$113);
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$114 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                                AnchoredGroupPath.m237setimpl(composerImpl5, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$114);
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$115 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                if (composerImpl5.inserting || !Intrinsics.areEqual(composerImpl5.rememberedValue(), Integer.valueOf(i17))) {
                                    Scale$$ExternalSyntheticOutline0.m(i17, composerImpl5, i17, composeUiNode$Companion$SetModifier$115);
                                }
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$116 = ComposeUiNode.Companion.SetModifier;
                                AnchoredGroupPath.m237setimpl(composerImpl5, materializeModifier, composeUiNode$Companion$SetModifier$116);
                                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                                BiasAlignment biasAlignment = Alignment.Companion.Center;
                                boolean z18 = z10;
                                boolean z19 = z3;
                                boolean z20 = z4;
                                Theme theme2 = theme;
                                Track track2 = track;
                                if (z18) {
                                    composerImpl5.startReplaceGroup(418575330);
                                    Modifier m107width3ABfNKs = SizeKt.m107width3ABfNKs(26);
                                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                                    int i18 = composerImpl5.compoundKeyHash;
                                    PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl5.currentCompositionLocalScope();
                                    Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl5, m107width3ABfNKs);
                                    composerImpl5.startReusableNode();
                                    if (composerImpl5.inserting) {
                                        composerImpl5.createNode(function08);
                                    } else {
                                        composerImpl5.useNode();
                                    }
                                    AnchoredGroupPath.m237setimpl(composerImpl5, maybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$113);
                                    AnchoredGroupPath.m237setimpl(composerImpl5, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$114);
                                    if (composerImpl5.inserting || !Intrinsics.areEqual(composerImpl5.rememberedValue(), Integer.valueOf(i18))) {
                                        Scale$$ExternalSyntheticOutline0.m(i18, composerImpl5, i18, composeUiNode$Companion$SetModifier$115);
                                    }
                                    AnchoredGroupPath.m237setimpl(composerImpl5, materializeModifier2, composeUiNode$Companion$SetModifier$116);
                                    if (z19) {
                                        composerImpl5.startReplaceGroup(-1640286265);
                                        composeUiNode$Companion$SetModifier$110 = composeUiNode$Companion$SetModifier$115;
                                        composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$114;
                                        composeUiNode$Companion$SetModifier$111 = composeUiNode$Companion$SetModifier$113;
                                        ComponentsKt.m687PlayingIndicator3IgeMak(z20, theme2.accent, SizeKt.m103size3ABfNKs(companion, 14), composerImpl5, 384);
                                        composerImpl5.end(false);
                                        vertical = vertical2;
                                        z17 = 0;
                                        function07 = function08;
                                        composeUiNode$Companion$SetModifier$112 = composeUiNode$Companion$SetModifier$116;
                                        rowScopeInstance = rowScopeInstance2;
                                        arrangement$End$1 = arrangement$End$12;
                                        z13 = z19;
                                        composerImpl4 = composerImpl5;
                                    } else {
                                        composeUiNode$Companion$SetModifier$110 = composeUiNode$Companion$SetModifier$115;
                                        composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$114;
                                        composeUiNode$Companion$SetModifier$111 = composeUiNode$Companion$SetModifier$113;
                                        composerImpl5.startReplaceGroup(-1640136473);
                                        Integer num = track2.trackNumber;
                                        if (num == null || (str = num.toString()) == null) {
                                            str = "–";
                                        }
                                        composeUiNode$Companion$SetModifier$112 = composeUiNode$Companion$SetModifier$116;
                                        rowScopeInstance = rowScopeInstance2;
                                        arrangement$End$1 = arrangement$End$12;
                                        vertical = vertical2;
                                        function07 = function08;
                                        z13 = z19;
                                        TextKt.m227Text4IGK_g(str, null, theme2.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(13, null, true, composerImpl5, 2), composerImpl5, 0, 3072, 57338);
                                        ComposerImpl composerImpl6 = composerImpl5;
                                        z17 = 0;
                                        composerImpl6.end(false);
                                        composerImpl4 = composerImpl6;
                                    }
                                    composerImpl4.end(true);
                                    OffsetKt.Spacer(composerImpl4, SizeKt.m107width3ABfNKs(12));
                                    composerImpl4.end(z17);
                                    i13 = z17;
                                    composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$110;
                                    composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$111;
                                    composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$112;
                                    function04 = function07;
                                    composerImpl2 = composerImpl4;
                                } else {
                                    vertical = vertical2;
                                    rowScopeInstance = rowScopeInstance2;
                                    z13 = z19;
                                    arrangement$End$1 = arrangement$End$12;
                                    composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$114;
                                    if (z11) {
                                        composerImpl5.startReplaceGroup(419200817);
                                        float f = z13 ? 0.45f : 0.0f;
                                        StaticProvidableCompositionLocal staticProvidableCompositionLocal = ArtworkAnchorsKt.LocalArtworkAnchors;
                                        composerImpl5.startReplaceGroup(-1298898579);
                                        final ArtworkAnchors artworkAnchors = (ArtworkAnchors) composerImpl5.consume(ArtworkAnchorsKt.LocalArtworkAnchors);
                                        if (artworkAnchors == null) {
                                            composerImpl5.end(false);
                                        } else {
                                            final boolean z21 = z13 && ((Boolean) composerImpl5.consume(ArtworkAnchorsKt.LocalArtworkAnchorsActive)).booleanValue();
                                            composerImpl5.startReplaceGroup(2135260760);
                                            Object rememberedValue = composerImpl5.rememberedValue();
                                            Object obj4 = Composer$Companion.Empty;
                                            if (rememberedValue == obj4) {
                                                rememberedValue = new ArtworkAnchor(ArtworkAnchorKind.row);
                                                composerImpl5.updateRememberedValue(rememberedValue);
                                            }
                                            final ArtworkAnchor artworkAnchor = (ArtworkAnchor) rememberedValue;
                                            composerImpl5.end(false);
                                            artworkAnchor.cornerFraction = 0.14583333f;
                                            artworkAnchor.scrim = f;
                                            Boolean valueOf = Boolean.valueOf(z21);
                                            composerImpl5.startReplaceGroup(2135266021);
                                            boolean changed = composerImpl5.changed(z21) | composerImpl5.changedInstance(artworkAnchors) | composerImpl5.changedInstance(artworkAnchor);
                                            Object rememberedValue2 = composerImpl5.rememberedValue();
                                            if (changed || rememberedValue2 == obj4) {
                                                rememberedValue2 = new Function1() { // from class: com.sonora.player.ui.common.ArtworkAnchorsKt$$ExternalSyntheticLambda5
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj5) {
                                                        DisposableEffectScope DisposableEffect = (DisposableEffectScope) obj5;
                                                        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
                                                        ArtworkAnchors artworkAnchors2 = artworkAnchors;
                                                        ArtworkAnchor artworkAnchor2 = artworkAnchor;
                                                        if (z21) {
                                                            artworkAnchors2.rows.add(artworkAnchor2);
                                                        }
                                                        return new RootViewKt$TabLifecycle$lambda$53$lambda$52$$inlined$onDispose$1(artworkAnchors2, 12, artworkAnchor2);
                                                    }
                                                };
                                                composerImpl5.updateRememberedValue(rememberedValue2);
                                            }
                                            composerImpl5.end(false);
                                            AnchoredGroupPath.DisposableEffect(artworkAnchors, artworkAnchor, valueOf, (Function1) rememberedValue2, composerImpl5);
                                            if (z21) {
                                                composerImpl5.startReplaceGroup(2135274242);
                                                boolean changedInstance = composerImpl5.changedInstance(artworkAnchor);
                                                Object rememberedValue3 = composerImpl5.rememberedValue();
                                                if (changedInstance || rememberedValue3 == obj4) {
                                                    rememberedValue3 = new ArtworkAnchorsKt$$ExternalSyntheticLambda4(artworkAnchor, 1);
                                                    composerImpl5.updateRememberedValue(rememberedValue3);
                                                }
                                                composerImpl5.end(false);
                                                Modifier onGloballyPositioned = LayoutIdKt.onGloballyPositioned(companion, (Function1) rememberedValue3);
                                                composerImpl5.startReplaceGroup(2135275888);
                                                boolean changedInstance2 = composerImpl5.changedInstance(artworkAnchor);
                                                Object rememberedValue4 = composerImpl5.rememberedValue();
                                                if (changedInstance2 || rememberedValue4 == obj4) {
                                                    rememberedValue4 = new ArtworkAnchorsKt$$ExternalSyntheticLambda4(artworkAnchor, 2);
                                                    composerImpl5.updateRememberedValue(rememberedValue4);
                                                }
                                                composerImpl5.end(false);
                                                graphicsLayer = ColorKt.graphicsLayer(onGloballyPositioned, (Function1) rememberedValue4);
                                                composerImpl5.end(false);
                                                MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                                                i14 = composerImpl5.compoundKeyHash;
                                                PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl5.currentCompositionLocalScope();
                                                Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl5, graphicsLayer);
                                                composerImpl5.startReusableNode();
                                                if (composerImpl5.inserting) {
                                                    function04 = function08;
                                                    composerImpl5.useNode();
                                                } else {
                                                    function04 = function08;
                                                    composerImpl5.createNode(function04);
                                                }
                                                AnchoredGroupPath.m237setimpl(composerImpl5, maybeCachedBoxMeasurePolicy2, composeUiNode$Companion$SetModifier$113);
                                                AnchoredGroupPath.m237setimpl(composerImpl5, currentCompositionLocalScope3, composeUiNode$Companion$SetModifier$1);
                                                if (composerImpl5.inserting && Intrinsics.areEqual(composerImpl5.rememberedValue(), Integer.valueOf(i14))) {
                                                    composeUiNode$Companion$SetModifier$15 = composeUiNode$Companion$SetModifier$115;
                                                } else {
                                                    composeUiNode$Companion$SetModifier$15 = composeUiNode$Companion$SetModifier$115;
                                                    Scale$$ExternalSyntheticOutline0.m(i14, composerImpl5, i14, composeUiNode$Companion$SetModifier$15);
                                                }
                                                AnchoredGroupPath.m237setimpl(composerImpl5, materializeModifier3, composeUiNode$Companion$SetModifier$116);
                                                float f2 = 48;
                                                float f3 = 7;
                                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$117 = composeUiNode$Companion$SetModifier$15;
                                                ComponentsKt.m686ArtworkView1yyLQnY(f2, f3, 3456, 50, composerImpl5, null, track2.artworkKey, null, false);
                                                composerImpl5.startReplaceGroup(-884163725);
                                                if (z13) {
                                                    composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$116;
                                                    composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$117;
                                                    composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$113;
                                                    z14 = true;
                                                } else {
                                                    Modifier clip = ClipKt.clip(SizeKt.m103size3ABfNKs(companion, f2), RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(f3));
                                                    int i19 = Color.$r8$clinit;
                                                    Color = ColorKt.Color(Color.m319getRedimpl(r5), Color.m318getGreenimpl(r5), Color.m316getBlueimpl(r5), 0.45f, Color.m317getColorSpaceimpl(Color.Black));
                                                    Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(clip, Color, ColorKt.RectangleShape);
                                                    MeasurePolicy maybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                                                    int i20 = composerImpl5.compoundKeyHash;
                                                    PersistentCompositionLocalMap currentCompositionLocalScope4 = composerImpl5.currentCompositionLocalScope();
                                                    Modifier materializeModifier4 = Actual_jvmKt.materializeModifier(composerImpl5, m34backgroundbw27NRU);
                                                    composerImpl5.startReusableNode();
                                                    if (composerImpl5.inserting) {
                                                        composerImpl5.createNode(function04);
                                                    } else {
                                                        composerImpl5.useNode();
                                                    }
                                                    composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$113;
                                                    AnchoredGroupPath.m237setimpl(composerImpl5, maybeCachedBoxMeasurePolicy3, composeUiNode$Companion$SetModifier$13);
                                                    AnchoredGroupPath.m237setimpl(composerImpl5, currentCompositionLocalScope4, composeUiNode$Companion$SetModifier$1);
                                                    if (composerImpl5.inserting || !Intrinsics.areEqual(composerImpl5.rememberedValue(), Integer.valueOf(i20))) {
                                                        composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$117;
                                                        Scale$$ExternalSyntheticOutline0.m(i20, composerImpl5, i20, composeUiNode$Companion$SetModifier$12);
                                                        composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$116;
                                                    } else {
                                                        composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$116;
                                                        composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$117;
                                                    }
                                                    AnchoredGroupPath.m237setimpl(composerImpl5, materializeModifier4, composeUiNode$Companion$SetModifier$14);
                                                    ComponentsKt.m687PlayingIndicator3IgeMak(z20, Color.White, SizeKt.m103size3ABfNKs(companion, 16), composerImpl5, 432);
                                                    z14 = true;
                                                    composerImpl5.end(true);
                                                }
                                                i13 = 0;
                                                composerImpl5.end(false);
                                                composerImpl5.end(z14);
                                                OffsetKt.Spacer(composerImpl5, SizeKt.m107width3ABfNKs(12));
                                                composerImpl5.end(false);
                                                composerImpl2 = composerImpl5;
                                            } else {
                                                composerImpl5.end(false);
                                            }
                                        }
                                        graphicsLayer = companion;
                                        MeasurePolicy maybeCachedBoxMeasurePolicy22 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                                        i14 = composerImpl5.compoundKeyHash;
                                        PersistentCompositionLocalMap currentCompositionLocalScope32 = composerImpl5.currentCompositionLocalScope();
                                        Modifier materializeModifier32 = Actual_jvmKt.materializeModifier(composerImpl5, graphicsLayer);
                                        composerImpl5.startReusableNode();
                                        if (composerImpl5.inserting) {
                                        }
                                        AnchoredGroupPath.m237setimpl(composerImpl5, maybeCachedBoxMeasurePolicy22, composeUiNode$Companion$SetModifier$113);
                                        AnchoredGroupPath.m237setimpl(composerImpl5, currentCompositionLocalScope32, composeUiNode$Companion$SetModifier$1);
                                        if (composerImpl5.inserting) {
                                        }
                                        composeUiNode$Companion$SetModifier$15 = composeUiNode$Companion$SetModifier$115;
                                        Scale$$ExternalSyntheticOutline0.m(i14, composerImpl5, i14, composeUiNode$Companion$SetModifier$15);
                                        AnchoredGroupPath.m237setimpl(composerImpl5, materializeModifier32, composeUiNode$Companion$SetModifier$116);
                                        float f22 = 48;
                                        float f32 = 7;
                                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1172 = composeUiNode$Companion$SetModifier$15;
                                        ComponentsKt.m686ArtworkView1yyLQnY(f22, f32, 3456, 50, composerImpl5, null, track2.artworkKey, null, false);
                                        composerImpl5.startReplaceGroup(-884163725);
                                        if (z13) {
                                        }
                                        i13 = 0;
                                        composerImpl5.end(false);
                                        composerImpl5.end(z14);
                                        OffsetKt.Spacer(composerImpl5, SizeKt.m107width3ABfNKs(12));
                                        composerImpl5.end(false);
                                        composerImpl2 = composerImpl5;
                                    } else {
                                        i13 = 0;
                                        composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$115;
                                        composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$113;
                                        composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$116;
                                        function04 = function08;
                                        composerImpl5.startReplaceGroup(420187764);
                                        composerImpl5.end(false);
                                        composerImpl2 = composerImpl5;
                                    }
                                }
                                RowScopeInstance rowScopeInstance3 = rowScopeInstance;
                                Modifier weight = rowScopeInstance3.weight(companion, 1.0f, true);
                                Arrangement$Top$1 arrangement$Top$1 = Arrangement.Top;
                                ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement$Top$1, Alignment.Companion.Start, composerImpl2, i13);
                                int i21 = composerImpl2.compoundKeyHash;
                                PersistentCompositionLocalMap currentCompositionLocalScope5 = composerImpl2.currentCompositionLocalScope();
                                Modifier materializeModifier5 = Actual_jvmKt.materializeModifier(composerImpl2, weight);
                                composerImpl2.startReusableNode();
                                if (composerImpl2.inserting) {
                                    composerImpl2.createNode(function04);
                                } else {
                                    composerImpl2.useNode();
                                }
                                AnchoredGroupPath.m237setimpl(composerImpl2, columnMeasurePolicy, composeUiNode$Companion$SetModifier$13);
                                AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope5, composeUiNode$Companion$SetModifier$1);
                                if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i21))) {
                                    Scale$$ExternalSyntheticOutline0.m(i21, composerImpl2, i21, composeUiNode$Companion$SetModifier$12);
                                }
                                AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier5, composeUiNode$Companion$SetModifier$14);
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$118 = composeUiNode$Companion$SetModifier$14;
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$119 = composeUiNode$Companion$SetModifier$12;
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$120 = composeUiNode$Companion$SetModifier$13;
                                Function0 function09 = function04;
                                ComposerImpl composerImpl7 = composerImpl2;
                                TextKt.m227Text4IGK_g(track2.getDisplayTitle(), null, z13 ? theme2.accent : theme2.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(15, z13 ? FontWeight.SemiBold : FontWeight.Normal, false, composerImpl2, 4), composerImpl7, 0, 3120, 55290);
                                float f4 = 3;
                                OffsetKt.Spacer(composerImpl7, SizeKt.m97height3ABfNKs(companion, f4));
                                RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement$End$1, vertical, composerImpl7, 48);
                                int i22 = composerImpl7.compoundKeyHash;
                                PersistentCompositionLocalMap currentCompositionLocalScope6 = composerImpl7.currentCompositionLocalScope();
                                Modifier materializeModifier6 = Actual_jvmKt.materializeModifier(composerImpl7, companion);
                                composerImpl7.startReusableNode();
                                if (composerImpl7.inserting) {
                                    function05 = function09;
                                    composerImpl7.createNode(function05);
                                } else {
                                    function05 = function09;
                                    composerImpl7.useNode();
                                }
                                AnchoredGroupPath.m237setimpl(composerImpl7, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$120);
                                AnchoredGroupPath.m237setimpl(composerImpl7, currentCompositionLocalScope6, composeUiNode$Companion$SetModifier$1);
                                if (composerImpl7.inserting || !Intrinsics.areEqual(composerImpl7.rememberedValue(), Integer.valueOf(i22))) {
                                    composeUiNode$Companion$SetModifier$16 = composeUiNode$Companion$SetModifier$119;
                                    Scale$$ExternalSyntheticOutline0.m(i22, composerImpl7, i22, composeUiNode$Companion$SetModifier$16);
                                    composeUiNode$Companion$SetModifier$17 = composeUiNode$Companion$SetModifier$118;
                                } else {
                                    composeUiNode$Companion$SetModifier$17 = composeUiNode$Companion$SetModifier$118;
                                    composeUiNode$Companion$SetModifier$16 = composeUiNode$Companion$SetModifier$119;
                                }
                                AnchoredGroupPath.m237setimpl(composerImpl7, materializeModifier6, composeUiNode$Companion$SetModifier$17);
                                Function0 function010 = function05;
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$121 = composeUiNode$Companion$SetModifier$17;
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$122 = composeUiNode$Companion$SetModifier$16;
                                TextKt.m227Text4IGK_g(track2.getDisplayArtist(), rowScopeInstance3.weight(companion, 1.0f, false), theme2.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(Double.valueOf(12.5d), null, false, composerImpl7, 6), composerImpl7, 0, 3120, 55288);
                                composerImpl7.startReplaceGroup(1466166496);
                                if (z12) {
                                    if (track2.sampleRate < 88200.0d) {
                                        Integer num2 = track2.bitDepth;
                                        if ((num2 != null ? num2.intValue() : 16) <= 16) {
                                            z16 = false;
                                            if (z16) {
                                                OffsetKt.Spacer(composerImpl7, SizeKt.m107width3ABfNKs(5));
                                                TextStyle system = ImageLoaders.system(8, FontWeight.Black, false, composerImpl7, 4);
                                                long j = theme2.accent;
                                                Color3 = ColorKt.Color(Color.m319getRedimpl(j), Color.m318getGreenimpl(j), Color.m316getBlueimpl(j), 0.18f, Color.m317getColorSpaceimpl(j));
                                                TextKt.m227Text4IGK_g("HI-RES", OffsetKt.m91paddingVpY3zN4(ImageKt.m34backgroundbw27NRU(companion, Color3, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(f4)), 4, (float) 1.5d), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, system, composerImpl7, 6, 3072, 57336);
                                                composerImpl3 = composerImpl7;
                                                composerImpl3.end(false);
                                                composerImpl3.end(true);
                                                composerImpl3.end(true);
                                                OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(6));
                                                ColumnMeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement$Top$1, Alignment.Companion.End, composerImpl3, 48);
                                                i15 = composerImpl3.compoundKeyHash;
                                                PersistentCompositionLocalMap currentCompositionLocalScope7 = composerImpl3.currentCompositionLocalScope();
                                                Modifier materializeModifier7 = Actual_jvmKt.materializeModifier(composerImpl3, companion);
                                                composerImpl3.startReusableNode();
                                                if (composerImpl3.inserting) {
                                                    function06 = function010;
                                                    composerImpl3.useNode();
                                                } else {
                                                    function06 = function010;
                                                    composerImpl3.createNode(function06);
                                                }
                                                AnchoredGroupPath.m237setimpl(composerImpl3, columnMeasurePolicy2, composeUiNode$Companion$SetModifier$120);
                                                AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope7, composeUiNode$Companion$SetModifier$1);
                                                if (composerImpl3.inserting && Intrinsics.areEqual(composerImpl3.rememberedValue(), Integer.valueOf(i15))) {
                                                    composeUiNode$Companion$SetModifier$19 = composeUiNode$Companion$SetModifier$121;
                                                    composeUiNode$Companion$SetModifier$18 = composeUiNode$Companion$SetModifier$122;
                                                } else {
                                                    composeUiNode$Companion$SetModifier$18 = composeUiNode$Companion$SetModifier$122;
                                                    Scale$$ExternalSyntheticOutline0.m(i15, composerImpl3, i15, composeUiNode$Companion$SetModifier$18);
                                                    composeUiNode$Companion$SetModifier$19 = composeUiNode$Companion$SetModifier$121;
                                                }
                                                AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier7, composeUiNode$Companion$SetModifier$19);
                                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$123 = composeUiNode$Companion$SetModifier$19;
                                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$124 = composeUiNode$Companion$SetModifier$18;
                                                Function0 function011 = function06;
                                                ComposerImpl composerImpl8 = composerImpl3;
                                                TextKt.m227Text4IGK_g(Lifecycles.getTimecode(track2.duration), null, theme2.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(Double.valueOf(12.5d), null, true, composerImpl3, 2), composerImpl8, 0, 3072, 57338);
                                                composerImpl8.startReplaceGroup(-884100278);
                                                i16 = track2.rating;
                                                if (i16 <= 0) {
                                                    OffsetKt.Spacer(composerImpl8, SizeKt.m97height3ABfNKs(companion, f4));
                                                    RowMeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(new Arrangement.SpacedAligned(1), Alignment.Companion.Top, composerImpl8, 6);
                                                    int i23 = composerImpl8.compoundKeyHash;
                                                    PersistentCompositionLocalMap currentCompositionLocalScope8 = composerImpl8.currentCompositionLocalScope();
                                                    Modifier materializeModifier8 = Actual_jvmKt.materializeModifier(composerImpl8, companion);
                                                    composerImpl8.startReusableNode();
                                                    if (composerImpl8.inserting) {
                                                        composerImpl8.createNode(function011);
                                                    } else {
                                                        composerImpl8.useNode();
                                                    }
                                                    AnchoredGroupPath.m237setimpl(composerImpl8, rowMeasurePolicy3, composeUiNode$Companion$SetModifier$120);
                                                    AnchoredGroupPath.m237setimpl(composerImpl8, currentCompositionLocalScope8, composeUiNode$Companion$SetModifier$1);
                                                    if (composerImpl8.inserting || !Intrinsics.areEqual(composerImpl8.rememberedValue(), Integer.valueOf(i23))) {
                                                        Scale$$ExternalSyntheticOutline0.m(i23, composerImpl8, i23, composeUiNode$Companion$SetModifier$124);
                                                    }
                                                    AnchoredGroupPath.m237setimpl(composerImpl8, materializeModifier8, composeUiNode$Companion$SetModifier$123);
                                                    composerImpl8.startReplaceGroup(1466195697);
                                                    int i24 = i16 <= 5 ? i16 : 5;
                                                    for (int i25 = 0; i25 < i24; i25++) {
                                                        Color2 = ColorKt.Color(Color.m319getRedimpl(r7), Color.m318getGreenimpl(r7), Color.m316getBlueimpl(r7), 0.8f, Color.m317getColorSpaceimpl(theme2.accent));
                                                        Dimension.m657SFIcon_UE9MAk("star.fill", null, 8, Color2, null, composerImpl8, 390, 18);
                                                    }
                                                    r2 = 0;
                                                    z15 = true;
                                                    composerImpl8.end(false);
                                                    composerImpl8.end(true);
                                                } else {
                                                    r2 = 0;
                                                    z15 = true;
                                                }
                                                composerImpl8.end(r2);
                                                composerImpl8.end(z15);
                                                composerImpl8.startReplaceGroup(-2064594962);
                                                function22 = function2;
                                                if (function22 != null) {
                                                    function22.invoke(composerImpl8, Integer.valueOf((int) r2));
                                                }
                                                composerImpl8.end(r2);
                                                composerImpl8.end(true);
                                            }
                                        }
                                    }
                                    z16 = true;
                                    if (z16) {
                                    }
                                }
                                composerImpl3 = composerImpl7;
                                composerImpl3.end(false);
                                composerImpl3.end(true);
                                composerImpl3.end(true);
                                OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(6));
                                ColumnMeasurePolicy columnMeasurePolicy22 = ColumnKt.columnMeasurePolicy(arrangement$Top$1, Alignment.Companion.End, composerImpl3, 48);
                                i15 = composerImpl3.compoundKeyHash;
                                PersistentCompositionLocalMap currentCompositionLocalScope72 = composerImpl3.currentCompositionLocalScope();
                                Modifier materializeModifier72 = Actual_jvmKt.materializeModifier(composerImpl3, companion);
                                composerImpl3.startReusableNode();
                                if (composerImpl3.inserting) {
                                }
                                AnchoredGroupPath.m237setimpl(composerImpl3, columnMeasurePolicy22, composeUiNode$Companion$SetModifier$120);
                                AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope72, composeUiNode$Companion$SetModifier$1);
                                if (composerImpl3.inserting) {
                                }
                                composeUiNode$Companion$SetModifier$18 = composeUiNode$Companion$SetModifier$122;
                                Scale$$ExternalSyntheticOutline0.m(i15, composerImpl3, i15, composeUiNode$Companion$SetModifier$18);
                                composeUiNode$Companion$SetModifier$19 = composeUiNode$Companion$SetModifier$121;
                                AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier72, composeUiNode$Companion$SetModifier$19);
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1232 = composeUiNode$Companion$SetModifier$19;
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1242 = composeUiNode$Companion$SetModifier$18;
                                Function0 function0112 = function06;
                                ComposerImpl composerImpl82 = composerImpl3;
                                TextKt.m227Text4IGK_g(Lifecycles.getTimecode(track2.duration), null, theme2.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(Double.valueOf(12.5d), null, true, composerImpl3, 2), composerImpl82, 0, 3072, 57338);
                                composerImpl82.startReplaceGroup(-884100278);
                                i16 = track2.rating;
                                if (i16 <= 0) {
                                }
                                composerImpl82.end(r2);
                                composerImpl82.end(z15);
                                composerImpl82.startReplaceGroup(-2064594962);
                                function22 = function2;
                                if (function22 != null) {
                                }
                                composerImpl82.end(r2);
                                composerImpl82.end(true);
                            }
                            return Unit.INSTANCE;
                        }
                    }, composerImpl), composerImpl, ((i8 << 3) & 896) | 1572864 | ((i8 << 9) & 7168) | ((i7 >> 15) & 57344), 34);
                    z7 = z10;
                    paddingValues3 = paddingValues4;
                    z8 = true;
                    z9 = true;
                }
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup != null) {
                    final Function1 function14 = function13;
                    final Function0 function04 = function03;
                    endRestartGroup.block = new Function2() { // from class: com.sonora.player.ui.common.ComponentsKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                            int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(i2);
                            Function0 function05 = function02;
                            int i13 = i3;
                            ComponentsKt.TrackRow(Track.this, modifier, z8, z7, z3, z4, z9, paddingValues3, function2, function14, function04, function05, (ComposerImpl) obj, updateChangedFlags, updateChangedFlags2, i13);
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            paddingValues2 = paddingValues;
            if ((100663296 & i) == 0) {
            }
            i6 = i3 & 512;
            if (i6 != 0) {
            }
            i7 = i11;
            int i122 = i2 | 6;
            if ((i2 & 48) == 0) {
            }
            i8 = i122;
            if ((i7 & 306783379) != 306783378) {
            }
            if (i10 != 0) {
            }
            final boolean z102 = z6;
            if (i5 != 0) {
            }
            function03 = null;
            if (i6 != 0) {
            }
            final Theme theme2 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
            final boolean z112 = true;
            final boolean z122 = true;
            final PaddingValues paddingValues52 = paddingValues4;
            CloseableKt.PressableBox(modifier.then(SizeKt.FillWholeMaxWidth), false, function02, null, function13, null, ThreadMap_jvmKt.rememberComposableLambda(-2004885113, new Function3() { // from class: com.sonora.player.ui.common.ComponentsKt$TrackRow$1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:100:0x070f  */
                /* JADX WARN: Removed duplicated region for block: B:103:0x05fe  */
                /* JADX WARN: Removed duplicated region for block: B:134:0x02b6  */
                /* JADX WARN: Removed duplicated region for block: B:144:0x0327  */
                /* JADX WARN: Removed duplicated region for block: B:159:0x03a4  */
                /* JADX WARN: Removed duplicated region for block: B:162:0x02be  */
                /* JADX WARN: Removed duplicated region for block: B:63:0x0567  */
                /* JADX WARN: Removed duplicated region for block: B:67:0x05f6  */
                /* JADX WARN: Removed duplicated region for block: B:76:0x0684  */
                /* JADX WARN: Removed duplicated region for block: B:95:0x0723  */
                /* JADX WARN: Type inference failed for: r2v2 */
                /* JADX WARN: Type inference failed for: r2v3, types: [boolean, int] */
                /* JADX WARN: Type inference failed for: r2v6 */
                @Override // kotlin.jvm.functions.Function3
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    BiasAlignment.Vertical vertical;
                    RowScopeInstance rowScopeInstance;
                    boolean z13;
                    Arrangement$End$1 arrangement$End$1;
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1;
                    int i13;
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12;
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13;
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14;
                    Function0 function042;
                    Modifier graphicsLayer;
                    int i14;
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15;
                    boolean z14;
                    long Color;
                    ComposerImpl composerImpl2;
                    Function0 function05;
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$16;
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$17;
                    ComposerImpl composerImpl3;
                    int i15;
                    Function0 function06;
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$18;
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$19;
                    int i16;
                    ?? r2;
                    boolean z15;
                    Function2 function22;
                    long Color2;
                    boolean z16;
                    long Color3;
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$110;
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$111;
                    String str;
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$112;
                    Function0 function07;
                    boolean z17;
                    ComposerImpl composerImpl4;
                    BoxScope PressableBox = (BoxScope) obj;
                    ComposerImpl composerImpl5 = (ComposerImpl) obj2;
                    int intValue = ((Number) obj3).intValue();
                    Intrinsics.checkNotNullParameter(PressableBox, "$this$PressableBox");
                    if ((intValue & 17) == 16 && composerImpl5.getSkipping()) {
                        composerImpl5.skipToGroupEnd();
                    } else {
                        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                        Modifier padding = OffsetKt.padding(SizeKt.FillWholeMaxWidth, PaddingValues.this);
                        BiasAlignment.Vertical vertical2 = Alignment.Companion.CenterVertically;
                        Arrangement$End$1 arrangement$End$12 = Arrangement.Start;
                        RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement$End$12, vertical2, composerImpl5, 48);
                        int i17 = composerImpl5.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl5.currentCompositionLocalScope();
                        Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl5, padding);
                        ComposeUiNode.Companion.getClass();
                        Function0 function08 = ComposeUiNode.Companion.Constructor;
                        composerImpl5.startReusableNode();
                        if (composerImpl5.inserting) {
                            composerImpl5.createNode(function08);
                        } else {
                            composerImpl5.useNode();
                        }
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$113 = ComposeUiNode.Companion.SetMeasurePolicy;
                        AnchoredGroupPath.m237setimpl(composerImpl5, rowMeasurePolicy, composeUiNode$Companion$SetModifier$113);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$114 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                        AnchoredGroupPath.m237setimpl(composerImpl5, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$114);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$115 = ComposeUiNode.Companion.SetCompositeKeyHash;
                        if (composerImpl5.inserting || !Intrinsics.areEqual(composerImpl5.rememberedValue(), Integer.valueOf(i17))) {
                            Scale$$ExternalSyntheticOutline0.m(i17, composerImpl5, i17, composeUiNode$Companion$SetModifier$115);
                        }
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$116 = ComposeUiNode.Companion.SetModifier;
                        AnchoredGroupPath.m237setimpl(composerImpl5, materializeModifier, composeUiNode$Companion$SetModifier$116);
                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        BiasAlignment biasAlignment = Alignment.Companion.Center;
                        boolean z18 = z102;
                        boolean z19 = z3;
                        boolean z20 = z4;
                        Theme theme22 = theme2;
                        Track track2 = track;
                        if (z18) {
                            composerImpl5.startReplaceGroup(418575330);
                            Modifier m107width3ABfNKs = SizeKt.m107width3ABfNKs(26);
                            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                            int i18 = composerImpl5.compoundKeyHash;
                            PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl5.currentCompositionLocalScope();
                            Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl5, m107width3ABfNKs);
                            composerImpl5.startReusableNode();
                            if (composerImpl5.inserting) {
                                composerImpl5.createNode(function08);
                            } else {
                                composerImpl5.useNode();
                            }
                            AnchoredGroupPath.m237setimpl(composerImpl5, maybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$113);
                            AnchoredGroupPath.m237setimpl(composerImpl5, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$114);
                            if (composerImpl5.inserting || !Intrinsics.areEqual(composerImpl5.rememberedValue(), Integer.valueOf(i18))) {
                                Scale$$ExternalSyntheticOutline0.m(i18, composerImpl5, i18, composeUiNode$Companion$SetModifier$115);
                            }
                            AnchoredGroupPath.m237setimpl(composerImpl5, materializeModifier2, composeUiNode$Companion$SetModifier$116);
                            if (z19) {
                                composerImpl5.startReplaceGroup(-1640286265);
                                composeUiNode$Companion$SetModifier$110 = composeUiNode$Companion$SetModifier$115;
                                composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$114;
                                composeUiNode$Companion$SetModifier$111 = composeUiNode$Companion$SetModifier$113;
                                ComponentsKt.m687PlayingIndicator3IgeMak(z20, theme22.accent, SizeKt.m103size3ABfNKs(companion, 14), composerImpl5, 384);
                                composerImpl5.end(false);
                                vertical = vertical2;
                                z17 = 0;
                                function07 = function08;
                                composeUiNode$Companion$SetModifier$112 = composeUiNode$Companion$SetModifier$116;
                                rowScopeInstance = rowScopeInstance2;
                                arrangement$End$1 = arrangement$End$12;
                                z13 = z19;
                                composerImpl4 = composerImpl5;
                            } else {
                                composeUiNode$Companion$SetModifier$110 = composeUiNode$Companion$SetModifier$115;
                                composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$114;
                                composeUiNode$Companion$SetModifier$111 = composeUiNode$Companion$SetModifier$113;
                                composerImpl5.startReplaceGroup(-1640136473);
                                Integer num = track2.trackNumber;
                                if (num == null || (str = num.toString()) == null) {
                                    str = "–";
                                }
                                composeUiNode$Companion$SetModifier$112 = composeUiNode$Companion$SetModifier$116;
                                rowScopeInstance = rowScopeInstance2;
                                arrangement$End$1 = arrangement$End$12;
                                vertical = vertical2;
                                function07 = function08;
                                z13 = z19;
                                TextKt.m227Text4IGK_g(str, null, theme22.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(13, null, true, composerImpl5, 2), composerImpl5, 0, 3072, 57338);
                                ComposerImpl composerImpl6 = composerImpl5;
                                z17 = 0;
                                composerImpl6.end(false);
                                composerImpl4 = composerImpl6;
                            }
                            composerImpl4.end(true);
                            OffsetKt.Spacer(composerImpl4, SizeKt.m107width3ABfNKs(12));
                            composerImpl4.end(z17);
                            i13 = z17;
                            composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$110;
                            composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$111;
                            composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$112;
                            function042 = function07;
                            composerImpl2 = composerImpl4;
                        } else {
                            vertical = vertical2;
                            rowScopeInstance = rowScopeInstance2;
                            z13 = z19;
                            arrangement$End$1 = arrangement$End$12;
                            composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$114;
                            if (z112) {
                                composerImpl5.startReplaceGroup(419200817);
                                float f = z13 ? 0.45f : 0.0f;
                                StaticProvidableCompositionLocal staticProvidableCompositionLocal = ArtworkAnchorsKt.LocalArtworkAnchors;
                                composerImpl5.startReplaceGroup(-1298898579);
                                final ArtworkAnchors artworkAnchors = (ArtworkAnchors) composerImpl5.consume(ArtworkAnchorsKt.LocalArtworkAnchors);
                                if (artworkAnchors == null) {
                                    composerImpl5.end(false);
                                } else {
                                    final boolean z21 = z13 && ((Boolean) composerImpl5.consume(ArtworkAnchorsKt.LocalArtworkAnchorsActive)).booleanValue();
                                    composerImpl5.startReplaceGroup(2135260760);
                                    Object rememberedValue = composerImpl5.rememberedValue();
                                    Object obj4 = Composer$Companion.Empty;
                                    if (rememberedValue == obj4) {
                                        rememberedValue = new ArtworkAnchor(ArtworkAnchorKind.row);
                                        composerImpl5.updateRememberedValue(rememberedValue);
                                    }
                                    final ArtworkAnchor artworkAnchor = (ArtworkAnchor) rememberedValue;
                                    composerImpl5.end(false);
                                    artworkAnchor.cornerFraction = 0.14583333f;
                                    artworkAnchor.scrim = f;
                                    Boolean valueOf = Boolean.valueOf(z21);
                                    composerImpl5.startReplaceGroup(2135266021);
                                    boolean changed = composerImpl5.changed(z21) | composerImpl5.changedInstance(artworkAnchors) | composerImpl5.changedInstance(artworkAnchor);
                                    Object rememberedValue2 = composerImpl5.rememberedValue();
                                    if (changed || rememberedValue2 == obj4) {
                                        rememberedValue2 = new Function1() { // from class: com.sonora.player.ui.common.ArtworkAnchorsKt$$ExternalSyntheticLambda5
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj5) {
                                                DisposableEffectScope DisposableEffect = (DisposableEffectScope) obj5;
                                                Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
                                                ArtworkAnchors artworkAnchors2 = artworkAnchors;
                                                ArtworkAnchor artworkAnchor2 = artworkAnchor;
                                                if (z21) {
                                                    artworkAnchors2.rows.add(artworkAnchor2);
                                                }
                                                return new RootViewKt$TabLifecycle$lambda$53$lambda$52$$inlined$onDispose$1(artworkAnchors2, 12, artworkAnchor2);
                                            }
                                        };
                                        composerImpl5.updateRememberedValue(rememberedValue2);
                                    }
                                    composerImpl5.end(false);
                                    AnchoredGroupPath.DisposableEffect(artworkAnchors, artworkAnchor, valueOf, (Function1) rememberedValue2, composerImpl5);
                                    if (z21) {
                                        composerImpl5.startReplaceGroup(2135274242);
                                        boolean changedInstance = composerImpl5.changedInstance(artworkAnchor);
                                        Object rememberedValue3 = composerImpl5.rememberedValue();
                                        if (changedInstance || rememberedValue3 == obj4) {
                                            rememberedValue3 = new ArtworkAnchorsKt$$ExternalSyntheticLambda4(artworkAnchor, 1);
                                            composerImpl5.updateRememberedValue(rememberedValue3);
                                        }
                                        composerImpl5.end(false);
                                        Modifier onGloballyPositioned = LayoutIdKt.onGloballyPositioned(companion, (Function1) rememberedValue3);
                                        composerImpl5.startReplaceGroup(2135275888);
                                        boolean changedInstance2 = composerImpl5.changedInstance(artworkAnchor);
                                        Object rememberedValue4 = composerImpl5.rememberedValue();
                                        if (changedInstance2 || rememberedValue4 == obj4) {
                                            rememberedValue4 = new ArtworkAnchorsKt$$ExternalSyntheticLambda4(artworkAnchor, 2);
                                            composerImpl5.updateRememberedValue(rememberedValue4);
                                        }
                                        composerImpl5.end(false);
                                        graphicsLayer = ColorKt.graphicsLayer(onGloballyPositioned, (Function1) rememberedValue4);
                                        composerImpl5.end(false);
                                        MeasurePolicy maybeCachedBoxMeasurePolicy22 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                                        i14 = composerImpl5.compoundKeyHash;
                                        PersistentCompositionLocalMap currentCompositionLocalScope32 = composerImpl5.currentCompositionLocalScope();
                                        Modifier materializeModifier32 = Actual_jvmKt.materializeModifier(composerImpl5, graphicsLayer);
                                        composerImpl5.startReusableNode();
                                        if (composerImpl5.inserting) {
                                            function042 = function08;
                                            composerImpl5.useNode();
                                        } else {
                                            function042 = function08;
                                            composerImpl5.createNode(function042);
                                        }
                                        AnchoredGroupPath.m237setimpl(composerImpl5, maybeCachedBoxMeasurePolicy22, composeUiNode$Companion$SetModifier$113);
                                        AnchoredGroupPath.m237setimpl(composerImpl5, currentCompositionLocalScope32, composeUiNode$Companion$SetModifier$1);
                                        if (composerImpl5.inserting && Intrinsics.areEqual(composerImpl5.rememberedValue(), Integer.valueOf(i14))) {
                                            composeUiNode$Companion$SetModifier$15 = composeUiNode$Companion$SetModifier$115;
                                        } else {
                                            composeUiNode$Companion$SetModifier$15 = composeUiNode$Companion$SetModifier$115;
                                            Scale$$ExternalSyntheticOutline0.m(i14, composerImpl5, i14, composeUiNode$Companion$SetModifier$15);
                                        }
                                        AnchoredGroupPath.m237setimpl(composerImpl5, materializeModifier32, composeUiNode$Companion$SetModifier$116);
                                        float f22 = 48;
                                        float f32 = 7;
                                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1172 = composeUiNode$Companion$SetModifier$15;
                                        ComponentsKt.m686ArtworkView1yyLQnY(f22, f32, 3456, 50, composerImpl5, null, track2.artworkKey, null, false);
                                        composerImpl5.startReplaceGroup(-884163725);
                                        if (z13) {
                                            composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$116;
                                            composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$1172;
                                            composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$113;
                                            z14 = true;
                                        } else {
                                            Modifier clip = ClipKt.clip(SizeKt.m103size3ABfNKs(companion, f22), RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(f32));
                                            int i19 = Color.$r8$clinit;
                                            Color = ColorKt.Color(Color.m319getRedimpl(r5), Color.m318getGreenimpl(r5), Color.m316getBlueimpl(r5), 0.45f, Color.m317getColorSpaceimpl(Color.Black));
                                            Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(clip, Color, ColorKt.RectangleShape);
                                            MeasurePolicy maybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                                            int i20 = composerImpl5.compoundKeyHash;
                                            PersistentCompositionLocalMap currentCompositionLocalScope4 = composerImpl5.currentCompositionLocalScope();
                                            Modifier materializeModifier4 = Actual_jvmKt.materializeModifier(composerImpl5, m34backgroundbw27NRU);
                                            composerImpl5.startReusableNode();
                                            if (composerImpl5.inserting) {
                                                composerImpl5.createNode(function042);
                                            } else {
                                                composerImpl5.useNode();
                                            }
                                            composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$113;
                                            AnchoredGroupPath.m237setimpl(composerImpl5, maybeCachedBoxMeasurePolicy3, composeUiNode$Companion$SetModifier$13);
                                            AnchoredGroupPath.m237setimpl(composerImpl5, currentCompositionLocalScope4, composeUiNode$Companion$SetModifier$1);
                                            if (composerImpl5.inserting || !Intrinsics.areEqual(composerImpl5.rememberedValue(), Integer.valueOf(i20))) {
                                                composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$1172;
                                                Scale$$ExternalSyntheticOutline0.m(i20, composerImpl5, i20, composeUiNode$Companion$SetModifier$12);
                                                composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$116;
                                            } else {
                                                composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$116;
                                                composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$1172;
                                            }
                                            AnchoredGroupPath.m237setimpl(composerImpl5, materializeModifier4, composeUiNode$Companion$SetModifier$14);
                                            ComponentsKt.m687PlayingIndicator3IgeMak(z20, Color.White, SizeKt.m103size3ABfNKs(companion, 16), composerImpl5, 432);
                                            z14 = true;
                                            composerImpl5.end(true);
                                        }
                                        i13 = 0;
                                        composerImpl5.end(false);
                                        composerImpl5.end(z14);
                                        OffsetKt.Spacer(composerImpl5, SizeKt.m107width3ABfNKs(12));
                                        composerImpl5.end(false);
                                        composerImpl2 = composerImpl5;
                                    } else {
                                        composerImpl5.end(false);
                                    }
                                }
                                graphicsLayer = companion;
                                MeasurePolicy maybeCachedBoxMeasurePolicy222 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                                i14 = composerImpl5.compoundKeyHash;
                                PersistentCompositionLocalMap currentCompositionLocalScope322 = composerImpl5.currentCompositionLocalScope();
                                Modifier materializeModifier322 = Actual_jvmKt.materializeModifier(composerImpl5, graphicsLayer);
                                composerImpl5.startReusableNode();
                                if (composerImpl5.inserting) {
                                }
                                AnchoredGroupPath.m237setimpl(composerImpl5, maybeCachedBoxMeasurePolicy222, composeUiNode$Companion$SetModifier$113);
                                AnchoredGroupPath.m237setimpl(composerImpl5, currentCompositionLocalScope322, composeUiNode$Companion$SetModifier$1);
                                if (composerImpl5.inserting) {
                                }
                                composeUiNode$Companion$SetModifier$15 = composeUiNode$Companion$SetModifier$115;
                                Scale$$ExternalSyntheticOutline0.m(i14, composerImpl5, i14, composeUiNode$Companion$SetModifier$15);
                                AnchoredGroupPath.m237setimpl(composerImpl5, materializeModifier322, composeUiNode$Companion$SetModifier$116);
                                float f222 = 48;
                                float f322 = 7;
                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$11722 = composeUiNode$Companion$SetModifier$15;
                                ComponentsKt.m686ArtworkView1yyLQnY(f222, f322, 3456, 50, composerImpl5, null, track2.artworkKey, null, false);
                                composerImpl5.startReplaceGroup(-884163725);
                                if (z13) {
                                }
                                i13 = 0;
                                composerImpl5.end(false);
                                composerImpl5.end(z14);
                                OffsetKt.Spacer(composerImpl5, SizeKt.m107width3ABfNKs(12));
                                composerImpl5.end(false);
                                composerImpl2 = composerImpl5;
                            } else {
                                i13 = 0;
                                composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$115;
                                composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$113;
                                composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$116;
                                function042 = function08;
                                composerImpl5.startReplaceGroup(420187764);
                                composerImpl5.end(false);
                                composerImpl2 = composerImpl5;
                            }
                        }
                        RowScopeInstance rowScopeInstance3 = rowScopeInstance;
                        Modifier weight = rowScopeInstance3.weight(companion, 1.0f, true);
                        Arrangement$Top$1 arrangement$Top$1 = Arrangement.Top;
                        ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement$Top$1, Alignment.Companion.Start, composerImpl2, i13);
                        int i21 = composerImpl2.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope5 = composerImpl2.currentCompositionLocalScope();
                        Modifier materializeModifier5 = Actual_jvmKt.materializeModifier(composerImpl2, weight);
                        composerImpl2.startReusableNode();
                        if (composerImpl2.inserting) {
                            composerImpl2.createNode(function042);
                        } else {
                            composerImpl2.useNode();
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl2, columnMeasurePolicy, composeUiNode$Companion$SetModifier$13);
                        AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope5, composeUiNode$Companion$SetModifier$1);
                        if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i21))) {
                            Scale$$ExternalSyntheticOutline0.m(i21, composerImpl2, i21, composeUiNode$Companion$SetModifier$12);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier5, composeUiNode$Companion$SetModifier$14);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$118 = composeUiNode$Companion$SetModifier$14;
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$119 = composeUiNode$Companion$SetModifier$12;
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$120 = composeUiNode$Companion$SetModifier$13;
                        Function0 function09 = function042;
                        ComposerImpl composerImpl7 = composerImpl2;
                        TextKt.m227Text4IGK_g(track2.getDisplayTitle(), null, z13 ? theme22.accent : theme22.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(15, z13 ? FontWeight.SemiBold : FontWeight.Normal, false, composerImpl2, 4), composerImpl7, 0, 3120, 55290);
                        float f4 = 3;
                        OffsetKt.Spacer(composerImpl7, SizeKt.m97height3ABfNKs(companion, f4));
                        RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement$End$1, vertical, composerImpl7, 48);
                        int i22 = composerImpl7.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope6 = composerImpl7.currentCompositionLocalScope();
                        Modifier materializeModifier6 = Actual_jvmKt.materializeModifier(composerImpl7, companion);
                        composerImpl7.startReusableNode();
                        if (composerImpl7.inserting) {
                            function05 = function09;
                            composerImpl7.createNode(function05);
                        } else {
                            function05 = function09;
                            composerImpl7.useNode();
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl7, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$120);
                        AnchoredGroupPath.m237setimpl(composerImpl7, currentCompositionLocalScope6, composeUiNode$Companion$SetModifier$1);
                        if (composerImpl7.inserting || !Intrinsics.areEqual(composerImpl7.rememberedValue(), Integer.valueOf(i22))) {
                            composeUiNode$Companion$SetModifier$16 = composeUiNode$Companion$SetModifier$119;
                            Scale$$ExternalSyntheticOutline0.m(i22, composerImpl7, i22, composeUiNode$Companion$SetModifier$16);
                            composeUiNode$Companion$SetModifier$17 = composeUiNode$Companion$SetModifier$118;
                        } else {
                            composeUiNode$Companion$SetModifier$17 = composeUiNode$Companion$SetModifier$118;
                            composeUiNode$Companion$SetModifier$16 = composeUiNode$Companion$SetModifier$119;
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl7, materializeModifier6, composeUiNode$Companion$SetModifier$17);
                        Function0 function010 = function05;
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$121 = composeUiNode$Companion$SetModifier$17;
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$122 = composeUiNode$Companion$SetModifier$16;
                        TextKt.m227Text4IGK_g(track2.getDisplayArtist(), rowScopeInstance3.weight(companion, 1.0f, false), theme22.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(Double.valueOf(12.5d), null, false, composerImpl7, 6), composerImpl7, 0, 3120, 55288);
                        composerImpl7.startReplaceGroup(1466166496);
                        if (z122) {
                            if (track2.sampleRate < 88200.0d) {
                                Integer num2 = track2.bitDepth;
                                if ((num2 != null ? num2.intValue() : 16) <= 16) {
                                    z16 = false;
                                    if (z16) {
                                        OffsetKt.Spacer(composerImpl7, SizeKt.m107width3ABfNKs(5));
                                        TextStyle system = ImageLoaders.system(8, FontWeight.Black, false, composerImpl7, 4);
                                        long j = theme22.accent;
                                        Color3 = ColorKt.Color(Color.m319getRedimpl(j), Color.m318getGreenimpl(j), Color.m316getBlueimpl(j), 0.18f, Color.m317getColorSpaceimpl(j));
                                        TextKt.m227Text4IGK_g("HI-RES", OffsetKt.m91paddingVpY3zN4(ImageKt.m34backgroundbw27NRU(companion, Color3, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(f4)), 4, (float) 1.5d), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, system, composerImpl7, 6, 3072, 57336);
                                        composerImpl3 = composerImpl7;
                                        composerImpl3.end(false);
                                        composerImpl3.end(true);
                                        composerImpl3.end(true);
                                        OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(6));
                                        ColumnMeasurePolicy columnMeasurePolicy22 = ColumnKt.columnMeasurePolicy(arrangement$Top$1, Alignment.Companion.End, composerImpl3, 48);
                                        i15 = composerImpl3.compoundKeyHash;
                                        PersistentCompositionLocalMap currentCompositionLocalScope72 = composerImpl3.currentCompositionLocalScope();
                                        Modifier materializeModifier72 = Actual_jvmKt.materializeModifier(composerImpl3, companion);
                                        composerImpl3.startReusableNode();
                                        if (composerImpl3.inserting) {
                                            function06 = function010;
                                            composerImpl3.useNode();
                                        } else {
                                            function06 = function010;
                                            composerImpl3.createNode(function06);
                                        }
                                        AnchoredGroupPath.m237setimpl(composerImpl3, columnMeasurePolicy22, composeUiNode$Companion$SetModifier$120);
                                        AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope72, composeUiNode$Companion$SetModifier$1);
                                        if (composerImpl3.inserting && Intrinsics.areEqual(composerImpl3.rememberedValue(), Integer.valueOf(i15))) {
                                            composeUiNode$Companion$SetModifier$19 = composeUiNode$Companion$SetModifier$121;
                                            composeUiNode$Companion$SetModifier$18 = composeUiNode$Companion$SetModifier$122;
                                        } else {
                                            composeUiNode$Companion$SetModifier$18 = composeUiNode$Companion$SetModifier$122;
                                            Scale$$ExternalSyntheticOutline0.m(i15, composerImpl3, i15, composeUiNode$Companion$SetModifier$18);
                                            composeUiNode$Companion$SetModifier$19 = composeUiNode$Companion$SetModifier$121;
                                        }
                                        AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier72, composeUiNode$Companion$SetModifier$19);
                                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1232 = composeUiNode$Companion$SetModifier$19;
                                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1242 = composeUiNode$Companion$SetModifier$18;
                                        Function0 function0112 = function06;
                                        ComposerImpl composerImpl82 = composerImpl3;
                                        TextKt.m227Text4IGK_g(Lifecycles.getTimecode(track2.duration), null, theme22.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(Double.valueOf(12.5d), null, true, composerImpl3, 2), composerImpl82, 0, 3072, 57338);
                                        composerImpl82.startReplaceGroup(-884100278);
                                        i16 = track2.rating;
                                        if (i16 <= 0) {
                                            OffsetKt.Spacer(composerImpl82, SizeKt.m97height3ABfNKs(companion, f4));
                                            RowMeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(new Arrangement.SpacedAligned(1), Alignment.Companion.Top, composerImpl82, 6);
                                            int i23 = composerImpl82.compoundKeyHash;
                                            PersistentCompositionLocalMap currentCompositionLocalScope8 = composerImpl82.currentCompositionLocalScope();
                                            Modifier materializeModifier8 = Actual_jvmKt.materializeModifier(composerImpl82, companion);
                                            composerImpl82.startReusableNode();
                                            if (composerImpl82.inserting) {
                                                composerImpl82.createNode(function0112);
                                            } else {
                                                composerImpl82.useNode();
                                            }
                                            AnchoredGroupPath.m237setimpl(composerImpl82, rowMeasurePolicy3, composeUiNode$Companion$SetModifier$120);
                                            AnchoredGroupPath.m237setimpl(composerImpl82, currentCompositionLocalScope8, composeUiNode$Companion$SetModifier$1);
                                            if (composerImpl82.inserting || !Intrinsics.areEqual(composerImpl82.rememberedValue(), Integer.valueOf(i23))) {
                                                Scale$$ExternalSyntheticOutline0.m(i23, composerImpl82, i23, composeUiNode$Companion$SetModifier$1242);
                                            }
                                            AnchoredGroupPath.m237setimpl(composerImpl82, materializeModifier8, composeUiNode$Companion$SetModifier$1232);
                                            composerImpl82.startReplaceGroup(1466195697);
                                            int i24 = i16 <= 5 ? i16 : 5;
                                            for (int i25 = 0; i25 < i24; i25++) {
                                                Color2 = ColorKt.Color(Color.m319getRedimpl(r7), Color.m318getGreenimpl(r7), Color.m316getBlueimpl(r7), 0.8f, Color.m317getColorSpaceimpl(theme22.accent));
                                                Dimension.m657SFIcon_UE9MAk("star.fill", null, 8, Color2, null, composerImpl82, 390, 18);
                                            }
                                            r2 = 0;
                                            z15 = true;
                                            composerImpl82.end(false);
                                            composerImpl82.end(true);
                                        } else {
                                            r2 = 0;
                                            z15 = true;
                                        }
                                        composerImpl82.end(r2);
                                        composerImpl82.end(z15);
                                        composerImpl82.startReplaceGroup(-2064594962);
                                        function22 = function2;
                                        if (function22 != null) {
                                            function22.invoke(composerImpl82, Integer.valueOf((int) r2));
                                        }
                                        composerImpl82.end(r2);
                                        composerImpl82.end(true);
                                    }
                                }
                            }
                            z16 = true;
                            if (z16) {
                            }
                        }
                        composerImpl3 = composerImpl7;
                        composerImpl3.end(false);
                        composerImpl3.end(true);
                        composerImpl3.end(true);
                        OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(6));
                        ColumnMeasurePolicy columnMeasurePolicy222 = ColumnKt.columnMeasurePolicy(arrangement$Top$1, Alignment.Companion.End, composerImpl3, 48);
                        i15 = composerImpl3.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope722 = composerImpl3.currentCompositionLocalScope();
                        Modifier materializeModifier722 = Actual_jvmKt.materializeModifier(composerImpl3, companion);
                        composerImpl3.startReusableNode();
                        if (composerImpl3.inserting) {
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl3, columnMeasurePolicy222, composeUiNode$Companion$SetModifier$120);
                        AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope722, composeUiNode$Companion$SetModifier$1);
                        if (composerImpl3.inserting) {
                        }
                        composeUiNode$Companion$SetModifier$18 = composeUiNode$Companion$SetModifier$122;
                        Scale$$ExternalSyntheticOutline0.m(i15, composerImpl3, i15, composeUiNode$Companion$SetModifier$18);
                        composeUiNode$Companion$SetModifier$19 = composeUiNode$Companion$SetModifier$121;
                        AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier722, composeUiNode$Companion$SetModifier$19);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12322 = composeUiNode$Companion$SetModifier$19;
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12422 = composeUiNode$Companion$SetModifier$18;
                        Function0 function01122 = function06;
                        ComposerImpl composerImpl822 = composerImpl3;
                        TextKt.m227Text4IGK_g(Lifecycles.getTimecode(track2.duration), null, theme22.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(Double.valueOf(12.5d), null, true, composerImpl3, 2), composerImpl822, 0, 3072, 57338);
                        composerImpl822.startReplaceGroup(-884100278);
                        i16 = track2.rating;
                        if (i16 <= 0) {
                        }
                        composerImpl822.end(r2);
                        composerImpl822.end(z15);
                        composerImpl822.startReplaceGroup(-2064594962);
                        function22 = function2;
                        if (function22 != null) {
                        }
                        composerImpl822.end(r2);
                        composerImpl822.end(true);
                    }
                    return Unit.INSTANCE;
                }
            }, composerImpl), composerImpl, ((i8 << 3) & 896) | 1572864 | ((i8 << 9) & 7168) | ((i7 >> 15) & 57344), 34);
            z7 = z102;
            paddingValues3 = paddingValues4;
            z8 = true;
            z9 = true;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        z6 = z2;
        if ((i & 24576) == 0) {
        }
        if ((196608 & i) == 0) {
        }
        int i112 = i9 | 1572864;
        i5 = i3 & 128;
        if (i5 == 0) {
        }
        paddingValues2 = paddingValues;
        if ((100663296 & i) == 0) {
        }
        i6 = i3 & 512;
        if (i6 != 0) {
        }
        i7 = i112;
        int i1222 = i2 | 6;
        if ((i2 & 48) == 0) {
        }
        i8 = i1222;
        if ((i7 & 306783379) != 306783378) {
        }
        if (i10 != 0) {
        }
        final boolean z1022 = z6;
        if (i5 != 0) {
        }
        function03 = null;
        if (i6 != 0) {
        }
        final Theme theme22 = (Theme) composerImpl.consume(SonoraThemeKt.LocalTheme);
        final boolean z1122 = true;
        final boolean z1222 = true;
        final PaddingValues paddingValues522 = paddingValues4;
        CloseableKt.PressableBox(modifier.then(SizeKt.FillWholeMaxWidth), false, function02, null, function13, null, ThreadMap_jvmKt.rememberComposableLambda(-2004885113, new Function3() { // from class: com.sonora.player.ui.common.ComponentsKt$TrackRow$1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:100:0x070f  */
            /* JADX WARN: Removed duplicated region for block: B:103:0x05fe  */
            /* JADX WARN: Removed duplicated region for block: B:134:0x02b6  */
            /* JADX WARN: Removed duplicated region for block: B:144:0x0327  */
            /* JADX WARN: Removed duplicated region for block: B:159:0x03a4  */
            /* JADX WARN: Removed duplicated region for block: B:162:0x02be  */
            /* JADX WARN: Removed duplicated region for block: B:63:0x0567  */
            /* JADX WARN: Removed duplicated region for block: B:67:0x05f6  */
            /* JADX WARN: Removed duplicated region for block: B:76:0x0684  */
            /* JADX WARN: Removed duplicated region for block: B:95:0x0723  */
            /* JADX WARN: Type inference failed for: r2v2 */
            /* JADX WARN: Type inference failed for: r2v3, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r2v6 */
            @Override // kotlin.jvm.functions.Function3
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                BiasAlignment.Vertical vertical;
                RowScopeInstance rowScopeInstance;
                boolean z13;
                Arrangement$End$1 arrangement$End$1;
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1;
                int i13;
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12;
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13;
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14;
                Function0 function042;
                Modifier graphicsLayer;
                int i14;
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$15;
                boolean z14;
                long Color;
                ComposerImpl composerImpl2;
                Function0 function05;
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$16;
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$17;
                ComposerImpl composerImpl3;
                int i15;
                Function0 function06;
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$18;
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$19;
                int i16;
                ?? r2;
                boolean z15;
                Function2 function22;
                long Color2;
                boolean z16;
                long Color3;
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$110;
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$111;
                String str;
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$112;
                Function0 function07;
                boolean z17;
                ComposerImpl composerImpl4;
                BoxScope PressableBox = (BoxScope) obj;
                ComposerImpl composerImpl5 = (ComposerImpl) obj2;
                int intValue = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(PressableBox, "$this$PressableBox");
                if ((intValue & 17) == 16 && composerImpl5.getSkipping()) {
                    composerImpl5.skipToGroupEnd();
                } else {
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    Modifier padding = OffsetKt.padding(SizeKt.FillWholeMaxWidth, PaddingValues.this);
                    BiasAlignment.Vertical vertical2 = Alignment.Companion.CenterVertically;
                    Arrangement$End$1 arrangement$End$12 = Arrangement.Start;
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement$End$12, vertical2, composerImpl5, 48);
                    int i17 = composerImpl5.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl5.currentCompositionLocalScope();
                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl5, padding);
                    ComposeUiNode.Companion.getClass();
                    Function0 function08 = ComposeUiNode.Companion.Constructor;
                    composerImpl5.startReusableNode();
                    if (composerImpl5.inserting) {
                        composerImpl5.createNode(function08);
                    } else {
                        composerImpl5.useNode();
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$113 = ComposeUiNode.Companion.SetMeasurePolicy;
                    AnchoredGroupPath.m237setimpl(composerImpl5, rowMeasurePolicy, composeUiNode$Companion$SetModifier$113);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$114 = ComposeUiNode.Companion.SetResolvedCompositionLocals;
                    AnchoredGroupPath.m237setimpl(composerImpl5, currentCompositionLocalScope, composeUiNode$Companion$SetModifier$114);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$115 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl5.inserting || !Intrinsics.areEqual(composerImpl5.rememberedValue(), Integer.valueOf(i17))) {
                        Scale$$ExternalSyntheticOutline0.m(i17, composerImpl5, i17, composeUiNode$Companion$SetModifier$115);
                    }
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$116 = ComposeUiNode.Companion.SetModifier;
                    AnchoredGroupPath.m237setimpl(composerImpl5, materializeModifier, composeUiNode$Companion$SetModifier$116);
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    BiasAlignment biasAlignment = Alignment.Companion.Center;
                    boolean z18 = z1022;
                    boolean z19 = z3;
                    boolean z20 = z4;
                    Theme theme222 = theme22;
                    Track track2 = track;
                    if (z18) {
                        composerImpl5.startReplaceGroup(418575330);
                        Modifier m107width3ABfNKs = SizeKt.m107width3ABfNKs(26);
                        MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                        int i18 = composerImpl5.compoundKeyHash;
                        PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl5.currentCompositionLocalScope();
                        Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl5, m107width3ABfNKs);
                        composerImpl5.startReusableNode();
                        if (composerImpl5.inserting) {
                            composerImpl5.createNode(function08);
                        } else {
                            composerImpl5.useNode();
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl5, maybeCachedBoxMeasurePolicy, composeUiNode$Companion$SetModifier$113);
                        AnchoredGroupPath.m237setimpl(composerImpl5, currentCompositionLocalScope2, composeUiNode$Companion$SetModifier$114);
                        if (composerImpl5.inserting || !Intrinsics.areEqual(composerImpl5.rememberedValue(), Integer.valueOf(i18))) {
                            Scale$$ExternalSyntheticOutline0.m(i18, composerImpl5, i18, composeUiNode$Companion$SetModifier$115);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl5, materializeModifier2, composeUiNode$Companion$SetModifier$116);
                        if (z19) {
                            composerImpl5.startReplaceGroup(-1640286265);
                            composeUiNode$Companion$SetModifier$110 = composeUiNode$Companion$SetModifier$115;
                            composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$114;
                            composeUiNode$Companion$SetModifier$111 = composeUiNode$Companion$SetModifier$113;
                            ComponentsKt.m687PlayingIndicator3IgeMak(z20, theme222.accent, SizeKt.m103size3ABfNKs(companion, 14), composerImpl5, 384);
                            composerImpl5.end(false);
                            vertical = vertical2;
                            z17 = 0;
                            function07 = function08;
                            composeUiNode$Companion$SetModifier$112 = composeUiNode$Companion$SetModifier$116;
                            rowScopeInstance = rowScopeInstance2;
                            arrangement$End$1 = arrangement$End$12;
                            z13 = z19;
                            composerImpl4 = composerImpl5;
                        } else {
                            composeUiNode$Companion$SetModifier$110 = composeUiNode$Companion$SetModifier$115;
                            composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$114;
                            composeUiNode$Companion$SetModifier$111 = composeUiNode$Companion$SetModifier$113;
                            composerImpl5.startReplaceGroup(-1640136473);
                            Integer num = track2.trackNumber;
                            if (num == null || (str = num.toString()) == null) {
                                str = "–";
                            }
                            composeUiNode$Companion$SetModifier$112 = composeUiNode$Companion$SetModifier$116;
                            rowScopeInstance = rowScopeInstance2;
                            arrangement$End$1 = arrangement$End$12;
                            vertical = vertical2;
                            function07 = function08;
                            z13 = z19;
                            TextKt.m227Text4IGK_g(str, null, theme222.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(13, null, true, composerImpl5, 2), composerImpl5, 0, 3072, 57338);
                            ComposerImpl composerImpl6 = composerImpl5;
                            z17 = 0;
                            composerImpl6.end(false);
                            composerImpl4 = composerImpl6;
                        }
                        composerImpl4.end(true);
                        OffsetKt.Spacer(composerImpl4, SizeKt.m107width3ABfNKs(12));
                        composerImpl4.end(z17);
                        i13 = z17;
                        composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$110;
                        composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$111;
                        composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$112;
                        function042 = function07;
                        composerImpl2 = composerImpl4;
                    } else {
                        vertical = vertical2;
                        rowScopeInstance = rowScopeInstance2;
                        z13 = z19;
                        arrangement$End$1 = arrangement$End$12;
                        composeUiNode$Companion$SetModifier$1 = composeUiNode$Companion$SetModifier$114;
                        if (z1122) {
                            composerImpl5.startReplaceGroup(419200817);
                            float f = z13 ? 0.45f : 0.0f;
                            StaticProvidableCompositionLocal staticProvidableCompositionLocal = ArtworkAnchorsKt.LocalArtworkAnchors;
                            composerImpl5.startReplaceGroup(-1298898579);
                            final ArtworkAnchors artworkAnchors = (ArtworkAnchors) composerImpl5.consume(ArtworkAnchorsKt.LocalArtworkAnchors);
                            if (artworkAnchors == null) {
                                composerImpl5.end(false);
                            } else {
                                final boolean z21 = z13 && ((Boolean) composerImpl5.consume(ArtworkAnchorsKt.LocalArtworkAnchorsActive)).booleanValue();
                                composerImpl5.startReplaceGroup(2135260760);
                                Object rememberedValue = composerImpl5.rememberedValue();
                                Object obj4 = Composer$Companion.Empty;
                                if (rememberedValue == obj4) {
                                    rememberedValue = new ArtworkAnchor(ArtworkAnchorKind.row);
                                    composerImpl5.updateRememberedValue(rememberedValue);
                                }
                                final ArtworkAnchor artworkAnchor = (ArtworkAnchor) rememberedValue;
                                composerImpl5.end(false);
                                artworkAnchor.cornerFraction = 0.14583333f;
                                artworkAnchor.scrim = f;
                                Boolean valueOf = Boolean.valueOf(z21);
                                composerImpl5.startReplaceGroup(2135266021);
                                boolean changed = composerImpl5.changed(z21) | composerImpl5.changedInstance(artworkAnchors) | composerImpl5.changedInstance(artworkAnchor);
                                Object rememberedValue2 = composerImpl5.rememberedValue();
                                if (changed || rememberedValue2 == obj4) {
                                    rememberedValue2 = new Function1() { // from class: com.sonora.player.ui.common.ArtworkAnchorsKt$$ExternalSyntheticLambda5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj5) {
                                            DisposableEffectScope DisposableEffect = (DisposableEffectScope) obj5;
                                            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
                                            ArtworkAnchors artworkAnchors2 = artworkAnchors;
                                            ArtworkAnchor artworkAnchor2 = artworkAnchor;
                                            if (z21) {
                                                artworkAnchors2.rows.add(artworkAnchor2);
                                            }
                                            return new RootViewKt$TabLifecycle$lambda$53$lambda$52$$inlined$onDispose$1(artworkAnchors2, 12, artworkAnchor2);
                                        }
                                    };
                                    composerImpl5.updateRememberedValue(rememberedValue2);
                                }
                                composerImpl5.end(false);
                                AnchoredGroupPath.DisposableEffect(artworkAnchors, artworkAnchor, valueOf, (Function1) rememberedValue2, composerImpl5);
                                if (z21) {
                                    composerImpl5.startReplaceGroup(2135274242);
                                    boolean changedInstance = composerImpl5.changedInstance(artworkAnchor);
                                    Object rememberedValue3 = composerImpl5.rememberedValue();
                                    if (changedInstance || rememberedValue3 == obj4) {
                                        rememberedValue3 = new ArtworkAnchorsKt$$ExternalSyntheticLambda4(artworkAnchor, 1);
                                        composerImpl5.updateRememberedValue(rememberedValue3);
                                    }
                                    composerImpl5.end(false);
                                    Modifier onGloballyPositioned = LayoutIdKt.onGloballyPositioned(companion, (Function1) rememberedValue3);
                                    composerImpl5.startReplaceGroup(2135275888);
                                    boolean changedInstance2 = composerImpl5.changedInstance(artworkAnchor);
                                    Object rememberedValue4 = composerImpl5.rememberedValue();
                                    if (changedInstance2 || rememberedValue4 == obj4) {
                                        rememberedValue4 = new ArtworkAnchorsKt$$ExternalSyntheticLambda4(artworkAnchor, 2);
                                        composerImpl5.updateRememberedValue(rememberedValue4);
                                    }
                                    composerImpl5.end(false);
                                    graphicsLayer = ColorKt.graphicsLayer(onGloballyPositioned, (Function1) rememberedValue4);
                                    composerImpl5.end(false);
                                    MeasurePolicy maybeCachedBoxMeasurePolicy222 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                                    i14 = composerImpl5.compoundKeyHash;
                                    PersistentCompositionLocalMap currentCompositionLocalScope322 = composerImpl5.currentCompositionLocalScope();
                                    Modifier materializeModifier322 = Actual_jvmKt.materializeModifier(composerImpl5, graphicsLayer);
                                    composerImpl5.startReusableNode();
                                    if (composerImpl5.inserting) {
                                        function042 = function08;
                                        composerImpl5.useNode();
                                    } else {
                                        function042 = function08;
                                        composerImpl5.createNode(function042);
                                    }
                                    AnchoredGroupPath.m237setimpl(composerImpl5, maybeCachedBoxMeasurePolicy222, composeUiNode$Companion$SetModifier$113);
                                    AnchoredGroupPath.m237setimpl(composerImpl5, currentCompositionLocalScope322, composeUiNode$Companion$SetModifier$1);
                                    if (composerImpl5.inserting && Intrinsics.areEqual(composerImpl5.rememberedValue(), Integer.valueOf(i14))) {
                                        composeUiNode$Companion$SetModifier$15 = composeUiNode$Companion$SetModifier$115;
                                    } else {
                                        composeUiNode$Companion$SetModifier$15 = composeUiNode$Companion$SetModifier$115;
                                        Scale$$ExternalSyntheticOutline0.m(i14, composerImpl5, i14, composeUiNode$Companion$SetModifier$15);
                                    }
                                    AnchoredGroupPath.m237setimpl(composerImpl5, materializeModifier322, composeUiNode$Companion$SetModifier$116);
                                    float f222 = 48;
                                    float f322 = 7;
                                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$11722 = composeUiNode$Companion$SetModifier$15;
                                    ComponentsKt.m686ArtworkView1yyLQnY(f222, f322, 3456, 50, composerImpl5, null, track2.artworkKey, null, false);
                                    composerImpl5.startReplaceGroup(-884163725);
                                    if (z13) {
                                        composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$116;
                                        composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$11722;
                                        composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$113;
                                        z14 = true;
                                    } else {
                                        Modifier clip = ClipKt.clip(SizeKt.m103size3ABfNKs(companion, f222), RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(f322));
                                        int i19 = Color.$r8$clinit;
                                        Color = ColorKt.Color(Color.m319getRedimpl(r5), Color.m318getGreenimpl(r5), Color.m316getBlueimpl(r5), 0.45f, Color.m317getColorSpaceimpl(Color.Black));
                                        Modifier m34backgroundbw27NRU = ImageKt.m34backgroundbw27NRU(clip, Color, ColorKt.RectangleShape);
                                        MeasurePolicy maybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                                        int i20 = composerImpl5.compoundKeyHash;
                                        PersistentCompositionLocalMap currentCompositionLocalScope4 = composerImpl5.currentCompositionLocalScope();
                                        Modifier materializeModifier4 = Actual_jvmKt.materializeModifier(composerImpl5, m34backgroundbw27NRU);
                                        composerImpl5.startReusableNode();
                                        if (composerImpl5.inserting) {
                                            composerImpl5.createNode(function042);
                                        } else {
                                            composerImpl5.useNode();
                                        }
                                        composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$113;
                                        AnchoredGroupPath.m237setimpl(composerImpl5, maybeCachedBoxMeasurePolicy3, composeUiNode$Companion$SetModifier$13);
                                        AnchoredGroupPath.m237setimpl(composerImpl5, currentCompositionLocalScope4, composeUiNode$Companion$SetModifier$1);
                                        if (composerImpl5.inserting || !Intrinsics.areEqual(composerImpl5.rememberedValue(), Integer.valueOf(i20))) {
                                            composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$11722;
                                            Scale$$ExternalSyntheticOutline0.m(i20, composerImpl5, i20, composeUiNode$Companion$SetModifier$12);
                                            composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$116;
                                        } else {
                                            composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$116;
                                            composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$11722;
                                        }
                                        AnchoredGroupPath.m237setimpl(composerImpl5, materializeModifier4, composeUiNode$Companion$SetModifier$14);
                                        ComponentsKt.m687PlayingIndicator3IgeMak(z20, Color.White, SizeKt.m103size3ABfNKs(companion, 16), composerImpl5, 432);
                                        z14 = true;
                                        composerImpl5.end(true);
                                    }
                                    i13 = 0;
                                    composerImpl5.end(false);
                                    composerImpl5.end(z14);
                                    OffsetKt.Spacer(composerImpl5, SizeKt.m107width3ABfNKs(12));
                                    composerImpl5.end(false);
                                    composerImpl2 = composerImpl5;
                                } else {
                                    composerImpl5.end(false);
                                }
                            }
                            graphicsLayer = companion;
                            MeasurePolicy maybeCachedBoxMeasurePolicy2222 = BoxKt.maybeCachedBoxMeasurePolicy(biasAlignment, false);
                            i14 = composerImpl5.compoundKeyHash;
                            PersistentCompositionLocalMap currentCompositionLocalScope3222 = composerImpl5.currentCompositionLocalScope();
                            Modifier materializeModifier3222 = Actual_jvmKt.materializeModifier(composerImpl5, graphicsLayer);
                            composerImpl5.startReusableNode();
                            if (composerImpl5.inserting) {
                            }
                            AnchoredGroupPath.m237setimpl(composerImpl5, maybeCachedBoxMeasurePolicy2222, composeUiNode$Companion$SetModifier$113);
                            AnchoredGroupPath.m237setimpl(composerImpl5, currentCompositionLocalScope3222, composeUiNode$Companion$SetModifier$1);
                            if (composerImpl5.inserting) {
                            }
                            composeUiNode$Companion$SetModifier$15 = composeUiNode$Companion$SetModifier$115;
                            Scale$$ExternalSyntheticOutline0.m(i14, composerImpl5, i14, composeUiNode$Companion$SetModifier$15);
                            AnchoredGroupPath.m237setimpl(composerImpl5, materializeModifier3222, composeUiNode$Companion$SetModifier$116);
                            float f2222 = 48;
                            float f3222 = 7;
                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$117222 = composeUiNode$Companion$SetModifier$15;
                            ComponentsKt.m686ArtworkView1yyLQnY(f2222, f3222, 3456, 50, composerImpl5, null, track2.artworkKey, null, false);
                            composerImpl5.startReplaceGroup(-884163725);
                            if (z13) {
                            }
                            i13 = 0;
                            composerImpl5.end(false);
                            composerImpl5.end(z14);
                            OffsetKt.Spacer(composerImpl5, SizeKt.m107width3ABfNKs(12));
                            composerImpl5.end(false);
                            composerImpl2 = composerImpl5;
                        } else {
                            i13 = 0;
                            composeUiNode$Companion$SetModifier$12 = composeUiNode$Companion$SetModifier$115;
                            composeUiNode$Companion$SetModifier$13 = composeUiNode$Companion$SetModifier$113;
                            composeUiNode$Companion$SetModifier$14 = composeUiNode$Companion$SetModifier$116;
                            function042 = function08;
                            composerImpl5.startReplaceGroup(420187764);
                            composerImpl5.end(false);
                            composerImpl2 = composerImpl5;
                        }
                    }
                    RowScopeInstance rowScopeInstance3 = rowScopeInstance;
                    Modifier weight = rowScopeInstance3.weight(companion, 1.0f, true);
                    Arrangement$Top$1 arrangement$Top$1 = Arrangement.Top;
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement$Top$1, Alignment.Companion.Start, composerImpl2, i13);
                    int i21 = composerImpl2.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope5 = composerImpl2.currentCompositionLocalScope();
                    Modifier materializeModifier5 = Actual_jvmKt.materializeModifier(composerImpl2, weight);
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(function042);
                    } else {
                        composerImpl2.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl2, columnMeasurePolicy, composeUiNode$Companion$SetModifier$13);
                    AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope5, composeUiNode$Companion$SetModifier$1);
                    if (composerImpl2.inserting || !Intrinsics.areEqual(composerImpl2.rememberedValue(), Integer.valueOf(i21))) {
                        Scale$$ExternalSyntheticOutline0.m(i21, composerImpl2, i21, composeUiNode$Companion$SetModifier$12);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier5, composeUiNode$Companion$SetModifier$14);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$118 = composeUiNode$Companion$SetModifier$14;
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$119 = composeUiNode$Companion$SetModifier$12;
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$120 = composeUiNode$Companion$SetModifier$13;
                    Function0 function09 = function042;
                    ComposerImpl composerImpl7 = composerImpl2;
                    TextKt.m227Text4IGK_g(track2.getDisplayTitle(), null, z13 ? theme222.accent : theme222.textPrimary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(15, z13 ? FontWeight.SemiBold : FontWeight.Normal, false, composerImpl2, 4), composerImpl7, 0, 3120, 55290);
                    float f4 = 3;
                    OffsetKt.Spacer(composerImpl7, SizeKt.m97height3ABfNKs(companion, f4));
                    RowMeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement$End$1, vertical, composerImpl7, 48);
                    int i22 = composerImpl7.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope6 = composerImpl7.currentCompositionLocalScope();
                    Modifier materializeModifier6 = Actual_jvmKt.materializeModifier(composerImpl7, companion);
                    composerImpl7.startReusableNode();
                    if (composerImpl7.inserting) {
                        function05 = function09;
                        composerImpl7.createNode(function05);
                    } else {
                        function05 = function09;
                        composerImpl7.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl7, rowMeasurePolicy2, composeUiNode$Companion$SetModifier$120);
                    AnchoredGroupPath.m237setimpl(composerImpl7, currentCompositionLocalScope6, composeUiNode$Companion$SetModifier$1);
                    if (composerImpl7.inserting || !Intrinsics.areEqual(composerImpl7.rememberedValue(), Integer.valueOf(i22))) {
                        composeUiNode$Companion$SetModifier$16 = composeUiNode$Companion$SetModifier$119;
                        Scale$$ExternalSyntheticOutline0.m(i22, composerImpl7, i22, composeUiNode$Companion$SetModifier$16);
                        composeUiNode$Companion$SetModifier$17 = composeUiNode$Companion$SetModifier$118;
                    } else {
                        composeUiNode$Companion$SetModifier$17 = composeUiNode$Companion$SetModifier$118;
                        composeUiNode$Companion$SetModifier$16 = composeUiNode$Companion$SetModifier$119;
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl7, materializeModifier6, composeUiNode$Companion$SetModifier$17);
                    Function0 function010 = function05;
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$121 = composeUiNode$Companion$SetModifier$17;
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$122 = composeUiNode$Companion$SetModifier$16;
                    TextKt.m227Text4IGK_g(track2.getDisplayArtist(), rowScopeInstance3.weight(companion, 1.0f, false), theme222.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ImageLoaders.system(Double.valueOf(12.5d), null, false, composerImpl7, 6), composerImpl7, 0, 3120, 55288);
                    composerImpl7.startReplaceGroup(1466166496);
                    if (z1222) {
                        if (track2.sampleRate < 88200.0d) {
                            Integer num2 = track2.bitDepth;
                            if ((num2 != null ? num2.intValue() : 16) <= 16) {
                                z16 = false;
                                if (z16) {
                                    OffsetKt.Spacer(composerImpl7, SizeKt.m107width3ABfNKs(5));
                                    TextStyle system = ImageLoaders.system(8, FontWeight.Black, false, composerImpl7, 4);
                                    long j = theme222.accent;
                                    Color3 = ColorKt.Color(Color.m319getRedimpl(j), Color.m318getGreenimpl(j), Color.m316getBlueimpl(j), 0.18f, Color.m317getColorSpaceimpl(j));
                                    TextKt.m227Text4IGK_g("HI-RES", OffsetKt.m91paddingVpY3zN4(ImageKt.m34backgroundbw27NRU(companion, Color3, RoundedCornerShapeKt.m129RoundedCornerShape0680j_4(f4)), 4, (float) 1.5d), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, system, composerImpl7, 6, 3072, 57336);
                                    composerImpl3 = composerImpl7;
                                    composerImpl3.end(false);
                                    composerImpl3.end(true);
                                    composerImpl3.end(true);
                                    OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(6));
                                    ColumnMeasurePolicy columnMeasurePolicy222 = ColumnKt.columnMeasurePolicy(arrangement$Top$1, Alignment.Companion.End, composerImpl3, 48);
                                    i15 = composerImpl3.compoundKeyHash;
                                    PersistentCompositionLocalMap currentCompositionLocalScope722 = composerImpl3.currentCompositionLocalScope();
                                    Modifier materializeModifier722 = Actual_jvmKt.materializeModifier(composerImpl3, companion);
                                    composerImpl3.startReusableNode();
                                    if (composerImpl3.inserting) {
                                        function06 = function010;
                                        composerImpl3.useNode();
                                    } else {
                                        function06 = function010;
                                        composerImpl3.createNode(function06);
                                    }
                                    AnchoredGroupPath.m237setimpl(composerImpl3, columnMeasurePolicy222, composeUiNode$Companion$SetModifier$120);
                                    AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope722, composeUiNode$Companion$SetModifier$1);
                                    if (composerImpl3.inserting && Intrinsics.areEqual(composerImpl3.rememberedValue(), Integer.valueOf(i15))) {
                                        composeUiNode$Companion$SetModifier$19 = composeUiNode$Companion$SetModifier$121;
                                        composeUiNode$Companion$SetModifier$18 = composeUiNode$Companion$SetModifier$122;
                                    } else {
                                        composeUiNode$Companion$SetModifier$18 = composeUiNode$Companion$SetModifier$122;
                                        Scale$$ExternalSyntheticOutline0.m(i15, composerImpl3, i15, composeUiNode$Companion$SetModifier$18);
                                        composeUiNode$Companion$SetModifier$19 = composeUiNode$Companion$SetModifier$121;
                                    }
                                    AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier722, composeUiNode$Companion$SetModifier$19);
                                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12322 = composeUiNode$Companion$SetModifier$19;
                                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12422 = composeUiNode$Companion$SetModifier$18;
                                    Function0 function01122 = function06;
                                    ComposerImpl composerImpl822 = composerImpl3;
                                    TextKt.m227Text4IGK_g(Lifecycles.getTimecode(track2.duration), null, theme222.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(Double.valueOf(12.5d), null, true, composerImpl3, 2), composerImpl822, 0, 3072, 57338);
                                    composerImpl822.startReplaceGroup(-884100278);
                                    i16 = track2.rating;
                                    if (i16 <= 0) {
                                        OffsetKt.Spacer(composerImpl822, SizeKt.m97height3ABfNKs(companion, f4));
                                        RowMeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(new Arrangement.SpacedAligned(1), Alignment.Companion.Top, composerImpl822, 6);
                                        int i23 = composerImpl822.compoundKeyHash;
                                        PersistentCompositionLocalMap currentCompositionLocalScope8 = composerImpl822.currentCompositionLocalScope();
                                        Modifier materializeModifier8 = Actual_jvmKt.materializeModifier(composerImpl822, companion);
                                        composerImpl822.startReusableNode();
                                        if (composerImpl822.inserting) {
                                            composerImpl822.createNode(function01122);
                                        } else {
                                            composerImpl822.useNode();
                                        }
                                        AnchoredGroupPath.m237setimpl(composerImpl822, rowMeasurePolicy3, composeUiNode$Companion$SetModifier$120);
                                        AnchoredGroupPath.m237setimpl(composerImpl822, currentCompositionLocalScope8, composeUiNode$Companion$SetModifier$1);
                                        if (composerImpl822.inserting || !Intrinsics.areEqual(composerImpl822.rememberedValue(), Integer.valueOf(i23))) {
                                            Scale$$ExternalSyntheticOutline0.m(i23, composerImpl822, i23, composeUiNode$Companion$SetModifier$12422);
                                        }
                                        AnchoredGroupPath.m237setimpl(composerImpl822, materializeModifier8, composeUiNode$Companion$SetModifier$12322);
                                        composerImpl822.startReplaceGroup(1466195697);
                                        int i24 = i16 <= 5 ? i16 : 5;
                                        for (int i25 = 0; i25 < i24; i25++) {
                                            Color2 = ColorKt.Color(Color.m319getRedimpl(r7), Color.m318getGreenimpl(r7), Color.m316getBlueimpl(r7), 0.8f, Color.m317getColorSpaceimpl(theme222.accent));
                                            Dimension.m657SFIcon_UE9MAk("star.fill", null, 8, Color2, null, composerImpl822, 390, 18);
                                        }
                                        r2 = 0;
                                        z15 = true;
                                        composerImpl822.end(false);
                                        composerImpl822.end(true);
                                    } else {
                                        r2 = 0;
                                        z15 = true;
                                    }
                                    composerImpl822.end(r2);
                                    composerImpl822.end(z15);
                                    composerImpl822.startReplaceGroup(-2064594962);
                                    function22 = function2;
                                    if (function22 != null) {
                                        function22.invoke(composerImpl822, Integer.valueOf((int) r2));
                                    }
                                    composerImpl822.end(r2);
                                    composerImpl822.end(true);
                                }
                            }
                        }
                        z16 = true;
                        if (z16) {
                        }
                    }
                    composerImpl3 = composerImpl7;
                    composerImpl3.end(false);
                    composerImpl3.end(true);
                    composerImpl3.end(true);
                    OffsetKt.Spacer(composerImpl3, SizeKt.m107width3ABfNKs(6));
                    ColumnMeasurePolicy columnMeasurePolicy2222 = ColumnKt.columnMeasurePolicy(arrangement$Top$1, Alignment.Companion.End, composerImpl3, 48);
                    i15 = composerImpl3.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope7222 = composerImpl3.currentCompositionLocalScope();
                    Modifier materializeModifier7222 = Actual_jvmKt.materializeModifier(composerImpl3, companion);
                    composerImpl3.startReusableNode();
                    if (composerImpl3.inserting) {
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl3, columnMeasurePolicy2222, composeUiNode$Companion$SetModifier$120);
                    AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope7222, composeUiNode$Companion$SetModifier$1);
                    if (composerImpl3.inserting) {
                    }
                    composeUiNode$Companion$SetModifier$18 = composeUiNode$Companion$SetModifier$122;
                    Scale$$ExternalSyntheticOutline0.m(i15, composerImpl3, i15, composeUiNode$Companion$SetModifier$18);
                    composeUiNode$Companion$SetModifier$19 = composeUiNode$Companion$SetModifier$121;
                    AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier7222, composeUiNode$Companion$SetModifier$19);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$123222 = composeUiNode$Companion$SetModifier$19;
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$124222 = composeUiNode$Companion$SetModifier$18;
                    Function0 function011222 = function06;
                    ComposerImpl composerImpl8222 = composerImpl3;
                    TextKt.m227Text4IGK_g(Lifecycles.getTimecode(track2.duration), null, theme222.textSecondary, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ImageLoaders.system(Double.valueOf(12.5d), null, true, composerImpl3, 2), composerImpl8222, 0, 3072, 57338);
                    composerImpl8222.startReplaceGroup(-884100278);
                    i16 = track2.rating;
                    if (i16 <= 0) {
                    }
                    composerImpl8222.end(r2);
                    composerImpl8222.end(z15);
                    composerImpl8222.startReplaceGroup(-2064594962);
                    function22 = function2;
                    if (function22 != null) {
                    }
                    composerImpl8222.end(r2);
                    composerImpl8222.end(true);
                }
                return Unit.INSTANCE;
            }
        }, composerImpl), composerImpl, ((i8 << 3) & 896) | 1572864 | ((i8 << 9) & 7168) | ((i7 >> 15) & 57344), 34);
        z7 = z1022;
        paddingValues3 = paddingValues4;
        z8 = true;
        z9 = true;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    public static final AndroidImageBitmap rememberArtwork(String str, boolean z, ComposerImpl composerImpl, int i) {
        composerImpl.startReplaceGroup(-1982288731);
        AndroidImageBitmap androidImageBitmap = null;
        ArtworkStore artwork = App.isReady() ? App.getArtwork() : null;
        int intValue = artwork != null ? artwork.revision$delegate.getIntValue() : 0;
        composerImpl.startReplaceGroup(1742296718);
        int i2 = (i & 14) ^ 6;
        boolean z2 = true;
        int i3 = (i & 112) ^ 48;
        boolean z3 = ((i2 > 4 && composerImpl.changed(str)) || (i & 6) == 4) | ((i3 > 32 && composerImpl.changed(z)) || (i & 48) == 32);
        Object rememberedValue = composerImpl.rememberedValue();
        Object obj = Composer$Companion.Empty;
        if (z3 || rememberedValue == obj) {
            if (artwork != null) {
                Bitmap bitmap = (str == null || str.length() == 0) ? null : (Bitmap) artwork.thumbMemory.get(str);
                if (bitmap != null) {
                    androidImageBitmap = new AndroidImageBitmap(bitmap);
                }
            }
            rememberedValue = AnchoredGroupPath.mutableStateOf(androidImageBitmap, NeverEqualPolicy.INSTANCE$3);
            composerImpl.updateRememberedValue(rememberedValue);
        }
        MutableState mutableState = (MutableState) rememberedValue;
        composerImpl.end(false);
        Object valueOf = Boolean.valueOf(z);
        Object valueOf2 = Integer.valueOf(intValue);
        composerImpl.startReplaceGroup(1742302185);
        boolean changedInstance = ((i2 > 4 && composerImpl.changed(str)) || (i & 6) == 4) | composerImpl.changedInstance(artwork) | composerImpl.changed(mutableState);
        if ((i3 <= 32 || !composerImpl.changed(z)) && (i & 48) != 32) {
            z2 = false;
        }
        boolean z4 = changedInstance | z2;
        Object rememberedValue2 = composerImpl.rememberedValue();
        if (z4 || rememberedValue2 == obj) {
            Object componentsKt$rememberArtwork$1$1 = new ComponentsKt$rememberArtwork$1$1(str, artwork, z, mutableState, null);
            composerImpl.updateRememberedValue(componentsKt$rememberArtwork$1$1);
            rememberedValue2 = componentsKt$rememberArtwork$1$1;
        }
        Function2 function2 = (Function2) rememberedValue2;
        composerImpl.end(false);
        CoroutineContext effectCoroutineContext = composerImpl.parentContext.getEffectCoroutineContext();
        boolean changed = composerImpl.changed(str) | composerImpl.changed(valueOf) | composerImpl.changed(valueOf2);
        Object rememberedValue3 = composerImpl.rememberedValue();
        if (changed || rememberedValue3 == obj) {
            rememberedValue3 = new LaunchedEffectImpl(effectCoroutineContext, function2);
            composerImpl.updateRememberedValue(rememberedValue3);
        }
        AndroidImageBitmap androidImageBitmap2 = (AndroidImageBitmap) mutableState.getValue();
        composerImpl.end(false);
        return androidImageBitmap2;
    }
}
