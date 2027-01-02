package androidx.compose.foundation;

import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.semantics.ProgressBarRangeInfo;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.unit.Constraints;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class ImageKt$Image$1 implements MeasurePolicy {
    public static final ImageKt$Image$1 INSTANCE = new ImageKt$Image$1();

    /* renamed from: androidx.compose.foundation.ImageKt$Image$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function1 {
        public final /* synthetic */ int $r8$classId;
        public static final AnonymousClass1 INSTANCE$1 = new AnonymousClass1(1, 1);
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1(1, 0);
        public static final AnonymousClass1 INSTANCE$2 = new AnonymousClass1(1, 2);
        public static final AnonymousClass1 INSTANCE$3 = new AnonymousClass1(1, 3);
        public static final AnonymousClass1 INSTANCE$4 = new AnonymousClass1(1, 4);

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(int i, int i2) {
            super(i);
            this.$r8$classId = i2;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    return Unit.INSTANCE;
                case 1:
                    ((LayoutNodeDrawScope) obj).drawContent();
                    return Unit.INSTANCE;
                case 2:
                    ((Number) obj).longValue();
                    return Unit.INSTANCE;
                case 3:
                    SemanticsPropertiesKt.setProgressBarRangeInfo((SemanticsConfiguration) obj, ProgressBarRangeInfo.Indeterminate);
                    return Unit.INSTANCE;
                default:
                    return new ScrollState(((Number) obj).intValue());
            }
        }
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public final MeasureResult mo12measure3p2s80s(MeasureScope measureScope, List list, long j) {
        return measureScope.layout$1(Constraints.m567getMinWidthimpl(j), Constraints.m566getMinHeightimpl(j), EmptyMap.INSTANCE, AnonymousClass1.INSTANCE);
    }
}
