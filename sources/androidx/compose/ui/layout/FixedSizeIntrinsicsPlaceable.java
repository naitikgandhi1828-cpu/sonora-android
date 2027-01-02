package androidx.compose.ui.layout;

import androidx.compose.ui.unit.IntSizeKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class FixedSizeIntrinsicsPlaceable extends Placeable {
    public final /* synthetic */ int $r8$classId;

    public FixedSizeIntrinsicsPlaceable(int i, int i2, int i3) {
        this.$r8$classId = i3;
        switch (i3) {
            case 1:
                m434setMeasuredSizeozmzZPI(IntSizeKt.IntSize(i, i2));
                break;
            case 2:
                m434setMeasuredSizeozmzZPI(IntSizeKt.IntSize(i, i2));
                break;
            default:
                m434setMeasuredSizeozmzZPI(IntSizeKt.IntSize(i, i2));
                break;
        }
    }

    /* renamed from: placeAt-f8xVGno$androidx$compose$ui$layout$FixedSizeIntrinsicsPlaceable, reason: not valid java name */
    private final void m416xf00bb1d6(long j, float f, Function1 function1) {
    }

    /* renamed from: placeAt-f8xVGno$androidx$compose$ui$layout$MeasuringIntrinsics$EmptyPlaceable, reason: not valid java name */
    private final void m417xa65dbe67(long j, float f, Function1 function1) {
    }

    /* renamed from: placeAt-f8xVGno$androidx$compose$ui$node$NodeMeasuringIntrinsics$EmptyPlaceable, reason: not valid java name */
    private final void m418x3c56d5b1(long j, float f, Function1 function1) {
    }

    @Override // androidx.compose.ui.layout.Placeable
    public final int get(HorizontalAlignmentLine horizontalAlignmentLine) {
        switch (this.$r8$classId) {
        }
        return Integer.MIN_VALUE;
    }

    @Override // androidx.compose.ui.layout.Placeable
    /* renamed from: placeAt-f8xVGno, reason: not valid java name */
    public final void mo419placeAtf8xVGno(long j, float f, Function1 function1) {
        int i = this.$r8$classId;
    }
}
