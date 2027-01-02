package androidx.compose.foundation.layout;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.NodeCoordinator$drawBlock$1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class SizeKt {
    public static final WrapContentElement WrapContentSizeCenter;
    public static final WrapContentElement WrapContentSizeTopStart;
    public static final WrapContentElement WrapContentWidthCenter;
    public static final WrapContentElement WrapContentWidthStart;
    public static final FillElement FillWholeMaxWidth = new FillElement(1.0f, 2);
    public static final FillElement FillWholeMaxHeight = new FillElement(1.0f, 1);
    public static final FillElement FillWholeMaxSize = new FillElement(1.0f, 3);

    static {
        BiasAlignment.Horizontal horizontal = Alignment.Companion.CenterHorizontally;
        WrapContentWidthCenter = new WrapContentElement(2, false, new NodeCoordinator$drawBlock$1(5, horizontal), horizontal);
        BiasAlignment.Horizontal horizontal2 = Alignment.Companion.Start;
        WrapContentWidthStart = new WrapContentElement(2, false, new NodeCoordinator$drawBlock$1(5, horizontal2), horizontal2);
        BiasAlignment biasAlignment = Alignment.Companion.Center;
        WrapContentSizeCenter = new WrapContentElement(3, false, new NodeCoordinator$drawBlock$1(4, biasAlignment), biasAlignment);
        BiasAlignment biasAlignment2 = Alignment.Companion.TopStart;
        WrapContentSizeTopStart = new WrapContentElement(3, false, new NodeCoordinator$drawBlock$1(4, biasAlignment2), biasAlignment2);
    }

    /* renamed from: defaultMinSize-VpY3zN4$default, reason: not valid java name */
    public static Modifier m96defaultMinSizeVpY3zN4$default(Modifier modifier, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = Float.NaN;
        }
        if ((i & 2) != 0) {
            f2 = Float.NaN;
        }
        return modifier.then(new UnspecifiedConstraintsElement(f, f2));
    }

    public static final Modifier fillMaxHeight(Modifier modifier, float f) {
        return modifier.then(f == 1.0f ? FillWholeMaxHeight : new FillElement(f, 1));
    }

    /* renamed from: height-3ABfNKs, reason: not valid java name */
    public static final Modifier m97height3ABfNKs(Modifier modifier, float f) {
        return modifier.then(new SizeElement(0.0f, f, 0.0f, f, 5));
    }

    /* renamed from: heightIn-VpY3zN4, reason: not valid java name */
    public static final Modifier m98heightInVpY3zN4(Modifier modifier, float f, float f2) {
        return modifier.then(new SizeElement(0.0f, f, 0.0f, f2, 5));
    }

    /* renamed from: heightIn-VpY3zN4$default, reason: not valid java name */
    public static /* synthetic */ Modifier m99heightInVpY3zN4$default(Modifier modifier, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = Float.NaN;
        }
        if ((i & 2) != 0) {
            f2 = Float.NaN;
        }
        return m98heightInVpY3zN4(modifier, f, f2);
    }

    /* renamed from: requiredSize-3ABfNKs, reason: not valid java name */
    public static final Modifier m100requiredSize3ABfNKs(Modifier modifier, float f) {
        return modifier.then(new SizeElement(f, f, f, f, false));
    }

    /* renamed from: requiredSize-VpY3zN4, reason: not valid java name */
    public static final Modifier m101requiredSizeVpY3zN4(Modifier modifier, float f, float f2) {
        return modifier.then(new SizeElement(f, f2, f, f2, false));
    }

    /* renamed from: size-3ABfNKs, reason: not valid java name */
    public static final Modifier m103size3ABfNKs(Modifier modifier, float f) {
        return modifier.then(new SizeElement(f, f, f, f, true));
    }

    /* renamed from: size-VpY3zN4, reason: not valid java name */
    public static final Modifier m104sizeVpY3zN4(Modifier modifier, float f, float f2) {
        return modifier.then(new SizeElement(f, f2, f, f2, true));
    }

    /* renamed from: sizeIn-qDBjuR0, reason: not valid java name */
    public static final Modifier m105sizeInqDBjuR0(Modifier modifier, float f, float f2, float f3, float f4) {
        return modifier.then(new SizeElement(f, f2, f3, f4, true));
    }

    /* renamed from: sizeIn-qDBjuR0$default, reason: not valid java name */
    public static /* synthetic */ Modifier m106sizeInqDBjuR0$default(Modifier modifier, float f, float f2, float f3, int i) {
        if ((i & 2) != 0) {
            f2 = Float.NaN;
        }
        return m105sizeInqDBjuR0(modifier, f, f2, f3, Float.NaN);
    }

    /* renamed from: width-3ABfNKs, reason: not valid java name */
    public static final Modifier m107width3ABfNKs(float f) {
        return new SizeElement(f, 0.0f, f, 0.0f, 10);
    }

    /* renamed from: widthIn-VpY3zN4, reason: not valid java name */
    public static final Modifier m108widthInVpY3zN4(Modifier modifier, float f, float f2) {
        return modifier.then(new SizeElement(f, 0.0f, f2, 0.0f, 10));
    }

    public static Modifier wrapContentSize$default(Modifier modifier) {
        BiasAlignment biasAlignment = Alignment.Companion.Center;
        return modifier.then(biasAlignment.equals(biasAlignment) ? WrapContentSizeCenter : biasAlignment.equals(Alignment.Companion.TopStart) ? WrapContentSizeTopStart : new WrapContentElement(3, false, new NodeCoordinator$drawBlock$1(4, biasAlignment), biasAlignment));
    }

    public static Modifier wrapContentWidth$default(Modifier modifier) {
        BiasAlignment.Horizontal horizontal = Alignment.Companion.CenterHorizontally;
        return modifier.then(Intrinsics.areEqual(horizontal, horizontal) ? WrapContentWidthCenter : Intrinsics.areEqual(horizontal, Alignment.Companion.Start) ? WrapContentWidthStart : new WrapContentElement(2, false, new NodeCoordinator$drawBlock$1(5, horizontal), horizontal));
    }
}
