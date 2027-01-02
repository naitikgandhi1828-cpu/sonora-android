package com.sonora.player.ui.browse;

import coil.util.Collections;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.Track;
import com.sonora.player.ui.common.Haptics;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.EmptySet;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class TrackActionsKt$$ExternalSyntheticLambda8 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ SongSelection f$0;
    public final /* synthetic */ Track f$1;

    public /* synthetic */ TrackActionsKt$$ExternalSyntheticLambda8(SongSelection songSelection, Track track, int i) {
        this.$r8$classId = i;
        this.f$0 = songSelection;
        this.f$1 = track;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object obj;
        LinkedHashSet linkedHashSet;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                break;
            case 1:
                String str = this.f$1.id;
                SongSelection songSelection = this.f$0;
                if (str != null) {
                    songSelection.getClass();
                    obj = Collections.setOf(str);
                } else {
                    obj = EmptySet.INSTANCE;
                }
                songSelection.selected$delegate.setValue(obj);
                songSelection.active$delegate.setValue(Boolean.TRUE);
                break;
            default:
                String id = this.f$1.id;
                SongSelection songSelection2 = this.f$0;
                songSelection2.getClass();
                Intrinsics.checkNotNullParameter(id, "id");
                if (songSelection2.getSelected().contains(id)) {
                    linkedHashSet = SetsKt.minus(songSelection2.getSelected(), id);
                } else {
                    Set selected = songSelection2.getSelected();
                    Intrinsics.checkNotNullParameter(selected, "<this>");
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet(MapsKt__MapsKt.mapCapacity(selected.size() + 1));
                    linkedHashSet2.addAll(selected);
                    linkedHashSet2.add(id);
                    linkedHashSet = linkedHashSet2;
                }
                songSelection2.selected$delegate.setValue(linkedHashSet);
                Haptics.perform(4);
                break;
        }
        return Unit.INSTANCE;
    }
}
