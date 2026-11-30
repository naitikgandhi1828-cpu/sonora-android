package androidx.compose.material3;

import androidx.compose.foundation.layout.Arrangement$End$1;
import androidx.compose.foundation.layout.LimitInsets;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.compose.runtime.ComposerImpl;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class SheetState$Companion$Saver$1 extends Lambda implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public static final SheetState$Companion$Saver$1 INSTANCE$1 = new SheetState$Companion$Saver$1(2, 1);
    public static final SheetState$Companion$Saver$1 INSTANCE$2 = new SheetState$Companion$Saver$1(2, 2);
    public static final SheetState$Companion$Saver$1 INSTANCE$3 = new SheetState$Companion$Saver$1(2, 3);
    public static final SheetState$Companion$Saver$1 INSTANCE$4 = new SheetState$Companion$Saver$1(2, 4);
    public static final SheetState$Companion$Saver$1 INSTANCE$5 = new SheetState$Companion$Saver$1(2, 5);
    public static final SheetState$Companion$Saver$1 INSTANCE$6 = new SheetState$Companion$Saver$1(2, 6);
    public static final SheetState$Companion$Saver$1 INSTANCE$7 = new SheetState$Companion$Saver$1(2, 7);
    public static final SheetState$Companion$Saver$1 INSTANCE$8 = new SheetState$Companion$Saver$1(2, 8);
    public static final SheetState$Companion$Saver$1 INSTANCE$9 = new SheetState$Companion$Saver$1(2, 9);
    public static final SheetState$Companion$Saver$1 INSTANCE$10 = new SheetState$Companion$Saver$1(2, 10);
    public static final SheetState$Companion$Saver$1 INSTANCE = new SheetState$Companion$Saver$1(2, 0);
    public static final SheetState$Companion$Saver$1 INSTANCE$11 = new SheetState$Companion$Saver$1(2, 11);
    public static final SheetState$Companion$Saver$1 INSTANCE$12 = new SheetState$Companion$Saver$1(2, 12);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SheetState$Companion$Saver$1(int i, int i2) {
        super(i);
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return (SheetValue) ((SheetState) obj2).anchoredDraggableState.currentValue$delegate.getValue();
            case 1:
                ComposerImpl composerImpl = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                }
                return unit;
            case 2:
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                }
                return unit;
            case 3:
                ComposerImpl composerImpl3 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                    composerImpl3.skipToGroupEnd();
                }
                return unit;
            case 4:
                ComposerImpl composerImpl4 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl4.getSkipping()) {
                    composerImpl4.skipToGroupEnd();
                }
                return unit;
            case OffsetKt.Right /* 5 */:
                ComposerImpl composerImpl5 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl5.getSkipping()) {
                    composerImpl5.skipToGroupEnd();
                }
                return unit;
            case OffsetKt.End /* 6 */:
                ComposerImpl composerImpl6 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl6.getSkipping()) {
                    composerImpl6.skipToGroupEnd();
                }
                return unit;
            case 7:
                ComposerImpl composerImpl7 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl7.getSkipping()) {
                    composerImpl7.skipToGroupEnd();
                }
                return unit;
            case 8:
                ComposerImpl composerImpl8 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl8.getSkipping()) {
                    composerImpl8.skipToGroupEnd();
                }
                return unit;
            case OffsetKt.Start /* 9 */:
                ComposerImpl composerImpl9 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl9.getSkipping()) {
                    composerImpl9.skipToGroupEnd();
                }
                return unit;
            case OffsetKt.Left /* 10 */:
                ComposerImpl composerImpl10 = (ComposerImpl) obj;
                ((Number) obj2).intValue();
                composerImpl10.startReplaceGroup(58488196);
                float f = BottomSheetDefaults.SheetMaxWidth;
                WeakHashMap weakHashMap = WindowInsetsHolder.viewMap;
                LimitInsets limitInsets = new LimitInsets(Arrangement$End$1.current(composerImpl10).safeDrawing, 32);
                composerImpl10.end(false);
                return limitInsets;
            case 11:
                return (SwipeToDismissBoxValue) ((SwipeToDismissBoxState) obj2).anchoredDraggableState.currentValue$delegate.getValue();
            default:
                TopAppBarState topAppBarState = (TopAppBarState) obj2;
                return CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(topAppBarState.heightOffsetLimit$delegate.getFloatValue()), Float.valueOf(topAppBarState._heightOffset.getFloatValue()), Float.valueOf(topAppBarState.contentOffset$delegate.getFloatValue())});
        }
    }
}
