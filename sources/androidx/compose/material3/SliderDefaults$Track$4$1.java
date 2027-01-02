package androidx.compose.material3;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes.dex */
public final class SliderDefaults$Track$4$1 extends Lambda implements Function2 {
    public final /* synthetic */ Object $colors;
    public final /* synthetic */ boolean $enabled;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SliderDefaults$Track$4$1(int i, Object obj, boolean z) {
        super(2);
        this.$r8$classId = i;
        this.$colors = obj;
        this.$enabled = z;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        Pair pair;
        Object obj4;
        boolean z = this.$enabled;
        Object obj5 = this.$colors;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                DrawScope drawScope = (DrawScope) obj;
                long j = ((Offset) obj2).packedValue;
                SliderDefaults sliderDefaults = SliderDefaults.INSTANCE;
                drawScope.mo368drawCircleVaOC9Bg(((SliderColors) obj5).m223trackColorWaAFU9c$material3_release(z, true), drawScope.mo59toPx0680j_4(SliderDefaults.TrackStopIndicatorSize) / 2.0f, (r20 & 4) != 0 ? drawScope.mo390getCenterF1C5BW0() : j, (r20 & 8) != 0 ? 1.0f : 0.0f, (r20 & 16) != 0 ? Fill.INSTANCE : null, null, 3);
                return Unit.INSTANCE;
            case 1:
                CharSequence $receiver = (CharSequence) obj;
                int intValue = ((Number) obj2).intValue();
                Intrinsics.checkNotNullParameter($receiver, "$this$$receiver");
                int indexOfAny = StringsKt.indexOfAny($receiver, (char[]) obj5, intValue, z);
                if (indexOfAny < 0) {
                    return null;
                }
                return new Pair(Integer.valueOf(indexOfAny), 1);
            default:
                CharSequence $receiver2 = (CharSequence) obj;
                int intValue2 = ((Number) obj2).intValue();
                Intrinsics.checkNotNullParameter($receiver2, "$this$$receiver");
                List list = (List) obj5;
                boolean z2 = this.$enabled;
                if (z2 || list.size() != 1) {
                    if (intValue2 < 0) {
                        intValue2 = 0;
                    }
                    IntRange intRange = new IntRange(intValue2, $receiver2.length(), 1);
                    boolean z3 = $receiver2 instanceof String;
                    int i = intRange.step;
                    int i2 = intRange.last;
                    if (z3) {
                        if ((i > 0 && intValue2 <= i2) || (i < 0 && i2 <= intValue2)) {
                            while (true) {
                                Iterator it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        obj4 = it.next();
                                        String str = (String) obj4;
                                        if (StringsKt__StringsJVMKt.regionMatches(str, 0, (String) $receiver2, intValue2, str.length(), z2)) {
                                        }
                                    } else {
                                        obj4 = null;
                                    }
                                }
                                String str2 = (String) obj4;
                                if (str2 != null) {
                                    pair = new Pair(Integer.valueOf(intValue2), str2);
                                } else if (intValue2 != i2) {
                                    intValue2 += i;
                                }
                            }
                        }
                        pair = null;
                    } else {
                        if ((i > 0 && intValue2 <= i2) || (i < 0 && i2 <= intValue2)) {
                            while (true) {
                                Iterator it2 = list.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        obj3 = it2.next();
                                        String str3 = (String) obj3;
                                        if (StringsKt.regionMatchesImpl(str3, 0, $receiver2, intValue2, str3.length(), z2)) {
                                        }
                                    } else {
                                        obj3 = null;
                                    }
                                }
                                String str4 = (String) obj3;
                                if (str4 != null) {
                                    pair = new Pair(Integer.valueOf(intValue2), str4);
                                } else if (intValue2 != i2) {
                                    intValue2 += i;
                                }
                            }
                        }
                        pair = null;
                    }
                } else {
                    String str5 = (String) CollectionsKt.single(list);
                    int indexOf$default = StringsKt.indexOf$default($receiver2, str5, intValue2, false, 4);
                    if (indexOf$default >= 0) {
                        pair = new Pair(Integer.valueOf(indexOf$default), str5);
                    }
                    pair = null;
                }
                if (pair == null) {
                    return null;
                }
                return new Pair(pair.first, Integer.valueOf(((String) pair.second).length()));
        }
    }
}
