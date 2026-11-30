package com.sonora.player.ui.common;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.ComposerImpl;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationKt;

/* renamed from: com.sonora.player.ui.common.ComposableSingletons$ListsKt$lambda-1$1, reason: invalid class name */
/* loaded from: classes.dex */
public final class ComposableSingletons$ListsKt$lambda1$1 implements Function3 {
    public static final ComposableSingletons$ListsKt$lambda1$1 INSTANCE = new ComposableSingletons$ListsKt$lambda1$1(0);
    public static final ComposableSingletons$ListsKt$lambda1$1 INSTANCE$1 = new ComposableSingletons$ListsKt$lambda1$1(1);
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ComposableSingletons$ListsKt$lambda1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                RowScope ThemedRow = (RowScope) obj;
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                int intValue = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter(ThemedRow, "$this$ThemedRow");
                if ((intValue & 17) == 16 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    DurationKt.m735ThemedSpinnerFNF3uiM(null, true, 0L, composerImpl, 48, 5);
                }
                break;
            default:
                ComposerImpl composerImpl2 = (ComposerImpl) obj2;
                int intValue2 = ((Number) obj3).intValue();
                Intrinsics.checkNotNullParameter((RowScope) obj, "<this>");
                if ((intValue2 & 17) == 16 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
