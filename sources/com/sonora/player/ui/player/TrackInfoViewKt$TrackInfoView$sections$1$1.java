package com.sonora.player.ui.player;

import androidx.compose.ui.util.MathHelpersKt;
import java.text.DateFormat;
import java.util.Date;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class TrackInfoViewKt$TrackInfoView$sections$1$1 extends FunctionReferenceImpl implements Function1 {
    public static final TrackInfoViewKt$TrackInfoView$sections$1$1 INSTANCE = new TrackInfoViewKt$TrackInfoView$sections$1$1(1, MathHelpersKt.class, "abbreviatedDateTime", "abbreviatedDateTime(J)Ljava/lang/String;", 1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String format = DateFormat.getDateTimeInstance(2, 3).format(new Date(((Number) obj).longValue()));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }
}
