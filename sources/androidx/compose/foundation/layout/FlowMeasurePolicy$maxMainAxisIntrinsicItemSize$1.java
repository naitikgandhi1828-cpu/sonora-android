package androidx.compose.foundation.layout;

import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.ui.layout.Measurable;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class FlowMeasurePolicy$maxMainAxisIntrinsicItemSize$1 extends Lambda implements Function3 {
    public static final FlowMeasurePolicy$maxMainAxisIntrinsicItemSize$1 INSTANCE = new FlowMeasurePolicy$maxMainAxisIntrinsicItemSize$1(3, 0);
    public static final FlowMeasurePolicy$maxMainAxisIntrinsicItemSize$1 INSTANCE$1 = new FlowMeasurePolicy$maxMainAxisIntrinsicItemSize$1(3, 1);
    public static final FlowMeasurePolicy$maxMainAxisIntrinsicItemSize$1 INSTANCE$2 = new FlowMeasurePolicy$maxMainAxisIntrinsicItemSize$1(3, 2);
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FlowMeasurePolicy$maxMainAxisIntrinsicItemSize$1(int i, int i2) {
        super(i);
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        NeverEqualPolicy neverEqualPolicy = Composer$Companion.Empty;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Number) obj2).intValue();
                return Integer.valueOf(((Measurable) obj).maxIntrinsicWidth(((Number) obj3).intValue()));
            case 1:
                ((Number) obj2).intValue();
                return Integer.valueOf(((Measurable) obj).minIntrinsicHeight(((Number) obj3).intValue()));
            case 2:
                ((Number) obj2).intValue();
                return Integer.valueOf(((Measurable) obj).minIntrinsicWidth(((Number) obj3).intValue()));
            case 3:
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                ((Number) obj3).intValue();
                composerImpl.startReplaceGroup(359872873);
                WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
                WindowInsetsHolder current = Arrangement$End$1.current(composerImpl);
                boolean changed = composerImpl.changed(current);
                Object rememberedValue = composerImpl.rememberedValue();
                if (changed || rememberedValue == neverEqualPolicy) {
                    rememberedValue = new InsetsPaddingModifier(current.ime);
                    composerImpl.updateRememberedValue(rememberedValue);
                }
                InsetsPaddingModifier insetsPaddingModifier = (InsetsPaddingModifier) rememberedValue;
                composerImpl.end(false);
                return insetsPaddingModifier;
            case 4:
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                ((Number) obj3).intValue();
                composerImpl2.startReplaceGroup(359872873);
                WeakHashMap weakHashMap2 = WindowInsetsHolder.viewMap;
                WindowInsetsHolder current2 = Arrangement$End$1.current(composerImpl2);
                boolean changed2 = composerImpl2.changed(current2);
                Object rememberedValue2 = composerImpl2.rememberedValue();
                if (changed2 || rememberedValue2 == neverEqualPolicy) {
                    rememberedValue2 = new InsetsPaddingModifier(current2.navigationBars);
                    composerImpl2.updateRememberedValue(rememberedValue2);
                }
                InsetsPaddingModifier insetsPaddingModifier2 = (InsetsPaddingModifier) rememberedValue2;
                composerImpl2.end(false);
                return insetsPaddingModifier2;
            default:
                ComposerImpl composerImpl3 = (ComposerImpl) obj2;
                ((Number) obj3).intValue();
                composerImpl3.startReplaceGroup(359872873);
                WeakHashMap weakHashMap3 = WindowInsetsHolder.viewMap;
                WindowInsetsHolder current3 = Arrangement$End$1.current(composerImpl3);
                boolean changed3 = composerImpl3.changed(current3);
                Object rememberedValue3 = composerImpl3.rememberedValue();
                if (changed3 || rememberedValue3 == neverEqualPolicy) {
                    rememberedValue3 = new InsetsPaddingModifier(current3.statusBars);
                    composerImpl3.updateRememberedValue(rememberedValue3);
                }
                InsetsPaddingModifier insetsPaddingModifier3 = (InsetsPaddingModifier) rememberedValue3;
                composerImpl3.end(false);
                return insetsPaddingModifier3;
        }
    }
}
