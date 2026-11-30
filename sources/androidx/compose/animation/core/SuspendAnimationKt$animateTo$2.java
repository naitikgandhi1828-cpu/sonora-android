package androidx.compose.animation.core;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpOffset;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.media3.extractor.ts.TsUtil;
import androidx.tracing.Trace;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class SuspendAnimationKt$animateTo$2 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public static final SuspendAnimationKt$animateTo$2 INSTANCE = new SuspendAnimationKt$animateTo$2(1, 0);
    public static final SuspendAnimationKt$animateTo$2 INSTANCE$1 = new SuspendAnimationKt$animateTo$2(1, 1);
    public static final SuspendAnimationKt$animateTo$2 INSTANCE$2 = new SuspendAnimationKt$animateTo$2(1, 2);
    public static final SuspendAnimationKt$animateTo$2 INSTANCE$3 = new SuspendAnimationKt$animateTo$2(1, 3);
    public static final SuspendAnimationKt$animateTo$2 INSTANCE$4 = new SuspendAnimationKt$animateTo$2(1, 4);
    public static final SuspendAnimationKt$animateTo$2 INSTANCE$5 = new SuspendAnimationKt$animateTo$2(1, 5);
    public static final SuspendAnimationKt$animateTo$2 INSTANCE$6 = new SuspendAnimationKt$animateTo$2(1, 6);
    public static final SuspendAnimationKt$animateTo$2 INSTANCE$7 = new SuspendAnimationKt$animateTo$2(1, 7);
    public static final SuspendAnimationKt$animateTo$2 INSTANCE$8 = new SuspendAnimationKt$animateTo$2(1, 8);
    public static final SuspendAnimationKt$animateTo$2 INSTANCE$9 = new SuspendAnimationKt$animateTo$2(1, 9);
    public static final SuspendAnimationKt$animateTo$2 INSTANCE$10 = new SuspendAnimationKt$animateTo$2(1, 10);
    public static final SuspendAnimationKt$animateTo$2 INSTANCE$11 = new SuspendAnimationKt$animateTo$2(1, 11);
    public static final SuspendAnimationKt$animateTo$2 INSTANCE$12 = new SuspendAnimationKt$animateTo$2(1, 12);
    public static final SuspendAnimationKt$animateTo$2 INSTANCE$13 = new SuspendAnimationKt$animateTo$2(1, 13);
    public static final SuspendAnimationKt$animateTo$2 INSTANCE$14 = new SuspendAnimationKt$animateTo$2(1, 14);
    public static final SuspendAnimationKt$animateTo$2 INSTANCE$15 = new SuspendAnimationKt$animateTo$2(1, 15);
    public static final SuspendAnimationKt$animateTo$2 INSTANCE$16 = new SuspendAnimationKt$animateTo$2(1, 16);
    public static final SuspendAnimationKt$animateTo$2 INSTANCE$17 = new SuspendAnimationKt$animateTo$2(1, 17);
    public static final SuspendAnimationKt$animateTo$2 INSTANCE$18 = new SuspendAnimationKt$animateTo$2(1, 18);
    public static final SuspendAnimationKt$animateTo$2 INSTANCE$19 = new SuspendAnimationKt$animateTo$2(1, 19);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SuspendAnimationKt$animateTo$2(int i, int i2) {
        super(i);
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return Unit.INSTANCE;
            case 1:
                ((Function0) obj).invoke();
                return Unit.INSTANCE;
            case 2:
                long j = ((DpOffset) obj).packedValue;
                return new AnimationVector2D(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
            case 3:
                AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                return new DpOffset(Trace.m639DpOffsetYgX7TsA(animationVector2D.v1, animationVector2D.v2));
            case 4:
                return new AnimationVector1D(((Dp) obj).value);
            case OffsetKt.Right /* 5 */:
                return new Dp(((AnimationVector1D) obj).value);
            case OffsetKt.End /* 6 */:
                return new AnimationVector1D(((Number) obj).floatValue());
            case 7:
                return Float.valueOf(((AnimationVector1D) obj).value);
            case 8:
                long j2 = ((IntOffset) obj).packedValue;
                return new AnimationVector2D((int) (j2 >> 32), (int) (j2 & 4294967295L));
            case OffsetKt.Start /* 9 */:
                AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                return new IntOffset(TsUtil.IntOffset(Math.round(animationVector2D2.v1), Math.round(animationVector2D2.v2)));
            case OffsetKt.Left /* 10 */:
                long j3 = ((IntSize) obj).packedValue;
                return new AnimationVector2D((int) (j3 >> 32), (int) (j3 & 4294967295L));
            case 11:
                AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                int round = Math.round(animationVector2D3.v1);
                if (round < 0) {
                    round = 0;
                }
                int round2 = Math.round(animationVector2D3.v2);
                return new IntSize(IntSizeKt.IntSize(round, round2 >= 0 ? round2 : 0));
            case 12:
                return new AnimationVector1D(((Number) obj).intValue());
            case 13:
                return Integer.valueOf((int) ((AnimationVector1D) obj).value);
            case 14:
                long j4 = ((Offset) obj).packedValue;
                return new AnimationVector2D(Offset.m281getXimpl(j4), Offset.m282getYimpl(j4));
            case OffsetKt.Horizontal /* 15 */:
                AnimationVector2D animationVector2D4 = (AnimationVector2D) obj;
                return new Offset(TsUtil.Offset(animationVector2D4.v1, animationVector2D4.v2));
            case 16:
                Rect rect = (Rect) obj;
                return new AnimationVector4D(rect.left, rect.top, rect.right, rect.bottom);
            case 17:
                AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                return new Rect(animationVector4D.v1, animationVector4D.v2, animationVector4D.v3, animationVector4D.v4);
            case 18:
                long j5 = ((Size) obj).packedValue;
                return new AnimationVector2D(Size.m294getWidthimpl(j5), Size.m292getHeightimpl(j5));
            default:
                AnimationVector2D animationVector2D5 = (AnimationVector2D) obj;
                return new Size(FragmentManager$FragmentIntentSenderContract.Size(animationVector2D5.v1, animationVector2D5.v2));
        }
    }
}
