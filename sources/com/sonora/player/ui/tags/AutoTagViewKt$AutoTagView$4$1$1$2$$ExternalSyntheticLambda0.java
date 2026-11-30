package com.sonora.player.ui.tags;

import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.App;
import com.sonora.player.tags.online.LookupSource;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class AutoTagViewKt$AutoTagView$4$1$1$2$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ AutoTagModel f$0;

    public /* synthetic */ AutoTagViewKt$AutoTagView$4$1$1$2$$ExternalSyntheticLambda0(AutoTagModel autoTagModel, int i) {
        this.$r8$classId = i;
        this.f$0 = autoTagModel;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0012, code lost:
    
        if (r2 == null) goto L8;
     */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        String str;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                String it = (String) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                AutoTagModel autoTagModel = this.f$0;
                autoTagModel.getClass();
                autoTagModel.query$delegate.setValue(it);
                break;
            default:
                LookupSource lookupSource = (LookupSource) obj;
                AutoTagModel autoTagModel2 = this.f$0;
                if (lookupSource != null) {
                    autoTagModel2.getClass();
                    str = lookupSource.name();
                    break;
                }
                str = "all";
                autoTagModel2.filterRaw$delegate.setValue(str);
                if (App.isReady()) {
                    App.getSettings().putString("lookup.autofill.filter", (String) autoTagModel2.filterRaw$delegate.getValue());
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
