package androidx.compose.material3;

import androidx.collection.MutableObjectIntMap;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowColumnParentData;
import androidx.compose.foundation.layout.RowMeasurePolicy;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.foundation.text.HorizontalScrollLayoutModifier;
import androidx.compose.foundation.text.TextFieldScrollerPosition;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.foundation.text.VerticalScrollLayoutModifier;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.internal.IntRef;
import androidx.compose.runtime.snapshots.StateObject;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.focus.FocusTraversalKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.BeyondBoundsLayout$BeyondBoundsScope;
import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.LayoutDirection;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$IntRef;

/* loaded from: classes.dex */
public final class AlertDialogKt$AlertDialogFlowRow$1$1 implements MeasurePolicy {

    /* renamed from: androidx.compose.material3.AlertDialogKt$AlertDialogFlowRow$1$1$2, reason: invalid class name */
    public final class AnonymousClass2 extends Lambda implements Function1 {
        public final /* synthetic */ Object $crossAxisPositions;
        public final /* synthetic */ int $mainAxisLayoutSize;
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object $sequences;
        public final /* synthetic */ Object $this_Layout;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(DerivedSnapshotState derivedSnapshotState, IntRef intRef, MutableObjectIntMap mutableObjectIntMap, int i) {
            super(1);
            this.$r8$classId = 4;
            this.$sequences = derivedSnapshotState;
            this.$crossAxisPositions = intRef;
            this.$this_Layout = mutableObjectIntMap;
            this.$mainAxisLayoutSize = i;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                    ArrayList arrayList = (ArrayList) this.$sequences;
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        List list = (List) arrayList.get(i);
                        int size2 = list.size();
                        int[] iArr = new int[size2];
                        int i2 = 0;
                        while (true) {
                            MeasureScope measureScope = (MeasureScope) this.$this_Layout;
                            if (i2 < size2) {
                                iArr[i2] = ((Placeable) list.get(i2)).width + (i2 < CollectionsKt__CollectionsKt.getLastIndex(list) ? measureScope.mo53roundToPx0680j_4(AlertDialogKt.ButtonsMainAxisSpacing) : 0);
                                i2++;
                            } else {
                                Arrangement$End$1 arrangement$End$1 = Arrangement.End;
                                int[] iArr2 = new int[size2];
                                for (int i3 = 0; i3 < size2; i3++) {
                                    iArr2[i3] = 0;
                                }
                                arrangement$End$1.arrange(measureScope, this.$mainAxisLayoutSize, iArr, measureScope.getLayoutDirection(), iArr2);
                                int size3 = list.size();
                                for (int i4 = 0; i4 < size3; i4++) {
                                    Placeable.PlacementScope.place$default(placementScope, (Placeable) list.get(i4), iArr2[i4], ((Number) ((ArrayList) this.$crossAxisPositions).get(i)).intValue());
                                }
                            }
                        }
                    }
                    return Unit.INSTANCE;
                case 1:
                    Placeable.PlacementScope placementScope2 = (Placeable.PlacementScope) obj;
                    Placeable[] placeableArr = (Placeable[]) this.$sequences;
                    int length = placeableArr.length;
                    int i5 = 0;
                    int i6 = 0;
                    while (i5 < length) {
                        Placeable placeable = placeableArr[i5];
                        int i7 = i6 + 1;
                        Intrinsics.checkNotNull(placeable);
                        Object parentData = placeable.getParentData();
                        RowColumnParentData rowColumnParentData = parentData instanceof RowColumnParentData ? (RowColumnParentData) parentData : null;
                        RowMeasurePolicy rowMeasurePolicy = (RowMeasurePolicy) this.$crossAxisPositions;
                        rowMeasurePolicy.getClass();
                        OffsetKt offsetKt = rowColumnParentData != null ? rowColumnParentData.crossAxisAlignment : null;
                        int i8 = this.$mainAxisLayoutSize;
                        Placeable.PlacementScope.place$default(placementScope2, placeable, ((int[]) this.$this_Layout)[i6], offsetKt != null ? offsetKt.align$foundation_layout_release(i8 - placeable.height, LayoutDirection.Ltr) : rowMeasurePolicy.verticalAlignment.align(0, i8 - placeable.height));
                        i5++;
                        i6 = i7;
                    }
                    return Unit.INSTANCE;
                case 2:
                    Placeable.PlacementScope placementScope3 = (Placeable.PlacementScope) obj;
                    HorizontalScrollLayoutModifier horizontalScrollLayoutModifier = (HorizontalScrollLayoutModifier) this.$sequences;
                    int i9 = horizontalScrollLayoutModifier.cursorOffset;
                    TextLayoutResultProxy textLayoutResultProxy = (TextLayoutResultProxy) horizontalScrollLayoutModifier.textLayoutResultProvider.invoke();
                    TextLayoutResult textLayoutResult = textLayoutResultProxy != null ? textLayoutResultProxy.value : null;
                    MeasureScope measureScope2 = (MeasureScope) this.$this_Layout;
                    boolean z = measureScope2.getLayoutDirection() == LayoutDirection.Rtl;
                    Placeable placeable2 = (Placeable) this.$crossAxisPositions;
                    Rect access$getCursorRectInScroller = BasicTextKt.access$getCursorRectInScroller(measureScope2, i9, horizontalScrollLayoutModifier.transformedText, textLayoutResult, z, placeable2.width);
                    Orientation orientation = Orientation.Horizontal;
                    int i10 = placeable2.width;
                    TextFieldScrollerPosition textFieldScrollerPosition = horizontalScrollLayoutModifier.scrollerPosition;
                    textFieldScrollerPosition.update(orientation, access$getCursorRectInScroller, this.$mainAxisLayoutSize, i10);
                    Placeable.PlacementScope.placeRelative$default(placementScope3, placeable2, Math.round(-textFieldScrollerPosition.offset$delegate.getFloatValue()), 0);
                    return Unit.INSTANCE;
                case 3:
                    Placeable.PlacementScope placementScope4 = (Placeable.PlacementScope) obj;
                    VerticalScrollLayoutModifier verticalScrollLayoutModifier = (VerticalScrollLayoutModifier) this.$sequences;
                    int i11 = verticalScrollLayoutModifier.cursorOffset;
                    TextLayoutResultProxy textLayoutResultProxy2 = (TextLayoutResultProxy) verticalScrollLayoutModifier.textLayoutResultProvider.invoke();
                    TextLayoutResult textLayoutResult2 = textLayoutResultProxy2 != null ? textLayoutResultProxy2.value : null;
                    Placeable placeable3 = (Placeable) this.$crossAxisPositions;
                    Rect access$getCursorRectInScroller2 = BasicTextKt.access$getCursorRectInScroller((MeasureScope) this.$this_Layout, i11, verticalScrollLayoutModifier.transformedText, textLayoutResult2, false, placeable3.width);
                    Orientation orientation2 = Orientation.Vertical;
                    int i12 = placeable3.height;
                    TextFieldScrollerPosition textFieldScrollerPosition2 = verticalScrollLayoutModifier.scrollerPosition;
                    textFieldScrollerPosition2.update(orientation2, access$getCursorRectInScroller2, this.$mainAxisLayoutSize, i12);
                    Placeable.PlacementScope.placeRelative$default(placementScope4, placeable3, 0, Math.round(-textFieldScrollerPosition2.offset$delegate.getFloatValue()));
                    return Unit.INSTANCE;
                case 4:
                    if (obj == ((DerivedSnapshotState) this.$sequences)) {
                        throw new IllegalStateException("A derived state calculation cannot read itself");
                    }
                    if (obj instanceof StateObject) {
                        int i13 = ((IntRef) this.$crossAxisPositions).element - this.$mainAxisLayoutSize;
                        MutableObjectIntMap mutableObjectIntMap = (MutableObjectIntMap) this.$this_Layout;
                        int findKeyIndex = mutableObjectIntMap.findKeyIndex(obj);
                        mutableObjectIntMap.set(Math.min(i13, findKeyIndex >= 0 ? mutableObjectIntMap.values[findKeyIndex] : Integer.MAX_VALUE), obj);
                    }
                    return Unit.INSTANCE;
                case OffsetKt.Right /* 5 */:
                    BeyondBoundsLayout$BeyondBoundsScope beyondBoundsLayout$BeyondBoundsScope = (BeyondBoundsLayout$BeyondBoundsScope) obj;
                    boolean m271searchChildren4C6V_qg = FocusTraversalKt.m271searchChildren4C6V_qg((FocusTargetNode) this.$sequences, (FocusTargetNode) this.$crossAxisPositions, this.$mainAxisLayoutSize, (AppBarKt$settleAppBar$2) this.$this_Layout);
                    Boolean valueOf = Boolean.valueOf(m271searchChildren4C6V_qg);
                    if (m271searchChildren4C6V_qg || !beyondBoundsLayout$BeyondBoundsScope.getHasMoreContent()) {
                        return valueOf;
                    }
                    return null;
                default:
                    BeyondBoundsLayout$BeyondBoundsScope beyondBoundsLayout$BeyondBoundsScope2 = (BeyondBoundsLayout$BeyondBoundsScope) obj;
                    boolean m270searchChildren4C6V_qg = FocusTraversalKt.m270searchChildren4C6V_qg(this.$mainAxisLayoutSize, (AppBarKt$settleAppBar$2) this.$this_Layout, (FocusTargetNode) this.$sequences, (Rect) this.$crossAxisPositions);
                    Boolean valueOf2 = Boolean.valueOf(m270searchChildren4C6V_qg);
                    if (m270searchChildren4C6V_qg || !beyondBoundsLayout$BeyondBoundsScope2.getHasMoreContent()) {
                        return valueOf2;
                    }
                    return null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass2(MeasureScope measureScope, LayoutModifier layoutModifier, Placeable placeable, int i, int i2) {
            super(1);
            this.$r8$classId = i2;
            this.$this_Layout = measureScope;
            this.$sequences = layoutModifier;
            this.$crossAxisPositions = placeable;
            this.$mainAxisLayoutSize = i;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass2(Object obj, Object obj2, int i, Serializable serializable, int i2) {
            super(1);
            this.$r8$classId = i2;
            this.$sequences = obj;
            this.$crossAxisPositions = obj2;
            this.$mainAxisLayoutSize = i;
            this.$this_Layout = serializable;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ArrayList arrayList, MeasureScope measureScope, int i, ArrayList arrayList2) {
            super(1);
            this.$r8$classId = 0;
            float f = AlertDialogKt.DialogMinWidth;
            this.$sequences = arrayList;
            this.$this_Layout = measureScope;
            this.$mainAxisLayoutSize = i;
            this.$crossAxisPositions = arrayList2;
        }
    }

    public static final void measure_3p2s80s$startNewSequence(ArrayList arrayList, Ref$IntRef ref$IntRef, MeasureScope measureScope, ArrayList arrayList2, ArrayList arrayList3, Ref$IntRef ref$IntRef2, ArrayList arrayList4, Ref$IntRef ref$IntRef3, Ref$IntRef ref$IntRef4) {
        float f = AlertDialogKt.ButtonsCrossAxisSpacing;
        if (!arrayList.isEmpty()) {
            ref$IntRef.element = measureScope.mo53roundToPx0680j_4(f) + ref$IntRef.element;
        }
        arrayList.add(0, CollectionsKt.toList(arrayList2));
        arrayList3.add(Integer.valueOf(ref$IntRef2.element));
        arrayList4.add(Integer.valueOf(ref$IntRef.element));
        ref$IntRef.element += ref$IntRef2.element;
        ref$IntRef3.element = Math.max(ref$IntRef3.element, ref$IntRef4.element);
        arrayList2.clear();
        ref$IntRef4.element = 0;
        ref$IntRef2.element = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00a6 A[SYNTHETIC] */
    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final MeasureResult mo12measure3p2s80s(MeasureScope measureScope, List list, long j) {
        int i;
        int i2;
        Ref$IntRef ref$IntRef;
        ArrayList arrayList;
        ArrayList arrayList2;
        Placeable placeable;
        Ref$IntRef ref$IntRef2;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        Ref$IntRef ref$IntRef3 = new Ref$IntRef();
        Ref$IntRef ref$IntRef4 = new Ref$IntRef();
        ArrayList arrayList6 = new ArrayList();
        Ref$IntRef ref$IntRef5 = new Ref$IntRef();
        Ref$IntRef ref$IntRef6 = new Ref$IntRef();
        int size = list.size();
        int i3 = 0;
        while (i3 < size) {
            Placeable mo415measureBRTryo0 = ((Measurable) list.get(i3)).mo415measureBRTryo0(j);
            boolean isEmpty = arrayList6.isEmpty();
            Ref$IntRef ref$IntRef7 = ref$IntRef3;
            float f = AlertDialogKt.ButtonsMainAxisSpacing;
            if (isEmpty) {
                i = i3;
                i2 = size;
                ref$IntRef = ref$IntRef5;
                arrayList = arrayList3;
                arrayList2 = arrayList5;
                placeable = mo415measureBRTryo0;
            } else {
                if (measureScope.mo53roundToPx0680j_4(f) + ref$IntRef5.element + mo415measureBRTryo0.width <= Constraints.m565getMaxWidthimpl(j)) {
                    i2 = size;
                    ref$IntRef = ref$IntRef5;
                    arrayList = arrayList3;
                    arrayList2 = arrayList5;
                    placeable = mo415measureBRTryo0;
                    i = i3;
                } else {
                    float f2 = AlertDialogKt.DialogMinWidth;
                    ArrayList arrayList7 = arrayList3;
                    arrayList = arrayList3;
                    placeable = mo415measureBRTryo0;
                    i = i3;
                    i2 = size;
                    ArrayList arrayList8 = arrayList5;
                    arrayList2 = arrayList5;
                    ref$IntRef2 = ref$IntRef6;
                    ref$IntRef = ref$IntRef5;
                    measure_3p2s80s$startNewSequence(arrayList7, ref$IntRef4, measureScope, arrayList6, arrayList4, ref$IntRef6, arrayList8, ref$IntRef7, ref$IntRef5);
                    ref$IntRef5 = ref$IntRef;
                    if (arrayList6.isEmpty()) {
                        ref$IntRef5.element = measureScope.mo53roundToPx0680j_4(f) + ref$IntRef5.element;
                    }
                    arrayList6.add(placeable);
                    ref$IntRef5.element += placeable.width;
                    ref$IntRef2.element = Math.max(ref$IntRef2.element, placeable.height);
                    i3 = i + 1;
                    ref$IntRef3 = ref$IntRef7;
                    ref$IntRef6 = ref$IntRef2;
                    arrayList3 = arrayList;
                    size = i2;
                    arrayList5 = arrayList2;
                }
            }
            ref$IntRef2 = ref$IntRef6;
            ref$IntRef5 = ref$IntRef;
            if (arrayList6.isEmpty()) {
            }
            arrayList6.add(placeable);
            ref$IntRef5.element += placeable.width;
            ref$IntRef2.element = Math.max(ref$IntRef2.element, placeable.height);
            i3 = i + 1;
            ref$IntRef3 = ref$IntRef7;
            ref$IntRef6 = ref$IntRef2;
            arrayList3 = arrayList;
            size = i2;
            arrayList5 = arrayList2;
        }
        ArrayList arrayList9 = arrayList3;
        ArrayList arrayList10 = arrayList5;
        Ref$IntRef ref$IntRef8 = ref$IntRef3;
        Ref$IntRef ref$IntRef9 = ref$IntRef6;
        if (!arrayList6.isEmpty()) {
            float f3 = AlertDialogKt.DialogMinWidth;
            measure_3p2s80s$startNewSequence(arrayList9, ref$IntRef4, measureScope, arrayList6, arrayList4, ref$IntRef9, arrayList10, ref$IntRef8, ref$IntRef5);
        }
        int max = Math.max(ref$IntRef8.element, Constraints.m567getMinWidthimpl(j));
        int max2 = Math.max(ref$IntRef4.element, Constraints.m566getMinHeightimpl(j));
        float f4 = AlertDialogKt.DialogMinWidth;
        return measureScope.layout$1(max, max2, EmptyMap.INSTANCE, new AnonymousClass2(arrayList9, measureScope, max, arrayList10));
    }
}
