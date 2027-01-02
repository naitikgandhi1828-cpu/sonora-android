package com.sonora.player.ui.tags;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.unit.IntSize;
import coil.compose.AsyncImagePainter;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.ui.common.Haptics;
import com.sonora.player.ui.settings.AppIconPickerViewKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class TagsUiSupportKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MutableState f$0;
    public final /* synthetic */ MutableState f$1;

    public /* synthetic */ TagsUiSupportKt$$ExternalSyntheticLambda0(MutableState mutableState, MutableState mutableState2, int i) {
        this.$r8$classId = i;
        this.f$0 = mutableState;
        this.f$1 = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit unit = Unit.INSTANCE;
        MutableState mutableState = this.f$1;
        MutableState mutableState2 = this.f$0;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                AsyncImagePainter.State state = (AsyncImagePainter.State) obj;
                Intrinsics.checkNotNullParameter(state, "state");
                if (!(state instanceof AsyncImagePainter.State.Success)) {
                    if (state instanceof AsyncImagePainter.State.Error) {
                        mutableState2.setValue(Boolean.FALSE);
                        mutableState.setValue(Boolean.TRUE);
                        break;
                    }
                } else {
                    mutableState2.setValue(Boolean.TRUE);
                    mutableState.setValue(Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                float f = AppIconPickerViewKt.thumbnailSize;
                mutableState2.setValue(Boolean.TRUE);
                mutableState.setValue(bool);
                Haptics.perform(4);
                break;
            default:
                LayoutCoordinates it = (LayoutCoordinates) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                mutableState2.setValue(new Offset(it.mo422localToRootMKHz9U(0L)));
                mutableState.setValue(new IntSize(it.mo420getSizeYbymL2g()));
                break;
        }
        return unit;
    }
}
