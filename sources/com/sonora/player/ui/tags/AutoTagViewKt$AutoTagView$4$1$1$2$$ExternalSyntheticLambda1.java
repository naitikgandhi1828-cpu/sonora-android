package com.sonora.player.ui.tags;

import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final /* synthetic */ class AutoTagViewKt$AutoTagView$4$1$1$2$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ AutoTagModel f$0;
    public final /* synthetic */ ContextScope f$1;

    public /* synthetic */ AutoTagViewKt$AutoTagView$4$1$1$2$$ExternalSyntheticLambda1(AutoTagModel autoTagModel, ContextScope contextScope, int i) {
        this.$r8$classId = i;
        this.f$0 = autoTagModel;
        this.f$1 = contextScope;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.f$0.runSearch(this.f$1);
                break;
            default:
                this.f$0.runSearch(this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
