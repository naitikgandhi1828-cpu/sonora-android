package com.sonora.player.ui.settings;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import coil.ImageLoaders;
import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class SettingsEntryKt$$ExternalSyntheticLambda6 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Context f$0;
    public final /* synthetic */ MutableState f$1;

    public /* synthetic */ SettingsEntryKt$$ExternalSyntheticLambda6(Context context, MutableState mutableState, int i) {
        this.$r8$classId = i;
        this.f$0 = context;
        this.f$1 = mutableState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                ImageLoaders.SettingsView$openAccessSettings(this.f$0, this.f$1);
                break;
            default:
                ImageLoaders.SettingsView$openAccessSettings(this.f$0, this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
