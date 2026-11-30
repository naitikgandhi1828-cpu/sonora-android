package com.sonora.player.ui.player;

import androidx.compose.runtime.ComposerImpl;
import coil.util.Bitmaps;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import okio.Okio;

/* renamed from: com.sonora.player.ui.player.ComposableSingletons$QueueViewKt$lambda-1$1, reason: invalid class name */
/* loaded from: classes.dex */
public final class ComposableSingletons$QueueViewKt$lambda1$1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public static final ComposableSingletons$QueueViewKt$lambda1$1 INSTANCE$1 = new ComposableSingletons$QueueViewKt$lambda1$1(1);
    public static final ComposableSingletons$QueueViewKt$lambda1$1 INSTANCE$2 = new ComposableSingletons$QueueViewKt$lambda1$1(2);
    public static final ComposableSingletons$QueueViewKt$lambda1$1 INSTANCE = new ComposableSingletons$QueueViewKt$lambda1$1(0);

    public /* synthetic */ ComposableSingletons$QueueViewKt$lambda1$1(int i) {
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
                    Okio.QueueMenu(0, composerImpl);
                }
                break;
            case 1:
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    Bitmaps.TransportRow(0, composerImpl2);
                }
                break;
            default:
                ComposerImpl composerImpl3 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl3.getSkipping()) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    Bitmaps.BottomBar(0, composerImpl3);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
