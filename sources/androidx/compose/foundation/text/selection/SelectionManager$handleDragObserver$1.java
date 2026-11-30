package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.media3.extractor.ts.TsUtil;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SelectionManager$handleDragObserver$1 implements TextDragObserver {
    public final /* synthetic */ boolean $isStartHandle;
    public final /* synthetic */ int $r8$classId = 1;
    public final /* synthetic */ Object this$0;

    public SelectionManager$handleDragObserver$1(TextFieldSelectionManager textFieldSelectionManager, boolean z) {
        this.this$0 = textFieldSelectionManager;
        this.$isStartHandle = z;
    }

    private final void onCancel$androidx$compose$foundation$text$selection$TextFieldSelectionManager$handleDragObserver$1() {
    }

    /* renamed from: onStart-k-4lQ0M$androidx$compose$foundation$text$selection$TextFieldSelectionManager$handleDragObserver$1, reason: not valid java name */
    private final void m176x2f80c926(long j) {
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    public final void onCancel() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                SelectionManager selectionManager = (SelectionManager) this.this$0;
                selectionManager.showToolbar = true;
                selectionManager.updateSelectionToolbar();
                selectionManager.draggingHandle$delegate.setValue(null);
                selectionManager.currentDragPosition$delegate.setValue(null);
                break;
        }
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    /* renamed from: onDown-k-4lQ0M */
    public final void mo139onDownk4lQ0M() {
        Selection selection;
        LayoutCoordinates layoutCoordinates;
        TextLayoutResultProxy layoutResult;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                SelectionManager selectionManager = (SelectionManager) this.this$0;
                boolean z = this.$isStartHandle;
                if ((z ? (Offset) selectionManager.startHandlePosition$delegate.getValue() : (Offset) selectionManager.endHandlePosition$delegate.getValue()) != null && (selection = selectionManager.getSelection()) != null) {
                    MultiWidgetSelectionDelegate multiWidgetSelectionDelegate = (MultiWidgetSelectionDelegate) selectionManager.selectionRegistrar._selectableMap.get((z ? selection.start : selection.end).selectableId);
                    if (multiWidgetSelectionDelegate != null && (layoutCoordinates = multiWidgetSelectionDelegate.getLayoutCoordinates()) != null) {
                        long m172getHandlePositiondBAh8RU = multiWidgetSelectionDelegate.m172getHandlePositiondBAh8RU(selection, z);
                        if (!TsUtil.m633isUnspecifiedk4lQ0M(m172getHandlePositiondBAh8RU)) {
                            selectionManager.currentDragPosition$delegate.setValue(new Offset(selectionManager.requireContainerCoordinates$foundation_release().mo421localPositionOfR5De75A(layoutCoordinates, SelectionHandlesKt.m173getAdjustedCoordinatesk4lQ0M(m172getHandlePositiondBAh8RU))));
                            selectionManager.draggingHandle$delegate.setValue(z ? Handle.SelectionStart : Handle.SelectionEnd);
                            selectionManager.showToolbar = false;
                            selectionManager.updateSelectionToolbar();
                            break;
                        }
                    }
                }
                break;
            default:
                boolean z2 = this.$isStartHandle;
                Handle handle = z2 ? Handle.SelectionStart : Handle.SelectionEnd;
                TextFieldSelectionManager textFieldSelectionManager = (TextFieldSelectionManager) this.this$0;
                textFieldSelectionManager.draggingHandle$delegate.setValue(handle);
                long m173getAdjustedCoordinatesk4lQ0M = SelectionHandlesKt.m173getAdjustedCoordinatesk4lQ0M(textFieldSelectionManager.m186getHandlePositiontuRUvjQ$foundation_release(z2));
                LegacyTextFieldState legacyTextFieldState = textFieldSelectionManager.state;
                if (legacyTextFieldState != null && (layoutResult = legacyTextFieldState.getLayoutResult()) != null) {
                    long m146translateInnerToDecorationCoordinatesMKHz9U$foundation_release = layoutResult.m146translateInnerToDecorationCoordinatesMKHz9U$foundation_release(m173getAdjustedCoordinatesk4lQ0M);
                    textFieldSelectionManager.dragBeginPosition = m146translateInnerToDecorationCoordinatesMKHz9U$foundation_release;
                    textFieldSelectionManager.currentDragPosition$delegate.setValue(new Offset(m146translateInnerToDecorationCoordinatesMKHz9U$foundation_release));
                    textFieldSelectionManager.dragTotalDistance = 0L;
                    textFieldSelectionManager.previousRawDragOffset = -1;
                    LegacyTextFieldState legacyTextFieldState2 = textFieldSelectionManager.state;
                    if (legacyTextFieldState2 != null) {
                        legacyTextFieldState2.isInTouchMode$delegate.setValue(Boolean.TRUE);
                    }
                    textFieldSelectionManager.updateFloatingToolbar(false);
                    break;
                }
                break;
        }
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    /* renamed from: onDrag-k-4lQ0M */
    public final void mo140onDragk4lQ0M(long j) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                SelectionManager selectionManager = (SelectionManager) this.this$0;
                if (selectionManager.getDraggingHandle() != null) {
                    ParcelableSnapshotMutableState parcelableSnapshotMutableState = selectionManager.dragTotalDistance$delegate;
                    parcelableSnapshotMutableState.setValue(new Offset(Offset.m285plusMKHz9U(((Offset) parcelableSnapshotMutableState.getValue()).packedValue, j)));
                    ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = selectionManager.dragBeginPosition$delegate;
                    long m285plusMKHz9U = Offset.m285plusMKHz9U(((Offset) parcelableSnapshotMutableState2.getValue()).packedValue, ((Offset) parcelableSnapshotMutableState.getValue()).packedValue);
                    if (selectionManager.m175updateSelectionjyLRC_s$foundation_release(m285plusMKHz9U, ((Offset) parcelableSnapshotMutableState2.getValue()).packedValue, this.$isStartHandle, SelectionAdjustment$Companion.CharacterWithWordAccelerate)) {
                        parcelableSnapshotMutableState2.setValue(new Offset(m285plusMKHz9U));
                        parcelableSnapshotMutableState.setValue(new Offset(0L));
                        break;
                    }
                }
                break;
            default:
                TextFieldSelectionManager textFieldSelectionManager = (TextFieldSelectionManager) this.this$0;
                long m285plusMKHz9U2 = Offset.m285plusMKHz9U(textFieldSelectionManager.dragTotalDistance, j);
                textFieldSelectionManager.dragTotalDistance = m285plusMKHz9U2;
                textFieldSelectionManager.currentDragPosition$delegate.setValue(new Offset(Offset.m285plusMKHz9U(textFieldSelectionManager.dragBeginPosition, m285plusMKHz9U2)));
                TextFieldValue value$foundation_release = textFieldSelectionManager.getValue$foundation_release();
                Offset m185getCurrentDragPosition_m7T9E = textFieldSelectionManager.m185getCurrentDragPosition_m7T9E();
                Intrinsics.checkNotNull(m185getCurrentDragPosition_m7T9E);
                SelectionAdjustment$Companion$$ExternalSyntheticLambda0 selectionAdjustment$Companion$$ExternalSyntheticLambda0 = SelectionAdjustment$Companion.CharacterWithWordAccelerate;
                TextFieldSelectionManager.m182access$updateSelection8UEBfa8(textFieldSelectionManager, value$foundation_release, m185getCurrentDragPosition_m7T9E.packedValue, false, this.$isStartHandle, selectionAdjustment$Companion$$ExternalSyntheticLambda0, true);
                textFieldSelectionManager.updateFloatingToolbar(false);
                break;
        }
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    /* renamed from: onStart-k-4lQ0M */
    public final void mo141onStartk4lQ0M(long j) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                SelectionManager selectionManager = (SelectionManager) this.this$0;
                if (selectionManager.getDraggingHandle() == null) {
                    return;
                }
                Selection selection = selectionManager.getSelection();
                Intrinsics.checkNotNull(selection);
                boolean z = this.$isStartHandle;
                Object obj = selectionManager.selectionRegistrar._selectableMap.get((z ? selection.start : selection.end).selectableId);
                if (obj == null) {
                    throw new IllegalStateException("SelectionRegistrar should contain the current selection's selectableIds");
                }
                MultiWidgetSelectionDelegate multiWidgetSelectionDelegate = (MultiWidgetSelectionDelegate) obj;
                LayoutCoordinates layoutCoordinates = multiWidgetSelectionDelegate.getLayoutCoordinates();
                if (layoutCoordinates == null) {
                    throw new IllegalStateException("Current selectable should have layout coordinates.");
                }
                long m172getHandlePositiondBAh8RU = multiWidgetSelectionDelegate.m172getHandlePositiondBAh8RU(selection, z);
                if (TsUtil.m633isUnspecifiedk4lQ0M(m172getHandlePositiondBAh8RU)) {
                    return;
                }
                selectionManager.dragBeginPosition$delegate.setValue(new Offset(selectionManager.requireContainerCoordinates$foundation_release().mo421localPositionOfR5De75A(layoutCoordinates, SelectionHandlesKt.m173getAdjustedCoordinatesk4lQ0M(m172getHandlePositiondBAh8RU))));
                selectionManager.dragTotalDistance$delegate.setValue(new Offset(0L));
                return;
            default:
                return;
        }
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    public final void onStop() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                SelectionManager selectionManager = (SelectionManager) this.this$0;
                selectionManager.showToolbar = true;
                selectionManager.updateSelectionToolbar();
                selectionManager.draggingHandle$delegate.setValue(null);
                selectionManager.currentDragPosition$delegate.setValue(null);
                break;
            default:
                TextFieldSelectionManager textFieldSelectionManager = (TextFieldSelectionManager) this.this$0;
                textFieldSelectionManager.draggingHandle$delegate.setValue(null);
                textFieldSelectionManager.currentDragPosition$delegate.setValue(null);
                textFieldSelectionManager.updateFloatingToolbar(true);
                break;
        }
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    public final void onUp() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                SelectionManager selectionManager = (SelectionManager) this.this$0;
                selectionManager.showToolbar = true;
                selectionManager.updateSelectionToolbar();
                selectionManager.draggingHandle$delegate.setValue(null);
                selectionManager.currentDragPosition$delegate.setValue(null);
                break;
            default:
                TextFieldSelectionManager textFieldSelectionManager = (TextFieldSelectionManager) this.this$0;
                textFieldSelectionManager.draggingHandle$delegate.setValue(null);
                textFieldSelectionManager.currentDragPosition$delegate.setValue(null);
                textFieldSelectionManager.updateFloatingToolbar(true);
                break;
        }
    }

    public SelectionManager$handleDragObserver$1(boolean z, SelectionManager selectionManager) {
        this.$isStartHandle = z;
        this.this$0 = selectionManager;
    }
}
