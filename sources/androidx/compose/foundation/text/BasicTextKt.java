package androidx.compose.foundation.text;

import android.text.Spanned;
import android.view.KeyEvent;
import androidx.activity.compose.BackHandlerKt$BackHandler$3;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Animatable$runAnimation$2;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.foundation.CanvasKt$Canvas$1;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.IndicationKt$indication$2;
import androidx.compose.foundation.Magnifier_androidKt;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.contextmenu.ContextMenuScope$item$1;
import androidx.compose.foundation.contextmenu.ContextMenuState;
import androidx.compose.foundation.gestures.DefaultScrollableState;
import androidx.compose.foundation.gestures.DraggableKt$rememberDraggableState$1$1;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxKt$Box$2;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.relocation.BringIntoViewRequesterImpl;
import androidx.compose.foundation.relocation.ScrollIntoView;
import androidx.compose.foundation.text.handwriting.StylusHandwritingKt;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter;
import androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt;
import androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter_androidKt;
import androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter_androidKt$inputMethodManagerFactory$1;
import androidx.compose.foundation.text.modifiers.SelectableTextAnnotatedStringElement;
import androidx.compose.foundation.text.modifiers.SelectionController;
import androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement;
import androidx.compose.foundation.text.modifiers.TextStringSimpleElement;
import androidx.compose.foundation.text.selection.OffsetProvider;
import androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1;
import androidx.compose.foundation.text.selection.SelectionGesturesKt$updateSelectionTouchMode$1;
import androidx.compose.foundation.text.selection.SelectionManager;
import androidx.compose.foundation.text.selection.SelectionRegistrar;
import androidx.compose.foundation.text.selection.SelectionRegistrarKt;
import androidx.compose.foundation.text.selection.SimpleLayoutKt;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager$cursorDragObserver$1;
import androidx.compose.foundation.text.selection.TextPreparedSelectionState;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.material3.AppBarKt$settleAppBar$2;
import androidx.compose.material3.FabPlacement;
import androidx.compose.material3.ScaffoldKt$Scaffold$1$1;
import androidx.compose.material3.SheetState$Companion$Saver$2;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.Pending$keyMap$2;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Recomposer$effectJob$1$1;
import androidx.compose.runtime.Recomposer$performRecompose$1$1;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotIdSetKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.focus.FocusOwner;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.focus.FocusTraversalKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.pointer.AndroidPointerIconType;
import androidx.compose.ui.input.pointer.PointerHoverIconModifierElement;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.node.NodeCoordinator$drawBlock$1;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.DelegatingSoftwareKeyboardController;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
import androidx.compose.ui.platform.WindowInfo;
import androidx.compose.ui.platform.WindowInfoImpl;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyResolverImpl;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.PlatformTextInputService;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputService;
import androidx.compose.ui.text.input.TextInputSession;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$2$1;
import androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$3;
import androidx.core.view.WindowCompat;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.EmojiProcessor$EmojiProcessLookupCallback;
import androidx.emoji2.text.TypefaceEmojiSpan;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.loader.app.LoaderManagerImpl;
import androidx.media3.extractor.ts.TsUtil;
import androidx.media3.extractor.wav.WavFormat;
import androidx.savedstate.SavedStateRegistry;
import coil.ImageLoader$Builder;
import coil.network.HttpException;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.dsp.DSPHomeViewKt$GainCard$1$2$1;
import java.text.BreakIterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.math.MathKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.internal.ContextScope;
import okhttp3.Request;

/* loaded from: classes.dex */
public abstract class BasicTextKt {
    public static final KeyMappingKt$commonKeyMapping$1 platformDefaultKeyMapping = new KeyMappingKt$commonKeyMapping$1(1);
    public static final AndroidPointerIconType textPointerIcon = new AndroidPointerIconType(1008);
    public static final FabPlacement ValidatingEmptyOffsetMappingIdentity = new FabPlacement(0, 0);

    /* JADX WARN: Removed duplicated region for block: B:106:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00b5  */
    /* renamed from: BasicText-VhcvRP8, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m132BasicTextVhcvRP8(final String str, final Modifier modifier, final TextStyle textStyle, Function1 function1, int i, boolean z, final int i2, int i3, ColorProducer colorProducer, ComposerImpl composerImpl, final int i4, final int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z2;
        int i10;
        int i11;
        ColorProducer colorProducer2;
        Function1 function12;
        int i12;
        SelectionRegistrar selectionRegistrar;
        boolean z3;
        SelectionController selectionController;
        int i13;
        ComposerImpl composerImpl2;
        boolean z4;
        Modifier then;
        int i14;
        final int i15;
        final boolean z5;
        final int i16;
        RecomposeScopeImpl endRestartGroup;
        composerImpl.startRestartGroup(-1186827822);
        if ((i4 & 6) == 0) {
            i6 = (composerImpl.changed(str) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= composerImpl.changed(modifier) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= composerImpl.changed(textStyle) ? 256 : 128;
        }
        int i17 = i5 & 8;
        if (i17 != 0) {
            i6 |= 3072;
        } else if ((i4 & 3072) == 0) {
            i6 |= composerImpl.changedInstance(function1) ? 2048 : 1024;
            i7 = 16 & i5;
            if (i7 == 0) {
                i6 |= 24576;
            } else if ((i4 & 24576) == 0) {
                i8 = i;
                i6 |= composerImpl.changed(i8) ? 16384 : 8192;
                i9 = 32 & i5;
                if (i9 != 0) {
                    i6 |= 196608;
                } else if ((196608 & i4) == 0) {
                    z2 = z;
                    i6 |= composerImpl.changed(z2) ? 131072 : 65536;
                    if ((i4 & 1572864) == 0) {
                        i6 |= composerImpl.changed(i2) ? 1048576 : 524288;
                    }
                    i10 = 128 & i5;
                    if (i10 == 0) {
                        i6 |= 12582912;
                        i11 = i3;
                    } else {
                        i11 = i3;
                        if ((i4 & 12582912) == 0) {
                            i6 |= composerImpl.changed(i11) ? 8388608 : 4194304;
                        }
                    }
                    if (((i6 | 100663296) & 38347923) == 38347922 || !composerImpl.getSkipping()) {
                        colorProducer2 = null;
                        function12 = i17 == 0 ? null : function1;
                        int i18 = i7 == 0 ? 1 : i8;
                        boolean z6 = i9 == 0 ? true : z2;
                        i12 = i10 == 0 ? 1 : i11;
                        validateMinMaxLines(i12, i2);
                        selectionRegistrar = (SelectionRegistrar) composerImpl.consume(SelectionRegistrarKt.LocalSelectionRegistrar);
                        if (selectionRegistrar == null) {
                            composerImpl.startReplaceGroup(-1589202404);
                            long j = ((TextSelectionColors) composerImpl.consume(TextSelectionColorsKt.LocalTextSelectionColors)).backgroundColor;
                            Object[] objArr = {selectionRegistrar};
                            NodeCoordinator$drawBlock$1 nodeCoordinator$drawBlock$1 = new NodeCoordinator$drawBlock$1(7, selectionRegistrar);
                            TextFieldKeyInput$process$2$3 textFieldKeyInput$process$2$3 = TextFieldKeyInput$process$2$3.INSTANCE$2;
                            LoaderManagerImpl loaderManagerImpl = SaverKt.AutoSaver;
                            LoaderManagerImpl loaderManagerImpl2 = new LoaderManagerImpl(nodeCoordinator$drawBlock$1, 6, textFieldKeyInput$process$2$3);
                            boolean changedInstance = composerImpl.changedInstance(selectionRegistrar);
                            Object rememberedValue = composerImpl.rememberedValue();
                            NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
                            if (changedInstance || rememberedValue == neverEqualPolicy) {
                                rememberedValue = new Pending$keyMap$2(9, selectionRegistrar);
                                composerImpl.updateRememberedValue(rememberedValue);
                            }
                            long longValue = ((Number) MathHelpersKt.rememberSaveable(objArr, loaderManagerImpl2, (Function0) rememberedValue, composerImpl, 0, 4)).longValue();
                            boolean changed = composerImpl.changed(longValue) | composerImpl.changed(selectionRegistrar) | composerImpl.changed(j);
                            Object rememberedValue2 = composerImpl.rememberedValue();
                            if (changed || rememberedValue2 == neverEqualPolicy) {
                                rememberedValue2 = new SelectionController(longValue, selectionRegistrar, j);
                                composerImpl.updateRememberedValue(rememberedValue2);
                            }
                            selectionController = (SelectionController) rememberedValue2;
                            z3 = false;
                            composerImpl.end(false);
                        } else {
                            z3 = false;
                            composerImpl.startReplaceGroup(-1588686502);
                            composerImpl.end(false);
                            selectionController = null;
                        }
                        if (selectionController == null || function12 != null) {
                            boolean z7 = z3;
                            i13 = i12;
                            composerImpl.startReplaceGroup(-1588564052);
                            Modifier m330graphicsLayerAp8cVGQ$default = ColorKt.m330graphicsLayerAp8cVGQ$default(modifier, 0.0f, 0.0f, 0.0f, null, false, 131071);
                            AnnotatedString annotatedString = new AnnotatedString(str, null, 6);
                            FontFamily.Resolver resolver = (FontFamily.Resolver) composerImpl.consume(CompositionLocalsKt.LocalFontFamilyResolver);
                            if (selectionController != null) {
                                composerImpl2 = composerImpl;
                                z4 = z7;
                                then = m330graphicsLayerAp8cVGQ$default.then(Modifier.Companion.$$INSTANCE).then(new TextAnnotatedStringElement(annotatedString, textStyle, resolver, function12, i18, z6, i2, i13, null));
                            } else {
                                composerImpl2 = composerImpl;
                                z4 = z7;
                                then = m330graphicsLayerAp8cVGQ$default.then(selectionController.modifier).then(new SelectableTextAnnotatedStringElement(annotatedString, textStyle, resolver, function12, i18, z6, i2, i13, selectionController, null));
                            }
                            composerImpl2.end(z4);
                        } else {
                            composerImpl.startReplaceGroup(-1587866335);
                            i13 = i12;
                            then = ColorKt.m330graphicsLayerAp8cVGQ$default(modifier, 0.0f, 0.0f, 0.0f, null, false, 131071).then(new TextStringSimpleElement(str, textStyle, (FontFamily.Resolver) composerImpl.consume(CompositionLocalsKt.LocalFontFamilyResolver), i18, z6, i2, i12, null));
                            composerImpl.end(z3);
                            composerImpl2 = composerImpl;
                        }
                        EmptyMeasurePolicy emptyMeasurePolicy = EmptyMeasurePolicy.INSTANCE;
                        i14 = composerImpl2.compoundKeyHash;
                        Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl2, then);
                        PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                        ComposeUiNode.Companion.getClass();
                        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                        composerImpl.startReusableNode();
                        if (composerImpl2.inserting) {
                            composerImpl.useNode();
                        } else {
                            composerImpl2.createNode(layoutNode$Companion$Constructor$1);
                        }
                        AnchoredGroupPath.m237setimpl(composerImpl2, emptyMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                        AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                        AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier, ComposeUiNode.Companion.SetModifier);
                        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                        if (!composerImpl2.inserting || !Intrinsics.areEqual(composerImpl.rememberedValue(), Integer.valueOf(i14))) {
                            Scale$$ExternalSyntheticOutline0.m(i14, composerImpl2, i14, composeUiNode$Companion$SetModifier$1);
                        }
                        composerImpl2.end(true);
                        i15 = i18;
                        z5 = z6;
                        i16 = i13;
                    } else {
                        composerImpl.skipToGroupEnd();
                        function12 = function1;
                        colorProducer2 = colorProducer;
                        i15 = i8;
                        boolean z8 = z2;
                        i16 = i11;
                        z5 = z8;
                    }
                    endRestartGroup = composerImpl.endRestartGroup();
                    if (endRestartGroup == null) {
                        final Function1 function13 = function12;
                        final ColorProducer colorProducer3 = colorProducer2;
                        endRestartGroup.block = new Function2() { // from class: androidx.compose.foundation.text.BasicTextKt$BasicText$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Number) obj2).intValue();
                                int updateChangedFlags = AnchoredGroupPath.updateChangedFlags(i4 | 1);
                                int i19 = i2;
                                BasicTextKt.m132BasicTextVhcvRP8(str, modifier, textStyle, function13, i15, z5, i19, i16, colorProducer3, (ComposerImpl) obj, updateChangedFlags, i5);
                                return Unit.INSTANCE;
                            }
                        };
                        return;
                    }
                    return;
                }
                z2 = z;
                if ((i4 & 1572864) == 0) {
                }
                i10 = 128 & i5;
                if (i10 == 0) {
                }
                if (((i6 | 100663296) & 38347923) == 38347922) {
                }
                colorProducer2 = null;
                if (i17 == 0) {
                }
                if (i7 == 0) {
                }
                if (i9 == 0) {
                }
                if (i10 == 0) {
                }
                validateMinMaxLines(i12, i2);
                selectionRegistrar = (SelectionRegistrar) composerImpl.consume(SelectionRegistrarKt.LocalSelectionRegistrar);
                if (selectionRegistrar == null) {
                }
                if (selectionController == null) {
                }
                boolean z72 = z3;
                i13 = i12;
                composerImpl.startReplaceGroup(-1588564052);
                Modifier m330graphicsLayerAp8cVGQ$default2 = ColorKt.m330graphicsLayerAp8cVGQ$default(modifier, 0.0f, 0.0f, 0.0f, null, false, 131071);
                AnnotatedString annotatedString2 = new AnnotatedString(str, null, 6);
                FontFamily.Resolver resolver2 = (FontFamily.Resolver) composerImpl.consume(CompositionLocalsKt.LocalFontFamilyResolver);
                if (selectionController != null) {
                }
                composerImpl2.end(z4);
                EmptyMeasurePolicy emptyMeasurePolicy2 = EmptyMeasurePolicy.INSTANCE;
                i14 = composerImpl2.compoundKeyHash;
                Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl2, then);
                PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl.currentCompositionLocalScope();
                ComposeUiNode.Companion.getClass();
                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
                composerImpl.startReusableNode();
                if (composerImpl2.inserting) {
                }
                AnchoredGroupPath.m237setimpl(composerImpl2, emptyMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier2, ComposeUiNode.Companion.SetModifier);
                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
                if (!composerImpl2.inserting) {
                }
                Scale$$ExternalSyntheticOutline0.m(i14, composerImpl2, i14, composeUiNode$Companion$SetModifier$12);
                composerImpl2.end(true);
                i15 = i18;
                z5 = z6;
                i16 = i13;
                endRestartGroup = composerImpl.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            i8 = i;
            i9 = 32 & i5;
            if (i9 != 0) {
            }
            z2 = z;
            if ((i4 & 1572864) == 0) {
            }
            i10 = 128 & i5;
            if (i10 == 0) {
            }
            if (((i6 | 100663296) & 38347923) == 38347922) {
            }
            colorProducer2 = null;
            if (i17 == 0) {
            }
            if (i7 == 0) {
            }
            if (i9 == 0) {
            }
            if (i10 == 0) {
            }
            validateMinMaxLines(i12, i2);
            selectionRegistrar = (SelectionRegistrar) composerImpl.consume(SelectionRegistrarKt.LocalSelectionRegistrar);
            if (selectionRegistrar == null) {
            }
            if (selectionController == null) {
            }
            boolean z722 = z3;
            i13 = i12;
            composerImpl.startReplaceGroup(-1588564052);
            Modifier m330graphicsLayerAp8cVGQ$default22 = ColorKt.m330graphicsLayerAp8cVGQ$default(modifier, 0.0f, 0.0f, 0.0f, null, false, 131071);
            AnnotatedString annotatedString22 = new AnnotatedString(str, null, 6);
            FontFamily.Resolver resolver22 = (FontFamily.Resolver) composerImpl.consume(CompositionLocalsKt.LocalFontFamilyResolver);
            if (selectionController != null) {
            }
            composerImpl2.end(z4);
            EmptyMeasurePolicy emptyMeasurePolicy22 = EmptyMeasurePolicy.INSTANCE;
            i14 = composerImpl2.compoundKeyHash;
            Modifier materializeModifier22 = Actual_jvmKt.materializeModifier(composerImpl2, then);
            PersistentCompositionLocalMap currentCompositionLocalScope22 = composerImpl.currentCompositionLocalScope();
            ComposeUiNode.Companion.getClass();
            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$122 = ComposeUiNode.Companion.Constructor;
            composerImpl.startReusableNode();
            if (composerImpl2.inserting) {
            }
            AnchoredGroupPath.m237setimpl(composerImpl2, emptyMeasurePolicy22, ComposeUiNode.Companion.SetMeasurePolicy);
            AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope22, ComposeUiNode.Companion.SetResolvedCompositionLocals);
            AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier22, ComposeUiNode.Companion.SetModifier);
            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$122 = ComposeUiNode.Companion.SetCompositeKeyHash;
            if (!composerImpl2.inserting) {
            }
            Scale$$ExternalSyntheticOutline0.m(i14, composerImpl2, i14, composeUiNode$Companion$SetModifier$122);
            composerImpl2.end(true);
            i15 = i18;
            z5 = z6;
            i16 = i13;
            endRestartGroup = composerImpl.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        i7 = 16 & i5;
        if (i7 == 0) {
        }
        i8 = i;
        i9 = 32 & i5;
        if (i9 != 0) {
        }
        z2 = z;
        if ((i4 & 1572864) == 0) {
        }
        i10 = 128 & i5;
        if (i10 == 0) {
        }
        if (((i6 | 100663296) & 38347923) == 38347922) {
        }
        colorProducer2 = null;
        if (i17 == 0) {
        }
        if (i7 == 0) {
        }
        if (i9 == 0) {
        }
        if (i10 == 0) {
        }
        validateMinMaxLines(i12, i2);
        selectionRegistrar = (SelectionRegistrar) composerImpl.consume(SelectionRegistrarKt.LocalSelectionRegistrar);
        if (selectionRegistrar == null) {
        }
        if (selectionController == null) {
        }
        boolean z7222 = z3;
        i13 = i12;
        composerImpl.startReplaceGroup(-1588564052);
        Modifier m330graphicsLayerAp8cVGQ$default222 = ColorKt.m330graphicsLayerAp8cVGQ$default(modifier, 0.0f, 0.0f, 0.0f, null, false, 131071);
        AnnotatedString annotatedString222 = new AnnotatedString(str, null, 6);
        FontFamily.Resolver resolver222 = (FontFamily.Resolver) composerImpl.consume(CompositionLocalsKt.LocalFontFamilyResolver);
        if (selectionController != null) {
        }
        composerImpl2.end(z4);
        EmptyMeasurePolicy emptyMeasurePolicy222 = EmptyMeasurePolicy.INSTANCE;
        i14 = composerImpl2.compoundKeyHash;
        Modifier materializeModifier222 = Actual_jvmKt.materializeModifier(composerImpl2, then);
        PersistentCompositionLocalMap currentCompositionLocalScope222 = composerImpl.currentCompositionLocalScope();
        ComposeUiNode.Companion.getClass();
        LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1222 = ComposeUiNode.Companion.Constructor;
        composerImpl.startReusableNode();
        if (composerImpl2.inserting) {
        }
        AnchoredGroupPath.m237setimpl(composerImpl2, emptyMeasurePolicy222, ComposeUiNode.Companion.SetMeasurePolicy);
        AnchoredGroupPath.m237setimpl(composerImpl2, currentCompositionLocalScope222, ComposeUiNode.Companion.SetResolvedCompositionLocals);
        AnchoredGroupPath.m237setimpl(composerImpl2, materializeModifier222, ComposeUiNode.Companion.SetModifier);
        ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1222 = ComposeUiNode.Companion.SetCompositeKeyHash;
        if (!composerImpl2.inserting) {
        }
        Scale$$ExternalSyntheticOutline0.m(i14, composerImpl2, i14, composeUiNode$Companion$SetModifier$1222);
        composerImpl2.end(true);
        i15 = i18;
        z5 = z6;
        i16 = i13;
        endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void ContextMenuArea(TextFieldSelectionManager textFieldSelectionManager, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-1985516685);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(textFieldSelectionManager) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(composableLambdaImpl) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Object rememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
            if (rememberedValue == neverEqualPolicy) {
                rememberedValue = new ContextMenuState();
                composerImpl.updateRememberedValue(rememberedValue);
            }
            ContextMenuState contextMenuState = (ContextMenuState) rememberedValue;
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (rememberedValue2 == neverEqualPolicy) {
                rememberedValue2 = new ContextMenu_androidKt$ContextMenuArea$1$1(contextMenuState, 0);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            MathKt.ContextMenuArea(contextMenuState, (Function0) rememberedValue2, new ScaffoldKt$Scaffold$1$1(textFieldSelectionManager, 26, contextMenuState), null, textFieldSelectionManager.getEnabled(), composableLambdaImpl, composerImpl, ((i2 << 12) & 458752) | 54, 8);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new CanvasKt$Canvas$1(textFieldSelectionManager, composableLambdaImpl, i, 4);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:205:0x04c3, code lost:
    
        if (r0 > ((r2 != null ? r2.longValue() : 0) + 5000)) goto L237;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x047c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x052e  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0540  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x058d  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x05c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0633 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0663  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0679 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x06b6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x06de  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x06e8  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x06fe A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0728  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0761  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0772 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0792  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x07a7  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x07b6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x07ec  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x07f4  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0802  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0820  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0834 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0873 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:312:0x08a7  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x08cb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:319:0x08ec  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x08f8  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x090c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0938  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0977  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0993 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0a01  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0a23  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x093a  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x08ee  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x08bd  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0804  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x07f6  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x07ee  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x07a9  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0794  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0763  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0737  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x06ea  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x06e0  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x059d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:391:0x057f  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x055e  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0432  */
    /* JADX WARN: Type inference failed for: r0v142, types: [androidx.compose.ui.Modifier] */
    /* JADX WARN: Type inference failed for: r0v150, types: [androidx.compose.ui.Modifier] */
    /* JADX WARN: Type inference failed for: r15v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v40 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void CoreTextField(final TextFieldValue textFieldValue, Function1 function1, Modifier modifier, final TextStyle textStyle, final ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0 viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0, final Function1 function12, final MutableInteractionSourceImpl mutableInteractionSourceImpl, Brush brush, boolean z, final int i, final int i2, final ImeOptions imeOptions, KeyboardActions keyboardActions, final boolean z2, final boolean z3, final Function3 function3, ComposerImpl composerImpl, int i3, int i4) {
        int i5;
        int i6;
        Object obj;
        FocusRequester focusRequester;
        AndroidLegacyPlatformTextInputServiceAdapter androidLegacyPlatformTextInputServiceAdapter;
        FocusOwner focusOwner;
        WindowInfo windowInfo;
        int i7;
        TextInputService textInputService;
        TextFieldScrollerPosition textFieldScrollerPosition;
        TextRange textRange;
        long j;
        EmptyList emptyList;
        int i8;
        AnnotatedString annotatedString;
        boolean z4;
        TransformedText transformedText;
        ComposerImpl composerImpl2;
        Density density;
        FontFamily.Resolver resolver;
        final Density density2;
        FocusOwner focusOwner2;
        ComposerImpl composerImpl3;
        LegacyTextFieldState legacyTextFieldState;
        boolean z5;
        TextInputSession textInputSession;
        LoaderManagerImpl loaderManagerImpl;
        TextRange textRange2;
        boolean areEqual;
        LegacyTextFieldState legacyTextFieldState2;
        boolean z6;
        TextFieldValue m547copy3r_uNRQ$default;
        Object rememberedValue;
        UndoManager undoManager;
        Object rememberedValue2;
        Object rememberedValue3;
        Object rememberedValue4;
        int i9;
        int i10;
        TextInputService textInputService2;
        int i11;
        TextInputService textInputService3;
        int i12;
        boolean z7;
        boolean changedInstance;
        Object rememberedValue5;
        int i13;
        final Modifier.Companion companion;
        int i14;
        final BringIntoViewRequesterImpl bringIntoViewRequesterImpl;
        int i15;
        FocusRequester focusRequester2;
        final FabPlacement fabPlacement;
        TextFieldSelectionManager textFieldSelectionManager;
        int i16;
        UndoManager undoManager2;
        NeverEqualPolicy neverEqualPolicy;
        LegacyTextFieldState legacyTextFieldState3;
        MutableInteractionSourceImpl mutableInteractionSourceImpl2;
        Modifier focusable;
        MutableState rememberUpdatedState;
        final LegacyTextFieldState legacyTextFieldState4;
        TextInputService textInputService4;
        TextFieldSelectionManager textFieldSelectionManager2;
        int i17;
        boolean changed;
        Object rememberedValue6;
        NeverEqualPolicy neverEqualPolicy2;
        Modifier modifier2;
        NeverEqualPolicy neverEqualPolicy3;
        MutableState mutableState;
        int i18;
        TextFieldSelectionManager textFieldSelectionManager3;
        TextInputService textInputService5;
        boolean changedInstance2;
        int i19;
        FabPlacement fabPlacement2;
        boolean changedInstance3;
        Object rememberedValue7;
        NeverEqualPolicy neverEqualPolicy4;
        final FabPlacement fabPlacement3;
        FocusRequester focusRequester3;
        int i20;
        NeverEqualPolicy neverEqualPolicy5;
        Modifier then;
        FabPlacement fabPlacement4;
        boolean changedInstance4;
        Object obj2;
        WindowInfo windowInfo2;
        boolean changedInstance5;
        final WindowInfo windowInfo3;
        int i21;
        final FabPlacement fabPlacement5;
        Modifier modifier3;
        NeverEqualPolicy neverEqualPolicy6;
        Object obj3;
        final FabPlacement fabPlacement6;
        int i22;
        TextFieldSelectionManager textFieldSelectionManager4;
        boolean z8;
        Object rememberedValue8;
        NeverEqualPolicy neverEqualPolicy7;
        final TextFieldSelectionManager textFieldSelectionManager5;
        int i23;
        LegacyTextFieldState legacyTextFieldState5;
        MutableState mutableState2;
        boolean z9;
        TextFieldSelectionManager textFieldSelectionManager6;
        Modifier.Companion companion2;
        boolean changedInstance6;
        int i24;
        Object obj4;
        int i25;
        int i26;
        Object rememberedValue9;
        int i27;
        ImeOptions imeOptions2;
        int i28;
        int i29;
        Object rememberedValue10;
        composerImpl.startRestartGroup(-958708118);
        if ((i3 & 6) == 0) {
            i5 = (composerImpl.changed(textFieldValue) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= composerImpl.changedInstance(function1) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= composerImpl.changed(modifier) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= composerImpl.changed(textStyle) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= composerImpl.changed(viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            i5 |= composerImpl.changedInstance(function12) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= composerImpl.changed(mutableInteractionSourceImpl) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i5 |= composerImpl.changed(brush) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i5 |= composerImpl.changed(z) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i5 |= composerImpl.changed(i) ? 536870912 : 268435456;
        }
        if ((i4 & 6) == 0) {
            i6 = i4 | (composerImpl.changed(i2) ? 4 : 2);
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= composerImpl.changed(imeOptions) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= composerImpl.changed(keyboardActions) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= composerImpl.changed(z2) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i6 |= composerImpl.changed(z3) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i6 |= composerImpl.changedInstance(function3) ? 131072 : 65536;
        }
        int i30 = i6;
        if ((i5 & 306783379) == 306783378 && (74899 & i30) == 74898 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            composerImpl.startDefaults();
            if ((i3 & 1) != 0 && !composerImpl.getDefaultsInvalid()) {
                composerImpl.skipToGroupEnd();
            }
            composerImpl.endDefaults();
            Object rememberedValue11 = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy8 = Composer$Companion.Empty;
            Object obj5 = rememberedValue11;
            if (rememberedValue11 == neverEqualPolicy8) {
                FocusRequester focusRequester4 = new FocusRequester();
                composerImpl.updateRememberedValue(focusRequester4);
                obj5 = focusRequester4;
            }
            FocusRequester focusRequester5 = (FocusRequester) obj5;
            Object rememberedValue12 = composerImpl.rememberedValue();
            Object obj6 = rememberedValue12;
            if (rememberedValue12 == neverEqualPolicy8) {
                LegacyPlatformTextInputServiceAdapter_androidKt$inputMethodManagerFactory$1 legacyPlatformTextInputServiceAdapter_androidKt$inputMethodManagerFactory$1 = LegacyPlatformTextInputServiceAdapter_androidKt.inputMethodManagerFactory;
                AndroidLegacyPlatformTextInputServiceAdapter androidLegacyPlatformTextInputServiceAdapter2 = new AndroidLegacyPlatformTextInputServiceAdapter();
                composerImpl.updateRememberedValue(androidLegacyPlatformTextInputServiceAdapter2);
                obj6 = androidLegacyPlatformTextInputServiceAdapter2;
            }
            AndroidLegacyPlatformTextInputServiceAdapter androidLegacyPlatformTextInputServiceAdapter3 = (AndroidLegacyPlatformTextInputServiceAdapter) obj6;
            Object rememberedValue13 = composerImpl.rememberedValue();
            Object obj7 = rememberedValue13;
            if (rememberedValue13 == neverEqualPolicy8) {
                TextInputService textInputService6 = new TextInputService(androidLegacyPlatformTextInputServiceAdapter3);
                composerImpl.updateRememberedValue(textInputService6);
                obj7 = textInputService6;
            }
            TextInputService textInputService7 = (TextInputService) obj7;
            Density density3 = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
            FontFamily.Resolver resolver2 = (FontFamily.Resolver) composerImpl.consume(CompositionLocalsKt.LocalFontFamilyResolver);
            long j2 = ((TextSelectionColors) composerImpl.consume(TextSelectionColorsKt.LocalTextSelectionColors)).backgroundColor;
            FocusOwner focusOwner3 = (FocusOwner) composerImpl.consume(CompositionLocalsKt.LocalFocusManager);
            WindowInfo windowInfo4 = (WindowInfo) composerImpl.consume(CompositionLocalsKt.LocalWindowInfo);
            SoftwareKeyboardController softwareKeyboardController = (SoftwareKeyboardController) composerImpl.consume(CompositionLocalsKt.LocalSoftwareKeyboardController);
            Orientation orientation = (i == 1 && !z && imeOptions.singleLine) ? Orientation.Horizontal : Orientation.Vertical;
            Object[] objArr = {orientation};
            LoaderManagerImpl loaderManagerImpl2 = TextFieldScrollerPosition.Saver;
            boolean changed2 = composerImpl.changed(orientation);
            Object rememberedValue14 = composerImpl.rememberedValue();
            if (changed2 || rememberedValue14 == neverEqualPolicy8) {
                Pending$keyMap$2 pending$keyMap$2 = new Pending$keyMap$2(11, orientation);
                composerImpl.updateRememberedValue(pending$keyMap$2);
                obj = pending$keyMap$2;
            } else {
                obj = rememberedValue14;
            }
            TextFieldScrollerPosition textFieldScrollerPosition2 = (TextFieldScrollerPosition) MathHelpersKt.rememberSaveable(objArr, loaderManagerImpl2, (Function0) obj, composerImpl, 0, 4);
            int i31 = i5 & 14;
            boolean z10 = (i31 == 4) | ((i5 & 57344) == 16384);
            Object rememberedValue15 = composerImpl.rememberedValue();
            TextRange textRange3 = textFieldValue.composition;
            AnnotatedString annotatedString2 = textFieldValue.annotatedString;
            if (z10 || rememberedValue15 == neverEqualPolicy8) {
                TransformedText filterWithValidation = filterWithValidation(viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0, annotatedString2);
                if (textRange3 != null) {
                    FabPlacement fabPlacement7 = filterWithValidation.offsetMapping;
                    int i32 = TextRange.$r8$clinit;
                    long j3 = textRange3.packedValue;
                    int i33 = (int) (j3 >> 32);
                    fabPlacement7.originalToTransformed(i33);
                    int i34 = (int) (j3 & 4294967295L);
                    fabPlacement7.originalToTransformed(i34);
                    int min = Math.min(i33, i34);
                    int max = Math.max(i33, i34);
                    AnnotatedString.Builder builder = new AnnotatedString.Builder(filterWithValidation.text);
                    builder.addStyle(new SpanStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, TextDecoration.Underline, (Shadow) null, 61439), min, max);
                    rememberedValue15 = new TransformedText(builder.toAnnotatedString(), fabPlacement7);
                } else {
                    rememberedValue15 = filterWithValidation;
                }
                composerImpl.updateRememberedValue(rememberedValue15);
            }
            TransformedText transformedText2 = (TransformedText) rememberedValue15;
            AnnotatedString annotatedString3 = transformedText2.text;
            RecomposeScopeImpl currentRecomposeScope$runtime_release = composerImpl.getCurrentRecomposeScope$runtime_release();
            if (currentRecomposeScope$runtime_release == null) {
                throw new IllegalStateException("no recompose scope found");
            }
            currentRecomposeScope$runtime_release.flags |= 1;
            boolean changed3 = composerImpl.changed(softwareKeyboardController);
            Object rememberedValue16 = composerImpl.rememberedValue();
            EmptyList emptyList2 = EmptyList.INSTANCE;
            if (changed3 || rememberedValue16 == neverEqualPolicy8) {
                focusRequester = focusRequester5;
                androidLegacyPlatformTextInputServiceAdapter = androidLegacyPlatformTextInputServiceAdapter3;
                focusOwner = focusOwner3;
                windowInfo = windowInfo4;
                i7 = i31;
                textInputService = textInputService7;
                textFieldScrollerPosition = textFieldScrollerPosition2;
                textRange = textRange3;
                j = j2;
                emptyList = emptyList2;
                i8 = i30;
                annotatedString = annotatedString3;
                z4 = z;
                transformedText = transformedText2;
                LegacyTextFieldState legacyTextFieldState6 = new LegacyTextFieldState(new TextDelegate(annotatedString3, textStyle, Integer.MAX_VALUE, 1, z, 1, density3, resolver2, emptyList), currentRecomposeScope$runtime_release, softwareKeyboardController);
                composerImpl2 = composerImpl;
                composerImpl2.updateRememberedValue(legacyTextFieldState6);
                rememberedValue16 = legacyTextFieldState6;
            } else {
                z4 = z;
                i7 = i31;
                annotatedString = annotatedString3;
                transformedText = transformedText2;
                i8 = i30;
                textFieldScrollerPosition = textFieldScrollerPosition2;
                textRange = textRange3;
                focusRequester = focusRequester5;
                androidLegacyPlatformTextInputServiceAdapter = androidLegacyPlatformTextInputServiceAdapter3;
                focusOwner = focusOwner3;
                windowInfo = windowInfo4;
                textInputService = textInputService7;
                j = j2;
                composerImpl2 = composerImpl;
                emptyList = emptyList2;
            }
            LegacyTextFieldState legacyTextFieldState7 = (LegacyTextFieldState) rememberedValue16;
            legacyTextFieldState7.onValueChangeOriginal = function1;
            legacyTextFieldState7.selectionBackgroundColor = j;
            KeyboardActionRunner keyboardActionRunner = legacyTextFieldState7.keyboardActionRunner;
            keyboardActionRunner.keyboardActions = keyboardActions;
            FocusOwner focusOwner4 = focusOwner;
            keyboardActionRunner.focusManager = focusOwner4;
            legacyTextFieldState7.untransformedText = annotatedString2;
            TextDelegate textDelegate = legacyTextFieldState7.textDelegate;
            AnnotatedString annotatedString4 = annotatedString;
            if (Intrinsics.areEqual(textDelegate.text, annotatedString4) && Intrinsics.areEqual(textDelegate.style, textStyle) && textDelegate.softWrap == z4 && WindowCompat.m608equalsimpl0$1(textDelegate.overflow, 1) && textDelegate.maxLines == Integer.MAX_VALUE && textDelegate.minLines == 1) {
                density = density3;
                if (Intrinsics.areEqual(textDelegate.density, density)) {
                    EmptyList emptyList3 = emptyList;
                    if (Intrinsics.areEqual(textDelegate.placeholders, emptyList3)) {
                        emptyList = emptyList3;
                        resolver = resolver2;
                        if (textDelegate.fontFamilyResolver == resolver) {
                            density2 = density;
                            focusOwner2 = focusOwner4;
                            composerImpl3 = composerImpl2;
                            legacyTextFieldState = legacyTextFieldState7;
                            z5 = true;
                            if (legacyTextFieldState.textDelegate != textDelegate) {
                                legacyTextFieldState.isLayoutResultStale = true;
                            }
                            legacyTextFieldState.textDelegate = textDelegate;
                            textInputSession = legacyTextFieldState.inputSession;
                            loaderManagerImpl = legacyTextFieldState.processor;
                            textRange2 = textRange;
                            boolean areEqual2 = Intrinsics.areEqual(textRange2, ((WavFormat) loaderManagerImpl.mLoaderViewModel).m635getCompositionMzsxiRA$ui_text_release());
                            areEqual = Intrinsics.areEqual(((TextFieldValue) loaderManagerImpl.mLifecycleOwner).annotatedString, annotatedString2);
                            long j4 = textFieldValue.selection;
                            if (areEqual) {
                                legacyTextFieldState2 = legacyTextFieldState;
                                if (TextRange.m520equalsimpl0(((TextFieldValue) loaderManagerImpl.mLifecycleOwner).selection, j4)) {
                                    z6 = false;
                                } else {
                                    ((WavFormat) loaderManagerImpl.mLoaderViewModel).setSelection$ui_text_release(TextRange.m524getMinimpl(j4), TextRange.m523getMaximpl(j4));
                                    z6 = true;
                                }
                                z5 = false;
                            } else {
                                loaderManagerImpl.mLoaderViewModel = new WavFormat(annotatedString2, j4);
                                legacyTextFieldState2 = legacyTextFieldState;
                                z6 = false;
                            }
                            if (textRange2 == null) {
                                WavFormat wavFormat = (WavFormat) loaderManagerImpl.mLoaderViewModel;
                                wavFormat.blockSize = -1;
                                wavFormat.bitsPerSample = -1;
                            } else {
                                long j5 = textRange2.packedValue;
                                if (!TextRange.m521getCollapsedimpl(j5)) {
                                    ((WavFormat) loaderManagerImpl.mLoaderViewModel).setComposition$ui_text_release(TextRange.m524getMinimpl(j5), TextRange.m523getMaximpl(j5));
                                }
                            }
                            if (z5 && (z6 || areEqual2)) {
                                m547copy3r_uNRQ$default = textFieldValue;
                            } else {
                                WavFormat wavFormat2 = (WavFormat) loaderManagerImpl.mLoaderViewModel;
                                wavFormat2.blockSize = -1;
                                wavFormat2.bitsPerSample = -1;
                                m547copy3r_uNRQ$default = TextFieldValue.m547copy3r_uNRQ$default(textFieldValue, null, 0L, 3);
                            }
                            TextFieldValue textFieldValue2 = (TextFieldValue) loaderManagerImpl.mLifecycleOwner;
                            loaderManagerImpl.mLifecycleOwner = m547copy3r_uNRQ$default;
                            if (textInputSession != null) {
                                textInputSession.updateState(textFieldValue2, m547copy3r_uNRQ$default);
                            }
                            rememberedValue = composerImpl.rememberedValue();
                            Object obj8 = rememberedValue;
                            if (rememberedValue == neverEqualPolicy8) {
                                UndoManager undoManager3 = new UndoManager();
                                composerImpl3.updateRememberedValue(undoManager3);
                                obj8 = undoManager3;
                            }
                            undoManager = (UndoManager) obj8;
                            long currentTimeMillis = System.currentTimeMillis();
                            if (!undoManager.forceNextSnapshot) {
                                Long l = undoManager.lastSnapshot;
                            }
                            undoManager.lastSnapshot = Long.valueOf(currentTimeMillis);
                            undoManager.makeSnapshot(textFieldValue);
                            rememberedValue2 = composerImpl.rememberedValue();
                            Object obj9 = rememberedValue2;
                            if (rememberedValue2 == neverEqualPolicy8) {
                                TextFieldSelectionManager textFieldSelectionManager7 = new TextFieldSelectionManager(undoManager);
                                composerImpl3.updateRememberedValue(textFieldSelectionManager7);
                                obj9 = textFieldSelectionManager7;
                            }
                            final TextFieldSelectionManager textFieldSelectionManager8 = (TextFieldSelectionManager) obj9;
                            FabPlacement fabPlacement8 = transformedText.offsetMapping;
                            textFieldSelectionManager8.offsetMapping = fabPlacement8;
                            final LegacyTextFieldState legacyTextFieldState8 = legacyTextFieldState2;
                            textFieldSelectionManager8.onValueChange = legacyTextFieldState8.onValueChange;
                            textFieldSelectionManager8.state = legacyTextFieldState8;
                            textFieldSelectionManager8.value$delegate.setValue(textFieldValue);
                            textFieldSelectionManager8.clipboardManager = (ClipboardManager) composerImpl3.consume(CompositionLocalsKt.LocalClipboardManager);
                            textFieldSelectionManager8.textToolbar = (TextToolbar) composerImpl3.consume(CompositionLocalsKt.LocalTextToolbar);
                            textFieldSelectionManager8.hapticFeedBack = (HapticFeedback) composerImpl3.consume(CompositionLocalsKt.LocalHapticFeedback);
                            FocusRequester focusRequester6 = focusRequester;
                            textFieldSelectionManager8.focusRequester = focusRequester6;
                            final boolean z11 = !z3;
                            textFieldSelectionManager8.editable$delegate.setValue(Boolean.valueOf(z11));
                            textFieldSelectionManager8.enabled$delegate.setValue(Boolean.valueOf(z2));
                            rememberedValue3 = composerImpl.rememberedValue();
                            Object obj10 = rememberedValue3;
                            if (rememberedValue3 == neverEqualPolicy8) {
                                obj10 = Transition$$ExternalSyntheticOutline0.m(AnchoredGroupPath.createCompositionCoroutineScope(composerImpl), composerImpl3);
                            }
                            final ContextScope contextScope = ((CompositionScopedCoroutineScopeCanceller) obj10).coroutineScope;
                            rememberedValue4 = composerImpl.rememberedValue();
                            Object obj11 = rememberedValue4;
                            if (rememberedValue4 == neverEqualPolicy8) {
                                BringIntoViewRequesterImpl bringIntoViewRequesterImpl2 = new BringIntoViewRequesterImpl();
                                composerImpl3.updateRememberedValue(bringIntoViewRequesterImpl2);
                                obj11 = bringIntoViewRequesterImpl2;
                            }
                            BringIntoViewRequesterImpl bringIntoViewRequesterImpl3 = (BringIntoViewRequesterImpl) obj11;
                            Modifier.Companion companion3 = Modifier.Companion.$$INSTANCE;
                            i9 = i8;
                            int i35 = i9 & 7168;
                            i10 = i9 & 57344;
                            textInputService2 = textInputService;
                            final TransformedText transformedText3 = transformedText;
                            int i36 = i7;
                            boolean changedInstance7 = composerImpl3.changedInstance(legacyTextFieldState8) | (i35 == 2048) | (i10 == 16384) | composerImpl3.changedInstance(textInputService2) | (i36 == 4);
                            i11 = (i9 & 112) ^ 48;
                            if (i11 <= 32 && composerImpl3.changed(imeOptions)) {
                                i12 = i10;
                                textInputService3 = textInputService2;
                                z7 = true;
                                changedInstance = changedInstance7 | z7 | composerImpl3.changedInstance(fabPlacement8) | composerImpl3.changedInstance(contextScope) | composerImpl3.changedInstance(bringIntoViewRequesterImpl3) | composerImpl3.changedInstance(textFieldSelectionManager8);
                                rememberedValue5 = composerImpl.rememberedValue();
                                if (!changedInstance || rememberedValue5 == neverEqualPolicy8) {
                                    i13 = i35;
                                    companion = companion3;
                                    i14 = i12;
                                    bringIntoViewRequesterImpl = bringIntoViewRequesterImpl3;
                                    i15 = i9;
                                    focusRequester2 = focusRequester6;
                                    final TextInputService textInputService8 = textInputService3;
                                    fabPlacement = fabPlacement8;
                                    textFieldSelectionManager = textFieldSelectionManager8;
                                    i16 = i11;
                                    undoManager2 = undoManager;
                                    neverEqualPolicy = neverEqualPolicy8;
                                    legacyTextFieldState3 = legacyTextFieldState8;
                                    mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
                                    Function1 function13 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$focusModifier$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj12) {
                                            TextLayoutResultProxy layoutResult;
                                            FocusStateImpl focusStateImpl = (FocusStateImpl) obj12;
                                            LegacyTextFieldState legacyTextFieldState9 = LegacyTextFieldState.this;
                                            if (legacyTextFieldState9.getHasFocus() != focusStateImpl.isFocused()) {
                                                legacyTextFieldState9.hasFocus$delegate.setValue(Boolean.valueOf(focusStateImpl.isFocused()));
                                                boolean hasFocus = legacyTextFieldState9.getHasFocus();
                                                FabPlacement fabPlacement9 = fabPlacement;
                                                TextFieldValue textFieldValue3 = textFieldValue;
                                                if (hasFocus && z2 && !z3) {
                                                    BasicTextKt.access$startInputSession(textInputService8, legacyTextFieldState9, textFieldValue3, imeOptions, fabPlacement9);
                                                } else {
                                                    BasicTextKt.access$endInputSession(legacyTextFieldState9);
                                                }
                                                if (focusStateImpl.isFocused() && (layoutResult = legacyTextFieldState9.getLayoutResult()) != null) {
                                                    JobKt.launch$default(contextScope, null, null, new CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1(bringIntoViewRequesterImpl, textFieldValue3, legacyTextFieldState9, layoutResult, fabPlacement9, null), 3);
                                                }
                                                if (!focusStateImpl.isFocused()) {
                                                    textFieldSelectionManager8.m184deselect_kEHs6E$foundation_release(null);
                                                }
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    };
                                    composerImpl3.updateRememberedValue(function13);
                                    rememberedValue5 = function13;
                                } else {
                                    legacyTextFieldState3 = legacyTextFieldState8;
                                    fabPlacement = fabPlacement8;
                                    textFieldSelectionManager = textFieldSelectionManager8;
                                    undoManager2 = undoManager;
                                    neverEqualPolicy = neverEqualPolicy8;
                                    i16 = i11;
                                    i13 = i35;
                                    i15 = i9;
                                    companion = companion3;
                                    i14 = i12;
                                    focusRequester2 = focusRequester6;
                                    mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
                                    bringIntoViewRequesterImpl = bringIntoViewRequesterImpl3;
                                }
                                focusable = FocusableKt.focusable(FocusTraversalKt.onFocusChanged(FocusTraversalKt.focusRequester(companion, focusRequester2), (Function1) rememberedValue5), z2, mutableInteractionSourceImpl2);
                                rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(Boolean.valueOf((z2 || z3) ? false : true), composerImpl3);
                                Unit unit = Unit.INSTANCE;
                                legacyTextFieldState4 = legacyTextFieldState3;
                                textInputService4 = textInputService3;
                                textFieldSelectionManager2 = textFieldSelectionManager;
                                i17 = i16;
                                changed = composerImpl3.changed(rememberUpdatedState) | composerImpl3.changedInstance(legacyTextFieldState4) | composerImpl3.changedInstance(textInputService4) | composerImpl3.changedInstance(textFieldSelectionManager2) | ((i17 <= 32 && composerImpl3.changed(imeOptions)) || (i15 & 48) == 32);
                                rememberedValue6 = composerImpl.rememberedValue();
                                neverEqualPolicy2 = neverEqualPolicy;
                                if (!changed || rememberedValue6 == neverEqualPolicy2) {
                                    modifier2 = focusable;
                                    neverEqualPolicy3 = neverEqualPolicy2;
                                    mutableState = rememberUpdatedState;
                                    i18 = i17;
                                    textFieldSelectionManager3 = textFieldSelectionManager2;
                                    textInputService5 = textInputService4;
                                    CoreTextFieldKt$CoreTextField$2$1 coreTextFieldKt$CoreTextField$2$1 = new CoreTextFieldKt$CoreTextField$2$1(legacyTextFieldState4, rememberUpdatedState, textInputService4, textFieldSelectionManager2, imeOptions, null);
                                    composerImpl3.updateRememberedValue(coreTextFieldKt$CoreTextField$2$1);
                                    rememberedValue6 = coreTextFieldKt$CoreTextField$2$1;
                                } else {
                                    neverEqualPolicy3 = neverEqualPolicy2;
                                    i18 = i17;
                                    textInputService5 = textInputService4;
                                    mutableState = rememberUpdatedState;
                                    modifier2 = focusable;
                                    textFieldSelectionManager3 = textFieldSelectionManager2;
                                }
                                AnchoredGroupPath.LaunchedEffect(composerImpl3, unit, (Function2) rememberedValue6);
                                changedInstance2 = composerImpl3.changedInstance(legacyTextFieldState4);
                                Object rememberedValue17 = composerImpl.rememberedValue();
                                Object obj12 = rememberedValue17;
                                if (!changedInstance2 || rememberedValue17 == neverEqualPolicy3) {
                                    LegacyTextFieldState$onValueChange$1 legacyTextFieldState$onValueChange$1 = new LegacyTextFieldState$onValueChange$1(legacyTextFieldState4, 2);
                                    composerImpl3.updateRememberedValue(legacyTextFieldState$onValueChange$1);
                                    obj12 = legacyTextFieldState$onValueChange$1;
                                }
                                Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(companion, 8675309, new SelectionGesturesKt$updateSelectionTouchMode$1((Function1) obj12, null));
                                int i37 = i14;
                                i19 = i13;
                                fabPlacement2 = fabPlacement;
                                changedInstance3 = composerImpl3.changedInstance(legacyTextFieldState4) | (i37 != 16384) | (i19 != 2048) | composerImpl3.changedInstance(fabPlacement2) | composerImpl3.changedInstance(textFieldSelectionManager3);
                                rememberedValue7 = composerImpl.rememberedValue();
                                if (!changedInstance3 || rememberedValue7 == neverEqualPolicy3) {
                                    final FocusRequester focusRequester7 = focusRequester2;
                                    neverEqualPolicy4 = neverEqualPolicy3;
                                    fabPlacement3 = fabPlacement2;
                                    final TextFieldSelectionManager textFieldSelectionManager9 = textFieldSelectionManager3;
                                    focusRequester3 = focusRequester2;
                                    i20 = i19;
                                    Function1 function14 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$pointerModifier$2$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj13) {
                                            SoftwareKeyboardController softwareKeyboardController2;
                                            long j6 = ((Offset) obj13).packedValue;
                                            LegacyTextFieldState legacyTextFieldState9 = LegacyTextFieldState.this;
                                            if (!legacyTextFieldState9.getHasFocus()) {
                                                focusRequester7.focus$ui_release();
                                            } else if (!z3 && (softwareKeyboardController2 = legacyTextFieldState9.keyboardController) != null) {
                                                ((DelegatingSoftwareKeyboardController) softwareKeyboardController2).show();
                                            }
                                            if (legacyTextFieldState9.getHasFocus() && z2) {
                                                if (legacyTextFieldState9.getHandleState() != HandleState.Selection) {
                                                    TextLayoutResultProxy layoutResult = legacyTextFieldState9.getLayoutResult();
                                                    if (layoutResult != null) {
                                                        int m143getOffsetForPosition3MmeM6k = layoutResult.m143getOffsetForPosition3MmeM6k(j6, true);
                                                        fabPlacement3.transformedToOriginal(m143getOffsetForPosition3MmeM6k);
                                                        legacyTextFieldState9.onValueChange.invoke(TextFieldValue.m547copy3r_uNRQ$default((TextFieldValue) legacyTextFieldState9.processor.mLifecycleOwner, null, TextRangeKt.TextRange(m143getOffsetForPosition3MmeM6k, m143getOffsetForPosition3MmeM6k), 5));
                                                        if (legacyTextFieldState9.textDelegate.text.text.length() > 0) {
                                                            legacyTextFieldState9.handleState$delegate.setValue(HandleState.Cursor);
                                                        }
                                                    }
                                                } else {
                                                    textFieldSelectionManager9.m184deselect_kEHs6E$foundation_release(new Offset(j6));
                                                }
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    };
                                    composerImpl3.updateRememberedValue(function14);
                                    rememberedValue7 = function14;
                                } else {
                                    fabPlacement3 = fabPlacement2;
                                    neverEqualPolicy4 = neverEqualPolicy3;
                                    focusRequester3 = focusRequester2;
                                    i20 = i19;
                                }
                                Function1 function15 = (Function1) rememberedValue7;
                                if (z2) {
                                    neverEqualPolicy5 = neverEqualPolicy4;
                                } else {
                                    neverEqualPolicy5 = neverEqualPolicy4;
                                    pointerInput = Actual_jvmKt.composed(pointerInput, new IndicationKt$indication$2(function15, 4, mutableInteractionSourceImpl));
                                }
                                DrawResult drawResult = textFieldSelectionManager3.mouseSelectionObserver;
                                TextFieldSelectionManager$cursorDragObserver$1 textFieldSelectionManager$cursorDragObserver$1 = textFieldSelectionManager3.touchSelectionObserver;
                                then = pointerInput.then(new SuspendPointerInputElement(drawResult, textFieldSelectionManager$cursorDragObserver$1, new SelectionGesturesKt$selectionGestureInput$1(drawResult, textFieldSelectionManager$cursorDragObserver$1, null), 4)).then(new PointerHoverIconModifierElement(false));
                                fabPlacement4 = fabPlacement3;
                                changedInstance4 = composerImpl3.changedInstance(legacyTextFieldState4) | (i36 != 4) | composerImpl3.changedInstance(fabPlacement4);
                                Object rememberedValue18 = composerImpl.rememberedValue();
                                if (!changedInstance4 || rememberedValue18 == neverEqualPolicy5) {
                                    AppBarKt$settleAppBar$2 appBarKt$settleAppBar$2 = new AppBarKt$settleAppBar$2(legacyTextFieldState4, textFieldValue, fabPlacement4, 11);
                                    composerImpl3.updateRememberedValue(appBarKt$settleAppBar$2);
                                    obj2 = appBarKt$settleAppBar$2;
                                } else {
                                    obj2 = rememberedValue18;
                                }
                                final Modifier drawBehind = ClipKt.drawBehind(companion, (Function1) obj2);
                                windowInfo2 = windowInfo;
                                changedInstance5 = composerImpl3.changedInstance(legacyTextFieldState4) | (i20 != 2048) | composerImpl3.changed(windowInfo2) | composerImpl3.changedInstance(textFieldSelectionManager3) | (i36 != 4) | composerImpl3.changedInstance(fabPlacement4);
                                Object rememberedValue19 = composerImpl.rememberedValue();
                                if (!changedInstance5 || rememberedValue19 == neverEqualPolicy5) {
                                    windowInfo3 = windowInfo2;
                                    i21 = i36;
                                    fabPlacement5 = fabPlacement4;
                                    final TextFieldSelectionManager textFieldSelectionManager10 = textFieldSelectionManager3;
                                    modifier3 = then;
                                    neverEqualPolicy6 = neverEqualPolicy5;
                                    Function1 function16 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$onPositionedModifier$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj13) {
                                            TextInputSession textInputSession2;
                                            LayoutCoordinates layoutCoordinates;
                                            LayoutCoordinates layoutCoordinates2;
                                            LayoutCoordinates layoutCoordinates3 = (LayoutCoordinates) obj13;
                                            LegacyTextFieldState legacyTextFieldState9 = LegacyTextFieldState.this;
                                            legacyTextFieldState9._layoutCoordinates = layoutCoordinates3;
                                            TextLayoutResultProxy layoutResult = legacyTextFieldState9.getLayoutResult();
                                            if (layoutResult != null) {
                                                layoutResult.innerTextFieldCoordinates = layoutCoordinates3;
                                            }
                                            if (z2) {
                                                HandleState handleState = legacyTextFieldState9.getHandleState();
                                                HandleState handleState2 = HandleState.Selection;
                                                TextFieldValue textFieldValue3 = textFieldValue;
                                                TextFieldSelectionManager textFieldSelectionManager11 = textFieldSelectionManager10;
                                                ParcelableSnapshotMutableState parcelableSnapshotMutableState = legacyTextFieldState9.showCursorHandle$delegate;
                                                if (handleState == handleState2) {
                                                    if (((Boolean) legacyTextFieldState9.showFloatingToolbar$delegate.getValue()).booleanValue() && ((WindowInfoImpl) windowInfo3).isWindowFocused()) {
                                                        textFieldSelectionManager11.showSelectionToolbar$foundation_release();
                                                    } else {
                                                        textFieldSelectionManager11.hideSelectionToolbar$foundation_release();
                                                    }
                                                    legacyTextFieldState9.showSelectionHandleStart$delegate.setValue(Boolean.valueOf(SimpleLayoutKt.isSelectionHandleInVisibleBound(textFieldSelectionManager11, true)));
                                                    legacyTextFieldState9.showSelectionHandleEnd$delegate.setValue(Boolean.valueOf(SimpleLayoutKt.isSelectionHandleInVisibleBound(textFieldSelectionManager11, false)));
                                                    parcelableSnapshotMutableState.setValue(Boolean.valueOf(TextRange.m521getCollapsedimpl(textFieldValue3.selection)));
                                                } else if (legacyTextFieldState9.getHandleState() == HandleState.Cursor) {
                                                    parcelableSnapshotMutableState.setValue(Boolean.valueOf(SimpleLayoutKt.isSelectionHandleInVisibleBound(textFieldSelectionManager11, true)));
                                                }
                                                FabPlacement fabPlacement9 = fabPlacement5;
                                                BasicTextKt.notifyFocusedRect(legacyTextFieldState9, textFieldValue3, fabPlacement9);
                                                TextLayoutResultProxy layoutResult2 = legacyTextFieldState9.getLayoutResult();
                                                if (layoutResult2 != null && (textInputSession2 = legacyTextFieldState9.inputSession) != null && legacyTextFieldState9.getHasFocus() && (layoutCoordinates = layoutResult2.innerTextFieldCoordinates) != null && layoutCoordinates.isAttached() && (layoutCoordinates2 = layoutResult2.decorationBoxCoordinates) != null) {
                                                    Recomposer$effectJob$1$1 recomposer$effectJob$1$1 = new Recomposer$effectJob$1$1(16, layoutCoordinates);
                                                    Rect visibleBounds = SimpleLayoutKt.visibleBounds(layoutCoordinates);
                                                    Rect localBoundingBoxOf = layoutCoordinates.localBoundingBoxOf(layoutCoordinates2, false);
                                                    if (Intrinsics.areEqual((TextInputSession) textInputSession2.textInputService._currentInputSession.get(), textInputSession2)) {
                                                        textInputSession2.platformTextInputService.updateTextLayoutResult(textFieldValue3, fabPlacement9, layoutResult2.value, recomposer$effectJob$1$1, visibleBounds, localBoundingBoxOf);
                                                    }
                                                }
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    };
                                    composerImpl3.updateRememberedValue(function16);
                                    obj3 = function16;
                                } else {
                                    windowInfo3 = windowInfo2;
                                    i21 = i36;
                                    fabPlacement5 = fabPlacement4;
                                    modifier3 = then;
                                    neverEqualPolicy6 = neverEqualPolicy5;
                                    obj3 = rememberedValue19;
                                }
                                final Modifier onGloballyPositioned = LayoutIdKt.onGloballyPositioned(companion, (Function1) obj3);
                                boolean changedInstance8 = composerImpl3.changedInstance(transformedText3) | (i21 != 4) | (i20 != 2048) | composerImpl3.changed(false);
                                fabPlacement6 = fabPlacement5;
                                boolean changedInstance9 = changedInstance8 | (i37 != 16384) | composerImpl3.changedInstance(legacyTextFieldState4) | composerImpl3.changedInstance(fabPlacement6) | composerImpl3.changedInstance(textFieldSelectionManager3);
                                i22 = i18;
                                textFieldSelectionManager4 = textFieldSelectionManager3;
                                z8 = changedInstance9 | ((i22 <= 32 && composerImpl3.changed(imeOptions)) || (i15 & 48) == 32);
                                rememberedValue8 = composerImpl.rememberedValue();
                                if (!z8 || rememberedValue8 == neverEqualPolicy6) {
                                    neverEqualPolicy7 = neverEqualPolicy6;
                                    textFieldSelectionManager5 = textFieldSelectionManager4;
                                    i23 = i22;
                                    legacyTextFieldState5 = legacyTextFieldState4;
                                    mutableState2 = mutableState;
                                    final FocusRequester focusRequester8 = focusRequester3;
                                    Function1 function17 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1$1

                                        /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1$1$6, reason: invalid class name */
                                        public final class AnonymousClass6 extends Lambda implements Function0 {
                                            public final /* synthetic */ Object $focusRequester;
                                            public final /* synthetic */ int $r8$classId = 0;
                                            public final /* synthetic */ boolean $readOnly;
                                            public final /* synthetic */ Object $state;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            public AnonymousClass6(LegacyTextFieldState legacyTextFieldState, FocusRequester focusRequester, boolean z) {
                                                super(0);
                                                this.$state = legacyTextFieldState;
                                                this.$focusRequester = focusRequester;
                                                this.$readOnly = z;
                                            }

                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                SoftwareKeyboardController softwareKeyboardController;
                                                switch (this.$r8$classId) {
                                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                        LegacyTextFieldState legacyTextFieldState = (LegacyTextFieldState) this.$state;
                                                        if (!legacyTextFieldState.getHasFocus()) {
                                                            ((FocusRequester) this.$focusRequester).focus$ui_release();
                                                        } else if (!this.$readOnly && (softwareKeyboardController = legacyTextFieldState.keyboardController) != null) {
                                                            ((DelegatingSoftwareKeyboardController) softwareKeyboardController).show();
                                                        }
                                                        return Boolean.TRUE;
                                                    default:
                                                        if (this.$readOnly) {
                                                            SavedStateRegistry savedStateRegistry = (SavedStateRegistry) this.$state;
                                                            savedStateRegistry.getClass();
                                                            String key = (String) this.$focusRequester;
                                                            Intrinsics.checkNotNullParameter(key, "key");
                                                            savedStateRegistry.components.remove(key);
                                                        }
                                                        return Unit.INSTANCE;
                                                }
                                            }

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            public AnonymousClass6(boolean z, SavedStateRegistry savedStateRegistry, String str) {
                                                super(0);
                                                this.$readOnly = z;
                                                this.$state = savedStateRegistry;
                                                this.$focusRequester = str;
                                            }
                                        }

                                        /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1$1$7, reason: invalid class name */
                                        public final class AnonymousClass7 extends Lambda implements Function0 {
                                            public final /* synthetic */ TextFieldSelectionManager $manager;
                                            public final /* synthetic */ int $r8$classId;

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            public /* synthetic */ AnonymousClass7(TextFieldSelectionManager textFieldSelectionManager, int i) {
                                                super(0);
                                                this.$r8$classId = i;
                                                this.$manager = textFieldSelectionManager;
                                            }

                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                switch (this.$r8$classId) {
                                                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                        this.$manager.enterSelectionMode$foundation_release(true);
                                                        break;
                                                    case 1:
                                                        this.$manager.paste$foundation_release();
                                                        break;
                                                    case 2:
                                                        this.$manager.copy$foundation_release(true);
                                                        break;
                                                    case 3:
                                                        this.$manager.cut$foundation_release();
                                                        break;
                                                    case 4:
                                                        TextFieldSelectionManager textFieldSelectionManager = this.$manager;
                                                        textFieldSelectionManager.copy$foundation_release(true);
                                                        textFieldSelectionManager.hideSelectionToolbar$foundation_release();
                                                        break;
                                                    case OffsetKt.Right /* 5 */:
                                                        TextFieldSelectionManager textFieldSelectionManager2 = this.$manager;
                                                        textFieldSelectionManager2.cut$foundation_release();
                                                        textFieldSelectionManager2.hideSelectionToolbar$foundation_release();
                                                        break;
                                                    case OffsetKt.End /* 6 */:
                                                        TextFieldSelectionManager textFieldSelectionManager3 = this.$manager;
                                                        textFieldSelectionManager3.paste$foundation_release();
                                                        textFieldSelectionManager3.hideSelectionToolbar$foundation_release();
                                                        break;
                                                    default:
                                                        this.$manager.selectAll$foundation_release();
                                                        break;
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        }

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj13) {
                                            String str;
                                            LegacyTextFieldState legacyTextFieldState9;
                                            boolean z12;
                                            int i38 = 3;
                                            SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj13;
                                            TransformedText transformedText4 = TransformedText.this;
                                            KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
                                            SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.EditableText;
                                            KProperty[] kPropertyArr2 = SemanticsPropertiesKt.$$delegatedProperties;
                                            KProperty kProperty = kPropertyArr2[16];
                                            semanticsPropertyKey.setValue(semanticsConfiguration, transformedText4.text);
                                            TextFieldValue textFieldValue3 = textFieldValue;
                                            SemanticsPropertyKey semanticsPropertyKey2 = SemanticsProperties.TextSelectionRange;
                                            KProperty kProperty2 = kPropertyArr2[17];
                                            long j6 = textFieldValue3.selection;
                                            semanticsPropertyKey2.setValue(semanticsConfiguration, new TextRange(j6));
                                            Unit unit2 = Unit.INSTANCE;
                                            boolean z13 = z2;
                                            if (!z13) {
                                                semanticsConfiguration.set(SemanticsProperties.Disabled, unit2);
                                            }
                                            boolean z14 = z3;
                                            boolean z15 = z13 && !z14;
                                            SemanticsPropertyKey semanticsPropertyKey3 = SemanticsProperties.IsEditable;
                                            KProperty kProperty3 = kPropertyArr2[23];
                                            semanticsPropertyKey3.setValue(semanticsConfiguration, Boolean.valueOf(z15));
                                            LegacyTextFieldState legacyTextFieldState10 = legacyTextFieldState4;
                                            semanticsConfiguration.set(SemanticsActions.GetTextLayoutResult, new AccessibilityAction(null, new LegacyTextFieldState$onValueChange$1(legacyTextFieldState10, i38)));
                                            if (z15) {
                                                semanticsConfiguration.set(SemanticsActions.SetText, new AccessibilityAction(null, new LegacyTextFieldState$onValueChange$1(legacyTextFieldState10, semanticsConfiguration)));
                                                str = null;
                                                legacyTextFieldState9 = legacyTextFieldState10;
                                                z12 = z14;
                                                semanticsConfiguration.set(SemanticsActions.InsertTextAtCursor, new AccessibilityAction(null, new SheetState$Companion$Saver$2(z3, z2, legacyTextFieldState10, semanticsConfiguration, textFieldValue3)));
                                            } else {
                                                str = null;
                                                legacyTextFieldState9 = legacyTextFieldState10;
                                                z12 = z14;
                                            }
                                            FabPlacement fabPlacement9 = fabPlacement6;
                                            TextFieldSelectionManager textFieldSelectionManager11 = textFieldSelectionManager5;
                                            semanticsConfiguration.set(SemanticsActions.SetSelection, new AccessibilityAction(str, new ContextMenuScope$item$1(fabPlacement9, z2, textFieldValue3, textFieldSelectionManager11, legacyTextFieldState9)));
                                            ImeOptions imeOptions3 = imeOptions;
                                            int i39 = imeOptions3.imeAction;
                                            LegacyTextFieldState legacyTextFieldState11 = legacyTextFieldState9;
                                            Recomposer$performRecompose$1$1 recomposer$performRecompose$1$1 = new Recomposer$performRecompose$1$1(legacyTextFieldState11, 6, imeOptions3);
                                            semanticsConfiguration.set(SemanticsProperties.ImeAction, new ImeAction(i39));
                                            semanticsConfiguration.set(SemanticsActions.OnImeAction, new AccessibilityAction(str, recomposer$performRecompose$1$1));
                                            semanticsConfiguration.set(SemanticsActions.OnClick, new AccessibilityAction(str, new AnonymousClass6(legacyTextFieldState11, focusRequester8, z12)));
                                            semanticsConfiguration.set(SemanticsActions.OnLongClick, new AccessibilityAction(str, new AnonymousClass7(textFieldSelectionManager11, 0)));
                                            if (!TextRange.m521getCollapsedimpl(j6)) {
                                                semanticsConfiguration.set(SemanticsActions.CopyText, new AccessibilityAction(str, new AnonymousClass7(textFieldSelectionManager11, 2)));
                                                if (z13 && !z12) {
                                                    semanticsConfiguration.set(SemanticsActions.CutText, new AccessibilityAction(str, new AnonymousClass7(textFieldSelectionManager11, 3)));
                                                }
                                            }
                                            if (z13 && !z12) {
                                                semanticsConfiguration.set(SemanticsActions.PasteText, new AccessibilityAction(str, new AnonymousClass7(textFieldSelectionManager11, 1)));
                                            }
                                            return unit2;
                                        }
                                    };
                                    composerImpl3.updateRememberedValue(function17);
                                    rememberedValue8 = function17;
                                } else {
                                    textFieldSelectionManager5 = textFieldSelectionManager4;
                                    i23 = i22;
                                    neverEqualPolicy7 = neverEqualPolicy6;
                                    mutableState2 = mutableState;
                                    legacyTextFieldState5 = legacyTextFieldState4;
                                }
                                Modifier semantics = SemanticsModifierKt.semantics(companion, true, (Function1) rememberedValue8);
                                NeverEqualPolicy neverEqualPolicy9 = neverEqualPolicy7;
                                z9 = !z2 && !z3 && ((WindowInfoImpl) windowInfo3).isWindowFocused() && TextRange.m521getCollapsedimpl(((TextRange) legacyTextFieldState5.selectionPreviewHighlightRange$delegate.getValue()).packedValue) && TextRange.m521getCollapsedimpl(((TextRange) legacyTextFieldState5.deletionPreviewHighlightRange$delegate.getValue()).packedValue);
                                float f = TextFieldCursorKt.DefaultCursorThickness;
                                if (z9) {
                                    textFieldSelectionManager6 = textFieldSelectionManager5;
                                    companion2 = companion;
                                } else {
                                    textFieldSelectionManager6 = textFieldSelectionManager5;
                                    companion2 = Actual_jvmKt.composed(companion, new TextFieldCursorKt$cursor$1(brush, legacyTextFieldState5, textFieldValue, fabPlacement6, 0));
                                }
                                changedInstance6 = composerImpl3.changedInstance(textFieldSelectionManager6);
                                Object rememberedValue20 = composerImpl.rememberedValue();
                                if (!changedInstance6 || rememberedValue20 == neverEqualPolicy9) {
                                    i24 = 0;
                                    CoreTextFieldKt$CoreTextField$3$1 coreTextFieldKt$CoreTextField$3$1 = new CoreTextFieldKt$CoreTextField$3$1(textFieldSelectionManager6, i24);
                                    composerImpl3.updateRememberedValue(coreTextFieldKt$CoreTextField$3$1);
                                    obj4 = coreTextFieldKt$CoreTextField$3$1;
                                } else {
                                    i24 = 0;
                                    obj4 = rememberedValue20;
                                }
                                AnchoredGroupPath.DisposableEffect(textFieldSelectionManager6, (Function1) obj4, composerImpl3);
                                TextInputService textInputService9 = textInputService5;
                                int i38 = (composerImpl3.changedInstance(legacyTextFieldState5) ? 1 : 0) | (composerImpl3.changedInstance(textInputService9) ? 1 : 0) | (i21 != 4 ? 1 : i24);
                                i25 = i23;
                                i26 = i38 | (((i25 > 32 || !composerImpl3.changed(imeOptions)) && (i15 & 48) != 32) ? i24 : 1);
                                rememberedValue9 = composerImpl.rememberedValue();
                                if (i26 == 0 || rememberedValue9 == neverEqualPolicy9) {
                                    i27 = i25;
                                    imeOptions2 = imeOptions;
                                    i28 = i24;
                                    Animatable$runAnimation$2.AnonymousClass1 anonymousClass1 = new Animatable$runAnimation$2.AnonymousClass1(legacyTextFieldState5, textInputService9, textFieldValue, imeOptions, 3);
                                    composerImpl3.updateRememberedValue(anonymousClass1);
                                    rememberedValue9 = anonymousClass1;
                                } else {
                                    i28 = i24;
                                    i27 = i25;
                                    imeOptions2 = imeOptions;
                                }
                                AnchoredGroupPath.DisposableEffect(imeOptions2, (Function1) rememberedValue9, composerImpl3);
                                final ?? r5 = i != 1 ? 1 : i28;
                                final int i39 = imeOptions2.imeAction;
                                final LegacyTextFieldState$onValueChange$1 legacyTextFieldState$onValueChange$12 = legacyTextFieldState5.onValueChange;
                                final LegacyTextFieldState legacyTextFieldState9 = legacyTextFieldState5;
                                final TextFieldSelectionManager textFieldSelectionManager11 = textFieldSelectionManager6;
                                final TextFieldSelectionManager textFieldSelectionManager12 = textFieldSelectionManager6;
                                final UndoManager undoManager4 = undoManager2;
                                Modifier composed = Actual_jvmKt.composed(companion, new Function3() { // from class: androidx.compose.foundation.text.TextFieldKeyInputKt$textFieldKeyInput$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj13, Object obj14, Object obj15) {
                                        ComposerImpl composerImpl4 = (ComposerImpl) obj14;
                                        ((Number) obj15).intValue();
                                        composerImpl4.startReplaceGroup(851809892);
                                        Object rememberedValue21 = composerImpl4.rememberedValue();
                                        NeverEqualPolicy neverEqualPolicy10 = Composer$Companion.Empty;
                                        if (rememberedValue21 == neverEqualPolicy10) {
                                            rememberedValue21 = new TextPreparedSelectionState();
                                            composerImpl4.updateRememberedValue(rememberedValue21);
                                        }
                                        TextPreparedSelectionState textPreparedSelectionState = (TextPreparedSelectionState) rememberedValue21;
                                        Object rememberedValue22 = composerImpl4.rememberedValue();
                                        if (rememberedValue22 == neverEqualPolicy10) {
                                            rememberedValue22 = new DeadKeyCombiner();
                                            composerImpl4.updateRememberedValue(rememberedValue22);
                                        }
                                        LegacyTextFieldState legacyTextFieldState10 = LegacyTextFieldState.this;
                                        TextFieldSelectionManager textFieldSelectionManager13 = textFieldSelectionManager11;
                                        TextFieldValue textFieldValue3 = textFieldValue;
                                        FabPlacement fabPlacement9 = fabPlacement6;
                                        UndoManager undoManager5 = undoManager4;
                                        TextFieldKeyInput textFieldKeyInput = new TextFieldKeyInput(legacyTextFieldState10, textFieldSelectionManager13, textFieldValue3, z11, r5, textPreparedSelectionState, fabPlacement9, undoManager5, (DeadKeyCombiner) rememberedValue22, legacyTextFieldState$onValueChange$12, i39);
                                        Modifier.Companion companion4 = Modifier.Companion.$$INSTANCE;
                                        boolean changedInstance10 = composerImpl4.changedInstance(textFieldKeyInput);
                                        Object rememberedValue23 = composerImpl4.rememberedValue();
                                        if (changedInstance10 || rememberedValue23 == neverEqualPolicy10) {
                                            rememberedValue23 = new DSPHomeViewKt$GainCard$1$2$1(1, textFieldKeyInput, TextFieldKeyInput.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0, 1);
                                            composerImpl4.updateRememberedValue(rememberedValue23);
                                        }
                                        Modifier onKeyEvent = KeyEventType.onKeyEvent(companion4, (Function1) ((FunctionReferenceImpl) rememberedValue23));
                                        composerImpl4.end(false);
                                        return onKeyEvent;
                                    }
                                });
                                boolean booleanValue = ((Boolean) mutableState2.getValue()).booleanValue();
                                AndroidLegacyPlatformTextInputServiceAdapter androidLegacyPlatformTextInputServiceAdapter4 = androidLegacyPlatformTextInputServiceAdapter;
                                i29 = (composerImpl3.changedInstance(legacyTextFieldState5) ? 1 : 0) | (((i27 > 32 || !composerImpl3.changed(imeOptions2)) && (i15 & 48) != 32) ? i28 : 1) | (composerImpl3.changedInstance(androidLegacyPlatformTextInputServiceAdapter4) ? 1 : 0);
                                rememberedValue10 = composerImpl.rememberedValue();
                                if (i29 == 0 || rememberedValue10 == neverEqualPolicy9) {
                                    AndroidDialog_androidKt$Dialog$2$1 androidDialog_androidKt$Dialog$2$1 = new AndroidDialog_androidKt$Dialog$2$1(legacyTextFieldState5, focusRequester3, imeOptions, androidLegacyPlatformTextInputServiceAdapter4, 2);
                                    composerImpl3.updateRememberedValue(androidDialog_androidKt$Dialog$2$1);
                                    rememberedValue10 = androidDialog_androidKt$Dialog$2$1;
                                }
                                Modifier then2 = KeyEventType.onPreviewKeyEvent(KeyEventType.onPreviewKeyEvent(HandwritingGesture_androidKt.legacyTextInputAdapter(modifier, androidLegacyPlatformTextInputServiceAdapter4, legacyTextFieldState5, textFieldSelectionManager12).then(StylusHandwritingKt.stylusHandwriting((Function0) rememberedValue10, booleanValue)).then(modifier2), new ScaffoldKt$Scaffold$1$1(focusOwner2, 21, legacyTextFieldState5)), new ScaffoldKt$Scaffold$1$1(legacyTextFieldState5, 20, textFieldSelectionManager12)).then(composed);
                                final TextFieldScrollerPosition textFieldScrollerPosition3 = textFieldScrollerPosition;
                                Modifier onGloballyPositioned2 = LayoutIdKt.onGloballyPositioned(Actual_jvmKt.composed(then2, new Function3() { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj13, Object obj14, Object obj15) {
                                        ComposerImpl composerImpl4 = (ComposerImpl) obj14;
                                        ((Number) obj15).intValue();
                                        composerImpl4.startReplaceGroup(805428266);
                                        boolean z12 = composerImpl4.consume(CompositionLocalsKt.LocalLayoutDirection) == LayoutDirection.Rtl;
                                        final TextFieldScrollerPosition textFieldScrollerPosition4 = TextFieldScrollerPosition.this;
                                        boolean z13 = ((Orientation) textFieldScrollerPosition4.orientation$delegate.getValue()) == Orientation.Vertical || !z12;
                                        boolean changed4 = composerImpl4.changed(textFieldScrollerPosition4);
                                        Object rememberedValue21 = composerImpl4.rememberedValue();
                                        Object obj16 = Composer$Companion.Empty;
                                        if (changed4 || rememberedValue21 == obj16) {
                                            rememberedValue21 = new Recomposer$effectJob$1$1(17, textFieldScrollerPosition4);
                                            composerImpl4.updateRememberedValue(rememberedValue21);
                                        }
                                        MutableState rememberUpdatedState2 = AnchoredGroupPath.rememberUpdatedState((Function1) rememberedValue21, composerImpl4);
                                        Object rememberedValue22 = composerImpl4.rememberedValue();
                                        if (rememberedValue22 == obj16) {
                                            Object defaultScrollableState = new DefaultScrollableState(new DraggableKt$rememberDraggableState$1$1(rememberUpdatedState2, 1));
                                            composerImpl4.updateRememberedValue(defaultScrollableState);
                                            rememberedValue22 = defaultScrollableState;
                                        }
                                        final ScrollableState scrollableState = (ScrollableState) rememberedValue22;
                                        boolean changed5 = composerImpl4.changed(scrollableState) | composerImpl4.changed(textFieldScrollerPosition4);
                                        Object rememberedValue23 = composerImpl4.rememberedValue();
                                        if (changed5 || rememberedValue23 == obj16) {
                                            rememberedValue23 = new ScrollableState(textFieldScrollerPosition4) { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1
                                                public final DerivedSnapshotState canScrollBackward$delegate;
                                                public final DerivedSnapshotState canScrollForward$delegate;

                                                {
                                                    final int i40 = 0;
                                                    this.canScrollForward$delegate = AnchoredGroupPath.derivedStateOf(new Function0() { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$canScrollForward$2
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        {
                                                            super(0);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            switch (i40) {
                                                                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                                    TextFieldScrollerPosition textFieldScrollerPosition5 = textFieldScrollerPosition4;
                                                                    return Boolean.valueOf(textFieldScrollerPosition5.offset$delegate.getFloatValue() < textFieldScrollerPosition5.maximum$delegate.getFloatValue());
                                                                default:
                                                                    return Boolean.valueOf(textFieldScrollerPosition4.offset$delegate.getFloatValue() > 0.0f);
                                                            }
                                                        }
                                                    });
                                                    final int i41 = 1;
                                                    this.canScrollBackward$delegate = AnchoredGroupPath.derivedStateOf(new Function0() { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$canScrollForward$2
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        {
                                                            super(0);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            switch (i41) {
                                                                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                                    TextFieldScrollerPosition textFieldScrollerPosition5 = textFieldScrollerPosition4;
                                                                    return Boolean.valueOf(textFieldScrollerPosition5.offset$delegate.getFloatValue() < textFieldScrollerPosition5.maximum$delegate.getFloatValue());
                                                                default:
                                                                    return Boolean.valueOf(textFieldScrollerPosition4.offset$delegate.getFloatValue() > 0.0f);
                                                            }
                                                        }
                                                    });
                                                }

                                                @Override // androidx.compose.foundation.gestures.ScrollableState
                                                public final float dispatchRawDelta(float f2) {
                                                    return ScrollableState.this.dispatchRawDelta(f2);
                                                }

                                                @Override // androidx.compose.foundation.gestures.ScrollableState
                                                public final boolean getCanScrollBackward() {
                                                    return ((Boolean) this.canScrollBackward$delegate.getValue()).booleanValue();
                                                }

                                                @Override // androidx.compose.foundation.gestures.ScrollableState
                                                public final boolean getCanScrollForward() {
                                                    return ((Boolean) this.canScrollForward$delegate.getValue()).booleanValue();
                                                }

                                                @Override // androidx.compose.foundation.gestures.ScrollableState
                                                public final boolean isScrollInProgress() {
                                                    return ScrollableState.this.isScrollInProgress();
                                                }

                                                @Override // androidx.compose.foundation.gestures.ScrollableState
                                                public final Object scroll(MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
                                                    return ScrollableState.this.scroll(mutatePriority, function2, continuation);
                                                }
                                            };
                                            composerImpl4.updateRememberedValue(rememberedValue23);
                                        }
                                        Modifier scrollable = ScrollableKt.scrollable(Modifier.Companion.$$INSTANCE, (TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1) rememberedValue23, (Orientation) textFieldScrollerPosition4.orientation$delegate.getValue(), null, z2 && textFieldScrollerPosition4.maximum$delegate.getFloatValue() != 0.0f, z13, null, mutableInteractionSourceImpl, null);
                                        composerImpl4.end(false);
                                        return scrollable;
                                    }
                                }).then(modifier3).then(semantics), new LegacyTextFieldState$onValueChange$1(legacyTextFieldState5, 1));
                                if (z2 && legacyTextFieldState5.getHasFocus() && ((Boolean) legacyTextFieldState5.isInTouchMode$delegate.getValue()).booleanValue() && ((WindowInfoImpl) windowInfo3).isWindowFocused()) {
                                    i28 = 1;
                                }
                                if (i28 != 0) {
                                    SemanticsPropertyKey semanticsPropertyKey = Magnifier_androidKt.MagnifierPositionInRoot;
                                    companion = Actual_jvmKt.composed(companion, new TextFieldSizeKt$textFieldMinSize$1(6, textFieldSelectionManager12));
                                }
                                final LegacyTextFieldState legacyTextFieldState10 = legacyTextFieldState5;
                                final Modifier.Companion companion4 = companion2;
                                final BringIntoViewRequesterImpl bringIntoViewRequesterImpl4 = bringIntoViewRequesterImpl;
                                final ?? r15 = i28;
                                CoreTextFieldRootBox(onGloballyPositioned2, textFieldSelectionManager12, ThreadMap_jvmKt.rememberComposableLambda(-374338080, new Function2() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj13, Object obj14) {
                                        ComposerImpl composerImpl4 = (ComposerImpl) obj13;
                                        if ((((Number) obj14).intValue() & 3) == 2 && composerImpl4.getSkipping()) {
                                            composerImpl4.skipToGroupEnd();
                                        } else {
                                            final LegacyTextFieldState legacyTextFieldState11 = legacyTextFieldState10;
                                            final TextFieldValue textFieldValue3 = textFieldValue;
                                            final TextFieldSelectionManager textFieldSelectionManager13 = textFieldSelectionManager12;
                                            final FabPlacement fabPlacement9 = fabPlacement6;
                                            final Density density4 = density2;
                                            final TextStyle textStyle2 = textStyle;
                                            final int i40 = i2;
                                            final int i41 = i;
                                            final TextFieldScrollerPosition textFieldScrollerPosition4 = textFieldScrollerPosition3;
                                            final ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0 viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda02 = viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
                                            final Modifier modifier4 = companion4;
                                            final Modifier modifier5 = drawBehind;
                                            final Modifier modifier6 = onGloballyPositioned;
                                            final Modifier modifier7 = companion;
                                            final BringIntoViewRequesterImpl bringIntoViewRequesterImpl5 = bringIntoViewRequesterImpl4;
                                            final boolean z12 = r15;
                                            final boolean z13 = z3;
                                            final Function1 function18 = function12;
                                            Function3.this.invoke(ThreadMap_jvmKt.rememberComposableLambda(2032502107, new Function2() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(2);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj15, Object obj16) {
                                                    Modifier verticalScrollLayoutModifier;
                                                    ComposerImpl composerImpl5 = (ComposerImpl) obj15;
                                                    if ((((Number) obj16).intValue() & 3) == 2 && composerImpl5.getSkipping()) {
                                                        composerImpl5.skipToGroupEnd();
                                                    } else {
                                                        Modifier.Companion companion5 = Modifier.Companion.$$INSTANCE;
                                                        final LegacyTextFieldState legacyTextFieldState12 = LegacyTextFieldState.this;
                                                        Modifier m99heightInVpY3zN4$default = SizeKt.m99heightInVpY3zN4$default(companion5, ((Dp) legacyTextFieldState12.minHeightForSingleLineField$delegate.getValue()).value, 0.0f, 2);
                                                        final int i42 = i40;
                                                        final int i43 = i41;
                                                        final TextStyle textStyle3 = textStyle2;
                                                        Modifier composed2 = Actual_jvmKt.composed(m99heightInVpY3zN4$default, new Function3() { // from class: androidx.compose.foundation.text.HeightInLinesModifierKt$heightInLines$2
                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            {
                                                                super(3);
                                                            }

                                                            @Override // kotlin.jvm.functions.Function3
                                                            public final Object invoke(Object obj17, Object obj18, Object obj19) {
                                                                ComposerImpl composerImpl6 = (ComposerImpl) obj18;
                                                                ((Number) obj19).intValue();
                                                                composerImpl6.startReplaceGroup(408240218);
                                                                int i44 = i42;
                                                                int i45 = i43;
                                                                BasicTextKt.validateMinMaxLines(i44, i45);
                                                                Modifier.Companion companion6 = Modifier.Companion.$$INSTANCE;
                                                                if (i44 == 1 && i45 == Integer.MAX_VALUE) {
                                                                    composerImpl6.end(false);
                                                                    return companion6;
                                                                }
                                                                Density density5 = (Density) composerImpl6.consume(CompositionLocalsKt.LocalDensity);
                                                                FontFamily.Resolver resolver3 = (FontFamily.Resolver) composerImpl6.consume(CompositionLocalsKt.LocalFontFamilyResolver);
                                                                LayoutDirection layoutDirection = (LayoutDirection) composerImpl6.consume(CompositionLocalsKt.LocalLayoutDirection);
                                                                TextStyle textStyle4 = textStyle3;
                                                                boolean changed4 = composerImpl6.changed(textStyle4) | composerImpl6.changed(layoutDirection);
                                                                Object rememberedValue21 = composerImpl6.rememberedValue();
                                                                NeverEqualPolicy neverEqualPolicy10 = Composer$Companion.Empty;
                                                                if (changed4 || rememberedValue21 == neverEqualPolicy10) {
                                                                    rememberedValue21 = TsUtil.resolveDefaults(textStyle4, layoutDirection);
                                                                    composerImpl6.updateRememberedValue(rememberedValue21);
                                                                }
                                                                TextStyle textStyle5 = (TextStyle) rememberedValue21;
                                                                boolean changed5 = composerImpl6.changed(resolver3) | composerImpl6.changed(textStyle5);
                                                                Object rememberedValue22 = composerImpl6.rememberedValue();
                                                                if (changed5 || rememberedValue22 == neverEqualPolicy10) {
                                                                    SpanStyle spanStyle = textStyle5.spanStyle;
                                                                    FontFamily fontFamily = spanStyle.fontFamily;
                                                                    FontWeight fontWeight = spanStyle.fontWeight;
                                                                    if (fontWeight == null) {
                                                                        fontWeight = FontWeight.Normal;
                                                                    }
                                                                    FontStyle fontStyle = spanStyle.fontStyle;
                                                                    int i46 = fontStyle != null ? fontStyle.value : 0;
                                                                    FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                                                                    rememberedValue22 = ((FontFamilyResolverImpl) resolver3).m537resolveDPcqOEQ(fontFamily, fontWeight, i46, fontSynthesis != null ? fontSynthesis.value : 1);
                                                                    composerImpl6.updateRememberedValue(rememberedValue22);
                                                                }
                                                                State state = (State) rememberedValue22;
                                                                boolean changed6 = composerImpl6.changed(state.getValue()) | composerImpl6.changed(density5) | composerImpl6.changed(resolver3) | composerImpl6.changed(textStyle4) | composerImpl6.changed(layoutDirection);
                                                                Object rememberedValue23 = composerImpl6.rememberedValue();
                                                                if (changed6 || rememberedValue23 == neverEqualPolicy10) {
                                                                    rememberedValue23 = Integer.valueOf((int) (TextFieldDelegateKt.computeSizeForDefaultText(textStyle5, density5, resolver3, TextFieldDelegateKt.EmptyTextReplacement, 1) & 4294967295L));
                                                                    composerImpl6.updateRememberedValue(rememberedValue23);
                                                                }
                                                                int intValue = ((Number) rememberedValue23).intValue();
                                                                boolean changed7 = composerImpl6.changed(textStyle4) | composerImpl6.changed(density5) | composerImpl6.changed(resolver3) | composerImpl6.changed(layoutDirection) | composerImpl6.changed(state.getValue());
                                                                Object rememberedValue24 = composerImpl6.rememberedValue();
                                                                if (changed7 || rememberedValue24 == neverEqualPolicy10) {
                                                                    StringBuilder sb = new StringBuilder();
                                                                    String str = TextFieldDelegateKt.EmptyTextReplacement;
                                                                    sb.append(str);
                                                                    sb.append('\n');
                                                                    sb.append(str);
                                                                    rememberedValue24 = Integer.valueOf((int) (TextFieldDelegateKt.computeSizeForDefaultText(textStyle5, density5, resolver3, sb.toString(), 2) & 4294967295L));
                                                                    composerImpl6.updateRememberedValue(rememberedValue24);
                                                                }
                                                                int intValue2 = ((Number) rememberedValue24).intValue() - intValue;
                                                                Integer valueOf = i44 == 1 ? null : Integer.valueOf(((i44 - 1) * intValue2) + intValue);
                                                                Integer valueOf2 = i45 != Integer.MAX_VALUE ? Integer.valueOf(((i45 - 1) * intValue2) + intValue) : null;
                                                                Modifier m98heightInVpY3zN4 = SizeKt.m98heightInVpY3zN4(companion6, valueOf != null ? density5.mo56toDpu2uoSUM(valueOf.intValue()) : Float.NaN, valueOf2 != null ? density5.mo56toDpu2uoSUM(valueOf2.intValue()) : Float.NaN);
                                                                composerImpl6.end(false);
                                                                return m98heightInVpY3zN4;
                                                            }
                                                        });
                                                        boolean changedInstance10 = composerImpl5.changedInstance(legacyTextFieldState12);
                                                        Object rememberedValue21 = composerImpl5.rememberedValue();
                                                        if (changedInstance10 || rememberedValue21 == Composer$Companion.Empty) {
                                                            rememberedValue21 = new Pending$keyMap$2(10, legacyTextFieldState12);
                                                            composerImpl5.updateRememberedValue(rememberedValue21);
                                                        }
                                                        Function0 function0 = (Function0) rememberedValue21;
                                                        TextFieldScrollerPosition textFieldScrollerPosition5 = textFieldScrollerPosition4;
                                                        Orientation orientation2 = (Orientation) textFieldScrollerPosition5.orientation$delegate.getValue();
                                                        final TextFieldValue textFieldValue4 = textFieldValue3;
                                                        int i44 = TextRange.$r8$clinit;
                                                        long j6 = textFieldValue4.selection;
                                                        int i45 = (int) (j6 >> 32);
                                                        long j7 = textFieldScrollerPosition5.previousSelection;
                                                        if (i45 == ((int) (j7 >> 32)) && (i45 = (int) (j6 & 4294967295L)) == ((int) (4294967295L & j7))) {
                                                            i45 = TextRange.m524getMinimpl(j6);
                                                        }
                                                        textFieldScrollerPosition5.previousSelection = j6;
                                                        TransformedText filterWithValidation2 = BasicTextKt.filterWithValidation(viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda02, textFieldValue4.annotatedString);
                                                        int ordinal = orientation2.ordinal();
                                                        if (ordinal == 0) {
                                                            verticalScrollLayoutModifier = new VerticalScrollLayoutModifier(textFieldScrollerPosition5, i45, filterWithValidation2, function0);
                                                        } else {
                                                            if (ordinal != 1) {
                                                                throw new HttpException();
                                                            }
                                                            verticalScrollLayoutModifier = new HorizontalScrollLayoutModifier(textFieldScrollerPosition5, i45, filterWithValidation2, function0);
                                                        }
                                                        Modifier bringIntoViewRequester = ScrollIntoView.bringIntoViewRequester(Actual_jvmKt.composed(ClipKt.clipToBounds(composed2).then(verticalScrollLayoutModifier).then(modifier4).then(modifier5), new TextFieldSizeKt$textFieldMinSize$1(0, textStyle3)).then(modifier6).then(modifier7), bringIntoViewRequesterImpl5);
                                                        final FabPlacement fabPlacement10 = fabPlacement9;
                                                        final TextFieldSelectionManager textFieldSelectionManager14 = textFieldSelectionManager13;
                                                        final Density density5 = density4;
                                                        final int i46 = i41;
                                                        final boolean z14 = z12;
                                                        final boolean z15 = z13;
                                                        final Function1 function19 = function18;
                                                        SimpleLayoutKt.SimpleLayout(bringIntoViewRequester, ThreadMap_jvmKt.rememberComposableLambda(-363167407, new Function2() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.5.1.1
                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            {
                                                                super(2);
                                                            }

                                                            /* JADX WARN: Code restructure failed: missing block: B:22:0x0095, code lost:
                                                            
                                                                if (r2 != false) goto L26;
                                                             */
                                                            @Override // kotlin.jvm.functions.Function2
                                                            /*
                                                                Code decompiled incorrectly, please refer to instructions dump.
                                                            */
                                                            public final Object invoke(Object obj17, Object obj18) {
                                                                ComposerImpl composerImpl6 = (ComposerImpl) obj17;
                                                                if ((((Number) obj18).intValue() & 3) == 2 && composerImpl6.getSkipping()) {
                                                                    composerImpl6.skipToGroupEnd();
                                                                } else {
                                                                    final TextFieldValue textFieldValue5 = textFieldValue4;
                                                                    final FabPlacement fabPlacement11 = fabPlacement10;
                                                                    final LegacyTextFieldState legacyTextFieldState13 = legacyTextFieldState12;
                                                                    final Density density6 = density5;
                                                                    final int i47 = i46;
                                                                    final Function1 function110 = function19;
                                                                    MeasurePolicy measurePolicy = new MeasurePolicy() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.5.1.1.2
                                                                        @Override // androidx.compose.ui.layout.MeasurePolicy
                                                                        public final int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i48) {
                                                                            LegacyTextFieldState legacyTextFieldState14 = LegacyTextFieldState.this;
                                                                            legacyTextFieldState14.textDelegate.layoutIntrinsics(intrinsicMeasureScope.getLayoutDirection());
                                                                            Request.Builder builder2 = legacyTextFieldState14.textDelegate.paragraphIntrinsics;
                                                                            if (builder2 != null) {
                                                                                return BasicTextKt.ceilToIntPx(builder2.getMaxIntrinsicWidth());
                                                                            }
                                                                            throw new IllegalStateException("layoutIntrinsics must be called first");
                                                                        }

                                                                        /* JADX WARN: Removed duplicated region for block: B:40:0x01f1  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:46:0x0221  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:50:0x022d  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:52:0x0218  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:68:0x0140  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:75:0x0156  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:87:0x0272  */
                                                                        @Override // androidx.compose.ui.layout.MeasurePolicy
                                                                        /* renamed from: measure-3p2s80s */
                                                                        /*
                                                                            Code decompiled incorrectly, please refer to instructions dump.
                                                                        */
                                                                        public final MeasureResult mo12measure3p2s80s(MeasureScope measureScope, List list, long j8) {
                                                                            boolean z16;
                                                                            TextLayoutResultProxy textLayoutResultProxy;
                                                                            TextLayoutResult textLayoutResult;
                                                                            LegacyTextFieldState legacyTextFieldState14;
                                                                            int m567getMinWidthimpl;
                                                                            int m565getMaxWidthimpl;
                                                                            Request.Builder builder2;
                                                                            TextLayoutResult textLayoutResult2;
                                                                            AnonymousClass2 anonymousClass2;
                                                                            LegacyTextFieldState legacyTextFieldState15;
                                                                            LegacyTextFieldState legacyTextFieldState16 = LegacyTextFieldState.this;
                                                                            Snapshot currentThreadSnapshot = SnapshotIdSetKt.getCurrentThreadSnapshot();
                                                                            Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
                                                                            Snapshot makeCurrentNonObservable = SnapshotIdSetKt.makeCurrentNonObservable(currentThreadSnapshot);
                                                                            try {
                                                                                TextLayoutResultProxy layoutResult = legacyTextFieldState16.getLayoutResult();
                                                                                TextLayoutResult textLayoutResult3 = layoutResult != null ? layoutResult.value : null;
                                                                                TextDelegate textDelegate2 = legacyTextFieldState16.textDelegate;
                                                                                LayoutDirection layoutDirection = measureScope.getLayoutDirection();
                                                                                int i48 = textDelegate2.overflow;
                                                                                boolean z17 = textDelegate2.softWrap;
                                                                                int i49 = textDelegate2.maxLines;
                                                                                if (textLayoutResult3 != null) {
                                                                                    MultiParagraph multiParagraph = textLayoutResult3.multiParagraph;
                                                                                    if (!multiParagraph.intrinsics.getHasStaleResolvedFonts()) {
                                                                                        TextLayoutInput textLayoutInput = textLayoutResult3.layoutInput;
                                                                                        if (Intrinsics.areEqual(textLayoutInput.text, textDelegate2.text) && textLayoutInput.style.hasSameLayoutAffectingAttributes(textDelegate2.style) && Intrinsics.areEqual(textLayoutInput.placeholders, textDelegate2.placeholders) && textLayoutInput.maxLines == i49 && textLayoutInput.softWrap == z17 && WindowCompat.m608equalsimpl0$1(textLayoutInput.overflow, i48) && Intrinsics.areEqual(textLayoutInput.density, textDelegate2.density) && textLayoutInput.layoutDirection == layoutDirection && Intrinsics.areEqual(textLayoutInput.fontFamilyResolver, textDelegate2.fontFamilyResolver)) {
                                                                                            int m567getMinWidthimpl2 = Constraints.m567getMinWidthimpl(j8);
                                                                                            z16 = z17;
                                                                                            long j9 = textLayoutInput.constraints;
                                                                                            if (m567getMinWidthimpl2 == Constraints.m567getMinWidthimpl(j9) && ((!z16 && !WindowCompat.m608equalsimpl0$1(i48, 2)) || (Constraints.m565getMaxWidthimpl(j8) == Constraints.m565getMaxWidthimpl(j9) && Constraints.m564getMaxHeightimpl(j8) == Constraints.m564getMaxHeightimpl(j9)))) {
                                                                                                legacyTextFieldState14 = legacyTextFieldState16;
                                                                                                textLayoutResult = textLayoutResult3;
                                                                                                textLayoutResultProxy = layoutResult;
                                                                                                textLayoutResult2 = new TextLayoutResult(new TextLayoutInput(textLayoutInput.text, textDelegate2.style, textLayoutInput.placeholders, textLayoutInput.maxLines, textLayoutInput.softWrap, textLayoutInput.overflow, textLayoutInput.density, textLayoutInput.layoutDirection, textLayoutInput.fontFamilyResolver, j8), multiParagraph, MathKt.m715constrain4WqzIAM(j8, IntSizeKt.IntSize(BasicTextKt.ceilToIntPx(multiParagraph.width), BasicTextKt.ceilToIntPx(multiParagraph.height))));
                                                                                                long j10 = textLayoutResult2.size;
                                                                                                Integer valueOf = Integer.valueOf((int) (j10 >> 32));
                                                                                                Integer valueOf2 = Integer.valueOf((int) (j10 & 4294967295L));
                                                                                                int intValue = valueOf.intValue();
                                                                                                int intValue2 = valueOf2.intValue();
                                                                                                if (Intrinsics.areEqual(textLayoutResult, textLayoutResult2)) {
                                                                                                    TextLayoutResultProxy textLayoutResultProxy2 = textLayoutResultProxy;
                                                                                                    TextLayoutResultProxy textLayoutResultProxy3 = new TextLayoutResultProxy(textLayoutResultProxy2 != null ? textLayoutResultProxy2.decorationBoxCoordinates : null, textLayoutResult2);
                                                                                                    legacyTextFieldState15 = legacyTextFieldState14;
                                                                                                    legacyTextFieldState15.layoutResultState.setValue(textLayoutResultProxy3);
                                                                                                    legacyTextFieldState15.isLayoutResultStale = false;
                                                                                                    anonymousClass2 = this;
                                                                                                    function110.invoke(textLayoutResult2);
                                                                                                    BasicTextKt.notifyFocusedRect(legacyTextFieldState15, textFieldValue5, fabPlacement11);
                                                                                                } else {
                                                                                                    anonymousClass2 = this;
                                                                                                    legacyTextFieldState15 = legacyTextFieldState14;
                                                                                                }
                                                                                                legacyTextFieldState15.minHeightForSingleLineField$delegate.setValue(new Dp(density6.mo56toDpu2uoSUM(i47 != 1 ? BasicTextKt.ceilToIntPx(textLayoutResult2.multiParagraph.getLineBottom(0)) : 0)));
                                                                                                return measureScope.layout$1(intValue, intValue2, MapsKt__MapsKt.mapOf(new Pair(AlignmentLineKt.FirstBaseline, Integer.valueOf(Math.round(textLayoutResult2.firstBaseline))), new Pair(AlignmentLineKt.LastBaseline, Integer.valueOf(Math.round(textLayoutResult2.lastBaseline)))), TextFieldKeyInput$process$2$3.INSTANCE$3);
                                                                                            }
                                                                                            textLayoutResultProxy = layoutResult;
                                                                                            textLayoutResult = textLayoutResult3;
                                                                                            legacyTextFieldState14 = legacyTextFieldState16;
                                                                                            textDelegate2.layoutIntrinsics(layoutDirection);
                                                                                            m567getMinWidthimpl = Constraints.m567getMinWidthimpl(j8);
                                                                                            m565getMaxWidthimpl = ((!z16 || WindowCompat.m608equalsimpl0$1(i48, 2)) && Constraints.m561getHasBoundedWidthimpl(j8)) ? Constraints.m565getMaxWidthimpl(j8) : Integer.MAX_VALUE;
                                                                                            int i50 = (z16 && WindowCompat.m608equalsimpl0$1(i48, 2)) ? 1 : i49;
                                                                                            if (m567getMinWidthimpl != m565getMaxWidthimpl) {
                                                                                                Request.Builder builder3 = textDelegate2.paragraphIntrinsics;
                                                                                                if (builder3 == null) {
                                                                                                    throw new IllegalStateException("layoutIntrinsics must be called first");
                                                                                                }
                                                                                                m565getMaxWidthimpl = Collections.coerceIn(BasicTextKt.ceilToIntPx(builder3.getMaxIntrinsicWidth()), m567getMinWidthimpl, m565getMaxWidthimpl);
                                                                                            }
                                                                                            builder2 = textDelegate2.paragraphIntrinsics;
                                                                                            if (builder2 != null) {
                                                                                                throw new IllegalStateException("layoutIntrinsics must be called first");
                                                                                            }
                                                                                            int m564getMaxHeightimpl = Constraints.m564getMaxHeightimpl(j8);
                                                                                            int min2 = Math.min(0, 262142);
                                                                                            int min3 = m565getMaxWidthimpl == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(m565getMaxWidthimpl, 262142);
                                                                                            int access$maxAllowedForSize = MathKt.access$maxAllowedForSize(min3 == Integer.MAX_VALUE ? min2 : min3);
                                                                                            MultiParagraph multiParagraph2 = new MultiParagraph(builder2, MathKt.Constraints(min2, min3, Math.min(access$maxAllowedForSize, 0), m564getMaxHeightimpl != Integer.MAX_VALUE ? Math.min(access$maxAllowedForSize, m564getMaxHeightimpl) : Integer.MAX_VALUE), i50, WindowCompat.m608equalsimpl0$1(i48, 2));
                                                                                            textLayoutResult2 = new TextLayoutResult(new TextLayoutInput(textDelegate2.text, textDelegate2.style, textDelegate2.placeholders, textDelegate2.maxLines, textDelegate2.softWrap, textDelegate2.overflow, textDelegate2.density, layoutDirection, textDelegate2.fontFamilyResolver, j8), multiParagraph2, MathKt.m715constrain4WqzIAM(j8, IntSizeKt.IntSize(BasicTextKt.ceilToIntPx(multiParagraph2.width), BasicTextKt.ceilToIntPx(multiParagraph2.height))));
                                                                                            long j102 = textLayoutResult2.size;
                                                                                            Integer valueOf3 = Integer.valueOf((int) (j102 >> 32));
                                                                                            Integer valueOf22 = Integer.valueOf((int) (j102 & 4294967295L));
                                                                                            int intValue3 = valueOf3.intValue();
                                                                                            int intValue22 = valueOf22.intValue();
                                                                                            if (Intrinsics.areEqual(textLayoutResult, textLayoutResult2)) {
                                                                                            }
                                                                                            legacyTextFieldState15.minHeightForSingleLineField$delegate.setValue(new Dp(density6.mo56toDpu2uoSUM(i47 != 1 ? BasicTextKt.ceilToIntPx(textLayoutResult2.multiParagraph.getLineBottom(0)) : 0)));
                                                                                            return measureScope.layout$1(intValue3, intValue22, MapsKt__MapsKt.mapOf(new Pair(AlignmentLineKt.FirstBaseline, Integer.valueOf(Math.round(textLayoutResult2.firstBaseline))), new Pair(AlignmentLineKt.LastBaseline, Integer.valueOf(Math.round(textLayoutResult2.lastBaseline)))), TextFieldKeyInput$process$2$3.INSTANCE$3);
                                                                                        }
                                                                                    }
                                                                                }
                                                                                z16 = z17;
                                                                                textLayoutResultProxy = layoutResult;
                                                                                textLayoutResult = textLayoutResult3;
                                                                                legacyTextFieldState14 = legacyTextFieldState16;
                                                                                textDelegate2.layoutIntrinsics(layoutDirection);
                                                                                m567getMinWidthimpl = Constraints.m567getMinWidthimpl(j8);
                                                                                if (z16) {
                                                                                }
                                                                                if (z16) {
                                                                                }
                                                                                if (m567getMinWidthimpl != m565getMaxWidthimpl) {
                                                                                }
                                                                                builder2 = textDelegate2.paragraphIntrinsics;
                                                                                if (builder2 != null) {
                                                                                }
                                                                            } finally {
                                                                                SnapshotIdSetKt.restoreNonObservable(currentThreadSnapshot, makeCurrentNonObservable, readObserver);
                                                                            }
                                                                        }
                                                                    };
                                                                    Modifier.Companion companion6 = Modifier.Companion.$$INSTANCE;
                                                                    int i48 = composerImpl6.compoundKeyHash;
                                                                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl6.currentCompositionLocalScope();
                                                                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl6, companion6);
                                                                    ComposeUiNode.Companion.getClass();
                                                                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                                                                    composerImpl6.startReusableNode();
                                                                    if (composerImpl6.inserting) {
                                                                        composerImpl6.createNode(layoutNode$Companion$Constructor$1);
                                                                    } else {
                                                                        composerImpl6.useNode();
                                                                    }
                                                                    AnchoredGroupPath.m237setimpl(composerImpl6, measurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                                                    AnchoredGroupPath.m237setimpl(composerImpl6, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                                                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                                                    if (composerImpl6.inserting || !Intrinsics.areEqual(composerImpl6.rememberedValue(), Integer.valueOf(i48))) {
                                                                        Scale$$ExternalSyntheticOutline0.m(i48, composerImpl6, i48, composeUiNode$Companion$SetModifier$1);
                                                                    }
                                                                    AnchoredGroupPath.m237setimpl(composerImpl6, materializeModifier, ComposeUiNode.Companion.SetModifier);
                                                                    boolean z16 = true;
                                                                    composerImpl6.end(true);
                                                                    HandleState handleState = legacyTextFieldState13.getHandleState();
                                                                    HandleState handleState2 = HandleState.None;
                                                                    boolean z17 = z14;
                                                                    if (handleState != handleState2 && legacyTextFieldState13.getLayoutCoordinates() != null) {
                                                                        LayoutCoordinates layoutCoordinates = legacyTextFieldState13.getLayoutCoordinates();
                                                                        Intrinsics.checkNotNull(layoutCoordinates);
                                                                        if (layoutCoordinates.isAttached()) {
                                                                        }
                                                                    }
                                                                    z16 = false;
                                                                    TextFieldSelectionManager textFieldSelectionManager15 = TextFieldSelectionManager.this;
                                                                    BasicTextKt.access$SelectionToolbarAndHandles(textFieldSelectionManager15, z16, composerImpl6, 0);
                                                                    if (legacyTextFieldState13.getHandleState() == HandleState.Cursor && !z15 && z17) {
                                                                        composerImpl6.startReplaceGroup(-2032274);
                                                                        BasicTextKt.TextFieldCursorHandle(textFieldSelectionManager15, composerImpl6, 0);
                                                                        composerImpl6.end(false);
                                                                    } else {
                                                                        composerImpl6.startReplaceGroup(-1955394);
                                                                        composerImpl6.end(false);
                                                                    }
                                                                }
                                                                return Unit.INSTANCE;
                                                            }
                                                        }, composerImpl5), composerImpl5, 48);
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            }, composerImpl4), composerImpl4, 6);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }, composerImpl), composerImpl, 384);
                            }
                            i12 = i10;
                            textInputService3 = textInputService2;
                            if ((i9 & 48) != 32) {
                                z7 = false;
                                changedInstance = changedInstance7 | z7 | composerImpl3.changedInstance(fabPlacement8) | composerImpl3.changedInstance(contextScope) | composerImpl3.changedInstance(bringIntoViewRequesterImpl3) | composerImpl3.changedInstance(textFieldSelectionManager8);
                                rememberedValue5 = composerImpl.rememberedValue();
                                if (changedInstance) {
                                }
                                i13 = i35;
                                companion = companion3;
                                i14 = i12;
                                bringIntoViewRequesterImpl = bringIntoViewRequesterImpl3;
                                i15 = i9;
                                focusRequester2 = focusRequester6;
                                final TextInputService textInputService82 = textInputService3;
                                fabPlacement = fabPlacement8;
                                textFieldSelectionManager = textFieldSelectionManager8;
                                i16 = i11;
                                undoManager2 = undoManager;
                                neverEqualPolicy = neverEqualPolicy8;
                                legacyTextFieldState3 = legacyTextFieldState8;
                                mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
                                Function1 function132 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$focusModifier$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj122) {
                                        TextLayoutResultProxy layoutResult;
                                        FocusStateImpl focusStateImpl = (FocusStateImpl) obj122;
                                        LegacyTextFieldState legacyTextFieldState92 = LegacyTextFieldState.this;
                                        if (legacyTextFieldState92.getHasFocus() != focusStateImpl.isFocused()) {
                                            legacyTextFieldState92.hasFocus$delegate.setValue(Boolean.valueOf(focusStateImpl.isFocused()));
                                            boolean hasFocus = legacyTextFieldState92.getHasFocus();
                                            FabPlacement fabPlacement9 = fabPlacement;
                                            TextFieldValue textFieldValue3 = textFieldValue;
                                            if (hasFocus && z2 && !z3) {
                                                BasicTextKt.access$startInputSession(textInputService82, legacyTextFieldState92, textFieldValue3, imeOptions, fabPlacement9);
                                            } else {
                                                BasicTextKt.access$endInputSession(legacyTextFieldState92);
                                            }
                                            if (focusStateImpl.isFocused() && (layoutResult = legacyTextFieldState92.getLayoutResult()) != null) {
                                                JobKt.launch$default(contextScope, null, null, new CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1(bringIntoViewRequesterImpl, textFieldValue3, legacyTextFieldState92, layoutResult, fabPlacement9, null), 3);
                                            }
                                            if (!focusStateImpl.isFocused()) {
                                                textFieldSelectionManager8.m184deselect_kEHs6E$foundation_release(null);
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerImpl3.updateRememberedValue(function132);
                                rememberedValue5 = function132;
                                focusable = FocusableKt.focusable(FocusTraversalKt.onFocusChanged(FocusTraversalKt.focusRequester(companion, focusRequester2), (Function1) rememberedValue5), z2, mutableInteractionSourceImpl2);
                                rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(Boolean.valueOf((z2 || z3) ? false : true), composerImpl3);
                                Unit unit2 = Unit.INSTANCE;
                                legacyTextFieldState4 = legacyTextFieldState3;
                                textInputService4 = textInputService3;
                                textFieldSelectionManager2 = textFieldSelectionManager;
                                i17 = i16;
                                changed = composerImpl3.changed(rememberUpdatedState) | composerImpl3.changedInstance(legacyTextFieldState4) | composerImpl3.changedInstance(textInputService4) | composerImpl3.changedInstance(textFieldSelectionManager2) | ((i17 <= 32 && composerImpl3.changed(imeOptions)) || (i15 & 48) == 32);
                                rememberedValue6 = composerImpl.rememberedValue();
                                neverEqualPolicy2 = neverEqualPolicy;
                                if (changed) {
                                }
                                modifier2 = focusable;
                                neverEqualPolicy3 = neverEqualPolicy2;
                                mutableState = rememberUpdatedState;
                                i18 = i17;
                                textFieldSelectionManager3 = textFieldSelectionManager2;
                                textInputService5 = textInputService4;
                                CoreTextFieldKt$CoreTextField$2$1 coreTextFieldKt$CoreTextField$2$12 = new CoreTextFieldKt$CoreTextField$2$1(legacyTextFieldState4, rememberUpdatedState, textInputService4, textFieldSelectionManager2, imeOptions, null);
                                composerImpl3.updateRememberedValue(coreTextFieldKt$CoreTextField$2$12);
                                rememberedValue6 = coreTextFieldKt$CoreTextField$2$12;
                                AnchoredGroupPath.LaunchedEffect(composerImpl3, unit2, (Function2) rememberedValue6);
                                changedInstance2 = composerImpl3.changedInstance(legacyTextFieldState4);
                                Object rememberedValue172 = composerImpl.rememberedValue();
                                Object obj122 = rememberedValue172;
                                if (!changedInstance2) {
                                }
                                LegacyTextFieldState$onValueChange$1 legacyTextFieldState$onValueChange$13 = new LegacyTextFieldState$onValueChange$1(legacyTextFieldState4, 2);
                                composerImpl3.updateRememberedValue(legacyTextFieldState$onValueChange$13);
                                obj122 = legacyTextFieldState$onValueChange$13;
                                Modifier pointerInput2 = SuspendingPointerInputFilterKt.pointerInput(companion, 8675309, new SelectionGesturesKt$updateSelectionTouchMode$1((Function1) obj122, null));
                                int i372 = i14;
                                i19 = i13;
                                fabPlacement2 = fabPlacement;
                                changedInstance3 = composerImpl3.changedInstance(legacyTextFieldState4) | (i372 != 16384) | (i19 != 2048) | composerImpl3.changedInstance(fabPlacement2) | composerImpl3.changedInstance(textFieldSelectionManager3);
                                rememberedValue7 = composerImpl.rememberedValue();
                                if (changedInstance3) {
                                }
                                final FocusRequester focusRequester72 = focusRequester2;
                                neverEqualPolicy4 = neverEqualPolicy3;
                                fabPlacement3 = fabPlacement2;
                                final TextFieldSelectionManager textFieldSelectionManager92 = textFieldSelectionManager3;
                                focusRequester3 = focusRequester2;
                                i20 = i19;
                                Function1 function142 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$pointerModifier$2$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj13) {
                                        SoftwareKeyboardController softwareKeyboardController2;
                                        long j6 = ((Offset) obj13).packedValue;
                                        LegacyTextFieldState legacyTextFieldState92 = LegacyTextFieldState.this;
                                        if (!legacyTextFieldState92.getHasFocus()) {
                                            focusRequester72.focus$ui_release();
                                        } else if (!z3 && (softwareKeyboardController2 = legacyTextFieldState92.keyboardController) != null) {
                                            ((DelegatingSoftwareKeyboardController) softwareKeyboardController2).show();
                                        }
                                        if (legacyTextFieldState92.getHasFocus() && z2) {
                                            if (legacyTextFieldState92.getHandleState() != HandleState.Selection) {
                                                TextLayoutResultProxy layoutResult = legacyTextFieldState92.getLayoutResult();
                                                if (layoutResult != null) {
                                                    int m143getOffsetForPosition3MmeM6k = layoutResult.m143getOffsetForPosition3MmeM6k(j6, true);
                                                    fabPlacement3.transformedToOriginal(m143getOffsetForPosition3MmeM6k);
                                                    legacyTextFieldState92.onValueChange.invoke(TextFieldValue.m547copy3r_uNRQ$default((TextFieldValue) legacyTextFieldState92.processor.mLifecycleOwner, null, TextRangeKt.TextRange(m143getOffsetForPosition3MmeM6k, m143getOffsetForPosition3MmeM6k), 5));
                                                    if (legacyTextFieldState92.textDelegate.text.text.length() > 0) {
                                                        legacyTextFieldState92.handleState$delegate.setValue(HandleState.Cursor);
                                                    }
                                                }
                                            } else {
                                                textFieldSelectionManager92.m184deselect_kEHs6E$foundation_release(new Offset(j6));
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerImpl3.updateRememberedValue(function142);
                                rememberedValue7 = function142;
                                Function1 function152 = (Function1) rememberedValue7;
                                if (z2) {
                                }
                                DrawResult drawResult2 = textFieldSelectionManager3.mouseSelectionObserver;
                                TextFieldSelectionManager$cursorDragObserver$1 textFieldSelectionManager$cursorDragObserver$12 = textFieldSelectionManager3.touchSelectionObserver;
                                then = pointerInput2.then(new SuspendPointerInputElement(drawResult2, textFieldSelectionManager$cursorDragObserver$12, new SelectionGesturesKt$selectionGestureInput$1(drawResult2, textFieldSelectionManager$cursorDragObserver$12, null), 4)).then(new PointerHoverIconModifierElement(false));
                                fabPlacement4 = fabPlacement3;
                                changedInstance4 = composerImpl3.changedInstance(legacyTextFieldState4) | (i36 != 4) | composerImpl3.changedInstance(fabPlacement4);
                                Object rememberedValue182 = composerImpl.rememberedValue();
                                if (changedInstance4) {
                                }
                                AppBarKt$settleAppBar$2 appBarKt$settleAppBar$22 = new AppBarKt$settleAppBar$2(legacyTextFieldState4, textFieldValue, fabPlacement4, 11);
                                composerImpl3.updateRememberedValue(appBarKt$settleAppBar$22);
                                obj2 = appBarKt$settleAppBar$22;
                                final Modifier drawBehind2 = ClipKt.drawBehind(companion, (Function1) obj2);
                                windowInfo2 = windowInfo;
                                changedInstance5 = composerImpl3.changedInstance(legacyTextFieldState4) | (i20 != 2048) | composerImpl3.changed(windowInfo2) | composerImpl3.changedInstance(textFieldSelectionManager3) | (i36 != 4) | composerImpl3.changedInstance(fabPlacement4);
                                Object rememberedValue192 = composerImpl.rememberedValue();
                                if (changedInstance5) {
                                }
                                windowInfo3 = windowInfo2;
                                i21 = i36;
                                fabPlacement5 = fabPlacement4;
                                final TextFieldSelectionManager textFieldSelectionManager102 = textFieldSelectionManager3;
                                modifier3 = then;
                                neverEqualPolicy6 = neverEqualPolicy5;
                                Function1 function162 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$onPositionedModifier$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj13) {
                                        TextInputSession textInputSession2;
                                        LayoutCoordinates layoutCoordinates;
                                        LayoutCoordinates layoutCoordinates2;
                                        LayoutCoordinates layoutCoordinates3 = (LayoutCoordinates) obj13;
                                        LegacyTextFieldState legacyTextFieldState92 = LegacyTextFieldState.this;
                                        legacyTextFieldState92._layoutCoordinates = layoutCoordinates3;
                                        TextLayoutResultProxy layoutResult = legacyTextFieldState92.getLayoutResult();
                                        if (layoutResult != null) {
                                            layoutResult.innerTextFieldCoordinates = layoutCoordinates3;
                                        }
                                        if (z2) {
                                            HandleState handleState = legacyTextFieldState92.getHandleState();
                                            HandleState handleState2 = HandleState.Selection;
                                            TextFieldValue textFieldValue3 = textFieldValue;
                                            TextFieldSelectionManager textFieldSelectionManager112 = textFieldSelectionManager102;
                                            ParcelableSnapshotMutableState parcelableSnapshotMutableState = legacyTextFieldState92.showCursorHandle$delegate;
                                            if (handleState == handleState2) {
                                                if (((Boolean) legacyTextFieldState92.showFloatingToolbar$delegate.getValue()).booleanValue() && ((WindowInfoImpl) windowInfo3).isWindowFocused()) {
                                                    textFieldSelectionManager112.showSelectionToolbar$foundation_release();
                                                } else {
                                                    textFieldSelectionManager112.hideSelectionToolbar$foundation_release();
                                                }
                                                legacyTextFieldState92.showSelectionHandleStart$delegate.setValue(Boolean.valueOf(SimpleLayoutKt.isSelectionHandleInVisibleBound(textFieldSelectionManager112, true)));
                                                legacyTextFieldState92.showSelectionHandleEnd$delegate.setValue(Boolean.valueOf(SimpleLayoutKt.isSelectionHandleInVisibleBound(textFieldSelectionManager112, false)));
                                                parcelableSnapshotMutableState.setValue(Boolean.valueOf(TextRange.m521getCollapsedimpl(textFieldValue3.selection)));
                                            } else if (legacyTextFieldState92.getHandleState() == HandleState.Cursor) {
                                                parcelableSnapshotMutableState.setValue(Boolean.valueOf(SimpleLayoutKt.isSelectionHandleInVisibleBound(textFieldSelectionManager112, true)));
                                            }
                                            FabPlacement fabPlacement9 = fabPlacement5;
                                            BasicTextKt.notifyFocusedRect(legacyTextFieldState92, textFieldValue3, fabPlacement9);
                                            TextLayoutResultProxy layoutResult2 = legacyTextFieldState92.getLayoutResult();
                                            if (layoutResult2 != null && (textInputSession2 = legacyTextFieldState92.inputSession) != null && legacyTextFieldState92.getHasFocus() && (layoutCoordinates = layoutResult2.innerTextFieldCoordinates) != null && layoutCoordinates.isAttached() && (layoutCoordinates2 = layoutResult2.decorationBoxCoordinates) != null) {
                                                Recomposer$effectJob$1$1 recomposer$effectJob$1$1 = new Recomposer$effectJob$1$1(16, layoutCoordinates);
                                                Rect visibleBounds = SimpleLayoutKt.visibleBounds(layoutCoordinates);
                                                Rect localBoundingBoxOf = layoutCoordinates.localBoundingBoxOf(layoutCoordinates2, false);
                                                if (Intrinsics.areEqual((TextInputSession) textInputSession2.textInputService._currentInputSession.get(), textInputSession2)) {
                                                    textInputSession2.platformTextInputService.updateTextLayoutResult(textFieldValue3, fabPlacement9, layoutResult2.value, recomposer$effectJob$1$1, visibleBounds, localBoundingBoxOf);
                                                }
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerImpl3.updateRememberedValue(function162);
                                obj3 = function162;
                                final Modifier onGloballyPositioned3 = LayoutIdKt.onGloballyPositioned(companion, (Function1) obj3);
                                boolean changedInstance82 = composerImpl3.changedInstance(transformedText3) | (i21 != 4) | (i20 != 2048) | composerImpl3.changed(false);
                                fabPlacement6 = fabPlacement5;
                                boolean changedInstance92 = changedInstance82 | (i372 != 16384) | composerImpl3.changedInstance(legacyTextFieldState4) | composerImpl3.changedInstance(fabPlacement6) | composerImpl3.changedInstance(textFieldSelectionManager3);
                                i22 = i18;
                                textFieldSelectionManager4 = textFieldSelectionManager3;
                                z8 = changedInstance92 | ((i22 <= 32 && composerImpl3.changed(imeOptions)) || (i15 & 48) == 32);
                                rememberedValue8 = composerImpl.rememberedValue();
                                if (z8) {
                                }
                                neverEqualPolicy7 = neverEqualPolicy6;
                                textFieldSelectionManager5 = textFieldSelectionManager4;
                                i23 = i22;
                                legacyTextFieldState5 = legacyTextFieldState4;
                                mutableState2 = mutableState;
                                final FocusRequester focusRequester82 = focusRequester3;
                                Function1 function172 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1$1

                                    /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1$1$6, reason: invalid class name */
                                    public final class AnonymousClass6 extends Lambda implements Function0 {
                                        public final /* synthetic */ Object $focusRequester;
                                        public final /* synthetic */ int $r8$classId = 0;
                                        public final /* synthetic */ boolean $readOnly;
                                        public final /* synthetic */ Object $state;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        public AnonymousClass6(LegacyTextFieldState legacyTextFieldState, FocusRequester focusRequester, boolean z) {
                                            super(0);
                                            this.$state = legacyTextFieldState;
                                            this.$focusRequester = focusRequester;
                                            this.$readOnly = z;
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            SoftwareKeyboardController softwareKeyboardController;
                                            switch (this.$r8$classId) {
                                                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                    LegacyTextFieldState legacyTextFieldState = (LegacyTextFieldState) this.$state;
                                                    if (!legacyTextFieldState.getHasFocus()) {
                                                        ((FocusRequester) this.$focusRequester).focus$ui_release();
                                                    } else if (!this.$readOnly && (softwareKeyboardController = legacyTextFieldState.keyboardController) != null) {
                                                        ((DelegatingSoftwareKeyboardController) softwareKeyboardController).show();
                                                    }
                                                    return Boolean.TRUE;
                                                default:
                                                    if (this.$readOnly) {
                                                        SavedStateRegistry savedStateRegistry = (SavedStateRegistry) this.$state;
                                                        savedStateRegistry.getClass();
                                                        String key = (String) this.$focusRequester;
                                                        Intrinsics.checkNotNullParameter(key, "key");
                                                        savedStateRegistry.components.remove(key);
                                                    }
                                                    return Unit.INSTANCE;
                                            }
                                        }

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        public AnonymousClass6(boolean z, SavedStateRegistry savedStateRegistry, String str) {
                                            super(0);
                                            this.$readOnly = z;
                                            this.$state = savedStateRegistry;
                                            this.$focusRequester = str;
                                        }
                                    }

                                    /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1$1$7, reason: invalid class name */
                                    public final class AnonymousClass7 extends Lambda implements Function0 {
                                        public final /* synthetic */ TextFieldSelectionManager $manager;
                                        public final /* synthetic */ int $r8$classId;

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        public /* synthetic */ AnonymousClass7(TextFieldSelectionManager textFieldSelectionManager, int i) {
                                            super(0);
                                            this.$r8$classId = i;
                                            this.$manager = textFieldSelectionManager;
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            switch (this.$r8$classId) {
                                                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                    this.$manager.enterSelectionMode$foundation_release(true);
                                                    break;
                                                case 1:
                                                    this.$manager.paste$foundation_release();
                                                    break;
                                                case 2:
                                                    this.$manager.copy$foundation_release(true);
                                                    break;
                                                case 3:
                                                    this.$manager.cut$foundation_release();
                                                    break;
                                                case 4:
                                                    TextFieldSelectionManager textFieldSelectionManager = this.$manager;
                                                    textFieldSelectionManager.copy$foundation_release(true);
                                                    textFieldSelectionManager.hideSelectionToolbar$foundation_release();
                                                    break;
                                                case OffsetKt.Right /* 5 */:
                                                    TextFieldSelectionManager textFieldSelectionManager2 = this.$manager;
                                                    textFieldSelectionManager2.cut$foundation_release();
                                                    textFieldSelectionManager2.hideSelectionToolbar$foundation_release();
                                                    break;
                                                case OffsetKt.End /* 6 */:
                                                    TextFieldSelectionManager textFieldSelectionManager3 = this.$manager;
                                                    textFieldSelectionManager3.paste$foundation_release();
                                                    textFieldSelectionManager3.hideSelectionToolbar$foundation_release();
                                                    break;
                                                default:
                                                    this.$manager.selectAll$foundation_release();
                                                    break;
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj13) {
                                        String str;
                                        LegacyTextFieldState legacyTextFieldState92;
                                        boolean z12;
                                        int i382 = 3;
                                        SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj13;
                                        TransformedText transformedText4 = TransformedText.this;
                                        KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
                                        SemanticsPropertyKey semanticsPropertyKey2 = SemanticsProperties.EditableText;
                                        KProperty[] kPropertyArr2 = SemanticsPropertiesKt.$$delegatedProperties;
                                        KProperty kProperty = kPropertyArr2[16];
                                        semanticsPropertyKey2.setValue(semanticsConfiguration, transformedText4.text);
                                        TextFieldValue textFieldValue3 = textFieldValue;
                                        SemanticsPropertyKey semanticsPropertyKey22 = SemanticsProperties.TextSelectionRange;
                                        KProperty kProperty2 = kPropertyArr2[17];
                                        long j6 = textFieldValue3.selection;
                                        semanticsPropertyKey22.setValue(semanticsConfiguration, new TextRange(j6));
                                        Unit unit22 = Unit.INSTANCE;
                                        boolean z13 = z2;
                                        if (!z13) {
                                            semanticsConfiguration.set(SemanticsProperties.Disabled, unit22);
                                        }
                                        boolean z14 = z3;
                                        boolean z15 = z13 && !z14;
                                        SemanticsPropertyKey semanticsPropertyKey3 = SemanticsProperties.IsEditable;
                                        KProperty kProperty3 = kPropertyArr2[23];
                                        semanticsPropertyKey3.setValue(semanticsConfiguration, Boolean.valueOf(z15));
                                        LegacyTextFieldState legacyTextFieldState102 = legacyTextFieldState4;
                                        semanticsConfiguration.set(SemanticsActions.GetTextLayoutResult, new AccessibilityAction(null, new LegacyTextFieldState$onValueChange$1(legacyTextFieldState102, i382)));
                                        if (z15) {
                                            semanticsConfiguration.set(SemanticsActions.SetText, new AccessibilityAction(null, new LegacyTextFieldState$onValueChange$1(legacyTextFieldState102, semanticsConfiguration)));
                                            str = null;
                                            legacyTextFieldState92 = legacyTextFieldState102;
                                            z12 = z14;
                                            semanticsConfiguration.set(SemanticsActions.InsertTextAtCursor, new AccessibilityAction(null, new SheetState$Companion$Saver$2(z3, z2, legacyTextFieldState102, semanticsConfiguration, textFieldValue3)));
                                        } else {
                                            str = null;
                                            legacyTextFieldState92 = legacyTextFieldState102;
                                            z12 = z14;
                                        }
                                        FabPlacement fabPlacement9 = fabPlacement6;
                                        TextFieldSelectionManager textFieldSelectionManager112 = textFieldSelectionManager5;
                                        semanticsConfiguration.set(SemanticsActions.SetSelection, new AccessibilityAction(str, new ContextMenuScope$item$1(fabPlacement9, z2, textFieldValue3, textFieldSelectionManager112, legacyTextFieldState92)));
                                        ImeOptions imeOptions3 = imeOptions;
                                        int i392 = imeOptions3.imeAction;
                                        LegacyTextFieldState legacyTextFieldState11 = legacyTextFieldState92;
                                        Recomposer$performRecompose$1$1 recomposer$performRecompose$1$1 = new Recomposer$performRecompose$1$1(legacyTextFieldState11, 6, imeOptions3);
                                        semanticsConfiguration.set(SemanticsProperties.ImeAction, new ImeAction(i392));
                                        semanticsConfiguration.set(SemanticsActions.OnImeAction, new AccessibilityAction(str, recomposer$performRecompose$1$1));
                                        semanticsConfiguration.set(SemanticsActions.OnClick, new AccessibilityAction(str, new AnonymousClass6(legacyTextFieldState11, focusRequester82, z12)));
                                        semanticsConfiguration.set(SemanticsActions.OnLongClick, new AccessibilityAction(str, new AnonymousClass7(textFieldSelectionManager112, 0)));
                                        if (!TextRange.m521getCollapsedimpl(j6)) {
                                            semanticsConfiguration.set(SemanticsActions.CopyText, new AccessibilityAction(str, new AnonymousClass7(textFieldSelectionManager112, 2)));
                                            if (z13 && !z12) {
                                                semanticsConfiguration.set(SemanticsActions.CutText, new AccessibilityAction(str, new AnonymousClass7(textFieldSelectionManager112, 3)));
                                            }
                                        }
                                        if (z13 && !z12) {
                                            semanticsConfiguration.set(SemanticsActions.PasteText, new AccessibilityAction(str, new AnonymousClass7(textFieldSelectionManager112, 1)));
                                        }
                                        return unit22;
                                    }
                                };
                                composerImpl3.updateRememberedValue(function172);
                                rememberedValue8 = function172;
                                Modifier semantics2 = SemanticsModifierKt.semantics(companion, true, (Function1) rememberedValue8);
                                NeverEqualPolicy neverEqualPolicy92 = neverEqualPolicy7;
                                if (z2) {
                                }
                                float f2 = TextFieldCursorKt.DefaultCursorThickness;
                                if (z9) {
                                }
                                changedInstance6 = composerImpl3.changedInstance(textFieldSelectionManager6);
                                Object rememberedValue202 = composerImpl.rememberedValue();
                                if (changedInstance6) {
                                }
                                i24 = 0;
                                CoreTextFieldKt$CoreTextField$3$1 coreTextFieldKt$CoreTextField$3$12 = new CoreTextFieldKt$CoreTextField$3$1(textFieldSelectionManager6, i24);
                                composerImpl3.updateRememberedValue(coreTextFieldKt$CoreTextField$3$12);
                                obj4 = coreTextFieldKt$CoreTextField$3$12;
                                AnchoredGroupPath.DisposableEffect(textFieldSelectionManager6, (Function1) obj4, composerImpl3);
                                TextInputService textInputService92 = textInputService5;
                                int i382 = (composerImpl3.changedInstance(legacyTextFieldState5) ? 1 : 0) | (composerImpl3.changedInstance(textInputService92) ? 1 : 0) | (i21 != 4 ? 1 : i24);
                                i25 = i23;
                                i26 = i382 | (((i25 > 32 || !composerImpl3.changed(imeOptions)) && (i15 & 48) != 32) ? i24 : 1);
                                rememberedValue9 = composerImpl.rememberedValue();
                                if (i26 == 0) {
                                }
                                i27 = i25;
                                imeOptions2 = imeOptions;
                                i28 = i24;
                                Animatable$runAnimation$2.AnonymousClass1 anonymousClass12 = new Animatable$runAnimation$2.AnonymousClass1(legacyTextFieldState5, textInputService92, textFieldValue, imeOptions, 3);
                                composerImpl3.updateRememberedValue(anonymousClass12);
                                rememberedValue9 = anonymousClass12;
                                AnchoredGroupPath.DisposableEffect(imeOptions2, (Function1) rememberedValue9, composerImpl3);
                                if (i != 1) {
                                }
                                final int i392 = imeOptions2.imeAction;
                                final LegacyTextFieldState$onValueChange$1 legacyTextFieldState$onValueChange$122 = legacyTextFieldState5.onValueChange;
                                final LegacyTextFieldState legacyTextFieldState92 = legacyTextFieldState5;
                                final TextFieldSelectionManager textFieldSelectionManager112 = textFieldSelectionManager6;
                                final TextFieldSelectionManager textFieldSelectionManager122 = textFieldSelectionManager6;
                                final UndoManager undoManager42 = undoManager2;
                                Modifier composed2 = Actual_jvmKt.composed(companion, new Function3() { // from class: androidx.compose.foundation.text.TextFieldKeyInputKt$textFieldKeyInput$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj13, Object obj14, Object obj15) {
                                        ComposerImpl composerImpl4 = (ComposerImpl) obj14;
                                        ((Number) obj15).intValue();
                                        composerImpl4.startReplaceGroup(851809892);
                                        Object rememberedValue21 = composerImpl4.rememberedValue();
                                        NeverEqualPolicy neverEqualPolicy10 = Composer$Companion.Empty;
                                        if (rememberedValue21 == neverEqualPolicy10) {
                                            rememberedValue21 = new TextPreparedSelectionState();
                                            composerImpl4.updateRememberedValue(rememberedValue21);
                                        }
                                        TextPreparedSelectionState textPreparedSelectionState = (TextPreparedSelectionState) rememberedValue21;
                                        Object rememberedValue22 = composerImpl4.rememberedValue();
                                        if (rememberedValue22 == neverEqualPolicy10) {
                                            rememberedValue22 = new DeadKeyCombiner();
                                            composerImpl4.updateRememberedValue(rememberedValue22);
                                        }
                                        LegacyTextFieldState legacyTextFieldState102 = LegacyTextFieldState.this;
                                        TextFieldSelectionManager textFieldSelectionManager13 = textFieldSelectionManager112;
                                        TextFieldValue textFieldValue3 = textFieldValue;
                                        FabPlacement fabPlacement9 = fabPlacement6;
                                        UndoManager undoManager5 = undoManager42;
                                        TextFieldKeyInput textFieldKeyInput = new TextFieldKeyInput(legacyTextFieldState102, textFieldSelectionManager13, textFieldValue3, z11, r5, textPreparedSelectionState, fabPlacement9, undoManager5, (DeadKeyCombiner) rememberedValue22, legacyTextFieldState$onValueChange$122, i392);
                                        Modifier.Companion companion42 = Modifier.Companion.$$INSTANCE;
                                        boolean changedInstance10 = composerImpl4.changedInstance(textFieldKeyInput);
                                        Object rememberedValue23 = composerImpl4.rememberedValue();
                                        if (changedInstance10 || rememberedValue23 == neverEqualPolicy10) {
                                            rememberedValue23 = new DSPHomeViewKt$GainCard$1$2$1(1, textFieldKeyInput, TextFieldKeyInput.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0, 1);
                                            composerImpl4.updateRememberedValue(rememberedValue23);
                                        }
                                        Modifier onKeyEvent = KeyEventType.onKeyEvent(companion42, (Function1) ((FunctionReferenceImpl) rememberedValue23));
                                        composerImpl4.end(false);
                                        return onKeyEvent;
                                    }
                                });
                                boolean booleanValue2 = ((Boolean) mutableState2.getValue()).booleanValue();
                                AndroidLegacyPlatformTextInputServiceAdapter androidLegacyPlatformTextInputServiceAdapter42 = androidLegacyPlatformTextInputServiceAdapter;
                                i29 = (composerImpl3.changedInstance(legacyTextFieldState5) ? 1 : 0) | (((i27 > 32 || !composerImpl3.changed(imeOptions2)) && (i15 & 48) != 32) ? i28 : 1) | (composerImpl3.changedInstance(androidLegacyPlatformTextInputServiceAdapter42) ? 1 : 0);
                                rememberedValue10 = composerImpl.rememberedValue();
                                if (i29 == 0) {
                                }
                                AndroidDialog_androidKt$Dialog$2$1 androidDialog_androidKt$Dialog$2$12 = new AndroidDialog_androidKt$Dialog$2$1(legacyTextFieldState5, focusRequester3, imeOptions, androidLegacyPlatformTextInputServiceAdapter42, 2);
                                composerImpl3.updateRememberedValue(androidDialog_androidKt$Dialog$2$12);
                                rememberedValue10 = androidDialog_androidKt$Dialog$2$12;
                                Modifier then22 = KeyEventType.onPreviewKeyEvent(KeyEventType.onPreviewKeyEvent(HandwritingGesture_androidKt.legacyTextInputAdapter(modifier, androidLegacyPlatformTextInputServiceAdapter42, legacyTextFieldState5, textFieldSelectionManager122).then(StylusHandwritingKt.stylusHandwriting((Function0) rememberedValue10, booleanValue2)).then(modifier2), new ScaffoldKt$Scaffold$1$1(focusOwner2, 21, legacyTextFieldState5)), new ScaffoldKt$Scaffold$1$1(legacyTextFieldState5, 20, textFieldSelectionManager122)).then(composed2);
                                final TextFieldScrollerPosition textFieldScrollerPosition32 = textFieldScrollerPosition;
                                Modifier onGloballyPositioned22 = LayoutIdKt.onGloballyPositioned(Actual_jvmKt.composed(then22, new Function3() { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj13, Object obj14, Object obj15) {
                                        ComposerImpl composerImpl4 = (ComposerImpl) obj14;
                                        ((Number) obj15).intValue();
                                        composerImpl4.startReplaceGroup(805428266);
                                        boolean z12 = composerImpl4.consume(CompositionLocalsKt.LocalLayoutDirection) == LayoutDirection.Rtl;
                                        final TextFieldScrollerPosition textFieldScrollerPosition4 = TextFieldScrollerPosition.this;
                                        boolean z13 = ((Orientation) textFieldScrollerPosition4.orientation$delegate.getValue()) == Orientation.Vertical || !z12;
                                        boolean changed4 = composerImpl4.changed(textFieldScrollerPosition4);
                                        Object rememberedValue21 = composerImpl4.rememberedValue();
                                        Object obj16 = Composer$Companion.Empty;
                                        if (changed4 || rememberedValue21 == obj16) {
                                            rememberedValue21 = new Recomposer$effectJob$1$1(17, textFieldScrollerPosition4);
                                            composerImpl4.updateRememberedValue(rememberedValue21);
                                        }
                                        MutableState rememberUpdatedState2 = AnchoredGroupPath.rememberUpdatedState((Function1) rememberedValue21, composerImpl4);
                                        Object rememberedValue22 = composerImpl4.rememberedValue();
                                        if (rememberedValue22 == obj16) {
                                            Object defaultScrollableState = new DefaultScrollableState(new DraggableKt$rememberDraggableState$1$1(rememberUpdatedState2, 1));
                                            composerImpl4.updateRememberedValue(defaultScrollableState);
                                            rememberedValue22 = defaultScrollableState;
                                        }
                                        final ScrollableState scrollableState = (ScrollableState) rememberedValue22;
                                        boolean changed5 = composerImpl4.changed(scrollableState) | composerImpl4.changed(textFieldScrollerPosition4);
                                        Object rememberedValue23 = composerImpl4.rememberedValue();
                                        if (changed5 || rememberedValue23 == obj16) {
                                            rememberedValue23 = new ScrollableState(textFieldScrollerPosition4) { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1
                                                public final DerivedSnapshotState canScrollBackward$delegate;
                                                public final DerivedSnapshotState canScrollForward$delegate;

                                                {
                                                    final int i40 = 0;
                                                    this.canScrollForward$delegate = AnchoredGroupPath.derivedStateOf(new Function0() { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$canScrollForward$2
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        {
                                                            super(0);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            switch (i40) {
                                                                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                                    TextFieldScrollerPosition textFieldScrollerPosition5 = textFieldScrollerPosition4;
                                                                    return Boolean.valueOf(textFieldScrollerPosition5.offset$delegate.getFloatValue() < textFieldScrollerPosition5.maximum$delegate.getFloatValue());
                                                                default:
                                                                    return Boolean.valueOf(textFieldScrollerPosition4.offset$delegate.getFloatValue() > 0.0f);
                                                            }
                                                        }
                                                    });
                                                    final int i41 = 1;
                                                    this.canScrollBackward$delegate = AnchoredGroupPath.derivedStateOf(new Function0() { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$canScrollForward$2
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        {
                                                            super(0);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            switch (i41) {
                                                                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                                    TextFieldScrollerPosition textFieldScrollerPosition5 = textFieldScrollerPosition4;
                                                                    return Boolean.valueOf(textFieldScrollerPosition5.offset$delegate.getFloatValue() < textFieldScrollerPosition5.maximum$delegate.getFloatValue());
                                                                default:
                                                                    return Boolean.valueOf(textFieldScrollerPosition4.offset$delegate.getFloatValue() > 0.0f);
                                                            }
                                                        }
                                                    });
                                                }

                                                @Override // androidx.compose.foundation.gestures.ScrollableState
                                                public final float dispatchRawDelta(float f22) {
                                                    return ScrollableState.this.dispatchRawDelta(f22);
                                                }

                                                @Override // androidx.compose.foundation.gestures.ScrollableState
                                                public final boolean getCanScrollBackward() {
                                                    return ((Boolean) this.canScrollBackward$delegate.getValue()).booleanValue();
                                                }

                                                @Override // androidx.compose.foundation.gestures.ScrollableState
                                                public final boolean getCanScrollForward() {
                                                    return ((Boolean) this.canScrollForward$delegate.getValue()).booleanValue();
                                                }

                                                @Override // androidx.compose.foundation.gestures.ScrollableState
                                                public final boolean isScrollInProgress() {
                                                    return ScrollableState.this.isScrollInProgress();
                                                }

                                                @Override // androidx.compose.foundation.gestures.ScrollableState
                                                public final Object scroll(MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
                                                    return ScrollableState.this.scroll(mutatePriority, function2, continuation);
                                                }
                                            };
                                            composerImpl4.updateRememberedValue(rememberedValue23);
                                        }
                                        Modifier scrollable = ScrollableKt.scrollable(Modifier.Companion.$$INSTANCE, (TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1) rememberedValue23, (Orientation) textFieldScrollerPosition4.orientation$delegate.getValue(), null, z2 && textFieldScrollerPosition4.maximum$delegate.getFloatValue() != 0.0f, z13, null, mutableInteractionSourceImpl, null);
                                        composerImpl4.end(false);
                                        return scrollable;
                                    }
                                }).then(modifier3).then(semantics2), new LegacyTextFieldState$onValueChange$1(legacyTextFieldState5, 1));
                                if (z2) {
                                    i28 = 1;
                                }
                                if (i28 != 0) {
                                }
                                final LegacyTextFieldState legacyTextFieldState102 = legacyTextFieldState5;
                                final Modifier companion42 = companion2;
                                final BringIntoViewRequesterImpl bringIntoViewRequesterImpl42 = bringIntoViewRequesterImpl;
                                final boolean r152 = i28;
                                CoreTextFieldRootBox(onGloballyPositioned22, textFieldSelectionManager122, ThreadMap_jvmKt.rememberComposableLambda(-374338080, new Function2() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj13, Object obj14) {
                                        ComposerImpl composerImpl4 = (ComposerImpl) obj13;
                                        if ((((Number) obj14).intValue() & 3) == 2 && composerImpl4.getSkipping()) {
                                            composerImpl4.skipToGroupEnd();
                                        } else {
                                            final LegacyTextFieldState legacyTextFieldState11 = legacyTextFieldState102;
                                            final TextFieldValue textFieldValue3 = textFieldValue;
                                            final TextFieldSelectionManager textFieldSelectionManager13 = textFieldSelectionManager122;
                                            final FabPlacement fabPlacement9 = fabPlacement6;
                                            final Density density4 = density2;
                                            final TextStyle textStyle2 = textStyle;
                                            final int i40 = i2;
                                            final int i41 = i;
                                            final TextFieldScrollerPosition textFieldScrollerPosition4 = textFieldScrollerPosition32;
                                            final ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0 viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda02 = viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
                                            final Modifier modifier4 = companion42;
                                            final Modifier modifier5 = drawBehind2;
                                            final Modifier modifier6 = onGloballyPositioned3;
                                            final Modifier modifier7 = companion;
                                            final BringIntoViewRequesterImpl bringIntoViewRequesterImpl5 = bringIntoViewRequesterImpl42;
                                            final boolean z12 = r152;
                                            final boolean z13 = z3;
                                            final Function1 function18 = function12;
                                            Function3.this.invoke(ThreadMap_jvmKt.rememberComposableLambda(2032502107, new Function2() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(2);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj15, Object obj16) {
                                                    Modifier verticalScrollLayoutModifier;
                                                    ComposerImpl composerImpl5 = (ComposerImpl) obj15;
                                                    if ((((Number) obj16).intValue() & 3) == 2 && composerImpl5.getSkipping()) {
                                                        composerImpl5.skipToGroupEnd();
                                                    } else {
                                                        Modifier.Companion companion5 = Modifier.Companion.$$INSTANCE;
                                                        final LegacyTextFieldState legacyTextFieldState12 = LegacyTextFieldState.this;
                                                        Modifier m99heightInVpY3zN4$default = SizeKt.m99heightInVpY3zN4$default(companion5, ((Dp) legacyTextFieldState12.minHeightForSingleLineField$delegate.getValue()).value, 0.0f, 2);
                                                        final int i42 = i40;
                                                        final int i43 = i41;
                                                        final TextStyle textStyle3 = textStyle2;
                                                        Modifier composed22 = Actual_jvmKt.composed(m99heightInVpY3zN4$default, new Function3() { // from class: androidx.compose.foundation.text.HeightInLinesModifierKt$heightInLines$2
                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            {
                                                                super(3);
                                                            }

                                                            @Override // kotlin.jvm.functions.Function3
                                                            public final Object invoke(Object obj17, Object obj18, Object obj19) {
                                                                ComposerImpl composerImpl6 = (ComposerImpl) obj18;
                                                                ((Number) obj19).intValue();
                                                                composerImpl6.startReplaceGroup(408240218);
                                                                int i44 = i42;
                                                                int i45 = i43;
                                                                BasicTextKt.validateMinMaxLines(i44, i45);
                                                                Modifier.Companion companion6 = Modifier.Companion.$$INSTANCE;
                                                                if (i44 == 1 && i45 == Integer.MAX_VALUE) {
                                                                    composerImpl6.end(false);
                                                                    return companion6;
                                                                }
                                                                Density density5 = (Density) composerImpl6.consume(CompositionLocalsKt.LocalDensity);
                                                                FontFamily.Resolver resolver3 = (FontFamily.Resolver) composerImpl6.consume(CompositionLocalsKt.LocalFontFamilyResolver);
                                                                LayoutDirection layoutDirection = (LayoutDirection) composerImpl6.consume(CompositionLocalsKt.LocalLayoutDirection);
                                                                TextStyle textStyle4 = textStyle3;
                                                                boolean changed4 = composerImpl6.changed(textStyle4) | composerImpl6.changed(layoutDirection);
                                                                Object rememberedValue21 = composerImpl6.rememberedValue();
                                                                NeverEqualPolicy neverEqualPolicy10 = Composer$Companion.Empty;
                                                                if (changed4 || rememberedValue21 == neverEqualPolicy10) {
                                                                    rememberedValue21 = TsUtil.resolveDefaults(textStyle4, layoutDirection);
                                                                    composerImpl6.updateRememberedValue(rememberedValue21);
                                                                }
                                                                TextStyle textStyle5 = (TextStyle) rememberedValue21;
                                                                boolean changed5 = composerImpl6.changed(resolver3) | composerImpl6.changed(textStyle5);
                                                                Object rememberedValue22 = composerImpl6.rememberedValue();
                                                                if (changed5 || rememberedValue22 == neverEqualPolicy10) {
                                                                    SpanStyle spanStyle = textStyle5.spanStyle;
                                                                    FontFamily fontFamily = spanStyle.fontFamily;
                                                                    FontWeight fontWeight = spanStyle.fontWeight;
                                                                    if (fontWeight == null) {
                                                                        fontWeight = FontWeight.Normal;
                                                                    }
                                                                    FontStyle fontStyle = spanStyle.fontStyle;
                                                                    int i46 = fontStyle != null ? fontStyle.value : 0;
                                                                    FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                                                                    rememberedValue22 = ((FontFamilyResolverImpl) resolver3).m537resolveDPcqOEQ(fontFamily, fontWeight, i46, fontSynthesis != null ? fontSynthesis.value : 1);
                                                                    composerImpl6.updateRememberedValue(rememberedValue22);
                                                                }
                                                                State state = (State) rememberedValue22;
                                                                boolean changed6 = composerImpl6.changed(state.getValue()) | composerImpl6.changed(density5) | composerImpl6.changed(resolver3) | composerImpl6.changed(textStyle4) | composerImpl6.changed(layoutDirection);
                                                                Object rememberedValue23 = composerImpl6.rememberedValue();
                                                                if (changed6 || rememberedValue23 == neverEqualPolicy10) {
                                                                    rememberedValue23 = Integer.valueOf((int) (TextFieldDelegateKt.computeSizeForDefaultText(textStyle5, density5, resolver3, TextFieldDelegateKt.EmptyTextReplacement, 1) & 4294967295L));
                                                                    composerImpl6.updateRememberedValue(rememberedValue23);
                                                                }
                                                                int intValue = ((Number) rememberedValue23).intValue();
                                                                boolean changed7 = composerImpl6.changed(textStyle4) | composerImpl6.changed(density5) | composerImpl6.changed(resolver3) | composerImpl6.changed(layoutDirection) | composerImpl6.changed(state.getValue());
                                                                Object rememberedValue24 = composerImpl6.rememberedValue();
                                                                if (changed7 || rememberedValue24 == neverEqualPolicy10) {
                                                                    StringBuilder sb = new StringBuilder();
                                                                    String str = TextFieldDelegateKt.EmptyTextReplacement;
                                                                    sb.append(str);
                                                                    sb.append('\n');
                                                                    sb.append(str);
                                                                    rememberedValue24 = Integer.valueOf((int) (TextFieldDelegateKt.computeSizeForDefaultText(textStyle5, density5, resolver3, sb.toString(), 2) & 4294967295L));
                                                                    composerImpl6.updateRememberedValue(rememberedValue24);
                                                                }
                                                                int intValue2 = ((Number) rememberedValue24).intValue() - intValue;
                                                                Integer valueOf = i44 == 1 ? null : Integer.valueOf(((i44 - 1) * intValue2) + intValue);
                                                                Integer valueOf2 = i45 != Integer.MAX_VALUE ? Integer.valueOf(((i45 - 1) * intValue2) + intValue) : null;
                                                                Modifier m98heightInVpY3zN4 = SizeKt.m98heightInVpY3zN4(companion6, valueOf != null ? density5.mo56toDpu2uoSUM(valueOf.intValue()) : Float.NaN, valueOf2 != null ? density5.mo56toDpu2uoSUM(valueOf2.intValue()) : Float.NaN);
                                                                composerImpl6.end(false);
                                                                return m98heightInVpY3zN4;
                                                            }
                                                        });
                                                        boolean changedInstance10 = composerImpl5.changedInstance(legacyTextFieldState12);
                                                        Object rememberedValue21 = composerImpl5.rememberedValue();
                                                        if (changedInstance10 || rememberedValue21 == Composer$Companion.Empty) {
                                                            rememberedValue21 = new Pending$keyMap$2(10, legacyTextFieldState12);
                                                            composerImpl5.updateRememberedValue(rememberedValue21);
                                                        }
                                                        Function0 function0 = (Function0) rememberedValue21;
                                                        TextFieldScrollerPosition textFieldScrollerPosition5 = textFieldScrollerPosition4;
                                                        Orientation orientation2 = (Orientation) textFieldScrollerPosition5.orientation$delegate.getValue();
                                                        final TextFieldValue textFieldValue4 = textFieldValue3;
                                                        int i44 = TextRange.$r8$clinit;
                                                        long j6 = textFieldValue4.selection;
                                                        int i45 = (int) (j6 >> 32);
                                                        long j7 = textFieldScrollerPosition5.previousSelection;
                                                        if (i45 == ((int) (j7 >> 32)) && (i45 = (int) (j6 & 4294967295L)) == ((int) (4294967295L & j7))) {
                                                            i45 = TextRange.m524getMinimpl(j6);
                                                        }
                                                        textFieldScrollerPosition5.previousSelection = j6;
                                                        TransformedText filterWithValidation2 = BasicTextKt.filterWithValidation(viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda02, textFieldValue4.annotatedString);
                                                        int ordinal = orientation2.ordinal();
                                                        if (ordinal == 0) {
                                                            verticalScrollLayoutModifier = new VerticalScrollLayoutModifier(textFieldScrollerPosition5, i45, filterWithValidation2, function0);
                                                        } else {
                                                            if (ordinal != 1) {
                                                                throw new HttpException();
                                                            }
                                                            verticalScrollLayoutModifier = new HorizontalScrollLayoutModifier(textFieldScrollerPosition5, i45, filterWithValidation2, function0);
                                                        }
                                                        Modifier bringIntoViewRequester = ScrollIntoView.bringIntoViewRequester(Actual_jvmKt.composed(ClipKt.clipToBounds(composed22).then(verticalScrollLayoutModifier).then(modifier4).then(modifier5), new TextFieldSizeKt$textFieldMinSize$1(0, textStyle3)).then(modifier6).then(modifier7), bringIntoViewRequesterImpl5);
                                                        final FabPlacement fabPlacement10 = fabPlacement9;
                                                        final TextFieldSelectionManager textFieldSelectionManager14 = textFieldSelectionManager13;
                                                        final Density density5 = density4;
                                                        final int i46 = i41;
                                                        final boolean z14 = z12;
                                                        final boolean z15 = z13;
                                                        final Function1 function19 = function18;
                                                        SimpleLayoutKt.SimpleLayout(bringIntoViewRequester, ThreadMap_jvmKt.rememberComposableLambda(-363167407, new Function2() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.5.1.1
                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            {
                                                                super(2);
                                                            }

                                                            /* JADX WARN: Code restructure failed: missing block: B:22:0x0095, code lost:
                                                            
                                                                if (r2 != false) goto L26;
                                                             */
                                                            @Override // kotlin.jvm.functions.Function2
                                                            /*
                                                                Code decompiled incorrectly, please refer to instructions dump.
                                                            */
                                                            public final Object invoke(Object obj17, Object obj18) {
                                                                ComposerImpl composerImpl6 = (ComposerImpl) obj17;
                                                                if ((((Number) obj18).intValue() & 3) == 2 && composerImpl6.getSkipping()) {
                                                                    composerImpl6.skipToGroupEnd();
                                                                } else {
                                                                    final TextFieldValue textFieldValue5 = textFieldValue4;
                                                                    final FabPlacement fabPlacement11 = fabPlacement10;
                                                                    final LegacyTextFieldState legacyTextFieldState13 = legacyTextFieldState12;
                                                                    final Density density6 = density5;
                                                                    final int i47 = i46;
                                                                    final Function1 function110 = function19;
                                                                    MeasurePolicy measurePolicy = new MeasurePolicy() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.5.1.1.2
                                                                        @Override // androidx.compose.ui.layout.MeasurePolicy
                                                                        public final int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i48) {
                                                                            LegacyTextFieldState legacyTextFieldState14 = LegacyTextFieldState.this;
                                                                            legacyTextFieldState14.textDelegate.layoutIntrinsics(intrinsicMeasureScope.getLayoutDirection());
                                                                            Request.Builder builder2 = legacyTextFieldState14.textDelegate.paragraphIntrinsics;
                                                                            if (builder2 != null) {
                                                                                return BasicTextKt.ceilToIntPx(builder2.getMaxIntrinsicWidth());
                                                                            }
                                                                            throw new IllegalStateException("layoutIntrinsics must be called first");
                                                                        }

                                                                        /* JADX WARN: Removed duplicated region for block: B:40:0x01f1  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:46:0x0221  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:50:0x022d  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:52:0x0218  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:68:0x0140  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:75:0x0156  */
                                                                        /* JADX WARN: Removed duplicated region for block: B:87:0x0272  */
                                                                        @Override // androidx.compose.ui.layout.MeasurePolicy
                                                                        /* renamed from: measure-3p2s80s */
                                                                        /*
                                                                            Code decompiled incorrectly, please refer to instructions dump.
                                                                        */
                                                                        public final MeasureResult mo12measure3p2s80s(MeasureScope measureScope, List list, long j8) {
                                                                            boolean z16;
                                                                            TextLayoutResultProxy textLayoutResultProxy;
                                                                            TextLayoutResult textLayoutResult;
                                                                            LegacyTextFieldState legacyTextFieldState14;
                                                                            int m567getMinWidthimpl;
                                                                            int m565getMaxWidthimpl;
                                                                            Request.Builder builder2;
                                                                            TextLayoutResult textLayoutResult2;
                                                                            AnonymousClass2 anonymousClass2;
                                                                            LegacyTextFieldState legacyTextFieldState15;
                                                                            LegacyTextFieldState legacyTextFieldState16 = LegacyTextFieldState.this;
                                                                            Snapshot currentThreadSnapshot = SnapshotIdSetKt.getCurrentThreadSnapshot();
                                                                            Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
                                                                            Snapshot makeCurrentNonObservable = SnapshotIdSetKt.makeCurrentNonObservable(currentThreadSnapshot);
                                                                            try {
                                                                                TextLayoutResultProxy layoutResult = legacyTextFieldState16.getLayoutResult();
                                                                                TextLayoutResult textLayoutResult3 = layoutResult != null ? layoutResult.value : null;
                                                                                TextDelegate textDelegate2 = legacyTextFieldState16.textDelegate;
                                                                                LayoutDirection layoutDirection = measureScope.getLayoutDirection();
                                                                                int i48 = textDelegate2.overflow;
                                                                                boolean z17 = textDelegate2.softWrap;
                                                                                int i49 = textDelegate2.maxLines;
                                                                                if (textLayoutResult3 != null) {
                                                                                    MultiParagraph multiParagraph = textLayoutResult3.multiParagraph;
                                                                                    if (!multiParagraph.intrinsics.getHasStaleResolvedFonts()) {
                                                                                        TextLayoutInput textLayoutInput = textLayoutResult3.layoutInput;
                                                                                        if (Intrinsics.areEqual(textLayoutInput.text, textDelegate2.text) && textLayoutInput.style.hasSameLayoutAffectingAttributes(textDelegate2.style) && Intrinsics.areEqual(textLayoutInput.placeholders, textDelegate2.placeholders) && textLayoutInput.maxLines == i49 && textLayoutInput.softWrap == z17 && WindowCompat.m608equalsimpl0$1(textLayoutInput.overflow, i48) && Intrinsics.areEqual(textLayoutInput.density, textDelegate2.density) && textLayoutInput.layoutDirection == layoutDirection && Intrinsics.areEqual(textLayoutInput.fontFamilyResolver, textDelegate2.fontFamilyResolver)) {
                                                                                            int m567getMinWidthimpl2 = Constraints.m567getMinWidthimpl(j8);
                                                                                            z16 = z17;
                                                                                            long j9 = textLayoutInput.constraints;
                                                                                            if (m567getMinWidthimpl2 == Constraints.m567getMinWidthimpl(j9) && ((!z16 && !WindowCompat.m608equalsimpl0$1(i48, 2)) || (Constraints.m565getMaxWidthimpl(j8) == Constraints.m565getMaxWidthimpl(j9) && Constraints.m564getMaxHeightimpl(j8) == Constraints.m564getMaxHeightimpl(j9)))) {
                                                                                                legacyTextFieldState14 = legacyTextFieldState16;
                                                                                                textLayoutResult = textLayoutResult3;
                                                                                                textLayoutResultProxy = layoutResult;
                                                                                                textLayoutResult2 = new TextLayoutResult(new TextLayoutInput(textLayoutInput.text, textDelegate2.style, textLayoutInput.placeholders, textLayoutInput.maxLines, textLayoutInput.softWrap, textLayoutInput.overflow, textLayoutInput.density, textLayoutInput.layoutDirection, textLayoutInput.fontFamilyResolver, j8), multiParagraph, MathKt.m715constrain4WqzIAM(j8, IntSizeKt.IntSize(BasicTextKt.ceilToIntPx(multiParagraph.width), BasicTextKt.ceilToIntPx(multiParagraph.height))));
                                                                                                long j102 = textLayoutResult2.size;
                                                                                                Integer valueOf3 = Integer.valueOf((int) (j102 >> 32));
                                                                                                Integer valueOf22 = Integer.valueOf((int) (j102 & 4294967295L));
                                                                                                int intValue3 = valueOf3.intValue();
                                                                                                int intValue22 = valueOf22.intValue();
                                                                                                if (Intrinsics.areEqual(textLayoutResult, textLayoutResult2)) {
                                                                                                    TextLayoutResultProxy textLayoutResultProxy2 = textLayoutResultProxy;
                                                                                                    TextLayoutResultProxy textLayoutResultProxy3 = new TextLayoutResultProxy(textLayoutResultProxy2 != null ? textLayoutResultProxy2.decorationBoxCoordinates : null, textLayoutResult2);
                                                                                                    legacyTextFieldState15 = legacyTextFieldState14;
                                                                                                    legacyTextFieldState15.layoutResultState.setValue(textLayoutResultProxy3);
                                                                                                    legacyTextFieldState15.isLayoutResultStale = false;
                                                                                                    anonymousClass2 = this;
                                                                                                    function110.invoke(textLayoutResult2);
                                                                                                    BasicTextKt.notifyFocusedRect(legacyTextFieldState15, textFieldValue5, fabPlacement11);
                                                                                                } else {
                                                                                                    anonymousClass2 = this;
                                                                                                    legacyTextFieldState15 = legacyTextFieldState14;
                                                                                                }
                                                                                                legacyTextFieldState15.minHeightForSingleLineField$delegate.setValue(new Dp(density6.mo56toDpu2uoSUM(i47 != 1 ? BasicTextKt.ceilToIntPx(textLayoutResult2.multiParagraph.getLineBottom(0)) : 0)));
                                                                                                return measureScope.layout$1(intValue3, intValue22, MapsKt__MapsKt.mapOf(new Pair(AlignmentLineKt.FirstBaseline, Integer.valueOf(Math.round(textLayoutResult2.firstBaseline))), new Pair(AlignmentLineKt.LastBaseline, Integer.valueOf(Math.round(textLayoutResult2.lastBaseline)))), TextFieldKeyInput$process$2$3.INSTANCE$3);
                                                                                            }
                                                                                            textLayoutResultProxy = layoutResult;
                                                                                            textLayoutResult = textLayoutResult3;
                                                                                            legacyTextFieldState14 = legacyTextFieldState16;
                                                                                            textDelegate2.layoutIntrinsics(layoutDirection);
                                                                                            m567getMinWidthimpl = Constraints.m567getMinWidthimpl(j8);
                                                                                            m565getMaxWidthimpl = ((!z16 || WindowCompat.m608equalsimpl0$1(i48, 2)) && Constraints.m561getHasBoundedWidthimpl(j8)) ? Constraints.m565getMaxWidthimpl(j8) : Integer.MAX_VALUE;
                                                                                            int i50 = (z16 && WindowCompat.m608equalsimpl0$1(i48, 2)) ? 1 : i49;
                                                                                            if (m567getMinWidthimpl != m565getMaxWidthimpl) {
                                                                                                Request.Builder builder3 = textDelegate2.paragraphIntrinsics;
                                                                                                if (builder3 == null) {
                                                                                                    throw new IllegalStateException("layoutIntrinsics must be called first");
                                                                                                }
                                                                                                m565getMaxWidthimpl = Collections.coerceIn(BasicTextKt.ceilToIntPx(builder3.getMaxIntrinsicWidth()), m567getMinWidthimpl, m565getMaxWidthimpl);
                                                                                            }
                                                                                            builder2 = textDelegate2.paragraphIntrinsics;
                                                                                            if (builder2 != null) {
                                                                                                throw new IllegalStateException("layoutIntrinsics must be called first");
                                                                                            }
                                                                                            int m564getMaxHeightimpl = Constraints.m564getMaxHeightimpl(j8);
                                                                                            int min2 = Math.min(0, 262142);
                                                                                            int min3 = m565getMaxWidthimpl == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(m565getMaxWidthimpl, 262142);
                                                                                            int access$maxAllowedForSize = MathKt.access$maxAllowedForSize(min3 == Integer.MAX_VALUE ? min2 : min3);
                                                                                            MultiParagraph multiParagraph2 = new MultiParagraph(builder2, MathKt.Constraints(min2, min3, Math.min(access$maxAllowedForSize, 0), m564getMaxHeightimpl != Integer.MAX_VALUE ? Math.min(access$maxAllowedForSize, m564getMaxHeightimpl) : Integer.MAX_VALUE), i50, WindowCompat.m608equalsimpl0$1(i48, 2));
                                                                                            textLayoutResult2 = new TextLayoutResult(new TextLayoutInput(textDelegate2.text, textDelegate2.style, textDelegate2.placeholders, textDelegate2.maxLines, textDelegate2.softWrap, textDelegate2.overflow, textDelegate2.density, layoutDirection, textDelegate2.fontFamilyResolver, j8), multiParagraph2, MathKt.m715constrain4WqzIAM(j8, IntSizeKt.IntSize(BasicTextKt.ceilToIntPx(multiParagraph2.width), BasicTextKt.ceilToIntPx(multiParagraph2.height))));
                                                                                            long j1022 = textLayoutResult2.size;
                                                                                            Integer valueOf32 = Integer.valueOf((int) (j1022 >> 32));
                                                                                            Integer valueOf222 = Integer.valueOf((int) (j1022 & 4294967295L));
                                                                                            int intValue32 = valueOf32.intValue();
                                                                                            int intValue222 = valueOf222.intValue();
                                                                                            if (Intrinsics.areEqual(textLayoutResult, textLayoutResult2)) {
                                                                                            }
                                                                                            legacyTextFieldState15.minHeightForSingleLineField$delegate.setValue(new Dp(density6.mo56toDpu2uoSUM(i47 != 1 ? BasicTextKt.ceilToIntPx(textLayoutResult2.multiParagraph.getLineBottom(0)) : 0)));
                                                                                            return measureScope.layout$1(intValue32, intValue222, MapsKt__MapsKt.mapOf(new Pair(AlignmentLineKt.FirstBaseline, Integer.valueOf(Math.round(textLayoutResult2.firstBaseline))), new Pair(AlignmentLineKt.LastBaseline, Integer.valueOf(Math.round(textLayoutResult2.lastBaseline)))), TextFieldKeyInput$process$2$3.INSTANCE$3);
                                                                                        }
                                                                                    }
                                                                                }
                                                                                z16 = z17;
                                                                                textLayoutResultProxy = layoutResult;
                                                                                textLayoutResult = textLayoutResult3;
                                                                                legacyTextFieldState14 = legacyTextFieldState16;
                                                                                textDelegate2.layoutIntrinsics(layoutDirection);
                                                                                m567getMinWidthimpl = Constraints.m567getMinWidthimpl(j8);
                                                                                if (z16) {
                                                                                }
                                                                                if (z16) {
                                                                                }
                                                                                if (m567getMinWidthimpl != m565getMaxWidthimpl) {
                                                                                }
                                                                                builder2 = textDelegate2.paragraphIntrinsics;
                                                                                if (builder2 != null) {
                                                                                }
                                                                            } finally {
                                                                                SnapshotIdSetKt.restoreNonObservable(currentThreadSnapshot, makeCurrentNonObservable, readObserver);
                                                                            }
                                                                        }
                                                                    };
                                                                    Modifier.Companion companion6 = Modifier.Companion.$$INSTANCE;
                                                                    int i48 = composerImpl6.compoundKeyHash;
                                                                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl6.currentCompositionLocalScope();
                                                                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl6, companion6);
                                                                    ComposeUiNode.Companion.getClass();
                                                                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                                                                    composerImpl6.startReusableNode();
                                                                    if (composerImpl6.inserting) {
                                                                        composerImpl6.createNode(layoutNode$Companion$Constructor$1);
                                                                    } else {
                                                                        composerImpl6.useNode();
                                                                    }
                                                                    AnchoredGroupPath.m237setimpl(composerImpl6, measurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                                                    AnchoredGroupPath.m237setimpl(composerImpl6, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                                                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                                                    if (composerImpl6.inserting || !Intrinsics.areEqual(composerImpl6.rememberedValue(), Integer.valueOf(i48))) {
                                                                        Scale$$ExternalSyntheticOutline0.m(i48, composerImpl6, i48, composeUiNode$Companion$SetModifier$1);
                                                                    }
                                                                    AnchoredGroupPath.m237setimpl(composerImpl6, materializeModifier, ComposeUiNode.Companion.SetModifier);
                                                                    boolean z16 = true;
                                                                    composerImpl6.end(true);
                                                                    HandleState handleState = legacyTextFieldState13.getHandleState();
                                                                    HandleState handleState2 = HandleState.None;
                                                                    boolean z17 = z14;
                                                                    if (handleState != handleState2 && legacyTextFieldState13.getLayoutCoordinates() != null) {
                                                                        LayoutCoordinates layoutCoordinates = legacyTextFieldState13.getLayoutCoordinates();
                                                                        Intrinsics.checkNotNull(layoutCoordinates);
                                                                        if (layoutCoordinates.isAttached()) {
                                                                        }
                                                                    }
                                                                    z16 = false;
                                                                    TextFieldSelectionManager textFieldSelectionManager15 = TextFieldSelectionManager.this;
                                                                    BasicTextKt.access$SelectionToolbarAndHandles(textFieldSelectionManager15, z16, composerImpl6, 0);
                                                                    if (legacyTextFieldState13.getHandleState() == HandleState.Cursor && !z15 && z17) {
                                                                        composerImpl6.startReplaceGroup(-2032274);
                                                                        BasicTextKt.TextFieldCursorHandle(textFieldSelectionManager15, composerImpl6, 0);
                                                                        composerImpl6.end(false);
                                                                    } else {
                                                                        composerImpl6.startReplaceGroup(-1955394);
                                                                        composerImpl6.end(false);
                                                                    }
                                                                }
                                                                return Unit.INSTANCE;
                                                            }
                                                        }, composerImpl5), composerImpl5, 48);
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            }, composerImpl4), composerImpl4, 6);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }, composerImpl), composerImpl, 384);
                            }
                            z7 = true;
                            changedInstance = changedInstance7 | z7 | composerImpl3.changedInstance(fabPlacement8) | composerImpl3.changedInstance(contextScope) | composerImpl3.changedInstance(bringIntoViewRequesterImpl3) | composerImpl3.changedInstance(textFieldSelectionManager8);
                            rememberedValue5 = composerImpl.rememberedValue();
                            if (changedInstance) {
                            }
                            i13 = i35;
                            companion = companion3;
                            i14 = i12;
                            bringIntoViewRequesterImpl = bringIntoViewRequesterImpl3;
                            i15 = i9;
                            focusRequester2 = focusRequester6;
                            final TextInputService textInputService822 = textInputService3;
                            fabPlacement = fabPlacement8;
                            textFieldSelectionManager = textFieldSelectionManager8;
                            i16 = i11;
                            undoManager2 = undoManager;
                            neverEqualPolicy = neverEqualPolicy8;
                            legacyTextFieldState3 = legacyTextFieldState8;
                            mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
                            Function1 function1322 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$focusModifier$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj1222) {
                                    TextLayoutResultProxy layoutResult;
                                    FocusStateImpl focusStateImpl = (FocusStateImpl) obj1222;
                                    LegacyTextFieldState legacyTextFieldState922 = LegacyTextFieldState.this;
                                    if (legacyTextFieldState922.getHasFocus() != focusStateImpl.isFocused()) {
                                        legacyTextFieldState922.hasFocus$delegate.setValue(Boolean.valueOf(focusStateImpl.isFocused()));
                                        boolean hasFocus = legacyTextFieldState922.getHasFocus();
                                        FabPlacement fabPlacement9 = fabPlacement;
                                        TextFieldValue textFieldValue3 = textFieldValue;
                                        if (hasFocus && z2 && !z3) {
                                            BasicTextKt.access$startInputSession(textInputService822, legacyTextFieldState922, textFieldValue3, imeOptions, fabPlacement9);
                                        } else {
                                            BasicTextKt.access$endInputSession(legacyTextFieldState922);
                                        }
                                        if (focusStateImpl.isFocused() && (layoutResult = legacyTextFieldState922.getLayoutResult()) != null) {
                                            JobKt.launch$default(contextScope, null, null, new CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1(bringIntoViewRequesterImpl, textFieldValue3, legacyTextFieldState922, layoutResult, fabPlacement9, null), 3);
                                        }
                                        if (!focusStateImpl.isFocused()) {
                                            textFieldSelectionManager8.m184deselect_kEHs6E$foundation_release(null);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            composerImpl3.updateRememberedValue(function1322);
                            rememberedValue5 = function1322;
                            focusable = FocusableKt.focusable(FocusTraversalKt.onFocusChanged(FocusTraversalKt.focusRequester(companion, focusRequester2), (Function1) rememberedValue5), z2, mutableInteractionSourceImpl2);
                            rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(Boolean.valueOf((z2 || z3) ? false : true), composerImpl3);
                            Unit unit22 = Unit.INSTANCE;
                            legacyTextFieldState4 = legacyTextFieldState3;
                            textInputService4 = textInputService3;
                            textFieldSelectionManager2 = textFieldSelectionManager;
                            i17 = i16;
                            changed = composerImpl3.changed(rememberUpdatedState) | composerImpl3.changedInstance(legacyTextFieldState4) | composerImpl3.changedInstance(textInputService4) | composerImpl3.changedInstance(textFieldSelectionManager2) | ((i17 <= 32 && composerImpl3.changed(imeOptions)) || (i15 & 48) == 32);
                            rememberedValue6 = composerImpl.rememberedValue();
                            neverEqualPolicy2 = neverEqualPolicy;
                            if (changed) {
                            }
                            modifier2 = focusable;
                            neverEqualPolicy3 = neverEqualPolicy2;
                            mutableState = rememberUpdatedState;
                            i18 = i17;
                            textFieldSelectionManager3 = textFieldSelectionManager2;
                            textInputService5 = textInputService4;
                            CoreTextFieldKt$CoreTextField$2$1 coreTextFieldKt$CoreTextField$2$122 = new CoreTextFieldKt$CoreTextField$2$1(legacyTextFieldState4, rememberUpdatedState, textInputService4, textFieldSelectionManager2, imeOptions, null);
                            composerImpl3.updateRememberedValue(coreTextFieldKt$CoreTextField$2$122);
                            rememberedValue6 = coreTextFieldKt$CoreTextField$2$122;
                            AnchoredGroupPath.LaunchedEffect(composerImpl3, unit22, (Function2) rememberedValue6);
                            changedInstance2 = composerImpl3.changedInstance(legacyTextFieldState4);
                            Object rememberedValue1722 = composerImpl.rememberedValue();
                            Object obj1222 = rememberedValue1722;
                            if (!changedInstance2) {
                            }
                            LegacyTextFieldState$onValueChange$1 legacyTextFieldState$onValueChange$132 = new LegacyTextFieldState$onValueChange$1(legacyTextFieldState4, 2);
                            composerImpl3.updateRememberedValue(legacyTextFieldState$onValueChange$132);
                            obj1222 = legacyTextFieldState$onValueChange$132;
                            Modifier pointerInput22 = SuspendingPointerInputFilterKt.pointerInput(companion, 8675309, new SelectionGesturesKt$updateSelectionTouchMode$1((Function1) obj1222, null));
                            int i3722 = i14;
                            i19 = i13;
                            fabPlacement2 = fabPlacement;
                            changedInstance3 = composerImpl3.changedInstance(legacyTextFieldState4) | (i3722 != 16384) | (i19 != 2048) | composerImpl3.changedInstance(fabPlacement2) | composerImpl3.changedInstance(textFieldSelectionManager3);
                            rememberedValue7 = composerImpl.rememberedValue();
                            if (changedInstance3) {
                            }
                            final FocusRequester focusRequester722 = focusRequester2;
                            neverEqualPolicy4 = neverEqualPolicy3;
                            fabPlacement3 = fabPlacement2;
                            final TextFieldSelectionManager textFieldSelectionManager922 = textFieldSelectionManager3;
                            focusRequester3 = focusRequester2;
                            i20 = i19;
                            Function1 function1422 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$pointerModifier$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj13) {
                                    SoftwareKeyboardController softwareKeyboardController2;
                                    long j6 = ((Offset) obj13).packedValue;
                                    LegacyTextFieldState legacyTextFieldState922 = LegacyTextFieldState.this;
                                    if (!legacyTextFieldState922.getHasFocus()) {
                                        focusRequester722.focus$ui_release();
                                    } else if (!z3 && (softwareKeyboardController2 = legacyTextFieldState922.keyboardController) != null) {
                                        ((DelegatingSoftwareKeyboardController) softwareKeyboardController2).show();
                                    }
                                    if (legacyTextFieldState922.getHasFocus() && z2) {
                                        if (legacyTextFieldState922.getHandleState() != HandleState.Selection) {
                                            TextLayoutResultProxy layoutResult = legacyTextFieldState922.getLayoutResult();
                                            if (layoutResult != null) {
                                                int m143getOffsetForPosition3MmeM6k = layoutResult.m143getOffsetForPosition3MmeM6k(j6, true);
                                                fabPlacement3.transformedToOriginal(m143getOffsetForPosition3MmeM6k);
                                                legacyTextFieldState922.onValueChange.invoke(TextFieldValue.m547copy3r_uNRQ$default((TextFieldValue) legacyTextFieldState922.processor.mLifecycleOwner, null, TextRangeKt.TextRange(m143getOffsetForPosition3MmeM6k, m143getOffsetForPosition3MmeM6k), 5));
                                                if (legacyTextFieldState922.textDelegate.text.text.length() > 0) {
                                                    legacyTextFieldState922.handleState$delegate.setValue(HandleState.Cursor);
                                                }
                                            }
                                        } else {
                                            textFieldSelectionManager922.m184deselect_kEHs6E$foundation_release(new Offset(j6));
                                        }
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            composerImpl3.updateRememberedValue(function1422);
                            rememberedValue7 = function1422;
                            Function1 function1522 = (Function1) rememberedValue7;
                            if (z2) {
                            }
                            DrawResult drawResult22 = textFieldSelectionManager3.mouseSelectionObserver;
                            TextFieldSelectionManager$cursorDragObserver$1 textFieldSelectionManager$cursorDragObserver$122 = textFieldSelectionManager3.touchSelectionObserver;
                            then = pointerInput22.then(new SuspendPointerInputElement(drawResult22, textFieldSelectionManager$cursorDragObserver$122, new SelectionGesturesKt$selectionGestureInput$1(drawResult22, textFieldSelectionManager$cursorDragObserver$122, null), 4)).then(new PointerHoverIconModifierElement(false));
                            fabPlacement4 = fabPlacement3;
                            changedInstance4 = composerImpl3.changedInstance(legacyTextFieldState4) | (i36 != 4) | composerImpl3.changedInstance(fabPlacement4);
                            Object rememberedValue1822 = composerImpl.rememberedValue();
                            if (changedInstance4) {
                            }
                            AppBarKt$settleAppBar$2 appBarKt$settleAppBar$222 = new AppBarKt$settleAppBar$2(legacyTextFieldState4, textFieldValue, fabPlacement4, 11);
                            composerImpl3.updateRememberedValue(appBarKt$settleAppBar$222);
                            obj2 = appBarKt$settleAppBar$222;
                            final Modifier drawBehind22 = ClipKt.drawBehind(companion, (Function1) obj2);
                            windowInfo2 = windowInfo;
                            changedInstance5 = composerImpl3.changedInstance(legacyTextFieldState4) | (i20 != 2048) | composerImpl3.changed(windowInfo2) | composerImpl3.changedInstance(textFieldSelectionManager3) | (i36 != 4) | composerImpl3.changedInstance(fabPlacement4);
                            Object rememberedValue1922 = composerImpl.rememberedValue();
                            if (changedInstance5) {
                            }
                            windowInfo3 = windowInfo2;
                            i21 = i36;
                            fabPlacement5 = fabPlacement4;
                            final TextFieldSelectionManager textFieldSelectionManager1022 = textFieldSelectionManager3;
                            modifier3 = then;
                            neverEqualPolicy6 = neverEqualPolicy5;
                            Function1 function1622 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$onPositionedModifier$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj13) {
                                    TextInputSession textInputSession2;
                                    LayoutCoordinates layoutCoordinates;
                                    LayoutCoordinates layoutCoordinates2;
                                    LayoutCoordinates layoutCoordinates3 = (LayoutCoordinates) obj13;
                                    LegacyTextFieldState legacyTextFieldState922 = LegacyTextFieldState.this;
                                    legacyTextFieldState922._layoutCoordinates = layoutCoordinates3;
                                    TextLayoutResultProxy layoutResult = legacyTextFieldState922.getLayoutResult();
                                    if (layoutResult != null) {
                                        layoutResult.innerTextFieldCoordinates = layoutCoordinates3;
                                    }
                                    if (z2) {
                                        HandleState handleState = legacyTextFieldState922.getHandleState();
                                        HandleState handleState2 = HandleState.Selection;
                                        TextFieldValue textFieldValue3 = textFieldValue;
                                        TextFieldSelectionManager textFieldSelectionManager1122 = textFieldSelectionManager1022;
                                        ParcelableSnapshotMutableState parcelableSnapshotMutableState = legacyTextFieldState922.showCursorHandle$delegate;
                                        if (handleState == handleState2) {
                                            if (((Boolean) legacyTextFieldState922.showFloatingToolbar$delegate.getValue()).booleanValue() && ((WindowInfoImpl) windowInfo3).isWindowFocused()) {
                                                textFieldSelectionManager1122.showSelectionToolbar$foundation_release();
                                            } else {
                                                textFieldSelectionManager1122.hideSelectionToolbar$foundation_release();
                                            }
                                            legacyTextFieldState922.showSelectionHandleStart$delegate.setValue(Boolean.valueOf(SimpleLayoutKt.isSelectionHandleInVisibleBound(textFieldSelectionManager1122, true)));
                                            legacyTextFieldState922.showSelectionHandleEnd$delegate.setValue(Boolean.valueOf(SimpleLayoutKt.isSelectionHandleInVisibleBound(textFieldSelectionManager1122, false)));
                                            parcelableSnapshotMutableState.setValue(Boolean.valueOf(TextRange.m521getCollapsedimpl(textFieldValue3.selection)));
                                        } else if (legacyTextFieldState922.getHandleState() == HandleState.Cursor) {
                                            parcelableSnapshotMutableState.setValue(Boolean.valueOf(SimpleLayoutKt.isSelectionHandleInVisibleBound(textFieldSelectionManager1122, true)));
                                        }
                                        FabPlacement fabPlacement9 = fabPlacement5;
                                        BasicTextKt.notifyFocusedRect(legacyTextFieldState922, textFieldValue3, fabPlacement9);
                                        TextLayoutResultProxy layoutResult2 = legacyTextFieldState922.getLayoutResult();
                                        if (layoutResult2 != null && (textInputSession2 = legacyTextFieldState922.inputSession) != null && legacyTextFieldState922.getHasFocus() && (layoutCoordinates = layoutResult2.innerTextFieldCoordinates) != null && layoutCoordinates.isAttached() && (layoutCoordinates2 = layoutResult2.decorationBoxCoordinates) != null) {
                                            Recomposer$effectJob$1$1 recomposer$effectJob$1$1 = new Recomposer$effectJob$1$1(16, layoutCoordinates);
                                            Rect visibleBounds = SimpleLayoutKt.visibleBounds(layoutCoordinates);
                                            Rect localBoundingBoxOf = layoutCoordinates.localBoundingBoxOf(layoutCoordinates2, false);
                                            if (Intrinsics.areEqual((TextInputSession) textInputSession2.textInputService._currentInputSession.get(), textInputSession2)) {
                                                textInputSession2.platformTextInputService.updateTextLayoutResult(textFieldValue3, fabPlacement9, layoutResult2.value, recomposer$effectJob$1$1, visibleBounds, localBoundingBoxOf);
                                            }
                                        }
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            composerImpl3.updateRememberedValue(function1622);
                            obj3 = function1622;
                            final Modifier onGloballyPositioned32 = LayoutIdKt.onGloballyPositioned(companion, (Function1) obj3);
                            boolean changedInstance822 = composerImpl3.changedInstance(transformedText3) | (i21 != 4) | (i20 != 2048) | composerImpl3.changed(false);
                            fabPlacement6 = fabPlacement5;
                            boolean changedInstance922 = changedInstance822 | (i3722 != 16384) | composerImpl3.changedInstance(legacyTextFieldState4) | composerImpl3.changedInstance(fabPlacement6) | composerImpl3.changedInstance(textFieldSelectionManager3);
                            i22 = i18;
                            textFieldSelectionManager4 = textFieldSelectionManager3;
                            z8 = changedInstance922 | ((i22 <= 32 && composerImpl3.changed(imeOptions)) || (i15 & 48) == 32);
                            rememberedValue8 = composerImpl.rememberedValue();
                            if (z8) {
                            }
                            neverEqualPolicy7 = neverEqualPolicy6;
                            textFieldSelectionManager5 = textFieldSelectionManager4;
                            i23 = i22;
                            legacyTextFieldState5 = legacyTextFieldState4;
                            mutableState2 = mutableState;
                            final FocusRequester focusRequester822 = focusRequester3;
                            Function1 function1722 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1$1

                                /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1$1$6, reason: invalid class name */
                                public final class AnonymousClass6 extends Lambda implements Function0 {
                                    public final /* synthetic */ Object $focusRequester;
                                    public final /* synthetic */ int $r8$classId = 0;
                                    public final /* synthetic */ boolean $readOnly;
                                    public final /* synthetic */ Object $state;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public AnonymousClass6(LegacyTextFieldState legacyTextFieldState, FocusRequester focusRequester, boolean z) {
                                        super(0);
                                        this.$state = legacyTextFieldState;
                                        this.$focusRequester = focusRequester;
                                        this.$readOnly = z;
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        SoftwareKeyboardController softwareKeyboardController;
                                        switch (this.$r8$classId) {
                                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                LegacyTextFieldState legacyTextFieldState = (LegacyTextFieldState) this.$state;
                                                if (!legacyTextFieldState.getHasFocus()) {
                                                    ((FocusRequester) this.$focusRequester).focus$ui_release();
                                                } else if (!this.$readOnly && (softwareKeyboardController = legacyTextFieldState.keyboardController) != null) {
                                                    ((DelegatingSoftwareKeyboardController) softwareKeyboardController).show();
                                                }
                                                return Boolean.TRUE;
                                            default:
                                                if (this.$readOnly) {
                                                    SavedStateRegistry savedStateRegistry = (SavedStateRegistry) this.$state;
                                                    savedStateRegistry.getClass();
                                                    String key = (String) this.$focusRequester;
                                                    Intrinsics.checkNotNullParameter(key, "key");
                                                    savedStateRegistry.components.remove(key);
                                                }
                                                return Unit.INSTANCE;
                                        }
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public AnonymousClass6(boolean z, SavedStateRegistry savedStateRegistry, String str) {
                                        super(0);
                                        this.$readOnly = z;
                                        this.$state = savedStateRegistry;
                                        this.$focusRequester = str;
                                    }
                                }

                                /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1$1$7, reason: invalid class name */
                                public final class AnonymousClass7 extends Lambda implements Function0 {
                                    public final /* synthetic */ TextFieldSelectionManager $manager;
                                    public final /* synthetic */ int $r8$classId;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public /* synthetic */ AnonymousClass7(TextFieldSelectionManager textFieldSelectionManager, int i) {
                                        super(0);
                                        this.$r8$classId = i;
                                        this.$manager = textFieldSelectionManager;
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        switch (this.$r8$classId) {
                                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                this.$manager.enterSelectionMode$foundation_release(true);
                                                break;
                                            case 1:
                                                this.$manager.paste$foundation_release();
                                                break;
                                            case 2:
                                                this.$manager.copy$foundation_release(true);
                                                break;
                                            case 3:
                                                this.$manager.cut$foundation_release();
                                                break;
                                            case 4:
                                                TextFieldSelectionManager textFieldSelectionManager = this.$manager;
                                                textFieldSelectionManager.copy$foundation_release(true);
                                                textFieldSelectionManager.hideSelectionToolbar$foundation_release();
                                                break;
                                            case OffsetKt.Right /* 5 */:
                                                TextFieldSelectionManager textFieldSelectionManager2 = this.$manager;
                                                textFieldSelectionManager2.cut$foundation_release();
                                                textFieldSelectionManager2.hideSelectionToolbar$foundation_release();
                                                break;
                                            case OffsetKt.End /* 6 */:
                                                TextFieldSelectionManager textFieldSelectionManager3 = this.$manager;
                                                textFieldSelectionManager3.paste$foundation_release();
                                                textFieldSelectionManager3.hideSelectionToolbar$foundation_release();
                                                break;
                                            default:
                                                this.$manager.selectAll$foundation_release();
                                                break;
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj13) {
                                    String str;
                                    LegacyTextFieldState legacyTextFieldState922;
                                    boolean z12;
                                    int i3822 = 3;
                                    SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj13;
                                    TransformedText transformedText4 = TransformedText.this;
                                    KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
                                    SemanticsPropertyKey semanticsPropertyKey2 = SemanticsProperties.EditableText;
                                    KProperty[] kPropertyArr2 = SemanticsPropertiesKt.$$delegatedProperties;
                                    KProperty kProperty = kPropertyArr2[16];
                                    semanticsPropertyKey2.setValue(semanticsConfiguration, transformedText4.text);
                                    TextFieldValue textFieldValue3 = textFieldValue;
                                    SemanticsPropertyKey semanticsPropertyKey22 = SemanticsProperties.TextSelectionRange;
                                    KProperty kProperty2 = kPropertyArr2[17];
                                    long j6 = textFieldValue3.selection;
                                    semanticsPropertyKey22.setValue(semanticsConfiguration, new TextRange(j6));
                                    Unit unit222 = Unit.INSTANCE;
                                    boolean z13 = z2;
                                    if (!z13) {
                                        semanticsConfiguration.set(SemanticsProperties.Disabled, unit222);
                                    }
                                    boolean z14 = z3;
                                    boolean z15 = z13 && !z14;
                                    SemanticsPropertyKey semanticsPropertyKey3 = SemanticsProperties.IsEditable;
                                    KProperty kProperty3 = kPropertyArr2[23];
                                    semanticsPropertyKey3.setValue(semanticsConfiguration, Boolean.valueOf(z15));
                                    LegacyTextFieldState legacyTextFieldState1022 = legacyTextFieldState4;
                                    semanticsConfiguration.set(SemanticsActions.GetTextLayoutResult, new AccessibilityAction(null, new LegacyTextFieldState$onValueChange$1(legacyTextFieldState1022, i3822)));
                                    if (z15) {
                                        semanticsConfiguration.set(SemanticsActions.SetText, new AccessibilityAction(null, new LegacyTextFieldState$onValueChange$1(legacyTextFieldState1022, semanticsConfiguration)));
                                        str = null;
                                        legacyTextFieldState922 = legacyTextFieldState1022;
                                        z12 = z14;
                                        semanticsConfiguration.set(SemanticsActions.InsertTextAtCursor, new AccessibilityAction(null, new SheetState$Companion$Saver$2(z3, z2, legacyTextFieldState1022, semanticsConfiguration, textFieldValue3)));
                                    } else {
                                        str = null;
                                        legacyTextFieldState922 = legacyTextFieldState1022;
                                        z12 = z14;
                                    }
                                    FabPlacement fabPlacement9 = fabPlacement6;
                                    TextFieldSelectionManager textFieldSelectionManager1122 = textFieldSelectionManager5;
                                    semanticsConfiguration.set(SemanticsActions.SetSelection, new AccessibilityAction(str, new ContextMenuScope$item$1(fabPlacement9, z2, textFieldValue3, textFieldSelectionManager1122, legacyTextFieldState922)));
                                    ImeOptions imeOptions3 = imeOptions;
                                    int i3922 = imeOptions3.imeAction;
                                    LegacyTextFieldState legacyTextFieldState11 = legacyTextFieldState922;
                                    Recomposer$performRecompose$1$1 recomposer$performRecompose$1$1 = new Recomposer$performRecompose$1$1(legacyTextFieldState11, 6, imeOptions3);
                                    semanticsConfiguration.set(SemanticsProperties.ImeAction, new ImeAction(i3922));
                                    semanticsConfiguration.set(SemanticsActions.OnImeAction, new AccessibilityAction(str, recomposer$performRecompose$1$1));
                                    semanticsConfiguration.set(SemanticsActions.OnClick, new AccessibilityAction(str, new AnonymousClass6(legacyTextFieldState11, focusRequester822, z12)));
                                    semanticsConfiguration.set(SemanticsActions.OnLongClick, new AccessibilityAction(str, new AnonymousClass7(textFieldSelectionManager1122, 0)));
                                    if (!TextRange.m521getCollapsedimpl(j6)) {
                                        semanticsConfiguration.set(SemanticsActions.CopyText, new AccessibilityAction(str, new AnonymousClass7(textFieldSelectionManager1122, 2)));
                                        if (z13 && !z12) {
                                            semanticsConfiguration.set(SemanticsActions.CutText, new AccessibilityAction(str, new AnonymousClass7(textFieldSelectionManager1122, 3)));
                                        }
                                    }
                                    if (z13 && !z12) {
                                        semanticsConfiguration.set(SemanticsActions.PasteText, new AccessibilityAction(str, new AnonymousClass7(textFieldSelectionManager1122, 1)));
                                    }
                                    return unit222;
                                }
                            };
                            composerImpl3.updateRememberedValue(function1722);
                            rememberedValue8 = function1722;
                            Modifier semantics22 = SemanticsModifierKt.semantics(companion, true, (Function1) rememberedValue8);
                            NeverEqualPolicy neverEqualPolicy922 = neverEqualPolicy7;
                            if (z2) {
                            }
                            float f22 = TextFieldCursorKt.DefaultCursorThickness;
                            if (z9) {
                            }
                            changedInstance6 = composerImpl3.changedInstance(textFieldSelectionManager6);
                            Object rememberedValue2022 = composerImpl.rememberedValue();
                            if (changedInstance6) {
                            }
                            i24 = 0;
                            CoreTextFieldKt$CoreTextField$3$1 coreTextFieldKt$CoreTextField$3$122 = new CoreTextFieldKt$CoreTextField$3$1(textFieldSelectionManager6, i24);
                            composerImpl3.updateRememberedValue(coreTextFieldKt$CoreTextField$3$122);
                            obj4 = coreTextFieldKt$CoreTextField$3$122;
                            AnchoredGroupPath.DisposableEffect(textFieldSelectionManager6, (Function1) obj4, composerImpl3);
                            TextInputService textInputService922 = textInputService5;
                            int i3822 = (composerImpl3.changedInstance(legacyTextFieldState5) ? 1 : 0) | (composerImpl3.changedInstance(textInputService922) ? 1 : 0) | (i21 != 4 ? 1 : i24);
                            i25 = i23;
                            i26 = i3822 | (((i25 > 32 || !composerImpl3.changed(imeOptions)) && (i15 & 48) != 32) ? i24 : 1);
                            rememberedValue9 = composerImpl.rememberedValue();
                            if (i26 == 0) {
                            }
                            i27 = i25;
                            imeOptions2 = imeOptions;
                            i28 = i24;
                            Animatable$runAnimation$2.AnonymousClass1 anonymousClass122 = new Animatable$runAnimation$2.AnonymousClass1(legacyTextFieldState5, textInputService922, textFieldValue, imeOptions, 3);
                            composerImpl3.updateRememberedValue(anonymousClass122);
                            rememberedValue9 = anonymousClass122;
                            AnchoredGroupPath.DisposableEffect(imeOptions2, (Function1) rememberedValue9, composerImpl3);
                            if (i != 1) {
                            }
                            final int i3922 = imeOptions2.imeAction;
                            final LegacyTextFieldState$onValueChange$1 legacyTextFieldState$onValueChange$1222 = legacyTextFieldState5.onValueChange;
                            final LegacyTextFieldState legacyTextFieldState922 = legacyTextFieldState5;
                            final TextFieldSelectionManager textFieldSelectionManager1122 = textFieldSelectionManager6;
                            final TextFieldSelectionManager textFieldSelectionManager1222 = textFieldSelectionManager6;
                            final UndoManager undoManager422 = undoManager2;
                            Modifier composed22 = Actual_jvmKt.composed(companion, new Function3() { // from class: androidx.compose.foundation.text.TextFieldKeyInputKt$textFieldKeyInput$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj13, Object obj14, Object obj15) {
                                    ComposerImpl composerImpl4 = (ComposerImpl) obj14;
                                    ((Number) obj15).intValue();
                                    composerImpl4.startReplaceGroup(851809892);
                                    Object rememberedValue21 = composerImpl4.rememberedValue();
                                    NeverEqualPolicy neverEqualPolicy10 = Composer$Companion.Empty;
                                    if (rememberedValue21 == neverEqualPolicy10) {
                                        rememberedValue21 = new TextPreparedSelectionState();
                                        composerImpl4.updateRememberedValue(rememberedValue21);
                                    }
                                    TextPreparedSelectionState textPreparedSelectionState = (TextPreparedSelectionState) rememberedValue21;
                                    Object rememberedValue22 = composerImpl4.rememberedValue();
                                    if (rememberedValue22 == neverEqualPolicy10) {
                                        rememberedValue22 = new DeadKeyCombiner();
                                        composerImpl4.updateRememberedValue(rememberedValue22);
                                    }
                                    LegacyTextFieldState legacyTextFieldState1022 = LegacyTextFieldState.this;
                                    TextFieldSelectionManager textFieldSelectionManager13 = textFieldSelectionManager1122;
                                    TextFieldValue textFieldValue3 = textFieldValue;
                                    FabPlacement fabPlacement9 = fabPlacement6;
                                    UndoManager undoManager5 = undoManager422;
                                    TextFieldKeyInput textFieldKeyInput = new TextFieldKeyInput(legacyTextFieldState1022, textFieldSelectionManager13, textFieldValue3, z11, r5, textPreparedSelectionState, fabPlacement9, undoManager5, (DeadKeyCombiner) rememberedValue22, legacyTextFieldState$onValueChange$1222, i3922);
                                    Modifier.Companion companion422 = Modifier.Companion.$$INSTANCE;
                                    boolean changedInstance10 = composerImpl4.changedInstance(textFieldKeyInput);
                                    Object rememberedValue23 = composerImpl4.rememberedValue();
                                    if (changedInstance10 || rememberedValue23 == neverEqualPolicy10) {
                                        rememberedValue23 = new DSPHomeViewKt$GainCard$1$2$1(1, textFieldKeyInput, TextFieldKeyInput.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0, 1);
                                        composerImpl4.updateRememberedValue(rememberedValue23);
                                    }
                                    Modifier onKeyEvent = KeyEventType.onKeyEvent(companion422, (Function1) ((FunctionReferenceImpl) rememberedValue23));
                                    composerImpl4.end(false);
                                    return onKeyEvent;
                                }
                            });
                            boolean booleanValue22 = ((Boolean) mutableState2.getValue()).booleanValue();
                            AndroidLegacyPlatformTextInputServiceAdapter androidLegacyPlatformTextInputServiceAdapter422 = androidLegacyPlatformTextInputServiceAdapter;
                            i29 = (composerImpl3.changedInstance(legacyTextFieldState5) ? 1 : 0) | (((i27 > 32 || !composerImpl3.changed(imeOptions2)) && (i15 & 48) != 32) ? i28 : 1) | (composerImpl3.changedInstance(androidLegacyPlatformTextInputServiceAdapter422) ? 1 : 0);
                            rememberedValue10 = composerImpl.rememberedValue();
                            if (i29 == 0) {
                            }
                            AndroidDialog_androidKt$Dialog$2$1 androidDialog_androidKt$Dialog$2$122 = new AndroidDialog_androidKt$Dialog$2$1(legacyTextFieldState5, focusRequester3, imeOptions, androidLegacyPlatformTextInputServiceAdapter422, 2);
                            composerImpl3.updateRememberedValue(androidDialog_androidKt$Dialog$2$122);
                            rememberedValue10 = androidDialog_androidKt$Dialog$2$122;
                            Modifier then222 = KeyEventType.onPreviewKeyEvent(KeyEventType.onPreviewKeyEvent(HandwritingGesture_androidKt.legacyTextInputAdapter(modifier, androidLegacyPlatformTextInputServiceAdapter422, legacyTextFieldState5, textFieldSelectionManager1222).then(StylusHandwritingKt.stylusHandwriting((Function0) rememberedValue10, booleanValue22)).then(modifier2), new ScaffoldKt$Scaffold$1$1(focusOwner2, 21, legacyTextFieldState5)), new ScaffoldKt$Scaffold$1$1(legacyTextFieldState5, 20, textFieldSelectionManager1222)).then(composed22);
                            final TextFieldScrollerPosition textFieldScrollerPosition322 = textFieldScrollerPosition;
                            Modifier onGloballyPositioned222 = LayoutIdKt.onGloballyPositioned(Actual_jvmKt.composed(then222, new Function3() { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj13, Object obj14, Object obj15) {
                                    ComposerImpl composerImpl4 = (ComposerImpl) obj14;
                                    ((Number) obj15).intValue();
                                    composerImpl4.startReplaceGroup(805428266);
                                    boolean z12 = composerImpl4.consume(CompositionLocalsKt.LocalLayoutDirection) == LayoutDirection.Rtl;
                                    final TextFieldScrollerPosition textFieldScrollerPosition4 = TextFieldScrollerPosition.this;
                                    boolean z13 = ((Orientation) textFieldScrollerPosition4.orientation$delegate.getValue()) == Orientation.Vertical || !z12;
                                    boolean changed4 = composerImpl4.changed(textFieldScrollerPosition4);
                                    Object rememberedValue21 = composerImpl4.rememberedValue();
                                    Object obj16 = Composer$Companion.Empty;
                                    if (changed4 || rememberedValue21 == obj16) {
                                        rememberedValue21 = new Recomposer$effectJob$1$1(17, textFieldScrollerPosition4);
                                        composerImpl4.updateRememberedValue(rememberedValue21);
                                    }
                                    MutableState rememberUpdatedState2 = AnchoredGroupPath.rememberUpdatedState((Function1) rememberedValue21, composerImpl4);
                                    Object rememberedValue22 = composerImpl4.rememberedValue();
                                    if (rememberedValue22 == obj16) {
                                        Object defaultScrollableState = new DefaultScrollableState(new DraggableKt$rememberDraggableState$1$1(rememberUpdatedState2, 1));
                                        composerImpl4.updateRememberedValue(defaultScrollableState);
                                        rememberedValue22 = defaultScrollableState;
                                    }
                                    final ScrollableState scrollableState = (ScrollableState) rememberedValue22;
                                    boolean changed5 = composerImpl4.changed(scrollableState) | composerImpl4.changed(textFieldScrollerPosition4);
                                    Object rememberedValue23 = composerImpl4.rememberedValue();
                                    if (changed5 || rememberedValue23 == obj16) {
                                        rememberedValue23 = new ScrollableState(textFieldScrollerPosition4) { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1
                                            public final DerivedSnapshotState canScrollBackward$delegate;
                                            public final DerivedSnapshotState canScrollForward$delegate;

                                            {
                                                final int i40 = 0;
                                                this.canScrollForward$delegate = AnchoredGroupPath.derivedStateOf(new Function0() { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$canScrollForward$2
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(0);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        switch (i40) {
                                                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                                TextFieldScrollerPosition textFieldScrollerPosition5 = textFieldScrollerPosition4;
                                                                return Boolean.valueOf(textFieldScrollerPosition5.offset$delegate.getFloatValue() < textFieldScrollerPosition5.maximum$delegate.getFloatValue());
                                                            default:
                                                                return Boolean.valueOf(textFieldScrollerPosition4.offset$delegate.getFloatValue() > 0.0f);
                                                        }
                                                    }
                                                });
                                                final int i41 = 1;
                                                this.canScrollBackward$delegate = AnchoredGroupPath.derivedStateOf(new Function0() { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$canScrollForward$2
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(0);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        switch (i41) {
                                                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                                TextFieldScrollerPosition textFieldScrollerPosition5 = textFieldScrollerPosition4;
                                                                return Boolean.valueOf(textFieldScrollerPosition5.offset$delegate.getFloatValue() < textFieldScrollerPosition5.maximum$delegate.getFloatValue());
                                                            default:
                                                                return Boolean.valueOf(textFieldScrollerPosition4.offset$delegate.getFloatValue() > 0.0f);
                                                        }
                                                    }
                                                });
                                            }

                                            @Override // androidx.compose.foundation.gestures.ScrollableState
                                            public final float dispatchRawDelta(float f222) {
                                                return ScrollableState.this.dispatchRawDelta(f222);
                                            }

                                            @Override // androidx.compose.foundation.gestures.ScrollableState
                                            public final boolean getCanScrollBackward() {
                                                return ((Boolean) this.canScrollBackward$delegate.getValue()).booleanValue();
                                            }

                                            @Override // androidx.compose.foundation.gestures.ScrollableState
                                            public final boolean getCanScrollForward() {
                                                return ((Boolean) this.canScrollForward$delegate.getValue()).booleanValue();
                                            }

                                            @Override // androidx.compose.foundation.gestures.ScrollableState
                                            public final boolean isScrollInProgress() {
                                                return ScrollableState.this.isScrollInProgress();
                                            }

                                            @Override // androidx.compose.foundation.gestures.ScrollableState
                                            public final Object scroll(MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
                                                return ScrollableState.this.scroll(mutatePriority, function2, continuation);
                                            }
                                        };
                                        composerImpl4.updateRememberedValue(rememberedValue23);
                                    }
                                    Modifier scrollable = ScrollableKt.scrollable(Modifier.Companion.$$INSTANCE, (TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1) rememberedValue23, (Orientation) textFieldScrollerPosition4.orientation$delegate.getValue(), null, z2 && textFieldScrollerPosition4.maximum$delegate.getFloatValue() != 0.0f, z13, null, mutableInteractionSourceImpl, null);
                                    composerImpl4.end(false);
                                    return scrollable;
                                }
                            }).then(modifier3).then(semantics22), new LegacyTextFieldState$onValueChange$1(legacyTextFieldState5, 1));
                            if (z2) {
                            }
                            if (i28 != 0) {
                            }
                            final LegacyTextFieldState legacyTextFieldState1022 = legacyTextFieldState5;
                            final Modifier companion422 = companion2;
                            final BringIntoViewRequesterImpl bringIntoViewRequesterImpl422 = bringIntoViewRequesterImpl;
                            final boolean r1522 = i28;
                            CoreTextFieldRootBox(onGloballyPositioned222, textFieldSelectionManager1222, ThreadMap_jvmKt.rememberComposableLambda(-374338080, new Function2() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj13, Object obj14) {
                                    ComposerImpl composerImpl4 = (ComposerImpl) obj13;
                                    if ((((Number) obj14).intValue() & 3) == 2 && composerImpl4.getSkipping()) {
                                        composerImpl4.skipToGroupEnd();
                                    } else {
                                        final LegacyTextFieldState legacyTextFieldState11 = legacyTextFieldState1022;
                                        final TextFieldValue textFieldValue3 = textFieldValue;
                                        final TextFieldSelectionManager textFieldSelectionManager13 = textFieldSelectionManager1222;
                                        final FabPlacement fabPlacement9 = fabPlacement6;
                                        final Density density4 = density2;
                                        final TextStyle textStyle2 = textStyle;
                                        final int i40 = i2;
                                        final int i41 = i;
                                        final TextFieldScrollerPosition textFieldScrollerPosition4 = textFieldScrollerPosition322;
                                        final ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0 viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda02 = viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
                                        final Modifier modifier4 = companion422;
                                        final Modifier modifier5 = drawBehind22;
                                        final Modifier modifier6 = onGloballyPositioned32;
                                        final Modifier modifier7 = companion;
                                        final BringIntoViewRequesterImpl bringIntoViewRequesterImpl5 = bringIntoViewRequesterImpl422;
                                        final boolean z12 = r1522;
                                        final boolean z13 = z3;
                                        final Function1 function18 = function12;
                                        Function3.this.invoke(ThreadMap_jvmKt.rememberComposableLambda(2032502107, new Function2() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(2);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj15, Object obj16) {
                                                Modifier verticalScrollLayoutModifier;
                                                ComposerImpl composerImpl5 = (ComposerImpl) obj15;
                                                if ((((Number) obj16).intValue() & 3) == 2 && composerImpl5.getSkipping()) {
                                                    composerImpl5.skipToGroupEnd();
                                                } else {
                                                    Modifier.Companion companion5 = Modifier.Companion.$$INSTANCE;
                                                    final LegacyTextFieldState legacyTextFieldState12 = LegacyTextFieldState.this;
                                                    Modifier m99heightInVpY3zN4$default = SizeKt.m99heightInVpY3zN4$default(companion5, ((Dp) legacyTextFieldState12.minHeightForSingleLineField$delegate.getValue()).value, 0.0f, 2);
                                                    final int i42 = i40;
                                                    final int i43 = i41;
                                                    final TextStyle textStyle3 = textStyle2;
                                                    Modifier composed222 = Actual_jvmKt.composed(m99heightInVpY3zN4$default, new Function3() { // from class: androidx.compose.foundation.text.HeightInLinesModifierKt$heightInLines$2
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        {
                                                            super(3);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function3
                                                        public final Object invoke(Object obj17, Object obj18, Object obj19) {
                                                            ComposerImpl composerImpl6 = (ComposerImpl) obj18;
                                                            ((Number) obj19).intValue();
                                                            composerImpl6.startReplaceGroup(408240218);
                                                            int i44 = i42;
                                                            int i45 = i43;
                                                            BasicTextKt.validateMinMaxLines(i44, i45);
                                                            Modifier.Companion companion6 = Modifier.Companion.$$INSTANCE;
                                                            if (i44 == 1 && i45 == Integer.MAX_VALUE) {
                                                                composerImpl6.end(false);
                                                                return companion6;
                                                            }
                                                            Density density5 = (Density) composerImpl6.consume(CompositionLocalsKt.LocalDensity);
                                                            FontFamily.Resolver resolver3 = (FontFamily.Resolver) composerImpl6.consume(CompositionLocalsKt.LocalFontFamilyResolver);
                                                            LayoutDirection layoutDirection = (LayoutDirection) composerImpl6.consume(CompositionLocalsKt.LocalLayoutDirection);
                                                            TextStyle textStyle4 = textStyle3;
                                                            boolean changed4 = composerImpl6.changed(textStyle4) | composerImpl6.changed(layoutDirection);
                                                            Object rememberedValue21 = composerImpl6.rememberedValue();
                                                            NeverEqualPolicy neverEqualPolicy10 = Composer$Companion.Empty;
                                                            if (changed4 || rememberedValue21 == neverEqualPolicy10) {
                                                                rememberedValue21 = TsUtil.resolveDefaults(textStyle4, layoutDirection);
                                                                composerImpl6.updateRememberedValue(rememberedValue21);
                                                            }
                                                            TextStyle textStyle5 = (TextStyle) rememberedValue21;
                                                            boolean changed5 = composerImpl6.changed(resolver3) | composerImpl6.changed(textStyle5);
                                                            Object rememberedValue22 = composerImpl6.rememberedValue();
                                                            if (changed5 || rememberedValue22 == neverEqualPolicy10) {
                                                                SpanStyle spanStyle = textStyle5.spanStyle;
                                                                FontFamily fontFamily = spanStyle.fontFamily;
                                                                FontWeight fontWeight = spanStyle.fontWeight;
                                                                if (fontWeight == null) {
                                                                    fontWeight = FontWeight.Normal;
                                                                }
                                                                FontStyle fontStyle = spanStyle.fontStyle;
                                                                int i46 = fontStyle != null ? fontStyle.value : 0;
                                                                FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                                                                rememberedValue22 = ((FontFamilyResolverImpl) resolver3).m537resolveDPcqOEQ(fontFamily, fontWeight, i46, fontSynthesis != null ? fontSynthesis.value : 1);
                                                                composerImpl6.updateRememberedValue(rememberedValue22);
                                                            }
                                                            State state = (State) rememberedValue22;
                                                            boolean changed6 = composerImpl6.changed(state.getValue()) | composerImpl6.changed(density5) | composerImpl6.changed(resolver3) | composerImpl6.changed(textStyle4) | composerImpl6.changed(layoutDirection);
                                                            Object rememberedValue23 = composerImpl6.rememberedValue();
                                                            if (changed6 || rememberedValue23 == neverEqualPolicy10) {
                                                                rememberedValue23 = Integer.valueOf((int) (TextFieldDelegateKt.computeSizeForDefaultText(textStyle5, density5, resolver3, TextFieldDelegateKt.EmptyTextReplacement, 1) & 4294967295L));
                                                                composerImpl6.updateRememberedValue(rememberedValue23);
                                                            }
                                                            int intValue = ((Number) rememberedValue23).intValue();
                                                            boolean changed7 = composerImpl6.changed(textStyle4) | composerImpl6.changed(density5) | composerImpl6.changed(resolver3) | composerImpl6.changed(layoutDirection) | composerImpl6.changed(state.getValue());
                                                            Object rememberedValue24 = composerImpl6.rememberedValue();
                                                            if (changed7 || rememberedValue24 == neverEqualPolicy10) {
                                                                StringBuilder sb = new StringBuilder();
                                                                String str = TextFieldDelegateKt.EmptyTextReplacement;
                                                                sb.append(str);
                                                                sb.append('\n');
                                                                sb.append(str);
                                                                rememberedValue24 = Integer.valueOf((int) (TextFieldDelegateKt.computeSizeForDefaultText(textStyle5, density5, resolver3, sb.toString(), 2) & 4294967295L));
                                                                composerImpl6.updateRememberedValue(rememberedValue24);
                                                            }
                                                            int intValue2 = ((Number) rememberedValue24).intValue() - intValue;
                                                            Integer valueOf = i44 == 1 ? null : Integer.valueOf(((i44 - 1) * intValue2) + intValue);
                                                            Integer valueOf2 = i45 != Integer.MAX_VALUE ? Integer.valueOf(((i45 - 1) * intValue2) + intValue) : null;
                                                            Modifier m98heightInVpY3zN4 = SizeKt.m98heightInVpY3zN4(companion6, valueOf != null ? density5.mo56toDpu2uoSUM(valueOf.intValue()) : Float.NaN, valueOf2 != null ? density5.mo56toDpu2uoSUM(valueOf2.intValue()) : Float.NaN);
                                                            composerImpl6.end(false);
                                                            return m98heightInVpY3zN4;
                                                        }
                                                    });
                                                    boolean changedInstance10 = composerImpl5.changedInstance(legacyTextFieldState12);
                                                    Object rememberedValue21 = composerImpl5.rememberedValue();
                                                    if (changedInstance10 || rememberedValue21 == Composer$Companion.Empty) {
                                                        rememberedValue21 = new Pending$keyMap$2(10, legacyTextFieldState12);
                                                        composerImpl5.updateRememberedValue(rememberedValue21);
                                                    }
                                                    Function0 function0 = (Function0) rememberedValue21;
                                                    TextFieldScrollerPosition textFieldScrollerPosition5 = textFieldScrollerPosition4;
                                                    Orientation orientation2 = (Orientation) textFieldScrollerPosition5.orientation$delegate.getValue();
                                                    final TextFieldValue textFieldValue4 = textFieldValue3;
                                                    int i44 = TextRange.$r8$clinit;
                                                    long j6 = textFieldValue4.selection;
                                                    int i45 = (int) (j6 >> 32);
                                                    long j7 = textFieldScrollerPosition5.previousSelection;
                                                    if (i45 == ((int) (j7 >> 32)) && (i45 = (int) (j6 & 4294967295L)) == ((int) (4294967295L & j7))) {
                                                        i45 = TextRange.m524getMinimpl(j6);
                                                    }
                                                    textFieldScrollerPosition5.previousSelection = j6;
                                                    TransformedText filterWithValidation2 = BasicTextKt.filterWithValidation(viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda02, textFieldValue4.annotatedString);
                                                    int ordinal = orientation2.ordinal();
                                                    if (ordinal == 0) {
                                                        verticalScrollLayoutModifier = new VerticalScrollLayoutModifier(textFieldScrollerPosition5, i45, filterWithValidation2, function0);
                                                    } else {
                                                        if (ordinal != 1) {
                                                            throw new HttpException();
                                                        }
                                                        verticalScrollLayoutModifier = new HorizontalScrollLayoutModifier(textFieldScrollerPosition5, i45, filterWithValidation2, function0);
                                                    }
                                                    Modifier bringIntoViewRequester = ScrollIntoView.bringIntoViewRequester(Actual_jvmKt.composed(ClipKt.clipToBounds(composed222).then(verticalScrollLayoutModifier).then(modifier4).then(modifier5), new TextFieldSizeKt$textFieldMinSize$1(0, textStyle3)).then(modifier6).then(modifier7), bringIntoViewRequesterImpl5);
                                                    final FabPlacement fabPlacement10 = fabPlacement9;
                                                    final TextFieldSelectionManager textFieldSelectionManager14 = textFieldSelectionManager13;
                                                    final Density density5 = density4;
                                                    final int i46 = i41;
                                                    final boolean z14 = z12;
                                                    final boolean z15 = z13;
                                                    final Function1 function19 = function18;
                                                    SimpleLayoutKt.SimpleLayout(bringIntoViewRequester, ThreadMap_jvmKt.rememberComposableLambda(-363167407, new Function2() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.5.1.1
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        {
                                                            super(2);
                                                        }

                                                        /* JADX WARN: Code restructure failed: missing block: B:22:0x0095, code lost:
                                                        
                                                            if (r2 != false) goto L26;
                                                         */
                                                        @Override // kotlin.jvm.functions.Function2
                                                        /*
                                                            Code decompiled incorrectly, please refer to instructions dump.
                                                        */
                                                        public final Object invoke(Object obj17, Object obj18) {
                                                            ComposerImpl composerImpl6 = (ComposerImpl) obj17;
                                                            if ((((Number) obj18).intValue() & 3) == 2 && composerImpl6.getSkipping()) {
                                                                composerImpl6.skipToGroupEnd();
                                                            } else {
                                                                final TextFieldValue textFieldValue5 = textFieldValue4;
                                                                final FabPlacement fabPlacement11 = fabPlacement10;
                                                                final LegacyTextFieldState legacyTextFieldState13 = legacyTextFieldState12;
                                                                final Density density6 = density5;
                                                                final int i47 = i46;
                                                                final Function1 function110 = function19;
                                                                MeasurePolicy measurePolicy = new MeasurePolicy() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.5.1.1.2
                                                                    @Override // androidx.compose.ui.layout.MeasurePolicy
                                                                    public final int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i48) {
                                                                        LegacyTextFieldState legacyTextFieldState14 = LegacyTextFieldState.this;
                                                                        legacyTextFieldState14.textDelegate.layoutIntrinsics(intrinsicMeasureScope.getLayoutDirection());
                                                                        Request.Builder builder2 = legacyTextFieldState14.textDelegate.paragraphIntrinsics;
                                                                        if (builder2 != null) {
                                                                            return BasicTextKt.ceilToIntPx(builder2.getMaxIntrinsicWidth());
                                                                        }
                                                                        throw new IllegalStateException("layoutIntrinsics must be called first");
                                                                    }

                                                                    /* JADX WARN: Removed duplicated region for block: B:40:0x01f1  */
                                                                    /* JADX WARN: Removed duplicated region for block: B:46:0x0221  */
                                                                    /* JADX WARN: Removed duplicated region for block: B:50:0x022d  */
                                                                    /* JADX WARN: Removed duplicated region for block: B:52:0x0218  */
                                                                    /* JADX WARN: Removed duplicated region for block: B:68:0x0140  */
                                                                    /* JADX WARN: Removed duplicated region for block: B:75:0x0156  */
                                                                    /* JADX WARN: Removed duplicated region for block: B:87:0x0272  */
                                                                    @Override // androidx.compose.ui.layout.MeasurePolicy
                                                                    /* renamed from: measure-3p2s80s */
                                                                    /*
                                                                        Code decompiled incorrectly, please refer to instructions dump.
                                                                    */
                                                                    public final MeasureResult mo12measure3p2s80s(MeasureScope measureScope, List list, long j8) {
                                                                        boolean z16;
                                                                        TextLayoutResultProxy textLayoutResultProxy;
                                                                        TextLayoutResult textLayoutResult;
                                                                        LegacyTextFieldState legacyTextFieldState14;
                                                                        int m567getMinWidthimpl;
                                                                        int m565getMaxWidthimpl;
                                                                        Request.Builder builder2;
                                                                        TextLayoutResult textLayoutResult2;
                                                                        AnonymousClass2 anonymousClass2;
                                                                        LegacyTextFieldState legacyTextFieldState15;
                                                                        LegacyTextFieldState legacyTextFieldState16 = LegacyTextFieldState.this;
                                                                        Snapshot currentThreadSnapshot = SnapshotIdSetKt.getCurrentThreadSnapshot();
                                                                        Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
                                                                        Snapshot makeCurrentNonObservable = SnapshotIdSetKt.makeCurrentNonObservable(currentThreadSnapshot);
                                                                        try {
                                                                            TextLayoutResultProxy layoutResult = legacyTextFieldState16.getLayoutResult();
                                                                            TextLayoutResult textLayoutResult3 = layoutResult != null ? layoutResult.value : null;
                                                                            TextDelegate textDelegate2 = legacyTextFieldState16.textDelegate;
                                                                            LayoutDirection layoutDirection = measureScope.getLayoutDirection();
                                                                            int i48 = textDelegate2.overflow;
                                                                            boolean z17 = textDelegate2.softWrap;
                                                                            int i49 = textDelegate2.maxLines;
                                                                            if (textLayoutResult3 != null) {
                                                                                MultiParagraph multiParagraph = textLayoutResult3.multiParagraph;
                                                                                if (!multiParagraph.intrinsics.getHasStaleResolvedFonts()) {
                                                                                    TextLayoutInput textLayoutInput = textLayoutResult3.layoutInput;
                                                                                    if (Intrinsics.areEqual(textLayoutInput.text, textDelegate2.text) && textLayoutInput.style.hasSameLayoutAffectingAttributes(textDelegate2.style) && Intrinsics.areEqual(textLayoutInput.placeholders, textDelegate2.placeholders) && textLayoutInput.maxLines == i49 && textLayoutInput.softWrap == z17 && WindowCompat.m608equalsimpl0$1(textLayoutInput.overflow, i48) && Intrinsics.areEqual(textLayoutInput.density, textDelegate2.density) && textLayoutInput.layoutDirection == layoutDirection && Intrinsics.areEqual(textLayoutInput.fontFamilyResolver, textDelegate2.fontFamilyResolver)) {
                                                                                        int m567getMinWidthimpl2 = Constraints.m567getMinWidthimpl(j8);
                                                                                        z16 = z17;
                                                                                        long j9 = textLayoutInput.constraints;
                                                                                        if (m567getMinWidthimpl2 == Constraints.m567getMinWidthimpl(j9) && ((!z16 && !WindowCompat.m608equalsimpl0$1(i48, 2)) || (Constraints.m565getMaxWidthimpl(j8) == Constraints.m565getMaxWidthimpl(j9) && Constraints.m564getMaxHeightimpl(j8) == Constraints.m564getMaxHeightimpl(j9)))) {
                                                                                            legacyTextFieldState14 = legacyTextFieldState16;
                                                                                            textLayoutResult = textLayoutResult3;
                                                                                            textLayoutResultProxy = layoutResult;
                                                                                            textLayoutResult2 = new TextLayoutResult(new TextLayoutInput(textLayoutInput.text, textDelegate2.style, textLayoutInput.placeholders, textLayoutInput.maxLines, textLayoutInput.softWrap, textLayoutInput.overflow, textLayoutInput.density, textLayoutInput.layoutDirection, textLayoutInput.fontFamilyResolver, j8), multiParagraph, MathKt.m715constrain4WqzIAM(j8, IntSizeKt.IntSize(BasicTextKt.ceilToIntPx(multiParagraph.width), BasicTextKt.ceilToIntPx(multiParagraph.height))));
                                                                                            long j1022 = textLayoutResult2.size;
                                                                                            Integer valueOf32 = Integer.valueOf((int) (j1022 >> 32));
                                                                                            Integer valueOf222 = Integer.valueOf((int) (j1022 & 4294967295L));
                                                                                            int intValue32 = valueOf32.intValue();
                                                                                            int intValue222 = valueOf222.intValue();
                                                                                            if (Intrinsics.areEqual(textLayoutResult, textLayoutResult2)) {
                                                                                                TextLayoutResultProxy textLayoutResultProxy2 = textLayoutResultProxy;
                                                                                                TextLayoutResultProxy textLayoutResultProxy3 = new TextLayoutResultProxy(textLayoutResultProxy2 != null ? textLayoutResultProxy2.decorationBoxCoordinates : null, textLayoutResult2);
                                                                                                legacyTextFieldState15 = legacyTextFieldState14;
                                                                                                legacyTextFieldState15.layoutResultState.setValue(textLayoutResultProxy3);
                                                                                                legacyTextFieldState15.isLayoutResultStale = false;
                                                                                                anonymousClass2 = this;
                                                                                                function110.invoke(textLayoutResult2);
                                                                                                BasicTextKt.notifyFocusedRect(legacyTextFieldState15, textFieldValue5, fabPlacement11);
                                                                                            } else {
                                                                                                anonymousClass2 = this;
                                                                                                legacyTextFieldState15 = legacyTextFieldState14;
                                                                                            }
                                                                                            legacyTextFieldState15.minHeightForSingleLineField$delegate.setValue(new Dp(density6.mo56toDpu2uoSUM(i47 != 1 ? BasicTextKt.ceilToIntPx(textLayoutResult2.multiParagraph.getLineBottom(0)) : 0)));
                                                                                            return measureScope.layout$1(intValue32, intValue222, MapsKt__MapsKt.mapOf(new Pair(AlignmentLineKt.FirstBaseline, Integer.valueOf(Math.round(textLayoutResult2.firstBaseline))), new Pair(AlignmentLineKt.LastBaseline, Integer.valueOf(Math.round(textLayoutResult2.lastBaseline)))), TextFieldKeyInput$process$2$3.INSTANCE$3);
                                                                                        }
                                                                                        textLayoutResultProxy = layoutResult;
                                                                                        textLayoutResult = textLayoutResult3;
                                                                                        legacyTextFieldState14 = legacyTextFieldState16;
                                                                                        textDelegate2.layoutIntrinsics(layoutDirection);
                                                                                        m567getMinWidthimpl = Constraints.m567getMinWidthimpl(j8);
                                                                                        m565getMaxWidthimpl = ((!z16 || WindowCompat.m608equalsimpl0$1(i48, 2)) && Constraints.m561getHasBoundedWidthimpl(j8)) ? Constraints.m565getMaxWidthimpl(j8) : Integer.MAX_VALUE;
                                                                                        int i50 = (z16 && WindowCompat.m608equalsimpl0$1(i48, 2)) ? 1 : i49;
                                                                                        if (m567getMinWidthimpl != m565getMaxWidthimpl) {
                                                                                            Request.Builder builder3 = textDelegate2.paragraphIntrinsics;
                                                                                            if (builder3 == null) {
                                                                                                throw new IllegalStateException("layoutIntrinsics must be called first");
                                                                                            }
                                                                                            m565getMaxWidthimpl = Collections.coerceIn(BasicTextKt.ceilToIntPx(builder3.getMaxIntrinsicWidth()), m567getMinWidthimpl, m565getMaxWidthimpl);
                                                                                        }
                                                                                        builder2 = textDelegate2.paragraphIntrinsics;
                                                                                        if (builder2 != null) {
                                                                                            throw new IllegalStateException("layoutIntrinsics must be called first");
                                                                                        }
                                                                                        int m564getMaxHeightimpl = Constraints.m564getMaxHeightimpl(j8);
                                                                                        int min2 = Math.min(0, 262142);
                                                                                        int min3 = m565getMaxWidthimpl == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(m565getMaxWidthimpl, 262142);
                                                                                        int access$maxAllowedForSize = MathKt.access$maxAllowedForSize(min3 == Integer.MAX_VALUE ? min2 : min3);
                                                                                        MultiParagraph multiParagraph2 = new MultiParagraph(builder2, MathKt.Constraints(min2, min3, Math.min(access$maxAllowedForSize, 0), m564getMaxHeightimpl != Integer.MAX_VALUE ? Math.min(access$maxAllowedForSize, m564getMaxHeightimpl) : Integer.MAX_VALUE), i50, WindowCompat.m608equalsimpl0$1(i48, 2));
                                                                                        textLayoutResult2 = new TextLayoutResult(new TextLayoutInput(textDelegate2.text, textDelegate2.style, textDelegate2.placeholders, textDelegate2.maxLines, textDelegate2.softWrap, textDelegate2.overflow, textDelegate2.density, layoutDirection, textDelegate2.fontFamilyResolver, j8), multiParagraph2, MathKt.m715constrain4WqzIAM(j8, IntSizeKt.IntSize(BasicTextKt.ceilToIntPx(multiParagraph2.width), BasicTextKt.ceilToIntPx(multiParagraph2.height))));
                                                                                        long j10222 = textLayoutResult2.size;
                                                                                        Integer valueOf322 = Integer.valueOf((int) (j10222 >> 32));
                                                                                        Integer valueOf2222 = Integer.valueOf((int) (j10222 & 4294967295L));
                                                                                        int intValue322 = valueOf322.intValue();
                                                                                        int intValue2222 = valueOf2222.intValue();
                                                                                        if (Intrinsics.areEqual(textLayoutResult, textLayoutResult2)) {
                                                                                        }
                                                                                        legacyTextFieldState15.minHeightForSingleLineField$delegate.setValue(new Dp(density6.mo56toDpu2uoSUM(i47 != 1 ? BasicTextKt.ceilToIntPx(textLayoutResult2.multiParagraph.getLineBottom(0)) : 0)));
                                                                                        return measureScope.layout$1(intValue322, intValue2222, MapsKt__MapsKt.mapOf(new Pair(AlignmentLineKt.FirstBaseline, Integer.valueOf(Math.round(textLayoutResult2.firstBaseline))), new Pair(AlignmentLineKt.LastBaseline, Integer.valueOf(Math.round(textLayoutResult2.lastBaseline)))), TextFieldKeyInput$process$2$3.INSTANCE$3);
                                                                                    }
                                                                                }
                                                                            }
                                                                            z16 = z17;
                                                                            textLayoutResultProxy = layoutResult;
                                                                            textLayoutResult = textLayoutResult3;
                                                                            legacyTextFieldState14 = legacyTextFieldState16;
                                                                            textDelegate2.layoutIntrinsics(layoutDirection);
                                                                            m567getMinWidthimpl = Constraints.m567getMinWidthimpl(j8);
                                                                            if (z16) {
                                                                            }
                                                                            if (z16) {
                                                                            }
                                                                            if (m567getMinWidthimpl != m565getMaxWidthimpl) {
                                                                            }
                                                                            builder2 = textDelegate2.paragraphIntrinsics;
                                                                            if (builder2 != null) {
                                                                            }
                                                                        } finally {
                                                                            SnapshotIdSetKt.restoreNonObservable(currentThreadSnapshot, makeCurrentNonObservable, readObserver);
                                                                        }
                                                                    }
                                                                };
                                                                Modifier.Companion companion6 = Modifier.Companion.$$INSTANCE;
                                                                int i48 = composerImpl6.compoundKeyHash;
                                                                PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl6.currentCompositionLocalScope();
                                                                Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl6, companion6);
                                                                ComposeUiNode.Companion.getClass();
                                                                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                                                                composerImpl6.startReusableNode();
                                                                if (composerImpl6.inserting) {
                                                                    composerImpl6.createNode(layoutNode$Companion$Constructor$1);
                                                                } else {
                                                                    composerImpl6.useNode();
                                                                }
                                                                AnchoredGroupPath.m237setimpl(composerImpl6, measurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                                                AnchoredGroupPath.m237setimpl(composerImpl6, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                                                if (composerImpl6.inserting || !Intrinsics.areEqual(composerImpl6.rememberedValue(), Integer.valueOf(i48))) {
                                                                    Scale$$ExternalSyntheticOutline0.m(i48, composerImpl6, i48, composeUiNode$Companion$SetModifier$1);
                                                                }
                                                                AnchoredGroupPath.m237setimpl(composerImpl6, materializeModifier, ComposeUiNode.Companion.SetModifier);
                                                                boolean z16 = true;
                                                                composerImpl6.end(true);
                                                                HandleState handleState = legacyTextFieldState13.getHandleState();
                                                                HandleState handleState2 = HandleState.None;
                                                                boolean z17 = z14;
                                                                if (handleState != handleState2 && legacyTextFieldState13.getLayoutCoordinates() != null) {
                                                                    LayoutCoordinates layoutCoordinates = legacyTextFieldState13.getLayoutCoordinates();
                                                                    Intrinsics.checkNotNull(layoutCoordinates);
                                                                    if (layoutCoordinates.isAttached()) {
                                                                    }
                                                                }
                                                                z16 = false;
                                                                TextFieldSelectionManager textFieldSelectionManager15 = TextFieldSelectionManager.this;
                                                                BasicTextKt.access$SelectionToolbarAndHandles(textFieldSelectionManager15, z16, composerImpl6, 0);
                                                                if (legacyTextFieldState13.getHandleState() == HandleState.Cursor && !z15 && z17) {
                                                                    composerImpl6.startReplaceGroup(-2032274);
                                                                    BasicTextKt.TextFieldCursorHandle(textFieldSelectionManager15, composerImpl6, 0);
                                                                    composerImpl6.end(false);
                                                                } else {
                                                                    composerImpl6.startReplaceGroup(-1955394);
                                                                    composerImpl6.end(false);
                                                                }
                                                            }
                                                            return Unit.INSTANCE;
                                                        }
                                                    }, composerImpl5), composerImpl5, 48);
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        }, composerImpl4), composerImpl4, 6);
                                    }
                                    return Unit.INSTANCE;
                                }
                            }, composerImpl), composerImpl, 384);
                        }
                        density2 = density;
                        focusOwner2 = focusOwner4;
                        composerImpl3 = composerImpl2;
                        textDelegate = new TextDelegate(annotatedString4, textStyle, Integer.MAX_VALUE, 1, z, 1, density2, resolver, emptyList);
                        legacyTextFieldState = legacyTextFieldState7;
                        z5 = true;
                        if (legacyTextFieldState.textDelegate != textDelegate) {
                        }
                        legacyTextFieldState.textDelegate = textDelegate;
                        textInputSession = legacyTextFieldState.inputSession;
                        loaderManagerImpl = legacyTextFieldState.processor;
                        textRange2 = textRange;
                        boolean areEqual22 = Intrinsics.areEqual(textRange2, ((WavFormat) loaderManagerImpl.mLoaderViewModel).m635getCompositionMzsxiRA$ui_text_release());
                        areEqual = Intrinsics.areEqual(((TextFieldValue) loaderManagerImpl.mLifecycleOwner).annotatedString, annotatedString2);
                        long j42 = textFieldValue.selection;
                        if (areEqual) {
                        }
                        if (textRange2 == null) {
                        }
                        if (z5) {
                        }
                        WavFormat wavFormat22 = (WavFormat) loaderManagerImpl.mLoaderViewModel;
                        wavFormat22.blockSize = -1;
                        wavFormat22.bitsPerSample = -1;
                        m547copy3r_uNRQ$default = TextFieldValue.m547copy3r_uNRQ$default(textFieldValue, null, 0L, 3);
                        TextFieldValue textFieldValue22 = (TextFieldValue) loaderManagerImpl.mLifecycleOwner;
                        loaderManagerImpl.mLifecycleOwner = m547copy3r_uNRQ$default;
                        if (textInputSession != null) {
                        }
                        rememberedValue = composerImpl.rememberedValue();
                        Object obj82 = rememberedValue;
                        if (rememberedValue == neverEqualPolicy8) {
                        }
                        undoManager = (UndoManager) obj82;
                        long currentTimeMillis2 = System.currentTimeMillis();
                        if (!undoManager.forceNextSnapshot) {
                        }
                        undoManager.lastSnapshot = Long.valueOf(currentTimeMillis2);
                        undoManager.makeSnapshot(textFieldValue);
                        rememberedValue2 = composerImpl.rememberedValue();
                        Object obj92 = rememberedValue2;
                        if (rememberedValue2 == neverEqualPolicy8) {
                        }
                        final TextFieldSelectionManager textFieldSelectionManager82 = (TextFieldSelectionManager) obj92;
                        FabPlacement fabPlacement82 = transformedText.offsetMapping;
                        textFieldSelectionManager82.offsetMapping = fabPlacement82;
                        final LegacyTextFieldState legacyTextFieldState82 = legacyTextFieldState2;
                        textFieldSelectionManager82.onValueChange = legacyTextFieldState82.onValueChange;
                        textFieldSelectionManager82.state = legacyTextFieldState82;
                        textFieldSelectionManager82.value$delegate.setValue(textFieldValue);
                        textFieldSelectionManager82.clipboardManager = (ClipboardManager) composerImpl3.consume(CompositionLocalsKt.LocalClipboardManager);
                        textFieldSelectionManager82.textToolbar = (TextToolbar) composerImpl3.consume(CompositionLocalsKt.LocalTextToolbar);
                        textFieldSelectionManager82.hapticFeedBack = (HapticFeedback) composerImpl3.consume(CompositionLocalsKt.LocalHapticFeedback);
                        FocusRequester focusRequester62 = focusRequester;
                        textFieldSelectionManager82.focusRequester = focusRequester62;
                        final boolean z112 = !z3;
                        textFieldSelectionManager82.editable$delegate.setValue(Boolean.valueOf(z112));
                        textFieldSelectionManager82.enabled$delegate.setValue(Boolean.valueOf(z2));
                        rememberedValue3 = composerImpl.rememberedValue();
                        Object obj102 = rememberedValue3;
                        if (rememberedValue3 == neverEqualPolicy8) {
                        }
                        final CoroutineScope contextScope2 = ((CompositionScopedCoroutineScopeCanceller) obj102).coroutineScope;
                        rememberedValue4 = composerImpl.rememberedValue();
                        Object obj112 = rememberedValue4;
                        if (rememberedValue4 == neverEqualPolicy8) {
                        }
                        BringIntoViewRequesterImpl bringIntoViewRequesterImpl32 = (BringIntoViewRequesterImpl) obj112;
                        Modifier.Companion companion32 = Modifier.Companion.$$INSTANCE;
                        i9 = i8;
                        int i352 = i9 & 7168;
                        i10 = i9 & 57344;
                        textInputService2 = textInputService;
                        final TransformedText transformedText32 = transformedText;
                        int i362 = i7;
                        boolean changedInstance72 = composerImpl3.changedInstance(legacyTextFieldState82) | (i352 == 2048) | (i10 == 16384) | composerImpl3.changedInstance(textInputService2) | (i362 == 4);
                        i11 = (i9 & 112) ^ 48;
                        if (i11 <= 32) {
                            i12 = i10;
                            textInputService3 = textInputService2;
                            z7 = true;
                            changedInstance = changedInstance72 | z7 | composerImpl3.changedInstance(fabPlacement82) | composerImpl3.changedInstance(contextScope2) | composerImpl3.changedInstance(bringIntoViewRequesterImpl32) | composerImpl3.changedInstance(textFieldSelectionManager82);
                            rememberedValue5 = composerImpl.rememberedValue();
                            if (changedInstance) {
                            }
                            i13 = i352;
                            companion = companion32;
                            i14 = i12;
                            bringIntoViewRequesterImpl = bringIntoViewRequesterImpl32;
                            i15 = i9;
                            focusRequester2 = focusRequester62;
                            final TextInputService textInputService8222 = textInputService3;
                            fabPlacement = fabPlacement82;
                            textFieldSelectionManager = textFieldSelectionManager82;
                            i16 = i11;
                            undoManager2 = undoManager;
                            neverEqualPolicy = neverEqualPolicy8;
                            legacyTextFieldState3 = legacyTextFieldState82;
                            mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
                            Function1 function13222 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$focusModifier$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj12222) {
                                    TextLayoutResultProxy layoutResult;
                                    FocusStateImpl focusStateImpl = (FocusStateImpl) obj12222;
                                    LegacyTextFieldState legacyTextFieldState9222 = LegacyTextFieldState.this;
                                    if (legacyTextFieldState9222.getHasFocus() != focusStateImpl.isFocused()) {
                                        legacyTextFieldState9222.hasFocus$delegate.setValue(Boolean.valueOf(focusStateImpl.isFocused()));
                                        boolean hasFocus = legacyTextFieldState9222.getHasFocus();
                                        FabPlacement fabPlacement9 = fabPlacement;
                                        TextFieldValue textFieldValue3 = textFieldValue;
                                        if (hasFocus && z2 && !z3) {
                                            BasicTextKt.access$startInputSession(textInputService8222, legacyTextFieldState9222, textFieldValue3, imeOptions, fabPlacement9);
                                        } else {
                                            BasicTextKt.access$endInputSession(legacyTextFieldState9222);
                                        }
                                        if (focusStateImpl.isFocused() && (layoutResult = legacyTextFieldState9222.getLayoutResult()) != null) {
                                            JobKt.launch$default(contextScope2, null, null, new CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1(bringIntoViewRequesterImpl, textFieldValue3, legacyTextFieldState9222, layoutResult, fabPlacement9, null), 3);
                                        }
                                        if (!focusStateImpl.isFocused()) {
                                            textFieldSelectionManager82.m184deselect_kEHs6E$foundation_release(null);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            composerImpl3.updateRememberedValue(function13222);
                            rememberedValue5 = function13222;
                            focusable = FocusableKt.focusable(FocusTraversalKt.onFocusChanged(FocusTraversalKt.focusRequester(companion, focusRequester2), (Function1) rememberedValue5), z2, mutableInteractionSourceImpl2);
                            rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(Boolean.valueOf((z2 || z3) ? false : true), composerImpl3);
                            Unit unit222 = Unit.INSTANCE;
                            legacyTextFieldState4 = legacyTextFieldState3;
                            textInputService4 = textInputService3;
                            textFieldSelectionManager2 = textFieldSelectionManager;
                            i17 = i16;
                            changed = composerImpl3.changed(rememberUpdatedState) | composerImpl3.changedInstance(legacyTextFieldState4) | composerImpl3.changedInstance(textInputService4) | composerImpl3.changedInstance(textFieldSelectionManager2) | ((i17 <= 32 && composerImpl3.changed(imeOptions)) || (i15 & 48) == 32);
                            rememberedValue6 = composerImpl.rememberedValue();
                            neverEqualPolicy2 = neverEqualPolicy;
                            if (changed) {
                            }
                            modifier2 = focusable;
                            neverEqualPolicy3 = neverEqualPolicy2;
                            mutableState = rememberUpdatedState;
                            i18 = i17;
                            textFieldSelectionManager3 = textFieldSelectionManager2;
                            textInputService5 = textInputService4;
                            CoreTextFieldKt$CoreTextField$2$1 coreTextFieldKt$CoreTextField$2$1222 = new CoreTextFieldKt$CoreTextField$2$1(legacyTextFieldState4, rememberUpdatedState, textInputService4, textFieldSelectionManager2, imeOptions, null);
                            composerImpl3.updateRememberedValue(coreTextFieldKt$CoreTextField$2$1222);
                            rememberedValue6 = coreTextFieldKt$CoreTextField$2$1222;
                            AnchoredGroupPath.LaunchedEffect(composerImpl3, unit222, (Function2) rememberedValue6);
                            changedInstance2 = composerImpl3.changedInstance(legacyTextFieldState4);
                            Object rememberedValue17222 = composerImpl.rememberedValue();
                            Object obj12222 = rememberedValue17222;
                            if (!changedInstance2) {
                            }
                            LegacyTextFieldState$onValueChange$1 legacyTextFieldState$onValueChange$1322 = new LegacyTextFieldState$onValueChange$1(legacyTextFieldState4, 2);
                            composerImpl3.updateRememberedValue(legacyTextFieldState$onValueChange$1322);
                            obj12222 = legacyTextFieldState$onValueChange$1322;
                            Modifier pointerInput222 = SuspendingPointerInputFilterKt.pointerInput(companion, 8675309, new SelectionGesturesKt$updateSelectionTouchMode$1((Function1) obj12222, null));
                            int i37222 = i14;
                            i19 = i13;
                            fabPlacement2 = fabPlacement;
                            changedInstance3 = composerImpl3.changedInstance(legacyTextFieldState4) | (i37222 != 16384) | (i19 != 2048) | composerImpl3.changedInstance(fabPlacement2) | composerImpl3.changedInstance(textFieldSelectionManager3);
                            rememberedValue7 = composerImpl.rememberedValue();
                            if (changedInstance3) {
                            }
                            final FocusRequester focusRequester7222 = focusRequester2;
                            neverEqualPolicy4 = neverEqualPolicy3;
                            fabPlacement3 = fabPlacement2;
                            final TextFieldSelectionManager textFieldSelectionManager9222 = textFieldSelectionManager3;
                            focusRequester3 = focusRequester2;
                            i20 = i19;
                            Function1 function14222 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$pointerModifier$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj13) {
                                    SoftwareKeyboardController softwareKeyboardController2;
                                    long j6 = ((Offset) obj13).packedValue;
                                    LegacyTextFieldState legacyTextFieldState9222 = LegacyTextFieldState.this;
                                    if (!legacyTextFieldState9222.getHasFocus()) {
                                        focusRequester7222.focus$ui_release();
                                    } else if (!z3 && (softwareKeyboardController2 = legacyTextFieldState9222.keyboardController) != null) {
                                        ((DelegatingSoftwareKeyboardController) softwareKeyboardController2).show();
                                    }
                                    if (legacyTextFieldState9222.getHasFocus() && z2) {
                                        if (legacyTextFieldState9222.getHandleState() != HandleState.Selection) {
                                            TextLayoutResultProxy layoutResult = legacyTextFieldState9222.getLayoutResult();
                                            if (layoutResult != null) {
                                                int m143getOffsetForPosition3MmeM6k = layoutResult.m143getOffsetForPosition3MmeM6k(j6, true);
                                                fabPlacement3.transformedToOriginal(m143getOffsetForPosition3MmeM6k);
                                                legacyTextFieldState9222.onValueChange.invoke(TextFieldValue.m547copy3r_uNRQ$default((TextFieldValue) legacyTextFieldState9222.processor.mLifecycleOwner, null, TextRangeKt.TextRange(m143getOffsetForPosition3MmeM6k, m143getOffsetForPosition3MmeM6k), 5));
                                                if (legacyTextFieldState9222.textDelegate.text.text.length() > 0) {
                                                    legacyTextFieldState9222.handleState$delegate.setValue(HandleState.Cursor);
                                                }
                                            }
                                        } else {
                                            textFieldSelectionManager9222.m184deselect_kEHs6E$foundation_release(new Offset(j6));
                                        }
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            composerImpl3.updateRememberedValue(function14222);
                            rememberedValue7 = function14222;
                            Function1 function15222 = (Function1) rememberedValue7;
                            if (z2) {
                            }
                            DrawResult drawResult222 = textFieldSelectionManager3.mouseSelectionObserver;
                            TextFieldSelectionManager$cursorDragObserver$1 textFieldSelectionManager$cursorDragObserver$1222 = textFieldSelectionManager3.touchSelectionObserver;
                            then = pointerInput222.then(new SuspendPointerInputElement(drawResult222, textFieldSelectionManager$cursorDragObserver$1222, new SelectionGesturesKt$selectionGestureInput$1(drawResult222, textFieldSelectionManager$cursorDragObserver$1222, null), 4)).then(new PointerHoverIconModifierElement(false));
                            fabPlacement4 = fabPlacement3;
                            changedInstance4 = composerImpl3.changedInstance(legacyTextFieldState4) | (i362 != 4) | composerImpl3.changedInstance(fabPlacement4);
                            Object rememberedValue18222 = composerImpl.rememberedValue();
                            if (changedInstance4) {
                            }
                            AppBarKt$settleAppBar$2 appBarKt$settleAppBar$2222 = new AppBarKt$settleAppBar$2(legacyTextFieldState4, textFieldValue, fabPlacement4, 11);
                            composerImpl3.updateRememberedValue(appBarKt$settleAppBar$2222);
                            obj2 = appBarKt$settleAppBar$2222;
                            final Modifier drawBehind222 = ClipKt.drawBehind(companion, (Function1) obj2);
                            windowInfo2 = windowInfo;
                            changedInstance5 = composerImpl3.changedInstance(legacyTextFieldState4) | (i20 != 2048) | composerImpl3.changed(windowInfo2) | composerImpl3.changedInstance(textFieldSelectionManager3) | (i362 != 4) | composerImpl3.changedInstance(fabPlacement4);
                            Object rememberedValue19222 = composerImpl.rememberedValue();
                            if (changedInstance5) {
                            }
                            windowInfo3 = windowInfo2;
                            i21 = i362;
                            fabPlacement5 = fabPlacement4;
                            final TextFieldSelectionManager textFieldSelectionManager10222 = textFieldSelectionManager3;
                            modifier3 = then;
                            neverEqualPolicy6 = neverEqualPolicy5;
                            Function1 function16222 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$onPositionedModifier$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj13) {
                                    TextInputSession textInputSession2;
                                    LayoutCoordinates layoutCoordinates;
                                    LayoutCoordinates layoutCoordinates2;
                                    LayoutCoordinates layoutCoordinates3 = (LayoutCoordinates) obj13;
                                    LegacyTextFieldState legacyTextFieldState9222 = LegacyTextFieldState.this;
                                    legacyTextFieldState9222._layoutCoordinates = layoutCoordinates3;
                                    TextLayoutResultProxy layoutResult = legacyTextFieldState9222.getLayoutResult();
                                    if (layoutResult != null) {
                                        layoutResult.innerTextFieldCoordinates = layoutCoordinates3;
                                    }
                                    if (z2) {
                                        HandleState handleState = legacyTextFieldState9222.getHandleState();
                                        HandleState handleState2 = HandleState.Selection;
                                        TextFieldValue textFieldValue3 = textFieldValue;
                                        TextFieldSelectionManager textFieldSelectionManager11222 = textFieldSelectionManager10222;
                                        ParcelableSnapshotMutableState parcelableSnapshotMutableState = legacyTextFieldState9222.showCursorHandle$delegate;
                                        if (handleState == handleState2) {
                                            if (((Boolean) legacyTextFieldState9222.showFloatingToolbar$delegate.getValue()).booleanValue() && ((WindowInfoImpl) windowInfo3).isWindowFocused()) {
                                                textFieldSelectionManager11222.showSelectionToolbar$foundation_release();
                                            } else {
                                                textFieldSelectionManager11222.hideSelectionToolbar$foundation_release();
                                            }
                                            legacyTextFieldState9222.showSelectionHandleStart$delegate.setValue(Boolean.valueOf(SimpleLayoutKt.isSelectionHandleInVisibleBound(textFieldSelectionManager11222, true)));
                                            legacyTextFieldState9222.showSelectionHandleEnd$delegate.setValue(Boolean.valueOf(SimpleLayoutKt.isSelectionHandleInVisibleBound(textFieldSelectionManager11222, false)));
                                            parcelableSnapshotMutableState.setValue(Boolean.valueOf(TextRange.m521getCollapsedimpl(textFieldValue3.selection)));
                                        } else if (legacyTextFieldState9222.getHandleState() == HandleState.Cursor) {
                                            parcelableSnapshotMutableState.setValue(Boolean.valueOf(SimpleLayoutKt.isSelectionHandleInVisibleBound(textFieldSelectionManager11222, true)));
                                        }
                                        FabPlacement fabPlacement9 = fabPlacement5;
                                        BasicTextKt.notifyFocusedRect(legacyTextFieldState9222, textFieldValue3, fabPlacement9);
                                        TextLayoutResultProxy layoutResult2 = legacyTextFieldState9222.getLayoutResult();
                                        if (layoutResult2 != null && (textInputSession2 = legacyTextFieldState9222.inputSession) != null && legacyTextFieldState9222.getHasFocus() && (layoutCoordinates = layoutResult2.innerTextFieldCoordinates) != null && layoutCoordinates.isAttached() && (layoutCoordinates2 = layoutResult2.decorationBoxCoordinates) != null) {
                                            Recomposer$effectJob$1$1 recomposer$effectJob$1$1 = new Recomposer$effectJob$1$1(16, layoutCoordinates);
                                            Rect visibleBounds = SimpleLayoutKt.visibleBounds(layoutCoordinates);
                                            Rect localBoundingBoxOf = layoutCoordinates.localBoundingBoxOf(layoutCoordinates2, false);
                                            if (Intrinsics.areEqual((TextInputSession) textInputSession2.textInputService._currentInputSession.get(), textInputSession2)) {
                                                textInputSession2.platformTextInputService.updateTextLayoutResult(textFieldValue3, fabPlacement9, layoutResult2.value, recomposer$effectJob$1$1, visibleBounds, localBoundingBoxOf);
                                            }
                                        }
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            composerImpl3.updateRememberedValue(function16222);
                            obj3 = function16222;
                            final Modifier onGloballyPositioned322 = LayoutIdKt.onGloballyPositioned(companion, (Function1) obj3);
                            boolean changedInstance8222 = composerImpl3.changedInstance(transformedText32) | (i21 != 4) | (i20 != 2048) | composerImpl3.changed(false);
                            fabPlacement6 = fabPlacement5;
                            boolean changedInstance9222 = changedInstance8222 | (i37222 != 16384) | composerImpl3.changedInstance(legacyTextFieldState4) | composerImpl3.changedInstance(fabPlacement6) | composerImpl3.changedInstance(textFieldSelectionManager3);
                            i22 = i18;
                            textFieldSelectionManager4 = textFieldSelectionManager3;
                            z8 = changedInstance9222 | ((i22 <= 32 && composerImpl3.changed(imeOptions)) || (i15 & 48) == 32);
                            rememberedValue8 = composerImpl.rememberedValue();
                            if (z8) {
                            }
                            neverEqualPolicy7 = neverEqualPolicy6;
                            textFieldSelectionManager5 = textFieldSelectionManager4;
                            i23 = i22;
                            legacyTextFieldState5 = legacyTextFieldState4;
                            mutableState2 = mutableState;
                            final FocusRequester focusRequester8222 = focusRequester3;
                            Function1 function17222 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1$1

                                /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1$1$6, reason: invalid class name */
                                public final class AnonymousClass6 extends Lambda implements Function0 {
                                    public final /* synthetic */ Object $focusRequester;
                                    public final /* synthetic */ int $r8$classId = 0;
                                    public final /* synthetic */ boolean $readOnly;
                                    public final /* synthetic */ Object $state;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public AnonymousClass6(LegacyTextFieldState legacyTextFieldState, FocusRequester focusRequester, boolean z) {
                                        super(0);
                                        this.$state = legacyTextFieldState;
                                        this.$focusRequester = focusRequester;
                                        this.$readOnly = z;
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        SoftwareKeyboardController softwareKeyboardController;
                                        switch (this.$r8$classId) {
                                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                LegacyTextFieldState legacyTextFieldState = (LegacyTextFieldState) this.$state;
                                                if (!legacyTextFieldState.getHasFocus()) {
                                                    ((FocusRequester) this.$focusRequester).focus$ui_release();
                                                } else if (!this.$readOnly && (softwareKeyboardController = legacyTextFieldState.keyboardController) != null) {
                                                    ((DelegatingSoftwareKeyboardController) softwareKeyboardController).show();
                                                }
                                                return Boolean.TRUE;
                                            default:
                                                if (this.$readOnly) {
                                                    SavedStateRegistry savedStateRegistry = (SavedStateRegistry) this.$state;
                                                    savedStateRegistry.getClass();
                                                    String key = (String) this.$focusRequester;
                                                    Intrinsics.checkNotNullParameter(key, "key");
                                                    savedStateRegistry.components.remove(key);
                                                }
                                                return Unit.INSTANCE;
                                        }
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public AnonymousClass6(boolean z, SavedStateRegistry savedStateRegistry, String str) {
                                        super(0);
                                        this.$readOnly = z;
                                        this.$state = savedStateRegistry;
                                        this.$focusRequester = str;
                                    }
                                }

                                /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1$1$7, reason: invalid class name */
                                public final class AnonymousClass7 extends Lambda implements Function0 {
                                    public final /* synthetic */ TextFieldSelectionManager $manager;
                                    public final /* synthetic */ int $r8$classId;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public /* synthetic */ AnonymousClass7(TextFieldSelectionManager textFieldSelectionManager, int i) {
                                        super(0);
                                        this.$r8$classId = i;
                                        this.$manager = textFieldSelectionManager;
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        switch (this.$r8$classId) {
                                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                this.$manager.enterSelectionMode$foundation_release(true);
                                                break;
                                            case 1:
                                                this.$manager.paste$foundation_release();
                                                break;
                                            case 2:
                                                this.$manager.copy$foundation_release(true);
                                                break;
                                            case 3:
                                                this.$manager.cut$foundation_release();
                                                break;
                                            case 4:
                                                TextFieldSelectionManager textFieldSelectionManager = this.$manager;
                                                textFieldSelectionManager.copy$foundation_release(true);
                                                textFieldSelectionManager.hideSelectionToolbar$foundation_release();
                                                break;
                                            case OffsetKt.Right /* 5 */:
                                                TextFieldSelectionManager textFieldSelectionManager2 = this.$manager;
                                                textFieldSelectionManager2.cut$foundation_release();
                                                textFieldSelectionManager2.hideSelectionToolbar$foundation_release();
                                                break;
                                            case OffsetKt.End /* 6 */:
                                                TextFieldSelectionManager textFieldSelectionManager3 = this.$manager;
                                                textFieldSelectionManager3.paste$foundation_release();
                                                textFieldSelectionManager3.hideSelectionToolbar$foundation_release();
                                                break;
                                            default:
                                                this.$manager.selectAll$foundation_release();
                                                break;
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj13) {
                                    String str;
                                    LegacyTextFieldState legacyTextFieldState9222;
                                    boolean z12;
                                    int i38222 = 3;
                                    SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj13;
                                    TransformedText transformedText4 = TransformedText.this;
                                    KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
                                    SemanticsPropertyKey semanticsPropertyKey2 = SemanticsProperties.EditableText;
                                    KProperty[] kPropertyArr2 = SemanticsPropertiesKt.$$delegatedProperties;
                                    KProperty kProperty = kPropertyArr2[16];
                                    semanticsPropertyKey2.setValue(semanticsConfiguration, transformedText4.text);
                                    TextFieldValue textFieldValue3 = textFieldValue;
                                    SemanticsPropertyKey semanticsPropertyKey22 = SemanticsProperties.TextSelectionRange;
                                    KProperty kProperty2 = kPropertyArr2[17];
                                    long j6 = textFieldValue3.selection;
                                    semanticsPropertyKey22.setValue(semanticsConfiguration, new TextRange(j6));
                                    Unit unit2222 = Unit.INSTANCE;
                                    boolean z13 = z2;
                                    if (!z13) {
                                        semanticsConfiguration.set(SemanticsProperties.Disabled, unit2222);
                                    }
                                    boolean z14 = z3;
                                    boolean z15 = z13 && !z14;
                                    SemanticsPropertyKey semanticsPropertyKey3 = SemanticsProperties.IsEditable;
                                    KProperty kProperty3 = kPropertyArr2[23];
                                    semanticsPropertyKey3.setValue(semanticsConfiguration, Boolean.valueOf(z15));
                                    LegacyTextFieldState legacyTextFieldState10222 = legacyTextFieldState4;
                                    semanticsConfiguration.set(SemanticsActions.GetTextLayoutResult, new AccessibilityAction(null, new LegacyTextFieldState$onValueChange$1(legacyTextFieldState10222, i38222)));
                                    if (z15) {
                                        semanticsConfiguration.set(SemanticsActions.SetText, new AccessibilityAction(null, new LegacyTextFieldState$onValueChange$1(legacyTextFieldState10222, semanticsConfiguration)));
                                        str = null;
                                        legacyTextFieldState9222 = legacyTextFieldState10222;
                                        z12 = z14;
                                        semanticsConfiguration.set(SemanticsActions.InsertTextAtCursor, new AccessibilityAction(null, new SheetState$Companion$Saver$2(z3, z2, legacyTextFieldState10222, semanticsConfiguration, textFieldValue3)));
                                    } else {
                                        str = null;
                                        legacyTextFieldState9222 = legacyTextFieldState10222;
                                        z12 = z14;
                                    }
                                    FabPlacement fabPlacement9 = fabPlacement6;
                                    TextFieldSelectionManager textFieldSelectionManager11222 = textFieldSelectionManager5;
                                    semanticsConfiguration.set(SemanticsActions.SetSelection, new AccessibilityAction(str, new ContextMenuScope$item$1(fabPlacement9, z2, textFieldValue3, textFieldSelectionManager11222, legacyTextFieldState9222)));
                                    ImeOptions imeOptions3 = imeOptions;
                                    int i39222 = imeOptions3.imeAction;
                                    LegacyTextFieldState legacyTextFieldState11 = legacyTextFieldState9222;
                                    Recomposer$performRecompose$1$1 recomposer$performRecompose$1$1 = new Recomposer$performRecompose$1$1(legacyTextFieldState11, 6, imeOptions3);
                                    semanticsConfiguration.set(SemanticsProperties.ImeAction, new ImeAction(i39222));
                                    semanticsConfiguration.set(SemanticsActions.OnImeAction, new AccessibilityAction(str, recomposer$performRecompose$1$1));
                                    semanticsConfiguration.set(SemanticsActions.OnClick, new AccessibilityAction(str, new AnonymousClass6(legacyTextFieldState11, focusRequester8222, z12)));
                                    semanticsConfiguration.set(SemanticsActions.OnLongClick, new AccessibilityAction(str, new AnonymousClass7(textFieldSelectionManager11222, 0)));
                                    if (!TextRange.m521getCollapsedimpl(j6)) {
                                        semanticsConfiguration.set(SemanticsActions.CopyText, new AccessibilityAction(str, new AnonymousClass7(textFieldSelectionManager11222, 2)));
                                        if (z13 && !z12) {
                                            semanticsConfiguration.set(SemanticsActions.CutText, new AccessibilityAction(str, new AnonymousClass7(textFieldSelectionManager11222, 3)));
                                        }
                                    }
                                    if (z13 && !z12) {
                                        semanticsConfiguration.set(SemanticsActions.PasteText, new AccessibilityAction(str, new AnonymousClass7(textFieldSelectionManager11222, 1)));
                                    }
                                    return unit2222;
                                }
                            };
                            composerImpl3.updateRememberedValue(function17222);
                            rememberedValue8 = function17222;
                            Modifier semantics222 = SemanticsModifierKt.semantics(companion, true, (Function1) rememberedValue8);
                            NeverEqualPolicy neverEqualPolicy9222 = neverEqualPolicy7;
                            if (z2) {
                            }
                            float f222 = TextFieldCursorKt.DefaultCursorThickness;
                            if (z9) {
                            }
                            changedInstance6 = composerImpl3.changedInstance(textFieldSelectionManager6);
                            Object rememberedValue20222 = composerImpl.rememberedValue();
                            if (changedInstance6) {
                            }
                            i24 = 0;
                            CoreTextFieldKt$CoreTextField$3$1 coreTextFieldKt$CoreTextField$3$1222 = new CoreTextFieldKt$CoreTextField$3$1(textFieldSelectionManager6, i24);
                            composerImpl3.updateRememberedValue(coreTextFieldKt$CoreTextField$3$1222);
                            obj4 = coreTextFieldKt$CoreTextField$3$1222;
                            AnchoredGroupPath.DisposableEffect(textFieldSelectionManager6, (Function1) obj4, composerImpl3);
                            TextInputService textInputService9222 = textInputService5;
                            int i38222 = (composerImpl3.changedInstance(legacyTextFieldState5) ? 1 : 0) | (composerImpl3.changedInstance(textInputService9222) ? 1 : 0) | (i21 != 4 ? 1 : i24);
                            i25 = i23;
                            i26 = i38222 | (((i25 > 32 || !composerImpl3.changed(imeOptions)) && (i15 & 48) != 32) ? i24 : 1);
                            rememberedValue9 = composerImpl.rememberedValue();
                            if (i26 == 0) {
                            }
                            i27 = i25;
                            imeOptions2 = imeOptions;
                            i28 = i24;
                            Animatable$runAnimation$2.AnonymousClass1 anonymousClass1222 = new Animatable$runAnimation$2.AnonymousClass1(legacyTextFieldState5, textInputService9222, textFieldValue, imeOptions, 3);
                            composerImpl3.updateRememberedValue(anonymousClass1222);
                            rememberedValue9 = anonymousClass1222;
                            AnchoredGroupPath.DisposableEffect(imeOptions2, (Function1) rememberedValue9, composerImpl3);
                            if (i != 1) {
                            }
                            final int i39222 = imeOptions2.imeAction;
                            final LegacyTextFieldState$onValueChange$1 legacyTextFieldState$onValueChange$12222 = legacyTextFieldState5.onValueChange;
                            final LegacyTextFieldState legacyTextFieldState9222 = legacyTextFieldState5;
                            final TextFieldSelectionManager textFieldSelectionManager11222 = textFieldSelectionManager6;
                            final TextFieldSelectionManager textFieldSelectionManager12222 = textFieldSelectionManager6;
                            final UndoManager undoManager4222 = undoManager2;
                            Modifier composed222 = Actual_jvmKt.composed(companion, new Function3() { // from class: androidx.compose.foundation.text.TextFieldKeyInputKt$textFieldKeyInput$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj13, Object obj14, Object obj15) {
                                    ComposerImpl composerImpl4 = (ComposerImpl) obj14;
                                    ((Number) obj15).intValue();
                                    composerImpl4.startReplaceGroup(851809892);
                                    Object rememberedValue21 = composerImpl4.rememberedValue();
                                    NeverEqualPolicy neverEqualPolicy10 = Composer$Companion.Empty;
                                    if (rememberedValue21 == neverEqualPolicy10) {
                                        rememberedValue21 = new TextPreparedSelectionState();
                                        composerImpl4.updateRememberedValue(rememberedValue21);
                                    }
                                    TextPreparedSelectionState textPreparedSelectionState = (TextPreparedSelectionState) rememberedValue21;
                                    Object rememberedValue22 = composerImpl4.rememberedValue();
                                    if (rememberedValue22 == neverEqualPolicy10) {
                                        rememberedValue22 = new DeadKeyCombiner();
                                        composerImpl4.updateRememberedValue(rememberedValue22);
                                    }
                                    LegacyTextFieldState legacyTextFieldState10222 = LegacyTextFieldState.this;
                                    TextFieldSelectionManager textFieldSelectionManager13 = textFieldSelectionManager11222;
                                    TextFieldValue textFieldValue3 = textFieldValue;
                                    FabPlacement fabPlacement9 = fabPlacement6;
                                    UndoManager undoManager5 = undoManager4222;
                                    TextFieldKeyInput textFieldKeyInput = new TextFieldKeyInput(legacyTextFieldState10222, textFieldSelectionManager13, textFieldValue3, z112, r5, textPreparedSelectionState, fabPlacement9, undoManager5, (DeadKeyCombiner) rememberedValue22, legacyTextFieldState$onValueChange$12222, i39222);
                                    Modifier.Companion companion4222 = Modifier.Companion.$$INSTANCE;
                                    boolean changedInstance10 = composerImpl4.changedInstance(textFieldKeyInput);
                                    Object rememberedValue23 = composerImpl4.rememberedValue();
                                    if (changedInstance10 || rememberedValue23 == neverEqualPolicy10) {
                                        rememberedValue23 = new DSPHomeViewKt$GainCard$1$2$1(1, textFieldKeyInput, TextFieldKeyInput.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0, 1);
                                        composerImpl4.updateRememberedValue(rememberedValue23);
                                    }
                                    Modifier onKeyEvent = KeyEventType.onKeyEvent(companion4222, (Function1) ((FunctionReferenceImpl) rememberedValue23));
                                    composerImpl4.end(false);
                                    return onKeyEvent;
                                }
                            });
                            boolean booleanValue222 = ((Boolean) mutableState2.getValue()).booleanValue();
                            AndroidLegacyPlatformTextInputServiceAdapter androidLegacyPlatformTextInputServiceAdapter4222 = androidLegacyPlatformTextInputServiceAdapter;
                            i29 = (composerImpl3.changedInstance(legacyTextFieldState5) ? 1 : 0) | (((i27 > 32 || !composerImpl3.changed(imeOptions2)) && (i15 & 48) != 32) ? i28 : 1) | (composerImpl3.changedInstance(androidLegacyPlatformTextInputServiceAdapter4222) ? 1 : 0);
                            rememberedValue10 = composerImpl.rememberedValue();
                            if (i29 == 0) {
                            }
                            AndroidDialog_androidKt$Dialog$2$1 androidDialog_androidKt$Dialog$2$1222 = new AndroidDialog_androidKt$Dialog$2$1(legacyTextFieldState5, focusRequester3, imeOptions, androidLegacyPlatformTextInputServiceAdapter4222, 2);
                            composerImpl3.updateRememberedValue(androidDialog_androidKt$Dialog$2$1222);
                            rememberedValue10 = androidDialog_androidKt$Dialog$2$1222;
                            Modifier then2222 = KeyEventType.onPreviewKeyEvent(KeyEventType.onPreviewKeyEvent(HandwritingGesture_androidKt.legacyTextInputAdapter(modifier, androidLegacyPlatformTextInputServiceAdapter4222, legacyTextFieldState5, textFieldSelectionManager12222).then(StylusHandwritingKt.stylusHandwriting((Function0) rememberedValue10, booleanValue222)).then(modifier2), new ScaffoldKt$Scaffold$1$1(focusOwner2, 21, legacyTextFieldState5)), new ScaffoldKt$Scaffold$1$1(legacyTextFieldState5, 20, textFieldSelectionManager12222)).then(composed222);
                            final TextFieldScrollerPosition textFieldScrollerPosition3222 = textFieldScrollerPosition;
                            Modifier onGloballyPositioned2222 = LayoutIdKt.onGloballyPositioned(Actual_jvmKt.composed(then2222, new Function3() { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj13, Object obj14, Object obj15) {
                                    ComposerImpl composerImpl4 = (ComposerImpl) obj14;
                                    ((Number) obj15).intValue();
                                    composerImpl4.startReplaceGroup(805428266);
                                    boolean z12 = composerImpl4.consume(CompositionLocalsKt.LocalLayoutDirection) == LayoutDirection.Rtl;
                                    final TextFieldScrollerPosition textFieldScrollerPosition4 = TextFieldScrollerPosition.this;
                                    boolean z13 = ((Orientation) textFieldScrollerPosition4.orientation$delegate.getValue()) == Orientation.Vertical || !z12;
                                    boolean changed4 = composerImpl4.changed(textFieldScrollerPosition4);
                                    Object rememberedValue21 = composerImpl4.rememberedValue();
                                    Object obj16 = Composer$Companion.Empty;
                                    if (changed4 || rememberedValue21 == obj16) {
                                        rememberedValue21 = new Recomposer$effectJob$1$1(17, textFieldScrollerPosition4);
                                        composerImpl4.updateRememberedValue(rememberedValue21);
                                    }
                                    MutableState rememberUpdatedState2 = AnchoredGroupPath.rememberUpdatedState((Function1) rememberedValue21, composerImpl4);
                                    Object rememberedValue22 = composerImpl4.rememberedValue();
                                    if (rememberedValue22 == obj16) {
                                        Object defaultScrollableState = new DefaultScrollableState(new DraggableKt$rememberDraggableState$1$1(rememberUpdatedState2, 1));
                                        composerImpl4.updateRememberedValue(defaultScrollableState);
                                        rememberedValue22 = defaultScrollableState;
                                    }
                                    final ScrollableState scrollableState = (ScrollableState) rememberedValue22;
                                    boolean changed5 = composerImpl4.changed(scrollableState) | composerImpl4.changed(textFieldScrollerPosition4);
                                    Object rememberedValue23 = composerImpl4.rememberedValue();
                                    if (changed5 || rememberedValue23 == obj16) {
                                        rememberedValue23 = new ScrollableState(textFieldScrollerPosition4) { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1
                                            public final DerivedSnapshotState canScrollBackward$delegate;
                                            public final DerivedSnapshotState canScrollForward$delegate;

                                            {
                                                final int i40 = 0;
                                                this.canScrollForward$delegate = AnchoredGroupPath.derivedStateOf(new Function0() { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$canScrollForward$2
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(0);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        switch (i40) {
                                                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                                TextFieldScrollerPosition textFieldScrollerPosition5 = textFieldScrollerPosition4;
                                                                return Boolean.valueOf(textFieldScrollerPosition5.offset$delegate.getFloatValue() < textFieldScrollerPosition5.maximum$delegate.getFloatValue());
                                                            default:
                                                                return Boolean.valueOf(textFieldScrollerPosition4.offset$delegate.getFloatValue() > 0.0f);
                                                        }
                                                    }
                                                });
                                                final int i41 = 1;
                                                this.canScrollBackward$delegate = AnchoredGroupPath.derivedStateOf(new Function0() { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$canScrollForward$2
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(0);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        switch (i41) {
                                                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                                TextFieldScrollerPosition textFieldScrollerPosition5 = textFieldScrollerPosition4;
                                                                return Boolean.valueOf(textFieldScrollerPosition5.offset$delegate.getFloatValue() < textFieldScrollerPosition5.maximum$delegate.getFloatValue());
                                                            default:
                                                                return Boolean.valueOf(textFieldScrollerPosition4.offset$delegate.getFloatValue() > 0.0f);
                                                        }
                                                    }
                                                });
                                            }

                                            @Override // androidx.compose.foundation.gestures.ScrollableState
                                            public final float dispatchRawDelta(float f2222) {
                                                return ScrollableState.this.dispatchRawDelta(f2222);
                                            }

                                            @Override // androidx.compose.foundation.gestures.ScrollableState
                                            public final boolean getCanScrollBackward() {
                                                return ((Boolean) this.canScrollBackward$delegate.getValue()).booleanValue();
                                            }

                                            @Override // androidx.compose.foundation.gestures.ScrollableState
                                            public final boolean getCanScrollForward() {
                                                return ((Boolean) this.canScrollForward$delegate.getValue()).booleanValue();
                                            }

                                            @Override // androidx.compose.foundation.gestures.ScrollableState
                                            public final boolean isScrollInProgress() {
                                                return ScrollableState.this.isScrollInProgress();
                                            }

                                            @Override // androidx.compose.foundation.gestures.ScrollableState
                                            public final Object scroll(MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
                                                return ScrollableState.this.scroll(mutatePriority, function2, continuation);
                                            }
                                        };
                                        composerImpl4.updateRememberedValue(rememberedValue23);
                                    }
                                    Modifier scrollable = ScrollableKt.scrollable(Modifier.Companion.$$INSTANCE, (TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1) rememberedValue23, (Orientation) textFieldScrollerPosition4.orientation$delegate.getValue(), null, z2 && textFieldScrollerPosition4.maximum$delegate.getFloatValue() != 0.0f, z13, null, mutableInteractionSourceImpl, null);
                                    composerImpl4.end(false);
                                    return scrollable;
                                }
                            }).then(modifier3).then(semantics222), new LegacyTextFieldState$onValueChange$1(legacyTextFieldState5, 1));
                            if (z2) {
                            }
                            if (i28 != 0) {
                            }
                            final LegacyTextFieldState legacyTextFieldState10222 = legacyTextFieldState5;
                            final Modifier companion4222 = companion2;
                            final BringIntoViewRequesterImpl bringIntoViewRequesterImpl4222 = bringIntoViewRequesterImpl;
                            final boolean r15222 = i28;
                            CoreTextFieldRootBox(onGloballyPositioned2222, textFieldSelectionManager12222, ThreadMap_jvmKt.rememberComposableLambda(-374338080, new Function2() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj13, Object obj14) {
                                    ComposerImpl composerImpl4 = (ComposerImpl) obj13;
                                    if ((((Number) obj14).intValue() & 3) == 2 && composerImpl4.getSkipping()) {
                                        composerImpl4.skipToGroupEnd();
                                    } else {
                                        final LegacyTextFieldState legacyTextFieldState11 = legacyTextFieldState10222;
                                        final TextFieldValue textFieldValue3 = textFieldValue;
                                        final TextFieldSelectionManager textFieldSelectionManager13 = textFieldSelectionManager12222;
                                        final FabPlacement fabPlacement9 = fabPlacement6;
                                        final Density density4 = density2;
                                        final TextStyle textStyle2 = textStyle;
                                        final int i40 = i2;
                                        final int i41 = i;
                                        final TextFieldScrollerPosition textFieldScrollerPosition4 = textFieldScrollerPosition3222;
                                        final ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0 viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda02 = viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
                                        final Modifier modifier4 = companion4222;
                                        final Modifier modifier5 = drawBehind222;
                                        final Modifier modifier6 = onGloballyPositioned322;
                                        final Modifier modifier7 = companion;
                                        final BringIntoViewRequesterImpl bringIntoViewRequesterImpl5 = bringIntoViewRequesterImpl4222;
                                        final boolean z12 = r15222;
                                        final boolean z13 = z3;
                                        final Function1 function18 = function12;
                                        Function3.this.invoke(ThreadMap_jvmKt.rememberComposableLambda(2032502107, new Function2() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(2);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj15, Object obj16) {
                                                Modifier verticalScrollLayoutModifier;
                                                ComposerImpl composerImpl5 = (ComposerImpl) obj15;
                                                if ((((Number) obj16).intValue() & 3) == 2 && composerImpl5.getSkipping()) {
                                                    composerImpl5.skipToGroupEnd();
                                                } else {
                                                    Modifier.Companion companion5 = Modifier.Companion.$$INSTANCE;
                                                    final LegacyTextFieldState legacyTextFieldState12 = LegacyTextFieldState.this;
                                                    Modifier m99heightInVpY3zN4$default = SizeKt.m99heightInVpY3zN4$default(companion5, ((Dp) legacyTextFieldState12.minHeightForSingleLineField$delegate.getValue()).value, 0.0f, 2);
                                                    final int i42 = i40;
                                                    final int i43 = i41;
                                                    final TextStyle textStyle3 = textStyle2;
                                                    Modifier composed2222 = Actual_jvmKt.composed(m99heightInVpY3zN4$default, new Function3() { // from class: androidx.compose.foundation.text.HeightInLinesModifierKt$heightInLines$2
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        {
                                                            super(3);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function3
                                                        public final Object invoke(Object obj17, Object obj18, Object obj19) {
                                                            ComposerImpl composerImpl6 = (ComposerImpl) obj18;
                                                            ((Number) obj19).intValue();
                                                            composerImpl6.startReplaceGroup(408240218);
                                                            int i44 = i42;
                                                            int i45 = i43;
                                                            BasicTextKt.validateMinMaxLines(i44, i45);
                                                            Modifier.Companion companion6 = Modifier.Companion.$$INSTANCE;
                                                            if (i44 == 1 && i45 == Integer.MAX_VALUE) {
                                                                composerImpl6.end(false);
                                                                return companion6;
                                                            }
                                                            Density density5 = (Density) composerImpl6.consume(CompositionLocalsKt.LocalDensity);
                                                            FontFamily.Resolver resolver3 = (FontFamily.Resolver) composerImpl6.consume(CompositionLocalsKt.LocalFontFamilyResolver);
                                                            LayoutDirection layoutDirection = (LayoutDirection) composerImpl6.consume(CompositionLocalsKt.LocalLayoutDirection);
                                                            TextStyle textStyle4 = textStyle3;
                                                            boolean changed4 = composerImpl6.changed(textStyle4) | composerImpl6.changed(layoutDirection);
                                                            Object rememberedValue21 = composerImpl6.rememberedValue();
                                                            NeverEqualPolicy neverEqualPolicy10 = Composer$Companion.Empty;
                                                            if (changed4 || rememberedValue21 == neverEqualPolicy10) {
                                                                rememberedValue21 = TsUtil.resolveDefaults(textStyle4, layoutDirection);
                                                                composerImpl6.updateRememberedValue(rememberedValue21);
                                                            }
                                                            TextStyle textStyle5 = (TextStyle) rememberedValue21;
                                                            boolean changed5 = composerImpl6.changed(resolver3) | composerImpl6.changed(textStyle5);
                                                            Object rememberedValue22 = composerImpl6.rememberedValue();
                                                            if (changed5 || rememberedValue22 == neverEqualPolicy10) {
                                                                SpanStyle spanStyle = textStyle5.spanStyle;
                                                                FontFamily fontFamily = spanStyle.fontFamily;
                                                                FontWeight fontWeight = spanStyle.fontWeight;
                                                                if (fontWeight == null) {
                                                                    fontWeight = FontWeight.Normal;
                                                                }
                                                                FontStyle fontStyle = spanStyle.fontStyle;
                                                                int i46 = fontStyle != null ? fontStyle.value : 0;
                                                                FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                                                                rememberedValue22 = ((FontFamilyResolverImpl) resolver3).m537resolveDPcqOEQ(fontFamily, fontWeight, i46, fontSynthesis != null ? fontSynthesis.value : 1);
                                                                composerImpl6.updateRememberedValue(rememberedValue22);
                                                            }
                                                            State state = (State) rememberedValue22;
                                                            boolean changed6 = composerImpl6.changed(state.getValue()) | composerImpl6.changed(density5) | composerImpl6.changed(resolver3) | composerImpl6.changed(textStyle4) | composerImpl6.changed(layoutDirection);
                                                            Object rememberedValue23 = composerImpl6.rememberedValue();
                                                            if (changed6 || rememberedValue23 == neverEqualPolicy10) {
                                                                rememberedValue23 = Integer.valueOf((int) (TextFieldDelegateKt.computeSizeForDefaultText(textStyle5, density5, resolver3, TextFieldDelegateKt.EmptyTextReplacement, 1) & 4294967295L));
                                                                composerImpl6.updateRememberedValue(rememberedValue23);
                                                            }
                                                            int intValue = ((Number) rememberedValue23).intValue();
                                                            boolean changed7 = composerImpl6.changed(textStyle4) | composerImpl6.changed(density5) | composerImpl6.changed(resolver3) | composerImpl6.changed(layoutDirection) | composerImpl6.changed(state.getValue());
                                                            Object rememberedValue24 = composerImpl6.rememberedValue();
                                                            if (changed7 || rememberedValue24 == neverEqualPolicy10) {
                                                                StringBuilder sb = new StringBuilder();
                                                                String str = TextFieldDelegateKt.EmptyTextReplacement;
                                                                sb.append(str);
                                                                sb.append('\n');
                                                                sb.append(str);
                                                                rememberedValue24 = Integer.valueOf((int) (TextFieldDelegateKt.computeSizeForDefaultText(textStyle5, density5, resolver3, sb.toString(), 2) & 4294967295L));
                                                                composerImpl6.updateRememberedValue(rememberedValue24);
                                                            }
                                                            int intValue2 = ((Number) rememberedValue24).intValue() - intValue;
                                                            Integer valueOf = i44 == 1 ? null : Integer.valueOf(((i44 - 1) * intValue2) + intValue);
                                                            Integer valueOf2 = i45 != Integer.MAX_VALUE ? Integer.valueOf(((i45 - 1) * intValue2) + intValue) : null;
                                                            Modifier m98heightInVpY3zN4 = SizeKt.m98heightInVpY3zN4(companion6, valueOf != null ? density5.mo56toDpu2uoSUM(valueOf.intValue()) : Float.NaN, valueOf2 != null ? density5.mo56toDpu2uoSUM(valueOf2.intValue()) : Float.NaN);
                                                            composerImpl6.end(false);
                                                            return m98heightInVpY3zN4;
                                                        }
                                                    });
                                                    boolean changedInstance10 = composerImpl5.changedInstance(legacyTextFieldState12);
                                                    Object rememberedValue21 = composerImpl5.rememberedValue();
                                                    if (changedInstance10 || rememberedValue21 == Composer$Companion.Empty) {
                                                        rememberedValue21 = new Pending$keyMap$2(10, legacyTextFieldState12);
                                                        composerImpl5.updateRememberedValue(rememberedValue21);
                                                    }
                                                    Function0 function0 = (Function0) rememberedValue21;
                                                    TextFieldScrollerPosition textFieldScrollerPosition5 = textFieldScrollerPosition4;
                                                    Orientation orientation2 = (Orientation) textFieldScrollerPosition5.orientation$delegate.getValue();
                                                    final TextFieldValue textFieldValue4 = textFieldValue3;
                                                    int i44 = TextRange.$r8$clinit;
                                                    long j6 = textFieldValue4.selection;
                                                    int i45 = (int) (j6 >> 32);
                                                    long j7 = textFieldScrollerPosition5.previousSelection;
                                                    if (i45 == ((int) (j7 >> 32)) && (i45 = (int) (j6 & 4294967295L)) == ((int) (4294967295L & j7))) {
                                                        i45 = TextRange.m524getMinimpl(j6);
                                                    }
                                                    textFieldScrollerPosition5.previousSelection = j6;
                                                    TransformedText filterWithValidation2 = BasicTextKt.filterWithValidation(viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda02, textFieldValue4.annotatedString);
                                                    int ordinal = orientation2.ordinal();
                                                    if (ordinal == 0) {
                                                        verticalScrollLayoutModifier = new VerticalScrollLayoutModifier(textFieldScrollerPosition5, i45, filterWithValidation2, function0);
                                                    } else {
                                                        if (ordinal != 1) {
                                                            throw new HttpException();
                                                        }
                                                        verticalScrollLayoutModifier = new HorizontalScrollLayoutModifier(textFieldScrollerPosition5, i45, filterWithValidation2, function0);
                                                    }
                                                    Modifier bringIntoViewRequester = ScrollIntoView.bringIntoViewRequester(Actual_jvmKt.composed(ClipKt.clipToBounds(composed2222).then(verticalScrollLayoutModifier).then(modifier4).then(modifier5), new TextFieldSizeKt$textFieldMinSize$1(0, textStyle3)).then(modifier6).then(modifier7), bringIntoViewRequesterImpl5);
                                                    final FabPlacement fabPlacement10 = fabPlacement9;
                                                    final TextFieldSelectionManager textFieldSelectionManager14 = textFieldSelectionManager13;
                                                    final Density density5 = density4;
                                                    final int i46 = i41;
                                                    final boolean z14 = z12;
                                                    final boolean z15 = z13;
                                                    final Function1 function19 = function18;
                                                    SimpleLayoutKt.SimpleLayout(bringIntoViewRequester, ThreadMap_jvmKt.rememberComposableLambda(-363167407, new Function2() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.5.1.1
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        {
                                                            super(2);
                                                        }

                                                        /* JADX WARN: Code restructure failed: missing block: B:22:0x0095, code lost:
                                                        
                                                            if (r2 != false) goto L26;
                                                         */
                                                        @Override // kotlin.jvm.functions.Function2
                                                        /*
                                                            Code decompiled incorrectly, please refer to instructions dump.
                                                        */
                                                        public final Object invoke(Object obj17, Object obj18) {
                                                            ComposerImpl composerImpl6 = (ComposerImpl) obj17;
                                                            if ((((Number) obj18).intValue() & 3) == 2 && composerImpl6.getSkipping()) {
                                                                composerImpl6.skipToGroupEnd();
                                                            } else {
                                                                final TextFieldValue textFieldValue5 = textFieldValue4;
                                                                final FabPlacement fabPlacement11 = fabPlacement10;
                                                                final LegacyTextFieldState legacyTextFieldState13 = legacyTextFieldState12;
                                                                final Density density6 = density5;
                                                                final int i47 = i46;
                                                                final Function1 function110 = function19;
                                                                MeasurePolicy measurePolicy = new MeasurePolicy() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.5.1.1.2
                                                                    @Override // androidx.compose.ui.layout.MeasurePolicy
                                                                    public final int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i48) {
                                                                        LegacyTextFieldState legacyTextFieldState14 = LegacyTextFieldState.this;
                                                                        legacyTextFieldState14.textDelegate.layoutIntrinsics(intrinsicMeasureScope.getLayoutDirection());
                                                                        Request.Builder builder2 = legacyTextFieldState14.textDelegate.paragraphIntrinsics;
                                                                        if (builder2 != null) {
                                                                            return BasicTextKt.ceilToIntPx(builder2.getMaxIntrinsicWidth());
                                                                        }
                                                                        throw new IllegalStateException("layoutIntrinsics must be called first");
                                                                    }

                                                                    /* JADX WARN: Removed duplicated region for block: B:40:0x01f1  */
                                                                    /* JADX WARN: Removed duplicated region for block: B:46:0x0221  */
                                                                    /* JADX WARN: Removed duplicated region for block: B:50:0x022d  */
                                                                    /* JADX WARN: Removed duplicated region for block: B:52:0x0218  */
                                                                    /* JADX WARN: Removed duplicated region for block: B:68:0x0140  */
                                                                    /* JADX WARN: Removed duplicated region for block: B:75:0x0156  */
                                                                    /* JADX WARN: Removed duplicated region for block: B:87:0x0272  */
                                                                    @Override // androidx.compose.ui.layout.MeasurePolicy
                                                                    /* renamed from: measure-3p2s80s */
                                                                    /*
                                                                        Code decompiled incorrectly, please refer to instructions dump.
                                                                    */
                                                                    public final MeasureResult mo12measure3p2s80s(MeasureScope measureScope, List list, long j8) {
                                                                        boolean z16;
                                                                        TextLayoutResultProxy textLayoutResultProxy;
                                                                        TextLayoutResult textLayoutResult;
                                                                        LegacyTextFieldState legacyTextFieldState14;
                                                                        int m567getMinWidthimpl;
                                                                        int m565getMaxWidthimpl;
                                                                        Request.Builder builder2;
                                                                        TextLayoutResult textLayoutResult2;
                                                                        AnonymousClass2 anonymousClass2;
                                                                        LegacyTextFieldState legacyTextFieldState15;
                                                                        LegacyTextFieldState legacyTextFieldState16 = LegacyTextFieldState.this;
                                                                        Snapshot currentThreadSnapshot = SnapshotIdSetKt.getCurrentThreadSnapshot();
                                                                        Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
                                                                        Snapshot makeCurrentNonObservable = SnapshotIdSetKt.makeCurrentNonObservable(currentThreadSnapshot);
                                                                        try {
                                                                            TextLayoutResultProxy layoutResult = legacyTextFieldState16.getLayoutResult();
                                                                            TextLayoutResult textLayoutResult3 = layoutResult != null ? layoutResult.value : null;
                                                                            TextDelegate textDelegate2 = legacyTextFieldState16.textDelegate;
                                                                            LayoutDirection layoutDirection = measureScope.getLayoutDirection();
                                                                            int i48 = textDelegate2.overflow;
                                                                            boolean z17 = textDelegate2.softWrap;
                                                                            int i49 = textDelegate2.maxLines;
                                                                            if (textLayoutResult3 != null) {
                                                                                MultiParagraph multiParagraph = textLayoutResult3.multiParagraph;
                                                                                if (!multiParagraph.intrinsics.getHasStaleResolvedFonts()) {
                                                                                    TextLayoutInput textLayoutInput = textLayoutResult3.layoutInput;
                                                                                    if (Intrinsics.areEqual(textLayoutInput.text, textDelegate2.text) && textLayoutInput.style.hasSameLayoutAffectingAttributes(textDelegate2.style) && Intrinsics.areEqual(textLayoutInput.placeholders, textDelegate2.placeholders) && textLayoutInput.maxLines == i49 && textLayoutInput.softWrap == z17 && WindowCompat.m608equalsimpl0$1(textLayoutInput.overflow, i48) && Intrinsics.areEqual(textLayoutInput.density, textDelegate2.density) && textLayoutInput.layoutDirection == layoutDirection && Intrinsics.areEqual(textLayoutInput.fontFamilyResolver, textDelegate2.fontFamilyResolver)) {
                                                                                        int m567getMinWidthimpl2 = Constraints.m567getMinWidthimpl(j8);
                                                                                        z16 = z17;
                                                                                        long j9 = textLayoutInput.constraints;
                                                                                        if (m567getMinWidthimpl2 == Constraints.m567getMinWidthimpl(j9) && ((!z16 && !WindowCompat.m608equalsimpl0$1(i48, 2)) || (Constraints.m565getMaxWidthimpl(j8) == Constraints.m565getMaxWidthimpl(j9) && Constraints.m564getMaxHeightimpl(j8) == Constraints.m564getMaxHeightimpl(j9)))) {
                                                                                            legacyTextFieldState14 = legacyTextFieldState16;
                                                                                            textLayoutResult = textLayoutResult3;
                                                                                            textLayoutResultProxy = layoutResult;
                                                                                            textLayoutResult2 = new TextLayoutResult(new TextLayoutInput(textLayoutInput.text, textDelegate2.style, textLayoutInput.placeholders, textLayoutInput.maxLines, textLayoutInput.softWrap, textLayoutInput.overflow, textLayoutInput.density, textLayoutInput.layoutDirection, textLayoutInput.fontFamilyResolver, j8), multiParagraph, MathKt.m715constrain4WqzIAM(j8, IntSizeKt.IntSize(BasicTextKt.ceilToIntPx(multiParagraph.width), BasicTextKt.ceilToIntPx(multiParagraph.height))));
                                                                                            long j10222 = textLayoutResult2.size;
                                                                                            Integer valueOf322 = Integer.valueOf((int) (j10222 >> 32));
                                                                                            Integer valueOf2222 = Integer.valueOf((int) (j10222 & 4294967295L));
                                                                                            int intValue322 = valueOf322.intValue();
                                                                                            int intValue2222 = valueOf2222.intValue();
                                                                                            if (Intrinsics.areEqual(textLayoutResult, textLayoutResult2)) {
                                                                                                TextLayoutResultProxy textLayoutResultProxy2 = textLayoutResultProxy;
                                                                                                TextLayoutResultProxy textLayoutResultProxy3 = new TextLayoutResultProxy(textLayoutResultProxy2 != null ? textLayoutResultProxy2.decorationBoxCoordinates : null, textLayoutResult2);
                                                                                                legacyTextFieldState15 = legacyTextFieldState14;
                                                                                                legacyTextFieldState15.layoutResultState.setValue(textLayoutResultProxy3);
                                                                                                legacyTextFieldState15.isLayoutResultStale = false;
                                                                                                anonymousClass2 = this;
                                                                                                function110.invoke(textLayoutResult2);
                                                                                                BasicTextKt.notifyFocusedRect(legacyTextFieldState15, textFieldValue5, fabPlacement11);
                                                                                            } else {
                                                                                                anonymousClass2 = this;
                                                                                                legacyTextFieldState15 = legacyTextFieldState14;
                                                                                            }
                                                                                            legacyTextFieldState15.minHeightForSingleLineField$delegate.setValue(new Dp(density6.mo56toDpu2uoSUM(i47 != 1 ? BasicTextKt.ceilToIntPx(textLayoutResult2.multiParagraph.getLineBottom(0)) : 0)));
                                                                                            return measureScope.layout$1(intValue322, intValue2222, MapsKt__MapsKt.mapOf(new Pair(AlignmentLineKt.FirstBaseline, Integer.valueOf(Math.round(textLayoutResult2.firstBaseline))), new Pair(AlignmentLineKt.LastBaseline, Integer.valueOf(Math.round(textLayoutResult2.lastBaseline)))), TextFieldKeyInput$process$2$3.INSTANCE$3);
                                                                                        }
                                                                                        textLayoutResultProxy = layoutResult;
                                                                                        textLayoutResult = textLayoutResult3;
                                                                                        legacyTextFieldState14 = legacyTextFieldState16;
                                                                                        textDelegate2.layoutIntrinsics(layoutDirection);
                                                                                        m567getMinWidthimpl = Constraints.m567getMinWidthimpl(j8);
                                                                                        m565getMaxWidthimpl = ((!z16 || WindowCompat.m608equalsimpl0$1(i48, 2)) && Constraints.m561getHasBoundedWidthimpl(j8)) ? Constraints.m565getMaxWidthimpl(j8) : Integer.MAX_VALUE;
                                                                                        int i50 = (z16 && WindowCompat.m608equalsimpl0$1(i48, 2)) ? 1 : i49;
                                                                                        if (m567getMinWidthimpl != m565getMaxWidthimpl) {
                                                                                            Request.Builder builder3 = textDelegate2.paragraphIntrinsics;
                                                                                            if (builder3 == null) {
                                                                                                throw new IllegalStateException("layoutIntrinsics must be called first");
                                                                                            }
                                                                                            m565getMaxWidthimpl = Collections.coerceIn(BasicTextKt.ceilToIntPx(builder3.getMaxIntrinsicWidth()), m567getMinWidthimpl, m565getMaxWidthimpl);
                                                                                        }
                                                                                        builder2 = textDelegate2.paragraphIntrinsics;
                                                                                        if (builder2 != null) {
                                                                                            throw new IllegalStateException("layoutIntrinsics must be called first");
                                                                                        }
                                                                                        int m564getMaxHeightimpl = Constraints.m564getMaxHeightimpl(j8);
                                                                                        int min2 = Math.min(0, 262142);
                                                                                        int min3 = m565getMaxWidthimpl == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(m565getMaxWidthimpl, 262142);
                                                                                        int access$maxAllowedForSize = MathKt.access$maxAllowedForSize(min3 == Integer.MAX_VALUE ? min2 : min3);
                                                                                        MultiParagraph multiParagraph2 = new MultiParagraph(builder2, MathKt.Constraints(min2, min3, Math.min(access$maxAllowedForSize, 0), m564getMaxHeightimpl != Integer.MAX_VALUE ? Math.min(access$maxAllowedForSize, m564getMaxHeightimpl) : Integer.MAX_VALUE), i50, WindowCompat.m608equalsimpl0$1(i48, 2));
                                                                                        textLayoutResult2 = new TextLayoutResult(new TextLayoutInput(textDelegate2.text, textDelegate2.style, textDelegate2.placeholders, textDelegate2.maxLines, textDelegate2.softWrap, textDelegate2.overflow, textDelegate2.density, layoutDirection, textDelegate2.fontFamilyResolver, j8), multiParagraph2, MathKt.m715constrain4WqzIAM(j8, IntSizeKt.IntSize(BasicTextKt.ceilToIntPx(multiParagraph2.width), BasicTextKt.ceilToIntPx(multiParagraph2.height))));
                                                                                        long j102222 = textLayoutResult2.size;
                                                                                        Integer valueOf3222 = Integer.valueOf((int) (j102222 >> 32));
                                                                                        Integer valueOf22222 = Integer.valueOf((int) (j102222 & 4294967295L));
                                                                                        int intValue3222 = valueOf3222.intValue();
                                                                                        int intValue22222 = valueOf22222.intValue();
                                                                                        if (Intrinsics.areEqual(textLayoutResult, textLayoutResult2)) {
                                                                                        }
                                                                                        legacyTextFieldState15.minHeightForSingleLineField$delegate.setValue(new Dp(density6.mo56toDpu2uoSUM(i47 != 1 ? BasicTextKt.ceilToIntPx(textLayoutResult2.multiParagraph.getLineBottom(0)) : 0)));
                                                                                        return measureScope.layout$1(intValue3222, intValue22222, MapsKt__MapsKt.mapOf(new Pair(AlignmentLineKt.FirstBaseline, Integer.valueOf(Math.round(textLayoutResult2.firstBaseline))), new Pair(AlignmentLineKt.LastBaseline, Integer.valueOf(Math.round(textLayoutResult2.lastBaseline)))), TextFieldKeyInput$process$2$3.INSTANCE$3);
                                                                                    }
                                                                                }
                                                                            }
                                                                            z16 = z17;
                                                                            textLayoutResultProxy = layoutResult;
                                                                            textLayoutResult = textLayoutResult3;
                                                                            legacyTextFieldState14 = legacyTextFieldState16;
                                                                            textDelegate2.layoutIntrinsics(layoutDirection);
                                                                            m567getMinWidthimpl = Constraints.m567getMinWidthimpl(j8);
                                                                            if (z16) {
                                                                            }
                                                                            if (z16) {
                                                                            }
                                                                            if (m567getMinWidthimpl != m565getMaxWidthimpl) {
                                                                            }
                                                                            builder2 = textDelegate2.paragraphIntrinsics;
                                                                            if (builder2 != null) {
                                                                            }
                                                                        } finally {
                                                                            SnapshotIdSetKt.restoreNonObservable(currentThreadSnapshot, makeCurrentNonObservable, readObserver);
                                                                        }
                                                                    }
                                                                };
                                                                Modifier.Companion companion6 = Modifier.Companion.$$INSTANCE;
                                                                int i48 = composerImpl6.compoundKeyHash;
                                                                PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl6.currentCompositionLocalScope();
                                                                Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl6, companion6);
                                                                ComposeUiNode.Companion.getClass();
                                                                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                                                                composerImpl6.startReusableNode();
                                                                if (composerImpl6.inserting) {
                                                                    composerImpl6.createNode(layoutNode$Companion$Constructor$1);
                                                                } else {
                                                                    composerImpl6.useNode();
                                                                }
                                                                AnchoredGroupPath.m237setimpl(composerImpl6, measurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                                                AnchoredGroupPath.m237setimpl(composerImpl6, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                                                if (composerImpl6.inserting || !Intrinsics.areEqual(composerImpl6.rememberedValue(), Integer.valueOf(i48))) {
                                                                    Scale$$ExternalSyntheticOutline0.m(i48, composerImpl6, i48, composeUiNode$Companion$SetModifier$1);
                                                                }
                                                                AnchoredGroupPath.m237setimpl(composerImpl6, materializeModifier, ComposeUiNode.Companion.SetModifier);
                                                                boolean z16 = true;
                                                                composerImpl6.end(true);
                                                                HandleState handleState = legacyTextFieldState13.getHandleState();
                                                                HandleState handleState2 = HandleState.None;
                                                                boolean z17 = z14;
                                                                if (handleState != handleState2 && legacyTextFieldState13.getLayoutCoordinates() != null) {
                                                                    LayoutCoordinates layoutCoordinates = legacyTextFieldState13.getLayoutCoordinates();
                                                                    Intrinsics.checkNotNull(layoutCoordinates);
                                                                    if (layoutCoordinates.isAttached()) {
                                                                    }
                                                                }
                                                                z16 = false;
                                                                TextFieldSelectionManager textFieldSelectionManager15 = TextFieldSelectionManager.this;
                                                                BasicTextKt.access$SelectionToolbarAndHandles(textFieldSelectionManager15, z16, composerImpl6, 0);
                                                                if (legacyTextFieldState13.getHandleState() == HandleState.Cursor && !z15 && z17) {
                                                                    composerImpl6.startReplaceGroup(-2032274);
                                                                    BasicTextKt.TextFieldCursorHandle(textFieldSelectionManager15, composerImpl6, 0);
                                                                    composerImpl6.end(false);
                                                                } else {
                                                                    composerImpl6.startReplaceGroup(-1955394);
                                                                    composerImpl6.end(false);
                                                                }
                                                            }
                                                            return Unit.INSTANCE;
                                                        }
                                                    }, composerImpl5), composerImpl5, 48);
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        }, composerImpl4), composerImpl4, 6);
                                    }
                                    return Unit.INSTANCE;
                                }
                            }, composerImpl), composerImpl, 384);
                        }
                        i12 = i10;
                        textInputService3 = textInputService2;
                        if ((i9 & 48) != 32) {
                        }
                        z7 = true;
                        changedInstance = changedInstance72 | z7 | composerImpl3.changedInstance(fabPlacement82) | composerImpl3.changedInstance(contextScope2) | composerImpl3.changedInstance(bringIntoViewRequesterImpl32) | composerImpl3.changedInstance(textFieldSelectionManager82);
                        rememberedValue5 = composerImpl.rememberedValue();
                        if (changedInstance) {
                        }
                        i13 = i352;
                        companion = companion32;
                        i14 = i12;
                        bringIntoViewRequesterImpl = bringIntoViewRequesterImpl32;
                        i15 = i9;
                        focusRequester2 = focusRequester62;
                        final TextInputService textInputService82222 = textInputService3;
                        fabPlacement = fabPlacement82;
                        textFieldSelectionManager = textFieldSelectionManager82;
                        i16 = i11;
                        undoManager2 = undoManager;
                        neverEqualPolicy = neverEqualPolicy8;
                        legacyTextFieldState3 = legacyTextFieldState82;
                        mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
                        Function1 function132222 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$focusModifier$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj122222) {
                                TextLayoutResultProxy layoutResult;
                                FocusStateImpl focusStateImpl = (FocusStateImpl) obj122222;
                                LegacyTextFieldState legacyTextFieldState92222 = LegacyTextFieldState.this;
                                if (legacyTextFieldState92222.getHasFocus() != focusStateImpl.isFocused()) {
                                    legacyTextFieldState92222.hasFocus$delegate.setValue(Boolean.valueOf(focusStateImpl.isFocused()));
                                    boolean hasFocus = legacyTextFieldState92222.getHasFocus();
                                    FabPlacement fabPlacement9 = fabPlacement;
                                    TextFieldValue textFieldValue3 = textFieldValue;
                                    if (hasFocus && z2 && !z3) {
                                        BasicTextKt.access$startInputSession(textInputService82222, legacyTextFieldState92222, textFieldValue3, imeOptions, fabPlacement9);
                                    } else {
                                        BasicTextKt.access$endInputSession(legacyTextFieldState92222);
                                    }
                                    if (focusStateImpl.isFocused() && (layoutResult = legacyTextFieldState92222.getLayoutResult()) != null) {
                                        JobKt.launch$default(contextScope2, null, null, new CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1(bringIntoViewRequesterImpl, textFieldValue3, legacyTextFieldState92222, layoutResult, fabPlacement9, null), 3);
                                    }
                                    if (!focusStateImpl.isFocused()) {
                                        textFieldSelectionManager82.m184deselect_kEHs6E$foundation_release(null);
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        composerImpl3.updateRememberedValue(function132222);
                        rememberedValue5 = function132222;
                        focusable = FocusableKt.focusable(FocusTraversalKt.onFocusChanged(FocusTraversalKt.focusRequester(companion, focusRequester2), (Function1) rememberedValue5), z2, mutableInteractionSourceImpl2);
                        rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(Boolean.valueOf((z2 || z3) ? false : true), composerImpl3);
                        Unit unit2222 = Unit.INSTANCE;
                        legacyTextFieldState4 = legacyTextFieldState3;
                        textInputService4 = textInputService3;
                        textFieldSelectionManager2 = textFieldSelectionManager;
                        i17 = i16;
                        changed = composerImpl3.changed(rememberUpdatedState) | composerImpl3.changedInstance(legacyTextFieldState4) | composerImpl3.changedInstance(textInputService4) | composerImpl3.changedInstance(textFieldSelectionManager2) | ((i17 <= 32 && composerImpl3.changed(imeOptions)) || (i15 & 48) == 32);
                        rememberedValue6 = composerImpl.rememberedValue();
                        neverEqualPolicy2 = neverEqualPolicy;
                        if (changed) {
                        }
                        modifier2 = focusable;
                        neverEqualPolicy3 = neverEqualPolicy2;
                        mutableState = rememberUpdatedState;
                        i18 = i17;
                        textFieldSelectionManager3 = textFieldSelectionManager2;
                        textInputService5 = textInputService4;
                        CoreTextFieldKt$CoreTextField$2$1 coreTextFieldKt$CoreTextField$2$12222 = new CoreTextFieldKt$CoreTextField$2$1(legacyTextFieldState4, rememberUpdatedState, textInputService4, textFieldSelectionManager2, imeOptions, null);
                        composerImpl3.updateRememberedValue(coreTextFieldKt$CoreTextField$2$12222);
                        rememberedValue6 = coreTextFieldKt$CoreTextField$2$12222;
                        AnchoredGroupPath.LaunchedEffect(composerImpl3, unit2222, (Function2) rememberedValue6);
                        changedInstance2 = composerImpl3.changedInstance(legacyTextFieldState4);
                        Object rememberedValue172222 = composerImpl.rememberedValue();
                        Object obj122222 = rememberedValue172222;
                        if (!changedInstance2) {
                        }
                        LegacyTextFieldState$onValueChange$1 legacyTextFieldState$onValueChange$13222 = new LegacyTextFieldState$onValueChange$1(legacyTextFieldState4, 2);
                        composerImpl3.updateRememberedValue(legacyTextFieldState$onValueChange$13222);
                        obj122222 = legacyTextFieldState$onValueChange$13222;
                        Modifier pointerInput2222 = SuspendingPointerInputFilterKt.pointerInput(companion, 8675309, new SelectionGesturesKt$updateSelectionTouchMode$1((Function1) obj122222, null));
                        int i372222 = i14;
                        i19 = i13;
                        fabPlacement2 = fabPlacement;
                        changedInstance3 = composerImpl3.changedInstance(legacyTextFieldState4) | (i372222 != 16384) | (i19 != 2048) | composerImpl3.changedInstance(fabPlacement2) | composerImpl3.changedInstance(textFieldSelectionManager3);
                        rememberedValue7 = composerImpl.rememberedValue();
                        if (changedInstance3) {
                        }
                        final FocusRequester focusRequester72222 = focusRequester2;
                        neverEqualPolicy4 = neverEqualPolicy3;
                        fabPlacement3 = fabPlacement2;
                        final TextFieldSelectionManager textFieldSelectionManager92222 = textFieldSelectionManager3;
                        focusRequester3 = focusRequester2;
                        i20 = i19;
                        Function1 function142222 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$pointerModifier$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj13) {
                                SoftwareKeyboardController softwareKeyboardController2;
                                long j6 = ((Offset) obj13).packedValue;
                                LegacyTextFieldState legacyTextFieldState92222 = LegacyTextFieldState.this;
                                if (!legacyTextFieldState92222.getHasFocus()) {
                                    focusRequester72222.focus$ui_release();
                                } else if (!z3 && (softwareKeyboardController2 = legacyTextFieldState92222.keyboardController) != null) {
                                    ((DelegatingSoftwareKeyboardController) softwareKeyboardController2).show();
                                }
                                if (legacyTextFieldState92222.getHasFocus() && z2) {
                                    if (legacyTextFieldState92222.getHandleState() != HandleState.Selection) {
                                        TextLayoutResultProxy layoutResult = legacyTextFieldState92222.getLayoutResult();
                                        if (layoutResult != null) {
                                            int m143getOffsetForPosition3MmeM6k = layoutResult.m143getOffsetForPosition3MmeM6k(j6, true);
                                            fabPlacement3.transformedToOriginal(m143getOffsetForPosition3MmeM6k);
                                            legacyTextFieldState92222.onValueChange.invoke(TextFieldValue.m547copy3r_uNRQ$default((TextFieldValue) legacyTextFieldState92222.processor.mLifecycleOwner, null, TextRangeKt.TextRange(m143getOffsetForPosition3MmeM6k, m143getOffsetForPosition3MmeM6k), 5));
                                            if (legacyTextFieldState92222.textDelegate.text.text.length() > 0) {
                                                legacyTextFieldState92222.handleState$delegate.setValue(HandleState.Cursor);
                                            }
                                        }
                                    } else {
                                        textFieldSelectionManager92222.m184deselect_kEHs6E$foundation_release(new Offset(j6));
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        composerImpl3.updateRememberedValue(function142222);
                        rememberedValue7 = function142222;
                        Function1 function152222 = (Function1) rememberedValue7;
                        if (z2) {
                        }
                        DrawResult drawResult2222 = textFieldSelectionManager3.mouseSelectionObserver;
                        TextFieldSelectionManager$cursorDragObserver$1 textFieldSelectionManager$cursorDragObserver$12222 = textFieldSelectionManager3.touchSelectionObserver;
                        then = pointerInput2222.then(new SuspendPointerInputElement(drawResult2222, textFieldSelectionManager$cursorDragObserver$12222, new SelectionGesturesKt$selectionGestureInput$1(drawResult2222, textFieldSelectionManager$cursorDragObserver$12222, null), 4)).then(new PointerHoverIconModifierElement(false));
                        fabPlacement4 = fabPlacement3;
                        changedInstance4 = composerImpl3.changedInstance(legacyTextFieldState4) | (i362 != 4) | composerImpl3.changedInstance(fabPlacement4);
                        Object rememberedValue182222 = composerImpl.rememberedValue();
                        if (changedInstance4) {
                        }
                        AppBarKt$settleAppBar$2 appBarKt$settleAppBar$22222 = new AppBarKt$settleAppBar$2(legacyTextFieldState4, textFieldValue, fabPlacement4, 11);
                        composerImpl3.updateRememberedValue(appBarKt$settleAppBar$22222);
                        obj2 = appBarKt$settleAppBar$22222;
                        final Modifier drawBehind2222 = ClipKt.drawBehind(companion, (Function1) obj2);
                        windowInfo2 = windowInfo;
                        changedInstance5 = composerImpl3.changedInstance(legacyTextFieldState4) | (i20 != 2048) | composerImpl3.changed(windowInfo2) | composerImpl3.changedInstance(textFieldSelectionManager3) | (i362 != 4) | composerImpl3.changedInstance(fabPlacement4);
                        Object rememberedValue192222 = composerImpl.rememberedValue();
                        if (changedInstance5) {
                        }
                        windowInfo3 = windowInfo2;
                        i21 = i362;
                        fabPlacement5 = fabPlacement4;
                        final TextFieldSelectionManager textFieldSelectionManager102222 = textFieldSelectionManager3;
                        modifier3 = then;
                        neverEqualPolicy6 = neverEqualPolicy5;
                        Function1 function162222 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$onPositionedModifier$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj13) {
                                TextInputSession textInputSession2;
                                LayoutCoordinates layoutCoordinates;
                                LayoutCoordinates layoutCoordinates2;
                                LayoutCoordinates layoutCoordinates3 = (LayoutCoordinates) obj13;
                                LegacyTextFieldState legacyTextFieldState92222 = LegacyTextFieldState.this;
                                legacyTextFieldState92222._layoutCoordinates = layoutCoordinates3;
                                TextLayoutResultProxy layoutResult = legacyTextFieldState92222.getLayoutResult();
                                if (layoutResult != null) {
                                    layoutResult.innerTextFieldCoordinates = layoutCoordinates3;
                                }
                                if (z2) {
                                    HandleState handleState = legacyTextFieldState92222.getHandleState();
                                    HandleState handleState2 = HandleState.Selection;
                                    TextFieldValue textFieldValue3 = textFieldValue;
                                    TextFieldSelectionManager textFieldSelectionManager112222 = textFieldSelectionManager102222;
                                    ParcelableSnapshotMutableState parcelableSnapshotMutableState = legacyTextFieldState92222.showCursorHandle$delegate;
                                    if (handleState == handleState2) {
                                        if (((Boolean) legacyTextFieldState92222.showFloatingToolbar$delegate.getValue()).booleanValue() && ((WindowInfoImpl) windowInfo3).isWindowFocused()) {
                                            textFieldSelectionManager112222.showSelectionToolbar$foundation_release();
                                        } else {
                                            textFieldSelectionManager112222.hideSelectionToolbar$foundation_release();
                                        }
                                        legacyTextFieldState92222.showSelectionHandleStart$delegate.setValue(Boolean.valueOf(SimpleLayoutKt.isSelectionHandleInVisibleBound(textFieldSelectionManager112222, true)));
                                        legacyTextFieldState92222.showSelectionHandleEnd$delegate.setValue(Boolean.valueOf(SimpleLayoutKt.isSelectionHandleInVisibleBound(textFieldSelectionManager112222, false)));
                                        parcelableSnapshotMutableState.setValue(Boolean.valueOf(TextRange.m521getCollapsedimpl(textFieldValue3.selection)));
                                    } else if (legacyTextFieldState92222.getHandleState() == HandleState.Cursor) {
                                        parcelableSnapshotMutableState.setValue(Boolean.valueOf(SimpleLayoutKt.isSelectionHandleInVisibleBound(textFieldSelectionManager112222, true)));
                                    }
                                    FabPlacement fabPlacement9 = fabPlacement5;
                                    BasicTextKt.notifyFocusedRect(legacyTextFieldState92222, textFieldValue3, fabPlacement9);
                                    TextLayoutResultProxy layoutResult2 = legacyTextFieldState92222.getLayoutResult();
                                    if (layoutResult2 != null && (textInputSession2 = legacyTextFieldState92222.inputSession) != null && legacyTextFieldState92222.getHasFocus() && (layoutCoordinates = layoutResult2.innerTextFieldCoordinates) != null && layoutCoordinates.isAttached() && (layoutCoordinates2 = layoutResult2.decorationBoxCoordinates) != null) {
                                        Recomposer$effectJob$1$1 recomposer$effectJob$1$1 = new Recomposer$effectJob$1$1(16, layoutCoordinates);
                                        Rect visibleBounds = SimpleLayoutKt.visibleBounds(layoutCoordinates);
                                        Rect localBoundingBoxOf = layoutCoordinates.localBoundingBoxOf(layoutCoordinates2, false);
                                        if (Intrinsics.areEqual((TextInputSession) textInputSession2.textInputService._currentInputSession.get(), textInputSession2)) {
                                            textInputSession2.platformTextInputService.updateTextLayoutResult(textFieldValue3, fabPlacement9, layoutResult2.value, recomposer$effectJob$1$1, visibleBounds, localBoundingBoxOf);
                                        }
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        composerImpl3.updateRememberedValue(function162222);
                        obj3 = function162222;
                        final Modifier onGloballyPositioned3222 = LayoutIdKt.onGloballyPositioned(companion, (Function1) obj3);
                        boolean changedInstance82222 = composerImpl3.changedInstance(transformedText32) | (i21 != 4) | (i20 != 2048) | composerImpl3.changed(false);
                        fabPlacement6 = fabPlacement5;
                        boolean changedInstance92222 = changedInstance82222 | (i372222 != 16384) | composerImpl3.changedInstance(legacyTextFieldState4) | composerImpl3.changedInstance(fabPlacement6) | composerImpl3.changedInstance(textFieldSelectionManager3);
                        i22 = i18;
                        textFieldSelectionManager4 = textFieldSelectionManager3;
                        z8 = changedInstance92222 | ((i22 <= 32 && composerImpl3.changed(imeOptions)) || (i15 & 48) == 32);
                        rememberedValue8 = composerImpl.rememberedValue();
                        if (z8) {
                        }
                        neverEqualPolicy7 = neverEqualPolicy6;
                        textFieldSelectionManager5 = textFieldSelectionManager4;
                        i23 = i22;
                        legacyTextFieldState5 = legacyTextFieldState4;
                        mutableState2 = mutableState;
                        final FocusRequester focusRequester82222 = focusRequester3;
                        Function1 function172222 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1$1

                            /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1$1$6, reason: invalid class name */
                            public final class AnonymousClass6 extends Lambda implements Function0 {
                                public final /* synthetic */ Object $focusRequester;
                                public final /* synthetic */ int $r8$classId = 0;
                                public final /* synthetic */ boolean $readOnly;
                                public final /* synthetic */ Object $state;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                public AnonymousClass6(LegacyTextFieldState legacyTextFieldState, FocusRequester focusRequester, boolean z) {
                                    super(0);
                                    this.$state = legacyTextFieldState;
                                    this.$focusRequester = focusRequester;
                                    this.$readOnly = z;
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    SoftwareKeyboardController softwareKeyboardController;
                                    switch (this.$r8$classId) {
                                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                            LegacyTextFieldState legacyTextFieldState = (LegacyTextFieldState) this.$state;
                                            if (!legacyTextFieldState.getHasFocus()) {
                                                ((FocusRequester) this.$focusRequester).focus$ui_release();
                                            } else if (!this.$readOnly && (softwareKeyboardController = legacyTextFieldState.keyboardController) != null) {
                                                ((DelegatingSoftwareKeyboardController) softwareKeyboardController).show();
                                            }
                                            return Boolean.TRUE;
                                        default:
                                            if (this.$readOnly) {
                                                SavedStateRegistry savedStateRegistry = (SavedStateRegistry) this.$state;
                                                savedStateRegistry.getClass();
                                                String key = (String) this.$focusRequester;
                                                Intrinsics.checkNotNullParameter(key, "key");
                                                savedStateRegistry.components.remove(key);
                                            }
                                            return Unit.INSTANCE;
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                public AnonymousClass6(boolean z, SavedStateRegistry savedStateRegistry, String str) {
                                    super(0);
                                    this.$readOnly = z;
                                    this.$state = savedStateRegistry;
                                    this.$focusRequester = str;
                                }
                            }

                            /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1$1$7, reason: invalid class name */
                            public final class AnonymousClass7 extends Lambda implements Function0 {
                                public final /* synthetic */ TextFieldSelectionManager $manager;
                                public final /* synthetic */ int $r8$classId;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                public /* synthetic */ AnonymousClass7(TextFieldSelectionManager textFieldSelectionManager, int i) {
                                    super(0);
                                    this.$r8$classId = i;
                                    this.$manager = textFieldSelectionManager;
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    switch (this.$r8$classId) {
                                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                            this.$manager.enterSelectionMode$foundation_release(true);
                                            break;
                                        case 1:
                                            this.$manager.paste$foundation_release();
                                            break;
                                        case 2:
                                            this.$manager.copy$foundation_release(true);
                                            break;
                                        case 3:
                                            this.$manager.cut$foundation_release();
                                            break;
                                        case 4:
                                            TextFieldSelectionManager textFieldSelectionManager = this.$manager;
                                            textFieldSelectionManager.copy$foundation_release(true);
                                            textFieldSelectionManager.hideSelectionToolbar$foundation_release();
                                            break;
                                        case OffsetKt.Right /* 5 */:
                                            TextFieldSelectionManager textFieldSelectionManager2 = this.$manager;
                                            textFieldSelectionManager2.cut$foundation_release();
                                            textFieldSelectionManager2.hideSelectionToolbar$foundation_release();
                                            break;
                                        case OffsetKt.End /* 6 */:
                                            TextFieldSelectionManager textFieldSelectionManager3 = this.$manager;
                                            textFieldSelectionManager3.paste$foundation_release();
                                            textFieldSelectionManager3.hideSelectionToolbar$foundation_release();
                                            break;
                                        default:
                                            this.$manager.selectAll$foundation_release();
                                            break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj13) {
                                String str;
                                LegacyTextFieldState legacyTextFieldState92222;
                                boolean z12;
                                int i382222 = 3;
                                SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj13;
                                TransformedText transformedText4 = TransformedText.this;
                                KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
                                SemanticsPropertyKey semanticsPropertyKey2 = SemanticsProperties.EditableText;
                                KProperty[] kPropertyArr2 = SemanticsPropertiesKt.$$delegatedProperties;
                                KProperty kProperty = kPropertyArr2[16];
                                semanticsPropertyKey2.setValue(semanticsConfiguration, transformedText4.text);
                                TextFieldValue textFieldValue3 = textFieldValue;
                                SemanticsPropertyKey semanticsPropertyKey22 = SemanticsProperties.TextSelectionRange;
                                KProperty kProperty2 = kPropertyArr2[17];
                                long j6 = textFieldValue3.selection;
                                semanticsPropertyKey22.setValue(semanticsConfiguration, new TextRange(j6));
                                Unit unit22222 = Unit.INSTANCE;
                                boolean z13 = z2;
                                if (!z13) {
                                    semanticsConfiguration.set(SemanticsProperties.Disabled, unit22222);
                                }
                                boolean z14 = z3;
                                boolean z15 = z13 && !z14;
                                SemanticsPropertyKey semanticsPropertyKey3 = SemanticsProperties.IsEditable;
                                KProperty kProperty3 = kPropertyArr2[23];
                                semanticsPropertyKey3.setValue(semanticsConfiguration, Boolean.valueOf(z15));
                                LegacyTextFieldState legacyTextFieldState102222 = legacyTextFieldState4;
                                semanticsConfiguration.set(SemanticsActions.GetTextLayoutResult, new AccessibilityAction(null, new LegacyTextFieldState$onValueChange$1(legacyTextFieldState102222, i382222)));
                                if (z15) {
                                    semanticsConfiguration.set(SemanticsActions.SetText, new AccessibilityAction(null, new LegacyTextFieldState$onValueChange$1(legacyTextFieldState102222, semanticsConfiguration)));
                                    str = null;
                                    legacyTextFieldState92222 = legacyTextFieldState102222;
                                    z12 = z14;
                                    semanticsConfiguration.set(SemanticsActions.InsertTextAtCursor, new AccessibilityAction(null, new SheetState$Companion$Saver$2(z3, z2, legacyTextFieldState102222, semanticsConfiguration, textFieldValue3)));
                                } else {
                                    str = null;
                                    legacyTextFieldState92222 = legacyTextFieldState102222;
                                    z12 = z14;
                                }
                                FabPlacement fabPlacement9 = fabPlacement6;
                                TextFieldSelectionManager textFieldSelectionManager112222 = textFieldSelectionManager5;
                                semanticsConfiguration.set(SemanticsActions.SetSelection, new AccessibilityAction(str, new ContextMenuScope$item$1(fabPlacement9, z2, textFieldValue3, textFieldSelectionManager112222, legacyTextFieldState92222)));
                                ImeOptions imeOptions3 = imeOptions;
                                int i392222 = imeOptions3.imeAction;
                                LegacyTextFieldState legacyTextFieldState11 = legacyTextFieldState92222;
                                Recomposer$performRecompose$1$1 recomposer$performRecompose$1$1 = new Recomposer$performRecompose$1$1(legacyTextFieldState11, 6, imeOptions3);
                                semanticsConfiguration.set(SemanticsProperties.ImeAction, new ImeAction(i392222));
                                semanticsConfiguration.set(SemanticsActions.OnImeAction, new AccessibilityAction(str, recomposer$performRecompose$1$1));
                                semanticsConfiguration.set(SemanticsActions.OnClick, new AccessibilityAction(str, new AnonymousClass6(legacyTextFieldState11, focusRequester82222, z12)));
                                semanticsConfiguration.set(SemanticsActions.OnLongClick, new AccessibilityAction(str, new AnonymousClass7(textFieldSelectionManager112222, 0)));
                                if (!TextRange.m521getCollapsedimpl(j6)) {
                                    semanticsConfiguration.set(SemanticsActions.CopyText, new AccessibilityAction(str, new AnonymousClass7(textFieldSelectionManager112222, 2)));
                                    if (z13 && !z12) {
                                        semanticsConfiguration.set(SemanticsActions.CutText, new AccessibilityAction(str, new AnonymousClass7(textFieldSelectionManager112222, 3)));
                                    }
                                }
                                if (z13 && !z12) {
                                    semanticsConfiguration.set(SemanticsActions.PasteText, new AccessibilityAction(str, new AnonymousClass7(textFieldSelectionManager112222, 1)));
                                }
                                return unit22222;
                            }
                        };
                        composerImpl3.updateRememberedValue(function172222);
                        rememberedValue8 = function172222;
                        Modifier semantics2222 = SemanticsModifierKt.semantics(companion, true, (Function1) rememberedValue8);
                        NeverEqualPolicy neverEqualPolicy92222 = neverEqualPolicy7;
                        if (z2) {
                        }
                        float f2222 = TextFieldCursorKt.DefaultCursorThickness;
                        if (z9) {
                        }
                        changedInstance6 = composerImpl3.changedInstance(textFieldSelectionManager6);
                        Object rememberedValue202222 = composerImpl.rememberedValue();
                        if (changedInstance6) {
                        }
                        i24 = 0;
                        CoreTextFieldKt$CoreTextField$3$1 coreTextFieldKt$CoreTextField$3$12222 = new CoreTextFieldKt$CoreTextField$3$1(textFieldSelectionManager6, i24);
                        composerImpl3.updateRememberedValue(coreTextFieldKt$CoreTextField$3$12222);
                        obj4 = coreTextFieldKt$CoreTextField$3$12222;
                        AnchoredGroupPath.DisposableEffect(textFieldSelectionManager6, (Function1) obj4, composerImpl3);
                        TextInputService textInputService92222 = textInputService5;
                        int i382222 = (composerImpl3.changedInstance(legacyTextFieldState5) ? 1 : 0) | (composerImpl3.changedInstance(textInputService92222) ? 1 : 0) | (i21 != 4 ? 1 : i24);
                        i25 = i23;
                        i26 = i382222 | (((i25 > 32 || !composerImpl3.changed(imeOptions)) && (i15 & 48) != 32) ? i24 : 1);
                        rememberedValue9 = composerImpl.rememberedValue();
                        if (i26 == 0) {
                        }
                        i27 = i25;
                        imeOptions2 = imeOptions;
                        i28 = i24;
                        Animatable$runAnimation$2.AnonymousClass1 anonymousClass12222 = new Animatable$runAnimation$2.AnonymousClass1(legacyTextFieldState5, textInputService92222, textFieldValue, imeOptions, 3);
                        composerImpl3.updateRememberedValue(anonymousClass12222);
                        rememberedValue9 = anonymousClass12222;
                        AnchoredGroupPath.DisposableEffect(imeOptions2, (Function1) rememberedValue9, composerImpl3);
                        if (i != 1) {
                        }
                        final int i392222 = imeOptions2.imeAction;
                        final LegacyTextFieldState$onValueChange$1 legacyTextFieldState$onValueChange$122222 = legacyTextFieldState5.onValueChange;
                        final LegacyTextFieldState legacyTextFieldState92222 = legacyTextFieldState5;
                        final TextFieldSelectionManager textFieldSelectionManager112222 = textFieldSelectionManager6;
                        final TextFieldSelectionManager textFieldSelectionManager122222 = textFieldSelectionManager6;
                        final UndoManager undoManager42222 = undoManager2;
                        Modifier composed2222 = Actual_jvmKt.composed(companion, new Function3() { // from class: androidx.compose.foundation.text.TextFieldKeyInputKt$textFieldKeyInput$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj13, Object obj14, Object obj15) {
                                ComposerImpl composerImpl4 = (ComposerImpl) obj14;
                                ((Number) obj15).intValue();
                                composerImpl4.startReplaceGroup(851809892);
                                Object rememberedValue21 = composerImpl4.rememberedValue();
                                NeverEqualPolicy neverEqualPolicy10 = Composer$Companion.Empty;
                                if (rememberedValue21 == neverEqualPolicy10) {
                                    rememberedValue21 = new TextPreparedSelectionState();
                                    composerImpl4.updateRememberedValue(rememberedValue21);
                                }
                                TextPreparedSelectionState textPreparedSelectionState = (TextPreparedSelectionState) rememberedValue21;
                                Object rememberedValue22 = composerImpl4.rememberedValue();
                                if (rememberedValue22 == neverEqualPolicy10) {
                                    rememberedValue22 = new DeadKeyCombiner();
                                    composerImpl4.updateRememberedValue(rememberedValue22);
                                }
                                LegacyTextFieldState legacyTextFieldState102222 = LegacyTextFieldState.this;
                                TextFieldSelectionManager textFieldSelectionManager13 = textFieldSelectionManager112222;
                                TextFieldValue textFieldValue3 = textFieldValue;
                                FabPlacement fabPlacement9 = fabPlacement6;
                                UndoManager undoManager5 = undoManager42222;
                                TextFieldKeyInput textFieldKeyInput = new TextFieldKeyInput(legacyTextFieldState102222, textFieldSelectionManager13, textFieldValue3, z112, r5, textPreparedSelectionState, fabPlacement9, undoManager5, (DeadKeyCombiner) rememberedValue22, legacyTextFieldState$onValueChange$122222, i392222);
                                Modifier.Companion companion42222 = Modifier.Companion.$$INSTANCE;
                                boolean changedInstance10 = composerImpl4.changedInstance(textFieldKeyInput);
                                Object rememberedValue23 = composerImpl4.rememberedValue();
                                if (changedInstance10 || rememberedValue23 == neverEqualPolicy10) {
                                    rememberedValue23 = new DSPHomeViewKt$GainCard$1$2$1(1, textFieldKeyInput, TextFieldKeyInput.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0, 1);
                                    composerImpl4.updateRememberedValue(rememberedValue23);
                                }
                                Modifier onKeyEvent = KeyEventType.onKeyEvent(companion42222, (Function1) ((FunctionReferenceImpl) rememberedValue23));
                                composerImpl4.end(false);
                                return onKeyEvent;
                            }
                        });
                        boolean booleanValue2222 = ((Boolean) mutableState2.getValue()).booleanValue();
                        AndroidLegacyPlatformTextInputServiceAdapter androidLegacyPlatformTextInputServiceAdapter42222 = androidLegacyPlatformTextInputServiceAdapter;
                        i29 = (composerImpl3.changedInstance(legacyTextFieldState5) ? 1 : 0) | (((i27 > 32 || !composerImpl3.changed(imeOptions2)) && (i15 & 48) != 32) ? i28 : 1) | (composerImpl3.changedInstance(androidLegacyPlatformTextInputServiceAdapter42222) ? 1 : 0);
                        rememberedValue10 = composerImpl.rememberedValue();
                        if (i29 == 0) {
                        }
                        AndroidDialog_androidKt$Dialog$2$1 androidDialog_androidKt$Dialog$2$12222 = new AndroidDialog_androidKt$Dialog$2$1(legacyTextFieldState5, focusRequester3, imeOptions, androidLegacyPlatformTextInputServiceAdapter42222, 2);
                        composerImpl3.updateRememberedValue(androidDialog_androidKt$Dialog$2$12222);
                        rememberedValue10 = androidDialog_androidKt$Dialog$2$12222;
                        Modifier then22222 = KeyEventType.onPreviewKeyEvent(KeyEventType.onPreviewKeyEvent(HandwritingGesture_androidKt.legacyTextInputAdapter(modifier, androidLegacyPlatformTextInputServiceAdapter42222, legacyTextFieldState5, textFieldSelectionManager122222).then(StylusHandwritingKt.stylusHandwriting((Function0) rememberedValue10, booleanValue2222)).then(modifier2), new ScaffoldKt$Scaffold$1$1(focusOwner2, 21, legacyTextFieldState5)), new ScaffoldKt$Scaffold$1$1(legacyTextFieldState5, 20, textFieldSelectionManager122222)).then(composed2222);
                        final TextFieldScrollerPosition textFieldScrollerPosition32222 = textFieldScrollerPosition;
                        Modifier onGloballyPositioned22222 = LayoutIdKt.onGloballyPositioned(Actual_jvmKt.composed(then22222, new Function3() { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj13, Object obj14, Object obj15) {
                                ComposerImpl composerImpl4 = (ComposerImpl) obj14;
                                ((Number) obj15).intValue();
                                composerImpl4.startReplaceGroup(805428266);
                                boolean z12 = composerImpl4.consume(CompositionLocalsKt.LocalLayoutDirection) == LayoutDirection.Rtl;
                                final TextFieldScrollerPosition textFieldScrollerPosition4 = TextFieldScrollerPosition.this;
                                boolean z13 = ((Orientation) textFieldScrollerPosition4.orientation$delegate.getValue()) == Orientation.Vertical || !z12;
                                boolean changed4 = composerImpl4.changed(textFieldScrollerPosition4);
                                Object rememberedValue21 = composerImpl4.rememberedValue();
                                Object obj16 = Composer$Companion.Empty;
                                if (changed4 || rememberedValue21 == obj16) {
                                    rememberedValue21 = new Recomposer$effectJob$1$1(17, textFieldScrollerPosition4);
                                    composerImpl4.updateRememberedValue(rememberedValue21);
                                }
                                MutableState rememberUpdatedState2 = AnchoredGroupPath.rememberUpdatedState((Function1) rememberedValue21, composerImpl4);
                                Object rememberedValue22 = composerImpl4.rememberedValue();
                                if (rememberedValue22 == obj16) {
                                    Object defaultScrollableState = new DefaultScrollableState(new DraggableKt$rememberDraggableState$1$1(rememberUpdatedState2, 1));
                                    composerImpl4.updateRememberedValue(defaultScrollableState);
                                    rememberedValue22 = defaultScrollableState;
                                }
                                final ScrollableState scrollableState = (ScrollableState) rememberedValue22;
                                boolean changed5 = composerImpl4.changed(scrollableState) | composerImpl4.changed(textFieldScrollerPosition4);
                                Object rememberedValue23 = composerImpl4.rememberedValue();
                                if (changed5 || rememberedValue23 == obj16) {
                                    rememberedValue23 = new ScrollableState(textFieldScrollerPosition4) { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1
                                        public final DerivedSnapshotState canScrollBackward$delegate;
                                        public final DerivedSnapshotState canScrollForward$delegate;

                                        {
                                            final int i40 = 0;
                                            this.canScrollForward$delegate = AnchoredGroupPath.derivedStateOf(new Function0() { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$canScrollForward$2
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(0);
                                                }

                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    switch (i40) {
                                                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                            TextFieldScrollerPosition textFieldScrollerPosition5 = textFieldScrollerPosition4;
                                                            return Boolean.valueOf(textFieldScrollerPosition5.offset$delegate.getFloatValue() < textFieldScrollerPosition5.maximum$delegate.getFloatValue());
                                                        default:
                                                            return Boolean.valueOf(textFieldScrollerPosition4.offset$delegate.getFloatValue() > 0.0f);
                                                    }
                                                }
                                            });
                                            final int i41 = 1;
                                            this.canScrollBackward$delegate = AnchoredGroupPath.derivedStateOf(new Function0() { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$canScrollForward$2
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(0);
                                                }

                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    switch (i41) {
                                                        case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                            TextFieldScrollerPosition textFieldScrollerPosition5 = textFieldScrollerPosition4;
                                                            return Boolean.valueOf(textFieldScrollerPosition5.offset$delegate.getFloatValue() < textFieldScrollerPosition5.maximum$delegate.getFloatValue());
                                                        default:
                                                            return Boolean.valueOf(textFieldScrollerPosition4.offset$delegate.getFloatValue() > 0.0f);
                                                    }
                                                }
                                            });
                                        }

                                        @Override // androidx.compose.foundation.gestures.ScrollableState
                                        public final float dispatchRawDelta(float f22222) {
                                            return ScrollableState.this.dispatchRawDelta(f22222);
                                        }

                                        @Override // androidx.compose.foundation.gestures.ScrollableState
                                        public final boolean getCanScrollBackward() {
                                            return ((Boolean) this.canScrollBackward$delegate.getValue()).booleanValue();
                                        }

                                        @Override // androidx.compose.foundation.gestures.ScrollableState
                                        public final boolean getCanScrollForward() {
                                            return ((Boolean) this.canScrollForward$delegate.getValue()).booleanValue();
                                        }

                                        @Override // androidx.compose.foundation.gestures.ScrollableState
                                        public final boolean isScrollInProgress() {
                                            return ScrollableState.this.isScrollInProgress();
                                        }

                                        @Override // androidx.compose.foundation.gestures.ScrollableState
                                        public final Object scroll(MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
                                            return ScrollableState.this.scroll(mutatePriority, function2, continuation);
                                        }
                                    };
                                    composerImpl4.updateRememberedValue(rememberedValue23);
                                }
                                Modifier scrollable = ScrollableKt.scrollable(Modifier.Companion.$$INSTANCE, (TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1) rememberedValue23, (Orientation) textFieldScrollerPosition4.orientation$delegate.getValue(), null, z2 && textFieldScrollerPosition4.maximum$delegate.getFloatValue() != 0.0f, z13, null, mutableInteractionSourceImpl, null);
                                composerImpl4.end(false);
                                return scrollable;
                            }
                        }).then(modifier3).then(semantics2222), new LegacyTextFieldState$onValueChange$1(legacyTextFieldState5, 1));
                        if (z2) {
                        }
                        if (i28 != 0) {
                        }
                        final LegacyTextFieldState legacyTextFieldState102222 = legacyTextFieldState5;
                        final Modifier companion42222 = companion2;
                        final BringIntoViewRequesterImpl bringIntoViewRequesterImpl42222 = bringIntoViewRequesterImpl;
                        final boolean r152222 = i28;
                        CoreTextFieldRootBox(onGloballyPositioned22222, textFieldSelectionManager122222, ThreadMap_jvmKt.rememberComposableLambda(-374338080, new Function2() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj13, Object obj14) {
                                ComposerImpl composerImpl4 = (ComposerImpl) obj13;
                                if ((((Number) obj14).intValue() & 3) == 2 && composerImpl4.getSkipping()) {
                                    composerImpl4.skipToGroupEnd();
                                } else {
                                    final LegacyTextFieldState legacyTextFieldState11 = legacyTextFieldState102222;
                                    final TextFieldValue textFieldValue3 = textFieldValue;
                                    final TextFieldSelectionManager textFieldSelectionManager13 = textFieldSelectionManager122222;
                                    final FabPlacement fabPlacement9 = fabPlacement6;
                                    final Density density4 = density2;
                                    final TextStyle textStyle2 = textStyle;
                                    final int i40 = i2;
                                    final int i41 = i;
                                    final TextFieldScrollerPosition textFieldScrollerPosition4 = textFieldScrollerPosition32222;
                                    final ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0 viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda02 = viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
                                    final Modifier modifier4 = companion42222;
                                    final Modifier modifier5 = drawBehind2222;
                                    final Modifier modifier6 = onGloballyPositioned3222;
                                    final Modifier modifier7 = companion;
                                    final BringIntoViewRequesterImpl bringIntoViewRequesterImpl5 = bringIntoViewRequesterImpl42222;
                                    final boolean z12 = r152222;
                                    final boolean z13 = z3;
                                    final Function1 function18 = function12;
                                    Function3.this.invoke(ThreadMap_jvmKt.rememberComposableLambda(2032502107, new Function2() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj15, Object obj16) {
                                            Modifier verticalScrollLayoutModifier;
                                            ComposerImpl composerImpl5 = (ComposerImpl) obj15;
                                            if ((((Number) obj16).intValue() & 3) == 2 && composerImpl5.getSkipping()) {
                                                composerImpl5.skipToGroupEnd();
                                            } else {
                                                Modifier.Companion companion5 = Modifier.Companion.$$INSTANCE;
                                                final LegacyTextFieldState legacyTextFieldState12 = LegacyTextFieldState.this;
                                                Modifier m99heightInVpY3zN4$default = SizeKt.m99heightInVpY3zN4$default(companion5, ((Dp) legacyTextFieldState12.minHeightForSingleLineField$delegate.getValue()).value, 0.0f, 2);
                                                final int i42 = i40;
                                                final int i43 = i41;
                                                final TextStyle textStyle3 = textStyle2;
                                                Modifier composed22222 = Actual_jvmKt.composed(m99heightInVpY3zN4$default, new Function3() { // from class: androidx.compose.foundation.text.HeightInLinesModifierKt$heightInLines$2
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(3);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function3
                                                    public final Object invoke(Object obj17, Object obj18, Object obj19) {
                                                        ComposerImpl composerImpl6 = (ComposerImpl) obj18;
                                                        ((Number) obj19).intValue();
                                                        composerImpl6.startReplaceGroup(408240218);
                                                        int i44 = i42;
                                                        int i45 = i43;
                                                        BasicTextKt.validateMinMaxLines(i44, i45);
                                                        Modifier.Companion companion6 = Modifier.Companion.$$INSTANCE;
                                                        if (i44 == 1 && i45 == Integer.MAX_VALUE) {
                                                            composerImpl6.end(false);
                                                            return companion6;
                                                        }
                                                        Density density5 = (Density) composerImpl6.consume(CompositionLocalsKt.LocalDensity);
                                                        FontFamily.Resolver resolver3 = (FontFamily.Resolver) composerImpl6.consume(CompositionLocalsKt.LocalFontFamilyResolver);
                                                        LayoutDirection layoutDirection = (LayoutDirection) composerImpl6.consume(CompositionLocalsKt.LocalLayoutDirection);
                                                        TextStyle textStyle4 = textStyle3;
                                                        boolean changed4 = composerImpl6.changed(textStyle4) | composerImpl6.changed(layoutDirection);
                                                        Object rememberedValue21 = composerImpl6.rememberedValue();
                                                        NeverEqualPolicy neverEqualPolicy10 = Composer$Companion.Empty;
                                                        if (changed4 || rememberedValue21 == neverEqualPolicy10) {
                                                            rememberedValue21 = TsUtil.resolveDefaults(textStyle4, layoutDirection);
                                                            composerImpl6.updateRememberedValue(rememberedValue21);
                                                        }
                                                        TextStyle textStyle5 = (TextStyle) rememberedValue21;
                                                        boolean changed5 = composerImpl6.changed(resolver3) | composerImpl6.changed(textStyle5);
                                                        Object rememberedValue22 = composerImpl6.rememberedValue();
                                                        if (changed5 || rememberedValue22 == neverEqualPolicy10) {
                                                            SpanStyle spanStyle = textStyle5.spanStyle;
                                                            FontFamily fontFamily = spanStyle.fontFamily;
                                                            FontWeight fontWeight = spanStyle.fontWeight;
                                                            if (fontWeight == null) {
                                                                fontWeight = FontWeight.Normal;
                                                            }
                                                            FontStyle fontStyle = spanStyle.fontStyle;
                                                            int i46 = fontStyle != null ? fontStyle.value : 0;
                                                            FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                                                            rememberedValue22 = ((FontFamilyResolverImpl) resolver3).m537resolveDPcqOEQ(fontFamily, fontWeight, i46, fontSynthesis != null ? fontSynthesis.value : 1);
                                                            composerImpl6.updateRememberedValue(rememberedValue22);
                                                        }
                                                        State state = (State) rememberedValue22;
                                                        boolean changed6 = composerImpl6.changed(state.getValue()) | composerImpl6.changed(density5) | composerImpl6.changed(resolver3) | composerImpl6.changed(textStyle4) | composerImpl6.changed(layoutDirection);
                                                        Object rememberedValue23 = composerImpl6.rememberedValue();
                                                        if (changed6 || rememberedValue23 == neverEqualPolicy10) {
                                                            rememberedValue23 = Integer.valueOf((int) (TextFieldDelegateKt.computeSizeForDefaultText(textStyle5, density5, resolver3, TextFieldDelegateKt.EmptyTextReplacement, 1) & 4294967295L));
                                                            composerImpl6.updateRememberedValue(rememberedValue23);
                                                        }
                                                        int intValue = ((Number) rememberedValue23).intValue();
                                                        boolean changed7 = composerImpl6.changed(textStyle4) | composerImpl6.changed(density5) | composerImpl6.changed(resolver3) | composerImpl6.changed(layoutDirection) | composerImpl6.changed(state.getValue());
                                                        Object rememberedValue24 = composerImpl6.rememberedValue();
                                                        if (changed7 || rememberedValue24 == neverEqualPolicy10) {
                                                            StringBuilder sb = new StringBuilder();
                                                            String str = TextFieldDelegateKt.EmptyTextReplacement;
                                                            sb.append(str);
                                                            sb.append('\n');
                                                            sb.append(str);
                                                            rememberedValue24 = Integer.valueOf((int) (TextFieldDelegateKt.computeSizeForDefaultText(textStyle5, density5, resolver3, sb.toString(), 2) & 4294967295L));
                                                            composerImpl6.updateRememberedValue(rememberedValue24);
                                                        }
                                                        int intValue2 = ((Number) rememberedValue24).intValue() - intValue;
                                                        Integer valueOf = i44 == 1 ? null : Integer.valueOf(((i44 - 1) * intValue2) + intValue);
                                                        Integer valueOf2 = i45 != Integer.MAX_VALUE ? Integer.valueOf(((i45 - 1) * intValue2) + intValue) : null;
                                                        Modifier m98heightInVpY3zN4 = SizeKt.m98heightInVpY3zN4(companion6, valueOf != null ? density5.mo56toDpu2uoSUM(valueOf.intValue()) : Float.NaN, valueOf2 != null ? density5.mo56toDpu2uoSUM(valueOf2.intValue()) : Float.NaN);
                                                        composerImpl6.end(false);
                                                        return m98heightInVpY3zN4;
                                                    }
                                                });
                                                boolean changedInstance10 = composerImpl5.changedInstance(legacyTextFieldState12);
                                                Object rememberedValue21 = composerImpl5.rememberedValue();
                                                if (changedInstance10 || rememberedValue21 == Composer$Companion.Empty) {
                                                    rememberedValue21 = new Pending$keyMap$2(10, legacyTextFieldState12);
                                                    composerImpl5.updateRememberedValue(rememberedValue21);
                                                }
                                                Function0 function0 = (Function0) rememberedValue21;
                                                TextFieldScrollerPosition textFieldScrollerPosition5 = textFieldScrollerPosition4;
                                                Orientation orientation2 = (Orientation) textFieldScrollerPosition5.orientation$delegate.getValue();
                                                final TextFieldValue textFieldValue4 = textFieldValue3;
                                                int i44 = TextRange.$r8$clinit;
                                                long j6 = textFieldValue4.selection;
                                                int i45 = (int) (j6 >> 32);
                                                long j7 = textFieldScrollerPosition5.previousSelection;
                                                if (i45 == ((int) (j7 >> 32)) && (i45 = (int) (j6 & 4294967295L)) == ((int) (4294967295L & j7))) {
                                                    i45 = TextRange.m524getMinimpl(j6);
                                                }
                                                textFieldScrollerPosition5.previousSelection = j6;
                                                TransformedText filterWithValidation2 = BasicTextKt.filterWithValidation(viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda02, textFieldValue4.annotatedString);
                                                int ordinal = orientation2.ordinal();
                                                if (ordinal == 0) {
                                                    verticalScrollLayoutModifier = new VerticalScrollLayoutModifier(textFieldScrollerPosition5, i45, filterWithValidation2, function0);
                                                } else {
                                                    if (ordinal != 1) {
                                                        throw new HttpException();
                                                    }
                                                    verticalScrollLayoutModifier = new HorizontalScrollLayoutModifier(textFieldScrollerPosition5, i45, filterWithValidation2, function0);
                                                }
                                                Modifier bringIntoViewRequester = ScrollIntoView.bringIntoViewRequester(Actual_jvmKt.composed(ClipKt.clipToBounds(composed22222).then(verticalScrollLayoutModifier).then(modifier4).then(modifier5), new TextFieldSizeKt$textFieldMinSize$1(0, textStyle3)).then(modifier6).then(modifier7), bringIntoViewRequesterImpl5);
                                                final FabPlacement fabPlacement10 = fabPlacement9;
                                                final TextFieldSelectionManager textFieldSelectionManager14 = textFieldSelectionManager13;
                                                final Density density5 = density4;
                                                final int i46 = i41;
                                                final boolean z14 = z12;
                                                final boolean z15 = z13;
                                                final Function1 function19 = function18;
                                                SimpleLayoutKt.SimpleLayout(bringIntoViewRequester, ThreadMap_jvmKt.rememberComposableLambda(-363167407, new Function2() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.5.1.1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(2);
                                                    }

                                                    /* JADX WARN: Code restructure failed: missing block: B:22:0x0095, code lost:
                                                    
                                                        if (r2 != false) goto L26;
                                                     */
                                                    @Override // kotlin.jvm.functions.Function2
                                                    /*
                                                        Code decompiled incorrectly, please refer to instructions dump.
                                                    */
                                                    public final Object invoke(Object obj17, Object obj18) {
                                                        ComposerImpl composerImpl6 = (ComposerImpl) obj17;
                                                        if ((((Number) obj18).intValue() & 3) == 2 && composerImpl6.getSkipping()) {
                                                            composerImpl6.skipToGroupEnd();
                                                        } else {
                                                            final TextFieldValue textFieldValue5 = textFieldValue4;
                                                            final FabPlacement fabPlacement11 = fabPlacement10;
                                                            final LegacyTextFieldState legacyTextFieldState13 = legacyTextFieldState12;
                                                            final Density density6 = density5;
                                                            final int i47 = i46;
                                                            final Function1 function110 = function19;
                                                            MeasurePolicy measurePolicy = new MeasurePolicy() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.5.1.1.2
                                                                @Override // androidx.compose.ui.layout.MeasurePolicy
                                                                public final int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i48) {
                                                                    LegacyTextFieldState legacyTextFieldState14 = LegacyTextFieldState.this;
                                                                    legacyTextFieldState14.textDelegate.layoutIntrinsics(intrinsicMeasureScope.getLayoutDirection());
                                                                    Request.Builder builder2 = legacyTextFieldState14.textDelegate.paragraphIntrinsics;
                                                                    if (builder2 != null) {
                                                                        return BasicTextKt.ceilToIntPx(builder2.getMaxIntrinsicWidth());
                                                                    }
                                                                    throw new IllegalStateException("layoutIntrinsics must be called first");
                                                                }

                                                                /* JADX WARN: Removed duplicated region for block: B:40:0x01f1  */
                                                                /* JADX WARN: Removed duplicated region for block: B:46:0x0221  */
                                                                /* JADX WARN: Removed duplicated region for block: B:50:0x022d  */
                                                                /* JADX WARN: Removed duplicated region for block: B:52:0x0218  */
                                                                /* JADX WARN: Removed duplicated region for block: B:68:0x0140  */
                                                                /* JADX WARN: Removed duplicated region for block: B:75:0x0156  */
                                                                /* JADX WARN: Removed duplicated region for block: B:87:0x0272  */
                                                                @Override // androidx.compose.ui.layout.MeasurePolicy
                                                                /* renamed from: measure-3p2s80s */
                                                                /*
                                                                    Code decompiled incorrectly, please refer to instructions dump.
                                                                */
                                                                public final MeasureResult mo12measure3p2s80s(MeasureScope measureScope, List list, long j8) {
                                                                    boolean z16;
                                                                    TextLayoutResultProxy textLayoutResultProxy;
                                                                    TextLayoutResult textLayoutResult;
                                                                    LegacyTextFieldState legacyTextFieldState14;
                                                                    int m567getMinWidthimpl;
                                                                    int m565getMaxWidthimpl;
                                                                    Request.Builder builder2;
                                                                    TextLayoutResult textLayoutResult2;
                                                                    AnonymousClass2 anonymousClass2;
                                                                    LegacyTextFieldState legacyTextFieldState15;
                                                                    LegacyTextFieldState legacyTextFieldState16 = LegacyTextFieldState.this;
                                                                    Snapshot currentThreadSnapshot = SnapshotIdSetKt.getCurrentThreadSnapshot();
                                                                    Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
                                                                    Snapshot makeCurrentNonObservable = SnapshotIdSetKt.makeCurrentNonObservable(currentThreadSnapshot);
                                                                    try {
                                                                        TextLayoutResultProxy layoutResult = legacyTextFieldState16.getLayoutResult();
                                                                        TextLayoutResult textLayoutResult3 = layoutResult != null ? layoutResult.value : null;
                                                                        TextDelegate textDelegate2 = legacyTextFieldState16.textDelegate;
                                                                        LayoutDirection layoutDirection = measureScope.getLayoutDirection();
                                                                        int i48 = textDelegate2.overflow;
                                                                        boolean z17 = textDelegate2.softWrap;
                                                                        int i49 = textDelegate2.maxLines;
                                                                        if (textLayoutResult3 != null) {
                                                                            MultiParagraph multiParagraph = textLayoutResult3.multiParagraph;
                                                                            if (!multiParagraph.intrinsics.getHasStaleResolvedFonts()) {
                                                                                TextLayoutInput textLayoutInput = textLayoutResult3.layoutInput;
                                                                                if (Intrinsics.areEqual(textLayoutInput.text, textDelegate2.text) && textLayoutInput.style.hasSameLayoutAffectingAttributes(textDelegate2.style) && Intrinsics.areEqual(textLayoutInput.placeholders, textDelegate2.placeholders) && textLayoutInput.maxLines == i49 && textLayoutInput.softWrap == z17 && WindowCompat.m608equalsimpl0$1(textLayoutInput.overflow, i48) && Intrinsics.areEqual(textLayoutInput.density, textDelegate2.density) && textLayoutInput.layoutDirection == layoutDirection && Intrinsics.areEqual(textLayoutInput.fontFamilyResolver, textDelegate2.fontFamilyResolver)) {
                                                                                    int m567getMinWidthimpl2 = Constraints.m567getMinWidthimpl(j8);
                                                                                    z16 = z17;
                                                                                    long j9 = textLayoutInput.constraints;
                                                                                    if (m567getMinWidthimpl2 == Constraints.m567getMinWidthimpl(j9) && ((!z16 && !WindowCompat.m608equalsimpl0$1(i48, 2)) || (Constraints.m565getMaxWidthimpl(j8) == Constraints.m565getMaxWidthimpl(j9) && Constraints.m564getMaxHeightimpl(j8) == Constraints.m564getMaxHeightimpl(j9)))) {
                                                                                        legacyTextFieldState14 = legacyTextFieldState16;
                                                                                        textLayoutResult = textLayoutResult3;
                                                                                        textLayoutResultProxy = layoutResult;
                                                                                        textLayoutResult2 = new TextLayoutResult(new TextLayoutInput(textLayoutInput.text, textDelegate2.style, textLayoutInput.placeholders, textLayoutInput.maxLines, textLayoutInput.softWrap, textLayoutInput.overflow, textLayoutInput.density, textLayoutInput.layoutDirection, textLayoutInput.fontFamilyResolver, j8), multiParagraph, MathKt.m715constrain4WqzIAM(j8, IntSizeKt.IntSize(BasicTextKt.ceilToIntPx(multiParagraph.width), BasicTextKt.ceilToIntPx(multiParagraph.height))));
                                                                                        long j102222 = textLayoutResult2.size;
                                                                                        Integer valueOf3222 = Integer.valueOf((int) (j102222 >> 32));
                                                                                        Integer valueOf22222 = Integer.valueOf((int) (j102222 & 4294967295L));
                                                                                        int intValue3222 = valueOf3222.intValue();
                                                                                        int intValue22222 = valueOf22222.intValue();
                                                                                        if (Intrinsics.areEqual(textLayoutResult, textLayoutResult2)) {
                                                                                            TextLayoutResultProxy textLayoutResultProxy2 = textLayoutResultProxy;
                                                                                            TextLayoutResultProxy textLayoutResultProxy3 = new TextLayoutResultProxy(textLayoutResultProxy2 != null ? textLayoutResultProxy2.decorationBoxCoordinates : null, textLayoutResult2);
                                                                                            legacyTextFieldState15 = legacyTextFieldState14;
                                                                                            legacyTextFieldState15.layoutResultState.setValue(textLayoutResultProxy3);
                                                                                            legacyTextFieldState15.isLayoutResultStale = false;
                                                                                            anonymousClass2 = this;
                                                                                            function110.invoke(textLayoutResult2);
                                                                                            BasicTextKt.notifyFocusedRect(legacyTextFieldState15, textFieldValue5, fabPlacement11);
                                                                                        } else {
                                                                                            anonymousClass2 = this;
                                                                                            legacyTextFieldState15 = legacyTextFieldState14;
                                                                                        }
                                                                                        legacyTextFieldState15.minHeightForSingleLineField$delegate.setValue(new Dp(density6.mo56toDpu2uoSUM(i47 != 1 ? BasicTextKt.ceilToIntPx(textLayoutResult2.multiParagraph.getLineBottom(0)) : 0)));
                                                                                        return measureScope.layout$1(intValue3222, intValue22222, MapsKt__MapsKt.mapOf(new Pair(AlignmentLineKt.FirstBaseline, Integer.valueOf(Math.round(textLayoutResult2.firstBaseline))), new Pair(AlignmentLineKt.LastBaseline, Integer.valueOf(Math.round(textLayoutResult2.lastBaseline)))), TextFieldKeyInput$process$2$3.INSTANCE$3);
                                                                                    }
                                                                                    textLayoutResultProxy = layoutResult;
                                                                                    textLayoutResult = textLayoutResult3;
                                                                                    legacyTextFieldState14 = legacyTextFieldState16;
                                                                                    textDelegate2.layoutIntrinsics(layoutDirection);
                                                                                    m567getMinWidthimpl = Constraints.m567getMinWidthimpl(j8);
                                                                                    m565getMaxWidthimpl = ((!z16 || WindowCompat.m608equalsimpl0$1(i48, 2)) && Constraints.m561getHasBoundedWidthimpl(j8)) ? Constraints.m565getMaxWidthimpl(j8) : Integer.MAX_VALUE;
                                                                                    int i50 = (z16 && WindowCompat.m608equalsimpl0$1(i48, 2)) ? 1 : i49;
                                                                                    if (m567getMinWidthimpl != m565getMaxWidthimpl) {
                                                                                        Request.Builder builder3 = textDelegate2.paragraphIntrinsics;
                                                                                        if (builder3 == null) {
                                                                                            throw new IllegalStateException("layoutIntrinsics must be called first");
                                                                                        }
                                                                                        m565getMaxWidthimpl = Collections.coerceIn(BasicTextKt.ceilToIntPx(builder3.getMaxIntrinsicWidth()), m567getMinWidthimpl, m565getMaxWidthimpl);
                                                                                    }
                                                                                    builder2 = textDelegate2.paragraphIntrinsics;
                                                                                    if (builder2 != null) {
                                                                                        throw new IllegalStateException("layoutIntrinsics must be called first");
                                                                                    }
                                                                                    int m564getMaxHeightimpl = Constraints.m564getMaxHeightimpl(j8);
                                                                                    int min2 = Math.min(0, 262142);
                                                                                    int min3 = m565getMaxWidthimpl == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(m565getMaxWidthimpl, 262142);
                                                                                    int access$maxAllowedForSize = MathKt.access$maxAllowedForSize(min3 == Integer.MAX_VALUE ? min2 : min3);
                                                                                    MultiParagraph multiParagraph2 = new MultiParagraph(builder2, MathKt.Constraints(min2, min3, Math.min(access$maxAllowedForSize, 0), m564getMaxHeightimpl != Integer.MAX_VALUE ? Math.min(access$maxAllowedForSize, m564getMaxHeightimpl) : Integer.MAX_VALUE), i50, WindowCompat.m608equalsimpl0$1(i48, 2));
                                                                                    textLayoutResult2 = new TextLayoutResult(new TextLayoutInput(textDelegate2.text, textDelegate2.style, textDelegate2.placeholders, textDelegate2.maxLines, textDelegate2.softWrap, textDelegate2.overflow, textDelegate2.density, layoutDirection, textDelegate2.fontFamilyResolver, j8), multiParagraph2, MathKt.m715constrain4WqzIAM(j8, IntSizeKt.IntSize(BasicTextKt.ceilToIntPx(multiParagraph2.width), BasicTextKt.ceilToIntPx(multiParagraph2.height))));
                                                                                    long j1022222 = textLayoutResult2.size;
                                                                                    Integer valueOf32222 = Integer.valueOf((int) (j1022222 >> 32));
                                                                                    Integer valueOf222222 = Integer.valueOf((int) (j1022222 & 4294967295L));
                                                                                    int intValue32222 = valueOf32222.intValue();
                                                                                    int intValue222222 = valueOf222222.intValue();
                                                                                    if (Intrinsics.areEqual(textLayoutResult, textLayoutResult2)) {
                                                                                    }
                                                                                    legacyTextFieldState15.minHeightForSingleLineField$delegate.setValue(new Dp(density6.mo56toDpu2uoSUM(i47 != 1 ? BasicTextKt.ceilToIntPx(textLayoutResult2.multiParagraph.getLineBottom(0)) : 0)));
                                                                                    return measureScope.layout$1(intValue32222, intValue222222, MapsKt__MapsKt.mapOf(new Pair(AlignmentLineKt.FirstBaseline, Integer.valueOf(Math.round(textLayoutResult2.firstBaseline))), new Pair(AlignmentLineKt.LastBaseline, Integer.valueOf(Math.round(textLayoutResult2.lastBaseline)))), TextFieldKeyInput$process$2$3.INSTANCE$3);
                                                                                }
                                                                            }
                                                                        }
                                                                        z16 = z17;
                                                                        textLayoutResultProxy = layoutResult;
                                                                        textLayoutResult = textLayoutResult3;
                                                                        legacyTextFieldState14 = legacyTextFieldState16;
                                                                        textDelegate2.layoutIntrinsics(layoutDirection);
                                                                        m567getMinWidthimpl = Constraints.m567getMinWidthimpl(j8);
                                                                        if (z16) {
                                                                        }
                                                                        if (z16) {
                                                                        }
                                                                        if (m567getMinWidthimpl != m565getMaxWidthimpl) {
                                                                        }
                                                                        builder2 = textDelegate2.paragraphIntrinsics;
                                                                        if (builder2 != null) {
                                                                        }
                                                                    } finally {
                                                                        SnapshotIdSetKt.restoreNonObservable(currentThreadSnapshot, makeCurrentNonObservable, readObserver);
                                                                    }
                                                                }
                                                            };
                                                            Modifier.Companion companion6 = Modifier.Companion.$$INSTANCE;
                                                            int i48 = composerImpl6.compoundKeyHash;
                                                            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl6.currentCompositionLocalScope();
                                                            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl6, companion6);
                                                            ComposeUiNode.Companion.getClass();
                                                            LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                                                            composerImpl6.startReusableNode();
                                                            if (composerImpl6.inserting) {
                                                                composerImpl6.createNode(layoutNode$Companion$Constructor$1);
                                                            } else {
                                                                composerImpl6.useNode();
                                                            }
                                                            AnchoredGroupPath.m237setimpl(composerImpl6, measurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                                            AnchoredGroupPath.m237setimpl(composerImpl6, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                                            ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                                            if (composerImpl6.inserting || !Intrinsics.areEqual(composerImpl6.rememberedValue(), Integer.valueOf(i48))) {
                                                                Scale$$ExternalSyntheticOutline0.m(i48, composerImpl6, i48, composeUiNode$Companion$SetModifier$1);
                                                            }
                                                            AnchoredGroupPath.m237setimpl(composerImpl6, materializeModifier, ComposeUiNode.Companion.SetModifier);
                                                            boolean z16 = true;
                                                            composerImpl6.end(true);
                                                            HandleState handleState = legacyTextFieldState13.getHandleState();
                                                            HandleState handleState2 = HandleState.None;
                                                            boolean z17 = z14;
                                                            if (handleState != handleState2 && legacyTextFieldState13.getLayoutCoordinates() != null) {
                                                                LayoutCoordinates layoutCoordinates = legacyTextFieldState13.getLayoutCoordinates();
                                                                Intrinsics.checkNotNull(layoutCoordinates);
                                                                if (layoutCoordinates.isAttached()) {
                                                                }
                                                            }
                                                            z16 = false;
                                                            TextFieldSelectionManager textFieldSelectionManager15 = TextFieldSelectionManager.this;
                                                            BasicTextKt.access$SelectionToolbarAndHandles(textFieldSelectionManager15, z16, composerImpl6, 0);
                                                            if (legacyTextFieldState13.getHandleState() == HandleState.Cursor && !z15 && z17) {
                                                                composerImpl6.startReplaceGroup(-2032274);
                                                                BasicTextKt.TextFieldCursorHandle(textFieldSelectionManager15, composerImpl6, 0);
                                                                composerImpl6.end(false);
                                                            } else {
                                                                composerImpl6.startReplaceGroup(-1955394);
                                                                composerImpl6.end(false);
                                                            }
                                                        }
                                                        return Unit.INSTANCE;
                                                    }
                                                }, composerImpl5), composerImpl5, 48);
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }, composerImpl4), composerImpl4, 6);
                                }
                                return Unit.INSTANCE;
                            }
                        }, composerImpl), composerImpl, 384);
                    } else {
                        emptyList = emptyList3;
                    }
                }
            } else {
                density = density3;
            }
            resolver = resolver2;
            density2 = density;
            focusOwner2 = focusOwner4;
            composerImpl3 = composerImpl2;
            textDelegate = new TextDelegate(annotatedString4, textStyle, Integer.MAX_VALUE, 1, z, 1, density2, resolver, emptyList);
            legacyTextFieldState = legacyTextFieldState7;
            z5 = true;
            if (legacyTextFieldState.textDelegate != textDelegate) {
            }
            legacyTextFieldState.textDelegate = textDelegate;
            textInputSession = legacyTextFieldState.inputSession;
            loaderManagerImpl = legacyTextFieldState.processor;
            textRange2 = textRange;
            boolean areEqual222 = Intrinsics.areEqual(textRange2, ((WavFormat) loaderManagerImpl.mLoaderViewModel).m635getCompositionMzsxiRA$ui_text_release());
            areEqual = Intrinsics.areEqual(((TextFieldValue) loaderManagerImpl.mLifecycleOwner).annotatedString, annotatedString2);
            long j422 = textFieldValue.selection;
            if (areEqual) {
            }
            if (textRange2 == null) {
            }
            if (z5) {
            }
            WavFormat wavFormat222 = (WavFormat) loaderManagerImpl.mLoaderViewModel;
            wavFormat222.blockSize = -1;
            wavFormat222.bitsPerSample = -1;
            m547copy3r_uNRQ$default = TextFieldValue.m547copy3r_uNRQ$default(textFieldValue, null, 0L, 3);
            TextFieldValue textFieldValue222 = (TextFieldValue) loaderManagerImpl.mLifecycleOwner;
            loaderManagerImpl.mLifecycleOwner = m547copy3r_uNRQ$default;
            if (textInputSession != null) {
            }
            rememberedValue = composerImpl.rememberedValue();
            Object obj822 = rememberedValue;
            if (rememberedValue == neverEqualPolicy8) {
            }
            undoManager = (UndoManager) obj822;
            long currentTimeMillis22 = System.currentTimeMillis();
            if (!undoManager.forceNextSnapshot) {
            }
            undoManager.lastSnapshot = Long.valueOf(currentTimeMillis22);
            undoManager.makeSnapshot(textFieldValue);
            rememberedValue2 = composerImpl.rememberedValue();
            Object obj922 = rememberedValue2;
            if (rememberedValue2 == neverEqualPolicy8) {
            }
            final TextFieldSelectionManager textFieldSelectionManager822 = (TextFieldSelectionManager) obj922;
            FabPlacement fabPlacement822 = transformedText.offsetMapping;
            textFieldSelectionManager822.offsetMapping = fabPlacement822;
            final LegacyTextFieldState legacyTextFieldState822 = legacyTextFieldState2;
            textFieldSelectionManager822.onValueChange = legacyTextFieldState822.onValueChange;
            textFieldSelectionManager822.state = legacyTextFieldState822;
            textFieldSelectionManager822.value$delegate.setValue(textFieldValue);
            textFieldSelectionManager822.clipboardManager = (ClipboardManager) composerImpl3.consume(CompositionLocalsKt.LocalClipboardManager);
            textFieldSelectionManager822.textToolbar = (TextToolbar) composerImpl3.consume(CompositionLocalsKt.LocalTextToolbar);
            textFieldSelectionManager822.hapticFeedBack = (HapticFeedback) composerImpl3.consume(CompositionLocalsKt.LocalHapticFeedback);
            FocusRequester focusRequester622 = focusRequester;
            textFieldSelectionManager822.focusRequester = focusRequester622;
            final boolean z1122 = !z3;
            textFieldSelectionManager822.editable$delegate.setValue(Boolean.valueOf(z1122));
            textFieldSelectionManager822.enabled$delegate.setValue(Boolean.valueOf(z2));
            rememberedValue3 = composerImpl.rememberedValue();
            Object obj1022 = rememberedValue3;
            if (rememberedValue3 == neverEqualPolicy8) {
            }
            final CoroutineScope contextScope22 = ((CompositionScopedCoroutineScopeCanceller) obj1022).coroutineScope;
            rememberedValue4 = composerImpl.rememberedValue();
            Object obj1122 = rememberedValue4;
            if (rememberedValue4 == neverEqualPolicy8) {
            }
            BringIntoViewRequesterImpl bringIntoViewRequesterImpl322 = (BringIntoViewRequesterImpl) obj1122;
            Modifier.Companion companion322 = Modifier.Companion.$$INSTANCE;
            i9 = i8;
            int i3522 = i9 & 7168;
            i10 = i9 & 57344;
            textInputService2 = textInputService;
            final TransformedText transformedText322 = transformedText;
            int i3622 = i7;
            boolean changedInstance722 = composerImpl3.changedInstance(legacyTextFieldState822) | (i3522 == 2048) | (i10 == 16384) | composerImpl3.changedInstance(textInputService2) | (i3622 == 4);
            i11 = (i9 & 112) ^ 48;
            if (i11 <= 32) {
            }
            i12 = i10;
            textInputService3 = textInputService2;
            if ((i9 & 48) != 32) {
            }
            z7 = true;
            changedInstance = changedInstance722 | z7 | composerImpl3.changedInstance(fabPlacement822) | composerImpl3.changedInstance(contextScope22) | composerImpl3.changedInstance(bringIntoViewRequesterImpl322) | composerImpl3.changedInstance(textFieldSelectionManager822);
            rememberedValue5 = composerImpl.rememberedValue();
            if (changedInstance) {
            }
            i13 = i3522;
            companion = companion322;
            i14 = i12;
            bringIntoViewRequesterImpl = bringIntoViewRequesterImpl322;
            i15 = i9;
            focusRequester2 = focusRequester622;
            final TextInputService textInputService822222 = textInputService3;
            fabPlacement = fabPlacement822;
            textFieldSelectionManager = textFieldSelectionManager822;
            i16 = i11;
            undoManager2 = undoManager;
            neverEqualPolicy = neverEqualPolicy8;
            legacyTextFieldState3 = legacyTextFieldState822;
            mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
            Function1 function1322222 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$focusModifier$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj1222222) {
                    TextLayoutResultProxy layoutResult;
                    FocusStateImpl focusStateImpl = (FocusStateImpl) obj1222222;
                    LegacyTextFieldState legacyTextFieldState922222 = LegacyTextFieldState.this;
                    if (legacyTextFieldState922222.getHasFocus() != focusStateImpl.isFocused()) {
                        legacyTextFieldState922222.hasFocus$delegate.setValue(Boolean.valueOf(focusStateImpl.isFocused()));
                        boolean hasFocus = legacyTextFieldState922222.getHasFocus();
                        FabPlacement fabPlacement9 = fabPlacement;
                        TextFieldValue textFieldValue3 = textFieldValue;
                        if (hasFocus && z2 && !z3) {
                            BasicTextKt.access$startInputSession(textInputService822222, legacyTextFieldState922222, textFieldValue3, imeOptions, fabPlacement9);
                        } else {
                            BasicTextKt.access$endInputSession(legacyTextFieldState922222);
                        }
                        if (focusStateImpl.isFocused() && (layoutResult = legacyTextFieldState922222.getLayoutResult()) != null) {
                            JobKt.launch$default(contextScope22, null, null, new CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1(bringIntoViewRequesterImpl, textFieldValue3, legacyTextFieldState922222, layoutResult, fabPlacement9, null), 3);
                        }
                        if (!focusStateImpl.isFocused()) {
                            textFieldSelectionManager822.m184deselect_kEHs6E$foundation_release(null);
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            composerImpl3.updateRememberedValue(function1322222);
            rememberedValue5 = function1322222;
            focusable = FocusableKt.focusable(FocusTraversalKt.onFocusChanged(FocusTraversalKt.focusRequester(companion, focusRequester2), (Function1) rememberedValue5), z2, mutableInteractionSourceImpl2);
            rememberUpdatedState = AnchoredGroupPath.rememberUpdatedState(Boolean.valueOf((z2 || z3) ? false : true), composerImpl3);
            Unit unit22222 = Unit.INSTANCE;
            legacyTextFieldState4 = legacyTextFieldState3;
            textInputService4 = textInputService3;
            textFieldSelectionManager2 = textFieldSelectionManager;
            i17 = i16;
            changed = composerImpl3.changed(rememberUpdatedState) | composerImpl3.changedInstance(legacyTextFieldState4) | composerImpl3.changedInstance(textInputService4) | composerImpl3.changedInstance(textFieldSelectionManager2) | ((i17 <= 32 && composerImpl3.changed(imeOptions)) || (i15 & 48) == 32);
            rememberedValue6 = composerImpl.rememberedValue();
            neverEqualPolicy2 = neverEqualPolicy;
            if (changed) {
            }
            modifier2 = focusable;
            neverEqualPolicy3 = neverEqualPolicy2;
            mutableState = rememberUpdatedState;
            i18 = i17;
            textFieldSelectionManager3 = textFieldSelectionManager2;
            textInputService5 = textInputService4;
            CoreTextFieldKt$CoreTextField$2$1 coreTextFieldKt$CoreTextField$2$122222 = new CoreTextFieldKt$CoreTextField$2$1(legacyTextFieldState4, rememberUpdatedState, textInputService4, textFieldSelectionManager2, imeOptions, null);
            composerImpl3.updateRememberedValue(coreTextFieldKt$CoreTextField$2$122222);
            rememberedValue6 = coreTextFieldKt$CoreTextField$2$122222;
            AnchoredGroupPath.LaunchedEffect(composerImpl3, unit22222, (Function2) rememberedValue6);
            changedInstance2 = composerImpl3.changedInstance(legacyTextFieldState4);
            Object rememberedValue1722222 = composerImpl.rememberedValue();
            Object obj1222222 = rememberedValue1722222;
            if (!changedInstance2) {
            }
            LegacyTextFieldState$onValueChange$1 legacyTextFieldState$onValueChange$132222 = new LegacyTextFieldState$onValueChange$1(legacyTextFieldState4, 2);
            composerImpl3.updateRememberedValue(legacyTextFieldState$onValueChange$132222);
            obj1222222 = legacyTextFieldState$onValueChange$132222;
            Modifier pointerInput22222 = SuspendingPointerInputFilterKt.pointerInput(companion, 8675309, new SelectionGesturesKt$updateSelectionTouchMode$1((Function1) obj1222222, null));
            int i3722222 = i14;
            i19 = i13;
            fabPlacement2 = fabPlacement;
            changedInstance3 = composerImpl3.changedInstance(legacyTextFieldState4) | (i3722222 != 16384) | (i19 != 2048) | composerImpl3.changedInstance(fabPlacement2) | composerImpl3.changedInstance(textFieldSelectionManager3);
            rememberedValue7 = composerImpl.rememberedValue();
            if (changedInstance3) {
            }
            final FocusRequester focusRequester722222 = focusRequester2;
            neverEqualPolicy4 = neverEqualPolicy3;
            fabPlacement3 = fabPlacement2;
            final TextFieldSelectionManager textFieldSelectionManager922222 = textFieldSelectionManager3;
            focusRequester3 = focusRequester2;
            i20 = i19;
            Function1 function1422222 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$pointerModifier$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj13) {
                    SoftwareKeyboardController softwareKeyboardController2;
                    long j6 = ((Offset) obj13).packedValue;
                    LegacyTextFieldState legacyTextFieldState922222 = LegacyTextFieldState.this;
                    if (!legacyTextFieldState922222.getHasFocus()) {
                        focusRequester722222.focus$ui_release();
                    } else if (!z3 && (softwareKeyboardController2 = legacyTextFieldState922222.keyboardController) != null) {
                        ((DelegatingSoftwareKeyboardController) softwareKeyboardController2).show();
                    }
                    if (legacyTextFieldState922222.getHasFocus() && z2) {
                        if (legacyTextFieldState922222.getHandleState() != HandleState.Selection) {
                            TextLayoutResultProxy layoutResult = legacyTextFieldState922222.getLayoutResult();
                            if (layoutResult != null) {
                                int m143getOffsetForPosition3MmeM6k = layoutResult.m143getOffsetForPosition3MmeM6k(j6, true);
                                fabPlacement3.transformedToOriginal(m143getOffsetForPosition3MmeM6k);
                                legacyTextFieldState922222.onValueChange.invoke(TextFieldValue.m547copy3r_uNRQ$default((TextFieldValue) legacyTextFieldState922222.processor.mLifecycleOwner, null, TextRangeKt.TextRange(m143getOffsetForPosition3MmeM6k, m143getOffsetForPosition3MmeM6k), 5));
                                if (legacyTextFieldState922222.textDelegate.text.text.length() > 0) {
                                    legacyTextFieldState922222.handleState$delegate.setValue(HandleState.Cursor);
                                }
                            }
                        } else {
                            textFieldSelectionManager922222.m184deselect_kEHs6E$foundation_release(new Offset(j6));
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            composerImpl3.updateRememberedValue(function1422222);
            rememberedValue7 = function1422222;
            Function1 function1522222 = (Function1) rememberedValue7;
            if (z2) {
            }
            DrawResult drawResult22222 = textFieldSelectionManager3.mouseSelectionObserver;
            TextFieldSelectionManager$cursorDragObserver$1 textFieldSelectionManager$cursorDragObserver$122222 = textFieldSelectionManager3.touchSelectionObserver;
            then = pointerInput22222.then(new SuspendPointerInputElement(drawResult22222, textFieldSelectionManager$cursorDragObserver$122222, new SelectionGesturesKt$selectionGestureInput$1(drawResult22222, textFieldSelectionManager$cursorDragObserver$122222, null), 4)).then(new PointerHoverIconModifierElement(false));
            fabPlacement4 = fabPlacement3;
            changedInstance4 = composerImpl3.changedInstance(legacyTextFieldState4) | (i3622 != 4) | composerImpl3.changedInstance(fabPlacement4);
            Object rememberedValue1822222 = composerImpl.rememberedValue();
            if (changedInstance4) {
            }
            AppBarKt$settleAppBar$2 appBarKt$settleAppBar$222222 = new AppBarKt$settleAppBar$2(legacyTextFieldState4, textFieldValue, fabPlacement4, 11);
            composerImpl3.updateRememberedValue(appBarKt$settleAppBar$222222);
            obj2 = appBarKt$settleAppBar$222222;
            final Modifier drawBehind22222 = ClipKt.drawBehind(companion, (Function1) obj2);
            windowInfo2 = windowInfo;
            changedInstance5 = composerImpl3.changedInstance(legacyTextFieldState4) | (i20 != 2048) | composerImpl3.changed(windowInfo2) | composerImpl3.changedInstance(textFieldSelectionManager3) | (i3622 != 4) | composerImpl3.changedInstance(fabPlacement4);
            Object rememberedValue1922222 = composerImpl.rememberedValue();
            if (changedInstance5) {
            }
            windowInfo3 = windowInfo2;
            i21 = i3622;
            fabPlacement5 = fabPlacement4;
            final TextFieldSelectionManager textFieldSelectionManager1022222 = textFieldSelectionManager3;
            modifier3 = then;
            neverEqualPolicy6 = neverEqualPolicy5;
            Function1 function1622222 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$onPositionedModifier$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj13) {
                    TextInputSession textInputSession2;
                    LayoutCoordinates layoutCoordinates;
                    LayoutCoordinates layoutCoordinates2;
                    LayoutCoordinates layoutCoordinates3 = (LayoutCoordinates) obj13;
                    LegacyTextFieldState legacyTextFieldState922222 = LegacyTextFieldState.this;
                    legacyTextFieldState922222._layoutCoordinates = layoutCoordinates3;
                    TextLayoutResultProxy layoutResult = legacyTextFieldState922222.getLayoutResult();
                    if (layoutResult != null) {
                        layoutResult.innerTextFieldCoordinates = layoutCoordinates3;
                    }
                    if (z2) {
                        HandleState handleState = legacyTextFieldState922222.getHandleState();
                        HandleState handleState2 = HandleState.Selection;
                        TextFieldValue textFieldValue3 = textFieldValue;
                        TextFieldSelectionManager textFieldSelectionManager1122222 = textFieldSelectionManager1022222;
                        ParcelableSnapshotMutableState parcelableSnapshotMutableState = legacyTextFieldState922222.showCursorHandle$delegate;
                        if (handleState == handleState2) {
                            if (((Boolean) legacyTextFieldState922222.showFloatingToolbar$delegate.getValue()).booleanValue() && ((WindowInfoImpl) windowInfo3).isWindowFocused()) {
                                textFieldSelectionManager1122222.showSelectionToolbar$foundation_release();
                            } else {
                                textFieldSelectionManager1122222.hideSelectionToolbar$foundation_release();
                            }
                            legacyTextFieldState922222.showSelectionHandleStart$delegate.setValue(Boolean.valueOf(SimpleLayoutKt.isSelectionHandleInVisibleBound(textFieldSelectionManager1122222, true)));
                            legacyTextFieldState922222.showSelectionHandleEnd$delegate.setValue(Boolean.valueOf(SimpleLayoutKt.isSelectionHandleInVisibleBound(textFieldSelectionManager1122222, false)));
                            parcelableSnapshotMutableState.setValue(Boolean.valueOf(TextRange.m521getCollapsedimpl(textFieldValue3.selection)));
                        } else if (legacyTextFieldState922222.getHandleState() == HandleState.Cursor) {
                            parcelableSnapshotMutableState.setValue(Boolean.valueOf(SimpleLayoutKt.isSelectionHandleInVisibleBound(textFieldSelectionManager1122222, true)));
                        }
                        FabPlacement fabPlacement9 = fabPlacement5;
                        BasicTextKt.notifyFocusedRect(legacyTextFieldState922222, textFieldValue3, fabPlacement9);
                        TextLayoutResultProxy layoutResult2 = legacyTextFieldState922222.getLayoutResult();
                        if (layoutResult2 != null && (textInputSession2 = legacyTextFieldState922222.inputSession) != null && legacyTextFieldState922222.getHasFocus() && (layoutCoordinates = layoutResult2.innerTextFieldCoordinates) != null && layoutCoordinates.isAttached() && (layoutCoordinates2 = layoutResult2.decorationBoxCoordinates) != null) {
                            Recomposer$effectJob$1$1 recomposer$effectJob$1$1 = new Recomposer$effectJob$1$1(16, layoutCoordinates);
                            Rect visibleBounds = SimpleLayoutKt.visibleBounds(layoutCoordinates);
                            Rect localBoundingBoxOf = layoutCoordinates.localBoundingBoxOf(layoutCoordinates2, false);
                            if (Intrinsics.areEqual((TextInputSession) textInputSession2.textInputService._currentInputSession.get(), textInputSession2)) {
                                textInputSession2.platformTextInputService.updateTextLayoutResult(textFieldValue3, fabPlacement9, layoutResult2.value, recomposer$effectJob$1$1, visibleBounds, localBoundingBoxOf);
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            composerImpl3.updateRememberedValue(function1622222);
            obj3 = function1622222;
            final Modifier onGloballyPositioned32222 = LayoutIdKt.onGloballyPositioned(companion, (Function1) obj3);
            boolean changedInstance822222 = composerImpl3.changedInstance(transformedText322) | (i21 != 4) | (i20 != 2048) | composerImpl3.changed(false);
            fabPlacement6 = fabPlacement5;
            boolean changedInstance922222 = changedInstance822222 | (i3722222 != 16384) | composerImpl3.changedInstance(legacyTextFieldState4) | composerImpl3.changedInstance(fabPlacement6) | composerImpl3.changedInstance(textFieldSelectionManager3);
            i22 = i18;
            textFieldSelectionManager4 = textFieldSelectionManager3;
            z8 = changedInstance922222 | ((i22 <= 32 && composerImpl3.changed(imeOptions)) || (i15 & 48) == 32);
            rememberedValue8 = composerImpl.rememberedValue();
            if (z8) {
            }
            neverEqualPolicy7 = neverEqualPolicy6;
            textFieldSelectionManager5 = textFieldSelectionManager4;
            i23 = i22;
            legacyTextFieldState5 = legacyTextFieldState4;
            mutableState2 = mutableState;
            final FocusRequester focusRequester822222 = focusRequester3;
            Function1 function1722222 = new Function1() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1$1

                /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1$1$6, reason: invalid class name */
                public final class AnonymousClass6 extends Lambda implements Function0 {
                    public final /* synthetic */ Object $focusRequester;
                    public final /* synthetic */ int $r8$classId = 0;
                    public final /* synthetic */ boolean $readOnly;
                    public final /* synthetic */ Object $state;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass6(LegacyTextFieldState legacyTextFieldState, FocusRequester focusRequester, boolean z) {
                        super(0);
                        this.$state = legacyTextFieldState;
                        this.$focusRequester = focusRequester;
                        this.$readOnly = z;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        SoftwareKeyboardController softwareKeyboardController;
                        switch (this.$r8$classId) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                LegacyTextFieldState legacyTextFieldState = (LegacyTextFieldState) this.$state;
                                if (!legacyTextFieldState.getHasFocus()) {
                                    ((FocusRequester) this.$focusRequester).focus$ui_release();
                                } else if (!this.$readOnly && (softwareKeyboardController = legacyTextFieldState.keyboardController) != null) {
                                    ((DelegatingSoftwareKeyboardController) softwareKeyboardController).show();
                                }
                                return Boolean.TRUE;
                            default:
                                if (this.$readOnly) {
                                    SavedStateRegistry savedStateRegistry = (SavedStateRegistry) this.$state;
                                    savedStateRegistry.getClass();
                                    String key = (String) this.$focusRequester;
                                    Intrinsics.checkNotNullParameter(key, "key");
                                    savedStateRegistry.components.remove(key);
                                }
                                return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass6(boolean z, SavedStateRegistry savedStateRegistry, String str) {
                        super(0);
                        this.$readOnly = z;
                        this.$state = savedStateRegistry;
                        this.$focusRequester = str;
                    }
                }

                /* renamed from: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$semanticsModifier$1$1$7, reason: invalid class name */
                public final class AnonymousClass7 extends Lambda implements Function0 {
                    public final /* synthetic */ TextFieldSelectionManager $manager;
                    public final /* synthetic */ int $r8$classId;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public /* synthetic */ AnonymousClass7(TextFieldSelectionManager textFieldSelectionManager, int i) {
                        super(0);
                        this.$r8$classId = i;
                        this.$manager = textFieldSelectionManager;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (this.$r8$classId) {
                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                this.$manager.enterSelectionMode$foundation_release(true);
                                break;
                            case 1:
                                this.$manager.paste$foundation_release();
                                break;
                            case 2:
                                this.$manager.copy$foundation_release(true);
                                break;
                            case 3:
                                this.$manager.cut$foundation_release();
                                break;
                            case 4:
                                TextFieldSelectionManager textFieldSelectionManager = this.$manager;
                                textFieldSelectionManager.copy$foundation_release(true);
                                textFieldSelectionManager.hideSelectionToolbar$foundation_release();
                                break;
                            case OffsetKt.Right /* 5 */:
                                TextFieldSelectionManager textFieldSelectionManager2 = this.$manager;
                                textFieldSelectionManager2.cut$foundation_release();
                                textFieldSelectionManager2.hideSelectionToolbar$foundation_release();
                                break;
                            case OffsetKt.End /* 6 */:
                                TextFieldSelectionManager textFieldSelectionManager3 = this.$manager;
                                textFieldSelectionManager3.paste$foundation_release();
                                textFieldSelectionManager3.hideSelectionToolbar$foundation_release();
                                break;
                            default:
                                this.$manager.selectAll$foundation_release();
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj13) {
                    String str;
                    LegacyTextFieldState legacyTextFieldState922222;
                    boolean z12;
                    int i3822222 = 3;
                    SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj13;
                    TransformedText transformedText4 = TransformedText.this;
                    KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
                    SemanticsPropertyKey semanticsPropertyKey2 = SemanticsProperties.EditableText;
                    KProperty[] kPropertyArr2 = SemanticsPropertiesKt.$$delegatedProperties;
                    KProperty kProperty = kPropertyArr2[16];
                    semanticsPropertyKey2.setValue(semanticsConfiguration, transformedText4.text);
                    TextFieldValue textFieldValue3 = textFieldValue;
                    SemanticsPropertyKey semanticsPropertyKey22 = SemanticsProperties.TextSelectionRange;
                    KProperty kProperty2 = kPropertyArr2[17];
                    long j6 = textFieldValue3.selection;
                    semanticsPropertyKey22.setValue(semanticsConfiguration, new TextRange(j6));
                    Unit unit222222 = Unit.INSTANCE;
                    boolean z13 = z2;
                    if (!z13) {
                        semanticsConfiguration.set(SemanticsProperties.Disabled, unit222222);
                    }
                    boolean z14 = z3;
                    boolean z15 = z13 && !z14;
                    SemanticsPropertyKey semanticsPropertyKey3 = SemanticsProperties.IsEditable;
                    KProperty kProperty3 = kPropertyArr2[23];
                    semanticsPropertyKey3.setValue(semanticsConfiguration, Boolean.valueOf(z15));
                    LegacyTextFieldState legacyTextFieldState1022222 = legacyTextFieldState4;
                    semanticsConfiguration.set(SemanticsActions.GetTextLayoutResult, new AccessibilityAction(null, new LegacyTextFieldState$onValueChange$1(legacyTextFieldState1022222, i3822222)));
                    if (z15) {
                        semanticsConfiguration.set(SemanticsActions.SetText, new AccessibilityAction(null, new LegacyTextFieldState$onValueChange$1(legacyTextFieldState1022222, semanticsConfiguration)));
                        str = null;
                        legacyTextFieldState922222 = legacyTextFieldState1022222;
                        z12 = z14;
                        semanticsConfiguration.set(SemanticsActions.InsertTextAtCursor, new AccessibilityAction(null, new SheetState$Companion$Saver$2(z3, z2, legacyTextFieldState1022222, semanticsConfiguration, textFieldValue3)));
                    } else {
                        str = null;
                        legacyTextFieldState922222 = legacyTextFieldState1022222;
                        z12 = z14;
                    }
                    FabPlacement fabPlacement9 = fabPlacement6;
                    TextFieldSelectionManager textFieldSelectionManager1122222 = textFieldSelectionManager5;
                    semanticsConfiguration.set(SemanticsActions.SetSelection, new AccessibilityAction(str, new ContextMenuScope$item$1(fabPlacement9, z2, textFieldValue3, textFieldSelectionManager1122222, legacyTextFieldState922222)));
                    ImeOptions imeOptions3 = imeOptions;
                    int i3922222 = imeOptions3.imeAction;
                    LegacyTextFieldState legacyTextFieldState11 = legacyTextFieldState922222;
                    Recomposer$performRecompose$1$1 recomposer$performRecompose$1$1 = new Recomposer$performRecompose$1$1(legacyTextFieldState11, 6, imeOptions3);
                    semanticsConfiguration.set(SemanticsProperties.ImeAction, new ImeAction(i3922222));
                    semanticsConfiguration.set(SemanticsActions.OnImeAction, new AccessibilityAction(str, recomposer$performRecompose$1$1));
                    semanticsConfiguration.set(SemanticsActions.OnClick, new AccessibilityAction(str, new AnonymousClass6(legacyTextFieldState11, focusRequester822222, z12)));
                    semanticsConfiguration.set(SemanticsActions.OnLongClick, new AccessibilityAction(str, new AnonymousClass7(textFieldSelectionManager1122222, 0)));
                    if (!TextRange.m521getCollapsedimpl(j6)) {
                        semanticsConfiguration.set(SemanticsActions.CopyText, new AccessibilityAction(str, new AnonymousClass7(textFieldSelectionManager1122222, 2)));
                        if (z13 && !z12) {
                            semanticsConfiguration.set(SemanticsActions.CutText, new AccessibilityAction(str, new AnonymousClass7(textFieldSelectionManager1122222, 3)));
                        }
                    }
                    if (z13 && !z12) {
                        semanticsConfiguration.set(SemanticsActions.PasteText, new AccessibilityAction(str, new AnonymousClass7(textFieldSelectionManager1122222, 1)));
                    }
                    return unit222222;
                }
            };
            composerImpl3.updateRememberedValue(function1722222);
            rememberedValue8 = function1722222;
            Modifier semantics22222 = SemanticsModifierKt.semantics(companion, true, (Function1) rememberedValue8);
            NeverEqualPolicy neverEqualPolicy922222 = neverEqualPolicy7;
            if (z2) {
            }
            float f22222 = TextFieldCursorKt.DefaultCursorThickness;
            if (z9) {
            }
            changedInstance6 = composerImpl3.changedInstance(textFieldSelectionManager6);
            Object rememberedValue2022222 = composerImpl.rememberedValue();
            if (changedInstance6) {
            }
            i24 = 0;
            CoreTextFieldKt$CoreTextField$3$1 coreTextFieldKt$CoreTextField$3$122222 = new CoreTextFieldKt$CoreTextField$3$1(textFieldSelectionManager6, i24);
            composerImpl3.updateRememberedValue(coreTextFieldKt$CoreTextField$3$122222);
            obj4 = coreTextFieldKt$CoreTextField$3$122222;
            AnchoredGroupPath.DisposableEffect(textFieldSelectionManager6, (Function1) obj4, composerImpl3);
            TextInputService textInputService922222 = textInputService5;
            int i3822222 = (composerImpl3.changedInstance(legacyTextFieldState5) ? 1 : 0) | (composerImpl3.changedInstance(textInputService922222) ? 1 : 0) | (i21 != 4 ? 1 : i24);
            i25 = i23;
            i26 = i3822222 | (((i25 > 32 || !composerImpl3.changed(imeOptions)) && (i15 & 48) != 32) ? i24 : 1);
            rememberedValue9 = composerImpl.rememberedValue();
            if (i26 == 0) {
            }
            i27 = i25;
            imeOptions2 = imeOptions;
            i28 = i24;
            Animatable$runAnimation$2.AnonymousClass1 anonymousClass122222 = new Animatable$runAnimation$2.AnonymousClass1(legacyTextFieldState5, textInputService922222, textFieldValue, imeOptions, 3);
            composerImpl3.updateRememberedValue(anonymousClass122222);
            rememberedValue9 = anonymousClass122222;
            AnchoredGroupPath.DisposableEffect(imeOptions2, (Function1) rememberedValue9, composerImpl3);
            if (i != 1) {
            }
            final int i3922222 = imeOptions2.imeAction;
            final LegacyTextFieldState$onValueChange$1 legacyTextFieldState$onValueChange$1222222 = legacyTextFieldState5.onValueChange;
            final LegacyTextFieldState legacyTextFieldState922222 = legacyTextFieldState5;
            final TextFieldSelectionManager textFieldSelectionManager1122222 = textFieldSelectionManager6;
            final TextFieldSelectionManager textFieldSelectionManager1222222 = textFieldSelectionManager6;
            final UndoManager undoManager422222 = undoManager2;
            Modifier composed22222 = Actual_jvmKt.composed(companion, new Function3() { // from class: androidx.compose.foundation.text.TextFieldKeyInputKt$textFieldKeyInput$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj13, Object obj14, Object obj15) {
                    ComposerImpl composerImpl4 = (ComposerImpl) obj14;
                    ((Number) obj15).intValue();
                    composerImpl4.startReplaceGroup(851809892);
                    Object rememberedValue21 = composerImpl4.rememberedValue();
                    NeverEqualPolicy neverEqualPolicy10 = Composer$Companion.Empty;
                    if (rememberedValue21 == neverEqualPolicy10) {
                        rememberedValue21 = new TextPreparedSelectionState();
                        composerImpl4.updateRememberedValue(rememberedValue21);
                    }
                    TextPreparedSelectionState textPreparedSelectionState = (TextPreparedSelectionState) rememberedValue21;
                    Object rememberedValue22 = composerImpl4.rememberedValue();
                    if (rememberedValue22 == neverEqualPolicy10) {
                        rememberedValue22 = new DeadKeyCombiner();
                        composerImpl4.updateRememberedValue(rememberedValue22);
                    }
                    LegacyTextFieldState legacyTextFieldState1022222 = LegacyTextFieldState.this;
                    TextFieldSelectionManager textFieldSelectionManager13 = textFieldSelectionManager1122222;
                    TextFieldValue textFieldValue3 = textFieldValue;
                    FabPlacement fabPlacement9 = fabPlacement6;
                    UndoManager undoManager5 = undoManager422222;
                    TextFieldKeyInput textFieldKeyInput = new TextFieldKeyInput(legacyTextFieldState1022222, textFieldSelectionManager13, textFieldValue3, z1122, r5, textPreparedSelectionState, fabPlacement9, undoManager5, (DeadKeyCombiner) rememberedValue22, legacyTextFieldState$onValueChange$1222222, i3922222);
                    Modifier.Companion companion422222 = Modifier.Companion.$$INSTANCE;
                    boolean changedInstance10 = composerImpl4.changedInstance(textFieldKeyInput);
                    Object rememberedValue23 = composerImpl4.rememberedValue();
                    if (changedInstance10 || rememberedValue23 == neverEqualPolicy10) {
                        rememberedValue23 = new DSPHomeViewKt$GainCard$1$2$1(1, textFieldKeyInput, TextFieldKeyInput.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0, 1);
                        composerImpl4.updateRememberedValue(rememberedValue23);
                    }
                    Modifier onKeyEvent = KeyEventType.onKeyEvent(companion422222, (Function1) ((FunctionReferenceImpl) rememberedValue23));
                    composerImpl4.end(false);
                    return onKeyEvent;
                }
            });
            boolean booleanValue22222 = ((Boolean) mutableState2.getValue()).booleanValue();
            AndroidLegacyPlatformTextInputServiceAdapter androidLegacyPlatformTextInputServiceAdapter422222 = androidLegacyPlatformTextInputServiceAdapter;
            i29 = (composerImpl3.changedInstance(legacyTextFieldState5) ? 1 : 0) | (((i27 > 32 || !composerImpl3.changed(imeOptions2)) && (i15 & 48) != 32) ? i28 : 1) | (composerImpl3.changedInstance(androidLegacyPlatformTextInputServiceAdapter422222) ? 1 : 0);
            rememberedValue10 = composerImpl.rememberedValue();
            if (i29 == 0) {
            }
            AndroidDialog_androidKt$Dialog$2$1 androidDialog_androidKt$Dialog$2$122222 = new AndroidDialog_androidKt$Dialog$2$1(legacyTextFieldState5, focusRequester3, imeOptions, androidLegacyPlatformTextInputServiceAdapter422222, 2);
            composerImpl3.updateRememberedValue(androidDialog_androidKt$Dialog$2$122222);
            rememberedValue10 = androidDialog_androidKt$Dialog$2$122222;
            Modifier then222222 = KeyEventType.onPreviewKeyEvent(KeyEventType.onPreviewKeyEvent(HandwritingGesture_androidKt.legacyTextInputAdapter(modifier, androidLegacyPlatformTextInputServiceAdapter422222, legacyTextFieldState5, textFieldSelectionManager1222222).then(StylusHandwritingKt.stylusHandwriting((Function0) rememberedValue10, booleanValue22222)).then(modifier2), new ScaffoldKt$Scaffold$1$1(focusOwner2, 21, legacyTextFieldState5)), new ScaffoldKt$Scaffold$1$1(legacyTextFieldState5, 20, textFieldSelectionManager1222222)).then(composed22222);
            final TextFieldScrollerPosition textFieldScrollerPosition322222 = textFieldScrollerPosition;
            Modifier onGloballyPositioned222222 = LayoutIdKt.onGloballyPositioned(Actual_jvmKt.composed(then222222, new Function3() { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj13, Object obj14, Object obj15) {
                    ComposerImpl composerImpl4 = (ComposerImpl) obj14;
                    ((Number) obj15).intValue();
                    composerImpl4.startReplaceGroup(805428266);
                    boolean z12 = composerImpl4.consume(CompositionLocalsKt.LocalLayoutDirection) == LayoutDirection.Rtl;
                    final TextFieldScrollerPosition textFieldScrollerPosition4 = TextFieldScrollerPosition.this;
                    boolean z13 = ((Orientation) textFieldScrollerPosition4.orientation$delegate.getValue()) == Orientation.Vertical || !z12;
                    boolean changed4 = composerImpl4.changed(textFieldScrollerPosition4);
                    Object rememberedValue21 = composerImpl4.rememberedValue();
                    Object obj16 = Composer$Companion.Empty;
                    if (changed4 || rememberedValue21 == obj16) {
                        rememberedValue21 = new Recomposer$effectJob$1$1(17, textFieldScrollerPosition4);
                        composerImpl4.updateRememberedValue(rememberedValue21);
                    }
                    MutableState rememberUpdatedState2 = AnchoredGroupPath.rememberUpdatedState((Function1) rememberedValue21, composerImpl4);
                    Object rememberedValue22 = composerImpl4.rememberedValue();
                    if (rememberedValue22 == obj16) {
                        Object defaultScrollableState = new DefaultScrollableState(new DraggableKt$rememberDraggableState$1$1(rememberUpdatedState2, 1));
                        composerImpl4.updateRememberedValue(defaultScrollableState);
                        rememberedValue22 = defaultScrollableState;
                    }
                    final ScrollableState scrollableState = (ScrollableState) rememberedValue22;
                    boolean changed5 = composerImpl4.changed(scrollableState) | composerImpl4.changed(textFieldScrollerPosition4);
                    Object rememberedValue23 = composerImpl4.rememberedValue();
                    if (changed5 || rememberedValue23 == obj16) {
                        rememberedValue23 = new ScrollableState(textFieldScrollerPosition4) { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1
                            public final DerivedSnapshotState canScrollBackward$delegate;
                            public final DerivedSnapshotState canScrollForward$delegate;

                            {
                                final int i40 = 0;
                                this.canScrollForward$delegate = AnchoredGroupPath.derivedStateOf(new Function0() { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$canScrollForward$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        switch (i40) {
                                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                TextFieldScrollerPosition textFieldScrollerPosition5 = textFieldScrollerPosition4;
                                                return Boolean.valueOf(textFieldScrollerPosition5.offset$delegate.getFloatValue() < textFieldScrollerPosition5.maximum$delegate.getFloatValue());
                                            default:
                                                return Boolean.valueOf(textFieldScrollerPosition4.offset$delegate.getFloatValue() > 0.0f);
                                        }
                                    }
                                });
                                final int i41 = 1;
                                this.canScrollBackward$delegate = AnchoredGroupPath.derivedStateOf(new Function0() { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$canScrollForward$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        switch (i41) {
                                            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                                                TextFieldScrollerPosition textFieldScrollerPosition5 = textFieldScrollerPosition4;
                                                return Boolean.valueOf(textFieldScrollerPosition5.offset$delegate.getFloatValue() < textFieldScrollerPosition5.maximum$delegate.getFloatValue());
                                            default:
                                                return Boolean.valueOf(textFieldScrollerPosition4.offset$delegate.getFloatValue() > 0.0f);
                                        }
                                    }
                                });
                            }

                            @Override // androidx.compose.foundation.gestures.ScrollableState
                            public final float dispatchRawDelta(float f222222) {
                                return ScrollableState.this.dispatchRawDelta(f222222);
                            }

                            @Override // androidx.compose.foundation.gestures.ScrollableState
                            public final boolean getCanScrollBackward() {
                                return ((Boolean) this.canScrollBackward$delegate.getValue()).booleanValue();
                            }

                            @Override // androidx.compose.foundation.gestures.ScrollableState
                            public final boolean getCanScrollForward() {
                                return ((Boolean) this.canScrollForward$delegate.getValue()).booleanValue();
                            }

                            @Override // androidx.compose.foundation.gestures.ScrollableState
                            public final boolean isScrollInProgress() {
                                return ScrollableState.this.isScrollInProgress();
                            }

                            @Override // androidx.compose.foundation.gestures.ScrollableState
                            public final Object scroll(MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
                                return ScrollableState.this.scroll(mutatePriority, function2, continuation);
                            }
                        };
                        composerImpl4.updateRememberedValue(rememberedValue23);
                    }
                    Modifier scrollable = ScrollableKt.scrollable(Modifier.Companion.$$INSTANCE, (TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1) rememberedValue23, (Orientation) textFieldScrollerPosition4.orientation$delegate.getValue(), null, z2 && textFieldScrollerPosition4.maximum$delegate.getFloatValue() != 0.0f, z13, null, mutableInteractionSourceImpl, null);
                    composerImpl4.end(false);
                    return scrollable;
                }
            }).then(modifier3).then(semantics22222), new LegacyTextFieldState$onValueChange$1(legacyTextFieldState5, 1));
            if (z2) {
            }
            if (i28 != 0) {
            }
            final LegacyTextFieldState legacyTextFieldState1022222 = legacyTextFieldState5;
            final Modifier companion422222 = companion2;
            final BringIntoViewRequesterImpl bringIntoViewRequesterImpl422222 = bringIntoViewRequesterImpl;
            final boolean r1522222 = i28;
            CoreTextFieldRootBox(onGloballyPositioned222222, textFieldSelectionManager1222222, ThreadMap_jvmKt.rememberComposableLambda(-374338080, new Function2() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj13, Object obj14) {
                    ComposerImpl composerImpl4 = (ComposerImpl) obj13;
                    if ((((Number) obj14).intValue() & 3) == 2 && composerImpl4.getSkipping()) {
                        composerImpl4.skipToGroupEnd();
                    } else {
                        final LegacyTextFieldState legacyTextFieldState11 = legacyTextFieldState1022222;
                        final TextFieldValue textFieldValue3 = textFieldValue;
                        final TextFieldSelectionManager textFieldSelectionManager13 = textFieldSelectionManager1222222;
                        final FabPlacement fabPlacement9 = fabPlacement6;
                        final Density density4 = density2;
                        final TextStyle textStyle2 = textStyle;
                        final int i40 = i2;
                        final int i41 = i;
                        final TextFieldScrollerPosition textFieldScrollerPosition4 = textFieldScrollerPosition322222;
                        final ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0 viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda02 = viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0;
                        final Modifier modifier4 = companion422222;
                        final Modifier modifier5 = drawBehind22222;
                        final Modifier modifier6 = onGloballyPositioned32222;
                        final Modifier modifier7 = companion;
                        final BringIntoViewRequesterImpl bringIntoViewRequesterImpl5 = bringIntoViewRequesterImpl422222;
                        final boolean z12 = r1522222;
                        final boolean z13 = z3;
                        final Function1 function18 = function12;
                        Function3.this.invoke(ThreadMap_jvmKt.rememberComposableLambda(2032502107, new Function2() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$5.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj15, Object obj16) {
                                Modifier verticalScrollLayoutModifier;
                                ComposerImpl composerImpl5 = (ComposerImpl) obj15;
                                if ((((Number) obj16).intValue() & 3) == 2 && composerImpl5.getSkipping()) {
                                    composerImpl5.skipToGroupEnd();
                                } else {
                                    Modifier.Companion companion5 = Modifier.Companion.$$INSTANCE;
                                    final LegacyTextFieldState legacyTextFieldState12 = LegacyTextFieldState.this;
                                    Modifier m99heightInVpY3zN4$default = SizeKt.m99heightInVpY3zN4$default(companion5, ((Dp) legacyTextFieldState12.minHeightForSingleLineField$delegate.getValue()).value, 0.0f, 2);
                                    final int i42 = i40;
                                    final int i43 = i41;
                                    final TextStyle textStyle3 = textStyle2;
                                    Modifier composed222222 = Actual_jvmKt.composed(m99heightInVpY3zN4$default, new Function3() { // from class: androidx.compose.foundation.text.HeightInLinesModifierKt$heightInLines$2
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(3);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object invoke(Object obj17, Object obj18, Object obj19) {
                                            ComposerImpl composerImpl6 = (ComposerImpl) obj18;
                                            ((Number) obj19).intValue();
                                            composerImpl6.startReplaceGroup(408240218);
                                            int i44 = i42;
                                            int i45 = i43;
                                            BasicTextKt.validateMinMaxLines(i44, i45);
                                            Modifier.Companion companion6 = Modifier.Companion.$$INSTANCE;
                                            if (i44 == 1 && i45 == Integer.MAX_VALUE) {
                                                composerImpl6.end(false);
                                                return companion6;
                                            }
                                            Density density5 = (Density) composerImpl6.consume(CompositionLocalsKt.LocalDensity);
                                            FontFamily.Resolver resolver3 = (FontFamily.Resolver) composerImpl6.consume(CompositionLocalsKt.LocalFontFamilyResolver);
                                            LayoutDirection layoutDirection = (LayoutDirection) composerImpl6.consume(CompositionLocalsKt.LocalLayoutDirection);
                                            TextStyle textStyle4 = textStyle3;
                                            boolean changed4 = composerImpl6.changed(textStyle4) | composerImpl6.changed(layoutDirection);
                                            Object rememberedValue21 = composerImpl6.rememberedValue();
                                            NeverEqualPolicy neverEqualPolicy10 = Composer$Companion.Empty;
                                            if (changed4 || rememberedValue21 == neverEqualPolicy10) {
                                                rememberedValue21 = TsUtil.resolveDefaults(textStyle4, layoutDirection);
                                                composerImpl6.updateRememberedValue(rememberedValue21);
                                            }
                                            TextStyle textStyle5 = (TextStyle) rememberedValue21;
                                            boolean changed5 = composerImpl6.changed(resolver3) | composerImpl6.changed(textStyle5);
                                            Object rememberedValue22 = composerImpl6.rememberedValue();
                                            if (changed5 || rememberedValue22 == neverEqualPolicy10) {
                                                SpanStyle spanStyle = textStyle5.spanStyle;
                                                FontFamily fontFamily = spanStyle.fontFamily;
                                                FontWeight fontWeight = spanStyle.fontWeight;
                                                if (fontWeight == null) {
                                                    fontWeight = FontWeight.Normal;
                                                }
                                                FontStyle fontStyle = spanStyle.fontStyle;
                                                int i46 = fontStyle != null ? fontStyle.value : 0;
                                                FontSynthesis fontSynthesis = spanStyle.fontSynthesis;
                                                rememberedValue22 = ((FontFamilyResolverImpl) resolver3).m537resolveDPcqOEQ(fontFamily, fontWeight, i46, fontSynthesis != null ? fontSynthesis.value : 1);
                                                composerImpl6.updateRememberedValue(rememberedValue22);
                                            }
                                            State state = (State) rememberedValue22;
                                            boolean changed6 = composerImpl6.changed(state.getValue()) | composerImpl6.changed(density5) | composerImpl6.changed(resolver3) | composerImpl6.changed(textStyle4) | composerImpl6.changed(layoutDirection);
                                            Object rememberedValue23 = composerImpl6.rememberedValue();
                                            if (changed6 || rememberedValue23 == neverEqualPolicy10) {
                                                rememberedValue23 = Integer.valueOf((int) (TextFieldDelegateKt.computeSizeForDefaultText(textStyle5, density5, resolver3, TextFieldDelegateKt.EmptyTextReplacement, 1) & 4294967295L));
                                                composerImpl6.updateRememberedValue(rememberedValue23);
                                            }
                                            int intValue = ((Number) rememberedValue23).intValue();
                                            boolean changed7 = composerImpl6.changed(textStyle4) | composerImpl6.changed(density5) | composerImpl6.changed(resolver3) | composerImpl6.changed(layoutDirection) | composerImpl6.changed(state.getValue());
                                            Object rememberedValue24 = composerImpl6.rememberedValue();
                                            if (changed7 || rememberedValue24 == neverEqualPolicy10) {
                                                StringBuilder sb = new StringBuilder();
                                                String str = TextFieldDelegateKt.EmptyTextReplacement;
                                                sb.append(str);
                                                sb.append('\n');
                                                sb.append(str);
                                                rememberedValue24 = Integer.valueOf((int) (TextFieldDelegateKt.computeSizeForDefaultText(textStyle5, density5, resolver3, sb.toString(), 2) & 4294967295L));
                                                composerImpl6.updateRememberedValue(rememberedValue24);
                                            }
                                            int intValue2 = ((Number) rememberedValue24).intValue() - intValue;
                                            Integer valueOf = i44 == 1 ? null : Integer.valueOf(((i44 - 1) * intValue2) + intValue);
                                            Integer valueOf2 = i45 != Integer.MAX_VALUE ? Integer.valueOf(((i45 - 1) * intValue2) + intValue) : null;
                                            Modifier m98heightInVpY3zN4 = SizeKt.m98heightInVpY3zN4(companion6, valueOf != null ? density5.mo56toDpu2uoSUM(valueOf.intValue()) : Float.NaN, valueOf2 != null ? density5.mo56toDpu2uoSUM(valueOf2.intValue()) : Float.NaN);
                                            composerImpl6.end(false);
                                            return m98heightInVpY3zN4;
                                        }
                                    });
                                    boolean changedInstance10 = composerImpl5.changedInstance(legacyTextFieldState12);
                                    Object rememberedValue21 = composerImpl5.rememberedValue();
                                    if (changedInstance10 || rememberedValue21 == Composer$Companion.Empty) {
                                        rememberedValue21 = new Pending$keyMap$2(10, legacyTextFieldState12);
                                        composerImpl5.updateRememberedValue(rememberedValue21);
                                    }
                                    Function0 function0 = (Function0) rememberedValue21;
                                    TextFieldScrollerPosition textFieldScrollerPosition5 = textFieldScrollerPosition4;
                                    Orientation orientation2 = (Orientation) textFieldScrollerPosition5.orientation$delegate.getValue();
                                    final TextFieldValue textFieldValue4 = textFieldValue3;
                                    int i44 = TextRange.$r8$clinit;
                                    long j6 = textFieldValue4.selection;
                                    int i45 = (int) (j6 >> 32);
                                    long j7 = textFieldScrollerPosition5.previousSelection;
                                    if (i45 == ((int) (j7 >> 32)) && (i45 = (int) (j6 & 4294967295L)) == ((int) (4294967295L & j7))) {
                                        i45 = TextRange.m524getMinimpl(j6);
                                    }
                                    textFieldScrollerPosition5.previousSelection = j6;
                                    TransformedText filterWithValidation2 = BasicTextKt.filterWithValidation(viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda02, textFieldValue4.annotatedString);
                                    int ordinal = orientation2.ordinal();
                                    if (ordinal == 0) {
                                        verticalScrollLayoutModifier = new VerticalScrollLayoutModifier(textFieldScrollerPosition5, i45, filterWithValidation2, function0);
                                    } else {
                                        if (ordinal != 1) {
                                            throw new HttpException();
                                        }
                                        verticalScrollLayoutModifier = new HorizontalScrollLayoutModifier(textFieldScrollerPosition5, i45, filterWithValidation2, function0);
                                    }
                                    Modifier bringIntoViewRequester = ScrollIntoView.bringIntoViewRequester(Actual_jvmKt.composed(ClipKt.clipToBounds(composed222222).then(verticalScrollLayoutModifier).then(modifier4).then(modifier5), new TextFieldSizeKt$textFieldMinSize$1(0, textStyle3)).then(modifier6).then(modifier7), bringIntoViewRequesterImpl5);
                                    final FabPlacement fabPlacement10 = fabPlacement9;
                                    final TextFieldSelectionManager textFieldSelectionManager14 = textFieldSelectionManager13;
                                    final Density density5 = density4;
                                    final int i46 = i41;
                                    final boolean z14 = z12;
                                    final boolean z15 = z13;
                                    final Function1 function19 = function18;
                                    SimpleLayoutKt.SimpleLayout(bringIntoViewRequester, ThreadMap_jvmKt.rememberComposableLambda(-363167407, new Function2() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.5.1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX WARN: Code restructure failed: missing block: B:22:0x0095, code lost:
                                        
                                            if (r2 != false) goto L26;
                                         */
                                        @Override // kotlin.jvm.functions.Function2
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                        */
                                        public final Object invoke(Object obj17, Object obj18) {
                                            ComposerImpl composerImpl6 = (ComposerImpl) obj17;
                                            if ((((Number) obj18).intValue() & 3) == 2 && composerImpl6.getSkipping()) {
                                                composerImpl6.skipToGroupEnd();
                                            } else {
                                                final TextFieldValue textFieldValue5 = textFieldValue4;
                                                final FabPlacement fabPlacement11 = fabPlacement10;
                                                final LegacyTextFieldState legacyTextFieldState13 = legacyTextFieldState12;
                                                final Density density6 = density5;
                                                final int i47 = i46;
                                                final Function1 function110 = function19;
                                                MeasurePolicy measurePolicy = new MeasurePolicy() { // from class: androidx.compose.foundation.text.CoreTextFieldKt.CoreTextField.5.1.1.2
                                                    @Override // androidx.compose.ui.layout.MeasurePolicy
                                                    public final int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i48) {
                                                        LegacyTextFieldState legacyTextFieldState14 = LegacyTextFieldState.this;
                                                        legacyTextFieldState14.textDelegate.layoutIntrinsics(intrinsicMeasureScope.getLayoutDirection());
                                                        Request.Builder builder2 = legacyTextFieldState14.textDelegate.paragraphIntrinsics;
                                                        if (builder2 != null) {
                                                            return BasicTextKt.ceilToIntPx(builder2.getMaxIntrinsicWidth());
                                                        }
                                                        throw new IllegalStateException("layoutIntrinsics must be called first");
                                                    }

                                                    /* JADX WARN: Removed duplicated region for block: B:40:0x01f1  */
                                                    /* JADX WARN: Removed duplicated region for block: B:46:0x0221  */
                                                    /* JADX WARN: Removed duplicated region for block: B:50:0x022d  */
                                                    /* JADX WARN: Removed duplicated region for block: B:52:0x0218  */
                                                    /* JADX WARN: Removed duplicated region for block: B:68:0x0140  */
                                                    /* JADX WARN: Removed duplicated region for block: B:75:0x0156  */
                                                    /* JADX WARN: Removed duplicated region for block: B:87:0x0272  */
                                                    @Override // androidx.compose.ui.layout.MeasurePolicy
                                                    /* renamed from: measure-3p2s80s */
                                                    /*
                                                        Code decompiled incorrectly, please refer to instructions dump.
                                                    */
                                                    public final MeasureResult mo12measure3p2s80s(MeasureScope measureScope, List list, long j8) {
                                                        boolean z16;
                                                        TextLayoutResultProxy textLayoutResultProxy;
                                                        TextLayoutResult textLayoutResult;
                                                        LegacyTextFieldState legacyTextFieldState14;
                                                        int m567getMinWidthimpl;
                                                        int m565getMaxWidthimpl;
                                                        Request.Builder builder2;
                                                        TextLayoutResult textLayoutResult2;
                                                        AnonymousClass2 anonymousClass2;
                                                        LegacyTextFieldState legacyTextFieldState15;
                                                        LegacyTextFieldState legacyTextFieldState16 = LegacyTextFieldState.this;
                                                        Snapshot currentThreadSnapshot = SnapshotIdSetKt.getCurrentThreadSnapshot();
                                                        Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
                                                        Snapshot makeCurrentNonObservable = SnapshotIdSetKt.makeCurrentNonObservable(currentThreadSnapshot);
                                                        try {
                                                            TextLayoutResultProxy layoutResult = legacyTextFieldState16.getLayoutResult();
                                                            TextLayoutResult textLayoutResult3 = layoutResult != null ? layoutResult.value : null;
                                                            TextDelegate textDelegate2 = legacyTextFieldState16.textDelegate;
                                                            LayoutDirection layoutDirection = measureScope.getLayoutDirection();
                                                            int i48 = textDelegate2.overflow;
                                                            boolean z17 = textDelegate2.softWrap;
                                                            int i49 = textDelegate2.maxLines;
                                                            if (textLayoutResult3 != null) {
                                                                MultiParagraph multiParagraph = textLayoutResult3.multiParagraph;
                                                                if (!multiParagraph.intrinsics.getHasStaleResolvedFonts()) {
                                                                    TextLayoutInput textLayoutInput = textLayoutResult3.layoutInput;
                                                                    if (Intrinsics.areEqual(textLayoutInput.text, textDelegate2.text) && textLayoutInput.style.hasSameLayoutAffectingAttributes(textDelegate2.style) && Intrinsics.areEqual(textLayoutInput.placeholders, textDelegate2.placeholders) && textLayoutInput.maxLines == i49 && textLayoutInput.softWrap == z17 && WindowCompat.m608equalsimpl0$1(textLayoutInput.overflow, i48) && Intrinsics.areEqual(textLayoutInput.density, textDelegate2.density) && textLayoutInput.layoutDirection == layoutDirection && Intrinsics.areEqual(textLayoutInput.fontFamilyResolver, textDelegate2.fontFamilyResolver)) {
                                                                        int m567getMinWidthimpl2 = Constraints.m567getMinWidthimpl(j8);
                                                                        z16 = z17;
                                                                        long j9 = textLayoutInput.constraints;
                                                                        if (m567getMinWidthimpl2 == Constraints.m567getMinWidthimpl(j9) && ((!z16 && !WindowCompat.m608equalsimpl0$1(i48, 2)) || (Constraints.m565getMaxWidthimpl(j8) == Constraints.m565getMaxWidthimpl(j9) && Constraints.m564getMaxHeightimpl(j8) == Constraints.m564getMaxHeightimpl(j9)))) {
                                                                            legacyTextFieldState14 = legacyTextFieldState16;
                                                                            textLayoutResult = textLayoutResult3;
                                                                            textLayoutResultProxy = layoutResult;
                                                                            textLayoutResult2 = new TextLayoutResult(new TextLayoutInput(textLayoutInput.text, textDelegate2.style, textLayoutInput.placeholders, textLayoutInput.maxLines, textLayoutInput.softWrap, textLayoutInput.overflow, textLayoutInput.density, textLayoutInput.layoutDirection, textLayoutInput.fontFamilyResolver, j8), multiParagraph, MathKt.m715constrain4WqzIAM(j8, IntSizeKt.IntSize(BasicTextKt.ceilToIntPx(multiParagraph.width), BasicTextKt.ceilToIntPx(multiParagraph.height))));
                                                                            long j1022222 = textLayoutResult2.size;
                                                                            Integer valueOf32222 = Integer.valueOf((int) (j1022222 >> 32));
                                                                            Integer valueOf222222 = Integer.valueOf((int) (j1022222 & 4294967295L));
                                                                            int intValue32222 = valueOf32222.intValue();
                                                                            int intValue222222 = valueOf222222.intValue();
                                                                            if (Intrinsics.areEqual(textLayoutResult, textLayoutResult2)) {
                                                                                TextLayoutResultProxy textLayoutResultProxy2 = textLayoutResultProxy;
                                                                                TextLayoutResultProxy textLayoutResultProxy3 = new TextLayoutResultProxy(textLayoutResultProxy2 != null ? textLayoutResultProxy2.decorationBoxCoordinates : null, textLayoutResult2);
                                                                                legacyTextFieldState15 = legacyTextFieldState14;
                                                                                legacyTextFieldState15.layoutResultState.setValue(textLayoutResultProxy3);
                                                                                legacyTextFieldState15.isLayoutResultStale = false;
                                                                                anonymousClass2 = this;
                                                                                function110.invoke(textLayoutResult2);
                                                                                BasicTextKt.notifyFocusedRect(legacyTextFieldState15, textFieldValue5, fabPlacement11);
                                                                            } else {
                                                                                anonymousClass2 = this;
                                                                                legacyTextFieldState15 = legacyTextFieldState14;
                                                                            }
                                                                            legacyTextFieldState15.minHeightForSingleLineField$delegate.setValue(new Dp(density6.mo56toDpu2uoSUM(i47 != 1 ? BasicTextKt.ceilToIntPx(textLayoutResult2.multiParagraph.getLineBottom(0)) : 0)));
                                                                            return measureScope.layout$1(intValue32222, intValue222222, MapsKt__MapsKt.mapOf(new Pair(AlignmentLineKt.FirstBaseline, Integer.valueOf(Math.round(textLayoutResult2.firstBaseline))), new Pair(AlignmentLineKt.LastBaseline, Integer.valueOf(Math.round(textLayoutResult2.lastBaseline)))), TextFieldKeyInput$process$2$3.INSTANCE$3);
                                                                        }
                                                                        textLayoutResultProxy = layoutResult;
                                                                        textLayoutResult = textLayoutResult3;
                                                                        legacyTextFieldState14 = legacyTextFieldState16;
                                                                        textDelegate2.layoutIntrinsics(layoutDirection);
                                                                        m567getMinWidthimpl = Constraints.m567getMinWidthimpl(j8);
                                                                        m565getMaxWidthimpl = ((!z16 || WindowCompat.m608equalsimpl0$1(i48, 2)) && Constraints.m561getHasBoundedWidthimpl(j8)) ? Constraints.m565getMaxWidthimpl(j8) : Integer.MAX_VALUE;
                                                                        int i50 = (z16 && WindowCompat.m608equalsimpl0$1(i48, 2)) ? 1 : i49;
                                                                        if (m567getMinWidthimpl != m565getMaxWidthimpl) {
                                                                            Request.Builder builder3 = textDelegate2.paragraphIntrinsics;
                                                                            if (builder3 == null) {
                                                                                throw new IllegalStateException("layoutIntrinsics must be called first");
                                                                            }
                                                                            m565getMaxWidthimpl = Collections.coerceIn(BasicTextKt.ceilToIntPx(builder3.getMaxIntrinsicWidth()), m567getMinWidthimpl, m565getMaxWidthimpl);
                                                                        }
                                                                        builder2 = textDelegate2.paragraphIntrinsics;
                                                                        if (builder2 != null) {
                                                                            throw new IllegalStateException("layoutIntrinsics must be called first");
                                                                        }
                                                                        int m564getMaxHeightimpl = Constraints.m564getMaxHeightimpl(j8);
                                                                        int min2 = Math.min(0, 262142);
                                                                        int min3 = m565getMaxWidthimpl == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(m565getMaxWidthimpl, 262142);
                                                                        int access$maxAllowedForSize = MathKt.access$maxAllowedForSize(min3 == Integer.MAX_VALUE ? min2 : min3);
                                                                        MultiParagraph multiParagraph2 = new MultiParagraph(builder2, MathKt.Constraints(min2, min3, Math.min(access$maxAllowedForSize, 0), m564getMaxHeightimpl != Integer.MAX_VALUE ? Math.min(access$maxAllowedForSize, m564getMaxHeightimpl) : Integer.MAX_VALUE), i50, WindowCompat.m608equalsimpl0$1(i48, 2));
                                                                        textLayoutResult2 = new TextLayoutResult(new TextLayoutInput(textDelegate2.text, textDelegate2.style, textDelegate2.placeholders, textDelegate2.maxLines, textDelegate2.softWrap, textDelegate2.overflow, textDelegate2.density, layoutDirection, textDelegate2.fontFamilyResolver, j8), multiParagraph2, MathKt.m715constrain4WqzIAM(j8, IntSizeKt.IntSize(BasicTextKt.ceilToIntPx(multiParagraph2.width), BasicTextKt.ceilToIntPx(multiParagraph2.height))));
                                                                        long j10222222 = textLayoutResult2.size;
                                                                        Integer valueOf322222 = Integer.valueOf((int) (j10222222 >> 32));
                                                                        Integer valueOf2222222 = Integer.valueOf((int) (j10222222 & 4294967295L));
                                                                        int intValue322222 = valueOf322222.intValue();
                                                                        int intValue2222222 = valueOf2222222.intValue();
                                                                        if (Intrinsics.areEqual(textLayoutResult, textLayoutResult2)) {
                                                                        }
                                                                        legacyTextFieldState15.minHeightForSingleLineField$delegate.setValue(new Dp(density6.mo56toDpu2uoSUM(i47 != 1 ? BasicTextKt.ceilToIntPx(textLayoutResult2.multiParagraph.getLineBottom(0)) : 0)));
                                                                        return measureScope.layout$1(intValue322222, intValue2222222, MapsKt__MapsKt.mapOf(new Pair(AlignmentLineKt.FirstBaseline, Integer.valueOf(Math.round(textLayoutResult2.firstBaseline))), new Pair(AlignmentLineKt.LastBaseline, Integer.valueOf(Math.round(textLayoutResult2.lastBaseline)))), TextFieldKeyInput$process$2$3.INSTANCE$3);
                                                                    }
                                                                }
                                                            }
                                                            z16 = z17;
                                                            textLayoutResultProxy = layoutResult;
                                                            textLayoutResult = textLayoutResult3;
                                                            legacyTextFieldState14 = legacyTextFieldState16;
                                                            textDelegate2.layoutIntrinsics(layoutDirection);
                                                            m567getMinWidthimpl = Constraints.m567getMinWidthimpl(j8);
                                                            if (z16) {
                                                            }
                                                            if (z16) {
                                                            }
                                                            if (m567getMinWidthimpl != m565getMaxWidthimpl) {
                                                            }
                                                            builder2 = textDelegate2.paragraphIntrinsics;
                                                            if (builder2 != null) {
                                                            }
                                                        } finally {
                                                            SnapshotIdSetKt.restoreNonObservable(currentThreadSnapshot, makeCurrentNonObservable, readObserver);
                                                        }
                                                    }
                                                };
                                                Modifier.Companion companion6 = Modifier.Companion.$$INSTANCE;
                                                int i48 = composerImpl6.compoundKeyHash;
                                                PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl6.currentCompositionLocalScope();
                                                Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl6, companion6);
                                                ComposeUiNode.Companion.getClass();
                                                LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                                                composerImpl6.startReusableNode();
                                                if (composerImpl6.inserting) {
                                                    composerImpl6.createNode(layoutNode$Companion$Constructor$1);
                                                } else {
                                                    composerImpl6.useNode();
                                                }
                                                AnchoredGroupPath.m237setimpl(composerImpl6, measurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                                                AnchoredGroupPath.m237setimpl(composerImpl6, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                                                ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                                                if (composerImpl6.inserting || !Intrinsics.areEqual(composerImpl6.rememberedValue(), Integer.valueOf(i48))) {
                                                    Scale$$ExternalSyntheticOutline0.m(i48, composerImpl6, i48, composeUiNode$Companion$SetModifier$1);
                                                }
                                                AnchoredGroupPath.m237setimpl(composerImpl6, materializeModifier, ComposeUiNode.Companion.SetModifier);
                                                boolean z16 = true;
                                                composerImpl6.end(true);
                                                HandleState handleState = legacyTextFieldState13.getHandleState();
                                                HandleState handleState2 = HandleState.None;
                                                boolean z17 = z14;
                                                if (handleState != handleState2 && legacyTextFieldState13.getLayoutCoordinates() != null) {
                                                    LayoutCoordinates layoutCoordinates = legacyTextFieldState13.getLayoutCoordinates();
                                                    Intrinsics.checkNotNull(layoutCoordinates);
                                                    if (layoutCoordinates.isAttached()) {
                                                    }
                                                }
                                                z16 = false;
                                                TextFieldSelectionManager textFieldSelectionManager15 = TextFieldSelectionManager.this;
                                                BasicTextKt.access$SelectionToolbarAndHandles(textFieldSelectionManager15, z16, composerImpl6, 0);
                                                if (legacyTextFieldState13.getHandleState() == HandleState.Cursor && !z15 && z17) {
                                                    composerImpl6.startReplaceGroup(-2032274);
                                                    BasicTextKt.TextFieldCursorHandle(textFieldSelectionManager15, composerImpl6, 0);
                                                    composerImpl6.end(false);
                                                } else {
                                                    composerImpl6.startReplaceGroup(-1955394);
                                                    composerImpl6.end(false);
                                                }
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }, composerImpl5), composerImpl5, 48);
                                }
                                return Unit.INSTANCE;
                            }
                        }, composerImpl4), composerImpl4, 6);
                    }
                    return Unit.INSTANCE;
                }
            }, composerImpl), composerImpl, 384);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new CoreTextFieldKt$CoreTextField$6(textFieldValue, function1, modifier, textStyle, viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0, function12, mutableInteractionSourceImpl, brush, z, i, i2, imeOptions, keyboardActions, z2, z3, function3, i3, i4);
        }
    }

    public static final void CoreTextFieldRootBox(Modifier modifier, TextFieldSelectionManager textFieldSelectionManager, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(-20551815);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(textFieldSelectionManager) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerImpl.changedInstance(composableLambdaImpl) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, true);
            int i3 = composerImpl.compoundKeyHash;
            PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
            Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, modifier);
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
            ContextMenuArea(textFieldSelectionManager, composableLambdaImpl, composerImpl, (i2 >> 3) & 126);
            composerImpl.end(true);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new AndroidDialog_androidKt$Dialog$3(modifier, textFieldSelectionManager, composableLambdaImpl, i, 3);
        }
    }

    public static final void TextFieldCursorHandle(TextFieldSelectionManager textFieldSelectionManager, ComposerImpl composerImpl, int i) {
        int i2;
        int i3 = 4;
        int i4 = 0;
        composerImpl.startRestartGroup(-1436003720);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(textFieldSelectionManager) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            LegacyTextFieldState legacyTextFieldState = textFieldSelectionManager.state;
            if (legacyTextFieldState != null && ((Boolean) legacyTextFieldState.showCursorHandle$delegate.getValue()).booleanValue()) {
                LegacyTextFieldState legacyTextFieldState2 = textFieldSelectionManager.state;
                AnnotatedString annotatedString = legacyTextFieldState2 != null ? legacyTextFieldState2.textDelegate.text : null;
                if (annotatedString != null && annotatedString.text.length() > 0) {
                    composerImpl.startReplaceGroup(-285446808);
                    boolean changed = composerImpl.changed(textFieldSelectionManager);
                    Object rememberedValue = composerImpl.rememberedValue();
                    Object obj = Composer$Companion.Empty;
                    if (changed || rememberedValue == obj) {
                        rememberedValue = new TextFieldSelectionManager$cursorDragObserver$1(textFieldSelectionManager, i4);
                        composerImpl.updateRememberedValue(rememberedValue);
                    }
                    TextDragObserver textDragObserver = (TextDragObserver) rememberedValue;
                    Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
                    FabPlacement fabPlacement = textFieldSelectionManager.offsetMapping;
                    long j = textFieldSelectionManager.getValue$foundation_release().selection;
                    int i5 = TextRange.$r8$clinit;
                    int i6 = (int) (j >> 32);
                    fabPlacement.originalToTransformed(i6);
                    LegacyTextFieldState legacyTextFieldState3 = textFieldSelectionManager.state;
                    TextLayoutResultProxy layoutResult = legacyTextFieldState3 != null ? legacyTextFieldState3.getLayoutResult() : null;
                    Intrinsics.checkNotNull(layoutResult);
                    TextLayoutResult textLayoutResult = layoutResult.value;
                    Rect cursorRect = textLayoutResult.getCursorRect(Collections.coerceIn(i6, 0, textLayoutResult.layoutInput.text.text.length()));
                    final long Offset = TsUtil.Offset((density.mo59toPx0680j_4(TextFieldCursorKt.DefaultCursorThickness) / 2) + cursorRect.left, cursorRect.bottom);
                    boolean changed2 = composerImpl.changed(Offset);
                    Object rememberedValue2 = composerImpl.rememberedValue();
                    if (changed2 || rememberedValue2 == obj) {
                        rememberedValue2 = new OffsetProvider() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$TextFieldCursorHandle$1$1
                            @Override // androidx.compose.foundation.text.selection.OffsetProvider
                            /* renamed from: provide-F1C5BW0, reason: not valid java name */
                            public final long mo134provideF1C5BW0() {
                                return Offset;
                            }
                        };
                        composerImpl.updateRememberedValue(rememberedValue2);
                    }
                    OffsetProvider offsetProvider = (OffsetProvider) rememberedValue2;
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    boolean changedInstance = composerImpl.changedInstance(textDragObserver) | composerImpl.changedInstance(textFieldSelectionManager);
                    Object rememberedValue3 = composerImpl.rememberedValue();
                    if (changedInstance || rememberedValue3 == obj) {
                        rememberedValue3 = new CoreTextFieldKt$TextFieldCursorHandle$2$1(textDragObserver, textFieldSelectionManager, null);
                        composerImpl.updateRememberedValue(rememberedValue3);
                    }
                    Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(companion, textDragObserver, (Function2) rememberedValue3);
                    boolean changed3 = composerImpl.changed(Offset);
                    Object rememberedValue4 = composerImpl.rememberedValue();
                    if (changed3 || rememberedValue4 == obj) {
                        rememberedValue4 = new CoreTextFieldKt$TextFieldCursorHandle$3$1(Offset, i4);
                        composerImpl.updateRememberedValue(rememberedValue4);
                    }
                    AndroidCursorHandle_androidKt.m131CursorHandleUSBMPiE(offsetProvider, SemanticsModifierKt.semantics(pointerInput, false, (Function1) rememberedValue4), 0L, composerImpl, 0);
                    composerImpl.end(false);
                }
            }
            composerImpl.startReplaceGroup(-284257090);
            composerImpl.end(false);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new BoxKt$Box$2(i, i3, textFieldSelectionManager);
        }
    }

    public static final void access$SelectionToolbarAndHandles(TextFieldSelectionManager textFieldSelectionManager, boolean z, ComposerImpl composerImpl, int i) {
        int i2;
        TextLayoutResultProxy layoutResult;
        composerImpl.startRestartGroup(626339208);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(textFieldSelectionManager) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changed(z) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else if (z) {
            composerImpl.startReplaceGroup(-1286242594);
            LegacyTextFieldState legacyTextFieldState = textFieldSelectionManager.state;
            TextLayoutResult textLayoutResult = null;
            if (legacyTextFieldState != null && (layoutResult = legacyTextFieldState.getLayoutResult()) != null) {
                TextLayoutResult textLayoutResult2 = layoutResult.value;
                LegacyTextFieldState legacyTextFieldState2 = textFieldSelectionManager.state;
                if (!(legacyTextFieldState2 != null ? legacyTextFieldState2.isLayoutResultStale : true)) {
                    textLayoutResult = textLayoutResult2;
                }
            }
            if (textLayoutResult == null) {
                composerImpl.startReplaceGroup(-1285984396);
            } else {
                composerImpl.startReplaceGroup(-1285984395);
                if (TextRange.m521getCollapsedimpl(textFieldSelectionManager.getValue$foundation_release().selection)) {
                    composerImpl.startReplaceGroup(-1679637798);
                    composerImpl.end(false);
                } else {
                    composerImpl.startReplaceGroup(-1680616096);
                    FabPlacement fabPlacement = textFieldSelectionManager.offsetMapping;
                    int i3 = (int) (textFieldSelectionManager.getValue$foundation_release().selection >> 32);
                    fabPlacement.originalToTransformed(i3);
                    FabPlacement fabPlacement2 = textFieldSelectionManager.offsetMapping;
                    int i4 = (int) (textFieldSelectionManager.getValue$foundation_release().selection & 4294967295L);
                    fabPlacement2.originalToTransformed(i4);
                    ResolvedTextDirection bidiRunDirection = textLayoutResult.getBidiRunDirection(i3);
                    ResolvedTextDirection bidiRunDirection2 = textLayoutResult.getBidiRunDirection(Math.max(i4 - 1, 0));
                    LegacyTextFieldState legacyTextFieldState3 = textFieldSelectionManager.state;
                    if (legacyTextFieldState3 == null || !((Boolean) legacyTextFieldState3.showSelectionHandleStart$delegate.getValue()).booleanValue()) {
                        composerImpl.startReplaceGroup(-1679975078);
                        composerImpl.end(false);
                    } else {
                        composerImpl.startReplaceGroup(-1680216289);
                        SimpleLayoutKt.TextFieldSelectionHandle(true, bidiRunDirection, textFieldSelectionManager, composerImpl, ((i2 << 6) & 896) | 6);
                        composerImpl.end(false);
                    }
                    LegacyTextFieldState legacyTextFieldState4 = textFieldSelectionManager.state;
                    if (legacyTextFieldState4 == null || !((Boolean) legacyTextFieldState4.showSelectionHandleEnd$delegate.getValue()).booleanValue()) {
                        composerImpl.startReplaceGroup(-1679655654);
                        composerImpl.end(false);
                    } else {
                        composerImpl.startReplaceGroup(-1679895904);
                        SimpleLayoutKt.TextFieldSelectionHandle(false, bidiRunDirection2, textFieldSelectionManager, composerImpl, ((i2 << 6) & 896) | 6);
                        composerImpl.end(false);
                    }
                    composerImpl.end(false);
                }
                LegacyTextFieldState legacyTextFieldState5 = textFieldSelectionManager.state;
                if (legacyTextFieldState5 != null) {
                    boolean areEqual = Intrinsics.areEqual(textFieldSelectionManager.oldValue.annotatedString.text, textFieldSelectionManager.getValue$foundation_release().annotatedString.text);
                    ParcelableSnapshotMutableState parcelableSnapshotMutableState = legacyTextFieldState5.showFloatingToolbar$delegate;
                    if (!areEqual) {
                        parcelableSnapshotMutableState.setValue(Boolean.FALSE);
                    }
                    if (legacyTextFieldState5.getHasFocus()) {
                        if (((Boolean) parcelableSnapshotMutableState.getValue()).booleanValue()) {
                            textFieldSelectionManager.showSelectionToolbar$foundation_release();
                        } else {
                            textFieldSelectionManager.hideSelectionToolbar$foundation_release();
                        }
                    }
                }
            }
            composerImpl.end(false);
            composerImpl.end(false);
        } else {
            composerImpl.startReplaceGroup(651305535);
            composerImpl.end(false);
            textFieldSelectionManager.hideSelectionToolbar$foundation_release();
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new BackHandlerKt$BackHandler$3(textFieldSelectionManager, z, i);
        }
    }

    public static final void access$endInputSession(LegacyTextFieldState legacyTextFieldState) {
        TextInputSession textInputSession = legacyTextFieldState.inputSession;
        if (textInputSession != null) {
            legacyTextFieldState.onValueChange.invoke(TextFieldValue.m547copy3r_uNRQ$default((TextFieldValue) legacyTextFieldState.processor.mLifecycleOwner, null, 0L, 3));
            TextInputService textInputService = textInputSession.textInputService;
            AtomicReference atomicReference = textInputService._currentInputSession;
            while (true) {
                if (atomicReference.compareAndSet(textInputSession, null)) {
                    textInputService.platformTextInputService.stopInput();
                    break;
                } else if (atomicReference.get() != textInputSession) {
                    break;
                }
            }
        }
        legacyTextFieldState.inputSession = null;
    }

    public static final Rect access$getCursorRectInScroller(Density density, int i, TransformedText transformedText, TextLayoutResult textLayoutResult, boolean z, int i2) {
        Rect rect;
        if (textLayoutResult != null) {
            transformedText.offsetMapping.originalToTransformed(i);
            rect = textLayoutResult.getCursorRect(i);
        } else {
            rect = Rect.Zero;
        }
        Rect rect2 = rect;
        int mo53roundToPx0680j_4 = density.mo53roundToPx0680j_4(TextFieldCursorKt.DefaultCursorThickness);
        float f = rect2.left;
        return Rect.copy$default(rect2, z ? (i2 - f) - mo53roundToPx0680j_4 : f, 0.0f, z ? i2 - f : f + mo53roundToPx0680j_4, 0.0f, 10);
    }

    /* renamed from: access$isKeyCode-YhN2O0w, reason: not valid java name */
    public static final boolean m133access$isKeyCodeYhN2O0w(KeyEvent keyEvent, int i) {
        return ((int) (KeyEventType.m401getKeyZmokQxo(keyEvent) >> 32)) == i;
    }

    public static final void access$startInputSession(TextInputService textInputService, LegacyTextFieldState legacyTextFieldState, TextFieldValue textFieldValue, ImeOptions imeOptions, FabPlacement fabPlacement) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        AppBarKt$settleAppBar$2 appBarKt$settleAppBar$2 = new AppBarKt$settleAppBar$2(legacyTextFieldState.processor, legacyTextFieldState.onValueChange, ref$ObjectRef, 12);
        PlatformTextInputService platformTextInputService = textInputService.platformTextInputService;
        platformTextInputService.startInput(textFieldValue, imeOptions, appBarKt$settleAppBar$2, legacyTextFieldState.onImeActionPerformed);
        TextInputSession textInputSession = new TextInputSession(textInputService, platformTextInputService);
        textInputService._currentInputSession.set(textInputSession);
        ref$ObjectRef.element = textInputSession;
        legacyTextFieldState.inputSession = textInputSession;
        notifyFocusedRect(legacyTextFieldState, textFieldValue, fabPlacement);
    }

    public static final int ceilToIntPx(float f) {
        return Math.round((float) Math.ceil(f));
    }

    public static final Object detectDownAndDragGesturesWithObserver(SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl, TextDragObserver textDragObserver, SuspendLambda suspendLambda) {
        Object coroutineScope = JobKt.coroutineScope(new LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2(suspendingPointerInputModifierNodeImpl, textDragObserver, null), suspendLambda);
        return coroutineScope == CoroutineSingletons.COROUTINE_SUSPENDED ? coroutineScope : Unit.INSTANCE;
    }

    public static final TransformedText filterWithValidation(ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0 viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0, AnnotatedString annotatedString) {
        viewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0.getClass();
        int length = annotatedString.text.length();
        String str = annotatedString.text;
        int length2 = str.length();
        int min = Math.min(length, 100);
        for (int i = 0; i < min; i++) {
            validateOriginalToTransformed(i, length2, i);
        }
        validateOriginalToTransformed(length, length2, length);
        int min2 = Math.min(length2, 100);
        for (int i2 = 0; i2 < min2; i2++) {
            validateTransformedToOriginal(i2, length, i2);
        }
        validateTransformedToOriginal(length2, length, length2);
        return new TransformedText(annotatedString, new FabPlacement(str.length(), str.length()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
    
        if (r0.getLoadState() == 1) goto L8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int findFollowingBreak(String str, int i) {
        EmojiCompat emojiCompat;
        int i2;
        Integer num = null;
        if (EmojiCompat.isConfigured()) {
            emojiCompat = EmojiCompat.get();
        }
        emojiCompat = null;
        if (emojiCompat != null) {
            ImageLoader$Builder imageLoader$Builder = emojiCompat.mHelper.mProcessor;
            imageLoader$Builder.getClass();
            if (i < 0 || i >= str.length()) {
                i2 = -1;
            } else {
                if (str instanceof Spanned) {
                    Spanned spanned = (Spanned) str;
                    TypefaceEmojiSpan[] typefaceEmojiSpanArr = (TypefaceEmojiSpan[]) spanned.getSpans(i, i + 1, TypefaceEmojiSpan.class);
                    if (typefaceEmojiSpanArr.length > 0) {
                        i2 = spanned.getSpanEnd(typefaceEmojiSpanArr[0]);
                    }
                }
                i2 = ((EmojiProcessor$EmojiProcessLookupCallback) imageLoader$Builder.process(str, Math.max(0, i - 16), Math.min(str.length(), i + 16), Integer.MAX_VALUE, true, new EmojiProcessor$EmojiProcessLookupCallback(i))).end;
            }
            Integer valueOf = Integer.valueOf(i2);
            if (i2 != -1) {
                num = valueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.following(i);
    }

    public static final int findParagraphEnd(CharSequence charSequence, int i) {
        int length = charSequence.length();
        while (i < length) {
            if (charSequence.charAt(i) == '\n') {
                return i;
            }
            i++;
        }
        return charSequence.length();
    }

    public static final int findParagraphStart(CharSequence charSequence, int i) {
        while (i > 0) {
            if (charSequence.charAt(i - 1) == '\n') {
                return i;
            }
            i--;
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
    
        if (r0.getLoadState() == 1) goto L8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int findPrecedingBreak(String str, int i) {
        EmojiCompat emojiCompat;
        int i2;
        Integer num = null;
        if (EmojiCompat.isConfigured()) {
            emojiCompat = EmojiCompat.get();
        }
        emojiCompat = null;
        if (emojiCompat != null) {
            int max = Math.max(0, i - 1);
            ImageLoader$Builder imageLoader$Builder = emojiCompat.mHelper.mProcessor;
            imageLoader$Builder.getClass();
            if (max < 0 || max >= str.length()) {
                i2 = -1;
            } else {
                if (str instanceof Spanned) {
                    Spanned spanned = (Spanned) str;
                    TypefaceEmojiSpan[] typefaceEmojiSpanArr = (TypefaceEmojiSpan[]) spanned.getSpans(max, max + 1, TypefaceEmojiSpan.class);
                    if (typefaceEmojiSpanArr.length > 0) {
                        i2 = spanned.getSpanStart(typefaceEmojiSpanArr[0]);
                    }
                }
                i2 = ((EmojiProcessor$EmojiProcessLookupCallback) imageLoader$Builder.process(str, Math.max(0, max - 16), Math.min(str.length(), max + 16), Integer.MAX_VALUE, true, new EmojiProcessor$EmojiProcessLookupCallback(max))).start;
            }
            Integer valueOf = Integer.valueOf(i2);
            if (i2 != -1) {
                num = valueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.preceding(i);
    }

    public static final void notifyFocusedRect(LegacyTextFieldState legacyTextFieldState, TextFieldValue textFieldValue, FabPlacement fabPlacement) {
        Snapshot currentThreadSnapshot = SnapshotIdSetKt.getCurrentThreadSnapshot();
        Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        Snapshot makeCurrentNonObservable = SnapshotIdSetKt.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            TextLayoutResultProxy layoutResult = legacyTextFieldState.getLayoutResult();
            if (layoutResult == null) {
                return;
            }
            TextInputSession textInputSession = legacyTextFieldState.inputSession;
            if (textInputSession == null) {
                return;
            }
            LayoutCoordinates layoutCoordinates = legacyTextFieldState.getLayoutCoordinates();
            if (layoutCoordinates == null) {
                return;
            }
            notifyFocusedRect$foundation_release(textFieldValue, legacyTextFieldState.textDelegate, layoutResult.value, layoutCoordinates, textInputSession, legacyTextFieldState.getHasFocus(), fabPlacement);
        } finally {
            SnapshotIdSetKt.restoreNonObservable(currentThreadSnapshot, makeCurrentNonObservable, readObserver);
        }
    }

    public static void notifyFocusedRect$foundation_release(TextFieldValue textFieldValue, TextDelegate textDelegate, TextLayoutResult textLayoutResult, LayoutCoordinates layoutCoordinates, TextInputSession textInputSession, boolean z, FabPlacement fabPlacement) {
        long computeSizeForDefaultText;
        Rect rect;
        if (z) {
            int m523getMaximpl = TextRange.m523getMaximpl(textFieldValue.selection);
            fabPlacement.originalToTransformed(m523getMaximpl);
            if (m523getMaximpl < textLayoutResult.layoutInput.text.text.length()) {
                rect = textLayoutResult.getBoundingBox(m523getMaximpl);
            } else if (m523getMaximpl != 0) {
                rect = textLayoutResult.getBoundingBox(m523getMaximpl - 1);
            } else {
                computeSizeForDefaultText = TextFieldDelegateKt.computeSizeForDefaultText(textDelegate.style, textDelegate.density, textDelegate.fontFamilyResolver, TextFieldDelegateKt.EmptyTextReplacement, 1);
                rect = new Rect(0.0f, 0.0f, 1.0f, (int) (computeSizeForDefaultText & 4294967295L));
            }
            long mo422localToRootMKHz9U = layoutCoordinates.mo422localToRootMKHz9U(TsUtil.Offset(rect.left, rect.top));
            Rect m585Recttz77jQw = IntSizeKt.m585Recttz77jQw(TsUtil.Offset(Offset.m281getXimpl(mo422localToRootMKHz9U), Offset.m282getYimpl(mo422localToRootMKHz9U)), FragmentManager$FragmentIntentSenderContract.Size(rect.getWidth(), rect.getHeight()));
            if (Intrinsics.areEqual((TextInputSession) textInputSession.textInputService._currentInputSession.get(), textInputSession)) {
                textInputSession.platformTextInputService.notifyFocusedRect(m585Recttz77jQw);
            }
        }
    }

    public static final void validateMinMaxLines(int i, int i2) {
        if (i > 0 && i2 > 0) {
            if (i > i2) {
                throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m(i, i2, "minLines ", " must be less than or equal to maxLines ").toString());
            }
            return;
        }
        throw new IllegalArgumentException(("both minLines " + i + " and maxLines " + i2 + " must be greater than zero").toString());
    }

    public static final void validateOriginalToTransformed(int i, int i2, int i3) {
        if (i < 0 || i > i2) {
            StringBuilder sb = new StringBuilder("OffsetMapping.originalToTransformed returned invalid mapping: ");
            sb.append(i3);
            sb.append(" -> ");
            sb.append(i);
            sb.append(" is not in range of transformed text [0, ");
            throw new IllegalStateException(Scale$$ExternalSyntheticOutline0.m(sb, i2, ']').toString());
        }
    }

    public static final void validateTransformedToOriginal(int i, int i2, int i3) {
        if (i < 0 || i > i2) {
            StringBuilder sb = new StringBuilder("OffsetMapping.transformedToOriginal returned invalid mapping: ");
            sb.append(i3);
            sb.append(" -> ");
            sb.append(i);
            sb.append(" is not in range of original text [0, ");
            throw new IllegalStateException(Scale$$ExternalSyntheticOutline0.m(sb, i2, ']').toString());
        }
    }

    public static final void ContextMenuArea(SelectionManager selectionManager, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl, int i) {
        int i2;
        composerImpl.startRestartGroup(605522716);
        if ((i & 6) == 0) {
            i2 = (composerImpl.changedInstance(selectionManager) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerImpl.changedInstance(composableLambdaImpl) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            Object rememberedValue = composerImpl.rememberedValue();
            NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
            if (rememberedValue == neverEqualPolicy) {
                rememberedValue = new ContextMenuState();
                composerImpl.updateRememberedValue(rememberedValue);
            }
            ContextMenuState contextMenuState = (ContextMenuState) rememberedValue;
            Object rememberedValue2 = composerImpl.rememberedValue();
            if (rememberedValue2 == neverEqualPolicy) {
                rememberedValue2 = new ContextMenu_androidKt$ContextMenuArea$1$1(contextMenuState, 1);
                composerImpl.updateRememberedValue(rememberedValue2);
            }
            MathKt.ContextMenuArea(contextMenuState, (Function0) rememberedValue2, new ScaffoldKt$Scaffold$1$1(contextMenuState, 25, selectionManager), null, false, composableLambdaImpl, composerImpl, ((i2 << 12) & 458752) | 54, 24);
        }
        RecomposeScopeImpl endRestartGroup = composerImpl.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.block = new CanvasKt$Canvas$1(selectionManager, composableLambdaImpl, i, 5);
        }
    }
}
