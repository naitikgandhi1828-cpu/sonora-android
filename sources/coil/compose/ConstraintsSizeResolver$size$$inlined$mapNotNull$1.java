package coil.compose;

import androidx.compose.ui.unit.Constraints;
import coil.size.Dimension;
import coil.size.RealSizeResolver;
import coil.size.Size;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.math.MathKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlowImpl;

/* loaded from: classes.dex */
public final class ConstraintsSizeResolver$size$$inlined$mapNotNull$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ StateFlowImpl $this_unsafeTransform$inlined;

    /* renamed from: coil.compose.ConstraintsSizeResolver$size$$inlined$mapNotNull$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ FlowCollector $this_unsafeFlow;

        /* renamed from: coil.compose.ConstraintsSizeResolver$size$$inlined$mapNotNull$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            public int label;
            public /* synthetic */ Object result;

            public AnonymousClass1(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass2.this.emit(null, this);
            }
        }

        public /* synthetic */ AnonymousClass2(FlowCollector flowCollector, int i) {
            this.$r8$classId = i;
            this.$this_unsafeFlow = flowCollector;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x00ce  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x00da  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1;
            int i;
            AsyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1 asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1;
            int i2;
            Unit unit = Unit.INSTANCE;
            FlowCollector flowCollector = this.$this_unsafeFlow;
            Size size = null;
            Dimension dimension = Dimension.Undefined.INSTANCE;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i3 = anonymousClass1.label;
                        if ((i3 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i3 - Integer.MIN_VALUE;
                            Object obj2 = anonymousClass1.result;
                            i = anonymousClass1.label;
                            if (i == 0) {
                                if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj2);
                                return unit;
                            }
                            ResultKt.throwOnFailure(obj2);
                            long j = ((Constraints) obj).value;
                            RealSizeResolver realSizeResolver = UtilsKt.OriginalSizeResolver;
                            if (!Constraints.m568isZeroimpl(j)) {
                                Dimension pixels = Constraints.m561getHasBoundedWidthimpl(j) ? new Dimension.Pixels(Constraints.m565getMaxWidthimpl(j)) : dimension;
                                if (Constraints.m560getHasBoundedHeightimpl(j)) {
                                    dimension = new Dimension.Pixels(Constraints.m564getMaxHeightimpl(j));
                                }
                                size = new Size(pixels, dimension);
                            }
                            if (size == null) {
                                return unit;
                            }
                            anonymousClass1.label = 1;
                            return flowCollector.emit(size, anonymousClass1) == coroutineSingletons ? coroutineSingletons : unit;
                        }
                    }
                    anonymousClass1 = new AnonymousClass1(continuation);
                    Object obj22 = anonymousClass1.result;
                    i = anonymousClass1.label;
                    if (i == 0) {
                    }
                default:
                    if (continuation instanceof AsyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1) {
                        asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1 = (AsyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1) continuation;
                        int i4 = asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1.label;
                        if ((i4 & Integer.MIN_VALUE) != 0) {
                            asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1.label = i4 - Integer.MIN_VALUE;
                            Object obj3 = asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1.result;
                            i2 = asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1.label;
                            if (i2 == 0) {
                                if (i2 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj3);
                                return unit;
                            }
                            ResultKt.throwOnFailure(obj3);
                            long j2 = ((androidx.compose.ui.geometry.Size) obj).packedValue;
                            if (j2 == 9205357640488583168L) {
                                size = Size.ORIGINAL;
                            } else {
                                RealSizeResolver realSizeResolver2 = UtilsKt.OriginalSizeResolver;
                                if (androidx.compose.ui.geometry.Size.m294getWidthimpl(j2) >= 0.5d && androidx.compose.ui.geometry.Size.m292getHeightimpl(j2) >= 0.5d) {
                                    float m294getWidthimpl = androidx.compose.ui.geometry.Size.m294getWidthimpl(j2);
                                    Dimension pixels2 = (Float.isInfinite(m294getWidthimpl) || Float.isNaN(m294getWidthimpl)) ? dimension : new Dimension.Pixels(MathKt.roundToInt(androidx.compose.ui.geometry.Size.m294getWidthimpl(j2)));
                                    float m292getHeightimpl = androidx.compose.ui.geometry.Size.m292getHeightimpl(j2);
                                    if (!Float.isInfinite(m292getHeightimpl) && !Float.isNaN(m292getHeightimpl)) {
                                        dimension = new Dimension.Pixels(MathKt.roundToInt(androidx.compose.ui.geometry.Size.m292getHeightimpl(j2)));
                                    }
                                    size = new Size(pixels2, dimension);
                                }
                            }
                            if (size == null) {
                                return unit;
                            }
                            asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1.label = 1;
                            return flowCollector.emit(size, asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1) == coroutineSingletons ? coroutineSingletons : unit;
                        }
                    }
                    asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1 = new AsyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1(this, continuation);
                    Object obj32 = asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1.result;
                    i2 = asyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1.label;
                    if (i2 == 0) {
                    }
                    break;
            }
        }
    }

    public /* synthetic */ ConstraintsSizeResolver$size$$inlined$mapNotNull$1(StateFlowImpl stateFlowImpl, int i) {
        this.$r8$classId = i;
        this.$this_unsafeTransform$inlined = stateFlowImpl;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.$this_unsafeTransform$inlined.collect(new AnonymousClass2(flowCollector, 0), continuation);
                break;
            default:
                this.$this_unsafeTransform$inlined.collect(new AnonymousClass2(flowCollector, 1), continuation);
                break;
        }
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }
}
