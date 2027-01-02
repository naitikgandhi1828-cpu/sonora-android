package androidx.compose.material3;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.foundation.gestures.DragGestureNode;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScopeImpl;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider;
import androidx.compose.foundation.lazy.layout.LazyLayoutKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScopeImpl;
import androidx.compose.foundation.lazy.layout.LazySaveableStateHolder;
import androidx.compose.foundation.selection.SelectableGroupKt$selectableGroup$1;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$3$1$1$1$1$1$1;
import androidx.compose.foundation.text.selection.SelectionContainerKt$sam$androidx_compose_foundation_text_selection_OffsetProvider$0;
import androidx.compose.foundation.text.selection.SelectionManager;
import androidx.compose.foundation.text.selection.SelectionManager$handleDragObserver$1;
import androidx.compose.foundation.text.selection.SimpleLayoutKt;
import androidx.compose.material3.internal.AnchoredDraggableState;
import androidx.compose.material3.internal.AnchoredDraggableState$anchoredDragScope$1;
import androidx.compose.material3.internal.Strings_androidKt;
import androidx.compose.material3.tokens.NavigationBarTokens;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.Recomposer$effectJob$1$1;
import androidx.compose.runtime.SlotReader;
import androidx.compose.runtime.State;
import androidx.compose.runtime.changelist.ChangeList;
import androidx.compose.runtime.changelist.ComposerChangeListWriter;
import androidx.compose.runtime.changelist.Operation;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.LayoutNodeSubcompositionsState;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1;
import androidx.compose.ui.window.AndroidPopup_androidKt$Popup$5$1;
import androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7$1;
import androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1;
import androidx.compose.ui.window.PopupLayout;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.R;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.math.MathKt;
import kotlin.text.StringsKt__StringsKt$splitToSequence$1;
import kotlinx.coroutines.channels.BufferedChannel;

/* loaded from: classes.dex */
public final class MaterialThemeKt$MaterialTheme$1 extends Lambda implements Function2 {
    public final /* synthetic */ Object $content;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $typography;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MaterialThemeKt$MaterialTheme$1(ComposableLambdaImpl composableLambdaImpl, Object obj, int i) {
        super(2);
        this.$r8$classId = i;
        this.$content = composableLambdaImpl;
        this.$typography = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
        boolean z = false;
        int i = 2;
        int i2 = 3;
        Unit unit = Unit.INSTANCE;
        Object obj3 = this.$content;
        Object obj4 = this.$typography;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ComposerImpl composerImpl = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    TextKt.ProvideTextStyle(((Typography) obj4).bodyLarge, (ComposableLambdaImpl) obj3, composerImpl, 0);
                }
                return unit;
            case 1:
                long j = ((Offset) obj2).packedValue;
                TextRangeKt.addPointerInputChange((VelocityTracker) obj4, (PointerInputChange) obj);
                BufferedChannel bufferedChannel = ((DragGestureNode) obj3).channel;
                if (bufferedChannel != null) {
                    bufferedChannel.mo743trySendJP2dKIU(new DragEvent.DragDelta(j));
                }
                return unit;
            case 2:
                float floatValue = ((Number) obj).floatValue();
                ((Number) obj2).floatValue();
                Ref$FloatRef ref$FloatRef = (Ref$FloatRef) obj4;
                float f = ref$FloatRef.element;
                ref$FloatRef.element = ((ScrollScope) obj3).scrollBy(floatValue - f) + f;
                return unit;
            case 3:
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    ((ComposableLambdaImpl) obj3).invoke(obj4, (Object) composerImpl2, (Object) 0);
                }
                return unit;
            case 4:
                SubcomposeMeasureScope subcomposeMeasureScope = (SubcomposeMeasureScope) obj;
                long j2 = ((Constraints) obj2).value;
                return ((MeasurePolicy) obj4).mo12measure3p2s80s(subcomposeMeasureScope, subcomposeMeasureScope.subcompose(unit, new ComposableLambdaImpl(-1945019079, new MaterialThemeKt$MaterialTheme$1((ComposableLambdaImpl) obj3, new BoxWithConstraintsScopeImpl(subcomposeMeasureScope, j2), i2), true)), j2);
            case OffsetKt.Right /* 5 */:
                ComposerImpl composerImpl3 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    LazyLayoutItemContentFactory lazyLayoutItemContentFactory = (LazyLayoutItemContentFactory) obj4;
                    LazyLayoutItemProvider lazyLayoutItemProvider = (LazyLayoutItemProvider) lazyLayoutItemContentFactory.itemProvider.invoke();
                    LazyLayoutItemContentFactory.CachedItemContent cachedItemContent = (LazyLayoutItemContentFactory.CachedItemContent) obj3;
                    int i3 = cachedItemContent.index;
                    int itemCount = lazyLayoutItemProvider.getItemCount();
                    Object obj5 = cachedItemContent.key;
                    if ((i3 >= itemCount || !lazyLayoutItemProvider.getKey(i3).equals(obj5)) && (i3 = lazyLayoutItemProvider.getIndex(obj5)) != -1) {
                        cachedItemContent.index = i3;
                    }
                    int i4 = i3;
                    if (i4 != -1) {
                        composerImpl3.startReplaceGroup(-660479623);
                        LazyLayoutKt.m121access$SkippableItemJVlU9Rs(lazyLayoutItemProvider, lazyLayoutItemContentFactory.saveableStateHolder, i4, cachedItemContent.key, composerImpl3, 0);
                        composerImpl3.end(false);
                    } else {
                        composerImpl3.startReplaceGroup(-660272047);
                        composerImpl3.end(false);
                    }
                    boolean changedInstance = composerImpl3.changedInstance(cachedItemContent);
                    Object rememberedValue = composerImpl3.rememberedValue();
                    if (changedInstance || rememberedValue == neverEqualPolicy) {
                        rememberedValue = new Recomposer$effectJob$1$1(13, cachedItemContent);
                        composerImpl3.updateRememberedValue(rememberedValue);
                    }
                    AnchoredGroupPath.DisposableEffect(obj5, (Function1) rememberedValue, composerImpl3);
                }
                return unit;
            case OffsetKt.End /* 6 */:
                return (MeasureResult) ((Function2) obj3).invoke(new LazyLayoutMeasureScopeImpl((LazyLayoutItemContentFactory) obj4, (SubcomposeMeasureScope) obj), new Constraints(((Constraints) obj2).value));
            case 7:
                ComposerImpl composerImpl4 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl4.getSkipping()) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    LazySaveableStateHolder lazySaveableStateHolder = (LazySaveableStateHolder) obj4;
                    lazySaveableStateHolder.wrappedHolder$delegate.setValue(MathKt.rememberSaveableStateHolder(composerImpl4));
                    ((ComposableLambdaImpl) obj3).invoke((Object) lazySaveableStateHolder, (Object) composerImpl4, (Object) 0);
                }
                return unit;
            case 8:
                ComposerImpl composerImpl5 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl5.getSkipping()) {
                    composerImpl5.skipToGroupEnd();
                } else {
                    ((ComposableLambdaImpl) obj3).invoke(composerImpl5, 0);
                    SelectionManager selectionManager = (SelectionManager) obj4;
                    if (selectionManager.isInTouchMode() && selectionManager.getHasFocus()) {
                        Selection selection = selectionManager.getSelection();
                        if (!(selection == null ? true : Intrinsics.areEqual(selection.start, selection.end))) {
                            composerImpl5.startReplaceGroup(-882227523);
                            Selection selection2 = selectionManager.getSelection();
                            if (selection2 == null) {
                                composerImpl5.startReplaceGroup(-882188681);
                            } else {
                                composerImpl5.startReplaceGroup(-882188680);
                                composerImpl5.startReplaceGroup(1495564482);
                                List listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Boolean[]{Boolean.TRUE, Boolean.FALSE});
                                int size = listOf.size();
                                int i5 = 0;
                                while (i5 < size) {
                                    boolean booleanValue = ((Boolean) listOf.get(i5)).booleanValue();
                                    boolean changed = composerImpl5.changed(booleanValue);
                                    Object rememberedValue2 = composerImpl5.rememberedValue();
                                    if (changed || rememberedValue2 == neverEqualPolicy) {
                                        rememberedValue2 = new SelectionManager$handleDragObserver$1(booleanValue, selectionManager);
                                        composerImpl5.updateRememberedValue(rememberedValue2);
                                    }
                                    TextDragObserver textDragObserver = (TextDragObserver) rememberedValue2;
                                    boolean changed2 = composerImpl5.changed(booleanValue);
                                    Object rememberedValue3 = composerImpl5.rememberedValue();
                                    if (changed2 || rememberedValue3 == neverEqualPolicy) {
                                        rememberedValue3 = booleanValue ? new SelectionManager.AnonymousClass5(selectionManager, r7) : new SelectionManager.AnonymousClass5(selectionManager, i);
                                        composerImpl5.updateRememberedValue(rememberedValue3);
                                    }
                                    Function0 function0 = (Function0) rememberedValue3;
                                    ResolvedTextDirection resolvedTextDirection = booleanValue ? selection2.start.direction : selection2.end.direction;
                                    SelectionContainerKt$sam$androidx_compose_foundation_text_selection_OffsetProvider$0 selectionContainerKt$sam$androidx_compose_foundation_text_selection_OffsetProvider$0 = new SelectionContainerKt$sam$androidx_compose_foundation_text_selection_OffsetProvider$0(function0);
                                    boolean changedInstance2 = composerImpl5.changedInstance(textDragObserver);
                                    Object rememberedValue4 = composerImpl5.rememberedValue();
                                    if (changedInstance2 || rememberedValue4 == neverEqualPolicy) {
                                        rememberedValue4 = new SelectionContainerKt$SelectionContainer$3$1$1$1$1$1$1(textDragObserver, null);
                                        composerImpl5.updateRememberedValue(rememberedValue4);
                                    }
                                    SimpleLayoutKt.m178SelectionHandlepzduO1o(selectionContainerKt$sam$androidx_compose_foundation_text_selection_OffsetProvider$0, booleanValue, resolvedTextDirection, selection2.handlesCrossed, 0L, SuspendingPointerInputFilterKt.pointerInput(companion, textDragObserver, (Function2) rememberedValue4), composerImpl5, 0);
                                    i5++;
                                    z = false;
                                    i = 2;
                                }
                                composerImpl5.end(z);
                            }
                            composerImpl5.end(z);
                            composerImpl5.end(z);
                        }
                    }
                    composerImpl5.startReplaceGroup(-880741817);
                    composerImpl5.end(false);
                }
                return unit;
            case OffsetKt.Start /* 9 */:
                ComposerImpl composerImpl6 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl6.getSkipping()) {
                    composerImpl6.skipToGroupEnd();
                } else {
                    Modifier then = OffsetKt.padding(companion, AlertDialogKt.TitlePadding).then(new HorizontalAlignElement(((Function2) obj4) == null ? Alignment.Companion.Start : Alignment.Companion.CenterHorizontally));
                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                    int i6 = composerImpl6.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl6.currentCompositionLocalScope();
                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl6, then);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$1 = ComposeUiNode.Companion.Constructor;
                    composerImpl6.startReusableNode();
                    if (composerImpl6.inserting) {
                        composerImpl6.createNode(layoutNode$Companion$Constructor$1);
                    } else {
                        composerImpl6.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl6, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl6, currentCompositionLocalScope, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$1 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl6.inserting || !Intrinsics.areEqual(composerImpl6.rememberedValue(), Integer.valueOf(i6))) {
                        Scale$$ExternalSyntheticOutline0.m(i6, composerImpl6, i6, composeUiNode$Companion$SetModifier$1);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl6, materializeModifier, ComposeUiNode.Companion.SetModifier);
                    ((Function2) obj3).invoke(composerImpl6, 0);
                    composerImpl6.end(true);
                }
                return unit;
            case OffsetKt.Left /* 10 */:
                ComposerImpl composerImpl7 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl7.getSkipping()) {
                    composerImpl7.skipToGroupEnd();
                } else {
                    String m232getString2EP1pXo = Strings_androidKt.m232getString2EP1pXo(R.string.m3c_dialog, composerImpl7);
                    Modifier m106sizeInqDBjuR0$default = SizeKt.m106sizeInqDBjuR0$default((Modifier) obj4, AlertDialogKt.DialogMinWidth, 0.0f, AlertDialogKt.DialogMaxWidth, 10);
                    boolean changed3 = composerImpl7.changed(m232getString2EP1pXo);
                    Object rememberedValue5 = composerImpl7.rememberedValue();
                    if (changed3 || rememberedValue5 == neverEqualPolicy) {
                        rememberedValue5 = new StringsKt__StringsKt$splitToSequence$1(m232getString2EP1pXo, 1);
                        composerImpl7.updateRememberedValue(rememberedValue5);
                    }
                    Modifier then2 = m106sizeInqDBjuR0$default.then(SemanticsModifierKt.semantics(companion, false, (Function1) rememberedValue5));
                    MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, true);
                    int i7 = composerImpl7.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl7.currentCompositionLocalScope();
                    Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl7, then2);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
                    composerImpl7.startReusableNode();
                    if (composerImpl7.inserting) {
                        composerImpl7.createNode(layoutNode$Companion$Constructor$12);
                    } else {
                        composerImpl7.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl7, maybeCachedBoxMeasurePolicy2, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl7, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl7.inserting || !Intrinsics.areEqual(composerImpl7.rememberedValue(), Integer.valueOf(i7))) {
                        Scale$$ExternalSyntheticOutline0.m(i7, composerImpl7, i7, composeUiNode$Companion$SetModifier$12);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl7, materializeModifier2, ComposeUiNode.Companion.SetModifier);
                    ((ComposableLambdaImpl) obj3).invoke(composerImpl7, 0);
                    composerImpl7.end(true);
                }
                return unit;
            case 11:
                ComposerImpl composerImpl8 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl8.getSkipping()) {
                    composerImpl8.skipToGroupEnd();
                } else {
                    Modifier semantics = SemanticsModifierKt.semantics(SizeKt.m96defaultMinSizeVpY3zN4$default(WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.FillWholeMaxWidth, (WindowInsets) obj4), 0.0f, NavigationBarKt.NavigationBarHeight, 1), false, SelectableGroupKt$selectableGroup$1.INSTANCE);
                    Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
                    RowMeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(new Arrangement.SpacedAligned(NavigationBarKt.NavigationBarItemHorizontalPadding), Alignment.Companion.CenterVertically, composerImpl8, 54);
                    int i8 = composerImpl8.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope3 = composerImpl8.currentCompositionLocalScope();
                    Modifier materializeModifier3 = Actual_jvmKt.materializeModifier(composerImpl8, semantics);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$13 = ComposeUiNode.Companion.Constructor;
                    composerImpl8.startReusableNode();
                    if (composerImpl8.inserting) {
                        composerImpl8.createNode(layoutNode$Companion$Constructor$13);
                    } else {
                        composerImpl8.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl8, rowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl8, currentCompositionLocalScope3, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$13 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl8.inserting || !Intrinsics.areEqual(composerImpl8.rememberedValue(), Integer.valueOf(i8))) {
                        Scale$$ExternalSyntheticOutline0.m(i8, composerImpl8, i8, composeUiNode$Companion$SetModifier$13);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl8, materializeModifier3, ComposeUiNode.Companion.SetModifier);
                    ((ComposableLambdaImpl) obj3).invoke((Object) RowScopeInstance.INSTANCE, (Object) composerImpl8, (Object) 6);
                    composerImpl8.end(true);
                }
                return unit;
            case 12:
                ComposerImpl composerImpl9 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl9.getSkipping()) {
                    composerImpl9.skipToGroupEnd();
                } else {
                    Modifier layoutId = LayoutIdKt.layoutId("indicator");
                    State state = (State) obj4;
                    boolean changed4 = composerImpl9.changed(state);
                    Object rememberedValue6 = composerImpl9.rememberedValue();
                    if (changed4 || rememberedValue6 == neverEqualPolicy) {
                        rememberedValue6 = new Recomposer$effectJob$1$1(23, state);
                        composerImpl9.updateRememberedValue(rememberedValue6);
                    }
                    Modifier graphicsLayer = ColorKt.graphicsLayer(layoutId, (Function1) rememberedValue6);
                    long j3 = ((NavigationBarItemColors) obj3).selectedIndicatorColor;
                    float f2 = NavigationBarTokens.ActiveIndicatorHeight;
                    BoxKt.Box(ImageKt.m34backgroundbw27NRU(graphicsLayer, j3, ShapesKt.getValue(5, composerImpl9)), composerImpl9, 0);
                }
                return unit;
            case 13:
                float floatValue2 = ((Number) obj).floatValue();
                float floatValue3 = ((Number) obj2).floatValue();
                AnchoredDraggableState anchoredDraggableState = ((AnchoredDraggableState$anchoredDragScope$1) obj4).this$0;
                anchoredDraggableState.offset$delegate.setFloatValue(floatValue2);
                anchoredDraggableState.lastVelocity$delegate.setFloatValue(floatValue3);
                ((Ref$FloatRef) obj3).element = floatValue2;
                return unit;
            case 14:
                ComposerImpl composerImpl10 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl10.getSkipping()) {
                    composerImpl10.skipToGroupEnd();
                } else {
                    Boolean bool = (Boolean) ((LayoutNodeSubcompositionsState.NodeState) obj4).activeState.getValue();
                    boolean booleanValue2 = bool.booleanValue();
                    composerImpl10.startReusableGroup(bool);
                    boolean changed5 = composerImpl10.changed(booleanValue2);
                    composerImpl10.startReplaceGroup(-869707859);
                    if (booleanValue2) {
                        ((Function2) obj3).invoke(composerImpl10, 0);
                    } else {
                        if ((composerImpl10.groupNodeCount != 0 ? 0 : 1) == 0) {
                            AnchoredGroupPath.composeImmediateRuntimeError("No nodes can be emitted before calling dactivateToEndGroup");
                            throw null;
                        }
                        if (!composerImpl10.inserting) {
                            if (changed5) {
                                SlotReader slotReader = composerImpl10.reader;
                                int i9 = slotReader.currentGroup;
                                int i10 = slotReader.currentEnd;
                                ComposerChangeListWriter composerChangeListWriter = composerImpl10.changeListWriter;
                                composerChangeListWriter.getClass();
                                composerChangeListWriter.realizeOperationLocation(false);
                                ChangeList changeList = composerChangeListWriter.changeList;
                                changeList.getClass();
                                changeList.operations.push(Operation.DeactivateCurrentGroup.INSTANCE);
                                AnchoredGroupPath.access$removeRange(composerImpl10.invalidations, i9, i10);
                                composerImpl10.reader.skipToGroupEnd();
                            } else {
                                composerImpl10.skipReaderToGroupEnd();
                            }
                        }
                    }
                    composerImpl10.end(false);
                    if (composerImpl10.reusing && composerImpl10.reader.parent == composerImpl10.reusingGroup) {
                        composerImpl10.reusingGroup = -1;
                        composerImpl10.reusing = false;
                    }
                    composerImpl10.end(false);
                }
                return unit;
            default:
                ComposerImpl composerImpl11 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl11.getSkipping()) {
                    composerImpl11.skipToGroupEnd();
                } else {
                    Modifier semantics2 = SemanticsModifierKt.semantics(companion, false, AndroidPopup_androidKt$Popup$5$1.AnonymousClass1.INSTANCE$3);
                    PopupLayout popupLayout = (PopupLayout) obj4;
                    boolean changedInstance3 = composerImpl11.changedInstance(popupLayout);
                    Object rememberedValue7 = composerImpl11.rememberedValue();
                    if (changedInstance3 || rememberedValue7 == neverEqualPolicy) {
                        rememberedValue7 = new AndroidPopup_androidKt$Popup$7$1(popupLayout, 1);
                        composerImpl11.updateRememberedValue(rememberedValue7);
                    }
                    Modifier alpha = ClipKt.alpha(LayoutIdKt.onSizeChanged(semantics2, (Function1) rememberedValue7), popupLayout.getCanCalculatePosition() ? 1.0f : 0.0f);
                    ComposableLambdaImpl rememberComposableLambda = ThreadMap_jvmKt.rememberComposableLambda(606497925, new AndroidDialog_androidKt$Dialog$dialog$1$1$1((MutableState) obj3, 4), composerImpl11);
                    AndroidPopup_androidKt$SimpleStack$1 androidPopup_androidKt$SimpleStack$1 = AndroidPopup_androidKt$SimpleStack$1.INSTANCE;
                    int i11 = composerImpl11.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope4 = composerImpl11.currentCompositionLocalScope();
                    Modifier materializeModifier4 = Actual_jvmKt.materializeModifier(composerImpl11, alpha);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$14 = ComposeUiNode.Companion.Constructor;
                    composerImpl11.startReusableNode();
                    if (composerImpl11.inserting) {
                        composerImpl11.createNode(layoutNode$Companion$Constructor$14);
                    } else {
                        composerImpl11.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl11, androidPopup_androidKt$SimpleStack$1, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl11, currentCompositionLocalScope4, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$14 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl11.inserting || !Intrinsics.areEqual(composerImpl11.rememberedValue(), Integer.valueOf(i11))) {
                        Scale$$ExternalSyntheticOutline0.m(i11, composerImpl11, i11, composeUiNode$Companion$SetModifier$14);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl11, materializeModifier4, ComposeUiNode.Companion.SetModifier);
                    rememberComposableLambda.invoke(composerImpl11, 6);
                    composerImpl11.end(true);
                }
                return unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MaterialThemeKt$MaterialTheme$1(Object obj, int i, Object obj2) {
        super(2);
        this.$r8$classId = i;
        this.$typography = obj;
        this.$content = obj2;
    }
}
