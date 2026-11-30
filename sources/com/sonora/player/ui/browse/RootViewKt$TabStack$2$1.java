package com.sonora.player.ui.browse;

import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.unit.Constraints;
import coil.compose.ContentPainterNode$$ExternalSyntheticLambda0;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.player.NowPlayingLayoutKt;
import com.sonora.player.ui.player.NowPlayingLayoutMath$Plan;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* loaded from: classes.dex */
public final class RootViewKt$TabStack$2$1 implements MeasurePolicy {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ int $selected;

    public /* synthetic */ RootViewKt$TabStack$2$1(int i, int i2) {
        this.$r8$classId = i2;
        this.$selected = i;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public final MeasureResult mo12measure3p2s80s(MeasureScope Layout, List measurables, long j) {
        Object obj;
        final NowPlayingLayoutMath$Plan nowPlayingLayoutMath$Plan;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                Intrinsics.checkNotNullParameter(Layout, "$this$Layout");
                Intrinsics.checkNotNullParameter(measurables, "measurables");
                Iterator it = measurables.iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj = it.next();
                        if (Intrinsics.areEqual(LayoutIdKt.getLayoutId((Measurable) obj), Integer.valueOf(this.$selected))) {
                        }
                    } else {
                        obj = null;
                    }
                }
                Measurable measurable = (Measurable) obj;
                return Layout.layout$1(Constraints.m565getMaxWidthimpl(j), Constraints.m564getMaxHeightimpl(j), EmptyMap.INSTANCE, new ContentPainterNode$$ExternalSyntheticLambda0(measurable != null ? measurable.mo415measureBRTryo0(j) : null, 2));
            default:
                Intrinsics.checkNotNullParameter(Layout, "$this$Layout");
                Intrinsics.checkNotNullParameter(measurables, "measurables");
                final int m565getMaxWidthimpl = Constraints.m565getMaxWidthimpl(j);
                int mo53roundToPx0680j_4 = this.$selected - Layout.mo53roundToPx0680j_4(NowPlayingLayoutKt.NowPlayingBottomMargin);
                long Constraints$default = MathKt.Constraints$default(m565getMaxWidthimpl, 0, 13);
                final Placeable mo415measureBRTryo0 = ((Measurable) measurables.get(0)).mo415measureBRTryo0(Constraints$default);
                final Placeable mo415measureBRTryo02 = ((Measurable) measurables.get(2)).mo415measureBRTryo0(Constraints$default);
                final Placeable mo415measureBRTryo03 = ((Measurable) measurables.get(3)).mo415measureBRTryo0(Constraints$default);
                final Placeable mo415measureBRTryo04 = ((Measurable) measurables.get(4)).mo415measureBRTryo0(Constraints$default);
                final Placeable mo415measureBRTryo05 = ((Measurable) measurables.get(5)).mo415measureBRTryo0(Constraints$default);
                final Placeable mo415measureBRTryo06 = ((Measurable) measurables.get(6)).mo415measureBRTryo0(Constraints$default);
                float f = m565getMaxWidthimpl;
                float f2 = mo415measureBRTryo0.height + mo415measureBRTryo02.height + mo415measureBRTryo03.height + mo415measureBRTryo04.height + mo415measureBRTryo05.height + mo415measureBRTryo06.height;
                float mo59toPx0680j_4 = Layout.mo59toPx0680j_4(NowPlayingLayoutKt.MaximumArtworkSide);
                float mo59toPx0680j_42 = Layout.mo59toPx0680j_4(NowPlayingLayoutKt.MinimumArtworkSide);
                float mo59toPx0680j_43 = Layout.mo59toPx0680j_4(NowPlayingLayoutKt.ScrollingArtworkSide);
                float mo59toPx0680j_44 = Layout.mo59toPx0680j_4(8);
                float mo59toPx0680j_45 = Layout.mo59toPx0680j_4(4);
                float max = Math.max(0.0f, Math.min(f, mo59toPx0680j_4));
                float f3 = mo53roundToPx0680j_4 - f2;
                float f4 = 2 * mo59toPx0680j_44;
                float f5 = (f3 - f4) - mo59toPx0680j_45;
                if (Float.isInfinite(f5) || Float.isNaN(f5) || f5 < Math.min(mo59toPx0680j_42, max)) {
                    nowPlayingLayoutMath$Plan = new NowPlayingLayoutMath$Plan(Math.min(max, mo59toPx0680j_43), mo59toPx0680j_44, mo59toPx0680j_44, mo59toPx0680j_45, true);
                } else {
                    float min = Math.min(max, f5);
                    float f6 = f3 - min;
                    float f7 = f6 / 3;
                    nowPlayingLayoutMath$Plan = f7 >= mo59toPx0680j_44 ? new NowPlayingLayoutMath$Plan(min, f7, f7, f7, false) : new NowPlayingLayoutMath$Plan(min, mo59toPx0680j_44, mo59toPx0680j_44, Math.max(mo59toPx0680j_45, f6 - f4), false);
                }
                float f8 = nowPlayingLayoutMath$Plan.side;
                int roundToInt = MathKt.roundToInt(f8);
                final int i = roundToInt < 0 ? 0 : roundToInt;
                Measurable measurable2 = (Measurable) measurables.get(1);
                if (i >= 0 && i >= 0) {
                    final Placeable mo415measureBRTryo07 = measurable2.mo415measureBRTryo0(MathKt.createConstraints(i, i, i, i));
                    int roundToInt2 = nowPlayingLayoutMath$Plan.scrolls ? MathKt.roundToInt(f2 + f8 + nowPlayingLayoutMath$Plan.aboveArtwork + nowPlayingLayoutMath$Plan.belowArtwork + nowPlayingLayoutMath$Plan.aboveBottomBar) : Math.max(mo53roundToPx0680j_4, 0);
                    final int i2 = roundToInt2;
                    return Layout.layout$1(m565getMaxWidthimpl, roundToInt2, EmptyMap.INSTANCE, new Function1() { // from class: com.sonora.player.ui.player.NowPlayingLayoutKt$NowPlayingPortraitLayout$2$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            int i3;
                            Placeable.PlacementScope layout = (Placeable.PlacementScope) obj2;
                            Intrinsics.checkNotNullParameter(layout, "$this$layout");
                            Placeable placeable = Placeable.this;
                            int i4 = placeable.width;
                            int i5 = m565getMaxWidthimpl;
                            Placeable.PlacementScope.place$default(layout, placeable, (i5 - i4) / 2, 0);
                            float f9 = placeable.height;
                            NowPlayingLayoutMath$Plan nowPlayingLayoutMath$Plan2 = nowPlayingLayoutMath$Plan;
                            float f10 = f9 + nowPlayingLayoutMath$Plan2.aboveArtwork + 0.0f;
                            int i6 = i;
                            Placeable.PlacementScope.place$default(layout, mo415measureBRTryo07, (i5 - i6) / 2, MathKt.roundToInt(f10));
                            int roundToInt3 = MathKt.roundToInt(i6 + nowPlayingLayoutMath$Plan2.belowArtwork + f10);
                            Placeable placeable2 = mo415measureBRTryo02;
                            Placeable.PlacementScope.place$default(layout, placeable2, (i5 - placeable2.width) / 2, roundToInt3);
                            int i7 = roundToInt3 + placeable2.height;
                            Placeable placeable3 = mo415measureBRTryo03;
                            Placeable.PlacementScope.place$default(layout, placeable3, (i5 - placeable3.width) / 2, i7);
                            int i8 = i7 + placeable3.height;
                            Placeable placeable4 = mo415measureBRTryo04;
                            Placeable.PlacementScope.place$default(layout, placeable4, (i5 - placeable4.width) / 2, i8);
                            int i9 = i8 + placeable4.height;
                            Placeable placeable5 = mo415measureBRTryo05;
                            Placeable.PlacementScope.place$default(layout, placeable5, (i5 - placeable5.width) / 2, i9);
                            int i10 = i9 + placeable5.height;
                            Placeable placeable6 = mo415measureBRTryo06;
                            if (nowPlayingLayoutMath$Plan2.scrolls) {
                                i3 = MathKt.roundToInt(nowPlayingLayoutMath$Plan2.aboveBottomBar) + i10;
                            } else {
                                i3 = i2 - placeable6.height;
                            }
                            Placeable.PlacementScope.place$default(layout, placeable6, (i5 - placeable6.width) / 2, i3);
                            return Unit.INSTANCE;
                        }
                    });
                }
                TextRangeKt.throwIllegalArgumentException("width(" + i + ") and height(" + i + ") must be >= 0");
                throw null;
        }
    }
}
