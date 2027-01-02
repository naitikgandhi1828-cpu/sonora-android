package androidx.compose.foundation.text.selection;

import androidx.collection.LongObjectMapKt;
import androidx.collection.MutableLongIntMap;
import androidx.collection.MutableLongObjectMap;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.material3.AppBarKt$settleAppBar$2;
import coil.network.HttpException;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MultiSelectionLayout implements SelectionLayout {
    public final int endSlot;
    public final ArrayList infoList;
    public final boolean isStartHandle;
    public final Selection previousSelection;
    public final MutableLongIntMap selectableIdToInfoListIndex;
    public final int startSlot;

    public MultiSelectionLayout(MutableLongIntMap mutableLongIntMap, ArrayList arrayList, int i, int i2, boolean z, Selection selection) {
        this.selectableIdToInfoListIndex = mutableLongIntMap;
        this.infoList = arrayList;
        this.startSlot = i;
        this.endSlot = i2;
        this.isStartHandle = z;
        this.previousSelection = selection;
        if (arrayList.size() > 1) {
            return;
        }
        throw new IllegalStateException(("MultiSelectionLayout requires an infoList size greater than 1, was " + arrayList.size() + '.').toString());
    }

    public static void createAndPutSubSelection(MutableLongObjectMap mutableLongObjectMap, Selection selection, SelectableInfo selectableInfo, int i, int i2) {
        Selection selection2;
        if (selection.handlesCrossed) {
            selection2 = new Selection(selectableInfo.anchorForOffset(i2), selectableInfo.anchorForOffset(i), i2 > i);
        } else {
            selection2 = new Selection(selectableInfo.anchorForOffset(i), selectableInfo.anchorForOffset(i2), i > i2);
        }
        if (i > i2) {
            throw new IllegalStateException(("minOffset should be less than or equal to maxOffset: " + selection2).toString());
        }
        long j = selectableInfo.selectableId;
        int findAbsoluteInsertIndex = mutableLongObjectMap.findAbsoluteInsertIndex(j);
        Object[] objArr = mutableLongObjectMap.values;
        Object obj = objArr[findAbsoluteInsertIndex];
        mutableLongObjectMap.keys[findAbsoluteInsertIndex] = j;
        objArr[findAbsoluteInsertIndex] = selection2;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final MutableLongObjectMap createSubSelections(Selection selection) {
        Selection.AnchorInfo anchorInfo = selection.start;
        long j = anchorInfo.selectableId;
        Selection.AnchorInfo anchorInfo2 = selection.end;
        long j2 = anchorInfo2.selectableId;
        boolean z = selection.handlesCrossed;
        if (j != j2) {
            MutableLongObjectMap mutableLongObjectMap = LongObjectMapKt.EmptyLongObjectMap;
            MutableLongObjectMap mutableLongObjectMap2 = new MutableLongObjectMap();
            Selection.AnchorInfo anchorInfo3 = selection.start;
            createAndPutSubSelection(mutableLongObjectMap2, selection, getFirstInfo(), (z ? anchorInfo2 : anchorInfo3).offset, getFirstInfo().textLayoutResult.layoutInput.text.text.length());
            forEachMiddleInfo(new AppBarKt$settleAppBar$2(this, mutableLongObjectMap2, selection, 13));
            if (z) {
                anchorInfo2 = anchorInfo3;
            }
            createAndPutSubSelection(mutableLongObjectMap2, selection, getCrossStatus() == 1 ? getStartInfo() : getEndInfo(), 0, anchorInfo2.offset);
            return mutableLongObjectMap2;
        }
        int i = anchorInfo.offset;
        int i2 = anchorInfo2.offset;
        if ((!z || i < i2) && (z || i > i2)) {
            throw new IllegalStateException(("unexpectedly miss-crossed selection: " + selection).toString());
        }
        MutableLongObjectMap mutableLongObjectMap3 = LongObjectMapKt.EmptyLongObjectMap;
        MutableLongObjectMap mutableLongObjectMap4 = new MutableLongObjectMap();
        int findAbsoluteInsertIndex = mutableLongObjectMap4.findAbsoluteInsertIndex(j);
        mutableLongObjectMap4.keys[findAbsoluteInsertIndex] = j;
        mutableLongObjectMap4.values[findAbsoluteInsertIndex] = selection;
        return mutableLongObjectMap4;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final void forEachMiddleInfo(Function1 function1) {
        int infoListIndexBySelectableId = getInfoListIndexBySelectableId(getFirstInfo().selectableId);
        int infoListIndexBySelectableId2 = getInfoListIndexBySelectableId((getCrossStatus() == 1 ? getStartInfo() : getEndInfo()).selectableId);
        int i = infoListIndexBySelectableId + 1;
        if (i >= infoListIndexBySelectableId2) {
            return;
        }
        while (i < infoListIndexBySelectableId2) {
            function1.invoke(this.infoList.get(i));
            i++;
        }
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final int getCrossStatus() {
        int i = this.startSlot;
        int i2 = this.endSlot;
        if (i < i2) {
            return 2;
        }
        if (i > i2) {
            return 1;
        }
        return ((SelectableInfo) this.infoList.get(i / 2)).getRawCrossStatus();
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final SelectableInfo getCurrentInfo() {
        return this.isStartHandle ? getStartInfo() : getEndInfo();
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final SelectableInfo getEndInfo() {
        return (SelectableInfo) this.infoList.get(startOrEndSlotToIndex(this.endSlot, false));
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final int getEndSlot() {
        return this.endSlot;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final SelectableInfo getFirstInfo() {
        return getCrossStatus() == 1 ? getEndInfo() : getStartInfo();
    }

    public final int getInfoListIndexBySelectableId(long j) {
        try {
            return this.selectableIdToInfoListIndex.get(j);
        } catch (NoSuchElementException e) {
            throw new IllegalStateException(Scale$$ExternalSyntheticOutline0.m(j, "Invalid selectableId: "), e);
        }
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final Selection getPreviousSelection() {
        return this.previousSelection;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final int getSize() {
        return this.infoList.size();
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final SelectableInfo getStartInfo() {
        return (SelectableInfo) this.infoList.get(startOrEndSlotToIndex(this.startSlot, true));
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final int getStartSlot() {
        return this.startSlot;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final boolean isStartHandle() {
        return this.isStartHandle;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final boolean shouldRecomputeSelection(SelectionLayout selectionLayout) {
        int i;
        if (this.previousSelection != null && selectionLayout != null && (selectionLayout instanceof MultiSelectionLayout)) {
            MultiSelectionLayout multiSelectionLayout = (MultiSelectionLayout) selectionLayout;
            if (this.isStartHandle == multiSelectionLayout.isStartHandle && this.startSlot == multiSelectionLayout.startSlot && this.endSlot == multiSelectionLayout.endSlot) {
                ArrayList arrayList = this.infoList;
                int size = arrayList.size();
                ArrayList arrayList2 = multiSelectionLayout.infoList;
                if (size == arrayList2.size()) {
                    int size2 = arrayList.size();
                    for (0; i < size2; i + 1) {
                        SelectableInfo selectableInfo = (SelectableInfo) arrayList.get(i);
                        SelectableInfo selectableInfo2 = (SelectableInfo) arrayList2.get(i);
                        selectableInfo.getClass();
                        i = (selectableInfo.selectableId == selectableInfo2.selectableId && selectableInfo.rawStartHandleOffset == selectableInfo2.rawStartHandleOffset && selectableInfo.rawEndHandleOffset == selectableInfo2.rawEndHandleOffset) ? i + 1 : 0;
                    }
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int startOrEndSlotToIndex(int i, boolean z) {
        int ordinal = Transition$$ExternalSyntheticOutline0.ordinal(getCrossStatus());
        int i2 = z;
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    throw new HttpException();
                }
                i2 = 1;
            }
            return (i - (i2 ^ 1)) / 2;
        }
        if (z != 0) {
            i2 = 0;
            return (i - (i2 ^ 1)) / 2;
        }
        i2 = 1;
        return (i - (i2 ^ 1)) / 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MultiSelectionLayout(isStartHandle=");
        sb.append(this.isStartHandle);
        sb.append(", startPosition=");
        boolean z = true;
        float f = 2;
        sb.append((this.startSlot + 1) / f);
        sb.append(", endPosition=");
        sb.append((this.endSlot + 1) / f);
        sb.append(", crossed=");
        sb.append(Scale$$ExternalSyntheticOutline0.stringValueOf(getCrossStatus()));
        sb.append(", infos=");
        StringBuilder sb2 = new StringBuilder("[\n\t");
        ArrayList arrayList = this.infoList;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            SelectableInfo selectableInfo = (SelectableInfo) arrayList.get(i);
            if (z) {
                z = false;
            } else {
                sb2.append(",\n\t");
            }
            StringBuilder sb3 = new StringBuilder();
            i++;
            sb3.append(i);
            sb3.append(" -> ");
            sb3.append(selectableInfo);
            sb2.append(sb3.toString());
        }
        sb2.append("\n]");
        String sb4 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(sb4, "StringBuilder().apply(builderAction).toString()");
        sb.append(sb4);
        sb.append(')');
        return sb.toString();
    }
}
