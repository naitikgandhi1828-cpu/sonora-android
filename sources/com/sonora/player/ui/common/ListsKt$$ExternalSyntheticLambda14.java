package com.sonora.player.ui.common;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.MutableState;
import coil.size.Dimension;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.browse.SongSelectionKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class ListsKt$$ExternalSyntheticLambda14 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MutableState f$0;

    public /* synthetic */ ListsKt$$ExternalSyntheticLambda14(MutableState mutableState, int i) {
        this.$r8$classId = i;
        this.f$0 = mutableState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Unit unit = Unit.INSTANCE;
        MutableState mutableState = this.f$0;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 1:
                mutableState.setValue(null);
                break;
            case 2:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 3:
                mutableState.setValue(null);
                break;
            case 4:
                mutableState.setValue(null);
                break;
            case OffsetKt.Right /* 5 */:
                mutableState.setValue(Boolean.valueOf(!((Boolean) mutableState.getValue()).booleanValue()));
                break;
            case OffsetKt.End /* 6 */:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 7:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 8:
                mutableState.setValue(null);
                break;
            case OffsetKt.Start /* 9 */:
                mutableState.setValue(null);
                break;
            case OffsetKt.Left /* 10 */:
                mutableState.setValue(Boolean.valueOf(!((Boolean) mutableState.getValue()).booleanValue()));
                break;
            case 11:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 12:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 13:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 14:
                mutableState.setValue(null);
                break;
            case OffsetKt.Horizontal /* 15 */:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 16:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 17:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 18:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 19:
                mutableState.setValue(null);
                break;
            case 20:
                mutableState.setValue(null);
                break;
            case 21:
                Dimension.LibraryHomeView$lambda$11(mutableState, false);
                break;
            case 22:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 23:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 24:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 25:
                float f = SongSelectionKt.SelectionBarHeight;
                break;
            case 26:
                float f2 = SongSelectionKt.SelectionBarHeight;
                break;
            case 27:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 28:
                float f3 = ListsKt.ListHorizontalInset;
                mutableState.setValue(Boolean.FALSE);
                break;
            default:
                mutableState.setValue(Boolean.FALSE);
                break;
        }
        return unit;
    }
}
