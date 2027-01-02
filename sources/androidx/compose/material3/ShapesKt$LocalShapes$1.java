package androidx.compose.material3;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.material3.tokens.TypographyTokens;
import androidx.compose.material3.tokens.TypographyTokensKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class ShapesKt$LocalShapes$1 extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public static final ShapesKt$LocalShapes$1 INSTANCE$1 = new ShapesKt$LocalShapes$1(0, 1);
    public static final ShapesKt$LocalShapes$1 INSTANCE$2 = new ShapesKt$LocalShapes$1(0, 2);
    public static final ShapesKt$LocalShapes$1 INSTANCE$3 = new ShapesKt$LocalShapes$1(0, 3);
    public static final ShapesKt$LocalShapes$1 INSTANCE$4 = new ShapesKt$LocalShapes$1(0, 4);
    public static final ShapesKt$LocalShapes$1 INSTANCE$5 = new ShapesKt$LocalShapes$1(0, 5);
    public static final ShapesKt$LocalShapes$1 INSTANCE$6 = new ShapesKt$LocalShapes$1(0, 6);
    public static final ShapesKt$LocalShapes$1 INSTANCE$7 = new ShapesKt$LocalShapes$1(0, 7);
    public static final ShapesKt$LocalShapes$1 INSTANCE$8 = new ShapesKt$LocalShapes$1(0, 8);
    public static final ShapesKt$LocalShapes$1 INSTANCE$9 = new ShapesKt$LocalShapes$1(0, 9);
    public static final ShapesKt$LocalShapes$1 INSTANCE = new ShapesKt$LocalShapes$1(0, 0);
    public static final ShapesKt$LocalShapes$1 INSTANCE$10 = new ShapesKt$LocalShapes$1(0, 10);
    public static final ShapesKt$LocalShapes$1 INSTANCE$11 = new ShapesKt$LocalShapes$1(0, 11);
    public static final ShapesKt$LocalShapes$1 INSTANCE$12 = new ShapesKt$LocalShapes$1(0, 12);
    public static final ShapesKt$LocalShapes$1 INSTANCE$13 = new ShapesKt$LocalShapes$1(0, 13);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ShapesKt$LocalShapes$1(int i, int i2) {
        super(i);
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return new Shapes();
            case 1:
                return ColorSchemeKt.m205lightColorSchemeCXl9yA$default();
            case 2:
                return Boolean.TRUE;
            case 3:
                return new Color(Color.Black);
            case 4:
                return Boolean.TRUE;
            case OffsetKt.Right /* 5 */:
                return new Dp(48);
            case OffsetKt.End /* 6 */:
                return Boolean.FALSE;
            case 7:
                return UUID.randomUUID();
            case 8:
                return new RippleConfiguration();
            case OffsetKt.Start /* 9 */:
                return Boolean.FALSE;
            case OffsetKt.Left /* 10 */:
                return new Dp(0);
            case 11:
                return TypographyTokensKt.DefaultTextStyle;
            case 12:
                return Boolean.TRUE;
            default:
                return new Typography(TypographyTokens.DisplayLarge, TypographyTokens.DisplayMedium, TypographyTokens.DisplaySmall, TypographyTokens.HeadlineLarge, TypographyTokens.HeadlineMedium, TypographyTokens.HeadlineSmall, TypographyTokens.TitleLarge, TypographyTokens.TitleMedium, TypographyTokens.TitleSmall, TypographyTokens.BodyLarge, TypographyTokens.BodyMedium, TypographyTokens.BodySmall, TypographyTokens.LabelLarge, TypographyTokens.LabelMedium, TypographyTokens.LabelSmall);
        }
    }
}
