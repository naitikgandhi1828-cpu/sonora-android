package androidx.compose.ui.text;

import android.text.Layout;
import androidx.compose.animation.FlingCalculator;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.material3.pulltorefresh.PullToRefreshKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.scrollcapture.RelativeScroller;
import androidx.compose.ui.text.android.TextLayout;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.media3.extractor.ts.TsUtil;
import coil.ImageLoader$Builder;
import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* loaded from: classes.dex */
public final class MultiParagraph$fillBoundingBoxes$1 extends Lambda implements Function1 {
    public final /* synthetic */ Object $array;
    public final /* synthetic */ Object $currentArrayStart;
    public final /* synthetic */ Object $currentHeight;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ long $range;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MultiParagraph$fillBoundingBoxes$1(int i, long j, Object obj, Object obj2, Object obj3) {
        super(1);
        this.$r8$classId = i;
        this.$array = obj;
        this.$currentArrayStart = obj2;
        this.$range = j;
        this.$currentHeight = obj3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TextLayout textLayout;
        Layout layout;
        float f;
        float f2;
        float f3;
        long j;
        ImageLoader$Builder imageLoader$Builder;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ParagraphInfo paragraphInfo = (ParagraphInfo) obj;
                int i = paragraphInfo.startIndex;
                long j2 = this.$range;
                int m524getMinimpl = i > TextRange.m524getMinimpl(j2) ? paragraphInfo.startIndex : TextRange.m524getMinimpl(j2);
                int m523getMaximpl = TextRange.m523getMaximpl(j2);
                int i2 = paragraphInfo.endIndex;
                if (i2 >= m523getMaximpl) {
                    i2 = TextRange.m523getMaximpl(j2);
                }
                long TextRange = TextRangeKt.TextRange(paragraphInfo.toLocalIndex(m524getMinimpl), paragraphInfo.toLocalIndex(i2));
                Ref$IntRef ref$IntRef = (Ref$IntRef) this.$currentArrayStart;
                int i3 = ref$IntRef.element;
                AndroidParagraph androidParagraph = paragraphInfo.paragraph;
                int m524getMinimpl2 = TextRange.m524getMinimpl(TextRange);
                int m523getMaximpl2 = TextRange.m523getMaximpl(TextRange);
                TextLayout textLayout2 = androidParagraph.layout;
                Layout layout2 = textLayout2.layout;
                int length = layout2.getText().length();
                if (m524getMinimpl2 < 0) {
                    throw new IllegalArgumentException("startOffset must be > 0");
                }
                if (m524getMinimpl2 >= length) {
                    throw new IllegalArgumentException("startOffset must be less than text length");
                }
                if (m523getMaximpl2 <= m524getMinimpl2) {
                    throw new IllegalArgumentException("endOffset must be greater than startOffset");
                }
                if (m523getMaximpl2 > length) {
                    throw new IllegalArgumentException("endOffset must be smaller or equal to text length");
                }
                int i4 = (m523getMaximpl2 - m524getMinimpl2) * 4;
                float[] fArr = (float[]) this.$array;
                if (fArr.length - i3 < i4) {
                    throw new IllegalArgumentException("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
                }
                int lineForOffset = layout2.getLineForOffset(m524getMinimpl2);
                int lineForOffset2 = layout2.getLineForOffset(m523getMaximpl2 - 1);
                RelativeScroller relativeScroller = new RelativeScroller(textLayout2);
                if (lineForOffset <= lineForOffset2) {
                    while (true) {
                        int lineStart = layout2.getLineStart(lineForOffset);
                        int lineEnd = textLayout2.getLineEnd(lineForOffset);
                        int max = Math.max(m524getMinimpl2, lineStart);
                        int min = Math.min(m523getMaximpl2, lineEnd);
                        float lineTop = textLayout2.getLineTop(lineForOffset);
                        float lineBottom = textLayout2.getLineBottom(lineForOffset);
                        int i5 = i3;
                        int i6 = m524getMinimpl2;
                        int i7 = m523getMaximpl2;
                        boolean z = false;
                        boolean z2 = layout2.getParagraphDirection(lineForOffset) == 1;
                        int i8 = max;
                        int i9 = i5;
                        while (i8 < min) {
                            boolean isRtlCharAt = layout2.isRtlCharAt(i8);
                            if (!z2 || isRtlCharAt) {
                                textLayout = textLayout2;
                                if (z2 && isRtlCharAt) {
                                    z = false;
                                    float f4 = relativeScroller.get(i8, false, false, false);
                                    layout = layout2;
                                    f = relativeScroller.get(i8 + 1, true, true, false);
                                    f2 = f4;
                                } else {
                                    layout = layout2;
                                    z = false;
                                    if (z2 || !isRtlCharAt) {
                                        f = relativeScroller.get(i8, false, false, false);
                                        f2 = relativeScroller.get(i8 + 1, true, true, false);
                                    } else {
                                        f2 = relativeScroller.get(i8, false, false, true);
                                        f = relativeScroller.get(i8 + 1, true, true, true);
                                        z = false;
                                    }
                                }
                            } else {
                                textLayout = textLayout2;
                                f = relativeScroller.get(i8, z, z, true);
                                f2 = relativeScroller.get(i8 + 1, true, true, true);
                                layout = layout2;
                                z = false;
                            }
                            fArr[i9] = f;
                            fArr[i9 + 1] = lineTop;
                            fArr[i9 + 2] = f2;
                            fArr[i9 + 3] = lineBottom;
                            i9 += 4;
                            i8++;
                            textLayout2 = textLayout;
                            layout2 = layout;
                        }
                        TextLayout textLayout3 = textLayout2;
                        Layout layout3 = layout2;
                        if (lineForOffset != lineForOffset2) {
                            lineForOffset++;
                            i3 = i9;
                            m524getMinimpl2 = i6;
                            m523getMaximpl2 = i7;
                            textLayout2 = textLayout3;
                            layout2 = layout3;
                        }
                    }
                }
                int m522getLengthimpl = (TextRange.m522getLengthimpl(TextRange) * 4) + ref$IntRef.element;
                int i10 = ref$IntRef.element;
                while (true) {
                    Ref$FloatRef ref$FloatRef = (Ref$FloatRef) this.$currentHeight;
                    if (i10 >= m522getLengthimpl) {
                        ref$IntRef.element = m522getLengthimpl;
                        ref$FloatRef.element = androidParagraph.getHeight() + ref$FloatRef.element;
                        return Unit.INSTANCE;
                    }
                    int i11 = i10 + 1;
                    float f5 = fArr[i11];
                    float f6 = ref$FloatRef.element;
                    fArr[i11] = f5 + f6;
                    int i12 = i10 + 3;
                    fArr[i12] = fArr[i12] + f6;
                    i10 += 4;
                }
            case 1:
                LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) obj;
                layoutNodeDrawScope.drawContent();
                Rect rect = (Rect) this.$array;
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.$currentArrayStart;
                long j3 = this.$range;
                BlendModeColorFilter blendModeColorFilter = (BlendModeColorFilter) this.$currentHeight;
                CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
                DrawResult drawResult = (DrawResult) canvasDrawScope.drawContext.applicationContext;
                float f7 = rect.left;
                float f8 = rect.top;
                drawResult.translate(f7, f8);
                try {
                    AndroidImageBitmap androidImageBitmap = (AndroidImageBitmap) ref$ObjectRef.element;
                    f3 = f7;
                    try {
                        layoutNodeDrawScope.mo369drawImageAZ2fEMs(androidImageBitmap, (r32 & 2) != 0 ? 0L : 0L, j3, (r32 & 8) != 0 ? 0L : 0L, (r32 & 16) != 0 ? j3 : 0L, (r32 & 32) != 0 ? 1.0f : 0.0f, Fill.INSTANCE, (r32 & 128) != 0 ? null : blendModeColorFilter, 3, (r32 & 512) != 0 ? 1 : 0);
                        ((DrawResult) canvasDrawScope.drawContext.applicationContext).translate(-f3, -f8);
                        return Unit.INSTANCE;
                    } catch (Throwable th) {
                        th = th;
                        ((DrawResult) canvasDrawScope.drawContext.applicationContext).translate(-f3, -f8);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    f3 = f7;
                }
            default:
                DrawScope drawScope = (DrawScope) obj;
                float floatValue = ((Number) ((Function0) this.$array).invoke()).floatValue();
                float max2 = (Math.max(Math.min(1.0f, floatValue) - 0.4f, 0.0f) * 5) / 3;
                float coerceIn = Collections.coerceIn(Math.abs(floatValue) - 1.0f, 0.0f, 2.0f);
                float pow = (((0.4f * max2) - 0.25f) + (coerceIn - (((float) Math.pow(coerceIn, 2)) / 4))) * 0.5f;
                float f9 = 360;
                float f10 = pow * f9;
                float f11 = ((0.8f * max2) + pow) * f9;
                FlingCalculator flingCalculator = new FlingCalculator(pow, f10, f11, Math.min(1.0f, max2));
                float floatValue2 = ((Number) ((State) this.$currentArrayStart).getValue()).floatValue();
                long j4 = this.$range;
                Path path = (Path) this.$currentHeight;
                long mo390getCenterF1C5BW0 = drawScope.mo390getCenterF1C5BW0();
                ImageLoader$Builder drawContext = drawScope.getDrawContext();
                long m649getSizeNHjbRc = drawContext.m649getSizeNHjbRc();
                drawContext.getCanvas().save();
                try {
                    ((DrawResult) drawContext.applicationContext).m249rotateUv8p0NA(pow, mo390getCenterF1C5BW0);
                    float mo59toPx0680j_4 = drawScope.mo59toPx0680j_4(PullToRefreshKt.ArcRadius);
                    float f12 = PullToRefreshKt.StrokeWidth;
                    float mo59toPx0680j_42 = (drawScope.mo59toPx0680j_4(f12) / 2.0f) + mo59toPx0680j_4;
                    long m614getCenteruvyYCjk = FragmentManager$FragmentIntentSenderContract.m614getCenteruvyYCjk(drawScope.mo391getSizeNHjbRc());
                    float m281getXimpl = Offset.m281getXimpl(m614getCenteruvyYCjk) - mo59toPx0680j_42;
                    float m282getYimpl = Offset.m282getYimpl(m614getCenteruvyYCjk) - mo59toPx0680j_42;
                    try {
                        Rect rect2 = new Rect(m281getXimpl, m282getYimpl, Offset.m281getXimpl(m614getCenteruvyYCjk) + mo59toPx0680j_42, Offset.m282getYimpl(m614getCenteruvyYCjk) + mo59toPx0680j_42);
                        try {
                            drawScope.mo366drawArcyD3GUKo(j4, f10, f11 - f10, TsUtil.Offset(m281getXimpl, m282getYimpl), FragmentManager$FragmentIntentSenderContract.Size(rect2.getWidth(), rect2.getHeight()), (r25 & 64) != 0 ? 1.0f : floatValue2, new Stroke(drawScope.mo59toPx0680j_4(f12), 0.0f, 0, 0, null, 26), null, 3);
                            PullToRefreshKt.m235access$drawArrowuDrxG_w(drawScope, path, rect2, j4, floatValue2, flingCalculator);
                            Scale$$ExternalSyntheticOutline0.m(drawContext, m649getSizeNHjbRc);
                            return Unit.INSTANCE;
                        } catch (Throwable th3) {
                            th = th3;
                            j = m649getSizeNHjbRc;
                            imageLoader$Builder = drawContext;
                            Scale$$ExternalSyntheticOutline0.m(imageLoader$Builder, j);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        j = m649getSizeNHjbRc;
                        imageLoader$Builder = drawContext;
                        Scale$$ExternalSyntheticOutline0.m(imageLoader$Builder, j);
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    j = m649getSizeNHjbRc;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiParagraph$fillBoundingBoxes$1(long j, float[] fArr, Ref$IntRef ref$IntRef, Ref$FloatRef ref$FloatRef) {
        super(1);
        this.$r8$classId = 0;
        this.$range = j;
        this.$array = fArr;
        this.$currentArrayStart = ref$IntRef;
        this.$currentHeight = ref$FloatRef;
    }
}
