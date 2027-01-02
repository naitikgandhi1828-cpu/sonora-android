package androidx.compose.material3;

import androidx.compose.foundation.CanvasKt$Canvas$1;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.TextUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public abstract class TextKt {
    public static final DynamicProvidableCompositionLocal LocalTextStyle = new DynamicProvidableCompositionLocal(NeverEqualPolicy.INSTANCE$3, ShapesKt$LocalShapes$1.INSTANCE$11);

    public static final void ProvideTextStyle(TextStyle textStyle, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-460300127);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(textStyle) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(composableLambdaImpl) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = LocalTextStyle;
            AnchoredGroupPath.CompositionLocalProvider(dynamicProvidableCompositionLocal.defaultProvidedValue$runtime_release(((TextStyle) composerImpl.consume(dynamicProvidableCompositionLocal)).merge(textStyle)), composableLambdaImpl, composerImpl, (i2 & 112) | 8);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new CanvasKt$Canvas$1(textStyle, composableLambdaImpl, i, 6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01e0  */
    /* renamed from: Text--4IGK_g, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m227Text4IGK_g(final String str, Modifier modifier, long j, long j2, FontStyle fontStyle, FontWeight fontWeight, FontFamily fontFamily, long j3, TextDecoration textDecoration, TextAlign textAlign, long j4, int i, boolean z, int i2, int i3, Function1 function1, TextStyle textStyle, ComposerImpl composerImpl, final int i4, final int i5, final int i6) {
        int i7;
        int i8;
        long j5;
        int i9;
        int i10;
        int i11;
        TextAlign textAlign2;
        int i12;
        int i13;
        int i14;
        int i15;
        Modifier modifier2;
        long j6;
        long j7;
        FontStyle fontStyle2;
        FontWeight fontWeight2;
        TextStyle textStyle2;
        boolean z2;
        int i16;
        int i17;
        FontFamily fontFamily2;
        TextDecoration textDecoration2;
        Function1 function12;
        int i18;
        int i19;
        long j8;
        long j9;
        long m532getColor0d7_KjU;
        boolean z3;
        final TextAlign textAlign3;
        final FontWeight fontWeight3;
        final FontStyle fontStyle3;
        final Function1 function13;
        final TextDecoration textDecoration3;
        final Modifier modifier3;
        final int i20;
        final boolean z4;
        final FontFamily fontFamily3;
        final long j10;
        final long j11;
        final long j12;
        RecomposeScopeImpl endRestartGroup;
        composerImpl.startRestartGroup(-2055108902);
        if ((i4 & 6) == 0) {
            i7 = (composerImpl.changed(str) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        int i21 = i6 & 2;
        if (i21 != 0) {
            i7 |= 48;
        } else if ((i4 & 48) == 0) {
            i7 |= composerImpl.changed(modifier) ? 32 : 16;
            i8 = i6 & 4;
            if (i8 == 0) {
                i7 |= 384;
            } else if ((i4 & 384) == 0) {
                j5 = j;
                i7 |= composerImpl.changed(j5) ? 256 : 128;
                int i22 = i7 | 27648;
                i9 = i6 & 32;
                if (i9 != 0) {
                    i22 = 224256 | i7;
                } else if ((i4 & 196608) == 0) {
                    i22 |= composerImpl.changed(fontWeight) ? 131072 : 65536;
                    i10 = i22 | 114819072;
                    i11 = i6 & 512;
                    if (i11 == 0) {
                        i10 = i22 | 920125440;
                    } else if ((805306368 & i4) == 0) {
                        textAlign2 = textAlign;
                        i10 |= composerImpl.changed(textAlign2) ? 536870912 : 268435456;
                        int i23 = i5 | 6;
                        i12 = i6 & 2048;
                        if (i12 != 0) {
                            i23 = i5 | 54;
                        } else if ((i5 & 48) == 0) {
                            i23 |= composerImpl.changed(i) ? 32 : 16;
                        }
                        int i24 = i23;
                        i13 = i6 & 4096;
                        if (i13 != 0) {
                            i24 |= 384;
                        } else if ((i5 & 384) == 0) {
                            i24 |= composerImpl.changed(z) ? 256 : 128;
                            i14 = i6 & 8192;
                            if (i14 == 0) {
                                i24 |= 3072;
                            } else if ((i5 & 3072) == 0) {
                                i24 |= composerImpl.changed(i2) ? 2048 : 1024;
                                int i25 = i24 | 24576;
                                i15 = i6 & 32768;
                                if (i15 != 0) {
                                    i25 = 221184 | i24;
                                } else if ((i5 & 196608) == 0) {
                                    i25 |= composerImpl.changedInstance(function1) ? 131072 : 65536;
                                    if ((i5 & 1572864) == 0) {
                                        i25 |= ((i6 & 65536) == 0 && composerImpl.changed(textStyle)) ? 1048576 : 524288;
                                    }
                                    if ((i10 & 306783379) != 306783378 && (599187 & i25) == 599186 && composerImpl.getSkipping()) {
                                        composerImpl.skipToGroupEnd();
                                        modifier3 = modifier;
                                        j10 = j2;
                                        fontStyle3 = fontStyle;
                                        fontWeight3 = fontWeight;
                                        fontFamily3 = fontFamily;
                                        j9 = j4;
                                        i20 = i;
                                        z4 = z;
                                        i16 = i2;
                                        i18 = i3;
                                        function13 = function1;
                                        textStyle2 = textStyle;
                                        j11 = j5;
                                        textAlign3 = textAlign2;
                                        j12 = j3;
                                        textDecoration3 = textDecoration;
                                    } else {
                                        composerImpl.startDefaults();
                                        if ((i4 & 1) != 0 || composerImpl.getDefaultsInvalid()) {
                                            modifier2 = i21 == 0 ? Modifier.Companion.$$INSTANCE : modifier;
                                            j6 = i8 == 0 ? Color.Unspecified : j5;
                                            j7 = TextUnit.Unspecified;
                                            fontStyle2 = null;
                                            fontWeight2 = i9 == 0 ? null : fontWeight;
                                            if (i11 != 0) {
                                                textAlign2 = null;
                                            }
                                            int i26 = i12 == 0 ? 1 : i;
                                            boolean z5 = i13 == 0 ? true : z;
                                            int i27 = i14 == 0 ? Integer.MAX_VALUE : i2;
                                            Function1 function14 = i15 == 0 ? null : function1;
                                            if ((i6 & 65536) == 0) {
                                                i25 &= -3670017;
                                                z2 = z5;
                                                i16 = i27;
                                                textStyle2 = (TextStyle) composerImpl.consume(LocalTextStyle);
                                            } else {
                                                textStyle2 = textStyle;
                                                z2 = z5;
                                                i16 = i27;
                                            }
                                            i17 = i25;
                                            fontFamily2 = null;
                                            textDecoration2 = null;
                                            function12 = function14;
                                            i18 = 1;
                                            i19 = i26;
                                            j8 = j7;
                                            j9 = j8;
                                        } else {
                                            composerImpl.skipToGroupEnd();
                                            if ((i6 & 65536) != 0) {
                                                i25 &= -3670017;
                                            }
                                            modifier2 = modifier;
                                            fontStyle2 = fontStyle;
                                            fontWeight2 = fontWeight;
                                            fontFamily2 = fontFamily;
                                            j8 = j3;
                                            textDecoration2 = textDecoration;
                                            j9 = j4;
                                            z2 = z;
                                            i16 = i2;
                                            i18 = i3;
                                            function12 = function1;
                                            textStyle2 = textStyle;
                                            i17 = i25;
                                            j6 = j5;
                                            j7 = j2;
                                            i19 = i;
                                        }
                                        composerImpl.endDefaults();
                                        composerImpl.startReplaceGroup(-1827892941);
                                        long j13 = j6;
                                        if (j6 == 16) {
                                            m532getColor0d7_KjU = j13;
                                            z3 = false;
                                        } else {
                                            composerImpl.startReplaceGroup(-1827892168);
                                            m532getColor0d7_KjU = textStyle2.m532getColor0d7_KjU();
                                            if (m532getColor0d7_KjU == 16) {
                                                m532getColor0d7_KjU = ((Color) composerImpl.consume(ContentColorKt.LocalContentColor)).value;
                                            }
                                            z3 = false;
                                            composerImpl.end(false);
                                        }
                                        composerImpl.end(z3);
                                        int i28 = i17 << 9;
                                        BasicTextKt.m132BasicTextVhcvRP8(str, modifier2, TextStyle.m531mergedA7vx0o$default(textStyle2, m532getColor0d7_KjU, j7, fontWeight2, fontStyle2, fontFamily2, j8, textDecoration2, textAlign2 == null ? textAlign2.value : Integer.MIN_VALUE, j9, 16609104), function12, i19, z2, i16, i18, null, composerImpl, (i10 & 126) | ((i17 >> 6) & 7168) | (i28 & 57344) | (i28 & 458752) | (i28 & 3670016) | (i28 & 29360128), 256);
                                        textAlign3 = textAlign2;
                                        fontWeight3 = fontWeight2;
                                        fontStyle3 = fontStyle2;
                                        function13 = function12;
                                        textDecoration3 = textDecoration2;
                                        modifier3 = modifier2;
                                        i20 = i19;
                                        z4 = z2;
                                        fontFamily3 = fontFamily2;
                                        j10 = j7;
                                        j11 = j13;
                                        j12 = j8;
                                    }
                                    endRestartGroup = composerImpl.endRestartGroup();
                                    if (endRestartGroup == null) {
                                        final long j14 = j9;
                                        final int i29 = i16;
                                        final int i30 = i18;
                                        final TextStyle textStyle3 = textStyle2;
                                        endRestartGroup.block = new Function2() { // from class: androidx.compose.material3.TextKt$Text$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(2);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj, Object obj2) {
                                                ((Number) obj2).intValue();
                                                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i4 | 1);
                                                int updateChangedFlags2 = AnchoredGroupPath.updateChangedFlags(i5);
                                                int i31 = i30;
                                                int i32 = i6;
                                                TextKt.m227Text4IGK_g(str, modifier3, j11, j10, fontStyle3, fontWeight3, fontFamily3, j12, textDecoration3, textAlign3, j14, i20, z4, i29, i31, function13, textStyle3, (ComposerImpl) obj, updateChangedFlags, updateChangedFlags2, i32);
                                                return Unit.INSTANCE;
                                            }
                                        };
                                        return;
                                    }
                                    return;
                                }
                                if ((i5 & 1572864) == 0) {
                                }
                                if ((i10 & 306783379) != 306783378) {
                                }
                                composerImpl.startDefaults();
                                if ((i4 & 1) != 0) {
                                }
                                if (i21 == 0) {
                                }
                                if (i8 == 0) {
                                }
                                j7 = TextUnit.Unspecified;
                                fontStyle2 = null;
                                if (i9 == 0) {
                                }
                                if (i11 != 0) {
                                }
                                if (i12 == 0) {
                                }
                                if (i13 == 0) {
                                }
                                if (i14 == 0) {
                                }
                                if (i15 == 0) {
                                }
                                if ((i6 & 65536) == 0) {
                                }
                                i17 = i25;
                                fontFamily2 = null;
                                textDecoration2 = null;
                                function12 = function14;
                                i18 = 1;
                                i19 = i26;
                                j8 = j7;
                                j9 = j8;
                                composerImpl.endDefaults();
                                composerImpl.startReplaceGroup(-1827892941);
                                long j132 = j6;
                                if (j6 == 16) {
                                }
                                composerImpl.end(z3);
                                int i282 = i17 << 9;
                                BasicTextKt.m132BasicTextVhcvRP8(str, modifier2, TextStyle.m531mergedA7vx0o$default(textStyle2, m532getColor0d7_KjU, j7, fontWeight2, fontStyle2, fontFamily2, j8, textDecoration2, textAlign2 == null ? textAlign2.value : Integer.MIN_VALUE, j9, 16609104), function12, i19, z2, i16, i18, null, composerImpl, (i10 & 126) | ((i17 >> 6) & 7168) | (i282 & 57344) | (i282 & 458752) | (i282 & 3670016) | (i282 & 29360128), 256);
                                textAlign3 = textAlign2;
                                fontWeight3 = fontWeight2;
                                fontStyle3 = fontStyle2;
                                function13 = function12;
                                textDecoration3 = textDecoration2;
                                modifier3 = modifier2;
                                i20 = i19;
                                z4 = z2;
                                fontFamily3 = fontFamily2;
                                j10 = j7;
                                j11 = j132;
                                j12 = j8;
                                endRestartGroup = composerImpl.endRestartGroup();
                                if (endRestartGroup == null) {
                                }
                            }
                            int i252 = i24 | 24576;
                            i15 = i6 & 32768;
                            if (i15 != 0) {
                            }
                            if ((i5 & 1572864) == 0) {
                            }
                            if ((i10 & 306783379) != 306783378) {
                            }
                            composerImpl.startDefaults();
                            if ((i4 & 1) != 0) {
                            }
                            if (i21 == 0) {
                            }
                            if (i8 == 0) {
                            }
                            j7 = TextUnit.Unspecified;
                            fontStyle2 = null;
                            if (i9 == 0) {
                            }
                            if (i11 != 0) {
                            }
                            if (i12 == 0) {
                            }
                            if (i13 == 0) {
                            }
                            if (i14 == 0) {
                            }
                            if (i15 == 0) {
                            }
                            if ((i6 & 65536) == 0) {
                            }
                            i17 = i252;
                            fontFamily2 = null;
                            textDecoration2 = null;
                            function12 = function14;
                            i18 = 1;
                            i19 = i26;
                            j8 = j7;
                            j9 = j8;
                            composerImpl.endDefaults();
                            composerImpl.startReplaceGroup(-1827892941);
                            long j1322 = j6;
                            if (j6 == 16) {
                            }
                            composerImpl.end(z3);
                            int i2822 = i17 << 9;
                            BasicTextKt.m132BasicTextVhcvRP8(str, modifier2, TextStyle.m531mergedA7vx0o$default(textStyle2, m532getColor0d7_KjU, j7, fontWeight2, fontStyle2, fontFamily2, j8, textDecoration2, textAlign2 == null ? textAlign2.value : Integer.MIN_VALUE, j9, 16609104), function12, i19, z2, i16, i18, null, composerImpl, (i10 & 126) | ((i17 >> 6) & 7168) | (i2822 & 57344) | (i2822 & 458752) | (i2822 & 3670016) | (i2822 & 29360128), 256);
                            textAlign3 = textAlign2;
                            fontWeight3 = fontWeight2;
                            fontStyle3 = fontStyle2;
                            function13 = function12;
                            textDecoration3 = textDecoration2;
                            modifier3 = modifier2;
                            i20 = i19;
                            z4 = z2;
                            fontFamily3 = fontFamily2;
                            j10 = j7;
                            j11 = j1322;
                            j12 = j8;
                            endRestartGroup = composerImpl.endRestartGroup();
                            if (endRestartGroup == null) {
                            }
                        }
                        i14 = i6 & 8192;
                        if (i14 == 0) {
                        }
                        int i2522 = i24 | 24576;
                        i15 = i6 & 32768;
                        if (i15 != 0) {
                        }
                        if ((i5 & 1572864) == 0) {
                        }
                        if ((i10 & 306783379) != 306783378) {
                        }
                        composerImpl.startDefaults();
                        if ((i4 & 1) != 0) {
                        }
                        if (i21 == 0) {
                        }
                        if (i8 == 0) {
                        }
                        j7 = TextUnit.Unspecified;
                        fontStyle2 = null;
                        if (i9 == 0) {
                        }
                        if (i11 != 0) {
                        }
                        if (i12 == 0) {
                        }
                        if (i13 == 0) {
                        }
                        if (i14 == 0) {
                        }
                        if (i15 == 0) {
                        }
                        if ((i6 & 65536) == 0) {
                        }
                        i17 = i2522;
                        fontFamily2 = null;
                        textDecoration2 = null;
                        function12 = function14;
                        i18 = 1;
                        i19 = i26;
                        j8 = j7;
                        j9 = j8;
                        composerImpl.endDefaults();
                        composerImpl.startReplaceGroup(-1827892941);
                        long j13222 = j6;
                        if (j6 == 16) {
                        }
                        composerImpl.end(z3);
                        int i28222 = i17 << 9;
                        BasicTextKt.m132BasicTextVhcvRP8(str, modifier2, TextStyle.m531mergedA7vx0o$default(textStyle2, m532getColor0d7_KjU, j7, fontWeight2, fontStyle2, fontFamily2, j8, textDecoration2, textAlign2 == null ? textAlign2.value : Integer.MIN_VALUE, j9, 16609104), function12, i19, z2, i16, i18, null, composerImpl, (i10 & 126) | ((i17 >> 6) & 7168) | (i28222 & 57344) | (i28222 & 458752) | (i28222 & 3670016) | (i28222 & 29360128), 256);
                        textAlign3 = textAlign2;
                        fontWeight3 = fontWeight2;
                        fontStyle3 = fontStyle2;
                        function13 = function12;
                        textDecoration3 = textDecoration2;
                        modifier3 = modifier2;
                        i20 = i19;
                        z4 = z2;
                        fontFamily3 = fontFamily2;
                        j10 = j7;
                        j11 = j13222;
                        j12 = j8;
                        endRestartGroup = composerImpl.endRestartGroup();
                        if (endRestartGroup == null) {
                        }
                    }
                    textAlign2 = textAlign;
                    int i232 = i5 | 6;
                    i12 = i6 & 2048;
                    if (i12 != 0) {
                    }
                    int i242 = i232;
                    i13 = i6 & 4096;
                    if (i13 != 0) {
                    }
                    i14 = i6 & 8192;
                    if (i14 == 0) {
                    }
                    int i25222 = i242 | 24576;
                    i15 = i6 & 32768;
                    if (i15 != 0) {
                    }
                    if ((i5 & 1572864) == 0) {
                    }
                    if ((i10 & 306783379) != 306783378) {
                    }
                    composerImpl.startDefaults();
                    if ((i4 & 1) != 0) {
                    }
                    if (i21 == 0) {
                    }
                    if (i8 == 0) {
                    }
                    j7 = TextUnit.Unspecified;
                    fontStyle2 = null;
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                    }
                    if (i12 == 0) {
                    }
                    if (i13 == 0) {
                    }
                    if (i14 == 0) {
                    }
                    if (i15 == 0) {
                    }
                    if ((i6 & 65536) == 0) {
                    }
                    i17 = i25222;
                    fontFamily2 = null;
                    textDecoration2 = null;
                    function12 = function14;
                    i18 = 1;
                    i19 = i26;
                    j8 = j7;
                    j9 = j8;
                    composerImpl.endDefaults();
                    composerImpl.startReplaceGroup(-1827892941);
                    long j132222 = j6;
                    if (j6 == 16) {
                    }
                    composerImpl.end(z3);
                    int i282222 = i17 << 9;
                    BasicTextKt.m132BasicTextVhcvRP8(str, modifier2, TextStyle.m531mergedA7vx0o$default(textStyle2, m532getColor0d7_KjU, j7, fontWeight2, fontStyle2, fontFamily2, j8, textDecoration2, textAlign2 == null ? textAlign2.value : Integer.MIN_VALUE, j9, 16609104), function12, i19, z2, i16, i18, null, composerImpl, (i10 & 126) | ((i17 >> 6) & 7168) | (i282222 & 57344) | (i282222 & 458752) | (i282222 & 3670016) | (i282222 & 29360128), 256);
                    textAlign3 = textAlign2;
                    fontWeight3 = fontWeight2;
                    fontStyle3 = fontStyle2;
                    function13 = function12;
                    textDecoration3 = textDecoration2;
                    modifier3 = modifier2;
                    i20 = i19;
                    z4 = z2;
                    fontFamily3 = fontFamily2;
                    j10 = j7;
                    j11 = j132222;
                    j12 = j8;
                    endRestartGroup = composerImpl.endRestartGroup();
                    if (endRestartGroup == null) {
                    }
                }
                i10 = i22 | 114819072;
                i11 = i6 & 512;
                if (i11 == 0) {
                }
                textAlign2 = textAlign;
                int i2322 = i5 | 6;
                i12 = i6 & 2048;
                if (i12 != 0) {
                }
                int i2422 = i2322;
                i13 = i6 & 4096;
                if (i13 != 0) {
                }
                i14 = i6 & 8192;
                if (i14 == 0) {
                }
                int i252222 = i2422 | 24576;
                i15 = i6 & 32768;
                if (i15 != 0) {
                }
                if ((i5 & 1572864) == 0) {
                }
                if ((i10 & 306783379) != 306783378) {
                }
                composerImpl.startDefaults();
                if ((i4 & 1) != 0) {
                }
                if (i21 == 0) {
                }
                if (i8 == 0) {
                }
                j7 = TextUnit.Unspecified;
                fontStyle2 = null;
                if (i9 == 0) {
                }
                if (i11 != 0) {
                }
                if (i12 == 0) {
                }
                if (i13 == 0) {
                }
                if (i14 == 0) {
                }
                if (i15 == 0) {
                }
                if ((i6 & 65536) == 0) {
                }
                i17 = i252222;
                fontFamily2 = null;
                textDecoration2 = null;
                function12 = function14;
                i18 = 1;
                i19 = i26;
                j8 = j7;
                j9 = j8;
                composerImpl.endDefaults();
                composerImpl.startReplaceGroup(-1827892941);
                long j1322222 = j6;
                if (j6 == 16) {
                }
                composerImpl.end(z3);
                int i2822222 = i17 << 9;
                BasicTextKt.m132BasicTextVhcvRP8(str, modifier2, TextStyle.m531mergedA7vx0o$default(textStyle2, m532getColor0d7_KjU, j7, fontWeight2, fontStyle2, fontFamily2, j8, textDecoration2, textAlign2 == null ? textAlign2.value : Integer.MIN_VALUE, j9, 16609104), function12, i19, z2, i16, i18, null, composerImpl, (i10 & 126) | ((i17 >> 6) & 7168) | (i2822222 & 57344) | (i2822222 & 458752) | (i2822222 & 3670016) | (i2822222 & 29360128), 256);
                textAlign3 = textAlign2;
                fontWeight3 = fontWeight2;
                fontStyle3 = fontStyle2;
                function13 = function12;
                textDecoration3 = textDecoration2;
                modifier3 = modifier2;
                i20 = i19;
                z4 = z2;
                fontFamily3 = fontFamily2;
                j10 = j7;
                j11 = j1322222;
                j12 = j8;
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            j5 = j;
            int i222 = i7 | 27648;
            i9 = i6 & 32;
            if (i9 != 0) {
            }
            i10 = i222 | 114819072;
            i11 = i6 & 512;
            if (i11 == 0) {
            }
            textAlign2 = textAlign;
            int i23222 = i5 | 6;
            i12 = i6 & 2048;
            if (i12 != 0) {
            }
            int i24222 = i23222;
            i13 = i6 & 4096;
            if (i13 != 0) {
            }
            i14 = i6 & 8192;
            if (i14 == 0) {
            }
            int i2522222 = i24222 | 24576;
            i15 = i6 & 32768;
            if (i15 != 0) {
            }
            if ((i5 & 1572864) == 0) {
            }
            if ((i10 & 306783379) != 306783378) {
            }
            composerImpl.startDefaults();
            if ((i4 & 1) != 0) {
            }
            if (i21 == 0) {
            }
            if (i8 == 0) {
            }
            j7 = TextUnit.Unspecified;
            fontStyle2 = null;
            if (i9 == 0) {
            }
            if (i11 != 0) {
            }
            if (i12 == 0) {
            }
            if (i13 == 0) {
            }
            if (i14 == 0) {
            }
            if (i15 == 0) {
            }
            if ((i6 & 65536) == 0) {
            }
            i17 = i2522222;
            fontFamily2 = null;
            textDecoration2 = null;
            function12 = function14;
            i18 = 1;
            i19 = i26;
            j8 = j7;
            j9 = j8;
            composerImpl.endDefaults();
            composerImpl.startReplaceGroup(-1827892941);
            long j13222222 = j6;
            if (j6 == 16) {
            }
            composerImpl.end(z3);
            int i28222222 = i17 << 9;
            BasicTextKt.m132BasicTextVhcvRP8(str, modifier2, TextStyle.m531mergedA7vx0o$default(textStyle2, m532getColor0d7_KjU, j7, fontWeight2, fontStyle2, fontFamily2, j8, textDecoration2, textAlign2 == null ? textAlign2.value : Integer.MIN_VALUE, j9, 16609104), function12, i19, z2, i16, i18, null, composerImpl, (i10 & 126) | ((i17 >> 6) & 7168) | (i28222222 & 57344) | (i28222222 & 458752) | (i28222222 & 3670016) | (i28222222 & 29360128), 256);
            textAlign3 = textAlign2;
            fontWeight3 = fontWeight2;
            fontStyle3 = fontStyle2;
            function13 = function12;
            textDecoration3 = textDecoration2;
            modifier3 = modifier2;
            i20 = i19;
            z4 = z2;
            fontFamily3 = fontFamily2;
            j10 = j7;
            j11 = j13222222;
            j12 = j8;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        i8 = i6 & 4;
        if (i8 == 0) {
        }
        j5 = j;
        int i2222 = i7 | 27648;
        i9 = i6 & 32;
        if (i9 != 0) {
        }
        i10 = i2222 | 114819072;
        i11 = i6 & 512;
        if (i11 == 0) {
        }
        textAlign2 = textAlign;
        int i232222 = i5 | 6;
        i12 = i6 & 2048;
        if (i12 != 0) {
        }
        int i242222 = i232222;
        i13 = i6 & 4096;
        if (i13 != 0) {
        }
        i14 = i6 & 8192;
        if (i14 == 0) {
        }
        int i25222222 = i242222 | 24576;
        i15 = i6 & 32768;
        if (i15 != 0) {
        }
        if ((i5 & 1572864) == 0) {
        }
        if ((i10 & 306783379) != 306783378) {
        }
        composerImpl.startDefaults();
        if ((i4 & 1) != 0) {
        }
        if (i21 == 0) {
        }
        if (i8 == 0) {
        }
        j7 = TextUnit.Unspecified;
        fontStyle2 = null;
        if (i9 == 0) {
        }
        if (i11 != 0) {
        }
        if (i12 == 0) {
        }
        if (i13 == 0) {
        }
        if (i14 == 0) {
        }
        if (i15 == 0) {
        }
        if ((i6 & 65536) == 0) {
        }
        i17 = i25222222;
        fontFamily2 = null;
        textDecoration2 = null;
        function12 = function14;
        i18 = 1;
        i19 = i26;
        j8 = j7;
        j9 = j8;
        composerImpl.endDefaults();
        composerImpl.startReplaceGroup(-1827892941);
        long j132222222 = j6;
        if (j6 == 16) {
        }
        composerImpl.end(z3);
        int i282222222 = i17 << 9;
        BasicTextKt.m132BasicTextVhcvRP8(str, modifier2, TextStyle.m531mergedA7vx0o$default(textStyle2, m532getColor0d7_KjU, j7, fontWeight2, fontStyle2, fontFamily2, j8, textDecoration2, textAlign2 == null ? textAlign2.value : Integer.MIN_VALUE, j9, 16609104), function12, i19, z2, i16, i18, null, composerImpl, (i10 & 126) | ((i17 >> 6) & 7168) | (i282222222 & 57344) | (i282222222 & 458752) | (i282222222 & 3670016) | (i282222222 & 29360128), 256);
        textAlign3 = textAlign2;
        fontWeight3 = fontWeight2;
        fontStyle3 = fontStyle2;
        function13 = function12;
        textDecoration3 = textDecoration2;
        modifier3 = modifier2;
        i20 = i19;
        z4 = z2;
        fontFamily3 = fontFamily2;
        j10 = j7;
        j11 = j132222222;
        j12 = j8;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }
}
