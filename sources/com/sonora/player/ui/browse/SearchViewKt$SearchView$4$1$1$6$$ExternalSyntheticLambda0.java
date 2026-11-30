package com.sonora.player.ui.browse;

import androidx.compose.runtime.State;
import coil.ImageLoaders;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.audio.PlayerController;
import com.sonora.player.library.AlbumGroup;
import com.sonora.player.library.FolderNode;
import com.sonora.player.library.Track;
import com.sonora.player.ui.common.Haptics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class SearchViewKt$SearchView$4$1$1$6$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ PlayerController f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ int f$2;
    public final /* synthetic */ Object f$3;

    public /* synthetic */ SearchViewKt$SearchView$4$1$1$6$$ExternalSyntheticLambda0(int i, State state, PlayerController playerController, String str) {
        this.$r8$classId = 4;
        this.f$2 = i;
        this.f$1 = state;
        this.f$0 = playerController;
        this.f$3 = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                List list = (List) this.f$1;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Track) it.next()).id);
                }
                this.f$0.play(this.f$2, ((String) this.f$3).length() == 0 ? "All Songs" : "Search", arrayList);
                Haptics.perform(1);
                break;
            case 1:
                List list2 = (List) ((State) this.f$3).getValue();
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((Track) it2.next()).id);
                }
                this.f$0.play(this.f$2, ((AlbumGroup) this.f$1).title, arrayList2);
                Haptics.perform(1);
                break;
            case 2:
                List list3 = (List) ((State) this.f$3).getValue();
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                Iterator it3 = list3.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((Track) it3.next()).id);
                }
                this.f$0.play(this.f$2, ((FolderNode) this.f$1).name, arrayList3);
                Haptics.perform(1);
                break;
            case 3:
                ImageLoaders.access$TrackListView$play(this.f$2, this.f$0, (String) this.f$3, ((AlbumSection) this.f$1).entries);
                break;
            default:
                ImageLoaders.access$TrackListView$play(this.f$2, this.f$0, (String) this.f$3, (List) ((State) this.f$1).getValue());
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ SearchViewKt$SearchView$4$1$1$6$$ExternalSyntheticLambda0(int i, PlayerController playerController, String str, List list) {
        this.$r8$classId = 0;
        this.f$0 = playerController;
        this.f$1 = list;
        this.f$2 = i;
        this.f$3 = str;
    }

    public /* synthetic */ SearchViewKt$SearchView$4$1$1$6$$ExternalSyntheticLambda0(PlayerController playerController, int i, Object obj, State state, int i2) {
        this.$r8$classId = i2;
        this.f$0 = playerController;
        this.f$2 = i;
        this.f$1 = obj;
        this.f$3 = state;
    }

    public /* synthetic */ SearchViewKt$SearchView$4$1$1$6$$ExternalSyntheticLambda0(AlbumSection albumSection, int i, PlayerController playerController, String str) {
        this.$r8$classId = 3;
        this.f$1 = albumSection;
        this.f$2 = i;
        this.f$0 = playerController;
        this.f$3 = str;
    }
}
