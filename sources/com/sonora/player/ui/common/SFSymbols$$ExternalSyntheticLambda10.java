package com.sonora.player.ui.common;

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
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.unit.DensityKt;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.core.view.WindowCompat;
import androidx.fragment.app.FragmentManager$FragmentIntentSenderContract;
import androidx.media3.extractor.ts.TsUtil;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.browse.SearchScope;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.math.MathKt;
import okhttp3.internal.http2.ErrorCode$EnumUnboxingLocalUtility;

/* loaded from: classes.dex */
public final /* synthetic */ class SFSymbols$$ExternalSyntheticLambda10 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ SFSymbols$$ExternalSyntheticLambda10(int i) {
        this.$r8$classId = i;
    }

    private final Object invoke$com$sonora$player$ui$common$SFSymbols$$ExternalSyntheticLambda11() {
        ImageVector imageVector = MathHelpersKt._tv;
        if (imageVector != null) {
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Rounded.Tv", 24.0f, 24.0f, 24.0f, 24.0f, false, 96);
        int i = VectorKt.$r8$clinit;
        SolidColor solidColor = new SolidColor(Color.Black);
        Stack m15m = Scale$$ExternalSyntheticOutline0.m15m(21.0f, 3.0f, 3.0f, 3.0f);
        m15m.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        m15m.verticalLineToRelative(12.0f);
        m15m.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        m15m.horizontalLineToRelative(5.0f);
        m15m.verticalLineToRelative(1.0f);
        m15m.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        m15m.horizontalLineToRelative(6.0f);
        m15m.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        m15m.verticalLineToRelative(-1.0f);
        m15m.horizontalLineToRelative(5.0f);
        m15m.curveToRelative(1.1f, 0.0f, 1.99f, -0.9f, 1.99f, -2.0f);
        m15m.lineTo(23.0f, 5.0f);
        m15m.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        Scale$$ExternalSyntheticOutline0.m(m15m, 20.0f, 17.0f, 4.0f, 17.0f);
        m15m.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        m15m.lineTo(3.0f, 6.0f);
        m15m.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        m15m.horizontalLineToRelative(16.0f);
        m15m.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        m15m.verticalLineToRelative(10.0f);
        m15m.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        m15m.close();
        ImageVector.Builder.m397addPathoIyEayM$default(builder, m15m.backing, solidColor);
        ImageVector build = builder.build();
        MathHelpersKt._tv = build;
        return build;
    }

    private final Object invoke$com$sonora$player$ui$common$SFSymbols$$ExternalSyntheticLambda113() {
        ImageVector imageVector = FragmentManager$FragmentIntentSenderContract._localFireDepartment;
        if (imageVector != null) {
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Rounded.LocalFireDepartment", 24.0f, 24.0f, 24.0f, 24.0f, false, 96);
        int i = VectorKt.$r8$clinit;
        long j = Color.Black;
        SolidColor solidColor = new SolidColor(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new PathNode.MoveTo(12.0f, 12.9f));
        arrayList.add(new PathNode.RelativeLineTo(-2.03f, 2.0f));
        arrayList.add(new PathNode.RelativeCurveTo(-0.46f, 0.46f, -0.82f, 1.03f, -0.93f, 1.67f));
        arrayList.add(new PathNode.CurveTo(8.74f, 18.41f, 10.18f, 20.0f, 12.0f, 20.0f));
        arrayList.add(new PathNode.RelativeReflectiveCurveTo(3.26f, -1.59f, 2.96f, -3.42f));
        arrayList.add(new PathNode.RelativeCurveTo(-0.11f, -0.64f, -0.46f, -1.22f, -0.93f, -1.67f));
        arrayList.add(new PathNode.LineTo(12.0f, 12.9f));
        arrayList.add(PathNode.Close.INSTANCE);
        ImageVector.Builder.m397addPathoIyEayM$default(builder, arrayList, solidColor);
        SolidColor solidColor2 = new SolidColor(j);
        Stack m15m = Scale$$ExternalSyntheticOutline0.m15m(15.56f, 6.55f, 15.56f, 6.55f);
        m15m.curveTo(14.38f, 8.02f, 12.0f, 7.19f, 12.0f, 5.3f);
        m15m.verticalLineTo(3.77f);
        m15m.curveToRelative(0.0f, -0.8f, -0.89f, -1.28f, -1.55f, -0.84f);
        m15m.curveTo(8.12f, 4.49f, 4.0f, 7.97f, 4.0f, 13.0f);
        m15m.curveToRelative(0.0f, 2.92f, 1.56f, 5.47f, 3.89f, 6.86f);
        m15m.curveToRelative(-0.71f, -1.02f, -1.06f, -2.31f, -0.81f, -3.68f);
        m15m.curveToRelative(0.19f, -1.04f, 0.75f, -1.98f, 1.51f, -2.72f);
        m15m.lineToRelative(2.71f, -2.67f);
        m15m.curveToRelative(0.39f, -0.38f, 1.01f, -0.38f, 1.4f, 0.0f);
        m15m.lineToRelative(2.73f, 2.69f);
        m15m.curveToRelative(0.74f, 0.73f, 1.3f, 1.65f, 1.48f, 2.68f);
        m15m.curveToRelative(0.25f, 1.36f, -0.07f, 2.64f, -0.77f, 3.66f);
        m15m.curveToRelative(1.89f, -1.15f, 3.29f, -3.06f, 3.71f, -5.3f);
        m15m.curveToRelative(0.61f, -3.27f, -0.81f, -6.37f, -3.22f, -8.1f);
        m15m.curveTo(16.3f, 6.17f, 15.83f, 6.22f, 15.56f, 6.55f);
        m15m.close();
        ImageVector.Builder.m397addPathoIyEayM$default(builder, m15m.backing, solidColor2);
        ImageVector build = builder.build();
        FragmentManager$FragmentIntentSenderContract._localFireDepartment = build;
        return build;
    }

    private final Object invoke$com$sonora$player$ui$common$SFSymbols$$ExternalSyntheticLambda114() {
        ImageVector imageVector = MathHelpersKt._folder;
        if (imageVector != null) {
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Outlined.Folder", 24.0f, 24.0f, 24.0f, 24.0f, false, 96);
        int i = VectorKt.$r8$clinit;
        SolidColor solidColor = new SolidColor(Color.Black);
        Stack stack = new Stack(1);
        stack.moveTo(9.17f, 6.0f);
        stack.lineToRelative(2.0f, 2.0f);
        stack.horizontalLineTo(20.0f);
        stack.verticalLineToRelative(10.0f);
        stack.horizontalLineTo(4.0f);
        stack.verticalLineTo(6.0f);
        stack.horizontalLineToRelative(5.17f);
        stack.moveTo(10.0f, 4.0f);
        stack.horizontalLineTo(4.0f);
        stack.curveToRelative(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        stack.lineTo(2.0f, 18.0f);
        stack.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        stack.horizontalLineToRelative(16.0f);
        stack.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        stack.verticalLineTo(8.0f);
        stack.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        stack.horizontalLineToRelative(-8.0f);
        stack.lineToRelative(-2.0f, -2.0f);
        stack.close();
        ImageVector.Builder.m397addPathoIyEayM$default(builder, stack.backing, solidColor);
        ImageVector build = builder.build();
        MathHelpersKt._folder = build;
        return build;
    }

    private final Object invoke$com$sonora$player$ui$common$SFSymbols$$ExternalSyntheticLambda115() {
        ImageVector imageVector = FragmentManager$FragmentIntentSenderContract._createNewFolder;
        if (imageVector != null) {
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Outlined.CreateNewFolder", 24.0f, 24.0f, 24.0f, 24.0f, false, 96);
        int i = VectorKt.$r8$clinit;
        SolidColor solidColor = new SolidColor(Color.Black);
        Stack stack = new Stack(1);
        stack.moveTo(20.0f, 6.0f);
        stack.horizontalLineToRelative(-8.0f);
        stack.lineToRelative(-2.0f, -2.0f);
        stack.lineTo(4.0f, 4.0f);
        stack.curveToRelative(-1.11f, 0.0f, -1.99f, 0.89f, -1.99f, 2.0f);
        stack.lineTo(2.0f, 18.0f);
        stack.curveToRelative(0.0f, 1.11f, 0.89f, 2.0f, 2.0f, 2.0f);
        stack.horizontalLineToRelative(16.0f);
        stack.curveToRelative(1.11f, 0.0f, 2.0f, -0.89f, 2.0f, -2.0f);
        stack.lineTo(22.0f, 8.0f);
        stack.curveToRelative(0.0f, -1.11f, -0.89f, -2.0f, -2.0f, -2.0f);
        Scale$$ExternalSyntheticOutline0.m(stack, 20.0f, 18.0f, 4.0f, 18.0f);
        stack.lineTo(4.0f, 6.0f);
        stack.horizontalLineToRelative(5.17f);
        stack.lineToRelative(2.0f, 2.0f);
        stack.lineTo(20.0f, 8.0f);
        stack.verticalLineToRelative(10.0f);
        stack.close();
        stack.moveTo(12.0f, 14.0f);
        stack.horizontalLineToRelative(2.0f);
        stack.verticalLineToRelative(2.0f);
        stack.horizontalLineToRelative(2.0f);
        stack.verticalLineToRelative(-2.0f);
        stack.horizontalLineToRelative(2.0f);
        stack.verticalLineToRelative(-2.0f);
        stack.horizontalLineToRelative(-2.0f);
        stack.verticalLineToRelative(-2.0f);
        stack.horizontalLineToRelative(-2.0f);
        stack.verticalLineToRelative(2.0f);
        stack.horizontalLineToRelative(-2.0f);
        stack.close();
        ImageVector.Builder.m397addPathoIyEayM$default(builder, stack.backing, solidColor);
        ImageVector build = builder.build();
        FragmentManager$FragmentIntentSenderContract._createNewFolder = build;
        return build;
    }

    private final Object invoke$com$sonora$player$ui$common$SFSymbols$$ExternalSyntheticLambda116() {
        ImageVector imageVector = TextUnitKt._folder;
        if (imageVector != null) {
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Rounded.Folder", 24.0f, 24.0f, 24.0f, 24.0f, false, 96);
        int i = VectorKt.$r8$clinit;
        SolidColor solidColor = new SolidColor(Color.Black);
        Stack m = Scale$$ExternalSyntheticOutline0.m(10.59f, 4.59f);
        m.curveTo(10.21f, 4.21f, 9.7f, 4.0f, 9.17f, 4.0f);
        m.horizontalLineTo(4.0f);
        m.curveToRelative(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        m.lineTo(2.0f, 18.0f);
        m.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        m.horizontalLineToRelative(16.0f);
        m.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        m.verticalLineTo(8.0f);
        m.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        m.horizontalLineToRelative(-8.0f);
        m.lineToRelative(-1.41f, -1.41f);
        m.close();
        ImageVector.Builder.m397addPathoIyEayM$default(builder, m.backing, solidColor);
        ImageVector build = builder.build();
        TextUnitKt._folder = build;
        return build;
    }

    private final Object invoke$com$sonora$player$ui$common$SFSymbols$$ExternalSyntheticLambda122() {
        ImageVector imageVector = DensityKt._piano;
        if (imageVector != null) {
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Rounded.Piano", 24.0f, 24.0f, 24.0f, 24.0f, false, 96);
        int i = VectorKt.$r8$clinit;
        SolidColor solidColor = new SolidColor(Color.Black);
        Stack stack = new Stack(1);
        stack.moveTo(19.0f, 3.0f);
        stack.horizontalLineTo(5.0f);
        stack.curveTo(3.9f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
        stack.verticalLineToRelative(14.0f);
        stack.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        stack.horizontalLineToRelative(14.0f);
        stack.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        stack.verticalLineTo(5.0f);
        stack.curveTo(21.0f, 3.9f, 20.1f, 3.0f, 19.0f, 3.0f);
        stack.close();
        stack.moveTo(14.0f, 14.5f);
        stack.horizontalLineToRelative(0.25f);
        stack.verticalLineTo(19.0f);
        stack.horizontalLineToRelative(-4.5f);
        stack.verticalLineToRelative(-4.5f);
        stack.horizontalLineTo(10.0f);
        stack.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        stack.verticalLineTo(5.0f);
        stack.horizontalLineToRelative(2.0f);
        stack.verticalLineToRelative(8.5f);
        stack.curveTo(13.0f, 14.05f, 13.45f, 14.5f, 14.0f, 14.5f);
        stack.close();
        stack.moveTo(5.0f, 5.0f);
        stack.horizontalLineToRelative(2.0f);
        stack.verticalLineToRelative(8.5f);
        stack.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        stack.horizontalLineToRelative(0.25f);
        stack.verticalLineTo(19.0f);
        stack.horizontalLineTo(5.0f);
        stack.verticalLineTo(5.0f);
        stack.close();
        stack.moveTo(19.0f, 19.0f);
        stack.horizontalLineToRelative(-3.25f);
        stack.verticalLineToRelative(-4.5f);
        stack.horizontalLineTo(16.0f);
        stack.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        stack.verticalLineTo(5.0f);
        stack.horizontalLineToRelative(2.0f);
        stack.verticalLineTo(19.0f);
        stack.close();
        ImageVector.Builder.m397addPathoIyEayM$default(builder, stack.backing, solidColor);
        ImageVector build = builder.build();
        DensityKt._piano = build;
        return build;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ImageVector imageVector = WindowCompat._delete;
                if (imageVector != null) {
                    return imageVector;
                }
                ImageVector.Builder builder = new ImageVector.Builder("Outlined.Delete", 24.0f, 24.0f, 24.0f, 24.0f, false, 96);
                int i = VectorKt.$r8$clinit;
                SolidColor solidColor = new SolidColor(Color.Black);
                Stack stack = new Stack(1);
                stack.moveTo(16.0f, 9.0f);
                stack.verticalLineToRelative(10.0f);
                stack.horizontalLineTo(8.0f);
                stack.verticalLineTo(9.0f);
                stack.horizontalLineToRelative(8.0f);
                ArrayList arrayList = stack.backing;
                arrayList.add(new PathNode.RelativeMoveTo(-1.5f, -6.0f));
                stack.horizontalLineToRelative(-5.0f);
                stack.lineToRelative(-1.0f, 1.0f);
                stack.horizontalLineTo(5.0f);
                stack.verticalLineToRelative(2.0f);
                stack.horizontalLineToRelative(14.0f);
                stack.verticalLineTo(4.0f);
                stack.horizontalLineToRelative(-3.5f);
                stack.lineToRelative(-1.0f, -1.0f);
                stack.close();
                stack.moveTo(18.0f, 7.0f);
                stack.horizontalLineTo(6.0f);
                stack.verticalLineToRelative(12.0f);
                stack.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                stack.horizontalLineToRelative(8.0f);
                stack.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                stack.verticalLineTo(7.0f);
                stack.close();
                ImageVector.Builder.m397addPathoIyEayM$default(builder, arrayList, solidColor);
                ImageVector build = builder.build();
                WindowCompat._delete = build;
                return build;
            case 1:
                return AnchoredGroupPath.mutableStateOf(SearchScope.all, NeverEqualPolicy.INSTANCE$3);
            case 2:
                StaticProvidableCompositionLocal staticProvidableCompositionLocal = ArtworkAnchorsKt.LocalArtworkAnchors;
                return null;
            case 3:
                StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = ArtworkAnchorsKt.LocalArtworkAnchors;
                return Boolean.TRUE;
            case 4:
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = Toasts.current$delegate;
                Toasts.onMain(new Toasts$$ExternalSyntheticLambda0(17));
                return Unit.INSTANCE;
            case OffsetKt.Right /* 5 */:
                return IntSizeKt.getCircle();
            case OffsetKt.End /* 6 */:
                ImageVector imageVector2 = TextUnitKt._schedule;
                if (imageVector2 != null) {
                    return imageVector2;
                }
                ImageVector.Builder builder2 = new ImageVector.Builder("Rounded.Schedule", 24.0f, 24.0f, 24.0f, 24.0f, false, 96);
                int i2 = VectorKt.$r8$clinit;
                SolidColor solidColor2 = new SolidColor(Color.Black);
                Stack m = Scale$$ExternalSyntheticOutline0.m(11.99f, 2.0f);
                m.curveTo(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                m.reflectiveCurveToRelative(4.47f, 10.0f, 9.99f, 10.0f);
                m.curveTo(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
                m.reflectiveCurveTo(17.52f, 2.0f, 11.99f, 2.0f);
                m.close();
                m.moveTo(12.0f, 20.0f);
                m.curveToRelative(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
                m.reflectiveCurveToRelative(3.58f, -8.0f, 8.0f, -8.0f);
                m.reflectiveCurveToRelative(8.0f, 3.58f, 8.0f, 8.0f);
                m.reflectiveCurveToRelative(-3.58f, 8.0f, -8.0f, 8.0f);
                m.close();
                m.moveTo(11.78f, 7.0f);
                m.horizontalLineToRelative(-0.06f);
                m.curveToRelative(-0.4f, 0.0f, -0.72f, 0.32f, -0.72f, 0.72f);
                m.verticalLineToRelative(4.72f);
                m.curveToRelative(0.0f, 0.35f, 0.18f, 0.68f, 0.49f, 0.86f);
                m.lineToRelative(4.15f, 2.49f);
                m.curveToRelative(0.34f, 0.2f, 0.78f, 0.1f, 0.98f, -0.24f);
                m.curveToRelative(0.21f, -0.34f, 0.1f, -0.79f, -0.25f, -0.99f);
                m.lineToRelative(-3.87f, -2.3f);
                m.lineTo(12.5f, 7.72f);
                m.curveToRelative(0.0f, -0.4f, -0.32f, -0.72f, -0.72f, -0.72f);
                m.close();
                ImageVector.Builder.m397addPathoIyEayM$default(builder2, m.backing, solidColor2);
                ImageVector build2 = builder2.build();
                TextUnitKt._schedule = build2;
                return build2;
            case 7:
                ImageVector imageVector3 = TextUnitKt._history;
                if (imageVector3 != null) {
                    return imageVector3;
                }
                ImageVector.Builder builder3 = new ImageVector.Builder("Rounded.History", 24.0f, 24.0f, 24.0f, 24.0f, false, 96);
                int i3 = VectorKt.$r8$clinit;
                SolidColor solidColor3 = new SolidColor(Color.Black);
                Stack m2 = Scale$$ExternalSyntheticOutline0.m(13.26f, 3.0f);
                m2.curveTo(8.17f, 2.86f, 4.0f, 6.95f, 4.0f, 12.0f);
                m2.lineTo(2.21f, 12.0f);
                m2.curveToRelative(-0.45f, 0.0f, -0.67f, 0.54f, -0.35f, 0.85f);
                m2.lineToRelative(2.79f, 2.8f);
                m2.curveToRelative(0.2f, 0.2f, 0.51f, 0.2f, 0.71f, 0.0f);
                m2.lineToRelative(2.79f, -2.8f);
                m2.curveToRelative(0.31f, -0.31f, 0.09f, -0.85f, -0.36f, -0.85f);
                m2.lineTo(6.0f, 12.0f);
                m2.curveToRelative(0.0f, -3.9f, 3.18f, -7.05f, 7.1f, -7.0f);
                m2.curveToRelative(3.72f, 0.05f, 6.85f, 3.18f, 6.9f, 6.9f);
                m2.curveToRelative(0.05f, 3.91f, -3.1f, 7.1f, -7.0f, 7.1f);
                m2.curveToRelative(-1.61f, 0.0f, -3.1f, -0.55f, -4.28f, -1.48f);
                m2.curveToRelative(-0.4f, -0.31f, -0.96f, -0.28f, -1.32f, 0.08f);
                m2.curveToRelative(-0.42f, 0.42f, -0.39f, 1.13f, 0.08f, 1.49f);
                m2.curveTo(9.0f, 20.29f, 10.91f, 21.0f, 13.0f, 21.0f);
                m2.curveToRelative(5.05f, 0.0f, 9.14f, -4.17f, 9.0f, -9.26f);
                m2.curveToRelative(-0.13f, -4.69f, -4.05f, -8.61f, -8.74f, -8.74f);
                m2.close();
                m2.moveTo(12.75f, 8.0f);
                m2.curveToRelative(-0.41f, 0.0f, -0.75f, 0.34f, -0.75f, 0.75f);
                m2.verticalLineToRelative(3.68f);
                m2.curveToRelative(0.0f, 0.35f, 0.19f, 0.68f, 0.49f, 0.86f);
                m2.lineToRelative(3.12f, 1.85f);
                m2.curveToRelative(0.36f, 0.21f, 0.82f, 0.09f, 1.03f, -0.26f);
                m2.curveToRelative(0.21f, -0.36f, 0.09f, -0.82f, -0.26f, -1.03f);
                m2.lineToRelative(-2.88f, -1.71f);
                m2.verticalLineToRelative(-3.4f);
                m2.curveToRelative(0.0f, -0.4f, -0.34f, -0.74f, -0.75f, -0.74f);
                m2.close();
                ImageVector.Builder.m397addPathoIyEayM$default(builder3, m2.backing, solidColor3);
                ImageVector build3 = builder3.build();
                TextUnitKt._history = build3;
                return build3;
            case 8:
                ImageVector imageVector4 = WindowCompat._adjust;
                if (imageVector4 != null) {
                    return imageVector4;
                }
                ImageVector.Builder builder4 = new ImageVector.Builder("Rounded.Adjust", 24.0f, 24.0f, 24.0f, 24.0f, false, 96);
                int i4 = VectorKt.$r8$clinit;
                SolidColor solidColor4 = new SolidColor(Color.Black);
                Stack m3 = Scale$$ExternalSyntheticOutline0.m(12.0f, 2.0f);
                m3.curveTo(6.49f, 2.0f, 2.0f, 6.49f, 2.0f, 12.0f);
                m3.reflectiveCurveToRelative(4.49f, 10.0f, 10.0f, 10.0f);
                m3.reflectiveCurveToRelative(10.0f, -4.49f, 10.0f, -10.0f);
                m3.reflectiveCurveTo(17.51f, 2.0f, 12.0f, 2.0f);
                m3.close();
                m3.moveTo(12.0f, 20.0f);
                m3.curveToRelative(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
                m3.reflectiveCurveToRelative(3.59f, -8.0f, 8.0f, -8.0f);
                m3.reflectiveCurveToRelative(8.0f, 3.59f, 8.0f, 8.0f);
                m3.reflectiveCurveToRelative(-3.59f, 8.0f, -8.0f, 8.0f);
                m3.close();
                m3.moveTo(15.0f, 12.0f);
                m3.curveToRelative(0.0f, 1.66f, -1.34f, 3.0f, -3.0f, 3.0f);
                m3.reflectiveCurveToRelative(-3.0f, -1.34f, -3.0f, -3.0f);
                m3.reflectiveCurveToRelative(1.34f, -3.0f, 3.0f, -3.0f);
                m3.reflectiveCurveToRelative(3.0f, 1.34f, 3.0f, 3.0f);
                m3.close();
                ImageVector.Builder.m397addPathoIyEayM$default(builder4, m3.backing, solidColor4);
                ImageVector build4 = builder4.build();
                WindowCompat._adjust = build4;
                return build4;
            case OffsetKt.Start /* 9 */:
                ImageVector imageVector5 = DensityKt._noteAdd;
                if (imageVector5 != null) {
                    return imageVector5;
                }
                ImageVector.Builder builder5 = new ImageVector.Builder("AutoMirrored.Rounded.NoteAdd", 24.0f, 24.0f, 24.0f, 24.0f, true, 96);
                int i5 = VectorKt.$r8$clinit;
                SolidColor solidColor5 = new SolidColor(Color.Black);
                Stack m4 = Scale$$ExternalSyntheticOutline0.m(14.59f, 2.59f);
                m4.curveToRelative(-0.38f, -0.38f, -0.89f, -0.59f, -1.42f, -0.59f);
                m4.lineTo(6.0f, 2.0f);
                m4.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                m4.verticalLineToRelative(16.0f);
                m4.curveToRelative(0.0f, 1.1f, 0.89f, 2.0f, 1.99f, 2.0f);
                m4.lineTo(18.0f, 22.0f);
                m4.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                m4.lineTo(20.0f, 8.83f);
                m4.curveToRelative(0.0f, -0.53f, -0.21f, -1.04f, -0.59f, -1.41f);
                m4.lineToRelative(-4.82f, -4.83f);
                m4.close();
                m4.moveTo(15.0f, 16.0f);
                m4.horizontalLineToRelative(-2.0f);
                m4.verticalLineToRelative(2.0f);
                m4.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                m4.reflectiveCurveToRelative(-1.0f, -0.45f, -1.0f, -1.0f);
                m4.verticalLineToRelative(-2.0f);
                m4.lineTo(9.0f, 16.0f);
                m4.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                m4.reflectiveCurveToRelative(0.45f, -1.0f, 1.0f, -1.0f);
                m4.horizontalLineToRelative(2.0f);
                m4.verticalLineToRelative(-2.0f);
                m4.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                m4.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
                m4.verticalLineToRelative(2.0f);
                m4.horizontalLineToRelative(2.0f);
                m4.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                m4.reflectiveCurveToRelative(-0.45f, 1.0f, -1.0f, 1.0f);
                Scale$$ExternalSyntheticOutline0.m(m4, 13.0f, 8.0f, 13.0f, 3.5f);
                m4.lineTo(18.5f, 9.0f);
                m4.lineTo(14.0f, 9.0f);
                m4.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                m4.close();
                ImageVector.Builder.m397addPathoIyEayM$default(builder5, m4.backing, solidColor5);
                ImageVector build5 = builder5.build();
                DensityKt._noteAdd = build5;
                return build5;
            case OffsetKt.Left /* 10 */:
                ImageVector imageVector6 = MathKt._contentPaste;
                if (imageVector6 != null) {
                    return imageVector6;
                }
                ImageVector.Builder builder6 = new ImageVector.Builder("Rounded.ContentPaste", 24.0f, 24.0f, 24.0f, 24.0f, false, 96);
                int i6 = VectorKt.$r8$clinit;
                SolidColor solidColor6 = new SolidColor(Color.Black);
                Stack stack2 = new Stack(1);
                stack2.moveTo(19.0f, 2.0f);
                stack2.horizontalLineToRelative(-4.18f);
                stack2.curveTo(14.4f, 0.84f, 13.3f, 0.0f, 12.0f, 0.0f);
                stack2.reflectiveCurveTo(9.6f, 0.84f, 9.18f, 2.0f);
                stack2.lineTo(5.0f, 2.0f);
                stack2.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                stack2.verticalLineToRelative(16.0f);
                stack2.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                stack2.horizontalLineToRelative(14.0f);
                stack2.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                stack2.lineTo(21.0f, 4.0f);
                stack2.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                stack2.close();
                stack2.moveTo(12.0f, 2.0f);
                stack2.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                stack2.reflectiveCurveToRelative(-0.45f, 1.0f, -1.0f, 1.0f);
                stack2.reflectiveCurveToRelative(-1.0f, -0.45f, -1.0f, -1.0f);
                stack2.reflectiveCurveToRelative(0.45f, -1.0f, 1.0f, -1.0f);
                Scale$$ExternalSyntheticOutline0.m(stack2, 18.0f, 20.0f, 6.0f, 20.0f);
                stack2.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                stack2.lineTo(5.0f, 5.0f);
                stack2.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                stack2.horizontalLineToRelative(1.0f);
                stack2.verticalLineToRelative(1.0f);
                stack2.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                stack2.horizontalLineToRelative(6.0f);
                stack2.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                stack2.lineTo(17.0f, 4.0f);
                stack2.horizontalLineToRelative(1.0f);
                stack2.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                stack2.verticalLineToRelative(14.0f);
                stack2.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                stack2.close();
                ImageVector.Builder.m397addPathoIyEayM$default(builder6, stack2.backing, solidColor6);
                ImageVector build6 = builder6.build();
                MathKt._contentPaste = build6;
                return build6;
            case 11:
                ImageVector imageVector7 = TsUtil._description;
                if (imageVector7 != null) {
                    return imageVector7;
                }
                ImageVector.Builder builder7 = new ImageVector.Builder("Rounded.Description", 24.0f, 24.0f, 24.0f, 24.0f, false, 96);
                int i7 = VectorKt.$r8$clinit;
                SolidColor solidColor7 = new SolidColor(Color.Black);
                Stack m5 = Scale$$ExternalSyntheticOutline0.m(14.59f, 2.59f);
                m5.curveToRelative(-0.38f, -0.38f, -0.89f, -0.59f, -1.42f, -0.59f);
                m5.lineTo(6.0f, 2.0f);
                m5.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                m5.verticalLineToRelative(16.0f);
                m5.curveToRelative(0.0f, 1.1f, 0.89f, 2.0f, 1.99f, 2.0f);
                m5.lineTo(18.0f, 22.0f);
                m5.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                m5.lineTo(20.0f, 8.83f);
                m5.curveToRelative(0.0f, -0.53f, -0.21f, -1.04f, -0.59f, -1.41f);
                m5.lineToRelative(-4.82f, -4.83f);
                m5.close();
                m5.moveTo(15.0f, 18.0f);
                m5.lineTo(9.0f, 18.0f);
                m5.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                m5.reflectiveCurveToRelative(0.45f, -1.0f, 1.0f, -1.0f);
                m5.horizontalLineToRelative(6.0f);
                m5.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                m5.reflectiveCurveToRelative(-0.45f, 1.0f, -1.0f, 1.0f);
                Scale$$ExternalSyntheticOutline0.m(m5, 15.0f, 14.0f, 9.0f, 14.0f);
                m5.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                m5.reflectiveCurveToRelative(0.45f, -1.0f, 1.0f, -1.0f);
                m5.horizontalLineToRelative(6.0f);
                m5.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                m5.reflectiveCurveToRelative(-0.45f, 1.0f, -1.0f, 1.0f);
                Scale$$ExternalSyntheticOutline0.m(m5, 13.0f, 8.0f, 13.0f, 3.5f);
                m5.lineTo(18.5f, 9.0f);
                m5.lineTo(14.0f, 9.0f);
                m5.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                m5.close();
                ImageVector.Builder.m397addPathoIyEayM$default(builder7, m5.backing, solidColor7);
                ImageVector build7 = builder7.build();
                TsUtil._description = build7;
                return build7;
            case 12:
                return IntSizeKt.getHeadphones();
            case 13:
                ImageVector imageVector8 = DensityKt._moreHoriz;
                if (imageVector8 != null) {
                    return imageVector8;
                }
                ImageVector.Builder builder8 = new ImageVector.Builder("Rounded.MoreHoriz", 24.0f, 24.0f, 24.0f, 24.0f, false, 96);
                int i8 = VectorKt.$r8$clinit;
                SolidColor solidColor8 = new SolidColor(Color.Black);
                Stack m6 = Scale$$ExternalSyntheticOutline0.m(6.0f, 10.0f);
                m6.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                m6.reflectiveCurveToRelative(0.9f, 2.0f, 2.0f, 2.0f);
                m6.reflectiveCurveToRelative(2.0f, -0.9f, 2.0f, -2.0f);
                m6.reflectiveCurveToRelative(-0.9f, -2.0f, -2.0f, -2.0f);
                m6.close();
                m6.moveTo(18.0f, 10.0f);
                m6.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                m6.reflectiveCurveToRelative(0.9f, 2.0f, 2.0f, 2.0f);
                m6.reflectiveCurveToRelative(2.0f, -0.9f, 2.0f, -2.0f);
                m6.reflectiveCurveToRelative(-0.9f, -2.0f, -2.0f, -2.0f);
                m6.close();
                m6.moveTo(12.0f, 10.0f);
                m6.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                m6.reflectiveCurveToRelative(0.9f, 2.0f, 2.0f, 2.0f);
                m6.reflectiveCurveToRelative(2.0f, -0.9f, 2.0f, -2.0f);
                m6.reflectiveCurveToRelative(-0.9f, -2.0f, -2.0f, -2.0f);
                m6.close();
                ImageVector.Builder.m397addPathoIyEayM$default(builder8, m6.backing, solidColor8);
                ImageVector build8 = builder8.build();
                DensityKt._moreHoriz = build8;
                return build8;
            case 14:
                ImageVector imageVector9 = IntSizeKt._pending;
                if (imageVector9 != null) {
                    return imageVector9;
                }
                ImageVector.Builder builder9 = new ImageVector.Builder("Outlined.Pending", 24.0f, 24.0f, 24.0f, 24.0f, false, 96);
                int i9 = VectorKt.$r8$clinit;
                long j = Color.Black;
                SolidColor solidColor9 = new SolidColor(j);
                Stack m7 = Scale$$ExternalSyntheticOutline0.m(12.0f, 2.0f);
                m7.curveTo(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                m7.curveToRelative(0.0f, 5.52f, 4.48f, 10.0f, 10.0f, 10.0f);
                m7.reflectiveCurveToRelative(10.0f, -4.48f, 10.0f, -10.0f);
                m7.curveTo(22.0f, 6.48f, 17.52f, 2.0f, 12.0f, 2.0f);
                m7.close();
                m7.moveTo(12.0f, 20.0f);
                m7.curveToRelative(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
                m7.curveToRelative(0.0f, -4.42f, 3.58f, -8.0f, 8.0f, -8.0f);
                m7.reflectiveCurveToRelative(8.0f, 3.58f, 8.0f, 8.0f);
                m7.curveTo(20.0f, 16.42f, 16.42f, 20.0f, 12.0f, 20.0f);
                m7.close();
                SolidColor m8 = ErrorCode$EnumUnboxingLocalUtility.m(builder9, m7.backing, solidColor9, j);
                ArrayList arrayList2 = new ArrayList(32);
                arrayList2.add(new PathNode.MoveTo(7.0f, 12.0f));
                arrayList2.add(new PathNode.RelativeMoveTo(-1.5f, 0.0f));
                arrayList2.add(new PathNode.RelativeArcTo(1.5f, 1.5f, true, true, 3.0f, 0.0f));
                arrayList2.add(new PathNode.RelativeArcTo(1.5f, 1.5f, true, true, -3.0f, 0.0f));
                ImageVector.Builder.m397addPathoIyEayM$default(builder9, arrayList2, m8);
                SolidColor solidColor10 = new SolidColor(j);
                ArrayList arrayList3 = new ArrayList(32);
                arrayList3.add(new PathNode.MoveTo(12.0f, 12.0f));
                arrayList3.add(new PathNode.RelativeMoveTo(-1.5f, 0.0f));
                arrayList3.add(new PathNode.RelativeArcTo(1.5f, 1.5f, true, true, 3.0f, 0.0f));
                arrayList3.add(new PathNode.RelativeArcTo(1.5f, 1.5f, true, true, -3.0f, 0.0f));
                ImageVector.Builder.m397addPathoIyEayM$default(builder9, arrayList3, solidColor10);
                SolidColor solidColor11 = new SolidColor(j);
                ArrayList arrayList4 = new ArrayList(32);
                arrayList4.add(new PathNode.MoveTo(17.0f, 12.0f));
                arrayList4.add(new PathNode.RelativeMoveTo(-1.5f, 0.0f));
                arrayList4.add(new PathNode.RelativeArcTo(1.5f, 1.5f, true, true, 3.0f, 0.0f));
                arrayList4.add(new PathNode.RelativeArcTo(1.5f, 1.5f, true, true, -3.0f, 0.0f));
                ImageVector.Builder.m397addPathoIyEayM$default(builder9, arrayList4, solidColor11);
                ImageVector build9 = builder9.build();
                IntSizeKt._pending = build9;
                return build9;
            case OffsetKt.Horizontal /* 15 */:
                ImageVector imageVector10 = DensityKt._errorOutline;
                if (imageVector10 != null) {
                    return imageVector10;
                }
                ImageVector.Builder builder10 = new ImageVector.Builder("Rounded.ErrorOutline", 24.0f, 24.0f, 24.0f, 24.0f, false, 96);
                int i10 = VectorKt.$r8$clinit;
                SolidColor solidColor12 = new SolidColor(Color.Black);
                Stack m9 = Scale$$ExternalSyntheticOutline0.m(12.0f, 7.0f);
                m9.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                m9.verticalLineToRelative(4.0f);
                m9.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                m9.reflectiveCurveToRelative(-1.0f, -0.45f, -1.0f, -1.0f);
                m9.lineTo(11.0f, 8.0f);
                m9.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                m9.close();
                m9.moveTo(11.99f, 2.0f);
                m9.curveTo(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                m9.reflectiveCurveToRelative(4.47f, 10.0f, 9.99f, 10.0f);
                m9.curveTo(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
                m9.reflectiveCurveTo(17.52f, 2.0f, 11.99f, 2.0f);
                m9.close();
                m9.moveTo(12.0f, 20.0f);
                m9.curveToRelative(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
                m9.reflectiveCurveToRelative(3.58f, -8.0f, 8.0f, -8.0f);
                m9.reflectiveCurveToRelative(8.0f, 3.58f, 8.0f, 8.0f);
                m9.reflectiveCurveToRelative(-3.58f, 8.0f, -8.0f, 8.0f);
                m9.close();
                m9.moveTo(13.0f, 17.0f);
                m9.horizontalLineToRelative(-2.0f);
                m9.verticalLineToRelative(-2.0f);
                m9.horizontalLineToRelative(2.0f);
                m9.verticalLineToRelative(2.0f);
                m9.close();
                ImageVector.Builder.m397addPathoIyEayM$default(builder10, m9.backing, solidColor12);
                ImageVector build10 = builder10.build();
                DensityKt._errorOutline = build10;
                return build10;
            case 16:
                ImageVector imageVector11 = TextRangeKt._warningAmber;
                if (imageVector11 != null) {
                    return imageVector11;
                }
                ImageVector.Builder builder11 = new ImageVector.Builder("Rounded.WarningAmber", 24.0f, 24.0f, 24.0f, 24.0f, false, 96);
                int i11 = VectorKt.$r8$clinit;
                SolidColor solidColor13 = new SolidColor(Color.Black);
                Stack m15m = Scale$$ExternalSyntheticOutline0.m15m(12.0f, 5.99f, 19.53f, 19.0f);
                m15m.lineTo(4.47f, 19.0f);
                m15m.lineTo(12.0f, 5.99f);
                m15m.moveTo(2.74f, 18.0f);
                m15m.curveToRelative(-0.77f, 1.33f, 0.19f, 3.0f, 1.73f, 3.0f);
                m15m.horizontalLineToRelative(15.06f);
                m15m.curveToRelative(1.54f, 0.0f, 2.5f, -1.67f, 1.73f, -3.0f);
                m15m.lineTo(13.73f, 4.99f);
                m15m.curveToRelative(-0.77f, -1.33f, -2.69f, -1.33f, -3.46f, 0.0f);
                m15m.lineTo(2.74f, 18.0f);
                m15m.close();
                m15m.moveTo(11.0f, 11.0f);
                m15m.verticalLineToRelative(2.0f);
                m15m.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                m15m.reflectiveCurveToRelative(1.0f, -0.45f, 1.0f, -1.0f);
                m15m.verticalLineToRelative(-2.0f);
                m15m.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                m15m.reflectiveCurveToRelative(-1.0f, 0.45f, -1.0f, 1.0f);
                m15m.close();
                m15m.moveTo(11.0f, 16.0f);
                m15m.horizontalLineToRelative(2.0f);
                m15m.verticalLineToRelative(2.0f);
                m15m.horizontalLineToRelative(-2.0f);
                m15m.close();
                ImageVector.Builder.m397addPathoIyEayM$default(builder11, m15m.backing, solidColor13);
                ImageVector build11 = builder11.build();
                TextRangeKt._warningAmber = build11;
                return build11;
            case 17:
                ImageVector imageVector12 = TsUtil._warning;
                if (imageVector12 != null) {
                    return imageVector12;
                }
                ImageVector.Builder builder12 = new ImageVector.Builder("Rounded.Warning", 24.0f, 24.0f, 24.0f, 24.0f, false, 96);
                int i12 = VectorKt.$r8$clinit;
                SolidColor solidColor14 = new SolidColor(Color.Black);
                Stack stack3 = new Stack(1);
                stack3.moveTo(4.47f, 21.0f);
                stack3.horizontalLineToRelative(15.06f);
                stack3.curveToRelative(1.54f, 0.0f, 2.5f, -1.67f, 1.73f, -3.0f);
                stack3.lineTo(13.73f, 4.99f);
                stack3.curveToRelative(-0.77f, -1.33f, -2.69f, -1.33f, -3.46f, 0.0f);
                stack3.lineTo(2.74f, 18.0f);
                stack3.curveToRelative(-0.77f, 1.33f, 0.19f, 3.0f, 1.73f, 3.0f);
                stack3.close();
                stack3.moveTo(12.0f, 14.0f);
                stack3.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                stack3.verticalLineToRelative(-2.0f);
                stack3.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                stack3.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
                stack3.verticalLineToRelative(2.0f);
                stack3.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                stack3.close();
                stack3.moveTo(13.0f, 18.0f);
                stack3.horizontalLineToRelative(-2.0f);
                stack3.verticalLineToRelative(-2.0f);
                stack3.horizontalLineToRelative(2.0f);
                stack3.verticalLineToRelative(2.0f);
                stack3.close();
                ImageVector.Builder.m397addPathoIyEayM$default(builder12, stack3.backing, solidColor14);
                ImageVector build12 = builder12.build();
                TsUtil._warning = build12;
                return build12;
            case 18:
                return invoke$com$sonora$player$ui$common$SFSymbols$$ExternalSyntheticLambda113();
            case 19:
                return invoke$com$sonora$player$ui$common$SFSymbols$$ExternalSyntheticLambda114();
            case 20:
                return invoke$com$sonora$player$ui$common$SFSymbols$$ExternalSyntheticLambda115();
            case 21:
                return invoke$com$sonora$player$ui$common$SFSymbols$$ExternalSyntheticLambda116();
            case 22:
                return TextRangeKt.getSkipNext();
            case 23:
                return MathHelpersKt.getEarbuds();
            case 24:
                return MathHelpersKt.getSettings();
            case 25:
                return invoke$com$sonora$player$ui$common$SFSymbols$$ExternalSyntheticLambda11();
            case 26:
                return TsUtil.getReplay();
            case 27:
                return (ImageVector) SFSymbols.mirroredReplay$delegate.getValue();
            case 28:
                return invoke$com$sonora$player$ui$common$SFSymbols$$ExternalSyntheticLambda122();
            default:
                return IntSizeKt.getHeadphones();
        }
    }
}
