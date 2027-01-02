package androidx.compose.ui.layout;

import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.layout.SubcomposeSlotReusePolicy;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public final class ContentScale$Companion$Fit$1 implements SubcomposeSlotReusePolicy, ContentScale {
    public static final ContentScale$Companion$Fit$1 INSTANCE = new ContentScale$Companion$Fit$1(1);
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ContentScale$Companion$Fit$1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.compose.ui.layout.SubcomposeSlotReusePolicy
    public boolean areCompatible(Object obj, Object obj2) {
        return false;
    }

    @Override // androidx.compose.ui.layout.ContentScale
    /* renamed from: computeScaleFactor-H7hwNQA */
    public long mo414computeScaleFactorH7hwNQA(long j, long j2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                float min = Math.min(Size.m294getWidthimpl(j2) / Size.m294getWidthimpl(j), Size.m292getHeightimpl(j2) / Size.m292getHeightimpl(j));
                return LayoutIdKt.ScaleFactor(min, min);
            case 1:
            default:
                if (Size.m294getWidthimpl(j) <= Size.m294getWidthimpl(j2) && Size.m292getHeightimpl(j) <= Size.m292getHeightimpl(j2)) {
                    return LayoutIdKt.ScaleFactor(1.0f, 1.0f);
                }
                float min2 = Math.min(Size.m294getWidthimpl(j2) / Size.m294getWidthimpl(j), Size.m292getHeightimpl(j2) / Size.m292getHeightimpl(j));
                return LayoutIdKt.ScaleFactor(min2, min2);
            case 2:
                float max = Math.max(Size.m294getWidthimpl(j2) / Size.m294getWidthimpl(j), Size.m292getHeightimpl(j2) / Size.m292getHeightimpl(j));
                return LayoutIdKt.ScaleFactor(max, max);
        }
    }

    @Override // androidx.compose.ui.layout.SubcomposeSlotReusePolicy
    public void getSlotsToRetain(SubcomposeSlotReusePolicy.SlotIdsSet slotIdsSet) {
        slotIdsSet.clear();
    }

    public String toString() {
        switch (this.$r8$classId) {
            case 4:
                return "ReusedSlotId";
            default:
                return super.toString();
        }
    }
}
