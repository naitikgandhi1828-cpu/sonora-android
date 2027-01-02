package com.sonora.player.settings;

import com.google.android.gms.common.GooglePlayServicesUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class AppSettings$$ExternalSyntheticLambda12 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ AppSettings f$0;
    public final /* synthetic */ String f$1;

    public /* synthetic */ AppSettings$$ExternalSyntheticLambda12(AppSettings appSettings, String str, int i) {
        this.$r8$classId = i;
        this.f$0 = appSettings;
        this.f$1 = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                this.f$0.prefs.edit().putBoolean(this.f$1, ((Boolean) obj).booleanValue()).apply();
                break;
            case 1:
                double doubleValue = ((Double) obj).doubleValue();
                this.f$0.prefs.edit().putLong(this.f$1, Double.doubleToRawLongBits(doubleValue)).apply();
                break;
            default:
                String it = (String) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                this.f$0.prefs.edit().putString(this.f$1, it).apply();
                break;
        }
        return Unit.INSTANCE;
    }
}
