package kotlin.text;

import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;

/* loaded from: classes.dex */
public final class StringsKt__StringsKt$splitToSequence$1 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ String $this_splitToSequence;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ StringsKt__StringsKt$splitToSequence$1(String str, int i) {
        super(1);
        this.$r8$classId = i;
        this.$this_splitToSequence = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit unit = Unit.INSTANCE;
        String str = this.$this_splitToSequence;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                IntRange it = (IntRange) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                break;
            case 1:
                KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
                SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.PaneTitle;
                KProperty kProperty = SemanticsPropertiesKt.$$delegatedProperties[2];
                semanticsPropertyKey.setValue((SemanticsConfiguration) obj, str);
                break;
            case 2:
                SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
                SemanticsPropertiesKt.setContentDescription(semanticsConfiguration, str);
                SemanticsPropertiesKt.m506setRolekuIjeqM(semanticsConfiguration, 5);
                break;
            case 3:
                SemanticsConfiguration semanticsConfiguration2 = (SemanticsConfiguration) obj;
                KProperty[] kPropertyArr2 = SemanticsPropertiesKt.$$delegatedProperties;
                SemanticsPropertyKey semanticsPropertyKey2 = SemanticsProperties.PaneTitle;
                KProperty[] kPropertyArr3 = SemanticsPropertiesKt.$$delegatedProperties;
                KProperty kProperty2 = kPropertyArr3[2];
                semanticsPropertyKey2.setValue(semanticsConfiguration2, str);
                SemanticsPropertyKey semanticsPropertyKey3 = SemanticsProperties.TraversalIndex;
                KProperty kProperty3 = kPropertyArr3[9];
                semanticsPropertyKey3.setValue(semanticsConfiguration2, Float.valueOf(0.0f));
                break;
            default:
                SemanticsPropertiesKt.setContentDescription((SemanticsConfiguration) obj, str);
                break;
        }
        return unit;
    }
}
