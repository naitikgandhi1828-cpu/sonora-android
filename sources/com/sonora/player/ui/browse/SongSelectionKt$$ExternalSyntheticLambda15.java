package com.sonora.player.ui.browse;

import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class SongSelectionKt$$ExternalSyntheticLambda15 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ SelectionDialogs f$0;
    public final /* synthetic */ SongSelection f$1;
    public final /* synthetic */ Function0 f$2;

    public /* synthetic */ SongSelectionKt$$ExternalSyntheticLambda15(SelectionDialogs selectionDialogs, SongSelection songSelection, Function0 function0, int i) {
        this.$r8$classId = i;
        this.f$0 = selectionDialogs;
        this.f$1 = songSelection;
        this.f$2 = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ArrayList SelectionBar$chosen = SongSelectionKt.SelectionBar$chosen(this.f$1, this.f$2);
                if (SelectionBar$chosen.size() >= 2) {
                    this.f$0.confirmMerge$delegate.setValue(SelectionBar$chosen);
                }
                break;
            case 1:
                ArrayList SelectionBar$chosen2 = SongSelectionKt.SelectionBar$chosen(this.f$1, this.f$2);
                int size = SelectionBar$chosen2.size();
                SelectionDialogs selectionDialogs = this.f$0;
                if (size == 1) {
                    selectionDialogs.deleteOne$delegate.setValue(new SongDeleteRequest((String) SelectionBar$chosen2.get(0)));
                } else if (SelectionBar$chosen2.size() > 1) {
                    selectionDialogs.deleteMany$delegate.setValue(SelectionBar$chosen2);
                }
                break;
            default:
                this.f$0.newPlaylistFor$delegate.setValue(SongSelectionKt.SelectionBar$chosen(this.f$1, this.f$2));
                break;
        }
        return Unit.INSTANCE;
    }
}
