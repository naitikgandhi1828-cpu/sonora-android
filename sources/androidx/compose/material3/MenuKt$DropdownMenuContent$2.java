package androidx.compose.material3;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.IndicationKt$indication$2;
import androidx.compose.foundation.Magnifier_androidKt;
import androidx.compose.foundation.ScrollKt$scroll$2;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.contextmenu.ContextMenuColors;
import androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt;
import androidx.compose.foundation.gestures.ScrollingLogic;
import androidx.compose.foundation.gestures.ScrollingLogic$nestedScrollScope$1;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnMeasurePolicy;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.lazy.grid.GridCells$Adaptive;
import androidx.compose.foundation.lazy.grid.LazyGridSlots;
import androidx.compose.foundation.text.TextFieldSizeKt$textFieldMinSize$1;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.foundation.text.selection.SelectionGesturesKt$updateSelectionTouchMode$1;
import androidx.compose.foundation.text.selection.SelectionManager;
import androidx.compose.foundation.text.selection.SelectionManager$onClearSelectionRequested$1;
import androidx.compose.foundation.text.selection.SimpleLayoutKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import androidx.compose.ui.Actual_jvmKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusTraversalKt;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1;
import androidx.compose.ui.node.LayoutNode$Companion$Constructor$1;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.AndroidUriHandler;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$FloatRef;

/* loaded from: classes.dex */
public final class MenuKt$DropdownMenuContent$2 extends Lambda implements Function2 {
    public final /* synthetic */ Object $content;
    public final /* synthetic */ Object $modifier;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $scrollState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MenuKt$DropdownMenuContent$2(ContextMenuColors contextMenuColors, Modifier modifier, Function1 function1) {
        super(2);
        this.$r8$classId = 1;
        this.$scrollState = contextMenuColors;
        this.$modifier = modifier;
        this.$content = (Lambda) function1;
    }

    /* JADX WARN: Type inference failed for: r10v2, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier composed;
        int i = 6;
        int i2 = 5;
        Modifier modifier = Modifier.Companion.$$INSTANCE;
        Unit unit = Unit.INSTANCE;
        int i3 = 3;
        Object obj3 = this.$scrollState;
        Object obj4 = this.$content;
        Object obj5 = this.$modifier;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ComposerImpl composerImpl = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    composed = Actual_jvmKt.composed(OffsetKt.width(OffsetKt.m92paddingVpY3zN4$default((Modifier) obj5, 0.0f, MenuKt.DropdownMenuVerticalPadding, 1)), new ScrollKt$scroll$2((ScrollState) obj3, false, null, true, true));
                    ColumnMeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl, 0);
                    int i4 = composerImpl.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope = composerImpl.currentCompositionLocalScope();
                    Modifier materializeModifier = Actual_jvmKt.materializeModifier(composerImpl, composed);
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
                    ((ComposableLambdaImpl) obj4).invoke((Object) ColumnScopeInstance.INSTANCE, (Object) composerImpl, (Object) 6);
                    composerImpl.end(true);
                }
                return unit;
            case 1:
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    ContextMenuColors contextMenuColors = (ContextMenuColors) obj3;
                    ContextMenuUi_androidKt.ContextMenuColumn(contextMenuColors, (Modifier) obj5, ThreadMap_jvmKt.rememberComposableLambda(1156688164, new IndicationKt$indication$2((Function1) obj4, contextMenuColors), composerImpl2), composerImpl2, 384);
                }
                return unit;
            case 2:
                float floatValue = ((Number) obj).floatValue();
                ((Number) obj2).floatValue();
                Ref$FloatRef ref$FloatRef = (Ref$FloatRef) obj5;
                ScrollingLogic scrollingLogic = (ScrollingLogic) obj3;
                long m70toOffsettuRUvjQ = scrollingLogic.m70toOffsettuRUvjQ(scrollingLogic.reverseIfNeeded(floatValue - ref$FloatRef.element));
                ScrollingLogic scrollingLogic2 = ((ScrollingLogic$nestedScrollScope$1) obj4).this$0;
                ref$FloatRef.element += scrollingLogic.reverseIfNeeded(scrollingLogic.m69toFloatk4lQ0M(ScrollingLogic.m66access$performScroll3eAAhYA(scrollingLogic2, scrollingLogic2.outerStateScope, m70toOffsettuRUvjQ, 1)));
                return unit;
            case 3:
                Density density = (Density) obj;
                long j = ((Constraints) obj2).value;
                if (Constraints.m565getMaxWidthimpl(j) == Integer.MAX_VALUE) {
                    throw new IllegalArgumentException("LazyVerticalGrid's width should be bound by parent.");
                }
                LayoutDirection layoutDirection = LayoutDirection.Ltr;
                PaddingValues paddingValues = (PaddingValues) obj5;
                int m565getMaxWidthimpl = Constraints.m565getMaxWidthimpl(j) - density.mo53roundToPx0680j_4(OffsetKt.calculateEndPadding(paddingValues, layoutDirection) + OffsetKt.calculateStartPadding(paddingValues, layoutDirection));
                Arrangement.Horizontal horizontal = (Arrangement.Horizontal) obj4;
                int mo53roundToPx0680j_4 = density.mo53roundToPx0680j_4(horizontal.mo71getSpacingD9Ej5fM());
                int max = Math.max((m565getMaxWidthimpl + mo53roundToPx0680j_4) / (density.mo53roundToPx0680j_4(((GridCells$Adaptive) obj3).minSize) + mo53roundToPx0680j_4), 1);
                int i5 = m565getMaxWidthimpl - ((max - 1) * mo53roundToPx0680j_4);
                int i6 = i5 / max;
                int i7 = i5 % max;
                ArrayList arrayList = new ArrayList(max);
                int i8 = 0;
                while (i8 < max) {
                    arrayList.add(Integer.valueOf((i8 < i7 ? 1 : 0) + i6));
                    i8++;
                }
                int[] intArray = CollectionsKt.toIntArray(arrayList);
                int[] iArr = new int[intArray.length];
                horizontal.arrange(density, m565getMaxWidthimpl, intArray, layoutDirection, iArr);
                return new LazyGridSlots(intArray, iArr);
            case 4:
                ComposerImpl composerImpl3 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    SelectionManager selectionManager = (SelectionManager) obj3;
                    Modifier onKeyEvent = KeyEventType.onKeyEvent(SuspendingPointerInputFilterKt.pointerInput(FocusableKt.focusable(FocusTraversalKt.onFocusChanged(FocusTraversalKt.focusRequester(LayoutIdKt.onGloballyPositioned(selectionManager.getHasFocus() ? SuspendingPointerInputFilterKt.pointerInput(modifier, unit, new SelectionManager$onClearSelectionRequested$1(selectionManager, new SelectionManager.AnonymousClass5(selectionManager, i3), null)) : modifier, new SelectionManager.AnonymousClass1(selectionManager, 4)), selectionManager.focusRequester), new SelectionManager.AnonymousClass1(selectionManager, i2)), true, null), 8675309, new SelectionGesturesKt$updateSelectionTouchMode$1(new SelectionManager.AnonymousClass1(selectionManager, i), null)), new SelectionManager.AnonymousClass1(selectionManager, 7));
                    if (selectionManager.getDraggingHandle() != null && selectionManager.isInTouchMode()) {
                        Selection selection = selectionManager.getSelection();
                        if (!(selection != null ? Intrinsics.areEqual(selection.start, selection.end) : true)) {
                            SemanticsPropertyKey semanticsPropertyKey = Magnifier_androidKt.MagnifierPositionInRoot;
                            modifier = Actual_jvmKt.composed(modifier, new TextFieldSizeKt$textFieldMinSize$1(i2, selectionManager));
                        }
                    }
                    SimpleLayoutKt.SimpleLayout(((Modifier) obj5).then(onKeyEvent.then(modifier)), ThreadMap_jvmKt.rememberComposableLambda(1375295262, new MaterialThemeKt$MaterialTheme$1((ComposableLambdaImpl) obj4, selectionManager, 8), composerImpl3), composerImpl3, 48);
                }
                return unit;
            case OffsetKt.Right /* 5 */:
                ComposerImpl composerImpl4 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl4.getSkipping()) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    Modifier m94paddingqDBjuR0$default = OffsetKt.m94paddingqDBjuR0$default(RowScopeInstance.INSTANCE.weight(modifier, 1.0f, true), ((Function2) obj5) != null ? MenuKt.DropdownMenuItemHorizontalPadding : 0, 0.0f, ((Function2) obj3) != null ? MenuKt.DropdownMenuItemHorizontalPadding : 0, 0.0f, 10);
                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                    int i9 = composerImpl4.compoundKeyHash;
                    PersistentCompositionLocalMap currentCompositionLocalScope2 = composerImpl4.currentCompositionLocalScope();
                    Modifier materializeModifier2 = Actual_jvmKt.materializeModifier(composerImpl4, m94paddingqDBjuR0$default);
                    ComposeUiNode.Companion.getClass();
                    LayoutNode$Companion$Constructor$1 layoutNode$Companion$Constructor$12 = ComposeUiNode.Companion.Constructor;
                    composerImpl4.startReusableNode();
                    if (composerImpl4.inserting) {
                        composerImpl4.createNode(layoutNode$Companion$Constructor$12);
                    } else {
                        composerImpl4.useNode();
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl4, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    AnchoredGroupPath.m237setimpl(composerImpl4, currentCompositionLocalScope2, ComposeUiNode.Companion.SetResolvedCompositionLocals);
                    ComposeUiNode$Companion$SetModifier$1 composeUiNode$Companion$SetModifier$12 = ComposeUiNode.Companion.SetCompositeKeyHash;
                    if (composerImpl4.inserting || !Intrinsics.areEqual(composerImpl4.rememberedValue(), Integer.valueOf(i9))) {
                        Scale$$ExternalSyntheticOutline0.m(i9, composerImpl4, i9, composeUiNode$Companion$SetModifier$12);
                    }
                    AnchoredGroupPath.m237setimpl(composerImpl4, materializeModifier2, ComposeUiNode.Companion.SetModifier);
                    ((ComposableLambdaImpl) obj4).invoke(composerImpl4, 0);
                    composerImpl4.end(true);
                }
                return unit;
            default:
                ComposerImpl composerImpl5 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl5.getSkipping()) {
                    composerImpl5.skipToGroupEnd();
                } else {
                    CompositionLocalsKt.ProvideCommonCompositionLocals((AndroidComposeView) obj5, (AndroidUriHandler) obj3, (ComposableLambdaImpl) obj4, composerImpl5, 0);
                }
                return unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MenuKt$DropdownMenuContent$2(Object obj, Object obj2, Object obj3, int i) {
        super(2);
        this.$r8$classId = i;
        this.$modifier = obj;
        this.$scrollState = obj2;
        this.$content = obj3;
    }
}
