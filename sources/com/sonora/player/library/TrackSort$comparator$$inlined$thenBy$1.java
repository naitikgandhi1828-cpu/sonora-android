package com.sonora.player.library;

import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.semantics.SemanticsNode;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.Comparator;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import okio.Okio;

/* loaded from: classes.dex */
public final class TrackSort$comparator$$inlined$thenBy$1 implements Comparator {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Comparator $this_thenBy;

    public TrackSort$comparator$$inlined$thenBy$1(Comparator comparator) {
        this.$r8$classId = 1;
        this.$this_thenBy = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                int compare = this.$this_thenBy.compare(obj, obj2);
                if (compare != 0) {
                    return compare;
                }
                String displayTitle = ((Track) obj).getDisplayTitle();
                Locale locale = Locale.ROOT;
                String lowerCase = displayTitle.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String lowerCase2 = ((Track) obj2).getDisplayTitle().toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                return Okio.compareValues(lowerCase, lowerCase2);
            case 1:
                int compare2 = this.$this_thenBy.compare(obj, obj2);
                if (compare2 != 0) {
                    return compare2;
                }
                return LayoutNode.ZComparator.compare(((SemanticsNode) obj).layoutNode, ((SemanticsNode) obj2).layoutNode);
            default:
                int compare3 = this.$this_thenBy.compare(obj, obj2);
                if (compare3 != 0) {
                    return compare3;
                }
                String displayTitle2 = ((Track) obj2).getDisplayTitle();
                Locale locale2 = Locale.ROOT;
                String lowerCase3 = displayTitle2.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                String lowerCase4 = ((Track) obj).getDisplayTitle().toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                return Okio.compareValues(lowerCase3, lowerCase4);
        }
    }

    public /* synthetic */ TrackSort$comparator$$inlined$thenBy$1(Comparator comparator, int i) {
        this.$r8$classId = i;
        this.$this_thenBy = comparator;
    }
}
