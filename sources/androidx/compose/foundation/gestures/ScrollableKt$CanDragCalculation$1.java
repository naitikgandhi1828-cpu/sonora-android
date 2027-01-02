package androidx.compose.foundation.gestures;

import android.content.Context;
import androidx.compose.foundation.gestures.BringIntoViewSpec;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.PersistentCompositionLocalMap;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerType;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class ScrollableKt$CanDragCalculation$1 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public static final ScrollableKt$CanDragCalculation$1 INSTANCE$1 = new ScrollableKt$CanDragCalculation$1(1, 1);
    public static final ScrollableKt$CanDragCalculation$1 INSTANCE$2 = new ScrollableKt$CanDragCalculation$1(1, 2);
    public static final ScrollableKt$CanDragCalculation$1 INSTANCE = new ScrollableKt$CanDragCalculation$1(1, 0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ScrollableKt$CanDragCalculation$1(int i, int i2) {
        super(i);
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return Boolean.valueOf(!PointerType.m408equalsimpl0$1(((PointerInputChange) obj).type, 2));
            case 1:
                PersistentCompositionLocalMap persistentCompositionLocalMap = (PersistentCompositionLocalMap) obj;
                StaticProvidableCompositionLocal staticProvidableCompositionLocal = AndroidCompositionLocals_androidKt.LocalContext;
                persistentCompositionLocalMap.getClass();
                if (((Context) AnchoredGroupPath.read(persistentCompositionLocalMap, staticProvidableCompositionLocal)).getPackageManager().hasSystemFeature("android.software.leanback")) {
                    return BringIntoViewSpec_androidKt.PivotBringIntoViewSpec;
                }
                BringIntoViewSpec.Companion.getClass();
                return BringIntoViewSpec.Companion.DefaultBringIntoViewSpec;
            default:
                return Boolean.TRUE;
        }
    }
}
