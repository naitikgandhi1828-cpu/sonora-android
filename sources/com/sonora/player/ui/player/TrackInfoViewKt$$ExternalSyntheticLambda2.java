package com.sonora.player.ui.player;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.settings.ThemePickerViewKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class TrackInfoViewKt$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MutableState f$0;

    public /* synthetic */ TrackInfoViewKt$$ExternalSyntheticLambda2(MutableState mutableState, int i) {
        this.$r8$classId = i;
        this.f$0 = mutableState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Unit unit = Unit.INSTANCE;
        MutableState mutableState = this.f$0;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                mutableState.setValue(null);
                return unit;
            case 1:
                mutableState.setValue(Boolean.TRUE);
                return unit;
            case 2:
                mutableState.setValue(Boolean.TRUE);
                return unit;
            case 3:
                mutableState.setValue(Boolean.TRUE);
                return unit;
            case 4:
                mutableState.setValue(Boolean.valueOf(!((Boolean) mutableState.getValue()).booleanValue()));
                return unit;
            case OffsetKt.Right /* 5 */:
                mutableState.setValue(Boolean.valueOf(!((Boolean) mutableState.getValue()).booleanValue()));
                return unit;
            case OffsetKt.End /* 6 */:
                mutableState.setValue(null);
                return unit;
            case 7:
                mutableState.setValue(null);
                return unit;
            case 8:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case OffsetKt.Start /* 9 */:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case OffsetKt.Left /* 10 */:
                mutableState.setValue(null);
                return unit;
            case 11:
                mutableState.setValue(Boolean.TRUE);
                return unit;
            case 12:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 13:
                List list = ThemePickerViewKt.accentPicks;
                mutableState.setValue(Boolean.TRUE);
                return unit;
            default:
                return new Offset(((Offset) mutableState.getValue()).packedValue);
        }
    }
}
