package com.sonora.player.ui.browse;

import androidx.compose.runtime.ComposerImpl;
import coil.ImageLoaders;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.FolderNode;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class LibraryHomeViewKt$BrowseGrid$1$1$1$1$1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ FolderNode $tree;

    public /* synthetic */ LibraryHomeViewKt$BrowseGrid$1$1$1$1$1(FolderNode folderNode, int i) {
        this.$r8$classId = i;
        this.$tree = folderNode;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ComposerImpl composerImpl = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    ImageLoaders.FolderBrowserView(this.$tree, composerImpl, 0);
                }
                break;
            default:
                ComposerImpl composerImpl2 = (ComposerImpl) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    ImageLoaders.FolderBrowserView(this.$tree, composerImpl2, 8);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
