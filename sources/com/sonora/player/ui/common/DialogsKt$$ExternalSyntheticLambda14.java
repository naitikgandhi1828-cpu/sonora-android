package com.sonora.player.ui.common;

import androidx.compose.runtime.MutableState;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final /* synthetic */ class DialogsKt$$ExternalSyntheticLambda14 implements Function0 {
    public final /* synthetic */ int $r8$classId = 1;
    public final /* synthetic */ boolean f$0;
    public final /* synthetic */ Function1 f$1;
    public final /* synthetic */ Function0 f$2;
    public final /* synthetic */ MutableState f$3;

    public /* synthetic */ DialogsKt$$ExternalSyntheticLambda14(Function0 function0, Function1 function1, boolean z, MutableState mutableState) {
        this.f$2 = function0;
        this.f$1 = function1;
        this.f$0 = z;
        this.f$3 = mutableState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                if (this.f$0) {
                    this.f$1.invoke((String) this.f$3.getValue());
                    this.f$2.invoke();
                }
                break;
            default:
                this.f$2.invoke();
                this.f$1.invoke(Boolean.valueOf(this.f$0 && ((Boolean) this.f$3.getValue()).booleanValue()));
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ DialogsKt$$ExternalSyntheticLambda14(boolean z, Function1 function1, Function0 function0, MutableState mutableState) {
        this.f$0 = z;
        this.f$1 = function1;
        this.f$2 = function0;
        this.f$3 = mutableState;
    }
}
