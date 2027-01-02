package androidx.compose.material3;

import androidx.compose.animation.core.Transition$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.ui.text.TextStyle;
import coil.network.HttpException;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes.dex */
public abstract class TypographyKt {
    public static final StaticProvidableCompositionLocal LocalTypography = new StaticProvidableCompositionLocal(ShapesKt$LocalShapes$1.INSTANCE$13);

    public static final TextStyle getValue(int i, ComposerImpl composerImpl) {
        Typography typography = (Typography) composerImpl.consume(LocalTypography);
        switch (Transition$$ExternalSyntheticOutline0.ordinal(i)) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return typography.bodyLarge;
            case 1:
                return typography.bodyMedium;
            case 2:
                return typography.bodySmall;
            case 3:
                return typography.displayLarge;
            case 4:
                return typography.displayMedium;
            case OffsetKt.Right /* 5 */:
                return typography.displaySmall;
            case OffsetKt.End /* 6 */:
                return typography.headlineLarge;
            case 7:
                return typography.headlineMedium;
            case 8:
                return typography.headlineSmall;
            case OffsetKt.Start /* 9 */:
                return typography.labelLarge;
            case OffsetKt.Left /* 10 */:
                return typography.labelMedium;
            case 11:
                return typography.labelSmall;
            case 12:
                return typography.titleLarge;
            case 13:
                return typography.titleMedium;
            case 14:
                return typography.titleSmall;
            default:
                throw new HttpException();
        }
    }
}
