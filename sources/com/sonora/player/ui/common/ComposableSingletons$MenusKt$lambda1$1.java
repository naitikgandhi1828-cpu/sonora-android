package com.sonora.player.ui.common;

import androidx.compose.runtime.ComposerImpl;
import coil.size.Dimension;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: com.sonora.player.ui.common.ComposableSingletons$MenusKt$lambda-1$1, reason: invalid class name */
/* loaded from: classes.dex */
public final class ComposableSingletons$MenusKt$lambda1$1 implements Function2 {
    public static final ComposableSingletons$MenusKt$lambda1$1 INSTANCE = new ComposableSingletons$MenusKt$lambda1$1(0);
    public static final ComposableSingletons$MenusKt$lambda1$1 INSTANCE$1 = new ComposableSingletons$MenusKt$lambda1$1(1);
    public static final ComposableSingletons$MenusKt$lambda1$1 INSTANCE$2 = new ComposableSingletons$MenusKt$lambda1$1(2);
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ComposableSingletons$MenusKt$lambda1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ComposerImpl composerImpl = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    Dimension.m657SFIcon_UE9MAk("chevron.left", null, 20, 0L, null, composerImpl, 390, 26);
                }
                break;
            case 1:
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    Dimension.m657SFIcon_UE9MAk("checkmark", null, 18, 0L, null, composerImpl2, 390, 26);
                }
                break;
            default:
                ComposerImpl composerImpl3 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    Dimension.m657SFIcon_UE9MAk("chevron.right", null, 18, 0L, null, composerImpl3, 390, 26);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
