package com.sonora.player.ui.player;

import androidx.compose.animation.AnimatedContentScopeImpl;
import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import coil.util.Bitmaps;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.drive.DriveFolderRef;
import com.sonora.player.drive.DriveItem;
import com.sonora.player.library.Track;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import okio.Okio;

/* loaded from: classes.dex */
public final class NowPlayingViewKt$TitleBlock$2 implements Function4 {
    public final /* synthetic */ Object $current$delegate;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ NowPlayingViewKt$TitleBlock$2(int i, Object obj) {
        this.$r8$classId = i;
        this.$current$delegate = obj;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                AnimatedContentScopeImpl AnimatedContent = (AnimatedContentScopeImpl) obj;
                String str = (String) obj2;
                ComposerImpl composerImpl = (ComposerImpl) obj3;
                ((Number) obj4).intValue();
                Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
                composerImpl.startReplaceGroup(-374060766);
                Object rememberedValue = composerImpl.rememberedValue();
                if (rememberedValue == Composer$Companion.Empty) {
                    rememberedValue = new Track[1];
                    composerImpl.updateRememberedValue(rememberedValue);
                }
                Track[] trackArr = (Track[]) rememberedValue;
                composerImpl.end(false);
                Track track = (Track) ((MutableState) this.$current$delegate).getValue();
                if (Intrinsics.areEqual(track != null ? track.id : null, str)) {
                    trackArr[0] = track;
                }
                Bitmaps.TitleContent(trackArr[0], composerImpl, 0);
                break;
            default:
                ((Number) obj).intValue();
                DriveItem item = (DriveItem) obj2;
                ComposerImpl composerImpl2 = (ComposerImpl) obj3;
                int intValue = ((Number) obj4).intValue();
                Intrinsics.checkNotNullParameter(item, "item");
                if ((intValue & 48) == 0) {
                    intValue |= composerImpl2.changed(item) ? 32 : 16;
                }
                if ((intValue & 145) == 144 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    Okio.DriveSongRow(item, (DriveFolderRef) this.$current$delegate, composerImpl2, (intValue >> 3) & 14);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
