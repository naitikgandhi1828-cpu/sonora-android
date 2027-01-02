package androidx.compose.ui.window;

import androidx.compose.ui.draw.PainterNode$measure$1;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.RootMeasurePolicy$measure$4;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.window.AndroidPopup_androidKt$Popup$5$1;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.EmptyMap;

/* loaded from: classes.dex */
public final class AndroidPopup_androidKt$SimpleStack$1 implements MeasurePolicy {
    public final /* synthetic */ int $r8$classId;
    public static final AndroidPopup_androidKt$SimpleStack$1 INSTANCE$1 = new AndroidPopup_androidKt$SimpleStack$1(1);
    public static final AndroidPopup_androidKt$SimpleStack$1 INSTANCE = new AndroidPopup_androidKt$SimpleStack$1(0);

    public /* synthetic */ AndroidPopup_androidKt$SimpleStack$1(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v8 */
    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public final MeasureResult mo12measure3p2s80s(MeasureScope measureScope, List list, long j) {
        int i;
        Object obj;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                int size = list.size();
                EmptyMap emptyMap = EmptyMap.INSTANCE;
                int i2 = 0;
                if (size == 0) {
                    return measureScope.layout$1(0, 0, emptyMap, AndroidPopup_androidKt$Popup$5$1.AnonymousClass1.INSTANCE$4);
                }
                if (size == 1) {
                    Placeable mo415measureBRTryo0 = ((Measurable) list.get(0)).mo415measureBRTryo0(j);
                    return measureScope.layout$1(mo415measureBRTryo0.width, mo415measureBRTryo0.height, emptyMap, new PainterNode$measure$1(mo415measureBRTryo0, 13));
                }
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    arrayList.add(((Measurable) list.get(i3)).mo415measureBRTryo0(j));
                }
                int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(arrayList);
                if (lastIndex >= 0) {
                    int i4 = 0;
                    i = 0;
                    while (true) {
                        Placeable placeable = (Placeable) arrayList.get(i2);
                        i4 = Math.max(i4, placeable.width);
                        i = Math.max(i, placeable.height);
                        if (i2 != lastIndex) {
                            i2++;
                        } else {
                            i2 = i4;
                        }
                    }
                } else {
                    i = 0;
                }
                return measureScope.layout$1(i2, i, emptyMap, new RootMeasurePolicy$measure$4(4, arrayList));
            default:
                ArrayList arrayList2 = new ArrayList(list.size());
                int size3 = list.size();
                for (int i5 = 0; i5 < size3; i5++) {
                    arrayList2.add(((Measurable) list.get(i5)).mo415measureBRTryo0(j));
                }
                int i6 = 1;
                Placeable placeable2 = null;
                if (arrayList2.isEmpty()) {
                    obj = null;
                } else {
                    obj = arrayList2.get(0);
                    int i7 = ((Placeable) obj).width;
                    int lastIndex2 = CollectionsKt__CollectionsKt.getLastIndex(arrayList2);
                    if (1 <= lastIndex2) {
                        int i8 = 1;
                        while (true) {
                            Object obj2 = arrayList2.get(i8);
                            int i9 = ((Placeable) obj2).width;
                            if (i7 < i9) {
                                obj = obj2;
                                i7 = i9;
                            }
                            if (i8 != lastIndex2) {
                                i8++;
                            }
                        }
                    }
                }
                Placeable placeable3 = (Placeable) obj;
                int m567getMinWidthimpl = placeable3 != null ? placeable3.width : Constraints.m567getMinWidthimpl(j);
                if (!arrayList2.isEmpty()) {
                    ?? r1 = arrayList2.get(0);
                    int i10 = ((Placeable) r1).height;
                    int lastIndex3 = CollectionsKt__CollectionsKt.getLastIndex(arrayList2);
                    boolean z = r1;
                    if (1 <= lastIndex3) {
                        while (true) {
                            Object obj3 = arrayList2.get(i6);
                            int i11 = ((Placeable) obj3).height;
                            r1 = z;
                            if (i10 < i11) {
                                r1 = obj3;
                                i10 = i11;
                            }
                            if (i6 != lastIndex3) {
                                i6++;
                                z = r1;
                            }
                        }
                    }
                    placeable2 = r1;
                }
                Placeable placeable4 = placeable2;
                return measureScope.layout$1(m567getMinWidthimpl, placeable4 != null ? placeable4.height : Constraints.m566getMinHeightimpl(j), EmptyMap.INSTANCE, new RootMeasurePolicy$measure$4(3, arrayList2));
        }
    }
}
