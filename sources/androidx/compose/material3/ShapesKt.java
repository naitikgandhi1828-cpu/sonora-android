package androidx.compose.material3;

import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.shape.DpCornerSize;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import coil.network.HttpException;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public abstract class ShapesKt {
    public static final StaticProvidableCompositionLocal LocalShapes = new StaticProvidableCompositionLocal(ShapesKt$LocalShapes$1.INSTANCE);

    public static final Shape getValue(int i, ComposerImpl composerImpl) {
        Shapes shapes = (Shapes) composerImpl.consume(LocalShapes);
        switch (Transition$$ExternalSyntheticOutline0.ordinal(i)) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return shapes.extraLarge;
            case 1:
                return top(shapes.extraLarge);
            case 2:
                return shapes.extraSmall;
            case 3:
                return top(shapes.extraSmall);
            case 4:
                return RoundedCornerShapeKt.CircleShape;
            case OffsetKt.Right /* 5 */:
                return shapes.large;
            case OffsetKt.End /* 6 */:
                RoundedCornerShape roundedCornerShape = shapes.large;
                float f = (float) 0.0d;
                return RoundedCornerShape.copy$default(roundedCornerShape, new DpCornerSize(f), null, new DpCornerSize(f), 6);
            case 7:
                return top(shapes.large);
            case 8:
                return shapes.medium;
            case OffsetKt.Start /* 9 */:
                return ColorKt.RectangleShape;
            case OffsetKt.Left /* 10 */:
                return shapes.small;
            default:
                throw new HttpException();
        }
    }

    public static final RoundedCornerShape top(RoundedCornerShape roundedCornerShape) {
        float f = (float) 0.0d;
        return RoundedCornerShape.copy$default(roundedCornerShape, null, new DpCornerSize(f), new DpCornerSize(f), 3);
    }
}
