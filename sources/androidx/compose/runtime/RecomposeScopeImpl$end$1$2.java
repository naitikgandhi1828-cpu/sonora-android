package androidx.compose.runtime;

import androidx.collection.MutableObjectIntMap;
import androidx.collection.MutableScatterMap;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ScrollingLayoutNode;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.text.TextFieldKeyInput;
import androidx.compose.foundation.text.TextFieldKeyInput$process$2$3;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.foundation.text.UndoManager;
import androidx.compose.foundation.text.selection.TextFieldPreparedSelection;
import androidx.compose.foundation.text.selection.TextPreparedSelectionState;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.CommitTextCommand;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.loader.app.LoaderManagerImpl;
import coil.size.Dimension;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$BooleanRef;

/* loaded from: classes.dex */
public final class RecomposeScopeImpl$end$1$2 extends Lambda implements Function1 {
    public final /* synthetic */ Object $instances;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ int $token;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecomposeScopeImpl$end$1$2(int i, TextFieldKeyInput textFieldKeyInput, Ref$BooleanRef ref$BooleanRef) {
        super(1);
        this.$r8$classId = 2;
        this.$token = i;
        this.this$0 = textFieldKeyInput;
        this.$instances = ref$BooleanRef;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:271:0x05af  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        Composition composition;
        int i;
        int i2;
        Composition composition2;
        int i3;
        int i4;
        Integer previousWordOffset;
        Integer nextWordOffset;
        Integer nextWordOffset2;
        Integer previousWordOffset2;
        TextLayoutResult textLayoutResult;
        TextLayoutResult textLayoutResult2;
        TextLayoutResultProxy textLayoutResultProxy;
        TextLayoutResultProxy textLayoutResultProxy2;
        TextLayoutResult textLayoutResult3;
        TextLayoutResult textLayoutResult4;
        TextLayoutResultProxy textLayoutResultProxy3;
        TextLayoutResultProxy textLayoutResultProxy4;
        Integer nextWordOffset3;
        Integer previousWordOffset3;
        Integer previousWordOffset4;
        Integer nextWordOffset4;
        LoaderManagerImpl loaderManagerImpl;
        Unit unit = Unit.INSTANCE;
        Object obj2 = this.$instances;
        int i5 = 3;
        Object obj3 = this.this$0;
        int i6 = 0;
        int i7 = this.$token;
        int i8 = 1;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Composition composition3 = (Composition) obj;
                RecomposeScopeImpl recomposeScopeImpl = (RecomposeScopeImpl) obj3;
                if (recomposeScopeImpl.currentToken == i7) {
                    MutableObjectIntMap mutableObjectIntMap = (MutableObjectIntMap) obj2;
                    if (Intrinsics.areEqual(mutableObjectIntMap, recomposeScopeImpl.trackedInstances) && (composition3 instanceof CompositionImpl)) {
                        long[] jArr = mutableObjectIntMap.metadata;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i9 = 0;
                            while (true) {
                                long j = jArr[i9];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i10 = 8;
                                    int i11 = 8 - ((~(i9 - length)) >>> 31);
                                    int i12 = i6;
                                    while (i12 < i11) {
                                        if ((j & 255) < 128) {
                                            int i13 = (i9 << 3) + i12;
                                            Object obj4 = mutableObjectIntMap.keys[i13];
                                            boolean z = mutableObjectIntMap.values[i13] != i7;
                                            if (z) {
                                                CompositionImpl compositionImpl = (CompositionImpl) composition3;
                                                composition2 = composition3;
                                                compositionImpl.observations.remove(obj4, recomposeScopeImpl);
                                                if (obj4 instanceof DerivedSnapshotState) {
                                                    DerivedSnapshotState derivedSnapshotState = (DerivedSnapshotState) obj4;
                                                    i3 = i7;
                                                    if (!((MutableScatterMap) compositionImpl.observations.impl).containsKey(derivedSnapshotState)) {
                                                        compositionImpl.derivedStates.removeScope(derivedSnapshotState);
                                                    }
                                                    MutableScatterMap mutableScatterMap = recomposeScopeImpl.trackedDependencies;
                                                    if (mutableScatterMap != null) {
                                                        mutableScatterMap.remove(obj4);
                                                    }
                                                    if (z) {
                                                        mutableObjectIntMap.removeValueAt(i13);
                                                    }
                                                    i4 = 8;
                                                }
                                            } else {
                                                composition2 = composition3;
                                            }
                                            i3 = i7;
                                            if (z) {
                                            }
                                            i4 = 8;
                                        } else {
                                            composition2 = composition3;
                                            i3 = i7;
                                            i4 = i10;
                                        }
                                        j >>= i4;
                                        i12++;
                                        i10 = i4;
                                        i8 = 1;
                                        i7 = i3;
                                        composition3 = composition2;
                                    }
                                    composition = composition3;
                                    i = i7;
                                    i2 = i8;
                                    if (i11 != i10) {
                                        break;
                                    }
                                } else {
                                    composition = composition3;
                                    i = i7;
                                    i2 = i8;
                                }
                                if (i9 == length) {
                                    break;
                                } else {
                                    i9 += i2;
                                    composition3 = composition;
                                    i8 = i2;
                                    i7 = i;
                                    i6 = 0;
                                }
                            }
                        }
                    }
                }
                break;
            case 1:
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                ScrollingLayoutNode scrollingLayoutNode = (ScrollingLayoutNode) obj3;
                int coerceIn = Collections.coerceIn(scrollingLayoutNode.scrollerState.value$delegate.getIntValue(), 0, i7);
                int i14 = scrollingLayoutNode.isReversed ? coerceIn - i7 : -coerceIn;
                boolean z2 = scrollingLayoutNode.isVertical;
                int i15 = z2 ? 0 : i14;
                if (!z2) {
                    i14 = 0;
                }
                placementScope.motionFrameOfReferencePlacement = true;
                Placeable.PlacementScope.placeRelativeWithLayer$default(placementScope, (Placeable) obj2, i15, i14);
                placementScope.motionFrameOfReferencePlacement = false;
                break;
            default:
                TextFieldPreparedSelection textFieldPreparedSelection = (TextFieldPreparedSelection) obj;
                TextFieldValue textFieldValue = null;
                TextFieldKeyInput textFieldKeyInput = (TextFieldKeyInput) obj3;
                switch (Transition$$ExternalSyntheticOutline0.ordinal(i7)) {
                    case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                        textFieldPreparedSelection.state.cachedX = null;
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0) {
                            if (!TextRange.m521getCollapsedimpl(textFieldPreparedSelection.selection)) {
                                if (!textFieldPreparedSelection.isLtr()) {
                                    int m523getMaximpl = TextRange.m523getMaximpl(textFieldPreparedSelection.selection);
                                    textFieldPreparedSelection.setSelection(m523getMaximpl, m523getMaximpl);
                                    break;
                                } else {
                                    int m524getMinimpl = TextRange.m524getMinimpl(textFieldPreparedSelection.selection);
                                    textFieldPreparedSelection.setSelection(m524getMinimpl, m524getMinimpl);
                                    break;
                                }
                            } else {
                                textFieldPreparedSelection.moveCursorLeft();
                                break;
                            }
                        }
                        break;
                    case 1:
                        textFieldPreparedSelection.state.cachedX = null;
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0) {
                            if (!TextRange.m521getCollapsedimpl(textFieldPreparedSelection.selection)) {
                                if (!textFieldPreparedSelection.isLtr()) {
                                    int m524getMinimpl2 = TextRange.m524getMinimpl(textFieldPreparedSelection.selection);
                                    textFieldPreparedSelection.setSelection(m524getMinimpl2, m524getMinimpl2);
                                    break;
                                } else {
                                    int m523getMaximpl2 = TextRange.m523getMaximpl(textFieldPreparedSelection.selection);
                                    textFieldPreparedSelection.setSelection(m523getMaximpl2, m523getMaximpl2);
                                    break;
                                }
                            } else {
                                textFieldPreparedSelection.moveCursorRight();
                                break;
                            }
                        }
                        break;
                    case 2:
                        TextPreparedSelectionState textPreparedSelectionState = textFieldPreparedSelection.state;
                        textPreparedSelectionState.cachedX = null;
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0) {
                            if (!textFieldPreparedSelection.isLtr()) {
                                textPreparedSelectionState.cachedX = null;
                                if (textFieldPreparedSelection.annotatedString.text.length() > 0 && (previousWordOffset = textFieldPreparedSelection.getPreviousWordOffset()) != null) {
                                    int intValue = previousWordOffset.intValue();
                                    textFieldPreparedSelection.setSelection(intValue, intValue);
                                    break;
                                }
                            } else {
                                textPreparedSelectionState.cachedX = null;
                                if (textFieldPreparedSelection.annotatedString.text.length() > 0 && (nextWordOffset = textFieldPreparedSelection.getNextWordOffset()) != null) {
                                    int intValue2 = nextWordOffset.intValue();
                                    textFieldPreparedSelection.setSelection(intValue2, intValue2);
                                    break;
                                }
                            }
                        }
                        break;
                    case 3:
                        TextPreparedSelectionState textPreparedSelectionState2 = textFieldPreparedSelection.state;
                        textPreparedSelectionState2.cachedX = null;
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0) {
                            if (!textFieldPreparedSelection.isLtr()) {
                                textPreparedSelectionState2.cachedX = null;
                                if (textFieldPreparedSelection.annotatedString.text.length() > 0 && (nextWordOffset2 = textFieldPreparedSelection.getNextWordOffset()) != null) {
                                    int intValue3 = nextWordOffset2.intValue();
                                    textFieldPreparedSelection.setSelection(intValue3, intValue3);
                                    break;
                                }
                            } else {
                                textPreparedSelectionState2.cachedX = null;
                                if (textFieldPreparedSelection.annotatedString.text.length() > 0 && (previousWordOffset2 = textFieldPreparedSelection.getPreviousWordOffset()) != null) {
                                    int intValue4 = previousWordOffset2.intValue();
                                    textFieldPreparedSelection.setSelection(intValue4, intValue4);
                                    break;
                                }
                            }
                        }
                        break;
                    case 4:
                        textFieldPreparedSelection.moveCursorNextByParagraph();
                        break;
                    case OffsetKt.Right /* 5 */:
                        textFieldPreparedSelection.moveCursorPrevByParagraph();
                        break;
                    case OffsetKt.End /* 6 */:
                        textFieldPreparedSelection.moveCursorToLineStart();
                        break;
                    case 7:
                        textFieldPreparedSelection.moveCursorToLineEnd();
                        break;
                    case 8:
                        textFieldPreparedSelection.state.cachedX = null;
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0) {
                            if (!textFieldPreparedSelection.isLtr()) {
                                textFieldPreparedSelection.moveCursorToLineEnd();
                                break;
                            } else {
                                textFieldPreparedSelection.moveCursorToLineStart();
                                break;
                            }
                        }
                        break;
                    case OffsetKt.Start /* 9 */:
                        textFieldPreparedSelection.state.cachedX = null;
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0) {
                            if (!textFieldPreparedSelection.isLtr()) {
                                textFieldPreparedSelection.moveCursorToLineStart();
                                break;
                            } else {
                                textFieldPreparedSelection.moveCursorToLineEnd();
                                break;
                            }
                        }
                        break;
                    case OffsetKt.Left /* 10 */:
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0 && (textLayoutResult = textFieldPreparedSelection.layoutResult) != null) {
                            int jumpByLinesOffset = textFieldPreparedSelection.jumpByLinesOffset(textLayoutResult, -1);
                            textFieldPreparedSelection.setSelection(jumpByLinesOffset, jumpByLinesOffset);
                            break;
                        }
                        break;
                    case 11:
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0 && (textLayoutResult2 = textFieldPreparedSelection.layoutResult) != null) {
                            int jumpByLinesOffset2 = textFieldPreparedSelection.jumpByLinesOffset(textLayoutResult2, 1);
                            textFieldPreparedSelection.setSelection(jumpByLinesOffset2, jumpByLinesOffset2);
                            break;
                        }
                        break;
                    case 12:
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0 && (textLayoutResultProxy = textFieldPreparedSelection.layoutResultProxy) != null) {
                            int jumpByPagesOffset = textFieldPreparedSelection.jumpByPagesOffset(textLayoutResultProxy, -1);
                            textFieldPreparedSelection.setSelection(jumpByPagesOffset, jumpByPagesOffset);
                            break;
                        }
                        break;
                    case 13:
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0 && (textLayoutResultProxy2 = textFieldPreparedSelection.layoutResultProxy) != null) {
                            int jumpByPagesOffset2 = textFieldPreparedSelection.jumpByPagesOffset(textLayoutResultProxy2, 1);
                            textFieldPreparedSelection.setSelection(jumpByPagesOffset2, jumpByPagesOffset2);
                            break;
                        }
                        break;
                    case 14:
                        textFieldPreparedSelection.state.cachedX = null;
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0) {
                            textFieldPreparedSelection.setSelection(0, 0);
                            break;
                        }
                        break;
                    case OffsetKt.Horizontal /* 15 */:
                        textFieldPreparedSelection.state.cachedX = null;
                        AnnotatedString annotatedString = textFieldPreparedSelection.annotatedString;
                        if (annotatedString.text.length() > 0) {
                            int length2 = annotatedString.text.length();
                            textFieldPreparedSelection.setSelection(length2, length2);
                            break;
                        }
                        break;
                    case 16:
                        textFieldKeyInput.selectionManager.copy$foundation_release(false);
                        break;
                    case 17:
                        textFieldKeyInput.selectionManager.paste$foundation_release();
                        break;
                    case 18:
                        textFieldKeyInput.selectionManager.cut$foundation_release();
                        break;
                    case 19:
                        List deleteIfSelectedOr = textFieldPreparedSelection.deleteIfSelectedOr(TextFieldKeyInput$process$2$3.INSTANCE);
                        if (deleteIfSelectedOr != null) {
                            textFieldKeyInput.apply(deleteIfSelectedOr);
                            break;
                        }
                        break;
                    case 20:
                        List deleteIfSelectedOr2 = textFieldPreparedSelection.deleteIfSelectedOr(TextFieldKeyInput$process$2$3.INSTANCE$7);
                        if (deleteIfSelectedOr2 != null) {
                            textFieldKeyInput.apply(deleteIfSelectedOr2);
                            break;
                        }
                        break;
                    case 21:
                        List deleteIfSelectedOr3 = textFieldPreparedSelection.deleteIfSelectedOr(TextFieldKeyInput$process$2$3.INSTANCE$8);
                        if (deleteIfSelectedOr3 != null) {
                            textFieldKeyInput.apply(deleteIfSelectedOr3);
                            break;
                        }
                        break;
                    case 22:
                        List deleteIfSelectedOr4 = textFieldPreparedSelection.deleteIfSelectedOr(TextFieldKeyInput$process$2$3.INSTANCE$9);
                        if (deleteIfSelectedOr4 != null) {
                            textFieldKeyInput.apply(deleteIfSelectedOr4);
                            break;
                        }
                        break;
                    case 23:
                        List deleteIfSelectedOr5 = textFieldPreparedSelection.deleteIfSelectedOr(TextFieldKeyInput$process$2$3.INSTANCE$10);
                        if (deleteIfSelectedOr5 != null) {
                            textFieldKeyInput.apply(deleteIfSelectedOr5);
                            break;
                        }
                        break;
                    case 24:
                        List deleteIfSelectedOr6 = textFieldPreparedSelection.deleteIfSelectedOr(TextFieldKeyInput$process$2$3.INSTANCE$11);
                        if (deleteIfSelectedOr6 != null) {
                            textFieldKeyInput.apply(deleteIfSelectedOr6);
                            break;
                        }
                        break;
                    case 25:
                        textFieldPreparedSelection.state.cachedX = null;
                        AnnotatedString annotatedString2 = textFieldPreparedSelection.annotatedString;
                        if (annotatedString2.text.length() > 0) {
                            textFieldPreparedSelection.setSelection(0, annotatedString2.text.length());
                            break;
                        }
                        break;
                    case 26:
                        textFieldPreparedSelection.moveCursorLeft();
                        textFieldPreparedSelection.selectMovement();
                        break;
                    case 27:
                        textFieldPreparedSelection.moveCursorRight();
                        textFieldPreparedSelection.selectMovement();
                        break;
                    case 28:
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0 && (textLayoutResult3 = textFieldPreparedSelection.layoutResult) != null) {
                            int jumpByLinesOffset3 = textFieldPreparedSelection.jumpByLinesOffset(textLayoutResult3, -1);
                            textFieldPreparedSelection.setSelection(jumpByLinesOffset3, jumpByLinesOffset3);
                        }
                        textFieldPreparedSelection.selectMovement();
                        break;
                    case 29:
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0 && (textLayoutResult4 = textFieldPreparedSelection.layoutResult) != null) {
                            int jumpByLinesOffset4 = textFieldPreparedSelection.jumpByLinesOffset(textLayoutResult4, 1);
                            textFieldPreparedSelection.setSelection(jumpByLinesOffset4, jumpByLinesOffset4);
                        }
                        textFieldPreparedSelection.selectMovement();
                        break;
                    case 30:
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0 && (textLayoutResultProxy3 = textFieldPreparedSelection.layoutResultProxy) != null) {
                            int jumpByPagesOffset3 = textFieldPreparedSelection.jumpByPagesOffset(textLayoutResultProxy3, -1);
                            textFieldPreparedSelection.setSelection(jumpByPagesOffset3, jumpByPagesOffset3);
                        }
                        textFieldPreparedSelection.selectMovement();
                        break;
                    case 31:
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0 && (textLayoutResultProxy4 = textFieldPreparedSelection.layoutResultProxy) != null) {
                            int jumpByPagesOffset4 = textFieldPreparedSelection.jumpByPagesOffset(textLayoutResultProxy4, 1);
                            textFieldPreparedSelection.setSelection(jumpByPagesOffset4, jumpByPagesOffset4);
                        }
                        textFieldPreparedSelection.selectMovement();
                        break;
                    case 32:
                        textFieldPreparedSelection.state.cachedX = null;
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0) {
                            textFieldPreparedSelection.setSelection(0, 0);
                        }
                        textFieldPreparedSelection.selectMovement();
                        break;
                    case 33:
                        textFieldPreparedSelection.state.cachedX = null;
                        AnnotatedString annotatedString3 = textFieldPreparedSelection.annotatedString;
                        if (annotatedString3.text.length() > 0) {
                            int length3 = annotatedString3.text.length();
                            textFieldPreparedSelection.setSelection(length3, length3);
                        }
                        textFieldPreparedSelection.selectMovement();
                        break;
                    case 34:
                        TextPreparedSelectionState textPreparedSelectionState3 = textFieldPreparedSelection.state;
                        textPreparedSelectionState3.cachedX = null;
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0) {
                            if (textFieldPreparedSelection.isLtr()) {
                                textPreparedSelectionState3.cachedX = null;
                                if (textFieldPreparedSelection.annotatedString.text.length() > 0 && (previousWordOffset3 = textFieldPreparedSelection.getPreviousWordOffset()) != null) {
                                    int intValue5 = previousWordOffset3.intValue();
                                    textFieldPreparedSelection.setSelection(intValue5, intValue5);
                                }
                            } else {
                                textPreparedSelectionState3.cachedX = null;
                                if (textFieldPreparedSelection.annotatedString.text.length() > 0 && (nextWordOffset3 = textFieldPreparedSelection.getNextWordOffset()) != null) {
                                    int intValue6 = nextWordOffset3.intValue();
                                    textFieldPreparedSelection.setSelection(intValue6, intValue6);
                                }
                            }
                        }
                        textFieldPreparedSelection.selectMovement();
                        break;
                    case 35:
                        TextPreparedSelectionState textPreparedSelectionState4 = textFieldPreparedSelection.state;
                        textPreparedSelectionState4.cachedX = null;
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0) {
                            if (textFieldPreparedSelection.isLtr()) {
                                textPreparedSelectionState4.cachedX = null;
                                if (textFieldPreparedSelection.annotatedString.text.length() > 0 && (nextWordOffset4 = textFieldPreparedSelection.getNextWordOffset()) != null) {
                                    int intValue7 = nextWordOffset4.intValue();
                                    textFieldPreparedSelection.setSelection(intValue7, intValue7);
                                }
                            } else {
                                textPreparedSelectionState4.cachedX = null;
                                if (textFieldPreparedSelection.annotatedString.text.length() > 0 && (previousWordOffset4 = textFieldPreparedSelection.getPreviousWordOffset()) != null) {
                                    int intValue8 = previousWordOffset4.intValue();
                                    textFieldPreparedSelection.setSelection(intValue8, intValue8);
                                }
                            }
                        }
                        textFieldPreparedSelection.selectMovement();
                        break;
                    case 36:
                        textFieldPreparedSelection.moveCursorNextByParagraph();
                        textFieldPreparedSelection.selectMovement();
                        break;
                    case 37:
                        textFieldPreparedSelection.moveCursorPrevByParagraph();
                        textFieldPreparedSelection.selectMovement();
                        break;
                    case 38:
                        textFieldPreparedSelection.moveCursorToLineStart();
                        textFieldPreparedSelection.selectMovement();
                        break;
                    case 39:
                        textFieldPreparedSelection.moveCursorToLineEnd();
                        textFieldPreparedSelection.selectMovement();
                        break;
                    case 40:
                        textFieldPreparedSelection.state.cachedX = null;
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0) {
                            if (textFieldPreparedSelection.isLtr()) {
                                textFieldPreparedSelection.moveCursorToLineStart();
                            } else {
                                textFieldPreparedSelection.moveCursorToLineEnd();
                            }
                        }
                        textFieldPreparedSelection.selectMovement();
                        break;
                    case 41:
                        textFieldPreparedSelection.state.cachedX = null;
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0) {
                            if (textFieldPreparedSelection.isLtr()) {
                                textFieldPreparedSelection.moveCursorToLineEnd();
                            } else {
                                textFieldPreparedSelection.moveCursorToLineStart();
                            }
                        }
                        textFieldPreparedSelection.selectMovement();
                        break;
                    case 42:
                        textFieldPreparedSelection.state.cachedX = null;
                        if (textFieldPreparedSelection.annotatedString.text.length() > 0) {
                            long j2 = textFieldPreparedSelection.selection;
                            int i16 = TextRange.$r8$clinit;
                            int i17 = (int) (j2 & 4294967295L);
                            textFieldPreparedSelection.setSelection(i17, i17);
                            break;
                        }
                        break;
                    case 43:
                        if (!textFieldKeyInput.singleLine) {
                            textFieldKeyInput.apply(Dimension.listOf(new CommitTextCommand("\n", 1)));
                            break;
                        } else {
                            textFieldKeyInput.state.onImeActionPerformed.invoke(new ImeAction(textFieldKeyInput.imeAction));
                            break;
                        }
                    case 44:
                        if (!textFieldKeyInput.singleLine) {
                            textFieldKeyInput.apply(Dimension.listOf(new CommitTextCommand("\t", 1)));
                            break;
                        } else {
                            ((Ref$BooleanRef) obj2).element = false;
                            break;
                        }
                    case 45:
                        UndoManager undoManager = textFieldKeyInput.undoManager;
                        if (undoManager != null) {
                            undoManager.makeSnapshot(TextFieldValue.m547copy3r_uNRQ$default(textFieldPreparedSelection.currentValue, textFieldPreparedSelection.annotatedString, textFieldPreparedSelection.selection, 4));
                        }
                        UndoManager undoManager2 = textFieldKeyInput.undoManager;
                        if (undoManager2 != null) {
                            LoaderManagerImpl loaderManagerImpl2 = undoManager2.undoStack;
                            if (loaderManagerImpl2 != null && (loaderManagerImpl = (LoaderManagerImpl) loaderManagerImpl2.mLifecycleOwner) != null) {
                                undoManager2.undoStack = loaderManagerImpl;
                                undoManager2.storedCharacters -= ((TextFieldValue) loaderManagerImpl2.mLoaderViewModel).annotatedString.text.length();
                                undoManager2.redoStack = new LoaderManagerImpl(undoManager2.redoStack, i5, (TextFieldValue) loaderManagerImpl2.mLoaderViewModel);
                                textFieldValue = (TextFieldValue) loaderManagerImpl.mLoaderViewModel;
                            }
                            if (textFieldValue != null) {
                                textFieldKeyInput.onValueChange.invoke(textFieldValue);
                                break;
                            }
                        }
                        break;
                    case 46:
                        UndoManager undoManager3 = textFieldKeyInput.undoManager;
                        if (undoManager3 != null) {
                            LoaderManagerImpl loaderManagerImpl3 = undoManager3.redoStack;
                            if (loaderManagerImpl3 != null) {
                                undoManager3.redoStack = (LoaderManagerImpl) loaderManagerImpl3.mLifecycleOwner;
                                TextFieldValue textFieldValue2 = (TextFieldValue) loaderManagerImpl3.mLoaderViewModel;
                                undoManager3.undoStack = new LoaderManagerImpl(undoManager3.undoStack, i5, textFieldValue2);
                                undoManager3.storedCharacters = textFieldValue2.annotatedString.text.length() + undoManager3.storedCharacters;
                                textFieldValue = (TextFieldValue) loaderManagerImpl3.mLoaderViewModel;
                            }
                            if (textFieldValue != null) {
                                textFieldKeyInput.onValueChange.invoke(textFieldValue);
                                break;
                            }
                        }
                        break;
                }
        }
        return unit;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RecomposeScopeImpl$end$1$2(Object obj, int i, Object obj2, int i2) {
        super(1);
        this.$r8$classId = i2;
        this.this$0 = obj;
        this.$token = i;
        this.$instances = obj2;
    }
}
