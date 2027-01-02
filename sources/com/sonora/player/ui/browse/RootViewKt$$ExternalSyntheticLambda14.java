package com.sonora.player.ui.browse;

import androidx.lifecycle.LifecycleOwner;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final /* synthetic */ class RootViewKt$$ExternalSyntheticLambda14 implements Function0 {
    public final /* synthetic */ int $r8$classId = 0;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ boolean f$2;

    public /* synthetic */ RootViewKt$$ExternalSyntheticLambda14(TabLifecycleOwner tabLifecycleOwner, LifecycleOwner lifecycleOwner, boolean z) {
        this.f$0 = tabLifecycleOwner;
        this.f$1 = lifecycleOwner;
        this.f$2 = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((TabLifecycleOwner) this.f$0).follow(((LifecycleOwner) this.f$1).getLifecycle().getCurrentState(), this.f$2);
                break;
            case 1:
                if (!this.f$2) {
                    ((Function1) this.f$0).invoke(this.f$1);
                }
                break;
            default:
                Function0 function0 = (Function0) this.f$0;
                if (function0 != null) {
                    function0.invoke();
                }
                if (this.f$2) {
                    ((Function0) this.f$1).invoke();
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ RootViewKt$$ExternalSyntheticLambda14(Function0 function0, Function0 function02, boolean z) {
        this.f$0 = function0;
        this.f$2 = z;
        this.f$1 = function02;
    }

    public /* synthetic */ RootViewKt$$ExternalSyntheticLambda14(boolean z, Function1 function1, Object obj) {
        this.f$2 = z;
        this.f$0 = function1;
        this.f$1 = obj;
    }
}
