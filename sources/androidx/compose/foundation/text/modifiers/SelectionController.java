package androidx.compose.foundation.text.modifiers;

import androidx.collection.MutableLongObjectMap;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.selection.MultiWidgetSelectionDelegate;
import androidx.compose.foundation.text.selection.SelectionAdjustment$Companion;
import androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$$ExternalSyntheticLambda0;
import androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1;
import androidx.compose.foundation.text.selection.SelectionManager;
import androidx.compose.foundation.text.selection.SelectionRegistrar;
import androidx.compose.foundation.text.selection.SelectionRegistrarImpl;
import androidx.compose.foundation.text.selection.SelectionRegistrarKt;
import androidx.compose.runtime.RememberObserver;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerHoverIconModifierElement;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.media3.extractor.mp4.BoxParser;

/* loaded from: classes.dex */
public final class SelectionController implements RememberObserver {
    public final long backgroundSelectionColor;
    public final Modifier modifier;
    public StaticTextSelectionParams params;
    public MultiWidgetSelectionDelegate selectable;
    public final long selectableId;
    public final SelectionRegistrar selectionRegistrar;

    public SelectionController(final long j, final SelectionRegistrar selectionRegistrar, long j2) {
        StaticTextSelectionParams staticTextSelectionParams = StaticTextSelectionParams.Empty;
        this.selectableId = j;
        this.selectionRegistrar = selectionRegistrar;
        this.backgroundSelectionColor = j2;
        this.params = staticTextSelectionParams;
        final SelectionController$modifier$1 selectionController$modifier$1 = new SelectionController$modifier$1(this, 0);
        TextDragObserver textDragObserver = new TextDragObserver() { // from class: androidx.compose.foundation.text.modifiers.SelectionControllerKt$makeSelectionModifier$longPressDragObserver$1
            public long lastPosition = 0;
            public long dragTotalDistance = 0;

            @Override // androidx.compose.foundation.text.TextDragObserver
            public final void onCancel() {
                SelectionManager.AnonymousClass5 anonymousClass5;
                SelectionRegistrar selectionRegistrar2 = selectionRegistrar;
                if (!SelectionRegistrarKt.hasSelection(selectionRegistrar2, j) || (anonymousClass5 = ((SelectionRegistrarImpl) selectionRegistrar2).onSelectionUpdateEndCallback) == null) {
                    return;
                }
                anonymousClass5.invoke();
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            /* renamed from: onDown-k-4lQ0M */
            public final void mo139onDownk4lQ0M() {
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            /* renamed from: onDrag-k-4lQ0M */
            public final void mo140onDragk4lQ0M(long j3) {
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) SelectionController$modifier$1.this.invoke();
                if (layoutCoordinates == null || !layoutCoordinates.isAttached()) {
                    return;
                }
                SelectionRegistrar selectionRegistrar2 = selectionRegistrar;
                if (SelectionRegistrarKt.hasSelection(selectionRegistrar2, j)) {
                    long m285plusMKHz9U = Offset.m285plusMKHz9U(this.dragTotalDistance, j3);
                    this.dragTotalDistance = m285plusMKHz9U;
                    long m285plusMKHz9U2 = Offset.m285plusMKHz9U(this.lastPosition, m285plusMKHz9U);
                    if (((SelectionRegistrarImpl) selectionRegistrar2).m177notifySelectionUpdatenjBpvok(layoutCoordinates, m285plusMKHz9U2, this.lastPosition, SelectionAdjustment$Companion.Word, true)) {
                        this.lastPosition = m285plusMKHz9U2;
                        this.dragTotalDistance = 0L;
                    }
                }
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            /* renamed from: onStart-k-4lQ0M */
            public final void mo141onStartk4lQ0M(long j3) {
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) SelectionController$modifier$1.this.invoke();
                SelectionRegistrar selectionRegistrar2 = selectionRegistrar;
                if (layoutCoordinates != null) {
                    if (!layoutCoordinates.isAttached()) {
                        return;
                    }
                    SelectionAdjustment$Companion$$ExternalSyntheticLambda0 selectionAdjustment$Companion$$ExternalSyntheticLambda0 = SelectionAdjustment$Companion.Word;
                    SelectionManager.AnonymousClass2 anonymousClass2 = ((SelectionRegistrarImpl) selectionRegistrar2).onSelectionUpdateStartCallback;
                    if (anonymousClass2 != null) {
                        anonymousClass2.invoke(Boolean.TRUE, layoutCoordinates, new Offset(j3), selectionAdjustment$Companion$$ExternalSyntheticLambda0);
                    }
                    this.lastPosition = j3;
                }
                if (SelectionRegistrarKt.hasSelection(selectionRegistrar2, j)) {
                    this.dragTotalDistance = 0L;
                }
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public final void onStop() {
                SelectionManager.AnonymousClass5 anonymousClass5;
                SelectionRegistrar selectionRegistrar2 = selectionRegistrar;
                if (!SelectionRegistrarKt.hasSelection(selectionRegistrar2, j) || (anonymousClass5 = ((SelectionRegistrarImpl) selectionRegistrar2).onSelectionUpdateEndCallback) == null) {
                    return;
                }
                anonymousClass5.invoke();
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public final void onUp() {
            }
        };
        BoxParser.EsdsData esdsData = new BoxParser.EsdsData();
        esdsData.mimeType = selectionController$modifier$1;
        esdsData.initializationData = selectionRegistrar;
        esdsData.peakBitrate = j;
        esdsData.bitrate = 0L;
        SelectionGesturesKt$selectionGestureInput$1 selectionGesturesKt$selectionGestureInput$1 = new SelectionGesturesKt$selectionGestureInput$1(esdsData, textDragObserver, null);
        PointerEvent pointerEvent = SuspendingPointerInputFilterKt.EmptyPointerEvent;
        this.modifier = new SuspendPointerInputElement(esdsData, textDragObserver, selectionGesturesKt$selectionGestureInput$1, 4).then(new PointerHoverIconModifierElement(false));
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void onAbandoned() {
        MultiWidgetSelectionDelegate multiWidgetSelectionDelegate = this.selectable;
        if (multiWidgetSelectionDelegate != null) {
            ((SelectionRegistrarImpl) this.selectionRegistrar).unsubscribe(multiWidgetSelectionDelegate);
            this.selectable = null;
        }
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void onForgotten() {
        MultiWidgetSelectionDelegate multiWidgetSelectionDelegate = this.selectable;
        if (multiWidgetSelectionDelegate != null) {
            ((SelectionRegistrarImpl) this.selectionRegistrar).unsubscribe(multiWidgetSelectionDelegate);
            this.selectable = null;
        }
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void onRemembered() {
        SelectionController$modifier$1 selectionController$modifier$1 = new SelectionController$modifier$1(this, 1);
        SelectionController$modifier$1 selectionController$modifier$12 = new SelectionController$modifier$1(this, 2);
        long j = this.selectableId;
        MultiWidgetSelectionDelegate multiWidgetSelectionDelegate = new MultiWidgetSelectionDelegate(j, selectionController$modifier$1, selectionController$modifier$12);
        SelectionRegistrarImpl selectionRegistrarImpl = (SelectionRegistrarImpl) this.selectionRegistrar;
        if (j == 0) {
            throw new IllegalArgumentException(Scale$$ExternalSyntheticOutline0.m(j, "The selectable contains an invalid id: ").toString());
        }
        MutableLongObjectMap mutableLongObjectMap = selectionRegistrarImpl._selectableMap;
        if (mutableLongObjectMap.containsKey(j)) {
            throw new IllegalArgumentException(("Another selectable with the id: " + multiWidgetSelectionDelegate + ".selectableId has already subscribed.").toString());
        }
        int findAbsoluteInsertIndex = mutableLongObjectMap.findAbsoluteInsertIndex(j);
        mutableLongObjectMap.keys[findAbsoluteInsertIndex] = j;
        mutableLongObjectMap.values[findAbsoluteInsertIndex] = multiWidgetSelectionDelegate;
        selectionRegistrarImpl._selectables.add(multiWidgetSelectionDelegate);
        selectionRegistrarImpl.sorted = false;
        this.selectable = multiWidgetSelectionDelegate;
    }
}
