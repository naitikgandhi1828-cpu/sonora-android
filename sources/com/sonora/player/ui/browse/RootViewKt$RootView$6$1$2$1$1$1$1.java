package com.sonora.player.ui.browse;

import androidx.compose.runtime.ComposerImpl;
import coil.ImageLoaders;
import coil.size.Dimension;
import coil.util.Collections;
import coil.util.Contexts;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class RootViewKt$RootView$6$1$2$1$1$1$1 implements Function2 {
    public final /* synthetic */ int $index;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ RootViewKt$RootView$6$1$2$1$1$1$1(int i, int i2) {
        this.$r8$classId = i2;
        this.$index = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ComposerImpl composerImpl = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    int i = this.$index;
                    if (i == 0) {
                        composerImpl.startReplaceGroup(1673357203);
                        Dimension.LibraryHomeView(0, composerImpl);
                        composerImpl.end(false);
                    } else if (i == 1) {
                        composerImpl.startReplaceGroup(1673358958);
                        Contexts.SearchView(0, composerImpl);
                        composerImpl.end(false);
                    } else if (i != 2) {
                        composerImpl.startReplaceGroup(1673362224);
                        ImageLoaders.SettingsView(0, composerImpl);
                        composerImpl.end(false);
                    } else {
                        composerImpl.startReplaceGroup(1673360557);
                        Collections.QueueView(0, composerImpl);
                        composerImpl.end(false);
                    }
                }
                break;
            default:
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    SongSelectionKt.m684BarLabelww6aTOc("Add to Playlist", "text.badge.plus", this.$index > 0, 0L, composerImpl2, 54, 8);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
