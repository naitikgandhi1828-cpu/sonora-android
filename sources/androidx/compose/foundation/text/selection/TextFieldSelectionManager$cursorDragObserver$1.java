package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.HandleState;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.material3.FabPlacement;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.PlatformHapticFeedback;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.TextFieldValue;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TextFieldSelectionManager$cursorDragObserver$1 implements TextDragObserver {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ TextFieldSelectionManager this$0;

    public /* synthetic */ TextFieldSelectionManager$cursorDragObserver$1(TextFieldSelectionManager textFieldSelectionManager, int i) {
        this.$r8$classId = i;
        this.this$0 = textFieldSelectionManager;
    }

    private final void onCancel$androidx$compose$foundation$text$selection$TextFieldSelectionManager$cursorDragObserver$1() {
    }

    /* renamed from: onDown-k-4lQ0M$androidx$compose$foundation$text$selection$TextFieldSelectionManager$cursorDragObserver$1, reason: not valid java name */
    private final void m187xa87c03b2() {
    }

    /* renamed from: onDown-k-4lQ0M$androidx$compose$foundation$text$selection$TextFieldSelectionManager$touchSelectionObserver$1, reason: not valid java name */
    private final void m188x3058e8d5() {
    }

    private final void onUp$androidx$compose$foundation$text$selection$TextFieldSelectionManager$touchSelectionObserver$1() {
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    public final void onCancel() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                break;
            default:
                onEnd();
                break;
        }
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    /* renamed from: onDown-k-4lQ0M */
    public final void mo139onDownk4lQ0M() {
        int i = this.$r8$classId;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // androidx.compose.foundation.text.TextDragObserver
    /* renamed from: onDrag-k-4lQ0M */
    public final void mo140onDragk4lQ0M(long j) {
        TextLayoutResultProxy layoutResult;
        HapticFeedback hapticFeedback;
        TextLayoutResultProxy layoutResult2;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                TextFieldSelectionManager textFieldSelectionManager = this.this$0;
                textFieldSelectionManager.dragTotalDistance = Offset.m285plusMKHz9U(textFieldSelectionManager.dragTotalDistance, j);
                LegacyTextFieldState legacyTextFieldState = textFieldSelectionManager.state;
                if (legacyTextFieldState != null && (layoutResult = legacyTextFieldState.getLayoutResult()) != null) {
                    textFieldSelectionManager.currentDragPosition$delegate.setValue(new Offset(Offset.m285plusMKHz9U(textFieldSelectionManager.dragBeginPosition, textFieldSelectionManager.dragTotalDistance)));
                    FabPlacement fabPlacement = textFieldSelectionManager.offsetMapping;
                    Offset m185getCurrentDragPosition_m7T9E = textFieldSelectionManager.m185getCurrentDragPosition_m7T9E();
                    Intrinsics.checkNotNull(m185getCurrentDragPosition_m7T9E);
                    int m143getOffsetForPosition3MmeM6k = layoutResult.m143getOffsetForPosition3MmeM6k(m185getCurrentDragPosition_m7T9E.packedValue, true);
                    fabPlacement.transformedToOriginal(m143getOffsetForPosition3MmeM6k);
                    long TextRange = TextRangeKt.TextRange(m143getOffsetForPosition3MmeM6k, m143getOffsetForPosition3MmeM6k);
                    if (!TextRange.m520equalsimpl0(TextRange, textFieldSelectionManager.getValue$foundation_release().selection)) {
                        LegacyTextFieldState legacyTextFieldState2 = textFieldSelectionManager.state;
                        if ((legacyTextFieldState2 == null || ((Boolean) legacyTextFieldState2.isInTouchMode$delegate.getValue()).booleanValue()) && (hapticFeedback = textFieldSelectionManager.hapticFeedBack) != null) {
                            ((PlatformHapticFeedback) hapticFeedback).m398performHapticFeedbackCdsT49E();
                        }
                        textFieldSelectionManager.onValueChange.invoke(TextFieldSelectionManager.m183createTextFieldValueFDrldGo(textFieldSelectionManager.getValue$foundation_release().annotatedString, TextRange));
                        break;
                    }
                }
                break;
            default:
                TextFieldSelectionManager textFieldSelectionManager2 = this.this$0;
                if (textFieldSelectionManager2.getEnabled() && textFieldSelectionManager2.getValue$foundation_release().annotatedString.text.length() != 0) {
                    textFieldSelectionManager2.dragTotalDistance = Offset.m285plusMKHz9U(textFieldSelectionManager2.dragTotalDistance, j);
                    LegacyTextFieldState legacyTextFieldState3 = textFieldSelectionManager2.state;
                    if (legacyTextFieldState3 != null && (layoutResult2 = legacyTextFieldState3.getLayoutResult()) != null) {
                        textFieldSelectionManager2.currentDragPosition$delegate.setValue(new Offset(Offset.m285plusMKHz9U(textFieldSelectionManager2.dragBeginPosition, textFieldSelectionManager2.dragTotalDistance)));
                        Integer num = textFieldSelectionManager2.dragBeginOffsetInText;
                        SelectionAdjustment$Companion$$ExternalSyntheticLambda0 selectionAdjustment$Companion$$ExternalSyntheticLambda0 = SelectionAdjustment$Companion.Word;
                        if (num == null) {
                            Offset m185getCurrentDragPosition_m7T9E2 = textFieldSelectionManager2.m185getCurrentDragPosition_m7T9E();
                            Intrinsics.checkNotNull(m185getCurrentDragPosition_m7T9E2);
                            if (!layoutResult2.m144isPositionOnTextk4lQ0M(m185getCurrentDragPosition_m7T9E2.packedValue)) {
                                FabPlacement fabPlacement2 = textFieldSelectionManager2.offsetMapping;
                                int m143getOffsetForPosition3MmeM6k2 = layoutResult2.m143getOffsetForPosition3MmeM6k(textFieldSelectionManager2.dragBeginPosition, true);
                                fabPlacement2.transformedToOriginal(m143getOffsetForPosition3MmeM6k2);
                                FabPlacement fabPlacement3 = textFieldSelectionManager2.offsetMapping;
                                Offset m185getCurrentDragPosition_m7T9E3 = textFieldSelectionManager2.m185getCurrentDragPosition_m7T9E();
                                Intrinsics.checkNotNull(m185getCurrentDragPosition_m7T9E3);
                                int m143getOffsetForPosition3MmeM6k3 = layoutResult2.m143getOffsetForPosition3MmeM6k(m185getCurrentDragPosition_m7T9E3.packedValue, true);
                                fabPlacement3.transformedToOriginal(m143getOffsetForPosition3MmeM6k3);
                                if (m143getOffsetForPosition3MmeM6k2 == m143getOffsetForPosition3MmeM6k3) {
                                    selectionAdjustment$Companion$$ExternalSyntheticLambda0 = SelectionAdjustment$Companion.None;
                                }
                                TextFieldValue value$foundation_release = textFieldSelectionManager2.getValue$foundation_release();
                                Offset m185getCurrentDragPosition_m7T9E4 = textFieldSelectionManager2.m185getCurrentDragPosition_m7T9E();
                                Intrinsics.checkNotNull(m185getCurrentDragPosition_m7T9E4);
                                TextFieldSelectionManager.m182access$updateSelection8UEBfa8(textFieldSelectionManager2, value$foundation_release, m185getCurrentDragPosition_m7T9E4.packedValue, false, false, selectionAdjustment$Companion$$ExternalSyntheticLambda0, true);
                                int i = TextRange.$r8$clinit;
                            }
                        }
                        Integer num2 = textFieldSelectionManager2.dragBeginOffsetInText;
                        int intValue = num2 != null ? num2.intValue() : layoutResult2.m143getOffsetForPosition3MmeM6k(textFieldSelectionManager2.dragBeginPosition, false);
                        Offset m185getCurrentDragPosition_m7T9E5 = textFieldSelectionManager2.m185getCurrentDragPosition_m7T9E();
                        Intrinsics.checkNotNull(m185getCurrentDragPosition_m7T9E5);
                        int m143getOffsetForPosition3MmeM6k4 = layoutResult2.m143getOffsetForPosition3MmeM6k(m185getCurrentDragPosition_m7T9E5.packedValue, false);
                        if (textFieldSelectionManager2.dragBeginOffsetInText != null || intValue != m143getOffsetForPosition3MmeM6k4) {
                            TextFieldValue value$foundation_release2 = textFieldSelectionManager2.getValue$foundation_release();
                            Offset m185getCurrentDragPosition_m7T9E6 = textFieldSelectionManager2.m185getCurrentDragPosition_m7T9E();
                            Intrinsics.checkNotNull(m185getCurrentDragPosition_m7T9E6);
                            TextFieldSelectionManager.m182access$updateSelection8UEBfa8(textFieldSelectionManager2, value$foundation_release2, m185getCurrentDragPosition_m7T9E6.packedValue, false, false, selectionAdjustment$Companion$$ExternalSyntheticLambda0, true);
                            int i2 = TextRange.$r8$clinit;
                        }
                    }
                    textFieldSelectionManager2.updateFloatingToolbar(false);
                    break;
                }
                break;
        }
    }

    public void onEnd() {
        TextFieldSelectionManager textFieldSelectionManager = this.this$0;
        textFieldSelectionManager.draggingHandle$delegate.setValue(null);
        textFieldSelectionManager.currentDragPosition$delegate.setValue(null);
        textFieldSelectionManager.updateFloatingToolbar(true);
        textFieldSelectionManager.dragBeginOffsetInText = null;
        boolean m521getCollapsedimpl = TextRange.m521getCollapsedimpl(textFieldSelectionManager.getValue$foundation_release().selection);
        textFieldSelectionManager.setHandleState(m521getCollapsedimpl ? HandleState.Cursor : HandleState.Selection);
        LegacyTextFieldState legacyTextFieldState = textFieldSelectionManager.state;
        if (legacyTextFieldState != null) {
            legacyTextFieldState.showSelectionHandleStart$delegate.setValue(Boolean.valueOf(!m521getCollapsedimpl && SimpleLayoutKt.isSelectionHandleInVisibleBound(textFieldSelectionManager, true)));
        }
        LegacyTextFieldState legacyTextFieldState2 = textFieldSelectionManager.state;
        if (legacyTextFieldState2 != null) {
            legacyTextFieldState2.showSelectionHandleEnd$delegate.setValue(Boolean.valueOf(!m521getCollapsedimpl && SimpleLayoutKt.isSelectionHandleInVisibleBound(textFieldSelectionManager, false)));
        }
        LegacyTextFieldState legacyTextFieldState3 = textFieldSelectionManager.state;
        if (legacyTextFieldState3 == null) {
            return;
        }
        legacyTextFieldState3.showCursorHandle$delegate.setValue(Boolean.valueOf(m521getCollapsedimpl && SimpleLayoutKt.isSelectionHandleInVisibleBound(textFieldSelectionManager, true)));
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // androidx.compose.foundation.text.TextDragObserver
    /* renamed from: onStart-k-4lQ0M */
    public final void mo141onStartk4lQ0M(long j) {
        TextLayoutResultProxy layoutResult;
        TextLayoutResultProxy layoutResult2;
        TextLayoutResultProxy layoutResult3;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                TextFieldSelectionManager textFieldSelectionManager = this.this$0;
                long m173getAdjustedCoordinatesk4lQ0M = SelectionHandlesKt.m173getAdjustedCoordinatesk4lQ0M(textFieldSelectionManager.m186getHandlePositiontuRUvjQ$foundation_release(true));
                LegacyTextFieldState legacyTextFieldState = textFieldSelectionManager.state;
                if (legacyTextFieldState != null && (layoutResult = legacyTextFieldState.getLayoutResult()) != null) {
                    long m146translateInnerToDecorationCoordinatesMKHz9U$foundation_release = layoutResult.m146translateInnerToDecorationCoordinatesMKHz9U$foundation_release(m173getAdjustedCoordinatesk4lQ0M);
                    textFieldSelectionManager.dragBeginPosition = m146translateInnerToDecorationCoordinatesMKHz9U$foundation_release;
                    textFieldSelectionManager.currentDragPosition$delegate.setValue(new Offset(m146translateInnerToDecorationCoordinatesMKHz9U$foundation_release));
                    textFieldSelectionManager.dragTotalDistance = 0L;
                    textFieldSelectionManager.draggingHandle$delegate.setValue(Handle.Cursor);
                    textFieldSelectionManager.updateFloatingToolbar(false);
                    break;
                }
                break;
            default:
                TextFieldSelectionManager textFieldSelectionManager2 = this.this$0;
                if (textFieldSelectionManager2.getEnabled()) {
                    ParcelableSnapshotMutableState parcelableSnapshotMutableState = textFieldSelectionManager2.draggingHandle$delegate;
                    if (((Handle) parcelableSnapshotMutableState.getValue()) == null) {
                        parcelableSnapshotMutableState.setValue(Handle.SelectionEnd);
                        textFieldSelectionManager2.previousRawDragOffset = -1;
                        textFieldSelectionManager2.hideSelectionToolbar$foundation_release();
                        LegacyTextFieldState legacyTextFieldState2 = textFieldSelectionManager2.state;
                        if (legacyTextFieldState2 == null || (layoutResult3 = legacyTextFieldState2.getLayoutResult()) == null || !layoutResult3.m144isPositionOnTextk4lQ0M(j)) {
                            LegacyTextFieldState legacyTextFieldState3 = textFieldSelectionManager2.state;
                            if (legacyTextFieldState3 != null && (layoutResult2 = legacyTextFieldState3.getLayoutResult()) != null) {
                                int m143getOffsetForPosition3MmeM6k = layoutResult2.m143getOffsetForPosition3MmeM6k(j, true);
                                textFieldSelectionManager2.offsetMapping.transformedToOriginal(m143getOffsetForPosition3MmeM6k);
                                TextFieldValue m183createTextFieldValueFDrldGo = TextFieldSelectionManager.m183createTextFieldValueFDrldGo(textFieldSelectionManager2.getValue$foundation_release().annotatedString, TextRangeKt.TextRange(m143getOffsetForPosition3MmeM6k, m143getOffsetForPosition3MmeM6k));
                                textFieldSelectionManager2.enterSelectionMode$foundation_release(false);
                                HapticFeedback hapticFeedback = textFieldSelectionManager2.hapticFeedBack;
                                if (hapticFeedback != null) {
                                    ((PlatformHapticFeedback) hapticFeedback).m398performHapticFeedbackCdsT49E();
                                }
                                textFieldSelectionManager2.onValueChange.invoke(m183createTextFieldValueFDrldGo);
                            }
                        } else if (textFieldSelectionManager2.getValue$foundation_release().annotatedString.text.length() != 0) {
                            textFieldSelectionManager2.enterSelectionMode$foundation_release(false);
                            textFieldSelectionManager2.dragBeginOffsetInText = Integer.valueOf((int) (TextFieldSelectionManager.m182access$updateSelection8UEBfa8(textFieldSelectionManager2, TextFieldValue.m547copy3r_uNRQ$default(textFieldSelectionManager2.getValue$foundation_release(), null, TextRange.Zero, 5), j, true, false, SelectionAdjustment$Companion.Word, true) >> 32));
                        }
                        textFieldSelectionManager2.setHandleState(HandleState.None);
                        textFieldSelectionManager2.dragBeginPosition = j;
                        textFieldSelectionManager2.currentDragPosition$delegate.setValue(new Offset(j));
                        textFieldSelectionManager2.dragTotalDistance = 0L;
                        break;
                    }
                }
                break;
        }
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    public final void onStop() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                TextFieldSelectionManager textFieldSelectionManager = this.this$0;
                textFieldSelectionManager.draggingHandle$delegate.setValue(null);
                textFieldSelectionManager.currentDragPosition$delegate.setValue(null);
                break;
            default:
                onEnd();
                break;
        }
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    public final void onUp() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                TextFieldSelectionManager textFieldSelectionManager = this.this$0;
                textFieldSelectionManager.draggingHandle$delegate.setValue(null);
                textFieldSelectionManager.currentDragPosition$delegate.setValue(null);
                break;
        }
    }
}
