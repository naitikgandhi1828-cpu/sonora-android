package com.sonora.player.ui.common;

import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.unit.IntSize;
import coil.size.Dimension;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.FolderRoot;
import com.sonora.player.library.Track;
import com.sonora.player.ui.browse.SearchScope;
import com.sonora.player.ui.browse.SongDeleteRequest;
import com.sonora.player.ui.tags.TagEditTarget;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class DialogsKt$$ExternalSyntheticLambda11 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MutableState f$0;

    public /* synthetic */ DialogsKt$$ExternalSyntheticLambda11(MutableState mutableState, int i) {
        this.$r8$classId = i;
        this.f$0 = mutableState;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit unit = Unit.INSTANCE;
        MutableState mutableState = this.f$0;
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ((Function0) mutableState.getValue()).invoke();
                break;
            case 1:
                String it = (String) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                mutableState.setValue(it);
                break;
            case 2:
                String it2 = (String) obj;
                Intrinsics.checkNotNullParameter(it2, "it");
                mutableState.setValue(it2);
                break;
            case 3:
                String it3 = (String) obj;
                Intrinsics.checkNotNullParameter(it3, "it");
                mutableState.setValue(it3);
                break;
            case 4:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                mutableState.setValue(bool);
                break;
            case OffsetKt.Right /* 5 */:
                Track it4 = (Track) obj;
                Intrinsics.checkNotNullParameter(it4, "it");
                mutableState.setValue(it4);
                break;
            case OffsetKt.End /* 6 */:
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                Haptics.perform(4);
                mutableState.setValue(bool2);
                break;
            case 7:
                String it5 = (String) obj;
                Intrinsics.checkNotNullParameter(it5, "it");
                mutableState.setValue(it5);
                break;
            case 8:
                SearchScope it6 = (SearchScope) obj;
                Intrinsics.checkNotNullParameter(it6, "it");
                mutableState.setValue(it6);
                break;
            case OffsetKt.Start /* 9 */:
                String it7 = (String) obj;
                Intrinsics.checkNotNullParameter(it7, "it");
                ArrayList arrayList = DialogsKt.HueStops;
                mutableState.setValue(it7);
                break;
            case OffsetKt.Left /* 10 */:
                Integer num = (Integer) obj;
                int intValue = num.intValue();
                Integer num2 = (Integer) mutableState.getValue();
                if (num2 != null && num2.intValue() == intValue) {
                    num = null;
                }
                mutableState.setValue(num);
                Haptics.perform(4);
                break;
            case 11:
                Track it8 = (Track) obj;
                Intrinsics.checkNotNullParameter(it8, "it");
                mutableState.setValue(new TagEditTarget(Dimension.listOf(it8.id)));
                break;
            case 12:
                LayoutNodeDrawScope drawWithContent = (LayoutNodeDrawScope) obj;
                Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
                if (((Boolean) mutableState.getValue()).booleanValue()) {
                    drawWithContent.drawContent();
                    break;
                }
                break;
            case 13:
                Track it9 = (Track) obj;
                Intrinsics.checkNotNullParameter(it9, "it");
                mutableState.setValue(new SongDeleteRequest(it9.id));
                break;
            case 14:
                FolderRoot it10 = (FolderRoot) obj;
                Intrinsics.checkNotNullParameter(it10, "it");
                mutableState.setValue(it10);
                break;
            case OffsetKt.Horizontal /* 15 */:
                mutableState.setValue(new IntSize(((IntSize) obj).packedValue));
                break;
            default:
                LayoutCoordinates it11 = (LayoutCoordinates) obj;
                Intrinsics.checkNotNullParameter(it11, "it");
                mutableState.setValue(new Offset(it11.mo422localToRootMKHz9U(0L)));
                break;
        }
        return unit;
    }
}
