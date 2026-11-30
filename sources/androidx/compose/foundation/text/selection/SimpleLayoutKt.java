package androidx.compose.foundation.text.selection;

import android.graphics.Bitmap;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.gestures.DraggableKt$rememberDraggableState$1$1;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.SizeElement;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyListItemProviderImpl$Item$2;
import androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$8;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.modifiers.SelectionController$modifier$1;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.foundation.text.selection.SelectionManager;
import androidx.compose.material3.MaterialThemeKt$MaterialTheme$2;
import androidx.compose.material3.ScaffoldKt$Scaffold$1$1;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAbsoluteAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.BlendModeColorFilterHelper;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerType;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.AndroidParagraph;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.ParagraphInfo;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.android.TextLayout;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$3;
import androidx.compose.ui.window.AndroidDialog_androidKt$DialogLayout$2;
import androidx.compose.ui.window.AndroidPopup_androidKt;
import androidx.compose.ui.window.PopupProperties;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.media3.extractor.ts.TsUtil;
import coil.network.HttpException;
import coil.util.Collections;
import com.google.common.base.Splitter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public abstract class SimpleLayoutKt {
    public static AndroidCanvas canvas;
    public static CanvasDrawScope canvasDrawScope;
    public static AndroidImageBitmap imageBitmap;
    public static final Rect invertedInfiniteRect = new Rect(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    public static final void HandlePopup(OffsetProvider offsetProvider, Alignment alignment, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(476043083);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerImpl.changed(offsetProvider) : composerImpl.changedInstance(offsetProvider) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(alignment) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changedInstance(composableLambdaImpl) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            boolean z = false;
            boolean z2 = (i2 & 112) == 32;
            if ((i2 & 14) == 4 || ((i2 & 8) != 0 && composerImpl.changed(offsetProvider))) {
                z = true;
            }
            boolean z3 = z2 | z;
            Object rememberedValue = composerImpl.rememberedValue();
            if (z3 || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new HandlePositionProvider(alignment, offsetProvider);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            AndroidPopup_androidKt.Popup((HandlePositionProvider) rememberedValue, null, new PopupProperties(false, true, true, 1, true, false), composableLambdaImpl, composerImpl, ((i2 << 3) & 7168) | 384, 2);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new AndroidDialog_androidKt$Dialog$3(offsetProvider, alignment, composableLambdaImpl, i, 4);
        }
    }

    public static final void SelectionContainer(Modifier modifier, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i, int i2) {
        int i3;
        Modifier modifier2;
        composerImpl.startRestartGroup(-1075498320);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerImpl.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerImpl.changedInstance(composableLambdaImpl) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            Modifier modifier3 = i4 != 0 ? Modifier.Companion.$$INSTANCE : modifier;
            Object rememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
            if (rememberedValue == neverEqualPolicy) {
                rememberedValue = AnchoredGroupPath.mutableStateOf(null, NeverEqualPolicy.INSTANCE$3);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            MutableState mutableState = (MutableState) rememberedValue;
            Selection selection = (Selection) mutableState.getValue();
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (rememberedValue2 == neverEqualPolicy) {
                rememberedValue2 = new DraggableKt$rememberDraggableState$1$1(mutableState, 3);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            SelectionContainer(modifier3, selection, (Function1) rememberedValue2, composableLambdaImpl, composerImpl, (i3 & 14) | 384 | ((i3 << 6) & 7168));
            modifier2 = modifier3;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new LazyListItemProviderImpl$Item$2(modifier2, composableLambdaImpl, i, i2, 2);
        }
    }

    /* renamed from: SelectionHandle-pzduO1o, reason: not valid java name */
    public static final void m178SelectionHandlepzduO1o(final OffsetProvider offsetProvider, final boolean z, final ResolvedTextDirection resolvedTextDirection, final boolean z2, long j, final Modifier modifier, ComposerImpl composerImpl, final int i) {
        int i2;
        int i3;
        long j2;
        final boolean z3;
        final long j3;
        composerImpl.startRestartGroup(-843755800);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerImpl.changed(offsetProvider) : composerImpl.changedInstance(offsetProvider) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(resolvedTextDirection) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changed(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerImpl.changed(modifier) ? 131072 : 65536;
        }
        if ((74899 & i2) == 74898 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            j3 = j;
        } else {
            composerImpl.startDefaults();
            if ((i & 1) == 0 || composerImpl.getDefaultsInvalid()) {
                i3 = i2 & (-57345);
                j2 = 9205357640488583168L;
            } else {
                composerImpl.skipToGroupEnd();
                i3 = i2 & (-57345);
                j2 = j;
            }
            composerImpl.endDefaults();
            ResolvedTextDirection resolvedTextDirection2 = ResolvedTextDirection.Rtl;
            ResolvedTextDirection resolvedTextDirection3 = ResolvedTextDirection.Ltr;
            if (z) {
                float f = SelectionHandlesKt.HandleWidth;
                z3 = (resolvedTextDirection == resolvedTextDirection3 && !z2) || (resolvedTextDirection == resolvedTextDirection2 && z2);
            } else {
                float f2 = SelectionHandlesKt.HandleWidth;
                z3 = !((resolvedTextDirection == resolvedTextDirection3 && !z2) || (resolvedTextDirection == resolvedTextDirection2 && z2));
            }
            BiasAbsoluteAlignment biasAbsoluteAlignment = z3 ? Actual_jvmKt.TopRight : Actual_jvmKt.TopLeft;
            int i4 = i3 & 14;
            boolean changed = ((i3 & 112) == 32) | (i4 == 4 || ((i3 & 8) != 0 && composerImpl.changedInstance(offsetProvider))) | composerImpl.changed(z3);
            Object rememberedValue = composerImpl.rememberedValue();
            if (changed || rememberedValue == Composer$Companion.Empty) {
                rememberedValue = new Function1() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$semanticsModifier$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
                        long mo134provideF1C5BW0 = OffsetProvider.this.mo134provideF1C5BW0();
                        semanticsConfiguration.set(SelectionHandlesKt.SelectionHandleInfoKey, new SelectionHandleInfo(z ? Handle.SelectionStart : Handle.SelectionEnd, mo134provideF1C5BW0, z3 ? 1 : 3, TsUtil.m632isSpecifiedk4lQ0M(mo134provideF1C5BW0)));
                        return Unit.INSTANCE;
                    }
                };
                composerImpl.updateRememberedValue(rememberedValue);
            }
            final Modifier semantics = SemanticsModifierKt.semantics(modifier, false, (Function1) rememberedValue);
            final ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl.consume(CompositionLocalsKt.LocalViewConfiguration);
            final long j4 = j2;
            final boolean z4 = z3;
            HandlePopup(offsetProvider, biasAbsoluteAlignment, ThreadMap_jvmKt.rememberComposableLambda(280174801, new Function2() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ComposerImpl composerImpl2 = (ComposerImpl) obj;
                    if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    } else {
                        ProvidedValue defaultProvidedValue$runtime_release = CompositionLocalsKt.LocalViewConfiguration.defaultProvidedValue$runtime_release(ViewConfiguration.this);
                        final Modifier modifier2 = semantics;
                        final OffsetProvider offsetProvider2 = offsetProvider;
                        final long j5 = j4;
                        final boolean z5 = z4;
                        AnchoredGroupPath.CompositionLocalProvider(defaultProvidedValue$runtime_release, ThreadMap_jvmKt.rememberComposableLambda(-1426434671, new Function2() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj3, Object obj4) {
                                Modifier then;
                                ComposerImpl composerImpl3 = (ComposerImpl) obj3;
                                if ((((Number) obj4).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                                    composerImpl3.skipToGroupEnd();
                                } else {
                                    long j6 = j5;
                                    NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
                                    final OffsetProvider offsetProvider3 = offsetProvider2;
                                    boolean z6 = z5;
                                    if (j6 != 9205357640488583168L) {
                                        composerImpl3.startReplaceGroup(-837727128);
                                        Arrangement$End$1 arrangement$End$1 = z6 ? OffsetKt.f1Right : OffsetKt.f0Left;
                                        then = modifier2.then(new SizeElement(DpSize.m576getWidthD9Ej5fM(j6), (r13 & 2) != 0 ? Float.NaN : DpSize.m575getHeightD9Ej5fM(j6), (r13 & 4) != 0 ? Float.NaN : 0.0f, (r13 & 8) != 0 ? Float.NaN : 0.0f, false));
                                        RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement$End$1, Alignment.Companion.Top, composerImpl3, 0);
                                        int i5 = composerImpl3.compoundKeyHash;
                                        PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl3.currentCompositionLocalScope();
                                        Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl3, then);
                                        ComposeUiNode.Companion.getClass();
                                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                                        composerImpl3.startReusableNode();
                                        if (composerImpl3.inserting) {
                                            composerImpl3.createNode(layoutNode$Companion$Constructor$1);
                                        } else {
                                            composerImpl3.useNode();
                                        }
                                        AnchoredGroupPath.m237setimpl(composerImpl3, rowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                        AnchoredGroupPath.m237setimpl(composerImpl3, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                        if (composerImpl3.inserting || !Intrinsics.areEqual(composerImpl3.rememberedValue(), Integer.valueOf(i5))) {
                                            Scale$$ExternalSyntheticOutline0.m(i5, composerImpl3, i5, composeUiNode$Companion$SetModifier$1);
                                        }
                                        AnchoredGroupPath.m237setimpl(composerImpl3, materializeModifier, ComposeUiNode.Companion.SetModifier);
                                        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                                        boolean changedInstance = composerImpl3.changedInstance(offsetProvider3);
                                        Object rememberedValue2 = composerImpl3.rememberedValue();
                                        if (changedInstance || rememberedValue2 == neverEqualPolicy) {
                                            final int i6 = 1;
                                            rememberedValue2 = new Function0() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$1$1$2$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(0);
                                                }

                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    switch (i6) {
                                                    }
                                                    return Boolean.valueOf(TsUtil.m632isSpecifiedk4lQ0M(offsetProvider3.mo134provideF1C5BW0()));
                                                }
                                            };
                                            composerImpl3.updateRememberedValue(rememberedValue2);
                                        }
                                        SimpleLayoutKt.SelectionHandleIcon(companion, (Function0) rememberedValue2, z6, composerImpl3, 6);
                                        composerImpl3.end(true);
                                        composerImpl3.end(false);
                                    } else {
                                        composerImpl3.startReplaceGroup(-836867312);
                                        boolean changedInstance2 = composerImpl3.changedInstance(offsetProvider3);
                                        Object rememberedValue3 = composerImpl3.rememberedValue();
                                        if (changedInstance2 || rememberedValue3 == neverEqualPolicy) {
                                            final int i7 = 0;
                                            rememberedValue3 = new Function0() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$1$1$2$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(0);
                                                }

                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    switch (i7) {
                                                    }
                                                    return Boolean.valueOf(TsUtil.m632isSpecifiedk4lQ0M(offsetProvider3.mo134provideF1C5BW0()));
                                                }
                                            };
                                            composerImpl3.updateRememberedValue(rememberedValue3);
                                        }
                                        SimpleLayoutKt.SelectionHandleIcon(modifier2, (Function0) rememberedValue3, z6, composerImpl3, 0);
                                        composerImpl3.end(false);
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        }, composerImpl2), composerImpl2, 56);
                    }
                    return Unit.INSTANCE;
                }
            }, composerImpl), composerImpl, i4 | 384);
            j3 = j2;
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new Function2() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i | 1);
                    ResolvedTextDirection resolvedTextDirection4 = resolvedTextDirection;
                    boolean z5 = z2;
                    SimpleLayoutKt.m178SelectionHandlepzduO1o(OffsetProvider.this, z, resolvedTextDirection4, z5, j3, modifier, (ComposerImpl) obj, updateChangedFlags);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void SelectionHandleIcon(Modifier modifier, final Function0 function0, final boolean z, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(2111672474);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changed(z) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            OffsetKt.Spacer(composerImpl, Actual_jvmKt.composed(SizeKt.m104sizeVpY3zN4(modifier, SelectionHandlesKt.HandleWidth, SelectionHandlesKt.HandleHeight), new Function3() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$drawSelectionHandle$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Modifier modifier2 = (Modifier) obj;
                    ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                    ((Number) obj3).intValue();
                    composerImpl2.startReplaceGroup(-196777734);
                    final long j = ((TextSelectionColors) composerImpl2.consume(TextSelectionColorsKt.LocalTextSelectionColors)).handleColor;
                    boolean changed = composerImpl2.changed(j);
                    final Function0 function02 = Function0.this;
                    boolean changed2 = changed | composerImpl2.changed(function02);
                    final boolean z2 = z;
                    boolean changed3 = changed2 | composerImpl2.changed(z2);
                    Object rememberedValue = composerImpl2.rememberedValue();
                    if (changed3 || rememberedValue == Composer$Companion.Empty) {
                        rememberedValue = new Function1() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$drawSelectionHandle$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                CacheDrawScope cacheDrawScope = (CacheDrawScope) obj4;
                                AndroidImageBitmap createHandleImage = SimpleLayoutKt.createHandleImage(cacheDrawScope, Size.m294getWidthimpl(cacheDrawScope.cacheParams.mo244getSizeNHjbRc()) / 2.0f);
                                BlendModeColorFilterHelper blendModeColorFilterHelper = BlendModeColorFilterHelper.INSTANCE;
                                long j2 = j;
                                return cacheDrawScope.onDrawWithContent(new LazyListMeasureKt$measureLazyList$8(function02, z2, createHandleImage, new BlendModeColorFilter(j2, 5, blendModeColorFilterHelper.m308BlendModeColorFilterxETnrds(j2, 5))));
                            }
                        };
                        composerImpl2.updateRememberedValue(rememberedValue);
                    }
                    Modifier drawWithCache = ClipKt.drawWithCache(modifier2, (Function1) rememberedValue);
                    composerImpl2.end(false);
                    return drawWithCache;
                }
            }));
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new TextFieldSelectionManagerKt$TextFieldSelectionHandle$3(modifier, function0, z, i);
        }
    }

    public static final void SimpleLayout(Modifier modifier, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-2105228848);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(composableLambdaImpl) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            SimpleLayoutKt$SimpleLayout$1 simpleLayoutKt$SimpleLayout$1 = SimpleLayoutKt$SimpleLayout$1.INSTANCE;
            int i3 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, modifier);
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
            int i4 = (((((i2 << 3) & 112) | (((i2 >> 3) & 14) | 384)) << 6) & 896) | 6;
            composerImpl.startReusableNode();
            if (composerImpl.inserting) {
                composerImpl.createNode(layoutNode$Companion$Constructor$1);
            } else {
                composerImpl.useNode();
            }
            AnchoredGroupPath.m237setimpl(composerImpl, simpleLayoutKt$SimpleLayout$1, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (composerImpl.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i3))) {
                Scale$$ExternalSyntheticOutline0.m(i3, composerImpl, i3, composeUiNode$Companion$SetModifier$1);
            }
            AnchoredGroupPath.m237setimpl(composerImpl, materializeModifier, ComposeUiNode.Companion.SetModifier);
            composableLambdaImpl.invoke(composerImpl, Integer.valueOf((i4 >> 6) & 14));
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new AndroidDialog_androidKt$DialogLayout$2(modifier, composableLambdaImpl, i, 1);
        }
    }

    public static final void TextFieldSelectionHandle(final boolean z, ResolvedTextDirection resolvedTextDirection, final TextFieldSelectionManager textFieldSelectionManager, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-1344558920);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(resolvedTextDirection) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changedInstance(textFieldSelectionManager) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            int i3 = i2 & 14;
            boolean changed = (i3 == 4) | composerImpl.changed(textFieldSelectionManager);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (changed || rememberedValue == obj) {
                rememberedValue = new SelectionManager$handleDragObserver$1(textFieldSelectionManager, z);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            TextDragObserver textDragObserver = (TextDragObserver) rememberedValue;
            boolean changedInstance = composerImpl.changedInstance(textFieldSelectionManager) | (i3 == 4);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue2 == obj) {
                rememberedValue2 = new OffsetProvider() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt$TextFieldSelectionHandle$1$1
                    @Override // androidx.compose.foundation.text.selection.OffsetProvider
                    /* renamed from: provide-F1C5BW0 */
                    public final long mo134provideF1C5BW0() {
                        return TextFieldSelectionManager.this.m186getHandlePositiontuRUvjQ$foundation_release(z);
                    }
                };
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            OffsetProvider offsetProvider = (OffsetProvider) rememberedValue2;
            boolean m525getReversedimpl = TextRange.m525getReversedimpl(textFieldSelectionManager.getValue$foundation_release().selection);
            Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
            boolean changedInstance2 = composerImpl.changedInstance(textDragObserver);
            Object rememberedValue3 = composerImpl.rememberedValue();
            if (changedInstance2 || rememberedValue3 == obj) {
                rememberedValue3 = new TextFieldSelectionManagerKt$TextFieldSelectionHandle$2$1(textDragObserver, null);
                composerImpl.updateRememberedValue(rememberedValue3);
            }
            m178SelectionHandlepzduO1o(offsetProvider, z, resolvedTextDirection, m525getReversedimpl, 0L, SuspendingPointerInputFilterKt.pointerInput(companion, textDragObserver, (Function2) rememberedValue3), composerImpl, (i2 << 3) & 1008);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new TextFieldSelectionManagerKt$TextFieldSelectionHandle$3(z, resolvedTextDirection, textFieldSelectionManager, i);
        }
    }

    public static final Selection access$adjustToBoundaries(SelectionLayout selectionLayout, BoundaryFunction boundaryFunction) {
        boolean z = selectionLayout.getCrossStatus() == 1;
        return new Selection(anchorOnBoundary(selectionLayout.getStartInfo(), z, true, selectionLayout.getStartSlot(), boundaryFunction), anchorOnBoundary(selectionLayout.getEndInfo(), z, false, selectionLayout.getEndSlot(), boundaryFunction), z);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003e -> B:10:0x0041). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$awaitDown(SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine, BaseContinuationImpl baseContinuationImpl) {
        SelectionGesturesKt$awaitDown$1 selectionGesturesKt$awaitDown$1;
        int i;
        int size;
        int i2;
        if (baseContinuationImpl instanceof SelectionGesturesKt$awaitDown$1) {
            selectionGesturesKt$awaitDown$1 = (SelectionGesturesKt$awaitDown$1) baseContinuationImpl;
            int i3 = selectionGesturesKt$awaitDown$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                selectionGesturesKt$awaitDown$1.label = i3 - Integer.MIN_VALUE;
                Object obj = selectionGesturesKt$awaitDown$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = selectionGesturesKt$awaitDown$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    PointerEventPass pointerEventPass = PointerEventPass.Main;
                    selectionGesturesKt$awaitDown$1.L$0 = pointerEventHandlerCoroutine;
                    selectionGesturesKt$awaitDown$1.label = 1;
                    obj = pointerEventHandlerCoroutine.awaitPointerEvent(pointerEventPass, selectionGesturesKt$awaitDown$1);
                    if (obj == coroutineSingletons) {
                    }
                    PointerEvent pointerEvent = (PointerEvent) obj;
                    ?? r2 = pointerEvent.changes;
                    size = r2.size();
                    i2 = 0;
                    while (i2 < size) {
                    }
                    return pointerEvent;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pointerEventHandlerCoroutine = selectionGesturesKt$awaitDown$1.L$0;
                ResultKt.throwOnFailure(obj);
                PointerEvent pointerEvent2 = (PointerEvent) obj;
                ?? r22 = pointerEvent2.changes;
                size = r22.size();
                i2 = 0;
                while (i2 < size) {
                    if (PointerType.changedToDownIgnoreConsumed((PointerInputChange) r22.get(i2))) {
                        i2++;
                    } else {
                        PointerEventPass pointerEventPass2 = PointerEventPass.Main;
                        selectionGesturesKt$awaitDown$1.L$0 = pointerEventHandlerCoroutine;
                        selectionGesturesKt$awaitDown$1.label = 1;
                        obj = pointerEventHandlerCoroutine.awaitPointerEvent(pointerEventPass2, selectionGesturesKt$awaitDown$1);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        PointerEvent pointerEvent22 = (PointerEvent) obj;
                        ?? r222 = pointerEvent22.changes;
                        size = r222.size();
                        i2 = 0;
                        while (i2 < size) {
                        }
                    }
                }
                return pointerEvent22;
            }
        }
        selectionGesturesKt$awaitDown$1 = new SelectionGesturesKt$awaitDown$1(baseContinuationImpl);
        Object obj2 = selectionGesturesKt$awaitDown$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = selectionGesturesKt$awaitDown$1.label;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$mouseSelection(SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine, MouseSelectionObserver mouseSelectionObserver, Splitter splitter, PointerEvent pointerEvent, BaseContinuationImpl baseContinuationImpl) {
        SelectionGesturesKt$mouseSelection$1 selectionGesturesKt$mouseSelection$1;
        int i;
        PointerInputChange pointerInputChange;
        SelectionAdjustment$Companion$$ExternalSyntheticLambda0 selectionAdjustment$Companion$$ExternalSyntheticLambda0;
        if (baseContinuationImpl instanceof SelectionGesturesKt$mouseSelection$1) {
            selectionGesturesKt$mouseSelection$1 = (SelectionGesturesKt$mouseSelection$1) baseContinuationImpl;
            int i2 = selectionGesturesKt$mouseSelection$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                selectionGesturesKt$mouseSelection$1.label = i2 - Integer.MIN_VALUE;
                Object obj = selectionGesturesKt$mouseSelection$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i = selectionGesturesKt$mouseSelection$1.label;
                int i3 = 0;
                if (i == 0) {
                    if (i == 1) {
                        MouseSelectionObserver mouseSelectionObserver2 = selectionGesturesKt$mouseSelection$1.L$1;
                        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine2 = selectionGesturesKt$mouseSelection$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        if (((Boolean) obj).booleanValue()) {
                            ?? r12 = SuspendingPointerInputModifierNodeImpl.this.currentEvent.changes;
                            int size = r12.size();
                            while (i3 < size) {
                                PointerInputChange pointerInputChange2 = (PointerInputChange) r12.get(i3);
                                if (PointerType.changedToUp(pointerInputChange2)) {
                                    pointerInputChange2.consume();
                                }
                                i3++;
                            }
                        }
                        mouseSelectionObserver2.onDragDone();
                        return Unit.INSTANCE;
                    }
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mouseSelectionObserver = selectionGesturesKt$mouseSelection$1.L$1;
                    pointerEventHandlerCoroutine = selectionGesturesKt$mouseSelection$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    if (((Boolean) obj).booleanValue()) {
                        ?? r11 = SuspendingPointerInputModifierNodeImpl.this.currentEvent.changes;
                        int size2 = r11.size();
                        while (i3 < size2) {
                            PointerInputChange pointerInputChange3 = (PointerInputChange) r11.get(i3);
                            if (PointerType.changedToUp(pointerInputChange3)) {
                                pointerInputChange3.consume();
                            }
                            i3++;
                        }
                    }
                    mouseSelectionObserver.onDragDone();
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                PointerInputChange pointerInputChange4 = (PointerInputChange) splitter.strategy;
                PointerInputChange pointerInputChange5 = (PointerInputChange) pointerEvent.changes.get(0);
                if (pointerInputChange4 != null) {
                    long j = pointerInputChange5.uptimeMillis - pointerInputChange4.uptimeMillis;
                    ViewConfiguration viewConfiguration = (ViewConfiguration) splitter.trimmer;
                    if (j < viewConfiguration.getDoubleTapTimeoutMillis()) {
                        float f = DragGestureDetectorKt.mouseToTouchSlopRatio;
                        if (Offset.m280getDistanceimpl(Offset.m284minusMKHz9U(pointerInputChange4.position, pointerInputChange5.position)) < (PointerType.m408equalsimpl0$1(pointerInputChange4.type, 2) ? viewConfiguration.getTouchSlop() * DragGestureDetectorKt.mouseToTouchSlopRatio : viewConfiguration.getTouchSlop())) {
                            splitter.limit++;
                            splitter.strategy = pointerInputChange5;
                            pointerInputChange = (PointerInputChange) pointerEvent.changes.get(0);
                            int i4 = splitter.limit;
                            selectionAdjustment$Companion$$ExternalSyntheticLambda0 = i4 == 1 ? i4 != 2 ? SelectionAdjustment$Companion.Paragraph : SelectionAdjustment$Companion.Word : SelectionAdjustment$Companion.None;
                            if (mouseSelectionObserver.mo171onStart3MmeM6k(pointerInputChange.position, selectionAdjustment$Companion$$ExternalSyntheticLambda0)) {
                                ScaffoldKt$Scaffold$1$1 scaffoldKt$Scaffold$1$1 = new ScaffoldKt$Scaffold$1$1(mouseSelectionObserver, 23, selectionAdjustment$Companion$$ExternalSyntheticLambda0);
                                selectionGesturesKt$mouseSelection$1.L$0 = pointerEventHandlerCoroutine;
                                selectionGesturesKt$mouseSelection$1.L$1 = mouseSelectionObserver;
                                selectionGesturesKt$mouseSelection$1.label = 2;
                                obj = DragGestureDetectorKt.m49dragjO51t88(pointerEventHandlerCoroutine, pointerInputChange.id, scaffoldKt$Scaffold$1$1, selectionGesturesKt$mouseSelection$1);
                                if (obj == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                if (((Boolean) obj).booleanValue()) {
                                }
                                mouseSelectionObserver.onDragDone();
                            }
                            return Unit.INSTANCE;
                        }
                    }
                }
                splitter.limit = 1;
                splitter.strategy = pointerInputChange5;
                pointerInputChange = (PointerInputChange) pointerEvent.changes.get(0);
                int i42 = splitter.limit;
                if (i42 == 1) {
                }
                if (mouseSelectionObserver.mo171onStart3MmeM6k(pointerInputChange.position, selectionAdjustment$Companion$$ExternalSyntheticLambda0)) {
                }
                return Unit.INSTANCE;
            }
        }
        selectionGesturesKt$mouseSelection$1 = new SelectionGesturesKt$mouseSelection$1(baseContinuationImpl);
        Object obj2 = selectionGesturesKt$mouseSelection$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = selectionGesturesKt$mouseSelection$1.label;
        int i32 = 0;
        if (i == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00ba A[Catch: CancellationException -> 0x0030, TryCatch #0 {CancellationException -> 0x0030, blocks: (B:12:0x002b, B:13:0x00b2, B:15:0x00ba, B:17:0x00c6, B:19:0x00d2, B:21:0x00d5, B:24:0x00d7, B:28:0x00db, B:32:0x0041, B:34:0x0065, B:36:0x0069, B:38:0x0079, B:39:0x0085, B:43:0x0098, B:48:0x0081, B:50:0x004b), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00db A[Catch: CancellationException -> 0x0030, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0030, blocks: (B:12:0x002b, B:13:0x00b2, B:15:0x00ba, B:17:0x00c6, B:19:0x00d2, B:21:0x00d5, B:24:0x00d7, B:28:0x00db, B:32:0x0041, B:34:0x0065, B:36:0x0069, B:38:0x0079, B:39:0x0085, B:43:0x0098, B:48:0x0081, B:50:0x004b), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069 A[Catch: CancellationException -> 0x0030, TryCatch #0 {CancellationException -> 0x0030, blocks: (B:12:0x002b, B:13:0x00b2, B:15:0x00ba, B:17:0x00c6, B:19:0x00d2, B:21:0x00d5, B:24:0x00d7, B:28:0x00db, B:32:0x0041, B:34:0x0065, B:36:0x0069, B:38:0x0079, B:39:0x0085, B:43:0x0098, B:48:0x0081, B:50:0x004b), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object, java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object access$touchSelection(SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine, TextDragObserver textDragObserver, PointerEvent pointerEvent, BaseContinuationImpl baseContinuationImpl) {
        SelectionGesturesKt$touchSelection$1 selectionGesturesKt$touchSelection$1;
        int i;
        PointerInputChange pointerInputChange;
        PointerInputChange pointerInputChange2;
        int i2 = 0;
        try {
            if (baseContinuationImpl instanceof SelectionGesturesKt$touchSelection$1) {
                selectionGesturesKt$touchSelection$1 = (SelectionGesturesKt$touchSelection$1) baseContinuationImpl;
                int i3 = selectionGesturesKt$touchSelection$1.label;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    selectionGesturesKt$touchSelection$1.label = i3 - Integer.MIN_VALUE;
                    Object obj = selectionGesturesKt$touchSelection$1.result;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    i = selectionGesturesKt$touchSelection$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        pointerInputChange = (PointerInputChange) CollectionsKt.first((List) pointerEvent.changes);
                        long j = pointerInputChange.id;
                        selectionGesturesKt$touchSelection$1.L$0 = pointerEventHandlerCoroutine;
                        selectionGesturesKt$touchSelection$1.L$1 = textDragObserver;
                        selectionGesturesKt$touchSelection$1.L$2 = pointerInputChange;
                        selectionGesturesKt$touchSelection$1.label = 1;
                        obj = DragGestureDetectorKt.m48awaitLongPressOrCancellationrnUCldI(pointerEventHandlerCoroutine, j, selectionGesturesKt$touchSelection$1);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            textDragObserver = selectionGesturesKt$touchSelection$1.L$1;
                            pointerEventHandlerCoroutine = selectionGesturesKt$touchSelection$1.L$0;
                            ResultKt.throwOnFailure(obj);
                            if (((Boolean) obj).booleanValue()) {
                                textDragObserver.onCancel();
                            } else {
                                ?? r11 = SuspendingPointerInputModifierNodeImpl.this.currentEvent.changes;
                                int size = r11.size();
                                while (i2 < size) {
                                    PointerInputChange pointerInputChange3 = (PointerInputChange) r11.get(i2);
                                    if (PointerType.changedToUp(pointerInputChange3)) {
                                        pointerInputChange3.consume();
                                    }
                                    i2++;
                                }
                                textDragObserver.onStop();
                            }
                            return Unit.INSTANCE;
                        }
                        PointerInputChange pointerInputChange4 = selectionGesturesKt$touchSelection$1.L$2;
                        textDragObserver = selectionGesturesKt$touchSelection$1.L$1;
                        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine2 = selectionGesturesKt$touchSelection$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        pointerInputChange = pointerInputChange4;
                        pointerEventHandlerCoroutine = pointerEventHandlerCoroutine2;
                    }
                    pointerInputChange2 = (PointerInputChange) obj;
                    if (pointerInputChange2 != null) {
                        long j2 = pointerInputChange2.position;
                        ViewConfiguration viewConfiguration = pointerEventHandlerCoroutine.getViewConfiguration();
                        int i4 = pointerInputChange.type;
                        float f = DragGestureDetectorKt.mouseToTouchSlopRatio;
                        if (Offset.m280getDistanceimpl(Offset.m284minusMKHz9U(pointerInputChange.position, j2)) < (PointerType.m408equalsimpl0$1(i4, 2) ? viewConfiguration.getTouchSlop() * DragGestureDetectorKt.mouseToTouchSlopRatio : viewConfiguration.getTouchSlop())) {
                            textDragObserver.mo141onStartk4lQ0M(j2);
                            long j3 = pointerInputChange2.id;
                            SelectionGesturesKt$touchSelection$2 selectionGesturesKt$touchSelection$2 = new SelectionGesturesKt$touchSelection$2(textDragObserver, i2);
                            selectionGesturesKt$touchSelection$1.L$0 = pointerEventHandlerCoroutine;
                            selectionGesturesKt$touchSelection$1.L$1 = textDragObserver;
                            selectionGesturesKt$touchSelection$1.L$2 = null;
                            selectionGesturesKt$touchSelection$1.label = 2;
                            obj = DragGestureDetectorKt.m49dragjO51t88(pointerEventHandlerCoroutine, j3, selectionGesturesKt$touchSelection$2, selectionGesturesKt$touchSelection$1);
                            if (obj == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            if (((Boolean) obj).booleanValue()) {
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            }
            if (i != 0) {
            }
            pointerInputChange2 = (PointerInputChange) obj;
            if (pointerInputChange2 != null) {
            }
            return Unit.INSTANCE;
        } catch (CancellationException e) {
            textDragObserver.onCancel();
            throw e;
        }
        selectionGesturesKt$touchSelection$1 = new SelectionGesturesKt$touchSelection$1(baseContinuationImpl);
        Object obj2 = selectionGesturesKt$touchSelection$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i = selectionGesturesKt$touchSelection$1.label;
    }

    public static final Selection.AnchorInfo access$updateSelectionBoundary(final SelectionLayout selectionLayout, final SelectableInfo selectableInfo, Selection.AnchorInfo anchorInfo) {
        final int i = selectionLayout.isStartHandle() ? selectableInfo.rawStartHandleOffset : selectableInfo.rawEndHandleOffset;
        if ((selectionLayout.isStartHandle() ? selectionLayout.getStartSlot() : selectionLayout.getEndSlot()) != selectableInfo.slot) {
            return selectableInfo.anchorForOffset(i);
        }
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final Lazy lazy = ResultKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: androidx.compose.foundation.text.selection.SelectionAdjustmentKt$updateSelectionBoundary$currentRawLine$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(SelectableInfo.this.textLayoutResult.getLineForOffset(i));
            }
        });
        final int i2 = selectionLayout.isStartHandle() ? selectableInfo.rawEndHandleOffset : selectableInfo.rawStartHandleOffset;
        final int i3 = i;
        Lazy lazy2 = ResultKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: androidx.compose.foundation.text.selection.SelectionAdjustmentKt$updateSelectionBoundary$anchorSnappedToWordBoundary$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, kotlin.Lazy] */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int intValue = ((Number) lazy.getValue()).intValue();
                SelectionLayout selectionLayout2 = selectionLayout;
                boolean isStartHandle = selectionLayout2.isStartHandle();
                boolean z = selectionLayout2.getCrossStatus() == 1;
                SelectableInfo selectableInfo2 = SelectableInfo.this;
                TextLayoutResult textLayoutResult = selectableInfo2.textLayoutResult;
                int i4 = i3;
                long m518getWordBoundaryjx7JFs = textLayoutResult.m518getWordBoundaryjx7JFs(i4);
                int i5 = TextRange.$r8$clinit;
                int i6 = (int) (m518getWordBoundaryjx7JFs >> 32);
                TextLayoutResult textLayoutResult2 = selectableInfo2.textLayoutResult;
                int lineForOffset = textLayoutResult2.getLineForOffset(i6);
                int i7 = textLayoutResult2.multiParagraph.lineCount;
                if (lineForOffset != intValue) {
                    i6 = intValue >= i7 ? textLayoutResult2.getLineStart(i7 - 1) : textLayoutResult2.getLineStart(intValue);
                }
                int i8 = (int) (m518getWordBoundaryjx7JFs & 4294967295L);
                if (textLayoutResult2.getLineForOffset(i8) != intValue) {
                    i8 = intValue >= i7 ? textLayoutResult2.getLineEnd(i7 - 1, false) : textLayoutResult2.getLineEnd(intValue, false);
                }
                int i9 = i2;
                if (i6 == i9) {
                    return selectableInfo2.anchorForOffset(i8);
                }
                if (i8 == i9) {
                    return selectableInfo2.anchorForOffset(i6);
                }
                if (!(isStartHandle ^ z) ? i4 >= i6 : i4 > i8) {
                    i6 = i8;
                }
                return selectableInfo2.anchorForOffset(i6);
            }
        });
        if (selectableInfo.selectableId != anchorInfo.selectableId) {
            return (Selection.AnchorInfo) lazy2.getValue();
        }
        int i4 = selectableInfo.rawPreviousHandleOffset;
        if (i == i4) {
            return anchorInfo;
        }
        TextLayoutResult textLayoutResult = selectableInfo.textLayoutResult;
        if (((Number) lazy.getValue()).intValue() != textLayoutResult.getLineForOffset(i4)) {
            return (Selection.AnchorInfo) lazy2.getValue();
        }
        int i5 = anchorInfo.offset;
        long m518getWordBoundaryjx7JFs = textLayoutResult.m518getWordBoundaryjx7JFs(i5);
        boolean isStartHandle = selectionLayout.isStartHandle();
        if (i4 != -1) {
            if (i != i4) {
                if (!(isStartHandle ^ (selectableInfo.getRawCrossStatus() == 1))) {
                }
            }
            return selectableInfo.anchorForOffset(i);
        }
        int i6 = TextRange.$r8$clinit;
        return (i5 == ((int) (m518getWordBoundaryjx7JFs >> 32)) || i5 == ((int) (m518getWordBoundaryjx7JFs & 4294967295L))) ? (Selection.AnchorInfo) lazy2.getValue() : selectableInfo.anchorForOffset(i);
    }

    public static final Selection.AnchorInfo anchorOnBoundary(SelectableInfo selectableInfo, boolean z, boolean z2, int i, BoundaryFunction boundaryFunction) {
        long j;
        int i2 = z2 ? selectableInfo.rawStartHandleOffset : selectableInfo.rawEndHandleOffset;
        if (i != selectableInfo.slot) {
            return selectableInfo.anchorForOffset(i2);
        }
        long mo169getBoundaryfzxv0v0 = boundaryFunction.mo169getBoundaryfzxv0v0(selectableInfo, i2);
        if (z ^ z2) {
            int i3 = TextRange.$r8$clinit;
            j = mo169getBoundaryfzxv0v0 >> 32;
        } else {
            int i4 = TextRange.$r8$clinit;
            j = 4294967295L & mo169getBoundaryfzxv0v0;
        }
        return selectableInfo.anchorForOffset((int) j);
    }

    public static final int appendSelectableInfo_Parwq6A$otherDirection(int i, int i2, SelectionLayoutBuilder selectionLayoutBuilder, long j, Selection.AnchorInfo anchorInfo) {
        if (anchorInfo == null) {
            return resolve2dDirection(i, i2);
        }
        int compare = selectionLayoutBuilder.selectableIdOrderingComparator.compare(Long.valueOf(anchorInfo.selectableId), Long.valueOf(j));
        if (compare < 0) {
            return 1;
        }
        return compare > 0 ? 3 : 2;
    }

    public static final Selection.AnchorInfo changeOffset(Selection.AnchorInfo anchorInfo, SelectableInfo selectableInfo, int i) {
        return new Selection.AnchorInfo(selectableInfo.textLayoutResult.getBidiRunDirection(i), i, anchorInfo.selectableId);
    }

    /* renamed from: containsInclusive-Uv8p0NA, reason: not valid java name */
    public static final boolean m179containsInclusiveUv8p0NA(Rect rect, long j) {
        float m281getXimpl = Offset.m281getXimpl(j);
        if (rect.left <= m281getXimpl && m281getXimpl <= rect.right) {
            float m282getYimpl = Offset.m282getYimpl(j);
            if (rect.top <= m282getYimpl && m282getYimpl <= rect.bottom) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0023, code lost:
    
        if (r1 <= r6.getHeight()) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AndroidImageBitmap createHandleImage(CacheDrawScope cacheDrawScope, float f) {
        CanvasDrawScope canvasDrawScope2;
        int ceil = ((int) Math.ceil(f)) * 2;
        AndroidImageBitmap androidImageBitmap = imageBitmap;
        AndroidCanvas androidCanvas = canvas;
        CanvasDrawScope canvasDrawScope3 = canvasDrawScope;
        if (androidImageBitmap != null && androidCanvas != null) {
            Bitmap bitmap = androidImageBitmap.bitmap;
            if (ceil <= bitmap.getWidth()) {
            }
        }
        androidImageBitmap = ColorKt.m321ImageBitmapx__hDU$default(ceil, ceil, 1);
        imageBitmap = androidImageBitmap;
        androidCanvas = ColorKt.Canvas(androidImageBitmap);
        canvas = androidCanvas;
        AndroidImageBitmap androidImageBitmap2 = androidImageBitmap;
        AndroidCanvas androidCanvas2 = androidCanvas;
        if (canvasDrawScope3 == null) {
            canvasDrawScope2 = new CanvasDrawScope();
            canvasDrawScope = canvasDrawScope2;
        } else {
            canvasDrawScope2 = canvasDrawScope3;
        }
        LayoutDirection layoutDirection = cacheDrawScope.cacheParams.getLayoutDirection();
        Bitmap bitmap2 = androidImageBitmap2.bitmap;
        long Size = FragmentManager$FragmentIntentSenderContract.Size(bitmap2.getWidth(), bitmap2.getHeight());
        CanvasDrawScope.DrawParams drawParams = canvasDrawScope2.drawParams;
        Density density = drawParams.density;
        LayoutDirection layoutDirection2 = drawParams.layoutDirection;
        Canvas canvas2 = drawParams.canvas;
        long j = drawParams.size;
        drawParams.density = cacheDrawScope;
        drawParams.layoutDirection = layoutDirection;
        drawParams.canvas = androidCanvas2;
        drawParams.size = Size;
        androidCanvas2.save();
        CanvasDrawScope canvasDrawScope4 = canvasDrawScope2;
        DrawScope.m386drawRectnJ9OG0$default(canvasDrawScope4, Color.Black, 0L, canvasDrawScope2.mo391getSizeNHjbRc(), 0.0f, 58);
        DrawScope.m386drawRectnJ9OG0$default(canvasDrawScope4, ColorKt.Color(4278190080L), 0L, FragmentManager$FragmentIntentSenderContract.Size(f, f), 0.0f, 120);
        r0.mo368drawCircleVaOC9Bg(ColorKt.Color(4278190080L), f, (r20 & 4) != 0 ? canvasDrawScope2.mo390getCenterF1C5BW0() : TsUtil.Offset(f, f), (r20 & 8) != 0 ? 1.0f : 0.0f, (r20 & 16) != 0 ? Fill.INSTANCE : null, null, 3);
        androidCanvas2.restore();
        drawParams.density = density;
        drawParams.layoutDirection = layoutDirection2;
        drawParams.canvas = canvas2;
        drawParams.size = j;
        return androidImageBitmap2;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0132 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0138  */
    /* renamed from: getMagnifierCenter-JVtK1S4, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long m180getMagnifierCenterJVtK1S4(SelectionManager selectionManager, long j, Selection.AnchorInfo anchorInfo) {
        LayoutCoordinates layoutCoordinates;
        LayoutCoordinates layoutCoordinates2;
        long TextRange;
        int lineForOffset;
        int lineForOffset2;
        float coerceIn;
        float lineBottom;
        int lineForOffset3;
        MultiWidgetSelectionDelegate multiWidgetSelectionDelegate = (MultiWidgetSelectionDelegate) selectionManager.selectionRegistrar._selectableMap.get(anchorInfo.selectableId);
        if (multiWidgetSelectionDelegate == null || (layoutCoordinates = selectionManager.containerLayoutCoordinates) == null || (layoutCoordinates2 = multiWidgetSelectionDelegate.getLayoutCoordinates()) == null) {
            return 9205357640488583168L;
        }
        SelectionController$modifier$1 selectionController$modifier$1 = multiWidgetSelectionDelegate.layoutResultCallback;
        TextLayoutResult textLayoutResult = (TextLayoutResult) selectionController$modifier$1.invoke();
        int lastVisibleOffset = textLayoutResult == null ? 0 : multiWidgetSelectionDelegate.getLastVisibleOffset(textLayoutResult);
        int i = anchorInfo.offset;
        if (i > lastVisibleOffset) {
            return 9205357640488583168L;
        }
        Offset offset = (Offset) selectionManager.currentDragPosition$delegate.getValue();
        Intrinsics.checkNotNull(offset);
        float m281getXimpl = Offset.m281getXimpl(layoutCoordinates2.mo421localPositionOfR5De75A(layoutCoordinates, offset.packedValue));
        TextLayoutResult textLayoutResult2 = (TextLayoutResult) selectionController$modifier$1.invoke();
        if (textLayoutResult2 == null) {
            TextRange = TextRange.Zero;
        } else {
            int lastVisibleOffset2 = multiWidgetSelectionDelegate.getLastVisibleOffset(textLayoutResult2);
            if (lastVisibleOffset2 < 1) {
                TextRange = TextRange.Zero;
            } else {
                int lineForOffset4 = textLayoutResult2.getLineForOffset(Collections.coerceIn(i, 0, lastVisibleOffset2 - 1));
                TextRange = TextRangeKt.TextRange(textLayoutResult2.getLineStart(lineForOffset4), textLayoutResult2.getLineEnd(lineForOffset4, true));
            }
        }
        if (TextRange.m521getCollapsedimpl(TextRange)) {
            TextLayoutResult textLayoutResult3 = (TextLayoutResult) selectionController$modifier$1.invoke();
            coerceIn = (textLayoutResult3 != null && (lineForOffset3 = textLayoutResult3.getLineForOffset(i)) < textLayoutResult3.multiParagraph.lineCount) ? textLayoutResult3.getLineLeft(lineForOffset3) : -1.0f;
        } else {
            int i2 = (int) (TextRange >> 32);
            TextLayoutResult textLayoutResult4 = (TextLayoutResult) selectionController$modifier$1.invoke();
            float lineLeft = (textLayoutResult4 != null && (lineForOffset = textLayoutResult4.getLineForOffset(i2)) < textLayoutResult4.multiParagraph.lineCount) ? textLayoutResult4.getLineLeft(lineForOffset) : -1.0f;
            int i3 = ((int) (4294967295L & TextRange)) - 1;
            TextLayoutResult textLayoutResult5 = (TextLayoutResult) selectionController$modifier$1.invoke();
            float lineRight = (textLayoutResult5 != null && (lineForOffset2 = textLayoutResult5.getLineForOffset(i3)) < textLayoutResult5.multiParagraph.lineCount) ? textLayoutResult5.getLineRight(lineForOffset2) : -1.0f;
            coerceIn = Collections.coerceIn(m281getXimpl, Math.min(lineLeft, lineRight), Math.max(lineLeft, lineRight));
        }
        if (coerceIn == -1.0f) {
            return 9205357640488583168L;
        }
        if (!IntSize.m582equalsimpl0(j, 0L) && Math.abs(m281getXimpl - coerceIn) > ((int) (j >> 32)) / 2) {
            return 9205357640488583168L;
        }
        TextLayoutResult textLayoutResult6 = (TextLayoutResult) selectionController$modifier$1.invoke();
        if (textLayoutResult6 != null) {
            int lineForOffset5 = textLayoutResult6.getLineForOffset(i);
            MultiParagraph multiParagraph = textLayoutResult6.multiParagraph;
            if (lineForOffset5 < multiParagraph.lineCount) {
                float lineTop = multiParagraph.getLineTop(lineForOffset5);
                lineBottom = ((multiParagraph.getLineBottom(lineForOffset5) - lineTop) / 2) + lineTop;
                if (lineBottom != -1.0f) {
                    return 9205357640488583168L;
                }
                return layoutCoordinates.mo421localPositionOfR5De75A(layoutCoordinates2, TsUtil.Offset(coerceIn, lineBottom));
            }
        }
        lineBottom = -1.0f;
        if (lineBottom != -1.0f) {
        }
    }

    /* renamed from: getOffsetForPosition-3MmeM6k, reason: not valid java name */
    public static final int m181getOffsetForPosition3MmeM6k(long j, TextLayoutResult textLayoutResult) {
        if (Offset.m282getYimpl(j) <= 0.0f) {
            return 0;
        }
        float m282getYimpl = Offset.m282getYimpl(j);
        MultiParagraph multiParagraph = textLayoutResult.multiParagraph;
        return m282getYimpl >= multiParagraph.height ? textLayoutResult.layoutInput.text.text.length() : multiParagraph.m511getOffsetForPositionk4lQ0M(j);
    }

    public static final long getSelectionHandleCoordinates(TextLayoutResult textLayoutResult, int i, boolean z, boolean z2) {
        int lineForOffset = textLayoutResult.getLineForOffset(i);
        MultiParagraph multiParagraph = textLayoutResult.multiParagraph;
        if (lineForOffset >= multiParagraph.lineCount) {
            return 9205357640488583168L;
        }
        boolean z3 = textLayoutResult.getBidiRunDirection(((!z || z2) && (z || !z2)) ? Math.max(i + (-1), 0) : i) == textLayoutResult.getParagraphDirection(i);
        multiParagraph.requireIndexInRangeInclusiveEnd(i);
        int length = ((AnnotatedString) multiParagraph.intrinsics.url).text.length();
        ArrayList arrayList = multiParagraph.paragraphInfoList;
        ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(i == length ? CollectionsKt__CollectionsKt.getLastIndex(arrayList) : MathKt.findParagraphByIndex(i, arrayList));
        AndroidParagraph androidParagraph = paragraphInfo.paragraph;
        int localIndex = paragraphInfo.toLocalIndex(i);
        TextLayout textLayout = androidParagraph.layout;
        float primaryHorizontal = z3 ? textLayout.getPrimaryHorizontal(localIndex, false) : textLayout.getSecondaryHorizontal(localIndex, false);
        long j = textLayoutResult.size;
        return TsUtil.Offset(Collections.coerceIn(primaryHorizontal, 0.0f, (int) (j >> 32)), Collections.coerceIn(multiParagraph.getLineBottom(lineForOffset), 0.0f, (int) (j & 4294967295L)));
    }

    public static final ResolvedTextDirection getTextDirectionForOffset(TextLayoutResult textLayoutResult, int i) {
        TextLayoutInput textLayoutInput = textLayoutResult.layoutInput;
        if (textLayoutInput.text.text.length() != 0) {
            int lineForOffset = textLayoutResult.getLineForOffset(i);
            if ((i != 0 && lineForOffset == textLayoutResult.getLineForOffset(i - 1)) || (i != textLayoutInput.text.text.length() && lineForOffset == textLayoutResult.getLineForOffset(i + 1))) {
                return textLayoutResult.getBidiRunDirection(i);
            }
        }
        return textLayoutResult.getParagraphDirection(i);
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, java.util.List] */
    public static final boolean isPrecisePointer(PointerEvent pointerEvent) {
        ?? r5 = pointerEvent.changes;
        int size = r5.size();
        for (int i = 0; i < size; i++) {
            if (!PointerType.m408equalsimpl0$1(((PointerInputChange) r5.get(i)).type, 2)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean isSelectionHandleInVisibleBound(TextFieldSelectionManager textFieldSelectionManager, boolean z) {
        LayoutCoordinates layoutCoordinates;
        LegacyTextFieldState legacyTextFieldState = textFieldSelectionManager.state;
        if (legacyTextFieldState == null || (layoutCoordinates = legacyTextFieldState.getLayoutCoordinates()) == null) {
            return false;
        }
        return m179containsInclusiveUv8p0NA(visibleBounds(layoutCoordinates), textFieldSelectionManager.m186getHandlePositiontuRUvjQ$foundation_release(z));
    }

    public static final int resolve2dDirection(int i, int i2) {
        int ordinal = Transition$$ExternalSyntheticOutline0.ordinal(i2);
        if (ordinal == 0) {
            return 1;
        }
        if (ordinal == 1) {
            int ordinal2 = Transition$$ExternalSyntheticOutline0.ordinal(i);
            if (ordinal2 == 0) {
                return 1;
            }
            if (ordinal2 == 1) {
                return 2;
            }
            if (ordinal2 != 2) {
                throw new HttpException();
            }
        } else if (ordinal != 2) {
            throw new HttpException();
        }
        return 3;
    }

    public static final Rect visibleBounds(LayoutCoordinates layoutCoordinates) {
        Rect boundsInWindow = LayoutIdKt.boundsInWindow(layoutCoordinates);
        return IntSizeKt.m584Rect0a9Yr6o(layoutCoordinates.mo427windowToLocalMKHz9U(TsUtil.Offset(boundsInWindow.left, boundsInWindow.top)), layoutCoordinates.mo427windowToLocalMKHz9U(TsUtil.Offset(boundsInWindow.right, boundsInWindow.bottom)));
    }

    public static final void SelectionContainer(Modifier modifier, Selection selection, Function1 function1, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(2078139907);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(selection) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changedInstance(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerImpl.changedInstance(composableLambdaImpl) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            SelectionRegistrarImpl selectionRegistrarImpl = (SelectionRegistrarImpl) MathHelpersKt.rememberSaveable(new Object[0], SelectionRegistrarImpl.Saver, SelectionRegistrarKt$LocalSelectionRegistrar$1.INSTANCE$1, composerImpl, 3072, 4);
            Object rememberedValue = composerImpl.rememberedValue();
            Object obj = Composer$Companion.Empty;
            if (rememberedValue == obj) {
                rememberedValue = new SelectionManager(selectionRegistrarImpl);
                composerImpl.updateRememberedValue(rememberedValue);
            }
            SelectionManager selectionManager = (SelectionManager) rememberedValue;
            selectionManager.hapticFeedBack = (HapticFeedback) composerImpl.consume(CompositionLocalsKt.LocalHapticFeedback);
            selectionManager.clipboardManager = (ClipboardManager) composerImpl.consume(CompositionLocalsKt.LocalClipboardManager);
            selectionManager.textToolbar = (TextToolbar) composerImpl.consume(CompositionLocalsKt.LocalTextToolbar);
            selectionManager.onSelectionChange = new ScaffoldKt$Scaffold$1$1(selectionManager, 24, function1);
            selectionManager.setSelection(selection);
            BasicTextKt.ContextMenuArea(selectionManager, ThreadMap_jvmKt.rememberComposableLambda(-123806316, new CrossfadeKt$Crossfade$5$1(selectionRegistrarImpl, modifier, selectionManager, composableLambdaImpl, 1), composerImpl), composerImpl, 48);
            boolean changedInstance = composerImpl.changedInstance(selectionManager);
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (changedInstance || rememberedValue2 == obj) {
                rememberedValue2 = new SelectionManager.AnonymousClass1(selectionManager, 1);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            AnchoredGroupPath.DisposableEffect(selectionManager, (Function1) rememberedValue2, composerImpl);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new MaterialThemeKt$MaterialTheme$2(modifier, selection, function1, composableLambdaImpl, i, 3);
        }
    }
}
