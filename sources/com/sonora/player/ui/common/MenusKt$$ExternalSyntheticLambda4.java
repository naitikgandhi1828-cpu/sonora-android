package com.sonora.player.ui.common;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.MutableState;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class MenusKt$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MutableState f$0;

    public /* synthetic */ MenusKt$$ExternalSyntheticLambda4(MutableState mutableState, int i) {
        this.$r8$classId = i;
        this.f$0 = mutableState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.f$0.setValue(Boolean.TRUE);
                break;
            case 1:
                this.f$0.setValue(Boolean.FALSE);
                break;
            case 2:
                this.f$0.setValue(Boolean.FALSE);
                break;
            case 3:
                this.f$0.setValue(Boolean.TRUE);
                break;
            case 4:
                this.f$0.setValue(Boolean.TRUE);
                break;
            case OffsetKt.Right /* 5 */:
                this.f$0.setValue(Boolean.FALSE);
                break;
            case OffsetKt.End /* 6 */:
                this.f$0.setValue(Boolean.FALSE);
                break;
            case 7:
                this.f$0.setValue(Boolean.TRUE);
                break;
            case 8:
                this.f$0.setValue(Boolean.TRUE);
                break;
            case OffsetKt.Start /* 9 */:
                this.f$0.setValue(Boolean.FALSE);
                break;
            case OffsetKt.Left /* 10 */:
                this.f$0.setValue(null);
                break;
            case 11:
                this.f$0.setValue(Boolean.TRUE);
                break;
            case 12:
                this.f$0.setValue(null);
                break;
            case 13:
                this.f$0.setValue(Boolean.FALSE);
                break;
            case 14:
                this.f$0.setValue(null);
                break;
            case OffsetKt.Horizontal /* 15 */:
                this.f$0.setValue(Boolean.FALSE);
                break;
            case 16:
                this.f$0.setValue(null);
                break;
            case 17:
                this.f$0.setValue(null);
                break;
            case 18:
                this.f$0.setValue(Boolean.FALSE);
                break;
            case 19:
                this.f$0.setValue(Boolean.TRUE);
                break;
            case 20:
                ((Function0) this.f$0.getValue()).invoke();
                break;
            case 21:
                this.f$0.setValue(Boolean.TRUE);
                break;
            case 22:
                this.f$0.setValue(Boolean.TRUE);
                break;
            case 23:
                this.f$0.setValue(Boolean.TRUE);
                break;
            case 24:
                this.f$0.setValue(Boolean.TRUE);
                break;
            case 25:
                this.f$0.setValue(Boolean.FALSE);
                break;
            case 26:
                this.f$0.setValue(Boolean.FALSE);
                break;
            case 27:
                this.f$0.setValue(Boolean.FALSE);
                break;
            case 28:
                this.f$0.setValue(Boolean.TRUE);
                break;
            default:
                this.f$0.setValue(Boolean.TRUE);
                break;
        }
        return Unit.INSTANCE;
    }
}
