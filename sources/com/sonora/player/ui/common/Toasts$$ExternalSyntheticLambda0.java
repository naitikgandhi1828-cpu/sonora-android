package com.sonora.player.ui.common;

import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathNode;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.LoadedFontFamily;
import androidx.compose.ui.unit.DensityKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.core.view.WindowCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.extractor.ts.TsUtil;
import coil.size.Dimension;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.App;
import com.sonora.player.ui.settings.SettingsEntryKt$StorageSection$3$1$1;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.coroutines.JobKt;
import kotlinx.serialization.json.JsonLiteralSerializer;
import kotlinx.serialization.json.JsonNullSerializer;
import kotlinx.serialization.json.JsonObjectSerializer;
import kotlinx.serialization.json.JsonPrimitiveSerializer;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final /* synthetic */ class Toasts$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ Toasts$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object createFailure;
        Object obj = FontFamily.Default;
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                return new Handler(Looper.getMainLooper());
            case 1:
                ImageVector replay = TsUtil.getReplay();
                ImageVector.Builder builder = new ImageVector.Builder("GoForward", replay.defaultWidth, replay.defaultHeight, replay.viewportWidth, replay.viewportHeight, false, 224);
                float f = replay.viewportWidth / 2.0f;
                int i = VectorKt.$r8$clinit;
                EmptyList emptyList = EmptyList.INSTANCE;
                if (builder.isConsumed) {
                    TsUtil.throwIllegalStateException("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                    throw null;
                }
                builder.nodes.add(new ImageVector.Builder.GroupParams("", 0.0f, f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, emptyList, 512));
                Dimension.copyChildren(replay.root, builder);
                builder.clearGroup();
                return builder.build();
            case 2:
                ImageVector imageVector = TsUtil._checkCircle;
                if (imageVector != null) {
                    return imageVector;
                }
                ImageVector.Builder builder2 = new ImageVector.Builder("Outlined.CheckCircle", 24.0f, 24.0f, 24.0f, 24.0f, false, 96);
                int i2 = VectorKt.$r8$clinit;
                SolidColor solidColor = new SolidColor(Color.Black);
                Stack m = Scale$$ExternalSyntheticOutline0.m(12.0f, 2.0f);
                m.curveTo(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                m.reflectiveCurveToRelative(4.48f, 10.0f, 10.0f, 10.0f);
                m.reflectiveCurveToRelative(10.0f, -4.48f, 10.0f, -10.0f);
                m.reflectiveCurveTo(17.52f, 2.0f, 12.0f, 2.0f);
                m.close();
                m.moveTo(12.0f, 20.0f);
                m.curveToRelative(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
                m.reflectiveCurveToRelative(3.59f, -8.0f, 8.0f, -8.0f);
                m.reflectiveCurveToRelative(8.0f, 3.59f, 8.0f, 8.0f);
                m.reflectiveCurveToRelative(-3.59f, 8.0f, -8.0f, 8.0f);
                Scale$$ExternalSyntheticOutline0.m(m, 16.59f, 7.58f, 10.0f, 14.17f);
                m.lineToRelative(-2.59f, -2.58f);
                m.lineTo(6.0f, 13.0f);
                m.lineToRelative(4.0f, 4.0f);
                m.lineToRelative(8.0f, -8.0f);
                m.close();
                ImageVector.Builder.m397addPathoIyEayM$default(builder2, m.backing, solidColor);
                ImageVector build = builder2.build();
                TsUtil._checkCircle = build;
                return build;
            case 3:
                ImageVector imageVector2 = TsUtil._checkCircle$1;
                if (imageVector2 != null) {
                    return imageVector2;
                }
                ImageVector.Builder builder3 = new ImageVector.Builder("Rounded.CheckCircle", 24.0f, 24.0f, 24.0f, 24.0f, false, 96);
                int i3 = VectorKt.$r8$clinit;
                SolidColor solidColor2 = new SolidColor(Color.Black);
                Stack m2 = Scale$$ExternalSyntheticOutline0.m(12.0f, 2.0f);
                m2.curveTo(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                m2.reflectiveCurveToRelative(4.48f, 10.0f, 10.0f, 10.0f);
                m2.reflectiveCurveToRelative(10.0f, -4.48f, 10.0f, -10.0f);
                m2.reflectiveCurveTo(17.52f, 2.0f, 12.0f, 2.0f);
                Scale$$ExternalSyntheticOutline0.m(m2, 9.29f, 16.29f, 5.7f, 12.7f);
                m2.curveToRelative(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
                m2.curveToRelative(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
                m2.lineTo(10.0f, 14.17f);
                m2.lineToRelative(6.88f, -6.88f);
                m2.curveToRelative(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
                m2.curveToRelative(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
                m2.lineToRelative(-7.59f, 7.59f);
                m2.curveToRelative(-0.38f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
                m2.close();
                ImageVector.Builder.m397addPathoIyEayM$default(builder3, m2.backing, solidColor2);
                ImageVector build2 = builder3.build();
                TsUtil._checkCircle$1 = build2;
                return build2;
            case 4:
                return MathHelpersKt.getEarbuds();
            case OffsetKt.Right /* 5 */:
                ImageVector imageVector3 = DensityKt._verified;
                if (imageVector3 != null) {
                    return imageVector3;
                }
                ImageVector.Builder builder4 = new ImageVector.Builder("Outlined.Verified", 24.0f, 24.0f, 24.0f, 24.0f, false, 96);
                int i4 = VectorKt.$r8$clinit;
                long j = Color.Black;
                SolidColor solidColor3 = new SolidColor(j);
                Stack stack = new Stack(1);
                stack.moveTo(23.0f, 11.99f);
                stack.lineToRelative(-2.44f, -2.79f);
                stack.lineToRelative(0.34f, -3.69f);
                stack.lineToRelative(-3.61f, -0.82f);
                stack.lineTo(15.4f, 1.5f);
                stack.lineTo(12.0f, 2.96f);
                stack.lineTo(8.6f, 1.5f);
                stack.lineTo(6.71f, 4.69f);
                stack.lineTo(3.1f, 5.5f);
                stack.lineTo(3.44f, 9.2f);
                stack.lineTo(1.0f, 11.99f);
                stack.lineToRelative(2.44f, 2.79f);
                stack.lineToRelative(-0.34f, 3.7f);
                stack.lineToRelative(3.61f, 0.82f);
                stack.lineTo(8.6f, 22.5f);
                stack.lineToRelative(3.4f, -1.47f);
                stack.lineToRelative(3.4f, 1.46f);
                stack.lineToRelative(1.89f, -3.19f);
                stack.lineToRelative(3.61f, -0.82f);
                stack.lineToRelative(-0.34f, -3.69f);
                stack.lineTo(23.0f, 11.99f);
                stack.close();
                stack.moveTo(19.05f, 13.47f);
                stack.lineToRelative(-0.56f, 0.65f);
                stack.lineToRelative(0.08f, 0.85f);
                stack.lineToRelative(0.18f, 1.95f);
                stack.lineToRelative(-1.9f, 0.43f);
                stack.lineToRelative(-0.84f, 0.19f);
                stack.lineToRelative(-0.44f, 0.74f);
                stack.lineToRelative(-0.99f, 1.68f);
                stack.lineToRelative(-1.78f, -0.77f);
                stack.lineTo(12.0f, 18.85f);
                stack.lineToRelative(-0.79f, 0.34f);
                stack.lineToRelative(-1.78f, 0.77f);
                stack.lineToRelative(-0.99f, -1.67f);
                stack.lineToRelative(-0.44f, -0.74f);
                stack.lineToRelative(-0.84f, -0.19f);
                stack.lineToRelative(-1.9f, -0.43f);
                stack.lineToRelative(0.18f, -1.96f);
                stack.lineToRelative(0.08f, -0.85f);
                stack.lineToRelative(-0.56f, -0.65f);
                stack.lineToRelative(-1.29f, -1.47f);
                stack.lineToRelative(1.29f, -1.48f);
                stack.lineToRelative(0.56f, -0.65f);
                stack.lineTo(5.43f, 9.01f);
                stack.lineTo(5.25f, 7.07f);
                stack.lineToRelative(1.9f, -0.43f);
                stack.lineToRelative(0.84f, -0.19f);
                stack.lineToRelative(0.44f, -0.74f);
                stack.lineToRelative(0.99f, -1.68f);
                stack.lineToRelative(1.78f, 0.77f);
                stack.lineTo(12.0f, 5.14f);
                stack.lineToRelative(0.79f, -0.34f);
                stack.lineToRelative(1.78f, -0.77f);
                stack.lineToRelative(0.99f, 1.68f);
                stack.lineToRelative(0.44f, 0.74f);
                stack.lineToRelative(0.84f, 0.19f);
                stack.lineToRelative(1.9f, 0.43f);
                stack.lineToRelative(-0.18f, 1.95f);
                stack.lineToRelative(-0.08f, 0.85f);
                stack.lineToRelative(0.56f, 0.65f);
                stack.lineToRelative(1.29f, 1.47f);
                stack.lineTo(19.05f, 13.47f);
                stack.close();
                SolidColor m3 = ErrorCode$EnumUnboxingLocalUtility.m(builder4, stack.backing, solidColor3, j);
                ArrayList arrayList = new ArrayList(32);
                arrayList.add(new PathNode.MoveTo(10.09f, 13.75f));
                arrayList.add(new PathNode.RelativeLineTo(-2.32f, -2.33f));
                arrayList.add(new PathNode.RelativeLineTo(-1.48f, 1.49f));
                arrayList.add(new PathNode.RelativeLineTo(3.8f, 3.81f));
                arrayList.add(new PathNode.RelativeLineTo(7.34f, -7.36f));
                arrayList.add(new PathNode.RelativeLineTo(-1.48f, -1.49f));
                arrayList.add(PathNode.Close.INSTANCE);
                ImageVector.Builder.m397addPathoIyEayM$default(builder4, arrayList, m3);
                ImageVector build3 = builder4.build();
                DensityKt._verified = build3;
                return build3;
            case OffsetKt.End /* 6 */:
                ImageVector imageVector4 = MathKt._keyboardArrowDown;
                if (imageVector4 != null) {
                    return imageVector4;
                }
                ImageVector.Builder builder5 = new ImageVector.Builder("Rounded.KeyboardArrowDown", 24.0f, 24.0f, 24.0f, 24.0f, false, 96);
                int i5 = VectorKt.$r8$clinit;
                SolidColor solidColor4 = new SolidColor(Color.Black);
                Stack m15m = Scale$$ExternalSyntheticOutline0.m15m(8.12f, 9.29f, 12.0f, 13.17f);
                m15m.lineToRelative(3.88f, -3.88f);
                m15m.curveToRelative(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
                m15m.curveToRelative(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
                m15m.lineToRelative(-4.59f, 4.59f);
                m15m.curveToRelative(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
                m15m.lineTo(6.7f, 10.7f);
                m15m.curveToRelative(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
                m15m.curveToRelative(0.39f, -0.38f, 1.03f, -0.39f, 1.42f, 0.0f);
                m15m.close();
                ImageVector.Builder.m397addPathoIyEayM$default(builder5, m15m.backing, solidColor4);
                ImageVector build4 = builder5.build();
                MathKt._keyboardArrowDown = build4;
                return build4;
            case 7:
                ImageVector imageVector5 = WindowCompat._keyboardArrowRight;
                if (imageVector5 != null) {
                    return imageVector5;
                }
                ImageVector.Builder builder6 = new ImageVector.Builder("AutoMirrored.Rounded.KeyboardArrowRight", 24.0f, 24.0f, 24.0f, 24.0f, true, 96);
                int i6 = VectorKt.$r8$clinit;
                SolidColor solidColor5 = new SolidColor(Color.Black);
                Stack m15m2 = Scale$$ExternalSyntheticOutline0.m15m(9.29f, 15.88f, 13.17f, 12.0f);
                m15m2.lineTo(9.29f, 8.12f);
                m15m2.curveToRelative(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
                m15m2.curveToRelative(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
                m15m2.lineToRelative(4.59f, 4.59f);
                m15m2.curveToRelative(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
                m15m2.lineTo(10.7f, 17.3f);
                m15m2.curveToRelative(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
                m15m2.curveToRelative(-0.38f, -0.39f, -0.39f, -1.03f, 0.0f, -1.42f);
                m15m2.close();
                ImageVector.Builder.m397addPathoIyEayM$default(builder6, m15m2.backing, solidColor5);
                ImageVector build5 = builder6.build();
                WindowCompat._keyboardArrowRight = build5;
                return build5;
            case 8:
                ImageVector imageVector6 = MathKt._manageSearch;
                if (imageVector6 != null) {
                    return imageVector6;
                }
                ImageVector.Builder builder7 = new ImageVector.Builder("AutoMirrored.Rounded.ManageSearch", 24.0f, 24.0f, 24.0f, 24.0f, true, 96);
                int i7 = VectorKt.$r8$clinit;
                SolidColor solidColor6 = new SolidColor(Color.Black);
                Stack stack2 = new Stack(1);
                stack2.moveTo(6.0f, 9.0f);
                stack2.horizontalLineTo(3.0f);
                stack2.curveTo(2.45f, 9.0f, 2.0f, 8.55f, 2.0f, 8.0f);
                stack2.verticalLineToRelative(0.0f);
                stack2.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                stack2.horizontalLineToRelative(3.0f);
                stack2.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                stack2.verticalLineToRelative(0.0f);
                stack2.curveTo(7.0f, 8.55f, 6.55f, 9.0f, 6.0f, 9.0f);
                stack2.close();
                stack2.moveTo(6.0f, 12.0f);
                stack2.horizontalLineTo(3.0f);
                stack2.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                stack2.verticalLineToRelative(0.0f);
                stack2.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                stack2.horizontalLineToRelative(3.0f);
                stack2.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                stack2.verticalLineToRelative(0.0f);
                stack2.curveTo(7.0f, 12.45f, 6.55f, 12.0f, 6.0f, 12.0f);
                stack2.close();
                stack2.moveTo(19.88f, 18.29f);
                stack2.lineToRelative(-3.12f, -3.12f);
                stack2.curveToRelative(-0.86f, 0.56f, -1.89f, 0.88f, -3.0f, 0.82f);
                stack2.curveToRelative(-2.37f, -0.11f, -4.4f, -1.96f, -4.72f, -4.31f);
                stack2.curveTo(8.6f, 8.33f, 11.49f, 5.5f, 14.87f, 6.07f);
                stack2.curveToRelative(1.95f, 0.33f, 3.57f, 1.85f, 4.0f, 3.78f);
                stack2.curveToRelative(0.33f, 1.46f, 0.01f, 2.82f, -0.7f, 3.9f);
                stack2.lineToRelative(3.13f, 3.13f);
                stack2.curveToRelative(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
                stack2.lineToRelative(0.0f, 0.0f);
                stack2.curveTo(20.91f, 18.68f, 20.27f, 18.68f, 19.88f, 18.29f);
                stack2.close();
                stack2.moveTo(17.0f, 11.0f);
                stack2.curveToRelative(0.0f, -1.65f, -1.35f, -3.0f, -3.0f, -3.0f);
                stack2.reflectiveCurveToRelative(-3.0f, 1.35f, -3.0f, 3.0f);
                stack2.reflectiveCurveToRelative(1.35f, 3.0f, 3.0f, 3.0f);
                stack2.reflectiveCurveTo(17.0f, 12.65f, 17.0f, 11.0f);
                stack2.close();
                stack2.moveTo(3.0f, 19.0f);
                stack2.horizontalLineToRelative(8.0f);
                stack2.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                stack2.verticalLineToRelative(0.0f);
                stack2.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                stack2.horizontalLineTo(3.0f);
                stack2.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                stack2.verticalLineToRelative(0.0f);
                stack2.curveTo(2.0f, 18.55f, 2.45f, 19.0f, 3.0f, 19.0f);
                stack2.close();
                ImageVector.Builder.m397addPathoIyEayM$default(builder7, stack2.backing, solidColor6);
                ImageVector build6 = builder7.build();
                MathKt._manageSearch = build6;
                return build6;
            case OffsetKt.Start /* 9 */:
                return Theme.ember;
            case OffsetKt.Left /* 10 */:
                StaticProvidableCompositionLocal staticProvidableCompositionLocal = SonoraThemeKt.LocalTheme;
                return unit;
            case 11:
                throw new IllegalStateException("LocalThemeManager is read outside SonoraTheme { }");
            case 12:
                StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = SonoraThemeKt.LocalTheme;
                return obj;
            case 13:
                return new Dp(0);
            case 14:
                StaticProvidableCompositionLocal staticProvidableCompositionLocal3 = SonoraThemeKt.LocalTheme;
                return null;
            case OffsetKt.Horizontal /* 15 */:
                return new Toasts$$ExternalSyntheticLambda0(10);
            case 16:
                try {
                    Typeface create = Typeface.create("google-sans", 0);
                    Intrinsics.checkNotNullExpressionValue(create, "create(...)");
                    createFailure = new LoadedFontFamily(new ViewModelProvider(create));
                } catch (Throwable th) {
                    createFailure = ResultKt.createFailure(th);
                }
                if (!(createFailure instanceof Result.Failure)) {
                    obj = createFailure;
                }
                return (FontFamily) obj;
            case 17:
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = Toasts.current$delegate;
                Toasts.current$delegate.setValue(null);
                return unit;
            case 18:
                return AnchoredGroupPath.mutableIntStateOf(0);
            case 19:
                throw new IllegalStateException("No Navigator here: wrap the content in NavigatorHost");
            case 20:
                return AnchoredGroupPath.mutableStateOf(Boolean.FALSE, NeverEqualPolicy.INSTANCE$3);
            case 21:
                return AnchoredGroupPath.mutableStateOf(Boolean.FALSE, NeverEqualPolicy.INSTANCE$3);
            case 22:
                return AnchoredGroupPath.mutableStateOf(Boolean.FALSE, NeverEqualPolicy.INSTANCE$3);
            case 23:
                return AnchoredGroupPath.mutableStateOf(Boolean.FALSE, NeverEqualPolicy.INSTANCE$3);
            case 24:
                return AnchoredGroupPath.mutableStateOf(Boolean.FALSE, NeverEqualPolicy.INSTANCE$3);
            case 25:
                JobKt.launch$default(App.scope, null, null, new SettingsEntryKt$StorageSection$3$1$1(2, null), 3);
                return unit;
            case 26:
                return JsonPrimitiveSerializer.descriptor;
            case 27:
                return JsonNullSerializer.descriptor;
            case 28:
                return JsonLiteralSerializer.descriptor;
            default:
                return JsonObjectSerializer.descriptor;
        }
    }
}
