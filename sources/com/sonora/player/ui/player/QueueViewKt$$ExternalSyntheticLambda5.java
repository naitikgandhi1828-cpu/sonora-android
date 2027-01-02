package com.sonora.player.ui.player;

import androidx.compose.foundation.lazy.LazyListState;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.sonora.player.library.MediaLibrary;
import com.sonora.player.library.Track;
import com.sonora.player.ui.common.Haptics;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.internal.EnumDescriptor;
import kotlinx.serialization.json.JsonObject$$ExternalSyntheticLambda0;
import okio.Okio;

/* loaded from: classes.dex */
public final /* synthetic */ class QueueViewKt$$ExternalSyntheticLambda5 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;
    public final /* synthetic */ int f$2;

    public /* synthetic */ QueueViewKt$$ExternalSyntheticLambda5(int i, MediaLibrary mediaLibrary, Track track) {
        this.$r8$classId = 1;
        this.f$0 = mediaLibrary;
        this.f$2 = i;
        this.f$1 = track;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                JobKt.launch$default((ContextScope) this.f$0, null, null, new QueueViewKt$QueueList$2$2$1$1((LazyListState) this.f$1, this.f$2, null), 3);
                Haptics.perform(1);
                return Unit.INSTANCE;
            case 1:
                ((MediaLibrary) this.f$0).setRating(((Track) this.f$1).id, this.f$2);
                return Unit.INSTANCE;
            case 2:
                ((NowPlayingMenuActions) this.f$0).rate.invoke((Track) this.f$1, Integer.valueOf(this.f$2));
                return Unit.INSTANCE;
            default:
                int i = this.f$2;
                SerialDescriptor[] serialDescriptorArr = new SerialDescriptor[i];
                for (int i2 = 0; i2 < i; i2++) {
                    serialDescriptorArr[i2] = Okio.buildSerialDescriptor(((String) this.f$0) + '.' + ((EnumDescriptor) this.f$1).names[i2], StructureKind.MAP.INSTANCE$3, new SerialDescriptor[0], new JsonObject$$ExternalSyntheticLambda0(18));
                }
                return serialDescriptorArr;
        }
    }

    public /* synthetic */ QueueViewKt$$ExternalSyntheticLambda5(int i, String str, EnumDescriptor enumDescriptor) {
        this.$r8$classId = 3;
        this.f$2 = i;
        this.f$0 = str;
        this.f$1 = enumDescriptor;
    }

    public /* synthetic */ QueueViewKt$$ExternalSyntheticLambda5(Object obj, Object obj2, int i, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
        this.f$2 = i;
    }
}
