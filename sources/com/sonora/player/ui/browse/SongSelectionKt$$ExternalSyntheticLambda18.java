package com.sonora.player.ui.browse;

import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class SongSelectionKt$$ExternalSyntheticLambda18 implements Function0 {
    public final /* synthetic */ int $r8$classId = 1;
    public final /* synthetic */ Function0 f$0;
    public final /* synthetic */ SongSelection f$1;

    public /* synthetic */ SongSelectionKt$$ExternalSyntheticLambda18(SongSelection songSelection, Function0 function0) {
        this.f$1 = songSelection;
        this.f$0 = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                List list = (List) this.f$0.invoke();
                return Boolean.valueOf(!list.isEmpty() && this.f$1.getSelected().containsAll(list));
            default:
                Collection ids = (Collection) this.f$0.invoke();
                SongSelection songSelection = this.f$1;
                songSelection.getClass();
                Intrinsics.checkNotNullParameter(ids, "ids");
                songSelection.selected$delegate.setValue(SetsKt.plus(songSelection.getSelected(), ids));
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ SongSelectionKt$$ExternalSyntheticLambda18(Function0 function0, SongSelection songSelection) {
        this.f$0 = function0;
        this.f$1 = songSelection;
    }
}
