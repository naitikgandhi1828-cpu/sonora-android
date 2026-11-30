package androidx.compose.material3;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import coil.disk.DiskLruCache$$ExternalSyntheticLambda0;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public final class SliderKt$SliderImpl$2$1 implements MeasurePolicy {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $state;

    public /* synthetic */ SliderKt$SliderImpl$2$1(int i, Object obj) {
        this.$r8$classId = i;
        this.$state = obj;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public final MeasureResult mo12measure3p2s80s(MeasureScope Layout, List measurables, long j) {
        Integer num;
        int intValue;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                int size = measurables.size();
                for (int i = 0; i < size; i++) {
                    Measurable measurable = (Measurable) measurables.get(i);
                    if (LayoutIdKt.getLayoutId(measurable) == SliderComponents.THUMB) {
                        final Placeable mo415measureBRTryo0 = measurable.mo415measureBRTryo0(j);
                        int size2 = measurables.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            Measurable measurable2 = (Measurable) measurables.get(i2);
                            if (LayoutIdKt.getLayoutId(measurable2) == SliderComponents.TRACK) {
                                final Placeable mo415measureBRTryo02 = measurable2.mo415measureBRTryo0(Constraints.m558copyZbe2FdA$default(MathKt.m722offsetNN6EwU(-mo415measureBRTryo0.width, 0, j), 0, 0, 0, 0, 11));
                                int i3 = mo415measureBRTryo0.width + mo415measureBRTryo02.width;
                                int max = Math.max(mo415measureBRTryo02.height, mo415measureBRTryo0.height);
                                float f = mo415measureBRTryo02.height;
                                SliderState sliderState = (SliderState) this.$state;
                                sliderState.trackHeight$delegate.setFloatValue(f);
                                sliderState.totalWidth$delegate.setIntValue(i3);
                                final int i4 = mo415measureBRTryo0.width / 2;
                                final int roundToInt = MathKt.roundToInt(sliderState.getCoercedValueAsFraction$material3_release() * mo415measureBRTryo02.width);
                                final int i5 = (max - mo415measureBRTryo02.height) / 2;
                                final int i6 = (max - mo415measureBRTryo0.height) / 2;
                                return Layout.layout$1(i3, max, EmptyMap.INSTANCE, new Function1() { // from class: androidx.compose.material3.SliderKt$SliderImpl$2$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                                        Placeable.PlacementScope.placeRelative$default(placementScope, Placeable.this, i4, i5);
                                        Placeable.PlacementScope.placeRelative$default(placementScope, mo415measureBRTryo0, roundToInt, i6);
                                        return Unit.INSTANCE;
                                    }
                                });
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            default:
                Intrinsics.checkNotNullParameter(Layout, "$this$Layout");
                Intrinsics.checkNotNullParameter(measurables, "measurables");
                long m558copyZbe2FdA$default = Constraints.m558copyZbe2FdA$default(j, 0, 0, 0, 0, 10);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(measurables, 10));
                Iterator it = measurables.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Measurable) it.next()).mo415measureBRTryo0(m558copyZbe2FdA$default));
                }
                int i7 = 0;
                if (Constraints.m561getHasBoundedWidthimpl(j)) {
                    intValue = Constraints.m565getMaxWidthimpl(j);
                } else {
                    Iterator it2 = arrayList.iterator();
                    if (it2.hasNext()) {
                        Integer valueOf = Integer.valueOf(((Placeable) it2.next()).width);
                        while (it2.hasNext()) {
                            Integer valueOf2 = Integer.valueOf(((Placeable) it2.next()).width);
                            if (valueOf.compareTo(valueOf2) < 0) {
                                valueOf = valueOf2;
                            }
                        }
                        num = valueOf;
                    } else {
                        num = null;
                    }
                    intValue = num != null ? num.intValue() : 0;
                    int m567getMinWidthimpl = Constraints.m567getMinWidthimpl(j);
                    if (intValue < m567getMinWidthimpl) {
                        intValue = m567getMinWidthimpl;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it3 = arrayList.iterator();
                boolean z = false;
                while (it3.hasNext()) {
                    Placeable placeable = (Placeable) it3.next();
                    if (placeable.height > 0) {
                        if (z) {
                            arrayList2.add(Integer.valueOf(i7));
                        }
                        z = true;
                    }
                    i7 += placeable.height;
                }
                int[] intArray = CollectionsKt.toIntArray(arrayList2);
                MutableState mutableState = (MutableState) this.$state;
                if (!Arrays.equals(intArray, (int[]) mutableState.getValue())) {
                    mutableState.setValue(intArray);
                }
                return Layout.layout$1(intValue, Collections.coerceIn(i7, Constraints.m566getMinHeightimpl(j), Constraints.m564getMaxHeightimpl(j)), EmptyMap.INSTANCE, new DiskLruCache$$ExternalSyntheticLambda0(14, arrayList));
        }
    }
}
