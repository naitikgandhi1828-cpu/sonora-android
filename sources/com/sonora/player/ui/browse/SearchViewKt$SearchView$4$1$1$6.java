package com.sonora.player.ui.browse;

import androidx.compose.runtime.Composer$Companion;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.State;
import coil.util.Lifecycles;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.library.AlbumGroup;
import com.sonora.player.library.FolderNode;
import com.sonora.player.library.Track;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SearchViewKt$SearchView$4$1$1$6 implements Function4 {
    public final /* synthetic */ TrackActions $actions;
    public final /* synthetic */ PlayerController $player;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $results;
    public final /* synthetic */ Object $searched;

    public /* synthetic */ SearchViewKt$SearchView$4$1$1$6(TrackActions trackActions, PlayerController playerController, Object obj, Object obj2, int i) {
        this.$r8$classId = i;
        this.$actions = trackActions;
        this.$player = playerController;
        this.$results = obj;
        this.$searched = obj2;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                int intValue = ((Number) obj).intValue();
                Track track = (Track) obj2;
                ComposerImpl composerImpl = (ComposerImpl) obj3;
                int intValue2 = ((Number) obj4).intValue();
                Intrinsics.checkNotNullParameter(track, "track");
                if ((intValue2 & 6) == 0) {
                    i = (composerImpl.changed(intValue) ? 4 : 2) | intValue2;
                } else {
                    i = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i |= composerImpl.changed(track) ? 32 : 16;
                }
                if ((i & 147) == 146 && composerImpl.getSkipping()) {
                    composerImpl.skipToGroupEnd();
                } else {
                    composerImpl.startReplaceGroup(1170401291);
                    PlayerController playerController = this.$player;
                    boolean changedInstance = composerImpl.changedInstance(playerController);
                    List list = (List) this.$results;
                    boolean changedInstance2 = ((i & 14) == 4) | changedInstance | composerImpl.changedInstance(list);
                    String str = (String) this.$searched;
                    boolean changed = changedInstance2 | composerImpl.changed(str);
                    Object rememberedValue = composerImpl.rememberedValue();
                    if (changed || rememberedValue == Composer$Companion.Empty) {
                        rememberedValue = new SearchViewKt$SearchView$4$1$1$6$$ExternalSyntheticLambda0(intValue, playerController, str, list);
                        composerImpl.updateRememberedValue(rememberedValue);
                    }
                    composerImpl.end(false);
                    Lifecycles.BrowseTrackRow(track, this.$actions, null, false, null, (Function0) rememberedValue, composerImpl, (i >> 3) & 14, 28);
                }
                break;
            case 1:
                int intValue3 = ((Number) obj).intValue();
                Track track2 = (Track) obj2;
                ComposerImpl composerImpl2 = (ComposerImpl) obj3;
                int intValue4 = ((Number) obj4).intValue();
                Intrinsics.checkNotNullParameter(track2, "track");
                if ((intValue4 & 6) == 0) {
                    i2 = (composerImpl2.changed(intValue3) ? 4 : 2) | intValue4;
                } else {
                    i2 = intValue4;
                }
                if ((intValue4 & 48) == 0) {
                    i2 |= composerImpl2.changed(track2) ? 32 : 16;
                }
                int i6 = i2;
                if ((i6 & 147) == 146 && composerImpl2.getSkipping()) {
                    composerImpl2.skipToGroupEnd();
                } else {
                    composerImpl2.startReplaceGroup(170162911);
                    PlayerController playerController2 = this.$player;
                    boolean changedInstance3 = composerImpl2.changedInstance(playerController2);
                    State state = (State) this.$results;
                    boolean changed2 = changedInstance3 | composerImpl2.changed(state) | ((i6 & 14) == 4);
                    AlbumGroup albumGroup = (AlbumGroup) this.$searched;
                    boolean changedInstance4 = changed2 | composerImpl2.changedInstance(albumGroup);
                    Object rememberedValue2 = composerImpl2.rememberedValue();
                    if (changedInstance4 || rememberedValue2 == Composer$Companion.Empty) {
                        SearchViewKt$SearchView$4$1$1$6$$ExternalSyntheticLambda0 searchViewKt$SearchView$4$1$1$6$$ExternalSyntheticLambda0 = new SearchViewKt$SearchView$4$1$1$6$$ExternalSyntheticLambda0(playerController2, intValue3, albumGroup, state, 1);
                        composerImpl2.updateRememberedValue(searchViewKt$SearchView$4$1$1$6$$ExternalSyntheticLambda0);
                        rememberedValue2 = searchViewKt$SearchView$4$1$1$6$$ExternalSyntheticLambda0;
                    }
                    composerImpl2.end(false);
                    Lifecycles.BrowseTrackRow(track2, this.$actions, null, true, null, (Function0) rememberedValue2, composerImpl2, ((i6 >> 3) & 14) | 3072, 20);
                }
                break;
            case 2:
                int intValue5 = ((Number) obj).intValue();
                Track track3 = (Track) obj2;
                ComposerImpl composerImpl3 = (ComposerImpl) obj3;
                int intValue6 = ((Number) obj4).intValue();
                Intrinsics.checkNotNullParameter(track3, "track");
                if ((intValue6 & 6) == 0) {
                    i3 = (composerImpl3.changed(intValue5) ? 4 : 2) | intValue6;
                } else {
                    i3 = intValue6;
                }
                if ((intValue6 & 48) == 0) {
                    i3 |= composerImpl3.changed(track3) ? 32 : 16;
                }
                int i7 = i3;
                if ((i7 & 147) == 146 && composerImpl3.getSkipping()) {
                    composerImpl3.skipToGroupEnd();
                } else {
                    composerImpl3.startReplaceGroup(-1767664979);
                    PlayerController playerController3 = this.$player;
                    boolean changedInstance5 = composerImpl3.changedInstance(playerController3);
                    State state2 = (State) this.$results;
                    boolean changed3 = changedInstance5 | composerImpl3.changed(state2) | ((i7 & 14) == 4);
                    FolderNode folderNode = (FolderNode) this.$searched;
                    boolean changedInstance6 = changed3 | composerImpl3.changedInstance(folderNode);
                    Object rememberedValue3 = composerImpl3.rememberedValue();
                    if (changedInstance6 || rememberedValue3 == Composer$Companion.Empty) {
                        SearchViewKt$SearchView$4$1$1$6$$ExternalSyntheticLambda0 searchViewKt$SearchView$4$1$1$6$$ExternalSyntheticLambda02 = new SearchViewKt$SearchView$4$1$1$6$$ExternalSyntheticLambda0(playerController3, intValue5, folderNode, state2, 2);
                        composerImpl3.updateRememberedValue(searchViewKt$SearchView$4$1$1$6$$ExternalSyntheticLambda02);
                        rememberedValue3 = searchViewKt$SearchView$4$1$1$6$$ExternalSyntheticLambda02;
                    }
                    composerImpl3.end(false);
                    Lifecycles.BrowseTrackRow(track3, this.$actions, null, false, null, (Function0) rememberedValue3, composerImpl3, (i7 >> 3) & 14, 28);
                }
                break;
            case 3:
                int intValue7 = ((Number) obj).intValue();
                TrackEntry entry = (TrackEntry) obj2;
                ComposerImpl composerImpl4 = (ComposerImpl) obj3;
                int intValue8 = ((Number) obj4).intValue();
                Intrinsics.checkNotNullParameter(entry, "entry");
                if ((intValue8 & 6) == 0) {
                    i4 = (composerImpl4.changed(intValue7) ? 4 : 2) | intValue8;
                } else {
                    i4 = intValue8;
                }
                if ((intValue8 & 48) == 0) {
                    i4 |= composerImpl4.changed(entry) ? 32 : 16;
                }
                if ((i4 & 147) == 146 && composerImpl4.getSkipping()) {
                    composerImpl4.skipToGroupEnd();
                } else {
                    composerImpl4.startReplaceGroup(2114989000);
                    PlayerController playerController4 = this.$player;
                    boolean changedInstance7 = composerImpl4.changedInstance(playerController4);
                    String str2 = (String) this.$searched;
                    boolean changed4 = changedInstance7 | composerImpl4.changed(str2);
                    AlbumSection albumSection = (AlbumSection) this.$results;
                    boolean changedInstance8 = ((i4 & 14) == 4) | changed4 | composerImpl4.changedInstance(albumSection);
                    Object rememberedValue4 = composerImpl4.rememberedValue();
                    if (changedInstance8 || rememberedValue4 == Composer$Companion.Empty) {
                        rememberedValue4 = new SearchViewKt$SearchView$4$1$1$6$$ExternalSyntheticLambda0(albumSection, intValue7, playerController4, str2);
                        composerImpl4.updateRememberedValue(rememberedValue4);
                    }
                    composerImpl4.end(false);
                    Lifecycles.BrowseTrackRow(entry.track, this.$actions, null, false, null, (Function0) rememberedValue4, composerImpl4, 0, 28);
                }
                break;
            default:
                int intValue9 = ((Number) obj).intValue();
                TrackEntry entry2 = (TrackEntry) obj2;
                ComposerImpl composerImpl5 = (ComposerImpl) obj3;
                int intValue10 = ((Number) obj4).intValue();
                Intrinsics.checkNotNullParameter(entry2, "entry");
                if ((intValue10 & 6) == 0) {
                    i5 = (composerImpl5.changed(intValue9) ? 4 : 2) | intValue10;
                } else {
                    i5 = intValue10;
                }
                if ((intValue10 & 48) == 0) {
                    i5 |= composerImpl5.changed(entry2) ? 32 : 16;
                }
                if ((i5 & 147) == 146 && composerImpl5.getSkipping()) {
                    composerImpl5.skipToGroupEnd();
                } else {
                    composerImpl5.startReplaceGroup(2115069600);
                    PlayerController playerController5 = this.$player;
                    boolean changedInstance9 = composerImpl5.changedInstance(playerController5);
                    String str3 = (String) this.$searched;
                    boolean changed5 = changedInstance9 | composerImpl5.changed(str3);
                    State state3 = (State) this.$results;
                    boolean changed6 = ((i5 & 14) == 4) | changed5 | composerImpl5.changed(state3);
                    Object rememberedValue5 = composerImpl5.rememberedValue();
                    if (changed6 || rememberedValue5 == Composer$Companion.Empty) {
                        rememberedValue5 = new SearchViewKt$SearchView$4$1$1$6$$ExternalSyntheticLambda0(intValue9, state3, playerController5, str3);
                        composerImpl5.updateRememberedValue(rememberedValue5);
                    }
                    composerImpl5.end(false);
                    Lifecycles.BrowseTrackRow(entry2.track, this.$actions, null, false, null, (Function0) rememberedValue5, composerImpl5, 0, 28);
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ SearchViewKt$SearchView$4$1$1$6(TrackActions trackActions, PlayerController playerController, String str, Object obj, int i) {
        this.$r8$classId = i;
        this.$actions = trackActions;
        this.$player = playerController;
        this.$searched = str;
        this.$results = obj;
    }
}
